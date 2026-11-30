package com.larpclient.loader.features.q3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public final class rj {
   private final int[] d = new int[4];
   private int F;
   private static  String[] a;
   private static  String[] b;

   public void g() {
      Arrays.fill(this.d, 0);
      this.F = 0;
   }

   public int A(int var1) {
      ArrayList var10 = null;
      ArrayList var11 = null;
      boolean var2;
      label103: {
         var2 = iq.Mk;
         rj var10000 = this;
         if (!var2) {
            if (this.F != 0) {
               break label103;
            }

            var10000 = this;
         }

         var10000.F = var1;
      }

      ArrayList var3 = new ArrayList();
      int var4 = this.d[1] + this.d[2] + this.d[3];
      int var5 = 1;

      int[] var7;
      int var10001;
      label96: {
         label95: {
            label94:
            while (true) {
               if (var5 <= 3) {
                  var7 = this.d;
                  var10001 = var5;
                  if (var2) {
                     break label96;
                  }

                  label108: {
                     int var8 = this.d[var5];
                     if (!var2) {
                        if (var8 >= 3) {
                           break label108;
                        }

                        var8 = var5;
                     }

                     label109: {
                        rj var12 = this;
                        if (!var2) {
                           label84: {
                              if (var8 != this.F) {
                                 var8 = this.d[var5];
                                 if (var2) {
                                    break label84;
                                 }

                                 if (var8 >= 2) {
                                    var8 = this.d[this.F];
                                    if (var2) {
                                       break label84;
                                    }

                                    if (var8 != 3) {
                                       break label108;
                                    }
                                 }
                              }

                              var8 = var5;
                           }

                           if (var2) {
                              break label109;
                           }

                           var12 = this;
                        }

                        label72: {
                           if (var8 == var12.F) {
                              var7 = this.d;
                              if (var2) {
                                 break label72;
                              }

                              if (this.d[var5] == 2) {
                                 var8 = var4;
                                 if (var2) {
                                    break label109;
                                 }

                                 if (var4 < 4) {
                                    break label108;
                                 }
                              }
                           }

                           var7 = this.d;
                        }

                        var8 = var7[var5];
                     }

                     int var6 = var8;

                     while (var6 < 3) {
                        var10 = var3;
                        var10001 = var5;
                        if (var2) {
                           break label94;
                        }

                        var3.add(var5);
                        var6++;
                        if (var2) {
                           break;
                        }
                     }
                  }

                  var5++;
                  if (!var2) {
                     continue;
                  }
               }

               var11 = var3;
               if (var2) {
                  break label95;
               }

               if (var3.isEmpty()) {
                  return this.F;
               }

               var10 = var3;
               var10001 = ThreadLocalRandom.current().nextInt(var3.size());
               break;
            }

            var11 = var10.get(var10001);
         }

         var5 = (Integer)var11;
         var7 = this.d;
         var10001 = var5;
      }

      var7[var10001]++;
      return var5;
   }

   public static int[] A(int[] var0) {
      int[] var10 = null;
      int[] var12 = null;
      int[] var2 = new int[3];
      boolean var1 = iq.Mk;
      int[] var3 = new int[9];
      int var10000 = var0.length;
      if (!var1) {
         if (var10000 != 9) {
            throw new IllegalArgumentException("Horse Racing requires nine items.");
         }

         var10000 = 0;
      }

      int var4 = var10000;

      while (true) {
         if (var4 < 9) {
            var10 = var0;
            if (var1) {
               break;
            }

            int var5 = var0[var4];
            var10000 = var5;
            if (!var1) {
               if (var5 < 0) {
                  throw new IllegalArgumentException("Use three armor types, three of each.");
               }

               var10000 = var5;
            }

            if (var10000 > 2) {
               throw new IllegalArgumentException("Use three armor types, three of each.");
            }

            var2[var5]++;
            var3[var4] = var5 + 1;
            var4++;
            if (!var1) {
               continue;
            }
         }

         var10 = var2;
         break;
      }

      int[] var8 = var10;
      int var9 = var8.length;
      int var6 = 0;

      while (true) {
         if (var6 < var9) {
            var12 = var8;
            if (var1) {
               break;
            }

            int var7 = var8[var6];
            if (!var1) {
               if (var7 != 3) {
                  throw new IllegalArgumentException("Use three armor types, three of each.");
               }

               var6++;
            }

            if (!var1) {
               continue;
            }
         }

         var12 = var3;
         break;
      }

      return var12;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
