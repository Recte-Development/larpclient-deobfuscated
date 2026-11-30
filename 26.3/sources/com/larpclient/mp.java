package com.larpclient;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;

public final class mp {
   private static mu.a Q;
   private static mp.b J;
   private static mu.a H;
   private static mp.j a;
   private static mu.a p;
   private static mp.j x;
   public static boolean Z;
   private static  String b;

   private static mp.c I(float[] var0, int var1) {
      int var2 = var1 * 5;
      return new mp.c(Math.round(var0[var2] * 1000000.0F), Math.round(var0[var2 + 1] * 1000000.0F), Math.round(var0[var2 + 2] * 1000000.0F));
   }

   private static int H(mp.c var0, mp.c var1) {
      int var10000 = (Z ? 1 : 0);
      int var3 = Integer.compare(var0.x, var1.x);
      boolean var2 = (boolean)(var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 == 0) {
            var3 = Integer.compare(var0.y, var1.y);
         }

         var10000 = var3;
      }

      if (!var2) {
         var10000 = var10000 == 0 ? Integer.compare(var0.z, var1.z) : var3;
      }

      return var10000;
   }

   private static boolean D(double var0, double var2, double var4) {
      boolean var6;
      int var9;
      label89: {
         label92: {
            var6 = Z;
            double var10000 = var0;
            if (!var6) {
               if (!(var0 < -0.014)) {
                  break label92;
               }

               var10000 = var2;
            }

            double var10001 = -0.035;
            if (!var6) {
               if (!(var10000 < -0.035)) {
                  break label92;
               }

               var10000 = var4;
               var10001 = -0.113 - 0.65 * var2;
            }

            double var14;
            var9 = (var14 = var10000 - var10001) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
            if (var6) {
               break label89;
            }

            if (var9 > 0) {
               var9 = 1;
               break label89;
            }
         }

         var9 = 0;
      }

      int var7;
      label73: {
         label93: {
            var7 = var9;
            double var10 = var0;
            if (!var6) {
               if (!(var0 < -0.024)) {
                  break label93;
               }

               var10 = var2;
            }

            if (!var6) {
               if (!(var10 > -0.092)) {
                  break label93;
               }

               var10 = var2;
            }

            label94: {
               double var13 = 0.095;
               if (!var6) {
                  if (!(var10 < 0.095)) {
                     break label93;
                  }

                  var10 = var4;
                  if (var6) {
                     break label94;
                  }

                  var13 = -0.094;
               }

               if (!(var10 > var13)) {
                  break label93;
               }

               var10 = var4;
            }

            double var15;
            var9 = (var15 = var10 - -0.027) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
            if (var6) {
               break label73;
            }

            if (var9 < 0) {
               var9 = 1;
               break label73;
            }
         }

         var9 = 0;
      }

      int var8 = var9;
      var9 = var7;
      if (!var6) {
         if (var7 == 0) {
            if (var6) {
               return (boolean)(var8 != 0);
            }

            if (var8 == 0) {
               return false;
            }
         }

         var9 = 1;
      }

      return (boolean)(var9 != 0);
   }

   public static mp.b C(mu.a var0) {
      boolean var1 = Z;
      mu.a var10000 = var0;
      if (!var1) {
         if (var0 == Q) {
            return J;
         }

         var10000 = var0;
      }

      mp.j var2 = b(var10000, false, false);
      boolean[] var3 = new boolean[var2.joints.length];
      int var4 = 0;

      while (var4 < var3.length) {
         int var10002 = var2.joints[var4];
         if (!var1) {
            var10002 = var10002 == 1 ? 1 : 0;
         }

         var3[var4] = (boolean)(var10002 != 0);
         var4++;
         if (var1) {
            break;
         }
      }

      Q = var0;
      J = new mp.b(var2.mesh, var3);
      return J;
   }

   public static mp.j y(mu.a var0) {
      boolean var1 = Z;
      mu.a var10000 = var0;
      if (!var1) {
         if (var0 == H) {
            return a;
         }

         a = b(var0, true, false);
         var10000 = var0;
      }

      H = var10000;
      return a;
   }

   public static mp.j O(mu.a var0) {
      boolean var1 = Z;
      mu.a var10000 = var0;
      if (!var1) {
         if (var0 == p) {
            return x;
         }

         x = b(var0, true, true);
         var10000 = var0;
      }

      p = var10000;
      return x;
   }

   private static int z(double var0, double var2, double var4, double var6, boolean var8) {
      boolean var9;
      double var10000;
      label115: {
         double var10001;
         label116: {
            var9 = Z;
            var10000 = var0;
            if (!var9) {
               if (var0 < -0.014) {
                  var10000 = var2;
                  var10001 = -0.095;
                  if (var9) {
                     break label116;
                  }

                  if (var2 < -0.095) {
                     var10000 = var4;
                     var10001 = -0.05 + (-var2 - 0.095) * 0.42;
                     if (var9) {
                        break label116;
                     }

                     if (var4 > var10001) {
                        byte var25 = (byte)(var8 ? 1 : 0);
                        if (!var9) {
                           var25 = (byte)((var8 ? 1 : 0) != 0 ? 1 : -1);
                        }

                        return var25;
                     }
                  }
               }

               var10000 = var2;
            }

            if (var9) {
               break label115;
            }

            var10001 = -0.104;
         }

         if (var10000 < var10001) {
            double var33;
            int var30 = (var33 = var0 - 0.026) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
            if (!var9) {
               var30 = var30 < 0 ? 3 : 4;
            }

            return var30;
         }

         var10000 = var2;
      }

      double var34;
      int var26 = (var34 = var10000 - -0.104) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
      if (!var9) {
         if (var26 > 0) {
            double var35;
            int var38 = (var35 = var2 - 0.096) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
            if (var9) {
               return var38;
            }

            if (var38 < 0) {
               double var36;
               int var39 = (var36 = var6 - 0.095) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
               if (var9) {
                  return var39;
               }

               if (var39 < 0) {
                  double[] var10 = new double[]{0.096, 0.035, -0.005, -0.045, -0.08, -0.104};
                  double[] var11 = new double[]{-0.031, -0.038, -0.039, -0.036, -0.025, -0.014};
                  double[] var12 = new double[]{0.09, 0.095, 0.095, 0.088, 0.074, 0.062};
                  double[] var13 = new double[]{-0.067, -0.063, -0.052, -0.039, -0.035, -0.05};
                  int var14 = 0;

                  double[] var31;
                  int var10002;
                  label88: {
                     while (var14 < var10.length - 2) {
                        var10000 = var2;
                        var31 = var10;
                        var10002 = var14;
                        if (var9) {
                           break label88;
                        }

                        var10002 = var14 + 1;
                        if (var9) {
                           break label88;
                        }

                        if (!(var2 < var10[var10002])) {
                           break;
                        }

                        var14++;
                        if (var9) {
                           break;
                        }
                     }

                     var10000 = var10[var14] - var2;
                     var31 = var10;
                     var10002 = var14;
                  }

                  double var15 = Math.clamp(var10000 / (var31[var10002] - var10[var14 + 1]), 0.0, 1.0);
                  double var17 = var11[var14] + (var11[var14 + 1] - var11[var14]) * var15;
                  double var19 = var12[var14] + (var12[var14 + 1] - var12[var14]) * var15;
                  double var21 = var13[var14] + (var13[var14 + 1] - var13[var14]) * var15;
                  var10000 = var2;
                  if (!var9) {
                     var10000 = var2 < -0.06 ? 0.016 : 0.01;
                  }

                  double var23 = var10000;
                  var10000 = var0 - var17;
                  double var32 = var4 - var21;
                  if (!var9) {
                     if (Math.hypot(var10000, var32) < var23) {
                        return 1;
                     }

                     var10000 = Math.hypot(var0 - var19, var4 - var21);
                     var32 = var23;
                  }

                  double var37;
                  int var40 = (var37 = var10000 - var32) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
                  if (var9) {
                     return var40;
                  }

                  if (var40 < 0) {
                     return 2;
                  }
               }
            }
         }

         var26 = 0;
      }

      return var26;
   }

   private static mp.j b(mu.a var0, boolean var1, boolean var2) {


      java.util.Collection var82 = null;
      int[] var88 = null;
      int var92 = 0;
      int var93 = 0;
      int var94 = 0;
      int[] var10000 = (int[])Z;
      float[] var4 = var0.vertices();
      boolean var3 = (boolean)var10000;
      int var5 = var0.colors().length;
      int[] var6 = new int[var5 / 3];
      HashMap var7 = new HashMap();
      HashMap var8 = new HashMap();
      int var9 = 0;

      label452:
      while (true) {
         var10000 = var9;
         int var10001 = var6.length;

         label450:
         while (true) {
            if (var10000 >= var10001) {
               break label452;
            }

            double var10 = 0.0;
            double var12 = 0.0;
            double var14 = 0.0;
            double var16 = 1.0;
            double var18 = -1.0;
            int var20 = 0;

            while (true) {
               if (var20 < 3) {
                  var10000 = (var9 * 3 + var20) * 5;
                  if (var3) {
                     break;
                  }

                  int var21 = var10000;
                  var10 += var4[var21] / 3.0;
                  var12 += var4[var21 + 1] / 3.0;
                  var14 += var4[var21 + 2] / 3.0;
                  var16 = Math.min(var16, var4[var21 + 1]);
                  var18 = Math.max(var18, var4[var21 + 1]);
                  var20++;
                  if (!var3) {
                     continue;
                  }
               }

               int var10002;
               label439: {
                  var10002 = (var1 ? 1 : 0);
                  if (!var3) {
                     if ((var1 ? 1 : 0) != 0) {
                        var10002 = z(var10, var12, var14, var18 - var16, var2);
                        break label439;
                     }

                     var10002 = (D(var10, var12, var14) ? 1 : 0);
                  }

                  if (!var3) {
                     var10002 = var10002 != 0 ? 1 : 0;
                  }
               }

               var6[var9] = var10002;
               var10000 = 0;
               break;
            }

            var20 = var10000;

            while (var20 < 3) {
               int var69 = var9 * 3 + var20;
               var10000 = var9;
               var10001 = 3;
               if (var3) {
                  continue label450;
               }

               label459: {
                  int var22 = var9 * 3 + (var20 + 1) % 3;
                  mp.c var23 = I(var4, var69);
                  mp.c var24 = I(var4, var22);
                  var8.putIfAbsent(var23, var69);
                  var8.putIfAbsent(var24, var22);
                  mp.c var81 = var23;
                  if (!var3) {
                     if (var23.equals(var24)) {
                        break label459;
                     }

                     var81 = var23;
                  }

                  mp.h var25 = H(var81, var24) < 0 ? new mp.h(var23, var24) : new mp.h(var24, var23);
                  var7.computeIfAbsent(var25, var0x -> new ArrayList<>()).add(new mp.g(var9, var69, var22));
               }

               var20++;
               if (var3) {
                  break;
               }
            }

            var9++;
            if (var3) {
               break label452;
            }
            break;
         }
      }

      ArrayList var26 = new ArrayList();
      int var27 = 0;

      while (true) {
         if (var27 < var6.length) {
            var82 = var26;
            if (var3) {
               break;
            }

            var26.add(new HashSet());
            var27++;
            if (!var3) {
               continue;
            }
         }

         var82 = var7.values();
         break;
      }

      Iterator var28 = var82.iterator();

      while (true) {
         if (var28.hasNext()) {
            var10000 = (int[])((ArrayList)var28.next());
            if (var3) {
               break;
            }

            label398: {
               Object var11 = var10000;
               Object var84 = var11;
               if (!var3) {
                  if (var11.size() != 2) {
                     break label398;
                  }

                  ((Set)var26.get(((mp.g)var11.get(0)).face)).add(((mp.g)var11.get(1)).face);
                  var84 = var26.get(((mp.g)var11.get(1)).face);
               }

               ((Set)var84).add(((mp.g)var11.get(0)).face);
            }

            if (!var3) {
               continue;
            }
         }

         var10000 = (int[])var6.clone();
         break;
      }

      int[] var29 = var10000;
      int var30 = 0;

      while (true) {
         if (var30 < var6.length) {
            if (var3) {
               break;
            }

            Object var85 = var26.get(var30);

            label383: {
               int var34;
               int var38;
               label382:
               while (true) {
                  int var86 = ((Set)var85).size();
                  if (!var3) {
                     var86 = var86 == 3 ? 1 : 0;
                  }

                  int var32 = var86;
                  Iterator var13 = ((Set)var26.get(var30)).iterator();

                  while (var13.hasNext()) {
                     var85 = var13;
                     if (var3) {
                        continue label382;
                     }

                     var38 = (Integer)var13.next();
                     int var97 = var6[var30];
                     if (!var3) {
                        var97 = var97 != var6[var38] ? 1 : 0;
                     }

                     var32 &= var97;
                     if (var3) {
                        break;
                     }
                  }

                  var86 = var32;
                  if (!var3) {
                     if (var32 == 0) {
                        break label383;
                     }

                     var86 = (var1 ? 1 : 0);
                  }

                  if (!var3) {
                     int var98;
                     label369: {
                        if (var86 != 0) {
                           var88 = var6;
                           var98 = var30;
                           if (var3) {
                              break label369;
                           }

                           if (var6[var30] < 0) {
                              break label383;
                           }
                        }

                        var88 = var6;
                        var98 = (Integer)((Set)var26.get(var30)).iterator().next();
                     }

                     var86 = var88[var98];
                  }

                  var34 = var86;
                  var38 = 1;
                  Iterator var15 = ((Set)var26.get(var30)).iterator();

                  while (true) {
                     if (!var15.hasNext()) {
                        break label382;
                     }

                     var85 = (Integer)var15.next();
                     if (var3) {
                        break;
                     }

                     int var44 = var85;
                     int var99 = var6[var44];
                     if (!var3) {
                        var99 = var99 == var34 ? 1 : 0;
                     }

                     var38 &= var99;
                     if (var3) {
                        break label382;
                     }
                  }
               }

               if (var38 != 0) {
                  var29[var30] = var34;
               }
            }

            var30++;
            if (!var3) {
               continue;
            }
         }

         var6 = var29;
         break;
      }

      ArrayList var31 = new ArrayList();
      HashMap var33 = new HashMap();
      Iterator var35 = var7.entrySet().iterator();

      label339:
      while (true) {
         if (var35.hasNext()) {
            Entry var39 = (Entry)var35.next();
            ArrayList var41 = (ArrayList)var39.getValue();
            if (var3) {
               break;
            }

            int var89 = var41.size();
            if (!var3) {
               if (var89 != 2) {
                  continue;
               }

               var89 = var6[((mp.g)var41.get(0)).face];
            }

            if (var89 == var6[((mp.g)var41.get(1)).face]) {
               continue;
            }

            for (mp.g var17 : var41) {
               if (var3) {
                  continue label339;
               }

               if (!var3 && var6[var17.face] >= 0) {
                  var31.add(var17);
               }

               if (var3) {
                  break;
               }
            }

            mp.c var46 = ((mp.h)var39.getKey()).a;
            mp.c var50 = ((mp.h)var39.getKey()).b;
            var33.computeIfAbsent(var46, var0x -> new HashSet<>()).add(var50);
            var33.computeIfAbsent(var50, var0x -> new HashSet<>()).add(var46);
            if (!var3) {
               continue;
            }
         }

         if (var31.size() > 512) {
            throw new IllegalStateException(b);
         }
         break;
      }

      HashMap var36 = new HashMap();
      HashSet var40 = new HashSet();

      label308:
      for (Object var90 : var33.keySet()) {
         label306:
         while (true) {
            mp.c var91 = (mp.c)var90;

            ArrayList var51;
            label303:
            while (true) {
               mp.c var47 = var91;
               if (!var40.add(var47)) {
                  continue label308;
               }

               var51 = new ArrayList();
               ArrayDeque var55 = new ArrayDeque();
               var55.add(var47);

               label300:
               while (!var55.isEmpty()) {
                  mp.c var19 = (mp.c)var55.removeFirst();
                  var92 = (var51.add(var19) ? 1 : 0);
                  if (var3) {
                     break label303;
                  }

                  Iterator var64 = ((Set)var33.get(var19)).iterator();

                  while (true) {
                     if (var64.hasNext()) {
                        var91 = (mp.c)var64.next();
                        if (var3) {
                           continue label303;
                        }

                        mp.c var70 = var91;
                        if (var40.add(var70)) {
                           var55.addLast(var70);
                        }

                        if (!var3) {
                           continue;
                        }
                     }

                     if (var3) {
                        break label300;
                     }
                     break;
                  }
               }

               var92 = 5;
               break;
            }

            float[] var59 = new float[var92];

            for (mp.c var71 : var51) {
               if (!var3) {
                  int var74 = 0;

                  while (var74 < 5) {
                     var90 = var59;
                     if (var3) {
                        continue label306;
                     }

                     var59[var74] += var4[var8.get(var71) * 5 + var74] / var51.size();
                     var74++;
                     if (var3) {
                        break;
                     }
                  }

                  if (!var3) {
                     continue;
                  }
               }
               break;
            }

            for (mp.c var72 : var51) {
               var90 = var36;
               if (var3) {
                  continue label306;
               }

               var36.put(var72, var59);
               if (var3) {
                  break;
               }
            }

            if (var3) {
               break label308;
            }
            break;
         }
      }

      ArrayList var43 = new ArrayList();
      Iterator var48 = var31.iterator();

      while (true) {
         if (var48.hasNext()) {
            mp.g var52 = (mp.g)var48.next();
            int var56 = var0.colors()[var52.from];
            var93 = -16777216;
            if (var3) {
               break;
            }

            int var60 = -16777216;
            byte var66 = 0;

            label243: {
               while (var66 < 24) {
                  var60 |= (int)((var56 >>> var66 & 0xFF) * 0.72) << var66;
                  if (var3) {
                     break label243;
                  }

                  var66 += 8;
                  if (var3) {
                     break;
                  }
               }

               var43.add(new mp.w(var52.to, var52.from, (float[])var36.get(I(var4, var52.from)), var60, var6[var52.face]));
            }

            if (!var3) {
               continue;
            }
         }

         var93 = 0;
         break;
      }

      int var49 = var93;
      int[] var53 = var6;
      int var57 = var53.length;
      int var61 = 0;

      while (true) {
         if (var61 < var57) {
            var94 = var53[var61];
            if (var3) {
               break;
            }

            int var67 = var94;
            if (!var3) {
               if (var67 >= 0) {
                  var49 += 3;
               }

               var61++;
            }

            if (!var3) {
               continue;
            }
         }

         var94 = var49 + var43.size() * 3;
         break;
      }

      int var54 = var94;
      float[] var58 = new float[var54 * 5];
      int[] var62 = new int[var54];
      int[] var68 = new int[var54];
      int var73 = 0;
      int var75 = 0;

      while (var75 < var5) {
         label215: {
            var10000 = var6;
            if (!var3) {
               if (var6[var75 / 3] < 0) {
                  break label215;
               }

               System.arraycopy(var4, var75 * 5, var58, var73 * 5, 5);
               var62[var73] = var0.colors()[var75];
               var10000 = var68;
            }

            var10000[var73++] = var6[var75 / 3];
         }

         var75++;
         if (var3) {
            break;
         }
      }

      for (mp.w var77 : var43) {
         System.arraycopy(var4, var77.from * 5, var58, var73 * 5, 5);
         System.arraycopy(var4, var77.to * 5, var58, (var73 + 1) * 5, 5);
         float[] var96 = var77.center;
         int var101 = 0;

         label203:
         while (true) {
            System.arraycopy(var96, var101, var58, (var73 + 2) * 5, 5);
            int var78 = 0;

            while (var78 < 3) {
               var58[(var73 + var78) * 5 + 3] = 0.58F;
               var96 = var58;
               var101 = (var73 + var78) * 5;
               if (var3) {
                  continue label203;
               }

               var58[var101 + 4] = 0.52F;
               var62[var73 + var78] = var77.color;
               var68[var73 + var78] = var77.joint;
               var78++;
               if (var3) {
                  break;
               }
            }

            var73 += 3;
            if (var3) {
               return new mp.j(new mu.a(var58, var62, var0.minimumY(), var0.height()), var68);
            }
            break;
         }
      }

      return new mp.j(new mu.a(var58, var62, var0.minimumY(), var0.height()), var68);
   }

   private mp() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public record b(mu.a mesh, boolean[] arm) {
   }

   private record c(int x, int y, int z) {
   }

   private record g(int face, int from, int to) {
   }

   private record h(mp.c a, mp.c b) {
   }

   public record j(mu.a mesh, int[] joints) {
   }

   private record w(int from, int to, float[] center, int color, int joint) {
   }
}
