package com.larpclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class rg {
   public static final double b = 0.25;
   public static final double B = 0.012;

   public static rg.g L(AABB var0, double var1, double var3, rg.z var5, boolean var6) {
      com.larpclient.rg.z var38 = null;
      ArrayList var8 = new ArrayList();
      int var10000 = (qe.L ? 1 : 0);
      ArrayList var9 = new ArrayList();
      boolean var7 = (boolean)(var10000 != 0);
      double var36 = var1;
      if (!var7) {
         if (!(var1 > 0.0)) {
            return new rg.g(List.of(), List.of());
         }

         var36 = var1;
      }

      if (!var7) {
         if (!Double.isFinite(var36)) {
            return new rg.g(List.of(), List.of());
         }

         var36 = Math.min(8.0, var1 + Math.max(var0.getXsize(), var0.getZsize()) / 2.0 + 0.25);
      }

      double var10 = var36;
      Vec3 var12 = var0.getCenter();
      int var13 = (int)Math.floor((var12.x - var10) / 0.25);
      int var14 = (int)Math.ceil((var12.x + var10) / 0.25);
      int var15 = (int)Math.floor((var12.z - var10) / 0.25);
      int var16 = (int)Math.ceil((var12.z + var10) / 0.25);
      int var17 = var13;

      while (var17 < var14) {
         int var18 = var15;

         while (true) {
            if (var18 < var16) {
               double var19 = var17 * 0.25;
               if (var7) {
                  break;
               }

               label88: {
                  double var21 = var18 * 0.25;
                  rg.x var23 = var5.T(var19 + 0.125, var21 + 0.125);
                  if (var23 != null) {
                     double var24 = Math.max(var19, var23.minX);
                     double var26 = Math.min(var19 + 0.25, var23.maxX);
                     if (var7) {
                        break label88;
                     }

                     double var28 = Math.max(var21, var23.minZ);
                     double var30 = Math.min(var21 + 0.25, var23.maxZ);
                     label85:
                     if (!(var24 >= var26)) {
                        label112: {
                           double var39;
                           double var10001;
                           label113: {
                              label114: {
                                 double var40;
                                 var10000 = (var40 = var28 - var30) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                                 if (!var7) {
                                    if (var10000 >= 0) {
                                       break label85;
                                    }

                                    var38 = var5;
                                    var10001 = var24 + 1.0E-5;
                                    var39 = var28;
                                    if (var7) {
                                       break label114;
                                    }

                                    var10000 = (y(var5, var10001, var28 + 1.0E-5, var23.y) ? 1 : 0);
                                 }

                                 if (var10000 == 0) {
                                    break label85;
                                 }

                                 var38 = var5;
                                 var10001 = var26 - 1.0E-5;
                                 var39 = var28;
                                 if (var7) {
                                    break label113;
                                 }

                                 var39 = var28 + 1.0E-5;
                              }

                              if (!y(var38, var10001, var39, var23.y)) {
                                 break label85;
                              }

                              var38 = var5;
                              if (var7) {
                                 break label112;
                              }

                              var10001 = var26 - 1.0E-5;
                              var39 = var30 - 1.0E-5;
                           }

                           if (!y(var38, var10001, var39, var23.y)) {
                              break label85;
                           }

                           var38 = var5;
                        }

                        if (y(var38, var24 + 1.0E-5, var30 - 1.0E-5, var23.y)) {
                           Vec3 var32 = new Vec3(var24, var23.y + 0.012, var28);
                           Vec3 var33 = new Vec3(var26, var23.y + 0.012, var28);
                           Vec3 var34 = new Vec3(var26, var23.y + 0.012, var30);
                           Vec3 var35 = new Vec3(var24, var23.y + 0.012, var30);
                           r(var0, var1, var3, var32, var33, var34, var8, var6 ? var9 : null);
                           r(var0, var1, var3, var32, var34, var35, var8, var6 ? var9 : null);
                           S(var0, var1, var3, var5, var32, var33, 0.0, -0.003, var23.y, var8);
                           S(var0, var1, var3, var5, var33, var34, 0.003, 0.0, var23.y, var8);
                           S(var0, var1, var3, var5, var34, var35, 0.0, 0.003, var23.y, var8);
                           S(var0, var1, var3, var5, var35, var32, -0.003, 0.0, var23.y, var8);
                        }
                     }
                  }

                  var18++;
               }

               if (!var7) {
                  continue;
               }
            }

            var17++;
            break;
         }

         if (var7) {
            break;
         }
      }

      return new rg.g(List.copyOf(var8), List.copyOf(var9));
   }

   private static boolean y(rg.z var0, double var1, double var3, double var5) {
      int var10000 = (qe.L ? 1 : 0);
      rg.x var8 = var0.T(var1, var3);
      boolean var7 = (boolean)(var10000 != 0);
      rg.x var9 = var8;
      if (!var7) {
         if (var8 == null) {
            return false;
         }

         var9 = var8;
      }

      double var11;
      var10000 = (var11 = Math.abs(var9.y - var5) - 0.001) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      return (boolean)(var7 ? (var10000 != 0) : var10000 < 0);
   }

   private static void S(AABB var0, double var1, double var3, rg.z var5, Vec3 var6, Vec3 var7, double var8, double var10, double var12, List<rg.p> var14) {
      boolean var10000 = qe.L;
      rg.x var16 = var5.T((var6.x + var7.x) / 2.0 + var8, (var6.z + var7.z) / 2.0 + var10);
      boolean var15 = var10000;
      if (var16 != null) {
         double var21 = var12 - var16.y;
         double var10001 = 0.001;
         if (!var15) {
            if (var21 < 0.001) {
               return;
            }

            var21 = var12 - var16.y;
            var10001 = 1.05;
         }

         if (!(var21 > var10001)) {
            Vec3 var17 = var6.add(var8, 0.0, var10);
            Vec3 var18 = var7.add(var8, 0.0, var10);
            Vec3 var19 = new Vec3(var18.x, var16.y + 0.012, var18.z);
            Vec3 var20 = new Vec3(var17.x, var16.y + 0.012, var17.z);
            r(var0, var1, var3, var17, var18, var19, var14, null);
            r(var0, var1, var3, var17, var19, var20, var14, null);
            return;
         }
      }
   }

   public static double r(AABB var0, Vec3 var1, double var2, double var4) {
      return by.Z(var1.add(0.0, var2 - 0.012, 0.0), var0) - var4;
   }

   private static void r(AABB var0, double var1, double var3, Vec3 var5, Vec3 var6, Vec3 var7, List<rg.p> var8, List<rg.c> var9) {
      boolean var10;
      Vec3[] var11;
      double[] var12;
      label121: {
         double var19;
         label124: {
            var11 = new Vec3[]{var5, var6, var7};
            boolean var10000 = qe.L;
            var12 = new double[]{r(var0, var5, var3, var1), r(var0, var6, var3, var1), r(var0, var7, var3, var1)};
            var10 = var10000;
            var19 = var12[0];
            double var10001 = 0.0;
            if (!var10) {
               if (!(var19 > 0.0)) {
                  break label121;
               }

               var19 = var12[1];
               if (var10) {
                  break label124;
               }

               var10001 = 0.0;
            }

            if (!(var19 > var10001)) {
               break label121;
            }

            var19 = var12[2];
         }

         if (var19 > 0.0) {
            return;
         }
      }

      label109:
      if (var9 == null) {
         double[] var20 = var12;
         byte var25 = 0;
         if (!var10) {
            if (!(var12[0] <= 0.0)) {
               break label109;
            }

            var20 = var12;
            var25 = 1;
         }

         double var21 = var20[var25];
         double var26 = 0.0;
         if (!var10) {
            if (!(var21 <= 0.0)) {
               break label109;
            }

            var21 = var12[2];
            var26 = 0.0;
         }

         if (var21 <= var26) {
            return;
         }
      }

      ArrayList var13 = new ArrayList(4);
      ArrayList var14 = new ArrayList(2);
      int var15 = 0;

      List var24;
      label96: {
         while (true) {
            if (var15 < 3) {
               if (var10) {
                  break;
               }

               int var16 = (var15 + 1) % 3;
               double[] var22 = var12;
               if (!var10) {
                  if (var12[var15] <= 0.0) {
                     var13.add(var11[var15]);
                  }

                  var22 = var12;
               }

               double var28;
               int var23 = (var28 = var22[var15] - 0.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
               if (!var10) {
                  var23 = var23 <= 0 ? 1 : 0;
               }

               double var29;
               int var27 = (var29 = var12[var16] - 0.0) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
               if (!var10) {
                  var27 = var27 <= 0 ? 1 : 0;
               }

               if (var23 != var27) {
                  Vec3 var10003 = var11[var15];
                  Vec3 var10004 = var11[var16];
                  double var30;
                  int var10005 = (var30 = var12[var15] - 0.0) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                  if (!var10) {
                     var10005 = var10005 <= 0 ? 1 : 0;
                  }

                  Vec3 var17 = t(var0, var1, var3, var10003, var10004, (boolean)(var10005 != 0));
                  var13.add(var17);
                  var14.add(var17);
               }

               var15++;
               if (!var10) {
                  continue;
               }
            }

            var24 = var14;
            if (var10) {
               break label96;
            }

            if (var14.size() == 2) {
               var24 = var14;
               if (var10) {
                  break label96;
               }

               if (((Vec3)var14.get(0)).distanceToSqr((Vec3)var14.get(1)) > 1.0E-12) {
                  var8.add(new rg.p((Vec3)var14.get(0), (Vec3)var14.get(1)));
               }
            }
            break;
         }

         var24 = var9;
      }

      if (var24 != null) {
         var15 = 1;

         while (var15 + 1 < var13.size()) {
            var9.add(new rg.c((Vec3)var13.get(0), (Vec3)var13.get(var15), (Vec3)var13.get(var15 + 1)));
            var15++;
            if (var10) {
               break;
            }
         }
      }
   }

   private static Vec3 t(AABB var0, double var1, double var3, Vec3 var5, Vec3 var6, boolean var7) {
      double var9 = 0.0;
      double var11 = 1.0;
      int var13 = 0;
      boolean var8 = qe.L;

      while (var13 < 12) {
         double var14 = (var9 + var11) / 2.0;
         double var16;
         int var10000 = (var16 = r(var0, var5.lerp(var6, var14), var3, var1) - 0.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
         if (!var8) {
            var10000 = var10000 <= 0 ? 1 : 0;
         }

         label25: {
            if (var10000 == (var7 ? 1 : 0)) {
               var9 = var14;
               if (!var8) {
                  break label25;
               }
            }

            var11 = var14;
         }

         var13++;
         if (var8) {
            break;
         }
      }

      return var5.lerp(var6, (var9 + var11) / 2.0);
   }

   public static rg.x b(List<AABB> var0, double var1, double var3, double var5) {
      net.minecraft.world.phys.AABB var17 = null;
      AABB var8 = null;
      boolean var7 = qe.L;
      Iterator var9 = var0.iterator();

      while (true) {
         if (var9.hasNext()) {
            AABB var10 = (AABB)var9.next();
            if (var7) {
               break;
            }

            double var10000 = var1;
            if (!var7) {
               if (var1 < var10.minX) {
                  continue;
               }

               var10000 = var1;
            }

            AABB var10001 = var10;
            if (!var7) {
               if (var10000 >= var10.maxX) {
                  continue;
               }

               var10000 = var3;
               var10001 = var10;
            }

            label167: {
               double var19 = var10001.minZ;
               if (!var7) {
                  if (var10000 < var10001.minZ) {
                     continue;
                  }

                  var10000 = var3;
                  if (var7) {
                     break label167;
                  }

                  var19 = var10.maxZ;
               }

               if (var10000 >= var19) {
                  continue;
               }

               var10000 = var10.maxY;
            }

            if (!var7) {
               if (var10000 < var5 - 1.5) {
                  continue;
               }

               var10000 = var10.maxY;
            }

            double var23;
            int var14 = (var23 = var10000 - (var5 + 1.05)) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
            if (!var7) {
               if (var14 > 0 && !var7) {
                  continue;
               }

               var14 = 0;
            }

            int var11 = var14;

            label146: {
               for (AABB var13 : var0) {
                  if (var7) {
                     break label146;
                  }

                  label170: {
                     var10000 = var1;
                     var10001 = var13;
                     if (!var7) {
                        if (!(var1 >= var13.minX)) {
                           break label170;
                        }

                        var10000 = var1;
                        var10001 = var13;
                     }

                     label171: {
                        if (!var7) {
                           if (!(var10000 < var10001.maxX)) {
                              break label170;
                           }

                           var10000 = var3;
                           if (var7) {
                              break label171;
                           }

                           var10001 = var13;
                        }

                        if (!(var10000 >= var10001.minZ)) {
                           break label170;
                        }

                        var10000 = var3;
                     }

                     var10001 = var13;
                     if (!var7) {
                        if (!(var10000 < var13.maxZ)) {
                           break label170;
                        }

                        var10000 = var13.minY;
                        var10001 = var10;
                     }

                     double var22 = var10001.maxY;
                     double var10002 = 0.001;
                     if (!var7) {
                        if (!(var10000 <= var10001.maxY + 0.001)) {
                           break label170;
                        }

                        var10000 = var13.maxY;
                        var22 = var10.maxY;
                        var10002 = 0.001;
                     }

                     double var24;
                     int var16 = (var24 = var10000 - (var22 + var10002)) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                     if (!var7) {
                        if (var16 <= 0) {
                           break label170;
                        }

                        var16 = 1;
                     }

                     var11 = var16;
                     if (!var7) {
                        break;
                     }
                  }

                  if (var7) {
                     break;
                  }
               }

               if (var11 != 0) {
                  continue;
               }
            }

            label103: {
               var17 = var8;
               label102:
               if (!var7) {
                  if (var8 != null) {
                     var17 = var10;
                     if (var7) {
                        break label102;
                     }

                     if (!(Math.abs(var10.maxY - var5) < Math.abs(var8.maxY - var5))) {
                        var10000 = Math.abs(var10.maxY - var5);
                        if (!var7) {
                           if (var10000 != Math.abs(var8.maxY - var5)) {
                              break label103;
                           }

                           var17 = var10;
                           if (var7) {
                              break label102;
                           }

                           var10000 = var10.maxY;
                        }

                        if (!(var10000 > var8.maxY)) {
                           break label103;
                        }
                     }
                  }

                  var17 = var10;
               }

               var8 = var17;
            }

            if (!var7) {
               continue;
            }
         }

         if (var8 == null) {
            return null;
         }
         break;
      }

      return new rg.x(var8.minX, var8.minZ, var8.maxX, var8.maxZ, var8.maxY);
   }

   private rg() {
   }

   public record c(Vec3 a, Vec3 b, Vec3 c) {
   }

   public record g(List<rg.p> outline, List<rg.c> fill) {
   }

   public record p(Vec3 from, Vec3 to) {
   }

   public record x(double minX, double minZ, double maxX, double maxZ, double y) {
   }

   @FunctionalInterface
   public interface z {
      rg.x T(double var1, double var3);
   }
}
