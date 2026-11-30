package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class kd {
   private static  String[] a;
   private static  String[] b;

   public static String W(JsonObject var0, String var1) {
      int var10000 = rd.E;
      String var3 = h7.w(var0, var1, 128);
      int var2 = var10000;
      String var4 = var3;
      if (var2 == 0) {
         if (!var3.matches("[A-Za-z0-9_-]{1,128}")) {
            throw h9.m();
         }

         var4 = var3;
      }

      return var4;
   }

   public static String B(String var0) {
      int var1 = rd.E;
      String var10000 = var0.trim().toUpperCase(Locale.ROOT);
      if (var1 == 0) {
         var0 = var10000;
         if (!var0.matches("(?:LARP-)?[A-F0-9]{16}")) {
            throw new IllegalArgumentException("Enter a LARP share code with 16 hexadecimal characters.");
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.startsWith("LARP-")) {
            return var0;
         }

         var10000 = var0;
      }

      return "LARP-" + var10000;
   }

   public static String O(JsonObject var0) {
      int var10000 = rd.E;
      String var2 = h7.w(var0, "shareCode", 21);
      int var1 = var10000;
      String var3 = var2;
      if (var1 == 0) {
         if (!var2.matches("LARP-[A-F0-9]{16}")) {
            throw h9.m();
         }

         var3 = var2;
      }

      return var3;
   }

   public static String e(JsonObject var0) {
      int var10000 = rd.E;
      String var2 = h7.w(var0, "id", 16);
      int var1 = var10000;
      String var3 = var2;
      if (var1 == 0) {
         if (!var2.matches("LRP-[A-F0-9]{12}")) {
            throw h9.m();
         }

         var3 = var2;
      }

      return var3;
   }

   public static String G(JsonObject var0) {
      int var4;
      var4 = rd.E;
      String var2 = h7.N(var0.get("marketplaceState"), "private", "submitted", "approved", "rejected", "removed");
      int var1 = var4;
      byte var3 = -1;
      var4 = var2.hashCode();
      label51:
      if (var1 == 0) {
         switch (var4) {
            case -314497661:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("private")));
               if (var1 != 0) {
                  break label51;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case 348678395:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("submitted")));
               if (var1 != 0) {
                  break label51;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 == 0) {
                  break;
               }
            case 1185244855:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("approved")));
               if (var1 != 0) {
                  break label51;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 == 0) {
                  break;
               }
            case -608496514:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("rejected")));
               if (var1 != 0) {
                  break label51;
               }

               if (var4 != 0) {
                  var3 = 3;
               }
         }

         var4 = var3;
      }
      return switch (var4) {
         case 0 -> "Private (unlisted)";
         case 1 -> "Pending review";
         case 2 -> "Approved";
         case 3 -> "Rejected";
         default -> "Removed";
      };
   }

   public static boolean M(JsonObject var0) {
      int var1 = rd.E;
      JsonObject var10000 = var0;
      String var10001 = "discordSharing";
      if (var1 == 0) {
         if (!var0.has(var10001)) {
            return false;
         }

         var10000 = var0;
         var10001 = "discordSharing";
      }

      boolean var2 = h7.k(var10000.get(var10001));
      return var1 != 0 ? var2 : var2;
   }

   public static String U(JsonObject var0) {
      int var1 = rd.E;
      Object var10000 = var0;
      if (var1 == 0) {
         if (!M(var0)) {
            return "";
         }

         var10000 = var0.get("marketplaceState");
      }

      String var2 = h7.N((JsonElement)var10000, "private", "submitted", "approved", "rejected", "removed");
      String var3 = var2;
      if (var1 == 0) {
         var3 = var2.equals("removed") ? "Taken off Discord by staff" : "Posted in Discord";
      }

      return var3;
   }

   public static List<JsonObject> L(JsonObject var0, boolean var1) {
      int var2 = rd.E;
      JsonObject var10000 = var0;
      String var10001 = "items";
      if (var2 == 0) {
         if (!var0.has(var10001)) {
            throw h9.m();
         }

         var10000 = var0;
         var10001 = "items";
      }

      if (var2 == 0) {
         if (!var10000.get(var10001).isJsonArray()) {
            throw h9.m();
         }

         var10000 = var0;
         var10001 = "items";
      }

      if (var10000.getAsJsonArray(var10001).size() <= 100) {
         ArrayList var3 = new ArrayList();

         for (JsonElement var5 : var0.getAsJsonArray("items")) {
            JsonObject var6 = h7.L(var5);
            W(var6, "id");
            if (var2 == 0) {
               W(var6, "revision");
               h7.r(h7.w(var6, "name", 32));
               h7.w(var6, "updatedAt", 40);
               if (!var1) {
                  O(var6);
                  G(var6);
                  h7.w(var6, "rejectionReason", 500);
                  U(var6);
               }

               var3.add(var6.deepCopy());
            }

            if (var2 != 0) {
               break;
            }
         }

         return List.copyOf(var3);
      } else {
         throw h9.m();
      }
   }

   public static kd.d b(JsonObject var0) {

      boolean var15 = false;
      String var17 = null;
      int var18 = 0;
      int var1 = rd.E;

      try {
         String var2;
         JsonObject var13;
         String var10001;
         label171: {
            var2 = h7.w(var0, "version", 40);
            boolean var10000 = var2.matches("[A-Za-z0-9][A-Za-z0-9.+_-]*");
            if (var1 == 0) {
               if (!var10000) {
                  throw h9.m();
               }

               var13 = var0;
               var10001 = "updateAvailable";
               if (var1 != 0) {
                  break label171;
               }

               var10000 = var0.has(var10001);
            }

            if (!var10000) {
               throw h9.m();
            }

            var13 = var0;
            var10001 = "updateAvailable";
         }

         label159: {
            JsonElement var14 = var13.get(var10001);
            if (var1 == 0) {
               if (var14.isJsonNull()) {
                  var15 = null;
                  break label159;
               }

               var14 = var0.get("updateAvailable");
            }

            var15 = h7.k(var14);
         }

         Boolean var3;
         label173: {
            label174: {
               var3 = var15;
               boolean var16 = Boolean.TRUE.equals(var3);
               if (var1 == 0) {
                  if (!var16) {
                     break label173;
                  }

                  var17 = var2;
                  if (var1 != 0) {
                     break label174;
                  }

                  var16 = var2.matches("\\d+(?:\\.\\d+){0,3}");
               }

               if (!var16) {
                  break label173;
               }

               var17 = rd.p;
            }

            if (var1 == 0) {
               if (!var17.matches("\\d+(?:\\.\\d+){0,3}")) {
                  break label173;
               }

               var17 = var2;
            }

            String[] var4 = var17.split("\\.");
            String[] var5 = rd.p.split("\\.");
            int var6 = 0;
            int var7 = 0;

            label135: {
               while (var7 < Math.max(var4.length, var5.length)) {
                  var18 = var6;
                  if (var1 != 0 || var1 != 0) {
                     break label135;
                  }

                  if (var6 != 0) {
                     break;
                  }

                  var6 = new BigInteger(var7 < var4.length ? var4[var7] : "0").compareTo(new BigInteger(var7 < var5.length ? var5[var7] : "0"));
                  var7++;
                  if (var1 != 0) {
                     Module.Z = !Module.Z;
                     break;
                  }
               }

               var18 = var6;
            }

            if (var1 == 0) {
               if (var18 > 0) {
                  break label173;
               }

               var18 = 0;
            }

            var3 = Boolean.valueOf((var18 != 0));
         }

         ArrayList var9;
         label178: {
            label179: {
               var9 = new ArrayList();
               boolean var19 = var9.add("Larp " + var2 + " — " + h7.w(var0, "title", 120));
               if (var1 == 0) {
                  label180: {
                     var9.add(
                        h7.w(var0, "releaseDate", 10)
                           + " / Minecraft "
                           + h7.w(var0, "minecraftVersion", 40)
                           + " / "
                           + h7.N(var0.get("status"), "stable", "beta", "experimental")
                     );
                     var9.add(h7.w(var0, "summary", 500));
                     if (var0.has("notice")) {
                        var13 = var0;
                        var10001 = "notice";
                        if (var1 != 0) {
                           break label180;
                        }

                        if (!var0.get(var10001).isJsonNull()) {
                           var9.add(h7.w(var0, "notice", 1000));
                        }
                     }

                     var13 = var0;
                     if (var1 != 0) {
                        break label179;
                     }

                     var10001 = "notes";
                  }

                  var19 = var13.has(var10001);
               }

               if (!var19) {
                  throw h9.m();
               }

               var13 = var0;
               var10001 = "notes";
               if (var1 != 0) {
                  break label178;
               }

               var13 = var0.get(var10001);
            }

            if (!var13.isJsonArray()) {
               throw h9.m();
            }

            var13 = var0;
            var10001 = "notes";
         }

         if (var1 == 0) {
            if (var13.getAsJsonArray(var10001).size() > 100) {
               throw h9.m();
            }

            var13 = var0;
            var10001 = "notes";
         }

         for (JsonElement var11 : var13.getAsJsonArray(var10001)) {
            JsonObject var12 = h7.L(var11);
            var9.add(
               h7.N(var12.get("category"), "Added", "Changed", "Fixed", "Visuals", "Performance", "Notes")
                  + ": "
                  + h7.w(var12, "text", 2000)
            );
            if (var1 != 0) {
               break;
            }
         }

         return new kd.d(var2, var3, List.copyOf(var9));
      } catch (RuntimeException var8) {
         throw h9.m();
      }
   }

   public static kd.w g(JsonObject var0) {
      int var1 = rd.E;

      try {
         String var2;
         JsonObject var11;
         String var10001;
         label66: {
            var2 = h7.N(var0.get("state"), "Operational", "Degraded", "Unavailable");
            var11 = var0;
            if (var1 == 0) {
               if (!var0.has("services")) {
                  throw h9.m();
               }

               var11 = var0;
               var10001 = "services";
               if (var1 != 0) {
                  break label66;
               }

               var11 = var0.get(var10001);
            }

            if (!var11.isJsonArray()) {
               throw h9.m();
            }

            var11 = var0;
            var10001 = "services";
         }

         int var12 = var11.getAsJsonArray(var10001).size();
         if (var1 == 0) {
            if (var12 > 20) {
               throw h9.m();
            }

            var12 = 0;
         }

         int var3 = var12;
         ArrayList var4 = new ArrayList();

         for (JsonElement var6 : var0.getAsJsonArray("services")) {
            JsonObject var7 = h7.L(var6);
            String var8 = W(var7, "id");
            String var9 = h7.N(var7.get("state"), "Operational", "Degraded", "Unavailable");
            label40:
            if (var1 == 0) {
               if (Set.of("authentication", "client-session").contains(var8)) {
                  boolean var13 = var9.equals("Operational");
                  if (var1 != 0) {
                     break label40;
                  }

                  if (!var13) {
                     var3 = 1;
                  }
               }

               var4.add(h7.w(var7, "name", 120) + ": " + var9);
            }

            if (var1 != 0) {
               break;
            }
         }

         return com.larpclient.DecompiledValues.bool(new kd.w(var2, (var3 != 0), List.copyOf(var4)));
      } catch (RuntimeException var10) {
         throw h9.m();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record d(String version, Boolean updateAvailable, List<String> lines) {
   }

   public record w(String state, boolean authIssue, List<String> lines) {
   }
}
