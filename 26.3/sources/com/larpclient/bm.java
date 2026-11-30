package com.larpclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larp.updater.StrictJson;
import com.larpclient.module.Module;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Properties;
import java.util.Map.Entry;
import java.util.stream.Stream;

public final class bm {
   private static final int W = 131072;
   private final Path c;
   private final Path a;
   private final Path D;
   private final Path B;
   private final List<Module> i;
   private final JsonObject w;
   private String T = a(9869, -16009);
   private JsonObject u = new JsonObject();
   private JsonObject m;
   private JsonObject g = new JsonObject();
   private kz A = new kz();
   private boolean p;
   private boolean L;
   private static  String[] b;
   private static  String[] d;

   public bm(Path var1, List<Module> var2) {
      this.c = var1.toAbsolutePath().normalize();
      this.a = this.c.resolve(a(9879, 8439));
      this.D = this.c.resolve(a(9874, 14957));
      this.B = this.c.resolve(a(9889, 17248));
      this.i = List.copyOf(var2);
      this.w = this.k();
      this.w.getAsJsonObject(a(9886, -23930)).addProperty(a(9865, -14385), -1381654);
      this.m = this.w.deepCopy();
   }

   public static int k(Path param0, Path param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/kz.z I
      // 003: aload 0
      // 004: invokeinterface java/nio/file/Path.toAbsolutePath ()Ljava/nio/file/Path; 1
      // 009: invokeinterface java/nio/file/Path.normalize ()Ljava/nio/file/Path; 1
      // 00e: astore 3
      // 00f: aload 1
      // 010: invokeinterface java/nio/file/Path.toAbsolutePath ()Ljava/nio/file/Path; 1
      // 015: invokeinterface java/nio/file/Path.normalize ()Ljava/nio/file/Path; 1
      // 01a: astore 4
      // 01c: istore 2
      // 01d: aload 3
      // 01e: bipush 1
      // 01f: anewarray 136
      // 022: dup
      // 023: bipush 0
      // 024: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 027: aastore
      // 028: invokestatic java/nio/file/Files.exists (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 02b: iload 2
      // 02c: ifne 049
      // 02f: ifne 048
      // 032: aload 4
      // 034: iload 2
      // 035: ifne 05a
      // 038: bipush 1
      // 039: anewarray 136
      // 03c: dup
      // 03d: bipush 0
      // 03e: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 041: aastore
      // 042: invokestatic java/nio/file/Files.isDirectory (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 045: ifne 04a
      // 048: bipush -1
      // 049: ireturn
      // 04a: aload 4
      // 04c: sipush 9915
      // 04f: sipush 27850
      // 052: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 055: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 05a: astore 5
      // 05c: aload 4
      // 05e: sipush 9917
      // 061: sipush 14717
      // 064: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 067: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 06c: astore 6
      // 06e: aload 5
      // 070: bipush 1
      // 071: anewarray 136
      // 074: dup
      // 075: bipush 0
      // 076: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 079: aastore
      // 07a: invokestatic java/nio/file/Files.isDirectory (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 07d: istore 7
      // 07f: aload 6
      // 081: bipush 1
      // 082: anewarray 136
      // 085: dup
      // 086: bipush 0
      // 087: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 08a: aastore
      // 08b: invokestatic java/nio/file/Files.isRegularFile (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 08e: istore 8
      // 090: iload 7
      // 092: iload 2
      // 093: ifne 09b
      // 096: ifne 0a4
      // 099: iload 8
      // 09b: iload 2
      // 09c: ifne 0a3
      // 09f: ifne 0a4
      // 0a2: bipush -1
      // 0a3: ireturn
      // 0a4: aconst_null
      // 0a5: astore 9
      // 0a7: aload 3
      // 0a8: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 0ad: bipush 0
      // 0ae: anewarray 157
      // 0b1: invokestatic java/nio/file/Files.createDirectories (Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
      // 0b4: pop
      // 0b5: aload 3
      // 0b6: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 0bb: aload 3
      // 0bc: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 0c1: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0c4: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001.import-" ]
      // 0c9: bipush 0
      // 0ca: anewarray 157
      // 0cd: invokestatic java/nio/file/Files.createTempDirectory (Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
      // 0d0: astore 9
      // 0d2: aload 9
      // 0d4: sipush 9915
      // 0d7: sipush 27850
      // 0da: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 0dd: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 0e2: astore 10
      // 0e4: aload 10
      // 0e6: bipush 0
      // 0e7: anewarray 157
      // 0ea: invokestatic java/nio/file/Files.createDirectory (Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
      // 0ed: pop
      // 0ee: new java/util/TreeSet
      // 0f1: dup
      // 0f2: invokespecial java/util/TreeSet.<init> ()V
      // 0f5: astore 11
      // 0f7: bipush 0
      // 0f8: istore 12
      // 0fa: iload 7
      // 0fc: ifeq 20f
      // 0ff: aload 5
      // 101: invokestatic java/nio/file/Files.list (Ljava/nio/file/Path;)Ljava/util/stream/Stream;
      // 104: astore 13
      // 106: aload 13
      // 108: invokeinterface java/util/stream/Stream.sorted ()Ljava/util/stream/Stream; 1
      // 10d: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 112: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 117: astore 14
      // 119: aload 14
      // 11b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 120: ifeq 1db
      // 123: aload 14
      // 125: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 12a: checkcast java/nio/file/Path
      // 12d: astore 15
      // 12f: aload 15
      // 131: iload 2
      // 132: ifne 21f
      // 135: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 13a: invokeinterface java/nio/file/Path.toString ()Ljava/lang/String; 1
      // 13f: astore 16
      // 141: aload 16
      // 143: iload 2
      // 144: ifne 171
      // 147: sipush 9964
      // 14a: sipush -24732
      // 14d: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 150: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 153: ifne 159
      // 156: goto 119
      // 159: aload 16
      // 15b: bipush 0
      // 15c: aload 16
      // 15e: invokevirtual java/lang/String.length ()I
      // 161: sipush 9883
      // 164: sipush -32490
      // 167: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 16a: invokevirtual java/lang/String.length ()I
      // 16d: isub
      // 16e: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 171: astore 17
      // 173: iload 2
      // 174: ifne 1b7
      // 177: aload 11
      // 179: invokevirtual java/util/TreeSet.size ()I
      // 17c: sipush 256
      // 17f: if_icmpge 1b4
      // 182: aload 17
      // 184: invokestatic com/larpclient/bm.w (Ljava/lang/String;)Z
      // 187: iload 2
      // 188: ifne 1a1
      // 18b: ifeq 1b4
      // 18e: aload 15
      // 190: iload 2
      // 191: ifne 1aa
      // 194: bipush 1
      // 195: anewarray 136
      // 198: dup
      // 199: bipush 0
      // 19a: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 19d: aastore
      // 19e: invokestatic java/nio/file/Files.isRegularFile (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 1a1: ifeq 1b4
      // 1a4: aload 15
      // 1a6: iload 2
      // 1a7: ifne 1c4
      // 1aa: invokestatic java/nio/file/Files.size (Ljava/nio/file/Path;)J
      // 1ad: ldc2_w 131072
      // 1b0: lcmp
      // 1b1: ifle 1bb
      // 1b4: iinc 12 1
      // 1b7: iload 2
      // 1b8: ifeq 119
      // 1bb: aload 10
      // 1bd: aload 16
      // 1bf: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 1c4: aload 15
      // 1c6: ldc 131072
      // 1c8: invokestatic com/larpclient/bm.e (Ljava/nio/file/Path;I)[B
      // 1cb: bipush 1
      // 1cc: invokestatic com/larpclient/bm.u (Ljava/nio/file/Path;[BZ)V
      // 1cf: iload 2
      // 1d0: aload 11
      // 1d2: aload 17
      // 1d4: invokevirtual java/util/TreeSet.add (Ljava/lang/Object;)Z
      // 1d7: pop
      // 1d8: ifeq 119
      // 1db: aload 13
      // 1dd: iload 2
      // 1de: ifne 1e6
      // 1e1: ifnull 20f
      // 1e4: aload 13
      // 1e6: invokeinterface java/util/stream/Stream.close ()V 1
      // 1eb: goto 20f
      // 1ee: astore 14
      // 1f0: iload 2
      // 1f1: ifne 200
      // 1f4: aload 13
      // 1f6: ifnull 20c
      // 1f9: aload 13
      // 1fb: invokeinterface java/util/stream/Stream.close ()V 1
      // 200: goto 20c
      // 203: astore 15
      // 205: aload 14
      // 207: aload 15
      // 209: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 20c: aload 14
      // 20e: athrow
      // 20f: aload 4
      // 211: sipush 9884
      // 214: sipush -22042
      // 217: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 21a: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 21f: astore 13
      // 221: aload 13
      // 223: bipush 1
      // 224: anewarray 136
      // 227: dup
      // 228: bipush 0
      // 229: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 22c: aastore
      // 22d: invokestatic java/nio/file/Files.isRegularFile (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 230: iload 2
      // 231: ifne 289
      // 234: ifeq 288
      // 237: aload 13
      // 239: invokestatic java/nio/file/Files.size (Ljava/nio/file/Path;)J
      // 23c: ldc2_w 128
      // 23f: lcmp
      // 240: iload 2
      // 241: ifne 289
      // 244: ifgt 288
      // 247: new java/lang/String
      // 24a: dup
      // 24b: aload 13
      // 24d: sipush 128
      // 250: invokestatic com/larpclient/bm.e (Ljava/nio/file/Path;I)[B
      // 253: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 256: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 259: invokevirtual java/lang/String.strip ()Ljava/lang/String;
      // 25c: astore 14
      // 25e: aload 11
      // 260: aload 14
      // 262: invokevirtual java/util/TreeSet.contains (Ljava/lang/Object;)Z
      // 265: iload 2
      // 266: ifne 289
      // 269: ifeq 288
      // 26c: aload 9
      // 26e: sipush 9884
      // 271: sipush -22042
      // 274: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 277: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 27c: aload 14
      // 27e: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 281: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 284: bipush 1
      // 285: invokestatic com/larpclient/bm.u (Ljava/nio/file/Path;[BZ)V
      // 288: bipush 0
      // 289: istore 14
      // 28b: iload 2
      // 28c: ifne 2d3
      // 28f: iload 8
      // 291: ifeq 2c2
      // 294: aload 6
      // 296: iload 2
      // 297: ifne 2d2
      // 29a: invokestatic java/nio/file/Files.size (Ljava/nio/file/Path;)J
      // 29d: ldc2_w 131072
      // 2a0: lcmp
      // 2a1: ifgt 2c2
      // 2a4: aload 9
      // 2a6: sipush 9917
      // 2a9: sipush 14717
      // 2ac: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 2af: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 2b4: aload 6
      // 2b6: ldc 131072
      // 2b8: invokestatic com/larpclient/bm.e (Ljava/nio/file/Path;I)[B
      // 2bb: bipush 1
      // 2bc: invokestatic com/larpclient/bm.u (Ljava/nio/file/Path;[BZ)V
      // 2bf: bipush 1
      // 2c0: istore 14
      // 2c2: aload 9
      // 2c4: aload 3
      // 2c5: bipush 1
      // 2c6: anewarray 285
      // 2c9: dup
      // 2ca: bipush 0
      // 2cb: getstatic java/nio/file/StandardCopyOption.ATOMIC_MOVE Ljava/nio/file/StandardCopyOption;
      // 2ce: aastore
      // 2cf: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // 2d2: pop
      // 2d3: goto 305
      // 2d6: astore 15
      // 2d8: sipush 9880
      // 2db: sipush 32096
      // 2de: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 2e1: sipush 9901
      // 2e4: sipush 30855
      // 2e7: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 2ea: bipush 0
      // 2eb: anewarray 4
      // 2ee: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 2f1: bipush -1
      // 2f2: istore 16
      // 2f4: aload 9
      // 2f6: iload 2
      // 2f7: ifne 2ff
      // 2fa: ifnull 302
      // 2fd: aload 9
      // 2ff: invokestatic com/larpclient/bm.E (Ljava/nio/file/Path;)V
      // 302: iload 16
      // 304: ireturn
      // 305: aconst_null
      // 306: astore 9
      // 308: sipush 9880
      // 30b: sipush 32096
      // 30e: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 311: sipush 9902
      // 314: sipush -30454
      // 317: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 31a: bipush 5
      // 31b: anewarray 4
      // 31e: dup
      // 31f: bipush 0
      // 320: aload 11
      // 322: invokevirtual java/util/TreeSet.size ()I
      // 325: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 328: aastore
      // 329: dup
      // 32a: bipush 1
      // 32b: iload 14
      // 32d: ifeq 33c
      // 330: sipush 9919
      // 333: sipush -17151
      // 336: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 339: goto 33f
      // 33c: ldc_w ""
      // 33f: aastore
      // 340: dup
      // 341: bipush 2
      // 342: aload 4
      // 344: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 349: aastore
      // 34a: dup
      // 34b: bipush 3
      // 34c: aload 3
      // 34d: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 352: aastore
      // 353: dup
      // 354: bipush 4
      // 355: iload 12
      // 357: iload 2
      // 358: ifne 360
      // 35b: ifle 368
      // 35e: iload 12
      // 360: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ " (\u0001 left behind: invalid name or over 128 KiB)" ]
      // 365: goto 36b
      // 368: ldc_w ""
      // 36b: aastore
      // 36c: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 36f: aload 11
      // 371: invokevirtual java/util/TreeSet.size ()I
      // 374: istore 15
      // 376: aload 9
      // 378: iload 2
      // 379: ifne 381
      // 37c: ifnull 384
      // 37f: aload 9
      // 381: invokestatic com/larpclient/bm.E (Ljava/nio/file/Path;)V
      // 384: iload 15
      // 386: ireturn
      // 387: astore 10
      // 389: sipush 9880
      // 38c: sipush 32096
      // 38f: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 392: sipush 9905
      // 395: sipush -4666
      // 398: invokestatic com/larpclient/bm.a (II)Ljava/lang/String;
      // 39b: aload 10
      // 39d: invokestatic com/larpclient/gw.F (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 3a0: bipush -1
      // 3a1: istore 11
      // 3a3: aload 9
      // 3a5: iload 2
      // 3a6: ifne 3ae
      // 3a9: ifnull 3b1
      // 3ac: aload 9
      // 3ae: invokestatic com/larpclient/bm.E (Ljava/nio/file/Path;)V
      // 3b1: iload 11
      // 3b3: ireturn
      // 3b4: astore 18
      // 3b6: aload 9
      // 3b8: iload 2
      // 3b9: ifne 3c1
      // 3bc: ifnull 3c4
      // 3bf: aload 9
      // 3c1: invokestatic com/larpclient/bm.E (Ljava/nio/file/Path;)V
      // 3c4: aload 18
      // 3c6: athrow
      // try (114 -> 198): 205 java/lang/Throwable
      // try (210 -> 212): 213 java/lang/Throwable
      // try (293 -> 303): 304 java/nio/file/FileAlreadyExistsException
      // try (76 -> 316): 383 java/io/IOException
      // try (76 -> 316): 383 java/lang/RuntimeException
      // try (324 -> 375): 383 java/io/IOException
      // try (324 -> 375): 383 java/lang/RuntimeException
      // try (76 -> 316): 402 null
      // try (324 -> 375): 402 null
      // try (383 -> 394): 402 null
      // try (402 -> 403): 402 null
   }

   private static void E(Path var0) {
      int var1 = kz.z;

      try {
         Stream var2 = Files.walk(var0);

         try {
            for (Path var4 : var2.sorted(Comparator.reverseOrder()).toList()) {
               if (var1 != 0) {
                  return;
               }

               Path var10000 = var4;
               if (var1 == 0) {
                  if (!var4.startsWith(var0)) {
                     throw new IOException(a(9860, -12645));
                  }

                  var10000 = var4;
               }

               Files.deleteIfExists(var10000);
               if (var1 != 0) {
                  break;
               }
            }
         } catch (Throwable var6) {
            if (var1 == 0 && var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         Stream var8 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return;
            }

            var8 = var2;
         }

         var8.close();
      } catch (IOException | RuntimeException var7) {
         gw.b(a(9966, 14601), "An unfinished client import folder could not be removed: " + var0.getFileName());
      }
   }

   public synchronized void R() {
      bm var9 = null;
      int var10000 = kz.z;
      this.L$V();
      int var1 = var10000;

      try {
         label57: {
            this.W();
            bm var7 = this;
            if (var1 == 0) {
               if (Files.exists(this.D, LinkOption.NOFOLLOW_LINKS)) {
                  String var2 = new String(e(this.D, 128), StandardCharsets.UTF_8).strip();
                  this.T = T(var2);
               }

               var7 = this;
            }

            label54: {
               Path var6 = var7.J(this.T);
               boolean var8 = Files.exists(var6, LinkOption.NOFOLLOW_LINKS);
               if (var1 == 0) {
                  if (var8) {
                     this.s(p(var6));
                     if (var1 == 0) {
                        break label57;
                     }
                  }

                  var9 = this;
                  if (var1 != 0) {
                     break label54;
                  }

                  var8 = this.T.equals(a(9861, 5054));
               }

               if (!var8) {
                  throw new IOException(a(9955, 30764));
               }

               this.H();
               var9 = this;
            }

            var9.E();
            if (var1 != 0) {
               throw new IOException(a(9955, 30764));
            }
         }
      } catch (IOException | RuntimeException var5) {
         this.p = true;
         gw.F(a(9880, 32096), a(9866, -14267), var5);

         try {
            this.X();
         } catch (IOException var4) {
            gw.F(a(9880, 32096), a(9899, -8676), var4);
         }
      }

      aq.d = this.A.m;
      k8.E = this.A.Zu;
      this.O();
   }

   private void O() {
      bm var2 = null;
      int var1 = kz.z;
      kz var10000 = this.A;
      if (var1 == 0) {
         label17: {
            if (this.A.O.I().get(a(9864, -27841)).getAsBoolean()) {
               var2 = this;
               if (var1 != 0) {
                  break label17;
               }

               if (this.A.U.n().get(a(9867, -19045)).getAsBoolean()) {
                  this.A.O = new qp();
                  this.A.U = new g();
                  this.p();
                  gw.b(a(9881, -10501), a(9891, 12578));
               }
            }

            this.A.O.W(this.i, this.T, this::p);
            var2 = this;
         }

         var10000 = var2.A;
      }

      var10000.U.x(this.i, this.T, this::p);
   }

   private boolean p() {
      try {
         this.D();
         return true;
      } catch (IOException var2) {
         gw.F(a(9880, 32096), a(9965, 6074), var2);
         return false;
      }
   }

   private void w() throws IOException {
      try {
         this.A.O.U(this.i, this::p);
         this.A.U.Y(this.i, this::p);
      } catch (IllegalStateException var2) {
         throw new IOException(a(9918, -25517), var2);
      }
   }

   public synchronized void E() throws IOException {
      int var1 = kz.z;
      bm var10000 = this;
      if (var1 == 0) {
         this.W();
         if (this.p) {
            this.X();
            return;
         }

         var10000 = this;
      }

      JsonObject var2 = var10000.J();
      u(this.J(this.T), p(var2), false);
      this.u = var2;
      this.m = this.k();
   }

   public synchronized void a(String var1) throws IOException {
      this.W();
      u(this.J(var1), p(this.J()), true);
   }

   public synchronized JsonObject c(String var1) throws IOException {
      this.W();
      return p(this.J(var1));
   }

   public synchronized boolean Z(String var1) {
      return Files.exists(this.J(var1), LinkOption.NOFOLLOW_LINKS);
   }

   public synchronized void C(String var1, boolean var2) throws IOException {
      int var10000 = kz.z;
      this.W();
      int var3 = var10000;
      Path var4 = this.J(var1);
      byte[] var10001 = p(this.J());
      boolean var10002 = var2;
      if (var3 == 0) {
         var10002 = !var2;
      }

      u(var4, var10001, var10002);
   }

   public synchronized void g(String var1, String var2) throws IOException {
      this.W();
      u(this.J(var2), p(this.c(var1)), true);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public synchronized void v(String var1, String var2) throws IOException {
      int var3;
      Path var4;
      Path var5;
      label66: {
         Path var10;
         label69: {
            label70: {
               int var10000 = kz.z;
               this.W();
               var4 = this.J(var1);
               var3 = var10000;
               var5 = this.J(var2);
               if (var3 == 0) {
                  if (var1.equals(var2)) {
                     return;
                  }

                  if (var3 != 0) {
                     break label70;
                  }

                  e(var4, 131072);
               }

               if (Files.isSymbolicLink(var5)) {
                  throw new IOException(a(9887, 7587));
               }

               var10 = var5;
               if (var3 != 0) {
                  break label69;
               }

               Files.createLink(var5, var4);
            }

            try {
               if (!this.T.equals(var1)) {
                  break label66;
               }

               var10 = this.D;
            } catch (IOException var9) {
               Files.deleteIfExists(var5);
               throw var9;
            }
         }

         try {
            u(var10, var2.getBytes(StandardCharsets.UTF_8), false);
         } catch (IOException var7) {
            Files.deleteIfExists(var5);
            throw var7;
         }
      }

      try {
         Files.delete(var4);
      } catch (IOException var8) {
         if (var3 == 0) {
            if (this.T.equals(var1)) {
               u(this.D, var1.getBytes(StandardCharsets.UTF_8), false);
            }

            Files.deleteIfExists(var5);
         }

         throw var8;
      }

      bm var11 = this;
      if (var3 == 0) {
         if (this.T.equals(var1)) {
            this.T = var2;
         }

         this.A.Y(var1, var2);
         var11 = this;
      }

      var11.p();
   }

   public synchronized void r(String var1) throws IOException {
      int var2 = kz.z;
      bm var10000 = this;
      if (var2 == 0) {
         if (this.T.equals(var1)) {
            throw new IOException(a(9876, -10656));
         }

         this.W();
         var10000 = this;
      }

      Path var3 = var10000.J(var1);
      e(var3, 131072);
      Files.delete(var3);
      this.A.G(var1);
      this.p();
   }

   public synchronized void x() throws IOException {
      this.w();
      JsonObject var1 = this.k();
      JsonObject var2 = this.u;
      JsonObject var3 = this.m;
      int var4 = mk.W;

      try {
         this.s(this.w.deepCopy());
         this.E();
      } catch (IOException | RuntimeException var6) {
         this.r(var1);
         m1.j(var1.getAsJsonObject(a(9886, -23930)));
         W = var4;
         this.u = var2;
         this.m = var3;
         throw var6;
      }
   }

   public synchronized void R(String var1, JsonObject var2, boolean var3) throws IOException {
      int var10000 = kz.z;
      this.W();
      int var4 = var10000;
      Path var5 = this.J(var1);
      byte[] var10001 = p(h7.d(var2));
      boolean var10002 = var3;
      if (var4 == 0) {
         var10002 = !var3;
      }

      u(var5, var10001, var10002);
   }

   public synchronized void o(String var1) throws IOException {
      this.W();
      String var2 = T(var1);
      JsonObject var3 = p(this.J(var2));
      this.w();
      JsonObject var4 = this.k();
      JsonObject var5 = this.u;
      JsonObject var6 = this.m;
      int var7 = mk.W;

      try {
         this.s(var3);
         u(this.D, var2.getBytes(StandardCharsets.UTF_8), false);
      } catch (IOException | RuntimeException var11) {
         try {
            this.r(var4);
            m1.j(var4.getAsJsonObject(a(9903, 3156)));
         } catch (RuntimeException var10) {
            var11.addSuppressed(var10);
         }

         W = var7;
         this.u = var5;
         this.m = var6;
         throw new IOException(a(9868, -16888), var11);
      }

      this.T = var2;
      this.p = false;
   }

   public synchronized List<String> G() {
      int var1 = kz.z;

      try {
         this.W();
         Stream var2 = Files.list(this.a);

         List var3;
         try {
            var3 = var2.filter(var0 -> Files.isRegularFile(var0, LinkOption.NOFOLLOW_LINKS))
               .map(var0 -> var0.getFileName().toString())
               .filter(var0 -> var0.endsWith(a(9883, -32490)))
               .map(var0 -> var0.substring(0, var0.length() - 5))
               .filter(bm::w)
               .sorted()
               .toList();
         } catch (Throwable var6) {
            if (var1 == 0 && var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         Stream var10000 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return var3;
            }

            var10000 = var2;
         }

         var10000.close();
         return var3;
      } catch (IOException var7) {
         gw.F(a(9880, 32096), a(9913, -20244), var7);
         return List.of();
      }
   }

   public synchronized String x$String() {
      return this.T;
   }

   public synchronized w G$w() {
      return this.A.x;
   }

   public synchronized boolean i() {
      return this.A.h;
   }

   public synchronized boolean L() {
      return this.A.a;
   }

   public synchronized kz I() {
      return this.A;
   }

   public synchronized int g() {
      return mk.W;
   }

   public synchronized boolean t(String var1) {
      return this.A.G(var1);
   }

   public synchronized void m(String var1, boolean var2) {
      int var3 = kz.z;
      String var10000 = var1;
      if (var3 == 0) {
         if (var1 == null) {
            throw new IllegalArgumentException(a(9914, -19053));
         }

         var10000 = var1;
      }

      if (var10000.matches(a(9909, -21507))) {
         this.A.i(var1, var2);
      } else {
         throw new IllegalArgumentException(a(9914, -19053));
      }
   }

   public synchronized void T() throws IOException {
      this.D();
   }

   public synchronized void z(Module var1, com.larpclient.module.p<?> var2, int var3) throws IOException {
      int var4 = kz.z;
      List var10000 = this.i;
      if (var4 == 0) {
         if (!this.i.contains(var1)) {
            throw new IllegalArgumentException(a(9906, 13985));
         }

         var10000 = var1.getSettings();
      }

      if (var10000.contains(var2)) {
         w var5 = this.A.x.J();

         try {
            this.A.x.v(var1, var2, var3);
            this.D();
         } catch (IOException | RuntimeException var7) {
            this.A.x = var5;
            throw var7;
         }
      } else {
         throw new IllegalArgumentException(a(9906, 13985));
      }
   }

   public synchronized void j(boolean var1) throws IOException {
      boolean var2 = this.A.h;
      this.A.h = var1;

      try {
         this.D();
      } catch (IOException var4) {
         this.A.h = var2;
         throw var4;
      }
   }

   public synchronized void V(boolean var1) throws IOException {
      boolean var2 = this.A.a;
      this.A.a = var1;

      try {
         this.D();
      } catch (IOException var4) {
         this.A.a = var2;
         throw var4;
      }
   }

   public synchronized void y(int var1) throws IOException {
      int var2 = mk.W;
      W = var1;

      try {
         this.E();
      } catch (IOException var4) {
         W = var2;
         throw var4;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void L$V() {
      int var1 = kz.z;
      bm var10000 = this;
      if (var1 != 0) {
         try {
            JsonObject var2 = p(var10000.B);
            boolean var3 = K(var2, a(9961, 14731), false);
            boolean var4 = K(var2, a(9962, 18719), true);
            w var5 = com.larpclient.w.w(var2.get(a(9863, -20841)));
            kz var6 = kz.j(var2);
            var6.h = var3;
            var6.a = var4;
            var6.x = var5;
            this.g = var2;
            this.A = var6;
         } catch (IOException | RuntimeException var7) {
            this.L = true;
            gw.F(a(9880, 32096), a(9873, -20943), var7);
         }
      } else if (Files.exists(this.B, LinkOption.NOFOLLOW_LINKS)) {
         label19:
         try {
            var10000 = this;
            break label19;
         } catch (IOException | RuntimeException var8) {
            this.L = true;
            gw.F(a(9880, 32096), a(9873, -20943), var8);
         }
      }
   }

   private void D() throws IOException {
      int var1 = kz.z;
      bm var10000 = this;
      if (var1 == 0) {
         this.W();
         if (this.L) {
            Path var2 = this.c.resolve("menu.invalid-" + System.currentTimeMillis() + ".json");
            u(var2, e(this.B, 131072), true);
         }

         var10000 = this;
      }

      JsonObject var5 = var10000.g.deepCopy();
      Iterator var3 = this.A.g().entrySet().iterator();

      while (true) {
         if (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            var5.add((String)var4.getKey(), (JsonElement)var4.getValue());
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         u(this.B, p(var5), false);
         this.g = var5;
         this.L = false;
         break;
      }
   }

   private void s(JsonObject var1) {
      JsonObject var10 = null;
      int var2;
      int var10000;
      var2 = kz.z;
      var10000 = (com.larpclient.DecompiledValues.integer(var1.has(a(9894, 9667))));
      label111:
      if (var2 == 0) {
         if (var10000 != 0) {
            JsonObject var8 = var1;
            String var10001 = a(9904, 4115);
            if (var2 == 0) {
               if (!var1.get(var10001).isJsonPrimitive()) {
                  throw new IllegalArgumentException(a(9908, 14168));
               }

               var8 = var1;
               var10001 = a(9904, 4115);
            }

            Object var9 = var8.getAsJsonPrimitive(var10001);
            if (var2 == 0) {
               if (!var9.isNumber()) {
                  throw new IllegalArgumentException(a(9908, 14168));
               }

               var9 = var1.get(a(9904, 4115));
            }

            double var15;
            var10000 = (var15 = var9.getAsDouble() - 2.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
            if (var2 != 0) {
               break label111;
            }

            if (var10000 != 0) {
               throw new IllegalArgumentException(a(9908, 14168));
            }
         }

         var10000 = -1381654;
      }

      int var3;
      label93: {
         String var13;
         label118: {
            var3 = var10000;
            if (var2 == 0) {
               if (var1.has(a(9886, -23930))) {
                  JsonObject var4 = var1.getAsJsonObject(a(9886, -23930));
                  var10 = var4;
                  var13 = a(9893, -17640);
                  if (var2 != 0) {
                     break label118;
                  }

                  if (var4.has(var13)) {
                     JsonElement var5 = var4.get(a(9865, -14385));
                     JsonElement var11 = var5;
                     if (var2 == 0) {
                        if (!var5.isJsonPrimitive()) {
                           throw new IllegalArgumentException(a(9916, -18768));
                        }

                        var11 = var5;
                     }

                     if (var2 == 0) {
                        if (!var11.getAsJsonPrimitive().isNumber()) {
                           throw new IllegalArgumentException(a(9916, -18768));
                        }

                        var11 = var5;
                     }

                     double var6 = var11.getAsDouble();
                     double var12 = var6;
                     if (var2 == 0) {
                        if (!Double.isFinite(var6)) {
                           throw new IllegalArgumentException(a(9871, -7291));
                        }

                        var12 = var6;
                     }

                     label121: {
                        double var14 = var6;
                        if (var2 == 0) {
                           if (var12 != Math.rint(var6)) {
                              throw new IllegalArgumentException(a(9871, -7291));
                           }

                           var12 = var6;
                           if (var2 != 0) {
                              break label121;
                           }

                           var14 = -2.1474836E9F;
                        }

                        if (var12 < var14) {
                           throw new IllegalArgumentException(a(9871, -7291));
                        }

                        var12 = var6;
                     }

                     if (var2 == 0) {
                        if (var12 > 2.147483647E9) {
                           throw new IllegalArgumentException(a(9871, -7291));
                        }

                        var12 = var6;
                     }

                     var3 = (int)var12;
                  }
               }

               this.r(var1);
            }

            var10 = var1;
            if (var2 != 0) {
               break label93;
            }

            var13 = a(9886, -23930);
         }

         var10 = var10.has(var13) ? var1.getAsJsonObject(a(9886, -23930)) : new JsonObject();
      }

      m1.j(var10);
      W = var3;
      this.u = var1.deepCopy();
      this.m = this.k();
   }

   private static JsonObject L(Module var0, JsonObject var1) {
      return ph.migrate(var0, var1);
   }

   private void r(JsonObject var1) {
      int var2 = kz.z;
      JsonObject var10000 = var1;
      if (var2 == 0) {
         var10000 = var1.has(a(9877, 16497)) ? var1.getAsJsonObject(a(9856, -24195)) : var1;
      }

      JsonObject var3 = var10000;
      LinkedHashMap var4 = new LinkedHashMap();
      LinkedHashMap var5 = new LinkedHashMap();
      Iterator var6 = this.i.iterator();

      while (true) {
         if (var6.hasNext()) {
            Module var7 = (Module)var6.next();
            JsonObject var8 = this.w.getAsJsonObject(a(9856, -24195)).getAsJsonObject(var7.getName()).deepCopy();
            if (var2 != 0) {
               break;
            }

            Iterator var9 = var3.entrySet().iterator();

            label87:
            while (true) {
               if (var9.hasNext()) {
                  Entry var10 = (Entry)var9.next();
                  if (var2 != 0) {
                     break;
                  }

                  if (!((String)var10.getKey()).equalsIgnoreCase(var7.getName())) {
                     continue;
                  }

                  JsonObject var11 = L(var7, ((JsonElement)var10.getValue()).getAsJsonObject());

                  for (Entry var13 : var11.entrySet()) {
                     label79: {
                        String var10001;
                        JsonElement var10002;
                        label78: {
                           label100: {
                              Object var17 = var13;
                              if (var2 == 0) {
                                 String var18 = (String)var13.getKey();
                                 if (var2 != 0) {
                                    break label87;
                                 }

                                 if (!var18.equals(a(9898, 28277))) {
                                    break label100;
                                 }

                                 var17 = var13.getValue();
                              }

                              for (Entry var15 : ((JsonElement)var17).getAsJsonObject().entrySet()) {
                                 var10000 = var8.getAsJsonObject(a(9963, 7198));
                                 var10001 = (String)var15.getKey();
                                 var10002 = ((JsonElement)var15.getValue()).deepCopy();
                                 if (var2 != 0) {
                                    break label78;
                                 }

                                 var10000.add(var10001, var10002);
                                 if (var2 != 0) {
                                    break;
                                 }
                              }

                              if (var2 == 0) {
                                 break label79;
                              }
                           }

                           var10000 = var8;
                           var10001 = (String)var13.getKey();
                           var10002 = ((JsonElement)var13.getValue()).deepCopy();
                        }

                        var10000.add(var10001, var10002);
                     }

                     if (var2 != 0) {
                        break;
                     }
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }

               var4.put(var7, bq.decode(var7, var8));
               var5.put(var7, bq.decode(var7, bq.snapshot(var7)));
               break;
            }

            if (var2 == 0) {
               continue;
            }
         }

         try {
            var4.forEach((var0, var1x) -> var1x.apply(var0));
            break;
         } catch (RuntimeException var16) {
            var5.forEach((var1x, var2x) -> {
               try {
                  var2x.apply(var1x);
               } catch (RuntimeException var4x) {
                  var16.addSuppressed(var4x);
               }
            });
            throw var16;
         }
      }
   }

   private JsonObject k() {
      JsonObject var7 = null;
      int var10000 = kz.z;
      JsonObject var2 = new JsonObject();
      int var1 = var10000;
      var2.addProperty(a(9904, 4115), 2);
      JsonObject var3 = new JsonObject();
      Iterator var4 = this.i.iterator();

      String var10001;
      while (true) {
         if (var4.hasNext()) {
            Module var5 = (Module)var4.next();
            JsonObject var6 = bq.snapshot(var5);
            this.A.O.r(var5, var6);
            this.A.U.B(var5, var6);
            var7 = var3;
            var10001 = var5.getName();
            if (var1 != 0) {
               break;
            }

            var3.add(var10001, var6);
            if (var1 == 0) {
               continue;
            }
         }

         var2.add(a(9856, -24195), var3);
         var7 = var2;
         var10001 = a(9886, -23930);
         break;
      }

      var7.add(var10001, m1.M());
      return var2;
   }

   private JsonObject J() {
      JsonObject var2 = this.k();
      int var10000 = kz.z;
      JsonObject var3 = bq.preserveUnchanged(this.u, var2, this.m).getAsJsonObject();
      int var1 = var10000;
      bm var5 = this;
      if (var1 == 0) {
         if (this.u.isEmpty()) {
            return var3;
         }

         var5 = this;
      }

      JsonElement var4;
      label23: {
         var4 = a(var5.u.get(a(9886, -23930)), var2.get(a(9886, -23930)), this.m.get(a(9886, -23930)));
         if (var1 == 0) {
            if (var4 != null) {
               break label23;
            }

            var3.remove(a(9886, -23930));
         }

         if (var1 == 0) {
            return var3;
         }
      }

      var3.add(a(9886, -23930), var4);
      return var3;
   }

   private static JsonElement a(JsonElement var0, JsonElement var1, JsonElement var2) {
      JsonObject var16 = null;
      int var3 = kz.z;
      JsonElement var10000 = var1;
      if (var3 == 0) {
         if (var1.equals(var2)) {
            var10000 = var0;
            if (var3 == 0) {
               if (var0 == null) {
                  return null;
               }

               var10000 = var0;
            }

            return var10000.deepCopy();
         }

         var10000 = var1;
      }

      if (var3 == 0) {
         label127:
         if (var10000 instanceof JsonObject) {
            JsonObject var4 = (JsonObject)var1;
            var10000 = var0;
            if (var3 == 0) {
               if (var0 != null) {
                  if (var3 != 0) {
                     return var0;
                  }

                  if (!(var0 instanceof JsonObject)) {
                     break label127;
                  }
               }

               var10000 = var0;
            }

            label113: {
               if (var3 == 0) {
                  if (!(var10000 instanceof JsonObject)) {
                     var16 = new JsonObject();
                     break label113;
                  }

                  var10000 = var0;
               }

               JsonObject var6 = (JsonObject)var10000;
               var16 = var6.deepCopy();
            }

            JsonObject var5 = var16;
            Iterator var10 = var4.entrySet().iterator();

            while (true) {
               if (var10.hasNext()) {
                  Entry var7 = (Entry)var10.next();
                  if (var3 != 0) {
                     break;
                  }

                  label100: {
                     var10000 = var2;
                     if (var3 == 0) {
                        if (!(var2 instanceof JsonObject)) {
                           var10000 = null;
                           break label100;
                        }

                        var10000 = var2;
                     }

                     JsonObject var9 = (JsonObject)var10000;
                     var10000 = var9.get((String)var7.getKey());
                  }

                  label94: {
                     JsonElement var14;
                     label93: {
                        JsonElement var8 = var10000;
                        var14 = a(var5.get((String)var7.getKey()), (JsonElement)var7.getValue(), var8);
                        if (var3 == 0) {
                           if (var14 != null) {
                              break label93;
                           }

                           var5.remove((String)var7.getKey());
                        }

                        if (var3 == 0) {
                           break label94;
                        }
                     }

                     var5.add((String)var7.getKey(), var14);
                  }

                  if (var3 == 0) {
                     continue;
                  }
               }

               var10000 = var2;
               if (var3 == 0) {
                  if (!(var2 instanceof JsonObject)) {
                     break;
                  }

                  var10000 = var2;
               }

               JsonObject var11 = (JsonObject)var10000;

               for (String var13 : var11.keySet()) {
                  if (var3 != 0) {
                     return var4;
                  }

                  if (var3 == 0 && !var4.has(var13)) {
                     var5.remove(var13);
                  }

                  if (var3 != 0) {
                     return var5;
                  }
               }

               return var5;
            }

            return var5;
         }

         var10000 = var1.deepCopy();
      }

      return var10000;
   }

   private void H() throws IOException {
      int var11 = 0;
      int var10000 = kz.z;
      Path var2 = this.c.resolve(a(9875, 19410));
      int var1 = var10000;
      Object var10 = var2;
      if (var1 == 0) {
         if (!Files.exists(var2, LinkOption.NOFOLLOW_LINKS)) {
            return;
         }

         var10 = this.i.stream().filter(var0 -> var0.getName().equals(a(9896, -1881))).findFirst().orElse(null);
      }

      Module var3 = (Module)var10;
      if (var3 != null) {
         try {
            String var5;
            int var6;
            Properties var4 = new Properties();
            var4.load(new ByteArrayInputStream(e(var2, 1024)));
            var5 = var4.getProperty(a(9953, 30787), a(9912, -12382));
            var6 = Integer.parseInt(var4.getProperty(a(9954, 7148), a(9911, -27370)));
            var11 = (var5.equals(a(9888, -21107)) ? 1 : 0);
            label50:
            if (var1 == 0) {
               if (var11 == 0) {
                  var11 = (var5.equals(a(9882, 14289)) ? 1 : 0);
                  if (var1 != 0) {
                     break label50;
                  }

                  if (var11 == 0) {
                     throw new IllegalArgumentException(a(9900, 5765));
                  }
               }

               var11 = var6;
            }

            if (var1 == 0) {
               if (var11 < 0) {
                  throw new IllegalArgumentException(a(9900, 5765));
               }

               var11 = var6;
            }

            if (var1 == 0) {
               if (var11 > 24000) {
                  throw new IllegalArgumentException(a(9900, 5765));
               }

               var11 = var6 % 500;
            }

            if (var11 == 0) {
               JsonObject var7 = this.k();
               JsonObject var8 = var7.getAsJsonObject(a(9856, -24195)).getAsJsonObject(var3.getName());
               var8.addProperty(a(9892, 19155), Boolean.parseBoolean(var5));
               var8.getAsJsonObject(a(9963, 7198)).addProperty(a(9897, 28737), var6);
               this.s(var7);
               gw.C(a(9880, 32096), a(9910, 19864));
            } else {
               throw new IllegalArgumentException(a(9900, 5765));
            }
         } catch (RuntimeException var9) {
            gw.F(a(9880, 32096), a(9890, 10812), var9);
         }
      }
   }

   private void X() throws IOException {
      this.W();
      int var10000 = kz.z;
      byte[] var2 = p(this.J());
      int var3 = 1;
      int var1 = var10000;

      while (true) {
         var10000 = var3;
         if (var1 == 0) {
            if (var3 > 10000) {
               break;
            }

            var10000 = var3;
         }

         String var4 = "Recovery " + var10000;
         Path var5 = this.J(var4);

         try {
            u(var5, var2, true);
         } catch (FileAlreadyExistsException var8) {
            if (var1 == 0) {
               var3++;
               if (var1 == 0) {
                  continue;
               }
               break;
            }
         }

         try {
            u(this.D, var4.getBytes(StandardCharsets.UTF_8), false);
         } catch (IOException var7) {
            Files.deleteIfExists(var5);
            throw var7;
         }

         this.T = var4;
         this.p = false;
         this.u = this.J();
         this.m = this.k();
         return;
      }

      throw new IOException(a(9862, 7333));
   }

   private void W() throws IOException {
      int var1 = kz.z;
      bm var10000 = this;
      if (var1 == 0) {
         if (Files.isSymbolicLink(this.c)) {
            throw new IOException(a(9857, 32317));
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (Files.isSymbolicLink(var10000.a)) {
            throw new IOException(a(9857, 32317));
         }

         var10000 = this;
      }

      Files.createDirectories(var10000.a);
   }

   private Path J(String var1) {
      return this.a.resolve(T(var1) + ".json");
   }

   private static String T(String var0) {
      int var1 = kz.z;
      String var10000 = var0;
      if (var1 == 0) {
         if (!w(var0)) {
            throw new IllegalArgumentException(a(9967, -1445));
         }

         var10000 = var0;
      }

      return var10000;
   }

   private static boolean w(String var0) {
      int var1 = kz.z;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isBlank()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.matches(a(9907, 18366));
      return var1 != 0 ? var2 : var2;
   }

   private static boolean K(JsonObject var0, String var1, boolean var2) {
      int var3 = kz.z;
      Object var10000 = var0;
      if (var3 == 0) {
         if (!var0.has(var1)) {
            return var2;
         }

         var10000 = var0.get(var1);
      }

      Object var4 = var10000;
      var10000 = var4;
      if (var3 == 0) {
         if (!var4.isJsonPrimitive()) {
            throw new IllegalArgumentException(a(9872, 16444));
         }

         var10000 = var4;
      }

      var10000 = var10000.getAsJsonPrimitive();
      if (var3 == 0) {
         if (!var10000.isBoolean()) {
            throw new IllegalArgumentException(a(9872, 16444));
         }

         var10000 = var4;
      }

      return var10000.getAsBoolean();
   }

   private static byte[] e(Path var0, int var1) throws IOException {
      int var2 = kz.z;
      Path var10000 = var0;
      if (var2 == 0) {
         if (!Files.isRegularFile(var0, LinkOption.NOFOLLOW_LINKS)) {
            throw new IOException(a(9859, -29640));
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (Files.size(var10000) > var1) {
            throw new IOException(a(9859, -29640));
         }

         var10000 = var0;
      }

      InputStream var3 = Files.newInputStream(var10000);

      byte[] var5;
      try {
         byte[] var4 = var3.readNBytes(var1 + 1);
         byte[] var8 = var4;
         if (var2 == 0) {
            if (var4.length > var1) {
               throw new IOException(a(9960, -2492));
            }

            var8 = var4;
         }

         var5 = var8;
      } catch (Throwable var7) {
         if (var2 == 0 && var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      InputStream var9 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return var5;
         }

         var9 = var3;
      }

      var9.close();
      return var5;
   }

   private static JsonObject p(Path var0) throws IOException {
      return StrictJson.configObject(e(var0, 131072));
   }

   private static byte[] p(JsonObject var0) throws IOException {
      byte[] var1 = var0.toString().getBytes(StandardCharsets.UTF_8);
      StrictJson.configObject(var1);
      return var1;
   }

   private static void u(Path var0, byte[] var1, boolean var2) throws IOException {
      int var3 = kz.z;
      int var10000 = (com.larpclient.DecompiledValues.integer(Files.isSymbolicLink(var0)));
      if (var3 == 0) {
         if (var10000 != 0) {
            throw new IOException(a(9885, -20937));
         }

         var10000 = var1.length;
      }

      if (var10000 > 131072) {
         throw new IOException(a(9895, -20390));
      }

      Path var4 = Files.createTempFile(var0.getParent(), a(9870, 56), a(9878, 6765));

      try {
         FileChannel var5 = FileChannel.open(var4, StandardOpenOption.WRITE);

         label115: {
            label114: {
               try {
                  ByteBuffer var6 = ByteBuffer.wrap(var1);

                  while (var6.hasRemaining()) {
                     var10000 = var5.write(var6);
                     if (var3 != 0) {
                        break label115;
                     }

                     if (var3 != 0) {
                        break;
                     }
                  }

                  var5.force(true);
                  if (var3 != 0) {
                     break label114;
                  }
               } catch (Throwable var15) {
                  if (var3 == 0 && var5 != null) {
                     try {
                        var5.close();
                     } catch (Throwable var13) {
                        var15.addSuppressed(var13);
                     }
                  }

                  throw var15;
               }

               if (var5 != null) {
                  var5.close();
               }
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var2));
         }

         if (var10000 != 0) {
            Files.createLink(var0, var4);
            if (var3 == 0) {
               return;
            }
         }

         try {
            Files.move(var4, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var14) {
            throw new IOException(a(9858, 23567), var14);
         }
      } finally {
         Files.deleteIfExists(var4);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
