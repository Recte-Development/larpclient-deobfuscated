package com.larpclient;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class rx {
   private static  String[] a;
   private static  String[] b;

   public static Map<rx.z, Integer> p(Map<rx.z, Integer> var0, rx.z var1, int var2) {
      int var10000 = q5.n;
      HashMap var4 = new HashMap(var0);
      int var5 = var4.getOrDefault(var1, 0) + var2;
      int var3 = var10000;
      var10000 = var5;
      if (var3 == 0) {
         if (var5 < 0) {
            return Map.of();
         }

         var10000 = var5;
      }

      if (var10000 == 0) {
         var4.remove(var1);
         if (var3 == 0) {
            return Map.copyOf(var4);
         }
      }

      var4.put(var1, var5);
      return Map.copyOf(var4);
   }

   public static boolean X(int var0, int var1, Map<rx.z, Integer> var2, Map<rx.z, Integer> var3, Map<rx.z, Integer> var4) {
      int var5;
      Map var6;
      label34: {
         var5 = q5.n;
         int var10000 = var0;
         if (var5 == 0) {
            if (var0 == var1) {
               return false;
            }

            var6 = var2;
            if (var5 != 0) {
               break label34;
            }

            var10000 = (var2.isEmpty() ? 1 : 0);
         }

         if (var10000 == 0) {
            return false;
         }

         var6 = var3;
      }

      boolean var7 = var6.equals(var4);
      return var5 != 0 ? var7 : var7;
   }

   public static rx.p C(boolean var0, int var1, boolean var2, Map<rx.z, Integer> var3, Map<rx.z, Integer> var4) {
      int var5 = q5.n;
      int var10000 = (var0 ? 1 : 0);
      if (var5 == 0) {
         if (var0 == false) {
            return rx.p.S;
         }

         var10000 = (var3.equals(var4) ? 1 : 0);
      }

      if (var5 == 0) {
         if (var10000 == 0) {
            return rx.p.S;
         }

         var10000 = var1;
      }

      if (var5 == 0) {
         if (var10000 >= 100) {
            return rx.p.S;
         }

         var10000 = (var2 ? 1 : 0);
      }

      if (var5 == 0) {
         if (var10000 == 0) {
            return rx.p.h;
         }

         var10000 = var1;
      }

      return var10000 >= 5 ? rx.p.k : rx.p.h;
   }

   public static boolean N(boolean var0, boolean var1, boolean var2, int var3, int var4) {
      int var5 = q5.n;
      int var10000 = (var2 ? 1 : 0);
      if (var5 == 0) {
         if (var2 == false) {
            return false;
         }

         var10000 = var4;
      }

      if (var5 == 0) {
         if (var10000 <= 0) {
            return false;
         }

         var10000 = (var0 ? 1 : 0);
      }

      if (var5 != 0) {
         return (var10000 != 0);
      }

      if (var10000 != 0) {
         return true;
      }

      var10000 = (var1 ? 1 : 0);
      if (var5 == 0) {
         if (var1 == false) {
            return false;
         }

         var10000 = var3;
      }

      return (boolean)(var5 != 0 ? (var10000 != 0) : var10000 < var4);
   }

   public static boolean j(String var0, String var1, int var2, int var3) {
      return Z(var0, var1, List.of(), var2, var3);
   }

   public static boolean Z(String var0, String var1, List<String> var2, int var3, int var4) {
      int var5 = q5.n;
      int var10000 = var3;
      if (var5 == 0) {
         if (var3 >= var4 - 9) {
            if (var5 != 0) {
               return (var3 != 0);
            }

            label85:
            if (var3 < var4) {
               String var10 = "minecraft:lime_stained_glass_pane";
               if (var5 == 0) {
                  if (!Set.of(var10, "minecraft:green_stained_glass_pane").contains(var0)) {
                     break label85;
                  }

                  var10 = var1.strip().toLowerCase(Locale.ROOT);
               }

               String var6 = var10;
               boolean var11 = var6.equals("sell");
               if (var5 == 0) {
                  if (!var11) {
                     var11 = var6.equals("confirm");
                     if (var5 != 0) {
                        return var11;
                     }

                     if (!var11) {
                        var11 = var6.equals("confirm sale");
                        if (var5 != 0) {
                           return var11;
                        }

                        if (!var11) {
                           var11 = var6.startsWith("sell ");
                           if (var5 != 0) {
                              return var11;
                           }

                           if (!var11) {
                              var11 = var6.startsWith("confirm ");
                              if (var5 != 0) {
                                 return var11;
                              }

                              if (!var11) {
                                 Iterator var7 = var2.iterator();

                                 while (true) {
                                    if (var7.hasNext()) {
                                       String var8 = (String)var7.next();
                                       String var9 = var8.strip().toLowerCase(Locale.ROOT);
                                       var11 = var9.equals("click to sell");
                                       if (var5 != 0) {
                                          return var11;
                                       }

                                       if (var5 != 0) {
                                          return var11;
                                       }

                                       if (var11) {
                                          break;
                                       }

                                       var11 = var9.startsWith("click to sell ");
                                       if (var5 != 0) {
                                          return var11;
                                       }

                                       if (var11) {
                                          break;
                                       }

                                       if (var5 == 0) {
                                          continue;
                                       }
                                    }

                                    return false;
                                 }

                                 return true;
                              }
                           }
                        }
                     }
                  }

                  var11 = true;
               }

               return var11;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public static boolean t(String var0, String var1, int var2, int var3) {
      int var4 = q5.n;
      int var10000 = var2;
      if (var4 == 0) {
         if (var2 >= var3 - 9) {
            if (var4 != 0) {
               return (var2 != 0);
            }

            if (var2 < var3) {
               String var5 = var1.strip().toLowerCase(Locale.ROOT);
               String var6 = "minecraft:black_stained_glass_pane";
               if (var4 == 0) {
                  if (Set.of(var6, "minecraft:gray_stained_glass_pane").contains(var0)) {
                     return var5.isEmpty();
                  }

                  var6 = var0;
               }

               String var10001 = "minecraft:red_stained_glass_pane";
               if (var4 == 0) {
                  if (!var6.equals(var10001)) {
                     return false;
                  }

                  var6 = var5;
                  var10001 = "cancel";
               }

               boolean var7 = var6.equals(var10001);
               if (var4 != 0) {
                  return var7;
               }

               if (var7) {
                  return true;
               }

               var7 = var5.equals("close");
               if (var4 != 0) {
                  return var7;
               }

               if (var7) {
                  return true;
               }

               var7 = var5.equals("back");
               if (var4 != 0) {
                  return var7;
               }

               if (var7) {
                  return true;
               }

               var7 = var5.startsWith("cancel ");
               if (var4 != 0) {
                  return var7;
               }

               if (var7) {
                  return true;
               }

               var7 = var5.startsWith("close ");
               if (var4 != 0) {
                  return var7;
               }

               if (var7) {
                  return true;
               }

               return false;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private rx() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record a(int revision, rx.z key, int sourceCount, Map<rx.z, Integer> input, Map<rx.z, Integer> inventory) {
      public a(int revision, rx.z key, int sourceCount, Map<rx.z, Integer> input, Map<rx.z, Integer> inventory) {
         input = Map.copyOf(input);
         inventory = Map.copyOf(inventory);
         this.revision = revision;
         this.key = key;
         this.sourceCount = sourceCount;
         this.input = input;
         this.inventory = inventory;
      }

      public int accepted(int var1, int var2, Map<rx.z, Integer> var3, Map<rx.z, Integer> var4) {
         int var5 = q5.n;
         int var10000 = this.revision;
         if (var5 == 0) {
            if (this.revision != var1) {
               if (var5 != 0) {
                  return var2;
               }

               label42:
               if (var2 >= 0) {
                  var10000 = var2;
                  if (var5 == 0) {
                     if (var2 >= this.sourceCount) {
                        break label42;
                     }

                     var10000 = this.sourceCount - var2;
                  }

                  int var6 = var10000;
                  Map var8 = this.input;
                  rx.a var10001 = this;
                  if (var5 == 0) {
                     if (!rx.p(this.input, this.key, var6).equals(var3)) {
                        return 0;
                     }

                     var8 = this.inventory;
                     var10001 = this;
                  }

                  byte var9 = (byte)(rx.p(var8, var10001.key, -var6).equals(var4) ? 1 : 0);
                  if (var5 != 0) {
                     return var9;
                  }

                  if (var9 != 0) {
                     return var6;
                  }

                  return 0;
               }
            }

            var10000 = 0;
         }

         return var10000;
      }
   }

   public enum p {
      h(),
      k(),
      S();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record z(String id, Object components) {
   }
}
