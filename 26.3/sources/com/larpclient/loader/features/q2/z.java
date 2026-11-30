package com.larpclient.loader.features.q2;

import com.larpclient.loader.nv.h;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class z {
   public static final long j = 1500L;
   public static final long r = 150L;
   public static final double u = 0.5;
   public static final double E = 1.3;
   public static final double b = 0.05;

   public static boolean w(double var0, double var2, double var4, double var6) {
      int var8 = f.p;
      double var10000 = var0;
      if (var8 == 0) {
         if (!Double.isFinite(var0)) {
            return false;
         }

         var10000 = var2;
      }

      if (var8 == 0) {
         if (!Double.isFinite(var10000)) {
            return false;
         }

         var10000 = var0;
      }

      label58: {
         double var10001 = 0.0;
         if (var8 == 0) {
            if (!(var10000 >= 0.0)) {
               return false;
            }

            var10000 = var2;
            if (var8 != 0) {
               break label58;
            }

            var10001 = 0.0;
         }

         if (!(var10000 >= var10001)) {
            return false;
         }

         var10000 = var0;
      }

      if (var8 == 0) {
         if (!(var10000 <= var4)) {
            return false;
         }

         var10000 = var2;
      }

      double var10;
      int var9 = (var10 = var10000 - var6) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      return (boolean)(var8 != 0 ? (var9 != 0) : var9 <= 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static <T> T U(List<z.k<T>> var0, T var1, long var2, T var4, double var5, double var7) {
      z.k var20 = null;
      Object var25 = null;
      int var10000 = f.p;
      double var10 = var7 / 2.0;
      Iterator var12 = var0.iterator();
      int var9 = var10000;

      label104: {
         while (true) {
            if (var12.hasNext()) {
               var20 = (z.k)var12.next();
               if (var9 != 0) {
                  break;
               }

               z.k var13 = var20;
               label89:
               if (var13.entity == var1) {
                  long var21 = var2;
                  long var10001 = 0L;
                  if (var9 == 0) {
                     if (var2 < 0L) {
                        break label89;
                     }

                     var21 = var2;
                     var10001 = 1500L;
                  }

                  long var27;
                  var10000 = (var27 = var21 - var10001) == 0L ? 0 : (var27 < 0L ? -1 : 1);
                  if (var9 == 0) {
                     if (var10000 <= 0) {
                        if (var9 != 0) {
                           return (T)var13;
                        }

                        if (w(var13.distance, var13.angle, var5, var10)) {
                           return (T)var1;
                        }
                     }
                  } else if (var10000 != 0) {
                     return (T)var1;
                  }
               }

               if (var9 == 0) {
                  continue;
               }

               var12 = var0.iterator();
            } else {
               var12 = var0.iterator();
            }

            if (!var12.hasNext()) {
               break label104;
            }

            var20 = (z.k)var12.next();
            break;
         }

         while (true) {
            label116: {
               z.k var18 = var20;
               z.k var24 = var18;
               if (var9 == 0) {
                  if (var18.entity != var4) {
                     break label116;
                  }

                  var24 = var18;
               }

               if (var9 != 0) {
                  return (T)var24;
               }

               if (w(var24.distance, var18.angle, var5 + 0.5, var10 * 1.3)) {
                  return (T)var4;
               }
            }

            if (var9 != 0 || !var12.hasNext()) {
               break;
            }

            var20 = (z.k)var12.next();
         }
      }

      Object var17 = null;
      double var19 = var10;
      Iterator var15 = var0.iterator();

      while (true) {
         if (var15.hasNext()) {
            var25 = var15.next();
            if (var9 != 0) {
               break;
            }

            label47: {
               z.k var16 = (z.k)var25;
               z.k var26 = var16;
               if (var9 == 0) {
                  if (!w(var16.distance, var16.angle, var5, var19)) {
                     break label47;
                  }

                  var17 = var16.entity;
                  var26 = var16;
               }

               var19 = var26.angle;
            }

            if (var9 == 0) {
               continue;
            }
         }

         var25 = var17;
         break;
      }

      return (T)var25;
   }

   public static AABB m(AABB var0) {
      return var0.deflate(var0.getXsize() * 0.25, var0.getYsize() * 0.1, var0.getXsize() * 0.25);
   }

   public static Vec3 g(Vec3 var0, AABB var1) {
      return new Vec3(Math.clamp(var0.x, var1.minX, var1.maxX), Math.clamp(var0.y, var1.minY, var1.maxY), Math.clamp(var0.z, var1.minZ, var1.maxZ));
   }

   public static float[] v(float var0, float var1, double var2, double var4) {
      return new float[]{var0 + (float)var2 * 0.15F, Math.clamp(var1 + (float)var4 * 0.15F, -90.0F, 90.0F)};
   }

   public static Vec3 V(Vec3 var0, Vec3 var1, AABB var2, double var3) {
      int var5 = f.p;
      AABB var10000 = var2;
      if (var5 == 0) {
         if (var2.contains(var0)) {
            return var0;
         }

         var10000 = var2;
      }

      Optional var6 = var10000.clip(var0, var0.add(var1.scale(var3 + 1.0)));
      return var6.orElseGet(() -> g(var0.add(var1.scale(var0.distanceTo(var2.getCenter()))), var2));
   }

   public static float[] M(Vec3 var0, Vec3 var1, AABB var2, double var3) {
      int var5 = f.p;
      AABB var10000 = var2;
      if (var5 == 0) {
         if (var2.contains(var0)) {
            return null;
         }

         var10000 = var2;
      }

      if (!var10000.clip(var0, var0.add(var1.scale(var3 + 1.0))).isPresent()) {
         Vec3 var6 = V(var0, var1, var2, var3).subtract(var0);
         return new float[]{
            (float)bh.r(Math.toDegrees(Math.atan2(var6.z, var6.x)) - 90.0),
            (float)Math.clamp(-Math.toDegrees(Math.atan2(var6.y, Math.hypot(var6.x, var6.z))), -90.0, 90.0)
         };
      } else {
         return null;
      }
   }

   public static double m(float var0, float var1, float[] var2) {
      int var3 = f.p;
      float[] var10000 = var2;
      if (var3 == 0) {
         if (var2 == null) {
            return 0.0;
         }

         var10000 = var2;
      }

      return Math.hypot(bh.r(var10000[0] - var0), var2[1] - var1);
   }

   public static double j(double var0, boolean var2, boolean var3) {
      double var5 = var0 * 0.6F + 0.2F;
      int var4 = f.p;
      double var10000 = var5 * var5 * var5;
      byte var10001 = (byte)(var2 ? 1 : 0);
      if (var4 == 0) {
         if (var2 == false) {
            return var10000 * 8;
         }

         var10001 = (byte)(var3 ? 1 : 0);
      }

      if (var4 != 0) {
         return var10000 * var10001;
      } else {
         return var10001 != 0 ? var10000 * 1 : var10000 * 8;
      }
   }

   private z() {
   }

   public record k<T>(T entity, double distance, double angle) {
   }

   public static final class s {
      private double t;
      private double V;
      private double Q;
      private double F;
      private long u;
      private long M;
      private long e;
      private boolean R;

      public h C(
         double var1, double var3, double var5, double var7, boolean var9, boolean var10, double var11, double var13, double var15, double var17, long var19
      ) {
      int var39 = 0;
      boolean var40 = false;
      s var42 = null;
         label286: {
            int var21 = f.p;
            double var10000 = var1;
            if (var21 == 0) {
               if (!Double.isFinite(var1)) {
                  break label286;
               }

               var10000 = var3;
            }

            label287: {
               if (var21 == 0) {
                  if (!Double.isFinite(var10000)) {
                     break label286;
                  }

                  var10000 = var11;
                  if (var21 != 0) {
                     break label287;
                  }
               }

               if (!Double.isFinite(var10000)) {
                  break label286;
               }

               var10000 = var11;
            }

            if (var21 == 0) {
               if (var10000 < 0.0) {
                  break label286;
               }

               var10000 = var17;
            }

            if (var21 == 0) {
               if (!Double.isFinite(var10000)) {
                  break label286;
               }

               var10000 = var17;
            }

            label288: {
               if (var21 == 0) {
                  if (var10000 <= 0.0) {
                     break label286;
                  }

                  var10000 = var5;
                  if (var21 != 0) {
                     break label288;
                  }
               }

               if (!Double.isFinite(var10000)) {
                  break label286;
               }

               var10000 = var7;
            }

            label289: {
               if (var21 == 0) {
                  if (!Double.isFinite(var10000)) {
                     break label286;
                  }

                  var10000 = var13;
                  if (var21 != 0) {
                     break label289;
                  }
               }

               if (!Double.isFinite(var10000)) {
                  break label286;
               }

               var10000 = var13;
            }

            if (var21 == 0) {
               if (var10000 <= 0.0) {
                  break label286;
               }

               var10000 = var15;
            }

            if (var21 == 0) {
               if (!Double.isFinite(var10000)) {
                  break label286;
               }

               var10000 = var15;
            }

            if (var21 == 0) {
               if (var10000 <= 0.0) {
                  break label286;
               }

               var10000 = var1;
            }

            label231: {
               label290: {
                  double var48;
                  label291: {
                     label292: {
                        label227: {
                           label293: {
                              label294: {
                                 label295: {
                                    label223: {
                                       label296: {
                                          if (var21 == 0) {
                                             if (var10000 != 0.0) {
                                                break label296;
                                             }

                                             var10000 = var3;
                                          }

                                          var48 = 0.0;
                                          if (var21 != 0) {
                                             break label295;
                                          }

                                          if (var10000 == 0.0) {
                                             break label223;
                                          }
                                       }

                                       this.u = var19;
                                       this.R = true;
                                    }

                                    var10000 = var1;
                                    if (var21 != 0) {
                                       break label294;
                                    }

                                    var48 = 0.0;
                                 }

                                 if (var10000 != var48) {
                                    this.Q = Math.signum(var1);
                                    this.M = var19;
                                    if (var21 == 0) {
                                       break label293;
                                    }
                                 }

                                 var10000 = this.Q;
                              }

                              var48 = 0.0;
                              if (var21 != 0) {
                                 break label227;
                              }

                              label204:
                              if (var10000 != 0.0) {
                                 label297: {
                                    long var38 = var19;
                                    z.s var49 = this;
                                    if (var21 == 0) {
                                       if (var19 < this.M) {
                                          break label297;
                                       }

                                       var38 = var19;
                                       var49 = this;
                                    }

                                    long var51;
                                    var39 = (var51 = var38 - var49.M - 150L) == 0L ? 0 : (var51 < 0L ? -1 : 1);
                                    if (var21 != 0) {
                                       break label292;
                                    }

                                    if (var39 <= 0) {
                                       break label204;
                                    }
                                 }

                                 this.Q = 0.0;
                                 this.t = 0.0;
                              }
                           }

                           var10000 = var3;
                           var48 = 0.0;
                        }

                        if (var21 != 0) {
                           break label291;
                        }

                        double var52;
                        var39 = (var52 = var10000 - var48) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1);
                     }

                     if (var39 != 0) {
                        this.F = Math.signum(var3);
                        this.e = var19;
                        if (var21 == 0) {
                           break label290;
                        }
                     }

                     var10000 = this.F;
                     var48 = 0.0;
                  }

                  double var53;
                  var40 = ((var53 = var10000 - var48) == 0.0 ? (0 != 0) : (var53 < 0.0 ? -1 : 1) != 0);
                  if (var21 != 0) {
                     break label231;
                  }

                  label182:
                  if (var40 != false) {
                     label298: {
                        long var41 = var19;
                        if (var21 == 0) {
                           if (var19 < this.e) {
                              break label298;
                           }

                           var41 = var19 - this.e;
                        }

                        long var54;
                        var40 = ((var54 = var41 - 150L) == 0L ? (0 != 0) : (var54 < 0L ? -1 : 1) != 0);
                        if (var21 != 0) {
                           break label231;
                        }

                        if ((var40 ? 1 : 0) <= 0) {
                           break label182;
                        }
                     }

                     this.F = 0.0;
                     this.V = 0.0;
                  }
               }

               var40 = var9;
            }

            label168: {
               label167: {
                  if (var21 == 0) {
                     if (var40 == false) {
                        break label167;
                     }

                     var42 = this;
                     if (var21 != 0) {
                        break label168;
                     }

                     var40 = this.R;
                  }

                  label162:
                  if (var40 != false) {
                     long var43 = var19;
                     if (var21 == 0) {
                        if (var19 < this.u) {
                           break label162;
                        }

                        var43 = var19 - this.u;
                     }

                     if (var43 <= 150L) {
                        double var22 = Math.min(var11, 0.05);
                        double var24 = var13 * var15 * var22;
                        double var26 = -Math.expm1(-12.0 * var22);
                        double var28 = (float)var17 * 0.15F;
                        double var30 = bh.r(var5);
                        double var55;
                        int var44 = (var55 = this.Q * var30 - 0.0) == 0.0 ? 0 : (var55 < 0.0 ? -1 : 1);
                        if (var21 == 0) {
                           if (var44 < 0) {
                              var30 = 0.0;
                           }

                           var44 = (var10 ? 1 : 0);
                        }

                        label150: {
                           label149: {
                              if (var21 == 0) {
                                 if (var44 == 0) {
                                    break label149;
                                 }

                                 var10000 = this.F;
                                 if (var21 != 0) {
                                    break label150;
                                 }

                                 double var56;
                                 var44 = (var56 = this.F * var7 - 0.0) == 0.0 ? 0 : (var56 < 0.0 ? -1 : 1);
                              }

                              if (var44 >= 0) {
                                 var10000 = var7;
                                 break label150;
                              }
                           }

                           var10000 = 0.0;
                        }

                        label139: {
                           double var32;
                           label138: {
                              label137: {
                                 label302: {
                                    double var50;
                                    label303: {
                                       label134: {
                                          label304: {
                                             var32 = var10000;
                                             var10000 = var30;
                                             if (var21 == 0) {
                                                if (var30 == 0.0) {
                                                   break label304;
                                                }

                                                var10000 = this.t * var30;
                                             }

                                             var50 = 0.0;
                                             if (var21 != 0) {
                                                break label303;
                                             }

                                             if (!(var10000 < 0.0)) {
                                                break label134;
                                             }
                                          }

                                          this.t = 0.0;
                                       }

                                       var10000 = var32;
                                       if (var21 != 0) {
                                          break label302;
                                       }

                                       var50 = 0.0;
                                    }

                                    if (var10000 == var50) {
                                       break label137;
                                    }

                                    var10000 = this.V;
                                    if (var21 != 0) {
                                       break label139;
                                    }

                                    var10000 = this.V * var32;
                                 }

                                 if (!(var10000 < 0.0)) {
                                    break label138;
                                 }
                              }

                              this.V = 0.0;
                           }

                           this.t = this.t + Math.clamp(var30 * var26, -var24, var24) / var28;
                           this.V = this.V + Math.clamp(var32 * var26 * 0.6, -var24, var24) / var28;
                           var10000 = this.t;
                        }

                        long var34 = (long)var10000;
                        long var36 = (long)this.V;
                        this.t -= var34;
                        this.V -= var36;
                        return new h(var34 * var17, var36 * var17);
                     }
                  }
               }

               this.w();
               var42 = this;
            }

            var42.Q = this.F = 0.0;
            return h.STILL;
         }

         this.k();
         return h.STILL;
      }

      public void w() {
         this.t = this.V = 0.0;
      }

      public void k() {
         this.w();
         this.Q = this.F = 0.0;
         this.u = 0L;
         this.M = this.e = 0L;
         this.R = false;
      }

      public double t() {
         return this.t;
      }

      public double S() {
         return this.V;
      }

      public boolean h(long var1) {
         int var3;
         long var4;
         label34: {
            var3 = f.p;
            byte var10000 = (byte)(this.R ? 1 : 0);
            if (var3 == 0) {
               if (!this.R) {
                  return false;
               }

               var4 = var1;
               if (var3 != 0) {
                  break label34;
               }

               long var6;
               var10000 = (byte)((var6 = var1 - this.u) == 0L ? 0 : (var6 < 0L ? -1 : 1));
            }

            if (var10000 < 0) {
               return false;
            }

            var4 = var1 - this.u;
         }

         long var7;
         int var5 = (var7 = var4 - 150L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
         return (boolean)(var3 != 0 ? (var5 != 0) : var5 <= 0);
      }

      public boolean D(double var1, double var3, boolean var5) {
      boolean var9 = false;
         int var6 = f.p;
         double var11;
         int var10000 = (var11 = var1 - 0.0) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
         if (var6 == 0) {
            var10000 = var10000 != 0 ? 1 : 0;
         }

         int var7;
         label76: {
            label80: {
               var7 = var10000;
               var9 = var5;
               if (var6 == 0) {
                  if (var5 == false) {
                     break label80;
                  }

                  double var12;
                  var9 = (byte)((var12 = var3 - 0.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1));
               }

               if (var6 != 0) {
                  break label76;
               }

               if (var9 != false) {
                  var9 = (1 != 0);
                  break label76;
               }
            }

            var9 = (0 != 0);
         }

         byte var8;
         var8 = (byte)((byte)(var9 ? 1 : 0) ? 1 : 0);
         var10000 = var7;
         label62:
         if (var6 == 0) {
            if (var7 == 0) {
               var10000 = var8;
               if (var6 != 0) {
                  break label62;
               }

               if (var8 == 0) {
                  return false;
               }
            }

            var10000 = var7;
         }

         label55:
         if (var6 == 0) {
            if (var10000 != 0) {
               double var13;
               var10000 = (var13 = this.Q * var1 - 0.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
               if (var6 != 0) {
                  break label55;
               }

               if (var10000 >= 0) {
                  return false;
               }
            }

            var10000 = var8;
         }

         if (var6 != 0) {
            return (var10000 != 0);
         }

         if (var10000 == 0) {
            return true;
         }

         double var14;
         var10000 = (var14 = this.F * var3 - 0.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
         return (boolean)(var6 != 0 ? (var10000 != 0) : var10000 < 0);
      }
   }
}
