package com.larpclient.mixin.larp.cosmetic;

import com.larpclient.sp;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = EndCrystalModel.class, remap = false)
public class CrystalModelMixin {
   @ModifyArg(
      method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;)V",
      at = @At(value = "INVOKE", target = "Lcom/mojang/math/Axis;rotationDegrees(F)Lorg/joml/Quaternionf;")
   )
   private float larpOuterSpin(float var1) {
      sp var2 = sp.V();
      return var1 * (var2 == null ? 1.0F : var2.p());
   }

   @ModifyArg(
      method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;)V",
      at = @At(value = "INVOKE", target = "Lorg/joml/Quaternionf;rotateY(F)Lorg/joml/Quaternionf;")
   )
   private float larpInnerSpin(float var1) {
      sp var2 = sp.V();
      return var1 * (var2 == null ? 1.0F : var2.p());
   }
}
