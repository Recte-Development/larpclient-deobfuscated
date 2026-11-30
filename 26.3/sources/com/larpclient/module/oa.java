package com.larpclient.module;

import com.larpclient.loader.fh;
import java.util.Objects;
import java.util.function.Supplier;

public final class oa extends Module {
   private static  boolean i;
   private static Supplier<fh> L;
   private static oa Q;
   private final z h = this.addSetting(new z("Stretch", "Horizontal stretch multiplier; 1 is normal, 1.33 resembles 4:3 on 16:9", 1.33, 1.0, 2.0, 0.01));
   private static  String[] a;
   private static  String[] b;

   public oa() {
      super("Stretched Res", "Stretches the game view wider but leaves the HUD alone", Category.VISUALS, -1);
      Q = this;
   }

   public static float T() {
      com.larpclient.loader.fh var4 = null;
      boolean var0 = wm.h;
      oa var10000 = Q;
      if (!var0) {
         if (Q == null) {
            return 1.0F;
         }

         var10000 = Q;
      }

      boolean var2 = var10000.isOperational();
      if (!var0) {
         if (!var2) {
            return 1.0F;
         }

         var2 = i;
      }

      label35:
      if (var2) {
         Object var3 = L;
         if (!var0) {
            if (L == null) {
               var4 = null;
               break label35;
            }

            var3 = L.get();
         }

         var4 = (fh)var3;
      } else {
         var4 = com.larpclient.loader.features.qa.m.R;
      }

      fh var1 = var4;
      fh var5 = var1;
      if (!var0) {
         if (var1 == null) {
            return 1.0F;
         }

         var5 = var1;
      }

      return var5.factor(Q.h.getValue().floatValue());
   }

   public static void v(Supplier<fh> var0) {
      if (!i) {
         throw new IllegalStateException("The streamed Stretched Res host requires its bootstrap marker");
      }

      L = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
