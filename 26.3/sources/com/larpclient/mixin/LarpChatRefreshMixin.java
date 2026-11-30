package com.larpclient.mixin;

import com.larpclient.h2;
import com.larpclient.module.w3;
import java.util.List;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ChatComponent.class, remap = false)
public abstract class LarpChatRefreshMixin {
   @Shadow
   private int chatScrollbarPos;
   @Shadow
   private boolean newMessageSinceScroll;
   @Shadow
   @Final
   private List<Line> trimmedMessages;
   @Unique
   private long b = -1L;

   @Shadow
   private void refreshTrimmedMessages() {
      throw new AssertionError();
   }

   @Shadow
   public abstract int getLinesPerPage();

   @Unique
   private static long Y() {
      long var0 = h2.o();
      return var0 * 31L + w3.A();
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void larpRefreshNames(CallbackInfo var1) {
      long var2 = Y();
      if (this.b != var2) {
         this.b = var2;
         int var4 = this.chatScrollbarPos;
         boolean var5 = this.newMessageSinceScroll;
         this.refreshTrimmedMessages();
         this.chatScrollbarPos = Math.max(0, Math.min(var4, this.trimmedMessages.size() - this.getLinesPerPage()));
         this.newMessageSinceScroll = var5;
      }
   }
}
