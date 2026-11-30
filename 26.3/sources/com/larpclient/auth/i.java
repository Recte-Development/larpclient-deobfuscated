package com.larpclient.auth;

import com.sun.jna.NativeLibrary;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.Arrays;

final class i {
   private static  String o;
   private static final int u = 32;
   private final Path R;
   private final String z;
   private byte[] b;
   private static  String[] a;
   private static  String[] c;

   i(Path var1) {
      this.R = var1;
      this.z = l.N(var1.toAbsolutePath().normalize().toString());
   }

   static boolean E() {
      boolean var0 = l.v;
      boolean var10000 = Platform.isMac();
      if (!var0) {
         if (var10000) {
            return true;
         }

         var10000 = Platform.isLinux();
      }

      if (!var0) {
         if (var10000) {
            String var1 = System.getenv("DBUS_SESSION_BUS_ADDRESS");
            String var2 = System.getenv("XDG_RUNTIME_DIR");
            String var3 = var1;
            if (!var0) {
               if (var1 != null) {
                  var10000 = var1.isBlank();
                  if (var0) {
                     return var10000;
                  }

                  if (!var10000) {
                     return true;
                  }
               }

               var3 = var2;
            }

            if (!var0) {
               if (var3 == null) {
                  return false;
               }

               var3 = var2;
            }

            var10000 = Files.exists(Path.of(var3, "bus"));
            if (var0) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   synchronized byte[] V(boolean var1) throws IOException {
      boolean var2 = l.v;
      i var10000 = this;
      if (!var2) {
         if (this.b == null) {
            if (!E()) {
               return null;
            }

            try {
               this.b = this.c();
               var10000 = this;
               if (!var2) {
                  if (this.b == null && var1) {
                     this.b = com.larpclient.auth.r.B(this.R.resolve("keyring.lock"), () -> {
                        boolean var10000x = l.v;
                        byte[] var2x = this.c();
                        boolean var1x = var10000x;
                        byte[] var6x = var2x;
                        if (!var1x) {
                           if (var2x != null) {
                              return var2x;
                           }

                           var6x = new byte[32];
                        }

                        byte[] var3 = var6x;
                        new SecureRandom().nextBytes(var3);

                        try {
                           this.Y(var3);
                           return var3;
                        } catch (IOException | RuntimeException | LinkageError var5x) {
                           Arrays.fill(var3, (byte)0);
                           throw var5x;
                        }
                     });
                  }

                  var10000 = this;
               }

               return var10000.b;
            } catch (i.a var4) {
               return null;
            } catch (RuntimeException | LinkageError var5) {
               throw D("Unable to access the OS credential keyring", com.larpclient.auth.b.Q(var5), var5);
            }
         }

         var10000 = this;
      }

      return var10000.b;
   }

   private byte[] c() throws IOException {
      boolean var1 = l.v;
      byte[] var2 = Platform.isMac() ? this.f() : this.d();
      byte[] var10000 = var2;
      if (!var1) {
         label25:
         if (var2 != null) {
            var10000 = var2;
            if (!var1) {
               if (var2.length == 32) {
                  break label25;
               }

               var10000 = var2;
            }

            Arrays.fill(var10000, (byte)0);
            throw D("Invalid Larp key in the OS credential keyring", "", null);
         }

         var10000 = var2;
      }

      return var10000;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void Y(byte[] var1) throws IOException {
      boolean var2 = l.v;
      if (Platform.isMac()) {
         byte[] var3 = "com.larpclient.credentials".getBytes(StandardCharsets.US_ASCII);
         byte[] var4 = this.z.getBytes(StandardCharsets.US_ASCII);
         int var5 = ((i.z)null).J.getFunction("SecKeychainAddGenericPassword").invokeInt(new Object[]{null, var3.length, var3, var4.length, var4, var1.length, var1, null});
         if (var2) {
            throw D("Could not store the Larp key in macOS Keychain (" + var5 + ")", "Keychain store status " + var5, null);
         }

         if (var5 != 0) {
            throw D("Could not store the Larp key in macOS Keychain (" + var5 + ")", "Keychain store status " + var5, null);
         }

         if (!var2) {
            return;
         }
      }

      PointerByReference var11 = new PointerByReference();
      NativeLibrary var12 = M();
      Pointer var13 = o(var12);
      boolean var9 = false /* VF: Semaphore variable */;

      try {
         var9 = true;
         int var6 = var12.getFunction("secret_password_store_sync")
            .invokeInt(new Object[]{var13, null, "Larp Client credentials", l.s(var1), null, var11, "scope", this.z, null});
         if (var2) {
            var9 = false;
            return;
         }

         S(var11);
         if (var6 == 0) {
            throw D("Could not store the Larp key in Secret Service", "", null);
         }

         var9 = false;
      } finally {
         if (var9) {
            var12.getFunction("secret_schema_unref").invokeVoid(new Object[]{var13});
         }
      }

      var12.getFunction("secret_schema_unref").invokeVoid(new Object[]{var13});
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private byte[] f() throws IOException {
      int var10000 = (com.larpclient.DecompiledValues.integer(l.v));
      byte[] var2 = "com.larpclient.credentials".getBytes(StandardCharsets.US_ASCII);
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      byte[] var3 = this.z.getBytes(StandardCharsets.US_ASCII);
      IntByReference var4 = new IntByReference();
      PointerByReference var5 = new PointerByReference();
      NativeLibrary var6 = ((i.z)null).J;
      int var7 = var6.getFunction("SecKeychainFindGenericPassword").invokeInt(new Object[]{null, var2.length, var2, var3.length, var3, var4, var5, null});
      var10000 = var7;
      if (!var1) {
         if (var7 == -25300) {
            return null;
         }

         var10000 = var7;
      }

      if (!var1) {
         if (var10000 == 0) {
            Pointer var8 = var5.getValue();
            if (var8 == null) {
               throw D("Missing Larp key data in macOS Keychain", "", null);
            }

            boolean var12 = false /* VF: Semaphore variable */;

            byte[] var9;
            try {
               var12 = true;
               if (var4.getValue() != 32) {
                  throw D("Invalid Larp key length in macOS Keychain", "", null);
               }

               var9 = var8.getByteArray(0L, 32);
               var12 = false;
            } finally {
               if (var12) {
                  var6.getFunction("SecKeychainItemFreeContent").invokeInt(new Object[]{null, var8});
               }
            }

            var6.getFunction("SecKeychainItemFreeContent").invokeInt(new Object[]{null, var8});
            return var9;
         }

         var10000 = var7;
      }

      throw D("Could not unlock the Larp key from macOS Keychain (" + var10000 + ")", "Keychain lookup status " + var7, null);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private byte[] d() throws IOException {
      java.lang.String var25 = null;
      boolean var10000 = l.v;
      PointerByReference var2 = new PointerByReference();
      NativeLibrary var3 = M();
      Pointer var4 = o(var3);
      boolean var1 = var10000;
      boolean var11 = false /* VF: Semaphore variable */;

      byte[] var6;
      try {
         var11 = true;
         Pointer var5 = var3.getFunction("secret_password_lookup_sync").invokePointer(new Object[]{var4, null, var2, "scope", this.z, null});
         boolean var14 = false /* VF: Semaphore variable */;

         try {
            label90: {
               var14 = true;
               S(var2);
               Pointer var24 = var5;
               if (!var1) {
                  if (var5 == null) {
                     var25 = null;
                     break label90;
                  }

                  var24 = var5;
               }

               var25 = l.N(var24.getString(0L, "UTF-8"));
            }

            var6 = var25;
            if (var1) {
               var11 = false;
               var14 = false;
               return var6;
            }

            var14 = false;
         } finally {
            if (var14) {
               if (var5 != null) {
                  var3.getFunction("secret_password_free").invokeVoid(new Object[]{var5});
               }
            }
         }

         if (var5 != null) {
            var3.getFunction("secret_password_free").invokeVoid(new Object[]{var5});
            var11 = false;
         } else {
            var11 = false;
         }
      } finally {
         if (var11) {
            var3.getFunction("secret_schema_unref").invokeVoid(new Object[]{var4});
         }
      }

      var3.getFunction("secret_schema_unref").invokeVoid(new Object[]{var4});
      return var6;
   }

   private static NativeLibrary M() throws i.a {
      try {
         return i.x.r;
      } catch (UnsatisfiedLinkError | NoClassDefFoundError var1) {
         throw new i.a();
      }
   }

   private static Pointer o(NativeLibrary var0) throws IOException {
      boolean var10000 = l.v;
      Pointer var2 = var0.getFunction("secret_schema_new").invokePointer(new Object[]{"com.larpclient.credentials", 0, "scope", 0, null});
      boolean var1 = var10000;
      Pointer var3 = var2;
      if (!var1) {
         if (var2 == null) {
            throw D("Could not create the Larp Secret Service schema", "", null);
         }

         var3 = var2;
      }

      return var3;
   }

   private static void S(PointerByReference param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/auth/l.v Z
      // 03: aload 0
      // 04: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 07: astore 2
      // 08: istore 1
      // 09: aload 2
      // 0a: ifnonnull 0e
      // 0d: return
      // 0e: getstatic com/larpclient/auth/i$r.X Lcom/sun/jna/NativeLibrary;
      // 11: astore 3
      // 12: getstatic com/larpclient/auth/i$n.z Lcom/sun/jna/NativeLibrary;
      // 15: sipush 18011
      // 18: sipush 24801
      // 1b: invokestatic com/larpclient/auth/i.a (II)Ljava/lang/String;
      // 1e: invokevirtual com/sun/jna/NativeLibrary.getFunction (Ljava/lang/String;)Lcom/sun/jna/Function;
      // 21: bipush 1
      // 22: anewarray 4
      // 25: dup
      // 26: bipush 0
      // 27: aload 2
      // 28: aastore
      // 29: invokevirtual com/sun/jna/Function.invokePointer ([Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 2c: astore 4
      // 2e: iload 1
      // 2f: ldc ""
      // 31: astore 5
      // 33: ifne 43
      // 36: aload 4
      // 38: ifnull ab
      // 3b: aload 4
      // 3d: lconst_0
      // 3e: invokevirtual com/sun/jna/Pointer.getString (J)Ljava/lang/String;
      // 41: astore 5
      // 43: sipush 18009
      // 46: sipush 4592
      // 49: invokestatic com/larpclient/auth/i.a (II)Ljava/lang/String;
      // 4c: aload 5
      // 4e: iload 1
      // 4f: ifne 63
      // 52: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 55: ifne 69
      // 58: sipush 18007
      // 5b: sipush 17353
      // 5e: invokestatic com/larpclient/auth/i.a (II)Ljava/lang/String;
      // 61: aload 5
      // 63: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 66: ifeq 71
      // 69: new com/larpclient/auth/i$a
      // 6c: dup
      // 6d: invokespecial com/larpclient/auth/i$a.<init> ()V
      // 70: athrow
      // 71: aload 3
      // 72: sipush 17986
      // 75: sipush 24847
      // 78: invokestatic com/larpclient/auth/i.a (II)Ljava/lang/String;
      // 7b: invokevirtual com/sun/jna/NativeLibrary.getFunction (Ljava/lang/String;)Lcom/sun/jna/Function;
      // 7e: bipush 1
      // 7f: anewarray 4
      // 82: dup
      // 83: bipush 0
      // 84: aload 4
      // 86: aastore
      // 87: invokevirtual com/sun/jna/Function.invokeVoid ([Ljava/lang/Object;)V
      // 8a: goto ab
      // 8d: astore 6
      // 8f: aload 3
      // 90: sipush 17990
      // 93: sipush 21295
      // 96: invokestatic com/larpclient/auth/i.a (II)Ljava/lang/String;
      // 99: invokevirtual com/sun/jna/NativeLibrary.getFunction (Ljava/lang/String;)Lcom/sun/jna/Function;
      // 9c: bipush 1
      // 9d: anewarray 4
      // a0: dup
      // a1: bipush 0
      // a2: aload 4
      // a4: aastore
      // a5: invokevirtual com/sun/jna/Function.invokeVoid ([Ljava/lang/Object;)V
      // a8: aload 6
      // aa: athrow
      // ab: sipush 17987
      // ae: sipush 18534
      // b1: invokestatic com/larpclient/auth/i.a (II)Ljava/lang/String;
      // b4: aload 5
      // b6: iload 1
      // b7: ifne d2
      // ba: ifnull c9
      // bd: aload 5
      // bf: iload 1
      // c0: ifne d2
      // c3: invokevirtual java/lang/String.isEmpty ()Z
      // c6: ifeq d5
      // c9: sipush 18000
      // cc: sipush 12107
      // cf: invokestatic com/larpclient/auth/i.a (II)Ljava/lang/String;
      // d2: goto d7
      // d5: aload 5
      // d7: aconst_null
      // d8: invokestatic com/larpclient/auth/i.D (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Lcom/larpclient/auth/b;
      // db: athrow
      // dc: astore 7
      // de: aload 3
      // df: sipush 17984
      // e2: sipush 9719
      // e5: invokestatic com/larpclient/auth/i.a (II)Ljava/lang/String;
      // e8: invokevirtual com/sun/jna/NativeLibrary.getFunction (Ljava/lang/String;)Lcom/sun/jna/Function;
      // eb: bipush 1
      // ec: anewarray 4
      // ef: dup
      // f0: bipush 0
      // f1: aload 2
      // f2: aastore
      // f3: invokevirtual com/sun/jna/Function.invokeVoid ([Ljava/lang/Object;)V
      // f6: aload 7
      // f8: athrow
      // try (29 -> 51): 64 null
      // try (64 -> 65): 64 null
      // try (10 -> 100): 99 null
   }

   private static b D(String var0, String var1, Throwable var2) {
      return new b(((b.e)null).F, var0, var1, var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class a extends IOException {
   }

   private static final class n {
      static NativeLibrary z;

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private static final class r {
      static NativeLibrary X;

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private static final class x {
      static NativeLibrary r;

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private static final class z {
      static NativeLibrary J;

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
