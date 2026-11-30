package com.larpclient.auth;

import com.google.gson.JsonObject;
import com.larpclient.gw;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Arrays;

final class x {
   private final Path T;
   private final Path Y;
   private final t q;
   private static  String[] a;
   private static  String[] b;

   x(Path var1, Path var2) {
      this.T = var1;
      this.Y = var2;
      this.q = new t(var2.getParent());
   }

   String b() {
      boolean var10000 = l.v;
      String var2 = this.J(this.T);
      String var3 = this.J(this.Y);
      boolean var1 = var10000;
      String var4 = var2;
      if (!var1) {
         var4 = var2.isEmpty() ? var3 : var2;
      }

      return var4;
   }

   String M(String var1) {
      boolean var10000 = l.v;
      String var3 = this.J(this.Y);
      boolean var2 = var10000;
      String var4 = var3;
      if (!var2) {
         var4 = var3.equals(var1) ? "" : var3;
      }

      return var4;
   }

   void E(String var1) {
      try {
         r.B(K(this.Y), () -> {
            boolean var2 = l.v;
            if (!var2 && var1.equals(this.M(r.M(this.Y)))) {
               Files.deleteIfExists(this.Y);
            }

            return null;
         });
      } catch (IOException | RuntimeException var3) {
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   x.p a(String var1, boolean var2) {
      x var10 = null;
      IOException var4 = null;
      IOException var5 = null;
      boolean var3 = l.v;

      try {
         this.E(this.T, var1, true);
      } catch (IOException var8) {
         var4 = var8;
      }

      boolean var10000 = var1.isBlank();
      if (!var3) {
         if (var10000) {
            return new x.p(var4, var5);
         }

         var10000 = var2;
      }

      label39: {
         label38: {
            if (!var3) {
               if (var10000) {
                  break label38;
               }

               var10 = this;
               if (var3) {
                  break label39;
               }

               var10000 = Files.exists(this.Y);
            }

            if (var10000) {
               return new x.p(var4, var5);
            }
         }

         try {
            var10 = this;
         } catch (IOException var9) {
            return new x.p(var4, var9);
         }
      }

      try {
         var10.E(this.Y, var1, var2);
      } catch (IOException var7) {
         var5 = var7;
      }

      return new x.p(var4, var5);
   }

   private static Path K(Path var0) {
      return var0.resolveSibling(var0.getFileName() + ".lock");
   }

   private String J(Path var1) {
      boolean var2 = l.v;

      try {
         JsonObject var3 = r.M(var1);
         String var4 = this.M(var3);
         String var10000 = var4;
         if (!var2) {
            label29:
            if (!var4.isEmpty()) {
               boolean var9 = var3.has(a(3931, 19115));
               if (!var2) {
                  if (var9) {
                     break label29;
                  }

                  var9 = t.w();
               }

               if (var9) {
                  try {
                     r.B(K(var1), () -> {
                        boolean var10000x = l.v;
                        JsonObject var4x = r.M(var1);
                        boolean var3x = var10000x;
                        var10000x = var4x.has(a(3929, -11705));
                        if (!var3x) {
                           if (var10000x) {
                              return null;
                           }

                           var10000x = var4.equals(this.M(var4x));
                        }

                        if (var10000x) {
                           this.I(var1, var4, true);
                        }

                        return null;
                     });
                  } catch (IOException | RuntimeException var6) {
                     gw.f(a(3924, -28984), a(3934, 16563), var6);
                  }
               }
            }

            var10000 = var4;
         }

         return var10000;
      } catch (NoSuchFileException var7) {
         return "";
      } catch (IOException | RuntimeException var8) {
         gw.a(a(3925, 8189), a(3932, -9050));
         return "";
      }
   }

   private String M(JsonObject var1) throws IOException {
      boolean var2;
      String var3;
      label92: {
         var2 = l.v;
         JsonObject var10000 = var1;
         if (!var2) {
            if (var1.has(a(3929, -11705))) {
               byte[] var4 = this.q.l(var1.get(a(3929, -11705)).getAsString(), a(3928, -5249));

               try {
                  var3 = new String(var4, StandardCharsets.US_ASCII);
               } finally {
                  Arrays.fill(var4, (byte)0);
               }

               if (!var2) {
                  break label92;
               }
            }

            var10000 = var1;
         }

         String var10001;
         label94: {
            if (!var2) {
               if (!var10000.has(a(3927, -12179))) {
                  return "";
               }

               var10000 = var1;
               var10001 = a(3927, -12179);
               if (var2) {
                  break label94;
               }

               var10000 = var1.get(var10001);
            }

            if (var10000.isJsonNull()) {
               return "";
            }

            var10000 = var1;
            var10001 = a(3927, -12179);
         }

         var3 = var10000.get(var10001).getAsString();
         if (var2) {
            return "";
         }
      }

      String var9 = var3;
      if (!var2) {
         var9 = var3.matches(a(3933, 19251)) ? var3 : "";
      }

      return var9;
   }

   private void E(Path var1, String var2, boolean var3) throws IOException {
      r.B(K(var1), () -> {
         label16: {
            boolean var4 = l.v;
            boolean var10000 = var3;
            if (!var4) {
               if (var3) {
                  break label16;
               }

               var10000 = Files.exists(var1);
            }

            if (var10000) {
               return null;
            }
         }

         this.I(var1, var2, false);
         return null;
      });
   }

   private void I(Path param1, String param2, boolean param3) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/auth/l.v Z
      // 03: istore 4
      // 05: iload 4
      // 07: new com/google/gson/JsonObject
      // 0a: dup
      // 0b: invokespecial com/google/gson/JsonObject.<init> ()V
      // 0e: astore 5
      // 10: ifne b8
      // 13: aload 2
      // 14: invokevirtual java/lang/String.isBlank ()Z
      // 17: ifne b2
      // 1a: aload 2
      // 1b: getstatic java/nio/charset/StandardCharsets.US_ASCII Ljava/nio/charset/Charset;
      // 1e: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 21: astore 6
      // 23: aload 0
      // 24: getfield com/larpclient/auth/x.q Lcom/larpclient/auth/t;
      // 27: aload 6
      // 29: sipush 3926
      // 2c: sipush -13706
      // 2f: invokestatic com/larpclient/auth/x.a (II)Ljava/lang/String;
      // 32: invokevirtual com/larpclient/auth/t.k ([BLjava/lang/String;)Ljava/lang/String;
      // 35: astore 7
      // 37: iload 4
      // 39: ifne 51
      // 3c: aload 7
      // 3e: ifnull 56
      // 41: aload 5
      // 43: sipush 3929
      // 46: sipush -11705
      // 49: invokestatic com/larpclient/auth/x.a (II)Ljava/lang/String;
      // 4c: aload 7
      // 4e: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 51: iload 4
      // 53: ifeq 9e
      // 56: iload 3
      // 57: iload 4
      // 59: ifne 76
      // 5c: ifeq 66
      // 5f: aload 6
      // 61: bipush 0
      // 62: invokestatic java/util/Arrays.fill ([BB)V
      // 65: return
      // 66: aload 1
      // 67: invokestatic com/larpclient/auth/r.M (Ljava/nio/file/Path;)Lcom/google/gson/JsonObject;
      // 6a: sipush 3929
      // 6d: sipush -11705
      // 70: invokestatic com/larpclient/auth/x.a (II)Ljava/lang/String;
      // 73: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 76: ifeq 8a
      // 79: new java/io/IOException
      // 7c: dup
      // 7d: sipush 3930
      // 80: sipush 6899
      // 83: invokestatic com/larpclient/auth/x.a (II)Ljava/lang/String;
      // 86: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 89: athrow
      // 8a: goto 8f
      // 8d: astore 8
      // 8f: aload 5
      // 91: sipush 3935
      // 94: sipush -3645
      // 97: invokestatic com/larpclient/auth/x.a (II)Ljava/lang/String;
      // 9a: aload 2
      // 9b: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 9e: aload 6
      // a0: bipush 0
      // a1: invokestatic java/util/Arrays.fill ([BB)V
      // a4: goto b2
      // a7: astore 9
      // a9: aload 6
      // ab: bipush 0
      // ac: invokestatic java/util/Arrays.fill ([BB)V
      // af: aload 9
      // b1: athrow
      // b2: aload 1
      // b3: aload 5
      // b5: invokestatic com/larpclient/auth/r.t (Ljava/nio/file/Path;Lcom/google/gson/JsonObject;)V
      // b8: return
      // try (43 -> 57): 58 java/nio/file/NoSuchFileException
      // try (43 -> 57): 58 com/google/gson/JsonParseException
      // try (15 -> 39): 69 null
      // try (43 -> 65): 69 null
      // try (69 -> 70): 69 null
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record p(IOException localFailure, IOException sharedFailure) {
   }
}
