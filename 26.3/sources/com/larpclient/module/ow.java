package com.larpclient.module;

import com.larpclient.gr;
import com.larpclient.gw;
import com.larpclient.qe;
import com.larpclient.sk;
import com.larpclient.loader.fo;
import com.larpclient.loader.features.q8.jp;
import com.larpclient.mixin.Ui3DScreenAccessor;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public final class ow extends Module {
   private static  boolean K;
   private static Supplier<fo> I;
   private static ow a;
   private final i O = this.addSetting(new i("Screens", "Which menus open in 3D", "Inventory", "Inventory", "All Containers"));
   private final i C = this.addSetting(new i("Side", "Screen side for the menu; the camera moves over the opposite shoulder", "Right", "Right", "Left"));
   private final z D = this.addSetting(new z("Menu Angle", "Degrees the menu turns toward the center of the view", 14.0, 0.0, 45.0, 1.0));
   private final z x = this.addSetting(new z("Menu Screen Height", "On-screen menu height, tabs included, as a percent of the screen", 76.0, 30.0, 90.0, 1.0));
   private final z s = this.addSetting(new z("Camera Distance", "Camera distance behind the player in blocks", 1.1, 0.6, 4.0, 0.1));
   private final z U = this.addSetting(new z("Camera Offset", "Sideways camera offset in blocks", 0.5, 0.0, 1.5, 0.05));
   private final z u = this.addSetting(new z("Camera Height", "Camera height relative to the torso in blocks", 0.1, -0.6, 0.6, 0.05));
   private final z l = this.addSetting(new z("Camera Pitch", "Camera pitch in degrees; positive looks down", 3.0, -15.0, 40.0, 1.0));
   private final z A = this.addSetting(new z("Transition", "Camera and menu transition in milliseconds", 320.0, 0.0, 800.0, 10.0));
   private final com.larpclient.module.q i = this.addSetting(new com.larpclient.module.q("Dim Background", "Keep the vanilla darkened backdrop behind the menu", false));
   private final com.larpclient.module.q N = this.addSetting(new com.larpclient.module.q("Show HUD", "Keep the hotbar and HUD visible while a 3D menu is open", true));
   private final i e = this.addSetting(new i("Player Facing", "Where your player turns while a 3D menu is open: its own way, around to look at you, or by Player Turn. Only you see it", "Forward", "Forward", "Camera", "Custom"));
   private final z M = this.addSetting(new z("Player Turn", "Degrees your player turns from its own facing; 180 faces the camera", 180.0, -180.0, 180.0, 5.0));
   private final sk d = new sk(0.0);
   private CameraType W;
   private final fo Q;
   private static  String[] b;
   private static  String[] c;

   public ow() {
      super("3D UI", "Over the shoulder third person with your inventory floating next to you in 3D", Category.RENDER, -1);
      this.Q = K ? null : new jp();
      a = this;
      this.M.N(() -> this.e.b("Custom"));
   }

   public static ow J() {
      return a;
   }

   private boolean C() {
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      LocalPlayer var3 = var2.player;
      if (this.isRuntimeActive() && var3 != null && var2.level != null) {
         LocalPlayer var4 = var3;
         if (!var1) {
            if (!var3.isAlive()) {
               return false;
            }

            var4 = var3;
         }

         if (!var4.isSleeping() && this.c() != null) {
            var10000 = var3.isSpectator();
            if (!var1) {
               if (var10000) {
                  return false;
               }

               var10000 = qe.q();
            }

            if (!var1) {
               if (var10000) {
                  return false;
               }

               var10000 = xz.W();
            }

            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean J(Screen var1) {
      boolean var2 = wm.h;
      boolean var10000 = var1 instanceof AbstractContainerScreen;
      if (!var2) {
         label40:
         if (var10000) {
            ow var3 = this;
            if (!var2) {
               if (!this.C()) {
                  break label40;
               }

               var3 = this;
            }

            var10000 = var3.O.b("All Containers");
            if (!var2) {
               if (!var10000) {
                  var10000 = var1 instanceof InventoryScreen;
                  if (var2) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var1 instanceof CreativeModeInventoryScreen;
                     if (var2) {
                        return var10000;
                     }

                     if (!var10000) {
                        return false;
                     }
                  }
               }

               var10000 = true;
            }

            return var10000;
         }

         var10000 = false;
      }

      return var10000;
   }

   private double Z() {
      boolean var1 = this.J(getMc().gui.screen());
      double var2 = this.d.f(var1 ? 1.0 : 0.0, this.A.getValue().intValue(), sk.y.G);
      return Math.clamp(var2, 0.0, 1.0);
   }

   public static void S() {
      ow var1 = a;
      boolean var0 = wm.h;
      ow var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      var10000.F();
   }

   private void F() {
      Options var8 = null;
      boolean var1 = wm.h;
      ow var10000 = this;
      if (!var1) {
         if (!this.C()) {
            this.c("view unavailable");
            this.d.r(0.0);
            return;
         }

         var10000 = this;
      }

      label67: {
         label58: {
            double var2 = var10000.Z();
            double var9;
            int var5 = (var9 = var2 - 0.001) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
            if (!var1) {
               if (var5 > 0) {
                  break label58;
               }

               var10000 = this;
               if (var1) {
                  break label67;
               }

               var5 = (this.J(getMc().gui.screen()) ? 1 : 0);
            }

            if (var5 == 0) {
               var10000 = this;
               break label67;
            }
         }

         Options var4;
         label47: {
            label46: {
               var4 = getMc().options;
               CameraType var7 = this.W;
               if (!var1) {
                  if (this.W == null) {
                     this.W = var4.getCameraType();
                     gw.a("Camera", "3D UI view engaged from {}", this.W);
                     if (!var1) {
                        break label46;
                     }
                  }

                  var8 = var4;
                  if (var1) {
                     break label47;
                  }

                  var7 = var4.getCameraType();
               }

               if (var7 != CameraType.THIRD_PERSON_BACK) {
                  gw.a("Camera", "3D UI view yielded to perspective {}", var4.getCameraType());
                  this.W = null;
                  this.d.r(0.0);
                  return;
               }
            }

            var8 = var4;
         }

         if (!var1) {
            if (var8.getCameraType() == CameraType.THIRD_PERSON_BACK) {
               return;
            }

            var8 = var4;
         }

         var8.setCameraType(CameraType.THIRD_PERSON_BACK);
         return;
      }

      var10000.c("closed");
   }

   private void c(String var1) {
      boolean var2 = wm.h;
      if (this.W != null) {
         Options var3 = getMc().options;
         if (!var2) {
            if (var3.getCameraType() == CameraType.THIRD_PERSON_BACK) {
               var3.setCameraType(this.W);
            }

            gw.a("Camera", "3D UI view released ({}), perspective {}", var1, var3.getCameraType());
            this.W = null;
         }
      }
   }

   public ow.v t(Vec3 var1, float var2, float var3, Entity var4, float var5, float var6) {
      boolean var7 = wm.h;
      if (this.W != null && var4 != null) {
         fo var8 = this.c();
         if (var8 == null) {
            return null;
         }

         double var9 = this.Z();
         double var12;
         int var10000 = (var12 = var9 - 0.001) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
         if (!var7) {
            if (var10000 <= 0) {
               return null;
            }

            var10000 = (this.W.isFirstPerson() ? 1 : 0);
         }

         Vec3 var11 = var10000 != 0 ? var4.getPosition(var5).add(0.0, var6, 0.0) : var1;
         return var8.cameraPose(
            var11,
            var2,
            var3,
            var4,
            var5,
            (float)var9,
            this.s.getValue(),
            this.U.getValue(),
            this.u.getValue(),
            this.l.getValue().floatValue(),
            this.C.b("Right")
         );
      } else {
         return null;
      }
   }

   private fo.k j(fo var1, Entity var2, float var3) {
      boolean var4 = wm.h;
      ow var10000 = this;
      if (!var4) {
         if (this.W == null) {
            return null;
         }

         var10000 = this;
      }

      if (!var10000.e.b("Forward")) {
         Entity var8 = var2;
         if (!var4) {
            if (var2 == null) {
               return null;
            }

            var8 = var2;
         }

         if (var8 == getMc().player) {
            float var5 = (float)this.Z();
            double var10;
            int var9 = (var10 = var5 - 0.001) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (!var4) {
               if (var9 <= 0) {
                  return null;
               }

               var9 = (this.e.b("Custom") ? 1 : 0);
            }

            if (var9 != 0) {
               return new fo.k(var2.getViewYRot(var3) + this.M.getValue().floatValue(), Float.NaN, var5);
            }

            Vec3 var6 = getMc().gameRenderer.mainCamera().position();
            Vec3 var7 = var2.getEyePosition(var3);
            return var1.lookAt(var7, var6, var5);
         }
      }

      return null;
   }

   public static void R(Entity var0, LivingEntityRenderState var1, float var2) {
      ow var4;
      fo var7;
      label23: {
         var4 = a;
         boolean var3 = wm.h;
         ow var10000 = var4;
         if (!var3) {
            if (var4 == null) {
               var7 = null;
               break label23;
            }

            var10000 = var4;
         }

         var7 = var10000.c();
      }

      fo var5 = var7;
      fo.k var6 = var5 == null ? null : var4.j(var5, var0, var2);
      if (var6 != null) {
         var5.face(var6, var1);
      }
   }

   public static float i(Entity var0, float var1, float var2) {
      ow var4;
      fo var7;
      label24: {
         var4 = a;
         boolean var3 = wm.h;
         ow var10000 = var4;
         if (!var3) {
            if (var4 == null) {
               var7 = null;
               break label24;
            }

            var10000 = var4;
         }

         var7 = var10000.c();
      }

      fo var5 = var7;
      fo.k var6 = var5 == null ? null : var4.j(var5, var0, var2);
      return var6 == null ? var1 : var5.bodyYaw(var6, var1);
   }

   public static gr.p M(Screen var0) {
      gr.p var4;
      label14: {
         ow var2 = a;
         boolean var1 = wm.h;
         ow var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               var4 = null;
               break label14;
            }

            var10000 = var2;
         }

         var4 = var10000.h(var0);
      }

      gr.p var3 = var4;
      gr.I(var0, var3);
      return var3;
   }

   private gr.p h(Screen var1) {
      boolean var2 = wm.h;
      ow var10000 = this;
      if (!var2) {
         if (this.W == null) {
            return null;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.J(var1)) {
            return null;
         }

         var10000 = this;
      }

      fo var3 = var10000.c();
      if (var3 == null) {
         return null;
      }

      double var4 = this.Z();
      if (var4 <= 0.001) {
         return null;
      }

      double[] var6 = gr.T(var1);
      if (var6 == null) {
         Ui3DScreenAccessor var7 = (Ui3DScreenAccessor)var1;
         var6 = new double[]{var7.larpLeftPos(), var7.larpTopPos(), var7.larpLeftPos() + var7.larpImageWidth(), var7.larpTopPos() + var7.larpImageHeight()};
      }

      return var3.layout(var1, var6, var4, this.C.b("Right"), this.D.getValue(), this.x.getValue());
   }

   public static void d(GuiGraphicsExtractor var0, int var1, int var2) {
      ow var4 = a;
      boolean var3 = wm.h;
      Object var10000 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var10000 = var4.i.getValue();
      }

      float var5 = (Boolean)var10000 ? 1.0F : (float)(1.0 - var4.Z());
      if (!var3) {
         if (var5 <= 0.01F) {
            return;
         }

         var0.fillGradient(0, 0, var1, var2, S(-1072689136, var5), S(-804253680, var5));
      }
   }

   private static int S(int var0, float var1) {
      return Math.round((var0 >>> 24) * var1) << 24 | var0 & 16777215;
   }

   public static boolean y() {
      boolean var0;
      ow var1;
      ow var2;
      label42: {
         var1 = a;
         var0 = wm.h;
         Object var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               return false;
            }

            var2 = var1;
            if (var0) {
               break label42;
            }

            var10000 = var1.N.getValue();
         }

         if ((Boolean)var10000) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2.W == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.J(getMc().gui.screen());
      return var0 ? var3 : var3;
   }

   @Override
   public void onEnable() {
      String var2;
      String var10000;
      String var10001;
      Object[] var10002;
      label14: {
         boolean var1 = wm.h;
         var10000 = "Camera";
         var10001 = "3D UI active: screens={}, side={}, player facing={}{}";
         var10002 = new Object[]{this.O.getValue(), this.C.getValue(), this.e.getValue(), null};
         Object var10005 = this.e;
         if (!var1) {
            if (!this.e.b("Custom")) {
               var2 = "";
               break label14;
            }

            var10005 = this.M.getValue();
         }

         var2 = " " + ((Double)var10005).intValue() + " degrees";
      }

      var10002[3] = var2;
      gw.a(var10000, var10001, var10002);
   }

   @Override
   public void onDisable() {
      this.c("module inactive");
      this.d.r(0.0);
      gr.I(null, null);
   }

   private fo c() {
      boolean var1 = wm.h;
      fo var2;
      if (K) {
         var2 = I;
         if (!var1) {
            if (I == null) {
               return null;
            }

            var2 = I.get();
         }

         var2 = var2;
      } else {
         var2 = this.Q;
      }

      return var2;
   }

   public static void R(Supplier<fo> var0) {
      if (!K) {
         throw new IllegalStateException("The streamed 3D UI host requires its bootstrap marker");
      }

      I = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   public record v(double x, double y, double z, float yaw, float pitch) {
   }
}
