package com.larpclient;

import com.larpclient.module.Category;
import com.larpclient.module.Module;

public final class sx extends Module {
   private static sx l;
   public final com.larpclient.module.z J = this.addSetting(new com.larpclient.module.z("Intensity", "Strength of the water material, percent", 100.0, 0.0, 100.0, 5.0));
   public final com.larpclient.module.z T = this.addSetting(new com.larpclient.module.z("Waves", "Height of rolling surface waves, percent", 60.0, 0.0, 100.0, 5.0));
   public final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q("World reflections", "Reflect visible surroundings; costs GPU time", true));
   public final com.larpclient.module.q z = this.addSetting(new com.larpclient.module.q("Foam", "Shoreline foam and waterfall streaks", true));
   public final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q("Caustics", "Sunlight patterns on the bed of shallow water", true));
   public final com.larpclient.module.q e = this.addSetting(new com.larpclient.module.q("Underwater", "Clear depth color, light shafts and caustics beneath water", true));
   public final com.larpclient.module.q E = this.addSetting(new com.larpclient.module.q("Volumetric", "Poured or newly released water becomes persistent droplets; real fluid still controls swimming and drowning", false));
   private static  String[] a;
   private static  String[] b;

   public sx() {
      super("Realistic Water", "Gives water waves, reflections, refraction, darker deep spots and foam along the shore", Category.RENDER, -1);
      l = this;
      this.E.h(var0 -> {
         ss.Y();
         mo.o();
      });
   }

   @Override
   public String getStatus() {
      int var1 = mo.w;
      boolean var10000 = this.isRuntimeActive();
      if (var1 == 0) {
         if (!var10000) {
            return "";
         }

         var10000 = mo.j();
      }

      return var10000 ? "Material fallback" : "";
   }

   public static sx T() {
      return l;
   }

   @Override
   public void onEnable() {
      mo.o();
   }

   @Override
   public void onDisable() {
      ss.Y();
      mo.o();
      mo.Q();
   }

   public static boolean g() {
      sx var1 = l;
      int var0 = mo.w;
      Object var10000 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (var0 == 0) {
         if (!((sx)var10000).isRuntimeActive()) {
            return false;
         }

         var10000 = var1.e.getValue();
      }

      boolean var2 = (Boolean)var10000;
      if (var0 == 0) {
         if (!var2) {
            return false;
         }

         var2 = mo.H();
      }

      return var0 != 0 ? var2 : var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
