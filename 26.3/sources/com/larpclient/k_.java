package com.larpclient;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.ShaderSource;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline.Pending;
import com.mojang.renderpearl.api.pipeline.ShaderSource.CachedIncludeSource;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.lang.reflect.Field;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.BiFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public final class k_ {
   public static  UniformType D;
   private static Map<RenderPipeline, CompiledRenderPipeline> H;
   private static  String[] a;
   private static  String[] b;

   public static void Q(RenderPass var0, String var1, GpuTextureView var2, GpuSampler var3) {
      var0.setUniform(var1, var2, var3);
   }

   public static CompiledRenderPipeline a(RenderPipeline var0) {
      int var10000 = gw.v;
      CompiledRenderPipeline var2 = H.get(var0);
      int var1 = var10000;
      CompiledRenderPipeline var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return RenderSystem.getCompiledPipeline(var0);
         }

         var3 = var2;
      }

      if (var1 != 0) {
         return var3;
      } else {
         return !var3.isClosed() ? var2 : RenderSystem.getCompiledPipeline(var0);
      }
   }

   public static boolean D(RenderPipeline var0, @Nullable ShaderSource var1) {
      int var2 = gw.v;
      Object var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            return RenderSystem.getCompiledPipelineNullable(var0) != null;
         }

         var10000 = RenderSystem.getDevice().compilePipeline(var0, var1, Runnable::run).join();
      }

      CompiledRenderPipeline var3 = ((Pending)var10000).finishCompile();
      CompiledRenderPipeline var5 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return false;
         }

         var5 = H.put(var0, var3);
      }

      CompiledRenderPipeline var4 = var5;
      var5 = var4;
      if (var2 == 0) {
         if (var4 == null) {
            return true;
         }

         var5 = var4;
      }

      if (var2 == 0) {
         if (var5 == var3) {
            return true;
         }

         var5 = var4;
      }

      var5.close();
      return true;
   }

   public static void x(RenderPass var0, RenderPipeline var1) {
      var0.setPipeline(a(var1));
   }

   public static Identifier x(RenderPipeline var0) {
      return (Identifier)var0.getShaders().get(ShaderType.VERTEX);
   }

   public static Identifier L(RenderPipeline var0) {
      return (Identifier)var0.getShaders().get(ShaderType.FRAGMENT);
   }

   public static void V(PreparedRenderType var0, ExecuteInfo var1) {
      int var10000 = gw.v;
      RenderTarget var3 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      int var2 = var10000;
      boolean var4 = var0.pipeline().getDepthStencilState() != null;
      RenderPass var5 = RenderSystem.getDevice()
         .createCommandEncoder()
         .createRenderPass(
            () -> "Larp immediate " + var0.name(),
            var3.getColorTextureView(),
            Optional.empty(),
            var4 ? var3.getDepthTextureView() : null,
            OptionalDouble.empty()
         );

      try {
         var0.drawFromBuffer(var1, var5);
         if (var2 != 0) {
            return;
         }
      } catch (Throwable var9) {
         if (var2 == 0 && var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   public static TextureTarget p(String var0, int var1, int var2, boolean var3, GpuFormat var4) {
      return new TextureTarget(var0, var1, var2, var4, var3 ? GpuFormat.D32_FLOAT : null);
   }

   public static ShaderSource l() {
      try {
         ShaderManager var0 = Minecraft.getInstance().getShaderManager();
         Field var1 = ShaderManager.class.getDeclaredField(a(25077, 16598));
         var1.setAccessible(true);
         Object var2 = var1.get(var0);
         Field var3 = var2.getClass().getDeclaredField(a(25078, -28840));
         var3.setAccessible(true);
         return (ShaderSource)var3.get(var2);
      } catch (ReflectiveOperationException var4) {
         throw new IllegalStateException(a(25079, 22299), var4);
      }
   }

   public static ShaderSource u(final BiFunction<Identifier, ShaderType, String> var0) {
      final ShaderSource var1 = l();
      return new ShaderSource() {
         public @Nullable String getShader(Identifier var1x, ShaderType var2) {
            return (String)var0.apply(var1x, var2);
         }

         public @Nullable CachedIncludeSource getInclude(Identifier var1x) {
            return var1.getInclude(var1x);
         }

         public void close() {
         }
      };
   }

   public static List<ColorTargetState> Q(RenderPipeline var0) {
      return var0.getColorTargetStates();
   }

   public static List<VertexFormat> o(RenderPipeline var0) {
      return var0.getVertexFormatBindings();
   }

   public static PreparedRenderType v(PreparedRenderType var0, RenderPipeline var1) {
      return new PreparedRenderType(var0.name(), var1, null, var0.dynamicTransforms(), var0.scissorState(), var0.textures());
   }

   public static RenderTarget Y(PreparedRenderType var0) {
      return Minecraft.getInstance().gameRenderer.mainRenderTarget();
   }

   public static String y() {
      return RenderSystem.getBackendDescription();
   }

   public static boolean H(RenderTarget var0) {
      return var0.hasDepth();
   }

   private k_() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
