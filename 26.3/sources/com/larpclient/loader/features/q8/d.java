package com.larpclient.loader.features.q8;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.LongPredicate;
import net.minecraft.world.level.ChunkPos;

public final class d {
   public static final int R = 8192;
   private final Map<Long, com.larpclient.loader.features.q8.d.g[]> w = new LinkedHashMap<>();
   private final Set<Long> t = new HashSet<>();
   private final Set<Long> F = new HashSet<>();
   private final Set<Long> i = new HashSet<>();
   private int s;
   private int d;
   private static  String a;

   public void K() {
      this.w.clear();
      this.t.clear();
      this.F.clear();
      this.i.clear();
      this.s = 0;
   }

   public void h(long var1) {
      this.w.remove(var1);
      this.t.remove(var1);
      this.F.remove(var1);
      this.i.remove(var1);
   }

   public static boolean Q(com.larpclient.loader.features.q8.d.g[] var0, int var1, int var2) {
      int var4 = 1;
      int var3 = __$h.e;

      int var10000;
      while (true) {
         if (var4 <= Math.min(var1, var0.length - 1)) {
            int var5 = (var2 + var4 - 1) * 16;
            var10000 = var5 + 15;
            if (var3 != 0) {
               break;
            }

            int var6 = var10000;
            if (var3 == 0) {
               label31:
               if (var6 >= -64) {
                  var10000 = var5;
                  if (var3 == 0) {
                     if (var5 > 184) {
                        break label31;
                     }

                     var10000 = var6;
                  }

                  if (var10000 < 62 && var0[var4] == com.larpclient.loader.features.q8.d.g.X) {
                     return true;
                  }
               }

               var4++;
            }

            if (var3 == 0) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return (var10000 != 0);
   }

   public boolean a(int var1, int var2, int var3, int var4, BitSet var5, BitSet var6, List<com.larpclient.loader.features.q8.d.g> var7) {
      BitSet var19 = null;
      int var20 = 0;
      int var8 = __$h.e;
      int var10000 = var3;
      if (var8 == 0) {
         label141:
         if (var3 > 0) {
            var10000 = var3;
            if (var8 == 0) {
               if (var3 > 256) {
                  break label141;
               }

               var10000 = var3;
            }

            label131: {
               label130: {
                  label148: {
                     if (var8 == 0) {
                        if (var10000 != this.s) {
                           break label148;
                        }

                        var10000 = var4;
                     }

                     if (var8 != 0) {
                        break label131;
                     }

                     if (var10000 == this.d) {
                        break label130;
                     }
                  }

                  this.K();
                  this.s = var3;
                  this.d = var4;
               }

               var10000 = var1;
            }

            long var9;
            label118: {
               label149: {
                  var9 = ChunkPos.pack(var10000, var2);
                  Map var17 = this.w;
                  if (var8 == 0) {
                     if (this.w.containsKey(var9)) {
                        break label149;
                     }

                     var17 = this.w;
                  }

                  var10000 = var17.size();
                  if (var8 != 0) {
                     break label118;
                  }

                  if (var10000 >= 8192) {
                     var10000 = 1;
                     break label118;
                  }
               }

               var10000 = 0;
            }

            int var11 = var10000;
            if (var11 != 0) {
               this.h(this.w.keySet().iterator().next());
            }

            com.larpclient.loader.features.q8.d.g[] var12 = this.w.computeIfAbsent(var9, var1x -> {
               com.larpclient.loader.features.q8.d.g[] var2x = new com.larpclient.loader.features.q8.d.g[this.s + 2];
               Arrays.fill(var2x, com.larpclient.loader.features.q8.d.g.G);
               return var2x;
            });
            int var13 = 0;
            int var14 = 0;

            label106: {
               while (true) {
                  if (var14 < var12.length) {
                     if (var8 != 0) {
                        break;
                     }

                     label152: {
                        var19 = var5;
                        label99:
                        if (var8 == 0) {
                           if (var5 != null) {
                              var19 = var5;
                              if (var8 != 0) {
                                 break label99;
                              }

                              if (var5.get(var14)) {
                                 var12[var14] = var13 < var7.size()
                                    ? (com.larpclient.loader.features.q8.d.g)var7.get(var13)
                                    : com.larpclient.loader.features.q8.d.g.G;
                                 var13++;
                                 if (var8 == 0) {
                                    break label152;
                                 }
                              }
                           }

                           var19 = var6;
                        }

                        if (var8 == 0) {
                           if (var19 == null) {
                              break label152;
                           }

                           var19 = var6;
                        }

                        if (var19.get(var14)) {
                           var12[var14] = com.larpclient.loader.features.q8.d.g.r;
                        }
                     }

                     var14++;
                     if (var8 == 0) {
                        continue;
                     }
                  }

                  var20 = (Q(var12, this.s, this.d) ? 1 : 0);
                  if (var8 == 0) {
                     if (var20 == 0) {
                        break;
                     }

                     var20 = (this.t.add(var9) ? 1 : 0);
                  }

                  if (var8 != 0) {
                     break label106;
                  }

                  if (var20 != 0) {
                     var20 = 1;
                     break label106;
                  }
                  break;
               }

               var20 = 0;
            }

            byte var15 = var20;
            byte var21 = var15;
            if (var8 == 0) {
               if (var15 == 0) {
                  if (var8 != 0) {
                     return (var11 != 0);
                  }

                  if (var11 == 0) {
                     return false;
                  }
               }

               var21 = 1;
            }

            return (var21 != 0);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public Set<Long> H() {
      return Set.copyOf(this.t);
   }

   public Set<Long> m() {
      return Set.copyOf(this.i);
   }

   public int M() {
      return this.w.size();
   }

   public static com.larpclient.loader.features.q8.d.g J(byte[] var0) {
      int var1 = __$h.e;
      byte[] var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return com.larpclient.loader.features.q8.d.g.G;
         }

         var10000 = var0;
      }

      int var8 = var10000.length;
      if (var1 == 0) {
         if (var8 != 2048) {
            return com.larpclient.loader.features.q8.d.g.G;
         }

         var8 = 1;
      }

      int var2 = var8;
      byte var3 = 1;
      byte[] var4 = var0;
      int var5 = var4.length;
      int var6 = 0;

      while (true) {
         if (var6 < var5) {
            byte var7 = var4[var6];
            if (var1 != 0) {
               break;
            }

            byte var10001 = var7;
            if (var1 == 0) {
               var10001 = (byte)(var7 == 0 ? 1 : 0);
            }

            var2 &= var10001;
            var10001 = var7;
            if (var1 == 0) {
               var10001 = (byte)(var7 == -1 ? 1 : 0);
            }

            var3 &= var10001;
            if (var1 == 0) {
               if (var2 == 0 && var3 == 0) {
                  return com.larpclient.loader.features.q8.d.g.t;
               }

               var6++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         if (var2 != 0) {
            return com.larpclient.loader.features.q8.d.g.X;
         }
         break;
      }

      return com.larpclient.loader.features.q8.d.g.V;
   }

   public static List<List<Long>> H(Set<Long> var0) {
      ArrayList var15 = null;
      int var10000 = __$h.e;
      TreeSet var2 = new TreeSet(var0);
      ArrayList var3 = new ArrayList();
      int var1 = var10000;

      while (true) {
         if (!var2.isEmpty()) {
            long var4 = (Long)var2.iterator().next();
            var2.remove(var4);
            ArrayDeque var6 = new ArrayDeque();
            var6.add(var4);
            var15 = new ArrayList();
            if (var1 != 0) {
               break;
            }

            List var7 = var15;

            label84: {
               label83:
               while (true) {
                  int var16 = (var6.isEmpty() ? 1 : 0);

                  label81:
                  while (true) {
                     if (var16 != 0) {
                        break label83;
                     }

                     long var8 = (Long)var6.removeFirst();
                     var7.add(var8);
                     ChunkPos var10 = ChunkPos.unpack(var8);
                     if (var1 != 0) {
                        break label84;
                     }

                     int var11 = -2;

                     while (var11 <= 2) {
                        var16 = -2;
                        if (var1 != 0) {
                           continue label81;
                        }

                        int var12 = -2;

                        while (true) {
                           if (var12 <= 2) {
                              if (var1 != 0) {
                                 break;
                              }

                              label70: {
                                 label97: {
                                    var16 = var11;
                                    label68:
                                    if (var1 == 0) {
                                       if (var11 == 0) {
                                          var16 = var12;
                                          if (var1 != 0) {
                                             break label68;
                                          }

                                          if (var12 == 0) {
                                             break label97;
                                          }
                                       }

                                       var16 = var10.x() + var11;
                                    }

                                    long var13 = ChunkPos.pack(var16, var10.z() + var12);
                                    if (var1 != 0) {
                                       break label70;
                                    }

                                    if (var2.remove(var13)) {
                                       var6.addLast(var13);
                                    }
                                 }

                                 var12++;
                              }

                              if (var1 == 0) {
                                 continue;
                              }
                           }

                           var11++;
                           break;
                        }

                        if (var1 != 0) {
                           break;
                        }
                     }

                     if (var1 != 0) {
                        break label83;
                     }
                     break;
                  }
               }

               var3.add(List.copyOf(var7));
            }

            if (var1 == 0) {
               continue;
            }
         }

         var15 = List.copyOf(var3);
         break;
      }

      return var15;
   }

   public static long R(List<Long> var0, int var1, int var2) {
      int var3 = __$h.e;
      Object var10000 = var0;
      if (var3 == 0) {
         if (var0.isEmpty()) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var0.stream().min(Comparator.<Long>comparingDouble(var2x -> {
            ChunkPos var3x = ChunkPos.unpack(var2x);
            double var4 = (double)var3x.x() - var1;
            double var6 = (double)var3x.z() - var2;
            return var4 * var4 + var6 * var6;
         }).thenComparingLong(Long::longValue)).orElseThrow();
      }

      return (Long)var10000;
   }

   public List<Long> R(int var1, int var2, int var3) {
      List var11 = null;
      int var10000 = __$h.e;
      ArrayList var5 = new ArrayList();
      int var4 = var10000;
      Iterator var6 = H(this.t).iterator();

      while (true) {
         if (var6.hasNext()) {
            var11 = (List)var6.next();
            if (var4 != 0) {
               break;
            }

            List var7 = var11;
            List var12 = var7;
            if (var4 == 0) {
               if (var7.size() < var1) {
                  continue;
               }

               var12 = var7;
            }

            boolean var8 = var12.stream().anyMatch(this.F::contains);
            this.F.addAll(var7);
            if (var8) {
               continue;
            }

            long var9 = R(var7, var2, var3);
            if (var4 == 0 && this.i.add(var9)) {
               var5.add(var9);
            }

            if (var4 == 0) {
               continue;
            }
         }

         var11 = List.copyOf(var5);
         break;
      }

      return var11;
   }

   public boolean W(LongPredicate var1) {
      boolean var3 = false;
      int var2 = __$h.e;
      Iterator var4 = List.copyOf(this.w.keySet()).iterator();

      boolean var10000;
      while (true) {
         if (var4.hasNext()) {
            label22: {
               long var5 = (Long)var4.next();
               if (var2 == 0) {
                  var10000 = var1.test(var5);
                  if (var2 != 0) {
                     break;
                  }

                  if (var10000) {
                     break label22;
                  }

                  this.h(var5);
               }

               var3 = true;
            }

            if (var2 == 0) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public enum g { G, V, X, r, t }
}
