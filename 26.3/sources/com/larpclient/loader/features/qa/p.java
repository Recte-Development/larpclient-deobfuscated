package com.larpclient.loader.features.qa;

import com.larpclient.loader.pp;
import net.minecraft.world.phys.Vec3;

public final class p implements pp {
   public static final double J = 1.0;
   private Vec3 v;
   private double u;
   public static boolean D;

   public void clear() {
      this.v = null;
      this.u = 0.0;
   }

   public Vec3 advance(Vec3 var1, double var2, boolean var4, double var5, double var7, double var9, double var11) {
      com.larpclient.loader.features.qa.p var44 = null;
      double var46 = 0;
      boolean var13 = D;
      Vec3 var10000 = var1;
      if (!var13) {
         if (Double.isFinite(var1.x)) {
            if (var13) {
               return var1;
            }

            label89:
            if (Double.isFinite(var1.y)) {
               label106: {
                  var10000 = var1;
                  if (!var13) {
                     if (!Double.isFinite(var1.z)) {
                        break label89;
                     }

                     var44 = this;
                     if (var13) {
                        break label106;
                     }

                     var10000 = this.v;
                  }

                  if (var10000 != null) {
                     double var14 = Math.clamp(var2, 0.0, 0.05);
                     double var51;
                     int var45 = (var51 = var14 - 0.0) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
                     if (!var13) {
                        if (var45 <= 0) {
                           return this.v;
                        }

                        var45 = (var4 ? 1 : 0);
                     }

                     if (var45 == 0) {
                        double var40 = Math.pow(var5, var14 * 60.0);
                        double var41 = Math.pow(var7, var14 * 60.0);
                        this.v = new Vec3(var1.x + (this.v.x - var1.x) * var40, var1.y + (this.v.y - var1.y) * var41, var1.z + (this.v.z - var1.z) * var40);
                        return this.v;
                     }

                     double var16;
                     double var18;
                     var16 = var1.x - this.v.x;
                     var18 = var1.z - this.v.z;
                     double var20 = Math.hypot(var16, var18);
                     double var22 = Math.max(var9 * var14, var20 - 1.0);
                     var46 = var20;
                     label76:
                     if (!var13) {
                        label73:
                        if (!(var20 <= var22)) {
                           double var47 = var20;
                           if (!var13) {
                              if (var20 < 1.0E-5) {
                                 break label73;
                              }

                              var47 = var22;
                           }

                           var46 = var47 / var20;
                           break label76;
                        }

                        var46 = 1.0;
                     }

                     double var24;
                     double var26;
                     label110: {
                        var24 = var46;
                        var26 = this.v.y;
                        double var48 = var1.y;
                        double var10001 = var26;
                        if (!var13) {
                           if (Math.abs(var1.y - var26) > 6.0) {
                              double var28 = var11 * var14 * 4.0;
                              var26 += Math.clamp(var1.y - var26, -var28, var28);
                              this.u = 0.0;
                              if (!var13) {
                                 break label110;
                              }
                           }

                           var48 = 2.0;
                           var10001 = Math.max(0.06, 0.42 / Math.max(0.1, var11));
                        }

                        double var42 = var48 / var10001;
                        double var30 = var42 * var14;
                        double var32 = 1.0 / (1.0 + var30 + 0.48 * var30 * var30 + 0.235 * var30 * var30 * var30);
                        double var34 = var26 - var1.y;
                        double var36 = (this.u + var42 * var34) * var14;
                        this.u = (this.u - var42 * var36) * var32;
                        double var38 = var1.y + (var34 + var36) * var32;
                        double var52;
                        int var49 = (var52 = var1.y - var26 - 0.0) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1);
                        if (!var13) {
                           var49 = var49 > 0 ? 1 : 0;
                        }

                        double var53;
                        int var50 = (var53 = var38 - var1.y) == 0.0 ? 0 : (var53 < 0.0 ? -1 : 1);
                        if (!var13) {
                           var50 = var50 > 0 ? 1 : 0;
                        }

                        if (var49 == var50) {
                           var38 = var1.y;
                           this.u = 0.0;
                        }

                        var26 = var38;
                     }

                     this.v = new Vec3(this.v.x + var16 * var24, var26, this.v.z + var18 * var24);
                     return this.v;
                  }

                  var44 = this;
               }

               var44.v = var1;
               return var1;
            }
         }

         this.clear();
         var10000 = var1;
      }

      return var10000;
   }
}
