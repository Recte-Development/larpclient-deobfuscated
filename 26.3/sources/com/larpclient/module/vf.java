package com.larpclient.module;

import com.larpclient.bb;
import com.larpclient.gw;
import com.larpclient.q6;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;

public abstract class vf extends Module {
   private final z C = this.addSetting(new z("Scan Radius", "Loaded chunks around the player", 4.0, 1.0, 12.0, 1.0));
   private final z Y = this.addSetting(new z("Sections Per Tick", "At most 4096 block reads per matching section", 2.0, 1.0, 8.0, 1.0));
   private final z j = this.addSetting(new z("Rescan Seconds", "Minimum interval between complete scans of a chunk", 2.0, 1.0, 30.0, 1.0));
   private final z I = this.addSetting(new z("Marker Y", "Height of the thin chunk markers", 64.0, -64.0, 320.0, 1.0));
   private final z R = this.addSetting(new z("Max Markers", "Nearest qualifying chunks drawn", 64.0, 1.0, 256.0, 1.0));
   private final com.larpclient.module.i E = this.addSetting(
      new com.larpclient.module.i("Marker Style", "Chunk outline or translucent slab", "Filled", "Box", "Corners", "Filled")
   );
   private final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q("Labels", "Evidence labels on the nearest 24 chunk markers", true));
   private final com.larpclient.module.q x = this.addSetting(new com.larpclient.module.q("Tracers", "Lines from the camera to chunk markers", false));
   private final com.larpclient.module.q P = this.addSetting(new com.larpclient.module.q("Notifications", "Deduplicated discoveries, at most one alert per second", true));
   private final com.larpclient.module.q w = this.addSetting(new com.larpclient.module.q("Chat Alerts", "Include coordinates and observed evidence in local chat", true));
   private final com.larpclient.module.q F = this.addSetting(new com.larpclient.module.q("Alert Sound", "Play a local chime for each delivered discovery alert", false));
   private final q6 M = new q6(var1x -> this.addSetting(var1x));
   public static int L;
   private static  String[] e;
   private static  String[] k;

   protected vf(String var1, String var2) {
      super(var1, var2, Category.RENDER, -1);
      this.M.k(() -> true, () -> true, () -> true, () -> this.E.b("Filled"));
      this.C.h(var1x -> this.X("radius changed"));
      this.j.h(var1x -> this.X("rescan interval changed"));
      this.P.h(var1x -> {
         int var10000 = L;
         com.larpclient.loader.a var3 = this.attachedSurvey();
         int var2x = var10000;
         com.larpclient.loader.a var4 = var3;
         if (var2x == 0) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.alertsChanged();
      });
      this.w.N(this.P::getValue);
      this.F.N(this.P::getValue);
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1x -> this.o());
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var1x, var2x) -> {
         int var10000 = L;
         com.larpclient.loader.a var4 = this.attachedSurvey();
         int var3 = var10000;
         com.larpclient.loader.a var5 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               return;
            }

            var5 = var4;
         }

         var5.unload(this.view(), var1x, var2x);
      });
   }

   protected abstract com.larpclient.loader.a survey();

   protected abstract com.larpclient.loader.a attachedSurvey();

   protected abstract com.larpclient.loader.a.b view();

   public List<p<?>> detectionSettings() {
      return List.of();
   }

   public List<p<?>> b() {
      return List.of(this.C, this.Y, this.j);
   }

   public List<p<?>> markerSettings() {
      return List.of(this.I, this.R, this.E, this.g, this.x);
   }

   public List<p<?>> X() {
      return List.of(this.P, this.w, this.F);
   }

   protected final void X(String var1) {
      label16: {
         int var2 = L;
         com.larpclient.loader.a var3 = this.attachedSurvey();
         if (var2 == 0) {
            if (var3 == null) {
               break label16;
            }

            var3.reset(this.view(), var1);
         }

         if (var2 == 0) {
            return;
         }
      }

      com.larpclient.bb.J(this.getName());
   }

   @Override
   public void onEnable() {
      label17: {
         label16: {
            int var1 = L;
            com.larpclient.loader.a var2 = this.attachedSurvey();
            if (var1 == 0) {
               if (var2 == null) {
                  break label16;
               }

               var2.enable(this.view());
            }

            if (var1 == 0) {
               break label17;
            }
         }

         com.larpclient.bb.J(this.getName());
      }

      gw.C("BaseFinding", "{} active: received-data scan, radius {}", this.getName(), this.C.getValue().intValue());
   }

   @Override
   public void onDisable() {
      label17: {
         label16: {
            int var1 = L;
            com.larpclient.loader.a var2 = this.attachedSurvey();
            if (var1 == 0) {
               if (var2 == null) {
                  break label16;
               }

               var2.disable(this.view());
            }

            if (var1 == 0) {
               break label17;
            }
         }

         com.larpclient.bb.J(this.getName());
      }

      gw.a("BaseFinding", "{} released world scan state", this.getName());
   }

   @Override
   public void onTick() {
      int var1 = L;
      vf var10000 = this;
      if (var1 == 0) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this;
      }

      com.larpclient.loader.a var2 = var10000.survey();
      com.larpclient.loader.a var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.view());
   }

   private void o() {
      int var1 = L;
      vf var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      com.larpclient.loader.a var2 = var10000.survey();
      com.larpclient.loader.a var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.draw(this.view());
   }

   @Override
   public String getStatus() {
      int var10000 = L;
      com.larpclient.loader.a var2 = this.attachedSurvey();
      int var1 = var10000;
      com.larpclient.loader.a var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return 0 + " chunks";
         }

         var3 = var2;
      }

      return var3.size() + " chunks";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   protected abstract class i implements com.larpclient.loader.a.b {
      @Override
      public String name() {
         return vf.this.getName();
      }

      @Override
      public boolean runtimeActive() {
         return vf.this.isRuntimeActive();
      }

      @Override
      public boolean inGame() {
         return vf.this.isInGame();
      }

      @Override
      public double radius() {
         return vf.this.C.getValue();
      }

      @Override
      public int sectionsPerTick() {
         return vf.this.Y.getValue().intValue();
      }

      @Override
      public long rescanSeconds() {
         return vf.this.j.getValue().longValue();
      }

      @Override
      public double markerY() {
         return vf.this.I.getValue();
      }

      @Override
      public int markerLimit() {
         return vf.this.R.getValue().intValue();
      }

      @Override
      public String markerStyle() {
         return vf.this.E.getValue();
      }

      @Override
      public boolean labels() {
         return vf.this.g.getValue();
      }

      @Override
      public boolean tracers() {
         return vf.this.x.getValue();
      }

      @Override
      public boolean notifications() {
         return vf.this.P.getValue();
      }

      @Override
      public boolean chatAlerts() {
         return vf.this.w.getValue();
      }

      @Override
      public boolean alertSound() {
         return vf.this.F.getValue();
      }

      @Override
      public q6 style() {
         return vf.this.M;
      }

      @Override
      public void alert(String var1) {
         com.larpclient.bb.C(vf.this.getName(), var1);
      }

      @Override
      public void dismissAlerts() {
         com.larpclient.bb.J(vf.this.getName());
      }
   }
}
