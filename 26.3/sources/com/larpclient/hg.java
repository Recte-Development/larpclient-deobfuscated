package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public final class hg {
   private static  ArrayDeque<String> m;
   private static String t;
   private static  Set<String> z;
   private static  Pattern E;
   private static  String[] a;
   private static  String[] b;

   public static String q(String var0) {
      return var0 == null ? "" : E.matcher(var0).replaceAll("[redacted]").replaceAll("(?:[A-Za-z]:\\\\|/home/|/Users/)[^\\s\"']+", "[path]").replace('§', ' ');
   }

   public static synchronized void m(String var0, hg.l var1) {
      C(var0, var1.name());
   }

   public static synchronized void L(String var0, String var1, Throwable var2) {
      if (z.contains(var0)) {
         C(var0, var1 + " event");
         if (var2 != null) {
            t = "[Larp/" + var0 + "] " + var2.getClass().getSimpleName();
         }
      }
   }

   private static void C(String var0, String var1) {
      if (z.contains(var0)) {
         if (m.size() == 80) {
            m.removeFirst();
         }

         m.addLast("[Larp/" + var0 + "] " + var1);
      }
   }

   public static synchronized String m() {
      return String.join("\n", m);
   }

   public static synchronized String T() {
      return t;
   }

   public static JsonObject K(String var0, String var1, String var2, String var3, List<String> var4) {
      int var5 = rd.E;
      String var10000 = var0;
      if (var5 == 0) {
         var0 = q(var0).trim();
         var1 = q(var1).trim();
         if (var0.isEmpty()) {
            throw new IllegalArgumentException("Enter a title (1\u2013120 characters) and description (10\u20134000 characters).");
         }

         var10000 = var0;
      }

      int var9 = var10000.length();
      if (var5 == 0) {
         if (var9 > 120) {
            throw new IllegalArgumentException("Enter a title (1\u2013120 characters) and description (10\u20134000 characters).");
         }

         var9 = var1.length();
      }

      if (var5 == 0) {
         if (var9 < 10) {
            throw new IllegalArgumentException("Enter a title (1\u2013120 characters) and description (10\u20134000 characters).");
         }

         var9 = var1.length();
      }

      if (var9 <= 4000) {
         JsonObject var6;
         String var10001;
         String var10002;
         label74: {
            var6 = new JsonObject();
            var6.addProperty("title", var0);
            var6.addProperty("description", var1);
            var6.addProperty("minecraftVersion", rd.V);
            var6.addProperty("larpVersion", rd.p);
            var6.addProperty("fabricVersion", q(var2));
            var10001 = "operatingSystem";
            var10002 = var3;
            String var10003 = "Windows";
            if (var5 == 0) {
               if (var3.contains(var10003)) {
                  var10002 = "Windows";
                  break label74;
               }

               var10002 = var3;
               var10003 = "Mac";
            }

            if (var5 == 0) {
               if (var10002.contains(var10003)) {
                  var10002 = "macOS";
                  break label74;
               }

               var10002 = var3;
               if (var5 != 0) {
                  break label74;
               }

               var10003 = "Linux";
            }

            var10002 = var10002.contains(var10003) ? "Linux" : "Other";
         }

         var6.addProperty(var10001, var10002);
         JsonArray var7 = new JsonArray();
         var4.stream().sorted().limit(200L).filter(var0x -> var0x.matches("[A-Za-z0-9][A-Za-z0-9 _.-]{0,63}")).forEach(var7::add);
         var6.add("enabledModules", var7);
         var6.addProperty("logs", m());
         JsonObject var10 = var6;
         if (var5 == 0) {
            var6.addProperty("exception", T());
            if (var6.toString().getBytes(StandardCharsets.UTF_8).length > 32768) {
               throw new h9(413, "REQUEST_TOO_LARGE");
            }

            var10 = var6;
         }

         if (Module.Z) {
            rd.E = ++var5;
         }

         return var10;
      } else {
         throw new IllegalArgumentException("Enter a title (1\u2013120 characters) and description (10\u20134000 characters).");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum l {
      N(),
      h(),
      n(),
      t(),
      g(),
      J();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
