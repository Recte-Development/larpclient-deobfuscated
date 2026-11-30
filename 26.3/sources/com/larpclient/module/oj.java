package com.larpclient.module;

import com.larpclient.g5;
import com.larpclient.gb;
import com.larpclient.gk;
import com.larpclient.gr;
import com.larpclient.gw;
import com.larpclient.kk;
import com.larpclient.mk;
import com.larpclient.p1;
import com.larpclient.p9;
import com.larpclient.pm;
import com.larpclient.qo;
import com.larpclient.sa;
import com.larpclient.sk;
import com.mojang.blaze3d.platform.Window;
import java.util.Locale;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.util.Util;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;

public final class oj extends Module {
   private static oj u;
   private final i F = this.addSetting(new i(b(13999, -29799), b(13972, 32208), b(13998, 6967), b(13998, 6967), b(13992, 15321)));
   private final z q = this.addSetting(new z(b(14014, -22013), b(14001, -27018), 15.0, 4.0, 48.0, 1.0));
   private final z G = this.addSetting(new z(b(13993, -16344), b(14015, -13077), 50.0, 30.0, 90.0, 1.0));
   private final z o = this.addSetting(new z(b(14008, 15188), b(13968, -19306), 1.5, 0.5, 4.0, 0.1));
   private static final double n = 0.5;
   private static final double E = 16.0;
   private static final long y = 50000000L;
   private static final long p = 250L;
   private static final int h = 76;
   private static final int d = 6;
   private static final int l = 9;
   private static final int W = 16;
   private static final int C = 9;
   private static final int z = 16;
   private static final int c = 22;
   private sa.m j;
   private Object L;
   private p1 K;
   private p1 b;
   private Vec3 S;
   private boolean N;
   private double V;
   private double D;
   private int B;
   private double J;
   private double T;
   private long I;
   private int w = -1;
   private oj.j Y;
   private final sk P = new sk(0.0);
   private final sk m = new sk(0.0);
   private double e = 1.0;
   private long r;
   private static  String[] a;
   private static  String[] f;

   public oj() {
      super(b(13975, 24681), b(14007, 13294), Category.RENDER, -1);
      u = this;
   }

   public static oj R() {
      return u;
   }

   @Override
   public String getDisplayName() {
      return b(14011, 13308);
   }

   private boolean X() {
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      if (this.isRuntimeActive()) {
         Minecraft var3 = var2;
         if (!var1) {
            if (var2.player == null) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (var3.level == null) {
               return false;
            }

            var3 = var2;
         }

         var10000 = var3.gameRenderer.mainCamera().isInitialized();
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   private boolean K() {
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.gui.screen() != null) {
            return false;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.gui.overlay() != null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.mouseHandler.isMouseGrabbed();
      return var1 ? var10000 : var10000;
   }

   private double j(p1 var1) {
      double[] var2 = var1.w$D();
      return this.o.getValue() / Math.max(1.0, var2[3] - var2[1]);
   }

   private gr.j V(p1 var1, sa.m var2) {
      Camera var3 = getMc().gameRenderer.mainCamera();
      Vec3 var4 = var3.position();
      return sa.c(
         var2,
         this.j(var1),
         var1.width / 2.0,
         var1.height / 2.0,
         var4.x,
         var4.y,
         var4.z,
         var3.getViewRotationProjectionMatrix(new Matrix4f()),
         var1.width,
         var1.height
      );
   }

   private static double T(p1 var0, gr.j var1) {
      double var12 = 0;
      boolean var10000 = wm.h;
      double[] var3 = var0.w$D();
      boolean var2 = var10000;
      double[] var4 = var1.bounds(var3[0], var3[1], var3[2], var3[3]);
      double var11 = var4[0];
      if (!var2) {
         if (var11 == -10000.0) {
            return 0.0;
         }

         var11 = getMc().gameRenderer.mainCamera().getFov();
      }

      label46: {
         label50: {
            double var5 = var11;
            double var7 = ((Integer)getMc().options.fov().get()).intValue();
            var12 = var5;
            double var10001 = 1.0;
            if (!var2) {
               if (!(var5 > 1.0)) {
                  break label50;
               }

               var12 = var5;
               var10001 = 179.0;
            }

            label51: {
               if (!var2) {
                  if (!(var12 < var10001)) {
                     break label50;
                  }

                  var12 = var7;
                  if (var2) {
                     break label51;
                  }

                  var10001 = 1.0;
               }

               if (!(var12 > var10001)) {
                  break label50;
               }

               var12 = var7;
            }

            if (var2) {
               break label46;
            }

            if (var12 < 179.0) {
               var12 = Math.tan(Math.toRadians(var5) / 2.0) / Math.tan(Math.toRadians(var7) / 2.0);
               break label46;
            }
         }

         var12 = 1.0;
      }

      double var9 = var12;
      return (var4[3] - var4[1]) / Math.max(1, var0.height) * var9;
   }

   private double Z() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.F.b(b(13998, 6967))) {
            return 16.0;
         }

         var10000 = this.q.getValue();
      }

      return Math.clamp((Double)var10000 - 1.0, 0.5, 16.0);
   }

   public static boolean N(p1 var0) {
      oj var2 = u;
      boolean var1 = wm.h;
      oj var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var3 = var10000.b(var0);
      return var1 ? var3 : var3;
   }

   private boolean b(p1 var1) {
      com.larpclient.p1 var5 = null;
      com.larpclient.module.oj var6 = null;
      boolean var2 = wm.h;
      boolean var10000 = this.X();
      if (!var2) {
         if (var10000) {
            label41: {
               label42: {
                  Screen var4 = var1;
                  if (!var2) {
                     if (var1 == this.K) {
                        return true;
                     }

                     var5 = var1;
                     if (var2) {
                        break label42;
                     }

                     var4 = var1.D();
                  }

                  if (var4 != null) {
                     return false;
                  }

                  var6 = this;
                  if (var2) {
                     break label41;
                  }

                  var5 = this.K;
               }

               if (var5 != null) {
                  this.j(b(13989, 25727));
               }

               this.b = null;
               this.K = var1;
               var6 = this;
            }

            var6.I();
            Window var3 = getMc().getWindow();
            var1.init(var3.getGuiScaledWidth(), var3.getGuiScaledHeight());
            this.J(var1);
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   private void J(p1 var1) {
      java.lang.String var11 = null;
      boolean var10000 = wm.h;
      Camera var3 = getMc().gameRenderer.mainCamera();
      boolean var2 = var10000;
      Vec3 var4 = var3.position();
      sa.m var5 = sa.T(var4.x, var4.y, var4.z, var3.yRot(), var3.xRot(), 1.0);
      double var6 = T(var1, this.V(var1, var5));
      double var10 = var6;
      if (!var2) {
         var10 = var6 > 0.0 ? Math.clamp(var6 / (this.G.getValue() / 100.0), 0.5, 16.0) : 2.0;
      }

      String var12;
      String var10001;
      Object[] var10002;
      label21: {
         double var8 = var10;
         this.j = sa.T(var4.x, var4.y, var4.z, var3.yRot(), var3.xRot(), var8);
         this.L = getMc().level;
         this.S = var4;
         this.P.r(1.0);
         this.e = 1.0;
         this.r = 0L;
         var11 = b(14006, -26178);
         var10001 = b(13995, -29193);
         var10002 = new Object[]{M(var8), Math.round(this.j.yaw()), Math.round(this.j.pitch()), null};
         Object var10005 = this.F;
         if (!var2) {
            if (!this.F.b(b(13998, 6967))) {
               var12 = b(13997, -19337);
               break label21;
            }

            var10005 = this.q.getValue();
         }

         var12 = "closes beyond " + ((Double)var10005).intValue() + " blocks";
      }

      var10002[3] = var12;
      gw.a(var11, var10001, var10002);
   }

   private double Q() {
      if (this.j == null) {
         return 0.0;
      }

      Vec3 var1 = getMc().gameRenderer.mainCamera().position();
      return this.j.distance(var1.x, var1.y, var1.z);
   }

   private static String M(double var0) {
      return String.format(Locale.ROOT, b(13991, -20708), var0);
   }

   public static boolean s() {
      oj var1 = u;
      boolean var0 = wm.h;
      oj var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (var10000.K == null) {
            return false;
         }

         var10000 = var1;
      }

      boolean var2 = var10000.X();
      return var0 ? var2 : var2;
   }

   public static boolean J() {
      oj var1 = u;
      boolean var0 = wm.h;
      oj var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (var10000.K == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.X()) {
            return false;
         }

         gw.a(b(14006, -26178), b(14000, 14967));
         var10000 = var1;
      }

      var10000.K.onClose();
      return true;
   }

   public static boolean i(p1 var0) {
      oj var2 = u;
      boolean var1 = wm.h;
      oj var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var3 = var10000.K(var0);
      return var1 ? var3 : var3;
   }

   private boolean K(p1 var1) {
      boolean var2 = wm.h;
      p1 var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 != this.K) {
            return false;
         }

         this.K = null;
         this.b = var1;
         this.I();
         var10000 = var1;
      }

      var10000.removed();
      gw.a(b(14006, -26178), b(13973, -16845), M(this.Q()));
      return true;
   }

   private void j(String var1) {
      boolean var2 = wm.h;
      p1 var3 = this.K;
      if (!var2) {
         this.K = this.b = null;
         this.I();
         this.j = null;
         this.L = null;
         this.S = null;
         if (var3 == null) {
            return;
         }

         gw.a(b(14006, -26178), b(13990, 4082), var1);

         try {
            var3.removed();
         } catch (RuntimeException var5) {
            gw.b(b(14006, -26178), b(13974, 25544), var1, var5.toString());
         }
      }
   }

   private void I() {
      this.B = 0;
      this.Y = null;
      this.N = false;
   }

   @Override
   public void onTick() {
      p1 var2 = this.K;
      boolean var1 = wm.h;
      if (var2 != null) {
         oj var10000 = this;
         if (!var1) {
            label57:
            if (this.X()) {
               var10000 = this;
               if (!var1) {
                  if (this.L != getMc().level) {
                     break label57;
                  }

                  var2.tick();
                  var10000 = this;
               }

               if (!var1) {
                  if (var10000.K != var2) {
                     return;
                  }

                  var10000 = this;
               }

               if (!var1) {
                  if (!var10000.F.b(b(14010, -6177))) {
                     return;
                  }

                  var10000 = this;
               }

               if (!var1) {
                  if (var10000.Y != null) {
                     return;
                  }

                  var10000 = this;
               }

               double var3 = var10000.Q();
               if (!var1) {
                  if (var3 <= this.q.getValue()) {
                     return;
                  }

                  gw.a(b(13985, 17683), b(13986, 124), M(var3), this.q.getValue().intValue());
                  var2.onClose();
               }

               return;
            }

            var10000 = this;
         }

         var10000.j(b(14012, -4132));
      }
   }

   public static void x(GuiGraphicsExtractor var0, float var1) {
      oj var3 = u;
      boolean var2 = wm.h;
      oj var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var10000 = var3;
      }

      var10000.j(var0, var1);
   }

   private void j(GuiGraphicsExtractor var1, float var2) {
      com.larpclient.module.oj var21 = null;
      int var23 = 0;
      net.minecraft.client.Minecraft var24 = null;
      com.larpclient.module.oj var25 = null;
      com.larpclient.module.oj var26 = null;
      int var28 = 0;
      int var34 = 0;
      com.larpclient.module.oj var30 = null;
      boolean var3;
      p1 var20;
      label324: {
         var3 = wm.h;
         oj var10000 = this;
         if (!var3) {
            this.N = false;
            if (this.K != null) {
               var20 = this.K;
               break label324;
            }

            var10000 = this;
         }

         var20 = var10000.b;
      }

      p1 var4 = var20;
      if (var4 != null) {
         Minecraft var5 = getMc();
         var21 = this;
         label317:
         if (!var3) {
            if (this.X()) {
               var21 = this;
               if (var3) {
                  break label317;
               }

               if (this.j != null) {
                  var21 = this;
                  if (var3) {
                     break label317;
                  }

                  if (this.L == var5.level) {
                     var20 = var4;
                     label306:
                     if (!var3) {
                        if (var4 == this.b) {
                           var20 = var4;
                           if (var3) {
                              break label306;
                           }

                           if (var4.M()) {
                              this.b = null;
                              return;
                           }
                        }

                        var20 = var4;
                     }

                     label329: {
                        label330: {
                           label331: {
                              if (!var3) {
                                 if (var20.width == var1.guiWidth()) {
                                    var23 = var4.height;
                                    if (var3) {
                                       break label330;
                                    }

                                    if (var4.height == var1.guiHeight()) {
                                       break label331;
                                    }
                                 }

                                 var20 = var4;
                              }

                              if (!var3) {
                                 if (var20 != this.K) {
                                    this.b = null;
                                    return;
                                 }

                                 var20 = var4;
                              }

                              var20.init(var1.guiWidth(), var1.guiHeight());
                              gw.a(b(14006, -26178), b(14002, 25428), var4.width, var4.height);
                           }

                           var24 = var5;
                           if (var3) {
                              break label329;
                           }

                           var23 = (var5.gameRenderer.gameRenderState().guiRenderState.isHudHidden ? 1 : 0);
                        }

                        if (var23 != 0) {
                           return;
                        }

                        var24 = var5;
                     }

                     if (!var3) {
                        if (var24.gui.screen() instanceof pm) {
                           return;
                        }

                        var24 = var5;
                     }

                     Vec3 var6;
                     label332: {
                        label274: {
                           var6 = var24.gameRenderer.mainCamera().position();
                           if (!var3) {
                              if (this.F.b(b(13984, -14559))) {
                                 var25 = this;
                                 if (var3) {
                                    break label274;
                                 }

                                 if (this.S != null) {
                                    var25 = this;
                                    if (var3) {
                                       break label274;
                                    }

                                    if (this.Y == null) {
                                       this.j = new sa.m(
                                          this.j.x() + var6.x - this.S.x,
                                          this.j.y$D() + var6.y - this.S.y,
                                          this.j.z() + var6.z - this.S.z,
                                          this.j.yaw(),
                                          this.j.pitch()
                                       );
                                    }
                                 }
                              }

                              var26 = this;
                              if (var3) {
                                 break label332;
                              }

                              this.S = var6;
                           }

                           var25 = this;
                        }

                        if (var25.Y != null) {
                           this.M(var4);
                        }

                        var26 = this;
                     }

                     if (!var3) {
                        if (!var26.j.faces(var6.x, var6.y, var6.z)) {
                           this.P.r(0.0);
                           return;
                        }

                        var26 = this;
                     }

                     gr.j var7 = var26.V(var4, this.j);
                     double[] var8 = var4.w$D();
                     double[] var9 = var7.bounds(0.0, 0.0, var4.width, Math.max(var4.height, var8[3] + 24.0));
                     if (!var3) {
                        label256:
                        if (!(var9[2] < 0.0)) {
                           double var27 = var9[3];
                           if (!var3) {
                              if (var27 < 0.0) {
                                 break label256;
                              }

                              var27 = var9[0];
                           }

                           p1 var10001 = var4;
                           if (!var3) {
                              if (var27 > var4.width) {
                                 break label256;
                              }

                              var27 = var9[1];
                              var10001 = var4;
                           }

                           if (!(var27 > var10001.height)) {
                              label244: {
                                 long var10 = System.nanoTime();
                                 if (!var3) {
                                    if (var10 - this.r < 50000000L) {
                                       break label244;
                                    }

                                    this.r = var10;
                                 }

                                 this.e = this.i(var4, var6);
                              }

                              double var12 = this.P.L(this.e, 160);
                              if (var12 < 0.01) {
                                 return;
                              }

                              double[] var14;
                              label237: {
                                 var14 = var7.inverse(var4.width / 2.0, var4.height / 2.0);
                                 if (var4 == this.K) {
                                    double var36;
                                    var28 = (var36 = var14[0] - -10000.0) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
                                    if (var3) {
                                       break label237;
                                    }

                                    if (var28 != 0) {
                                       var28 = 1;
                                       break label237;
                                    }
                                 }

                                 var28 = 0;
                              }

                              int var15;
                              label230: {
                                 label336: {
                                    var15 = var28;
                                    var34 = var15;
                                    if (!var3) {
                                       if (var15 == 0) {
                                          break label336;
                                       }

                                       double var37;
                                       var34 = (var37 = var12 - 0.5) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
                                    }

                                    if (!var3) {
                                       if (var34 <= 0) {
                                          break label336;
                                       }

                                       var34 = (this.K() ? 1 : 0);
                                    }

                                    if (!var3) {
                                       if (var34 == 0) {
                                          break label336;
                                       }

                                       var34 = (var4.T(var14[0], var14[1]) ? 1 : 0);
                                    }

                                    if (!var3) {
                                       if (var34 == 0) {
                                          break label336;
                                       }

                                       var34 = (this.i(var4, var14, var6) ? 1 : 0);
                                    }

                                    if (var3) {
                                       break label230;
                                    }

                                    if (var34 == 0) {
                                       var34 = 1;
                                       break label230;
                                    }
                                 }

                                 var34 = 0;
                              }

                              this.N = (boolean)(var34 != 0);
                              int var29 = (this.N ? 1 : 0);
                              if (!var3) {
                                 if (this.N) {
                                    this.V = var14[0];
                                    this.D = var14[1];
                                 }

                                 var29 = var15;
                              }

                              label203:
                              if (!var3) {
                                 label201: {
                                    if (var29 != 0) {
                                       var30 = this;
                                       if (var3) {
                                          break label201;
                                       }

                                       if (this.B != 0) {
                                          var30 = this;
                                          if (var3) {
                                             break label201;
                                          }

                                          label196:
                                          if (this.Y == null) {
                                             label337: {
                                                double[] var31 = var14;
                                                byte var35 = 0;
                                                if (!var3) {
                                                   if (var14[0] != this.J) {
                                                      break label337;
                                                   }

                                                   var31 = var14;
                                                   var35 = 1;
                                                }

                                                double var38;
                                                var29 = (var38 = var31[var35] - this.T) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                                                if (var3) {
                                                   break label203;
                                                }

                                                if (var29 == 0) {
                                                   break label196;
                                                }
                                             }

                                             MouseButtonInfo var16 = new MouseButtonInfo(Integer.numberOfTrailingZeros(this.B), 0);
                                             var4.mouseDragged(new MouseButtonEvent(var14[0], var14[1], var16), var14[0] - this.J, var14[1] - this.T);
                                             this.J = var14[0];
                                             this.T = var14[1];
                                          }
                                       }
                                    }

                                    var30 = this;
                                 }

                                 var29 = (var30.N ? 1 : 0);
                              }

                              label180:
                              if (!var3) {
                                 label171:
                                 if (var29 == 0) {
                                    label339: {
                                       var29 = var15;
                                       if (!var3) {
                                          if (var15 == 0) {
                                             break label339;
                                          }

                                          var29 = this.B;
                                       }

                                       if (var3) {
                                          break label180;
                                       }

                                       if (var29 != 0) {
                                          break label171;
                                       }
                                    }

                                    var29 = 0;
                                    break label180;
                                 }

                                 var29 = 1;
                              }

                              int var19 = var29;
                              int var32 = var19;
                              if (!var3) {
                                 var32 = var19 != 0 ? (int)Math.floor(var14[0]) : -10000;
                              }

                              int var17 = var32;
                              int var33 = var19;
                              if (!var3) {
                                 var33 = var19 != 0 ? (int)Math.floor(var14[1]) : -10000;
                              }

                              int var18 = var33;
                              var1.nextStratum();
                              gr.Z(var1, var7, false, () -> {
                                 var1.nextStratum();
                                 boolean var10000x = wm.h;
                                 g5 var8x = g5.C(var12);
                                 boolean var7x = var10000x;

                                 try {
                                    var4.extractRenderState(var1, var17, var18, var2);
                                    if (var7x) {
                                       return;
                                    }
                                 } catch (Throwable var12x) {
                                    if (!var7x && var8x != null) {
                                       try {
                                          var8x.close();
                                       } catch (Throwable var11) {
                                          var12x.addSuppressed(var11);
                                       }
                                    }

                                    throw var12x;
                                 }

                                 if (var8x != null) {
                                    var8x.close();
                                 }
                              });
                              var1.nextStratum();
                              return;
                           }
                        }

                        this.P.r(0.0);
                     }

                     return;
                  }
               }
            }

            var21 = this;
         }

         var21.j(this.X() ? b(14013, -4014) : b(13996, 19148));
      }
   }

   private boolean i(p1 var1, double[] var2, Vec3 var3) {
      int var10000 = (wm.h ? 1 : 0);
      HitResult var5 = getMc().hitResult;
      boolean var4 = (boolean)(var10000 != 0);
      HitResult var9 = var5;
      if (!var4) {
         if (var5 == null) {
            return false;
         }

         var9 = var5;
      }

      if (var9.getType() != Type.MISS) {
         double var6 = this.j(var1);
         double[] var8 = this.j.point((var2[0] - var1.width / 2.0) * var6, (var1.height / 2.0 - var2[1]) * var6);
         double var11;
         var10000 = (var11 = var5.getLocation().distanceTo(var3) - new Vec3(var8[0], var8[1], var8[2]).distanceTo(var3)) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
         if (!var4) {
            var10000 = var10000 < 0 ? 1 : 0;
         }

         return (boolean)(var10000 != 0);
      } else {
         return false;
      }
   }

   private void M(p1 var1) {
      Camera var2 = getMc().gameRenderer.mainCamera();
      double[] var3 = sa.H(var2.getViewRotationProjectionMatrix(new Matrix4f()), var1.width / 2.0, var1.height / 2.0, var1.width, var1.height);
      if (var3 != null) {
         Vec3 var4 = var2.position();
         this.j = sa.A(var4.x, var4.y, var4.z, var3, this.Y.distance(), this.Y.right(), this.Y.up());
      }
   }

   private double i(p1 var1, Vec3 var2) {
      Minecraft var4 = getMc();
      boolean var10000 = wm.h;
      double[] var5 = var1.w$D();
      double var6 = this.j(var1);
      double var8 = var1.width / 2.0;
      double var10 = var1.height / 2.0;
      double var12 = (var5[0] + var5[2]) / 2.0;
      double var14 = (var5[1] + var5[3]) / 2.0;
      double var16 = (var5[2] - var5[0]) * 0.4;
      boolean var3 = var10000;
      double var18 = (var5[3] - var5[1]) * 0.4;
      double[][] var20 = new double[][]{
         {var12, var14}, {var12 - var16, var14 - var18}, {var12 + var16, var14 - var18}, {var12 - var16, var14 + var18}, {var12 + var16, var14 + var18}
      };
      int var21 = 0;

      for (double[] var25 : var20) {
         label23: {
            label22: {
               double[] var26 = this.j.point((var25[0] - var8) * var6, (var10 - var25[1]) * var6);
               Vec3 var27 = new Vec3(var26[0], var26[1], var26[2]);
               BlockHitResult var28 = var4.level.clip(new ClipContext(var2, var27, Block.VISUAL, Fluid.NONE, var4.player));
               BlockHitResult var29 = var28;
               if (!var3) {
                  if (var28.getType() == Type.MISS) {
                     break label22;
                  }

                  var29 = var28;
               }

               if (!(var29.getLocation().distanceTo(var2) >= var27.distanceTo(var2) - 0.05)) {
                  break label23;
               }
            }

            var21++;
         }

         if (var3) {
            break;
         }
      }

      return (double)var21 / var20.length;
   }

   public static boolean g(MouseButtonInfo var0, int var1) {
      oj var3 = u;
      boolean var2 = wm.h;
      oj var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var10000 = var3;
      }

      boolean var4 = var10000.Q(var0, var1);
      return var2 ? var4 : var4;
   }

   private boolean Q(MouseButtonInfo var1, int var2) {
      p1 var4 = this.K;
      int var10000 = (wm.h ? 1 : 0);
      int var5 = 1 << Math.clamp(gk.D(var1), 0, 30);
      boolean var3 = (boolean)(var10000 != 0);
      var10000 = var2;
      if (!var3) {
         if (var2 == 0) {
            oj var13 = this;
            if (!var3) {
               if ((this.B & var5) == 0) {
                  return false;
               }

               var13 = this;
            }

            label67: {
               if (!var3) {
                  var13.B &= ~var5;
                  if (gk.D(var1) != 0) {
                     break label67;
                  }

                  var13 = this;
               }

               var13.Z$V();
            }

            Screen var14 = var4;
            if (!var3) {
               if (var4 != null) {
                  var4.mouseReleased(new MouseButtonEvent(this.J, this.T, var1));
               }

               var14 = getMc().gui.screen();
            }

            return var14 == null;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 == 1 && var4 != null) {
            byte var16 = (byte)(this.X() ? 1 : 0);
            if (var3) {
               return (boolean)(var16 != 0);
            }

            label98:
            if (var16 != 0) {
               oj var10 = this;
               if (!var3) {
                  if (!this.K()) {
                     break label98;
                  }

                  var10 = this;
               }

               int var11 = (var10.N ? 1 : 0);
               if (!var3) {
                  if (var10.N) {
                     long var6;
                     label82: {
                        label113: {
                           var6 = Util.getMillis();
                           var11 = gk.D(var1);
                           if (!var3) {
                              if (var11 != this.w) {
                                 break label113;
                              }

                              long var15;
                              var11 = (var15 = var6 - this.I - 250L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
                           }

                           if (var3) {
                              break label82;
                           }

                           if (var11 < 0) {
                              var11 = 1;
                              break label82;
                           }
                        }

                        var11 = 0;
                     }

                     int var8 = var11;
                     this.I = var6;
                     this.w = gk.D(var1);
                     this.B |= var5;
                     this.J = this.V;
                     this.T = this.D;
                     var4.mouseClicked(new MouseButtonEvent(this.V, this.D, var1), (boolean)(var8 != 0));
                     return true;
                  }

                  var11 = (var4.G() ? 1 : 0);
               }

               if (!var3) {
                  if (var11 != 0) {
                     var4.H();
                     gw.a(b(14006, -26178), b(13988, -18654));
                  }

                  var11 = 0;
               }

               return (boolean)(var11 != 0);
            }
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   public static boolean m() {
      oj var1 = u;
      boolean var0 = wm.h;
      oj var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (var10000.K == null) {
            return false;
         }

         var10000 = var1;
      }

      label32:
      if (!var0) {
         if (!var10000.N) {
            var10000 = var1;
            if (var0) {
               break label32;
            }

            if (var1.B == 0) {
               return false;
            }
         }

         var10000 = var1;
      }

      boolean var2 = var10000.K();
      return var0 ? var2 : var2;
   }

   public static boolean P(double var0) {
      oj var3 = u;
      boolean var2 = wm.h;
      oj var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var10000 = var3;
      }

      boolean var4 = var10000.o(var0);
      return var2 ? var4 : var4;
   }

   private boolean o(double var1) {
      boolean var3;
      p1 var4;
      oj var5;
      label46: {
         var4 = this.K;
         var3 = wm.h;
         if (var4 != null) {
            boolean var10000 = this.X();
            if (var3) {
               return var10000;
            }

            if (var10000) {
               var5 = this;
               if (var3) {
                  break label46;
               }

               if (this.K()) {
                  var5 = this;
                  break label46;
               }
            }
         }

         return false;
      }

      if (!var3) {
         if (var5.Y != null) {
            this.Y = new oj.j(Math.clamp(this.Y.distance() * Math.pow(1.12, var1), 0.5, this.Z()), this.Y.right(), this.Y.up());
            return true;
         }

         var5 = this;
      }

      boolean var6 = var5.N;
      if (!var3) {
         if (!var5.N) {
            return false;
         }

         var4.mouseScrolled(this.V, this.D, 0.0, var1);
         var6 = true;
      }

      return var6;
   }

   private boolean p(p1 var1) {
      boolean var2 = wm.h;
      p1 var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (var10000 == this.K) {
         oj var3 = this;
         if (!var2) {
            if (!this.X()) {
               return false;
            }

            var3 = this;
         }

         boolean var4 = var3.K();
         if (!var2) {
            if (!var4) {
               return false;
            }

            var4 = var1.G();
         }

         if (var2) {
            return var4;
         }

         if (var4) {
            return true;
         }
      }

      return false;
   }

   public static boolean x() {
      oj var1 = u;
      boolean var0 = wm.h;
      oj var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      boolean var2 = var10000.p(var1.K);
      return var0 ? var2 : var2;
   }

   public static boolean u(int var0, KeyEvent var1) {
      boolean var2;
      oj var3;
      int var4;
      label44: {
         var3 = u;
         var2 = wm.h;
         if (var3 != null) {
            if (var2) {
               return (boolean)(var0 != 0);
            }

            if (var0 != 0) {
               var4 = (var3.p(var3.K) ? 1 : 0);
               if (var2) {
                  break label44;
               }

               if (var4 != 0) {
                  var4 = gk.t(var1);
                  break label44;
               }
            }
         }

         return false;
      }

      if (!var2) {
         if (var4 == 256) {
            var3.K.h();
            gw.a(b(14006, -26178), b(14004, 19251));
            if (!var2) {
               return true;
            }
         }

         var3.K.keyPressed(var1);
      }

      return true;
   }

   public static boolean x(CharacterEvent var0) {
      oj var2 = u;
      boolean var1 = wm.h;
      oj var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.p(var2.K)) {
            return false;
         }

         var10000 = var2;
      }

      var10000.K.charTyped(var0);
      return true;
   }

   public static boolean F(p1 var0) {
      oj var2 = u;
      boolean var1 = wm.h;
      if (var2 != null) {
         p1 var10000 = var0;
         if (!var1) {
            if (var0 == null) {
               return false;
            }

            var10000 = var0;
         }

         label28: {
            if (!var1) {
               if (var10000 == var2.K) {
                  break label28;
               }

               var10000 = var0;
            }

            if (var10000 != var2.b) {
               return false;
            }
         }

         boolean var3 = var2.X();
         if (var1) {
            return var3;
         }

         if (var3) {
            return true;
         }
      }

      return false;
   }

   private static int[] B(kk var0) {
      return new int[]{var0.left() + (var0.width() - 76) / 2, var0.top() + var0.height() + 9, 76, 6};
   }

   private static boolean x(kk var0, double var1, double var3) {
      int var10000 = (wm.h ? 1 : 0);
      int[] var6 = B(var0);
      boolean var5 = (boolean)(var10000 != 0);
      double var7 = var1;
      int[] var10001 = var6;
      if (!var5) {
         if (!(var1 >= var6[0] - 16)) {
            return false;
         }

         var7 = var1;
         var10001 = var6;
      }

      int var9 = var10001[0] + var6[2];
      byte var10002 = 16;
      if (!var5) {
         if (!(var7 < var9 + 16)) {
            return false;
         }

         var7 = var3;
         var9 = var6[1];
         var10002 = 9;
      }

      if (!var5) {
         if (!(var7 >= var9 - var10002)) {
            return false;
         }

         var7 = var3;
         var9 = var6[1] + var6[3];
         var10002 = 9;
      }

      double var10;
      var10000 = (var10 = var7 - (var9 + var10002)) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      return (boolean)(var5 ? (var10000 != 0) : var10000 < 0);
   }

   private static int[] F(kk var0) {
      int[] var1 = B(var0);
      return new int[]{var1[0] + var1[2] + 22, var1[1] + var1[3] / 2 - 8, 16, 16};
   }

   private static boolean Y(kk var0, double var1, double var3) {
      int var10000 = (wm.h ? 1 : 0);
      int[] var6 = F(var0);
      boolean var5 = (boolean)(var10000 != 0);
      double var7 = var1;
      int[] var10001 = var6;
      if (!var5) {
         if (!(var1 >= var6[0] - 4)) {
            return false;
         }

         var7 = var1;
         var10001 = var6;
      }

      int var9 = var10001[0] + var6[2];
      if (!var5) {
         if (!(var7 < var9 + 4)) {
            return false;
         }

         var7 = var3;
         var9 = var6[1] - 4;
      }

      if (!var5) {
         if (!(var7 >= var9)) {
            return false;
         }

         var7 = var3;
         var9 = var6[1] + var6[3] + 4;
      }

      double var10;
      var10000 = (var10 = var7 - var9) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      return (boolean)(var5 ? (var10000 != 0) : var10000 < 0);
   }

   public static boolean V(kk var0, double var1, double var3) {
      boolean var5 = wm.h;
      boolean var10000 = x(var0, var1, var3);
      if (!var5) {
         if (!var10000) {
            var10000 = Y(var0, var1, var3);
            if (var5) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static void n(GuiGraphicsExtractor var0, p1 var1, kk var2, int var3, int var4) {
      oj var5 = u;
      if (var5 != null && F(var1)) {
         var5.m(var0, var1, var2, var3, var4);
      }
   }

   private void m(GuiGraphicsExtractor var1, p1 var2, kk var3, int var4, int var5) {
      int var20 = 0;
      net.minecraft.resources.Identifier var21 = null;
      int var22 = 0;
      int var23 = 0;
      int var24 = 0;
      int var26 = 0;
      boolean var6;
      int var7;
      int var8;
      int var10000;
      var6 = wm.h;
      var7 = var2 == this.K ? 1 : 0;
      var8 = var7 != 0 && this.Y != null ? 1 : 0;
      var10000 = var8;
      label90:
      if (!var6) {
         label81:
         if (var8 == 0) {
            label100: {
               var10000 = var7;
               if (!var6) {
                  if (var7 == 0) {
                     break label100;
                  }

                  var10000 = (x(var3, var4, var5) ? 1 : 0);
               }

               if (var6) {
                  break label90;
               }

               if (var10000 != 0) {
                  break label81;
               }
            }

            var10000 = 0;
            break label90;
         }

         var10000 = 1;
      }

      int[] var12;
      int var13;
      int var14;
      label73: {
         int var9 = var10000;
         double var10 = this.m.L(var9 != 0 ? 1.0 : 0.0, 180);
         var12 = B(var3);
         var13 = var12[2] + (int)Math.round(18.0 * var10);
         var14 = var12[0] - (var13 - var12[2]) / 2;
         var10000 = var8;
         if (!var6) {
            if (var8 != 0) {
               var10000 = mk.M(var14, mk.l);
               break label73;
            }

            var10000 = mk.a;
         }

         var10000 = gb.n(var10000, 0.34 + 0.42 * var10);
      }

      int[] var16;
      label67: {
         int var15 = var10000;
         qo.g(var1, var14, var12[1], var13, var12[3], var12[3] / 2, var15);
         var16 = F(var3);
         if (var7 != 0 && this.Y == null) {
            var20 = (Y(var3, var4, var5) ? 1 : 0);
            if (var6) {
               break label67;
            }

            if (var20 != 0) {
               var20 = 1;
               break label67;
            }
         }

         var20 = 0;
      }

      byte var17;
      int var27;
      float var10001;
      float var10002;
      float var10003;
      float var10004;
      float var10005;
      label59: {
         var17 = var20;
         var10001 = var16[0];
         var10002 = var16[1];
         var10003 = var16[2];
         var10004 = var16[3];
         var10005 = var16[2] / 2;
         var27 = var17;
         if (!var6) {
            if (var17 != 0) {
               var27 = -1750963;
               break label59;
            }

            var27 = mk.a;
         }

         var27 = gb.n(var27, 0.16);
      }

      label53: {
         qo.g(var1, var10001, var10002, var10003, var10004, var10005, var27);
         var21 = p9.K("x");
         var22 = var16[0] + 3;
         var23 = var16[1] + 3;
         var24 = var16[2];
         int var25 = 6;
         if (!var6) {
            var24 -= 6;
            if (var17 != 0) {
               var26 = -1;
               break label53;
            }

            var25 = mk.a;
         }

         var26 = gb.n(var25, 0.8);
      }

      p9.u(var1, var21, var22, var23, var24, var26);
   }

   public static boolean P(p1 var0, double var1, double var3, int var5, kk var6) {
      oj var8 = u;
      boolean var7 = wm.h;
      oj var10000 = var8;
      if (!var7) {
         if (var8 == null) {
            return false;
         }

         var10000 = var8;
      }

      boolean var9 = var10000.i(var0, var1, var3, var5, var6);
      return var7 ? var9 : var9;
   }

   private boolean i(p1 var1, double var2, double var4, int var6, kk var7) {
      com.larpclient.kk var20 = null;
      boolean var8 = wm.h;
      int var10000 = var6;
      if (!var8) {
         label46:
         if (var6 == 0 && var1 == this.K) {
            double var10001;
            double var10002;
            label61: {
               boolean var19 = this.X();
               if (!var8) {
                  if (!var19) {
                     break label46;
                  }

                  var20 = var7;
                  var10001 = var2;
                  var10002 = var4;
                  if (var8) {
                     break label61;
                  }

                  var19 = Y(var7, var2, var4);
               }

               if (var19) {
                  gw.a(b(14006, -26178), b(14009, 7929));
                  var1.onClose();
                  return true;
               }

               var20 = var7;
               var10001 = var2;
               var10002 = var4;
            }

            boolean var21 = x(var20, var10001, var10002);
            if (!var8) {
               label35:
               if (var21) {
                  oj var22 = this;
                  if (!var8) {
                     if (!this.N) {
                        break label35;
                     }

                     var22 = this;
                  }

                  double var9 = var22.j(var1);
                  double var11 = (this.V - var1.width / 2.0) * var9;
                  double var13 = (var1.height / 2.0 - this.D) * var9;
                  double[] var15 = this.j.point(var11, var13);
                  Vec3 var16 = getMc().gameRenderer.mainCamera().position();
                  double var17 = new Vec3(var15[0], var15[1], var15[2]).distanceTo(var16);
                  this.Y = new oj.j(Math.clamp(var17, 0.5, this.Z()), var11, var13);
                  gw.a(b(14006, -26178), b(14005, 20852), M(var17));
                  return true;
               }

               var21 = false;
            }

            return var21;
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   private void Z$V() {
      java.lang.String var2 = null;
      boolean var1 = wm.h;
      oj var10000 = this;
      if (!var1) {
         if (this.Y == null) {
            return;
         }

         var10000 = this;
      }

      long var3;
      String var10001;
      Object[] var10002;
      Object[] var10003;
      byte var10004;
      label32: {
         var10000.Y = null;
         var2 = b(14006, -26178);
         var10001 = b(13987, 8528);
         var10002 = new Object[3];
         var10003 = var10002;
         var10004 = 0;
         oj var10005 = this;
         if (!var1) {
            var10002[0] = M(this.Q());
            var10003 = var10002;
            var10004 = 1;
            if (this.j == null) {
               var3 = 0L;
               break label32;
            }

            var10005 = this;
         }

         var3 = Math.round(var10005.j.yaw());
      }

      label26: {
         var10003[var10004] = var3;
         oj var4 = this;
         if (!var1) {
            if (this.j == null) {
               var3 = 0L;
               break label26;
            }

            var4 = this;
         }

         var3 = Math.round(var4.j.pitch());
      }

      var10002[2] = var3;
      gw.a(var2, var10001, var10002);
   }

   @Override
   public void onEnable() {
      gw.a(b(14006, -26178), b(13994, 6024), this.F.getValue(), this.q.getValue().intValue(), this.G.getValue().intValue(), this.o.getValue());
   }

   @Override
   public void onDisable() {
      this.j(b(14003, 8586));
      this.P.r(0.0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private record j(double distance, double right, double up) {
   }
}
