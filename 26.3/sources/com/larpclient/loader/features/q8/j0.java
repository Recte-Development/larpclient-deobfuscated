package com.larpclient.loader.features.q8;

import java.util.ArrayList;

public record j0(int light, int kelp, int bamboo, int berries, int vines, int dripstone) {
   public static  j0 EMPTY;
   private static  String a;

   public int score() {
      return 6 * Math.min(this.light, 16)
         + 2 * (Math.min(this.kelp, 6) + Math.min(this.bamboo, 6) + Math.min(this.berries, 5) + Math.min(this.vines, 6) + Math.min(this.dripstone, 5));
   }

   public j0 plus(j0 var1) {
      return new j0(
         Math.min(16, this.light + var1.light),
         Math.min(6, this.kelp + var1.kelp),
         Math.min(6, this.bamboo + var1.bamboo),
         Math.min(5, this.berries + var1.berries),
         Math.min(6, this.vines + var1.vines),
         Math.min(5, this.dripstone + var1.dripstone)
      );
   }

   public String describe() {
      int var10000 = __$h.e;
      ArrayList var2 = new ArrayList();
      int var1 = var10000;
      j0 var3 = this;
      if (var1 == 0) {
         if (this.light > 0) {
            var2.add(this.light + " light-5 amethyst clues");
         }

         var3 = this;
      }

      if (var1 == 0) {
         if (var3.kelp > 0) {
            var2.add(this.kelp + " kelp");
         }

         var3 = this;
      }

      if (var1 == 0) {
         if (var3.bamboo > 0) {
            var2.add(this.bamboo + " bamboo");
         }

         var3 = this;
      }

      if (var1 == 0) {
         if (var3.berries > 0) {
            var2.add(this.berries + " mature berries");
         }

         var3 = this;
      }

      if (var1 == 0) {
         if (var3.vines > 0) {
            var2.add(this.vines + " vines");
         }

         var3 = this;
      }

      if (var1 == 0) {
         if (var3.dripstone > 0) {
            var2.add(this.dripstone + " dripstone");
         }

         var3 = this;
      }

      return "Score " + var3.score() + " · " + String.join(a, var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
