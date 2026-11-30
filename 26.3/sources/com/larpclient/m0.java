package com.larpclient;

import java.io.IOException;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public final class m0 implements AutoCloseable {
   private final mt I;
   private final a4 k;
   private final sl q;
   private final ScheduledExecutorService b;
   private final LinkedHashMap<String, m0.r> p = new LinkedHashMap<>(16, 0.75F, true);
   private volatile m0.t j = new m0.t(null, null, "Looking for Spotify desktop\u2026");
   private volatile boolean g;
   private volatile CompletableFuture<mx> D;
   private String V;
   private long H;
   private static m0 w;
   private static  Set<Object> S;
   public static int u;
   private static  String[] a;
   private static  String[] c;

   public m0() {
      this(new mt());
   }

   private m0(mt var1) {
      this(var1, a4.a(var1), new sl(), 750L);
   }

   m0(a4 var1, sl var2, long var3) {
      this(mt.W(), var1, var2, var3);
   }

   private m0(mt var1, a4 var2, sl var3, long var4) {
      this.I = var1;
      this.k = var2;
      this.q = var3;
      this.b = Executors.newSingleThreadScheduledExecutor(var0 -> {
         Thread var1x = new Thread(var0, "Larp Spotify lyrics");
         var1x.setDaemon(true);
         return var1x;
      });
      this.b.scheduleWithFixedDelay(this::B, 0L, var4, TimeUnit.MILLISECONDS);
   }

   public m0.t R() {
      return this.j;
   }

   public static synchronized m0 Y(Object var0) {
      return D(var0, mt.x.R);
   }

   public static synchronized m0 D(Object var0, mt.x var1) {
      int var2 = u;
      m0 var10000 = w;
      if (var2 == 0) {
         if (w == null) {
            w = new m0();
         }

         S.add(var0);
         w.I.s(var0, var1);
         var10000 = w;
      }

      return var10000;
   }

   public void B(Object param1, mt.x param2) {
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
      // 00: getstatic com/larpclient/m0.u I
      // 03: istore 3
      // 04: ldc com/larpclient/m0
      // 06: dup
      // 07: astore 4
      // 09: iload 3
      // 0a: ifne 25
      // 0d: monitorenter
      // 0e: getstatic com/larpclient/m0.S Ljava/util/Set;
      // 11: aload 1
      // 12: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 17: ifeq 23
      // 1a: aload 0
      // 1b: getfield com/larpclient/m0.I Lcom/larpclient/mt;
      // 1e: aload 1
      // 1f: aload 2
      // 20: invokevirtual com/larpclient/mt.s (Ljava/lang/Object;Lcom/larpclient/mt$x;)V
      // 23: aload 4
      // 25: monitorexit
      // 26: goto 31
      // 29: astore 5
      // 2b: aload 4
      // 2d: monitorexit
      // 2e: aload 5
      // 30: athrow
      // 31: sipush -18858
      // 34: sipush 19824
      // 37: invokestatic com/larpclient/m0.a (II)Ljava/lang/String;
      // 3a: sipush -18860
      // 3d: sipush -15878
      // 40: invokestatic com/larpclient/m0.a (II)Ljava/lang/String;
      // 43: bipush 2
      // 44: anewarray 4
      // 47: dup
      // 48: bipush 0
      // 49: aload 2
      // 4a: getfield com/larpclient/mt$x.P Ljava/lang/String;
      // 4d: aastore
      // 4e: dup
      // 4f: bipush 1
      // 50: aload 0
      // 51: getfield com/larpclient/m0.I Lcom/larpclient/mt;
      // 54: invokevirtual com/larpclient/mt.Z ()Ljava/lang/String;
      // 57: aastore
      // 58: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 5b: return
      // try (8 -> 19): 20 null
      // try (20 -> 23): 20 null
   }

   public static synchronized void k(Object var0) {
      int var1 = u;
      if (S.remove(var0)) {
         label30: {
            m0 var10000 = w;
            if (var1 == 0) {
               if (w == null) {
                  break label30;
               }

               var10000 = w;
            }

            var10000.I.v(var0);
         }

         if (S.isEmpty()) {
            m0 var2 = w;
            if (var1 == 0) {
               if (w == null) {
                  return;
               }

               var2 = w;
            }

            var2.close();
            w = null;
         }
      }
   }

   private void B() {
      java.lang.String var22 = null;
      com.larpclient.mx var25 = null;
      m0.r var24 = null;
      int var1 = u;
      if (!this.g) {
         try {
            long var2;
            m0 var18;
            var2 = System.nanoTime();
            var18 = this;
            label127:
            if (var1 == 0) {
               if (this.D != null) {
                  var18 = this;
                  if (var1 != 0) {
                     break label127;
                  }

                  if (this.D.isDone()) {
                     mx var4 = this.D.join();
                     long var5 = Math.min(var4.retryAfterSeconds(), 31536000L);
                     long var7 = TimeUnit.SECONDS.toNanos(var5);
                     long var19 = var5;
                     if (var1 == 0) {
                        var19 = var5 > 0L ? ThreadLocalRandom.current().nextLong(var7 / 4L + 1L) : 0L;
                     }

                     long var9 = var19;
                     long var20 = var5;
                     if (var1 == 0) {
                        var20 = var5 > 0L ? var2 + var7 + var9 : Long.MAX_VALUE;
                     }

                     label140: {
                        long var11;
                        label139: {
                           String var10001;
                           label158: {
                              var11 = var20;
                              this.p.put(this.V, new m0.r(var4, var11));
                              int var21 = this.p.size();
                              if (var1 == 0) {
                                 if (var21 > 16) {
                                    this.p.remove(this.p.keySet().iterator().next());
                                 }

                                 var22 = var4.status();
                                 var10001 = "Lyrics lookup rate limited";
                                 if (var1 != 0) {
                                    break label158;
                                 }

                                 var21 = (var22.startsWith(var10001) ? 1 : 0);
                              }

                              if (var21 != 0) {
                                 break label139;
                              }

                              var22 = var4.status();
                              var10001 = "Lyrics provider busy; retrying shortly";
                           }

                           if (!var22.startsWith(var10001)) {
                              break label140;
                           }
                        }

                        this.H = var11;
                     }

                     this.D = null;
                  }
               }

               var18 = this;
            }

            my var15 = var18.k.read();
            if (this.g) {
               return;
            }

            my var23 = var15;
            if (var1 == 0) {
               if (var15 == null) {
                  this.C(new m0.t(null, null, "Play a song in " + this.I.Z()));
                  return;
               }

               var23 = var15;
            }

            m0.r var6;
            String var16;
            var16 = var23.key();
            var6 = this.p.get(var16);
            var24 = var6;
            label119:
            if (var1 == 0) {
               if (var6 != null) {
                  var24 = var6;
                  if (var1 != 0) {
                     break label119;
                  }

                  if (var6.expires != Long.MAX_VALUE && var2 >= var6.expires) {
                     this.p.remove(var16);
                     var6 = null;
                  }
               }

               var24 = var6;
            }

            if (var1 == 0) {
               if (var24 == null && this.D == null && var2 >= this.H) {
                  this.V = var16;
                  this.D = this.q.W(var15);
                  this.H = var2 + TimeUnit.SECONDS.toNanos(1L);
               }

               var24 = var6;
            }

            label111: {
               if (var1 == 0) {
                  if (var24 == null) {
                     var25 = null;
                     break label111;
                  }

                  var24 = var6;
               }

               var25 = var24.value;
            }

            mx var17 = var25;
            String var8 = var6 == null ? "Looking up lyrics\u2026" : var17.status();
            if (var1 == 0) {
               if (!var15.playing()) {
                  var8 = "Paused: " + var8;
               }

               this.C(new m0.t(var15, var17, var8));
            }
         } catch (InterruptedException var13) {
            Thread.currentThread().interrupt();
         } catch (Exception var14) {
            m0 var10000 = this;
            if (var1 == 0) {
               if (this.g) {
                  return;
               }

               var10000 = this;
            }

            var10000.C(new m0.t(null, null, var14 instanceof IOException ? var14.getMessage() : "Spotify lyrics unavailable"));
         }
      }
   }

   private void C(m0.t var1) {
      int var2 = u;
      m0 var10000 = this;
      if (var2 == 0) {
         if (this.g) {
            return;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (!var10000.j.status.equals(var1.status)) {
            gw.C("WorldLyrics", "{}", var1.status);
         }

         var10000 = this;
      }

      var10000.j = var1;
   }

   @Override
   public void close() {
      int var10000 = u;
      this.g = true;
      int var1 = var10000;
      this.b.shutdownNow();
      CompletableFuture var2 = this.D;
      if (var1 == 0) {
         if (var2 != null) {
            var2.cancel(true);
         }

         this.k.close();
         this.q.close();
         this.j = new m0.t(null, null, "Spotify lyrics stopped");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record r(mx value, long expires) {
   }

   public record t(my playback, mx lyrics, String status) {
   }
}
