package com.larpclient.loader.features.q8;

import com.larpclient.hx;
import com.larpclient.loader.uk;
import com.larpclient.loader.features.q8._j.o;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class bn implements uk {
   private double G;
   private long U;
   private double d;
   private double k;
   private double p;
   private long O;
   private o o;
   private o q;
   private static  String a;

   public void prepare(GuiGraphicsExtractor var1, boolean var2, int var3, boolean var4) {
      o var6 = null;
      int var5 = __$h.e;
      if (var2) {
         double var7 = Math.hypot(var1.pose().m00(), var1.pose().m01()) * Minecraft.getInstance().getWindow().getGuiScale();
         var6 = _j.X((int)Math.ceil(2 * var3 * var7), var4);
      }

      if (var4) {
         this.q = var6;
         if (var5 == 0) {
            return;
         }
      }

      this.o = var6;
   }

   public int radius(boolean var1, String var2, int var3, int var4, boolean var5, boolean var6) {
      int var7 = __$h.e;
      o var8 = var1 ? this.o : null;
      o var10000 = var8;
      if (var7 == 0) {
         if (var8 == null) {
            return bb.A(var2, var3, var4, var5);
         }

         var10000 = var8;
      }

      return b2.T(var10000, var3, var6);
   }

   public void draw(
      GuiGraphicsExtractor var1,
      int var2,
      int var3,
      boolean var4,
      String var5,
      int var6,
      int var7,
      hx var8,
      int var9,
      boolean var10,
      double var11,
      boolean var13
   ) {
      int var14;
      o var16;
      label36: {
         var14 = __$h.e;
         boolean var10000 = var4;
         if (var14 == 0) {
            if (!var4) {
               var16 = null;
               break label36;
            }

            var10000 = var13;
         }

         var16 = var10000 ? this.q : this.o;
      }

      label29: {
         o var15 = var16;
         if (var14 == 0) {
            if (var15 == null) {
               break label29;
            }

            b2.F(var1, var2, var3, var15, var6, var9, var11);
         }

         if (var14 == 0) {
            return;
         }
      }

      b2.s(var1, var2, var3, var4 ? a : var5, var6, var7, var8, var9, var10, var11, var13);
   }

   public double spin(boolean var1, double var2) {
      int var4 = __$h.e;
      long var5 = System.nanoTime();
      if (var4 == 0) {
         if (var1) {
            double var7 = Math.clamp((var5 - this.U) / 1.0E9, 0.0, 0.1);
            this.U = var5;
            this.G = (this.G + var7 * Math.toRadians(var2)) % (Math.PI * 2);
            return this.G;
         }

         this.G = 0.0;
         this.U = var5;
      }

      return 0.0;
   }

   public double turnAngle(boolean var1, double var2) {
      long var7;
      label24: {
         int var4 = __$h.e;
         int var10000 = (var1 ? 1 : 0);
         if (var4 == 0) {
            if (!var1) {
               return this.k;
            }

            var7 = this.O;
            if (var4 != 0) {
               break label24;
            }

            long var8;
            var10000 = (var8 = this.O - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
         }

         if ((var10000 == 0)) {
            return this.k;
         }

         var7 = System.nanoTime() - this.O;
      }

      double var5 = Math.clamp(var7 / 1.0E9 / var2, 0.0, 1.0);
      return this.X(var5, var2);
   }

   public void queueTurn(long var1, double var3) {
      double var14;
      label14: {
         int var5 = __$h.e;
         long var10000 = this.O;
         if (var5 == 0) {
            if (this.O == 0L) {
               var14 = 1.0;
               break label14;
            }

            var10000 = var1 - this.O;
         }

         var14 = Math.clamp(var10000 / 1.0E9 / var3, 0.0, 1.0);
      }

      double var6 = var14;
      double var8 = this.X(var6, var3);
      double var10 = this.d(var6, var3);
      double var12 = Math.floor(var8 / (Math.PI * 2)) * 2.0 * Math.PI;
      this.d = var8 - var12;
      this.k = this.k - var12 + (Math.PI / 2);
      this.p = var10;
      this.O = var1;
   }

   private double X(double var1, double var3) {
      double var5 = var1 * var1;
      double var7 = var5 * var1;
      return (2.0 * var7 - 3.0 * var5 + 1.0) * this.d + (var7 - 2.0 * var5 + var1) * this.p * var3 + (3.0 * var5 - 2.0 * var7) * this.k;
   }

   private double d(double var1, double var3) {
      double var5 = var1 * var1;
      return ((6.0 * var5 - 6.0 * var1) * this.d + (3.0 * var5 - 4.0 * var1 + 1.0) * this.p * var3 + (6.0 * var1 - 6.0 * var5) * this.k) / var3;
   }

   public void resetTurn() {
      this.d = this.k = this.p = 0.0;
      this.O = 0L;
   }

   public void reset() {
      this.G = 0.0;
      this.resetTurn();
   }

   public void close() {
      this.reset();
      this.o = this.q = null;
      _j.x();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
