package com.larpclient;

import com.larpclient.module.Module;
import java.util.Arrays;
import java.util.Random;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class kc {
   public static final int T = 256;
   public static final int W = 32;
   public static final int B = 12;
   public static final int Q = 1024;
   public static final int a = 4;
   private static final double O = 0.05;
   private final Random H;
   private final b8 n;
   private final h0 f;
   private final kc.r[] E;
   private final kc.u[] I;
   private int C;
   private int r;
   private int s;
   private int x;
   private int k;
   private int D;
   private int g;
   private boolean y;
   private double i;
   private double b;
   private double J;
   private Vec3 G;
   private Vec3 w;
   private kc.p c;
   private boolean P;
   private float h;
   public static boolean p;
   private static  String[] d;
   private static  String[] e;

   public kc() {
      this(new Random());
   }

   public kc(Random var1) {
      boolean var10000 = p;
      super();
      this.n = new b8();
      boolean var2 = var10000;
      this.f = new h0();
      this.E = new kc.r[256];
      this.I = new kc.u[256];
      this.w = Vec3.ZERO;
      this.H = var1;
      this.n.L = 1024;
      this.f.y = 2048;
      this.f.V = 7;
      int var3 = 0;

      while (var3 < this.E.length) {
         this.E[var3] = new kc.r();
         this.I[var3] = new kc.u();
         var3++;
         if (var2) {
            break;
         }
      }
   }

   public void o() {
      kc.r[] var2 = this.E;
      boolean var1 = p;

      for (kc.r var5 : var2) {
         Arrays.fill(var5.y, null);
         var5.B = var5.n = var5.A = null;
         var5.l = null;
         if (var1) {
            break;
         }
      }

      kc.u[] var6 = this.I;
      int var7 = var6.length;
      int var8 = 0;

      while (true) {
         if (var8 < var7) {
            kc.u var9 = var6[var8];
            Arrays.fill(var9.t, null);
            var9.P = 0;
            if (var1) {
               break;
            }

            var8++;
            if (!var1) {
               continue;
            }
         }

         this.n.z();
         this.C = this.r = this.s = this.x = this.k = this.D = 0;
         this.i = this.b = this.J = 0.0;
         this.G = null;
         this.c = null;
         this.P = this.y = false;
         this.g = 0;
         break;
      }

      if (Module.Z) {
         p = !var1;
      }
   }

   public void x(Vec3 var1, kc.p var2, boolean var3, ha.s var4) {
      this.L(var1, var2, var3, var4, null);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void L(Vec3 var1, kc.p var2, boolean var3, ha.s var4, kc.b var5) {
      com.larpclient.kc.r[] var24 = null;
      double var32 = 0;
      int var34 = 0;
      int var25 = 0;
      kc.r var31 = null;
      kc.p var33 = null;
      byte var38 = 0;
      boolean var6;
      kc var10000;
      var6 = p;
      var10000 = this;
      label357:
      if (!var6) {
         label355:
         if (this.c != null) {
            var10000 = this;
            if (!var6) {
               if (this.c.style == var2.style) {
                  var10000 = this;
                  if (var6) {
                     break label357;
                  }

                  if (!(this.G.distanceToSqr(var1) > 4096.0)) {
                     break label355;
                  }
               }

               var10000 = this;
            }

            var10000.o();
         }

         var10000 = this;
      }

      label344: {
         label360: {
            label342: {
               int var7;
               label383: {
                  label340:
                  if (!var6) {
                     label338:
                     if (var10000.c != null) {
                        double var44;
                        int var23 = (var44 = this.c.speed - var2.speed) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                        if (!var6) {
                           if (var23 == 0) {
                              var10000 = this;
                              if (var6) {
                                 break label340;
                              }

                              if (this.c.impacts == var2.impacts) {
                                 break label338;
                              }

                              var7 = 0;
                           } else {
                              var7 = 0;
                           }
                        } else {
                           var7 = var23;
                        }

                        while (var7 < this.C) {
                           this.E[var7].l = null;
                           var24 = this.E;
                           if (var6) {
                              break label383;
                           }

                           this.E[var7].o = 0.0;
                           var7++;
                           if (var6) {
                              Module.Z = !Module.Z;
                              break;
                           }
                        }
                     }

                     this.G = var1;
                     this.c = var2;
                     this.x = this.g = 0;
                     this.J = this.b;
                     var10000 = this;
                  }

                  byte var10002 = (byte)(var3 ? 1 : 0);
                  if (!var6) {
                     var10002 = (byte)(var3 != false ? 1 : 0);
                  }

                  var10000.b = var10000.b + Math.clamp(var10002 - this.b, -0.075, 0.075);
                  this.n.t(var2.speed);
                  var25 = (((var2.impacts ? 1 : 0) != 0) ? 1 : 0);
                  label265:
                  if (!var6) {
                     if (var2.impacts && var4 != null) {
                        double var45;
                        var25 = (var45 = var2.speed - 0.0) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                        if (var6) {
                           break label265;
                        }

                        if (var25 > 0) {
                           var7 = 0;

                           while (var7++ < this.C) {
                              var25 = this.x;
                              if (var6 || var6) {
                                 break label265;
                              }

                              if (this.x >= 4) {
                                 break;
                              }

                              var25 = this.C;
                              if (var6) {
                                 break label265;
                              }

                              if (this.C <= 0) {
                                 break;
                              }

                              var10000 = this;
                              if (!var6) {
                                 if (this.s >= this.C) {
                                    this.s = 0;
                                 }

                                 var10000 = this;
                              }

                              kc.r var8 = var10000.E[this.s++];
                              kc.r var28 = var8;
                              if (!var6) {
                                 if (!var8.h) {
                                    continue;
                                 }

                                 var28 = var8;
                              }

                              if (!var6) {
                                 if (var28.l != null) {
                                    continue;
                                 }

                                 var28 = var8;
                              }

                              if (!var6) {
                                 if (var28.o > var8.j + 0.15) {
                                    continue;
                                 }

                                 var28 = var8;
                              }

                              label289: {
                                 double var9 = var28.A.length() * var2.speed;
                                 double var11 = Math.min(var8.G, var8.j + 7.5 / Math.max(0.01, var9));
                                 Vec3 var13 = var8.B;
                                 Vec3 var14 = var8.B.add(var8.A.scale((var11 - var8.j) * var2.speed));
                                 this.x++;
                                 var8.l = var4.g(var13, var14);
                                 kc.r var29 = var8;
                                 double var10001 = var11;
                                 if (!var6) {
                                    var8.o = var11;
                                    if (var8.l == null) {
                                       break label289;
                                    }

                                    var29 = var8;
                                    var10001 = var8.j + var13.distanceTo(var8.l.point()) / var9;
                                 }

                                 var29.Y = var10001;
                              }

                              if (var6) {
                                 break;
                              }
                           }
                        }
                     }

                     var25 = 0;
                  }

                  var7 = var25;
                  if (var7 >= this.C) {
                     break label342;
                  }

                  if (var6) {
                     var33 = var2;
                     break label360;
                  }

                  var24 = this.E;
               }

               while (true) {
                  label367: {
                     kc.r var17;
                     label257: {
                        var17 = var24[var7];
                        kc.r var30 = var17;
                        if (!var6) {
                           var17.n = var17.B;
                           var17.j += 0.05;
                           var17.B = var17.B.add(var17.A.scale(0.05 * var2.speed));
                           if (var17.l == null) {
                              break label257;
                           }

                           var30 = var17;
                        }

                        if (var30.j >= var17.Y) {
                           this.J(var17.l, var17.O);
                           this.V(var7);
                           if (!var6) {
                              break label367;
                           }
                        }
                     }

                     label251: {
                        label250: {
                           label368: {
                              double var42;
                              label369: {
                                 label247: {
                                    if (var2.style == kc.o.r) {
                                       var31 = var17;
                                       if (var6) {
                                          break label247;
                                       }

                                       if (!var17.i) {
                                          var32 = var17.j;
                                          var42 = var17.G * 0.62;
                                          if (var6) {
                                             break label369;
                                          }

                                          if (var17.j >= var42) {
                                             var17.i = true;
                                             var32 = var17.Z;
                                             var42 = 0.65;
                                             if (var6) {
                                                break label369;
                                             }

                                             if (var17.Z > 0.65) {
                                                this.q(var17);
                                                var17.G = Math.min(var17.G, var17.j + 0.28);
                                             }
                                          }
                                       }
                                    }

                                    var31 = var17;
                                 }

                                 if (var6) {
                                    break label368;
                                 }

                                 var32 = var31.j;
                                 var42 = var17.G;
                              }

                              if (var32 >= var42) {
                                 break label250;
                              }

                              var31 = var17;
                           }

                           if (!(var31.B.distanceToSqr(this.G) > Math.pow(var2.distance * 1.3, 2.0))) {
                              break label251;
                           }
                        }

                        this.V(var7);
                        if (!var6) {
                           break label367;
                        }
                     }

                     if (var2.style == kc.o.r) {
                        System.arraycopy(var17.y, 0, var17.y, 1, 11);
                        var17.y[0] = var17.n;
                        var17.x = Math.min(12, var17.x + 1);
                     }

                     var7++;
                     if (var6) {
                        break;
                     }
                  }

                  if (var7 >= this.C) {
                     break;
                  }

                  if (var6) {
                     var33 = var2;
                     break label360;
                  }

                  var24 = this.E;
               }
            }

            var33 = var2;
            if (!var6) {
               if (var2.style == kc.o.r) {
                  var34 = Math.min(32, Math.max(1, var2.maximum * 32 / 256));
                  break label344;
               }

               var33 = var2;
            }
         }

         var34 = Math.min(var33.maximum, 256);
      }

      int var16 = var34;

      label370: {
         double var18 = var2.density * switch (var2.style) {
            case r -> 2.5;
            case L -> 42.0;
            case I -> 62.0;
            case O -> 48.0;
         };
         this.i = Math.min(8.0, this.i + var18 * 0.05 * this.b);
         int var10 = (int)this.i;
         this.i -= var10;
         int var19 = Math.min(928, Math.max(32, var2.maximum * 3));
         kc.o var36 = var2.style;
         if (!var6) {
            if (var2.style == kc.o.L) {
               int var12 = 0;

               while (var12 < var10) {
                  var10000 = this;
                  if (!var6) {
                     if (this.n.X() >= var19) {
                        break;
                     }

                     var10000 = this;
                  }

                  var10000.G();
                  var12++;
                  if (var6) {
                     break;
                  }
               }

               if (!var6) {
                  break label370;
               }
            }

            var36 = var2.style;
         }

         if (var36 == kc.o.O) {
            var38 = (byte)((byte)(this.y ? 1 : 0) ? 1 : 0);
            label184:
            if (!var6) {
               if (!this.y) {
                  double var46;
                  var38 = (byte)((var46 = this.b - 1.0) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1));
                  if (var6) {
                     break label184;
                  }

                  if (var38 >= 0) {
                     this.y = true;
                     var10 += (int)Math.min(var19 * 0.6, var18 * 3.0);
                  }
               }

               var38 = 0;
            }

            int var20 = var38;

            while (var20 < var10) {
               var10000 = this;
               if (!var6) {
                  if (this.n.X() >= var19) {
                     break;
                  }

                  var10000 = this;
               }

               var10000.t(var5);
               var20++;
               if (var6) {
                  break;
               }
            }

            if (!var6) {
               break label370;
            }
         }

         int var21 = 0;

         while (var21 < var10) {
            var10000 = this;
            if (!var6) {
               if (this.C >= var16) {
                  break;
               }

               var10000 = this;
            }

            var10000.e();
            var21++;
            if (var6) {
               break;
            }
         }
      }

      String var41 = "Celestial active flights";
      if (!var6) {
         q2.U(var41, this.C);
         q2.U("Celestial sprites", this.n.X());
         q2.U("Celestial terrain queries", this.x);
         if (var2.style != kc.o.O) {
            return;
         }

         var41 = "Celestial roofed snow columns";
      }

      q2.U(var41, this.g);
   }

   private void V(int var1) {
      kc.r var2 = this.E[var1];
      this.E[var1] = this.E[--this.C];
      this.E[this.C] = var2;
      var2.l = null;
      Arrays.fill(var2.y, null);
      var2.x = 0;
   }

   private void e() {
      double var14 = 0;
      double var16 = 0;
      boolean var1;
      kc.r var2;
      boolean var3;
      int var12;
      label95: {
         label99: {
            boolean var10000 = p;
            var2 = this.E[this.C++];
            var1 = var10000;
            var3 = this.c.style == kc.o.r;
            kc var10001 = this;
            if (!var1) {
               if (!this.c.impacts) {
                  break label99;
               }

               var10001 = this;
            }

            double var19;
            var12 = (var19 = var10001.H.nextDouble() - (var3 ? 0.23 : 0.16)) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
            if (var1) {
               break label95;
            }

            if (var12 < 0) {
               var12 = 1;
               break label95;
            }
         }

         var12 = 0;
      }

      var2.h = (var12 != 0);
      double var13 = this.H.nextDouble();
      double var10002 = 0.5;
      if (!var1) {
         var13 -= 0.5;
         var10002 = var3 ? 0.17 : 0.08;
      }

      Vec3 var8;
      double var9;
      label80: {
         double var4 = 0.65 + var13 * var10002;
         double var6 = this.c.wind;
         var2.A = var3
            ? new Vec3(
                  Math.cos(var4) * (18.0 + this.H.nextDouble() * 7.0), -8.0 - this.H.nextDouble() * 4.0, Math.sin(var4) * (18.0 + this.H.nextDouble() * 7.0)
               )
               .add(var6, 0.0, var6 * 0.4)
            : new Vec3(var6 * 0.75, -10.0 - this.H.nextDouble() * 5.0, var6 * 0.3);
         var8 = this.G;
         if (!var1) {
            if (var3) {
               label75: {
                  var14 = -var2.A.x;
                  var10002 = 0.65;
                  if (!var1) {
                     var14 *= 0.65;
                     if (var2.h) {
                        var10002 = 8.0;
                        break label75;
                     }

                     var10002 = 32.0;
                  }

                  var10002 = Math.min(var10002, this.c.radius * 0.7);
               }

               var8 = this.G.add(var14, var10002, -var2.A.z * 0.65);
               var9 = var2.h ? 8.0 : 18.0;
               if (!var1) {
                  break label80;
               }
            }

            var8 = this.G.add(0.0, 9.0, 0.0);
         }

         var9 = 16.0;
      }

      kc.r var11;
      label63: {
         var2.B = var2.n = hs.T(var8, var2.h ? Math.min(12.0, this.c.radius) : this.c.radius, var9, this.H);
         var11 = var2;
         double var15 = 0.0;
         if (!var1) {
            var2.j = 0.0;
            var11 = var2;
            if (var3) {
               var16 = 1.6 + this.H.nextDouble() * 1.8;
               break label63;
            }

            var15 = 2.3;
         }

         var16 = var15 + this.H.nextDouble() * 1.3;
      }

      var11.G = var16;
      var2.O = this.c.size * (var3 ? 0.055 : 0.014) * (0.65 + this.H.nextDouble() * 0.7);
      var2.Z = this.H.nextDouble();
      var2.i = false;
      var2.l = null;
      var2.o = 0.0;
      var2.Y = Double.POSITIVE_INFINITY;
      var2.x = 0;
   }

   private void n() {
      this.f.s = 1;
      this.f.O = this.c.primary;
      this.f.M = gb.b(this.c.secondary, 0.55);
      this.f.P = this.c.bloom;
      this.f.h = this.c.distance;
      this.f.J = this.f.b = this.f.c = this.f.z = this.f.i = 0.0;
      this.f.I = this.f.t = this.f.X = this.f.x = this.f.A = 0.0;
      this.f.E = this.f.l = 0.0;
      this.f.K = m.i.n;
      this.f.Z = m.d.t;
      this.f.F = b8.y.e;
   }

   private void G() {
      int var10000 = (p ? 1 : 0);
      this.n();
      boolean var1 = (var10000 != 0);
      this.f.F = this.H.nextDouble() < 0.2 ? b8.y.Y : b8.y.e;
      this.f.S = 3.0;
      this.f.W = 6.0;
      this.f.f = this.c.size * 0.022;
      this.f.R = this.c.size * 0.07;
      this.f.J = this.c.wind * 0.12;
      this.f.c = this.c.wind * 0.05;
      this.f.E = 0.35 + this.H.nextDouble() * 0.5;
      this.f.l = 0.4 + this.H.nextDouble();
      this.f.U = 4.0 + this.H.nextDouble() * 4.0;
      this.f.O = gb.b(gb.o(this.c.primary, this.c.secondary, this.H.nextDouble()), 0.4 + this.H.nextDouble() * 0.5);
      double var4;
      var10000 = (var4 = this.H.nextDouble() - 0.22) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
      if (!var1) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      int var2 = var10000;
      this.n.s(hs.T(this.G, var2 != 0 ? Math.min(3.0, this.c.radius * 0.16) : this.c.radius, var2 != 0 ? 4.0 : Math.min(20.0, this.c.radius), this.H), this.f);
   }

   private void t(kc.b var1) {
      double var32 = 0;
      net.minecraft.world.phys.Vec3 var33 = null;
      double var38 = 0;
      double var34 = 0;
      kc var36 = null;
      int var10000 = (p ? 1 : 0);
      this.n();
      boolean var2 = (var10000 != 0);
      double var3 = this.H.nextDouble();
      double var44;
      var10000 = (var44 = var3 - 0.06) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
      if (!var2) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      int var5 = var10000;
      double var45;
      var10000 = (var45 = var3 - 0.32) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
      if (!var2) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      int var6;
      label151: {
         var6 = var10000;
         var10000 = var5;
         if (!var2) {
            if (var5 != 0) {
               var32 = Math.min(4.0, this.c.radius * 0.2);
               break label151;
            }

            var10000 = var6;
         }

         var32 = var10000 != 0 ? Math.min(9.0, this.c.radius * 0.4) : this.c.radius;
      }

      double var7;
      double var41;
      label145: {
         var7 = var32;
         int var10002 = var5;
         if (!var2) {
            if (var5 != 0) {
               var41 = 1.0;
               break label145;
            }

            var10002 = var6;
         }

         var41 = var10002 != 0 ? 3.0 : 7.0;
      }

      label139: {
         var33 = this.G.add(0.0, var41, 0.0);
         int var42 = var5;
         if (!var2) {
            if (var5 != 0) {
               var41 = 4.0;
               break label139;
            }

            var42 = var6;
         }

         var41 = var42 != 0 ? 12.0 : 22.0;
      }

      Vec3 var9;
      label133: {
         label157: {
            label158: {
               label130: {
                  var9 = hs.T(var33, var7, var41, this.H);
                  double var10 = 0.55 + this.H.nextDouble() * 0.55;
                  double var12 = this.c.wind * 0.35;
                  double var14 = this.c.wind * 0.15;
                  double var16 = 6.0 + this.H.nextDouble() * 6.0;
                  double var18 = var10 * this.c.speed;
                  label129:
                  if (!var2) {
                     if (var1 != null) {
                        double var10001;
                        label125: {
                           double var20 = var1.O((int)Math.floor(var9.x), (int)Math.floor(var9.z));
                           var34 = var20;
                           if (!var2) {
                              if (Double.isFinite(var20)) {
                                 var34 = var9.y;
                                 var10001 = var20;
                                 if (var2) {
                                    break label125;
                                 }

                                 if (var9.y < var20 + 0.25) {
                                    this.g++;
                                    return;
                                 }
                              }

                              var34 = var18;
                           }

                           var10001 = 0.05;
                        }

                        double var46;
                        var10000 = (var46 = var34 - var10001) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
                        if (var2) {
                           break label130;
                        }

                        if (var10000 > 0) {
                           double var22 = var9.x + var12 * this.c.speed * var16;
                           double var24 = var9.z + var14 * this.c.speed * var16;
                           double var26 = var1.O((int)Math.floor(var22), (int)Math.floor(var24));
                           if (var2) {
                              break label129;
                           }

                           if (Double.isFinite(var26)) {
                              var16 = Math.min(var16, Math.max(0.4, (var9.y - var26) / var18));
                           }
                        }
                     }

                     this.f.S = this.f.W = var16;
                     this.f.J = var12;
                     this.f.b = -var10;
                     var36 = this;
                     if (var2) {
                        break label158;
                     }

                     this.f.c = var14;
                     this.f.X = 0.12;
                     this.f.l = 0.2 + this.H.nextDouble() * 0.45;
                     this.f.E = 0.06;
                     this.f.U = 3.0 + this.H.nextDouble() * 3.5;
                     this.f.K = m.i.c;
                  }

                  var10000 = var5;
               }

               if (var10000 != 0) {
                  break label157;
               }

               var36 = this;
            }

            double var47;
            var10000 = (var47 = var36.H.nextDouble() - 0.12) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
            if (var2) {
               break label133;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label133;
            }
         }

         var10000 = 0;
      }

      double var40;
      label99: {
         int var28 = var10000;
         this.f.F = var28 != 0 ? b8.y.Y : b8.y.e;
         this.f.Z = var28 != 0 ? m.d.t : m.d.L;
         var38 = this.c.size * (0.02 + this.H.nextDouble() * 0.032);
         int var39 = var5;
         if (!var2) {
            if (var5 != 0) {
               var40 = 2.6;
               break label99;
            }

            var39 = var6;
         }

         var40 = var39 != 0 ? 1.2 : 1.0;
      }

      double var21 = var38 * var40;
      this.f.f = this.f.R = var21;
      int var23 = gb.o(this.c.primary, this.c.primary & 0xFF000000 | 16777215, 0.35 + this.H.nextDouble() * 0.3);
      this.f.O = gb.b(var23, var5 != 0 ? 0.28 : 0.55 + this.H.nextDouble() * 0.4);
      this.f.M = gb.b(this.c.secondary, var5 != 0 ? 0.12 : 0.35);
      this.n.s(var9, this.f);
   }

   private void q(kc.r var1) {
      this.n();
      this.f.F = b8.y.P;
      this.f.s = 3;
      this.f.S = 0.25;
      this.f.W = 0.55;
      this.f.f = var1.O * 0.65;
      this.f.R = var1.O;
      this.f.z = 1.4;
      this.f.I = 2.0;
      this.f.t = 0.4;
      this.f.J = var1.A.x * 0.65;
      this.f.b = var1.A.y * 0.65;
      this.f.c = var1.A.z * 0.65;
      this.f.K = m.i.Q;
      this.f.Z = m.d.R;
      this.n.s(var1.B, this.f);
      this.D++;
   }

   private void J(ha.i var1, double var2) {
      this.n();
      this.f.F = b8.y.y;
      this.f.u = var1.normal();
      this.f.S = this.f.W = 0.42;
      this.f.C = Math.clamp(var2 * 7.0, 0.12, 0.45);
      this.f.m = 0.015;
      this.f.K = m.i.c;
      this.f.Z = m.d.L;
      this.f.O = gb.b(this.c.primary, 0.5);
      this.f.M = gb.b(this.c.secondary, 0.1);
      Vec3 var4 = var1.point().add(var1.normal().scale(0.012));
      this.n.s(var4, this.f);
      this.f.F = b8.y.e;
      this.f.s = 2;
      this.f.S = 0.18;
      this.f.W = 0.32;
      this.f.f = 0.025;
      this.f.R = 0.045;
      this.f.C = 1.0;
      this.f.b = 0.2;
      this.f.z = 0.35;
      this.f.Z = m.d.R;
      this.n.s(var4, this.f);
      this.k++;
   }

   public void v(Vec3 var1, float var2, Frustum var3) {
      net.minecraft.world.phys.Vec3 var27 = null;
      net.minecraft.world.phys.Vec3[] var30 = null;
      kc.r var26 = null;
      kc.u var29 = null;
      kc.u var31 = null;
      long var5 = q2.W();
      this.w = var1;
      this.h = Math.clamp(var2, 0.0F, 1.0F);
      int var10000 = (p ? 1 : 0);
      this.r = 0;
      boolean var4 = (var10000 != 0);
      kc var24 = this;
      if (!var4) {
         this.P = false;
         this.n.V(var1, this.h, var3);
         if (this.c == null) {
            return;
         }

         var24 = this;
      }

      double var7 = var24.J + (this.b - this.J) * this.h;
      int var9 = 0;

      while (true) {
         if (var9 < this.C) {
            kc.r var10 = this.E[var9];
            Vec3 var11 = var10.n.lerp(var10.B, this.h);
            double var12 = Math.max(0.0, var10.j - 0.05 + this.h * 0.05);
            double var14 = var11.distanceTo(var1);
            double var16 = V(var12, var10.G) * m.z((this.c.distance - var14) / Math.max(2.0, this.c.distance * 0.18)) * var7;
            if (var4) {
               break;
            }

            label103:
            if (!(var16 < 0.005)) {
               int var18;
               label148: {
                  label147: {
                     label146: {
                        var18 = this.c.style == kc.o.r ? 1 : 0;
                        var10000 = var18;
                        if (!var4) {
                           if (var18 == 0) {
                              break label146;
                           }

                           var26 = var10;
                           if (var4) {
                              break label147;
                           }

                           var10000 = var10.x;
                        }

                        if (var10000 > 0) {
                           var26 = var10;
                           break label147;
                        }
                     }

                     var27 = var11.subtract(var10.A.scale(0.045 + var10.Z * 0.025));
                     break label148;
                  }

                  var27 = var26.y[var10.x - 1];
               }

               Vec3 var19;
               label135: {
                  var19 = var27;
                  double var20 = Math.max(0.1, var10.O * 3.0);
                  Frustum var28 = var3;
                  if (!var4) {
                     if (var3 == null) {
                        break label135;
                     }

                     var28 = var3;
                  }

                  if (!var28.isVisible(new AABB(var11, var19).inflate(var20))) {
                     break label103;
                  }
               }

               int var10001;
               label163: {
                  kc.u var22 = this.I[this.r++];
                  var22.h = var10.O;
                  var22.y = (var18 != 0);
                  var22.N = gb.b(gb.o(this.c.primary, this.c.primary & 0xFF000000 | 16777215, var18 != 0 ? 0.55 : 0.18), var16 * (var18 != 0 ? 0.95 : 0.6));
                  var22.e = gb.b(this.c.secondary, var16 * (var18 != 0 ? 0.6 : 0.3));
                  if (!var4) {
                     label164: {
                        if (var22.N >>> 24 == 0) {
                           var29 = var22;
                           if (var4) {
                              break label164;
                           }

                           if (var22.e >>> 24 == 0) {
                              this.r--;
                              if (!var4) {
                                 break label103;
                              }
                           }
                        }

                        var30 = var22.t;
                        var10001 = 0;
                        if (var4) {
                           break label163;
                        }

                        var22.t[0] = var11;
                        var29 = var22;
                     }

                     var29.P = 1;
                  }

                  kc.u var10002;
                  label116: {
                     if (var18 != 0) {
                        int var23 = 0;

                        while (var23 < var10.x) {
                           var30 = var22.t;
                           var31 = var22;
                           var10002 = var22;
                           if (var4) {
                              break label116;
                           }

                           var22.t[var22.P++] = var10.y[var23];
                           var23++;
                           if (var4) {
                              break;
                           }
                        }

                        if (!var4) {
                           break label103;
                        }
                     }

                     var30 = var22.t;
                     var31 = var22;
                     var10002 = var22;
                  }

                  var10001 = var10002.P;
                  var31.P = var10002.P + 1;
               }

               var30[var10001] = var19;
            }

            var9++;
            if (!var4) {
               continue;
            }
         }

         int var33;
         label93: {
            label92: {
               label167: {
                  kc var32 = this;
                  if (!var4) {
                     if (!this.c.bloom) {
                        break label167;
                     }

                     var32 = this;
                  }

                  var33 = var32.r;
                  if (var4) {
                     break label93;
                  }

                  if (var32.r > 0) {
                     break label92;
                  }

                  var33 = (this.n.s() ? 1 : 0);
                  if (var4) {
                     break label93;
                  }

                  if (var33 != 0) {
                     break label92;
                  }
               }

               var33 = 0;
               break label93;
            }

            var33 = 1;
         }

         this.P = (var33 != 0);
         q2.U("Celestial prepared flights", this.r);
         q2.U("Celestial ribbon segments", this.k());
         q2.U("Celestial culled flights", this.C - this.r);
         q2.h("Celestial prepare", var5);
         break;
      }
   }

   public static double V(double var0, double var2) {
      return m.z(var0 / 0.22) * m.z((var2 - var0) / 0.45);
   }

   public boolean W() {
      return this.P;
   }

   public boolean N() {
      return this.n.Y();
   }

   public void o(sd var1, boolean var2) {
      kc var20 = null;
      boolean var3 = p;
      byte var10000 = (byte)(var2 ? 1 : 0);
      if (!var3) {
         label75: {
            if (var2 != false) {
               var20 = this;
               if (var3) {
                  break label75;
               }

               if (!this.P) {
                  return;
               }
            }

            var20 = this;
         }

         var20.n.s(var1, this.w, this.h, (boolean)var2);
         var1.blend(((h0.q)null).q);
         var10000 = 0;
      }

      int var4 = var10000;

      while (true) {
         if (var4 < this.r) {
            if (var3) {
               break;
            }

            kc.u var5 = this.I[var4];
            int var6 = 1;

            label81: {
               while (var6 < var5.P) {
                  Vec3 var7 = var5.t[var6 - 1];
                  if (var3) {
                     break label81;
                  }

                  Vec3 var8 = var5.t[var6];
                  double var9 = 1.0 - (var6 - 1.0) / (var5.P - 1);
                  double var11 = 1.0 - (double)var6 / (var5.P - 1);
                  double var13 = var5.h * (var5.y ? 0.08 + 0.92 * var9 : 1.0);
                  double var15 = var5.h * (var5.y ? 0.08 + 0.92 * var11 : 0.2);
                  int var17 = gb.b(gb.o(var5.e, var5.N, var9), var9);
                  int var18 = gb.b(gb.o(var5.e, var5.N, var11), var11);
                  var1.w(var7.x, var7.y, var7.z, var8.x, var8.y, var8.z, var13 * 3.0, var15 * 3.0, gb.b(var17, 0.15), gb.b(var18, 0.15));
                  if (!var3) {
                     var1.w(var7.x, var7.y, var7.z, var8.x, var8.y, var8.z, var13, var15, var17, var18);
                     if (var5.y) {
                        var1.w(
                           var7.x,
                           var7.y,
                           var7.z,
                           var8.x,
                           var8.y,
                           var8.z,
                           var13 * 0.26,
                           var15 * 0.26,
                           gb.o(var17, var17 & 0xFF000000 | 16777215, 0.75),
                           gb.o(var18, var18 & 0xFF000000 | 16777215, 0.75)
                        );
                     }

                     var6++;
                  }

                  if (var3) {
                     break;
                  }
               }

               label55: {
                  kc.u var21 = var5;
                  if (!var3) {
                     if (!var5.y) {
                        break label55;
                     }

                     var21 = var5;
                  }

                  Vec3 var19 = var21.t[0];
                  var1.q(var19.x, var19.y, var19.z, var5.h * 1.5, 0.0, var5.N, b8.y.e, 0.0, 0.0, 0.0);
               }

               var4++;
            }

            if (!var3) {
               continue;
            }
         }

         var1.blend(((h0.q)null).m);
         break;
      }
   }

   public int S() {
      return this.C;
   }

   public int f() {
      return this.n.X();
   }

   public int b() {
      int var2 = 0;
      int var3 = 0;
      boolean var1 = p;

      int var10000;
      while (true) {
         if (var3 < this.C) {
            var10000 = var2;
            if (var1) {
               break;
            }

            var2 += this.E[var3].x;
            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public int Y() {
      return this.r;
   }

   public int k() {
      int var2 = 0;
      boolean var1 = p;
      int var3 = 0;

      int var10000;
      while (true) {
         if (var3 < this.r) {
            var10000 = var2;
            if (var1) {
               break;
            }

            var2 += Math.max(0, this.I[var3].P - 1);
            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public int l() {
      return this.x;
   }

   public int U() {
      return this.g;
   }

   public int I() {
      return this.k;
   }

   public int q() {
      return this.D;
   }

   public Vec3 z(int var1) {
      return this.E[var1].B;
   }

   public Vec3 w(int var1) {
      return this.E[var1].A;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   @FunctionalInterface
   public interface b {
      double O(int var1, int var2);
   }

   public enum o {
      r(),
      L(),
      I(),
      O();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record p(
      kc.o style,
      double density,
      double radius,
      double speed,
      double size,
      double wind,
      double distance,
      int primary,
      int secondary,
      boolean bloom,
      boolean impacts,
      int maximum
   ) {
   }

   private static final class r {
      Vec3 B;
      Vec3 n;
      Vec3 A;
      final Vec3[] y = new Vec3[12];
      int x;
      double j;
      double G;
      double O;
      double Z;
      double o;
      double Y;
      boolean h;
      boolean i;
      ha.i l;
   }

   private static final class u {
      final Vec3[] t = new Vec3[13];
      int P;
      int N;
      int e;
      double h;
      boolean y;
   }
}
