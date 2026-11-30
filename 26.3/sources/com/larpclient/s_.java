package com.larpclient;

import com.larpclient.loader.n1;
import com.larpclient.loader.features.q8.jk;
import com.larpclient.module.Category;
import com.larpclient.module.Module;
import com.larpclient.module.x1;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public final class s_ extends Module {
   private static  boolean p;
   private static Supplier<n1> S;
   private static s_ i;
   private final n1 j;
   private final com.larpclient.module.i g;
   private final com.larpclient.module.z o;
   private int D;
   private boolean l;
   private static  String[] a;
   private static  String[] b;

   public s_() {
      super("Walk Style", "Walking animations where your knees and elbows actually bend", Category.RENDER, -1);
      this.j = p ? null : new jk();
      this.g = this.addSetting(
         new com.larpclient.module.i(
            "Style",
            "Local walking choreography",
            "Natural",
            "Natural",
            "Swagger",
            "Robot",
            "Sneaky",
            "Hands in pockets",
            "Ninja run",
            "Zombie",
            "Bouncy",
            "Runway"
         )
      );
      this.o = this.addSetting(new com.larpclient.module.z("Strength", "Animation strength in percent", 100.0, 30.0, 150.0, 5.0));
      this.D = Integer.MIN_VALUE;
      i = this;
   }

   public static s_ N() {
      return i;
   }

   @Override
   public void onTick() {
      boolean var2 = false;
      int var1 = mu.a.w;
      byte var10001 = (byte)(this.isInGame() ? 1 : 0);
      if (var1 == 0) {
         var10001 = (byte)(var10001 != 0 ? getMc().player.getId() : Integer.MIN_VALUE);
      }

      label29: {
         label33: {
            this.D = var10001;
            var2 = this.isInGame();
            if (var1 == 0) {
               if (!var2) {
                  break label33;
               }

               var2 = getMc().options.getCameraType().isFirstPerson();
            }

            if (var1 != 0) {
               break label29;
            }

            if (!var2) {
               var2 = true;
               break label29;
            }
         }

         var2 = false;
      }

      this.l = var2;
   }

   @Override
   public void onEnable() {
      this.onTick();
      gw.a(b(-22096, 19571), "Local articulated walking activated");
   }

   @Override
   public void onDisable() {
      this.D = Integer.MIN_VALUE;
   }

   public float[] H(PlayerModel var1, AvatarRenderState var2) {
      net.minecraft.client.renderer.entity.state.AvatarRenderState var6 = null;
      int var3 = mu.a.w;
      s_ var10000 = this;
      if (var3 == 0) {
         if (!this.isRuntimeActive()) {
            return null;
         }

         var10000 = this;
      }

      label70: {
         int var5 = (var10000.l ? 1 : 0);
         if (var3 == 0) {
            if ((var10000.l ? 1 : 0) == 0) {
               return null;
            }

            var6 = var2;
            if (var3 != 0) {
               break label70;
            }

            var5 = var2.id;
         }

         if (var5 != this.D) {
            return null;
         }

         var6 = var2;
      }

      if (var3 == 0) {
         if (var6.isPassenger) {
            return null;
         }

         var6 = var2;
      }

      if (var3 == 0) {
         if (var6.isFallFlying) {
            return null;
         }

         var6 = var2;
      }

      if (var3 == 0) {
         if (var6.isVisuallySwimming) {
            return null;
         }

         var6 = var2;
      }

      if (!x1.R(var6)) {
         n1 var4 = this.H();
         n1 var7 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               return null;
            }

            var7 = var4;
         }

         return var7.pose(this.g.getValue(), this.o.getValue().floatValue(), var1, var2);
      } else {
         return null;
      }
   }

   private n1 H() {
      int var1 = mu.a.w;
      n1 var2;
      if (p) {
         var2 = S;
         if (var1 == 0) {
            if (S == null) {
               return null;
            }

            var2 = S.get();
         }

         var2 = var2;
      } else {
         var2 = this.j;
      }

      return var2;
   }

   public static void R(Supplier<n1> var0) {
      if (!p) {
         throw new IllegalStateException("The streamed Walk Style host requires its bootstrap marker");
      }

      S = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
