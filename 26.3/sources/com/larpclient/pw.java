package com.larpclient;

import com.larpclient.module.Module;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.Locale;

public record pw(int mapId, String image, String fit, boolean visible) {
   public static final int MAX_PATH = 1024;
   private static  String[] a;
   private static  String[] b;

   public pw(int mapId, String image, String fit, boolean visible) {
      boolean var10000 = s2.Q;
      
      boolean var5 = var10000;
      if (mapId < 0) {
         throw new IllegalArgumentException("Map IDs are 0 or more");
      }

      String var7 = image;
      if (!var5) {
         if (image == null) {
            throw new IllegalArgumentException("Choose an image file");
         }

         var7 = image;
      }

      if (!var5) {
         if (var7.isBlank()) {
            throw new IllegalArgumentException("Choose an image file");
         }

         var7 = image;
      }

      if (!var5) {
         if (var7.length() > 1024) {
            throw new IllegalArgumentException("Choose an image file");
         }

         var7 = image;
      }

      if (!var5) {
         if (var7.codePoints().anyMatch(Character::isISOControl)) {
            throw new IllegalArgumentException("Choose an image file");
         }

         var7 = h1.a.M(fit).J;
      }

      fit = var7;
      this.mapId = mapId;
      this.image = image;
      this.fit = fit;
      this.visible = visible;
      if (Module.Z) {
         s2.Q = !var5;
      }
   }

   public pw withVisible(boolean var1) {
      return new pw(this.mapId, this.image, this.fit, var1);
   }

   public String fileName() {
      boolean var1 = s2.Q;

      try {
         Path var2 = Path.of(this.image).getFileName();
         Path var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               return this.image;
            }

            var10000 = var2;
         }

         return var10000.toString();
      } catch (InvalidPathException var3) {
         return this.image;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static int parseId(String var0) {
      boolean var1;
      String var6;
      label52: {
         var1 = s2.Q;
         var6 = var0;
         if (!var1) {
            if (var0 == null) {
               var6 = "";
               break label52;
            }

            var6 = var0.strip();
         }

         var6 = var6.toLowerCase(Locale.ROOT);
      }

      String var2 = var6;
      var6 = var2;
      if (!var1) {
         if (var2.startsWith("#")) {
            var2 = var2.substring(1);
         }

         var6 = var2;
      }

      if (!var1) {
         if (var6.startsWith("map_")) {
            var2 = var2.substring(4);
         }

         var6 = var2;
      }

      label38:
      if (var1) {
         try {
            int var3 = Integer.parseInt(var6);
            int var8 = var3;
            if (!var1) {
               if (var3 < 0) {
                  throw new NumberFormatException();
               }

               var8 = var3;
            }

            return var8;
         } catch (NumberFormatException var4) {
            throw new IllegalArgumentException("Map IDs are whole numbers such as 42");
         }
      } else {
         if (var6.isEmpty()) {
            throw new IllegalArgumentException("Type a map ID, or hold or look at the map");
         }

         try {
            var6 = var2;
            break label38;
         } catch (NumberFormatException var5) {
            throw new IllegalArgumentException("Map IDs are whole numbers such as 42");
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
