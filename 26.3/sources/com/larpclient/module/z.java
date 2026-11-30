package com.larpclient.module;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Objects;

public class z extends p<Double> {
   private final double B;
   private final double j;
   private final double N;
   private z P;
   private z v;
   private String t;
   private boolean V;
   private static  String[] F;
   public static boolean g;
   private static  String[] a;
   private static  String[] c;

   public z(String var1, String var2, double var3, double var5, double var7, double var9) {
      super(var1, var2, var3);
      this.B = var5;
      this.j = var7;
      this.N = var9;
   }

   public void Q(Double var1) {
      int var2 = p.E;
      Double var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            throw new IllegalArgumentException("Non-finite number");
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (!Double.isFinite(var10000)) {
            throw new IllegalArgumentException("Non-finite number");
         }

         var1 = Math.max(this.B, Math.min(this.j, var1));
         var1 = this.B + Math.round((var1 - this.B) / this.N) * this.N;
         var10000 = Math.round(var1 * 1000.0) / 1000.0;
      }

      var1 = var10000;
      super.setValue(Math.clamp(var1, this.B, this.j));
      if (var2 != 0) {
         Module.Z = !Module.Z;
      }
   }

   public z C() {
      this.V = true;
      return this;
   }

   public boolean X() {
      return this.V;
   }

   public static String w(double var0) {
      BigDecimal var6 = null;
      int var10000 = p.E;
      BigDecimal var3 = BigDecimal.valueOf(var0).stripTrailingZeros();
      int var4 = F.length - 1;
      int var2 = var10000;

      while (true) {
         if (var4 >= 0) {
            var6 = var3.movePointLeft(3 * (var4 + 1)).stripTrailingZeros();
            if (var2 != 0) {
               break;
            }

            BigDecimal var5 = var6;
            if (var2 == 0) {
               if (var5.abs().compareTo(BigDecimal.ONE) >= 0) {
                  if (var2 != 0) {
                     return var5.toPlainString() + F[var4];
                  }

                  if (var5.scale() <= 2) {
                     return var5.toPlainString() + F[var4];
                  }
               }

               var4--;
            }

            if (var2 == 0) {
               continue;
            }
         }

         var6 = var3;
         break;
      }

      if (var2 == 0) {
         if (var6.scale() < 0) {
            return var3.setScale(0).toPlainString();
         }

         var6 = var3;
      }

      return var6.toPlainString();
   }

   public static double n(String var0) {
      int var10000 = p.E;
      String var2 = var0.strip().replace(",", "").replace("_", "").replace(" ", "").replace("$", "").toUpperCase(Locale.ROOT);
      int var1 = var10000;
      int var7 = (com.larpclient.DecompiledValues.integer(var2.isEmpty()));
      if (var1 == 0) {
         if (var7 != 0) {
            throw new NumberFormatException("Empty amount");
         }

         var7 = 0;
      }

      int var3 = var7;
      char var4 = var2.charAt(var2.length() - 1);
      int var5 = 0;

      while (true) {
         if (var5 < F.length) {
            if (var1 != 0) {
               break;
            }

            label43: {
               var7 = var4;
               if (var1 == 0) {
                  if (var4 != F[var5].charAt(0)) {
                     break label43;
                  }

                  var7 = 3 * (var5 + 1);
               }

               var3 = var7;
               var2 = var2.substring(0, var2.length() - 1);
            }

            var5++;
            if (var1 == 0) {
               continue;
            }
         }

         String var9 = var2;
         if (var1 == 0) {
            if (var2.isEmpty()) {
               break;
            }

            var9 = var2;
         }

         if (var9.matches("[0-9]*\\.?[0-9]*")) {
            double var10 = new BigDecimal(var2).movePointRight(var3).doubleValue();
            if (Module.Z) {
               p.E = ++var1;
            }

            return var10;
         }
         break;
      }

      throw new NumberFormatException("Not an amount: " + var0);
   }

   public z P(z var1) {
      int var2 = p.E;
      z var10000 = var1;
      if (var2 == 0) {
         if (var1 == this) {
            throw new IllegalArgumentException("Range bounds must share limits and step");
         }

         var10000 = var1;
      }

      double var3 = var10000.B;
      if (var2 == 0) {
         if (var10000.B != this.B) {
            throw new IllegalArgumentException("Range bounds must share limits and step");
         }

         var3 = var1.j;
      }

      z var10001 = this;
      if (var2 == 0) {
         if (var3 != this.j) {
            throw new IllegalArgumentException("Range bounds must share limits and step");
         }

         if (var2 != 0) {
            return var1;
         }

         var3 = var1.N;
         var10001 = this;
      }

      if (var3 != var10001.N) {
         throw new IllegalArgumentException("Range bounds must share limits and step");
      }

      this.P = var1;
      var1.v = this;
      return this;
   }

   public z N() {
      return this.P;
   }

   public boolean Z() {
      return this.v != null;
   }

   public z P(String var1) {
      this.t = Objects.requireNonNull(var1);
      return this;
   }

   public boolean C$Z() {
      return this.t != null;
   }

   public String A() {
      return this.t;
   }

   public String e() {
      int var1 = p.E;
      z var10000 = this;
      if (var1 == 0) {
         if (this.P != null) {
            return String.format(Locale.US, "%.1f - %.1f", this.getValue(), this.P.getValue());
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.t != null) {
            return String.format(Locale.US, "%.1f%s", this.getValue(), this.t);
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.V) {
            return w(this.getValue());
         }

         var10000 = this;
      }

      return var10000.getValueAsString();
   }

   public String p() {
      int var1 = p.E;
      z var10000 = this;
      if (var1 == 0) {
         if (this.P != null) {
            return String.format(Locale.US, "%.1f - %.1f", this.j, this.j);
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.t != null) {
            return String.format(Locale.US, "%.1f%s", this.j, this.t);
         }

         var10000 = this;
      }

      return var10000.getValueAsString();
   }

   public double n() {
      return this.B;
   }

   public double x() {
      return this.j;
   }

   public double e$D() {
      return this.N;
   }

   public double a() {
      return (this.getValue() - this.B) / (this.j - this.B);
   }

   public void B(double var1) {
      this.Q(this.B + (this.j - this.B) * Math.max(0.0, Math.min(1.0, var1)));
   }

   public String getEditValueAsString() {
      int var1 = p.E;
      Object var10000 = this;
      if (var1 == 0) {
         if (this.V) {
            return w(this.getValue());
         }

         var10000 = this.getValue();
      }

      return BigDecimal.valueOf((Double)var10000).stripTrailingZeros().toPlainString();
   }

   public void setFromEditString(String var1) {
      double var2 = this.V ? n(var1) : Double.parseDouble(var1);
      if (Double.compare(var2, this.getValue()) != 0) {
         this.Q(var2);
      }
   }

   @Override
   public String getValueAsString() {

      int var1 = p.E;
      z var10000 = this;
      if (var1 == 0) {
         if (this.V) {
            return w(this.getValue());
         }

         var10000 = this;
      }

      double var2 = var10000.N;
      if (var1 == 0) {
         if (!(var10000.N >= 1.0)) {
            return String.format(Locale.ROOT, "%.1f", this.getValue());
         }

         var2 = this.getValue();
      }

      return String.valueOf((int)var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
