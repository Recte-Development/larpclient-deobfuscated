package com.larpclient.loader.features.q8;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.world.level.ChunkPos;

public final class jb {
   private static  String a;

   public static List<com.larpclient.loader.features.q8.jb.u> Q(Set<Long> var0, int var1) {
      int var2 = __$h.e;
      int var10000 = var1;
      if (var2 == 0) {
         if (var1 < 0) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000 > 4) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var0.size();
      }

      if (var10000 <= 1024) {
         TreeSet var3 = new TreeSet(var0);
         ArrayList var4 = new ArrayList();

         while (!var3.isEmpty()) {
            HashSet var5 = new HashSet();
            ArrayDeque var6 = new ArrayDeque();
            long var20 = (Long)var3.first();

            label74:
            while (true) {
               long var7 = var20;
               var3.remove(var7);
               var6.add(var7);
               double var9 = 0.0;
               double var11 = 0.0;

               label71:
               while (true) {
                  var10000 = (var6.isEmpty() ? 1 : 0);

                  label68:
                  while (var10000 == 0) {
                     long var13 = (Long)var6.removeFirst();
                     var5.add(var13);
                     ChunkPos var15 = ChunkPos.unpack(var13);
                     if (var2 != 0) {
                        break label71;
                     }

                     var9 += var15.getMinBlockX() + 8.0;
                     var11 += var15.getMinBlockZ() + 8.0;
                     int var16 = -var1;

                     label65:
                     while (var16 <= var1) {
                        var10000 = var1;
                        if (var2 != 0) {
                           continue label68;
                        }

                        int var17 = -var1;

                        while (true) {
                           if (var17 <= var1) {
                              var20 = ChunkPos.pack(var15.x() + var16, var15.z() + var17);
                              if (var2 != 0) {
                                 continue label74;
                              }

                              long var18 = var20;
                              if (var2 == 0) {
                                 if (var3.remove(var18)) {
                                    var6.addLast(var18);
                                 }

                                 var17++;
                              }

                              if (var2 == 0) {
                                 continue;
                              }
                           }

                           var16++;
                           if (var2 != 0) {
                              break label65;
                           }
                           break;
                        }
                     }

                     if (var2 == 0) {
                        continue label71;
                     }
                     break;
                  }

                  var4.add(new com.larpclient.loader.features.q8.jb.u(Set.copyOf(var5), var9 / var5.size(), var11 / var5.size()));
                  break;
               }

               if (var2 != 0) {
                  return List.copyOf(var4);
               }
               break;
            }
         }

         return List.copyOf(var4);
      } else {
         throw new IllegalArgumentException(a);
      }
   }

   private jb() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public static class u { public u(Object... args) {} 
    public static <T> T members(Object... args) { return null; }

    public static int x(Object... args) { return 0; }

    public static int z(Object... args) { return 0; }
}
}
