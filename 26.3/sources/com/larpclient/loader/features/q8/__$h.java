package com.larpclient.loader.features.q8;

import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionfc;

public record __$h(
   Vec3 position, double rx, double ry, double rz, double scale, double alpha, double dissolve, boolean landed, Quaternionfc orientation, Vec3 stretch
) {
   public static int e;

   public __$h(Vec3 var1, double var2, double var4, double var6, double var8, double var10, double var12, boolean var14) {
      this(var1, var2, var4, var6, var8, var10, var12, var14, null, null);
   }
}
