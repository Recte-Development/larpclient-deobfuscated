package com.larpclient.loader.features.qb;

import com.larpclient.loader.nx;
import com.larpclient.loader.w;
import java.security.PublicKey;
import java.util.Map;

public final class h implements nx {
   public static  nx k;
   public static boolean v;
   public static int s;
   private static  String a;

   private h() {
   }

   public h(String var1, PublicKey var2, Map<String, String> var3) {
      int var10000 = s;
      super();
      int var4 = var10000;
      w.L(a, var1, var2, var3);
      if (var4 != 0) {
         v = !v;
      }
   }

   public boolean hidden() {
      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
