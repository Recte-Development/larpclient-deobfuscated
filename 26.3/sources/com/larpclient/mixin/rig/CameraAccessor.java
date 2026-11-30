package com.larpclient.mixin.rig;

import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = Camera.class, remap = false)
public interface CameraAccessor {
   @Accessor("position")
   Vec3 LarpRig();
}
