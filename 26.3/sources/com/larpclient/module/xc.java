package com.larpclient.module;

import com.larpclient.q6;
import com.larpclient.loader.ur;
import com.larpclient.loader.features.q8.m_;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;

public class xc extends Module {
   private static  boolean s;
   private static Supplier<ur> J;
   private final z U = this.addSetting(new z("Range", "Max render range", 48.0, 8.0, 128.0, 8.0));
   private final z Y = this.addSetting(new z("Max Items", "Nearest drops drawn", 128.0, 16.0, 512.0, 16.0));
   private final i W = this.addSetting(new i("Mode", "Drop highlight style", "Corners", "Box", "Corners", "Filled"));
   private final com.larpclient.module.q I = this.addSetting(new com.larpclient.module.q("XP Orbs", "Include experience orbs", false));
   private final com.larpclient.module.q o = this.addSetting(new com.larpclient.module.q("Labels", "Item name, count and distance within 24 blocks", true));
   private final q6 R = new q6(var1 -> this.addSetting(var1));
   private final ur.k x = new ur.k(this.U, this.Y, this.W, this.I, this.o, this.R);
   private static  String[] a;
   private static  String[] b;

   public xc() {
      super("ItemESP", "Highlights dropped items and XP orbs", Category.RENDER, -1);
      this.R.k(() -> true, () -> true, () -> true, () -> this.W.b("Filled"));
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1 -> this.U());
   }

   @com.larp.l
   private void U() {
      boolean var1 = wm.h;
      xc var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.isInGame()) {
         ur var2 = B();
         ur var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         var3.draw(this.x);
      }
   }

   private static ur B() {
      boolean var0 = wm.h;
      ur var1;
      if (s) {
         var1 = J;
         if (!var0) {
            if (J == null) {
               return null;
            }

            var1 = J.get();
         }

         var1 = var1;
      } else {
         var1 = m_.G;
      }

      return var1;
   }

   public static void p(Supplier<ur> var0) {
      if (!s) {
         throw new IllegalStateException("The streamed ItemESP host requires its bootstrap marker");
      }

      J = Objects.requireNonNull(var0);
   }

   public List<p<?>> v() {
      return List.of(this.W, this.U, this.I, this.o);
   }

   public List<p<?>> L() {
      ArrayList var1 = new ArrayList<>(this.R.l());
      var1.addAll(this.R.f());
      var1.addAll(this.R.P());
      return List.copyOf(var1);
   }

   public List<p<?>> V() {
      return List.of(this.Y);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
