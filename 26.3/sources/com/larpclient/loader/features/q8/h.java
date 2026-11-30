package com.larpclient.loader.features.q8;

import com.larpclient.mu.a;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class h {
   public static Matrix4f y(Matrix4f var0, a var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
      int var10000 = __$h.e;
      float var9 = 1.8F / var1.height() * var6;
      int var8 = var10000;
      Matrix4f var10 = var0.identity();
      float var10001 = var2;
      float var10002 = var3;
      float var10003 = var4;
      if (var8 == 0) {
         var10 = var10.translate(var2, var3, var4).rotateY(-var5);
         var10001 = var9;
         var10002 = var9;
         var10003 = var7 ? 0.8333334F : 1.0F;
      }

      return var10.scale(var10001, var10002 * var10003, var9).translate(0.0F, -var1.minimumY(), 0.0F);
   }

   public static Vector3f g(boolean var0) {
      return var0 ? new Vector3f(-0.035F, -0.1025F, -0.03F) : new Vector3f(0.066F, -0.105F, -0.053F);
   }

   public static Vector3f z(a var0, Vector3f var1, float var2, boolean var3) {
      float var4 = 1.8F / var0.height() * var2;
      return new Vector3f(var1.x * var4, (var1.y - var0.minimumY()) * var4 * (var3 ? 0.8333334F : 1.0F), var1.z * var4);
   }

   public static Vector3f p(a var0, boolean var1, float var2, boolean var3) {
      return z(var0, g(var1), var2, var3);
   }

   public static void s(PoseStack var0, a var1, boolean var2, float var3, boolean var4, float var5) {
      o(var0, var1, var2, g(var2), var3, var4, var5);
   }

   public static void o(PoseStack var0, a var1, boolean var2, Vector3f var3, float var4, boolean var5, float var6) {
      Vector3f var8 = z(var1, var3, var4, var5);
      float var9 = var6 * 0.9375F;
      int var7 = __$h.e;
      var0.translate(var8.x / var9, 1.501 - (var8.y + (var5 ? var6 * 0.125F : 0.0F)) / var9, -var8.z / var9);
      byte var10001 = (byte)(var2 ? 1 : 0);
      if (var7 == 0) {
         var10001 = (byte)(var2 != false ? 1 : -1);
      }

      var0.translate(var10001 / 16.0F, -0.625F, 0.125F);
   }

   private h() {
   }
}
