package com.larpclient;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class a6 {
   private static double M;
   private static double l;
   private static boolean d;
   private static boolean u;
   private static boolean h;
   private static float z;
   private static float X;
   private static boolean J;
   private static  String a;

   public static synchronized void l(Packet<?> var0) {
      boolean var10 = false;
      double var12 = 0;

      ServerboundMovePlayerPacket var9 = null;
      boolean var1 = qe.L;
      Packet var10000 = var0;
      if (!var1) {
         if (var0 instanceof ServerboundMovePlayerPacket var2) {
            ServerboundMovePlayerPacket var8 = var2;
            if (!var1) {
               if (var2.hasRotation()) {
                  z = var2.getYRot(z);
                  X = var2.getXRot(X);
                  J = true;
               }

               var8 = var2;
            }

            label98: {
               double var4;
               label99: {
                  label87: {
                     label100: {
                        var4 = var8.getY(M);
                        var9 = var2;
                        if (!var1) {
                           if (var2.isOnGround()) {
                              l = 0.0;
                              if (!var1) {
                                 break label100;
                              }
                           }

                           var9 = var2;
                        }

                        if (var1) {
                           break label87;
                        }

                        if (var9.hasPosition()) {
                           var10 = d;
                           if (var1) {
                              break label99;
                           }

                           if (d) {
                              label75: {
                                 double var6 = M - var4;
                                 double var11 = var6;
                                 if (!var1) {
                                    if (var6 < 0.0) {
                                       var12 = 0.0;
                                       break label75;
                                    }

                                    var11 = l;
                                 }

                                 var12 = var11 + var6;
                              }

                              l = var12;
                           }
                        }
                     }

                     var9 = var2;
                  }

                  if (var1) {
                     break label98;
                  }

                  var10 = var9.hasPosition();
               }

               if (var10) {
                  M = var4;
                  d = true;
               }

               var9 = var2;
            }

            u = var9.isOnGround();
            if (!var1) {
               return;
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         if (!(var10000 instanceof ServerboundPlayerCommandPacket)) {
            return;
         }

         var10000 = var0;
      }

      ServerboundPlayerCommandPacket var3 = (ServerboundPlayerCommandPacket)var10000;
      Action var13 = var3.getAction();
      if (!var1) {
         if (var13 == Action.START_SPRINTING) {
            h = true;
            if (!var1) {
               return;
            }
         }

         var13 = var3.getAction();
      }

      if (var13 == Action.STOP_SPRINTING) {
         h = false;
      }
   }

   public static synchronized void s() {
      d = false;
      l = 0.0;
      M = 0.0;
      u = true;
      h = false;
      J = false;
   }

   public static synchronized boolean n(boolean var0) {
      boolean var1 = qe.L;
      boolean var10000 = h;
      if (!var1) {
         var10000 = h == var0;
      }

      return var10000;
   }

   public static synchronized Vec3 P(Vec3 var0) {
      return J ? Vec3.directionFromRotation(X, z) : var0;
   }

   public static boolean f(Player var0, Entity var1) {
      boolean var2 = qe.L;
      boolean var10000 = k(var0, var1);
      if (!var2) {
         if (var10000) {
            Minecraft var3 = Minecraft.getInstance();
            if (var3.getSingleplayerServer() != null) {
               var10000 = pk.A(a);
               if (var2) {
                  return var10000;
               }

               if (var10000) {
                  return false;
               }
            }

            return z(var0.getY(), var0.getDeltaMovement().y, var0.getAttackStrengthScale(0.0F));
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean Y(Player var0, Entity var1) {
      double var3 = 0;
      boolean var2 = qe.L;
      Player var10000 = var0;
      if (!var2) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      float var10001;
      boolean var10002;
      boolean var10003;
      boolean var10004;
      var3 = var10000.getDeltaMovement().y;
      var10001 = var0.getAttackStrengthScale(1.0F);
      var10002 = var0.onGround();
      var10003 = var0.onClimbable();
      var10004 = var0.isInWater();
      label46:
      if (!var2) {
         if (!var10004) {
            var10004 = var0.isInLava();
            if (var2) {
               break label46;
            }

            if (!var10004) {
               var10004 = false;
               break label46;
            }
         }

         var10004 = true;
      }

      boolean var10005;
      boolean var10006;
      boolean var10007;
      var10005 = var0.isMobilityRestricted();
      var10006 = var0.isPassenger();
      var10007 = var0.getAbilities().flying;
      label37:
      if (!var2) {
         if (!var10007) {
            var10007 = var0.isFallFlying();
            if (var2) {
               break label37;
            }

            if (!var10007) {
               var10007 = false;
               break label37;
            }
         }

         var10007 = true;
      }

      boolean var4 = Z(var3, var10001, var10002, var10003, var10004, var10005, var10006, var10007, var1 instanceof LivingEntity);
      return var2 ? var4 : var4;
   }

   public static boolean Z(double var0, float var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      boolean var10 = qe.L;
      double var11;
      int var10000 = (var11 = var0 - 0.0) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      if (!var10) {
         if (var10000 >= 0) {
            return false;
         }

         float var12;
         var10000 = (var12 = var2 - 1.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
      }

      if (!var10) {
         if (var10000 < 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var3));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var4));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var5));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var6));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var7));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var8));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var9));
      }

      return (boolean)(var10 ? (var10000 != 0) : var10000 != 0);
   }

   public static synchronized boolean z(double var0, double var2, float var4) {
      return L(d, M, l, u, h, var0, var2, var4);
   }

   public static boolean L(boolean var0, double var1, double var3, boolean var5, boolean var6, double var7, double var9, float var11) {
      double var13 = 0;
      double var14 = 0;
      boolean var12 = qe.L;
      int var10000 = (com.larpclient.DecompiledValues.integer(var0));
      if (!var12) {
         if (var0 == false) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var5));
      }

      if (!var12) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var6));
      }

      double var16;
      label67: {
         label68: {
            if (!var12) {
               if (var10000 != 0) {
                  return false;
               }

               var13 = var3;
               var16 = 0.0;
               if (var12) {
                  break label68;
               }

               double var17;
               var10000 = (var17 = var3 - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            }

            if (var10000 <= 0) {
               return false;
            }

            var14 = var7;
            var16 = var1;
            if (var12) {
               break label67;
            }

            var13 = Math.abs(var7 - var1);
            var16 = 2.0E-4;
         }

         if (!(var13 <= var16)) {
            return false;
         }

         var14 = var9;
         var16 = 0.0;
      }

      double var18;
      var10000 = (var18 = var14 - var16) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
      if (!var12) {
         if (var10000 >= 0) {
            return false;
         }

         float var19;
         var10000 = (var19 = var11 - 1.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
      }

      return (boolean)(var12 ? (var10000 != 0) : var10000 >= 0);
   }

   public static boolean k(Player var0, Entity var1) {
      boolean var2 = qe.L;
      Player var10000 = var0;
      if (!var2) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      boolean var3 = t(
         var10000.fallDistance,
         var0.getAttackStrengthScale(0.5F),
         var0.onGround(),
         var0.onClimbable(),
         var0.isInWater(),
         var0.isMobilityRestricted(),
         var0.isPassenger(),
         var0.isSprinting(),
         var1 instanceof LivingEntity
      );
      return var2 ? var3 : var3;
   }

   public static boolean t(double var0, float var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      boolean var10 = qe.L;
      float var11;
      int var10000 = (var11 = var2 - 0.9F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
      if (!var10) {
         if (var10000 <= 0) {
            return false;
         }

         double var12;
         var10000 = (var12 = var0 - 0.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      }

      if (!var10) {
         if (var10000 <= 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var3));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var4));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var5));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var6));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var7));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var8));
      }

      if (!var10) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var9));
      }

      return (boolean)(var10 ? (var10000 != 0) : var10000 != 0);
   }

   private a6() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
