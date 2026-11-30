package com.larpclient;

import com.larpclient.module.v6;
import java.util.SplittableRandom;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class h6 {
   static final double V = 0.546;
   static final double j = 0.4;
   static final double y = 1.5;
   private static final float i = 6.0F;
   private static final int R = Integer.MIN_VALUE;
   static final double g = 0.85;
   static final float u = 6.0F;
   static final float a = 1.2F;
   static final float C = 1.4F;
   static final float E = 0.35F;
   static final float b = 0.3F;
   private final h6.d I;
   private final com.larpclient.module.c P = new com.larpclient.module.c(com.larpclient.module.c.C);
   private final com.larpclient.module.k c = new com.larpclient.module.k();
   private final SplittableRandom U = new SplittableRandom();
   private float S;
   private float m;
   private float r;
   private boolean K;
   private boolean v;
   private float F;
   private float k = 1.0F;
   private float h;
   private float Q;
   private float p;
   private float n;
   private float x = Float.NaN;
   private float J = Float.NaN;
   private float q;
   private float O;
   private float Z;
   private float o;
   private int M;
   private int Y;
   private boolean D;
   private boolean w;
   private float z;
   private float A;
   static final float B = 4.0F;
   private int f = -1;
   private int t = Integer.MIN_VALUE;

   public h6() {
      this(h6.d.STEADY);
   }

   public h6(h6.d var1) {
      this.I = var1;
      this.q();
   }

   public void q() {
      this.S = this.m = 0.0F;
      this.K = this.v = false;
      this.f = -1;
      this.t = Integer.MIN_VALUE;
      this.r = this.N();
      this.P.S();
      this.c.R();
      this.F = 0.0F;
      this.k = 1.0F;
      this.h = this.Q = this.p = this.n = 0.0F;
      this.x = this.J = Float.NaN;
      this.q = this.O = this.Z = this.o = 0.0F;
      this.M = this.Y = 0;
      this.D = false;
      this.z = this.A = 0.0F;
   }

   public float[] C(float var1, float var2, float var3, float var4, boolean var5) {
      return this.g(var1, var2, var3, var4, var5, false);
   }

   public float[] g(float var1, float var2, float var3, float var4, boolean var5, boolean var6) {
      int var14 = 0;
      float var16 = 0;
      boolean var7 = sy.p;
      h6 var10000 = this;
      if (!var7) {
         this.w = var6;
         if (!this.I.glide()) {
            label71: {
               float var8;
               float var9;
               float var10;
               label79: {
                  var8 = Mth.wrapDegrees(var3 - var1);
                  var9 = Mth.clamp(var4, -90.0F, 90.0F) - var2;
                  var10 = (float)Math.hypot(var8, var9);
                  if (!var7) {
                     label73: {
                        label80: {
                           label58:
                           if (var5) {
                              float var19;
                              var14 = (var19 = var10 - this.r) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
                              if (var7) {
                                 break label80;
                              }

                              if (var14 > 0) {
                                 var10000 = this;
                                 if (var7) {
                                    break label73;
                                 }

                                 if (!this.K) {
                                    break label58;
                                 }

                                 var16 = var10;
                                 if (var7) {
                                    break label79;
                                 }

                                 if (!(var10 <= 3.5F)) {
                                    break label58;
                                 }
                              }

                              var10000 = this;
                              if (var7) {
                                 break label71;
                              }

                              var14 = (this.K ? 1 : 0);
                              break label80;
                           }

                           var10000 = this;
                           break label73;
                        }

                        if (var14 == 0) {
                           this.r = this.N();
                        }

                        this.K = true;
                        var10000 = this;
                        break label71;
                     }

                     var10000.K = false;
                  }

                  var16 = var10;
               }

               float var20;
               int var18 = (var20 = var16 - 6.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
               if (!var7) {
                  var18 = var18 < 0 ? 1 : 0;
               }

               int var11 = var18;
               this.P.I();
               float var12 = com.larpclient.DecompiledValues.bool(this.P.G(var10, (var11 != 0)));
               this.S = x(
                  var8,
                  this.S,
                  12.0F * this.P.b(com.larpclient.module.c.d.x, (var11 != 0)) * var12,
                  3.0F,
                  0.32F,
                  this.P.i(com.larpclient.module.c.d.x) * 0.08F
               );
               this.m = x(
                  var9,
                  this.m,
                  9.0F * this.P.b(com.larpclient.module.c.d.v, (var11 != 0)) * var12,
                  2.25F,
                  0.32F,
                  this.P.i(com.larpclient.module.c.d.v) * 0.06F
               );
               this.m = J(this.m + this.P.A(this.S), var9);
               com.larpclient.module.e var13 = this.c.r(new com.larpclient.module.e(var1, var2), new com.larpclient.module.e(var1 + this.S, var2 + this.m));
               return new float[]{var13.N, var13.X};
            }

            var10000.S = this.m = 0.0F;
            return new float[]{var1, var2};
         }

         var10000 = this;
      }

      return var10000.N(var1, var2, var3, var4, var5);
   }

   private float[] N(float var1, float var2, float var3, float var4, boolean var5) {
      float var37 = 0;
      int var44 = 0;
      float var39 = 0;
      float var41 = 0;

      float var7;
      float var8;
      label166: {
         boolean var6;
         label179: {
            int var35;
            label168: {
               label160: {
                  boolean var10000 = sy.p;
                  var4 = Mth.clamp(var4, -90.0F, 90.0F);
                  var6 = var10000;
                  h6 var34 = this;
                  if (!var6) {
                     if (!Float.isNaN(this.x)) {
                        double var46;
                        var35 = (var46 = Math.hypot(Mth.wrapDegrees(var3 - this.x), var4 - this.J) - 3.0) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
                        if (var6) {
                           break label168;
                        }

                        if (var35 <= 0) {
                           break label160;
                        }
                     }

                     var34 = this;
                  }

                  var34.E(var1, var2, var3, var4);
               }

               this.x = var3;
               if (var6) {
                  break label179;
               }

               this.J = var4;
               this.P.I();
               var35 = (com.larpclient.DecompiledValues.integer(var5));
            }

            if (var35 != 0) {
               label170: {
                  h6 var36 = this;
                  if (!var6) {
                     if (!this.D) {
                        this.D = true;
                        float var9 = this.w ? 0.0F : 4.0F;
                        this.z = Mth.clamp(Mth.wrapDegrees(var1 - var3), -var9, var9);
                        this.A = Mth.clamp(var2 - var4, -var9, var9);
                     }

                     var37 = var3 + this.z;
                     if (var6) {
                        break label170;
                     }

                     var3 = var37;
                     var4 = Mth.clamp(var4 + this.A, -90.0F, 90.0F);
                     var36 = this;
                  }

                  if (--var36.M <= 0) {
                     double var25 = this.U.nextDouble() * Math.PI * 2.0;
                     double var11 = Math.sqrt(this.U.nextDouble()) * 1.4F * (this.w ? 0.3F : 1.0F);
                     this.Z = (float)(Math.cos(var25) * var11);
                     this.o = (float)(Math.sin(var25) * var11 * 0.7);
                     this.M = 12 + this.U.nextInt(20);
                  }

                  this.q = this.q + (this.Z - this.q) * 0.12F;
                  this.O = this.O + (this.o - this.O) * 0.12F;
                  var37 = Mth.wrapDegrees(var3 + this.q - var1);
               }

               float var10;
               float var13;
               float var30;
               label138: {
                  float var26 = var37;
                  var10 = Mth.clamp(var4 + this.O, -90.0F, 90.0F) - var2;
                  var30 = (float)Math.hypot(var26, var10);
                  this.F *= 0.45F;
                  float var12 = Math.max(this.F, Math.min(0.35F, var30 * 0.15F));
                  var13 = Math.min(var12, var30);
                  float var38 = var30;
                  if (!var6) {
                     if (var30 < 1.0E-4F) {
                        var39 = 0.0F;
                        break label138;
                     }

                     var38 = var26 / var30;
                  }

                  var39 = var38 * var13;
               }

               label132: {
                  var7 = var39;
                  float var40 = var30;
                  if (!var6) {
                     if (var30 < 1.0E-4F) {
                        var41 = 0.0F;
                        break label132;
                     }

                     var40 = var10 / var30;
                  }

                  var41 = var40 * var13;
               }

               var8 = var41;
               if (!var6) {
                  break label166;
               }
            }

            this.D = false;
            if (var6) {
               return new float[]{var1, var2};
            }
         }

         if (this.Y > 0) {
            this.Y--;
            return new float[]{var1, var2};
         }

         float var27;
         float var29;
         float var31;
         float var42;
         label172: {
            label117: {
               float var10001;
               var27 = Mth.wrapDegrees(var3 + this.Q - var1);
               var29 = Mth.clamp(var4 + this.p, -90.0F, 90.0F) - var2;
               var31 = (float)Math.hypot(var27, var29);
               var42 = var31;
               var10001 = 1.5F;
               label116:
               if (!var6) {
                  label114: {
                     label113:
                     if (var31 < 1.5F) {
                        h6 var43 = this;
                        if (!var6) {
                           if (this.Q == 0.0F) {
                              var42 = this.p;
                              if (var6) {
                                 break label114;
                              }

                              if (this.p == 0.0F) {
                                 break label113;
                              }
                           }

                           this.Q = this.p = 0.0F;
                           var42 = var3 - var1;
                           if (var6) {
                              break label114;
                           }

                           var27 = Mth.wrapDegrees(var42);
                           var29 = var4 - var2;
                           var31 = (float)Math.hypot(var27, var29);
                           var43 = this;
                        }

                        if (var43.I == h6.d.QUICK) {
                           var42 = var31;
                           var10001 = 1.5F;
                           if (var6) {
                              break label116;
                           }

                           if (var31 > 1.5F) {
                              var44 = (this.w ? 1 : 0);
                              if (var6) {
                                 break label117;
                              }

                              if (!this.w) {
                                 this.F *= 0.35F;
                                 this.Y = this.U.nextInt(2);
                                 this.n = var31;
                              }
                           }
                        }
                     }

                     var42 = var31;
                  }

                  if (var6) {
                     break label172;
                  }

                  var10001 = 1.0E-4F;
               }

               float var47;
               var44 = (var47 = var42 - var10001) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
            }

            if (var44 < 0) {
               return new float[]{var1, var2};
            }

            var42 = this.I.speed() * this.k;
         }

         float var48;
         int var10005 = (var48 = var31 - 6.0F) == 0.0F ? 0 : (var48 < 0.0F ? -1 : 1);
         if (!var6) {
            var10005 = var10005 < 0 ? 1 : 0;
         }

         float var32 = com.larpclient.DecompiledValues.bool(var42 * (0.9F + 0.1F * this.P.b(com.larpclient.module.c.d.x, (var10005 != 0))));
         float var33 = (float)Math.sqrt(2.0F * this.I.braking() * var31) - this.I.braking() * 0.5F;
         float var14 = Math.max(0.3F, Math.min(var32, Math.min(var33, var31 * this.I.share())));
         this.F = Math.min(var31, this.F + Mth.clamp(var14 - this.F, -this.I.braking() * 1.5F, this.I.acceleration()));
         var42 = this.n;
         if (!var6) {
            var42 = this.n > 0.0F ? Mth.clamp(1.0F - var31 / this.n, 0.0F, 1.0F) : 1.0F;
         }

         float var15 = var42;
         float var16 = this.h * Mth.sin((float) Math.PI * var15);
         float var17 = var27 / var31;
         float var18 = var29 / var31;
         float var19 = var17 - var18 * var16;
         float var20 = var18 + var17 * var16;
         float var21 = (float)Math.hypot(var19, var20);
         var7 = var19 / var21 * this.F + this.P.i(com.larpclient.module.c.d.x) * 0.04F * this.F;
         var8 = var20 / var21 * this.F + this.P.i(com.larpclient.module.c.d.v) * 0.03F * this.F + this.P.A(var19 / var21 * this.F) * 0.5F;
         var7 = J(var7, var27);
         var8 = J(var8, var29);
      }

      com.larpclient.module.e var28 = this.c.r(new com.larpclient.module.e(var1, var2), new com.larpclient.module.e(var1 + var7, var2 + var8));
      return new float[]{var28.N, var28.X};
   }

   private void E(float var1, float var2, float var3, float var4) {
      float var20 = 0;
      double var23 = 0;
      h6 var25 = null;
      int var29 = 0;
      boolean var5;
      float var6;
      float var7;
      int var18;
      label90: {
         label93: {
            var6 = Mth.wrapDegrees(var3 - var1);
            var7 = var4 - var2;
            boolean var10000 = sy.p;
            this.n = (float)Math.hypot(var6, var7);
            var5 = var10000;
            float var17 = var7;
            float var10001 = 0.0F;
            if (!var5) {
               if (!(var7 > 0.0F)) {
                  break label93;
               }

               var17 = var7;
               var10001 = Math.abs(var6) * 0.5F;
            }

            float var30;
            var18 = (var30 = var17 - var10001) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
            if (var5) {
               break label90;
            }

            if (var18 > 0) {
               var18 = 1;
               break label90;
            }
         }

         var18 = 0;
      }

      int var8 = var18;
      float var26 = 0.88F;
      float var10002 = (float)this.U.nextDouble();
      if (!var5) {
         var26 = 0.88F + var10002 * 0.24F;
         var10002 = var8 != 0 ? 0.92F : 1.0F;
      }

      label78: {
         label77: {
            label94: {
               this.k = var26 * var10002;
               h6 var19 = this;
               if (!var5) {
                  this.h = (float)(this.U.nextDouble() * 2.0 - 1.0) * 0.16F;
                  if (this.I != h6.d.QUICK) {
                     break label94;
                  }

                  var19 = this;
               }

               var20 = var19.n;
               if (var5) {
                  break label77;
               }

               label70:
               if (var19.n > 2.0F) {
                  h6 var21 = this;
                  if (!var5) {
                     if (this.w) {
                        break label70;
                     }

                     var21 = this;
                  }

                  label63: {
                     SplittableRandom var22 = var21.U;
                     if (!var5) {
                        if (var21.U.nextDouble() < 0.85) {
                           double var24 = 0.02;
                           double var27 = this.U.nextDouble();
                           if (!var5) {
                              var24 = -(0.02 + var27 * 0.1);
                              var27 = var8 != 0 ? 1.3 : 1.0;
                           }

                           var23 = var24 * var27;
                           break label63;
                        }

                        var22 = this.U;
                     }

                     var23 = var22.nextDouble() * 0.03;
                  }

                  double var9 = var23;
                  var9 = Mth.clamp(var9 * this.n, -6.0, 1.2F);
                  double var11 = (this.U.nextDouble() * 2.0 - 1.0) * Math.abs(var9) / 2.25;
                  float var13 = var6 / this.n;
                  float var14 = var7 / this.n;
                  this.Q = (float)(var13 * var9 - var14 * var11);
                  this.p = (float)(var14 * var9 + var13 * var11);
                  if (!var5) {
                     break label78;
                  }
               }
            }

            var20 = Math.min(1.2F, this.n * 0.03F);
         }

         float var16 = var20;
         this.Q = (float)(this.U.nextDouble() * 2.0 - 1.0) * var16;
         this.p = (float)(this.U.nextDouble() * 2.0 - 1.0) * var16 * 0.7F;
      }

      label53: {
         var25 = this;
         h6 var28 = this;
         if (!var5) {
            this.q = this.O = 0.0F;
            this.M = 0;
            this.D = false;
            var25 = this;
            if (!(this.n > 8.0F)) {
               var29 = 0;
               break label53;
            }

            var28 = this;
         }

         var29 = var28.U.nextInt(3);
      }

      var25.Y = var29;
   }

   private static float x(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = Mth.clamp(var0 * var4 * (1.0F + var5), -var2, var2);
      return J(var1 + Mth.clamp(var6 - var1, -var3, var3), var0);
   }

   private static float J(float var0, float var1) {
      boolean var2 = sy.p;
      float var10000 = Math.signum(var0);
      float var10001 = var1;
      if (!var2) {
         if (var10000 != Math.signum(var1)) {
            return 0.0F;
         }

         var10000 = Math.min(Math.abs(var0), Math.abs(var1));
         var10001 = var1;
      }

      return Math.copySign(var10000, var10001);
   }

   private float N() {
      return 0.8F + (float)this.U.nextDouble() * 1.2F;
   }

   public boolean d(double var1, double var3, boolean var5) {
      h6 var9 = null;
      boolean var6 = sy.p;
      int var10000 = (com.larpclient.DecompiledValues.integer(var5));
      if (!var6) {
         label73:
         if (var5) {
            double var10;
            var10000 = (var10 = var1 - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (!var6) {
               if (var10000 <= 0) {
                  break label73;
               }

               var10000 = (com.larpclient.DecompiledValues.integer(this.v));
            }

            if (!var6) {
               if (var10000 != 0) {
                  double var11;
                  var10000 = (var11 = var1 - (F(var3) + 0.04)) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
                  if (var6) {
                     return com.larpclient.DecompiledValues.bool(var10000);
                  }

                  if (var10000 > 0) {
                     return this.v;
                  }

                  this.v = false;
                  if (!var6) {
                     return this.v;
                  }
               }

               double var12;
               var10000 = (var12 = var1 - 0.4) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            }

            label82: {
               label83: {
                  if (!var6) {
                     if (var10000 <= 0) {
                        break label82;
                     }

                     var9 = this;
                     if (var6) {
                        break label83;
                     }

                     var10000 = this.f;
                  }

                  if (var10000 < 0) {
                     this.f = this.U.nextInt(1, 5);
                     if (!var6) {
                        return this.v;
                     }
                  }

                  var9 = this;
               }

               if (var6) {
                  return var9.v;
               }

               if (--var9.f > 0) {
                  return this.v;
               }

               this.v = true;
               this.f = -1;
               if (!var6) {
                  return this.v;
               }
            }

            this.f = -1;
            return this.v;
         }

         this.v = false;
         this.f = -1;
         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public boolean u() {
      return this.v;
   }

   public static double F(double var0) {
      return Math.max(0.0, var0) * 0.546 / 0.45399999999999996;
   }

   public Input w(float var1, Vec3 var2) {
      h6 var11 = null;
      double var12;
      double var10001;
      double var10002;
      label49: {
         int var8;
         label52: {
            boolean var10000 = sy.p;
            double var4 = Math.toDegrees(Math.atan2(var2.z, var2.x)) - 90.0;
            double var6 = Mth.wrapDegrees(var4 - var1);
            boolean var3 = var10000;
            var8 = (int)Math.round(var6 / 45.0);
            int var10 = var8;
            if (!var3) {
               if (var8 == -4) {
                  var8 = 4;
               }

               var11 = this;
               if (var3) {
                  break label52;
               }

               var10 = this.t;
            }

            if (var10 != Integer.MIN_VALUE) {
               var12 = var6;
               var10001 = this.t;
               var10002 = 45.0;
               if (var3) {
                  break label49;
               }

               if (Math.abs(Mth.wrapDegrees(var6 - var10001 * 45.0)) < 28.5) {
                  var8 = this.t;
               }
            }

            var11 = this;
         }

         var11.t = var8;
         var12 = var1;
         var10001 = var8;
         var10002 = 45.0;
      }

      float[] var9 = v6.T(var12 + var10001 * var10002, var1);
      return new Input(var9[0] > 0.0F, var9[0] < 0.0F, var9[1] > 0.0F, var9[1] < 0.0F, false, false, false);
   }

   public static Vec2 S(Input var0) {
      boolean var1;
      float var4;
      label31: {
         var1 = sy.p;
         Input var10000 = var0;
         if (!var1) {
            if (var0.forward() == var0.backward()) {
               var4 = 0.0F;
               break label31;
            }

            var10000 = var0;
         }

         var4 = var10000.forward() ? 1.0F : -1.0F;
      }

      float var2;
      label25: {
         var2 = var4;
         Input var5 = var0;
         if (!var1) {
            if (var0.left() == var0.right()) {
               var4 = 0.0F;
               break label25;
            }

            var5 = var0;
         }

         var4 = var5.left() ? 1.0F : -1.0F;
      }

      float var3 = var4;
      return new Vec2(var3, var2).normalized();
   }

   public static double v(Vec3 var0, Vec3 var1, Direction var2) {
      return (var1.x - var0.x) * var2.getStepX() + (var1.z - var0.z) * var2.getStepZ();
   }

   public static double X(Vec3 var0, Vec3 var1, Direction var2) {
      Direction var3 = var2.getClockWise();
      return (var1.x - var0.x) * var3.getStepX() + (var1.z - var0.z) * var3.getStepZ();
   }

   public static Vec3 f(Vec3 var0, Vec3 var1, Direction var2) {
      Direction var3 = var2.getClockWise();
      double var4 = X(var0, var1, var2);
      return new Vec3(var2.getStepX() * 1.5 + var3.getStepX() * var4, 0.0, var2.getStepZ() * 1.5 + var3.getStepZ() * var4);
   }

   public record d(float speed, float acceleration, float braking, float share, boolean glide) {
      public static final h6.d STEADY = new h6.d(12.0F, 3.0F, 3.0F, 0.32F, false);
      public static final h6.d QUICK = new h6.d(18.0F, 4.5F, 4.0F, 0.45F, true);
   }
}
