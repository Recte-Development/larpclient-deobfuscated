package com.larpclient.mixin;

import com.larpclient.s2;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MapRenderer.class, remap = false)
public class LarpMapartMarkersMixin {
   @Inject(method = "extractRenderState", at = @At("TAIL"))
   private void larpMapartMarkers(MapId var1, MapItemSavedData var2, MapRenderState var3, CallbackInfo var4) {
      if (s2.S(var1.id())) {
         var3.decorations.clear();
      }
   }
}
