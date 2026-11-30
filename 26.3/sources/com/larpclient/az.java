package com.larpclient;

import java.util.function.IntConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class az extends ab {
   private static final int[] Q = new int[]{-15198181, -1096636, -429290, -1395960, -14498466, -16337196, -12877066, -5745161, -1292135};
   private final IntConsumer E;
   private int e;

   public az(IntConsumer var1) {
      this.E = var1;
      this.x = 18;
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      az var10 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(ab.j));
      int var5 = Math.max(1, this.y / Q.length);
      int var6 = Math.min(12, var5 - 1);
      int var7 = 0;
      boolean var4 = com.larpclient.DecompiledValues.bool(var10000);

      while (var7 < Q.length) {
         label47: {
            int var8;
            label48: {
               var8 = this.H + var7 * var5;
               hm.O(var1, var8, this.p + 2, var6, var6, 4, Q[var7]);
               bo.J(var1, var8, this.p + 2, var6, var6, 4.0F, gb.b(mk.G, 1.6), gb.b(mk.I, 2.0));
               var10000 = mk.W;
               if (!var4) {
                  if (mk.W == Q[var7]) {
                     bo.M(var1, var8 - 2, this.p, var6 + 4, var6 + 4, 6.0F, gb.n(mk.a, 0.8));
                  }

                  var10 = this;
                  if (var4) {
                     break label48;
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(this.G));
               }

               if (var10000 == 0) {
                  break label47;
               }

               var10 = this;
            }

            if (!var4) {
               if (!var10.S) {
                  break label47;
               }

               var10 = this;
            }

            if (var10.e == var7) {
               hm.B(var1, var8 - 2, this.p, var6 + 4, var6 + 4, 6);
            }
         }

         var7++;
         if (var4) {
            break;
         }
      }
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      boolean var6 = ab.j;
      int var10000 = var5;
      if (!var6) {
         label20:
         if (var5 == 0) {
            az var7 = this;
            double var10001 = var1;
            if (!var6) {
               if (!this.contains(var1, var3)) {
                  break label20;
               }

               var7 = this;
               var10001 = var1 - this.H;
            }

            var7.e = Math.clamp((int)var10001 / Math.max(1, this.y / Q.length), 0, Q.length - 1);
            this.E.accept(Q[this.e]);
            return true;
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   @Override
   public boolean key(int var1) {
      boolean var2;
      label55: {
         var2 = ab.j;
         int var10000 = var1;
         if (!var2) {
            if (var1 == 263) {
               break label55;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == 262) {
               break label55;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == 32) {
               break label55;
            }

            var10000 = var1;
         }

         if (var2) {
            return com.larpclient.DecompiledValues.bool(var10000);
         }

         if (var10000 != 257) {
            return false;
         }
      }

      int var10002;
      label33: {
         var10002 = var1;
         if (!var2) {
            if (var1 == 263) {
               var10002 = -1;
               break label33;
            }

            var10002 = var1;
         }

         if (!var2) {
            var10002 = var10002 == 262 ? 1 : 0;
         }
      }

      this.e = Math.floorMod(this.e + var10002, Q.length);
      this.E.accept(Q[this.e]);
      return true;
   }
}
