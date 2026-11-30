package com.larpclient;

import com.larpclient.module.Module;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class av extends ab {
   private final String Z;
   private final Module s;
   private final sk V;
   private static  String[] a;
   private static  String[] b;

   av(String var1, Module var2) {
      this.Z = var1;
      this.s = var2;
      this.x = 26;
      this.V = new sk(var2.isEnabled() ? 1.0 : 0.0);
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      boolean var4;
      String var10;
      label34: {
         var4 = mz.Y;
         av var10000 = this;
         if (!var4) {
            if (this.Z.isEmpty()) {
               var10 = this.s.isEnabled() ? "Enabled" : "Disabled";
               break label34;
            }

            var10000 = this;
         }

         var10 = var10000.Z;
      }

      String var5 = var10;
      double var6 = this.V.L(this.s.isEnabled() ? 1.0 : 0.0, 180);
      int var8 = gb.o(mk.D, b0.readableAccent(mk.T(this.H), mk.l), var6);
      ri.r var9 = ri.r.d;
      ri.W(var1, ri.m(var5, this.y - 38, var9), this.H + 4, this.p + (this.x - var9.p()) / 2, var8, var9);
      hm.X(var1, this.H + this.y - 28, this.p + (this.x - 13) / 2, var6);
      av var11 = this;
      if (!var4) {
         if (!this.G) {
            return;
         }

         var11 = this;
      }

      if (var11.S) {
         hm.B(var1, this.H + this.y - 28, this.p + (this.x - 13) / 2, 24, 13, 6);
      }
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      boolean var6 = mz.Y;
      int var10000 = var5;
      if (!var6) {
         label20:
         if (var5 == 0) {
            av var7 = this;
            if (!var6) {
               if (!this.contains(var1, var3)) {
                  break label20;
               }

               var7 = this;
            }

            var7.p();
            return true;
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   @Override
   public boolean key(int var1) {
      boolean var2 = mz.Y;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.C));
      if (!var2) {
         if (this.C) {
            if (var2) {
               return this.J;
            }

            if (this.J) {
               if (var2) {
                  return this.G;
               }

               label25:
               if (this.G) {
                  var10000 = var1;
                  if (!var2) {
                     if (var1 != 257) {
                        if (var2) {
                           return com.larpclient.DecompiledValues.bool(var1);
                        }

                        if (var1 != 32) {
                           break label25;
                        }
                     }

                     this.p();
                     var10000 = 1;
                  }

                  return com.larpclient.DecompiledValues.bool(var10000);
               }
            }
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private void p() {
      this.s.toggle();
      bf.b(this.s.isEnabled() ? bf.z.H : bf.z.t);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
