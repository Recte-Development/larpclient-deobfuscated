package com.larpclient.loader.features.q8;

import java.nio.ByteBuffer;
import java.util.Arrays;
import net.minecraft.world.phys.Vec3;

public final class mh {
   public static final int A = 48;
   public static final int J = 800;
   private final Vec3[] O = new Vec3[47];
   private final double[] W = new double[47];
   private int n;
   private int v;
   private int h = -1;
   private Vec3 G;
   private Vec3 S;
   private Vec3 H;
   private double X = Double.NaN;

   public int n() {
      return this.n;
   }

   public void W() {
      Arrays.fill(this.O, null);
      this.n = this.v = 0;
      this.G = this.S = this.H = null;
      this.h = -1;
      this.X = Double.NaN;
   }

   public void x(Vec3 var1, boolean var2, double var3, double var5) {
      net.minecraft.world.phys.Vec3[] var10 = null;
      mh var11 = null;
      mh var9 = null;
      label125: {
         int var7 = __$h.e;
         double var10000 = var3;
         if (var7 == 0) {
            if (!Double.isFinite(var3)) {
               break label125;
            }

            var10000 = var1.x + var1.y + var1.z;
         }

         label115: {
            if (var7 == 0) {
               if (!Double.isFinite(var10000)) {
                  break label125;
               }

               var9 = this;
               if (var7 != 0) {
                  break label115;
               }

               var10000 = this.X;
            }

            label98:
            if (Double.isFinite(var10000)) {
               if (!(var3 < this.X)) {
                  var9 = this;
                  if (var7 != 0) {
                     break label115;
                  }

                  if (this.G == null) {
                     break label98;
                  }

                  var9 = this;
                  if (var7 != 0) {
                     break label115;
                  }

                  if (!(this.G.distanceToSqr(var1) > 9.0)) {
                     break label98;
                  }
               }

               this.W();
            }

            this.X = var3;
            var9 = this;
         }

         var9.G = var1;
         int var8 = 0;

         label118: {
            int var10001;
            while (true) {
               if (var8 < this.O.length) {
                  var10 = this.O;
                  var10001 = var8;
                  if (var7 != 0) {
                     break;
                  }

                  if (this.O[var8] != null && var3 - this.W[var8] >= var5) {
                     this.O[var8] = null;
                     this.n--;
                  }

                  var8++;
                  if (var7 == 0) {
                     continue;
                  }
               }

               this.H = var2 ? var1 : null;
               if (var7 != 0) {
                  return;
               }

               if (!var2) {
                  this.S = null;
                  return;
               }

               var11 = this;
               label74:
               if (var7 == 0) {
                  if (this.S != null) {
                     var11 = this;
                     if (var7 != 0) {
                        break label74;
                     }

                     if (this.S.distanceToSqr(var1) < 0.2025) {
                        var10 = this.O;
                        var10001 = this.h;
                        if (var7 != 0) {
                           break;
                        }

                        if (this.O[this.h] != null) {
                           this.W[this.h] = var3;
                           return;
                        }
                     }
                  }

                  var11 = this;
               }

               var10 = var11.O;
               if (var7 != 0) {
                  break label118;
               }

               var10001 = this.v;
               break;
            }

            if (var10[var10001] == null) {
               this.n++;
            }

            var10 = this.O;
         }

         var10[this.v] = var1;
         this.W[this.v] = var3;
         this.h = this.v;
         this.v = (this.v + 1) % this.O.length;
         this.S = var1;
         return;
      }

      this.W();
   }

   public void S(ByteBuffer var1, Vec3 var2, Vec3 var3, double var4, double var6, boolean var8) {
      float var25 = 0;
      Vec3 var27 = null;
      ByteBuffer var28 = null;
      int var10 = 0;
      int var10000 = __$h.e;
      float var11 = Float.POSITIVE_INFINITY;
      float var12 = var11;
      float var13 = Float.NEGATIVE_INFINITY;
      float var14 = var13;
      int var15 = var1.position();
      int var9 = var10000;
      var1.position(var15 + 32);
      int var16 = -1;

      while (true) {
         if (var16 < this.O.length) {
            if (var9 != 0) {
               break;
            }

            Vec3 var23;
            if (var16 < 0) {
               var23 = this.H;
               if (var9 == 0) {
                  var23 = this.H == null ? null : var3;
               }
            } else {
               var23 = this.O[var16];
            }

            Vec3 var17;
            label108: {
               var17 = var23;
               float var18 = var16 < 0 ? 1.0F : (float)Math.clamp(1.0 - (var4 - this.W[var16]) / Math.max(0.1, var6), 0.0, 1.0);
               float var24 = var18;
               if (var9 == 0) {
                  if (var18 >= 0.35F) {
                     var25 = 1.0F;
                     break label108;
                  }

                  var24 = var18;
               }

               var25 = var24 / 0.35F;
            }

            float var22 = var25;
            if (var9 == 0) {
               label100:
               if (var8 && var17 != null) {
                  label119: {
                     float var30;
                     var10000 = (var30 = var22 - 0.0F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
                     if (var9 == 0) {
                        if (var10000 <= 0) {
                           break label100;
                        }

                        var27 = var17;
                        if (var9 != 0) {
                           break label119;
                        }

                        double var31;
                        var10000 = (var31 = var17.distanceToSqr(var2) - 9216.0) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
                     }

                     if (var10000 > 0) {
                        break label100;
                     }

                     var27 = var17;
                  }

                  float var19 = (float)(var27.x - var2.x);
                  float var20 = (float)(var17.y - var2.y);
                  float var21 = (float)(var17.z - var2.z);
                  var1.putFloat(var19).putFloat(var20).putFloat(var21).putFloat(var22);
                  var11 = Math.min(var11, var19);
                  var13 = Math.max(var13, var19);
                  var12 = Math.min(var12, var21);
                  var14 = Math.max(var14, var21);
                  var10++;
               }

               var16++;
            }

            if (var9 == 0) {
               continue;
            }
         }

         var16 = var10;
         break;
      }

      float var29;
      label80: {
         label121: {
            while (true) {
               if (var16 < 48) {
                  var28 = var1;
                  if (var9 != 0) {
                     break;
                  }

                  var1.putLong(0L).putLong(0L);
                  var16++;
                  if (var9 == 0) {
                     continue;
                  }
               }

               var16 = var1.position();
               var1.position(var15);
               var28 = var1.putFloat(var10);
               var29 = 0.0F;
               if (var9 != 0) {
                  break label121;
               }

               var28.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
               var28 = var1;
               break;
            }

            if (var10 == 0) {
               var29 = 0.0F;
               break label80;
            }

            var29 = var11;
         }

         var29 -= 1.8F;
      }

      var28.putFloat(var29).putFloat(var10 == 0 ? 0.0F : var12 - 1.8F).putFloat(var10 == 0 ? 0.0F : var13 + 1.8F).putFloat(var10 == 0 ? 0.0F : var14 + 1.8F);
      var1.position(var16);
   }
}
