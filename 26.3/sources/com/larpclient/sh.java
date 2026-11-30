package com.larpclient;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.AddressMode;
import com.mojang.renderpearl.api.textures.FilterMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.texture.AbstractTexture;

public final class sh extends AbstractTexture {
   public static final int c = 4096;
   private final int r;
   private final int d;
   private static  String a;

   public sh(String var1, List<NativeImage> var2) {
      int var10000 = gw.v;
      super();
      int var3 = var10000;
      Object var8 = var2;
      if (var3 == 0) {
         if (var2.isEmpty()) {
            throw new IllegalArgumentException(a);
         }

         var8 = var2.getFirst();
      }

      NativeImage var4 = (NativeImage)var8;
      this.r = var4.getWidth();
      this.d = var4.getHeight();
      GpuDevice var5 = RenderSystem.getDevice();
      this.texture = var5.createTexture(() -> var1, 5, GpuFormat.RGBA8_UNORM, this.r, this.d, 1, var2.size());
      this.textureView = var5.createTextureView(this.texture);
      CommandEncoder var6 = var5.createCommandEncoder();
      int var7 = 0;

      while (true) {
         if (var7 < var2.size()) {
            var6.writeToTexture(this.texture, (NativeImage)var2.get(var7), var7, 0, 0, 0);
            if (var3 != 0) {
               break;
            }

            var7++;
            if (var3 == 0) {
               continue;
            }
         }

         this.sampler = RenderSystem.getSamplerCache()
            .getSampler(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, true);
         break;
      }
   }

   public int G() {
      return this.r;
   }

   public int m() {
      return this.d;
   }

   public static List<NativeImage> s(NativeImage var0) {
      ArrayList var2 = new ArrayList();
      NativeImage var3 = var0;
      int var1 = gw.v;

      try {
         int var4 = Math.max(var0.getWidth(), var0.getHeight());
         label42:
         if (var1 == 0) {
            if (var4 > 4096) {
               double var5 = 4096.0 / var4;
               int var7 = Math.max(1, (int)Math.round(var0.getWidth() * var5));
               int var8 = Math.max(1, (int)Math.round(var0.getHeight() * var5));
               NativeImage var9 = new NativeImage(var7, var8, false);
               var2.add(var9);
               var0.resizeSubRectTo(0, 0, var0.getWidth(), var0.getHeight(), var9);
               var0.close();
               if (var1 == 0) {
                  break label42;
               }
            }

            var2.add(var0);
         }

         var3 = null;
         NativeImage var11 = (NativeImage)var2.getFirst();
         int var6 = v(var11.getWidth(), var11.getHeight());
         int var12 = 1;

         ArrayList var10000;
         while (true) {
            if (var12 < var6) {
               var10000 = var2;
               if (var1 != 0) {
                  break;
               }

               var2.add(gc.M((NativeImage)var2.getLast()));
               var12++;
               if (var1 == 0) {
                  continue;
               }
            }

            var10000 = var2;
            break;
         }

         return var10000;
      } catch (RuntimeException var10) {
         if (var1 == 0) {
            if (var3 != null) {
               var3.close();
            }

            L(var2);
         }

         throw var10;
      }
   }

   public static int v(int var0, int var1) {
      return 32 - Integer.numberOfLeadingZeros(Math.max(1, Math.min(var0, var1)));
   }

   public static void L(List<NativeImage> var0) {
      int var10000 = gw.v;
      Iterator var2 = var0.iterator();
      int var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            NativeImage var3 = (NativeImage)var2.next();
            var3.close();
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var0.clear();
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
