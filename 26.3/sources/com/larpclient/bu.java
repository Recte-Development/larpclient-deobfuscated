package com.larpclient;

import com.larpclient.module.Module;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public final class bu implements AutoCloseable {
   static final int S = 1048576;
   private static final int Y = 32;
   private static final int Q = 65536;
   private final SocketChannel m;
   private final Selector q;
   private int R;
   private volatile boolean F;
   private static  String[] a;
   private static  String[] b;

   bu(SocketChannel var1, String var2, long var3) throws IOException, InterruptedException {
      this.m = var1;
      var1.configureBlocking(false);
      this.q = Selector.open();

      try {
         var1.register(this.q, 0);
         this.x(var2, var3);
         if (this.h(a(18851, 24401), a(18857, -8529), a(18867, 7265), a(18855, 475), var3) == null) {
            throw new IOException(a(18874, 9686));
         }
      } catch (IOException | InterruptedException | RuntimeException var6) {
         this.q.close();
         throw var6;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static bu n(long var0) throws IOException, InterruptedException {
      String var3 = M();
      IOException var4 = null;
      int var10000 = m0.u;
      Iterator var5 = R(System.getenv(a(18858, -24194)), System.getenv(a(18866, -16263)), var3).iterator();
      int var2 = var10000;

      while (true) {
         label121:
         if (var5.hasNext()) {
            String var6 = (String)var5.next();
            if (var2 != 0) {
               break;
            }

            if (!Files.exists(Path.of(var6))) {
               continue;
            }

            SocketChannel var7 = null;
            boolean var13 = false /* VF: Semaphore variable */;

            bu var9;
            label111: {
               label110: {
                  try {
                     try {
                        var13 = true;
                        var7 = SocketChannel.open(UnixDomainSocketAddress.of(var6));
                        bu var8 = new bu(var7, var3, var0);
                        var7 = null;
                        var9 = var8;
                        var13 = false;
                        break label111;
                     } catch (IOException var14) {
                        var4 = var14;
                        if (var2 != 0) {
                           var13 = false;
                           break label110;
                        }
                     }

                     var13 = false;
                  } finally {
                     if (var13) {
                        label89: {
                           SocketChannel var20 = var7;
                           if (var2 == 0) {
                              if (var7 == null) {
                                 break label89;
                              }

                              var20 = var7;
                           }

                           var20.close();
                        }
                     }
                  }

                  if (var7 != null) {
                     var7.close();
                  }
               }

               if (var2 == 0) {
                  continue;
               }
               break label121;
            }

            SocketChannel var22 = var7;
            if (var2 == 0) {
               if (var7 == null) {
                  return var9;
               }

               var22 = var7;
            }

            var22.close();
            return var9;
         }

         if (var2 != 0) {
            throw var4;
         }

         if (var4 != null) {
            throw var4;
         }
         break;
      }

      throw new IOException(a(18861, -8094));
   }

   static List<String> R(String var0, String var1, String var2) {
      int var3;
      LinkedHashSet var4;
      String var15;
      label115: {
         label118: {
            int var10000 = m0.u;
            var4 = new LinkedHashSet();
            var3 = var10000;
            var15 = var0;
            if (var3 == 0) {
               if (var0 != null) {
                  String[] var5 = var0.split(";");
                  int var6 = var5.length;
                  int var7 = 0;

                  while (var7 < var6) {
                     String var8 = var5[var7];
                     if (var3 != 0) {
                        break label118;
                     }

                     int var9 = var8.indexOf(58);
                     label75:
                     if (var3 == 0) {
                        label106:
                        if (var9 >= 0) {
                           var15 = var8;
                           int var10001 = 0;
                           if (var3 == 0) {
                              if (!var8.substring(0, var9).equals(a(18854, 6133))) {
                                 break label106;
                              }

                              var15 = var8;
                              var10001 = var9 + 1;
                           }

                           String[] var10 = var15.substring(var10001).split(",");
                           int var11 = var10.length;
                           int var12 = 0;

                           while (var12 < var11) {
                              String var13 = var10[var12];
                              if (var3 != 0) {
                                 break label75;
                              }

                              label96: {
                                 label123: {
                                    var15 = var13;
                                    if (var3 == 0) {
                                       if (!var13.startsWith(a(18849, 16247))) {
                                          break label123;
                                       }

                                       var15 = u(var13.substring(5));
                                    }

                                    String var14 = var15;
                                    if (var3 != 0) {
                                       break label96;
                                    }

                                    if (var14 != null && var3 == 0 && !var14.isEmpty()) {
                                       var4.add(var14);
                                    }
                                 }

                                 var12++;
                              }

                              if (var3 != 0) {
                                 break;
                              }
                           }
                        }

                        var7++;
                     }

                     if (var3 != 0) {
                        break;
                     }
                  }
               }

               var15 = var1;
            }

            if (var3 != 0) {
               break label115;
            }

            if (var15 != null) {
               var15 = var1;
               if (var3 != 0) {
                  break label115;
               }

               if (var1.startsWith("/")) {
                  var4.add(var1.replaceAll(a(18869, 19761), "") + "/bus");
               }
            }
         }

         var15 = var2;
      }

      if (var3 == 0) {
         if (var15 == null) {
            return List.copyOf(var4);
         }

         var15 = var2;
      }

      if (var3 == 0 && var15.matches(a(18856, -32641))) {
         var4.add("/run/user/" + var2 + "/bus");
      }

      return List.copyOf(var4);
   }

   private static String u(String var0) {
      String var7 = null;
      int var10000 = m0.u;
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      int var1 = var10000;
      int var3 = 0;

      while (true) {
         if (var3 < var0.length()) {
            var7 = var0;
            if (var1 != 0) {
               break;
            }

            label57: {
               label58: {
                  char var4 = var0.charAt(var3);
                  var10000 = var4;
                  if (var1 == 0) {
                     if (var4 != '%') {
                        var2.write(var4);
                        if (var1 == 0) {
                           break label57;
                        }
                     }

                     var10000 = var3;
                     if (var1 != 0) {
                        break label58;
                     }

                     var10000 = var3 + 2;
                  }

                  if (var10000 >= var0.length()) {
                     return null;
                  }

                  var10000 = Character.digit(var0.charAt(var3 + 1), 16);
               }

               int var5 = var10000;
               int var6 = Character.digit(var0.charAt(var3 + 2), 16);
               var10000 = var5;
               if (var1 == 0) {
                  if (var5 < 0) {
                     return null;
                  }

                  var10000 = var6;
               }

               if (var10000 < 0) {
                  return null;
               }

               var2.write(var5 << 4 | var6);
               var3 += 2;
            }

            var3++;
            if (var1 == 0) {
               continue;
            }
         }

         var7 = var2.toString(StandardCharsets.UTF_8);
         break;
      }

      return var7;
   }

   private static String M() throws IOException {
      try {
         return String.valueOf(Files.getAttribute(Path.of(a(18868, 309)), a(18853, 31597)));
      } catch (UnsupportedOperationException | IllegalArgumentException var1) {
         throw new IOException(a(18875, 28350), var1);
      }
   }

   private void x(String var1, long var2) throws IOException, InterruptedException {
      int var10000 = m0.u;
      StringBuilder var5 = new StringBuilder();
      int var4 = var10000;
      byte[] var6 = var1.getBytes(StandardCharsets.US_ASCII);
      int var7 = var6.length;
      int var8 = 0;

      while (true) {
         if (var8 < var7) {
            byte var9 = var6[var8];
            var5.append(String.format(Locale.ROOT, a(18865, -15717), var9));
            if (var4 != 0) {
               break;
            }

            var8++;
            if (var4 == 0) {
               continue;
            }
         }

         this.X(ByteBuffer.wrap(("\u0000AUTH EXTERNAL " + var5 + "\r\n").getBytes(StandardCharsets.US_ASCII)), var2);
         if (var4 != 0) {
            return;
         }
         break;
      }

      if (!this.M(var2).startsWith(a(18852, -14174))) {
         throw new IOException(a(18859, 17127));
      }

      this.X(ByteBuffer.wrap(a(18850, 1724).getBytes(StandardCharsets.US_ASCII)), var2);
   }

   private String M(long var1) throws IOException, InterruptedException {
      int var10000 = m0.u;
      StringBuilder var4 = new StringBuilder();
      ByteBuffer var5 = ByteBuffer.allocate(1);
      int var3 = var10000;

      while (var4.length() < 512) {
         this.F(var5.clear(), var1);
         char var6 = (char)(var5.get(0) & 0xFF);
         if (var3 == 0) {
            if (var6 == '\n') {
               return var4.toString().strip();
            }

            var4.append(var6);
         }

         if (var3 != 0) {
            break;
         }
      }

      throw new IOException(a(18872, -15929));
   }

   public List<Object> h(String var1, String var2, String var3, String var4, long var5, String... var7) throws IOException, InterruptedException {
      bu.a var10000 = null;
      bu.a var12 = null;
      int var8;
      int var14;
      label60: {
         var8 = m0.u;
         bu var10001 = this;
         if (var8 == 0) {
            if (this.R == Integer.MAX_VALUE) {
               var14 = 1;
               break label60;
            }

            var10001 = this;
         }

         var14 = var10001.R + 1;
      }

      this.R = var14;
      int var9 = this.R;
      this.X(y(var9, var1, var2, var3, var4, var7), var5);

      List var13;
      while (true) {
         bu.a var10;
         while (true) {
            if (System.nanoTime() - var5 >= 0L) {
               throw new IOException(a(18862, -18595));
            }

            var10 = new bu.a(this.Z(var5));
            var10000 = var10;
            if (var8 != 0) {
               break;
            }

            if (var10.g == var9) {
               var10000 = var10;
               break;
            }
         }

         label65: {
            int var11 = var10000.M;
            if (var8 == 0) {
               label47: {
                  if (var10000.M != 2) {
                     var12 = var10;
                     if (var8 != 0) {
                        break label47;
                     }

                     if (var10.M != 3) {
                        continue;
                     }
                  }

                  var12 = var10;
               }

               if (var8 != 0) {
                  break label65;
               }

               var11 = var12.M;
            }

            if (var11 == 3) {
               var13 = null;
               break;
            }

            var12 = var10;
         }

         var13 = var12.l();
         break;
      }

      return var13;
   }

   static ByteBuffer y(int var0, String var1, String var2, String var3, String var4, String... var5) {
      int var10000 = m0.u;
      ByteBuffer var7 = ByteBuffer.allocate(4096).order(ByteOrder.LITTLE_ENDIAN);
      var7.put((byte)108).put((byte)1).put((byte)0).put((byte)1).putInt(0).putInt(var0).putInt(0);
      int var6 = var10000;
      v(var7, 1, "o", var2);
      ByteBuffer var13 = var7;
      if (var6 == 0) {
         v(var7, 6, "s", var1);
         v(var7, 2, "s", var3);
         v(var7, 3, "s", var4);
         if (var5.length > 0) {
            v(var7, 8, "g", "s".repeat(var5.length));
         }

         var7.putInt(12, var7.position() - 16);
         a(var7, 8);
         var13 = var7;
      }

      int var8 = var13.position();
      String[] var9 = var5;
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         if (var11 < var10) {
            String var12 = var9[var11];
            if (var6 != 0) {
               break;
            }

            I(var7, var12);
            var11++;
            if (var6 == 0) {
               continue;
            }

            Module.Z = !Module.Z;
         }

         var7.putInt(4, var7.position() - var8);
         break;
      }

      return var7.flip();
   }

   private static void v(ByteBuffer var0, int var1, String var2, String var3) {
      int var4 = m0.u;
      ByteBuffer var10000 = var0;
      if (var4 == 0) {
         a(var0, 8);
         var0.put((byte)var1);
         S(var0, var2);
         if (var2.equals("g")) {
            S(var0, var3);
            if (var4 == 0) {
               return;
            }
         }

         var10000 = var0;
      }

      I(var10000, var3);
   }

   private static void a(ByteBuffer var0, int var1) {
      int var2 = m0.u;

      while (var0.position() % var1 != 0) {
         var0.put((byte)0);
         if (var2 != 0) {
            break;
         }
      }
   }

   private static void I(ByteBuffer var0, String var1) {
      byte[] var2 = var1.getBytes(StandardCharsets.UTF_8);
      a(var0, 4);
      var0.putInt(var2.length).put(var2).put((byte)0);
   }

   private static void S(ByteBuffer var0, String var1) {
      byte[] var2 = var1.getBytes(StandardCharsets.US_ASCII);
      var0.put((byte)var2.length).put(var2).put((byte)0);
   }

   private ByteBuffer Z(long var1) throws IOException, InterruptedException {
      int var3;
      ByteBuffer var4;
      byte var5;
      label40: {
         var4 = ByteBuffer.allocate(16);
         this.F(var4, var1);
         int var10000 = m0.u;
         var5 = var4.get(0);
         var3 = var10000;
         byte var13 = var5;
         if (var3 == 0) {
            if (var5 == 108) {
               break label40;
            }

            var13 = var5;
         }

         if (var13 != 66) {
            throw new IOException(a(18864, -3069));
         }
      }

      long var15;
      label43: {
         var4.order(var5 == 108 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
         long var6 = var4.getInt(12) & 4294967295L;
         long var8 = var4.getInt(4) & 4294967295L;
         long var10 = (16L + var6 + 7L & -8L) + var8;
         byte var14 = var4.get(3);
         if (var3 == 0) {
            if (var14 != 1) {
               throw new IOException(a(18871, 28696));
            }

            var15 = var10;
            if (var3 != 0) {
               break label43;
            }

            long var16;
            var14 = (byte)((var16 = var10 - 1048576L) == 0L ? 0 : (var16 < 0L ? -1 : 1));
         }

         if (var14 > 0) {
            throw new IOException(a(18871, 28696));
         }

         var15 = var10;
      }

      ByteBuffer var12 = ByteBuffer.allocate((int)var15).order(var4.order());
      var12.put(var4.flip());
      this.F(var12, var1);
      return var12.flip();
   }

   private void F(ByteBuffer var1, long var2) throws IOException, InterruptedException {
      int var4 = m0.u;

      while (var1.hasRemaining()) {
         int var5 = this.m.read(var1);
         int var10000 = var5;
         if (var4 == 0) {
            if (var5 < 0) {
               throw new EOFException(a(18860, 32514));
            }

            var10000 = var5;
         }

         if (var10000 == 0) {
            this.N(1, var2);
         }

         if (var4 != 0) {
            break;
         }
      }
   }

   private void X(ByteBuffer var1, long var2) throws IOException, InterruptedException {
      int var4 = m0.u;

      while (var1.hasRemaining()) {
         bu var10000 = this;
         if (var4 == 0) {
            if (this.m.write(var1) != 0) {
               continue;
            }

            var10000 = this;
         }

         var10000.N(4, var2);
         if (var4 != 0) {
            break;
         }
      }
   }

   private void N(int var1, long var2) throws IOException, InterruptedException {
      int var4 = m0.u;
      if (this.F) {
         throw new IOException(a(18873, 17816));
      }

      long var5 = var2 - System.nanoTime();
      if (var5 <= 0L) {
         throw new IOException(a(18863, 6375));
      }

      try {
         SelectionKey var7 = this.m.keyFor(this.q);
         if (var4 == 0) {
            if (var7 == null) {
               throw new IOException(a(18848, 28764));
            }

            var7.interestOps(var1);
            this.q.select(Math.max(1L, TimeUnit.NANOSECONDS.toMillis(var5)));
            this.q.selectedKeys().clear();
         }
      } catch (ClosedSelectorException | CancelledKeyException var8) {
         throw new IOException(a(18848, 28764), var8);
      }

      boolean var10000 = Thread.interrupted();
      if (var4 == 0) {
         if (var10000) {
            throw new InterruptedException(a(18870, 1028));
         }

         var10000 = this.F;
      }

      if (var10000) {
         throw new IOException(a(18848, 28764));
      }
   }

   @Override
   public void close() {
      this.F = true;

      try {
         this.m.close();
      } catch (IOException var3) {
      }

      try {
         this.q.close();
      } catch (IOException var2) {
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   static final class a {
      private final ByteBuffer K;
      private final int a;
      private int h;
      private int b;
      final int M;
      long g;
      private String A;
      private static  String[] c;
      private static  String[] d;

      a(ByteBuffer var1) throws IOException {
      int var17 = 0;
      int var18 = 0;
      long var16 = 0;

         int var10000 = m0.u;
         this.A = "";
         int var2 = var10000;
         var10000 = (int)this;
         if (var2 == 0) {
            this.K = var1;
            if (var1.limit() < 16) {
               throw Z();
            }

            this.M = var1.get(1);
            this.a = (int)(16L + (var1.getInt(12) & 4294967295L) + 7L & -8L);
            this.h = 12;
            var10000 = (int)this.b("a(yv)", new int[1], 0);
         }

         Iterator var4 = var10000;
         Object var15 = var4;
         if (var2 == 0) {
            if (!(var4 instanceof List)) {
               throw Z();
            }

            var15 = var4;
         }

         List var3 = (List)var15;
         if (var2 == 0) {
            var4 = var3.iterator();

            while (true) {
               if (var4.hasNext()) {
                  Object var5 = var4.next();
                  List var6 = (List)var5;
                  long var7 = (Long)var6.get(0);
                  if (var2 != 0) {
                     break;
                  }

                  label81: {
                     label101: {
                        label79: {
                           long var10001;
                           label102: {
                              label103: {
                                 var16 = var7;
                                 if (var2 == 0) {
                                    if (var7 == 5L) {
                                       Object var10 = var6.get(1);
                                       var17 = (var10 instanceof Long ? 1 : 0);
                                       if (var2 != 0) {
                                          break label103;
                                       }

                                       if (var17 != 0) {
                                          Long var9 = (Long)var10;
                                          this.g = var9;
                                       }
                                    }

                                    var16 = var7;
                                 }

                                 var10001 = 8L;
                                 if (var2 != 0) {
                                    break label102;
                                 }

                                 long var20;
                                 var17 = (var20 = var16 - 8L) == 0L ? 0 : (var20 < 0L ? -1 : 1);
                              }

                              if ((var17 == 0)) {
                                 Object var13 = var6.get(1);
                                 var18 = (var13 instanceof String ? 1 : 0);
                                 if (var2 != 0) {
                                    break label79;
                                 }

                                 if (var18 != 0) {
                                    String var12 = (String)var13;
                                    this.A = var12;
                                 }
                              }

                              var16 = var7;
                              if (var2 != 0) {
                                 break label101;
                              }

                              var10001 = 9L;
                           }

                           long var21;
                           var18 = (var21 = var16 - var10001) == 0L ? 0 : (var21 < 0L ? -1 : 1);
                        }

                        if (var18 != 0) {
                           break label81;
                        }

                        var16 = 0L;
                     }

                     if (!Long.valueOf(var16).equals(var6.get(1))) {
                        throw new IOException("Unexpected D-Bus file descriptors");
                     }
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }

               int var19 = this.h;
               if (var2 == 0) {
                  if (this.h > this.a) {
                     break;
                  }

                  var19 = this.a;
               }

               if (var19 <= var1.limit()) {
                  return;
               }
               break;
            }

            throw Z();
         } else {
            throw Z();
         }
      }

      List<Object> l() throws IOException {
         this.h = this.a;
         int var10000 = m0.u;
         ArrayList var2 = new ArrayList();
         int var1 = var10000;
         int[] var3 = new int[]{0};

         while (true) {
            if (var3[0] < this.A.length()) {
               var10000 = (com.larpclient.DecompiledValues.integer(var2.add(this.b(this.A, var3, 0))));
               if (var1 != 0) {
                  break;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var10000 = this.h;
            break;
         }

         if (var10000 != this.K.limit()) {
            throw Z();
         } else {
            return var2;
         }
      }

      private Object b(String var1, int[] var2, int var3) throws IOException {
         int var4 = m0.u;
         int var10000 = var3;
         if (var4 == 0) {
            if (var3 > 32) {
               throw Z();
            }

            var10000 = var2[0];
         }

         if (var4 == 0) {
            if (var10000 >= var1.length()) {
               throw Z();
            }

            var10000 = ++this.b;
         }

         if (var4 == 0) {
            if (var10000 > 65536) {
               throw Z();
            }

            var10000 = var1.charAt((int)(var2[0]++));
         }

         int var5 = var10000;
         var10000 = var5;
         if (var4 == 0) {
            switch (var5) {
               case 40:
                  this.F(8, 0);
                  ArrayList var16 = new ArrayList();

                  while (true) {
                     if (var2[0] < var1.length()) {
                        var10000 = var1.charAt(var2[0]);
                        if (var4 != 0 || var4 != 0) {
                           break;
                        }

                        if (var10000 != 41) {
                           var16.add(this.b(var1, var2, var3 + 1));
                           if (var4 == 0) {
                              continue;
                           }
                        }
                     }

                     var10000 = var2[0]++;
                     break;
                  }

                  if (var4 == 0) {
                     if (var10000 >= var1.length()) {
                        throw Z();
                     }

                     if (var4 != 0) {
                        return var16;
                     }

                     var10000 = (com.larpclient.DecompiledValues.integer(var16.isEmpty()));
                  }

                  if (var10000 != 0) {
                     throw Z();
                  }

                  return var16;
               case 97:
                  long var15 = this.K.getInt(this.F(4, 4)) & 4294967295L;
                  int var17 = Y(var1, var2[0], var3 + 1);
                  String var9 = var1.substring(var2[0], var17);
                  var2[0] = var17;
                  var10000 = this.F(P(var9.charAt(0)), 0);
                  if (var4 == 0) {
                     if (var15 > this.K.limit() - this.h) {
                        throw Z();
                     }

                     var10000 = this.h + (int)var15;
                  }

                  int var10 = var10000;
                  if (var9.charAt(0) == '{') {
                     LinkedHashMap var18 = new LinkedHashMap();

                     while (true) {
                        if (this.h < var10) {
                           this.F(8, 0);
                           int[] var12 = new int[]{1};
                           if (var4 != 0) {
                              break;
                           }

                           Object var13 = this.b(var9, var12, var3 + 1);
                           var18.put(var13, this.b(var9, var12, var3 + 1));
                           if (var12[0] != var9.length() - 1) {
                              throw Z();
                           }

                           if (var4 == 0) {
                              continue;
                           }
                        }

                        if (this.h != var10) {
                           throw Z();
                        }
                        break;
                     }

                     return var18;
                  }

                  ArrayList var11 = new ArrayList();

                  while (true) {
                     if (this.h < var10) {
                        var10000 = (com.larpclient.DecompiledValues.integer(var11.add(this.b(var9, new int[1], var3 + 1))));
                        if (var4 != 0) {
                           break;
                        }

                        if (var4 == 0) {
                           continue;
                        }
                     }

                     var10000 = this.h;
                     break;
                  }

                  if (var10000 != var10) {
                     throw Z();
                  }

                  return var11;
               case 98:
                  int var14 = this.K.getInt(this.F(4, 4));
                  var10000 = var14;
                  label101:
                  if (var4 == 0) {
                     if (var14 != 0) {
                        var10000 = var14;
                        if (var4 != 0) {
                           break label101;
                        }

                        if (var14 != 1) {
                           throw Z();
                        }
                     }

                     var10000 = var14;
                  }

                  if (var4 == 0) {
                     var10000 = var10000 == 1 ? 1 : 0;
                  }

                  return com.larpclient.DecompiledValues.bool(Boolean.valueOf((var10000 != 0)));
               case 100:
                  return this.K.getDouble(this.F(8, 8));
               case 103:
                  return this.B(this.K.get(this.F(1, 1)) & 0xFF);
               case 104:
               case 117:
                  return this.K.getInt(this.F(4, 4)) & 4294967295L;
               case 105:
                  return (long)this.K.getInt(this.F(4, 4));
               case 110:
                  return (long)this.K.getShort(this.F(2, 2));
               case 111:
               case 115:
                  return this.B(this.K.getInt(this.F(4, 4)) & 4294967295L);
               case 113:
                  return (long)(this.K.getShort(this.F(2, 2)) & 65535);
               case 116:
               case 120:
                  return this.K.getLong(this.F(8, 8));
               case 118:
                  String var6 = this.B(this.K.get(this.F(1, 1)) & 0xFF);
                  int[] var7 = new int[]{0};
                  Object var8 = this.b(var6, var7, var3 + 1);
                  Object var20 = var7;
                  if (var4 == 0) {
                     if (var7[0] != var6.length()) {
                        throw Z();
                     }

                     var20 = var8;
                  }

                  return var20;
               case 121:
                  var10000 = this.K.get(this.F(1, 1)) & 255;
                  break;
               default:
                  throw Z();
            }
         }

         return (long)var10000;
      }

      private String B(long var1) throws IOException {
         int var3 = m0.u;
         long var7;
         int var10000 = (var7 = var1 - this.K.limit()) == 0L ? 0 : (var7 < 0L ? -1 : 1);
         if (var3 == 0) {
            if (var10000 > 0) {
               throw Z();
            }

            var10000 = this.F(1, (int)var1 + 1);
         }

         int var4 = var10000;
         var10000 = this.K.get(var4 + (int)var1);
         if (var3 == 0) {
            if (var10000 != 0) {
               throw Z();
            }

            var10000 = (int)var1;
         }

         byte[] var5 = new byte[var10000];
         this.K.get(var4, var5);
         return new String(var5, StandardCharsets.UTF_8);
      }

      private int F(int var1, int var2) throws IOException {
         int var4 = this.h + var1 - 1 & -var1;
         int var3 = m0.u;
         int var10000 = var4;
         bu.a var10001 = this;
         if (var3 == 0) {
            if (var4 < this.h) {
               throw Z();
            }

            var10000 = var4;
            if (var3 != 0) {
               return var4;
            }

            var10001 = this;
         }

         if (var10000 > var10001.K.limit() - var2) {
            throw Z();
         }

         this.h = var4 + var2;
         return var4;
      }

      private static int Y(String var0, int var1, int var2) throws IOException {
         int var3 = m0.u;
         int var10000 = var2;
         if (var3 == 0) {
            if (var2 > 32) {
               throw Z();
            }

            var10000 = var1;
         }

         if (var3 == 0) {
            if (var10000 >= var0.length()) {
               throw Z();
            }

            var10000 = var0.charAt(var1);
         }

         int var4 = var10000;
         var10000 = var4;
         if (var3 == 0) {
            if (var4 == 97) {
               return Y(var0, var1 + 1, var2 + 1);
            }

            var10000 = var4;
         }

         label110: {
            if (var3 == 0) {
               if (var10000 != 40) {
                  var10000 = var4;
                  if (var3 != 0) {
                     break label110;
                  }

                  if (var4 != 123) {
                     var10000 = "ybnqiuxtdsogvh".indexOf(var4);
                     break label110;
                  }
               }

               var10000 = var4;
            }

            if (var3 == 0) {
               var10000 = var10000 == 40 ? 41 : 125;
            }

            int var5 = var10000;
            int var6 = var1 + 1;

            while (true) {
               if (var6 < var0.length()) {
                  var10000 = var0.charAt(var6);
                  if (var3 != 0 || var3 != 0) {
                     break;
                  }

                  if (var10000 != var5) {
                     var6 = Y(var0, var6, var2 + 1);
                     if (var3 == 0) {
                        continue;
                     }
                  }
               }

               var10000 = var6;
               break;
            }

            if (var3 == 0) {
               if (var10000 >= var0.length()) {
                  throw Z();
               }

               var10000 = var6;
            }

            if (var3 == 0) {
               if (var10000 == var1 + 1) {
                  throw Z();
               }

               var10000 = var6 + 1;
            }

            return var10000;
         }

         if (var3 == 0) {
            if (var10000 < 0) {
               throw Z();
            }

            var10000 = var1 + 1;
         }

         return var10000;
      }

      private static int P(char var0) {
         int var1 = m0.u;
         char var10000 = var0;
         if (var1 == 0) {
            switch (var0) {
               case '(':
               case 'd':
               case 't':
               case 'x':
               case '{':
                  var10000 = '\b';
                  break;
               case 'g':
               case 'v':
               case 'y':
                  var10000 = 1;
                  break;
               case 'n':
               case 'q':
                  var10000 = 2;
                  break;
               default:
                  var10000 = 4;
            }
         }

         return var10000;
      }

      private static IOException Z() {
         return new IOException("Invalid D-Bus message");
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
