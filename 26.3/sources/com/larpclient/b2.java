package com.larpclient;

import com.larpclient.module.Module;
import com.sun.jna.Callback;
import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import org.lwjgl.system.MemoryUtil;

final class b2 implements md {
   private static  String J;
   private static final int F = 4;
   private static final int b = 1;
   private static final int d = 0;
   private static final int g = 2;
   private static final long C = 2L;
   private static final long O = 8L;
   private static final long q = 512L;
   private static final long R = 8192L;
   private static final int I = 2;
   private static final int B = 0;
   private static final int A = 0;
   private static final int u = 0;
   private static final int N = 6;
   private static final int n = 2;
   private static final int k = 1;
   private static final long U = 500000000L;
   private static final long a = 1000000000L;
   private final long T;
   private final long Y;
   private final Thread m;
   private final AtomicReference<b2.v> t = new AtomicReference<>();
   private final AtomicReference<ByteBuffer> r = new AtomicReference<>();
   private final CountDownLatch P = new CountDownLatch(1);
   private volatile b2.g H = new b2.g(false, 0, 0, false);
   private volatile boolean l = true;
   private volatile long w = -1L;
   private volatile long G = Long.MAX_VALUE;
   private volatile String f;
   private volatile String e;
   private volatile boolean L;
   private volatile boolean x;
   private volatile String X = "X11";
   private static  String[] c;
   private static  String[] h;

   private b2(long var1, long var3) {
      this.T = var1;
      this.Y = var3;
      this.m = new Thread(this::N, "Larp Stream Proof overlay (X11)");
      this.m.setDaemon(true);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   static b2 t(long var0) {
      int var10000 = md.n.n;
      int var3 = g3.g();
      int var2 = var10000;
      if (var3 != 393220) {
         throw new md.n(var3 == 393219 ? "Stream Proof needs XWayland; Minecraft is running as a native Wayland window" : "Stream Proof needs an X11 or XWayland session on Linux");
      }

      long var4 = kp.h(var0);
      if (var4 == 0L) {
         throw new IllegalStateException("glfwGetX11Window returned no window for the game");
      }

      b2 var6;
      label43: {
         var6 = new b2(var0, var4);
         var6.m.start();
         if (var2 == 0) {
            try {
               if (var6.P.await(3L, TimeUnit.SECONDS)) {
                  break label43;
               }

               var6.close();
            } catch (InterruptedException var9) {
               Thread.currentThread().interrupt();
               var6.close();
               throw new IllegalStateException("Interrupted while creating the X11 overlay");
            }
         }

         try {
            throw new IllegalStateException("X11 overlay setup timed out");
         } catch (InterruptedException var8) {
            Thread.currentThread().interrupt();
            var6.close();
            throw new IllegalStateException("Interrupted while creating the X11 overlay");
         }
      }

      b2 var10 = var6;
      if (var2 == 0) {
         if (var6.e != null) {
            String var7 = var6.e;
            var6.close();
            if (var6.L) {
               throw new md.n(var7);
            }

            throw new IllegalStateException(var7);
         }

         var10 = var6;
      }

      return var10;
   }

   @Override
   public boolean excludedFromDisplayCapture() {
      return false;
   }

   @Override
   public String limitedNotice() {
      return this.x ? "Game and window capture are hidden. KDE was asked to hide full screen capture too; check it in a test recording." : "Game and window capture are hidden; this desktop cannot hide full screen capture.";
   }

   @Override
   public String failure() {
      return this.f;
   }

   @Override
   public long presentedSequence() {
      return this.w;
   }

   @Override
   public String describe() {
      return "Linux " + this.X + (this.x ? ", KWin screencast exclusion requested" : "");
   }

   @Override
   public void place(boolean var1, long var2, int var4, int var5) {
      int var10000 = md.n.n;
      this.G = var2;
      int var6 = var10000;
      var10000 = g3.Q(this.T, 131073);
      if (var6 == 0) {
         var10000 = var10000 != 0 ? 1 : 0;
      }

      int var7 = var10000;
      var10000 = g3.Q(this.T, 131074);
      if (var6 == 0) {
         var10000 = var10000 != 0 ? 1 : 0;
      }

      int var8 = var10000;
      long var14;
      var10000 = (var14 = g3.N(this.T) - 0L) == 0L ? 0 : (var14 < 0L ? -1 : 1);
      if (var6 == 0) {
         ;
      }

      int var9 = var10000;
      b2.g var10 = com.larpclient.DecompiledValues.bool(new b2.g(var1 && var7 != 0 && var8 == 0, var4, var5, (var9 != 0)));
      if (var6 == 0) {
         if (var10.equals(this.H)) {
            return;
         }

         this.H = var10;
      }

      LockSupport.unpark(this.m);
   }

   @Override
   public void submit(long var1, int var3, int var4, ByteBuffer var5) {
      int var6;
      Object var10;
      label29: {
         int var7;
         ByteBuffer var8;
         label28: {
            var7 = var3 * var4 * 4;
            var6 = md.n.n;
            var8 = this.r.getAndSet(null);
            ByteBuffer var10000 = var8;
            if (var6 == 0) {
               if (var8 != null) {
                  var10 = var8;
                  if (var6 != 0) {
                     break label29;
                  }

                  if (var8.capacity() == var7) {
                     break label28;
                  }
               }

               var10000 = ByteBuffer.allocateDirect(var7).order(ByteOrder.nativeOrder());
            }

            var8 = var10000;
         }

         MemoryUtil.memCopy(MemoryUtil.memAddress(var5), MemoryUtil.memAddress(var8), var7);
         var10 = this.t.getAndSet(new b2.v(var1, var3, var4, var8));
      }

      b2.v var9 = (b2.v)var10;
      if (var6 == 0) {
         if (var9 != null) {
            this.r.compareAndSet(null, var9.pixels());
         }

         LockSupport.unpark(this.m);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void close() {
      int var10000 = md.n.n;
      this.l = false;
      int var1 = var10000;
      Thread var5 = this.m;
      if (var1 == 0) {
         LockSupport.unpark(this.m);
         if (!this.m.isAlive()) {
            return;
         }

         var5 = Thread.currentThread();
      }

      label27: {
         if (var1 == 0) {
            if (var5 == this.m) {
               return;
            }

            try {
               var5 = this.m;
            } catch (InterruptedException var4) {
               Thread.currentThread().interrupt();
               break label27;
            }
         }

         try {
            var5.join(1000L);
         } catch (InterruptedException var3) {
            Thread.currentThread().interrupt();
         }
      }

      if (this.m.isAlive()) {
         gw.b("StreamProof", "X11 overlay worker did not stop within 1 s");
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void N() {
      int var10000 = md.n.n;
      b2.d var2 = new b2.d();
      int var1 = var10000;
      boolean var71 = false /* VF: Semaphore variable */;

      label644: {
         label613: {
            label612: {
               try {
                  boolean var82 = false /* VF: Semaphore variable */;

                  label645: {
                     label604: {
                        try {
                           var82 = true;
                           var71 = true;
                           var2.D(this.Y);
                           this.X = var2.G ? "XWayland" : "X11";
                           var2.Q = "KWin screencast exclusion";
                           this.x = bt.S(J);
                           String var108 = "StreamProof";
                           String var10001 = "X11 overlay created on {} (window 0x{}); full screen capture exclusion {}";
                           Object[] var10002 = new Object[3];
                           Object[] var10003 = var10002;
                           byte var10004 = 0;
                           String var10005 = this.X;
                           if (var1 == 0) {
                              var10002[0] = this.X;
                              var10002[1] = Long.toHexString(var2.i);
                              var10003 = var10002;
                              var10004 = 2;
                              var10005 = this.x ? "requested from KWin" : "unavailable on this desktop";
                           }

                           var10003[var10004] = var10005;
                           gw.C(var108, var10001, var10002);
                           var82 = false;
                           break label604;
                        } catch (md.n var88) {
                           if (var1 == 0) {
                              this.L = true;
                              this.e = var88.getMessage();
                              var82 = false;
                              break label645;
                           }

                           var71 = false;
                           var82 = false;
                           return;
                        } catch (Throwable var89) {
                           this.e = "X11 overlay setup failed: " + var89.getMessage();
                           gw.F("StreamProof", "X11 overlay setup failed at stage " + var2.Q, var89);
                           if (var1 != 0) {
                              var71 = false;
                              var82 = false;
                              return;
                           }

                           var82 = false;
                        } finally {
                           if (var82) {
                              this.P.countDown();
                           }
                        }

                        this.P.countDown();
                        var71 = false;
                        break label613;
                     }

                     this.P.countDown();
                     this.X(var2);
                     if (var1 == 0) {
                        var71 = false;
                        break label644;
                     }

                     var71 = false;
                     return;
                  }

                  this.P.countDown();
                  var71 = false;
                  break label612;
               } catch (Throwable var91) {
                  this.f = var91.getClass().getSimpleName() + ": " + var91.getMessage();
                  if (var1 != 0) {
                     var71 = false;
                     return;
                  }

                  gw.F("StreamProof", "X11 overlay presentation stopped at stage " + var2.Q + "; Stream Proof will fall back to normal drawing", var91);
                  var71 = false;
               } finally {
                  if (var71) {
                     if (var1 == 0) {
                        try {
                           if (this.x) {
                              bt.J();
                           }
                        } finally {
                           var2.b();
                        }
                     }
                  }
               }

               try {
                  if (this.x) {
                     bt.J();
                  }

                  return;
               } finally {
                  var2.b();
               }
            }

            try {
               if (this.x) {
                  bt.J();
               }

               return;
            } finally {
               var2.b();
            }
         }

         try {
            if (this.x) {
               bt.J();
            }
         } finally {
            var2.b();
         }

         return;
      }

      try {
         if (this.x) {
            bt.J();
         }
      } finally {
         var2.b();
      }
   }

   private void X(b2.d param1) {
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
      // 000: bipush 0
      // 001: istore 3
      // 002: lconst_0
      // 003: lstore 4
      // 005: invokestatic java/lang/System.nanoTime ()J
      // 008: lstore 6
      // 00a: getstatic com/larpclient/md$n.n I
      // 00d: aconst_null
      // 00e: astore 8
      // 010: istore 2
      // 011: bipush 0
      // 012: istore 9
      // 014: aload 0
      // 015: getfield com/larpclient/b2.l Z
      // 018: ifeq 265
      // 01b: aload 0
      // 01c: getfield com/larpclient/b2.H Lcom/larpclient/b2$g;
      // 01f: astore 10
      // 021: invokestatic java/lang/System.nanoTime ()J
      // 024: lstore 11
      // 026: lload 11
      // 028: lload 6
      // 02a: lsub
      // 02b: ldc2_w 1000000000
      // 02e: lcmp
      // 02f: iload 2
      // 030: ifne 06a
      // 033: iflt 063
      // 036: lload 11
      // 038: lstore 6
      // 03a: aload 1
      // 03b: sipush 19247
      // 03e: sipush 4962
      // 041: invokestatic com/larpclient/b2.a (II)Ljava/lang/String;
      // 044: putfield com/larpclient/b2$d.Q Ljava/lang/String;
      // 047: aload 1
      // 048: invokevirtual com/larpclient/b2$d.u ()Z
      // 04b: iload 2
      // 04c: ifne 06a
      // 04f: ifne 063
      // 052: new java/lang/IllegalStateException
      // 055: dup
      // 056: sipush 19259
      // 059: sipush 7443
      // 05c: invokestatic com/larpclient/b2.a (II)Ljava/lang/String;
      // 05f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 062: athrow
      // 063: aload 10
      // 065: aload 8
      // 067: invokevirtual com/larpclient/b2$g.equals (Ljava/lang/Object;)Z
      // 06a: iload 2
      // 06b: ifne 108
      // 06e: ifne 107
      // 071: aload 1
      // 072: sipush 19252
      // 075: sipush -14256
      // 078: invokestatic com/larpclient/b2.a (II)Ljava/lang/String;
      // 07b: putfield com/larpclient/b2$d.Q Ljava/lang/String;
      // 07e: aload 10
      // 080: invokevirtual com/larpclient/b2$g.fullscreen ()Z
      // 083: aload 8
      // 085: iload 2
      // 086: ifne 08e
      // 089: ifnull 09c
      // 08c: aload 8
      // 08e: invokevirtual com/larpclient/b2$g.fullscreen ()Z
      // 091: iload 2
      // 092: ifne 099
      // 095: ifeq 09c
      // 098: bipush 1
      // 099: goto 09d
      // 09c: bipush 0
      // 09d: if_icmpeq 0a9
      // 0a0: aload 1
      // 0a1: aload 10
      // 0a3: invokevirtual com/larpclient/b2$g.fullscreen ()Z
      // 0a6: invokevirtual com/larpclient/b2$d.I (Z)V
      // 0a9: aload 10
      // 0ab: invokevirtual com/larpclient/b2$g.visible ()Z
      // 0ae: iload 2
      // 0af: ifne 0f2
      // 0b2: ifeq 0f1
      // 0b5: aload 10
      // 0b7: invokevirtual com/larpclient/b2$g.width ()I
      // 0ba: iload 2
      // 0bb: ifne 0f2
      // 0be: ifle 0f1
      // 0c1: aload 10
      // 0c3: invokevirtual com/larpclient/b2$g.height ()I
      // 0c6: iload 2
      // 0c7: ifne 0f2
      // 0ca: ifle 0f1
      // 0cd: aload 1
      // 0ce: aload 10
      // 0d0: invokevirtual com/larpclient/b2$g.width ()I
      // 0d3: aload 10
      // 0d5: invokevirtual com/larpclient/b2$g.height ()I
      // 0d8: invokevirtual com/larpclient/b2$d.A (II)V
      // 0db: iload 2
      // 0dc: ifne 103
      // 0df: iload 3
      // 0e0: ifne 0ff
      // 0e3: aload 1
      // 0e4: invokevirtual com/larpclient/b2$d.i ()V
      // 0e7: iload 2
      // 0e8: bipush 1
      // 0e9: istore 3
      // 0ea: lload 11
      // 0ec: lstore 4
      // 0ee: ifeq 0ff
      // 0f1: iload 3
      // 0f2: iload 2
      // 0f3: ifne 0fe
      // 0f6: ifeq 0ff
      // 0f9: aload 1
      // 0fa: invokevirtual com/larpclient/b2$d.J ()V
      // 0fd: bipush 0
      // 0fe: istore 3
      // 0ff: aload 10
      // 101: astore 8
      // 103: iload 2
      // 104: ifeq 142
      // 107: iload 3
      // 108: iload 2
      // 109: ifne 137
      // 10c: ifeq 142
      // 10f: aload 1
      // 110: iload 2
      // 111: ifne 14a
      // 114: sipush 19260
      // 117: sipush 6357
      // 11a: invokestatic com/larpclient/b2.a (II)Ljava/lang/String;
      // 11d: putfield com/larpclient/b2$d.Q Ljava/lang/String;
      // 120: aload 1
      // 121: aload 10
      // 123: invokevirtual com/larpclient/b2$g.width ()I
      // 126: aload 10
      // 128: invokevirtual com/larpclient/b2$g.height ()I
      // 12b: invokevirtual com/larpclient/b2$d.A (II)V
      // 12e: lload 11
      // 130: lload 4
      // 132: lsub
      // 133: ldc2_w 500000000
      // 136: lcmp
      // 137: iflt 142
      // 13a: aload 1
      // 13b: invokevirtual com/larpclient/b2$d.K ()V
      // 13e: lload 11
      // 140: lstore 4
      // 142: aload 0
      // 143: getfield com/larpclient/b2.t Ljava/util/concurrent/atomic/AtomicReference;
      // 146: aconst_null
      // 147: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 14a: checkcast com/larpclient/b2$v
      // 14d: astore 13
      // 14f: iload 2
      // 150: ifne 15c
      // 153: aload 13
      // 155: ifnonnull 170
      // 158: aload 1
      // 159: invokevirtual com/larpclient/b2$d.U ()V
      // 15c: iload 3
      // 15d: ifeq 166
      // 160: ldc2_w 8000000
      // 163: goto 169
      // 166: ldc2_w 50000000
      // 169: invokestatic java/util/concurrent/locks/LockSupport.parkNanos (J)V
      // 16c: iload 2
      // 16d: ifeq 014
      // 170: iload 3
      // 171: iload 2
      // 172: ifne 1a0
      // 175: ifne 19f
      // 178: aload 10
      // 17a: invokevirtual com/larpclient/b2$g.visible ()Z
      // 17d: iload 2
      // 17e: ifne 1a0
      // 181: ifne 19f
      // 184: aload 0
      // 185: aload 13
      // 187: invokevirtual com/larpclient/b2$v.sequence ()J
      // 18a: putfield com/larpclient/b2.w J
      // 18d: iload 2
      // 18e: aload 0
      // 18f: getfield com/larpclient/b2.r Ljava/util/concurrent/atomic/AtomicReference;
      // 192: aconst_null
      // 193: aload 13
      // 195: invokevirtual com/larpclient/b2$v.pixels ()Ljava/nio/ByteBuffer;
      // 198: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 19b: pop
      // 19c: ifeq 014
      // 19f: iload 3
      // 1a0: iload 2
      // 1a1: ifne 1d6
      // 1a4: ifeq 1c9
      // 1a7: aload 13
      // 1a9: invokevirtual com/larpclient/b2$v.width ()I
      // 1ac: iload 2
      // 1ad: ifne 1d6
      // 1b0: aload 10
      // 1b2: invokevirtual com/larpclient/b2$g.width ()I
      // 1b5: if_icmpne 1c9
      // 1b8: aload 13
      // 1ba: invokevirtual com/larpclient/b2$v.height ()I
      // 1bd: iload 2
      // 1be: ifne 1fb
      // 1c1: aload 10
      // 1c3: invokevirtual com/larpclient/b2$g.height ()I
      // 1c6: if_icmpeq 1db
      // 1c9: aload 0
      // 1ca: getfield com/larpclient/b2.r Ljava/util/concurrent/atomic/AtomicReference;
      // 1cd: aconst_null
      // 1ce: aload 13
      // 1d0: invokevirtual com/larpclient/b2$v.pixels ()Ljava/nio/ByteBuffer;
      // 1d3: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1d6: pop
      // 1d7: iload 2
      // 1d8: ifeq 014
      // 1db: aload 1
      // 1dc: sipush 19254
      // 1df: sipush -13861
      // 1e2: invokestatic com/larpclient/b2.a (II)Ljava/lang/String;
      // 1e5: putfield com/larpclient/b2$d.Q Ljava/lang/String;
      // 1e8: aload 1
      // 1e9: aload 13
      // 1eb: invokevirtual com/larpclient/b2$v.pixels ()Ljava/nio/ByteBuffer;
      // 1ee: aload 13
      // 1f0: invokevirtual com/larpclient/b2$v.width ()I
      // 1f3: aload 13
      // 1f5: invokevirtual com/larpclient/b2$v.height ()I
      // 1f8: invokevirtual com/larpclient/b2$d.O (Ljava/nio/ByteBuffer;II)Z
      // 1fb: iload 2
      // 1fc: ifne 211
      // 1ff: ifeq 20f
      // 202: aload 0
      // 203: aload 13
      // 205: invokevirtual com/larpclient/b2$v.sequence ()J
      // 208: putfield com/larpclient/b2.w J
      // 20b: iload 2
      // 20c: ifeq 23d
      // 20f: iload 9
      // 211: iload 2
      // 212: ifne 24a
      // 215: ifne 23d
      // 218: bipush 1
      // 219: istore 9
      // 21b: sipush 19251
      // 21e: sipush 19751
      // 221: invokestatic com/larpclient/b2.a (II)Ljava/lang/String;
      // 224: sipush 19233
      // 227: sipush 29588
      // 22a: invokestatic com/larpclient/b2.a (II)Ljava/lang/String;
      // 22d: bipush 1
      // 22e: anewarray 4
      // 231: dup
      // 232: bipush 0
      // 233: getstatic com/larpclient/b2$z.O I
      // 236: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 239: aastore
      // 23a: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 23d: aload 0
      // 23e: getfield com/larpclient/b2.r Ljava/util/concurrent/atomic/AtomicReference;
      // 241: aconst_null
      // 242: aload 13
      // 244: invokevirtual com/larpclient/b2$v.pixels ()Ljava/nio/ByteBuffer;
      // 247: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 24a: pop
      // 24b: goto 261
      // 24e: astore 14
      // 250: aload 0
      // 251: getfield com/larpclient/b2.r Ljava/util/concurrent/atomic/AtomicReference;
      // 254: aconst_null
      // 255: aload 13
      // 257: invokevirtual com/larpclient/b2$v.pixels ()Ljava/nio/ByteBuffer;
      // 25a: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 25d: pop
      // 25e: aload 14
      // 260: athrow
      // 261: iload 2
      // 262: ifeq 014
      // 265: return
      // try (169 -> 183): 268 null
      // try (191 -> 209): 268 null
      // try (218 -> 260): 268 null
      // try (268 -> 269): 268 null
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class d {
      private static  NativeLibrary a;
      private static b2.d.r f;
      private static Pointer r;
      private static volatile Pointer O;
      String Q = "open display";
      Pointer u;
      long R;
      long i;
      long b;
      long Y;
      long t;
      Pointer B;
      Pointer g;
      Pointer I;
      Memory e;
      int K;
      int F;
      int y = Integer.MIN_VALUE;
      int z;
      int E;
      int q;
      boolean G;
      private Integer X;
      private long j;
      private static  String[] c;
      private static  String[] d;

      void D(long var1) {
      Memory var9 = null;
         int var10000 = md.n.n;
         this.x();
         int var3 = var10000;
         this.u = O("XOpenDisplay").invokePointer(new Object[]{null});
         b2.d var7 = this;
         if (var3 == 0) {
            if (this.u == null) {
               throw new md.n("Stream Proof could not reach the X server (is DISPLAY set?)");
            }

            var7 = this;
         }

         O = var7.u;
         int var4 = O("XDefaultScreen").invokeInt(new Object[]{this.u});
         this.R = O("XRootWindow").invokeLong(new Object[]{this.u, var4});
         this.G = System.getenv("WAYLAND_DISPLAY") != null;
         this.Q = "compositor";
         this.t = this.T("_NET_WM_CM_S" + var4);
         this.Y = this.T("_NET_WM_BYPASS_COMPOSITOR");
         if (var3 == 0) {
            if (!this.u()) {
               throw new md.n("Stream Proof needs a compositing desktop on Linux; turn on compositing");
            }

            this.Q = "shape extension";
            this.R();
            this.Q = "ARGB visual";
         }

         Memory var5 = new Memory(64L);
         var5.clear();
         if (var3 == 0) {
            if (O("XMatchVisualInfo").invokeInt(new Object[]{this.u, var4, 32, 4, var5}) == 0) {
               throw new md.n("Stream Proof needs a 32-bit ARGB visual from the X server");
            }

            this.B = var5.getPointer(0L);
         }

         label96: {
            long var8 = var5.getLong(32L);
            if (var3 == 0) {
               if (var8 != 16711680L) {
                  throw new md.n("The X server's ARGB visual has an unexpected channel order");
               }

               var9 = var5;
               if (var3 != 0) {
                  break label96;
               }

               var8 = var5.getLong(40L);
            }

            if (var8 != 65280L) {
               throw new md.n("The X server's ARGB visual has an unexpected channel order");
            }

            var9 = var5;
         }

         if (var3 == 0) {
            if (var9.getLong(48L) != 255L) {
               throw new md.n("The X server's ARGB visual has an unexpected channel order");
            }

            this.Q = "create window";
            this.b = O("XCreateColormap").invokeLong(new Object[]{this.u, this.R, this.B, 0});
            var9 = new Memory(112L);
         }

         Memory var6 = var9;
         var6.clear();
         var6.setLong(8L, 0L);
         var6.setLong(24L, 0L);
         var6.setInt(88L, 1);
         var6.setLong(96L, this.b);
         b2.d var10 = this;
         String var10001 = "XCreateWindow";
         if (var3 == 0) {
            this.i = O(var10001).invokeLong(new Object[]{this.u, this.R, 0, 0, 1, 1, 0, 32, 1, this.B, 8714L, var6});
            if (this.i == 0L) {
               throw new IllegalStateException("XCreateWindow returned no window");
            }

            O("XStoreName").invokeInt(new Object[]{this.u, this.i, b2.J});
            var10 = this;
            var10001 = "input passthrough";
         }

         label98: {
            var10.Q = var10001;
            if (var3 == 0) {
               b2.z.O = 0;
               Function.getFunction("Xext", "XShapeCombineRectangles").invokeVoid(new Object[]{this.u, this.i, 2, 0, 0, null, 0, 0, 0});
               this.W();
               if (b2.z.O != 0) {
                  throw new IllegalStateException("Clearing the overlay's input shape failed (X error " + b2.z.O + ")");
               }

               this.g = O("XCreateGC").invokePointer(new Object[]{this.u, this.i, 0L, null});
               if (var3 != 0) {
                  break label98;
               }
            }

            if (this.g == null) {
               throw new IllegalStateException("XCreateGC failed");
            }

            this.j = var1;
            this.W();
         }

         if (var3 != 0) {
            Module.Z = !Module.Z;
         }
      }

      private void R() {
         Memory var2 = new Memory(4L);
         int var10002 = md.n.n;
         Memory var3 = new Memory(4L);
         int var1 = var10002;
         if (Function.getFunction(a(1748, 31803), "XShapeQueryExtension").invokeInt(new Object[]{this.u, var2, var3}) == 0) {
            throw new md.n("Stream Proof needs the X Shape extension so clicks pass through");
         }

         Memory var6;
         label34: {
            Memory var4 = new Memory(4L);
            Memory var5 = new Memory(4L);
            Function.getFunction("Xext", "XShapeQueryVersion").invokeInt(new Object[]{this.u, var4, var5});
            int var10000 = var4.getInt(0L);
            if (var1 == 0) {
               if (var10000 < 1) {
                  throw new md.n("Stream Proof needs X Shape 1.1 or newer so clicks pass through");
               }

               var6 = var4;
               if (var1 != 0) {
                  break label34;
               }

               var10000 = var4.getInt(0L);
            }

            if (var10000 != 1) {
               return;
            }

            var6 = var5;
         }

         if (var6.getInt(0L) < 1) {
            throw new md.n("Stream Proof needs X Shape 1.1 or newer so clicks pass through");
         }
      }

      boolean u() {
         int var1 = md.n.n;
         long var2;
         int var10000 = (var2 = O(a(1742, 30649)).invokeLong(new Object[]{this.u, this.t}) - 0L) == 0L ? 0 : (var2 < 0L ? -1 : 1);
         if (var1 == 0) {
            ;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      void I(boolean var1) {
         int var2 = md.n.n;
         if (var1) {
            b2.d var10000 = this;
            if (var2 == 0) {
               if (this.X == null) {
                  this.X = 1;
               }

               var10000 = this;
            }

            var10000.p(2);
            gw.C("StreamProof", "Fullscreen game asked to stay composited so the overlay stays transparent");
            if (var2 == 0) {
               return;
            }
         }

         this.X = null;
      }

      private void p(int var1) {
         Memory var2 = new Memory(8L);
         var2.setLong(0L, var1);
         O(a(1779, 19391)).invokeInt(new Object[]{this.u, this.j, this.Y, 6L, 32, 0, var2, 1});
         O("XFlush").invokeInt(new Object[]{this.u});
      }

      void A(int var1, int var2) {
         int var10001 = md.n.n;
         Memory var4 = new Memory(4L);
         Memory var5 = new Memory(4L);
         Memory var6 = new Memory(8L);
         int var3 = var10001;
         b2.z.O = 0;
         int var7 = O(a(1788, 10723)).invokeInt(new Object[]{this.u, this.j, this.R, 0, 0, var4, var5, var6});
         int var10000 = var7;
         if (var3 == 0) {
            if (var7 == 0) {
               return;
            }

            var10000 = b2.z.O;
         }

         if (var3 == 0) {
            if (var10000 != 0) {
               return;
            }

            var10000 = var4.getInt(0L);
         }

         int var8 = var10000;
         int var9 = var5.getInt(0L);
         if (var3 == 0) {
            if (var8 == this.y) {
               if (var3 != 0) {
                  return;
               }

               if (var9 == this.z) {
                  if (var3 != 0) {
                     return;
                  }

                  if (var1 == this.E) {
                     if (var3 != 0) {
                        return;
                     }

                     if (var2 == this.q) {
                        return;
                     }
                  }
               }
            }

            this.y = var8;
            this.z = var9;
            this.E = var1;
            this.q = var2;
            O(a(1770, 20114)).invokeInt(new Object[]{this.u, this.i, this.y, this.z, this.E, this.q});
            O("XFlush").invokeInt(new Object[]{this.u});
         }
      }

      void i() {
         O("XMapRaised").invokeInt(new Object[]{this.u, this.i});
         O("XFlush").invokeInt(new Object[]{this.u});
         gw.C("StreamProof", "Overlay shown at {},{} size {}x{}; hidden content now draws here", this.y, this.z, this.E, this.q);
      }

      void J() {
         O("XUnmapWindow").invokeInt(new Object[]{this.u, this.i});
         O("XFlush").invokeInt(new Object[]{this.u});
      }

      void K() {
         O("XRaiseWindow").invokeInt(new Object[]{this.u, this.i});
         O("XFlush").invokeInt(new Object[]{this.u});
      }

      boolean O(ByteBuffer var1, int var2, int var3) {
         b2.d var5;
         label68: {
            int var4;
            label69: {
               label70: {
                  var4 = md.n.n;
                  var5 = this;
                  label61:
                  if (var4 == 0) {
                     if (this.I != null) {
                        var5 = this;
                        if (var4 != 0) {
                           break label61;
                        }

                        if (this.K == var2) {
                           var5 = this;
                           if (var4 != 0) {
                              break label68;
                           }

                           if (this.F == var3) {
                              break label69;
                           }
                        }
                     }

                     var5 = this;
                     if (var4 != 0) {
                        break label70;
                     }

                     this.G();
                     this.e = new Memory((long)var2 * var3 * 4L);
                     this.I = O("XCreateImage").invokePointer(new Object[]{this.u, this.B, 32, 2, 0, this.e, var2, var3, 32, var2 * 4});
                     var5 = this;
                  }

                  if (var5.I == null) {
                     throw new IllegalStateException("XCreateImage failed for " + var2 + "x" + var3);
                  }

                  var5 = this;
               }

               label72: {
                  Pointer var7 = var5.I;
                  long var10001 = 24L;
                  if (var4 == 0) {
                     if (var5.I.getInt(24L) != 0) {
                        throw new IllegalStateException("X server image layout is not 32-bit little-endian");
                     }

                     var5 = this;
                     if (var4 != 0) {
                        break label72;
                     }

                     var7 = this.I;
                     var10001 = 48L;
                  }

                  if (var7.getInt(var10001) != 32) {
                     throw new IllegalStateException("X server image layout is not 32-bit little-endian");
                  }

                  this.K = var2;
                  var5 = this;
               }

               var5.F = var3;
            }

            MemoryUtil.memCopy(MemoryUtil.memAddress(var1), Pointer.nativeValue(this.e), (long)var2 * var3 * 4L);
            if (var4 != 0) {
               return false;
            }

            b2.z.O = 0;
            O("XPutImage").invokeInt(new Object[]{this.u, this.i, this.g, this.I, 0, 0, 0, 0, var2, var3});
            var5 = this;
         }

         var5.W();
         return b2.z.O == 0;
      }

      void U() {
         Memory var2 = new Memory(192L);
         int var3 = 0;
         int var1 = md.n.n;

         while (var3 < 64) {
            Function var10000 = O("XPending");
            if (var1 == 0) {
               if (var10000.invokeInt(new Object[]{this.u}) <= 0) {
                  break;
               }

               var10000 = O("XNextEvent");
            }

            var10000.invokeInt(new Object[]{this.u, var2});
            var3++;
            if (var1 != 0) {
               break;
            }
         }
      }

      void W() {
         O("XSync").invokeInt(new Object[]{this.u, 0});
      }

      private void G() {
         int var1 = md.n.n;
         b2.d var10000 = this;
         if (var1 == 0) {
            if (this.I != null) {
               Function.getFunction("c", "free").invokeVoid(new Object[]{this.I});
               this.I = null;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.e == null) {
               return;
            }

            this.e.close();
            var10000 = this;
         }

         var10000.e = null;
      }

      void b() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
         //
         // Bytecode:
         // 000: getstatic com/larpclient/md$n.n I
         // 003: istore 1
         // 004: aload 0
         // 005: iload 1
         // 006: ifne 011
         // 009: getfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 00c: ifnonnull 010
         // 00f: return
         // 010: aload 0
         // 011: iload 1
         // 012: ifne 02f
         // 015: getfield com/larpclient/b2$d.X Ljava/lang/Integer;
         // 018: ifnull 026
         // 01b: aload 0
         // 01c: aload 0
         // 01d: getfield com/larpclient/b2$d.X Ljava/lang/Integer;
         // 020: invokevirtual java/lang/Integer.intValue ()I
         // 023: invokevirtual com/larpclient/b2$d.p (I)V
         // 026: aload 0
         // 027: iload 1
         // 028: ifne 058
         // 02b: invokevirtual com/larpclient/b2$d.G ()V
         // 02e: aload 0
         // 02f: getfield com/larpclient/b2$d.g Lcom/sun/jna/Pointer;
         // 032: ifnull 057
         // 035: sipush 1774
         // 038: sipush 17746
         // 03b: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 03e: invokestatic com/larpclient/b2$d.O (Ljava/lang/String;)Lcom/sun/jna/Function;
         // 041: bipush 2
         // 042: anewarray 4
         // 045: dup
         // 046: bipush 0
         // 047: aload 0
         // 048: getfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 04b: aastore
         // 04c: dup
         // 04d: bipush 1
         // 04e: aload 0
         // 04f: getfield com/larpclient/b2$d.g Lcom/sun/jna/Pointer;
         // 052: aastore
         // 053: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
         // 056: pop
         // 057: aload 0
         // 058: iload 1
         // 059: ifne 0af
         // 05c: getfield com/larpclient/b2$d.i J
         // 05f: lconst_0
         // 060: lcmp
         // 061: ifeq 0ae
         // 064: sipush 1733
         // 067: sipush -18853
         // 06a: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 06d: invokestatic com/larpclient/b2$d.O (Ljava/lang/String;)Lcom/sun/jna/Function;
         // 070: bipush 2
         // 071: anewarray 4
         // 074: dup
         // 075: bipush 0
         // 076: aload 0
         // 077: getfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 07a: aastore
         // 07b: dup
         // 07c: bipush 1
         // 07d: aload 0
         // 07e: getfield com/larpclient/b2$d.i J
         // 081: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
         // 084: aastore
         // 085: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
         // 088: pop
         // 089: sipush 1776
         // 08c: sipush -31897
         // 08f: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 092: invokestatic com/larpclient/b2$d.O (Ljava/lang/String;)Lcom/sun/jna/Function;
         // 095: bipush 2
         // 096: anewarray 4
         // 099: dup
         // 09a: bipush 0
         // 09b: aload 0
         // 09c: getfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 09f: aastore
         // 0a0: dup
         // 0a1: bipush 1
         // 0a2: aload 0
         // 0a3: getfield com/larpclient/b2$d.i J
         // 0a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
         // 0a9: aastore
         // 0aa: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
         // 0ad: pop
         // 0ae: aload 0
         // 0af: iload 1
         // 0b0: ifne 104
         // 0b3: getfield com/larpclient/b2$d.b J
         // 0b6: lconst_0
         // 0b7: lcmp
         // 0b8: ifeq 0e0
         // 0bb: sipush 1787
         // 0be: sipush 25892
         // 0c1: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 0c4: invokestatic com/larpclient/b2$d.O (Ljava/lang/String;)Lcom/sun/jna/Function;
         // 0c7: bipush 2
         // 0c8: anewarray 4
         // 0cb: dup
         // 0cc: bipush 0
         // 0cd: aload 0
         // 0ce: getfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 0d1: aastore
         // 0d2: dup
         // 0d3: bipush 1
         // 0d4: aload 0
         // 0d5: getfield com/larpclient/b2$d.b J
         // 0d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
         // 0db: aastore
         // 0dc: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
         // 0df: pop
         // 0e0: aload 0
         // 0e1: invokevirtual com/larpclient/b2$d.W ()V
         // 0e4: sipush 1780
         // 0e7: sipush -6482
         // 0ea: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 0ed: invokestatic com/larpclient/b2$d.O (Ljava/lang/String;)Lcom/sun/jna/Function;
         // 0f0: bipush 1
         // 0f1: anewarray 4
         // 0f4: dup
         // 0f5: bipush 0
         // 0f6: aload 0
         // 0f7: getfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 0fa: aastore
         // 0fb: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
         // 0fe: pop
         // 0ff: aconst_null
         // 100: putstatic com/larpclient/b2$d.O Lcom/sun/jna/Pointer;
         // 103: aload 0
         // 104: aconst_null
         // 105: putfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 108: sipush 1760
         // 10b: sipush -3642
         // 10e: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 111: sipush 1734
         // 114: sipush -12949
         // 117: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 11a: bipush 0
         // 11b: anewarray 4
         // 11e: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
         // 121: goto 1c5
         // 124: astore 2
         // 125: sipush 1760
         // 128: sipush -3642
         // 12b: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 12e: sipush 1743
         // 131: sipush -7443
         // 134: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 137: bipush 1
         // 138: anewarray 4
         // 13b: dup
         // 13c: bipush 0
         // 13d: aload 2
         // 13e: invokevirtual java/lang/Throwable.toString ()Ljava/lang/String;
         // 141: aastore
         // 142: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
         // 145: sipush 1775
         // 148: sipush 2891
         // 14b: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 14e: invokestatic com/larpclient/b2$d.O (Ljava/lang/String;)Lcom/sun/jna/Function;
         // 151: bipush 1
         // 152: anewarray 4
         // 155: dup
         // 156: bipush 0
         // 157: aload 0
         // 158: getfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 15b: aastore
         // 15c: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
         // 15f: pop
         // 160: sipush 1760
         // 163: aconst_null
         // 164: putstatic com/larpclient/b2$d.O Lcom/sun/jna/Pointer;
         // 167: sipush -3642
         // 16a: aload 0
         // 16b: aconst_null
         // 16c: putfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 16f: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 172: sipush 1728
         // 175: sipush -21903
         // 178: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 17b: bipush 0
         // 17c: anewarray 4
         // 17f: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
         // 182: goto 1c5
         // 185: astore 3
         // 186: sipush 1775
         // 189: sipush 2891
         // 18c: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 18f: invokestatic com/larpclient/b2$d.O (Ljava/lang/String;)Lcom/sun/jna/Function;
         // 192: bipush 1
         // 193: anewarray 4
         // 196: dup
         // 197: bipush 0
         // 198: aload 0
         // 199: getfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 19c: aastore
         // 19d: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
         // 1a0: pop
         // 1a1: sipush 1760
         // 1a4: aconst_null
         // 1a5: putstatic com/larpclient/b2$d.O Lcom/sun/jna/Pointer;
         // 1a8: sipush -3642
         // 1ab: aload 0
         // 1ac: aconst_null
         // 1ad: putfield com/larpclient/b2$d.u Lcom/sun/jna/Pointer;
         // 1b0: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 1b3: sipush 1728
         // 1b6: sipush -21903
         // 1b9: invokestatic com/larpclient/b2$d.a (II)Ljava/lang/String;
         // 1bc: bipush 0
         // 1bd: anewarray 4
         // 1c0: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
         // 1c3: aload 3
         // 1c4: athrow
         // 1c5: return
         // try (8 -> 118): 144 java/lang/RuntimeException
         // try (8 -> 118): 144 java/lang/LinkageError
         // try (8 -> 118): 187 null
         // try (144 -> 161): 187 null
      }

      private long T(String var1) {
         return O("XInternAtom").invokeLong(new Object[]{this.u, var1, 0});
      }

      private static Function O(String var0) {
         return a.getFunction(var0);
      }

      private synchronized void x() {
         int var1 = md.n.n;
         b2.d.r var10000 = f;
         if (var1 == 0) {
            if (f != null) {
               return;
            }

            var10000 = (var0, var1x) -> {
               int var2;
               Pointer var10000x;
               Pointer var3 = O;
               var2 = md.n.n;
               var10000x = var3;
               label28:
               if (var2 == 0) {
                  if (var3 != null) {
                     var10000x = var3;
                     if (var2 != 0) {
                        break label28;
                     }

                     if (var3.equals(var0)) {
                        b2.z.O = var1x.getByte(32L) & 255;
                        return 0;
                     }
                  }

                  var10000x = r;
               }

               Pointer var4 = var10000x;
               var10000x = var4;
               if (var2 == 0) {
                  if (var4 == null) {
                     return 0;
                  }

                  var10000x = var4;
               }

               return Function.getFunction(var10000x).invokeInt(new Object[]{var0, var1x});
            };
         }

         f = var10000;
         r = O("XSetErrorHandler").invokePointer(new Object[]{f});
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }

      public interface r extends Callback {
         int m(Pointer var1, Pointer var2);
      }
   }

   private record g(boolean visible, int width, int height, boolean fullscreen) {
   }

   private record v(long sequence, int width, int height, ByteBuffer pixels) {
   }

   private static final class z {
      static volatile int O;
   }
}
