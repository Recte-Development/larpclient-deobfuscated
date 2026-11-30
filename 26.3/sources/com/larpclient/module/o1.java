package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.mx;
import java.util.Objects;
import java.util.function.Supplier;

public class o1 extends Module {
   private static  boolean U;
   private static volatile Supplier<mx> D;
   private final z T = this.addSetting(new z("Time", "Local clock: 6000 is noon, 18000 is midnight", 6000.0, 0.0, 24000.0, 500.0));
   private static o1 o;
   private static  String[] a;
   private static  String[] b;

   public o1() {
      super("TimeChanger", "Changes the time of day on your screen", Category.RENDER, -1);
      o = this;
   }

   public static o1 q() {
      return o;
   }

   public long Z() {
      return (long)this.T.getValue().doubleValue();
   }

   public long z(long var1) {
      return this.isRuntimeActive() ? P(var1, this.Z()) : var1;
   }

   public static long P(long var0, long var2) {
      boolean var4 = wm.h;
      if (!U) {
         return com.larpclient.loader.features.q9.w.Q.transform(var0, var2);
      }

      mx var7;
      label28: {
         Supplier var5 = D;
         var7 = var5;
         if (!var4) {
            if (var5 == null) {
               var7 = null;
               break label28;
            }

            var7 = (mx)var5.get();
         }

         var7 = var7;
      }

      mx var6 = var7;
      var7 = var6;
      if (!var4) {
         if (var6 == null) {
            return var0;
         }

         var7 = var6;
      }

      return var7.transform(var0, var2);
   }

   public static void I(Supplier<mx> var0) {
      if (!U) {
         throw new IllegalStateException("The streamed TimeChanger host requires its bootstrap marker");
      }

      D = Objects.requireNonNull(var0);
   }

   @Override
   public void onEnable() {
      gw.C("TimeChanger", "Local overworld clock override enabled; time={}; server clock retained", this.Z());
   }

   @Override
   public void onDisable() {
      gw.a("TimeChanger", "Local clock override released; native time resumes");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
