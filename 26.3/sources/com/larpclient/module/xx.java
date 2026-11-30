package com.larpclient.module;

import com.larpclient.g6;
import com.larpclient.gw;
import com.larpclient.loader.ny;
import com.larpclient.loader.features.q8.m3;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public final class xx extends Module {
   private static  boolean z;
   private static Supplier<ny> P;
   private static Supplier<ny> B;
   private static xx I;
   private final f V = this.addSetting(new f("Color", "Particle tint", -8866817));
   private final z g = this.q("Spawn Rate", "Particles per pearl each tick", 10.0, 1.0, 10.0, 1.0);
   private final z w = this.q("Size", "Billboard width in blocks", 0.3, 0.05, 0.5, 0.01);
   private final z J = this.q("Lifetime", "Seconds", 0.5, 0.5, 3.0, 0.1);
   private final z f = this.q("Spread", "Initial velocity spread", 0.2, 0.01, 0.2, 0.01);
   private final z b = this.q("Gravity", "Downward acceleration per tick", 0.008, 0.0, 0.03, 0.001);
   private final z c = this.q("Fade Speed", "Opacity fade exponent", 2.0, 0.3, 2.0, 0.1);
   private final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q("Color Animation", "Animate the theme gradient", false));
   private final ny y;
   private static  String[] a;
   private static  String[] d;

   public xx() {
      super("Pearl Particles", "Gives ender pearls a glowing trail", Category.VISUALS, -1);
      this.y = z ? null : new m3();
      I = this;
      this.V.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.m.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   public List<p<?>> G() {
      return List.of(this.g, this.w, this.J);
   }

   public List<p<?>> U() {
      return List.of(this.m, this.V);
   }

   public List<p<?>> q() {
      return List.of(this.f, this.b, this.c);
   }

   private z q(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   public static xx z() {
      return I;
   }

   public void X() {
      boolean var10000 = wm.h;
      ny var2 = this.s();
      boolean var1 = var10000;
      ny var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   @Override
   public void onEnable() {
      this.X();
      gw.C(b(8129, 4983), "Enabled; max 32 observed pearls, 4096 particles; source bloom sprite");
   }

   @Override
   public void onDisable() {
      this.X();
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      xx var10000 = this;
      if (!var1) {
         label30:
         if (this.isRuntimeActive()) {
            var10000 = this;
            if (!var1) {
               if (!this.isInGame()) {
                  break label30;
               }

               var10000 = this;
            }

            ny var2 = var10000.K();
            ny var4 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var4 = var2;
            }

            var4.tick(this.getPlayer(), getMc().level, this.g.getValue().intValue(), this.f.getValue(), this.b.getValue(), this.J.getValue());
            return;
         }

         var10000 = this;
      }

      var10000.X();
   }

   public boolean S(double var1) {
      boolean var3 = wm.h;
      boolean var10000 = this.isRuntimeActive();
      if (!var3) {
         label39:
         if (var10000) {
            xx var5 = this;
            if (!var3) {
               if (!this.isInGame()) {
                  break label39;
               }

               var5 = this;
            }

            ny var4 = var5.K();
            ny var6 = var4;
            if (!var3) {
               if (var4 == null) {
                  return false;
               }

               var6 = var4;
            }

            var10000 = var6.glowing(getMc().level, var1, this.J.getValue(), this.c.getValue(), this.m.getValue(), this.V.getValue());
            if (var3) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public void H(PoseStack var1, g6 var2, CameraRenderState var3, double var4, boolean var6) {
      boolean var7 = wm.h;
      xx var10000 = this;
      if (!var7) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      ny var8 = var10000.K();
      ny var9 = var8;
      if (!var7) {
         if (var8 == null) {
            return;
         }

         var9 = var8;
      }

      var9.render(var1, var2, var3, getMc().level, var4, this.w.getValue(), this.J.getValue(), this.c.getValue(), this.m.getValue(), this.V.getValue());
   }

   private ny K() {
      boolean var1 = wm.h;
      ny var2;
      if (z) {
         var2 = P;
         if (!var1) {
            if (P == null) {
               return null;
            }

            var2 = P.get();
         }

         var2 = var2;
      } else {
         var2 = this.y;
      }

      return var2;
   }

   private ny s() {
      boolean var1 = wm.h;
      ny var2;
      if (z) {
         var2 = B;
         if (!var1) {
            if (B == null) {
               return null;
            }

            var2 = B.get();
         }

         var2 = var2;
      } else {
         var2 = this.y;
      }

      return var2;
   }

   public static void E(Supplier<ny> var0, Supplier<ny> var1) {
      if (!z) {
         throw new IllegalStateException("The streamed Pearl Particles host requires its bootstrap marker");
      }

      P = Objects.requireNonNull(var0);
      B = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
