package com.larpclient.module;

import com.larpclient.q_;

public final class h extends p<Integer> {
   private boolean s = true;
   private static  String[] a;
   private static  String[] c;

   public h(String var1, String var2, int var3) {
      super(var1, var2, var3);
   }

   public h v() {
      this.s = false;
      return this;
   }

   public boolean K() {
      return this.s;
   }

   public void g(Integer var1) {

      int var2 = p.E;
      int var10000 = var1;
      if (var2 == 0) {
         if (var10000 < -1) {
            throw new IllegalArgumentException("Invalid key code");
         }

         var10000 = var1;
      }

      if (var10000 <= 348) {
         super.setValue(var1);
      } else {
         throw new IllegalArgumentException("Invalid key code");
      }
   }

   @Override
   public String getValueAsString() {

      int var1 = p.E;
      int var10000 = this.getValue();
      if (var1 == 0) {
         if (q_.J(var10000)) {
            return q_.r(this.getValue());
         }

         Object var2 = this.getValue();
         if (var1 != 0) {
            return "Key " + var2;
         }

         var10000 = (Integer)var2;
      }

      return var10000 < 0 ? "Unbound" : "Key " + this.getValue();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
