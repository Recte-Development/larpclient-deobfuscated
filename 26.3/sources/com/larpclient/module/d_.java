package com.larpclient.module;

import com.larpclient.pk;
import com.larpclient.loader.pu;
import com.larpclient.loader.features.q5.nz;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Options;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class d_ extends Module {
   private static  boolean V;
   private static Supplier<pu> I;
   private final z B = this.addSetting(new z("Speed", "Entity speed multiplier", 2.0, 1.0, 5.0, 0.1));
   private static  String[] a;
   private static  String[] b;

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   public d_() {
      super("EntitySpeed", "Makes whatever you're riding go faster", Category.MOVEMENT, -1);
   }

   @Override
   public void onTick() {
      net.minecraft.client.Minecraft var9 = null;
      boolean var1 = d0.Q;
      boolean var10000 = this.isInGame();
      if (!var1) {
         if (!var10000) {
            return;
         }

         var10000 = pk.G();
      }

      label72: {
         if (!var1) {
            if (!var10000) {
               return;
            }

            var9 = mc;
            if (var1) {
               break label72;
            }

            var10000 = mc.player.isPassenger();
         }

         if (!var10000) {
            return;
         }

         var9 = mc;
      }

      Entity var2 = var9.player.getVehicle();
      if (var2 != null) {
         pu var3 = K();
         if (var3 != null) {
            double var4 = 0.0;
            double var6 = 0.0;
            Options var10 = mc.options;
            if (!var1) {
               if (mc.options.keyUp.isDown()) {
                  var4++;
               }

               var10 = mc.options;
            }

            if (!var1) {
               if (var10.keyDown.isDown()) {
                  var4--;
               }

               var10 = mc.options;
            }

            if (!var1) {
               if (var10.keyLeft.isDown()) {
                  var6++;
               }

               var10 = mc.options;
            }

            if (var10.keyRight.isDown()) {
               var6--;
            }

            Vec3 var8 = var3.velocity(mc.player.getYRot(), var4, var6, this.B.getValue(), var2.getDeltaMovement());
            if (var8 != null) {
               var2.setDeltaMovement(var8);
            }
         }
      }
   }

   private static pu K() {
      boolean var0 = d0.Q;
      pu var1;
      if (V) {
         var1 = I;
         if (!var0) {
            if (I == null) {
               return null;
            }

            var1 = I.get();
         }

         var1 = var1;
      } else {
         var1 = nz.g;
      }

      return var1;
   }

   public static void L(Supplier<pu> var0) {
      if (!V) {
         throw new IllegalStateException("The streamed Entity Speed host requires its bootstrap marker");
      }

      I = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
