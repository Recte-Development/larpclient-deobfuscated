package com.larpclient.module;

import com.larpclient.loader.ug;
import com.larpclient.loader.features.q8.jr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public final class v5 extends vf {
   private static  boolean Q;
   private static Supplier<ug> i;
   private static Supplier<ug> O;
   private final com.larpclient.module.i K = this.addSetting(
      new com.larpclient.module.i("Detection", "Conservative: dedicated blocks. Balanced: storage plus utilities. Broad: more possible structures", "Balanced", "Conservative", "Balanced", "Broad")
   );
   private final z h = this.addSetting(new z("Min Storage", "Ordinary storage required in one 16-block height band; dedicated clues bypass this", 4.0, 1.0, 64.0, 1.0));
   private final z p;
   private final z c;
   private final z B;
   private final z z;
   private final com.larpclient.module.q a;
   private final com.larpclient.module.q H;
   private final com.larpclient.module.i s;
   private final com.larpclient.module.q U;
   private static v5 G;
   private final com.larpclient.module.q f;
   private final ug u;
   private final v5.k v;
   private static  String[] b;
   private static  String[] d;

   public v5() {
      super("Base Finder", "Looks through loaded blocks for signs of a base");
      int var10000 = vf.L;
      this.p = this.addSetting(new z("Min Utilities", "Crafting/workstation blocks supporting ordinary storage in Balanced detection", 2.0, 1.0, 32.0, 1.0));
      this.c = this.addSetting(new z("Min Ender Chests", "Ender chests needed in one 16-block height band outside the End", 1.0, 1.0, 64.0, 1.0));
      this.B = this.addSetting(new z("Min Scan Y", "Lowest received block height to inspect", -64.0, -64.0, 60.0, 1.0));
      int var1 = var10000;
      this.z = this.addSetting(new z("Max Scan Y", "Highest block height to inspect, capped at Y60", 60.0, -64.0, 60.0, 1.0));
      this.a = this.addSetting(new com.larpclient.module.q("Terrain Clues", "Include deepslate placement evidence in Broad detection; never proof on its own", true));
      this.H = this.addSetting(new com.larpclient.module.q("Base Boxes", "Outline the detected building evidence as well as its chunk", true));
      this.s = this.addSetting(
         new com.larpclient.module.i("Base Style", "Box style for the detected building evidence", "Box", "Box", "Corners", "Filled")
      );
      this.U = this.addSetting(new com.larpclient.module.q("Visibility Diagnostic", "Experimental received-data observations in latest.log; does not recover hidden blocks", false));
      this.f = this.addSetting(new com.larpclient.module.q("Honey Clues", "Full hives or nests after 10 seconds loaded; natural bee activity can qualify", true));
      this.u = Q ? null : new jr();
      this.v = new v5.k();
      Iterator var2 = this.detectionSettings().iterator();

      while (true) {
         if (var2.hasNext()) {
            p var3 = (p)var2.next();
            if (var1 != 0) {
               break;
            }

            var3.h(var1x -> this.X("detection changed"));
            if (var1 == 0) {
               continue;
            }
         }

         this.h.N(() -> {
            int var1x = vf.L;
            boolean var10000x = this.K.getValue().equals("Conservative");
            if (var1x == 0) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.p.N(() -> this.K.getValue().equals("Balanced"));
         this.a.N(() -> this.K.getValue().equals("Broad"));
         this.s.N(this.H::getValue);
         G = this;
         this.U.h(var1x -> {
            int var10000x = vf.L;
            ug var3x = this.attachedSurvey();
            int var2x = var10000x;
            ug var4 = var3x;
            if (var2x == 0) {
               if (var3x == null) {
                  return;
               }

               var4 = var3x;
            }

            var4.diagnosticChanged(this.v);
         });
         ClientChunkEvents.CHUNK_LOAD.register((Load)(var1x, var2x) -> {
            int var3x = vf.L;
            v5 var10000x = this;
            if (var3x == 0) {
               if (!this.B()) {
                  return;
               }

               var10000x = this;
            }

            ug var4 = var10000x.survey();
            ug var5 = var4;
            if (var3x == 0) {
               if (var4 == null) {
                  return;
               }

               var5 = var4;
            }

            var5.observeChunk(this.v, var1x, var2x);
         });
         break;
      }

      if (Module.Z) {
         vf.L = ++var1;
      }
   }

   @Override
   public List<p<?>> detectionSettings() {
      return List.of(this.K, this.h, this.p, this.c, this.B, this.z, this.a, this.f);
   }

   @Override
   public List<p<?>> markerSettings() {
      ArrayList var1 = new ArrayList<>(super.markerSettings());
      var1.add(this.H);
      var1.add(this.s);
      return List.copyOf(var1);
   }

   public List<p<?>> G() {
      return List.of(this.U);
   }

   private boolean B() {
      int var1 = vf.L;
      v5 var10000 = this;
      if (var1 == 0) {
         if (!this.U.getValue()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.isRuntimeActive();
      return var1 != 0 ? var2 : var2;
   }

   public static void Q(ClientLevel var0, BlockPos var1, BlockState var2) {
      v5 var4 = G;
      int var3 = vf.L;
      v5 var10000 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         var10000 = var4;
      }

      if (var3 == 0) {
         if (!var10000.B()) {
            return;
         }

         var10000 = var4;
      }

      ug var5 = var10000.survey();
      ug var6 = var5;
      if (var3 == 0) {
         if (var5 == null) {
            return;
         }

         var6 = var5;
      }

      var6.observeServerUpdate(var4.v, var0, var1, var2);
   }

   @Override
   public String getStatus() {
      int var1;
      ug var2;
      int var5;
      label47: {
         label50: {
            var5 = vf.L;
            var2 = this.attachedSurvey();
            var1 = var5;
            ug var4 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  break label50;
               }

               var4 = var2;
            }

            var5 = (var4.diagnosticPaused() ? 1 : 0);
            if (var1 != 0) {
               break label47;
            }

            if (var5 != 0) {
               var5 = 1;
               break label47;
            }
         }

         var5 = 0;
      }

      boolean var3 = (boolean)(var5 != 0);
      String var6 = super.getStatus();
      int var10001 = this.U.getValue();
      if (var1 == 0) {
         if (!(var10001 != 0)) {
            return var6 + "";
         }

         var10001 = (var3 ? 1 : 0);
      }

      String var7;
      if (var10001 != 0) {
         var7 = " \u00b7 diagnostic paused";
      } else {
         label29: {
            ug var8 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  var10001 = 0;
                  break label29;
               }

               var8 = var2;
            }

            var10001 = var8.diagnosticObservations();
         }

         var7 = " · diagnostic: " + var10001 + " observations";
      }

      return var6 + var7;
   }

   protected ug survey() {
      int var1 = vf.L;
      ug var2;
      if (Q) {
         var2 = i;
         if (var1 == 0) {
            if (i == null) {
               return null;
            }

            var2 = i.get();
         }

         var2 = var2;
      } else {
         var2 = this.u;
      }

      return var2;
   }

   protected ug attachedSurvey() {
      int var1 = vf.L;
      ug var2;
      if (Q) {
         var2 = O;
         if (var1 == 0) {
            if (O == null) {
               return null;
            }

            var2 = O.get();
         }

         var2 = var2;
      } else {
         var2 = this.u;
      }

      return var2;
   }

   @Override
   protected com.larpclient.loader.a.b view() {
      return this.v;
   }

   public static void R(Supplier<ug> var0, Supplier<ug> var1) {
      if (!Q) {
         throw new IllegalStateException("The streamed Base Finder host requires its bootstrap marker");
      }

      i = Objects.requireNonNull(var0);
      O = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }

   private final class k extends vf.i implements ug.c {
      @Override
      public String detection() {
         return v5.this.K.getValue();
      }

      @Override
      public int minimumStorage() {
         return v5.this.h.getValue().intValue();
      }

      @Override
      public int minimumUtilities() {
         return v5.this.p.getValue().intValue();
      }

      @Override
      public int minimumEnderChests() {
         return v5.this.c.getValue().intValue();
      }

      @Override
      public int minimumScanY() {
         return v5.this.B.getValue().intValue();
      }

      @Override
      public int maximumScanY() {
         return v5.this.z.getValue().intValue();
      }

      @Override
      public boolean terrainClues() {
         return v5.this.a.getValue();
      }

      @Override
      public boolean honeyClues() {
         return v5.this.f.getValue();
      }

      @Override
      public boolean baseBoxes() {
         return v5.this.H.getValue();
      }

      @Override
      public String baseStyle() {
         return v5.this.s.getValue();
      }

      @Override
      public boolean visibilityDiagnostic() {
         return v5.this.U.getValue();
      }
   }
}
