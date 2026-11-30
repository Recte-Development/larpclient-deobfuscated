package com.larpclient.mixin;

import com.larpclient.s2;
import net.minecraft.client.resources.MapTextureManager;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MapTextureManager.class, remap = false)
public class LarpMapartTextureMixin {
   @Inject(method = "prepareMapTexture", at = @At("HEAD"), cancellable = true)
   private void larpMapart(MapId var1, MapItemSavedData var2, CallbackInfoReturnable<Identifier> var3) {
      Identifier var4 = s2.j(var1.id());
      if (var4 != null) {
         var3.setReturnValue(var4);
      }
   }
}
