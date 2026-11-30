package com.larpclient;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SkinTextureDownloader;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

public final class gl {
   private static final long w = 30000000000L;
   private static Map<String, CompletableFuture<Texture>> I;
   private static Map<String, Long> Z;
   private static SkinTextureDownloader W;
   private static  String[] a;
   private static  String[] b;

   public static CompletableFuture<Texture> I(g9.f var0) {
      boolean var1;
      label38: {
         boolean var10000 = h2.B;
         CompletableFuture var2 = I.get(var0.hash());
         var1 = var10000;
         CompletableFuture var7 = var2;
         if (!var1) {
            if (var2 == null) {
               break label38;
            }

            var7 = var2;
         }

         if (var1) {
            return var7;
         }

         if (!var7.isCompletedExceptionally() || !d(var0)) {
            return var2;
         }
      }

      Minecraft var3;
      label21: {
         var3 = Minecraft.getInstance();
         SkinTextureDownloader var8 = W;
         if (!var1) {
            if (W != null) {
               break label21;
            }

            var8 = new SkinTextureDownloader(var3.getProxy(), var3.getTextureManager(), var3);
         }

         W = var8;
      }

      Identifier var4 = Identifier.fromNamespaceAndPath("larp-client", "capes/" + var0.hash());
      Path var5 = var3.gameDirectory.toPath().resolve("config/larp-client/capes").resolve(var0.hash() + ".png");
      gw.a("Capes", "Loading {} from cache or {}", var0.label(), var0.url());
      CompletableFuture var6 = W.downloadAndRegisterSkin(var4, var5, var0.url(), false).whenCompleteAsync((var2x, var3x) -> {
         if (var3x != null) {
            l(var0, var5, var3x);
         }
      }, var3);
      I.put(var0.hash(), var6);
      Z.remove(var0.hash());
      return var6;
   }

   public static Texture w(g9.f var0) {
      boolean var10000 = h2.B;
      CompletableFuture var2 = I(var0);
      boolean var1 = var10000;
      CompletableFuture var3 = var2;
      if (!var1) {
         if (!var2.isDone()) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return (Texture)var3;
      } else {
         return !var3.isCompletedExceptionally() ? (Texture)var2.join() : null;
      }
   }

   private static boolean d(g9.f var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(h2.B));
      Long var2 = Z.get(var0.hash());
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      if (var2 != null) {
         long var4;
         var10000 = (var4 = System.nanoTime() - var2 - 30000000000L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         if (var1) {
            return com.larpclient.DecompiledValues.bool(var10000);
         }

         if (var10000 < 0) {
            return false;
         }
      }

      return true;
   }

   private static void l(g9.f var0, Path var1, Throwable var2) {
      Z.put(var0.hash(), System.nanoTime());
      CompletableFuture.runAsync(() -> {
         try {
            Files.deleteIfExists(var1);
         } catch (Exception var2x) {
         }
      }, Util.nonCriticalIoPool().forName("larpCapeCache"));
      gw.f("Capes", "Download or decode failed for " + var0.label() + "; retrying", var2);
   }

   private gl() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
