package com.larpclient.module;

import com.larpclient.g6;
import com.larpclient.gw;
import com.larpclient.loader.fx;
import com.larpclient.loader.features.q8._m;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public final class xr extends Module {
   private static  boolean o;
   private static Supplier<fx> z;
   private static Supplier<fx> I;
   private static xr O;
   private final z d = this.addSetting(new z(b(22237, 29575), b(22236, -28492), 70.0, 10.0, 200.0, 5.0));
   private final com.larpclient.module.q w = this.addSetting(new com.larpclient.module.q(b(22235, -32443), b(22238, 413), false));
   private final i T = this.addSetting(new i(b(22229, -10586), b(22228, -7286), b(22225, 16153), b(22224, 22646), b(22234, 18096), b(22226, 20744)));
   private final fx M;
   private static  String[] a;
   private static  String[] b;

   public xr() {
      super(b(22239, -31078), b(22231, -25029), Category.VISUALS, -1);
      this.M = o ? null : new _m();
      O = this;
   }

   public static xr J() {
      return O;
   }

   public void b() {
      boolean var10000 = wm.h;
      fx var2 = this.D();
      boolean var1 = var10000;
      fx var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   @Override
   public void onEnable() {
      this.b();
      gw.C(b(22232, 15963), b(22227, -28580), this.d.getValue());
   }

   @Override
   public void onDisable() {
      this.b();
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      xr var10000 = this;
      if (!var1) {
         label30:
         if (this.isRuntimeActive()) {
            var10000 = this;
            if (!var1) {
               if (!this.isInGame()) {
                  break label30;
               }

               var10000 = this;
            }

            fx var2 = var10000.H();
            fx var4 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var4 = var2;
            }

            var4.tick(this.getPlayer(), getMc().level, this.d.getValue().intValue(), this.w.getValue(), ((Integer)getMc().options.fov().get()).intValue());
            return;
         }

         var10000 = this;
      }

      var10000.b();
   }

   public boolean Y(double var1) {
      boolean var3 = wm.h;
      boolean var10000 = this.isRuntimeActive();
      if (!var3) {
         label39:
         if (var10000) {
            xr var5 = this;
            if (!var3) {
               if (!this.isInGame()) {
                  break label39;
               }

               var5 = this;
            }

            fx var4 = var5.H();
            fx var6 = var4;
            if (!var3) {
               if (var4 == null) {
                  return false;
               }

               var6 = var4;
            }

            var10000 = var6.glowing(getMc().level, var1, this.w.getValue(), this.T.getValue());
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

   public void z(PoseStack var1, g6 var2, CameraRenderState var3, double var4, boolean var6) {
      boolean var7 = wm.h;
      xr var10000 = this;
      if (!var7) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      fx var8 = var10000.H();
      fx var9 = var8;
      if (!var7) {
         if (var8 == null) {
            return;
         }

         var9 = var8;
      }

      var9.render(var1, var2, var3, getMc().level, var4, var6, this.w.getValue(), this.T.getValue());
   }

   private fx H() {
      boolean var1 = wm.h;
      fx var2;
      if (o) {
         var2 = z;
         if (!var1) {
            if (z == null) {
               return null;
            }

            var2 = z.get();
         }

         var2 = var2;
      } else {
         var2 = this.M;
      }

      return var2;
   }

   private fx D() {
      boolean var1 = wm.h;
      fx var2;
      if (o) {
         var2 = I;
         if (!var1) {
            if (I == null) {
               return null;
            }

            var2 = I.get();
         }

         var2 = var2;
      } else {
         var2 = this.M;
      }

      return var2;
   }

   public static void o(Supplier<fx> var0, Supplier<fx> var1) {
      if (!o) {
         throw new IllegalStateException(b(22230, -14161));
      }

      z = Objects.requireNonNull(var0);
      I = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
