package com.larpclient.loader.features.q3;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.at;
import com.larpclient.loader.features.q3.h.o;
import com.larpclient.module.w9;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class h {
   private static  h x;
   private static  String P;
   private static final long W = 10000L;
   private static final long f = 600L;
   private static  Pattern c;
   private static  Pattern z;
   private final HttpClient Z = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();
   private final Map<String, com.larpclient.loader.features.q3.h.n> E = new HashMap<>();
   private final ArrayDeque<o> C = new ArrayDeque<>();
   private long b;
   private boolean R;
   private static  String[] a;
   private static  String[] d;

   private h() {
   }

   public static h R() {
      return x;
   }

   public void a(Component var1) {
      boolean var2 = iq.Mk;
      Component var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      String var3 = var10000.getString();
      String var7 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var7 = var3;
      }

      if (!var2) {
         if (var7.isBlank()) {
            return;
         }

         var7 = var3.toLowerCase(Locale.ROOT);
      }

      String var4 = var7;
      String var8 = var4;
      if (!var2) {
         if (!var4.contains(a(-30457, 32636))) {
            return;
         }

         var8 = var4;
      }

      label51:
      if (!var2) {
         if (!var8.contains(a(-30456, 613))) {
            var8 = var4;
            if (var2) {
               break label51;
            }

            if (!var4.contains(a(-30455, -29255))) {
               return;
            }
         }

         var8 = a(var3);
      }

      String var5 = var8;
      String var9 = var5;
      if (!var2) {
         if (var5 == null) {
            return;
         }

         var9 = var5;
      }

      if (!var9.equals(w9.W().z())) {
         w9 var6 = w9.W();
         var6.w(var5);
         var6.S();
         z(a(-30436, -32015), ChatFormatting.GREEN);
      }
   }

   public void c() {
      h var11 = null;
      boolean var1;
      Minecraft var2;
      boolean var8;
      label57: {
         label60: {
            var8 = iq.Mk;
            var2 = Minecraft.getInstance();
            var1 = var8;
            Minecraft var7 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label60;
               }

               var7 = var2;
            }

            if (!var1) {
               if (var7.player == null) {
                  break label60;
               }

               var7 = var2;
            }

            if (var7.level != null) {
               var8 = (1 != 0);
               break label57;
            }
         }

         var8 = (0 != 0);
      }

      boolean var3 = (boolean)var8;
      h var9 = this;
      if (!var1) {
         this.R = var3;
         if (!var3) {
            return;
         }

         var9 = this;
      }

      if (var9.A()) {
         long var4;
         label61: {
            var4 = System.currentTimeMillis();
            long var12;
            var8 = ((var12 = var4 - this.b - 600L) == 0L ? (0 != 0) : (var12 < 0L ? -1 : 1) != 0);
            if (!var1) {
               if ((var8 ? 1 : 0) < 0) {
                  return;
               }

               var11 = this;
               if (var1) {
                  break label61;
               }

               var8 = this.C.isEmpty();
            }

            if (var8 != false) {
               return;
            }

            var11 = this.C.poll();
         }

         o var6 = (o)var11;
         this.b = var4;
         this.A(var2, var6, 0);
      }
   }

   public boolean A() {
      boolean var10000 = iq.Mk;
      w9 var2 = w9.W();
      boolean var1 = var10000;
      w9 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.z().isBlank();
      return var1 ? var10000 : !var10000;
   }

   public void b(String var1, Consumer<Long> var2) {
      boolean var10000 = iq.Mk;
      String var4 = n(var1);
      boolean var3 = var10000;
      Object var8 = var4;
      if (!var3) {
         if (var4.isEmpty()) {
            return;
         }

         var8 = this.E.get(var4);
      }

      com.larpclient.loader.features.q3.h.n var5 = (com.larpclient.loader.features.q3.h.n)var8;
      if (var5 != null && System.currentTimeMillis() - (long)(var5.at() ? 1 : 0) < 10000L) {
         var2.accept(var5.price());
      } else {
         Iterator var6 = this.C.iterator();

         while (true) {
            if (var6.hasNext()) {
               o var7 = (o)var6.next();
               if (var3) {
                  break;
               }

               if (var7.term().equals(var4)) {
                  return;
               }

               if (!var3) {
                  continue;
               }
            }

            if (w9.W().z().isBlank()) {
               return;
            }

            this.g(new o(var4, var2));
            break;
         }
      }
   }

   public long Z(String var1) {
      boolean var10000 = iq.Mk;
      com.larpclient.loader.features.q3.h.n var3 = this.E.get(n(var1));
      boolean var2 = var10000;
      com.larpclient.loader.features.q3.h.n var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return 0L;
         }

         var4 = var3;
      }

      return var4.price();
   }

   private void g(o var1) {
      this.C.add(var1);
   }

   private void A(Minecraft var1, o var2, int var3) {
      boolean var4 = iq.Mk;
      String var5 = w9.W().z();
      if (!var4) {
         label33: {
            if (var5 != null) {
               if (var4) {
                  break label33;
               }

               if (!var5.isBlank() && var3 <= 1) {
                  Builder var6;
                  label25: {
                     label24: {
                        var6 = HttpRequest.newBuilder(URI.create(a(-30449, 13565)))
                           .timeout(Duration.ofSeconds(15L))
                           .header(a(-30461, 27770), "Bearer " + var5)
                           .header(a(-30463, 6575), a(-30462, -5468));
                        if (!var4) {
                           if (var3 != 0) {
                              break label24;
                           }

                           var6.header(a(-30454, 27683), a(-30452, -26262))
                              .method(a(-30460, -1014), BodyPublishers.ofString("{\"search\":\"" + var2.term() + "\",\"sort\":\"lowest_price\"}"));
                        }

                        if (!var4) {
                           break label25;
                        }
                     }

                     var6.GET();
                  }

                  this.Z.sendAsync(var6.build(), BodyHandlers.ofString()).whenComplete((var4x, var5x) -> var1.execute(() -> {
                     boolean var6x;
                     Object var10000;
                     label45: {
                        var6x = iq.Mk;
                        if (var5x == null) {
                           var10000 = var4x;
                           if (var6x) {
                              break label45;
                           }

                           if (var4x.statusCode() != 401) {
                              var10000 = var4x;
                              break label45;
                           }
                        }

                        label35: {
                           label46: {
                              HttpResponse var9 = var4x;
                              if (!var6x) {
                                 if (var4x == null) {
                                    break label46;
                                 }

                                 var9 = var4x;
                              }

                              if (var6x) {
                                 break label35;
                              }

                              if (var9.statusCode() == 401) {
                                 this.E.put(var2.term(), new com.larpclient.loader.features.q3.h.n(0L, System.currentTimeMillis()));
                                 break label35;
                              }
                           }

                           this.A(var1, var2, var3 + 1);
                           return;
                        }

                        var2.onResult().accept(0L);
                        return;
                     }

                     if (!var6x) {
                        if (var10000.statusCode() != 200) {
                           this.A(var1, var2, var3 + 1);
                           return;
                        }

                        var10000 = var4x.body();
                     }

                     long var7 = f((String)var10000, var2.term());
                     this.E.put(var2.term(), new com.larpclient.loader.features.q3.h.n(var7, System.currentTimeMillis()));
                     var2.onResult().accept(var7);
                  }));
                  return;
               }
            }

            this.E.put(var2.term(), new com.larpclient.loader.features.q3.h.n(0L, System.currentTimeMillis()));
         }

         var2.onResult().accept(0L);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static long f(String var0, String var1) {
      boolean var2 = iq.Mk;

      JsonElement var10000;
      label133: {
         JsonElement var3;
         try {
            var3 = JsonParser.parseString(var0);
            var10000 = var3;
            if (var2) {
               break label133;
            }

            if (!var3.isJsonObject()) {
               return 0L;
            }
         } catch (Exception var24) {
            return 0L;
         }

         try {
            var10000 = var3;
         } catch (Exception var19) {
            return 0L;
         }
      }

      JsonElement var5;
      try {
         JsonObject var4 = var10000.getAsJsonObject();
         var5 = var4.get(a(-30434, -22232));
         var10000 = var5;
         if (!var2) {
            if (var5 == null) {
               return 0L;
            }

            var10000 = var5;
         }

         if (!var10000.isJsonArray()) {
            return 0L;
         }
      } catch (Exception var23) {
         return 0L;
      }

      try {
         long var6 = Long.MAX_VALUE;
         Iterator var8 = var5.getAsJsonArray().iterator();

         while (true) {
            if (var8.hasNext()) {
               JsonElement var9 = (JsonElement)var8.next();
               if (var2) {
                  break;
               }

               var10000 = var9;
               if (!var2) {
                  if (!var9.isJsonObject()) {
                     continue;
                  }

                  var10000 = var9;
               }

               JsonObject var10 = var10000.getAsJsonObject();
               JsonElement var11 = var10.get(a(-30433, 22379));
               var10000 = var11;
               if (!var2) {
                  if (var11 == null) {
                     continue;
                  }

                  var10000 = var11;
               }

               if (!var2) {
                  if (var10000.isJsonNull()) {
                     continue;
                  }

                  try {
                     var10000 = var11;
                  } catch (NumberFormatException var21) {
                     continue;
                  }
               }

               double var12;
               try {
                  var12 = var10000.getAsDouble();
               } catch (NumberFormatException var20) {
                  continue;
               }

               if (var12 <= 0.0) {
                  continue;
               }

               JsonElement var14 = var10.get(a(-30450, -29735));
               var10000 = var14;
               if (!var2) {
                  if (var14 == null) {
                     continue;
                  }

                  var10000 = var14;
               }

               if (!var2) {
                  if (!var10000.isJsonObject()) {
                     continue;
                  }

                  var10000 = var14;
               }

               JsonObject var15 = var10000.getAsJsonObject();
               if (!X(var15, var1)) {
                  continue;
               }

               long var16 = 1L;
               JsonElement var18 = var15.get(a(-30459, 2885));
               if (!var2) {
                  if (var18 != null && !var18.isJsonNull()) {
                     var16 = Math.max(1L, var18.getAsLong());
                  }

                  var6 = Math.min(var6, Math.max(1L, Math.round(var12 / var16)));
               }

               if (!var2) {
                  continue;
               }
            }

            if (var2) {
               return var6;
            }

            if (var6 == Long.MAX_VALUE) {
               return 0L;
            }
            break;
         }

         return var6;
      } catch (Exception var22) {
         return 0L;
      }
   }

   private static boolean X(JsonObject var0, String var1) {
      boolean var10000 = iq.Mk;
      String var3 = m(var1);
      String var4 = w(var0, a(-30458, 6972));
      boolean var2 = var10000;
      String var6 = var4;
      if (!var2) {
         if (var4 != null) {
            return m(var4).equals(var3);
         }

         var6 = w(var0, a(-30464, -1203));
      }

      String var5 = var6;
      String var7 = var5;
      if (!var2) {
         if (var5 == null) {
            return false;
         }

         var7 = m(var5);
      }

      var10000 = var7.equals(var3);
      return var2 ? var10000 : var10000;
   }

   private static String m(String var0) {
      String var1 = n(var0).replace(' ', '_').replace('-', '_');
      int var2 = var1.indexOf(58);
      return var2 >= 0 ? var1.substring(var2 + 1) : var1;
   }

   private static String n(String var0) {
      boolean var1 = iq.Mk;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return "";
         }

         var10000 = var0.trim();
      }

      return var10000.toLowerCase(Locale.ROOT);
   }

   private static String w(JsonObject var0, String var1) {
      boolean var10000 = iq.Mk;
      JsonElement var3 = var0.get(var1);
      boolean var2 = var10000;
      JsonElement var5 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         var5 = var3;
      }

      if (!var2) {
         if (var5.isJsonNull()) {
            return null;
         }

         var5 = var3;
      }

      String var4 = var5.getAsString();
      String var6 = var4;
      if (!var2) {
         if (var4 == null) {
            return null;
         }

         var6 = var4;
      }

      return !var6.isBlank() ? var4 : null;
   }

   private static String a(String var0) {
      String var6 = null;
      Matcher var7 = null;
      boolean var10000 = iq.Mk;
      Matcher var2 = c.matcher(var0);
      boolean var1 = var10000;
      Matcher var5 = var2;
      if (!var1) {
         if (var2.find()) {
            return var2.group();
         }

         var5 = z.matcher(var0);
      }

      Matcher var3 = var5;
      String var4 = null;

      while (true) {
         if (var3.find()) {
            var6 = var4;
            if (var1) {
               break;
            }

            if (!var1) {
               label34: {
                  if (var4 != null) {
                     var7 = var3;
                     if (var1) {
                        break label34;
                     }

                     if (var3.group().length() <= var4.length()) {
                        continue;
                     }
                  }

                  var7 = var3;
               }

               var6 = var7.group();
            }

            var4 = var6;
            if (!var1) {
               continue;
            }
         }

         var6 = var4;
         break;
      }

      return var6;
   }

   private static void z(String var0, ChatFormatting var1) {
      boolean var10000 = iq.Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Minecraft var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      if (!var2) {
         if (var4.player == null) {
            return;
         }

         var4 = var3;
      }

      var4.execute(() -> {
         if (var3.player != null) {
            at.b(Component.literal("[Fake Elytra] " + var0).withStyle(var1), false);
         }
      });
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class n { public n(Object... args) {} 
    public static boolean at(Object... args) { return false; }

    public static float price(Object... args) { return 0; }
}

   public static class o { public o(Object... args) {} 
    public static boolean term(Object... args) { return false; }

    public static <T> T onResult(Object... args) { return null; }
}
}
