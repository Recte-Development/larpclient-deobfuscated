package com.larpclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

public final class h8 {
   public static final int h = 256;
   private static final int a = 1;
   private static  Gson T;
   private final Path l;
   private final Map<String, List<af>> L = new LinkedHashMap<>();
   private boolean P;
   private String k = "";
   private static  String[] b;
   private static  String[] c;

   public h8(Path var1) {
      this.l = var1;
   }

   public static String a(String var0) {
      boolean var1 = ge.T;
      String var10000 = var0;
      if (!var1) {
         label19:
         if (var0 != null) {
            var10000 = var0;
            if (!var1) {
               if (var0.isBlank()) {
                  break label19;
               }

               var10000 = var0.strip();
            }

            return "server:" + var10000.toLowerCase(Locale.ROOT);
         }

         var10000 = a(2236, 3919);
      }

      return "server:" + var10000;
   }

   public static String Y(String var0) {
      return "world:" + var0;
   }

   public List<af> Z(String var1) {
      this.H();
      return List.copyOf(this.L.getOrDefault(var1, List.of()));
   }

   public boolean M(String var1) {
      int var10000 = (com.larpclient.DecompiledValues.integer(ge.T));
      this.H();
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = this.L.getOrDefault(var1, List.of()).size();
      if (!var2) {
         var10000 = var10000 >= 256 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public Optional<af> O(String var1, String var2) {
      this.H();
      return this.L.getOrDefault(var1, List.of()).stream().filter(var1x -> var1x.id().equals(var2)).findFirst();
   }

   public void V(String var1, af var2) {
      boolean var3 = ge.T;
      h8 var10000 = this;
      if (!var3) {
         if (this.M(var1)) {
            throw new IllegalArgumentException(a(2225, -10745));
         }

         this.L.computeIfAbsent(var1, var0 -> new ArrayList<>()).add(var2);
         var10000 = this;
      }

      var10000.Y();
   }

   public boolean z(String var1, af var2) {
      boolean var10000 = ge.T;
      this.H();
      boolean var3 = var10000;
      List var4 = this.L.get(var1);
      if (var4 == null) {
         return false;
      }

      int var5 = 0;

      label32: {
         while (true) {
            if (var5 < var4.size()) {
               Object var6 = var4.get(var5);
               if (var3) {
                  break label32;
               }

               var10000 = ((af)var6).id().equals(var2.id());
               if (var3) {
                  break;
               }

               if (var10000) {
                  var4.set(var5, var2);
                  break label32;
               }

               var5++;
               if (!var3) {
                  continue;
               }
            }

            var10000 = false;
            break;
         }

         return var10000;
      }

      this.Y();
      return true;
   }

   public boolean x(String var1, String var2) {
      this.H();
      boolean var10000 = ge.T;
      List var4 = this.L.get(var1);
      boolean var3 = var10000;
      List var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      if (!var3) {
         if (!var5.removeIf(var1x -> var1x.id().equals(var2))) {
            return false;
         }

         var5 = var4;
      }

      var10000 = var5.isEmpty();
      if (!var3) {
         if (var10000) {
            this.L.remove(var1);
         }

         this.Y();
         var10000 = true;
      }

      return var10000;
   }

   public String J() {
      return this.k;
   }

   private void H() {
      boolean var1 = ge.T;
      h8 var10000 = this;
      if (!var1) {
         if (this.P) {
            return;
         }

         this.P = true;
         var10000 = this;
      }

      boolean var13 = Files.exists(var10000.l);
      if (!var1) {
         if (!var13) {
            return;
         }

         var13 = false;
      }

      boolean var2 = var13;

      try {
         label81: {
            JsonObject var3 = JsonParser.parseString(Files.readString(this.l)).getAsJsonObject();
            int var4 = 0;

            for (Entry var6 : var3.getAsJsonObject(a(2216, -7373)).entrySet()) {
               ArrayList var7 = new ArrayList();
               if (var1) {
                  break label81;
               }

               Object var14 = var6.getValue();

               label68:
               while (true) {
                  Iterator var8 = ((JsonElement)var14).getAsJsonArray().iterator();

                  while (true) {
                     if (!var8.hasNext()) {
                        break label68;
                     }

                     var14 = var8.next();
                     if (var1) {
                        break;
                     }

                     JsonElement var9 = (JsonElement)var14;

                     try {
                        var7.add(G(var9.getAsJsonObject()));
                     } catch (RuntimeException var11) {
                        var2 = true;
                     }

                     if (var1) {
                        break label68;
                     }
                  }
               }

               int var15 = (com.larpclient.DecompiledValues.integer(var7.isEmpty()));
               if (!var1) {
                  if (var15 == 0) {
                     this.L.put((String)var6.getKey(), var7);
                  }

                  var15 = var4 + var7.size();
               }

               var4 = var15;
               if (var1) {
                  break;
               }
            }

            gw.C(a(2239, -20203), a(2233, -19716), var4, this.L.size());
         }
      } catch (IOException | RuntimeException var12) {
         var2 = true;
         this.L.clear();
         gw.F(a(2239, -20203), a(2232, 20331), var12);
      }

      if (var2) {
         this.V();
      }
   }

   private void V() {
      Path var1 = this.l.resolveSibling(this.l.getFileName() + ".invalid-" + System.currentTimeMillis());

      try {
         Files.copy(this.l, var1);
         gw.b(a(2239, -20203), a(2218, 1530), var1);
      } catch (IOException | RuntimeException var3) {
         gw.F(a(2239, -20203), a(2237, 4854), var3);
      }
   }

   private static af G(JsonObject var0) {
      return new af(
         var0.get(a(2219, 6261)).getAsString(),
         var0.get(a(2226, -28611)).getAsString(),
         var0.get("x").getAsInt(),
         var0.get("y").getAsInt(),
         var0.get("z").getAsInt(),
         var0.get(a(2224, -21827)).getAsString(),
         var0.get(a(2215, 17712)).getAsInt(),
         !var0.has(a(2220, 21802)) || var0.get(a(2223, 23791)).getAsBoolean()
      );
   }

   private static JsonObject z(af var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty(a(2230, 5689), var0.id());
      var1.addProperty(a(2235, -5292), var0.name());
      var1.addProperty("x", var0.x());
      var1.addProperty("y", var0.y());
      var1.addProperty("z", var0.z());
      var1.addProperty(a(2231, 2803), var0.dimension());
      var1.addProperty(a(2221, -25939), var0.color());
      var1.addProperty(a(2223, 23791), var0.visible());
      return var1;
   }

   private void Y() {
      boolean var10000 = ge.T;
      JsonObject var2 = new JsonObject();
      boolean var1 = var10000;

      label38:
      for (Entry var4 : this.L.entrySet()) {
         JsonArray var5 = new JsonArray();
         Object var10 = var4.getValue();

         label36:
         while (true) {
            for (af var7 : (List)var10) {
               var10 = var5;
               if (var1) {
                  continue label36;
               }

               var5.add(z(var7));
               if (var1) {
                  break;
               }
            }

            var2.add((String)var4.getKey(), var5);
            if (var1) {
               break label38;
            }
            break;
         }
      }

      JsonObject var9 = new JsonObject();
      var9.addProperty(a(2217, 14720), 1);
      var9.add(a(2234, 20044), var2);

      try {
         this.S(T.toJson(var9));
         this.k = "";
      } catch (IOException | RuntimeException var8) {
         this.k = a(2229, 8488);
         gw.F(a(2222, -7028), a(2238, -822), var8);
      }
   }

   private void S(String var1) throws IOException {
      Files.createDirectories(this.l.getParent());
      Path var2 = Files.createTempFile(this.l.getParent(), a(2227, -20439), a(2228, -27608));

      try {
         Files.writeString(var2, var1);

         try {
            Files.move(var2, this.l, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var2, this.l, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var2);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
