package com.larpclient;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.LongPredicate;
import net.minecraft.world.level.ChunkPos;

public final class pu {
   public static final int j = -4;
   public static final int Y = 8;
   public static final int p = 625;
   private final Map<Long, byte[][]> k = new HashMap<>();
   private final Set<Long> i = new HashSet<>();

   public void b() {
      this.k.clear();
      this.i.clear();
   }

   public void H(long var1) {
      this.k.remove(var1);
      this.i.remove(var1);
   }

   public void N(LongPredicate var1) {
      this.k.keySet().removeIf(var1x -> {
         int var2 = q5.n;
         boolean var10000 = var1.test(var1x);
         if (var2 == 0) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.i.retainAll(this.k.keySet());
   }

   public int w() {
      return this.k.size();
   }

   public Set<Long> Q() {
      Set var1 = Set.copyOf(this.i);
      this.i.clear();
      return var1;
   }

   public void x(int var1, int var2, int var3, BitSet var4, BitSet var5, List<byte[]> var6) {
      int var22 = 0;
      int var26 = 0;
      int var27 = 0;
      int var7;
      long var8;
      Object var21;
      label146: {
         int var10000 = q5.n;
         var8 = ChunkPos.pack(var1, var2);
         var7 = var10000;
         Map var20 = this.k;
         long var10001 = var8;
         if (var7 == 0) {
            if (!this.k.containsKey(var8)) {
               var21 = (byte[])this;
               if (var7 != 0) {
                  break label146;
               }

               if (this.k.size() >= 625) {
                  return;
               }
            }

            var20 = this.k;
            var10001 = var8;
         }

         var21 = var20.computeIfAbsent(var10001, var0 -> (byte[])(new byte[13][]));
      }

      byte[][] var10 = (byte[][])var21;
      byte var11 = 0;
      int var12 = 0;
      int var13 = var4.nextSetBit(0);

      while (true) {
         if (var13 >= 0) {
            if (var7 != 0) {
               break;
            }

            byte[] var14 = var12 < var6.size() ? (byte[])var6.get(var12) : null;
            var12++;
            int var15 = var3 + var13;
            label106:
            if (var7 == 0) {
               label130: {
                  if (var15 >= -4) {
                     var22 = var15;
                     if (var7 != 0) {
                        break label130;
                     }

                     label127:
                     if (var15 <= 8) {
                        var21 = var14;
                        if (var7 == 0) {
                           if (var14 == null) {
                              break label127;
                           }

                           var21 = var14;
                        }

                        int var24 = var21.length;
                        if (var7 == 0) {
                           if (var24 != 2048) {
                              break label127;
                           }

                           var24 = var15 - -4;
                        }

                        int var16 = var24;
                        var21 = var14;
                        if (var7 == 0) {
                           var21 = L(var14) ? var14 : null;
                        }

                        byte[] var17 = var21;
                        if (var7 != 0) {
                           break label106;
                        }

                        if (!Arrays.equals(var10[var16], var17)) {
                           byte[] var28;
                           label113: {
                              var28 = var17;
                              if (var7 == 0) {
                                 if (var17 == null) {
                                    var28 = null;
                                    break label113;
                                 }

                                 var28 = (byte[])var17.clone();
                              }

                              var28 = var28;
                           }

                           var10[var16] = var28;
                           var11 = 1;
                        }
                     }
                  }

                  var22 = var4.nextSetBit(var13 + 1);
               }

               var13 = var22;
            }

            if (var7 == 0) {
               continue;
            }
         }

         var13 = var5.nextSetBit(0);
         break;
      }

      while (true) {
         if (var13 >= 0) {
            var26 = var3;
            if (var7 != 0) {
               break;
            }

            int var18 = var3 + var13;
            if (var7 == 0) {
               label90: {
                  label89:
                  if (var18 >= -4) {
                     var27 = var18;
                     if (var7 == 0) {
                        if (var18 > 8) {
                           break label89;
                        }

                        var27 = var18 - -4;
                     }

                     if (var7 != 0) {
                        break label90;
                     }

                     int var19 = var27;
                     if (var10[var19] != null) {
                        var10[var19] = null;
                        var11 = 1;
                     }
                  }

                  var27 = var5.nextSetBit(var13 + 1);
               }

               var13 = var27;
            }

            if (var7 == 0) {
               continue;
            }
         }

         var26 = var11;
         break;
      }

      if (var7 == 0 && var26 != 0) {
         this.i.add(var8);
      }
   }

   private static boolean L(byte[] var0) {
      byte[] var2 = var0;
      int var3 = var2.length;
      int var1 = q5.n;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            int var10000 = var2[var4];
            if (var1 != 0) {
               return (var10000 != 0);
            }

            byte var5 = (byte)var10000;
            if (var1 != 0) {
               return (var5 != 0);
            }

            if ((var5 & 15) == 5) {
               break;
            }

            var10000 = var5 & 255;
            if (var1 != 0) {
               return (var10000 != 0);
            }

            if (var10000 >> 4 == 5) {
               break;
            }

            var4++;
            if (var1 == 0) {
               continue;
            }
         }

         return false;
      }

      return true;
   }

   public boolean D(int var1, int var2, int var3) {
      int var10000 = q5.n;
      byte[][] var5 = this.k.get(ChunkPos.pack(var1, var3));
      int var4 = var10000;
      if (var5 != null) {
         var10000 = var2;
         if (var4 == 0) {
            if (var2 < -4) {
               return false;
            }

            var10000 = var2;
         }

         if (var10000 <= 8 && var5[var2 - -4] != null) {
            return true;
         }
      }

      return false;
   }

   public int d(int var1, int var2, int var3) {
      int var10000 = q5.n;
      byte[][] var5 = this.k.get(ChunkPos.pack(var1 >> 4, var3 >> 4));
      int var4 = var10000;
      int var6 = var2 >> 4;
      if (var5 != null) {
         if (var4 != 0) {
            return var6;
         }

         if (var6 >= -4) {
            if (var4 != 0) {
               return var6;
            }

            if (var6 <= 8 && var5[var6 - -4] != null) {
               int var7 = (var2 & 15) << 8 | (var3 & 15) << 4 | var1 & 15;
               int var8 = var5[var6 - -4][var7 >> 1] & 255;
               return var8 >> (var7 & 1) * 4 & 15;
            }
         }
      }

      return -1;
   }
}
