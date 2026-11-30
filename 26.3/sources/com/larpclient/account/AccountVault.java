package com.larpclient.account;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.module.Module;
import com.larpclient.proxy.i;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class AccountVault implements AutoCloseable {
   private static  byte[] MAGIC;
   private static final int NONCE = 12;
   private static final int MAX_WRAPPED = 4096;
   public static final int MAX_ACCOUNTS = 32;
   public static final int MAX_PROXIES = 32;
   public static final int MAX_BYTES = 2097152;
   private final Path file;
   private final AccountVault.Protection protection;
   private byte[] key;
   private byte[] wrappedKey;
   private byte[] savedDigest;
   private final LinkedHashMap<UUID, AccountVault.Entry> entries = new LinkedHashMap<>();
   private final LinkedHashMap<UUID, i> proxies = new LinkedHashMap<>();
   private UUID activeProxy;
   public static boolean j;
   private static  String[] a;
   private static  String[] b;

   public AccountVault(Path var1) {
      this(var1, new SystemAccountProtection());
   }

   public AccountVault(Path var1, AccountVault.Protection var2) {
      this.file = var1.toAbsolutePath().normalize().resolve("microsoft-accounts.v2.vault");
      this.protection = Objects.requireNonNull(var2);
   }

   public boolean exists() {
      return Files.exists(this.file, LinkOption.NOFOLLOW_LINKS);
   }

   public boolean legacyExists() {
      return Files.exists(this.file.resolveSibling("microsoft-accounts.vault"), LinkOption.NOFOLLOW_LINKS);
   }

   public synchronized boolean unlocked() {
      return this.key != null;
   }

   public synchronized List<AccountVault.Entry> entries() {
      return List.copyOf(this.entries.values());
   }

   public synchronized AccountVault.Entry entry(UUID var1) {
      return this.entries.get(var1);
   }

   public synchronized List<i> proxies() {
      return List.copyOf(this.proxies.values());
   }

   public synchronized i activeProxy() {
      boolean var1 = j;
      Object var10000 = this;
      if (!var1) {
         if (this.activeProxy == null) {
            return null;
         }

         var10000 = this.proxies.get(this.activeProxy);
      }

      return (i)var10000;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public synchronized void open() throws IOException {
      JsonObject var36 = null;
      this.close();
      byte[] var2 = null;
      boolean var1 = j;
      byte[] var3 = null;
      boolean var19 = false /* VF: Semaphore variable */;

      try {
         label388: {
            var19 = true;
            AccountVault var31 = this;
            if (!var1) {
               this.directory();
               if (!this.exists()) {
                  label360: {
                     var2 = random(32);
                     this.wrappedKey = this.protection.protect(var2);
                     byte[] var38 = this.wrappedKey;
                     if (!var1) {
                        if (this.wrappedKey.length < 2) {
                           throw new AccountVault.Failure("System account encryption returned an invalid key.");
                        }

                        var31 = this;
                        if (var1) {
                           break label360;
                        }

                        var38 = this.wrappedKey;
                     }

                     if (var38.length > 4096) {
                        throw new AccountVault.Failure("System account encryption returned an invalid key.");
                     }

                     var31 = this;
                  }

                  var31.write(var2, this.wrappedKey, new LinkedHashMap<>(), new LinkedHashMap<>(), null);
                  break label388;
               }

               var31 = this;
            }

            byte[] var4 = var31.read();
            byte[] var32 = var4;
            if (!var1) {
               if (var4.length < MAGIC.length + 4 + 12 + 18) {
                  throw new AccountVault.Failure("Unrecognized account vault. Original file retained.");
               }

               var32 = MAGIC;
            }

            if (!var1) {
               if (!Arrays.equals(var32, Arrays.copyOf(var4, MAGIC.length))) {
                  throw new AccountVault.Failure("Unrecognized account vault. Original file retained.");
               }

               var32 = var4;
            }

            int var5 = ByteBuffer.wrap(var32, MAGIC.length, 4).getInt();
            int var6 = MAGIC.length + 4 + var5 + 12;
            int var33 = var5;
            if (!var1) {
               if (var5 < 2) {
                  throw new AccountVault.Failure("Damaged account vault. Original file retained.");
               }

               var33 = var5;
            }

            if (!var1) {
               if (var33 > 4096) {
                  throw new AccountVault.Failure("Damaged account vault. Original file retained.");
               }

               var33 = var6;
            }

            if (var33 > var4.length - 16) {
               throw new AccountVault.Failure("Damaged account vault. Original file retained.");
            }

            this.wrappedKey = Arrays.copyOfRange(var4, MAGIC.length + 4, MAGIC.length + 4 + var5);
            var2 = this.protection.unprotect(this.wrappedKey);
            if (var2.length != 32) {
               throw new AccountVault.Failure("System account key is unavailable. Original file retained.");
            }

            Cipher var7 = Cipher.getInstance("AES/GCM/NoPadding");
            var7.init(2, new SecretKeySpec(var2, "AES"), new GCMParameterSpec(128, var4, var6 - 12, 12));
            var7.updateAAD(var4, 0, var6);
            var3 = var7.doFinal(var4, var6, var4.length - var6);
            JsonObject var8 = JsonParser.parseString(new String(var3, StandardCharsets.UTF_8)).getAsJsonObject();
            JsonObject var34 = var8;
            if (!var1) {
               if (var8.get("schema").getAsInt() != 1) {
                  throw new AccountVault.Failure("Unsupported account vault. Original file retained.");
               }

               var34 = var8;
            }

            JsonArray var9 = var34.getAsJsonArray("accounts");
            JsonArray var35 = var9;
            if (!var1) {
               if (var9.size() > 32) {
                  throw new AccountVault.Failure("Too many saved accounts.");
               }

               var35 = var9;
            }

            Iterator var10 = var35.iterator();

            while (true) {
               if (var10.hasNext()) {
                  JsonElement var11 = (JsonElement)var10.next();
                  var36 = var11.getAsJsonObject();
                  if (var1) {
                     break;
                  }

                  Object var12 = var36;
                  AccountVault.Entry var13 = new AccountVault.Entry(
                     UUID.fromString(var12.get("id").getAsString()),
                     var12.get("name").getAsString(),
                     var12.getAsJsonObject("authentication")
                  );
                  if (this.entries.putIfAbsent(var13.id(), var13) != null) {
                     throw new AccountVault.Failure("Duplicate saved account. Original file retained.");
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var36 = var8;
               break;
            }

            label366: {
               label367: {
                  String var10001 = "proxies";
                  if (!var1) {
                     if (var36.has(var10001)) {
                        JsonArray var24 = var8.getAsJsonArray("proxies");
                        JsonArray var37 = var24;
                        if (!var1) {
                           if (var24.size() > 32) {
                              throw new AccountVault.Failure("Too many saved proxies.");
                           }

                           var37 = var24;
                        }

                        for (JsonElement var27 : var37) {
                           if (var1) {
                              break label366;
                           }

                           i var28 = i.fromJson(var27.getAsJsonObject());
                           if (this.proxies.putIfAbsent(var28.id(), var28) != null) {
                              throw new AccountVault.Failure("Duplicate saved proxy. Original file retained.");
                           }

                           if (var1) {
                              break;
                           }
                        }
                     }

                     var36 = var8;
                     if (var1) {
                        break label367;
                     }

                     var10001 = "activeProxy";
                  }

                  if (!var36.has(var10001)) {
                     break label366;
                  }

                  var36 = var8.get("activeProxy");
               }

               UUID var25 = UUID.fromString(var36.getAsString());
               this.activeProxy = this.proxies.containsKey(var25) ? var25 : null;
            }

            this.savedDigest = digest(var4);
         }

         this.key = var2;
         var2 = null;
         var19 = false;
      } catch (AEADBadTagException var20) {
         this.close();
         throw new AccountVault.Failure("Saved accounts could not be verified. Original file retained.");
      } catch (GeneralSecurityException | RuntimeException var21) {
         this.close();
         throw new AccountVault.Failure("Could not open the account vault. Original file retained.");
      } catch (IOException var22) {
         this.close();
         throw var22;
      } finally {
         if (var19) {
            byte[] var10000 = var2;
            if (!var1) {
               if (var2 != null) {
                  Arrays.fill(var2, (byte)0);
               }

               var10000 = var3;
            }

            label261: {
               if (!var1) {
                  if (var10000 == null) {
                     break label261;
                  }

                  var10000 = var3;
               }

               Arrays.fill(var10000, (byte)0);
            }
         }
      }

      label277: {
         byte[] var40 = var2;
         if (!var1) {
            if (var2 == null) {
               break label277;
            }

            var40 = var2;
         }

         Arrays.fill(var40, (byte)0);
      }

      byte[] var41 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var41 = var3;
      }

      Arrays.fill(var41, (byte)0);
   }

   public synchronized void put(AccountVault.Entry var1) throws IOException {
      boolean var10000 = j;
      this.requireUnlocked();
      boolean var2 = var10000;
      LinkedHashMap var3 = new LinkedHashMap<>(this.entries);
      var3.put(var1.id(), var1);
      if (!var2) {
         if (var3.size() > 32) {
            throw new AccountVault.Failure("The account list is full (32 accounts).");
         }

         this.write(this.key, this.wrappedKey, var3, this.proxies, this.activeProxy);
         this.entries.clear();
         this.entries.putAll(var3);
      }
   }

   public synchronized void remove(UUID var1) throws IOException {
      this.requireUnlocked();
      LinkedHashMap var2 = new LinkedHashMap<>(this.entries);
      var2.remove(var1);
      this.write(this.key, this.wrappedKey, var2, this.proxies, this.activeProxy);
      this.entries.clear();
      this.entries.putAll(var2);
   }

   public synchronized void putProxy(i var1, boolean var2) throws IOException {
      int var10000 = (com.larpclient.DecompiledValues.integer(j));
      this.requireUnlocked();
      LinkedHashMap var4 = new LinkedHashMap<>(this.proxies);
      var4.put(var1.id(), var1);
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = var4.size();
      if (!var3) {
         if (var10000 > 32) {
            throw new AccountVault.Failure("The proxy list is full (32 proxies).");
         }

         var10000 = (com.larpclient.DecompiledValues.integer(var2));
      }

      UUID var5 = var10000 != 0 ? var1.id() : this.activeProxy;
      this.write(this.key, this.wrappedKey, this.entries, var4, var5);
      this.proxies.clear();
      this.proxies.putAll(var4);
      this.activeProxy = var5;
   }

   public synchronized void removeProxy(UUID var1) throws IOException {
      this.requireUnlocked();
      LinkedHashMap var2 = new LinkedHashMap<>(this.proxies);
      var2.remove(var1);
      UUID var3 = var1.equals(this.activeProxy) ? null : this.activeProxy;
      this.write(this.key, this.wrappedKey, this.entries, var2, var3);
      this.proxies.clear();
      this.proxies.putAll(var2);
      this.activeProxy = var3;
   }

   public synchronized void selectProxy(UUID var1) throws IOException {
      AccountVault var10000;
      boolean var2 = j;
      var10000 = this;
      label17:
      if (!var2) {
         this.requireUnlocked();
         if (var1 != null) {
            var10000 = this;
            if (var2) {
               break label17;
            }

            if (!this.proxies.containsKey(var1)) {
               throw new AccountVault.Failure("That proxy is no longer saved. Reopen the list.");
            }
         }

         this.write(this.key, this.wrappedKey, this.entries, this.proxies, var1);
         var10000 = this;
      }

      var10000.activeProxy = var1;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public synchronized void archive() throws IOException {
      boolean var10000 = j;
      this.directory();
      boolean var1 = var10000;
      AccountVault var14 = this;
      if (!var1) {
         if (!Files.isRegularFile(this.file, LinkOption.NOFOLLOW_LINKS)) {
            throw new AccountVault.Failure("No regular account vault is available to archive.");
         }

         var14 = this;
      }

      Path var2 = var14.file.resolveSibling(this.file.getFileName() + ".lock");

      try {
         label95: {
            FileChannel var3 = FileChannel.open(var2, StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);

            try {
               label80: {
                  FileLock var4;
                  label100: {
                     Throwable var5;
                     label77: {
                        var4 = var3.tryLock();
                        if (!var1) {
                           try {
                              if (var4 == null) {
                                 throw new AccountVault.Failure("Another Minecraft instance is saving accounts. Retry later.");
                              }

                              privatePermissions(var2, false);
                           } catch (Throwable var10) {
                              var5 = var10;
                              if (var1) {
                                 throw var10;
                              }
                              break label77;
                           }
                        }

                        try {
                           Path var13 = this.file.resolveSibling("microsoft-accounts.recovery-" + UUID.randomUUID() + ".vault");
                           Files.move(this.file, var13, StandardCopyOption.ATOMIC_MOVE);
                           this.close();
                           if (var1) {
                              break label80;
                           }
                           break label100;
                        } catch (Throwable var9) {
                           var5 = var9;
                           if (var1) {
                              throw var9;
                           }
                        }
                     }

                     if (var4 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var8) {
                           var5.addSuppressed(var8);
                        }
                     }

                     throw var5;
                  }

                  if (var4 != null) {
                     var4.close();
                  }
               }
            } catch (Throwable var11) {
               if (!var1 && var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var7) {
                     var11.addSuppressed(var7);
                  }
               }

               throw var11;
            }

            FileChannel var15 = var3;
            if (!var1) {
               if (var3 == null) {
                  break label95;
               }

               var15 = var3;
            }

            var15.close();
         }
      } catch (OverlappingFileLockException var12) {
         throw new AccountVault.Failure("Another account save is active. Retry later.");
      }

      if (Module.Z) {
         j = !var1;
      }
   }

   private void requireUnlocked() throws IOException {
      if (this.key == null) {
         throw new AccountVault.Failure("Saved accounts are unavailable. Choose Retry.");
      }
   }

   private void directory() throws IOException {
      boolean var10000 = j;
      Path var2 = this.file.getParent();
      boolean var1 = var10000;

      while (true) {
         if (var2 != null) {
            if (var1) {
               break;
            }

            Path var3 = var2;
            if (!var1) {
               if (Files.isSymbolicLink(var2)) {
                  throw new AccountVault.Failure("Account storage cannot use symbolic links.");
               }

               var3 = var2.getParent();
            }

            var2 = var3;
            if (!var1) {
               continue;
            }
         }

         Files.createDirectories(this.file.getParent());
         privatePermissions(this.file.getParent(), true);
         break;
      }
   }

   private byte[] read() throws IOException {
      boolean var1 = j;
      AccountVault var10000 = this;
      if (!var1) {
         if (!Files.isRegularFile(this.file, LinkOption.NOFOLLOW_LINKS)) {
            throw new AccountVault.Failure("Account vault is not a bounded regular file. Original file retained.");
         }

         var10000 = this;
      }

      if (!var1) {
         if (Files.size(var10000.file) > 2097152L) {
            throw new AccountVault.Failure("Account vault is not a bounded regular file. Original file retained.");
         }

         var10000 = this;
      }

      InputStream var2 = Files.newInputStream(var10000.file, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS);

      byte[] var4;
      try {
         byte[] var3 = var2.readNBytes(2097153);
         byte[] var7 = var3;
         if (!var1) {
            if (var3.length > 2097152) {
               throw new AccountVault.Failure("Account vault is too large.");
            }

            var7 = var3;
         }

         var4 = var7;
      } catch (Throwable var6) {
         if (!var1 && var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      InputStream var8 = var2;
      if (!var1) {
         if (var2 == null) {
            return var4;
         }

         var8 = var2;
      }

      var8.close();
      return var4;
   }

   private void write(byte[] param1, byte[] param2, Map<UUID, AccountVault.Entry> param3, Map<UUID, i> param4, UUID param5) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokevirtual com/larpclient/account/AccountVault.directory ()V
      // 004: new com/google/gson/JsonObject
      // 007: dup
      // 008: invokespecial com/google/gson/JsonObject.<init> ()V
      // 00b: astore 7
      // 00d: getstatic com/larpclient/account/AccountVault.j Z
      // 010: aload 7
      // 012: sipush 21654
      // 015: sipush 15101
      // 018: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 01b: bipush 1
      // 01c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 01f: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Number;)V
      // 022: new com/google/gson/JsonArray
      // 025: dup
      // 026: invokespecial com/google/gson/JsonArray.<init> ()V
      // 029: astore 8
      // 02b: istore 6
      // 02d: aload 3
      // 02e: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 033: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 038: astore 9
      // 03a: aload 9
      // 03c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 041: ifeq 0a6
      // 044: aload 9
      // 046: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 04b: checkcast com/larpclient/account/AccountVault$Entry
      // 04e: astore 10
      // 050: new com/google/gson/JsonObject
      // 053: dup
      // 054: invokespecial com/google/gson/JsonObject.<init> ()V
      // 057: astore 11
      // 059: aload 11
      // 05b: sipush 21678
      // 05e: sipush 29906
      // 061: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 064: aload 10
      // 066: invokevirtual com/larpclient/account/AccountVault$Entry.id ()Ljava/util/UUID;
      // 069: invokevirtual java/util/UUID.toString ()Ljava/lang/String;
      // 06c: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 06f: aload 11
      // 071: sipush 21673
      // 074: sipush 28201
      // 077: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 07a: aload 10
      // 07c: invokevirtual com/larpclient/account/AccountVault$Entry.name ()Ljava/lang/String;
      // 07f: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 082: aload 11
      // 084: sipush 21666
      // 087: sipush -5536
      // 08a: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 08d: aload 10
      // 08f: invokevirtual com/larpclient/account/AccountVault$Entry.authentication ()Lcom/google/gson/JsonObject;
      // 092: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 095: aload 8
      // 097: iload 6
      // 099: ifne 0c7
      // 09c: aload 11
      // 09e: invokevirtual com/google/gson/JsonArray.add (Lcom/google/gson/JsonElement;)V
      // 0a1: iload 6
      // 0a3: ifeq 03a
      // 0a6: aload 7
      // 0a8: sipush 21653
      // 0ab: sipush 23324
      // 0ae: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 0b1: aload 8
      // 0b3: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 0b6: aload 4
      // 0b8: invokeinterface java/util/Map.isEmpty ()Z 1
      // 0bd: ifne 111
      // 0c0: new com/google/gson/JsonArray
      // 0c3: dup
      // 0c4: invokespecial com/google/gson/JsonArray.<init> ()V
      // 0c7: astore 9
      // 0c9: aload 4
      // 0cb: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 0d0: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 0d5: astore 10
      // 0d7: aload 10
      // 0d9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0de: ifeq 101
      // 0e1: aload 10
      // 0e3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e8: checkcast com/larpclient/proxy/i
      // 0eb: astore 11
      // 0ed: iload 6
      // 0ef: ifne 111
      // 0f2: aload 9
      // 0f4: aload 11
      // 0f6: invokevirtual com/larpclient/proxy/i.json ()Lcom/google/gson/JsonObject;
      // 0f9: invokevirtual com/google/gson/JsonArray.add (Lcom/google/gson/JsonElement;)V
      // 0fc: iload 6
      // 0fe: ifeq 0d7
      // 101: aload 7
      // 103: sipush 21647
      // 106: sipush -22283
      // 109: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 10c: aload 9
      // 10e: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 111: aload 5
      // 113: ifnull 129
      // 116: aload 7
      // 118: sipush 21683
      // 11b: sipush 9444
      // 11e: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 121: aload 5
      // 123: invokevirtual java/util/UUID.toString ()Ljava/lang/String;
      // 126: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 129: aload 7
      // 12b: invokevirtual com/google/gson/JsonObject.toString ()Ljava/lang/String;
      // 12e: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 131: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 134: astore 9
      // 136: getstatic com/larpclient/account/AccountVault.MAGIC [B
      // 139: arraylength
      // 13a: bipush 4
      // 13b: iadd
      // 13c: aload 2
      // 13d: arraylength
      // 13e: iadd
      // 13f: bipush 12
      // 141: iadd
      // 142: invokestatic java/nio/ByteBuffer.allocate (I)Ljava/nio/ByteBuffer;
      // 145: getstatic com/larpclient/account/AccountVault.MAGIC [B
      // 148: invokevirtual java/nio/ByteBuffer.put ([B)Ljava/nio/ByteBuffer;
      // 14b: aload 2
      // 14c: arraylength
      // 14d: invokevirtual java/nio/ByteBuffer.putInt (I)Ljava/nio/ByteBuffer;
      // 150: aload 2
      // 151: invokevirtual java/nio/ByteBuffer.put ([B)Ljava/nio/ByteBuffer;
      // 154: bipush 12
      // 156: invokestatic com/larpclient/account/AccountVault.random (I)[B
      // 159: invokevirtual java/nio/ByteBuffer.put ([B)Ljava/nio/ByteBuffer;
      // 15c: invokevirtual java/nio/ByteBuffer.array ()[B
      // 15f: astore 11
      // 161: iload 6
      // 163: sipush 21694
      // 166: sipush -2010
      // 169: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 16c: invokestatic javax/crypto/Cipher.getInstance (Ljava/lang/String;)Ljavax/crypto/Cipher;
      // 16f: astore 12
      // 171: aload 12
      // 173: bipush 1
      // 174: new javax/crypto/spec/SecretKeySpec
      // 177: dup
      // 178: aload 1
      // 179: sipush 21669
      // 17c: sipush -22446
      // 17f: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 182: invokespecial javax/crypto/spec/SecretKeySpec.<init> ([BLjava/lang/String;)V
      // 185: new javax/crypto/spec/GCMParameterSpec
      // 188: dup
      // 189: sipush 128
      // 18c: aload 11
      // 18e: aload 11
      // 190: arraylength
      // 191: bipush 12
      // 193: isub
      // 194: bipush 12
      // 196: invokespecial javax/crypto/spec/GCMParameterSpec.<init> (I[BII)V
      // 199: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
      // 19c: aload 12
      // 19e: aload 11
      // 1a0: invokevirtual javax/crypto/Cipher.updateAAD ([B)V
      // 1a3: aload 12
      // 1a5: aload 9
      // 1a7: invokevirtual javax/crypto/Cipher.doFinal ([B)[B
      // 1aa: astore 13
      // 1ac: aload 11
      // 1ae: arraylength
      // 1af: aload 13
      // 1b1: arraylength
      // 1b2: iadd
      // 1b3: invokestatic java/nio/ByteBuffer.allocate (I)Ljava/nio/ByteBuffer;
      // 1b6: aload 11
      // 1b8: invokevirtual java/nio/ByteBuffer.put ([B)Ljava/nio/ByteBuffer;
      // 1bb: aload 13
      // 1bd: invokevirtual java/nio/ByteBuffer.put ([B)Ljava/nio/ByteBuffer;
      // 1c0: invokevirtual java/nio/ByteBuffer.array ()[B
      // 1c3: astore 10
      // 1c5: ifne 1e7
      // 1c8: aload 10
      // 1ca: arraylength
      // 1cb: ldc 2097152
      // 1cd: if_icmple 1e1
      // 1d0: new com/larpclient/account/AccountVault$Failure
      // 1d3: dup
      // 1d4: sipush 21688
      // 1d7: sipush 22171
      // 1da: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 1dd: invokespecial com/larpclient/account/AccountVault$Failure.<init> (Ljava/lang/String;)V
      // 1e0: athrow
      // 1e1: aload 9
      // 1e3: bipush 0
      // 1e4: invokestatic java/util/Arrays.fill ([BB)V
      // 1e7: goto 208
      // 1ea: astore 11
      // 1ec: new com/larpclient/account/AccountVault$Failure
      // 1ef: dup
      // 1f0: sipush 21680
      // 1f3: sipush -17686
      // 1f6: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 1f9: invokespecial com/larpclient/account/AccountVault$Failure.<init> (Ljava/lang/String;)V
      // 1fc: athrow
      // 1fd: astore 14
      // 1ff: aload 9
      // 201: bipush 0
      // 202: invokestatic java/util/Arrays.fill ([BB)V
      // 205: aload 14
      // 207: athrow
      // 208: aload 0
      // 209: getfield com/larpclient/account/AccountVault.file Ljava/nio/file/Path;
      // 20c: aload 0
      // 20d: getfield com/larpclient/account/AccountVault.file Ljava/nio/file/Path;
      // 210: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 215: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 218: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001.lock" ]
      // 21d: invokeinterface java/nio/file/Path.resolveSibling (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 222: astore 11
      // 224: aload 11
      // 226: iload 6
      // 228: ifne 244
      // 22b: invokestatic java/nio/file/Files.isSymbolicLink (Ljava/nio/file/Path;)Z
      // 22e: ifeq 242
      // 231: new com/larpclient/account/AccountVault$Failure
      // 234: dup
      // 235: sipush 21689
      // 238: sipush 23561
      // 23b: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 23e: invokespecial com/larpclient/account/AccountVault$Failure.<init> (Ljava/lang/String;)V
      // 241: athrow
      // 242: aload 11
      // 244: bipush 3
      // 245: anewarray 390
      // 248: dup
      // 249: bipush 0
      // 24a: getstatic java/nio/file/StandardOpenOption.CREATE Ljava/nio/file/StandardOpenOption;
      // 24d: aastore
      // 24e: dup
      // 24f: bipush 1
      // 250: getstatic java/nio/file/StandardOpenOption.WRITE Ljava/nio/file/StandardOpenOption;
      // 253: aastore
      // 254: dup
      // 255: bipush 2
      // 256: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 259: aastore
      // 25a: invokestatic java/nio/channels/FileChannel.open (Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/nio/channels/FileChannel;
      // 25d: astore 12
      // 25f: aload 12
      // 261: invokevirtual java/nio/channels/FileChannel.tryLock ()Ljava/nio/channels/FileLock;
      // 264: astore 13
      // 266: iload 6
      // 268: ifne 287
      // 26b: aload 13
      // 26d: ifnonnull 281
      // 270: new com/larpclient/account/AccountVault$Failure
      // 273: dup
      // 274: sipush 21637
      // 277: sipush 15710
      // 27a: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 27d: invokespecial com/larpclient/account/AccountVault$Failure.<init> (Ljava/lang/String;)V
      // 280: athrow
      // 281: aload 11
      // 283: bipush 0
      // 284: invokestatic com/larpclient/account/AccountVault.privatePermissions (Ljava/nio/file/Path;Z)V
      // 287: aload 0
      // 288: iload 6
      // 28a: ifne 2a3
      // 28d: getfield com/larpclient/account/AccountVault.savedDigest [B
      // 290: ifnonnull 2a2
      // 293: aload 0
      // 294: iload 6
      // 296: ifne 2d6
      // 299: invokevirtual com/larpclient/account/AccountVault.exists ()Z
      // 29c: ifeq 2d5
      // 29f: goto 2c4
      // 2a2: aload 0
      // 2a3: iload 6
      // 2a5: ifne 2af
      // 2a8: invokevirtual com/larpclient/account/AccountVault.exists ()Z
      // 2ab: ifeq 2c4
      // 2ae: aload 0
      // 2af: iload 6
      // 2b1: ifne 2d6
      // 2b4: getfield com/larpclient/account/AccountVault.savedDigest [B
      // 2b7: aload 0
      // 2b8: invokevirtual com/larpclient/account/AccountVault.read ()[B
      // 2bb: invokestatic com/larpclient/account/AccountVault.digest ([B)[B
      // 2be: invokestatic java/security/MessageDigest.isEqual ([B[B)Z
      // 2c1: ifne 2d5
      // 2c4: new com/larpclient/account/AccountVault$Failure
      // 2c7: dup
      // 2c8: sipush 21691
      // 2cb: sipush -1609
      // 2ce: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 2d1: invokespecial com/larpclient/account/AccountVault$Failure.<init> (Ljava/lang/String;)V
      // 2d4: athrow
      // 2d5: aload 0
      // 2d6: getfield com/larpclient/account/AccountVault.file Ljava/nio/file/Path;
      // 2d9: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 2de: sipush 21676
      // 2e1: sipush -31270
      // 2e4: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 2e7: sipush 21635
      // 2ea: sipush 9739
      // 2ed: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 2f0: bipush 0
      // 2f1: anewarray 451
      // 2f4: invokestatic java/nio/file/Files.createTempFile (Ljava/nio/file/Path;Ljava/lang/String;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
      // 2f7: astore 14
      // 2f9: aload 14
      // 2fb: bipush 0
      // 2fc: invokestatic com/larpclient/account/AccountVault.privatePermissions (Ljava/nio/file/Path;Z)V
      // 2ff: aload 14
      // 301: bipush 1
      // 302: anewarray 390
      // 305: dup
      // 306: bipush 0
      // 307: getstatic java/nio/file/StandardOpenOption.WRITE Ljava/nio/file/StandardOpenOption;
      // 30a: aastore
      // 30b: invokestatic java/nio/channels/FileChannel.open (Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/nio/channels/FileChannel;
      // 30e: astore 15
      // 310: aload 10
      // 312: invokestatic java/nio/ByteBuffer.wrap ([B)Ljava/nio/ByteBuffer;
      // 315: astore 16
      // 317: aload 16
      // 319: invokevirtual java/nio/ByteBuffer.hasRemaining ()Z
      // 31c: ifeq 331
      // 31f: aload 15
      // 321: iload 6
      // 323: ifne 33e
      // 326: aload 16
      // 328: invokevirtual java/nio/channels/FileChannel.write (Ljava/nio/ByteBuffer;)I
      // 32b: pop
      // 32c: iload 6
      // 32e: ifeq 317
      // 331: aload 15
      // 333: iload 6
      // 335: ifne 343
      // 338: bipush 1
      // 339: invokevirtual java/nio/channels/FileChannel.force (Z)V
      // 33c: aload 15
      // 33e: ifnull 369
      // 341: aload 15
      // 343: invokevirtual java/nio/channels/FileChannel.close ()V
      // 346: goto 369
      // 349: astore 16
      // 34b: iload 6
      // 34d: ifne 35a
      // 350: aload 15
      // 352: ifnull 366
      // 355: aload 15
      // 357: invokevirtual java/nio/channels/FileChannel.close ()V
      // 35a: goto 366
      // 35d: astore 17
      // 35f: aload 16
      // 361: aload 17
      // 363: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 366: aload 16
      // 368: athrow
      // 369: aload 0
      // 36a: iload 6
      // 36c: ifne 376
      // 36f: getfield com/larpclient/account/AccountVault.savedDigest [B
      // 372: ifnonnull 384
      // 375: aload 0
      // 376: getfield com/larpclient/account/AccountVault.file Ljava/nio/file/Path;
      // 379: aload 14
      // 37b: invokestatic java/nio/file/Files.createLink (Ljava/nio/file/Path;Ljava/nio/file/Path;)Ljava/nio/file/Path;
      // 37e: pop
      // 37f: iload 6
      // 381: ifeq 39e
      // 384: aload 14
      // 386: aload 0
      // 387: getfield com/larpclient/account/AccountVault.file Ljava/nio/file/Path;
      // 38a: bipush 2
      // 38b: anewarray 422
      // 38e: dup
      // 38f: bipush 0
      // 390: getstatic java/nio/file/StandardCopyOption.ATOMIC_MOVE Ljava/nio/file/StandardCopyOption;
      // 393: aastore
      // 394: dup
      // 395: bipush 1
      // 396: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING Ljava/nio/file/StandardCopyOption;
      // 399: aastore
      // 39a: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // 39d: pop
      // 39e: aload 0
      // 39f: aload 10
      // 3a1: invokestatic com/larpclient/account/AccountVault.digest ([B)[B
      // 3a4: putfield com/larpclient/account/AccountVault.savedDigest [B
      // 3a7: aload 14
      // 3a9: invokestatic java/nio/file/Files.deleteIfExists (Ljava/nio/file/Path;)Z
      // 3ac: pop
      // 3ad: goto 3bb
      // 3b0: astore 18
      // 3b2: aload 14
      // 3b4: invokestatic java/nio/file/Files.deleteIfExists (Ljava/nio/file/Path;)Z
      // 3b7: pop
      // 3b8: aload 18
      // 3ba: athrow
      // 3bb: aload 13
      // 3bd: iload 6
      // 3bf: ifne 3c7
      // 3c2: ifnull 3ed
      // 3c5: aload 13
      // 3c7: invokevirtual java/nio/channels/FileLock.close ()V
      // 3ca: goto 3ed
      // 3cd: astore 14
      // 3cf: iload 6
      // 3d1: ifne 3de
      // 3d4: aload 13
      // 3d6: ifnull 3ea
      // 3d9: aload 13
      // 3db: invokevirtual java/nio/channels/FileLock.close ()V
      // 3de: goto 3ea
      // 3e1: astore 15
      // 3e3: aload 14
      // 3e5: aload 15
      // 3e7: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 3ea: aload 14
      // 3ec: athrow
      // 3ed: aload 12
      // 3ef: iload 6
      // 3f1: ifne 3f9
      // 3f4: ifnull 41f
      // 3f7: aload 12
      // 3f9: invokevirtual java/nio/channels/FileChannel.close ()V
      // 3fc: goto 41f
      // 3ff: astore 13
      // 401: iload 6
      // 403: ifne 410
      // 406: aload 12
      // 408: ifnull 41c
      // 40b: aload 12
      // 40d: invokevirtual java/nio/channels/FileChannel.close ()V
      // 410: goto 41c
      // 413: astore 14
      // 415: aload 13
      // 417: aload 14
      // 419: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 41c: aload 13
      // 41e: athrow
      // 41f: goto 435
      // 422: astore 12
      // 424: new com/larpclient/account/AccountVault$Failure
      // 427: dup
      // 428: sipush 21677
      // 42b: sipush -13040
      // 42e: invokestatic com/larpclient/account/AccountVault.a (II)Ljava/lang/String;
      // 431: invokespecial com/larpclient/account/AccountVault$Failure.<init> (Ljava/lang/String;)V
      // 434: athrow
      // 435: return
      // try (115 -> 194): 198 java/security/GeneralSecurityException
      // try (115 -> 194): 206 null
      // try (198 -> 207): 206 null
      // try (324 -> 343): 348 java/lang/Throwable
      // try (353 -> 355): 356 java/lang/Throwable
      // try (312 -> 393): 397 null
      // try (397 -> 398): 397 null
      // try (255 -> 403): 410 java/lang/Throwable
      // try (415 -> 417): 418 java/lang/Throwable
      // try (250 -> 424): 431 java/lang/Throwable
      // try (436 -> 438): 439 java/lang/Throwable
      // try (233 -> 445): 446 java/nio/channels/OverlappingFileLockException
   }

   private static byte[] random(int var0) {
      byte[] var1 = new byte[var0];
      new SecureRandom().nextBytes(var1);
      return var1;
   }

   private static byte[] digest(byte[] var0) {
      try {
         return MessageDigest.getInstance("SHA-256").digest(var0);
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   private static void privatePermissions(Path var0, boolean var1) throws IOException {
      try {
         Files.setPosixFilePermissions(var0, PosixFilePermissions.fromString(var1 ? "rwx------" : "rw-------"));
      } catch (UnsupportedOperationException var3) {
      }
   }

   @Override
   public synchronized void close() {
      boolean var1 = j;
      AccountVault var10000 = this;
      if (!var1) {
         if (this.key != null) {
            Arrays.fill(this.key, (byte)0);
         }

         this.key = this.wrappedKey = this.savedDigest = null;
         this.entries.clear();
         this.proxies.clear();
         var10000 = this;
      }

      var10000.activeProxy = null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record Entry(UUID id, String name, JsonObject authentication) {
      private static  String[] a;
      private static  String[] b;

      public Entry(UUID id, String name, JsonObject authentication) {
         boolean var10000 = AccountVault.j;
         
         boolean var4 = var10000;
         Objects.requireNonNull(id);
         String var5 = name;
         if (!var4) {
            if (name == null) {
               throw new IllegalArgumentException("Invalid Minecraft name");
            }

            var5 = name;
         }

         if (!var4) {
            if (!var5.matches("[A-Za-z0-9_]{1,16}")) {
               throw new IllegalArgumentException("Invalid Minecraft name");
            }

            authentication = Objects.requireNonNull(authentication).deepCopy();
            if (var4) {
               return;
            }

            var5 = authentication.toString();
         }

         if (var5.length() > 65536) {
            throw new IllegalArgumentException("Account state too large");
         }

         this.id = id;
         this.name = name;
         this.authentication = authentication;
      }

      public JsonObject authentication() {
         return this.authentication.deepCopy();
      }

      public boolean token() {
         return TokenLogin.saved(this.authentication);
      }

      public Instant tokenExpiry() {
         return TokenLogin.expiresAt(this.authentication);
      }

      @Override
      public String toString() {
         return "Saved Minecraft account";
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public static final class Failure extends IOException {
      public Failure(String var1) {
         super(var1);
      }
   }

   public interface Protection {
      byte[] protect(byte[] var1) throws IOException;

      byte[] unprotect(byte[] var1) throws IOException;
   }
}
