package com.larpclient;

import com.google.gson.JsonObject;

public record gz(String id, String name, String avatar, int fallbackAvatar) {
   private static final int FALLBACKS = 6;
   private static final int LEGACY_FALLBACKS = 5;
   private static final int MAX_NAME = 40;
   private static final int MAX_ID = 24;
   private static final int MAX_HASH = 40;
   private static  String[] a;
   private static  String[] b;

   public String avatarUrl(int var1) {
      int var2 = b3.I;
      gz var10000 = this;
      if (var2 == 0) {
         if (this.avatar.isEmpty()) {
            return "https://cdn.discordapp.com/embed/avatars/" + this.fallbackAvatar + ".png";
         }

         var10000 = this;
      }

      return "https://cdn.discordapp.com/avatars/" + var10000.id + "/" + this.avatar + ".png?size=" + var1;
   }

   static gz read(JsonObject var0) {
      String var7 = null;

      int var1 = b3.I;
      JsonObject var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0;
      }

      String var2 = b3.s(var10000, "id");
      String var5 = var2;
      if (var1 == 0) {
         if (var2.isEmpty()) {
            return null;
         }

         var5 = var2;
      }

      if (var1 == 0) {
         if (var5.length() > 24) {
            return null;
         }

         var5 = var2;
      }

      if (var1 == 0) {
         if (!var5.chars().allMatch(Character::isDigit)) {
            return null;
         }

         var5 = clean(b3.s(var0, "global_name"));
      }

      String var3 = var5;
      String var6 = var3;
      if (var1 == 0) {
         if (var3.isEmpty()) {
            var3 = clean(b3.s(var0, "username"));
         }

         var6 = var3;
      }

      if (var1 == 0) {
         if (var6.isEmpty()) {
            return null;
         }

         var6 = b3.s(var0, "avatar");
      }

      String var4 = var6;
      var7 = var4;
      label48:
      if (var1 == 0) {
         if (var4.length() <= 40) {
            var7 = var4;
            if (var1 != 0) {
               break label48;
            }

            if (var4.chars().allMatch(var0x -> {
               int var1x = b3.I;
               int var10000x = var0x;
               if (var1x == 0) {
                  label31:
                  if (var0x != 95) {
                     var10000x = var0x;
                     if (var1x == 0) {
                        if (var0x >= 48) {
                           if (var1x != 0) {
                              return com.larpclient.DecompiledValues.bool(var0x);
                           }

                           if (var0x <= 57) {
                              break label31;
                           }
                        }

                        var10000x = var0x;
                     }

                     if (var1x == 0) {
                        if (var10000x < 97) {
                           return false;
                        }

                        var10000x = var0x;
                     }

                     if (var1x != 0) {
                        return com.larpclient.DecompiledValues.bool(var10000x);
                     }

                     if (var10000x > 102) {
                        return false;
                     }
                  }

                  var10000x = 1;
               }

               return com.larpclient.DecompiledValues.bool(var10000x);
            })) {
               return new gz(var2, var3, var4, fallbackAvatar(var2, b3.s(var0, "discriminator")));
            }
         }

         var7 = "";
      }

      var4 = var7;
      return new gz(var2, var3, var4, fallbackAvatar(var2, b3.s(var0, "discriminator")));
   }

   private static String clean(String var0) {
      StringBuilder var1 = new StringBuilder(Math.min(var0.length(), 40));
      var0.codePoints().filter(var0x -> {
         int var1x = b3.I;
         int var10000 = var0x;
         if (var1x == 0) {
            if (var0x != 32) {
               if (var1x != 0) {
                  return com.larpclient.DecompiledValues.bool(var0x);
               }

               if (Character.getType(var0x) == 15) {
                  return false;
               }
            }

            var10000 = 1;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }).limit(40L).forEach(var1::appendCodePoint);
      return var1.toString().strip();
   }

   private static int fallbackAvatar(String var0, String var1) {
      int var2 = b3.I;

      try {
         String var10000 = var1;
         if (var2 == 0) {
            if (!var1.isEmpty()) {
               if (var2 != 0) {
                  return (int)((Long.parseUnsignedLong(var1) >>> 22) % 6L);
               }

               if (!var1.equals("0")) {
                  return Integer.parseInt(var1) % 5;
               }
            }

            var10000 = var0;
         }

         return (int)((Long.parseUnsignedLong(var10000) >>> 22) % 6L);
      } catch (NumberFormatException var4) {
         return 0;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
