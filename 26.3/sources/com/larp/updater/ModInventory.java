package com.larp.updater;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

final class ModInventory {
   static final int MAX_DEPTH = 4;
   static final int MAX_NESTED_ARCHIVE_BYTES = 33554432;
   static final long MAX_CAPTURED_BYTES = 67108864L;
   static final int MAX_ARCHIVES = 256;
   private static  String OWNED_ID;
   private static  String[] a;
   private static  String[] b;

   private ModInventory() {
   }

   static boolean raw(byte[] var0, int var1, ModInventory.Budget var2) throws IOException {
      byte[] var25 = null;
      ModInventory.Central var27 = null;
      long var30 = 0;
      ZipEntry var33 = null;
      boolean var3 = StrictJson.x;
      int var10000 = var1;
      if (!var3) {
         if (var1 > 4) {
            throw StrictJson.fail("Nested archive depth or count limit");
         }

         var10000 = ++var2.archives;
      }

      label267: {
         if (!var3) {
            if (var10000 > 256) {
               throw StrictJson.fail("Nested archive depth or count limit");
            }

            var25 = var0;
            if (var3) {
               break label267;
            }

            var10000 = var0.length;
         }

         if (var10000 == 0) {
            throw StrictJson.fail("Nested archive byte limit");
         }

         var25 = var0;
      }

      if (var25.length <= (var1 == 0 ? 134217728L : 33554432L)) {
         ModInventory.Directory var4 = central(var0);
         Map var5 = var4.entries;
         int var6 = 0;
         HashSet var7 = new HashSet();
         byte[] var8 = null;
         LinkedHashMap var9 = new LinkedHashMap();

         try {
            label270: {
               ZipInputStream var10 = new ZipInputStream(new ByteArrayInputStream(var0), StandardCharsets.UTF_8);

               try {
                  byte[] var11 = new byte[65536];

                  ZipEntry var12;
                  while ((var12 = var10.getNextEntry()) != null) {
                     if (var3) {
                        break label270;
                     }

                     var2.entry();
                     String var13 = var12.getName();
                     ArtifactVerifier.validName(var13);
                     ModInventory.Central var14 = (ModInventory.Central)var5.get(var13);
                     if (var14 == null) {
                        throw StrictJson.fail("Nested local/central mismatch");
                     }

                     label273: {
                        var10000 = (com.larpclient.DecompiledValues.integer(var7.add(var13)));
                        if (!var3) {
                           if (var10000 == 0) {
                              throw StrictJson.fail("Nested local/central mismatch");
                           }

                           var27 = var14;
                           if (var3) {
                              break label273;
                           }

                           var10000 = var14.method;
                        }

                        if (var10000 != var12.getMethod()) {
                           throw StrictJson.fail("Nested local/central mismatch");
                        }

                        var27 = var14;
                     }

                     if (!var3) {
                        if (var27.localOffset != var6) {
                           throw StrictJson.fail("Nested local/central mismatch");
                        }

                        var27 = var14;
                     }

                     label215: {
                        label275: {
                           var10000 = var27.nextLocalOffset;
                           if (!var3) {
                              var6 = var27.nextLocalOffset;
                              if (!var13.endsWith(".jar")) {
                                 break label275;
                              }

                              var10000 = (com.larpclient.DecompiledValues.integer(var12.isDirectory()));
                           }

                           if (var3) {
                              break label215;
                           }

                           if (var10000 == 0) {
                              var10000 = 1;
                              break label215;
                           }
                        }

                        var10000 = 0;
                     }

                     int var15;
                     label204: {
                        var15 = var10000;
                        var10000 = (com.larpclient.DecompiledValues.integer(var13.equals("fabric.mod.json")));
                        if (!var3) {
                           if (var10000 != 0) {
                              var10000 = 131072;
                              break label204;
                           }

                           var10000 = var15;
                        }

                        if (!var3) {
                           var10000 = var10000 != 0 ? 33554432 : 0;
                        }
                     }

                     int var16 = var10000;
                     ByteArrayOutputStream var17 = var16 > 0 ? new ByteArrayOutputStream() : null;
                     CRC32 var18 = new CRC32();
                     long var19 = 0L;

                     while (true) {
                        int var21;
                        if ((var21 = var10.read(var11)) != -1) {
                           var30 = var19;
                           if (var3) {
                              break;
                           }

                           long var31 = var19 + var21;
                           if (!var3) {
                              var19 = var31;
                              var2.expanded(var21);
                              if (var19 > var14.size) {
                                 throw StrictJson.fail("Nested expanded entry limit");
                              }

                              var31 = var19;
                           }

                           if (var31 > 134217728L) {
                              throw StrictJson.fail("Nested expanded entry limit");
                           }

                           var18.update(var11, 0, var21);
                           if (var17 == null) {
                              continue;
                           }

                           long var37;
                           var10000 = (var37 = var19 - var16) == 0L ? 0 : (var37 < 0L ? -1 : 1);
                           if (!var3) {
                              if (var10000 > 0) {
                                 throw StrictJson.fail("Nested resource byte limit");
                              }

                              var10000 = var15;
                           }

                           if (var10000 != 0) {
                              var2.capture(var21);
                           }

                           var17.write(var11, 0, var21);
                           if (!var3) {
                              continue;
                           }
                        }

                        var10.closeEntry();
                        var30 = var19;
                        break;
                     }

                     label279: {
                        label280: {
                           ModInventory.Central var10001 = var14;
                           if (!var3) {
                              if (var30 != var14.size) {
                                 throw StrictJson.fail("Nested archive CRC or size mismatch");
                              }

                              var30 = var18.getValue();
                              if (var3) {
                                 break label280;
                              }

                              var10001 = var14;
                           }

                           if (var30 != var10001.crc) {
                              throw StrictJson.fail("Nested archive CRC or size mismatch");
                           }

                           var33 = var12;
                           if (var3) {
                              break label279;
                           }

                           var30 = var12.getCrc();
                        }

                        if (var30 != var14.crc) {
                           throw StrictJson.fail("Nested archive CRC or size mismatch");
                        }

                        var33 = var12;
                     }

                     long var38;
                     var10000 = (var38 = var33.getSize() - var14.size) == 0L ? 0 : (var38 < 0L ? -1 : 1);
                     if (!var3) {
                        if (var10000 != 0) {
                           throw StrictJson.fail("Nested archive CRC or size mismatch");
                        }

                        var10000 = (com.larpclient.DecompiledValues.integer(var13.equals("fabric.mod.json")));
                     }

                     label152: {
                        if (!var3) {
                           if (var10000 != 0) {
                              var8 = var17.toByteArray();
                              if (!var3) {
                                 break label152;
                              }
                           }

                           var10000 = var15;
                        }

                        if (var10000 != 0) {
                           var9.put(var13, var17.toByteArray());
                        }
                     }

                     if (var3) {
                        break;
                     }
                  }
               } catch (Throwable var23) {
                  try {
                     var10.close();
                  } catch (Throwable var22) {
                     var23.addSuppressed(var22);
                  }

                  throw var23;
               }

               var10.close();
            }
         } catch (IllegalArgumentException var24) {
            throw new IOException("Malformed nested archive", var24);
         }

         var10000 = var6;
         if (!var3) {
            if (var6 != var4.offset) {
               throw StrictJson.fail("Missing nested archive local entries");
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var7.equals(var5.keySet())));
         }

         if (var10000 != 0) {
            byte[] var36 = var8;
            if (!var3) {
               if (var8 == null) {
                  return false;
               }

               var36 = var8;
            }

            return declared(StrictJson.metadataObject(var36), var9, var1, var2, true);
         } else {
            throw StrictJson.fail("Missing nested archive local entries");
         }
      } else {
         throw StrictJson.fail("Nested archive byte limit");
      }
   }

   static boolean declared(JsonObject var0, Map<String, byte[]> var1, int var2, ModInventory.Budget var3, boolean var4) throws IOException {
      JsonObject var25 = null;
      boolean var34 = false;
      boolean var5;
      long var22;
      label224: {
         var5 = StrictJson.x;
         JsonObject var10000 = var0;
         if (!var5) {
            if (!var0.has("schemaVersion")) {
               var22 = 0L;
               break label224;
            }

            var10000 = var0;
         }

         var22 = StrictJson.number(var10000, "schemaVersion", 0L, 1L);
      }

      long var6 = var22;
      String var8 = StrictJson.string(var0, "id", 64);
      validId(var8);
      String var9 = StrictJson.string(var0, "version", 128);
      boolean var23 = var9.isEmpty();
      if (!var5) {
         if (var23) {
            throw StrictJson.fail("Missing mod inventory version");
         }

         var23 = var4;
      }

      label217: {
         label227: {
            if (!var5) {
               if (!var23) {
                  break label227;
               }

               var23 = "larp-client".equals(var8);
            }

            if (var5) {
               break label217;
            }

            if (var23) {
               var23 = true;
               break label217;
            }
         }

         var23 = false;
      }

      boolean var10;
      JsonElement var11;
      JsonElement nestedJars = null;
      JsonElement nestedView = null;
      label203: {
         label229: {
            String var10001;
            label242: {
               var10 = var23;
               long var35;
               int var24 = (var35 = var6 - 0L) == 0L ? 0 : (var35 < 0L ? -1 : 1);
               if (!var5) {
                  label198: {
                     if ((var24 == 0)) {
                        var25 = var0;
                        var10001 = "jars";
                        if (!var5) {
                           if (var0.has(var10001)) {
                              throw StrictJson.fail("Ambiguous legacy nested mod declarations");
                           }

                           var25 = var0;
                           var10001 = "provides";
                        }

                        if (var5) {
                           break label198;
                        }

                        if (var25.has(var10001)) {
                           throw StrictJson.fail("Ambiguous legacy nested mod declarations");
                        }
                     }

                     var25 = var0;
                     var10001 = "provides";
                  }

                  if (var5) {
                     break label242;
                  }

                  var24 = (var25.has(var10001) ? 1 : 0);
               }

               if (com.larpclient.DecompiledValues.bool(var24)) {
                  var11 = var0.get("provides");
                  JsonElement providedEntry = var11;
                  if (!var5) {
                     if (!var11.isJsonArray()) {
                        throw StrictJson.fail("Invalid provided mod identifiers");
                     }

                     providedEntry = var11;
                  }

                  if (providedEntry.getAsJsonArray().size() > 128) {
                     throw StrictJson.fail("Invalid provided mod identifiers");
                  }

                  HashSet var12 = new HashSet();

                  for (JsonElement var27 : var11.getAsJsonArray()) {
                     if (var5) {
                        break label203;
                     }

                     JsonElement var14 = var27;
                     providedEntry = var14;
                     if (!var5) {
                        if (!var14.isJsonPrimitive()) {
                           throw StrictJson.fail("Invalid provided mod identifier");
                        }

                        providedEntry = var14;
                     }

                     if (!var5) {
                        if (!providedEntry.getAsJsonPrimitive().isString()) {
                           throw StrictJson.fail("Invalid provided mod identifier");
                        }

                        providedEntry = var14;
                     }

                     String var15 = providedEntry.getAsString();
                     validId(var15);
                     boolean var26 = var12.add(var15);
                     if (!var5) {
                        if (!var26) {
                           throw StrictJson.fail("Duplicate provided mod identifier");
                        }

                        var26 = var10;
                     }

                     label184: {
                        label236: {
                           var34 = var4;
                           if (!var5) {
                              if (!var4) {
                                 break label236;
                              }

                              var34 = "larp-client".equals(var15);
                           }

                           if (var5) {
                              break label184;
                           }

                           if (var34) {
                              var34 = true;
                              break label184;
                           }
                        }

                        var34 = false;
                     }

                     var10 = var26 | var34;
                     if (var5) {
                        break;
                     }
                  }
               }

               var25 = var0;
               nestedJars = var25;
               if (var5) {
                  break label229;
               }

               var10001 = "jars";
            }

            if (!var25.has(var10001)) {
               return var10;
            }

            nestedJars = var0.get("jars");
         }

         var11 = nestedJars;
         nestedView = var11;
      }

      if (!var5) {
         if (!nestedView.isJsonArray()) {
            throw StrictJson.fail("Invalid nested jar declarations");
         }

         nestedView = var11;
      }

      if (nestedView.getAsJsonArray().size() <= 256) {
         HashSet var18 = new HashSet();
         Iterator var19 = var11.getAsJsonArray().iterator();

         while (true) {
            if (var19.hasNext()) {
               JsonElement var20 = (JsonElement)var19.next();
               JsonElement var30 = var20;
               if (!var5) {
                  boolean var31 = var20.isJsonObject();
                  if (var5) {
                     return var31;
                  }

                  if (!var31) {
                     throw StrictJson.fail("Invalid nested jar declaration");
                  }

                  var30 = var20;
               }

               JsonObject var21 = var30.getAsJsonObject();
               String var16 = StrictJson.string(var21, "file", 1024);
               if (var5) {
                  throw StrictJson.fail(var16);
               }

               ArtifactVerifier.validName(var16);
               if (!var16.endsWith(".jar")) {
                  break;
               }

               Object var33 = var18;
               if (!var5) {
                  if (!var18.add(var16)) {
                     break;
                  }

                  var33 = var1.get(var16);
               }

               byte[] var17 = (byte[])var33;
               if (!var5) {
                  if (var17 == null) {
                     throw StrictJson.fail("Missing declared nested jar");
                  }

                  var10 |= raw(var17, var2 + 1, var3);
               }

               if (!var5) {
                  continue;
               }
            }

            return var10;
         }

         throw StrictJson.fail("Invalid or duplicate nested jar path");
      } else {
         throw StrictJson.fail("Invalid nested jar declarations");
      }
   }

   private static void validId(String var0) throws IOException {
      boolean var1 = StrictJson.x;
      String var10000 = var0;
      if (!var1) {
         if (var0.matches("[a-z][a-z0-9_-]{1,63}")) {
            return;
         }

         var10000 = "Invalid Fabric mod identifier";
      }

      throw StrictJson.fail(var10000);
   }

   private static ModInventory.Directory central(byte[] var0) throws IOException {
      int var36 = 0;
      int var37 = 0;
      long var39 = 0;
      int var40 = 0;
      int var43 = 0;
      long var44 = 0;
      long var49 = 0;
      int var53 = 0;
      long var55 = 0;
      Object var56 = null;
      long var58 = 0;
      long var61 = 0;
      int var2 = -1;
      int var3 = var0.length - 22;
      boolean var1 = StrictJson.x;

      int var57;
      byte[] var10000;
      byte var10002;
      label362: {
         label355: {
            while (true) {
               label352:
               if (var3 >= Math.max(0, var0.length - 65557)) {
                  var10000 = var0;
                  var57 = var3;
                  if (var1) {
                     break;
                  }

                  label349: {
                     label365: {
                        long var35 = u32(var0, var3);
                        if (!var1) {
                           if (var35 != 101010256L) {
                              break label349;
                           }

                           var36 = var3;
                           if (var1) {
                              break label365;
                           }

                           var35 = var3 + 22L + u16(var0, var3 + 20);
                        }

                        if (var35 != var0.length) {
                           break label349;
                        }

                        var36 = var3;
                     }

                     var2 = var36;
                     if (!var1) {
                        break label352;
                     }
                  }

                  var3--;
                  if (!var1) {
                     continue;
                  }
               }

               var37 = var2;
               if (var1) {
                  break label355;
               }

               if (var2 < 0) {
                  throw StrictJson.fail("Missing or ambiguous nested ZIP directory");
               }

               var10000 = var0;
               var57 = var2;
               var10002 = 4;
               if (var1) {
                  break label362;
               }

               var57 = var2 + 4;
               break;
            }

            var37 = u16(var10000, var57);
         }

         if (var37 != 0) {
            throw StrictJson.fail("Missing or ambiguous nested ZIP directory");
         }

         var10000 = var0;
         var57 = var2;
         var10002 = 6;
      }

      label367: {
         if (!var1) {
            if (u16(var10000, var57 + var10002) != 0) {
               throw StrictJson.fail("Missing or ambiguous nested ZIP directory");
            }

            var10000 = var0;
            var57 = var2;
            if (var1) {
               break label367;
            }

            var10002 = 8;
         }

         if (u16(var10000, var57 + var10002) != u16(var0, var2 + 10)) {
            throw StrictJson.fail("Missing or ambiguous nested ZIP directory");
         }

         var3 = u16(var0, var2 + 10);
         var10000 = var0;
         var57 = var2 + 12;
      }

      long var6;
      label370: {
         long var4;
         label371: {
            var4 = u32(var10000, var57);
            var6 = u32(var0, var2 + 16);
            int var38 = var3;
            if (!var1) {
               if (var3 == 65535) {
                  throw StrictJson.fail("Unsupported nested ZIP directory bounds");
               }

               var39 = var6;
               var58 = var4;
               if (var1) {
                  break label371;
               }

               long var64;
               var38 = (var64 = var6 + var4 - var2) == 0L ? 0 : (var64 < 0L ? -1 : 1);
            }

            if (var38 != 0) {
               throw StrictJson.fail("Unsupported nested ZIP directory bounds");
            }

            var39 = var6;
            if (var1) {
               break label370;
            }

            var58 = var0.length;
         }

         if (var39 > var58) {
            throw StrictJson.fail("Unsupported nested ZIP directory bounds");
         }

         var39 = var4;
      }

      if (!var1) {
         if (var39 > var0.length) {
            throw StrictJson.fail("Unsupported nested ZIP directory bounds");
         }

         var39 = var6;
      }

      int var8 = (int)var39;
      LinkedHashMap var9 = new LinkedHashMap();
      HashSet var10 = new HashSet();
      long var11 = 0L;
      int var13 = 0;

      while (true) {
         if (var13 < var3) {
            label375: {
               var40 = var8;
               if (!var1) {
                  var57 = var2;
                  if (var1) {
                     break;
                  }

                  if (var8 > var2 - 46) {
                     throw StrictJson.fail("Malformed nested ZIP directory entry");
                  }

                  var10000 = var0;
                  var57 = var8;
                  if (var1) {
                     break label375;
                  }

                  long var65;
                  var40 = (var65 = u32(var0, var8) - 33639248L) == 0L ? 0 : (var65 < 0L ? -1 : 1);
               }

               if (var40 != 0) {
                  throw StrictJson.fail("Malformed nested ZIP directory entry");
               }

               var10000 = var0;
               var57 = var8 + 8;
            }

            int var14 = u16(var10000, var57);
            int var15 = u16(var0, var8 + 10);
            int var16 = u16(var0, var8 + 28);
            long var17 = u32(var0, var8 + 16);
            long var19 = u32(var0, var8 + 20);
            long var21 = u32(var0, var8 + 24);
            long var23 = u32(var0, var8 + 42);
            int var25 = var8 + 46 + var16 + u16(var0, var8 + 30) + u16(var0, var8 + 32);
            int var42 = var25;
            if (!var1) {
               if (var25 > var2) {
                  throw StrictJson.fail("Unsafe nested ZIP directory entry");
               }

               var42 = var16;
            }

            if (!var1) {
               if (var42 == 0) {
                  throw StrictJson.fail("Unsafe nested ZIP directory entry");
               }

               long var66;
               var42 = (var66 = var23 - var6) == 0L ? 0 : (var66 < 0L ? -1 : 1);
            }

            if (!var1) {
               if (var42 >= 0) {
                  throw StrictJson.fail("Unsafe nested ZIP directory entry");
               }

               var42 = (com.larpclient.DecompiledValues.integer(var10.add(var23)));
            }

            label377: {
               if (!var1) {
                  if (var42 == 0) {
                     throw StrictJson.fail("Unsafe nested ZIP directory entry");
                  }

                  var43 = var14;
                  if (var1) {
                     break label377;
                  }

                  var42 = var14 & 1;
               }

               if (var42 != 0) {
                  throw StrictJson.fail("Unsafe nested ZIP directory entry");
               }

               var43 = var15;
            }

            label379: {
               label188:
               if (!var1) {
                  if (var43 != 0) {
                     var43 = var15;
                     if (var1) {
                        break label188;
                     }

                     if (var15 != 8) {
                        throw StrictJson.fail("Unsafe nested ZIP directory entry");
                     }
                  }

                  var44 = var19;
                  var61 = var0.length;
                  if (var1) {
                     break label379;
                  }

                  long var67;
                  var43 = (var67 = var19 - var61) == 0L ? 0 : (var67 < 0L ? -1 : 1);
               }

               if (var43 > 0) {
                  throw StrictJson.fail("Unsafe nested ZIP directory entry");
               }

               var44 = var21;
               var61 = 134217728L;
            }

            long var68;
            int var45 = (var68 = var44 - var61) == 0L ? 0 : (var68 < 0L ? -1 : 1);
            if (!var1) {
               if (var45 > 0) {
                  throw StrictJson.fail("Unsafe nested ZIP directory entry");
               }

               var45 = u16(var0, var8 + 34);
            }

            if (var45 != 0) {
               throw StrictJson.fail("Unsafe nested ZIP directory entry");
            }

            String var26;
            try {
               var26 = StandardCharsets.UTF_8
                  .newDecoder()
                  .onMalformedInput(CodingErrorAction.REPORT)
                  .decode(ByteBuffer.wrap(var0, var8 + 46, var16))
                  .toString();
            } catch (CharacterCodingException var34) {
               throw StrictJson.fail("Invalid nested ZIP name encoding");
            }

            if (var1) {
               throw StrictJson.fail(var26);
            }

            ArtifactVerifier.validName(var26);
            if (var23 > var6 - 30L) {
               throw StrictJson.fail("Invalid nested local header offset");
            }

            long var47 = u32(var0, (int)var23);
            if (!var1) {
               if (var47 != 67324752L) {
                  throw StrictJson.fail("Invalid nested local header offset");
               }

               var47 = var23;
            }

            int var27;
            int var28;
            long var32;
            label382: {
               var27 = (int)var47;
               var28 = u16(var0, var27 + 26);
               int var29 = u16(var0, var27 + 28);
               long var30 = var23 + 30L + var28 + var29;
               var32 = var30 + var19;
               int var48 = var28;
               if (!var1) {
                  if (var28 != var16) {
                     throw StrictJson.fail("Ambiguous nested local header");
                  }

                  var49 = var30;
                  if (var1) {
                     break label382;
                  }

                  long var69;
                  var48 = (var69 = var30 - var6) == 0L ? 0 : (var69 < 0L ? -1 : 1);
               }

               if (var48 > 0) {
                  throw StrictJson.fail("Ambiguous nested local header");
               }

               var49 = var32;
            }

            label384: {
               long var70;
               int var50 = (var70 = var49 - var6) == 0L ? 0 : (var70 < 0L ? -1 : 1);
               if (!var1) {
                  if (var50 > 0) {
                     throw StrictJson.fail("Ambiguous nested local header");
                  }

                  var10000 = var0;
                  if (var1) {
                     break label384;
                  }

                  var50 = u16(var0, var27 + 6);
               }

               if (var50 != var14) {
                  throw StrictJson.fail("Ambiguous nested local header");
               }

               var10000 = var0;
            }

            label386: {
               var57 = var27;
               if (!var1) {
                  if (u16(var10000, var27 + 8) != var15) {
                     throw StrictJson.fail("Ambiguous nested local header");
                  }

                  var10000 = var0;
                  var57 = var8 + 46;
               }

               int var52 = (com.larpclient.DecompiledValues.integer(Arrays.equals(var10000, var57, var8 + 46 + var16, var0, var27 + 30, var27 + 30 + var28)));
               if (!var1) {
                  if (var52 == 0) {
                     throw StrictJson.fail("Ambiguous nested local header");
                  }

                  var53 = var14;
                  if (var1) {
                     break label386;
                  }

                  var52 = var14 & 8;
               }

               label227: {
                  if (var52 != 0) {
                     long var54 = var32;
                     long var63 = var6;
                     if (!var1) {
                        if (var32 > var6 - 12L) {
                           throw StrictJson.fail("Truncated nested data descriptor");
                        }

                        var54 = var32;
                        var63 = u32(var0, (int)var32);
                     }

                     if (!var1) {
                        var63 = var63 == 134695760L ? 16L : 12L;
                     }

                     var55 = var54 + var63;
                     if (var1) {
                        break label227;
                     }

                     var32 = var55;
                     if (var32 > var6) {
                        throw StrictJson.fail("Truncated nested data descriptor");
                     }
                  }

                  var11 += var21;
                  var55 = var11;
               }

               long var71;
               var53 = (var71 = var55 - 536870912L) == 0L ? 0 : (var71 < 0L ? -1 : 1);
            }

            label389: {
               if (!var1) {
                  if (var53 > 0) {
                     throw StrictJson.fail("Nested declared expanded limit");
                  }

                  var56 = var26;
                  if (var1) {
                     break label389;
                  }

                  var53 = (var26.endsWith("/") ? 1 : 0);
               }

               if (var53 != 0 && var21 != 0L) {
                  throw StrictJson.fail("Nested declared expanded limit");
               }

               var56 = var9.putIfAbsent(var26, new ModInventory.Central(var21, var17, var15, var27, (int)var32));
            }

            if (var56 != null) {
               throw StrictJson.fail("Duplicate nested ZIP entry");
            }

            var8 = var25;
            var13++;
            if (!var1) {
               continue;
            }
         }

         var40 = var8;
         var57 = var2;
         break;
      }

      if (var40 != var57) {
         throw StrictJson.fail("Nested ZIP directory size mismatch");
      } else {
         return new ModInventory.Directory(var9, (int)var6);
      }
   }

   private static int u16(byte[] var0, int var1) {
      return Short.toUnsignedInt(ByteBuffer.wrap(var0, var1, 2).order(ByteOrder.LITTLE_ENDIAN).getShort());
   }

   private static long u32(byte[] var0, int var1) {
      return Integer.toUnsignedLong(ByteBuffer.wrap(var0, var1, 4).order(ByteOrder.LITTLE_ENDIAN).getInt());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   static final class Budget {
      long expanded;
      long captured;
      int entries;
      int archives;
      private static  String[] a;
      private static  String[] b;

      void expanded(long var1) throws IOException {
         this.expanded += var1;
         if (this.expanded > 536870912L) {
            throw StrictJson.fail("Nested aggregate expanded limit");
         }
      }

      void capture(long var1) throws IOException {
         this.captured += var1;
         if (this.captured > 67108864L) {
            throw StrictJson.fail("Nested aggregate capture limit");
         }
      }

      void entry() throws IOException {
         if (++this.entries > 65535) {
            throw StrictJson.fail("Nested aggregate entry limit");
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private record Central(long size, long crc, int method, int localOffset, int nextLocalOffset) {
   }

   private record Directory(Map<String, ModInventory.Central> entries, int offset) {
   }
}
