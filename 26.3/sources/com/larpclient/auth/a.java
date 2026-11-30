package com.larpclient.auth;

import com.google.gson.JsonObject;
import com.larp.updater.StrictJson;
import com.larpclient.ay;
import com.larpclient.gw;
import com.larpclient.loader.fq;
import com.larpclient.loader.fw;
import com.larpclient.loader.p_;
import com.larpclient.loader.u6;
import com.larpclient.update.UpdateRuntime;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Map;
import java.util.concurrent.Semaphore;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModOrigin;
import net.fabricmc.loader.api.metadata.ModOrigin.Kind;

public final class a {
   private static  String N;
   private static final int n = 4096;
   private static  String h;
   private static  boolean w;
   private static  boolean c;
   private static final long z = 134217728L;
   private static  Semaphore V;
   private static final int Y = 4;
   private static final long B = 2000L;
   private static volatile String r;
   private static  String[] a;
   private static  String[] b;

   private a() {
   }

   public static boolean N() {
      return a.class.getResource("/larp-loader-pilot.json") != null;
   }

   public static fw.w u() {
      long var0 = v.w();
      return new fw.w(var0, var0 >= 0L);
   }

   public static u6 H(String var0, long var1) throws IOException, InterruptedException {
      JsonObject var4 = v.S(var1);
      int var10000 = (com.larpclient.DecompiledValues.integer(l.v));
      l var5 = l.U();
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);
      String var6 = StrictJson.string(var4, "grant", 4096);
      String[] var7 = var6.split("\\.", -1);
      String[] var37 = var7;
      if (!var3) {
         if (var7.length != 3) {
            throw new IOException("Saved feature download grant is malformed");
         }

         var37 = var7;
      }

      JsonObject var8 = StrictJson.object(l.N$B(var37[1]));
      String var9 = StrictJson.string(var8, "sub", 128);
      if (!StrictJson.string(var8, "device", 64).equals(var5.j())) {
         throw new IOException("Loader install identity changed");
      }

      fq.r var10 = new fq.r(
         StrictJson.string(var4, "token", 64),
         var6,
         var5.G(),
         var5.j(),
         var9,
         var5::G,
         c
            ? () -> {
               String var4x = StrictJson.string(v.S(var1), "token", 64);
               return p.w(
                     false,
                     var4x,
                     StrictJson.string(var8, "hwid", 128),
                     StrictJson.string(var8, "player", 32),
                     var5,
                     Instant.now().getEpochSecond(),
                     ""
                  )
                  .body()
                  .toString();
            }
            : null,
         var5.f(),
         var5::A
      );

      try {
         InputStream var11 = a.class.getResourceAsStream("/larp-loader-pilot.json");

         u6 var21;
         try {
            InputStream var38 = var11;
            if (!var3) {
               if (var11 == null) {
                  throw new IOException("Loader release metadata is unavailable");
               }

               var38 = var11;
            }

            byte[] var12 = var38.readNBytes(4097);
            byte[] var39 = var12;
            if (!var3) {
               if (var12.length > 4096) {
                  throw new IOException("Loader release metadata exceeds its size limit");
               }

               var39 = var12;
            }

            JsonObject var13 = StrictJson.object(var39);
            StrictJson.fields(var13, "release", "measuredBuild", "bootstrapAbi", "target", "releaseKey");
            JsonObject var14 = StrictJson.child(var13, "target");
            StrictJson.fields(var14, "edition", "minecraft", "loader", "channel", "flavor");
            p_.h var15 = new p_.h(
               StrictJson.string(var13, "release", 32),
               StrictJson.string(var13, "measuredBuild", 128),
               U(),
               new p_.z(
                  StrictJson.identifier(var14, "edition"),
                  StrictJson.identifier(var14, "minecraft"),
                  StrictJson.identifier(var14, "loader"),
                  StrictJson.identifier(var14, "channel"),
                  StrictJson.identifier(var14, "flavor")
               ),
               (int)StrictJson.number(var13, "bootstrapAbi", 1L, 1L)
            );
            PublicKey var16 = KeyFactory.getInstance("Ed25519")
               .generatePublic(new X509EncodedKeySpec(l.N$B(StrictJson.string(var13, "releaseKey", 59))));
            URI var17 = w ? URI.create("https://staging.larpclient.com") : ay.u();
            fq var18 = new fq(var17, c());
            int var19 = 0;

            while (true) {
               V.acquire();

               try {
                  if (v.w() != var1) {
                     throw new IOException("Feature download authorization changed");
                  }

                  u6 var20 = var18.p(var15, var16, a.class.getClassLoader(), var10, var0);
                  if (!var3) {
                     if (v.w() == var1) {
                        var21 = var20;
                        break;
                     }

                     var20.close();
                  }

                  throw new IOException("Feature download authorization changed");
               } catch (fq.w var31) {
                  if (v.w() == var1) {
                     UpdateRuntime.loaderRetired();
                  }

                  throw var31;
               } catch (fq.z var32) {
                  v.G(var32.m(), var32.L(), var1);
                  throw var32;
               } catch (IOException var33) {
                  var10000 = var19;
                  if (!var3) {
                     if (var19 >= 4) {
                        throw var33;
                     }

                     if (var3) {
                        throw var33;
                     }

                     var10000 = (com.larpclient.DecompiledValues.integer(r(var33)));
                  }

                  if (var10000 == 0) {
                     throw var33;
                  }

                  gw.a("Loader", "Feature group " + var0 + " delivery busy; retrying");
               } finally {
                  V.release();
               }

               Thread.sleep(2000L * (var19 + 1));
               var19++;
            }
         } catch (Throwable var35) {
            if (!var3 && var11 != null) {
               try {
                  var11.close();
               } catch (Throwable var30) {
                  var35.addSuppressed(var30);
               }
            }

            throw var35;
         }

         InputStream var42 = var11;
         if (!var3) {
            if (var11 == null) {
               return var21;
            }

            var42 = var11;
         }

         var42.close();
         return var21;
      } catch (GeneralSecurityException | IllegalArgumentException var36) {
         throw new IOException("Unable to verify the loader release configuration", var36);
      }
   }

   private static Map<String, PublicKey> c() throws IOException, GeneralSecurityException {
      boolean var10000 = l.v;
      InputStream var1 = a.class.getResourceAsStream("/assets/larp-client/loader/issuer-trust.json");
      boolean var0 = var10000;

      Map var8;
      label99: {
         Map var5;
         try {
            InputStream var9 = var1;
            if (!var0) {
               if (var1 == null) {
                  if (w) {
                     throw new IOException("Staging feature issuer trust is unavailable");
                  }

                  var8 = p.X();
                  break label99;
               }

               var9 = var1;
            }

            byte[] var2 = var9.readNBytes(4097);
            byte[] var10 = var2;
            if (!var0) {
               if (var2.length > 4096) {
                  throw new IOException("Feature issuer trust exceeds its size limit");
               }

               var10 = var2;
            }

            JsonObject var3 = StrictJson.object(var10);
            JsonObject var11 = var3;
            if (!var0) {
               if (var3.size() != 1) {
                  throw new IOException("Unexpected feature issuer trust");
               }

               var11 = var3;
            }

            if (!var11.has("staging")) {
               throw new IOException("Unexpected feature issuer trust");
            }

            HashMap var4 = new HashMap();
            var4.put(
               "staging",
               KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(l.N$B(StrictJson.string(var3, "staging", 59))))
            );
            var5 = Map.copyOf(var4);
         } catch (Throwable var7) {
            if (!var0 && var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var6) {
                  var7.addSuppressed(var6);
               }
            }

            throw var7;
         }

         InputStream var12 = var1;
         if (!var0) {
            if (var1 == null) {
               return var5;
            }

            var12 = var1;
         }

         var12.close();
         return var5;
      }

      InputStream var13 = var1;
      if (!var0) {
         if (var1 == null) {
            return var8;
         }

         var13 = var1;
      }

      var13.close();
      return var8;
   }

   private static boolean r(IOException var0) {
      return "Feature download request refused (HTTP 429)".equals(var0.getMessage());
   }

   private static String U() throws IOException, GeneralSecurityException {
      String var1 = r;
      boolean var0 = l.v;
      String var10000 = var1;
      if (!var0) {
         if (var1 != null) {
            return var1;
         }

         var10000 = E();
      }

      String var2 = var10000;
      r = var2;
      return var2;
   }

   private static String E() throws IOException, GeneralSecurityException {
      boolean var10000 = l.v;
      FabricLoader var1 = FabricLoader.getInstance();
      boolean var0 = var10000;
      ModContainer var2 = (ModContainer)var1.getModContainer("larp-client").orElseThrow(() -> new IOException("Larp jar is unavailable"));
      ModOrigin var3 = var2.getOrigin();
      Object var14 = var3;
      if (!var0) {
         if (var3.getKind() != Kind.PATH) {
            throw new IOException("LarpClient requires a single Fabric mod JAR");
         }

         var14 = var3;
      }

      if (!var0) {
         if (var14.getPaths().size() != 1) {
            throw new IOException("LarpClient requires a single Fabric mod JAR");
         }

         var14 = var3.getPaths().getFirst();
      }

      Path var4 = (Path)var14;
      if (!Files.isRegularFile(var4)) {
         throw new IOException("LarpClient requires a packaged Fabric mod");
      }

      MessageDigest var5 = MessageDigest.getInstance("SHA-256");
      byte[] var6 = new byte[65536];
      long var7 = 0L;
      InputStream var9 = Files.newInputStream(var4);

      int var10;
      try {
         while ((var10 = var9.read(var6)) != -1) {
            if (var0) {
               return HexFormat.of().formatHex(var5.digest());
            }

            var7 += var10;
            if (!var0) {
               if (var7 > 134217728L) {
                  throw new IOException("Loader JAR exceeds its size limit");
               }

               var5.update(var6, 0, var10);
            }

            if (var0) {
               break;
            }
         }
      } catch (Throwable var13) {
         if (!var0 && var9 != null) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      InputStream var15 = var9;
      if (!var0) {
         if (var9 == null) {
            return HexFormat.of().formatHex(var5.digest());
         }

         var15 = var9;
      }

      var15.close();
      return HexFormat.of().formatHex(var5.digest());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
