package com.larpclient;

public record hb(int width, int height, int rowHeight, int menuWidth, int menuY, int logoSize, int wordmarkWidth) {
   public static final int WORDMARK_WIDTH = 57;
   public static final int PLAY_ROWS = 3;
   public static final int ACTIONS = 6;
   private static  String a;

   public static hb calculate(int var0, int var1) {
      return calculate(var0, var1, 57);
   }

   public static hb calculate(int var0, int var1, int var2) {
      int var4;
      int var12;
      label31: {
         var12 = p4.J;
         var4 = utilityHeight(var1);
         int var3 = var12;
         var12 = var1;
         if (var3 == 0) {
            if (var1 < 220) {
               var12 = 16;
               break label31;
            }

            var12 = var1;
         }

         if (var3 == 0) {
            if (var12 < 300) {
               var12 = 22;
               break label31;
            }

            var12 = var1;
         }

         if (var3 == 0) {
            var12 = var12 < 360 ? 30 : 38;
         }
      }

      int var5 = var12;
      int var6 = utilityHeight(var1);
      int var7 = gap(var1);
      int var8 = groupGap(var1);
      int var9 = var5 + brandGap(var1);
      int var10 = var9 + var4 * 3 + var7 * 2 + var8 + var6 * 2 + var7 + quitGap(var1) + quitHeight(var1);
      int var11 = Math.max(34, (var1 - var10) / 2 - 4);
      return new hb(var0, var1, var4, Math.min(208, var0 - 40), var11 + var9, var5, Math.max(1, var2));
   }

   private static int gap(int var0) {
      int var1 = p4.J;
      int var10000 = var0;
      if (var1 == 0) {
         var10000 = var0 < 220 ? 2 : 4;
      }

      return var10000;
   }

   private static int groupGap(int var0) {
      int var1 = p4.J;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 < 220) {
            return 5;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000 < 300 ? 8 : 12;
      }

      return var10000;
   }

   private static int utilityHeight(int var0) {
      int var1 = p4.J;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 < 220) {
            return 18;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 < 240) {
            return 20;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000 < 300 ? 22 : 28;
      }

      return var10000;
   }

   private static int quitGap(int var0) {
      int var1 = p4.J;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 < 220) {
            return 4;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000 < 300 ? 8 : 12;
      }

      return var10000;
   }

   private static int quitHeight(int var0) {
      int var1 = p4.J;
      int var10000 = var0;
      if (var1 == 0) {
         var10000 = var0 < 220 ? 14 : 18;
      }

      return var10000;
   }

   private static int brandGap(int var0) {
      int var1 = p4.J;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 < 220) {
            return 8;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000 < 300 ? 12 : 24;
      }

      return var10000;
   }

   public float brandScale() {
      int var1 = p4.J;
      int var10000 = this.height;
      if (var1 == 0) {
         if (this.height < 220) {
            return 1.0F;
         }

         var10000 = this.height;
      }

      return var10000 < 300 ? 1.25F : 1.75F;
   }

   public int lockupGap() {
      return Math.round(this.logoSize * 0.26F);
   }

   public b5.r navigation(int var1) {
      int var2 = (this.width - this.menuWidth) / 2;
      int var3 = this.menuY + this.rowHeight * 3 + gap(this.height) * 2 + groupGap(this.height);

      return switch (var1) {
         case 0, 1, 2 -> new b5.r(var2, this.menuY + var1 * (this.rowHeight + gap(this.height)), this.menuWidth, this.rowHeight);
         case 3, 4 -> new b5.r(var2, var3 + (var1 - 3) * (utilityHeight(this.height) + gap(this.height)), this.menuWidth, utilityHeight(this.height));
         case 5 -> new b5.r(this.width / 2 - 50, var3 + utilityHeight(this.height) * 2 + gap(this.height) + quitGap(this.height), 100, quitHeight(this.height));
         default -> throw new IllegalArgumentException(a);
      };
   }

   public b5.r logo() {
      int var1 = (int)Math.ceil(this.wordmarkWidth * this.brandScale());
      return new b5.r(
         (this.width - this.logoSize - this.lockupGap() - var1) / 2, this.menuY - brandGap(this.height) - this.logoSize, this.logoSize, this.logoSize
      );
   }

   public b5.r title() {
      b5.r var1 = this.logo();
      int var2 = (int)Math.ceil(this.wordmarkWidth * this.brandScale());
      int var3 = (int)Math.ceil(9.0F * this.brandScale());
      return new b5.r(var1.x() + this.logoSize + this.lockupGap(), var1.y() + (this.logoSize - var3) / 2, var2, var3);
   }

   public b5.r account() {
      return new b5.r(12, 10, Math.min(140, (this.width - 32) / 2), 22);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
