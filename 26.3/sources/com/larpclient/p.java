package com.larpclient;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.resources.Identifier;

public final class p {
   public static final String z = "Empty";
   private static  String E;
   public static final int t = 192;
   public static final String f = "cash_fans";
   public static final String e = "ak47";
   public static  List<p.a> u;
   private static Map<String, k9> G;
   private static  String[] a;
   private static  String[] b;

   private p() {
   }

   public static String[] p$String() {
      String[] var1 = new String[u.size() + 1];
      var1[0] = "Empty";
      int var2 = 0;
      boolean var0 = k9.p;

      String[] var10000;
      while (true) {
         if (var2 < u.size()) {
            var10000 = var1;
            if (var0) {
               break;
            }

            var1[var2 + 1] = u.get(var2).label();
            var2++;
            if (!var0) {
               continue;
            }
         }

         var10000 = var1;
         break;
      }

      return var10000;
   }

   public static p.a H(String var0) {
      p.a var4 = null;
      boolean var10000 = k9.p;
      Iterator var2 = u.iterator();
      boolean var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            p.a var3 = (p.a)var2.next();
            var4 = var3;
            if (var1) {
               break;
            }

            if (var3.label().equals(var0)) {
               var4 = var3;
               break;
            }

            if (!var1) {
               continue;
            }
         }

         return null;
      }

      return var4;
   }

   public static k9 x(p.a var0) {
      boolean var10000 = k9.p;
      k9 var2 = G.get(var0.label());
      boolean var1 = var10000;
      k9 var9 = var2;
      if (!var1) {
         if (var2 == null) {
            try {
               InputStream var3 = p.class.getResourceAsStream("/assets/larp-client/emotes/" + var0.file());

               k9 var5;
               try {
                  if (var3 == null) {
                     throw new IllegalStateException("missing /assets/larp-client/emotes/" + var0.file());
                  }

                  k9 var4 = k9.i(new InputStreamReader(var3, StandardCharsets.UTF_8), var0.loop());
                  gw.a("Emotes", "Loaded {} by {}: ticks {}..{}, loop={} from {}, ignored={}", var0.label(), var4.M, var4.d, var4.L, var4.r, var4.t, var4.s());
                  G.put(var0.label(), var4);
                  var5 = var4;
               } catch (Throwable var7) {
                  if (!var1 && var3 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var6) {
                        var7.addSuppressed(var6);
                     }
                  }

                  throw var7;
               }

               InputStream var10 = var3;
               if (!var1) {
                  if (var3 == null) {
                     return var5;
                  }

                  var10 = var3;
               }

               var10.close();
               return var5;
            } catch (Exception var8) {
               gw.F("Emotes", "Could not load bundled emote " + var0.label() + "; slot stays unavailable", var8);
               return null;
            }
         }

         var9 = var2;
      }

      return var9;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record a(String label, String file, k9.n loop, String prop) {
      private static  String[] a;
      private static  String[] b;

      public a(String var1, String var2, k9.n var3) {
         this(var1, var2, var3, null);
      }

      public boolean handProp() {
         boolean var1 = k9.p;
         boolean var10000 = a(-24995, 23130).equals(this.prop);
         if (!var1) {
            if (!var10000) {
               var10000 = "ak47".equals(this.prop);
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      }

      public Identifier icon() {
         return Identifier.fromNamespaceAndPath("larp-client", "textures/gui/emotes/" + this.file.replace(".json", ".png"));
      }

      public Identifier music() {
         return Identifier.fromNamespaceAndPath("larp-client", "emote." + this.file.replace(".json", ""));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
