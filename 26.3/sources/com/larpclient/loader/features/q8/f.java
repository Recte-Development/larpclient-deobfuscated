package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.q2;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;

public enum f {
      W(com.larpclient.loader.u0.f.F),
      a(com.larpclient.loader.u0.f.m),
      v(com.larpclient.loader.u0.f.l),
      t(com.larpclient.loader.u0.f.S),
      P(com.larpclient.loader.u0.f.i),
      G(com.larpclient.loader.u0.f.Y),
      l(com.larpclient.loader.u0.f.p),
      F(com.larpclient.loader.u0.f.g),
      U(com.larpclient.loader.u0.f.v),
      k(com.larpclient.loader.u0.f.w),
      D(com.larpclient.loader.u0.f.u),
      J(com.larpclient.loader.u0.f.M),
      Y(com.larpclient.loader.u0.f.a),
      m(com.larpclient.loader.u0.f.A),
      i(com.larpclient.loader.u0.f.j),
      n(com.larpclient.loader.u0.f.E),
      L(com.larpclient.loader.u0.f.N),
      R(com.larpclient.loader.u0.f.X),
      V(com.larpclient.loader.u0.f.H),
      r(com.larpclient.loader.u0.f.T),
      A(com.larpclient.loader.u0.f.t),
      z(com.larpclient.loader.u0.f.b);

   private static Map<String, jd.h> f;
   public final com.larpclient.loader.u0.f M;
   public final String q;
   public final String y;
   private jd.h S;
   private boolean H;
   private RenderType s;
   private long g = -1L;
   private static  String[] b;
   private static  String[] c;

   f(com.larpclient.loader.u0.f var3) {
      if (var3.ordinal() != this.ordinal()) {
         throw new IllegalStateException("Hat models out of order: " + var3);
      }

      this.M = var3;
      this.q = var3.d;
      this.y = var3.Z;
   }

   public static f Y(com.larpclient.loader.u0.f var0) {
      return values()[var0.ordinal()];
   }

   public jd.h b() {
      int var1 = __$h.e;
      f var10000 = this;
      if (var1 == 0) {
         label65:
         if (this.S == null) {
            Object var9 = this;
            if (var1 == 0) {
               if (this.H) {
                  break label65;
               }

               var9 = f.get(this.M.Q);
            }

            jd.h var2 = (jd.h)var9;
            if (var1 == 0) {
               if (var2 == null) {
                  try {
                     InputStream var3 = f.class.getResourceAsStream("/assets/larp-client/models/hats/" + this.M.Q + ".bin");
                     if (var1 == 0) {
                        try {
                           if (var3 == null) {
                              throw new IOException("missing resource " + this.M.Q + ".bin");
                           }

                           this.S = jd.O(var3.readAllBytes(), false);
                           f.put(this.M.Q, this.S);
                           if (var1 != 0) {
                              return this.S;
                           }

                           gw.C(
                              "ChinaHat",
                              "{} mesh loaded; {} triangles, {} vertices, {} blocks above the head",
                              new Object[]{this.y, this.S.triangles(), this.S.vertices(), String.format(Locale.ROOT, "%.3f", this.S.rise())}
                           );
                        } catch (Throwable var7) {
                           if (var1 == 0 && var3 != null) {
                              try {
                                 var3.close();
                              } catch (Throwable var6) {
                                 var7.addSuppressed(var6);
                              }
                           }

                           throw var7;
                        }
                     }

                     if (var3 != null) {
                        var3.close();
                     }
                  } catch (IOException | RuntimeException var8) {
                     this.H = true;
                     gw.F("ChinaHat", this.y + " mesh unavailable; hidden until restart", var8);
                  }

                  return this.S;
               }

               gw.a("ChinaHat", "{} shares the {} mesh", new Object[]{this.y, this.M.Q});
            }

            return this.S = var2;
         }

         var10000 = this;
      }

      return var10000.S;
   }

   public double I(double var1) {
      int var10000 = __$h.e;
      jd.h var4 = this.b();
      int var3 = var10000;
      jd.h var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return 0.0;
         }

         var5 = var4;
      }

      return var5.rise() * var1;
   }

   public RenderType J() {
      int var1 = __$h.e;
      f var10000 = this;
      if (var1 == 0) {
         if (this.s == null) {
            this.s = RenderType.create(
               "larp_china_hat_" + this.q,
               RenderSetup.builder(jd.N())
                  .withTexture("Sampler0", Identifier.fromNamespaceAndPath("larp-client", "models/hats/" + this.q + ".png"))
                  .createRenderSetup()
            );
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.g != com.larpclient.bk.U) {
            com.larpclient.bg.V(jd.N());
            this.g = com.larpclient.bk.U;
         }

         var10000 = this;
      }

      return var10000.s;
   }

   public void O(VertexConsumer var1, Matrix4f var2, jd.h var3, double var4) {
      int var10000 = __$h.e;
      float var7 = (float)var4;
      float[] var8 = var3.points();
      int var6 = var10000;
      float[] var9 = var3.uvs();
      int[] var10 = var3.colors();
      int[] var11 = var3.indices();
      int var12 = var11.length;
      int var13 = 0;

      while (true) {
         if (var13 < var12) {
            int var14 = var11[var13];
            if (var6 != 0) {
               break;
            }

            var1.addVertex(var2, var8[var14 * 3] * var7, -0.5F - var8[var14 * 3 + 1] * var7, var8[var14 * 3 + 2] * var7)
               .setUv(var9[var14 * 2], var9[var14 * 2 + 1])
               .setColor(var10[var14]);
            var13++;
            if (var6 == 0) {
               continue;
            }
         }

         q2.U("China Hat model triangles", var3.triangles());
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   

   private static String a(int var0, int var1) { return ""; }

      f() { this(null); }
}
