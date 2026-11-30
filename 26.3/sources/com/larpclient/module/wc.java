package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.mixin.LungeGameModeAccessor;
import java.util.Set;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;

public final class wc extends Module {
   private static  String[] a;
   private static  String[] b;

   public wc() {
      super("No Break Delay", "Gets rid of the wait between breaking blocks", Category.PLAYER, -1);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? "Ready immediately" : "";
   }

   @Override
   public void onEnable() {
      gw.a("NoBreakDelay", "Enabled; the native post-break delay is cleared each tick");
   }

   @Override
   public void onTick() {
      MultiPlayerGameMode var3 = mc.gameMode;
      boolean var1 = w8.S;
      MultiPlayerGameMode var10000 = var3;
      if (!var1) {
         if (!(var3 instanceof LungeGameModeAccessor)) {
            return;
         }

         var10000 = var3;
      }

      LungeGameModeAccessor var2 = (LungeGameModeAccessor)var10000;
      LungeGameModeAccessor var4 = var2;
      if (!var1) {
         if (var2.larpDestroyDelay() <= 0) {
            return;
         }

         var4 = var2;
      }

      var4.larpDestroyDelay(0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
