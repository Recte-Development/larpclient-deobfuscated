package com.larpclient.module;

public final class f extends p<Integer> {
   public static boolean x;
   private static  String a;

   public f(String var1, String var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public String getValueAsString() {
      return String.format(a, this.getValue());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
