package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.p5;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;

public final class db extends Module {
   private static  boolean L;
   private static Supplier<p5> F;
   private static Supplier<p5> c;
   private final z s = this.addSetting(new z("Opacity", "Fill alpha of passage boxes, from 0 to 255", 60.0, 0.0, 255.0, 1.0));
   private final f h = this.addSetting(new f("1x1 Color", "One-block-wide enclosed passages", -6283024));
   private final f t = this.addSetting(new f("3x1 Color", "Three-block-wide enclosed passages", -12058494));
   private final z f = this.addSetting(new z("Marker Limit", "Nearest boxes submitted in dense terrain", 4096.0, 256.0, 16384.0, 256.0));
   private final p5 H;
   private final db.k z;
   private static db O;
   private static  String[] a;
   private static  String[] b;

   public db() {
      super("Holes ESP", "Finds closed off vertical shafts in loaded terrain", Category.RENDER, -1);
      this.H = L ? null : new com.larpclient.loader.features.q8.s();
      this.z = new db.k();
      O = this;
      this.f.h(var1 -> {
         int var10000 = vf.L;
         p5 var3 = this.h();
         int var2 = var10000;
         p5 var4 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.markersChanged(this.z);
      });
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1 -> this.q());
      ClientChunkEvents.CHUNK_LOAD.register((Load)(var1, var2) -> {
         int var3 = vf.L;
         db var10000 = this;
         if (var3 == 0) {
            if (!this.isRuntimeActive()) {
               return;
            }

            var10000 = this;
         }

         p5 var4 = var10000.h();
         p5 var5 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               return;
            }

            var5 = var4;
         }

         var5.chunkLoaded(var1, var2);
      });
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var1, var2) -> {
         int var10000 = vf.L;
         p5 var4 = this.h();
         int var3 = var10000;
         p5 var5 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               return;
            }

            var5 = var4;
         }

         var5.chunkUnloaded(this.z, var1, var2, this.isInGame());
      });
   }

   public List<p<?>> f() {
      return List.of(this.s, this.h, this.t);
   }

   public List<p<?>> z() {
      return List.of(this.f);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   @Override
   public void onEnable() {
      int var1 = vf.L;
      p5 var2 = this.h();
      if (var1 == 0) {
         if (var2 != null) {
            var2.start(getMc().level);
         }

         gw.C("BaseFinding", "Holes ESP active: four-level collision passages, {} reads/tick", 8192);
      }
   }

   @Override
   public void onDisable() {
      int var1 = vf.L;
      p5 var2 = this.h();
      if (var1 == 0) {
         if (var2 != null) {
            var2.stop();
         }

         gw.a("BaseFinding", "Holes ESP released scan and marker state");
      }
   }

   public static void Z(ClientLevel var0, BlockPos var1) {
      db var3 = O;
      int var2 = vf.L;
      db var10000 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return;
         }

         var10000 = var3;
      }

      boolean var5 = var10000.isRuntimeActive();
      if (var2 == 0) {
         if (!var5) {
            return;
         }

         var5 = getMc().isSameThread();
      }

      if (var5) {
         p5 var4 = var3.h();
         p5 var6 = var4;
         if (var2 == 0) {
            if (var4 == null) {
               return;
            }

            var6 = var4;
         }

         var6.blockUpdate(var0, var1);
      }
   }

   @Override
   public void onTick() {
      int var1 = vf.L;
      db var10000 = this;
      if (var1 == 0) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this;
      }

      p5 var2 = var10000.s();
      p5 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.z);
   }

   @com.larp.l
   private void q() {
      int var1 = vf.L;
      db var10000 = this;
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

      p5 var2 = var10000.s();
      p5 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.draw(this.z);
   }

   @Override
   public String getStatus() {
      int var10000 = vf.L;
      p5 var2 = this.h();
      int var1 = var10000;
      p5 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return 0 + " passages";
         }

         var3 = var2;
      }

      return var3.passages() + " passages";
   }

   private p5 s() {
      int var1 = vf.L;
      p5 var2;
      if (L) {
         var2 = F;
         if (var1 == 0) {
            if (F == null) {
               return null;
            }

            var2 = F.get();
         }

         var2 = var2;
      } else {
         var2 = this.H;
      }

      return var2;
   }

   private p5 h() {
      int var1 = vf.L;
      p5 var2;
      if (L) {
         var2 = c;
         if (var1 == 0) {
            if (c == null) {
               return null;
            }

            var2 = c.get();
         }

         var2 = var2;
      } else {
         var2 = this.H;
      }

      return var2;
   }

   public static void w(Supplier<p5> var0, Supplier<p5> var1) {
      if (!L) {
         throw new IllegalStateException("The streamed Holes ESP host requires its bootstrap marker");
      }

      F = Objects.requireNonNull(var0);
      c = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class k implements p5.h {
      @Override
      public int opacity() {
         return db.this.s.getValue().intValue();
      }

      @Override
      public int singleColor() {
         return db.this.h.getValue();
      }

      @Override
      public int wideColor() {
         return db.this.t.getValue();
      }

      @Override
      public long markerLimit() {
         return db.this.f.getValue().longValue();
      }
   }
}
