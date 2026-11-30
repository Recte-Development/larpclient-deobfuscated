package com.larpclient.module;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class on implements b {
   private final Random A = new Random();
   private final float[] e = new float[30];
   private int J;
   private int z;
   private int P;

   public on() {
      this.reset();
   }

   @Override
   public e rotate(e var1, e var2, LivingEntity var3, boolean var4, boolean var5) {
      int var17 = 0;
      on var19 = null;
      boolean var20 = false;
      boolean var6;
      e var10000;
      var6 = v6.q;
      var10000 = var1;
      label103:
      if (!var6) {
         if (var1 != null) {
            var10000 = var2;
            if (var6) {
               break label103;
            }

            if (var2 != null) {
               Minecraft var7;
               label107: {
                  var7 = Minecraft.getInstance();
                  System.arraycopy(this.e, 0, this.e, 1, 29);
                  on var15 = this;
                  if (!var6) {
                     this.e[0] = var2.X;
                     this.J++;
                     if (var4 != false) {
                        this.P = 2;
                        if (!var6) {
                           break label107;
                        }
                     }

                     var15 = this;
                  }

                  if (!var6) {
                     if (var15.P <= 0) {
                        break label107;
                     }

                     var15 = this;
                  }

                  var15.P--;
               }

               label83: {
                  Minecraft var16 = var7;
                  if (!var6) {
                     if (var7.player == null) {
                        var17 = 0;
                        break label83;
                     }

                     var16 = var7;
                  }

                  var17 = var16.player.tickCount;
               }

               float var9;
               float var10;
               float var13;
               float var14;
               label77: {
                  label108: {
                     float var8 = var17 + var7.getDeltaTracker().getGameTimeDeltaPartialTick(false);
                     var9 = (float)(Math.sin(var8 * 0.4000000008323731) * 3.0 + Math.sin(var8 * 0.9500002390239708 + 1.4000004888461306) * 2.0);
                     var10 = (float)(Math.cos(var8 * 0.5F + 0.7000001555309916) * 0.5 + Math.cos(var8 * 0.7800000620494261 + 3.10000031689524) * 1.5);
                     int var11 = Mth.clamp(10 - this.J, 0, 29);
                     float var12 = this.e[var11] + var10 * 1.5F;
                     var13 = this.S(var1.X, var12, this.w(0.1F, 0.5F));
                     var14 = this.S(var1.N, var2.N + var9, this.w(0.1F, 0.4F));
                     byte var18 = (byte)(var4 ? 1 : 0);
                     if (!var6) {
                        if (var4 == false) {
                           var19 = this;
                           if (var6) {
                              break label77;
                           }

                           if (this.P <= 0) {
                              break label108;
                           }
                        }

                        var18 = (byte)(var5 ? 1 : 0);
                     }

                     if (var18 == 0) {
                        var14 = var2.N;
                        var13 = var2.X;
                     }

                     var9 = Mth.clamp(var9, -0.05F, 0.05F);
                     var10 = Mth.clamp(var10, -0.05F, 0.05F);
                  }

                  var19 = this;
               }

               var20 = var19.J;
               label66:
               if (!var6) {
                  if (var19.J <= 4) {
                     var20 = this.z;
                     if (var6) {
                        break label66;
                     }

                     if (this.z % 2 == 0 && var7.player != null) {
                        var20 = var4;
                        if (var6) {
                           break label66;
                        }

                        if (var4 == false) {
                           var14 = v6.C();
                        }
                     }
                  }

                  var20 = var4;
               }

               if (var20 != false) {
                  this.z++;
                  this.J = 0;
               }

               return new e(var14 + var9, Mth.clamp(var13 + var10, -90.0F, 90.0F));
            }
         }

         var10000 = var1;
      }

      if (!var6) {
         var10000 = var10000 != null ? var1 : var2;
      }

      return var10000;
   }

   private float S(float var1, float var2, float var3) {
      boolean var10000 = v6.q;
      float var5 = Mth.clamp(var3, 0.0F, 1.0F);
      float var6 = j.b(var1, var2);
      boolean var4 = var10000;
      float var8 = Math.abs(var6);
      if (!var4) {
         if (var8 < 0.5F) {
            return var2;
         }

         var8 = j.F(var1, var1 + var6 * var5);
      }

      float var7 = var8;
      float var9 = j.b(var7, var2);
      if (!var4) {
         var9 = Math.abs(var9) < 0.5F ? var2 : var7;
      }

      return var9;
   }

   private float w(float var1, float var2) {
      return var1 + this.A.nextFloat() * (var2 - var1);
   }

   @Override
   public int ticksToReach(e var1, e var2) {
      boolean var3 = v6.q;
      e var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return 0;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 == null) {
            return 0;
         }

         var10000 = var1;
      }

      float var4 = Math.abs(j.b(var10000.N, var2.N));
      float var5 = Math.abs(var2.X - var1.X);
      return Mth.clamp((int)Math.ceil(Math.max(var4 / 45.0F, var5 / 25.0F)), 0, 8);
   }

   @Override
   public float yawSpeed() {
      return 45.0F;
   }

   @Override
   public float pitchSpeed() {
      return 25.0F;
   }

   @Override
   public void reset() {
      Arrays.fill(this.e, s() ? v6.k$F() : 0.0F);
      this.J = 0;
      this.z = 0;
      this.P = 0;
   }

   private static boolean s() {
      boolean var10000 = v6.q;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      return var2.player != null;
   }

   @Override
   public void targetChanged(LivingEntity var1) {
      Arrays.fill(this.e, s() ? v6.k$F() : 0.0F);
      this.J = 0;
   }
}
