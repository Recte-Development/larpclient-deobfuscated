package com.larpclient.module;

import com.larpclient.q_;
import com.larpclient.loader.ms;
import com.larpclient.loader.features.q2.bx;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public final class vr extends Module {
   private static vr Q;
   private final i v = this.addSetting(new i(b(11053, 16734), b(11029, 24937), b(11038, -16666), b(11056, -25789), b(11062, -17072)));
   private final h a = this.addSetting(new h(b(11043, 14795), b(11066, 30327), 86));
   private final com.larpclient.module.q S = this.addSetting(new com.larpclient.module.q(b(11061, -15197), b(11026, -375), true));
   private final com.larpclient.module.q j = this.addSetting(new com.larpclient.module.q(b(11039, 3442), b(11055, 24254), false));
   private final z y = this.addSetting(new z(b(11052, -22651), b(11058, 30034), 1.0, 1.0, 9.0, 1.0));
   private final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q(b(11054, 24603), b(11041, 8764), false));
   private final com.larpclient.module.q M = this.addSetting(new com.larpclient.module.q(b(11032, 20643), b(11051, -29050), true));
   private final i F = this.addSetting(new i(b(11036, -3640), b(11064, -17364), b(11067, -28279), b(11063, 21152), b(11047, 23220), b(11071, -24452)));
   private final z L = this.addSetting(new z(b(11070, -30917), b(11048, -17892), 0.0, 0.0, 10.0, 1.0));
   private final z l = this.addSetting(new z(b(11057, -31687), b(11042, -30881), 0.0, 0.0, 10.0, 1.0));
   private final z I = this.addSetting(new z(b(11049, 29117), b(11069, -13027), 1.0, 1.0, 20.0, 1.0));
   private final z A = this.addSetting(new z(b(11046, 5357), b(11024, -5527), 1.0, 1.0, 20.0, 1.0));
   private final z R = this.addSetting(new z(b(11037, -16335), b(11059, 1986), 0.0, 0.0, 40.0, 1.0));
   private final z b = this.addSetting(new z(b(11034, 32699), b(11025, -22873), 0.0, 0.0, 40.0, 1.0));
   private final com.larpclient.module.q s = this.addSetting(new com.larpclient.module.q(b(11028, -26037), b(11044, 19959), true));
   private final ms.r e = new ms.r() {
      @Override
      public Module module() {
         return vr.this;
      }

      @Override
      public i mode() {
         return vr.this.v;
      }

      @Override
      public h key() {
         return vr.this.a;
      }

      @Override
      public com.larpclient.module.q swapBack() {
         return vr.this.S;
      }

      @Override
      public com.larpclient.module.q toSlot() {
         return vr.this.j;
      }

      @Override
      public z slot() {
         return vr.this.y;
      }

      @Override
      public com.larpclient.module.q hold() {
         return vr.this.g;
      }

      @Override
      public com.larpclient.module.q charge() {
         return vr.this.M;
      }

      @Override
      public i rule() {
         return vr.this.F;
      }

      @Override
      public z jabDelay() {
         return vr.this.L;
      }

      @Override
      public z jabDelayMax() {
         return vr.this.l;
      }

      @Override
      public z backDelay() {
         return vr.this.I;
      }

      @Override
      public z backDelayMax() {
         return vr.this.A;
      }

      @Override
      public z holdInterval() {
         return vr.this.R;
      }

      @Override
      public z holdIntervalMax() {
         return vr.this.b;
      }

      @Override
      public com.larpclient.module.q fastSlot() {
         return vr.this.s;
      }
   };
   private static  boolean T;
   private static Supplier<ms> k;
   private static Supplier<ms> D;
   private ms J;
   private ms K;
   private boolean n;
   private static  String[] c;
   private static  String[] d;

   public vr() {
      super(b(11035, 29739), b(11045, 48), Category.COMBAT, -1);
      Q = this;
      this.S.N(this::W);
      this.j.N(this::k);
      this.y.N(() -> {
         boolean var1 = v4.d;
         Object var10000 = this;
         if (!var1) {
            if (!this.k()) {
               return false;
            }

            var10000 = this.j.getValue();
         }

         boolean var2 = (Boolean)var10000;
         return var1 ? var2 : var2;
      });
      this.F.N(this.M::getValue);
      this.L.P(this.l).R(b(11068, -21546));
      this.I.P(this.A).R(b(11040, 20901));
      this.R.P(this.b).R(b(11060, 4970));
      this.I.N(this::k);
      this.A.N(this::k);
      this.R.N(this.g::getValue);
      this.b.N(this.g::getValue);
      this.s.N(() -> {
         boolean var1 = v4.d;
         boolean var10000 = this.M.getValue();
         if (!var1) {
            if (var10000) {
               var10000 = this.F.b(b(11027, 4065));
               if (var1) {
                  return var10000;
               }

               if (var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      });
      this.s.h(var1 -> this.M(false));
      this.v.h(var1 -> this.M(false));
      this.a.h(var1 -> this.M(true));
      this.F.h(var1 -> this.M(false));
   }

   private boolean W() {
      return this.v.b(b(11056, -25789));
   }

   private boolean b() {
      return this.v.b(b(11050, -25823));
   }

   private boolean k() {

      boolean var1 = v4.d;
      boolean var10000 = this.b();
      if (!var1) {
         if (!var10000) {
            var10000 = this.S.getValue();
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private void M(boolean var1) {
      boolean var10000 = v4.d;
      ms var3 = this.R$ms();
      boolean var2 = var10000;
      ms var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.settingChanged(var1);
   }

   public static void l(int var0) {
      int var5 = 0;
      vr var2 = Q;
      boolean var1 = v4.d;
      vr var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      label45: {
         boolean var4 = var10000.isRuntimeActive();
         if (!var1) {
            if (!var4) {
               return;
            }

            var5 = var0;
            if (var1) {
               break label45;
            }

            var4 = q_.l(var0);
         }

         if (!var4) {
            return;
         }

         var5 = var0;
      }

      if (var5 == var2.a.getValue()) {
         ms var3 = var2.g();
         ms var6 = var3;
         if (!var1) {
            if (var3 == null) {
               return;
            }

            var6 = var3;
         }

         var6.press();
      }
   }

   public boolean R() {
      boolean var1 = v4.d;
      vr var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      ms var2 = var10000.g();
      ms var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.ownsHotbar();
      return var1 ? var4 : var4;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.M, com.larpclient.module.y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      vr var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      ms var2 = var10000.R$ms();
      ms var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return T ? b(11033, 8056) : b(11065, -15077);
         }

         var3 = var2;
      }

      return var3.status();
   }

   @Override
   public void onEnable() {
      this.n = false;
      this.g();
   }

   @Override
   public void onDisable() {
      boolean var1 = v4.d;
      ms var2 = this.R$ms();
      if (!var1) {
         if (var2 != null) {
            var2.disable();
         }

         this.n = false;
      }
   }

   @Override
   public void onTick() {
      boolean var10000 = v4.d;
      ms var2 = this.g();
      boolean var1 = var10000;
      ms var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   private ms g() {
      boolean var1;
      ms var2;
      label71: {
         var1 = v4.d;
         if (T) {
            ms var3;
            label65: {
               var3 = k;
               if (!var1) {
                  if (k == null) {
                     var3 = null;
                     break label65;
                  }

                  var3 = k.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label71;
            }
         }

         vr var4 = this;
         if (!var1) {
            if (this.J == null) {
               this.J = new bx();
            }

            var4 = this;
         }

         var2 = var4.J;
      }

      ms var5;
      var5 = var2;
      label57:
      if (!var1) {
         if (var2 != this.K) {
            this.K = var2;
            this.n = false;
            var5 = var2;
            if (var1) {
               break label57;
            }

            if (var2 != null) {
               var2.attach(this.e);
            }
         }

         var5 = var2;
      }

      if (!var1) {
         label47:
         if (var5 != null) {
            vr var6 = this;
            if (!var1) {
               if (this.n) {
                  break label47;
               }

               var6 = this;
            }

            if (!var1) {
               if (!var6.isRuntimeActive()) {
                  break label47;
               }

               var6 = this;
            }

            var6.n = true;
            var2.enable();
         }

         var5 = var2;
      }

      return var5;
   }

   private ms R$ms() {
      boolean var1;
      ms var3;
      var1 = v4.d;
      label36:
      if (T) {
         var3 = D;
         if (!var1) {
            if (D == null) {
               var3 = null;
               break label36;
            }

            var3 = D.get();
         }

         var3 = var3;
      } else {
         var3 = this.J;
      }

      ms var2 = var3;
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
         return var3 == this.K ? var2 : null;
      }
   }

   public static void C(Supplier<ms> var0, Supplier<ms> var1) {
      if (!T) {
         throw new IllegalStateException(b(11030, -31028));
      }

      k = Objects.requireNonNull(var0);
      D = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
