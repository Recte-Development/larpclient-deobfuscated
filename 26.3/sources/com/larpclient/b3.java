package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.module.Module;
import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public final class b3 implements AutoCloseable {
   public static final String s = "1491537245591572480";
   static final String D = "Larp Client";
   static final String y = "https://larpclient.com";
   static final String V = "https://larpclient.com/larp-logo.png";
   static final String F = "In the menus";
   static final String o = "Singleplayer";
   static final String q = "Realms";
   static final String j = "LAN world";
   static final String b = "Multiplayer";
   private static final int l = 64;
   private static  long h;
   private final Object i;
   private final List<String> u;
   private final b3.h L;
   private final Consumer<String> f;
   private final long z;
   private final long H;
   private final long J;
   private final ScheduledExecutorService p;
   private volatile boolean m;
   private volatile boolean T;
   private volatile long E;
   private volatile String g;
   private volatile b3.q G;
   private Thread v;
   private int O;
   private ServerData A;
   private String K;
   public static int I;
   private static  String[] a;
   private static  String[] c;

   public b3(boolean var1) {
      this(b7.Y(System.getProperty("os.name", ""), System.getenv()), b7::T, var0 -> gw.C("Discord", var0), 15000L, 5000L);
      this.A(var1);
   }

   b3(List<String> var1, b3.h var2, Consumer<String> var3, long var4, long var6) {
      int var10000 = I;
      this.i = new Object();
      this.J = System.currentTimeMillis() / 1000L;
      this.p = Executors.newSingleThreadScheduledExecutor(var0 -> Thread.ofPlatform().daemon().name("Larp-Discord-Guard").unstarted(var0));
      this.g = "In the menus";
      this.O = -1;
      this.u = List.copyOf(var1);
      this.L = var2;
      int var8 = var10000;
      this.f = var3;
      this.z = var4;
      this.H = TimeUnit.MILLISECONDS.toNanos(var6);
      if (Module.Z) {
         I = ++var8;
      }
   }

   public void m(String var1) {
      int var2 = I;
      String var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var10000.isEmpty()) {
         this.g = var1;
      }
   }

   public void F(Minecraft var1) {
      int var2;
      ServerData var3;
      int var4;
      byte var5;
      String var9;
      label84: {
         int var10000 = I;
         var3 = var1.getCurrentServer();
         var2 = var10000;
         var4 = var1.level != null ? 1 : 0;
         var5 = (byte)(com.larpclient.DecompiledValues.byteValue(var1.hasSingleplayerServer()));
         ServerData var8 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               var9 = null;
               break label84;
            }

            var8 = var3;
         }

         var9 = var8.ip;
      }

      String var6 = var9;
      int var10 = var4;
      if (var2 == 0) {
         var10 = var4 != 0 ? 1 : 0;
      }

      byte var10001 = var5;
      if (var2 == 0) {
         var10001 = (byte)(var5 != 0 ? 2 : 0);
      }

      int var7 = var10 | var10001;
      if (var2 == 0) {
         if (var7 == this.O && var3 == this.A && Objects.equals(var6, this.K)) {
            return;
         }

         this.O = var7;
         this.A = var3;
         this.K = var6;
      }

      boolean var11;
      label74: {
         label88: {
            ServerData var10003 = var3;
            if (var2 == 0) {
               if (var3 == null) {
                  break label88;
               }

               var10003 = var3;
            }

            var11 = var10003.isRealm();
            if (var2 != 0) {
               break label74;
            }

            if (var11) {
               var11 = true;
               break label74;
            }
         }

         var11 = false;
      }

      boolean var12;
      label63: {
         label89: {
            ServerData var10004 = var3;
            if (var2 == 0) {
               if (var3 == null) {
                  break label89;
               }

               var10004 = var3;
            }

            var12 = var10004.isLan();
            if (var2 != 0) {
               break label63;
            }

            if (var12) {
               var12 = true;
               break label63;
            }
         }

         var12 = false;
      }

      this.m(E((var4 != 0), (var5 != 0), var11, var12, var6));
   }

   public static String E(boolean var0, boolean var1, boolean var2, boolean var3, String var4) {
      int var5 = I;
      boolean var10000 = var0;
      if (var5 == 0) {
         if (!var0) {
            return "In the menus";
         }

         var10000 = var1;
      }

      if (var5 == 0) {
         if (var10000) {
            return "Singleplayer";
         }

         var10000 = var2;
      }

      if (var5 == 0) {
         if (var10000) {
            return "Realms";
         }

         var10000 = var3;
      }

      return var10000 ? "LAN world" : F(var4);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static String F(String var0) {
      int var1 = I;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return "Multiplayer";
         }

         var10000 = var0.strip().toLowerCase(Locale.ROOT);
      }

      String var2 = var10000;
      var10000 = var2;
      if (var1 == 0) {
         label91:
         if (!var2.startsWith("[")) {
            var10000 = var2;
            byte var10001 = 58;
            if (var1 == 0) {
               if (var2.indexOf(58) != var2.lastIndexOf(58)) {
                  break label91;
               }

               var10000 = var2;
               var10001 = 58;
            }

            label100: {
               int var3 = var10000.indexOf(var10001);
               int var6 = var3;
               if (var1 == 0) {
                  if (var3 >= 0) {
                     var2 = var2.substring(0, var3);
                  }

                  var6 = (com.larpclient.DecompiledValues.integer(var2.endsWith(".")));
               }

               while (var6 != 0) {
                  var10000 = var2.substring(0, var2.length() - 1);
                  if (var1 != 0) {
                     break label100;
                  }

                  var2 = var10000;
                  if (var1 != 0) {
                     break;
                  }

                  var6 = (com.larpclient.DecompiledValues.integer(var2.endsWith(".")));
               }

               var10000 = var2;
            }

            if (var1 == 0) {
               if (!var10000.isEmpty()) {
                  if (var1 != 0) {
                     return var2;
                  }

                  if (var2.length() <= 64) {
                     if (var1 != 0) {
                        return var2;
                     }

                     if (var2.matches("[a-z0-9_-]+(\\.[a-z0-9_-]+)*")) {
                        if (var1 != 0) {
                           return var2;
                        }

                        label53:
                        if (!var2.matches("[0-9.]+")) {
                           var10000 = var2;
                           if (var1 == 0) {
                              if (var2.equals("localhost")) {
                                 break label53;
                              }

                              var10000 = var2;
                           }

                           return var10000;
                        }
                     }
                  }
               }

               var10000 = "Multiplayer";
            }

            return var10000;
         }

         var10000 = "Multiplayer";
      }

      return var10000;
   }

   public void A(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/b3.I I
      // 03: istore 2
      // 04: aload 0
      // 05: getfield com/larpclient/b3.i Ljava/lang/Object;
      // 08: dup
      // 09: astore 3
      // 0a: iload 2
      // 0b: ifne 23
      // 0e: monitorenter
      // 0f: aload 0
      // 10: getfield com/larpclient/b3.T Z
      // 13: ifne 22
      // 16: aload 0
      // 17: iload 2
      // 18: ifne 2b
      // 1b: getfield com/larpclient/b3.m Z
      // 1e: iload 1
      // 1f: if_icmpne 25
      // 22: aload 3
      // 23: monitorexit
      // 24: return
      // 25: aload 0
      // 26: iload 1
      // 27: putfield com/larpclient/b3.m Z
      // 2a: aload 0
      // 2b: dup
      // 2c: getfield com/larpclient/b3.E J
      // 2f: lconst_1
      // 30: ladd
      // 31: putfield com/larpclient/b3.E J
      // 34: iload 1
      // 35: ifeq 3e
      // 38: getstatic com/larpclient/y$i.d Lcom/larpclient/y$i;
      // 3b: goto 41
      // 3e: getstatic com/larpclient/y$i.N Lcom/larpclient/y$i;
      // 41: aconst_null
      // 42: invokestatic com/larpclient/y.publish (Lcom/larpclient/y$i;Lcom/larpclient/gz;)V
      // 45: aload 0
      // 46: iload 2
      // 47: ifne 98
      // 4a: getfield com/larpclient/b3.v Ljava/lang/Thread;
      // 4d: ifnonnull 90
      // 50: iload 1
      // 51: ifeq 90
      // 54: aload 0
      // 55: getfield com/larpclient/b3.p Ljava/util/concurrent/ScheduledExecutorService;
      // 58: aload 0
      // 59: invokedynamic run (Lcom/larpclient/b3;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/b3.c ()V, ()V ]
      // 5e: lconst_0
      // 5f: ldc2_w 100
      // 62: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 65: invokeinterface java/util/concurrent/ScheduledExecutorService.scheduleWithFixedDelay (Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture; 7
      // 6a: pop
      // 6b: aload 0
      // 6c: invokestatic java/lang/Thread.ofPlatform ()Ljava/lang/Thread$Builder$OfPlatform;
      // 6f: invokeinterface java/lang/Thread$Builder$OfPlatform.daemon ()Ljava/lang/Thread$Builder$OfPlatform; 1
      // 74: sipush -29890
      // 77: sipush 9762
      // 7a: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 7d: invokeinterface java/lang/Thread$Builder$OfPlatform.name (Ljava/lang/String;)Ljava/lang/Thread$Builder$OfPlatform; 2
      // 82: aload 0
      // 83: invokedynamic run (Lcom/larpclient/b3;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/larpclient/b3.J ()V, ()V ]
      // 88: invokeinterface java/lang/Thread$Builder$OfPlatform.start (Ljava/lang/Runnable;)Ljava/lang/Thread; 2
      // 8d: putfield com/larpclient/b3.v Ljava/lang/Thread;
      // 90: aload 0
      // 91: getfield com/larpclient/b3.i Ljava/lang/Object;
      // 94: invokevirtual java/lang/Object.notifyAll ()V
      // 97: aload 3
      // 98: monitorexit
      // 99: goto a3
      // 9c: astore 4
      // 9e: aload 3
      // 9f: monitorexit
      // a0: aload 4
      // a2: athrow
      // a3: return
      // try (9 -> 20): 70 null
      // try (21 -> 69): 70 null
      // try (70 -> 73): 70 null
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() {
      Object var2 = this.i;
      synchronized (this.i){} // $VF: monitorenter 
      int var1 = I;

      try {
         this.T = true;
         this.m = false;
         this.E++;
         com.larpclient.y.publish(y.i.N, null);
         this.i.notifyAll();
         Object var10000 = this;
         if (var1 == 0) {
            if (this.v == null) {
               this.p.shutdown();
            }

            var10000 = var2;
         }

         // $VF: monitorexit
      } finally {
         // $VF: monitorexit
      }
   }

   private boolean V(b3.q var1) {
      int var2 = I;
      b3 var10000 = this;
      if (var2 == 0) {
         if (this.T) {
            return false;
         }

         var10000 = this;
      }

      int var3 = (com.larpclient.DecompiledValues.integer(var10000.m));
      if (var2 == 0) {
         if (!var10000.m) {
            return false;
         }

         long var4;
         var3 = (var4 = var1.j - this.E) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      }

      return com.larpclient.DecompiledValues.bool((var2 != 0 ? (var3 != 0) : (var3 == 0)));
   }

   private void c() {
      b3.q var2 = this.G;
      int var1 = I;
      if (var2 != null) {
         label45: {
            byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.V(var2)));
            if (var1 == 0) {
               if (var10000 == 0) {
                  break label45;
               }

               long var7;
               var10000 = (byte)((var7 = System.nanoTime() - var2.O) == 0L ? 0 : (var7 < 0L ? -1 : 1));
            }

            if (var10000 <= 0) {
               String var3 = this.g;
               var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var2.o));
               if (var1 == 0) {
                  if (!var2.o) {
                     return;
                  }

                  var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var3.equals(var2.J)));
               }

               if (var1 == 0) {
                  if (var10000 != 0) {
                     return;
                  }

                  long var8;
                  var10000 = (byte)((var8 = System.nanoTime() - var2.d - this.H) == 0L ? 0 : (var8 < 0L ? -1 : 1));
               }

               if (var10000 >= 0) {
                  try {
                     this.d(var2, var3);
                     this.f.accept("Rich Presence updated: " + var3);
                  } catch (IOException | RuntimeException var5) {
                     var2.close();
                  }

                  return;
               }

               return;
            }
         }

         var2.close();
      }
   }

   private void d(b3.q var1, String var2) throws IOException {
      var1.J = var2;
      var1.d = System.nanoTime();
      E(var1, 1, O(this.J, UUID.randomUUID().toString(), var2));
   }

   private void J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/b3.I I
      // 003: bipush 0
      // 004: istore 2
      // 005: istore 1
      // 006: aload 0
      // 007: getfield com/larpclient/b3.T Z
      // 00a: ifne 4bb
      // 00d: aload 0
      // 00e: iload 1
      // 00f: ifne 4bc
      // 012: getfield com/larpclient/b3.i Ljava/lang/Object;
      // 015: dup
      // 016: astore 3
      // 017: monitorenter
      // 018: aload 0
      // 019: getfield com/larpclient/b3.m Z
      // 01c: ifne 039
      // 01f: aload 0
      // 020: iload 1
      // 021: ifne 03a
      // 024: iload 1
      // 025: ifne 03a
      // 028: getfield com/larpclient/b3.T Z
      // 02b: ifne 039
      // 02e: aload 0
      // 02f: getfield com/larpclient/b3.i Ljava/lang/Object;
      // 032: invokevirtual java/lang/Object.wait ()V
      // 035: iload 1
      // 036: ifeq 018
      // 039: aload 0
      // 03a: iload 1
      // 03b: ifne 04b
      // 03e: getfield com/larpclient/b3.T Z
      // 041: ifeq 04a
      // 044: aload 3
      // 045: monitorexit
      // 046: iload 1
      // 047: ifeq 4bb
      // 04a: aload 3
      // 04b: monitorexit
      // 04c: goto 056
      // 04f: astore 4
      // 051: aload 3
      // 052: monitorexit
      // 053: aload 4
      // 055: athrow
      // 056: new com/larpclient/b3$q
      // 059: dup
      // 05a: aload 0
      // 05b: getfield com/larpclient/b3.E J
      // 05e: invokespecial com/larpclient/b3$q.<init> (J)V
      // 061: astore 3
      // 062: sipush -29940
      // 065: aload 0
      // 066: aload 3
      // 067: putfield com/larpclient/b3.G Lcom/larpclient/b3$q;
      // 06a: sipush 26054
      // 06d: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 070: astore 4
      // 072: aload 0
      // 073: getfield com/larpclient/b3.u Ljava/util/List;
      // 076: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 07b: astore 5
      // 07d: aload 5
      // 07f: iload 1
      // 080: ifne 092
      // 083: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 088: ifeq 0be
      // 08b: aload 5
      // 08d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 092: checkcast java/lang/String
      // 095: astore 6
      // 097: iload 1
      // 098: ifne 0b5
      // 09b: aload 0
      // 09c: aload 3
      // 09d: invokevirtual com/larpclient/b3.V (Lcom/larpclient/b3$q;)Z
      // 0a0: ifne 0a6
      // 0a3: goto 0be
      // 0a6: aload 3
      // 0a7: aload 0
      // 0a8: getfield com/larpclient/b3.L Lcom/larpclient/b3$h;
      // 0ab: aload 6
      // 0ad: invokeinterface com/larpclient/b3$h.A (Ljava/lang/String;)Ljava/nio/channels/ByteChannel; 2
      // 0b2: putfield com/larpclient/b3$q.g Ljava/nio/channels/ByteChannel;
      // 0b5: goto 0be
      // 0b8: astore 7
      // 0ba: iload 1
      // 0bb: ifeq 07d
      // 0be: aload 3
      // 0bf: getfield com/larpclient/b3$q.g Ljava/nio/channels/ByteChannel;
      // 0c2: ifnonnull 0d6
      // 0c5: new java/io/IOException
      // 0c8: dup
      // 0c9: sipush -29916
      // 0cc: sipush -1220
      // 0cf: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 0d2: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0d5: athrow
      // 0d6: aload 0
      // 0d7: iload 1
      // 0d8: ifne 358
      // 0db: aload 3
      // 0dc: invokevirtual com/larpclient/b3.V (Lcom/larpclient/b3$q;)Z
      // 0df: ifeq 34e
      // 0e2: sipush -29932
      // 0e5: sipush 17254
      // 0e8: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 0eb: astore 4
      // 0ed: aload 3
      // 0ee: invokestatic java/lang/System.nanoTime ()J
      // 0f1: getstatic com/larpclient/b3.h J
      // 0f4: ladd
      // 0f5: putfield com/larpclient/b3$q.O J
      // 0f8: new com/google/gson/JsonObject
      // 0fb: dup
      // 0fc: invokespecial com/google/gson/JsonObject.<init> ()V
      // 0ff: astore 5
      // 101: aload 5
      // 103: ldc_w "v"
      // 106: bipush 1
      // 107: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10a: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Number;)V
      // 10d: aload 5
      // 10f: sipush -29921
      // 112: sipush 32190
      // 115: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 118: sipush -29930
      // 11b: sipush 23985
      // 11e: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 121: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 124: sipush -29924
      // 127: aload 3
      // 128: bipush 0
      // 129: aload 5
      // 12b: invokestatic com/larpclient/b3.E (Lcom/larpclient/b3$q;ILcom/google/gson/JsonObject;)V
      // 12e: sipush -32587
      // 131: aload 3
      // 132: invokestatic com/larpclient/b3.C (Lcom/larpclient/b3$q;)Lcom/google/gson/JsonObject;
      // 135: astore 6
      // 137: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 13a: iload 1
      // 13b: ifne 15b
      // 13e: aload 6
      // 140: sipush -29934
      // 143: sipush -29336
      // 146: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 149: invokestatic com/larpclient/b3.s (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 14c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 14f: ifeq 16f
      // 152: sipush -29927
      // 155: sipush 9277
      // 158: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 15b: aload 6
      // 15d: sipush -29910
      // 160: sipush 3753
      // 163: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 166: invokestatic com/larpclient/b3.s (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 169: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 16c: ifne 180
      // 16f: new java/io/IOException
      // 172: dup
      // 173: sipush -29935
      // 176: sipush 31231
      // 179: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 17c: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 17f: athrow
      // 180: aload 6
      // 182: sipush -29951
      // 185: sipush -24082
      // 188: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 18b: invokestatic com/larpclient/b3.w (Lcom/google/gson/JsonObject;Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 18e: sipush -29937
      // 191: sipush -2521
      // 194: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 197: invokestatic com/larpclient/b3.w (Lcom/google/gson/JsonObject;Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 19a: invokestatic com/larpclient/gz.read (Lcom/google/gson/JsonObject;)Lcom/larpclient/gz;
      // 19d: astore 7
      // 19f: iload 1
      // 1a0: ifne 1b8
      // 1a3: aload 0
      // 1a4: aload 3
      // 1a5: invokevirtual com/larpclient/b3.V (Lcom/larpclient/b3$q;)Z
      // 1a8: ifne 206
      // 1ab: aload 3
      // 1ac: invokevirtual com/larpclient/b3$q.close ()V
      // 1af: aload 0
      // 1b0: iload 1
      // 1b1: ifne 1c0
      // 1b4: aconst_null
      // 1b5: putfield com/larpclient/b3.G Lcom/larpclient/b3$q;
      // 1b8: aload 0
      // 1b9: getfield com/larpclient/b3.m Z
      // 1bc: ifeq 1cc
      // 1bf: aload 0
      // 1c0: getfield com/larpclient/b3.T Z
      // 1c3: ifne 1cc
      // 1c6: getstatic com/larpclient/y$i.d Lcom/larpclient/y$i;
      // 1c9: goto 1cf
      // 1cc: getstatic com/larpclient/y$i.N Lcom/larpclient/y$i;
      // 1cf: aconst_null
      // 1d0: invokestatic com/larpclient/y.publish (Lcom/larpclient/y$i;Lcom/larpclient/gz;)V
      // 1d3: aload 0
      // 1d4: iload 1
      // 1d5: ifne 1df
      // 1d8: getfield com/larpclient/b3.m Z
      // 1db: ifne 006
      // 1de: aload 0
      // 1df: iload 1
      // 1e0: ifne 007
      // 1e3: getfield com/larpclient/b3.T Z
      // 1e6: ifne 006
      // 1e9: aload 3
      // 1ea: getfield com/larpclient/b3$q.g Ljava/nio/channels/ByteChannel;
      // 1ed: ifnull 006
      // 1f0: aload 0
      // 1f1: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 1f4: sipush -29941
      // 1f7: sipush 15925
      // 1fa: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 1fd: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 202: iload 1
      // 203: ifeq 006
      // 206: invokestatic java/util/UUID.randomUUID ()Ljava/util/UUID;
      // 209: invokevirtual java/util/UUID.toString ()Ljava/lang/String;
      // 20c: astore 8
      // 20e: sipush -29923
      // 211: aload 0
      // 212: getfield com/larpclient/b3.g Ljava/lang/String;
      // 215: astore 9
      // 217: sipush -9866
      // 21a: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 21d: astore 4
      // 21f: sipush -29946
      // 222: aload 3
      // 223: aload 9
      // 225: putfield com/larpclient/b3$q.J Ljava/lang/String;
      // 228: sipush 8425
      // 22b: aload 3
      // 22c: invokestatic java/lang/System.nanoTime ()J
      // 22f: putfield com/larpclient/b3$q.d J
      // 232: aload 3
      // 233: bipush 1
      // 234: aload 0
      // 235: getfield com/larpclient/b3.J J
      // 238: aload 8
      // 23a: aload 9
      // 23c: invokestatic com/larpclient/b3.O (JLjava/lang/String;Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 23f: invokestatic com/larpclient/b3.E (Lcom/larpclient/b3$q;ILcom/google/gson/JsonObject;)V
      // 242: aload 3
      // 243: invokestatic com/larpclient/b3.C (Lcom/larpclient/b3$q;)Lcom/google/gson/JsonObject;
      // 246: astore 10
      // 248: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 24b: aload 10
      // 24d: iload 1
      // 24e: ifne 267
      // 251: sipush -29934
      // 254: sipush -29336
      // 257: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 25a: invokestatic com/larpclient/b3.s (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 25d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 260: ifeq 27d
      // 263: aload 8
      // 265: aload 10
      // 267: sipush -29918
      // 26a: sipush 27616
      // 26d: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 270: invokestatic com/larpclient/b3.s (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 273: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 276: iload 1
      // 277: ifne 297
      // 27a: ifne 28e
      // 27d: new java/io/IOException
      // 280: dup
      // 281: sipush -29897
      // 284: sipush 7569
      // 287: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 28a: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 28d: athrow
      // 28e: aload 0
      // 28f: iload 1
      // 290: ifne 30c
      // 293: aload 3
      // 294: invokevirtual com/larpclient/b3.V (Lcom/larpclient/b3$q;)Z
      // 297: ifne 2f5
      // 29a: aload 3
      // 29b: invokevirtual com/larpclient/b3$q.close ()V
      // 29e: aload 0
      // 29f: iload 1
      // 2a0: ifne 2af
      // 2a3: aconst_null
      // 2a4: putfield com/larpclient/b3.G Lcom/larpclient/b3$q;
      // 2a7: aload 0
      // 2a8: getfield com/larpclient/b3.m Z
      // 2ab: ifeq 2bb
      // 2ae: aload 0
      // 2af: getfield com/larpclient/b3.T Z
      // 2b2: ifne 2bb
      // 2b5: getstatic com/larpclient/y$i.d Lcom/larpclient/y$i;
      // 2b8: goto 2be
      // 2bb: getstatic com/larpclient/y$i.N Lcom/larpclient/y$i;
      // 2be: aconst_null
      // 2bf: invokestatic com/larpclient/y.publish (Lcom/larpclient/y$i;Lcom/larpclient/gz;)V
      // 2c2: aload 0
      // 2c3: iload 1
      // 2c4: ifne 2ce
      // 2c7: getfield com/larpclient/b3.m Z
      // 2ca: ifne 006
      // 2cd: aload 0
      // 2ce: iload 1
      // 2cf: ifne 007
      // 2d2: getfield com/larpclient/b3.T Z
      // 2d5: ifne 006
      // 2d8: aload 3
      // 2d9: getfield com/larpclient/b3$q.g Ljava/nio/channels/ByteChannel;
      // 2dc: ifnull 006
      // 2df: aload 0
      // 2e0: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 2e3: sipush -29950
      // 2e6: sipush 32235
      // 2e9: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 2ec: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 2f1: iload 1
      // 2f2: ifeq 006
      // 2f5: aload 3
      // 2f6: ldc2_w 9223372036854775807
      // 2f9: putfield com/larpclient/b3$q.O J
      // 2fc: aload 3
      // 2fd: bipush 1
      // 2fe: putfield com/larpclient/b3$q.o Z
      // 301: bipush 0
      // 302: istore 2
      // 303: getstatic com/larpclient/y$i.p Lcom/larpclient/y$i;
      // 306: aload 7
      // 308: invokestatic com/larpclient/y.publish (Lcom/larpclient/y$i;Lcom/larpclient/gz;)V
      // 30b: aload 0
      // 30c: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 30f: aload 9
      // 311: aload 7
      // 313: ifnonnull 31b
      // 316: ldc ""
      // 318: goto 324
      // 31b: sipush -29952
      // 31e: sipush 22844
      // 321: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 324: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Rich Presence connected: Playing Larp Client, \u0001\u0001" ]
      // 329: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 32e: sipush -29898
      // 331: sipush -16078
      // 334: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 337: astore 4
      // 339: aload 0
      // 33a: aload 3
      // 33b: invokevirtual com/larpclient/b3.V (Lcom/larpclient/b3$q;)Z
      // 33e: ifeq 34e
      // 341: aload 3
      // 342: iload 1
      // 343: ifne 34f
      // 346: invokestatic com/larpclient/b3.C (Lcom/larpclient/b3$q;)Lcom/google/gson/JsonObject;
      // 349: pop
      // 34a: iload 1
      // 34b: ifeq 339
      // 34e: aload 3
      // 34f: invokevirtual com/larpclient/b3$q.close ()V
      // 352: aload 0
      // 353: aconst_null
      // 354: putfield com/larpclient/b3.G Lcom/larpclient/b3$q;
      // 357: aload 0
      // 358: iload 1
      // 359: ifne 363
      // 35c: getfield com/larpclient/b3.m Z
      // 35f: ifeq 36f
      // 362: aload 0
      // 363: getfield com/larpclient/b3.T Z
      // 366: ifne 36f
      // 369: getstatic com/larpclient/y$i.d Lcom/larpclient/y$i;
      // 36c: goto 372
      // 36f: getstatic com/larpclient/y$i.N Lcom/larpclient/y$i;
      // 372: aconst_null
      // 373: invokestatic com/larpclient/y.publish (Lcom/larpclient/y$i;Lcom/larpclient/gz;)V
      // 376: iload 1
      // 377: ifne 496
      // 37a: aload 0
      // 37b: getfield com/larpclient/b3.m Z
      // 37e: ifne 48a
      // 381: aload 0
      // 382: iload 1
      // 383: ifne 497
      // 386: getfield com/larpclient/b3.T Z
      // 389: ifne 48a
      // 38c: aload 3
      // 38d: iload 1
      // 38e: ifne 491
      // 391: getfield com/larpclient/b3$q.g Ljava/nio/channels/ByteChannel;
      // 394: ifnull 48a
      // 397: aload 0
      // 398: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 39b: sipush -29950
      // 39e: sipush 32235
      // 3a1: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 3a4: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 3a9: goto 48a
      // 3ac: astore 5
      // 3ae: aload 0
      // 3af: iload 1
      // 3b0: ifne 3e2
      // 3b3: aload 3
      // 3b4: invokevirtual com/larpclient/b3.V (Lcom/larpclient/b3$q;)Z
      // 3b7: ifeq 3d4
      // 3ba: iload 2
      // 3bb: iload 1
      // 3bc: ifne 3e5
      // 3bf: ifne 3d4
      // 3c2: aload 0
      // 3c3: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 3c6: aload 4
      // 3c8: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Rich Presence unavailable at \u0001; retrying every 15 seconds while enabled" ]
      // 3cd: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 3d2: bipush 1
      // 3d3: istore 2
      // 3d4: aload 3
      // 3d5: invokevirtual com/larpclient/b3$q.close ()V
      // 3d8: aload 0
      // 3d9: iload 1
      // 3da: ifne 3e9
      // 3dd: aconst_null
      // 3de: putfield com/larpclient/b3.G Lcom/larpclient/b3$q;
      // 3e1: aload 0
      // 3e2: getfield com/larpclient/b3.m Z
      // 3e5: ifeq 3f5
      // 3e8: aload 0
      // 3e9: getfield com/larpclient/b3.T Z
      // 3ec: ifne 3f5
      // 3ef: getstatic com/larpclient/y$i.d Lcom/larpclient/y$i;
      // 3f2: goto 3f8
      // 3f5: getstatic com/larpclient/y$i.N Lcom/larpclient/y$i;
      // 3f8: aconst_null
      // 3f9: invokestatic com/larpclient/y.publish (Lcom/larpclient/y$i;Lcom/larpclient/gz;)V
      // 3fc: aload 0
      // 3fd: iload 1
      // 3fe: ifne 497
      // 401: getfield com/larpclient/b3.m Z
      // 404: ifne 48a
      // 407: aload 0
      // 408: iload 1
      // 409: ifne 497
      // 40c: getfield com/larpclient/b3.T Z
      // 40f: ifne 48a
      // 412: aload 3
      // 413: iload 1
      // 414: ifne 491
      // 417: getfield com/larpclient/b3$q.g Ljava/nio/channels/ByteChannel;
      // 41a: ifnull 48a
      // 41d: aload 0
      // 41e: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 421: sipush -29950
      // 424: sipush 32235
      // 427: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 42a: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 42f: goto 48a
      // 432: astore 11
      // 434: aload 3
      // 435: invokevirtual com/larpclient/b3$q.close ()V
      // 438: aload 0
      // 439: iload 1
      // 43a: ifne 449
      // 43d: aconst_null
      // 43e: putfield com/larpclient/b3.G Lcom/larpclient/b3$q;
      // 441: aload 0
      // 442: getfield com/larpclient/b3.m Z
      // 445: ifeq 455
      // 448: aload 0
      // 449: getfield com/larpclient/b3.T Z
      // 44c: ifne 455
      // 44f: getstatic com/larpclient/y$i.d Lcom/larpclient/y$i;
      // 452: goto 458
      // 455: getstatic com/larpclient/y$i.N Lcom/larpclient/y$i;
      // 458: aconst_null
      // 459: invokestatic com/larpclient/y.publish (Lcom/larpclient/y$i;Lcom/larpclient/gz;)V
      // 45c: aload 0
      // 45d: iload 1
      // 45e: ifne 468
      // 461: getfield com/larpclient/b3.m Z
      // 464: ifne 487
      // 467: aload 0
      // 468: getfield com/larpclient/b3.T Z
      // 46b: ifne 487
      // 46e: aload 3
      // 46f: getfield com/larpclient/b3$q.g Ljava/nio/channels/ByteChannel;
      // 472: ifnull 487
      // 475: aload 0
      // 476: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 479: sipush -29950
      // 47c: sipush 32235
      // 47f: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 482: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 487: aload 11
      // 489: athrow
      // 48a: aload 0
      // 48b: getfield com/larpclient/b3.i Ljava/lang/Object;
      // 48e: dup
      // 48f: astore 5
      // 491: monitorenter
      // 492: iload 1
      // 493: ifne 4ac
      // 496: aload 0
      // 497: aload 3
      // 498: invokevirtual com/larpclient/b3.V (Lcom/larpclient/b3$q;)Z
      // 49b: ifeq 4a9
      // 49e: aload 0
      // 49f: getfield com/larpclient/b3.i Ljava/lang/Object;
      // 4a2: aload 0
      // 4a3: getfield com/larpclient/b3.z J
      // 4a6: invokevirtual java/lang/Object.wait (J)V
      // 4a9: aload 5
      // 4ab: monitorexit
      // 4ac: goto 4b7
      // 4af: astore 12
      // 4b1: aload 5
      // 4b3: monitorexit
      // 4b4: aload 12
      // 4b6: athrow
      // 4b7: iload 1
      // 4b8: ifeq 006
      // 4bb: aload 0
      // 4bc: getfield com/larpclient/b3.G Lcom/larpclient/b3$q;
      // 4bf: astore 3
      // 4c0: iload 1
      // 4c1: ifne 4e7
      // 4c4: aload 3
      // 4c5: ifnull 4cc
      // 4c8: aload 3
      // 4c9: invokevirtual com/larpclient/b3$q.close ()V
      // 4cc: aload 0
      // 4cd: getfield com/larpclient/b3.p Ljava/util/concurrent/ScheduledExecutorService;
      // 4d0: invokeinterface java/util/concurrent/ScheduledExecutorService.shutdown ()V 1
      // 4d5: aload 0
      // 4d6: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 4d9: sipush -29920
      // 4dc: sipush 3409
      // 4df: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 4e2: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 4e7: goto 554
      // 4ea: astore 3
      // 4eb: iload 1
      // 4ec: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 4ef: invokevirtual java/lang/Thread.interrupt ()V
      // 4f2: aload 0
      // 4f3: getfield com/larpclient/b3.G Lcom/larpclient/b3$q;
      // 4f6: astore 3
      // 4f7: ifne 51d
      // 4fa: aload 3
      // 4fb: ifnull 502
      // 4fe: aload 3
      // 4ff: invokevirtual com/larpclient/b3$q.close ()V
      // 502: aload 0
      // 503: getfield com/larpclient/b3.p Ljava/util/concurrent/ScheduledExecutorService;
      // 506: invokeinterface java/util/concurrent/ScheduledExecutorService.shutdown ()V 1
      // 50b: aload 0
      // 50c: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 50f: sipush -29917
      // 512: sipush -10746
      // 515: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 518: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 51d: goto 554
      // 520: astore 13
      // 522: iload 1
      // 523: aload 0
      // 524: getfield com/larpclient/b3.G Lcom/larpclient/b3$q;
      // 527: astore 14
      // 529: ifne 551
      // 52c: aload 14
      // 52e: ifnull 536
      // 531: aload 14
      // 533: invokevirtual com/larpclient/b3$q.close ()V
      // 536: aload 0
      // 537: getfield com/larpclient/b3.p Ljava/util/concurrent/ScheduledExecutorService;
      // 53a: invokeinterface java/util/concurrent/ScheduledExecutorService.shutdown ()V 1
      // 53f: aload 0
      // 540: getfield com/larpclient/b3.f Ljava/util/function/Consumer;
      // 543: sipush -29917
      // 546: sipush -10746
      // 549: invokestatic com/larpclient/b3.a (II)Ljava/lang/String;
      // 54c: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 551: aload 13
      // 553: athrow
      // 554: return
      // try (14 -> 37): 41 null
      // try (38 -> 40): 41 null
      // try (41 -> 44): 41 null
      // try (79 -> 85): 86 java/io/IOException
      // try (59 -> 184): 402 java/io/IOException
      // try (59 -> 184): 402 java/lang/RuntimeException
      // try (223 -> 285): 402 java/io/IOException
      // try (223 -> 285): 402 java/lang/RuntimeException
      // try (324 -> 362): 402 java/io/IOException
      // try (324 -> 362): 402 java/lang/RuntimeException
      // try (59 -> 184): 460 null
      // try (223 -> 285): 460 null
      // try (324 -> 362): 460 null
      // try (402 -> 420): 460 null
      // try (460 -> 461): 460 null
      // try (505 -> 516): 517 null
      // try (517 -> 520): 517 null
      // try (4 -> 524): 543 java/lang/InterruptedException
      // try (4 -> 524): 565 null
      // try (543 -> 547): 565 null
      // try (565 -> 567): 565 null
   }

   static JsonObject O(long var0, String var2, String var3) {
      JsonObject var5 = new JsonObject();
      var5.addProperty("type", 0);
      var5.addProperty("name", "Larp Client");
      var5.addProperty("details", "Larping on " + rd.V);
      var5.addProperty("state", var3);
      JsonObject var6 = new JsonObject();
      var6.addProperty("start", var0);
      var5.add("timestamps", var6);
      JsonObject var7 = new JsonObject();
      var7.addProperty("large_image", "https://larpclient.com/larp-logo.png");
      var7.addProperty("large_text", "Larp Client");
      var5.add("assets", var7);
      JsonObject var8 = new JsonObject();
      var8.addProperty("label", "Get Larp Client");
      int var10000 = I;
      var8.addProperty("url", "https://larpclient.com");
      JsonArray var9 = new JsonArray();
      var9.add(var8);
      var5.add("buttons", var9);
      JsonObject var10 = new JsonObject();
      int var4 = var10000;
      var10.addProperty("pid", ProcessHandle.current().pid());
      var10.add("activity", var5);
      JsonObject var11 = new JsonObject();
      var11.addProperty("cmd", "SET_ACTIVITY");
      var11.addProperty("nonce", var2);
      var11.add("args", var10);
      if (var4 != 0) {
         Module.Z = !Module.Z;
      }

      return var11;
   }

   private static void E(b3.q var0, int var1, JsonObject var2) throws IOException {
      x(var0, var1, var2.toString().getBytes(StandardCharsets.UTF_8));
   }

   private static void x(b3.q var0, int var1, byte[] var2) throws IOException {
      synchronized (var0.w) {
         b7.o(var0.g, var1, var2);
      }
   }

   private static JsonObject C(b3.q var0) throws IOException {
      int var1 = I;

      b7.y var2;
      b7.y var4;
      label36:
      while (true) {
         b3.q var10000 = var0;

         while (true) {
            var2 = b7.P(var10000.g);
            if (var2.opcode() != 3) {
               break;
            }

            var10000 = var0;
            if (var1 == 0) {
               x(var0, 4, var2.data());
               if (var1 != 0) {
                  break;
               }
               continue label36;
            }
         }

         var4 = var2;
         if (var1 != 0) {
            break;
         }

         if (var2.opcode() != 4) {
            var4 = var2;
            break;
         }
      }

      if (var4.opcode() != 1) {
         throw new IOException("Discord closed IPC");
      } else {
         JsonObject var3 = JsonParser.parseString(new String(var2.data(), StandardCharsets.UTF_8)).getAsJsonObject();
         if ("ERROR".equals(s(var3, "evt"))) {
            throw new IOException("Discord rejected RPC command");
         } else {
            return var3;
         }
      }
   }

   static JsonObject w(JsonObject var0, String var1) {
      int var2;
      JsonElement var4;
      label35: {
         var2 = I;
         JsonObject var10000 = var0;
         if (var2 == 0) {
            if (var0 == null) {
               var4 = null;
               break label35;
            }

            var10000 = var0;
         }

         var4 = var10000.get(var1);
      }

      JsonElement var3 = var4;
      var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      if (var2 != 0) {
         return var4.getAsJsonObject();
      } else {
         return var4.isJsonObject() ? var3.getAsJsonObject() : null;
      }
   }

   static String s(JsonObject var0, String var1) {
      int var10000 = I;
      JsonElement var3 = var0.get(var1);
      int var2 = var10000;
      JsonElement var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return "";
         }

         var4 = var3;
      }

      if (var2 == 0) {
         if (!var4.isJsonPrimitive()) {
            return "";
         }

         var4 = var3;
      }

      if (var2 != 0) {
         return var4.getAsString();
      } else {
         return var4.getAsJsonPrimitive().isString() ? var3.getAsString() : "";
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   @FunctionalInterface
   interface h {
      ByteChannel A(String var1) throws IOException;
   }

   private static final class q implements AutoCloseable {
      final long j;
      final Object w = new Object();
      volatile ByteChannel g;
      volatile long O = Long.MAX_VALUE;
      volatile boolean o;
      volatile String J;
      volatile long d;

      q(long var1) {
         this.j = var1;
      }

      @Override
      public void close() {
         int var1 = b3.I;
         ByteChannel var2 = this.g;
         if (var1 == 0 && var2 != null) {
            try {
               var2.close();
            } catch (IOException var4) {
            }
         }
      }
   }
}
