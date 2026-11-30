package com.larpclient;

import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ap extends ab {
   private final com.larpclient.module.i O;

   public ap(com.larpclient.module.i var1) {
      this.O = var1;
      this.x = 20;
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      int var10000 = (com.larpclient.DecompiledValues.integer(ab.j));
      int var5 = Math.max(1, this.y / this.O.e().size());
      int var6 = 0;
      boolean var4 = com.larpclient.DecompiledValues.bool(var10000);

      while (true) {
         if (var6 < this.O.e().size()) {
            String var7 = this.O.e().get(var6);
            byte var8 = (byte)(com.larpclient.DecompiledValues.byteValue(this.O.b(var7)));
            int var9 = this.H + var6 * var5;
            if (var4) {
               break;
            }

            int var10;
            label71: {
               var10 = Math.max(1, var5 - 3);
               var10000 = var8;
               if (!var4) {
                  if (var8 != 0) {
                     var10000 = b0.readableAccent(mk.T(var9), mk.xf | 0xFF000000);
                     break label71;
                  }

                  var10000 = mk.P;
               }

               var10000 |= -16777216;
            }

            int var11 = var10000;
            byte var15 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
            if (!var4) {
               var15 = (byte)(var15 != 0 ? 7 : 5);
            }

            byte var12 = var15;
            if (var8 != 0) {
               hm.B(var1, var9, this.p, var10, this.x, var12, 5.0F, gb.n(var11, 0.22));
            }

            int var17;
            label62: {
               var17 = var8;
               if (!var4) {
                  if (var8 != 0) {
                     var17 = var11;
                     break label62;
                  }

                  var17 = var11;
               }

               var17 = hm.Q(var17, 0.055);
            }

            hm.O(var1, var9, this.p, var10, this.x, var12, var17);
            byte var18 = var8;
            if (!var4) {
               var18 = (byte)(var8 != 0 ? var11 : mk.j);
            }

            hm.U(var1, var9, this.p, var10, this.x, var12, var18);
            ri.W(var1, ri.m(var7, var5 - 9, ri.r.d), var9 + 4, this.p + 6, b0.controlInk(var11), ri.r.d);
            var6++;
            if (!var4) {
               continue;
            }
         }

         ap var16 = this;
         if (!var4) {
            if (!this.G) {
               break;
            }

            var16 = this;
         }

         if (var16.S) {
            int var10001 = this.H;
            int var10002 = this.p;
            int var10003 = this.y;
            int var10004 = this.x;
            byte var10005 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
            if (!var4) {
               var10005 = (byte)(var10005 != 0 ? 7 : 5);
            }

            hm.B(var1, var10001, var10002, var10003, var10004, var10005);
         }
         break;
      }
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      boolean var6 = ab.j;
      int var10000 = var5;
      if (!var6) {
         label20:
         if (var5 == 0) {
            var10000 = (com.larpclient.DecompiledValues.integer(this.contains(var1, var3)));
            if (!var6) {
               if (var10000 == 0) {
                  break label20;
               }

               var10000 = Math.max(1, this.y / this.O.e().size());
            }

            int var7 = var10000;
            this.O.setValue(this.O.e().get(Math.clamp((int)(var1 - this.H) / var7, 0, this.O.e().size() - 1)));
            return true;
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   @Override
   public boolean key(int var1) {
      boolean var2;
      int var10000;
      var2 = ab.j;
      var10000 = var1;
      label35:
      if (!var2) {
         if (var1 != 263) {
            var10000 = var1;
            if (var2) {
               break label35;
            }

            if (var1 != 262) {
               var10000 = var1;
               if (var2) {
                  break label35;
               }

               if (var1 != 32) {
                  var10000 = var1;
                  if (var2) {
                     break label35;
                  }

                  if (var1 != 257) {
                     return false;
                  }
               }
            }
         }

         var10000 = this.O.e().indexOf(this.O.getValue());
      }

      int var3 = var10000;
      com.larpclient.module.i var4 = this.O;
      List var10001 = this.O.e();
      int var10003 = var1;
      if (!var2) {
         var10003 = var1 == 263 ? -1 : 1;
      }

      var4.setValue((String)var10001.get(Math.floorMod(var3 + var10003, this.O.e().size())));
      return true;
   }
}
