package com.larpclient;

import com.larpclient.module.Category;
import com.larpclient.module.Module;

public final class sr extends Module {
   private static sr j;
   public final com.larpclient.module.q r = this.addSetting(new com.larpclient.module.q("Leaves", "Leaves and vines sway", true));
   public final com.larpclient.module.q B = this.addSetting(new com.larpclient.module.q("Trees", "Bend natural trees from their planted base; log buildings stay still", true));
   public final com.larpclient.module.q b = this.addSetting(new com.larpclient.module.q("Plants", "Grass, flowers, crops and saplings bend from their base", true));
   public final com.larpclient.module.z l = this.addSetting(new com.larpclient.module.z("Strength", "How far foliage sways", 1.0, 0.2, 3.0, 0.1));
   public final com.larpclient.module.z y = this.addSetting(new com.larpclient.module.z("Speed", "Wind animation speed", 1.0, 0.2, 3.0, 0.1));
   public final com.larpclient.module.z t = this.addSetting(new com.larpclient.module.z("Gusts", "Variation in wind strength, percent", 60.0, 0.0, 100.0, 5.0));
   private static  String[] a;
   private static  String[] c;

   public sr() {
      super("Waving Foliage", "Makes trees, grass, flowers and crops sway in the wind", Category.RENDER, -1);
      j = this;
      this.B.N(() -> this.r.getValue());
      this.r.h(var1 -> this.j());
      this.B.h(var1 -> this.j());
      this.b.h(var1 -> this.j());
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

   public static sr Z() {
      return j;
   }

   private void j() {
      mo.o();
   }

   @Override
   public void onEnable() {
      this.j();
   }

   @Override
   public void onDisable() {
      this.j();
      mo.Q();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
