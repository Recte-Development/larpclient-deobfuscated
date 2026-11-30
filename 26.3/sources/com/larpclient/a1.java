package com.larpclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class a1 extends ab {
   private final String A;
   private final String U;

   public a1(String var1, String var2) {
      this.A = var1;
      this.U = var2;
      this.J = false;
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      label11: {
         boolean var4 = ab.j;
         if (mk.Q()) {
            hm.H(var1, this.H, this.p, this.y, this.x, mk.n, hm.Q(mk.xf, 0.045), 0.6);
            if (!var4) {
               break label11;
            }
         }

         hm.g(var1, this.H, this.p, this.y, this.x, 6, mk.xf, 0.3);
      }

      ri.W(var1, ri.m(this.A, this.y - 20, ri.r.x), this.H + 10, this.p + 8, mk.a, ri.r.x);
      ri.W(var1, ri.m(this.U, this.y - 20, ri.r.d), this.H + 10, this.p + 21, mk.D, ri.r.d);
   }
}
