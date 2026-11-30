package com.larpclient;

import java.util.Arrays;

public final class s5 {
   public static final double e = 960.0;
   public static final double f = 600.0;
   public static final double D = 4.85;
   public static final double N = 1.16;
   public static final String r = "no limit to the larp";
   public static final int U = 176;
   public static final int n = 112;
   private static final double m = 2.72;
   private static final double b = 4.5;
   private static  String I;
   private static  String[] i;
   private static  s5.q C;
   private static  ThreadLocal<s5.y> L;
   private static  String[] a;
   private static  String[] c;

   private s5() {
   }

   public static double V(double var0) {
      return Math.max(0.0, Math.min(1.0, var0));
   }

   public static double w(double var0) {
      var0 = V(var0);
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   private static double G(double var0) {
      var0 = V(var0);
      return var0 * var0 * var0 * (var0 * (var0 * 6.0 - 15.0) + 10.0);
   }

   private static int P(double var0, double var2, double var4) {
      double var6 = V(var2);
      int var8 = (int)Math.round(255.0 * var6 * (1.0 - var4 * 0.22));
      int var9 = (int)Math.round(255.0 * var6 * (1.0 - var4 * 0.14));
      int var10 = (int)Math.round(255.0 * var6);
      return (int)Math.round(V(var0) * 255.0) << 24 | var8 << 16 | var9 << 8 | var10;
   }

   public static double v(double var0, boolean var2) {
      return var2 ? 1.0 - G((var0 - 0.4) / 0.7) : 0.0;
   }

   public static void t(double var0, double var2, boolean var4, double var5, s5.k var7) {
      double var21;
      label29: {
         int var8 = gw.v;
         byte var10000 = (byte)(var4 ? 1 : 0);
         if (var8 == 0) {
            if ((var4 ? 1 : 0) == 0) {
               return;
            }

            var21 = var2;
            if (var8 != 0) {
               break label29;
            }

            double var22;
            var10000 = (byte)((var22 = var2 - 1.16) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1));
         }

         if (var10000 >= 0) {
            return;
         }

         var21 = Math.max(0.0, var2);
      }

      double var9 = var21;
      double var11 = G((var9 - 0.16) / 0.82);
      double var13 = 0.035 * Math.sin(Math.PI * V(var9 / 0.22));
      double var15 = w((var9 - 0.08) / 0.44) * (1.0 - var11);
      double var17 = 1.0 - w((var9 - 0.86) / 0.25);
      V(var0, true, var5, (var11x, var12, var14, var16, var18, var20, var21x) -> {
         double var23 = (var20 >>> 24) / 255.0;
         int var22x = gw.v;
         double var76;
         int var10000x = (var76 = var23 - 0.0) == 0.0 ? 0 : (var76 < 0.0 ? -1 : 1);
         if (var22x == 0) {
            if (var10000x == 0) {
               return;
            }

            var10000x = (var21x ? 1 : 0);
         }

         if (var22x == 0) {
            if (var10000x == 0) {
               double var72 = var12 - 480.0;
               double var27 = var14 - 236.0;
               double var29 = Math.hypot(var72, var27);
               double var31 = Math.atan2(var27, var72);
               double var33 = Math.floor((var31 + (Math.PI / 6)) / (Math.PI / 3)) * (Math.PI / 3);
               double var35 = Math.sin(3.0 * var31);
               double var37 = var11 * 2.75 + var15 * 0.1;
               double var39 = (1.0 + var13) * Math.pow(1.0 - var11, 0.87);
               double var41 = var15 * var29 * (0.72 * Math.sin(var33) + 0.22 * var35);
               double var43 = var15 * 0.82;
               double var45 = var72 * Math.cos(var43) + var41 * Math.sin(var43);
               double var47 = -var72 * Math.sin(var43) + var41 * Math.cos(var43);
               double var49 = var27 * (1.0 - var15 * 0.1) - var47 * var15 * 0.2;
               double var51 = 680.0 / (680.0 - var47);
               double var53 = (var45 * Math.cos(var37) - var49 * Math.sin(var37)) * var39 * var51;
               double var55 = (var45 * Math.sin(var37) + var49 * Math.cos(var37)) * var39 * var51;
               double var57 = Math.sin(Math.PI * var11) * var15 * 11.0;
               var53 += Math.cos(var33 + var37) * var57;
               var55 += Math.sin(var33 + var37) * var57;
               double var59 = var23 * var17;
               int var61 = var20 >> 16 & 0xFF;
               int var62 = var20 >> 8 & 0xFF;
               int var63 = var20 & 0xFF;
               double var64 = w((var9 - 0.15) / 0.55) * 0.18;
               int var66 = (int)Math.round(var59 * 255.0) << 24 | (int)(var61 * (1.0 - var64)) << 16 | (int)(var62 * (1.0 - var64 * 0.45)) << 8 | var63;
               double var67 = 1.0 - 0.5 * var11;
               double var69 = Math.sin(Math.PI * var11) * 0.18;
               double var77;
               var10000x = (var77 = var69 - 0.012) == 0.0 ? 0 : (var77 < 0.0 ? -1 : 1);
               if (var22x == 0) {
                  if (var10000x > 0) {
                     int var71 = (int)Math.round(var59 * var69 * 255.0) << 24 | var66 & 16777215;
                     var7.G(var11x, 480.0 + var53 + var55 * 0.035, 236.0 + var55 - var53 * 0.035, var16 * var67, var18 * var67, var71, false);
                  }

                  var10000x = var66 >>> 24;
               }

               if (var10000x > 0) {
                  var7.G(var11x, 480.0 + var53, 236.0 + var55, var16 * var67, var18 * var67, var66, false);
               }

               return;
            }

            double var78;
            var10000x = (var78 = var14 - 470.0) == 0.0 ? 0 : (var78 < 0.0 ? -1 : 1);
         }

         if (var22x == 0) {
            var10000x = var10000x > 0 ? 1 : 0;
         }

         int var25 = var10000x;
         double var26 = 1.0 - w(var9 / (var25 != 0 ? 0.13 : 0.23));
         double var28 = 1.0 + w(var9 / 0.3) * 0.055;
         int var30 = var20 & 16777215 | (int)Math.round(var23 * var26 * 255.0) << 24;
         if (var30 >>> 24 > 0) {
            var7.G(var11x, 480.0 + (var12 - 480.0) * var28, var14 - 7.0 * w(var9 / 0.3), var16, var18, var30, true);
         }
      });
      double var19 = w((var9 - 0.88) / 0.09) * (1.0 - w((var9 - 0.99) / 0.13)) * var5;
      if (var19 > 0.0) {
         var7.G('+', 480.0, 236.0, 3.2, 5.2, P(var19 * 0.7, 1.0, 0.15), false);
      }
   }

   public static void V(double param0, boolean param2, double param3, s5.k param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/gw.v I
      // 003: istore 6
      // 005: iload 2
      // 006: ifeq 011
      // 009: dconst_0
      // 00a: dload 0
      // 00b: invokestatic java/lang/Math.max (DD)D
      // 00e: goto 014
      // 011: ldc2_w 5.5
      // 014: dstore 7
      // 016: iload 6
      // 018: getstatic com/larpclient/s5.L Ljava/lang/ThreadLocal;
      // 01b: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 01e: checkcast com/larpclient/s5$y
      // 021: astore 9
      // 023: dload 7
      // 025: ldc2_w 0.15
      // 028: dsub
      // 029: ldc2_w 2.75
      // 02c: ddiv
      // 02d: invokestatic com/larpclient/s5.G (D)D
      // 030: dstore 10
      // 032: dload 7
      // 034: ldc2_w 1.9
      // 037: dsub
      // 038: ldc2_w 1.9
      // 03b: ddiv
      // 03c: invokestatic com/larpclient/s5.G (D)D
      // 03f: dstore 12
      // 041: dconst_1
      // 042: dload 12
      // 044: dsub
      // 045: dstore 14
      // 047: ldc2_w 0.012
      // 04a: ldc2_w 0.988
      // 04d: dload 10
      // 04f: dmul
      // 050: dadd
      // 051: ldc2_w 0.19
      // 054: ldc2_w 3.141592653589793
      // 057: dload 10
      // 059: dmul
      // 05a: invokestatic java/lang/Math.sin (D)D
      // 05d: dmul
      // 05e: dadd
      // 05f: dstore 16
      // 061: ldc2_w 4.9
      // 064: dconst_1
      // 065: dload 7
      // 067: ldc2_w 0.22
      // 06a: dsub
      // 06b: ldc2_w 3.52
      // 06e: ddiv
      // 06f: invokestatic com/larpclient/s5.G (D)D
      // 072: dsub
      // 073: dmul
      // 074: dstore 18
      // 076: dload 14
      // 078: ldc2_w 0.4
      // 07b: ldc2_w 0.17
      // 07e: dload 7
      // 080: ldc2_w 1.4
      // 083: dmul
      // 084: invokestatic java/lang/Math.sin (D)D
      // 087: dmul
      // 088: dadd
      // 089: dmul
      // 08a: dstore 20
      // 08c: dload 14
      // 08e: ldc2_w -0.72
      // 091: ldc2_w 0.28
      // 094: dload 7
      // 096: ldc2_w 0.9
      // 099: dmul
      // 09a: invokestatic java/lang/Math.sin (D)D
      // 09d: dmul
      // 09e: dadd
      // 09f: dmul
      // 0a0: dstore 22
      // 0a2: dload 18
      // 0a4: invokestatic java/lang/Math.cos (D)D
      // 0a7: dstore 24
      // 0a9: dload 18
      // 0ab: invokestatic java/lang/Math.sin (D)D
      // 0ae: dstore 26
      // 0b0: dload 20
      // 0b2: invokestatic java/lang/Math.cos (D)D
      // 0b5: dstore 28
      // 0b7: dload 20
      // 0b9: invokestatic java/lang/Math.sin (D)D
      // 0bc: dstore 30
      // 0be: dload 22
      // 0c0: invokestatic java/lang/Math.cos (D)D
      // 0c3: dstore 32
      // 0c5: dload 22
      // 0c7: invokestatic java/lang/Math.sin (D)D
      // 0ca: dstore 34
      // 0cc: dload 7
      // 0ce: ldc2_w 0.1
      // 0d1: dsub
      // 0d2: ldc2_w 0.65
      // 0d5: ddiv
      // 0d6: invokestatic com/larpclient/s5.w (D)D
      // 0d9: dload 3
      // 0da: dmul
      // 0db: dstore 36
      // 0dd: ifne 0fb
      // 0e0: aload 9
      // 0e2: getfield com/larpclient/s5$y.n Z
      // 0e5: ifeq 0f6
      // 0e8: dload 7
      // 0ea: ldc2_w 4.45
      // 0ed: dcmpg
      // 0ee: iload 6
      // 0f0: ifne 3f8
      // 0f3: ifge 3f7
      // 0f6: aload 9
      // 0f8: invokevirtual com/larpclient/s5$y.K ()V
      // 0fb: bipush 0
      // 0fc: istore 38
      // 0fe: iload 38
      // 100: getstatic com/larpclient/s5.C Lcom/larpclient/s5$q;
      // 103: getfield com/larpclient/s5$q.Q I
      // 106: if_icmpge 3df
      // 109: getstatic com/larpclient/s5.C Lcom/larpclient/s5$q;
      // 10c: getfield com/larpclient/s5$q.C [F
      // 10f: iload 38
      // 111: faload
      // 112: f2d
      // 113: dstore 39
      // 115: getstatic com/larpclient/s5.C Lcom/larpclient/s5$q;
      // 118: getfield com/larpclient/s5$q.s [F
      // 11b: iload 38
      // 11d: faload
      // 11e: f2d
      // 11f: dstore 41
      // 121: getstatic com/larpclient/s5.C Lcom/larpclient/s5$q;
      // 124: getfield com/larpclient/s5$q.M [F
      // 127: iload 38
      // 129: faload
      // 12a: f2d
      // 12b: dstore 43
      // 12d: dload 41
      // 12f: dload 39
      // 131: invokestatic java/lang/Math.atan2 (DD)D
      // 134: dstore 45
      // 136: dload 39
      // 138: dload 41
      // 13a: invokestatic java/lang/Math.hypot (DD)D
      // 13d: dstore 47
      // 13f: dload 45
      // 141: ldc2_w 3.0
      // 144: dmul
      // 145: dload 7
      // 147: ldc2_w 0.85
      // 14a: dmul
      // 14b: dadd
      // 14c: dstore 49
      // 14e: dload 14
      // 150: ldc2_w 0.5
      // 153: dmul
      // 154: dload 47
      // 156: ldc2_w 160.0
      // 159: ddiv
      // 15a: dmul
      // 15b: dstore 51
      // 15d: dload 47
      // 15f: dconst_1
      // 160: dload 14
      // 162: ldc2_w 0.18
      // 165: dmul
      // 166: dload 49
      // 168: invokestatic java/lang/Math.cos (D)D
      // 16b: dmul
      // 16c: dadd
      // 16d: dmul
      // 16e: dstore 53
      // 170: dload 53
      // 172: dload 45
      // 174: dload 51
      // 176: dadd
      // 177: invokestatic java/lang/Math.cos (D)D
      // 17a: dmul
      // 17b: dstore 55
      // 17d: dload 53
      // 17f: dload 45
      // 181: dload 51
      // 183: dadd
      // 184: invokestatic java/lang/Math.sin (D)D
      // 187: dmul
      // 188: dstore 57
      // 18a: dload 43
      // 18c: dload 14
      // 18e: ldc2_w 65.0
      // 191: dload 49
      // 193: invokestatic java/lang/Math.sin (D)D
      // 196: dmul
      // 197: ldc2_w 24.0
      // 19a: dload 47
      // 19c: ldc2_w 48.0
      // 19f: ddiv
      // 1a0: dload 7
      // 1a2: ldc2_w 0.8
      // 1a5: dmul
      // 1a6: dsub
      // 1a7: invokestatic java/lang/Math.cos (D)D
      // 1aa: dmul
      // 1ab: dadd
      // 1ac: dmul
      // 1ad: dadd
      // 1ae: dstore 43
      // 1b0: dload 55
      // 1b2: dload 16
      // 1b4: dmul
      // 1b5: dstore 55
      // 1b7: dload 57
      // 1b9: dload 16
      // 1bb: dmul
      // 1bc: dstore 57
      // 1be: dload 43
      // 1c0: dload 16
      // 1c2: dmul
      // 1c3: dstore 43
      // 1c5: dload 55
      // 1c7: dload 24
      // 1c9: dmul
      // 1ca: dload 43
      // 1cc: dload 26
      // 1ce: dmul
      // 1cf: dadd
      // 1d0: dstore 59
      // 1d2: dload 55
      // 1d4: dneg
      // 1d5: dload 26
      // 1d7: dmul
      // 1d8: dload 43
      // 1da: dload 24
      // 1dc: dmul
      // 1dd: dadd
      // 1de: dstore 61
      // 1e0: dload 57
      // 1e2: dload 28
      // 1e4: dmul
      // 1e5: dload 61
      // 1e7: dload 30
      // 1e9: dmul
      // 1ea: dsub
      // 1eb: dstore 63
      // 1ed: dload 57
      // 1ef: dload 30
      // 1f1: dmul
      // 1f2: dload 61
      // 1f4: dload 28
      // 1f6: dmul
      // 1f7: dadd
      // 1f8: dstore 61
      // 1fa: dload 59
      // 1fc: dload 32
      // 1fe: iload 6
      // 200: ifne 5d3
      // 203: dmul
      // 204: dload 63
      // 206: dload 34
      // 208: dmul
      // 209: dsub
      // 20a: dstore 65
      // 20c: iload 6
      // 20e: dload 59
      // 210: dload 34
      // 212: dmul
      // 213: dload 63
      // 215: dload 32
      // 217: dmul
      // 218: dadd
      // 219: dstore 67
      // 21b: ldc2_w 680.0
      // 21e: ldc2_w 680.0
      // 221: dload 61
      // 223: dsub
      // 224: ddiv
      // 225: dstore 69
      // 227: dload 65
      // 229: dload 69
      // 22b: dmul
      // 22c: dstore 65
      // 22e: dload 67
      // 230: dload 69
      // 232: dmul
      // 233: dstore 67
      // 235: dload 65
      // 237: ldc2_w 2.72
      // 23a: ddiv
      // 23b: ldc2_w 88.0
      // 23e: dadd
      // 23f: invokestatic java/lang/Math.floor (D)D
      // 242: d2i
      // 243: istore 71
      // 245: dload 67
      // 247: ldc2_w 4.5
      // 24a: ddiv
      // 24b: ldc2_w 56.0
      // 24e: dadd
      // 24f: invokestatic java/lang/Math.floor (D)D
      // 252: d2i
      // 253: istore 72
      // 255: ifne 3da
      // 258: iload 71
      // 25a: iflt 3d7
      // 25d: iload 71
      // 25f: iload 6
      // 261: ifne 26c
      // 264: sipush 176
      // 267: if_icmpge 3d7
      // 26a: iload 72
      // 26c: iload 6
      // 26e: ifne 276
      // 271: iflt 3d7
      // 274: iload 72
      // 276: iload 6
      // 278: ifne 28c
      // 27b: bipush 112
      // 27d: if_icmplt 283
      // 280: goto 3d7
      // 283: iload 72
      // 285: sipush 176
      // 288: imul
      // 289: iload 71
      // 28b: iadd
      // 28c: istore 73
      // 28e: dload 61
      // 290: iload 6
      // 292: ifne 2c2
      // 295: aload 9
      // 297: getfield com/larpclient/s5$y.k [F
      // 29a: iload 73
      // 29c: faload
      // 29d: f2d
      // 29e: dcmpg
      // 29f: ifgt 2a5
      // 2a2: goto 3d7
      // 2a5: getstatic com/larpclient/s5.C Lcom/larpclient/s5$q;
      // 2a8: getfield com/larpclient/s5$q.E [F
      // 2ab: iload 38
      // 2ad: faload
      // 2ae: f2d
      // 2af: dload 14
      // 2b1: ldc2_w 0.45
      // 2b4: dmul
      // 2b5: dload 45
      // 2b7: invokestatic java/lang/Math.cos (D)D
      // 2ba: dmul
      // 2bb: dload 49
      // 2bd: invokestatic java/lang/Math.sin (D)D
      // 2c0: dmul
      // 2c1: dadd
      // 2c2: dstore 74
      // 2c4: getstatic com/larpclient/s5.C Lcom/larpclient/s5$q;
      // 2c7: getfield com/larpclient/s5$q.Z [F
      // 2ca: iload 38
      // 2cc: faload
      // 2cd: f2d
      // 2ce: dload 14
      // 2d0: ldc2_w 0.45
      // 2d3: dmul
      // 2d4: dload 45
      // 2d6: invokestatic java/lang/Math.sin (D)D
      // 2d9: dmul
      // 2da: dload 49
      // 2dc: invokestatic java/lang/Math.sin (D)D
      // 2df: dmul
      // 2e0: dadd
      // 2e1: dstore 76
      // 2e3: getstatic com/larpclient/s5.C Lcom/larpclient/s5$q;
      // 2e6: getfield com/larpclient/s5$q.I [F
      // 2e9: iload 38
      // 2eb: faload
      // 2ec: f2d
      // 2ed: dstore 78
      // 2ef: dload 74
      // 2f1: dload 24
      // 2f3: dmul
      // 2f4: dload 78
      // 2f6: dload 26
      // 2f8: dmul
      // 2f9: dadd
      // 2fa: dstore 80
      // 2fc: dload 74
      // 2fe: dneg
      // 2ff: dload 26
      // 301: dmul
      // 302: dload 78
      // 304: dload 24
      // 306: dmul
      // 307: dadd
      // 308: dstore 82
      // 30a: dload 76
      // 30c: dload 28
      // 30e: dmul
      // 30f: dload 82
      // 311: dload 30
      // 313: dmul
      // 314: dsub
      // 315: dstore 84
      // 317: dload 76
      // 319: dload 30
      // 31b: dmul
      // 31c: dload 82
      // 31e: dload 28
      // 320: dmul
      // 321: dadd
      // 322: dstore 82
      // 324: dload 80
      // 326: dload 80
      // 328: dmul
      // 329: dload 84
      // 32b: dload 84
      // 32d: dmul
      // 32e: dadd
      // 32f: dload 82
      // 331: dload 82
      // 333: dmul
      // 334: dadd
      // 335: invokestatic java/lang/Math.sqrt (D)D
      // 338: dstore 86
      // 33a: dconst_0
      // 33b: ldc2_w -0.34
      // 33e: dload 80
      // 340: dmul
      // 341: ldc2_w 0.48
      // 344: dload 84
      // 346: dmul
      // 347: dsub
      // 348: ldc2_w 0.81
      // 34b: dload 82
      // 34d: dmul
      // 34e: dadd
      // 34f: ldc2_w 0.001
      // 352: dload 86
      // 354: invokestatic java/lang/Math.max (DD)D
      // 357: ddiv
      // 358: invokestatic java/lang/Math.max (DD)D
      // 35b: dstore 88
      // 35d: ldc2_w 0.27
      // 360: ldc2_w 0.66
      // 363: dload 88
      // 365: dmul
      // 366: dadd
      // 367: dstore 90
      // 369: dconst_1
      // 36a: dload 65
      // 36c: dload 67
      // 36e: ldc2_w 0.35
      // 371: dmul
      // 372: dadd
      // 373: dload 7
      // 375: ldc2_w 3.45
      // 378: dsub
      // 379: ldc2_w 460.0
      // 37c: dmul
      // 37d: dsub
      // 37e: invokestatic java/lang/Math.abs (D)D
      // 381: ldc2_w 42.0
      // 384: ddiv
      // 385: invokestatic com/larpclient/s5.w (D)D
      // 388: dsub
      // 389: dstore 92
      // 38b: dload 90
      // 38d: ldc2_w 0.23
      // 390: dload 92
      // 392: dmul
      // 393: dload 7
      // 395: ldc2_w 3.0
      // 398: dsub
      // 399: ldc2_w 0.35
      // 39c: ddiv
      // 39d: invokestatic com/larpclient/s5.w (D)D
      // 3a0: dmul
      // 3a1: dconst_1
      // 3a2: dload 7
      // 3a4: ldc2_w 4.1
      // 3a7: dsub
      // 3a8: ldc2_w 0.3
      // 3ab: ddiv
      // 3ac: invokestatic com/larpclient/s5.w (D)D
      // 3af: dsub
      // 3b0: dmul
      // 3b1: dadd
      // 3b2: dstore 90
      // 3b4: aload 9
      // 3b6: getfield com/larpclient/s5$y.k [F
      // 3b9: iload 73
      // 3bb: dload 61
      // 3bd: d2f
      // 3be: fastore
      // 3bf: aload 9
      // 3c1: getfield com/larpclient/s5$y.J [F
      // 3c4: iload 73
      // 3c6: dconst_1
      // 3c7: dload 90
      // 3c9: invokestatic java/lang/Math.min (DD)D
      // 3cc: d2f
      // 3cd: fastore
      // 3ce: aload 9
      // 3d0: getfield com/larpclient/s5$y.H [Z
      // 3d3: iload 73
      // 3d5: bipush 1
      // 3d6: bastore
      // 3d7: iinc 38 1
      // 3da: iload 6
      // 3dc: ifeq 0fe
      // 3df: aload 9
      // 3e1: dload 7
      // 3e3: ldc2_w 4.45
      // 3e6: dcmpl
      // 3e7: iload 6
      // 3e9: ifne 3f0
      // 3ec: iflt 3f3
      // 3ef: bipush 1
      // 3f0: goto 3f4
      // 3f3: bipush 0
      // 3f4: putfield com/larpclient/s5$y.n Z
      // 3f7: bipush 0
      // 3f8: istore 38
      // 3fa: iload 38
      // 3fc: bipush 112
      // 3fe: if_icmpge 4e8
      // 401: bipush 0
      // 402: iload 6
      // 404: ifne 4e9
      // 407: istore 39
      // 409: iload 39
      // 40b: sipush 176
      // 40e: if_icmpge 4e0
      // 411: iload 38
      // 413: sipush 176
      // 416: imul
      // 417: iload 39
      // 419: iadd
      // 41a: iload 6
      // 41c: ifne 3fc
      // 41f: istore 40
      // 421: aload 9
      // 423: iload 6
      // 425: ifne 436
      // 428: getfield com/larpclient/s5$y.H [Z
      // 42b: iload 40
      // 42d: baload
      // 42e: ifne 434
      // 431: goto 4d8
      // 434: aload 9
      // 436: getfield com/larpclient/s5$y.J [F
      // 439: iload 40
      // 43b: faload
      // 43c: f2d
      // 43d: dstore 41
      // 43f: sipush 18918
      // 442: aload 9
      // 444: getfield com/larpclient/s5$y.k [F
      // 447: iload 40
      // 449: faload
      // 44a: ldc_w 190.0
      // 44d: fadd
      // 44e: ldc_w 380.0
      // 451: fdiv
      // 452: f2d
      // 453: invokestatic com/larpclient/s5.V (D)D
      // 456: dstore 43
      // 458: sipush -31217
      // 45b: invokestatic com/larpclient/s5.a (II)Ljava/lang/String;
      // 45e: dload 41
      // 460: ldc2_w 0.15
      // 463: dsub
      // 464: ldc2_w 0.84
      // 467: ddiv
      // 468: invokestatic com/larpclient/s5.V (D)D
      // 46b: sipush 18879
      // 46e: sipush -27255
      // 471: invokestatic com/larpclient/s5.a (II)Ljava/lang/String;
      // 474: invokevirtual java/lang/String.length ()I
      // 477: bipush 1
      // 478: isub
      // 479: i2d
      // 47a: dmul
      // 47b: invokestatic java/lang/Math.round (D)J
      // 47e: l2i
      // 47f: invokevirtual java/lang/String.charAt (I)C
      // 482: istore 45
      // 484: aload 5
      // 486: iload 45
      // 488: ldc2_w 480.0
      // 48b: iload 39
      // 48d: i2d
      // 48e: ldc2_w 0.5
      // 491: dadd
      // 492: ldc2_w 88.0
      // 495: dsub
      // 496: ldc2_w 2.72
      // 499: dmul
      // 49a: dadd
      // 49b: ldc2_w 236.0
      // 49e: iload 38
      // 4a0: i2d
      // 4a1: ldc2_w 0.5
      // 4a4: dadd
      // 4a5: ldc2_w 56.0
      // 4a8: dsub
      // 4a9: ldc2_w 4.5
      // 4ac: dmul
      // 4ad: dadd
      // 4ae: ldc2_w 3.2096
      // 4b1: ldc2_w 4.86
      // 4b4: dload 36
      // 4b6: ldc2_w 0.56
      // 4b9: ldc2_w 0.44
      // 4bc: dload 41
      // 4be: dmul
      // 4bf: dadd
      // 4c0: dload 14
      // 4c2: ldc2_w 0.32
      // 4c5: ldc2_w 0.4
      // 4c8: dconst_1
      // 4c9: dload 43
      // 4cb: dsub
      // 4cc: dmul
      // 4cd: dadd
      // 4ce: dmul
      // 4cf: invokestatic com/larpclient/s5.P (DDD)I
      // 4d2: bipush 0
      // 4d3: invokeinterface com/larpclient/s5$k.G (CDDDDIZ)V 12
      // 4d8: iinc 39 1
      // 4db: iload 6
      // 4dd: ifeq 409
      // 4e0: iinc 38 1
      // 4e3: iload 6
      // 4e5: ifeq 3fa
      // 4e8: iload 2
      // 4e9: iload 6
      // 4eb: ifne 5af
      // 4ee: ifeq 5ae
      // 4f1: dload 7
      // 4f3: ldc2_w 3.3
      // 4f6: dcmpg
      // 4f7: iload 6
      // 4f9: ifne 5af
      // 4fc: ifge 5ae
      // 4ff: bipush 0
      // 500: istore 38
      // 502: iload 38
      // 504: bipush 96
      // 506: if_icmpge 5ae
      // 509: iload 38
      // 50b: iload 6
      // 50d: ifne 5af
      // 510: i2d
      // 511: ldc2_w 2.3999632297
      // 514: dmul
      // 515: dload 7
      // 517: ldc2_w 0.21
      // 51a: dmul
      // 51b: dadd
      // 51c: dstore 39
      // 51e: ldc2_w 38.0
      // 521: iload 38
      // 523: i2d
      // 524: ldc2_w 1.8
      // 527: dmul
      // 528: dadd
      // 529: dload 7
      // 52b: ldc2_w 0.3
      // 52e: dsub
      // 52f: ldc2_w 1.4
      // 532: ddiv
      // 533: invokestatic com/larpclient/s5.w (D)D
      // 536: dmul
      // 537: dstore 41
      // 539: dload 7
      // 53b: ldc2_w 0.35
      // 53e: dsub
      // 53f: ldc2_w 0.7
      // 542: ddiv
      // 543: invokestatic com/larpclient/s5.w (D)D
      // 546: dconst_1
      // 547: dload 7
      // 549: ldc2_w 2.1
      // 54c: dsub
      // 54d: ldc2_w 1.1
      // 550: ddiv
      // 551: invokestatic com/larpclient/s5.w (D)D
      // 554: dsub
      // 555: dmul
      // 556: ldc2_w 0.19
      // 559: dmul
      // 55a: dload 3
      // 55b: dmul
      // 55c: dstore 43
      // 55e: aload 5
      // 560: iload 38
      // 562: iload 6
      // 564: ifne 56e
      // 567: bipush 4
      // 568: irem
      // 569: ifne 571
      // 56c: bipush 43
      // 56e: goto 573
      // 571: bipush 46
      // 573: ldc2_w 480.0
      // 576: dload 39
      // 578: invokestatic java/lang/Math.cos (D)D
      // 57b: dload 41
      // 57d: dmul
      // 57e: dadd
      // 57f: ldc2_w 236.0
      // 582: dload 39
      // 584: invokestatic java/lang/Math.sin (D)D
      // 587: dload 41
      // 589: dmul
      // 58a: ldc2_w 0.8
      // 58d: dmul
      // 58e: dadd
      // 58f: ldc2_w 2.9
      // 592: ldc2_w 4.8
      // 595: dload 43
      // 597: ldc2_w 0.67
      // 59a: ldc2_w 0.45
      // 59d: invokestatic com/larpclient/s5.P (DDD)I
      // 5a0: bipush 0
      // 5a1: invokeinterface com/larpclient/s5$k.G (CDDDDIZ)V 12
      // 5a6: iload 6
      // 5a8: iinc 38 1
      // 5ab: ifeq 502
      // 5ae: bipush 0
      // 5af: istore 38
      // 5b1: iload 38
      // 5b3: sipush 18705
      // 5b6: sipush -888
      // 5b9: invokestatic com/larpclient/s5.a (II)Ljava/lang/String;
      // 5bc: invokevirtual java/lang/String.length ()I
      // 5bf: if_icmpge 633
      // 5c2: dload 7
      // 5c4: ldc2_w 3.78
      // 5c7: dsub
      // 5c8: iload 38
      // 5ca: i2d
      // 5cb: ldc2_w 0.024
      // 5ce: dmul
      // 5cf: dsub
      // 5d0: ldc2_w 0.6
      // 5d3: ddiv
      // 5d4: invokestatic com/larpclient/s5.w (D)D
      // 5d7: dstore 39
      // 5d9: iload 6
      // 5db: aload 5
      // 5dd: sipush 18864
      // 5e0: sipush 23854
      // 5e3: invokestatic com/larpclient/s5.a (II)Ljava/lang/String;
      // 5e6: iload 38
      // 5e8: invokevirtual java/lang/String.charAt (I)C
      // 5eb: ldc2_w 480.0
      // 5ee: iload 38
      // 5f0: i2d
      // 5f1: sipush 18864
      // 5f4: sipush 23854
      // 5f7: invokestatic com/larpclient/s5.a (II)Ljava/lang/String;
      // 5fa: invokevirtual java/lang/String.length ()I
      // 5fd: bipush 1
      // 5fe: isub
      // 5ff: i2d
      // 600: ldc2_w 2.0
      // 603: ddiv
      // 604: dsub
      // 605: ldc2_w 9.1
      // 608: dmul
      // 609: dadd
      // 60a: ldc2_w 438.0
      // 60d: dconst_1
      // 60e: dload 39
      // 610: dsub
      // 611: ldc2_w 6.0
      // 614: dmul
      // 615: dadd
      // 616: ldc2_w 11.4
      // 619: ldc2_w 19.0
      // 61c: dload 3
      // 61d: dload 39
      // 61f: dmul
      // 620: ldc2_w 0.93
      // 623: dconst_0
      // 624: invokestatic com/larpclient/s5.P (DDD)I
      // 627: bipush 1
      // 628: invokeinterface com/larpclient/s5$k.G (CDDDDIZ)V 12
      // 62d: iinc 38 1
      // 630: ifeq 5b1
      // 633: sipush 18939
      // 636: sipush 10198
      // 639: invokestatic com/larpclient/s5.a (II)Ljava/lang/String;
      // 63c: astore 38
      // 63e: iload 6
      // 640: dload 7
      // 642: ldc2_w 4.85
      // 645: dsub
      // 646: ldc2_w 0.65
      // 649: ddiv
      // 64a: invokestatic com/larpclient/s5.w (D)D
      // 64d: dload 3
      // 64e: dmul
      // 64f: dstore 39
      // 651: ifne 672
      // 654: iload 2
      // 655: ifeq 677
      // 658: dload 39
      // 65a: ldc2_w 0.57
      // 65d: ldc2_w 0.07
      // 660: dload 7
      // 662: ldc2_w 4.85
      // 665: dsub
      // 666: ldc2_w 1.25
      // 669: dmul
      // 66a: invokestatic java/lang/Math.sin (D)D
      // 66d: dmul
      // 66e: dadd
      // 66f: dmul
      // 670: dstore 39
      // 672: iload 6
      // 674: ifeq 67f
      // 677: dload 39
      // 679: ldc2_w 0.68
      // 67c: dmul
      // 67d: dstore 39
      // 67f: bipush 0
      // 680: istore 41
      // 682: iload 41
      // 684: aload 38
      // 686: invokevirtual java/lang/String.length ()I
      // 689: if_icmpge 6cd
      // 68c: aload 5
      // 68e: aload 38
      // 690: iload 41
      // 692: invokevirtual java/lang/String.charAt (I)C
      // 695: ldc2_w 480.0
      // 698: iload 41
      // 69a: i2d
      // 69b: aload 38
      // 69d: invokevirtual java/lang/String.length ()I
      // 6a0: bipush 1
      // 6a1: isub
      // 6a2: i2d
      // 6a3: ldc2_w 2.0
      // 6a6: ddiv
      // 6a7: dsub
      // 6a8: ldc2_w 5.7
      // 6ab: dmul
      // 6ac: dadd
      // 6ad: ldc2_w 496.0
      // 6b0: ldc2_w 7.1
      // 6b3: ldc2_w 11.8
      // 6b6: dload 39
      // 6b8: ldc2_w 0.85
      // 6bb: dconst_0
      // 6bc: invokestatic com/larpclient/s5.P (DDD)I
      // 6bf: bipush 1
      // 6c0: invokeinterface com/larpclient/s5$k.G (CDDDDIZ)V 12
      // 6c5: iload 6
      // 6c7: iinc 41 1
      // 6ca: ifeq 682
      // 6cd: return
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   @FunctionalInterface
   public interface k {
      void G(char var1, double var2, double var4, double var6, double var8, int var10, boolean var11);
   }

   private static final class q {
      final float[] C = new float[26000];
      final float[] s = new float[26000];
      final float[] M = new float[26000];
      final float[] E = new float[26000];
      final float[] Z = new float[26000];
      final float[] I = new float[26000];
      int Q;

      void R(double var1, double var3, double var5, double var7, double var9, double var11) {
         int var13 = this.Q++;
         this.C[var13] = (float)var1;
         this.s[var13] = (float)var3;
         this.M[var13] = (float)var5;
         this.E[var13] = (float)var7;
         this.Z[var13] = (float)var9;
         this.I[var13] = (float)var11;
      }

      boolean x(int var1, int var2) {
         return var1 >= 0 && var1 < 180 && var2 >= 0 && var2 < 180 && s5.i[var2].charAt(var1) == '1';
      }

      q() {
         for (int var1 = 0; var1 < 180; var1++) {
            for (int var2 = 0; var2 < 180; var2++) {
               if (this.x(var2, var1)) {
                  double var3 = (var2 - 89.5) * 1.78;
                  double var5 = (var1 - 89.5) * 1.78;
                  double var7 = (this.x(var2 - 2, var1) ? 1 : 0) - (this.x(var2 + 2, var1) ? 1 : 0);
                  double var9 = (this.x(var2, var1 - 2) ? 1 : 0) - (this.x(var2, var1 + 2) ? 1 : 0);
                  double var11 = Math.sqrt(var7 * var7 + var9 * var9 + 1.0);
                  this.R(var3, var5, 10.0, var7 / var11, var9 / var11, 1.0 / var11);
                  this.R(var3, var5, -10.0, 0.0, 0.0, -1.0);
                  if (!this.x(var2 - 1, var1) || !this.x(var2 + 1, var1) || !this.x(var2, var1 - 1) || !this.x(var2, var1 + 1)) {
                     double var13 = Math.max(1.0, Math.hypot(var7, var9));

                     for (int var15 = -2; var15 <= 2; var15++) {
                        this.R(var3, var5, var15 * 4, var7 / var13, var9 / var13, 0.0);
                     }
                  }
               }
            }
         }
      }
   }

   private static final class y {
      final float[] k = new float[19712];
      final float[] J = new float[19712];
      final boolean[] H = new boolean[19712];
      boolean n;

      void K() {
         Arrays.fill(this.k, Float.NEGATIVE_INFINITY);
         Arrays.fill(this.H, false);
      }
   }
}
