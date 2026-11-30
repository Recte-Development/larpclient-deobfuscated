package com.larpclient;

import com.larpclient.module.Category;
import com.larpclient.module.Module;

public final class sn extends Module {
   private static sn s;
   public final com.larpclient.module.i D;
   public final com.larpclient.module.z i;
   public final com.larpclient.module.z l;
   public final com.larpclient.module.z R;
   public final com.larpclient.module.q y;
   public final com.larpclient.module.q a;
   public final com.larpclient.module.q U;
   private static  String[] b;
   private static  String[] c;

   public sn() {
      super("Wet Ground", "Wet looking dirt, shiny puddles and raindrop ripples on open ground", Category.RENDER, -1);
      int var10000 = mo.w;
      this.D = this.addSetting(new com.larpclient.module.i("Style", "Patches of puddles or a reflective sheet across exposed ground", "Puddles", "Puddles", "Flooded"));
      this.i = this.addSetting(new com.larpclient.module.z("Puddles", "Coverage of exposed ground, percent", 45.0, 0.0, 100.0, 5.0));
      this.l = this.addSetting(new com.larpclient.module.z("Wetness", "Soaked look: darker soil, wider puddles and mirror-like reflections, percent", 50.0, 0.0, 100.0, 5.0));
      int var1 = var10000;
      this.R = this.addSetting(new com.larpclient.module.z("Shine", "Strength of sky, world and sun reflections, percent", 70.0, 0.0, 100.0, 5.0));
      this.y = this.addSetting(new com.larpclient.module.q("World reflections", "Reflect visible trees, buildings and entities; costs GPU time", true));
      this.a = this.addSetting(new com.larpclient.module.q("Raindrops", "Expanding rings disturb puddle reflections", true));
      this.U = this.addSetting(new com.larpclient.module.q("Wetter in rain", "Rain increases puddle coverage and sheen", true));
      s = this;
      this.i.N(() -> this.D.b("Puddles"));
      if (Module.Z) {
         mo.w = ++var1;
      }
   }

   @Override
   public String getStatus() {
      int var1 = mo.w;
      boolean var10000 = this.isRuntimeActive();
      if (var1 == 0) {
         if (!var10000) {
            return "";
         }

         var10000 = mo.d();
      }

      return var10000 ? "Material fallback" : "";
   }

   public static sn A() {
      return s;
   }

   @Override
   public void onEnable() {
      mo.N();
   }

   @Override
   public void onDisable() {
      mo.Q();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
