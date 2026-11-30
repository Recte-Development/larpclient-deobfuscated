package com.larpclient;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class bg {
   public static  RenderPipeline t;
   public static  RenderPipeline y;
   public static  RenderPipeline D;
   public static  RenderPipeline Q;
   public static  RenderPipeline s;
   public static  RenderPipeline f;
   public static  RenderPipeline Y;
   public static  RenderPipeline V;
   private static  String[] a;
   private static  String[] b;

   private static RenderPipeline d() {
      Builder var0 = BindGroupLayout.builder().withUniform("Source", k_.D).withUniform("PanelParameters", UniformType.UNIFORM_BUFFER);
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.fromNamespaceAndPath("larp-client", "blur_panel"))
         .withVertexShader(Identifier.fromNamespaceAndPath("larp-client", "post/fullscreen"))
         .withFragmentShader(Identifier.fromNamespaceAndPath("larp-client", "post/blur_panel"))
         .withBindGroupLayout(var0.build())
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
   }

   private static RenderPipeline v(String var0, String var1, boolean var2) {
      Builder var3 = BindGroupLayout.builder().withUniform("Source", k_.D);
      if (!var1.equals("copy")) {
         var3.withUniform("PostParameters", UniformType.UNIFORM_BUFFER);
      }

      return RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.fromNamespaceAndPath("larp-client", var0))
         .withVertexShader(Identifier.fromNamespaceAndPath("larp-client", "post/fullscreen"))
         .withFragmentShader(Identifier.fromNamespaceAndPath("larp-client", "post/" + var1))
         .withBindGroupLayout(var3.build())
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withColorTargetState(var2 ? new ColorTargetState(BlendFunction.ADDITIVE) : ColorTargetState.DEFAULT)
         .withCull(false)
         .build();
   }

   public static void V(RenderPipeline var0) {
      if (!k_.D(var0, null)) {
         throw new IllegalStateException(
            "Pipeline " + var0.getLocation() + " failed; shader=" + k_.L(var0) + "; diagnostics=" + RenderSystem.getDevice().getLastDebugMessages()
         );
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
