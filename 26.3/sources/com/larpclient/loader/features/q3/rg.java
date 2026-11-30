package com.larpclient.loader.features.q3;

import com.larpclient.loader.features.q3.rg.s;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.IntSupplier;

public final class rg {
   private final ArrayDeque<s> B = new ArrayDeque<>();
   private final int[] y = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8};
   private final List<com.larpclient.loader.features.q3.rg.m> O = new ArrayList<>();
   private static  String a;

   public List<s> b() {
      List var1 = List.copyOf(this.B);
      this.B.clear();
      return var1;
   }

   public int f(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 0) {
            return var1;
         }

         var10000 = var1;
      }

      if (var2) {
         return var10000;
      } else {
         return var10000 < 9 ? this.y[var1] : var1;
      }
   }

   public int E(String var1) {
      boolean var10000 = iq.Mk;
      com.larpclient.loader.features.q3.rg.m var3 = this.s(var1);
      boolean var2 = var10000;
      com.larpclient.loader.features.q3.rg.m var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return -1;
         }

         var4 = var3;
      }

      return var4.D;
   }

   public void o(String var1, int var2) {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      int var4 = this.E(var1);
      boolean var3 = (var10000 != 0);
      var10000 = var4;
      if (!var3) {
         if (var4 < 0) {
            return;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 < 0) {
            return;
         }

         var10000 = var2;
      }

      if (var10000 < 9) {
         this.T(var4, this.y[var2]);
      }
   }

   public void U(int var1, int var2) {
      boolean var3 = iq.Mk;
      int var10000 = var2;
      if (!var3) {
         if (var2 < 0) {
            return;
         }

         var10000 = var2;
      }

      if (var10000 < 9) {
         for (com.larpclient.loader.features.q3.rg.m var5 : this.O) {
            com.larpclient.loader.features.q3.rg.m var7 = var5;
            if (!var3) {
               if (var5.d != var1) {
                  if (!var3) {
                     continue;
                  }
                  break;
               }

               var7 = var5;
            }

            label30: {
               if (!var3) {
                  if (n(var7.O)) {
                     var10000 = Integer.parseInt(var5.O.substring(6));
                     break label30;
                  }

                  var7 = var5;
               }

               var10000 = var7.D;
            }

            int var6 = var10000;
            if (var6 >= 0) {
               this.T(this.y[var2], var6);
            }

            return;
         }
      }
   }

   private void T(int var1, int var2) {
      rg var6 = null;
      boolean var3 = iq.Mk;
      int var10000 = var1;
      if (!var3) {
         if (var1 < 0) {
            return;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 < 0) {
            return;
         }

         var10000 = 0;
      }

      int var4 = var10000;

      while (var4 < 9) {
         label37: {
            label55: {
               int[] var5 = this.y;
               if (!var3) {
                  if (this.y[var4] == var1) {
                     this.y[var4] = var2;
                     if (!var3) {
                        break label37;
                     }
                  }

                  var6 = this;
                  if (var3) {
                     break label55;
                  }

                  var5 = this.y;
               }

               if (var5[var4] != var2) {
                  break label37;
               }

               var6 = this;
            }

            var6.y[var4] = var1;
         }

         var4++;
         if (var3) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void l(int[] var1) {
      int[] var4 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      this.O.clear();
      boolean var2 = (var10000 != 0);
      this.B.clear();
      int var3 = 0;

      int var10001;
      while (true) {
         if (var3 < 9) {
            var4 = this.y;
            var10001 = var3;
            if (var2) {
               break;
            }

            this.y[var3] = var3++;
            if (!var2) {
               continue;
            }

            var3 = 0;
         } else {
            var3 = 0;
         }

         if (var3 >= var1.length) {
            return;
         }

         var4 = var1;
         var10001 = var3;
         break;
      }

      while (true) {
         var10000 = var4[var10001];
         if (!var2) {
            if (var10000 > 0) {
               this.O.add(new com.larpclient.loader.features.q3.rg.m(var1[var3], "stock:" + var3));
            }
         }

         if (var2 || ++var3 >= var1.length) {
            return;
         }

         var4 = var1;
         var10001 = var3;
      }
   }

   private com.larpclient.loader.features.q3.rg.m s(String var1) {
      boolean var10000 = iq.Mk;
      Iterator var3 = this.O.iterator();
      boolean var2 = var10000;

      while (var3.hasNext()) {
         com.larpclient.loader.features.q3.rg.m var4 = (com.larpclient.loader.features.q3.rg.m)var3.next();
         if (var1.equals(var4.O)) {
            return var4;
         }

         if (var2) {
            break;
         }
      }

      return null;
   }

   private static boolean n(String var0) {
      boolean var1 = iq.Mk;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.startsWith(a);
      return var1 ? var2 : var2;
   }

   public int X(String var1, int var2) {
      boolean var10000 = iq.Mk;
      com.larpclient.loader.features.q3.rg.m var4 = this.s(var1);
      boolean var3 = var10000;
      com.larpclient.loader.features.q3.rg.m var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return var2;
         }

         var5 = var4;
      }

      return var5.d;
   }

   public boolean G() {
      int var10000 = (iq.Mk ? 1 : 0);
      Iterator var2 = this.O.iterator();
      boolean var1 = (var10000 != 0);

      while (true) {
         if (var2.hasNext()) {
            label39: {
               com.larpclient.loader.features.q3.rg.m var3 = (com.larpclient.loader.features.q3.rg.m)var2.next();
               com.larpclient.loader.features.q3.rg.m var4 = var3;
               if (!var1) {
                  var10000 = var3.Z;
                  if (var1) {
                     break;
                  }

                  if (var3.Z == var3.d) {
                     break label39;
                  }

                  var4 = var3;
               }

               boolean var6 = n(var4.O);
               if (var1) {
                  return var6;
               }

               if (!var6) {
                  return true;
               }
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return (var10000 != 0);
   }

   public boolean J() {
      int var2 = 0;
      boolean var1 = iq.Mk;

      rg var10000;
      while (true) {
         if (var2 < this.y.length) {
            var10000 = this;
            if (var1) {
               break;
            }

            int var3 = this.y[var2];
            if (var1) {
               return (var3 != 0);
            }

            if (var3 != var2) {
               return true;
            }

            var2++;
            if (!var1) {
               continue;
            }
         }

         var10000 = this;
         break;
      }

      return var10000.O.stream().anyMatch(var0 -> {
         boolean var1x = iq.Mk;
         int var10000x = var0.Z;
         if (!var1x) {
            var10000x = var0.Z != var0.d ? 1 : 0;
         }

         return (var10000x != 0);
      });
   }

   public int F() {
      int var2 = 0;
      boolean var1 = iq.Mk;
      Iterator var3 = this.O.iterator();

      int var10000;
      while (true) {
         if (var3.hasNext()) {
            com.larpclient.loader.features.q3.rg.m var4 = (com.larpclient.loader.features.q3.rg.m)var3.next();
            var10000 = var4.d;
            if (var1) {
               break;
            }

            if (var4.d == 2) {
               var2++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public int u() {
      int var2 = 0;
      boolean var1 = iq.Mk;
      Iterator var3 = this.O.iterator();

      int var5;
      while (true) {
         if (var3.hasNext()) {
            label39: {
               com.larpclient.loader.features.q3.rg.m var4 = (com.larpclient.loader.features.q3.rg.m)var3.next();
               com.larpclient.loader.features.q3.rg.m var10000 = var4;
               if (!var1) {
                  var5 = var4.d;
                  if (var1) {
                     break;
                  }

                  if (var4.d != 2) {
                     break label39;
                  }

                  var10000 = var4;
               }

               if (!var1) {
                  if (var10000.O == null) {
                     break label39;
                  }

                  var10000 = var4;
               }

               if (!n(var10000.O)) {
                  var2++;
               }
            }

            if (!var1) {
               continue;
            }
         }

         var5 = var2;
         break;
      }

      return var5;
   }

   public void q(Map<String, Integer> var1, Set<String> var2, int var3, int var4, boolean var5) {
      this.Q(var1, var2, () -> var3, var4, var5);
   }

   public boolean C() {
      boolean var1 = iq.Mk;
      List var10000 = this.O;
      if (!var1) {
         if (this.O.isEmpty()) {
            return false;
         }

         var10000 = this.O;
      }

      boolean var2 = var10000.stream().allMatch(var0 -> n(var0.O));
      return var1 ? var2 : var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void v(Map<String, Integer> var1) {
      java.util.List var12 = null;
      com.larpclient.loader.features.q3.rg.m var18 = null;
      TreeSet var19 = null;
      List var21 = null;
      List var25 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      List var3 = this.O.stream().filter(var0 -> {
         boolean var1x = iq.Mk;
         com.larpclient.loader.features.q3.rg.m var10000x = var0;
         if (!var1x) {
            if (var0.Z != 1) {
               return false;
            }

            var10000x = var0;
         }

         if (!var1x) {
            if (!var10000x.F) {
               return false;
            }

            var10000x = var0;
         }

         if (!var1x) {
            if (var10000x.O == null) {
               return false;
            }

            var10000x = var0;
         }

         boolean var2x = n(var10000x.O);
         return var1x ? var2x : !var2x;
      }).sorted(Comparator.comparingInt(var0 -> {
         boolean var1x = iq.Mk;
         int var10000x = var0.d;
         if (!var1x) {
            var10000x = var0.d == 1 ? 0 : 1;
         }

         return var10000x;
      })).toList();
      boolean var2 = (var10000 != 0);
      List var17 = var3;
      if (!var2) {
         if (var3.isEmpty()) {
            return;
         }

         var17 = this.O.stream().filter(var0 -> {
            boolean var1x = iq.Mk;
            com.larpclient.loader.features.q3.rg.m var10000x = var0;
            if (!var1x) {
               if (var0.Z != 1) {
                  return false;
               }

               var10000x = var0;
            }

            boolean var2x = n(var10000x.O);
            return var1x ? var2x : var2x;
         }).toList();
      }

      List var4 = var17;
      TreeSet var5 = new TreeSet();
      Iterator var6 = var3.iterator();

      label143: {
         label142: {
            while (true) {
               if (var6.hasNext()) {
                  var18 = (com.larpclient.loader.features.q3.rg.m)var6.next();
                  if (var2) {
                     break;
                  }

                  com.larpclient.loader.features.q3.rg.m var7 = var18;
                  var5.add(var7.D);
                  if (!var2) {
                     continue;
                  }

                  var6 = var4.iterator();
               } else {
                  var6 = var4.iterator();
               }

               if (!var6.hasNext()) {
                  break label142;
               }

               var18 = (com.larpclient.loader.features.q3.rg.m)var6.next();
               break;
            }

            while (true) {
               com.larpclient.loader.features.q3.rg.m var13 = var18;
               var19 = var5;
               if (var2) {
                  break label143;
               }

               var5.add(Integer.parseInt(var13.O.substring(6)));
               if (var2 || !var6.hasNext()) {
                  break;
               }

               var18 = (com.larpclient.loader.features.q3.rg.m)var6.next();
            }
         }

         var19 = var5;
      }

      List var14;
      label151: {
         var12 = var19.stream().filter(var1x -> {
            boolean var2x = iq.Mk;
            int var10000x = var1.getOrDefault("stock:" + var1x, -1);
            if (!var2x) {
               var10000x = var10000x < 1 ? 1 : 0;
            }

            return (var10000x != 0);
         }).toList();
         var14 = var5.stream().filter(var1x -> {
            boolean var2x = iq.Mk;
            int var10000x = var1.getOrDefault("stock:" + var1x, -1);
            if (!var2x) {
               var10000x = var10000x == 1 ? 1 : 0;
            }

            return (var10000x != 0);
         }).toList();
         var10000 = var12.size();
         List var10001 = var3;
         if (!var2) {
            if (var10000 != var3.size()) {
               return;
            }

            var21 = var14;
            if (var2) {
               break label151;
            }

            var10000 = var14.size();
            var10001 = var4;
         }

         if (var10000 != var10001.size()) {
            return;
         }

         var21 = this.O.stream().filter(var0 -> {
            boolean var1x;
            com.larpclient.loader.features.q3.rg.m var2x;
            label34: {
               var1x = iq.Mk;
               int var10000x = var0.Z;
               if (!var1x) {
                  if (var0.Z != 2) {
                     return false;
                  }

                  var2x = var0;
                  if (var1x) {
                     break label34;
                  }

                  var10000x = var0.d;
               }

               if (var10000x != 1) {
                  return false;
               }

               var2x = var0;
            }

            boolean var3x = n(var2x.O);
            return var1x ? var3x : var3x;
         }).findFirst().orElse(null);
      }

      label105: {
         com.larpclient.loader.features.q3.rg.m var8 = (com.larpclient.loader.features.q3.rg.m)var21;
         com.larpclient.loader.features.q3.rg.m var22 = var8;
         if (!var2) {
            if (var8 == null) {
               var10000 = -1;
               break label105;
            }

            var22 = var8;
         }

         var10000 = Integer.parseInt(var22.O.substring(6));
      }

      int var9 = var10000;
      Iterator var10 = var3.iterator();

      while (true) {
         if (var10.hasNext()) {
            com.larpclient.loader.features.q3.rg.m var11 = (com.larpclient.loader.features.q3.rg.m)var10.next();
            var10000 = var11.d;
            if (var2) {
               break;
            }

            label93: {
               if (!var2) {
                  if (var11.d != 2) {
                     break label93;
                  }

                  var10000 = var9;
               }

               if (var10000 >= 0) {
                  this.T(var11.D, var9);
               }
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      int var15 = var10000;

      while (true) {
         if (var15 < var4.size()) {
            var25 = var4;
            if (var2) {
               break;
            }

            ((com.larpclient.loader.features.q3.rg.m)var4.get(var15)).O = "stock:" + var14.get(var15);
            var15++;
            if (!var2) {
               continue;
            }

            var15 = 0;
         } else {
            var15 = 0;
         }

         if (var15 >= var3.size()) {
            return;
         }

         var25 = var3.get(var15);
         break;
      }

      while (true) {
         com.larpclient.loader.features.q3.rg.m var16 = (com.larpclient.loader.features.q3.rg.m)var25;
         var16.D = (Integer)var12.get(var15);
         if (!var2) {
            var16.F = false;
            if (var16.d == 2 && var9 >= 0) {
               this.T(var16.D, var9);
            }

            var15++;
         }

         if (var2 || var15 >= var3.size()) {
            return;
         }

         var25 = var3.get(var15);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Irreducible bytecode has more than 5 nodes in sequence and was not entirely decomposed
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void Q(Map<String, Integer> var1, Set<String> var2, IntSupplier var3, int var4, boolean var5) {


      int var48 = 0;
      boolean var34 = false;
      com.larpclient.loader.features.q3.rg.m var38 = null;
      String var41 = null;
      int var46 = 0;
      rg var51 = null;
      boolean var6;
      label442: {
         Iterator var7;
         com.larpclient.loader.features.q3.rg.m var8;
         com.larpclient.loader.features.q3.rg.m var31;
         label445: {
            var6 = iq.Mk;
            if (var5 != false) {
               var7 = this.O.iterator();

               label437:
               while (true) {
                  label435:
                  while (true) {
                     if (!var7.hasNext()) {
                        var7 = this.O.iterator();
                        break label437;
                     }

                     var8 = (com.larpclient.loader.features.q3.rg.m)var7.next();
                     if (var6) {
                        if (!var7.hasNext()) {
                           break label442;
                        }

                        var8 = (com.larpclient.loader.features.q3.rg.m)var7.next();
                        var31 = var8;
                        break label445;
                     }

                     var31 = var8;
                     if (!var6) {
                        if (var8.O == null) {
                           break;
                        }

                        var31 = var8;
                     }

                     if (!var6) {
                        if (n(var31.O)) {
                           break;
                        }

                        var31 = var8;
                     }

                     if (!var6) {
                        if (var31.D < 0) {
                           break;
                        }

                        var31 = var8;
                     }

                     if (!var6) {
                        if (!var31.F) {
                           break;
                        }

                        var8.F = false;
                        var31 = var8;
                     }

                     String var9 = "stock:" + var31.D;
                     Object var30 = this;
                     if (!var6) {
                        if (this.s(var9) != null) {
                           continue;
                        }

                        var30 = var1.getOrDefault(var9, -1);
                     }

                     if ((Integer)var30 == var8.Z) {
                        Iterator var10 = this.O.iterator();

                        while (true) {
                           if (!var10.hasNext()) {
                              break label435;
                           }

                           com.larpclient.loader.features.q3.rg.m var11 = (com.larpclient.loader.features.q3.rg.m)var10.next();
                           var31 = var11;
                           if (var6) {
                              break label445;
                           }

                           label449: {
                              if (!var6) {
                                 if (!n(var11.O)) {
                                    break label449;
                                 }

                                 var31 = var11;
                              }

                              int var32 = var31.Z;
                              if (!var6) {
                                 if (var31.Z != var8.Z) {
                                    break label449;
                                 }

                                 var32 = var1.getOrDefault(var11.O, -1);
                              }

                              if (!var6) {
                                 if (var32 >= 1) {
                                    break label449;
                                 }

                                 var32 = Integer.parseInt(var11.O.substring(6));
                              }

                              int var12 = var32;
                              this.T(var8.D, var12);
                              var11.O = var9;
                              var8.D = var12;
                              if (!var6) {
                                 break label435;
                              }
                           }

                           if (var6) {
                              break label435;
                           }
                        }
                     }
                  }

                  if (var6) {
                     var7 = this.O.iterator();
                     if (!var7.hasNext()) {
                        break label442;
                     }

                     var8 = (com.larpclient.loader.features.q3.rg.m)var7.next();
                     var31 = var8;
                     break label445;
                  }
               }
            } else {
               var7 = this.O.iterator();
            }

            if (!var7.hasNext()) {
               break label442;
            }

            var8 = (com.larpclient.loader.features.q3.rg.m)var7.next();
            var31 = var8;
         }

         while (true) {
            label452: {
               if (!var6) {
                  if (var31.O == null) {
                     break label452;
                  }

                  var31 = var8;
               }

               label355: {
                  Object var33 = var31.O;
                  if (!var6) {
                     if (n(var31.O)) {
                        var34 = var5;
                        if (var6) {
                           break label355;
                        }

                        if (var5 == false) {
                           break label452;
                        }
                     }

                     var33 = var1.getOrDefault(var8.O, -1);
                  }

                  var34 = (Integer)var33;
               }

               label453: {
                  if (!var6) {
                     if ((var34 ? 1 : 0) == var8.Z) {
                        break label452;
                     }

                     var31 = var8;
                     if (var6) {
                        break label453;
                     }

                     var8.S = n(var8.O);
                     var34 = var8.S;
                  }

                  if (var34 != false) {
                     var8.D = Integer.parseInt(var8.O.substring(6));
                     var8.F = false;
                  }

                  var31 = var8;
               }

               var31.O = null;
            }

            if (var6 || !var7.hasNext()) {
               break;
            }

            var8 = (com.larpclient.loader.features.q3.rg.m)var7.next();
            var31 = var8;
         }
      }

      ArrayList var17 = new ArrayList(var1.keySet());
      var17.sort(Comparator.<String, Integer>comparing(var0 -> {
         boolean var1x = iq.Mk;
         byte var10000x = ((byte)(n(var0) ? 1 : 0) ? 1 : 0);
         if (!var1x) {
            var10000x = (byte)(var10000x != 0 ? 1 : 0);
         }

         return Integer.valueOf(var10000x);
      }).thenComparing(var0 -> (String)var0));
      Iterator var18 = var17.iterator();

      label330:
      while (true) {
         int var36 = (var18.hasNext() ? 1 : 0);

         com.larpclient.loader.features.q3.rg.m var21;
         label327:
         while (true) {
            if (var36 == 0) {
               return;
            }

            String var19 = (String)var18.next();
            Object var37 = var1.get(var19);

            int var24;
            label324:
            while (true) {
               label277:
               while (true) {
                  var36 = (Integer)var37;
                  if (var6) {
                     continue label327;
                  }

                  int var20 = var36;
                  if (var20 < 1 || this.s(var19) != null) {
                     continue label330;
                  }

                  var21 = null;
                  Iterator var22 = this.O.iterator();

                  label237: {
                     while (var22.hasNext()) {
                        var38 = (com.larpclient.loader.features.q3.rg.m)var22.next();
                        if (var6) {
                           break label237;
                        }

                        label460: {
                           com.larpclient.loader.features.q3.rg.m var13 = var38;
                           com.larpclient.loader.features.q3.rg.m var39 = var13;
                           if (!var6) {
                              if (var13.O != null) {
                                 break label460;
                              }

                              var39 = var13;
                           }

                           label227: {
                              label461: {
                                 int var40 = (var39.Z ? 1 : 0);
                                 if (!var6) {
                                    if (var39.Z != var20) {
                                       break label460;
                                    }

                                    var41 = var19;
                                    if (var6) {
                                       break label461;
                                    }

                                    var40 = (n(var19) ? 1 : 0);
                                 }

                                 if (var40 == 0) {
                                    break label227;
                                 }

                                 var41 = var19;
                              }

                              if (var41.equals("stock:" + var13.D)) {
                                 var21 = var13;
                                 if (!var6) {
                                    break;
                                 }
                              }
                           }

                           var39 = var21;
                           label214:
                           if (!var6) {
                              if (var21 != null) {
                                 var39 = var21;
                                 if (!var6) {
                                    if (!var21.S) {
                                       break label460;
                                    }

                                    var39 = var13;
                                 }

                                 if (var6) {
                                    break label214;
                                 }

                                 if (var39.S) {
                                    break label460;
                                 }
                              }

                              var39 = var13;
                           }

                           var21 = var39;
                        }

                        if (var6) {
                           break;
                        }
                     }

                     var38 = var21;
                  }

                  if (var6) {
                     break;
                  }

                  label274:
                  if (var38 == null) {
                     byte var43 = (byte)(var5 ? 1 : 0);
                     if (!var6) {
                        if (var5 != false) {
                           break label274;
                        }

                        var43 = (byte)(n(var19) ? 1 : 0);
                     }

                     label268:
                     if (var43 == 0) {
                        ArrayList var23 = new ArrayList();
                        Iterator var25 = this.O.iterator();

                        while (var25.hasNext()) {
                           var37 = var25.next();
                           if (var6) {
                              continue label277;
                           }

                           label466: {
                              com.larpclient.loader.features.q3.rg.m var14 = (com.larpclient.loader.features.q3.rg.m)var37;
                              com.larpclient.loader.features.q3.rg.m var44 = var14;
                              if (!var6) {
                                 if (!n(var14.O)) {
                                    break label466;
                                 }

                                 var44 = var14;
                              }

                              if (!var6 && var44.Z == var20) {
                                 var23.add(var14);
                              }
                           }

                           if (var6) {
                              break;
                           }
                        }

                        Object var45 = var23;
                        if (!var6) {
                           if (var23.isEmpty()) {
                              break label268;
                           }

                           var45 = var23.get(Math.floorMod(var4, var23.size()));
                        }

                        var21 = (com.larpclient.loader.features.q3.rg.m)var45;
                        var21.S = true;
                        var21.F = true;
                        var21.D = Integer.parseInt(var21.O.substring(6));
                     }
                  }

                  var38 = var21;
                  break;
               }

               if (!var6) {
                  if (var38 == null) {
                     continue label330;
                  }

                  var38 = var21;
               }

               label288: {
                  label467: {
                     var46 = (var38.S ? 1 : 0);
                     if (!var6) {
                        if (var38.S == false) {
                           break label467;
                        }

                        var46 = (var2.contains(var19) ? 1 : 0);
                     }

                     if (var6) {
                        break label288;
                     }

                     if (var46 != 0) {
                        var46 = 1;
                        break label288;
                     }
                  }

                  var46 = 0;
               }

               label294: {
                  var24 = var46;
                  com.larpclient.loader.features.q3.rg.m var47 = var21;
                  if (!var6) {
                     var21.O = var19;
                     var21.S = false;
                     if (var24 != 0) {
                        var48 = var3.getAsInt();
                        break label294;
                     }

                     var47 = var21;
                  }

                  var48 = var47.d;
               }

               int var26 = var48;
               var36 = var24;
               if (var6) {
                  break label327;
               }

               if (var24 == 0) {
                  break;
               }

               var36 = var21.d;
               if (var6) {
                  break label327;
               }

               if (var21.d == var26) {
                  break;
               }

               ArrayList var27 = new ArrayList();

               for (com.larpclient.loader.features.q3.rg.m var16 : this.O) {
                  label469: {
                     com.larpclient.loader.features.q3.rg.m var50 = var16;
                     if (!var6) {
                        var37 = var16.O;
                        if (var6) {
                           continue label324;
                        }

                        if (!n(var16.O)) {
                           break label469;
                        }

                        var50 = var16;
                     }

                     if (!var6 && var50.d == var26) {
                        var27.add(var16);
                     }
                  }

                  if (var6) {
                     break;
                  }
               }

               var36 = (var27.isEmpty() ? 1 : 0);
               if (var6) {
                  break label327;
               }

               if (var36 == 0) {
                  com.larpclient.loader.features.q3.rg.m var28 = (com.larpclient.loader.features.q3.rg.m)var27.get(Math.floorMod(var4, var27.size()));
                  this.T(var21.D, Integer.parseInt(var28.O.substring(6)));
                  int var29 = var21.d;
                  var21.d = var28.d;
                  var28.d = var29;
               }
               break;
            }

            var36 = var24;
            break;
         }

         label186: {
            label471: {
               if (!var6) {
                  if (var36 == 0) {
                     break label186;
                  }

                  var51 = this;
                  if (var6) {
                     break label471;
                  }

                  var36 = this.B.size();
               }

               if (var36 >= 200) {
                  this.B.removeFirst();
               }

               var51 = this;
            }

            var51.B.addLast(new s(var21.Z, var21.d));
         }

         if (var6) {
            return;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   public static class m { public m(Object... args) {} 
    public static int O = 0;

    public static int D = 0;

    public static int Z = 0;

    public static int d = 0;

    public static boolean S = false;
}

   public static class s { public s(Object... args) {} 
    public static <T> T actual(Object... args) { return null; }

    public static <T> T display(Object... args) { return null; }
}
}
