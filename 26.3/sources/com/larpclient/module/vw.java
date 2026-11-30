package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.hy;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.qm;
import com.larpclient.loader.features.q2.bo;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public final class vw extends Module implements hy.v {
   private static final int v = 40;
   private static vw r;
   private final i u;
   private final z K;
   private final z n;
   private final z j;
   private final com.larpclient.module.q I;
   private final com.larpclient.module.q p;
   private final z Y;
   private final z o;
   private final com.larpclient.module.q q;
   private final z e;
   private final hy s;
   private static  boolean Q;
   private static Supplier<com.larpclient.loader.c> t;
   private static Supplier<com.larpclient.loader.c> h;
   private com.larpclient.loader.c B;
   private final vw.y d;
   private long O;
   private Object E;
   private Object L;
   private String i;
   private static  String[] a;
   private static  String[] b;

   public vw() {
      super("AutoCart", "Shoots your drawn Flame bow into a TNT cart right after it's placed", Category.COMBAT, -1);
      boolean var10000 = v4.d;
      this.u = this.addSetting(new i("Rotation", "Visible picks a rail spot by an opponent and turns the real view; Crosshair uses the block you aim at", "Visible", "Visible", "Crosshair"));
      this.K = this.D("Turn Speed", "Maximum visible turn in degrees per tick", 60.0, 5.0, 180.0, 5.0);
      this.n = this.D("Charge", "Bow draw ticks before release; 20 is full power", 20.0, 3.0, 20.0, 1.0);
      this.j = this.D("Range", "Rail and cart reach, capped by native block interaction distance", 4.5, 2.0, 6.0, 0.1);
      this.I = this.W("Players", "Target other survival players", true);
      this.p = this.W("Mobs", "Also target hostile mobs for combat or testing", false);
      this.Y = this.D("Target Range", "Search distance for opponents", 7.0, 2.0, 12.0, 0.5);
      this.o = this.D("Min Damage", "Minimum expected target damage in HP", 6.0, 0.0, 36.0, 0.5);
      boolean var1 = var10000;
      this.q = this.W("Anti Self", "Reject shots whose strongest possible blast is excessive or lethal for you", true);
      this.e = this.D("Max Self Damage", "Maximum self damage from the strongest possible blast, in HP", 10.0, 0.0, 36.0, 0.5);
      this.d = new vw.y();
      this.O = Long.MIN_VALUE;
      this.i = "Draw a Flame bow to arm";
      r = this;
      this.K.N(this::V);
      Iterator var2 = List.of(this.I, this.p, this.Y, this.o).iterator();

      while (true) {
         if (var2.hasNext()) {
            p var3 = (p)var2.next();
            var3.N(this::V);
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         this.e.N(this.q::getValue);
         this.u.h(var1x -> this.n("Rotation changed"));
         break;
      }

      vw var4 = this;
      this.s = qm.D(this, var1x -> var4.addSetting(var1x), -1.0, -1.0, false);
   }

   private z D(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   private com.larpclient.module.q W(String var1, String var2, boolean var3) {
      return this.addSetting(new com.larpclient.module.q(var1, var2, var3));
   }

   public List<p<?>> n() {
      return List.of(this.u, this.K);
   }

   public List<p<?>> M() {
      return List.of(this.n, this.j);
   }

   public List<p<?>> j() {
      return List.of(this.I, this.p, this.Y, this.o);
   }

   public List<p<?>> q() {
      return List.of(this.q, this.e);
   }

   @Override
   public hy placementPreview() {
      return this.s;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<com.larpclient.module.y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.M, com.larpclient.module.y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      vw var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      return var10000.i;
   }

   public static void J(Vec3 var0, float var1) {
      vw var3 = r;
      boolean var2 = v4.d;
      vw var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var10000 = var3;
      }

      com.larpclient.loader.c var4 = var10000.W();
      com.larpclient.loader.c var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.explosion(var0, var1);
   }

   @Override
   public void onTick() {
      boolean var1;
      vw var4;
      label39: {
         label38: {
            label42: {
               var1 = v4.d;
               Object var10000 = this.s;
               if (!var1) {
                  this.s.select(null, null);
                  if (!this.isInGame()) {
                     this.n("Waiting for a world");
                     return;
                  }

                  var4 = this;
                  if (var1) {
                     break label42;
                  }

                  var10000 = this.E;
               }

               if (var10000 == mc.player) {
                  var4 = this;
                  if (var1) {
                     break label39;
                  }

                  if (this.L == mc.level) {
                     break label38;
                  }
               }

               this.n("Draw a Flame bow to arm");
               this.E = mc.player;
               var4 = this;
            }

            var4.L = mc.level;
         }

         var4 = this;
      }

      com.larpclient.loader.c var2 = var4.r();
      if (!var1) {
         if (var2 == null) {
            this.n("Waiting for the feature to load");
            return;
         }

         var2.tick(this.d, mc.level.getGameTime());
      }
   }

   private com.larpclient.loader.c r() {
      boolean var1 = v4.d;
      if (!Q) {
         vw var3 = this;
         if (!var1) {
            if (this.B == null) {
               this.B = new bo();
            }

            var3 = this;
         }

         return var3.B;
      } else {
         Object var10000 = t;
         if (!var1) {
            if (t == null) {
               return null;
            }

            var10000 = t.get();
         }

         return (com.larpclient.loader.c)var10000;
      }
   }

   private com.larpclient.loader.c W() {
      boolean var1 = v4.d;
      com.larpclient.loader.c var2;
      if (Q) {
         var2 = h;
         if (!var1) {
            if (h == null) {
               return null;
            }

            var2 = h.get();
         }

         var2 = var2;
      } else {
         var2 = this.B;
      }

      return var2;
   }

   public static void o(Supplier<com.larpclient.loader.c> var0, Supplier<com.larpclient.loader.c> var1) {
      if (!Q) {
         throw new IllegalStateException("The streamed AutoCart host requires its bootstrap marker");
      }

      t = Objects.requireNonNull(var0);
      h = Objects.requireNonNull(var1);
   }

   private boolean V() {
      return this.u.b("Visible");
   }

   private void Q(String var1) {
      boolean var2;
      long var5;
      label42: {
         var2 = v4.d;
         Minecraft var10000 = mc;
         if (!var2) {
            if (mc.level == null) {
               var5 = 0L;
               break label42;
            }

            var10000 = mc;
         }

         var5 = var10000.level.getGameTime();
      }

      long var3 = var5;
      if (!var2) {
         label23:
         if (!var1.equals(this.i)) {
            vw var6 = this;
            if (!var2) {
               label29:
               if (this.O != Long.MIN_VALUE) {
                  var5 = var3;
                  vw var10001 = this;
                  if (!var2) {
                     if (var3 < this.O) {
                        break label29;
                     }

                     var5 = var3;
                     var10001 = this;
                  }

                  if (var5 - var10001.O < 40L) {
                     break label23;
                  }
               }

               gw.a("AutoCart", "{}", var1);
               var6 = this;
            }

            var6.O = var3;
         }

         this.i = var1;
      }
   }

   private void n(String var1) {
      label16: {
         boolean var10000 = v4.d;
         q7.y(this);
         this.s.clear();
         boolean var2 = var10000;
         com.larpclient.loader.c var3 = this.W();
         if (!var2) {
            if (var3 == null) {
               break label16;
            }

            var3.done(this.d, var1);
         }

         if (!var2) {
            return;
         }
      }

      this.i = var1;
   }

   @Override
   public void onEnable() {
      this.E = this.L = null;
      this.O = Long.MIN_VALUE;
      this.n("Draw a Flame bow to arm");
      this.s.onEnable();
      gw.C("AutoCart", "Insta-cart armed; rotation={}, charge={} ticks, range={}", this.u.getValue(), this.n.getValue().intValue(), this.j.getValue());
   }

   @Override
   public void onDisable() {
      this.n("Draw a Flame bow to arm");
      this.E = this.L = null;
      gw.C("AutoCart", "Insta-cart disarmed; aim, pending release and detonation wait cleared");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class y implements com.larpclient.loader.c.l {
      @Override
      public Module module() {
         return vw.this;
      }

      @Override
      public boolean running() {
         return vw.this.isRuntimeActive();
      }

      @Override
      public boolean paused() {
         boolean var1 = v4.d;
         boolean var10000 = q7.n();
         if (!var1) {
            if (var10000) {
               var10000 = vw.mc.isWindowActive();
               if (var1) {
                  return var10000;
               }

               if (var10000 && qe.E() == qe.i.K) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      }

      @Override
      public boolean visible() {
         return vw.this.V();
      }

      @Override
      public double turnSpeed() {
         return vw.this.K.getValue();
      }

      @Override
      public int charge() {
         return vw.this.n.getValue().intValue();
      }

      @Override
      public double range() {
         return vw.this.j.getValue();
      }

      @Override
      public boolean players() {
         return vw.this.I.getValue();
      }

      @Override
      public boolean mobs() {
         return vw.this.p.getValue();
      }

      @Override
      public double targetRange() {
         return vw.this.Y.getValue();
      }

      @Override
      public double minDamage() {
         return vw.this.o.getValue();
      }

      @Override
      public boolean antiSelf() {
         return vw.this.q.getValue();
      }

      @Override
      public double maxSelf() {
         return vw.this.e.getValue();
      }

      @Override
      public void highlight(BlockPos var1) {
         vw.this.s.select(var1, null);
      }

      @Override
      public void status(String var1) {
         vw.this.i = var1;
      }

      @Override
      public void report(String var1) {
         vw.this.Q(var1);
      }
   }
}
