package com.larpclient.mixin.audio;

import com.mojang.blaze3d.audio.Channel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = Channel.class, remap = false)
public interface ChannelSourceAccessor {
   @Accessor("source")
   int larp();
}
