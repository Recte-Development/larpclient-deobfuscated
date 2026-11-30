package com.larpclient;

import com.larpclient.module.o8;
import com.larpclient.module.oi;
import com.larpclient.module.ol;
import com.larpclient.module.oq;
import com.larpclient.module.os;
import com.larpclient.module.we;
import com.larpclient.module.wm;
import com.larpclient.module.wu;
import com.larpclient.module.wx;
import com.larpclient.module.x1;
import com.larpclient.module.x2;
import com.larpclient.module.x6;
import com.larpclient.module.x7;
import com.larpclient.module.x8;
import com.larpclient.module.xa;
import com.larpclient.module.xd;
import com.larpclient.module.xf;
import com.larpclient.module.xm;
import com.larpclient.module.xn;
import com.larpclient.module.xo;
import com.larpclient.module.xr;
import com.larpclient.module.xx;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionEvents.AfterBlockOutlineExtraction;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.AfterOpaqueTerrain;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeBlockOutline;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeTranslucentTerrain;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.EndMain;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.world.entity.LivingEntity;

public final class r2 {
   public static  b8 I;
   public static  j M;
   public static  k5 O;
   private static List<bd> E;
   private static g6 c;
   private static ClientLevel n;
   private static boolean L;
   private static int K;
   private static LivingEntity D;
   private static double W;
   private static LevelRenderState v;
   private static float m;
   private static EntityRenderState e;
   private static k1.a a;
   private static double x;
   private static double Z;
   private static int z;
   private static boolean u;
   private static boolean p;
   private static Boolean T;
   private static  Set<String> A;
   private static int r;
   private static  String[] b;
   private static  String[] d;

   static void z(String var0, Runnable var1) {
      int var2 = gw.v;
      int var10000 = r;
      if (var2 == 0) {
         if (r != bk.U) {
            A.clear();
            r = bk.U;
         }

         var10000 = (A.contains(var0) ? 1 : 0);
      }

      if (var10000 == 0) {
         try {
            var1.run();
         } catch (RuntimeException var5) {
            A.add(var0);
            String var12 = var0;
            if (var2 == 0) {
               l.R(var0);
               label153:
               if (var0.equals("Chams")) {
                  wx var4 = wx.l();
                  wx var13 = var4;
                  if (var2 == 0) {
                     if (var4 == null) {
                        break label153;
                     }

                     var13 = var4;
                  }

                  var13.d();
               }

               var12 = var0;
            }

            String var10001 = "CrystalChams";
            if (var2 == 0) {
               label142:
               if (var12.equals(var10001)) {
                  sp var6 = sp.V();
                  sp var14 = var6;
                  if (var2 == 0) {
                     if (var6 == null) {
                        break label142;
                     }

                     var14 = var6;
                  }

                  var14.F$V();
               }

               var12 = var0;
               var10001 = "Pets";
            }

            if (var2 == 0) {
               label131:
               if (var12.equals(var10001)) {
                  sc var7 = sc.K();
                  sc var15 = var7;
                  if (var2 == 0) {
                     if (var7 == null) {
                        break label131;
                     }

                     var15 = var7;
                  }

                  var15.c();
               }

               var12 = var0;
               var10001 = "CryptoPets";
            }

            if (var2 == 0) {
               label120:
               if (var12.equals(var10001)) {
                  s0 var8 = s0.Z();
                  s0 var16 = var8;
                  if (var2 == 0) {
                     if (var8 == null) {
                        break label120;
                     }

                     var16 = var8;
                  }

                  var16.L();
               }

               var12 = var0;
               var10001 = "EmoteProps";
            }

            if (var2 == 0) {
               if (var12.equals(var10001)) {
                  x1.b();
                  ru.k();
               }

               var12 = var0;
               var10001 = "PlayerModel";
            }

            label168: {
               if (var2 == 0) {
                  label106:
                  if (var12.equals(var10001)) {
                     xm var9 = xm.N();
                     xm var17 = var9;
                     if (var2 == 0) {
                        if (var9 == null) {
                           break label106;
                        }

                        var17 = var9;
                     }

                     var17.c$V();
                  }

                  var12 = var0;
                  if (var2 != 0) {
                     break label168;
                  }

                  var10001 = "SnowGround";
               }

               label99:
               if (var12.equals(var10001)) {
                  so var10 = so.F();
                  so var18 = var10;
                  if (var2 == 0) {
                     if (var10 == null) {
                        break label99;
                     }

                     var18 = var10;
                  }

                  var18.n();
               }

               var12 = var0;
            }

            label88:
            if (var12.equals("KillFX")) {
               x2 var11 = x2.S();
               x2 var19 = var11;
               if (var2 == 0) {
                  if (var11 == null) {
                     break label88;
                  }

                  var19 = var11;
               }

               var19.Q();
            }

            label81: {
               g6 var20 = c;
               if (var2 == 0) {
                  if (c == null) {
                     break label81;
                  }

                  var20 = c;
               }

               var20.k();
            }

            gw.F("Render", "Cosmetic stage=" + var0 + "; isolated until resource reload", var5);
         }
      }
   }

   static boolean y(String var0) {
      int var1 = gw.v;
      boolean var10000 = k(var0);
      if (var1 == 0) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public static boolean k(String var0) {
      int var1 = gw.v;
      int var10000 = r;
      if (var1 == 0) {
         if (r == bk.U) {
            byte var2 = (byte)(A.contains(var0) ? 1 : 0);
            if (var1 != 0) {
               return (boolean)(var2 != 0);
            }

            if (var2 != 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   private static void L(String var0, sd var1, Runnable var2) {
      z(var0, () -> {
         try {
            var2.run();
         } finally {
            var1.v(false);
            var1.blend(h0.q.m);
         }
      });
   }

   private static void K(LevelExtractionContext var0) {
      x6 var5x = null;
      com.larpclient.module.x6 var22 = null;
      double var6x = 0;
      com.larpclient.module.x6 var8x = null;
      boolean var9x = false;
      int var10000 = gw.v;
      v = var0.levelState();
      int var1 = var10000;
      p = false;
      Iterator var2 = E.iterator();

      while (true) {
         if (var2.hasNext()) {
            bd var3 = (bd)var2.next();
            if (var1 != 0) {
               break;
            }

            z(var3.y(), () -> var3.y(var0));
            if (var1 == 0) {
               continue;
            }
         }

         m = var0.deltaTracker().getGameTimeDeltaPartialTick(false);
         break;
      }

      CameraRenderState var18 = v.cameraRenderState;
      rl.W(var18);
      l.O(m, var18);
      xm var19 = xm.N();
      if (var19 != null) {
         z("PlayerModel", () -> var19.e(m, var18.pos));
      }

      xn var4 = xn.F();
      if (var4 != null) {
         z("JumpFX", var4::i);
      }

      x2 var5 = x2.S();
      if (var5 != null) {
         z("KillFX", () -> var5.O(var18));
      }

      sp var6 = sp.V();
      if (var6 != null) {
         z("CrystalChams", () -> var6.B(m));
      }

      sc var7 = sc.K();
      if (var7 != null) {
         z("Pets", () -> var7.Z(m, var18));
      }

      s0 var8 = s0.Z();
      if (var1 == 0) {
         if (var8 != null) {
            z("CryptoPets", () -> var8.E(m, var18));
         }

         z("EmoteProps", () -> {
            x1.j(m);
            ru.k(m);
         });
      }

      so var9 = so.F();
      if (var1 == 0) {
         if (var9 != null) {
            z("SnowGround", () -> var9.Z(m, var18));
         }

         z("Trails", () -> M.W(var18.pos, m));
         z("Body Trails", () -> O.x(var18.pos, m));
         z("GhostEcho", () -> os.r(var18.pos));
         z("Comets", () -> x6.C(m));
         z("HitZone", com.larpclient.module.g::W);
      }

      oi var10 = oi.o();
      if (var1 == 0) {
         if (var10 != null) {
            z("TargetAura", () -> var10.s(m));
         }

         z("Particles", () -> I.V(var18.pos, m, var18.cullFrustum));
      }

      label97: {
         wu var11 = wu.k();
         wu var20 = var11;
         if (var1 == 0) {
            if (var11 == null) {
               break label97;
            }

            var20 = var11;
         }

         if (var20.isOperational()) {
            z("Ambient Particles", () -> var11.G().O(var18.pos, m, var18.cullFrustum));
         }
      }

      wx var12 = wx.l();
      if (var12 != null) {
         z("Chams", () -> var12.j(m, var18.cullFrustum));
      }

      wm var13 = wm.d();
      if (var13 != null) {
         z("ChinaHat", () -> var13.B(m));
      }

      oq var14 = oq.i();
      if (var14 != null) {
         z("Wings", () -> var14.c(m));
      }

      xa var15 = xa.N();
      if (var15 != null) {
         z("DamageMarkers", () -> var15.J(var18));
      }

      ol var16 = ol.P();
      if (var1 == 0) {
         if (var16 != null) {
            z("WorldLyrics", () -> var16.w(var18));
         }

         e = null;
      }

      x6 var17;
      label121: {
         var17 = x6.D();
         a = null;
         boolean var21 = false;
         if (var1 == 0) {
            u = false;
            Z = 0.0;
            if (var17 == null) {
               return;
            }

            var22 = var17;
            if (var1 != 0) {
               break label121;
            }

            var21 = var17.g();
         }

         if (!var21) {
            return;
         }

         var22 = var17;
      }

      if (var22.h()) {
         z("SelfVisuals", () -> {
            int var1x;
            k1.a var3x;
            label80: {
               int var10000x = gw.v;
               e = k1.P(Minecraft.getInstance().player, m);
               var1x = var10000x;
               x6 var2x = var17;
               if (var1x == 0) {
                  if (!var17.c()) {
                     var3x = null;
                     break label80;
                  }

                  var2x = var17;
               }

               if (var1x == 0) {
                  if (var2x.w() == null) {
                     var3x = k1.a.p;
                     break label80;
                  }

                  var2x = var17;
               }

               var3x = var2x.w();
            }

            label66: {
               label65: {
                  label64: {
                     a = var3x;
                     x = var17.P();
                     z = mk.W;
                     Object var4x = var17;
                     if (var1x == 0) {
                        if (!var17.x()) {
                           break label64;
                        }

                        var5x = var17;
                        if (var1x != 0) {
                           break label65;
                        }

                        var4x = var17.c.getValue();
                     }

                     if ((Boolean)var4x) {
                        var5x = var17.f.getValue();
                        break label65;
                     }
                  }

                  var6x = 0.0;
                  break label66;
               }

               var6x = (Double)var5x;
            }

            label52: {
               label82: {
                  label83: {
                     Z = var6x;
                     Object var7x = var17;
                     if (var1x == 0) {
                        if (!var17.c()) {
                           break label82;
                        }

                        var8x = var17;
                        if (var1x != 0) {
                           break label83;
                        }

                        var7x = var17.d.getValue();
                     }

                     if (!(Boolean)var7x) {
                        break label82;
                     }

                     var8x = var17;
                  }

                  var9x = var8x.x();
                  if (var1x != 0) {
                     break label52;
                  }

                  if (!var9x || k8.E != bk.z.s) {
                     var9x = true;
                     break label52;
                  }
               }

               var9x = false;
            }

            u = var9x;
         });
      }
   }

   public static boolean B() {
      int var0 = gw.v;
      boolean var10000 = L;
      if (var0 == 0) {
         var10000 = !L;
      }

      return var10000;
   }

   public static List<EntityRenderState> J() {
      int var0 = gw.v;
      LevelRenderState var10000 = v;
      if (var0 == 0) {
         if (v == null) {
            return List.of();
         }

         var10000 = v;
      }

      return var10000.entityRenderStates;
   }

   public static boolean R(EntityRenderState var0) {
      int var1 = gw.v;
      if (e != null && a != null) {
         LevelRenderState var10000 = v;
         if (var1 == 0) {
            if (v == null) {
               return false;
            }

            var10000 = v;
         }

         boolean var2 = var10000.entityRenderStates.contains(var0);
         if (var1 != 0) {
            return var2;
         }

         if (var2) {
            return true;
         }
      }

      return false;
   }

   public static void L() {
      l.T(bb.m());
      E = bb.m().stream().map(bd::k).filter(Objects::nonNull).toList();
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
         int var1;
         Minecraft var3;
         label25: {
            int var10000 = gw.v;
            xn var2 = xn.F();
            var1 = var10000;
            if (var2 != null) {
               var3 = var0;
               if (var1 != 0) {
                  break label25;
               }

               if (!var0.isPaused()) {
                  var2.V();
               }
            }

            var3 = var0;
         }

         if (var1 == 0) {
            if (var3.isPaused()) {
               return;
            }

            var3 = var0;
         }

         l.w(var3);
      });
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)var0 -> {
         int var10000 = gw.v;
         xo.R();
         int var1 = var10000;
         Minecraft var14 = var0;
         if (var1 == 0) {
            if (var0.level != n) {
               label119: {
                  l.v();
                  z("Scene resource cleanup", a2::p);
                  z("Refraction cleanup", mc::g);
                  xd.u();
                  hc.R();
                  xo.e();
                  sp var2 = sp.V();
                  sp var15 = var2;
                  if (var1 == 0) {
                     if (var2 == null) {
                        break label119;
                     }

                     var15 = var2;
                  }

                  var15.F$V();
               }

               label113: {
                  sc var3 = sc.K();
                  sc var16 = var3;
                  if (var1 == 0) {
                     if (var3 == null) {
                        break label113;
                     }

                     var16 = var3;
                  }

                  var16.c();
               }

               label107: {
                  s0 var4 = s0.Z();
                  s0 var17 = var4;
                  if (var1 == 0) {
                     if (var4 == null) {
                        break label107;
                     }

                     var17 = var4;
                  }

                  var17.L();
               }

               label101: {
                  xa var5 = xa.N();
                  xa var18 = var5;
                  if (var1 == 0) {
                     if (var5 == null) {
                        break label101;
                     }

                     var18 = var5;
                  }

                  var18.g();
               }

               label95: {
                  ol var6 = ol.P();
                  ol var19 = var6;
                  if (var1 == 0) {
                     if (var6 == null) {
                        break label95;
                     }

                     var19 = var6;
                  }

                  var19.e();
               }

               x2 var7 = x2.S();
               if (var1 == 0) {
                  if (var7 != null) {
                     var7.Q();
                  }

                  E.forEach(bd::clear);
                  n = var0.level;
                  v = null;
                  e = null;
                  I.z();
                  M.J();
                  O.I();
                  os.C();
                  x6.z();
               }

               label88: {
                  wu var8 = wu.k();
                  wu var20 = var8;
                  if (var1 == 0) {
                     if (var8 == null) {
                        break label88;
                     }

                     var20 = var8;
                  }

                  var20.m();
               }

               label82: {
                  xn var9 = xn.F();
                  xn var21 = var9;
                  if (var1 == 0) {
                     if (var9 == null) {
                        break label82;
                     }

                     var21 = var9;
                  }

                  var21.t();
               }

               we var10 = we.p();
               if (var1 == 0) {
                  if (var10 != null) {
                     var10.c();
                  }

                  o8.i();
                  x7.I();
                  bn.q$V();
                  h5.o();
                  aq.d();
                  k1.w();
               }

               label75: {
                  wx var11 = wx.l();
                  wx var22 = var11;
                  if (var1 == 0) {
                     if (var11 == null) {
                        break label75;
                     }

                     var22 = var11;
                  }

                  var22.d();
               }

               xm var12 = xm.N();
               if (var1 == 0) {
                  if (var12 != null) {
                     var12.B();
                  }

                  D = null;
                  ho.J();
                  ho.c();
               }

               gw.a("Render", "World changed; transient effects cleared");
            }

            var14 = var0;
         }

         if (!var14.isPaused()) {
            pt.q();
            os.L();
            I.o(1.0, (var1x, var2x) -> ha.t(var0.level, var1x, var2x));
            M.b();
            O.c();
            x2 var13 = x2.S();
            if (var13 != null) {
               z("KillFX", () -> var13.M());
            }
         }
      });
      LevelExtractionEvents.AFTER_BLOCK_OUTLINE_EXTRACTION.register((AfterBlockOutlineExtraction)(var0, var1) -> {
         int var10000 = gw.v;
         we var3 = we.p();
         int var2 = var10000;
         we var4 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.W(var0, var1);
      });
      LevelRenderEvents.BEFORE_BLOCK_OUTLINE.register((BeforeBlockOutline)(var0, var1) -> {
         int var10000 = gw.v;
         we var3 = we.p();
         int var2 = var10000;
         if (var3 != null) {
            boolean var4 = h4.T();
            if (var2 != 0) {
               return var4;
            }

            if (!var4) {
               var4 = var3.V(var1.pos(), var0.levelState());
               if (var2 != 0) {
                  return var4;
               }

               if (var4) {
                  return false;
               }
            }
         }

         return true;
      });
      LevelExtractionEvents.END_EXTRACTION.register(r2::K);
      LevelRenderEvents.AFTER_OPAQUE_TERRAIN.register((AfterOpaqueTerrain)var0 -> h4.e());
      LevelRenderEvents.BEFORE_TRANSLUCENT_TERRAIN.register((BeforeTranslucentTerrain)var0 -> h4.L(() -> W(var0)));
      LevelRenderEvents.END_MAIN.register((EndMain)var0 -> h4.i(var0, () -> b(var0)));
      bn.d();
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
         int var1;
         label117: {
            int var10001 = gw.v;
            h4.L();
            l.v();
            var1 = var10001;
            z("Scene resource cleanup", a2::p);
            z("Refraction cleanup", mc::g);
            xd.u();
            xo.e();
            xa var2 = xa.N();
            xa var10000 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  break label117;
               }

               var10000 = var2;
            }

            var10000.g();
         }

         label111: {
            ol var3 = ol.P();
            ol var13 = var3;
            if (var1 == 0) {
               if (var3 == null) {
                  break label111;
               }

               var13 = var3;
            }

            var13.A();
         }

         x2 var4 = x2.S();
         if (var1 == 0) {
            if (var4 != null) {
               var4.Q();
            }

            E.forEach(bd::clear);
            bk.V();
            aq.d();
            bn.q$V();
            h5.o();
         }

         wx var5 = wx.l();
         if (var1 == 0) {
            if (var5 != null) {
               var5.d();
            }

            os.C();
            x6.z();
         }

         label102: {
            wu var6 = wu.k();
            wu var14 = var6;
            if (var1 == 0) {
               if (var6 == null) {
                  break label102;
               }

               var14 = var6;
            }

            var14.m();
         }

         label96: {
            xn var7 = xn.F();
            xn var15 = var7;
            if (var1 == 0) {
               if (var7 == null) {
                  break label96;
               }

               var15 = var7;
            }

            var15.t();
         }

         label90: {
            we var8 = we.p();
            we var16 = var8;
            if (var1 == 0) {
               if (var8 == null) {
                  break label90;
               }

               var16 = var8;
            }

            var16.c();
         }

         label84: {
            xr var9 = xr.J();
            xr var17 = var9;
            if (var1 == 0) {
               if (var9 == null) {
                  break label84;
               }

               var17 = var9;
            }

            var17.b();
         }

         label78: {
            xx var10 = xx.z();
            xx var18 = var10;
            if (var1 == 0) {
               if (var10 == null) {
                  break label78;
               }

               var18 = var10;
            }

            var18.X();
         }

         label72: {
            xf var11 = xf.H();
            xf var19 = var11;
            if (var1 == 0) {
               if (var11 == null) {
                  break label72;
               }

               var19 = var11;
            }

            var19.q();
         }

         so var12 = so.F();
         if (var1 == 0) {
            if (var12 != null) {
               var12.w();
            }

            bb.K();
            qw.P();
            ma.U();
            gt.Y();
            bb.B();
         }

         g6 var20 = c;
         if (var1 == 0) {
            if (c == null) {
               return;
            }

            var20 = c;
         }

         var20.close();
      });
      gw.C("Render", "Shared effects initialized; depth-tested ribbons, particle pool, bloom and blur");
   }

   public static void s(LivingEntity var0) {
      int var10000 = gw.v;
      k(var0);
      x8 var2 = x8.j();
      int var1 = var10000;
      x8 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      if (var1 == 0) {
         if (!var3.isOperational()) {
            return;
         }

         var3 = var2;
      }

      var3.v(var0);
   }

   public static void k(LivingEntity var0) {
      D = var0;
      W = pt.i();
   }

   public static LivingEntity Q() {
      int var0 = gw.v;
      LivingEntity var10000 = D;
      if (var0 == 0) {
         if (D == null) {
            return null;
         }

         var10000 = D;
         if (var0 != 0) {
            return D.level() == Minecraft.getInstance().level && pt.i() - W < 3.0 ? D : null;
         }
      }

      if (!var10000.isAlive()) {
         return null;
      } else {
         return D.level() == Minecraft.getInstance().level && pt.i() - W < 3.0 ? D : null;
      }
   }

   private static void Q$V() {
      int var10000 = gw.v;
      a2.j();
      int var0 = var10000;
      mc.q();
      if (var0 == 0) {
         if (K == bk.U) {
            return;
         }

         K = bk.U;
         bg.V(bg.t);
      }

      sd.a();
   }

   private static void W(LevelRenderContext var0) {
      boolean var14 = false;
      int var1 = gw.v;
      int var10000 = K;
      if (var1 == 0) {
         if (K != bk.U) {
            L = false;
         }

         var10000 = (L ? 1 : 0);
      }

      if (var10000 == 0) {
         LevelRenderContext var12 = var0;
         if (var1 == 0) {
            if (var0.poseStack() == null) {
               return;
            }

            var12 = var0;
         }

         if (var12.levelState() == v) {
            if (Minecraft.getInstance().level == null) {
               return;
            }

            label105: {
               g6 var13 = c;
               if (var1 == 0) {
                  if (c != null) {
                     break label105;
                  }

                  var13 = new g6();
               }

               c = var13;
            }

            GpuTextureView var2 = rb.O;
            GpuTextureView var3 = rb.I;
            String var4 = a(2794, 21916);

            try {
               label95: {
                  label94: {
                     Q$V();
                     p = true;
                     EntityRenderState var5 = e;
                     var4 = a(2703, 16520);
                     o(var0, var5);
                     var4 = a(2791, -1785);
                     sd var6 = new sd(var0.poseStack(), c, var0.levelState().cameraRenderState);
                     L("Comets", var6, () -> {
                        x6.N(var6, false);
                        c.e();
                     });
                     a2.U();
                     a2.Q();
                     if (var5 != null) {
                        var14 = u;
                        if (var1 != 0) {
                           break label94;
                        }

                        if (u) {
                           break label95;
                        }
                     }

                     var14 = x6.S();
                  }

                  if (!var14) {
                     return;
                  }
               }

               a2.Y();
            } catch (RuntimeException var10) {
               L = true;
               gw.F("Render", "VisualRuntime stage=" + var4 + "; output attachments restored; retry on resource reload", var10);
            } finally {
               rb.O = var2;
               rb.I = var3;
            }

            return;
         }
      }
   }

   private static void o(LevelRenderContext var0, EntityRenderState var1) {
      int var2 = gw.v;
      EntityRenderState var10000 = var1;
      if (var2 == 0) {
         label61:
         if (var1 != null) {
            Boolean var3 = p;
            if (var2 == 0) {
               if (var3.equals(T)) {
                  break label61;
               }

               var3 = p;
            }

            label67: {
               T = var3;
               if (var2 == 0) {
                  if (!p) {
                     break label67;
                  }

                  gw.C("SelfVisuals", "Drawing before translucent terrain; glass, water and ice blend over the player");
               }

               if (var2 == 0) {
                  break label61;
               }
            }

            gw.b("SelfVisuals", "Hook before translucent terrain did not run; drawing at END_MAIN, where glass hides the player");
         }

         z("SelfVisuals outline", () -> h5.s(var0.poseStack(), var1));
         var10000 = var1;
      }

      if (var2 == 0) {
         label51:
         if (var10000 != null && a == k1.a.K) {
            double var6;
            int var4 = (var6 = Z - 0.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
            if (var2 == 0) {
               if (var4 <= 0) {
                  break label51;
               }

               var4 = (rl.c() ? 1 : 0);
            }

            if (var4 != 0) {
               z("Liquid Glass refraction", () -> mc.s("Liquid Glass", () -> {
                  try {
                     k1.r(var1, var0.poseStack(), c, k1.a.h, -1, x, true, false);
                     c.e();
                  } finally {
                     c.k$V();
                  }
               }, Z));
            }
         }

         var10000 = var1;
      }

      if (var10000 != null) {
         k1.a var5 = a;
         if (var2 == 0) {
            if (a == null) {
               return;
            }

            var5 = a;
         }

         if (var5 != k1.a.K || rl.c()) {
            z("SelfVisuals", () -> {
               long var2x = q2.W();
               k1.B(var1, var0.poseStack(), c, a, z, x, true);
               c.e();
               a2.U();
               a2.Q();
               q2.h(a(2701, -29127), var2x);
            });
         }
      }
   }

   private static void b(LevelRenderContext param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/gw.v I
      // 003: istore 1
      // 004: getstatic com/larpclient/r2.K I
      // 007: iload 1
      // 008: ifne 018
      // 00b: getstatic com/larpclient/bk.U I
      // 00e: if_icmpeq 015
      // 011: bipush 0
      // 012: putstatic com/larpclient/r2.L Z
      // 015: getstatic com/larpclient/r2.L Z
      // 018: ifne 034
      // 01b: aload 0
      // 01c: iload 1
      // 01d: ifne 029
      // 020: invokeinterface net/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext.poseStack ()Lcom/mojang/blaze3d/vertex/PoseStack; 1
      // 025: ifnull 034
      // 028: aload 0
      // 029: invokeinterface net/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext.levelState ()Lnet/minecraft/client/renderer/state/level/LevelRenderState; 1
      // 02e: getstatic com/larpclient/r2.v Lnet/minecraft/client/renderer/state/level/LevelRenderState;
      // 031: if_acmpeq 035
      // 034: return
      // 035: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 038: astore 2
      // 039: aload 2
      // 03a: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 03d: ifnonnull 041
      // 040: return
      // 041: getstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 044: iload 1
      // 045: ifne 052
      // 048: ifnonnull 055
      // 04b: new com/larpclient/g6
      // 04e: dup
      // 04f: invokespecial com/larpclient/g6.<init> ()V
      // 052: putstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 055: getstatic com/larpclient/rb.O Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 058: astore 3
      // 059: iload 1
      // 05a: getstatic com/larpclient/rb.I Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 05d: astore 4
      // 05f: sipush 2688
      // 062: sipush -20553
      // 065: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 068: astore 5
      // 06a: ifne 079
      // 06d: getstatic com/larpclient/r2.p Z
      // 070: ifeq 07d
      // 073: invokestatic com/larpclient/a2.U ()V
      // 076: invokestatic com/larpclient/a2.Q ()V
      // 079: iload 1
      // 07a: ifeq 080
      // 07d: invokestatic com/larpclient/r2.Q ()V
      // 080: getstatic com/larpclient/r2.m F
      // 083: fstore 6
      // 085: iload 1
      // 086: new com/larpclient/sd
      // 089: dup
      // 08a: aload 0
      // 08b: invokeinterface net/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext.poseStack ()Lcom/mojang/blaze3d/vertex/PoseStack; 1
      // 090: getstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 093: aload 0
      // 094: invokeinterface net/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext.levelState ()Lnet/minecraft/client/renderer/state/level/LevelRenderState; 1
      // 099: getfield net/minecraft/client/renderer/state/level/LevelRenderState.cameraRenderState Lnet/minecraft/client/renderer/state/level/CameraRenderState;
      // 09c: invokespecial com/larpclient/sd.<init> (Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/larpclient/g6;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V
      // 09f: astore 7
      // 0a1: sipush 2714
      // 0a4: sipush 15629
      // 0a7: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 0aa: astore 5
      // 0ac: invokestatic com/larpclient/module/wx.l ()Lcom/larpclient/module/wx;
      // 0af: astore 8
      // 0b1: ifne 0da
      // 0b4: aload 8
      // 0b6: ifnull 0cf
      // 0b9: sipush 2741
      // 0bc: sipush -16226
      // 0bf: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 0c2: aload 8
      // 0c4: aload 0
      // 0c5: fload 6
      // 0c7: invokedynamic run (Lcom/larpclient/module/wx;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;F)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.r (Lcom/larpclient/module/wx;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;F)V, ()V ]
      // 0cc: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 0cf: sipush 2719
      // 0d2: sipush 5518
      // 0d5: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 0d8: astore 5
      // 0da: invokestatic com/larpclient/module/oq.i ()Lcom/larpclient/module/oq;
      // 0dd: astore 9
      // 0df: aload 9
      // 0e1: iload 1
      // 0e2: ifne 0ea
      // 0e5: ifnull 110
      // 0e8: aload 9
      // 0ea: iload 1
      // 0eb: ifne 0f6
      // 0ee: invokevirtual com/larpclient/module/oq.isOperational ()Z
      // 0f1: ifeq 110
      // 0f4: aload 9
      // 0f6: invokevirtual com/larpclient/module/oq.f ()Z
      // 0f9: ifeq 110
      // 0fc: sipush 2699
      // 0ff: sipush 5063
      // 102: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 105: aload 9
      // 107: aload 0
      // 108: invokedynamic run (Lcom/larpclient/module/oq;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.p (Lcom/larpclient/module/oq;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)V, ()V ]
      // 10d: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 110: invokestatic com/larpclient/module/wu.k ()Lcom/larpclient/module/wu;
      // 113: astore 10
      // 115: aload 10
      // 117: iload 1
      // 118: ifne 120
      // 11b: ifnull 146
      // 11e: aload 10
      // 120: invokevirtual com/larpclient/module/wu.isOperational ()Z
      // 123: iload 1
      // 124: ifne 13b
      // 127: ifeq 146
      // 12a: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 12d: sipush 2716
      // 130: sipush -20656
      // 133: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 136: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 13b: iload 1
      // 13c: ifne 143
      // 13f: ifne 146
      // 142: bipush 1
      // 143: goto 147
      // 146: bipush 0
      // 147: istore 11
      // 149: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 14c: sipush 2735
      // 14f: sipush -22372
      // 152: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 155: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 15a: iload 1
      // 15b: ifne 170
      // 15e: ifne 16e
      // 161: getstatic com/larpclient/r2.I Lcom/larpclient/b8;
      // 164: invokevirtual com/larpclient/b8.Y ()Z
      // 167: iload 1
      // 168: ifne 191
      // 16b: ifne 190
      // 16e: iload 11
      // 170: iload 1
      // 171: ifne 189
      // 174: ifeq 186
      // 177: aload 10
      // 179: invokevirtual com/larpclient/module/wu.G ()Lcom/larpclient/hs;
      // 17c: invokevirtual com/larpclient/hs.c ()Z
      // 17f: iload 1
      // 180: ifne 191
      // 183: ifne 190
      // 186: invokestatic com/larpclient/l.d ()Z
      // 189: iload 1
      // 18a: ifne 191
      // 18d: ifeq 194
      // 190: bipush 1
      // 191: goto 195
      // 194: bipush 0
      // 195: invokestatic com/larpclient/aq.c (Z)V
      // 198: sipush 2749
      // 19b: sipush 30931
      // 19e: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 1a1: astore 5
      // 1a3: aload 0
      // 1a4: aload 7
      // 1a6: fload 6
      // 1a8: bipush 0
      // 1a9: invokestatic com/larpclient/r2.g (Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;Lcom/larpclient/sd;FZ)V
      // 1ac: invokestatic com/larpclient/module/xm.N ()Lcom/larpclient/module/xm;
      // 1af: astore 12
      // 1b1: aload 12
      // 1b3: ifnull 1ca
      // 1b6: sipush 2737
      // 1b9: sipush 10637
      // 1bc: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 1bf: aload 12
      // 1c1: aload 0
      // 1c2: invokedynamic run (Lcom/larpclient/module/xm;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.U (Lcom/larpclient/module/xm;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)V, ()V ]
      // 1c7: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 1ca: invokestatic com/larpclient/bb.O ()Z
      // 1cd: ifeq 1e2
      // 1d0: sipush 2798
      // 1d3: sipush 9958
      // 1d6: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 1d9: aload 0
      // 1da: invokedynamic run (Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.h (Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)V, ()V ]
      // 1df: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 1e2: getstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 1e5: invokevirtual com/larpclient/g6.e ()V
      // 1e8: sipush 2785
      // 1eb: invokestatic com/larpclient/a2.U ()V
      // 1ee: sipush -14719
      // 1f1: invokestatic com/larpclient/a2.Q ()V
      // 1f4: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 1f7: astore 5
      // 1f9: invokestatic com/larpclient/bd.C ()V
      // 1fc: getstatic com/larpclient/r2.E Ljava/util/List;
      // 1ff: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 204: astore 13
      // 206: aload 13
      // 208: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 20d: ifeq 234
      // 210: aload 13
      // 212: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 217: checkcast com/larpclient/bd
      // 21a: astore 14
      // 21c: aload 14
      // 21e: invokevirtual com/larpclient/bd.y ()Ljava/lang/String;
      // 221: aload 14
      // 223: aload 0
      // 224: invokedynamic run (Lcom/larpclient/bd;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.B (Lcom/larpclient/bd;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)V, ()V ]
      // 229: iload 1
      // 22a: ifne 243
      // 22d: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 230: iload 1
      // 231: ifeq 206
      // 234: sipush 2786
      // 237: sipush 2448
      // 23a: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 23d: aload 0
      // 23e: invokedynamic run (Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.g (Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)V, ()V ]
      // 243: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 246: sipush 2689
      // 249: getstatic com/larpclient/r2.e Lnet/minecraft/client/renderer/entity/state/EntityRenderState;
      // 24c: astore 13
      // 24e: sipush -28629
      // 251: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 254: astore 5
      // 256: getstatic com/larpclient/r2.p Z
      // 259: ifne 262
      // 25c: aload 0
      // 25d: aload 13
      // 25f: invokestatic com/larpclient/r2.o (Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;)V
      // 262: invokestatic com/larpclient/module/oi.o ()Lcom/larpclient/module/oi;
      // 265: astore 14
      // 267: invokestatic com/larpclient/module/xa.N ()Lcom/larpclient/module/xa;
      // 26a: astore 15
      // 26c: aload 15
      // 26e: ifnull 285
      // 271: sipush 2725
      // 274: sipush -31293
      // 277: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 27a: aload 15
      // 27c: aload 0
      // 27d: invokedynamic run (Lcom/larpclient/module/xa;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.u (Lcom/larpclient/module/xa;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)V, ()V ]
      // 282: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 285: invokestatic com/larpclient/module/ol.P ()Lcom/larpclient/module/ol;
      // 288: astore 16
      // 28a: aload 16
      // 28c: ifnull 2a3
      // 28f: sipush 2792
      // 292: sipush 30553
      // 295: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 298: aload 16
      // 29a: aload 0
      // 29b: invokedynamic run (Lcom/larpclient/module/ol;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.M (Lcom/larpclient/module/ol;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)V, ()V ]
      // 2a0: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 2a3: invokestatic com/larpclient/module/xn.F ()Lcom/larpclient/module/xn;
      // 2a6: astore 17
      // 2a8: iload 1
      // 2a9: invokestatic com/larpclient/module/we.p ()Lcom/larpclient/module/we;
      // 2ac: astore 18
      // 2ae: invokestatic com/larpclient/module/x2.S ()Lcom/larpclient/module/x2;
      // 2b1: astore 19
      // 2b3: sipush 2709
      // 2b6: sipush -28086
      // 2b9: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 2bc: astore 5
      // 2be: invokestatic com/larpclient/module/wm.d ()Lcom/larpclient/module/wm;
      // 2c1: astore 20
      // 2c3: ifne 2ed
      // 2c6: aload 20
      // 2c8: ifnull 2e2
      // 2cb: sipush 2708
      // 2ce: sipush 13324
      // 2d1: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 2d4: aload 20
      // 2d6: aload 7
      // 2d8: fload 6
      // 2da: invokedynamic run (Lcom/larpclient/module/wm;Lcom/larpclient/sd;F)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.c (Lcom/larpclient/module/wm;Lcom/larpclient/sd;F)V, ()V ]
      // 2df: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 2e2: sipush 2702
      // 2e5: sipush -2633
      // 2e8: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 2eb: astore 5
      // 2ed: aload 9
      // 2ef: iload 1
      // 2f0: ifne 2f8
      // 2f3: ifnull 325
      // 2f6: aload 9
      // 2f8: invokevirtual com/larpclient/module/oq.isOperational ()Z
      // 2fb: iload 1
      // 2fc: ifne 328
      // 2ff: ifeq 325
      // 302: aload 9
      // 304: invokevirtual com/larpclient/module/oq.f ()Z
      // 307: iload 1
      // 308: ifne 328
      // 30b: ifne 325
      // 30e: sipush 2696
      // 311: sipush 2770
      // 314: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 317: aload 7
      // 319: aload 9
      // 31b: aload 7
      // 31d: invokedynamic run (Lcom/larpclient/module/oq;Lcom/larpclient/sd;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.J (Lcom/larpclient/module/oq;Lcom/larpclient/sd;)V, ()V ]
      // 322: invokestatic com/larpclient/r2.L (Ljava/lang/String;Lcom/larpclient/sd;Ljava/lang/Runnable;)V
      // 325: invokestatic com/larpclient/l.b ()Z
      // 328: iload 1
      // 329: ifne 335
      // 32c: ifne 5b6
      // 32f: invokestatic com/larpclient/pt.S ()D
      // 332: invokestatic com/larpclient/r2.x (D)Z
      // 335: iload 1
      // 336: ifne 34d
      // 339: ifne 5b6
      // 33c: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 33f: sipush 2796
      // 342: sipush 10235
      // 345: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 348: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 34d: iload 1
      // 34e: ifne 363
      // 351: ifne 361
      // 354: getstatic com/larpclient/r2.I Lcom/larpclient/b8;
      // 357: invokevirtual com/larpclient/b8.s ()Z
      // 35a: iload 1
      // 35b: ifne 363
      // 35e: ifne 5b6
      // 361: iload 11
      // 363: iload 1
      // 364: ifne 38e
      // 367: ifeq 379
      // 36a: aload 10
      // 36c: invokevirtual com/larpclient/module/wu.G ()Lcom/larpclient/hs;
      // 36f: invokevirtual com/larpclient/hs.t ()Z
      // 372: iload 1
      // 373: ifne 38e
      // 376: ifne 5b6
      // 379: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 37c: sipush 2742
      // 37f: sipush -19697
      // 382: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 385: iload 1
      // 386: ifne 3ae
      // 389: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 38e: ifne 39e
      // 391: getstatic com/larpclient/r2.M Lcom/larpclient/j;
      // 394: invokevirtual com/larpclient/j.a ()Z
      // 397: iload 1
      // 398: ifne 3b3
      // 39b: ifne 5b6
      // 39e: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 3a1: iload 1
      // 3a2: ifne 3c6
      // 3a5: sipush 2693
      // 3a8: sipush 5426
      // 3ab: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 3ae: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 3b3: ifne 3c3
      // 3b6: getstatic com/larpclient/r2.O Lcom/larpclient/k5;
      // 3b9: invokevirtual com/larpclient/k5.F ()Z
      // 3bc: iload 1
      // 3bd: ifne 3d4
      // 3c0: ifne 5b6
      // 3c3: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 3c6: sipush 2797
      // 3c9: sipush -15565
      // 3cc: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 3cf: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 3d4: iload 1
      // 3d5: ifne 409
      // 3d8: ifne 3f6
      // 3db: aload 18
      // 3dd: iload 1
      // 3de: ifne 3e6
      // 3e1: ifnull 3f6
      // 3e4: aload 18
      // 3e6: aload 0
      // 3e7: invokeinterface net/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext.levelState ()Lnet/minecraft/client/renderer/state/level/LevelRenderState; 1
      // 3ec: invokevirtual com/larpclient/module/we.L (Lnet/minecraft/client/renderer/state/level/LevelRenderState;)Z
      // 3ef: iload 1
      // 3f0: ifne 409
      // 3f3: ifne 5b6
      // 3f6: getstatic com/larpclient/r2.E Ljava/util/List;
      // 3f9: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 3fe: aload 0
      // 3ff: invokedynamic test (Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, com/larpclient/r2.e (Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;Lcom/larpclient/bd;)Z, (Lcom/larpclient/bd;)Z ]
      // 404: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 409: iload 1
      // 40a: ifne 425
      // 40d: ifne 5b6
      // 410: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 413: iload 1
      // 414: ifne 435
      // 417: sipush 2715
      // 41a: sipush -3571
      // 41d: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 420: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 425: ifne 432
      // 428: invokestatic com/larpclient/module/x6.S ()Z
      // 42b: iload 1
      // 42c: ifne 447
      // 42f: ifne 5b6
      // 432: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 435: sipush 2751
      // 438: sipush -4125
      // 43b: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 43e: iload 1
      // 43f: ifne 46f
      // 442: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 447: ifne 45f
      // 44a: aload 17
      // 44c: iload 1
      // 44d: ifne 455
      // 450: ifnull 45f
      // 453: aload 17
      // 455: invokevirtual com/larpclient/module/xn.k ()Z
      // 458: iload 1
      // 459: ifne 474
      // 45c: ifne 5b6
      // 45f: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 462: iload 1
      // 463: ifne 48f
      // 466: sipush 2705
      // 469: sipush -5403
      // 46c: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 46f: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 474: ifne 48c
      // 477: aload 19
      // 479: iload 1
      // 47a: ifne 482
      // 47d: ifnull 48c
      // 480: aload 19
      // 482: invokevirtual com/larpclient/module/x2.p ()Z
      // 485: iload 1
      // 486: ifne 4a1
      // 489: ifne 5b6
      // 48c: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 48f: sipush 2707
      // 492: sipush 16644
      // 495: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 498: iload 1
      // 499: ifne 4be
      // 49c: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 4a1: ifne 4ae
      // 4a4: invokestatic com/larpclient/module/g.U ()Z
      // 4a7: iload 1
      // 4a8: ifne 4c3
      // 4ab: ifne 5b6
      // 4ae: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 4b1: sipush 2789
      // 4b4: sipush 21092
      // 4b7: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 4ba: iload 1
      // 4bb: ifne 4e0
      // 4be: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 4c3: ifne 4d0
      // 4c6: invokestatic com/larpclient/module/os.W ()Z
      // 4c9: iload 1
      // 4ca: ifne 4e5
      // 4cd: ifne 5b6
      // 4d0: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 4d3: iload 1
      // 4d4: ifne 500
      // 4d7: sipush 2734
      // 4da: sipush 17688
      // 4dd: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 4e0: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 4e5: ifne 4fd
      // 4e8: aload 14
      // 4ea: iload 1
      // 4eb: ifne 4f3
      // 4ee: ifnull 4fd
      // 4f1: aload 14
      // 4f3: invokevirtual com/larpclient/module/oi.t ()Z
      // 4f6: iload 1
      // 4f7: ifne 512
      // 4fa: ifne 5b6
      // 4fd: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 500: sipush 2721
      // 503: sipush 17209
      // 506: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 509: iload 1
      // 50a: ifne 547
      // 50d: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 512: ifne 537
      // 515: aload 13
      // 517: ifnull 537
      // 51a: getstatic com/larpclient/r2.u Z
      // 51d: iload 1
      // 51e: ifne 54c
      // 521: ifeq 537
      // 524: sipush 2736
      // 527: sipush 25899
      // 52a: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 52d: invokestatic com/larpclient/r2.k (Ljava/lang/String;)Z
      // 530: iload 1
      // 531: ifne 54c
      // 534: ifne 5b6
      // 537: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 53a: sipush 2696
      // 53d: sipush 2770
      // 540: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 543: iload 1
      // 544: ifne 574
      // 547: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 54c: ifne 564
      // 54f: aload 9
      // 551: iload 1
      // 552: ifne 55a
      // 555: ifnull 564
      // 558: aload 9
      // 55a: invokevirtual com/larpclient/module/oq.z ()Z
      // 55d: iload 1
      // 55e: ifne 579
      // 561: ifne 5b6
      // 564: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 567: iload 1
      // 568: ifne 594
      // 56b: sipush 2810
      // 56e: sipush -16013
      // 571: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 574: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 579: ifne 591
      // 57c: aload 20
      // 57e: iload 1
      // 57f: ifne 587
      // 582: ifnull 591
      // 585: aload 20
      // 587: invokevirtual com/larpclient/module/wm.D ()Z
      // 58a: iload 1
      // 58b: ifne 5a2
      // 58e: ifne 5b6
      // 591: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 594: sipush 2730
      // 597: sipush -10949
      // 59a: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 59d: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 5a2: ifne 5bc
      // 5a5: aload 16
      // 5a7: iload 1
      // 5a8: ifne 5b0
      // 5ab: ifnull 5bc
      // 5ae: aload 16
      // 5b0: invokevirtual com/larpclient/module/ol.g ()Z
      // 5b3: ifeq 5bc
      // 5b6: invokestatic com/larpclient/bk.M ()Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 5b9: goto 5bd
      // 5bc: aconst_null
      // 5bd: astore 21
      // 5bf: iload 1
      // 5c0: ifne 6e3
      // 5c3: sipush 2795
      // 5c6: sipush 25847
      // 5c9: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 5cc: astore 5
      // 5ce: aload 21
      // 5d0: ifnull 6da
      // 5d3: aload 21
      // 5d5: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getColorTextureView ()Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 5d8: putstatic com/larpclient/rb.O Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 5db: aload 21
      // 5dd: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getDepthTextureView ()Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 5e0: putstatic com/larpclient/rb.I Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 5e3: aload 0
      // 5e4: aload 7
      // 5e6: fload 6
      // 5e8: bipush 1
      // 5e9: invokestatic com/larpclient/r2.g (Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;Lcom/larpclient/sd;FZ)V
      // 5ec: aload 16
      // 5ee: iload 1
      // 5ef: ifne 5f7
      // 5f2: ifnull 611
      // 5f5: aload 16
      // 5f7: invokevirtual com/larpclient/module/ol.g ()Z
      // 5fa: ifeq 611
      // 5fd: sipush 2730
      // 600: sipush -10949
      // 603: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 606: aload 16
      // 608: aload 0
      // 609: invokedynamic run (Lcom/larpclient/module/ol;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.B (Lcom/larpclient/module/ol;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)V, ()V ]
      // 60e: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 611: aload 9
      // 613: iload 1
      // 614: ifne 61c
      // 617: ifnull 639
      // 61a: aload 9
      // 61c: invokevirtual com/larpclient/module/oq.z ()Z
      // 61f: ifeq 639
      // 622: sipush 2696
      // 625: sipush 2770
      // 628: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 62b: aload 7
      // 62d: aload 9
      // 62f: aload 7
      // 631: invokedynamic run (Lcom/larpclient/module/oq;Lcom/larpclient/sd;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.c (Lcom/larpclient/module/oq;Lcom/larpclient/sd;)V, ()V ]
      // 636: invokestatic com/larpclient/r2.L (Ljava/lang/String;Lcom/larpclient/sd;Ljava/lang/Runnable;)V
      // 639: aload 20
      // 63b: ifnull 677
      // 63e: getstatic com/larpclient/r2.A Ljava/util/Set;
      // 641: sipush 2810
      // 644: sipush -16013
      // 647: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 64a: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 64f: iload 1
      // 650: ifne 67a
      // 653: ifne 677
      // 656: aload 20
      // 658: invokevirtual com/larpclient/module/wm.D ()Z
      // 65b: iload 1
      // 65c: ifne 67a
      // 65f: ifeq 677
      // 662: sipush 2810
      // 665: sipush -16013
      // 668: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 66b: aload 20
      // 66d: aload 7
      // 66f: invokedynamic run (Lcom/larpclient/module/wm;Lcom/larpclient/sd;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.H (Lcom/larpclient/module/wm;Lcom/larpclient/sd;)V, ()V ]
      // 674: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 677: getstatic com/larpclient/r2.p Z
      // 67a: ifeq 683
      // 67d: invokestatic com/larpclient/a2.P ()Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 680: goto 684
      // 683: aconst_null
      // 684: astore 22
      // 686: aload 22
      // 688: iload 1
      // 689: ifne 691
      // 68c: ifnull 694
      // 68f: aload 22
      // 691: putstatic com/larpclient/rb.I Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 694: getstatic com/larpclient/r2.p Z
      // 697: ifeq 6af
      // 69a: sipush 2747
      // 69d: sipush -15949
      // 6a0: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 6a3: aload 7
      // 6a5: aload 7
      // 6a7: invokedynamic run (Lcom/larpclient/sd;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.y (Lcom/larpclient/sd;)V, ()V ]
      // 6ac: invokestatic com/larpclient/r2.L (Ljava/lang/String;Lcom/larpclient/sd;Ljava/lang/Runnable;)V
      // 6af: aload 13
      // 6b1: ifnull 6ce
      // 6b4: getstatic com/larpclient/r2.u Z
      // 6b7: ifeq 6ce
      // 6ba: sipush 2731
      // 6bd: sipush -9777
      // 6c0: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 6c3: aload 13
      // 6c5: aload 0
      // 6c6: invokedynamic run (Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/r2.r (Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/fabricmc/fabric/api/client/rendering/v1/level/LevelRenderContext;)V, ()V ]
      // 6cb: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 6ce: aload 3
      // 6cf: putstatic com/larpclient/rb.O Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 6d2: aload 4
      // 6d4: putstatic com/larpclient/rb.I Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 6d7: invokestatic com/larpclient/bk.r ()V
      // 6da: aload 3
      // 6db: putstatic com/larpclient/rb.O Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 6de: aload 4
      // 6e0: putstatic com/larpclient/rb.I Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 6e3: invokestatic com/larpclient/module/xa.N ()Lcom/larpclient/module/xa;
      // 6e6: astore 6
      // 6e8: aload 6
      // 6ea: iload 1
      // 6eb: ifne 6f3
      // 6ee: ifnull 6f6
      // 6f1: aload 6
      // 6f3: invokevirtual com/larpclient/module/xa.c ()V
      // 6f6: invokestatic com/larpclient/module/ol.P ()Lcom/larpclient/module/ol;
      // 6f9: astore 7
      // 6fb: aload 7
      // 6fd: iload 1
      // 6fe: ifne 706
      // 701: ifnull 709
      // 704: aload 7
      // 706: invokevirtual com/larpclient/module/ol.i ()V
      // 709: getstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 70c: iload 1
      // 70d: ifne 716
      // 710: ifnull 719
      // 713: getstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 716: invokevirtual com/larpclient/g6.E ()V
      // 719: sipush 2726
      // 71c: sipush 31700
      // 71f: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 722: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/mc.V ()V, ()V ]
      // 727: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 72a: sipush 2750
      // 72d: sipush 29754
      // 730: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 733: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/a2.u ()V, ()V ]
      // 738: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 73b: goto 823
      // 73e: astore 6
      // 740: sipush 2717
      // 743: bipush 1
      // 744: putstatic com/larpclient/r2.L Z
      // 747: sipush 12631
      // 74a: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 74d: aload 5
      // 74f: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "VisualRuntime stage=\u0001; output attachments restored; retry on resource reload" ]
      // 754: aload 6
      // 756: invokestatic com/larpclient/gw.F (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 759: aload 3
      // 75a: putstatic com/larpclient/rb.O Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 75d: aload 4
      // 75f: putstatic com/larpclient/rb.I Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 762: invokestatic com/larpclient/module/xa.N ()Lcom/larpclient/module/xa;
      // 765: astore 6
      // 767: aload 6
      // 769: iload 1
      // 76a: ifne 772
      // 76d: ifnull 775
      // 770: aload 6
      // 772: invokevirtual com/larpclient/module/xa.c ()V
      // 775: invokestatic com/larpclient/module/ol.P ()Lcom/larpclient/module/ol;
      // 778: astore 7
      // 77a: aload 7
      // 77c: iload 1
      // 77d: ifne 785
      // 780: ifnull 788
      // 783: aload 7
      // 785: invokevirtual com/larpclient/module/ol.i ()V
      // 788: getstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 78b: iload 1
      // 78c: ifne 795
      // 78f: ifnull 798
      // 792: getstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 795: invokevirtual com/larpclient/g6.E ()V
      // 798: sipush 2726
      // 79b: sipush 31700
      // 79e: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 7a1: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/mc.V ()V, ()V ]
      // 7a6: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 7a9: sipush 2750
      // 7ac: sipush 29754
      // 7af: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 7b2: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/a2.u ()V, ()V ]
      // 7b7: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 7ba: goto 823
      // 7bd: astore 23
      // 7bf: aload 3
      // 7c0: putstatic com/larpclient/rb.O Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 7c3: aload 4
      // 7c5: putstatic com/larpclient/rb.I Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 7c8: invokestatic com/larpclient/module/xa.N ()Lcom/larpclient/module/xa;
      // 7cb: astore 24
      // 7cd: aload 24
      // 7cf: iload 1
      // 7d0: ifne 7d8
      // 7d3: ifnull 7db
      // 7d6: aload 24
      // 7d8: invokevirtual com/larpclient/module/xa.c ()V
      // 7db: invokestatic com/larpclient/module/ol.P ()Lcom/larpclient/module/ol;
      // 7de: astore 25
      // 7e0: aload 25
      // 7e2: iload 1
      // 7e3: ifne 7eb
      // 7e6: ifnull 7ee
      // 7e9: aload 25
      // 7eb: invokevirtual com/larpclient/module/ol.i ()V
      // 7ee: getstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 7f1: iload 1
      // 7f2: ifne 7fb
      // 7f5: ifnull 7fe
      // 7f8: getstatic com/larpclient/r2.c Lcom/larpclient/g6;
      // 7fb: invokevirtual com/larpclient/g6.E ()V
      // 7fe: sipush 2726
      // 801: sipush 31700
      // 804: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 807: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/mc.V ()V, ()V ]
      // 80c: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 80f: sipush 2750
      // 812: sipush 29754
      // 815: invokestatic com/larpclient/r2.a (II)Ljava/lang/String;
      // 818: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/a2.u ()V, ()V ]
      // 81d: invokestatic com/larpclient/r2.z (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 820: aload 23
      // 822: athrow
      // 823: return
      // try (45 -> 660): 697 java/lang/RuntimeException
      // try (45 -> 660): 744 null
      // try (697 -> 707): 744 null
      // try (744 -> 745): 744 null
   }

   public static void H(GuiGraphicsExtractor var0) {
      if (B()) {
         sc var1 = sc.K();
         if (var1 != null) {
            z("Pets", () -> var1.E(var0));
         }
      }
   }

   private static boolean x(double var0) {
      int var2;
      xr var3;
      xx var4;
      Set var8;
      label129: {
         sp var5;
         String var10001;
         label130: {
            var3 = xr.J();
            int var10000 = gw.v;
            var4 = xx.z();
            var2 = var10000;
            var5 = sp.V();
            sc var6 = sc.K();
            s0 var7 = s0.Z();
            var8 = A;
            var10001 = "Pets";
            if (var2 == 0) {
               label106:
               if (!var8.contains(var10001)) {
                  sc var9 = var6;
                  if (var2 == 0) {
                     if (var6 == null) {
                        break label106;
                     }

                     var9 = var6;
                  }

                  boolean var10 = var9.g();
                  if (var2 != 0) {
                     return var10;
                  }

                  if (var10) {
                     return true;
                  }
               }

               var8 = A;
               var10001 = "CryptoPets";
               if (var2 != 0) {
                  break label130;
               }
            }

            label96:
            if (!var8.contains(var10001)) {
               s0 var11 = var7;
               if (var2 == 0) {
                  if (var7 == null) {
                     break label96;
                  }

                  var11 = var7;
               }

               boolean var15 = var11.M();
               if (var2 != 0) {
                  return var15;
               }

               if (var15) {
                  return true;
               }
            }

            var8 = A;
            if (var2 != 0) {
               break label129;
            }

            var10001 = "CrystalChams";
         }

         label85:
         if (!var8.contains(var10001)) {
            sp var12 = var5;
            if (var2 == 0) {
               if (var5 == null) {
                  break label85;
               }

               var12 = var5;
            }

            boolean var16 = var12.H();
            if (var2 != 0) {
               return var16;
            }

            if (var16) {
               return true;
            }
         }

         var8 = A;
      }

      if (var2 == 0) {
         label75:
         if (!var8.contains("LineGlyphs")) {
            xr var13 = var3;
            if (var2 == 0) {
               if (var3 == null) {
                  break label75;
               }

               var13 = var3;
            }

            boolean var17 = var13.Y(var0);
            if (var2 != 0) {
               return var17;
            }

            if (var17) {
               return true;
            }
         }

         var8 = A;
      }

      if (!var8.contains("PearlParticles")) {
         xx var14 = var4;
         if (var2 == 0) {
            if (var4 == null) {
               return false;
            }

            var14 = var4;
         }

         boolean var18 = var14.S(var0);
         if (var2 != 0) {
            return var18;
         }

         if (var18) {
            return true;
         }
      }

      return false;
   }

   private static void g(LevelRenderContext var0, sd var1, float var2, boolean var3) {
      java.lang.String var19 = null;
      int var10000 = gw.v;
      g6 var5 = c;
      l.u(var1, var3);
      int var4 = var10000;

      for (bd var7 : E) {
         L(var7.y(), var1, () -> var7.A(var1, var3, var0.levelState()));
         if (var4 != 0) {
            break;
         }
      }

      so var17 = so.F();
      if (!var3 && var17 != null) {
         L("SnowGround", var1, () -> var17.N(var1));
      }

      sp var18 = sp.V();
      if (var18 != null) {
         L("CrystalChams", var1, () -> var18.V(var1, var3));
      }

      sc var8 = sc.K();
      if (var8 != null) {
         L("Pets", var1, () -> var8.N(var1, var3));
      }

      label84: {
         sd var10001;
         sd var10002;
         label98: {
            s0 var9 = s0.Z();
            if (var4 == 0) {
               if (var9 != null) {
                  L("CryptoPets", var1, () -> var9.f(var1, var3));
               }

               L("EmoteProps", var1, () -> {
                  x1.A(var1, var3);
                  ru.O(var1, var3);
               });
               L("Particles", var1, () -> I.s(var1, var0.levelState().cameraRenderState.pos, var2, var3));
               var19 = "Trails";
               var10001 = var1;
               var10002 = var1;
               if (var4 != 0) {
                  break label98;
               }

               L(var19, var1, () -> M.e(var1, var2, var3));
               L("Body Trails", var1, () -> O.i(var1, var3));
            }

            if (p) {
               break label84;
            }

            var19 = "Comets";
            var10001 = var1;
            var10002 = var1;
         }

         L(var19, var10001, () -> x6.N(var10002, var3));
      }

      label73: {
         wu var10 = wu.k();
         wu var20 = var10;
         if (var4 == 0) {
            if (var10 == null) {
               break label73;
            }

            var20 = var10;
         }

         if (var20.isOperational()) {
            L("Ambient Particles", var1, () -> var10.G().W(var1, var0.levelState().cameraRenderState.pos, var2, var3));
         }
      }

      xn var11 = xn.F();
      if (var11 != null) {
         L("JumpFX", var1, () -> var11.T(var1, var3));
      }

      x2 var12 = x2.S();
      if (var12 != null) {
         L("KillFX", var1, () -> var12.A(var1, var0.poseStack(), var5, var3));
      }

      we var13 = we.p();
      if (var4 == 0) {
         if (var13 != null) {
            L("BlockOverlay", var1, () -> var13.Y(var1, var3, var0.levelState()));
         }

         L("HitZone", var1, () -> com.larpclient.module.g.V(var1, var3));
      }

      oi var14 = oi.o();
      if (var4 == 0) {
         if (var14 != null) {
            L("TargetAura", var1, () -> var14.I(var1, var2, var3));
         }

         L("GhostEcho", var1, () -> os.C(var0.poseStack(), var5, var3));
      }

      xr var15 = xr.J();
      if (var15 != null) {
         z("LineGlyphs", () -> var15.z(var0.poseStack(), var5, var0.levelState().cameraRenderState, pt.S(), var3));
      }

      xx var16 = xx.z();
      if (var4 == 0) {
         if (var16 != null) {
            z("PearlParticles", () -> var16.H(var0.poseStack(), var5, var0.levelState().cameraRenderState, pt.S(), var3));
         }

         z("Shared geometry", var5::e);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
