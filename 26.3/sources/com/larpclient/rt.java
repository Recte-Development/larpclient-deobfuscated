package com.larpclient;

import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.function.Predicate;

public final class rt {
   public static final int n = 64;
   public static final double v = 3.0;
   private final IdentityHashMap<Object, Double> a = new IdentityHashMap<>();
   private final IdentityHashMap<Object, Double> T = new IdentityHashMap<>();

   public void N(Object var1, boolean var2, double var3) {
      boolean var5 = mp.Z;
      rt var10000 = this;
      if (!var5) {
         this.l(var3, var0 -> true);
         if (!var2) {
            this.a.remove(var1);
            return;
         }

         var10000 = this;
      }

      if (!var5) {
         if (var10000.a.size() >= 64) {
            if (var5) {
               return;
            }

            if (!this.a.containsKey(var1)) {
               R(this.a);
            }
         }

         this.a.put(var1, var3);
      }
   }

   public boolean I(Object var1, double var2) {
      int var10000 = (mp.Z ? 1 : 0);
      this.l(var2, var0 -> true);
      boolean var4 = (var10000 != 0);
      Double var5 = this.a.remove(var1);
      rt var6 = this;
      if (!var4) {
         if (this.T.containsKey(var1)) {
            return false;
         }

         var6 = this;
      }

      if (!var4) {
         if (var6.T.size() >= 64) {
            R(this.T);
         }

         this.T.put(var1, var2);
      }

      if (var5 != null) {
         double var7 = var2;
         if (!var4) {
            if (!(var2 >= var5)) {
               return false;
            }

            var7 = var2 - var5;
         }

         double var9;
         var10000 = (var9 = var7 - 3.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
         if (var4) {
            return (var10000 != 0);
         }

         if (var10000 <= 0) {
            return true;
         }
      }

      return false;
   }

   public void D(Object var1) {
      this.a.remove(var1);
   }

   public void l(double var1, Predicate<Object> var3) {
      this.a.entrySet().removeIf(var3x -> {
         boolean var4 = mp.Z;
         double var5;
         int var10000 = (var5 = var1 - var3x.getValue()) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         if (!var4) {
            if (var10000 >= 0) {
               double var6;
               var10000 = (var6 = var1 - var3x.getValue() - 3.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
               if (var4) {
                  return (var10000 != 0);
               }

               if (var10000 <= 0) {
                  byte var8 = (byte)(var3.test(var3x.getKey()) ? 1 : 0);
                  if (var4) {
                     return (var8 != 0);
                  }

                  if (var8 != 0) {
                     return false;
                  }
               }
            }

            var10000 = 1;
         }

         return (var10000 != 0);
      });
      this.T.entrySet().removeIf(var3x -> {
         boolean var4 = mp.Z;
         double var5;
         int var10000 = (var5 = var1 - var3x.getValue()) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         if (!var4) {
            if (var10000 >= 0) {
               double var6;
               var10000 = (var6 = var1 - var3x.getValue() - 12.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
               if (var4) {
                  return (var10000 != 0);
               }

               if (var10000 <= 0) {
                  byte var8 = (byte)(var3.test(var3x.getKey()) ? 1 : 0);
                  if (var4) {
                     return (var8 != 0);
                  }

                  if (var8 != 0) {
                     return false;
                  }
               }
            }

            var10000 = 1;
         }

         return (var10000 != 0);
      });
   }

   public int k() {
      return this.a.size();
   }

   public int x() {
      return this.T.size();
   }

   public void w() {
      this.a.clear();
      this.T.clear();
   }

   private static void R(IdentityHashMap<Object, Double> var0) {

      Object var2 = null;
      boolean var1 = mp.Z;
      double var3 = Double.POSITIVE_INFINITY;
      Iterator var5 = var0.entrySet().iterator();

      while (true) {
         if (var5.hasNext()) {
            Entry var6 = (Entry)var5.next();
            Object var10000 = var6.getValue();
            if (var1) {
               break;
            }

            label21: {
               if (!var1) {
                  if (!((Double)var10000 < var3)) {
                     break label21;
                  }

                  var2 = var6.getKey();
                  var10000 = var6.getValue();
               }

               var3 = (Double)var10000;
            }

            if (!var1) {
               continue;
            }
         }

         var0.remove(var2);
         break;
      }
   }
}
