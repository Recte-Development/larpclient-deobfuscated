package com.larpclient.loader.features.qa;

import com.larpclient.loader.s;
import com.larpclient.loader.s.w;
import net.minecraft.world.phys.Vec3;

public final class e implements s {
   public static final s p = new e();

   public void place(w var1, Vec3 var2, float var3, float var4, float var5) {
      var1.orbitRotate(var3, var4);
      var1.orbitPlace(var2.x, var2.y, var2.z);
      var1.orbitMove(-var5, 0.0F, 0.0F);
   }
}
