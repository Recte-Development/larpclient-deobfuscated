package com.larpclient;

import java.util.Iterator;
import java.util.List;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class g7 {
   private static Vec3 U(Matrix4fc var0, Vec3 var1, int var2) {
      Vector3f var3 = var0.transformPosition(new Vector3f((float)(var2 * var1.x), (float)var1.y, (float)var1.z));
      return new Vec3(var3.x, var3.y, var3.z);
   }

   public static g7.s t(float[] var0) {
      double var2 = Double.POSITIVE_INFINITY;
      double var4 = Double.NEGATIVE_INFINITY;
      int var1 = hr.W;
      byte var6 = 0;

      double var10000;
      while (true) {
         if (var6 < var0.length) {
            var2 = Math.min(var2, var0[var6 + 1]);
            var10000 = Math.max(var4, var0[var6 + 1]);
            if (var1 != 0) {
               break;
            }

            var4 = var10000;
            var6 += 8;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var2 + var4;
         break;
      }

      if (var1 == 0) {
         if (!Double.isFinite(var10000)) {
            return null;
         }

         var10000 = var4 - var2;
      }

      if (!(var10000 < 0.02)) {
         Vec3 var8 = c(var0, var2, var2 + (var4 - var2) * 0.055);
         Vec3 var7 = c(var0, var4 - (var4 - var2) * 0.025, var4);
         return new g7.s(var8, var7);
      } else {
         return null;
      }
   }

   private static Vec3 c(float[] var0, double var1, double var3) {
      double var6 = 0.0;
      double var8 = 0.0;
      double var10 = 0.0;
      int var5 = hr.W;
      int var12 = 0;
      byte var13 = 0;

      while (var13 < var0.length) {
         label35: {
            float[] var10000 = var0;
            int var10001 = var13 + 1;
            if (var5 == 0) {
               if (!(var0[var10001] >= var1)) {
                  break label35;
               }

               var10000 = var0;
               var10001 = var13 + 1;
            }

            double var14 = var10000[var10001];
            if (var5 == 0) {
               if (!(var14 <= var3)) {
                  break label35;
               }

               var6 += var0[var13];
               var8 += var0[var13 + 1];
               var14 = var10 + var0[var13 + 2];
            }

            var10 = var14;
            var12++;
         }

         var13 += 8;
         if (var5 != 0) {
            break;
         }
      }

      return new Vec3(var6 / var12, var8 / var12, var10 / var12);
   }

   public static g7.s q(List<Vec3> var0) {
      int var1 = hr.W;
      if (var0.size() < 4) {
         return null;
      }

      Vec3 var2 = Vec3.ZERO;
      Iterator var3 = var0.iterator();

      while (true) {
         if (var3.hasNext()) {
            Vec3 var4 = (Vec3)var3.next();
            if (var1 != 0) {
               break;
            }

            var2 = var2.add(var4);
            if (var1 == 0) {
               continue;
            }
         }

         var2 = var2.scale(1.0 / var0.size());
         break;
      }

      double var24 = 0.0;
      double var5 = 0.0;
      double var7 = 0.0;
      double var9 = 0.0;
      double var11 = 0.0;
      double var13 = 0.0;
      Iterator var15 = var0.iterator();

      Vec3 var10000;
      while (true) {
         if (var15.hasNext()) {
            var10000 = (Vec3)var15.next();
            if (var1 != 0) {
               break;
            }

            Vec3 var16 = var10000;
            Vec3 var17 = var16.subtract(var2);
            var24 += var17.x * var17.x;
            var5 += var17.x * var17.y;
            var7 += var17.x * var17.z;
            var9 += var17.y * var17.y;
            var11 += var17.y * var17.z;
            var13 += var17.z * var17.z;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = new Vec3(0.6, 1.0, 0.05).normalize();
         break;
      }

      Vec3 var25 = var10000;
      int var26 = 0;

      while (true) {
         if (var26 < 12) {
            Vec3 var28 = new Vec3(
               var24 * var25.x + var5 * var25.y + var7 * var25.z,
               var5 * var25.x + var9 * var25.y + var11 * var25.z,
               var7 * var25.x + var11 * var25.y + var13 * var25.z
            );
            if (var1 == 0) {
               var10000 = var28;
               if (var1 != 0) {
                  break;
               }

               if (var28.lengthSqr() < 1.0E-12) {
                  return null;
               }

               var25 = var28.normalize();
               var26++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var25;
         break;
      }

      double var34 = var10000.y;
      if (var1 == 0) {
         if (var10000.y < 0.0) {
            var25 = var25.scale(-1.0);
         }

         var34 = Double.POSITIVE_INFINITY;
      }

      double var27 = var34;
      double var18 = Double.NEGATIVE_INFINITY;
      Iterator var20 = var0.iterator();

      while (true) {
         if (var20.hasNext()) {
            Vec3 var21 = (Vec3)var20.next();
            double var22 = var21.subtract(var2).dot(var25);
            var27 = Math.min(var27, var22);
            if (var1 != 0) {
               break;
            }

            var18 = Math.max(var18, var22);
            if (var1 == 0) {
               continue;
            }
         }

         if (var18 - var27 < 0.1) {
            return null;
         }
         break;
      }

      Vec3 var29 = Vec3.ZERO;
      int var30 = 0;
      Iterator var31 = var0.iterator();

      while (true) {
         if (var31.hasNext()) {
            var10000 = (Vec3)var31.next();
            if (var1 != 0) {
               break;
            }

            label61: {
               Vec3 var23 = var10000;
               var10000 = var23;
               Vec3 var10001 = var2;
               if (var1 == 0) {
                  if (!(var23.subtract(var2).dot(var25) >= var18 - (var18 - var27) * 0.025)) {
                     break label61;
                  }

                  var10000 = var29;
                  var10001 = var23;
               }

               var29 = var10000.add(var10001);
               var30++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var29 = var29.scale(1.0 / var30);
         var10000 = var2.add(var25.scale(var27 + (var18 - var27) * 0.48));
         break;
      }

      Vec3 var32 = var10000;
      return new g7.s(var32, var29);
   }

   private g7() {
   }

   public record s(Vec3 root, Vec3 tip) {
      public g7.s transform(Matrix4fc var1, int var2) {
         return new g7.s(g7.U(var1, this.root, var2), g7.U(var1, this.tip, var2));
      }

      public double length() {
         return this.root.distanceTo(this.tip);
      }
   }
}
