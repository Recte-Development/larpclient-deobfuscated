package com.larpclient.module;

import com.larpclient.gf;
import com.larpclient.gw;
import com.larpclient.loader.pq;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public final class dv extends Module {
   private static dv k;
   private final h K = this.addSetting(new h(b(-15318, -18964), b(-15301, -32175), -1));
   private final i H = this.addSetting(new i(b(-15297, -14925), b(-15315, 32360), b(-15321, 28792), b(-15310, -24660), b(-15305, 29150)));
   private final i z = this.addSetting(new i(b(-15299, -27524), b(-15317, -15849), b(-15323, 11521), b(-15313, 2555), b(-15309, 22911), b(-15326, 18273)));
   private final com.larpclient.module.q O = this.addSetting(new com.larpclient.module.q(b(-15306, 10193), b(-15325, -28691), true));
   private final z Q = this.addSetting(new z(b(-15302, 26723), b(-15304, -22412), 45.0, 10.0, 180.0, 5.0));
   private final z S = this.addSetting(new z(b(-15298, 825), b(-15324, -11478), 35.0, 10.0, 180.0, 5.0));
   private final com.larpclient.module.q i = this.addSetting(new com.larpclient.module.q(b(-15319, 12025), b(-15320, -7261), true));
   private final gf D = new gf();
   private final pq.o X = new pq.o() {
      @Override
      public Module module() {
         return dv.this;
      }

      @Override
      public h bind() {
         return dv.this.K;
      }

      @Override
      public i direction() {
         return dv.this.H;
      }

      @Override
      public i jump() {
         return dv.this.z;
      }

      @Override
      public com.larpclient.module.q swapBack() {
         return dv.this.O;
      }

      @Override
      public z turnSpeed() {
         return dv.this.Q;
      }

      @Override
      public z returnSpeed() {
         return dv.this.S;
      }

      @Override
      public com.larpclient.module.q humanize() {
         return dv.this.i;
      }

      @Override
      public gf aim() {
         return dv.this.D;
      }
   };
   private static  boolean d;
   private static Supplier<pq> x;
   private static Supplier<pq> e;
   private pq q;
   private pq P;
   private boolean l;
   private static  String[] a;
   private static  String[] b;

   public dv() {
      super(b(-15311, 17088), b(-15327, 5101), Category.MOVEMENT, -1);
      k = this;
      this.H.h(var1 -> this.B(b(-15316, 31214)));
      this.K.h(var1 -> this.B(b(-15322, 19371)));
   }

   public static dv t() {
      return k;
   }

   public gf Q() {
      return this.D;
   }

   public double m() {
      return this.S.getValue();
   }

   public boolean N() {
      return this.i.getValue();
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      dv var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      pq var2 = var10000.V();
      pq var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return b(-15328, -1395);
         }

         var3 = var2;
      }

      return var3.status();
   }

   public boolean w() {
      boolean var1 = d0.Q;
      dv var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      pq var2 = var10000.V();
      pq var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.wantsView();
      return var1 ? var4 : var4;
   }

   public static void t(int var0) {
      dv var2 = k;
      boolean var1 = d0.Q;
      dv var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      int var4 = (var10000.isRuntimeActive() ? 1 : 0);
      if (!var1) {
         if (var4 == 0) {
            return;
         }

         var4 = var0;
      }

      if (!var1) {
         if (var4 <= 0) {
            return;
         }

         var4 = var0;
      }

      if (var4 == var2.K.getValue()) {
         pq var3 = var2.x();
         pq var5 = var3;
         if (!var1) {
            if (var3 == null) {
               return;
            }

            var5 = var3;
         }

         var5.press();
      }
   }

   @Override
   public void onTick() {
      boolean var10000 = d0.Q;
      pq var2 = this.x();
      boolean var1 = var10000;
      pq var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   @Override
   public void onEnable() {
      boolean var10000 = d0.Q;
      this.l = false;
      boolean var1 = var10000;
      pq var2 = this.x(this.U());
      if (!var1) {
         if (var2 == null) {
            return;
         }

         this.l = true;
         var2.enable();
      }
   }

   @Override
   public void onDisable() {
      boolean var1 = d0.Q;
      pq var2 = this.V();
      if (!var1) {
         if (var2 != null) {
            var2.disable();
         }

         this.l = false;
      }
   }

   private void B(String var1) {
      boolean var10000 = d0.Q;
      pq var3 = this.V();
      boolean var2 = var10000;
      pq var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.cancel(var1);
   }

   private pq x() {
      boolean var10000 = d0.Q;
      pq var2 = this.x(this.U());
      boolean var1 = var10000;
      pq var3 = var2;
      if (!var1) {
         label24:
         if (var2 != null) {
            dv var4 = this;
            if (!var1) {
               if (this.l) {
                  break label24;
               }

               var4 = this;
            }

            if (!var1) {
               if (!var4.isRuntimeActive()) {
                  break label24;
               }

               var4 = this;
            }

            var4.l = true;
            var2.enable();
         }

         var3 = var2;
      }

      return var3;
   }

   private pq V() {
      boolean var1 = d0.Q;
      if (!d) {
         return this.x(this.b());
      }

      pq var3;
      label36: {
         var3 = e;
         if (!var1) {
            if (e == null) {
               var3 = null;
               break label36;
            }

            var3 = e.get();
         }

         var3 = var3;
      }

      pq var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.P ? var2 : null;
      }
   }

   private pq U() {
      boolean var1 = d0.Q;
      pq var2;
      if (d) {
         var2 = x;
         if (!var1) {
            if (x == null) {
               return null;
            }

            var2 = x.get();
         }

         var2 = var2;
      } else {
         var2 = this.b();
      }

      return var2;
   }

   private pq b() {
      boolean var1 = d0.Q;
      dv var10000 = this;
      if (!var1) {
         if (this.q == null) {
            this.q = new com.larpclient.loader.features.q5.e();
         }

         var10000 = this;
      }

      return var10000.q;
   }

   private pq x(pq var1) {
      boolean var2 = d0.Q;
      pq var10000 = var1;
      if (!var2) {
         if (var1 != this.P) {
            this.P = var1;
            this.l = false;
            if (var2) {
               return var1;
            }

            if (var1 != null) {
               if (var2) {
                  return var1;
               }

               var1.attach(this.X);
               if (d) {
                  gw.C(b(-15314, -28360), b(-15300, -9482));
               }
            }
         }

         var10000 = var1;
      }

      return var10000;
   }

   public static void d(Supplier<pq> var0, Supplier<pq> var1) {
      if (!d) {
         throw new IllegalStateException(b(-15303, 4748));
      }

      x = Objects.requireNonNull(var0);
      e = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
