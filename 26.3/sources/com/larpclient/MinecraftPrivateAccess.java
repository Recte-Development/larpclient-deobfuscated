package com.larpclient;

import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.Slot;

/** Access to production Minecraft types that are package private in the compile jar. */
public final class MinecraftPrivateAccess {
    private MinecraftPrivateAccess() {}

    public static Identifier textureLocation(Object binding) {
        if (binding == null) return null;
        try {
            var method = binding.getClass().getDeclaredMethod("location");
            method.setAccessible(true);
            return (Identifier) method.invoke(binding);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot read texture binding", e);
        }
    }

    public static boolean isCreativeSlotWrapper(Slot slot) {
        return slot != null && slot.getClass().getName().equals(
            "net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen$SlotWrapper");
    }

    public static Slot unwrapCreativeSlot(Slot slot) {
        if (!isCreativeSlotWrapper(slot)) return slot;
        try {
            var field = slot.getClass().getDeclaredField("target");
            field.setAccessible(true);
            return (Slot) field.get(slot);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot unwrap creative inventory slot", e);
        }
    }

    public static Slot newCreativeSlot(Slot target, int index, int x, int y) {
        try {
            var type = Class.forName("net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen$SlotWrapper");
            var constructor = type.getDeclaredConstructor(Slot.class, int.class, int.class, int.class);
            constructor.setAccessible(true);
            return (Slot) constructor.newInstance(target, index, x, y);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot create creative inventory slot", e);
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T readField(Object owner,String name) {
        try {
            Class<?> type=owner.getClass();
            while(type!=null) {
                try { var field=type.getDeclaredField(name); field.setAccessible(true); return (T)field.get(owner); }
                catch(NoSuchFieldException e) { type=type.getSuperclass(); }
            }
            throw new NoSuchFieldException(name);
        } catch(ReflectiveOperationException e) { throw new IllegalStateException(e); }
    }
    public static net.minecraft.client.gui.navigation.ScreenRectangle scissorPeek(Object extractor) {
        Object stack=readField(extractor,"scissorStack");
        try { var method=stack.getClass().getDeclaredMethod("peek"); method.setAccessible(true); return (net.minecraft.client.gui.navigation.ScreenRectangle)method.invoke(stack); }
        catch(ReflectiveOperationException e) { throw new IllegalStateException(e); }
    }
    public static net.minecraft.client.renderer.state.gui.GuiRenderState guiRenderState(Object extractor) { return readField(extractor,"guiRenderState"); }
}
