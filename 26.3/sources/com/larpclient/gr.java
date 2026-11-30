package com.larpclient;

import com.larpclient.mixin.Ui3DExtractorAccessor;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;

public final class gr {
   public static final ScreenRectangle B = new ScreenRectangle(0, 0, 1, 1);
   private static final double l = -10000.0;
   private static gr.k U;
   private static Object d;
   private static gr.k z;
   private static boolean L;
   private static int Q;
   private static int r = -1;
   private static final double[] V = new double[4];
   private static final double[] Z = new double[4];
   private static boolean K;
   private static boolean q;
   private static Object j;
   private static double G = 1.0;
   private static double W;
   private static double J;
   private static final gr.i X = new gr.i();

   private gr() {
   }

   private static int y(double var0, int var2) {
      return (int)Math.clamp(var0, 0.0, Math.max(1, var2));
   }

   public static void I(Object var0, gr.k var1) {
      label36: {
         boolean var10000;
         label39: {
            label40: {
               int var2 = gw.v;
               var10000 = K;
               if (var2 == 0) {
                  if (K) {
                     var10000 = (boolean)d;
                     if (var2 != 0) {
                        break label40;
                     }

                     if (d != null) {
                        System.arraycopy(V, 0, Z, 0, 4);
                        j = d;
                        q = true;
                     }
                  }

                  var10000 = false;
               }

               if (var2 != 0) {
                  break label39;
               }

               K = var10000;
               var10000 = (boolean)var0;
            }

            if (var10000 == j) {
               break label36;
            }

            var10000 = false;
         }

         q = var10000;
      }

      d = var1 == null ? null : var0;
      U = var1;
   }

   public static void Z(GuiGraphicsExtractor var0, gr.k var1, boolean var2, Runnable var3) {
      gr.w var4 = (gr.w)((Ui3DExtractorAccessor)var0).larpGuiRenderState();
      var4.larpWarpBegin(var1, var2);
      Q++;

      try {
         var3.run();
      } finally {
         Q--;
         var4.larpWarpEnd();
      }
   }

   public static boolean L() {
      int var0 = gw.v;
      int var10000 = Q;
      if (var0 == 0) {
         var10000 = Q > 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public static void F(double var0, double var2, double var4) {
      G = Math.max(0.01, var0);
      W = var2;
      J = var4;
   }

   public static double[] T(Object var0) {
      int var1 = gw.v;
      if (q) {
         if (var1 != 0) {
            return (double[])var0;
         }

         if (var0 == j) {
            return (double[])Z.clone();
         }
      }

      return null;
   }

   public static gr.k E(Object var0) {
      int var1 = gw.v;
      Object var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0;
      }

      return var10000 == d ? U : null;
   }

   public static void i(int var0, gr.k var1, boolean var2) {
      r = var1 == null ? -1 : var0;
      z = var1;
      L = var2;
   }

   public static gr.k T() {
      return r >= 0 ? z : null;
   }

   private static void J(float var0, float var1) {
      int var2 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(L));
      if (var2 == 0) {
         if (!L) {
            return;
         }

         var10000 = r;
      }

      if (var2 == 0) {
         if (var10000 < 0) {
            return;
         }

         var10000 = r;
      }

      if (var10000 <= 1) {
         double var3 = W + (var0 - W) / G;
         double var5 = J + (var1 - J) / G;
         if (var2 == 0) {
            if (!K) {
               V[0] = V[2] = var3;
               V[1] = V[3] = var5;
               K = true;
               return;
            }

            V[0] = Math.min(V[0], var3);
            V[1] = Math.min(V[1], var5);
            V[2] = Math.max(V[2], var3);
            V[3] = Math.max(V[3], var5);
         }
      }
   }

   public static gr.i I(VertexConsumer var0, gr.k var1, boolean var2) {
      return S(var0, var1, var2, null, gr.o.X);
   }

   public static gr.i S(VertexConsumer var0, gr.k var1, boolean var2, ScreenRectangle var3, gr.o var4) {
      return X.P(var0, var1, var2, var1.clipsFlat() && var4 != gr.o.M ? var3 : null, var4);
   }

   public static final class i implements VertexConsumer {
      private static final float R = 12.0F;
      private static final int F = 1;
      private static final int D = 2;
      private static final int P = 4;
      private static final int f = 8;
      private static final int c = 16;
      private static final int j = 32;
      private VertexConsumer T;
      private gr.k i;
      private ScreenRectangle a;
      private boolean O;
      private boolean N;
      private boolean A;
      private int H = -1;
      private int x;
      private int o;
      private int I;
      private final float[] p = new float[4];
      private final float[] g = new float[4];
      private final float[] G = new float[4];
      private final float[] m = new float[4];
      private final float[] J = new float[4];
      private final int[] K = new int[4];
      private final int[] Z = new int[4];
      private final int[] E = new int[4];
      private final int[] q = new int[4];
      private final int[] l = new int[4];
      private float S;
      private float U;
      private float B;
      private float y;

      private gr.i P(VertexConsumer var1, gr.k var2, boolean var3, ScreenRectangle var4, gr.o var5) {
         this.T = var1;
         int var10000 = gw.v;
         this.i = var2;
         int var6 = var10000;
         gr.i var7 = this;
         boolean var10001 = var3;
         if (var6 == 0) {
            this.O = var3;
            this.a = var4;
            var7 = this;
            var10001 = var5 == gr.o.M;
         }

         var7.N = var10001;
         this.A = var5 == gr.o.Q;
         this.H = -1;
         this.x = 0;
         return this;
      }

      public void b() {
         gr.i var3;
         label29: {
            label31: {
               int var1 = gw.v;
               int var10000 = this.H;
               if (var1 == 0) {
                  if (this.H == 3) {
                     this.D();
                     if (var1 == 0) {
                        break label31;
                     }
                  }

                  var10000 = 0;
               }

               int var2 = var10000;

               while (var2 <= this.H) {
                  var3 = this;
                  if (var1 != 0) {
                     break label29;
                  }

                  this.X(var2);
                  var2++;
                  if (var1 != 0) {
                     break;
                  }
               }
            }

            this.H = -1;
            this.x = 0;
            var3 = this;
         }

         var3.T = null;
      }

      public VertexConsumer addVertex(float var1, float var2, float var3) {
         int var10000 = gw.v;
         gr.J(var1, var2);
         int var4 = var10000;
         gr.i var6 = this;
         if (var4 == 0) {
            if (!this.O) {
               double[] var5 = this.i.forward(var1, var2);
               this.T.addVertex((float)var5[0], (float)var5[1], var3);
               return this;
            }

            var6 = this;
         }

         if (var4 == 0) {
            if (var6.H == 3) {
               this.D();
               this.H = -1;
               this.x = 0;
            }

            this.H++;
            this.p[this.H] = var1;
            this.g[this.H] = var2;
            this.G[this.H] = var3;
            var6 = this;
         }

         return var6;
      }

      public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
         return this.setColor((var4 & 0xFF) << 24 | (var1 & 0xFF) << 16 | (var2 & 0xFF) << 8 | var3 & 0xFF);
      }

      public VertexConsumer setColor(int var1) {
         int var2 = gw.v;
         gr.i var10000 = this;
         if (var2 == 0) {
            if (!this.O) {
               this.T.setColor(var1);
               return this;
            }

            this.K[this.H] = var1;
            this.x |= 1;
            var10000 = this;
         }

         return var10000;
      }

      public VertexConsumer setUv(float var1, float var2) {
         int var3 = gw.v;
         gr.i var10000 = this;
         if (var3 == 0) {
            if (!this.O) {
               this.T.setUv(var1, var2);
               return this;
            }

            this.m[this.H] = var1;
            this.J[this.H] = var2;
            this.x |= 2;
            var10000 = this;
         }

         return var10000;
      }

      public VertexConsumer setUv1(int var1, int var2) {
         int var3 = gw.v;
         gr.i var10000 = this;
         if (var3 == 0) {
            if (!this.O) {
               this.T.setUv1(var1, var2);
               return this;
            }

            this.Z[this.H] = var1;
            this.E[this.H] = var2;
            this.x |= 4;
            var10000 = this;
         }

         return var10000;
      }

      public VertexConsumer setUv3(float var1, float var2) {
         int var3 = gw.v;
         gr.i var10000 = this;
         if (var3 == 0) {
            if (!this.O) {
               this.T.setUv3(var1, var2);
            }

            var10000 = this;
         }

         return var10000;
      }

      public VertexConsumer setUv2(int var1, int var2) {
         int var3 = gw.v;
         gr.i var10000 = this;
         if (var3 == 0) {
            if (!this.O) {
               this.T.setUv2(var1, var2);
               return this;
            }

            this.q[this.H] = var1;
            this.l[this.H] = var2;
            this.x |= 8;
            var10000 = this;
         }

         return var10000;
      }

      public VertexConsumer setNormal(float var1, float var2, float var3) {
         int var4 = gw.v;
         gr.i var10000 = this;
         if (var4 == 0) {
            if (!this.O) {
               this.T.setNormal(var1, var2, var3);
               return this;
            }

            this.S = var1;
            this.U = var2;
            this.B = var3;
            this.x |= 16;
            var10000 = this;
         }

         return var10000;
      }

      public VertexConsumer setLineWidth(float var1) {
         int var2 = gw.v;
         gr.i var10000 = this;
         if (var2 == 0) {
            if (!this.O) {
               this.T.setLineWidth(var1);
               return this;
            }

            this.y = var1;
            this.x |= 32;
            var10000 = this;
         }

         return var10000;
      }

      private void X(int var1) {
      int var5 = 0;
      int var7 = 0;
         int var2;
         gr.i var6;
         label72: {
            label73: {
               double[] var3 = this.i.forward(this.p[var1], this.g[var1]);
               int var10000 = gw.v;
               this.T.addVertex((float)var3[0], (float)var3[1], this.G[var1]);
               var2 = var10000;
               int var4 = this.x;
               if (var2 == 0) {
                  if ((this.x & 1) != 0) {
                     this.T.setColor(this.K[var1]);
                  }

                  var5 = this.x;
                  if (var2 != 0) {
                     break label73;
                  }

                  var4 = this.x & 2;
               }

               if (var4 != 0) {
                  this.T.setUv(this.m[var1], this.J[var1]);
               }

               var6 = this;
               if (var2 != 0) {
                  break label72;
               }

               var5 = this.x & 4;
            }

            if (var5 != 0) {
               this.T.setUv1(this.Z[var1], this.E[var1]);
            }

            var6 = this;
         }

         if (var2 == 0) {
            if ((var6.x & 8) != 0) {
               this.T.setUv2(this.q[var1], this.l[var1]);
            }

            var6 = this;
         }

         label76: {
            var7 = var6.x;
            byte var10001 = 16;
            if (var2 == 0) {
               if ((var6.x & 16) != 0) {
                  this.T.setNormal(this.S, this.U, this.B);
               }

               var7 = this.x;
               if (var2 != 0) {
                  break label76;
               }

               var10001 = 32;
            }

            if ((var7 & var10001) != 0) {
               this.T.setLineWidth(this.y);
            }

            if (var2 != 0) {
               return;
            }

            var7 = (this.A ? 1 : 0);
         }

         if (var7 != 0) {
            this.T.setUv1(this.o, this.I);
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      private void D() {
      float var26 = 0;
      float var25 = 0;
      int var29 = 0;
      int var30 = 0;
         int var1 = gw.v;
         gr.i var10000 = this;
         if (var1 == 0) {
            if (this.A) {
               this.o = Math.clamp(Math.round((Math.abs(this.m[0]) - this.G[0]) * 64.0F), 0, 32767);
               this.I = Math.clamp(Math.round((Math.abs(this.J[0]) - this.G[0]) * 64.0F), 0, 32767);
            }

            var10000 = this;
         }

         byte var23 = (byte)(com.larpclient.DecompiledValues.byteValue(var10000.N));
         if (var1 == 0) {
            if (var10000.N == false) {
               float var3;
               float var4;
               float var5;
               float var16;
               label299: {
                  var16 = 0.0F;
                  var3 = 1.0F;
                  var4 = 0.0F;
                  var5 = 1.0F;
                  var10000 = this;
                  if (var1 == 0) {
                     if (this.a == null) {
                        break label299;
                     }

                     var10000 = this;
                  }

                  float[] var6;
                  float[] var7;
                  label269: {
                     label300: {
                        float var33;
                        label267: {
                           label266: {
                              var25 = var10000.p;
                              byte var10001 = 0;
                              if (var1 == 0) {
                                 label263: {
                                    if (var10000.p[0] == this.p[1]) {
                                       var26 = this.p[3];
                                       if (var1 != 0) {
                                          break label266;
                                       }

                                       if (var26 == this.p[2]) {
                                          var25 = this.g;
                                          if (var1 != 0) {
                                             break label263;
                                          }

                                          if (this.g[0] == this.g[3]) {
                                             var26 = this.g[1];
                                             var33 = this.g[2];
                                             if (var1 != 0) {
                                                break label267;
                                             }

                                             if (var26 == var33) {
                                                var6 = N(this.p[0], this.p[3], this.a.left(), this.a.right());
                                                var7 = N(this.g[0], this.g[1], this.a.top(), this.a.bottom());
                                                if (var1 == 0) {
                                                   break label269;
                                                }
                                             }
                                          }
                                       }
                                    }

                                    var25 = this.g;
                                 }

                                 if (var1 != 0) {
                                    break label300;
                                 }

                                 var10001 = 0;
                              }

                              var26 = var25[var10001];
                           }

                           var33 = this.g[1];
                        }

                        if (var26 == var33) {
                           var25 = this.g;
                           if (var1 != 0) {
                              break label300;
                           }

                           if (this.g[3] == this.g[2]) {
                              var25 = this.p;
                              if (var1 != 0) {
                                 break label300;
                              }

                              if (this.p[0] == this.p[3]) {
                                 var25 = this.p;
                                 if (var1 != 0) {
                                    break label300;
                                 }

                                 if (this.p[1] == this.p[2]) {
                                    var6 = N(this.g[0], this.g[3], this.a.top(), this.a.bottom());
                                    var7 = N(this.p[0], this.p[1], this.a.left(), this.a.right());
                                    if (var1 == 0) {
                                       break label269;
                                    }
                                 }
                              }
                           }
                        }

                        var25 = new float[]{0.0F, 1.0F};
                     }

                     var7 = var25;
                     var6 = var25;
                  }

                  float[] var27 = var6;
                  if (var1 == 0) {
                     if (var6 == null) {
                        return;
                     }

                     var27 = var7;
                  }

                  if (var1 == 0) {
                     if (var27 == null) {
                        return;
                     }

                     var16 = var6[0];
                     var3 = var6[1];
                     var4 = var7[0];
                     var27 = var7;
                  }

                  var5 = var27[1];
               }

               label215: {
                  label302: {
                     float var28 = var16;
                     if (var1 == 0) {
                        if (var16 != 0.0F) {
                           break label302;
                        }

                        var28 = var3;
                     }

                     float var34 = 1.0F;
                     if (var1 == 0) {
                        if (var28 != 1.0F) {
                           break label302;
                        }

                        var28 = var4;
                        var34 = 0.0F;
                     }

                     if (var1 == 0) {
                        if (var28 != var34) {
                           break label302;
                        }

                        var28 = var5;
                        var34 = 1.0F;
                     }

                     float var38;
                     var29 = (var38 = var28 - var34) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
                     if (var1 != 0) {
                        break label215;
                     }

                     if (var29 == 0) {
                        var29 = 1;
                        break label215;
                     }
                  }

                  var29 = 0;
               }

               int var17 = var29;
               float var18 = 0.0F;
               int var8 = 0;

               label303: {
                  while (true) {
                     if (var8 < 4) {
                        if (var1 != 0) {
                           break;
                        }

                        int var9 = var8 + 1 & 3;
                        var18 = Math.max(var18, (float)Math.hypot(this.p[var9] - this.p[var8], this.g[var9] - this.g[var8]));
                        var8++;
                        if (var1 == 0) {
                           continue;
                        }
                     }

                     var18 *= Math.max(var3 - var16, var5 - var4);
                     var30 = (int)Math.ceil(var18 / 12.0F);
                     if (var1 != 0) {
                        break label303;
                     }

                     var8 = Math.clamp(var30, 1, 24);
                     break;
                  }

                  if (var8 == 1) {
                     var30 = var17;
                     if (var1 != 0) {
                        break label303;
                     }

                     if (var17 != 0) {
                        int var20 = 0;

                        while (true) {
                           if (var20 < 4) {
                              if (var1 == 0) {
                                 if (!this.i.front(this.p[var20], this.g[var20])) {
                                    return;
                                 }

                                 var20++;
                                 if (var1 == 0) {
                                    continue;
                                 }

                                 var20 = 0;
                              } else {
                                 this.X(var20);
                                 var20++;
                                 if (var1 != 0) {
                                    return;
                                 }
                              }
                           } else {
                              var20 = 0;
                           }

                           while (var20 < 4) {
                              this.X(var20);
                              var20++;
                              if (var1 != 0) {
                                 return;
                              }
                           }

                           return;
                        }
                     }
                  }

                  var30 = 0;
               }

               int var22 = var30;

               while (var22 < var8) {
                  float var10 = var16 + (var3 - var16) * var22 / var8;
                  float var31 = var16;
                  float var35 = (var3 - var16) * (var22 + 1);
                  int var10002 = var8;

                  label173:
                  while (true) {
                     float var11 = var31 + var35 / var10002;
                     int var12 = 0;

                     while (var12 < var8) {
                        var31 = var4;
                        var35 = var5 - var4;
                        var10002 = var12;
                        if (var1 != 0) {
                           continue label173;
                        }

                        float var13 = var4 + var35 * var12 / var8;
                        float var14 = var4 + (var5 - var4) * (var12 + 1) / var8;
                        if (var1 == 0) {
                           label156:
                           if (this.K(var10, var13)) {
                              var10000 = this;
                              if (var1 == 0) {
                                 if (!this.K(var10, var14)) {
                                    break label156;
                                 }

                                 var10000 = this;
                              }

                              label312: {
                                 var35 = var11;
                                 float var37 = var14;
                                 if (var1 == 0) {
                                    if (!var10000.K(var11, var14)) {
                                       break label156;
                                    }

                                    var10000 = this;
                                    var35 = var11;
                                    if (var1 != 0) {
                                       break label312;
                                    }

                                    var37 = var13;
                                 }

                                 if (!var10000.K(var35, var37)) {
                                    break label156;
                                 }

                                 this.b(var10, var13);
                                 this.b(var10, var14);
                                 this.b(var11, var14);
                                 var10000 = this;
                                 var35 = var11;
                              }

                              var10000.b(var35, var13);
                           }

                           var12++;
                        }

                        if (var1 != 0) {
                           break;
                        }
                     }

                     var22++;
                     if (var1 != 0) {
                        return;
                     }
                     break;
                  }
               }

               return;
            }

            var23 = 0;
         }

         int var2 = var23;

         while (true) {
            if (var2 < 4) {
               if (var1 == 0) {
                  if (!this.i.front(this.p[var2], this.g[var2])) {
                     return;
                  }

                  var2++;
                  if (var1 == 0) {
                     continue;
                  }

                  var2 = 0;
               } else {
                  this.X(var2);
                  var2++;
                  if (var1 != 0) {
                     return;
                  }
               }
            } else {
               var2 = 0;
            }

            while (var2 < 4) {
               this.X(var2);
               var2++;
               if (var1 != 0) {
                  return;
               }
            }

            return;
         }
      }

      private static float[] N(float var0, float var1, int var2, int var3) {
         int var4 = gw.v;
         float var10000 = var0;
         if (var4 == 0) {
            if (var0 == var1) {
               var10000 = var0;
               int var10001 = var2;
               if (var4 == 0) {
                  if (!(var0 >= var2)) {
                     return null;
                  }

                  var10000 = var0;
                  var10001 = var3;
               }

               float var14;
               int var12 = (var14 = var10000 - var10001) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
               if (var4 == 0) {
                  if (var12 > 0) {
                     return null;
                  }

                  var12 = 2;
               }

               float[] var13 = new float[var12];
               var13[0] = 0.0F;
               var13[1] = 1.0F;
               return var13;
            }

            var10000 = (var2 - var0) / (var1 - var0);
         }

         float var5 = var10000;
         float var6 = (var3 - var0) / (var1 - var0);
         float var7 = Math.max(0.0F, Math.min(var5, var6));
         float var8 = Math.min(1.0F, Math.max(var5, var6));
         float var15;
         int var9 = (var15 = var8 - var7) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
         if (var4 == 0) {
            if (var9 <= 0) {
               return null;
            }

            var9 = 2;
         }

         float[] var10 = new float[var9];
         var10[0] = var7;
         var10[1] = var8;
         return var10;
      }

      private boolean K(float var1, float var2) {
         float var3 = (1.0F - var1) * (1.0F - var2);
         float var4 = (1.0F - var1) * var2;
         float var5 = var1 * var2;
         float var6 = var1 * (1.0F - var2);
         return this.i.front(R(this.p, var3, var4, var5, var6), R(this.g, var3, var4, var5, var6));
      }

      private void b(float var1, float var2) {
      i var11 = null;
      i var13 = null;
         float var4 = (1.0F - var1) * (1.0F - var2);
         float var5 = (1.0F - var1) * var2;
         int var10000 = gw.v;
         float var6 = var1 * var2;
         float var7 = var1 * (1.0F - var2);
         double[] var8 = this.i.forward(R(this.p, var4, var5, var6, var7), R(this.g, var4, var5, var6, var7));
         int var3 = var10000;
         this.T.addVertex((float)var8[0], (float)var8[1], R(this.G, var4, var5, var6, var7));
         gr.i var9 = this;
         if (var3 == 0) {
            if ((this.x & 1) != 0) {
               this.T.setColor(this.R(var4, var5, var6, var7));
            }

            var9 = this;
         }

         var10000 = var9.x;
         byte var10001 = 2;
         if (var3 == 0) {
            if ((var9.x & 2) != 0) {
               this.T.setUv(R(this.m, var4, var5, var6, var7), R(this.J, var4, var5, var6, var7));
            }

            var10000 = this.x;
            var10001 = 4;
         }

         label68: {
            if (var3 == 0) {
               if ((var10000 & var10001) != 0) {
                  this.T.setUv1(Math.round(u(this.Z, var4, var5, var6, var7)), Math.round(u(this.E, var4, var5, var6, var7)));
               }

               var11 = this;
               if (var3 != 0) {
                  break label68;
               }

               var10000 = this.x;
               var10001 = 8;
            }

            if ((var10000 & var10001) != 0) {
               this.T.setUv2(Math.round(u(this.q, var4, var5, var6, var7)), Math.round(u(this.l, var4, var5, var6, var7)));
            }

            var11 = this;
         }

         label70: {
            var10000 = var11.x;
            var10001 = 16;
            if (var3 == 0) {
               if ((var11.x & 16) != 0) {
                  this.T.setNormal(this.S, this.U, this.B);
               }

               var13 = this;
               if (var3 != 0) {
                  break label70;
               }

               var10000 = this.x;
               var10001 = 32;
            }

            if ((var10000 & var10001) != 0) {
               this.T.setLineWidth(this.y);
            }

            var13 = this;
         }

         if (var3 == 0 && var13.A) {
            this.T.setUv1(this.o, this.I);
         }
      }

      private static float R(float[] var0, float var1, float var2, float var3, float var4) {
         return var0[0] * var1 + var0[1] * var2 + var0[2] * var3 + var0[3] * var4;
      }

      private static float u(int[] var0, float var1, float var2, float var3, float var4) {
         return var0[0] * var1 + var0[1] * var2 + var0[2] * var3 + var0[3] * var4;
      }

      private int R(float var1, float var2, float var3, float var4) {
         int var6 = 0;
         int var5 = gw.v;
         byte var7 = 0;

         int var10000;
         while (true) {
            if (var7 < 32) {
               float var8 = (this.K[0] >>> var7 & 0xFF) * var1
                  + (this.K[1] >>> var7 & 0xFF) * var2
                  + (this.K[2] >>> var7 & 0xFF) * var3
                  + (this.K[3] >>> var7 & 0xFF) * var4;
               var10000 = var6;
               if (var5 != 0) {
                  break;
               }

               var6 |= Math.clamp(Math.round(var8), 0, 255) << var7;
               var7 += 8;
               if (var5 == 0) {
                  continue;
               }
            }

            var10000 = var6;
            break;
         }

         return var10000;
      }
   }

   public static final class j implements gr.k {
      public static final double w = 0.02;
      private final double Q;
      private final double X;
      private final double q;
      private final double W;
      private final double U;
      private final double x;
      private final double Y;
      private final double N;
      private final double I;
      private final double k;
      private final double z;
      private final double P;
      private final double K;
      private final double M;
      private final double p;
      private final double s;
      private final double c;
      private final double h;

      public j(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17) {
         this.Q = var1;
         this.X = var3;
         this.q = var5;
         this.W = var7;
         this.U = var9;
         this.x = var11;
         this.Y = var13;
         this.N = var15;
         this.I = var17;
         this.k = var9 * var17 - var11 * var15;
         this.z = var5 * var15 - var3 * var17;
         this.P = var3 * var11 - var5 * var9;
         this.K = var11 * var13 - var7 * var17;
         this.M = var1 * var17 - var5 * var13;
         this.p = var5 * var7 - var1 * var11;
         this.s = var7 * var15 - var9 * var13;
         this.c = var3 * var13 - var1 * var15;
         this.h = var1 * var9 - var3 * var7;
      }

      public double z(double var1, double var3) {
         return this.Y * var1 + this.N * var3 + this.I;
      }

      @Override
      public boolean front(double var1, double var3) {
         int var5 = gw.v;
         double var6;
         int var10000 = (var6 = this.z(var1, var3) - 0.02) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
         if (var5 == 0) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      @Override
      public boolean clipsFlat() {
         return true;
      }

      @Override
      public double[] forward(double var1, double var3) {
         double var5 = Math.max(0.02, this.z(var1, var3));
         return new double[]{(this.Q * var1 + this.X * var3 + this.q) / var5, (this.W * var1 + this.U * var3 + this.x) / var5};
      }

      @Override
      public double[] inverse(double var1, double var3) {
      int var16 = 0;
         double var6 = this.k * var1 + this.z * var3 + this.P;
         double var8 = this.K * var1 + this.M * var3 + this.p;
         double var10 = this.s * var1 + this.c * var3 + this.h;
         int var5 = gw.v;
         double var10000 = var10;
         if (var5 == 0) {
            if (Math.abs(var10) < 1.0E-12) {
               return new double[]{-10000.0, -10000.0};
            }

            var10000 = var6 / var10;
         }

         double var12 = var10000;
         double var14 = var8 / var10;
         var16 = (Double.isFinite(var12) ? 1 : 0);
         label31:
         if (var5 == 0) {
            if (var16 != 0) {
               var16 = (Double.isFinite(var14) ? 1 : 0);
               if (var5 != 0) {
                  break label31;
               }

               if (var16 != 0) {
                  var16 = (this.front(var12, var14) ? 1 : 0);
                  if (var5 != 0) {
                     break label31;
                  }

                  if (var16 != 0) {
                     return new double[]{var12, var14};
                  }
               }
            }

            var16 = 2;
         }

         double[] var17 = new double[var16];
         var17[0] = -10000.0;
         var17[1] = -10000.0;
         return var17;
      }

      @Override
      public double[] bounds(double var1, double var3, double var5, double var7) {
         double[][] var10 = new double[][]{{var1, var3}, {var1, var7}, {var5, var7}, {var5, var3}};
         double var11 = Double.POSITIVE_INFINITY;
         double var13 = var11;
         double var15 = Double.NEGATIVE_INFINITY;
         double var17 = var15;
         byte var19 = 0;
         int var9 = gw.v;
         int var20 = 0;

         int var32;
         label54: {
            while (true) {
               if (var20 < 4) {
                  if (var9 != 0) {
                     break;
                  }

                  double[] var21 = var10[var20];
                  double[] var22 = var10[var20 + 1 & 3];
                  double var23 = this.z(var21[0], var21[1]) - 0.02;
                  double var25 = this.z(var22[0], var22[1]) - 0.02;
                  double var10000 = var23;
                  double var10001 = 0.0;
                  if (var9 == 0) {
                     if (var23 >= 0.0) {
                        double[] var27 = this.forward(var21[0], var21[1]);
                        var19 = 1;
                        var11 = Math.min(var11, var27[0]);
                        var13 = Math.min(var13, var27[1]);
                        var15 = Math.max(var15, var27[0]);
                        var17 = Math.max(var17, var27[1]);
                     }

                     var10000 = var23;
                     var10001 = 0.0;
                  }

                  double var35;
                  var32 = (var35 = var10000 - var10001) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
                  if (var9 == 0) {
                     var32 = var32 >= 0 ? 1 : 0;
                  }

                  double var36;
                  int var34 = (var36 = var25 - 0.0) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
                  if (var9 == 0) {
                     var34 = var34 >= 0 ? 1 : 0;
                  }

                  if (var32 != var34) {
                     double var30 = var23 / (var23 - var25);
                     double[] var29 = this.forward(var21[0] + (var22[0] - var21[0]) * var30, var21[1] + (var22[1] - var21[1]) * var30);
                     var19 = 1;
                     var11 = Math.min(var11, var29[0]);
                     var13 = Math.min(var13, var29[1]);
                     var15 = Math.max(var15, var29[0]);
                     var17 = Math.max(var17, var29[1]);
                  }

                  var20++;
                  if (var9 == 0) {
                     continue;
                  }
               }

               var32 = var19;
               if (var9 != 0) {
                  break label54;
               }

               if (var19 != 0) {
                  return new double[]{var11, var13, var15, var17};
               }
               break;
            }

            var32 = 4;
         }

         double[] var33 = new double[var32];
         var33[0] = -10000.0;
         var33[1] = -10000.0;
         var33[2] = -10000.0;
         var33[3] = -10000.0;
         return var33;
      }
   }

   public interface k {
      double[] forward(double var1, double var3);

      double[] inverse(double var1, double var3);

      double[] bounds(double var1, double var3, double var5, double var7);

      default boolean front(double var1, double var3) {
         return true;
      }

      default boolean clipsFlat() {
         return false;
      }

      default ScreenRectangle V(ScreenRectangle var1, int var2, int var3) {
         int var4 = gw.v;
         if (var1 == null) {
            return null;
         }

         double[] var5 = this.bounds(var1.left(), var1.top(), var1.right(), var1.bottom());
         int var6 = gr.y(Math.floor(var5[0]), var2);
         int var7 = gr.y(Math.floor(var5[1]), var3);
         int var8 = gr.y(Math.ceil(var5[2]), var2);
         int var9 = gr.y(Math.ceil(var5[3]), var3);
         int var10000 = var8;
         if (var4 == 0) {
            if (var8 <= var6) {
               return gr.B;
            }

            var10000 = var9;
         }

         return var10000 > var7 ? new ScreenRectangle(var6, var7, var8 - var6, var9 - var7) : gr.B;
      }
   }

   public enum o {
      X(),
      M(),
      Q();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record p(double pivotX, double pivotY, double targetX, double targetY, double scale, double sin, double cos, double focal) implements gr.k {
      public static gr.p of(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
         return new gr.p(var0, var2, var4, var6, var8, Math.sin(var10), Math.cos(var10), var12);
      }

      @Override
      public double[] forward(double var1, double var3) {
         double var5 = (var1 - this.pivotX) * this.scale;
         double var7 = (var3 - this.pivotY) * this.scale;
         double var9 = this.focal / Math.max(this.focal * 0.2, this.focal + var5 * this.sin);
         return new double[]{this.targetX + var5 * this.cos * var9, this.targetY + var7 * var9};
      }

      @Override
      public double[] inverse(double var1, double var3) {
         double var6 = var1 - this.targetX;
         double var8 = var3 - this.targetY;
         int var5 = gw.v;
         double var10 = this.focal * this.cos - var6 * this.sin;
         double var10000 = var10;
         if (var5 == 0) {
            if (var10 <= this.focal * 0.001) {
               return new double[]{-10000.0, -10000.0};
            }

            var10000 = var6 * this.focal / var10;
         }

         double var12 = var10000;
         double var14 = this.focal / Math.max(this.focal * 0.2, this.focal + var12 * this.sin);
         return new double[]{this.pivotX + var12 / this.scale, this.pivotY + var8 / var14 / this.scale};
      }

      @Override
      public double[] bounds(double var1, double var3, double var5, double var7) {
         double[] var9 = this.forward(var1, var3);
         double[] var10 = this.forward(var1, var7);
         double[] var11 = this.forward(var5, var7);
         double[] var12 = this.forward(var5, var3);
         return new double[]{
            Math.min(Math.min(var9[0], var10[0]), Math.min(var11[0], var12[0])),
            Math.min(Math.min(var9[1], var10[1]), Math.min(var11[1], var12[1])),
            Math.max(Math.max(var9[0], var10[0]), Math.max(var11[0], var12[0])),
            Math.max(Math.max(var9[1], var10[1]), Math.max(var11[1], var12[1]))
         };
      }
   }

   public interface w {
      void larpWarpBegin(gr.k var1, boolean var2);

      void larpWarpEnd();
   }
}
