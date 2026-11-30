package com.larpclient.module;

import com.larpclient.pk;
import com.larpclient.loader.ui;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;

public class dc extends Module {
   private final z G = this.addSetting(new z("Speed", "Flight speed", 2.0, 0.5, 10.0, 0.1));
   private final i U = this.addSetting(new i("Mode", "Vanilla flight or gradual glide descent", "Vanilla", "Vanilla", "Glide"));
   private final z q = this.addSetting(new z("Glide Speed", "Target descent speed", 0.02, 0.0, 0.1, 0.005));
   private static  boolean i;
   private static Supplier<ui> g;
   private static Supplier<ui> N;
   private static dc R;
   private ui k;
   private static  String[] a;
   private static  String[] b;

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   public dc() {
      super("Fly", "Lets you fly or slowly glide", Category.MOVEMENT, -1);
      R = this;
      this.q.N(() -> this.U.b("Glide"));
   }

   public static dc j() {
      return R;
   }

   public boolean j$Z() {
      boolean var1 = d0.Q;
      if (this.isRuntimeActive()) {
         Minecraft var10000 = getMc();
         if (!var1) {
            if (var10000.player == null) {
               return false;
            }

            var10000 = getMc();
         }

         if (var10000.player.isAlive() && this.v() != null) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      dc var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "Vanilla flight or gradual glide descent";
         }

         var10000 = this;
      }

      return var10000.j$Z() ? "Flight active" : "Waiting for player";
   }

   @Override
   public void onTick() {
      dc var10000;
      boolean var1 = d0.Q;
      var10000 = this;
      label19:
      if (!var1) {
         if (this.isInGame()) {
            var10000 = this;
            if (var1) {
               break label19;
            }

            if (this.j() && pk.G()) {
               this.v().tick(mc.player, this.U.b("Vanilla"), this.G.getValue(), this.q.getValue());
               return;
            }
         }

         var10000 = this;
      }

      var10000.I();
   }

   private ui v() {
      boolean var1 = d0.Q;
      if (!i) {
         dc var3 = this;
         if (!var1) {
            if (this.k == null) {
               this.k = new com.larpclient.loader.features.q5.n();
            }

            var3 = this;
         }

         return var3.k;
      } else {
         Object var10000 = g;
         if (!var1) {
            if (g == null) {
               return null;
            }

            var10000 = g.get();
         }

         return (ui)var10000;
      }
   }

   private ui Z() {
      boolean var1 = d0.Q;
      ui var2;
      if (i) {
         var2 = N;
         if (!var1) {
            if (N == null) {
               return null;
            }

            var2 = N.get();
         }

         var2 = var2;
      } else {
         var2 = this.k;
      }

      return var2;
   }

   private void I() {
      boolean var10000 = d0.Q;
      ui var2 = this.Z();
      boolean var1 = var10000;
      ui var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.release();
   }

   public void c() {
      boolean var10000 = d0.Q;
      ui var2 = this.Z();
      boolean var1 = var10000;
      ui var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.serverAbilities();
   }

   @Override
   public void onDisable() {
      this.I();
   }

   public static void Y(Supplier<ui> var0, Supplier<ui> var1) {
      if (!i) {
         throw new IllegalStateException("The streamed Fly host requires its bootstrap marker");
      }

      g = Objects.requireNonNull(var0);
      N = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
