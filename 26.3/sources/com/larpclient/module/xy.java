package com.larpclient.module;

import com.larpclient.gw;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.Minecraft;

public final class xy extends Module {
   private static volatile xy T;
   public static final long C = 42L;
   private static volatile boolean a;
   private static volatile boolean G;
   private static  String[] b;
   private static  String[] c;

   public xy() {
      super("No Block Rotation", "Stops block textures from being randomly rotated", Category.RENDER, -1);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> B());
      T = this;
   }

   public static boolean T() {
      return a;
   }

   public static boolean a() {
      return G;
   }

   @Override
   public void onEnable() {
      a = true;
      B();
      this.S();
   }

   @Override
   public void onDisable() {
      a = false;
      B();
      this.S();
   }

   private static void B() {
      boolean var0 = wm.h;
      boolean var1 = T();
      if (!var0) {
         if (var1 == G) {
            return;
         }

         G = var1;
      }

      gw.a("Terrain", "No Block Rotation uniform seed {} for chunk rebuilds", var1 ? "admitted" : "withdrawn");
   }

   private void S() {
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.level == null) {
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.levelExtractor == null) {
            return;
         }

         var3 = var2;
      }

      var3.levelExtractor.allChanged();
      gw.a("Terrain", "No Block Rotation: {} uniform seed; rebuilding chunk models", a ? "enabled" : "disabled");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
