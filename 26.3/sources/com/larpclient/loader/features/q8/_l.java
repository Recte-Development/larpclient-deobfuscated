package com.larpclient.loader.features.q8;

import com.larpclient.module.d6;
import java.util.function.IntUnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.StringUtil;
public final class _l {
   private static  Pattern A;
   private _l.a R;
   private double l;
   private double t = Double.NEGATIVE_INFINITY;

   public static boolean U(String var0) {
      return d6.s(var0);
   }

   public static _l.a e(String var0, String var1) {
      boolean var3 = var0.strip().startsWith("/");
      String var4 = A.matcher(var0).replaceAll(Matcher.quoteReplacement(var1));
      int var10000 = __$h.e;
      String var5 = StringUtil.trimChatMessage(StringUtils.normalizeSpace(StringUtil.filterText(var4).strip()));
      int var2 = var10000;
      String var6 = var0;
      if (var2 == 0) {
         if (U(var0)) {
            return null;
         }

         var6 = var5;
      }

      boolean var7 = U(var6);
      if (var2 == 0) {
         if (var7) {
            return null;
         }

         var7 = var3;
      }

      if (var2 == 0) {
         if (var7) {
            var5 = var5.substring(1).strip();
         }

         var7 = var5.isEmpty();
      }

      return var7 ? null : new _l.a(var5, var3);
   }

   public static int v(int var0, int var1, boolean var2, IntUnaryOperator var3) {
      int var4 = __$h.e;
      int var10000 = var0;
      if (var4 == 0) {
         if (var0 <= 1) {
            return 0;
         }

         var10000 = (var2 ? 1 : 0);
      }

      if (var4 == 0) {
         if (var10000 == 0) {
            return (var1 + 1) % var0;
         }

         var10000 = var1;
      }

      if (var4 == 0) {
         label42:
         if (var10000 >= 0) {
            var10000 = var1;
            if (var4 == 0) {
               if (var1 >= var0) {
                  break label42;
               }

               var10000 = var3.applyAsInt(var0 - 1);
            }

            int var5 = var10000;
            var10000 = var5;
            if (var4 == 0) {
               var10000 = var5 >= var1 ? var5 + 1 : var5;
            }

            return var10000;
         }

         var10000 = var3.applyAsInt(var0);
      }

      return var10000;
   }

   public boolean X(double var1) {
      int var3 = __$h.e;
      if (this.R == null) {
         double var4;
         int var10000 = (var4 = var1 - this.t) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
         if (var3 != 0) {
            return (var10000 != 0);
         }

         if (var10000 >= 0) {
            return true;
         }
      }

      return false;
   }

   public void y(_l.a var1, double var2) {
      this.R = var1;
      this.l = var2;
   }

   public _l.a x(double var1, double var3) {
      if (this.R != null && !(var1 < this.l)) {
         _l.a var5 = this.R;
         this.R = null;
         this.t = var1 + var3;
         return var5;
      } else {
         return null;
      }
   }

   public void G() {
      this.R = null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public record a(String text, boolean command) {
   }

   // Optional native API unavailable in the keyless compile classpath.
   public static class StringUtils { public static <T> T normalizeSpace(Object... args) {return null;}
 }
}
