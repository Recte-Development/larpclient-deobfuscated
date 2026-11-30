package com.larpclient.mixin;

import com.larpclient.gw;
import com.larpclient.module.w3;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import net.minecraft.client.gui.components.ChatComponent.DisplayMode;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ChatComponent.class, remap = false)
public abstract class CustomChatMixin {
   private static final String n = "extractRenderState(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V";
   private static final String g = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Font;IIILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;Z)V";
   private static final String H = "lambda$extractRenderState$1";
   @Shadow
   @Final
   private List<GuiMessage> allMessages;
   @Shadow
   @Final
   private List<Line> trimmedMessages;

   @Inject(
      method = "addMessage",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;addMessageToDisplayQueue(Lnet/minecraft/client/multiplayer/chat/GuiMessage;)V"
      )
   )
   private void larp$customChatArrive(
      Component var1, MessageSignature var2, GuiMessageSource var3, GuiMessageTag var4, CallbackInfo var5, @Local GuiMessage var6
   ) {
      try {
         w3.v(var6, this.allMessages, this.trimmedMessages);
      } catch (RuntimeException var8) {
         gw.f("CustomChat", "Message stacking failed; the message is shown unstacked", var8);
      }
   }

   @ModifyConstant(method = {"addMessageToQueue", "addMessageToDisplayQueue"}, constant = @Constant(intValue = 100))
   private int larp$customChatHistory(int var1) {
      return w3.V(var1);
   }

   @ModifyReturnValue(method = "getWidth()I", at = @At("RETURN"))
   private int larp$customChatWidth(int var1) {
      return w3.F(var1);
   }

   @ModifyExpressionValue(
      method = "getLineHeight",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;", ordinal = 0)
   )
   private Object larp$customChatLineHeight(Object var1) {
      return w3.N(var1);
   }

   @ModifyExpressionValue(
      method = "extractRenderState(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;", ordinal = 2)
   )
   private Object larp$customChatSpacing(Object var1) {
      return w3.N(var1);
   }

   @Inject(
      method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Font;IIILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;Z)V",
      at = @At("HEAD")
   )
   private void larp$customChatFrame(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, DisplayMode var6, boolean var7, CallbackInfo var8) {
      w3.h(var1);
   }

   @Inject(
      method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Font;IIILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;Z)V",
      at = @At("RETURN")
   )
   private void larp$customChatFrameEnd(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, DisplayMode var6, boolean var7, CallbackInfo var8) {
      w3.h(null);
   }

   @ModifyVariable(
      method = "extractRenderState(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V",
      at = @At("HEAD"),
      argsOnly = true
   )
   private ChatGraphicsAccess larp$customChatAccess(ChatGraphicsAccess var1) {
      try {
         return w3.d(var1);
      } catch (RuntimeException var3) {
         gw.f("CustomChat", "Chat decoration failed; the native chat is drawn", var3);
         return var1;
      }
   }

   @Inject(
      method = "extractRenderState(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V",
      at = @At(value = "NEW", target = "net/minecraft/client/gui/components/ChatComponent$1")
   )
   private void larp$customChatPanel(ChatGraphicsAccess var1, int var2, int var3, DisplayMode var4, CallbackInfo var5) {
      w3.Z(var1);
   }

   @Inject(
      method = "extractRenderState(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V",
      at = @At("RETURN")
   )
   private void larp$customChatDone(ChatGraphicsAccess var1, int var2, int var3, DisplayMode var4, CallbackInfo var5) {
      w3.H(var1);
      w3.b();
   }

   @Inject(method = "lambda$extractRenderState$1", at = @At("HEAD"))
   private static void larp$customChatBackgroundLine(
      int var0, int var1, ChatGraphicsAccess var2, int var3, float var4, Line var5, int var6, float var7, CallbackInfo var8
   ) {
      w3.z(var5, var7);
   }

   @Inject(method = "lambda$extractRenderState$1", at = @At("RETURN"))
   private static void larp$customChatBackgroundLineEnd(
      int var0, int var1, ChatGraphicsAccess var2, int var3, float var4, Line var5, int var6, float var7, CallbackInfo var8
   ) {
      w3.b();
   }
}
