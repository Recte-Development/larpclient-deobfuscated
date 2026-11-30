package com.larpclient.auth;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.NativeLong;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Objects;
import java.util.TreeSet;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public final class u {
   static String i;
   static Path X;
   private static String s;
   private static  String[] a;
   private static  String[] b;

   private u() {
   }

   public static synchronized String y() {
      boolean var0 = l.v;
      String var10000 = s;
      if (!var0) {
         if (s == null) {
            try {
               label47: {
                  boolean var3 = Platform.isWindows();
                  if (!var0) {
                     if (var3) {
                        s = o("smbios", x());
                        if (!var0) {
                           break label47;
                        }
                     }

                     var3 = Platform.isLinux();
                  }

                  if (!var0) {
                     if (var3) {
                        s = t(Path.of("/etc/machine-id"), Path.of("/sys/class/net"), u::f);
                        if (!var0) {
                           break label47;
                        }
                     }

                     var3 = Platform.isMac();
                  }

                  if (var3) {
                     s = o("macos-platform-uuid", O(U()));
                     if (!var0) {
                        break label47;
                     }
                  }

                  throw new IOException("Unsupported hardware identity platform");
               }
            } catch (IOException | RuntimeException | LinkageError var2) {
               throw new IllegalStateException("Cannot read machine hardware identity; check system access and retry", var2);
            }
         }

         var10000 = s;
      }

      return var10000;
   }

   private static String o(String var0, String var1) {
      return "hw2_" + l.N("larp-hardware-v2\n" + var0 + "\n" + var1);
   }

   private static String x() throws IOException {
      int var10000 = (com.larpclient.DecompiledValues.integer(l.v));
      Function var1 = NativeLibrary.getInstance("kernel32").getFunction("GetSystemFirmwareTable", 63);
      boolean var0 = com.larpclient.DecompiledValues.bool(var10000);
      int var2 = var1.invokeInt(new Object[]{1381190978, 0, null, 0});
      var10000 = var2;
      if (!var0) {
         if (var2 < 8) {
            throw new IOException("Invalid SMBIOS table size");
         }

         var10000 = var2;
      }

      if (var10000 <= 1048576) {
         Memory var3 = new Memory(var2);

         String var5;
         try {
            int var4 = var1.invokeInt(new Object[]{1381190978, 0, var3, var2});
            if (var4 != var2) {
               throw new IOException("SMBIOS table read failed");
            }

            var5 = Y(var3.getByteArray(0L, var4));
         } catch (Throwable var7) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }

            throw var7;
         }

         var3.close();
         return var5;
      } else {
         throw new IOException("Invalid SMBIOS table size");
      }
   }

   static String Y(byte[] var0) throws IOException {
      int var12 = 0;
      int var13 = 0;
      boolean var1 = l.v;
      byte[] var10000 = var0;
      if (!var1) {
         if (var0.length < 8) {
            throw new IOException("Missing SMBIOS header");
         }

         var10000 = var0;
      }

      int var2 = ByteBuffer.wrap(var10000, 4, 4).order(ByteOrder.LITTLE_ENDIAN).getInt();
      int var9 = var2;
      if (!var1) {
         if (var2 < 4) {
            throw new IOException("Invalid SMBIOS data length");
         }

         var9 = var2;
      }

      if (!var1) {
         if (var9 != var0.length - 8) {
            throw new IOException("Invalid SMBIOS data length");
         }

         var9 = var0.length;
      }

      int var3 = var9;
      int var4 = 8;

      while (var4 + 4 <= var3) {
         int var5 = Byte.toUnsignedInt(var0[var4]);
         var10000 = var0;

         byte var10001;
         label122:
         while (true) {
            int var6 = Byte.toUnsignedInt(var10000[var4 + 1]);
            int var11 = var6;
            if (!var1) {
               if (var6 < 4) {
                  throw new IOException("Invalid SMBIOS structure");
               }

               var11 = var6;
            }

            if (!var1) {
               if (var11 > var3 - var4) {
                  throw new IOException("Invalid SMBIOS structure");
               }

               var11 = var5;
            }

            if (!var1) {
               if (var11 == 1) {
                  if (var6 < 24) {
                     throw new IOException("Missing SMBIOS system UUID");
                  }

                  String var8 = HexFormat.of().formatHex(var0, var4 + 8, var4 + 24);
                  String var14 = var8;
                  String var15 = "0";
                  byte var10002 = 32;
                  if (!var1) {
                     if (var8.equals("0".repeat(32))) {
                        throw new IOException("Unavailable SMBIOS system UUID");
                     }

                     var14 = var8;
                     if (var1) {
                        return var8;
                     }

                     var15 = "f";
                     var10002 = 32;
                  }

                  if (var14.equals(var15.repeat(var10002))) {
                     throw new IOException("Unavailable SMBIOS system UUID");
                  }

                  return var8;
               }

               var11 = var5;
            }

            if (!var1) {
               if (var11 == 127) {
                  throw new IOException("Missing SMBIOS system UUID");
               }

               var11 = var4 + var6;
            }

            int var7 = var11;

            while (true) {
               label117:
               if (var7 + 1 < var3) {
                  var10000 = var0;
                  if (var1) {
                     continue label122;
                  }

                  label152: {
                     if (!var1) {
                        if (var0[var7] != 0) {
                           break label152;
                        }

                        var10000 = var0;
                     }

                     var12 = var10000[var7 + 1];
                     if (var1) {
                        break;
                     }

                     if (var12 == 0) {
                        break label117;
                     }
                  }

                  var7++;
                  if (!var1) {
                     continue;
                  }
               }

               var13 = var7;
               var10001 = 1;
               if (var1) {
                  break label122;
               }

               var12 = var7 + 1;
               break;
            }

            if (var12 >= var3) {
               throw new IOException("Unterminated SMBIOS structure");
            }

            var13 = var7;
            var10001 = 2;
            break;
         }

         var4 = var13 + var10001;
         if (var1) {
            break;
         }
      }

      throw new IOException("Missing SMBIOS system UUID");
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String U() throws IOException {
      NativeLibrary var1 = NativeLibrary.getInstance("/System/Library/Frameworks/IOKit.framework/IOKit");
      NativeLibrary var2 = NativeLibrary.getInstance("/System/Library/Frameworks/CoreFoundation.framework/CoreFoundation");
      boolean var10000 = l.v;
      Pointer var3 = var1.getFunction("IOServiceMatching").invokePointer(new Object[]{"IOPlatformExpertDevice"});
      boolean var0 = var10000;
      if (var3 == null) {
         throw new IOException("IOKit platform matching failed");
      }

      int var4 = var1.getFunction("IOServiceGetMatchingService").invokeInt(new Object[]{0, var3});
      if (var4 == 0) {
         throw new IOException("IOKit platform device is unavailable");
      }

      Pointer var5 = null;
      Pointer var6 = null;
      boolean var15 = false /* VF: Semaphore variable */;

      String var10;
      label156: {
         try {
            var15 = true;
            var5 = var2.getFunction("CFStringCreateWithCString").invokePointer(new Object[]{null, "IOPlatformUUID", 134217984});
            Pointer var23 = var5;
            if (!var0) {
               if (var5 == null) {
                  throw new IOException("Platform UUID key allocation failed");
               }

               var23 = var1.getFunction("IORegistryEntryCreateCFProperty").invokePointer(new Object[]{var4, var5, null, 0});
            }

            var6 = var23;
            var10000 = (boolean)var6;
            if (!var0) {
               if (var6 == null) {
                  throw new IOException("IOPlatformUUID is unavailable");
               }

               var10000 = (boolean)var2.getFunction("CFGetTypeID").invoke(NativeLong.class, new Object[]{var6});
            }

            Object var7 = var10000;
            if (!var7.equals(var2.getFunction("CFStringGetTypeID").invoke(NativeLong.class, new Object[0]))) {
               throw new IOException("IOPlatformUUID is not a string");
            }

            Memory var8 = new Memory(64L);

            try {
               var8.clear();
               int var9 = var2.getFunction("CFStringGetCString").invokeInt(new Object[]{var6, var8, new NativeLong(64L), 134217984});
               if ((var9 & 0xFF) == 0) {
                  throw new IOException("IOPlatformUUID read failed");
               }

               var10 = var8.getString(0L, "US-ASCII");
            } catch (Throwable var17) {
               try {
                  var8.close();
               } catch (Throwable var16) {
                  var17.addSuppressed(var16);
               }

               throw var17;
            }

            var10000 = (boolean)var8;
            if (var0) {
               var15 = false;
               break label156;
            }

            var8.close();
            var15 = false;
         } finally {
            if (var15) {
               Pointer var22 = var6;
               if (!var0) {
                  if (var6 != null) {
                     var2.getFunction("CFRelease").invokeVoid(new Object[]{var6});
                  }

                  var22 = var5;
               }

               if (var22 != null) {
                  var2.getFunction("CFRelease").invokeVoid(new Object[]{var5});
               }

               var1.getFunction("IOObjectRelease").invokeInt(new Object[]{var4});
            }
         }

         if (var6 != null) {
            var2.getFunction("CFRelease").invokeVoid(new Object[]{var6});
         }

         var10000 = (boolean)var5;
      }

      if (var10000 != null) {
         var2.getFunction("CFRelease").invokeVoid(new Object[]{var5});
      }

      var1.getFunction("IOObjectRelease").invokeInt(new Object[]{var4});
      return var10;
   }

   static String O(String var0) throws IOException {
      boolean var10000 = l.v;
      String var2 = var0.trim().toLowerCase(Locale.ROOT);
      boolean var1 = var10000;
      String var4 = var2;
      if (!var1) {
         if (!var2.matches("[a-f0-9]{8}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{12}")) {
            throw new IOException("Invalid macOS platform UUID");
         }

         var4 = var2.replace("-", "");
      }

      String var3 = var4;
      String var5 = var3;
      String var10001 = "0";
      byte var10002 = 32;
      if (!var1) {
         if (var3.equals("0".repeat(32))) {
            throw new IOException("Unavailable macOS platform UUID");
         }

         var5 = var3;
         if (var1) {
            return var3;
         }

         var10001 = "f";
         var10002 = 32;
      }

      if (var5.equals(var10001.repeat(var10002))) {
         throw new IOException("Unavailable macOS platform UUID");
      } else {
         return var3;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static String t(Path var0, Path var1, UnaryOperator<String> var2) throws IOException {
      Path var22 = null;
      RuntimeException var23 = null;
      boolean var10000 = l.v;
      String var4 = L(var0).toLowerCase(Locale.ROOT);
      boolean var3 = var10000;
      String var20 = var4;
      if (!var3) {
         if (!var4.matches("[a-f0-9]{32}")) {
            throw new IOException("Invalid Linux machine ID");
         }

         var20 = var4;
      }

      if (!var20.equals("0".repeat(32))) {
         TreeSet var5 = new TreeSet();
         TreeSet var6 = new TreeSet();
         int var7 = 0;
         int var8 = 0;
         RuntimeException var9 = null;
         Stream var10 = Files.list(var1);

         label130: {
            try {
               for (Path var12 : var10.toList()) {
                  if (var3) {
                     break label130;
                  }

                  label113: {
                     label132: {
                        RuntimeException var18;
                        label111: {
                           label133: {
                              Path var21 = var12.resolve("device");
                              if (!var3) {
                                 if (!Files.isDirectory(var21)) {
                                    continue;
                                 }

                                 var7++;
                                 var22 = var12;
                                 if (var3) {
                                    break label133;
                                 }

                                 var21 = var12.resolve("addr_assign_type");
                              }

                              if (L(var21).equals("0")) {
                                 String var13 = L(var12.resolve("address")).toLowerCase(Locale.ROOT);
                                 if (!var3) {
                                    if (!i(var13)) {
                                       continue;
                                    }

                                    var5.add(var13);
                                 }

                                 if (!var3) {
                                    continue;
                                 }
                              }

                              var8++;

                              try {
                                 var22 = Objects.requireNonNullElse(var2.apply(var12.getFileName().toString()), "");
                              } catch (RuntimeException | LinkageError var16) {
                                 var18 = var16;
                                 var23 = var9;
                                 if (var3) {
                                    break label132;
                                 }
                                 break label111;
                              }
                           }

                           try {
                              String var19 = ((String)var22).toLowerCase(Locale.ROOT);
                              if (!var3 && i(var19)) {
                                 var6.add(var19);
                              }
                              break label113;
                           } catch (RuntimeException | LinkageError var15) {
                              var18 = var15;
                              var23 = var9;
                              if (var3) {
                                 break label132;
                              }
                           }
                        }

                        if (var23 != null) {
                           break label113;
                        }

                        var23 = var18;
                     }

                     var9 = var23;
                  }

                  if (var3) {
                     break;
                  }
               }
            } catch (Throwable var17) {
               if (!var3 && var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var14) {
                     var17.addSuppressed(var14);
                  }
               }

               throw var17;
            }

            Stream var24 = var10;
            if (!var3) {
               if (var10 == null) {
                  break label130;
               }

               var24 = var10;
            }

            var24.close();
         }

         TreeSet var25 = var5;
         if (!var3) {
            if (var5.isEmpty()) {
               var5 = var6;
            }

            var25 = var5;
         }

         if (var25.isEmpty()) {
            throw new IOException("No permanent physical network identity available (physical adapters " + var7 + ", changed or random " + var8 + ")", var9);
         } else {
            return o("linux-machine-nic", var4 + "\n" + String.join("\n", var5));
         }
      } else {
         throw new IOException("Invalid Linux machine ID");
      }
   }

   private static boolean i(String var0) {
      boolean var1 = l.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(var0.matches("[a-f0-9]{2}(:[a-f0-9]{2}){5}")));
      if (!var1) {
         label28:
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            String var2 = var0;
            if (!var1) {
               if (var0.equals("00:00:00:00:00:00")) {
                  break label28;
               }

               var2 = var0.substring(0, 2);
            }

            var10000 = Integer.parseInt(var2, 16);
            if (!var1) {
               var10000 = (var10000 & 3) == 0 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000);
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String f(String var0) {
      boolean var10000 = l.v;
      byte[] var2 = var0.getBytes(StandardCharsets.UTF_8);
      boolean var1 = var10000;
      byte[] var23 = var2;
      if (!var1) {
         if (var2.length == 0) {
            return null;
         }

         var23 = var2;
      }

      if (var23.length < 16) {
         NativeLibrary var3 = NativeLibrary.getInstance(Platform.C_LIBRARY_NAME);
         int var4 = var3.getFunction("socket").invokeInt(new Object[]{2, 2, 0});
         if (var4 < 0) {
            throw new IllegalStateException("Network query socket failed, errno " + Native.getLastError());
         }

         boolean var15 = false /* VF: Semaphore variable */;

         String var7;
         try {
            var15 = true;
            Memory var5 = new Memory(40L);

            try {
               Memory var6 = new Memory(40L);

               try {
                  var5.clear();
                  var6.clear();
                  var5.write(0L, var2, 0, var2.length);
                  var5.setPointer(16L, var6);
                  var6.setInt(0L, 32);
                  Memory var24 = var6;
                  if (!var1) {
                     var6.setInt(4L, 32);
                     if (var3.getFunction("ioctl").invokeInt(new Object[]{var4, new NativeLong(35142L), var5}) != 0) {
                        throw new IllegalStateException("Burned-in address query failed, errno " + Native.getLastError());
                     }

                     var24 = var6;
                  }

                  var7 = var24.getInt(4L) == 6 ? HexFormat.ofDelimiter(":").formatHex(var6.getByteArray(8L, 6)) : null;
               } catch (Throwable var18) {
                  try {
                     var6.close();
                  } catch (Throwable var17) {
                     var18.addSuppressed(var17);
                  }

                  throw var18;
               }

               var6.close();
            } catch (Throwable var19) {
               try {
                  var5.close();
               } catch (Throwable var16) {
                  var19.addSuppressed(var16);
               }

               throw var19;
            }

            var5.close();
            var15 = false;
         } finally {
            if (var15) {
               var3.getFunction("close").invokeInt(new Object[]{var4});
            }
         }

         var3.getFunction("close").invokeInt(new Object[]{var4});
         return var7;
      } else {
         return null;
      }
   }

   private static String L(Path var0) throws IOException {
      boolean var10000 = l.v;
      InputStream var2 = Files.newInputStream(var0);
      boolean var1 = var10000;

      String var4;
      try {
         byte[] var3 = var2.readNBytes(257);
         if (var3.length > 256) {
            throw new IOException("Oversize machine identifier");
         }

         var4 = new String(var3, StandardCharsets.US_ASCII).trim();
      } catch (Throwable var6) {
         if (!var1 && var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      InputStream var7 = var2;
      if (!var1) {
         if (var2 == null) {
            return var4;
         }

         var7 = var2;
      }

      var7.close();
      return var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
