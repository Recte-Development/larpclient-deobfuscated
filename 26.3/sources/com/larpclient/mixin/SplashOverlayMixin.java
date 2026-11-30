package com.larpclient.mixin;

import com.larpclient.a;
import com.larpclient.bz;
import com.larpclient.g_;
import com.larpclient.gw;
import com.larpclient.kg;
import com.larpclient.mz;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.texture.TextureManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LoadingOverlay.class, remap = false)
public class SplashOverlayMixin {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   @Final
   private boolean fadeIn;
   @Shadow
   private long fadeOutStart;
   @Unique
   private boolean M;
   @Unique
   private boolean t;
   @Unique
   private static boolean R;
   @Unique
   private static boolean Y = true;

   @Inject(method = "registerTextures", at = @At("TAIL"))
   private static void larp$register(TextureManager var0, CallbackInfo var1) {
      try {
         var0.registerAndLoad(g_.U, new g_());
         var0.registerAndLoad(g_.m, new g_(g_.m, "textures/gui/startup-brand.png"));
         R = true;
      } catch (RuntimeException var3) {
         var0.release(g_.U);
         var0.release(g_.m);
         R = false;
         LoggerFactory.getLogger("Larp/Startup").warn("Intro assets unavailable; vanilla startup fallback retained", var3);
      }

      Y = mz.i();
   }

   @Inject(method = "<init>", at = @At("RETURN"))
   private void larp$captureStartup(CallbackInfo var1) {
      this.M = !this.fadeIn && !kg.u;
      if (!this.M) {
         gw.a("Loading", "Resource reload overlay hidden; vanilla completion retained");
      }
   }

   @Inject(method = "isReadyToFadeOut", at = @At("HEAD"), cancellable = true)
   private void larp$skipHiddenFade(CallbackInfoReturnable<Boolean> var1) {
      if (!this.M) {
         var1.setReturnValue(true);
      }
   }

   @Inject(method = "tick", at = @At("TAIL"))
   private void larp$finishReload(CallbackInfo var1) {
      if (this.fadeOutStart >= 0L && this.minecraft.gui.overlay() == this && (!this.M || R)) {
         if (this.M) {
            bz.c var2 = bz.p.s;
            long var3 = var2.o(System.nanoTime());
            if (!this.t) {
               this.t = true;
               bz.p.A(var3);
               gw.C("Startup", "Resources ready; finishing logo/title intro before menu reveal");
            }

            if (!bz.p.a(var3, Y)) {
               return;
            }

            this.minecraft.getTextureManager().release(g_.U);
            this.minecraft.getTextureManager().release(g_.m);
            kg.u = true;
            long var5 = var2.I();
            gw.C(
               "Startup",
               "Black intro complete; destination visible and input released. Longest frame {} ms at {} ms into the intro; {} ms of stalls paused the animation instead of skipping it",
               var2.M(),
               var5 < 0L ? 0L : Math.round(bz.p.U(var5)),
               var2.g()
            );
         }

         this.minecraft.gui.setOverlay(null);
      }
   }

   @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
   private void larp$render(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (!this.M) {
         var5.cancel();
         Screen var10 = this.minecraft.gui.screen();
         if (var10 != null) {
            var10.extractRenderStateWithTooltipAndSubtitles(var1, var2, var3, var4);
         } else {
            this.minecraft.gui.hud.extractDeferredSubtitles();
         }
      } else if (R) {
         var5.cancel();
         bz var6 = bz.p;
         long var7 = var6.s.d(System.nanoTime());
         if (var6.w(var7, Y) == bz.o.L) {
            gw.C("Startup", "Black intro started; logo spin, soft glow and typewriter title");
         }

         var6.D(var7);
         if (var6.N()) {
            Screen var9 = this.minecraft.gui.screen();
            if (var9 != null) {
               var9.extractRenderStateWithTooltipAndSubtitles(var1, -1, -1, var4);
            } else {
               this.minecraft.gui.hud.extractDeferredSubtitles();
            }

            var1.nextStratum();
         }

         a.U(var1, var7, Y);
      }
   }

   // Optional native API unavailable in the keyless compile classpath.
   public static class LoggerFactory { public static Logger getLogger(Object... args) { return new Logger(); } }
public static class Logger {public void warn(Object... args){} public void info(Object... args){}}
}
