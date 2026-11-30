package com.larpclient.mixin;

import com.larpclient.h2;
import com.larpclient.module.w3;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.network.chat.FormattedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = GuiMessage.class, remap = false)
public class LarpChatDisplayMixin {
   @ModifyArg(
      method = "splitLines",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ComponentRenderUtils;wrapComponents(Lnet/minecraft/network/chat/FormattedText;ILnet/minecraft/client/gui/Font;)Ljava/util/List;"
      ),
      index = 0
   )
   private FormattedText larpDisplay(FormattedText var1) {
      FormattedText var2 = h2.a(var1);
      return w3.F((GuiMessage)this, var2);
   }
}
