package com.larpclient.module;

import com.larpclient.gf;
import com.larpclient.gw;
import com.larpclient.m_;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.loader.n5;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Input;

public final class v4 extends Module {
   private static v4 M;
   private final com.larpclient.module.q u = this.addSetting(J("auto-swap", "Auto Swap", "Select a mace immediately before a smash hit", true));
   private final i p = this.addSetting(s("pick", "Pick", "Prefer damage or a Wind Burst mace for smash hits", "Damage", "Damage", "Wind Burst"));
   private final com.larpclient.module.q e = this.addSetting(J("breach-swap", "Breach Swap", "Use a Breach mace for ordinary hits when expected damage improves by 15%. Skipped on Paper servers, which reset the charge on a swap", false));
   private final com.larpclient.module.q Q = this.addSetting(J("swap-back", "Swap Back", "Return to the previous hotbar slot after the attack", true));
   private final com.larpclient.module.q B = this.addSetting(J("smash-assist", "Smash Assist", "Attack the enemy under the crosshair during a qualifying fall", false));
   private final i W = this.addSetting(s("smash-timing", "Smash Timing", "Delay while the next movement step can still reach the target", "Delayed", "Direct", "Delayed"));
   private final z l = this.addSetting(new z("min-fall", "Minimum fall distance for automatic smash hits", 3.0, 1.5, 30.0, 0.5) {
      private static  String d;

      @Override
      public String getDisplayName() {
         return d;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final com.larpclient.module.q y = this.addSetting(J("mobs", "Mobs", "Allow smash assistance against non-player enemies", false));
   private final com.larpclient.module.q a = this.addSetting(J("silent-aim", "Silent Aim", "Turn toward a nearby enemy and smash it during a fall while your view stays free", false));
   private final z I = this.addSetting(H("aim-range", "Aim Range", "Distance at which Silent Aim starts turning toward an enemy", 6.0, 3.0, 10.0, 0.5));
   private final z N = this.addSetting(H("turn-speed", "Turn Speed", "Maximum Silent Aim turn in degrees per tick", 60.0, 10.0, 180.0, 5.0));
   private final i v = this.addSetting(
      s(
         "rotation",
         "Rotation",
         "Kill Aura rotation engine that turns the player toward the target; Legit moves most like a hand",
         "Sloth",
         "Sloth",
         "FunTime",
         "Polar",
         "Matrix",
         "Legit"
      )
   );
   private final com.larpclient.module.q S = this.addSetting(J("lead-turn", "Lead Turn", "In a fast fall, start turning early enough that the turn finishes before the target is in reach", true));
   private final i D = this.addSetting(
      s("stun-slam", "Stun Slam", "When a smash target raises a shield, hit it with your best axe to disable the shield, then smash. Same Tick sends both hits at once; Next Tick smashes a tick later, which Grim's experimental packet order check does not flag", "Same Tick", "Same Tick", "Next Tick", "Off")
   );
   private final i q = this.addSetting(
      s("range-ring", "Range Ring", "Draw Silent Aim's reach on the ground below you: an enemy standing inside the ring is in range. In Air shows it only while you are off the ground", "In Air", "In Air", "Always", "Off")
   );
   private final com.larpclient.module.q o = this.addSetting(J("target-mark", "Target Mark", "Outline the enemy Silent Aim is turning toward and mark where your real facing points; green once that facing is on the enemy", true));
   private final z x = this.addSetting(H("return-speed", "Return Speed", "Most the player turns per tick back to your look after Silent Aim lets go, like a hand. 180 returns at once", 35.0, 10.0, 180.0, 5.0));
   private final gf X = new gf();
   private final n5.o f = new n5.o() {
      @Override
      public Module module() {
         return v4.this;
      }

      @Override
      public com.larpclient.module.q autoSwap() {
         return v4.this.u;
      }

      @Override
      public i pick() {
         return v4.this.p;
      }

      @Override
      public com.larpclient.module.q breachSwap() {
         return v4.this.e;
      }

      @Override
      public com.larpclient.module.q swapBack() {
         return v4.this.Q;
      }

      @Override
      public com.larpclient.module.q smashAssist() {
         return v4.this.B;
      }

      @Override
      public i smashTiming() {
         return v4.this.W;
      }

      @Override
      public z minFall() {
         return v4.this.l;
      }

      @Override
      public com.larpclient.module.q mobs() {
         return v4.this.y;
      }

      @Override
      public com.larpclient.module.q silentAim() {
         return v4.this.a;
      }

      @Override
      public z aimRange() {
         return v4.this.I;
      }

      @Override
      public z turnSpeed() {
         return v4.this.N;
      }

      @Override
      public i rotation() {
         return v4.this.v;
      }

      @Override
      public com.larpclient.module.q leadTurn() {
         return v4.this.S;
      }

      @Override
      public i stunSlam() {
         return v4.this.D;
      }

      @Override
      public i rangeRing() {
         return v4.this.q;
      }

      @Override
      public z returnSpeed() {
         return v4.this.x;
      }

      @Override
      public gf returnTurn() {
         return v4.this.X;
      }

      @Override
      public void status(String var1) {
         v4.this.n = var1;
      }
   };
   private static  boolean t;
   private static Supplier<n5> R;
   private static Supplier<n5> m;
   private n5 T;
   private n5 C;
   private boolean F;
   private String n = "Waiting";
   public static boolean d;
   private static  String[] b;
   private static  String[] c;

   public v4() {
      super("Mace", "Switches to your mace for smash hits. It can also help you land smashes and use Silent Aim", Category.COMBAT, -1);
      M = this;
      this.p.N(this.u::getValue);
      this.e.N(this.u::getValue);
      this.Q.N(() -> {
         boolean var1 = d;
         boolean var10000 = this.u.getValue();
         if (!var1) {
            if (!var10000) {
               var10000 = this.w();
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
      });
      this.W.N(this::w);
      this.l.N(this::w);
      this.y.N(this::w);
      this.I.N(this.a::getValue);
      this.S.N(this.a::getValue);
      this.N.N(this.a::getValue);
      this.v.N(this.a::getValue);
      this.q.N(this.a::getValue);
      this.o.N(this.a::getValue);
      this.x.N(this.a::getValue);
      this.a.h(var1 -> this.H());
   }

   public static v4 N() {
      return M;
   }

   public gf s() {
      return this.X;
   }

   public double M() {
      return this.x.getValue();
   }

   @Override
   public String getDisplayName() {
      return "Auto Mace";
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   private boolean w() {

      boolean var1 = d;
      boolean var10000 = this.B.getValue();
      if (!var1) {
         if (!var10000) {
            var10000 = this.a.getValue();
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

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.M);
   }

   @Override
   public String getStatus() {
      return this.n;
   }

   @Override
   public void onEnable() {
      boolean var1 = d;
      this.F = false;
      if (!var1) {
         if (this.k() == null) {
            this.n = "Waiting for the feature to load";
         }

         gw.C(
            "Mace",
            "Active; autoSwap={}, smashAssist={}, silentAim={}, timing={}, minFall={}, stunSlam={}, leadTurn={}, rangeRing={}, targetMark={}, returnSpeed={}",
            this.u.getValue(),
            this.B.getValue(),
            this.a.getValue(),
            this.W.getValue(),
            this.l.getValue(),
            this.D.getValue(),
            this.S.getValue(),
            this.q.getValue(),
            this.o.getValue(),
            this.x.getValue().intValue()
         );
      }
   }

   @Override
   public void onDisable() {
      boolean var1 = d;
      n5 var2 = this.T$n5();
      if (!var1) {
         if (var2 != null) {
            var2.disable();
         }

         this.F = false;
         this.n = "Waiting";
         gw.a("Mace", "Disabled or context suspended; hotbar, view and sprint ownership released");
      }
   }

   public static void X() {
      v4 var1 = M;
      boolean var0 = d;
      v4 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = var1;
      }

      n5 var2 = var10000.k();
      n5 var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.beforeInput();
   }

   public void n(LocalPlayer var1, Entity var2) {
      boolean var3 = d;
      v4 var10000 = this;
      if (!var3) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      n5 var4 = var10000.k();
      n5 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.beforeAttack(var1, var2);
   }

   public boolean C(LocalPlayer var1, Entity var2) {
      boolean var3 = d;
      boolean var10000 = this.isRuntimeActive();
      if (!var3) {
         label39:
         if (var10000) {
            v4 var5 = this;
            if (!var3) {
               if (this.D.b("Off")) {
                  break label39;
               }

               var5 = this;
            }

            n5 var4 = var5.k();
            n5 var6 = var4;
            if (!var3) {
               if (var4 == null) {
                  return false;
               }

               var6 = var4;
            }

            var10000 = var6.claimsStunSlam(var1, var2);
            if (var3) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public void h(LocalPlayer var1, Entity var2) {
      boolean var3 = d;
      v4 var10000 = this;
      if (!var3) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      n5 var4 = var10000.k();
      n5 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.afterAttack(var1, var2);
   }

   public boolean a() {
      return this.p.b("Wind Burst");
   }

   public String q() {
      return this.D.getValue();
   }

   @Override
   public void onTick() {
      boolean var1 = d;
      n5 var2 = this.k();
      if (!var1) {
         if (var2 == null) {
            this.n = "Waiting for the feature to load";
            return;
         }

         var2.tick();
      }
   }

   public double n(LocalPlayer var1) {
      com.larpclient.module.v4 var5 = null;
      boolean var2 = d;
      Object var10000 = this;
      if (!var2) {
         if (!this.isRuntimeActive()) {
            return 0.0;
         }

         var10000 = this.a.getValue();
      }

      if ((Boolean)var10000 && var1 != null) {
         label51: {
            i var4 = this.q;
            if (!var2) {
               if (this.q.b("Off")) {
                  return 0.0;
               }

               var5 = this;
               if (var2) {
                  break label51;
               }

               var4 = this.q;
            }

            if (var4.b("In Air") && var1.onGround()) {
               return 0.0;
            }

            var5 = this;
         }

         n5 var3 = var5.k();
         n5 var6 = var3;
         if (!var2) {
            if (var3 == null) {
               return 0.0;
            }

            var6 = var3;
         }

         return var6.ringRange(var1);
      } else {
         return 0.0;
      }
   }

   public double l(double var1, double var3, double var5) {
      boolean var10000 = d;
      n5 var8 = this.k();
      boolean var7 = var10000;
      n5 var9 = var8;
      if (!var7) {
         if (var8 == null) {
            return 0.0;
         }

         var9 = var8;
      }

      return var9.ringRadius(var1, var3, var5);
   }

   public LivingEntity I() {
      boolean var1 = d;
      v4 var10000 = this;
      if (!var1) {
         if (!this.o.getValue()) {
            return null;
         }

         var10000 = this;
      }

      if (var1) {
         return var10000.G();
      } else {
         return var10000.A() ? this.G() : null;
      }
   }

   private LivingEntity G() {
      boolean var10000 = d;
      n5 var2 = this.T$n5();
      boolean var1 = var10000;
      n5 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.aimTarget();
   }

   private void H() {
      boolean var10000 = d;
      n5 var2 = this.T$n5();
      boolean var1 = var10000;
      n5 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.releaseAim();
   }

   public float L(float var1, float var2) {
      return this.A() ? v6.S(var1, var2, 35.0F, 0.25F) : var1;
   }

   public boolean A() {
      boolean var1 = d;
      boolean var10000 = this.isRuntimeActive();
      if (!var1) {
         label55:
         if (var10000) {
            v4 var3 = this;
            if (!var1) {
               if (!this.a.getValue()) {
                  break label55;
               }

               var3 = this;
            }

            LivingEntity var2 = var3.G();
            LivingEntity var4 = var2;
            if (!var1) {
               if (var2 == null) {
                  return false;
               }

               var4 = var2;
            }

            if (!var1) {
               if (!var4.isAlive()) {
                  return false;
               }

               var4 = var2;
            }

            var10000 = var4.isRemoved();
            if (!var1) {
               if (var10000) {
                  return false;
               }

               var10000 = q7.J(this);
            }

            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public void t() {
      boolean var10000 = d;
      n5 var2 = this.k();
      boolean var1 = var10000;
      n5 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.noteSmash();
   }

   public boolean S(LocalPlayer var1, LivingEntity var2) {
      boolean var10000 = d;
      n5 var4 = this.k();
      boolean var3 = var10000;
      n5 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      var10000 = var5.smashReady(var1, var2);
      return var3 ? var10000 : var10000;
   }

   public boolean e(LocalPlayer var1, LivingEntity var2) {
      boolean var10000 = d;
      n5 var4 = this.k();
      boolean var3 = var10000;
      n5 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      var10000 = var5.holdsSmash(var1, var2);
      return var3 ? var10000 : var10000;
   }

   public static boolean T() {
      v4 var1 = M;
      boolean var0 = d;
      v4 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      boolean var4 = var10000.isRuntimeActive();
      if (var0) {
         return var4;
      }

      if (var4) {
         boolean var7 = var1.w();
         if (var0) {
            return var7;
         }

         if (var7) {
            Minecraft var2 = getMc();
            if (var2.player == null) {
               return false;
            }

            if (qe.E() == qe.i.w) {
               return true;
            }

            n5 var3 = var1.T$n5();
            n5 var5 = var3;
            if (!var0) {
               if (var3 == null) {
                  return false;
               }

               var5 = var3;
            }

            boolean var6 = var5.sprintHeld(var2);
            if (var0) {
               return var6;
            }

            if (var6) {
               return true;
            }

            return false;
         }
      }

      return false;
   }

   public static Input g(LocalPlayer var0, Input var1) {
      v4 var3 = M;
      boolean var2 = d;
      v4 var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1;
         }

         var10000 = var3;
      }

      if (var10000.isRuntimeActive()) {
         LocalPlayer var4 = var0;
         if (!var2) {
            if (var0 == null) {
               return var1;
            }

            var4 = var0;
         }

         if (var4 == getMc().player && qe.E() == qe.i.w) {
            LocalPlayer var5 = var0;
            if (!var2) {
               if (!var0.isSprinting()) {
                  return m_.w(var1);
               }

               var5 = var0;
            }

            var5.setSprinting(false);
            gw.a("Mace", "Silent Aim lock released sprint");
            return m_.w(var1);
         }
      }

      return var1;
   }

   private n5 k() {
      boolean var1;
      n5 var2;
      label71: {
         var1 = d;
         if (t) {
            n5 var3;
            label65: {
               var3 = R;
               if (!var1) {
                  if (R == null) {
                     var3 = null;
                     break label65;
                  }

                  var3 = R.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label71;
            }
         }

         v4 var4 = this;
         if (!var1) {
            if (this.T == null) {
               this.T = new com.larpclient.loader.features.q2.e();
            }

            var4 = this;
         }

         var2 = var4.T;
      }

      n5 var5;
      var5 = var2;
      label57:
      if (!var1) {
         if (var2 != this.C) {
            this.C = var2;
            this.F = false;
            var5 = var2;
            if (var1) {
               break label57;
            }

            if (var2 != null) {
               var2.attach(this.f);
            }
         }

         var5 = var2;
      }

      if (!var1) {
         label47:
         if (var5 != null) {
            v4 var6 = this;
            if (!var1) {
               if (this.F) {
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

            var6.F = true;
            var2.enable();
         }

         var5 = var2;
      }

      return var5;
   }

   private n5 T$n5() {
      boolean var1;
      n5 var3;
      var1 = d;
      label36:
      if (t) {
         var3 = m;
         if (!var1) {
            if (m == null) {
               var3 = null;
               break label36;
            }

            var3 = m.get();
         }

         var3 = var3;
      } else {
         var3 = this.T;
      }

      n5 var2 = var3;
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
         return var3 == this.C ? var2 : null;
      }
   }

   public static void W(Supplier<n5> var0, Supplier<n5> var1) {
      if (!t) {
         throw new IllegalStateException("The streamed Mace host requires its bootstrap marker");
      }

      R = Objects.requireNonNull(var0);
      m = Objects.requireNonNull(var1);
   }

   private static com.larpclient.module.q J(String var0, final String var1, String var2, boolean var3) {
      return new com.larpclient.module.q(var0, var2, var3) {
         @Override
         public String getDisplayName() {
            return var1;
         }
      };
   }

   private static z H(String var0, final String var1, String var2, double var3, double var5, double var7, double var9) {
      return new z(var0, var2, var3, var5, var7, var9) {
         @Override
         public String getDisplayName() {
            return var1;
         }
      };
   }

   private static i s(String var0, final String var1, String var2, String var3, String... var4) {
      return new i(var0, var2, var3, var4) {
         @Override
         public String getDisplayName() {
            return var1;
         }
      };
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
