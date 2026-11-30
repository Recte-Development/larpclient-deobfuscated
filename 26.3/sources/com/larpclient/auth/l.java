package com.larpclient.auth;

import com.google.gson.JsonObject;
import com.larpclient.gw;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.HexFormat;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class l {
   private final KeyPair G;
   private final Path L;
   private KeyPair Z;
   private static l H;
   public static boolean v;
   private static  String[] a;
   private static  String[] b;

   l(KeyPair var1) {
      this(var1, null);
   }

   private l(KeyPair var1, Path var2) {
      this.G = var1;
      this.L = var2;
   }

   public static synchronized l U() throws IOException {
      boolean var0 = v;
      l var10000 = H;
      if (!var0) {
         if (H == null) {
            H = d(u.X);
         }

         var10000 = H;
      }

      return var10000;
   }

   static l d(Path var0) throws IOException {
      boolean var10000 = v;
      t var2 = new t(var0);
      boolean var1 = var10000;
      Path var3 = var0.resolve("identity.json");
      Path var4 = var0.resolve("identity.lock");

      try {
         JsonObject var5;
         try {
            var5 = r.M(var3);
         } catch (NoSuchFileException var9) {
            return r.B(var4, () -> A(var3, var2));
         }

         l var6 = r(var3, var5, var2);
         var10000 = var5.has("protectedPrivateKey");
         if (!var1) {
            if (var10000) {
               return var6;
            }

            var10000 = t.w();
         }

         if (var10000) {
            try {
               r.B(var4, () -> {
                  JsonObject var2x = r.M(var3);
                  if (!var2x.has("protectedPrivateKey")) {
                     K(var3, r(var3, var2x, var2), var2, var2x, true);
                  }

                  return null;
               });
            } catch (IOException | RuntimeException var8) {
               gw.f("Auth", "Could not migrate the device key to OS credential storage", var8);
            }
         }

         return var6;
      } catch (RuntimeException var10) {
         throw new b(b.e.y, "Unable to read install identity; restore identity.json or reset the license", var10.getClass().getSimpleName(), var10);
      }
   }

   private static l A(Path var0, t var1) throws IOException {
      try {
         return r(var0, r.M(var0), var1);
      } catch (NoSuchFileException var4) {
         try {
            l var2 = new l(KeyPairGenerator.getInstance("Ed25519").generateKeyPair(), var0);
            K(var0, var2, var1, new JsonObject(), false);
            return var2;
         } catch (GeneralSecurityException var3) {
            throw new IOException("Unable to create install identity", var3);
         }
      }
   }

   private static void K(Path var0, l var1, t var2, JsonObject var3, boolean var4) throws IOException {
      boolean var10000 = v;
      var3.addProperty("publicKey", var1.G());
      byte[] var6 = var1.G.getPrivate().getEncoded();
      boolean var5 = var10000;

      try {
         label61: {
            label53: {
               String var7 = var2.k(var6, "device-key");
               if (!var5) {
                  if (var7 == null) {
                     break label53;
                  }

                  var3.addProperty("protectedPrivateKey", var7);
                  var3.remove("privateKey");
               }

               if (!var5) {
                  break label61;
               }
            }

            if (var4) {
               return;
            }

            var3.addProperty("privateKey", s(var6));
         }

         r.t(var0, var3);
      } finally {
         Arrays.fill(var6, (byte)0);
      }
   }

   private static l r(Path var0, JsonObject var1, t var2) throws IOException {
      byte[] var16;
      label49: {
         boolean var3 = v;
         Object var10000 = var1;
         if (!var3) {
            if (var1.has("protectedPrivateKey")) {
               var16 = var2.l(var1.get("protectedPrivateKey").getAsString(), "device-key");
               break label49;
            }

            var10000 = var1.get("privateKey");
         }

         var16 = N(var10000.getAsString());
      }

      byte[] var4 = var16;

      try {
         KeyFactory var5 = KeyFactory.getInstance("Ed25519");
         PrivateKey var6 = var5.generatePrivate(new PKCS8EncodedKeySpec(var4));
         PublicKey var7 = var5.generatePublic(new X509EncodedKeySpec(N$B(var1.get("publicKey").getAsString())));
         l var8 = new l(new KeyPair(var7, var6), var0);
         Signature var9 = Signature.getInstance("Ed25519");
         var9.initVerify(var7);
         var9.update("install-key-check".getBytes(StandardCharsets.UTF_8));
         if (!var9.verify(N$B(var8.G("install-key-check")))) {
            throw new b(b.e.y, "Install identity keys do not match", "key mismatch", null);
         } else {
            return var8;
         }
      } catch (GeneralSecurityException var14) {
         throw new b(b.e.y, "Unable to read install identity; restore identity.json or reset the license", var14.getClass().getSimpleName(), var14);
      } finally {
         Arrays.fill(var4, (byte)0);
      }
   }

   static void Z(Path var0, boolean var1) throws IOException {
      try {
         Files.setPosixFilePermissions(var0, PosixFilePermissions.fromString(var1 ? "rwx------" : "rw-------"));
      } catch (UnsupportedOperationException var3) {
      }
   }

   public String G() {
      return s(this.G.getPublic().getEncoded());
   }

   public String j() {
      return q(this.G.getPublic().getEncoded());
   }

   public String f() throws IOException {
      return s(this.r().getPublic().getEncoded());
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private synchronized KeyPair r() throws IOException {
      JsonObject var7x = null;
      boolean var1 = v;
      l var10000 = this;
      label46:
      if (var1) {
         t var2;
         try {
            label49: {
               if (var10000.L == null) {
                  throw new IOException("Install wrapping key requires a saved identity");
               }

               var2 = new t(this.L.getParent());
               JsonObject var3 = this.m();
               if (!var1) {
                  if (!var3.has("protectedWrapPrivateKey")) {
                     boolean var7 = var3.has("wrapPrivateKey");
                     if (!var1) {
                        if (!var7) {
                           break label49;
                        }

                        var7 = t.w();
                     }

                     if (var7) {
                        break label49;
                     }
                  }

                  this.Z = v(var3, var2);
               }

               return this.Z;
            }
         } catch (GeneralSecurityException | RuntimeException var6) {
            throw new IOException("Unable to open the install wrapping key", var6);
         }

         try {
            this.Z = r.B(this.L.resolveSibling("identity.lock"), () -> {
               boolean var10000x = v;
               JsonObject var3x = this.m();
               boolean var2x = var10000x;

               try {
                  var7x = var3x;
                  label41:
                  if (!var2x) {
                     if (!var3x.has("wrapPublicKey")) {
                        var7x = var3x;
                        if (var2x) {
                           break label41;
                        }

                        if (!var3x.has("protectedWrapPrivateKey")) {
                           var7x = var3x;
                           if (var2x) {
                              break label41;
                           }

                           if (!var3x.has("wrapPrivateKey")) {
                              KeyPair var4x = KeyPairGenerator.getInstance("X25519").generateKeyPair();
                              this.c(var3x, var4x, var2, false);
                              return var4x;
                           }
                        }
                     }

                     var7x = var3x;
                  }

                  KeyPair var6x = v(var7x, var2);
                  var10000x = var3x.has("protectedWrapPrivateKey");
                  if (!var2x) {
                     if (var10000x) {
                        return var6x;
                     }

                     var10000x = t.w();
                  }

                  if (var10000x) {
                     this.c(var3x, var6x, var2, true);
                  }

                  return var6x;
               } catch (GeneralSecurityException | RuntimeException var5x) {
                  throw new IOException("Unable to load the install wrapping key", var5x);
               }
            });
            return this.Z;
         } catch (GeneralSecurityException | RuntimeException var4) {
            throw new IOException("Unable to open the install wrapping key", var4);
         }
      } else {
         if (this.Z != null) {
            return this.Z;
         }

         try {
            var10000 = this;
            break label46;
         } catch (GeneralSecurityException | RuntimeException var5) {
            throw new IOException("Unable to open the install wrapping key", var5);
         }
      }
   }

   private JsonObject m() throws IOException {
      JsonObject var1 = r.M(this.L);
      if (!this.G().equals(var1.get("publicKey").getAsString())) {
         throw new IOException("Install identity changed");
      } else {
         return var1;
      }
   }

   private void c(JsonObject var1, KeyPair var2, t var3, boolean var4) throws IOException {
      JsonObject var12 = null;
      String var6 = s(var2.getPublic().getEncoded());
      boolean var10000 = v;
      byte[] var7 = var2.getPrivate().getEncoded();
      boolean var5 = var10000;

      try {
         label64: {
            String var10001;
            String var10002;
            label71: {
               String var8 = var3.k(var7, "loader-wrap-key:" + var6);
               if (!var5) {
                  if (var8 == null && var4) {
                     return;
                  }

                  var12 = var1;
                  var10001 = "wrapPublicKey";
                  var10002 = var6;
                  if (var5) {
                     break label71;
                  }

                  var1.addProperty(var10001, var6);
               }

               if (var8 == null) {
                  var1.addProperty("wrapPrivateKey", s(var7));
                  if (!var5) {
                     break label64;
                  }
               }

               var1.remove("wrapPrivateKey");
               var12 = var1;
               var10001 = "protectedWrapPrivateKey";
               var10002 = var8;
            }

            var12.addProperty(var10001, var10002);
         }

         r.t(this.L, var1);
      } finally {
         Arrays.fill(var7, (byte)0);
      }
   }

   private static KeyPair v(JsonObject var0, t var1) throws GeneralSecurityException, IOException {
      String var3;
      byte[] var12;
      label44: {
         boolean var10000 = v;
         var3 = var0.get("wrapPublicKey").getAsString();
         boolean var2 = var10000;
         Object var11 = var0;
         if (!var2) {
            if (var0.has("protectedWrapPrivateKey")) {
               var12 = var1.l(var0.get("protectedWrapPrivateKey").getAsString(), "loader-wrap-key:" + var3);
               break label44;
            }

            var11 = var0.get("wrapPrivateKey");
         }

         var12 = N(var11.getAsString());
      }

      byte[] var4 = var12;

      try {
         KeyFactory var5 = KeyFactory.getInstance("X25519");
         PublicKey var6 = var5.generatePublic(new X509EncodedKeySpec(N$B(var3)));
         if (!s(var6.getEncoded()).equals(var3)) {
            throw new IOException("Invalid wrapping public key");
         } else {
            return new KeyPair(var6, var5.generatePrivate(new PKCS8EncodedKeySpec(var4)));
         }
      } finally {
         Arrays.fill(var4, (byte)0);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] A(byte[] var1, byte[] var2) throws IOException {
      boolean var3 = v;
      if (var1.length != 104) {
         throw new IOException("Invalid Loader key envelope size");
      }

      byte[] var11;
      try {
         KeyFactory var4 = KeyFactory.getInstance("X25519");
         PublicKey var5 = var4.generatePublic(new X509EncodedKeySpec(Arrays.copyOf(var1, 44)));
         KeyAgreement var6 = KeyAgreement.getInstance("X25519");
         var6.init(this.r().getPrivate());
         var6.doPhase(var5, true);
         byte[] var7 = var6.generateSecret();
         byte[] var8 = null;
         boolean var15 = false /* VF: Semaphore variable */;

         try {
            var15 = true;
            Mac var9 = Mac.getInstance("HmacSHA256");
            var9.init(new SecretKeySpec(var7, "HmacSHA256"));
            var8 = var9.doFinal(var2);
            Cipher var10 = Cipher.getInstance(a(-3266, -2778));
            var10.init(2, new SecretKeySpec(var8, "AES"), new GCMParameterSpec(128, var1, 44, 12));
            var10.updateAAD(var2);
            var11 = var10.doFinal(var1, 56, 48);
            var15 = false;
         } finally {
            if (var15) {
               label53: {
                  byte[] var10000 = var7;
                  byte var10001 = 0;
                  if (!var3) {
                     Arrays.fill(var7, (byte)0);
                     if (var8 == null) {
                        break label53;
                     }

                     var10000 = var8;
                     var10001 = 0;
                  }

                  Arrays.fill(var10000, var10001);
               }
            }
         }

         if (var3) {
            return var7;
         }

         Arrays.fill(var7, (byte)0);
         if (var8 != null) {
            Arrays.fill(var8, (byte)0);
         }
      } catch (GeneralSecurityException var17) {
         throw new IOException("Loader content key could not be opened for this install", var17);
      }

      return var11;
   }

   public String G(String var1) throws IOException {
      try {
         Signature var2 = Signature.getInstance("Ed25519");
         var2.initSign(this.G.getPrivate());
         var2.update(var1.getBytes(StandardCharsets.UTF_8));
         return s(var2.sign());
      } catch (GeneralSecurityException var3) {
         throw new IOException("Install signature failed", var3);
      }
   }

   public static String N(String var0) {
      return q(var0.getBytes(StandardCharsets.UTF_8));
   }

   static String q(byte[] var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   public static String y() {
      byte[] var0 = new byte[32];
      new SecureRandom().nextBytes(var0);
      return HexFormat.of().formatHex(var0);
   }

   static String s(byte[] var0) {
      return Base64.getUrlEncoder().withoutPadding().encodeToString(var0);
   }

   static byte[] N$B(String var0) {
      return Base64.getUrlDecoder().decode(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
