package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.qe;
import com.larpclient.loader.na;
import com.larpclient.loader.features.q2.bk;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;

public final class v2 extends Module {
   private static v2 q;
   private final com.larpclient.module.q c = this.addSetting(new com.larpclient.module.q("Hotbar Refill", "After filling the offhand, move hovered totems into the chosen hotbar slot", false));
   private final z I = this.addSetting(new z("Hotbar Slot", "Hotbar slot to refill, replacing its current item when needed", 1.0, 1.0, 9.0, 1.0));
   private static  boolean P;
   private static Supplier<na> R;
   private static  String[] a;
   private static  String[] b;

   public v2() {
      super("HoverTotem", "Moves the totem you hover over into your offhand or a hotbar slot you pick", Category.COMBAT, -1);
      this.I.N(this.c::getValue);
      q = this;
   }

   public static v2 o() {
      return q;
   }

   @Override
   public String getDisplayName() {
      return "Hover Totem";
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public void onEnable() {
      gw.a("HoverTotem", "Ready for native container hover swaps; AutoTotem has priority");
   }

   @Override
   public void onTick() {
      boolean var1 = v4.d;
      if (this.isInGame()) {
         Minecraft var10000 = mc;
         if (!var1) {
            if (mc.gameMode == null) {
               return;
            }

            var10000 = mc;
         }

         LocalPlayer var5 = var10000.player;
         if (!var1) {
            if (!var10000.player.isAlive()) {
               return;
            }

            var5 = mc.player;
         }

         if (!var1) {
            if (var5.isSpectator()) {
               return;
            }

            var5 = mc.player;
         }

         boolean var6 = var5.hasInfiniteMaterials();
         if (!var1) {
            if (var6) {
               return;
            }

            var6 = qe.q();
         }

         label79: {
            if (!var1) {
               if (var6) {
                  return;
               }

               var10000 = mc;
               if (var1) {
                  break label79;
               }

               var6 = mc.isWindowActive();
            }

            if (!var6) {
               return;
            }

            var10000 = mc;
         }

         Screen var3 = var10000.gui.screen();
         Screen var8 = var3;
         if (!var1) {
            if (!(var3 instanceof AbstractContainerScreen)) {
               return;
            }

            var8 = var3;
         }

         AbstractContainerScreen var2 = (AbstractContainerScreen)var8;
         if (!v8.R()) {
            na var4 = this.o$na();
            na var9 = var4;
            if (!var1) {
               if (var4 == null) {
                  return;
               }

               var9 = var4;
            }

            var9.swap(mc, var2, this.c.getValue(), this.I.getValue().intValue());
            return;
         }
      }
   }

   private na o$na() {
      boolean var1 = v4.d;
      if (!P) {
         return bk.H;
      }

      Object var10000 = R;
      if (!var1) {
         if (R == null) {
            return null;
         }

         var10000 = R.get();
      }

      return (na)var10000;
   }

   public static void Z(Supplier<na> var0) {
      if (!P) {
         throw new IllegalStateException("The streamed Hover Totem host requires its bootstrap marker");
      }

      R = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
