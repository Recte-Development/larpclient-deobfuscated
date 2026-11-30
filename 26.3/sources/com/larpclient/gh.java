package com.larpclient;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public final class gh {
   public static final int L = 8;
   public static final int t = 16;
   public static final int M = 32;
   public static final int X = 126;
   private final byte[][] m = new byte[95][];
   private static  String[] a;
   private static  String[] b;

   private gh() {
   }

   public static gh t(InputStream var0) throws IOException {
      ZipEntry var4 = null;
      ZipInputStream var2 = new ZipInputStream(var0);
      boolean var10000 = r0.R;
      ZipEntry var3 = var2.getNextEntry();
      boolean var1 = var10000;

      while (var3 != null) {
         var4 = var3;
         label23:
         if (!var1) {
            if (!var3.isDirectory()) {
               var4 = var3;
               if (var1) {
                  break label23;
               }

               if (var3.getName().endsWith(a(17103, -6293))) {
                  return H(var2);
               }
            }

            var4 = var2.getNextEntry();
         }

         var3 = var4;
         if (var1) {
            break;
         }
      }

      throw new IOException(a(17100, 14289));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static gh H(InputStream var0) throws IOException {
      int var10000 = (com.larpclient.DecompiledValues.integer(r0.R));
      gh var2 = new gh();
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      BufferedReader var3 = new BufferedReader(new InputStreamReader(var0, StandardCharsets.US_ASCII));

      while (true) {
         String var4;
         if ((var4 = var3.readLine()) != null) {
            int var5 = var4.indexOf(58);
            if (var1) {
               break;
            }

            var10000 = var5;
            if (!var1) {
               if (var5 <= 0) {
                  continue;
               }

               var10000 = var5;
            }

            if (!var1) {
               if (var10000 > 6) {
                  continue;
               }

               try {
                  var10000 = Integer.parseInt(var4, 0, var5, 16);
               } catch (NumberFormatException var11) {
                  continue;
               }
            }

            int var6;
            try {
               var6 = var10000;
            } catch (NumberFormatException var10) {
               continue;
            }

            if (var6 <= 126) {
               String var7 = var4.substring(var5 + 1).strip();
               var10000 = var6;
               if (!var1) {
                  if (var6 < 32) {
                     continue;
                  }

                  var10000 = var7.length();
               }

               if (!var1) {
                  if (var10000 != 32) {
                     continue;
                  }

                  var10000 = 16;
               }

               byte[] var8 = new byte[var10000];

               label91: {
                  try {
                     int var9 = 0;

                     while (var9 < 16) {
                        var8[var9] = (byte)Integer.parseInt(var7, var9 * 2, var9 * 2 + 2, 16);
                        if (var1) {
                           break label91;
                        }

                        var9++;
                        if (var1) {
                           break;
                        }
                     }
                  } catch (NumberFormatException var12) {
                     continue;
                  }

                  var2.m[var6 - 32] = var8;
               }

               if (!var1) {
                  continue;
               }
            }
         }

         gh var15 = var2;
         char var10001 = 'A';
         if (!var1) {
            if (!var2.a('A')) {
               break;
            }

            var15 = var2;
            var10001 = 'a';
         }

         if (!var1) {
            if (!var15.a(var10001)) {
               break;
            }

            var15 = var2;
            if (var1) {
               return var2;
            }

            var10001 = '0';
         }

         if (!var15.a(var10001)) {
            break;
         }

         return var2;
      }

      throw new IOException(a(17101, 29385));
   }

   public boolean a(char var1) {
      boolean var2 = r0.R;
      char var10000 = var1;
      if (!var2) {
         if (var1 < ' ') {
            return false;
         }

         var10000 = var1;
      }

      return var10000 <= '~' && this.m[var1 - ' '] != null;
   }

   public boolean u(char var1, int var2, int var3) {
      boolean var4 = r0.R;
      gh var10000 = this;
      if (!var4) {
         if (!this.a(var1)) {
            return false;
         }

         var10000 = this;
      }

      byte var5 = var10000.m[var1 - ' '][var3];
      if (!var4) {
         var5 = (byte)((var5 & 128 >>> var2) != 0 ? 1 : 0);
      }

      return com.larpclient.DecompiledValues.bool(var5);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
