package com.larpclient.loader.features.q3;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

public final class id {
   private int[] S;
   private int[] l;
   private final Map<Integer, ArrayDeque<Integer>> D = new HashMap<>();

   public void u() {
      this.S = null;
      this.l = null;
      this.D.clear();
   }

   public int U(int var1, int var2) {
      boolean var10000 = iq.Mk;
      ArrayDeque var4 = this.D.get(var1);
      boolean var3 = var10000;
      Object var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return var2;
         }

         var5 = var4;
      }

      if (!var3) {
         if (var5.isEmpty()) {
            return var2;
         }

         var5 = var4.removeFirst();
      }

      return (Integer)var5;
   }

   public boolean Q(int var1, int var2) {
      int[] var6;
      int var10001;
      label44: {
         boolean var3 = iq.Mk;
         id var10000 = this;
         if (!var3) {
            if (this.S == null) {
               return false;
            }

            var10000 = this;
         }

         int var5 = var10000.S[var1];
         if (var3) {
            return (var5 != 0);
         }

         if (var5 > 0) {
            int var7 = this.S[var1];
            if (var3) {
               return (var7 != 0);
            }

            if (var7 == this.S[var2]) {
               var6 = this.l;
               var10001 = var1;
               if (var3) {
                  break label44;
               }

               if (this.l[var1] != this.l[var2]) {
                  var6 = this.l;
                  var10001 = var1;
                  break label44;
               }
            }
         }

         return false;
      }

      int var4 = var6[var10001];
      this.l[var1] = this.l[var2];
      this.l[var2] = var4;
      return true;
   }

   public boolean Y() {
      return this.S != null;
   }

   public int e(int var1) {
      return this.l[var1];
   }

   public void G(int[] var1, int[] var2) {
      int[] var10 = null;
      ArrayDeque var10002 = null;
      int var7 = 0;
      int[] var8 = null;
      id var9 = null;
      boolean var3 = iq.Mk;
      id var10000 = this;
      if (!var3) {
         if (this.S != null) {
            int var4 = 0;

            while (true) {
               if (var4 < var1.length) {
                  var7 = var1[var4];
                  if (var3) {
                     break;
                  }

                  label94: {
                     label108: {
                        label109: {
                           if (!var3) {
                              if (var7 == -2) {
                                 break label94;
                              }

                              var8 = var1;
                              if (var3) {
                                 break label109;
                              }

                              var7 = var1[var4];
                           }

                           if (var7 == this.S[var4]) {
                              break label94;
                           }

                           var9 = this;
                           if (var3) {
                              break label108;
                           }

                           var8 = this.S;
                        }

                        if (var8[var4] <= 0) {
                           break label94;
                        }

                        var9 = this.D.computeIfAbsent(this.S[var4], var0 -> new ArrayDeque<>());
                     }

                     ((ArrayDeque)var9).add(this.l[var4]);
                  }

                  var4++;
                  if (!var3) {
                     continue;
                  }
               }

               var7 = 0;
               break;
            }

            var4 = var7;

            while (var4 < var1.length) {
               label112: {
                  label113: {
                     var10 = var1;
                     int var10001 = var4;
                     if (!var3) {
                        if (var1[var4] == -2) {
                           break label112;
                        }

                        var10 = var1;
                        if (var3) {
                           break label113;
                        }

                        var10001 = var4;
                     }

                     if (((Object[])var10)[var10001] == this.S[var4]) {
                        break label112;
                     }

                     var10 = this.D.get(var1[var4]);
                  }

                  int var11;
                  label57: {
                     label56: {
                        label115: {
                           ArrayDeque var5 = (ArrayDeque)var10;
                           var10002 = var5;
                           if (!var3) {
                              if (var5 == null) {
                                 break label115;
                              }

                              var10002 = var5;
                           }

                           if (var3) {
                              break label56;
                           }

                           if (!var10002.isEmpty()) {
                              var10002 = var5.removeFirst();
                              break label56;
                           }
                        }

                        var11 = var2[var4];
                        break label57;
                     }

                     var11 = (Integer)var10002;
                  }

                  this.l[var4] = var11;
                  this.S[var4] = var1[var4];
               }

               var4++;
               if (var3) {
                  break;
               }
            }

            return;
         }

         this.S = (int[])var1.clone();
         var10000 = this;
      }

      var10000.l = (int[])var2.clone();
   }
}
