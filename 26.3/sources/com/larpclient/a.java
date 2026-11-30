package com.larpclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;

public final class a {
   private a() {
   }

   public static void U(GuiGraphicsExtractor var0, long var1, boolean var3) {
      bz var5 = bz.p;
      int var10000 = gw.v;
      int var6 = var0.guiWidth();
      int var4 = var10000;
      int var7 = var0.guiHeight();
      var0.fill(0, 0, var6, var7, gb.n(-16777216, 1.0 - var5.s(var1, var3)));
      double var8 = var5.l(var1, var3);
      double var21;
      var10000 = (var21 = var8 - 0.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
      if (var4 == 0) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = var6;
      }

      b4.b var10 = b4.y(var10000, var7);
      b5.r var11 = var10.glow();
      double var12 = var8 * var5.G(var1, var3);
      var0.nextStratum();
      var0.blit(
         RenderPipelines.GUI_TEXTURED, g_.m, var11.x(), var11.y(), 0.0F, b4.O, var11.width(), var11.height(), 256, 256, 512, b4.I, gb.n(-1379585, var12 * 0.2)
      );
      b5.r var14 = var10.logo();
      var0.nextStratum();
      var0.pose().pushMatrix();

      try {
         var0.pose().translate(var14.x() + var14.width() / 2.0F, var14.y() + var14.height() / 2.0F);
         var0.pose().rotate((float)var5.w(var1, var3));
         float var15 = (float)var5.b(var1, var3);
         var0.pose().scale(var15, var15);
         var0.blit(
            RenderPipelines.GUI_TEXTURED,
            g_.U,
            -var14.width() / 2,
            -var14.height() / 2,
            0.0F,
            0.0F,
            var14.width(),
            var14.height(),
            64,
            64,
            64,
            64,
            gb.n(-1, var12)
         );
      } finally {
         var0.pose().popMatrix();
      }

      b5.r var19 = var10.title();
      int var16 = var5.Q(var1, var3);
      if (var4 == 0) {
         if (var16 <= 0) {
            return;
         }

         var0.nextStratum();
      }

      var0.blit(
         RenderPipelines.GUI_TEXTURED, g_.m, var19.x(), var19.y(), 0.0F, var16 * 96, var19.width(), var19.height(), 512, 96, 512, b4.I, gb.n(-723722, var8)
      );
   }
}
