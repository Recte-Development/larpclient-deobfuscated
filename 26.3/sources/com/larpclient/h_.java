package com.larpclient;

import com.larpclient.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class h_ {
   private static h_.d E;
   private static Module X;
   private static float n;
   private static float w;
   private static int S;
   private static long R;
   private static Object J;
   private static int Y;
   private static float l;
   private static float D;
   private static float u;
   private static float Z;
   private static  String[] a;
   private static  String[] b;

   public static void W() {
      E = null;
      X = null;
   }

   public static boolean P(h_.d var0) {
      return E == var0;
   }

   public static boolean D() {
      return E != null;
   }

   public static h_.d v() {
      return E;
   }

   public static boolean H(h_.d var0, h_.d var1) {
      boolean var2 = qe.L;
      h_.d var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return true;
         }

         var10000 = var0;
      }

      int var3 = var10000.ordinal();
      return (boolean)(var2 ? (var3 != 0) : var3 > var1.ordinal());
   }

   public static void Z(h_.d var0, float var1, float var2, double var3) {
      LocalPlayer var5 = Minecraft.getInstance().player;
      if (var5 != null) {
         v(var0, var1, var2, var3, var5.getYRot(), var5.getXRot());
      }
   }

   public static void v(h_.d var0, float var1, float var2, double var3, float var5, float var6) {
      h_.d var10000;
      boolean var7 = qe.L;
      var10000 = var0;
      label17:
      if (!var7) {
         if (var0 != E) {
            var10000 = var0;
            if (var7) {
               break label17;
            }

            if (!H(var0, E)) {
               return;
            }
         }

         var10000 = var0;
      }

      E = var10000;
      X = null;
      float[] var8 = C(var5, var6, var1, var2, var3);
      n = var8[0];
      w = var8[1];
   }

   public static void S(Module var0, h_.d var1, float var2, float var3, double var4) {
      Z(var1, var2, var3, var4);
      if (E == var1) {
         X = var0;
      }
   }

   public static float[] C(float var0, float var1, float var2, float var3, double var4) {
      double var9;
      label14: {
         boolean var6 = qe.L;
         var9 = var4;
         if (!var6) {
            if (var4 <= 0.0) {
               var9 = 1.0;
               break label14;
            }

            var9 = var4;
         }

         var9 = Math.clamp(var9, 0.0, 1.0);
      }

      double var7 = var9;
      return new float[]{var0 + Mth.wrapDegrees(var2 - var0) * (float)var7, Mth.clamp(var1 + (var3 - var1) * (float)var7, -90.0F, 90.0F)};
   }

   public static void k() {
      boolean var10000 = qe.L;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      if (E != null) {
         Module var4 = X;
         if (!var0) {
            if (!q7.z(X)) {
               return;
            }

            var4 = X;
         }

         label45: {
            label50: {
               if (!var0) {
                  if (var4 == null) {
                     break label50;
                  }

                  var4 = X;
               }

               var10000 = var4.isRuntimeActive();
               if (var0) {
                  break label45;
               }

               if (!var10000) {
                  return;
               }
            }

            var10000 = q7.i();
         }

         if (var10000) {
            B();
         } else {
            float var2 = var1.player.getYRot();
            float var3 = var1.player.getXRot();
            var1.player.setYRot(n);
            if (!var0) {
               var1.player.setXRot(w);
               if (E != h_.d.P) {
                  return;
               }

               J = var1.player;
               Y = var1.player.tickCount;
               l = var2;
               D = var3;
               u = n;
            }

            Z = w;
         }
      }
   }

   public static float o(LocalPlayer var0, float var1) {
      return !C(var0) ? Float.NaN : l + Mth.wrapDegrees(u - l) * Mth.clamp(var1, 0.0F, 1.0F);
   }

   public static float Z(LocalPlayer var0, float var1) {
      return !C(var0) ? Float.NaN : Mth.lerp(Mth.clamp(var1, 0.0F, 1.0F), D, Z);
   }

   private static boolean C(LocalPlayer var0) {
      boolean var1 = qe.L;
      LocalPlayer var10000 = var0;
      if (!var1) {
         if (var0 != J) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.tickCount != Y) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.isPassenger()) {
            return false;
         }

         var10000 = var0;
      }

      float var2 = var10000.getYRot();
      if (!var1) {
         if (var2 != u) {
            return false;
         }

         var2 = var0.getXRot();
      }

      float var4;
      int var3 = (var4 = var2 - Z) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      if (!var1) {
         if (com.larpclient.DecompiledValues.bool(var3)) {
            return false;
         }

         var3 = rm.L();
      }

      return com.larpclient.DecompiledValues.bool((var1 ? (var3 != 0) : (var3 == 0)));
   }

   private static void B() {
      long var3;
      boolean var10000 = qe.L;
      S++;
      boolean var0 = var10000;
      long var1 = System.nanoTime();
      var3 = R;
      label17:
      if (!var0) {
         if (R != 0L) {
            var3 = var1 - R;
            if (var0) {
               break label17;
            }

            if (var3 < 5000000000L) {
               return;
            }
         }

         gw.C("Rotation", "Held {} turn for your own right-click so the use and movement facing match ({} held since last note)", E, S);
         var3 = var1;
      }

      R = var3;
      S = 0;
   }

   public static float[] J(Vec3 var0, Vec3 var1) {
      Vec3 var2 = var1.subtract(var0);
      return new float[]{(float)Math.toDegrees(Math.atan2(var2.z, var2.x)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var2.y, Math.hypot(var2.x, var2.z))))};
   }

   private h_() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum d {
      O(),
      V(),
      x(),
      P(),
      M(),
      W(),
      X(),
      N(),
      r(),
      v(),
      z(),
      B(),
      f(),
      j();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
