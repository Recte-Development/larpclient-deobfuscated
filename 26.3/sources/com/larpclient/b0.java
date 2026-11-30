package com.larpclient;

public record b0(int background, int title, int subtitle, int accent, boolean light) {
   private static double luminance(int var0) {
      double var2 = 0.0;
      int var1 = gw.v;
      int var4 = 0;

      double var10000;
      while (true) {
         if (var4 < 3) {
            var10000 = var0 >>> 16 - var4 * 8 & 0xFF;
            if (var1 != 0) {
               break;
            }

            double var7;
            label36: {
               double var5 = var10000 / 255.0;
               var7 = var5;
               if (var1 == 0) {
                  if (var5 <= 0.04045) {
                     var7 = var5 / 12.92;
                     break label36;
                  }

                  var7 = (var5 + 0.055) / 1.055;
               }

               var7 = Math.pow(var7, 2.4);
            }

            double var8;
            label30: {
               int var10002 = var4;
               if (var1 == 0) {
                  if (var4 == 0) {
                     var8 = 0.2126;
                     break label30;
                  }

                  var10002 = var4;
               }

               var8 = var10002 == 1 ? 0.7152 : 0.0722;
            }

            var2 += var7 * var8;
            var4++;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public static double contrast(int var0, int var1) {
      double var2 = luminance(var0);
      double var4 = luminance(var1);
      return (Math.max(var2, var4) + 0.05) / (Math.min(var2, var4) + 0.05);
   }

   public static int controlInk(int var0) {
      int var1 = gw.v;
      byte var10000 = -1;
      if (var1 == 0) {
         var10000 = (byte)(contrast(-1, var0) > contrast(-15132391, var0) ? -1 : -15132391);
      }

      return var10000;
   }

   public static b0 at(double var0, double var2, int var4) {
      int var5 = gb.o(mk.xf, mk.N, Math.clamp(var2, 0.0, 1.0)) | 0xFF000000;
      return new b0(var5, mk.a, mk.D, readableAccent(var4, var5), controlInk(var5) == -15132391);
   }

   public static int readableAccent(int var0, int var1) {
      int var3 = var0 | 0xFF000000;
      int var2 = gw.v;
      int var10000 = var3;
      if (var2 == 0) {
         if (contrast(var3, var1) >= 3.0) {
            return var3;
         }

         var10000 = 1;
      }

      int var4 = var10000;

      while (true) {
         if (var4 <= 20) {
            var10000 = gb.o(var3, mk.a, var4 / 20.0);
            if (var2 != 0) {
               break;
            }

            int var5 = var10000;
            if (var2 == 0) {
               if (contrast(var5, var1) >= 3.0) {
                  return var5;
               }

               var4++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         var10000 = mk.a;
         break;
      }

      return var10000;
   }
}
