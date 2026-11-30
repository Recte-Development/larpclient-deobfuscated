package com.larpclient;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ax extends ab {
   private final BooleanSupplier i;
   private final Consumer<Boolean> U;
   private static  String[] a;
   private static  String[] b;

   public ax(BooleanSupplier var1, Consumer<Boolean> var2) {
      this.i = var1;
      this.U = var2;
      this.x = 52;
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      GuiGraphicsExtractor var16 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(ab.j));
      int var5 = Math.max(1, (this.y - 6) / 2);
      boolean var4 = com.larpclient.DecompiledValues.bool(var10000);
      int var6 = 0;

      int var18;
      int var20;
      int var22;
      int var24;
      label86:
      while (true) {
         if (var6 < 2) {
            if (var4) {
               return;
            }

            var10000 = var6;
            if (!var4) {
               var10000 = var6 == 0 ? 1 : 0;
            }

            int var7 = var10000;
            int var8 = this.H + var6 * (var5 + 6);
            var10000 = var7;
            if (!var4) {
               var10000 = var7 != 0 ? -131587 : -15724526;
            }

            int var9 = var10000;
            var10000 = var7;
            if (!var4) {
               var10000 = var7 != 0 ? -1776409 : -14408664;
            }

            int var10 = var10000;
            GuiGraphicsExtractor var15 = var1;
            var18 = var8;
            var20 = this.p;
            var22 = var5;
            byte var10004 = 36;
            byte var10005 = 6;
            int var10006 = var9;
            if (!var4) {
               hm.O(var1, var8, this.p, var5, 36, 6, var9);
               hm.U(var1, var8, this.p, var5, 36, 6, mk.j);
               var15 = var1;
               var18 = var8 + 5;
               var20 = this.p + 4;
               var22 = 8;
               var10004 = 28;
               var10005 = 2;
               var10006 = var7 != 0 ? -723723 : -15132387;
            }

            hm.O(var15, var18, var20, var22, var10004, var10005, var10006);
            int var11 = 0;

            while (var11 < 3) {
               var16 = var1;
               var18 = var8 + 16;
               var20 = this.p + 7 + var11 * 7;
               var22 = Math.max(1, var5 - 22);
               var24 = 4;
               if (var4) {
                  break label86;
               }

               hm.O(var1, var18, var20, var22, 4, 2, var10);
               var11++;
               if (var4) {
                  break;
               }
            }

            String var19 = var7 != 0 ? "Light" : "Dark";
            var20 = var8 + 4;
            var22 = this.p;
            var10004 = 40;
            if (!var4) {
               var22 = this.p + 40;
               var10004 = (byte)(var7 == (this.i.getAsBoolean() ? 1 : 0) ? mk.a : mk.D);
            }

            ri.W(var1, var19, var20, var22, var10004, ri.r.d);
            var6++;
            if (!var4) {
               continue;
            }
         }

         ax var17 = this;
         if (!var4) {
            if (!this.G) {
               return;
            }

            var17 = this;
         }

         if (!var17.S) {
            return;
         }

         var16 = var1;
         var18 = this.H;
         var20 = this.p;
         var22 = this.y;
         var24 = this.x;
         break;
      }

      hm.B(var16, var18, var20, var22, var24, 6);
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      boolean var6 = ab.j;
      int var10000 = var5;
      if (!var6) {
         label28:
         if (var5 == 0) {
            ax var7 = this;
            if (!var6) {
               if (!this.contains(var1, var3)) {
                  break label28;
               }

               var7 = this;
            }

            double var9;
            int var10001 = (var9 = var1 - (this.H + this.y / 2.0)) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
            if (!var6) {
               var10001 = var10001 < 0 ? 1 : 0;
            }

            var7.U.accept(Boolean.valueOf((var10001 != 0)));
            return true;
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   @Override
   public boolean key(int var1) {
      boolean var2;
      label64: {
         var2 = ab.j;
         int var10000 = var1;
         if (!var2) {
            if (var1 == 263) {
               break label64;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == 262) {
               break label64;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == 32) {
               break label64;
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

      int var10001;
      var10001 = var1;
      label42:
      if (!var2) {
         label33:
         if (var1 != 263) {
            label66: {
               var10001 = var1;
               if (!var2) {
                  if (var1 == 262) {
                     break label66;
                  }

                  var10001 = (com.larpclient.DecompiledValues.integer(this.i.getAsBoolean()));
               }

               if (var2) {
                  break label42;
               }

               if (var10001 == 0) {
                  break label33;
               }
            }

            var10001 = 0;
            break label42;
         }

         var10001 = 1;
      }

      this.U.accept(Boolean.valueOf((var10001 != 0)));
      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
