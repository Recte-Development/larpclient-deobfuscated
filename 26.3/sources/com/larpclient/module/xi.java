package com.larpclient.module;

import com.larpclient.h4;
import com.larpclient.q6;
import com.larpclient.loader.features.q8._p;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;

public class xi extends Module {
   private static  boolean B;
   private static Supplier<com.larpclient.loader.q> t;
   private static Supplier<com.larpclient.loader.q> N;
   private final i K = this.addSetting(
      new i(
         "Mode",
         "Box/corners/fill, schematic skeleton, or entity silhouette",
         "Corners",
         "Box",
         "Corners",
         "Filled",
         "Skeleton",
         "Outline",
         "3D Box"
      )
   );
   private final com.larpclient.module.q H = this.addSetting(new com.larpclient.module.q("Players", "Show players", true));
   private final com.larpclient.module.q v = this.addSetting(new com.larpclient.module.q("Mobs", "Show hostile mobs", true));
   private final com.larpclient.module.q V = this.addSetting(new com.larpclient.module.q("Animals", "Show animals", false));
   private final z S = this.addSetting(new z("Range", "Max render distance", 128.0, 8.0, 512.0, 8.0));
   private final q6 A = new q6(var1 -> this.addSetting(var1));
   private final z Y = this.addSetting(new z("Max Entities", "Nearest entities drawn", 128.0, 16.0, 512.0, 16.0));
   private final com.larpclient.module.q s = this.addSetting(new com.larpclient.module.q("Health Bars", "High-contrast screen-space health bar", true));
   private final z f = this.addSetting(new z("Health Width", "Health bar width in GUI pixels", 3.0, 2.0, 6.0, 1.0));
   private final com.larpclient.module.q d = this.addSetting(new com.larpclient.module.q("Health Text", "Show numeric HP beneath the health bar", true));
   private static xi w;
   private final com.larpclient.module.q C = this.addSetting(new com.larpclient.module.q("Notifications", "Notify when new player enters range", false));
   private final com.larpclient.loader.q.l J = new com.larpclient.loader.q.l(
      this.K, this.H, this.v, this.V, this.S, this.A, this.Y, this.s, this.f, this.d, this.C
   );
   private final com.larpclient.loader.q b;
   private static  String[] a;
   private static  String[] c;

   public xi() {

      super("ESP", "Lets you see entities through walls", Category.RENDER, -1);
      this.b = B ? null : new _p();
      w = this;
      this.f.N(this.s::getValue);
      this.d.N(this.s::getValue);
      this.A.k(() -> true, () -> {
         boolean var1 = wm.h;
         boolean var10000 = this.K.b("Outline");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      }, () -> {
         boolean var1 = wm.h;
         boolean var10000 = this.K.b("Outline");
         if (!var1) {
            if (var10000) {
               var10000 = this.s.getValue();
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      }, () -> this.K.b("Filled"));
      LevelRenderEvents.BEFORE_GIZMOS.register(this::G);
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(b(-22436, -27874), "entity_esp"), this::r);
   }

   @Override
   public void onEnable() {
      boolean var10000 = wm.h;
      com.larpclient.loader.q var2 = this.T();
      boolean var1 = var10000;
      com.larpclient.loader.q var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   public List<p<?>> f() {
      return List.of(this.H, this.v, this.V);
   }

   public List<p<?>> N() {
      return List.of(this.K, this.S);
   }

   public List<p<?>> H() {
      return this.A.l();
   }

   public List<p<?>> x() {
      ArrayList var1 = new ArrayList<>(this.A.f());
      var1.addAll(this.A.P());
      return List.copyOf(var1);
   }

   public List<p<?>> Q() {
      return List.of(this.s, this.f, this.d);
   }

   public List<p<?>> c() {
      return List.of(this.Y, this.C);
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      com.larpclient.loader.q var2 = this.T();
      boolean var1 = var10000;
      com.larpclient.loader.q var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   @Override
   public void onTick() {
      boolean var10000 = wm.h;
      com.larpclient.loader.q var2 = this.t();
      boolean var1 = var10000;
      com.larpclient.loader.q var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.J, this.isInGame());
   }

   public static boolean j() {
      boolean var0 = wm.h;
      xi var10000 = w;
      if (!var0) {
         if (w == null) {
            return false;
         }

         var10000 = w;
      }

      if (!var0) {
         if (!var10000.isEnabled()) {
            return false;
         }

         var10000 = w;
      }

      com.larpclient.loader.q var1 = var10000.T();
      com.larpclient.loader.q var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.outlining();
      return var0 ? var3 : var3;
   }

   public static int H(LivingEntity var0) {
      boolean var1 = wm.h;
      xi var10000 = w;
      if (!var1) {
         if (w == null) {
            return 0;
         }

         var10000 = w;
      }

      byte var3 = (byte)(var10000.isOperational() ? 1 : 0);
      if (var1) {
         return var3;
      }

      if (var3 != 0) {
         byte var7 = (byte)(w.K.b("Outline") ? 1 : 0);
         if (var1) {
            return var7;
         }

         if (var7 != 0) {
            byte var8 = (byte)(w.isInGame() ? 1 : 0);
            if (var1) {
               return var8;
            }

            if (var8 != 0) {
               LivingEntity var4 = var0;
               if (!var1) {
                  if (var0 == mc.player) {
                     return 0;
                  }

                  var4 = var0;
               }

               byte var9 = (byte)(var4.isAlive() ? 1 : 0);
               if (var1) {
                  return var9;
               }

               if (var9 != 0) {
                  com.larpclient.loader.q var2 = w.t();
                  com.larpclient.loader.q var5 = var2;
                  if (!var1) {
                     if (var2 == null) {
                        return 0;
                     }

                     var5 = var2;
                  }

                  return var5.outlineColor(w.J, var0);
               }
            }
         }
      }

      return 0;
   }

   @com.larp.l
   private void G(LevelRenderContext var1) {
      boolean var2 = wm.h;
      xi var10000 = this;
      if (!var2) {
         if (!this.isOperational()) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.K.b("3D Box")) {
            return;
         }

         var10000 = this;
      }

      com.larpclient.loader.q var3 = var10000.t();
      com.larpclient.loader.q var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.renderBoxes(this.J);
   }

   private void r(GuiGraphicsExtractor var1, DeltaTracker var2) {
      boolean var3 = wm.h;
      xi var10000 = this;
      if (!var3) {
         if (!this.isOperational()) {
            return;
         }

         var10000 = this;
      }

      boolean var6 = var10000.isInGame();
      if (!var3) {
         if (!var6) {
            return;
         }

         var6 = mc.gameRenderer.gameRenderState().guiRenderState.isHudHidden;
      }

      if (!var6) {
         var1 = h4.Q(var1, true, false);
         if (var1 != null) {
            com.larpclient.loader.q var4 = this.t();
            com.larpclient.loader.q var7 = var4;
            if (!var3) {
               if (var4 == null) {
                  return;
               }

               var7 = var4;
            }

            var7.renderScreen(this.J, var1, var2.getGameTimeDeltaPartialTick(false));
         }
      }
   }

   private com.larpclient.loader.q t() {
      boolean var1 = wm.h;
      com.larpclient.loader.q var2;
      if (B) {
         var2 = t;
         if (!var1) {
            if (t == null) {
               return null;
            }

            var2 = t.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   private com.larpclient.loader.q T() {
      boolean var1 = wm.h;
      com.larpclient.loader.q var2;
      if (B) {
         var2 = N;
         if (!var1) {
            if (N == null) {
               return null;
            }

            var2 = N.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   public static void p(Supplier<com.larpclient.loader.q> var0, Supplier<com.larpclient.loader.q> var1) {
      if (!B) {
         throw new IllegalStateException("The streamed ESP host requires its bootstrap marker");
      }

      t = Objects.requireNonNull(var0);
      N = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
