package com.larpclient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.world.phys.Vec3;

public final class r4 {
   public static final int k = 64;
   private final r4.x[] b = new r4.x[64];
   private int u;
   private int I;
   private int i;
   private long V;
   private boolean P;
   private double Q = Double.NaN;
   private float t;
   private Object c;

   public int T() {
      return this.I;
   }

   public void J() {
      Arrays.fill(this.b, null);
      this.u = this.I = this.i = 0;
      this.P = false;
      this.Q = Double.NaN;
      this.c = null;
   }

   public void L(double var1, double var3) {
      int var5 = hr.W;

      while (this.I > 0 && var1 - this.b[this.u].time() > var3) {
         this.b[this.u] = null;
         this.u = (this.u + 1) % 64;
         this.I--;
         if (var5 != 0) {
            break;
         }
      }
   }

   public boolean W(Object var1, Vec3 var2, Vec3 var3, double var4, float var6, boolean var7, double var8, int var10) {
      com.larpclient.r4.x var28 = null;
      r4 var23 = null;
      r4 var27 = null;
      double var30 = 0;
      double var32 = 0;
      int var11 = hr.W;
      int var10000 = (com.larpclient.DecompiledValues.integer(j(var2)));
      if (var11 == 0) {
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            var10000 = (com.larpclient.DecompiledValues.integer(j(var3)));
            if (var11 != 0) {
               return com.larpclient.DecompiledValues.bool(var10000);
            }

            if (com.larpclient.DecompiledValues.bool(var10000)) {
               var10000 = (com.larpclient.DecompiledValues.integer(Double.isFinite(var4)));
               if (var11 != 0) {
                  return com.larpclient.DecompiledValues.bool(var10000);
               }

               if (com.larpclient.DecompiledValues.bool(var10000)) {
                  label196: {
                     label195: {
                        r4 var22 = this;
                        if (var11 == 0) {
                           label191:
                           if (this.c == var1) {
                              var23 = this;
                              if (var11 != 0) {
                                 break label196;
                              }

                              if (!Double.isFinite(this.Q)) {
                                 break label195;
                              }

                              double var24 = var4;
                              if (var11 == 0) {
                                 if (var4 < this.Q) {
                                    break label191;
                                 }

                                 var24 = var4 - this.Q;
                              }

                              if (!(var24 > 0.25)) {
                                 break label195;
                              }
                           }

                           this.J();
                           var22 = this;
                        }

                        var22.c = var1;
                     }

                     this.Q = var4;
                     var23 = this;
                  }

                  var23.L(var4, var8);

                  label237: {
                     while (true) {
                        if (this.I > Math.clamp(var10, 4, 64)) {
                           this.b[this.u] = null;
                           this.u = (this.u + 1) % 64;
                           if (var11 != 0) {
                              break;
                           }

                           this.I--;
                           if (var11 == 0) {
                              continue;
                           }
                        }

                        if (var11 != 0) {
                           return var7;
                        }

                        if (var7) {
                           float var34;
                           var10000 = (var34 = var6 - 0.0F) == 0.0F ? 0 : (var34 < 0.0F ? -1 : 1);
                           if (var11 != 0) {
                              return com.larpclient.DecompiledValues.bool(var10000);
                           }

                           if (var10000 > 0) {
                              float var35;
                              var10000 = (var35 = var6 - 1.0F) == 0.0F ? 0 : (var35 < 0.0F ? -1 : 1);
                              if (var11 != 0) {
                                 break label237;
                              }

                              if (var10000 < 0) {
                                 var10000 = (com.larpclient.DecompiledValues.integer(this.P));
                                 break label237;
                              }
                           }
                        }

                        this.P = false;
                        break;
                     }

                     return false;
                  }

                  label153:
                  if (var11 == 0) {
                     if (var10000 != 0) {
                        float var36;
                        var10000 = (var36 = var6 + 0.05F - this.t) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1);
                        if (var11 != 0) {
                           break label153;
                        }

                        if (var10000 >= 0) {
                           var10000 = 0;
                           break label153;
                        }
                     }

                     var10000 = 1;
                  }

                  label145: {
                     label213: {
                        int var12 = var10000;
                        if (var11 == 0) {
                           if (var12 != 0) {
                              this.i++;
                           }

                           var27 = this;
                           if (var11 != 0) {
                              break label213;
                           }

                           this.P = true;
                           this.t = var6;
                        }

                        if (this.I <= 0) {
                           var28 = null;
                           break label145;
                        }

                        var27 = this;
                     }

                     var28 = var27.Y(this.I - 1);
                  }

                  r4.x var13;
                  double var14;
                  label133: {
                     label238: {
                        var13 = var28;
                        if (var11 == 0) {
                           if (var13 != null) {
                              var10000 = var13.stroke();
                              if (var11 != 0) {
                                 return com.larpclient.DecompiledValues.bool(var10000);
                              }

                              if (var10000 == this.i) {
                                 var14 = Math.max(var2.distanceTo(var13.root()), var3.distanceTo(var13.tip()));
                                 var30 = var14;
                                 if (var11 != 0) {
                                    break label133;
                                 }

                                 if (!(var14 > 2.5)) {
                                    break label238;
                                 }

                                 this.J();
                                 this.c = var1;
                                 this.i++;
                                 this.P = true;
                                 if (var11 != 0) {
                                    break label238;
                                 }
                              }
                           }

                           this.e(new r4.x(var2, var3, var4, this.i, ++this.V), var10);
                        }

                        return true;
                     }

                     var30 = var4 - var13.time();
                  }

                  double var16 = var30;
                  double var37;
                  var10000 = (var37 = var16 - 1.0E-7) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
                  if (var11 == 0) {
                     label101:
                     if (var10000 > 0) {
                        label219: {
                           double var10001;
                           var32 = var14;
                           var10001 = 0.012;
                           label110:
                           if (var11 == 0) {
                              if (var14 < 0.012) {
                                 var32 = var16;
                                 var10001 = 0.045;
                                 if (var11 != 0) {
                                    break label110;
                                 }

                                 if (var16 < 0.045) {
                                    break label101;
                                 }
                              }

                              var32 = var14;
                              if (var11 != 0) {
                                 break label219;
                              }

                              var10001 = 0.001;
                           }

                           if (var32 < var10001) {
                              return false;
                           }

                           var32 = Math.ceil(var14 / 0.09);
                        }

                        int var18 = Math.clamp((int)var32, 1, 6);
                        int var19 = 1;

                        while (true) {
                           if (var19 <= var18) {
                              var10000 = var19;
                              if (var11 != 0) {
                                 break;
                              }

                              double var20 = (double)var19 / var18;
                              this.e(
                                 new r4.x(var13.root().lerp(var2, var20), var13.tip().lerp(var3, var20), var13.time() + var16 * var20, this.i, ++this.V), var10
                              );
                              var19++;
                              if (var11 == 0) {
                                 continue;
                              }
                           }

                           var10000 = 1;
                           break;
                        }

                        return com.larpclient.DecompiledValues.bool(var10000);
                     }

                     var10000 = 0;
                  }

                  return com.larpclient.DecompiledValues.bool(var10000);
               }
            }
         }

         this.J();
         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private void e(r4.x var1, int var2) {
      int var10000 = hr.W;
      int var4 = Math.clamp(var2, 4, 64);
      int var3 = var10000;

      while (true) {
         if (this.I >= var4) {
            this.b[this.u] = null;
            this.u = (this.u + 1) % 64;
            if (var3 != 0) {
               break;
            }

            this.I--;
            if (var3 == 0) {
               continue;
            }
         }

         this.b[(this.u + this.I++) % 64] = var1;
         break;
      }
   }

   public r4.x Y(int var1) {
      return this.b[(this.u + var1) % 64];
   }

   public List<r4.x> T$Listr4x() {
      ArrayList var2 = new ArrayList(this.I);
      int var3 = 0;
      int var1 = hr.W;

      List var10000;
      while (true) {
         if (var3 < this.I) {
            var10000 = var2;
            if (var1 != 0) {
               break;
            }

            var2.add(this.Y(var3));
            var3++;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = List.copyOf(var2);
         break;
      }

      return var10000;
   }

   private static boolean j(Vec3 var0) {
      int var1 = hr.W;
      Vec3 var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = Double.isFinite(var10000.x + var0.y + var0.z);
      return var1 != 0 ? var2 : var2;
   }

   public record x(Vec3 root, Vec3 tip, double time, int stroke, long serial) {
   }
}
