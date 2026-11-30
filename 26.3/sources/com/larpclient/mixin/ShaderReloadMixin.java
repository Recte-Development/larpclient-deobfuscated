package com.larpclient.mixin;

import com.larpclient.bk;
import com.larpclient.module.ob;
import com.larpclient.module.xd;
import com.larpclient.module.xo;
import net.minecraft.client.renderer.ShaderManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ShaderManager.class, remap = false)
public class ShaderReloadMixin {
   @Inject(method = "apply(Lcom/mojang/renderpearl/api/device/GpuDevice;Lnet/minecraft/client/renderer/ShaderManager$PendingResults;)V", at = @At("TAIL"))
   private void larpReload(CallbackInfo var1) {
      bk.I();
      xo.e();
      xd.u();
      ob.X();
   }
}
