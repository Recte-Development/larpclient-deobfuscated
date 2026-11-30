package com.larpclient;

import java.util.BitSet;

public final class hx {
   public static final int G = 15;
   public static final int B = 7;
   private static final int P = 225;
   private static final int p = 57;
   public static  hx i;
   public static  hx u;
   private final BitSet R;
   private static  String[] a;
   private static  String[] b;

   private hx(BitSet var1) {
      this.R = var1;
   }

   private static int j(int var0, int var1) {
      if (var0 >= 0 && var1 >= 0 && var0 < 15 && var1 < 15) {
         return var1 * 15 + var0;
      } else {
         throw new IndexOutOfBoundsException("Cell outside the drawing");
      }
   }

   public boolean V(int var1, int var2) {
      return this.R.get(j(var1, var2));
   }

   public boolean K() {
      return this.R.isEmpty();
   }

   public int I() {
      return this.R.cardinality();
   }

   public hx c(int var1, int var2, boolean var3) {
      int var10000 = gw.v;
      int var5 = j(var1, var2);
      int var4 = var10000;
      Object var7 = this;
      if (var4 == 0) {
         if (this.R.get(var5) == var3) {
            return this;
         }

         var7 = this.R.clone();
      }

      BitSet var6 = (BitSet)var7;
      var6.set(var5, var3);
      return new hx(var6);
   }

   public String x() {
      int var10000 = gw.v;
      StringBuilder var2 = new StringBuilder(57);
      int var1 = var10000;
      int var3 = 0;

      label39:
      while (true) {
         var10000 = var3;

         label37:
         while (var10000 < 57) {
            int var4 = 0;
            int var5 = 0;

            while (var5 < 4) {
               var10000 = (com.larpclient.DecompiledValues.integer(this.R.get(var3 * 4 + var5)));
               if (var1 != 0) {
                  continue label37;
               }

               label31: {
                  if (var1 == 0) {
                     if (var10000 == 0) {
                        break label31;
                     }

                     var10000 = var4 | 8 >> var5;
                  }

                  var4 = var10000;
               }

               var5++;
               if (var1 != 0) {
                  break;
               }
            }

            var2.append(Character.forDigit(var4, 16));
            var3++;
            if (var1 != 0) {
               return var2.toString();
            }
            continue label39;
         }

         return var2.toString();
      }
   }

   public static hx t(String var0) {
      int var1 = gw.v;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            throw new IllegalArgumentException("Expected 57 hex digits");
         }

         var10000 = var0;
      }

      if (var10000.length() == 57) {
         BitSet var2 = new BitSet(225);
         int var3 = 0;

         label57:
         while (true) {
            int var6 = var3;
            int var10001 = 57;

            label55:
            while (var6 < var10001) {
               int var4 = Character.digit(var0.charAt(var3), 16);
               int var7 = var4;
               if (var1 == 0) {
                  if (var4 < 0) {
                     throw new IllegalArgumentException("Expected hex digits");
                  }

                  var7 = 0;
               }

               int var5 = var7;

               while (var5 < 4) {
                  label70: {
                     var6 = var4;
                     if (var1 == 0) {
                        var10001 = 8 >> var5;
                        if (var1 != 0) {
                           continue label55;
                        }

                        if ((var4 & var10001) == 0) {
                           break label70;
                        }

                        var6 = var3 * 4 + var5;
                     }

                     if (var6 >= 225) {
                        throw new IllegalArgumentException("Cell outside the drawing");
                     }

                     var2.set(var3 * 4 + var5);
                  }

                  var5++;
                  if (var1 != 0) {
                     break;
                  }
               }

               var3++;
               if (var1 != 0) {
                  return new hx(var2);
               }
               continue label57;
            }

            return new hx(var2);
         }
      } else {
         throw new IllegalArgumentException("Expected 57 hex digits");
      }
   }

   @Override
   public boolean equals(Object var1) {
      int var2 = gw.v;
      Object var10000 = var1;
      if (var2 == 0) {
         if (!(var1 instanceof hx)) {
            return false;
         }

         var10000 = var1;
      }

      hx var3 = (hx)var10000;
      boolean var4 = this.R.equals(var3.R);
      return var2 != 0 ? var4 : var4;
   }

   @Override
   public int hashCode() {
      return this.R.hashCode();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
