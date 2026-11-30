package com.larpclient.module;

import com.larpclient.b8;
import com.larpclient.gb;
import com.larpclient.h0;
import com.larpclient.mk;
import com.larpclient.pt;
import com.larpclient.rg;
import com.larpclient.sd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.gizmos.GizmoProperties;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

public final class g {
   private static Object X;
   private static int I;
   private static long S;
   private static AABB M;
   private static double q;
   private static double n;
   private static boolean N;
   private static rg.g x;
   private static int f;
   private static Vec3 R;
   private static final double B = 0.25;
   private static double j;
   private static  String[] a;
   private static  String[] b;

   public static void K() {
      LevelRenderEvents.BEFORE_GIZMOS.register(g::T);
   }

   private static void T(LevelRenderContext var0) {
      com.larpclient.module.v6 var16 = null;
      boolean var10000 = v6.q;
      v6 var2 = v6.t();
      Minecraft var3 = Minecraft.getInstance();
      boolean var1 = var10000;
      v6 var13 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var13 = var2;
      }

      if (var13.isOperational()) {
         Minecraft var14 = var3;
         if (!var1) {
            if (var3.player == null) {
               return;
            }

            var14 = var3;
         }

         if (!var1) {
            if (var14.gui.screen() != null) {
               return;
            }

            var14 = var3;
         }

         if (!var1) {
            if (var14.gameRenderer.gameRenderState().guiRenderState.isHudHidden) {
               return;
            }

            var14 = var3;
         }

         label80: {
            float var4 = var14.getDeltaTracker().getGameTimeDeltaPartialTick(false);
            v6 var15 = var2;
            if (!var1) {
               if (!var2.h$Z()) {
                  break label80;
               }

               var15 = var2;
            }

            double var5 = x(var15.Y(), pt.U());
            int var7 = N(var2.O() - var5);
            Vec3 var8 = var3.player.getPosition(var4).add(0.0, 0.12, 0.0);
            double var9 = var3.player.getYRot() - var2.M$D() / 2.0;
            int var11 = Math.max(8, (int)Math.ceil(var2.M$D() / 6.0));
            int var12 = 0;

            label49: {
               while (var12 < var11) {
                  var16 = var2;
                  if (var1) {
                     break label49;
                  }

                  z(var2, D(var8, var9 + (var2.M() ? 1 : 0) * var12 / var11, var5), D(var8, var9 + (var2.M() ? 1 : 0) * (var12 + 1) / var11, var5), var7, var2.c$F());
                  var12++;
                  if (var1) {
                     break;
                  }
               }

               var16 = var2;
            }

            label39: {
               if (!var1) {
                  if (!(var16.M$D() < 360.0)) {
                     break label39;
                  }

                  z(var2, var8, D(var8, var9, var5), var7, var2.c$F());
                  var16 = var2;
               }

               z(var16, var8, D(var8, var9 + var2.M$D(), var5), var7, var2.c$F());
            }

            if (!var1) {
               return;
            }
         }

         j = Double.NaN;
      }
   }

   public static double x(double var0, double var2) {
      boolean var4 = v6.q;
      double var10000 = var0;
      if (!var4) {
         if (!Double.isFinite(var0)) {
            j = Double.NaN;
            return Double.NaN;
         }

         var10000 = j;
      }

      if (!var4) {
         label28:
         if (Double.isFinite(var10000)) {
            var10000 = var0;
            if (!var4) {
               if (var0 <= j) {
                  break label28;
               }

               var10000 = 1.0 - Math.exp(-Math.max(0.0, var2) * 12.0);
            }

            double var5 = var10000;
            j = Math.min(var0, j + (var0 - j) * var5);
            return j;
         }

         var10000 = j = var0;
      }

      return var10000;
   }

   public static int N(double var0) {
      boolean var10000 = v6.q;
      int var3 = gb.o(mk.W, -1, 0.3);
      boolean var2 = var10000;
      double var6 = var0;
      if (!var2) {
         if (var0 <= 0.005) {
            return var3;
         }

         var6 = 0.35 + 0.65 * Math.clamp(var0 / 0.25, 0.0, 1.0);
      }

      double var4 = var6;
      return gb.o(var3, -19641, var4);
   }

   public static void W() {
      int var10000 = (v6.q ? 1 : 0);
      v6 var1 = v6.t();
      boolean var0 = (boolean)(var10000 != 0);
      Minecraft var2 = Minecraft.getInstance();
      if (!var0) {
         label77: {
            if (var1 != null) {
               var10000 = var1.j();
               if (var0) {
                  break label77;
               }

               label74:
               if (var10000 != 0) {
                  Minecraft var6 = var2;
                  if (!var0) {
                     if (var2.level == null) {
                        break label74;
                     }

                     var6 = var2;
                  }

                  if (!var0) {
                     if (var6.player == null) {
                        break label74;
                     }

                     var6 = var2;
                  }

                  if (!var0) {
                     if (var6.gui.screen() != null) {
                        break label74;
                     }

                     var6 = var2;
                  }

                  var10000 = (var6.gameRenderer.gameRenderState().guiRenderState.isHudHidden ? 1 : 0);
                  if (var0) {
                     break label77;
                  }

                  if (var10000 == 0) {
                     label83: {
                        X(var1, var2);
                        String var3 = var1.O$String();
                        String var7 = var3;
                        String var10001 = "Valid attack ray";
                        if (!var0) {
                           if (var3.equals(var10001)) {
                              var10000 = gb.o(mk.W, -8327246, 0.35);
                              break label83;
                           }

                           var7 = var3;
                           var10001 = "Outside reach";
                        }

                        var10000 = (var7.equals(var10001) ? 1 : 0);
                        if (!var0) {
                           if (var10000 != 0) {
                              var10000 = gb.o(mk.W, -1277295, 0.55);
                              break label83;
                           }

                           var10000 = mk.W;
                        }

                        var10000 = gb.o(var10000, -12672, 0.5);
                     }

                     label41: {
                        int var4 = var10000;
                        var10000 = f;
                        if (!var0) {
                           if (f == 0) {
                              var10000 = var4;
                              break label41;
                           }

                           var10000 = f;
                        }

                        var10000 = gb.o(var10000, var4, 1.0 - Math.exp(-pt.U() * 9.0));
                     }

                     f = var10000;
                     return;
                  }
               }
            }

            x = null;
            X = null;
            var10000 = (byte)0;
         }

         f = var10000;
      }
   }

   private static void X(v6 var0, Minecraft var1) {
      double var18 = 0;
      AABB var4;
      label76: {
         boolean var2;
         LivingEntity var3;
         double var5;
         double var7;
         long var9;
         label73: {
            var3 = var0.J();
            int var10000 = (v6.q ? 1 : 0);
            var4 = var3.getBoundingBox();
            var5 = var0.Y();
            var2 = (boolean)(var10000 != 0);
            var7 = var1.player.getEyeHeight();
            var9 = var1.level.getGameTime();
            var10000 = (boolean)x;
            if (!var2) {
               if (x == null) {
                  break label73;
               }

               var10000 = ((boolean)X ? 1 : 0);
            }

            label68:
            if (var10000 == var1.level) {
               var10000 = I;
               if (!var2) {
                  if (I != var3.getId()) {
                     break label68;
                  }

                  long var21;
                  var10000 = (var21 = S - var9) == 0L ? 0 : (var21 < 0L ? -1 : 1);
               }

               if (!var2) {
                  if (var10000 != 0) {
                     break label68;
                  }

                  var10000 = (var4.equals(M) ? 1 : 0);
               }

               label78: {
                  if (!var2) {
                     if (var10000 == 0) {
                        break label68;
                     }

                     var18 = q;
                     if (var2) {
                        break label78;
                     }

                     double var22;
                     var10000 = (var22 = q - var5) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                  }

                  if (var10000 != 0) {
                     break label68;
                  }

                  var18 = n;
               }

               double var23;
               var10000 = (var23 = var18 - var7) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
               if (!var2) {
                  if (var10000 != 0) {
                     break label68;
                  }

                  var10000 = (N ? 1 : 0);
               }

               if (var10000 == var0.p()) {
                  break label76;
               }
            }
         }

         int var20;
         label38: {
            label37: {
               HashMap var11 = new HashMap();
               double var12 = var3.getY();
               CollisionContext var14 = CollisionContext.of(var1.player);
               rg.z var15 = (var5x, var7x) -> {
                  int var9x = (int)Math.floor(var5x);
                  int var10 = (int)Math.floor(var7x);
                  long var11x = BlockPos.asLong(var9x, 0, var10);
                  List var13 = var11.computeIfAbsent(var11x, var6 -> {
                     boolean var10000x = v6.q;
                     ArrayList var8 = new ArrayList();
                     boolean var7xx = var10000x;
                     int var9xx = (int)Math.floor(var12 - 2.5);

                     while (var9xx <= Math.ceil(var12 + 3.1)) {
                        label34: {
                           label42: {
                              BlockPos var10x = new BlockPos(var9x, var9xx, var10);
                              ClientLevel var13x = var1.level;
                              if (!var7xx) {
                                 if (!var1.level.hasChunkAt(var10x)) {
                                    break label42;
                                 }

                                 var13x = var1.level;
                              }

                              for (AABB var12x : var13x.getBlockState(var10x).getCollisionShape(var1.level, var10x, var14).toAabbs()) {
                                 if (var7xx) {
                                    break label34;
                                 }

                                 var8.add(var12x.move(var9x, var9xx, var10));
                                 if (var7xx) {
                                    break;
                                 }
                              }
                           }

                           var9xx++;
                        }

                        if (var7xx) {
                           break;
                        }
                     }

                     return var8;
                  });
                  return rg.b(var13, var5x, var7x, var12);
               };
               x = rg.L(var4, var5, var7, var15, var0.p$Z());
               if (X == var1.level) {
                  var20 = I;
                  if (var2) {
                     break label38;
                  }

                  if (I == var3.getId()) {
                     break label37;
                  }
               }

               f = 0;
            }

            X = var1.level;
            I = var3.getId();
            S = var9;
            M = var4;
            q = var5;
            n = var7;
            var20 = var0.p();
         }

         N = (boolean)(var20 != 0);
      }

      R = var4.getCenter();
   }

   public static boolean U() {
      boolean var10000 = v6.q;
      v6 var1 = v6.t();
      boolean var0 = var10000;
      rg.g var2 = x;
      if (!var0) {
         if (x == null) {
            return false;
         }

         var2 = x;
      }

      if (!var2.outline().isEmpty()) {
         v6 var3 = var1;
         if (!var0) {
            if (var1 == null) {
               return false;
            }

            var3 = var1;
         }

         var10000 = var3.D();
         if (var0) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public static void V(sd var0, boolean var1) {
      com.larpclient.module.v6 var52 = null;
      double var56 = 0;
      int var10000 = (v6.q ? 1 : 0);
      v6 var3 = v6.t();
      boolean var2 = (boolean)(var10000 != 0);
      if (x != null && var3 != null) {
         label151: {
            label150: {
               var10000 = (var1 ? 1 : 0);
               if (!var2) {
                  if ((var1 ? 1 : 0) == 0) {
                     break label150;
                  }

                  var52 = var3;
                  if (var2) {
                     break label151;
                  }

                  var10000 = (var3.D() ? 1 : 0);
               }

               if (var10000 == 0) {
                  return;
               }
            }

            var52 = var3;
         }

         double var4 = var52.y() * ((var1 ? 1 : 0) != 0 ? 0.65 : 1.0);
         double var6 = var3.N() * 0.035;
         double var8 = var3.C$Z() ? pt.S() : 0.0;
         var0.blend(h0.q.q);
         Iterator var10 = x.outline().iterator();

         label135: {
            label134:
            while (true) {
               if (var10.hasNext()) {
                  rg.p var11 = (rg.p)var10.next();
                  Vec3 var12 = var11.from();
                  Vec3 var13 = var11.to();
                  int var14 = K(var12, var8, var4, var3.C$Z());
                  int var15 = K(var13, var8, var4, var3.C$Z());
                  var0.n(var12.x, var12.y, var12.z, var13.x, var13.y, var13.z, var6, var6, var14, var15);
                  if (var2) {
                     break;
                  }

                  if (!var2) {
                     continue;
                  }
               }

               var10000 = var3.C();
               if (var2) {
                  break label135;
               }

               if (var10000 != 0) {
                  int var43 = 0;

                  while (var43 < 3) {
                     double var54 = var8 * 0.55;
                     double var10001 = var43 * Math.PI * 2.0 / 3.0;

                     double var17;
                     Vec3 var19;
                     label113:
                     while (true) {
                        double var45 = var54 + var10001;
                        double var48 = Math.cos(var45);
                        if (var2) {
                           break label134;
                        }

                        double var49 = Math.sin(var45);
                        var17 = Double.POSITIVE_INFINITY;
                        var19 = null;
                        Iterator var20 = x.outline().iterator();

                        while (true) {
                           if (!var20.hasNext()) {
                              break label113;
                           }

                           rg.p var21 = (rg.p)var20.next();
                           Vec3 var22 = var21.from();
                           Vec3 var23 = var21.to();
                           double var24 = var22.x - R.x;
                           double var26 = var22.z - R.z;
                           double var28 = var23.x - var22.x;
                           var54 = var23.z;
                           var10001 = var22.z;
                           if (var2) {
                              break;
                           }

                           label108: {
                              double var30 = var23.z - var22.z;
                              double var32 = var28 * var49 - var30 * var48;
                              double var55 = Math.abs(var32);
                              if (!var2) {
                                 if (var55 < 1.0E-8) {
                                    var56 = 0.5;
                                    break label108;
                                 }

                                 var55 = (var26 * var48 - var24 * var49) / var32;
                              }

                              var56 = Math.clamp(var55, 0.0, 1.0);
                           }

                           double var34 = var56;
                           Vec3 var36 = var22.lerp(var23, var34);
                           double var37 = var36.x - R.x;
                           double var39 = var36.z - R.z;
                           double var57 = var37 * var48 + var39 * var49;
                           if (!var2) {
                              if (var57 <= 0.0) {
                                 continue;
                              }

                              var57 = Math.abs(var37 * var49 - var39 * var48);
                           }

                           label101: {
                              double var41 = var57;
                              if (!var2) {
                                 if (!(var41 < var17)) {
                                    break label101;
                                 }

                                 var17 = var41;
                              }

                              var19 = var36;
                           }

                           if (var2) {
                              break label113;
                           }
                        }
                     }

                     label121:
                     if (var19 != null) {
                        double var59;
                        var10000 = (var59 = var17 - 0.08) == 0.0 ? 0 : (var59 < 0.0 ? -1 : 1);
                        if (!var2) {
                           if (var10000 >= 0) {
                              break label121;
                           }

                           var10000 = gb.b(gb.o(f, -1, 0.65), var4);
                        }

                        int var50 = var10000;
                        var0.q(var19.x, var19.y + 0.018, var19.z, var6 * 1.6, var8 * 0.6, gb.b(var50, 0.45), b8.y.e, 0.0, 0.0, 0.0);
                        var0.b(var19.x, var19.y + 0.018, var19.z, var6 * 0.6, var8 * 0.6, var50);
                     }

                     var43++;
                     if (var2) {
                        break;
                     }
                  }
               }

               var0.blend(h0.q.m);
               break;
            }

            var10000 = (var1 ? 1 : 0);
         }

         if (!var2) {
            if (var10000 != 0) {
               return;
            }

            var10000 = gb.b(f, var4 * 0.065);
         }

         int var44 = var10000;

         for (rg.c var47 : x.fill()) {
            v(var0, var47.a(), var44);
            v(var0, var47.b(), var44);
            v(var0, var47.c(), var44);
            v(var0, var47.c(), var44);
            if (var2) {
               break;
            }
         }
      }
   }

   private static void v(sd var0, Vec3 var1, int var2) {
      var0.vertex(var1.x, var1.y, var1.z, var2);
   }

   private static int K(Vec3 var0, double var1, double var3, boolean var5) {
      double var6 = Math.atan2(var0.z - R.z, var0.x - R.x);
      double var8 = var5 ? Math.pow(0.5 + 0.5 * Math.cos(var6 * 3.0 - var1 * 1.65), 12.0) : 0.0;
      return gb.b(gb.o(f, -1, 0.15 + var8 * 0.55), var3 * (0.65 + var8 * 0.35));
   }

   private static void z(v6 var0, Vec3 var1, Vec3 var2, int var3, float var4) {
      GizmoProperties var5 = Gizmos.line(var1, var2, var3 | 0xFF000000, var4);
      if (var0.a()) {
         var5.setAlwaysOnTop();
      }
   }

   private static Vec3 D(Vec3 var0, double var1, double var3) {
      double var5 = Math.toRadians(var1);
      return var0.add(-Math.sin(var5) * var3, 0.0, Math.cos(var5) * var3);
   }

   private g() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
