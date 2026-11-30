package com.larpclient.update;

import com.larp.updater.Host;
import com.larp.updater.Identity;
import com.larp.updater.UpdateManifest;
import com.larpclient.gn;
import com.larpclient.gw;
import com.larpclient.kz;
import com.larpclient.mz;
import com.larpclient.rd;
import com.mojang.blaze3d.Blaze3D;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.time.Clock;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class UpdateRuntime {
   private static UpdateService service;
   private static volatile boolean loaderRetired;
   private static  String RETIRED;
   private static String unavailable;
   private static String dismissed;
   private static String shownReceipt;
   private static final int INSTALLER_LIMIT = 8388608;
   private static  String[] a;
   private static  String[] b;

   private UpdateRuntime() {
   }

   public static void start() {
      start(false);
   }

   public static void startLoader() {
      start(true);
   }

   private static synchronized void start(boolean var0) {
      java.nio.file.Path var17 = null;
      int var1 = UpdateService.M;
      if (service == null) {
         try {
            FabricLoader var2 = FabricLoader.getInstance();
            Identity var3 = new Identity(rd.i, rd.c, rd.V, rd.D, rd.C, rd.K, rd.p, rd.A);
            Host var4 = Host.current(((ModContainer)var2.getModContainer("fabricloader").orElseThrow()).getMetadata().getVersion().getFriendlyString());
            InputStream var6 = UpdateRuntime.class.getResourceAsStream("/assets/larp-client/updates/root.json");

            byte[] var5;
            try {
               InputStream var10000 = var6;
               if (var1 == 0) {
                  if (var6 == null) {
                     throw new IOException("Missing packaged update root");
                  }

                  var10000 = var6;
               }

               var5 = var10000.readNBytes(131073);
               if (var5.length > 131072) {
                  throw new IOException("Update root size limit");
               }
            } catch (Throwable var11) {
               if (var1 == 0 && var6 != null) {
                  try {
                     var6.close();
                  } catch (Throwable var10) {
                     var11.addSuppressed(var10);
                  }
               }

               throw var11;
            }

            Object var14 = var6;
            if (var1 == 0) {
               if (var6 != null) {
                  var6.close();
               }

               var14 = var2.getModContainer("larp-client").orElseThrow();
            }

            label62: {
               label61: {
                  label60: {
                     List var13 = ((ModContainer)var14).getOrigin().getPaths();
                     var14 = var13;
                     if (var1 == 0) {
                        if (var13.size() != 1) {
                           break label60;
                        }

                        var14 = var13;
                        if (var1 != 0) {
                           break label61;
                        }

                        var14 = var13.getFirst();
                     }

                     if (Files.isRegularFile((Path)var14, LinkOption.NOFOLLOW_LINKS)) {
                        var14 = var13.getFirst();
                        break label61;
                     }
                  }

                  var17 = null;
                  break label62;
               }

               var17 = (Path)var14;
            }

            Path var7 = var17;
            UpdateStore var8 = new UpdateStore(var2.getGameDir(), var7, var3, var0);
            UpdateTransport var9 = new UpdateTransport(gn::x, var0);
            service = new UpdateService(var3, var4, var5, var8, var9, Minecraft.getInstance()::execute, Clock.systemUTC(), (var0x, var1x) -> {
               int var2x = UpdateService.M;
               if (var1x == null) {
                  gw.C("Updates", var0x);
                  if (var2x == 0) {
                     return;
                  }
               }

               gw.F("Updates", var0x, var1x);
            });
            service.initialize(preferences().d);
            gw.C("Updates", "Updater initialized for {}/{}/{}/{}; public metadata only until a download is approved", var3.edition(), var3.minecraft(), var3.channel(), var3.flavor());
         } catch (Exception var12) {
            gw.F("Updates", "Update initialization failed; official manual download remains available", var12);
         }
      }
   }

   public static UpdateService service() {
      return service;
   }

   public static String unavailable() {
      return unavailable;
   }

   static kz preferences() {
      return mz.c();
   }

   public static void loaderRetired() {
      loaderRetired = true;
   }

   static String retirementMessage() {
      return loaderRetired ? "This Loader release is retired. Update here or use the official downloads page." : "";
   }

   public static void open(Screen var0) {
      Minecraft.getInstance().gui.setScreen(new UpdateScreen(var0));
   }

   public static void officialDownloads() {
      Blaze3D.openUri(URI.create("https://larpclient.com/download"));
   }

   public static boolean automatic(boolean var0) {
      int var10000 = UpdateService.M;
      boolean var2 = preferences().d;
      int var1 = var10000;
      preferences().d = var0;
      boolean var3 = mz.u();
      if (var1 == 0) {
         if (!var3) {
            preferences().d = var2;
            return false;
         }

         var3 = var0;
      }

      if (var1 == 0) {
         label24:
         if (var3) {
            UpdateService var4 = service;
            if (var1 == 0) {
               if (service == null) {
                  break label24;
               }

               var4 = service;
            }

            var4.check();
         }

         var3 = true;
      }

      return var3;
   }

   public static boolean skip() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return false;
         }

         var10000 = service;
      }

      if (var10000.snapshot().release() != null) {
         String var1 = preferences().P;
         if (var0 == 0) {
            preferences().P = service.snapshot().release().releaseId();
            if (!mz.u()) {
               preferences().P = var1;
               return false;
            }

            later();
         }

         return true;
      } else {
         return false;
      }
   }

   public static void later() {
      dismissed = noticeKey();
   }

   public static String primaryLabel() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return "Official downloads";
         }

         var10000 = service;
      }

      return primaryLabel(var10000.snapshot());
   }

   static String primaryLabel(UpdateService.Snapshot var0) {
      return switch (var0.state()) {
         case STARTING -> "Preparing updates";
         case CHECKING -> "Checking updates";
         case CANCELLING -> "Cancelling update";
         case AVAILABLE -> var0.installable() ? "Update" : "Official downloads";
         case DOWNLOADING -> "Cancel download";
         case READY -> "Update";
         case QUEUED -> "Cancel update";
         default -> "Check for updates";
      };
   }

   public static boolean primaryEnabled() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return true;
         }

         var10000 = service;
      }

      boolean var1 = primaryEnabled(var10000.snapshot());
      return var0 != 0 ? var1 : var1;
   }

   static boolean primaryEnabled(UpdateService.Snapshot var0) {
      int var1 = UpdateService.M;
      boolean var10000 = var0.busy();
      if (var1 == 0) {
         var10000 = !var10000 || var0.state() == UpdateService.State.DOWNLOADING;
      }

      return var10000;
   }

   public static void primary() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            officialDownloads();
            return;
         }

         var10000 = service;
      }

      label38: {
         label37: {
            label43: {
               UpdateService.Snapshot var1 = var10000.snapshot();
               int var2 = 0;
               if (var0 == 0) {
                  switch (var1.state()) {
                     case AVAILABLE:
                        var2 = (var1.installable() ? 1 : 0);
                        break;
                     case DOWNLOADING:
                     case QUEUED:
                        break label37;
                     case READY:
                        break label43;
                     default:
                        break label38;
                  }
               }

               if (var2 != 0) {
                  service.download();
                  if (var0 == 0) {
                     return;
                  }
               }

               officialDownloads();
               if (var0 == 0) {
                  return;
               }
            }

            service.queue();
            if (var0 == 0) {
               return;
            }
         }

         service.cancel();
         if (var0 == 0) {
            return;
         }
      }

      service.check();
   }

   public static String secondaryLabel() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return "Official downloads";
         }

         var10000 = service;
      }

      return secondaryLabel(var10000.snapshot());
   }

   static String secondaryLabel(UpdateService.Snapshot var0) {
      return switch (var0.state()) {
         case AVAILABLE -> "Check again";
         default -> "Official downloads";
         case READY -> "Cancel download";
         case ERROR -> clearable(var0) ? "Clear staged update" : "Official downloads";
      };
   }

   private static boolean clearable(UpdateService.Snapshot var0) {
      int var1 = UpdateService.M;
      boolean var10000 = var0.message().equals("Updates could not be checked. Try again later or use the official downloads page.");
      if (var1 == 0) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public static boolean secondaryEnabled() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return true;
         }

         var10000 = service;
      }

      return var10000.snapshot().state() != UpdateService.State.CANCELLING;
   }

   public static void secondary() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            officialDownloads();
            return;
         }

         var10000 = service;
      }

      label43: {
         UpdateService.Snapshot var1;
         label37: {
            label36: {
               var1 = var10000.snapshot();
               if (var0 == 0) {
                  switch (var1.state()) {
                     case AVAILABLE:
                        service.check();
                        break;
                     case DOWNLOADING:
                     case QUEUED:
                     default:
                        break label43;
                     case READY:
                        break label36;
                     case ERROR:
                        break label37;
                  }
               }

               if (var0 == 0) {
                  return;
               }
            }

            service.cancel();
            if (var0 == 0) {
               return;
            }
         }

         if (clearable(var1)) {
            service.cancel();
            if (var0 == 0) {
               return;
            }
         }

         officialDownloads();
         if (var0 == 0) {
            return;
         }
      }

      officialDownloads();
   }

   public static boolean skippable() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return false;
         }

         var10000 = service;
      }

      if (var0 == 0) {
         if (var10000.snapshot().state() != UpdateService.State.AVAILABLE) {
            return false;
         }

         var10000 = service;
      }

      if (var0 == 0) {
         if (var10000.snapshot().release() == null) {
            return false;
         }

         var10000 = service;
      }

      boolean var1 = var10000.snapshot().release().releaseId().equals(preferences().P);
      if (var0 == 0) {
         var1 = !var1;
      }

      return var1;
   }

   public static String offeredVersion() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return "";
         }

         var10000 = service;
      }

      return offeredVersion(var10000.snapshot());
   }

   static String offeredVersion(UpdateService.Snapshot var0) {
      if (var0.release() == null) {
         return "";
      }

      return switch (var0.state()) {
         case AVAILABLE, DOWNLOADING, READY, QUEUED -> var0.release().version();
         default -> "";
      };
   }

   public static String status() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return "Unavailable";
         }

         var10000 = service;
      }

      return status(var10000.snapshot());
   }

   static String status(UpdateService.Snapshot var0) {
      int var1 = UpdateService.M;

      return switch (var0.state()) {
         case STARTING -> "Preparing";
         case CHECKING -> "Checking";
         case CANCELLING -> "Cancelling";
         case AVAILABLE -> "Update available";
         case DOWNLOADING -> {
            long var4;
            label37: {
               label41: {
                  UpdateService.Snapshot var2 = var0;
                  if (var1 == 0) {
                     if (var0.release() == null) {
                        break label41;
                     }

                     var2 = var0;
                  }

                  var4 = var2.release().size();
                  if (var1 == 0) {
                     if (var4 <= 0L) {
                        break label41;
                     }

                     var4 = 100L;
                  }

                  var4 = Math.min(var4, var0.downloaded() * 100L / var0.release().size());
                  break label37;
               }

               var4 = 0L;
            }

            yield "Downloading " + var4 + "%";
         }
         case READY -> "Downloaded";
         case QUEUED -> "Installs when you close Minecraft";
         case ERROR -> "Failed";
         case CURRENT -> var0.release() == null ? "Not checked yet" : "Up to date";
      };
   }

   public static String statusDetail() {
      int var0 = UpdateService.M;
      String var10000;
      if (loaderRetired) {
         var10000 = "This Loader release is retired. Update here or use the official downloads page.";
      } else {
         UpdateService var1 = service;
         if (var0 == 0) {
            if (service == null) {
               return unavailable;
            }

            var1 = service;
         }

         var10000 = statusDetail(var1.snapshot());
      }

      return var10000;
   }

   static String statusDetail(UpdateService.Snapshot var0) {
      int var1 = UpdateService.M;
      UpdateService.Snapshot var10000 = var0;
      if (var1 == 0) {
         if (var0.state() == UpdateService.State.ERROR) {
            return var0.message();
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.busy()) {
            return "";
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.state() == UpdateService.State.QUEUED) {
            return "";
         }

         var10000 = var0;
      }

      label86: {
         String var2 = var10000.message();
         String var3 = var2;
         if (var1 == 0) {
            if (var2.equals("Check for a newer version")) {
               break label86;
            }

            var3 = var2;
         }

         if (var1 == 0) {
            if (var3.equals("You are using the current version")) {
               break label86;
            }

            var3 = var2;
         }

         String var10001 = "A signed update is available";
         if (var1 == 0) {
            if (var3.equals(var10001)) {
               break label86;
            }

            var3 = var2;
            if (var1 != 0) {
               return var2;
            }

            var10001 = "The downloaded update is verified. Press Update to install it when you close Minecraft.";
         }

         if (!var3.equals(var10001)) {
            return var2;
         }
      }

      var10000 = var0;
      if (var1 == 0) {
         if (var0.state() != UpdateService.State.AVAILABLE) {
            if (var1 != 0) {
               return var0.installable() ? "Press Update and it installs when you close Minecraft." : "This install can't update itself. Use the official downloads page.";
            }

            if (var0.state() != UpdateService.State.READY) {
               return "";
            }
         }

         var10000 = var0;
      }

      return var10000.installable() ? "Press Update and it installs when you close Minecraft." : "This install can't update itself. Use the official downloads page.";
   }

   public static String releaseNotes() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return "";
         }

         var10000 = service;
      }

      return releaseNotes(var10000.snapshot().release());
   }

   static String releaseNotes(UpdateManifest.Release var0) {
      java.lang.StringBuilder var5 = null;
      int var1 = UpdateService.M;
      if (var0 == null) {
         return "";
      }

      StringBuilder var2 = new StringBuilder(var0.title());
      UpdateManifest.Release var10000 = var0;
      if (var1 == 0) {
         if (!var0.summary().isBlank()) {
            var2.append('\n').append(var0.summary());
         }

         var10000 = var0;
      }

      Iterator var3 = var10000.notes().iterator();

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            var5 = var2;
            if (var1 != 0) {
               break;
            }

            var2.append("\n\u2022 ").append(var4);
            if (var1 == 0) {
               continue;
            }
         }

         var5 = var2;
         break;
      }

      return var5.toString();
   }

   public static boolean notice() {
      return UpdateNotices.visible(noticeKey(), dismissed, preferences().P);
   }

   private static String noticeKey() {
      int var0;
      UpdateService.Snapshot var2;
      label33: {
         var0 = UpdateService.M;
         UpdateService var10000 = service;
         if (var0 == 0) {
            if (service == null) {
               var2 = null;
               break label33;
            }

            var10000 = service;
         }

         var2 = var10000.snapshot();
      }

      String var1 = UpdateNotices.key(var2, preferences().B, shownReceipt);
      boolean var3 = loaderRetired;
      if (var0 == 0) {
         if (!loaderRetired) {
            return var1;
         }

         if (var0 != 0) {
            return var1;
         }

         var3 = var1.startsWith("pending:");
      }

      return !var3 ? "loader-retired" : var1;
   }

   public static String noticeAction() {
      int var0 = UpdateService.M;
      String var10000 = noticeKey();
      if (var0 == 0) {
         var10000 = var10000.startsWith("installed:") ? "What's new" : "View update";
      }

      return var10000;
   }

   public static String noticeDetail() {
      com.larp.updater.UpdateManifest.Release var3 = null;
      int var0 = UpdateService.M;
      String var10000 = noticeKey();
      if (var0 == 0) {
         if (var10000.equals("loader-retired")) {
            return "Update to restore feature delivery";
         }

         var10000 = noticeKey();
      }

      if (var0 == 0) {
         if (!var10000.startsWith("installed:")) {
            label36: {
               UpdateService var2 = service;
               if (var0 == 0) {
                  if (service == null) {
                     var3 = null;
                     break label36;
                  }

                  var2 = service;
               }

               var3 = var2.snapshot().release();
            }

            UpdateManifest.Release var1 = var3;
            UpdateManifest.Release var4 = var1;
            if (var0 == 0) {
               if (var1 == null) {
                  return "Client updates";
               }

               var4 = var1;
            }

            return "Version " + var4.version() + " / " + var1.minecraft();
         }

         var10000 = "What's new in this version";
      }

      return var10000;
   }

   public static String noticeTitle() {
      int var0 = UpdateService.M;
      String var10000 = noticeKey();
      if (var0 == 0) {
         if (!var10000.equals("loader-retired")) {
            UpdateService var2 = service;
            if (var0 == 0) {
               if (service == null) {
                  return "Updates";
               }

               var2 = service;
            }

            UpdateService.Snapshot var1 = var2.snapshot();
            int var3 = (noticeKey().startsWith("installed:") ? 1 : 0);
            if (var0 == 0) {
               if (var3 != 0) {
                  var10000 = var1.installedNotice();
                  if (var0 == 0) {
                     if (var10000.startsWith("local-restore:")) {
                        return "Previous build restored";
                     }

                     var10000 = service.identity().version();
                  }

                  return "Updated to " + var10000;
               }

            }
            return switch (var1.state()) {
               case DOWNLOADING -> "Downloading update";
               case READY -> "Update downloaded";
               case QUEUED -> "Updates on close";
               default -> "Update available";
            };
         }

         var10000 = "Loader release retired";
      }

      return var10000;
   }

   public static void noticeShown() {
      int var0 = UpdateService.M;
      String var10000 = noticeKey();
      if (var0 == 0) {
         if (!var10000.startsWith("installed:")) {
            return;
         }

         var10000 = service.snapshot().installedNotice();
      }

      String var1;
      label42: {
         var1 = var10000;
         var10000 = var1;
         if (var0 == 0) {
            if (var1.equals(shownReceipt)) {
               return;
            }

            var10000 = var1;
            if (var0 != 0) {
               break label42;
            }

            shownReceipt = var1;
            var10000 = var1;
         }

         if (var10000.equals(preferences().B)) {
            return;
         }

         var10000 = preferences().B;
      }

      String var2 = var10000;
      kz var5 = preferences();
      if (var0 == 0) {
         var5.B = var1;
         if (mz.u()) {
            return;
         }

         var5 = preferences();
      }

      var5.B = var2;
   }

   public static void stop() {
      int var0 = UpdateService.M;
      UpdateService var10000 = service;
      if (var0 == 0) {
         if (service == null) {
            return;
         }

         var10000 = service;
      }

      boolean var1 = var10000.snapshot().state() == UpdateService.State.QUEUED;
      service.close();
      if (var1) {
         try {
            InputStream var2 = UpdateRuntime.class.getResourceAsStream("/assets/larp-client/updates/LarpUpdater.jar");

            try {
               InputStream var8 = var2;
               if (var0 == 0) {
                  if (var2 == null) {
                     throw new IOException("Bundled installer is missing");
                  }

                  var8 = var2;
               }

               byte[] var3 = var8.readNBytes(8388609);
               if (var0 == 0) {
                  if (var3.length > 8388608) {
                     throw new IOException("Bundled installer size limit");
                  }

                  service.launchInstaller(var3, installerJava());
                  if (var0 != 0) {
                     return;
                  }

                  gw.C("Updates", "Installer started; version {} installs after Minecraft exits", service.snapshot().release().version());
               }
            } catch (Throwable var6) {
               if (var0 == 0 && var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var2 != null) {
               var2.close();
            }
         } catch (Exception var7) {
            gw.F("Updates", "Could not start the installer; the approved update stays queued for the next close", var7);
         }
      }
   }

   static Path installerJava() {
      Path var1 = ProcessHandle.current()
         .info()
         .command()
         .map(var0x -> Path.of(var0x))
         .orElseGet(() -> Path.of(System.getProperty("java.home"), "bin", "java"));
      int var10000 = UpdateService.M;
      Path var2 = var1.resolveSibling("javaw.exe");
      int var0 = var10000;
      Path var3 = var1.getFileName();
      if (var0 == 0) {
         if (!var3.toString().equalsIgnoreCase("java.exe")) {
            return var1;
         }

         var3 = var2;
      }

      if (var0 != 0) {
         return var3;
      } else {
         return Files.isRegularFile(var3) ? var2 : var1;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
