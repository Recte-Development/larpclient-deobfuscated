package com.larpclient;

import com.larpclient.module.Module;
import java.util.List;
import net.minecraft.world.phys.Vec3;

public final class hr {
   public static int W;
   private static  String[] a;
   private static  String[] b;

   public static hr.g a(List<r4.x> var0, double var1, hr.v var3) {
      hr.v var20 = null;
      List<r4.x> var24 = null;
      r4.x var25 = null;
      List<r4.x> var27 = null;
      r4.x var28 = null;
      r4.x var30 = null;
      int var4 = W;
      int var10000 = var0.size();
      if (var4 == 0) {
         if (var10000 < 2) {
            return hr.g.EMPTY;
         }

         double var34;
         var10000 = (var34 = var1 - ((r4.x)var0.getLast()).time() - var3.duration) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
      }

      label180: {
         label185: {
            if (var4 == 0) {
               if (var10000 >= 0) {
                  return hr.g.EMPTY;
               }

               var20 = var3;
               if (var4 != 0) {
                  break label185;
               }

               var10000 = (com.larpclient.DecompiledValues.integer(var3.smoothing));
            }

            if (var10000 == 0) {
               var10000 = 1;
               break label180;
            }

            var20 = var3;
         }

         var10000 = Math.clamp(var20.subdivisions, 1, 4);
      }

      int var5 = var10000;
      hr.j var6 = new hr.j(var0.size() * var5 * 12);
      hr.j var7 = new hr.j(var0.size() * var5 * 20 + var0.size() * 4);
      int var8 = 1;

      while (var8 < var0.size()) {
         r4.x var9 = (r4.x)var0.get(var8 - 1);
         Object var22 = var0.get(var8);

         label161:
         while (true) {
            r4.x var10 = (r4.x)var22;
            label159:
            if (var4 == 0) {
               label157:
               if (var9.stroke() == var10.stroke()) {
                  double var35;
                  int var23 = (var35 = var9.tip().distanceToSqr(var10.tip()) - 1.0E-9) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
                  if (var4 == 0) {
                     if (var23 < 0) {
                        break label157;
                     }

                     var23 = var8;
                  }

                  label150: {
                     int var10001;
                     byte var10002;
                     label149: {
                        label148: {
                           if (var4 == 0) {
                              if (var23 <= 1) {
                                 break label148;
                              }

                              var24 = var0;
                              var10001 = var8;
                              var10002 = 2;
                              if (var4 != 0) {
                                 break label149;
                              }

                              var23 = ((r4.x)var0.get(var8 - 2)).stroke();
                           }

                           if (var23 == var9.stroke()) {
                              var24 = var0;
                              var10001 = var8;
                              var10002 = 2;
                              break label149;
                           }
                        }

                        var25 = var9;
                        break label150;
                     }

                     var25 = (r4.x)var24.get(var10001 - var10002);
                  }

                  r4.x var11;
                  label137: {
                     int var33;
                     label136: {
                        label135: {
                           var11 = var25;
                           var23 = var8;
                           var33 = 1;
                           if (var4 == 0) {
                              if (var8 + 1 >= var0.size()) {
                                 break label135;
                              }

                              var27 = var0;
                              var33 = var8 + 1;
                              if (var4 != 0) {
                                 break label136;
                              }

                              var23 = ((r4.x)var0.get(var33)).stroke();
                              var33 = var9.stroke();
                           }

                           if (var23 == var33) {
                              var27 = var0;
                              var33 = var8 + 1;
                              break label136;
                           }
                        }

                        var28 = var10;
                        break label137;
                     }

                     var28 = (r4.x)var27.get(var33);
                  }

                  r4.x var12 = var28;
                  int var13 = var8 - 1;

                  label123: {
                     while (var13 > 0) {
                        var22 = var0.get(var13 - 1);
                        if (var4 != 0) {
                           continue label161;
                        }

                        var23 = ((r4.x)var22).stroke();
                        if (var4 != 0) {
                           break label123;
                        }

                        if (var23 != var9.stroke()) {
                           break;
                        }

                        var13--;
                        if (var4 != 0) {
                           break;
                        }
                     }

                     var23 = var8;
                  }

                  int var14 = var23;

                  label109: {
                     while (var14 + 1 < var0.size()) {
                        var22 = var0;
                        if (var4 != 0) {
                           continue label161;
                        }

                        var30 = (r4.x)var0.get(var14 + 1);
                        if (var4 != 0) {
                           break label109;
                        }

                        if (var30.stroke() != var9.stroke()) {
                           break;
                        }

                        var14++;
                        if (var4 != 0) {
                           break;
                        }
                     }

                     var30 = var11;
                  }

                  hr.w var15 = e(var30, var9, var10, var12, 0.0, var8 - 1 - var13, var14 - var13, var1, var3);
                  int var16 = 1;

                  while (var16 <= var5) {
                     double var17 = (double)var16 / var5;
                     hr.w var19 = e(var11, var9, var10, var12, var17, var8 - 1 - var13 + var17, var14 - var13, var1, var3);
                     S(var6, var7, var15, var19, var3, var9.serial() + (var10.serial() - var9.serial()) * var17);
                     var15 = var19;
                     if (var4 != 0) {
                        break label159;
                     }

                     var16++;
                     if (var4 != 0) {
                        break;
                     }
                  }

                  var23 = (com.larpclient.DecompiledValues.integer(var3.sparks));
                  if (var4 == 0) {
                     if (!var3.sparks) {
                        break label157;
                     }

                     long var36;
                     var23 = (var36 = var10.serial() % 7L - 0L) == 0L ? 0 : (var36 < 0L ? -1 : 1);
                  }

                  if (var4 == 0) {
                     if (var23 != 0) {
                        break label157;
                     }

                     var23 = var8;
                  }

                  if (var23 > 1) {
                     Q(var7, var9, var10, var1, var3);
                  }
               }

               var8++;
            }

            if (var4 != 0) {
               return new hr.g(var6, var7);
            }
            break;
         }
      }

      return new hr.g(var6, var7);
   }

   private static hr.w e(r4.x var0, r4.x var1, r4.x var2, r4.x var3, double var4, double var6, int var8, double var9, hr.v var11) {
      int var12;
      Vec3 var13;
      Vec3 var15;
      double var16;
      label44: {
         label43: {
            var12 = W;
            var13 = var11.smoothing ? gd.H(var0.tip(), var1.tip(), var2.tip(), var3.tip(), var4) : var1.tip().lerp(var2.tip(), var4);
            Vec3 var14 = var11.smoothing ? gd.H(var0.root(), var1.root(), var2.root(), var3.root(), var4) : var1.root().lerp(var2.root(), var4);
            var15 = var14.subtract(var13);
            var16 = var15.length();
            if (var12 == 0) {
               if (!(var16 < 1.0E-8)) {
                  break label43;
               }

               var15 = new Vec3(0.0, -1.0, 0.0);
            }

            if (var12 == 0) {
               break label44;
            }
         }

         var15 = var15.scale(1.0 / var16);
      }

      double var18 = Math.clamp((var9 - (var1.time() + (var2.time() - var1.time()) * var4)) / var11.duration, 0.0, 1.0);
      double var20 = Math.clamp(var6 / Math.max(1.0, var8 * 0.2), 0.0, 1.0);
      var20 = var20 * var20 * (3.0 - 2.0 * var20);
      double var22 = Math.pow(1.0 - var18, 1.65) * var20;
      double var24 = var16 * var11.width * (0.78 + 0.22 * Math.cos(var18 * 3.0)) * Math.sqrt(var22);
      hr.v var10000 = var11;
      if (var12 == 0) {
         if (var11.style.equals(a(-21724, 19364))) {
            var24 *= 0.7 + 0.3 * (1.0 - var18);
         }

         var10000 = var11;
      }

      int var26 = gb.o(var10000.secondary, var11.primary, 1.0 - var18 * 0.8);
      int var29 = (com.larpclient.DecompiledValues.integer(var11.style.equals(a(-21722, -13218))));
      if (var12 == 0) {
         if (var29 == 0) {
            return new hr.w(var13, var15, var24, var26, var22 * var11.intensity);
         }

         var29 = gb.C((float)((0.53 + var18 * 0.35 + var9 * 0.08) % 1.0), 0.5F, 1.0F);
      }

      int var27 = var29;
      var26 = gb.o(var26, var27, 0.45);
      return new hr.w(var13, var15, var24, var26, var22 * var11.intensity);
   }

   private static void S(hr.j var0, hr.j var1, hr.w var2, hr.w var3, hr.v var4, double var5) {
      hr.v var20 = null;
      int var7;
      int var10000;
      var7 = W;
      double var21;
      var10000 = (var21 = var2.width - 1.0E-7) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
      label80:
      if (var7 == 0) {
         if (var10000 < 0) {
            double var22;
            var10000 = (var22 = var3.width - 1.0E-7) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
            if (var7 != 0) {
               break label80;
            }

            if (var10000 < 0) {
               return;
            }
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var4.style.equals(a(-21721, -18371))));
      }

      int var8 = var10000;
      var10000 = var8;
      if (var7 == 0) {
         var10000 = var8 != 0 ? gb.o(var2.color, -16317420, 0.95) : var2.color;
      }

      int var9 = var10000;
      var10000 = var8;
      if (var7 == 0) {
         var10000 = var8 != 0 ? gb.o(var3.color, -16317420, 0.95) : var3.color;
      }

      double var11;
      label83: {
         int var10 = var10000;
         V(var0, var2, var3, 1.0, 0.8, var9, var10, 0.0, var8 != 0 ? 0.68 : 0.09);
         V(var0, var2, var3, 0.8, 0.12, var9, var10, var8 != 0 ? 0.68 : 0.09, var8 != 0 ? 0.85 : 0.32);
         V(var0, var2, var3, 0.12, 0.0, var9, var10, var8 != 0 ? 0.85 : 0.32, 0.05);
         var11 = var4.style.equals(a(-21723, -3628)) ? 0.009 : 0.014;
         v(var1, var2, var3, 0.0, var11, gb.o(var2.color, -1, 0.72), gb.o(var3.color, -1, 0.72), 0.92);
         v(var1, var2, var3, 0.56, var11 * 0.46, var2.color, var3.color, 0.34);
         var10000 = var8;
         if (var7 == 0) {
            if (var8 != 0) {
               v(var1, var2, var3, 0.95, var11 * 0.65, var2.color, var3.color, 0.7);
            }

            var20 = var4;
            if (var7 != 0) {
               break label83;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var4.style.equals(a(-21723, -3628))));
         }

         if (var10000 != 0) {
            double var13 = Math.sin(var5 * 1.3);
            double var15 = Math.max(0.0, var13) * Math.max(0.0, var13);
            v(var1, var2, var3, 0.84, var11 * 0.5, gb.o(var2.color, var4.secondary, 0.7), gb.o(var3.color, var4.secondary, 0.7), 0.48 * var15);
         }

         var20 = var4;
      }

      if (var20.halo) {
         v(var1, var2, var3, 0.0, var11 * 4.5, var2.color, var3.color, 0.085);
         v(var1, var2, var3, 0.0, var11 * 2.5, var2.color, var3.color, 0.13);
      }
   }

   private static void V(hr.j var0, hr.w var1, hr.w var2, double var3, double var5, int var7, int var8, double var9, double var11) {
      j(
         var0,
         var1.at(var3),
         var2.at(var3),
         var2.at(var5),
         var1.at(var5),
         gb.b(var7, var1.opacity * var9),
         gb.b(var8, var2.opacity * var9),
         gb.b(var8, var2.opacity * var11),
         gb.b(var7, var1.opacity * var11)
      );
   }

   private static void v(hr.j var0, hr.w var1, hr.w var2, double var3, double var5, int var7, int var8, double var9) {
      Vec3 var11 = var1.at(var3);
      Vec3 var12 = var2.at(var3);
      Vec3 var13 = var1.axis.scale(var5 * Math.sqrt(Math.max(0.0, var1.opacity)) * 0.5);
      Vec3 var14 = var2.axis.scale(var5 * Math.sqrt(Math.max(0.0, var2.opacity)) * 0.5);
      int var15 = gb.b(var7, var1.opacity * var9);
      int var16 = gb.b(var8, var2.opacity * var9);
      j(var0, var11.add(var13), var12.add(var14), var12.subtract(var14), var11.subtract(var13), var15, var16, var16, var15);
   }

   private static void Q(hr.j var0, r4.x var1, r4.x var2, double var3, hr.v var5) {
      int var10000 = W;
      double var7 = var3 - var2.time();
      int var6 = var10000;
      double var9 = Math.min(0.3, var5.duration * 1.2);
      double var20 = var7;
      if (var6 == 0) {
         if (var7 < 0.0) {
            return;
         }

         var20 = var7;
      }

      if (!(var20 >= var9)) {
         Vec3 var11 = var2.tip().subtract(var1.tip());
         Vec3 var21 = var11;
         if (var6 == 0) {
            if (var11.lengthSqr() < 1.0E-4) {
               return;
            }

            var21 = var2.root().subtract(var2.tip()).normalize();
         }

         Vec3 var12 = var21;
         double var13 = (var2.serial() & 1L) == 0L ? -1.0 : 1.0;
         Vec3 var15 = var11.normalize().scale(0.3).add(var12.cross(new Vec3(0.0, 0.0, 1.0)).scale(var13 * 0.25));
         Vec3 var16 = var2.tip().add(var15.scale(var7)).add(0.0, -0.18 * var7 * var7, 0.0);
         Vec3 var17 = var16.subtract(var15.scale(0.035));
         Vec3 var18 = new Vec3(-var15.y, var15.x, 0.0).normalize().scale(0.0025 * (1.0 - var7 / var9));
         int var19 = gb.b(gb.o(var5.primary, -1, 0.55), (1.0 - var7 / var9) * var5.intensity * 0.8);
         j(var0, var16.add(var18), var17.add(var18), var17.subtract(var18), var16.subtract(var18), var19, 0, 0, var19);
      }
   }

   private static void j(hr.j var0, Vec3 var1, Vec3 var2, Vec3 var3, Vec3 var4, int var5, int var6, int var7, int var8) {
      var0.R(var1, var5);
      var0.R(var2, var6);
      var0.R(var3, var7);
      var0.R(var4, var8);
   }

   private hr() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record g(hr.j body, hr.j light) {
      public static final hr.g EMPTY = new hr.g(new hr.j(0), new hr.j(0));

      public int vertices() {
         return this.body.O() + this.light.O();
      }
   }

   public static final class j {
      private final float[] x;
      private final int[] r;
      private int N;

      private j(int var1) {
         this.x = new float[var1 * 3];
         this.r = new int[var1];
      }

      public int O() {
         return this.N;
      }

      public boolean q() {
         int var1 = hr.W;
         int var10000 = this.N;
         if (var1 == 0) {
            var10000 = this.N == 0 ? 1 : 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      public float t(int var1) {
         return this.x[var1 * 3];
      }

      public float V(int var1) {
         return this.x[var1 * 3 + 1];
      }

      public float L(int var1) {
         return this.x[var1 * 3 + 2];
      }

      public int O(int var1) {
         return this.r[var1];
      }

      private void R(Vec3 var1, int var2) {
         this.x[this.N * 3] = (float)var1.x;
         this.x[this.N * 3 + 1] = (float)var1.y;
         this.x[this.N * 3 + 2] = (float)var1.z;
         this.r[this.N++] = var2;
      }
   }

   public record v(
      String style,
      double duration,
      double width,
      double intensity,
      int primary,
      int secondary,
      boolean halo,
      boolean sparks,
      boolean smoothing,
      int subdivisions
   ) {
      public v(
         String style,
         double duration,
         double width,
         double intensity,
         int primary,
         int secondary,
         boolean halo,
         boolean sparks,
         boolean smoothing,
         int subdivisions
      ) {
         int var10000 = hr.W;
         
         this.style = style;
         this.duration = duration;
         this.width = width;
         this.intensity = intensity;
         this.primary = primary;
         int var14 = var10000;
         this.secondary = secondary;
         this.halo = halo;
         this.sparks = sparks;
         this.smoothing = smoothing;
         this.subdivisions = subdivisions;
         if (var14 != 0) {
            Module.Z = !Module.Z;
         }
      }
   }

   private record w(Vec3 tip, Vec3 axis, double width, int color, double opacity) {
      Vec3 at(double var1) {
         return this.tip.add(this.axis.scale(this.width * var1));
      }
   }
}
