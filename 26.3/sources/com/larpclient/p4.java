package com.larpclient;

public final class p4 {
   public static final double i = 0.12;
   public static final double m = 0.48;
   private static final double Y = 3.8;
   private static final double q = 0.14;
   private static final double O = 0.22;
   private final p4.r x;
   private long X = -1L;
   private boolean p;
   private boolean C;
   private boolean f;
   private double Z;
   private double a;
   private double Q;
   private double S;
   private double z;
   private mn G;
   private p4.d h;
   private p4.b w = p4.b.p;
   private float r = -16.0F;
   static final double A = 2.101;
   static final double v = 0.15963829787234074;
   public static int J;

   public p4() {
      this(new p4.r());
   }

   private p4(p4.r var1) {
      this.x = var1;
   }

   public static p4.d y(hb var0) {
      return S(var0, 0.0);
   }

   public static p4.d S(hb var0, double var1) {
      int var4 = var0.width();
      int var10000 = J;
      int var5 = var0.height();
      int var6 = var0.navigation(0).x() + var0.menuWidth() + 18;
      int var7 = Math.max(0, var4 - 16 - var6);
      int var3 = var10000;
      var10000 = var7;
      if (var3 == 0) {
         if (var7 < 64) {
            return new p4.d(new b5.r(var4, 0, 0, 0), new b5.r(var4, 0, 0, 0), 0.0F, 0, false);
         }

         var10000 = var5;
      }

      if (var3 == 0) {
         if (var10000 < 180) {
            return new p4.d(new b5.r(var4, 0, 0, 0), new b5.r(var4, 0, 0, 0), 0.0F, 0, false);
         }

         var10000 = Math.min(240, var7);
      }

      int var8 = var10000;
      int var9 = (int)Math.min(360.0, Math.min(var5 * 0.59, var8 * 1.5));
      int var10 = Math.clamp((int)(var4 * 0.738 - var8 / 2.0), var6, var4 - 16 - var8);
      int var11 = Math.min(var5 - 18, (var5 + var9) / 2);
      int var12 = Math.max(58, var11 - var9);
      var9 = var11 - var12;
      float var13 = 0.94F * var9 / 2.125F;
      double var20;
      var10000 = (var20 = var1 - 0.15963829787234074) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
      if (var3 == 0) {
         if (var10000 > 0) {
            int var14 = (int)Math.ceil((2.101 + var1) * var13 - var9);
            int var15 = Math.min(var14, Math.max(0, var5 - 18 - var11));
            var11 += var15;
            var12 -= Math.min(var14 - var15, Math.max(0, var12 - 58));
            var9 = var11 - var12;
         }

         var10000 = Math.round(var11 - 0.101F * var13);
      }

      int var17 = var10000;
      return new p4.d(new b5.r(var10, var12, var8, var9), new b5.r(var10, var12 - 24, var8, 18), var13, var17, true);
   }

   public static int J(p4.d var0, double var1) {
      b5.r var3 = var0.model();
      return Math.clamp(var3.y() + var3.height() - (int)Math.ceil((2.101 + var1) * var0.scale()), 0, var3.y());
   }

   public static double N(p4.d var0, int var1) {
      return var1 + var0.scale() + 8.0F - var0.centerX();
   }

   public static double K(double var0) {
      return var0 / 3.8 + 0.18;
   }

   public p4.z B(long var1, boolean var3, boolean var4, boolean var5, boolean var6, p4.d var7, int var8, int var9, int var10) {
      p4.z var11 = this.T(var1, var3, var4, var5, var6, var7, var8, var9, var10);
      this.w = var11.stage();
      this.h = var7;
      this.f = var4;
      this.r = var11.pose().bodyYaw();
      return var11;
   }

   private p4.z T(long var1, boolean var3, boolean var4, boolean var5, boolean var6, p4.d var7, int var8, int var9, int var10) {
      long var10000 = 0;
      boolean var39 = false;
      p4 var45 = null;
      int var11;
      double var36;
      label280: {
         label283: {
            p4 var49;
            label284: {
               var11 = J;
               var10000 = this.X;
               long var10001 = 0L;
               if (var11 == 0) {
                  if (this.X < 0L) {
                     break label283;
                  }

                  var10000 = var1;
                  var49 = this;
                  if (var11 != 0) {
                     break label284;
                  }

                  var10001 = this.X;
               }

               if (var10000 < var10001) {
                  break label283;
               }

               var10000 = var1;
               var49 = this;
            }

            if (var11 == 0) {
               if (var10000 - var49.X > 500000000L) {
                  break label283;
               }

               var10000 = var1;
               var49 = this;
            }

            var36 = (var10000 - var49.X) / 1.0E9;
            break label280;
         }

         var36 = 0.0;
      }

      double var12;
      label262: {
         label286: {
            var12 = var36;
            p4 var37 = this;
            if (var11 == 0) {
               this.X = var1;
               if (var3 == false) {
                  break label286;
               }

               var37 = this;
            }

            byte var38 = (byte)(com.larpclient.DecompiledValues.byteValue(var37.p));
            if (var11 == 0) {
               if (var37.p == false) {
                  break label286;
               }

               var38 = (byte)(com.larpclient.DecompiledValues.byteValue(var6));
            }

            if (var38 != 0) {
               break label262;
            }
         }

         var12 = 0.0;
      }

      byte var50;
      label248: {
         label287: {
            var50 = (byte)(com.larpclient.DecompiledValues.byteValue(var3));
            if (var11 == 0) {
               if (var3 == false) {
                  break label287;
               }

               var50 = (byte)(com.larpclient.DecompiledValues.byteValue(var6));
            }

            if (var11 != 0) {
               break label248;
            }

            if (var50 != 0) {
               var50 = 1;
               break label248;
            }
         }

         var50 = 0;
      }

      label237: {
         label236: {
            label288: {
               this.p = com.larpclient.DecompiledValues.bool(var50);
               var39 = var6;
               if (var11 == 0) {
                  if (var6 == false) {
                     break label288;
                  }

                  var39 = var7.visible();
               }

               if (var11 != 0) {
                  break label237;
               }

               if (var39 != false) {
                  break label236;
               }
            }

            this.G = null;
         }

         var39 = var6;
      }

      if (var11 == 0) {
         if (var39 == false) {
            return new p4.z(p4.b.p, 0.0, 0.0, new p4.q(-90.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
         }

         var39 = var7.visible();
      }

      if (var11 == 0) {
         if (var39 == false) {
            return new p4.z(p4.b.p, 0.0, 0.0, new p4.q(-90.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
         }

         var39 = var4;
      }

      if (var11 == 0) {
         if (var39 == false) {
            this.G = null;
         }

         var39 = var4;
      }

      label212: {
         label211: {
            label290: {
               if (var11 == 0) {
                  if (var39 == false) {
                     break label290;
                  }

                  var39 = var5;
               }

               if (var11 != 0) {
                  break label212;
               }

               if (var39 != false) {
                  break label211;
               }
            }

            this.x.m = true;
         }

         var39 = this.C;
      }

      label199:
      if (var11 == 0) {
         if (var39 == false) {
            var39 = var3;
            if (var11 != 0) {
               break label199;
            }

            if (var3 != false) {
               this.C = true;
               this.Q = N(var7, var8) / var7.scale();
               var12 = 0.0;
            }
         }

         var39 = var4;
      }

      label192: {
         label291: {
            if (var11 == 0) {
               if (var39 == false) {
                  break label291;
               }

               this.a += var12;
               var39 = var9;
            }

            label185: {
               label292: {
                  if (var11 == 0) {
                     if ((var39 ? 1 : 0) < 0) {
                        break label292;
                     }

                     var39 = var10;
                  }

                  if (var11 != 0) {
                     break label185;
                  }

                  if ((var39 ? 1 : 0) >= 0) {
                     var39 = (1 != 0);
                     break label185;
                  }
               }

               var39 = (0 != 0);
            }

            int var14;
            label174: {
               var14 = (var39 ? 1 : 0);
               int var40 = var14;
               if (var11 == 0) {
                  if (var14 == 0) {
                     var36 = 0.0;
                     break label174;
                  }

                  var40 = var9;
               }

               var36 = Math.clamp((var40 - var7.centerX()) / Math.max(80.0, var7.model().height() * 0.8), -1.0, 1.0);
            }

            double var15;
            label168: {
               var15 = var36;
               int var42 = var14;
               if (var11 == 0) {
                  if (var14 == 0) {
                     var36 = 0.0;
                     break label168;
                  }

                  var42 = var10 - var7.model().y();
               }

               var36 = Math.clamp((var42 - var7.model().height() * 0.15) / Math.max(60.0, var7.model().height() * 0.7), -1.0, 1.0);
            }

            double var17 = var36;
            double var19 = -Math.expm1(-var12 * 9.0);
            this.S = this.S + (var15 - this.S) * var19;
            this.z = this.z + (var17 - this.z) * var19;
            if (var11 == 0) {
               break label192;
            }
         }

         this.a = this.S = this.z = 0.0;
      }

      float var16;
      float var31;
      float var32;
      label294: {
         var31 = (float)(-16.0 + this.S * 4.0);
         var32 = var4 != false ? (float)(-this.S * 0.3) : 0.0F;
         var16 = (float)(this.z * 0.2);
         p4.r var44 = this.x;
         if (var11 == 0) {
            label155: {
               if (this.x.m) {
                  var45 = this;
                  if (var11 != 0) {
                     break label155;
                  }

                  if (this.G != null) {
                     p4.z var33 = this.G.O(var12, var7.scale(), var7.floorY(), var8, var7.centerX(), var31, var32, var16, (float)(this.a * 20.0));
                     if (var11 != 0) {
                        return var33;
                     }

                     if (var33 != null) {
                        return var33;
                     }

                     this.G = null;
                  }
               }

               var45 = this;
            }

            if (var11 != 0) {
               break label294;
            }

            var44 = var45.x;
         }

         if (var44.m) {
            return new p4.z(p4.b.D, 0.0, 1.0, new p4.q(var31, var32, var16, 0.0F, 0.0F, (float)(this.a * 20.0)));
         }

         var45 = this;
      }

      if (!var45.C) {
         return new p4.z(p4.b.p, 0.0, 0.0, new p4.q(-90.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
      }

      double var34 = 0.12 + K(this.Q) + 0.48;
      this.Z = Math.min(this.Z + var12, var34);
      double var35 = this.Z - 0.12;
      var36 = var35;
      if (var11 == 0) {
         if (var35 < 0.0) {
            return new p4.z(p4.b.p, 0.0, 0.0, new p4.q(-90.0F, 0.0F, 0.0F, 0.0F, 0.0F, (float)(this.a * 20.0)));
         }

         var36 = var35;
      }

      float var22;
      label297: {
         p4.t var21 = N(var36, this.Q);
         var22 = (float)(var21.distance * 4.0);
         var36 = var35;
         double var51 = K(this.Q);
         if (var11 == 0) {
            if (var35 < var51) {
               return new p4.z(
                  p4.b.f,
                  N(var7, var8) * (1.0 - var21.distance / this.Q),
                  0.0,
                  new p4.q(-90.0F, 0.0F, 0.0F, var22, (float)(var21.speed / 5.0), (float)(this.a * 20.0))
               );
            }

            var36 = this.Z;
            if (var11 != 0) {
               break label297;
            }

            var51 = var34;
         }

         if (var36 >= var51) {
            this.x.m = true;
            return new p4.z(p4.b.D, 0.0, 1.0, new p4.q(var31, var32, var16, 0.0F, 0.0F, (float)(this.a * 20.0)));
         }

         var36 = var35 - K(this.Q);
      }

      double var23 = var36;
      double var25 = T(var23 / 0.48);
      double var27 = T(var23 / 0.33599999999999997);
      float var29 = (float)(-90.0 + (var31 + 90.0F) * var25);
      float var30 = (float)(Math.clamp(Math.toRadians(var29 - var31) + var32, -0.75, 0.75) * var27);
      return new p4.z(p4.b.q, 0.0, 0.0, new p4.q(var29, var30, (float)(var16 * var27), var22, 0.0F, (float)(this.a * 20.0)));
   }

   private static p4.t N(double var0, double var2) {
      int var10000 = J;
      double var5 = Math.max(0.0, var2 / 3.8 - 0.18);
      int var4 = var10000;
      double var10 = var0;
      double var10001 = var2;
      if (var4 == 0) {
         if (var0 >= K(var2)) {
            return new p4.t(var2, 0.0);
         }

         var10 = var0;
         var10001 = 0.14;
      }

      label32: {
         if (var4 == 0) {
            if (var10 < var10001) {
               double var9 = Math.max(0.0, var0);
               return new p4.t(3.8 * (var9 / 2.0 - 0.02228169203286535 * Math.sin(Math.PI * var9 / 0.14)), 3.8 * (0.5 - 0.5 * Math.cos(Math.PI * var9 / 0.14)));
            }

            var10 = var0;
            var10001 = 0.14;
            if (var4 != 0) {
               break label32;
            }

            var10001 = 0.14 + var5;
         }

         if (var10 < var10001) {
            return new p4.t(3.8 * (0.07 + var0 - 0.14), 3.8);
         }

         var10 = var0 - 0.14;
         var10001 = var5;
      }

      double var7 = var10 - var10001;
      return new p4.t(
         3.8 * (0.07 + var5 + var7 / 2.0 + 0.03501408748021698 * Math.sin(Math.PI * var7 / 0.22)), 3.8 * (0.5 + 0.5 * Math.cos(Math.PI * var7 / 0.22))
      );
   }

   private static double T(double var0) {
      var0 = Math.clamp(var0, 0.0, 1.0);
      return var0 * var0 * var0 * (var0 * (var0 * 6.0 - 15.0) + 10.0);
   }

   public boolean A(double var1, double var3) {
      int var5;
      p4 var7;
      label76: {
         var5 = J;
         var7 = this;
         if (var5 == 0) {
            if (this.h == null) {
               return false;
            }

            var7 = this;
         }

         boolean var6 = var7.h.visible();
         if (var5 != 0) {
            return var6;
         }

         if (var6) {
            if (var5 != 0) {
               return this.f;
            }

            if (this.f) {
               var7 = this;
               if (var5 != 0) {
                  break label76;
               }

               if (this.x.m) {
                  var7 = this;
                  break label76;
               }
            }
         }

         return false;
      }

      if (var5 == 0) {
         if (var7.G != null) {
            boolean var8 = this.G.T$Z();
            if (var5 == 0) {
               if (!var8) {
                  boolean var9 = this.G.m(var1, var3, this.h.scale());
                  if (var5 != 0) {
                     return var9;
                  }

                  if (!var9) {
                     return false;
                  }
               }

               var8 = true;
            }

            return var8;
         }

         var7 = this;
      }

      return var7.w != p4.b.D ? false : mn.G((var1 - this.h.centerX()) / this.h.scale(), (var3 - this.h.floorY()) / this.h.scale() + 1.15, false);
   }

   public boolean j(double var1, double var3) {
      p4 var6 = null;
      int var5 = J;
      boolean var10000 = this.A(var1, var3);
      if (var5 == 0) {
         label27:
         if (var10000) {
            var6 = this;
            label33:
            if (var5 == 0) {
               if (this.G != null) {
                  var6 = this;
                  if (var5 != 0) {
                     break label33;
                  }

                  if (this.G.T$Z()) {
                     break label27;
                  }
               }

               var6 = this;
            }

            if (var5 == 0) {
               if (var6.G == null) {
                  this.G = new mn(this.h.centerX(), this.h.floorY() - 1.15 * this.h.scale(), this.r);
               }

               var6 = this;
            }

            var6.G.S(var1, var3, this.h.scale());
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   public void b(double var1, double var3) {
      int var5 = J;
      p4 var10000 = this;
      if (var5 == 0) {
         if (this.G == null) {
            return;
         }

         var10000 = this;
      }

      var10000.G.z(var1, var3);
   }

   public boolean V() {
      int var1 = J;
      p4 var10000 = this;
      if (var1 == 0) {
         if (this.G == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.G.T();
      return var1 != 0 ? var2 : var2;
   }

   public boolean W() {
      int var1 = J;
      p4 var10000 = this;
      if (var1 == 0) {
         if (this.G == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.G.y();
      return var1 != 0 ? var2 : var2;
   }

   public double[][] n() {
      int var1 = J;
      p4 var10000 = this;
      if (var1 == 0) {
         if (this.G == null) {
            return null;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.h == null) {
            return null;
         }

         var10000 = this;
      }

      return var10000.G.E(this.h.scale());
   }

   public void J(boolean var1) {
      if (var1) {
         this.x.m = true;
      }

      this.G = null;
      this.B();
   }

   public void L() {
      this.x.m = this.C = false;
      this.Z = 0.0;
      this.G = null;
      this.B();
   }

   public void B() {
      this.X = -1L;
      this.p = false;
   }

   public record a(
      float rightArmX,
      float rightArmZ,
      float leftArmX,
      float leftArmZ,
      float rightLegX,
      float rightLegZ,
      float leftLegX,
      float leftLegZ,
      float headRoll,
      float weight,
      boolean crouch
   ) {
   }

   public enum b {
      p(),
      f(),
      q(),
      D(),
      F(),
      R(),
      t(),
      J(),
      e(),
      h(),
      n();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record c(double x, double y, float roll, double lift, p4.a limbs, float dizzy, float impact, double vx, double vy, float spin) {
   }

   public record d(b5.r model, b5.r name, float scale, int floorY, boolean visible) {
      public float centerX() {
         return this.model.x() + this.model.width() / 2.0F;
      }

      public int renderWidth() {
         return Math.max(this.model.width(), (int)Math.ceil(this.scale * 2.3));
      }
   }

   public record j(int left, int top, int side, float shiftX, float shiftY) {
      public static p4.j of(p4.c var0, float var1, double var2) {
         int var4 = (int)Math.ceil(2.0 * var2 * var1) + 2;
         int var5 = (int)Math.floor(var0.x() - var4 / 2.0);
         int var6 = (int)Math.floor(var0.y() - var4 / 2.0);
         float var7 = -1.251F;
         return new p4.j(var5, var6, var4, (float)((var0.x() - var5 - var4 / 2.0) / var1), (float)((var0.y() - var6 - var4) / var1) - var7);
      }
   }

   public record q(float bodyYaw, float headYaw, float headPitch, float walkPosition, float walkSpeed, float ageInTicks) {
   }

   public static final class r {
      private boolean m;

      public p4 w() {
         return new p4(this);
      }
   }

   private record t(double distance, double speed) {
   }

   public record z(p4.b stage, double xOffset, double nameOpacity, p4.q pose, p4.c toy) {
      public z(p4.b var1, double var2, double var4, p4.q var6) {
         this(var1, var2, var4, var6, null);
      }
   }
}
