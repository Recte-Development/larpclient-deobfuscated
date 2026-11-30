package com.larpclient.account;

import com.sun.jna.NativeLibrary;
import com.sun.jna.NativeLong;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Crypt32Util;
import com.sun.jna.ptr.PointerByReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Function;

public final class SystemAccountProtection implements AccountVault.Protection {
   private static  byte[] CONTEXT;
   private static  String SERVICE;
   private static  String[] a;
   private static  String[] b;

   @Override
   public byte[] protect(byte[] var1) throws AccountVault.Failure {
      boolean var2 = AccountVault.j;

      try {
         byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(Platform.isWindows()));
         if (!var2) {
            if (var10000 == 0) {
               String var3;
               label54: {
                  var3 = UUID.randomUUID().toString();
                  boolean var6 = Platform.isMac();
                  if (!var2) {
                     if (var6) {
                        mac(var3, var1);
                        if (!var2) {
                           break label54;
                        }
                     }

                     var6 = Platform.isLinux();
                  }

                  if (!var6) {
                     throw new AccountVault.Failure("Automatic account encryption is unavailable on this system.");
                  }

                  linux(var3, var1);
                  if (var2) {
                     throw new AccountVault.Failure("Automatic account encryption is unavailable on this system.");
                  }
               }

               var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(Platform.isMac()));
               if (!var2) {
                  var10000 = (byte)(var10000 != 0 ? 2 : 3);
               }

               return envelope(var10000, var3.getBytes(StandardCharsets.US_ASCII));
            }

            var10000 = 1;
         }

         return envelope(var10000, Crypt32Util.cryptProtectData(var1, CONTEXT, 1, "Larp Minecraft accounts", null));
      } catch (AccountVault.Failure var4) {
         throw var4;
      } catch (RuntimeException | LinkageError var5) {
         throw unavailable();
      }
   }

   @Override
   public byte[] unprotect(byte[] var1) throws AccountVault.Failure {
      boolean var2 = AccountVault.j;

      try {
         byte[] var10000 = var1;
         if (!var2) {
            if (var1.length < 2) {
               throw unavailable();
            }

            var10000 = Arrays.copyOfRange(var1, 1, var1.length);
         }

         byte[] var3;
         label71: {
            var3 = var10000;
            byte var7 = var1[0];
            if (!var2) {
               if (var7 != 1) {
                  break label71;
               }

               var7 = (byte)(com.larpclient.DecompiledValues.byteValue(Platform.isWindows()));
            }

            if (var7 != 0) {
               return Crypt32Util.cryptUnprotectData(var3, CONTEXT, 1, null);
            }
         }

         String var4 = new String(var3, StandardCharsets.US_ASCII);
         byte var8 = (byte)(com.larpclient.DecompiledValues.byteValue(UUID.fromString(var4).toString().equals(var4)));
         if (!var2) {
            if (var8 == 0) {
               throw unavailable();
            }

            var8 = var1[0];
         }

         label64:
         if (!var2) {
            if (var8 == 2) {
               var8 = (byte)(com.larpclient.DecompiledValues.byteValue(Platform.isMac()));
               if (var2) {
                  break label64;
               }

               if (var8 != 0) {
                  return mac(var4, null);
               }
            }

            var8 = var1[0];
         }

         if (!var2) {
            if (var8 != 3) {
               throw new AccountVault.Failure("These saved accounts belong to another system. Add them again on this computer.");
            }

            var8 = (byte)(com.larpclient.DecompiledValues.byteValue(Platform.isLinux()));
         }

         if (var8 != 0) {
            return linux(var4, null);
         } else {
            throw new AccountVault.Failure("These saved accounts belong to another system. Add them again on this computer.");
         }
      } catch (AccountVault.Failure var5) {
         throw var5;
      } catch (RuntimeException | LinkageError var6) {
         throw unavailable();
      }
   }

   private static byte[] envelope(int var0, byte[] var1) {
      byte[] var2 = new byte[var1.length + 1];
      var2[0] = (byte)var0;
      System.arraycopy(var1, 0, var2, 1, var1.length);
      return var2;
   }

   private static AccountVault.Failure unavailable() {
      return new AccountVault.Failure("System account storage is unavailable or locked. Unlock your system keychain, then retry.");
   }

   private static Pointer symbol(NativeLibrary var0, String var1) {
      return var0.getGlobalVariableAddress(var1).getPointer(0L);
   }

   private static void release(NativeLibrary var0, Pointer var1) {
      if (var1 != null) {
         var0.getFunction("CFRelease").invokeVoid(new Object[]{var1});
      }
   }

   private static byte[] mac(String var0, byte[] var1) throws AccountVault.Failure {
      NativeLibrary var3 = NativeLibrary.getInstance("/System/Library/Frameworks/CoreFoundation.framework/CoreFoundation");
      NativeLibrary var4 = NativeLibrary.getInstance("/System/Library/Frameworks/Security.framework/Security");
      Pointer var5 = var3.getFunction("CFDictionaryCreateMutable")
         .invokePointer(
            new Object[]{null, new NativeLong(0L), var3.getGlobalVariableAddress("kCFTypeDictionaryKeyCallBacks"), var3.getGlobalVariableAddress("kCFTypeDictionaryValueCallBacks")}
         );
      boolean var10000 = AccountVault.j;
      ArrayList var6 = new ArrayList();
      Pointer var7 = null;
      boolean var2 = var10000;

      try {
         BiConsumer var8 = (var3x, var4x) -> var3.getFunction("CFDictionarySetValue").invokeVoid(new Object[]{var5, symbol(var4, var3x), var4x});
         Function var9 = var2x -> {
            Pointer var3x = var3.getFunction("CFStringCreateWithCString").invokePointer(new Object[]{null, var2x, 134217984});
            var6.add(var3x);
            return var3x;
         };
         var8.accept("kSecClass", symbol(var4, "kSecClassGenericPassword"));
         var8.accept("kSecAttrService", (Pointer)var9.apply("com.larpclient.microsoft-accounts"));
         var8.accept("kSecAttrAccount", (Pointer)var9.apply(var0));
         if (!var2) {
            var8.accept("kSecUseAuthenticationUI", symbol(var4, "kSecUseAuthenticationUIFail"));
            if (var1 != null) {
               Pointer var22 = var3.getFunction("CFDataCreate").invokePointer(new Object[]{null, var1, new NativeLong(var1.length)});
               var6.add(var22);
               var8.accept("kSecValueData", var22);
               var8.accept("kSecAttrLabel", (Pointer)var9.apply("Larp Minecraft accounts"));
               int var23 = var4.getFunction("SecItemAdd").invokeInt(new Object[]{var5, null});
               if (var23 != 0) {
                  throw unavailable();
               }

               return null;
            }

            var8.accept("kSecReturnData", symbol(var3, "kCFBooleanTrue"));
            var8.accept("kSecMatchLimit", symbol(var4, "kSecMatchLimitOne"));
         }

         PointerByReference var10 = new PointerByReference();
         int var11 = var4.getFunction("SecItemCopyMatching").invokeInt(new Object[]{var5, var10});
         var7 = var10.getValue();
         if (var11 == 0) {
            Object var24 = var7;
            if (!var2) {
               if (var7 == null) {
                  throw unavailable();
               }

               var24 = var3.getFunction("CFDataGetLength").invoke(NativeLong.class, new Object[]{var7});
            }

            long var12 = ((NativeLong)var24).longValue();
            if (var12 != 32L) {
               throw unavailable();
            } else {
               return var3.getFunction("CFDataGetBytePtr").invokePointer(new Object[]{var7}).getByteArray(0L, 32);
            }
         } else {
            throw unavailable();
         }
      } finally {
         release(var3, var7);
         release(var3, var5);

         for (Pointer var19 : var6) {
            release(var3, var19);
            if (var2) {
               break;
            }
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static byte[] linux(String var0, byte[] var1) throws AccountVault.Failure {
      boolean var10000 = AccountVault.j;
      NativeLibrary var3 = NativeLibrary.getInstance("secret-1");
      boolean var2 = var10000;
      NativeLibrary var4 = NativeLibrary.getInstance("gio-2.0");
      NativeLibrary var5 = NativeLibrary.getInstance("gobject-2.0");
      NativeLibrary var6 = NativeLibrary.getInstance("glib-2.0");
      Pointer var7 = var3.getFunction("secret_schema_new").invokePointer(new Object[]{"com.larpclient.microsoft-accounts", 0, "vault", 0, null});
      Pointer var8 = var4.getFunction("g_cancellable_new").invokePointer(new Object[0]);
      PointerByReference var9 = new PointerByReference();
      Object var10 = new Object();
      Pointer[] var11 = new Pointer[]{var8};
      CompletableFuture.delayedExecutor(30L, TimeUnit.SECONDS).execute(() -> {
         Object var4x = var10;
         synchronized (var10){} // $VF: monitorenter 
         boolean var3x = AccountVault.j;

         try {
            Object var10000x = var11;
            if (!var3x) {
               if (var11[0] != null) {
                  var4.getFunction("g_cancellable_cancel").invokeVoid(new Object[]{var11[0]});
               }

               var10000x = var4x;
            }

            // $VF: monitorexit
         } finally {
            // $VF: monitorexit
         }
      });
      Pointer var12 = null;
      boolean var27 = false /* VF: Semaphore variable */;

      byte[] var39;
      label352: {
         byte[] var40;
         try {
            var27 = true;
            if (var1 != null) {
               int var38 = var3.getFunction("secret_password_store_sync")
                  .invokeInt(
                     new Object[]{var7, "default", "Larp Minecraft accounts", Base64.getEncoder().encodeToString(var1), var8, var9, "vault", var0, null}
                  );
               if (var38 == 0 || var9.getValue() != null) {
                  throw unavailable();
               }

               var39 = null;
               var27 = false;
               break label352;
            }

            var12 = var3.getFunction("secret_password_lookup_sync").invokePointer(new Object[]{var7, var8, var9, "vault", var0, null});
            Pointer var46 = var12;
            if (!var2) {
               if (var12 == null) {
                  throw unavailable();
               }

               var46 = var9.getValue();
            }

            if (var46 != null) {
               throw unavailable();
            }

            byte[] var13 = new byte[44];

            try {
               int var15 = 0;

               while (true) {
                  if (var15 < 44) {
                     var13[var15] = var12.getByte(var15);
                     if (!var2) {
                        if (var2) {
                           break;
                        }

                        if (var13[var15] == 0) {
                           throw unavailable();
                        }

                        var15++;
                     }

                     if (!var2) {
                        continue;
                     }
                  }

                  if (var12.getByte(44L) != 0) {
                     throw unavailable();
                  }
                  break;
               }

               var39 = Base64.getDecoder().decode(var13);
            } finally {
               Arrays.fill(var13, (byte)0);
            }

            byte[] var47 = var39;
            if (!var2) {
               if (var39.length != 32) {
                  Arrays.fill(var39, (byte)0);
                  throw unavailable();
               }

               var47 = var39;
            }

            var40 = var47;
            var27 = false;
         } finally {
            if (var27) {
               label359: {
                  Pointer var44 = var12;
                  if (!var2) {
                     if (var12 != null) {
                        var3.getFunction("secret_password_free").invokeVoid(new Object[]{var12});
                     }

                     var10000 = (boolean)var9;
                     if (var2) {
                        break label359;
                     }

                     var44 = var9.getValue();
                  }

                  if (var44 != null) {
                     var6.getFunction("g_error_free").invokeVoid(new Object[]{var9.getValue()});
                  }

                  var3.getFunction("secret_schema_unref").invokeVoid(new Object[]{var7});
                  var10000 = (boolean)var10;
               }

               synchronized (var10000) {
                  var11[0] = null;
                  var5.getFunction("g_object_unref").invokeVoid(new Object[]{var8});
               }
            }
         }

         label361: {
            Pointer var48 = var12;
            if (!var2) {
               if (var12 != null) {
                  var3.getFunction("secret_password_free").invokeVoid(new Object[]{var12});
               }

               var10000 = (boolean)var9;
               if (var2) {
                  break label361;
               }

               var48 = var9.getValue();
            }

            if (var48 != null) {
               var6.getFunction("g_error_free").invokeVoid(new Object[]{var9.getValue()});
            }

            var3.getFunction("secret_schema_unref").invokeVoid(new Object[]{var7});
            var10000 = (boolean)var10;
         }

         synchronized (var10000) {
            var11[0] = null;
            var5.getFunction("g_object_unref").invokeVoid(new Object[]{var8});
            return var40;
         }
      }

      if (var12 != null) {
         var3.getFunction("secret_password_free").invokeVoid(new Object[]{var12});
      }

      var10000 = (boolean)var9;
      if (!var2) {
         if (var9.getValue() != null) {
            var6.getFunction("g_error_free").invokeVoid(new Object[]{var9.getValue()});
         }

         var3.getFunction("secret_schema_unref").invokeVoid(new Object[]{var7});
         var10000 = (boolean)var10;
      }

      synchronized (var10000) {
         var11[0] = null;
         var5.getFunction("g_object_unref").invokeVoid(new Object[]{var8});
         return var39;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
