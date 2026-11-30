package com.larpclient.loader.features.q3;

import com.larpclient.h_;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class rq {
   private static LocalPlayer o;
   private static BlockHitResult E;
   private static BooleanSupplier a;
   private static int e;
   private static boolean K;
   private static int V = -1;

   public static void t(Minecraft var0, BlockHitResult var1, BooleanSupplier var2) {
      BlockHitResult var4 = null;
      LocalPlayer var10000;
      boolean var3 = iq.Mk;
      var10000 = o;
      label25:
      if (!var3) {
         label23: {
            if (o == var0.player) {
               var4 = E;
               if (var3) {
                  break label23;
               }

               if (E != null) {
                  var10000 = var0.player;
                  if (var3) {
                     break label25;
                  }

                  if (var0.player.tickCount - e <= 5) {
                     return;
                  }
               }
            }

            o = var0.player;
            var4 = var1;
         }

         E = var4;
         a = var2;
         var10000 = o;
      }

      e = var10000.tickCount;
      K = false;
      V = -1;
   }

   private static boolean e(LocalPlayer var0) {
      boolean var1 = iq.Mk;
      if (var0 == o && E != null) {
         LocalPlayer var10000 = var0;
         if (!var1) {
            if (var0.tickCount - e > 5) {
               return false;
            }

            var10000 = Minecraft.getInstance().player;
         }

         if (!var1) {
            if (var10000 != var0) {
               return false;
            }

            var10000 = var0;
         }

         boolean var2 = var10000.isPassenger();
         if (!var1) {
            if (var2) {
               return false;
            }

            var2 = h_.D();
         }

         if (var1) {
            return var2;
         }

         if (!var2) {
            return true;
         }
      }

      return false;
   }

   public static float S(LocalPlayer var0) {
      boolean var1 = iq.Mk;
      boolean var10000 = e(var0);
      if (!var1) {
         if (!var10000) {
            return var0.getYRot();
         }

         var10000 = true;
      }

      K = var10000;
      Vec3 var2 = E.getLocation().subtract(var0.getEyePosition());
      return (float)Math.toDegrees(Math.atan2(-var2.x, var2.z));
   }

   public static float R(LocalPlayer var0) {
      boolean var1 = iq.Mk;
      LocalPlayer var10000 = var0;
      if (!var1) {
         if (e(var0)) {
            Vec3 var2 = E.getLocation().subtract(var0.getEyePosition());
            return (float)(-Math.toDegrees(Math.atan2(var2.y, Math.hypot(var2.x, var2.z))));
         }

         var10000 = var0;
      }

      return var10000.getXRot();
   }

   public static void Q(LocalPlayer var0) {
      int var10000;
      boolean var1 = iq.Mk;
      var10000 = (e(var0) ? 1 : 0);
      label52:
      if (!var1) {
         if (var10000 != 0) {
            var10000 = (K ? 1 : 0);
            if (var1) {
               break label52;
            }

            if (K) {
               var10000 = V;
               if (!var1) {
                  if (V < 0) {
                     V = var0.tickCount;
                     return;
                  }

                  var10000 = var0.tickCount;
               }

               if (var10000 <= V) {
                  return;
               }

               label55: {
                  BooleanSupplier var3 = a;
                  if (!var1) {
                     if (a == null) {
                        break label55;
                     }

                     var3 = a;
                  }

                  var10000 = (var3.getAsBoolean() ? 1 : 0);
                  if (!var1) {
                     if (var10000 == 0) {
                        return;
                     }

                     a = null;
                     var10000 = var0.tickCount - 1;
                  }

                  V = var10000;
               }

               var10000 = var0.tickCount;
               if (var1) {
                  break label52;
               }

               if (var0.tickCount <= V + 2) {
                  return;
               }
            }
         }

         o = null;
         E = null;
         a = null;
         K = false;
         var10000 = -1;
      }

      V = var10000;
   }
}
