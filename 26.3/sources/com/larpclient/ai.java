package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import it.unimi.dsi.fastutil.floats.Float2ObjectOpenHashMap;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class ai {
   public static  Identifier G;
   public static  Identifier K;
   public static final float j = 0.6363636F;
   public static final float H = 0.729F;
   public static final float N = 0.5625F;
   private static final int y = 8704;
   private static boolean Q;
   private static boolean e;
   private static boolean o;
   private static ai.i v;
   private static final int P = 512;
   private static  float[] r;
   private static Float2ObjectOpenHashMap<HashMap<String, float[]>> x;
   private static int l;
   private static  String[] a;
   private static  String[] b;

   private ai() {
   }

   private static Identifier e(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void Y() {
      int var0 = gw.v;
      boolean var10000 = Q;
      if (var0 == 0) {
         if (!Q) {
            return;
         }

         var10000 = e;
      }

      if (var0 == 0) {
         if (var10000) {
            return;
         }

         var10000 = o;
      }

      if (var0 != 0) {
         try {
            if (var10000) {
               throw new IllegalStateException("Missing " + G);
            }

            try (InputStreamReader var1 = new InputStreamReader(Minecraft.getInstance().getResourceManager().open(K), StandardCharsets.UTF_8)) {
               v = ai.i.parse(JsonParser.parseReader(var1).getAsJsonObject());
            }

            e = true;
            ri.g();
            gw.C(a(-11924, 15046), "Distance-field HUD text and icons ready; native Inter remains the fallback");
         } catch (Exception var6) {
            o = true;
            v = null;
            gw.F(a(-11922, -8316), "Distance-field HUD text unavailable; native Inter text and icon textures until resource reload", var6);
         }
      } else if (!var10000) {
         label50:
         try {
            bg.V(ai.s.w);
            var10000 = Minecraft.getInstance().getResourceManager().getResource(G).isEmpty();
            break label50;
         } catch (Exception var7) {
            o = true;
            v = null;
            gw.F(a(-11922, -8316), "Distance-field HUD text unavailable; native Inter text and icon textures until resource reload", var7);
         }
      }
   }

   public static void D() {
      boolean var0 = e;
      o = false;
      e = false;
      v = null;
      x.clear();
      l = 0;
      if (var0) {
         ri.g();
      }
   }

   private static ai.i H() {
      Q = true;
      return e ? v : null;
   }

   public static double I(double var0, double var2, double var4) {
      return var0 + var2 / 2.0 - 0.27186364F * var4;
   }

   public static double F(double var0, double var2, double var4) {
      return var0 + var2 / 2.0 - 0.35511363F * var4;
   }

   public static float z(String var0, double var1) {
      int var10000 = gw.v;
      ai.i var4 = H();
      int var3 = var10000;
      if (var4 == null) {
         return R(var0) * (float)(var1 / 11.0);
      }

      float var5 = 0.0F;
      int var6 = -1;
      int var7 = 0;

      while (true) {
         if (var7 < var0.length()) {
            if (var3 != 0) {
               break;
            }

            label44: {
               int var8;
               label54: {
                  var8 = var0.codePointAt(var7);
                  ai.t var9 = var4.glyph(var8);
                  if (var9 == null) {
                     var10000 = var6;
                     if (var3 != 0) {
                        break label44;
                     }

                     if (var6 >= 0) {
                        break label54;
                     }

                     var6 = var7;
                     if (var3 == 0) {
                        break label54;
                     }
                  }

                  label35: {
                     var10000 = var6;
                     if (var3 == 0) {
                        if (var6 < 0) {
                           break label35;
                        }

                        var5 += R(var0.substring(var6, var7)) * (float)(var1 / 11.0);
                        var10000 = -1;
                     }

                     var6 = var10000;
                  }

                  var5 += var9.advance() * (float)var1;
               }

               var10000 = var7 + Character.charCount(var8);
            }

            var7 = var10000;
            if (var3 == 0) {
               continue;
            }
         }

         if (var6 >= 0) {
            var5 += R(var0.substring(var6)) * (float)(var1 / 11.0);
         }
         break;
      }

      return var5;
   }

   private static float R(String var0) {
      return ri.k(var0, ri.j.P);
   }

   public static String z(String var0, double var1, double var3) {
      int var8 = 0;
      int var5 = gw.v;
      String var10000 = var0;
      if (var5 == 0) {
         if (z(var0, var3) <= var1) {
            return var0;
         }

         var10000 = var0;
      }

      int var6 = var10000.length();

      while (true) {
         if (var6 > 0) {
            if (var5 != 0) {
               return var0.substring(0, var6) + "â€¦";
            }

            double var10;
            var8 = (var10 = z(var0.substring(0, var6) + "â€¦", var3) - var1) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (var5 != 0) {
               break;
            }

            if (var8 > 0) {
               var6 = var0.offsetByCodePoints(var6, -1);
               if (var5 == 0) {
                  continue;
               }
            }
         }

         var8 = var6;
         break;
      }

      return var8 == 0 ? "" : var0.substring(0, var6) + "â€¦";
   }

   public static void V(GuiGraphicsExtractor var0, String var1, double var2, double var4, double var6, int var8) {
      int var9 = gw.v;
      int var10000 = var8;
      if (var9 == 0) {
         var8 = g5.q(var8);
         if (var8 >>> 24 < 4) {
            return;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var1.isEmpty()));
      }

      if (var10000 == 0) {
         ai.i var10 = H();
         ai.i var15 = var10;
         if (var9 == 0) {
            if (var10 == null) {
               i(var0, var1, var2, var4, var6, var8);
               return;
            }

            var15 = var10;
         }

         float[] var11 = M(var15, var1, (float)var6);
         if (var9 == 0) {
            if (var11 == null) {
               int var12 = var8;
               float[] var13 = new float[var1.length() * 16];
               int var14 = X(var10, var1, (float)var2, (float)var4, (float)var6, var13, (var6x, var7) -> {
                  i(var0, var6x, var7, var4, var6, var12);
                  return R(var6x) * (float)(var6 / 11.0);
               });
               D(var0, var13, var14, var8);
               return;
            }

            v(var0, var11, (float)var2, (float)var4, var8);
         }
      }
   }

   static float[] M(ai.i var0, String var1, float var2) {
      int var10000 = gw.v;
      HashMap var4 = (HashMap)x.get(var2);
      int var3 = var10000;
      float[] var9 = (float[])var4;
      if (var3 == 0) {
         if (var4 == null) {
            x.put(var2, var4 = new HashMap());
         }

         var9 = (float[])var4.get(var1);
      }

      float[] var5 = var9;
      var9 = var5;
      if (var3 == 0) {
         if (var5 == null) {
            int var11 = l;
            if (var3 == 0) {
               if (l >= 512) {
                  x.clear();
                  l = 0;
                  x.put(var2, var4 = new HashMap());
               }

               var11 = var1.length() * 16;
            }

            float[] var6 = new float[var11];
            boolean[] var7 = new boolean[1];
            int var8 = X(var0, var1, 0.0F, 0.0F, var2, var6, (var1x, var2x) -> {
               var7[0] = true;
               return 0.0F;
            });
            var5 = var7[0] ? r : Arrays.copyOf(var6, var8 * 16);
            var4.put(var1, var5);
            l++;
         }

         var9 = var5;
      }

      return var9 == r ? null : var5;
   }

   public static int X(ai.i var0, String var1, float var2, float var3, float var4, float[] var5, ai.g var6) {
      int var8 = 0;
      int var9 = -1;
      float var10 = var2;
      float var11 = var3 + var4 * 0.6363636F;
      int var7 = gw.v;
      int var12 = 0;

      while (true) {
         if (var12 < var1.length()) {
            int var13 = var1.codePointAt(var12);
            if (var7 != 0) {
               break;
            }

            int var10000;
            label53: {
               label65: {
                  ai.t var14 = var0.glyph(var13);
                  if (var14 == null) {
                     var10000 = var9;
                     if (var7 != 0) {
                        break label53;
                     }

                     if (var9 >= 0) {
                        break label65;
                     }

                     var9 = var12;
                     if (var7 == 0) {
                        break label65;
                     }
                  }

                  var10000 = var9;
                  if (var7 == 0) {
                     if (var9 >= 0) {
                        var10 += var6.k(var1.substring(var9, var12), var10);
                        var9 = -1;
                     }

                     var10000 = (com.larpclient.DecompiledValues.integer(var14.visible()));
                  }

                  label43: {
                     if (var7 == 0) {
                        if (var10000 == 0) {
                           break label43;
                        }

                        var10000 = f(
                           var5,
                           var8,
                           var10 + var14.left() * var4,
                           var11 - var14.top() * var4,
                           var10 + var14.right() * var4,
                           var11 - var14.bottom() * var4,
                           var14
                        );
                     }

                     var8 = var10000;
                  }

                  var10 += var14.advance() * var4;
               }

               var10000 = var12 + Character.charCount(var13);
            }

            var12 = var10000;
            if (var7 == 0) {
               continue;
            }
         }

         if (var7 != 0) {
            return var9;
         }

         if (var9 >= 0) {
            var6.k(var1.substring(var9), var10);
         }
         break;
      }

      return var8;
   }

   private static void i(GuiGraphicsExtractor var0, String var1, double var2, double var4, double var6, int var8) {
      float var9 = (float)(var6 / 11.0);
      var0.pose().pushMatrix();
      var0.pose().translate((float)var2, (float)var4).scale(var9, var9);
      ri.N(var0, var1, 0, -1, var8, ri.j.P);
      var0.pose().popMatrix();
   }

   public static boolean c(GuiGraphicsExtractor var0, String var1, double var2, double var4, double var6, int var8) {
      int var15 = 0;
      int var9;
      ai.t var14;
      label32: {
         int var10000 = gw.v;
         ai.i var10 = H();
         var9 = var10000;
         var14 = var10;
         if (var9 == 0) {
            if (var10 == null) {
               var14 = null;
               break label32;
            }

            var14 = var10.icons().get(var1);
         }

         var14 = var14;
      }

      ai.t var11;
      label35: {
         var11 = var14;
         if (var9 == 0) {
            if (var11 == null) {
               return false;
            }

            var15 = var8;
            if (var9 != 0) {
               break label35;
            }

            var8 = g5.q(var8);
         }

         if (var8 >>> 24 < 4) {
            return true;
         }

         var15 = 16;
      }

      float[] var12 = new float[var15];
      D(var0, var12, k(var11, (float)var2, (float)var4, (float)var6, var12), var8);
      return true;
   }

   public static int k(ai.t var0, float var1, float var2, float var3, float[] var4) {
      return f(var4, 0, var1 + var0.left() * var3, var2 + var0.top() * var3, var1 + var0.right() * var3, var2 + var0.bottom() * var3, var0);
   }

   private static int f(float[] var0, int var1, float var2, float var3, float var4, float var5, ai.t var6) {
      int var7 = var1 * 16;
      var0[var7] = var2;
      var0[var7 + 1] = var3;
      var0[var7 + 2] = var6.u0();
      var0[var7 + 3] = var6.v0();
      var0[var7 + 4] = var2;
      var0[var7 + 5] = var5;
      var0[var7 + 6] = var6.u0();
      var0[var7 + 7] = var6.v1();
      var0[var7 + 8] = var4;
      var0[var7 + 9] = var5;
      var0[var7 + 10] = var6.u1();
      var0[var7 + 11] = var6.v1();
      var0[var7 + 12] = var4;
      var0[var7 + 13] = var3;
      var0[var7 + 14] = var6.u1();
      var0[var7 + 15] = var6.v0();
      return var1 + 1;
   }

   private static void D(GuiGraphicsExtractor var0, float[] var1, int var2, int var3) {
      if (var2 != 0) {
         v(var0, Arrays.copyOf(var1, var2 * 16), 0.0F, 0.0F, var3);
      }
   }

   private static void v(GuiGraphicsExtractor var0, float[] var1, float var2, float var3, int var4) {
      if (var1.length != 0) {
         AbstractTexture var5 = Minecraft.getInstance().getTextureManager().getTexture(G);
         TextureSetup var6 = TextureSetup.singleTexture(var5.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         com.larpclient.MinecraftPrivateAccess.guiRenderState(var0).addGuiElement(new ai.p(var0.pose(), var1, var2, var3, var4, var6, com.larpclient.MinecraftPrivateAccess.scissorPeek(var0)));
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public interface g {
      float k(String var1, float var2);
   }

   public record i(ai.t[] direct, Map<Integer, ai.t> extended, Map<String, ai.t> icons) {
      private static  String[] a;
      private static  String[] b;

      public ai.t glyph(int var1) {
         int var2 = gw.v;
         int var10000 = var1;
         if (var2 == 0) {
            if (var1 < 0) {
               return this.extended.get(var1);
            }

            var10000 = var1;
         }

         return var10000 < this.direct.length ? this.direct[var1] : this.extended.get(var1);
      }

      public static ai.i parse(JsonObject var0) {
         int var10000 = gw.v;
         JsonObject var2 = var0.getAsJsonObject("atlas");
         int var1 = var10000;
         float var3 = var2.get("width").getAsFloat();
         float var4 = var2.get("height").getAsFloat();
         ai.t[] var5 = new ai.t[8704];
         HashMap var6 = new HashMap();

         for (JsonElement var8 : var0.getAsJsonArray("glyphs")) {
            label33: {
               ai.t var9;
               int var10;
               label32: {
                  var9 = glyph(var8.getAsJsonObject(), var3, var4);
                  var10 = var8.getAsJsonObject().get("unicode").getAsInt();
                  if (var1 == 0) {
                     if (var10 >= 8704) {
                        break label32;
                     }

                     var5[var10] = var9;
                  }

                  if (var1 == 0) {
                     break label33;
                  }
               }

               var6.put(var10, var9);
            }

            if (var1 != 0) {
               break;
            }
         }

         HashMap var11 = new HashMap();

         for (JsonElement var13 : var0.getAsJsonArray("icons")) {
            var11.put(var13.getAsJsonObject().get("name").getAsString(), glyph(var13.getAsJsonObject(), var3, var4));
            if (var1 != 0) {
               break;
            }
         }

         return new ai.i(var5, Map.copyOf(var6), Map.copyOf(var11));
      }

      private static ai.t glyph(JsonObject var0, float var1, float var2) {
         int var3;
         float var9;
         label22: {
            var3 = gw.v;
            Object var10000 = var0;
            if (var3 == 0) {
               if (!var0.has("advance")) {
                  var9 = 0.0F;
                  break label22;
               }

               var10000 = var0.get("advance");
            }

            var9 = var10000.getAsFloat();
         }

         float var4 = var9;
         JsonObject var10 = var0;
         if (var3 == 0) {
            if (!var0.has("plane")) {
               return new ai.t(var4, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
            }

            var10 = var0;
         }

         JsonArray var5 = var10.getAsJsonArray("plane");
         JsonArray var6 = var0.getAsJsonArray("atlas");
         float var7 = var6.get(0).getAsFloat();
         float var8 = var6.get(1).getAsFloat();
         return new ai.t(
            var4,
            var5.get(0).getAsFloat(),
            var5.get(1).getAsFloat(),
            var5.get(2).getAsFloat(),
            var5.get(3).getAsFloat(),
            var7 / var1,
            var8 / var2,
            (var7 + var6.get(2).getAsFloat()) / var1,
            (var8 + var6.get(3).getAsFloat()) / var2
         );
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public record p(
      Matrix3x2fc pose,
      float[] vertices,
      float offsetX,
      float offsetY,
      int color,
      TextureSetup textureSetup,
      ScreenRectangle scissorArea,
      ScreenRectangle bounds
   ) implements GuiElementRenderState {
      public p(Matrix3x2fc var1, float[] var2, float var3, float var4, int var5, TextureSetup var6, ScreenRectangle var7) {
         this(new Matrix3x2f(var1), var2, var3, var4, var5, var6, var7, bounds(var1, var2, var3, var4, var7));
      }

      public RenderPipeline pipeline() {
         return ai.s.w;
      }

      public void buildVertices(VertexConsumer var1) {
         byte var3 = 0;
         int var2 = gw.v;

         while (var3 < this.vertices.length) {
            float var4 = this.vertices[var3] + this.offsetX;
            float var5 = this.vertices[var3 + 1] + this.offsetY;
            var1.addVertex(
                  this.pose.m00() * var4 + this.pose.m10() * var5 + this.pose.m20(), this.pose.m01() * var4 + this.pose.m11() * var5 + this.pose.m21(), 0.0F
               )
               .setUv(this.vertices[var3 + 2], this.vertices[var3 + 3])
               .setColor(this.color);
            var3 += 4;
            if (var2 != 0) {
               break;
            }
         }
      }

      static ScreenRectangle bounds(Matrix3x2fc var0, float[] var1, float var2, float var3, ScreenRectangle var4) {
         float var6 = Float.MAX_VALUE;
         float var7 = Float.MAX_VALUE;
         float var8 = -Float.MAX_VALUE;
         float var9 = -Float.MAX_VALUE;
         int var10 = 0;
         int var5 = gw.v;

         float var10000;
         while (true) {
            if (var10 < var1.length) {
               var6 = Math.min(var6, var1[var10] + var2);
               var8 = Math.max(var8, var1[var10] + var2);
               var10000 = Math.min(var7, var1[var10 + 1] + var3);
               if (var5 != 0) {
                  break;
               }

               var7 = var10000;
               var9 = Math.max(var9, var1[var10 + 1] + var3);
               var10 += 4;
               if (var5 == 0) {
                  continue;
               }
            }

            var10 = (int)Math.floor(var6);
            var10000 = var7;
            break;
         }

         int var11 = (int)Math.floor(var10000);
         ScreenRectangle var12 = new ScreenRectangle(var10, var11, (int)Math.ceil(var8) - var10, (int)Math.ceil(var9) - var11).transformMaxBounds(var0);
         ScreenRectangle var13 = var4;
         if (var5 == 0) {
            if (var4 == null) {
               return var12;
            }

            var13 = var4;
         }

         return var13.intersection(var12);
      }
   }

   private static final class s {
      static RenderPipeline w;

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   public record t(float advance, float left, float top, float right, float bottom, float u0, float v0, float u1, float v1) {
      boolean visible() {
         int var1 = gw.v;
         float var2;
         int var10000 = (var2 = this.u1 - this.u0) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 == 0) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }
   }
}
