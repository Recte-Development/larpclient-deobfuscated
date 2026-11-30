package com.larpclient.loader.features.q2;

import com.larpclient.module.d;
import com.larpclient.module.j;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class i {
   private static int L = Integer.MIN_VALUE;
   private static Vec3 D = Vec3.ZERO;
   private static Vec3 y = Vec3.ZERO;

   private i() {
   }

   public static void y() {
      L = Integer.MIN_VALUE;
      D = Vec3.ZERO;
      y = Vec3.ZERO;
   }

   public static Vec3 w(AABB var0) {
      int var10000 = f.p;
      LocalPlayer var2 = Minecraft.getInstance().player;
      int var1 = var10000;
      LocalPlayer var16 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0.getCenter();
         }

         var16 = var2;
      }

      Vec3 var3 = var16.getEyePosition();
      Vec3 var4 = null;
      double var5 = Double.MAX_VALUE;
      double var7 = var0.minX;

      while (true) {
         if (var7 <= var0.maxX) {
            if (var1 != 0) {
               break;
            }

            double var9 = var0.minY;

            while (var9 <= var0.maxY) {
               if (var1 != 0) {
                  return var0.getCenter();
               }

               double var11 = var0.minZ;

               label63: {
                  while (var11 <= var0.maxZ) {
                     if (var1 != 0) {
                        break label63;
                     }

                     Vec3 var13 = new Vec3(var7, var9, var11);
                     double var14 = var3.distanceTo(var13);
                     double var18 = var14;
                     if (var1 == 0) {
                        if (var14 < var5) {
                           var5 = var14;
                           var4 = var13;
                        }

                        var18 = var11 + 0.1F;
                     }

                     var11 = var18;
                     if (var1 != 0) {
                        break;
                     }
                  }

                  var9 += 0.1F;
               }

               if (var1 != 0) {
                  break;
               }
            }

            var7 += 0.1F;
            if (var1 == 0) {
               continue;
            }
         }

         if (var1 != 0) {
            return var4;
         }

         if (var4 != null) {
            return var4;
         }
         break;
      }

      return var0.getCenter();
   }

   public static Vec3 b(Entity var0, AABB var1, double var2) {
      int var4 = f.p;
      if (Minecraft.getInstance().player == null) {
         return var1.getCenter();
      }

      float var5 = 0.005F;
      float var6 = 0.015F;
      float var7 = 0.0015F;
      float var8 = 0.015F;
      double var9 = var1.getXsize();
      double var11 = var1.getYsize();
      double var13 = var1.getZsize();
      if (var4 == 0) {
         if (L != var0.getId()) {
            L = var0.getId();
            D = new Vec3(0.0, var11 * 0.55F, 0.0);
            y = new Vec3(q(-0.02F, 0.02F), q(-0.02F, 0.02F), q(-0.02F, 0.02F));
         }

         D = D.add(y);
      }

      double var15;
      double var17;
      Vec3 var10000;
      label128: {
         label134: {
            var15 = (var9 - 0.1F) / 2.0;
            var17 = (var13 - 0.1F) / 2.0;
            var10000 = D;
            if (var4 == 0) {
               if (D.x >= var15) {
                  y = new Vec3(-q(var5, var6), y.y, y.z);
                  if (var4 == 0) {
                     break label134;
                  }
               }

               var10000 = D;
            }

            if (var4 != 0) {
               break label128;
            }

            if (var10000.x <= -var15) {
               y = new Vec3(q(var5, var6), y.y, y.z);
            }
         }

         var10000 = D;
      }

      label117: {
         label135: {
            if (var4 == 0) {
               if (var10000.y >= var11 * 0.75) {
                  y = new Vec3(y.x, -q(var7, var8), y.z);
                  if (var4 == 0) {
                     break label135;
                  }
               }

               var10000 = D;
            }

            if (var4 != 0) {
               break label117;
            }

            if (var10000.y <= var11 * 0.3F) {
               y = new Vec3(y.x, q(var7, var8), y.z);
            }
         }

         var10000 = D;
      }

      label106: {
         label105: {
            double var26 = var10000.z;
            double var10001 = var17;
            if (var4 == 0) {
               if (var10000.z >= var17) {
                  y = new Vec3(y.x, y.y, -q(var5, var6));
                  if (var4 == 0) {
                     break label105;
                  }
               }

               var10000 = D;
               if (var4 != 0) {
                  break label106;
               }

               var26 = D.z;
               var10001 = -var17;
            }

            if (var26 <= var10001) {
               y = new Vec3(y.x, y.y, q(var5, var6));
            }
         }

         D = D.add(q(-0.05F, 0.05F), 0.0, q(-0.05F, 0.05F));
         D = new Vec3(Mth.clamp(D.x, -var15, var15), Mth.clamp(D.y, var11 * 0.3F, var11 * 0.75), Mth.clamp(D.z, -var17, var17));
         var10000 = new Vec3(var1.getCenter().x, var1.minY, var1.getCenter().z);
      }

      Vec3 var19 = var10000;
      Vec3 var20 = var19.add(D);
      var10000 = var20;
      if (var4 == 0) {
         if (!d.E(j.D(var20).L(), var2, var1)) {
            float var21 = (float)(var9 / 2.0) * 0.8F;
            float var22 = -var21;

            while (var22 <= var21) {
               float var23 = -var21;

               label89: {
                  while (var23 <= var21) {
                     if (var4 != 0) {
                        break label89;
                     }

                     float var24 = (float)(var11 * 0.9F);

                     while (true) {
                        if (var24 >= var11 * 0.3F) {
                           if (var4 != 0) {
                              break;
                           }

                           Vec3 var25 = var19.add(var22, var24, var23);
                           if (var4 == 0) {
                              if (d.E(j.D(var25).L(), var2, var1)) {
                                 D = new Vec3(var22, var24, var23);
                                 return var19.add(D);
                              }

                              var24 -= 0.1F;
                           }

                           if (var4 == 0) {
                              continue;
                           }
                        }

                        var23 += 0.1F;
                        break;
                     }

                     if (var4 != 0) {
                        break;
                     }
                  }

                  var22 += 0.1F;
               }

               if (var4 != 0) {
                  break;
               }
            }
         }

         var10000 = var20;
      }

      return var10000;
   }

   public static Vec3 X(AABB var0, Vec3 var1, double var2) {
      int var10000 = f.p;
      Minecraft var5 = Minecraft.getInstance();
      int var4 = var10000;
      Vec3 var18 = var1;
      if (var4 == 0) {
         label92:
         if (var1 != null) {
            Minecraft var19 = var5;
            if (var4 == 0) {
               if (var5.player == null) {
                  break label92;
               }

               var19 = var5;
            }

            if (var19.level != null) {
               if (i(var0, var1, var2)) {
                  return var1;
               }

               Vec3 var6 = null;
               double var7 = Double.MAX_VALUE;
               double var9 = var0.minX;

               while (true) {
                  if (var9 <= var0.maxX) {
                     if (var4 != 0) {
                        break;
                     }

                     AABB var20 = var0;

                     label77:
                     while (true) {
                        double var11 = var20.minY;

                        while (true) {
                           if (!(var11 <= var0.maxY)) {
                              break label77;
                           }

                           var20 = var0;
                           if (var4 != 0) {
                              break;
                           }

                           double var13 = var0.minZ;

                           label72: {
                              while (var13 <= var0.maxZ) {
                                 if (var4 != 0) {
                                    break label72;
                                 }

                                 label68: {
                                    Vec3 var15 = new Vec3(var9, var11, var13);
                                    if (i(var0, var15, var2)) {
                                       double var16 = var15.distanceToSqr(var1);
                                       if (var4 != 0) {
                                          break label68;
                                       }

                                       if (var16 < var7) {
                                          var7 = var16;
                                          var6 = var15;
                                       }
                                    }

                                    var13 += 0.12;
                                 }

                                 if (var4 != 0) {
                                    break;
                                 }
                              }

                              var11 += 0.12;
                           }

                           if (var4 != 0) {
                              break label77;
                           }
                        }
                     }

                     var9 += 0.12;
                     if (var4 == 0) {
                        continue;
                     }
                  }

                  if (var4 != 0) {
                     return var6;
                  }

                  if (var6 != null) {
                     return var6;
                  }
                  break;
               }

               return var1;
            }
         }

         var18 = var1;
      }

      return var18;
   }

   private static boolean i(AABB var0, Vec3 var1, double var2) {
      int var10000 = f.p;
      Minecraft var5 = Minecraft.getInstance();
      int var4 = var10000;
      Minecraft var11 = var5;
      if (var4 == 0) {
         if (var5.player == null) {
            return false;
         }

         var11 = var5;
      }

      Vec3 var6 = var11.player.getEyePosition();
      double var7 = var6.distanceTo(var1);
      double var16;
      var10000 = (var16 = var7 - var2) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      if (var4 == 0) {
         if (var10000 <= 0) {
            Vec3 var9 = var1.subtract(var6).normalize();
            int var13 = (d.E(var9, var7 + 0.2, var0) ? 1 : 0);
            if (var4 == 0) {
               if (var13 != 0) {
                  BlockHitResult var10 = var5.level.clip(new ClipContext(var6, var1, Block.COLLIDER, Fluid.NONE, var5.player));
                  BlockHitResult var14 = var10;
                  if (var4 == 0) {
                     if (var10 == null) {
                        return true;
                     }

                     var14 = var10;
                  }

                  if (var14.getType() != Type.MISS) {
                     double var17;
                     var13 = (var17 = var6.distanceToSqr(var10.getLocation()) - (var6.distanceToSqr(var1) - 1.0E-4)) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                     if (var4 != 0) {
                        return (var13 != 0);
                     }

                     if (var13 < 0) {
                        return false;
                     }
                  }

                  return true;
               }

               var13 = 0;
            }

            return (var13 != 0);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private static float q(float var0, float var1) {
      return (float)(ThreadLocalRandom.current().nextDouble() * (var1 - var0) + var0);
   }
}
