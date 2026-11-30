package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.q2;
import com.larpclient.r3;
import com.larpclient.rr;
import com.larpclient.sd;
import com.larpclient.rr.t;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class _x {
   private static  String p;
   private static final float s = 0.86F;
   private static final float B = 2.25F;
   private static final float P = 0.05F;
   private static final float C = 0.66F;
   private static final int R = 9;
   private static  RenderPipeline o;
   private static Map<String, com.larpclient.loader.features.q8._x.n> k;
   private static Map<String, RenderType> U;
   private static com.larpclient.loader.features.q8._x.x i;
   private static  String[] a;
   private static  String[] b;

   private static Identifier s(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   private _x() {
   }

   public static void q() {
      i = null;
   }

   private static com.larpclient.loader.features.q8._x.n g(String var0) {
      int var1;
      label70: {
         int var10000 = __$h.e;
         com.larpclient.loader.features.q8._x.n var2 = k.get(var0);
         var1 = var10000;
         com.larpclient.loader.features.q8._x.n var13 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               break label70;
            }

            var13 = var2;
         }

         if (var1 != 0) {
            return var13;
         }

         if (var13.x == com.larpclient.bk.U) {
            return var2;
         }
      }

      ResourceManager var3 = Minecraft.getInstance().getResourceManager();
      Identifier var4 = s("models/emotes/" + var0 + "/albedo.png");

      try {
         InputStream var5 = var3.getResourceOrThrow(s("models/emotes/" + var0 + "/mesh.bin")).open();

         com.larpclient.loader.features.q8._x.n var8;
         try {
            var3.getResourceOrThrow(var4);
            com.larpclient.rr.p var6 = rr.b(var5);
            Object var14 = var6;
            if (var1 == 0) {
               if (var6.parts().size() != 2) {
                  throw new IOException("Prop needs a body and a wheel part");
               }

               com.larpclient.bg.V(o);
               var14 = U.computeIfAbsent(
                  var0, var1x -> RenderType.create("larp_emote_prop_" + var1x, RenderSetup.builder(o).withTexture("Sampler0", var4).createRenderSetup())
               );
            }

            RenderType var7 = (RenderType)var14;
            com.larpclient.loader.features.q8._x.n var12 = new com.larpclient.loader.features.q8._x.n(var6, var7, com.larpclient.bk.U);
            k.put(var0, var12);
            gw.C(a(-18819, -16926), "Prop {} ready: {} triangles, resource generation {}", new Object[]{var0, var6.triangles(), var12.x});
            var8 = var12;
         } catch (Throwable var10) {
            if (var1 == 0 && var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         InputStream var15 = var5;
         if (var1 == 0) {
            if (var5 == null) {
               return var8;
            }

            var15 = var5;
         }

         var15.close();
         return var8;
      } catch (IOException var11) {
         throw new IllegalStateException("Emote prop " + var0 + " failed to load; reload resources to retry", var11);
      }
   }

   static void i(_6.s var0) {
      float var21 = 0;
      int var10000 = __$h.e;
      i = null;
      int var1 = var10000;
      _6.s var19 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return;
         }

         var19 = var0;
      }

      float var2;
      float var4;
      label70: {
         var2 = var19.track()[6] * var0.fade() * var0.avatarScale();
         float var3 = Math.min(1.0F, var0.age() / 9.0F);
         var4 = var0.stopping() ? Math.min(1.0F, var0.stopAge() / 4.0F) : var3;
         byte var20 = (byte)(var0.stopping() ? 1 : 0);
         if (var1 == 0) {
            if (var20 != 0) {
               var21 = (1.0F - var4) * 0.45F;
               break label70;
            }

            var21 = var3;
            if (var1 != 0) {
               break label70;
            }

            float var23;
            var20 = (byte)((var23 = var3 - 1.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1));
         }

         var21 = var20 < 0 ? (1.0F - var3) * (1.0F - var3) * 0.55F : 0.0F;
      }

      float var5;
      label62: {
         var5 = var21;
         float var22 = var2;
         float var10001 = 0.001F;
         if (var1 == 0) {
            if (!(var2 < 0.001F)) {
               break label62;
            }

            var22 = var5;
            var10001 = 0.0F;
         }

         if (var22 <= var10001) {
            return;
         }
      }

      com.larpclient.loader.features.q8._x.n var6 = g(var0.prop());
      float[] var7 = var0.track();
      Quaternionf var8 = new Quaternionf().rotationY((float)Math.toRadians(180.0F - var0.facing()));
      Quaternionf var9 = new Quaternionf(var8).rotateY(var7[4]);
      Quaternionf var10 = new Quaternionf(var9).rotateZ(var7[5]).rotateX(var7[3]);
      boolean var11 = a(-18817, -14825).equals(var0.prop());
      float var12 = var11 ? var0.avatarScale() : var2;
      Vector3f var13 = var8.transform(new Vector3f(var7[0] * var12, 0.0F, var7[2] * var12));
      Vec3 var14 = var0.feet().add(var13.x, var13.y, var13.z);
      Vector3f var15 = var9.transform(new Vector3f(0.0F, var7[1] * var2, 0.0F));
      ClientLevel var16 = Minecraft.getInstance().level;
      int var17 = 15;
      if (var1 == 0) {
         if (var16 != null) {
            BlockPos var18 = BlockPos.containing(var14.x, var14.y + 1.2, var14.z);
            var17 = var16.getRawBrightness(var18, var16.getSkyDarken());
         }

         F(var6, var17);
      }

      i = new com.larpclient.loader.features.q8._x.x(
         var6,
         var14,
         var9,
         var10,
         var14.add(var15.x, var15.y, var15.z),
         var2,
         Math.clamp(0.42F - var7[1] * 0.9F, 0.0F, 0.5F) * Math.min(1.0F, var2),
         0.55F + 1.9F * var4,
         var5,
         var11 ? var0.age() + var0.stopAge() : -1.0F,
         var11 && com.larpclient.be.y("Emotes"),
         Math.round(170.0F * i(var17))
      );
   }

   private static float i(int var0) {
      return 0.22F + 0.78F * (float)Math.pow(var0 / 15.0, 1.3);
   }

   private static void F(com.larpclient.loader.features.q8._x.n var0, int var1) {
      int var2 = __$h.e;
      int var10000 = var0.N;
      if (var2 == 0) {
         if (var0.N == var1) {
            return;
         }

         var10000 = var1;
      }

      float var3 = i(var10000);
      int var4 = 0;

      label42:
      while (true) {
         var10000 = var4;
         int var10001 = var0.H.length;

         label39:
         while (var10000 < var10001) {
            int[] var5 = ((t)var0.n.parts().get(var4)).colors();
            if (var2 != 0) {
               return;
            }

            int[] var6 = var0.H[var4];
            int var7 = 0;

            while (var7 < var5.length) {
               var10000 = var5[var7];
               var10001 = 255;
               if (var2 != 0) {
                  continue label39;
               }

               int var8 = Math.round((var10000 & 0xFF) * var3);
               var6[var7] = 0xFF000000 | var8 << 16 | var8 << 8 | var8;
               var7++;
               if (var2 != 0) {
                  break;
               }
            }

            var4++;
            if (var2 == 0) {
               continue label42;
            }
            break;
         }

         var0.N = var1;
         return;
      }
   }

   public static void L(sd var0, boolean var1) {
      com.larpclient.loader.features.q8._x.x var3 = i;
      int var2 = __$h.e;
      if (var3 != null) {
         com.larpclient.loader.features.q8._x.x var6;
         label59: {
            label60: {
               float var10001;
               label61: {
                  byte var10000 = (byte)(var1 ? 1 : 0);
                  if (var2 == 0) {
                     if ((var1 ? 1 : 0) != 0) {
                        return;
                     }

                     var5 = var3.puffAlpha;
                     var10001 = 0.0F;
                     if (var2 != 0) {
                        break label61;
                     }

                     float var9;
                     var10000 = (byte)((var9 = var3.puffAlpha - 0.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1));
                  }

                  if (var10000 > 0) {
                     var0.I(var3.ground.x, var3.ground.y + 0.02, var3.ground.z, 1.1 * var3.puff, 0.5 + 0.4 * var3.puff, gb.n(-1446155, var3.puffAlpha));
                     var0.I(var3.ground.x, var3.ground.y + 0.03, var3.ground.z, 0.6 * var3.puff, 0.35, gb.n(-1, var3.puffAlpha * 0.7));
                  }

                  var5 = var3.scale;
                  if (var2 != 0) {
                     break label60;
                  }

                  var10001 = 0.001F;
               }

               if (var5 < var10001) {
                  return;
               }

               var6 = var3;
               if (var2 != 0) {
                  break label59;
               }

               var5 = var3.shadow;
            }

            if (var5 > 0.0F) {
               D(var0, var3);
            }

            var6 = var3;
         }

         List var4 = var6.prop.n.parts();
         sd var7 = var0;
         com.larpclient.loader.features.q8._x.x var8 = var3;
         if (var2 == 0) {
            var0.U(var3.prop.o, var3.bodyOrigin, var3.bodyRotation, var3.scale, ((t)var4.get(0)).vertices(), var3.prop.H[0]);
            var0.U(var3.prop.o, var3.ground, var3.carRotation, var3.scale, ((t)var4.get(1)).vertices(), var3.prop.H[1]);
            q2.U(a(-18824, -9481), var3.prop.n.triangles());
            if (!(var3.effectsAge >= 0.0F)) {
               return;
            }

            var7 = var0;
            var8 = var3;
         }

         N(var7, var8);
      }
   }

   private static void N(sd var0, com.larpclient.loader.features.q8._x.x var1) {
      int var16 = 0;
      int var2;
      float var3;
      float var15;
      int var10000 = __$h.e;
      var3 = r3.x(var1.effectsAge);
      var2 = var10000;
      var15 = var3;
      label68:
      if (var2 == 0) {
         if (var3 >= 0.0F) {
            var15 = var3;
            if (var2 != 0) {
               break label68;
            }

            if (var3 < 3.0F) {
               Vec3 var4 = D(var1, -0.3672F, 0.37802F, 0.43596F);
               float var5 = var3 / 3.0F;
               var0.b(var4.x, var4.y, var4.z, 0.34F * var1.scale * (1.0F - var5 * var5), var3 * 0.7F, gb.n(-11654, 1.0F - var5));
            }
         }

         var15 = var3;
      }

      float var18;
      var16 = (var18 = var15 - 0.0F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
      label61:
      if (var2 == 0) {
         if (var16 >= 0) {
            float var19;
            var16 = (var19 = var3 - 6.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
            if (var2 != 0) {
               break label61;
            }

            if (var16 < 0) {
               float var9 = var3 / 6.0F;
               var0.I(var1.ground.x, var1.ground.y + 0.02, var1.ground.z, (0.72F + 0.5F * var9) * var1.scale, 0.3F, gb.n(-4607064, 0.28F * (1.0F - var9)));
            }
         }

         var16 = var1.chipGray;
      }

      int var10 = var16;
      int[] var11 = new int[r3.T.length / 5];
      Arrays.fill(var11, 0xFF000000 | var10 << 16 | var10 << 8 | var10);
      Iterator var6 = r3.e(var1.effectsAge).iterator();

      while (true) {
         if (var6.hasNext()) {
            com.larpclient.r3.d var7 = (com.larpclient.r3.d)var6.next();
            if (var2 != 0) {
               break;
            }

            if (var7.scale() <= 0.0F) {
               continue;
            }

            Quaternionf var8 = new Quaternionf(var1.carRotation).rotateXYZ(var7.spin(), var7.spin() * 0.7F, var7.spin() * 1.3F);
            var0.U(var1.prop.o, D(var1, var7.x(), var7.y(), var7.z()), var8, var7.scale() * var1.scale, r3.T, var11);
            if (var2 == 0) {
               continue;
            }
         }

         com.larpclient.loader.features.q8._x.x var17 = var1;
         if (var2 == 0) {
            if (!var1.coins) {
               break;
            }

            var17 = var1;
         }

         for (com.larpclient.r3.z var13 : r3.G(var17.effectsAge)) {
            if (!(var13.scale() <= 0.0F)) {
               Quaternionf var14 = new Quaternionf(var1.carRotation).rotateY(var13.yaw()).rotateX(var13.pitch());
               com.larpclient.be.i(
                  var0, (com.larpclient.be.s)com.larpclient.be.e.get(var13.kind()), D(var1, var13.x(), var13.y(), var13.z()), var14, var13.scale() * var1.scale
               );
               if (var2 != 0) {
                  return;
               }
            }
         }

         return;
      }
   }

   private static Vec3 D(com.larpclient.loader.features.q8._x.x var0, float var1, float var2, float var3) {
      Vector3f var4 = var0.carRotation.transform(new Vector3f(var1, var2, var3).mul(var0.scale));
      return var0.ground.add(var4.x, var4.y, var4.z);
   }

   private static void D(sd var0, com.larpclient.loader.features.q8._x.x var1) {
      int var2 = __$h.e;
      float var14;
      int var10000 = (var14 = var1.effectsAge - 0.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
      if (var2 == 0) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      int var3 = var10000;
      float var4 = 0.32F * var1.scale;
      float var5 = (var3 != 0 ? 0.66F : 0.86F) * var1.scale;
      float var6 = (var3 != 0 ? 0.66F : 2.25F) * var1.scale;
      float var7 = var3 != 0 ? 0.0F : 0.05F * var1.scale;
      int var8 = gb.n(-16777216, var1.shadow);
      byte var9 = 0;
      float[][] var10 = new float[][]{{-var5, var7 - var6}, {var5, var7 - var6}, {var5, var7 + var6}, {-var5, var7 + var6}};
      float[][] var11 = new float[][]{
         {-var5 - var4, var7 - var6 - var4}, {var5 + var4, var7 - var6 - var4}, {var5 + var4, var7 + var6 + var4}, {-var5 - var4, var7 + var6 + var4}
      };
      r(var0, var1, var10[3], var8, var10[2], var8, var10[1], var8, var10[0], var8);
      int var12 = 0;

      while (var12 < 4) {
         int var13 = (var12 + 1) % 4;
         r(var0, var1, var11[var12], var9, var11[var13], var9, var10[var13], var8, var10[var12], var8);
         var12++;
         if (var2 != 0) {
            break;
         }
      }
   }

   private static void r(
      sd var0, com.larpclient.loader.features.q8._x.x var1, float[] var2, int var3, float[] var4, int var5, float[] var6, int var7, float[] var8, int var9
   ) {
      L(var0, var1, var2, var3);
      L(var0, var1, var4, var5);
      L(var0, var1, var6, var7);
      L(var0, var1, var8, var9);
   }

   private static void L(sd var0, com.larpclient.loader.features.q8._x.x var1, float[] var2, int var3) {
      Vector3f var4 = var1.carRotation.transform(new Vector3f(var2[0], 0.0F, var2[1]));
      var0.vertex(var1.ground.x + var4.x, var1.ground.y + 0.015, var1.ground.z + var4.z, var3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class n { public n(Object... args) {} 
    public static int x = 0;

    public static int N = 0;
}

   public static class x { public x(Object... args) {} 
    public static int[] puffAlpha = null;

    public static boolean ground = false;

    public static float scale = 0;

    public static int[] shadow = null;

    public static int chipGray = 0;
}
}
