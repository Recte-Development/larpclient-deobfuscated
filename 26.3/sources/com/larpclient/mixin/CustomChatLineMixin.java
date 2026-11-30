package com.larpclient.mixin;

import com.larpclient.module.w3;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.client.gui.components.ChatComponent$1", remap = false)
public class CustomChatLineMixin {
   @Inject(method = "accept(Lnet/minecraft/client/multiplayer/chat/GuiMessage$Line;IF)V", at = @At("HEAD"))
   private void larp$customChatLine(Line var1, int var2, float var3, CallbackInfo var4) {
      w3.z(var1, var3);
   }

   @Inject(method = "accept(Lnet/minecraft/client/multiplayer/chat/GuiMessage$Line;IF)V", at = @At("RETURN"))
   private void larp$customChatLineEnd(Line var1, int var2, float var3, CallbackInfo var4) {
      w3.b();
   }
}
