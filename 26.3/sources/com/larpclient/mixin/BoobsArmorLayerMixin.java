package com.larpclient.mixin;

import com.larpclient.module.wy;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HumanoidArmorLayer.class, remap = false)
public abstract class BoobsArmorLayerMixin {
   @Inject(
      method = "<init>(Lnet/minecraft/client/renderer/entity/RenderLayerParent;Lnet/minecraft/client/renderer/entity/ArmorModelSet;Lnet/minecraft/client/renderer/entity/ArmorModelSet;Lnet/minecraft/client/renderer/entity/layers/EquipmentLayerRenderer;)V",
      at = @At("TAIL")
   )
   private void larp$boobsChestplate(RenderLayerParent<?, ?> var1, ArmorModelSet<?> var2, ArmorModelSet<?> var3, EquipmentLayerRenderer var4, CallbackInfo var5) {
      if (var1 instanceof AvatarRenderer) {
         wy.N(var2.chest(), 2);
         wy.N(var3.chest(), 2);
         wy.N(var2.legs(), 3);
         wy.N(var3.legs(), 3);
      }
   }
}
