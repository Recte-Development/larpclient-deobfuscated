package com.larpclient.loader.features.q8;

import com.larpclient.g6;
import com.larpclient.gb;
import com.larpclient.pt;
import com.larpclient.loader.fx;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public final class _m implements fx {
   private final ArrayList<_m.c> f = new ArrayList<>();
   private final Random b = new Random(40506L);
   private Object t;
   private Object e;
   private Vec3 F;
   private static  String[] a;
   private static  String[] c;

   public void clear() {
      this.f.clear();
      this.t = this.e = null;
      this.F = null;
   }

   public void tick(Entity var1, Object var2, int var3, boolean var4, double var5) {
      com.larpclient.loader.features.q8._m var19 = null;
      com.larpclient.loader.features.q8._m var20 = null;
      com.larpclient.loader.features.q8._m var22 = null;
      int var7;
      Vec3 var8;
      double var21;
      label75: {
         label74: {
            label73: {
               int var10000 = __$h.e;
               var8 = var1.position();
               var7 = var10000;
               var19 = this;
               label72:
               if (var7 == 0) {
                  if (this.t == var2) {
                     var19 = this;
                     if (var7 != 0) {
                        break label72;
                     }

                     if (this.e == var1) {
                        var20 = this;
                        if (var7 != 0) {
                           break label74;
                        }

                        if (this.F == null) {
                           break label73;
                        }

                        var21 = var8.distanceToSqr(this.F);
                        if (var7 != 0) {
                           break label75;
                        }

                        if (!(var21 > 256.0)) {
                           break label73;
                        }
                     }
                  }

                  var19 = this;
               }

               var19.clear();
            }

            this.t = var2;
            this.e = var1;
            var20 = this;
         }

         var20.F = var8;
         var21 = pt.i();
      }

      double var9 = var21;
      this.f.removeIf(var2x -> var2x.K(var9));
      int var11 = var3;

      while (this.f.size() > var11) {
         this.f.removeFirst();
         if (var7 != 0) {
            break;
         }
      }

      int var12 = 0;

      while (true) {
         if (var12 < 8) {
            var22 = this;
            if (var7 != 0 || var7 != 0) {
               break;
            }

            if (this.f.size() < var11) {
               double var13 = Math.toRadians(var1.getYRot() + (this.b.nextDouble() - 0.5) * var5 * 1.5);
               int var15 = this.b.nextInt(6, 24);
               Vec3 var16 = new Vec3(
                  (int)var8.x - (int)(Math.sin(var13) * var15), (int)var8.y + this.b.nextInt(12), (int)var8.z + (int)(Math.cos(var13) * var15)
               );
               this.f.add(new _m.c(var16, this.b.nextInt(7, 13), var9, this.b));
               var12++;
               if (var7 == 0) {
                  continue;
               }
            }
         }

         var22 = this;
         break;
      }

      for (_m.c var18 : var22.f) {
         var18.e(var9, var4, this.b);
         if (var7 != 0) {
            break;
         }
      }
   }

   public boolean glowing(Object var1, double var2, boolean var4, String var5) {
      int var6 = __$h.e;
      if (this.t != var1) {
         return false;
      }

      int var7 = 0;

      for (_m.c var9 : this.f) {
         double var10000 = var9.H(var2);

         label55:
         while (true) {
            double var10 = var10000;
            if (var6 != 0) {
               return true;
            }

            int var12 = 1;

            while (true) {
               if (var12 >= var9.H.size()) {
                  break label55;
               }

               var10000 = var10;
               if (var6 != 0) {
                  break;
               }

               double var18;
               int var16 = (var18 = var10 - 0.0) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
               if (var6 == 0) {
                  if (var16 <= 0) {
                     break label55;
                  }

                  var16 = Q(var5, var7 + var12 * 180, var2, var10 * (0.25 + (var12 - 1.0) / var9.H.size() / 1.75));
               }

               int var13 = var16;
               int var14 = Q(var5, var7 + (var12 + 1) * 180, var2, var10 * (0.25 + (double)var12 / var9.H.size() / 1.75));
               if (var6 == 0) {
                  if ((var13 | var14) >>> 24 != 0) {
                     double var19;
                     int var17 = (var19 = var9.H.get(var12 - 1).distanceToSqr(H(var9, var12, var4)) - 1.0E-10) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
                     if (var6 != 0) {
                        return (boolean)(var17 != 0);
                     }

                     if (var17 >= 0) {
                        return true;
                     }
                  }

                  var12++;
               }

               if (var6 != 0) {
                  break label55;
               }
            }
         }

         var7++;
         if (var6 != 0) {
            break;
         }
      }

      return false;
   }

   private static Vec3 H(_m.c var0, int var1, boolean var2) {
      int var10000 = __$h.e;
      Vec3 var4 = var0.H.get(var1);
      int var3 = var10000;
      Vec3 var6;
      if (var1 == var0.H.size() - 1) {
         Vec3 var5 = var0.H.get(var1 - 1);
         float var10003 = var0.D;
         float var10004 = pt.d();
         byte var10005 = (byte)(var2 ? 1 : 0);
         if (var3 == 0) {
            var10005 = (byte)((var2 ? 1 : 0) != 0 ? 1 : 2);
         }

         var6 = var5.lerp(var4, Math.clamp(1.0 - (var10003 - var10004 * var10005) / Math.max(1.0, var0.L), 0.0, 1.0));
      } else {
         var6 = var4;
      }

      return var6;
   }

   public void render(PoseStack var1, g6 var2, CameraRenderState var3, Object var4, double var5, boolean var7, boolean var8, String var9) {
      int var10 = __$h.e;
      if (this.t == var4) {
         com.larpclient.b6 var11 = new com.larpclient.b6(var1, var2, var3);
         int var12 = 0;

         for (_m.c var14 : this.f) {
            double var15 = var14.H(var5);
            double var17 = (0.15 + 2.85 * Math.clamp(1.0 - var14.u.distanceTo(var3.pos) / 20.0, 0.0, 1.0)) * 0.008;
            int var19 = 1;

            while (true) {
               if (var19 < var14.H.size()) {
                  Vec3 var20 = var14.H.get(var19 - 1);
                  if (var10 != 0) {
                     break;
                  }

                  Vec3 var21 = H(var14, var19, var8);
                  int var22 = Q(var9, var12 + var19 * 180, var5, var15 * (0.25 + (var19 - 1.0) / var14.H.size() / 1.75));
                  int var23 = Q(var9, var12 + (var19 + 1) * 180, var5, var15 * (0.25 + (double)var19 / var14.H.size() / 1.75));
                  if (var10 == 0) {
                     if (!var7) {
                        var11.d(var20, var21, var17 * 3.0, gb.b(var22, 0.35), gb.b(var23, 0.35));
                     }

                     var11.d(var20, var21, var17, var22, var23);
                  }

                  int var24 = gb.o(var22, var22 & 0xFF000000 | 16777215, 0.28);
                  int var25 = gb.o(var23, var23 & 0xFF000000 | 16777215, var19 == var14.H.size() - 1 ? 0.6 : 0.35);
                  var11.d(var20, var21, var17 * 0.42, var24, var25);
                  var19++;
                  if (var10 == 0) {
                     continue;
                  }
               }

               var12++;
               break;
            }

            if (var10 != 0) {
               break;
            }
         }
      }
   }

   private static int Q(String var0, int var1, double var2, double var4) {
      int var9;
      label25: {
         int var6 = __$h.e;
         String var10000 = var0;
         if (var6 == 0) {
            if (var0.equals("Rainbow")) {
               var9 = gb.C((float)((var2 * 0.1 + var1 / 360.0) % 1.0), 1.0F, 1.0F);
               break label25;
            }

            var10000 = var0;
         }

         var9 = (var10000.equals("Single") ? 1 : 0);
         if (var6 == 0) {
            if (var9 != 0) {
               var9 = com.larpclient.mk.W;
               break label25;
            }

            var9 = com.larpclient.mk.W;
         }

         var9 = gb.o(var9, com.larpclient.mk.x, 0.5 + 0.5 * Math.sin(var2 * 2.0 + var1 * 0.02));
      }

      int var7 = var9;
      return gb.n(var7, var4);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class c {
      final Vec3 u;
      final ArrayList<Vec3> H = new ArrayList<>();
      final double c;
      int C;
      int D;
      int L;
      int i;
      int r;
      double k = Double.NaN;

      c(Vec3 var1, int var2, double var3, Random var5) {
         this.u = var1;
         this.C = var2;
         this.c = var3;
         this.H.add(var1);
         this.i = var5.nextInt(4) * 90;
         this.r = var5.nextInt(-1, 2) * 90;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      void e(double var1, boolean var3, Random var4) {
      int var11 = 0;
      int var13 = 0;
      int var14 = 0;
      java.util.ArrayList<net.minecraft.world.phys.Vec3> var15 = null;
         int var5 = __$h.e;
         _m.c var10000 = this;
         if (var5 == 0) {
            if (this.C == 0) {
               var10000 = this;
               if (var5 == 0) {
                  if (!Double.isNaN(this.k)) {
                     return;
                  }

                  var10000 = this;
               }

               var10000.k = var1;
               return;
            }

            var10000 = this;
         }

         if (var5 == 0) {
            if (var10000.D > 0) {
               byte var19 = (byte)(var3 ? 1 : 0);
               if (var5 == 0) {
                  var19 = (byte)((var3 ? 1 : 0) != 0 ? 1 : 2);
               }

               this.D = Math.max(0, this.D - var19);
               return;
            }

            var10000 = this;
         }

         int var6 = var10000.i;
         int var7 = this.r;
         int var8 = 0;

         label109: {
            int var17;
            label113: {
               while (true) {
                  if (var8 < 150) {
                     var11 = this.r;
                     var17 = var7;
                     if (var5 != 0) {
                        break;
                     }

                     int var12 = this.r - var7;
                     if (var5 == 0) {
                        if (Math.abs(var12) != 90) {
                           this.r = var4.nextInt(-2, 2) * 90;
                           var8++;
                           if (var5 == 0) {
                              continue;
                           }
                        }

                        var12 = 0;
                     }

                     var8 = var12;
                  } else {
                     var8 = 0;
                  }

                  var11 = var8;
                  var17 = 5;
                  break;
               }

               while (true) {
                  if (var11 >= var17) {
                     this.D = this.L = var4.nextInt(3);
                     var13 = 1;
                     var17 = this.D;
                     break label113;
                  }

                  var13 = this.i;
                  var17 = var6;
                  if (var5 != 0) {
                     break label113;
                  }

                  var14 = Math.abs(this.i - var6);
                  if (var5 != 0) {
                     break label109;
                  }

                  if (var14 == 90) {
                     break;
                  }

                  this.i = var4.nextInt(4) * 90;
                  var8++;
                  if (var5 != 0) {
                     break;
                  }

                  var11 = var8;
                  var17 = 5;
               }

               this.D = this.L = var4.nextInt(3);
               var13 = 1;
               var17 = this.D;
            }

            var14 = Math.max(var13, var17);
         }

         Vec3 var9;
         double var18;
         label75: {
            var8 = var14;
            var9 = this.H.getLast();
            var15 = this.H;
            _m.c var10002 = this;
            if (var5 == 0) {
               if (this.r != 0) {
                  var18 = 0.0;
                  break label75;
               }

               var10002 = this;
            }

            var18 = Math.round(-Math.sin(Math.toRadians(var10002.i)) * var8);
         }

         double var20;
         double var10003;
         label69: {
            var10003 = Math.sin(Math.toRadians(this.r));
            int var10004 = var8;
            if (var5 == 0) {
               var10003 = Math.round(var10003 * var8);
               if (this.r != 0) {
                  var20 = 0.0;
                  break label69;
               }

               var10004 = this.i;
            }

            var20 = Math.round(Math.cos(Math.toRadians(var10004)) * var8);
         }

         var15.add(var9.add(var18, var10003, var20));
         this.C--;
      }

      double H(double var1) {
         int var3 = __$h.e;
         double var10000 = this.k;
         if (var3 == 0) {
            if (Double.isNaN(this.k)) {
               return Math.clamp((var1 - this.c) / 0.6, 0.0, 1.0);
            }

            var10000 = 1.0 - (var1 - this.k) / 0.4;
         }

         return Math.clamp(var10000, 0.0, 1.0);
      }

      boolean K(double var1) {
         int var3 = __$h.e;
         double var10000 = this.k;
         if (var3 == 0) {
            if (!Double.isNaN(this.k)) {
               double var5;
               int var4 = (var5 = var1 - this.k - 0.4) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
               if (var3 != 0) {
                  return (boolean)(var4 != 0);
               }

               if (var4 >= 0) {
                  return true;
               }
            }

            var10000 = var1 - this.c;
         }

         double var6;
         int var7 = (var6 = var10000 - 5.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
         return (boolean)(var3 != 0 ? (var7 != 0) : var7 > 0);
      }
   }
}
