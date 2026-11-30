package com.larpclient;

import com.larpclient.module.oj;
import com.mojang.blaze3d.platform.TextInputManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class hd {
   private static  Object A;
   private static String N;
   private static  String[] a;
   private static  String[] b;

   private hd() {
   }

   public static void W() {
      boolean var10000 = g3.b;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      String var2 = L(var1);
      TextInputManager var3 = var1.textInputManager();
      String var4 = var2;
      if (!var0) {
         if (var2 != null) {
            var3.startTextInput(A);
            if (!var0) {
               if (!var2.equals(N)) {
                  gw.a("GUI", "Text input on for {}", var2);
               }

               N = var2;
            }

            if (!var0) {
               return;
            }
         }

         var4 = N;
      }

      if (!var0) {
         if (var4 == null) {
            return;
         }

         var3.stopTextInput(A);
         var4 = "GUI";
      }

      gw.a(var4, "Text input off after {}", N);
      N = null;
   }

   private static String L(Minecraft var0) {
      boolean var10000 = g3.b;
      Screen var2 = var0.gui.screen();
      boolean var1 = var10000;
      Screen var3 = var2;
      if (!var1) {
         if (!(var2 instanceof pa)) {
            if (var1) {
               return var2.getClass().getSimpleName();
            }

            label28:
            if (!(var2 instanceof c)) {
               var10000 = var2 instanceof com.larpclient.auth.o;
               if (!var1) {
                  if (var10000) {
                     break label28;
                  }

                  var10000 = oj.x();
               }

               return var10000 ? "World Menu" : sm.P();
            }
         }

         var3 = var2;
      }

      return var3.getClass().getSimpleName();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
