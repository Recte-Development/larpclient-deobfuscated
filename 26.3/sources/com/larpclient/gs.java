package com.larpclient;

public record gs(int left, int top, int width, int height, int cardY, int cardWidth, int cardHeight, int statusY, int footerY) {
   public static gs calculate(int var0, int var1) {
      int var10000 = p4.J;
      int var3 = Math.min(560, var0 - 24);
      int var4 = Math.min(292, var1 - 24);
      int var2 = var10000;
      int var5 = (var0 - var3) / 2;
      int var6 = (var1 - var4) / 2;
      int var10001 = var4;
      if (var2 == 0) {
         var10001 = var4 >= 220 ? 64 : 44;
      }

      int var7 = var6 + var10001;
      int var8 = var6 + var4 - 36;
      int var9 = var8 - 28;
      int var10 = (var3 - 48) / 3;
      return new gs(var5, var6, var3, var4, var7, var10, var9 - 12 - var7, var9, var8);
   }

   public b5.r card(int var1) {
      return new b5.r(this.left + 16 + var1 * (this.cardWidth + 8), this.cardY, this.cardWidth, this.cardHeight);
   }

   public b5.r motion() {
      return new b5.r(this.left + 16, this.footerY, Math.min(112, this.width - 160), 24);
   }

   public b5.r back() {
      return new b5.r(this.left + this.width - 140, this.footerY, 58, 24);
   }

   public b5.r apply() {
      return new b5.r(this.left + this.width - 74, this.footerY, 58, 24);
   }
}
