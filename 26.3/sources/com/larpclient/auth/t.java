package com.larpclient.auth;

import com.sun.jna.Platform;
import com.sun.jna.platform.win32.Crypt32Util;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

final class t {
   private static  String y;
   private static  String Z;
   private static final int j = 12;
   private static final int H = 1;
   private final i R;
   private static  String[] a;
   private static  String[] b;

   t(Path var1) {
      this.R = new i(var1);
   }

   static boolean w() {
      boolean var0 = l.v;
      boolean var10000 = Platform.isWindows();
      if (!var0) {
         if (!var10000) {
            var10000 = i.E();
            if (var0) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   String k(byte[] var1, String var2) throws IOException {
      boolean var3 = l.v;
      if (Platform.isWindows()) {
         try {
            return "dpapi-v1:" + l.s(Crypt32Util.cryptProtectData(var1, i(var2), 1, "Larp Client", null));
         } catch (RuntimeException | LinkageError var5) {
            throw new b(b.e.F, "Windows could not protect the saved Larp credential", com.larpclient.auth.b.Q(var5), var5);
         }
      } else {
         byte[] var4 = this.R.V(true);
         byte[] var10000 = var4;
         if (!var3) {
            if (var4 == null) {
               return null;
            }

            var10000 = x(var4, var1, var2);
         }

         return "keyring-v1:" + l.s(var10000);
      }
   }

   byte[] l(String var1, String var2) throws IOException {
      boolean var3;
      boolean var9;
      label61: {
         var3 = l.v;
         String var10000 = var1;
         if (!var3) {
            if (var1.startsWith("keyring-v1:")) {
               var9 = Platform.isWindows();
               if (var3) {
                  break label61;
               }

               if (!var9) {
                  byte[] var4 = this.R.V(false);
                  byte[] var10 = var4;
                  if (!var3) {
                     if (var4 == null) {
                        throw new b(b.e.f, "Saved credential requires its original keyring", "no keyring key", null);
                     }

                     var10 = l.N$B(var1.substring("keyring-v1:".length()));
                  }

                  byte[] var5 = var10;
                  byte[] var11 = var5;
                  if (!var3) {
                     if (var5.length < 28) {
                        throw new b(b.e.y, "Invalid saved credential");
                     }

                     var11 = w(2, var4, Arrays.copyOf(var5, 12), Arrays.copyOfRange(var5, 12, var5.length), var2);
                  }

                  return var11;
               }
            }

            var10000 = var1;
         }

         var9 = var10000.startsWith("dpapi-v1:");
      }

      if (!var3) {
         if (!var9) {
            throw new b(b.e.f, "Saved credential requires its original OS account", var1.startsWith("dpapi-v1:") ? "dpapi copy" : "keyring copy", null);
         }

         var9 = Platform.isWindows();
      }

      if (var9) {
         byte[] var8 = l.N$B(var1.substring("dpapi-v1:".length()));

         try {
            return Crypt32Util.cryptUnprotectData(var8, i(var2), 1, null);
         } catch (LinkageError var6) {
            throw new b(b.e.F, "Windows could not unlock the saved Larp credential", com.larpclient.auth.b.Q(var6), var6);
         } catch (RuntimeException var7) {
            throw new b(b.e.f, "Windows could not unlock the saved Larp credential", com.larpclient.auth.b.Q(var7), var7);
         }
      } else {
         throw new b(b.e.f, "Saved credential requires its original OS account", var1.startsWith("dpapi-v1:") ? "dpapi copy" : "keyring copy", null);
      }
   }

   private static byte[] x(byte[] var0, byte[] var1, String var2) throws IOException {
      byte[] var3 = new byte[12];
      new SecureRandom().nextBytes(var3);
      byte[] var4 = w(1, var0, var3, var1, var2);
      byte[] var5 = Arrays.copyOf(var3, var3.length + var4.length);
      System.arraycopy(var4, 0, var5, var3.length, var4.length);
      return var5;
   }

   private static byte[] w(int var0, byte[] var1, byte[] var2, byte[] var3, String var4) throws IOException {
      try {
         Cipher var5 = Cipher.getInstance("AES/GCM/NoPadding");
         var5.init(var0, new SecretKeySpec(var1, "AES"), new GCMParameterSpec(128, var2));
         var5.updateAAD(i(var4));
         return var5.doFinal(var3);
      } catch (GeneralSecurityException var6) {
         throw new b(var0 == 2 ? b.e.f : b.e.F, "Unable to unlock or protect the saved Larp credential", var6.getClass().getSimpleName(), var6);
      }
   }

   private static byte[] i(String var0) {
      return ("larp-credential-v1:" + var0).getBytes(StandardCharsets.US_ASCII);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
