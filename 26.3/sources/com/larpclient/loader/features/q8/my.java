package com.larpclient.loader.features.q8;

import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public final class my {
   public static  Identifier V;
   public static final float H = 0.15F;
   public static final float d = 2.25F;
   public static final float k = 3.4F;
   public static final float A = 4.2F;
   public static final int i = 48;
   public static final float S = 50.0F;
   public static final float s = 64.0F;
   public static final float X = 34.0F;
   public static final float h = 10.0F;
   public static final float Q = 20.0F;
   public static final float B = 14.0F;
   public static final float P = 13.0F;
   public static final float U = 14.0F;

   public static float T(boolean var0) {
      return var0 ? 4.2F : 3.4F;
   }

   public static float p(float var0) {
      return 2.1F + 4.0F * (float)Math.sqrt(2.0) * 0.15F * var0;
   }

   public static float X(float var0, float var1, float var2, float var3) {
      float var4 = r(var0);
      float var5 = r(var1);
      float var6 = r(var2);
      float var7 = r(var3);
      float var8 = 0.12566371F * (1.0F + 0.45F * var4 + 1.1F * var6) * (1.0F - 0.25F * var5);
      return K(var8, 0.09817477F, var7);
   }

   public static com.larpclient.loader.features.q8.my.y o(float var0, float var1, float var2, float var3, float var4) {
      float var5 = r(var1);
      float var6 = r(var2);
      float var7 = r(var3);
      float var8 = r(var4);
      float var9 = K(-85.0F, -78.0F, var5);
      float var10 = -12.0F - 6.0F * var5 - 10.0F * var6 - 4.0F * var7 * (1.0F - var5);
      float var11 = -28.0F + 16.0F * var6;
      float var12 = -6.0F + 6.0F * var5 + 2.0F * var6;
      float var13 = (0.16F + 0.06F * var5 + 0.3F * var7 * (1.0F - 0.35F * var5)) * (1.0F - 0.6F * var6);
      var9 = K(var9, -85.0F, var8);
      var10 = K(var10, -8.0F, var8);
      var11 = K(var11, -4.0F, var8);
      var12 = K(var12, -5.0F, var8);
      var13 = K(var13, 0.1F, var8);
      return new com.larpclient.loader.features.q8.my.y(
         E(var9) - (float)Math.cos(var0) * 0.2F * var13,
         E(var10) + (float)Math.sin(var0 - 0.6F) * 0.24F * var13,
         E(var11) - (float)(Math.sin(var0) + 0.125) * 0.8F * var13,
         E(var12) - (float)(Math.sin(var0 + 2.0F) + 0.5) * 0.75F * 0.6F * var13
      );
   }

   public static com.larpclient.loader.features.q8.my.y Z(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      int var10000 = __$h.e;
      com.larpclient.loader.features.q8.my.y var9 = o(var0, var1, var2, var3, var4);
      float var10 = r(var4);
      int var8 = var10000;
      float var11 = r(var5) * var10;
      float var12 = r(var6) * var10;
      float var13 = var11;
      if (var8 == 0) {
         if (var11 != 0.0F) {
            return new com.larpclient.loader.features.q8.my.y(
               var9.wingX(),
               var9.wingY() - E(34.0F * var11 + var12 * (14.0F + 13.0F * (float)Math.sin(var7))),
               var9.wingZ() + E(10.0F * var11),
               var9.tipZ() + E(-20.0F * var11 + 14.0F * var12 * (float)Math.cos(var7 - 0.55F))
            );
         }

         var13 = var12;
      }

      return var13 == 0.0F
         ? var9
         : new com.larpclient.loader.features.q8.my.y(
            var9.wingX(),
            var9.wingY() - E(34.0F * var11 + var12 * (14.0F + 13.0F * (float)Math.sin(var7))),
            var9.wingZ() + E(10.0F * var11),
            var9.tipZ() + E(-20.0F * var11 + 14.0F * var12 * (float)Math.cos(var7 - 0.55F))
         );
   }

   public static float Y(float var0, boolean var1, float var2) {
      return var1 ? var0 * Math.clamp(var2 * var2 / 100.0F, 0.0F, 1.0F) : var0;
   }

   public static float n(int var0) {
      double var2 = var0 * 0.6180339887498949 % 1.0;
      int var1 = __$h.e;
      double var10000 = var2;
      if (var1 == 0) {
         var10000 = var2 < 0.0 ? var2 + 1.0 : var2;
      }

      return (float)(var10000 * 2.0 * Math.PI);
   }

   public static RenderType T(int var0) {
      return var0 >>> 24 == 255 ? RenderTypes.entityCutout(V) : RenderTypes.entityTranslucent(V);
   }

   private static float r(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   private static float K(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static float E(float var0) {
      return var0 * (float) (Math.PI / 180.0);
   }

   private my() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public static class b { public b(Object... args) {} 
    public static <T> T m(Object... args) { return null; }

    public static int x(Object... args) { return 0; }

    public static <T> T n(Object... args) { return null; }
}

   public static class y { public y(Object... args) {} 
    public static <T> T wingY(Object... args) { return null; }

    public static <T> T wingZ(Object... args) { return null; }

    public static <T> T tipZ(Object... args) { return null; }

    public static <T> T wingX(Object... args) { return null; }
}
}
