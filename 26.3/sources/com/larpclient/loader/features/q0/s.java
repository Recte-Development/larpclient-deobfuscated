package com.larpclient.loader.features.q0;

import com.larpclient.h6;
import com.larpclient.q7;
import com.larpclient.qt;
import com.larpclient.sy;
import com.larpclient.loader.features.q0.s.i;
import com.larpclient.loader.features.q0.w.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.SplittableRandom;
import java.util.function.ToIntFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public final class s {
   public static final int Z = 40;
   public static final int I = 400;
   public static final int t = 20;
   private final sy R;
   private final h6 Y;
   private final s.g L;
   private List<com.larpclient.loader.features.q0.w.s> o = List.of();
   private int k;
   private int s;
   private int h;
   private int M;
   private int f;
   private BlockPos g;
   private Vec3 l;
   private Vec3 A = Vec3.ZERO;
   private boolean w;
   private boolean J;
   private boolean a;
   private String O = "";
   private boolean i = true;
   private double K;
   private double T;
   private double X;
   private double B;
   private double d;
   private double m;
   private double H;
   private boolean E;
   private final SplittableRandom G = new SplittableRandom();
   public static final double S = 0.16;
   public static final double N = 0.18;
   public static final int r = 4;
   public static final double Q = 7.0;
   private int W;
   private int y;
   public static final double q = 3.0;
   public static final int p = 8;
   private static  String b;

   public s(sy var1, h6 var2, s.g var3) {
      this.R = var1;
      this.Y = var2;
      this.L = var3;
   }

   public void k(List<com.larpclient.loader.features.q0.w.s> var1) {
      this.M(var1, true);
   }

   public void M(List<com.larpclient.loader.features.q0.w.s> var1, boolean var2) {
      List var4;
      label14: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         this.X();
         boolean var3 = var10000;
         var4 = var1;
         if (!var3) {
            if (var1 == null) {
               var4 = List.of();
               break label14;
            }

            var4 = var1;
         }

         var4 = List.copyOf(var4);
      }

      this.o = var4;
      this.i = var2;
      this.K = 0.0;
   }

   public void U() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      Object var10000 = this;
      if (!var1) {
         if (this.o.isEmpty()) {
            return;
         }

         this.K = 0.16;
         this.T = this.G.nextDouble() * Math.PI * 2.0;
         this.X = this.G.nextDouble() * Math.PI * 2.0;
         this.B = 0.35 + this.G.nextDouble() * 0.4;
         this.d = 0.35 + this.G.nextDouble() * 0.4;
         var10000 = this.o.getLast();
      }

      com.larpclient.loader.features.q0.w.s var2 = (com.larpclient.loader.features.q0.w.s)var10000;
      boolean var3 = v(var2.x(), var2.y(), var2.z());
      this.m = var3 ? 0.0 : (this.G.nextDouble() * 2.0 - 1.0) * 0.18;
      this.H = var3 ? 0.0 : (this.G.nextDouble() * 2.0 - 1.0) * 0.18;
   }

   public boolean E() {
      return this.E;
   }

   private Vec3 c(int var1, double var2) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      com.larpclient.loader.features.q0.w.s var5 = this.o.get(var1);
      boolean var4 = (var10000 != 0);
      double var8;
      var10000 = (var8 = this.K - 0.0) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      if (!var4) {
         if (var10000 == 0) {
            return new Vec3(var5.x() + 0.5, var2, var5.z() + 0.5);
         }

         var10000 = var1;
      }

      label39: {
         label43: {
            if (!var4) {
               if (var10000 != this.o.size() - 1) {
                  break label43;
               }

               var10000 = (this.i ? 1 : 0);
            }

            if (var4) {
               break label39;
            }

            if (var10000 != 0) {
               var10000 = 1;
               break label39;
            }
         }

         var10000 = 0;
      }

      int var6 = var10000;
      return new Vec3(
         var5.x() + 0.5 + (var6 != 0 ? this.m : Math.sin(var1 * this.B + this.T) * this.K),
         var2,
         var5.z() + 0.5 + (var6 != 0 ? this.H : Math.sin(var1 * this.d + this.X) * this.K)
      );
   }

   public boolean b() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      s var10000 = this;
      if (!var1) {
         if (!this.V()) {
            return false;
         }

         var10000 = this;
      }

      return var1 ? var10000.i : !var10000.i;
   }

   public void X() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      s var10000 = this;
      if (!var1) {
         if (this.g != null) {
            qt.P(this.R);
         }

         this.o = List.of();
         this.k = this.s = this.h = this.M = 0;
         this.g = null;
         this.l = null;
         this.A = Vec3.ZERO;
         this.w = this.J = this.a = false;
         var10000 = this;
      }

      var10000.O = "";
   }

   public boolean V() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = this.k;
      if (!var1) {
         var10000 = this.k < this.o.size() ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public List<com.larpclient.loader.features.q0.w.s> q() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      s var10000 = this;
      if (!var1) {
         if (this.k >= this.o.size()) {
            return List.of();
         }

         var10000 = this;
      }

      return var10000.o.subList(this.k, this.o.size());
   }

   public BlockPos z() {
      return this.g;
   }

   public static boolean v(int var0, int var1, int var2) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      ClientLevel var4 = Minecraft.getInstance().level;
      boolean var3 = var10000;
      if (var4 == null) {
         return true;
      }

      Iterator var5 = Plane.HORIZONTAL.iterator();

      while (true) {
         if (var5.hasNext()) {
            Direction var6 = (Direction)var5.next();
            BlockPos var7 = new BlockPos(var0 + var6.getStepX(), var1, var2 + var6.getStepZ());
            ClientLevel var8 = var4;
            if (!var3) {
               var10000 = V(var4, var7);
               if (var3) {
                  break;
               }

               if (!var10000) {
                  continue;
               }

               var8 = var4;
            }

            if (!var3) {
               if (!V(var8, var7.above())) {
                  continue;
               }

               var8 = var4;
            }

            label60: {
               if (!var3) {
                  if (!V(var8, var7.below())) {
                     break label60;
                  }

                  var8 = var4;
               }

               var10000 = V(var8, var7.below(2));
               if (var3) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }
            }

            if (!var3) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   private static boolean V(Level var0, BlockPos var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      Level var10000 = var0;
      if (!var2) {
         if (!var0.hasChunkAt(var1)) {
            return false;
         }

         var10000 = var0;
      }

      boolean var3 = var10000.getBlockState(var1).getCollisionShape(var0, var1).isEmpty();
      return var2 ? var3 : var3;
   }

   public int v() {
      return this.f;
   }

   public String B() {
      return this.O;
   }

   public Vec3 c() {
      return this.A;
   }

   public boolean Y() {
      return this.w;
   }

   public boolean a() {
      return this.J;
   }

   public boolean Z() {
      return this.a;
   }

   public i X(double var1, ToIntFunction<BlockState> var3, boolean var4) {
      return this.j(var1, var3, var4, 0);
   }

   private i j(double var1, ToIntFunction<BlockState> var3, boolean var4, int var5) {
      net.minecraft.world.phys.Vec3 var35 = null;
      boolean var53 = false;
      int var82 = 0;
      double var68 = 0;
      double var71 = 0;
      s var49 = null;
      s var52 = null;
      s var55 = null;
      s var56 = null;
      double var64 = 0;
      s var65 = null;
      Vec3 var66 = null;
      com.larpclient.loader.features.q0.w.s var73 = null;
      s var75 = null;
      LocalPlayer var78 = null;
      LocalPlayer var91 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.A = Vec3.ZERO;
      boolean var6 = var10000;
      this.w = this.J = this.a = this.E = false;
      Minecraft var7 = Minecraft.getInstance();
      LocalPlayer var8 = var7.player;
      Object var44 = this;
      if (!var6) {
         if (this.k >= this.o.size()) {
            this.M();
            return ((com.larpclient.loader.features.q0.s.i)null).i;
         }

         var44 = this.o.get(this.k);
      }

      com.larpclient.loader.features.q0.w.s var9 = (com.larpclient.loader.features.q0.w.s)var44;
      Iterator var10 = var9.digs().iterator();

      label692: {
         while (true) {
            BlockPos var45;
            if (var10.hasNext()) {
               x var11 = (x)var10.next();
               var45 = new BlockPos(var11.x(), var11.y(), var11.z());
               if (!var6) {
                  BlockPos var12 = var45;
                  var45 = var12;
                  if (!var6) {
                     if (!qt.D(var12)) {
                        continue;
                     }

                     var45 = var12;
                  }

                  label698: {
                     int var47 = (var45.equals(this.g) ? 1 : 0);
                     if (!var6) {
                        if (var47 == 0) {
                           s var48 = this;
                           if (!var6) {
                              if (this.g != null) {
                                 this.f++;
                              }

                              this.g = var12;
                              var48 = this;
                           }

                           var48.h = this.M = 0;
                        }

                        var49 = this;
                        if (var6) {
                           break label698;
                        }

                        var47 = ++this.h;
                     }

                     if (var47 > 400) {
                        return this.l("could not break " + var12.toShortString());
                     }

                     var49 = this;
                  }

                  byte var13 = (byte)((byte)(qt.D(var49.R, var12, var1, true, 12.0F, var3, () -> true) ? 1 : 0) ? 1 : 0);
                  int var50 = var13;
                  if (!var6) {
                     if (var13 != 0) {
                        return ((com.larpclient.loader.features.q0.s.i)null).A;
                     }

                     if (var6) {
                        return this.l("no face of " + var12.toShortString() + " in reach");
                     }

                     var50 = ++this.M;
                  }

                  if (var50 > 20) {
                     return this.l("no face of " + var12.toShortString() + " in reach");
                  }

                  return ((com.larpclient.loader.features.q0.s.i)null).A;
               }
            } else {
               var52 = this;
               if (var6) {
                  break;
               }

               var45 = this.g;
            }

            if (var45 == null) {
               break label692;
            }

            this.f++;
            var52 = this;
            break;
         }

         var52.M();
      }

      var35 = var8.position();
      var53 = var8.onGround();
      label675:
      if (!var6) {
         if (var53 == false) {
            var53 = var8.isInWater();
            if (var6) {
               break label675;
            }

            if (var53 == false) {
               Vec3 var36 = new Vec3(var9.x() + 0.5, var35.y, var9.z() + 0.5);
               double var54 = this.K;
               double var10001 = 0.0;
               if (!var6) {
                  if (this.K > 0.0) {
                     label371: {
                        while (true) {
                           if (this.k + 1 < this.o.size()) {
                              var55 = this;
                              if (var6 || var6) {
                                 break;
                              }

                              if (this.o.get(this.k + 1).y() == this.o.get(this.k).y()) {
                                 var55 = this;
                                 if (var6) {
                                    break;
                                 }

                                 if (!this.o.get(this.k + 1).digging()) {
                                    var55 = this;
                                    var82 = this.k;
                                    if (var6) {
                                       break label371;
                                    }

                                    if (this.c(this.k + 1, var35.y).distanceToSqr(var35) <= this.c(this.k, var35.y).distanceToSqr(var35)) {
                                       this.k++;
                                       if (!var6) {
                                          continue;
                                       }
                                    }
                                 }
                              }
                           }

                           var55 = this;
                           break;
                        }

                        var82 = Math.min(this.k + 2, this.o.size() - 1);
                     }

                     var36 = var55.c(var82, var35.y);
                  }

                  var54 = var36.subtract(var35).horizontalDistanceSqr();
                  var10001 = 0.04;
               }

               if (var54 > var10001) {
                  this.A = var36.subtract(var35).multiply(1.0, 0.0, 1.0);
               }

               this.l = var35;
               return ((com.larpclient.loader.features.q0.s.i)null).v;
            }
         }

         var53 = this.k(var35);
      }

      int var37 = (var53 ? 1 : 0);

      while (true) {
         if (this.k < var37) {
            var56 = this;
            if (var6 || var6) {
               break;
            }

            if (this.P(var35, this.k, var37)) {
               this.k++;
               this.s = 0;
               if (!var6) {
                  continue;
               }
            }
         }

         var9 = this.o.get(this.k);
         var56 = this;
         break;
      }

      int var57 = var56.k;
      if (!var6) {
         var57 = var56.k == this.o.size() - 1 ? 1 : 0;
      }

      label655: {
         label705: {
            int var38 = var57;
            var57 = var38;
            if (!var6) {
               if (var38 == 0) {
                  break label705;
               }

               var57 = (this.i ? 1 : 0);
            }

            if (var6) {
               break label655;
            }

            if (var57 != 0) {
               var57 = 1;
               break label655;
            }
         }

         var57 = 0;
      }

      int var39 = var57;
      Vec3 var14 = this.c(this.k, var35.y);
      double var15 = Math.sqrt(var14.subtract(var35).horizontalDistanceSqr());
      double var96;
      var57 = (var96 = Math.abs(var35.y - var9.y()) - 0.6) == 0.0 ? 0 : (var96 < 0.0 ? -1 : 1);
      if (!var6) {
         var57 = var57 < 0 ? 1 : 0;
      }

      int var17 = var57;
      var57 = var37;
      if (!var6) {
         var57 = var37 > this.k ? 1 : 0;
      }

      int var18 = var57;
      double var97;
      var57 = (var97 = var8.getDeltaMovement().horizontalDistanceSqr() - 1.0E-4) == 0.0 ? 0 : (var97 < 0.0 ? -1 : 1);
      if (!var6) {
         var57 = var57 < 0 ? 1 : 0;
      }

      label752: {
         label639: {
            label742: {
               int var19 = var57;
               var57 = var17;
               label619:
               if (!var6) {
                  double var85;
                  label709: {
                     if (var17 != 0) {
                        label632: {
                           int var83 = var39;
                           if (!var6) {
                              if (var39 != 0) {
                                 var85 = 0.22;
                                 break label632;
                              }

                              var83 = var18;
                           }

                           var85 = var83 != 0 ? 0.7 : 0.38;
                        }

                        double var98;
                        var57 = (var98 = var15 - var85) == 0.0 ? 0 : (var98 < 0.0 ? -1 : 1);
                        if (var6) {
                           break label752;
                        }

                        if (var57 < 0) {
                           break label742;
                        }

                        var57 = var39;
                        if (var6) {
                           break label619;
                        }

                        if (var39 != 0) {
                           var57 = var19;
                           if (var6) {
                              break label619;
                           }

                           if (var19 != 0) {
                              var64 = var15;
                              var85 = 0.45;
                              if (var6) {
                                 break label709;
                              }

                              if (var15 < 0.45) {
                                 break label742;
                              }
                           }
                        }
                     }

                     var64 = var35.y;
                     if (var6) {
                        break label639;
                     }

                     var85 = var9.y() - 0.4;
                  }

                  double var99;
                  var57 = (var99 = var64 - var85) == 0.0 ? 0 : (var99 < 0.0 ? -1 : 1);
               }

               if (var57 < 0 && var9.move() != com.larpclient.loader.features.q0.w.q.u) {
                  var64 = var15;
                  if (var6) {
                     break label639;
                  }

                  if (var15 < 0.5) {
                     return this.l(b);
                  }
               }

               var64 = var15;
               break label639;
            }

            this.k++;
            this.s = 0;
            var57 = this.k;
            break label752;
         }

         double var20 = var64;
         int var22 = this.k + 1;

         label596: {
            while (true) {
               label593:
               if (var22 < this.o.size()) {
                  var65 = this;
                  if (var6) {
                     break;
                  }

                  com.larpclient.loader.features.q0.w.s var23 = this.o.get(var22 - 1);
                  com.larpclient.loader.features.q0.w.s var24 = this.o.get(var22);
                  if (!var6) {
                     if (var24.digging()) {
                        break label593;
                     }

                     var20 += Math.hypot(var24.x() - var23.x(), var24.z() - var23.z());
                     var22++;
                  }

                  if (!var6) {
                     continue;
                  }
               }

               if (var18 == 0) {
                  var66 = var14;
                  break label596;
               }

               var65 = this;
               break;
            }

            var66 = var65.c(var37, var35.y);
         }

         Vec3 var41;
         label579: {
            Vec3 var40 = var66;
            var41 = var40.subtract(var35).multiply(1.0, 0.0, 1.0);
            Vec3 var67 = var41;
            if (!var6) {
               if (var41.lengthSqr() < 1.0E-6) {
                  var68 = 0.0;
                  break label579;
               }

               var67 = var8.getDeltaMovement().multiply(1.0, 0.0, 1.0);
            }

            var68 = var67.dot(var41.normalize());
         }

         double var42;
         label573: {
            var42 = var68;
            if (var9.move() == com.larpclient.loader.features.q0.w.q.u) {
               double var100;
               var57 = (var100 = var35.y - (var9.y() - 0.4)) == 0.0 ? 0 : (var100 < 0.0 ? -1 : 1);
               if (var6) {
                  break label573;
               }

               if (var57 < 0) {
                  var57 = 1;
                  break label573;
               }
            }

            var57 = 0;
         }

         int var26;
         int var88;
         label566: {
            label565: {
               var26 = var57;
               var88 = var39;
               if (!var6) {
                  if (var39 == 0) {
                     break label565;
                  }

                  double var101;
                  var88 = (var101 = var20 - 0.9) == 0.0 ? 0 : (var101 < 0.0 ? -1 : 1);
               }

               label560:
               if (var88 < 0 && var9.move() != com.larpclient.loader.features.q0.w.q.l) {
                  var88 = var26;
                  if (!var6) {
                     if (var26 != 0) {
                        break label560;
                     }

                     var88 = var9.x();
                     if (var6) {
                        break label566;
                     }

                     var88 = (v(var88, var9.y(), var9.z()) ? 1 : 0);
                  }

                  if (var88 != 0) {
                     var88 = 1;
                     break label566;
                  }
               }
            }

            var88 = 0;
         }

         label548: {
            this.J = (var88 != 0);
            s var70 = this;
            if (!var6) {
               if (!this.i) {
                  var71 = var20 + 3.0;
                  break label548;
               }

               var70 = this;
            }

            var71 = var70.J ? var20 : var20 - 0.1;
         }

         double var27 = var71;
         int var29 = (this.Y.d(var27, var42, q7.i(this.R)) ? 1 : 0);
         var57 = var26;
         if (!var6) {
            if (var26 != 0) {
               var29 = 1;
               double var102;
               var88 = (var102 = var15 - 1.4) == 0.0 ? 0 : (var102 < 0.0 ? -1 : 1);
               if (!var6) {
                  var88 = var88 < 0 ? 1 : 0;
               }

               this.w = (var88 != 0);
            }

            var57 = (var8.isInWater() ? 1 : 0);
         }

         label743: {
            label715: {
               if (!var6) {
                  if (var57 == 0) {
                     break label743;
                  }

                  var73 = var9;
                  if (var6) {
                     break label715;
                  }

                  double var103;
                  var57 = (var103 = var9.y() - Math.floor(var35.y)) == 0.0 ? 0 : (var103 < 0.0 ? -1 : 1);
               }

               if (var57 < 0) {
                  break label743;
               }

               this.w = true;
               var73 = var9;
            }

            label529: {
               if (var73.move() != com.larpclient.loader.features.q0.w.q.p) {
                  double var104;
                  var57 = (var104 = var15 - 0.2) == 0.0 ? 0 : (var104 < 0.0 ? -1 : 1);
                  if (var6) {
                     break label529;
                  }

                  if (var57 <= 0) {
                     break label743;
                  }
               }

               var57 = var29;
            }

            label520:
            if (!var6) {
               if (var57 == 0) {
                  double var105;
                  var57 = (var105 = var15 - 0.2) == 0.0 ? 0 : (var105 < 0.0 ? -1 : 1);
                  if (var6) {
                     break label520;
                  }

                  if (var57 <= 0) {
                     var57 = 0;
                     break label520;
                  }
               }

               var57 = 1;
            }

            var29 = var57;
         }

         this.A = var29 != 0 ? var41 : Vec3.ZERO;
         byte var30 = 0;
         int var31 = this.k;

         while (true) {
            if (var31 < Math.min(this.o.size(), this.k + 3)) {
               var75 = this;
               if (var6) {
                  break;
               }

               label506: {
                  byte var76 = (byte)(this.o.get(var31).digging() ? 1 : 0);
                  if (!var6) {
                     if (var76 == 0) {
                        break label506;
                     }

                     var76 = 1;
                  }

                  var30 = var76;
               }

               var31++;
               if (!var6) {
                  continue;
               }
            }

            var75 = this;
            break;
         }

         label497: {
            label719: {
               var88 = (var4 ? 1 : 0);
               if (!var6) {
                  if (var4 == false) {
                     break label719;
                  }

                  var88 = var29;
               }

               if (!var6) {
                  if (var88 == 0) {
                     break label719;
                  }

                  var88 = (this.J ? 1 : 0);
               }

               if (!var6) {
                  if (var88 != 0) {
                     break label719;
                  }

                  var88 = var30;
               }

               if (!var6) {
                  if (var88 != 0) {
                     break label719;
                  }

                  double var106;
                  var88 = (var106 = var20 - 2.5) == 0.0 ? 0 : (var106 < 0.0 ? -1 : 1);
               }

               label720: {
                  label474:
                  if (!var6) {
                     if (var88 <= 0) {
                        var88 = (this.i ? 1 : 0);
                        if (var6) {
                           break label474;
                        }

                        if (this.i) {
                           break label719;
                        }
                     }

                     var91 = var8;
                     if (var6) {
                        break label720;
                     }

                     var88 = (var8.isInWater() ? 1 : 0);
                  }

                  if (var88 != 0) {
                     break label719;
                  }

                  var91 = var8;
               }

               var88 = var91.getFoodData().getFoodLevel();
               if (var6) {
                  break label497;
               }

               if (var88 > 6) {
                  var88 = 1;
                  break label497;
               }
            }

            var88 = 0;
         }

         label456: {
            label722: {
               var75.a = (var88 != 0);
               var88 = var29;
               if (!var6) {
                  if (var29 == 0) {
                     break label722;
                  }

                  var88 = var26;
               }

               if (!var6) {
                  if (var88 != 0) {
                     break label722;
                  }

                  var88 = var17;
               }

               label723: {
                  if (!var6) {
                     if (var88 == 0) {
                        break label722;
                     }

                     var88 = var37;
                     if (var6) {
                        break label723;
                     }

                     var88 = var37 - this.k;
                  }

                  if (var88 < 4) {
                     break label722;
                  }

                  double var107;
                  var88 = (var107 = var20 - 7.0) == 0.0 ? 0 : (var107 < 0.0 ? -1 : 1);
               }

               if (!var6) {
                  if (var88 <= 0) {
                     break label722;
                  }

                  var88 = var30;
               }

               if (var6) {
                  break label456;
               }

               if (var88 == 0) {
                  var88 = 1;
                  break label456;
               }
            }

            var88 = 0;
         }

         label424: {
            label725: {
               this.E = (var88 != 0);
               var57 = var29;
               if (!var6) {
                  if (var29 == 0) {
                     break label725;
                  }

                  var57 = var5;
               }

               if (!var6) {
                  if (var57 != 0) {
                     break label725;
                  }

                  this.W++;
                  var78 = var8;
                  if (var6) {
                     break label424;
                  }

                  var57 = (var8.isSprinting() ? 1 : 0);
               }

               if (var57 != 0) {
                  this.y++;
               }
            }

            var78 = var8;
         }

         double var43 = var78.getEyeHeight() - 0.6;
         ArrayList var33 = new ArrayList(this.o.size() - this.k);
         int var34 = this.k;

         while (true) {
            if (var34 < this.o.size()) {
               var57 = (var33.add(new Vec3(this.o.get(var34).x() + 0.5, this.o.get(var34).y() + var43, this.o.get(var34).z() + 0.5)) ? 1 : 0);
               if (var6) {
                  break;
               }

               var34++;
               if (!var6) {
                  continue;
               }
            }

            this.L.l(S(new Vec3(var35.x, var9.y() + var43, var35.z), var33, 3.0));
            var57 = var29;
            break;
         }

         label728: {
            label729: {
               label397:
               if (!var6) {
                  label395:
                  if (var57 != 0) {
                     Vec3 var80 = this.l;
                     if (!var6) {
                        if (this.l == null) {
                           break label395;
                        }

                        var80 = var35;
                     }

                     double var108;
                     var57 = (var108 = var80.distanceToSqr(this.l) - 1.0E-4) == 0.0 ? 0 : (var108 < 0.0 ? -1 : 1);
                     if (var6) {
                        break label397;
                     }

                     if (var57 < 0) {
                        this.s++;
                        if (!var6) {
                           break label729;
                        }
                     }
                  }

                  var57 = var29;
               }

               if (var6) {
                  break label728;
               }

               if (var57 != 0) {
                  this.s = 0;
               }
            }

            if (var6) {
               return this.l("movement blocked near " + BlockPos.containing(var35).toShortString());
            }

            this.l = var35;
            var57 = this.s;
         }

         if (var57 <= 40) {
            return ((com.larpclient.loader.features.q0.s.i)null).x;
         }

         return this.l("movement blocked near " + BlockPos.containing(var35).toShortString());
      }

      if (!var6) {
         if (var57 >= this.o.size()) {
            return ((com.larpclient.loader.features.q0.s.i)null).i;
         }

         var57 = var5;
      }

      return var57 < 4 ? this.j(var1, var3, (boolean)var4, var5 + 1) : ((com.larpclient.loader.features.q0.s.i)null).x;
   }

   public static Vec3 S(Vec3 var0, List<Vec3> var1, double var2) {
      int var5 = 0;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;

      Vec3 var10000;
      while (true) {
         if (var5 + 1 < var1.size()) {
            var10000 = (Vec3)var1.get(var5);
            if (var4 || var4) {
               break;
            }

            if (var10000.subtract(var0).dot(((Vec3)var1.get(var5 + 1)).subtract((Vec3)var1.get(var5))) < 0.0) {
               var5++;
               if (!var4) {
                  continue;
               }
            }
         }

         var10000 = var0;
         break;
      }

      Vec3 var6 = var10000;
      Vec3 var7 = null;
      double var8 = var2;
      Iterator var10 = var1.subList(var5, var1.size()).iterator();

      while (true) {
         if (var10.hasNext()) {
            Vec3 var11 = (Vec3)var10.next();
            Vec3 var12 = var11.subtract(var6);
            double var13 = var12.length();
            if (var4) {
               break;
            }

            double var15 = var13;
            if (!var4) {
               if (var13 < 1.0E-6) {
                  continue;
               }

               var15 = var13;
            }

            if (!var4) {
               if (var15 >= var8) {
                  return var6.add(var12.scale(var8 / var13));
               }

               var15 = var8 - var13;
            }

            var8 = var15;
            var7 = var12.scale(1.0 / var13);
            var6 = var11;
            if (!var4) {
               continue;
            }
         }

         if (var4) {
            return var7.add(var7.scale(var8));
         }

         if (var7 == null) {
            return var6;
         }
         break;
      }

      return var6.add(var7.scale(var8));
   }

   private int k(Vec3 var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      ClientLevel var3 = Minecraft.getInstance().level;
      boolean var2 = (var10000 != 0);
      com.larpclient.loader.features.q0.w.s var4 = this.o.get(this.k);
      var10000 = (var4.digging() ? 1 : 0);
      if (!var2) {
         label71:
         if (var10000 == 0) {
            label76: {
               com.larpclient.loader.features.q0.w.q var10 = var4.move();
               if (!var2) {
                  if (var10 == com.larpclient.loader.features.q0.w.q.Z) {
                     break label76;
                  }

                  var10 = var4.move();
               }

               if (var10 != com.larpclient.loader.features.q0.w.q.W) {
                  break label71;
               }
            }

            double var14;
            var10000 = (var14 = Math.abs(var1.y - var4.y()) - 0.6) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
            if (!var2) {
               if (var10000 > 0) {
                  break label71;
               }

               var10000 = this.k;
            }

            int var5 = var10000;
            int var6 = this.k + 1;

            while (true) {
               if (var6 < Math.min(this.o.size(), this.k + 1 + 8)) {
                  com.larpclient.loader.features.q0.w.s var7 = this.o.get(var6);
                  var10000 = (var7.digging() ? 1 : 0);
                  if (var2 || var2) {
                     break;
                  }

                  if (var10000 == 0) {
                     var10000 = var7.y();
                     if (var2) {
                        break;
                     }

                     label53:
                     if (var10000 == var4.y()) {
                        label51: {
                           com.larpclient.loader.features.q0.w.s var13 = var7;
                           if (!var2) {
                              if (var7.move() == com.larpclient.loader.features.q0.w.q.Z) {
                                 break label51;
                              }

                              var13 = var7;
                           }

                           if (var13.move() != com.larpclient.loader.features.q0.w.q.W) {
                              break label53;
                           }
                        }

                        Vec3 var8 = this.c(var6, 0.0);
                        if (!var2) {
                           if (!X(var3, var1, var8.x, var8.z, var4.y())) {
                              break label53;
                           }

                           var5 = var6++;
                        }

                        if (!var2) {
                           continue;
                        }
                     }
                  }
               }

               var10000 = var5;
               break;
            }

            return var10000;
         }

         var10000 = this.k;
      }

      return var10000;
   }

   private boolean P(Vec3 var1, int var2, int var3) {
      com.larpclient.loader.features.q0.w.s var5 = this.o.get(var2);
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      com.larpclient.loader.features.q0.w.s var6 = this.o.get(var3);
      boolean var4 = (var10000 != 0);
      double var7 = Math.hypot(var6.x() - var5.x(), var6.z() - var5.z());
      double var9 = Math.hypot(var6.x() + 0.5 - var1.x, var6.z() + 0.5 - var1.z);
      double var12;
      var10000 = (var12 = var9 - (var7 + 0.05)) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      if (!var4) {
         var10000 = var10000 <= 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public static boolean X(Level var0, Vec3 var1, double var2, double var4, int var6) {
      double var8 = var2 - var1.x;
      boolean var7 = com.larpclient.loader.features.q0.a.bP;
      double var10 = var4 - var1.z;
      double var12 = Math.hypot(var8, var10);
      double var10000 = var12;
      if (!var7) {
         if (var12 < 1.0E-6) {
            return true;
         }

         var10000 = -var10 / var12 * 0.31;
      }

      double var14 = var10000;
      double var16 = var8 / var12 * 0.31;
      MutableBlockPos var18 = new MutableBlockPos();
      double var19 = 0.0;

      while (var19 <= var12) {
         double var21 = var1.x + var8 * var19 / var12;
         double var23 = var1.z + var10 * var19 / var12;
         if (var7) {
            return true;
         }

         int var25 = -1;

         label83:
         while (true) {
            if (var25 <= 1) {
               int var26 = (int)Math.floor(var21 + var14 * var25);
               var10000 = Math.floor(var23 + var16 * var25);
               if (var7) {
                  break;
               }

               int var27 = (int)var10000;
               int var28 = 0;

               while (var28 <= 1) {
                  if (var7) {
                     continue label83;
                  }

                  BlockState var29 = var0.getBlockState(var18.set(var26, var6 + var28, var27));
                  boolean var33 = var29.getCollisionShape(var0, var18).isEmpty();
                  if (var7) {
                     return var33;
                  }

                  if (!var33) {
                     return false;
                  }

                  boolean var35 = var29.getFluidState().isEmpty();
                  if (var7) {
                     return var35;
                  }

                  if (!var35) {
                     return false;
                  }

                  var28++;
                  if (var7) {
                     break;
                  }
               }

               BlockState var30 = var0.getBlockState(var18.set(var26, var6 - 1, var27));
               boolean var34 = var30.getCollisionShape(var0, var18).isEmpty();
               if (var7) {
                  return var34;
               }

               if (var34) {
                  return false;
               }

               boolean var36 = var30.is(Blocks.MAGMA_BLOCK);
               if (var7) {
                  return var36;
               }

               if (var36) {
                  return false;
               }

               var25++;
               if (!var7) {
                  continue;
               }
            }

            var10000 = var19 + 0.25;
            break;
         }

         var19 = var10000;
         if (var7) {
            break;
         }
      }

      return true;
   }

   public double p() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      s var10000 = this;
      if (!var1) {
         if (this.W == 0) {
            return 0.0;
         }

         var10000 = this;
      }

      return (double)var10000.y / this.W;
   }

   private i l(String var1) {
      this.M();
      this.O = var1;
      this.A = Vec3.ZERO;
      return ((com.larpclient.loader.features.q0.s.i)null).k;
   }

   private void M() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      s var10000 = this;
      if (!var1) {
         if (this.g != null) {
            qt.P(this.R);
         }

         this.g = null;
         var10000 = this;
      }

      var10000.h = this.M = 0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public interface g {
      void l(Vec3 var1);
   }

   public enum i { A, i, k, v, x }
}
