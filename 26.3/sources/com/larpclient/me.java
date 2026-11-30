package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.oj;
import com.larpclient.module.w9;
import com.larpclient.module.xk;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;

public final class me {
   private static  String[] a;
   private static  String[] b;

   private me() {
   }

   public static Module p(com.larpclient.module.p<?> var0) {
      com.larpclient.loader.pv var1 = com.larpclient.loader.pv.Z();
      return var1 != null && w.a(var0) ? w.S(var1.E(), var0) : null;
   }

   public static int D(Module var0, com.larpclient.module.p<?> var1) {
      return var0 == null ? -1 : com.larpclient.loader.pv.Z().f().G().z(var0, var1);
   }

   public static boolean B(Module var0, com.larpclient.module.p<?> var1, int var2) {
      if (var0 == null) {
         return false;
      }

      try {
         com.larpclient.loader.pv.Z().f().z(var0, var1, var2);
         return true;
      } catch (IOException var4) {
         gw.F("Config", "Could not save the setting shortcut", var4);
         return false;
      }
   }

   public static void J(com.larpclient.module.i var0, String var1) {
      boolean var2 = mz.Y;

      try {
         var0.setValue(var1);
      } catch (IllegalArgumentException var5) {
         w9 var4 = w9.W();
         w9 var10000 = var4;
         if (!var2) {
            if (var4 == null) {
               throw var5;
            }

            var10000 = var4;
         }

         if (var10000.a().contains(var0)) {
            at.b(Component.literal(var5.getMessage()), true);
            return;
         }

         throw var5;
      }
   }

   public static boolean G() {
      boolean var0 = mz.Y;
      com.larpclient.loader.pv var10000 = com.larpclient.loader.pv.Z();
      if (!var0) {
         if (var10000 == null) {
            return true;
         }

         var10000 = com.larpclient.loader.pv.Z();
      }

      boolean var1 = var10000.f().L();
      return var0 ? var1 : var1;
   }

   public static double O(sk var0, double var1, int var3) {
      return var0.L(var1, var3);
   }

   public static boolean R() {
      return true;
   }

   public static boolean i() {
      boolean var10000 = mz.Y;
      xk var1 = xk.e();
      boolean var0 = var10000;
      xk var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.Q$Z();
      return var0 ? var10000 : var10000;
   }

   public static boolean y() {
      boolean var10000 = mz.Y;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2.gui == null) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.gui.screen() instanceof p1;
      return var0 ? var10000 : var10000;
   }

   public static boolean v() {
      boolean var10000 = mz.Y;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2.gui == null) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.gui.screen() instanceof p1;
      if (var0) {
         return var10000;
      }

      if (var10000) {
         return true;
      }

      var10000 = var1.gui.screen() instanceof ChatScreen;
      if (var0) {
         return var10000;
      }

      if (var10000) {
         return true;
      }

      var10000 = oj.s();
      return var0 ? var10000 : var10000;
   }

   public static int Z() {
      return bk.U;
   }

   public static boolean E() {
      return bk.F != bk.z.s;
   }

   public static boolean M() {
      return bk.W();
   }

   public static boolean q() {
      return gr.L();
   }

   public static void d(int var0, int var1, int var2, int var3) {
      bk.m(var0, var1, var2, var3);
   }

   public static void Y(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      bk.D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
