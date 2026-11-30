package com.larpclient.loader.features.q8;

import com.larpclient.q2;
import com.larpclient.sd;
import java.util.HashMap;
import java.util.Random;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;

public final class j7 {
   public static final int h = 3200;
   public static final int y = 8192;
   public static final int k = 128;
   private final double[] z = new double[3200];
   private final double[] U = new double[3200];
   private final double[] D = new double[3200];
   private final double[] f = new double[3200];
   private final double[] W = new double[3200];
   private final double[] r = new double[3200];
   private final double[] C = new double[3200];
   private final double[] q = new double[3200];
   private final double[] A = new double[3200];
   private final double[] F = new double[3200];
   private final double[] N = new double[3200];
   private final double[] j = new double[3200];
   private final double[] g = new double[3200];
   private final int[] O = new int[3200];
   private final HashMap<Long, com.larpclient.loader.features.q8.j7.y> x = new HashMap<>();
   private final Random m = new Random(1397641047L);
   private Vec3 Q;
   private com.larpclient.loader.features.q8.j7.j P;
   private int a;
   private int b;
   private int T;
   private long E;
   private final double[] S = new double[3200];
   private static  String c;

   public void H() {
      this.Q = null;
      this.P = null;
      this.a = this.b = this.T = 0;
      this.E = 0L;
      this.x.clear();
      this.m.setSeed(1397641047L);
   }

   public int J() {
      return this.a;
   }

   public int H$I() {
      return this.b;
   }

   public int I() {
      return this.x.size();
   }

   public static long y(int var0, int var1) {
      return (long)var0 << 32 ^ var1 & 4294967295L;
   }

   private void D(int var1, Vec3 var2, boolean var3) {
      double[] var9;
      double var10;
      int var10001;
      double var10002;
      label14: {
         double var5 = this.m.nextDouble() * Math.PI * 2.0;
         double var7 = Math.sqrt(this.m.nextDouble()) * this.P.radius();
         int var10000 = __$h.e;
         this.z[var1] = var2.x + Math.cos(var5) * var7;
         int var4 = var10000;
         var9 = this.D;
         var10001 = var1;
         var10002 = var2.z;
         var10 = Math.sin(var5);
         if (var4 == 0) {
            var9[var1] = var10002 + var10 * var7;
            var9 = this.U;
            var10001 = var1;
            var10002 = var2.y;
            if (var3) {
               var10 = this.m.nextDouble() * 24.0 - 6.0;
               break label14;
            }

            var10 = 16.0;
         }

         var10 += this.m.nextDouble() * 2.0;
      }

      var9[var10001] = var10002 + var10;
      this.C[var1] = this.m.nextDouble() * Math.PI * 2.0;
      this.q[var1] = 0.8 + this.m.nextDouble() * 1.6;
      this.A[var1] = 0.018 + Math.pow(this.m.nextDouble(), 3.0) * 0.065;
      this.f[var1] = this.z[var1];
      this.W[var1] = this.U[var1];
      this.r[var1] = this.D[var1];
   }

   public void A(Vec3 var1, com.larpclient.loader.features.q8.j7.j var2, com.larpclient.loader.features.q8.j7.v var3) {
      j7 var10000 = null;
      j7 var21 = null;
      j7 var23 = null;
      int var24 = 0;
      int var25 = 0;
      j7 var26 = null;
      j7 var27 = null;
      int var4;
      com.larpclient.loader.features.q8.j7.j var20;
      label166: {
         label165: {
            var4 = __$h.e;
            var10000 = this;
            label164:
            if (var4 == 0) {
               if (this.Q != null && !(var1.distanceToSqr(this.Q) > var2.radius() * var2.radius())) {
                  var10000 = this;
                  if (var4 != 0) {
                     break label164;
                  }

                  if (this.P != null) {
                     var20 = this.P;
                     if (var4 != 0) {
                        break label166;
                     }

                     if (this.P.radius() == var2.radius()) {
                        break label165;
                     }
                  }
               }

               var10000 = this;
            }

            var10000.H();
         }

         this.P = var2;
         this.Q = var1;
         this.E++;
         this.b = 0;
         var20 = this.P;
      }

      int var5 = var20.count();
      int var6 = this.a;
      this.a = var5;
      int var7 = var6;

      while (true) {
         if (var7 < this.a) {
            var21 = this;
            if (var4 != 0) {
               break;
            }

            this.D(var7, var1, true);
            var7++;
            if (var4 == 0) {
               continue;
            }
         }

         var21 = this;
         break;
      }

      double var17 = var21.E * 0.05;
      double var9 = 0.65 + 0.35 * Math.sin(var17 * 0.43);
      int var11 = 0;

      label140: {
         while (true) {
            if (var11 < this.a) {
               this.f[var11] = this.z[var11];
               this.W[var11] = this.U[var11];
               this.r[var11] = this.D[var11];
               this.z[var11] = this.z[var11] + 0.05 * (this.P.wind() * 2.8 * var9 + Math.sin(var17 * 1.4 + this.C[var11]) * 0.22);
               this.D[var11] = this.D[var11] + 0.05 * (this.P.wind() * 0.9 * var9 + Math.cos(var17 * 0.9 + this.C[var11]) * 0.16);
               if (var4 != 0) {
                  break;
               }

               label134: {
                  label133: {
                     label132: {
                        this.U[var11] = this.U[var11] - this.q[var11] * 0.05;
                        com.larpclient.loader.features.q8.j7.y var12 = this.x.get(y((int)Math.floor(this.z[var11]), (int)Math.floor(this.D[var11])));
                        double var13 = this.z[var11] - var1.x;
                        double var15 = this.D[var11] - var1.z;
                        double var22 = var13 * var13;
                        double var10001 = var15 * var15;
                        if (var4 == 0) {
                           if (var22 + var10001 > this.P.radius() * this.P.radius()) {
                              break label132;
                           }

                           var23 = this;
                           if (var4 != 0) {
                              break label133;
                           }

                           var22 = this.U[var11];
                           var10001 = var1.y - 6.0;
                        }

                        if (!(var22 < var10001)) {
                           var23 = this;
                           if (var4 != 0) {
                              break label133;
                           }

                           if (!(this.U[var11] > var1.y + 20.0)) {
                              if (var12 == null) {
                                 break label134;
                              }

                              var23 = this;
                              if (var4 != 0) {
                                 break label133;
                              }

                              if (!(this.U[var11] <= var12.roof.height() + 0.16)) {
                                 break label134;
                              }
                           }
                        }
                     }

                     var23 = this;
                  }

                  var23.D(var11, var1, false);
               }

               var11++;
               if (var4 == 0) {
                  continue;
               }
            }

            var24 = this.x.size();
            if (var4 != 0) {
               break label140;
            }

            if (var24 >= 8192) {
               this.x.entrySet().removeIf(var1x -> {
                  int var2x = __$h.e;
                  long var3x;
                  int var10000x = (var3x = this.E - var1x.getValue().tick() - 20L) == 0L ? 0 : (var3x < 0L ? -1 : 1);
                  if (var2x == 0) {
                     var10000x = var10000x > 0 ? 1 : 0;
                  }

                  return (var10000x != 0);
               });
            }

            var11 = 0;
            break;
         }

         var24 = 0;
      }

      int var18 = var24;

      label173: {
         while (true) {
            if (this.a > 0) {
               var25 = var18;
               if (var4 != 0) {
                  break;
               }

               var18++;
               if (var4 != 0) {
                  break;
               }

               if (var25 < this.a) {
                  var25 = var11;
                  if (var4 != 0) {
                     break;
                  }

                  if (var11 < 128) {
                     label176: {
                        long var14;
                        int var19;
                        label96: {
                           var19 = this.T++ % this.a;
                           var14 = y((int)Math.floor(this.z[var19]), (int)Math.floor(this.D[var19]));
                           com.larpclient.loader.features.q8.j7.y var16 = this.x.get(var14);
                           if (var16 != null) {
                              var26 = this;
                              if (var4 != 0) {
                                 break label96;
                              }

                              if (this.E - var16.tick() <= 20L) {
                                 break label176;
                              }
                           }

                           var26 = this;
                        }

                        if (var4 == 0) {
                           if (var26.x.size() >= 8192) {
                              continue;
                           }

                           this.x
                              .put(
                                 var14,
                                 new com.larpclient.loader.features.q8.j7.y(var3.A((int)Math.floor(this.z[var19]), (int)Math.floor(this.D[var19])), this.E)
                              );
                        }

                        var11++;
                     }

                     if (var4 == 0) {
                        continue;
                     }
                  }
               }
            }

            var27 = this;
            if (var4 != 0) {
               break label173;
            }

            long var28;
            var25 = (var28 = this.E % 20L - 0L) == 0L ? 0 : (var28 < 0L ? -1 : 1);
            break;
         }

         if (var25 == 0) {
            this.x.entrySet().removeIf(var1x -> {
               int var2x = __$h.e;
               long var3x;
               int var10000x = (var3x = this.E - var1x.getValue().tick() - 40L) == 0L ? 0 : (var3x < 0L ? -1 : 1);
               if (var2x == 0) {
                  var10000x = var10000x > 0 ? 1 : 0;
               }

               return (var10000x != 0);
            });
         }

         var27 = this;
      }

      if (var4 == 0) {
         if (var27.T <= 320000) {
            return;
         }

         var27 = this;
      }

      var27.T = var27.T % Math.max(1, this.a);
   }

   public void v(Vec3 var1, float var2) {
      double var29 = 0;
      int var3 = __$h.e;
      j7 var10000 = this;
      if (var3 == 0) {
         this.b = 0;
         if (this.Q == null) {
            return;
         }

         var10000 = this;
      }

      if (var10000.P != null) {
         double var27 = var1.distanceToSqr(this.Q);
         if (var3 == 0) {
            if (var27 > this.P.radius() * this.P.radius()) {
               return;
            }

            var27 = Math.clamp(var2, 0.0F, 1.0F);
         }

         double var4 = var27;
         double var6 = (this.E - 1L + var4) * 0.05;
         int var8 = 0;

         while (var8 < this.a) {
            double var9 = this.f[var8] + (this.z[var8] - this.f[var8]) * var4;
            double var11 = this.W[var8] + (this.U[var8] - this.W[var8]) * var4;
            double var13 = this.r[var8] + (this.D[var8] - this.r[var8]) * var4;
            com.larpclient.loader.features.q8.j7.y var15 = this.x.get(y((int)Math.floor(var9), (int)Math.floor(var13)));
            if (var3 == 0) {
               label37:
               if (var15 != null) {
                  double var10001;
                  double var10002;
                  label68: {
                     long var30;
                     int var28 = (var30 = this.E - var15.tick() - 20L) == 0L ? 0 : (var30 < 0L ? -1 : 1);
                     if (var3 == 0) {
                        if (var28 > 0) {
                           break label37;
                        }

                        var29 = var11;
                        var10001 = var15.roof.height();
                        var10002 = 0.16;
                        if (var3 != 0) {
                           break label68;
                        }

                        double var31;
                        var28 = (var31 = var11 - (var10001 + 0.16)) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
                     }

                     if (var28 <= 0) {
                        break label37;
                     }

                     var29 = (var9 - var1.x) * (var9 - var1.x) + (var11 - var1.y) * (var11 - var1.y);
                     var10001 = var13 - var1.z;
                     var10002 = var13 - var1.z;
                  }

                  double var16 = Math.sqrt(var29 + var10001 * var10002);
                  double var18 = Math.clamp((this.P.radius() - var16) / (this.P.radius() * 0.2), 0.0, 1.0) * Math.clamp((var16 - 0.35) / 0.9, 0.0, 1.0);
                  var18 *= Math.clamp((var11 - var15.roof.height() - 0.16) / 0.4, 0.0, 1.0);
                  int var20 = (int)Math.round(210.0 * var18);
                  if (var20 > 1) {
                     double var21 = 0.22 + 0.78 * Math.clamp(var15.roof.light(), 0.0, 1.0);
                     int var23 = (int)(232.0 * var21);
                     int var24 = (int)(241.0 * var21);
                     int var25 = (int)(255.0 * var21);
                     this.O[this.b] = var20 << 24 | var23 << 16 | var24 << 8 | var25;
                     this.F[this.b] = var9;
                     this.N[this.b] = var11;
                     this.j[this.b] = var13;
                     this.g[this.b] = this.C[var8] + var6 * (0.35 + 0.15 * this.q[var8]);
                     this.S[this.b] = this.A[var8];
                     this.b++;
                  }
               }

               var8++;
            }

            if (var3 != 0) {
               break;
            }
         }
      }
   }

   public void W(sd var1) {
      int var2 = __$h.e;
      if (this.b != 0) {
         RenderType var3 = j2.f();
         int var4 = 0;

         while (true) {
            if (var4 < this.b) {
               var1.G(var3, this.F[var4], this.N[var4], this.j[var4], this.S[var4], this.g[var4], this.O[var4]);
               if (var2 != 0) {
                  break;
               }

               var4++;
               if (var2 == 0) {
                  continue;
               }
            }

            q2.U(c, this.b);
            break;
         }
      }
   }

   public Vec3 O(int var1) {
      int var2 = __$h.e;
      int var10000 = var1;
      if (var2 == 0) {
         if (var1 < 0) {
            throw new IndexOutOfBoundsException();
         }

         var10000 = var1;
      }

      if (var10000 < this.b) {
         return new Vec3(this.F[var1], this.N[var1], this.j[var1]);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public static class j { public j(Object... args) {} 
    public static float radius(Object... args) { return 0; }

    public static int count(Object... args) { return 0; }

    public static <T> T wind(Object... args) { return null; }
}

   public static class v { public v(Object... args) {} 
    public static <T> T A(Object... args) { return null; }
}

   public static class y { public y(Object... args) {} 
    public static int tick(Object... args) { return 0; }

    public static double roof = 0;
}
}
