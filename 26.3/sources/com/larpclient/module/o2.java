package com.larpclient.module;

import com.larpclient.ed;
import com.larpclient.gk;
import com.larpclient.hh;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;

public final class o2 extends Screen implements ed {
   private static final int q = 11;
   private int p;
   private static  String[] a;
   private static  String[] b;

   private o2() {
      super(Component.literal("Casino log"));
   }

   public static void O() {
      Minecraft.getInstance().gui.setScreen(new o2());
   }

   public static void N() {
      boolean var10000 = vd.P;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var2 = var1;
      if (!var0) {
         if (var1.gui.screen() != null) {
            return;
         }

         var2 = var1;
      }

      var2.gui.setScreen(new o2());
   }

   public boolean isPauseScreen() {
      return false;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      this.p = Math.max(0, this.p - (int)Math.signum(var7) * 3);
      return true;
   }

   public boolean keyPressed(KeyEvent var1) {
      boolean var2 = vd.P;
      int var10000 = gk.t(var1);
      if (!var2) {
         if (var10000 == 67) {
            hh.t();
            this.p = 0;
            return true;
         }

         var10000 = (super.keyPressed(var1) ? 1 : 0);
      }

      return (boolean)(var10000 != 0);
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      boolean var10000 = vd.P;
      super.extractRenderState(var1, var2, var3, var4);
      boolean var5 = var10000;
      int var6 = Math.max(1, Math.min(520, this.width - 24));
      int var7 = Math.max(1, Math.min(300, this.height - 24));
      int var8 = (this.width - var6) / 2;
      int var9 = (this.height - var7) / 2;
      var1.fill(var8, var9, var8 + var6, var9 + var7, -804253672);
      var1.text(this.font, "Casino log   Scroll to move, C clears, Esc closes", var8 + 8, var9 + 6, -1513232);
      List var10 = hh.i();
      int var11 = Math.max(1, (var7 - 28) / 11);
      int var12 = Math.max(0, var10.size() - this.p);
      int var13 = Math.max(0, var12 - var11);
      int var14 = var9 + 22;
      int var15 = var13;

      while (true) {
         if (var15 < var12) {
            String var16 = this.font.plainSubstrByWidth((String)var10.get(var15), var6 - 16);
            var1.text(this.font, var16, var8 + 8, var14, -3618600);
            if (var5) {
               break;
            }

            var14 += 11;
            var15++;
            if (!var5) {
               continue;
            }
         }

         if (var10.isEmpty()) {
            var1.text(this.font, "No game events yet", var8 + 8, var14, -7829352);
         }
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
