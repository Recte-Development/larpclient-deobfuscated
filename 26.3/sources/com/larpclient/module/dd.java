package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.um;
import com.larpclient.loader.features.q8.m7;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;

public final class dd extends Module {
   private static  boolean u;
   private static Supplier<um> P;
   private static Supplier<um> k;
   private final z g = this.addSetting(new z(b(-28627, -30520), b(-28631, -21094), -50.0, -64.0, 16.0, 1.0));
   private final z v = this.addSetting(new z(b(-28629, 8484), b(-28636, 32600), 8.0, 1.0, 12.0, 1.0));
   private final z E = this.addSetting(new z(b(-28630, -31539), b(-28635, -14076), 160.0, 0.0, 255.0, 1.0));
   private final z W = this.addSetting(new z(b(-28633, -5552), b(-28632, 21011), 16384.0, 1024.0, 65536.0, 1024.0));
   private final um l;
   private final dd.i M;
   private static  String[] a;
   private static  String[] b;

   public dd() {
      super(b(-28626, -22776), b(-28628, -28800), Category.RENDER, -1);
      this.l = u ? null : new m7();
      this.M = new dd.i();
      this.g.h(var1 -> this.Y());
      this.v.h(var1 -> this.Y());
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1 -> this.K());
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var1, var2) -> {
         int var10000 = vf.L;
         um var4 = this.y();
         int var3 = var10000;
         um var5 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               return;
            }

            var5 = var4;
         }

         var5.unload(var1, var2);
      });
   }

   public List<p<?>> Y() {
      return List.of(this.g, this.v);
   }

   public List<p<?>> q() {
      return List.of(this.E, this.W);
   }

   private void Y$V() {
      int var10000 = vf.L;
      um var2 = this.y();
      int var1 = var10000;
      um var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   @Override
   public void onEnable() {
      int var1 = vf.L;
      um var2 = this.y();
      if (var1 == 0) {
         if (var2 != null) {
            var2.start(getMc().level);
         }

         gw.C(b(-28637, -29186), b(-28640, 29060), this.g.getValue(), this.v.getValue());
      }
   }

   @Override
   public void onDisable() {
      int var1;
      um var2;
      String var4;
      int var5;
      String var10000;
      Object[] var10002;
      label24: {
         int var10001 = vf.L;
         var2 = this.y();
         var1 = var10001;
         var10000 = b(-28638, -11893);
         var4 = b(-28625, 9363);
         var10002 = new Object[1];
         um var10005 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               var5 = 0;
               break label24;
            }

            var10005 = var2;
         }

         var5 = var10005.trackedChunks();
      }

      var10002[0] = var5;
      gw.a(var10000, var4, var10002);
      um var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.stop();
   }

   @Override
   public void onTick() {
      int var1 = vf.L;
      dd var10000 = this;
      if (var1 == 0) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this;
      }

      um var2 = var10000.l();
      um var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.M);
   }

   private void K() {
      int var1 = vf.L;
      dd var10000 = this;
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

      um var2 = var10000.l();
      um var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.draw(this.M);
   }

   @Override
   public String getStatus() {
      int var10000 = vf.L;
      um var2 = this.y();
      int var1 = var10000;
      um var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return 0 + " lit chunks";
         }

         var3 = var2;
      }

      return var3.litChunks() + " lit chunks";
   }

   private um l() {
      int var1 = vf.L;
      um var2;
      if (u) {
         var2 = P;
         if (var1 == 0) {
            if (P == null) {
               return null;
            }

            var2 = P.get();
         }

         var2 = var2;
      } else {
         var2 = this.l;
      }

      return var2;
   }

   private um y() {
      int var1 = vf.L;
      um var2;
      if (u) {
         var2 = k;
         if (var1 == 0) {
            if (k == null) {
               return null;
            }

            var2 = k.get();
         }

         var2 = var2;
      } else {
         var2 = this.l;
      }

      return var2;
   }

   public static void j(Supplier<um> var0, Supplier<um> var1) {
      if (!u) {
         throw new IllegalStateException(b(-28634, -17188));
      }

      P = Objects.requireNonNull(var0);
      k = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class i implements um.i {
      @Override
      public int maximumY() {
         return dd.this.g.getValue().intValue();
      }

      @Override
      public int radius() {
         return dd.this.v.getValue().intValue();
      }

      @Override
      public double alpha() {
         return dd.this.E.getValue();
      }

      @Override
      public int renderLimit() {
         return dd.this.W.getValue().intValue();
      }
   }
}
