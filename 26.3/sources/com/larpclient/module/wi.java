package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.ue;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public final class wi extends Module {
   private static  boolean x;
   private static Supplier<ue> T;
   private static wi E;
   private final i D = this.addSetting(new i("Mode", "How the shown number is made", "Multiply", "Multiply", "Add", "Fixed"));
   private final z b = this.addSetting(new z("Multiplier", "Real FPS is multiplied by this", 2.0, 1.0, 20.0, 0.1));
   private final z X = this.addSetting(new z("Extra FPS", "Added to the real FPS", 200.0, 0.0, 5000.0, 10.0));
   private final z r = this.addSetting(new z("Shown FPS", "Shown instead of the real FPS", 1000.0, 10.0, 10000.0, 10.0));
   private final z F = this.addSetting(new z("Variation", "How far the number drifts each second so it looks measured", 3.0, 0.0, 25.0, 0.5).P("%"));
   private ue u;
   private static  String[] a;
   private static  String[] c;

   public wi() {
      super("Fake FPS", "Shows a fake FPS number on the HUD and F3 screen", Category.PLAYER, -1);
      this.u = x ? null : com.larpclient.loader.features.qa.n.K();
      E = this;
      this.b.N(() -> this.D.b("Multiply"));
      this.X.N(() -> this.D.b("Add"));
      this.r.N(() -> this.D.b("Fixed"));
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   @Override
   public void onEnable() {
      if (!x) {
         this.u = com.larpclient.loader.features.qa.n.K();
      }

      gw.C("FakeFps", "Showing {} FPS on the HUD and F3; the real value is unchanged", this.D.getValue());
   }

   public static int x(int var0) {
      com.larpclient.loader.ue var6 = null;
      wi var2 = E;
      boolean var1 = w8.S;
      wi var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return var0;
         }

         var10000 = var2;
      }

      boolean var4 = var10000.isRuntimeActive();
      if (!var1) {
         if (!var4) {
            return var0;
         }

         var4 = x;
      }

      label35:
      if (var4) {
         Object var5 = T;
         if (!var1) {
            if (T == null) {
               var6 = null;
               break label35;
            }

            var5 = T.get();
         }

         var6 = (ue)var5;
      } else {
         var6 = var2.u;
      }

      ue var3 = var6;
      ue var7 = var3;
      if (!var1) {
         if (var3 == null) {
            return var0;
         }

         var7 = var3;
      }

      return var7.shown(var0, var2.D.getValue(), var2.b.getValue(), var2.X.getValue(), var2.r.getValue(), var2.F.getValue());
   }

   public static void t(Supplier<ue> var0) {
      if (!x) {
         throw new IllegalStateException("The streamed Fake FPS host requires its bootstrap marker");
      }

      T = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
