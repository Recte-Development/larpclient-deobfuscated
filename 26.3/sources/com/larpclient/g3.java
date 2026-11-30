package com.larpclient;

import com.larpclient.module.Module;
import com.mojang.blaze3d.platform.InputConstants;
import java.util.HashMap;
import java.util.Map;
public final class g3 {
   public static final int W = 0;
   public static final int Y = 1;
   public static final int j = 0;
   public static final int e = 1;
   public static final int U = 2;
   public static final int I = -1;
   public static final int J = 32;
   public static final int u = 66;
   public static final int H = 67;
   public static final int Wu = 71;
   public static final int Q = 47;
   public static final int d = 256;
   public static final int M = 257;
   public static final int m = 266;
   public static final int r = 267;
   public static final int l = 335;
   public static final int P = 340;
   public static final int s = 341;
   public static final int E = 344;
   public static final int g = 345;
   public static final int w = 347;
   public static final int n = 348;
   public static final int y = 65;
   public static final int B = 69;
   public static final int p = 76;
   public static final int z = 85;
   public static final int O = 86;
   public static final int T = 259;
   public static final int L = 261;
   public static final int A = 262;
   public static final int R = 263;
   public static final int C = 264;
   public static final int D = 265;
   public static final int q = 268;
   public static final int G = 269;
   public static final int h = 0;
   public static final int V = 1;
   public static final int i = 135173;
   public static final int o = 131076;
   public static final int c = 139266;
   public static final int Z = 139267;
   public static final int a = 139272;
   public static final int S = 204801;
   private static Map<Integer, Integer> v;
   private static Map<Long, Long> t;
   public static final int k = 131073;
   public static final int N = 131074;
   public static final int f = 393217;
   public static final int K = 393218;
   public static final int X = 393219;
   public static final int F = 393220;
   public static final int x = 393221;
   public static boolean b;
   private static  String[] ab;
   private static  String[] bb;

   public static int g(long var0, int var2) {
      int var10000 = (com.larpclient.DecompiledValues.integer(b));
      int var4 = gk.D(var2);
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = var4;
      if (!var3) {
         if (var4 <= 0) {
            return 0;
         }

         if (var3) {
            return var4;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(InputConstants.isKeyDown(var4)));
      }

      return var10000 != 0 ? 1 : 0;
   }

   public static int d(long var0, int var2) {

      int var10000 = (com.larpclient.DecompiledValues.integer(b));
      int var4 = gk.o(var2);
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = var4;
      if (!var3) {
         label28:
         if (var4 >= 1) {
            var10000 = var4;
            if (!var3) {
               if (var4 > 32) {
                  break label28;
               }

               var10000 = SDLMouse.SDL_GetMouseState(null, null);
            }

            int var5 = var10000;
            var10000 = var5;
            if (!var3) {
               var10000 = (var5 & 1 << var4 - 1) != 0 ? 1 : 0;
            }

            return var10000;
         }

         var10000 = 0;
      }

      return var10000;
   }

   public static boolean h() {
      return SDLInit.SDL_Init(32);
   }

   public static void c(int var0, int var1) {
      v.put(var0, var1);
   }

   public static long e(int var0, int var1, CharSequence var2, long var3, long var5) {

      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(b));
      SDLVideo.SDL_GL_SetAttribute(17, v.getOrDefault(139266, 3));
      boolean var7 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = 18;
      if (!var7) {
         SDLVideo.SDL_GL_SetAttribute(18, v.getOrDefault(139267, 3));
         if (v.getOrDefault(139272, 0) == 204801) {
            SDLVideo.SDL_GL_SetAttribute(20, 1);
         }

         var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(v.containsKey(135173)));
      }

      if (!var7 && var10000 != 0) {
         SDLVideo.SDL_GL_SetAttribute(6, v.get(135173));
      }

      long var8 = 2L | (v.getOrDefault(131076, 1) == 0 ? 8L : 0L);
      long var10 = SDLVideo.SDL_CreateWindow(var2, var0, var1, var8);
      long var15 = var10;
      if (!var7) {
         if (var10 == 0L) {
            return 0L;
         }

         var15 = SDLVideo.SDL_GL_CreateContext(var10);
      }

      long var12 = var15;
      if (!var7) {
         if (var12 == 0L) {
            SDLVideo.SDL_DestroyWindow(var10);
            return 0L;
         }

         t.put(var10, var12);
      }

      if (var7) {
         Module.Z = !Module.Z;
      }

      return var10;
   }

   public static void K(long var0) {
      boolean var2 = b;
      long var10001 = var0;
      if (!var2) {
         var10001 = var0 == 0L ? 0L : t.getOrDefault(var0, 0L);
      }

      SDLVideo.SDL_GL_MakeCurrent(var0, var10001);
   }

   public static void I(long var0) {
      boolean var2;
      label23: {
         boolean var10000 = b;
         Long var3 = t.remove(var0);
         var2 = var10000;
         Long var4 = var3;
         if (!var2) {
            if (var3 == null) {
               break label23;
            }

            var4 = var3;
         }

         SDLVideo.SDL_GL_DestroyContext(var4);
      }

      long var5 = var0;
      if (!var2) {
         if (var0 == 0L) {
            return;
         }

         var5 = var0;
      }

      SDLVideo.SDL_DestroyWindow(var5);
   }

   public static void O() {
      v.clear();
      SDLInit.SDL_QuitSubSystem(32);
   }

   public static void q(long var0) {
      SDLVideo.SDL_RaiseWindow(var0);
   }

   public static int Q(long var0, int var2) {

      boolean var3 = b;
      long var10000 = var0;
      if (!var3) {
         if (var0 == 0L) {
            return 0;
         }

         var10000 = SDLVideo.SDL_GetWindowFlags(var0);
      }

      long var4 = var10000;

      long var6 = switch (var2) {
         case 131073 -> 512L;
         case 131074 -> 64L;
         default -> 0L;
      };
      long var10;
      int var9 = (var10 = (var4 & var6) - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
      if (!var3) {
         var9 = var9 != 0 ? 1 : 0;
      }

      return var9;
   }

   public static long N(long var0) {
      boolean var2 = b;
      long var10000 = var0;
      if (!var2) {
         label20:
         if (var0 != 0L) {
            var10000 = var0;
            if (!var2) {
               if ((SDLVideo.SDL_GetWindowFlags(var0) & 1L) == 0L) {
                  break label20;
               }

               var10000 = Integer.toUnsignedLong(SDLVideo.SDL_GetDisplayForWindow(var0));
            }

            return var10000;
         }

         var10000 = 0L;
      }

      return var10000;
   }

   public static int g() {
      int var10000 = (com.larpclient.DecompiledValues.integer(b));
      String var1 = SDLVideo.SDL_GetCurrentVideoDriver();
      boolean var0 = com.larpclient.DecompiledValues.bool(var10000);
      String var4 = var1;
      if (!var0) {
         if (var1 == null) {
            return 393221;
         }

         var4 = var1;
      }

      String var2 = var4;
      byte var3 = -1;
      var10000 = var2.hashCode();
      label61:
      if (!var0) {
         switch (var10000) {
            case 116888:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("x11")));
               if (var0) {
                  break label61;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var0) {
                  break;
               }
            case 1130843482:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("wayland")));
               if (var0) {
                  break label61;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (!var0) {
                  break;
               }
            case 1349493379:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("windows")));
               if (var0) {
                  break label61;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (!var0) {
                  break;
               }
            case 94834057:
               var10000 = (com.larpclient.DecompiledValues.integer(var2.equals("cocoa")));
               if (var0) {
                  break label61;
               }

               if (var10000 != 0) {
                  var3 = 3;
               }
         }

         var10000 = var3;
      }

      if (!var0) {
         switch (var10000) {
            case 0:
               var10000 = 393220;
               break;
            case 1:
               var10000 = 393219;
               break;
            case 2:
               var10000 = 393217;
               break;
            case 3:
               var10000 = 393218;
               break;
            default:
               var10000 = 393221;
         }
      }

      return var10000;
   }

   private g3() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDLInit { public static <T> T SDL_Init(Object... args) {return null;}
public static <T> T SDL_QuitSubSystem(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDLMouse { public static <T> T SDL_GetMouseState(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class SDLVideo { public static <T> T SDL_CreateWindow(Object... args) {return null;}
public static <T> T SDL_DestroyWindow(Object... args) {return null;}
public static <T> T SDL_GL_CreateContext(Object... args) {return null;}
public static <T> T SDL_GL_DestroyContext(Object... args) {return null;}
public static <T> T SDL_GL_MakeCurrent(Object... args) {return null;}
public static <T> T SDL_GL_SetAttribute(Object... args) {return null;}
public static <T> T SDL_GetCurrentVideoDriver(Object... args) {return null;}
public static <T> T SDL_GetDisplayForWindow(Object... args) {return null;}
public static <T> T SDL_GetWindowFlags(Object... args) {return null;}
public static <T> T SDL_RaiseWindow(Object... args) {return null;}
 }
}
