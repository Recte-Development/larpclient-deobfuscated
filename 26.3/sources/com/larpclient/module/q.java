package com.larpclient.module;

public class q extends p<Boolean> {
   public static int t;
   private static  String[] a;
   private static  String[] c;

   public q(String var1, String var2, boolean var3) {
      super(var1, var2, var3);
   }

   public void L() {
      int var1 = p.E;
      boolean var10001 = this.getValue();
      if (var1 == 0) {
         var10001 = !var10001;
      }

      this.setValue(var10001);
   }

   @Override
   public String getValueAsString() {
      return this.getValue() ? "ON" : "OFF";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
