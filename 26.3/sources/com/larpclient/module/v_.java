package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.pi;
import com.larpclient.loader.features.q2.bt;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

public final class v_ extends Module {
   private static v_ s;
   private static  boolean O;
   private static Supplier<pi> Q;
   private String N = "Ready";
   private boolean G;
   private static  String[] a;
   private static  String[] b;

   public v_() {
      super("Crystal Optimizer", "Removes crystals on your end as soon as you break them so you can place the next one faster", Category.COMBAT, -1);
      s = this;
   }

   public static boolean m(double var0, int var2) {
      boolean var3 = v4.d;
      double var4;
      int var10000 = (var4 = var0 - 0.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
      if (!var3) {
         if (var10000 <= 0) {
            if (var3) {
               return (boolean)(var2 != 0);
            }

            if (var2 <= 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   public static boolean U(Player var0) {
      ItemStack var1 = var0.getWeaponItem();
      int var2 = var0.level()
         .registryAccess()
         .lookupOrThrow(Registries.ENCHANTMENT)
         .get(Enchantments.SHARPNESS)
         .map(var1x -> EnchantmentHelper.getItemEnchantmentLevel(var1x, var1))
         .orElse(0);
      return m(var0.getAttributeValue(Attributes.ATTACK_DAMAGE), var2);
   }

   public static void N(Player var0, Entity var1) {
      net.minecraft.world.entity.Entity var8 = null;
      v_ var3 = s;
      boolean var2 = v4.d;
      v_ var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var10000 = var3;
      }

      label103: {
         boolean var7 = var10000.isRuntimeActive();
         if (!var2) {
            if (!var7) {
               return;
            }

            var8 = var1;
            if (var2) {
               break label103;
            }

            var7 = var1 instanceof EndCrystal;
         }

         if (!var7) {
            return;
         }

         var8 = var1;
      }

      EndCrystal var4 = (EndCrystal)var8;
      if (!var2) {
         Minecraft var5 = getMc();
         if (var0 == var5.player) {
            Minecraft var9 = var5;
            if (!var2) {
               if (var5.level == null) {
                  return;
               }

               var9 = var5;
            }

            if (!var2) {
               if (var9.gameMode == null) {
                  return;
               }

               var9 = var5;
            }

            if (!var9.gameMode.isSpectator()) {
               EndCrystal var10 = var4;
               if (!var2) {
                  if (var4.level() != var5.level) {
                     return;
                  }

                  var10 = var4;
               }

               if (!var2) {
                  if (var10.isRemoved()) {
                     return;
                  }

                  var10 = var4;
               }

               if (!var10.isInvulnerable()) {
                  pi var6 = U();
                  pi var11 = var6;
                  if (!var2) {
                     if (var6 == null) {
                        return;
                     }

                     var11 = var6;
                  }

                  label108: {
                     boolean var12 = var11.removeHit(var0, var4, var5.level);
                     if (!var2) {
                        if (!var12) {
                           var3.N = "Your hit deals no damage";
                           return;
                        }

                        var10000 = var3;
                        if (var2) {
                           break label108;
                        }

                        var3.N = "Ready";
                        var12 = var3.G;
                     }

                     if (var12) {
                        return;
                     }

                     gw.a("CrystalOptimizer", "First crystal {} removed locally after the attack packet", var4.getId());
                     var10000 = var3;
                  }

                  var10000.G = true;
                  return;
               }
            }
         }
      }
   }

   private static pi U() {
      boolean var0 = v4.d;
      if (!O) {
         return bt.r;
      }

      Object var10000 = Q;
      if (!var0) {
         if (Q == null) {
            return null;
         }

         var10000 = Q.get();
      }

      return (pi)var10000;
   }

   public static void u(Supplier<pi> var0) {
      if (!O) {
         throw new IllegalStateException("The streamed Crystal Optimizer host requires its bootstrap marker");
      }

      Q = Objects.requireNonNull(var0);
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      v_ var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      return var10000.N;
   }

   @Override
   public void onEnable() {
      this.N = "Ready";
      this.G = false;
      gw.C(b(-15988, 18842), "Enabled; crystals you break are removed client-side after the native attack");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
