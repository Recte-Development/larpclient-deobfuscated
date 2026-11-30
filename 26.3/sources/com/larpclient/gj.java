package com.larpclient;

import net.minecraft.client.renderer.state.LightmapRenderState;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class gj {
   private gj() {
   }

   public static void p(LightmapRenderState var0, int var1, float var2) {
      int var3 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(var0.needsUpdate));
      if (var3 == 0) {
         if (!var0.needsUpdate) {
            return;
         }

         float var8;
         var10000 = (var8 = var2 - 0.0F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      }

      if (var3 == 0) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = var1 & 16777215;
      }

      if (var10000 != 16777215) {
         float var4 = Math.clamp(var2, 0.0F, 1.0F);
         float var5 = 1.0F + ((var1 >>> 16 & 0xFF) / 255.0F - 1.0F) * var4;
         float var6 = 1.0F + ((var1 >>> 8 & 0xFF) / 255.0F - 1.0F) * var4;
         float var7 = 1.0F + ((var1 & 0xFF) / 255.0F - 1.0F) * var4;
         var0.skyLightColor = o(var0.skyLightColor, var5, var6, var7);
         var0.blockLightTint = o(var0.blockLightTint, var5, var6, var7);
         var0.ambientColor = o(var0.ambientColor, var5, var6, var7);
         var0.nightVisionColor = o(var0.nightVisionColor, var5, var6, var7);
      }
   }

   private static Vector3fc o(Vector3fc var0, float var1, float var2, float var3) {
      return new Vector3f(var0.x() * var1, var0.y() * var2, var0.z() * var3);
   }
}
