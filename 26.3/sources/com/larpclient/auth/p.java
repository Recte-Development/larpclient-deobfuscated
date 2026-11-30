package com.larpclient.auth;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.module.Module;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class p {
   public static final long a = 600L;
   private static  String[] b;
   private static  String[] c;

   private p() {
   }

   public static p.z N(boolean var0, String var1, String var2, String var3, l var4, long var5) throws IOException {
      String var8 = com.larp.z.R();
      boolean var10000 = l.v;
      long var9 = System.nanoTime();
      boolean var7 = var10000;
      String var10007 = var8;
      if (!var7) {
         var10007 = var8.isEmpty() ? "" : com.larp.z.o();
      }

      return D(var0, var1, var2, var3, var4, var5, var8, var10007, com.larp.z.Q(), var9);
   }

   static p.z w(boolean var0, String var1, String var2, String var3, l var4, long var5, String var7) throws IOException {
      boolean var10000 = l.v;
      long var9 = System.nanoTime();
      boolean var8 = var10000;
      String var10007 = var7;
      if (!var8) {
         var10007 = var7.isEmpty() ? "" : com.larp.z.o();
      }

      byte var10008 = (byte)(com.larpclient.DecompiledValues.byteValue(var7.isEmpty()));
      if (!var8) {
         var10008 = (byte)(var10008 != 0 ? 1 : 3);
      }

      return D(var0, var1, var2, var3, var4, var5, var7, var10007, var10008, var9);
   }

   static p.z a(boolean var0, String var1, String var2, String var3, l var4, long var5, String var7, String var8) throws IOException {
      boolean var9 = l.v;
      byte var10008 = (byte)(com.larpclient.DecompiledValues.byteValue(var7.isEmpty()));
      if (!var9) {
         var10008 = (byte)(var10008 != 0 ? 1 : 3);
      }

      return D(var0, var1, var2, var3, var4, var5, var7, var8, var10008, System.nanoTime());
   }

   static p.z D(boolean var0, String var1, String var2, String var3, l var4, long var5, String var7, String var8, int var9, long var10) throws IOException {
      boolean var12;
      String var10000;
      var12 = l.v;
      var10000 = var7;
      label84:
      if (!var12) {
         if (!var7.isEmpty()) {
            var10000 = var7;
            if (var12) {
               break label84;
            }

            if (!var7.matches(a(-32530, 24926))) {
               throw new IOException(a(-32533, 13173));
            }
         }

         var10000 = var7;
      }

      boolean var17 = h(var10000, var9);
      if (!var12) {
         if (!var17) {
            throw new IOException(a(-32531, 22093));
         }

         var17 = var0;
      }

      String var13 = var17 ? a(-32537, 572) : a(-32562, 9234);
      String var14 = l.y();
      JsonObject var15 = h.L(var0 ? a(-32551, 18073) : a(-32571, 10697), var1, var2, var3);
      var15.addProperty(a(-32549, -23535), var9);
      var10000 = var7;
      if (!var12) {
         if (!var7.isEmpty()) {
            var15.addProperty(a(-32558, 14652), var7);
         }

         var10000 = var7;
      }

      label72:
      if (!var12) {
         if (!var10000.isEmpty()) {
            var10000 = var8;
            if (!var12) {
               if (var8 == null) {
                  throw new IOException(a(-32556, -11030));
               }

               var10000 = var8;
            }

            if (var12) {
               break label72;
            }

            if (!var10000.matches(a(-32536, 9818))) {
               throw new IOException(a(-32556, -11030));
            }
         }

         var10000 = var7;
      }

      if (!var12) {
         if (!var10000.isEmpty()) {
            var15.addProperty(a(-32554, -7683), var8);
         }

         var15.addProperty(a(-32555, 8154), var14);
         var15.addProperty(a(-32552, 13926), var4.G());
         var15.addProperty(a(-32545, 23970), var5);
         var10000 = K(var9, var13, var1, var2, var3, var14, var4.G(), var5, var7);
      }

      String var16 = var10000;
      if (!var12) {
         if (!var7.isEmpty()) {
            var16 = var16 + "\n" + var8;
         }

         var15.addProperty(a(-32540, 295), var4.G(var16));
      }

      return new p.z(var15, var14, var4.j(), var13, var2, var3, var7, var9, var10);
   }

   static String o(String var0, String var1, String var2, String var3, String var4, String var5, long var6) {
      return w(var0, var1, var2, var3, var4, var5, var6, "");
   }

   static String w(String var0, String var1, String var2, String var3, String var4, String var5, long var6, String var8) {
      boolean var9 = l.v;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var8.isEmpty()));
      if (!var9) {
         var10000 = (byte)(var10000 != 0 ? 1 : 2);
      }

      return K(var10000, var0, var1, var2, var3, var4, var5, var6, var8);
   }

   private static String K(int var0, String var1, String var2, String var3, String var4, String var5, String var6, long var7, String var9) {
      boolean var10000 = l.v;
      String var11 = String.join("\n", "larp-auth-v" + var0, var1, l.N(var2), var3, var4.toLowerCase(Locale.ROOT), var5, var6, Long.toString(var7));
      boolean var10 = var10000;
      String var12 = var9;
      if (!var10) {
         if (var9.isEmpty()) {
            return var11;
         }

         var12 = var11;
      }

      return var12 + "\n" + var9;
   }

   private static boolean h(String var0, int var1) {
      boolean var2 = l.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(var0.isEmpty()));
      if (!var2) {
         if (var10000 != 0) {
            var10000 = var1;
            if (!var2) {
               var10000 = var1 == 1 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000);
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 != 3) {
            if (var2) {
               return com.larpclient.DecompiledValues.bool(var1);
            }

            if (var1 != 4) {
               return false;
            }
         }

         var10000 = 1;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public static p.o K(h.u var0, p.z var1, String var2, long var3, long var5) throws IOException {
      return R(var0.grant(), var1, var2, var3, var5, X());
   }

   static p.o R(String var0, p.z var1, String var2, long var3, long var5, Map<String, PublicKey> var7) throws IOException {
      java.lang.String var40 = null;
      long var29 = 0;
      JsonObject var31 = null;
      JsonObject var33 = null;
      String var34 = null;
      JsonObject var35 = null;
      boolean var8 = l.v;

      p.o var38;
      try {
         JsonObject var12;
         long var13;
         long var15;
         int var17;
         int var18;
         label352: {
            String var10000 = var0;
            if (!var8) {
               if (var0.length() > 4096) {
                  throw new GeneralSecurityException();
               }

               var10000 = var0;
            }

            String[] var9 = var10000.split(a(-32573, -2846), -1);
            Object var26 = var9;
            if (!var8) {
               if (var9.length != 3) {
                  throw new GeneralSecurityException();
               }

               var26 = var9;
            }

            if (!var8) {
               if (!((Object[])var26)[0].matches(a(-32547, -725))) {
                  throw new GeneralSecurityException();
               }

               var26 = var7.get(var9[0]);
            }

            PublicKey var10 = (PublicKey)var26;
            if (var10 == null) {
               throw new GeneralSecurityException();
            }

            Signature var11 = Signature.getInstance(a(-32560, 20889));
            var11.initVerify(var10);
            var11.update((var9[0] + "." + var9[1]).getBytes(StandardCharsets.UTF_8));
            if (!var11.verify(l.N$B(var9[2]))) {
               throw new GeneralSecurityException();
            }

            var12 = JsonParser.parseString(new String(l.N(var9[1]), StandardCharsets.UTF_8)).getAsJsonObject();
            var13 = B(var12, a(-32557, -24932));
            var15 = B(var12, a(-32550, 3814));
            var17 = var1.protectionVersion();
            int var27 = (com.larpclient.DecompiledValues.integer(h(var1.release(), var17)));
            if (!var8) {
               if (var27 == 0) {
                  throw new GeneralSecurityException();
               }

               var27 = var17;
            }

            if (!var8) {
               var27 = var27 != 1 ? 1 : 0;
            }

            label302: {
               var18 = var27;
               var27 = var18;
               if (!var8) {
                  long var10001;
                  label303: {
                     if (var18 == 0) {
                        var29 = var13;
                        if (!var8) {
                           if (var13 > var3 + 30L) {
                              throw new GeneralSecurityException();
                           }

                           var29 = var13;
                        }

                        var10001 = var3 - 60L;
                        if (!var8) {
                           if (var29 < var10001) {
                              throw new GeneralSecurityException();
                           }

                           var29 = var15;
                           var10001 = var3;
                        }

                        if (var8) {
                           break label303;
                        }

                        if (var29 <= var10001) {
                           throw new GeneralSecurityException();
                        }
                     }

                     var29 = var13;
                     if (var8) {
                        break label302;
                     }

                     var10001 = 1L;
                  }

                  long var45;
                  var27 = (var45 = var29 - var10001) == 0L ? 0 : (var45 < 0L ? -1 : 1);
               }

               if (var27 < 0) {
                  throw new GeneralSecurityException();
               }

               var29 = var15;
            }

            long var39 = var13;
            if (!var8) {
               if (var29 <= var13) {
                  throw new GeneralSecurityException();
               }

               var29 = var15 - var13;
               var39 = 600L;
            }

            label305: {
               long var46;
               var27 = (var46 = var29 - var39) == 0L ? 0 : (var46 < 0L ? -1 : 1);
               if (!var8) {
                  if (var27 > 0) {
                     throw new GeneralSecurityException();
                  }

                  var31 = var12;
                  if (var8) {
                     break label305;
                  }

                  var27 = (com.larpclient.DecompiledValues.integer(i(var12, a(-32564, 23374)).equals(a(-32534, -17445))));
               }

               if (var27 == 0) {
                  throw new GeneralSecurityException();
               }

               var31 = var12;
            }

            if (!var8) {
               if (!i(var31, a(-32553, -13832)).equals(a(-32529, 23655))) {
                  throw new GeneralSecurityException();
               }

               var31 = var12;
            }

            label307: {
               String var32 = i(var31, a(-32576, -14014));
               if (!var8) {
                  if (var32.isBlank()) {
                     throw new GeneralSecurityException();
                  }

                  var33 = var12;
                  var40 = a(-32548, -11416);
                  if (var8) {
                     break label307;
                  }

                  var32 = i(var12, var40);
               }

               if (!var32.equals(var1.operation())) {
                  throw new GeneralSecurityException();
               }

               var33 = var12;
               var40 = a(-32575, -14705);
            }

            var34 = i(var33, var40);
            if (!var8) {
               if (!var34.equals(var1.challenge())) {
                  throw new GeneralSecurityException();
               }

               var34 = i(var12, a(-32538, 9121));
            }

            String var41 = var1.device();
            if (!var8) {
               if (!var34.equals(var41)) {
                  throw new GeneralSecurityException();
               }

               var34 = i(var12, a(-32559, -17875));
               var41 = var1.hwid();
            }

            label309: {
               if (!var8) {
                  if (!var34.equals(var41)) {
                     throw new GeneralSecurityException();
                  }

                  var34 = i(var12, a(-32568, 21414));
                  if (var8) {
                     break label309;
                  }

                  var41 = var1.player();
               }

               if (!var34.equalsIgnoreCase(var41)) {
                  throw new GeneralSecurityException();
               }

               var34 = var2;
            }

            String var42 = a(-32565, 31874);
            if (!var8) {
               if (!var34.matches(var42)) {
                  throw new GeneralSecurityException();
               }

               var34 = i(var12, a(-32570, -15488));
               if (var8) {
                  break label352;
               }

               var42 = l.N(var2);
            }

            if (!var34.equals(var42)) {
               throw new GeneralSecurityException();
            }

            var34 = var1.release();
         }

         label350: {
            label313: {
               String var43;
               label314: {
                  label315: {
                     if (!var8) {
                        if (var34.isEmpty()) {
                           break label350;
                        }

                        var35 = var12;
                        var43 = a(-32563, -15688);
                        if (var8) {
                           break label315;
                        }

                        var34 = i(var12, var43);
                     }

                     if (!var34.equals(var1.release())) {
                        throw new GeneralSecurityException();
                     }

                     var35 = var12;
                     var43 = a(-32567, 8929);
                     if (var8) {
                        break label314;
                     }
                  }

                  if (var35.has(var43)) {
                     throw new GeneralSecurityException();
                  }

                  var35 = var12;
                  if (var8) {
                     break label313;
                  }

                  var43 = a(-32569, -2146);
               }

               if (!i(var35, var43).equals(i(var1.body(), a(-32554, -7683)))) {
                  throw new GeneralSecurityException();
               }

               var35 = var12;
            }

            boolean var36 = i(var35, a(-32566, 600)).matches(var17 == 4 ? a(-32546, -4690) : a(-32535, 18699));
            if (!var8) {
               if (!var36) {
                  throw new GeneralSecurityException();
               }

               var36 = i(var12, a(-32532, -24771)).matches(a(-32572, 22854));
            }

            if (!var36) {
               throw new GeneralSecurityException();
            }
         }

         long var19 = Math.min(var15 - (var18 != 0 ? var13 : var3), 600L);
         long var21 = var5 + var19 * 1000000000L;
         if (var18 != 0) {
            long var23 = var5 - var1.startedNanos();
            long var37 = var23;
            if (!var8) {
               if (var23 < 0L) {
                  throw new GeneralSecurityException();
               }

               var37 = var23;
            }

            long var44 = 30000000000L;
            if (!var8) {
               if (var37 > 30000000000L) {
                  throw new GeneralSecurityException();
               }

               var21 = var1.startedNanos() + var19 * 1000000000L;
               var19 = (var21 - var5) / 1000000000L;
               var37 = var19;
               var44 = 0L;
            }

            if (var37 <= var44) {
               throw new GeneralSecurityException();
            }
         }

         var38 = new p.o(var1.player(), l.N(var2), var18 != 0 ? var3 + var19 : var15, var21);
      } catch (RuntimeException | GeneralSecurityException var25) {
         throw new IOException(a(-32561, 7956), var25);
      }

      if (var8) {
         Module.Z = !Module.Z;
      }

      return var38;
   }

   private static String i(JsonObject var0, String var1) {
      boolean var10000 = l.v;
      JsonElement var3 = var0.get(var1);
      boolean var2 = var10000;
      JsonElement var4 = var3;
      if (!var2) {
         if (var3 == null) {
            throw new IllegalArgumentException();
         }

         var4 = var3;
      }

      if (!var2) {
         if (!var4.isJsonPrimitive()) {
            throw new IllegalArgumentException();
         }

         var4 = var3;
      }

      if (!var2) {
         if (!var4.getAsJsonPrimitive().isString()) {
            throw new IllegalArgumentException();
         }

         var4 = var3;
      }

      return var4.getAsString();
   }

   private static long B(JsonObject var0, String var1) {
      boolean var10000 = l.v;
      JsonElement var3 = var0.get(var1);
      boolean var2 = var10000;
      JsonElement var4 = var3;
      if (!var2) {
         if (var3 == null) {
            throw new IllegalArgumentException();
         }

         var4 = var3;
      }

      if (!var2) {
         if (!var4.isJsonPrimitive()) {
            throw new IllegalArgumentException();
         }

         var4 = var3;
      }

      if (!var2) {
         if (!var4.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException();
         }

         var4 = var3;
         if (var2) {
            return var3.getAsLong();
         }
      }

      if (!var4.getAsString().matches(a(-32574, -19056))) {
         throw new IllegalArgumentException();
      } else {
         return var3.getAsLong();
      }
   }

   static Map<String, PublicKey> X() {
      return p.u.b;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record o(String player, String tokenHash, long expiresAt, long deadlineNanos) {
      public boolean active(long var1, long var3, String var5) {
         boolean var6 = l.v;
         long var10000 = var1;
         long var10001 = this.expiresAt;
         if (!var6) {
            if (var1 >= this.expiresAt) {
               return false;
            }

            var10000 = var3 - this.deadlineNanos;
            var10001 = 0L;
         }

         long var8;
         int var7 = (var8 = var10000 - var10001) == 0L ? 0 : (var8 < 0L ? -1 : 1);
         if (!var6) {
            if (var7 >= 0) {
               return false;
            }

            var7 = (com.larpclient.DecompiledValues.integer(this.player.equalsIgnoreCase(var5)));
         }

         return (boolean)(var6 ? (var7 != 0) : var7 != 0);
      }
   }

   private static final class u {
      static Map<String, PublicKey> b;
      private static  String[] a;
      private static  String[] c;

      static Map<String, PublicKey> b() {
         try (InputStream var0 = p.class.getResourceAsStream("/assets/larp-client/auth/trust.json")) {
            if (var0 == null) {
               throw new IOException("Missing authorization trust keys");
            }

            JsonObject var1 = JsonParser.parseString(new String(var0.readNBytes(8192), StandardCharsets.UTF_8)).getAsJsonObject();
            HashMap var2 = new HashMap();
            KeyFactory var3 = KeyFactory.getInstance(a(-12520, -32097));

            for (Entry var5 : var1.entrySet()) {
               var2.put((String)var5.getKey(), var3.generatePublic(new X509EncodedKeySpec(l.N$B(((JsonElement)var5.getValue()).getAsString()))));
            }

            return Map.copyOf(var2);
         } catch (IOException | GeneralSecurityException | RuntimeException var8) {
            throw new IllegalStateException("Authorization trust unavailable", var8);
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public record z(
      JsonObject body, String challenge, String device, String operation, String hwid, String player, String release, int protectionVersion, long startedNanos
   ) {
      public z(JsonObject var1, String var2, String var3, String var4, String var5, String var6, String var7, long var8) {
         this(var1, var2, var3, var4, var5, var6, var7, var7.isEmpty() ? 1 : 3, var8);
      }

      public z(JsonObject var1, String var2, String var3, String var4, String var5, String var6, String var7) {
         this(var1, var2, var3, var4, var5, var6, var7, System.nanoTime());
      }

      public z(JsonObject var1, String var2, String var3, String var4, String var5, String var6) {
         this(var1, var2, var3, var4, var5, var6, "");
      }
   }
}
