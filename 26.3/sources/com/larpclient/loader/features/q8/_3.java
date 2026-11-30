package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.sd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class _3 {
   public static final float n = 0.12F;
   public static final int Q = 73;
   private static final int[] L = new int[]{4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 0};
   private static final float[] Z = new float[]{0.27F, 0.2F, 0.2F, 0.1F};
   public static final List<_3.i> k = G();
   public static  List<_3.y> X;
   public static final List<_3.z> l = List.of(
      new _3.z(0, 1, 0.028F, true),
      new _3.z(1, 2, 0.024F, true),
      new _3.z(2, 3, 0.019F, true),
      new _3.z(3, 4, 0.012F, false),
      new _3.z(2, 19, 0.013F, false),
      new _3.z(19, 7, 0.008F, false),
      new _3.z(2, 22, 0.012F, false),
      new _3.z(22, 10, 0.007F, false),
      new _3.z(2, 25, 0.01F, false),
      new _3.z(25, 13, 0.005F, false)
   );
   public static final float f = (float) (-Math.PI / 12);
   public static final float p = (float) (-Math.PI / 2);
   public static final float P = 0.08F;
   public static final float I = 0.5F;
   public static final float y = (float) (Math.PI * 2.0 / 11.0);
   public static final float M = 40.0F;
   public static final float u = 8.0F;
   public static final float e = 16.0F;
   public static final float x = 14.0F;
   public static final float E = 10.0F;
   public static final float K = 1.38F;
   public static final float V = 0.16F;
   public static final float Y = 2.0F;

   private static List<_3.i> G() {
      ArrayList var0 = new ArrayList<>(
         List.of(
            new _3.i(0.0F, 0.0F, 0.0F),
            new _3.i(0.21F, 0.29F, -0.015F),
            new _3.i(0.48F, 0.47F, 0.045F),
            new _3.i(1.14F, 0.49F, 0.05F),
            new _3.i(1.52F, 0.12F, 0.08F),
            new _3.i(0.0F, 0.0F, 0.0F),
            new _3.i(0.0F, 0.0F, 0.0F),
            new _3.i(1.18F, -0.45F, 0.06F),
            new _3.i(0.0F, 0.0F, 0.0F),
            new _3.i(0.0F, 0.0F, 0.0F),
            new _3.i(0.68F, -0.55F, 0.03F),
            new _3.i(0.0F, 0.0F, 0.0F),
            new _3.i(0.0F, 0.0F, 0.0F),
            new _3.i(0.1F, -0.7F, 0.005F),
            new _3.i(0.0F, 0.0F, 0.0F),
            new _3.i(0.0F, 0.0F, 0.0F)
         )
      );

      for (int var1 = 0; var1 < 4; var1++) {
         _3.i var2 = (_3.i)var0.get(L[var1 * 3]);
         _3.i var3 = (_3.i)var0.get(L[var1 * 3 + 3]);
         _3.i var4 = T(T(var2, var3, 0.5F), (_3.i)var0.get(2), Z[var1] * 2.0F);

         for (int var5 = 1; var5 < 3; var5++) {
            float var6 = var5 / 3.0F;
            var0.set(L[var1 * 3 + var5], T(T(var2, var4, var6), T(var4, var3, var6), var6));
         }
      }

      return List.copyOf(var0);
   }

   public static float P(float var0) {
      return 1.0F - Math.clamp((var0 - (float) (-Math.PI / 12)) / (float) (-Math.PI * 5.0 / 12.0), 0.0F, 1.0F);
   }

   public static _3.d s(boolean var0, boolean var1, float var2, float var3) {
      return l(var0 ? 1.0F : 0.0F, var1 ? 1.0F : 0.0F, var2, var3);
   }

   public static _3.d l(float var0, float var1, float var2, float var3) {
      return Z(var0, var1, var2, var3, 0.0F, 0.0F, 0.0F);
   }

   public static _3.d Z(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = Math.clamp(var0, 0.0F, 1.0F);
      float var8 = Math.clamp(var1, 0.0F, 1.0F);
      float var9 = Math.clamp(var4, 0.0F, 1.0F) * var8;
      float var10 = Math.clamp(var5, 0.0F, 1.0F) * var8;
      float var11 = Math.clamp(var2 * var2 / 100.0F, 0.0F, 1.0F) * (-90.0F - var3);
      return new _3.d(
         0.34F * var8,
         0.46F * var8,
         (1.38F - 0.42F * var7) * (1.0F - var8),
         0.16F * (1.0F - var8),
         18.0F * var7 * (1.0F - var8) + var11 * var8,
         1.0F - 0.24F * var8,
         1.0F - 0.08F * var8,
         7.0F * (1.0F - var8) + 2.0F * var8,
         (11.0F * (1.0F - var8) + 1.5F * var8) * (1.0F - 0.8F * var9),
         0.09F,
         0.025F,
         -6.0F - 3.0F * var7,
         -3.0F,
         0.12F,
         40.0F * var9 + var10 * (8.0F + 16.0F * (float)Math.sin(var6))
      );
   }

   public static Matrix4f F(_3.d var0, float var1, float var2, float var3, float var4, int var5) {
      return b(
         new Matrix4f().rotateY(x(180.0F - var1)).translate(0.0F, var0.preY, var0.preZ).rotateX(x(var0.pitch)).translate(0.0F, var0.anchorY, var0.anchorZ),
         var0,
         var2,
         var3,
         var4,
         var5
      );
   }

   public static Matrix4f j(_3.d var0, float var1, float var2, float var3, int var4, boolean var5) {
      return b(
         new Matrix4f()
            .translate(0.0F, var5 ? 0.125F : 0.0F, 0.0F)
            .translate(0.0F, 1.501F, 0.0F)
            .scale(1.0666667F)
            .scale(-1.0F, -1.0F, 1.0F)
            .translate(0.0F, 1.38F, 0.16F),
         var0,
         var1,
         var2,
         var3,
         var4
      );
   }

   private static Matrix4f b(Matrix4f var0, _3.d var1, float var2, float var3, float var4, int var5) {
      float var6 = var2 * var1.frequency;
      float var7 = (float)(Math.sin(var6) + 0.16 * Math.sin(var6 * 2.0F)) * var1.amplitude;
      float var8 = (18.0F + var7 + Math.clamp(var3, 0.0F, 1.0F) * var1.walkSpread) * var1.openScale + var1.sweep;
      return var0.scale(var4 * var1.scale)
         .translate(var5 * var1.hingeX, 0.0F, var1.hingeZ)
         .rotateY(x(-var5 * var8))
         .rotateZ(x(var5 * (var1.splay + 3.5F * (float)Math.cos(var6))))
         .rotateX(x(var1.wingPitch));
   }

   public static _3.n i(float var0, float var1, float var2, float var3) {
      return y(var0, var1, var2, var3, 0.0F, 0.0F, 0.0F);
   }

   public static _3.n y(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      int var10000 = __$h.e;
      float var8 = Math.clamp(var3, 0.0F, 1.0F);
      float var9 = x(-14.0F * Math.clamp(var4, 0.0F, 1.0F) * var8 + 10.0F * Math.clamp(var5, 0.0F, 1.0F) * var8 * (float)Math.cos(var6 - 0.55F));
      ArrayList var10 = new ArrayList<>(k);
      _3.i var11 = (_3.i)var10.get(2);
      int var7 = var10000;
      float var12 = var0 * 0.12F;
      float var13 = 0.075F + 0.018F * (float)Math.sin(var12 - 0.7F);
      int var14 = 0;

      while (var14 < 13) {
         _3.i var15 = T(var11, (_3.i)var10.get(L[var14]), 0.5F);
         var10.add(new _3.i(var15.x, var15.y, var15.z + (var14 % 3 != 0 ? var13 : 0.008F)));
         var14++;
         if (var7 != 0) {
            break;
         }
      }

      float var27 = x(8.0F + 7.0F * (float)Math.sin(var12 - 0.65F) + 5.0F * Math.clamp(var1, 0.0F, 1.0F) + 7.0F * var2);
      float var28 = x(-4.0F * var2 + 2.0F * (float)Math.sin(var12 - 0.95F));
      float var16 = 1.0F - 0.7F * Math.clamp(var3, 0.0F, 1.0F);
      int var17 = 0;

      while (var17 < var10.size()) {
         label54: {
            var10000 = var17;
            if (var7 == 0) {
               if (var17 == 0) {
                  break label54;
               }

               var10000 = var17;
            }

            if (var7 == 0) {
               if (var10000 == 1) {
                  break label54;
               }

               var10000 = var17;
            }

            if (var10000 != 2) {
               _3.i var18 = (_3.i)var10.get(var17);
               float var19 = Math.clamp(var18.x / 0.48F, 0.0F, 1.0F);
               float var20 = var27 * var19 * var16 + var9 * var19;
               float var21 = var28 * var19 * var16;
               float var22 = var18.x - var11.x;
               float var23 = var18.y - var11.y;
               float var24 = var18.z - var11.z;
               float var25 = var22 * (float)Math.cos(var20) + var24 * (float)Math.sin(var20);
               float var26 = -var22 * (float)Math.sin(var20) + var24 * (float)Math.cos(var20);
               var10.set(
                  var17,
                  new _3.i(
                     var11.x + var25 * (float)Math.cos(var21) - var23 * (float)Math.sin(var21),
                     var11.y + var25 * (float)Math.sin(var21) + var23 * (float)Math.cos(var21),
                     var11.z + var26
                  )
               );
            }
         }

         var17++;
         if (var7 != 0) {
            break;
         }
      }

      return new _3.n(List.copyOf(var10), 0.88F + 0.12F * (float)Math.sin(var12 - 0.25F));
   }

   public static Vec3 s(Vec3 var0, Matrix4f var1, int var2, _3.i var3) {
      float var4 = var2 * var3.x;
      float var5 = var3.y;
      float var6 = var3.z;
      return var0.add(
         var1.m00() * var4 + var1.m10() * var5 + var1.m20() * var6 + var1.m30(),
         var1.m01() * var4 + var1.m11() * var5 + var1.m21() * var6 + var1.m31(),
         var1.m02() * var4 + var1.m12() * var5 + var1.m22() * var6 + var1.m32()
      );
   }

   public static _3.s Y(Vec3 var0, Matrix4f var1, int var2, _3.n var3, int var4, int var5, float var6) {
      return new _3.s(
         var3.points.stream().map(var3x -> s(var0, var1, var2, var3x)).toList(),
         new Vec3(var1.m20(), var1.m21(), var1.m22()).normalize(),
         var4,
         var5,
         var6,
         var3.pulse
      );
   }

   public static int i(_3.s var0, int var1) {
      double var11 = 0;
      int var2;
      int var4;
      int var9;
      label66: {
         label70: {
            var2 = __$h.e;
            float var3 = var1 < k.size() ? k.get(var1).x / 1.52F : 0.4F;
            var4 = gb.o(var0.primary, var0.secondary, Math.clamp(var3, 0.0F, 1.0F));
            var9 = var1;
            List var10001 = k;
            if (var2 == 0) {
               if (var1 < k.size()) {
                  break label70;
               }

               var9 = var1;
               var10001 = k;
            }

            var9 -= var10001.size();
            if (var2 != 0) {
               break label66;
            }

            if (var9 % 3 != 0) {
               var9 = 1;
               break label66;
            }
         }

         var9 = 0;
      }

      label71: {
         int var5 = var9;
         var9 = var5;
         if (var2 == 0) {
            if (var5 != 0) {
               var11 = 0.9;
               break label71;
            }

            var9 = var1;
         }

         if (var2 == 0) {
            if (var9 >= k.size()) {
               var11 = 0.56;
               break label71;
            }

            var9 = var1;
         }

         var11 = var9 < 3 ? 0.3 : 0.62;
      }

      double var6;
      label44: {
         var6 = var11;
         var9 = var1;
         if (var2 == 0) {
            if (var1 >= k.size()) {
               var9 = 212;
               break label44;
            }

            var9 = var1;
         }

         if (var2 == 0) {
            var9 = var9 < 3 ? 225 : 145;
         }
      }

      int var8 = var9;
      return a(gb.o(-15526620, var4, var6), Math.round(var8 * (var4 >>> 24) / 255.0F));
   }

   public static int e(_3.s var0, int var1, boolean var2) {
      int var3 = __$h.e;
      double var4 = var1 >= k.size() ? 0.4 : Math.clamp(k.get(var1).x / 1.52F, 0.0F, 1.0F);
      int var6 = gb.o(var0.primary, var0.secondary, var4);
      int var10000 = gb.o(var6, -1, var2 != false ? 0.22 : 0.38);
      byte var10001 = (byte)(var2 ? 1 : 0);
      if (var3 == 0) {
         var10001 = (byte)(var2 != false ? 88 : 215);
      }

      return a(var10000, Math.round(var10001 * var0.pulse * (var6 >>> 24) / 255.0F));
   }

   public static boolean C(_3.s var0) {
      int var1 = __$h.e;
      int var10000 = var0.primary;
      if (var1 == 0) {
         if (var0.primary >>> 24 <= 0) {
            if (var1 != 0) {
               return (var0.secondary != 0);
            }

            if (var0.secondary >>> 24 <= 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static void Z(com.larpclient.bh var0, _3.s var1, _3.b var2) {
      int var3 = __$h.e;
      List var4 = var1.points;
      if (var3 == 0) {
         if (var2 == _3.b.N) {
            var0.blend(((com.larpclient.h0.q)null).m);
            Iterator var9 = X.iterator();

            Vec3 var14;
            Object var16;
            com.larpclient.bh var10000;
            label67: {
               while (true) {
                  if (var9.hasNext()) {
                     _3.y var6 = (_3.y)var9.next();
                     u(var0, (Vec3)var4.get(var6.a), i(var1, var6.a));
                     var10000 = var0;
                     var14 = (Vec3)var4.get(var6.b);
                     if (var3 != 0) {
                        break;
                     }

                     u(var0, var14, i(var1, var6.b));
                     u(var0, (Vec3)var4.get(var6.c), i(var1, var6.c));
                     u(var0, (Vec3)var4.get(var6.d), i(var1, var6.d));
                     if (var3 == 0) {
                        continue;
                     }
                  }

                  for (_3.z var11 : l) {
                     label55: {
                        int var12 = e(var1, var11.a, false);
                        int var8 = e(var1, var11.b, false);
                        var10000 = var0;
                        var14 = (Vec3)var4.get(var11.a);
                        List var15 = var4;
                        _3.z var10003 = var11;
                        if (var3 == 0) {
                           var16 = var4.get(var11.b);
                           if (var3 != 0) {
                              break label67;
                           }

                           var0.ribbon(var14, (Vec3)var16, var11.width * var1.size, var12, var8);
                           if (!var11.ridge) {
                              break label55;
                           }

                           var10000 = var0;
                           var14 = (Vec3)var4.get(var11.a);
                           var15 = var4;
                           var10003 = var11;
                        }

                        u(var10000, var14, (Vec3)var15.get(var10003.b), var1.normal, var11.width * var1.size, var12, var8);
                     }

                     if (var3 != 0) {
                        break;
                     }
                  }

                  g(var0, (Vec3)var4.get(1), (Vec3)var4.get(0), (Vec3)var4.get(2), var1.normal, 0.045 * var1.size, e(var1, 1, false));
                  var10000 = var0;
                  var14 = (Vec3)var4.get(2);
                  break;
               }

               var14 = var14;
               var16 = var4.get(1);
            }

            g(var10000, var14, (Vec3)var16, (Vec3)var4.get(3), var1.normal, 0.036 * var1.size, e(var1, 2, false));
            return;
         }

         var0.blend(((com.larpclient.h0.q)null).q);
      }

      double var5 = (var2 == _3.b.o ? 0.047 : 0.008) * var1.size;
      int var7 = 0;

      while (var7 < k.size()) {
         Vec3 var10001 = (Vec3)var4.get(var7);
         Vec3 var10002 = (Vec3)var4.get((var7 + 1) % k.size());
         int var10004 = e(var1, var7, var2 == _3.b.o);
         int var10006 = var7;
         boolean var10007 = true;
         if (var3 == 0) {
            var10006 = (var7 + 1) % k.size();
            var10007 = var2 == _3.b.o;
         }

         var0.ribbon(var10001, var10002, var5, var10004, e(var1, var10006, var10007));
         var7++;
         if (var3 != 0) {
            break;
         }
      }
   }

   public static void r(sd var0, _3.s var1) {
      int var2 = __$h.e;
      _3.s var10000 = var1;
      if (var2 == 0) {
         if (!C(var1)) {
            return;
         }

         var0.blend(((com.larpclient.h0.q)null).q);
         var10000 = var1;
      }

      List var3 = var10000.points;
      int var4 = 0;

      while (var4 < k.size()) {
         var0.ribbon(
            (Vec3)var3.get(var4), (Vec3)var3.get((var4 + 1) % k.size()), 0.016 * var1.size, e(var1, var4, false), e(var1, (var4 + 1) % k.size(), false)
         );
         var4++;
         if (var2 != 0) {
            break;
         }
      }

      for (_3.z var5 : l) {
         if (var5.a == 2) {
            var0.ribbon((Vec3)var3.get(var5.a), (Vec3)var3.get(var5.b), 0.01 * var1.size, e(var1, var5.a, false), e(var1, var5.b, false));
         }

         if (var2 != 0) {
            break;
         }
      }
   }

   private static void u(com.larpclient.bh var0, Vec3 var1, Vec3 var2, Vec3 var3, double var4, int var6, int var7) {
      Vec3 var8 = var3.scale(var4 * 0.4);
      u(var0, var1.add(var8), gb.b(var6, 0.72));
      u(var0, var2.add(var8), gb.b(var7, 0.72));
      u(var0, var2.subtract(var8), gb.b(var7, 0.45));
      u(var0, var1.subtract(var8), gb.b(var6, 0.45));
   }

   private static void g(com.larpclient.bh var0, Vec3 var1, Vec3 var2, Vec3 var3, Vec3 var4, double var5, int var7) {
      Vec3 var8 = var3.subtract(var2).normalize().scale(var5);
      Vec3 var9 = var8.cross(var4).normalize().scale(var5);
      u(var0, var1.add(var8), var7);
      u(var0, var1.add(var9), gb.b(var7, 0.75));
      u(var0, var1.subtract(var8), gb.b(var7, 0.55));
      u(var0, var1.subtract(var9), var7);
   }

   private static _3.i T(_3.i var0, _3.i var1, float var2) {
      return new _3.i(var0.x + (var1.x - var0.x) * var2, var0.y + (var1.y - var0.y) * var2, var0.z + (var1.z - var0.z) * var2);
   }

   private static void u(com.larpclient.bh var0, Vec3 var1, int var2) {
      var0.vertex(var1.x, var1.y, var1.z, var2);
   }

   private static int a(int var0, int var1) {
      return var1 << 24 | var0 & 16777215;
   }

   private static float x(float var0) {
      return var0 * (float) (Math.PI / 180.0);
   }

   private _3() {
   }

   static {
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 < 12; var1++) {
         var0.add(new _3.y(2, 16 + var1, 17 + var1, 2));
         var0.add(new _3.y(16 + var1, L[var1], L[var1 + 1], 17 + var1));
      }

      var0.add(new _3.y(0, 1, 2, 28));
      var0.add(new _3.y(2, 3, 4, 16));
      X = List.copyOf(var0);
   }

   public enum b {
      o(),
      N(),
      z();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record d(
      float preY,
      float preZ,
      float anchorY,
      float anchorZ,
      float pitch,
      float openScale,
      float scale,
      float walkSpread,
      float amplitude,
      float hingeX,
      float hingeZ,
      float splay,
      float wingPitch,
      float frequency,
      float sweep
   ) {
   }

   public record i(float x, float y, float z) {
   }

   public record n(List<_3.i> points, float pulse) {
   }

   public static final class o {
      private boolean J;
      private boolean G;
      private float V;
      private float E;
      private float r;
      private float n;
      private float x;
      private float U;
      private float c;
      private float B;
      private float P;
      private Vec3 W;

      public void v(float var1, boolean var2, float var3, boolean var4, Vec3 var5) {
         this.W(var1, var2, var3, var4, false, var5);
      }

      public void W(float var1, boolean var2, float var3, boolean var4, boolean var5, Vec3 var6) {
         int var7;
         float var8;
         int var13;
         var13 = __$h.e;
         var8 = Math.clamp(var3, 0.0F, 1.0F);
         var7 = var13;
         var13 = (this.J ? 1 : 0);
         label97:
         if (var7 == 0) {
            if (this.J) {
               float var19;
               var13 = (var19 = var1 - this.V) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
               if (var7 != 0) {
                  break label97;
               }

               if (var13 >= 0) {
                  float var20;
                  var13 = (var20 = var1 - this.V - 10.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
                  if (var7 != 0) {
                     break label97;
                  }

                  label82:
                  if (var13 <= 0) {
                     label101: {
                        Vec3 var14 = this.W;
                        if (var7 == 0) {
                           if (this.W == null) {
                              break label101;
                           }

                           var14 = var6;
                        }

                        double var21;
                        var13 = (var21 = var14.distanceToSqr(this.W) - 64.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                        if (var7 != 0) {
                           break label97;
                        }

                        if (var13 > 0) {
                           break label82;
                        }
                     }

                     var13 = 0;
                     break label97;
                  }
               }
            }

            var13 = 1;
         }

         label102: {
            label103: {
               int var9 = var13;
               _3.o var15 = this;
               if (var7 == 0) {
                  this.G = (var9 != 0);
                  if (var9 == 0) {
                     break label103;
                  }

                  var15 = this;
               }

               var15.E = var2 != false ? 1.0F : 0.0F;
               _3.o var16 = this;
               float var10001 = var8;
               if (var7 == 0) {
                  this.r = var8;
                  var16 = this;
                  var10001 = var4 != false ? 1.0F : 0.0F;
               }

               var16.n = var10001;
               this.x = var5 != false ? 1.0F : 0.0F;
               this.U = 0.0F;
               if (var7 == 0) {
                  break label102;
               }
            }

            float var10 = Math.clamp((var1 - this.V) * 0.05F, 0.0F, 0.1F);
            float var11 = 1.0F - (float)Math.exp(-var10 / 0.13F);
            float var12 = 1.0F - (float)Math.exp(-var10 / 0.19F);
            byte var10002 = (byte)(var2 ? 1 : 0);
            if (var7 == 0) {
               var10002 = (byte)(var2 != false ? 1 : 0);
            }

            this.E = this.E + (var10002 - this.E) * var11;
            var10002 = (byte)(var4 ? 1 : 0);
            if (var7 == 0) {
               var10002 = (byte)(var4 != false ? 1 : 0);
            }

            this.n = this.n + (var10002 - this.n) * var11;
            var10002 = (byte)(var5 ? 1 : 0);
            if (var7 == 0) {
               var10002 = (byte)(var5 != false ? 1 : 0);
            }

            this.x = this.x + (var10002 - this.x) * var11;
            this.r = this.r + (var8 - this.r) * var12;
            this.U = var10 * 20.0F;
         }

         this.V = var1;
         this.W = var6;
         this.J = true;
      }

      public void F(float var1) {
         this.c = (float)((this.c + this.U * var1) % (Math.PI * 2));
      }

      public void j(boolean var1) {
         int var2 = __$h.e;
         float var3 = var1 ? 1.0F : 0.0F;
         _3.o var10000 = this;
         if (var2 == 0) {
            if (this.G) {
               this.B = var3;
               this.P = 0.0F;
               return;
            }

            var10000 = this;
         }

         float var4 = var10000.U * 0.05F;
         var10000 = this;
         float var10001 = this.B;
         float var10002 = var3 - this.B;
         float var10004 = -var4;
         float var10005 = var3;
         if (var2 == 0) {
            var10005 = var3 > this.B ? 0.08F : 0.5F;
         }

         var10002 *= 1.0F - (float)Math.exp(var10004 / var10005);
         if (var2 == 0) {
            label34: {
               this.B = var10001 + var10002;
               if (!var1) {
                  var10000 = this;
                  if (var2 != 0) {
                     break label34;
                  }

                  if (this.B < 0.001F) {
                     this.B = 0.0F;
                     this.P = 0.0F;
                     return;
                  }
               }

               var10000 = this;
            }

            var10001 = this.P;
            var10002 = this.U * (float) (Math.PI * 2.0 / 11.0);
         }

         var10000.P = (float)((var10001 + var10002) % (Math.PI * 2));
      }

      public float o() {
         return this.B;
      }

      public float Q() {
         return this.P;
      }

      public float O() {
         return this.E;
      }

      public float X() {
         return this.r;
      }

      public float A() {
         return this.n;
      }

      public float B() {
         return this.x;
      }

      public float l() {
         return this.c;
      }
   }

   public record s(List<Vec3> points, Vec3 normal, int primary, int secondary, float size, float pulse) {
   }

   public record y(int a, int b, int c, int d) {
   }

   public record z(int a, int b, float width, boolean ridge) {
   }
}
