package com.larpclient.module;

import com.larpclient.loader.n0;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public final class w5 extends Module {
   private static  boolean q;
   private static Supplier<n0> u;
   private static w5 F;
   private final z o = this.addSetting(new z("FOV", "Field of view in degrees", 110.0, 30.0, 160.0, 1.0));
   private static  String[] a;
   private static  String[] b;

   public w5() {
      super("Custom FOV", "Changes your field of view", Category.RENDER, -1);
      F = this;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   public static float I(float var0) {
      com.larpclient.loader.n0 var6 = null;
      w5 var2 = F;
      boolean var1 = wm.h;
      w5 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return var0;
         }

         var10000 = var2;
      }

      boolean var4 = var10000.isRuntimeActive();
      if (!var1) {
         if (!var4) {
            return var0;
         }

         var4 = q;
      }

      label35:
      if (var4) {
         Object var5 = u;
         if (!var1) {
            if (u == null) {
               var6 = null;
               break label35;
            }

            var5 = u.get();
         }

         var6 = (n0)var5;
      } else {
         var6 = com.larpclient.loader.features.q4.z.b;
      }

      n0 var3 = var6;
      n0 var7 = var3;
      if (!var1) {
         if (var3 == null) {
            return var0;
         }

         var7 = var3;
      }

      return var7.transform(var0, var2.o.getValue().floatValue());
   }

   public static void x(Supplier<n0> var0) {
      if (!q) {
         throw new IllegalStateException("The streamed FOV host requires its bootstrap marker");
      }

      u = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
