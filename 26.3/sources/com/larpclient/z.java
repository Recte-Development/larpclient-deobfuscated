package com.larpclient;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class z implements a4 {
   private static  String K;
   static final char k = '\u001f';
   private static  List<String> w;
   private static final long r = 3000000000L;
   private final mt S;
   private volatile Process e;
   private boolean R;
   private boolean x;
   private boolean p;
   private boolean Q;
   private boolean q;
   private long s;
   private IOException t;
   private static  String[] a;
   private static  String[] b;

   public z() {
      this(mt.W());
   }

   public z(mt var1) {
      this.S = var1;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public my read() throws IOException, InterruptedException {
      int var1 = m0.u;
      z var10000 = this;
      if (var1 == 0) {
         if (this.B()) {
            return null;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (!var10000.S.z("Spotify")) {
            var10000 = this;
            if (var1 == 0) {
               if (this.p) {
                  throw new IOException("On macOS, lyrics read the Spotify app; set Player to Spotify or Any Player");
               }

               gw.C("WorldLyrics", "macOS lyrics read the Spotify desktop app only; {} is not readable", this.S.Z());
               var10000 = this;
            }

            var10000.p = true;
            throw new IOException("On macOS, lyrics read the Spotify app; set Player to Spotify or Any Player");
         }

         var10000 = this;
      }

      label105: {
         var10000.p = false;
         if (var1 == 0) {
            if (System.nanoTime() - this.s < 0L) {
               var10000 = this;
               if (var1 == 0) {
                  if (this.t == null) {
                     return null;
                  }

                  var10000 = this;
               }

               throw var10000.t;
            }

            var10000 = this;
            if (var1 != 0) {
               break label105;
            }

            this.t = null;
         }

         if (!p()) {
            var10000 = this;
            if (var1 == 0) {
               if (this.Q) {
                  throw new IOException("Spotify desktop app not found in Applications");
               }

               gw.C("WorldLyrics", "Spotify.app not found in /Applications or ~/Applications");
               var10000 = this;
            }

            var10000.Q = true;
            throw new IOException("Spotify desktop app not found in Applications");
         }

         this.Q = false;

         try {
            var10000 = this;
         } catch (z.q var5) {
            this.t = var5;
            this.s = System.nanoTime() + 3000000000L;
            throw var5;
         }
      }

      String var2;
      try {
         var2 = var10000.C();
      } catch (z.q var4) {
         this.t = var4;
         this.s = System.nanoTime() + 3000000000L;
         throw var4;
      }

      String var8 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var8 = var2;
      }

      my var3;
      label107: {
         var3 = p(var8, System.nanoTime());
         boolean var9 = var2.isBlank();
         if (var1 == 0) {
            if (var9) {
               this.s = System.nanoTime() + 3000000000L;
            }

            var10000 = this;
            if (var1 != 0) {
               break label107;
            }

            var9 = this.x;
         }

         if (!var9) {
            gw.C("WorldLyrics", "macOS Spotify reader ready through AppleScript");
            this.x = true;
         }

         var10000 = this;
      }

      var10000.q = false;
      return var3;
   }

   private static boolean p() {
      int var10000 = m0.u;
      String var1 = System.getProperty("user.home", "");
      int var0 = var10000;
      boolean var2 = Files.isDirectory(Path.of("/Applications/Spotify.app"));
      if (var0 == 0) {
         if (!var2) {
            String var3 = var1;
            if (var0 == 0) {
               if (var1.isEmpty()) {
                  return false;
               }

               var3 = var1;
            }

            var2 = Files.isDirectory(Path.of(var3, "Applications", "Spotify.app"));
            if (var0 != 0) {
               return var2;
            }

            if (!var2) {
               return false;
            }
         }

         var2 = true;
      }

      return var2;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String C() throws IOException, InterruptedException {
      java.lang.String var32 = null;
      com.larpclient.z var33 = null;
      z var3 = this;
      synchronized (this){} // $VF: monitorenter 
      int var1 = m0.u;
      boolean var18 = false /* VF: Semaphore variable */;

      Process var2;
      try {
         var18 = true;
         if (this.R) {
            // $VF: monitorexit
            return null;
         }

         ArrayList var4 = new ArrayList();
         var4.add("/usr/bin/osascript");

         for (String var6 : w) {
            var4.add("-e");
            var4.add(var6);
            if (var1 != 0) {
               break;
            }
         }

         ProcessBuilder var25 = new ProcessBuilder(var4);
         var25.environment().put("LANG", "en_US.UTF-8");
         var25.environment().put("LC_ALL", "en_US.UTF-8");

         try {
            var2 = var25.start();
         } catch (IOException var19) {
            throw new IOException("Cannot run osascript for Spotify lyrics", var19);
         }

         this.e = var2;
         // $VF: monitorexit
         var18 = false;
      } finally {
         if (var18) {
            // $VF: monitorexit
         }
      }

      try {
         var2.getOutputStream().close();
         CompletableFuture var23 = CompletableFuture.supplyAsync(() -> X(var2.getInputStream()));
         CompletableFuture var24 = CompletableFuture.supplyAsync(() -> X(var2.getErrorStream()));
         Object var10000 = var2;
         if (var1 == 0) {
            if (!var2.waitFor(3L, TimeUnit.SECONDS)) {
               throw new IOException("Spotify AppleScript query timed out");
            }

            var10000 = var23.get(1L, TimeUnit.SECONDS);
         }

         byte[] var26 = (byte[])var10000;
         byte[] var27 = (byte[])var24.get(1L, TimeUnit.SECONDS);
         int var30 = var26.length;
         if (var1 == 0) {
            if (var30 > 16384) {
               throw new IOException("Spotify metadata is too large");
            }

            var30 = var2.exitValue();
         }

         if (var30 == 0) {
            return new String(var26, StandardCharsets.UTF_8).strip();
         }

         String var7;
         label245: {
            label238: {
               var7 = new String(var27, StandardCharsets.UTF_8).strip();
               boolean var31 = var7.contains("-1743");
               if (var1 == 0) {
                  if (!var31) {
                     var32 = var7;
                     if (var1 != 0) {
                        break label245;
                     }

                     if (!var7.contains("-1744")) {
                        var32 = var7;
                        break label245;
                     }
                  }

                  var33 = this;
                  if (var1 != 0) {
                     break label238;
                  }

                  var31 = this.q;
               }

               if (var31) {
                  throw new z.q();
               }

               gw.b("WorldLyrics", "macOS refused Apple events to Spotify ({}); allow your launcher under System Settings > Privacy & Security > Automation > Spotify, then re-enable the lyrics module", var7);
               var33 = this;
            }

            var33.q = true;
            throw new z.q();
         }

         if (var1 == 0) {
            if (var32.contains("-600")) {
               return "";
            }

            var32 = "WorldLyrics";
         }

         gw.f(var32, "Spotify AppleScript query failed: " + var7, null);
         throw new IOException("Spotify AppleScript query failed; retrying");
      } catch (ExecutionException | TimeoutException var20) {
         throw new IOException("Spotify AppleScript query failed", var20);
      } finally {
         var2.destroyForcibly();
         this.e = null;
      }
   }

   private static byte[] X(InputStream var0) {
      int var1 = m0.u;

      try {
         InputStream var2 = var0;

         byte[] var3;
         try {
            var3 = var0.readNBytes(16385);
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

         InputStream var10000 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return var3;
            }

            var10000 = var2;
         }

         var10000.close();
         return var3;
      } catch (IOException var7) {
         return new byte[0];
      }
   }

   static my p(String var0, long var1) throws IOException {
      double var17 = 0;
      int var3 = m0.u;
      String var10000 = var0;
      if (var3 == 0) {
         if (var0.isBlank()) {
            return null;
         }

         var10000 = var0;
      }

      String[] var4 = var10000.split(String.valueOf('\u001f'), -1);
      String[] var15 = var4;
      if (var3 == 0) {
         if (var4.length != 7) {
            throw new IOException("Spotify returned invalid media metadata");
         }

         var15 = var4;
      }

      String var5 = var15[0].strip();
      String var6 = var4[2].strip();
      String var7 = var4[3].strip();
      var10000 = var6;
      if (var3 == 0) {
         if (var6.isBlank()) {
            return null;
         }

         var10000 = var7;
      }

      if (var3 == 0) {
         if (var10000.isBlank()) {
            return null;
         }

         var10000 = "stopped";
      }

      if (!var10000.equals(var5)) {
         double var8;
         double var10;
         try {
            var8 = Math.max(0.0, Long.parseLong(var4[5].strip()) / 1000.0);
            var10 = Math.max(0.0, Long.parseLong(var4[6].strip()) / 1000.0);
         } catch (NumberFormatException var14) {
            throw new IOException("Spotify returned an invalid timeline", var14);
         }

         label67: {
            label88: {
               double var10001;
               label89: {
                  var17 = var8;
                  if (var3 == 0) {
                     if (var8 > 0.0) {
                        var17 = var10;
                        var10001 = var8 * 10.0;
                        if (var3 != 0) {
                           break label89;
                        }

                        if (var10 > var10001) {
                           var17 = var10;
                           var10001 = 1000.0;
                           if (var3 != 0) {
                              break label89;
                           }

                           if (var10 / 1000.0 <= var8 + 1.0) {
                              var10 /= 1000.0;
                           }
                        }
                     }

                     var17 = var8;
                  }

                  if (var3 != 0) {
                     break label88;
                  }

                  var10001 = 0.0;
               }

               if (!(var17 > var10001)) {
                  break label67;
               }

               var17 = Math.min(var8, var10);
            }

            var10 = var17;
         }

         try {
            return new my(var4[1].strip(), var6, var7, var4[4].strip(), var8, var10, "playing".equals(var5), var1);
         } catch (IllegalArgumentException var13) {
            throw new IOException("Spotify returned invalid media metadata", var13);
         }
      } else {
         return null;
      }
   }

   private synchronized boolean B() {
      return this.R;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() {
      z var3 = this;
      synchronized (this){} // $VF: monitorenter 
      int var1 = m0.u;
      boolean var6 = false /* VF: Semaphore variable */;

      Process var2;
      try {
         var6 = true;
         this.R = true;
         var2 = this.e;
         // $VF: monitorexit
         var6 = false;
      } finally {
         if (var6) {
            // $VF: monitorexit
         }
      }

      if (var1 == 0 && var2 != null) {
         var2.destroyForcibly();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class q extends IOException {
      private static  String a;

      q() {
         super(a);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
