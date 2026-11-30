package com.larpclient.mixin;

import com.larpclient.h2;
import com.larpclient.module.wk;
import com.larpclient.module.wz;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PlayerTabOverlay.class, remap = false)
public class PlayerListHudMixin {
   @ModifyExpressionValue(
      method = "extractRenderState",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;footer:Lnet/minecraft/network/chat/Component;")
   )
   private Component fakePayFooter(Component var1) {
      return wz.Z(var1);
   }

   @Inject(method = "getNameForDisplay", at = @At("RETURN"), cancellable = true)
   private void onGetPlayerName(PlayerInfo var1, CallbackInfoReturnable<Component> var2) {
      var2.setReturnValue(h2.k(var1.getProfile().id(), var1.getProfile().name(), (Component)var2.getReturnValue()));
   }

   @Inject(method = "getPlayerInfos", at = @At("RETURN"), cancellable = true)
   private void fakeRankOrder(CallbackInfoReturnable<List<PlayerInfo>> var1) {
      wk var2 = wk.J();
      if (var2 != null && var2.isOperational()) {
         Minecraft var3 = Minecraft.getInstance();
         PlayerTabOverlay var4 = (PlayerTabOverlay)this;
         UUID var5 = var3.getUser().getProfileId();
         UUID var6 = var3.player == null ? null : var3.player.getUUID();
         List var7 = (List)var1.getReturnValue();
         List var8 = var2.U(
            var7, var2x -> var2x.getProfile().id().equals(var5) || var2x.getProfile().id().equals(var6), var1x -> var4.getNameForDisplay(var1x).getString()
         );
         if (var8 != var7) {
            var1.setReturnValue(var8);
         }
      }
   }
}
