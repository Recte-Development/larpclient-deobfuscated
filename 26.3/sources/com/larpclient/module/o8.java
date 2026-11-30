package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.features.q8._q;
import java.util.Objects;
import java.util.function.Supplier;

public final class o8 extends Module {
   private static  boolean h;
   private static Supplier<com.larpclient.loader.v> J;
   private static Supplier<com.larpclient.loader.v> Y;
   private static o8 K;
   private final com.larpclient.loader.v C;
   public final z d;
   public final z W;
   public final z o;
   public final z n;
   public final f k;
   public final f z;
   public final f I;
   public final z s;
   public final f q;
   public final z p;
   private static  String[] a;
   private static  String[] b;

   public o8() {
      super("WorldColor", "Changes the colors of the world", Category.RENDER, -1);
      this.C = h ? null : new _q();
      this.d = this.addSetting(new z("Saturation", "Color intensity", 1.0, 0.0, 2.0, 0.05));
      this.W = this.addSetting(new z("Contrast", "Mid-tone contrast", 1.0, 0.5, 1.5, 0.025));
      this.o = this.addSetting(new z("Exposure", "Exposure stops", 0.0, -2.0, 2.0, 0.05));
      this.n = this.addSetting(new z("Gamma", "Display gamma adjustment", 1.0, 0.5, 2.0, 0.05));
      this.k = this.addSetting(new f("Tint", "Overall multiplicative tint", -1));
      this.z = this.addSetting(new f("Shadow Tint", "Dark-region tint", -1));
      this.I = this.addSetting(new f("Highlight Tint", "Bright-region tint", -1));
      this.s = this.addSetting(new z("Vignette", "Subtle edge darkening", 0.0, 0.0, 0.4, 0.01));
      this.q = this.addSetting(new f("Ambient Color", "Flat tint of native world lighting", -5342721));
      this.p = this.addSetting(new z("Ambient Strength", "Lighting tint strength; zero keeps native lighting", 0.0, 0.0, 1.0, 0.05));
      K = this;
      this.q.N(() -> {
         boolean var1 = wm.h;
         double var2;
         int var10000 = (var2 = this.p.getValue() - 0.0) == 0.0 ? 0 : (var2 < 0.0 ? -1 : 1);
         if (!var1) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return (boolean)(var10000 != 0);
      });
   }

   public static o8 F() {
      return K;
   }

   public boolean T() {
      return this.isRuntimeActive();
   }

   public static void B(int var0) {
      boolean var1;
      com.larpclient.loader.v var3;
      label24: {
         var1 = wm.h;
         o8 var10000 = K;
         if (!var1) {
            if (K == null) {
               var3 = null;
               break label24;
            }

            var10000 = K;
         }

         var3 = var10000.Y();
      }

      com.larpclient.loader.v var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.impact(var0);
   }

   public boolean A() {
      return this.isRuntimeActive();
   }

   public static void c() {
      o8 var1 = K;
      boolean var0 = wm.h;
      o8 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      boolean var2 = var10000.A();
      com.larpclient.loader.v var3 = var2 ? var1.Y() : var1.l();
      com.larpclient.loader.v var4 = var3;
      if (!var0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.render(var1, var2);
   }

   public static void i() {
      boolean var0;
      com.larpclient.loader.v var2;
      label24: {
         var0 = wm.h;
         o8 var10000 = K;
         if (!var0) {
            if (K == null) {
               var2 = null;
               break label24;
            }

            var10000 = K;
         }

         var2 = var10000.l();
      }

      com.larpclient.loader.v var1 = var2;
      var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.reset();
   }

   public static void a() {
      boolean var0;
      com.larpclient.loader.v var2;
      label24: {
         var0 = wm.h;
         o8 var10000 = K;
         if (!var0) {
            if (K == null) {
               var2 = null;
               break label24;
            }

            var10000 = K;
         }

         var2 = var10000.l();
      }

      com.larpclient.loader.v var1 = var2;
      var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.close();
   }

   @Override
   public void onEnable() {
      gw.C("WorldColor", "Native lighting tint enabled; color={}; strength={}; grading controls retained", Integer.toHexString(this.q.getValue()), this.p.getValue());
   }

   @Override
   public void onDisable() {
      a();
   }

   private com.larpclient.loader.v Y() {
      boolean var1 = wm.h;
      com.larpclient.loader.v var2;
      if (h) {
         var2 = J;
         if (!var1) {
            if (J == null) {
               return null;
            }

            var2 = J.get();
         }

         var2 = var2;
      } else {
         var2 = this.C;
      }

      return var2;
   }

   private com.larpclient.loader.v l() {
      boolean var1 = wm.h;
      com.larpclient.loader.v var2;
      if (h) {
         var2 = Y;
         if (!var1) {
            if (Y == null) {
               return null;
            }

            var2 = Y.get();
         }

         var2 = var2;
      } else {
         var2 = this.C;
      }

      return var2;
   }

   public static void I(Supplier<com.larpclient.loader.v> var0, Supplier<com.larpclient.loader.v> var1) {
      if (!h) {
         throw new IllegalStateException("The streamed WorldColor host requires its bootstrap marker");
      }

      J = Objects.requireNonNull(var0);
      Y = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
