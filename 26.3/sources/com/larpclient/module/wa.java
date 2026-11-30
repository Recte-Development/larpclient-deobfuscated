package com.larpclient.module;

import java.util.Locale;
import java.util.Set;

public final class wa extends Module {
   private static wa q;
   private final z M = this.addSetting(new z("Boost", "How much louder the bass gets, in decibels; high values also duck the rest of the mix", 16.0, 0.0, 30.0, 0.5));
   private final z f = this.addSetting(new z("Frequency", "Bass below about this many hertz is boosted; lower values only touch the deepest rumble", 120.0, 50.0, 250.0, 5.0));
   private final com.larpclient.module.q o = this.addSetting(new com.larpclient.module.q("Music and Discs", "Boost background music and music discs", true));
   private final com.larpclient.module.q u = this.addSetting(new com.larpclient.module.q("Game Sounds", "Boost blocks, mobs, players, weather and ambient sounds", true));
   private final com.larpclient.module.q i = this.addSetting(new com.larpclient.module.q("Menu Sounds", "Boost interface clicks and other menu sounds", false));
   private static  String[] a;
   private static  String[] b;

   public wa() {
      super("Bass Booster", "Adds more bass to game sounds and music", Category.PLAYER, -1);
      q = this;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   @Override
   public String getStatus() {
      if (com.larpclient.f.R()) {
         return "Unsupported";
      }

      double var1 = com.larpclient.f.s();
      return this.M.getValue() > var1 ? String.format(Locale.ROOT, "Max %.0f dB", Math.floor(var1)) : "";
   }

   public static com.larpclient.f.c t() {

      int var5 = 0;
      wa var1 = q;
      boolean var0 = w8.S;
      Object var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!((wa)var10000).isRuntimeActive()) {
            return null;
         }

         var10000 = var1.M.getValue();
      }

      double var2;
      var2 = (Double)var10000;
      var5 = var1.o.getValue();
      label42:
      if (!var0) {
         if (var5 == 0) {
            var5 = var1.u.getValue();
            if (var0) {
               break label42;
            }

            if (var5 == 0) {
               var5 = var1.i.getValue();
               if (var0) {
                  break label42;
               }

               if (var5 == 0) {
                  var5 = 0;
                  break label42;
               }
            }
         }

         var5 = 1;
      }

      byte var4 = var5;
      double var7;
      int var6 = (var7 = var2 - 0.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      if (!var0) {
         if (var6 <= 0) {
            return null;
         }

         var6 = var4;
      }

      return var6 != 0 ? new com.larpclient.f.c(var2, var1.f.getValue(), var1.o.getValue(), var1.u.getValue(), var1.i.getValue()) : null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
