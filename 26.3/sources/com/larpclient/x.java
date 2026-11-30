package com.larpclient;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class x {
   public static final double I = 1.5;
   public static final double E = 0.03;
   public static final double c = 0.99;
   public static final double Q = 0.8;
   public static final double R = 0.0172275;
   public static final double h = 0.1F;
   public static final int Y = 60;
   static final int r = 8;
   static final double z = 0.15625;
   static final double j = 0.15F;
   static final double f = 0.3125;
   static final double n = 0.3F;
   static final double d = 1.8F;
   private static final double w = 0.0103365;
   private static final Vec3[] W = new Vec3[]{
      Vec3.ZERO,
      new Vec3(0.0103365, 0.0, 0.0),
      new Vec3(-0.0103365, 0.0, 0.0),
      new Vec3(0.0, 0.0103365, 0.0),
      new Vec3(0.0, -0.0103365, 0.0),
      new Vec3(0.0, 0.0, 0.0103365),
      new Vec3(0.0, 0.0, -0.0103365)
   };
   public static final x.e y = new x.k();

   public static x.n t(x.a var0, x.e var1) {
      x.n var3 = new x.n();
      boolean var10000 = qe.L;
      Vec3 var4 = var0.position();
      Vec3 var5 = var0.velocity();
      boolean var2 = var10000;
      int var6 = 0;

      while (var6 < 60) {
         double var7 = var1.water(var4) ? 0.8 : 0.99;
         var5 = new Vec3(var5.x, var5.y - 0.03, var5.z).scale(var7);
         Vec3 var9 = var4.add(var5);
         double var10 = var1.clip(var4, var9);
         Vec3[] var12 = var3.J;
         int var10001 = var6;
         Vec3 var10002 = var4;
         if (!var2) {
            var3.J[var6] = var4;
            var12 = var3.w;
            var10001 = var6;
            var10002 = var10 < 1.0 ? var4.add(var5.scale(var10)) : var9;
         }

         var12[var10001] = var10002;
         if (!var2) {
            var3.Y[var6] = D(var0.age() + var6 + 1);
            var3.U = var6 + 1;
            if (var10 < 1.0) {
               var3.S = var3.w[var6];
               if (!var2) {
                  break;
               }
            }

            var4 = var9;
            var6++;
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   public static List<x.n> I(x.a var0, x.e var1) {
      boolean var10000 = qe.L;
      ArrayList var3 = new ArrayList(3);
      boolean var2 = var10000;
      ArrayList var4 = var3;
      if (!var2) {
         var3.add(t(var0, var1));
         var3.add(t(var0.step(var1), var1));
         if (var0.age() > 0) {
            var3.add(t(var0.back(), var1));
         }

         var4 = var3;
      }

      return var4;
   }

   public static List<x.n> n(Vec3 var0, Vec3 var1, Vec3 var2, int var3, x.e var4) {
      List var6 = I(x.a.thrown(var0, var1, var2).after(var3, var4), var4);
      int var7 = 1;
      boolean var5 = qe.L;

      List var10000;
      while (true) {
         if (var7 < W.length) {
            var10000 = var6;
            if (var5) {
               break;
            }

            var6.add(t(x.a.thrown(var0, var1.add(W[var7]), var2).after(var3, var4), var4));
            var7++;
            if (!var5) {
               continue;
            }
         }

         var10000 = var6;
         break;
      }

      return var10000;
   }

   public static List<x.n> S(Vec3 var0, Vec3 var1, Vec3 var2, x.e var3) {
      ArrayList var5 = new ArrayList(W.length);
      Vec3[] var6 = W;
      boolean var4 = qe.L;
      int var7 = var6.length;
      int var8 = 0;

      ArrayList var10000;
      while (true) {
         if (var8 < var7) {
            Vec3 var9 = var6[var8];
            var10000 = var5;
            if (var4) {
               break;
            }

            var5.add(t(x.a.thrown(var0, var1.add(var9), var2), var3));
            var8++;
            if (!var4) {
               continue;
            }
         }

         var10000 = var5;
         break;
      }

      return var10000;
   }

   public static x.j c(Vec3 var0, float var1, float var2, Vec3 var3, x.e var4, double var5) {
      int var10000 = (com.larpclient.DecompiledValues.integer(qe.L));
      float var8 = Math.max(-90.0F, Math.min(var2, 0.0F));
      boolean var7 = com.larpclient.DecompiledValues.bool(var10000);
      int var9 = 0;

      while (true) {
         while (true) {
            float var10;
            var10 = Math.max(-90.0F, var8 - var9);
            Vec3 var11 = m(var1, var10);
            label30:
            if (I(t(x.a.thrown(var0, var11, var3), var4), var0, var11.scale(1.5).add(var3), var4) != null) {
               x.h var12 = U(S(var0, var11, var3, var4), var0, var3, var11, var4);
               if (var7) {
                  continue;
               }

               x.h var13 = var12;
               if (!var7) {
                  if (var12 == null) {
                     break label30;
                  }

                  var13 = var12;
               }

               double var15;
               var10000 = (var15 = var13.reliability() - var5) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
               if (var7) {
                  break;
               }

               if (var10000 >= 0) {
                  return new x.j(var10, var12);
               }
            }

            float var16;
            var10000 = (var16 = var10 - -90.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
            break;
         }

         if (var10000 <= 0) {
            return null;
         }

         var9++;
      }
   }

   public static double D(int var0) {
      return Math.max(0.0F, Math.min(0.3F, (var0 - 2) / 20.0F));
   }

   static AABB A(Vec3 var0) {
      return new AABB(var0.x - 0.15625, var0.y - 0.15F, var0.z - 0.15625, var0.x + 0.15625, var0.y - 0.15F + 0.3125, var0.z + 0.15625);
   }

   static AABB S(Vec3 var0) {
      return new AABB(var0.x - 0.3F, var0.y, var0.z - 0.3F, var0.x + 0.3F, var0.y + 1.8F, var0.z + 0.3F);
   }

   public static Vec3 m(float var0, float var1) {
      float var2 = (float) (Math.PI / 180.0);
      return new Vec3(-Mth.sin(var0 * var2) * Mth.cos(var1 * var2), -Mth.sin(var1 * var2), Mth.cos(var0 * var2) * Mth.cos(var1 * var2)).normalize();
   }

   public static x.r I(x.n var0, Vec3 var1, Vec3 var2, x.e var3) {
      int var5 = 0;
      boolean var4 = qe.L;

      while (var5 < var0.U) {
         Vec3 var6 = var1.add(var2.scale(var5));
         int var10000 = (com.larpclient.DecompiledValues.integer(A(var6).inflate(var0.Y[var5]).clip(var0.J[var5], var0.w[var5]).isEmpty()));
         if (!var4) {
            if (var10000 != 0) {
               var5++;
               if (!var4) {
                  continue;
               }
               break;
            }

            var10000 = var5;
         }

         label23: {
            if (!var4) {
               if (var10000 <= 0) {
                  break label23;
               }

               double var9;
               var10000 = (var9 = var3.clip(var1, var6) - 1.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
            }

            if (var10000 < 0) {
               return null;
            }
         }

         Vec3 var7 = var0.J[var5];
         boolean var8 = S(var7).inflate(D(var5 + 1)).clip(var6, var6.add(var2)).isPresent();
         return new x.r(var5 + 1, var7, var8);
      }

      return null;
   }

   public static x.h U(List<x.n> var0, Vec3 var1, Vec3 var2, Vec3 var3, x.e var4) {
      Vec3 var5 = var3.normalize();
      x.r var6 = I((x.n)var0.get(0), var1, var5.scale(1.5).add(var2), var4);
      return var6 == null ? null : c(var0, var1, var2, var5, var6);
   }

   private static x.h c(List<x.n> var0, Vec3 var1, Vec3 var2, Vec3 var3, x.r var4) {
      int var6 = 0;
      boolean var5 = qe.L;
      int var7 = 0;

      for (x.n var9 : var0) {
         Vec3[] var10 = W;
         Vec3[] var10000 = var10;

         label35:
         while (true) {
            int var11 = var10000.length;
            int var12 = 0;

            while (var12 < var11) {
               var10000 = var10;
               if (var5) {
                  continue label35;
               }

               Vec3 var13 = var10[var12];
               if (!var5) {
                  var7++;
                  if (I(var9, var1, var3.add(var13).scale(1.5).add(var2), y) != null) {
                     var6++;
                  }

                  var12++;
               }

               if (var5) {
                  break;
               }
            }

            if (var5) {
               return new x.h(var3, var4, var6, var7);
            }
            break;
         }
      }

      return new x.h(var3, var4, var6, var7);
   }

   public static x.h h(List<x.n> var0, Vec3 var1, Vec3 var2, x.e var3) {
      x.h var42 = null;
      x.h var43 = null;
      x.n var5 = (x.n)var0.get(0);
      boolean var10000 = qe.L;
      Vec3 var6 = var1.add(0.0, 0.006249994F, 0.0);
      boolean var4 = var10000;
      ArrayList var7 = new ArrayList();
      int var8 = 1;

      while (var8 < var5.U) {
         label111: {
            Vec3 var9 = var6.add(var2.scale(var8));
            Vec3 var10 = var5.J[var8];
            Vec3 var11 = var5.w[var8].subtract(var10);
            double var12 = var11.lengthSqr();
            label110:
            if (!(var12 < 1.0E-9)) {
               Vec3 var14 = var10.subtract(var9);
               double var15 = 1.5 * var8;
               double var17 = 2.0 * var11.dot(var14);
               double var19 = var14.lengthSqr() - var15 * var15;
               double var21 = var17 * var17 - 4.0 * var12 * var19;
               double var40 = var21;
               if (!var4) {
                  if (var21 < 0.0) {
                     break label110;
                  }

                  var40 = (0.15625 + var5.Y[var8]) / Math.sqrt(var12);
               }

               double var23 = var40;
               double var25 = Math.sqrt(var21);
               double[] var27 = new double[]{(-var17 - var25) / (2.0 * var12), (-var17 + var25) / (2.0 * var12)};
               int var28 = var27.length;
               int var29 = 0;

               while (var29 < var28) {
                  double var30 = var27[var29];
                  if (!var4) {
                     if (var4) {
                        break label111;
                     }

                     if (var30 >= -var23 && !var4 && var30 <= 1.0 + var23) {
                        var7.add(var10.add(var11.scale(var30)).subtract(var9));
                     }

                     var29++;
                  }

                  if (var4) {
                     break;
                  }
               }
            }

            var8++;
         }

         if (var4) {
            break;
         }
      }

      ArrayList var32 = new ArrayList();
      Iterator var33 = var7.iterator();

      while (true) {
         if (var33.hasNext()) {
            Vec3 var35 = (Vec3)var33.next();
            if (var4) {
               break;
            }

            Vec3 var41 = var35;
            if (!var4) {
               if (var35.lengthSqr() < 1.0E-12) {
                  continue;
               }

               var41 = var35.normalize();
            }

            Vec3 var37 = var41;
            x.r var39 = I(var5, var1, var37.scale(1.5).add(var2), var3);
            if (var39 != null) {
               var32.add(new x.h(var37, var39, 0, 0));
            }

            if (!var4) {
               continue;
            }
         }

         var32.sort(Comparator.comparingInt(var0x -> var0x.nominal().tick()));
         break;
      }

      x.h var34 = null;
      int var36 = 0;

      while (true) {
         if (var36 < Math.min(8, var32.size())) {
            var42 = c(var0, var1, var2, ((x.h)var32.get(var36)).direction(), ((x.h)var32.get(var36)).nominal());
            if (var4) {
               break;
            }

            label60: {
               x.h var38 = var42;
               var43 = var34;
               label59:
               if (!var4) {
                  if (var34 != null) {
                     var43 = var38;
                     if (var4) {
                        break label59;
                     }

                     if (var38.score() <= var34.score()) {
                        break label60;
                     }
                  }

                  var43 = var38;
               }

               var34 = var43;
            }

            var36++;
            if (!var4) {
               continue;
            }
         }

         var42 = var34;
         break;
      }

      return var42;
   }

   private x() {
   }

   public record a(Vec3 position, Vec3 velocity, int age) {
      public static x.a thrown(Vec3 var0, Vec3 var1, Vec3 var2) {
         return new x.a(var0.subtract(0.0, 0.1F, 0.0), var1.scale(1.5).add(var2), 0);
      }

      public x.a step(x.e var1) {
         double var2 = var1.water(this.position) ? 0.8 : 0.99;
         Vec3 var4 = new Vec3(this.velocity.x, this.velocity.y - 0.03, this.velocity.z).scale(var2);
         return new x.a(this.position.add(var4), var4, this.age + 1);
      }

      public x.a back() {
         return new x.a(this.position.subtract(this.velocity), this.velocity.scale(1.0101010101010102).add(0.0, 0.03, 0.0), this.age - 1);
      }

      public x.a after(int var1, x.e var2) {
         x.a var4 = this;
         boolean var3 = qe.L;
         int var5 = 0;

         x.a var10000;
         while (true) {
            if (var5 < var1) {
               var10000 = var4;
               if (var3) {
                  break;
               }

               var4 = var4.step(var2);
               var5++;
               if (!var3) {
                  continue;
               }
            }

            var10000 = var4;
            break;
         }

         return var10000;
      }
   }

   public interface e {
      double clip(Vec3 var1, Vec3 var2);

      boolean water(Vec3 var1);
   }

   public record h(Vec3 direction, x.r nominal, int score, int samples) {
      public double reliability() {
         boolean var1 = qe.L;
         x.h var10000 = this;
         if (!var1) {
            if (this.samples == 0) {
               return 0.0;
            }

            var10000 = this;
         }

         return (double)var10000.score / this.samples;
      }
   }

   public record j(float pitch, x.h plan) {
   }

   private static final class k implements x.e {
      @Override
      public double clip(Vec3 var1, Vec3 var2) {
         return 1.0;
      }

      @Override
      public boolean water(Vec3 var1) {
         return false;
      }
   }

   public static final class n {
      final Vec3[] J = new Vec3[60];
      final Vec3[] w = new Vec3[60];
      final double[] Y = new double[60];
      int U;
      Vec3 S;

      public int Z() {
         return this.U;
      }

      public Vec3 j() {
         return this.S;
      }
   }

   public record r(int tick, Vec3 point, boolean burst) {
   }
}
