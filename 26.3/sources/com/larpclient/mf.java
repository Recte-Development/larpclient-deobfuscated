package com.larpclient;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.ShaderSource;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.StartMain;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.lwjgl.system.MemoryStack;

public final class mf {
   private static  Identifier l;
   static Identifier W;
   private static  String h;
   private static IdentityHashMap<RenderPipeline, RenderPipeline> j;
   private static IdentityHashMap<RenderPipeline, mf.a> L;
   private static  List<RenderPipeline> r;
   private static GpuBuffer p;
   private static int u;
   private static int c;
   private static boolean G;
   private static boolean m;
   private static boolean P;
   private static boolean T;
   private static boolean w;
   private static  String[] a;
   private static  String[] b;

   static void v() {
      int var0 = mo.w;
      boolean var10000 = G;
      if (var0 == 0) {
         if (G) {
            return;
         }

         var10000 = true;
      }

      FabricLoader var1;
      G = var10000;
      var1 = FabricLoader.getInstance();
      var10000 = var1.isModLoaded("iris");
      label63:
      if (var0 == 0) {
         label54:
         if (!var10000) {
            label68: {
               var10000 = var1.isModLoaded("sodium");
               if (var0 == 0) {
                  if (!var10000) {
                     break label68;
                  }

                  var10000 = m8.K();
               }

               if (var0 != 0) {
                  break label63;
               }

               if (!var10000) {
                  break label54;
               }
            }

            var10000 = false;
            break label63;
         }

         var10000 = true;
      }

      label47: {
         label69: {
            P = var10000;
            var10000 = var1.isModLoaded("sodium");
            if (var0 == 0) {
               if (!var10000) {
                  break label69;
               }

               var10000 = P;
            }

            if (var0 != 0) {
               break label47;
            }

            if (!var10000) {
               var10000 = true;
               break label47;
            }
         }

         var10000 = false;
      }

      m = var10000;
      if (var0 == 0) {
         if (P) {
            gw.C("SingleColor", "Iris or an unsupported Sodium is loaded; Single Color Blocks keeps native terrain");
         }

         LevelRenderEvents.START_MAIN.register((StartMain)var0x -> L());
         ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0x -> U());
      }
   }

   public static boolean O() {
      int var0 = mo.w;
      boolean var10000 = P;
      if (var0 == 0) {
         if (P) {
            return false;
         }

         var10000 = T;
      }

      return var0 != 0 ? var10000 : !var10000;
   }

   static boolean B() {
      int var0 = mo.w;
      boolean var10000 = w;
      if (var0 == 0) {
         if (!w) {
            return false;
         }

         var10000 = T;
      }

      if (var0 == 0) {
         if (var10000) {
            return false;
         }

         var10000 = bb.g();
      }

      return var0 != 0 ? var10000 : var10000;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void L() {
      java.lang.Object var16 = null;
      int var0 = mo.w;
      int var10000 = c;
      if (var0 == 0) {
         if (c != bk.U) {
            var10000 = bk.U;
            if (var0 == 0) {
               c = bk.U;
               j.clear();
               L.clear();
               r.clear();
               if (T) {
                  gw.C("SingleColor", "Resources reloaded; retrying Single Color Blocks");
               }

               var10000 = 0;
            }

            T = (boolean)(var10000 != 0);
         }

         var10000 = (P ? 1 : 0);
      }

      label154: {
         if (var0 == 0) {
            if (var10000 != 0) {
               break label154;
            }

            var10000 = (T ? 1 : 0);
         }

         if (var0 == 0) {
            if (var10000 != 0) {
               break label154;
            }

            var10000 = (bb.g() ? 1 : 0);
         }

         if (var10000 != 0) {
            String var1;
            label137: {
               var1 = "uniform";
               if (var0 == 0) {
                  try {
                     if (p != null) {
                        break label137;
                     }

                     p = RenderSystem.getDevice().createBuffer(() -> "Larp single color blocks", 136, 16L);
                     u = ~bb.w();
                  } catch (RuntimeException var10) {
                     K(var1, var10);
                     return;
                  }
               }

               try {
                  gw.C("SingleColor", "Single Color Blocks active on {} terrain", m ? "Sodium " + m8.v() : "vanilla");
               } catch (RuntimeException var9) {
                  K(var1, var9);
                  return;
               }
            }

            try {
               int var2 = bb.w();
               var10000 = var2;
               if (var0 == 0) {
                  if (var2 != u) {
                     MemoryStack var3 = MemoryStack.stackPush();

                     label122: {
                        try {
                           ByteBuffer var4 = var3.malloc(16);
                           var4.putFloat((var2 >> 16 & 0xFF) / 255.0F)
                              .putFloat((var2 >> 8 & 0xFF) / 255.0F)
                              .putFloat((var2 & 0xFF) / 255.0F)
                              .putFloat(1.0F)
                              .flip();
                           if (var0 != 0) {
                              break label122;
                           }

                           RenderSystem.getDevice().createCommandEncoder().writeToBuffer(p.slice(), var4);
                        } catch (Throwable var7) {
                           if (var0 == 0 && var3 != null) {
                              try {
                                 var3.close();
                              } catch (Throwable var6) {
                                 var7.addSuppressed(var6);
                              }
                           }

                           throw var7;
                        }

                        if (var3 != null) {
                           var3.close();
                        }
                     }

                     u = var2;
                  }

                  var10000 = (m ? 1 : 0);
               }

               if (var10000 == 0) {
                  var1 = "vanilla-compile";
                  f(RenderPipelines.SOLID_TERRAIN);
                  f(RenderPipelines.CUTOUT_TERRAIN);
               } else {
                  var1 = "sodium-compile";
                  Iterator var11 = r.iterator();

                  label112: {
                     while (true) {
                        if (var11.hasNext()) {
                           RenderPipeline var12 = (RenderPipeline)var11.next();
                           mf.a var5 = N(var12);
                           var16 = var5.pipeline();
                           if (var0 != 0) {
                              break;
                           }

                           m8.V((RenderPipeline)var16, var5.source());
                           L.put(var12, var5);
                           gw.C("SingleColor", "Sodium pass {} draws through {}", var12.getLocation(), var5.pipeline().getLocation());
                           if (var0 == 0) {
                              continue;
                           }
                        }

                        r.clear();
                        var11 = L.values().iterator();
                        if (!var11.hasNext()) {
                           break label112;
                        }

                        var16 = var11.next();
                        break;
                     }

                     while (true) {
                        mf.a var13 = (mf.a)var16;
                        m8.V(var13.pipeline(), var13.source());
                        if (var0 != 0) {
                           return;
                        }

                        if (var0 != 0 || !var11.hasNext()) {
                           break;
                        }

                        var16 = var11.next();
                     }
                  }

                  if (var0 != 0) {
                     var1 = "vanilla-compile";
                     f(RenderPipelines.SOLID_TERRAIN);
                     f(RenderPipelines.CUTOUT_TERRAIN);
                  }
               }

               w = true;
            } catch (RuntimeException var8) {
               K(var1, var8);
            }

            return;
         }
      }

      if (p != null) {
         U();
      }
   }

   static RenderPipeline o(RenderPipeline var0) {
      int var1 = mo.w;
      boolean var10000 = m;
      if (var1 == 0) {
         if (m) {
            return null;
         }

         var10000 = B();
      }

      return var10000 ? j.get(var0) : null;
   }

   static RenderPipeline j(RenderPipeline var0) {
      RenderPipeline var3 = null;
      java.util.List<com.mojang.renderpearl.api.pipeline.RenderPipeline> var5 = null;
      int var1 = mo.w;
      boolean var10000 = m;
      if (var1 == 0) {
         if (!m) {
            return null;
         }

         var10000 = T;
      }

      if (var1 == 0) {
         if (var10000) {
            return null;
         }

         var10000 = P;
      }

      if (var1 == 0) {
         if (var10000) {
            return null;
         }

         var10000 = bb.g();
      }

      label70: {
         if (var1 == 0) {
            if (!var10000) {
               return null;
            }

            var3 = var0;
            if (var1 != 0) {
               break label70;
            }

            var10000 = m8.V(var0);
         }

         if (var10000) {
            return null;
         }

         var3 = L.get(var0);
      }

      label72: {
         label73: {
            mf.a var2 = (mf.a)var3;
            if (var2 != null) {
               var10000 = w;
               if (var1 != 0) {
                  break label73;
               }

               if (w) {
                  return var2.pipeline();
               }
            }

            var5 = r;
            if (var1 != 0) {
               break label72;
            }

            var10000 = r.contains(var0);
         }

         if (var10000) {
            return null;
         }

         var5 = r;
      }

      var5.add(var0);
      return null;
   }

   static boolean f(RenderPass var0, RenderPipeline var1) {
      int var2 = mo.w;
      if (p != null) {
         boolean var10000 = h(var1);
         if (var2 == 0) {
            if (!var10000) {
               return false;
            }

            var0.setUniform("LarpSingleColor", p.slice());
            var10000 = true;
         }

         return var10000;
      } else {
         return false;
      }
   }

   private static boolean h(RenderPipeline var0) {
      int var1 = mo.w;
      IdentityHashMap var10000 = j;
      if (var1 == 0) {
         if (j.containsValue(var0)) {
            return true;
         }

         var10000 = L;
      }

      for (mf.a var3 : var10000.values()) {
         if (var3.pipeline() == var0) {
            return true;
         }

         if (var1 != 0) {
            break;
         }
      }

      return false;
   }

   private static RenderPipeline f(RenderPipeline var0) {
      return j.computeIfAbsent(
         var0,
         var0x -> {
            Builder var1 = RenderPipeline.builder(new Snippet[0])
               .withLocation(t("pipeline/performance/single_color/" + var0x.getLocation().getPath()))
               .withVertexShader(l)
               .withFragmentShader(l)
               .withCull(var0x.isCull())
               .withPolygonMode(var0x.getPolygonMode())
               .withPrimitiveTopology(var0x.getPrimitiveTopology())
               .withDepthStencilState(Optional.ofNullable(var0x.getDepthStencilState()));
            b(var0x, var1);
            var0x.getShaderDefines().flags().forEach(var1::withShaderDefine);
            var0x.getShaderDefines().values().forEach((var1x, var2x) -> var1.withShaderDefine(var1x, Float.parseFloat(var2x)));
            RenderPipeline var2 = var1.build();
            bg.V(var2);
            return var2;
         }
      );
   }

   public static String A(String var0, String var1) {
      java.lang.String var5 = null;
      int var10000 = mo.w;
      Iterator var3 = List.of("_vert_color", "u_LightTex").iterator();
      int var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            var5 = var0;
            if (var2 != 0) {
               break;
            }

            if (!var0.contains(var4)) {
               throw new IllegalStateException("Sodium vertex chunk shader no longer provides " + var4);
            }

            if (var2 == 0) {
               continue;
            }
         }

         var5 = m8.H(var0, var1, ShaderType.VERTEX, "larp_single_block");
         break;
      }

      return var5;
   }

   private static mf.a N(RenderPipeline var0) {
      ShaderSource var1 = k_.l();
      String var2 = A(m8.u(var1.getShader(k_.x(var0), ShaderType.VERTEX), k_.x(var0)), m8.u(var1.getShader(W, ShaderType.VERTEX), W));
      String var3 = m8.H(
         m8.u(var1.getShader(k_.L(var0), ShaderType.FRAGMENT), k_.L(var0)),
         m8.u(var1.getShader(W, ShaderType.FRAGMENT), W),
         ShaderType.FRAGMENT,
         "larp_single_block"
      );
      Builder var4 = RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.fromNamespaceAndPath("larp-sodium", "single_color/" + var0.getLocation().getPath()))
         .withVertexShader(W)
         .withFragmentShader(W)
         .withCull(var0.isCull())
         .withPolygonMode(var0.getPolygonMode())
         .withPrimitiveTopology(var0.getPrimitiveTopology())
         .withDepthStencilState(Optional.ofNullable(var0.getDepthStencilState()));
      b(var0, var4);
      var0.getShaderDefines().flags().forEach(var4::withShaderDefine);
      var0.getShaderDefines().values().forEach((var1x, var2x) -> var4.withShaderDefine(var1x, Float.parseFloat(var2x)));
      ShaderSource var5 = k_.u((var3x, var4x) -> !var3x.equals(W) ? var1.getShader(var3x, var4x) : (var4x == ShaderType.VERTEX ? var2 : var3));
      return new mf.a(var4.build(), var5);
   }

   private static void b(RenderPipeline var0, Builder var1) {
      int var10000 = mo.w;
      Iterator var3 = var0.getBindGroupLayouts().iterator();
      int var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            BindGroupLayout var4 = (BindGroupLayout)var3.next();
            if (var2 != 0) {
               break;
            }

            var1.withBindGroupLayout(var4);
            if (var2 == 0) {
               continue;
            }
         }

         var1.withBindGroupLayout(BindGroupLayout.builder().withUniform("LarpSingleColor", UniformType.UNIFORM_BUFFER).build());
         break;
      }

      List var6 = k_.Q(var0);
      int var7 = 0;

      while (var7 < var6.size()) {
         var1.withColorTargetState(var7, (ColorTargetState)var6.get(var7));
         var7++;
         if (var2 != 0) {
            break;
         }
      }

      List var8 = k_.o(var0);
      int var5 = 0;

      while (var5 < var8.size()) {
         var1.withVertexBinding(var5, (VertexFormat)var8.get(var5));
         var5++;
         if (var2 != 0) {
            break;
         }
      }
   }

   private static void K(String var0, RuntimeException var1) {
      T = true;
      w = false;
      gw.F("SingleColor", "stage=" + var0 + "; keeping native terrain until the next resource reload", var1);
   }

   public static void U() {
      int var0 = mo.w;
      w = false;
      if (var0 == 0) {
         if (p == null) {
            return;
         }

         p.close();
         p = null;
      }

      gw.C("SingleColor", "Single Color Blocks released; native terrain restored");
   }

   private static Identifier t(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   private mf() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record a(RenderPipeline pipeline, ShaderSource source) {
   }
}
