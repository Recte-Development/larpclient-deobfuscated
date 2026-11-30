package com.larpclient.mixin;

import com.larpclient.gr;
import com.larpclient.gw;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GuiRenderState.class, remap = false)
public abstract class Ui3DRenderStateMixin implements gr.w {
   @Unique
   private static final int u = 4;
   @Shadow
   @Final
   private List<?> strata;
   @Unique
   private final int[] T = new int[4];
   @Unique
   private final int[] c = new int[4];
   @Unique
   private final gr.k[] E = new gr.k[4];
   @Unique
   private final boolean[] a = new boolean[4];
   @Unique
   private int X;
   @Unique
   private int D;
   @Unique
   private static boolean s;

   @Override
   public void larpWarpBegin(gr.k var1, boolean var2) {
      if (this.X == 4) {
         this.D++;
         if (!s) {
            s = true;
            gw.b("GUI", "More than {} projected GUI ranges in one frame; extra content stays flat", 4);
         }
      } else {
         int var3 = this.X++;
         this.T[var3] = this.strata.size();
         this.c[var3] = Integer.MAX_VALUE;
         this.E[var3] = var1;
         this.a[var3] = var2;
      }
   }

   @Override
   public void larpWarpEnd() {
      if (this.D > 0) {
         this.D--;
      } else {
         if (this.X > 0) {
            this.c[this.X - 1] = this.strata.size();
         }
      }
   }

   @Inject(method = "reset", at = @At("HEAD"))
   private void larp$clearWarp(CallbackInfo var1) {
      Arrays.fill(this.E, null);
      this.X = this.D = 0;
   }

   @WrapOperation(
      method = "traverse(Ljava/util/function/Consumer;Lnet/minecraft/client/renderer/state/gui/GuiRenderState$TraverseRange;)V",
      at = @At(value = "INVOKE", target = "Ljava/util/List;get(I)Ljava/lang/Object;")
   )
   private Object larp$stratum(List<?> var1, int var2, Operation<Object> var3) {
      int var4 = -1;

      for (int var5 = 0; var5 < this.X; var5++) {
         if (var2 >= this.T[var5] && var2 < this.c[var5]) {
            var4 = var5;
            break;
         }
      }

      if (var4 < 0) {
         gr.i(-1, null, false);
      } else {
         gr.i(var2 - this.T[var4], this.E[var4], this.a[var4]);
      }

      return var3.call(new Object[]{var1, var2});
   }

   @Inject(method = "traverse(Ljava/util/function/Consumer;Lnet/minecraft/client/renderer/state/gui/GuiRenderState$TraverseRange;)V", at = @At("RETURN"))
   private void larp$leaveStrata(CallbackInfo var1) {
      gr.i(-1, null, false);
   }
}
