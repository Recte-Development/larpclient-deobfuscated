package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.q6;
import com.larpclient.loader.n3;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public final class jl implements n3 {
   public static  n3 Q;
   private static  String[] a;
   private static  String[] b;

   public void draw(com.larpclient.loader.n3.r var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      Camera var4 = var3.gameRenderer.mainCamera();
      Vector3f var5 = new Vector3f(0.0F, 0.0F, -1.0F).rotate(var4.rotation());
      Vec3 var6 = var4.position().add(var5.x * 0.5, var5.y * 0.5, var5.z * 0.5);
      float var7 = var3.getDeltaTracker().getGameTimeDeltaPartialTick(false);
      q6 var8 = var1.style();

      try {
         for (Entity var10 : q6.g(
            var3.level.entitiesForRendering(), var3.player, (Double)var1.range().getValue(), ((Double)var1.limit().getValue()).intValue(), var1x -> {
               int var2x = __$h.e;
               Object var10000x = var1x;
               if (var2x == 0) {
                  if (!(var1x instanceof LivingEntity)) {
                     return false;
                  }

                  var10000x = var1x;
               }

               if (var2x == 0) {
                  if (var10000x instanceof Player) {
                     if ((Boolean)var1.players().getValue()) {
                        return true;
                     }

                     return false;
                  }

                  var10000x = var1x;
               }

               if (var2x == 0) {
                  if (var10000x instanceof Enemy) {
                     if ((Boolean)var1.mobs().getValue()) {
                        return true;
                     }

                     return false;
                  }

                  var10000x = var1x;
               }

               if (var2x == 0) {
                  if (!(var10000x instanceof Animal)) {
                     return false;
                  }

                  var10000x = var1.animals().getValue();
               }

               boolean var3x = (Boolean)var10000x;
               return var2x != 0 ? var3x : var3x;
            }
         )) {
            if (var2 != 0) {
               break;
            }

            label35: {
               Entity var14 = var10;
               if (var2 == 0) {
                  if (var10 instanceof Player) {
                     var10000 = -4221441;
                     break label35;
                  }

                  var14 = var10;
               }

               var10000 = (var14 instanceof Enemy ? 1 : 0);
               if (var2 == 0) {
                  var10000 = var10000 != 0 ? -943189 : -7677757;
               }
            }

            int var11 = var10000;
            int var12 = var8.l(var11, var3.player.distanceTo(var10), (Double)var1.range().getValue(), q6.d((LivingEntity)var10), var10.getId());
            var8.B(var6, q6.B(var10, var7).add(0.0, var10.getBbHeight() * 0.5, 0.0), var12);
            if (var2 != 0) {
               break;
            }
         }
      } catch (RuntimeException var13) {
         gw.f("ESP", "Tracer overlay failed", var13);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
