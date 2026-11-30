package com.larpclient.mixin;

import com.larpclient.proxy.w;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.minecraft.SessionService;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientHandshakePacketListenerImpl;
import net.minecraft.network.Connection;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = ClientHandshakePacketListenerImpl.class, remap = false)
public abstract class ProxyJoinMixin {
   @Shadow
   @Final
   private Connection connection;

   @Redirect(
      method = "authenticateServer",
      at = @At(value = "INVOKE", target = "Lcom/mojang/authlib/minecraft/SessionService;joinServer(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;)V")
   )
   private void joinThroughProxy(SessionService var1, UUID var2, String var3, String var4) throws AuthenticationException {
      w.F(var1, ((ProxyConnectionAccessor)this.connection).larpProxyChannel(), var2, var3, var4);
   }
}
