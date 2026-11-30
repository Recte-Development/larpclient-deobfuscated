package com.larpclient;

import java.util.Iterator;
import net.minecraft.world.phys.AABB;

public final class r_ {
   public static void L(sd var0, boolean var1, ms var2, AABB var3, double var4, int var6, double var7, double var9, double var11, double var13) {
      var0.blend(h0.q.q);
      AABB var16 = var3;
      int var10000 = pr.v;
      Iterator var17 = var2.edges().iterator();
      int var15 = var10000;

      while (true) {
         if (var17.hasNext()) {
            ms.f var18 = (ms.f)var17.next();
            double var19 = Y(var18.ax(), var16.minX, var16.maxX);
            double var21 = Y(var18.ay(), var16.minY, var16.maxY);
            double var23 = Y(var18.az(), var16.minZ, var16.maxZ);
            double var25 = Y(var18.bx(), var16.minX, var16.maxX);
            double var27 = Y(var18.by(), var16.minY, var16.maxY);
            if (var15 != 0) {
               break;
            }

            double var29;
            double var31;
            var29 = Y(var18.bz(), var16.minZ, var16.maxZ);
            var31 = var4 * var7;
            double var39;
            var10000 = (var39 = var13 - 0.0) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
            label63:
            if (var15 == 0) {
               if (var10000 > 0) {
                  double var10001 = var31;
                  double var10002 = var13;
                  if (var15 == 0) {
                     var10001 = var31 * var13;
                     var10002 = (var1 ? 1 : 0) != 0 ? 0.25 : 0.09;
                  }

                  var10000 = gb.b(var6, var10001 * var10002);
                  if (var15 != 0) {
                     break label63;
                  }

                  int var33 = var10000;
                  var0.w(var19, var21, var23, var25, var27, var29, var9 * 3.0, var9 * 3.0, var33, var33);
                  if ((var1 ? 1 : 0) == 0) {
                     var0.w(var19, var21, var23, var25, var27, var29, var9 * 5.0, var9 * 5.0, gb.b(var33, 0.35), gb.b(var33, 0.35));
                  }
               }

               var10000 = (var1 ? 1 : 0);
            }

            label55: {
               if (var15 == 0) {
                  if (var10000 != 0) {
                     break label55;
                  }

                  var10000 = gb.b(var6, var31);
               }

               int var36 = var10000;
               var0.w(var19, var21, var23, var25, var27, var29, var9, var9, var36, var36);
            }

            if (var15 == 0) {
               continue;
            }
         }

         var0.blend(h0.q.m);
         break;
      }

      byte var38 = (byte)(var1 ? 1 : 0);
      if (var15 == 0) {
         if ((var1 ? 1 : 0) != 0) {
            return;
         }

         double var40;
         var38 = (byte)((var40 = var11 - 0.0) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1));
      }

      if (var38 > 0) {
         for (AABB var35 : var2.boxes()) {
            i(
               var0,
               new AABB(
                  Y(var35.minX, var16.minX, var16.maxX),
                  Y(var35.minY, var16.minY, var16.maxY),
                  Y(var35.minZ, var16.minZ, var16.maxZ),
                  Y(var35.maxX, var16.minX, var16.maxX),
                  Y(var35.maxY, var16.minY, var16.maxY),
                  Y(var35.maxZ, var16.minZ, var16.maxZ)
               ),
               gb.b(var6, var4 * var11)
            );
            if (var15 != 0) {
               break;
            }
         }
      }
   }

   private static double Y(double var0, double var2, double var4) {
      return ms.map(var0, var2, var4);
   }

   private static void i(sd var0, AABB var1, int var2) {
      double var3 = var1.minX;
      double var5 = var1.minY;
      double var7 = var1.minZ;
      double var9 = var1.maxX;
      double var11 = var1.maxY;
      double var13 = var1.maxZ;
      V(var0, var2, var3, var5, var7, var9, var5, var7, var9, var11, var7, var3, var11, var7);
      V(var0, var2, var3, var5, var13, var3, var11, var13, var9, var11, var13, var9, var5, var13);
      V(var0, var2, var3, var5, var7, var3, var11, var7, var3, var11, var13, var3, var5, var13);
      V(var0, var2, var9, var5, var7, var9, var5, var13, var9, var11, var13, var9, var11, var7);
      V(var0, var2, var3, var5, var7, var3, var5, var13, var9, var5, var13, var9, var5, var7);
      V(var0, var2, var3, var11, var7, var9, var11, var7, var9, var11, var13, var3, var11, var13);
   }

   private static void V(
      sd var0,
      int var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24
   ) {
      var0.vertex(var2, var4, var6, var1);
      var0.vertex(var8, var10, var12, var1);
      var0.vertex(var14, var16, var18, var1);
      var0.vertex(var20, var22, var24, var1);
   }

   private r_() {
   }
}
