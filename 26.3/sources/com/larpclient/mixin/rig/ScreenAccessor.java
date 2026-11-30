package com.larpclient.mixin.rig;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = Screen.class, remap = false)
public interface ScreenAccessor {
   @Accessor("title")
   Component LarpRig();

   @Mutable
   @Accessor("title")
   void LarpRig(Component var1);
}
