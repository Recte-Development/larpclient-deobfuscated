package com.larpclient.update;

import com.larp.updater.Identity;
import com.larp.updater.UpdateManifest;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.LongConsumer;

final class UpdateTransport implements AutoCloseable {
   static URI ORIGIN;
   private final URI origin;
   private final UpdateTransport.Signer signer;
   private final boolean loader;
   private final ExecutorService network;
   private final ScheduledExecutorService deadlines;
   private final HttpClient http;
   private static  String[] a;
   private static  String[] b;

   UpdateTransport(UpdateTransport.Signer var1) {
      this(ORIGIN, var1, false);
   }

   UpdateTransport(UpdateTransport.Signer var1, boolean var2) {
      this(ORIGIN, var1, false, var2);
   }

   UpdateTransport(URI var1, UpdateTransport.Signer var2, boolean var3) {
      this(var1, var2, var3, false);
   }

   UpdateTransport(URI var1, UpdateTransport.Signer var2, boolean var3, boolean var4) {
      java.net.URI var8 = null;
      int var5 = UpdateService.M;
      super();
      if (var5 == 0) {
         this.network = Executors.newFixedThreadPool(2, UpdateService.threads("larp-update-http"));
         this.deadlines = Executors.newSingleThreadScheduledExecutor(UpdateService.threads("larp-update-deadline"));
         if (!var1.equals(ORIGIN)) {
            String var6;
            URI var10001;
            label75: {
               boolean var10000 = var3;
               if (var5 == 0) {
                  if (!var3) {
                     throw new IllegalArgumentException("Update origin is fixed");
                  }

                  var6 = "http";
                  var10001 = var1;
                  if (var5 != 0) {
                     break label75;
                  }

                  var10000 = var6.equals(var1.getScheme());
               }

               if (!var10000) {
                  throw new IllegalArgumentException("Update origin is fixed");
               }

               var6 = "127.0.0.1";
               var10001 = var1;
            }

            label77: {
               int var7 = (var6.equals(var10001.getHost()) ? 1 : 0);
               if (var5 == 0) {
                  if (var7 == 0) {
                     throw new IllegalArgumentException("Update origin is fixed");
                  }

                  var8 = var1;
                  if (var5 != 0) {
                     break label77;
                  }

                  var7 = var1.getPort();
               }

               if (var7 <= 0) {
                  throw new IllegalArgumentException("Update origin is fixed");
               }

               var8 = var1;
            }

            if (var5 == 0) {
               if (!var8.getPath().isEmpty()) {
                  throw new IllegalArgumentException("Update origin is fixed");
               }

               var8 = var1;
            }

            if (var5 == 0) {
               if (var8.getRawQuery() != null) {
                  throw new IllegalArgumentException("Update origin is fixed");
               }

               var8 = var1;
            }

            if (var5 == 0) {
               if (var8.getUserInfo() != null) {
                  throw new IllegalArgumentException("Update origin is fixed");
               }

               var8 = var1;
            }

            if (var8.getFragment() != null) {
               throw new IllegalArgumentException("Update origin is fixed");
            }
         }

         this.origin = var1;
         this.signer = var2;
         this.loader = var4;
         this.http = HttpClient.newBuilder().executor(this.network).connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NEVER).build();
      }
   }

   byte[] metadata(Identity var1, UpdateTransport.Cancellation var2) throws IOException {
      long var6 = 0;
      String var3 = (this.loader ? "/api/updates/loader/latest" : "/api/updates/latest")
         + "?edition="
         + encode(var1.edition())
         + "&minecraftVersion="
         + encode(var1.minecraft())
         + "&channel="
         + encode(var1.channel())
         + "&flavor="
         + encode(var1.flavor())
         + "&loader="
         + encode(var1.loader());
      HttpRequest var4 = HttpRequest.newBuilder(this.origin.resolve(var3))
         .GET()
         .header("Accept", "application/json")
         .timeout(Duration.ofSeconds(20L))
         .build();
      return this.exchange(var4, 131072L, 20, var2, (var0, var1x) -> {
         int var3x = UpdateService.M;
         if (var1x > 131072L) {
            throw new IOException("Update metadata exceeds limit");
         }

         byte[] var4x = var0.readNBytes(131073);
         byte[] var10000 = var4x;
         if (var3x == 0) {
            if (var4x.length == 0) {
               throw new IOException("Invalid update metadata length");
            }

            var10000 = var4x;
         }

         label48: {
            int var5 = var10000.length;
            if (var3x == 0) {
               if (var5 > 131072) {
                  throw new IOException("Invalid update metadata length");
               }

               var6 = var1x;
               if (var3x != 0) {
                  break label48;
               }

               long var8;
               var5 = (var8 = var1x - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
            }

            if (var5 < 0) {
               return var4x;
            }

            if (var3x != 0) {
               return var4x;
            }

            var6 = var4x.length;
         }

         if (var6 != var1x) {
            throw new IOException("Invalid update metadata length");
         } else {
            return var4x;
         }
      });
   }

   void download(UpdateManifest.Release var1, Path var2, UpdateTransport.Cancellation var3, LongConsumer var4) throws IOException {
      long var21 = 0;
      long var22 = 0;
      URI var5 = this.origin.resolve("/api/updates/artifacts/" + var1.artifactId());
      Builder var6 = HttpRequest.newBuilder(var5).GET().header("Accept", "application/java-archive").timeout(Duration.ofSeconds(180L));
      this.signer.sign(var6, var5);
      this.exchange(var6.build(), var1.size(), 180, var3, (var4x, var5x) -> {
         int var7;
         label101: {
            var7 = UpdateService.M;
            long var10000 = var5x;
            long var10001 = 0L;
            if (var7 == 0) {
               if (var5x < 0L) {
                  break label101;
               }

               var10000 = var5x;
               var10001 = var1.size();
            }

            if (var10000 != var10001) {
               throw new IOException("Artifact content length does not match signed length");
            }
         }

         FileChannel var8 = FileChannel.open(var2, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);

         try {
            byte[] var9 = new byte[65536];
            long var10 = 0L;
            long var12 = 0L;

            label91:
            while (true) {
               int var14;
               int var20 = var14 = var4x.read(var9);

               label88:
               while (true) {
                  if (var20 != -1) {
                     var3.check();
                     var21 = var10;
                     if (var7 != 0) {
                        break;
                     }

                     var10 += var14;
                     if (var10 > var1.size()) {
                        throw new IOException("Artifact exceeds signed size");
                     }

                     ByteBuffer var15 = ByteBuffer.wrap(var9, 0, var14);

                     while (var15.hasRemaining()) {
                        var20 = var8.write(var15);
                        if (var7 != 0) {
                           continue label88;
                        }

                        if (var7 != 0) {
                           break;
                        }
                     }

                     label76: {
                        long var16 = System.nanoTime();
                        var22 = var16;
                        label75:
                        if (var7 == 0) {
                           if (var16 - var12 <= 100000000L) {
                              var22 = var10;
                              if (var7 != 0) {
                                 break label75;
                              }

                              if (var10 != var1.size()) {
                                 break label76;
                              }
                           }

                           var4.accept(var10);
                           var22 = var16;
                        }

                        var12 = var22;
                     }

                     if (var7 == 0) {
                        continue label91;
                     }
                  }

                  var3.check();
                  if (var7 != 0) {
                     break label91;
                  }

                  var21 = var10;
                  break;
               }

               if (var21 != var1.size()) {
                  throw new IOException("Artifact is incomplete");
               }

               var8.force(true);
               if (var7 != 0) {
                  return null;
               }
               break;
            }
         } catch (Throwable var19) {
            if (var7 == 0 && var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var18) {
                  var19.addSuppressed(var18);
               }
            }

            throw var19;
         }

         if (var8 != null) {
            var8.close();
         }

         return null;
      });
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private <T> T exchange(HttpRequest var1, long var2, int var4, UpdateTransport.Cancellation var5, UpdateTransport.Body<T> var6) throws IOException {
      Object var34 = null;
      int var10000 = UpdateService.M;
      var5.check();
      int var7 = var10000;
      CompletableFuture var8 = this.http.sendAsync(var1, BodyHandlers.ofInputStream());
      var5.request(var8);
      ScheduledFuture var9 = this.deadlines.schedule(var5::cancel, var4, TimeUnit.SECONDS);
      boolean var23 = false /* VF: Semaphore variable */;

      Object var16;
      try {
         var23 = true;
         HttpResponse var10 = (HttpResponse)var8.get(var4, TimeUnit.SECONDS);
         InputStream var11 = (InputStream)var10.body();

         try {
            label166: {
               label156: {
                  var5.stream(var11);
                  var5.check();
                  int var12 = var10.statusCode();
                  var10000 = var12;
                  if (var7 == 0) {
                     if (var12 != 200) {
                        throw new IOException(
                           var12 != 401 && var12 != 403 ? (var12 == 429 ? "Update service is busy. Try again later" : "Update server returned HTTP " + var12) : "Sign in with an active Larp license to download this update"
                        );
                     }

                     var34 = var10;
                     if (var7 != 0) {
                        break label156;
                     }

                     var10000 = (var10.uri().equals(var1.uri()) ? 1 : 0);
                  }

                  if (var10000 == 0) {
                     throw new IOException("Unexpected update redirect");
                  }

                  var34 = var10.headers().firstValue("Content-Encoding").orElse("identity");
               }

               String var13 = (String)var34;
               if (!var13.equalsIgnoreCase("identity")) {
                  throw new IOException("Encoded update responses are not supported");
               }

               long var14 = var10.headers().firstValueAsLong("Content-Length").orElse(-1L);
               long var35 = var14;
               if (var7 == 0) {
                  if (var14 > var2) {
                     throw new IOException("Update response exceeds size limit");
                  }

                  var35 = var14;
               }

               if (var35 != 0L) {
                  var16 = var6.read(var11, var14);
                  if (var7 == 0) {
                     break label166;
                  }

                  var23 = false;
                  return (T)var16;
               }

               throw new IOException("Update response exceeds size limit");
            }
         } catch (Throwable var25) {
            if (var7 == 0 && var11 != null) {
               try {
                  var11.close();
               } catch (Throwable var24) {
                  var25.addSuppressed(var24);
               }
            }

            throw var25;
         }

         if (var11 != null) {
            var11.close();
            var23 = false;
         } else {
            var23 = false;
         }
      } catch (InterruptedException var26) {
         Thread.currentThread().interrupt();
         var5.cancel();
         throw new IOException("Update interrupted", var26);
      } catch (ExecutionException | TimeoutException | CancellationException | IllegalArgumentException var27) {
         var5.cancel();
         throw new IOException("Update connection failed or timed out", var27);
      } finally {
         if (var23) {
            var9.cancel(false);
         }
      }

      var9.cancel(false);
      return (T)var16;
   }

   private static String encode(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   @Override
   public void close() {
      this.http.close();
      this.network.shutdownNow();
      this.deadlines.shutdownNow();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   @FunctionalInterface
   private interface Body<T> {
      T read(InputStream var1, long var2) throws IOException;
   }

   static final class Cancellation {
      private volatile boolean cancelled;
      private volatile CompletableFuture<?> request;
      private volatile InputStream stream;
      private static  String a;

      void check() throws IOException {
         int var1 = UpdateService.M;
         boolean var10000 = this.cancelled;
         if (var1 == 0) {
            if (this.cancelled) {
               throw new IOException(a);
            }

            var10000 = Thread.currentThread().isInterrupted();
         }

         if (var10000) {
            throw new IOException(a);
         }
      }

      synchronized void request(CompletableFuture<?> var1) throws IOException {
         int var2 = UpdateService.M;
         this.request = var1;
         if (var2 == 0) {
            if (!this.cancelled) {
               return;
            }

            var1.cancel(true);
         }

         this.check();
      }

      synchronized void stream(InputStream var1) throws IOException {
         int var2 = UpdateService.M;
         this.stream = var1;
         if (var2 == 0) {
            if (!this.cancelled) {
               return;
            }

            var1.close();
         }

         this.check();
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      synchronized void cancel() {
         int var1 = UpdateService.M;
         UpdateTransport.Cancellation var10000 = this;
         if (var1 == 0) {
            this.cancelled = true;
            if (this.request != null) {
               this.request.cancel(true);
            }

            var10000 = this;
         }

         if (var1 != 0) {
            try {
               var10000.stream.close();
            } catch (IOException var3) {
            }
         } else if (var10000.stream != null) {
            label23:
            try {
               var10000 = this;
               break label23;
            } catch (IOException var4) {
            }
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   @FunctionalInterface
   interface Signer {
      void sign(Builder var1, URI var2) throws IOException;
   }
}
