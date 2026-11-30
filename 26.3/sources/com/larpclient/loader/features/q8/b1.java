package com.larpclient.loader.features.q8;

import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4fc;

final class b1 implements VertexConsumer {
   VertexConsumer O;
   int y;

   public VertexConsumer addVertex(float var1, float var2, float var3) {
      this.O.addVertex(var1, var2, var3);
      return this;
   }

   public VertexConsumer addVertex(Matrix4fc var1, float var2, float var3, float var4) {
      return this.addVertex(
         var1.m00() * var2 + var1.m10() * var3 + var1.m20() * var4 + var1.m30(),
         var1.m01() * var2 + var1.m11() * var3 + var1.m21() * var4 + var1.m31(),
         var1.m02() * var2 + var1.m12() * var3 + var1.m22() * var4 + var1.m32()
      );
   }

   public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
      this.O.setColor(var1 * (this.y >>> 16 & 0xFF) / 255, var2 * (this.y >>> 8 & 0xFF) / 255, var3 * (this.y & 0xFF) / 255, var4 * (this.y >>> 24) / 255);
      return this;
   }

   public VertexConsumer setColor(int var1) {
      return this.setColor(var1 >>> 16 & 0xFF, var1 >>> 8 & 0xFF, var1 & 0xFF, var1 >>> 24);
   }

   public VertexConsumer setUv(float var1, float var2) {
      this.O.setUv(var1, var2);
      return this;
   }

   public VertexConsumer setUv1(int var1, int var2) {
      this.O.setUv1(var1, var2);
      return this;
   }

   public VertexConsumer setUv3(float var1, float var2) {
      this.O.setUv3(var1, var2);
      return this;
   }

   public VertexConsumer setUv2(int var1, int var2) {
      this.O.setUv2(var1, var2);
      return this;
   }

   public VertexConsumer setNormal(float var1, float var2, float var3) {
      this.O.setNormal(var1, var2, var3);
      return this;
   }

   public VertexConsumer setLineWidth(float var1) {
      this.O.setLineWidth(var1);
      return this;
   }
}
