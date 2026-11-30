package com.larpclient;

import com.google.gson.JsonObject;
import java.net.URI;
import java.net.http.HttpRequest.Builder;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;

public final class gn {
   public static  gn l;
   public final ay X;
   private volatile boolean D;
   private volatile boolean z;
   private volatile boolean B;
   private volatile kd.w H;
   private volatile long r;
   private CompletableFuture<JsonObject> v;
   private static  String[] a;
   private static  String[] b;

   public gn() {
      this(new ay(ay.u(), com.larpclient.auth.v::v));
   }

   public gn(ay var1) {
      this.X = var1;
   }

   public static void x(Builder var0, URI var1) {
      URI var4 = null;
      int var2 = rd.E;
      String var10000 = a(9804, 13946);
      String var10001 = var1.getScheme();
      if (var2 == 0) {
         if (!var10000.equals(var10001)) {
            throw new IllegalArgumentException("Update credentials require the official artifact endpoint");
         }

         var10000 = "larpclient.com";
         var10001 = var1.getHost();
      }

      label64: {
         int var3 = (com.larpclient.DecompiledValues.integer(var10000.equals(var10001)));
         if (var2 == 0) {
            if (var3 == 0) {
               throw new IllegalArgumentException("Update credentials require the official artifact endpoint");
            }

            var4 = var1;
            if (var2 != 0) {
               break label64;
            }

            var3 = var1.getPort();
         }

         if (var3 != -1) {
            var4 = var1;
            if (var2 != 0) {
               break label64;
            }

            if (var1.getPort() != 443) {
               throw new IllegalArgumentException("Update credentials require the official artifact endpoint");
            }
         }

         var4 = var1;
      }

      label66: {
         if (var2 == 0) {
            if (var4.getUserInfo() != null) {
               throw new IllegalArgumentException("Update credentials require the official artifact endpoint");
            }

            var4 = var1;
            if (var2 != 0) {
               break label66;
            }
         }

         if (var4.getRawQuery() != null) {
            throw new IllegalArgumentException("Update credentials require the official artifact endpoint");
         }

         var4 = var1;
      }

      if (var2 == 0) {
         if (var4.getRawFragment() != null) {
            throw new IllegalArgumentException("Update credentials require the official artifact endpoint");
         }

         var4 = var1;
      }

      if (var4.getRawPath().matches("/api/updates/artifacts/[A-Za-z0-9][A-Za-z0-9._-]{0,127}")) {
         var0.uri(var1).GET();
         com.larpclient.auth.v.v().N(var0, "GET", var1, new byte[0]);
      } else {
         throw new IllegalArgumentException("Update credentials require the official artifact endpoint");
      }
   }

   public kd.w e() {
      return System.currentTimeMillis() - this.r < 300000L ? this.H : null;
   }

   public boolean C() {
      int var1 = rd.E;
      gn var10000 = this;
      if (var1 == 0) {
         if (!this.B) {
            return false;
         }

         var10000 = this;
      }

      return var1 != 0 ? var10000.z : !var10000.z;
   }

   public synchronized void F() {
      int var1 = rd.E;
      gn var10000 = this;
      if (var1 == 0) {
         if (this.D) {
            return;
         }

         this.D = true;
         this.c();
         var10000 = this;
      }

      var10000.z().exceptionally(var0 -> null);
   }

   public synchronized CompletableFuture<JsonObject> c() {
      int var1 = rd.E;
      gn var10000 = this;
      if (var1 == 0) {
         if (this.v != null) {
            if (var1 != 0) {
               return this.v;
            }

            if (!this.v.isDone() || System.currentTimeMillis() - this.r < 60000L) {
               return this.v;
            }
         }

         this.r = System.currentTimeMillis();
         var10000 = this;
      }

      CompletableFuture var2 = var10000.X.y("/api/status", false);
      this.v = var2.thenApply(var1x -> {
         this.H = kd.g(var1x);
         gw.a(a(9805, -19330), "Service status received");
         return (JsonObject)var1x;
      });
      this.v.whenComplete((var2x, var3) -> {
         int var4 = rd.E;
         if (var3 != null) {
            this.H = null;
         }

         CompletableFuture var10000x = this.v;
         if (var4 == 0) {
            if (!this.v.isCancelled()) {
               return;
            }

            var10000x = var2;
         }

         var10000x.cancel(true);
      });
      return this.v;
   }

   public CompletableFuture<JsonObject> z() {
      return this.C("GET", "/api/profiles", null, null);
   }

   public CompletableFuture<JsonObject> C(String var1, String var2, JsonObject var3, String var4) {
      int var5 = rd.E;
      gn var10000 = this;
      if (var5 == 0) {
         if (this.z) {
            return CompletableFuture.failedFuture(new h9(403, "FORBIDDEN"));
         }

         var10000 = this;
      }

      CompletableFuture var6 = var10000.X.E(var1, var2, var3, true, var4);
      CompletableFuture var7 = var6.whenComplete((var3x, var4x) -> {
         int var5x = rd.E;
         Throwable var10000x = var4x;
         if (var5x == 0) {
            if (var4x == null) {
               String var8 = var2;
               String var10001 = "/api/profiles";
               if (var5x == 0) {
                  if (!var2.equals(var10001)) {
                     return;
                  }

                  var8 = var1;
                  var10001 = "GET";
               }

               if (!var8.equals(var10001)) {
                  return;
               }

               try {
                  kd.L(var3x, true);
                  this.B = true;
                  return;
               } catch (RuntimeException var7x) {
                  this.B = false;
                  if (var5x == 0) {
                     return;
                  }
               }
            }

            var10000x = var4x;
         }

         if (A(var10000x).l() == 403) {
            this.z = true;
            this.B = false;
         }
      });
      var7.whenComplete((var2x, var3x) -> {
         int var4x = rd.E;
         CompletableFuture var10000x = var7;
         if (var4x == 0) {
            if (!var7.isCancelled()) {
               return;
            }

            var10000x = var6;
         }

         var10000x.cancel(true);
      });
      return var7;
   }

   public static h9 A(Throwable var0) {
      int var1 = rd.E;

      Throwable var10000;
      label42: {
         while (true) {
            label46: {
               if (!(var0 instanceof CompletionException)) {
                  var10000 = var0;
                  if (var1 != 0) {
                     break label46;
                  }

                  if (var1 != 0) {
                     break label42;
                  }

                  if (!(var0 instanceof ExecutionException)) {
                     break;
                  }
               }

               var10000 = var0;
               if (var1 != 0) {
                  break label42;
               }

               var10000 = var0.getCause();
            }

            if (var10000 != null) {
               var0 = var0.getCause();
               if (var1 == 0) {
                  continue;
               }
            }
            break;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 instanceof h9) {
            h9 var2 = (h9)var0;
            return var2;
         }

         var10000 = var0;
      }

      return ay.q(var10000);
   }

   public String D(Throwable var1) {
      h9 var3 = A(var1);
      int var10000 = rd.E;
      kd.w var4 = this.e();
      int var2 = var10000;
      kd.w var5 = var4;
      if (var2 == 0) {
         if (var4 == null) {
            return var3.getMessage();
         }

         var5 = var4;
      }

      var10000 = (com.larpclient.DecompiledValues.integer(var5.authIssue()));
      if (var2 == 0) {
         if (var10000 == 0) {
            return var3.getMessage();
         }

         if (var2 != 0) {
            return var3.getMessage() + " Larp authentication is currently reporting a service issue.";
         }

         var10000 = var3.l();
      }

      if (var10000 == 401) {
         return var3.getMessage() + " Larp authentication is currently reporting a service issue.";
      } else if (var2 != 0) {
         return var3.getMessage() + " Larp authentication is currently reporting a service issue.";
      } else if (var3.l() == 503) {
         return var3.getMessage() + " Larp authentication is currently reporting a service issue.";
      } else if (var2 != 0) {
         return var3.getMessage();
      } else {
         return var3.i().equals("NETWORK") ? var3.getMessage() + " Larp authentication is currently reporting a service issue." : var3.getMessage();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
