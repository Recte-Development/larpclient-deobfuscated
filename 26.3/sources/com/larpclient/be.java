package com.larpclient;

import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;

public final class be {
   public static final String D = "Bitcoin";
   public static final double V = 0.6;
   public static final double k = 1.6;
   public static final int z = -552166;
   private static  String h;
   private static  RenderPipeline l;
   public static  List<be.s> e;
   private static q.z c;
   private static long B;
   private static long O;
   private static  String[] a;
   private static  String[] b;

   private static Identifier C(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   private static be.s K(String var0, String var1, double var2, int var4) {
      return new be.s(
         var0,
         var1,
         var2,
         var4,
         RenderType.create(
            "larp_" + var1 + "_pet", RenderSetup.builder(l).withTexture("Sampler0", C("models/pets/" + var1 + "/albedo.png")).createRenderSetup()
         ),
         var0 + " triangles"
      );
   }

   public static be.s l(String var0) {
      be.s var4 = null;
      int var10000 = gw.v;
      Iterator var2 = e.iterator();
      int var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            be.s var3 = (be.s)var2.next();
            var4 = var3;
            if (var1 != 0) {
               break;
            }

            if (var3.style().equals(var0)) {
               var4 = var3;
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         return null;
      }

      return var4;
   }

   public static boolean h() {
      int var0 = gw.v;
      if (c != null) {
         long var1;
         int var10000 = (var1 = B - bk.U) == 0L ? 0 : (var1 < 0L ? -1 : 1);
         if (var0 != 0) {
            return com.larpclient.DecompiledValues.bool(var10000);
         }

         if ((var10000 == 0)) {
            return true;
         }
      }

      return false;
   }

   public static void r() {
      int var0 = gw.v;
      if (!h()) {
         c = null;
         ResourceManager var1 = Minecraft.getInstance().getResourceManager();

         try {
            InputStream var2 = var1.getResourceOrThrow(C("models/pets/bitcoin/mesh.bin")).open();

            try {
               for (be.s var4 : e) {
                  var1.getResourceOrThrow(C("models/pets/" + var4.folder() + "/albedo.png"));
                  if (var0 != 0) {
                     break;
                  }
               }

               q.z var8 = q.R(var2);
               bg.V(l);
               if (var0 != 0) {
                  return;
               }

               c = var8;
               B = bk.U;
               gw.a(a(-15325, 454), "Crypto coins ready: {} faces, {} triangles, resource generation {}", e.size(), c.triangles(), B);
            } catch (Throwable var6) {
               if (var0 == 0 && var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var2 != null) {
               var2.close();
            }
         } catch (IOException var7) {
            throw new IllegalStateException("Crypto coin asset load failed; reload resources to retry", var7);
         }
      }
   }

   public static boolean y(String var0) {
      int var1 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(h()));
      if (var1 == 0) {
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            return true;
         }

         long var4;
         var10000 = (var4 = O - bk.U) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      }

      if (var1 != 0) {
         return com.larpclient.DecompiledValues.bool(var10000);
      }

      if ((var10000 == 0)) {
         return false;
      }

      try {
         r();
         return true;
      } catch (RuntimeException var3) {
         O = bk.U;
         gw.F(var0, "Crypto coins unavailable; using fallback until resource reload", var3);
         return false;
      }
   }

   public static q.z B() {
      return h() ? c : null;
   }

   public static void p(sd var0, be.s var1, Matrix4f var2) {
      if (h()) {
         var0.v(var1.type(), var2, c.vertices(), c.colors());
         q2.U(var1.profile(), c.triangles());
      }
   }

   public static void i(sd var0, be.s var1, Vec3 var2, Quaternionfc var3, float var4) {
      if (h()) {
         var0.U(var1.type(), var2, var3, var4, c.vertices(), c.colors());
         q2.U(var1.profile(), c.triangles());
      }
   }

   private be() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record s(String style, String folder, double scale, int spark, RenderType type, String profile) {
   }
}
