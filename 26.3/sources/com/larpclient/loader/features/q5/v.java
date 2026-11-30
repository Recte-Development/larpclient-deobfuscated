package com.larpclient.loader.features.q5;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class v {
   private Input X = Input.EMPTY;
   private int W;
   private double M = 1.0;
   public static final double N = 1.0;
   public static final double P = 40.0;

   public static Vec3 u(float var0, Input var1, double var2, double var4, boolean var6) {
      double var7 = m(var1.forward(), var1.backward());
      double var9 = m(var1.left(), var1.right());
      double var11 = m(var1.jump(), var1.shift());
      double var13 = Math.toRadians(var0);
      double var15 = var2 * (var6 ? 0.5 : 1.0);
      return new Vec3(
         (-Math.sin(var13) * var7 + Math.cos(var13) * var9) * var15, var11 * var15 * var4, (Math.cos(var13) * var7 + Math.sin(var13) * var9) * var15
      );
   }

   public void y(Input var1, boolean var2, boolean var3) {
      boolean var10000 = e.d;
      this.P();
      boolean var4 = var10000;
      this.X = var3 ? var1 : Input.EMPTY;
      if (!var4) {
         if (var2) {
            this.X = q(this.X, new Input(false, false, false, false, false, true, false));
         }

         this.W = 40;
      }
   }

   public void A(Input var1, boolean var2, boolean var3, boolean var4, Vec2 var5, Vec3 var6, float var7, boolean var8) {
      double var20 = 0;
      boolean var9 = e.d;
      int var10000 = (var8 ? 1 : 0);
      if (!var9) {
         if (var8 == false) {
            v var17 = this;
            if (!var9) {
               if (this.W <= 0) {
                  return;
               }

               var17 = this;
            }

            var17.W--;
         }

         var10000 = (var2 ? 1 : 0);
      }

      label156:
      if (!var9) {
         if (var10000 != 0) {
            var10000 = (var3 ? 1 : 0);
            if (var9) {
               break label156;
            }

            if (var3 != false) {
               this.X = q(this.X, var1);
            }
         }

         var10000 = (var4 ? 1 : 0);
      }

      if (!var9) {
         if (var10000 != 0) {
            this.X = q(this.X, new Input(false, false, false, false, false, true, false));
         }

         var10000 = (var2 ? 1 : 0);
      }

      if (var10000 != 0) {
         label161: {
            this.X = q(this.X, new Input(var5.y > 0.02, var5.y < -0.02, var5.x > 0.02, var5.x < -0.02, false, false, false));
            var10000 = (var8 ? 1 : 0);
            label143:
            if (!var9) {
               if (var8 != false) {
                  Input var19 = this.X;
                  if (!var9) {
                     if (this.X.forward()) {
                        return;
                     }

                     var19 = this.X;
                  }

                  if (!var9) {
                     if (var19.backward()) {
                        return;
                     }

                     var19 = this.X;
                  }

                  if (!var9) {
                     if (var19.left()) {
                        return;
                     }

                     var19 = this.X;
                  }

                  var10000 = (var19.right() ? 1 : 0);
                  if (var9) {
                     break label143;
                  }

                  if (var10000 != 0) {
                     return;
                  }
               }

               var20 = var6.horizontalDistanceSqr();
               if (var9) {
                  break label161;
               }

               double var22;
               var10000 = (byte)((var22 = var20 - 1.0E-8) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1));
            }

            if (var10000 < 0) {
               return;
            }

            var20 = Math.toRadians(var7);
         }

         double var10 = var20;
         double var12 = -var6.x * Math.sin(var10) + var6.z * Math.cos(var10);
         double var14 = -var6.z * Math.sin(var10) - var6.x * Math.cos(var10);
         double var23;
         var10000 = (var23 = Math.abs(var12) - Math.abs(var14)) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
         if (!var9) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         int var16 = var10000;
         this.X = q(
            this.X,
            new Input(var16 != 0 && var12 > 0.01, var16 != 0 && var12 < -0.01, var16 == 0 && var14 > 0.01, var16 == 0 && var14 < -0.01, false, false, false)
         );
      }
   }

   public Input b(Input var1, boolean var2) {
      return var2 ? q(this.X, new Input(var1.forward(), var1.backward(), var1.left(), var1.right(), false, var1.shift(), var1.sprint())) : this.X;
   }

   public Input L(Input var1, boolean var2) {
      Input var3 = this.b(var1, var2);
      if (var2) {
         this.X = new Input(
            this.X.forward() && !var1.backward(),
            this.X.backward() && !var1.forward(),
            this.X.left() && !var1.right(),
            this.X.right() && !var1.left(),
            this.X.jump(),
            this.X.shift(),
            this.X.sprint()
         );
      }

      return var3;
   }

   public static Vec2 K(Input var0) {
      return new Vec2(m(var0.left(), var0.right()), m(var0.forward(), var0.backward())).normalized();
   }

   public boolean w(double var1, double var3, boolean var5) {
      boolean var6 = e.d;
      int var10000 = (Double.isFinite(var1) ? 1 : 0);
      if (!var6) {
         label36:
         if (var10000 != 0) {
            double var8;
            var10000 = (var8 = var1 - 0.0) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
            if (!var6) {
               if ((var10000 == 0)) {
                  break label36;
               }

               var10000 = (var5 ? 1 : 0);
            }

            if (!var6) {
               if (var10000 != 0) {
                  double var10002 = var1;
                  if (!var6) {
                     var10002 = var1 > 0.0 ? 1.2 : 0.8333333333333334;
                  }

                  this.M = Math.clamp(this.M * var10002, 0.1 / var3, 50.0 / var3);
               }

               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public double d(double var1, boolean var3) {
      return var3 ? Math.clamp(var1 * this.M, 0.1, 50.0) : var1;
   }

   public static double V(double var0, double var2) {
      boolean var4 = e.d;
      double var10001 = var2;
      if (!var4) {
         var10001 = var2 > 0.0 ? 1.2 : 0.8333333333333334;
      }

      return Math.clamp(var0 * var10001, 1.0, 40.0);
   }

   public void t() {
      this.M = 1.0;
   }

   public void S() {
      this.X = Input.EMPTY;
      this.W = 0;
   }

   public void P() {
      this.S();
      this.t();
   }

   public static v.r X(Vec3 var0, int var1, int var2, int var3, int var4) {
      int var10000 = (e.d ? 1 : 0);
      int var6 = Mth.floor(var0.x) >> 4;
      boolean var5 = (var10000 != 0);
      int var7 = Mth.floor(var0.z) >> 4;
      int var8 = Math.max(Math.abs(var6 - var1), Math.abs(var7 - var2));
      int var9 = Math.clamp(var3, 2, 32);
      int var10 = Math.max(2, var4);
      int var11 = Math.max(var10, Math.clamp(Math.max(var9, var8 / 2 + 3), 2, 32));
      var10000 = var8;
      if (!var5) {
         var10000 = var8 > var9 ? var1 + (var6 - var1) / 2 : var6;
      }

      int var12 = var10000;
      var10000 = var8;
      if (!var5) {
         var10000 = var8 > var9 ? var2 + (var7 - var2) / 2 : var7;
      }

      int var13 = var10000;
      int var14 = var11 - var10;
      return new v.r(Math.clamp(var12, var1 - var14, var1 + var14), Math.clamp(var13, var2 - var14, var2 + var14), var11);
   }

   private static float m(boolean var0, boolean var1) {
      boolean var2 = e.d;
      byte var10000 = (byte)(var0 ? 1 : 0);
      if (!var2) {
         var10000 = (byte)(var0 != false ? 1 : 0);
      }

      byte var10001 = (byte)(var1 ? 1 : 0);
      if (!var2) {
         var10001 = (byte)(var1 != false ? 1 : 0);
      }

      return var10000 - var10001;
   }

   public static Input q(Input var0, Input var1) {
      return new Input(
         var0.forward() || var1.forward(),
         var0.backward() || var1.backward(),
         var0.left() || var1.left(),
         var0.right() || var1.right(),
         var0.jump() || var1.jump(),
         var0.shift() || var1.shift(),
         var0.sprint() || var1.sprint()
      );
   }

   public record r(int x, int z, int radius) {
   }
}
