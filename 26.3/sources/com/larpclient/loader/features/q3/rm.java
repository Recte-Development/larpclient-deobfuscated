package com.larpclient.loader.features.q3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

final class rm {
   final List<rm.q> b = new ArrayList<>();
   private Map<rm.j, com.larpclient.loader.features.q3.rm.z> m = Map.of();
   private final Map<rm.j, Integer> l = new LinkedHashMap<>();
   private final Map<rm.j, Integer> S = new HashMap<>();
   private int A;
   private final Map<rm.j, Integer> h = new HashMap<>();
   private static  String[] a;
   private static  String[] c;

   void G(rm.j var1, int var2) {
      this.h.put(var1, var2);
   }

   void V(String var1, int var2, int var3, rm.j var4, Map<rm.j, com.larpclient.loader.features.q3.rm.z> var5) {
      this.v(var5);
      this.b.add(new rm.q(var1, var2, var3, var4));
      this.l.clear();
      this.S.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Irreducible bytecode has more than 5 nodes in sequence and was not entirely decomposed
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void v(Map<rm.j, com.larpclient.loader.features.q3.rm.z> var1) {

      int var25 = 0;
      boolean var2 = iq.Mk;
      rm var10000 = this;
      if (!var2) {
         if (this.m.equals(var1)) {
            return;
         }

         this.A++;
         var10000 = this;
      }

      var10000.l.keySet().removeIf(var2x -> {
         boolean var3x = iq.Mk;
         int var10000x = this.A;
         if (!var3x) {
            if (this.A - this.S.getOrDefault(var2x, 0) <= 4) {
               int var4x = (var1.containsKey(var2x) ? 1 : 0);
               if (var3x != false) {
                  return (var4x != 0);
               }

               if (var4x != 0) {
                  var4x = ((com.larpclient.loader.features.q3.rm.z)var1.get(var2x)).count;
                  if (var3x != false) {
                     return (var4x != 0);
                  }

                  if (var4x != 0) {
                     return false;
                  }
               }
            }

            var10000x = 1;
         }

         return (var10000x != 0);
      });
      LinkedHashSet var3 = new LinkedHashSet();
      Iterator var4 = var1.entrySet().iterator();

      label334: {
         rm.q var15;
         label333:
         while (true) {
            if (var4.hasNext()) {
               Entry var5 = (Entry)var4.next();
               com.larpclient.loader.features.q3.rm.z var6 = this.m.get(var5.getKey());
               if (var2) {
                  var15 = (rm.q)var5;
                  if (var2) {
                     return;
                  }
                  break;
               }

               com.larpclient.loader.features.q3.rm.z var7;
               int var32;
               label170: {
                  var7 = (com.larpclient.loader.features.q3.rm.z)var5.getValue();
                  com.larpclient.loader.features.q3.rm.z var10001 = var6;
                  if (!var2) {
                     if (var6 == null) {
                        var32 = 0;
                        break label170;
                     }

                     var10001 = var6;
                  }

                  var32 = !var2 ? (var10001.map == var7.map ? var6.count : 0) : var10001.count;
               }

               int var8;
               label164: {
                  var8 = var7.count - var32;
                  com.larpclient.loader.features.q3.rm.z var24 = var6;
                  if (!var2) {
                     if (var6 == null) {
                        var25 = var8;
                        break label164;
                     }

                     var24 = var6;
                  }

                  var25 = var24.map;
                  if (!var2) {
                     if (var24.map != var7.map) {
                        this.l.remove(var5.getKey());
                     }

                     var25 = var8;
                  }
               }

               label157:
               if (var25 > 0 && !var2) {
                  if (var6 == null) {
                     if (var2) {
                        break label157;
                     }

                     if (((rm.j)var5.getKey()).kind.equals("stock")) {
                        break label157;
                     }
                  }

                  var3.add((rm.j)var5.getKey());
                  this.l.merge((rm.j)var5.getKey(), var8, Integer::sum);
                  this.S.put((rm.j)var5.getKey(), this.A);
               }

               if (!var2) {
                  continue;
               }

               var4 = this.m.entrySet().iterator();
            } else {
               var4 = this.m.entrySet().iterator();
            }

            label331:
            while (var4.hasNext()) {
               Entry var16 = (Entry)var4.next();
               rm.j var17 = (rm.j)var16.getKey();
               Object var26 = var16.getValue();
               if (var2) {
                  var15 = (rm.q)var26;
                  if (var2) {
                     return;
                  }
                  break label333;
               }

               com.larpclient.loader.features.q3.rm.z var19 = (com.larpclient.loader.features.q3.rm.z)var26;
               com.larpclient.loader.features.q3.rm.z var21 = (com.larpclient.loader.features.q3.rm.z)var1.get(var17);
               int var27;
               if (!var2) {
                  if (var21 == null) {
                     var27 = (var17.kind.equals("inventory") ? 1 : 0);
                     if (!var2) {
                        if (var27 == 0) {
                           var27 = (var17.kind.equals("cursor") ? 1 : 0);
                           if (!var2) {
                              if (var27 == 0) {
                                 continue;
                              }

                              var27 = var19.count;
                           }
                        } else {
                           var27 = var19.count;
                        }
                     }
                  } else {
                     var27 = var19.count;
                  }
               } else {
                  var27 = var21.count;
               }

               int var9 = var27
                  - (
                     !var2
                        ? (var21 != null ? (!var2 ? (var19.map == var21.map ? var21.count : 0) : var19.count) : 0)
                        : (!var2 ? (var21.map == var21.map ? var21.count : 0) : var21.count)
                  );
               var27 = var9;
               if (!var2) {
                  if (var9 > 0) {
                     this.l.computeIfPresent(var17, (var2x, var3x) -> {
                        boolean var4x = iq.Mk;
                        int var10000x = var3x;
                        com.larpclient.loader.features.q3.rm.z var10001x = var21;
                        if (!var4x) {
                           if (var21 == null) {
                              return Math.min(var10000x, 0);
                           }

                           var10001x = var19;
                        }

                        if (var4x) {
                           return Math.min(var10000x, var10001x.count);
                        } else {
                           return var10001x.map == var21.map ? Math.min(var10000x, var21.count) : Math.min(var10000x, 0);
                        }
                     });
                  }

                  var27 = var9;
               }

               if (var27 > 0) {
                  Integer var10 = this.h.remove(var17);
                  List var11 = this.b.stream().filter(var2x -> {
                     boolean var3x = iq.Mk;
                     int var10000x = (var17.equals(var2x.G) ? 1 : 0);
                     if (!var3x) {
                        if (var10000x == 0) {
                           return false;
                        }

                        var10000x = var2x.X;
                     }

                     return (boolean)(((var3x ? (var10000x != 0) : var10000x == var19.map) ? 1 : 0) != 0);
                  }).toList();
                  ArrayList var23;
                  if (!var2) {
                     if (var10 != null) {
                        var27 = var10;
                        if (!var2) {
                           if (var27 == var19.map) {
                              var9 -= Math.min(var9, Math.max(0, var19.count - var11.size()));
                           }
                        } else {
                           var9 = var27;
                        }

                        var23 = new ArrayList(var11);
                        if (var10 != null) {
                           var23.sort(Comparator.comparingInt(var1x -> {
                              boolean var2x = iq.Mk;
                              int var10000x = var1x.t;
                              if (!var2x) {
                                 var10000x = var1x.t == var10 ? 0 : 1;
                              }

                              return var10000x;
                           }));
                        }

                        Iterator var13 = var23.iterator();
                     } else {
                        var23 = new ArrayList(var11);
                        if (var10 != null) {
                           var23.sort(Comparator.comparingInt(var1x -> {
                              boolean var2x = iq.Mk;
                              int var10000x = var1x.t;
                              if (!var2x) {
                                 var10000x = var1x.t == var10 ? 0 : 1;
                              }

                              return var10000x;
                           }));
                        }

                        Iterator var34 = var23.iterator();
                     }
                  } else {
                     var27 = var10;
                     if (!var2) {
                        if (var27 == var19.map) {
                           var9 -= Math.min(var9, Math.max(0, var19.count - var11.size()));
                        }
                     } else {
                        var9 = var27;
                     }

                     var23 = new ArrayList(var11);
                     if (var10 != null) {
                        var23.sort(Comparator.comparingInt(var1x -> {
                           boolean var2x = iq.Mk;
                           int var10000x = var1x.t;
                           if (!var2x) {
                              var10000x = var1x.t == var10 ? 0 : 1;
                           }

                           return var10000x;
                        }));
                     }
                  }

                  for (rm.q var14 : var23) {
                     if (var2) {
                        continue label331;
                     }

                     if (!var2) {
                        if (var9 <= 0) {
                           break;
                        }

                        var14.G = null;
                        var9--;
                     }

                     if (var2) {
                        break;
                     }
                  }
               }

               if (var2) {
                  var3.addAll(this.l.keySet());
                  var4 = this.b.iterator();
                  if (!var4.hasNext()) {
                     break label334;
                  }

                  var15 = (rm.q)var4.next();
                  if (var2) {
                     return;
                  }
                  break label333;
               }
            }

            var3.addAll(this.l.keySet());
            var4 = this.b.iterator();
            if (!var4.hasNext()) {
               break label334;
            }

            var15 = (rm.q)var4.next();
            if (var2) {
               return;
            }
            break;
         }

         label297:
         while (true) {
            label295:
            while (var15.G == null) {
               Iterator var18 = var3.iterator();

               while (var18.hasNext()) {
                  if (var2) {
                     if (!var18.hasNext()) {
                        break label297;
                     }

                     var15 = (rm.q)var4.next();
                     if (var2) {
                        return;
                     }
                     continue label295;
                  }

                  label354: {
                     rm.j var20 = (rm.j)var18.next();
                     Map var31 = this.l;
                     rm.j var33 = var20;
                     if (!var2) {
                        if (this.l.getOrDefault(var20, 0) <= 0) {
                           break label354;
                        }

                        var31 = var1;
                        var33 = var20;
                     }

                     if (!var2) {
                        if (((com.larpclient.loader.features.q3.rm.z)var31.get(var33)).map != var15.X) {
                           break label354;
                        }

                        var15.G = var20;
                        var31 = this.l;
                        var33 = var20;
                     }

                     var31.merge(var33, -1, Integer::sum);
                     if (!var2) {
                        if (var2 || !var4.hasNext()) {
                           break label297;
                        }

                        var15 = (rm.q)var4.next();
                        if (var2) {
                           return;
                        }
                        continue label295;
                     }
                  }

                  if (var2) {
                     if (var2 || !var4.hasNext()) {
                        break label297;
                     }

                     var15 = (rm.q)var4.next();
                     if (var2) {
                        return;
                     }
                     continue label295;
                  }
               }

               if (var2 || !var4.hasNext()) {
                  break label297;
               }

               var15 = (rm.q)var4.next();
               if (var2) {
                  return;
               }
            }

            if (!var4.hasNext()) {
               break;
            }

            var15 = (rm.q)var4.next();
            if (var2) {
               return;
            }
         }
      }

      this.m = new LinkedHashMap<>(var1);
   }

   int e(String var1, int var2) {
      int var4 = 0;
      boolean var3 = iq.Mk;
      Iterator var5 = this.b.iterator();

      int var7;
      while (true) {
         if (var5.hasNext()) {
            label47: {
               rm.q var6 = (rm.q)var5.next();
               rm.q var10000 = var6;
               if (!var3) {
                  var7 = (var6.O.equals(var1) ? 1 : 0);
                  if (var3) {
                     break;
                  }

                  if (var7 == 0) {
                     break label47;
                  }

                  var10000 = var6;
               }

               if (!var3) {
                  if (var10000.P()) {
                     break label47;
                  }

                  var10000 = var6;
               }

               if (!var3) {
                  if (var10000.X == var2) {
                     var4++;
                  }

                  var10000 = var6;
               }

               if (var10000.t == var2) {
                  var4--;
               }
            }

            if (!var3) {
               continue;
            }
         }

         var7 = var4;
         break;
      }

      return var7;
   }

   rm.q e(rm.j var1, int var2) {
      rm.q var7 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      Iterator var4 = this.b.iterator();
      boolean var3 = (var10000 != 0);

      while (var4.hasNext()) {
         label46: {
            rm.q var5;
            label47: {
               var5 = (rm.q)var4.next();
               var10000 = (var1.equals(var5.G) ? 1 : 0);
               if (!var3) {
                  if (var10000 == 0) {
                     break label46;
                  }

                  var7 = var5;
                  if (var3) {
                     break label47;
                  }

                  var10000 = var5.X;
               }

               if (var10000 != var2) {
                  break label46;
               }

               var7 = var5;
            }

            if (var3) {
               return var7;
            }

            if (!var7.P()) {
               return var5;
            }
         }

         if (var3) {
            break;
         }
      }

      return null;
   }

   void D() {
      this.b.removeIf(rm.q::P);
   }

   void D(rm.j var1) {
      this.b.removeIf(var1x -> {
         boolean var2 = iq.Mk;
         boolean var10000 = var1x.P();
         if (!var2) {
            if (!var10000) {
               return false;
            }

            var10000 = var1.equals(var1x.G);
         }

         return var2 ? var10000 : var10000;
      });
   }

   void m() {
      this.b.clear();
      this.m = Map.of();
      this.l.clear();
      this.S.clear();
      this.A = 0;
      this.h.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record j(String kind, String key, int slot) {
   }

   static final class q {
      final String O;
      final int X;
      final int t;
      rm.j G;
      private static  String a;

      q(String var1, int var2, int var3, rm.j var4) {
         this.O = var1;
         this.X = var2;
         this.t = var3;
         this.G = var4;
      }

      boolean P() {
         boolean var1 = iq.Mk;
         rm.q var10000 = this;
         if (!var1) {
            if (this.G == null) {
               return false;
            }

            var10000 = this;
         }

         rm.j var2 = var10000.G;
         if (!var1) {
            if (!var10000.G.kind.equals(a)) {
               return false;
            }

            var2 = this.G;
         }

         boolean var3 = var2.key.equals(this.O);
         return var1 ? var3 : var3;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   public static class z { public z(Object... args) {} 
    public static int count = 0;

    public static int map = 0;
}
}
