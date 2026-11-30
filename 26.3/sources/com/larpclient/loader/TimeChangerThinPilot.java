package com.larpclient.loader;

import com.larpclient.module.o1;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

public final class TimeChangerThinPilot implements ClientModInitializer {
   private static  String[] a;
   private static  String[] b;

   public void onInitializeClient() {
      pv var1 = pv.Z();
      o1 var2 = var1.Y();
      m5 var3 = new m5(var2::isRuntimeActive);
      o1.I(var3::r);
      com.larpclient.module.z var4 = (com.larpclient.module.z)var2.getSettings()
         .stream()
         .filter(var0 -> var0.P().equals("Time"))
         .findFirst()
         .orElseThrow();
      ClientCommandRegistrationCallback.EVENT
         .register(
            (ClientCommandRegistrationCallback)(var4x, var5) -> var4x.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommands.literal("larptime").executes(var3xx -> {
                  int var4xx = fw.x;
                  Object var10000 = var2;
                  if (var4xx == 0) {
                     var2.toggle();
                     if (!var2.isEnabled()) {
                        var3.w();
                     }

                     var1.g();
                     var10000 = var3xx.getSource();
                  }

                  ((FabricClientCommandSource)var10000).sendFeedback(Component.literal(var2.isEnabled() ? "TimeChanger enabled." : "TimeChanger disabled."));
                  return 1;
               })).then(ClientCommands.argument("ticks", IntegerArgumentType.integer(0, 24000)).executes(var2xx -> {
                  int var10000 = fw.x;
                  int var4xx = IntegerArgumentType.getInteger(var2xx, "ticks");
                  int var3xx = var10000;
                  var10000 = var4xx;
                  if (var3xx == 0) {
                     if (var4xx % 500 != 0) {
                        ((FabricClientCommandSource)var2xx.getSource()).sendError(Component.literal("Choose a time in steps of 500 ticks."));
                        return 0;
                     }

                     var4.Q((double)var4xx);
                     var1.g();
                     ((FabricClientCommandSource)var2xx.getSource()).sendFeedback(Component.literal("TimeChanger time set to " + var4xx + "."));
                     var10000 = 1;
                  }

                  return var10000;
               }))
            )
         );
   }

   public static long s(long var0) {
      int var10000 = fw.x;
      pv var3 = pv.Z();
      int var2 = var10000;
      pv var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var0;
         }

         var4 = var3;
      }

      return var4.Y().z(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
