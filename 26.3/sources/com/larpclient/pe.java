package com.larpclient;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents.AfterClientLevelChange;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundLightUpdatePacketData;
import net.minecraft.world.level.ChunkPos;

public final class pe {
   private static  pu L;
   private static ClientLevel t;
   private static boolean h;
   private static  String[] a;
   private static  String[] b;

   public static void H() {
      int var0 = q5.n;
      boolean var10000 = h;
      if (var0 == 0) {
         if (h) {
            return;
         }

         var10000 = true;
      }

      h = var10000;
      ClientLevelEvents.AFTER_CLIENT_LEVEL_CHANGE.register((AfterClientLevelChange)(var0x, var1) -> a(var1));
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var0x, var1) -> {
         if (var0x == t) {
            L.H(var1.getPos().pack());
         }
      });
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0x, var1) -> {
         L.b();
         t = null;
      });
   }

   public static pu a(ClientLevel var0) {
      int var1 = q5.n;
      ClientLevel var10000 = var0;
      if (var1 == 0) {
         if (var0 == t) {
            return L;
         }

         L.b();
         var10000 = var0;
      }

      t = var10000;
      return L;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void y(ClientLevel var0, int var1, int var2, ClientboundLightUpdatePacketData var3) {
      int var4;
      Minecraft var5;
      Minecraft var12;
      label70: {
         int var10000 = q5.n;
         var5 = Minecraft.getInstance();
         var4 = var10000;
         ClientLevel var11 = var0;
         if (var4 == 0) {
            if (var0 == null) {
               return;
            }

            var12 = var5;
            if (var4 != 0) {
               break label70;
            }

            var11 = var5.level;
         }

         if (var11 != var0) {
            return;
         }

         var12 = var5;
      }

      if (var4 == 0) {
         if (var12.player == null) {
            return;
         }

         var12 = var5;
      }

      if (var4 != 0) {
         pu var7;
         try {
            ChunkPos var6 = var12.player.chunkPosition();
            var7 = a(var0);
            var7.N(var2x -> {
               int var10000x = q5.n;
               ChunkPos var5x = ChunkPos.unpack(var2x);
               int var4x = var10000x;
               long var6x = var5x.x();
               if (var4x == 0) {
                  if (Math.abs(var6x - var6.x()) > 12L) {
                     return false;
                  }

                  var6x = Math.abs((long)var5x.z() - var6.z());
               }

               return var6x <= 12L && var0.getChunkSource().getChunkNow(var5x.x(), var5x.z()) != null;
            });
            long var13 = Math.abs((long)var1 - var6.x());
            if (var4 == 0) {
               if (var13 > 12L) {
                  return;
               }

               var13 = Math.abs((long)var2 - var6.z());
            }

            if (var13 > 12L || var0.getChunkSource().getChunkNow(var1, var2) == null) {
               return;
            }
         } catch (RuntimeException var10) {
            gw.f(a(1548, 32005), a(1549, 21045), var10);
            return;
         }

         try {
            var7.x(var1, var2, (var0.getMinY() >> 4) - 1, var3.blockYMask(), var3.emptyBlockYMask(), var3.blockUpdates());
         } catch (RuntimeException var8) {
            gw.f(a(1548, 32005), a(1549, 21045), var8);
         }
      } else if (var12.isSameThread()) {
         label43:
         try {
            var12 = var5;
            break label43;
         } catch (RuntimeException var9) {
            gw.f(a(1548, 32005), a(1549, 21045), var9);
         }
      }
   }

   private pe() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
