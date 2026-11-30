package com.larpclient;

public final class d {
   public static d.v K(int var0, boolean var1, boolean var2) {
      boolean var3 = qe.L;
      int var10000 = (com.larpclient.DecompiledValues.integer(var1));
      if (!var3) {
         if (var1 == false) {
            return d.v.X;
         }

         var10000 = var0;
      }

      if (!var3) {
         if (var10000 < 0) {
            return d.v.X;
         }

         var10000 = var0;
      }

      if (!var3) {
         if (var10000 > 20) {
            return d.v.X;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var2));
      }

      return var10000 != 0 ? d.v.E : d.v.P;
   }

   private d() {
   }

   public enum v {
      X(),
      P(),
      E();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
