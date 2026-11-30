package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.mk;
import com.larpclient.sd;
import com.larpclient.loader.p6;
import com.larpclient.loader.features.q8._k;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.world.entity.LivingEntity;

public final class oi extends Module {
   private static  boolean c;
   private static Supplier<p6> f;
   private static Supplier<p6> z;
   private static oi l;
   private final i o = this.addSetting(
      new i(
         b(-3651, 10334),
         b(-3650, 16454),
         b(-3672, 19397),
         b(-3652, -1114),
         b(-3695, 17491),
         b(-3675, -17037),
         b(-3678, 14911),
         b(-3673, 5877),
         b(-3661, -27586),
         b(-3656, -7695),
         b(-3674, -24313),
         b(-3671, -32274),
         b(-3676, 3335),
         b(-3654, 26933),
         b(-3677, -23979)
      )
   );
   private final i C = this.addSetting(
      new i(b(-3664, -28357), b(-3681, 9137), b(-3670, 2140), b(-3666, 3737), b(-3679, 16225), b(-3685, 13769), b(-3659, -5157)) {
         @Override
         public void setValue(String var1) {
            super.setValue(oi.b(var1));
         }

         @Override
         public boolean acceptsValue(String var1) {
            return super.acceptsValue(oi.b(var1));
         }
      }
   );
   private final z V = this.addSetting(new z(b(-3686, 4712), b(-3683, 6762), 0.65, 0.1, 3.0, 0.05));
   private final z s = this.addSetting(new z(b(-3660, -32673), b(-3655, -8736), 0.045, 0.01, 0.15, 0.005));
   private final z b = this.addSetting(new z(b(-3665, 23821), b(-3682, -24877), 18.0, 0.0, 60.0, 1.0));
   private final com.larpclient.module.q t = this.addSetting(new com.larpclient.module.q(b(-3668, -8710), b(-3687, 2061), true));
   private final com.larpclient.module.q J = this.addSetting(new com.larpclient.module.q(b(-3649, 7157), b(-3663, -2198), true));
   private final f O = this.addSetting(new f(b(-3669, -4774), b(-3658, -26304), mk.W));
   private final f H = this.addSetting(new f(b(-3690, 30074), b(-3657, 2062), mk.x));
   private final p6.u B = new p6.u(this.o, this.V, this.s, this.b, this.t, this.J, this.O, this.H);
   private final p6 R;
   private static  String[] a;
   private static  String[] d;

   private static String b(String var0) {
      boolean var1 = wm.h;
      String var10000 = b(-3680, -16965);
      if (!var1) {
         var10000 = var10000.equalsIgnoreCase(var0) ? b(-3653, 10721) : var0;
      }

      return var10000;
   }

   public oi() {
      super(b(-3689, -9272), b(-3684, 23032), Category.VISUALS, -1);
      this.R = c ? null : new _k();
      l = this;
      this.O.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.J.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.H.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.J.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.o.h(var1 -> {
         boolean var2 = wm.h;
         p6 var3 = this.P();
         if (!var2) {
            if (var3 != null) {
               var3.restyle();
            }

            gw.C(b(-3692, 31292), b(-3662, -27674), var1);
         }
      });
   }

   public static oi o() {
      return l;
   }

   public List<p<?>> f() {
      return List.of(this.o, this.C, this.V, this.s, this.b, this.t);
   }

   public List<p<?>> I() {
      return List.of(this.J, this.O, this.H);
   }

   public boolean t() {
      boolean var10000 = wm.h;
      p6 var2 = this.p();
      boolean var1 = var10000;
      p6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.glowing();
      return var1 ? var10000 : var10000;
   }

   @Override
   public void onEnable() {
      gw.C(b(-3689, -9272), b(-3691, 6063), this.o.getValue(), this.s.getValue(), this.b.getValue());
   }

   @Override
   public void onTick() {
      boolean var10000 = wm.h;
      LivingEntity var2 = com.larpclient.e.d(this.C.getValue());
      boolean var1 = var10000;
      p6 var3 = this.p();
      p6 var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.tick(this.B, var2);
   }

   public void s(float var1) {
      boolean var10000 = wm.h;
      boolean var3 = this.isRuntimeActive();
      boolean var2 = var10000;
      p6 var4 = var3 ? this.p() : this.P();
      p6 var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.prepare(this.B, var3 ? com.larpclient.e.d(this.C.getValue()) : null, var1, var3);
   }

   public void I(sd var1, float var2, boolean var3) {
      boolean var10000 = wm.h;
      p6 var5 = this.p();
      boolean var4 = var10000;
      p6 var6 = var5;
      if (!var4) {
         if (var5 == null) {
            return;
         }

         var6 = var5;
      }

      var6.render(var1, var3);
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      p6 var2 = this.P();
      boolean var1 = var10000;
      p6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private p6 p() {
      boolean var1 = wm.h;
      p6 var2;
      if (c) {
         var2 = f;
         if (!var1) {
            if (f == null) {
               return null;
            }

            var2 = f.get();
         }

         var2 = var2;
      } else {
         var2 = this.R;
      }

      return var2;
   }

   private p6 P() {
      boolean var1 = wm.h;
      p6 var2;
      if (c) {
         var2 = z;
         if (!var1) {
            if (z == null) {
               return null;
            }

            var2 = z.get();
         }

         var2 = var2;
      } else {
         var2 = this.R;
      }

      return var2;
   }

   public static void L(Supplier<p6> var0, Supplier<p6> var1) {
      if (!c) {
         throw new IllegalStateException(b(-3667, -16427));
      }

      f = Objects.requireNonNull(var0);
      z = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
