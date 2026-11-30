package com.larpclient;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef.HINSTANCE;
import com.sun.jna.platform.win32.WinDef.HMODULE;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.platform.win32.WinDef.LRESULT;
import com.sun.jna.platform.win32.WinDef.POINT;
import com.sun.jna.platform.win32.WinUser.WNDCLASSEX;
import com.sun.jna.platform.win32.WinUser.WindowProc;
import com.sun.jna.ptr.IntByReference;
import java.lang.ref.Reference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import org.lwjgl.system.MemoryUtil;

final class gp implements md {
   static final int B = 17;
   static final int E = 19041;
   private static  String D;
   private static final int a = Integer.MIN_VALUE;
   private static final int R = 524288;
   private static final int v = 32;
   private static final int d = 128;
   private static final int o = 134217728;
   private static final int p = 4;
   private static final int y = 16;
   private static final int w = 512;
   private static final int r = 0;
   private static final int t = 4;
   private static final int b = 132;
   private static final int c = 33;
   private static final int X = -1;
   private static final int V = 3;
   private static final int h = 2;
   private final HWND Q;
   private final HWND I;
   private final HINSTANCE W;
   private final WindowProc u;
   private final boolean Y;
   private final Thread Z;
   private final AtomicReference<gp.l> P = new AtomicReference<>();
   private final AtomicReference<ByteBuffer> n = new AtomicReference<>();
   private volatile boolean i = true;
   private volatile long S = -1L;
   private volatile int f;
   private volatile int G;
   private volatile String x;
   private int g = Integer.MIN_VALUE;
   private int m;
   private int T;
   private int L;
   private boolean J;
   private static  String[] e;
   private static  String[] j;

   private gp(HWND var1, HWND var2, HINSTANCE var3, WindowProc var4, boolean var5) {
      this.Q = var1;
      this.I = var2;
      this.W = var3;
      this.u = var4;
      this.Y = var5;
      this.Z = new Thread(this::h, "Larp Stream Proof overlay");
      this.Z.setDaemon(true);
      this.Z.start();
   }

   static gp M(long var0) {
      int var18 = 0;
      int var2 = md.n.n;
      if (!Platform.isWindows()) {
         throw new IllegalStateException("Stream Proof needs Windows");
      }

      long var3 = mm.e(var0);
      if (var3 == 0L) {
         throw new IllegalStateException("glfwGetWin32Window returned no HWND for the game window");
      }

      HWND var5;
      HMODULE var6;
      WindowProc var7;
      User32 var10000;
      var5 = new HWND(new Pointer(var3));
      gw.C("StreamProof", "Game window HWND=0x{}", Long.toHexString(var3));
      var6 = Kernel32.INSTANCE.GetModuleHandle(null);
      var7 = (var0x, var1, var2x, var3x) -> {
         int var4 = md.n.n;
         int var10000x = var1;
         if (var4 == 0) {
            if (var1 == 132) {
               return new LRESULT(-1L);
            }

            var10000x = var1;
         }

         return var10000x == 33 ? new LRESULT(3L) : User32.INSTANCE.DefWindowProc(var0x, var1, var2x, var3x);
      };
      WNDCLASSEX var8 = new WNDCLASSEX();
      var8.hInstance = var6;
      var8.lpfnWndProc = var7;
      var8.lpszClassName = "LarpStreamProofOverlay";
      var10000 = User32.INSTANCE;
      label79:
      if (var2 == 0) {
         if (User32.INSTANCE.RegisterClassEx(var8) == null) {
            int var9 = Kernel32.INSTANCE.GetLastError();
            if (var2 == 0) {
               if (var9 != 1410) {
                  throw new IllegalStateException("RegisterClassEx failed, error " + var9);
               }

               var10000 = User32.INSTANCE;
               if (var2 != 0) {
                  break label79;
               }

               User32.INSTANCE.UnregisterClass("LarpStreamProofOverlay", var6);
            }

            if (User32.INSTANCE.RegisterClassEx(var8) == null) {
               throw new IllegalStateException("RegisterClassEx retry failed, error " + Kernel32.INSTANCE.GetLastError());
            }
         }

         var10000 = User32.INSTANCE;
      }

      HWND var15 = var10000.CreateWindowEx(134742176, "LarpStreamProofOverlay", "", Integer.MIN_VALUE, 0, 0, 1, 1, var5, null, var6, null);
      if (var15 == null) {
         int var16 = Kernel32.INSTANCE.GetLastError();
         User32.INSTANCE.UnregisterClass("LarpStreamProofOverlay", var6);
         throw new IllegalStateException("CreateWindowEx failed, error " + var16);
      }

      int var10;
      label68: {
         int var11;
         label86: {
            var10 = 0;
            var11 = c();
            int var17 = var11;
            if (var2 == 0) {
               if (var11 < 19041) {
                  break label86;
               }

               var17 = u("SetWindowDisplayAffinity").invokeInt(new Object[]{var15, 17});
            }

            int var12;
            IntByReference var13;
            label61: {
               label87: {
                  var12 = var17;
                  var13 = new IntByReference();
                  int var14 = u(a(-20015, 32337)).invokeInt(new Object[]{var15, var13});
                  var18 = var12;
                  if (var2 == 0) {
                     if (var12 == 0) {
                        break label87;
                     }

                     var18 = var14;
                  }

                  if (var2 == 0) {
                     if (var18 == 0) {
                        break label87;
                     }

                     var18 = var13.getValue();
                  }

                  if (var2 != 0) {
                     break label61;
                  }

                  if (var18 == 17) {
                     var18 = 1;
                     break label61;
                  }
               }

               var18 = 0;
            }

            var10 = var18;
            if (var10 == 0) {
               gw.b("StreamProof", "Display capture exclusion was refused (set={}, affinity={}, error={}); display capture will show the overlay", var12, var13.getValue(), Kernel32.INSTANCE.GetLastError());
            }

            if (var2 == 0) {
               break label68;
            }
         }

         gw.b("StreamProof", "Windows build {} predates display capture exclusion (needs {}); game and window capture stay clean, display capture will show the overlay", var11, 19041);
      }

      gw.C("StreamProof", "Overlay window created; display capture exclusion={}", Boolean.valueOf((var10 != 0)));
      return com.larpclient.DecompiledValues.bool(new gp(var5, var15, var6, var7, (var10 != 0)));
   }

   @Override
   public boolean excludedFromDisplayCapture() {
      return this.Y;
   }

   @Override
   public String describe() {
      return "Windows build " + c();
   }

   @Override
   public String limitedNotice() {
      return "Game and window capture are hidden; this Windows build cannot hide display capture.";
   }

   @Override
   public String failure() {
      return this.x;
   }

   @Override
   public long presentedSequence() {
      return this.S;
   }

   @Override
   public void place(boolean var1, long var2, int var4, int var5) {
      int var9 = 0;
      gp var8;
      label84: {
         int var6 = md.n.n;
         boolean var10000 = var1;
         if (var6 == 0) {
            label78: {
               if (var1) {
                  var8 = this;
                  if (var6 != 0) {
                     break label78;
                  }

                  if (!this.l()) {
                     label86: {
                        label87: {
                           label88: {
                              label70: {
                                 POINT var7 = new POINT(0, 0);
                                 if (var6 == 0) {
                                    label67: {
                                       u("ClientToScreen").invokeInt(new Object[]{this.Q, var7});
                                       var7.read();
                                       if (var7.x == this.g) {
                                          if (var6 != 0) {
                                             break label67;
                                          }

                                          if (var7.y == this.m) {
                                             if (var6 != 0) {
                                                break label67;
                                             }

                                             if (var4 == this.T) {
                                                var9 = var5;
                                                if (var6 != 0) {
                                                   break label88;
                                                }

                                                if (var5 == this.L) {
                                                   break label70;
                                                }
                                             }
                                          }
                                       }

                                       this.g = var7.x;
                                       this.m = var7.y;
                                       this.T = var4;
                                       this.L = var5;
                                       User32.INSTANCE.SetWindowPos(this.I, null, this.g, this.m, this.T, this.L, 532);
                                    }

                                    this.f = this.T;
                                 }

                                 this.G = this.L;
                              }

                              var8 = this;
                              if (var6 != 0) {
                                 break label87;
                              }

                              var9 = (this.J ? 1 : 0);
                           }

                           if (var9 != 0) {
                              break label86;
                           }

                           var8 = this;
                        }

                        if (var6 == 0) {
                           if (var8.S < var2) {
                              break label86;
                           }

                           User32.INSTANCE.ShowWindow(this.I, 4);
                           var8 = this;
                        }

                        var8.J = true;
                        gw.C("StreamProof", "Overlay shown at {},{} size {}x{}; hidden content now draws here", this.g, this.m, this.T, this.L);
                     }

                     if (var6 == 0) {
                        return;
                     }
                  }
               }

               var8 = this;
            }

            if (var6 != 0) {
               break label84;
            }

            var10000 = var8.J;
         }

         if (!var10000) {
            return;
         }

         User32.INSTANCE.ShowWindow(this.I, 0);
         var8 = this;
      }

      var8.J = false;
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
            var8 = this.n.getAndSet(null);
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
         var10 = this.P.getAndSet(new gp.l(var1, var3, var4, var8));
      }

      gp.l var9 = (gp.l)var10;
      if (var6 == 0) {
         if (var9 != null) {
            this.n.compareAndSet(null, var9.pixels());
         }

         LockSupport.unpark(this.Z);
      }
   }

   private void h() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 2
      // 002: getstatic com/larpclient/md$n.n I
      // 005: aconst_null
      // 006: astore 3
      // 007: istore 1
      // 008: aconst_null
      // 009: astore 4
      // 00b: bipush 0
      // 00c: istore 5
      // 00e: aconst_null
      // 00f: astore 6
      // 011: bipush 0
      // 012: istore 7
      // 014: bipush 0
      // 015: istore 8
      // 017: new com/sun/jna/platform/win32/WinUser$BLENDFUNCTION
      // 01a: dup
      // 01b: invokespecial com/sun/jna/platform/win32/WinUser$BLENDFUNCTION.<init> ()V
      // 01e: astore 9
      // 020: aload 9
      // 022: bipush 0
      // 023: putfield com/sun/jna/platform/win32/WinUser$BLENDFUNCTION.BlendOp B
      // 026: aload 9
      // 028: bipush -1
      // 029: putfield com/sun/jna/platform/win32/WinUser$BLENDFUNCTION.SourceConstantAlpha B
      // 02c: aload 9
      // 02e: bipush 1
      // 02f: putfield com/sun/jna/platform/win32/WinUser$BLENDFUNCTION.AlphaFormat B
      // 032: new com/sun/jna/platform/win32/WinDef$POINT
      // 035: dup
      // 036: bipush 0
      // 037: bipush 0
      // 038: invokespecial com/sun/jna/platform/win32/WinDef$POINT.<init> (II)V
      // 03b: astore 10
      // 03d: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 040: aconst_null
      // 041: invokeinterface com/sun/jna/platform/win32/GDI32.CreateCompatibleDC (Lcom/sun/jna/platform/win32/WinDef$HDC;)Lcom/sun/jna/platform/win32/WinDef$HDC; 2
      // 046: astore 2
      // 047: aload 2
      // 048: ifnonnull 05c
      // 04b: new java/lang/IllegalStateException
      // 04e: dup
      // 04f: sipush -20005
      // 052: sipush -24079
      // 055: invokestatic com/larpclient/gp.a (II)Ljava/lang/String;
      // 058: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 05b: athrow
      // 05c: aload 0
      // 05d: getfield com/larpclient/gp.i Z
      // 060: ifeq 255
      // 063: iload 1
      // 064: ifne 27c
      // 067: aload 0
      // 068: getfield com/larpclient/gp.P Ljava/util/concurrent/atomic/AtomicReference;
      // 06b: aconst_null
      // 06c: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 06f: checkcast com/larpclient/gp$l
      // 072: astore 11
      // 074: aload 11
      // 076: iload 1
      // 077: ifne 089
      // 07a: ifnonnull 087
      // 07d: ldc2_w 50000000
      // 080: invokestatic java/util/concurrent/locks/LockSupport.parkNanos (J)V
      // 083: iload 1
      // 084: ifeq 05c
      // 087: aload 11
      // 089: invokevirtual com/larpclient/gp$l.width ()I
      // 08c: iload 1
      // 08d: ifne 0b4
      // 090: aload 0
      // 091: getfield com/larpclient/gp.f I
      // 094: if_icmpne 0a7
      // 097: aload 11
      // 099: invokevirtual com/larpclient/gp$l.height ()I
      // 09c: iload 1
      // 09d: ifne 0b4
      // 0a0: aload 0
      // 0a1: getfield com/larpclient/gp.G I
      // 0a4: if_icmpeq 0b9
      // 0a7: aload 0
      // 0a8: getfield com/larpclient/gp.n Ljava/util/concurrent/atomic/AtomicReference;
      // 0ab: aconst_null
      // 0ac: aload 11
      // 0ae: invokevirtual com/larpclient/gp$l.pixels ()Ljava/nio/ByteBuffer;
      // 0b1: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0b4: pop
      // 0b5: iload 1
      // 0b6: ifeq 05c
      // 0b9: aload 3
      // 0ba: iload 1
      // 0bb: ifne 0de
      // 0be: ifnull 0dd
      // 0c1: iload 7
      // 0c3: aload 11
      // 0c5: iload 1
      // 0c6: ifne 0d7
      // 0c9: invokevirtual com/larpclient/gp$l.width ()I
      // 0cc: if_icmpne 0dd
      // 0cf: iload 8
      // 0d1: iload 1
      // 0d2: ifne 19c
      // 0d5: aload 11
      // 0d7: invokevirtual com/larpclient/gp$l.height ()I
      // 0da: if_icmpeq 197
      // 0dd: aload 3
      // 0de: iload 1
      // 0df: ifne 0f0
      // 0e2: ifnull 0fd
      // 0e5: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 0e8: aload 2
      // 0e9: aload 4
      // 0eb: invokeinterface com/sun/jna/platform/win32/GDI32.SelectObject (Lcom/sun/jna/platform/win32/WinDef$HDC;Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Lcom/sun/jna/platform/win32/WinNT$HANDLE; 3
      // 0f0: pop
      // 0f1: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 0f4: aload 3
      // 0f5: invokeinterface com/sun/jna/platform/win32/GDI32.DeleteObject (Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Z 2
      // 0fa: pop
      // 0fb: aconst_null
      // 0fc: astore 3
      // 0fd: new com/sun/jna/platform/win32/WinGDI$BITMAPINFO
      // 100: dup
      // 101: invokespecial com/sun/jna/platform/win32/WinGDI$BITMAPINFO.<init> ()V
      // 104: astore 12
      // 106: aload 12
      // 108: getfield com/sun/jna/platform/win32/WinGDI$BITMAPINFO.bmiHeader Lcom/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER;
      // 10b: aload 11
      // 10d: invokevirtual com/larpclient/gp$l.width ()I
      // 110: putfield com/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER.biWidth I
      // 113: aload 12
      // 115: getfield com/sun/jna/platform/win32/WinGDI$BITMAPINFO.bmiHeader Lcom/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER;
      // 118: aload 11
      // 11a: invokevirtual com/larpclient/gp$l.height ()I
      // 11d: ineg
      // 11e: putfield com/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER.biHeight I
      // 121: aload 12
      // 123: getfield com/sun/jna/platform/win32/WinGDI$BITMAPINFO.bmiHeader Lcom/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER;
      // 126: bipush 1
      // 127: putfield com/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER.biPlanes S
      // 12a: aload 12
      // 12c: getfield com/sun/jna/platform/win32/WinGDI$BITMAPINFO.bmiHeader Lcom/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER;
      // 12f: bipush 32
      // 131: putfield com/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER.biBitCount S
      // 134: aload 12
      // 136: getfield com/sun/jna/platform/win32/WinGDI$BITMAPINFO.bmiHeader Lcom/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER;
      // 139: bipush 0
      // 13a: putfield com/sun/jna/platform/win32/WinGDI$BITMAPINFOHEADER.biCompression I
      // 13d: new com/sun/jna/ptr/PointerByReference
      // 140: dup
      // 141: invokespecial com/sun/jna/ptr/PointerByReference.<init> ()V
      // 144: astore 13
      // 146: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 149: iload 1
      // 14a: ifne 180
      // 14d: aload 2
      // 14e: aload 12
      // 150: bipush 0
      // 151: aload 13
      // 153: aconst_null
      // 154: bipush 0
      // 155: invokeinterface com/sun/jna/platform/win32/GDI32.CreateDIBSection (Lcom/sun/jna/platform/win32/WinDef$HDC;Lcom/sun/jna/platform/win32/WinGDI$BITMAPINFO;ILcom/sun/jna/ptr/PointerByReference;Lcom/sun/jna/Pointer;I)Lcom/sun/jna/platform/win32/WinDef$HBITMAP; 7
      // 15a: astore 3
      // 15b: aload 3
      // 15c: ifnonnull 176
      // 15f: new java/lang/IllegalStateException
      // 162: dup
      // 163: aload 11
      // 165: invokevirtual com/larpclient/gp$l.width ()I
      // 168: aload 11
      // 16a: invokevirtual com/larpclient/gp$l.height ()I
      // 16d: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "CreateDIBSection failed for \u0001x\u0001" ]
      // 172: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 175: athrow
      // 176: aload 13
      // 178: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 17b: astore 6
      // 17d: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 180: aload 2
      // 181: aload 3
      // 182: invokeinterface com/sun/jna/platform/win32/GDI32.SelectObject (Lcom/sun/jna/platform/win32/WinDef$HDC;Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Lcom/sun/jna/platform/win32/WinNT$HANDLE; 3
      // 187: astore 4
      // 189: aload 11
      // 18b: invokevirtual com/larpclient/gp$l.width ()I
      // 18e: istore 7
      // 190: aload 11
      // 192: invokevirtual com/larpclient/gp$l.height ()I
      // 195: istore 8
      // 197: aload 11
      // 199: invokevirtual com/larpclient/gp$l.width ()I
      // 19c: i2l
      // 19d: aload 11
      // 19f: invokevirtual com/larpclient/gp$l.height ()I
      // 1a2: i2l
      // 1a3: lmul
      // 1a4: ldc2_w 4
      // 1a7: lmul
      // 1a8: lstore 12
      // 1aa: aload 11
      // 1ac: invokevirtual com/larpclient/gp$l.pixels ()Ljava/nio/ByteBuffer;
      // 1af: invokestatic org/lwjgl/system/MemoryUtil.memAddress (Ljava/nio/ByteBuffer;)J
      // 1b2: aload 6
      // 1b4: invokestatic com/sun/jna/Pointer.nativeValue (Lcom/sun/jna/Pointer;)J
      // 1b7: lload 12
      // 1b9: invokestatic org/lwjgl/system/MemoryUtil.memCopy (JJJ)V
      // 1bc: new com/sun/jna/platform/win32/WinUser$SIZE
      // 1bf: dup
      // 1c0: aload 11
      // 1c2: invokevirtual com/larpclient/gp$l.width ()I
      // 1c5: aload 11
      // 1c7: invokevirtual com/larpclient/gp$l.height ()I
      // 1ca: invokespecial com/sun/jna/platform/win32/WinUser$SIZE.<init> (II)V
      // 1cd: astore 14
      // 1cf: getstatic com/sun/jna/platform/win32/User32.INSTANCE Lcom/sun/jna/platform/win32/User32;
      // 1d2: aload 0
      // 1d3: getfield com/larpclient/gp.I Lcom/sun/jna/platform/win32/WinDef$HWND;
      // 1d6: aconst_null
      // 1d7: aconst_null
      // 1d8: aload 14
      // 1da: aload 2
      // 1db: aload 10
      // 1dd: bipush 0
      // 1de: aload 9
      // 1e0: bipush 2
      // 1e1: invokeinterface com/sun/jna/platform/win32/User32.UpdateLayeredWindow (Lcom/sun/jna/platform/win32/WinDef$HWND;Lcom/sun/jna/platform/win32/WinDef$HDC;Lcom/sun/jna/platform/win32/WinDef$POINT;Lcom/sun/jna/platform/win32/WinUser$SIZE;Lcom/sun/jna/platform/win32/WinDef$HDC;Lcom/sun/jna/platform/win32/WinDef$POINT;ILcom/sun/jna/platform/win32/WinUser$BLENDFUNCTION;I)Z 10
      // 1e6: iload 1
      // 1e7: ifne 1fc
      // 1ea: ifeq 1fa
      // 1ed: aload 0
      // 1ee: aload 11
      // 1f0: invokevirtual com/larpclient/gp$l.sequence ()J
      // 1f3: putfield com/larpclient/gp.S J
      // 1f6: iload 1
      // 1f7: ifeq 22d
      // 1fa: iload 5
      // 1fc: iload 1
      // 1fd: ifne 23a
      // 200: ifne 22d
      // 203: bipush 1
      // 204: istore 5
      // 206: sipush -20025
      // 209: sipush 28459
      // 20c: invokestatic com/larpclient/gp.a (II)Ljava/lang/String;
      // 20f: sipush -20007
      // 212: sipush -1590
      // 215: invokestatic com/larpclient/gp.a (II)Ljava/lang/String;
      // 218: bipush 1
      // 219: anewarray 4
      // 21c: dup
      // 21d: bipush 0
      // 21e: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE Lcom/sun/jna/platform/win32/Kernel32;
      // 221: invokeinterface com/sun/jna/platform/win32/Kernel32.GetLastError ()I 1
      // 226: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 229: aastore
      // 22a: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 22d: aload 0
      // 22e: getfield com/larpclient/gp.n Ljava/util/concurrent/atomic/AtomicReference;
      // 231: aconst_null
      // 232: aload 11
      // 234: invokevirtual com/larpclient/gp$l.pixels ()Ljava/nio/ByteBuffer;
      // 237: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 23a: pop
      // 23b: goto 251
      // 23e: astore 15
      // 240: aload 0
      // 241: getfield com/larpclient/gp.n Ljava/util/concurrent/atomic/AtomicReference;
      // 244: aconst_null
      // 245: aload 11
      // 247: invokevirtual com/larpclient/gp$l.pixels ()Ljava/nio/ByteBuffer;
      // 24a: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 24d: pop
      // 24e: aload 15
      // 250: athrow
      // 251: iload 1
      // 252: ifeq 05c
      // 255: aload 3
      // 256: iload 1
      // 257: ifne 25f
      // 25a: ifnull 27c
      // 25d: aload 4
      // 25f: iload 1
      // 260: ifne 271
      // 263: ifnull 272
      // 266: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 269: aload 2
      // 26a: aload 4
      // 26c: invokeinterface com/sun/jna/platform/win32/GDI32.SelectObject (Lcom/sun/jna/platform/win32/WinDef$HDC;Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Lcom/sun/jna/platform/win32/WinNT$HANDLE; 3
      // 271: pop
      // 272: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 275: aload 3
      // 276: invokeinterface com/sun/jna/platform/win32/GDI32.DeleteObject (Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Z 2
      // 27b: pop
      // 27c: aload 2
      // 27d: ifnull 32e
      // 280: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 283: aload 2
      // 284: invokeinterface com/sun/jna/platform/win32/GDI32.DeleteDC (Lcom/sun/jna/platform/win32/WinDef$HDC;)Z 2
      // 289: pop
      // 28a: goto 32e
      // 28d: astore 11
      // 28f: sipush -20025
      // 292: aload 0
      // 293: aload 11
      // 295: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 298: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 29b: aload 11
      // 29d: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 2a0: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001: \u0001" ]
      // 2a5: putfield com/larpclient/gp.x Ljava/lang/String;
      // 2a8: sipush 28459
      // 2ab: invokestatic com/larpclient/gp.a (II)Ljava/lang/String;
      // 2ae: sipush -20004
      // 2b1: sipush 22411
      // 2b4: invokestatic com/larpclient/gp.a (II)Ljava/lang/String;
      // 2b7: aload 11
      // 2b9: invokestatic com/larpclient/gw.F (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 2bc: aload 3
      // 2bd: iload 1
      // 2be: ifne 2c6
      // 2c1: ifnull 2e3
      // 2c4: aload 4
      // 2c6: iload 1
      // 2c7: ifne 2d8
      // 2ca: ifnull 2d9
      // 2cd: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 2d0: aload 2
      // 2d1: aload 4
      // 2d3: invokeinterface com/sun/jna/platform/win32/GDI32.SelectObject (Lcom/sun/jna/platform/win32/WinDef$HDC;Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Lcom/sun/jna/platform/win32/WinNT$HANDLE; 3
      // 2d8: pop
      // 2d9: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 2dc: aload 3
      // 2dd: invokeinterface com/sun/jna/platform/win32/GDI32.DeleteObject (Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Z 2
      // 2e2: pop
      // 2e3: aload 2
      // 2e4: ifnull 32e
      // 2e7: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 2ea: aload 2
      // 2eb: invokeinterface com/sun/jna/platform/win32/GDI32.DeleteDC (Lcom/sun/jna/platform/win32/WinDef$HDC;)Z 2
      // 2f0: pop
      // 2f1: goto 32e
      // 2f4: astore 16
      // 2f6: aload 3
      // 2f7: iload 1
      // 2f8: ifne 300
      // 2fb: ifnull 31d
      // 2fe: aload 4
      // 300: iload 1
      // 301: ifne 312
      // 304: ifnull 313
      // 307: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 30a: aload 2
      // 30b: aload 4
      // 30d: invokeinterface com/sun/jna/platform/win32/GDI32.SelectObject (Lcom/sun/jna/platform/win32/WinDef$HDC;Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Lcom/sun/jna/platform/win32/WinNT$HANDLE; 3
      // 312: pop
      // 313: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 316: aload 3
      // 317: invokeinterface com/sun/jna/platform/win32/GDI32.DeleteObject (Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Z 2
      // 31c: pop
      // 31d: aload 2
      // 31e: ifnull 32b
      // 321: getstatic com/sun/jna/platform/win32/GDI32.INSTANCE Lcom/sun/jna/platform/win32/GDI32;
      // 324: aload 2
      // 325: invokeinterface com/sun/jna/platform/win32/GDI32.DeleteDC (Lcom/sun/jna/platform/win32/WinDef$HDC;)Z 2
      // 32a: pop
      // 32b: aload 16
      // 32d: athrow
      // 32e: return
      // try (67 -> 81): 263 null
      // try (90 -> 255): 263 null
      // try (263 -> 264): 263 null
      // try (35 -> 275): 299 java/lang/Throwable
      // try (35 -> 275): 340 null
      // try (299 -> 316): 340 null
      // try (340 -> 341): 340 null
   }

   @Override
   public void close() {
      int var10000 = md.n.n;
      this.i = false;
      int var1 = var10000;
      LockSupport.unpark(this.Z);

      try {
         this.Z.join(500L);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      }

      gp var4 = this;
      if (var1 == 0) {
         if (this.Z.isAlive()) {
            gw.b("StreamProof", "Overlay worker did not stop within 500 ms; destroying the window anyway");
         }

         User32.INSTANCE.ShowWindow(this.I, 0);
         User32.INSTANCE.DestroyWindow(this.I);
         User32.INSTANCE.UnregisterClass("LarpStreamProofOverlay", this.W);
         gw.C("StreamProof", "Overlay window destroyed");
         var4 = this;
      }

      Reference.reachabilityFence(var4.u);
   }

   private boolean l() {
      int var1 = md.n.n;
      int var10000 = u(a(-20016, 21575)).invokeInt(new Object[]{this.Q});
      if (var1 == 0) {
         var10000 = var10000 != 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private static Function u(String var0) {
      return Function.getFunction("user32", var0, 63);
   }

   static int c() {
      int var0 = md.n.n;

      try {
         Memory var1 = new Memory(284L);
         var1.clear();
         var1.setInt(0L, 284);
         int var2 = Function.getFunction(a(-20021, 5290), "RtlGetVersion", 63).invokeInt(new Object[]{var1});
         int var10000 = var2;
         if (var0 == 0) {
            var10000 = var2 == 0 ? var1.getInt(12L) : 0;
         }

         return var10000;
      } catch (RuntimeException | UnsatisfiedLinkError var3) {
         gw.b("StreamProof", "Windows build lookup failed: {}", var3.toString());
         return 0;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record l(long sequence, int width, int height, ByteBuffer pixels) {
   }
}
