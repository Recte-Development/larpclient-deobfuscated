package com.larpclient.loader.features.q8;

import java.util.Arrays;

public final class jt {
   public static final float u = 0.9F;
   public static final float j = 4.8F;
   public static final float b = 12.0F;
   public static final int y = 64;
   private static final float[][] I = new float[][]{
      {0.9F, 0.64F}, {1.4F, 0.57F}, {2.06F, 0.51F}, {2.73F, 0.46F}, {3.39F, 0.39F}, {3.97F, 0.3F}, {4.39F, 0.18F}
   };
   private static final float[] N = new float[]{1.0F, 0.86F, 0.95F, 1.08F, 0.9F, 0.97F};
   private static final float S = 0.88F;
   private static final float a = 0.24F;
   private static final float X = 0.08F;
   private static final float k = 0.4F;
   private static jt.h p;

   private jt() {
   }

   public static synchronized jt.h I() {
      int var0 = __$h.e;
      jt.h var10000 = p;
      if (var0 == 0) {
         if (p == null) {
            p = b();
         }

         var10000 = p;
      }

      return var10000;
   }

   static jt.h b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q8/__$h.e I
      // 003: new com/larpclient/loader/features/q8/jt$s
      // 006: dup
      // 007: invokespecial com/larpclient/loader/features/q8/jt$s.<init> ()V
      // 00a: astore 1
      // 00b: aload 1
      // 00c: ldc 0.3
      // 00e: ldc -0.05
      // 010: ldc 0.05
      // 012: fconst_1
      // 013: ldc 0.9
      // 015: ldc 0.95
      // 017: bipush 8
      // 019: bipush 5
      // 01a: bipush 11
      // 01c: invokevirtual com/larpclient/loader/features/q8/jt$s.U (FFFFFFIII)V
      // 01f: aload 1
      // 020: ldc -0.45
      // 022: ldc 0.4
      // 024: ldc -0.1
      // 026: ldc 0.6
      // 028: ldc 0.55
      // 02a: ldc 0.58
      // 02c: bipush 7
      // 02e: bipush 4
      // 02f: bipush 23
      // 031: invokevirtual com/larpclient/loader/features/q8/jt$s.U (FFFFFFIII)V
      // 034: getstatic com/larpclient/loader/features/q8/jt.N [F
      // 037: arraylength
      // 038: istore 2
      // 039: istore 0
      // 03a: aconst_null
      // 03b: astore 3
      // 03c: bipush 0
      // 03d: istore 4
      // 03f: iload 4
      // 041: getstatic com/larpclient/loader/features/q8/jt.I [[F
      // 044: arraylength
      // 045: if_icmpge 235
      // 048: getstatic com/larpclient/loader/features/q8/jt.I [[F
      // 04b: iload 4
      // 04d: aaload
      // 04e: bipush 0
      // 04f: faload
      // 050: fstore 5
      // 052: getstatic com/larpclient/loader/features/q8/jt.I [[F
      // 055: iload 4
      // 057: aaload
      // 058: bipush 1
      // 059: faload
      // 05a: fstore 6
      // 05c: fload 5
      // 05e: invokestatic com/larpclient/loader/features/q8/jt.d (F)F
      // 061: fstore 7
      // 063: fload 7
      // 065: bipush 1
      // 066: iload 0
      // 067: ifne 237
      // 06a: invokestatic com/larpclient/loader/features/q8/jt.u (FZ)F
      // 06d: fstore 8
      // 06f: fload 7
      // 071: bipush 0
      // 072: invokestatic com/larpclient/loader/features/q8/jt.u (FZ)F
      // 075: fstore 9
      // 077: getstatic com/larpclient/loader/features/q8/jt.I [[F
      // 07a: bipush 0
      // 07b: iload 4
      // 07d: bipush 1
      // 07e: isub
      // 07f: invokestatic java/lang/Math.max (II)I
      // 082: aaload
      // 083: bipush 1
      // 084: faload
      // 085: fstore 10
      // 087: iload 4
      // 089: bipush 1
      // 08a: iadd
      // 08b: getstatic com/larpclient/loader/features/q8/jt.I [[F
      // 08e: arraylength
      // 08f: if_icmpge 09f
      // 092: getstatic com/larpclient/loader/features/q8/jt.I [[F
      // 095: iload 4
      // 097: bipush 1
      // 098: iadd
      // 099: aaload
      // 09a: bipush 1
      // 09b: faload
      // 09c: goto 0a0
      // 09f: fconst_0
      // 0a0: fstore 11
      // 0a2: iload 4
      // 0a4: bipush 1
      // 0a5: iadd
      // 0a6: getstatic com/larpclient/loader/features/q8/jt.I [[F
      // 0a9: arraylength
      // 0aa: if_icmpge 0ba
      // 0ad: getstatic com/larpclient/loader/features/q8/jt.I [[F
      // 0b0: iload 4
      // 0b2: bipush 1
      // 0b3: iadd
      // 0b4: aaload
      // 0b5: bipush 0
      // 0b6: faload
      // 0b7: goto 0bc
      // 0ba: ldc 4.8
      // 0bc: getstatic com/larpclient/loader/features/q8/jt.I [[F
      // 0bf: bipush 0
      // 0c0: iload 4
      // 0c2: bipush 1
      // 0c3: isub
      // 0c4: invokestatic java/lang/Math.max (II)I
      // 0c7: aaload
      // 0c8: bipush 0
      // 0c9: faload
      // 0ca: fsub
      // 0cb: fstore 12
      // 0cd: fload 10
      // 0cf: fload 11
      // 0d1: fsub
      // 0d2: fload 12
      // 0d4: fdiv
      // 0d5: fstore 13
      // 0d7: iload 2
      // 0d8: bipush 1
      // 0d9: iadd
      // 0da: newarray 10
      // 0dc: astore 14
      // 0de: bipush 0
      // 0df: istore 15
      // 0e1: iload 15
      // 0e3: iload 2
      // 0e4: if_icmpgt 16e
      // 0e7: ldc2_w 6.283185307179586
      // 0ea: iload 15
      // 0ec: i2d
      // 0ed: dmul
      // 0ee: iload 2
      // 0ef: i2d
      // 0f0: ddiv
      // 0f1: ldc 0.4
      // 0f3: fload 7
      // 0f5: fmul
      // 0f6: f2d
      // 0f7: dadd
      // 0f8: dstore 16
      // 0fa: fload 6
      // 0fc: getstatic com/larpclient/loader/features/q8/jt.N [F
      // 0ff: iload 15
      // 101: iload 2
      // 102: irem
      // 103: faload
      // 104: fmul
      // 105: fstore 18
      // 107: fload 8
      // 109: iload 0
      // 10a: ifne 23a
      // 10d: dload 16
      // 10f: invokestatic java/lang/Math.cos (D)D
      // 112: d2f
      // 113: fload 18
      // 115: fmul
      // 116: fadd
      // 117: fstore 19
      // 119: iload 0
      // 11a: fload 9
      // 11c: dload 16
      // 11e: invokestatic java/lang/Math.sin (D)D
      // 121: d2f
      // 122: fload 18
      // 124: fmul
      // 125: ldc 0.88
      // 127: fmul
      // 128: fadd
      // 129: fstore 20
      // 12b: aload 14
      // 12d: iload 15
      // 12f: aload 1
      // 130: fload 19
      // 132: fload 5
      // 134: fload 20
      // 136: dload 16
      // 138: invokestatic java/lang/Math.cos (D)D
      // 13b: d2f
      // 13c: fload 13
      // 13e: dload 16
      // 140: invokestatic java/lang/Math.sin (D)D
      // 143: d2f
      // 144: ldc 0.88
      // 146: fdiv
      // 147: iload 15
      // 149: i2f
      // 14a: iload 2
      // 14b: i2f
      // 14c: fdiv
      // 14d: invokestatic com/larpclient/loader/features/q8/jt.C (F)F
      // 150: ldc 0.25
      // 152: ldc 0.75
      // 154: fload 7
      // 156: fmul
      // 157: fadd
      // 158: invokestatic com/larpclient/loader/features/q8/jt.T (F)F
      // 15b: ldc 0.1
      // 15d: ldc 0.9
      // 15f: fload 7
      // 161: fmul
      // 162: fadd
      // 163: fconst_1
      // 164: invokevirtual com/larpclient/loader/features/q8/jt$s.l (FFFFFFFFFF)I
      // 167: iastore
      // 168: iinc 15 1
      // 16b: ifeq 0e1
      // 16e: aload 3
      // 16f: ifnull 1a4
      // 172: bipush 0
      // 173: istore 15
      // 175: iload 15
      // 177: iload 2
      // 178: if_icmpge 1a0
      // 17b: aload 1
      // 17c: iload 0
      // 17d: ifne 1a5
      // 180: aload 3
      // 181: iload 15
      // 183: iaload
      // 184: aload 14
      // 186: iload 15
      // 188: iaload
      // 189: aload 14
      // 18b: iload 15
      // 18d: bipush 1
      // 18e: iadd
      // 18f: iaload
      // 190: aload 3
      // 191: iload 15
      // 193: bipush 1
      // 194: iadd
      // 195: iaload
      // 196: invokevirtual com/larpclient/loader/features/q8/jt$s.r (IIII)V
      // 199: iload 0
      // 19a: iinc 15 1
      // 19d: ifeq 175
      // 1a0: iload 0
      // 1a1: ifeq 22b
      // 1a4: aload 1
      // 1a5: fload 8
      // 1a7: fload 5
      // 1a9: fload 9
      // 1ab: fconst_0
      // 1ac: ldc -1.0
      // 1ae: fconst_0
      // 1af: ldc 0.5
      // 1b1: invokestatic com/larpclient/loader/features/q8/jt.C (F)F
      // 1b4: ldc 0.25
      // 1b6: invokestatic com/larpclient/loader/features/q8/jt.T (F)F
      // 1b9: ldc 0.1
      // 1bb: fconst_1
      // 1bc: invokevirtual com/larpclient/loader/features/q8/jt$s.l (FFFFFFFFFF)I
      // 1bf: istore 15
      // 1c1: bipush 3
      // 1c2: newarray 6
      // 1c4: dup
      // 1c5: bipush 0
      // 1c6: fconst_0
      // 1c7: fastore
      // 1c8: dup
      // 1c9: bipush 1
      // 1ca: ldc -1.0
      // 1cc: fastore
      // 1cd: dup
      // 1ce: bipush 2
      // 1cf: fconst_0
      // 1d0: fastore
      // 1d1: astore 16
      // 1d3: iload 2
      // 1d4: bipush 1
      // 1d5: iadd
      // 1d6: newarray 10
      // 1d8: astore 17
      // 1da: bipush 0
      // 1db: istore 18
      // 1dd: iload 18
      // 1df: iload 2
      // 1e0: if_icmpgt 1fe
      // 1e3: aload 17
      // 1e5: iload 18
      // 1e7: aload 1
      // 1e8: aload 14
      // 1ea: iload 18
      // 1ec: iaload
      // 1ed: aload 16
      // 1ef: invokevirtual com/larpclient/loader/features/q8/jt$s.R (I[F)I
      // 1f2: iastore
      // 1f3: iload 0
      // 1f4: ifne 201
      // 1f7: iinc 18 1
      // 1fa: iload 0
      // 1fb: ifeq 1dd
      // 1fe: bipush 0
      // 1ff: istore 18
      // 201: iload 18
      // 203: iload 2
      // 204: if_icmpge 22b
      // 207: aload 1
      // 208: iload 15
      // 20a: aload 17
      // 20c: iload 18
      // 20e: iaload
      // 20f: aload 17
      // 211: iload 18
      // 213: bipush 1
      // 214: iadd
      // 215: iaload
      // 216: aload 17
      // 218: iload 18
      // 21a: bipush 1
      // 21b: iadd
      // 21c: iload 0
      // 21d: ifne 195
      // 220: iaload
      // 221: invokevirtual com/larpclient/loader/features/q8/jt$s.r (IIII)V
      // 224: iload 0
      // 225: iinc 18 1
      // 228: ifeq 201
      // 22b: aload 14
      // 22d: astore 3
      // 22e: iload 0
      // 22f: iinc 4 1
      // 232: ifeq 03f
      // 235: fconst_1
      // 236: bipush 1
      // 237: invokestatic com/larpclient/loader/features/q8/jt.u (FZ)F
      // 23a: fstore 4
      // 23c: fconst_1
      // 23d: bipush 0
      // 23e: invokestatic com/larpclient/loader/features/q8/jt.u (FZ)F
      // 241: fstore 5
      // 243: bipush 0
      // 244: istore 6
      // 246: iload 6
      // 248: iload 2
      // 249: if_icmpge 2bf
      // 24c: aload 3
      // 24d: iload 6
      // 24f: iaload
      // 250: istore 7
      // 252: aload 3
      // 253: iload 6
      // 255: bipush 1
      // 256: iadd
      // 257: iaload
      // 258: istore 8
      // 25a: aload 1
      // 25b: iload 7
      // 25d: iload 8
      // 25f: fload 4
      // 261: ldc 4.8
      // 263: fload 5
      // 265: invokevirtual com/larpclient/loader/features/q8/jt$s.q (IIFFF)[F
      // 268: astore 9
      // 26a: aload 1
      // 26b: iload 7
      // 26d: aload 9
      // 26f: invokevirtual com/larpclient/loader/features/q8/jt$s.R (I[F)I
      // 272: istore 10
      // 274: aload 1
      // 275: iload 8
      // 277: aload 9
      // 279: invokevirtual com/larpclient/loader/features/q8/jt$s.R (I[F)I
      // 27c: istore 11
      // 27e: aload 1
      // 27f: iload 0
      // 280: ifne 2c0
      // 283: fload 4
      // 285: ldc 4.8
      // 287: fload 5
      // 289: aload 9
      // 28b: bipush 0
      // 28c: faload
      // 28d: aload 9
      // 28f: bipush 1
      // 290: faload
      // 291: aload 9
      // 293: bipush 2
      // 294: faload
      // 295: iload 6
      // 297: i2f
      // 298: ldc 0.5
      // 29a: fadd
      // 29b: iload 2
      // 29c: i2f
      // 29d: fdiv
      // 29e: invokestatic com/larpclient/loader/features/q8/jt.C (F)F
      // 2a1: fconst_1
      // 2a2: invokestatic com/larpclient/loader/features/q8/jt.T (F)F
      // 2a5: fconst_1
      // 2a6: fconst_1
      // 2a7: invokevirtual com/larpclient/loader/features/q8/jt$s.l (FFFFFFFFFF)I
      // 2aa: istore 12
      // 2ac: iload 0
      // 2ad: aload 1
      // 2ae: iload 10
      // 2b0: iload 12
      // 2b2: iload 12
      // 2b4: iload 11
      // 2b6: invokevirtual com/larpclient/loader/features/q8/jt$s.r (IIII)V
      // 2b9: iinc 6 1
      // 2bc: ifeq 246
      // 2bf: aload 1
      // 2c0: invokevirtual com/larpclient/loader/features/q8/jt$s.w ()Lcom/larpclient/loader/features/q8/jt$h;
      // 2c3: areturn
   }

   static float C(float var0) {
      return (0.5F + 31.0F * var0) / 64.0F;
   }

   static float T(float var0) {
      return (0.5F + 63.0F * var0) / 64.0F;
   }

   static float d(float var0) {
      return Math.clamp((var0 - 0.9F) / 3.9F, 0.0F, 1.0F);
   }

   private static float u(float var0, boolean var1) {
      return var1 ? 0.08F * var0 : -0.24F * (float)Math.sin(Math.PI * var0);
   }

   public static float M(float var0, float var1, double var2) {
      return var0 + (var0 - 0.9F) * (float)(var2 - 1.0) * var1;
   }

   public static double B() {
      return 2.846154F;
   }

   public static void X(jt.h var0, int var1, double var2, double var4, boolean var6, float[] var7) {
      float[] var21 = null;
      float var9 = var0.positions[var1 * 3];
      float var10 = var0.positions[var1 * 3 + 1];
      int var8 = __$h.e;
      float var11 = var0.positions[var1 * 3 + 2];
      float var12 = var0.stretch[var1];
      float var13 = (float)var4;
      float var14 = var6 ? -1.0F : 1.0F;
      float var23;
      int var10000 = (var23 = var12 - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
      if (var8 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      float var16;
      float var22;
      byte var10001;
      label28: {
         int var15 = var10000;
         var16 = var15 != 0 ? 1.0F + (float)(var2 - 1.0) * var12 : var13;
         var21 = var7;
         var10001 = 0;
         var22 = var9 * var13;
         if (var8 == 0) {
            var7[0] = var22 * var14;
            var21 = var7;
            var10001 = 1;
            if (var15 != 0) {
               var22 = M(var10, var12, var2);
               break label28;
            }

            var22 = var10;
         }

         var22 *= var13;
      }

      var21[var10001] = var22;
      var7[2] = var11 * var13;
      float var17 = var0.normals[var1 * 3] / var13 * var14;
      float var18 = var0.normals[var1 * 3 + 1] / var16;
      float var19 = var0.normals[var1 * 3 + 2] / var13;
      float var20 = (float)Math.sqrt(var17 * var17 + var18 * var18 + var19 * var19);
      var7[3] = var17 / var20;
      var7[4] = var18 / var20;
      var7[5] = var19 / var20;
   }

   public static int Z(int var0, int var1, float var2) {
      int var10000 = __$h.e;
      float var4 = Math.clamp((var2 - 0.1F) / 0.9F, 0.0F, 1.0F);
      int var3 = var10000;
      int var5 = -16777216;
      byte var6 = 16;

      while (true) {
         if (var6 >= 0) {
            var10000 = var0;
            if (var3 != 0) {
               break;
            }

            int var7 = var0 >> var6 & 0xFF;
            int var8 = var1 >> var6 & 0xFF;
            var5 |= Math.round(var7 + (var8 - var7) * var4) << var6;
            var6 -= 8;
            if (var3 == 0) {
               continue;
            }
         }

         var10000 = var5;
         break;
      }

      return var10000;
   }

   public static float g(float var0) {
      float var1 = Math.clamp((var0 - 0.45F) / 0.55F, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public static int I(int var0, double var1, float var3) {
      int var10000 = __$h.e;
      float var5 = (float)(Math.clamp(var1, 0.0, 1.0) * g(var3) * 2.2);
      int var4 = var10000;
      int var6 = -16777216;
      byte var7 = 16;

      while (true) {
         if (var7 >= 0) {
            var10000 = var6;
            if (var4 != 0) {
               break;
            }

            var6 |= Math.min(255, Math.round((var0 >> var7 & 0xFF) * var5)) << var7;
            var7 -= 8;
            if (var4 == 0) {
               continue;
            }
         }

         var10000 = var6;
         break;
      }

      return var10000;
   }

   public static int[] Q() {
      byte var1 = 64;
      int var2 = var1 / 2;
      int var0 = __$h.e;
      int var3 = var1 / 4;
      int[] var4 = new int[var1 * var1];
      int var5 = 0;

      while (var5 < var1) {
         int var6 = 0;

         while (true) {
            if (var6 < var2) {
               if (var0 != 0) {
                  break;
               }

               float var7;
               float var8;
               label61: {
                  int var10000 = var5;
                  if (var0 == 0) {
                     if (var5 < var3) {
                        var7 = 0.8F + 0.07F * M(var6, var5, 5);
                        var8 = 0.0F;
                        if (var0 == 0) {
                           break label61;
                        }
                     }

                     var10000 = var5 - var3;
                  }

                  float var9 = (var10000 + 0.5F) / (var1 - var3);
                  float var18 = var6 + 0.5F;
                  int var10001 = var2;

                  float var11;
                  label45:
                  while (true) {
                     float var10 = var18 / var10001;
                     var11 = 0.0F;
                     int var12 = 0;

                     while (true) {
                        if (var12 >= 3) {
                           break label45;
                        }

                        float var13 = (float)(var12 * 0.33 + 0.12 + 0.05 * Math.sin(var9 * 9.0F + var12 * 2.1));
                        float var14 = Math.abs(var10 - (var13 - (float)Math.floor(var13)));
                        var18 = Math.min(var14, 1.0F - var14);
                        var10001 = var2;
                        if (var0 != 0) {
                           break;
                        }

                        var14 = var18 * var2;
                        float var15 = (float)(0.55 + 0.45 * Math.sin(var9 * 13.0F + var12 * 1.7));
                        var11 += (float)Math.exp(-var14 * var14 / 1.2) * var15;
                        var12++;
                        if (var0 != 0) {
                           break label45;
                        }
                     }
                  }

                  var11 = Math.min(1.0F, var11);
                  var7 = Math.min(1.0F, 0.86F + 0.05F * M(var6, var5, 9) + 0.2F * var11);
                  var8 = (float)Math.pow(Math.clamp((var9 - 0.45F) / 0.55F, 0.0F, 1.0F), 1.5) * (0.35F + 0.65F * var11);
               }

               var4[var5 * var1 + var6] = f(var7);
               var4[var5 * var1 + var6 + var2] = f(var8);
               var6++;
               if (var0 == 0) {
                  continue;
               }
            }

            var5++;
            break;
         }

         if (var0 != 0) {
            break;
         }
      }

      return var4;
   }

   static float M(int var0, int var1, int var2) {
      int var3 = var0 * 374761393 + var1 * 668265263 + var2 * Integer.MAX_VALUE;
      var3 = (var3 ^ var3 >>> 13) * 1274126177;
      var3 ^= var3 >>> 16;
      return (var3 & 65535) / 32767.5F - 1.0F;
   }

   private static int f(float var0) {
      int var1 = Math.round(Math.clamp(var0, 0.0F, 1.0F) * 255.0F);
      return 0xFF000000 | var1 << 16 | var1 << 8 | var1;
   }

   public record h(float[] positions, float[] normals, float[] uvs, float[] gradient, float[] stretch, int[] quads) {
      public int vertices() {
         return this.gradient.length;
      }

      public int faces() {
         return this.quads.length / 4;
      }
   }

   private static final class s {
      private float[] h = new float[384];
      private float[] d = new float[384];
      private float[] E = new float[256];
      private float[] A = new float[128];
      private float[] n = new float[128];
      private int[] N = new int[512];
      private int W;
      private int z;

      int l(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
         int var11;
         label21: {
            var11 = __$h.e;
            jt.s var10000 = this;
            if (var11 == 0) {
               if (this.W != this.A.length) {
                  break label21;
               }

               this.h = Arrays.copyOf(this.h, this.W * 6);
               this.d = Arrays.copyOf(this.d, this.W * 6);
               this.E = Arrays.copyOf(this.E, this.W * 4);
               this.A = Arrays.copyOf(this.A, this.W * 2);
               var10000 = this;
            }

            var10000.n = Arrays.copyOf(this.n, this.W * 2);
         }

         float var12 = (float)Math.sqrt(var4 * var4 + var5 * var5 + var6 * var6);
         if (var11 == 0) {
            if (var12 < 1.0E-6F) {
               var4 = 0.0F;
               var5 = 1.0F;
               var6 = 0.0F;
               var12 = 1.0F;
            }

            this.h[this.W * 3] = var1;
            this.h[this.W * 3 + 1] = var2;
            this.h[this.W * 3 + 2] = var3;
            this.d[this.W * 3] = var4 / var12;
            this.d[this.W * 3 + 1] = var5 / var12;
            this.d[this.W * 3 + 2] = var6 / var12;
            this.E[this.W * 2] = var7;
            this.E[this.W * 2 + 1] = var8;
            this.A[this.W] = var9;
            this.n[this.W] = var10;
         }

         return this.W++;
      }

      int R(int var1, float[] var2) {
         return this.l(
            this.h[var1 * 3],
            this.h[var1 * 3 + 1],
            this.h[var1 * 3 + 2],
            var2[0],
            var2[1],
            var2[2],
            this.E[var1 * 2],
            this.E[var1 * 2 + 1],
            this.A[var1],
            this.n[var1]
         );
      }

      float[] q(int var1, int var2, float var3, float var4, float var5) {
         float var6 = this.h[var1 * 3];
         float var7 = this.h[var1 * 3 + 1];
         float var8 = this.h[var1 * 3 + 2];
         float var9 = var3 - var6;
         float var10 = var4 - var7;
         float var11 = var5 - var8;
         float var12 = this.h[var2 * 3] - var6;
         float var13 = this.h[var2 * 3 + 1] - var7;
         float var14 = this.h[var2 * 3 + 2] - var8;
         return new float[]{var10 * var14 - var11 * var13, var11 * var12 - var9 * var14, var9 * var13 - var10 * var12};
      }

      void r(int var1, int var2, int var3, int var4) {
         int var5 = __$h.e;
         jt.s var10000 = this;
         if (var5 == 0) {
            if (this.z * 4 == this.N.length) {
               this.N = Arrays.copyOf(this.N, this.N.length * 2);
            }

            this.N[this.z * 4] = var1;
            this.N[this.z * 4 + 1] = var2;
            this.N[this.z * 4 + 2] = var3;
            this.N[this.z * 4 + 3] = var4;
            var10000 = this;
         }

         var10000.z++;
      }

      void U(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      float var24 = 0;
         int[][] var11 = new int[var8 + 1][var7 + 1];
         int var10 = __$h.e;
         int var12 = 0;

         label72:
         while (true) {
            if (var12 <= var8) {
               double var10000 = Math.PI * var12 / var8;

               label67:
               while (true) {
                  double var13 = var10000;
                  if (var10 != 0) {
                     break label72;
                  }

                  int var15 = 0;

                  while (true) {
                     if (var15 > var7) {
                        break label67;
                     }

                     var10000 = Math.PI * 2;
                     if (var10 != 0) {
                        break;
                     }

                     double var16;
                     label62: {
                        label61: {
                           var16 = (Math.PI * 2) * var15 / var7;
                           int var23 = var12;
                           if (var10 == 0) {
                              if (var12 == 0) {
                                 break label61;
                              }

                              var23 = var12;
                           }

                           if (var23 != var8) {
                              var24 = 1.0F + 0.07F * jt.M(var12, var15 % var7, var9);
                              break label62;
                           }
                        }

                        var24 = 1.0F;
                     }

                     float var18 = var24;
                     float var19 = (float)(Math.sin(var13) * Math.cos(var16));
                     float var20 = (float)(-Math.cos(var13));
                     float var21 = (float)(Math.sin(var13) * Math.sin(var16));
                     var11[var12][var15] = this.l(
                        var1 + var19 * var4 * var18,
                        var2 + var20 * var5 * var18,
                        var3 + var21 * var6 * var18,
                        var19 / var4,
                        var20 / var5,
                        var21 / var6,
                        jt.C((float)var15 / var7),
                        jt.T(0.25F * var12 / var8),
                        0.1F * var12 / var8,
                        0.0F
                     );
                     var15++;
                     if (var10 != 0) {
                        break label67;
                     }
                  }
               }

               var12++;
               if (var10 == 0) {
                  continue;
               }
            }

            var12 = 0;
            break;
         }

         while (var12 < var8) {
            int var22 = 0;

            while (true) {
               if (var22 < var7) {
                  if (var10 != 0) {
                     break;
                  }

                  this.r(var11[var12][var22], var11[var12 + 1][var22], var11[var12 + 1][var22 + 1], var11[var12][var22 + 1]);
                  var22++;
                  if (var10 == 0) {
                     continue;
                  }
               }

               var12++;
               break;
            }

            if (var10 != 0) {
               break;
            }
         }
      }

      jt.h w() {
         return new jt.h(
            Arrays.copyOf(this.h, this.W * 3),
            Arrays.copyOf(this.d, this.W * 3),
            Arrays.copyOf(this.E, this.W * 2),
            Arrays.copyOf(this.A, this.W),
            Arrays.copyOf(this.n, this.W),
            Arrays.copyOf(this.N, this.z * 4)
         );
      }
   }
}
