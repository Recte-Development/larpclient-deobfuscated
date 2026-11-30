package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.q2;
import com.larpclient.loader.u0;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;

public final class jd {
   static final int M = 827216456;
   static final int W = 65535;
   static final int n = 8192;
   public static final int C = -61184;
   public static final int v = -42752;
   public static final int P = -2304;
   private static jd.h k;
   private static boolean f;
   private static  int R;
   private static  Identifier[] p;
   private static  DynamicTexture[] r;
   private static  long[] h;
   private static  int[] t;
   private static  int[] L;
   private static  int[] x;
   private static int[] F;
   private static int[] d;
   private static long o;
   private static  String[] a;
   private static  String[] b;

   private jd() {
   }

   public static jd.h f() {
      InputStream var7 = null;
      int var0 = __$h.e;
      jd.h var10000 = k;
      if (var0 == 0) {
         if (k == null && !f) {
            try {
               label55: {
                  InputStream var1 = jd.class.getResourceAsStream(a(16266, -29265));
                  if (var0 == 0) {
                     try {
                        if (var1 == null) {
                           throw new IOException(a(16264, 7419));
                        }

                        var7 = var1;
                        if (var0 != 0) {
                           break label55;
                        }

                        k = Z(var1.readAllBytes());
                        gw.C(
                           a(16278, -23321),
                           a(16267, -8170),
                           new Object[]{k.triangles(), k.glowTriangles().length, k.vertices(), String.format(Locale.ROOT, a(16271, -28061), k.rise())}
                        );
                     } catch (Throwable var5) {
                        if (var0 == 0 && var1 != null) {
                           try {
                              var1.close();
                           } catch (Throwable var4) {
                              var5.addSuppressed(var4);
                           }
                        }

                        throw var5;
                     }
                  }

                  if (var1 == null) {
                     return k;
                  }

                  var7 = var1;
               }

               var7.close();
            } catch (IOException | RuntimeException var6) {
               f = true;
               gw.F(a(16278, -23321), a(16268, 31097), var6);
            }

            return k;
         }

         var10000 = k;
      }

      return var10000;
   }

   public static jd.h Z(byte[] var0) {
      return O(var0, true);
   }

   static jd.h O(byte[] var0, boolean var1) {
      int var30 = 0;
      int var31 = 0;
      int var34 = 0;
      int var2;
      ByteBuffer var3;
      ByteBuffer var28;
      label215: {
         int var10000 = __$h.e;
         var3 = ByteBuffer.wrap(var0).order(ByteOrder.LITTLE_ENDIAN);
         var2 = var10000;
         int var27 = var0.length;
         if (var2 == 0) {
            if (var27 < 12) {
               throw new IllegalArgumentException(a(16259, 15578));
            }

            var28 = var3;
            if (var2 != 0) {
               break label215;
            }

            var27 = var3.getInt();
         }

         if (var27 != 827216456) {
            throw new IllegalArgumentException(a(16259, 15578));
         }

         var28 = var3;
      }

      int var4 = var28.getInt();
      int var5 = var3.getInt();
      int var29 = var4;
      if (var2 == 0) {
         if (var4 <= 0) {
            throw new IllegalArgumentException("Invalid HRN1 counts " + var4 + "/" + var5);
         }

         var29 = var4;
      }

      if (var2 == 0) {
         if (var29 > 65535) {
            throw new IllegalArgumentException("Invalid HRN1 counts " + var4 + "/" + var5);
         }

         var29 = var5;
      }

      if (var2 == 0) {
         if (var29 <= 0) {
            throw new IllegalArgumentException("Invalid HRN1 counts " + var4 + "/" + var5);
         }

         var29 = var5;
      }

      label218: {
         if (var2 == 0) {
            if (var29 > 8192) {
               throw new IllegalArgumentException("Invalid HRN1 counts " + var4 + "/" + var5);
            }

            var30 = var0.length;
            if (var2 != 0) {
               break label218;
            }

            long var38;
            var29 = (var38 = var30 - (12L + var4 * 22L + var5 * 6L)) == 0L ? 0 : (var38 < 0L ? -1 : 1);
         }

         if (var29 != 0) {
            throw new IllegalArgumentException("Invalid HRN1 counts " + var4 + "/" + var5);
         }

         var30 = var4 * 3;
      }

      float[] var6 = new float[var30];
      float[] var7 = new float[var4 * 2];
      int[] var8 = new int[var4];
      int[] var9 = new int[var4];
      boolean[] var10 = new boolean[var4];
      float var11 = 0.0F;
      float var12 = 0.0F;
      int var13 = 0;

      label173:
      while (true) {
         if (var13 < var4) {
            var31 = 0;
            if (var2 != 0) {
               break;
            }

            int var14 = 0;

            while (var14 < 5) {
               float var15 = var3.getFloat();
               if (var2 != 0) {
                  continue label173;
               }

               float var32 = var15;
               if (var2 == 0) {
                  if (!Float.isFinite(var15)) {
                     throw new IllegalArgumentException(a(16258, -7374));
                  }

                  var32 = Math.abs(var15);
               }

               float var39;
               int var33 = (var39 = var32 - 2.0F) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
               if (var2 == 0) {
                  if (var33 > 0) {
                     throw new IllegalArgumentException(a(16258, -7374));
                  }

                  var33 = var14;
               }

               label155: {
                  if (var33 < 3) {
                     var6[var13 * 3 + var14] = var15;
                     if (var2 == 0) {
                        break label155;
                     }
                  }

                  var7[var13 * 2 + var14 - 3] = var15;
               }

               var14++;
               if (var2 != 0) {
                  break;
               }
            }

            float var20 = (var3.get() & 0xFF) / 255.0F;
            float var22 = (var3.get() & 0xFF) / 255.0F;
            var8[var13] = A(var20 + (1.0F - var20) * var22);
            var9[var13] = A((float)Math.pow(var22, 1.2) * 0.9F);
            float var40;
            int var10002 = (var40 = var22 - 0.0F) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
            if (var2 == 0) {
               var10002 = var10002 > 0 ? 1 : 0;
            }

            var10[var13] = (var10002 != 0);
            var11 = Math.max(var11, var6[var13 * 3 + 1]);
            var12 += var6[var13 * 3 + 2];
            var13++;
            if (var2 == 0) {
               continue;
            }
         }

         var31 = var5 * 3;
         break;
      }

      int[] var19 = new int[var31];
      int var21 = 0;
      int var23 = 0;

      while (true) {
         if (var23 < var5) {
            var34 = 0;
            if (var2 != 0) {
               break;
            }

            boolean var16 = false;
            int var17 = 0;

            label224: {
               while (var17 < 3) {
                  if (var2 != 0) {
                     break label224;
                  }

                  int var18 = var3.getShort() & '\uffff';
                  if (var2 == 0) {
                     if (var18 >= var4) {
                        throw new IllegalArgumentException(a(16260, -10412));
                     }

                     var19[var23 * 3 + var17] = var18;
                     var16 |= var10[var18];
                     var17++;
                  }

                  if (var2 != 0) {
                     break;
                  }
               }

               if (var16) {
                  var21++;
               }

               var23++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         var34 = (var1 ? 1 : 0);
         break;
      }

      label119:
      if (var2 == 0) {
         if (var34 != 0) {
            var34 = var21;
            if (var2 != 0) {
               break label119;
            }

            if (var21 == 0) {
               throw new IllegalArgumentException(a(16263, 3502));
            }
         }

         var34 = var21;
      }

      int[] var24 = new int[var34];
      int var25 = 0;
      int var26 = 0;

      while (var25 < var5) {
         label108: {
            label227: {
               boolean[] var35 = var10;
               if (var2 == 0) {
                  if (var10[var19[var25 * 3]]) {
                     break label227;
                  }

                  var35 = var10;
               }

               int[] var10001 = var19;
               int var37 = var25 * 3;
               byte var10003 = 1;
               if (var2 == 0) {
                  if (var35[var19[var37 + 1]]) {
                     break label227;
                  }

                  var35 = var10;
                  var10001 = var19;
                  var37 = var25 * 3;
                  var10003 = 2;
               }

               if (!var35[var10001[var37 + var10003]]) {
                  break label108;
               }
            }

            var24[var26++] = var25;
         }

         var25++;
         if (var2 != 0) {
            break;
         }
      }

      return new jd.h(var6, var7, var8, var9, var19, var24, var11, var12 / var4);
   }

   public static double h(double var0) {
      int var10000 = __$h.e;
      jd.h var3 = f();
      int var2 = var10000;
      jd.h var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return 0.0;
         }

         var4 = var3;
      }

      return var4.rise() * var0;
   }

   static float O(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static int N(int var0) {
      return u0.B(var0);
   }

   public static int R(int var0, int var1, int var2, int var3) {
      int var28 = 0;
      float var5 = (var0 >> 16 & 0xFF) / 255.0F;
      int var4 = __$h.e;
      float var6 = (var0 >> 8 & 0xFF) / 255.0F;
      float var7 = (var0 & 0xFF) / 255.0F;
      float var8 = Math.max(var5, Math.max(var6, var7));
      float var9 = Math.min(var5, Math.min(var6, var7));
      float var10000 = var8;
      if (var4 == 0) {
         if (var8 <= 0.0F) {
            return var0;
         }

         var10000 = (var8 - var9) / var8;
      }

      float var10 = var10000;
      float var11 = O(0.34F, 0.55F, var10);
      var10000 = var11;
      if (var4 == 0) {
         if (var11 <= 0.0F) {
            return var0;
         }

         var10000 = Math.max(var8 - var9, 1.0E-6F);
      }

      label64: {
         float var12 = var10000;
         var10000 = var8;
         if (var4 == 0) {
            if (var8 == var5) {
               var10000 = ((var6 - var7) / var12 % 6.0F + 6.0F) % 6.0F;
               break label64;
            }

            var10000 = var8;
         }

         if (var4 == 0) {
            if (var10000 == var6) {
               var10000 = (var7 - var5) / var12 + 2.0F;
               break label64;
            }

            var10000 = (var5 - var6) / var12;
         }

         var10000 += 4.0F;
      }

      float var13 = var10000;
      var10000 = var13 * 60.0F;
      if (var4 == 0) {
         var13 = var10000;
         if (var13 > 300.0F) {
            var13 -= 360.0F;
         }

         var10000 = O(9.0F, 20.0F, var13);
      }

      float var14 = var10000;
      float var15 = O(18.0F, 60.0F, var13);
      int var16 = var0 & 0xFF000000;
      byte var17 = 16;

      while (true) {
         if (var17 >= 0) {
            var28 = var0 >> var17;
            if (var4 != 0) {
               break;
            }

            float var18 = (var28 & 0xFF) / 255.0F;
            float var19 = (var1 >> var17 & 0xFF) / 255.0F;
            float var20 = ((var2 >> var17 & 0xFF) + ((var3 >> var17 & 0xFF) - (var2 >> var17 & 0xFF)) * var15) / 255.0F;
            float var21 = var19 + (var20 - var19) * var14;
            float var22 = var8 * (1.0F - var10 + var10 * var21);
            int var23 = Math.round(Math.clamp(var18 + (var22 - var18) * var11, 0.0F, 1.0F) * 255.0F);
            var16 |= var23 << var17;
            var17 -= 8;
            if (var4 == 0) {
               continue;
            }
         }

         var28 = var16;
         break;
      }

      return var28;
   }

   public static void y(int[] var0, int[] var1, int var2, int var3, int var4) {
      int var6 = 0;
      int var5 = __$h.e;

      while (var6 < var0.length) {
         var1[var6] = R(var0[var6], var2, var3, var4);
         var6++;
         if (var5 != 0) {
            break;
         }
      }
   }

   public static boolean I(int var0, int var1, int var2) {
      return H(com.larpclient.loader.u0.b.k, var0, var1, var2);
   }

   public static boolean H(com.larpclient.loader.u0.b var0, int var1, int var2, int var3) {
      int var4 = __$h.e;
      long var12;
      int var10000 = (var12 = o - com.larpclient.bk.U) == 0L ? 0 : (var12 < 0L ? -1 : 1);
      if (var4 == 0) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = var0.ordinal();
      }

      int var5 = var10000;

      try {
         if (f() == null) {
            return false;
         }

         label76: {
            label75: {
               if (r[var5] != null) {
                  long var13;
                  var10000 = (var13 = h[var5] - com.larpclient.bk.U) == 0L ? 0 : (var13 < 0L ? -1 : 1);
                  if (var4 != 0) {
                     break label76;
                  }

                  if (var10000 == 0) {
                     break label75;
                  }
               }

               D(var0);
               t[var5] = ~var1;
            }

            var10000 = var1;
         }

         label86: {
            int[] var10001 = t;
            int var10002 = var5;
            if (var4 == 0) {
               if (var10000 != t[var5]) {
                  break label86;
               }

               var10000 = var2;
               var10001 = L;
               var10002 = var5;
            }

            if (var4 == 0) {
               if (var10000 != var10001[var10002]) {
                  break label86;
               }

               var10000 = var3;
               if (var4 != 0) {
                  return (var3 != 0);
               }

               var10001 = x;
               var10002 = var5;
            }

            if (var10000 == var10001[var10002]) {
               return true;
            }
         }

         y(F, d, var1, var2, var3);
         DynamicTexture var6 = r[var5];
         NativeImage var7 = var6.getPixels();
         int var8 = var7.getWidth();
         int var9 = 0;

         label51: {
            while (var9 < d.length) {
               var7.setPixel(var9 % var8, var9 / var8, d[var9]);
               if (var4 != 0) {
                  break label51;
               }

               var9++;
               if (var4 != 0) {
                  break;
               }
            }

            var6.upload();
            t[var5] = var1;
            L[var5] = var2;
            x[var5] = var3;
         }

         gw.a(a(16278, -23321), a(16261, -1038), new Object[]{var0.j, Integer.toHexString(var1), Integer.toHexString(var2), Integer.toHexString(var3)});
         return true;
      } catch (IOException | RuntimeException var10) {
         o = com.larpclient.bk.U;
         Arrays.fill(r, null);
         gw.F(a(16278, -23321), var0.j + " texture unavailable; horns hidden until resource reload", var10);
         return false;
      }
   }

   private static void D(com.larpclient.loader.u0.b var0) throws IOException {
      int var11 = 0;
      int var10000 = __$h.e;
      InputStream var2 = jd.class.getResourceAsStream(a(16270, 16748));
      int var1 = var10000;

      try {
         InputStream var10 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               throw new IOException(a(16256, 9746));
            }

            var10 = var2;
         }

         NativeImage var3 = NativeImage.read(var10);

         DynamicTexture var4;
         try {
            label70: {
               var11 = var3.getPixels();
               label69:
               if (var1 == 0) {
                  F = var11;
                  if (d != null) {
                     var11 = d;
                     if (var1 != 0) {
                        break label69;
                     }

                     if (d.length == F.length) {
                        break label70;
                     }
                  }

                  var11 = new int[F.length];
               }

               d = var11;
            }

            var4 = new DynamicTexture(() -> "LARP China Hat " + var0.j, var3);
         } catch (RuntimeException var8) {
            var3.close();
            throw var8;
         }

         try {
            Minecraft.getInstance().getTextureManager().register(p[var0.ordinal()], var4);
         } catch (RuntimeException var7) {
            var4.close();
            throw var7;
         }

         com.larpclient.bg.V(jd.t.f);
         r[var0.ordinal()] = var4;
         h[var0.ordinal()] = com.larpclient.bk.U;
         if (var0 != com.larpclient.loader.u0.b.k) {
            gw.C(a(16257, -29796), a(16265, -13586), new Object[]{var0.j});
         }
      } catch (Throwable var9) {
         if (var1 == 0 && var2 != null) {
            try {
               var2.close();
            } catch (Throwable var6) {
               var9.addSuppressed(var6);
            }
         }

         throw var9;
      }

      InputStream var12 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var12 = var2;
      }

      var12.close();
   }

   public static RenderType Y() {
      return W(com.larpclient.loader.u0.b.k);
   }

   public static RenderType W(com.larpclient.loader.u0.b var0) {
      return jd.t.I[var0.ordinal()];
   }

   static RenderPipeline N() {
      return jd.t.f;
   }

   public static void E(VertexConsumer var0, Matrix4f var1, jd.h var2, double var3) {
      float var6 = (float)var3;
      float[] var7 = var2.points;
      float[] var8 = var2.uvs;
      int[] var9 = var2.indices;
      int var10 = var9.length;
      int var5 = __$h.e;
      int var11 = 0;

      while (true) {
         if (var11 < var10) {
            int var12 = var9[var11];
            var0.addVertex(var1, var7[var12 * 3] * var6, -0.5F - var7[var12 * 3 + 1] * var6, var7[var12 * 3 + 2] * var6)
               .setUv(var8[var12 * 2], var8[var12 * 2 + 1])
               .setColor(var2.colors[var12]);
            if (var5 != 0) {
               break;
            }

            var11++;
            if (var5 == 0) {
               continue;
            }
         }

         q2.U(a(16269, -15544), var2.triangles());
         break;
      }
   }

   public static void N(VertexConsumer var0, Matrix4f var1, jd.h var2, double var3) {
      float var6 = (float)var3;
      float[] var7 = var2.points;
      int var5 = __$h.e;
      float[] var8 = var2.uvs;
      int[] var9 = var2.glowTriangles;
      int var10 = var9.length;
      int var11 = 0;

      while (var11 < var10) {
         int var12 = var9[var11];
         int var13 = 0;

         while (true) {
            if (var13 < 3) {
               int var14 = var2.indices[var12 * 3 + var13];
               var0.addVertex(var1, var7[var14 * 3] * var6, -0.5F - var7[var14 * 3 + 1] * var6, var7[var14 * 3 + 2] * var6)
                  .setUv(var8[var14 * 2], var8[var14 * 2 + 1])
                  .setColor(var2.glow[var14]);
               if (var5 != 0) {
                  break;
               }

               var13++;
               if (var5 == 0) {
                  continue;
               }
            }

            var11++;
            break;
         }

         if (var5 != 0) {
            break;
         }
      }
   }

   static int A(float var0) {
      int var1 = Math.round(Math.clamp(var0, 0.0F, 1.0F) * 255.0F);
      return 0xFF000000 | var1 << 16 | var1 << 8 | var1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record h(float[] points, float[] uvs, int[] colors, int[] glow, int[] indices, int[] glowTriangles, float rise, float centerZ) {
      public int vertices() {
         return this.colors.length;
      }

      public int triangles() {
         return this.indices.length / 3;
      }
   }

   private static final class t {
      static RenderPipeline f;
      static RenderType[] I;

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
