package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodySubscriber;
import java.net.http.HttpResponse.BodySubscribers;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.Duration;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Flow.Subscription;
import java.util.regex.Pattern;

public final class sl implements AutoCloseable {
   private static final int J = 524288;
   private final HttpClient c = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(4L)).build();
   private final URI G;
   private static  Pattern C;
   private static  String[] a;
   private static  String[] b;

   public sl() {
      this(URI.create("https://lrclib.net/api/get"));
   }

   sl(URI var1) {
      this.G = var1;
   }

   public static URI o(my var0) {
      int var10000 = m0.u;
      String var2 = "track_name=" + i(var0.title()) + "&artist_name=" + i(var0.artist());
      int var1 = var10000;
      my var3 = var0;
      if (var1 == 0) {
         if (!var0.album().isBlank()) {
            var2 = var2 + "&album_name=" + i(var0.album());
         }

         var3 = var0;
      }

      if (var3.duration() > 0.0) {
         var2 = var2 + "&duration=" + Math.round(var0.duration());
      }

      return URI.create("https://lrclib.net/api/get?" + var2);
   }

   private static String i(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   public static my X(my var0) {
      int var1;
      String var2;
      String var3;
      String var5;
      int var10000 = m0.u;
      var2 = var0.artist().replaceFirst("(?iu)\\s*-\\s*topic$", "").strip();
      var1 = var10000;
      var3 = C.matcher(var0.title()).replaceAll("").strip();
      String var4 = var2 + " - ";
      var5 = var3;
      label47:
      if (var1 == 0) {
         if (var3.length() > var4.length()) {
            var5 = var3;
            if (var1 != 0) {
               break label47;
            }

            if (e(var3.substring(0, var4.length())).equals(e(var4))) {
               var3 = var3.substring(var4.length()).strip();
            }
         }

         var5 = var3;
      }

      if (var1 == 0) {
         if (var5.isBlank()) {
            return var0;
         }

         var5 = var2;
      }

      if (var1 == 0) {
         if (var5.isBlank()) {
            return var0;
         }

         var5 = var3;
      }

      my var10001 = var0;
      if (var1 == 0) {
         if (!var5.equals(var0.title())) {
            return new my(var0.id(), var3, var2, var0.album(), var0.duration(), var0.position(), var0.playing(), var0.observedAt());
         }

         var5 = var2;
         var10001 = var0;
      }

      return var5.equals(var10001.artist())
         ? var0
         : new my(var0.id(), var3, var2, var0.album(), var0.duration(), var0.position(), var0.playing(), var0.observedAt());
   }

   public CompletableFuture<mx> W(my var1) {
      boolean var5x = false;
      my var2 = X(var1);
      return this.y(URI.create(this.G.toString() + "?" + o(var2).getRawQuery()))
         .thenCompose(
            var2x -> {
               mx var4;
               label37: {
                  int var10000 = m0.u;
                  var4 = P((HttpResponse<byte[]>)var2x);
                  int var3 = var10000;
                  HttpResponse var6 = var2x;
                  if (var3 == 0) {
                     if (var2x.statusCode() == 404) {
                        break label37;
                     }

                     var6 = var2x;
                  }

                  if (var6.statusCode() == 200) {
                     if (var3 != 0) {
                        return CompletableFuture.completedFuture(var4);
                     }

                     if (var4.timed() == null) {
                        if (var3 != 0) {
                           return CompletableFuture.completedFuture(var4);
                        }

                        if (!var4.status().equals("Instrumental track")) {
                           break label37;
                        }
                     }
                  }

                  return CompletableFuture.completedFuture(var4);
               }

               URI var5 = this.G.resolve("search?track_name=" + i(var2.title()) + "&artist_name=" + i(var2.artist()));
               return CompletableFuture.<URI>supplyAsync(() -> var5, CompletableFuture.delayedExecutor(300L, TimeUnit.MILLISECONDS))
                  .thenCompose(this::y)
                  .thenApply(var1xx -> {
                     int var2xx = m0.u;
                     HttpResponse var10000x = var1xx;
                     if (var2xx == 0) {
                        if (var1xx.statusCode() == 200) {
                           return t(var1xx.body(), var2);
                        }

                        var10000x = var1xx;
                     }

                     return P(var10000x);
                  })
                  .exceptionally(var0 -> mx.unavailable("Lyrics lookup failed; retrying shortly", 30L))
                  .thenApply(var1xx -> {
                     int var2xx = m0.u;
                     mx var10000x = var1xx;
                     if (var2xx == 0) {
                        label40:
                        if (var1xx.timed() == null) {
                           var10000x = var4;
                           if (var2xx == 0) {
                              if (var4.plain().isEmpty()) {
                                 break label40;
                              }

                              var10000x = var1xx;
                           }

                           var5x = var10000x.status().equals("Lyrics lookup rate limited");
                           label30:
                           if (var2xx == 0) {
                              if (!var5x) {
                                 var5x = var1xx.status().equals("Lyrics provider busy; retrying shortly");
                                 if (var2xx != 0) {
                                    break label30;
                                 }

                                 if (!var5x) {
                                    var5x = false;
                                    break label30;
                                 }
                              }

                              var5x = true;
                           }

                           boolean var3x = var5x;
                           return new mx(null, var4.plain(), var3x ? var1xx.status() + "; showing untimed lyrics" : var4.status(), var1xx.retryAfterSeconds());
                        }

                        var10000x = var1xx;
                     }

                     return var10000x;
                  });
            }
         )
         .exceptionally(var0 -> mx.unavailable("Lyrics lookup failed; retrying shortly", 30L));
   }

   private CompletableFuture<HttpResponse<byte[]>> y(URI var1) {
      HttpRequest var2 = HttpRequest.newBuilder(var1)
         .timeout(Duration.ofSeconds(10L))
         .header("User-Agent", "LarpClient/" + rd.p + " (https://larpclient.com; WorldLyrics)")
         .GET()
         .build();
      return this.c.<byte[]>sendAsync(var2, var0 -> new sl.a()).orTimeout(12L, TimeUnit.SECONDS);
   }

   private static mx P(HttpResponse<byte[]> var0) {
      int var1;
      HttpResponse var2;
      label42: {
         var1 = m0.u;
         int var10000 = var0.statusCode();
         if (var1 == 0) {
            if (var10000 == 429) {
               return mx.unavailable("Lyrics lookup rate limited", A(var0.headers().firstValue("Retry-After").orElse("60")));
            }

            var2 = var0;
            if (var1 != 0) {
               break label42;
            }

            var10000 = var0.statusCode();
         }

         if (var10000 == 404) {
            return mx.unavailable("No lyrics found for this song", 600L);
         }

         var2 = var0;
      }

      int var3 = var2.statusCode();
      if (var1 == 0) {
         if (var3 == 503) {
            return mx.unavailable("Lyrics provider busy; retrying shortly", A(var0.headers().firstValue("Retry-After").orElse("2")));
         }

         if (var1 != 0) {
            return mx.unavailable("Lyrics provider unavailable (HTTP " + var0.statusCode() + ")", 30L);
         }

         var3 = var0.statusCode();
      }

      return var3 == 200
         ? G(new String((byte[])var0.body(), StandardCharsets.UTF_8))
         : mx.unavailable("Lyrics provider unavailable (HTTP " + var0.statusCode() + ")", 30L);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static mx t(byte[] var0, my var1) {
      JsonObject var26 = null;
      double var27 = 0;

      int var10000 = m0.u;
      JsonArray var3 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonArray();
      int var2 = var10000;
      if (var3.size() > 100) {
         return mx.unavailable("Lyrics provider returned too many matches", 30L);
      }

      mx var4 = null;
      double var5 = Double.MAX_VALUE;
      Iterator var7 = var3.iterator();

      while (true) {
         if (var7.hasNext()) {
            JsonElement var8 = (JsonElement)var7.next();
            if (var2 != 0) {
               break;
            }

            JsonElement var25 = var8;
            if (var2 == 0) {
               if (!var8.isJsonObject()) {
                  continue;
               }

               var25 = var8;
            }

            JsonObject var9 = var25.getAsJsonObject();

            label213: {
               String var10001;
               label197: {
                  label196: {
                     try {
                        label214: {
                           var26 = var9;
                           var10001 = "trackName";
                           if (var2 == 0) {
                              if (!M(var9, var10001, var1.title())) {
                                 break label214;
                              }

                              var26 = var9;
                              var10001 = "artistName";
                           }

                           if (var2 != 0) {
                              break label197;
                           }

                           if (M(var26, var10001, var1.artist())) {
                              break label196;
                           }
                        }
                     } catch (RuntimeException var24) {
                        break label213;
                     }

                     if (var2 == 0) {
                        continue;
                     }
                  }

                  try {
                     var26 = var9;
                     var10001 = "duration";
                  } catch (RuntimeException var20) {
                     break label213;
                  }
               }

               double var10;
               label183: {
                  label182: {
                     try {
                        label215: {
                           label169: {
                              label168: {
                                 label216: {
                                    if (var2 == 0) {
                                       if (!var26.has(var10001)) {
                                          break label216;
                                       }

                                       var26 = var9;
                                       var10001 = "duration";
                                    }

                                    if (var2 != 0) {
                                       break label168;
                                    }

                                    if (!var26.get(var10001).isJsonNull()) {
                                       var26 = var9;
                                       var10001 = "duration";
                                       break label168;
                                    }
                                 }

                                 var27 = 0.0;
                                 break label169;
                              }

                              var27 = var26.get(var10001).getAsDouble();
                           }

                           var10 = var27;
                           double var28 = var10;
                           if (var2 == 0) {
                              if (!Double.isFinite(var10)) {
                                 break label215;
                              }

                              var28 = var10;
                           }

                           double var35;
                           var10000 = (var35 = var28 - 0.0) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
                           if (var2 != 0) {
                              break label183;
                           }

                           if (var10000 > 0) {
                              break label182;
                           }
                        }
                     } catch (RuntimeException var23) {
                        break label213;
                     }

                     if (var2 == 0) {
                        continue;
                     }
                  }

                  try {
                     var10000 = (com.larpclient.DecompiledValues.integer(var1.album().isBlank()));
                  } catch (RuntimeException var19) {
                     break label213;
                  }
               }

               int var12;
               double var13;
               label156: {
                  try {
                     label217: {
                        label144: {
                           label218: {
                              if (var2 == 0) {
                                 if (var10000 != 0) {
                                    break label218;
                                 }

                                 var10000 = (com.larpclient.DecompiledValues.integer(M(var9, "albumName", var1.album())));
                              }

                              if (var2 != 0) {
                                 break label144;
                              }

                              if (var10000 != 0) {
                                 var10000 = 1;
                                 break label144;
                              }
                           }

                           var10000 = 0;
                        }

                        var12 = var10000;
                        double var30 = var1.duration();
                        if (var2 == 0) {
                           var30 = var30 > 0.0 ? Math.abs(var10 - var1.duration()) : 0.0;
                        }

                        var13 = var30;
                        double var36;
                        var10000 = (var36 = var1.duration() - 0.0) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
                        if (var2 == 0) {
                           if (var10000 > 0) {
                              if (!(var13 > 2.0)) {
                                 break label156;
                              }
                              break label217;
                           }

                           var10000 = var12;
                        }

                        if (var10000 != 0) {
                           break label156;
                        }
                     }
                  } catch (RuntimeException var22) {
                     break label213;
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }

               mx var15;
               label133: {
                  try {
                     var15 = G(var9.toString());
                     mx var32 = var15;
                     if (var2 == 0) {
                        if (var15.timed() != null) {
                           break label133;
                        }

                        var32 = var15;
                     }

                     if (!var32.plain().isEmpty()) {
                        break label133;
                     }
                  } catch (RuntimeException var21) {
                     break label213;
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }

               try {
                  label220: {
                     int var34 = var12;
                     if (var2 == 0) {
                        var34 = var12 != 0 ? 0 : 10;
                     }

                     double var16 = var13 + var34 + (var15.timed() == null ? 100 : 0);
                     if (var2 == 0) {
                        if (!(var16 < var5)) {
                           break label220;
                        }

                        var5 = var16;
                     }

                     var4 = var15;
                  }
               } catch (RuntimeException var18) {
               }
            }

            if (var2 == 0) {
               continue;
            }
         }

         if (var2 != 0) {
            return var4;
         }

         if (var4 == null) {
            return mx.unavailable("No lyrics found for this song", 600L);
         }
         break;
      }

      return var4;
   }

   private static boolean M(JsonObject var0, String var1, String var2) {
      int var3;
      Object var4;
      label34: {
         var3 = m0.u;
         var4 = var0;
         if (var3 == 0) {
            if (!var0.has(var1)) {
               return false;
            }

            var4 = (boolean)var0;
            if (var3 != 0) {
               break label34;
            }

            var4 = var0.get(var1);
         }

         if (var4.isJsonNull()) {
            return false;
         }

         var4 = (boolean)var0.get(var1);
      }

      var4 = e(var4.getAsString()).equals(e(var2));
      return var3 != 0 ? var4 : var4;
   }

   private static String e(String var0) {
      return Normalizer.normalize(var0, Form.NFKC)
         .toLowerCase(Locale.ROOT)
         .replace('’', '\'')
         .replace('‘', '\'')
         .replace('–', '-')
         .replace('—', '-')
         .replaceAll("(?U)\\s+", " ")
         .strip();
   }

   public static mx G(String var0) {
      int var1;
      Object var6;
      label72: {
         JsonObject var2;
         label73: {
            String var8;
            label74: {
               label75: {
                  int var10000 = m0.u;
                  var2 = JsonParser.parseString(var0).getAsJsonObject();
                  var1 = var10000;
                  var6 = var2;
                  var8 = "instrumental";
                  label63:
                  if (var1 == 0) {
                     if (var2.has(var8)) {
                        var6 = var2;
                        var8 = "instrumental";
                        if (var1 != 0) {
                           break label63;
                        }

                        if (var2.get(var8).getAsBoolean()) {
                           return mx.unavailable("Instrumental track", 600L);
                        }
                     }

                     var6 = var2;
                     if (var1 != 0) {
                        break label75;
                     }

                     var8 = "syncedLyrics";
                  }

                  if (var6.has(var8)) {
                     var6 = var2;
                     var8 = "syncedLyrics";
                     if (var1 != 0) {
                        break label74;
                     }

                     if (!var2.get(var8).isJsonNull()) {
                        var6 = var2;
                        var8 = "syncedLyrics";
                        if (var1 != 0) {
                           break label74;
                        }

                        gi var3 = gi.b(var2.get(var8).getAsString());
                        if (!var3.y().isEmpty()) {
                           return new mx(var3, List.of(), "Synced lyrics", 0L);
                        }
                     }
                  }

                  var6 = var2;
               }

               if (var1 != 0) {
                  break label73;
               }

               var8 = "plainLyrics";
            }

            if (!var6.has(var8)) {
               return mx.unavailable("No lyrics found for this song", 600L);
            }

            var6 = var2;
            if (var1 != 0) {
               break label72;
            }

            var6 = var2.get("plainLyrics");
         }

         if (var6.isJsonNull()) {
            return mx.unavailable("No lyrics found for this song", 600L);
         }

         var6 = var2.get("plainLyrics");
      }

      String var7 = var6.getAsString();
      if (var1 != 0) {
         return mx.unavailable(var7, 600L);
      }

      List var4 = var7.lines().map(String::strip).filter(var0x -> {
         int var1x = m0.u;
         boolean var10000x = var0x.isBlank();
         if (var1x == 0) {
            var10000x = !var10000x;
         }

         return var10000x;
      }).limit(512L).map(var0x -> var0x.replaceAll("[\\p{Cntrl}\u00a7]", "")).map(var0x -> {
         int var1x = m0.u;
         String var10000x = var0x;
         byte var10001x = 0;
         String var10002 = var0x;
         if (var1x == 0) {
            if (var0x.codePointCount(0, var0x.length()) <= 96) {
               return (String)var0x;
            }

            var10000x = var0x;
            var10001x = 0;
            var10002 = var0x;
         }

         return var10000x.substring(var10001x, var10002.offsetByCodePoints(0, 96));
      }).toList();
      return !var4.isEmpty() ? new mx(null, var4, "Lyrics available without timing", 0L) : mx.unavailable("No lyrics found for this song", 600L);
   }

   public static long A(String var0) {
      try {
         return Math.max(1L, Long.parseLong(var0));
      } catch (NumberFormatException var4) {
         try {
            return Math.max(1L, Duration.between(Instant.now(), ZonedDateTime.parse(var0, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant()).getSeconds());
         } catch (RuntimeException var3) {
            return 60L;
         }
      }
   }

   @Override
   public void close() {
      this.c.shutdownNow();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class a implements BodySubscriber<byte[]> {
      private final BodySubscriber<byte[]> i = BodySubscribers.ofByteArray();
      private Subscription w;
      private int H;
      private static  String a;

      @Override
      public CompletionStage<byte[]> getBody() {
         return this.i.getBody();
      }

      @Override
      public void onSubscribe(Subscription var1) {
         this.w = var1;
         this.i.onSubscribe(var1);
      }

      public void s(List<ByteBuffer> var1) {
      a var5 = null;
         int var10000 = m0.u;
         Iterator var3 = var1.iterator();
         int var2 = var10000;

         while (true) {
            if (var3.hasNext()) {
               ByteBuffer var4 = (ByteBuffer)var3.next();
               var5 = this;
               if (var2 != 0) {
                  break;
               }

               this.H = this.H + var4.remaining();
               if (var2 == 0) {
                  continue;
               }
            }

            var5 = this;
            break;
         }

         if (var2 == 0) {
            if (var5.H > 524288) {
               this.w.cancel();
               this.i.onError(new IOException(a));
               if (var2 == 0) {
                  return;
               }
            }

            var5 = this.i;
         }

         var5.onNext(var1);
      }

      @Override
      public void onError(Throwable var1) {
         this.i.onError(var1);
      }

      @Override
      public void onComplete() {
         this.i.onComplete();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
