package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.xf;
import com.larpclient.module.xp;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.gizmos.SimpleGizmoCollector;
import net.minecraft.gizmos.SimpleGizmoCollector.GizmoInstance;
import net.minecraft.util.Util;
public final class h4 {
   private static  ba D;
   private static  SimpleGizmoCollector y;
   private static md L;
   private static String u;
   private static boolean q;
   private static boolean c;
   private static boolean P;
   private static long a;
   private static long e;
   private static long l;
   private static long H;
   private static boolean V;
   private static long F;
   private static final long Y = 400L;
   private static GuiGraphicsExtractor v;
   private static List<GizmoInstance> Z;
   private static int M;
   private static boolean z;
   private static String J;
   private static  String[] b;
   private static  String[] d;

   private h4() {
   }

   public static void D() {
      String var7 = null;
      a++;
      Minecraft var1 = Minecraft.getInstance();
      int var10000 = md.n.n;
      boolean var2 = bb.H();
      int var0 = var10000;
      boolean var4 = var2;
      if (var0 == 0) {
         if (!var2) {
            u = null;
         }

         var4 = var2;
      }

      boolean var3 = var4 && var1.level != null && u == null && var1.getWindow() != null;
      if (!var3) {
         if (L != null) {
            E(var2 ? "left the world" : "module turned off");
         }

         c = false;
         q = false;
         K(false);
      } else {
         label109: {
            if (L == null) {
               k(var1);
               if (var0 == 0) {
                  break label109;
               }
            }

            u(var1);
         }

         md var5 = L;
         if (var0 == 0) {
            label94:
            if (L != null) {
               md var6 = L;
               if (var0 == 0) {
                  if (L.failure() == null && !D.c()) {
                     break label94;
                  }

                  var6 = L;
               }

               label100: {
                  if (var0 == 0) {
                     if (var6.failure() == null) {
                        var7 = "layer rendering failed";
                        break label100;
                     }

                     var6 = L;
                  }

                  var7 = "overlay presentation failed (" + var6.failure() + ")";
               }

               K(var7);
            }

            var5 = L;
         }

         label86: {
            label122: {
               q = var5 != null;
               var4 = q;
               if (var0 == 0) {
                  if (!q) {
                     break label122;
                  }

                  var4 = bb.k();
               }

               if (var0 != 0) {
                  break label86;
               }

               if (var4) {
                  var4 = true;
                  break label86;
               }
            }

            var4 = false;
         }

         label75: {
            label123: {
               c = var4;
               var4 = c;
               if (var0 == 0) {
                  if (!c) {
                     break label123;
                  }

                  var4 = bb.M();
               }

               if (var0 != 0) {
                  break label75;
               }

               if (var4) {
                  var4 = true;
                  break label75;
               }
            }

            var4 = false;
         }

         K(var4);
      }
   }

   private static void K(boolean var0) {
      int var1 = md.n.n;
      boolean var10000 = var0;
      if (var1 == 0) {
         if (var0 == pn.C()) {
            return;
         }

         pn.h(var0);
         if (var1 != 0) {
            return;
         }

         var10000 = var0;
      }

      if (var10000) {
         ArrayList var2 = new ArrayList();
         Iterator var3 = bb.m().iterator();

         while (true) {
            if (var3.hasNext()) {
               Module var4 = (Module)var3.next();
               if (var1 != 0) {
                  break;
               }

               Module var5 = var4;
               if (var1 == 0) {
                  if (!var4.isEnabled()) {
                     continue;
                  }

                  var5 = var4;
               }

               if (var1 == 0) {
                  if (!bb.B(var5)) {
                     continue;
                  }

                  var5 = var4;
               }

               var5.suspendForDisconnect();
               var2.add(var4.getName());
               if (var1 == 0) {
                  continue;
               }
            }

            gw.C("StreamProof", "Hide Everything paused scene-altering visuals for the stream: {}", var2);
            break;
         }
      } else {
         gw.C("StreamProof", "Scene-altering visuals resume");
      }
   }

   private static void k(Minecraft var0) {
      int var1 = md.n.n;

      try {
         L = md.D(var0.getWindow().handle());
         V = E(var0);
         F = 0L;
         l = Long.MAX_VALUE;
         int var6 = 0;
         if (var1 == 0) {
            P = false;
            var6 = Boolean.getBoolean("larp.streamProof.dump") ? 3 : 0;
         }

         M = var6;
         String var7 = "StreamProof";
         if (var1 == 0) {
            gw.C(var7, "Enabled; backend={}, {}, display capture exclusion={}", RenderSystem.getBackendDescription(), L.describe(), L.excludedFromDisplayCapture());
            if (L.excludedFromDisplayCapture()) {
               return;
            }

            var7 = "Stream Proof limited";
         }

         c(var7, L.limitedNotice());
      } catch (md.n var4) {
         u = var4.getMessage();
         gw.b("StreamProof", "Stream Proof unavailable: {}; the client is drawn normally", u);
         c("Stream Proof unavailable", u + ".");
      } catch (RuntimeException | UnsatisfiedLinkError var5) {
         RuntimeException var8;
         String var10000;
         String var10001;
         label32: {
            u = "overlay window could not be created";
            var10000 = "StreamProof";
            var10001 = "Stream Proof could not create its overlay window; the client is drawn normally";
            var8 = var5;
            if (var1 == 0) {
               if (!(var5 instanceof RuntimeException)) {
                  var8 = new RuntimeException(var5);
                  break label32;
               }

               var8 = var5;
            }

            RuntimeException var3 = var8;
            var8 = var3;
         }

         gw.F(var10000, var10001, var8);
         c("Stream Proof unavailable", "The capture-hidden overlay could not start; the client is drawn normally.");
      }
   }

   private static boolean E(Minecraft var0) {
      int var1 = md.n.n;
      long var2;
      int var10000 = (var2 = (SDLVideo.SDL_GetWindowFlags(var0.getWindow().handle()) & 1L) - 0L) == 0L ? 0 : (var2 < 0L ? -1 : 1);
      if (var1 == 0) {
         ;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private static void u(Minecraft var0) {
      byte var2;
      long var7;
      label44: {
         long var10001;
         label45: {
            int var10000 = md.n.n;
            var2 = (byte)(com.larpclient.DecompiledValues.byteValue(E(var0)));
            int var1 = var10000;
            long var3 = Util.getMillis();
            int var5 = var2;
            if (var1 == 0) {
               if (var2 != (byte)(V ? 1 : 0)) {
                  V = com.larpclient.DecompiledValues.bool(var2);
                  F = var3;
                  gw.C("StreamProof", "Game window {} fullscreen; recreating the overlay once it settles", var2 ? "entered" : "left");
                  return;
               }

               var7 = F;
               var10001 = 0L;
               if (var1 != 0) {
                  break label45;
               }

               long var8;
               var5 = (var8 = F - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
            }

            if ((var5 == 0)) {
               return;
            }

            var7 = var3;
            if (var1 != 0) {
               break label44;
            }

            var7 = var3 - F;
            var10001 = 400L;
         }

         if (var7 < var10001) {
            return;
         }

         var7 = 0L;
      }

      F = var7;
      L.close();
      L = null;
      k(var0);
      if (L != null) {
         gw.C("StreamProof", "Overlay recreated after the fullscreen change (fullscreen={})", Boolean.valueOf((var2 != 0)));
      }
   }

   private static void K(String var0) {
      u = var0;
      E(var0);
      c(a(28171, -15462), "The client is drawn normally again. Reason: " + var0 + ".");
   }

   private static void E(String var0) {
      label13: {
         int var1 = md.n.n;
         md var10000 = L;
         if (var1 == 0) {
            if (L == null) {
               break label13;
            }

            var10000 = L;
         }

         var10000.close();
         L = null;
      }

      D.b();
      Z = List.of();
      l = Long.MAX_VALUE;
      gw.C("StreamProof", "Disabled ({})", var0);
   }

   public static void L() {
      label17: {
         label16: {
            int var0 = md.n.n;
            pn.h(false);
            if (var0 == 0) {
               pn.g(false);
               if (L == null) {
                  break label16;
               }

               E("client shutdown");
            }

            if (var0 == 0) {
               break label17;
            }
         }

         D.b();
      }

      u = null;
   }

   public static void X() {
      D.b();
      Z = List.of();
   }

   public static boolean V() {
      return L != null;
   }

   public static String Z(boolean var0) {
      int var1 = md.n.n;
      md var10000 = L;
      if (var1 == 0) {
         if (L == null) {
            String var3 = u;
            if (var1 == 0) {
               var3 = u != null ? "Unavailable: " + u : "";
            }

            return var3;
         }

         var10000 = L;
      }

      String var2 = var10000.excludedFromDisplayCapture() ? "game, window, display" : "game, window";
      return (var0 ? "Hiding all (" : "Keeping visuals (") + var2 + ")";
   }

   private static void c(String var0, String var1) {
      try {
         bb.I(var0, var1, 6000);
      } catch (RuntimeException var3) {
      }
   }

   public static GuiGraphicsExtractor Q(GuiGraphicsExtractor var0, boolean var1, boolean var2) {
      int var3 = md.n.n;
      boolean var10000 = var1;
      if (var3 == 0) {
         var10000 = var1 ? c : q;
      }

      boolean var4 = var10000;
      return !var4 ? var0 : U();
   }

   public static GuiGraphicsExtractor E() {
      return U();
   }

   public static boolean G(Object var0) {
      int var1 = md.n.n;
      ba var10000 = D;
      if (var1 == 0) {
         if (!D.C(var0)) {
            return false;
         }

         var10000 = D;
      }

      boolean var2 = var10000.L();
      return var1 != 0 ? var2 : var2;
   }

   public static RenderTarget j(Object var0) {
      int var1 = md.n.n;
      ba var10000 = D;
      if (var1 == 0) {
         if (!D.C(var0)) {
            return null;
         }

         var10000 = D;
      }

      return var10000.f();
   }

   private static GuiGraphicsExtractor U() {
      if (H != a) {
         Minecraft var0 = Minecraft.getInstance();
         int var1 = (int)Math.round(var0.mouseHandler.getScaledXPos(var0.getWindow()));
         int var2 = (int)Math.round(var0.mouseHandler.getScaledYPos(var0.getWindow()));
         v = new GuiGraphicsExtractor(var0, D.U(), var1, var2);
         H = a;
      }

      return v;
   }

   public static GuiRenderState D(GuiRenderState var0) {
      return q ? D.U() : var0;
   }

   public static boolean p(RenderTarget var0) {
      int var10000 = md.n.n;
      RenderTarget var2 = D.f();
      int var1 = var10000;
      int var3 = (com.larpclient.DecompiledValues.integer(q));
      if (var1 == 0) {
         label33:
         if (q) {
            RenderTarget var4 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  break label33;
               }

               var4 = var2;
            }

            if (var1 != 0) {
               return com.larpclient.DecompiledValues.bool(var4.width);
            }

            label26:
            if (var4.width == var0.width) {
               var3 = var2.height;
               if (var1 == 0) {
                  if (var2.height != var0.height) {
                     break label26;
                  }

                  bk.D(bg.Q, var2, var0);
                  var3 = 1;
               }

               return com.larpclient.DecompiledValues.bool(var3);
            }
         }

         var3 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var3);
   }

   public static boolean r() {
      return q;
   }

   public static boolean A(Screen var0) {
      int var1 = md.n.n;
      boolean var10000 = q;
      if (var1 == 0) {
         if (!q) {
            return false;
         }

         var10000 = var0 instanceof ed;
      }

      return var1 != 0 ? var10000 : var10000;
   }

   public static boolean d() {
      return q;
   }

   public static boolean T() {
      return c;
   }

   public static void i(LevelRenderContext var0, Runnable var1) {
      if (!c) {
         var1.run();
      } else {
         D.P(a, () -> {
            var1.run();
            if (!Z.isEmpty()) {
               D.T(Z, var0.levelState().cameraRenderState, Minecraft.getInstance().gameRenderer.featureRenderDispatcher());
            }
         });
      }
   }

   public static void G() {
      if (c) {
         D.a(a);
      }
   }

   public static boolean S() {
      return c;
   }

   public static RenderTarget E(RenderTarget var0) {
      return c ? D.Y(a) : var0;
   }

   public static RenderTarget C(RenderTarget var0) {
      return c ? D.a(a) : var0;
   }

   public static void l() {
      if (c) {
         D.x(a, K());
      }
   }

   private static boolean K() {
      int var0;
      label43: {
         var0 = md.n.n;
         boolean var10000 = xp.U$Z();
         if (var0 == 0) {
            if (!var10000) {
               break label43;
            }

            var10000 = xp.h$xp().l();
         }

         if (var0 != 0) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      }

      xf var1 = xf.H();
      xf var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.g();
      return var0 != 0 ? var3 : var3;
   }

   public static boolean Z() {
      return c;
   }

   public static void I() {
      D.H(a);
      pn.g(true);
   }

   public static void N() {
      pn.g(false);
      D.R(a);
      D.S(true);
   }

   public static void W(Runnable var0) {
      D.C(a, var0);
   }

   public static void b() {
      D.S(false);
   }

   public static RenderTarget Q(RenderTarget var0) {
      return D.y(var0);
   }

   public static void L(Runnable var0) {
      int var1 = md.n.n;
      if (c) {
         D.z(a, var0);
         if (var1 == 0) {
            return;
         }
      }

      var0.run();
   }

   public static void e() {
      if (c) {
         D.j(a);
      }
   }

   public static void v(Runnable var0) {
      int var1 = md.n.n;
      if (c) {
         D.B(var0);
         if (var1 == 0) {
            return;
         }
      }

      var0.run();
   }

   public static List<GizmoInstance> R(List<GizmoInstance> var0) {
      List var3;
      label24: {
         label26: {
            int var1 = md.n.n;
            boolean var10000 = c;
            if (var1 == 0) {
               if (!c) {
                  return var0;
               }

               var3 = var0;
               if (var1 != 0) {
                  break label26;
               }

               var10000 = var0.isEmpty();
            }

            if (var10000) {
               var3 = List.of();
               break label24;
            }

            var3 = var0;
         }

         var3 = List.copyOf(var3);
      }

      Z = var3;
      return List.of();
   }

   public static void J() {
      long var16 = 0;
      long var14 = 0;
      int var0 = md.n.n;
      if (L == null) {
         D.B();
         Z = List.of();
      } else {
         boolean var10000;
         label148: {
            label152: {
               var10000 = c;
               if (var0 == 0) {
                  if (!c) {
                     break label152;
                  }

                  var10000 = D.j(a);
               }

               if (var0 != 0) {
                  break label148;
               }

               if (var10000) {
                  var10000 = com.larpclient.DecompiledValues.bool(1);
                  break label148;
               }
            }

            var10000 = com.larpclient.DecompiledValues.bool(0);
         }

         boolean var1;
         long var2;
         var1 = (boolean)var10000;
         var2 = e + 1L;
         var10000 = z;
         label137:
         if (var0 == 0) {
            label128:
            if (!z) {
               label154: {
                  var10000 = com.larpclient.DecompiledValues.bool(M);
                  if (var0 == 0) {
                     if (M <= 0) {
                        break label154;
                     }

                     long var18;
                     var10000 = com.larpclient.DecompiledValues.bool((var18 = var2 - 1L) == 0L ? 0 : (var18 < 0L ? -1 : 1));
                  }

                  if (var0 != 0) {
                     break label137;
                  }

                  if (var10000 == false) {
                     break label128;
                  }

                  long var19;
                  var10000 = com.larpclient.DecompiledValues.bool((var19 = var2 - 60L) == 0L ? 0 : (var19 < 0L ? -1 : 1));
                  if (var0 != 0) {
                     break label137;
                  }

                  if (var10000 == false) {
                     break label128;
                  }

                  long var20;
                  var10000 = com.larpclient.DecompiledValues.bool((var20 = var2 - 180L) == 0L ? 0 : (var20 < 0L ? -1 : 1));
                  if (var0 != 0) {
                     break label137;
                  }

                  if (var10000 == false) {
                     break label128;
                  }
               }

               var10000 = com.larpclient.DecompiledValues.bool(0);
               break label137;
            }

            var10000 = com.larpclient.DecompiledValues.bool(1);
         }

         int var4 = (com.larpclient.DecompiledValues.integer(var10000));
         var10000 = z;
         if (var0 == 0) {
            if (z) {
               z = false;
               M = Math.max(M, 1);
            }

            var10000 = com.larpclient.DecompiledValues.bool(var4);
         }

         label112: {
            label155: {
               if (var0 == 0) {
                  if (var10000 == false) {
                     break label155;
                  }

                  var10000 = D.N();
               }

               if (var0 != 0) {
                  break label112;
               }

               if (var10000 != false) {
                  var10000 = com.larpclient.DecompiledValues.bool(1);
                  break label112;
               }
            }

            var10000 = com.larpclient.DecompiledValues.bool(0);
         }

         label101: {
            int var5 = (com.larpclient.DecompiledValues.integer(var10000));
            md var6 = L;
            var10000 = com.larpclient.DecompiledValues.bool(var4);
            if (var0 == 0) {
               if (var4 == 0) {
                  var13 = var6::submit;
                  break label101;
               }

               var10000 = com.larpclient.DecompiledValues.bool(var5);
            }

            var13 = (var3, var5x, var6x, var7x) -> {
               x(var3, var5x, var6x, var7x, var10000, var1);
               var6.submit(var3, var5x, var6x, var7x);
            };
         }

         label95: {
            label156: {
               ba.u var7 = var13;
               boolean var8 = D.g(a, var2, var1, D::d, var7);
               Z = List.of();
               if (var0 == 0) {
                  if (!var8) {
                     return;
                  }

                  var14 = var2;
                  if (var0 != 0) {
                     break label156;
                  }

                  e = var2;
               }

               if (l != Long.MAX_VALUE) {
                  break label95;
               }

               var14 = var2;
            }

            l = var14;
         }

         RenderTarget var9;
         long var10001;
         label159: {
            var9 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            L.place(true, l, var9.width, var9.height);
            byte var15 = (byte)(com.larpclient.DecompiledValues.byteValue(P));
            if (var0 == 0) {
               if (P) {
                  return;
               }

               var16 = var2 - l;
               var10001 = 240L;
               if (var0 != 0) {
                  break label159;
               }

               long var21;
               var15 = (byte)((var21 = var16 - 240L) == 0L ? 0 : (var21 < 0L ? -1 : 1));
            }

            if (var15 <= 0) {
               return;
            }

            var16 = L.presentedSequence();
            var10001 = l;
         }

         long var22;
         var10000 = com.larpclient.DecompiledValues.bool((var22 = var16 - var10001) == 0L ? 0 : (var22 < 0L ? -1 : 1));
         if (var0 == 0) {
            if ((var10000 ? 1 : 0) >= 0) {
               return;
            }

            var10000 = com.larpclient.DecompiledValues.bool(1);
         }

         P = (boolean)var10000;
         gw.b("StreamProof", "Overlay has not presented a frame after {} submitted frames (presented={}, size {}x{}); read-back delivery or overlay presentation is failing", var2 - l, L.presentedSequence(), var9.width, var9.height);
      }
   }

   public static void v() {
      w(null);
   }

   public static void w(String var0) {
      z = true;
      J = var0;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void x(long var0, int var2, int var3, ByteBuffer var4, boolean var5, boolean var6) {
      String var43 = null;
      int var7 = md.n.n;
      int var10000 = M;
      if (var7 == 0) {
         if (M <= 0) {
            return;
         }

         var10000 = M - 1;
      }

      M = var10000;
      long var8 = 0L;
      long var10 = 0L;
      long var12 = 0L;
      long var14 = 0L;
      NativeImage var16 = new NativeImage(var2, var3, false);
      boolean var31 = false /* VF: Semaphore variable */;

      label272: {
         try {
            var31 = true;
            int var17 = var4.position();
            int var34 = 0;

            while (var34 < var3) {
               if (var7 != 0) {
                  var31 = false;
                  return;
               }

               int var19 = 0;

               while (true) {
                  if (var19 < var2) {
                     int var20 = var17 + (var34 * var2 + var19) * 4;
                     if (var7 != 0) {
                        break;
                     }

                     int var21;
                     int var22;
                     int var23;
                     int var24;
                     label234: {
                        label263: {
                           var21 = var4.get(var20) & 255;
                           var22 = var4.get(var20 + 1) & 255;
                           var23 = var4.get(var20 + 2) & 255;
                           var24 = var4.get(var20 + 3) & 255;
                           var10000 = var24;
                           if (var7 == 0) {
                              if (var24 == 0) {
                                 var8++;
                                 if (var7 == 0) {
                                    break label263;
                                 }
                              }

                              var10000 = var24;
                           }

                           label264: {
                              if (var7 == 0) {
                                 if (var10000 != 255) {
                                    break label264;
                                 }

                                 var10++;
                                 var10000 = var23;
                              }

                              if (var7 != 0) {
                                 break label234;
                              }

                              if (var10000 != 0) {
                                 break label263;
                              }

                              var10000 = var22;
                              if (var7 != 0) {
                                 break label234;
                              }

                              if (var22 != 0) {
                                 break label263;
                              }

                              var10000 = var21;
                              if (var7 != 0) {
                                 break label234;
                              }

                              if (var21 != 0) {
                                 break label263;
                              }

                              var14++;
                              if (var7 == 0) {
                                 break label263;
                              }
                           }

                           var12++;
                        }

                        var10000 = var24;
                     }

                     label205: {
                        if (var7 == 0) {
                           if (var10000 == 0) {
                              var10000 = 0;
                              break label205;
                           }

                           var10000 = 255;
                        }

                        var10000 = Math.min(var10000, var23 * 255 / var24);
                     }

                     int var25;
                     label199: {
                        var25 = var10000;
                        var10000 = var24;
                        if (var7 == 0) {
                           if (var24 == 0) {
                              var10000 = 0;
                              break label199;
                           }

                           var10000 = 255;
                        }

                        var10000 = Math.min(var10000, var22 * 255 / var24);
                     }

                     int var26;
                     label193: {
                        var26 = var10000;
                        var10000 = var24;
                        if (var7 == 0) {
                           if (var24 == 0) {
                              var10000 = 0;
                              break label193;
                           }

                           var10000 = 255;
                        }

                        var10000 = Math.min(var10000, var21 * 255 / var24);
                     }

                     int var27 = var10000;
                     var16.setPixelABGR(var19, var34, var24 << 24 | var27 << 16 | var26 << 8 | var25);
                     var19++;
                     if (var7 == 0) {
                        continue;
                     }
                  }

                  var34++;
                  break;
               }

               if (var7 != 0) {
                  break;
               }
            }

            Path var35 = Minecraft.getInstance().gameDirectory.toPath().resolve("screenshots");
            Files.createDirectories(var35);
            String var50 = J;
            if (var7 == 0) {
               var50 = J != null ? J : String.valueOf(var0);
            }

            String var36 = var50;
            J = null;
            Path var37 = var35.resolve("streamproof-overlay-" + var36 + ".png");
            var16.writeToFile(var37);
            long var38 = (long)var2 * var3;
            gw.C(
               "StreamProof",
               "Dumped overlay frame {} ({}x{}) to {}; transparent={}%, partial={}%, opaque={}% (opaque black={}%); interface content={}, effects layer={}",
               var0,
               var2,
               var3,
               var37,
               100L * var8 / var38,
               100L * var12 / var38,
               100L * var10 / var38,
               100L * var14 / var38,
               var5,
               var6
            );
            var31 = false;
            break label272;
         } catch (Exception var32) {
            RuntimeException var51;
            String var10001;
            label176: {
               var43 = "StreamProof";
               var10001 = "Overlay frame dump failed";
               var51 = var32;
               if (var7 == 0) {
                  if (!(var32 instanceof RuntimeException)) {
                     var51 = new RuntimeException(var32);
                     break label176;
                  }

                  var51 = var32;
               }

               RuntimeException var18 = var51;
               var51 = var18;
            }

            gw.F(var43, var10001, var51);
            var31 = false;
         } finally {
            if (var31) {
               var16.close();
            }
         }

         var16.close();
         return;
      }

      var16.close();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDLVideo { public static <T> T SDL_GetWindowFlags(Object... args) {return null;}
 }
}
