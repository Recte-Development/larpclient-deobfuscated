package com.larpclient.mixin.bot;

import net.minecraft.client.gui.screens.dialog.DialogScreen;
import net.minecraft.server.dialog.Dialog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = DialogScreen.class, remap = false)
public interface BotDialogAccessor {
   @Accessor("dialog")
   Dialog larp();
}
