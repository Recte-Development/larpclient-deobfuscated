package com.larpclient;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Guid.GUID;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;
import java.io.IOException;
import java.time.Instant;
import java.util.Locale;

public final class ka implements a4 {
   private static  String V;
   private static  String h;
   private static  String I;
   private static final long v = 4000000000L;
   private volatile boolean L;
   private boolean W;
   private final mt B;
   private static  String[] a;
   private static  String[] b;

   public ka() {
      this(mt.W());
   }

   public ka(mt var1) {
      this.B = var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public synchronized my read() throws IOException, InterruptedException {
      ka.w var57 = null;
      ka.w var58 = null;
      int var1 = m0.u;
      boolean var10000 = this.L;
      if (var1 == 0) {
         if (this.L) {
            return null;
         }

         var10000 = Platform.isWindows();
      }

      if (var1 == 0) {
         if (!var10000) {
            throw new IOException("Windows media sessions require Windows");
         }

         var10000 = Thread.currentThread().isVirtual();
      }

      if (var1 == 0) {
         if (var10000) {
            throw new IOException("Windows media sessions require the lyrics platform worker");
         }

         var10000 = false;
      }

      boolean var2 = var10000;
      boolean var31 = false /* VF: Semaphore variable */;

      Object var48;
      label577: {
         my var13;
         try {
            label578: {
               ka.w var5;
               label579: {
                  var31 = true;
                  U(((ka.v)null).E("RoInitialize").invokeInt(new Object[]{1}), "initialize WinRT");
                  var2 = true;
                  long var3 = System.nanoTime() + 4000000000L;
                  var5 = this.j();

                  label557: {
                     label556: {
                        try {
                           ka.w var6;
                           label581: {
                              var6 = this.o(var5.d(6, "request media sessions"), var3);

                              label547: {
                                 label546: {
                                    try {
                                       ka.w var7;
                                       label583: {
                                          var7 = var6.d(7, "enumerate media sessions");

                                          label537: {
                                             label536: {
                                                try {
                                                   ka var54 = this;
                                                   if (var1 == 0) {
                                                      if (!this.W) {
                                                         gw.C("WorldLyrics", "Direct Windows media-session reader ready through JNA");
                                                         this.W = true;
                                                      }

                                                      var54 = this;
                                                   }

                                                   ka.w var8 = var54.t(var7);

                                                   label586: {
                                                      label527: {
                                                         try {
                                                            ka.w var55 = var8;
                                                            if (var1 == 0) {
                                                               if (var8 == null) {
                                                                  var48 = null;
                                                                  break label527;
                                                               }

                                                               var55 = this.o(var8.d(7, "request Spotify metadata"), var3);
                                                            }

                                                            ka.w var9 = var55;

                                                            label519: {
                                                               try {
                                                                  ka.w var10 = var8.d(8, "read Spotify timeline");

                                                                  label511: {
                                                                     try {
                                                                        ka.w var11 = var8.d(9, "read Spotify playback");

                                                                        try {
                                                                           this.B();
                                                                           String var56 = var8.q(6, 1024);
                                                                           String var10001 = var9.q(6, 512);
                                                                           String var10002 = var9.q(9, 512);
                                                                           String var10003 = var9.q(10, 512);
                                                                           long var10004 = var10.y(7);
                                                                           long var10005 = var10.y(10);
                                                                           long var10006 = var10.y(11);
                                                                           int var10007 = var11.b(7);
                                                                           if (var1 == 0) {
                                                                              var10007 = var10007 == 4 ? 1 : 0;
                                                                           }

                                                                           my var12 = G(
                                                                              var56,
                                                                              var10001,
                                                                              var10002,
                                                                              var10003,
                                                                              var10004,
                                                                              var10005,
                                                                              var10006,
                                                                              (var10007 != 0),
                                                                              Instant.now(),
                                                                              System.nanoTime()
                                                                           );
                                                                           var13 = this.L ? null : var12;
                                                                        } catch (Throwable var39) {
                                                                           if (var1 == 0 && var11 != null) {
                                                                              try {
                                                                                 var11.close();
                                                                              } catch (Throwable var38) {
                                                                                 var39.addSuppressed(var38);
                                                                              }
                                                                           }

                                                                           throw var39;
                                                                        }

                                                                        var57 = var11;
                                                                        if (var1 != 0) {
                                                                           break label511;
                                                                        }

                                                                        if (var11 != null) {
                                                                           var11.close();
                                                                        }
                                                                     } catch (Throwable var40) {
                                                                        if (var1 == 0 && var10 != null) {
                                                                           try {
                                                                              var10.close();
                                                                           } catch (Throwable var37) {
                                                                              var40.addSuppressed(var37);
                                                                           }
                                                                        }

                                                                        throw var40;
                                                                     }

                                                                     var57 = var10;
                                                                  }

                                                                  if (var1 != 0) {
                                                                     break label519;
                                                                  }

                                                                  if (var57 != null) {
                                                                     var10.close();
                                                                  }
                                                               } catch (Throwable var41) {
                                                                  if (var1 == 0 && var9 != null) {
                                                                     try {
                                                                        var9.close();
                                                                     } catch (Throwable var36) {
                                                                        var41.addSuppressed(var36);
                                                                     }
                                                                  }

                                                                  throw var41;
                                                               }

                                                               var57 = var9;
                                                            }

                                                            if (var1 != 0) {
                                                               break label586;
                                                            }

                                                            if (var57 != null) {
                                                               var9.close();
                                                            }
                                                         } catch (Throwable var42) {
                                                            if (var1 == 0 && var8 != null) {
                                                               try {
                                                                  var8.close();
                                                               } catch (Throwable var35) {
                                                                  var42.addSuppressed(var35);
                                                               }
                                                            }

                                                            throw var42;
                                                         }

                                                         var57 = var8;
                                                         break label586;
                                                      }

                                                      var58 = var8;
                                                      if (var1 != 0) {
                                                         break label537;
                                                      }

                                                      if (var8 != null) {
                                                         var8.close();
                                                      }
                                                      break label536;
                                                   }

                                                   if (var1 != 0) {
                                                      break label583;
                                                   }

                                                   if (var57 != null) {
                                                      var8.close();
                                                   }
                                                } catch (Throwable var43) {
                                                   if (var1 == 0 && var7 != null) {
                                                      try {
                                                         var7.close();
                                                      } catch (Throwable var34) {
                                                         var43.addSuppressed(var34);
                                                      }
                                                   }

                                                   throw var43;
                                                }

                                                var57 = var7;
                                                break label583;
                                             }

                                             var58 = var7;
                                          }

                                          if (var1 != 0) {
                                             break label547;
                                          }

                                          if (var58 != null) {
                                             var7.close();
                                          }
                                          break label546;
                                       }

                                       if (var1 != 0) {
                                          break label581;
                                       }

                                       if (var57 != null) {
                                          var7.close();
                                       }
                                    } catch (Throwable var44) {
                                       if (var1 == 0 && var6 != null) {
                                          try {
                                             var6.close();
                                          } catch (Throwable var33) {
                                             var44.addSuppressed(var33);
                                          }
                                       }

                                       throw var44;
                                    }

                                    var57 = var6;
                                    break label581;
                                 }

                                 var58 = var6;
                              }

                              if (var1 != 0) {
                                 break label557;
                              }

                              if (var58 != null) {
                                 var6.close();
                              }
                              break label556;
                           }

                           if (var1 != 0) {
                              break label579;
                           }

                           if (var57 != null) {
                              var6.close();
                           }
                        } catch (Throwable var45) {
                           if (var1 == 0 && var5 != null) {
                              try {
                                 var5.close();
                              } catch (Throwable var32) {
                                 var45.addSuppressed(var32);
                              }
                           }

                           throw var45;
                        }

                        var57 = var5;
                        break label579;
                     }

                     var58 = var5;
                  }

                  if (var1 == 0) {
                     if (var58 == null) {
                        var31 = false;
                        break label577;
                     }

                     var58 = var5;
                  }

                  var58.close();
                  var31 = false;
                  break label577;
               }

               if (var1 == 0) {
                  if (var57 == null) {
                     var31 = false;
                     break label578;
                  }

                  var57 = var5;
               }

               var57.close();
               var31 = false;
            }
         } catch (LinkageError | RuntimeException var46) {
            throw new IOException("Windows Spotify media access failed; re-enable WorldLyrics to retry", var46);
         } finally {
            if (var31) {
               if (var2) {
                  ((ka.v)null).E("RoUninitialize").invokeVoid(new Object[0]);
               }
            }
         }

         if (var2) {
            ((ka.v)null).E("RoUninitialize").invokeVoid(new Object[0]);
         }

         return var13;
      }

      if (var2) {
         ((ka.v)null).E("RoUninitialize").invokeVoid(new Object[0]);
      }

      return (my)var48;
   }

   private void B() throws IOException, InterruptedException {
      int var1 = m0.u;
      boolean var10000 = Thread.currentThread().isInterrupted();
      if (var1 == 0) {
         if (var10000) {
            throw new InterruptedException("Spotify reader interrupted");
         }

         var10000 = this.L;
      }

      if (var10000) {
         throw new IOException("Windows Spotify reader stopped");
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private ka.w j() throws IOException {
      PointerByReference var1 = new PointerByReference();
      GUID var2 = new GUID("2050C4EE-11A0-57DE-AED7-C97C70338245");
      var2.write();
      Memory var3 = new Memory(("Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager".length() + 1L) * 2L);

      ka.w var5;
      try {
         var3.setWideString(0L, "Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager");
         PointerByReference var4 = new PointerByReference();
         U(((ka.v)null).E(a(-5779, 687)).invokeInt(new Object[]{var3, "Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager".length(), var4}), "create media class name");
         boolean var10 = false /* VF: Semaphore variable */;

         short var10000;
         short var10001;
         try {
            var10 = true;
            U(((ka.v)null).E("RoGetActivationFactory").invokeInt(new Object[]{var4.getValue(), var2.getPointer(), var1}), "activate media sessions");
            var10000 = -5770;
            var5 = new ka.w(var1.getValue());
            var10001 = -32146;
            var10 = false;
         } finally {
            if (var10) {
               ((ka.v)null).E(a(-5811, -31224)).invokeInt(new Object[]{var4.getValue()});
            }
         }

         ((ka.v)null).E(a(var10000, var10001)).invokeInt(new Object[]{var4.getValue()});
      } catch (Throwable var13) {
         try {
            var3.close();
         } catch (Throwable var11) {
            var13.addSuppressed(var11);
         }

         throw var13;
      }

      var3.close();
      return var5;
   }

   private ka.w t(ka.w param1) throws IOException, InterruptedException {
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
      // 000: getstatic com/larpclient/m0.u I
      // 003: aconst_null
      // 004: astore 3
      // 005: istore 2
      // 006: aload 1
      // 007: bipush 7
      // 009: invokevirtual com/larpclient/ka$w.b (I)I
      // 00c: istore 4
      // 00e: iload 4
      // 010: iload 2
      // 011: ifne 019
      // 014: iflt 023
      // 017: iload 4
      // 019: iload 2
      // 01a: ifne 035
      // 01d: sipush 256
      // 020: if_icmple 034
      // 023: new java/io/IOException
      // 026: dup
      // 027: sipush -5763
      // 02a: sipush 3148
      // 02d: invokestatic com/larpclient/ka.a (II)Ljava/lang/String;
      // 030: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 033: athrow
      // 034: bipush 0
      // 035: istore 5
      // 037: iload 5
      // 039: iload 4
      // 03b: if_icmpge 150
      // 03e: aload 0
      // 03f: invokevirtual com/larpclient/ka.B ()V
      // 042: aload 1
      // 043: iload 2
      // 044: ifne 151
      // 047: bipush 6
      // 049: sipush -5761
      // 04c: sipush 32020
      // 04f: invokestatic com/larpclient/ka.a (II)Ljava/lang/String;
      // 052: bipush 1
      // 053: anewarray 4
      // 056: dup
      // 057: bipush 0
      // 058: iload 5
      // 05a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05d: aastore
      // 05e: invokevirtual com/larpclient/ka$w.d (ILjava/lang/String;[Ljava/lang/Object;)Lcom/larpclient/ka$w;
      // 061: astore 6
      // 063: aload 0
      // 064: getfield com/larpclient/ka.B Lcom/larpclient/mt;
      // 067: bipush 1
      // 068: anewarray 162
      // 06b: dup
      // 06c: bipush 0
      // 06d: aload 6
      // 06f: bipush 6
      // 071: sipush 1024
      // 074: invokevirtual com/larpclient/ka$w.q (II)Ljava/lang/String;
      // 077: aastore
      // 078: invokevirtual com/larpclient/mt.z ([Ljava/lang/String;)Z
      // 07b: ifne 090
      // 07e: aload 6
      // 080: iload 2
      // 081: ifne 089
      // 084: ifnull 149
      // 087: aload 6
      // 089: invokevirtual com/larpclient/ka$w.close ()V
      // 08c: iload 2
      // 08d: ifeq 149
      // 090: aload 6
      // 092: bipush 9
      // 094: sipush -5813
      // 097: sipush -187
      // 09a: invokestatic com/larpclient/ka.a (II)Ljava/lang/String;
      // 09d: bipush 0
      // 09e: anewarray 4
      // 0a1: invokevirtual com/larpclient/ka$w.d (ILjava/lang/String;[Ljava/lang/Object;)Lcom/larpclient/ka$w;
      // 0a4: astore 8
      // 0a6: aload 8
      // 0a8: bipush 7
      // 0aa: invokevirtual com/larpclient/ka$w.b (I)I
      // 0ad: iload 2
      // 0ae: ifne 0b6
      // 0b1: bipush 4
      // 0b2: if_icmpne 0b9
      // 0b5: bipush 1
      // 0b6: goto 0ba
      // 0b9: bipush 0
      // 0ba: istore 7
      // 0bc: aload 8
      // 0be: iload 2
      // 0bf: ifne 0ed
      // 0c2: ifnull 0ec
      // 0c5: aload 8
      // 0c7: invokevirtual com/larpclient/ka$w.close ()V
      // 0ca: goto 0ec
      // 0cd: astore 9
      // 0cf: iload 2
      // 0d0: ifne 0dd
      // 0d3: aload 8
      // 0d5: ifnull 0e9
      // 0d8: aload 8
      // 0da: invokevirtual com/larpclient/ka$w.close ()V
      // 0dd: goto 0e9
      // 0e0: astore 10
      // 0e2: aload 9
      // 0e4: aload 10
      // 0e6: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0e9: aload 9
      // 0eb: athrow
      // 0ec: aload 3
      // 0ed: iload 2
      // 0ee: ifne 0fa
      // 0f1: ifnull 0f9
      // 0f4: iload 7
      // 0f6: ifeq 125
      // 0f9: aload 3
      // 0fa: iload 2
      // 0fb: ifne 107
      // 0fe: ifnull 105
      // 101: aload 3
      // 102: invokevirtual com/larpclient/ka$w.close ()V
      // 105: aload 6
      // 107: iload 2
      // 108: ifne 127
      // 10b: astore 3
      // 10c: aconst_null
      // 10d: astore 6
      // 10f: iload 7
      // 111: ifeq 125
      // 114: aload 6
      // 116: iload 2
      // 117: ifne 11f
      // 11a: ifnull 150
      // 11d: aload 6
      // 11f: invokevirtual com/larpclient/ka$w.close ()V
      // 122: goto 150
      // 125: aload 6
      // 127: iload 2
      // 128: ifne 130
      // 12b: ifnull 149
      // 12e: aload 6
      // 130: invokevirtual com/larpclient/ka$w.close ()V
      // 133: goto 149
      // 136: astore 11
      // 138: aload 6
      // 13a: iload 2
      // 13b: ifne 143
      // 13e: ifnull 146
      // 141: aload 6
      // 143: invokevirtual com/larpclient/ka$w.close ()V
      // 146: aload 11
      // 148: athrow
      // 149: iinc 5 1
      // 14c: iload 2
      // 14d: ifeq 037
      // 150: aload 3
      // 151: astore 5
      // 153: aconst_null
      // 154: astore 3
      // 155: aload 5
      // 157: astore 6
      // 159: aload 3
      // 15a: iload 2
      // 15b: ifne 162
      // 15e: ifnull 165
      // 161: aload 3
      // 162: invokevirtual com/larpclient/ka$w.close ()V
      // 165: aload 6
      // 167: areturn
      // 168: astore 12
      // 16a: aload 3
      // 16b: iload 2
      // 16c: ifne 173
      // 16f: ifnull 176
      // 172: aload 3
      // 173: invokevirtual com/larpclient/ka$w.close ()V
      // 176: aload 12
      // 178: athrow
      // try (77 -> 88): 95 java/lang/Throwable
      // try (100 -> 102): 103 java/lang/Throwable
      // try (47 -> 60): 143 null
      // try (68 -> 129): 143 null
      // try (143 -> 144): 143 null
      // try (4 -> 161): 169 null
      // try (169 -> 170): 169 null
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   ka.w o(ka.w var1, long var2) throws IOException, InterruptedException {
      int var26 = 0;
      long var27 = 0;
      ka.w var5 = var1;
      int var4 = m0.u;

      ka.w var22;
      ka.w var29;
      label283: {
         try {
            ka.w var6 = var1.z("00000036-0000-0000-C000-000000000046");

            label273: {
               try {
                  int var7 = 0;

                  while (true) {
                     boolean var16 = false /* VF: Semaphore variable */;

                     try {
                        int var8;
                        label257: {
                           var16 = true;
                           this.B();
                           var8 = var6.b(7);
                           if (var8 != 0) {
                              var26 = 1;
                              if (var4 != 0) {
                                 break label257;
                              }
                           } else {
                              var26 = 0;
                           }

                           var7 = var26;
                           var26 = var8;
                        }

                        if (var4 == 0) {
                           if (var26 == 1) {
                              var22 = var1.d(8, "complete media request");
                              var16 = false;
                              break;
                           }

                           var26 = var8;
                        }

                        if (var4 == 0) {
                           if (var26 == 2) {
                              throw new IOException("Windows Spotify media request cancelled");
                           }

                           var26 = var8;
                        }

                        if (var4 == 0) {
                           if (var26 == 3) {
                              int var9 = var6.b(8);
                              throw new IOException("Windows Spotify media request failed (" + U(var9) + ")");
                           }

                           var26 = var8;
                        }

                        label290: {
                           if (var4 == 0) {
                              if (var26 != 0) {
                                 throw new IOException("Invalid Windows media request state");
                              }

                              var27 = System.nanoTime();
                              if (var4 != 0) {
                                 break label290;
                              }

                              long var30;
                              var26 = (var30 = var27 - var2 - 0L) == 0L ? 0 : (var30 < 0L ? -1 : 1);
                           }

                           if (var26 >= 0) {
                              throw new IOException("Windows Spotify media request timed out; re-enable WorldLyrics to retry");
                           }

                           var27 = 10L;
                        }

                        Thread.sleep(var27);
                     } finally {
                        if (var16) {
                           int var10000 = var7;
                           if (var4 == 0) {
                              if (var7 == 0) {
                                 var6.T(9);
                              }

                              var10000 = var7;
                           }

                           label228:
                           if (var4 == 0) {
                              byte var10001;
                              label226: {
                                 if (var10000 == 0) {
                                    var29 = var6;
                                    var10001 = 7;
                                    if (var4 != 0) {
                                       break label226;
                                    }

                                    if (var6.b(7) == 0) {
                                       break label228;
                                    }
                                 }

                                 var29 = var6;
                                 var10001 = 10;
                              }

                              var29.T(var10001);
                           }
                        }
                     }
                  }

                  int var28 = var7;
                  if (var4 == 0) {
                     if (var7 == 0) {
                        var6.T(9);
                     }

                     var28 = var7;
                  }

                  label269:
                  if (var4 == 0) {
                     if (var28 == 0) {
                        var29 = var6;
                        if (var4 != 0) {
                           break label273;
                        }

                        if (var6.b(7) == 0) {
                           break label269;
                        }
                     }

                     var6.T(10);
                  }
               } catch (Throwable var20) {
                  if (var4 == 0 && var6 != null) {
                     try {
                        var6.close();
                     } catch (Throwable var18) {
                        var20.addSuppressed(var18);
                     }
                  }

                  throw var20;
               }

               var29 = var6;
            }

            if (var4 != 0) {
               break label283;
            }

            if (var29 != null) {
               var6.close();
            }
         } catch (Throwable var21) {
            if (var4 == 0 && var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var17) {
                  var21.addSuppressed(var17);
               }
            }

            throw var21;
         }

         var29 = var5;
      }

      if (var4 == 0) {
         if (var29 != null) {
            var5.close();
         }

         var29 = var22;
      }

      return var29;
   }

   static my G(String var0, String var1, String var2, String var3, long var4, long var6, long var8, boolean var10, Instant var11, long var12) {
      int var14 = m0.u;
      String var10000 = var1;
      if (var14 == 0) {
         if (var1.isBlank()) {
            return null;
         }

         var10000 = var2;
      }

      if (!var10000.isBlank()) {
         double var15 = Math.max(0.0, var4 / 1.0E7);
         double var17 = var6 / 1.0E7;
         if (var10) {
            double var19 = var11.getEpochSecond() + var11.getNano() / 1.0E9;
            var17 += Math.max(0.0, var19 - (var8 / 1.0E7 - 1.16444736E10));
         }

         double var10001 = var15;
         if (var14 == 0) {
            var10001 = var15 > 0.0 ? Math.min(var15, var17) : var17;
         }

         var17 = Math.max(0.0, var10001);
         return new my(var0, var1, var2, var3, var15, var17, var10, var12);
      } else {
         return null;
      }
   }

   @Override
   public void close() {
      this.L = true;
   }

   private static String U(int var0) {
      return String.format(Locale.ROOT, "0x%08X", var0);
   }

   static void U(int var0, String var1) throws IOException {
      if (var0 < 0) {
         throw new IOException("Windows Spotify: " + var1 + " failed (" + U(var0) + "); re-enable WorldLyrics to retry");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class v {
      private static  NativeLibrary x;

      static Function E(String var0) {
         return x.getFunction(var0, 63);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   static final class w implements AutoCloseable {
      private Pointer v;
      private static  String[] a;
      private static  String[] b;

      w(Pointer var1) throws IOException {
         int var2 = m0.u;
         super();
         if (var2 == 0) {
            if (var1 == null) {
               throw new IOException("Windows media API returned a missing interface");
            }

            this.v = var1;
         }
      }

      int T(int var1, Object... var2) {
         if (this.v == null) {
            throw new IllegalStateException("Released Windows media interface");
         }

         Object[] var3 = new Object[var2.length + 1];
         var3[0] = this.v;
         System.arraycopy(var2, 0, var3, 1, var2.length);
         Pointer var4 = this.v.getPointer(0L).getPointer((long)var1 * Native.POINTER_SIZE);
         return Function.getFunction(var4, 63).invokeInt(var3);
      }

      ka.w d(int var1, String var2, Object... var3) throws IOException {
         PointerByReference var4 = new PointerByReference();
         Object[] var5 = new Object[var3.length + 1];
         System.arraycopy(var3, 0, var5, 0, var3.length);
         var5[var3.length] = var4;
         ka.U(this.T(var1, var5), var2);
         return new ka.w(var4.getValue());
      }

      ka.w z(String var1) throws IOException {
         GUID var2 = new GUID(var1);
         var2.write();
         return this.d(0, "query media request status", var2.getPointer());
      }

      int b(int var1) throws IOException {
         IntByReference var2 = new IntByReference();
         ka.U(this.T(var1, var2), "read media value");
         return var2.getValue();
      }

      long y(int var1) throws IOException {
         LongByReference var2 = new LongByReference();
         ka.U(this.T(var1, var2), "read media time");
         return var2.getValue();
      }

      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      String q(int var1, int var2) throws IOException {
      int var19 = 0;
      int var20 = 0;
         int var10000 = m0.u;
         PointerByReference var4 = new PointerByReference();
         ka.U(this.T(var1, var4), "read media text");
         int var3 = var10000;
         Pointer var5 = var4.getValue();
         boolean var12 = false /* VF: Semaphore variable */;

         String var14;
         short var21;
         label75: {
            try {
               var12 = true;
               IntByReference var6 = new IntByReference();
               Pointer var7 = ((ka.v)null).E("WindowsGetStringRawBuffer").invokePointer(new Object[]{var5, var6});
               int var8 = var6.getValue();
               var10000 = var8;
               if (var3 == 0) {
                  if (var8 < 0) {
                     throw new IOException("Oversized Windows media metadata");
                  }

                  var10000 = var8;
               }

               if (var3 == 0) {
                  if (var10000 > var2) {
                     throw new IOException("Oversized Windows media metadata");
                  }

                  var10000 = var8;
               }

               if (var10000 == 0) {
                  var14 = "";
                  var20 = 15264;
                  var21 = -31202;
                  var12 = false;
                  break label75;
               }

               if (var7 == null) {
                  throw new IOException("Missing Windows media text buffer");
               }

               var14 = new String(var7.getCharArray(0L, var8));
               var19 = 15277;
               var21 = -8321;
               var12 = false;
            } finally {
               if (var12) {
                  ((ka.v)null).E(a(15277, -8321)).invokeInt(new Object[]{var5});
               }
            }

            ((ka.v)null).E(a(var19, var21)).invokeInt(new Object[]{var5});
            return var14;
         }

         ((ka.v)null).E(a(var20, var21)).invokeInt(new Object[]{var5});
         return var14;
      }

      @Override
      public void close() {
         int var1 = m0.u;
         ka.w var10000 = this;
         if (var1 == 0) {
            if (this.v == null) {
               return;
            }

            this.T(2);
            var10000 = this;
         }

         var10000.v = null;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
