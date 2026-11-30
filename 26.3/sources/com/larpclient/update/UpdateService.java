package com.larpclient.update;

import com.google.gson.JsonObject;
import com.larp.updater.ArtifactVerifier;
import com.larp.updater.Host;
import com.larp.updater.Identity;
import com.larp.updater.UpdateManifest;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Clock;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.VersionParsingException;

public final class UpdateService implements AutoCloseable {
   private final Identity identity;
   private final Host host;
   private final byte[] trust;
   private final UpdateStore store;
   private final UpdateTransport transport;
   private final Executor callbacks;
   private final Clock clock;
   private final BiConsumer<String, Throwable> log;
   private final ExecutorService worker = Executors.newSingleThreadExecutor(threads("larp-update-worker"));
   private final AtomicLong generation = new AtomicLong();
   static final String QUEUED_MESSAGE = "Update ready. It installs when you close Minecraft, and the next launch uses it.";
   static final String NOT_CHECKED_MESSAGE = "Check for a newer version";
   static final String CURRENT_MESSAGE = "You are using the current version";
   static final String AVAILABLE_MESSAGE = "A signed update is available";
   static final String READY_MESSAGE = "The downloaded update is verified. Press Update to install it when you close Minecraft.";
   static final String CHECK_FAILED_MESSAGE = "Updates could not be checked. Try again later or use the official downloads page.";
   private volatile UpdateService.Snapshot snapshot = new UpdateService.Snapshot(UpdateService.State.STARTING, null, 0L, "Preparing updates", false, false, 0L, "");
   private volatile UpdateTransport.Cancellation token = new UpdateTransport.Cancellation();
   private volatile boolean closed;
   private volatile boolean leaseReady;
   private byte[] offeredWire;
   private long lastCheckNanos;
   private int failures;
   private boolean initialized;
   public static int M;
   private static  String[] a;
   private static  String[] b;

   UpdateService(Identity var1, Host var2, byte[] var3, UpdateStore var4, UpdateTransport var5, Executor var6, Clock var7, BiConsumer<String, Throwable> var8) {
      this.identity = var1;
      this.host = var2;
      this.trust = (byte[])var3.clone();
      this.store = var4;
      this.transport = var5;
      this.callbacks = var6;
      this.clock = var7;
      this.log = var8;
   }

   public UpdateService.Snapshot snapshot() {
      return this.snapshot;
   }

   public Identity identity() {
      return this.identity;
   }

   public synchronized void initialize(boolean var1) {
      java.lang.String var13 = null;
      int var2 = M;
      UpdateService var10000 = this;
      if (var2 == 0) {
         if (this.initialized) {
            return;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.closed) {
            return;
         }

         this.initialized = true;
         var10000 = this;
      }

      long var3 = var10000.generation.incrementAndGet();
      this.worker
         .execute(
            () -> {
               try {
                  this.store.runtimeLease();
                  this.leaseReady = true;
                  UpdateService.Snapshot var4 = this.store
                     .locked(
                        () -> {
                           int var1xx = M;
                           UpdateService var10000x = this;
                           if (var1xx == 0) {
                              this.store.floor();
                              if (this.store.read("trust-state.json") == null) {
                                 JsonObject var2x = UpdateStore.object();
                                 var2x.addProperty("authorityVersion", 0);
                                 var2x.addProperty("sequence", 0);
                                 var2x.addProperty("releaseId", "");
                                 var2x.addProperty("sha256", "");
                                 this.store.write("trust-state.json", var2x);
                              }

                              var10000x = this;
                           }

                           boolean var11 = var10000x.installable();

                           UpdateStore.Receipt var3xx;
                           try {
                              var3xx = this.store.receipt();
                           } catch (IOException var9) {
                              this.log.accept("Installation receipt is invalid; suppressing success notice", var9);
                              var3xx = null;
                           }

                           label96: {
                              UpdateStore.Receipt var12 = var3xx;
                              if (var1xx == 0) {
                                 if (var3xx == null) {
                                    var13 = "";
                                    break label96;
                                 }

                                 var12 = var3xx;
                              }

                              var13 = var12.releaseId() + ":" + var3xx.buildId();
                           }

                           String var4x = var13;
                           byte[] var5x = this.store.read("manifest.json");
                           byte[] var14 = var5x;
                           if (var1xx == 0) {
                              if (var5x != null) {
                                 UpdateManifest.Verified var6;
                                 try {
                                    var6 = this.store.verify(var5x, this.trust, this.host, this.clock.instant());
                                 } catch (IOException var10) {
                                    IOException var15 = var10;
                                    if (var1xx == 0) {
                                       if (var10.getMessage() != null) {
                                          if (var1xx != 0) {
                                             throw var10;
                                          }

                                          if (var10.getMessage().contains("validity period")) {
                                             this.store.cancelStaged();
                                             this.log.accept("Staged metadata expired or is outside its validity period; discarded approval and retained rollback protection", var10);
                                             return new UpdateService.Snapshot(UpdateService.State.CURRENT, null, 0L, "The staged update authorization expired. A fresh check and approval are required.", false, var11, 0L, var4x);
                                          }
                                       }

                                       var15 = var10;
                                    }

                                    throw var15;
                                 }

                                 UpdateManifest.Release var7 = var6.release();
                                 var10000x = this;
                                 if (var1xx == 0) {
                                    if (!newer(this.identity, var7)) {
                                       this.store.cancelStaged();
                                       this.log.accept("Discarded staged release that is already installed or older than the loaded build", null);
                                       return new UpdateService.Snapshot(UpdateService.State.CURRENT, null, 0L, "The staged release is already installed or older than this build.", false, var11, 0L, var4x);
                                    }

                                    ArtifactVerifier.verify(this.store.file("artifact.bin"), var7, this.host);
                                    var10000x = this;
                                 }

                                 boolean var8 = var10000x.store.pending(var7, this.clock.instant());
                                 if (var1xx == 0) {
                                    label83: {
                                       if (!var8) {
                                          var10000x = this;
                                          if (var1xx != 0) {
                                             break label83;
                                          }

                                          if (this.store.read("pending.json") != null) {
                                             this.store.delete("pending.json");
                                             this.log.accept("Queued update expired; fresh approval is required", null);
                                          }
                                       }

                                       var10000x = this;
                                    }

                                    var10000x.offeredWire = var5x;
                                 }

                                 return new UpdateService.Snapshot(
                                    var8 ? UpdateService.State.QUEUED : UpdateService.State.READY,
                                    var7,
                                    var7.size(),
                                    var8 ? "Update ready. It installs when you close Minecraft, and the next launch uses it." : "The downloaded update is verified. Press Update to install it when you close Minecraft.",
                                    true,
                                    var11,
                                    0L,
                                    var4x
                                 );
                              }

                              var14 = this.store.read("pending.json");
                           }

                           if (var14 != null) {
                              throw new IOException("Queued approval is missing its staged manifest");
                           } else {
                              return new UpdateService.Snapshot(UpdateService.State.CURRENT, null, 0L, "Check for a newer version", false, var11, 0L, var4x);
                           }
                        }
                     );
                  this.deliver(var3, () -> {
                     this.snapshot = var4;
                     if (var1 && var4.state() == UpdateService.State.CURRENT) {
                        this.check();
                     }
                  });
               } catch (Exception var5) {
                  this.log.accept("Update initialization failed; installation disabled", var5);
                  this.deliver(
                     var3, () -> this.snapshot = new UpdateService.Snapshot(UpdateService.State.ERROR, null, 0L, "Update storage or staged verification failed. Clear the staged update to recover, or use the official downloads page. The client log identifies the failing stage.", false, false, 0L, "")
                  );
               }
            }
         );
   }

   public synchronized void check() {
      long var11 = 0;
      int var1 = M;
      UpdateService var10000 = this;
      if (var1 == 0) {
         if (this.closed) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.snapshot.busy()) {
            return;
         }

         var10000 = this;
      }

      UpdateService.State var10 = var10000.snapshot.state();
      if (var1 == 0) {
         if (var10 == UpdateService.State.READY) {
            return;
         }

         var10 = this.snapshot.state();
      }

      if (var10 != UpdateService.State.QUEUED) {
         label30: {
            long var2 = System.nanoTime();
            long var4 = TimeUnit.SECONDS.toNanos(Math.min(300L, 15L << Math.min(this.failures, 4)));
            if (var1 == 0) {
               if (this.lastCheckNanos != 0L) {
                  var11 = var2;
                  if (var1 != 0) {
                     break label30;
                  }

                  if (var2 - this.lastCheckNanos < var4) {
                     return;
                  }
               }

               this.lastCheckNanos = var2;
            }

            var11 = this.generation.incrementAndGet();
         }

         long var6 = var11;
         UpdateTransport.Cancellation var8 = new UpdateTransport.Cancellation();
         this.token = var8;
         UpdateService.Snapshot var9 = this.snapshot;
         this.snapshot = new UpdateService.Snapshot(
            UpdateService.State.CHECKING, var9.release(), 0L, "Checking for updates", var9.cached(), var9.installable(), var9.checkedAt(), var9.installedNotice()
         );
         this.worker
            .execute(
               () -> {
                  try {
                     byte[] var5 = this.transport.metadata(this.identity, var8);
                     var8.check();
                     UpdateService.Snapshot var10x = this.store.locked(() -> {
                        var8.check();
                        UpdateManifest.Verified var4x = this.store.verify(var5, this.trust, this.host, this.clock.instant());
                        this.store.retain(var4x);
                        this.store.write("cached-manifest.json", var5);
                        this.store.retainCheckedAt(var4x.release(), this.clock.instant());
                        this.offeredWire = var5;
                        UpdateManifest.Release var5x = var4x.release();
                        return this.result(var5x, false, this.installable(), var9.installedNotice(), this.clock.instant().getEpochSecond());
                     });
                     this.deliver(var6, () -> {
                        this.failures = 0;
                        this.snapshot = var10x;
                     });
                     this.log.accept("Signed public update check completed", null);
                  } catch (Exception var9x) {
                     this.log.accept("Update check failed; attempting verified offline cache", var9x);

                     UpdateService.Snapshot var6x;
                     try {
                        var6x = this.store
                           .locked(
                              () -> {
                                 byte[] var2xx = this.store.read("cached-manifest.json");
                                 if (var2xx == null) {
                                    throw new IOException("No verified cache");
                                 }

                                 UpdateManifest.Verified var3x = this.store.verify(var2xx, this.trust, this.host, this.clock.instant());
                                 this.offeredWire = var2xx;
                                 long var4x = this.store.cacheCheckedAt(var3x.release(), this.clock.instant());
                                 UpdateService.Snapshot var6xx = this.result(var3x.release(), true, this.installable(), var9.installedNotice(), var4x);
                                 return new UpdateService.Snapshot(
                                    var6xx.state(),
                                    var6xx.release(),
                                    0L,
                                    "Offline. Showing a previously verified release; installation still revalidates expiry.",
                                    true,
                                    var6xx.installable(),
                                    var6xx.checkedAt(),
                                    var6xx.installedNotice()
                                 );
                              }
                           );
                     } catch (Exception var8x) {
                        var6x = new UpdateService.Snapshot(
                           UpdateService.State.ERROR, null, 0L, "Updates could not be checked. Try again later or use the official downloads page.", false, var9.installable(), 0L, var9.installedNotice()
                        );
                     }

                     UpdateService.Snapshot var7 = var6x;
                     this.deliver(var6, () -> {
                        this.failures++;
                        this.snapshot = var7;
                     });
                  }
               }
            );
      }
   }

   private UpdateService.Snapshot result(UpdateManifest.Release var1, boolean var2, boolean var3, String var4, long var5) throws IOException {
      boolean var7 = newer(this.identity, var1);
      return new UpdateService.Snapshot(
         var7 ? UpdateService.State.AVAILABLE : UpdateService.State.CURRENT, var1, 0L, var7 ? "A signed update is available" : "You are using the current version", var2, var3, var5, var4
      );
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static boolean newer(Identity var0, UpdateManifest.Release var1) throws IOException {
      int var2 = M;
      String var10000 = var0.buildId();
      label25:
      if (var2 != 0) {
         try {
            int var6 = Version.parse(var10000).compareTo(Version.parse(var0.version()));
            if (var2 == 0) {
               var6 = var6 > 0 ? 1 : 0;
            }

            return (boolean)(var6 != 0);
         } catch (VersionParsingException var4) {
            throw new IOException("Cannot compare installed and proposed version", var4);
         }
      } else {
         if (var10000.equals(var1.buildId())) {
            return false;
         }

         try {
            var10000 = var1.version();
            break label25;
         } catch (VersionParsingException var5) {
            throw new IOException("Cannot compare installed and proposed version", var5);
         }
      }
   }

   public synchronized void download() {
      UpdateService.Snapshot var2 = this.snapshot;
      int var1 = M;
      UpdateService var10000 = this;
      if (var1 == 0) {
         if (this.closed) {
            return;
         }

         var10000 = this;
      }

      if (var10000.leaseReady) {
         UpdateService.Snapshot var8 = var2;
         if (var1 == 0) {
            if (var2.state() != UpdateService.State.AVAILABLE) {
               return;
            }

            var8 = var2;
         }

         if (var1 == 0) {
            if (!var8.installable()) {
               return;
            }

            var8 = var2;
         }

         if (var8.release() != null) {
            long var3 = this.generation.incrementAndGet();
            UpdateTransport.Cancellation var5 = new UpdateTransport.Cancellation();
            this.token = var5;
            byte[] var6 = (byte[])this.offeredWire.clone();
            UpdateManifest.Release var7 = var2.release();
            this.snapshot = new UpdateService.Snapshot(
               UpdateService.State.DOWNLOADING, var7, 0L, "Downloading approved release", var2.cached(), true, var2.checkedAt(), var2.installedNotice()
            );
            this.worker
               .execute(
                  () -> {
                     try {
                        this.store
                           .locked(
                              () -> {
                                 int var6xx;
                                 UpdateService var10x;
                                 label33: {
                                    int var10000x = M;
                                    var5.check();
                                    var6xx = var10000x;
                                    UpdateManifest.Verified var7x = this.store.verify(var6, this.trust, this.host, this.clock.instant());
                                    boolean var9x = var7x.release().equals(var7);
                                    if (var6xx == 0) {
                                       if (!var9x) {
                                          throw new IOException("Update approval is no longer valid");
                                       }

                                       var10x = this;
                                       if (var6xx != 0) {
                                          break label33;
                                       }

                                       var9x = this.installable();
                                    }

                                    if (!var9x) {
                                       throw new IOException("Update approval is no longer valid");
                                    }

                                    this.store.delete("download.part");
                                    var10x = this;
                                 }

                                 Path var8x = var10x.store.file("download.part");
                                 this.transport
                                    .download(
                                       var7,
                                       var8x,
                                       var5,
                                       var4xx -> this.deliver(
                                          var3,
                                          () -> {
                                             UpdateService.Snapshot var4xxx = this.snapshot;
                                             this.snapshot = new UpdateService.Snapshot(
                                                UpdateService.State.DOWNLOADING,
                                                var7,
                                                var4xx,
                                                var4xxx.message(),
                                                var4xxx.cached(),
                                                var4xxx.installable(),
                                                var4xxx.checkedAt(),
                                                var4xxx.installedNotice()
                                             );
                                          }
                                       )
                                    );
                                 var5.check();
                                 if (var6xx == 0) {
                                    ArtifactVerifier.verify(var8x, var7, this.host);
                                    var5.check();
                                    this.store.verify(var6, this.trust, this.host, this.clock.instant());
                                    if (!this.installable()) {
                                       throw new IOException("This client can no longer install updates in place");
                                    }

                                    this.store.delete("pending.json");
                                    Files.move(var8x, this.store.file("artifact.bin"), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                                 }

                                 this.store.write("manifest.json", var6);
                                 this.store.syncDirectory();
                                 this.store.queue(var7, this.clock.instant());
                                 return null;
                              }
                           );
                        this.deliver(
                           var3,
                           () -> this.snapshot = new UpdateService.Snapshot(
                              UpdateService.State.QUEUED, var7, var7.size(), "Update ready. It installs when you close Minecraft, and the next launch uses it.", var2.cached(), true, var2.checkedAt(), var2.installedNotice()
                           )
                        );
                        this.log.accept("Update download passed signature, digest, archive and compatibility verification; it installs after Minecraft closes", null);
                     } catch (Exception var10) {
                        try {
                           this.store.locked(() -> {
                              this.store.delete("download.part");
                              return null;
                           });
                        } catch (IOException var9) {
                           var10.addSuppressed(var9);
                        }

                        this.log.accept("Update download failed; the installed mod is unchanged", var10);
                        this.deliver(
                           var3,
                           () -> this.snapshot = new UpdateService.Snapshot(
                              UpdateService.State.AVAILABLE,
                              var7,
                              0L,
                              "Download failed. Sign in with an active license and try again, or use the official download page.",
                              var2.cached(),
                              var2.installable(),
                              var2.checkedAt(),
                              var2.installedNotice()
                           )
                        );
                     }
                  }
               );
            return;
         }
      }
   }

   public synchronized void queue() {
      UpdateService.Snapshot var2 = this.snapshot;
      int var1 = M;
      UpdateService var10000 = this;
      if (var1 == 0) {
         if (this.closed) {
            return;
         }

         var10000 = this;
      }

      if (var10000.leaseReady) {
         UpdateService.Snapshot var7 = var2;
         if (var1 == 0) {
            if (var2.state() != UpdateService.State.READY) {
               return;
            }

            var7 = var2;
         }

         if (var7.installable()) {
            long var3 = this.generation.incrementAndGet();
            byte[] var5 = (byte[])this.offeredWire.clone();
            UpdateManifest.Release var6 = var2.release();
            this.snapshot = new UpdateService.Snapshot(
               UpdateService.State.CHECKING, var6, var6.size(), "Revalidating installation approval", var2.cached(), true, var2.checkedAt(), var2.installedNotice()
            );
            this.worker
               .execute(
                  () -> {
                     try {
                        this.store.locked(() -> {
                           UpdateService var6x;
                           label24: {
                              int var10000x = M;
                              UpdateManifest.Verified var4 = this.store.verify(var5, this.trust, this.host, this.clock.instant());
                              int var3xx = var10000x;
                              boolean var5xx = var4.release().equals(var6);
                              if (var3xx == 0) {
                                 if (!var5xx) {
                                    throw new IOException("Release approval mismatch or version downgrade");
                                 }

                                 var6x = this;
                                 if (var3xx != 0) {
                                    break label24;
                                 }

                                 var5xx = newer(this.identity, var6);
                              }

                              if (!var5xx) {
                                 throw new IOException("Release approval mismatch or version downgrade");
                              }

                              ArtifactVerifier.verify(this.store.file("artifact.bin"), var6, this.host);
                              var6x = this;
                           }

                           var6x.store.queue(var6, this.clock.instant());
                           return null;
                        });
                        this.deliver(
                           var3,
                           () -> this.snapshot = new UpdateService.Snapshot(
                              UpdateService.State.QUEUED, var6, var6.size(), "Update ready. It installs when you close Minecraft, and the next launch uses it.", var2.cached(), true, var2.checkedAt(), var2.installedNotice()
                           )
                        );
                        this.log.accept("Exact verified release approved; it installs after Minecraft closes", null);
                     } catch (Exception var7x) {
                        this.log.accept("Installation approval failed", var7x);
                        this.deliver(
                           var3,
                           () -> this.snapshot = new UpdateService.Snapshot(
                              UpdateService.State.READY, var6, var6.size(), "Approval failed. Cancel this download and check again.", var2.cached(), true, var2.checkedAt(), var2.installedNotice()
                           )
                        );
                     }
                  }
               );
            return;
         }
      }
   }

   public synchronized void cancel() {
      int var1 = M;
      UpdateService var10000 = this;
      if (var1 == 0) {
         if (this.closed) {
            return;
         }

         var10000 = this;
      }

      label32: {
         UpdateService.Snapshot var5 = var10000.snapshot;
         if (var1 == 0) {
            if (var10000.snapshot.state() == UpdateService.State.STARTING) {
               return;
            }

            var10000 = this;
            if (var1 != 0) {
               break label32;
            }

            var5 = this.snapshot;
         }

         if (var5.state() == UpdateService.State.CANCELLING) {
            return;
         }

         var10000 = this;
      }

      UpdateService.Snapshot var2 = var10000.snapshot;
      long var3 = this.generation.incrementAndGet();
      this.token.cancel();
      this.snapshot = new UpdateService.Snapshot(
         UpdateService.State.CANCELLING,
         var2.release(),
         var2.downloaded(),
         "Cancelling update",
         var2.cached(),
         var2.installable(),
         var2.checkedAt(),
         var2.installedNotice()
      );
      this.worker
         .execute(
            () -> {
               try {
                  this.store.locked(() -> {
                     this.store.cancelStaged();
                     return null;
                  });
                  boolean var4 = this.installable();
                  this.deliver(
                     var3,
                     () -> this.snapshot = new UpdateService.Snapshot(
                        var2.release() != null && this.safeNewer(var2.release()) ? UpdateService.State.AVAILABLE : UpdateService.State.CURRENT,
                        var2.release(),
                        0L,
                        "Update cancelled. The installed mod is unchanged.",
                        var2.cached(),
                        var4,
                        var2.checkedAt(),
                        var2.installedNotice()
                     )
                  );
               } catch (Exception var5x) {
                  this.log.accept("Update cancellation failed; queued approval could not be removed", var5x);
                  this.deliver(
                     var3,
                     () -> this.snapshot = new UpdateService.Snapshot(
                        UpdateService.State.ERROR, var2.release(), 0L, "Could not remove queued approval. Inspect the update folder before the next configured launch.", var2.cached(), false, var2.checkedAt(), var2.installedNotice()
                     )
                  );
               }
            }
         );
   }

   private boolean installable() {
      int var1 = M;

      try {
         UpdateService var10000 = this;
         if (var1 == 0) {
            if (!this.leaseReady) {
               return false;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.host.platform().equals("other")) {
               return false;
            }

            var10000 = this;
         }

         boolean var4 = var10000.store.installable();
         return var1 != 0 ? var4 : var4;
      } catch (IOException var3) {
         return false;
      }
   }

   public void launchInstaller(byte[] var1, Path var2) throws IOException {
      this.store.launchInstaller(var1, var2, this.host.loaderVersion());
   }

   private boolean safeNewer(UpdateManifest.Release var1) {
      try {
         return newer(this.identity, var1);
      } catch (IOException var3) {
         return false;
      }
   }

   private void deliver(long var1, Runnable var3) {
      this.callbacks.execute(() -> {
         int var4 = M;
         UpdateService var10000 = this;
         if (var4 == 0) {
            if (this.closed) {
               return;
            }

            var10000 = this;
         }

         if (var10000.generation.get() == var1) {
            var3.run();
         }
      });
   }

   static ThreadFactory threads(String var0) {
      AtomicLong var1 = new AtomicLong();
      return var2 -> {
         Thread var3 = new Thread(var2, var0 + "-" + var1.incrementAndGet());
         var3.setDaemon(true);
         return var3;
      };
   }

   @Override
   public synchronized void close() {
      this.closed = true;
      this.generation.incrementAndGet();
      this.token.cancel();
      this.worker.shutdownNow();
      this.transport.close();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record Snapshot(
      UpdateService.State state,
      UpdateManifest.Release release,
      long downloaded,
      String message,
      boolean cached,
      boolean installable,
      long checkedAt,
      String installedNotice
   ) {
      public boolean busy() {
         int var1 = UpdateService.M;
         UpdateService.Snapshot var10000 = this;
         if (var1 == 0) {
            if (this.state == UpdateService.State.STARTING) {
               return true;
            }

            var10000 = this;
         }

         UpdateService.State var2 = var10000.state;
         if (var1 == 0) {
            if (var10000.state == UpdateService.State.CHECKING) {
               return true;
            }

            if (var1 != 0) {
               return this.state == UpdateService.State.CANCELLING;
            }

            var2 = this.state;
         }

         return var2 == UpdateService.State.DOWNLOADING ? true : this.state == UpdateService.State.CANCELLING;
      }
   }

   public enum State {
      STARTING(),
      CHECKING(),
      CURRENT(),
      AVAILABLE(),
      DOWNLOADING(),
      READY(),
      QUEUED(),
      CANCELLING(),
      ERROR();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
