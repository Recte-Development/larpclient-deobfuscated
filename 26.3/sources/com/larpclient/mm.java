package com.larpclient;

public final class mm {
   private static  String a;

   public static long e(long var0) {
      int var10000 = (g3.b ? 1 : 0);
      int var3 = SDLVideo.SDL_GetWindowProperties(var0);
      boolean var2 = (boolean)(var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 == 0) {
            return 0L;
         }

         var10000 = var3;
      }

      return SDLProperties.SDL_GetPointerProperty(var10000, a, 0L);
   }

   private mm() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDLProperties { public static <T> T SDL_GetPointerProperty(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDLVideo { public static <T> T SDL_GetWindowProperties(Object... args) {return null;}
 }
}
