package com.larpclient;

import com.larpclient.loader.f1;
import com.larpclient.loader.u0;
import com.larpclient.module.oq;
import com.larpclient.module.wm;
import com.larpclient.module.wv;
import com.larpclient.module.x3;
import com.larpclient.module.x9;
import com.mojang.blaze3d.vertex.PoseStack;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model.Simple;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.gui.pip.GuiSkinRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class ky {
   private static final int D = 15728880;
   static final float d = 1.85F;
   static final float B = 0.15F;
   static final float f = 1.4F;
   static final float b = 0.15F;
   private static boolean L;
   private static boolean r;
   private f1.d Z;
   private String c = "";
   private static int Y;
   private static u0.c V;
   private static  String[] a;
   private static  String[] e;

   static List<wm.n> u() {
      String var4 = null;
      int var10000 = p4.J;
      wm var1 = wm.d();
      int var0 = var10000;
      wm var3 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            V = null;
            return List.of();
         }

         var3 = var1;
      }

      List var2;
      boolean var7;
      boolean var10001;
      label46: {
         label50: {
            var2 = var3.N();
            var4 = "China Hat";
            var10001 = L;
            List var10002 = var2;
            if (var0 == 0) {
               if (!var2.isEmpty()) {
                  break label50;
               }

               var10002 = var1.H();
            }

            var7 = var10002.isEmpty();
            if (var0 != 0) {
               break label46;
            }

            if (!var7) {
               var7 = true;
               break label46;
            }
         }

         var7 = false;
      }

      L = I(var4, var10001, var7);
      List var5 = var2;
      if (var0 == 0) {
         label32:
         if (var2.isEmpty()) {
            u0.c var6 = V;
            if (var0 == 0) {
               if (V == null) {
                  break label32;
               }

               var6 = var1.w(V, 0);
            }

            V = var6;
         }

         var5 = var2;
      }

      return var5;
   }

   static oq.q D() {
      String var4 = null;
      int var10000 = p4.J;
      oq var1 = oq.i();
      int var0 = var10000;
      oq var3 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return null;
         }

         var3 = var1;
      }

      oq.q var2;
      boolean var5;
      label25: {
         label24: {
            var2 = var3.l();
            var4 = "Wings";
            oq.q var10002 = var2;
            if (var0 == 0) {
               if (var2 != null) {
                  break label24;
               }

               var10002 = var1.K();
            }

            if (var10002 != null) {
               var5 = true;
               break label25;
            }
         }

         var5 = false;
      }

      r = I(var4, r, var5);
      return var2;
   }

   private static boolean I(String var0, boolean var1, boolean var2) {
      int var3 = p4.J;
      boolean var10000 = var2;
      if (var3 == 0) {
         if (var2 != var1) {
            gw.C(
               "Menu",
               var2
                  ? "Account model leaves out " + var0 + "; its implementation is not attached, so the body shows without it"
                  : "Account model wears " + var0 + " again; its implementation is attached"
            );
         }

         var10000 = var2;
      }

      return var10000;
   }

   static boolean Y() {
      int var0;
      label32: {
         int var10000 = p4.J;
         x9 var1 = x9.T();
         var0 = var10000;
         x9 var2 = var1;
         if (var0 == 0) {
            if (var1 == null) {
               break label32;
            }

            var2 = var1;
         }

         boolean var3 = var2.P();
         if (var0 != 0) {
            return var3;
         }

         if (var3) {
            return true;
         }
      }

      boolean var4 = u().stream().anyMatch(wm.n::hidesHead);
      return var0 != 0 ? var4 : var4;
   }

   static pb P() {
      int var10000 = p4.J;
      x9 var1 = x9.T();
      int var0 = var10000;
      x9 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return null;
         }

         var2 = var1;
      }

      return var2.f();
   }

   static double A(List<wm.n> var0, oq.q var1) {
      double var3 = 0.0;
      int var2 = p4.J;
      Iterator var5 = var0.iterator();

      double var10000;
      while (true) {
         if (var5.hasNext()) {
            wm.n var6 = (wm.n)var5.next();
            var10000 = Math.max(var3, var6.rise() + 0.05);
            if (var2 != 0) {
               break;
            }

            var3 = var10000;
            if (var2 == 0) {
               continue;
            }
         }

         if (var1 != null) {
            var3 = Math.max(var3, (var1.dragon() ? 0.15F : 0.15F) * var1.size());
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   static double h(List<wm.n> var0, oq.q var1) {
      int var10000 = p4.J;
      double var3 = 0.0;
      Iterator var5 = var0.iterator();
      int var2 = var10000;

      while (true) {
         if (var5.hasNext()) {
            wm.n var6 = (wm.n)var5.next();
            if (var2 != 0) {
               break;
            }

            var3 = Math.max(var3, var6.radius() + 0.05);
            if (var2 == 0) {
               continue;
            }
         }

         if (var1 != null) {
            var3 = Math.max(var3, (var1.dragon() ? 1.4F : 1.85F) * var1.size());
         }
         break;
      }

      return var3;
   }

   static PlayerSkin F(UUID var0, PlayerSkin var1) {
      int var2;
      PlayerSkin var3;
      label24: {
         int var10000 = p4.J;
         var3 = mz.l(var0, var1);
         x3 var4 = x3.O();
         var2 = var10000;
         x3 var6 = var4;
         if (var2 == 0) {
            if (var4 == null) {
               break label24;
            }

            var6 = var4;
         }

         var3 = var6.N(var3);
      }

      wv var5 = wv.v();
      wv var7 = var5;
      if (var2 == 0) {
         if (var5 == null) {
            return var3;
         }

         var7 = var5;
      }

      return var7.v(var3);
   }

   static void u(AvatarRenderState var0, p4.q var1) {
      float var2 = var1.walkSpeed() / 4.0F;
      var0.capeLean = Math.clamp(var2 * 300.0F, 0.0F, 150.0F);
      var0.capeLean2 = 0.0F;
      float var3 = var1.walkPosition() * 0.15F;
      float var4 = Math.min(0.1F, var2);
      var0.capeFlap = (float)Math.sin(var3 * 6.0F) * 32.0F * var4;
   }

   static Identifier w(PlayerSkin var0) {
      return var0.cape() != null && Minecraft.getInstance().options.isModelPartEnabled(PlayerModelPart.CAPE) ? var0.cape().texturePath() : null;
   }

   ky.a s(Identifier var1, List<wm.n> var2, oq.q var3, p4.q var4, PlayerCapeModel var5) {
      return this.Q(var1, var2, var3, false, null, var4, var5);
   }

   ky.a Q(Identifier var1, List<wm.n> var2, oq.q var3, boolean var4, pb var5, p4.q var6, PlayerCapeModel var7) {
      com.larpclient.loader.f1.d var16 = null;
      java.lang.String var18 = null;
      String var19 = null;
      oq.q var20 = null;
      int var21 = 0;
      int var23 = 0;
      String var25 = null;
      Object var28 = null;
      int var32 = 0;
      pb var35 = null;
      int var8 = p4.J;
      if (var7 == null) {
         var1 = null;
      }

      float var9;
      f1.d var24;
      label190: {
         var9 = var6.ageInTicks();
         oq var10 = oq.i();
         oq var10001 = var10;
         if (var8 == 0) {
            if (var10 == null) {
               var24 = null;
               break label190;
            }

            var10001 = var10;
         }

         var24 = var10001.f(this.Z);
      }

      f1.n var17;
      label194: {
         this.Z = var24;
         ky var10000 = this;
         if (var8 == 0) {
            if (this.Z == null) {
               var17 = null;
               break label194;
            }

            var10000 = this;
         }

         boolean var29;
         float var10002;
         label178: {
            label195: {
               var16 = var10000.Z;
               var10002 = var6.walkSpeed();
               oq.q var10003 = var3;
               if (var8 == 0) {
                  if (var3 == null) {
                     break label195;
                  }

                  var10003 = var3;
               }

               var29 = var10003.dragon();
               if (var8 != 0) {
                  break label178;
               }

               if (var29) {
                  var29 = true;
                  break label178;
               }
            }

            var29 = false;
         }

         var17 = var16.advance(var9, var10002, var29);
      }

      f1.n var11 = var17;
      if (var11 == null) {
         var3 = null;
      }

      String var12;
      String var27;
      label164: {
         var12 = var2.isEmpty() ? "none" : String.join("+", var2.stream().map(wm.n::label).toList());
         var18 = String.valueOf(var1 == null ? "-" : var1);
         oq.q var26 = var3;
         if (var8 == 0) {
            if (var3 == null) {
               var27 = "-";
               break label164;
            }

            var26 = var3;
         }

         var27 = var26.dragon() ? "dragon" : "luminous";
      }

      Serializable var31;
      label158: {
         pb var10004 = var5;
         if (var8 == 0) {
            if (var5 == null) {
               var31 = "-";
               break label158;
            }

            var10004 = var5;
         }

         var31 = var10004.legs();
      }

      label196: {
         String var13 = var18 + "|" + var12 + "|" + var27 + "|" + var4 + "|" + var31;
         if (var8 == 0) {
            if (var13.equals(this.c)) {
               break label196;
            }

            this.c = var13;
         }

         String var33;
         label145: {
            var19 = "Menu";
            var25 = "Account model cosmetics: cape={}, hats={}, wings={}, headless={}, korblox={}";
            var28 = new Object[]{var1 == null ? "none" : var1, var12, null, null, null};
            oq.q var10005 = var3;
            if (var8 == 0) {
               if (var3 == null) {
                  var33 = "none";
                  break label145;
               }

               var10005 = var3;
            }

            var33 = var10005.dragon() ? "Ender Dragon" : "Luminous";
         }

         Object[] var30;
         label139: {
            label197: {
               var28[2] = var33;
               var30 = var28;
               var32 = 3;
               boolean var34 = var4;
               if (var8 == 0) {
                  var28[3] = var4;
                  var30 = var28;
                  var32 = 4;
                  if (var5 == null) {
                     var33 = "none";
                     break label139;
                  }

                  var35 = var5;
                  if (var8 != 0) {
                     break label197;
                  }

                  var34 = var5.right();
               }

               if (var34) {
                  var35 = var5;
                  if (var8 != 0) {
                     break label197;
                  }

                  if (var5.left()) {
                     var33 = "both legs";
                     break label139;
                  }
               }

               var35 = var5;
            }

            var33 = var35.right() ? "right leg" : "left leg";
         }

         var30[var32] = var33;
         gw.C(var19, var25, var28);
      }

      label123: {
         if (var1 == null && var2.isEmpty()) {
            var20 = var3;
            if (var8 != 0) {
               break label123;
            }

            if (var3 == null && !var4 && var5 == null) {
               return null;
            }
         }

         var20 = var3;
      }

      label116: {
         if (var8 == 0) {
            if (var20 == null) {
               var21 = 0;
               break label116;
            }

            var20 = var3;
         }

         var21 = oq.z(var20.first(), var3.second(), var9 / 20.0);
      }

      int var14;
      label110: {
         var14 = var21;
         oq.q var22 = var3;
         if (var8 == 0) {
            if (var3 == null) {
               var23 = 0;
               break label110;
            }

            var22 = var3;
         }

         var23 = oq.T(var22.first(), var3.second(), var9 / 20.0);
      }

      int var15 = var23;
      return new ky.a(var7, var1, var2, var3, var14, var15, var3 == null ? null : var11, var9, var4, var5);
   }

   public static void f(GuiSkinRenderState var0, Matrix4fc var1, PoseStack var2, SubmitNodeCollector var3) {
      int var10000 = p4.J;
      Simple var6 = var0.playerModel();
      int var4 = var10000;
      Simple var11 = var6;
      if (var4 == 0) {
         if (!(var6 instanceof s)) {
            return;
         }

         var11 = var6;
      }

      s var5;
      label47: {
         var5 = (s)var11;
         s var12 = var5;
         if (var4 == 0) {
            if (var5.Y() != null) {
               break label47;
            }

            var12 = var5;
         }

         if (var12.w() == null) {
            return;
         }
      }

      int var10 = bk.U;
      if (Y != var10) {
         ky.a var7 = var5.Y();

         try {
            if (var7 != null) {
               p(var5, var7, var1, var2, var3);
            }

            s var13 = var5;
            if (var4 == 0) {
               if (var5.w() == null) {
                  return;
               }

               var13 = var5;
            }

            var13.w().P(var1, var3);
         } catch (RuntimeException var9) {
            Y = var10;
            gw.F("Menu", "Account model cosmetics submission failed; body only until resource reload", var9);
         }
      }
   }

   private static void p(s var0, ky.a var1, Matrix4fc var2, PoseStack var3, SubmitNodeCollector var4) {
      com.larpclient.loader.p0.s var15 = null;
      int var5 = p4.J;
      ky.a var10000 = var1;
      if (var5 == 0) {
         if (var1.cape() != null) {
            var4.submitModel(var1.capeModel(), var0.Z(), var3, RenderTypes.entitySolid(var1.cape()), 15728880, OverlayTexture.NO_OVERLAY, 0);
         }

         var10000 = var1;
      }

      label61: {
         pb var6 = var10000.korblox();
         pb var12 = var6;
         if (var5 == 0) {
            if (var6 == null) {
               break label61;
            }

            var12 = var6;
         }

         if (var5 == 0) {
            if (var12.right()) {
               x9.D(var3, var4, var0.K(), var6, 15728880, OverlayTexture.NO_OVERLAY, false);
            }

            var12 = var6;
         }

         if (var12.left()) {
            x9.D(var3, var4, var0.p(), var6, 15728880, OverlayTexture.NO_OVERLAY, true);
         }
      }

      label51: {
         oq.q var7;
         label50: {
            label49: {
               var7 = var1.wings();
               oq.q var13 = var7;
               if (var5 == 0) {
                  if (var7 == null) {
                     break label49;
                  }

                  var13 = var7;
               }

               if (var13.dragon()) {
                  var10000 = var1;
                  if (var5 != 0) {
                     break label50;
                  }

                  if (var1.wingFrame() != null) {
                     var10000 = var1;
                     break label50;
                  }
               }
            }

            var15 = null;
            break label51;
         }

         var15 = var10000.wingFrame().dragon(var7.size(), var7.dragonColor(), 15728880);
      }

      com.larpclient.loader.p0.s var8 = var15;
      if (var8 != null) {
         PoseStack var9 = new PoseStack();
         var9.last().set(var3.last());
         var0.G().translateAndRotate(var9);
         var4.order(1).submitCustomGeometry(var9, var8.type(), (var1x, var2x) -> var8.emitter().r(var1x, var2x));
      }

      ky.l var11 = new ky.l();
      k(var11, var0, new Matrix4f(var2).invert().mul(var3.last().pose()), var1);
      PoseStack var10 = new PoseStack();
      var10.last().pose().set(var2);
      var11.A(var4, var10, 2);
   }

   static void k(ky.l var0, s var1, Matrix4f var2, ky.a var3) {
      int var4 = p4.J;
      ky.a var10000 = var3;
      if (var4 == 0) {
         if (!var3.hats().isEmpty()) {
            PoseStack var5 = new PoseStack();
            var5.last().pose().set(var2);
            var1.o().translateAndRotate(var5);
            D(var0, var2, var5.last().pose(), var3.hats(), var3.age() / 20.0, e());
         }

         var10000 = var3;
      }

      oq.q var7 = var10000.wings();
      oq.q var8 = var7;
      if (var4 == 0) {
         if (var7 == null) {
            return;
         }

         var8 = var7;
      }

      if (!var8.dragon() && var3.wingFrame() != null) {
         PoseStack var6 = new PoseStack();
         var6.last().pose().set(var2);
         var1.G().translateAndRotate(var6);
         var3.wingFrame().luminous(var0, var6.last().pose(), var3.age(), var7.size(), var3.primary(), var3.secondary());
      }
   }

   private static u0.c e() {
      u0.c var3;
      label14: {
         int var10000 = p4.J;
         wm var1 = wm.d();
         int var0 = var10000;
         wm var2 = var1;
         if (var0 == 0) {
            if (var1 == null) {
               var3 = null;
               break label14;
            }

            var2 = var1;
         }

         var3 = var2.w(V, 0);
      }

      V = var3;
      return V;
   }

   static u0.c H(u0.c var0, int var1) {
      int var10000 = p4.J;
      wm var3 = wm.d();
      int var2 = var10000;
      wm var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4.w(var0, var1);
   }

   static void D(ky.l var0, Matrix4f var1, Matrix4f var2, List<wm.n> var3, double var4, u0.c var6) {
      int var10000 = p4.J;
      wm var8 = wm.d();
      int var7 = var10000;
      wm var9 = var8;
      if (var7 == 0) {
         if (var8 == null) {
            return;
         }

         var9 = var8;
      }

      var9.e(var0, var1, var2, var3, var4, var6);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record a(
      PlayerCapeModel capeModel,
      Identifier cape,
      List<wm.n> hats,
      oq.q wings,
      int primary,
      int secondary,
      f1.n wingFrame,
      float age,
      boolean headless,
      pb korblox
   ) {
      float walking() {
         int var1 = p4.J;
         ky.a var10000 = this;
         if (var1 == 0) {
            if (this.wingFrame == null) {
               return 0.0F;
            }

            var10000 = this;
         }

         return var10000.wingFrame.walking();
      }
   }

   interface j {
      void P(Matrix4fc var1, SubmitNodeCollector var2);
   }

   static final class l implements com.larpclient.loader.p0 {
      private final List<ky.l.t> q = new ArrayList<>();
      private final List<ky.l.g> l = new ArrayList<>();
      private final List<com.larpclient.loader.p0.s> G = new ArrayList<>();
      private final List<com.larpclient.loader.p0.s> p = new ArrayList<>();
      private final Vector3f W = new Vector3f();
      private h0.q x = ((h0.q)null).m;
      private h0.q F;
      private boolean U;
      private boolean V;
      private float[] D = new float[768];
      private int[] m = new int[256];
      private int X;

      @Override
      public void blend(h0.q var1) {
         this.x = var1;
      }

      @Override
      public void solid(boolean var1) {
         this.U = var1;
      }

      @Override
      public Vector3f viewer(Matrix4f var1, Vector3f var2) {
         int var3 = p4.J;
         Vector3f var10000 = new Matrix4f(var1).invert().transformPosition(var2.set(0.0F, 0.0F, 1000.0F));
         if (var3 == 0) {
            if (var2.z > 0.0F) {
               new Matrix4f(var1).invert().transformPosition(var2.set(0.0F, 0.0F, -1000.0F));
            }

            var10000 = var2;
         }

         return var10000;
      }

      @Override
      public void coin(int var1, Matrix4f var2) {
         this.l.add(new ky.l.g(var1, var2));
      }

      @Override
      public void submit(com.larpclient.loader.p0.g var1, com.larpclient.loader.p0.s var2) {
         (var1 == com.larpclient.loader.p0.g.p ? this.G : this.p).add(var2);
      }

      @Override
      public void modelVertex(Matrix4f var1, float var2, float var3, float var4, int var5) {
         var1.transformPosition(var2, var3, var4, this.W);
         this.vertex(this.W.x, this.W.y, this.W.z, var5);
      }

      @Override
      public void vertex(double var1, double var3, double var5, int var7) {
      int var9 = 0;
         ky.l var10;
         label33: {
            label34: {
               int var8;
               label29: {
                  var8 = p4.J;
                  var10 = this;
                  if (var8 == 0) {
                     if (this.F == this.x) {
                        var9 = (this.V ? 1 : 0);
                        if (var8 != 0) {
                           break label34;
                        }

                        if (this.V == this.U) {
                           break label29;
                        }
                     }

                     this.c();
                     this.F = this.x;
                     var10 = this;
                  }

                  var10.V = this.U;
               }

               var10 = this;
               if (var8 != 0) {
                  break label33;
               }

               var9 = this.X;
            }

            if (var9 == this.m.length) {
               this.m = Arrays.copyOf(this.m, this.X * 2);
               this.D = Arrays.copyOf(this.D, this.X * 6);
            }

            this.D[this.X * 3] = (float)var1;
            this.D[this.X * 3 + 1] = (float)var3;
            this.D[this.X * 3 + 2] = (float)var5;
            var10 = this;
         }

         var10.m[this.X++] = var7;
      }

      @Override
      public void ribbon(Vec3 var1, Vec3 var2, double var3, int var5, int var6) {
         double var8 = var2.x - var1.x;
         int var7 = p4.J;
         double var10 = var2.y - var1.y;
         double var12 = var2.z - var1.z;
         double var10000 = var8;
         double var10001 = var8;
         if (var7 == 0) {
            if (var8 * var8 + var10 * var10 + var12 * var12 < 1.0E-10) {
               return;
            }

            var10000 = var8;
            var10001 = var10;
         }

         double var14;
         label32: {
            var14 = Math.hypot(var10000, var10001);
            var10000 = var14;
            if (var7 == 0) {
               if (var14 < 1.0E-8) {
                  var10000 = 0.5;
                  break label32;
               }

               var10000 = var10 / var14;
            }

            var10000 /= 2.0;
         }

         double var16;
         label26: {
            var16 = var10000;
            var10000 = var14;
            if (var7 == 0) {
               if (var14 < 1.0E-8) {
                  var10000 = 0.0;
                  break label26;
               }

               var10000 = -var8 / var14;
            }

            var10000 /= 2.0;
         }

         double var18 = var10000;
         this.vertex(var1.x + var16 * var3, var1.y + var18 * var3, var1.z, var5);
         this.vertex(var2.x + var16 * var3, var2.y + var18 * var3, var2.z, var6);
         this.vertex(var2.x - var16 * var3, var2.y - var18 * var3, var2.z, var6);
         this.vertex(var1.x - var16 * var3, var1.y - var18 * var3, var1.z, var5);
      }

      List<Vector3f> y() {
         int var10000 = p4.J;
         this.c();
         int var1 = var10000;
         ArrayList var2 = new ArrayList();

         for (ky.l.t var4 : this.q) {
            int var5 = 0;

            while (true) {
               if (var5 < var4.colors.length) {
                  var2.add(new Vector3f(var4.points[var5 * 3], var4.points[var5 * 3 + 1], var4.points[var5 * 3 + 2]));
                  if (var1 != 0) {
                     break;
                  }

                  var5++;
                  if (var1 == 0) {
                     continue;
                  }
               }

               if (var1 != 0) {
                  return var2;
               }
               break;
            }
         }

         return var2;
      }

      private void c() {
         ky.l var10000;
         int var1 = p4.J;
         var10000 = this;
         label17:
         if (var1 == 0) {
            if (this.F != null) {
               var10000 = this;
               if (var1 != 0) {
                  break label17;
               }

               if (this.X > 0) {
                  this.q.add(new ky.l.t(this.F, this.V, Arrays.copyOf(this.D, this.X * 3), Arrays.copyOf(this.m, this.X)));
               }
            }

            var10000 = this;
         }

         var10000.X = 0;
      }

      void A(SubmitNodeCollector var1, PoseStack var2, int var3) {
      net.minecraft.client.renderer.OrderedSubmitNodeCollector var19 = null;
         int var10000 = p4.J;
         this.c();
         int var4 = var10000;
         Iterator var5 = this.G.iterator();

         while (true) {
            if (var5.hasNext()) {
               com.larpclient.loader.p0.s var6 = (com.larpclient.loader.p0.s)var5.next();
               var1.order(var3++).submitCustomGeometry(var2, var6.type(), (var1x, var2x) -> var6.emitter().r(var1x, var2x));
               if (var4 != 0) {
                  break;
               }

               if (var4 == 0) {
                  continue;
               }
            }

            this.G.clear();
            break;
         }

         boolean[] var13 = new boolean[]{true, false};
         int var15 = var13.length;
         int var7 = 0;

         while (true) {
            if (var7 < var15) {
               boolean var8 = var13[var7];
               if (var4 != 0) {
                  break;
               }

               Iterator var9 = this.q.iterator();

               label83: {
                  label102: {
                     while (true) {
                        if (var9.hasNext()) {
                           ky.l.t var10 = (ky.l.t)var9.next();
                           if (var4 != 0) {
                              break;
                           }

                           if (var10.solid != var8) {
                              continue;
                           }

                           RenderType var22;
                           label76: {
                              var19 = var1.order(var3++);
                              ky.l.t var21 = var10;
                              if (var4 == 0) {
                                 if (var10.solid) {
                                    var22 = sd.m$RenderType();
                                    break label76;
                                 }

                                 var21 = var10;
                              }

                              var22 = sd.M(var21.blend);
                           }

                           var19.submitCustomGeometry(
                              var2,
                              var22,
                              (var1x, var2x) -> {
                                 int var4x = 0;
                                 int var3x = p4.J;

                                 while (var4x < var10.colors.length) {
                                    var2x.addVertex(var1x, var10.points[var4x * 3], var10.points[var4x * 3 + 1], var10.points[var4x * 3 + 2])
                                       .setColor(var10.colors[var4x]);
                                    var4x++;
                                    if (var3x != 0) {
                                       break;
                                    }
                                 }
                              }
                           );
                           if (var4 == 0) {
                              continue;
                           }
                        }

                        if (!var8) {
                           break label102;
                        }
                        break;
                     }

                     q.z var17 = be.B();
                     if (var4 != 0) {
                        break label83;
                     }

                     if (var17 != null) {
                        for (ky.l.g var11 : this.l) {
                           if (var4 != 0) {
                              break label83;
                           }

                           be.s var12 = be.e.get(var11.coin());
                           var1.order(var3++)
                              .submitCustomGeometry(
                                 var2,
                                 var12.type(),
                                 (var2x, var3x) -> {
                                    Matrix4f var5x = new Matrix4f(var2x.pose()).mul(var11.transform());
                                    int var10000x = p4.J;
                                    float[] var6x = var17.vertices();
                                    int[] var7x = var17.colors();
                                    int var8x = 0;
                                    int var4x = var10000x;

                                    while (var8x < var7x.length) {
                                       var3x.addVertex(var5x, var6x[var8x * 5], var6x[var8x * 5 + 1], var6x[var8x * 5 + 2])
                                          .setUv(var6x[var8x * 5 + 3], var6x[var8x * 5 + 4])
                                          .setColor(var7x[var8x]);
                                       var8x++;
                                       if (var4x != 0) {
                                          break;
                                       }
                                    }
                                 }
                              );
                           if (var4 != 0) {
                              break;
                           }
                        }
                     }
                  }

                  var7++;
               }

               if (var4 == 0) {
                  continue;
               }
            }

            this.q.clear();
            this.l.clear();
            break;
         }

         var5 = this.p.iterator();

         while (true) {
            if (var5.hasNext()) {
               com.larpclient.loader.p0.s var16 = (com.larpclient.loader.p0.s)var5.next();
               if (var4 != 0) {
                  break;
               }

               var1.order(var3++).submitCustomGeometry(var2, var16.type(), (var1x, var2x) -> var16.emitter().r(var1x, var2x));
               if (var4 == 0) {
                  continue;
               }
            }

            this.p.clear();
            break;
         }
      }

      private record g(int coin, Matrix4f transform) {
      }

      private record t(h0.q blend, boolean solid, float[] points, int[] colors) {
      }
   }
}
