package com.larpclient.module;

import java.util.SplittableRandom;
import net.minecraft.util.Mth;

public final class c {
   public static final c.v C = new c.v(
      5, 0.68F, 1.1F, 2, 5, 0.09F, 0.56F, 0.04F, 18.0F, 0.34, 0.78F, 0.12F, 0.48F, 0.19F, 0.23F, 0.1, 0.07F, 0.042F, 0.32F, 0.062F
   );
   public static final c.v N = new c.v(
      9, 0.74F, 1.14F, 1, 4, 0.125F, 0.66F, 0.048F, 24.0F, 0.28, 0.72F, 0.15F, 0.54F, 0.24F, 0.27F, 0.28, 0.055F, 0.055F, 0.35F, 0.078F
   );
   private final SplittableRandom L;
   private final c.v O;
   private final c.f x;
   private final c.f r;
   private float H;
   private boolean W;
   private float J;
   private float b;

   public c(c.v var1) {
      this(var1, new SplittableRandom());
   }

   public c(c.v var1, SplittableRandom var2) {
      this.L = var2;
      this.O = var1;
      this.x = new c.f(var1.noiseSources());
      this.r = new c.f(var1.noiseSources());
      this.S();
   }

   public void S() {
      this.Z(this.x, 1.0F);
      this.Z(this.r, 0.86F);
      this.H = this.E(-this.O.wristLimit(), this.O.wristLimit());
      this.W = false;
      this.J = 0.0F;
      this.b = 1.0F;
   }

   public float i(c.d var1) {
      boolean var2;
      c.f var3;
      label27: {
         boolean var10000 = v6.q;
         var3 = this.p(var1);
         var2 = var10000;
         c var9 = this;
         if (!var2) {
            this.P(var3);
            if (!(this.L.nextDouble() < this.O.additionalNoiseRefreshChance())) {
               break label27;
            }

            var9 = this;
         }

         var9.P(var3);
      }

      float var4 = 0.0F;
      float[] var5 = var3.a;
      int var6 = var5.length;
      int var7 = 0;

      float var10;
      while (true) {
         if (var7 < var6) {
            var10 = var5[var7];
            if (var2) {
               break;
            }

            float var8 = var10;
            var4 += var8;
            var7++;
            if (!var2) {
               continue;
            }
         }

         var10 = Mth.clamp(var4 / var3.a.length, -1.0F, 1.0F);
         break;
      }

      return var10;
   }

   public float b(c.d var1, boolean var2) {
      boolean var3 = v6.q;
      c.f var4 = this.p(var1);
      if (!var3) {
         if (var4.o <= 0) {
            float var5 = var1 == c.d.v ? 0.86F : 1.0F;
            var4.G = 1.0F + (this.E(this.O.minimumGain(), this.O.maximumGain()) - 1.0F) * var5;
            var4.o = this.L.nextInt(this.O.minimumGainDuration(), this.O.maximumGainDuration() + 1);
         }

         var4.o--;
      }

      float var7 = this.O.gainAdjustmentPerTick();
      c.f var10000 = var4;
      if (!var3) {
         var4.Y = var4.Y + Mth.clamp(var4.G - var4.Y, -var7, var7);
         if (!var2) {
            return var4.Y;
         }

         var10000 = var4;
      }

      float var6 = (var10000.Y - 1.0F) * this.O.precisionGainCompression();
      return 1.0F + Mth.clamp(var6, -this.O.maximumPrecisionGainDeviation(), this.O.maximumPrecisionGainDeviation());
   }

   public float G(float var1, boolean var2) {
      c var6 = null;
      c var8 = null;
      label73: {
         boolean var3;
         float var4;
         label74: {
            var3 = v6.q;
            boolean var10000 = var2;
            if (!var3) {
               if (var2) {
                  break label73;
               }

               var4 = var1;
               if (var3) {
                  break label74;
               }

               var10000 = Float.isFinite(var1);
            }

            if (!var10000) {
               break label73;
            }

            var4 = var1;
         }

         label76: {
            float var9;
            int var5 = (var9 = var4 - this.O.subMovementThreshold()) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
            if (!var3) {
               label56: {
                  if (var5 > 0) {
                     var6 = this;
                     if (var3) {
                        break label56;
                     }

                     if (!this.W) {
                        var6 = this;
                        if (var3) {
                           break label56;
                        }

                        if (this.L.nextDouble() < this.O.subMovementProbability()) {
                           this.W = true;
                           this.J = 0.0F;
                           this.b = this.O.ballisticMinimum() + (float)this.L.nextDouble() * this.O.ballisticRange();
                        }
                     }
                  }

                  var6 = this;
               }

               if (var3) {
                  break label76;
               }

               var5 = (var6.W ? 1 : 0);
            }

            if (var5 == 0) {
               return 1.0F;
            }

            this.J = this.J + this.O.subMovementProgressPerTick();
            var6 = this;
         }

         label78: {
            var4 = var6.J;
            if (!var3) {
               if (var6.J < 1.0F) {
                  return this.b;
               }

               var8 = this;
               if (var3) {
                  break label78;
               }

               var4 = this.J;
            }

            if (var4 < 1.75F) {
               return this.O.correctionMinimum() + (float)this.L.nextDouble() * this.O.correctionRange();
            }

            var8 = this;
         }

         var8.U();
         return 1.0F;
      }

      this.U();
      return 1.0F;
   }

   public float A(float var1) {
      return var1 * this.O.wristPitchCoupling() * Mth.sin(this.H);
   }

   public void I() {
      boolean var1 = v6.q;
      c var10000 = this;
      if (!var1) {
         if (!(this.L.nextDouble() < this.O.wristUpdateChance())) {
            return;
         }

         var10000 = this;
      }

      var10000.H = Mth.clamp(this.H + this.E(-this.O.wristAngleChange(), this.O.wristAngleChange()), -this.O.wristLimit(), this.O.wristLimit());
   }

   private void Z(c.f var1, float var2) {
      int var4 = 0;
      boolean var3 = v6.q;

      while (true) {
         if (var4 < var1.a.length) {
            var1.a[var4] = this.a();
            if (var3) {
               break;
            }

            var4++;
            if (!var3) {
               continue;
            }
         }

         var1.Y = 1.0F;
         var1.G = 1.0F + (this.E(this.O.minimumGain(), this.O.maximumGain()) - 1.0F) * var2;
         var1.o = this.L.nextInt(this.O.minimumGainDuration(), this.O.maximumGainDuration() + 1);
         break;
      }
   }

   private void P(c.f var1) {
      var1.a[this.L.nextInt(var1.a.length)] = this.a();
   }

   private c.f p(c.d var1) {
      return var1 == c.d.x ? this.x : this.r;
   }

   private void U() {
      this.W = false;
      this.J = 0.0F;
      this.b = 1.0F;
   }

   private float a() {
      return (float)(this.L.nextDouble() * 2.0 - 1.0);
   }

   private float E(float var1, float var2) {
      return var1 + (float)this.L.nextDouble() * (var2 - var1);
   }

   public enum d {
      x(),
      v();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   private static final class f {
      final float[] a;
      float Y;
      float G;
      int o;

      f(int var1) {
         this.a = new float[var1];
      }
   }

   public record v(
      int noiseSources,
      float minimumGain,
      float maximumGain,
      int minimumGainDuration,
      int maximumGainDuration,
      float gainAdjustmentPerTick,
      float precisionGainCompression,
      float maximumPrecisionGainDeviation,
      float subMovementThreshold,
      double subMovementProbability,
      float ballisticMinimum,
      float ballisticRange,
      float correctionMinimum,
      float correctionRange,
      float subMovementProgressPerTick,
      double additionalNoiseRefreshChance,
      float wristUpdateChance,
      float wristAngleChange,
      float wristLimit,
      float wristPitchCoupling
   ) {
   }
}
