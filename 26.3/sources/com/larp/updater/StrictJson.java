package com.larp.updater;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.regex.Pattern;

public final class StrictJson {
   public static final int MAX_DOCUMENT = 131072;
   static Pattern IDENTIFIER;
   private static  Pattern INTEGER;
   private static final int MAX_VALUES = 20000;
   public static boolean x;
   private static  String[] a;
   private static  String[] b;

   private StrictJson() {
   }

   public static JsonObject object(byte[] var0) throws IOException {
      return object(var0, true, 131072);
   }

   public static JsonObject object(byte[] var0, int var1) throws IOException {
      boolean var2 = x;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 131072) {
            throw new IllegalArgumentException("JSON size bound");
         }

         var10000 = var1;
      }

      if (var10000 <= 1048576) {
         return object(var0, true, var1);
      } else {
         throw new IllegalArgumentException("JSON size bound");
      }
   }

   public static JsonObject configObject(byte[] var0) throws IOException {
      return object(var0, false, 131072);
   }

   static JsonObject metadataObject(byte[] var0) throws IOException {
      return object(var0, false, 131072);
   }

   private static JsonObject object(byte[] var0, boolean var1, int var2) throws IOException {
      JsonElement var13 = null;
      boolean var3 = x;
      byte[] var10000 = var0;
      if (!var3) {
         if (var0.length == 0) {
            throw fail("JSON document size");
         }

         var10000 = var0;
      }

      if (var10000.length <= var2) {
         String var4;
         try {
            var4 = StandardCharsets.UTF_8
               .newDecoder()
               .onMalformedInput(CodingErrorAction.REPORT)
               .onUnmappableCharacter(CodingErrorAction.REPORT)
               .decode(ByteBuffer.wrap(var0))
               .toString();
         } catch (CharacterCodingException var10) {
            throw fail("Invalid UTF-8");
         }

         lexicalStrings(var4);

         try {
            JsonReader var5 = new JsonReader(new StringReader(var4));

            JsonObject var8;
            try {
               label45: {
                  var5.setLenient(false);
                  int[] var6 = new int[]{(int)(20000L * var2 / 131072L)};
                  JsonElement var7 = read(var5, 0, var6, var1);
                  if (var5.peek() == JsonToken.END_DOCUMENT) {
                     var13 = var7;
                     if (var3) {
                        break label45;
                     }

                     if (var7.isJsonObject()) {
                        var13 = var7;
                        break label45;
                     }
                  }

                  throw fail("Expected one JSON object");
               }

               var8 = var13.getAsJsonObject();
            } catch (Throwable var11) {
               try {
                  var5.close();
               } catch (Throwable var9) {
                  var11.addSuppressed(var9);
               }

               throw var11;
            }

            var5.close();
            return var8;
         } catch (IllegalStateException | NumberFormatException var12) {
            throw fail("Malformed JSON");
         }
      } else {
         throw fail("JSON document size");
      }
   }

   private static void lexicalStrings(String var0) throws IOException {
      char var2 = 0;
      byte var3 = 0;
      boolean var1 = x;
      int var4 = 0;

      while (var4 < var0.length()) {
         label74: {
            char var5 = var0.charAt(var4);
            char var10000 = var2;
            if (!var1) {
               if (var2 != 0) {
                  var10000 = var5;
                  if (!var1) {
                     if (var5 < ' ') {
                        throw fail("Unescaped JSON control character");
                     }

                     var10000 = (char)var3;
                  }

                  if (!var1) {
                     if (var10000 != 0) {
                        var3 = 0;
                        if (!var1) {
                           break label74;
                        }
                     }

                     var10000 = var5;
                  }

                  if (!var1) {
                     if (var10000 == '\\') {
                        var3 = 1;
                        if (!var1) {
                           break label74;
                        }
                     }

                     var10000 = var5;
                  }

                  if (!var1) {
                     if (var10000 != '"') {
                        break label74;
                     }

                     var10000 = '\u0000';
                  }

                  var2 = var10000;
                  if (!var1) {
                     break label74;
                  }
               }

               var10000 = var5;
            }

            if (!var1) {
               if (var10000 == '"') {
                  var2 = 1;
                  if (!var1) {
                     break label74;
                  }
               }

               var10000 = var5;
            }

            if (var10000 == '\ufeff') {
               throw fail("Unexpected JSON byte order mark");
            }
         }

         var4++;
         if (var1) {
            break;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static JsonElement read(JsonReader var0, int var1, int[] var2, boolean var3) throws IOException {
      JsonArray var28 = null;
      String var26 = null;

      boolean var4 = x;
      if (!var4 && var1 > 24) {
         throw fail("JSON structure limit");
      }

      if (!var4 && --var2[0] < 0) {
         throw fail("JSON structure limit");
      }

      JsonToken var29 = var0.peek();
      return (JsonElement)(switch (var29) {
         case BEGIN_OBJECT -> {
            var0.beginObject();
            JsonObject var21 = new JsonObject();

            label92: {
               while (var0.hasNext()) {
                  String var22 = var0.nextName();
                  if (!var4) {
                     validateString(var22, 256);
                     if (var4) {
                        break label92;
                     }

                     if (var21.has(var22)) {
                        throw fail("Duplicate JSON key");
                     }

                     var21.add(var22, read(var0, var1 + 1, var2, (boolean)var3));
                  }

                  if (var4) {
                     break;
                  }
               }

               var0.endObject();
            }

            JsonObject var18 = var21;
            yield var18;
         }
         case BEGIN_ARRAY -> {
            var0.beginArray();
            JsonArray var20 = new JsonArray();

            label79: {
               while (var0.hasNext()) {
                  var28 = var20;
                  if (var4) {
                     break label79;
                  }

                  var20.add(read(var0, var1 + 1, var2, (boolean)var3));
                  if (var4) {
                     break;
                  }
               }

               var0.endArray();
               var28 = var20;
            }

            JsonArray var17 = var28;
            yield var17;
         }
         case STRING -> {
            String var19 = var0.nextString();
            validateString(var19, 131072);
            JsonPrimitive var16 = new JsonPrimitive(var19);
            yield var16;
         }
         case NUMBER -> {
            String var6 = var0.nextString();
            int var25 = (com.larpclient.DecompiledValues.integer(var3));
            if (!var4) {
               if (var3 == false) {
                  if (var4) {
                     throw fail(var6);
                  }

                  if (var6.length() <= 128) {
                     if (var4) {
                        throw fail(var6);
                     }

                     if (var6.matches("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][+-]?[0-9]+)?")) {
                        JsonPrimitive var15;
                        try {
                           var15 = new JsonPrimitive(new BigDecimal(var6));
                        } catch (NumberFormatException var12) {
                           throw fail("Invalid metadata JSON number");
                        }

                        yield var15;
                     }
                  }

                  throw fail("Invalid metadata JSON number");
               }

               var25 = (com.larpclient.DecompiledValues.integer(INTEGER.matcher(var6).matches()));
            }

            label151: {
               if (!var4) {
                  if (var25 == 0) {
                     throw fail("Expected unsigned integer");
                  }

                  var26 = var6;
                  if (var4) {
                     break label151;
                  }

                  var25 = var6.length();
               }

               if (var25 > 16) {
                  throw fail("Expected unsigned integer");
               }

               try {
                  var26 = var6;
               } catch (NumberFormatException var11) {
                  throw fail("Integer overflow");
               }
            }

            long var7;
            try {
               var7 = Long.parseLong(var26);
            } catch (NumberFormatException var10) {
               throw fail("Integer overflow");
            }

            if (var7 > 9007199254740991L) {
               throw fail("Integer outside interoperable range");
            }

            JsonPrimitive var14 = new JsonPrimitive(var7);
            yield var14;
         }
         case BOOLEAN -> {
            JsonPrimitive var13 = new JsonPrimitive(var0.nextBoolean());
            yield var13;
         }
         case NULL -> {
            var0.nextNull();
            JsonNull var5 = JsonNull.INSTANCE;
            yield var5;
         }
         default -> throw fail("Unexpected JSON token");
      });
   }

   public static void fields(JsonObject var0, String... var1) throws IOException {
      if (!var0.keySet().equals(Set.of(var1))) {
         throw fail("Unexpected or missing JSON fields");
      }
   }

   public static JsonObject child(JsonObject var0, String var1) throws IOException {
      boolean var10000 = x;
      JsonElement var3 = var0.get(var1);
      boolean var2 = var10000;
      JsonElement var4 = var3;
      if (!var2) {
         if (var3 == null) {
            throw fail("Expected object: " + var1);
         }

         var4 = var3;
      }

      if (!var2) {
         if (!var4.isJsonObject()) {
            throw fail("Expected object: " + var1);
         }

         var4 = var3;
      }

      return var4.getAsJsonObject();
   }

   public static String string(JsonObject var0, String var1, int var2) throws IOException {
      boolean var10000 = x;
      JsonElement var4 = var0.get(var1);
      boolean var3 = var10000;
      JsonElement var6 = var4;
      if (!var3) {
         if (var4 == null) {
            throw fail("Expected string: " + var1);
         }

         var6 = var4;
      }

      if (!var3) {
         if (!var6.isJsonPrimitive()) {
            throw fail("Expected string: " + var1);
         }

         var6 = var4;
      }

      if (!var3) {
         if (!var6.getAsJsonPrimitive().isString()) {
            throw fail("Expected string: " + var1);
         }

         var6 = var4;
      }

      String var5 = var6.getAsString();
      validateString(var5, var2);
      return var5;
   }

   public static String identifier(JsonObject var0, String var1) throws IOException {
      String var2 = string(var0, var1, 128);
      if (!IDENTIFIER.matcher(var2).matches()) {
         throw fail("Invalid identifier: " + var1);
      } else {
         return var2;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static long number(JsonObject var0, String var1, long var2, long var4) throws IOException {
      boolean var10000 = x;
      JsonElement var7 = var0.get(var1);
      boolean var6 = var10000;
      JsonElement var13 = var7;
      if (!var6) {
         if (var7 == null) {
            throw fail("Expected integer: " + var1);
         }

         var13 = var7;
      }

      if (!var6) {
         if (!var13.isJsonPrimitive()) {
            throw fail("Expected integer: " + var1);
         }

         var13 = var7;
      }

      if (var6) {
         long var8;
         try {
            var8 = var13.getAsBigDecimal().longValueExact();
         } catch (ArithmeticException | NumberFormatException var11) {
            throw fail("Expected exact integer: " + var1);
         }

         long var14 = var8;
         if (!var6) {
            if (var8 < var2) {
               throw fail("Integer out of range: " + var1);
            }

            var14 = var8;
         }

         if (!var6) {
            if (var14 > var4) {
               throw fail("Integer out of range: " + var1);
            }

            var14 = var8;
         }

         return var14;
      } else {
         if (!var13.getAsJsonPrimitive().isNumber()) {
            throw fail("Expected integer: " + var1);
         }

         label29:
         try {
            var13 = var7;
            break label29;
         } catch (ArithmeticException | NumberFormatException var12) {
            throw fail("Expected exact integer: " + var1);
         }
      }
   }

   static void validateString(String var0, int var1) throws IOException {
      char var6 = 0;

      boolean var2 = x;
      int var10000 = var0.length();
      if (!var2) {
         if (var10000 > var1) {
            throw fail("String limit");
         }

         var10000 = 0;
      }

      for (int var3 = var10000; var3 < var0.length(); var3++) {
         label68: {
            char var4 = var0.charAt(var3);
            int var5 = var4;
            if (!var2) {
               if (Character.isHighSurrogate(var4)) {
                  var5 = ++var3;
                  if (!var2) {
                     if (var3 >= var0.length()) {
                        throw fail("Unpaired surrogate");
                     }

                     if (var2) {
                        throw fail(var0);
                     }

                     var5 = (com.larpclient.DecompiledValues.integer(Character.isLowSurrogate(var0.charAt(var3))));
                  }

                  if (var5 == 0) {
                     throw fail("Unpaired surrogate");
                  }
                  break;
               }

               var6 = var4;
               if (var2) {
                  break label68;
               }

               var5 = (com.larpclient.DecompiledValues.integer(Character.isLowSurrogate(var4)));
            }

            if (var5 != 0) {
               throw fail("Invalid string character");
            }

            var6 = var4;
         }

         if (var6 == 0) {
            throw fail("Invalid string character");
         }
         break;
      }
   }

   static IOException fail(String var0) {
      return new IOException(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
