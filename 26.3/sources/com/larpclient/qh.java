package com.larpclient;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import org.lwjgl.system.MemoryUtil;

final class qh implements md {
   static final String v = "larp.streamProof.macSharingNone";
   private static  String h;
   private static  String f;
   private static  String Q;
   private static  String w;
   private static final long H = 0L;
   private static final long j = 0L;
   private static final long S = 1L;
   private static final long i = 2L;
   private static final long l = 64L;
   private static final long c = 256L;
   private static final int m = 8194;
   private static  String[] k;
   private final Pointer g;
   private final Pointer a;
   private final Pointer U;
   private final Pointer s;
   private final boolean J;
   private final int p;
   private final Thread n;
   private final AtomicReference<qh.y> P = new AtomicReference<>();
   private final AtomicReference<ByteBuffer> A = new AtomicReference<>();
   private final AtomicReference<qh.w> B = new AtomicReference<>();
   private volatile boolean D = true;
   private volatile long Y = -1L;
   private volatile String I;
   private double d = Double.NaN;
   private double x;
   private double N;
   private double M;
   private long q = Long.MIN_VALUE;
   private boolean z;
   private static  String[] b;
   private static  String[] e;

   private qh(Pointer var1, Pointer var2, Pointer var3, Pointer var4, boolean var5, int var6) {
      this.g = var1;
      this.a = var2;
      this.U = var3;
      this.s = var4;
      this.J = var5;
      this.p = var6;
      this.n = new Thread(this::E, a(24949, 25225));
      this.n.setDaemon(true);
      this.n.start();
   }

   static qh A(long param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: sipush 25037
      // 003: sipush -20081
      // 006: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 009: astore 3
      // 00a: getstatic com/larpclient/md$n.n I
      // 00d: aconst_null
      // 00e: astore 4
      // 010: istore 2
      // 011: aconst_null
      // 012: astore 5
      // 014: iload 2
      // 015: aconst_null
      // 016: astore 6
      // 018: ifne 055
      // 01b: sipush 25005
      // 01e: sipush 29298
      // 021: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 024: sipush 24976
      // 027: sipush -23128
      // 02a: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 02d: invokestatic com/larpclient/qh.U (Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jna/Function;
      // 030: bipush 0
      // 031: anewarray 4
      // 034: invokevirtual com/sun/jna/Function.invokeInt ([Ljava/lang/Object;)I
      // 037: ifne 04b
      // 03a: new java/lang/IllegalStateException
      // 03d: dup
      // 03e: sipush 25055
      // 041: sipush -15821
      // 044: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 047: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 04a: athrow
      // 04b: sipush 24969
      // 04e: sipush 27799
      // 051: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 054: astore 3
      // 055: lload 0
      // 056: invokestatic com/larpclient/mq.s (J)J
      // 059: lstore 7
      // 05b: lload 7
      // 05d: lconst_0
      // 05e: lcmp
      // 05f: ifne 073
      // 062: new java/lang/IllegalStateException
      // 065: dup
      // 066: sipush 25063
      // 069: sipush -21847
      // 06c: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 06f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 072: athrow
      // 073: new com/sun/jna/Pointer
      // 076: dup
      // 077: lload 7
      // 079: invokespecial com/sun/jna/Pointer.<init> (J)V
      // 07c: astore 9
      // 07e: sipush 24983
      // 081: invokestatic com/larpclient/qh.a ()Lcom/sun/jna/Pointer;
      // 084: astore 4
      // 086: sipush 13231
      // 089: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 08c: astore 3
      // 08d: getstatic com/larpclient/qh.k [Ljava/lang/String;
      // 090: astore 10
      // 092: aload 10
      // 094: arraylength
      // 095: istore 11
      // 097: bipush 0
      // 098: istore 12
      // 09a: iload 12
      // 09c: iload 11
      // 09e: if_icmpge 0c1
      // 0a1: aload 10
      // 0a3: iload 12
      // 0a5: aaload
      // 0a6: astore 13
      // 0a8: sipush 24963
      // 0ab: sipush -13186
      // 0ae: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0b1: aload 13
      // 0b3: iload 2
      // 0b4: ifne 111
      // 0b7: invokestatic com/larpclient/qh.u (Ljava/lang/String;Ljava/lang/String;)V
      // 0ba: iload 2
      // 0bb: iinc 12 1
      // 0be: ifeq 09a
      // 0c1: sipush 25053
      // 0c4: bipush -123
      // 0c6: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0c9: sipush 24947
      // 0cc: sipush 29012
      // 0cf: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0d2: invokestatic com/larpclient/qh.u (Ljava/lang/String;Ljava/lang/String;)V
      // 0d5: sipush 25038
      // 0d8: sipush -14510
      // 0db: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0de: sipush 24945
      // 0e1: sipush 4176
      // 0e4: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0e7: invokestatic com/larpclient/qh.u (Ljava/lang/String;Ljava/lang/String;)V
      // 0ea: sipush 25066
      // 0ed: sipush 416
      // 0f0: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0f3: sipush 25073
      // 0f6: sipush -31554
      // 0f9: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0fc: invokestatic com/larpclient/qh.u (Ljava/lang/String;Ljava/lang/String;)V
      // 0ff: sipush 25000
      // 102: sipush 5126
      // 105: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 108: sipush 25015
      // 10b: sipush -23162
      // 10e: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 111: invokestatic com/larpclient/qh.u (Ljava/lang/String;Ljava/lang/String;)V
      // 114: iload 2
      // 115: sipush 25072
      // 118: sipush -3237
      // 11b: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 11e: astore 3
      // 11f: sipush 25083
      // 122: sipush 4182
      // 125: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 128: invokestatic com/larpclient/qh.j (Ljava/lang/String;)Lcom/sun/jna/Pointer;
      // 12b: sipush 24953
      // 12e: sipush -16176
      // 131: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 134: bipush 0
      // 135: anewarray 4
      // 138: invokestatic com/larpclient/qh.k (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 13b: sipush 25077
      // 13e: sipush -22915
      // 141: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 144: bipush 0
      // 145: anewarray 4
      // 148: invokestatic com/larpclient/qh.k (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 14b: astore 5
      // 14d: ifne 26d
      // 150: aload 5
      // 152: ifnonnull 166
      // 155: new java/lang/IllegalStateException
      // 158: dup
      // 159: sipush 25010
      // 15c: sipush 32445
      // 15f: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 162: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 165: athrow
      // 166: aload 5
      // 168: sipush 24975
      // 16b: sipush 1928
      // 16e: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 171: bipush 1
      // 172: anewarray 4
      // 175: dup
      // 176: bipush 0
      // 177: lconst_0
      // 178: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17b: aastore
      // 17c: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 17f: aload 5
      // 181: sipush 25079
      // 184: sipush -1443
      // 187: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 18a: bipush 1
      // 18b: anewarray 4
      // 18e: dup
      // 18f: bipush 0
      // 190: bipush 0
      // 191: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 194: aastore
      // 195: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 198: aload 5
      // 19a: sipush 24990
      // 19d: sipush 2731
      // 1a0: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 1a3: bipush 1
      // 1a4: anewarray 4
      // 1a7: dup
      // 1a8: bipush 0
      // 1a9: bipush 0
      // 1aa: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1ad: aastore
      // 1ae: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 1b1: aload 5
      // 1b3: sipush 24996
      // 1b6: sipush 10403
      // 1b9: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 1bc: bipush 1
      // 1bd: anewarray 4
      // 1c0: dup
      // 1c1: bipush 0
      // 1c2: sipush 25024
      // 1c5: sipush -29936
      // 1c8: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 1cb: invokestatic com/larpclient/qh.j (Ljava/lang/String;)Lcom/sun/jna/Pointer;
      // 1ce: sipush 25039
      // 1d1: sipush -23634
      // 1d4: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 1d7: bipush 0
      // 1d8: anewarray 4
      // 1db: invokestatic com/larpclient/qh.k (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 1de: aastore
      // 1df: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 1e2: aload 5
      // 1e4: sipush 25027
      // 1e7: sipush 13857
      // 1ea: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 1ed: bipush 1
      // 1ee: anewarray 4
      // 1f1: dup
      // 1f2: bipush 0
      // 1f3: bipush 0
      // 1f4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1f7: aastore
      // 1f8: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 1fb: aload 5
      // 1fd: sipush 25075
      // 200: sipush -24449
      // 203: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 206: bipush 1
      // 207: anewarray 4
      // 20a: dup
      // 20b: bipush 0
      // 20c: bipush 1
      // 20d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 210: aastore
      // 211: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 214: aload 5
      // 216: sipush 25057
      // 219: sipush 23211
      // 21c: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 21f: bipush 1
      // 220: anewarray 4
      // 223: dup
      // 224: bipush 0
      // 225: ldc2_w 320
      // 228: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22b: aastore
      // 22c: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 22f: aload 5
      // 231: sipush 25034
      // 234: sipush 24505
      // 237: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 23a: bipush 1
      // 23b: anewarray 4
      // 23e: dup
      // 23f: bipush 0
      // 240: ldc2_w 2
      // 243: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 246: aastore
      // 247: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 24a: aload 5
      // 24c: sipush 25069
      // 24f: sipush -9389
      // 252: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 255: bipush 1
      // 256: anewarray 4
      // 259: dup
      // 25a: bipush 0
      // 25b: bipush 1
      // 25c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 25f: aastore
      // 260: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 263: sipush 24944
      // 266: sipush -32207
      // 269: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 26c: astore 3
      // 26d: sipush 25082
      // 270: sipush 8820
      // 273: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 276: sipush 25014
      // 279: sipush 15785
      // 27c: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 27f: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 282: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 285: iload 2
      // 286: ifne 28d
      // 289: ifne 290
      // 28c: bipush 1
      // 28d: goto 291
      // 290: bipush 0
      // 291: istore 10
      // 293: iload 2
      // 294: ifne 2b5
      // 297: iload 10
      // 299: ifeq 2fd
      // 29c: aload 5
      // 29e: sipush 24991
      // 2a1: sipush -28365
      // 2a4: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 2a7: bipush 1
      // 2a8: anewarray 4
      // 2ab: dup
      // 2ac: bipush 0
      // 2ad: lconst_0
      // 2ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b1: aastore
      // 2b2: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 2b5: aload 5
      // 2b7: sipush 24966
      // 2ba: sipush -19463
      // 2bd: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 2c0: bipush 0
      // 2c1: anewarray 4
      // 2c4: invokestatic com/larpclient/qh.C (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)J
      // 2c7: lconst_0
      // 2c8: lcmp
      // 2c9: iload 2
      // 2ca: ifne 2d1
      // 2cd: ifne 2d4
      // 2d0: bipush 1
      // 2d1: goto 2d5
      // 2d4: bipush 0
      // 2d5: istore 10
      // 2d7: iload 2
      // 2d8: ifne 32c
      // 2db: iload 10
      // 2dd: ifne 322
      // 2e0: sipush 24985
      // 2e3: sipush -2765
      // 2e6: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 2e9: sipush 24999
      // 2ec: sipush 5562
      // 2ef: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 2f2: bipush 0
      // 2f3: anewarray 4
      // 2f6: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 2f9: iload 2
      // 2fa: ifeq 322
      // 2fd: sipush 25030
      // 300: sipush 7998
      // 303: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 306: sipush 25060
      // 309: sipush 13779
      // 30c: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 30f: bipush 1
      // 310: anewarray 4
      // 313: dup
      // 314: bipush 0
      // 315: sipush 25011
      // 318: sipush 25679
      // 31b: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 31e: aastore
      // 31f: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 322: sipush 25028
      // 325: sipush -27488
      // 328: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 32b: astore 3
      // 32c: aload 5
      // 32e: sipush 25071
      // 331: sipush 7323
      // 334: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 337: bipush 0
      // 338: anewarray 4
      // 33b: invokestatic com/larpclient/qh.k (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 33e: astore 11
      // 340: aload 11
      // 342: iload 2
      // 343: ifne 376
      // 346: ifnonnull 35a
      // 349: new java/lang/IllegalStateException
      // 34c: dup
      // 34d: sipush 25002
      // 350: sipush -7866
      // 353: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 356: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 359: athrow
      // 35a: sipush 25032
      // 35d: sipush -23946
      // 360: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 363: invokestatic com/larpclient/qh.j (Ljava/lang/String;)Lcom/sun/jna/Pointer;
      // 366: sipush 25086
      // 369: sipush -23714
      // 36c: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 36f: bipush 0
      // 370: anewarray 4
      // 373: invokestatic com/larpclient/qh.k (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 376: astore 12
      // 378: iload 2
      // 379: ifne 3c2
      // 37c: aload 12
      // 37e: ifnonnull 392
      // 381: new java/lang/IllegalStateException
      // 384: dup
      // 385: sipush 24946
      // 388: sipush 18657
      // 38b: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 38e: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 391: athrow
      // 392: aload 11
      // 394: sipush 25080
      // 397: sipush -32159
      // 39a: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 39d: bipush 1
      // 39e: anewarray 4
      // 3a1: dup
      // 3a2: bipush 0
      // 3a3: aload 12
      // 3a5: aastore
      // 3a6: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 3a9: aload 11
      // 3ab: sipush 24989
      // 3ae: sipush -28129
      // 3b1: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 3b4: bipush 1
      // 3b5: anewarray 4
      // 3b8: dup
      // 3b9: bipush 0
      // 3ba: bipush 1
      // 3bb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3be: aastore
      // 3bf: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 3c2: sipush 25045
      // 3c5: sipush 6850
      // 3c8: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 3cb: sipush 25016
      // 3ce: sipush 25643
      // 3d1: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 3d4: invokestatic com/larpclient/qh.U (Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jna/Function;
      // 3d7: bipush 0
      // 3d8: anewarray 4
      // 3db: invokevirtual com/sun/jna/Function.invokePointer ([Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 3de: astore 6
      // 3e0: aload 6
      // 3e2: ifnonnull 3f6
      // 3e5: new java/lang/IllegalStateException
      // 3e8: dup
      // 3e9: sipush 25078
      // 3ec: sipush -12415
      // 3ef: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 3f2: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 3f5: athrow
      // 3f6: invokestatic com/larpclient/qh.K ()I
      // 3f9: istore 13
      // 3fb: sipush 25030
      // 3fe: sipush 7998
      // 401: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 404: sipush 25064
      // 407: sipush -27542
      // 40a: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 40d: bipush 3
      // 40e: anewarray 4
      // 411: dup
      // 412: bipush 0
      // 413: sipush 25081
      // 416: sipush -9767
      // 419: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 41c: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 41f: aastore
      // 420: dup
      // 421: bipush 1
      // 422: lload 7
      // 424: invokestatic java/lang/Long.toHexString (J)Ljava/lang/String;
      // 427: aastore
      // 428: dup
      // 429: bipush 2
      // 42a: iload 10
      // 42c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 42f: aastore
      // 430: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 433: new com/larpclient/qh
      // 436: dup
      // 437: aload 9
      // 439: aload 5
      // 43b: aload 12
      // 43d: aload 6
      // 43f: iload 10
      // 441: iload 13
      // 443: invokespecial com/larpclient/qh.<init> (Lcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;ZI)V
      // 446: astore 14
      // 448: aconst_null
      // 449: astore 5
      // 44b: aconst_null
      // 44c: astore 6
      // 44e: aload 14
      // 450: astore 15
      // 452: aload 5
      // 454: iload 2
      // 455: ifne 481
      // 458: ifnull 47f
      // 45b: aload 5
      // 45d: sipush 24997
      // 460: sipush -16001
      // 463: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 466: bipush 0
      // 467: anewarray 4
      // 46a: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 46d: aload 5
      // 46f: sipush 25009
      // 472: sipush -20607
      // 475: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 478: bipush 0
      // 479: anewarray 4
      // 47c: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 47f: aload 6
      // 481: ifnull 4a5
      // 484: sipush 25044
      // 487: sipush -4678
      // 48a: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 48d: sipush 25036
      // 490: sipush 32201
      // 493: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 496: invokestatic com/larpclient/qh.U (Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jna/Function;
      // 499: bipush 1
      // 49a: anewarray 4
      // 49d: dup
      // 49e: bipush 0
      // 49f: aload 6
      // 4a1: aastore
      // 4a2: invokevirtual com/sun/jna/Function.invokeVoid ([Ljava/lang/Object;)V
      // 4a5: aload 4
      // 4a7: iload 2
      // 4a8: ifne 4b0
      // 4ab: ifnull 4b3
      // 4ae: aload 4
      // 4b0: invokestatic com/larpclient/qh.Q (Lcom/sun/jna/Pointer;)V
      // 4b3: aload 15
      // 4b5: getstatic com/larpclient/module/Module.Z Z
      // 4b8: ifeq 4c2
      // 4bb: iinc 2 1
      // 4be: iload 2
      // 4bf: putstatic com/larpclient/md$n.n I
      // 4c2: areturn
      // 4c3: astore 7
      // 4c5: new java/lang/IllegalStateException
      // 4c8: dup
      // 4c9: aload 3
      // 4ca: aload 7
      // 4cc: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 4cf: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "macOS overlay setup failed at stage \u0001: \u0001" ]
      // 4d4: aload 7
      // 4d6: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 4d9: athrow
      // 4da: astore 16
      // 4dc: aload 5
      // 4de: iload 2
      // 4df: ifne 50b
      // 4e2: ifnull 509
      // 4e5: aload 5
      // 4e7: sipush 25059
      // 4ea: sipush 6478
      // 4ed: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 4f0: bipush 0
      // 4f1: anewarray 4
      // 4f4: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 4f7: aload 5
      // 4f9: sipush 25003
      // 4fc: sipush -27240
      // 4ff: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 502: bipush 0
      // 503: anewarray 4
      // 506: invokestatic com/larpclient/qh.v (Lcom/sun/jna/Pointer;Ljava/lang/String;[Ljava/lang/Object;)V
      // 509: aload 6
      // 50b: iload 2
      // 50c: ifne 535
      // 50f: ifnull 533
      // 512: sipush 25044
      // 515: sipush -4678
      // 518: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 51b: sipush 25041
      // 51e: sipush -31388
      // 521: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 524: invokestatic com/larpclient/qh.U (Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jna/Function;
      // 527: bipush 1
      // 528: anewarray 4
      // 52b: dup
      // 52c: bipush 0
      // 52d: aload 6
      // 52f: aastore
      // 530: invokevirtual com/sun/jna/Function.invokeVoid ([Ljava/lang/Object;)V
      // 533: aload 4
      // 535: iload 2
      // 536: ifne 53e
      // 539: ifnull 541
      // 53c: aload 4
      // 53e: invokestatic com/larpclient/qh.Q (Lcom/sun/jna/Pointer;)V
      // 541: aload 16
      // 543: athrow
      // try (14 -> 474): 521 java/lang/RuntimeException
      // try (14 -> 474): 521 java/lang/UnsatisfiedLinkError
      // try (14 -> 474): 531 null
      // try (521 -> 532): 531 null
   }

   @Override
   public boolean excludedFromDisplayCapture() {
      return false;
   }

   @Override
   public String limitedNotice() {
      int var1 = md.n.n;
      qh var10000 = this;
      if (var1 == 0) {
         if (!this.J) {
            return a(24967, 30785);
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.p <= 0) {
            return a(24967, 30785);
         }

         var10000 = this;
      }

      return var10000.p < 15 ? a(25040, 20711) : a(24967, 30785);
   }

   @Override
   public String failure() {
      return this.I;
   }

   @Override
   public long presentedSequence() {
      return this.Y;
   }

   @Override
   public String describe() {
      return "macOS " + System.getProperty(a(25054, 23339)) + (this.J ? a(25026, 21836) : "");
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void place(boolean var1, long var2, int var4, int var5) {
      boolean var21 = false;
      boolean var22 = false;
      com.larpclient.qh var24 = null;
      int var10000 = md.n.n;
      Pointer var7 = a();
      int var6 = var10000;
      boolean var11 = false /* VF: Semaphore variable */;

      try {
         label125: {
            label93: {
               label126: {
                  var11 = true;
                  this.e();
                  qh var20 = this;
                  if (var6 == 0) {
                     if (!t(this.g, a(25056, 13900))) {
                        break label126;
                     }

                     var20 = this;
                  }

                  var21 = t(var20.g, a(25049, 26638));
                  if (var6 != 0) {
                     break label93;
                  }

                  if (!var21) {
                     var21 = true;
                     break label93;
                  }
               }

               var21 = false;
            }

            label127: {
               boolean var8 = var21;
               var22 = var1;
               label116:
               if (var6 == 0) {
                  if (var1) {
                     var22 = var8;
                     if (var6 != 0) {
                        break label116;
                     }

                     if (var8) {
                        this.h();
                        if (var6 != 0) {
                           var11 = false;
                           return;
                        }

                        if (this.z) {
                           var11 = false;
                           break label125;
                        }

                        qh var23 = this;
                        if (var6 == 0) {
                           if (this.Y < var2) {
                              var11 = false;
                              break label125;
                           }

                           v(this.g, a(24995, -6326), this.a, 1L);
                           v(this.a, a(24971, 691), 1L, C(this.g, a(25012, -17264)));
                           var23 = this;
                        }

                        var23.z = true;
                        gw.C(a(25030, 7998), a(24986, -13668), this.d, this.x, this.N, this.M, var4, var5);
                        if (var6 == 0) {
                           var11 = false;
                           break label125;
                        }
                     }
                  }

                  var24 = this;
                  if (var6 != 0) {
                     break label127;
                  }

                  var22 = this.z;
               }

               if (!var22) {
                  var11 = false;
                  break label125;
               }

               var24 = this;
            }

            var24.u();
            var11 = false;
         }
      } finally {
         if (var11) {
            Q(var7);
         }
      }

      Q(var7);
   }

   private void h() {
      int var1;
      double var4;
      double var6;
      double var8;
      double var10;
      double var14;
      double var10001;
      label47: {
         label46: {
            label50: {
               int var10000 = md.n.n;
               double[] var2 = c(this.g);
               var1 = var10000;
               double[] var3 = c(k(this.g, a(25019, 7032)));
               var4 = var2[0] + var3[0];
               var6 = var2[1] + var3[1];
               var8 = var3[2];
               var10 = var3[3];
               var14 = var4;
               if (var1 == 0) {
                  if (var4 != this.d) {
                     break label50;
                  }

                  var14 = var6;
               }

               var10001 = this.x;
               if (var1 != 0) {
                  break label47;
               }

               if (var14 == this.x) {
                  break label46;
               }
            }

            v(this.a, a(25023, -15187), var4, var6);
         }

         var14 = var8;
         var10001 = this.N;
      }

      label34: {
         label33: {
            if (var1 == 0) {
               if (var14 != var10001) {
                  break label33;
               }

               var14 = var10;
               var10001 = this.M;
            }

            if (var14 == var10001) {
               break label34;
            }
         }

         v(this.a, a(25033, -9002), var8, var10);
      }

      this.d = var4;
      this.x = var6;
      this.N = var8;
      this.M = var10;
      long var12 = C(this.g, a(25046, 29784));
      if (var1 == 0) {
         if (var12 == this.q) {
            return;
         }

         this.q = var12;
      }

      v(this.a, a(25021, -5917), var12);
   }

   private void u() {
      v(this.g, a(24948, -12790), this.a);
      v(this.a, a(24978, -1684), Pointer.NULL);
      this.z = false;
   }

   private void e() {
      qh.w var1 = this.B.getAndSet(null);
      if (var1 != null) {
         try {
            Pointer var2 = j(a(25067, 19417));
            v(var2, a(24960, 18287));
            v(var2, a(24973, 4901), true);
            v(this.U, a(24988, -16125), var1.image());
            v(var2, a(24994, -3524));
            this.Y = var1.sequence();
         } finally {
            s(var1.image());
         }
      }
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
            var8 = this.A.getAndSet(null);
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
         var10 = this.P.getAndSet(new qh.y(var1, var3, var4, var8));
      }

      qh.y var9 = (qh.y)var10;
      if (var6 == 0) {
         if (var9 != null) {
            this.A.compareAndSet(null, var9.pixels());
         }

         LockSupport.unpark(this.n);
      }
   }

   private void E() {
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
      // 000: getstatic com/larpclient/md$n.n I
      // 003: bipush 0
      // 004: istore 2
      // 005: istore 1
      // 006: aload 0
      // 007: getfield com/larpclient/qh.D Z
      // 00a: ifeq 201
      // 00d: iload 1
      // 00e: ifne 22f
      // 011: aload 0
      // 012: getfield com/larpclient/qh.P Ljava/util/concurrent/atomic/AtomicReference;
      // 015: aconst_null
      // 016: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 019: checkcast com/larpclient/qh$y
      // 01c: astore 3
      // 01d: aload 3
      // 01e: iload 1
      // 01f: ifne 030
      // 022: ifnonnull 02f
      // 025: ldc2_w 50000000
      // 028: invokestatic java/util/concurrent/locks/LockSupport.parkNanos (J)V
      // 02b: iload 1
      // 02c: ifeq 006
      // 02f: aload 3
      // 030: invokevirtual com/larpclient/qh$y.width ()I
      // 033: i2l
      // 034: aload 3
      // 035: invokevirtual com/larpclient/qh$y.height ()I
      // 038: i2l
      // 039: lmul
      // 03a: ldc2_w 4
      // 03d: lmul
      // 03e: lstore 4
      // 040: sipush 24980
      // 043: sipush 10448
      // 046: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 049: sipush 25035
      // 04c: sipush 26227
      // 04f: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 052: invokestatic com/larpclient/qh.U (Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jna/Function;
      // 055: bipush 3
      // 056: anewarray 4
      // 059: dup
      // 05a: bipush 0
      // 05b: getstatic com/sun/jna/Pointer.NULL Lcom/sun/jna/Pointer;
      // 05e: aastore
      // 05f: dup
      // 060: bipush 1
      // 061: new com/sun/jna/Pointer
      // 064: dup
      // 065: aload 3
      // 066: invokevirtual com/larpclient/qh$y.pixels ()Ljava/nio/ByteBuffer;
      // 069: invokestatic org/lwjgl/system/MemoryUtil.memAddress (Ljava/nio/ByteBuffer;)J
      // 06c: invokespecial com/sun/jna/Pointer.<init> (J)V
      // 06f: aastore
      // 070: dup
      // 071: bipush 2
      // 072: lload 4
      // 074: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 077: aastore
      // 078: invokevirtual com/sun/jna/Function.invokePointer ([Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 07b: astore 6
      // 07d: aload 6
      // 07f: iload 1
      // 080: ifne 0b6
      // 083: ifnonnull 095
      // 086: new java/lang/IllegalStateException
      // 089: dup
      // 08a: lload 4
      // 08c: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "CFDataCreate failed for \u0001 bytes" ]
      // 091: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 094: athrow
      // 095: sipush 25044
      // 098: sipush -4678
      // 09b: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 09e: sipush 25018
      // 0a1: sipush 7915
      // 0a4: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0a7: invokestatic com/larpclient/qh.U (Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jna/Function;
      // 0aa: bipush 1
      // 0ab: anewarray 4
      // 0ae: dup
      // 0af: bipush 0
      // 0b0: aload 6
      // 0b2: aastore
      // 0b3: invokevirtual com/sun/jna/Function.invokePointer ([Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 0b6: astore 7
      // 0b8: aload 6
      // 0ba: iload 1
      // 0bb: ifne 159
      // 0be: invokestatic com/larpclient/qh.s (Lcom/sun/jna/Pointer;)V
      // 0c1: aload 7
      // 0c3: ifnonnull 0d7
      // 0c6: new java/lang/IllegalStateException
      // 0c9: dup
      // 0ca: sipush 24965
      // 0cd: sipush -1096
      // 0d0: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0d3: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0d6: athrow
      // 0d7: sipush 25044
      // 0da: sipush -4678
      // 0dd: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0e0: sipush 25042
      // 0e3: sipush -29537
      // 0e6: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 0e9: invokestatic com/larpclient/qh.U (Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jna/Function;
      // 0ec: bipush 11
      // 0ee: anewarray 4
      // 0f1: dup
      // 0f2: bipush 0
      // 0f3: aload 3
      // 0f4: invokevirtual com/larpclient/qh$y.width ()I
      // 0f7: i2l
      // 0f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fb: aastore
      // 0fc: dup
      // 0fd: bipush 1
      // 0fe: aload 3
      // 0ff: invokevirtual com/larpclient/qh$y.height ()I
      // 102: i2l
      // 103: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 106: aastore
      // 107: dup
      // 108: bipush 2
      // 109: ldc2_w 8
      // 10c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10f: aastore
      // 110: dup
      // 111: bipush 3
      // 112: ldc2_w 32
      // 115: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 118: aastore
      // 119: dup
      // 11a: bipush 4
      // 11b: aload 3
      // 11c: invokevirtual com/larpclient/qh$y.width ()I
      // 11f: i2l
      // 120: ldc2_w 4
      // 123: lmul
      // 124: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 127: aastore
      // 128: dup
      // 129: bipush 5
      // 12a: aload 0
      // 12b: getfield com/larpclient/qh.s Lcom/sun/jna/Pointer;
      // 12e: aastore
      // 12f: dup
      // 130: bipush 6
      // 132: sipush 8194
      // 135: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 138: aastore
      // 139: dup
      // 13a: bipush 7
      // 13c: aload 7
      // 13e: aastore
      // 13f: dup
      // 140: bipush 8
      // 142: getstatic com/sun/jna/Pointer.NULL Lcom/sun/jna/Pointer;
      // 145: aastore
      // 146: dup
      // 147: bipush 9
      // 149: bipush 0
      // 14a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 14d: aastore
      // 14e: dup
      // 14f: bipush 10
      // 151: bipush 0
      // 152: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 155: aastore
      // 156: invokevirtual com/sun/jna/Function.invokePointer ([Ljava/lang/Object;)Lcom/sun/jna/Pointer;
      // 159: astore 8
      // 15b: aload 7
      // 15d: iload 1
      // 15e: ifne 1c5
      // 161: invokestatic com/larpclient/qh.s (Lcom/sun/jna/Pointer;)V
      // 164: aload 8
      // 166: ifnonnull 1b1
      // 169: iload 2
      // 16a: iload 1
      // 16b: ifne 1ac
      // 16e: ifne 1a0
      // 171: bipush 1
      // 172: istore 2
      // 173: sipush 25030
      // 176: sipush 7998
      // 179: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 17c: sipush 25006
      // 17f: sipush 30748
      // 182: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 185: bipush 2
      // 186: anewarray 4
      // 189: dup
      // 18a: bipush 0
      // 18b: aload 3
      // 18c: invokevirtual com/larpclient/qh$y.width ()I
      // 18f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 192: aastore
      // 193: dup
      // 194: bipush 1
      // 195: aload 3
      // 196: invokevirtual com/larpclient/qh$y.height ()I
      // 199: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 19c: aastore
      // 19d: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 1a0: aload 0
      // 1a1: getfield com/larpclient/qh.A Ljava/util/concurrent/atomic/AtomicReference;
      // 1a4: aconst_null
      // 1a5: aload 3
      // 1a6: invokevirtual com/larpclient/qh$y.pixels ()Ljava/nio/ByteBuffer;
      // 1a9: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1ac: pop
      // 1ad: iload 1
      // 1ae: ifeq 006
      // 1b1: aload 0
      // 1b2: getfield com/larpclient/qh.B Ljava/util/concurrent/atomic/AtomicReference;
      // 1b5: new com/larpclient/qh$w
      // 1b8: dup
      // 1b9: aload 3
      // 1ba: invokevirtual com/larpclient/qh$y.sequence ()J
      // 1bd: aload 8
      // 1bf: invokespecial com/larpclient/qh$w.<init> (JLcom/sun/jna/Pointer;)V
      // 1c2: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 1c5: checkcast com/larpclient/qh$w
      // 1c8: astore 9
      // 1ca: iload 1
      // 1cb: ifne 1e8
      // 1ce: aload 9
      // 1d0: ifnull 1db
      // 1d3: aload 9
      // 1d5: invokevirtual com/larpclient/qh$w.image ()Lcom/sun/jna/Pointer;
      // 1d8: invokestatic com/larpclient/qh.s (Lcom/sun/jna/Pointer;)V
      // 1db: aload 0
      // 1dc: getfield com/larpclient/qh.A Ljava/util/concurrent/atomic/AtomicReference;
      // 1df: aconst_null
      // 1e0: aload 3
      // 1e1: invokevirtual com/larpclient/qh$y.pixels ()Ljava/nio/ByteBuffer;
      // 1e4: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1e7: pop
      // 1e8: goto 1fd
      // 1eb: astore 10
      // 1ed: aload 0
      // 1ee: getfield com/larpclient/qh.A Ljava/util/concurrent/atomic/AtomicReference;
      // 1f1: aconst_null
      // 1f2: aload 3
      // 1f3: invokevirtual com/larpclient/qh$y.pixels ()Ljava/nio/ByteBuffer;
      // 1f6: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1f9: pop
      // 1fa: aload 10
      // 1fc: athrow
      // 1fd: iload 1
      // 1fe: ifeq 006
      // 201: goto 22f
      // 204: astore 3
      // 205: sipush 25030
      // 208: aload 0
      // 209: aload 3
      // 20a: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 20d: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 210: aload 3
      // 211: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 214: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001: \u0001" ]
      // 219: putfield com/larpclient/qh.I Ljava/lang/String;
      // 21c: sipush 7998
      // 21f: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 222: sipush 24961
      // 225: sipush -2993
      // 228: invokestatic com/larpclient/qh.a (II)Ljava/lang/String;
      // 22b: aload 3
      // 22c: invokestatic com/larpclient/gw.F (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 22f: return
      // try (23 -> 205): 240 null
      // try (214 -> 232): 240 null
      // try (240 -> 241): 240 null
      // try (4 -> 252): 253 java/lang/Throwable
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() {
      int var10000 = md.n.n;
      this.D = false;
      int var1 = var10000;
      LockSupport.unpark(this.n);

      try {
         this.n.join(500L);
      } catch (InterruptedException var10) {
         Thread.currentThread().interrupt();
      }

      if (this.n.isAlive()) {
         gw.b(a(25030, 7998), a(24972, -21289));
      }

      Pointer var2;
      label202: {
         var2 = a();
         if (var1 == 0) {
            boolean var9 = false /* VF: Semaphore variable */;

            try {
               var9 = true;
               if (this.z) {
                  this.u();
               }

               v(this.U, a(25015, -23162), Pointer.NULL);
               v(this.a, a(25059, 6478));
               if (var1 != 0) {
                  var9 = false;
                  return;
               }

               v(this.a, a(25003, -27240));
               var9 = false;
            } catch (RuntimeException | UnsatisfiedLinkError var11) {
               if (var1 != 0) {
                  var9 = false;
                  return;
               }

               gw.b(a(25030, 7998), a(24954, 6551), var11.toString());
               var9 = false;
               break label202;
            } finally {
               if (var9) {
                  if (var1 == 0) {
                     Q(var2);
                     if (!this.n.isAlive()) {
                        label130: {
                           qh.w var5 = this.B.getAndSet(null);
                           qh.w var19 = var5;
                           if (var1 == 0) {
                              if (var5 == null) {
                                 break label130;
                              }

                              var19 = var5;
                           }

                           s(var19.image());
                        }

                        U(a(25044, -4678), a(25041, -31388)).invokeVoid(new Object[]{this.s});
                     }

                     gw.C(a(25030, 7998), a(24951, -2157));
                  }
               }
            }

            Q(var2);
         }

         if (!this.n.isAlive()) {
            label154: {
               qh.w var13 = this.B.getAndSet(null);
               qh.w var21 = var13;
               if (var1 == 0) {
                  if (var13 == null) {
                     break label154;
                  }

                  var21 = var13;
               }

               s(var21.image());
            }

            U(a(25044, -4678), a(25041, -31388)).invokeVoid(new Object[]{this.s});
         }

         gw.C(a(25030, 7998), a(25087, -12679));
         return;
      }

      Q(var2);
      if (!this.n.isAlive()) {
         label144: {
            qh.w var3 = this.B.getAndSet(null);
            qh.w var20 = var3;
            if (var1 == 0) {
               if (var3 == null) {
                  break label144;
               }

               var20 = var3;
            }

            s(var20.image());
         }

         U(a(25044, -4678), a(25041, -31388)).invokeVoid(new Object[]{this.s});
      }

      gw.C(a(25030, 7998), a(24951, -2157));
   }

   private static Function U(String var0, String var1) {
      return NativeLibrary.getInstance(var0).getFunction(var1);
   }

   private static Pointer j(String var0) {
      int var10000 = md.n.n;
      Pointer var2 = U(a(25013, 1280), a(24964, 6002)).invokePointer(new Object[]{var0});
      int var1 = var10000;
      Pointer var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            throw new IllegalStateException("Objective-C class " + var0 + " is missing");
         }

         var3 = var2;
      }

      return var3;
   }

   private static Pointer I(String var0) {
      return U(a(25013, 1280), a(25025, 24019)).invokePointer(new Object[]{var0});
   }

   private static Object[] p(Pointer var0, String var1, Object[] var2) {
      Object[] var3 = new Object[var2.length + 2];
      var3[0] = var0;
      var3[1] = I(var1);
      System.arraycopy(var2, 0, var3, 2, var2.length);
      return var3;
   }

   private static Pointer k(Pointer var0, String var1, Object... var2) {
      return U(a(25013, 1280), a(25061, 6283)).invokePointer(p(var0, var1, var2));
   }

   private static void v(Pointer var0, String var1, Object... var2) {
      U(a(25013, 1280), a(25050, -26494)).invokeVoid(p(var0, var1, var2));
   }

   private static long C(Pointer var0, String var1, Object... var2) {
      return U(a(25013, 1280), a(25061, 6283)).invokeLong(p(var0, var1, var2));
   }

   private static boolean t(Pointer var0, String var1, Object... var2) {
      int var3 = md.n.n;
      int var10000 = U(a(25013, 1280), a(25061, 6283)).invokeInt(p(var0, var1, var2));
      if (var3 == 0) {
         var10000 = (var10000 & 0xFF) != 0 ? 1 : 0;
      }

      return (boolean)(var10000 != 0);
   }

   private static void u(String var0, String var1) {
      if (!t(j(var0), a(25017, -2444), I(var1))) {
         throw new IllegalStateException(var0 + " does not respond to " + var1);
      }
   }

   private static double[] c(Pointer var0) {
      Pointer var1 = k(j(a(25065, -12806)), a(25076, 14374), a(25070, 2145));
      Pointer var2 = k(var0, a(25001, -13299), var1);
      if (var2 == null) {
         throw new IllegalStateException("frame of 0x" + Long.toHexString(Pointer.nativeValue(var0)) + " is nil");
      }

      Memory var3 = new Memory(32L);

      double[] var4;
      try {
         v(var2, a(24987, -23441), var3, 32L);
         var4 = new double[]{var3.getDouble(0L), var3.getDouble(8L), var3.getDouble(16L), var3.getDouble(24L)};
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
      return var4;
   }

   private static Pointer a() {
      return U(a(24981, -5901), a(25047, -21894)).invokePointer(new Object[0]);
   }

   private static void Q(Pointer var0) {
      U(a(25013, 1280), a(25052, -28178)).invokeVoid(new Object[]{var0});
   }

   private static void s(Pointer var0) {
      U(a(24993, -23448), a(25029, 31099)).invokeVoid(new Object[]{var0});
   }

   private static int K() {
      String var0 = System.getProperty(a(25081, -9767), "");

      try {
         int var1 = var0.indexOf(46);
         return Integer.parseInt(var1 < 0 ? var0 : var0.substring(0, var1));
      } catch (NumberFormatException var2) {
         return 0;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record w(long sequence, Pointer image) {
   }

   private record y(long sequence, int width, int height, ByteBuffer pixels) {
   }
}
