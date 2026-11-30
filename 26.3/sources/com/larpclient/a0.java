package com.larpclient;

import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class a0 extends ab {
   private final String D;
   private final BooleanSupplier K;
   private final boolean L;
   private final boolean s;

   public a0(String var1) {
      this(var1, () -> true);
   }

   public a0(String var1, BooleanSupplier var2) {
      this(var1, var2, false);
   }

   public a0(String var1, BooleanSupplier var2, boolean var3) {
      this(var1, var2, var3, false);
   }

   private a0(String var1, BooleanSupplier var2, boolean var3, boolean var4) {
      a0 var6;
      byte var10001;
      label20: {
         boolean var10000 = ab.j;
         this.D = var1;
         this.K = var2;
         boolean var5 = var10000;
         this.L = var3;
         var6 = this;
         var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(var4));
         if (!var5) {
            this.s = (boolean)var4;
            var6 = this;
            if (var3) {
               var10001 = 16;
               break label20;
            }

            var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(var4));
         }

         if (!var5) {
            var10001 = (byte)(var10001 != 0 ? 26 : 22);
         }
      }

      var6.x = var10001;
      this.J = false;
   }

   public static a0 u(String var0) {
      return new a0(var0, () -> true, false, true);
   }

   public boolean M() {
      return this.K.getAsBoolean();
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      int var15 = 0;
      boolean var4 = ab.j;
      a0 var10000 = this;
      if (!var4) {
         if (!this.C) {
            return;
         }

         var10000 = this;
      }

      if (var10000.s) {
         ri.r var10 = ri.r.e;
         String var11 = ri.m(this.D.toUpperCase(Locale.ROOT), this.y - 48, var10);
         int var12 = ri.p(var11, var10);
         int var13 = this.H + (this.y - var12) / 2;
         int var9 = this.p + 11;
         ri.W(var1, var11, var13, var9 - var10.p() / 2, mk.d, var10);
         qo.n(var1, this.H + 4, var9, var13 - 8 - (this.H + 4), false, mk.G);
         qo.n(var1, var13 + var12 + 8, var9, this.H + this.y - 4 - (var13 + var12 + 8), false, mk.G);
      } else {
         ri.r var5;
         int var6;
         String var7;
         label31: {
            var5 = ri.r.Q;
            var6 = gb.o(mk.D, mk.a, 0.35);
            var7 = ri.m(this.D, this.y - 14, var5);
            var10000 = this;
            if (!var4) {
               if (this.L) {
                  var15 = this.p + 3;
                  break label31;
               }

               var10000 = this;
            }

            var15 = var10000.p + this.x - var5.p() - 4;
         }

         int var8 = var15;
         int var10003 = (com.larpclient.DecompiledValues.integer(this.L));
         if (!var4) {
            var10003 = this.L ? 4 : 10;
         }

         ri.W(var1, var7, this.H + var10003, var8, var6, var5);
      }
   }
}
