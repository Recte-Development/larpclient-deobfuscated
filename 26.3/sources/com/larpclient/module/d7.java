package com.larpclient.module;

import com.larpclient.bd;
import com.larpclient.gw;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.rj;
import com.larpclient.loader.mz;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;

public final class d7 extends Module implements rj.v, bd.k {
   private static d7 w;
   private final com.larpclient.module.q Q = this.addSetting(new com.larpclient.module.q("Auto Switch", "Use suitable hotbar blocks and restore your selected slot", true));
   private final com.larpclient.module.q D = this.addSetting(new com.larpclient.module.q("Safe Walk", "Sneak at a ledge while grounded so you stop at the edge; jumping stays manual", true));
   private final com.larpclient.module.q f;
   private final z A;
   private final z S;
   private final z P;
   private final com.larpclient.module.q y;
   private final com.larpclient.module.q X;
   private final bd T;
   private Object k;
   private Object u;
   private static  boolean H;
   private static Supplier<mz> J;
   private static Supplier<mz> C;
   private final mz.y R;
   private final mz q;
   private mz o;
   private static  String[] a;
   private static  String[] b;

   public d7() {
      super("Scaffold", "Places blocks under your feet as you walk. Your player visibly aims while you can still look around", Category.MOVEMENT, -1);
      boolean var10000 = d0.Q;
      this.f = this.addSetting(new com.larpclient.module.q("Keep Height", "Build at the height captured when enabled or when this setting changes", false));
      this.A = this.addSetting(new z("Look Ahead", "Extra footprint prediction in your movement direction, in blocks", 0.35, 0.0, 0.6, 0.05));
      boolean var1 = var10000;
      this.S = this.addSetting(new z("Range", "Placement reach capped by native block reach", 4.1, 1.0, 6.0, 0.1));
      this.P = this.addSetting(new z("Delay", "Extra ticks between placement attempts; zero allows one per tick", 0.0, 0.0, 10.0, 1.0));
      this.y = this.addSetting(new com.larpclient.module.q("Pause Using Item", "Pause while eating or using an item", true));
      this.X = this.addSetting(new com.larpclient.module.q("Pause Mining", "Pause while the attack key is held", true));
      this.T = new bd(this, var1x -> this.addSetting(var1x));
      this.R = new mz.y() {
         @Override
         public Module module() {
            return d7.this;
         }

         @Override
         public boolean autoSwitch() {
            return d7.this.Q.getValue();
         }

         @Override
         public boolean keepHeight() {
            return d7.this.f.getValue();
         }

         @Override
         public double lookAhead() {
            return d7.this.A.getValue();
         }

         @Override
         public double range() {
            return d7.this.S.getValue();
         }

         @Override
         public int delay() {
            return d7.this.P.getValue().intValue();
         }

         @Override
         public bd highlight() {
            return d7.this.T;
         }

         @Override
         public boolean ready() {
            return d7.this.z();
         }

         @Override
         public boolean wantsFreeView() {
            return d7.this.w();
         }

         @Override
         public boolean walking() {
            return d7.this.J();
         }

         @Override
         public boolean outerView() {
            return d7.T();
         }

         @Override
         public Object player() {
            return d7.this.u;
         }
      };
      this.q = H ? null : new com.larpclient.loader.features.q5.x();
      d7 var3 = this;
      if (!var1) {
         this.o = this.q;
         w = this;
         if (this.q != null) {
            this.q.attach(this.R);
         }

         this.f.h(var1x -> {
            boolean var10000x = d0.Q;
            mz var3x = this.h();
            boolean var2 = var10000x;
            mz var4 = var3x;
            if (!var2) {
               if (var3x == null) {
                  return;
               }

               var4 = var3x;
            }

            var4.settingChanged(this.isInGame());
         });
         var3 = this;
      }

      var3.Q.h(var1x -> {
         boolean var10000x = d0.Q;
         mz var3x = this.h();
         boolean var2 = var10000x;
         mz var4 = var3x;
         if (!var2) {
            if (var3x == null) {
               return;
            }

            var4 = var3x;
         }

         var4.settingChanged(false);
      });
   }

   public static d7 U() {
      return w;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.U);
   }

   @Override
   public bd placementHighlight() {
      return this.T;
   }

   @Override
   public String getStatus() {
      boolean var10000 = d0.Q;
      mz var2 = this.h();
      boolean var1 = var10000;
      mz var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return this.isEnabled() ? "Waiting for the feature to load" : "Inactive";
         }

         var3 = var2;
      }

      return var3.status();
   }

   @Override
   public boolean allowsDetachedCamera() {
      return true;
   }

   public List<p<?>> c() {
      return List.of(this.Q, this.D, this.f, this.A, this.S, this.P, this.y, this.X);
   }

   private mz M() {
      boolean var1 = d0.Q;
      if (!H) {
         return this.q;
      }

      mz var3;
      label31: {
         var3 = J;
         if (!var1) {
            if (J == null) {
               var3 = null;
               break label31;
            }

            var3 = J.get();
         }

         var3 = var3;
      }

      mz var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.o) {
            this.o = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               var2.attach(this.R);
               var2.enable();
               gw.a(this.getName(), "Bridging attached");
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private mz h() {
      boolean var1 = d0.Q;
      if (!H) {
         return this.q;
      }

      mz var3;
      label36: {
         var3 = C;
         if (!var1) {
            if (C == null) {
               var3 = null;
               break label36;
            }

            var3 = C.get();
         }

         var3 = var3;
      }

      mz var2 = var3;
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
         return var3 == this.o ? var2 : null;
      }
   }

   public static void k(Supplier<mz> var0, Supplier<mz> var1) {
      if (!H) {
         throw new IllegalStateException("The streamed Scaffold host requires its bootstrap marker");
      }

      J = Objects.requireNonNull(var0);
      C = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      boolean var10000 = d0.Q;
      getMc();
      boolean var1 = var10000;
      mz var2 = this.h();
      if (!var1) {
         if (var2 != null) {
            var2.enable();
         }

         this.k = mc.level;
         this.u = mc.player;
         gw.C(this.getName(), "Enabled: real instant player aim, free camera (also behind Freelook and Freecam), native placement, safe walk (sneak at ledges)={}, keep height={}; clicks wait until the look already sent reaches the support; selected slot is restored", this.D.getValue(), this.f.getValue());
      }
   }

   @Override
   public void onDisable() {
      label17: {
         label16: {
            boolean var1 = d0.Q;
            mz var2 = this.h();
            if (!var1) {
               if (var2 == null) {
                  break label16;
               }

               var2.disable();
            }

            if (!var1) {
               break label17;
            }
         }

         qe.i(qe.i.Q);
      }

      this.k = this.u = null;
   }

   private boolean s() {
      boolean var1 = d0.Q;
      if (this.isRuntimeActive()) {
         Minecraft var10000 = mc;
         if (!var1) {
            if (mc == null) {
               return false;
            }

            var10000 = mc;
         }

         if (!var1) {
            if (var10000.player == null) {
               return false;
            }

            var10000 = mc;
         }

         if (!var1) {
            if (var10000.level == null) {
               return false;
            }

            var10000 = (Minecraft)this.k;
         }

         if (!var1) {
            if (var10000 != mc.level) {
               return false;
            }

            var10000 = (Minecraft)this.u;
         }

         if (var10000 == mc.player) {
            var10000 = mc;
            if (!var1) {
               if (!mc.player.isAlive()) {
                  return false;
               }

               var10000 = mc;
            }

            if (!var1) {
               if (var10000.player.isSpectator()) {
                  return false;
               }

               var10000 = mc;
            }

            if (!var1) {
               if (var10000.gui.screen() != null) {
                  return false;
               }

               var10000 = mc;
            }

            boolean var3 = var10000.isWindowActive();
            if (var1) {
               return var3;
            }

            if (var3) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean J() {
      LocalPlayer var2 = mc.player;
      boolean var1 = d0.Q;
      LocalPlayer var10000 = var2;
      if (!var1) {
         if (var2.isPassenger()) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.isFallFlying()) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.getAbilities().flying) {
            return false;
         }

         var10000 = var2;
      }

      label80: {
         if (!var1) {
            if (var10000.noPhysics) {
               return false;
            }

            var10000 = var2;
            if (var1) {
               break label80;
            }
         }

         if (var10000.isSleeping()) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.isMobilityRestricted()) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.onClimbable()) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.isInWater()) {
            return false;
         }

         var10000 = var2;
      }

      boolean var3 = var10000.isInLava();
      return var1 ? var3 : !var3;
   }

   private static boolean i() {
      boolean var0;
      ds var2;
      d0 var3;
      label62: {
         boolean var10000 = d0.Q;
         dc var1 = dc.j();
         var2 = ds.e();
         var0 = var10000;
         var3 = d0.Z();
         dc var4 = var1;
         if (!var0) {
            if (var1 == null) {
               break label62;
            }

            var4 = var1;
         }

         var10000 = var4.j$Z();
         if (var0) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      label63: {
         ds var6 = var2;
         if (!var0) {
            if (var2 == null) {
               break label63;
            }

            var6 = var2;
         }

         boolean var8 = var6.H();
         if (var0) {
            return var8;
         }

         if (var8) {
            return true;
         }
      }

      label64: {
         d0 var7 = var3;
         if (!var0) {
            if (var3 == null) {
               break label64;
            }

            var7 = var3;
         }

         boolean var9 = var7.T();
         if (var0) {
            return var9;
         }

         if (var9) {
            return true;
         }
      }

      boolean var10 = dy.g();
      return var0 ? var10 : var10;
   }

   private boolean N() {

      boolean var1 = d0.Q;
      boolean var10000 = this.s();
      if (!var1) {
         if (var10000) {
            var10000 = this.J();
            if (var1) {
               return var10000;
            }

            if (var10000) {
               LocalPlayer var2 = mc.player;
               Boolean var3 = var2;
               if (!var1) {
                  if (!(var2.fallDistance <= 3.0)) {
                     return false;
                  }

                  var3 = this.y.getValue();
               }

               var3 = var3;
               if (!var1) {
                  label46: {
                     if (var3) {
                        var3 = var2;
                        if (var1) {
                           break label46;
                        }

                        if (var2.isUsingItem()) {
                           return false;
                        }
                     }

                     var3 = this.X.getValue();
                  }

                  var3 = var3;
               }

               boolean var6 = var3;
               if (var1) {
                  return var6;
               }

               if (!var6) {
                  return true;
               }

               var6 = mc.options.keyAttack.isDown();
               if (var1) {
                  return var6;
               }

               if (!var6) {
                  return true;
               }

               return false;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   private static boolean T() {
      boolean var10000 = d0.Q;
      qe.i var1 = qe.E$qei();
      boolean var0 = var10000;
      qe.i var2 = var1;
      if (!var0) {
         if (var1 == qe.i.Y) {
            return true;
         }

         var2 = var1;
      }

      return var2 == qe.i.D;
   }

   private boolean z() {
      boolean var1 = d0.Q;
      boolean var10000 = this.N();
      if (!var1) {
         if (var10000) {
            var10000 = q7.z(this);
            if (var1) {
               return var10000;
            }

            label45:
            if (var10000) {
               var10000 = q7.G();
               if (!var1) {
                  if (var10000) {
                     break label45;
                  }

                  var10000 = T();
               }

               label34:
               if (!var1) {
                  if (!var10000) {
                     var10000 = qe.R(qe.i.Q);
                     if (var1) {
                        break label34;
                     }

                     if (!var10000) {
                        return false;
                     }
                  }

                  var10000 = i();
               }

               if (!var1) {
                  var10000 = !var10000;
               }

               return var10000;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   private String M(Player var1) {
      boolean var2 = d0.Q;
      d7 var10000 = this;
      if (!var2) {
         if (!this.D.getValue()) {
            return "Safe Walk is off";
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.s()) {
            return "a screen, focus loss or session change";
         }

         var10000 = this;
      }

      boolean var3 = var10000.J();
      if (!var2) {
         if (!var3) {
            return "vehicle, flight, climbing or liquid";
         }

         var3 = i();
      }

      if (!var2) {
         if (var3) {
            return "another module drives your motion";
         }

         var3 = var1.onGround();
      }

      if (!var2) {
         if (!var3) {
            return "not on the ground";
         }

         var3 = qe.q();
      }

      if (!var2) {
         if (var3) {
            return null;
         }

         var3 = mc.options.keyShift.isDown();
      }

      return var3 ? "you hold Shift" : null;
   }

   public static float a() {
      boolean var10000 = d0.Q;
      d7 var1 = w;
      Minecraft var2 = getMc();
      boolean var0 = var10000;
      d7 var4 = var1;
      if (!var0) {
         if (var1 == null) {
            return Float.NaN;
         }

         var4 = var1;
      }

      mz var3 = var4.h();
      mz var5 = var3;
      if (!var0) {
         if (var3 == null) {
            return Float.NaN;
         }

         var5 = var3;
      }

      float var6 = var5.heading();
      if (var0) {
         return var6;
      }

      if (!Float.isNaN(var6)) {
         Minecraft var7 = var2;
         if (!var0) {
            if (var2 == null) {
               return Float.NaN;
            }

            var7 = var2;
         }

         if (!var0) {
            if (var7.player == null) {
               return Float.NaN;
            }

            var7 = var2;
         }

         if (var7.player == var1.u && var1.isRuntimeActive()) {
            return var3.heading();
         }
      }

      return Float.NaN;
   }

   public static boolean k(Player var0) {
      d7 var2 = w;
      boolean var1 = d0.Q;
      d7 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      mz var3 = var10000.h();
      mz var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      return var4.ledgeSneaking() && var0 == getMc().player;
   }

   public static void Y() {
      boolean var0 = d0.Q;
      d7 var10000 = w;
      if (!var0) {
         if (w == null) {
            return;
         }

         var10000 = w;
      }

      mz var1 = var10000.h();
      mz var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.outerCameraReleased();
   }

   public boolean w() {
      boolean var1 = d0.Q;
      d7 var10000 = this;
      if (!var1) {
         if (!this.N()) {
            return false;
         }

         var10000 = this;
      }

      mz var2 = var10000.h();
      mz var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.wantsView();
      return var1 ? var4 : var4;
   }

   @Override
   public void aimPlacement(float var1, float var2) {
      boolean var3 = d0.Q;
      d7 var10000 = this;
      if (!var3) {
         if (!this.z()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!q7.i(var10000)) {
            return;
         }

         var10000 = this;
      }

      mz var4 = var10000.h();
      mz var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.aim(var1, var2);
   }

   public float t(float var1) {
      boolean var2 = d0.Q;
      if (this.isRuntimeActive()) {
         if (qe.E() != qe.i.Q) {
            float var10000 = a();
            if (var2) {
               return var10000;
            }

            if (Float.isNaN(var10000)) {
               return var1;
            }
         }

         mc.player.setYHeadRot(mc.player.getYRot());
         return mc.player.getYRot();
      } else {
         return var1;
      }
   }

   public static boolean Q(Player var0) {
      d7 var1 = w;
      return var1 != null && var0 == getMc().player && var1.M(var0) == null;
   }

   public static Input l(LocalPlayer var0, Input var1) {
      boolean var7 = false;
      java.lang.String var9 = null;
      d7 var3 = w;
      boolean var2 = d0.Q;
      d7 var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1;
         }

         var10000 = var3;
      }

      mz var4 = var10000.h();
      if (var4 == null) {
         return var1;
      }

      label39: {
         if (var0 == getMc().player) {
            var7 = var3.isRuntimeActive();
            if (var2) {
               break label39;
            }

            if (var7) {
               var7 = true;
               break label39;
            }
         }

         var7 = false;
      }

      boolean var5;
      label32: {
         var5 = var7;
         LocalPlayer var8 = var0;
         if (!var2) {
            if (Q(var0)) {
               var9 = null;
               break label32;
            }

            var8 = var0;
         }

         var9 = var8 == getMc().player ? var3.M(var0) : "another player";
      }

      String var6 = var9;
      return var4.assistInput(var0, var1, var5, var6);
   }

   @Override
   public void onTick() {
      boolean var10000 = d0.Q;
      mz var2 = this.M();
      boolean var1 = var10000;
      mz var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
