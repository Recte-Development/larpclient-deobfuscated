package com.larpclient.proxy;

import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

public record i(UUID id, i.l type, String host, int port, String username, String password) {
   public static final int MAX_CREDENTIAL = 255;
   public static boolean u;
   private static  String[] a;
   private static  String[] b;

   public i(UUID id, i.l type, String host, int port, String username, String password) {
      java.lang.String var15 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(u));
      
      boolean var7 = com.larpclient.DecompiledValues.bool(var10000);
      Objects.requireNonNull(id);
      Objects.requireNonNull(type);
      host = host(host);
      var10000 = port;
      if (!var7) {
         if (port < 1) {
            throw new IllegalArgumentException("Use a proxy port from 1 to 65535.");
         }

         var10000 = port;
      }

      if (var10000 <= 65535) {
         String var12 = username;
         if (!var7) {
            var12 = username == null ? "" : username;
         }

         username = var12;
         String var13 = password;
         if (!var7) {
            var13 = password == null ? "" : password;
         }

         label92: {
            password = var13;
            var10000 = username.getBytes(StandardCharsets.UTF_8).length;
            if (!var7) {
               if (var10000 > 255) {
                  throw new IllegalArgumentException("Proxy usernames and passwords are limited to 255 bytes.");
               }

               var15 = password;
               if (var7) {
                  break label92;
               }

               var10000 = password.getBytes(StandardCharsets.UTF_8).length;
            }

            if (var10000 > 255) {
               throw new IllegalArgumentException("Proxy usernames and passwords are limited to 255 bytes.");
            }

            var15 = username;
         }

         IntStream var16 = var15.chars();
         IntPredicate var10001 = Character::isISOControl;
         if (!var7) {
            if (var16.anyMatch(var10001)) {
               throw new IllegalArgumentException("Proxy credentials cannot contain control characters.");
            }

            var16 = password.chars();
            var10001 = Character::isISOControl;
         }

         if (!var16.anyMatch(var10001)) {
            i.l var17 = type;
            if (!var7) {
               if (type == i.l.W && !password.isEmpty()) {
                  throw new IllegalArgumentException("SOCKS4 proxies use a user ID only, without a password.");
               }

               var17 = type;
            }

            if (var17 == i.l.d && username.contains(":")) {
               throw new IllegalArgumentException("HTTP proxy usernames cannot contain a colon.");
            }

            this.id = id;
            this.type = type;
            this.host = host;
            this.port = port;
            this.username = username;
            this.password = password;
            if (Module.Z) {
               u = !var7;
            }
         } else {
            throw new IllegalArgumentException("Proxy credentials cannot contain control characters.");
         }
      } else {
         throw new IllegalArgumentException("Use a proxy port from 1 to 65535.");
      }
   }

   public boolean authenticated() {
      boolean var1 = u;
      boolean var10000 = this.username.isEmpty();
      if (!var1) {
         if (var10000) {
            var10000 = this.password.isEmpty();
            if (var1) {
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

   public String label() {
      return this.type.f + " " + this.endpoint();
   }

   public String endpoint() {
      boolean var1 = u;
      i var10000 = this;
      if (!var1) {
         if (this.host.indexOf(58) >= 0) {
            return "[" + this.host + "]" + ":" + this.port;
         }

         var10000 = this;
      }

      return var10000.host + ":" + this.port;
   }

   @Override
   public String toString() {
      return "Saved proxy " + this.label();
   }

   public i.o resolve() throws UnknownHostException {
      return new i.o(this, new InetSocketAddress(InetAddress.getByName(this.host), this.port));
   }

   public JsonObject json() {
      JsonObject var2 = new JsonObject();
      var2.addProperty("id", this.id.toString());
      boolean var10000 = u;
      var2.addProperty("type", this.type.name());
      boolean var1 = var10000;
      var2.addProperty("host", this.host);
      var2.addProperty("port", this.port);
      i var3 = this;
      if (!var1) {
         if (!this.username.isEmpty()) {
            var2.addProperty("username", this.username);
         }

         var3 = this;
      }

      if (!var3.password.isEmpty()) {
         var2.addProperty("password", this.password);
      }

      return var2;
   }

   public static i fromJson(JsonObject var0) {
      return new i(
         UUID.fromString(var0.get("id").getAsString()),
         i.l.valueOf(var0.get("type").getAsString()),
         var0.get("host").getAsString(),
         var0.get("port").getAsInt(),
         var0.has("username") ? var0.get("username").getAsString() : "",
         var0.has("password") ? var0.get("password").getAsString() : ""
      );
   }

   public static i parse(i.l var0, String var1, String var2, String var3) {
      boolean var4;
      String var10;
      label80: {
         var4 = u;
         var10 = var1;
         if (!var4) {
            if (var1 == null) {
               var10 = "";
               break label80;
            }

            var10 = var1;
         }

         var10 = var10.strip();
      }

      String var5 = var10;
      var10 = var5;
      if (!var4) {
         if (var5.isEmpty()) {
            throw new IllegalArgumentException("Enter the proxy host and port.");
         }

         var10 = var5;
      }

      String var6 = var10;
      int var7 = var0.a;
      var10 = var5;
      if (!var4) {
         if (var5.startsWith("[")) {
            int var8 = var5.indexOf(93);
            if (!var4) {
               if (var8 < 0) {
                  throw new IllegalArgumentException("Close the IPv6 address with ].");
               }

               var6 = var5.substring(1, var8);
            }

            label85: {
               String var9 = var5.substring(var8 + 1);
               var10 = var9;
               if (!var4) {
                  if (var9.isEmpty()) {
                     break label85;
                  }

                  var10 = var9;
               }

               if (!var4) {
                  if (!var10.startsWith(":")) {
                     throw new IllegalArgumentException("Use [address]:port for IPv6 proxies.");
                  }

                  var10 = var9.substring(1);
               }

               var7 = port(var10);
            }

            if (!var4) {
               return new i(UUID.randomUUID(), var0, var6, var7, var2 == null ? "" : var2.strip(), var3 == null ? "" : var3);
            }
         }

         var10 = var5;
      }

      if (!var4) {
         if (var10.chars().filter(var0x -> {
            boolean var1x = u;
            int var10000x = var0x;
            if (!var1x) {
               var10000x = var0x == 58 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000x);
         }).count() != 1L) {
            return new i(UUID.randomUUID(), var0, var6, var7, var2 == null ? "" : var2.strip(), var3 == null ? "" : var3);
         }

         var6 = var5.substring(0, var5.indexOf(58));
         var10 = var5.substring(var5.indexOf(58) + 1);
      }

      var7 = port(var10);
      return new i(UUID.randomUUID(), var0, var6, var7, var2 == null ? "" : var2.strip(), var3 == null ? "" : var3);
   }

   public static i.d split(String var0, i.l var1) {
      int var14 = 0;
      boolean var2;
      String var12;
      label147: {
         var2 = u;
         var12 = var0;
         if (!var2) {
            if (var0 == null) {
               var12 = "";
               break label147;
            }

            var12 = var0;
         }

         var12 = var12.strip();
      }

      String var3 = var12;
      i.l var4 = var1;
      int var5 = var3.indexOf("://");
      int var13 = var5;
      if (!var2) {
         label139: {
            if (var5 > 0) {
               String var6 = var3.substring(0, var5).toLowerCase(Locale.ROOT);
               byte var7 = -1;
               var14 = var6.hashCode();
               label107:
               if (!var2) {
                  switch (var14) {
                     case -897048346:
                        var14 = (byte)(var6.equals("socks5") ? 1 : 0);
                        if (var2) {
                           break label107;
                        }

                        if (var14 == 0) {
                           break;
                        }

                        var7 = 0;
                        if (!var2) {
                           break;
                        }
                     case -2038694846:
                        var14 = (byte)(var6.equals("socks5h") ? 1 : 0);
                        if (var2) {
                           break label107;
                        }

                        if (var14 == 0) {
                           break;
                        }

                        var7 = 1;
                        if (!var2) {
                           break;
                        }
                     case 109610287:
                        var14 = (byte)(var6.equals("socks") ? 1 : 0);
                        if (var2) {
                           break label107;
                        }

                        if (var14 == 0) {
                           break;
                        }

                        var7 = 2;
                        if (!var2) {
                           break;
                        }
                     case -897048347:
                        var14 = (byte)(var6.equals("socks4") ? 1 : 0);
                        if (var2) {
                           break label107;
                        }

                        if (var14 == 0) {
                           break;
                        }

                        var7 = 3;
                        if (!var2) {
                           break;
                        }
                     case -2038694884:
                        var14 = (byte)(var6.equals("socks4a") ? 1 : 0);
                        if (var2) {
                           break label107;
                        }

                        if (var14 == 0) {
                           break;
                        }

                        var7 = 4;
                        if (!var2) {
                           break;
                        }
                     case 3213448:
                        var14 = (byte)(var6.equals("http") ? 1 : 0);
                        if (var2) {
                           break label107;
                        }

                        if (var14 == 0) {
                           break;
                        }

                        var7 = 5;
                        if (!var2) {
                           break;
                        }
                     case 99617003:
                        var14 = (byte)(var6.equals("https") ? 1 : 0);
                        if (var2) {
                           break label107;
                        }

                        if (var14 != 0) {
                           var7 = 6;
                        }
                  }

                  var14 = var7;
               }
               var4 = switch (var14) {
                  case 0, 1, 2 -> i.l.i;
                  case 3, 4 -> i.l.W;
                  case 5, 6 -> i.l.d;
                  default -> null;
               };
               if (!var2) {
                  if (var4 == null) {
                     return null;
                  }

                  var12 = var3;
                  if (var2) {
                     break label139;
                  }

                  var3 = var3.substring(var5 + 3);
               }

               if (var3.endsWith("/")) {
                  var3 = var3.substring(0, var3.length() - 1);
               }
            }

            var12 = var3;
         }

         var13 = var12.lastIndexOf(64);
      }

      int var9 = var13;
      int var17 = var9;
      if (!var2) {
         if (var9 > 0) {
            String var11 = var3.substring(0, var9);
            int var8 = var11.indexOf(58);
            return new i.d(var4, var3.substring(var9 + 1), var8 < 0 ? var11 : var11.substring(0, var8), var8 < 0 ? "" : var11.substring(var8 + 1));
         }

         var17 = (com.larpclient.DecompiledValues.integer(var3.startsWith("[")));
      }

      if (!var2) {
         if (var17 == 0) {
            String[] var10 = var3.split(":", 4);
            int var18 = var10.length;
            if (var2) {
               return var18 > 0 ? new i.d(var4, var3, "", "") : null;
            }

            if (var18 == 4) {
               return new i.d(var4, var10[0] + ":" + var10[1], var10[2], var10[3]);
            }
         }

         var17 = var5;
      }

      return var17 > 0 ? new i.d(var4, var3, "", "") : null;
   }

   private static int port(String var0) {
      boolean var1 = u;

      try {
         int var2 = Integer.parseInt(var0.strip());
         int var10000 = var2;
         if (!var1) {
            if (var2 < 1) {
               throw new IllegalArgumentException("Use a proxy port from 1 to 65535.");
            }

            var10000 = var2;
         }

         if (!var1) {
            if (var10000 > 65535) {
               throw new IllegalArgumentException("Use a proxy port from 1 to 65535.");
            }

            var10000 = var2;
         }

         return var10000;
      } catch (NumberFormatException var3) {
         throw new IllegalArgumentException("Use a proxy port from 1 to 65535.");
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static String host(String var0) {
      boolean var1;
      String var7;
      label95: {
         var1 = u;
         var7 = var0;
         if (!var1) {
            if (var0 == null) {
               var7 = "";
               break label95;
            }

            var7 = var0;
         }

         var7 = var7.strip();
      }

      String var2;
      var2 = var7;
      var7 = var2;
      label89:
      if (!var1) {
         if (var2.startsWith("[")) {
            var7 = var2;
            if (var1) {
               break label89;
            }

            if (var2.endsWith("]")) {
               var2 = var2.substring(1, var2.length() - 1);
            }
         }

         var7 = var2;
      }

      if (!var1) {
         if (var7.isEmpty()) {
            throw new IllegalArgumentException("Enter the proxy host and port.");
         }

         var7 = var2;
      }

      label81:
      if (var1) {
         String var3;
         try {
            var3 = var7;
         } catch (IllegalArgumentException var5) {
            throw new IllegalArgumentException("That proxy host name is not valid.");
         }

         var7 = var3;
         if (!var1) {
            if (var3.length() > 253) {
               throw new IllegalArgumentException("That proxy host name is not valid.");
            }

            var7 = var3;
         }

         label99: {
            String var10001 = "[A-Za-z0-9.-]+";
            if (!var1) {
               if (!var7.matches(var10001)) {
                  throw new IllegalArgumentException("That proxy host name is not valid.");
               }

               var7 = var3;
               if (var1) {
                  break label99;
               }

               var10001 = ".";
            }

            if (var7.startsWith(var10001)) {
               throw new IllegalArgumentException("That proxy host name is not valid.");
            }

            var7 = var3;
         }

         if (!var1) {
            if (var7.contains("..")) {
               throw new IllegalArgumentException("That proxy host name is not valid.");
            }

            var7 = var3.toLowerCase(Locale.ROOT);
         }

         return var7;
      } else if (var7.indexOf(58) >= 0) {
         var7 = var2;
         if (!var1) {
            if (!var2.matches("[0-9A-Fa-f:.]{2,45}")) {
               throw new IllegalArgumentException("That IPv6 proxy address is not valid.");
            }

            var7 = var2.toLowerCase(Locale.ROOT);
         }

         return var7;
      } else {
         try {
            var7 = IDN.toASCII(var2, 2);
            break label81;
         } catch (IllegalArgumentException var6) {
            throw new IllegalArgumentException("That proxy host name is not valid.");
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record d(i.l type, String address, String username, String password) {
   }

   public enum l {
      i,
      W,
      d;

      public final String f;
      public final int a;

      l(String var3, int var4) {
         this.f = var3;
         this.a = var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      l() { this("", 0); }
}

   public record o(i settings, InetSocketAddress address) {
      private static  String a;

      public o(i settings, InetSocketAddress address) {
         boolean var3 = i.u;
           if (!var3) {
            Objects.requireNonNull(settings);
            if (Objects.requireNonNull(address).isUnresolved()) {
               throw new IllegalArgumentException(a);
            }

            this.settings = settings;
            this.address = address;
         }
      }

      @Override
      public String toString() {
         return this.settings.label();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
