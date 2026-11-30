package com.larpclient.mixin;

import com.larpclient.bv;
import com.larpclient.gr;
import com.larpclient.hw;
import com.larpclient.k0;
import com.larpclient.ra;
import com.larpclient.module.ow;
import com.larpclient.module.xk;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Screen.class, remap = false)
public abstract class GuiContainerAnimationMixin implements bv, hw {
   @Shadow
   public int width;
   @Shadow
   public int height;
   @Unique
   private long k;
   @Unique
   private float B = 1.0F;
   @Unique
   private boolean j;
   @Unique
   private boolean W;
   @Unique
   private ra h;
   @Unique
   private boolean Y;

   @Override
   public void larpOpenMenuPopup() {
      this.h = new ra();
   }

   @Override
   public ra larpMenuPopup() {
      return this.h;
   }

   @Override
   public boolean larpDrawingMenuPopup() {
      return this.Y;
   }

   @Inject(method = "init(II)V", at = @At("TAIL"))
   private void opened(int var1, int var2, CallbackInfo var3) {
      this.k = System.nanoTime();
      this.B = 1.0F;
   }

   @Override
   public float larpContainerScale() {
      return this.B;
   }

   @WrapMethod(method = "extractRenderStateWithTooltipAndSubtitles")
   private void entrance(GuiGraphicsExtractor var1, int var2, int var3, float var4, Operation<Void> var5) {
      Minecraft var6 = Minecraft.getInstance();
      if (this.h != null && var6.level == null) {
         k0.h var7 = this.h.n(System.nanoTime(), var6.gui.overlay() == null && var6.isWindowActive(), hw.K());
         if (!this.h.Q()) {
            var1.pose().pushMatrix();
            var1.pose().mul(var7.matrix(this.width / 2.0, this.height / 2.0));
            this.Y = true;

            try {
               var5.call(new Object[]{var1, (int)Math.round(var7.localX(var2, this.width / 2.0)), (int)Math.round(var7.localY(var3, this.height / 2.0)), var4});
            } finally {
               this.Y = false;
               var1.pose().popMatrix();
            }

            return;
         }
      }

      gr.p var16 = ow.M((Screen)this);
      if (var16 == null) {
         this.p(var1, var2, var3, var4, var5);
      } else {
         var1.nextStratum();
         ow.d(var1, this.width, this.height);
         Minecraft.getInstance().gui.hud.extractDeferredSubtitles();
         double[] var8 = var16.inverse(var2, var3);

         try {
            gr.Z(var1, var16, true, () -> this.p(var1, (int)Math.floor(var8[0]), (int)Math.floor(var8[1]), var4, var5));
         } finally {
            var1.nextStratum();
            gr.F(this.B, this.width / 2.0, this.height / 2.0);
         }
      }
   }

   @Unique
   private void p(GuiGraphicsExtractor var1, int var2, int var3, float var4, Operation<Void> var5) {
      xk var6 = xk.e();
      this.j = this instanceof AbstractContainerScreen && var6 != null && var6.O();
      this.B = this.j ? var6.j(this.k) : 1.0F;
      if (!this.j) {
         var5.call(new Object[]{var1, var2, var3, var4});
      } else {
         var1.pose().pushMatrix();
         this.N(var1, this.B);
         int var7 = (int)Math.round(var6.A(var2, this.width / 2.0, this.B));
         int var8 = (int)Math.round(var6.A(var3, this.height / 2.0, this.B));

         try {
            var5.call(new Object[]{var1, var7, var8, var4});
         } finally {
            var1.pose().popMatrix();
            this.j = false;
            this.W = false;
         }
      }
   }

   @Unique
   private void N(GuiGraphicsExtractor var1, float var2) {
      var1.pose().translate(this.width / 2.0F, this.height / 2.0F);
      var1.pose().scale(var2, var2);
      var1.pose().translate(-this.width / 2.0F, -this.height / 2.0F);
   }

   @Inject(method = "extractTransparentBackground", at = @At("HEAD"), cancellable = true)
   private void larp$flatBackdrop(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (gr.E(this) != null) {
         var2.cancel();
      }
   }

   @Inject(method = "extractBackground", at = @At("HEAD"))
   private void backdropHead(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      this.W = this.j;
      if (this.W) {
         var1.pose().pushMatrix();
         this.N(var1, 1.0F / this.B);
      }
   }

   @Inject(method = "extractBackground", at = @At("RETURN"))
   private void backdropTail(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.W) {
         var1.pose().popMatrix();
         this.W = false;
      }
   }
}
