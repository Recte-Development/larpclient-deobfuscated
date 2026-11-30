package com.larpclient;

import com.larpclient.module.Module;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.AfterSolidFeatures;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.AfterTranslucentTerrain;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeTranslucentTerrain;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.StartMain;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.material.FogType;
import org.joml.Matrix4f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryStack;

public final class mo {
   private static IdentityHashMap<RenderPipeline, RenderPipeline> d;
   private static IdentityHashMap<RenderPipeline, RenderPipeline> H;
   private static  RenderPipeline W;
   private static  RenderPipeline E;
   public static final int P = 1088;
   private static  mo.v c;
   private static GpuBuffer N;
   private static boolean Y;
   private static boolean X;
   private static boolean M;
   private static boolean m;
   private static boolean D;
   private static boolean L;
   private static int o;
   private static Object T;
   private static LevelRenderState Q;
   private static double B;
   private static double t;
   private static boolean n;
   private static boolean F;
   public static int w;
   private static  String[] a;
   private static  String[] b;

   public static void G() {
      int var0;
      boolean var1;
      label64: {
         var0 = w;
         var1 = Y;
         if (var0 == 0) {
            if (Y) {
               return;
            }

            var1 = true;
            if (var0 != 0) {
               break label64;
            }

            Y = true;
            var1 = FabricLoader.getInstance().isModLoaded("sodium");
         }

         if (!var1) {
            var1 = FabricLoader.getInstance().isModLoaded("iris");
            if (var0 != 0) {
               break label64;
            }

            if (!var1) {
               var1 = false;
               break label64;
            }
         }

         var1 = true;
      }

      label48: {
         label66: {
            D = var1;
            var1 = D;
            if (var0 == 0) {
               if (!D) {
                  break label66;
               }

               var1 = m8.K();
            }

            if (var0 != 0) {
               break label48;
            }

            if (var1) {
               var1 = true;
               break label48;
            }
         }

         var1 = false;
      }

      label37: {
         L = var1;
         mf.v();
         var1 = L;
         if (var0 == 0) {
            if (L) {
               gw.C("TerrainMaterials", "Sodium {} detected; Wet Ground and Snow Ground draw through Sodium's chunk shader, other terrain materials keep Sodium output", m8.v());
               if (var0 == 0) {
                  break label37;
               }
            }

            var1 = D;
         }

         if (var1) {
            gw.b("TerrainMaterials", "Sodium/Iris detected; native terrain material hooks are unavailable, preserving renderer output and saved module choices");
         }
      }

      LevelRenderEvents.START_MAIN.register((StartMain)var0x -> g(var0x.levelState()));
      LevelRenderEvents.AFTER_SOLID_FEATURES.register((AfterSolidFeatures)var0x -> s());
      LevelRenderEvents.BEFORE_TRANSLUCENT_TERRAIN.register((BeforeTranslucentTerrain)var0x -> z());
      LevelRenderEvents.AFTER_TRANSLUCENT_TERRAIN.register((AfterTranslucentTerrain)var0x -> {
         if (H()) {
            try {
               ki.J();
            } catch (RuntimeException var2x) {
               d("volumetric-surface", var2x);
            }
         }

         r();
      });
      ClientTickEvents.END_CLIENT_TICK.register(ss::Y);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0x, var1x) -> k());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0x -> k());
   }

   public static boolean j() {
      int var0 = w;
      boolean var10000 = X;
      if (var0 == 0) {
         if (!X) {
            if (var0 != 0) {
               return D;
            }

            if (!D) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static boolean H() {
      int var0 = w;
      boolean var10000 = M;
      if (var0 == 0) {
         if (!M) {
            return false;
         }

         var10000 = j();
      }

      return var0 != 0 ? var10000 : !var10000;
   }

   public static boolean d() {
      int var0 = w;
      boolean var10000 = X;
      if (var0 == 0) {
         if (!X) {
            var10000 = D;
            if (var0 == 0) {
               if (!D) {
                  return false;
               }

               var10000 = L;
            }

            if (var0 != 0) {
               return var10000;
            }

            if (var10000) {
               var10000 = m8.R();
               if (var0 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static boolean Z() {
      int var0 = w;
      boolean var10000 = d();
      if (var0 == 0) {
         if (!var10000) {
            var10000 = D;
            if (var0 == 0) {
               if (!D) {
                  return false;
               }

               var10000 = m8.p();
            }

            if (var0 != 0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = m8.D();
               if (var0 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   static boolean X() {
      int var0 = w;
      boolean var10000 = X;
      if (var0 == 0) {
         if (X) {
            return false;
         }

         var10000 = D;
      }

      if (var0 != 0) {
         return var10000;
      }

      if (!var10000) {
         return true;
      }

      var10000 = L;
      if (var0 == 0) {
         if (!L) {
            return false;
         }

         var10000 = m8.p();
      }

      return var0 != 0 ? var10000 : !var10000;
   }

   private static boolean T() {
      int var0 = w;
      boolean var10000 = M;
      if (var0 == 0) {
         if (!M) {
            return false;
         }

         var10000 = d();
      }

      return var0 != 0 ? var10000 : !var10000;
   }

   private static boolean W() {
      int var0 = w;
      boolean var10000 = D;
      if (var0 == 0) {
         if (D) {
            var10000 = d();
            if (var0 == 0) {
               label53: {
                  if (!var10000) {
                     var10000 = m(sn.A());
                     if (var0 != 0) {
                        return var10000;
                     }

                     if (var10000) {
                        break label53;
                     }

                     var10000 = so.b();
                     if (var0 != 0) {
                        return var10000;
                     }

                     if (var10000) {
                        break label53;
                     }
                  }

                  return false;
               }

               var10000 = true;
            }

            return var10000;
         }

         var10000 = X;
      }

      if (var0 == 0) {
         var10000 = !var10000;
      }

      return var10000;
   }

   private static boolean m(Module var0) {
      int var1 = w;
      Module var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.isRuntimeActive();
      return var1 != 0 ? var2 : var2;
   }

   private static boolean S() {
      int var0 = w;
      boolean var10000 = m(sr.Z());
      if (var0 == 0) {
         if (!var10000) {
            var10000 = m(sn.A());
            if (var0 != 0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = so.b();
               if (var0 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = m(sx.T());
                  if (var0 != 0) {
                     return var10000;
                  }

                  if (!var10000) {
                     return false;
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static void N() {
      gw.a("TerrainMaterials", "Native terrain material activated; generations follow shader reloads");
   }

   static void R() {
      int var0 = w;
      boolean var10000 = D;
      if (var0 == 0) {
         if (!D) {
            return;
         }

         var10000 = L;
      }

      if (var10000) {
         gw.C("SnowGround", "Sodium {} chunk meshes carry snow tags; drift relief follows block corners", m8.v());
         if (var0 == 0) {
            return;
         }
      }

      gw.b("SnowGround", "Sodium/Iris without a supported terrain hook; snow terrain keeps renderer output, snowfall still draws");
   }

   public static void o() {
      boolean var4 = false;
      int var0;
      Minecraft var1;
      int var3;
      var3 = w;
      km.E();
      var1 = Minecraft.getInstance();
      var0 = var3;
      var3 = (m(sr.Z()) ? 1 : 0);
      label44:
      if (var0 == 0) {
         if (!(var3 != 0)) {
            var3 = (m(sx.T()) ? 1 : 0);
            if (var0 != 0) {
               break label44;
            }

            if (!(var3 != 0)) {
               var3 = (so.b() ? 1 : 0);
               if (var0 != 0) {
                  break label44;
               }

               if (!(var3 != 0)) {
                  var3 = 0;
                  break label44;
               }
            }
         }

         var3 = 1;
      }

      boolean var2 = (boolean)(var3 != 0);
      if (var1 != null) {
         var4 = var2;
         label30:
         if (var0 == 0) {
            if (!var2) {
               var4 = n;
               if (var0 != 0) {
                  break label30;
               }

               if (!n) {
                  return;
               }
            }

            var4 = var2;
         }

         n = var4;
         var1.execute(() -> {
            int var1x = w;
            Minecraft var10000x = var1;
            if (var1x == 0) {
               if (var1.level == null) {
                  return;
               }

               var10000x = var1;
            }

            var10000x.levelExtractor.allChanged();
         });
      }
   }

   public static void Q() {
      if (!S()) {
         b();
      }
   }

   private static void g(LevelRenderState param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/mo.w I
      // 003: aload 0
      // 004: putstatic com/larpclient/mo.Q Lnet/minecraft/client/renderer/state/level/LevelRenderState;
      // 007: bipush 0
      // 008: putstatic com/larpclient/mo.m Z
      // 00b: istore 1
      // 00c: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 00f: astore 2
      // 010: iload 1
      // 011: ifne 032
      // 014: getstatic com/larpclient/mo.T Ljava/lang/Object;
      // 017: aload 2
      // 018: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 01b: if_acmpeq 035
      // 01e: invokestatic com/larpclient/mo.b ()V
      // 021: aload 2
      // 022: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 025: putstatic com/larpclient/mo.T Ljava/lang/Object;
      // 028: invokestatic com/larpclient/pt.S ()D
      // 02b: putstatic com/larpclient/mo.B D
      // 02e: dconst_0
      // 02f: putstatic com/larpclient/mo.t D
      // 032: invokestatic com/larpclient/km.E ()V
      // 035: getstatic com/larpclient/mo.o I
      // 038: iload 1
      // 039: ifne 064
      // 03c: getstatic com/larpclient/bk.U I
      // 03f: if_icmpeq 061
      // 042: invokestatic com/larpclient/mo.b ()V
      // 045: bipush 0
      // 046: putstatic com/larpclient/mo.X Z
      // 049: getstatic com/larpclient/bk.U I
      // 04c: putstatic com/larpclient/mo.o I
      // 04f: getstatic com/larpclient/mo.d Ljava/util/IdentityHashMap;
      // 052: invokevirtual java/util/IdentityHashMap.clear ()V
      // 055: getstatic com/larpclient/mo.H Ljava/util/IdentityHashMap;
      // 058: invokevirtual java/util/IdentityHashMap.clear ()V
      // 05b: invokestatic com/larpclient/m8.D ()V
      // 05e: invokestatic com/larpclient/mo.o ()V
      // 061: invokestatic com/larpclient/mo.S ()Z
      // 064: iload 1
      // 065: ifne 06e
      // 068: ifeq 097
      // 06b: invokestatic com/larpclient/mo.W ()Z
      // 06e: ifeq 097
      // 071: aload 0
      // 072: iload 1
      // 073: ifne 080
      // 076: getfield net/minecraft/client/renderer/state/level/LevelRenderState.cameraRenderState Lnet/minecraft/client/renderer/state/level/CameraRenderState;
      // 079: getfield net/minecraft/client/renderer/state/level/CameraRenderState.pos Lnet/minecraft/world/phys/Vec3;
      // 07c: ifnull 097
      // 07f: aload 0
      // 080: getfield net/minecraft/client/renderer/state/level/LevelRenderState.cameraRenderState Lnet/minecraft/client/renderer/state/level/CameraRenderState;
      // 083: iload 1
      // 084: ifne 091
      // 087: getfield net/minecraft/client/renderer/state/level/CameraRenderState.projectionMatrix Lorg/joml/Matrix4f;
      // 08a: ifnull 097
      // 08d: aload 0
      // 08e: getfield net/minecraft/client/renderer/state/level/LevelRenderState.cameraRenderState Lnet/minecraft/client/renderer/state/level/CameraRenderState;
      // 091: getfield net/minecraft/client/renderer/state/level/CameraRenderState.viewRotationMatrix Lorg/joml/Matrix4f;
      // 094: ifnonnull 098
      // 097: return
      // 098: invokestatic com/larpclient/q2.W ()J
      // 09b: lstore 3
      // 09c: iload 1
      // 09d: ifne 140
      // 0a0: getstatic com/larpclient/mo.N Lcom/mojang/renderpearl/api/buffers/GpuBuffer;
      // 0a3: ifnonnull 138
      // 0a6: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/renderpearl/api/device/GpuDevice;
      // 0a9: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/larpclient/mo.M ()Ljava/lang/String;, ()Ljava/lang/String; ]
      // 0ae: sipush 136
      // 0b1: ldc2_w 1088
      // 0b4: invokeinterface com/mojang/renderpearl/api/device/GpuDevice.createBuffer (Ljava/util/function/Supplier;IJ)Lcom/mojang/renderpearl/api/buffers/GpuBuffer; 5
      // 0b9: putstatic com/larpclient/mo.N Lcom/mojang/renderpearl/api/buffers/GpuBuffer;
      // 0bc: iload 1
      // 0bd: ifne 11f
      // 0c0: getstatic com/larpclient/mo.L Z
      // 0c3: ifeq 0e9
      // 0c6: getstatic com/larpclient/mo.W Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 0c9: invokestatic com/larpclient/bg.V (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)V
      // 0cc: iload 1
      // 0cd: sipush 1966
      // 0d0: sipush 32506
      // 0d3: invokestatic com/larpclient/mo.a (II)Ljava/lang/String;
      // 0d6: sipush 1930
      // 0d9: sipush 11389
      // 0dc: invokestatic com/larpclient/mo.a (II)Ljava/lang/String;
      // 0df: bipush 0
      // 0e0: anewarray 4
      // 0e3: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 0e6: ifeq 138
      // 0e9: getstatic net/minecraft/client/renderer/RenderPipelines.SOLID_TERRAIN Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 0ec: invokestatic com/larpclient/mo.g (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 0ef: pop
      // 0f0: getstatic net/minecraft/client/renderer/RenderPipelines.CUTOUT_TERRAIN Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 0f3: invokestatic com/larpclient/mo.g (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 0f6: pop
      // 0f7: getstatic net/minecraft/client/renderer/RenderPipelines.TRANSLUCENT_TERRAIN Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 0fa: invokestatic com/larpclient/mo.g (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 0fd: pop
      // 0fe: getstatic net/minecraft/client/renderer/RenderPipelines.SOLID_TERRAIN Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 101: invokestatic com/larpclient/mo.n (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 104: pop
      // 105: getstatic net/minecraft/client/renderer/RenderPipelines.CUTOUT_TERRAIN Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 108: invokestatic com/larpclient/mo.n (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 10b: pop
      // 10c: getstatic net/minecraft/client/renderer/RenderPipelines.TRANSLUCENT_TERRAIN Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 10f: invokestatic com/larpclient/mo.n (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 112: pop
      // 113: getstatic com/larpclient/mo.W Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 116: invokestatic com/larpclient/bg.V (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)V
      // 119: getstatic com/larpclient/mo.E Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 11c: invokestatic com/larpclient/bg.V (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)V
      // 11f: sipush 1966
      // 122: sipush 32506
      // 125: invokestatic com/larpclient/mo.a (II)Ljava/lang/String;
      // 128: sipush 1921
      // 12b: sipush -26190
      // 12e: invokestatic com/larpclient/mo.a (II)Ljava/lang/String;
      // 131: bipush 0
      // 132: anewarray 4
      // 135: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 138: aload 0
      // 139: invokestatic com/larpclient/mo.c (Lnet/minecraft/client/renderer/state/level/LevelRenderState;)V
      // 13c: iload 1
      // 13d: ifne 160
      // 140: getstatic com/larpclient/mo.L Z
      // 143: ifeq 14f
      // 146: invokestatic com/larpclient/m8.y ()V
      // 149: invokestatic com/larpclient/km.I ()Z
      // 14c: invokestatic com/larpclient/m8.K (Z)V
      // 14f: bipush 1
      // 150: putstatic com/larpclient/mo.M Z
      // 153: sipush 1966
      // 156: sipush 32506
      // 159: invokestatic com/larpclient/mo.a (II)Ljava/lang/String;
      // 15c: lload 3
      // 15d: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 160: goto 1a7
      // 163: astore 5
      // 165: getstatic com/larpclient/mo.L Z
      // 168: ifeq 177
      // 16b: sipush 1939
      // 16e: sipush -25155
      // 171: invokestatic com/larpclient/mo.a (II)Ljava/lang/String;
      // 174: goto 180
      // 177: sipush 1965
      // 17a: sipush 5169
      // 17d: invokestatic com/larpclient/mo.a (II)Ljava/lang/String;
      // 180: aload 5
      // 182: invokestatic com/larpclient/mo.d (Ljava/lang/String;Ljava/lang/RuntimeException;)V
      // 185: sipush 1966
      // 188: sipush 32506
      // 18b: invokestatic com/larpclient/mo.a (II)Ljava/lang/String;
      // 18e: lload 3
      // 18f: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 192: goto 1a7
      // 195: astore 6
      // 197: sipush 1966
      // 19a: sipush 32506
      // 19d: invokestatic com/larpclient/mo.a (II)Ljava/lang/String;
      // 1a0: lload 3
      // 1a1: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 1a4: aload 6
      // 1a6: athrow
      // 1a7: return
      // try (66 -> 135): 139 java/lang/RuntimeException
      // try (66 -> 135): 157 null
      // try (139 -> 153): 157 null
      // try (157 -> 160): 157 null
   }

   public static RenderPipeline J(RenderPipeline var0) {
      int var10000 = w;
      m8.k();
      int var1 = var10000;
      RenderPipeline var2 = mf.j(var0);
      RenderPipeline var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            boolean var4 = L;
            if (var1 == 0) {
               if (!L) {
                  return var0;
               }

               var4 = T();
            }

            if (var1 == 0) {
               if (!var4) {
                  return var0;
               }

               var4 = m(sn.A());
            }

            if (var1 == 0) {
               if (var4) {
                  return m8.R(var0);
               }

               var4 = so.b();
            }

            if (var4) {
               return m8.R(var0);
            }

            return var0;
         }

         var3 = var2;
      }

      return var3;
   }

   public static RenderPipeline n(RenderPipeline var0) {
      com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder var10000x = null;
      int var1 = w;
      if (D) {
         return var0;
      }

      RenderPipeline var2 = mf.o(var0);
      RenderPipeline var10000 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            boolean var3 = X;
            if (var1 == 0) {
               if (X) {
                  return H.getOrDefault(var0, var0);
               }

               var3 = S();
            }

            if (!var3) {
               return H.getOrDefault(var0, var0);
            }

            var10000 = var0;
            if (var1 == 0) {
               if (var0 == RenderPipelines.TRANSLUCENT_TERRAIN) {
                  sx var5 = sx.T();
                  if (var1 != 0) {
                     return (RenderPipeline)var5;
                  }

                  if (!m(var5)) {
                     return H.getOrDefault(var0, var0);
                  }
               }

               var10000 = var0;
            }

            if (var1 == 0) {
               if (var10000 != RenderPipelines.SOLID_TERRAIN) {
                  if (var1 != 0) {
                     return var0;
                  }

                  if (var0 != RenderPipelines.CUTOUT_TERRAIN) {
                     if (var1 != 0) {
                        return var0;
                     }

                     if (var0 != RenderPipelines.TRANSLUCENT_TERRAIN) {
                        return var0;
                     }
                  }
               }

               var10000 = d.computeIfAbsent(
                  var0,
                  var0x -> {
                     int var1x = w;
                     boolean var2x = var0x == RenderPipelines.TRANSLUCENT_TERRAIN;
                     Builder var3x = RenderPipeline.builder(new Snippet[0])
                        .withLocation(K("pipeline/larp_material/" + var0x.getLocation().getPath()))
                        .withVertexShader(K("larp_material/terrain"))
                        .withFragmentShader(K("larp_material/terrain"))
                        .withCull(var0x.isCull())
                        .withPolygonMode(var0x.getPolygonMode())
                        .withPrimitiveTopology(var0x.getPrimitiveTopology())
                        .withDepthStencilState(Optional.ofNullable(var0x.getDepthStencilState()));

                     for (BindGroupLayout var5x : var0x.getBindGroupLayouts()) {
                        var3x.withBindGroupLayout(var5x);
                        if (var1x != 0) {
                           break;
                        }
                     }

                     com.mojang.renderpearl.api.pipeline.BindGroupLayout.Builder var8 = BindGroupLayout.builder()
                        .withUniform("LarpMaterial", UniformType.UNIFORM_BUFFER);
                     if (var1x == 0) {
                        if (var2x) {
                           var8.withUniform("SceneColor", k_.D).withUniform("SceneDepth", k_.D);
                        }

                        var3x.withBindGroupLayout(var8.build());
                     }

                     List var9 = k_.Q(var0x);
                     int var6 = 0;

                     while (var6 < var9.size()) {
                        var3x.withColorTargetState(var6, (ColorTargetState)var9.get(var6));
                        var6++;
                        if (var1x != 0) {
                           break;
                        }
                     }

                     List var10 = k_.o(var0x);
                     int var7 = 0;

                     RenderPipeline var12;
                     label45: {
                        while (true) {
                           if (var7 < var10.size()) {
                              var10000x = var3x;
                              if (var1x != 0) {
                                 break;
                              }

                              var3x.withVertexBinding(var7, (VertexFormat)var10.get(var7));
                              var7++;
                              if (var1x == 0) {
                                 continue;
                              }
                           }

                           var12 = var0x;
                           if (var1x != 0) {
                              break label45;
                           }

                           var0x.getShaderDefines().flags().forEach(var3x::withShaderDefine);
                           var0x.getShaderDefines().values().forEach((var1xx, var2xx) -> var3x.withShaderDefine(var1xx, Float.parseFloat(var2xx)));
                           if (var2x) {
                              var3x.withShaderDefine("LARP_WATER");
                           }

                           var10000x = var3x;
                           break;
                        }

                        var12 = var10000x.build();
                     }

                     RenderPipeline var11 = var12;
                     bg.V(var11);
                     return var11;
                  }
               );
            }

            return var10000;
         }

         var10000 = var2;
      }

      return var10000;
   }

   private static RenderPipeline g(RenderPipeline var0) {
      com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder var10 = null;
      return H.computeIfAbsent(
         var0,
         var0x -> {
            int var10000 = w;
            Builder var2 = RenderPipeline.builder(new Snippet[0])
               .withLocation(K("pipeline/larp_material/decode/" + var0x.getLocation().getPath()))
               .withVertexShader(K("larp_material/terrain_decode"))
               .withFragmentShader(k_.L(var0x))
               .withCull(var0x.isCull())
               .withPolygonMode(var0x.getPolygonMode())
               .withPrimitiveTopology(var0x.getPrimitiveTopology())
               .withDepthStencilState(Optional.ofNullable(var0x.getDepthStencilState()));
            Iterator var3 = var0x.getBindGroupLayouts().iterator();
            int var1 = var10000;

            while (var3.hasNext()) {
               BindGroupLayout var4 = (BindGroupLayout)var3.next();
               var2.withBindGroupLayout(var4);
               if (var1 != 0) {
                  break;
               }
            }

            List var6 = k_.Q(var0x);
            int var7 = 0;

            while (var7 < var6.size()) {
               var2.withColorTargetState(var7, (ColorTargetState)var6.get(var7));
               var7++;
               if (var1 != 0) {
                  break;
               }
            }

            List var8 = k_.o(var0x);
            int var5 = 0;

            while (true) {
               if (var5 < var8.size()) {
                  var10 = var2.withVertexBinding(var5, (VertexFormat)var8.get(var5));
                  if (var1 != 0) {
                     break;
                  }

                  var5++;
                  if (var1 == 0) {
                     continue;
                  }
               }

               var0x.getShaderDefines().flags().forEach(var2::withShaderDefine);
               var0x.getShaderDefines().values().forEach((var1x, var2x) -> var2.withShaderDefine(var1x, Float.parseFloat(var2x)));
               var10 = var2;
               break;
            }

            RenderPipeline var9 = var10.build();
            bg.V(var9);
            return var9;
         }
      );
   }

   public static void f(RenderPass var0, RenderPipeline var1) {
      com.mojang.renderpearl.api.pipeline.RenderPipeline var3 = null;
      int var2 = w;
      if (!mf.f(var0, var1)) {
         if (N != null) {
            boolean var10000 = X;
            if (var2 == 0) {
               if (X) {
                  return;
               }

               var10000 = d.containsValue(var1);
            }

            if (var2 == 0) {
               label39: {
                  if (!var10000) {
                     var3 = var1;
                     if (var2 != 0) {
                        break label39;
                     }

                     if (!m8.s(var1)) {
                        return;
                     }
                  }

                  var0.setUniform("LarpMaterial", N.slice());
                  var3 = var1;
               }

               var10000 = var3.getShaderDefines().flags().contains("LARP_WATER");
            }

            if (var10000 && c.O != null) {
               k_.Q(var0, "SceneColor", c.O, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               k_.Q(var0, "SceneDepth", c.V, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            }
         }
      }
   }

   private static void c(LevelRenderState var0) {







      org.joml.Matrix4f var31 = null;
      float var33 = 0;
      float var38 = 0;
      float var35 = 0;
      float var40 = 0;
      float var36 = 0;
      float var42 = 0;
      float var43 = 0;
      sr var2 = sr.Z();
      sx var3 = sx.T();
      int var10000 = w;
      sn var4 = sn.A();
      so var5 = so.F();
      byte var6 = (byte)(so.b() ? 1 : 0);
      boolean var7 = m(var2);
      boolean var8 = m(var3);
      boolean var9 = m(var4);
      int var1 = var10000;
      double var10 = pt.S();
      double var10001 = var10;
      double var10002 = B;
      if (var1 == 0) {
         var10001 = Math.clamp(var10 - B, 0.0, 0.1);
         var10002 = var7 ? var2.y.getValue() : 1.0;
      }

      float var12;
      float var13;
      float var14;
      float var15;
      label292: {
         t += var10001 * var10002;
         B = var10;
         var12 = Math.clamp(var0.weatherRenderState.intensity, 0.0F, 1.0F);
         var13 = var9 ? var4.i.getValue().floatValue() / 100.0F : 0.0F;
         var14 = var9 ? var4.R.getValue().floatValue() / 100.0F : 0.0F;
         var15 = var9 ? var4.l.getValue().floatValue() / 100.0F : 0.0F;
         boolean var30 = var9;
         if (var1 == 0) {
            if (!var9) {
               break label292;
            }

            var30 = var4.U.getValue();
         }

         if (var30) {
            var13 = Math.min(1.0F, var13 + var12 * 0.35F);
            var14 = Math.min(1.0F, var14 + var12 * 0.25F);
            var15 = Math.min(1.0F, var15 + var12 * 0.25F);
         }
      }

      CameraRenderState var16;
      Matrix4f var17;
      label286: {
         var16 = var0.cameraRenderState;
         var17 = new Matrix4f();
         if (var1 == 0) {
            if (!bn.j(var17)) {
               var31 = var17;
               if (var1 != 0) {
                  break label286;
               }

               var17.set(var16.projectionMatrix);
               if (!F) {
                  F = true;
                  gw.b("TerrainMaterials", "World projection not captured yet; materials use the unbobbed camera projection until it is");
               }
            }

            var17.mul(var16.viewRotationMatrix);
         }

         var31 = new Matrix4f(var17).invert();
      }

      Matrix4f var18 = var31;
      float var19 = var0.skyRenderState.sunAngle;
      float var20 = -((float)Math.sin(var19));
      float var21 = (float)Math.cos(var19);
      float var22 = Math.clamp(var21 * 1.8F + 0.15F, 0.0F, 1.0F) * (1.0F - var12 * 0.9F);
      Vector3fc var23 = var0.skyRenderState.skyColor;
      int var24 = var23 == null ? 0 : ARGB.colorFromFloat(1.0F, var23.x(), var23.y(), var23.z());
      MemoryStack var25 = MemoryStack.stackPush();

      try {
         ByteBuffer var26;
         float var44;
         label183: {
            label182: {
               var26 = var25.malloc(1088);
               L(var26, (float)t, var7 ? var2.l.getValue().floatValue() : 0.0F, var7 ? var2.t.getValue().floatValue() / 100.0F : 0.0F, (float)var10);
               var33 = var8 ? var3.J.getValue().floatValue() / 100.0F : 0.0F;
               var38 = var8 ? var3.T.getValue().floatValue() / 100.0F : 0.0F;
               boolean var10003 = var8;
               if (var1 == 0) {
                  if (!var8) {
                     break label182;
                  }

                  var10003 = var3.m.getValue();
               }

               if (var10003) {
                  var44 = 1.0F;
                  break label183;
               }
            }

            var44 = 0.0F;
         }

         label193: {
            label192: {
               L(var26, var33, var38, var44, var8 ? 1.0F : 0.0F);
               boolean var34 = var8;
               if (var1 == 0) {
                  if (!var8) {
                     break label192;
                  }

                  var34 = var3.z.getValue();
               }

               if (var34) {
                  var35 = 1.0F;
                  break label193;
               }
            }

            var35 = 0.0F;
         }

         label202: {
            label201: {
               boolean var39 = var8;
               if (var1 == 0) {
                  if (!var8) {
                     break label201;
                  }

                  var39 = var3.g.getValue();
               }

               if (var39) {
                  var40 = 1.0F;
                  break label202;
               }
            }

            var40 = 0.0F;
         }

         label211: {
            label210: {
               boolean var45 = var8;
               if (var1 == 0) {
                  if (!var8) {
                     break label210;
                  }

                  var45 = var3.e.getValue();
               }

               if (var45) {
                  var44 = 1.0F;
                  break label211;
               }
            }

            var44 = 0.0F;
         }

         label221: {
            label220: {
               L(var26, var35, var40, var44, RenderSystem.getDevice().getDeviceInfo().isZZeroToOne() ? 1.0F : 0.0F);
               boolean var47 = var9;
               if (var1 == 0) {
                  if (!var9) {
                     break label220;
                  }

                  var47 = var4.a.getValue();
               }

               if (var47) {
                  var44 = 1.0F + var12;
                  break label221;
               }
            }

            var44 = 0.0F;
         }

         float var50;
         label230: {
            label229: {
               boolean var10004 = var9;
               if (var1 == 0) {
                  if (!var9) {
                     break label229;
                  }

                  var10004 = var4.D.b("Flooded");
               }

               if (var10004) {
                  var50 = 1.0F;
                  break label230;
               }
            }

            var50 = 0.0F;
         }

         label240: {
            label239: {
               L(var26, var13, var14, var44, var50);
               var36 = var9 ? 1.0F : 0.0F;
               boolean var41 = var9;
               if (var1 == 0) {
                  if (!var9) {
                     break label239;
                  }

                  var41 = var4.y.getValue();
               }

               if (var41) {
                  var42 = 1.0F;
                  break label240;
               }
            }

            var42 = 0.0F;
         }

         L(var26, var36, var42, m ? 1.0F : 0.0F, var16.fogType == FogType.WATER ? 1.0F : 0.0F);
         L(var26, var20, var21, 0.0F, var22);
         L(var26, (var24 >> 16 & 0xFF) / 255.0F, (var24 >> 8 & 0xFF) / 255.0F, (var24 & 0xFF) / 255.0F, var12);
         ByteBuffer var32 = var26;
         float var37 = (float)(var16.pos.x % 8192.0);
         if (var1 == 0) {
            L(var26, var37, (float)var16.pos.y, (float)(var16.pos.z % 8192.0), var15);
            var32 = var26;
            var37 = var6 != 0 ? var5.b.getValue().floatValue() / 100.0F : 0.0F;
         }

         label252: {
            var43 = var6 != 0 ? var5.R.getValue().floatValue() / 100.0F : 0.0F;
            var44 = var6 != 0 ? var5.q.getValue().floatValue() / 100.0F : 0.0F;
            int var51 = var6;
            if (var1 == 0) {
               if (var6 == 0) {
                  var50 = 0.0F;
                  break label252;
               }

               var51 = var5.Y();
            }

            var50 = var51;
         }

         label271: {
            label299: {
               label269: {
                  L(var32, var37, var43, var44, var50);
                  var17.get(var26);
                  var26.position(var26.position() + 64);
                  var18.get(var26);
                  if (var1 == 0) {
                     var26.position(var26.position() + 64);
                     if (var5 == null) {
                        break label269;
                     }

                     var5.E(var26, var16.pos, var10, (boolean)(var6 != 0));
                  }

                  if (var1 == 0) {
                     break label299;
                  }
               }

               int var27 = 0;

               while (var27 < 100) {
                  if (var1 != 0) {
                     break label271;
                  }

                  var26.putLong(0L);
                  var27++;
                  if (var1 != 0) {
                     break;
                  }
               }
            }

            L(var26, (float)var16.pos.x, (float)var16.pos.y, (float)var16.pos.z, 0.0F);
            var26.flip();
         }

         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(N.slice(), var26);
         if (var1 != 0) {
            return;
         }
      } catch (Throwable var29) {
         if (var1 == 0 && var25 != null) {
            try {
               var25.close();
            } catch (Throwable var28) {
               var29.addSuppressed(var28);
            }
         }

         throw var29;
      }

      if (var25 != null) {
         var25.close();
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void z() {
      int var0 = w;
      boolean var10000 = H();
      if (var0 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = m(sx.T());
      }

      if (var0 != 0) {
         try {
            m = var10000;
            c(Q);
         } catch (RuntimeException var2) {
            d("capture-water-scene", var2);
         }
      } else if (var10000) {
         label25:
         try {
            c.L(Minecraft.getInstance().gameRenderer.mainRenderTarget());
            var10000 = true;
            break label25;
         } catch (RuntimeException var3) {
            d("capture-water-scene", var3);
         }
      }
   }

   private static void s() {
      Object var5;
      label33: {
         int var10000 = w;
         sn var1 = sn.A();
         int var0 = var10000;
         boolean var4 = T();
         if (var0 == 0) {
            if (!var4) {
               return;
            }

            var5 = var1;
            if (var0 != 0) {
               break label33;
            }

            var4 = m(var1);
         }

         if (!var4) {
            return;
         }

         var5 = var1.y.getValue();
      }

      if ((Boolean)var5) {
         try {
            RenderTarget var2 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            c.L(var2);
            m = true;
            c(Q);
            U(W, var2);
         } catch (RuntimeException var3) {
            d("wet-reflection", var3);
         }
      }
   }

   private static void r() {
      Object var5;
      label35: {
         int var10000 = w;
         sx var1 = sx.T();
         int var0 = var10000;
         boolean var4 = H();
         if (var0 == 0) {
            if (!var4) {
               return;
            }

            var5 = var1;
            if (var0 != 0) {
               break label35;
            }

            var4 = m(var1);
         }

         if (!var4) {
            return;
         }

         var5 = var1.e.getValue();
      }

      if ((Boolean)var5 && Q.cameraRenderState.fogType == FogType.WATER) {
         try {
            RenderTarget var2 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            c.L(var2);
            m = true;
            c(Q);
            U(E, var2);
         } catch (RuntimeException var3) {
            d("underwater", var3);
         }
      }
   }

   private static void U(RenderPipeline var0, RenderTarget var1) {
      com.mojang.renderpearl.api.commands.RenderPass var9 = null;
      int var10000 = w;
      CommandEncoder var3 = RenderSystem.getDevice().createCommandEncoder();
      int var2 = var10000;
      RenderPass var4 = var3.createRenderPass(() -> "Larp " + var0.getLocation(), var1.getColorTextureView(), Optional.empty());

      label38: {
         try {
            var9 = var4;
            if (var2 != 0) {
               break label38;
            }

            k_.x(var4, var0);
            var4.setUniform("LarpMaterial", N.slice());
            k_.Q(var4, "SceneColor", c.O, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            k_.Q(var4, "SceneDepth", c.V, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var4.draw(3, 1, 0, 0);
         } catch (Throwable var8) {
            if (var2 == 0 && var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (var4 == null) {
            return;
         }

         var9 = var4;
      }

      var9.close();
   }

   static GpuBuffer r$GpuBuffer() {
      return N;
   }

   static GpuTextureView j$GpuTextureView() {
      return c.O;
   }

   static GpuTextureView K() {
      return c.V;
   }

   static LevelRenderState d$LevelRenderState() {
      return Q;
   }

   static void I() {
      c.L(Minecraft.getInstance().gameRenderer.mainRenderTarget());
      m = true;
      c(Q);
   }

   private static RenderPipeline u(String var0) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(K("pipeline/larp_material/" + var0))
         .withVertexShader(K("post/fullscreen"))
         .withFragmentShader(K("larp_material/" + var0))
         .withBindGroupLayout(
            BindGroupLayout.builder()
               .withUniform("LarpMaterial", UniformType.UNIFORM_BUFFER)
               .withUniform("SceneColor", k_.D)
               .withUniform("SceneDepth", k_.D)
               .build()
         )
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withCull(false)
         .build();
   }

   private static void L(ByteBuffer var0, float var1, float var2, float var3, float var4) {
      var0.putFloat(var1).putFloat(var2).putFloat(var3).putFloat(var4);
   }

   private static Identifier K(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   private static void d(String var0, RuntimeException var1) {
      X = true;
      b();
      o();
      gw.F(a(1931, 1783), "stage=" + var0 + "; restored vanilla terrain; retry after resource reload", var1);
   }

   public static void b() {
      int var0 = w;
      m = false;
      M = false;
      if (var0 == 0) {
         if (N != null) {
            N.close();
            N = null;
         }

         c.D();
         ki.o();
      }
   }

   public static void k() {
      ss.Y();
      b();
      Q = null;
      T = null;
      t = 0.0;
      B = pt.S();
   }

   private mo() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class v {
      private GpuTexture u;
      private GpuTexture M;
      private GpuTextureView O;
      private GpuTextureView V;
      private static  String[] a;
      private static  String[] b;

      private void L(RenderTarget var1) {
         label44: {
            mo.v var6;
            label46: {
               int var2 = mo.w;
               GpuTexture var10000 = var1.getDepthTexture();
               if (var2 == 0) {
                  if (var10000 == null) {
                     throw new IllegalStateException("Terrain target has no depth texture");
                  }

                  var6 = this;
                  if (var2 != 0) {
                     break label46;
                  }

                  var10000 = this.u;
               }

               if (var10000 != null) {
                  var6 = this;
                  if (var2 != 0) {
                     break label46;
                  }

                  if (this.u.getWidth(0) == var1.width) {
                     var6 = this;
                     if (var2 != 0) {
                        break label46;
                     }

                     if (this.u.getHeight(0) == var1.height) {
                        var6 = this;
                        if (var2 != 0) {
                           break label46;
                        }

                        if (this.u.getFormat() == var1.getColorTexture().getFormat()) {
                           var6 = this;
                           if (var2 != 0) {
                              break label46;
                           }

                           if (this.M.getFormat() == var1.getDepthTexture().getFormat()) {
                              break label44;
                           }
                        }
                     }
                  }
               }

               var6 = this;
            }

            var6.D();
            GpuDevice var3 = RenderSystem.getDevice();
            byte var4 = 5;
            this.u = var3.createTexture("Larp material scene", var4, var1.getColorTexture().getFormat(), var1.width, var1.height, 1, 1);
            this.M = var3.createTexture("Larp material depth", var4, var1.getDepthTexture().getFormat(), var1.width, var1.height, 1, 1);
            this.O = var3.createTextureView(this.u);
            this.V = var3.createTextureView(this.M);
         }

         CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
         var5.copyTextureToTexture(var1.getColorTexture(), this.u, 0, 0, 0, 0, 0, var1.width, var1.height);
         var5.copyTextureToTexture(var1.getDepthTexture(), this.M, 0, 0, 0, 0, 0, var1.width, var1.height);
      }

      private void D() {
         int var1 = mo.w;
         mo.v var10000 = this;
         if (var1 == 0) {
            if (this.O != null) {
               this.O.close();
               this.O = null;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.V != null) {
               this.V.close();
               this.V = null;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.u != null) {
               this.u.close();
               this.u = null;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.M == null) {
               return;
            }

            this.M.close();
            var10000 = this;
         }

         var10000.M = null;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
