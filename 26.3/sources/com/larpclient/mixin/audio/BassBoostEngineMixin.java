package com.larpclient.mixin.audio;

import com.larpclient.f;
import com.larpclient.module.wa;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.audio.Channel;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundEngineExecutor;
import net.minecraft.client.sounds.ChannelAccess.ChannelHandle;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = SoundEngine.class, remap = false)
public abstract class BassBoostEngineMixin {
   @Shadow
   @Final
   private SoundEngineExecutor executor;
   @Shadow
   @Final
   private Map<SoundInstance, ChannelHandle> instanceToChannel;

   @Inject(method = "tick", at = @At("HEAD"))
   private void larp$syncBassBoost(boolean var1, CallbackInfo var2) {
      f.w(wa.t(), this.executor, this.instanceToChannel);
   }

   @WrapOperation(
      method = "play",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/sounds/ChannelAccess$ChannelHandle;execute(Ljava/util/function/Consumer;)V", ordinal = 0)
   )
   private void larp$sendBassBoost(ChannelHandle var1, Consumer<Channel> var2, Operation<Void> var3, SoundInstance var4) {
      var3.call(new Object[]{var1, var2});
      f.R(var4, var1);
   }
}
