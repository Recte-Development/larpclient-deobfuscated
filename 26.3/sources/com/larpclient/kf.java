package com.larpclient;

import com.larpclient.module.Module;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.function.Consumer;

public final class kf {
   private static  BigDecimal O;
   private static  String h;
   public static  BigDecimal E;
   public static int Q;
   private static  String[] a;
   private static  String[] b;

   private kf() {
   }

   public static boolean n(String var0) {
      int var1 = Q;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0.strip();
      }

      String var2 = var10000;
      byte var5 = (byte)(var2.startsWith("/") ? 1 : 0);
      if (var1 == 0) {
         if (var5 != 0) {
            var2 = var2.substring(1);
         }

         var5 = 0;
      }

      int var3 = var5;

      while (true) {
         if (var3 < var2.length()) {
            var10000 = var2;
            if (var1 != 0 || var1 != 0) {
               break;
            }

            if (!Character.isWhitespace(var2.charAt(var3))) {
               var3++;
               if (var1 == 0) {
                  continue;
               }
            }
         }

         var10000 = var2.substring(0, var3).toLowerCase(Locale.ROOT);
         break;
      }

      String var4 = var10000;
      boolean var7 = var4.equals("pay");
      if (var1 == 0) {
         if (!var7) {
            boolean var8 = var4.matches("[a-z0-9_.-]+:pay");
            if (var1 != 0) {
               return var8;
            }

            if (!var8) {
               return false;
            }
         }

         var7 = true;
      }

      return var7;
   }

   public static kf.q Y(String var0) {
      int var1 = Q;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return new kf.q(null, null, "Usage: /pay <player> <amount>, e.g. /pay Alex 1.5m");
         }

         var10000 = var0.strip();
      }

      String var2 = var10000;
      var10000 = var2;
      if (var1 == 0) {
         if (var2.startsWith("/")) {
            var2 = var2.substring(1);
         }

         var10000 = var2;
      }

      String[] var3;
      label106: {
         label107: {
            var3 = var10000.split("(?U)\\s+");
            int var9 = var3.length;
            if (var1 == 0) {
               if (var9 != 3) {
                  return new kf.q(null, null, "Usage: /pay <player> <amount>, e.g. /pay Alex 1.5m");
               }

               var10000 = var2;
               if (var1 != 0) {
                  break label107;
               }

               var9 = (n(var2) ? 1 : 0);
            }

            if (var9 == 0) {
               return new kf.q(null, null, "Usage: /pay <player> <amount>, e.g. /pay Alex 1.5m");
            }

            var10000 = var3;
            if (var1 != 0) {
               break label106;
            }

            var10000 = var3[1];
         }

         if (!var10000.matches("[A-Za-z0-9_]{1,16}")) {
            return new kf.q(null, null, "Use a Minecraft player name (1 to 16 letters, digits or underscores).");
         }

         var10000 = var3;
      }

      String var4 = ((Object[])var10000)[2];
      var10000 = var4;
      if (var1 == 0) {
         if (var4.length() > 40) {
            return new kf.q(null, null, "Use a positive amount with optional commas and k, m, b or t.");
         }

         var10000 = var4;
      }

      if (var1 == 0) {
         if (!var10000.matches("\\$?(?:[0-9]+|[0-9]{1,3}(?:,[0-9]{3})+)(?:\\.[0-9]{1,6})?[kKmMbBtT]?")) {
            return new kf.q(null, null, "Use a positive amount with optional commas and k, m, b or t.");
         }

         var10000 = var4.replace("$", "").replace(",", "").toLowerCase(Locale.ROOT);
      }

      String var5 = var10000;
      char var13 = var5.charAt(var5.length() - 1);
      if (var1 == 0) {
         switch (var13) {
            case 'b':
               var13 = '\t';
               break;
            case 'k':
               var13 = 3;
               break;
            case 'm':
               var13 = 6;
               break;
            case 't':
               var13 = '\f';
               break;
            default:
               var13 = 0;
         }
      }

      char var6 = var13;
      if (var6 != 0) {
         var5 = var5.substring(0, var5.length() - 1);
      }

      BigDecimal var7 = new BigDecimal(var5).scaleByPowerOfTen(var6).stripTrailingZeros();
      BigDecimal var14 = var7;
      if (var1 == 0) {
         if (var7.signum() <= 0) {
            return new kf.q(null, null, "Amount must be positive, at most 9 quadrillion, with at most two decimal places after expansion.");
         }

         var14 = var7;
      }

      if (var1 == 0) {
         if (var14.compareTo(O) > 0) {
            return new kf.q(null, null, "Amount must be positive, at most 9 quadrillion, with at most two decimal places after expansion.");
         }

         var14 = var7;
      }

      return var14.scale() <= 2 ? new kf.q(var3[1], var7, null) : new kf.q(null, null, "Amount must be positive, at most 9 quadrillion, with at most two decimal places after expansion.");
   }

   public static boolean A(boolean var0, String var1, Consumer<kf.q> var2, Consumer<RuntimeException> var3) {
      int var4 = Q;
      boolean var10000 = var0;
      if (var4 == 0) {
         if (var0) {
            var10000 = n(var1);
            if (var4 != 0) {
               return var10000;
            }

            if (var10000) {
               try {
                  var2.accept(Y(var1));
               } catch (RuntimeException var8) {
                  RuntimeException var5 = var8;

                  try {
                     var3.accept(var5);
                  } catch (RuntimeException var7) {
                  }
               }

               return true;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public static BigDecimal C(String var0) {
      int var1;
      String var4;
      label38: {
         var1 = Q;
         var4 = var0;
         if (var1 == 0) {
            if (var0 == null) {
               var4 = "";
               break label38;
            }

            var4 = var0;
         }

         var4 = var4.strip();
      }

      String var2 = var4;
      var4 = var2;
      if (var1 == 0) {
         if (var2.matches("\\$?0+(?:\\.0+)?[kKmMbBtT]?")) {
            return BigDecimal.ZERO;
         }

         var4 = "pay Local " + var2;
      }

      kf.q var3 = Y(var4);
      kf.q var6 = var3;
      if (var1 == 0) {
         if (!var3.valid()) {
            throw new IllegalArgumentException("Enter an amount from 0 to 10T, e.g. 10T, 1B or 61.4.");
         }

         var6 = var3;
      }

      if (var1 == 0) {
         if (var6.amount().compareTo(E) > 0) {
            throw new IllegalArgumentException("Fake balance must be between 0 and 10T.");
         }

         var6 = var3;
      }

      return var6.amount();
   }

   public static String h(BigDecimal var0) {
      int var1;
      String var2;
      byte var3;
      long var4;
      BigDecimal var10000;
      label54: {
         var2 = "";
         var1 = Q;
         var3 = 0;
         var10000 = var0;
         BigDecimal var10001 = BigDecimal.valueOf(1000000000000L);
         if (var1 == 0) {
            if (var0.compareTo(var10001) >= 0) {
               var3 = 12;
               var2 = "T";
               if (var1 == 0) {
                  return var0.scaleByPowerOfTen(-var3).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + var2;
               }

               Module.Z = !Module.Z;
            }

            var10000 = var0;
            var4 = 1000000000L;
            if (var1 != 0) {
               break label54;
            }

            var10001 = BigDecimal.valueOf(1000000000L);
         }

         if (var10000.compareTo(var10001) >= 0) {
            var3 = 9;
            var2 = "B";
            if (var1 == 0) {
               return var0.scaleByPowerOfTen(-var3).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + var2;
            }
         }

         var10000 = var0;
         var4 = 1000000L;
      }

      BigDecimal var5 = BigDecimal.valueOf(var4);
      if (var1 == 0) {
         if (var10000.compareTo(var5) >= 0) {
            var3 = 6;
            var2 = "M";
            if (var1 == 0) {
               return var0.scaleByPowerOfTen(-var3).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + var2;
            }
         }

         var10000 = var0;
         if (var1 != 0) {
            return var0.toPlainString() + var2;
         }

         var5 = BigDecimal.valueOf(1000L);
      }

      if (var10000.compareTo(var5) >= 0) {
         var3 = 3;
         var2 = "k";
      }

      return var0.scaleByPowerOfTen(-var3).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record q(String player, BigDecimal amount, String error) {
      public boolean valid() {
         return this.error == null;
      }
   }
}
