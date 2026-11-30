package com.larpclient;

import com.larpclient.module.o8;
import com.larpclient.module.os;
import com.larpclient.module.wx;
import com.larpclient.module.x2;
import com.larpclient.module.x7;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class bk {
   public static bk.z F;
   public static bk.z i;
   public static Supplier<bk.z> b;
   private static bk.z u;
   public static RenderTarget V;
   static final int f = 6;
   private static  sw S;
   private static  sw[] g;
   private static RenderTarget Z;
   private static bk.j n;
   private static qu N;
   private static  sw e;
   private static  sw v;
   private static boolean o;
   private static boolean J;
   private static long Q;
   private static long h;
   public static int U;
   private static bk.z P;
   private static bk.z j;
   public static float t;
   public static float Y;
   private static qu H;
   private static boolean T;
   private static  List<float[]> r;
   private static int D;
   public static boolean O;
   private static  String[] a;
   private static  String[] c;

   public static bk.z O() {
      bk.z var1 = u;
      int var0 = gw.v;
      bk.z var10000 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return F;
         }

         var10000 = var1;
      }

      if (var0 != 0) {
         return var10000;
      } else {
         return var10000.ordinal() < F.ordinal() ? var1 : F;
      }
   }

   private static RenderTarget o() {
      int var0 = gw.v;
      RenderTarget var10000 = V;
      if (var0 == 0) {
         var10000 = V != null ? V : Minecraft.getInstance().gameRenderer.mainRenderTarget();
      }

      return var10000;
   }

   public static int w(bk.z var0) {
      int var1 = gw.v;
      bk.z var10000 = var0;
      if (var1 == 0) {
         if (var0 == bk.z.s) {
            return 0;
         }

         var10000 = var0;
      }

      int var2 = var10000.q * 2 + 1;
      int var3 = var0.ordinal();
      if (var1 == 0) {
         if (var3 >= bk.z.l.ordinal()) {
            var2 += bk.z.l.q * 2 + 1;
         }

         var3 = var0.ordinal();
      }

      if (var1 == 0) {
         if (var3 >= bk.z.N.ordinal()) {
            var2 += var0.q * 2 + 1;
         }

         var3 = var2;
      }

      return var3;
   }

   static int W(bk.z var0) {
      int var1 = gw.v;
      bk.z var10000 = var0;
      if (var1 == 0) {
         if (var0 == bk.z.s) {
            return 0;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.ordinal() >= bk.z.N.ordinal()) {
            return 3;
         }

         var10000 = var0;
      }

      return var10000 == bk.z.l ? 2 : 1;
   }

   static float P(float var0, int var1) {
      int var2;
      float var3;
      label32: {
         var2 = gw.v;
         int var10000 = var1;
         if (var2 == 0) {
            if (var1 < 1) {
               throw new IllegalArgumentException(a(-24608, -14736));
            }

            var3 = var0;
            if (var2 != 0) {
               break label32;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(Float.isFinite(var0)));
         }

         if (var10000 == 0) {
            throw new IllegalArgumentException(a(-24608, -14736));
         }

         var3 = var0;
      }

      if (var2 == 0) {
         if (var3 < 0.0F) {
            throw new IllegalArgumentException(a(-24608, -14736));
         }

         var3 = var0 / var1;
      }

      return var3;
   }

   public static bk.j K(bk.z var0, int var1, int var2, int var3) {
      int var4 = gw.v;
      if (var0 != bk.z.s) {
         int var10000 = var1;
         if (var4 == 0) {
            if (var1 <= 0) {
               return null;
            }

            var10000 = var2;
         }

         if (var4 == 0) {
            if (var10000 < 1) {
               return null;
            }

            var10000 = var3;
         }

         label88: {
            if (var4 == 0) {
               if (var10000 < 1) {
                  return null;
               }

               var10000 = var1;
               if (var4 != 0) {
                  break label88;
               }

               var10000 = Math.min(var1, 4);
            }

            switch (var10000) {
               case 1:
                  var10000 = 3;
                  break;
               case 2:
                  var10000 = 4;
                  break;
               default:
                  var10000 = 5;
            }
         }

         int var5 = var10000;

         float var6 = switch (Math.min(var1, 4)) {
            case 1 -> 1.0F;
            case 2 -> 1.25F;
            case 3 -> 1.5F;
            default -> 2.25F;
         };
         var10000 = var0.ordinal();
         if (var4 == 0) {
            switch (var10000) {
               case 1:
                  var10000 = 2;
                  break;
               case 2:
                  var10000 = 1;
                  break;
               default:
                  var10000 = 0;
            }
         }

         int var7 = var10000;
         if (var0 == bk.z.v) {
            var5--;
         }

         var5 = Math.min(var5, 6);

         label72: {
            int var10001;
            while (true) {
               label69:
               if (var5 > 1) {
                  var10000 = var2;
                  if (var4 != 0) {
                     break label72;
                  }

                  label66: {
                     if (var4 == 0) {
                        if (var2 >> var5 < 8) {
                           break label66;
                        }

                        var10000 = var3;
                        var10001 = var5;
                        if (var4 != 0) {
                           break;
                        }

                        var10000 = var3 >> var5;
                     }

                     if (var10000 >= 8) {
                        break label69;
                     }
                  }

                  var5--;
                  if (var4 == 0) {
                     continue;
                  }
               }

               var10000 = var7;
               var10001 = var5;
               break;
            }

            var10000 = Math.min(var10000, var10001);
         }

         var7 = var10000;
         return new bk.j(var5, var7, var6);
      } else {
         return null;
      }
   }

   public static void Q() {
      ma.I();
      T = false;
      r.clear();
      Y(2);
   }

   public static void Y(int var0) {
      D = Math.clamp(var0, 0, 4);
   }

   public static boolean W() {
      int var0 = gw.v;
      if (i != bk.z.s) {
         if (var0 != 0) {
            return com.larpclient.DecompiledValues.bool(D);
         }

         if (D > 0) {
            return true;
         }
      }

      return false;
   }

   public static void d() {
      int var0 = gw.v;
      int var10000 = D;
      if (var0 == 0) {
         if (D <= 0) {
            return;
         }

         var10000 = 1;
      }

      T = com.larpclient.DecompiledValues.bool(var10000);
   }

   public static void m(int var0, int var1, int var2, int var3) {
      V(var0, var1, var2, var3, 0.0F, 1.0F);
   }

   public static void V(float var0, float var1, float var2, float var3, float var4, float var5) {
      D(var0, var1, var2, var3, var4, var4, var4, var4, var5);
   }

   public static void D(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var10 = 0;
      int var9 = gw.v;
      int var10000 = D;
      if (var9 == 0) {
         if (D <= 0) {
            return;
         }

         var10000 = r.size();
      }

      label46: {
         if (var9 == 0) {
            if (var10000 >= 32) {
               return;
            }

            var10 = var2;
            if (var9 != 0) {
               break label46;
            }

            float var12;
            var10000 = (var12 = var2 - 0.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
         }

         if (var10000 <= 0) {
            return;
         }

         var10 = var3;
      }

      if (var9 == 0) {
         if (!(var10 > 0.0F)) {
            return;
         }

         var10 = var8;
      }

      float var13;
      var10000 = (var13 = var10 - 0.004F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
      if (var9 == 0) {
         if (var10000 <= 0) {
            return;
         }

         r.add(
            new float[]{var0, var1, var2, var3, Math.max(0.0F, var4), Math.max(0.0F, var5), Math.max(0.0F, var6), Math.max(0.0F, var7), Math.min(1.0F, var8)}
         );
      }
   }

   public static void n() {
      int var0 = gw.v;
      bo.x();
      if (var0 == 0) {
         ai.Y();
         gt.h();
         if (h4.d()) {
            if (var0 == 0 && (T || var0 == 0 && !r.isEmpty())) {
               H();
            }

            return;
         }

         u(Minecraft.getInstance().gameRenderer.mainRenderTarget());
      }
   }

   private static void u(RenderTarget var0) {
      int var1 = gw.v;
      if (T) {
         F(var0);
         if (var1 == 0) {
            return;
         }
      }

      for (float[] var3 : r) {
         W(var0, var3);
         if (var1 != 0) {
            break;
         }
      }
   }

   public static GpuTextureView y() {
      return H() ? Z.getColorTextureView() : null;
   }

   public static boolean b() {
      return T;
   }

   public static List<int[]> b$Listint() {
      ArrayList var6 = null;
      ArrayList var1 = new ArrayList(r.size());
      int var10000 = gw.v;
      Iterator var2 = r.iterator();
      int var0 = var10000;

      while (true) {
         if (var2.hasNext()) {
            float[] var3 = (float[])var2.next();
            int var4 = (int)Math.floor(var3[0]);
            int var5 = (int)Math.floor(var3[1]);
            var6 = var1;
            if (var0 != 0) {
               break;
            }

            var1.add(new int[]{var4, var5, (int)Math.ceil(var3[0] + var3[2]) - var4, (int)Math.ceil(var3[1] + var3[3]) - var5});
            if (var0 == 0) {
               continue;
            }
         }

         var6 = var1;
         break;
      }

      return var6;
   }

   public static void a() {
      int var10000 = gw.v;
      Q++;
      int var0 = var10000;
      u = b.get();
      k8.X(u);
      bk.z var1 = O();
      bk.z var2 = P;
      if (var0 == 0) {
         if (P != var1) {
            S.close();
            e.close();
            v.close();
            gw.C(a(-24585, 4514), a(-24588, -13042), var1);
            P = var1;
         }

         var2 = j;
      }

      if (var0 == 0) {
         if (var2 == i) {
            return;
         }

         var2 = i;
      }

      if (var0 == 0) {
         if (var2 == bk.z.s) {
            A();
         }

         gw.a(a(-24580, -23090), a(-24587, -8892), i);
         var2 = i;
      }

      j = var2;
   }

   private static void L() {
      int var0 = gw.v;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(J));
      if (var0 == 0) {
         if (J) {
            return;
         }

         var10000 = 7;
      }

      RenderPipeline[] var5 = new RenderPipeline[var10000];
      var5[0] = bg.y;
      var5[1] = bg.D;
      var5[2] = bg.Q;
      var5[3] = bg.s;
      var5[4] = bg.f;
      var5[5] = bg.Y;
      var5[6] = bg.V;

      label22: {
         for (RenderPipeline var4 : var5) {
            bg.V(var4);
            if (var0 != 0) {
               break label22;
            }

            if (var0 != 0) {
               break;
            }
         }

         J = true;
      }

      gw.C(a(-24597, 28966), a(-24598, 9646));
   }

   public static void D(RenderPipeline var0, RenderTarget var1, RenderTarget var2) {
      c(var0, var1, var2, 1.0F);
   }

   private static void c(RenderPipeline var0, RenderTarget var1, RenderTarget var2, float var3) {
      int var4;
      GpuBuffer var6;
      var4 = gw.v;
      boolean var5 = var0 != bg.Q;
      var6 = null;
      label78:
      if (var5) {
         label76: {
            qu var10000 = H;
            if (var4 == 0) {
               if (H != null) {
                  break label76;
               }

               var10000 = new qu(() -> a(-24590, -27865), 128, 16);
            }

            H = var10000;
         }

         MemoryStack var7 = MemoryStack.stackPush();

         try {
            ByteBuffer var8 = var7.malloc(16);
            int var9 = Math.max(1, W(O()));
            var8.putFloat(t / var9).putFloat(var3).putFloat(P(var3, var2.width)).putFloat(P(var3, var2.height)).flip();
            var6 = H.k(var8);
            if (var4 != 0) {
               break label78;
            }
         } catch (Throwable var13) {
            if (var4 == 0 && var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var11) {
                  var13.addSuppressed(var11);
               }
            }

            throw var13;
         }

         if (var7 != null) {
            var7.close();
         }
      }

      RenderPass var14 = RenderSystem.getDevice()
         .createCommandEncoder()
         .createRenderPass(() -> "Larp post " + var0.getLocation(), var2.getColorTextureView(), Optional.empty());
      if (var4 == 0) {
         try {
            k_.x(var14, var0);
            if (var6 != null) {
               var14.setUniform(a(-24601, 15921), var6.slice());
            }

            k_.Q(var14, a(-24586, 25666), var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var14.draw(3, 1, 0, 0);
            if (var4 != 0) {
               return;
            }

            q2.U(a(-24607, 6947), 1L);
         } catch (Throwable var12) {
            if (var4 == 0 && var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var10) {
                  var12.addSuppressed(var10);
               }
            }

            throw var12;
         }
      }

      if (var14 != null) {
         var14.close();
      }
   }

   public static void k(RenderTarget var0) {
      L();
      D(bg.Q, Minecraft.getInstance().gameRenderer.mainRenderTarget(), var0);
   }

   private static void d(RenderTarget var0, sw var1, bk.z var2) {
      l(var0, var1, var2, 1.0F);
   }

   private static void l(RenderTarget var0, sw var1, bk.z var2, float var3) {
      Z(var0, var1, var2, var3, 0);
   }

   private static void Z(RenderTarget var0, sw var1, bk.z var2, float var3, int var4) {
      int var10000 = gw.v;
      c(bg.y, var0, var1.q, var3);
      int var5 = var10000;
      c(bg.D, var1.q, var1.l, var3);
      int var6 = 1;

      while (var6 < var2.q + var4) {
         c(bg.y, var1.l, var1.q, var3);
         c(bg.D, var1.q, var1.l, var3);
         var6++;
         if (var5 != 0) {
            break;
         }
      }
   }

   public static RenderTarget M() {
      bk.z var0 = O();
      if (!o && var0 != bk.z.s) {
         try {
            L();
            RenderTarget var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            S.O(var1.width, var1.height, var0.I, true);
            S.n.copyDepthFrom(var1);
            RenderSystem.getDevice().createCommandEncoder().clearColorTexture(S.n.getColorTexture(), new Vector4f());
            return S.n;
         } catch (RuntimeException var2) {
            e(a(-24585, 4514), var2);
            return null;
         }
      } else {
         return null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void r() {
      int var15 = 0;
      int var10000 = gw.v;
      bk.z var1 = O();
      int var0 = var10000;
      if (!o && var1 != bk.z.s && S.n != null) {
         long var2 = q2.W();
         boolean var8 = false /* VF: Semaphore variable */;

         label77: {
            short var10001;
            try {
               var8 = true;
               l(S.n, S, var1, Y);
               RenderTarget var4 = o();
               D(bg.s, S.l, var4);
               bk.z var16 = var1;
               if (var0 == 0) {
                  if (var1.ordinal() >= bk.z.l.ordinal()) {
                     e.O(var4.width, var4.height, Math.max(4, var1.I * 2), false);
                     l(S.l, e, bk.z.l, Y);
                     D(bg.s, e.l, var4);
                  }

                  var16 = var1;
               }

               if (var16.ordinal() >= bk.z.N.ordinal()) {
                  v.O(var4.width, var4.height, Math.max(8, var1.I * 4), false);
                  l(e.l, v, var1, Y);
                  D(bg.s, v.l, var4);
                  var8 = false;
               } else {
                  var8 = false;
               }
               break label77;
            } catch (RuntimeException var9) {
               e(a(-24585, 4514), var9);
               var15 = -24585;
               var10001 = 4514;
               var8 = false;
            } finally {
               if (var8) {
                  q2.h(a(-24585, 4514), var2);
               }
            }

            q2.h(a(var15, var10001), var2);
            return;
         }

         q2.h(a(-24593, -25376), var2);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean H() {
      com.larpclient.bk.j var13 = null;
      Object var27 = null;
      int var0 = gw.v;
      short var10000 = o;
      if (var0 == 0) {
         if (!o && i != bk.z.s) {
            long var22 = h;
            if (var0 == 0) {
               if (h == Q) {
                  return true;
               }

               var22 = q2.W();
            }

            long var1 = var22;
            boolean var10 = false /* VF: Semaphore variable */;

            int var15;
            short var31;
            label178: {
               boolean var4;
               label199: {
                  int var32;
                  try {
                     RenderTarget var3;
                     label191: {
                        var10 = true;
                        L();
                        var3 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
                        var13 = K(i, D, var3.width, var3.height);
                        bk.j var24 = var13;
                        if (var0 == 0) {
                           if (var13 == null) {
                              var15 = 0;
                              var10000 = -24594;
                              var31 = -17325;
                              var10 = false;
                              break label178;
                           }

                           var24 = var13;
                        }

                        int var25 = (com.larpclient.DecompiledValues.integer(var24.equals(n)));
                        if (var0 == 0) {
                           if (var25 != 0) {
                              break label191;
                           }

                           var25 = 0;
                        }

                        var15 = var25;

                        while (true) {
                           if (var15 < g.length) {
                              label147: {
                                 label146: {
                                    var25 = var15;
                                    if (var0 == 0) {
                                       if (var15 < var13.output()) {
                                          break label146;
                                       }

                                       var25 = var15;
                                    }

                                    if (var25 <= var13.depth()) {
                                       break label147;
                                    }
                                 }

                                 g[var15].close();
                              }

                              var15++;
                              if (var0 == 0) {
                                 continue;
                              }
                           }

                           gw.a(
                              a(-24580, -23090),
                              a(-24599, -1645),
                              var13.depth(),
                              1 << var13.output(),
                              var13.offset(),
                              var13.passes(),
                              String.format(Locale.ROOT, a(-24606, 15683), var13.readsPerPixel())
                           );
                           n = var13;
                           break;
                        }
                     }

                     Object var14 = var3;
                     var32 = 1;

                     label192: {
                        while (var32 <= var13.depth()) {
                           g[var32].q(var3.width, var3.height, 1 << var32, sw.h.Q);
                           c(bg.f, (RenderTarget)var14, g[var32].q, var13.offset());
                           var27 = g[var32].q;
                           if (var0 != 0) {
                              break label192;
                           }

                           var14 = g[var32].q;
                           var32++;
                           if (var0 != 0) {
                              break;
                           }
                        }

                        var32 = var13.depth() - 1;

                        while (true) {
                           if (var32 >= var13.output()) {
                              g[var32].q(var3.width, var3.height, 1 << var32, sw.h.Q);
                              c(bg.Y, (RenderTarget)var14, g[var32].q, var13.offset());
                              if (var0 != 0) {
                                 var10 = false;
                                 return com.larpclient.DecompiledValues.bool(var32);
                              }

                              var14 = g[var32].q;
                              var32--;
                              if (var0 == 0) {
                                 continue;
                              }
                           }

                           var27 = var14;
                           break;
                        }
                     }

                     Z = (RenderTarget)var27;
                     var10000 = -24580;
                     h = Q;
                     var31 = -23090;
                     var32 = 1;
                     var10 = false;
                  } catch (RuntimeException var11) {
                     e(a(-24580, -23090), var11);
                     var10000 = -24580;
                     var4 = false;
                     var31 = -23090;
                     var10 = false;
                     break label199;
                  } finally {
                     if (var10) {
                        q2.h(a(-24580, -23090), var1);
                     }
                  }

                  q2.h(a(var10000, var31), var1);
                  return com.larpclient.DecompiledValues.bool(var32);
               }

               q2.h(a(var10000, var31), var1);
               return var4;
            }

            q2.h(a(var10000, var31), var1);
            return com.larpclient.DecompiledValues.bool(var15);
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   private static void F(RenderTarget var0) {
      if (H()) {
         try {
            D(bg.Q, Z, var0);
         } catch (RuntimeException var2) {
            e(a(-24580, -23090), var2);
         }
      }
   }

   static float[] c(float var0, float var1, float var2, float var3, float var4, int var5) {
      return new float[]{var0 * var4, var5 - (var1 + var3) * var4, (var0 + var2) * var4, var5 - var1 * var4};
   }

   private static void W(RenderTarget var0, float[] var1) {
      int var2 = gw.v;
      if (H()) {
         Minecraft var3 = Minecraft.getInstance();
         float var4 = var3.getWindow().getGuiScale();
         float[] var5 = c(var1[0], var1[1], var1[2], var1[3], var4, var0.height);
         int var6 = Math.max(0, (int)Math.floor(var5[0]));
         int var7 = Math.max(0, (int)Math.floor(var5[1]));
         int var8 = Math.min(var0.width, (int)Math.ceil(var5[2]));
         int var9 = Math.min(var0.height, (int)Math.ceil(var5[3]));
         int var10000 = var8;
         if (var2 == 0) {
            if (var8 <= var6) {
               return;
            }

            var10000 = var9;
         }

         if (var10000 > var7) {
            try {
               label76: {
                  qu var20 = N;
                  if (var2 == 0) {
                     if (N != null) {
                        break label76;
                     }

                     var20 = new qu(() -> a(-24600, 17410), 128, 48);
                  }

                  N = var20;
               }

               MemoryStack var11 = MemoryStack.stackPush();

               GpuBuffer var10;
               label69: {
                  try {
                     ByteBuffer var12 = var11.malloc(48);
                     var12.putFloat(var5[0])
                        .putFloat(var5[1])
                        .putFloat(var5[2])
                        .putFloat(var5[3])
                        .putFloat(var1[5] * var4)
                        .putFloat(var1[6] * var4)
                        .putFloat(var1[4] * var4)
                        .putFloat(var1[7] * var4)
                        .putFloat(var1[8])
                        .putFloat(0.0F)
                        .putFloat(0.0F)
                        .putFloat(0.0F)
                        .flip();
                     var10 = N.k(var12);
                     if (var2 != 0) {
                        break label69;
                     }
                  } catch (Throwable var17) {
                     if (var2 == 0 && var11 != null) {
                        try {
                           var11.close();
                        } catch (Throwable var15) {
                           var17.addSuppressed(var15);
                        }
                     }

                     throw var17;
                  }

                  if (var11 != null) {
                     var11.close();
                  }
               }

               RenderPass var19 = RenderSystem.getDevice()
                  .createCommandEncoder()
                  .createRenderPass(() -> a(-24592, 23210), var0.getColorTextureView(), Optional.empty());

               try {
                  k_.x(var19, bg.V);
                  var19.setUniform(a(-24603, 17309), var10.slice());
                  k_.Q(var19, a(-24589, -14622), Z.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var19.enableScissor(var6, var7, var8 - var6, var9 - var7);
                  var19.draw(3, 1, 0, 0);
                  q2.U(a(-24596, 21986), 1L);
                  if (var2 != 0) {
                     return;
                  }
               } catch (Throwable var16) {
                  if (var2 == 0 && var19 != null) {
                     try {
                        var19.close();
                     } catch (Throwable var14) {
                        var16.addSuppressed(var14);
                     }
                  }

                  throw var16;
               }

               if (var19 != null) {
                  var19.close();
               }
            } catch (RuntimeException var18) {
               e(a(-24580, -23090), var18);
            }
         }
      }
   }

   private static void A() {
      RuntimeException var1 = null;
      sw[] var2 = g;
      int var0 = gw.v;
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            sw var5 = var2[var4];
            int var10000 = var0;

            try {
               if (var10000 != 0) {
                  break;
               }

               var5.close();
            } catch (RuntimeException var7) {
               label52: {
                  RuntimeException var8 = var1;
                  if (var0 == 0) {
                     if (var1 == null) {
                        var1 = var7;
                        if (var0 == 0) {
                           break label52;
                        }
                     }

                     var8 = var1;
                  }

                  var8.addSuppressed(var7);
               }
            }

            var4++;
            if (var0 == 0) {
               continue;
            }
         }

         Z = null;
         n = null;
         break;
      }

      RuntimeException var9 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return;
         }

         var9 = var1;
      }

      throw var9;
   }

   private static void e(String var0, RuntimeException var1) {
      o = true;
      gw.F(var0, a(-24602, 5825), var1);
      V();
   }

   public static void V() {
      int var10000 = gw.v;
      S.close();
      e.close();
      int var0 = var10000;
      v.close();
      A();
      o8.a();
      x7.I();
      h5.o();
      hc.R();
      wx var1 = wx.l();
      if (var0 == 0) {
         if (var1 != null) {
            var1.d();
         }

         bd.t();
         k1.w();
      }

      qu var2 = H;
      if (var0 == 0) {
         if (H != null) {
            H.close();
            H = null;
         }

         var2 = N;
      }

      label26: {
         if (var0 == 0) {
            if (var2 == null) {
               break label26;
            }

            var2 = N;
         }

         var2.close();
         N = null;
      }

      J = false;
      h = -1L;
   }

   public static void I() {
      U++;
      h4.X();
      l.v();
      r2.z(a(-24604, 29875), a2::p);
      r2.z(a(-24605, -24445), mc::g);
      bo.Q();
      int var10000 = gw.v;
      ai.D();
      gt.R();
      int var0 = var10000;
      aq.d();
      os.C();
      x2 var1 = x2.S();
      if (var0 == 0) {
         if (var1 != null) {
            var1.Q();
         }

         V();
         o = false;
         gw.C(a(-24591, 7648), a(-24595, -29674));
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record j(int depth, int output, float offset) {
      public int passes() {
         return this.depth + this.depth - this.output;
      }

      public double readsPerPixel() {
         double var2 = 0.0;
         int var4 = 1;
         int var1 = gw.v;

         double var10000;
         while (true) {
            if (var4 <= this.depth) {
               var10000 = var2;
               if (var1 != 0) {
                  break;
               }

               var2 += 5.0 / Math.pow(4.0, var4);
               var4++;
               if (var1 == 0) {
                  continue;
               }
            }

            var4 = this.output;

            while (var4 < this.depth) {
               if (var1 != 0) {
                  return var2;
               }

               var2 += 8.0 / Math.pow(4.0, var4);
               var4++;
               if (var1 != 0) {
                  break;
               }
            }

            var10000 = var2;
            break;
         }

         return var10000;
      }
   }

   public enum z {
      s(0, 0),
      v(4, 1),
      l(2, 1),
      N(2, 2),
      d(1, 2);

      final int I;
      final int q;

      z(int var3, int var4) {
         this.I = var3;
         this.q = var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   
      z() { this(0, 0); }
}
}
