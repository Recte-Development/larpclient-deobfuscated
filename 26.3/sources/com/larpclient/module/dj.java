package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.r7;
import com.larpclient.loader.f0;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.world.entity.LivingEntity;

public final class dj extends Module {
   private final h T;
   private final com.larpclient.module.q J;
   private final com.larpclient.module.q Y;
   private final com.larpclient.module.q E;
   private final z j;
   private final com.larpclient.module.q p;
   private final com.larpclient.module.q s;
   private final z a;
   private final com.larpclient.module.q P;
   private final com.larpclient.module.q m;
   private static  boolean z;
   private static Supplier<f0> K;
   private static Supplier<f0> v;
   private final f0.p N;
   private final f0 f;
   private f0 l;
   private static  String[] b;
   private static  String[] c;

   public dj() {
      boolean var1;
      label26: {
         super("ElytraHelper", "Handles elytra takeoff and fireworks for you", Category.MOVEMENT, -1);
         this.T = this.addSetting(new h("Firework Key", "Hold this key to use hotbar fireworks while gliding", -1));
         this.J = this.addSetting(new com.larpclient.module.q("Auto Start", "Start gliding when falling with an elytra equipped", true));
         this.Y = this.addSetting(new com.larpclient.module.q("Fast Start", "Use a firework on the first automatic takeoff", true));
         boolean var10000 = d0.Q;
         this.E = this.addSetting(new com.larpclient.module.q("Combat Relaunch", "Jump and relaunch when landing with an elytra equipped", true));
         this.j = this.addSetting(new z("Relaunch Delay", "Delay after the relaunch jump in milliseconds", 175.0, 0.0, 1000.0, 25.0));
         this.p = this.addSetting(new com.larpclient.module.q("Relaunch Firework", "Use a firework after the relaunch", true));
         this.s = this.addSetting(new com.larpclient.module.q("Auto Firework", "Use hotbar fireworks when flight speed drops", false));
         this.a = this.addSetting(new z("Delay", "Minimum time between fireworks in milliseconds", 650.0, 100.0, 2000.0, 25.0));
         var1 = var10000;
         this.P = this.addSetting(new com.larpclient.module.q("Only With Target", "Automatic fireworks require the current Kill Aura target", false));
         this.m = this.addSetting(new com.larpclient.module.q("Only While Gliding", "Automatic fireworks require active gliding", true));
         this.N = new f0.p() {
            @Override
            public Module module() {
               return dj.this;
            }

            @Override
            public int fireworkKey() {
               return dj.this.T.getValue();
            }

            @Override
            public boolean autoStart() {
               return dj.this.J.getValue();
            }

            @Override
            public boolean fastStart() {
               return dj.this.Y.getValue();
            }

            @Override
            public boolean combatRelaunch() {
               return dj.this.E.getValue();
            }

            @Override
            public double relaunchDelay() {
               return dj.this.j.getValue();
            }

            @Override
            public boolean relaunchFirework() {
               return dj.this.p.getValue();
            }

            @Override
            public boolean autoFirework() {
               return dj.this.s.getValue();
            }

            @Override
            public double delay() {
               return dj.this.a.getValue();
            }

            @Override
            public boolean onlyWithTarget() {
               return dj.this.P.getValue();
            }

            @Override
            public boolean onlyWhileGliding() {
               return dj.this.m.getValue();
            }

            @Override
            public boolean frozen() {
               return dj.this.C();
            }

            @Override
            public boolean claimedByOther() {
               return dj.this.R();
            }
         };
         this.f = z ? null : new com.larpclient.loader.features.q5.l();
         this.l = this.f;
         this.Y.N(this.J::getValue);
         this.j.N(this.E::getValue);
         this.p.N(this.E::getValue);
         this.a.N(this.s::getValue);
         dj var2 = this;
         if (!var1) {
            this.P.N(this.s::getValue);
            this.m.N(this.s::getValue);
            if (this.f == null) {
               break label26;
            }

            var2 = this;
         }

         var2.f.attach(this.N);
      }

      if (Module.Z) {
         d0.Q = !var1;
      }
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   private f0 U() {
      boolean var1 = d0.Q;
      if (!z) {
         return this.f;
      }

      f0 var3;
      label31: {
         var3 = K;
         if (!var1) {
            if (K == null) {
               var3 = null;
               break label31;
            }

            var3 = K.get();
         }

         var3 = var3;
      }

      f0 var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.l) {
            this.l = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               var2.attach(this.N);
               var2.enable();
               gw.a(b(-25463, -23016), "Takeoff and rockets attached");
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private f0 o() {
      boolean var1 = d0.Q;
      if (!z) {
         return this.f;
      }

      f0 var3;
      label36: {
         var3 = v;
         if (!var1) {
            if (v == null) {
               var3 = null;
               break label36;
            }

            var3 = v.get();
         }

         var3 = var3;
      }

      f0 var2 = var3;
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
         return var3 == this.l ? var2 : null;
      }
   }

   public static void n(Supplier<f0> var0, Supplier<f0> var1) {
      if (!z) {
         throw new IllegalStateException("The streamed ElytraHelper host requires its bootstrap marker");
      }

      K = Objects.requireNonNull(var0);
      v = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      boolean var10000 = d0.Q;
      f0 var2 = this.o();
      boolean var1 = var10000;
      f0 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.enable();
   }

   @Override
   public void onDisable() {
      boolean var10000 = d0.Q;
      f0 var2 = this.o();
      boolean var1 = var10000;
      f0 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.disable();
   }

   private boolean C() {
      boolean var1;
      d0 var3;
      label41: {
         boolean var10000 = d0.Q;
         ds var2 = ds.e();
         var1 = var10000;
         var3 = d0.Z();
         ds var4 = var2;
         if (!var1) {
            if (var2 == null) {
               break label41;
            }

            var4 = var2;
         }

         var10000 = var4.H();
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      d0 var6 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var6 = var3;
      }

      boolean var7 = var6.T();
      return var1 ? var7 : var7;
   }

   private boolean R() {
      return r7.z(this);
   }

   @Override
   public void onTick() {
      boolean var10000 = d0.Q;
      f0 var2 = this.U();
      boolean var1 = var10000;
      f0 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   public static LivingEntity i() {
      boolean var0;
      LivingEntity var4;
      label46: {
         boolean var10000 = d0.Q;
         v6 var1 = v6.t();
         var0 = var10000;
         v6 var3 = var1;
         if (!var0) {
            if (var1 == null) {
               var4 = null;
               break label46;
            }

            var3 = var1;
         }

         var4 = var3.J();
      }

      LivingEntity var2;
      label50: {
         var2 = var4;
         var4 = var2;
         if (!var0) {
            if (var2 == null) {
               return null;
            }

            var4 = var2;
            if (var0) {
               break label50;
            }
         }

         if (!var4.isAlive()) {
            return null;
         }

         var4 = var2;
      }

      if (!var0) {
         if (var4.isRemoved()) {
            return null;
         }

         var4 = var2;
         if (var0) {
            return var2;
         }
      }

      return var4.level() == getMc().level ? var2 : null;
   }

   @Override
   public String getStatus() {
      boolean var10000 = d0.Q;
      f0 var2 = this.o();
      boolean var1 = var10000;
      f0 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      return var3.status();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
