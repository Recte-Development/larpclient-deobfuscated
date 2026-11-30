package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.v6;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

public final class p7 {
   private static double w;
   private static double o;
   private static Object A;
   private static int V = Integer.MIN_VALUE;

   public static Vec2 B(Vec2 var0, float var1, float var2) {
      double var3 = Math.toRadians(var1 - var2);
      double var5 = Math.cos(var3);
      double var7 = Math.sin(var3);
      return new Vec2((float)(var0.x * var5 - var0.y * var7), (float)(var0.x * var7 + var0.y * var5));
   }

   public static Vec2 S(Vec2 var0) {
      boolean var10000 = qe.L;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      if (var2.player != null) {
         var10000 = qm.C();
         if (!var1) {
            if (var10000) {
               return var0;
            }

            var10000 = U();
         }

         if (!var1) {
            if (!var10000) {
               return var0;
            }

            var10000 = R();
         }

         if (!var10000) {
            return B(var0, qe.F(), var2.player.getYRot());
         }
      }

      return var0;
   }

   public static boolean U() {
      boolean var10000 = qe.L;
      qe.i var1 = qe.E$qei();
      boolean var0 = var10000;
      qe.i var3 = var1;
      if (!var0) {
         if (var1 == qe.i.z) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.O) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.C) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.Q) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.d) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.r) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.w) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.p) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.L) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.v) {
            return true;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3 == qe.i.B) {
            return true;
         }

         var3 = var1;
      }

      if (var3 != qe.i.o) {
         v6 var2 = v6.t();
         v6 var4 = var2;
         if (!var0) {
            if (var2 == null) {
               return false;
            }

            var4 = var2;
         }

         var10000 = var4.B();
         return var0 ? var10000 : var10000;
      } else {
         return true;
      }
   }

   public static boolean R() {
      boolean var0;
      label111: {
         var0 = qe.L;
         boolean var10000 = Float.isNaN(rm.Y());
         if (!var0) {
            if (var10000) {
               break label111;
            }

            var10000 = qm.C();
         }

         if (var0) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      }

      label113: {
         qe.i var1 = qe.E$qei();
         qe.i var2 = var1;
         if (!var0) {
            if (var1 == qe.i.w) {
               break label113;
            }

            var2 = var1;
         }

         if (!var0) {
            if (var2 == qe.i.O) {
               break label113;
            }

            var2 = var1;
         }

         if (!var0) {
            if (var2 == qe.i.C) {
               break label113;
            }

            var2 = var1;
         }

         if (!var0) {
            if (var2 == qe.i.Q) {
               break label113;
            }

            var2 = var1;
         }

         if (!var0) {
            if (var2 == qe.i.d) {
               break label113;
            }

            var2 = var1;
         }

         if (!var0) {
            if (var2 == qe.i.r) {
               break label113;
            }

            var2 = var1;
         }

         if (!var0) {
            if (var2 == qe.i.p) {
               break label113;
            }

            var2 = var1;
         }

         if (!var0) {
            if (var2 == qe.i.L) {
               break label113;
            }

            var2 = var1;
         }

         if (!var0) {
            if (var2 == qe.i.v) {
               break label113;
            }

            var2 = var1;
         }

         if (var2 != qe.i.B) {
            return false;
         }
      }

      boolean var3 = qm.C();
      return var0 ? var3 : !var3;
   }

   public static Input J(LocalPlayer var0, Input var1) {
      net.minecraft.world.entity.player.Input var8 = null;
      double var15 = 0;
      boolean var2 = qe.L;
      label110:
      if (var0 != null) {
         float var9;
         label120: {
            label125: {
               boolean var10000 = R();
               if (!var2) {
                  if (!var10000) {
                     break label110;
                  }

                  var8 = var1;
                  if (var2) {
                     break label125;
                  }

                  var10000 = var1.forward();
               }

               if (var10000 == var1.backward()) {
                  var9 = 0.0F;
                  break label120;
               }

               var8 = var1;
            }

            var9 = var8.forward() ? 1.0F : -1.0F;
         }

         float var3;
         label106: {
            var3 = var9;
            Input var10 = var1;
            if (!var2) {
               if (var1.left() == var1.right()) {
                  var9 = 0.0F;
                  break label106;
               }

               var10 = var1;
            }

            var9 = var10.left() ? 1.0F : -1.0F;
         }

         float var4;
         var4 = var9;
         var9 = var3;
         label100:
         if (!var2) {
            if (var3 == 0.0F) {
               var9 = var4;
               if (var2) {
                  break label100;
               }

               if (var4 == 0.0F) {
                  w = 0.0;
                  return var1;
               }
            }

            var9 = K();
         }

         float[] var7;
         label93: {
            double var5 = Mth.wrapDegrees(Math.toDegrees(v6.D(var9, var3, var4)));
            if (!var2) {
               if (z()) {
                  label88: {
                     label87: {
                        label128: {
                           LocalPlayer var13 = var0;
                           if (!var2) {
                              if (var0 != A) {
                                 break label128;
                              }

                              var13 = var0;
                           }

                           int var14 = var13.tickCount;
                           if (!var2) {
                              if (var13.tickCount != V + 1) {
                                 break label128;
                              }

                              var15 = Math.abs(Mth.wrapDegrees(var5 - o));
                              if (var2) {
                                 break label88;
                              }

                              double var16;
                              var14 = (var16 = var15 - 30.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
                           }

                           if (var14 <= 0) {
                              break label87;
                           }
                        }

                        w = 0.0;
                     }

                     A = var0;
                     V = var0.tickCount;
                     o = var5;
                     var15 = var5;
                  }

                  var7 = u(var15, var0.getYRot(), w);
                  w = var7[2];
                  if (!var2) {
                     break label93;
                  }
               }

               w = 0.0;
            }

            var7 = v6.T(var5, var0.getYRot());
         }

         var0.input.moveVector = new Vec2(var7[1], var7[0]).normalized();
         return new Input(var7[0] > 0.0F, var7[0] < 0.0F, var7[1] > 0.0F, var7[1] < 0.0F, var1.jump(), var1.shift(), var1.sprint());
      }

      w = 0.0;
      return var1;
   }

   private static boolean z() {
      boolean var0 = qe.L;
      boolean var10000 = Float.isNaN(rm.Y());
      if (!var0) {
         var10000 = !var10000 || qe.E() == qe.i.Q;
      }

      return var10000;
   }

   public static float[] u(double var0, float var2, double var3) {
      boolean var5;
      double var6;
      double var17;
      label42: {
         double var8;
         double var10;
         label45: {
            label40: {
               boolean var10000 = qe.L;
               var6 = Mth.wrapDegrees(var0 - var2);
               var8 = Math.floor(var6 / 45.0) * 45.0;
               var5 = var10000;
               var10 = var8 + 45.0;
               var17 = var6 - var8;
               if (!var5) {
                  if (var17 < 0.001) {
                     var10 = var8;
                     if (!var5) {
                        break label40;
                     }
                  }

                  var17 = var10;
                  if (var5) {
                     break label45;
                  }

                  var17 = var10 - var6;
               }

               if (var17 < 0.001) {
                  var8 = var10;
               }
            }

            var17 = var3;
            if (var5) {
               break label42;
            }

            var17 = Math.abs(var3 + var8 - var6);
         }

         var17 = var17 <= Math.abs(var3 + var10 - var6) ? var8 : var10;
      }

      double var12 = var17;
      float[] var14 = v6.T(var2 + var12, var2);
      float[] var18 = new float[]{var14[0], var14[1], (float)Math.clamp(var3 + var12 - var6, -45.0, 45.0)};
      if (Module.Z) {
         qe.L = !var5;
      }

      return var18;
   }

   private static float K() {
      boolean var10000 = qe.L;
      float var1 = rm.Y();
      boolean var0 = var10000;
      float var2 = var1;
      if (!var0) {
         var2 = Float.isNaN(var1) ? qe.F() : var1;
      }

      return var2;
   }

   public static float B(float var0) {
      boolean var10000 = qe.L;
      float var2 = rm.Y();
      boolean var1 = var10000;
      var10000 = Float.isNaN(var2);
      if (!var1) {
         if (!var10000) {
            return var2;
         }

         var10000 = U();
      }

      return var10000 ? qe.F() : var0;
   }

   private p7() {
   }
}
