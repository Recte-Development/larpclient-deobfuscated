package com.larpclient.mixin;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = CreativeModeInventoryScreen.class, remap = false)
public interface CreativeSearchAccessor {
   @Accessor("searchBox")
   EditBox larpSearchBox();
}
