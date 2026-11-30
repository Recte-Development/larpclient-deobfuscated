package com.larpclient;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Base64;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public final class mw {
   private static  String[] a;
   private static  String[] b;

   public static NativeImage k(String var0, boolean var1) throws IOException {
      boolean var2 = h2.B;
      String var10000 = var0;
      if (!var2) {
         if (var0.isEmpty()) {
            return null;
         }

         var10000 = var0;
      }

      if (var10000.length() > 175000) {
         throw new IOException("PNG exceeds 128 KiB");
      }

      byte[] var3 = Base64.getDecoder().decode(var0);
      C(var3, var1);
      return NativeImage.read(new ByteArrayInputStream(var3));
   }

   public static void C(byte[] var0, boolean var1) throws IOException {
      boolean var2;
      byte[] var6;
      label105: {
         var2 = h2.B;
         int var10000 = var0.length;
         if (!var2) {
            if (var10000 < 33) {
               throw new IOException("PNG must be at most 128 KiB");
            }

            var6 = var0;
            if (var2) {
               break label105;
            }

            var10000 = var0.length;
         }

         if (var10000 > 131072) {
            throw new IOException("PNG must be at most 128 KiB");
         }

         var6 = var0;
      }

      ByteBuffer var3 = ByteBuffer.wrap(var6);
      ByteBuffer var7 = var3;
      if (!var2) {
         if (var3.getLong() != -8552249625308161526L) {
            throw new IOException("Expected PNG");
         }

         var7 = var3;
      }

      if (!var2) {
         if (var7.getInt() != 13) {
            throw new IOException("Expected PNG");
         }

         var7 = var3;
      }

      if (!var2) {
         if (var7.getInt() != 1229472850) {
            throw new IOException("Expected PNG");
         }

         var7 = var3;
      }

      int var4 = var7.getInt();
      int var5 = var3.getInt();
      int var8 = (var1 ? 1 : 0);
      if (!var2) {
         if ((var1 ? 1 : 0) != 0) {
            int var9 = var4;
            if (!var2) {
               if (var4 != 64) {
                  throw new IOException((var1 ? 1 : 0) != 0 ? "Skin must be 64x64 PNG" : "Cape must be 64x32, 128x64, 256x128 or 512x256 PNG");
               }

               var9 = var5;
            }

            if (var9 == 64) {
               return;
            }

            throw new IOException((var1 ? 1 : 0) != 0 ? "Skin must be 64x64 PNG" : "Cape must be 64x32, 128x64, 256x128 or 512x256 PNG");
         }

         var8 = var4;
      }

      if (!var2) {
         if (var8 < 64) {
            throw new IOException((var1 ? 1 : 0) != 0 ? "Skin must be 64x64 PNG" : "Cape must be 64x32, 128x64, 256x128 or 512x256 PNG");
         }

         var8 = var4;
      }

      if (!var2) {
         if (var8 > 512) {
            throw new IOException((var1 ? 1 : 0) != 0 ? "Skin must be 64x64 PNG" : "Cape must be 64x32, 128x64, 256x128 or 512x256 PNG");
         }

         var8 = var5 * 2;
      }

      if (!var2) {
         if (var8 != var4) {
            throw new IOException((var1 ? 1 : 0) != 0 ? "Skin must be 64x64 PNG" : "Cape must be 64x32, 128x64, 256x128 or 512x256 PNG");
         }

         var8 = var4 & var4 - 1;
      }

      if (var8 != 0) {
         throw new IOException((var1 ? 1 : 0) != 0 ? "Skin must be 64x64 PNG" : "Cape must be 64x32, 128x64, 256x128 or 512x256 PNG");
      }
   }

   public static Identifier N(String var0, NativeImage var1) {
      if (var1 == null) {
         return null;
      }

      Identifier var2 = Identifier.fromNamespaceAndPath("larp-client", "appearance/" + var0);
      Minecraft.getInstance().getTextureManager().register(var2, new DynamicTexture(var2::toString, var1));
      return var2;
   }

   public static void h(Identifier var0) {
      if (var0 != null) {
         Minecraft.getInstance().getTextureManager().release(var0);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
