package com.larpclient;

public record b5(int width, int height, int dockX, int dockY, int cell, int columns, int cardY, int cardWidth, int clockY, float clockScale) {
   public static b5 calculate(int var0, int var1) {
      boolean var2 = mz.Y;
      int var10000 = var0;
      if (!var2) {
         var10000 = var0 < 280 ? 26 : 30;
      }

      int var3 = var10000;
      int var4 = Math.min(7, Math.max(1, (var0 - 24) / var3));
      int var5 = (7 + var4 - 1) / var4;
      int var6 = var1 - 22 - var5 * var3;
      int var7 = Math.min(170, Math.max(76, (var0 - 32) / 2));
      var10000 = var0;
      if (!var2) {
         var10000 = var0 >= var4 * var3 + 2 * var7 + 48 ? 1 : 0;
      }

      label27: {
         int var8 = var10000;
         var10000 = var8;
         if (!var2) {
            if (var8 != 0) {
               var10000 = var6;
               break label27;
            }

            var10000 = var6;
         }

         var10000 -= 42;
      }

      int var9 = var10000;
      int var10 = Math.max(24, Math.min((int)(var1 * 0.35), var9 - 80));
      float var11 = (float)Math.clamp(Math.min(var0 / 110.0, var1 / 68.0), 1.7, 4.0);
      return new b5(var0, var1, (var0 - var4 * var3) / 2, var6, var3, var4, var9, var7, var10, var11);
   }

   public b5.r dock(int var1) {
      return new b5.r(this.dockX + var1 % this.columns * this.cell, this.dockY + var1 / this.columns * this.cell, this.cell, this.cell);
   }

   public b5.r backgroundCard() {
      return new b5.r(12, this.cardY, this.cardWidth, 34);
   }

   public b5.r identityCard() {
      return new b5.r(this.width - 12 - this.cardWidth, this.cardY, this.cardWidth, 34);
   }

   public record r(int x, int y, int width, int height) {
      public boolean intersects(b5.r var1) {
         boolean var2;
         b5.r var3;
         label42: {
            var2 = mz.Y;
            int var10000 = this.x;
            if (!var2) {
               if (this.x >= var1.x + var1.width) {
                  return false;
               }

               var3 = this;
               if (var2) {
                  break label42;
               }

               var10000 = this.x + this.width;
            }

            if (var10000 <= var1.x) {
               return false;
            }

            var3 = this;
         }

         int var4 = var3.y;
         if (!var2) {
            if (var3.y >= var1.y + var1.height) {
               return false;
            }

            if (var2) {
               return com.larpclient.DecompiledValues.bool(this.y);
            }

            var4 = this.y + this.height;
         }

         return var4 > var1.y;
      }
   }
}
