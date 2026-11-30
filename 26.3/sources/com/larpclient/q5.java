package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class q5 {
   public static final int Z = 32;
   public static final String s = "Selection Version";
   public static final String Q = "Selection Error";
   public static final String G = "Item Mode";
   public static final String b = "Protect Hotbar";
   public static final String h = "Protect Named Items";
   public static final String x = "Protect Enchanted Items";
   public static final String R = "Protect Filled Containers";
   public static  List<String> I;
   public static int n;
   private static  String[] a;
   private static  String[] c;

   public static String B(int var0) {
      return "Selected Item " + (var0 + 1);
   }

   public static String X(int var0) {
      return "Excluded Item " + (var0 + 1);
   }

   public static boolean G(String var0) {
      int var1 = n;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.length() > 128) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.matches("[a-z0-9_.-]+:[a-z0-9/._-]+");
      return var1 != 0 ? var2 : var2;
   }

   public static q5.t T(Map<String, ?> var0) {
      int var1 = n;

      try {
         String var10000 = "1";
         if (var1 == 0) {
            if (!"1".equals(var0.get("Selection Version"))) {
               throw new IllegalArgumentException("Unsupported item selection version");
            }

            var10000 = j(var0.get("Selection Error"));
         }

         String var2 = var10000;
         String var3 = j(var0.get("Item Mode"));
         if (!I.contains(var3)) {
            throw new IllegalArgumentException("Invalid item selection mode");
         } else {
            return new q5.t(
               var3,
               a(var0, false),
               a(var0, true),
               x(var0.get("Protect Hotbar")),
               x(var0.get("Protect Named Items")),
               x(var0.get("Protect Enchanted Items")),
               x(var0.get("Protect Filled Containers")),
               var2
            );
         }
      } catch (RuntimeException var4) {
         return new q5.t(I.getFirst(), Set.of(), Set.of(), true, true, true, true, "Invalid item selection. Open Choose items and save to repair.");
      }
   }

   private static Set<String> a(Map<String, ?> var0, boolean var1) {
      String var6 = null;
      int var10000 = n;
      LinkedHashSet var3 = new LinkedHashSet();
      int var2 = var10000;
      int var4 = 0;

      while (var4 < 32) {
         String var7;
         label44: {
            int var10001 = (var1 ? 1 : 0);
            if (var2 == 0) {
               if (var1 != false) {
                  var7 = X(var4);
                  break label44;
               }

               var10001 = var4;
            }

            var7 = B(var10001);
         }

         String var5;
         var5 = j(var0.get(var7));
         var6 = var5;
         label38:
         if (var2 == 0) {
            if (!var5.isEmpty()) {
               var6 = var5;
               if (var2 != 0) {
                  break label38;
               }

               if (!G(var5)) {
                  throw new IllegalArgumentException("Invalid item ID");
               }
            }

            var6 = var5;
         }

         if (var2 == 0 && !var6.isEmpty()) {
            var3.add(var5);
         }

         var4++;
         if (var2 != 0) {
            break;
         }
      }

      return var3;
   }

   private static String j(Object var0) {
      int var1 = n;
      Object var10000 = var0;
      if (var1 == 0) {
         if (!(var0 instanceof String)) {
            throw new IllegalArgumentException("Expected selection text");
         }

         var10000 = var0;
      }

      String var2 = (String)var10000;
      if (var1 == 0) {
         return var2;
      } else {
         throw new IllegalArgumentException("Expected selection text");
      }
   }

   private static boolean x(Object var0) {
      int var1 = n;
      Object var10000 = var0;
      if (var1 == 0) {
         if (!(var0 instanceof Boolean)) {
            throw new IllegalArgumentException("Expected selection boolean");
         }

         var10000 = var0;
      }

      Boolean var2 = (Boolean)var10000;
      if (var1 == 0) {
         return var2;
      } else {
         throw new IllegalArgumentException("Expected selection boolean");
      }
   }

   public static List<String> H(Collection<String> var0) {
      int var10000 = n;
      LinkedHashSet var2 = new LinkedHashSet();
      Iterator var3 = var0.iterator();
      int var1 = var10000;

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               if (!G(var4)) {
                  throw new IllegalArgumentException("Use an exact namespaced item ID: " + var4);
               }

               var2.add(var4);
            }

            if (var1 == 0) {
               continue;
            }
         }

         if (var1 != 0) {
            return List.copyOf(var2);
         }

         if (var2.size() > 32) {
            throw new IllegalArgumentException("Each item list supports up to 32 items.");
         }
         break;
      }

      return List.copyOf(var2);
   }

   public static Set<String> G() {
      LinkedHashSet var3 = null;
      int var10000 = n;
      LinkedHashSet var1 = new LinkedHashSet<>(
         List.of("Selection Version", "Selection Error", "Item Mode", "Protect Hotbar", "Protect Named Items", "Protect Enchanted Items", "Protect Filled Containers")
      );
      int var0 = var10000;
      int var2 = 0;

      while (true) {
         if (var2 < 32) {
            var3 = var1;
            if (var0 != 0) {
               break;
            }

            var1.add(B(var2));
            var1.add(X(var2));
            var2++;
            if (var0 == 0) {
               continue;
            }
         }

         var3 = Set.copyOf(var1);
         break;
      }

      return var3;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void p(JsonObject var0) {
      int var10000 = n;
      boolean var2 = var0.keySet().stream().noneMatch(var0x -> {
         int var1x = n;
         boolean var10000x = G().contains(var0x);
         if (var1x == 0) {
            if (!var10000x) {
               var10000x = var0x.startsWith("Selected Item ");
               if (var1x != 0) {
                  return var10000x;
               }

               if (!var10000x) {
                  var10000x = var0x.startsWith("Excluded Item ");
                  if (var1x != 0) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     var10000x = var0x.startsWith("Selection ");
                     if (var1x != 0) {
                        return var10000x;
                     }

                     if (!var10000x) {
                        return false;
                     }
                  }
               }
            }

            var10000x = true;
         }

         return var10000x;
      });
      int var1 = var10000;
      boolean var11 = var2;
      if (var1 != 0) {
         try {
            if (var11) {
               throw new IllegalArgumentException("Unsupported item selection slot");
            }

            LinkedHashMap var3 = new LinkedHashMap();
            Iterator var4 = G().iterator();

            while (true) {
               if (var4.hasNext()) {
                  String var5 = (String)var4.next();
                  if (var1 != 0) {
                     return;
                  }

                  JsonElement var6 = var0.get(var5);
                  JsonElement var12 = var6;
                  if (var1 == 0) {
                     if (var6 == null) {
                        break;
                     }

                     var12 = var6;
                  }

                  if (var1 == 0) {
                     if (!var12.isJsonPrimitive()) {
                        break;
                     }

                     var12 = var6;
                  }

                  label92: {
                     JsonPrimitive var7 = var12.getAsJsonPrimitive();
                     var11 = List.of("Protect Hotbar", "Protect Named Items", "Protect Enchanted Items", "Protect Filled Containers").contains(var5);
                     if (var1 == 0) {
                        if (var11) {
                           if (var1 == 0) {
                              if (!var7.isBoolean()) {
                                 throw new IllegalArgumentException("Invalid protection");
                              }

                              var3.put(var5, var7.getAsBoolean());
                           }

                           if (var1 == 0) {
                              break label92;
                           }
                        }

                        if (var1 != 0) {
                           break label92;
                        }

                        var11 = var7.isString();
                     }

                     if (!var11) {
                        throw new IllegalArgumentException("Invalid item ID field");
                     }

                     var3.put(var5, var7.getAsString());
                  }

                  if (var1 == 0) {
                     continue;
                  }
               }

               q5.t var10 = T(var3);
               if (!var10.error.isEmpty()) {
                  throw new IllegalArgumentException(var10.error);
               }

               return;
            }

            throw new IllegalArgumentException("Missing selection field");
         } catch (RuntimeException var9) {
            c(var0, false, "Invalid item selection. Open Choose items and save to repair.");
         }
      } else if (var2) {
         c(var0, true, "");
      } else {
         label53:
         try {
            var11 = var0.keySet().stream().anyMatch(var0x -> {
               int var1x = n;
               boolean var10000x = var0x.startsWith("Selected Item ");
               if (var1x == 0) {
                  if (!var10000x) {
                     var10000x = var0x.startsWith("Excluded Item ");
                     if (var1x != 0) {
                        return var1x != 0 ? var10000x : !var10000x;
                     }

                     if (!var10000x) {
                        return false;
                     }
                  }

                  var10000x = G().contains(var0x);
               }

               return var1x != 0 ? var10000x : !var10000x;
            });
            break label53;
         } catch (RuntimeException var8) {
            c(var0, false, "Invalid item selection. Open Choose items and save to repair.");
         }
      }
   }

   private static void c(JsonObject var0, boolean var1, String var2) {
      int var3;
      String var7;
      JsonObject var10000;
      String var10001;
      label42: {
         var3 = n;
         var10000 = var0;
         var10001 = "Selection Version";
         var7 = "1";
         if (var3 == 0) {
            var0.addProperty(var10001, "1");
            var0.addProperty("Selection Error", var2);
            var10000 = var0;
            var10001 = "Item Mode";
            if (var1) {
               var7 = I.get(2);
               break label42;
            }

            var7 = I.getFirst();
         }

         var7 = var7;
      }

      var10000.addProperty(var10001, var7);

      for (String var5 : List.of("Protect Hotbar", "Protect Named Items", "Protect Enchanted Items", "Protect Filled Containers")) {
         boolean var8 = var1;
         if (var3 == 0) {
            var8 = !var1;
         }

         var0.addProperty(var5, var8);
         if (var3 != 0) {
            break;
         }
      }

      int var6 = 0;

      while (var6 < 32) {
         var0.addProperty(B(var6), "");
         var0.addProperty(X(var6), "");
         var6++;
         if (var3 != 0) {
            break;
         }
      }
   }

   private q5() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record t(String mode, Set<String> selected, Set<String> excluded, boolean hotbar, boolean named, boolean enchanted, boolean filled, String error) {
      private static  String[] a;
      private static  String[] b;

      public t(String mode, Set<String> selected, Set<String> excluded, boolean hotbar, boolean named, boolean enchanted, boolean filled, String error) {
         selected = Set.copyOf(selected);
         excluded = Set.copyOf(excluded);
         this.mode = mode;
         this.selected = selected;
         this.excluded = excluded;
         this.hotbar = hotbar;
         this.named = named;
         this.enchanted = enchanted;
         this.filled = filled;
         this.error = error;
      }

      public String rejection(q5.u var1) {
      com.larpclient.q5.t var5 = null;
      int var6 = 0;
      boolean var7 = false;
      boolean var8 = false;
         int var2;
         q5.u var3;
         label126: {
            var2 = q5.n;
            int var10000 = (this.error.isEmpty() ? 1 : 0);
            if (var2 == 0) {
               if (var10000 == 0) {
                  return this.error;
               }

               var3 = var1;
               if (var2 != 0) {
                  break label126;
               }

               var10000 = var1.count;
            }

            if (var10000 <= 0) {
               return "Empty stack";
            }

            var3 = var1;
         }

         label128: {
            boolean var4 = var3.id.equals("minecraft:air");
            if (var2 == 0) {
               if (var4) {
                  return "Empty stack";
               }

               var5 = this;
               if (var2 != 0) {
                  break label128;
               }

               var4 = this.excluded.contains(var1.id);
            }

            if (var4) {
               return "Excluded item";
            }

            var5 = this;
         }

         label104:
         if (var2 == 0) {
            if (var5.mode.equals(q5.I.getFirst())) {
               var5 = this;
               if (var2 != 0) {
                  break label104;
               }

               if (!this.selected.contains(var1.id)) {
                  return "Item is not selected";
               }
            }

            var5 = this;
         }

         label97: {
            label130: {
               label131: {
                  label132: {
                     label133: {
                        if (var2 == 0) {
                           if (var5.hotbar) {
                              var6 = var1.inventorySlot;
                              if (var2 != 0) {
                                 break label133;
                              }

                              if (var1.inventorySlot >= 0) {
                                 var6 = var1.inventorySlot;
                                 if (var2 != 0) {
                                    break label133;
                                 }

                                 if (var1.inventorySlot < 9) {
                                    return "Protected hotbar";
                                 }
                              }
                           }

                           var5 = this;
                        }

                        if (var2 != 0) {
                           break label132;
                        }

                        var6 = (var5.named ? 1 : 0);
                     }

                     if (var6 != 0) {
                        var7 = var1.named;
                        if (var2 != 0) {
                           break label131;
                        }

                        if (var1.named) {
                           return "Protected custom name";
                        }
                     }

                     var5 = this;
                  }

                  if (var2 != 0) {
                     break label130;
                  }

                  var7 = var5.enchanted;
               }

               if (var7) {
                  var8 = var1.enchanted;
                  if (var2 != 0) {
                     break label97;
                  }

                  if (var1.enchanted) {
                     return "Protected enchantments";
                  }
               }

               var5 = this;
            }

            var8 = var5.filled;
         }

         if (var2 == 0) {
            if (!var8) {
               return "";
            }

            var8 = var1.filled;
         }

         return var8 ? "Protected container contents" : "";
      }

      public boolean eligible(q5.u var1) {
         return this.rejection(var1).isEmpty();
      }

      public boolean needsSelection() {
         int var1;
         q5.t var2;
         label34: {
            var1 = q5.n;
            String var10000 = this.error;
            if (var1 == 0) {
               if (!this.error.isEmpty()) {
                  return false;
               }

               var2 = this;
               if (var1 != 0) {
                  break label34;
               }

               var10000 = this.mode;
            }

            if (!var10000.equals(q5.I.getFirst())) {
               return false;
            }

            var2 = this;
         }

         boolean var3 = var2.selected.isEmpty();
         return var1 != 0 ? var3 : var3;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public record u(String id, int count, int inventorySlot, boolean named, boolean enchanted, boolean filled) {
   }
}
