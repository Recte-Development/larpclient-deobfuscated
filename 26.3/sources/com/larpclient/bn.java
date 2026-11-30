package com.larpclient;

import com.larpclient.module.xb;
import com.larpclient.module.xf;
import com.larpclient.module.xp;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.StartMain;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.FogType;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class bn {
   private static  Identifier S;
   private static  RenderPipeline z;
   private static  RenderPipeline C;
   static final int n = 128;
   private static  Matrix4f A;
   private static boolean P;
   private static boolean T;
   private static boolean W;
   private static boolean Q;
   private static boolean B;
   private static  GpuBuffer[] H;
   private static GpuTexture y;
   private static GpuTextureView i;
   private static boolean s;
   private static int m;
   private static String f;
   private static String N;
   private static  String[] a;
   private static  String[] b;

   private static RenderPipeline o(String var0, int var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.fromNamespaceAndPath("larp-client", var0))
         .withVertexShader(Identifier.fromNamespaceAndPath("larp-client", "post/fullscreen"))
         .withFragmentShader(Identifier.fromNamespaceAndPath("larp-client", "post/distance_fog"))
         .withBindGroupLayout(
            BindGroupLayout.builder()
               .withUniform("Depth", k_.D)
               .withUniform("OpaqueDepth", k_.D)
               .withUniform("DistanceFog", UniformType.UNIFORM_BUFFER)
               .build()
         )
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withColorTargetState(new ColorTargetState(Optional.of(BlendFunction.TRANSLUCENT), ColorTargetState.DEFAULT.format(), var1))
         .withCull(false)
         .build();
   }

   public static void d() {
      LevelRenderEvents.START_MAIN.register((StartMain)var0 -> s = false);
      LevelRenderEvents.BEFORE_TRANSLUCENT_TERRAIN.addPhaseOrdering(S, Event.DEFAULT_PHASE);
      LevelRenderEvents.BEFORE_TRANSLUCENT_TERRAIN.register(S, bn::c);
      LevelRenderEvents.END_MAIN.addPhaseOrdering(S, Event.DEFAULT_PHASE);
      LevelRenderEvents.END_MAIN.register(S, bn::z);
   }

   public static void Y(Matrix4f var0) {
      A.set(var0);
      P = true;
   }

   public static boolean j(Matrix4f var0) {
      int var1 = gw.v;
      boolean var10000 = P;
      if (var1 == 0) {
         if (P) {
            var0.set(A);
         }

         var10000 = P;
      }

      return var10000;
   }

   private static void c(LevelRenderContext var0) {
      int var1 = gw.v;
      boolean var10000 = false;
      if (var1 == 0) {
         s = false;
         if (B) {
            return;
         }

         var10000 = h4.T();
      }

      if (var1 == 0) {
         if (var10000) {
            return;
         }

         var10000 = m(var0, bn.z.T);
      }

      s = var10000;
   }

   private static void z(LevelRenderContext var0) {
      int var1 = gw.v;
      bn.z var2 = s && i != null ? bn.z.a : bn.z.j;
      s = false;
      if (m(var0, var2)) {
         String var10000;
         if (var2 == bn.z.a) {
            var10000 = "before translucent terrain, then translucent surfaces by their own depth";
         } else {
            label37: {
               boolean var4 = h4.T();
               if (var1 == 0) {
                  if (var4) {
                     var10000 = "Stream Proof Hide Everything";
                     break label37;
                  }

                  var4 = B;
               }

               var10000 = var4 ? "opaque depth copy failed" : "no draw before translucent terrain";
            }

            var10000 = "once from the final depth (" + var10000 + ")";
         }

         String var3 = var10000;
         if (var1 == 0) {
            if (var3.equals(N)) {
               return;
            }

            N = var3;
         }

         gw.C("Fog", "Composed {}", var3);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean m(LevelRenderContext var0, bn.z var1) {
      com.mojang.blaze3d.pipeline.RenderTarget var42 = null;
      org.joml.Vector4f var68 = null;
      Matrix4f var43 = null;
      int var57 = 0;
      int var60 = 0;
      RenderPass var63 = null;
      int var64 = 0;
      String var70 = null;
      int var10000 = gw.v;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      xb var4 = xb.g();
      if (var2 == 0) {
         label460:
         if (var3.level != null) {
            xb var51 = var4;
            if (var2 == 0) {
               if (var4 == null) {
                  break label460;
               }

               var51 = var4;
            }

            int var52 = (com.larpclient.DecompiledValues.integer(var51.w()));
            if (var2 != 0) {
               return com.larpclient.DecompiledValues.bool(var52);
            }

            if (com.larpclient.DecompiledValues.bool(var52)) {
               CameraRenderState var5 = var0.levelState().cameraRenderState;
               if (var2 == 0) {
                  label446:
                  if (var5 != null) {
                     CameraRenderState var53 = var5;
                     if (var2 == 0) {
                        if (var5.pos == null) {
                           break label446;
                        }

                        var53 = var5;
                     }

                     if (var2 == 0) {
                        if (var53.viewRotationMatrix == null) {
                           break label446;
                        }

                        var53 = var5;
                     }

                     if (var2 == 0) {
                        if (var53.projectionMatrix == null) {
                           break label446;
                        }

                        var53 = var5;
                     }

                     var52 = (com.larpclient.DecompiledValues.integer(L(var53.fogType)));
                     if (var2 == 0) {
                        if ((var52 == 0)) {
                           t("camera in " + var5.fogType + " fog");
                           return false;
                        }

                        var52 = (com.larpclient.DecompiledValues.integer(q()));
                     }

                     if (var2 == 0) {
                        if ((var52 == 0)) {
                           float var6 = var4.v(var3.getDeltaTracker().getGameTimeDeltaPartialTick(false));
                           if (var2 == 0) {
                              if (!(var6 <= 0.001F)) {
                                 label418: {
                                    String var55 = f;
                                    if (var2 == 0) {
                                       if (f == null) {
                                          break label418;
                                       }

                                       var55 = "Fog";
                                    }

                                    gw.a(var55, "Resumed after {}", f);
                                    f = null;
                                 }

                                 var52 = m;
                                 if (var2 == 0) {
                                    if (m != bk.U) {
                                       q$V();
                                       B = false;
                                       T = false;
                                       m = bk.U;
                                    }

                                    var52 = (com.larpclient.DecompiledValues.integer(T));
                                 }

                                 if (var2 == 0) {
                                    if (var52 == 0) {
                                       long var7 = q2.W();
                                       String var9 = "resources";
                                       boolean var34 = false /* VF: Semaphore variable */;

                                       boolean var12;
                                       int var66;
                                       label406: {
                                          boolean var46;
                                          label405: {
                                             boolean var11;
                                             try {
                                                var34 = true;
                                                GpuBuffer[] var58 = H;
                                                var66 = 0;
                                                if (var2 == 0) {
                                                   if (H[0] == null) {
                                                      bg.V(z);
                                                      bg.V(C);
                                                      gw.C("Fog", "Fog shader loaded; composed before translucent terrain and over translucent surfaces");
                                                   }

                                                   var58 = H;
                                                   var66 = var1.P;
                                                }

                                                GpuBuffer var10;
                                                label347: {
                                                   var10 = var58[var66];
                                                   GpuBuffer var59 = var10;
                                                   if (var2 == 0) {
                                                      if (var10 != null) {
                                                         break label347;
                                                      }

                                                      var59 = H[var1.P] = RenderSystem.getDevice().createBuffer(() -> "Larp distance fog parameters", 136, 128L);
                                                   }

                                                   var10 = var59;
                                                }

                                                var42 = var3.gameRenderer.mainRenderTarget();
                                                label357:
                                                if (var2 == 0) {
                                                   if (var1 == bn.z.T) {
                                                      var9 = "opaque depth copy";
                                                      if (var2 != 0) {
                                                         break label357;
                                                      }

                                                      if (!g(var42)) {
                                                         var12 = false;
                                                         var60 = -3432;
                                                         var66 = -5598;
                                                         var34 = false;
                                                         break label406;
                                                      }
                                                   }

                                                   var9 = "parameters";
                                                }

                                                label473: {
                                                   boolean var61 = P;
                                                   if (var2 == 0) {
                                                      if (P) {
                                                         break label473;
                                                      }

                                                      var61 = Q;
                                                   }

                                                   if (var2 == 0) {
                                                      if (var61) {
                                                         break label473;
                                                      }

                                                      var61 = true;
                                                   }

                                                   Q = var61;
                                                   gw.b("Fog", "World projection was not captured; using the unbobbed camera projection");
                                                }

                                                float var15;
                                                float var16;
                                                float var18;
                                                label375: {
                                                   var43 = new Matrix4f(P ? A : var5.projectionMatrix).mul(var5.viewRotationMatrix).invert();
                                                   LevelRenderState var13 = var0.levelState();
                                                   float var14 = var13.skyRenderState.sunAngle;
                                                   var15 = -((float)Math.sin(var14));
                                                   var16 = (float)Math.cos(var14);
                                                   float var17 = Math.clamp(var13.weatherRenderState.intensity, 0.0F, 1.0F);
                                                   var18 = o(-0.08F, 0.14F, var16) * (1.0F - var17 * 0.85F);
                                                   CameraRenderState var67 = var5;
                                                   if (var2 == 0) {
                                                      if (var5.fogData == null) {
                                                         var68 = null;
                                                         break label375;
                                                      }

                                                      var67 = var5;
                                                   }

                                                   var68 = var67.fogData.color;
                                                }

                                                float[] var19 = j(var4, var68);
                                                float var20 = var3.level.getSeaLevel();
                                                float var21 = (float)Math.sin(Math.toRadians(var4.j.getValue()));
                                                MemoryStack var22 = MemoryStack.stackPush();

                                                label474: {
                                                   try {
                                                      ByteBuffer var23 = var22.malloc(128);
                                                      var43.get(var23);
                                                      var23.position(64);
                                                      ByteBuffer var62 = var23;
                                                      float var69 = (float)var5.pos.y - var20;
                                                      if (var2 == 0) {
                                                         var62 = var23.putFloat(var69).putFloat(1.0F / var4.F.getValue().floatValue());
                                                         var69 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne() ? 1.0F : 0.0F;
                                                      }

                                                      var62.putFloat(var69).putFloat(var1.o);
                                                      var23.putFloat(var4.o.getValue().floatValue()).putFloat(var4.f()).putFloat(1.0F * var6).putFloat(var21);
                                                      var23.putFloat(var19[0]).putFloat(var19[1]).putFloat(var19[2]).putFloat(var4.n.getValue().floatValue());
                                                      var23.putFloat(var15).putFloat(var16).putFloat(0.0F).putFloat(var18);
                                                      var23.flip();
                                                      if (var2 != 0) {
                                                         break label474;
                                                      }

                                                      RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var10.slice(), var23);
                                                   } catch (Throwable var38) {
                                                      if (var2 == 0 && var22 != null) {
                                                         try {
                                                            var22.close();
                                                         } catch (Throwable var37) {
                                                            var38.addSuppressed(var37);
                                                         }
                                                      }

                                                      throw var38;
                                                   }

                                                   if (var22 != null) {
                                                      var22.close();
                                                   }

                                                   var9 = "compose " + var1.U;
                                                }

                                                RenderTarget var44 = h4.C(var42);
                                                RenderPass var45 = RenderSystem.getDevice()
                                                   .createCommandEncoder()
                                                   .createRenderPass(() -> "Larp distance fog", var44.getColorTextureView(), Optional.empty());

                                                label476: {
                                                   try {
                                                      GpuSampler var24;
                                                      GpuTextureView var72;
                                                      label394: {
                                                         k_.x(var45, var44 == var42 ? z : C);
                                                         var45.setUniform("DistanceFog", var10.slice());
                                                         var24 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
                                                         var63 = var45;
                                                         var70 = "Depth";
                                                         RenderTarget var10002 = var42;
                                                         if (var2 == 0) {
                                                            k_.Q(var45, var70, var42.getDepthTextureView(), var24);
                                                            var63 = var45;
                                                            var70 = "OpaqueDepth";
                                                            if (var1 == bn.z.a) {
                                                               var72 = i;
                                                               break label394;
                                                            }

                                                            var10002 = var42;
                                                         }

                                                         var72 = var10002.getDepthTextureView();
                                                      }

                                                      k_.Q(var63, var70, var72, var24);
                                                      if (var2 != 0) {
                                                         break label476;
                                                      }

                                                      var45.draw(3, 1, 0, 0);
                                                   } catch (Throwable var39) {
                                                      if (var2 == 0 && var45 != null) {
                                                         try {
                                                            var45.close();
                                                         } catch (Throwable var36) {
                                                            var39.addSuppressed(var36);
                                                         }
                                                      }

                                                      throw var39;
                                                   }

                                                   if (var45 != null) {
                                                      var45.close();
                                                   }

                                                   a2.U();
                                                   q2.U("Distance fog passes", 1L);
                                                }

                                                var46 = true;
                                                var64 = -3421;
                                                var66 = (short)-19431;
                                                var34 = false;
                                                break label405;
                                             } catch (RuntimeException var40) {
                                                T = true;

                                                try {
                                                   q$V();
                                                } catch (RuntimeException var35) {
                                                   var40.addSuppressed(var35);
                                                }

                                                gw.F("Fog", "DistanceFogRenderer stage=" + var9 + "; fog disabled until resource reload", var40);
                                                var57 = -3421;
                                                var11 = false;
                                                var66 = (short)-19431;
                                                var34 = false;
                                             } finally {
                                                if (var34) {
                                                   q2.h(a(-3421, -19431), var7);
                                                }
                                             }

                                             q2.h(a(var57, var66), var7);
                                             return var11;
                                          }

                                          q2.h(a(var64, var66), var7);
                                          return var46;
                                       }

                                       q2.h(a(var60, var66), var7);
                                       return var12;
                                    }

                                    var52 = 0;
                                 }

                                 return com.larpclient.DecompiledValues.bool(var52);
                              }

                              t("faded underground");
                           }

                           return false;
                        }

                        t("shader pack active");
                        var52 = (com.larpclient.DecompiledValues.bool(0) ? 1 : 0);
                     }

                     return com.larpclient.DecompiledValues.bool(var52);
                  }

                  t("camera state not extracted");
               }

               return false;
            }
         }

         f = null;
      }

      return false;
   }

   private static boolean g(RenderTarget var0) {
      int var1 = gw.v;

      try {
         GpuTexture var2 = var0.getDepthTexture();
         GpuTexture var10000 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return false;
            }

            var10000 = y;
         }

         label51: {
            label50:
            if (var1 == 0) {
               if (var10000 != null) {
                  var10000 = y;
                  if (var1 != 0) {
                     break label50;
                  }

                  if (y.getWidth(0) == var2.getWidth(0)) {
                     var10000 = y;
                     if (var1 != 0) {
                        break label50;
                     }

                     if (y.getHeight(0) == var2.getHeight(0)) {
                        var10000 = y;
                        if (var1 != 0) {
                           break label50;
                        }

                        if (y.getFormat() == var2.getFormat()) {
                           break label51;
                        }
                     }
                  }
               }

               y();
               var10000 = RenderSystem.getDevice().createTexture("Larp fog depth before translucent terrain", 13, var2.getFormat(), var2.getWidth(0), var2.getHeight(0), 1, 1);
            }

            y = var10000;
            i = RenderSystem.getDevice().createTextureView(y);
            gw.a(a(-3410, 29732), "Opaque depth copy allocated {}x{}", var2.getWidth(0), var2.getHeight(0));
         }

         RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var2, y, 0, 0, 0, 0, 0, var2.getWidth(0), var2.getHeight(0));
         return true;
      } catch (RuntimeException var5) {
         B = true;

         try {
            y();
         } catch (RuntimeException var4) {
            var5.addSuppressed(var4);
         }

         gw.F("Fog", "Depth copy before translucent terrain failed; fog is composed once from the final depth until resource reload", var5);
         return false;
      }
   }

   private static void y() {
      GpuTextureView var1 = i;
      int var0 = gw.v;
      GpuTexture var2 = y;
      i = null;
      y = null;

      try {
         GpuTextureView var6 = var1;
         if (var0 == 0) {
            if (var1 == null) {
               return;
            }

            var6 = var1;
         }

         var6.close();
      } finally {
         label49: {
            GpuTexture var10000 = var2;
            if (var0 == 0) {
               if (var2 == null) {
                  break label49;
               }

               var10000 = var2;
            }

            var10000.close();
         }
      }
   }

   static boolean L(FogType var0) {
      int var1 = gw.v;
      FogType var10000 = var0;
      if (var1 == 0) {
         if (var0 == FogType.NONE) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == FogType.ATMOSPHERIC;
   }

   private static void t(String var0) {
      int var1 = gw.v;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0.equals(f)) {
            return;
         }

         f = var0;
         var10000 = "Fog";
      }

      gw.a(var10000, "Pass skipped: {}", var0);
   }

   static float[] j(xb var0, Vector4f var1) {

      int var6 = 0;
      int var2 = gw.v;
      xb var10000 = var0;
      if (var2 == 0) {
         if (!var0.V.b("Custom") && var1 != null) {
            Integer var4 = h4.S() ? F() : null;
            if (var4 != null) {
               return new float[]{(var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F};
            }

            return new float[]{Math.clamp(var1.x, 0.0F, 1.0F), Math.clamp(var1.y, 0.0F, 1.0F), Math.clamp(var1.z, 0.0F, 1.0F)};
         }

         var10000 = var0;
      }

      label32: {
         Object var5 = var10000.V;
         if (var2 == 0) {
            if (!var10000.V.b("Custom")) {
               var6 = -4601895;
               break label32;
            }

            var5 = var0.I.getValue();
         }

         var6 = (Integer)var5;
      }

      int var3 = var6;
      return new float[]{(var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F};
   }

   private static Integer F() {
      int var10000 = gw.v;
      xp var1 = xp.h$xp();
      int var0 = var10000;
      boolean var3 = xp.U$Z();
      if (var0 == 0) {
         if (!var3) {
            xf var2 = xf.H();
            xf var6 = var2;
            if (var0 == 0) {
               if (var2 == null) {
                  return null;
               }

               var6 = var2;
            }

            if (var0 != 0) {
               return var6.c();
            }

            if (var6.P()) {
               return var2.c();
            }

            return null;
         }

         if (var0 != 0) {
            return var1.q().horizon();
         }

         var3 = var1.m$Z();
      }

      return !var3 ? null : var1.q().horizon();
   }

   static float o(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static boolean q() {

      boolean var6 = false;
      boolean var5;
      label53: {
         int var0 = gw.v;
         Object var10000 = FabricLoader.getInstance();
         if (var0 == 0) {
            if (!var10000.isModLoaded("iris")) {
               return false;
            }

            try {
               var10000 = Class.forName("net.irisshaders.iris.api.v0.IrisApi").getMethod("getInstance").invoke(null);
            } catch (ReflectiveOperationException | RuntimeException var4) {
               var5 = W;
               if (var0 != 0) {
                  return W;
               }
               break label53;
            }
         }

         try {
            boolean var2;
            Object var1 = var10000;
            var2 = (Boolean)var1.getClass().getMethod("isShaderPackInUse").invoke(var1);
            var6 = var2;
            label39:
            if (var0 == 0) {
               if (var2) {
                  var6 = W;
                  if (var0 != 0) {
                     break label39;
                  }

                  if (!W) {
                     W = true;
                     gw.C("Fog", "Iris shader pack in use; fog paused");
                  }
               }

               var6 = var2;
            }

            if (var0 == 0) {
               if (!var6) {
                  W = false;
               }

               var6 = var2;
            }

            return var6;
         } catch (ReflectiveOperationException | RuntimeException var3) {
            var5 = W;
            if (var0 != 0) {
               return W;
            }
         }
      }

      if (!var5) {
         W = true;
         gw.b("Fog", "Iris detected without its API; fog paused");
      }

      return true;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void q$V() {
      int var10000 = gw.v;
      s = false;
      int var0 = var10000;
      boolean var5 = false /* VF: Semaphore variable */;

      try {
         var5 = true;
         int var1 = 0;

         while (true) {
            if (var1 < H.length) {
               GpuBuffer var2 = H[var1];
               if (var0 == 0) {
                  if (var0 != 0) {
                     var5 = false;
                     return;
                  }

                  H[var1] = null;
                  if (var2 != null) {
                     var2.close();
                  }

                  var1++;
               }

               if (var0 == 0) {
                  continue;
               }

               var5 = false;
               break;
            }

            var5 = false;
            break;
         }
      } finally {
         if (var5) {
            y();
         }
      }

      y();
   }

   private bn() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   enum z {
      j,
      T,
      a;

      final int o;
      final int P;
      final String U;

      z(int var3, int var4, String var5) {
         this.o = var3;
         this.P = var4;
         this.U = var5;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      z() { this(0, 0, ""); }
}
}
