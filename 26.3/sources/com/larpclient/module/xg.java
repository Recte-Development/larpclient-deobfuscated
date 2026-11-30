package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.u7;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.Supplier;

public final class xg extends Module {
   public static  List<String> D;
   public static  List<String> e;
   private static  boolean S;
   private static Supplier<u7> b;
   private static xg y;
   private final Map<String, com.larpclient.module.q> R = new LinkedHashMap<>();
   private static  String[] a;
   private static  String[] c;

   public xg() {
      super("Removals", "Hides screen effects and mutes ambient sounds", Category.VISUALS, -1);
      y = this;
      this.D("hurtCam", "Hurt Cam", "Hide hurt camera shake", true);
      this.D("scoreboard", "Scoreboard", "Hide the sidebar scoreboard", false);
      this.D("bossBar", "Boss Bar", "Hide boss health bars", false);
      this.D("portal", "Portal", "Hide the portal screen overlay", false);
      this.D("fire", "Fire", "Hide the first-person fire overlay", false);
      this.D("clip", "Clip", "Hide the in-wall overlay and third-person camera collision", false);
      this.D("water", "Water", "Hide the underwater overlay and water fog", false);
      this.D("nausea", "Nausea", "Hide nausea distortion and status-effect fog", false);
      this.D("blindness", "Blindness", "Hide status-effect fog and nausea distortion", false);
      this.D("darkness", "Darkness", "Hide status-effect fog and nausea distortion", false);
      this.D("pumpkin", "Pumpkin", "Hide the carved pumpkin overlay", false);
      this.D("fov", "FOV", "Hide dynamic field-of-view changes", false);
      this.D("breakParticles", "Break Particles", "Hide block breaking and hit particles", false);
      this.D("weather", "Weather", "Hide precipitation and rain splash particles", false);
      this.D("glowing", "Glowing", "Hide vanilla glowing outlines", false);
      this.D("lava", "Lava", "Hide lava fog", false);
      this.D("beacon", "Beacon", "Mute beacon sounds", false);
      this.D("weatherSound", "Weather Sound", "Mute rain and thunder sounds", false);
      this.D("phantoms", "Phantoms", "Mute phantom sounds and parrot phantom imitations", false);
      this.D("waterSound", "Water Sound", "Mute ambient underwater sounds", false);
      this.D("lavaSound", "Lava Sound", "Mute lava bubbling and popping", false);
   }

   private void D(String var1, final String var2, String var3, boolean var4) {
      this.R.put(var1, this.addSetting(new com.larpclient.module.q(var1, var3, var4) {
         @Override
         public String getDisplayName() {
            return var2;
         }
      }));
   }

   public List<p<?>> u() {
      return D.stream().map(this.R::get).toList();
   }

   public List<p<?>> P() {
      return e.stream().map(this.R::get).toList();
   }

   public static xg i() {
      return y;
   }

   public static boolean q(String var0) {
      boolean var1 = wm.h;
      Object var10000 = y;
      if (!var1) {
         if (y == null) {
            return false;
         }

         var10000 = y;
      }

      if (!var1) {
         if (!((xg)var10000).isRuntimeActive()) {
            return false;
         }

         var10000 = y.R.get(var0);
      }

      com.larpclient.module.q var2 = (com.larpclient.module.q)var10000;
      var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2.getValue();
      }

      return (Boolean)var10000 && d() != null;
   }

   public static boolean S() {
      boolean var10000 = wm.h;
      u7 var1 = d();
      boolean var0 = var10000;
      u7 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.removesStatusFog(xg::q);
      return var0 ? var10000 : var10000;
   }

   public static boolean B() {
      boolean var10000 = wm.h;
      u7 var1 = d();
      boolean var0 = var10000;
      u7 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.removesNauseaWarp(xg::q);
      return var0 ? var10000 : var10000;
   }

   public static boolean m(String var0) {
      boolean var10000 = wm.h;
      u7 var2 = d();
      boolean var1 = var10000;
      u7 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.blocksSound(var0, xg::q);
      return var1 ? var10000 : var10000;
   }

   @Override
   public void onEnable() {
      gw.C("Removals", "Enabled; selected={}; existing camera and weather preferences retained", this.R.entrySet().stream().filter(var0 -> var0.getValue().getValue()).map(Entry::getKey).toList());
   }

   @Override
   public void onDisable() {
      gw.C("Removals", "Disabled; native visual and sound decisions restored");
   }

   private static u7 d() {
      boolean var0 = wm.h;
      u7 var1;
      if (S) {
         var1 = b;
         if (!var0) {
            if (b == null) {
               return null;
            }

            var1 = b.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.q8.y.k;
      }

      return var1;
   }

   public static void d(Supplier<u7> var0) {
      if (!S) {
         throw new IllegalStateException("The streamed Removals host requires its bootstrap marker");
      }

      b = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
