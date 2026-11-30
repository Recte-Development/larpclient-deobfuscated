package com.larpclient.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = AbstractRecipeBookScreen.class, remap = false)
public interface RecipeBookScreenAccessor {
   @Accessor("recipeBookComponent")
   RecipeBookComponent<?> larpRecipeBook();
}
