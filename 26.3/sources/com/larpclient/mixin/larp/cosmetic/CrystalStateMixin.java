package com.larpclient.mixin.larp.cosmetic;

import com.larpclient.hi;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = EndCrystalRenderState.class, remap = false)
public class CrystalStateMixin implements hi {
   @Unique
   private int y = Integer.MIN_VALUE;

   @Override
   public int larpCrystalId() {
      return this.y;
   }

   @Override
   public void larpCrystalId(int var1) {
      this.y = var1;
   }
}
