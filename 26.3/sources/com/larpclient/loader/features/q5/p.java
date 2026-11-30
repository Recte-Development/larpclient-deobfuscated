package com.larpclient.loader.features.q5;

import com.larpclient.h_;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class p {
   private static final int d = 4;
   private static final int v = 8;
   public static final double Q = 0.35;
   private static final List<AABB> q = List.of(new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
   private static final float[] w = new float[]{0.0F, 10.0F, -10.0F, 20.0F, -20.0F, 30.0F, -30.0F, 40.0F, -40.0F};
   private static final float[] E = new float[]{0.0F};
   private static final float[] C = Arrays.copyOfRange(w, 1, w.length);
   private static final double X = 15.0;
   private static final int a = 6;

   public static int V(double var0) {
      return Mth.floor(var0 + 1.0E-6) - 1;
   }

   public static List<Integer> f(int var0, int var1) {
      ArrayList var6 = null;
      ArrayList var3 = new ArrayList();
      boolean var10000 = e.d;
      int var4 = Math.max(var1, var0 - 4 + 1);
      boolean var2 = var10000;
      var3.add(var0);
      int var5 = var0 - 1;

      while (true) {
         if (var5 >= var4) {
            var6 = var3;
            if (var2) {
               break;
            }

            var3.add(var5);
            var5--;
            if (!var2) {
               continue;
            }
         }

         var6 = List.copyOf(var3);
         break;
      }

      return var6;
   }

   public static List<List<BlockPos>> U(Vec3 var0, AABB var1, Vec3 var2, List<Integer> var3, boolean var4, Predicate<BlockPos> var5, Predicate<BlockPos> var6) {
      java.util.List<net.minecraft.core.BlockPos> var13 = null;
      boolean var10000 = e.d;
      ArrayList var8 = new ArrayList();
      boolean var7 = var10000;
      Iterator var9 = var3.iterator();

      while (true) {
         if (var9.hasNext()) {
            int var10 = (Integer)var9.next();
            var13 = D(var0, var1, var2, var10);
            if (var7) {
               break;
            }

            List var11 = var13;
            List var14 = var8;
            if (!var7) {
               var8.add(var11);
               if (!var4) {
                  continue;
               }

               var14 = e(var11, var5, var6);
            }

            List var12 = var14;
            if (!var7 && !var12.isEmpty()) {
               var8.add(var12);
            }

            if (!var7) {
               continue;
            }
         }

         var13 = List.copyOf(var8);
         break;
      }

      return var13;
   }

   public static List<BlockPos> e(List<BlockPos> var0, Predicate<BlockPos> var1, Predicate<BlockPos> var2) {
      LinkedHashSet var4 = new LinkedHashSet();
      boolean var10000 = e.d;
      Iterator var5 = var0.iterator();
      boolean var3 = var10000;

      label66:
      while (true) {
         Iterator var10 = var5;

         label64:
         while (var10.hasNext()) {
            BlockPos var6 = (BlockPos)var5.next();
            var10000 = var1.test(var6);
            if (!var3) {
               if (!var10000) {
                  continue label66;
               }

               var10000 = S(var6, var2);
            }

            if (var10000) {
               continue label66;
            }

            Iterator var7 = Plane.HORIZONTAL.iterator();

            while (var7.hasNext()) {
               var10 = var7;
               if (var3) {
                  continue label64;
               }

               label72: {
                  Direction var8 = (Direction)var7.next();
                  BlockPos var9 = var6.relative(var8);
                  var10000 = var0.contains(var9);
                  if (!var3) {
                     if (var10000) {
                        break label72;
                     }

                     var10000 = var1.test(var9);
                  }

                  if (!var3) {
                     if (!var10000) {
                        break label72;
                     }

                     var10000 = S(var9, var2);
                  }

                  if (!var3 && var10000) {
                     var4.add(var9);
                  }
               }

               if (var3) {
                  break;
               }
            }

            if (var3) {
               return var4.stream().limit(8L).toList();
            }
            continue label66;
         }

         return var4.stream().limit(8L).toList();
      }
   }

   private static boolean S(BlockPos var0, Predicate<BlockPos> var1) {
      boolean var10000 = e.d;
      Direction[] var3 = Direction.values();
      boolean var2 = var10000;
      int var4 = var3.length;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            Direction var6 = var3[var5];
            if (!var2) {
               var10000 = var1.test(var0.relative(var6));
               if (var2) {
                  break;
               }

               if (var10000) {
                  return true;
               }

               var5++;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   public static List<BlockPos> D(Vec3 var0, AABB var1, Vec3 var2, int var3) {
      boolean var10000 = e.d;
      Vec3 var5 = new Vec3(var2.x, 0.0, var2.z);
      boolean var4 = var10000;
      double var29 = var5.lengthSqr();
      if (!var4) {
         if (var29 > 0.36) {
            var5 = var5.normalize().scale(0.6);
         }

         var29 = Math.clamp(var1.getXsize() * 0.5 - 0.001, 0.0, 0.49);
      }

      double var6 = var29;
      double var8 = Math.clamp(var1.getZsize() * 0.5 - 0.001, 0.0, 0.49);
      LinkedHashSet var10 = new LinkedHashSet();
      BlockPos var11 = new BlockPos(Mth.floor(var0.x), var3, Mth.floor(var0.z));
      var10.add(var11);

      label62:
      for (double var15 : new double[]{0.0, 0.5, 1.0}) {
         Vec3 var17 = var0.add(var5.scale(var15));
         double[] var30 = new double[]{-var6, 0.0, 0.0};
         double[] var10001 = var30;

         label60:
         while (true) {
            var10001[2] = var6;
            double[] var18 = var30;
            double[] var31 = var18;

            label57:
            while (true) {
               int var19 = var31.length;
               int var20 = 0;

               while (true) {
                  if (var20 >= var19) {
                     break label57;
                  }

                  double var21 = var18[var20];
                  var30 = new double[3];
                  var10001 = var30;
                  if (var4) {
                     continue label60;
                  }

                  var30[0] = -var8;
                  var30[1] = 0.0;
                  var30[2] = var8;
                  double[] var23 = var30;
                  int var24 = var23.length;
                  int var25 = 0;

                  while (var25 < var24) {
                     var31 = var23;
                     if (var4) {
                        continue label57;
                     }

                     double var26 = var23[var25];
                     var10.add(new BlockPos(Mth.floor(var17.x + var21), var3, Mth.floor(var17.z + var26)));
                     var25++;
                     if (var4) {
                        break;
                     }
                  }

                  var20++;
                  if (var4) {
                     break label57;
                  }
               }
            }

            if (var4) {
               break label62;
            }
            break;
         }
      }

      ArrayList var28 = new ArrayList(var10);
      var28.remove(var11);
      var28.sort(Comparator.comparingDouble(var1x -> Vec3.atCenterOf(var1x).multiply(1.0, 0.0, 1.0).distanceToSqr(var0.multiply(1.0, 0.0, 1.0))));
      var28.addFirst(var11);
      List var32 = List.copyOf(var28.subList(0, Math.min(9, var28.size())));
      if (f.E != 0) {
         e.d = !var4;
      }

      return var32;
   }

   public static int Z(List<Boolean> var0, int var1) {
      int var10000 = (e.d ? 1 : 0);
      int var3 = var0.indexOf(true);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         label39:
         if (var3 < 0) {
            var10000 = (var0.isEmpty() ? 1 : 0);
            if (!var2) {
               if (var10000 != 0) {
                  break label39;
               }

               var10000 = var1;
            }

            if (!var2) {
               if (var10000 < 0) {
                  return 0;
               }

               var10000 = var1;
            }

            if (var2) {
               return var10000;
            }

            if (var10000 < var0.size()) {
               return var1;
            }

            return 0;
         }

         var10000 = var3;
      }

      return var10000;
   }

   public static List<Vec3> r(BlockPos var0) {
      Vec3 var2 = Vec3.atCenterOf(var0);
      boolean var10000 = e.d;
      ArrayList var3 = new ArrayList(27);
      boolean var1 = var10000;
      double[] var4 = new double[]{0.3, 0.0, -0.3};
      int var5 = var4.length;
      int var6 = 0;

      while (var6 < var5) {
         double[] var19 = var4;
         int var10001 = var6;

         label41:
         while (true) {
            double var7 = var19[var10001];
            double[] var9 = new double[]{0.0, -0.3, 0.3};
            int var10 = var9.length;
            int var11 = 0;

            while (true) {
               if (var11 < var10) {
                  double var12 = var9[var11];
                  double[] var14 = new double[]{0.0, -0.3, 0.3};
                  if (var1) {
                     break;
                  }

                  int var15 = var14.length;
                  int var16 = 0;

                  while (var16 < var15) {
                     var19 = var14;
                     var10001 = var16;
                     if (var1) {
                        continue label41;
                     }

                     double var17 = var14[var16];
                     var3.add(var2.add(var12, var7, var17));
                     var16++;
                     if (var1) {
                        break;
                     }
                  }

                  var11++;
                  if (!var1) {
                     continue;
                  }
               }

               var6++;
               break;
            }

            if (var1) {
               return var3;
            }
            break;
         }
      }

      return var3;
   }

   public static Vec3 s(List<Vec3> var0, Vec3 var1, float var2, float var3, Predicate<Vec3> var4) {
      double[] var6 = new double[var0.size()];
      ArrayList var7 = new ArrayList(var0.size());
      int var8 = 0;
      boolean var5 = e.d;

      while (true) {
         if (var8 < var0.size()) {
            Vec3 var9 = ((Vec3)var0.get(var8)).subtract(var1);
            double var10 = Math.hypot(var9.x, var9.z);
            float var12 = (float)Math.toDegrees(Math.atan2(var9.z, var9.x)) - 90.0F;
            if (var5) {
               break;
            }

            float var13 = (float)(-Math.toDegrees(Math.atan2(var9.y, var10)));
            float var10002 = Math.abs(Mth.wrapDegrees(var12 - var2)) + Math.abs(var13 - var3);
            double var16;
            int var10003 = (var16 = var10 - 0.35) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
            if (!var5) {
               var10003 = var10003 < 0 ? 1000 : 0;
            }

            var6[var8] = var10002 + var10003;
            var7.add(var8);
            var8++;
            if (!var5) {
               continue;
            }
         }

         var7.sort(Comparator.comparingDouble(var1x -> var6[var1x]));
         break;
      }

      Iterator var14 = var7.iterator();

      Object var10000;
      while (true) {
         if (var14.hasNext()) {
            int var15 = (Integer)var14.next();
            var10000 = var4;
            if (var5) {
               break;
            }

            if (var4.test(((Vec3)var0.get(var15)).subtract(var1))) {
               var10000 = var0.get(var15);
               break;
            }

            if (!var5) {
               continue;
            }
         }

         return null;
      }

      return (Vec3)var10000;
   }

   public static float i(Vec3 var0, float var1) {
      boolean var2 = e.d;
      double var10000 = var0.x * var0.x;
      double var10001 = var0.z * var0.z;
      if (!var2) {
         if (var10000 + var10001 < 1.0E-8) {
            return var1;
         }

         var10000 = -var0.z;
         var10001 = -var0.x;
      }

      return (float)Math.toDegrees(Math.atan2(var10000, var10001)) - 90.0F;
   }

   public static boolean a(float var0) {
      int var10000 = (e.d ? 1 : 0);
      double var2 = Mth.wrapDegrees(var0 - 45.0F);
      boolean var1 = (var10000 != 0);
      double var5;
      var10000 = (var5 = Math.abs(var2 - Math.round(var2 / 90.0) * 90L) - 15.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
      if (!var1) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public static float[] F(BlockPos var0, Direction var1, List<Vec3> var2, Vec3 var3, float var4, float var5, float var6, Predicate<Vec3> var7) {
      boolean var10000 = e.d;
      float[] var9 = H(var0, var1, var3, var4, var5, var7);
      boolean var8 = var10000;
      float[] var11 = var9;
      if (!var8) {
         if (var9 == null) {
            Vec3 var10 = s(var2, var3, var4, var6, var7);
            Vec3 var12 = var10;
            if (!var8) {
               if (var10 == null) {
                  return null;
               }

               var12 = var3;
            }

            return h_.J(var12, var10);
         }

         var11 = var9;
      }

      return var11;
   }

   public static float[] H(BlockPos var0, Direction var1, Vec3 var2, float var3, float var4, Predicate<Vec3> var5) {
      boolean var6 = e.d;
      if (a(var3)) {
         return x(w, var0, var1, var2, var3, var4, var5);
      }

      float[] var7 = x(E, var0, var1, var2, var3, var4, var5);
      float[] var10000 = var7;
      if (!var6) {
         if (var7 != null) {
            return var7;
         }

         var10000 = C;
      }

      return x(var10000, var0, var1, var2, var3, var4, var5);
   }

   private static float[] x(float[] var0, BlockPos var1, Direction var2, Vec3 var3, float var4, float var5, Predicate<Vec3> var6) {
      float var15 = 0;
      Float var14 = null;
      ArrayList var8 = new ArrayList(var0.length);
      float[] var9 = var0;
      int var10 = var9.length;
      boolean var7 = e.d;
      int var11 = 0;

      while (true) {
         if (var11 < var10) {
            float var12 = var9[var11];
            if (var7) {
               break;
            }

            var8.add(var4 + var12);
            var11++;
            if (!var7) {
               continue;
            }
         }

         var8.sort(Comparator.comparingDouble(var1x -> Math.abs(Mth.wrapDegrees(var1x - var5))));
         break;
      }

      Iterator var13 = var8.iterator();

      byte var10000;
      while (true) {
         if (var13.hasNext()) {
            var14 = (Float)var13.next();
            var15 = U(var1, var2, var3, var14, var6);
            var10000 = (byte)(Float.isNaN(var15) ? 1 : 0);
            if (var7) {
               break;
            }

            if (var10000 == 0) {
               var10000 = 2;
               break;
            }

            if (!var7) {
               continue;
            }
         }

         return null;
      }

      float[] var16 = new float[var10000];
      var16[0] = var14;
      var16[1] = var15;
      return var16;
   }

   private static float U(BlockPos var0, Direction var1, Vec3 var2, float var3, Predicate<Vec3> var4) {
      ArrayList var17 = null;
      ArrayList var18 = null;
      Float var19 = null;
      boolean var10000 = e.d;
      ArrayList var6 = new ArrayList();
      int var7 = 0;
      boolean var5 = var10000;

      label83: {
         while (true) {
            if (var7 <= 180) {
               float var8 = var7 * 0.5F;
               BlockHitResult var9 = AABB.clip(q, var2, var2.add(Vec3.directionFromRotation(var8, var3).scale(8.0)), var0);
               if (var5) {
                  break;
               }

               if (!var5) {
                  label75:
                  if (var9 != null) {
                     label73: {
                        Direction var16 = var1;
                        if (!var5) {
                           if (var1 == null) {
                              break label73;
                           }

                           var16 = var9.getDirection();
                        }

                        if (var16 != var1) {
                           break label75;
                        }
                     }

                     var6.add(var8);
                  }

                  var7++;
               }

               if (!var5) {
                  continue;
               }
            }

            var17 = var6;
            if (var5) {
               break label83;
            }

            if (var6.isEmpty()) {
               return Float.NaN;
            }
            break;
         }

         var17 = new ArrayList(6);
      }

      ArrayList var13 = var17;
      double var14 = Math.max(1.0, var6.size() / 6.0);
      double var10 = var14 / 2.0;

      while (true) {
         if (var10 < var6.size()) {
            var18 = var13;
            if (var5 || var5) {
               break;
            }

            if (var13.size() < 6) {
               var13.add((Float)var6.get((int)var10));
               var10 += var14;
               if (!var5) {
                  continue;
               }
            }
         }

         var18 = var6.get(var6.size() / 2);
         break;
      }

      float var15 = (Float)var18;
      var13.sort(Comparator.comparingDouble(var1x -> Math.abs(var1x - var15)));
      Iterator var11 = var13.iterator();

      while (true) {
         if (var11.hasNext()) {
            var19 = (Float)var11.next();
            if (var5) {
               break;
            }

            float var12 = var19;
            if (var4.test(Vec3.directionFromRotation(var12, var3))) {
               return var12;
            }

            if (!var5) {
               continue;
            }
         }

         var19 = Float.NaN;
         break;
      }

      return var19;
   }

   public static float[] N(BlockPos var0, Vec3 var1, float var2, float var3, float var4, Predicate<Vec3> var5, Predicate<Vec3> var6) {
      boolean var10000 = e.d;
      List var8 = r(var0);
      float[] var9 = F(var0, null, var8, var1, var2, var3, var4, var5);
      boolean var7 = var10000;
      float[] var10 = var9;
      if (!var7) {
         var10 = var9 != null ? var9 : F(var0, null, var8, var1, var2, var3, var4, var6);
      }

      return var10;
   }

   public static float[] Y(
      BlockPos var0, Direction var1, List<Vec3> var2, Vec3 var3, float var4, float var5, float var6, Predicate<Vec3> var7, Predicate<Vec3> var8, boolean var9
   ) {
      boolean var10 = e.d;
      boolean var10000 = a(var4);
      if (!var10) {
         var10000 = !var10000;
      }

      boolean var11 = var10000;
      float[] var12 = var11 ? C : w;
      float[] var13 = var11 ? x(E, var0, var1, var3, var4, var5, var7) : null;
      float[] var15 = var13;
      if (!var10) {
         if (var13 == null && var11) {
            var13 = x(E, var0, var1, var3, var4, var5, var8);
         }

         var15 = var13;
      }

      if (!var10) {
         if (var15 == null) {
            var13 = x(var12, var0, var1, var3, var4, var5, var7);
         }

         var15 = var13;
      }

      if (!var10) {
         if (var15 == null) {
            var13 = x(var12, var0, var1, var3, var4, var5, var8);
         }

         var15 = var13;
      }

      if (!var10) {
         if (var15 == null && var9) {
            BlockPos var16 = var0;
            Direction var10001 = var1;
            List var10002 = var2;
            Vec3 var10003 = var3;
            float var10004 = var4;
            float var10005 = var5;
            float var10006 = var6;
            if (!var10) {
               var13 = F(var0, var1, var2, var3, var4, var5, var6, var7);
               if (var13 != null) {
                  return var13;
               }

               var16 = var0;
               var10001 = var1;
               var10002 = var2;
               var10003 = var3;
               var10004 = var4;
               var10005 = var5;
               var10006 = var6;
            }

            return F(var16, var10001, var10002, var10003, var10004, var10005, var10006, var8);
         }

         var15 = var13;
      }

      return var15;
   }

   public static boolean n(BlockPos var0, Vec3 var1, Vec3 var2, double var3) {
      return AABB.clip(q, var1, var1.add(var2.normalize().scale(var3)), var0) != null;
   }

   public static Vec3 l(Vec3 var0, Vec3 var1, double var2) {
      boolean var10000 = e.d;
      Vec3 var5 = new Vec3(var1.x, 0.0, var1.z);
      boolean var4 = var10000;
      Vec3 var6 = var5;
      if (!var4) {
         if (var5.lengthSqr() > 1.0E-8) {
            var5 = var5.normalize().scale(var2);
         }

         var6 = new Vec3(var0.x, 0.0, var0.z).add(var5);
      }

      return var6;
   }

   public static double Y(double var0, boolean var2, boolean var3, double var4) {
      boolean var6 = e.d;
      boolean var10000 = var2;
      if (!var6) {
         if (!var2) {
            return var0;
         }

         var10000 = var3;
      }

      return var10000 ? var4 : 0.0;
   }

   public static boolean d(int var0) {
      boolean var1 = e.d;
      int var10000 = var0;
      if (!var1) {
         var10000 = var0 <= 1 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public static boolean K(AABB var0, Vec3 var1, double var2, Predicate<AABB> var4) {
      return var4.test(
         new AABB(
            var0.minX + 1.0E-7 + var1.x,
            var0.minY - var2 - 1.0E-7,
            var0.minZ + 1.0E-7 + var1.z,
            var0.maxX - 1.0E-7 + var1.x,
            var0.minY,
            var0.maxZ - 1.0E-7 + var1.z
         )
      );
   }

   public static BlockPos P(List<BlockPos> var0, Predicate<BlockPos> var1, Predicate<BlockPos> var2, Predicate<BlockPos> var3) {
      boolean var10000 = e.d;
      Iterator var5 = var0.iterator();
      boolean var4 = var10000;

      while (var5.hasNext()) {
         Object var12 = var5.next();

         label46:
         while (true) {
            BlockPos var6 = (BlockPos)var12;
            if (!var1.test(var6)) {
               break;
            }

            Direction[] var7 = Direction.values();
            int var8 = var7.length;
            int var9 = 0;

            while (var9 < var8) {
               var12 = var7[var9];
               if (var4) {
                  continue label46;
               }

               label40: {
                  Object var10 = var12;
                  if (var10 != Direction.UP) {
                     BlockPos var11 = var6.relative((Direction)var10);
                     if (var4) {
                        break label40;
                     }

                     if (var2.test(var11) && var3.test(var11)) {
                        return var11;
                     }
                  }

                  var9++;
               }

               if (var4) {
                  break;
               }
            }

            if (var4) {
               return null;
            }
            break;
         }
      }

      return null;
   }

   private p() {
   }
}
