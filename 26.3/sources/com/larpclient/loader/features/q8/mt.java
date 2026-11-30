package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.q2;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;

public final class mt {
   private static jd.h d;
   private static boolean j;
   private static  String[] a;
   private static  String[] b;

   private mt() {
   }

   public static jd.h Q() {
      InputStream var7 = null;
      int var0 = __$h.e;
      jd.h var10000 = d;
      if (var0 == 0) {
         if (d == null && !j) {
            try {
               label55: {
                  InputStream var1 = mt.class.getResourceAsStream("/assets/larp-client/models/hats/dominus.bin");
                  if (var0 == 0) {
                     try {
                        if (var1 == null) {
                           throw new IOException("missing resource");
                        }

                        var7 = var1;
                        if (var0 != 0) {
                           break label55;
                        }

                        d = A(var1.readAllBytes());
                        gw.C(
                           "ChinaHat",
                           "Dominus mesh loaded; {} triangles, {} vertices, {} blocks above the head",
                           new Object[]{d.triangles(), d.vertices(), String.format(Locale.ROOT, "%.3f", d.rise())}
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
                     return d;
                  }

                  var7 = var1;
               }

               var7.close();
            } catch (IOException | RuntimeException var6) {
               j = true;
               gw.F(a(-4684, 28746), "Dominus mesh unavailable; Dominus hidden until restart", var6);
            }

            return d;
         }

         var10000 = d;
      }

      return var10000;
   }

   public static jd.h A(byte[] var0) {
      return jd.O(var0, false);
   }

   public static double z(double var0) {
      int var10000 = __$h.e;
      jd.h var3 = Q();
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

   public static RenderType V() {
      int var0 = __$h.e;
      long var10000 = mt.f.J;
      if (var0 == 0) {
         if (mt.f.J == com.larpclient.bk.U) {
            return mt.f.s;
         }

         com.larpclient.bg.V(jd.N());
         var10000 = com.larpclient.bk.U;
      }

      mt.f.J = var10000;
      return mt.f.s;
   }

   static int U(int var0, int var1) {
      int var3 = -16777216;
      int var2 = __$h.e;
      int var4 = var0 & 0xFF;
      byte var5 = 16;

      int var10000;
      while (true) {
         if (var5 >= 0) {
            var10000 = var3;
            if (var2 != 0) {
               break;
            }

            var3 |= ((var1 >> var5 & 0xFF) * var4 + 127) / 255 << var5;
            var5 -= 8;
            if (var2 == 0) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   public static void C(VertexConsumer var0, Matrix4f var1, jd.h var2, double var3, int var5) {
      float var7 = (float)var3;
      int var10000 = __$h.e;
      float[] var8 = var2.points();
      float[] var9 = var2.uvs();
      int var6 = var10000;
      int[] var10 = var2.colors();
      int[] var11 = var2.indices();
      int var12 = var11.length;
      int var13 = 0;

      while (true) {
         if (var13 < var12) {
            int var14 = var11[var13];
            var0.addVertex(var1, var8[var14 * 3] * var7, -0.5F - var8[var14 * 3 + 1] * var7, var8[var14 * 3 + 2] * var7)
               .setUv(var9[var14 * 2], var9[var14 * 2 + 1])
               .setColor(U(var10[var14], var5));
            if (var6 != 0) {
               break;
            }

            var13++;
            if (var6 == 0) {
               continue;
            }
         }

         q2.U("China Hat Dominus triangles", var2.triangles());
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class f {
      static RenderType s;
      static long J;

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
