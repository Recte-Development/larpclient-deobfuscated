package com.larpclient.update;

import com.google.gson.JsonObject;
import com.larp.updater.Host;
import com.larp.updater.Identity;
import com.larp.updater.StrictJson;
import com.larp.updater.UpdateManifest;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class UpdateStore {
   static final String TARGET = "mods/LarpClient.jar";
   private final Path game;
   private final Path directory;
   private final Path coordination;
   private final Identity installed;
   private final Path origin;
   private final boolean loader;
   static List<UpdateStore.RuntimeLease> LEASES;
   private static  String[] a;
   private static  String[] b;

   UpdateStore(Path var1, Path var2, Identity var3) throws IOException {
      this(var1, var2, var3, false);
   }

   UpdateStore(Path var1, Path var2, Identity var3, boolean var4) throws IOException {
      com.larpclient.update.UpdateStore var7 = null;
      int var5;
      UpdateStore var6;
      Path var8;
      label35: {
         label38: {
            int var10000 = UpdateService.M;

            var5 = var10000;
            var6 = this;
            var8 = var1.toAbsolutePath().normalize();
            if (var5 == 0) {
               this.game = var8;
               safeAncestors(this.game);
               if (!Files.isDirectory(this.game, LinkOption.NOFOLLOW_LINKS)) {
                  throw new IOException("Game directory is unavailable");
               }

               var6 = this;
               var7 = this;
               if (var5 != 0) {
                  break label38;
               }

               var8 = this.game.resolve("config/larp-client/updates");
            }

            this.coordination = var8;
            var6 = this;
            if (var4) {
               var8 = this.coordination.resolveSibling("loader-updates");
               break label35;
            }

            var7 = this;
         }

         var8 = var7.coordination;
      }

      label24: {
         this.directory = var8;
         this.loader = var4;
         var8 = var2;
         if (var5 == 0) {
            if (var2 == null) {
               var8 = null;
               break label24;
            }

            var8 = var2.toAbsolutePath();
         }

         var8 = var8.normalize();
      }

      this.origin = var8;
      this.installed = var3;
      this.ensureDirectory();
   }

   Path file(String var1) throws IOException {
      java.nio.file.Path var5 = null;
      int var2 = UpdateService.M;
      String var10000 = var1;
      if (var2 == 0) {
         if (!var1.matches("[A-Za-z0-9._-]+")) {
            throw new IOException("Unsafe update filename");
         }

         var10000 = var1;
      }

      label39: {
         label38: {
            String var10001 = "update.lock";
            if (var2 == 0) {
               if (var10000.equals(var10001)) {
                  break label38;
               }

               var10000 = var1;
               var10001 = "runtime-";
            }

            if (!var10000.startsWith(var10001)) {
               var5 = this.directory;
               break label39;
            }
         }

         var5 = this.coordination;
      }

      Path var3 = var5;
      safeAncestors(var3);
      Path var4 = var3.resolve(var1);
      Path var6 = var4;
      if (var2 == 0) {
         if (Files.exists(var4, LinkOption.NOFOLLOW_LINKS)) {
            if (var2 != 0) {
               return var4;
            }

            if (!attributes(var4).isRegularFile()) {
               throw new IOException("Update state is not a regular file");
            }
         }

         var6 = var4;
      }

      return var6;
   }

   static void safeAncestors(Path var0) throws IOException {
      int var10000 = UpdateService.M;
      Path var2 = var0.toAbsolutePath().normalize();
      Path var3 = var2.getRoot();
      int var1 = var10000;

      for (Path var5 : var2) {
         var3 = var3.resolve(var5);
         Path var6 = var3;
         if (var1 == 0) {
            if (Files.isSymbolicLink(var3)) {
               throw new IOException("Symbolic links are not permitted in update paths");
            }

            var6 = var3;
         }

         label45: {
            if (var1 == 0) {
               if (!Files.exists(var6, LinkOption.NOFOLLOW_LINKS)) {
                  break label45;
               }

               var6 = var3;
            }

            if (var1 == 0) {
               if (var6.equals(var2)) {
                  break label45;
               }

               var6 = var3;
            }

            if (!Files.isDirectory(var6, LinkOption.NOFOLLOW_LINKS)) {
               throw new IOException("Invalid update directory ancestor");
            }
         }

         if (var1 != 0) {
            break;
         }
      }
   }

   private void ensureDirectory() throws IOException {
      int var1;
      List<Path> var4;
      label24: {
         var1 = UpdateService.M;
         UpdateStore var10000 = this;
         if (var1 == 0) {
            if (this.loader) {
               var4 = List.of(this.directory, this.coordination);
               break label24;
            }

            var10000 = this;
         }

         var4 = List.of(var10000.directory);
      }

      for (Path var3 : var4) {
         safeAncestors(var3);
         Files.createDirectories(var3);
         safeAncestors(var3);
         if (var1 != 0) {
            break;
         }
      }
   }

   private static BasicFileAttributes attributes(Path var0) throws IOException {
      int var10000 = UpdateService.M;
      BasicFileAttributes var2 = Files.readAttributes(var0, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
      int var1 = var10000;
      BasicFileAttributes var3 = var2;
      if (var1 == 0) {
         if (var2.isSymbolicLink()) {
            throw new IOException("Symbolic update state");
         }

         var3 = var2;
      }

      return var3;
   }

   <T> T locked(UpdateStore.Work<T> var1) throws IOException {
      int var10000 = UpdateService.M;
      Path var3 = this.file("update.lock");
      int var2 = var10000;
      FileChannel var4 = FileChannel.open(var3, StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);

      Object var7;
      try {
         label81: {
            FileLock var5;
            try {
               var5 = var4.tryLock();
            } catch (OverlappingFileLockException var11) {
               throw new IOException("Another update operation is active");
            }

            FileLock var14 = var5;
            if (var2 == 0) {
               if (var5 == null) {
                  throw new IOException("Another update operation is active");
               }

               var14 = var5;
            }

            FileLock var6 = var14;

            try {
               safeAncestors(this.directory);
               var7 = var1.run();
            } catch (Throwable var12) {
               if (var2 == 0 && var6 != null) {
                  try {
                     var6.close();
                  } catch (Throwable var10) {
                     var12.addSuppressed(var10);
                  }
               }

               throw var12;
            }

            FileLock var15 = var6;
            if (var2 == 0) {
               if (var6 == null) {
                  break label81;
               }

               var15 = var6;
            }

            var15.close();
         }
      } catch (Throwable var13) {
         if (var2 == 0 && var4 != null) {
            try {
               var4.close();
            } catch (Throwable var9) {
               var13.addSuppressed(var9);
            }
         }

         throw var13;
      }

      Object var16 = var4;
      if (var2 == 0) {
         if (var4 != null) {
            var4.close();
         }

         var16 = var7;
      }

      return (T)var16;
   }

   byte[] read(String var1) throws IOException {
      int var10000 = UpdateService.M;
      Path var3 = this.file(var1);
      int var2 = var10000;
      Path var13 = var3;
      if (var2 == 0) {
         if (!Files.exists(var3, LinkOption.NOFOLLOW_LINKS)) {
            return null;
         }

         var13 = var3;
      }

      BasicFileAttributes var4 = attributes(var13);
      BasicFileAttributes var14 = var4;
      if (var2 == 0) {
         if (!var4.isRegularFile()) {
            throw new IOException("Update state size limit");
         }

         var14 = var4;
      }

      if (var14.size() <= 131072L) {
         FileChannel var5 = FileChannel.open(var3, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS);

         byte[] var8;
         try {
            label105: {
               InputStream var6 = Channels.newInputStream(var5);

               try {
                  byte[] var7 = var6.readNBytes(131073);
                  byte[] var15 = var7;
                  if (var2 == 0) {
                     if (var7.length > 131072) {
                        throw new IOException("Update state changed while reading");
                     }

                     var15 = var7;
                  }

                  if (var2 == 0) {
                     if (var15.length != var4.size()) {
                        throw new IOException("Update state changed while reading");
                     }

                     var15 = var7;
                  }

                  var8 = var15;
               } catch (Throwable var11) {
                  if (var2 == 0 && var6 != null) {
                     try {
                        var6.close();
                     } catch (Throwable var10) {
                        var11.addSuppressed(var10);
                     }
                  }

                  throw var11;
               }

               InputStream var16 = var6;
               if (var2 == 0) {
                  if (var6 == null) {
                     break label105;
                  }

                  var16 = var6;
               }

               var16.close();
            }
         } catch (Throwable var12) {
            if (var2 == 0 && var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var9) {
                  var12.addSuppressed(var9);
               }
            }

            throw var12;
         }

         FileChannel var17 = var5;
         if (var2 == 0) {
            if (var5 == null) {
               return var8;
            }

            var17 = var5;
         }

         var17.close();
         return var8;
      } else {
         throw new IOException("Update state size limit");
      }
   }

   JsonObject json(String var1) throws IOException {
      int var10000 = UpdateService.M;
      byte[] var3 = this.read(var1);
      int var2 = var10000;
      byte[] var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return StrictJson.object(var4);
   }

   void write(String var1, JsonObject var2) throws IOException {
      this.write(var1, var2.toString().getBytes(StandardCharsets.UTF_8));
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void write(String var1, byte[] var2) throws IOException {
      int var3 = UpdateService.M;
      if (var2.length > 131072) {
         throw new IOException("Update state size limit");
      }

      Path var4 = this.file(var1);
      Path var5 = Files.createTempFile(var4.getParent(), "state-", ".tmp");
      boolean var13 = false /* VF: Semaphore variable */;

      try {
         var13 = true;
         FileChannel var6 = FileChannel.open(var5, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);

         FileChannel var10000;
         label97: {
            try {
               ByteBuffer var7 = ByteBuffer.wrap(var2);

               while (var7.hasRemaining()) {
                  var10000 = var6;
                  if (var3 != 0) {
                     break label97;
                  }

                  var6.write(var7);
                  if (var3 != 0) {
                     break;
                  }
               }

               var6.force(true);
               if (var3 != 0) {
                  var13 = false;
                  return;
               }
            } catch (Throwable var15) {
               if (var3 == 0 && var6 != null) {
                  try {
                     var6.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }
               }

               throw var15;
            }

            var10000 = var6;
         }

         if (var10000 != null) {
            var6.close();
         }

         this.file(var1);
         Files.move(var5, var4, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         syncDirectory(var4.getParent());
         var13 = false;
      } finally {
         if (var13) {
            Files.deleteIfExists(var5);
         }
      }

      Files.deleteIfExists(var5);
   }

   void syncDirectory() {
      syncDirectory(this.directory);
   }

   private static void syncDirectory(Path var0) {
      int var1 = UpdateService.M;

      try {
         FileChannel var2 = FileChannel.open(var0, StandardOpenOption.READ);

         try {
            var2.force(true);
            if (var1 != 0) {
               return;
            }
         } catch (Throwable var6) {
            if (var1 == 0 && var2 != null) {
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
      } catch (IOException | UnsupportedOperationException var7) {
      }
   }

   void delete(String var1) throws IOException {
      Files.deleteIfExists(this.file(var1));
   }

   void cancelStaged() throws IOException {
      this.delete("pending.json");
      this.syncDirectory();
      this.delete("artifact.bin");
      this.delete("manifest.json");
      this.delete("download.part");
   }

   UpdateStore.Floor floor() throws IOException {
      int var10 = 0;
      java.lang.String var9 = null;
      int var1 = UpdateService.M;
      JsonObject var2 = this.json("trust-state.json");
      if (var1 == 0) {
         if (var2 == null) {
            UpdateStore var13;
            label109: {
               var13 = this;
               String var14 = "registration.json";
               if (var1 == 0) {
                  if (this.read(var14) != null) {
                     throw new IOException("Previously initialized update trust state is missing");
                  }

                  var13 = this;
                  if (var1 != 0) {
                     break label109;
                  }

                  var14 = "cached-manifest.json";
               }

               if (var13.read(var14) != null) {
                  throw new IOException("Previously initialized update trust state is missing");
               }

               var13 = this;
            }

            String var15 = "manifest.json";
            if (var1 == 0) {
               if (var13.read(var15) != null) {
                  throw new IOException("Previously initialized update trust state is missing");
               }

               var13 = this;
               var15 = "pending.json";
            }

            if (var1 == 0) {
               if (var13.read(var15) != null) {
                  throw new IOException("Previously initialized update trust state is missing");
               }

               var13 = this;
               var15 = "receipt.json";
            }

            if (var13.read(var15) == null) {
               return new UpdateStore.Floor(0L, 0L, "", "");
            }

            throw new IOException("Previously initialized update trust state is missing");
         }

         StrictJson.fields(var2, "schema", "authorityVersion", "sequence", "releaseId", "sha256");
         schema(var2);
      }

      long var3;
      long var5;
      String var7;
      String var8;
      long var12;
      long var10001;
      label111: {
         label112: {
            label113: {
               label114: {
                  var3 = StrictJson.number(var2, "authorityVersion", 0L, Long.MAX_VALUE);
                  var5 = StrictJson.number(var2, "sequence", 0L, Long.MAX_VALUE);
                  var7 = StrictJson.string(var2, "releaseId", 128);
                  var8 = StrictJson.string(var2, "sha256", 64);
                  long var16;
                  int var10000 = (var16 = var5 - 0L) == 0L ? 0 : (var16 < 0L ? -1 : 1);
                  if (var1 == 0) {
                     if (!(var10000 != 0)) {
                        String var11 = var7;
                        if (var1 == 0) {
                           if (!var7.isEmpty()) {
                              throw new IOException("Invalid update trust binding");
                           }

                           var11 = var8;
                        }

                        var10 = (var11.isEmpty() ? 1 : 0);
                        if (var1 != 0) {
                           break label112;
                        }

                        if (var10 == 0) {
                           throw new IOException("Invalid update trust binding");
                        }
                        break label113;
                     }

                     var9 = var7;
                     if (var1 != 0) {
                        break label114;
                     }

                     var10000 = (var7.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,127}") ? 1 : 0);
                  }

                  if (!(var10000 != 0)) {
                     throw new IOException("Invalid update trust binding");
                  }

                  var9 = var8;
               }

               var10 = (var9.matches("[0-9a-f]{64}") ? 1 : 0);
               if (var1 != 0) {
                  break label112;
               }

               if (var10 == 0) {
                  throw new IOException("Invalid update trust binding");
               }
            }

            var12 = var5;
            var10001 = 0L;
            if (var1 != 0) {
               break label111;
            }

            long var17;
            var10 = (byte)((var17 = var5 - 0L) == 0L ? 0 : (var17 < 0L ? -1 : 1));
         }

         if (var10 <= 0) {
            return new UpdateStore.Floor(var3, var5, var7, var8);
         }

         var12 = var3;
         var10001 = 0L;
      }

      if (var12 == var10001) {
         throw new IOException("Release sequence has no retained signing authority");
      } else {
         return new UpdateStore.Floor(var3, var5, var7, var8);
      }
   }

   UpdateManifest.Verified verify(byte[] var1, byte[] var2, Host var3, Instant var4) throws IOException {
      int var5;
      UpdateStore.Floor var6;
      UpdateManifest.Verified var7;
      UpdateManifest.Release var8;
      UpdateManifest.Release var10;
      label37: {
         var6 = this.floor();
         var7 = UpdateManifest.verify(var1, var2, this.installed, var3, var4, var6.authority(), var6.sequence());
         int var10000 = UpdateService.M;
         var8 = var7.release();
         var5 = var10000;
         int var9 = (this.loader ? 1 : 0);
         if (var5 == 0) {
            if (this.loader != var8.loaderRelease()) {
               throw new IOException("Update distribution does not match this install");
            }

            var10 = var8;
            if (var5 != 0) {
               break label37;
            }

            long var12;
            var9 = (var12 = var8.sequence() - var6.sequence()) == 0L ? 0 : (var12 < 0L ? -1 : 1);
         }

         if (var9 != 0) {
            return var7;
         }

         var10 = var8;
      }

      String var11 = var10.releaseId();
      UpdateStore.Floor var10001 = var6;
      if (var5 == 0) {
         if (!var11.equals(var6.releaseId())) {
            throw new IOException("Conflicting release at retained sequence");
         }

         var11 = var8.sha256();
         var10001 = var6;
      }

      if (!var11.equals(var10001.sha256())) {
         throw new IOException("Conflicting release at retained sequence");
      } else {
         return var7;
      }
   }

   void retain(UpdateManifest.Verified var1) throws IOException {
      UpdateManifest.Release var2 = var1.release();
      JsonObject var3 = object();
      var3.addProperty("authorityVersion", var1.authorityVersion());
      var3.addProperty("sequence", var2.sequence());
      var3.addProperty("releaseId", var2.releaseId());
      var3.addProperty("sha256", var2.sha256());
      this.write("trust-state.json", var3);
   }

   boolean registered() throws IOException {
      com.google.gson.JsonObject var9 = null;
      com.larpclient.update.UpdateStore var12 = null;
      int var10000 = UpdateService.M;
      JsonObject var2 = this.json("registration.json");
      int var1 = var10000;
      if (var2 != null && this.origin != null) {
         label93: {
            StrictJson.fields(var2, "schema", "gameDir", "target", "identity", "host");
            schema(var2);
            var9 = var2;
            String var10001 = "gameDir";
            if (var1 == 0) {
               if (!StrictJson.string(var2, var10001, 4096).equals(this.game.toString())) {
                  throw new IOException("Update helper registration belongs to another instance");
               }

               var9 = var2;
               if (var1 != 0) {
                  break label93;
               }

               var10001 = "target";
            }

            if (!StrictJson.string(var9, var10001, 128).equals("mods/LarpClient.jar")) {
               throw new IOException("Update helper registration belongs to another instance");
            }

            var9 = StrictJson.child(var2, "identity");
         }

         JsonObject var3 = var9;
         StrictJson.fields(
            var3, "product", "edition", "minecraft", "loader", "channel", "flavor", "version", "buildId"
         );

         Identity var4;
         try {
            var4 = new Identity(
               StrictJson.string(var3, "product", 128),
               StrictJson.string(var3, "edition", 128),
               StrictJson.string(var3, "minecraft", 128),
               StrictJson.string(var3, "loader", 128),
               StrictJson.string(var3, "channel", 128),
               StrictJson.string(var3, "flavor", 128),
               StrictJson.string(var3, "version", 128),
               StrictJson.string(var3, "buildId", 128)
            );
         } catch (IllegalArgumentException var8) {
            throw new IOException("Invalid helper build identity", var8);
         }

         JsonObject var5 = StrictJson.child(var2, "host");
         StrictJson.fields(var5, "platform", "javaVersion", "loaderVersion");

         try {
            new Host(
               StrictJson.string(var5, "platform", 32),
               (int)StrictJson.number(var5, "javaVersion", 21L, 99L),
               StrictJson.string(var5, "loaderVersion", 128)
            );
         } catch (IllegalArgumentException var7) {
            throw new IOException("Invalid helper host", var7);
         }

         Path var6 = this.game.resolve("mods/LarpClient.jar");
         safeAncestors(var6);
         Identity var10 = this.installed;
         if (var1 == 0) {
            if (!this.installed.sameStream(var4)) {
               return false;
            }

            var10 = this.installed;
         }

         label96: {
            String var11 = var10.buildId();
            Identity var15 = var4;
            if (var1 == 0) {
               if (!var11.equals(var4.buildId())) {
                  return false;
               }

               var12 = this;
               if (var1 != 0) {
                  break label96;
               }

               var11 = this.installed.version();
               var15 = var4;
            }

            if (!var11.equals(var15.version())) {
               return false;
            }

            var12 = this;
         }

         Path var13 = var12.origin;
         if (var1 == 0) {
            if (!var12.origin.equals(var6)) {
               return false;
            }

            var13 = var6;
         }

         boolean var14 = Files.isRegularFile(var13, LinkOption.NOFOLLOW_LINKS);
         return var1 != 0 ? var14 : var14;
      } else {
         return false;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   boolean installable() throws IOException {
      int var1;
      label65: {
         var1 = UpdateService.M;
         UpdateStore var10000 = this;
         if (var1 == 0) {
            if (this.origin == null) {
               return false;
            }

            try {
               var10000 = this;
            } catch (IOException var4) {
               break label65;
            }
         }

         try {
            label60: {
               boolean var5 = var10000.registered();
               if (var1 == 0) {
                  if (!var5) {
                     break label60;
                  }

                  var5 = true;
               }

               return var5;
            }
         } catch (IOException var3) {
         }
      }

      UpdateStore var7;
      label70: {
         Path var6 = this.game;
         if (var1 == 0) {
            if (!this.game.resolve("mods").equals(this.origin.getParent())) {
               return false;
            }

            var7 = this;
            if (var1 != 0) {
               break label70;
            }

            var6 = this.origin.getFileName();
         }

         if (!var6.toString().toLowerCase(Locale.ROOT).endsWith(".jar")) {
            return false;
         }

         var7 = this;
      }

      if (var1 == 0) {
         if (!Files.isRegularFile(var7.origin, LinkOption.NOFOLLOW_LINKS)) {
            return false;
         }

         var7 = this;
      }

      boolean var8 = Files.isWritable(var7.origin);
      return var1 != 0 ? var8 : var8;
   }

   List<String> installerCommand(Path var1, Path var2, String var3) throws IOException {
      int var4 = UpdateService.M;
      if (this.origin == null) {
         throw new IOException("Loaded client JAR is unavailable");
      }

      ProcessHandle var5 = ProcessHandle.current();
      long var6 = var5.info().startInstant().orElseThrow(() -> new IOException("Cannot establish current process start time")).toEpochMilli();
      ArrayList var8 = new ArrayList<>(
         List.of(
            var1.toString(),
            "-jar",
            var2.toString(),
            "apply-after-exit",
            "--game-dir",
            this.game.toString(),
            "--jar",
            this.origin.toString(),
            "--loader-version",
            var3,
            "--pid",
            Long.toString(var5.pid()),
            "--started-at",
            Long.toString(var6)
         )
      );
      if (var4 == 0 && this.loader) {
         var8.addAll(List.of("--stream", "loader"));
      }

      return var8;
   }

   void launchInstaller(byte[] var1, Path var2, String var3) throws IOException {
      Path var4 = this.file("LarpUpdater.jar");
      Path var5 = Files.createTempFile(this.directory, "installer-", ".tmp");

      try {
         Files.write(var5, var1);
         Files.move(var5, var4, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
      } finally {
         Files.deleteIfExists(var5);
      }

      new ProcessBuilder(this.installerCommand(var2, var4, var3))
         .directory(this.directory.toFile())
         .redirectErrorStream(true)
         .redirectOutput(this.file("installer.log").toFile())
         .start();
   }

   void retainCheckedAt(UpdateManifest.Release var1, Instant var2) throws IOException {
      JsonObject var3 = object();
      var3.addProperty("checkedAt", var2.getEpochSecond());
      var3.addProperty("releaseId", var1.releaseId());
      var3.addProperty("sha256", var1.sha256());
      this.write("cached-status.json", var3);
   }

   long cacheCheckedAt(UpdateManifest.Release var1, Instant var2) throws IOException {
      int var3 = UpdateService.M;
      JsonObject var4 = this.json("cached-status.json");
      if (var3 == 0) {
         if (var4 == null) {
            return 0L;
         }

         StrictJson.fields(var4, "schema", "checkedAt", "releaseId", "sha256");
         schema(var4);
      }

      long var5;
      JsonObject var7;
      String var10001;
      label35: {
         var5 = StrictJson.number(var4, "checkedAt", 1L, Long.MAX_VALUE);
         long var8;
         int var10000 = (var8 = var5 - (var2.getEpochSecond() + 300L)) == 0L ? 0 : (var8 < 0L ? -1 : 1);
         if (var3 == 0) {
            if (var10000 > 0) {
               throw new IOException("Cached check timestamp binding mismatch");
            }

            var7 = var4;
            var10001 = "releaseId";
            if (var3 != 0) {
               break label35;
            }

            var10000 = (StrictJson.identifier(var4, var10001).equals(var1.releaseId()) ? 1 : 0);
         }

         if (var10000 == 0) {
            throw new IOException("Cached check timestamp binding mismatch");
         }

         var7 = var4;
         var10001 = "sha256";
      }

      if (StrictJson.string(var7, var10001, 64).equals(var1.sha256())) {
         return var5;
      } else {
         throw new IOException("Cached check timestamp binding mismatch");
      }
   }

   UpdateStore.Receipt receipt() throws IOException {
      int var1 = UpdateService.M;
      JsonObject var2 = this.json("receipt.json");
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         StrictJson.fields(var2, "schema", "releaseId", "buildId", "version", "sha256", "installedAt", "previousBuildId");
         schema(var2);
      }

      String var3 = StrictJson.identifier(var2, "releaseId");
      String var4 = StrictJson.identifier(var2, "buildId");
      String var5 = StrictJson.string(var2, "version", 128);
      String var6 = StrictJson.string(var2, "sha256", 64);
      String var10000 = StrictJson.identifier(var2, "previousBuildId");
      if (var1 == 0) {
         StrictJson.number(var2, "installedAt", 1L, Long.MAX_VALUE);
         if (!var6.matches("[0-9a-f]{64}")) {
            throw new IOException("Invalid installation receipt");
         }

         var10000 = var4;
      }

      Identity var10001 = this.installed;
      if (var1 == 0) {
         if (!var10000.equals(this.installed.buildId())) {
            return null;
         }

         var10000 = var5;
         var10001 = this.installed;
      }

      return var10000.equals(var10001.version()) ? new UpdateStore.Receipt(var3, var4, var5, var6) : null;
   }

   void queue(UpdateManifest.Release var1, Instant var2) throws IOException {
      if (!this.installable()) {
         throw new IOException("This client cannot install updates in place; use the official download page");
      }

      JsonObject var3 = object();
      var3.addProperty("releaseId", var1.releaseId());
      var3.addProperty("buildId", var1.buildId());
      var3.addProperty("sha256", var1.sha256());
      var3.addProperty("artifactId", var1.artifactId());
      var3.addProperty("target", "mods/LarpClient.jar");
      var3.addProperty("approvedAt", var2.getEpochSecond());
      this.write("pending.json", var3);
   }

   boolean pending(UpdateManifest.Release var1, Instant var2) throws IOException {
      java.lang.String var10000 = null;
      long var9 = 0;
      int var3 = UpdateService.M;
      JsonObject var4 = this.json("pending.json");
      if (var3 == 0) {
         if (var4 == null) {
            return false;
         }

         StrictJson.fields(var4, "schema", "releaseId", "buildId", "sha256", "artifactId", "target", "approvedAt");
         schema(var4);
      }

      long var5;
      JsonObject var7;
      label94: {
         label95: {
            var5 = StrictJson.number(var4, "approvedAt", 1L, Long.MAX_VALUE);
            var10000 = StrictJson.identifier(var4, "releaseId");
            String var10001 = var1.releaseId();
            if (var3 == 0) {
               if (!var10000.equals(var10001)) {
                  throw new IOException("Queued approval does not match verified update");
               }

               var10000 = StrictJson.identifier(var4, "buildId");
               if (var3 != 0) {
                  break label95;
               }

               var10001 = var1.buildId();
            }

            if (!var10000.equals(var10001)) {
               throw new IOException("Queued approval does not match verified update");
            }

            var7 = var4;
            if (var3 != 0) {
               break label94;
            }

            var10000 = StrictJson.string(var4, "sha256", 64);
         }

         if (!var10000.equals(var1.sha256())) {
            throw new IOException("Queued approval does not match verified update");
         }

         var7 = var4;
      }

      String var11 = "artifactId";
      if (var3 == 0) {
         if (!StrictJson.identifier(var7, var11).equals(var1.artifactId())) {
            throw new IOException("Queued approval does not match verified update");
         }

         var7 = var4;
         var11 = "target";
      }

      byte var8 = (byte)(StrictJson.string(var7, var11, 128).equals("mods/LarpClient.jar") ? 1 : 0);
      if (var3 == 0) {
         if (var8 == 0) {
            throw new IOException("Queued approval does not match verified update");
         }

         var8 = (byte)(this.installable() ? 1 : 0);
      }

      label98: {
         if (var3 == 0) {
            if (var8 == 0) {
               return false;
            }

            var9 = var5;
            if (var3 != 0) {
               break label98;
            }

            long var13;
            var8 = (byte)((var13 = var5 - var2.getEpochSecond()) == 0L ? 0 : (var13 < 0L ? -1 : 1));
         }

         if (var8 > 0) {
            return false;
         }

         var9 = var2.getEpochSecond() - var5;
      }

      long var12 = 86400L;
      if (var3 == 0) {
         if (var9 >= 86400L) {
            return false;
         }

         var9 = var2.getEpochSecond();
         var12 = var1.expiresAt();
      }

      long var14;
      int var10 = (var14 = var9 - var12) == 0L ? 0 : (var14 < 0L ? -1 : 1);
      return (boolean)(var3 != 0 ? (var10 != 0) : var10 < 0);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   synchronized void runtimeLease() throws IOException {
      int var10000 = UpdateService.M;
      ProcessHandle var2 = ProcessHandle.current();
      long var3 = var2.pid();
      int var1 = var10000;
      long var5 = var2.info().startInstant().orElseThrow(() -> new IOException("Cannot establish current process start time")).toEpochMilli();
      String var7 = "runtime-" + var3 + "-" + var5;
      FileChannel var8 = FileChannel.open(this.file(var7 + ".lock"), StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);

      FileLock var9;
      try {
         var9 = var8.tryLock();
      } catch (OverlappingFileLockException var15) {
         var8.close();
         throw new IOException("A runtime lease is already owned by this JVM", var15);
      }

      label31:
      if (var1 != 0) {
         try {
            synchronized (LEASES) {
               LEASES.add(new UpdateStore.RuntimeLease(var8, var9));
            }
         } catch (IOException var13) {
            var9.release();
            var8.close();
            throw var13;
         }
      } else {
         if (var9 == null) {
            var8.close();
            throw new IOException("Cannot hold runtime lease");
         }

         try {
            this.locked(() -> {
               JsonObject var6 = object();
               var6.addProperty("pid", var3);
               var6.addProperty("startedAt", var5);
               var6.addProperty("buildId", this.installed.buildId());
               this.write(var7 + ".json", var6);
               return null;
            });
            break label31;
         } catch (IOException var14) {
            var9.release();
            var8.close();
            throw var14;
         }
      }
   }

   static JsonObject object() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("schema", 1);
      return var0;
   }

   static void schema(JsonObject var0) throws IOException {
      StrictJson.number(var0, "schema", 1L, 1L);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record Floor(long authority, long sequence, String releaseId, String sha256) {
   }

   record Receipt(String releaseId, String buildId, String version, String sha256) {
   }

   private record RuntimeLease(FileChannel channel, FileLock lock) {
   }

   interface Work<T> {
      T run() throws IOException;
   }
}
