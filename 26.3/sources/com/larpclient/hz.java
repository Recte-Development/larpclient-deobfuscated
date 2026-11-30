package com.larpclient;

public enum hz {
   z,
   O,
   i;

   public final String W;
   public final String s;

   hz(String var3, String var4) {
      this.W = var3;
      this.s = var4;
   }

   public static hz z(String var0) {
      com.larpclient.hz var6 = null;
      int var10000 = p4.J;
      hz[] var2 = values();
      int var1 = var10000;
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            var6 = var2[var4];
            if (var1 != 0) {
               break;
            }

            hz var5 = var6;
            if (var1 == 0) {
               if (var5.W.equals(var0)) {
                  return var5;
               }

               var4++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var6 = z;
         break;
      }

      return var6;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static { /* Obfuscated string initialization removed. */ }

      hz() { this("", ""); }
}
