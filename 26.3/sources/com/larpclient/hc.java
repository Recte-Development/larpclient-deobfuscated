package com.larpclient;

import com.larpclient.module.xw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class hc {
   private static  as v;
   private static ae.w A;
   private static Object j;
   private static Object H;

   public static boolean N() {
      int var10000 = gw.v;
      Minecraft var1 = Minecraft.getInstance();
      int var0 = var10000;
      xw var2 = xw.E();
      xw var3 = var2;
      if (var0 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      if (var3.isRuntimeActive()) {
         Minecraft var4 = var1;
         if (var0 == 0) {
            if (var1.level == null) {
               return false;
            }

            var4 = var1;
         }

         if (var0 == 0) {
            if (var4.player == null) {
               return false;
            }

            var4 = var1;
         }

         if (var0 == 0) {
            if (!var4.options.getCameraType().isFirstPerson()) {
               return false;
            }

            var4 = var1;
         }

         if (var0 == 0) {
            if (var4.gameRenderer.gameRenderState().guiRenderState.isHudHidden) {
               return false;
            }

            var4 = var1;
         }

         LocalPlayer var5 = var4.player;
         if (var0 == 0) {
            if (var4.player.isSleeping()) {
               return false;
            }

            var5 = var1.player;
         }

         boolean var6 = var5.isSpectator();
         if (var0 != 0) {
            return var6;
         }

         if (!var6) {
            return true;
         }
      }

      return false;
   }

   public static boolean P() {
      int var0 = gw.v;
      boolean var10000 = N();
      if (var0 == 0) {
         if (var10000) {
            Minecraft var1;
            label29: {
               label28: {
                  var1 = Minecraft.getInstance();
                  Object var2 = j;
                  if (var0 == 0) {
                     if (j != var1.level) {
                        break label28;
                     }

                     var2 = H;
                  }

                  if (var2 == var1.player) {
                     break label29;
                  }
               }

               R();
            }

            j = var1.level;
            H = var1.player;
            if (var0 == 0) {
               A = xw.E().X.r(false);
               if (v.v()) {
                  return true;
               }

               A = null;
            }

            return false;
         }

         R();
         var10000 = false;
      }

      return var10000;
   }

   public static void t() {
      int var0 = gw.v;
      if (A != null) {
         label20:
         if (N()) {
            Object var10000 = j;
            if (var0 == 0) {
               if (j != Minecraft.getInstance().level) {
                  break label20;
               }

               var10000 = H;
            }

            if (var10000 == Minecraft.getInstance().player) {
               ae.w var1 = A;
               A = null;
               v.K(var1);
               return;
            }
         }

         R();
      }
   }

   public static void v() {
      int var0 = gw.v;
      label25:
      if (N()) {
         Object var10000 = j;
         if (var0 == 0) {
            if (j == null) {
               return;
            }

            var10000 = j;
         }

         if (var0 == 0) {
            if (var10000 != Minecraft.getInstance().level) {
               break label25;
            }

            var10000 = H;
         }

         if (var10000 == Minecraft.getInstance().player) {
            return;
         }
      }

      R();
   }

   public static void R() {
      A = null;
      H = null;
      j = null;
      v.close();
   }

   private hc() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
