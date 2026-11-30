package com.larpclient.module;

import com.larpclient.ah;
import com.larpclient.b8;
import com.larpclient.gb;
import com.larpclient.gd;
import com.larpclient.h0;
import com.larpclient.k1;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.sd;
import com.larpclient.loader.nk;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class w implements ah {
   private static Map<vl, w> X;
   private static final double a = 0.55;
   private static  int[][] c;
   private final vl s;
   private final gd.m I = new gd.m(25);
   private boolean M;
   private boolean f;
   private Object u;
   private int g = -1;
   private int P;
   private int E;
   private Vec3 q;
   private double T;
   private double x;
   private double Y;
   private double B;
   private double e;
   private double b = -1.0;
   private EntityRenderState U;
   private Vec3 S;
   private double A;
   private double V;
   private double v = -10.0;
   private static  String[] d;
   private static  String[] h;

   private w(vl var1) {
      this.s = var1;
   }

   public static w C(vl var0) {
      synchronized (X) {
         return X.computeIfAbsent(var0, w::new);
      }
   }

   public boolean M() {
      return this.s.isRuntimeActive();
   }

   public void k(AABB var1) {
      this.S = new Vec3((var1.minX + var1.maxX) / 2.0, var1.minY, (var1.minZ + var1.maxZ) / 2.0);
      this.A = Math.max(var1.getXsize(), var1.getZsize()) / 2.0;
      this.V = var1.getYsize();
      this.v = pt.S();
   }

   public AABB o(Entity var1) {
      boolean var2 = v4.d;
      w var10000 = this;
      if (!var2) {
         if (this.q == null) {
            return null;
         }

         var10000 = this;
      }

      return var10000.g == var1.getId()
         ? new AABB(this.q.x - this.T, this.q.y, this.q.z - this.x, this.q.x + this.T, this.q.y + this.Y, this.q.z + this.x)
         : null;
   }

   private AABB a() {
      nk var2 = this.s.L;
      boolean var1 = v4.d;
      nk var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var10000 = var2;
      }

      return var10000.serverBox(this.s.X);
   }

   private Entity f() {
      nk var2 = this.s.L;
      boolean var1 = v4.d;
      nk var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var10000 = var2;
      }

      return var10000.target();
   }

   private int H() {
      nk var2 = this.s.L;
      boolean var1 = v4.d;
      nk var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var10000 = var2;
      }

      return var10000.held();
   }

   @Override
   public String effectName() {
      return a(-7109, 13530);
   }

   @Override
   public void tick(Minecraft var1) {
   }

   @Override
   public boolean glowing() {
      boolean var1 = v4.d;
      w var10000 = this;
      if (!var1) {
         if (!this.M) {
            return false;
         }

         var10000 = this;
      }

      return var1 ? var10000.f : var10000.f;
   }

   @Override
   public void clear() {
      this.M = false;
      this.q = this.S = null;
      this.U = null;
      this.u = null;
      this.g = -1;
      this.e = this.B = 0.0;
      this.b = -1.0;
      this.v = -10.0;
      this.I.D();
   }

   @Override
   public void prepare(float var1, CameraRenderState var2) {
      w var33 = null;
      int var32 = 0;
      com.larpclient.gd.m var35 = null;
      net.minecraft.world.phys.Vec3 var39 = null;
      int var37 = 0;
      w var26;
      boolean var10000 = v4.d;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      this.M = false;
      var26 = this;
      label159:
      if (!var3) {
         this.U = null;
         this.I.D();
         label157:
         if (var4 != null) {
            Minecraft var27 = var4;
            if (!var3) {
               if (var4.player == null) {
                  break label157;
               }

               var27 = var4;
            }

            if (var27.level != null) {
               var26 = this;
               if (var3) {
                  break label159;
               }

               if (!this.s.x.b(a(-7108, 6783))) {
                  double var5;
                  double var7;
                  double var36;
                  label145: {
                     label144: {
                        var5 = pt.S();
                        var7 = pt.U();
                        this.f = this.s.l.getValue();
                        var26 = this;
                        int var10001 = this.s.o.getValue();
                        if (!var3) {
                           this.P = var10001;
                           this.E = this.s.F.getValue();
                           var26 = this;
                           if (this.S == null) {
                              break label144;
                           }

                           var36 = var5;
                           if (var3) {
                              break label145;
                           }

                           double var40;
                           var10001 = (var40 = var5 - this.v - 0.55) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                        }

                        if (var10001 < 0) {
                           var36 = Math.max(0.0, var5 - this.v) / 0.55;
                           break label145;
                        }
                     }

                     var36 = -1.0;
                  }

                  label134: {
                     var26.b = var36;
                     AABB var9 = this.a();
                     if (!var3) {
                        if (var9 != null) {
                           Entity var10;
                           Vec3 var11;
                           label126: {
                              label165: {
                                 var10 = this.f();
                                 var11 = new Vec3((var9.minX + var9.maxX) / 2.0, var9.minY, (var9.minZ + var9.maxZ) / 2.0);
                                 Object var30 = this;
                                 if (!var3) {
                                    if (this.q == null) {
                                       break label165;
                                    }

                                    var30 = this;
                                 }

                                 label166: {
                                    if (!var3) {
                                       if (((w)var30).g != var10.getId()) {
                                          break label165;
                                       }

                                       var30 = this;
                                       if (var3) {
                                          break label166;
                                       }

                                       var30 = this.u;
                                    }

                                    if (var30 != var4.level) {
                                       break label165;
                                    }

                                    var30 = this;
                                 }

                                 double var41;
                                 var32 = (byte)((var41 = ((w)var30).q.distanceToSqr(var11) - 16.0) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1));
                                 if (var3) {
                                    break label126;
                                 }

                                 if (var32 < 0) {
                                    var32 = 1;
                                    break label126;
                                 }
                              }

                              var32 = 0;
                           }

                           byte var12 = var32;
                           this.q = var12 != 0 ? this.q.lerp(var11, 1.0 - Math.exp(-var7 * 24.0)) : var11;
                           this.g = var10.getId();
                           this.u = var4.level;
                           this.T = var9.getXsize() / 2.0;
                           this.x = var9.getZsize() / 2.0;
                           this.Y = var9.getYsize();
                           var36 = this.e;
                           int var10002 = this.H();
                           if (!var3) {
                              var10002 = var10002 > 0 ? 1 : 0;
                           }

                           label168: {
                              Vec3 var13;
                              this.e = var36 + (var10002 - this.e) * (1.0 - Math.exp(-var7 * 10.0));
                              var13 = var10.getPosition(var1);
                              this.B = com.larpclient.m.z((var13.distanceTo(this.q) - 0.05) / 0.45);
                              var33 = this;
                              label102:
                              if (!var3) {
                                 if (this.s.v.getValue()) {
                                    var33 = this;
                                    if (var3) {
                                       break label102;
                                    }

                                    if (this.B > 0.01) {
                                       EntityRenderState var14 = k1.P(var10, var1);
                                       var14.x = this.q.x;
                                       var14.y = this.q.y;
                                       var14.z = this.q.z;
                                       var14.nameTag = null;
                                       var14.scoreText = null;
                                       var14.leashStates = null;
                                       var14.displayFireAnimation = false;
                                       var14.shadowPieces.clear();
                                       var14.outlineColor = 0;
                                       this.U = var14;
                                    }
                                 }

                                 var26 = this;
                                 if (var3) {
                                    break label168;
                                 }

                                 var33 = this.s.E.getValue();
                              }

                              if ((Boolean)var33) {
                                 var26 = this;
                                 if (var3) {
                                    break label168;
                                 }

                                 if (this.B > 0.01) {
                                    Vec3 var25 = var13.add(0.0, this.Y * 0.55, 0.0);
                                    Vec3 var15 = this.q.add(0.0, this.Y * 0.55, 0.0);
                                    double var16 = Math.min(0.3, var25.distanceTo(var15) * 0.12);
                                    int var18 = 0;

                                    label87: {
                                       while (var18 <= 24) {
                                          double var19 = var18 / 24.0;
                                          double var21 = Math.pow(0.5 + 0.5 * Math.cos((var19 * 2.5 - var5 * 1.6) * Math.PI * 2.0), 6.0);
                                          double var23 = com.larpclient.m.z(var19 / 0.12) * com.larpclient.m.z((1.0 - var19) / 0.12);
                                          var35 = this.I;
                                          var39 = var25.lerp(var15, var19);
                                          if (var3) {
                                             break label87;
                                          }

                                          var35.j(
                                             var39.add(0.0, Math.sin(Math.PI * var19) * var16, 0.0),
                                             0.03 * (1.0 + 0.7 * var21) * (0.35 + 0.65 * var23),
                                             gb.b(gb.o(this.P, this.E, var19), this.B * (0.3 + 0.7 * var21))
                                          );
                                          var18++;
                                          if (var3) {
                                             break;
                                          }
                                       }

                                       var35 = this.I;
                                       var39 = var2.pos;
                                    }

                                    var35.T(var39);
                                 }
                              }

                              var26 = this;
                           }

                           var26.M = true;
                           return;
                        }

                        this.q = null;
                        var26 = this;
                        var37 = -1;
                        if (var3) {
                           break label134;
                        }

                        this.g = -1;
                        this.e = 0.0;
                     }

                     var26 = this;
                     var37 = this.b >= 0.0 ? 1 : 0;
                  }

                  var26.M = (boolean)(var37 != 0);
                  return;
               }
            }
         }

         var26 = this;
      }

      var26.clear();
   }

   @Override
   public void render(sd var1, boolean var2) {
      com.larpclient.module.w var11 = null;
      com.larpclient.module.w var13 = null;
      boolean var3 = v4.d;
      int var10000 = (this.M ? 1 : 0);
      if (!var3) {
         if (!this.M) {
            return;
         }

         var10000 = (var2 ? 1 : 0);
      }

      label100: {
         if (!var3) {
            if (var10000 == 0) {
               break label100;
            }

            var10000 = (this.f ? 1 : 0);
         }

         if (var10000 == 0) {
            return;
         }
      }

      long var4;
      label89: {
         label105: {
            label106: {
               var4 = q2.W();
               double var6 = pt.S();
               var11 = this;
               label86:
               if (!var3) {
                  if (this.q != null) {
                     double var8 = 0.65 + 0.35 * this.e;
                     AABB var10 = new AABB(this.q.x - this.T, this.q.y, this.q.z - this.x, this.q.x + this.T, this.q.y + this.Y, this.q.z + this.x)
                        .inflate(0.03);
                     if (!var3) {
                        if (this.U != null) {
                           EntityRenderState var10001 = this.U;
                           k1.a var10002 = k1.a.S;
                           int var10003 = gb.o(this.P, this.E, 0.4);
                           double var10004 = 0.55;
                           double var10005 = this.B;
                           if (!var3) {
                              var10004 = 0.55 * this.B;
                              var10005 = (var2 ? 1 : 0) != 0 ? 0.5 : 1.0;
                           }

                           var1.O(var10001, var10002, var10003, var10004 * var10005);
                        }

                        var1.blend(h0.q.q);
                     }

                     label108: {
                        label109: {
                           i var12 = this.s.x;
                           String var15 = a(-7111, -5331);
                           if (!var3) {
                              if (!var12.b(var15)) {
                                 this.Z(var1, var10, var6, var8);
                              }

                              var13 = this;
                              if (var3) {
                                 break label109;
                              }

                              var12 = this.s.x;
                              var15 = a(-7105, -4371);
                           }

                           if (!var12.b(var15)) {
                              this.O(var1, var10, var6, var8);
                           }

                           this.E(var1, var10, var6, var8);
                           this.r(var1, var10, var6, var8, (boolean)var2);
                           if (var3) {
                              break label108;
                           }

                           var13 = this;
                        }

                        if (var13.I.S() > 1) {
                           var1.s(this.I, true);
                        }

                        var1.blend(h0.q.m);
                     }

                     var10000 = (var2 ? 1 : 0);
                     if (var3) {
                        break label106;
                     }

                     if ((var2 ? 1 : 0) == 0) {
                        var11 = this;
                        if (var3) {
                           break label86;
                        }

                        if (!this.s.x.b(a(-7106, 12366))) {
                           this.N(var1, var10, var8);
                        }
                     }
                  }

                  var11 = this;
               }

               if (var3) {
                  break label105;
               }

               double var16;
               var10000 = (var16 = var11.b - 0.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
            }

            if (var10000 < 0) {
               break label89;
            }

            var1.blend(h0.q.q);
            var11 = this;
         }

         var11.T(var1, this.b);
         var1.blend(h0.q.m);
      }

      q2.h(a(-7107, -12567), var4);
   }

   private static Vec3 C(AABB var0, int var1) {
      return new Vec3((var1 & 1) == 0 ? var0.minX : var0.maxX, (var1 & 2) == 0 ? var0.minY : var0.maxY, (var1 & 4) == 0 ? var0.minZ : var0.maxZ);
   }

   private void Z(sd var1, AABB var2, double var3, double var5) {
      Vec3 var8 = var2.getCenter();
      int[][] var9 = c;
      boolean var7 = v4.d;

      for (int[] var12 : var9) {
         Vec3 var13 = C(var2, var12[0]);
         Vec3 var10000 = C(var2, var12[1]);

         label27:
         while (true) {
            Vec3 var14 = var10000;
            int var15 = 0;

            while (var15 < 6) {
               var10000 = var13;
               if (var7) {
                  continue label27;
               }

               Vec3 var16 = var13.lerp(var14, var15 / 6.0);
               Vec3 var17 = var13.lerp(var14, (var15 + 1) / 6.0);
               var1.n(
                  var16.x,
                  var16.y,
                  var16.z,
                  var17.x,
                  var17.y,
                  var17.z,
                  0.045,
                  0.045,
                  this.H(var2, var8, var16, var3, var5),
                  this.H(var2, var8, var17, var3, var5)
               );
               var15++;
               if (var7) {
                  break;
               }
            }

            if (var7) {
               return;
            }
            break;
         }
      }
   }

   private int H(AABB var1, Vec3 var2, Vec3 var3, double var4, double var6) {
      double var8 = Math.clamp((var3.y - var1.minY) / Math.max(1.0E-6, var1.getYsize()), 0.0, 1.0);
      double var10 = Math.atan2(var3.z - var2.z, var3.x - var2.x);
      double var12 = Math.pow(0.5 + 0.5 * Math.cos(var10 * 2.0 + var8 * 4.0 - var4 * 3.2), 10.0);
      int var14 = gb.o(this.P, this.E, var8);
      return gb.b(gb.o(var14, var14 | 16777215, var12 * 0.6), var6 * (0.6 + 0.4 * var12));
   }

   private void O(sd var1, AABB var2, double var3, double var5) {
      double var8 = var3 * 1.6;
      boolean var10000 = v4.d;
      double var10 = 0.5 - 0.5 * Math.cos(var8);
      double var12 = Math.sin(var8);
      boolean var7 = var10000;
      int var14 = 0;

      while (var14 < 3) {
         double var15 = Math.clamp(var10 - Math.signum(var12) * var14 * 0.07, 0.0, 1.0);
         double var17 = var14 == 0 ? 0.85 : 0.4 / var14 * Math.abs(var12);
         int var19 = gb.b(gb.o(this.P, this.E, var15), var17 * var5);
         double var20 = var2.minY + var2.getYsize() * var15;
         double var22 = var14 == 0 ? 0.04 : 0.025;
         var1.n(var2.minX, var20, var2.minZ, var2.maxX, var20, var2.minZ, var22, var22, var19, var19);
         var1.n(var2.maxX, var20, var2.minZ, var2.maxX, var20, var2.maxZ, var22, var22, var19, var19);
         var1.n(var2.maxX, var20, var2.maxZ, var2.minX, var20, var2.maxZ, var22, var22, var19, var19);
         var1.n(var2.minX, var20, var2.maxZ, var2.minX, var20, var2.minZ, var22, var22, var19, var19);
         var14++;
         if (var7) {
            break;
         }
      }
   }

   private void E(sd var1, AABB var2, double var3, double var5) {
      Vec3 var7 = var2.getCenter();
      double var8 = Math.max(var2.getXsize(), var2.getZsize()) * 0.75;
      double var10 = var2.minY + 0.02;
      double var12 = var3 / 1.3 - Math.floor(var3 / 1.3);
      var1.I(var7.x, var10, var7.z, var8 * (1.0 + 0.04 * Math.sin(var3 * 3.0)), 0.14, gb.b(this.E, 0.7 * var5));
      var1.I(var7.x, var10, var7.z, var8 * (1.0 + var12 * 1.1), 0.1, gb.b(this.P, 0.5 * var5 * (1.0 - var12) * (1.0 - var12)));
   }

   private void r(sd var1, AABB var2, double var3, double var5, boolean var7) {
      int var9 = 0;
      boolean var8 = v4.d;

      while (var9 < 8) {
         Vec3 var10 = C(var2, var9);
         double var11 = 0.5 + 0.5 * Math.sin(var3 * 4.5 + var9 * 1.9);
         int var10000 = var9;
         if (!var8) {
            var10000 = (var9 & 2) == 0 ? this.P : this.E;
         }

         int var13 = gb.o(var10000, -1, 0.45);
         var1.q(var10.x, var10.y, var10.z, var7 ? 0.22 : 0.16, 0.0, gb.b(var13, (var7 ? 0.35 : 0.2) * var5), b8.y.e, 0.0, 0.0, 0.0);
         if (!var8) {
            if (!var7) {
               var1.b(var10.x, var10.y, var10.z, 0.05 + 0.035 * var11, var3 * 0.8 + var9, gb.b(var13, var5 * (0.55 + 0.45 * var11)));
            }

            var9++;
         }

         if (var8) {
            break;
         }
      }
   }

   private void N(sd var1, AABB var2, double var3) {
      boolean var5 = v4.d;
      double var6 = this.s.x.b(a(-7110, -25278)) ? 1.8 : 1.0;
      int var8 = gb.b(this.P, 0.16 * var6 * var3);
      int var9 = gb.b(this.E, 0.035 * var6 * var3);
      double[][] var10 = new double[][]{
         {var2.minX, var2.minZ, var2.maxX, var2.minZ},
         {var2.maxX, var2.minZ, var2.maxX, var2.maxZ},
         {var2.maxX, var2.maxZ, var2.minX, var2.maxZ},
         {var2.minX, var2.maxZ, var2.minX, var2.minZ}
      };
      double[][] var11 = var10;
      int var12 = var11.length;
      int var13 = 0;

      sd var10000;
      double var10001;
      while (true) {
         if (var13 < var12) {
            double[] var14 = var11[var13];
            var1.vertex(var14[0], var2.minY, var14[1], var8);
            var10000 = var1;
            var10001 = var14[2];
            if (var5) {
               break;
            }

            var1.vertex(var10001, var2.minY, var14[3], var8);
            var1.vertex(var14[2], var2.maxY, var14[3], var9);
            var1.vertex(var14[0], var2.maxY, var14[1], var9);
            var13++;
            if (!var5) {
               continue;
            }
         }

         var1.vertex(var2.minX, var2.maxY, var2.minZ, var9);
         var1.vertex(var2.maxX, var2.maxY, var2.minZ, var9);
         var1.vertex(var2.maxX, var2.maxY, var2.maxZ, var9);
         var10000 = var1;
         var10001 = var2.minX;
         break;
      }

      var10000.vertex(var10001, var2.maxY, var2.maxZ, var9);
   }

   private void T(sd var1, double var2) {
      double var5 = 1.0 - Math.pow(1.0 - var2, 3.0);
      double var7 = Math.pow(1.0 - var2, 1.5);
      Vec3 var9 = this.S;
      boolean var4 = v4.d;
      double var10 = this.A * 1.5 * (1.0 + var5 * 2.2);
      double var12 = var9.y + 0.03;
      var1.I(var9.x, var12, var9.z, var10, 0.05 + 0.22 * (1.0 - var2), gb.b(this.P, 0.9 * var7));
      var1.I(var9.x, var12, var9.z, var10 * 0.7, 0.12, gb.b(this.E, 0.6 * var7));
      AABB var14 = new AABB(var9.x - this.A, var9.y, var9.z - this.A, var9.x + this.A, var9.y + this.V, var9.z + this.A).inflate(0.35 * var5);
      int var15 = gb.b(gb.o(this.P, this.E, 0.5), var7 * var7);

      for (int[] var19 : c) {
         Vec3 var20 = C(var14, var19[0]);
         Vec3 var21 = C(var14, var19[1]);
         var1.n(var20.x, var20.y, var20.z, var21.x, var21.y, var21.z, 0.05, 0.05, var15, var15);
         if (var4) {
            break;
         }
      }

      int var24 = gb.b(gb.o(this.E, -1, 0.5), var7);
      int var25 = 0;

      while (var25 < 12) {
         double var26 = var25 * Math.PI / 6.0 + var2;
         double var27 = Math.cos(var26);
         double var22 = Math.sin(var26);
         var1.q(
            var9.x + var27 * var10,
            var12 + 0.1 + var25 % 2 * var5 * 0.4,
            var9.z + var22 * var10,
            0.02 + 0.06 * (1.0 - var2),
            var26,
            var24,
            b8.y.P,
            var27,
            0.0,
            var22
         );
         var25++;
         if (var4) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
