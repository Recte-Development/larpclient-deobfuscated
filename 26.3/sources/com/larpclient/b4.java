package com.larpclient;

public final class b4 {
   public static final String Q = "Larp Client";
   public static final int d = 512;
   public static final int K = 96;
   public static final int l = 256;
   public static  int O;
   public static  int I;

   private b4() {
   }

   public static b4.b y(int var0, int var1) {
      int var2 = Math.max(12, Math.min(Math.min(104, var1 / 5), var0 / 3));
      int var3 = Math.max(1, Math.min(256, var0 - 32));
      int var4 = Math.max(1, var3 * 96 / 512);
      int var5 = Math.max(8, var2 / 6);
      int var6 = (var1 - var2 - var5 - var4) / 2;
      int var7 = Math.min(Math.min(var0, var1), var2 * 2);
      b5.r var8 = new b5.r((var0 - var2) / 2, var6, var2, var2);
      return new b4.b(var8, new b5.r((var0 - var3) / 2, var6 + var2 + var5, var3, var4), new b5.r((var0 - var7) / 2, var6 + (var2 - var7) / 2, var7, var7));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public record b(b5.r logo, b5.r title, b5.r glow) {
   }
}
