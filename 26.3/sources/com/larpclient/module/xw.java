package com.larpclient.module;

import com.larpclient.ae;
import com.larpclient.gw;
import com.larpclient.hc;

public final class xw extends Module {
   private static xw Q;
   public final ae X = new ae(var1 -> this.addSetting(var1));
   private static  String[] a;
   private static  String[] b;

   public xw() {
      super("Hand Chams", "Puts animated gradient outlines, fill and glow on your hands and held items", Category.RENDER, -1);
      Q = this;
   }

   public static xw E() {
      return Q;
   }

   @Override
   public void onEnable() {
      gw.C("HandChams", "Echo gradient enabled for native hands and held items");
   }

   @Override
   public void onDisable() {
      hc.R();
      this.X.R();
   }

   @Override
   public void onTick() {
      hc.v();
   }

   public static boolean l() {
      return hc.P();
   }

   public static void H() {
      hc.t();
   }

   public static void P() {
      hc.R();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
