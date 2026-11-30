package com.larpclient.mixin;

import io.netty.channel.Channel;
import net.minecraft.network.Connection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = Connection.class, remap = false)
public interface ProxyConnectionAccessor {
   @Accessor("channel")
   Channel larpProxyChannel();
}
