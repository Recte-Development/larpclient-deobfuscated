package com.larpclient;

import net.minecraft.world.phys.AABB;

public final class bp {
   private AABB X;
   private AABB n;
   private double j;
   private double s;
   private double y;
   private double P;
   private double u;

   public void G() {
      this.X = this.n = null;
      this.y = this.P = 0.0;
   }

   public bp.g Q(double var1) {
      double var9 = 0;

      int var3 = pr.v;
      bp var10000 = this;
      if (var3 == 0) {
         if (this.n == null) {
            return new bp.g(null, 0.0);
         }

         var10000 = this;
      }

      label21: {
         double var8 = var10000.s;
         if (var3 == 0) {
            if (var10000.s <= 0.0) {
               var9 = 1.0;
               break label21;
            }

            var8 = var1 - this.j;
         }

         var9 = var8 / this.s;
      }

      double var4 = v(var9);
      double var6 = v((var1 - this.u) / 0.1);
      return new bp.g(
         new AABB(
            W(this.X.minX, this.n.minX, var4),
            W(this.X.minY, this.n.minY, var4),
            W(this.X.minZ, this.n.minZ, var4),
            W(this.X.maxX, this.n.maxX, var4),
            W(this.X.maxY, this.n.maxY, var4),
            W(this.X.maxZ, this.n.maxZ, var4)
         ),
         W(this.y, this.P, var6)
      );
   }

   public bp.g s(AABB var1, double var2, double var4) {
      int var13 = 0;
      int var6;
      bp.g var7;
      AABB var11;
      int var10000 = pr.v;
      var7 = this.Q(var2);
      var6 = var10000;
      var11 = var1;
      label69:
      if (var6 == 0) {
         if (var1 != null) {
            var11 = var1;
            if (var6 != 0) {
               break label69;
            }

            label65:
            if (!var1.equals(this.n)) {
               label63: {
                  label73: {
                     bp.g var12 = var7;
                     if (var6 == 0) {
                        if (var7.bounds == null) {
                           break label73;
                        }

                        var12 = var7;
                     }

                     double var15;
                     var13 = (var15 = var12.alpha - 0.001) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                     if (var6 != 0) {
                        break label63;
                     }

                     if (var13 >= 0) {
                        double var16;
                        var13 = (var16 = var1.getCenter().distanceTo(var7.bounds.getCenter()) - 8.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
                        if (var6 != 0) {
                           break label63;
                        }

                        if (var13 <= 0) {
                           var13 = 0;
                           break label63;
                        }
                     }
                  }

                  var13 = 1;
               }

               int var8 = var13;
               this.X = var8 != 0 ? var1 : var7.bounds;
               bp var14 = this;
               if (var6 == 0) {
                  this.n = var1;
                  this.j = var2;
                  this.s = Math.max(0.0, var4);
                  if (var8 == 0) {
                     break label65;
                  }

                  this.y = 0.0;
                  this.P = 1.0;
                  var14 = this;
               }

               var14.u = var2;
            }
         }

         var11 = var1;
      }

      double var10 = var11 == null ? 0.0 : 1.0;
      if (var6 == 0) {
         if (var10 == this.P) {
            return this.Q(var2);
         }

         this.y = var7.alpha;
         this.P = var10;
      }

      this.u = var2;
      return this.Q(var2);
   }

   private static double v(double var0) {
      var0 = Math.clamp(var0, 0.0, 1.0);
      return 1.0 - Math.pow(1.0 - var0, 3.0);
   }

   private static double W(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public record g(AABB bounds, double alpha) {
   }
}
