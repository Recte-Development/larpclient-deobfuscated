package com.larpclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class ab {
   public int H;
   public int p;
   public int y;
   public int x = 24;
   public boolean C = true;
   public boolean J = true;
   public boolean G;
   public boolean S;
   public static boolean j;

   public void bounds(int var1, int var2, int var3) {
      this.H = var1;
      this.p = var2;
      this.y = var3;
   }

   public boolean contains(double var1, double var3) {
      boolean var5 = j;
      ab var10000 = this;
      if (!var5) {
         if (!this.C) {
            return false;
         }

         var10000 = this;
      }

      boolean var6 = var10000.J;
      if (!var5) {
         if (!var10000.J) {
            return false;
         }

         var6 = qo.T(var1, var3, this.H, this.p, this.y, this.x);
      }

      return var5 ? var6 : var6;
   }

   public abstract void render(GuiGraphicsExtractor var1, int var2, int var3);

   public boolean click(double var1, double var3, int var5) {
      return false;
   }

   public void drag(double var1, double var3) {
   }

   public void release() {
   }

   public boolean key(int var1) {
      return false;
   }

   public boolean character(int var1) {
      return false;
   }

   public boolean captureMouse(int var1) {
      return false;
   }

   public void blur() {
      this.G = false;
      this.S = false;
      this.release();
   }
}
