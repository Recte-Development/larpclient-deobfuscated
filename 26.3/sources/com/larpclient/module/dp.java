package com.larpclient.module;

import com.larpclient.loader.features.q8.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public final class dp extends vf {
   private static  boolean O;
   private static Supplier<com.larpclient.loader.f> f;
   private static Supplier<com.larpclient.loader.f> b;
   private final com.larpclient.module.q h = this.addSetting(new com.larpclient.module.q("Trial Spawners", "Also find received trial spawners", false));
   private final com.larpclient.module.q N = this.addSetting(new com.larpclient.module.q("Spawner Boxes", "Outline exact received spawner positions", true));
   private final com.larpclient.module.q T = this.addSetting(new com.larpclient.module.q("Spawner Labels", "Received mob type, coordinates and distance", true));
   private final com.larpclient.module.q p = this.addSetting(new com.larpclient.module.q("Range Rings", "16-block reference ring; server activation ranges can differ", true));
   private final com.larpclient.module.q J = this.addSetting(new com.larpclient.module.q("Spawner Tracers", "Lines from the camera to exact spawner positions", false));
   private final com.larpclient.loader.f r;
   private final dp.a X;
   private static  String[] a;
   private static  String[] c;

   public dp() {
      super("SpawnerFinder", "Highlights loaded spawners and shows what mob they spawn");
      this.r = O ? null : new m2();
      this.X = new dp.a();
      this.h.h(var1 -> this.X("spawner types changed"));
   }

   @Override
   public List<p<?>> detectionSettings() {
      return List.of(this.h);
   }

   @Override
   public List<p<?>> markerSettings() {
      ArrayList var1 = new ArrayList<>(super.markerSettings());
      var1.addAll(List.of(this.N, this.T, this.p, this.J));
      return List.copyOf(var1);
   }

   protected com.larpclient.loader.f survey() {
      int var1 = vf.L;
      com.larpclient.loader.f var2;
      if (O) {
         var2 = f;
         if (var1 == 0) {
            if (f == null) {
               return null;
            }

            var2 = f.get();
         }

         var2 = var2;
      } else {
         var2 = this.r;
      }

      return var2;
   }

   protected com.larpclient.loader.f attachedSurvey() {
      int var1 = vf.L;
      com.larpclient.loader.f var2;
      if (O) {
         var2 = b;
         if (var1 == 0) {
            if (b == null) {
               return null;
            }

            var2 = b.get();
         }

         var2 = var2;
      } else {
         var2 = this.r;
      }

      return var2;
   }

   @Override
   protected com.larpclient.loader.a.b view() {
      return this.X;
   }

   public static void S(Supplier<com.larpclient.loader.f> var0, Supplier<com.larpclient.loader.f> var1) {
      if (!O) {
         throw new IllegalStateException("The streamed SpawnerFinder host requires its bootstrap marker");
      }

      f = Objects.requireNonNull(var0);
      b = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }

   private final class a extends vf.i implements com.larpclient.loader.f.c {
      @Override
      public boolean trialSpawners() {
         return dp.this.h.getValue();
      }

      @Override
      public boolean spawnerBoxes() {
         return dp.this.N.getValue();
      }

      @Override
      public boolean spawnerLabels() {
         return dp.this.T.getValue();
      }

      @Override
      public boolean rangeRings() {
         return dp.this.p.getValue();
      }

      @Override
      public boolean spawnerTracers() {
         return dp.this.J.getValue();
      }
   }
}
