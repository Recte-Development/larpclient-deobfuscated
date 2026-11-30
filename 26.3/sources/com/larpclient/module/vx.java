package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.m3;
import com.larpclient.q7;
import com.larpclient.loader.pg;
import com.larpclient.loader.features.q2.bd;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Items;

public final class vx extends Module {
   private static vx i;
   private static  boolean G;
   private static Supplier<pg> u;
   private final z z = this.addSetting(new z("Switch Delay", "Milliseconds before returning to your totem after the sword hit", 30.0, 10.0, 100.0, 1.0));
   private final m3 x = new m3(this);
   private long q;
   private String n = "Ready";
   private static  String[] a;
   private static  String[] b;

   public vx() {
      super("Totem Hit", "Swaps to your sword for a hit while you're holding a totem, then swaps back", Category.COMBAT, -1);
      i = this;
   }

   public static void N(LocalPlayer var0, Entity var1) {
      vx var3 = i;
      boolean var2 = v4.d;
      vx var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var10000 = var3;
      }

      if (var10000.isRuntimeActive() && var1 != null && !q7.b()) {
         Minecraft var4 = getMc();
         if (var0 == var4.player) {
            boolean var7 = var3.x.k();
            if (!var2) {
               if (var7) {
                  return;
               }

               var7 = var0.getMainHandItem().is(Items.TOTEM_OF_UNDYING);
            }

            if (var7) {
               pg var5 = T();
               pg var8 = var5;
               if (!var2) {
                  if (var5 == null) {
                     return;
                  }

                  var8 = var5;
               }

               int var6;
               label62: {
                  var6 = var8.sword(var0);
                  int var9 = var6;
                  if (!var2) {
                     if (var6 < 0) {
                        var3.n = "No sword in hotbar";
                        return;
                     }

                     var10000 = var3;
                     if (var2) {
                        break label62;
                     }

                     var9 = (var3.x.h(var0, var6) ? 1 : 0);
                  }

                  if (var9 == 0) {
                     var3.n = "Hotbar busy";
                     return;
                  }

                  var3.q = System.nanoTime();
                  var10000 = var3;
               }

               var10000.n = "Sword hit";
               gw.a("TotemHit", "Hit {} with hotbar sword {}", var1.getId(), var6 + 1);
               return;
            }
         }
      }
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      vx var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      return var10000.n;
   }

   @Override
   public void onEnable() {
      this.n = "Ready";
      gw.C("TotemHit", "Enabled; switch delay {} ms", this.z.getValue().intValue());
   }

   @Override
   public void onDisable() {
      boolean var1 = v4.d;
      vx var10000 = this;
      if (!var1) {
         if (!this.x.k()) {
            return;
         }

         var10000 = this;
      }

      var10000.x.g(getMc(), true);
   }

   @Override
   public void onTick() {
      boolean var1 = v4.d;
      if (this.x.k()) {
         pg var2 = T();
         if (!var1) {
            if (var2 != null && !var2.due(this.q, System.nanoTime(), this.z.getValue())) {
               return;
            }

            this.x.g(mc, true);
            this.n = "Ready";
         }
      }
   }

   private static pg T() {
      boolean var0 = v4.d;
      pg var1;
      if (G) {
         var1 = u;
         if (!var0) {
            if (u == null) {
               return null;
            }

            var1 = u.get();
         }

         var1 = var1;
      } else {
         var1 = bd.l;
      }

      return var1;
   }

   public static void q(Supplier<pg> var0) {
      if (!G) {
         throw new IllegalStateException("The streamed Totem Hit host requires its bootstrap marker");
      }

      u = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
