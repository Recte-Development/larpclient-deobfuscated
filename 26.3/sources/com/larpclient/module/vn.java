package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.features.q2.bl;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public final class vn extends Module {
   private static vn n;
   private static  boolean b;
   private static Supplier<com.larpclient.loader.n> R;
   private final z e = this.addSetting(new z("Expand", "Extra blocks added on every side of a hitbox", 0.3, 0.05, 1.0, 0.05));
   private final com.larpclient.module.q I = this.addSetting(new com.larpclient.module.q("Players", "Expand other players", true));
   private final com.larpclient.module.q z = this.addSetting(new com.larpclient.module.q("Mobs", "Expand mobs, animals and other living entities", true));
   private static  String[] a;
   private static  String[] c;

   public vn() {
      super("HitBoxes", "Makes other entities' hitboxes bigger for your crosshair. Your reach stays the same", Category.COMBAT, -1);
      n = this;
   }

   public static vn A() {
      return n;
   }

   @Override
   public String getDisplayName() {
      return "Hitbox Expander";
   }

   @Override
   public List<String> getSearchAliases() {
      return List.of("HitBoxes", "Hitbox");
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public void onEnable() {
      gw.a("HitBoxes", "Enabled: expand={} players={} mobs={}; pick radius only, range unchanged", this.e.getValue(), this.I.getValue(), this.z.getValue());
   }

   @Override
   public void onDisable() {
      gw.a("HitBoxes", "Disabled; native pick radius restored");
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Inactive";
         }

         if (var1) {
            return !(Boolean)this ? "No target types selected" : String.format(Locale.ROOT, "Expanding by %.2f blocks", this.e.getValue());
         }

         var10000 = this.I.getValue();
      }

      if ((Boolean)var10000) {
         return String.format(Locale.ROOT, "Expanding by %.2f blocks", this.e.getValue());
      } else {
         return !this.z.getValue() ? "No target types selected" : String.format(Locale.ROOT, "Expanding by %.2f blocks", this.e.getValue());
      }
   }

   public static float Y(Entity var0) {
      vn var2 = n;
      boolean var1 = v4.d;
      vn var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0.0F;
         }

         var10000 = var2;
      }

      boolean var7 = var10000.isEnabled();
      if (!var1) {
         if (!var7) {
            return 0.0F;
         }

         var7 = var0 instanceof LivingEntity;
      }

      if (var7) {
         Minecraft var3 = getMc();
         LocalPlayer var4 = var3.player;
         com.larpclient.loader.n var8 = var4;
         if (!var1) {
            if (var4 == null) {
               return 0.0F;
            }

            var8 = var0;
         }

         if (var8 != var4) {
            com.larpclient.loader.n var5 = x();
            var8 = var5;
            if (!var1) {
               if (var5 == null) {
                  return 0.0F;
               }

               var8 = var5;
            }

            float var6 = var8.margin(var0, var4, var3.level, var2.I.getValue(), var2.z.getValue(), var2.e.getValue().floatValue());
            float var12;
            int var10 = (var12 = var6 - 0.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
            if (!var1) {
               if (!(var10 != 0)) {
                  return 0.0F;
               }

               var10 = (var2.isRuntimeActive() ? 1 : 0);
            }

            return var10 ? var6 : 0.0F;
         } else {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   private static com.larpclient.loader.n x() {
      boolean var0 = v4.d;
      com.larpclient.loader.n var1;
      if (b) {
         var1 = R;
         if (!var0) {
            if (R == null) {
               return null;
            }

            var1 = R.get();
         }

         var1 = var1;
      } else {
         var1 = bl.u;
      }

      return var1;
   }

   public static void c(Supplier<com.larpclient.loader.n> var0) {
      if (!b) {
         throw new IllegalStateException("The streamed HitBoxes host requires its bootstrap marker");
      }

      R = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
