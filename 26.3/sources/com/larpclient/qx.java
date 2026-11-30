package com.larpclient;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public final class qx {
   private final Map<qx.q, Integer> w = x();
   private final Map<qx.q, String> m = x();
   private Object n;
   private int A;

   private static <V> Map<qx.q, V> x() {
      return new LinkedHashMap<qx.q, V>(64, 0.75F, true) {
         @Override
         protected boolean removeEldestEntry(Entry<qx.q, V> var1) {
            int var2 = gw.v;
            int var10000 = this.size();
            if (var2 == 0) {
               var10000 = var10000 > 512 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000);
         }
      };
   }

   public void o(Object var1, int var2) {
      qx var10000;
      int var3 = gw.v;
      var10000 = this;
      label18:
      if (var3 == 0) {
         if (this.n == var1) {
            var10000 = this;
            if (var3 != 0) {
               break label18;
            }

            if (this.A == var2) {
               return;
            }
         }

         this.w.clear();
         this.m.clear();
         this.n = var1;
         var10000 = this;
      }

      var10000.A = var2;
   }

   public int o(String var1, int var2, IntSupplier var3) {
      int var4 = gw.v;
      Object var10000 = var1;
      if (var4 == 0) {
         if (var1.length() > 256) {
            return var3.getAsInt();
         }

         var10000 = this.w.computeIfAbsent(new qx.q(var1, var2, 0), var1x -> var3.getAsInt());
      }

      return (Integer)var10000;
   }

   public String r(String var1, int var2, int var3, Supplier<String> var4) {
      int var5 = gw.v;
      String var10000 = var1;
      if (var5 == 0) {
         if (var1.length() > 256) {
            return (String)var4.get();
         }

         var10000 = this.m.computeIfAbsent(new qx.q(var1, var2, var3), var1x -> (String)var4.get());
      }

      return var10000;
   }

   int Z() {
      return this.w.size();
   }

   int j() {
      return this.m.size();
   }

   private record q(String text, int style, int width) {
   }
}
