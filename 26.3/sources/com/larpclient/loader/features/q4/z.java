package com.larpclient.loader.features.q4;

import com.larpclient.loader.n0;
import com.larpclient.loader.w;
import java.security.PublicKey;
import java.util.Map;

public final class z implements n0 {
   public static  n0 b;
   public static boolean Z;
   public static int D;
   private static  String a;

   private z() {
   }

   public z(String var1, PublicKey var2, Map<String, String> var3) {
      int var10000 = D;
      w.L(a, var1, var2, var3);
      int var4 = var10000;
      if (var4 != 0) {
         Z = !Z;
      }
   }

   public float transform(float var1, float var2) {
      return var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
