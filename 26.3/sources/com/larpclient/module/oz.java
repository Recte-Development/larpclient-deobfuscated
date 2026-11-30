package com.larpclient.module;

import com.larpclient.q6;
import com.larpclient.loader.n3;
import com.larpclient.loader.features.q8.jl;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;

public class oz extends Module {
   private static  boolean L;
   private static Supplier<n3> j;
   private final com.larpclient.module.q c = this.addSetting(new com.larpclient.module.q("Players", "Trace players", true));
   private final com.larpclient.module.q F = this.addSetting(new com.larpclient.module.q("Mobs", "Trace hostile mobs", false));
   private final com.larpclient.module.q t = this.addSetting(new com.larpclient.module.q("Animals", "Trace animals", false));
   private final z e = this.addSetting(new z("Range", "Max tracer range", 96.0, 16.0, 256.0, 8.0));
   private final z o = this.addSetting(new z("Max Entities", "Nearest targets drawn", 64.0, 8.0, 256.0, 8.0));
   private final q6 f = new q6(var1 -> this.addSetting(var1), false);
   private final n3.r w = new n3.r(this.c, this.F, this.t, this.e, this.o, this.f);
   private static  String[] a;
   private static  String[] b;

   public oz() {
      super("Tracers", "Draws lines to entities", Category.RENDER, -1);
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1 -> this.t());
   }

   @com.larp.l
   private void t() {
      boolean var1 = wm.h;
      oz var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.isInGame()) {
         n3 var2 = P();
         n3 var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         var3.draw(this.w);
      }
   }

   private static n3 P() {
      boolean var0 = wm.h;
      n3 var1;
      if (L) {
         var1 = j;
         if (!var0) {
            if (j == null) {
               return null;
            }

            var1 = j.get();
         }

         var1 = var1;
      } else {
         var1 = jl.Q;
      }

      return var1;
   }

   public static void L(Supplier<n3> var0) {
      if (!L) {
         throw new IllegalStateException("The streamed Tracers host requires its bootstrap marker");
      }

      j = Objects.requireNonNull(var0);
   }

   public List<p<?>> g() {
      return List.of(this.c, this.F, this.t);
   }

   public List<p<?>> y() {
      ArrayList var1 = new ArrayList<>(List.of(this.e));
      var1.addAll(this.f.l());
      var1.addAll(this.f.f());
      return List.copyOf(var1);
   }

   public List<p<?>> N() {
      return List.of(this.o);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
