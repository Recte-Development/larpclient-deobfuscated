package com.larp.updater;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.VersionParsingException;
import net.fabricmc.loader.api.metadata.version.VersionPredicate;

public final class ArtifactVerifier {
   public static final int MAX_ENTRIES = 65535;
   public static final long MAX_EXPANDED_BYTES = 536870912L;
   private static final int MAX_PROPERTIES_BYTES = 16384;
   private static  Set<String> IDENTITY_FIELDS;
   private static  String[] a;
   private static  String[] b;

   private ArtifactVerifier() {
   }

   public static Identity verify(Path var0, UpdateManifest.Release var1, Host var2) throws IOException {
      boolean var10000 = StrictJson.x;
      Objects.requireNonNull(var1);
      boolean var3 = var10000;
      Objects.requireNonNull(var2);
      if (!var1.supports(var2)) {
         throw StrictJson.fail("Unsupported artifact host");
      }

      ArtifactVerifier.Archive var4 = inspect(var0, var1);
      ArtifactVerifier.Archive var9 = var4;
      if (!var3) {
         if (!var4.identity.equals(var1.identity())) {
            throw StrictJson.fail("Embedded release identity mismatch");
         }

         var9 = var4;
      }

      if (!var3) {
         dependencies(var9.metadata, var4.identity, var2);
         if (var1.flavor().equals("protected")) {
            for (String var6 : var1.platforms()) {
               String var7 = nativePath(var6);
               if (var3) {
                  return var4.identity;
               }

               byte[] var8 = var4.nativeHeaders.get(var7);
               if (var8 == null) {
                  throw StrictJson.fail("Missing or invalid protected native platform: " + var6);
               }

               if (var3) {
                  throw StrictJson.fail(var6);
               }

               if (!nativeHeader(var6, var8)) {
                  throw StrictJson.fail("Missing or invalid protected native platform: " + var6);
               }

               if (var3) {
                  break;
               }
            }

            if (var3) {
               return var4.identity;
            }

            if (!var4.nativeHeaders.containsKey(nativePath(var2.platform()))) {
               throw StrictJson.fail("Missing host native library");
            }

            return var4.identity;
         }

         var9 = var4;
      }

      if (var3) {
         return var9.identity;
      } else if (!var9.nativeHeaders.isEmpty()) {
         throw StrictJson.fail("Native libraries in plain artifact");
      } else {
         return var4.identity;
      }
   }

   public static Identity readIdentity(Path var0) throws IOException {
      return inspect(var0, null).identity;
   }

   public static boolean containsOwnedMod(Path var0) throws IOException {
      FileChannel var11 = null;
      boolean var10000 = StrictJson.x;
      BasicFileAttributes var2 = attributes(var0);
      boolean var1 = var10000;
      long var10 = var2.size();
      if (!var1) {
         if (var10 <= 0L) {
            throw StrictJson.fail("Mod inventory file size limit");
         }

         var10 = var2.size();
      }

      if (!var1) {
         if (var10 > 134217728L) {
            throw StrictJson.fail("Mod inventory file size limit");
         }

         var10 = var2.size();
      }

      byte[] var3 = new byte[(int)var10];
      FileChannel var4 = FileChannel.open(var0, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS);

      label86: {
         try {
            ByteBuffer var5 = ByteBuffer.wrap(var3);

            while (var5.hasRemaining()) {
               if (var4.read(var5) < 0) {
                  throw StrictJson.fail("Mod inventory truncated during read");
               }
            }

            var11 = var4;
            if (var1) {
               break label86;
            }

            if (var4.read(ByteBuffer.allocate(1)) >= 0) {
               throw StrictJson.fail("Mod inventory grew during read");
            }
         } catch (Throwable var8) {
            if (!var1 && var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         var11 = var4;
      }

      label70: {
         if (!var1) {
            if (var11 == null) {
               break label70;
            }

            var11 = var4;
         }

         var11.close();
      }

      BasicFileAttributes var9 = attributes(var0);
      BasicFileAttributes var12 = var2;
      if (!var1) {
         if (var2.size() != var9.size()) {
            throw StrictJson.fail("Mod inventory changed during read");
         }

         var12 = var2;
      }

      Object var13 = var12.lastModifiedTime();
      if (!var1) {
         if (!var13.equals(var9.lastModifiedTime())) {
            throw StrictJson.fail("Mod inventory changed during read");
         }

         var13 = var2.fileKey();
      }

      boolean var14 = Objects.equals(var13, var9.fileKey());
      if (!var1) {
         if (!var14) {
            throw StrictJson.fail("Mod inventory changed during read");
         }

         var14 = ModInventory.raw(var3, 0, new ModInventory.Budget());
      }

      return var14;
   }

   private static ArtifactVerifier.Archive inspect(Path var0, UpdateManifest.Release var1) throws IOException {
      boolean var63 = false;

      ZipEntry var49 = null;
      String var54 = null;
      long var56 = 0;
      String var61 = null;
      ZipEntry var64 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(StrictJson.x));
      BasicFileAttributes var3 = attributes(var0);
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);
      BasicFileAttributes var46 = var3;
      if (!var2) {
         if (var3.size() <= 0L) {
            throw StrictJson.fail("Artifact size mismatch or limit");
         }

         var46 = var3;
      }

      if (var46.size() <= 134217728L && (var1 == null || var3.size() == var1.size())) {
         LinkedHashMap var4 = new LinkedHashMap();
         long var5 = 0L;
         ZipFile var7 = new ZipFile(var0.toFile(), StandardCharsets.UTF_8);

         label542: {
            try {
               Enumeration var8 = var7.entries();

               while (var8.hasMoreElements()) {
                  ZipEntry var9 = (ZipEntry)var8.nextElement();
                  if (var2) {
                     break label542;
                  }

                  String var47 = var9.getName();
                  if (!var2) {
                     validName(var47);
                     label514:
                     if (var4.size() < 65535) {
                        long var48 = var9.getSize();
                        if (!var2) {
                           if (var48 < 0L) {
                              break label514;
                           }

                           var48 = var9.getSize();
                        }

                        if (!var2) {
                           if (var48 > 134217728L) {
                              break label514;
                           }

                           var48 = var9.getCompressedSize();
                        }

                        long var10001 = 0L;
                        if (!var2) {
                           if (var48 < 0L) {
                              break label514;
                           }

                           var48 = var9.getCompressedSize();
                           var10001 = var3.size();
                        }

                        label560: {
                           if (!var2) {
                              if (var48 > var10001) {
                                 break label514;
                              }

                              var49 = var9;
                              if (var2) {
                                 break label560;
                              }

                              var48 = var9.getCrc();
                              var10001 = 0L;
                           }

                           if (var48 < var10001) {
                              break label514;
                           }

                           var49 = var9;
                        }

                        var10000 = var49.getMethod();
                        label521:
                        if (!var2) {
                           if (var10000 != 0) {
                              var10000 = var9.getMethod();
                              if (var2) {
                                 break label521;
                              }

                              if (var10000 != 8) {
                                 break label514;
                              }
                           }

                           var5 += var9.getSize();
                           long var75;
                           var10000 = (var75 = var5 - 536870912L) == 0L ? 0 : (var75 < 0L ? -1 : 1);
                        }

                        Object duplicateCandidate = null;
                        label564: {
                           if (!var2) {
                              if (var10000 > 0) {
                                 throw StrictJson.fail("Declared expanded archive limit");
                              }

                              duplicateCandidate = var9;
                              if (var2) {
                                 break label564;
                              }

                              var10000 = (com.larpclient.DecompiledValues.integer(var9.isDirectory()));
                           }

                           if (var10000 != 0) {
                              duplicateCandidate = var9;
                              if (var2) {
                                 break label564;
                              }

                              if (var9.getSize() != 0L) {
                                 throw StrictJson.fail("Declared expanded archive limit");
                              }
                           }

                           duplicateCandidate = var4.putIfAbsent(var9.getName(), new ArtifactVerifier.Central(var9.getSize(), var9.getCrc(), var9.getMethod()));
                        }

                        if (duplicateCandidate != null) {
                           throw StrictJson.fail("Duplicate archive entry");
                        }

                        if (var2) {
                           break;
                        }
                        continue;
                     }

                     var47 = "Archive entry limit or unsupported method";
                  }

                  throw StrictJson.fail(var47);
               }
            } catch (Throwable var39) {
               try {
                  var7.close();
               } catch (Throwable var34) {
                  var39.addSuppressed(var34);
               }

               throw var39;
            }

            var7.close();
         }

         byte[] var40 = null;
         byte[] var41 = null;
         HashMap var42 = new HashMap();
         LinkedHashMap var10 = new LinkedHashMap();
         ModInventory.Budget var11 = new ModInventory.Budget();
         var11.entries = var4.size();
         var11.archives = 1;

         try {
            label567: {
               FileChannel var12 = FileChannel.open(var0, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS);

               try {
                  MessageDigest var13;
                  try {
                     var13 = MessageDigest.getInstance("SHA-256");
                  } catch (NoSuchAlgorithmException var35) {
                     throw new IOException(var35);
                  }

                  final long[] var14 = new long[]{0L};
                  FilterInputStream var15 = new FilterInputStream(Channels.newInputStream(var12)) {
                     private static  String a;

                     @Override
                     public int read() throws IOException {
                        int var10000x = (com.larpclient.DecompiledValues.integer(StrictJson.x));
                        int var2x = this.in.read();
                        boolean var1x = com.larpclient.DecompiledValues.bool(var10000x);
                        var10000x = var2x;
                        if (!var1x) {
                           if (var2x >= 0) {
                              this.add(1);
                           }

                           var10000x = var2x;
                        }

                        return var10000x;
                     }

                     @Override
                     public int read(byte[] var1, int var2x, int var3x) throws IOException {
                        int var10000x = (com.larpclient.DecompiledValues.integer(StrictJson.x));
                        int var5x = this.in.read(var1, var2x, var3x);
                        boolean var4x = com.larpclient.DecompiledValues.bool(var10000x);
                        var10000x = var5x;
                        if (!var4x) {
                           if (var5x > 0) {
                              this.add(var5x);
                           }

                           var10000x = var5x;
                        }

                        return var10000x;
                     }

                     private void add(int var1) throws IOException {
                        var14[0] = var14[0] + var1;
                        if (var14[0] > 134217728L) {
                           throw StrictJson.fail(a);
                        }
                     }

                     // $VF: Irreducible bytecode was duplicated to produce valid code
                     static { /* Obfuscated string initialization removed. */ }
                  };
                  DigestInputStream var16 = new DigestInputStream(var15, var13);
                  HashSet var17 = new HashSet();
                  long var18 = 0L;
                  byte[] var20 = new byte[65536];
                  ZipInputStream var21 = new ZipInputStream(var16, StandardCharsets.UTF_8);

                  try {
                     label448: {
                        while (true) {
                           ZipEntry var22;
                           if ((var22 = var21.getNextEntry()) != null) {
                              String var23 = var22.getName();
                              validName(var23);
                              if (var2) {
                                 break label448;
                              }

                              ArtifactVerifier.Central var24 = (ArtifactVerifier.Central)var4.get(var23);
                              if (var24 == null) {
                                 throw StrictJson.fail("Local/central archive entry mismatch");
                              }

                              HashSet var52 = var17;
                              if (!var2) {
                                 if (!var17.add(var23)) {
                                    throw StrictJson.fail("Local/central archive entry mismatch");
                                 }

                                 var52 = var17;
                              }

                              var10000 = var52.size();
                              if (!var2) {
                                 if (var10000 > 65535) {
                                    throw StrictJson.fail("Local/central archive entry mismatch");
                                 }

                                 var10000 = var22.getMethod();
                              }

                              if (!var2) {
                                 if (var10000 != var24.method) {
                                    throw StrictJson.fail("Local/central archive entry mismatch");
                                 }

                                 var10000 = (com.larpclient.DecompiledValues.integer(var23.endsWith(".jar")));
                              }

                              label327: {
                                 label571: {
                                    if (!var2) {
                                       if (var10000 == 0) {
                                          break label571;
                                       }

                                       var10000 = (com.larpclient.DecompiledValues.integer(var22.isDirectory()));
                                    }

                                    if (var2) {
                                       break label327;
                                    }

                                    if (var10000 == 0) {
                                       var10000 = 1;
                                       break label327;
                                    }
                                 }

                                 var10000 = 0;
                              }

                              int var25;
                              label572: {
                                 label573: {
                                    var25 = var10000;
                                    var54 = var23;
                                    String var71 = "larp-version.properties";
                                    if (!var2) {
                                       if (var23.equals(var71)) {
                                          var10000 = 16384;
                                          break label572;
                                       }

                                       var54 = var23;
                                       if (var2) {
                                          break label573;
                                       }

                                       var71 = "fabric.mod.json";
                                    }

                                    if (var54.equals(var71)) {
                                       var10000 = 131072;
                                       break label572;
                                    }

                                    var54 = var23;
                                 }

                                 var10000 = (var54.startsWith("larp/native/") ? 1 : 0);
                                 if (!var2) {
                                    if (var10000 != 0) {
                                       var10000 = 4096;
                                       break label572;
                                    }

                                    var10000 = var25;
                                 }

                                 if (!var2) {
                                    var10000 = var10000 != 0 ? 33554432 : 0;
                                 }
                              }

                              int var26 = var10000;
                              ByteArrayOutputStream var27 = var26 > 0 ? new ByteArrayOutputStream() : null;
                              CRC32 var28 = new CRC32();
                              long var29 = 0L;

                              label422: {
                                 int var31;
                                 while ((var31 = var21.read(var20)) != -1) {
                                    var29 += var31;
                                    var56 = var18 + var31;
                                    if (var2) {
                                       break label422;
                                    }

                                    var18 = var56;
                                    long var57 = var29;
                                    long var72 = 134217728L;
                                    if (!var2) {
                                       if (var29 > 134217728L) {
                                          throw StrictJson.fail("Expanded archive limit");
                                       }

                                       var57 = var29;
                                       var72 = var24.size;
                                    }

                                    if (!var2) {
                                       if (var57 > var72) {
                                          throw StrictJson.fail("Expanded archive limit");
                                       }

                                       var57 = var18;
                                       var72 = 536870912L;
                                    }

                                    long var76;
                                    var10000 = (var76 = var57 - var72) == 0L ? 0 : (var76 < 0L ? -1 : 1);
                                    if (!var2) {
                                       if (var10000 > 0) {
                                          throw StrictJson.fail("Expanded archive limit");
                                       }

                                       var28.update(var20, 0, var31);
                                       var10000 = var25;
                                    }

                                    label576: {
                                       if (!var2) {
                                          if (var10000 == 0) {
                                             break label576;
                                          }

                                          long var77;
                                          var10000 = (var77 = var29 - var26) == 0L ? 0 : (var77 < 0L ? -1 : 1);
                                       }

                                       if (var10000 > 0) {
                                          throw StrictJson.fail("Nested resource byte limit");
                                       }

                                       var11.capture(var31);
                                    }

                                    ByteArrayOutputStream var59 = var27;
                                    if (!var2) {
                                       if (var27 == null) {
                                          continue;
                                       }

                                       var59 = var27;
                                    }

                                    if (!var2) {
                                       if (var59.size() >= var26) {
                                          continue;
                                       }

                                       var59 = var27;
                                    }

                                    var59.write(var20, 0, Math.min(var31, var26 - var27.size()));
                                    if (var2) {
                                       break;
                                    }
                                 }

                                 var21.closeEntry();
                                 var56 = var29;
                              }

                              long var73 = var24.size;
                              if (!var2) {
                                 if (var56 != var24.size) {
                                    break;
                                 }

                                 var56 = var28.getValue();
                                 var73 = var24.crc;
                              }

                              if (!var2) {
                                 if (var56 != var73) {
                                    break;
                                 }

                                 var56 = var22.getCrc();
                                 var73 = var24.crc;
                              }

                              if (!var2) {
                                 if (var56 != var73) {
                                    break;
                                 }

                                 var56 = var22.getSize();
                                 var73 = var24.size;
                              }

                              label577: {
                                 label578: {
                                    long var78;
                                    var10000 = (var78 = var56 - var73) == 0L ? 0 : (var78 < 0L ? -1 : 1);
                                    if (!var2) {
                                       if (com.larpclient.DecompiledValues.bool(var10000)) {
                                          break;
                                       }

                                       var61 = var23;
                                       if (var2) {
                                          break label578;
                                       }

                                       var10000 = (com.larpclient.DecompiledValues.integer(var23.equals("larp-version.properties")));
                                    }

                                    if (com.larpclient.DecompiledValues.bool(var10000)) {
                                       if (var29 > 16384L) {
                                          throw StrictJson.fail("Identity properties size limit");
                                       }

                                       var40 = var27.toByteArray();
                                       if (!var2) {
                                          break label577;
                                       }
                                    }

                                    var61 = var23;
                                 }

                                 String var74 = "fabric.mod.json";
                                 if (!var2) {
                                    if (var61.equals(var74)) {
                                       if (var29 > 131072L) {
                                          throw StrictJson.fail("Fabric metadata size limit");
                                       }

                                       var41 = var27.toByteArray();
                                       if (!var2) {
                                          break label577;
                                       }
                                    }

                                    var61 = var23;
                                    var74 = "larp/native/";
                                 }

                                 var10000 = (var61.startsWith(var74) ? 1 : 0);
                                 if (!var2) {
                                    if (var10000 != 0) {
                                       label581: {
                                          var63 = var23.equals("larp/native/linux-x64.so");
                                          label382:
                                          if (!var2) {
                                             label380: {
                                                if (!var63) {
                                                   var63 = var23.equals("larp/native/windows-x64.dll");
                                                   if (var2) {
                                                      break label382;
                                                   }

                                                   if (!var63) {
                                                      var64 = var22;
                                                      if (var2) {
                                                         break label380;
                                                      }

                                                      if (!var22.isDirectory()) {
                                                         throw StrictJson.fail("Unknown protected native resource");
                                                      }
                                                   }
                                                }

                                                var64 = var22;
                                             }

                                             if (var2) {
                                                break label581;
                                             }

                                             var63 = var64.isDirectory();
                                          }

                                          if (var63) {
                                             break label577;
                                          }

                                          var42.put(var23, var27.toByteArray());
                                       }

                                       if (!var2) {
                                          break label577;
                                       }
                                    }

                                    var10000 = var25;
                                 }

                                 if (var10000 != 0) {
                                    var10.put(var23, var27.toByteArray());
                                 }
                              }

                              if (!var2) {
                                 continue;
                              }
                           }

                           var11.expanded = var18;
                           var16.transferTo(OutputStream.nullOutputStream());
                           break label448;
                        }

                        throw StrictJson.fail("Archive CRC or length mismatch");
                     }

                     if (var14[0] != var3.size() || var1 != null && !MessageDigest.isEqual(var13.digest(), HexFormat.of().parseHex(var1.sha256()))) {
                        throw StrictJson.fail("Artifact digest mismatch");
                     }
                  } catch (Throwable var36) {
                     try {
                        var21.close();
                     } catch (Throwable var33) {
                        var36.addSuppressed(var33);
                     }

                     throw var36;
                  }

                  var21.close();
                  if (!var17.equals(var4.keySet())) {
                     throw StrictJson.fail("Missing local archive entries");
                  }
               } catch (Throwable var37) {
                  if (!var2 && var12 != null) {
                     try {
                        var12.close();
                     } catch (Throwable var32) {
                        var37.addSuppressed(var32);
                     }
                  }

                  throw var37;
               }

               FileChannel var65 = var12;
               if (!var2) {
                  if (var12 == null) {
                     break label567;
                  }

                  var65 = var12;
               }

               var65.close();
            }
         } catch (IllegalArgumentException var38) {
            throw new IOException("Malformed artifact archive", var38);
         }

         BasicFileAttributes var43 = attributes(var0);
         BasicFileAttributes var66 = var3;
         if (!var2) {
            if (var3.size() != var43.size()) {
               throw StrictJson.fail("Artifact changed during verification");
            }

            var66 = var3;
         }

         Object var67 = var66.lastModifiedTime();
         if (!var2) {
            if (!var67.equals(var43.lastModifiedTime())) {
               throw StrictJson.fail("Artifact changed during verification");
            }

            var67 = var3.fileKey();
         }

         if (Objects.equals(var67, var43.fileKey())) {
            byte[] var68 = var40;
            if (!var2) {
               if (var40 == null) {
                  throw StrictJson.fail("Missing embedded release metadata");
               }

               var68 = var41;
            }

            if (!var2) {
               if (var68 == null) {
                  throw StrictJson.fail("Missing embedded release metadata");
               }

               var68 = var40;
            }

            Identity var44 = properties(var68);
            JsonObject var45 = StrictJson.metadataObject(var41);
            String var69 = StrictJson.string(var45, "id", 128);
            if (!var2) {
               label272:
               if (var69.equals("larp-client")) {
                  JsonObject var70 = var45;
                  if (!var2) {
                     if (!StrictJson.string(var45, "version", 128).equals(var44.version())) {
                        break label272;
                     }

                     var70 = var45;
                  }

                  if (ModInventory.declared(var70, var10, 0, var11, false)) {
                     throw StrictJson.fail("Artifact declares a duplicate owned nested mod");
                  }

                  return new ArtifactVerifier.Archive(var44, var45, Map.copyOf(var42));
               }

               var69 = "Fabric mod identity mismatch";
            }

            throw StrictJson.fail(var69);
         } else {
            throw StrictJson.fail("Artifact changed during verification");
         }
      } else {
         throw StrictJson.fail("Artifact size mismatch or limit");
      }
   }

   private static BasicFileAttributes attributes(Path var0) throws IOException {
      boolean var10000 = StrictJson.x;
      BasicFileAttributes var2 = Files.readAttributes(var0, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
      boolean var1 = var10000;
      BasicFileAttributes var3 = var2;
      if (!var1) {
         if (!var2.isRegularFile()) {
            throw StrictJson.fail("Artifact must be a regular file without a symbolic link");
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.isSymbolicLink()) {
            throw StrictJson.fail("Artifact must be a regular file without a symbolic link");
         }

         var3 = var2;
      }

      return var3;
   }

   static void validName(String var0) throws IOException {
      boolean var1 = StrictJson.x;
      String var10000 = var0;
      if (!var1) {
         if (!var0.isEmpty()) {
            if (var1) {
               throw StrictJson.fail(var0);
            }

            if (var0.length() <= 1024) {
               if (var1) {
                  throw StrictJson.fail(var0);
               }

               if (!var0.startsWith("/")) {
                  if (var1) {
                     throw StrictJson.fail(var0);
                  }

                  if (var0.indexOf(92) < 0) {
                     if (var1) {
                        throw StrictJson.fail(var0);
                     }

                     label70:
                     if (var0.indexOf(58) < 0) {
                        var10000 = var0;
                        if (!var1) {
                           if (var0.chars().anyMatch(var0x -> {
                              boolean var1x = StrictJson.x;
                              int var10000x = var0x;
                              if (!var1x) {
                                 if (var0x >= 32) {
                                    if (var1x) {
                                       return com.larpclient.DecompiledValues.bool(var0x);
                                    }

                                    if (var0x != 127) {
                                       return false;
                                    }
                                 }

                                 var10000x = 1;
                              }

                              return com.larpclient.DecompiledValues.bool(var10000x);
                           })) {
                              break label70;
                           }

                           var10000 = var0;
                        }

                        if (!var1) {
                           var10000 = var10000.endsWith("/") ? var0.substring(0, var0.length() - 1) : var0;
                        }

                        String var2 = var10000;
                        String[] var3 = var2.split("/", -1);
                        int var4 = var3.length;
                        int var5 = 0;

                        while (true) {
                           if (var5 < var4) {
                              String var6 = var3[var5];
                              var10000 = var6;
                              if (var1) {
                                 break;
                              }

                              if (!var6.isEmpty()) {
                                 var10000 = var6;
                                 if (var1) {
                                    break;
                                 }

                                 if (!var6.equals(".")) {
                                    var10000 = var6;
                                    if (var1) {
                                       break;
                                    }

                                    if (!var6.equals("..")) {
                                       var5++;
                                       if (!var1) {
                                          continue;
                                       }

                                       return;
                                    }
                                 }
                              }

                              var10000 = "Unsafe archive component";
                              break;
                           }

                           return;
                        }

                        throw StrictJson.fail(var10000);
                     }
                  }
               }
            }
         }

         var10000 = "Unsafe archive path";
      }

      throw StrictJson.fail(var10000);
   }

   private static Identity properties(byte[] var0) throws IOException {
      boolean var10000 = StrictJson.x;
      Properties var2 = new Properties() {
         private static  String a;

         @Override
         public synchronized Object put(Object var1, Object var2x) {
            boolean var3 = StrictJson.x;
            Object var10000x = this;
            if (!var3) {
               if (this.containsKey(var1)) {
                  throw new IllegalArgumentException(a);
               }

               var10000x = super.put(var1, var2x);
            }

            return var10000x;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }
      };
      boolean var1 = var10000;

      try {
         var2.load(new ByteArrayInputStream(var0));
      } catch (IllegalArgumentException var4) {
         throw new IOException("Malformed identity properties", var4);
      }

      Properties var5 = var2;
      if (!var1) {
         if (!var2.stringPropertyNames().equals(IDENTITY_FIELDS)) {
            throw StrictJson.fail("Incomplete or unknown build identity fields");
         }

         var5 = var2;
      }

      return Identity.checked(
         var5.getProperty("product"),
         var2.getProperty("edition"),
         var2.getProperty("minecraftVersion"),
         var2.getProperty("loader"),
         var2.getProperty("channel"),
         var2.getProperty("flavor"),
         var2.getProperty("larpVersion"),
         var2.getProperty("buildId")
      );
   }

   private static void dependencies(JsonObject var0, Identity var1, Host var2) throws IOException {
      com.google.gson.JsonElement var17 = null;
      com.google.gson.JsonElement var27 = null;
      com.google.gson.JsonElement var25 = null;
      int var23 = 0;
      int var31 = 0;
      boolean var10000 = StrictJson.x;
      StrictJson.number(var0, "schemaVersion", 1L, 1L);
      boolean var3 = var10000;
      String var4 = StrictJson.string(var0, "environment", 16);
      String var20 = var4;
      if (!var3) {
         if (var4.equals("client")) {
            JsonObject var5 = StrictJson.child(var0, "depends");
            JsonObject var21 = var5;
            if (!var3) {
               if (!var5.keySet().containsAll(Set.of("minecraft", "java", "fabricloader"))) {
                  throw StrictJson.fail("Missing required Fabric dependencies");
               }

               var21 = var5;
            }

            Iterator var6 = var21.keySet().iterator();

            while (true) {
               if (var6.hasNext()) {
                  String var22 = (String)var6.next();

                  String var7;
                  String var8;
                  java.util.List<String> var16;
                  label208: {
                     label207:
                     while (true) {
                        var7 = var22;
                        if (var3) {
                           return;
                        }

                        String var9 = var7;
                        byte var10 = -1;
                        var23 = var9.hashCode();
                        label173:
                        if (!var3) {
                           switch (var23) {
                              case 695073197:
                                 var23 = (byte)(var9.equals("minecraft") ? 1 : 0);
                                 if (var3) {
                                    break label173;
                                 }

                                 if (var23 == 0) {
                                    break;
                                 }

                                 var10 = 0;
                                 if (!var3) {
                                    break;
                                 }
                              case 3254818:
                                 var23 = (byte)(var9.equals("java") ? 1 : 0);
                                 if (var3) {
                                    break label173;
                                 }

                                 if (var23 == 0) {
                                    break;
                                 }

                                 var10 = 1;
                                 if (!var3) {
                                    break;
                                 }
                              case -721429256:
                                 var23 = (byte)(var9.equals("fabricloader") ? 1 : 0);
                                 if (var3) {
                                    break label173;
                                 }

                                 if (var23 != 0) {
                                    var10 = 2;
                                 }
                           }

                           var23 = var10;
                        }
                        var8 = switch (var23) {
                           case 0 -> var1.minecraft();
                           case 1 -> Integer.toString(var2.javaVersion());
                           case 2 -> var2.loaderVersion();
                           default -> null;
                        };
                        var16 = new ArrayList();
                        var17 = var5.get(var7);
                        var25 = var17;
                        label194:
                        if (!var3) {
                           if (var17.isJsonPrimitive()) {
                              var25 = var17;
                              if (var3) {
                                 break label194;
                              }

                              if (var17.getAsJsonPrimitive().isString()) {
                                 var16.add(var17.getAsString());
                                 if (!var3) {
                                    break label208;
                                 }
                              }
                           }

                           var25 = var17;
                        }

                        if (!var3) {
                           if (!var25.isJsonArray()) {
                              throw StrictJson.fail("Invalid Fabric dependency predicate");
                           }

                           var25 = var17;
                        }

                        label230: {
                           JsonArray var26 = var25.getAsJsonArray();
                           if (!var3) {
                              if (var26.size() <= 0) {
                                 throw StrictJson.fail("Invalid Fabric dependency predicate");
                              }

                              var27 = var17;
                              if (var3) {
                                 break label230;
                              }

                              var26 = var17.getAsJsonArray();
                           }

                           if (var26.size() > 16) {
                              throw StrictJson.fail("Invalid Fabric dependency predicate");
                           }

                           var27 = var17;
                        }

                        Iterator var11 = var27.getAsJsonArray().iterator();

                        while (true) {
                           if (!var11.hasNext()) {
                              break label207;
                           }

                           JsonElement predicateEntry = (JsonElement)var11.next();
                           if (var3) {
                              break;
                           }

                           JsonElement var12 = predicateEntry;
                           predicateEntry = var12;
                           if (!var3) {
                              if (!var12.isJsonPrimitive()) {
                                 throw StrictJson.fail("Invalid Fabric dependency predicate");
                              }

                              predicateEntry = var12;
                           }

                           boolean var29 = predicateEntry.getAsJsonPrimitive().isString();
                           if (!var3) {
                              if (!var29) {
                                 throw StrictJson.fail("Invalid Fabric dependency predicate");
                              }

                              var16.add(var12.getAsString());
                           }

                           if (var3) {
                              break label207;
                           }
                        }
                     }

                     if (var3) {
                        throw StrictJson.fail("Invalid Fabric dependency predicate");
                     }
                  }

                  byte var18 = 0;

                  label162: {
                     for (String var13 : var16) {
                        var22 = var13;
                        if (!var3) {
                           var31 = var13.length();
                           if (var3) {
                              break label162;
                           }

                           if (var31 > 256) {
                              throw StrictJson.fail("Fabric dependency predicate limit");
                           }

                           var22 = var8;
                        }

                        label158: {
                           label236: {
                              if (!var3) {
                                 if (var22 != null) {
                                    break label236;
                                 }

                                 var22 = var13;
                              }

                              byte var32 = (byte)(com.larpclient.DecompiledValues.byteValue(var22.equals("*")));
                              if (!var3) {
                                 if (var32 == 0) {
                                    throw StrictJson.fail("Cannot verify required dependency: " + var7);
                                 }

                                 var32 = 1;
                              }

                              var18 = var32;
                              if (!var3) {
                                 break label158;
                              }
                           }

                           try {
                              var18 |= (byte)(VersionPredicate.parse(var13).test(Version.parse(var8)) ? 1 : 0);
                           } catch (VersionParsingException var15) {
                              throw new IOException("Malformed Fabric dependency: " + var7, var15);
                           }
                        }

                        if (var3) {
                           break;
                        }
                     }

                     var31 = var18;
                  }

                  if (var31 == 0) {
                     throw StrictJson.fail("Incompatible Fabric dependency: " + var7);
                  }

                  if (!var3) {
                     continue;
                  }
               }

               JsonObject var33 = var0;
               String var10001 = "breaks";
               if (!var3) {
                  if (!var0.has(var10001)) {
                     break;
                  }

                  var33 = var0;
                  var10001 = "breaks";
               }

               if (!StrictJson.child(var33, var10001).isEmpty()) {
                  throw StrictJson.fail("Artifact has unverified mod conflicts");
               }
               break;
            }

            return;
         }

         var20 = "Update is not a client mod";
      }

      throw StrictJson.fail(var20);
   }

   private static String nativePath(String var0) throws IOException {
      int var10000;
      String var2 = var0;
      boolean var1 = StrictJson.x;
      byte var3 = -1;
      var10000 = var2.hashCode();
      label33:
      if (!var1) {
         switch (var10000) {
            case -1317014307:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("linux-x64")));
               if (var1) {
                  break label33;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 1931142892:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("windows-x64")));
               if (var1) {
                  break label33;
               }

               if (var10000 != 0) {
                  var3 = 1;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> "larp/native/linux-x64.so";
         case 1 -> "larp/native/windows-x64.dll";
         default -> throw StrictJson.fail("Unsupported native platform");
      };
   }

   private static boolean nativeHeader(String var0, byte[] var1) {
      byte[] var11 = null;
      byte[] var13 = null;
      byte[] var20 = null;
      byte[] var22 = null;
      int var24 = 0;
      int var25 = 0;
      int var29 = 0;
      byte[] var9 = null;
      boolean var2;
      String var6;
      String var10001;
      label269: {
         var2 = StrictJson.x;
         int var10000 = var1.length;
         if (!var2) {
            if (var10000 < 64) {
               return false;
            }

            var6 = var0;
            var10001 = "linux-x64";
            if (var2) {
               break label269;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var0.equals(var10001)));
         }

         if (var10000 != 0) {
            byte[] var7 = var1;
            if (!var2) {
               if (var1[0] != 127) {
                  return false;
               }

               var7 = var1;
            }

            label272: {
               byte var8 = var7[1];
               if (!var2) {
                  if (var8 != 69) {
                     return false;
                  }

                  var9 = var1;
                  if (var2) {
                     break label272;
                  }

                  var8 = var1[2];
               }

               if (var8 != 76) {
                  return false;
               }

               var9 = var1;
            }

            label274: {
               byte var10 = var9[3];
               if (!var2) {
                  if (var10 != 70) {
                     return false;
                  }

                  var11 = var1;
                  var24 = 4;
                  if (var2) {
                     break label274;
                  }

                  var10 = var1[4];
               }

               if (var10 != 2) {
                  return false;
               }

               var11 = var1;
               var24 = 5;
            }

            byte var12 = var11[var24];
            if (!var2) {
               if (var12 != 1) {
                  return false;
               }

               var12 = var1[6];
            }

            label276: {
               if (!var2) {
                  if (var12 != 1) {
                     return false;
                  }

                  var13 = var1;
                  var25 = 16;
                  if (var2) {
                     break label276;
                  }

                  var12 = var1[16];
               }

               if (var12 != 3) {
                  return false;
               }

               var13 = var1;
               var25 = 17;
            }

            if (!var2) {
               if (var13[var25] != 0) {
                  return false;
               }

               var13 = var1;
               var25 = 18;
            }

            if (!var2) {
               if (var13[var25] != 62) {
                  return false;
               }

               var13 = var1;
               var25 = 19;
            }

            label278: {
               if (!var2) {
                  if (var13[var25] != 0) {
                     return false;
                  }

                  var13 = var1;
                  if (var2) {
                     break label278;
                  }

                  var25 = 20;
               }

               if (var13[var25] != 1) {
                  return false;
               }

               var13 = var1;
            }

            if (!var2) {
               if (var13[21] != 0) {
                  return false;
               }

               var13 = var1;
            }

            byte var26 = 22;
            if (!var2) {
               if (var13[22] != 0) {
                  return false;
               }

               var13 = var1;
               var26 = 23;
            }

            byte var14 = var13[var26];
            if (var2) {
               return com.larpclient.DecompiledValues.bool(var14);
            }

            if (var14 == 0) {
               return true;
            }

            return false;
         }

         var6 = var0;
         var10001 = "windows-x64";
      }

      byte var15 = (byte)(com.larpclient.DecompiledValues.byteValue(var6.equals(var10001)));
      if (!var2) {
         if (var15 != 0) {
            byte var31 = var1[0];
            if (var2) {
               return com.larpclient.DecompiledValues.bool(var31);
            }

            label253:
            if (var31 == 77) {
               byte[] var16 = var1;
               if (!var2) {
                  if (var1[1] != 90) {
                     break label253;
                  }

                  var16 = var1;
               }

               long var3 = Integer.toUnsignedLong(ByteBuffer.wrap(var16, 60, 4).order(ByteOrder.LITTLE_ENDIAN).getInt());
               long var30;
               int var17 = (var30 = var3 - 64L) == 0L ? 0 : (var30 < 0L ? -1 : 1);
               if (!var2) {
                  label238:
                  if (var17 >= 0) {
                     long var18 = var3;
                     if (!var2) {
                        if (var3 > var1.length - 26) {
                           break label238;
                        }

                        var18 = var3;
                     }

                     int var5;
                     label285: {
                        var5 = (int)var18;
                        byte var19 = var1[var5];
                        if (!var2) {
                           if (var19 != 80) {
                              return false;
                           }

                           var20 = var1;
                           if (var2) {
                              break label285;
                           }

                           var19 = var1[var5 + 1];
                        }

                        if (var19 != 69) {
                           return false;
                        }

                        var20 = var1;
                     }

                     label287: {
                        int var27 = var5;
                        if (!var2) {
                           if (var20[var5 + 2] != 0) {
                              return false;
                           }

                           var20 = var1;
                           if (var2) {
                              break label287;
                           }

                           var27 = var5 + 3;
                        }

                        if (var20[var27] != 0) {
                           return false;
                        }

                        var20 = var1;
                     }

                     int var28 = var5;
                     byte var10002 = 4;
                     if (!var2) {
                        if ((var20[var5 + 4] & 255) != 100) {
                           return false;
                        }

                        var20 = var1;
                        var28 = var5;
                        var10002 = 5;
                     }

                     label289: {
                        int var21 = var20[var28 + var10002] & 255;
                        if (!var2) {
                           if (var21 != 134) {
                              return false;
                           }

                           var22 = var1;
                           var29 = var5;
                           if (var2) {
                              break label289;
                           }

                           var21 = var1[var5 + 24] & 255;
                        }

                        if (var21 != 11) {
                           return false;
                        }

                        var22 = var1;
                        var29 = var5 + 25;
                     }

                     byte var23 = var22[var29];
                     if (var2) {
                        return com.larpclient.DecompiledValues.bool(var23);
                     }

                     if (var23 == 2) {
                        return true;
                     }

                     return false;
                  }

                  var17 = 0;
               }

               return com.larpclient.DecompiledValues.bool(var17);
            }
         }

         var15 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var15);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record Archive(Identity identity, JsonObject metadata, Map<String, byte[]> nativeHeaders) {
   }

   private record Central(long size, long crc, int method) {
   }
}
