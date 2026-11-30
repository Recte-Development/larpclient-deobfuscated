package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class w {
   private static final int C = 256;
   private final Map<String, Map<String, Integer>> e = new LinkedHashMap<>();
   private List<w.f> P;
   private List<Module> L;
   private static  String[] a;
   private static  String[] b;

   public static boolean a(com.larpclient.module.p<?> var0) {
      int var1 = kz.z;
      boolean var10000 = var0 instanceof com.larpclient.module.q;
      if (var1 == 0) {
         if (!var10000) {
            com.larpclient.module.p var3 = var0;
            if (var1 == 0) {
               if (!(var0 instanceof com.larpclient.module.i)) {
                  return false;
               }

               var3 = var0;
            }

            com.larpclient.module.i var2 = (com.larpclient.module.i)var3;
            var10000 = var2.isSearchable();
            if (var1 != 0) {
               return var10000;
            }

            if (var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static Module S(List<Module> var0, com.larpclient.module.p<?> var1) {
      int var10000 = kz.z;
      Iterator var3 = var0.iterator();
      int var2 = var10000;

      while (var3.hasNext()) {
         Object var7 = var3.next();

         label31:
         while (true) {
            Module var4 = (Module)var7;
            Iterator var5 = var4.getSettings().iterator();

            while (var5.hasNext()) {
               var7 = var5.next();
               if (var2 != 0) {
                  continue label31;
               }

               com.larpclient.module.p var6 = (com.larpclient.module.p)var7;
               if (var6 == var1) {
                  return var4;
               }

               if (var2 != 0) {
                  break;
               }
            }

            if (var2 != 0) {
               return null;
            }
            break;
         }
      }

      return null;
   }

   public int z(Module var1, com.larpclient.module.p<?> var2) {
      int var10000 = kz.z;
      Map var4 = this.e.get(var1.getName());
      int var3 = var10000;
      Object var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return -1;
         }

         var5 = var4.getOrDefault(var2.P(), -1);
      }

      return (Integer)var5;
   }

   public void v(Module var1, com.larpclient.module.p<?> var2, int var3) {
      Map var10 = null;
      int var4 = kz.z;
      int var10000 = (com.larpclient.DecompiledValues.integer(a(var2)));
      if (var4 == 0) {
         if (var10000 == 0) {
            throw new IllegalArgumentException(a(25506, 3541));
         }

         var10000 = var3;
      }

      label79: {
         if (var4 == 0) {
            if (var10000 == -1) {
               break label79;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(q_.l(var3)));
         }

         if (var10000 == 0) {
            throw new IllegalArgumentException(a(25507, -4311));
         }
      }

      label83: {
         String var5 = I(var1.getName());
         String var6 = H(var2.P());
         var10000 = var3;
         if (var4 == 0) {
            if (var3 == -1) {
               label86: {
                  label87: {
                     Map var7 = this.e.get(var5);
                     var10000 = (int)var7;
                     if (var4 == 0) {
                        if (var7 == null) {
                           break label86;
                        }

                        var10 = var7;
                        if (var4 != 0) {
                           break label87;
                        }

                        var10000 = (int)var7.remove(var6);
                     }

                     if (var10000 == null) {
                        break label86;
                     }

                     var10 = var7;
                  }

                  if (var4 == 0 && var10.isEmpty()) {
                     this.e.remove(var5);
                  }
               }

               if (var4 == 0) {
                  break label83;
               }
            }

            if (var4 != 0) {
               break label83;
            }

            var10000 = this.z(var1, var2);
         }

         if (var10000 == -1) {
            if (var4 != 0) {
               break label83;
            }

            if (this.D() >= 256) {
               throw new IllegalArgumentException(a(25511, -10745));
            }
         }

         this.e.computeIfAbsent(var5, var0 -> new LinkedHashMap<>()).put(var6, var3);
      }

      this.P = null;
   }

   public int D() {
      return this.e.values().stream().mapToInt(Map::size).sum();
   }

   public List<w.f> I(List<Module> var1) {
      int var2;
      label72: {
         var2 = kz.z;
         w var10000 = this;
         if (var2 == 0) {
            if (this.P == null) {
               break label72;
            }

            var10000 = this;
         }

         if (var2 != 0) {
            return var10000.P;
         }

         if (var10000.L == var1) {
            return this.P;
         }
      }

      ArrayList var3 = new ArrayList();
      Iterator var4 = var1.iterator();

      label57:
      while (true) {
         if (var4.hasNext()) {
            Module var5 = (Module)var4.next();
            if (var2 != 0) {
               break;
            }

            Object var10 = this.e.get(var5.getName());

            label52:
            while (true) {
               Map var6 = (Map)var10;
               if (var6 == null) {
                  continue label57;
               }

               Iterator var7 = var5.getSettings().iterator();

               while (true) {
                  if (!var7.hasNext()) {
                     break label52;
                  }

                  var10 = (com.larpclient.module.p)var7.next();
                  if (var2 != 0) {
                     break;
                  }

                  Object var8 = var10;
                  Integer var9 = (Integer)var6.get(((com.larpclient.module.p)var8).P());
                  if (var9 != null && var2 == 0 && a((com.larpclient.module.p<?>)var8)) {
                     var3.add(new w.f(var5, (com.larpclient.module.p<?>)var8, var9));
                  }

                  if (var2 != 0) {
                     break label52;
                  }
               }
            }

            if (var2 == 0) {
               continue;
            }
         }

         this.L = var1;
         break;
      }

      return this.P = List.copyOf(var3);
   }

   public w J() {
      return w(this.k());
   }

   public JsonObject k() {
      JsonObject var1 = new JsonObject();
      this.e.forEach((var1x, var2) -> {
         JsonObject var3 = new JsonObject();
         var2.forEach(var3::addProperty);
         var1.add(var1x, var3);
      });
      return var1;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static w w(JsonElement var0) {
      int var10000 = kz.z;
      w var2 = new w();
      int var1 = var10000;
      JsonElement var16 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return var2;
         }

         var16 = var0;
      }

      if (var1 == 0) {
         if (!var16.isJsonObject()) {
            return var2;
         }

         var16 = var0;
      }

      Iterator var3 = var16.getAsJsonObject().entrySet().iterator();

      label122:
      while (true) {
         Iterator var17 = var3;

         label119:
         while (var17.hasNext()) {
            Entry var4 = (Entry)var3.next();
            JsonElement var18 = var4;
            if (var1 == 0) {
               if (!((JsonElement)var4.getValue()).isJsonObject()) {
                  continue label122;
               }

               var18 = (JsonElement)var4.getValue();
            }

            Iterator var5 = var18.getAsJsonObject().entrySet().iterator();

            while (var5.hasNext()) {
               var17 = var5;
               if (var1 != 0) {
                  continue label119;
               }

               Entry var6 = (Entry)var5.next();

               label138: {
                  label112: {
                     try {
                        var18 = var2;
                        if (var1 != 0) {
                           break label112;
                        }

                        if (var2.D() >= 256) {
                           return var2;
                        }
                     } catch (RuntimeException var15) {
                        break label138;
                     }

                     try {
                        var18 = var6.getValue();
                     } catch (RuntimeException var14) {
                        break label138;
                     }
                  }

                  label101: {
                     JsonElement var7;
                     label100: {
                        try {
                           label140: {
                              var7 = (JsonElement)var18;
                              var18 = var7;
                              if (var1 == 0) {
                                 if (!var7.isJsonPrimitive()) {
                                    break label140;
                                 }

                                 var18 = var7;
                              }

                              if (var1 != 0) {
                                 break label101;
                              }

                              if (var18.getAsJsonPrimitive().isNumber()) {
                                 break label100;
                              }
                           }
                        } catch (RuntimeException var13) {
                           break label138;
                        }

                        if (var1 == 0) {
                           continue;
                        }
                     }

                     try {
                        var18 = var7;
                     } catch (RuntimeException var12) {
                        break label138;
                     }
                  }

                  double var8;
                  label85: {
                     try {
                        label83: {
                           var8 = var18.getAsDouble();
                           double var21 = var8;
                           if (var1 == 0) {
                              if (var8 != Math.rint(var8)) {
                                 break label83;
                              }

                              var21 = var8;
                           }

                           if (q_.l((int)var21)) {
                              break label85;
                           }
                        }
                     } catch (RuntimeException var11) {
                        break label138;
                     }

                     if (var1 == 0) {
                        continue;
                     }
                  }

                  try {
                     var2.e.computeIfAbsent(I((String)var4.getKey()), var0x -> new LinkedHashMap<>()).put(H((String)var6.getKey()), (int)var8);
                  } catch (RuntimeException var10) {
                  }
               }

               if (var1 != 0) {
                  break;
               }
            }

            if (var1 == 0) {
               continue label122;
            }
            break;
         }

         return var2;
      }
   }

   private static String I(String var0) {
      int var1 = kz.z;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            throw new IllegalArgumentException(a(25510, 17016));
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (!var10000.matches(a(25509, -3964))) {
            throw new IllegalArgumentException(a(25510, 17016));
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isBlank()) {
            throw new IllegalArgumentException(a(25510, 17016));
         }

         var10000 = var0;
      }

      return var10000;
   }

   private static String H(String var0) {
      int var1 = kz.z;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            throw new IllegalArgumentException(a(25508, 16204));
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isEmpty()) {
            throw new IllegalArgumentException(a(25508, 16204));
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.length() > 128) {
            throw new IllegalArgumentException(a(25508, 16204));
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.chars().anyMatch(Character::isISOControl)) {
            throw new IllegalArgumentException(a(25508, 16204));
         }

         var10000 = var0;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record f(Module module, com.larpclient.module.p<?> setting, int code) {
   }
}
