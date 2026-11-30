package com.larpclient.loader.features.q3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;

public final class f {
   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static Map<Integer, f.z> E(Map<Integer, f.z> var0, Map<Integer, f.z> var1, boolean var2) {
      HashMap var4 = new HashMap();
      HashMap var5 = new HashMap();
      boolean var10000 = iq.Mk;
      HashMap var6 = new HashMap();
      var0.values().forEach(var2x -> {
         var4.merge(var2x.item, var2x.purchased, Integer::sum);
         var5.merge(var2x.item, var2x.count, Integer::sum);
      });
      boolean var3 = var10000;
      var1.values().forEach(var1x -> var6.merge(var1x.item, var1x.count, Integer::sum));
      var1.values().forEach(var1x -> var4.merge(var1x.item, var1x.purchased, Math::max));
      if (var2) {
         var6.forEach((var2x, var3x) -> var4.merge(var2x, Math.max(0, var3x - var5.getOrDefault(var2x, 0)), Integer::sum));
      }

      HashMap var7 = new HashMap();
      Iterator var8 = new TreeMap(var1).entrySet().iterator();

      while (true) {
         Entry var9;
         f.z var10;
         Map var17;
         Object var10001;
         if (var8.hasNext()) {
            var9 = (Entry)var8.next();
            var10 = (f.z)var9.getValue();
            var17 = var0;
            var10001 = (int)var9;
            if (!var3) {
               label54: {
                  f.z var11 = (f.z)var0.get(var9.getKey());
                  f.z var18 = var11;
                  if (!var3) {
                     if (var11 == null) {
                        var10001 = 0;
                        break label54;
                     }

                     var18 = var11;
                  }

                  var10001 = !var3 ? (var18.item.equals(var10.item) ? Math.min(var10.count, var11.purchased) : 0) : Math.min(var18.count, var11.purchased);
               }

               int var12 = Math.max(var10.purchased, var10001);
               int var13 = Math.min(var12, var4.getOrDefault(var10.item, 0));
               var7.put((Integer)var9.getKey(), new f.z(var10.item, var10.count, var13));
               var4.merge(var10.item, -var13, Integer::sum);
               if (!var3) {
                  continue;
               }

               var8 = new TreeMap(var7).entrySet().iterator();
               if (!var8.hasNext()) {
                  break;
               }

               var9 = (Entry)var8.next();
               var10 = (f.z)var9.getValue();
               var17 = var0;
               var10001 = (int)var9.getKey();
            }
         } else {
            var8 = new TreeMap(var7).entrySet().iterator();
            if (!var8.hasNext()) {
               break;
            }

            var9 = (Entry)var8.next();
            var10 = (f.z)var9.getValue();
            var17 = var0;
            var10001 = (int)var9.getKey();
         }

         while (true) {
            f.z var14 = (f.z)var17.get(var10001);
            int var15 = var10.count
               - (
                  !var3
                     ? (var14 != null ? (!var3 ? (var14.item.equals(var10.item) ? var14.count : 0) : var14.count) : 0)
                     : (!var3 ? (var14.item.equals(var10.item) ? var14.count : 0) : var14.count)
               );
            int var16 = Math.min(Math.max(0, var15), Math.min(var10.count - var10.purchased, var4.getOrDefault(var10.item, 0)));
            var7.put((Integer)var9.getKey(), new f.z(var10.item, var10.count, var10.purchased + var16));
            var4.merge(var10.item, -var16, Integer::sum);
            if (var3 || !var8.hasNext()) {
               return var7;
            }

            var9 = (Entry)var8.next();
            var10 = (f.z)var9.getValue();
            var17 = var0;
            var10001 = (int)var9.getKey();
         }
      }

      return var7;
   }

   public record z(String item, int count, int purchased) {
      private static  String a;

      public z(String item, int count, int purchased) {
         int var10000 = (iq.Mk ? 1 : 0);
         
         boolean var4 = (var10000 != 0);
         var10000 = count;
         if (!var4) {
            if (count < 0) {
               throw new IllegalArgumentException(a);
            }

            var10000 = purchased;
         }

         if (!var4) {
            if (var10000 < 0) {
               throw new IllegalArgumentException(a);
            }

            var10000 = purchased;
         }

         if (var10000 <= count) {
            this.item = item;
            this.count = count;
            this.purchased = purchased;
         } else {
            throw new IllegalArgumentException(a);
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
