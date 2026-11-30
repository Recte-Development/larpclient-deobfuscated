package com.larpclient;

import com.larpclient.loader.uw;
import com.larpclient.module.Module;
import com.larpclient.module.vp;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public final class sg extends sy implements hu, rj.v {
   private static sg B;
   private static boolean J;
   private final vp q;
   private final vp Q;
   private final vp v;
   private final com.larpclient.module.z a;
   private final com.larpclient.module.z C;
   private final com.larpclient.module.z w;
   private final com.larpclient.module.q A;
   private final com.larpclient.module.q j;
   private final com.larpclient.module.q y;
   private final com.larpclient.module.q R;
   private final com.larpclient.module.z Y;
   private final com.larpclient.module.q V;
   private final com.larpclient.module.z g;
   private final com.larpclient.module.q P;
   private final com.larpclient.module.q U;
   private final com.larpclient.module.q m;
   private final com.larpclient.module.q N;
   private final com.larpclient.module.q L;
   private final com.larpclient.module.q r;
   private final com.larpclient.module.h s;
   private final com.larpclient.module.q e;
   private final com.larpclient.module.i M;
   private final com.larpclient.module.q k;
   private final com.larpclient.module.z K;
   private final uw.k I;
   private static  boolean G;
   private static Supplier<uw> n;
   private static Supplier<uw> z;
   private uw u;
   private uw c;
   private uw i;
   private static  String[] b;
   private static  String[] d;

   public sg() {
      boolean var1;
      label22: {
         super(c(12898, -28318), c(12821, 6261));
         this.q = this.addSetting(new vp(c(12875, -8855), c(12893, 9669), "").z(c(12870, -27346)));
         this.Q = this.addSetting(new vp(c(12829, 6302), c(12864, 16228), "").z(c(12914, -9648)));
         this.v = this.addSetting(new vp(c(12889, 27935), c(12883, 24929), c(12887, 21703)).z(c(12924, 9245)));
         this.a = this.L(c(12919, 9716), c(12830, -123), 3.0, 1.0, 6.0, 1.0);
         this.C = this.L(c(12925, 18039), c(12908, 19287), 3.0, 1.0, 5.0, 1.0);
         this.w = this.L(c(12869, 30357), c(12902, -4884), 4.5, 3.0, 6.0, 0.5);
         this.A = this.K(c(12876, 29245), c(12828, 7255), true);
         this.j = this.K(c(12874, 30272), c(12873, 28394), true);
         this.y = this.K(c(12926, -16085), c(12892, 12716), true);
         this.R = this.K(c(12825, -225), c(12897, -31671), true);
         this.Y = this.L(c(12868, 27896), c(12927, -1695), 2.0, 1.0, 10.0, 1.0);
         this.V = this.K(c(12820, 2114), c(12915, -27135), true);
         this.g = this.L(c(12831, -24506), c(12886, -20629), 50.0, 1.0, 1000.0, 1.0);
         this.P = this.K(c(12882, 32316), c(12910, -2094), true);
         this.U = this.K(c(12881, 2258), c(12880, 31407), true);
         this.m = this.K(c(12827, -22936), c(12920, -21215), true);
         this.N = this.K(c(12899, -16460), c(12878, 14614), true);
         this.L = this.K(c(12895, 22649), c(12903, 31307), true);
         this.r = this.K(c(12866, 14601), c(12891, -612), true);
         boolean var10000 = hu.g.T;
         this.s = this.addSetting(new com.larpclient.module.h(c(12865, -22266), c(12918, 15035), -1));
         this.e = this.K(c(12885, -23349), c(12896, 8583), true);
         this.M = this.addSetting(
            new com.larpclient.module.i(c(12871, -5493), c(12890, -23441), c(12922, -15843), c(12905, 28530), c(12913, -32033), c(12923, 24624))
         );
         var1 = var10000;
         this.k = this.K(c(12906, 29862), c(12877, 32267), true);
         this.K = this.L(c(12867, 7558), c(12907, 27232), 6.0, 1.0, 40.0, 1.0);
         if (!var1) {
            B = this;
            this.Y.N(this.R::getValue);
            this.g.N(this.V::getValue);
            this.Y.R(c(12912, 23466));
            this.g.R(c(12916, 10689));
            this.m.R(c(12909, -3378));
            this.q.R(c(12826, -11227));
            this.Q.R(c(12904, 31786));
            this.q.h(var1x -> this.S());
            this.Q.h(var1x -> this.S());
            this.I = new uw.k(
               this.q,
               this.Q,
               this.v,
               this.a,
               this.C,
               this.w,
               this.A,
               this.j,
               this.y,
               this.R,
               this.Y,
               this.V,
               this.g,
               this.P,
               this.U,
               this.m,
               this.N,
               this.L,
               this.r,
               this.s,
               this.e,
               this.M,
               this.k,
               this.K
            );
            if (J) {
               break label22;
            }

            J = true;
            LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var0 -> {
               sg var2 = B;
               boolean var1x = hu.g.T;
               sg var10000x = var2;
               if (!var1x) {
                  if (var2 == null) {
                     return;
                  }

                  var10000x = var2;
               }

               var10000x.c();
            });
         }

         ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
            sg var2 = B;
            boolean var1x = hu.g.T;
            sg var10000x = var2;
            if (!var1x) {
               if (var2 == null) {
                  return;
               }

               var10000x = var2;
            }

            uw var3 = var10000x.A();
            uw var4 = var3;
            if (!var1x) {
               if (var3 == null) {
                  return;
               }

               var4 = var3;
            }

            var4.clientTick();
         });
      }

      if (Module.Z) {
         hu.g.T = !var1;
      }
   }

   public static sg C() {
      return B;
   }

   private void S() {
      boolean var10000 = hu.g.T;
      uw var2 = this.A();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.cornerChanged();
   }

   public static String z(Collection<BlockPos> var0, String var1) {
      sg var3 = B;
      boolean var2 = hu.g.T;
      sg var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return c(12917, -30448);
         }

         var10000 = var3;
      }

      uw var4 = var10000.A();
      uw var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return c(12911, 32421);
         }

         var5 = var4;
      }

      return var5.startBlockSet(var0, var1);
   }

   public static boolean a(String var0) {
      boolean var1;
      uw var4;
      label33: {
         sg var2 = B;
         var1 = hu.g.T;
         sg var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               var4 = null;
               break label33;
            }

            var10000 = var2;
         }

         var4 = var10000.b();
      }

      uw var3 = var4;
      var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var6 = var4.stopBlockSet(var0);
      return var1 ? var6 : var6;
   }

   public static boolean m() {
      boolean var0;
      uw var3;
      label33: {
         sg var1 = B;
         var0 = hu.g.T;
         sg var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label33;
            }

            var10000 = var1;
         }

         var3 = var10000.b();
      }

      uw var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var5 = var3.miningBlockSet();
      return var0 ? var5 : var5;
   }

   public static int m$I() {
      boolean var0;
      uw var3;
      label25: {
         sg var1 = B;
         var0 = hu.g.T;
         sg var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label25;
            }

            var10000 = var1;
         }

         var3 = var10000.b();
      }

      uw var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return -1;
         }

         var3 = var2;
      }

      return var3.blockSetLeft();
   }

   @Override
   public void disable() {
      label16: {
         boolean var1 = hu.g.T;
         uw var2 = this.b();
         if (!var1) {
            if (var2 == null) {
               break label16;
            }

            var2.turnOff(() -> super.disable());
         }

         if (!var1) {
            return;
         }
      }

      super.disable();
   }

   @Override
   public boolean allowsScreenInteractions() {
      boolean var1;
      Screen var3;
      label43: {
         var1 = hu.g.T;
         Minecraft var10000 = getMc();
         if (!var1) {
            if (var10000 == null) {
               var3 = null;
               break label43;
            }

            var10000 = mc;
         }

         var3 = var10000.gui.screen();
      }

      Screen var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return true;
         }

         var3 = var2;
      }

      boolean var5 = var3 instanceof ChatScreen;
      if (var1) {
         return var5;
      }

      if (!var5) {
         boolean var6 = var2 instanceof PauseScreen;
         if (var1) {
            return var6;
         }

         if (!var6) {
            boolean var7 = this.m.getValue();
            if (var1) {
               return var7;
            }

            if (var7) {
               return false;
            }
         }
      }

      return true;
   }

   @Override
   public List<hu.v> commands() {
      boolean var10000 = hu.g.T;
      uw var2 = this.A();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return List.of();
         }

         var3 = var2;
      }

      return var3.commands();
   }

   @Override
   public String detail() {
      boolean var10000 = hu.g.T;
      uw var2 = this.A();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      return var3.detail();
   }

   @Override
   public String summary() {
      boolean var10000 = hu.g.T;
      uw var2 = this.A();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return c(12888, 26987);
         }

         var3 = var2;
      }

      return var3.summary();
   }

   @Override
   public List<hu.t> settingGroups() {
      boolean var10000 = hu.g.T;
      uw var2 = this.A();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return List.of();
         }

         var3 = var2;
      }

      return var3.settingGroups();
   }

   @Override
   public hu.h status() {
      boolean var10000 = hu.g.T;
      uw var2 = this.A();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.status();
   }

   public static boolean D(ItemStack var0) {
      boolean var1;
      uw var4;
      label33: {
         sg var2 = B;
         var1 = hu.g.T;
         sg var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               var4 = null;
               break label33;
            }

            var10000 = var2;
         }

         var4 = var10000.b();
      }

      uw var3 = var4;
      var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var6 = var4.pickDrill(var0);
      return var1 ? var6 : var6;
   }

   public static boolean O() {
      boolean var0;
      uw var3;
      label33: {
         sg var1 = B;
         var0 = hu.g.T;
         sg var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label33;
            }

            var10000 = var1;
         }

         var3 = var10000.b();
      }

      uw var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var5 = var3.pickingDrill();
      return var0 ? var5 : var5;
   }

   public static boolean Z() {
      boolean var0;
      uw var3;
      label33: {
         sg var1 = B;
         var0 = hu.g.T;
         sg var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label33;
            }

            var10000 = var1;
         }

         var3 = var10000.b();
      }

      uw var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var5 = var3.selectingArea();
      return var0 ? var5 : var5;
   }

   public static void C(int var0) {
      boolean var1;
      uw var4;
      label24: {
         sg var2 = B;
         var1 = hu.g.T;
         sg var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               var4 = null;
               break label24;
            }

            var10000 = var2;
         }

         var4 = var10000.b();
      }

      uw var3 = var4;
      var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.selectClick(var0);
   }

   @Override
   public void onEnable() {
      boolean var1 = hu.g.T;
      uw var2 = this.A();
      if (!var1) {
         this.i = var2;
         if (var2 != null) {
            var2.enable(() -> super.onEnable());
            return;
         }

         super.onEnable();
         gw.C(this.getName(), c(12879, 15715));
         this.o(c(12884, -3247));
      }
   }

   @Override
   public void onDisable() {
      boolean var10000 = hu.g.T;
      this.i = null;
      boolean var1 = var10000;
      uw var2 = this.b();
      if (!var1) {
         if (var2 != null) {
            var2.disable(() -> super.onDisable());
            if (!var1) {
               return;
            }
         }

         super.onDisable();
      }

      rj.A(this);
   }

   @Override
   public void onTick() {
      boolean var10000 = hu.g.T;
      uw var2 = this.A();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            this.o(c(12900, 13758));
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3 != this.i) {
            this.i = var2;
            gw.C(this.getName(), c(12824, -17557));
            if (var1) {
               return;
            }

            var2.enable(() -> {});
            if (!this.isRuntimeActive()) {
               return;
            }
         }

         var3 = var2;
      }

      var3.tick();
   }

   private void c() {
      boolean var10000 = hu.g.T;
      uw var2 = this.A();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.draw();
   }

   private uw A() {
      boolean var1;
      uw var2;
      label52: {
         var1 = hu.g.T;
         if (G) {
            uw var3;
            label46: {
               var3 = n;
               if (!var1) {
                  if (n == null) {
                     var3 = null;
                     break label46;
                  }

                  var3 = n.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label52;
            }
         }

         sg var4 = this;
         if (!var1) {
            if (this.u == null) {
               this.u = new com.larpclient.loader.features.q0.c();
            }

            var4 = this;
         }

         var2 = var4.u;
      }

      uw var5 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return var2;
            }

            if (var2 != this.c) {
               this.c = var2;
               if (var1) {
                  return var2;
               }

               var2.attach(this, this.I);
               if (G) {
                  gw.C(this.getName(), c(12901, 28092));
               }
            }
         }

         var5 = var2;
      }

      return var5;
   }

   private uw b() {
      boolean var1;
      uw var3;
      var1 = hu.g.T;
      label36:
      if (G) {
         var3 = z;
         if (!var1) {
            if (z == null) {
               var3 = null;
               break label36;
            }

            var3 = z.get();
         }

         var3 = var3;
      } else {
         var3 = this.u;
      }

      uw var2 = var3;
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
         return var3 == this.c ? var2 : null;
      }
   }

   public static void Q(Supplier<uw> var0, Supplier<uw> var1) {
      if (!G) {
         throw new IllegalStateException(c(12872, -8349));
      }

      n = Objects.requireNonNull(var0);
      z = Objects.requireNonNull(var1);
   }

   public static void C(LocalPlayer var0) {
      boolean var1;
      uw var4;
      label24: {
         sg var2 = B;
         var1 = hu.g.T;
         sg var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               var4 = null;
               break label24;
            }

            var10000 = var2;
         }

         var4 = var10000.b();
      }

      uw var3 = var4;
      var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.beforePositionCorrection(var0);
   }

   public static void K(LocalPlayer var0) {
      boolean var1;
      uw var4;
      label24: {
         sg var2 = B;
         var1 = hu.g.T;
         sg var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               var4 = null;
               break label24;
            }

            var10000 = var2;
         }

         var4 = var10000.b();
      }

      uw var3 = var4;
      var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.onPositionCorrection(var0);
   }

   @Override
   protected boolean holdsToolBetweenBlocks() {
      return true;
   }

   @Override
   public boolean aimsAtOpenFaces(BlockPos var1) {
      boolean var10000 = hu.g.T;
      uw var3 = this.b();
      boolean var2 = var10000;
      uw var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      var10000 = var4.aimsAtOpenFaces(var1);
      return var2 ? var10000 : var10000;
   }

   @Override
   public boolean aimsAtFaceCentre(BlockPos var1) {
      boolean var10000 = hu.g.T;
      uw var3 = this.b();
      boolean var2 = var10000;
      uw var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      var10000 = var4.aimsAtFaceCentre(var1);
      return var2 ? var10000 : var10000;
   }

   @Override
   public void digFinished(BlockPos var1) {
      boolean var10000 = hu.g.T;
      uw var3 = this.b();
      boolean var2 = var10000;
      uw var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.digFinished(var1);
   }

   @Override
   public boolean aimFaceAllowed(BlockPos var1, Direction var2) {
      boolean var10000 = hu.g.T;
      uw var4 = this.b();
      boolean var3 = var10000;
      uw var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return true;
         }

         var5 = var4;
      }

      var10000 = var5.aimFaceAllowed(var1, var2);
      return var3 ? var10000 : var10000;
   }

   @Override
   public boolean trustsSupport(BlockPos var1) {
      boolean var10000 = hu.g.T;
      uw var3 = this.b();
      boolean var2 = var10000;
      uw var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return true;
         }

         var4 = var3;
      }

      var10000 = var4.trustsSupport(var1);
      return var2 ? var10000 : var10000;
   }

   @Override
   public boolean waitsForSentLook() {
      return true;
   }

   @Override
   protected void aimAt(Vec3 var1, float var2) {
      boolean var10000 = hu.g.T;
      uw var4 = this.b();
      boolean var3 = var10000;
      uw var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.aimAt(var1, var2);
   }

   @Override
   public void aimPlacement(float var1, float var2) {
      boolean var10000 = hu.g.T;
      uw var4 = this.b();
      boolean var3 = var10000;
      uw var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.aimPlacement(var1, var2);
   }

   public static Input n() {
      sg var1 = B;
      boolean var0 = hu.g.T;
      sg var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.isRuntimeActive()) {
            return null;
         }

         var10000 = var1;
      }

      uw var2 = var10000.A();
      uw var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.steeringKeys();
   }

   @Override
   public hu.g hudCard() {
      boolean var10000 = hu.g.T;
      uw var2 = this.A();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.hudCard();
   }

   public int S$I() {
      boolean var10000 = hu.g.T;
      uw var2 = this.b();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      return var3.layerIndex();
   }

   public String j() {
      boolean var10000 = hu.g.T;
      uw var2 = this.b();
      boolean var1 = var10000;
      uw var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return c(12894, -7946);
         }

         var3 = var2;
      }

      return var3.phaseName();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }
}
