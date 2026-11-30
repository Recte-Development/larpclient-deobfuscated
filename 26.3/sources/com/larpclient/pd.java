package com.larpclient;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;

public final class pd {
   private static  List<String> d;

   public static boolean x(String var0) {
      boolean var5 = false;
      boolean var1 = qe.L;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0.toLowerCase(Locale.ROOT);
      }

      String var2 = var10000;
      Iterator var3 = d.iterator();

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            var5 = var2.contains(var4);
            if (var1) {
               break;
            }

            if (var1) {
               return var5;
            }

            if (var5) {
               return true;
            }

            if (!var1) {
               continue;
            }
         }

         var5 = false;
         break;
      }

      return var5;
   }

   public static String F() {
      boolean var10000 = qe.L;
      ClientPacketListener var1 = Minecraft.getInstance().getConnection();
      boolean var0 = var10000;
      ClientPacketListener var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var2 = var1;
      }

      return var2.serverBrand();
   }

   public static boolean N() {
      return x(F());
   }

   private pd() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
