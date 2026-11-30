package com.larpclient.module;

import com.larpclient.ho;

public final class od extends Module {
   public final i w = this.addSetting(new i("Equipment Pos", "Place the health and gear line above or below the health bar", "Above", "Above", "Below"));
   public final i h = this.addSetting(new i("Health Bar", "Place the health bar below or above the name", "Below", "Below", "Above"));
   public final i I = this.addSetting(new i("Hands items", "Place hand items left or right of the armor", "Right", "Right", "Left"));
   private static  String[] a;
   private static  String[] b;

   public od() {
      super("TargetHUD", "Shows info about whoever you last fought", Category.RENDER, -1);
   }

   @Override
   public void onDisable() {
      ho.J();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
