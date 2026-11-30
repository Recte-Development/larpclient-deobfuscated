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
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

public final class a9 {
   public static final int I = 256;
   private static final int H = 1;
   private static  Gson w;
   private final Path M;
   private final Map<String, List<pw>> W = new LinkedHashMap<>();
   private boolean K;
   private String S = "";
   private static  String[] a;
   private static  String[] b;

   public a9(Path var1) {
      this.M = var1;
   }

   public List<pw> z(String var1) {
      this.J();
      return List.copyOf(this.W.getOrDefault(var1, List.of()));
   }

   public Optional<pw> r(String var1, int var2) {
      this.J();
      return this.W.getOrDefault(var1, List.of()).stream().filter(var1x -> {
         boolean var2x = s2.Q;
         int var10000 = var1x.mapId();
         if (!var2x) {
            var10000 = var10000 == var2 ? 1 : 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }).findFirst();
   }

   public void f(String var1, pw var2) {
      List var7 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(s2.Q));
      this.J();
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);
      List var4 = this.W.computeIfAbsent(var1, var0 -> new ArrayList<>());
      int var5 = 0;

      label38: {
         label42: {
            while (true) {
               if (var5 < var4.size()) {
                  if (var3) {
                     break label38;
                  }

                  var10000 = ((pw)var4.get(var5)).mapId();
                  if (var3) {
                     break;
                  }

                  if (var10000 == var2.mapId()) {
                     var4.set(var5, var2);
                     break label38;
                  }

                  var5++;
                  if (!var3) {
                     continue;
                  }
               }

               var7 = var4;
               if (var3) {
                  break label42;
               }

               var10000 = var4.size();
               break;
            }

            if (var10000 >= 256) {
               throw new IllegalArgumentException("This server already has 256 maparts");
            }

            var7 = var4;
         }

         var7.add(var2);
         this.P();
         return;
      }

      this.P();
   }

   public boolean j(String var1, int var2) {
      boolean var10000 = s2.Q;
      this.J();
      boolean var3 = var10000;
      List var4 = this.W.get(var1);
      List var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      if (!var3) {
         if (!var5.removeIf(var1x -> {
            boolean var2x = s2.Q;
            int var10000x = var1x.mapId();
            if (!var2x) {
               var10000x = var10000x == var2 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000x);
         })) {
            return false;
         }

         var5 = var4;
      }

      var10000 = var5.isEmpty();
      if (!var3) {
         if (var10000) {
            this.W.remove(var1);
         }

         this.P();
         var10000 = true;
      }

      return var10000;
   }

   public String F() {
      return this.S;
   }

   private void J() {
      int var16 = 0;
      boolean var1 = s2.Q;
      a9 var10000 = this;
      if (!var1) {
         if (this.K) {
            return;
         }

         this.K = true;
         var10000 = this;
      }

      byte var14 = (byte)(com.larpclient.DecompiledValues.byteValue(Files.exists(var10000.M)));
      if (!var1) {
         if (var14 == 0) {
            return;
         }

         var14 = 0;
      }

      int var2 = var14;

      try {
         label97: {
            JsonObject var3 = JsonParser.parseString(Files.readString(this.M)).getAsJsonObject();
            int var4 = 0;

            for (Entry var6 : var3.getAsJsonObject("worlds").entrySet()) {
               ArrayList var7 = new ArrayList();
               if (var1) {
                  break label97;
               }

               HashSet var8 = new HashSet();
               Object var15 = var6.getValue();

               label84:
               while (true) {
                  Iterator var9 = ((JsonElement)var15).getAsJsonArray().iterator();

                  while (true) {
                     if (!var9.hasNext()) {
                        break label84;
                     }

                     JsonElement var10 = (JsonElement)var9.next();

                     try {
                        label100: {
                           pw var11 = P(var10.getAsJsonObject());
                           var15 = var8;
                           if (var1) {
                              break;
                           }

                           var16 = (var8.add(var11.mapId()) ? 1 : 0);
                           label76:
                           if (!var1) {
                              if (var16 != 0) {
                                 var16 = var7.size();
                                 if (var1) {
                                    break label76;
                                 }

                                 if (var16 < 256) {
                                    var7.add(var11);
                                    if (!var1) {
                                       break label100;
                                    }
                                 }
                              }

                              var16 = 1;
                           }

                           var2 = var16;
                        }
                     } catch (RuntimeException var12) {
                        var2 = 1;
                     }

                     if (var1) {
                        break label84;
                     }
                  }
               }

               int var17 = (com.larpclient.DecompiledValues.integer(var7.isEmpty()));
               if (!var1) {
                  if (var17 == 0) {
                     this.W.put((String)var6.getKey(), var7);
                  }

                  var17 = var4 + var7.size();
               }

               var4 = var17;
               if (var1) {
                  break;
               }
            }

            gw.C("Maparts", "Loaded {} maparts for {} servers and worlds", var4, this.W.size());
         }
      } catch (IOException | RuntimeException var13) {
         var2 = 1;
         this.W.clear();
         gw.F("Maparts", "Mapart file could not be read; starting empty", var13);
      }

      if (var2 != 0) {
         this.u();
      }
   }

   private void u() {
      Path var1 = this.M.resolveSibling(this.M.getFileName() + ".invalid-" + System.currentTimeMillis());

      try {
         Files.copy(this.M, var1);
         gw.b("Maparts", "Damaged mapart data preserved at {}", var1);
      } catch (IOException | RuntimeException var3) {
         gw.F("Maparts", "Could not preserve the damaged mapart file", var3);
      }
   }

   private static pw P(JsonObject var0) {
      return new pw(
         var0.get("map").getAsInt(),
         var0.get("image").getAsString(),
         var0.has("fit") ? var0.get("fit").getAsString() : h1.a.x.J,
         !var0.has("visible") || var0.get("visible").getAsBoolean()
      );
   }

   private static JsonObject B(pw var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("map", var0.mapId());
      var1.addProperty("image", var0.image());
      var1.addProperty("fit", var0.fit());
      var1.addProperty("visible", var0.visible());
      return var1;
   }

   private void P() {
      boolean var10000 = s2.Q;
      JsonObject var2 = new JsonObject();
      Iterator var3 = this.W.entrySet().iterator();
      boolean var1 = var10000;

      label38:
      while (true) {
         Iterator var10 = var3;

         label36:
         while (true) {
            if (!var10.hasNext()) {
               break label38;
            }

            Entry var4 = (Entry)var3.next();
            JsonArray var5 = new JsonArray();
            Iterator var6 = ((List)var4.getValue()).iterator();

            while (var6.hasNext()) {
               var10 = var6;
               if (var1) {
                  continue label36;
               }

               pw var7 = (pw)var6.next();
               var5.add(B(var7));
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
      var9.addProperty("version", 1);
      var9.add("worlds", var2);

      try {
         this.A(w.toJson(var9));
         this.S = "";
      } catch (IOException | RuntimeException var8) {
         this.S = "Could not save maparts; see the log.";
         gw.F("Maparts", "Mapart save failed", var8);
      }
   }

   private void A(String var1) throws IOException {
      Files.createDirectories(this.M.getParent());
      Path var2 = Files.createTempFile(this.M.getParent(), "maparts-", ".tmp");

      try {
         Files.writeString(var2, var1);

         try {
            Files.move(var2, this.M, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var2, this.M, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var2);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
