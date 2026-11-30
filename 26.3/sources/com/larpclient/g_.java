package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
public final class g_ extends gc {
   public static  Identifier U;
   public static  Identifier m;
   private final String V;
   private static  String[] a;
   private static  String[] b;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static g_.p V(Path var0) {
      boolean var2 = true;
      int var1 = gw.v;
      Path var10000 = var0;
      if (var1 != 0) {
         try {
            if (var1 == 0) {
               if (Files.isSymbolicLink(var10000)) {
                  throw new IOException("Unsafe startup appearance preferences");
               }

               var10000 = var0;
            }

            if (var1 == 0) {
               if (Files.size(var10000) > 131072L) {
                  throw new IOException("Unsafe startup appearance preferences");
               }

               var10000 = var0;
            }

            JsonObject var3 = JsonParser.parseString(Files.readString(var10000)).getAsJsonObject();
            JsonElement var4 = var3.get("motion");
            JsonElement var7 = var4;
            if (var1 == 0) {
               if (var4 == null) {
                  return new g_.p(var2);
               }

               var7 = var4;
            }

            if (var1 == 0) {
               if (!var7.isJsonPrimitive()) {
                  return new g_.p(var2);
               }

               var7 = var4;
            }

            Object var8 = var7.getAsJsonPrimitive();
            if (var1 == 0) {
               if (!var8.isBoolean()) {
                  return new g_.p(var2);
               }

               var8 = var4;
            }

            var2 = var8.getAsBoolean();
            return new g_.p(var2);
         } catch (IOException | RuntimeException var6) {
            LoggerFactory.getLogger("Larp/Startup").warn("Startup motion preferences unavailable; using default motion", var6);
            return new g_.p(var2);
         }
      } else {
         if (!Files.exists(var0)) {
            return new g_.p(var2);
         }

         label49:
         try {
            var10000 = var0;
            break label49;
         } catch (IOException | RuntimeException var5) {
            LoggerFactory.getLogger("Larp/Startup").warn("Startup motion preferences unavailable; using default motion", var5);
            return new g_.p(var2);
         }
      }
   }

   public g_() {
      this(U, "textures/gui/logo-hd.png", true);
   }

   public g_(Identifier var1, String var2) {
      this(var1, var2, false);
   }

   private g_(Identifier var1, String var2, boolean var3) {
      super(var1, var3);
      this.V = "/assets/larp-client/" + var2;
   }

   @Override
   public TextureContents loadContents(ResourceManager var1) throws IOException {
      int var10000 = gw.v;
      InputStream var3 = g_.class.getResourceAsStream(this.V);
      int var2 = var10000;

      TextureContents var4;
      try {
         if (var3 == null) {
            throw new IOException("Missing startup asset: " + this.V);
         }

         var4 = new TextureContents(NativeImage.read(var3), new TextureMetadataSection(true, true, MipmapStrategy.MEAN, 0.0F));
      } catch (Throwable var7) {
         if (var2 == 0 && var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      InputStream var8 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var4;
         }

         var8 = var3;
      }

      var8.close();
      return var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record p(boolean motion) {
   }

   // Optional native API unavailable in the keyless compile classpath.
   public static class LoggerFactory { public static Logger getLogger(Object... args) { return new Logger(); } }
public static class Logger {public void warn(Object... args){} public void info(Object... args){}}
}
