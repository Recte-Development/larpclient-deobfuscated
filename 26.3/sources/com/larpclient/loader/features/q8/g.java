package com.larpclient.loader.features.q8;

import com.larpclient.rc;
import com.larpclient.loader.pt;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public record g(Matrix4f weapon, Matrix4f arm) {
   public static g sample(bh var0, pt var1, int var2, float var3, int var4, float var5) {
      int var10000 = __$h.e;
      PoseStack var7 = new PoseStack();
      var0.root().transform(var7, var2, var3, var4);
      float var8 = var0.scale() * var5;
      var7.translate(var4 * var1.b * var0.scale(), var1.p * var0.scale(), var1.t * var0.scale());
      var7.scale(var8, var8, var8);
      var7.translate(-var4 * var1.b, -var1.p, -var1.t);
      int var6 = var10000;
      PoseStack var9 = new PoseStack();
      bh var12 = var0;
      if (var6 == 0) {
         var0.arm().transform(var9, var2, var3, var4);
         if (var0.armFit() != null) {
            var0.armFit().translate(var9, var2, var3, var4);
         }

         var12 = var0;
      }

      Quaternionf var10 = jj.X(var12, var1);
      Vector3f var11 = jj.N(var0, var1, var10, var5);
      rc.q(var9, new Quaternionf(var10.x, var4 * var10.y, var4 * var10.z, var10.w));
      var9.translate(var4 * var11.x, var11.y, var11.z);
      return new g(new Matrix4f(var7.last().pose()), new Matrix4f(var9.last().pose()));
   }
}
