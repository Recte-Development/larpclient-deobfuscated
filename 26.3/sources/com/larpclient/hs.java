package com.larpclient;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class hs {
   private final b8 k = new b8();
   private final j L = new j();
   private final Random Z = new Random();
   private final Vec3[] B = new Vec3[32];
   private final Vec3[] I = new Vec3[32];
   private final Vec3[] Q = new Vec3[32];
   private final Vec3[] P = new Vec3[32];
   private final double[] J = new double[32];
   private final double[] a = new double[32];
   private final double[] g = new double[32];
   private final int[] Y = new int[32];
   private final hs.o[] t = new hs.o[32];
   private int l;
   private boolean u;
   private final h0 U = new h0();
   private Vec3 o;
   private hs.p c;
   private double n;
   private int F;

   public hs() {
      this.k.L = 1536;
      this.L.b = true;
      this.U.y = 1536;
      this.U.V = 4;
      this.U.I = this.U.t = this.U.i = 0.0;
      this.U.K = m.i.n;
      this.U.Z = m.d.t;
   }

   public void v() {
      this.k.z();
      this.L.J();
      Arrays.fill(this.B, null);
      Arrays.fill(this.I, null);
      Arrays.fill(this.Q, null);
      Arrays.fill(this.P, null);
      Arrays.fill(this.J, 0.0);
      Arrays.fill(this.a, 0.0);
      Arrays.fill(this.g, 0.0);
      Arrays.fill(this.Y, 0);
      Arrays.fill(this.t, null);
      this.l = 0;
      this.u = false;
      this.n = 0.0;
      this.F = 0;
      this.o = null;
      this.c = null;
   }

   private Vec3 j(Vec3 var1, hs.p var2) {
      return T(var1, var2.radius, var2.height, this.Z);
   }

   public static Vec3 T(Vec3 var0, double var1, double var3, Random var5) {
      double var6 = var5.nextDouble() * Math.PI * 2.0;
      double var8 = Math.sqrt(0.04 + var5.nextDouble() * 0.96) * var1;
      return var0.add(Math.cos(var6) * var8, (var5.nextDouble() - 0.5) * var3, Math.sin(var6) * var8);
   }

   public void V(Vec3 var1, hs.p var2) {
      double var22 = 0;
      int var18 = 0;
      int var3;
      hs var10000;
      var3 = gw.v;
      var10000 = this;
      label181:
      if (var3 == 0) {
         label179:
         if (this.o != null) {
            label177: {
               label176: {
                  double var26;
                  int var15 = (var26 = var1.distanceToSqr(this.o) - 4096.0) == 0.0 ? 0 : (var26 < 0.0 ? -1 : 1);
                  if (var3 == 0) {
                     if (var15 > 0) {
                        break label176;
                     }

                     var10000 = this;
                     if (var3 != 0) {
                        break label177;
                     }

                     var15 = (com.larpclient.DecompiledValues.integer(this.c.sparkles));
                  }

                  if (var15 == (var2.sparkles ? 1 : 0)) {
                     var10000 = this;
                     if (var3 != 0) {
                        break label177;
                     }

                     if (this.c.comets == var2.comets) {
                        var10000 = this;
                        if (var3 != 0) {
                           break label177;
                        }

                        if (this.c.radius == var2.radius) {
                           var10000 = this;
                           if (var3 != 0) {
                              break label177;
                           }

                           if (this.c.height == var2.height) {
                              var10000 = this;
                              if (var3 != 0) {
                                 break label177;
                              }

                              if (this.c.cometCount == var2.cometCount) {
                                 var10000 = this;
                                 if (var3 != 0) {
                                    break label177;
                                 }

                                 if (this.c.maximum == var2.maximum) {
                                    var10000 = this;
                                    if (var3 != 0) {
                                       break label177;
                                    }

                                    if (this.c.verticalTravel == var2.verticalTravel) {
                                       var10000 = this;
                                       if (var3 != 0) {
                                          break label177;
                                       }

                                       if (this.c.sidewaysTravel == var2.sidewaysTravel) {
                                          var10000 = this;
                                          if (var3 != 0) {
                                             break label181;
                                          }

                                          if (this.c.motionPeriod == var2.motionPeriod) {
                                             break label179;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               var10000 = this;
            }

            var10000.v();
         }

         var10000 = this;
      }

      int var4;
      label139: {
         var4 = var10000.o == null ? 1 : 0;
         this.o = var1;
         this.c = var2;
         this.F++;
         hs.p var17 = var2;
         if (var3 == 0) {
            if (!var2.comets) {
               var18 = 0;
               break label139;
            }

            var17 = var2;
         }

         var18 = Math.clamp(var17.cometCount, 0, this.B.length);
      }

      int var5;
      int var6;
      label133: {
         var5 = var18;
         this.k.L = Math.clamp(var2.maximum, 128, 2048) - var5;
         this.k.t(var2.speed);
         this.L.b();
         this.U.O = gb.n(var2.color, var2.opacity);
         this.U.M = gb.n(var2.tailColor, var2.opacity * 0.35);
         this.U.P = var2.bloom;
         this.U.h = var2.radius * 2.0 + var2.height + 8.0;
         byte var19 = (byte)(com.larpclient.DecompiledValues.byteValue(var2.sparkles));
         if (var3 == 0) {
            if (var2.sparkles) {
               var6 = this.k.L - var5 * 3;
               this.U.y = 2048;
               this.n = this.n + var2.rate * 0.05;
               int var20 = (int)this.n;
               int var10001 = var4;
               if (var3 == 0) {
                  var10001 = var4 != 0 ? (int)Math.min(var6, var2.rate * var2.lifetime * 0.825) : 0;
               }

               int var7 = var20 + var10001;
               this.n = this.n - (int)this.n;
               this.U.S = var2.lifetime * 0.65;
               this.U.W = var2.lifetime;
               this.U.f = var2.size * 0.6;
               this.U.R = var2.size;
               this.U.K = m.i.n;
               this.U.Z = m.d.t;
               this.U.z = this.U.X = 0.0;
               this.U.E = var2.verticalTravel * 0.5;
               this.U.l = var2.sidewaysTravel * 0.5;
               this.U.U = var2.motionPeriod;
               this.U.s = 1;
               int var8 = Math.max(0, var6 - this.k.X());
               int var9 = 0;

               while (var9 < Math.min(var8, var7)) {
                  if (var3 != 0) {
                     break label133;
                  }

                  this.U.F = (this.F + var9) % 3 == 0 ? b8.y.Y : b8.y.e;
                  this.k.s(this.j(var1, var2), this.U);
                  var9++;
                  if (var3 != 0) {
                     break;
                  }
               }
            }

            var19 = 0;
         }

         var6 = var19;
      }

      while (var6 < this.B.length) {
         label188: {
            if (var6 >= var5) {
               this.B[var6] = this.Q[var6] = this.P[var6] = null;
               this.L.M(var6);
               if (var3 == 0) {
                  break label188;
               }
            }

            label109: {
               label108: {
                  label107: {
                     double var25;
                     label106: {
                        var10000 = this;
                        if (var3 == 0) {
                           if (this.B[var6] != null) {
                              var22 = this.Q[var6].x - var1.x;
                              var25 = this.Q[var6].z;
                              if (var3 != 0) {
                                 break label106;
                              }

                              if (!(Math.hypot(var22, this.Q[var6].z - var1.z) > var2.radius * 1.4)) {
                                 var22 = Math.abs(this.Q[var6].y - var1.y);
                                 var25 = var2.height;
                                 if (var3 != 0) {
                                    break label106;
                                 }

                                 if (!(var22 > var2.height * 0.7)) {
                                    var10000 = this;
                                    if (var3 != 0) {
                                       break label108;
                                    }

                                    if (!(this.J[var6] > 12.0)) {
                                       break label107;
                                    }
                                 }
                              }
                           }

                           this.L.M(var6);
                           this.Q[var6] = this.j(var1, var2);
                           var10000 = this;
                        }

                        var22 = var10000.Z.nextDouble() * Math.PI;
                        var25 = 2.0;
                     }

                     double var12 = var22 * var25;
                     this.I[var6] = new Vec3(Math.cos(var12), (this.Z.nextDouble() - 0.5) * 0.4, Math.sin(var12));
                     this.J[var6] = 0.0;
                     this.Y[var6] = 0;
                     this.P[var6] = null;
                     this.a[var6] = this.Z.nextDouble() * Math.PI * 2.0;
                     if (var3 == 0) {
                        break label109;
                     }
                  }

                  var10000 = this;
               }

               var10000.P[var6] = this.B[var6];
            }

            var10000 = this;
            if (var3 == 0) {
               this.Y[var6]++;
               if (var2.speed > 0.0) {
                  this.J[var6] = this.J[var6] + 0.05;
               }

               this.a[var6] = this.a[var6] + 0.05 * var2.speed * Math.PI * 2.0 / var2.motionPeriod;
               this.Q[var6] = this.Q[var6].add(this.I[var6].scale(var2.speed * 0.01));
               var10000 = this;
            }

            double var13 = var10000.a[var6];
            this.B[var6] = this.Q[var6]
               .add(
                  Math.sin(var13 * 0.83) * var2.sidewaysTravel * 0.5,
                  Math.sin(var13) * var2.verticalTravel * 0.5,
                  Math.cos(var13 * 0.67) * var2.sidewaysTravel * 0.5
               );
            double var14 = this.g[var6] = J(this.Y[var6] * 0.05, this.J[var6], this.Q[var6], var1, var2);
            j.h var11 = new j.h(
               var2.trailLength,
               var2.trailWidth,
               gb.n(var2.color, var2.opacity * var14),
               gb.n(var2.tailColor, var2.opacity * 0.3 * var14),
               var2.bloom,
               true,
               ((h0.q)null).q,
               j.v.p,
               m.i.Q
            );
            this.L.E(var6, this.B[var6], var11);
            this.U.F = b8.y.e;
            this.U.y = 2048;
            this.U.s = 1;
            this.U.S = this.U.W = 0.15;
            this.U.f = this.U.R = var2.size * 1.6;
            this.U.K = m.i.Q;
            this.U.Z = m.d.R;
            this.U.O = gb.n(var2.color, var2.opacity * var14);
            this.U.M = gb.n(var2.tailColor, var2.opacity * 0.35 * var14);
            this.U.z = this.U.X = 0.0;
            this.U.E = this.U.l = 0.0;
            this.k.s(this.B[var6], this.U);
         }

         var6++;
         if (var3 != 0) {
            break;
         }
      }
   }

   public void O(Vec3 var1, float var2, Frustum var3) {
      net.minecraft.world.phys.Vec3 var15 = null;
      int var10000 = gw.v;
      this.k.V(var1, var2, var3);
      int var4 = var10000;
      this.L.W(var1, var2);
      this.l = 0;
      this.u = false;
      hs var13 = this;
      if (var4 == 0) {
         if (this.c == null) {
            return;
         }

         var13 = this;
      }

      double var5 = var13.c.radius * 2.0 + this.c.height + 8.0;
      int var7 = 0;

      while (true) {
         if (var7 < this.B.length) {
            if (var4 != 0) {
               break;
            }

            label101: {
               Vec3[] var14 = this.B;
               if (var4 == 0) {
                  if (this.B[var7] == null) {
                     break label101;
                  }

                  var14 = this.P;
               }

               label88: {
                  int var10001 = var7;
                  if (var4 == 0) {
                     if (var14[var7] == null) {
                        var15 = this.B[var7];
                        break label88;
                     }

                     var14 = this.P;
                     var10001 = var7;
                  }

                  var15 = var14[var10001].lerp(this.B[var7], var2);
               }

               Vec3 var8 = var15;
               double var16 = var8.distanceToSqr(var1);
               double var19 = var5;
               if (var4 == 0) {
                  if (var16 > var5 * var5) {
                     break label101;
                  }

                  var16 = this.c.size;
                  var19 = 0.65;
               }

               double var9;
               label81: {
                  label102: {
                     var9 = var16 * var19;
                     Frustum var17 = var3;
                     if (var4 == 0) {
                        if (var3 == null) {
                           break label102;
                        }

                        var17 = var3;
                     }

                     var10000 = (com.larpclient.DecompiledValues.integer(var17.isVisible(new AABB(var8.x - var9, var8.y - var9, var8.z - var9, var8.x + var9, var8.y + var9, var8.z + var9))));
                     if (var4 != 0) {
                        break label81;
                     }

                     if (var10000 == 0 && var4 == 0) {
                        break label101;
                     }
                  }

                  var10000 = gb.n(this.c.color, this.c.opacity * this.g[var7]);
               }

               int var11 = var10000;
               var11 = gb.o(var11, var11 & 0xFF000000 | 16777215, 0.7);
               if (var11 >>> 24 != 0) {
                  this.t[this.l++] = new hs.o(var8, var9, var11);
               }
            }

            var7++;
            if (var4 == 0) {
               continue;
            }
         }

         boolean var21;
         label59: {
            label103: {
               hs var20 = this;
               if (var4 == 0) {
                  if (this.l <= 0) {
                     break label103;
                  }

                  var20 = this;
               }

               var21 = var20.c.bloom;
               if (var4 != 0) {
                  break label59;
               }

               if (var20.c.bloom) {
                  var21 = true;
                  break label59;
               }
            }

            var21 = false;
         }

         this.u = var21;
         break;
      }
   }

   public boolean t() {
      int var1 = gw.v;
      boolean var10000 = this.k.s();
      if (var1 == 0) {
         if (!var10000) {
            var10000 = this.L.a();
            if (var1 != 0) {
               return var10000;
            }

            if (!var10000) {
               if (var1 != 0) {
                  return this.u;
               }

               if (!this.u) {
                  return false;
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean c() {
      return this.k.Y();
   }

   public int r() {
      return this.k.X() + this.J();
   }

   public int J() {
      int var2 = 0;
      Vec3[] var3 = this.B;
      int var4 = var3.length;
      int var5 = 0;
      int var1 = gw.v;

      while (var5 < var4) {
         Vec3 var6 = var3[var5];
         if (var1 == 0) {
            if (var6 != null) {
               var2++;
            }

            var5++;
         }

         if (var1 != 0) {
            break;
         }
      }

      return var2;
   }

   public int K() {
      return this.L.q();
   }

   public Vec3 e(int var1) {
      return this.B[var1];
   }

   public Vec3 Z(int var1) {
      return this.t[var1].position;
   }

   public int G() {
      return this.l;
   }

   public double O(int var1) {
      return this.g[var1];
   }

   public void W(sd var1, Vec3 var2, float var3, boolean var4) {
      int var5;
      byte var10000;
      label33: {
         var5 = gw.v;
         this.k.s(var1, var2, var3, var4);
         if (var5 == 0) {
            this.L.e(var1, var3, var4);
            if (var4) {
               var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.u));
               if (var5 != 0) {
                  break label33;
               }

               if (!this.u) {
                  return;
               }
            }

            var1.blend(((h0.q)null).q);
         }

         var10000 = 0;
      }

      int var6 = var10000;

      while (true) {
         if (var6 < this.l) {
            if (var5 != 0) {
               break;
            }

            hs.o var7 = this.t[var6];
            var1.q(var7.position.x, var7.position.y, var7.position.z, var7.size, 0.0, var7.color, b8.y.z, 0.0, 0.0, 0.0);
            var6++;
            if (var5 == 0) {
               continue;
            }
         }

         var1.blend(((h0.q)null).m);
         break;
      }
   }

   private static double J(double var0, double var2, Vec3 var4, Vec3 var5, hs.p var6) {
      double var7 = Math.hypot(var4.x - var5.x, var4.z - var5.z);
      double var9 = Math.abs(var4.y - var5.y);
      return m.z(var0 / 0.15)
         * m.z((12.0 - var2) / 0.35)
         * m.z((var6.radius * 1.4 - var7) / (var6.radius * 0.15))
         * m.z((var6.height * 0.7 - var9) / (var6.height * 0.1));
   }

   private record o(Vec3 position, double size, int color) {
   }

   public record p(
      boolean sparkles,
      boolean comets,
      double radius,
      double height,
      double rate,
      double lifetime,
      double speed,
      double size,
      int cometCount,
      double trailLength,
      double trailWidth,
      int color,
      int tailColor,
      double opacity,
      boolean bloom,
      double verticalTravel,
      double sidewaysTravel,
      double motionPeriod,
      int maximum
   ) {
   }
}
