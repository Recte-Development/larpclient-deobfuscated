package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.hy;
import com.larpclient.k7;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.qm;
import com.larpclient.loader.pm;
import com.larpclient.loader.features.q2.b_;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class vq extends Module implements hy.v {
   private final hy N;
   private LocalPlayer K;
   private ClientLevel L;
   private final z E = this.e("Target Range", "Search distance for opponents", 9.0, 3.0, 15.0, 1.0);
   private final com.larpclient.module.q f = this.I("Players", "Target other survival players", true);
   private final com.larpclient.module.q H = this.I("Mobs", "Also target hostile mobs for combat or testing", false);
   private final z v = this.e("Min Damage", "Least estimated target damage in HP; a crystal that kills or pops always qualifies", 6.0, 1.0, 36.0, 0.5);
   private final z q = this.e("Max Self Damage", "Most estimated self damage in HP, unless the crystal kills or pops the target", 8.0, 0.0, 36.0, 0.5);
   private final com.larpclient.module.q V = this.I("Anti Suicide", "Never take a crystal that could bring you within Safety Margin of death", true);
   private final z i = this.e("Safety Margin", "Health in HP that Anti Suicide keeps above the estimated self damage", 2.0, 0.0, 10.0, 0.5);
   private final z Y = this.e("Max Friend Damage", "Most estimated damage in HP to a nearby friend; a crystal that would kill a friend is never used", 4.0, 0.0, 20.0, 0.5);
   private final z e = this.e("Break Range", "Crystal attack reach, capped by native entity reach", 4.5, 1.0, 6.0, 0.1);
   private final com.larpclient.module.q J = this.I("Place Obsidian", "Place an obsidian base near the target when no existing base qualifies", true);
   private final com.larpclient.module.q cn = this.I("Airborne Only", "Place new obsidian only while the target is in the air or was just hit", true);
   private final z G = this.k("Obsidian Delay Min", 50.0);
   private final z A = this.k("Obsidian Delay Max", 100.0);
   private final z cE = this.k("Place Delay Min", 50.0);
   private final z t;
   private final z d;
   private final z s;
   private final com.larpclient.module.q Q;
   private final z B;
   private final z X;
   private final com.larpclient.module.q U;
   private final z cr;
   private final z I;
   private final com.larpclient.module.q l;
   private final z r;
   private final i p;
   private final z a;
   private final z o;
   private final com.larpclient.module.q c;
   private final com.larpclient.module.q R;
   private final z O;
   private final z M;
   private final z h;
   private final z F;
   private final com.larpclient.module.q n;
   private final com.larpclient.module.q cf;
   private final com.larpclient.module.q k;
   private final com.larpclient.module.q u;
   private final z cH;
   private final com.larpclient.module.q W;
   public static final double z = 1.5;
   public static final double g = 0.75;
   private static  double[][] x;
   private static  Direction[] w;
   private static final double S = 40.0;
   private static  boolean C;
   private static Supplier<pm> b;
   private static Supplier<pm> P;
   private pm D;
   private final vq.r m;
   private String T;
   private String y;
   private static vq j;
   private static  String[] cb;
   private static  String[] db;

   @Override
   public hy placementPreview() {
      return this.N;
   }

   public static vq X() {
      return j;
   }

   public List<p<?>> F() {
      return List.of(this.E, this.f, this.H);
   }

   public List<p<?>> V() {
      return List.of(this.v, this.q, this.V, this.i, this.Y);
   }

   public List<p<?>> I() {
      return List.of(this.e, this.J, this.cn, this.G, this.A, this.cE, this.t, this.d, this.s);
   }

   public List<p<?>> e() {
      return List.of(this.Q, this.B, this.X, this.U, this.cr, this.I);
   }

   public List<p<?>> a() {
      return List.of(this.l, this.r);
   }

   public List<p<?>> J() {
      return List.of(this.p, this.a, this.o, this.c, this.R, this.O, this.M, this.h, this.F, this.n);
   }

   public List<p<?>> C() {
      return List.of(this.cf, this.k, this.u, this.cH, this.W);
   }

   public vq() {

      java.util.Iterator var14 = null;
      java.util.Iterator var15 = null;
      super("AutoCrystal", "Places and breaks end crystals for you", Category.COMBAT, -1);
      boolean var10000 = v4.d;
      this.t = this.k("Place Delay Max", 100.0);
      this.d = this.k("Break Delay Min", 30.0);
      this.s = this.k("Break Delay Max", 70.0);
      this.Q = this.I("Auto Switch", "Select hotbar crystals and obsidian when they are not in hand", true);
      this.B = this.k("Switch Delay Min", 0.0);
      this.X = this.k("Switch Delay Max", 50.0);
      this.U = this.I("Swap Back", "Return to your slot once no crystal action is left", true);
      this.cr = this.k("Swap Back Delay Min", 50.0);
      this.I = this.k("Swap Back Delay Max", 100.0);
      this.l = this.I("Work With Kill Aura", "Kill Aura hits open a combo window: crystals follow at once and Kill Aura waits while crystals are in hand", true);
      this.r = this.e("Combo Duration", "Milliseconds a Kill Aura hit keeps the combo window open", 1200.0, 200.0, 3000.0, 50.0);
      this.p = this.addSetting(new i("Rotation", "Visible turns the player while your camera stays free; Crosshair waits for your aim", "Visible", "Visible", "Crosshair"));
      this.a = this.e("Rotation Speed", "How quickly the turn closes on its aim", 12.0, 1.0, 30.0, 1.0);
      this.o = this.e("Max Turn Speed", "Fastest turn in degrees per second", 900.0, 30.0, 1800.0, 10.0);
      this.c = this.I("GCD Fix", "Turn in whole mouse-sensitivity steps", true);
      this.R = this.I("Humanize", "Add jitter, speed changes, a reaction delay and varied aim points", true);
      boolean var1 = var10000;
      this.O = this.e("Jitter", "Small aim wobble, in percent", 20.0, 0.0, 100.0, 1.0);
      this.M = this.e("Speed Variation", "How much the turn speed drifts, in percent", 25.0, 0.0, 100.0, 1.0);
      this.h = this.k("Reaction Delay Min", 40.0);
      this.F = this.k("Reaction Delay Max", 120.0);
      this.n = this.I("Randomize Aim Point", "Aim at a varied point on each face instead of its center", true);
      this.cf = this.I("Pause Using Item", "Pause while eating, drinking or using an item", true);
      this.k = this.I("Pause Weakness", "Pause placement too when weakness prevents crystal attacks", true);
      this.u = this.I("Pause On Kill", "Stop placing and breaking after a nearby opponent dies, so explosions spare their drops", false);
      this.cH = this.e("Kill Pause", "Seconds to stay paused after a kill", 10.0, 1.0, 60.0, 1.0);
      this.W = this.I("Debug", "Explain each decision in your own chat and the game log", false);
      this.m = new vq.r();
      this.T = "Waiting for a target";
      this.y = "";
      j = this;
      this.i.N(this.V::getValue);
      Iterator var2 = List.of(this.cn, this.G, this.A).iterator();

      while (true) {
         if (var2.hasNext()) {
            p var3 = (p)var2.next();
            if (var1) {
               break;
            }

            var3.N(this.J::getValue);
            if (!var1) {
               continue;
            }
         }

         var2 = List.of(this.B, this.X, this.U).iterator();
         break;
      }

      while (true) {
         if (var2.hasNext()) {
            var14 = var2;
            if (var1) {
               break;
            }

            p var9 = (p)var2.next();
            var9.N(this.Q::getValue);
            if (!var1) {
               continue;
            }
         }

         var14 = List.of(this.cr, this.I).iterator();
         break;
      }

      var2 = var14;

      while (true) {
         if (var2.hasNext()) {
            z var10 = (z)var2.next();
            var10.N(() -> {
               boolean var1x = v4.d;
               Boolean var10000x = this.Q.getValue();
               if (!var1x) {
                  if (!var10000x) {
                     return false;
                  }

                  var10000x = this.U.getValue();
               }

               boolean var2x = var10000x;
               return var1x ? var2x : var2x;
            });
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         this.r.N(this.l::getValue);
         break;
      }

      var2 = List.of(this.a, this.o, this.c).iterator();

      label69:
      while (true) {
         if (var2.hasNext()) {
            p var11 = (p)var2.next();
            var11.N(() -> this.p.b("Visible"));
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         var2 = List.of(this.O, this.M, this.n).iterator();

         label60: {
            while (var2.hasNext()) {
               var15 = var2;
               if (var1) {
                  break label60;
               }

               p var12 = (p)var2.next();
               var12.N(() -> {
                  boolean var1x = v4.d;
                  Object var10000x = this;
                  if (!var1x) {
                     if (!this.p.b("Visible")) {
                        return false;
                     }

                     var10000x = this.R.getValue();
                  }

                  boolean var2x = (Boolean)var10000x;
                  return var1x ? var2x : var2x;
               });
               if (var1) {
                  break;
               }
            }

            var15 = List.of(this.h, this.F).iterator();
         }

         var2 = var15;

         while (var2.hasNext()) {
            z var13 = (z)var2.next();
            if (var1) {
               break label69;
            }

            var13.N(this.R::getValue);
            if (var1) {
               break;
            }
         }

         this.cH.N(this.u::getValue);
         this.p.h(var1x -> {
            boolean var2x = v4.d;
            pm var3x = this.T();
            if (!var2x) {
               if (var3x != null) {
                  var3x.rotationChanged(this.m);
                  if (!var2x) {
                     return;
                  }
               }

               q7.y(this);
            }

            qe.i(qe.i.p);
         });
         this.Q.h(var1x -> {
            boolean var10000x = v4.d;
            pm var3x = this.T();
            boolean var2x = var10000x;
            if (!var1x) {
               pm var4x = var3x;
               if (!var2x) {
                  if (var3x == null) {
                     return;
                  }

                  var4x = var3x;
               }

               var4x.returnSlot(this.m, false);
            }
         });
         this.u.h(var1x -> {
            boolean var10000x = v4.d;
            pm var3x = this.T();
            boolean var2x = var10000x;
            if (!var1x) {
               pm var4x = var3x;
               if (!var2x) {
                  if (var3x == null) {
                     return;
                  }

                  var4x = var3x;
               }

               var4x.killPauseOff();
            }
         });
         break;
      }

      vq var8 = this;
      this.N = qm.D(this, var1x -> var8.addSetting(var1x), 1.5, 0.75, true);
      if (Module.Z) {
         v4.d = !var1;
      }
   }

   private z e(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   private com.larpclient.module.q I(String var1, String var2, boolean var3) {
      return this.addSetting(new com.larpclient.module.q(var1, var2, var3));
   }

   private z k(String var1, double var2) {
      return this.e(var1, "Random delay endpoint in milliseconds; reversed endpoints are ordered automatically", var2, 0.0, 500.0, 1.0);
   }

   public static long D(double var0, double var2, double var4) {
      long var6 = Math.round(Math.min(var0, var2));
      long var8 = Math.round(Math.max(var0, var2));
      return var6 + Math.min(var8 - var6, (long)(Math.clamp(var4, 0.0, 1.0) * (var8 - var6 + 1L)));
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
      vq var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      return var10000.T;
   }

   @Override
   public void onEnable() {
      boolean var1;
      String var2;
      String var3;
      String var10000;
      Object[] var10002;
      Object[] var10003;
      byte var10004;
      label57: {
         boolean var10001 = v4.d;
         this.L();
         this.N.onEnable();
         var1 = var10001;
         var10000 = b(-3963, 31036);
         var2 = "Enabled; rotation {} at speed {} up to {} degrees a second{}, target range {}, break range {}, min damage {}, max self {}, anti suicide {}, obsidian {}, auto switch {}, Kill Aura combo {}";
         var10002 = new Object[]{
            this.p.getValue(),
            this.a.getValue().intValue(),
            this.o.getValue().intValue(),
            this.R.getValue() ? " humanized" : "",
            this.E.getValue(),
            this.e.getValue(),
            this.v.getValue(),
            null,
            null,
            null,
            null,
            null
         };
         var10003 = var10002;
         var10004 = 7;
         var3 = this.q.getValue();
         if (!var1) {
            var10002[7] = var3;
            var10003 = var10002;
            var10004 = 8;
            if (!this.V.getValue()) {
               var3 = "off";
               break label57;
            }

            var3 = this.i.getValue();
         }

         var3 = "on, margin " + var3;
      }

      label51: {
         var10003[var10004] = var3;
         Object var4 = this.J;
         if (!var1) {
            if (!this.J.getValue()) {
               var3 = "off";
               break label51;
            }

            var4 = this.cn.getValue();
         }

         var3 = (Boolean)var4 ? "airborne targets" : "on";
      }

      label45: {
         var10002[9] = var3;
         Object var6 = this.Q;
         if (!var1) {
            if (!this.Q.getValue()) {
               var3 = "off";
               break label45;
            }

            var6 = this.U.getValue();
         }

         var3 = (Boolean)var6 ? "on with swap back" : "on";
      }

      label39: {
         var10002[10] = var3;
         Object var8 = this;
         if (!var1) {
            if (!this.l.getValue()) {
               var3 = "off";
               break label39;
            }

            var8 = this.r.getValue();
         }

         var3 = ((Double)var8).intValue() + " ms";
      }

      var10002[11] = var3;
      gw.C(var10000, var2, var10002);
   }

   @Override
   public void onDisable() {
      boolean var1 = v4.d;
      pm var2 = this.T();
      if (!var1) {
         if (var2 != null) {
            var2.returnSlot(this.m, true);
         }

         this.L();
         gw.C("AutoCrystal", "Disabled; actions cancelled, slot returned and waits cleared");
      }
   }

   private void L() {
      label15: {
         boolean var1 = v4.d;
         pm var2 = this.T();
         if (!var1) {
            if (var2 != null) {
               var2.reset(this.m);
               if (!var1) {
                  break label15;
               }
            }

            q7.y(this);
         }

         qe.i(qe.i.p);
      }

      this.N.clear();
      this.K = null;
      this.L = null;
      this.T = "Waiting for a target";
   }

   private boolean h() {

      boolean var1 = v4.d;
      vq var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.isInGame();
      if (!var1) {
         if (!var2) {
            return false;
         }

         var2 = q7.n();
      }

      if (!var1) {
         if (!var2) {
            return false;
         }

         var2 = mc.isWindowActive();
      }

      if (!var1) {
         if (!var2) {
            return false;
         }

         var2 = this.Q();
      }

      label86: {
         if (!var1) {
            if (!var2) {
               return false;
            }

            var3 = mc.player;
            if (var1) {
               break label86;
            }

            var2 = mc.player.isAlive();
         }

         if (!var2) {
            return false;
         }

         var3 = this.cf.getValue();
      }

      Boolean var4 = (Boolean)var3;
      if (!var1) {
         label65: {
            if (var4) {
               var5 = mc;
               if (var1) {
                  break label65;
               }

               if (mc.player.isUsingItem()) {
                  return false;
               }
            }

            var5 = this.k.getValue();
         }

         var4 = (Boolean)var5;
      }

      boolean var6 = var4;
      if (var1) {
         return var6;
      }

      if (!var6) {
         return true;
      }

      boolean var7 = this.I$Z();
      return var1 ? var7 : !var7;
   }

   private boolean Q() {
      boolean var1 = v4.d;
      boolean var10000 = this.p.b("Visible");
      if (!var1) {
         var10000 = var10000 ? qe.R(qe.i.p) : qe.E() == qe.i.K;
      }

      return var10000;
   }

   private boolean I$Z() {
      boolean var1 = v4.d;
      LocalPlayer var10000 = mc.player;
      Holder var10001 = MobEffects.WEAKNESS;
      if (!var1) {
         if (!mc.player.hasEffect(MobEffects.WEAKNESS)) {
            return false;
         }

         var10000 = mc.player;
         var10001 = Attributes.ATTACK_DAMAGE;
      }

      double var3;
      int var2 = (var3 = var10000.getAttributeValue(var10001) - 0.0) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
      return (boolean)(var1 ? (var2 != 0) : var2 <= 0);
   }

   public k7 V$k7() {
      boolean var10000 = v4.d;
      pm var2 = this.T();
      boolean var1 = var10000;
      pm var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.returnTurn();
   }

   public double H() {
      return Math.min(40.0, this.o.getValue() / 20.0);
   }

   public boolean K() {
      com.larpclient.module.vq var4 = null;
      boolean var1 = v4.d;
      boolean var10000 = this.isRuntimeActive();
      if (!var1) {
         if (var10000) {
            var10000 = this.p.b("Visible");
            if (var1) {
               return var10000;
            }

            label49:
            if (var10000) {
               label66: {
                  Object var3 = mc;
                  if (!var1) {
                     if (mc.player == null) {
                        break label49;
                     }

                     var4 = this;
                     if (var1) {
                        break label66;
                     }

                     var3 = this.cf.getValue();
                  }

                  if ((Boolean)var3) {
                     boolean var8 = mc.player.isUsingItem();
                     if (var1) {
                        return var8;
                     }

                     if (var8) {
                        break label49;
                     }
                  }

                  var4 = this;
               }

               pm var2 = var4.T();
               pm var5 = var2;
               if (!var1) {
                  if (var2 == null) {
                     return false;
                  }

                  var5 = var2;
               }

               var10000 = var5.holdsView(this.m, mc.player, mc.level);
               if (var1) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }

               return false;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public float f(float var1) {
      if (this.isRuntimeActive() && qe.E() == qe.i.p) {
         mc.player.setYHeadRot(mc.player.getYRot());
         return mc.player.getYRot();
      } else {
         return var1;
      }
   }

   public static void q(LivingEntity var0) {
      com.larpclient.module.vq var4 = null;
      vq var2 = j;
      boolean var1 = v4.d;
      Object var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      label42: {
         if (!var1) {
            if (!((vq)var10000).isRuntimeActive()) {
               return;
            }

            var4 = var2;
            if (var1) {
               break label42;
            }

            var10000 = var2.l.getValue();
         }

         if (!(Boolean)var10000) {
            return;
         }

         var4 = var2;
      }

      pm var3 = var4.T();
      pm var5 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var5 = var3;
      }

      var5.auraAttack(var2.m, var0);
   }

   public static void i(Player var0, Entity var1) {
      vq var3 = j;
      boolean var2 = v4.d;
      vq var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var10000 = var3;
      }

      if (var10000.isRuntimeActive()) {
         pm var5 = var0;
         if (!var2) {
            if (var0 != mc.player) {
               return;
            }

            var5 = var1;
         }

         if (!var2) {
            if (!(var5 instanceof LivingEntity)) {
               return;
            }

            var5 = var1;
         }

         if (!(var5 instanceof EndCrystal)) {
            pm var4 = var3.T();
            var5 = var4;
            if (!var2) {
               if (var4 == null) {
                  return;
               }

               var5 = var4;
            }

            var5.localAttack(var3.m, var0, var1);
            return;
         }
      }
   }

   public static boolean y() {
      boolean var0;
      vq var1;
      vq var4;
      label64: {
         var1 = j;
         var0 = v4.d;
         var4 = var1;
         if (!var0) {
            if (var1 == null) {
               return false;
            }

            var4 = var1;
         }

         boolean var3 = var4.isRuntimeActive();
         if (var0) {
            return var3;
         }

         if (var3) {
            var4 = var1;
            if (var0) {
               break label64;
            }

            if (var1.l.getValue()) {
               var4 = var1;
               break label64;
            }
         }

         return false;
      }

      pm var2 = var4.T();
      pm var5 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var5 = var2;
      }

      boolean var6 = var5.yieldsKillAura(var1.m);
      return var0 ? var6 : var6;
   }

   public static AABB x(BlockPos var0) {
      return EntityTypes.END_CRYSTAL.getDimensions().makeBoundingBox(Vec3.atBottomCenterOf(var0.above()));
   }

   public static List<Vec3> q(BlockPos var0, Vec3 var1) {
      ArrayList var3 = new ArrayList(15);
      Vec3 var4 = Vec3.atCenterOf(var0);
      Direction[] var5 = w;
      boolean var2 = v4.d;

      for (Direction var8 : var5) {
         int var9 = var8.getStepX();
         int var10 = var8.getStepY();
         int var11 = var8.getStepZ();
         double var10000 = (var1.x - var4.x - var9 * 0.5) * var9 + (var1.y - var4.y - var10 * 0.5) * var10 + (var1.z - var4.z - var11 * 0.5) * var11;

         while (!(var10000 <= 0.0) || var2) {
            for (double[] var15 : x) {
               double var16 = var15[0];
               var10000 = var15[1];
               if (var2) {
                  break;
               }

               double var18 = var10000;

               var3.add(switch (var8.getAxis()) {
                  case Y -> new Vec3(var0.getX() + var16, var0.getY() + (var10 > 0 ? 1 : 0), var0.getZ() + var18);
                  case X -> new Vec3(var0.getX() + (var9 > 0 ? 1 : 0), var0.getY() + var16, var0.getZ() + var18);
                  case Z -> new Vec3(var0.getX() + var16, var0.getY() + var18, var0.getZ() + (var11 > 0 ? 1 : 0));
                  default -> throw new MatchException(null, null);
               });
               if (var2) {
                  break;
               }
            }
            break;
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   @Override
   public void onTick() {
      java.lang.String var8 = null;
      boolean var1 = v4.d;
      vq var10000 = this;
      if (!var1) {
         this.N.select(null);
         if (!this.isInGame()) {
            this.L();
            return;
         }

         var10000 = this;
      }

      label69: {
         label73: {
            if (!var1) {
               if (var10000.K == mc.player) {
                  var10000 = this;
                  if (var1) {
                     break label69;
                  }

                  if (this.L == mc.level) {
                     break label73;
                  }
               }

               var10000 = this;
            }

            pm var2 = var10000.T();
            if (!var1) {
               if (var2 != null) {
                  var2.returnSlot(this.m, false);
               }

               this.L();
               this.K = mc.player;
            }

            this.L = mc.level;
         }

         var10000 = this;
      }

      label58: {
         pm var4 = var10000.R();
         pm var6 = var4;
         if (!var1) {
            if (var4 == null) {
               q7.y(this);
               qe.i(qe.i.p);
               this.T = "Waiting for the feature to load";
               if (!var1) {
                  break label58;
               }
            }

            var6 = var4;
         }

         var6.tick(this.m);
      }

      label51: {
         var10000 = this;
         if (!var1) {
            if (this.T.contains(":")) {
               var8 = this.T.substring(0, this.T.indexOf(58));
               break label51;
            }

            var10000 = this;
         }

         var8 = var10000.T;
      }

      String var3 = var8;
      String var9 = var3;
      if (!var1) {
         if (var3.equals(this.y)) {
            return;
         }

         this.y = var3;
         var9 = "AutoCrystal";
      }

      gw.a(var9, "Status: {}", this.T);
   }

   public void L(ClientboundEntityEventPacket var1) {
      boolean var2;
      vq var4;
      label49: {
         var2 = v4.d;
         Object var10000 = var1;
         if (!var2) {
            if (var1.getEventId() != 3) {
               return;
            }

            var4 = this;
            if (var2) {
               break label49;
            }

            var10000 = this.u.getValue();
         }

         if (!(Boolean)var10000) {
            return;
         }

         var4 = this;
      }

      if (!var2) {
         if (!var4.isRuntimeActive()) {
            return;
         }

         var4 = this;
      }

      if (!var2) {
         if (!var4.isInGame()) {
            return;
         }

         var4 = this;
      }

      pm var3 = var4.T();
      pm var5 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var5 = var3;
      }

      var5.entityEvent(this.m, var1);
   }

   public void A() {
      boolean var1 = v4.d;
      vq var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      pm var2 = var10000.T();
      pm var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.prepare(this.m);
   }

   private pm R() {
      boolean var1 = v4.d;
      if (!C) {
         vq var3 = this;
         if (!var1) {
            if (this.D == null) {
               this.D = new b_();
            }

            var3 = this;
         }

         return var3.D;
      } else {
         Object var10000 = b;
         if (!var1) {
            if (b == null) {
               return null;
            }

            var10000 = b.get();
         }

         return (pm)var10000;
      }
   }

   private pm T() {
      boolean var1 = v4.d;
      pm var2;
      if (C) {
         var2 = P;
         if (!var1) {
            if (P == null) {
               return null;
            }

            var2 = P.get();
         }

         var2 = var2;
      } else {
         var2 = this.R();
      }

      return var2;
   }

   public static void U(Supplier<pm> var0, Supplier<pm> var1) {
      if (!C) {
         throw new IllegalStateException("The streamed AutoCrystal host requires its bootstrap marker");
      }

      b = Objects.requireNonNull(var0);
      P = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class r implements pm.j {
      private static  String a;

      @Override
      public Module module() {
         return vq.this;
      }

      @Override
      public boolean ready() {
         return vq.this.h();
      }

      @Override
      public boolean weaknessBlocksAttack() {
         return vq.this.I$Z();
      }

      @Override
      public double targetRange() {
         return vq.this.E.getValue();
      }

      @Override
      public boolean players() {
         return vq.this.f.getValue();
      }

      @Override
      public boolean mobs() {
         return vq.this.H.getValue();
      }

      @Override
      public double minDamage() {
         return vq.this.v.getValue();
      }

      @Override
      public double maxSelf() {
         return vq.this.q.getValue();
      }

      @Override
      public boolean antiSuicide() {
         return vq.this.V.getValue();
      }

      @Override
      public double safetyMargin() {
         return vq.this.i.getValue();
      }

      @Override
      public double maxFriendDamage() {
         return vq.this.Y.getValue();
      }

      @Override
      public double breakRange() {
         return vq.this.e.getValue();
      }

      @Override
      public boolean placeObsidian() {
         return vq.this.J.getValue();
      }

      @Override
      public boolean airborneOnly() {
         return vq.this.cn.getValue();
      }

      @Override
      public double obsidianDelayMin() {
         return vq.this.G.getValue();
      }

      @Override
      public double obsidianDelayMax() {
         return vq.this.A.getValue();
      }

      @Override
      public double placeDelayMin() {
         return vq.this.cE.getValue();
      }

      @Override
      public double placeDelayMax() {
         return vq.this.t.getValue();
      }

      @Override
      public double breakDelayMin() {
         return vq.this.d.getValue();
      }

      @Override
      public double breakDelayMax() {
         return vq.this.s.getValue();
      }

      @Override
      public boolean autoSwitch() {
         return vq.this.Q.getValue();
      }

      @Override
      public double switchDelayMin() {
         return vq.this.B.getValue();
      }

      @Override
      public double switchDelayMax() {
         return vq.this.X.getValue();
      }

      @Override
      public boolean swapBack() {
         return vq.this.U.getValue();
      }

      @Override
      public double swapBackDelayMin() {
         return vq.this.cr.getValue();
      }

      @Override
      public double swapBackDelayMax() {
         return vq.this.I.getValue();
      }

      @Override
      public boolean withAura() {
         return vq.this.l.getValue();
      }

      @Override
      public double comboDuration() {
         return vq.this.r.getValue();
      }

      @Override
      public boolean visible() {
         return vq.this.p.b(a);
      }

      @Override
      public double rotationSpeed() {
         return vq.this.a.getValue();
      }

      @Override
      public double maxTurn() {
         return vq.this.o.getValue();
      }

      @Override
      public boolean gcdFix() {
         return vq.this.c.getValue();
      }

      @Override
      public boolean humanize() {
         return vq.this.R.getValue();
      }

      @Override
      public double jitter() {
         return vq.this.O.getValue();
      }

      @Override
      public double speedVariation() {
         return vq.this.M.getValue();
      }

      @Override
      public double reactionDelayMin() {
         return vq.this.h.getValue();
      }

      @Override
      public double reactionDelayMax() {
         return vq.this.F.getValue();
      }

      @Override
      public boolean randomAim() {
         return vq.this.n.getValue();
      }

      @Override
      public double killPause() {
         return vq.this.cH.getValue();
      }

      @Override
      public boolean debug() {
         return vq.this.W.getValue();
      }

      @Override
      public void highlight(BlockPos var1) {
         vq.this.N.select(var1);
      }

      @Override
      public void engage(LivingEntity var1) {
         qm.C(var1);
      }

      @Override
      public void status(String var1) {
         vq.this.T = var1;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
