package com.larpclient.module;

import com.larpclient.pe;
import com.larpclient.loader.n_;
import com.larpclient.loader.features.q8.m6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public final class da extends vf {
   private static  boolean K;
   private static Supplier<n_> v;
   private static Supplier<n_> J;
   private final com.larpclient.module.z t = this.addSetting(new com.larpclient.module.z("Max Scan Y", "Highest growth/light height to inspect, capped at Y60", 48.0, -64.0, 60.0, 1.0));
   private final com.larpclient.module.z V = this.addSetting(new com.larpclient.module.z("Min Mature Clusters", "Visible mature amethyst required per chunk; natural geodes can match", 8.0, 1.0, 128.0, 1.0));
   private final com.larpclient.module.z p = this.addSetting(new com.larpclient.module.z("Min Mature Percent", "Mature clusters as a share of clusters plus buds", 80.0, 50.0, 100.0, 5.0));
   private final com.larpclient.module.z T = this.addSetting(new com.larpclient.module.z("Sensitivity", "Higher requires more evidence: 5 points per step", 3.0, 1.0, 10.0, 1.0));
   private final com.larpclient.module.z z = this.addSetting(new com.larpclient.module.z("Min Scan Y", "Lowest growth/light height", -64.0, -64.0, 60.0, 1.0));
   private final com.larpclient.module.q d = this.addSetting(new com.larpclient.module.q("Amethyst Light", "Server light 5 beside received amethyst; possible grown clusters", true));
   private final com.larpclient.module.q n = this.addSetting(new com.larpclient.module.q("Kelp", "Tall or max-age kelp columns", true));
   private final com.larpclient.module.q Q;
   private final com.larpclient.module.q H;
   private final com.larpclient.module.q o;
   private final com.larpclient.module.q N;
   private final com.larpclient.module.q c;
   private final com.larpclient.module.z r;
   private final com.larpclient.module.q b;
   private final n_ s;
   private final da.z B;
   private static  String[] a;
   private static  String[] f;

   public da() {
      super("SusChunkFinder", "Marks spots where players might have been, using growth and light clues");
      int var10000 = vf.L;
      this.Q = this.addSetting(new com.larpclient.module.q("Bamboo", "Bamboo columns at least 12 blocks tall", true));
      this.H = this.addSetting(new com.larpclient.module.q("Berries", "Fully mature sweet berry bushes", true));
      this.o = this.addSetting(new com.larpclient.module.q("Vines", "Hanging vines at least 7 blocks long", true));
      int var1 = var10000;
      this.N = this.addSetting(new com.larpclient.module.q("Dripstone", "Downward spikes at least 5 blocks long", true));
      this.c = this.addSetting(new com.larpclient.module.q("Smart Mode", "Combine neighbouring clue chunks into scored zones", true));
      this.r = this.addSetting(new com.larpclient.module.z("Merge Radius", "Chunk distance linking clues into zones", 1.0, 1.0, 4.0, 1.0));
      this.b = this.addSetting(new com.larpclient.module.q("Centroid Marker", "Show the centre of qualifying zones", true));
      this.s = K ? null : new m6();
      this.B = new da.z();
      pe.H();
      Iterator var2 = this.detectionSettings().iterator();

      while (true) {
         if (var2.hasNext()) {
            p var4 = (p)var2.next();
            if (var1 != 0) {
               break;
            }

            p var3 = var4;
            var3.h(var1x -> this.X("detection changed"));
            if (var1 == 0) {
               continue;
            }
         }

         this.r.N(this.c::getValue);
         this.b.N(this.c::getValue);
         break;
      }
   }

   @Override
   public List<p<?>> detectionSettings() {
      return List.of(this.t, this.V, this.p, this.T, this.z, this.d, this.n, this.Q, this.H, this.o, this.N, this.c, this.r);
   }

   @Override
   public List<p<?>> markerSettings() {
      ArrayList var1 = new ArrayList<>(super.markerSettings());
      var1.add(this.b);
      return List.copyOf(var1);
   }

   protected n_ survey() {
      int var1 = vf.L;
      n_ var2;
      if (K) {
         var2 = v;
         if (var1 == 0) {
            if (v == null) {
               return null;
            }

            var2 = v.get();
         }

         var2 = var2;
      } else {
         var2 = this.s;
      }

      return var2;
   }

   protected n_ attachedSurvey() {
      int var1 = vf.L;
      n_ var2;
      if (K) {
         var2 = J;
         if (var1 == 0) {
            if (J == null) {
               return null;
            }

            var2 = J.get();
         }

         var2 = var2;
      } else {
         var2 = this.s;
      }

      return var2;
   }

   @Override
   protected com.larpclient.loader.a.b view() {
      return this.B;
   }

   public static void o(Supplier<n_> var0, Supplier<n_> var1) {
      if (!K) {
         throw new IllegalStateException("The streamed SusChunkFinder host requires its bootstrap marker");
      }

      v = Objects.requireNonNull(var0);
      J = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }

   private final class z extends vf.i implements n_.r {
      @Override
      public int maximumScanY() {
         return da.this.t.getValue().intValue();
      }

      @Override
      public int minimumScanY() {
         return da.this.z.getValue().intValue();
      }

      @Override
      public int minimumMatureClusters() {
         return da.this.V.getValue().intValue();
      }

      @Override
      public int minimumMaturePercent() {
         return da.this.p.getValue().intValue();
      }

      @Override
      public int sensitivity() {
         return da.this.T.getValue().intValue();
      }

      @Override
      public boolean amethystLight() {
         return da.this.d.getValue();
      }

      @Override
      public boolean kelp() {
         return da.this.n.getValue();
      }

      @Override
      public boolean bamboo() {
         return da.this.Q.getValue();
      }

      @Override
      public boolean berries() {
         return da.this.H.getValue();
      }

      @Override
      public boolean vines() {
         return da.this.o.getValue();
      }

      @Override
      public boolean dripstone() {
         return da.this.N.getValue();
      }

      @Override
      public boolean smartMode() {
         return da.this.c.getValue();
      }

      @Override
      public int mergeRadius() {
         return da.this.r.getValue().intValue();
      }

      @Override
      public boolean centroidMarker() {
         return da.this.b.getValue();
      }
   }
}
