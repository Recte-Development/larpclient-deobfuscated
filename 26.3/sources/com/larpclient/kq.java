package com.larpclient;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.List;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class kq {
   public static final int s = 64;
   public static final int v = 10;
   public static final int P = 27;
   public static final int X = 35;
   public static final int S = 46;
   public static final int e = 58;
   public static final int l = 33;
   public static final int U = 46;
   public static final int O = 27;
   public static final int h = 28;
   public static final int f = 2;
   public static final int W = 54;
   public static final float N = 34.0F;
   public static final int E = 20;
   public static final int D = 60;
   public static final int Q = 38;
   public static final int F = 26;
   public static final int A = 150;
   public static final int w = 7;
   public static final float u = 0.0F;
   public static final float I = -1.8F;
   public static final float m = -4.0F;
   public static final float z = 0.9375F;
   public static final float c = 0.37109375F;
   static final int M = 9;

   private kq() {
   }

   public static float s(float var0) {
      boolean var1 = k9.p;
      float var10000 = var0;
      if (!var1) {
         label23:
         if (!(var0 < 33.0F)) {
            var10000 = var0;
            float var10001 = 46.0F;
            if (!var1) {
               if (var0 > 46.0F) {
                  break label23;
               }

               var10000 = var0;
               if (var1) {
                  return var0;
               }

               var10001 = 35.0F;
            }

            if (var10000 <= var10001) {
               return 0.55F + 0.45F * (var0 - 33.0F) / 2.0F;
            }

            return 1.0F - 0.55F * (var0 - 33.0F - 2.0F) / 11.0F;
         }

         var10000 = 0.0F;
      }

      return var10000;
   }

   static PoseStack K() {
      PoseStack var0 = new PoseStack();
      var0.scale(-0.9375F, -0.9375F, 0.9375F);
      var0.translate(0.0F, -1.501F, 0.0F);
      return var0;
   }

   private static void o(PoseStack var0, float[] var1, k9.l var2, float var3, float var4, float var5) {
      int var6 = var2.ordinal() * 10;
      var0.translate(G(var1[var6], var3) / 16.0F, G(var1[var6 + 1], var4) / 16.0F, G(var1[var6 + 2], var5) / 16.0F);
      rc.q(var0, new Quaternionf().rotationZYX(G(var1[var6 + 5], 0.0F), G(var1[var6 + 4], 0.0F), G(var1[var6 + 3], 0.0F)));
   }

   private static float G(float var0, float var1) {
      boolean var2 = k9.p;
      float var10000 = var0;
      if (!var2) {
         var10000 = Float.isNaN(var0) ? var1 : var0;
      }

      return var10000;
   }

   static Vector3f V(PoseStack var0, float[] var1, ml var2, float var3) {
      var0.pushPose();

      try {
         o(var0, var1, k9.l.p, -5.0F, 2.0F, 0.0F);
         float var4 = G(var1[k9.l.p.ordinal() * 10 + 6], 0.0F);
         var0.translate(0.0F, 0.25F, 0.0F);
         rc.q(var0, new Quaternionf().rotationX(var4));
         var0.translate(0.0F, -0.25F, 0.0F);
         int var5 = k9.l.z.ordinal() * 10;
         var2.i(var0, G(var1[var5 + 3], 0.0F), G(var1[var5 + 4], 0.0F), G(var1[var5 + 5], 0.0F), G(var1[var5 + 7], 1.0F));
         return var0.last().pose().transformPosition(new Vector3f(0.0F, 0.0F, var3 / 16.0F));
      } finally {
         var0.popPose();
      }
   }

   public static Quaternionf I(float var0) {
      return new Quaternionf().rotationY((float)Math.toRadians(180.0F - var0));
   }

   static float W(int var0, int var1) {
      double var2 = Math.sin(var0 * 12.9898 + var1 * 78.233) * 43758.5453;
      return (float)(var2 - Math.floor(var2));
   }

   public static List<kq.k> Q(kq.y var0, float var1, int var2, boolean var3) {
      ArrayList var5 = new ArrayList();
      ml.b var6 = var0.k.W.b;
      int var10000 = (k9.p ? 1 : 0);
      int var7 = Math.min(Math.min((int)Math.floor(var1), var2), var0.e - 1);
      boolean var4 = (var10000 != 0);
      float var8 = var0.j();
      float var9 = Math.max(var8, 34.0F);
      int var10 = var0.a();
      int var11 = var7;

      while (true) {
         if (var11 >= 0) {
            float var23;
            var10000 = (var23 = var1 - var11 - var9) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
            if (var4 || var4) {
               break;
            }

            if (var10000 < 0) {
               float var12;
               int var13;
               float var14;
               label122: {
                  label135: {
                     var12 = var1 - var11;
                     var13 = (int)var0.Y((float)var11);
                     var14 = var0.Q(var11);
                     var10000 = var13;
                     if (!var4) {
                        if (var13 < 27) {
                           break label135;
                        }

                        var10000 = var13;
                     }

                     if (var4) {
                        break label122;
                     }

                     if (var10000 <= 28) {
                        var10000 = 1;
                        break label122;
                     }
                  }

                  var10000 = 0;
               }

               label111: {
                  label136: {
                     int var15 = var10000;
                     float var24;
                     var10000 = (var24 = var14 - 0.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
                     if (!var4) {
                        if (var10000 <= 0) {
                           var10000 = var15;
                           if (var4) {
                              break label111;
                           }

                           if (var15 == 0) {
                              break label136;
                           }
                        }

                        var10000 = 0;
                     }

                     int var16 = var10000;

                     while (var16 < var10) {
                        if (var4) {
                           return var5;
                        }

                        var5.add(V(var0, var11, var13, var16, var12, var15 != 0 ? var6.leak() : var14, var15 != 0 ? var6.leakLife() : var8, (var15 != 0)));
                        var16++;
                        if (var4) {
                           break;
                        }
                     }
                  }

                  var10000 = (var3 ? 1 : 0);
               }

               label138: {
                  if (!var4) {
                     if (var10000 == 0) {
                        break label138;
                     }

                     var10000 = (var6.wisp() ? 1 : 0);
                  }

                  if (!var4) {
                     if (var10000 == 0) {
                        break label138;
                     }

                     var10000 = var13;
                  }

                  if (!var4) {
                     if (var10000 < 6) {
                        break label138;
                     }

                     var10000 = var13;
                  }

                  label139: {
                     if (!var4) {
                        if (var10000 > 54) {
                           break label138;
                        }

                        var10000 = var11;
                        if (var4) {
                           break label139;
                        }

                        var10000 = var11 % 2;
                     }

                     if (var10000 != 0) {
                        break label138;
                     }

                     float var25;
                     var10000 = (var25 = var12 - 34.0F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
                  }

                  if (!var4 && var10000 < 0) {
                     var5.add(l(var0, var11, var13, var12));
                  }
               }

               var11--;
               if (!var4) {
                  continue;
               }
            }
         }

         var5.removeIf(var0x -> {
            boolean var1x = k9.p;
            float var2x;
            int var10000x = (var2x = var0x.alpha() - 0.0F) == 0.0F ? 0 : (var2x < 0.0F ? -1 : 1);
            if (!var1x) {
               var10000x = var10000x <= 0 ? 1 : 0;
            }

            return (var10000x != 0);
         });
         break;
      }

      return var5;
   }

   private static kq.k V(kq.y var0, int var1, int var2, int var3, float var4, float var5, float var6, boolean var7) {
      boolean var8 = k9.p;
      if (var4 >= var6) {
         return new kq.k(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, false);
      }

      ml.b var9 = var0.k.W.b;
      kq.e var10 = var0.k;
      float var11 = var0.i();
      int var12 = ((kq.e)null).V(var2);
      int var13 = var3 * 20;
      Vector3f var14 = new Vector3f(var10.Z[var12], var10.Z[var12 + 1], var10.Z[var12 + 2]);
      var14.add((W(var1, 1 + var13) - 0.5F) * 0.25F, (W(var1, 2 + var13) - 0.5F) * 0.15F, (W(var1, 3 + var13) - 0.5F) * 0.25F).normalize();
      if (!var8) {
         if (var0.U && !var7) {
            var14.add((W(var1, 11 + var13) - 0.5F) * 0.5F, -0.25F + (W(var1, 12 + var13) - 0.5F) * 0.3F, (W(var1, 13 + var13) - 0.5F) * 0.5F).normalize();
         }

         var14 = var0.C(Math.min(var1, var0.e - 1), var14);
      }

      float var15 = 0.11F;
      float var16 = (1.0F - (float)Math.exp(-var15 * var4)) / var15;
      float var17 = var7 ? 0.03F * var16 : (var9.speed() * (1.0F + 0.35F * var11) + 0.025F * W(var1, 4 + var13)) * var5 * var16;
      float var18 = 0.0035F * var4 + 9.0E-5F * var4 * var4;
      float var19 = var4 / 16.0F;
      Vector3f var20 = var0.P(var1, new Vector3f(var10.K[var12], var10.K[var12 + 1], var10.K[var12 + 2]));
      int var21 = Math.min(var1, var0.e - 1) * 9;
      float var22 = 0.35F * (1.0F - (float)Math.exp(-0.25F * var4)) / 0.25F;
      float var23 = var20.x + var14.x * var17 + var0.v[var21 + 6] * var22 + (float)Math.sin(var4 * 0.21F + W(var1, 5 + var13) * 6.283F) * 0.03F * var19;
      float var24 = var20.y + var14.y * var17 + var18 + var0.v[var21 + 7] * var22 * 0.5F;
      float var25 = var20.z + var14.z * var17 + var0.v[var21 + 8] * var22 + (float)Math.cos(var4 * 0.17F + W(var1, 6 + var13) * 6.283F) * 0.025F * var19;
      float var26 = var0.v[var21 + 4];
      float var27 = Math.min(var9.size() + var9.grow() * (1.0F + 0.3F * var11) * var4, var9.maxSize() * (1.0F + 0.5F * var11))
         * (0.8F + 0.4F * W(var1, 7 + var13))
         * var26;
      float var28 = Math.min(1.0F, var4 / 1.5F) * (float)Math.pow(Math.max(0.0F, 1.0F - var4 / var6), 1.5) * var9.alpha() * (0.5F + 0.5F * var5);
      float var29 = W(var1, 8 + var13) * 6.283F + var4 * 0.03F * (W(var1, 9 + var13) - 0.5F);
      return new kq.k(var23, var24, var25, var27, var28, var29, false);
   }

   private static kq.k l(kq.y var0, int var1, int var2, float var3) {
      int var4 = ((kq.e)null).V(var2);
      kq.e var5 = var0.k;
      Vector3f var6 = var0.P(var1, new Vector3f(var5.c[var4], var5.c[var4 + 1], var5.c[var4 + 2]));
      float var7 = var3 / 8.0F;
      float var8 = var6.x + (float)Math.sin(var3 * 0.3F + var1 * 0.7F) * 0.012F * var7;
      float var9 = var6.y + 0.012F * var3 + 1.0E-4F * var3 * var3;
      float var10 = var6.z + (float)Math.cos(var3 * 0.25F + var1) * 0.012F * var7;
      float var11 = var0.v[Math.min(var1, var0.e - 1) * 9 + 4];
      float var12 = (0.022F + 0.0045F * var3) * var11;
      float var13 = Math.min(1.0F, var3 / 2.0F) * (float)Math.pow(Math.max(0.0F, 1.0F - var3 / 34.0F), 1.4) * 0.32F;
      return new kq.k(var8, var9, var10, var12, var13, W(var1, 10) * 6.283F + var3 * 0.02F, true);
   }

   public static final class e {
      final float[] K;
      final float[] Z;
      final float[] c;
      public final ml W;

      private e(ml var1, int var2) {
         this.W = var1;
         this.K = new float[var2 * 3];
         this.Z = new float[var2 * 3];
         this.c = new float[var2 * 3];
      }

      public static kq.e W(k9 var0, ml var1) {
         byte var3 = 65;
         boolean var2 = k9.p;
         kq.e var4 = new kq.e(var1, var3);
         float[] var5 = new float[k9.f];
         int var6 = 0;

         kq.e var10000;
         while (true) {
            if (var6 < var3) {
               var0.J(var6, 0.0F, var5);
               PoseStack var7 = kq.K();
               var7.pushPose();
               kq.o(var7, var5, k9.l.i, 0.0F, 0.0F, 0.0F);
               Vector3f var8 = var7.last().pose().transformPosition(new Vector3f(0.0F, -0.1125F, -0.26875F));
               Vector3f var9 = var7.last().normal().transform(new Vector3f(0.0F, -0.15F, -1.0F)).normalize();
               var7.popPose();
               K(var4.K, var6, var8);
               var10000 = var4;
               if (var2) {
                  break;
               }

               K(var4.Z, var6, var9);
               K(var4.c, var6, kq.V(var7, var5, var1, -(var1 == ml.m ? 3.3F : 1.0F)));
               var6++;
               if (!var2) {
                  continue;
               }
            }

            var10000 = var4;
            break;
         }

         return var10000;
      }

      private static void K(float[] var0, int var1, Vector3f var2) {
         var0[var1 * 3] = var2.x;
         var0[var1 * 3 + 1] = var2.y;
         var0[var1 * 3 + 2] = var2.z;
      }

      private static int V(int var0) {
         return Math.clamp(var0, 0, 64) * 3;
      }

      public Vector3f v(float var1) {
         int var2 = (int)Math.floor(Math.max(0.0F, var1));
         float var3 = Math.max(0.0F, var1) - var2;
         int var4 = V(var2);
         int var5 = V(var2 + 1);
         return new Vector3f(
            this.c[var4] + (this.c[var5] - this.c[var4]) * var3,
            this.c[var4 + 1] + (this.c[var5 + 1] - this.c[var4 + 1]) * var3,
            this.c[var4 + 2] + (this.c[var5 + 2] - this.c[var4 + 2]) * var3
         );
      }

      public Vector3f D(int var1) {
         int var2 = V(var1);
         return new Vector3f(this.K[var2], this.K[var2 + 1], this.K[var2 + 2]);
      }
   }

   public record k(float x, float y, float z, float size, float alpha, float angle, boolean tip) {
   }

   public static final class y {
      public final kq.e k;
      public final double Z;
      public final double Q;
      public final double C;
      private final float[] v = new float[1359];
      private int e;
      private int D;
      private int M;
      private boolean n;
      private boolean U;

      public y(kq.e var1, double var2, double var4, double var6) {
         this.k = var1;
         this.Z = var2;
         this.Q = var4;
         this.C = var6;
      }

      public void V() {
         boolean var1 = k9.p;
         kq.y var10000 = this;
         if (!var1) {
            if (this.e > 20) {
               return;
            }

            var10000 = this;
         }

         var10000.n = true;
      }

      public boolean Y(int var1) {
         boolean var2 = k9.p;
         kq.y var10000 = this;
         if (!var2) {
            if (!this.n) {
               return false;
            }

            this.D = Math.clamp(var1 - 20, 0, 60);
            var10000 = this;
         }

         int var3 = var10000.D;
         if (!var2) {
            var3 = var10000.D < 60 ? 1 : 0;
         }

         return (var3 != 0);
      }

      public void j(int var1) {
         boolean var2 = k9.p;
         kq.y var10000 = this;
         if (!var2) {
            if (!this.n) {
               return;
            }

            this.Y(var1);
            this.n = false;
            var10000 = this;
         }

         var10000.M = Math.round(this.i() * 26.0F);
      }

      public void Q() {
         this.U = true;
      }

      public boolean b() {
         return this.n;
      }

      public boolean l() {
         return this.U;
      }

      public int T() {
         return this.D;
      }

      public int W() {
         return this.M;
      }

      public float i() {
         return this.D / 60.0F;
      }

      public int q() {
         return 64 + this.D + this.M;
      }

      public float Y(float var1) {
         boolean var2 = k9.p;
         float var6;
         int var10000 = (var6 = var1 - 20.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         if (!var2) {
            if (var10000 <= 0) {
               return var1;
            }

            var10000 = (this.n ? 1 : 0);
         }

         if (var10000 != 0) {
            return 20.0F;
         }

         float var3 = Math.max(20.0F, var1 - this.D);
         float var4 = var3;
         if (!var2) {
            if (var3 <= 38.0F) {
               return var3;
            }

            var4 = 38.0F;
         }

         return Math.max(var4, var3 - this.M);
      }

      public int a() {
         int var1 = this.k.W.b.perTick();
         return var1 + Math.round(this.i() * var1);
      }

      public float j() {
         return this.k.W.b.life() * (1.0F + 0.4F * this.i());
      }

      public float Q(int var1) {
         boolean var2;
         float var4;
         float var7;
         float var10001;
         float var10002;
         label60: {
            float var3 = 13.0F;
            var2 = k9.p;
            var4 = var1 - this.D - 33;
            byte var10000 = (byte)(this.n ? 1 : 0);
            if (!var2) {
               if (this.n) {
                  return 0.0F;
               }

               if (var2) {
                  return var4;
               }

               float var10;
               var10000 = (byte)((var10 = var4 - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1));
            }

            if (var10000 >= 0) {
               var7 = var4;
               var10001 = var3;
               var10002 = this.M;
               if (var2) {
                  break label60;
               }

               if (!(var4 > var3 + var10002)) {
                  var7 = 33.0F;
                  var10001 = var4 * var3;
                  var10002 = var3 + this.M;
                  break label60;
               }
            }

            return 0.0F;
         }

         float var5 = kq.s(var7 + var10001 / var10002);
         int var8 = (this.U ? 1 : 0);
         if (!var2) {
            if (!this.U) {
               return var5;
            }

            if (var2) {
               return var4;
            }

            var8 = Math.floorMod((int)var4, 7);
         }

         return var8 < 2 ? Math.max(0.6F, var5) : 0.0F;
      }

      public void f(int var1, double var2, double var4, double var6, float var8, float var9, boolean var10, double var11, double var13, double var15) {
         boolean var17 = k9.p;
         int var10000 = var1;
         if (!var17) {
            if (var1 != this.e) {
               return;
            }

            var10000 = var1;
         }

         if (!var17) {
            if (var10000 > 150) {
               return;
            }

            var10000 = var1 * 9;
         }

         int var18 = var10000;
         this.v[var18] = (float)(var2 - this.Z);
         this.v[var18 + 1] = (float)(var4 - this.Q);
         float[] var19 = this.v;
         int var10001 = var18 + 2;
         float var10002 = (float)(var6 - this.C);
         if (!var17) {
            this.v[var10001] = var10002;
            this.v[var18 + 3] = var8;
            this.v[var18 + 4] = var9;
            var19 = this.v;
            var10001 = var18 + 5;
            var10002 = var10 ? 0.37109375F * var9 : 0.0F;
         }

         var19[var10001] = var10002;
         this.v[var18 + 6] = (float)var11;
         this.v[var18 + 7] = (float)var13;
         this.v[var18 + 8] = (float)var15;
         this.e++;
      }

      public int U() {
         return this.e;
      }

      public Vector3f P(int var1, Vector3f var2) {
         int var3 = Math.clamp(var1, 0, Math.max(0, this.e - 1)) * 9;
         Vector3f var4 = kq.I(this.v[var3 + 3]).transform(new Vector3f(var2).mul(this.v[var3 + 4]));
         return var4.add(this.v[var3], this.v[var3 + 1] - this.v[var3 + 5], this.v[var3 + 2]);
      }

      private Vector3f C(int var1, Vector3f var2) {
         return kq.I(this.v[var1 * 9 + 3]).transform(new Vector3f(var2));
      }
   }
}
