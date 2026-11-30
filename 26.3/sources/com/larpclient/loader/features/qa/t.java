package com.larpclient.loader.features.qa;

import com.larpclient.loader.pb;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

public final class t implements pb {
   public static  pb p;
   private static  String[] a;
   private static  String[] b;

   public List<Component> lines(com.larpclient.loader.pb.e var1) {
      java.util.ArrayList var6 = null;
      boolean var10000 = com.larpclient.loader.features.qa.p.D;
      ArrayList var3 = new ArrayList();
      boolean var2 = var10000;
      com.larpclient.loader.pb.e var4 = var1;
      if (!var2) {
         if (var1.money()) {
            var3.add(V(a(-17727, -31536), 65280).append(L(R(var1.moneyAmount()))));
         }

         var4 = var1;
      }

      if (!var2) {
         if (var4.shards()) {
            var3.add(V(a(-17728, -13413), 10814716).append(L(var1.shardsAmount())));
         }

         var4 = var1;
      }

      if (!var2) {
         if (var4.kills()) {
            var3.add(V(a(-17726, 190), 16711680).append(L(var1.killsAmount())));
         }

         var4 = var1;
      }

      if (!var2) {
         if (var4.deaths()) {
            var3.add(V(a(-17722, -25260), 16545539).append(L(var1.deathsAmount())));
         }

         var4 = var1;
      }

      label65: {
         var10000 = var4.playtime();
         if (!var2) {
            if (var10000) {
               var3.add(V(a(-17724, 3963), 16771072).append(L(var1.playtimeAmount())));
            }

            var6 = var3;
            if (var2) {
               break label65;
            }

            var10000 = var3.isEmpty();
         }

         if (var10000) {
            var3.add(Component.literal(" "));
         }

         var6 = var3;
      }

      if (var2) {
         u.R = !u.R;
      }

      return var6;
   }

   private static MutableComponent L(String var0) {
      boolean var1 = com.larpclient.loader.features.qa.p.D;
      String var10000 = var0;
      if (!var1) {
         var10000 = var0 == null ? "" : var0;
      }

      return V(var10000, 16777215);
   }

   private static MutableComponent V(String var0, int var1) {
      return Component.literal(var0).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(var1)));
   }

   public static String R(String var0) {
      Double var1 = w(var0);
      return var1 == null ? var0 : a(Math.max(0.0, var1));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static Double w(String var0) {
      boolean var1 = com.larpclient.loader.features.qa.p.D;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0.trim().replace("$", "").replace(",", "").replace(" ", "");
      }

      String var2 = var10000;
      var10000 = var2;
      if (!var1) {
         if (var2.isEmpty()) {
            return null;
         }

         var10000 = var2;
      }
      double var3 = switch (Character.toLowerCase(var10000.charAt(var2.length() - 1))) {
         case 'b' -> 1.0E9;
         case 'k' -> 1000.0;
         case 'm' -> 1000000.0;
         default -> 1.0;
      };
      double var10 = var3;
      if (!var1) {
         if (var3 != 1.0) {
            var2 = var2.substring(0, var2.length() - 1);
         }

         try {
            var10 = Double.parseDouble(var2) * var3;
         } catch (NumberFormatException var7) {
            return null;
         }
      }

      try {
         return var10;
      } catch (NumberFormatException var6) {
         return null;
      }
   }

   private static String a(double var0) {
      boolean var2 = com.larpclient.loader.features.qa.p.D;
      double var10000 = var0;
      if (!var2) {
         if (var0 >= 1.0E9) {
            return m(var0 / 1.0E9) + "B";
         }

         var10000 = var0;
      }

      if (!var2) {
         if (var10000 >= 1000000.0) {
            return m(var0 / 1000000.0) + "M";
         }

         var10000 = var0;
      }

      if (!var2) {
         if (var10000 >= 1000.0) {
            return m(var0 / 1000.0) + "k";
         }

         var10000 = var0;
      }

      return m(var10000);
   }

   private static String m(double var0) {
      boolean var2 = com.larpclient.loader.features.qa.p.D;
      double var10000 = var0;
      if (!var2) {
         if (var0 != Math.floor(var0)) {
            return String.format(Locale.ROOT, a(-17721, 2670), var0).replaceAll(a(-17725, -19032), "").replaceAll(a(-17723, -5389), "");
         }

         var10000 = var0;
      }

      if (var2) {
         return Long.toString((long)var10000);
      } else {
         return !Double.isInfinite(var10000)
            ? Long.toString((long)var0)
            : String.format(Locale.ROOT, a(-17721, 2670), var0).replaceAll(a(-17725, -19032), "").replaceAll(a(-17723, -5389), "");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
