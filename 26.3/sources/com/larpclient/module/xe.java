package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.h4;
import com.larpclient.loader.ni;
import com.larpclient.loader.features.q8.bg;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

public class xe extends Module {
   private static  boolean h;
   private static Supplier<ni> R;
   private static Supplier<ni> e;
   private final com.larpclient.module.q a = this.addSetting(new com.larpclient.module.q("Players", "Show for players", true));
   private final com.larpclient.module.q G = this.addSetting(new com.larpclient.module.q("Self Nametag", "Show your own tag in third person or a detached camera", false));
   private final com.larpclient.module.q D = this.addSetting(new com.larpclient.module.q("Mobs", "Show for hostile mobs", false));
   private final com.larpclient.module.q o = this.addSetting(new com.larpclient.module.q("Animals", "Show for animals", false));
   private final com.larpclient.module.q B = this.addSetting(new com.larpclient.module.q("Health", "Show current health", true));
   private final com.larpclient.module.q d = this.addSetting(new com.larpclient.module.q("Distance", "Show distance", true));
   private final com.larpclient.module.q A = this.addSetting(new com.larpclient.module.q("Items", "Show armor and held-item icons above the name", true));
   private final z i = this.addSetting(new z("Range", "Max render range", 128.0, 8.0, 512.0, 8.0));
   private final z S = this.addSetting(new z("Scale", "Nametag scale", 1.0, 0.5, 2.0, 0.1));
   private final z K = this.addSetting(new z("Height", "Gap above the entity", 0.25, 0.1, 1.5, 0.05));
   private final z U = this.addSetting(new z("Opacity", "Background opacity", 0.65, 0.0, 1.0, 0.05));
   private final com.larpclient.module.q T = this.addSetting(new com.larpclient.module.q("Background", "Draw label background", true));
   private final ni.d J = new ni.d(this.a, this.G, this.D, this.o, this.B, this.d, this.A, this.i, this.S, this.K, this.U, this.T);
   private final ni x;
   private static  String[] b;
   private static  String[] c;

   public xe() {
      super("Nametags", "Shows names, health and gear above entities", Category.RENDER, -1);
      this.x = h ? null : new bg();
      this.U.N(this.T::getValue);
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(b(-11641, -20086), "nametags"), this::P);
      this.G.h(var0 -> gw.a("Nametags", "Self nametag {} in third person or a detached camera", var0 ? "enabled" : "disabled"));
   }

   public boolean h(Entity var1) {
      boolean var2 = wm.h;
      xe var10000 = this;
      if (!var2) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this;
      }

      ni var3 = var10000.j();
      ni var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.drew(var1.getId());
      return var2 ? var5 : var5;
   }

   public List<p<?>> r() {
      return List.of(this.a, this.G, this.D, this.o);
   }

   public List<p<?>> O() {
      return List.of(this.B, this.d, this.A);
   }

   public List<p<?>> Z() {
      return List.of(this.i, this.S, this.K, this.T, this.U);
   }

   @Override
   public void onEnable() {
      gw.a("Nametags", "Replacement labels suppress native names and below-name scoreboard text");
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      ni var2 = this.c();
      boolean var1 = var10000;
      ni var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private void P(GuiGraphicsExtractor var1, DeltaTracker var2) {
      boolean var3;
      label47: {
         boolean var10000 = wm.h;
         ni var4 = this.c();
         var3 = var10000;
         ni var7 = var4;
         if (!var3) {
            if (var4 == null) {
               break label47;
            }

            var7 = var4;
         }

         var7.clear();
      }

      xe var8 = this;
      if (!var3) {
         if (!this.isOperational()) {
            return;
         }

         var8 = this;
      }

      boolean var9 = var8.isInGame();
      if (!var3) {
         if (!var9) {
            return;
         }

         var9 = mc.gameRenderer.gameRenderState().guiRenderState.isHudHidden;
      }

      if (!var9) {
         var1 = h4.Q(var1, true, false);
         if (var1 != null) {
            ni var5 = this.j();
            ni var10 = var5;
            if (!var3) {
               if (var5 == null) {
                  return;
               }

               var10 = var5;
            }

            var10.render(this.J, var1, var2.getGameTimeDeltaPartialTick(false));
         }
      }
   }

   private ni j() {
      boolean var1 = wm.h;
      ni var2;
      if (h) {
         var2 = R;
         if (!var1) {
            if (R == null) {
               return null;
            }

            var2 = R.get();
         }

         var2 = var2;
      } else {
         var2 = this.x;
      }

      return var2;
   }

   private ni c() {
      boolean var1 = wm.h;
      ni var2;
      if (h) {
         var2 = e;
         if (!var1) {
            if (e == null) {
               return null;
            }

            var2 = e.get();
         }

         var2 = var2;
      } else {
         var2 = this.x;
      }

      return var2;
   }

   public static void S(Supplier<ni> var0, Supplier<ni> var1) {
      if (!h) {
         throw new IllegalStateException("The streamed Nametags host requires its bootstrap marker");
      }

      R = Objects.requireNonNull(var0);
      e = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
