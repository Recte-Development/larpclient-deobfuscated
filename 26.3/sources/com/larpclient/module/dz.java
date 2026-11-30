package com.larpclient.module;

import com.larpclient.g6;
import com.larpclient.gb;
import com.larpclient.gv;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.k1;
import com.larpclient.pk;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.q_;
import com.larpclient.qe;
import com.larpclient.rm;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.gizmos.TextGizmo.Style;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class dz extends Module {
   public static final String c = "Drop Only";
   public static final String F3 = "Fill Shulkers";
   private static final int FO = -13180806;
   private static final int K = -11702;
   private static final int p = -2061766;
   private static final int L = -1876386;
   private static final int A = -854792;
   private static final int M = -1017711;
   private static final double m = 24.0;
   private static final double e = 10.0;
   private static final int F = 32;
   private static final long P = 450000000L;
   private static final long a = 2000000000L;
   private static final long G = 400000000L;
   private static final double Fu = 0.012;
   private static dz Y;
   private final i FG = this.addSetting(new i(b(-5746, 19807), b(-5669, 18568), b(-5670, 32499), b(-5668, -8489), b(-5741, 22483)));
   private final vp W = this.addSetting(new vp(b(-5655, -8547), b(-5689, -12639), "")).z(b(-5683, 19418));
   private final h O = this.addSetting(new h(b(-5679, 25837), b(-5693, 4732), -1));
   private final z I = this.addSetting(new z(b(-5647, 20270), b(-5658, -3096), 4.0, 2.0, 20.0, 1.0));
   private final com.larpclient.module.q j = this.addSetting(new com.larpclient.module.q(b(-5735, -30737), b(-5635, -24272), true));
   private final com.larpclient.module.q l;
   private final z t;
   private final com.larpclient.module.q z;
   private final i k;
   private final z J;
   private final List<BlockPos> f;
   private final Set<BlockPos> D;
   private final Map<BlockPos, Integer> Fp;
   private final Set<BlockPos> h;
   private final Map<BlockPos, Object> i;
   private Level S;
   private boolean v;
   private boolean U;
   private Boolean r;
   private BlockPos s;
   private int q;
   private long x;
   private final Map<BlockPos, dz.e> V;
   private boolean X;
   private boolean Fm;
   private boolean Fs;
   private boolean y;
   private boolean F0;
   private boolean H;
   private BlockPos C;
   private BlockPos n;
   private BlockPos T;
   private long g;
   private final List<double[]> B;
   private final List<Integer> u;
   private long E;
   private static  boolean N;
   private static Supplier<com.larpclient.loader.t> o;
   private static Supplier<com.larpclient.loader.t> R;
   private com.larpclient.loader.t Ft;
   private com.larpclient.loader.t Fr;
   private boolean b;
   private boolean d;
   private String Q;
   private final com.larpclient.loader.t.w w;
   private static  Direction[][] FL;
   private static  String[] cb;
   private static  String[] db;

   public dz() {
      super(b(-5688, 9242), b(-5637, -936), Category.PLAYER, -1);
      int var10000 = vf.L;
      this.l = this.addSetting(new com.larpclient.module.q(b(-5662, -21480), b(-5677, -15414), true));
      this.t = this.addSetting(new z(b(-5649, -9156), b(-5684, -25792), 2.0, 1.0, 20.0, 1.0));
      this.z = this.addSetting(new com.larpclient.module.q(b(-5736, 19353), b(-5729, 17529), false));
      this.k = this.addSetting(
         new i(
            b(-5671, 18847),
            b(-5654, 7786),
            b(-5744, 1605),
            b(-5685, -18145),
            b(-5737, 4414),
            b(-5672, -29446),
            b(-5676, -17104),
            b(-5694, 7888),
            b(-5692, -10372),
            b(-5651, -20050)
         )
      );
      this.J = this.addSetting(new z(b(-5682, -22999), b(-5652, -26190), 0.85, 0.2, 1.0, 0.05));
      this.f = new ArrayList<>();
      this.D = new HashSet<>();
      this.Fp = new HashMap<>();
      this.h = new HashSet<>();
      int var1 = var10000;
      this.i = new HashMap<>();
      this.V = new HashMap<>();
      this.B = new ArrayList<>();
      this.u = new ArrayList<>();
      this.E = Long.MIN_VALUE;
      this.Q = b(-5733, 28879);
      this.w = new com.larpclient.loader.t.w() {
         @Override
         public Module module() {
            return dz.this;
         }

         @Override
         public boolean inGame() {
            return dz.this.isInGame();
         }

         @Override
         public boolean fill() {
            return dz.this.M();
         }

         @Override
         public String mode() {
            return dz.this.FG.getValue();
         }

         @Override
         public String item() {
            return dz.this.W.getValue();
         }

         @Override
         public int clickDelay() {
            return dz.this.I.getValue().intValue();
         }

         @Override
         public int fillDelay() {
            return dz.this.t.getValue().intValue();
         }

         @Override
         public boolean stopWhenHurt() {
            return dz.this.j.getValue();
         }

         @Override
         public boolean afk() {
            return dz.this.z.getValue();
         }

         @Override
         public List<BlockPos> shulkers() {
            return dz.this.L();
         }

         @Override
         public Set<BlockPos> full() {
            return dz.this.D;
         }

         @Override
         public Map<BlockPos, Integer> room() {
            return dz.this.Fp;
         }

         @Override
         public Set<BlockPos> unavailable() {
            return dz.this.h;
         }

         @Override
         public Map<BlockPos, Object> scannedBoxes() {
            return dz.this.i;
         }

         @Override
         public boolean resumable() {
            return dz.this.d;
         }

         @Override
         public void resumable(boolean var1) {
            dz.this.d = var1;
         }

         @Override
         public void status(String var1) {
            dz.this.Q = var1;
         }

         @Override
         public void say(String var1) {
            dz.this.l(var1);
         }

         @Override
         public void sayAlways(String var1) {
            dz.this.Z(var1);
         }
      };
      Y = this;
      this.t.N(this::M);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1x -> this.i());
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1x -> this.s());
      if (var1 != 0) {
         Module.Z = !Module.Z;
      }
   }

   public List<p<?>> G() {
      return List.of(this.FG, this.W);
   }

   public List<p<?>> X() {
      return List.of(this.O, this.t, this.k, this.J);
   }

   public List<p<?>> K() {
      return List.of(this.I, this.z, this.j, this.l);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.U);
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public String getStatus() {
      int var1 = vf.L;
      dz var10000 = this;
      if (var1 == 0) {
         if (this.isRuntimeActive()) {
            return this.Q;
         }

         var10000 = this;
      }

      return var10000.d ? b(-5739, 21582) : b(-5733, 28879);
   }

   private boolean M() {
      return this.FG.b(b(-5741, 22483));
   }

   public String E() {
      int var1;
      String var6;
      label35: {
         int var10000 = vf.L;
         String var2 = gv.L(this.W.getValue());
         var1 = var10000;
         var6 = var2;
         if (var1 == 0) {
            if (var2.isEmpty()) {
               var6 = b(-5634, -10626);
               break label35;
            }

            var6 = var2;
         }

         var6 = "Item: " + var6;
      }

      String var3 = var6;
      int var4 = this.L().size();
      String var10002 = var4 == 1 ? b(-5638, 1186) : b(-5731, 24405);
      int var10003 = var4;
      if (var1 == 0) {
         if (var4 == 0) {
            return var3 + ". " + var4 + var10002 + " selected" + "" + (this.d ? b(-5661, 19518) : ".");
         }

         var10003 = this.Fp.size();
      }

      return var3
         + ". "
         + var4
         + var10002
         + " selected"
         + ", "
         + var10003
         + " scanned, "
         + this.D.size()
         + " full, "
         + this.h.size()
         + " unavailable"
         + (this.d ? b(-5661, 19518) : ".");
   }

   public void O() {
      int var1 = vf.L;
      dz var10000 = this;
      if (var1 == 0) {
         if (!this.isInGame()) {
            throw new IllegalArgumentException(b(-5695, 26526));
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.isRuntimeActive()) {
            throw new IllegalArgumentException(b(-5745, 21439));
         }

         mc.gui.setScreen(null);
         var10000 = this;
      }

      var10000.x();
   }

   public void g() {
      int var1 = vf.L;
      boolean var10000 = this.isInGame();
      if (var1 == 0) {
         if (!var10000) {
            throw new IllegalArgumentException(b(-5680, 13121));
         }

         var10000 = mc.player.getMainHandItem().isEmpty();
      }

      if (!var10000) {
         this.W.I(N(mc.player.getMainHandItem()));
         rm.L();
      } else {
         throw new IllegalArgumentException(b(-5680, 13121));
      }
   }

   public void r() {
      int var1 = vf.L;
      dz var10000 = this;
      if (var1 == 0) {
         if (this.isRuntimeActive()) {
            throw new IllegalArgumentException(b(-5745, 21439));
         }

         this.B();
         this.f.clear();
         var10000 = this;
      }

      var10000.n = null;
   }

   public void B() {
      int var1 = vf.L;
      dz var10000 = this;
      if (var1 == 0) {
         if (this.isRuntimeActive()) {
            throw new IllegalArgumentException(b(-5675, -8348));
         }

         var10000 = this;
      }

      label26: {
         label25: {
            com.larpclient.loader.t var2 = var10000.k();
            if (var1 == 0) {
               if (var2 == null) {
                  break label25;
               }

               var2.reset();
            }

            if (var1 == 0) {
               break label26;
            }
         }

         if (N) {
            this.Fr = null;
         }
      }

      this.Q = b(-5657, -20278);
      this.Fp.clear();
      this.D.clear();
      this.h.clear();
      this.i.clear();
      this.d = false;
   }

   public void j() {
      int var1 = vf.L;
      dz var10000 = this;
      if (var1 == 0) {
         if (this.isRuntimeActive()) {
            throw new IllegalArgumentException(b(-5678, 22262));
         }

         this.Fp.clear();
         this.D.clear();
         this.h.clear();
         var10000 = this;
      }

      var10000.i.clear();
   }

   private List<BlockPos> L() {
      int var10000 = vf.L;
      Minecraft var2 = getMc();
      int var1 = var10000;
      Minecraft var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return List.of();
         }

         var3 = var2;
      }

      return var3.level == this.S ? this.f : List.of();
   }

   @Override
   public void onEnable() {
      boolean var2;
      dz var3;
      label31: {
         label30: {
            int var1 = vf.L;
            var2 = this.isInGame() && mc.player.connection != null;
            boolean var10000 = var2;
            if (var1 == 0) {
               if (!var2) {
                  break label30;
               }

               var3 = this;
               if (var1 != 0) {
                  break label31;
               }

               var10000 = this.X;
            }

            if (var10000) {
               this.Z();
            }
         }

         var3 = this;
      }

      if (var3.p() == null && var2) {
         this.Q = b(-5640, -29276);
         gw.C(b(-5673, -15534), b(-5663, -18570));
      }
   }

   @Override
   public void onDisable() {
      int var1 = vf.L;
      com.larpclient.loader.t var2 = this.k();
      if (var1 == 0) {
         if (var2 != null) {
            var2.disable();
         }

         this.b = false;
      }
   }

   @Override
   public void onTick() {
      int var10000 = vf.L;
      com.larpclient.loader.t var2 = this.p();
      int var1 = var10000;
      if (var2 != null) {
         if (this.isRuntimeActive()) {
            var2.tick();
         }
      } else {
         dz var3 = this;
         if (var1 == 0) {
            if (!this.isInGame()) {
               return;
            }

            var3 = this;
         }

         var3.Q = b(-5740, 21812);
      }
   }

   private com.larpclient.loader.t p() {
      int var1;
      com.larpclient.loader.t var2;
      com.larpclient.loader.t var5;
      label72: {
         label71: {
            var1 = vf.L;
            if (N) {
               label68: {
                  var5 = o;
                  if (var1 == 0) {
                     if (o == null) {
                        var5 = null;
                        break label68;
                     }

                     var5 = o.get();
                  }

                  var5 = var5;
               }

               var2 = var5;
               var5 = var2;
               if (var1 != 0) {
                  break label72;
               }

               if (var2 == null) {
                  break label71;
               }

               var5 = var2;
               if (var1 != 0) {
                  break label72;
               }

               if (var2 == this.Fr) {
                  break label71;
               }

               com.larpclient.loader.t var7;
               label61: {
                  com.larpclient.loader.t var3 = this.Fr;
                  this.Fr = var2;
                  this.b = false;
                  var7 = var3;
                  if (var1 == 0) {
                     if (var3 == null) {
                        var7 = null;
                        break label61;
                     }

                     var7 = var3;
                  }

                  var7 = (com.larpclient.loader.t)var7.progress();
               }

               var2.attach(this.w, var7);
               if (var1 == 0) {
                  break label71;
               }
            }

            var2 = this.H();
         }

         var5 = var2;
      }

      if (var1 == 0) {
         label42:
         if (var5 != null) {
            dz var6 = this;
            if (var1 == 0) {
               if (this.b) {
                  break label42;
               }

               var6 = this;
            }

            if (var1 == 0) {
               if (!var6.isRuntimeActive()) {
                  break label42;
               }

               var6 = this;
            }

            var6.b = true;
            var2.enable();
         }

         var5 = var2;
      }

      return var5;
   }

   private com.larpclient.loader.t H() {
      int var1 = vf.L;
      dz var10000 = this;
      if (var1 == 0) {
         if (this.Ft == null) {
            this.Ft = new com.larpclient.loader.features.q3.t();
            this.Fr = this.Ft;
            this.b = false;
            this.Ft.attach(this.w, null);
         }

         var10000 = this;
      }

      return var10000.Ft;
   }

   private com.larpclient.loader.t k() {
      int var1;
      com.larpclient.loader.t var3;
      var1 = vf.L;
      label36:
      if (N) {
         var3 = R;
         if (var1 == 0) {
            if (R == null) {
               var3 = null;
               break label36;
            }

            var3 = R.get();
         }

         var3 = var3;
      } else {
         var3 = this.Ft;
      }

      com.larpclient.loader.t var2 = var3;
      var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1 != 0) {
         return var3;
      } else {
         return var3 == this.Fr ? var2 : null;
      }
   }

   public static void U(Supplier<com.larpclient.loader.t> var0, Supplier<com.larpclient.loader.t> var1) {
      if (!N) {
         throw new IllegalStateException(b(-5646, 5094));
      }

      o = Objects.requireNonNull(var0);
      R = Objects.requireNonNull(var1);
   }

   public static void H(int var0) {
      dz var2 = Y;
      int var1 = vf.L;
      dz var10000 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      com.larpclient.loader.t var3 = var10000.k();
      com.larpclient.loader.t var4 = var3;
      if (var1 == 0) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.ordersMenuContent(var0);
   }

   public static Input f() {
      net.minecraft.world.entity.player.Input var6 = null;
      dz var1 = Y;
      int var0 = vf.L;
      dz var10000 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var10000.isRuntimeActive() && getMc().gui.screen() == null) {
         boolean var4 = qe.q();
         if (var0 == 0) {
            if (var4) {
               return null;
            }

            var4 = h_.D();
         }

         label57: {
            if (var0 == 0) {
               if (!var4) {
                  break label57;
               }

               var4 = h_.P(h_.d.x);
            }

            if (!var4) {
               return null;
            }
         }

         label40: {
            com.larpclient.loader.t var2 = var1.k();
            com.larpclient.loader.t var5 = var2;
            if (var0 == 0) {
               if (var2 == null) {
                  var6 = null;
                  break label40;
               }

               var5 = var2;
            }

            var6 = var5.walkKeys();
         }

         Input var3 = var6;
         Input var7 = var3;
         if (var0 == 0) {
            if (var3 == null) {
               return D() ? new Input(false, false, false, false, false, false, false) : null;
            }

            var7 = var3;
         }

         return var7;
      } else {
         return null;
      }
   }

   public static boolean D() {
      dz var1 = Y;
      int var0 = vf.L;
      dz var10000 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (var0 == 0) {
         if (!var10000.isRuntimeActive()) {
            return false;
         }

         var10000 = var1;
      }

      com.larpclient.loader.t var2 = var10000.k();
      Object var3 = var2;
      if (var0 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      if (var0 == 0) {
         if (!((com.larpclient.loader.t)var3).running()) {
            return false;
         }

         var3 = var1.z.getValue();
      }

      boolean var4 = (Boolean)var3;
      return var0 != 0 ? var4 : var4;
   }

   private void i() {
      dz var4 = null;
      int var10000 = vf.L;
      Minecraft var2 = getMc();
      int var1 = var10000;
      Minecraft var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      if (var3.getWindow() != null) {
         var4 = this;
         label56:
         if (var1 == 0) {
            if (this.S != null && var2.level != this.S) {
               var4 = this;
               if (var1 != 0) {
                  break label56;
               }

               if (!this.isRuntimeActive()) {
                  this.X = false;
                  this.C = null;
                  this.B();
                  this.f.clear();
                  this.V.clear();
                  this.n = null;
                  this.S = null;
               }
            }

            var4 = this;
         }

         if (var1 == 0) {
            if (!var4.X) {
               return;
            }

            var4 = this;
         }

         if (var1 == 0) {
            if (var4.isInGame() && var2.level == this.S) {
               dz var5 = this;
               if (var1 == 0) {
                  if (!this.isRuntimeActive() && var2.gui.screen() == null) {
                     if (System.nanoTime() - this.g > 2000000000L) {
                        this.c();
                     }

                     return;
                  }

                  var5 = this;
               }

               var5.Z();
               return;
            }

            this.X = false;
            var4 = this;
         }

         var4.C = null;
      }
   }

   private void L$V() {
      int var1 = vf.L;
      dz var10000 = this;
      if (var1 == 0) {
         if (this.S == mc.level) {
            return;
         }

         this.B();
         this.f.clear();
         this.V.clear();
         this.n = null;
         var10000 = this;
      }

      var10000.S = mc.level;
   }

   private void x() {
      int var10000 = vf.L;
      this.L$V();
      int var1 = var10000;
      this.X = true;
      this.n = this.T = this.C = null;
      if (var1 == 0) {
         this.Fm = this.Fs = this.y = this.F0 = this.H = false;
         if (mc.gameMode != null) {
            mc.gameMode.stopDestroyBlock();
         }

         this.c();
         gw.a(b(-5673, -15534), b(-5633, -27998), this.f.size());
      }
   }

   private void Z() {
      this.X = false;
      this.C = this.T = null;
      this.y = this.F0 = this.H = false;
      this.r("Shulker selection saved. " + this.f.size() + " selected.");
      gw.C(b(-5673, -15534), b(-5639, 27716), this.f.size());
   }

   private void c() {
      String var3;
      int var10001;
      label14: {
         int var10000 = vf.L;
         int var2 = this.O.getValue();
         int var1 = var10000;
         var10001 = this.f.size();
         int var10002 = var2;
         if (var1 == 0) {
            if (!q_.l(var2)) {
               var3 = b(-5681, -22255);
               break label14;
            }

            var10002 = var2;
         }

         var3 = q_.R(var10002) + " or Esc";
      }

      this.r(var10001 + " selected. Right-click adds, left-click removes, hold to sweep, sneak-click for an area. " + var3 + " to finish.");
   }

   public static boolean a() {
      dz var1 = Y;
      int var0 = vf.L;
      dz var10000 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      return var0 != 0 ? var10000.X : var10000.X;
   }

   private void C() {
      dz var14 = null;
      dz var15 = null;
      dz var7 = null;
      int var1;
      boolean var8;
      label196: {
         label199: {
            label200: {
               var1 = vf.L;
               dz var10000 = this;
               if (var1 == 0) {
                  if (!this.isInGame()) {
                     this.C = null;
                     this.v = false;
                     return;
                  }

                  var7 = this;
                  if (var1 != 0) {
                     break label200;
                  }

                  this.o();
                  var10000 = this;
               }

               if (!var10000.v) {
                  break label199;
               }

               var7 = this;
            }

            var8 = var7.U;
            if (var1 != 0) {
               break label196;
            }

            if (!var7.U) {
               var8 = true;
               break label196;
            }
         }

         var8 = false;
      }

      label180: {
         boolean var2;
         label179: {
            var2 = var8;
            var8 = this.X;
            if (var1 == 0) {
               if (this.X) {
                  break label179;
               }

               var8 = var2;
            }

            if (!var8) {
               break label180;
            }
         }

         if (mc.gui.screen() == null) {
            this.C = this.w();
            var8 = var2;
            if (var1 == 0) {
               if (var2) {
                  this.h(this.C);
                  return;
               }

               var8 = pk.M(mc.options.keyUse);
            }

            boolean var3 = var8;
            boolean var4 = pk.M(mc.options.keyAttack);
            var8 = var3;
            if (var1 == 0) {
               if (!var3) {
                  this.Fm = true;
               }

               var8 = var4;
            }

            if (var1 == 0) {
               if (!var8) {
                  this.Fs = true;
               }

               var8 = var3;
            }

            label166: {
               label203: {
                  if (var1 == 0) {
                     if (!var8) {
                        break label203;
                     }

                     var8 = this.Fm;
                  }

                  if (var1 != 0) {
                     break label166;
                  }

                  if (var8) {
                     var8 = true;
                     break label166;
                  }
               }

               var8 = false;
            }

            boolean var5;
            label155: {
               label204: {
                  var5 = var8;
                  var8 = var4;
                  if (var1 == 0) {
                     if (!var4) {
                        break label204;
                     }

                     var8 = this.Fs;
                  }

                  if (var1 == 0) {
                     if (!var8) {
                        break label204;
                     }

                     var8 = var5;
                  }

                  if (var1 != 0) {
                     break label155;
                  }

                  if (!var8) {
                     var8 = true;
                     break label155;
                  }
               }

               var8 = false;
            }

            boolean var6;
            label139: {
               label205: {
                  label137: {
                     label136: {
                        label135: {
                           label206: {
                              var6 = var8;
                              var8 = var5;
                              if (var1 == 0) {
                                 if (var5) {
                                    var14 = this;
                                    if (var1 != 0) {
                                       break label135;
                                    }

                                    if (!this.y) {
                                       break label206;
                                    }
                                 }

                                 var8 = var6;
                              }

                              if (var1 != 0) {
                                 break label137;
                              }

                              if (!var8) {
                                 break label136;
                              }

                              var8 = this.F0;
                              if (var1 != 0) {
                                 break label137;
                              }

                              if (this.F0) {
                                 break label136;
                              }
                           }

                           var14 = this;
                        }

                        var14.S(var5);
                        if (var1 == 0) {
                           break label205;
                        }
                     }

                     var8 = var5;
                  }

                  label113:
                  if (var1 == 0) {
                     if (!var8) {
                        var8 = var6;
                        if (var1 != 0) {
                           break label113;
                        }

                        if (!var6) {
                           break label205;
                        }
                     }

                     var15 = this;
                     if (var1 != 0) {
                        break label139;
                     }

                     var8 = this.H;
                  }

                  if (!var8) {
                     var15 = this;
                     if (var1 != 0) {
                        break label139;
                     }

                     if (this.C != null) {
                        var15 = this;
                        if (var1 != 0) {
                           break label139;
                        }

                        if (!this.C.equals(this.T)) {
                           dz var16 = this;
                           dz var10001 = this;
                           if (var1 == 0) {
                              if (this.t(this.C, var5)) {
                                 this.C(var5, 1);
                              }

                              var16 = this;
                              var10001 = this;
                           }

                           var16.T = var10001.n = this.C;
                        }
                     }
                  }
               }

               this.y = var5;
               var15 = this;
            }

            var15.F0 = var6;
            return;
         }
      }

      this.C = null;
   }

   private BlockPos w() {
      int var10000 = vf.L;
      HitResult var2 = mc.player.pick(24.0, mc.getDeltaTracker().getGameTimeDeltaPartialTick(false), false);
      int var1 = var10000;
      HitResult var4 = var2;
      if (var1 == 0) {
         if (!(var2 instanceof BlockHitResult)) {
            return null;
         }

         var4 = var2;
      }

      BlockHitResult var3 = (BlockHitResult)var4;
      return var2.getType() == Type.BLOCK && this.U(var3.getBlockPos()) ? var3.getBlockPos().immutable() : null;
   }

   private void o() {
      boolean var6 = false;
      dz var8 = null;
      int var1;
      int var5;
      label86: {
         var5 = vf.L;
         int var2 = this.O.getValue();
         var1 = var5;
         label85:
         if (q_.l(var2)) {
            Minecraft var4 = mc;
            if (var1 == 0) {
               if (mc.gui.screen() != null) {
                  break label85;
               }

               var4 = mc;
            }

            if (var1 == 0) {
               if (!var4.isWindowActive()) {
                  break label85;
               }

               var4 = mc;
            }

            var5 = (q_.i(var4.getWindow().handle(), var2) ? 1 : 0);
            if (var1 != 0) {
               break label86;
            }

            if (var5 != 0) {
               var5 = 1;
               break label86;
            }
         }

         var5 = 0;
      }

      boolean var3;
      label69: {
         label90: {
            var3 = (var5 != 0);
            var6 = var3;
            label67:
            if (var1 == 0) {
               if (var3) {
                  var6 = this.v;
                  if (var1 != 0) {
                     break label67;
                  }

                  if (!this.v) {
                     dz var7 = this;
                     if (var1 == 0) {
                        this.U = this.isRuntimeActive();
                        if (this.U) {
                           var8 = this;
                           if (var1 != 0) {
                              break label69;
                           }

                           if (this.w() == null) {
                              break label90;
                           }

                           this.r(b(-5730, -397));
                           if (var1 == 0) {
                              break label90;
                           }
                        }

                        this.L$V();
                        this.r = null;
                        this.s = null;
                        this.q = 0;
                        var7 = this;
                     }

                     var7.x = System.nanoTime();
                     if (var1 == 0) {
                        break label90;
                     }
                  }
               }

               var6 = var3;
            }

            if (var1 == 0) {
               if (var6) {
                  break label90;
               }

               var8 = this;
               if (var1 != 0) {
                  break label69;
               }

               var6 = this.v;
            }

            if (var6) {
               var8 = this;
               if (var1 != 0) {
                  break label69;
               }

               if (!this.U) {
                  this.U(System.nanoTime());
               }
            }
         }

         var8 = this;
      }

      var8.v = var3;
   }

   private void U(long var1) {
      int var3 = vf.L;
      dz var10000 = this;
      if (var3 == 0) {
         if (this.r != null) {
            gw.C(b(-5673, -15534), b(-5691, -30611), this.r ? b(-5743, 18755) : b(-5696, -25628), this.q, this.f.size());
            if (var3 == 0) {
               return;
            }
         }

         var10000 = this;
      }

      byte var4 = (byte)(var10000.X ? 1 : 0);
      if (var3 == 0) {
         if (var10000.X == false) {
            return;
         }

         long var5;
         var4 = (byte)((var5 = var1 - this.x - 400000000L) == 0L ? 0 : (var5 < 0L ? -1 : 1));
      }

      if (var4 < 0) {
         this.Z();
      }
   }

   private void h(BlockPos var1) {
      dz var3 = null;
      int var2 = vf.L;
      BlockPos var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var10000.equals(this.s)) {
         label43: {
            var3 = this;
            BlockPos var10001 = var1;
            if (var2 == 0) {
               this.s = var1;
               if (this.r == null) {
                  boolean var4 = this.f.contains(var1);
                  if (var2 == 0) {
                     var4 = !var4;
                  }

                  this.r = var4;
               }

               var3 = this;
               if (var2 != 0) {
                  break label43;
               }

               var10001 = var1;
            }

            if (!var3.t(var10001, this.r)) {
               return;
            }

            this.n = var1;
            var3 = this;
         }

         var3.C(this.r, ++this.q);
      }
   }

   private void S(boolean var1) {
      dz var9 = null;
      int var10000 = vf.L;
      this.T = null;
      int var2 = var10000;
      dz var7 = this;
      if (var2 == 0) {
         this.H = false;
         if (this.C != null) {
            label79: {
               label85: {
                  label86: {
                     byte var8 = (byte)(pk.M(mc.options.keyShift) ? 1 : 0);
                     if (var2 == 0) {
                        label74: {
                           if (var8 != 0) {
                              var9 = this;
                              if (var2 != 0) {
                                 break label74;
                              }

                              if (this.n != null) {
                                 var9 = this;
                                 if (var2 != 0) {
                                    break label74;
                                 }

                                 if (!this.n.equals(this.C)) {
                                    this.H = true;
                                    List var3 = gv.r(Y(this.n), Y(this.C));
                                    var8 = (byte)(var3.isEmpty() ? 1 : 0);
                                    if (var2 == 0) {
                                       if (var8 != 0) {
                                          this.r(b(-5742, 29029));
                                          return;
                                       }

                                       var8 = 0;
                                    }

                                    int var4 = var8;

                                    label66: {
                                       for (gv.d var6 : var3) {
                                          if (var2 != 0) {
                                             break label66;
                                          }

                                          if (this.t(new BlockPos(var6.x(), var6.y(), var6.z()), var1)) {
                                             var4++;
                                          }

                                          if (var2 != 0) {
                                             break;
                                          }
                                       }

                                       this.C(var1, var4);
                                    }

                                    if (var2 == 0) {
                                       break label79;
                                    }
                                 }
                              }
                           }

                           var9 = this;
                        }

                        if (var2 != 0) {
                           break label86;
                        }

                        var8 = (byte)((byte)(var9.t(this.C, var1) ? 1 : 0) ? 1 : 0);
                     }

                     if (var8 != 0) {
                        this.C(var1, 1);
                        if (var2 == 0) {
                           break label85;
                        }
                     }

                     var9 = this;
                  }

                  var9.r((var1 ? b(-5665, 4715) : b(-5674, 22846)) + this.f.size() + " selected.");
               }

               this.T = this.C;
            }

            this.n = this.C;
            return;
         }

         var7 = this;
      }

      var7.r(b(-5648, 5011));
   }

   private boolean t(BlockPos var1, boolean var2) {
      int var3;
      boolean var10000;
      label48: {
         label53: {
            var3 = vf.L;
            var10000 = var2;
            if (var3 == 0) {
               if (var2) {
                  var10000 = this.f.contains(var1);
                  if (var3 != 0) {
                     return var10000;
                  }

                  if (var10000) {
                     return false;
                  }

                  var10000 = this.U(var1);
                  if (var3 != 0) {
                     break label48;
                  }

                  if (!var10000) {
                     return false;
                  }
                  break label53;
               }

               var10000 = this.f.remove(var1);
            }

            if (var3 != 0) {
               break label48;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = var2;
      }

      label28: {
         if (var3 == 0) {
            if (var10000) {
               this.f.add(var1.immutable());
               if (var3 == 0) {
                  break label28;
               }
            }

            this.D.remove(var1);
            this.Fp.remove(var1);
            this.h.remove(var1);
         }

         this.i.remove(var1);
      }

      this.V.put(var1.immutable(), new dz.e(System.nanoTime(), var2));
      return true;
   }

   private void C(boolean var1, int var2) {
      this.r((var1 ? b(-5690, -28024) : b(-5667, 2392)) + var2 + (var2 == 1 ? b(-5636, 917) : b(-5642, 21793)) + this.f.size() + " selected.");
      gw.a(b(-5656, 29033), b(-5650, 25140), var1 ? b(-5643, 25776) : b(-5664, -31222), var2, this.f.size());
   }

   private static gv.d Y(BlockPos var0) {
      return new gv.d(var0.getX(), var0.getY(), var0.getZ());
   }

   private int y(BlockPos var1, boolean var2) {
      int var3 = vf.L;
      dz var10000 = this;
      if (var3 == 0) {
         if (this.h.contains(var1)) {
            return -1876386;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.D.contains(var1)) {
            return -2061766;
         }

         var10000 = this;
      }

      byte var4 = (byte)(var10000.C(var1, var2) ? 1 : 0);
      if (var3 == 0) {
         var4 = (byte)(var4 != 0 ? -11702 : -13180806);
      }

      return var4;
   }

   private static int U(int var0) {
      int var1 = vf.L;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 == -11702) {
            return -10733056;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == -2061766) {
            return -11918843;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000 == -1876386 ? -11923692 : -16040668;
      }

      return var10000;
   }

   private boolean C(BlockPos var1, boolean var2) {
      return this.V(var1, var2) != null;
   }

   private String V(BlockPos var1, boolean var2) {
      int var3 = vf.L;
      if (!var2) {
         return null;
      }

      com.larpclient.loader.t var4 = this.k();
      com.larpclient.loader.t var10000 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return null;
         }

         var10000 = var4;
      }

      return var10000.visitLabel(var1);
   }

   private String P(BlockPos var1, boolean var2) {
      int var3 = vf.L;
      dz var10000 = this;
      if (var3 == 0) {
         if (this.h.contains(var1)) {
            return b(-5734, 20513);
         }

         var10000 = this;
      }

      String var4 = var10000.V(var1, var2);
      String var6 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            Integer var7 = this;
            if (var3 == 0) {
               if (this.D.contains(var1)) {
                  return b(-5686, -21806);
               }

               var7 = this.Fp.get(var1);
            }

            Integer var5 = var7;
            var7 = var5;
            if (var3 == 0) {
               if (var5 == null) {
                  return null;
               }

               var7 = var5;
            }

            return var7 + " free";
         }

         var6 = var4;
      }

      return var6;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void s() {
      dz var9 = null;
      int var10000 = vf.L;
      Minecraft var2 = getMc();
      int var1 = var10000;
      Minecraft var8 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var8 = var2;
      }

      if (var1 != 0) {
         try {
            if (var8.level != this.S) {
               return;
            }
         } catch (RuntimeException var6) {
            gw.f(b(-5673, -15534), b(-5659, 1012), var6);
            return;
         }

         try {
            label60: {
               long var3 = System.nanoTime();
               if (var1 == 0) {
                  if (!this.f.isEmpty()) {
                     this.O(var2.gameRenderer.mainCamera().position());
                  }

                  var9 = this;
                  if (var1 != 0) {
                     break label60;
                  }

                  this.D(var3);
               }

               if (this.C == null) {
                  return;
               }

               var9 = this;
            }

            var9.U();
         } catch (RuntimeException var5) {
            gw.f(b(-5673, -15534), b(-5659, 1012), var5);
         }
      } else if (var8.level != null) {
         label51:
         try {
            this.C();
            var8 = var2;
            break label51;
         } catch (RuntimeException var7) {
            gw.f(b(-5673, -15534), b(-5659, 1012), var7);
         }
      }
   }

   private void O(Vec3 var1) {
      boolean var3 = this.isRuntimeActive();
      int var10000 = vf.L;
      Iterator var4 = this.f.iterator();
      int var2 = var10000;

      while (var4.hasNext()) {
         BlockPos var5 = (BlockPos)var4.next();
         String var6 = this.P(var5, var3);
         Vec3 var7 = Vec3.atCenterOf(var5);
         if (var6 != null && var1.distanceToSqr(var7) < 100.0) {
            Gizmos.billboardText(var6, var7, Style.forColorAndCentered(-854792).withScale(0.4F)).setAlwaysOnTop();
         }

         if (var2 != 0) {
            break;
         }
      }
   }

   private void D(long var1) {
      int var10000 = vf.L;
      Iterator var4 = this.V.entrySet().iterator();
      int var3 = var10000;

      while (var4.hasNext()) {
         Entry var5 = (Entry)var4.next();
         double var6 = 1.0 - (var1 - ((dz.e)var5.getValue()).at()) / 4.5E8;
         double var10;
         var10000 = (var10 = var6 - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
         if (var3 == 0) {
            if (var10000 <= 0) {
               var4.remove();
               if (var3 == 0) {
                  continue;
               }
            }

            var10000 = (((dz.e)var5.getValue()).added() ? 1 : 0);
         }

         if (var3 == 0) {
            var10000 = var10000 != 0 ? -13180806 : -1017711;
         }

         int var8 = var10000;
         Gizmos.cuboid(new AABB((BlockPos)var5.getKey()).inflate(0.02 + 0.06 * (1.0 - var6)), GizmoStyle.fill(gb.n(var8, 0.4 * var6))).setAlwaysOnTop();
         if (var3 != 0) {
            break;
         }
      }
   }

   private void U() {
      int var10000 = vf.L;
      byte var2 = (byte)(this.f.contains(this.C) ? 1 : 0);
      int var1 = var10000;
      AABB var5 = new AABB(this.C).inflate(0.012);
      byte var10003 = var2;
      if (var1 == 0) {
         var10003 = (byte)(var2 != 0 ? -1017711 : -13180806);
      }

      Gizmos.cuboid(var5, GizmoStyle.strokeAndFill(-854792, 2.5F, gb.n(var10003, 0.2))).setAlwaysOnTop();
      dz var6 = this;
      if (var1 == 0) {
         if (this.n == null) {
            return;
         }

         var6 = this;
      }

      if (var1 == 0) {
         if (var6.n.equals(this.C)) {
            return;
         }

         var6 = this;
      }

      byte var7 = (byte)(var6.v ? 1 : 0);
      if (var1 == 0) {
         if (var6.v != false) {
            return;
         }

         var7 = (byte)(pk.M(mc.options.keyShift) ? 1 : 0);
      }

      if (var1 == 0) {
         if (var7 == 0) {
            return;
         }

         var7 = (byte)(gv.r(Y(this.n), Y(this.C)).isEmpty() ? 1 : 0);
      }

      if (var1 == 0) {
         var7 = (byte)(var7 == 0 ? 1 : 0);
      }

      byte var3 = var7;
      AABB var4 = new AABB(this.n).minmax(new AABB(this.C)).inflate(0.03);
      byte var10001 = var3;
      if (var1 == 0) {
         var10001 = (byte)(var3 != 0 ? -854792 : -1017711);
      }

      var10003 = var3;
      if (var1 == 0) {
         var10003 = (byte)(var3 != 0 ? -854792 : -1017711);
      }

      Gizmos.cuboid(var4, GizmoStyle.strokeAndFill(var10001, 1.5F, gb.n(var10003, 0.06))).setAlwaysOnTop();
   }

   public static dz p$dz() {
      return Y;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void V(PoseStack var1, g6 var2, Vec3 var3) {
      int var10000 = vf.L;
      Minecraft var5 = getMc();
      int var4 = var10000;
      Minecraft var33 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return;
         }

         var33 = var5;
      }

      if (var4 == 0) {
         if (var33.level == null) {
            return;
         }

         var33 = var5;
      }

      if (var33.level == this.S && !this.f.isEmpty()) {
         long var6 = q2.W();
         boolean var27 = false /* VF: Semaphore variable */;

         try {
            var27 = true;
            this.D(this.isRuntimeActive());
            VertexConsumer var8 = k1.E(var2, this.b());
            Pose var9 = var1.last();
            double var10 = pt.S();
            double var12 = var10 * 0.08 % 1.0;
            double var14 = 0.5 + 0.5 * Math.sin(var10 * 6.0);
            double var16 = this.J.getValue();
            int var18 = 0;

            label101:
            while (true) {
               var10000 = var18;
               int var10001 = this.B.size();

               label98:
               while (true) {
                  if (var10000 >= var10001) {
                     var27 = false;
                     break label101;
                  }

                  double[] var19 = this.B.get(var18);
                  if (var4 != 0) {
                     var27 = false;
                     return;
                  }

                  int var20 = this.u.get(var18);
                  double var21 = var20 == -11702 ? var16 * (0.7 + 0.3 * var14) : var16;
                  int var23 = 0;

                  while (true) {
                     if (var23 >= 4) {
                        break label98;
                     }

                     var10000 = var23;
                     var10001 = 5;
                     if (var4 != 0) {
                        break;
                     }

                     int var24 = var23 * 5;
                     k1.o(
                        var8,
                        var9,
                        (float)(var19[var24] - var3.x),
                        (float)(var19[var24 + 1] - var3.y),
                        (float)(var19[var24 + 2] - var3.z),
                        (float)var19[var24 + 3],
                        (float)var19[var24 + 4],
                        (float)var19[20],
                        (float)var19[21],
                        (float)var19[22],
                        var20,
                        U(var20),
                        var21,
                        0.6,
                        1.0,
                        var12
                     );
                     var23++;
                     if (var4 != 0) {
                        break label98;
                     }
                  }
               }

               var18++;
               if (var4 != 0) {
                  var27 = false;
                  break;
               }
            }
         } finally {
            if (var27) {
               q2.h(b(-5666, -17278), var6);
            }
         }

         q2.h(b(-5660, -17060), var6);
      }
   }

   private k1.a b() {
      int var10000;
      String var2 = this.k.getValue();
      byte var3 = -1;
      int var1 = vf.L;
      var10000 = var2.hashCode();
      label69:
      if (var1 == 0) {
         switch (var10000) {
            case 2222509:
               var10000 = (var2.equals(b(-5645, 11330)) ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case -385111489:
               var10000 = (var2.equals(b(-5641, -20743)) ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 == 0) {
                  break;
               }
            case -1997447331:
               var10000 = (var2.equals(b(-5687, -25344)) ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 == 0) {
                  break;
               }
            case 1780740401:
               var10000 = (var2.equals(b(-5653, 4941)) ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 == 0) {
                  break;
               }
            case 80066187:
               var10000 = (var2.equals(b(-5738, -22406)) ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 == 0) {
                  break;
               }
            case 68778607:
               var10000 = (var2.equals(b(-5732, -2312)) ? 1 : 0);
               if (var1 != 0) {
                  break label69;
               }

               if (var10000 != 0) {
                  var3 = 5;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> k1.a.s;
         case 1 -> k1.a.I;
         case 2 -> k1.a.g;
         case 3 -> k1.a.b;
         case 4 -> k1.a.c;
         case 5 -> k1.a.F;
         default -> k1.a.u;
      };
   }

   private void D(boolean var1) {
      int var42 = 0;
      int var43 = 0;
      long var39 = 0;
      double[] var40 = null;
      int var41 = 0;
      int var10000 = vf.L;
      long var3 = this.f.size();
      int var2 = var10000;
      Iterator var5 = this.f.iterator();

      long var10001;
      while (true) {
         if (var5.hasNext()) {
            BlockPos var6 = (BlockPos)var5.next();
            var39 = var3 * 31L;
            var10001 = var6.asLong();
            if (var2 != 0) {
               break;
            }

            var3 = var39 + var10001 * 17L + this.y(var6, var1);
            if (var2 == 0) {
               continue;
            }
         }

         var39 = var3;
         var10001 = this.E;
         break;
      }

      if (var39 != var10001) {
         this.E = var3;
         this.B.clear();
         this.u.clear();
         HashSet var37 = new HashSet<>(this.f);

         for (BlockPos var7 : this.f) {
            int var8 = this.y(var7, var1);
            Direction[] var9 = Direction.values();
            int var10 = var9.length;
            int var11 = 0;

            while (true) {
               if (var11 < var10) {
                  Direction var12 = var9[var11];
                  if (var2 != 0) {
                     break;
                  }

                  if (!var37.contains(var7.relative(var12))) {
                     Direction[] var13 = FL[var12.ordinal()];
                     Direction var14 = var13[0];
                     Direction var15 = var13[1];
                     double var16 = var37.contains(var7.relative(var14.getOpposite())) ? 0.0 : -0.012;
                     double var18 = var37.contains(var7.relative(var14)) ? 1.0 : 1.012;
                     double var20 = var37.contains(var7.relative(var15.getOpposite())) ? 0.0 : -0.012;
                     double var22 = var37.contains(var7.relative(var15)) ? 1.0 : 1.012;
                     double[] var24 = new double[23];
                     double[][] var25 = new double[][]{{var16, var20}, {var18, var20}, {var18, var22}, {var16, var22}};
                     int var26 = 0;

                     while (true) {
                        if (var26 < 4) {
                           double var27 = var25[var26][0];
                           double var29 = var25[var26][1];
                           double var31 = l(var7.getX(), var12.getStepX(), var14.getStepX(), var15.getStepX(), var27, var29);
                           double var33 = l(var7.getY(), var12.getStepY(), var14.getStepY(), var15.getStepY(), var27, var29);
                           double var35 = l(var7.getZ(), var12.getStepZ(), var14.getStepZ(), var15.getStepZ(), var27, var29);
                           var24[var26 * 5] = var31;
                           var24[var26 * 5 + 1] = var33;
                           var24[var26 * 5 + 2] = var35;
                           var40 = var24;
                           var41 = var26;
                           if (var2 != 0) {
                              break;
                           }

                           int var44;
                           label88: {
                              var42 = var26 * 5 + 3;
                              Direction var10002 = var14;
                              if (var2 == 0) {
                                 if (var14.getAxis() == Axis.X) {
                                    var44 = var7.getX();
                                    break label88;
                                 }

                                 var10002 = var14;
                              }

                              var44 = var10002.getAxis() == Axis.Y ? var7.getY() : var7.getZ();
                           }

                           label82: {
                              var24[var42] = Math.floorMod(var44, 256) + var27;
                              var43 = var26 * 5 + 4;
                              Direction var45 = var15;
                              if (var2 == 0) {
                                 if (var15.getAxis() == Axis.X) {
                                    var44 = var7.getX();
                                    break label82;
                                 }

                                 var45 = var15;
                              }

                              var44 = var45.getAxis() == Axis.Y ? var7.getY() : var7.getZ();
                           }

                           var24[var43] = Math.floorMod(var44, 256) + var29;
                           var26++;
                           if (var2 == 0) {
                              continue;
                           }
                        }

                        var24[20] = var12.getStepX();
                        var24[21] = var12.getStepY();
                        var40 = var24;
                        var41 = 22;
                        break;
                     }

                     var40[var41] = var12.getStepZ();
                     this.B.add(var24);
                     this.u.add(var8);
                  }

                  var11++;
                  if (var2 == 0) {
                     continue;
                  }
               }

               if (var2 != 0) {
                  return;
               }
               break;
            }
         }
      }
   }

   private static double l(int var0, int var1, int var2, int var3, double var4, double var6) {
      double var11;
      label36: {
         int var8 = vf.L;
         int var10000 = var1;
         if (var8 == 0) {
            if (var1 > 0) {
               var11 = var0 + 1 + 0.012;
               break label36;
            }

            var10000 = var1;
         }

         if (var8 == 0) {
            if (var10000 < 0) {
               var11 = var0 - 0.012;
               break label36;
            }

            var10000 = var0;
         }

         var11 = var10000;
      }

      double var9 = var11;
      return var9 + (var2 != 0 ? var4 : 0.0) + (var3 != 0 ? var6 : 0.0);
   }

   private boolean U(BlockPos var1) {
      int var2 = vf.L;
      if (var1 != null) {
         ClientLevel var10000 = mc.level;
         if (var2 == 0) {
            if (!mc.level.hasChunkAt(var1)) {
               return false;
            }

            var10000 = mc.level;
         }

         boolean var3 = var10000.getBlockState(var1).getBlock() instanceof ShulkerBoxBlock;
         if (var2 != 0) {
            return var3;
         }

         if (var3) {
            return true;
         }
      }

      return false;
   }

   private static String N(ItemStack var0) {
      return BuiltInRegistries.ITEM.getKey(var0.getItem()).toString();
   }

   private void r(String var1) {
      int var10000 = vf.L;
      this.g = System.nanoTime();
      int var2 = var10000;
      Minecraft var3 = mc;
      if (var2 == 0) {
         if (mc.player == null) {
            return;
         }

         var3 = mc;
      }

      var3.player.sendOverlayMessage(Component.literal(var1));
   }

   private void l(String var1) {
      int var2 = vf.L;
      dz var10000 = this;
      if (var2 == 0) {
         if (!this.l.getValue()) {
            return;
         }

         var10000 = this;
      }

      var10000.Z(var1);
   }

   private void Z(String var1) {
      if (this.isInGame()) {
         mc.gui.chatListener().handleSystemMessage(Component.literal("[Order Dropper] " + var1), false);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private record e(long at, boolean added) {
   }
}
