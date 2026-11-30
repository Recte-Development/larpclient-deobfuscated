package com.larpclient;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.ShaderSource;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public final class m8 {
   static Identifier K;
   private static  Pattern y;
   private static  Pattern b;
   private static  List<String> E;
   private static  List<String> A;
   private static  List<String> f;
   private static final int O = 600;
   private static IdentityHashMap<RenderPipeline, m8.y> p;
   private static  List<RenderPipeline> r;
   private static boolean i;
   private static int H;
   private static int V;
   private static volatile boolean z;
   private static volatile boolean h;
   private static  String[] a;
   private static  String[] c;

   static boolean K() {
      int var0 = mo.w;
      boolean var10000 = FabricLoader.getInstance().isModLoaded("iris");
      if (var0 == 0) {
         if (var10000) {
            return false;
         }

         var10000 = v().startsWith("0.9.");
      }

      return var0 != 0 ? var10000 : var10000;
   }

   static String v() {
      return FabricLoader.getInstance().getModContainer("sodium").map(var0 -> var0.getMetadata().getVersion().getFriendlyString()).orElse("");
   }

   static void k() {
      i = true;
   }

   static boolean R() {
      int var0 = mo.w;
      int var10000 = (i ? 1 : 0);
      if (var0 == 0) {
         if (i) {
            return false;
         }

         var10000 = H;
      }

      return (boolean)(var0 != 0 ? (var10000 != 0) : var10000 >= 600);
   }

   static boolean p() {
      return h;
   }

   static boolean D() {
      int var0 = mo.w;
      int var10000 = (z ? 1 : 0);
      if (var0 == 0) {
         if (z) {
            return false;
         }

         var10000 = V;
      }

      return (boolean)(var0 != 0 ? (var10000 != 0) : var10000 >= 600);
   }

   static void K(boolean var0) {
      int var1;
      int var10000;
      var1 = mo.w;
      var10000 = (i ? 1 : 0);
      label37:
      if (var1 == 0) {
         if (!i) {
            var10000 = H;
            if (var1 != 0) {
               break label37;
            }

            if (++H == 600) {
               gw.b("TerrainMaterials", "Sodium {} drew no terrain through the terrain material hook in {} frames; keeping Sodium output", v(), 600);
            }
         }

         var10000 = (var0 ? 1 : 0);
      }

      if (var1 == 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = (z ? 1 : 0);
      }

      if (var1 == 0) {
         if (var10000 != 0) {
            return;
         }

         var10000 = ++V;
      }

      if (var10000 == 600) {
         gw.b("TerrainMaterials", "Sodium {} built no chunk mesh through the Snow Ground hook in {} frames; Snow Ground keeps Sodium output", v(), 600);
      }
   }

   static RenderPipeline R(RenderPipeline var0) {
      int var1 = mo.w;
      m8.y var10000 = var0;
      if (var1 == 0) {
         if (V(var0)) {
            return var0;
         }

         var10000 = p.get(var0);
      }

      m8.y var2 = var10000;
      var10000 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            List var4 = r;
            RenderPipeline var10001 = var0;
            if (var1 == 0) {
               if (r.contains(var0)) {
                  return var0;
               }

               var4 = r;
               var10001 = var0;
            }

            var4.add(var10001);
            return var0;
         }

         var10000 = var2;
      }

      return var10000.pipeline();
   }

   static boolean s(RenderPipeline var0) {
      int var10000 = mo.w;
      Iterator var2 = p.values().iterator();
      int var1 = var10000;

      while (var2.hasNext()) {
         m8.y var3 = (m8.y)var2.next();
         if (var3.pipeline() == var0) {
            return true;
         }

         if (var1 != 0) {
            break;
         }
      }

      return false;
   }

   static void y() {
      int var10000 = mo.w;
      Iterator var1 = r.iterator();
      int var0 = var10000;

      while (true) {
         if (var1.hasNext()) {
            RenderPipeline var2 = (RenderPipeline)var1.next();
            m8.y var3 = T(var2);
            m(var3);
            p.put(var2, var3);
            if (var0 != 0) {
               break;
            }

            gw.C("TerrainMaterials", "Wet Ground and Snow Ground draw Sodium pass {} through {}", var2.getLocation(), var3.pipeline().getLocation());
            if (var0 == 0) {
               continue;
            }
         }

         r.clear();
         break;
      }

      for (m8.y var5 : p.values()) {
         m(var5);
         if (var0 != 0) {
            break;
         }
      }
   }

   public static void k(Object var0) {
      W(var0, null);
   }

   public static void W(Object var0, Object var1) {
      java.lang.Object var8 = null;
      int var2 = mo.w;
      boolean var10000 = h;
      if (var2 == 0) {
         if (h) {
            return;
         }

         var10000 = km.D();
      }

      if (var10000) {
         try {
            var8 = var1;
            label44:
            if (var2 == 0) {
               if (var1 != null) {
                  var8 = m8.d.z;
                  if (var2 != 0) {
                     break label44;
                  }

                  if ((Boolean)m8.d.z.invoke(var1)) {
                     return;
                  }
               }

               var8 = m8.d.q.get(var0);
            }

            for (Object var6 : (Object[])var8) {
               m8.d.a.setInt(var6, km.Z(m8.d.a.getInt(var6), m8.d.t.getFloat(var6), m8.d.s.getFloat(var6), m8.d.J.getFloat(var6)));
               if (var2 != 0) {
                  return;
               }

               if (var2 != 0) {
                  break;
               }
            }

            if (!z) {
               z();
            }
         } catch (ReflectiveOperationException | RuntimeException | LinkageError var7) {
            O(var7);
         }
      }
   }

   private static synchronized void z() {
      int var0 = mo.w;
      boolean var10000 = z;
      if (var0 == 0) {
         if (z) {
            return;
         }

         var10000 = true;
      }

      z = var10000;
      gw.C("TerrainMaterials", "Snow Ground tags Sodium {} chunk meshes; relief follows block corners without subdivision", v());
   }

   private static synchronized void O(Throwable var0) {
      int var1 = mo.w;
      boolean var10000 = h;
      if (var1 == 0) {
         if (h) {
            return;
         }

         var10000 = true;
      }

      h = var10000;
      gw.F("TerrainMaterials", "stage=sodium-snow-mesh; Snow Ground keeps Sodium output until resource reload", var0);
      Minecraft var2 = Minecraft.getInstance();
      Minecraft var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.execute(mo::o);
   }

   static void D$V() {
      p.clear();
      r.clear();
      h = false;
   }

   public static String g(String var0, String var1, ShaderType var2) {
      int var3 = mo.w;
      if (var2 == ShaderType.VERTEX) {
         for (String var5 : A) {
            if (var3 != 0) {
               return var0;
            }

            if (!var0.contains(var5)) {
               throw new IllegalStateException("Sodium vertex chunk shader no longer provides " + var5);
            }

            if (var3 != 0) {
               break;
            }
         }
      }

      return H(var0, var1, var2, "larp_wet");
   }

   public static String H(String var0, String var1, ShaderType var2, String var3) {
      int var4 = mo.w;

      for (String var6 : var2 == ShaderType.VERTEX ? E : f) {
         if (!var0.contains(var6)) {
            throw new IllegalStateException("Sodium " + var2.getName() + " chunk shader no longer provides " + var6);
         }

         if (var4 != 0) {
            break;
         }
      }

      Matcher var10 = y.matcher(var0);
      Matcher var10000 = var10;
      if (var4 == 0) {
         if (!var10.find()) {
            throw new IllegalStateException("Sodium " + var2.getName() + " chunk shader has no main()");
         }

         var10000 = var10;
      }

      int var11 = var10000.start();
      int var7 = var10.end();
      if (var10.find()) {
         throw new IllegalStateException("Sodium " + var2.getName() + " chunk shader has more than one main()");
      }

      String var8 = var0.substring(0, var11) + var1 + "\nvoid larp_sodium_main()" + var0.substring(var7);
      if (var2 == ShaderType.VERTEX) {
         return var8;
      }

      Matcher var9 = b.matcher(var8);
      var10000 = var9;
      if (var4 == 0) {
         if (!var9.find()) {
            throw new IllegalStateException("Sodium fragment chunk shader no longer fogs color through _linearFog");
         }

         var11 = var9.start();
         var7 = var9.end();
         var10000 = var9;
      }

      if (var10000.find()) {
         throw new IllegalStateException("Sodium fragment chunk shader fogs color more than once");
      } else {
         return var8.substring(0, var11) + "fragColor = _linearFog(" + var3 + "(color)," + var8.substring(var7);
      }
   }

   private static m8.y T(RenderPipeline var0) {
      com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder var13 = null;
      ShaderSource var2 = k_.l();
      String var3 = g(u(var2.getShader(k_.x(var0), ShaderType.VERTEX), k_.x(var0)), u(var2.getShader(K, ShaderType.VERTEX), K), ShaderType.VERTEX);
      String var4 = g(u(var2.getShader(k_.L(var0), ShaderType.FRAGMENT), k_.L(var0)), u(var2.getShader(K, ShaderType.FRAGMENT), K), ShaderType.FRAGMENT);
      int var10000 = mo.w;
      Builder var5 = RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.fromNamespaceAndPath("larp-sodium", "wet_ground/" + var0.getLocation().getPath()))
         .withVertexShader(K)
         .withFragmentShader(K)
         .withCull(var0.isCull())
         .withPolygonMode(var0.getPolygonMode())
         .withPrimitiveTopology(var0.getPrimitiveTopology())
         .withDepthStencilState(Optional.ofNullable(var0.getDepthStencilState()));
      Iterator var6 = var0.getBindGroupLayouts().iterator();
      int var1 = var10000;

      BindGroupLayout var10001;
      while (true) {
         if (var6.hasNext()) {
            BindGroupLayout var7 = (BindGroupLayout)var6.next();
            var13 = var5;
            var10001 = var7;
            if (var1 != 0) {
               break;
            }

            var5.withBindGroupLayout(var7);
            if (var1 == 0) {
               continue;
            }
         }

         var13 = var5;
         var10001 = BindGroupLayout.builder().withUniform("LarpMaterial", UniformType.UNIFORM_BUFFER).build();
         break;
      }

      var13.withBindGroupLayout(var10001);
      List var9 = k_.Q(var0);
      int var10 = 0;

      while (var10 < var9.size()) {
         var5.withColorTargetState(var10, (ColorTargetState)var9.get(var10));
         var10++;
         if (var1 != 0) {
            break;
         }
      }

      List var11 = k_.o(var0);
      int var8 = 0;

      while (true) {
         if (var8 < var11.size()) {
            var5.withVertexBinding(var8, (VertexFormat)var11.get(var8));
            if (var1 != 0) {
               break;
            }

            var8++;
            if (var1 == 0) {
               continue;
            }
         }

         var0.getShaderDefines().flags().forEach(var5::withShaderDefine);
         var0.getShaderDefines().values().forEach((var1x, var2x) -> var5.withShaderDefine(var1x, Float.parseFloat(var2x)));
         break;
      }

      ShaderSource var12 = k_.u((var3x, var4x) -> !var3x.equals(K) ? var2.getShader(var3x, var4x) : (var4x == ShaderType.VERTEX ? var3 : var4));
      return new m8.y(var5.build(), var12);
   }

   static String u(String var0, Identifier var1) {
      int var2 = mo.w;
      String var10000 = var0;
      if (var2 == 0) {
         if (var0 == null) {
            throw new IllegalStateException("Shader source " + var1 + " is not loaded");
         }

         var10000 = var0;
      }

      return var10000;
   }

   private static void m(m8.y var0) {
      V(var0.pipeline(), var0.source());
   }

   static void V(RenderPipeline var0, ShaderSource var1) {
      if (!k_.D(var0, var1)) {
         throw new IllegalStateException("Pipeline " + var0.getLocation() + " failed; diagnostics=" + RenderSystem.getDevice().getLastDebugMessages());
      }
   }

   static boolean V(RenderPipeline var0) {
      int var10000 = mo.w;
      Iterator var2 = var0.getColorTargetStates().iterator();
      int var1 = var10000;

      while (var2.hasNext()) {
         label37: {
            ColorTargetState var3 = (ColorTargetState)var2.next();
            ColorTargetState var4 = var3;
            if (var1 == 0) {
               if (var3 == null) {
                  break label37;
               }

               var4 = var3;
            }

            boolean var5 = var4.blendFunction().isPresent();
            if (var1 != 0) {
               return var5;
            }

            if (var5) {
               return true;
            }
         }

         if (var1 != 0) {
            break;
         }
      }

      return false;
   }

   private m8() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class d {
      static final String b = "net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer";
      static final String i = "net.caffeinemc.mods.sodium.client.render.chunk.vertex.format.ChunkVertexEncoder$Vertex";
      static final String Z = "net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.Material";
      static Field q;
      static Field t;
      static Field s;
      static Field J;
      static Field a;
      static Method z;

      private static Field P(Class<?> var0, String var1, Class<?> var2) throws NoSuchFieldException {
         Field var3 = var0.getField(var1);
         if (var3.getType() != var2) {
            throw new NoSuchFieldException(var0.getName() + "." + var1 + " is no longer " + var2);
         } else {
            return var3;
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private record y(RenderPipeline pipeline, ShaderSource source) {
   }
}
