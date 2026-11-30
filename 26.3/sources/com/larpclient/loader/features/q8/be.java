package com.larpclient.loader.features.q8;

import com.larpclient.ek;
import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.pt;
import com.larpclient.s0;
import com.larpclient.sd;
import com.larpclient.loader.fg;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Quaternionf;

public final class be implements fg {
   private static final int i = 12;
   private Object Z;
   private Object l;
   private final double[] F = new double[12];
   private final double[] n = new double[12];
   private double o;
   private double x = 1.0;
   private double P;
   private double J;
   private double t;
   private boolean O;
   private boolean A;
   private int L;
   private final ArrayDeque<be.q> B = new ArrayDeque<>();
   private final Random u = new Random(1129470288L);
   private be.s U;
   private static  String[] a;
   private static  String[] b;

   public void clear() {
      this.U = null;
      this.Z = this.l = null;
      this.B.clear();
      this.t = 0.0;
      this.P = this.o = 0.0;
      this.x = 1.0;
      this.O = this.A = false;
      this.L = 0;
      Arrays.fill(this.F, 0.0);
      Arrays.fill(this.n, 0.0);
      this.J = pt.S();
      this.u.setSeed(1129470288L);
   }

   public void prepare(com.larpclient.loader.fg.b var1, float var2) {
      net.minecraft.world.phys.Vec3 var42 = null;
      be var32 = null;
      boolean var36 = false;
      int var10000 = __$h.e;
      this.U = null;
      int var3 = var10000;
      if (var1 != null) {
         Minecraft var4;
         label218: {
            label217: {
               var4 = Minecraft.getInstance();
               if (var3 == 0) {
                  if (this.Z == var4.level) {
                     var32 = this;
                     if (var3 != 0) {
                        break label217;
                     }

                     if (this.l == var4.player) {
                        break label218;
                     }
                  }

                  this.clear();
                  this.Z = var4.level;
               }

               var32 = this;
            }

            var32.l = var4.player;
         }

         double var5 = Math.clamp(pt.S() - this.J, 0.0, 0.1);
         this.J = pt.S();
         this.P += var5;
         List var7 = var1.chosen();
         int var33 = (var7.isEmpty() ? 1 : 0);
         if (var3 == 0) {
            var33 = var33 != 0 ? 0 : var1.count();
         }

         byte var8 = (byte)var33;
         double var9 = this.A ? 1.0 - Math.exp(-6.0 * var5) : 1.0;
         int var11 = 0;

         while (true) {
            if (var11 < 12) {
               if (var3 != 0) {
                  break;
               }

               if (var11 < var8) {
                  this.F[var11] = this.F[var11] + ((Math.PI * 2) * var11 / var8 - this.F[var11]) * var9;
               }

               double var10002 = this.n[var11];
               int var10003 = var11;
               if (var3 == 0) {
                  var10003 = var11 < var8 ? 1 : 0;
               }

               this.n[var11] = var10002 + (var10003 - this.n[var11]) * var9;
               var11++;
               if (var3 == 0) {
                  continue;
               }
            }

            this.A = true;
            this.o = (this.o + var5 * var1.orbit() * 0.9) % (Math.PI * 2);
            var11 = (ek.K(var4.player) ? 1 : 0);
            break;
         }

         label223: {
            label194: {
               int var12 = ek.U(var4.player);
               if (var3 == 0) {
                  label190:
                  if (var11 != 0) {
                     be var34 = this;
                     if (var3 == 0) {
                        if (this.O) {
                           var33 = var12;
                           if (var3 != 0) {
                              break label194;
                           }

                           if (var12 >= this.L) {
                              break label190;
                           }
                        }

                        var34 = this;
                     }

                     var34.x = 0.0;
                     gw.a("Pets", "Crypto Pets swing turn", new Object[0]);
                  }

                  this.O = (var11 != 0);
                  this.L = var12;
                  this.x = Math.min(1.0, this.x + var5 / 0.65);
                  var36 = this.B.removeIf(var1x -> {
                     int var2x = __$h.e;
                     double var3x;
                     int var10000x = (var3x = this.P - var1x.birth - var1x.lifetime) == 0.0 ? 0 : (var3x < 0.0 ? -1 : 1);
                     if (var2x == 0) {
                        var10000x = var10000x > 0 ? 1 : 0;
                     }

                     return (var10000x != 0);
                  });
                  if (var3 != 0) {
                     break label223;
                  }
               }

               var33 = (var1.trail() ? 1 : 0);
            }

            if (var33 == 0) {
               this.B.clear();
               this.t = 0.0;
            }

            var36 = var4.options.getCameraType().isFirstPerson();
         }

         label176:
         if (var3 == 0) {
            if (var36) {
               var36 = var1.firstPerson();
               if (var3 != 0) {
                  break label176;
               }

               if (!var36) {
                  var36 = false;
                  break label176;
               }
            }

            var36 = true;
         }

         boolean var13 = var36;
         boolean var37 = var13;
         if (var3 == 0) {
            if (!var13) {
               return;
            }

            var37 = var7.isEmpty();
         }

         if (!var37) {
            com.larpclient.be.r();
            Vec3 var14 = var4.player.getEyePosition(var2);
            double var38 = this.x;
            if (var3 == 0) {
               var38 = this.x < 1.0 ? (1.0 - Math.pow(1.0 - this.x, 3.0)) * Math.PI * 2.0 : 0.0;
            }

            double var15 = var38;
            ArrayList var17 = new ArrayList();
            int var18 = 0;

            while (true) {
               if (var18 < 12) {
                  if (var3 != 0) {
                     break;
                  }

                  label155: {
                     label154: {
                        Object var39 = this;
                        if (var3 == 0) {
                           if (this.n[var18] < 0.01) {
                              break label154;
                           }

                           var39 = var7.get(var18 % var7.size());
                        }

                        label153:
                        while (true) {
                           com.larpclient.be.s var19 = (com.larpclient.be.s)var39;
                           double var20 = s0.L(var19, var1.size()) * this.n[var18];
                           double var22 = this.o + this.F[var18];
                           Vec3 var24 = var14.add(
                              Math.cos(var22) * var1.radius(), -0.35 + Math.sin(this.P * 2.1 + var18 * 1.7) * 0.06, Math.sin(var22) * var1.radius()
                           );
                           BlockHitResult var25 = var4.level.clip(new ClipContext(var14, var24, Block.COLLIDER, Fluid.NONE, var4.player));
                           BlockHitResult var40 = var25;
                           if (var3 == 0) {
                              if (var25.getType() == Type.BLOCK) {
                                 var24 = var25.getLocation().subtract(var24.subtract(var14).normalize().scale(0.3 * var20));
                              }

                              var40 = var4.level.clip(new ClipContext(var24, var24.add(0.0, -4.5, 0.0), Block.COLLIDER, Fluid.ANY, var4.player));
                           }

                           label144: {
                              BlockHitResult var26 = var40;
                              var40 = var26;
                              if (var3 == 0) {
                                 if (var26.getType() != Type.BLOCK) {
                                    var42 = null;
                                    break label144;
                                 }

                                 var40 = var26;
                              }

                              var42 = var40.getLocation().add(0.0, 0.012, 0.0);
                           }

                           Vec3 var27 = var42;
                           double var28 = var27 == null ? 0.0 : Math.pow(Math.max(0.0, 1.0 - (var24.y - var27.y) / 4.5), 2.0) * 0.4 * this.n[var18];
                           Quaternionf var30 = new Quaternionf().rotationY((float)((this.P * 1.6 + var18 * 0.9 + var15) % (Math.PI * 2)));
                           if (var3 != 0) {
                              break label155;
                           }

                           var17.add(new be.g(var19, var24, var30, var20, var27, var28));
                           if (!var1.trail()) {
                              break;
                           }

                           double var43 = var5;
                           if (var3 == 0) {
                              if (!(var5 > 0.0)) {
                                 break;
                              }

                              var43 = this.u.nextDouble();
                           }

                           if (!(var43 < var5 * 15.0)) {
                              break;
                           }

                           Vec3 var31 = var24.add(
                              this.u.nextGaussian() * 0.06 * var20, this.u.nextGaussian() * 0.06 * var20, this.u.nextGaussian() * 0.06 * var20
                           );
                           this.B.addLast(new be.q(var31, this.P, 0.8 + this.u.nextDouble() * 0.8, 0.8 + this.u.nextDouble() * 0.8, var19.spark()));

                           while (true) {
                              if (this.B.size() <= 96) {
                                 break label153;
                              }

                              var39 = this.B;
                              if (var3 != 0) {
                                 break;
                              }

                              this.B.removeFirst();
                              if (var3 != 0) {
                                 break label153;
                              }
                           }
                        }
                     }

                     var18++;
                  }

                  if (var3 == 0) {
                     continue;
                  }
               }

               this.U = new be.s(List.copyOf(var17), this.P, var1.trail() ? 0.5 : 0.0, List.copyOf(this.B));
               break;
            }
         }
      }
   }

   public boolean glowing() {
      int var1 = __$h.e;
      be var10000 = this;
      if (var1 == 0) {
         if (this.U == null) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!(var10000.U.glowStrength > 0.0)) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.U.coins.isEmpty();
      return var1 != 0 ? var2 : !var2;
   }

   public void render(sd var1, boolean var2, double var3) {
      be.s var6 = this.U;
      int var5 = __$h.e;
      if (var6 != null) {
         be.s var12;
         label54: {
            label53: {
               byte var10000 = (byte)(var2 ? 1 : 0);
               if (var5 == 0) {
                  if (var2 == false) {
                     break label53;
                  }

                  var12 = var6;
                  if (var5 != 0) {
                     break label54;
                  }

                  double var13;
                  var10000 = (byte)((var13 = var6.glowStrength - 0.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1));
               }

               if (var10000 <= 0) {
                  return;
               }
            }

            var12 = var6;
         }

         for (be.g var8 : var12.coins) {
            if (var5 == 0) {
               if (var2 != false) {
                  continue;
               }

               if (var8.shadow != null) {
                  var1.S(var8.shadow, 0.18 * var8.scale, 0.16 * var8.scale, gb.n(-16777216, var8.shadowAlpha));
               }

               com.larpclient.be.i(var1, var8.kind, var8.center, var8.rotation, (float)var8.scale);
               if (var5 == 0) {
                  continue;
               }
            }
            break;
         }

         for (be.q var11 : var6.sparks) {
            double var9 = Math.clamp(1.0 - (var6.time - var11.birth) / var11.lifetime, 0.0, 1.0);
            var1.b(
               var11.point.x,
               var11.point.y + 0.08 * (1.0 - var9),
               var11.point.z,
               0.035 * var3 * var9 * var11.scale,
               var6.time,
               gb.n(var11.color, var9 * var9 * var6.glowStrength)
            );
            if (var5 != 0) {
               break;
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record g(com.larpclient.be.s kind, Vec3 center, Quaternionf rotation, double scale, Vec3 shadow, double shadowAlpha) {
   }

   public record q(Vec3 point, double birth, double lifetime, double scale, int color) {
   }

   public record s(List<be.g> coins, double time, double glowStrength, List<be.q> sparks) {
   }
}
