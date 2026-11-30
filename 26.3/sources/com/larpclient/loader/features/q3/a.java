package com.larpclient.loader.features.q3;

import com.larpclient.at;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

public final class a {
   private static final long o = 5000L;
   private static final long K = 2000L;
   private static final long w = 1500L;
   private static long b;
   private static long V;
   private static long a;
   private static long J;
   private static long d;
   private static Component M;
   private static  String c;

   private a() {
   }

   public static void o(long var0) {
      M = Component.literal(c).withStyle(ChatFormatting.GREEN).append(Component.literal(" " + i1.S(var0)).withStyle(ChatFormatting.WHITE));
      long var2 = System.currentTimeMillis();
      long var4 = re.d();
      V = var2 + 2000L;
      b = var2 + 5000L + var4;
      J = var2 + var4;
      d = 0L;
      re.f(var4, () -> {
         if (M != null && System.currentTimeMillis() < b) {
            P$V();
            LocalPlayer var0x = Minecraft.getInstance().player;
            if (var0x != null) {
               at.b(M, false);
            }
         }
      });
   }

   public static void O() {
      M = null;
      a = 0L;
      V = 0L;
      b = 0L;
   }

   public static void x() {
      boolean var0 = iq.Mk;
      label27:
      if (M != null) {
         long var10000 = System.currentTimeMillis();
         long var10001 = b;
         if (!var0) {
            if (var10000 >= b) {
               break label27;
            }

            var10000 = System.currentTimeMillis();
            var10001 = J;
         }

         if (!var0) {
            if (var10000 < var10001) {
               return;
            }

            var10000 = System.currentTimeMillis() - d;
            var10001 = 1500L;
         }

         if (var10000 >= var10001) {
            P$V();
         }

         return;
      }

      M = null;
   }

   public static void t(long var0) {
      a = System.currentTimeMillis() + var0;
   }

   public static boolean S(Component var0, boolean var1) {
      boolean var2 = iq.Mk;
      if (M != null) {
         long var3;
         int var10000 = (var3 = System.currentTimeMillis() - V) == 0L ? 0 : (var3 < 0L ? -1 : 1);
         if (var2) {
            return (var10000 != 0);
         }

         if (var10000 < 0) {
            return true;
         }
      }

      long var4;
      int var5 = (var4 = System.currentTimeMillis() - a) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      return (boolean)(var2 ? (var5 != 0) : var5 < 0);
   }

   private static void P() {
      boolean var10000 = iq.Mk;
      LocalPlayer var1 = Minecraft.getInstance().player;
      boolean var0 = var10000;
      if (var1 != null) {
         Component var2 = M;
         if (!var0) {
            if (M == null) {
               return;
            }

            var2 = M;
         }

         at.b(var2, true);
         d = System.currentTimeMillis();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
