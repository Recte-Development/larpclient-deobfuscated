package com.larpclient;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ByteChannel;
import java.nio.channels.SocketChannel;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

final class b7 {
   static final int c = 65536;
   private static  String[] a;
   private static  String[] b;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static List<String> Y(String var0, Map<String, String> var1) {
      int var2;
      ArrayList var3;
      label169: {
         int var10000 = b3.I;
         var3 = new ArrayList();
         var2 = var10000;
         byte var13 = (byte)(com.larpclient.DecompiledValues.byteValue(var0.toLowerCase(Locale.ROOT).startsWith("windows")));
         if (var2 == 0) {
            if (var13 == 0) {
               break label169;
            }

            var13 = 0;
         }

         int var4 = var13;

         while (var4 < 10) {
            if (var2 != 0) {
               return var3;
            }

            var3.add("\\\\?\\pipe\\discord-ipc-" + var4);
            var4++;
            if (var2 != 0) {
               break;
            }
         }

         if (var2 == 0) {
            return List.copyOf(var3);
         }
      }

      LinkedHashSet var10 = new LinkedHashSet();
      Iterator var5 = List.of("XDG_RUNTIME_DIR", "TMPDIR", "TMP", "TEMP").iterator();

      String var11;
      Iterator var12;
      while (true) {
         if (var5.hasNext()) {
            var11 = (String)var5.next();
            if (var2 != 0) {
               var11 = (String)var1;
               List var14 = List.of("", "app/com.discordapp.Discord", "snap.discord");
               if (var2 != 0) {
                  return var14;
               }

               var12 = var14.iterator();
               break;
            }

            String var7 = (String)var1.get(var11);
            if (var2 == 0) {
               if (var7 != null) {
                  boolean var15 = var7.isBlank();
                  if (var2 == 0) {
                     if (!var15) {
                        var10.add(var7);
                     }
                  }

                  if (var2 == 0) {
                     continue;
                  }
               } else if (var2 == 0) {
                  continue;
               }
            } else {
               boolean var16 = var7.isBlank();
               if (var2 == 0) {
                  if (!var16) {
                     var10.add(var7);
                  }
               }

               if (var2 == 0) {
                  continue;
               }
            }

            var10.add("/tmp");
            var5 = var10.iterator();
         } else {
            var10.add("/tmp");
            var5 = var10.iterator();
         }

         if (!var5.hasNext()) {
            return List.copyOf(var3);
         }

         var11 = (String)var5.next();
         List var17 = List.of("", "app/com.discordapp.Discord", "snap.discord");
         if (var2 != 0) {
            return var17;
         }

         var12 = var17.iterator();
         break;
      }

      label143:
      while (true) {
         while (!var12.hasNext()) {
            if (var2 != 0 || !var5.hasNext()) {
               return List.copyOf(var3);
            }

            var11 = (String)var5.next();
            List var21 = List.of("", "app/com.discordapp.Discord", "snap.discord");
            if (var2 != 0) {
               return var21;
            }

            var12 = var21.iterator();
         }

         String var8 = (String)var12.next();
         if (var2 == 0) {
            int var9 = 0;

            while (var9 < 10) {
               if (var2 != 0) {
                  continue label143;
               }

               var3.add(Path.of(var11).resolve(var8).resolve("discord-ipc-" + var9).toString());
               var9++;
               if (var2 != 0) {
                  if (var2 != 0) {
                     if (var2 != 0 || !var5.hasNext()) {
                        return List.copyOf(var3);
                     }

                     var11 = (String)var5.next();
                     List var20 = List.of("", "app/com.discordapp.Discord", "snap.discord");
                     if (var2 != 0) {
                        return var20;
                     }

                     var12 = var20.iterator();
                  }
                  continue label143;
               }
            }

            if (var2 != 0) {
               if (var2 != 0 || !var5.hasNext()) {
                  break;
               }

               var11 = (String)var5.next();
               List var19 = List.of("", "app/com.discordapp.Discord", "snap.discord");
               if (var2 != 0) {
                  return var19;
               }

               var12 = var19.iterator();
            }
         } else {
            if (!var5.hasNext()) {
               break;
            }

            var11 = (String)var5.next();
            List var18 = List.of("", "app/com.discordapp.Discord", "snap.discord");
            if (var2 != 0) {
               return var18;
            }

            var12 = var18.iterator();
         }
      }

      return List.copyOf(var3);
   }

   static ByteChannel T(String var0) throws IOException {
      int var1 = b3.I;
      if (var0.startsWith("\\\\?\\pipe\\")) {
         return new a3(var0);
      }

      SocketChannel var2 = SocketChannel.open(StandardProtocolFamily.UNIX);

      try {
         var2.configureBlocking(false);
         var2.connect(UnixDomainSocketAddress.of(var0));
         long var3 = System.nanoTime() + TimeUnit.SECONDS.toNanos(1L);

         while (true) {
            if (!var2.finishConnect()) {
               if (var1 != 0) {
                  break;
               }

               if (System.nanoTime() >= var3) {
                  throw new IOException("Discord socket connect timed out");
               }

               i();
               if (var1 == 0) {
                  continue;
               }
            }

            var2.configureBlocking(true);
            break;
         }

         return var2;
      } catch (IOException | RuntimeException var5) {
         var2.close();
         throw var5;
      }
   }

   static void o(ByteChannel var0, int var1, byte[] var2) throws IOException {
      int var3 = b3.I;
      int var10000 = var2.length;
      if (var3 == 0) {
         if (var10000 > 65536) {
            throw new IOException("Oversized Discord IPC frame");
         }

         var10000 = 8 + var2.length;
      }

      ByteBuffer var4 = ByteBuffer.allocate(var10000).order(ByteOrder.LITTLE_ENDIAN);
      var4.putInt(var1).putInt(var2.length).put(var2).flip();

      while (true) {
         var10000 = (com.larpclient.DecompiledValues.integer(var4.hasRemaining()));

         do {
            if (var10000 == 0) {
               return;
            }

            var10000 = var0.write(var4);
         } while (var3 != 0);

         if (var10000 == 0) {
            i();
            if (var3 != 0) {
               return;
            }
         }
      }
   }

   static b7.y P(ByteChannel var0) throws IOException {
      int var10000 = b3.I;
      ByteBuffer var2 = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
      d(var0, var2);
      var2.flip();
      int var3 = var2.getInt();
      int var1 = var10000;
      int var4 = var2.getInt();
      var10000 = var3;
      if (var1 == 0) {
         if (var3 < 0) {
            throw new IOException("Invalid Discord IPC frame header");
         }

         var10000 = var3;
      }

      if (var1 == 0) {
         if (var10000 > 4) {
            throw new IOException("Invalid Discord IPC frame header");
         }

         var10000 = var4;
      }

      if (var1 == 0) {
         if (var10000 < 0) {
            throw new IOException("Invalid Discord IPC frame header");
         }

         var10000 = var4;
      }

      if (var1 == 0) {
         if (var10000 > 65536) {
            throw new IOException("Invalid Discord IPC frame header");
         }

         var10000 = var4;
      }

      ByteBuffer var5 = ByteBuffer.allocate(var10000);
      d(var0, var5);
      return new b7.y(var3, var5.array());
   }

   private static void d(ByteChannel var0, ByteBuffer var1) throws IOException {
      int var2 = b3.I;

      while (var1.hasRemaining()) {
         int var3 = var0.read(var1);
         int var10000 = var3;
         if (var2 == 0) {
            if (var3 < 0) {
               throw new EOFException("Discord IPC closed");
            }

            var10000 = var3;
         }

         if (var10000 == 0) {
            i();
         }

         if (var2 != 0) {
            break;
         }
      }
   }

   private static void i() throws InterruptedIOException {
      try {
         Thread.sleep(25L);
      } catch (InterruptedException var1) {
         Thread.currentThread().interrupt();
         throw new InterruptedIOException("Discord IPC interrupted");
      }
   }

   private b7() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record y(int opcode, byte[] data) {
   }
}
