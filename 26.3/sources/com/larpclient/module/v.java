package com.larpclient.module;

import java.util.SplittableRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class v implements b {
   private final SplittableRandom z = new SplittableRandom();
   private final c d = new c(c.C);
   private final k g = new k();
   private boolean O;
   private float L;
   private float F;
   private float a;
   private float G;
   private float m;
   private float o;
   private float A;
   private float H;
   private int w;

   @Override
   public e rotate(e var1, e var2, LivingEntity var3, boolean var4, boolean var5) {
      boolean var29 = false;
      v var31 = null;
      boolean var6;
      e var28;
      boolean var10000 = v6.q;
      LocalPlayer var7 = Minecraft.getInstance().player;
      var6 = var10000;
      var28 = var1;
      label99:
      if (!var6) {
         if (var1 != null) {
            var28 = var2;
            if (var6) {
               break label99;
            }

            if (var2 != null && var3 != null && var7 != null) {
               var29 = var4;
               label89:
               if (!var6) {
                  if (var4 == false) {
                     var29 = var5;
                     if (var6) {
                        break label89;
                     }

                     if (var5 != false) {
                        var29 = (0 != 0);
                        break label89;
                     }
                  }

                  var29 = (1 != 0);
               }

               byte var8;
               double var13;
               float var15;
               float var16;
               float var19;
               label103: {
                  var8 = (byte)((byte)(var29 ? 1 : 0) ? 1 : 0);
                  this.d.I();
                  double var9 = var3.getX() - var7.getX();
                  double var11 = var3.getZ() - var7.getZ();
                  var13 = var9 * var9 + var11 * var11;
                  var15 = j.M(var1.N, this.m(var1, var2, var13, (var8 != 0)));
                  var16 = Mth.clamp(var2.X, -90.0F, 90.0F);
                  float var17 = var15 - var1.N;
                  float var18 = var16 - var1.X;
                  var19 = (float)Math.hypot(var17, var18);
                  int var30 = var8;
                  if (!var6) {
                     if (var8 != 0) {
                        this.H = 0.0F;
                        this.w = 0;
                        if (!var6) {
                           break label103;
                        }
                     }

                     float var32;
                     var30 = (var32 = var19 - 25.0F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                  }

                  label104: {
                     if (!var6) {
                        label71: {
                           if (var30 > 0) {
                              var31 = this;
                              if (var6) {
                                 break label71;
                              }

                              if (this.w <= 0) {
                                 var31 = this;
                                 if (var6) {
                                    break label71;
                                 }

                                 if (this.z.nextDouble() < 0.18) {
                                    this.H = (float)(this.z.nextDouble() * 2.5 - 1.25);
                                    this.w = this.z.nextInt(4, 10);
                                    if (!var6) {
                                       break label103;
                                    }
                                 }
                              }
                           }

                           var31 = this;
                        }

                        if (var6) {
                           break label104;
                        }

                        var30 = var31.w;
                     }

                     if (var30 > 0) {
                        this.w--;
                        this.H *= 0.65F;
                        if (!var6) {
                           break label103;
                        }
                     }

                     var31 = this;
                  }

                  var31.H = 0.0F;
               }

               float var20 = var8 != 0 ? 0.0F : this.x(var19, var13, (boolean)var4, (boolean)var5);
               this.L(var20);
               this.F(var3, var15 + this.H, var16, var20);
               float var21 = this.d.G(var19, (var8 != 0));
               float var22 = this.d.i(c.d.x) * 0.07F;
               float var23 = this.d.i(c.d.v) * 0.055F;
               float var24 = this.d.b(c.d.x, (var8 != 0));
               float var25 = this.d.b(c.d.v, (var8 != 0));
               float var26 = this.t(this.o - var1.N, 20.0F, 54.0F, 42.0F, var21, var22, var24, (var8 != (byte)(false ? 1 : 0)), (var5 != false));
               float var27 = this.t(this.A - var1.X, 14.0F, 42.0F, 28.0F, var21, var23, var25, (var8 != (byte)(false ? 1 : 0)), (var5 != false));
               if (var8 == 0) {
                  var27 += this.d.A(var26);
               }

               return new e(var1.N + var26, Mth.clamp(var1.X + var27, -90.0F, 90.0F));
            }
         }

         var28 = var1;
      }

      if (!var6) {
         var28 = var28 != null ? var1 : var2;
      }

      return var28;
   }

   public e i(e var1, e var2) {
      return this.g.r(var1, var2);
   }

   private float m(e var1, e var2, double var3, boolean var5) {
      label42: {
         boolean var6 = v6.q;
         byte var10000 = (byte)(var5 ? 1 : 0);
         if (!var6) {
            if (var5 != false) {
               break label42;
            }

            double var9;
            var10000 = (byte)((var9 = var3 - 0.16F) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1));
         }

         if (!var6) {
            if (var10000 >= 0) {
               break label42;
            }

            if (var6) {
               return this.L;
            }

            var10000 = (byte)(this.O ? 1 : 0);
         }

         if (var10000 == 0) {
            return var1.N;
         }

         return this.L;
      }

      this.L = var2.N;
      this.O = true;
      return this.L;
   }

   private float x(float var1, double var2, boolean var4, boolean var5) {
      boolean var6 = v6.q;
      double var9;
      int var10000 = (var9 = var2 - 0.16F) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      if (!var6) {
         if (var10000 < 0) {
            return 0.0F;
         }

         var10000 = (var4 ? 1 : 0);
      }

      label30: {
         if (!var6) {
            if (var10000 != 0) {
               break label30;
            }

            var10000 = (var5 ? 1 : 0);
         }

         if (var10000 == 0) {
            return 0.0F;
         }
      }

      float var7 = 1.0F - Mth.clamp(var1 / 14.0F, 0.0F, 1.0F);
      float var8 = var7;
      float var10001 = var7;
      if (!var6) {
         var8 = var7 * var7;
         var10001 = var4 != false ? 0.35F : 0.65F;
      }

      return var8 * var10001;
   }

   private void L(float var1) {
      boolean var2 = v6.q;
      float var10000 = var1;
      if (!var2) {
         if (var1 <= 1.0E-5F) {
            this.F *= 0.5F;
            this.a *= 0.5F;
            this.G = 0.0F;
            this.m = 0.0F;
            return;
         }

         var10000 = this.q() * (0.22F + var1 * 0.22F);
      }

      float var3 = var10000;
      float var4 = this.q() * (0.15F + var1 * 0.15F);
      this.G = Mth.clamp(this.G * 0.68F + var3, -0.65F, 0.65F);
      this.m = Mth.clamp(this.m * 0.68F + var4, -0.45F, 0.45F);
      this.F = Mth.clamp(this.F + this.G, -4.1F, 4.1F);
      this.a = Mth.clamp(this.a + this.m, -2.85F, 2.85F);
   }

   private void F(LivingEntity var1, float var2, float var3, float var4) {
      v var9 = null;
      boolean var5 = v6.q;
      float var10000 = var4;
      if (!var5) {
         if (var4 <= 1.0E-5F) {
            this.o = var2;
            this.A = var3;
            return;
         }

         var10000 = var2 + this.F * var4;
      }

      float var10;
      label32: {
         float var6 = var10000;
         float var7 = Mth.clamp(var3 + this.a * var4, -90.0F, 90.0F);
         LivingEntity var8 = var1;
         var10 = var6;
         float var10002 = var7;
         if (!var5) {
            if (V(var1, var6, var7)) {
               this.o = var6;
               this.A = var7;
               return;
            }

            var9 = this;
            var10 = this.F;
            if (var5) {
               break label32;
            }

            this.F *= 0.5F;
            this.a *= 0.5F;
            var6 = var2 + this.F * var4;
            var7 = Mth.clamp(var3 + this.a * var4, -90.0F, 90.0F);
            var8 = var1;
            var10 = var6;
            var10002 = var7;
         }

         if (V(var8, var10, var10002)) {
            this.o = var6;
            this.A = var7;
            return;
         }

         this.F = this.a = this.G = this.m = 0.0F;
         this.o = var2;
         var9 = this;
         var10 = var3;
      }

      var9.A = var10;
   }

   private float t(float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, boolean var9) {
      boolean var10000 = v6.q;
      float var11 = Math.abs(var1);
      boolean var10 = var10000;
      float var18 = var11;
      if (!var10) {
         if (var11 <= 1.0E-5F) {
            return 0.0F;
         }

         var18 = Mth.clamp(var11 / var4, 0.0F, 1.0F);
      }

      float var14;
      float var15;
      label42: {
         label41: {
            float var12 = var18;
            float var13 = var12 * var12 * (3.0F - 2.0F * var12);
            var14 = Math.min(var11, var2 + (var3 - var2) * var13);
            var10000 = var8;
            if (!var10) {
               if (var8) {
                  break label41;
               }

               var10000 = var9;
            }

            if (var10000) {
               float var16 = 0.78F + (float)this.z.nextDouble() * 0.22000003F;
               var15 = Mth.clamp(var16 * var5 * var7 + var6, 0.65F, 1.08F);
               if (!var10) {
                  break label42;
               }
            }
         }

         var15 = Mth.clamp(var7 + var6 * 0.18F, 0.92F, 1.15F);
      }

      label31: {
         var10000 = var8;
         if (!var10) {
            if (var8) {
               break label31;
            }

            var10000 = var9;
         }

         if (var10000) {
            float var17 = Math.min(var11, Math.min(var3, var14 * var15));
            if (!var10) {
               return Math.copySign(var17, var1);
            }
         }
      }

      float var21 = Math.min(var11, Math.min(var3, Math.max(var14 * var15, var11 * 0.93F)));
      return Math.copySign(var21, var1);
   }

   private float q() {
      return (float)(this.z.nextDouble() * 2.0 - 1.0);
   }

   private static boolean V(LivingEntity var0, float var1, float var2) {
      LocalPlayer var4 = Minecraft.getInstance().player;
      AABB var5 = var0.getBoundingBox();
      boolean var10000 = v6.q;
      double var6 = Math.min(0.0125, Math.max(0.0, var5.getXsize() * 0.25));
      boolean var3 = var10000;
      double var8 = Math.min(0.0125, Math.max(0.0, var5.getYsize() * 0.25));
      double var10 = Math.min(0.0125, Math.max(0.0, var5.getZsize() * 0.25));
      AABB var12 = new AABB(var5.minX + var6, var5.minY + var8, var5.minZ + var10, var5.maxX - var6, var5.maxY - var8, var5.maxZ - var10);
      Vec3 var13 = var4.getEyePosition();
      var10000 = var12.contains(var13);
      if (!var3) {
         if (!var10000) {
            Vec3 var14 = j.A(var1, var2);
            double var15 = var13.distanceTo(var12.getCenter()) + Math.max(var12.getXsize(), Math.max(var12.getYsize(), var12.getZsize())) + 1.0;
            return var12.clip(var13, var13.add(var14.scale(var15))).isPresent();
         }

         var10000 = true;
      }

      return var10000;
   }

   @Override
   public float yawSpeed() {
      return 22.0F;
   }

   @Override
   public float pitchSpeed() {
      return 14.0F;
   }

   @Override
   public void reset() {
      this.O = false;
      this.L = 0.0F;
      this.F = this.a = this.G = this.m = 0.0F;
      this.o = this.A = 0.0F;
      this.H = 0.0F;
      this.w = 0;
      this.d.S();
      this.g.R();
   }

   @Override
   public void targetChanged(LivingEntity var1) {
      this.reset();
   }
}
