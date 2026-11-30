package com.larpclient.module;

import com.larpclient.loader.pw;
import com.larpclient.loader.features.q8.mf;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;

public final class ok extends Module {
   private static  boolean D;
   private static Supplier<pw> w;
   private final i c = this.addSetting(new i("Render", "Draw the path as a line, boxes or both", "Both", "Both", "Line", "Boxes"));
   private final f d = this.addSetting(new f("Line Color", "Path line color", -16733441));
   private final z H = this.addSetting(new z("Line Opacity", "Path line opacity", 1.0, 0.05, 1.0, 0.05));
   private final z m = this.addSetting(new z("Line Width", "Path line width in pixels", 2.0, 0.5, 5.0, 0.25));
   private final f T = this.addSetting(new f("Box Color", "Path and landing box color", -16733441));
   private final z K = this.addSetting(new z("Box Opacity", "Box opacity", 1.0, 0.05, 1.0, 0.05));
   private final com.larpclient.module.q p = this.addSetting(new com.larpclient.module.q("Through Walls", "Show the path behind solid blocks", true));
   private final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q("Entity Hits", "End the path at the first entity it would hit and outline that entity", true));
   private final pw.t E = new pw.t(this.c, this.d, this.H, this.m, this.T, this.K, this.p, this.g);
   private static  String[] a;
   private static  String[] b;

   public ok() {
      super("Trajectories", "Shows where the projectile in your hand will fly and land", Category.RENDER, -1);
      this.d.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.c.b("Boxes");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.H.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.c.b("Boxes");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.m.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.c.b("Boxes");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.T.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.c.b("Line");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.K.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.c.b("Line");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1 -> this.l());
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   private void l() {
      boolean var1 = wm.h;
      ok var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.isInGame()) {
         pw var2 = q();
         pw var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         var3.draw(this.E);
      }
   }

   private static pw q() {
      boolean var0 = wm.h;
      pw var1;
      if (D) {
         var1 = w;
         if (!var0) {
            if (w == null) {
               return null;
            }

            var1 = w.get();
         }

         var1 = var1;
      } else {
         var1 = mf.q;
      }

      return var1;
   }

   public static void P(Supplier<pw> var0) {
      if (!D) {
         throw new IllegalStateException("The streamed Trajectories host requires its bootstrap marker");
      }

      w = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
