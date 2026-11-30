package com.larpclient;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;

public final class qu implements AutoCloseable {
   public static  boolean m;
   private static long i;
   private final Supplier<String> s;
   private final int z;
   private final int F;
   private final ArrayList<GpuBuffer> g = new ArrayList<>();
   private int l;
   private long q = -1L;
   private boolean D;
   private static  String[] a;
   private static  String[] b;

   private static boolean X() {
      try {
         return FabricLoader.getInstance().isModLoaded("vulkanmod");
      } catch (RuntimeException | LinkageError var1) {
         return false;
      }
   }

   public static void g() {
      int var0 = gw.v;
      long var1;
      int var10000 = (var1 = i++ - 0L) == 0L ? 0 : (var1 < 0L ? -1 : 1);
      if (var0 == 0) {
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            return;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(m));
      }

      if (com.larpclient.DecompiledValues.bool(var10000)) {
         gw.C("Render", "VulkanMod detected; effect buffers rewritten within a frame use separate per-frame storage");
      }
   }

   public static long m() {
      return i;
   }

   public qu(Supplier<String> var1, int var2, int var3) {
      this.s = var1;
      this.z = var2 | 8;
      this.F = var3;
   }

   public GpuBuffer k(ByteBuffer var1) {
      int var2;
      Object var4;
      label42: {
         label41: {
            label40: {
               var2 = gw.v;
               int var10000 = (com.larpclient.DecompiledValues.integer(m));
               if (var2 == 0) {
                  if (!m) {
                     break label40;
                  }

                  var4 = this;
                  if (var2 != 0) {
                     break label42;
                  }

                  long var5;
                  var10000 = (var5 = this.q - i) == 0L ? 0 : (var5 < 0L ? -1 : 1);
               }

               if ((var10000 == 0)) {
                  break label41;
               }
            }

            this.l = 0;
            this.q = i;
         }

         var4 = this;
      }

      label29:
      if (var2 == 0) {
         if (((qu)var4).l == this.g.size()) {
            var4 = this.g;
            if (var2 != 0) {
               break label29;
            }

            this.g.add(RenderSystem.getDevice().createBuffer(this.s, this.z, this.F));
            if (this.l > 0) {
               var4 = this;
               if (var2 != 0) {
                  break label29;
               }

               if (!this.D) {
                  this.D = true;
                  gw.a("Render", "{}: separate storage for repeated writes in one frame", this.s.get());
               }
            }
         }

         var4 = this.g.get(this.l++);
      }

      GpuBuffer var3 = (GpuBuffer)var4;
      RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var3.slice(), var1);
      return var3;
   }

   @Override
   public void close() {
      RuntimeException var2 = null;
      int var1 = gw.v;
      Iterator var3 = this.g.iterator();

      while (true) {
         if (var3.hasNext()) {
            GpuBuffer var4 = (GpuBuffer)var3.next();

            try {
               var4.close();
               if (var1 != 0) {
                  break;
               }
            } catch (RuntimeException var6) {
               label50: {
                  RuntimeException var10000 = var2;
                  if (var1 == 0) {
                     if (var2 == null) {
                        var2 = var6;
                        if (var1 == 0) {
                           break label50;
                        }
                     }

                     var10000 = var2;
                  }

                  var10000.addSuppressed(var6);
               }
            }

            if (var1 == 0) {
               continue;
            }
         }

         this.g.clear();
         this.l = 0;
         this.q = -1L;
         break;
      }

      RuntimeException var7 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var7 = var2;
      }

      throw var7;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
