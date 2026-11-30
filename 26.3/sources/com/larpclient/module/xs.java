package com.larpclient.module;

import com.larpclient.loader.pk;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class xs extends Module {
   private final i Q = this.addSetting(new i("Mode", "Brightness method", "Gamma", "Gamma", "NightVision"));
   private static boolean z;
   private static  boolean s;
   private static Supplier<pk> k;
   private static Runnable y;
   private pk T;
   private final pk.v a = new pk.v() {
      @Override
      public boolean inWorld() {
         return xs.this.isInGame();
      }

      @Override
      public double gamma() {
         return (Double)xs.getMc().options.gamma().get();
      }

      @Override
      public void gamma(double var1) {
         xs.getMc().options.gamma().value = var1;
      }

      @Override
      public void nightVision(boolean var1) {
         boolean var2 = wm.h;
         boolean var10000 = xs.this.isInGame();
         if (!var2) {
            if (!var10000) {
               return;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000) {
               xs.getMc().player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, false, false, false));
               if (!var2) {
                  return;
               }
            }

            xs.getMc().player.removeEffect(MobEffects.NIGHT_VISION);
         }
      }
   };
   private static  String[] b;
   private static  String[] c;

   public xs() {
      super("Fullbright", "Makes dark places bright", Category.RENDER, -1);
   }

   @Override
   public void onEnable() {
      z = true;
   }

   @Override
   public void onTick() {
      com.larpclient.loader.pk var4 = null;
      com.larpclient.loader.pk var5 = null;
      boolean var1 = wm.h;
      boolean var10000 = this.isInGame();
      if (!var1) {
         if (!var10000) {
            return;
         }

         var10000 = s;
      }

      label46:
      if (var10000) {
         Object var3 = k;
         if (!var1) {
            if (k == null) {
               var4 = null;
               break label46;
            }

            var3 = k.get();
         }

         var4 = (pk)var3;
      } else {
         var4 = this.T;
      }

      pk var2;
      label39: {
         var2 = var4;
         if (!s) {
            var5 = var2;
            if (var1) {
               break label39;
            }

            if (var2 == null) {
               this.T = var2 = com.larpclient.loader.features.q1.f.f();
            }
         }

         var5 = var2;
      }

      if (!var1) {
         if (var5 == null) {
            return;
         }

         var5 = var2;
      }

      var5.update(this.a, this.Q.getValue());
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      z = false;
      boolean var1 = var10000;
      if (s) {
         Runnable var2 = y;
         if (!var1) {
            if (y == null) {
               return;
            }

            var2 = y;
         }

         var2.run();
         if (!var1) {
            return;
         }
      }

      xs var3 = this;
      if (!var1) {
         if (this.T == null) {
            return;
         }

         this.T.close();
         var3 = this;
      }

      var3.T = null;
   }

   public static void L(Supplier<pk> var0, Runnable var1) {
      if (!s) {
         throw new IllegalStateException("The streamed brightness host requires its bootstrap marker");
      }

      k = Objects.requireNonNull(var0);
      y = Objects.requireNonNull(var1);
   }

   public static boolean Z() {
      return z;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
