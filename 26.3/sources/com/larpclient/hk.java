package com.larpclient;

import com.mojang.blaze3d.platform.Window;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;

public final class hk {
   private static  as W;
   private static InteractionHand f;
   private static InteractionHand D;
   private static boolean A;

   public static void s(InteractionHand var0, InteractionHand var1) {
      f = var0;
      D = var1;
   }

   private static boolean h() {
      int var0;
      Minecraft var3;
      label34: {
         int var10000 = gw.v;
         Minecraft var1 = Minecraft.getInstance();
         var0 = var10000;
         boolean var2 = p5.d();
         if (var0 == 0) {
            if (!var2) {
               return false;
            }

            var3 = var1;
            if (var0 != 0) {
               break label34;
            }

            var2 = var1.options.getCameraType().isFirstPerson();
         }

         if (!var2) {
            return false;
         }

         var3 = var1;
      }

      boolean var4 = var3.gameRenderer.gameRenderState().guiRenderState.isHudHidden;
      return var0 != 0 ? var4 : !var4;
   }

   public static boolean q() {
      int var0 = gw.v;
      boolean var10000 = h();
      if (var0 == 0) {
         if (!var10000) {
            T();
            return false;
         }

         A = true;
         var10000 = W.v();
      }

      return var10000;
   }

   public static void Q() {
      int var0 = gw.v;
      if (!h()) {
         T();
      } else {
         Window var1 = Minecraft.getInstance().getWindow();
         double var2 = (double)var1.getWidth() / Math.max(1, var1.getGuiScaledWidth());
         float var4 = (float)Math.max(2.0, var2);
         int var5 = (int)Math.ceil(var4 * 2.0F) + 2;
         ArrayList var6 = new ArrayList(2);
         InteractionHand[] var7 = InteractionHand.values();
         int var8 = var7.length;
         int var9 = 0;

         while (true) {
            if (var9 < var8) {
               InteractionHand var10 = var7[var9];
               p5.u var11 = p5.u(var10);
               if (var0 != 0) {
                  break;
               }

               if (var11 != null) {
                  int var13;
                  label34: {
                     InteractionHand var10000 = var10;
                     if (var0 == 0) {
                        if (var10 == f) {
                           var13 = gb.n(mk.W, 0.95);
                           break label34;
                        }

                        var10000 = var10;
                     }

                     var13 = var10000 == D ? -922746881 : 1627389951;
                  }

                  int var12 = var13;
                  var6.add(
                     new as.s(
                        (int)Math.floor(var11.x() * var2) - var5,
                        (int)Math.floor(var11.y() * var2) - var5,
                        (int)Math.ceil(var11.width() * var2) + var5 * 2,
                        (int)Math.ceil(var11.height() * var2) + var5 * 2,
                        new ae.w(var12, var12, var4, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, false)
                     )
                  );
               }

               var9++;
               if (var0 == 0) {
                  continue;
               }
            }

            W.T(var6);
            break;
         }
      }
   }

   public static void T() {
      int var0 = gw.v;
      boolean var10000 = A;
      if (var0 == 0) {
         if (!A) {
            return;
         }

         var10000 = false;
      }

      A = var10000;
      D = null;
      f = null;
      W.close();
   }

   private hk() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
