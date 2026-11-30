package com.larpclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class am extends ab {
   public String h;
   public boolean D;
   public boolean Z;
   public boolean m;
   public boolean c;
   public boolean V;
   public Boolean v;
   public Runnable l;
   public bf.z i = bf.z.x;
   public String e = "";
   public String s = "";
   public String N = "";
   public boolean U;
   public boolean O;
   public boolean q;
   public boolean X;
   public boolean Q;
   public boolean z;
   public boolean R;
   public boolean K;
   public Boolean Y;
   public Object E;
   public double W = 1.0;
   public double L = 1.0;
   public boolean I;
   private final Runnable M;
   private final sk u = new sk(0.0);
   private final sk o = new sk(0.0);
   private final sk B = new sk(0.0);
   private final sk t = new sk(0.0);
   private boolean P;
   private b0 A = b0.at(0.0, 0.0, mk.T(this.H));
   private long w;
   private long k;
   private float g;
   private float f;
   private float T;
   private static final int a = 8;
   private static final int n = 29;
   private static  String[] b;
   private static  String[] d;

   public b0 C() {
      return this.A;
   }

   public float X() {
      return this.T;
   }

   public double K(int var1, int var2) {
      boolean var3 = ab.j;
      am var10001 = this;
      if (!var3) {
         if (this.contains(var1, var2)) {
            return me.O(this.u, 1.0, 160);
         }

         var10001 = this;
      }

      if (!var3) {
         if (!var10001.G) {
            return me.O(this.u, 0.0, 160);
         }

         var10001 = this;
      }

      return var10001.S ? me.O(this.u, 1.0, 160) : me.O(this.u, 0.0, 160);
   }

   public am(String var1, Runnable var2) {
      this.h = var1;
      this.M = var2;
   }

   public static int e(int var0) {
      boolean var1 = ab.j;
      int var10000 = var0;
      if (!var1) {
         var10000 = var0 < 144 ? 18 : 34;
      }

      return var10000 + 14;
   }

   public int p() {
      boolean var1 = ab.j;
      int var10002 = (com.larpclient.DecompiledValues.integer(this.O));
      if (!var1) {
         var10002 = this.O ? 82 : 54;
      }

      return Math.max(1, this.y - var10002);
   }

   public int m() {
      return this.p + (this.x - 13) / 2;
   }

   @Override
   public void render(GuiGraphicsExtractor param1, int param2, int param3) {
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
      // 0000: getstatic com/larpclient/ab.j Z
      // 0003: istore 4
      // 0005: aload 0
      // 0006: iload 4
      // 0008: ifne 0013
      // 000b: getfield com/larpclient/am.C Z
      // 000e: ifne 0012
      // 0011: return
      // 0012: aload 0
      // 0013: iload 2
      // 0014: iload 3
      // 0015: invokevirtual com/larpclient/am.K (II)D
      // 0018: dstore 5
      // 001a: aload 0
      // 001b: getfield com/larpclient/am.o Lcom/larpclient/sk;
      // 001e: aload 0
      // 001f: iload 4
      // 0021: ifne 002b
      // 0024: getfield com/larpclient/am.D Z
      // 0027: ifeq 0035
      // 002a: aload 0
      // 002b: getfield com/larpclient/am.V Z
      // 002e: ifne 0035
      // 0031: dconst_1
      // 0032: goto 0036
      // 0035: dconst_0
      // 0036: sipush 180
      // 0039: invokestatic com/larpclient/me.O (Lcom/larpclient/sk;DI)D
      // 003c: dstore 7
      // 003e: aload 0
      // 003f: getfield com/larpclient/am.t Lcom/larpclient/sk;
      // 0042: invokestatic java/lang/System.nanoTime ()J
      // 0045: aload 0
      // 0046: getfield com/larpclient/am.w J
      // 0049: lcmp
      // 004a: ifge 0051
      // 004d: dconst_1
      // 004e: goto 0052
      // 0051: dconst_0
      // 0052: bipush 100
      // 0054: invokestatic com/larpclient/me.O (Lcom/larpclient/sk;DI)D
      // 0057: dstore 9
      // 0059: aload 0
      // 005a: iload 4
      // 005c: ifne 02c2
      // 005f: getfield com/larpclient/am.R Z
      // 0062: ifeq 02c1
      // 0065: aload 0
      // 0066: iload 4
      // 0068: ifne 0072
      // 006b: getfield com/larpclient/am.m Z
      // 006e: ifeq 0093
      // 0071: aload 0
      // 0072: iload 4
      // 0074: ifne 0084
      // 0077: getfield com/larpclient/am.c Z
      // 007a: ifeq 0083
      // 007d: sipush -24915
      // 0080: goto 0096
      // 0083: aload 0
      // 0084: getfield com/larpclient/am.H I
      // 0087: invokestatic com/larpclient/mk.T (I)I
      // 008a: getstatic com/larpclient/mk.l I
      // 008d: invokestatic com/larpclient/b0.readableAccent (II)I
      // 0090: goto 0096
      // 0093: getstatic com/larpclient/mk.P I
      // 0096: istore 11
      // 0098: aload 0
      // 0099: getfield com/larpclient/am.J Z
      // 009c: iload 4
      // 009e: ifne 00aa
      // 00a1: ifne 00a7
      // 00a4: dconst_0
      // 00a5: dstore 5
      // 00a7: getstatic com/larpclient/mk.v I
      // 00aa: istore 12
      // 00ac: aload 0
      // 00ad: iload 4
      // 00af: ifne 00f0
      // 00b2: getfield com/larpclient/am.m Z
      // 00b5: ifeq 00ef
      // 00b8: invokestatic com/larpclient/mk.Q ()Z
      // 00bb: iload 4
      // 00bd: ifne 00f3
      // 00c0: ifeq 00ef
      // 00c3: aload 1
      // 00c4: aload 0
      // 00c5: getfield com/larpclient/am.H I
      // 00c8: i2f
      // 00c9: aload 0
      // 00ca: getfield com/larpclient/am.p I
      // 00cd: i2f
      // 00ce: aload 0
      // 00cf: getfield com/larpclient/am.y I
      // 00d2: i2f
      // 00d3: aload 0
      // 00d4: getfield com/larpclient/am.x I
      // 00d7: i2f
      // 00d8: iload 12
      // 00da: i2f
      // 00db: ldc 5.0
      // 00dd: iload 11
      // 00df: ldc2_w 0.18
      // 00e2: ldc2_w 0.14
      // 00e5: dload 5
      // 00e7: dmul
      // 00e8: dadd
      // 00e9: invokestatic com/larpclient/gb.n (ID)I
      // 00ec: invokestatic com/larpclient/hm.B (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFFI)V
      // 00ef: aload 0
      // 00f0: getfield com/larpclient/am.m Z
      // 00f3: iload 4
      // 00f5: ifne 00fe
      // 00f8: ifne 0106
      // 00fb: invokestatic com/larpclient/mk.Q ()Z
      // 00fe: iload 4
      // 0100: ifne 0135
      // 0103: ifne 012f
      // 0106: aload 1
      // 0107: aload 0
      // 0108: getfield com/larpclient/am.H I
      // 010b: aload 0
      // 010c: getfield com/larpclient/am.p I
      // 010f: aload 0
      // 0110: getfield com/larpclient/am.y I
      // 0113: aload 0
      // 0114: getfield com/larpclient/am.x I
      // 0117: iload 12
      // 0119: iload 11
      // 011b: getstatic com/larpclient/mk.N I
      // 011e: dload 5
      // 0120: ldc2_w 0.15
      // 0123: dmul
      // 0124: invokestatic com/larpclient/gb.o (IID)I
      // 0127: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 012a: iload 4
      // 012c: ifeq 0195
      // 012f: dload 5
      // 0131: ldc2_w 0.001
      // 0134: dcmpl
      // 0135: ifle 015a
      // 0138: aload 1
      // 0139: aload 0
      // 013a: getfield com/larpclient/am.H I
      // 013d: aload 0
      // 013e: getfield com/larpclient/am.p I
      // 0141: aload 0
      // 0142: getfield com/larpclient/am.y I
      // 0145: aload 0
      // 0146: getfield com/larpclient/am.x I
      // 0149: iload 12
      // 014b: getstatic com/larpclient/mk.a I
      // 014e: dload 5
      // 0150: ldc2_w 0.045
      // 0153: dmul
      // 0154: invokestatic com/larpclient/gb.n (ID)I
      // 0157: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 015a: aload 1
      // 015b: aload 0
      // 015c: getfield com/larpclient/am.H I
      // 015f: i2f
      // 0160: aload 0
      // 0161: getfield com/larpclient/am.p I
      // 0164: i2f
      // 0165: aload 0
      // 0166: getfield com/larpclient/am.y I
      // 0169: i2f
      // 016a: aload 0
      // 016b: getfield com/larpclient/am.x I
      // 016e: i2f
      // 016f: iload 12
      // 0171: i2f
      // 0172: getstatic com/larpclient/mk.G I
      // 0175: ldc2_w 1.3
      // 0178: dload 5
      // 017a: ldc2_w 0.7
      // 017d: dmul
      // 017e: dadd
      // 017f: invokestatic com/larpclient/gb.b (ID)I
      // 0182: getstatic com/larpclient/mk.I I
      // 0185: ldc2_w 1.6
      // 0188: dload 5
      // 018a: ldc2_w 0.9
      // 018d: dmul
      // 018e: dadd
      // 018f: invokestatic com/larpclient/gb.b (ID)I
      // 0192: invokestatic com/larpclient/bo.J (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFII)V
      // 0195: aload 0
      // 0196: iload 4
      // 0198: ifne 01a8
      // 019b: getfield com/larpclient/am.J Z
      // 019e: ifne 01a7
      // 01a1: getstatic com/larpclient/mk.d I
      // 01a4: goto 01ec
      // 01a7: aload 0
      // 01a8: iload 4
      // 01aa: ifne 01bc
      // 01ad: getfield com/larpclient/am.m Z
      // 01b0: ifeq 01bb
      // 01b3: iload 11
      // 01b5: invokestatic com/larpclient/b0.controlInk (I)I
      // 01b8: goto 01ec
      // 01bb: aload 0
      // 01bc: getfield com/larpclient/am.c Z
      // 01bf: iload 4
      // 01c1: ifne 01d0
      // 01c4: ifeq 01cd
      // 01c7: sipush -24915
      // 01ca: goto 01ec
      // 01cd: getstatic com/larpclient/mk.D I
      // 01d0: getstatic com/larpclient/mk.a I
      // 01d3: aload 0
      // 01d4: getfield com/larpclient/am.E Ljava/lang/Object;
      // 01d7: ifnull 01e7
      // 01da: ldc2_w 0.7
      // 01dd: ldc2_w 0.3
      // 01e0: dload 5
      // 01e2: dmul
      // 01e3: dadd
      // 01e4: goto 01e9
      // 01e7: dload 5
      // 01e9: invokestatic com/larpclient/gb.o (IID)I
      // 01ec: istore 13
      // 01ee: aload 0
      // 01ef: iload 4
      // 01f1: ifne 0231
      // 01f4: getfield com/larpclient/am.s Ljava/lang/String;
      // 01f7: invokevirtual java/lang/String.isEmpty ()Z
      // 01fa: ifne 022d
      // 01fd: aload 1
      // 01fe: aload 0
      // 01ff: getfield com/larpclient/am.s Ljava/lang/String;
      // 0202: invokestatic com/larpclient/p9.K (Ljava/lang/String;)Lnet/minecraft/resources/Identifier;
      // 0205: aload 0
      // 0206: getfield com/larpclient/am.H I
      // 0209: aload 0
      // 020a: getfield com/larpclient/am.y I
      // 020d: bipush 10
      // 020f: isub
      // 0210: bipush 2
      // 0211: idiv
      // 0212: iadd
      // 0213: aload 0
      // 0214: getfield com/larpclient/am.p I
      // 0217: aload 0
      // 0218: getfield com/larpclient/am.x I
      // 021b: bipush 10
      // 021d: isub
      // 021e: bipush 2
      // 021f: idiv
      // 0220: iadd
      // 0221: bipush 10
      // 0223: iload 13
      // 0225: invokestatic com/larpclient/p9.u (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;IIII)V
      // 0228: iload 4
      // 022a: ifeq 0297
      // 022d: aload 0
      // 022e: getfield com/larpclient/am.E Ljava/lang/Object;
      // 0231: ifnull 023a
      // 0234: getstatic com/larpclient/ri$r.S Lcom/larpclient/ri$r;
      // 0237: goto 023d
      // 023a: getstatic com/larpclient/ri$r.d Lcom/larpclient/ri$r;
      // 023d: astore 14
      // 023f: aload 0
      // 0240: getfield com/larpclient/am.h Ljava/lang/String;
      // 0243: aload 0
      // 0244: getfield com/larpclient/am.y I
      // 0247: bipush 8
      // 0249: isub
      // 024a: aload 14
      // 024c: invokestatic com/larpclient/ri.m (Ljava/lang/String;ILcom/larpclient/ri$r;)Ljava/lang/String;
      // 024f: astore 15
      // 0251: invokestatic com/larpclient/mk.Q ()Z
      // 0254: iload 4
      // 0256: ifne 0276
      // 0259: ifeq 0272
      // 025c: aload 0
      // 025d: getfield com/larpclient/am.H I
      // 0260: aload 0
      // 0261: getfield com/larpclient/am.y I
      // 0264: aload 15
      // 0266: aload 14
      // 0268: invokestatic com/larpclient/ri.p (Ljava/lang/String;Lcom/larpclient/ri$r;)I
      // 026b: isub
      // 026c: bipush 2
      // 026d: idiv
      // 026e: iadd
      // 026f: goto 0278
      // 0272: aload 0
      // 0273: getfield com/larpclient/am.H I
      // 0276: bipush 4
      // 0277: iadd
      // 0278: istore 16
      // 027a: aload 1
      // 027b: aload 15
      // 027d: iload 16
      // 027f: aload 0
      // 0280: getfield com/larpclient/am.p I
      // 0283: aload 0
      // 0284: getfield com/larpclient/am.x I
      // 0287: aload 14
      // 0289: invokevirtual com/larpclient/ri$r.p ()I
      // 028c: isub
      // 028d: bipush 2
      // 028e: idiv
      // 028f: iadd
      // 0290: iload 13
      // 0292: aload 14
      // 0294: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 0297: aload 0
      // 0298: iload 4
      // 029a: ifne 02a4
      // 029d: getfield com/larpclient/am.G Z
      // 02a0: ifeq 02c0
      // 02a3: aload 0
      // 02a4: getfield com/larpclient/am.S Z
      // 02a7: ifeq 02c0
      // 02aa: aload 1
      // 02ab: aload 0
      // 02ac: getfield com/larpclient/am.H I
      // 02af: aload 0
      // 02b0: getfield com/larpclient/am.p I
      // 02b3: aload 0
      // 02b4: getfield com/larpclient/am.y I
      // 02b7: aload 0
      // 02b8: getfield com/larpclient/am.x I
      // 02bb: iload 12
      // 02bd: invokestatic com/larpclient/hm.B (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 02c0: return
      // 02c1: aload 0
      // 02c2: iload 4
      // 02c4: ifne 0439
      // 02c7: getfield com/larpclient/am.z Z
      // 02ca: ifeq 0438
      // 02cd: invokestatic com/larpclient/mk.Q ()Z
      // 02d0: iload 4
      // 02d2: ifne 02db
      // 02d5: ifeq 02de
      // 02d8: getstatic com/larpclient/mk.n I
      // 02db: goto 02e0
      // 02de: bipush 6
      // 02e0: istore 11
      // 02e2: iload 4
      // 02e4: ifne 0325
      // 02e7: invokestatic com/larpclient/mk.Q ()Z
      // 02ea: ifeq 032a
      // 02ed: aload 1
      // 02ee: aload 0
      // 02ef: getfield com/larpclient/am.H I
      // 02f2: aload 0
      // 02f3: getfield com/larpclient/am.p I
      // 02f6: aload 0
      // 02f7: getfield com/larpclient/am.y I
      // 02fa: aload 0
      // 02fb: getfield com/larpclient/am.x I
      // 02fe: iload 11
      // 0300: getstatic com/larpclient/mk.xf I
      // 0303: getstatic com/larpclient/mk.N I
      // 0306: dload 5
      // 0308: invokestatic com/larpclient/gb.o (IID)I
      // 030b: ldc2_w 0.075
      // 030e: ldc2_w 0.03
      // 0311: dload 5
      // 0313: dmul
      // 0314: dadd
      // 0315: invokestatic com/larpclient/hm.Q (ID)I
      // 0318: ldc2_w 0.4
      // 031b: ldc2_w 0.6
      // 031e: dload 5
      // 0320: dmul
      // 0321: dadd
      // 0322: invokestatic com/larpclient/hm.H (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIIID)V
      // 0325: iload 4
      // 0327: ifeq 034f
      // 032a: aload 1
      // 032b: aload 0
      // 032c: getfield com/larpclient/am.H I
      // 032f: aload 0
      // 0330: getfield com/larpclient/am.p I
      // 0333: aload 0
      // 0334: getfield com/larpclient/am.y I
      // 0337: aload 0
      // 0338: getfield com/larpclient/am.x I
      // 033b: iload 11
      // 033d: getstatic com/larpclient/mk.l I
      // 0340: getstatic com/larpclient/mk.N I
      // 0343: dload 5
      // 0345: ldc2_w 0.35
      // 0348: dmul
      // 0349: invokestatic com/larpclient/gb.o (IID)I
      // 034c: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 034f: aload 0
      // 0350: getfield com/larpclient/am.y I
      // 0353: invokestatic com/larpclient/am.e (I)I
      // 0356: istore 12
      // 0358: iload 12
      // 035a: bipush 14
      // 035c: isub
      // 035d: istore 13
      // 035f: aload 1
      // 0360: aload 0
      // 0361: getfield com/larpclient/am.H I
      // 0364: bipush 7
      // 0366: iadd
      // 0367: aload 0
      // 0368: getfield com/larpclient/am.p I
      // 036b: bipush 7
      // 036d: iadd
      // 036e: iload 13
      // 0370: iload 13
      // 0372: bipush 6
      // 0374: getstatic com/larpclient/mk.h I
      // 0377: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 037a: aload 1
      // 037b: getstatic net/minecraft/client/renderer/RenderPipelines.GUI_TEXTURED Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 037e: sipush -4794
      // 0381: sipush 23349
      // 0384: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 0387: sipush -4796
      // 038a: sipush -22224
      // 038d: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 0390: invokestatic net/minecraft/resources/Identifier.fromNamespaceAndPath (Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/resources/Identifier;
      // 0393: aload 0
      // 0394: getfield com/larpclient/am.H I
      // 0397: bipush 7
      // 0399: iadd
      // 039a: aload 0
      // 039b: getfield com/larpclient/am.p I
      // 039e: bipush 7
      // 03a0: iadd
      // 03a1: fconst_0
      // 03a2: fconst_0
      // 03a3: iload 13
      // 03a5: iload 13
      // 03a7: bipush 64
      // 03a9: bipush 64
      // 03ab: bipush 64
      // 03ad: bipush 64
      // 03af: bipush -1
      // 03b0: invokestatic com/larpclient/g5.q (I)I
      // 03b3: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.blit (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIIIII)V
      // 03b6: aload 1
      // 03b7: aload 0
      // 03b8: getfield com/larpclient/am.h Ljava/lang/String;
      // 03bb: aload 0
      // 03bc: getfield com/larpclient/am.y I
      // 03bf: iload 12
      // 03c1: isub
      // 03c2: bipush 7
      // 03c4: isub
      // 03c5: getstatic com/larpclient/ri$r.x Lcom/larpclient/ri$r;
      // 03c8: invokestatic com/larpclient/ri.m (Ljava/lang/String;ILcom/larpclient/ri$r;)Ljava/lang/String;
      // 03cb: aload 0
      // 03cc: getfield com/larpclient/am.H I
      // 03cf: iload 12
      // 03d1: iadd
      // 03d2: aload 0
      // 03d3: getfield com/larpclient/am.p I
      // 03d6: bipush 6
      // 03d8: iadd
      // 03d9: getstatic com/larpclient/mk.a I
      // 03dc: getstatic com/larpclient/ri$r.x Lcom/larpclient/ri$r;
      // 03df: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 03e2: aload 1
      // 03e3: aload 0
      // 03e4: getfield com/larpclient/am.e Ljava/lang/String;
      // 03e7: aload 0
      // 03e8: getfield com/larpclient/am.y I
      // 03eb: iload 12
      // 03ed: isub
      // 03ee: bipush 7
      // 03f0: isub
      // 03f1: getstatic com/larpclient/ri$r.d Lcom/larpclient/ri$r;
      // 03f4: invokestatic com/larpclient/ri.m (Ljava/lang/String;ILcom/larpclient/ri$r;)Ljava/lang/String;
      // 03f7: aload 0
      // 03f8: getfield com/larpclient/am.H I
      // 03fb: iload 12
      // 03fd: iadd
      // 03fe: aload 0
      // 03ff: getfield com/larpclient/am.p I
      // 0402: bipush 19
      // 0404: iadd
      // 0405: getstatic com/larpclient/mk.D I
      // 0408: getstatic com/larpclient/ri$r.d Lcom/larpclient/ri$r;
      // 040b: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 040e: aload 0
      // 040f: iload 4
      // 0411: ifne 041b
      // 0414: getfield com/larpclient/am.G Z
      // 0417: ifeq 0437
      // 041a: aload 0
      // 041b: getfield com/larpclient/am.S Z
      // 041e: ifeq 0437
      // 0421: aload 1
      // 0422: aload 0
      // 0423: getfield com/larpclient/am.H I
      // 0426: aload 0
      // 0427: getfield com/larpclient/am.p I
      // 042a: aload 0
      // 042b: getfield com/larpclient/am.y I
      // 042e: aload 0
      // 042f: getfield com/larpclient/am.x I
      // 0432: iload 11
      // 0434: invokestatic com/larpclient/hm.B (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 0437: return
      // 0438: aload 0
      // 0439: iload 4
      // 043b: ifne 044f
      // 043e: getfield com/larpclient/am.q Z
      // 0441: ifeq 044e
      // 0444: aload 0
      // 0445: aload 1
      // 0446: dload 5
      // 0448: dload 9
      // 044a: invokevirtual com/larpclient/am.x (Lnet/minecraft/client/gui/GuiGraphicsExtractor;DD)V
      // 044d: return
      // 044e: aload 0
      // 044f: iload 4
      // 0451: ifne 0467
      // 0454: getfield com/larpclient/am.X Z
      // 0457: ifeq 0466
      // 045a: aload 0
      // 045b: aload 1
      // 045c: dload 5
      // 045e: dload 7
      // 0460: dload 9
      // 0462: invokevirtual com/larpclient/am.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;DDD)V
      // 0465: return
      // 0466: aload 0
      // 0467: iload 4
      // 0469: ifne 048b
      // 046c: getfield com/larpclient/am.U Z
      // 046f: ifeq 048a
      // 0472: aload 0
      // 0473: iload 4
      // 0475: ifne 048b
      // 0478: getfield com/larpclient/am.Q Z
      // 047b: ifeq 048a
      // 047e: aload 0
      // 047f: aload 1
      // 0480: dload 5
      // 0482: dload 7
      // 0484: dload 9
      // 0486: invokevirtual com/larpclient/am.S (Lnet/minecraft/client/gui/GuiGraphicsExtractor;DDD)V
      // 0489: return
      // 048a: aload 0
      // 048b: iload 4
      // 048d: ifne 04be
      // 0490: getfield com/larpclient/am.P Z
      // 0493: ifne 04bd
      // 0496: aload 0
      // 0497: iload 4
      // 0499: ifne 04be
      // 049c: getfield com/larpclient/am.v Ljava/lang/Boolean;
      // 049f: ifnull 04bd
      // 04a2: aload 0
      // 04a3: getfield com/larpclient/am.B Lcom/larpclient/sk;
      // 04a6: aload 0
      // 04a7: getfield com/larpclient/am.v Ljava/lang/Boolean;
      // 04aa: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 04ad: ifeq 04b4
      // 04b0: dconst_1
      // 04b1: goto 04b5
      // 04b4: dconst_0
      // 04b5: invokevirtual com/larpclient/sk.r (D)V
      // 04b8: aload 0
      // 04b9: bipush 1
      // 04ba: putfield com/larpclient/am.P Z
      // 04bd: aload 0
      // 04be: getfield com/larpclient/am.B Lcom/larpclient/sk;
      // 04c1: getstatic java/lang/Boolean.TRUE Ljava/lang/Boolean;
      // 04c4: aload 0
      // 04c5: getfield com/larpclient/am.v Ljava/lang/Boolean;
      // 04c8: invokevirtual java/lang/Boolean.equals (Ljava/lang/Object;)Z
      // 04cb: ifeq 04d2
      // 04ce: dconst_1
      // 04cf: goto 04d3
      // 04d2: dconst_0
      // 04d3: sipush 180
      // 04d6: invokestatic com/larpclient/me.O (Lcom/larpclient/sk;DI)D
      // 04d9: dstore 11
      // 04db: aload 1
      // 04dc: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 04df: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 04e2: pop
      // 04e3: aload 0
      // 04e4: iload 4
      // 04e6: ifne 09d9
      // 04e9: getfield com/larpclient/am.U Z
      // 04ec: ifeq 09d8
      // 04ef: invokestatic com/larpclient/mk.Q ()Z
      // 04f2: iload 4
      // 04f4: ifne 09e1
      // 04f7: ifeq 09d8
      // 04fa: aload 0
      // 04fb: dload 11
      // 04fd: dload 5
      // 04ff: aload 0
      // 0500: getfield com/larpclient/am.H I
      // 0503: invokestatic com/larpclient/mk.T (I)I
      // 0506: invokestatic com/larpclient/b0.at (DDI)Lcom/larpclient/b0;
      // 0509: putfield com/larpclient/am.A Lcom/larpclient/b0;
      // 050c: invokestatic com/larpclient/mk.a ()Lcom/larpclient/mk$v;
      // 050f: astore 13
      // 0511: aload 0
      // 0512: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 0515: invokevirtual com/larpclient/b0.accent ()I
      // 0518: istore 14
      // 051a: aload 13
      // 051c: invokevirtual com/larpclient/mk$v.enabled ()Ljava/lang/String;
      // 051f: sipush -4788
      // 0522: sipush 10721
      // 0525: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 0528: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 052b: istore 15
      // 052d: iload 15
      // 052f: iload 4
      // 0531: ifne 0551
      // 0534: ifne 0550
      // 0537: aload 13
      // 0539: invokevirtual com/larpclient/mk$v.enabled ()Ljava/lang/String;
      // 053c: sipush -4789
      // 053f: sipush -8806
      // 0542: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 0545: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0548: iload 4
      // 054a: ifne 0551
      // 054d: ifeq 0554
      // 0550: bipush 1
      // 0551: goto 0555
      // 0554: bipush 0
      // 0555: istore 16
      // 0557: getstatic com/larpclient/mk.n I
      // 055a: istore 17
      // 055c: aload 0
      // 055d: aload 13
      // 055f: invokevirtual com/larpclient/mk$v.hoverLift ()Z
      // 0562: ifeq 056b
      // 0565: dload 5
      // 0567: d2f
      // 0568: goto 056c
      // 056b: fconst_0
      // 056c: putfield com/larpclient/am.T F
      // 056f: aload 1
      // 0570: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0573: fconst_0
      // 0574: aload 0
      // 0575: getfield com/larpclient/am.T F
      // 0578: fneg
      // 0579: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 057c: pop
      // 057d: aload 0
      // 057e: getfield com/larpclient/am.T F
      // 0581: ldc_w 0.01
      // 0584: fcmpl
      // 0585: iload 4
      // 0587: ifne 05e3
      // 058a: ifle 05e1
      // 058d: aload 13
      // 058f: invokevirtual com/larpclient/mk$v.card ()Ljava/lang/String;
      // 0592: sipush -4798
      // 0595: sipush -10984
      // 0598: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 059b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 059e: iload 4
      // 05a0: ifne 05e3
      // 05a3: ifne 05e1
      // 05a6: aload 1
      // 05a7: aload 0
      // 05a8: getfield com/larpclient/am.H I
      // 05ab: i2f
      // 05ac: aload 0
      // 05ad: getfield com/larpclient/am.p I
      // 05b0: i2f
      // 05b1: aload 0
      // 05b2: getfield com/larpclient/am.y I
      // 05b5: i2f
      // 05b6: aload 0
      // 05b7: getfield com/larpclient/am.x I
      // 05ba: i2f
      // 05bb: iload 17
      // 05bd: i2f
      // 05be: ldc 5.0
      // 05c0: getstatic com/larpclient/mk.xY I
      // 05c3: ldc2_w 0.25
      // 05c6: aload 0
      // 05c7: getfield com/larpclient/am.T F
      // 05ca: f2d
      // 05cb: dmul
      // 05cc: invokestatic com/larpclient/gb.b (ID)I
      // 05cf: getstatic com/larpclient/mk.xY I
      // 05d2: ldc2_w 0.6
      // 05d5: aload 0
      // 05d6: getfield com/larpclient/am.T F
      // 05d9: f2d
      // 05da: dmul
      // 05db: invokestatic com/larpclient/gb.b (ID)I
      // 05de: invokestatic com/larpclient/bo.g (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFFII)V
      // 05e1: iload 15
      // 05e3: iload 4
      // 05e5: ifne 05f1
      // 05e8: ifeq 061d
      // 05eb: dload 11
      // 05ed: ldc2_w 0.01
      // 05f0: dcmpl
      // 05f1: ifle 061d
      // 05f4: aload 1
      // 05f5: aload 0
      // 05f6: getfield com/larpclient/am.H I
      // 05f9: i2f
      // 05fa: aload 0
      // 05fb: getfield com/larpclient/am.p I
      // 05fe: i2f
      // 05ff: aload 0
      // 0600: getfield com/larpclient/am.y I
      // 0603: i2f
      // 0604: aload 0
      // 0605: getfield com/larpclient/am.x I
      // 0608: i2f
      // 0609: iload 17
      // 060b: i2f
      // 060c: ldc_w 9.0
      // 060f: iload 14
      // 0611: ldc2_w 0.14
      // 0614: dload 11
      // 0616: dmul
      // 0617: invokestatic com/larpclient/gb.n (ID)I
      // 061a: invokestatic com/larpclient/hm.B (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFFI)V
      // 061d: aload 13
      // 061f: invokevirtual com/larpclient/mk$v.card ()Ljava/lang/String;
      // 0622: astore 18
      // 0624: bipush -1
      // 0625: istore 19
      // 0627: aload 18
      // 0629: invokevirtual java/lang/String.hashCode ()I
      // 062c: iload 4
      // 062e: ifne 0685
      // 0631: lookupswitch 82 2 2192281 57 558407714 27
      // 064c: aload 18
      // 064e: sipush -4800
      // 0651: sipush 25013
      // 0654: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 0657: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 065a: iload 4
      // 065c: ifne 0685
      // 065f: ifeq 0683
      // 0662: bipush 0
      // 0663: istore 19
      // 0665: iload 4
      // 0667: ifeq 0683
      // 066a: aload 18
      // 066c: sipush -4791
      // 066f: sipush -19107
      // 0672: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 0675: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0678: iload 4
      // 067a: ifne 0685
      // 067d: ifeq 0683
      // 0680: bipush 1
      // 0681: istore 19
      // 0683: iload 19
      // 0685: iload 4
      // 0687: ifne 06aa
      // 068a: lookupswitch 119 2 0 26 1 79
      // 06a4: dload 5
      // 06a6: ldc2_w 0.001
      // 06a9: dcmpl
      // 06aa: iload 4
      // 06ac: ifne 0720
      // 06af: ifle 071e
      // 06b2: aload 1
      // 06b3: aload 0
      // 06b4: getfield com/larpclient/am.H I
      // 06b7: aload 0
      // 06b8: getfield com/larpclient/am.p I
      // 06bb: aload 0
      // 06bc: getfield com/larpclient/am.y I
      // 06bf: aload 0
      // 06c0: getfield com/larpclient/am.x I
      // 06c3: iload 17
      // 06c5: getstatic com/larpclient/mk.a I
      // 06c8: ldc2_w 0.035
      // 06cb: dload 5
      // 06cd: dmul
      // 06ce: invokestatic com/larpclient/gb.n (ID)I
      // 06d1: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 06d4: iload 4
      // 06d6: ifeq 071e
      // 06d9: aload 1
      // 06da: aload 0
      // 06db: getfield com/larpclient/am.H I
      // 06de: aload 0
      // 06df: getfield com/larpclient/am.p I
      // 06e2: aload 0
      // 06e3: getfield com/larpclient/am.y I
      // 06e6: aload 0
      // 06e7: getfield com/larpclient/am.x I
      // 06ea: iload 17
      // 06ec: aload 0
      // 06ed: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 06f0: invokevirtual com/larpclient/b0.background ()I
      // 06f3: ldc2_w 0.75
      // 06f6: invokestatic com/larpclient/gb.b (ID)I
      // 06f9: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 06fc: iload 4
      // 06fe: ifeq 071e
      // 0701: aload 1
      // 0702: aload 0
      // 0703: getfield com/larpclient/am.H I
      // 0706: aload 0
      // 0707: getfield com/larpclient/am.p I
      // 070a: aload 0
      // 070b: getfield com/larpclient/am.y I
      // 070e: aload 0
      // 070f: getfield com/larpclient/am.x I
      // 0712: iload 17
      // 0714: aload 0
      // 0715: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 0718: invokevirtual com/larpclient/b0.background ()I
      // 071b: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 071e: iload 16
      // 0720: iload 4
      // 0722: ifne 0787
      // 0725: ifeq 0771
      // 0728: dload 11
      // 072a: ldc2_w 0.01
      // 072d: dcmpl
      // 072e: iload 4
      // 0730: ifne 0787
      // 0733: ifle 0771
      // 0736: aload 1
      // 0737: aload 0
      // 0738: getfield com/larpclient/am.H I
      // 073b: i2f
      // 073c: aload 0
      // 073d: getfield com/larpclient/am.p I
      // 0740: i2f
      // 0741: aload 0
      // 0742: getfield com/larpclient/am.y I
      // 0745: i2f
      // 0746: ldc_w 0.7
      // 0749: fmul
      // 074a: aload 0
      // 074b: getfield com/larpclient/am.x I
      // 074e: i2f
      // 074f: iload 17
      // 0751: i2f
      // 0752: iload 14
      // 0754: iload 15
      // 0756: ifeq 075f
      // 0759: ldc2_w 0.15
      // 075c: goto 0762
      // 075f: ldc2_w 0.22
      // 0762: dload 11
      // 0764: dmul
      // 0765: invokestatic com/larpclient/gb.n (ID)I
      // 0768: iload 14
      // 076a: dconst_0
      // 076b: invokestatic com/larpclient/gb.n (ID)I
      // 076e: invokestatic com/larpclient/bo.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFII)V
      // 0771: aload 13
      // 0773: invokevirtual com/larpclient/mk$v.card ()Ljava/lang/String;
      // 0776: iload 4
      // 0778: ifne 078f
      // 077b: sipush -4791
      // 077e: sipush -19107
      // 0781: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 0784: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0787: ifne 07f8
      // 078a: aload 13
      // 078c: invokevirtual com/larpclient/mk$v.card ()Ljava/lang/String;
      // 078f: sipush -4795
      // 0792: sipush 16983
      // 0795: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 0798: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 079b: ifeq 07a4
      // 079e: ldc2_w 0.85
      // 07a1: goto 07a7
      // 07a4: ldc2_w 0.55
      // 07a7: ldc2_w 0.25
      // 07aa: dload 5
      // 07ac: dmul
      // 07ad: dadd
      // 07ae: dstore 18
      // 07b0: getstatic com/larpclient/mk.j I
      // 07b3: dload 18
      // 07b5: invokestatic com/larpclient/gb.n (ID)I
      // 07b8: iload 14
      // 07ba: ldc2_w 0.55
      // 07bd: iload 4
      // 07bf: ifne 07d0
      // 07c2: invokestatic com/larpclient/gb.n (ID)I
      // 07c5: iload 16
      // 07c7: ifeq 07d3
      // 07ca: ldc2_w 0.8
      // 07cd: dload 11
      // 07cf: dmul
      // 07d0: goto 07d4
      // 07d3: dconst_0
      // 07d4: invokestatic com/larpclient/gb.o (IID)I
      // 07d7: istore 20
      // 07d9: aload 1
      // 07da: aload 0
      // 07db: getfield com/larpclient/am.H I
      // 07de: i2f
      // 07df: aload 0
      // 07e0: getfield com/larpclient/am.p I
      // 07e3: i2f
      // 07e4: aload 0
      // 07e5: getfield com/larpclient/am.y I
      // 07e8: i2f
      // 07e9: aload 0
      // 07ea: getfield com/larpclient/am.x I
      // 07ed: i2f
      // 07ee: iload 17
      // 07f0: i2f
      // 07f1: iload 20
      // 07f3: iload 20
      // 07f5: invokestatic com/larpclient/bo.J (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFII)V
      // 07f8: invokestatic java/lang/System.nanoTime ()J
      // 07fb: aload 0
      // 07fc: getfield com/larpclient/am.k J
      // 07ff: lsub
      // 0800: l2d
      // 0801: ldc2_w 6.5E8
      // 0804: ddiv
      // 0805: dstore 18
      // 0807: invokestatic com/larpclient/me.R ()Z
      // 080a: iload 4
      // 080c: ifne 087c
      // 080f: ifeq 0876
      // 0812: aload 13
      // 0814: invokevirtual com/larpclient/mk$v.ripple ()Z
      // 0817: iload 4
      // 0819: ifne 087c
      // 081c: ifeq 0876
      // 081f: dload 18
      // 0821: dconst_1
      // 0822: iload 4
      // 0824: ifne 087b
      // 0827: dcmpg
      // 0828: ifge 0876
      // 082b: ldc_w 10.0
      // 082e: getstatic com/larpclient/sk$y.G Lcom/larpclient/sk$y;
      // 0831: dload 18
      // 0833: invokevirtual com/larpclient/sk$y.p (D)D
      // 0836: d2f
      // 0837: aload 0
      // 0838: getfield com/larpclient/am.y I
      // 083b: i2f
      // 083c: fmul
      // 083d: ldc_w 0.9
      // 0840: fmul
      // 0841: fadd
      // 0842: fstore 20
      // 0844: aload 1
      // 0845: aload 0
      // 0846: getfield com/larpclient/am.H I
      // 0849: i2f
      // 084a: aload 0
      // 084b: getfield com/larpclient/am.p I
      // 084e: i2f
      // 084f: aload 0
      // 0850: getfield com/larpclient/am.y I
      // 0853: i2f
      // 0854: aload 0
      // 0855: getfield com/larpclient/am.x I
      // 0858: i2f
      // 0859: iload 17
      // 085b: i2f
      // 085c: aload 0
      // 085d: getfield com/larpclient/am.g F
      // 0860: aload 0
      // 0861: getfield com/larpclient/am.f F
      // 0864: fload 20
      // 0866: iload 14
      // 0868: ldc2_w 0.22
      // 086b: dconst_1
      // 086c: dload 18
      // 086e: dsub
      // 086f: dmul
      // 0870: invokestatic com/larpclient/gb.n (ID)I
      // 0873: invokestatic com/larpclient/bo.F (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFFFFI)V
      // 0876: dload 7
      // 0878: ldc2_w 0.001
      // 087b: dcmpl
      // 087c: iload 4
      // 087e: ifne 092d
      // 0881: ifle 0906
      // 0884: aload 1
      // 0885: aload 0
      // 0886: getfield com/larpclient/am.H I
      // 0889: aload 0
      // 088a: getfield com/larpclient/am.p I
      // 088d: aload 0
      // 088e: getfield com/larpclient/am.y I
      // 0891: aload 0
      // 0892: getfield com/larpclient/am.x I
      // 0895: getstatic com/larpclient/mk.n I
      // 0898: getstatic com/larpclient/mk.a I
      // 089b: ldc2_w 0.045
      // 089e: dload 7
      // 08a0: dmul
      // 08a1: invokestatic com/larpclient/gb.n (ID)I
      // 08a4: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 08a7: aload 1
      // 08a8: aload 0
      // 08a9: getfield com/larpclient/am.H I
      // 08ac: i2f
      // 08ad: aload 0
      // 08ae: getfield com/larpclient/am.p I
      // 08b1: i2f
      // 08b2: aload 0
      // 08b3: getfield com/larpclient/am.y I
      // 08b6: i2f
      // 08b7: aload 0
      // 08b8: getfield com/larpclient/am.x I
      // 08bb: i2f
      // 08bc: getstatic com/larpclient/mk.n I
      // 08bf: i2f
      // 08c0: aload 0
      // 08c1: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 08c4: invokevirtual com/larpclient/b0.accent ()I
      // 08c7: ldc2_w 0.28
      // 08ca: dload 7
      // 08cc: dmul
      // 08cd: invokestatic com/larpclient/gb.n (ID)I
      // 08d0: aload 0
      // 08d1: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 08d4: invokevirtual com/larpclient/b0.accent ()I
      // 08d7: ldc2_w 0.18
      // 08da: dload 7
      // 08dc: dmul
      // 08dd: invokestatic com/larpclient/gb.n (ID)I
      // 08e0: invokestatic com/larpclient/bo.J (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFII)V
      // 08e3: aload 1
      // 08e4: aload 0
      // 08e5: getfield com/larpclient/am.H I
      // 08e8: aload 0
      // 08e9: getfield com/larpclient/am.p I
      // 08ec: aload 0
      // 08ed: getfield com/larpclient/am.y I
      // 08f0: aload 0
      // 08f1: getfield com/larpclient/am.x I
      // 08f4: getstatic com/larpclient/mk.n I
      // 08f7: aload 0
      // 08f8: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 08fb: invokevirtual com/larpclient/b0.accent ()I
      // 08fe: dload 7
      // 0900: invokestatic com/larpclient/gb.n (ID)I
      // 0903: invokestatic com/larpclient/hm.g (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 0906: aload 0
      // 0907: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 090a: invokevirtual com/larpclient/b0.subtitle ()I
      // 090d: aload 0
      // 090e: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 0911: invokevirtual com/larpclient/b0.title ()I
      // 0914: ldc2_w 0.75
      // 0917: ldc2_w 0.25
      // 091a: dload 5
      // 091c: dmul
      // 091d: dadd
      // 091e: invokestatic com/larpclient/gb.o (IID)I
      // 0921: aload 0
      // 0922: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 0925: invokevirtual com/larpclient/b0.title ()I
      // 0928: dload 11
      // 092a: invokestatic com/larpclient/gb.o (IID)I
      // 092d: istore 20
      // 092f: iload 4
      // 0931: ifne 09d3
      // 0934: aload 13
      // 0936: invokevirtual com/larpclient/mk$v.enabled ()Ljava/lang/String;
      // 0939: sipush -4792
      // 093c: sipush 2292
      // 093f: invokestatic com/larpclient/am.a (II)Ljava/lang/String;
      // 0942: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0945: ifeq 0953
      // 0948: iload 20
      // 094a: iload 14
      // 094c: dload 11
      // 094e: invokestatic com/larpclient/gb.o (IID)I
      // 0951: istore 20
      // 0953: aload 1
      // 0954: aload 0
      // 0955: getfield com/larpclient/am.h Ljava/lang/String;
      // 0958: aload 0
      // 0959: invokevirtual com/larpclient/am.p ()I
      // 095c: getstatic com/larpclient/ri$r.x Lcom/larpclient/ri$r;
      // 095f: invokestatic com/larpclient/ri.m (Ljava/lang/String;ILcom/larpclient/ri$r;)Ljava/lang/String;
      // 0962: aload 0
      // 0963: getfield com/larpclient/am.H I
      // 0966: bipush 12
      // 0968: iadd
      // 0969: aload 0
      // 096a: getfield com/larpclient/am.p I
      // 096d: aload 0
      // 096e: getfield com/larpclient/am.x I
      // 0971: bipush 2
      // 0972: idiv
      // 0973: iadd
      // 0974: bipush 12
      // 0976: isub
      // 0977: iload 20
      // 0979: getstatic com/larpclient/ri$r.x Lcom/larpclient/ri$r;
      // 097c: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 097f: aload 1
      // 0980: aload 0
      // 0981: getfield com/larpclient/am.e Ljava/lang/String;
      // 0984: aload 0
      // 0985: invokevirtual com/larpclient/am.p ()I
      // 0988: getstatic com/larpclient/ri$r.S Lcom/larpclient/ri$r;
      // 098b: invokestatic com/larpclient/ri.m (Ljava/lang/String;ILcom/larpclient/ri$r;)Ljava/lang/String;
      // 098e: aload 0
      // 098f: getfield com/larpclient/am.H I
      // 0992: bipush 12
      // 0994: iadd
      // 0995: aload 0
      // 0996: getfield com/larpclient/am.p I
      // 0999: aload 0
      // 099a: getfield com/larpclient/am.x I
      // 099d: bipush 2
      // 099e: idiv
      // 099f: iadd
      // 09a0: bipush 2
      // 09a1: iadd
      // 09a2: aload 0
      // 09a3: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 09a6: invokevirtual com/larpclient/b0.subtitle ()I
      // 09a9: getstatic com/larpclient/ri$r.S Lcom/larpclient/ri$r;
      // 09ac: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 09af: aload 1
      // 09b0: aload 0
      // 09b1: getfield com/larpclient/am.H I
      // 09b4: aload 0
      // 09b5: getfield com/larpclient/am.y I
      // 09b8: iadd
      // 09b9: bipush 32
      // 09bb: isub
      // 09bc: aload 0
      // 09bd: invokevirtual com/larpclient/am.m ()I
      // 09c0: dload 11
      // 09c2: aload 0
      // 09c3: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 09c6: invokevirtual com/larpclient/b0.accent ()I
      // 09c9: aload 0
      // 09ca: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 09cd: invokevirtual com/larpclient/b0.light ()Z
      // 09d0: invokestatic com/larpclient/hm.f (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIDIZ)V
      // 09d3: iload 4
      // 09d5: ifeq 1024
      // 09d8: aload 0
      // 09d9: iload 4
      // 09db: ifne 0af3
      // 09de: getfield com/larpclient/am.U Z
      // 09e1: ifeq 0af2
      // 09e4: aload 0
      // 09e5: dload 11
      // 09e7: dload 5
      // 09e9: aload 0
      // 09ea: getfield com/larpclient/am.H I
      // 09ed: invokestatic com/larpclient/mk.T (I)I
      // 09f0: invokestatic com/larpclient/b0.at (DDI)Lcom/larpclient/b0;
      // 09f3: putfield com/larpclient/am.A Lcom/larpclient/b0;
      // 09f6: iload 4
      // 09f8: ifne 0aed
      // 09fb: aload 1
      // 09fc: aload 0
      // 09fd: getfield com/larpclient/am.H I
      // 0a00: aload 0
      // 0a01: getfield com/larpclient/am.p I
      // 0a04: aload 0
      // 0a05: getfield com/larpclient/am.y I
      // 0a08: aload 0
      // 0a09: getfield com/larpclient/am.x I
      // 0a0c: getstatic com/larpclient/mk.n I
      // 0a0f: aload 0
      // 0a10: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 0a13: invokevirtual com/larpclient/b0.background ()I
      // 0a16: getstatic com/larpclient/mk.c I
      // 0a19: dload 7
      // 0a1b: invokestatic com/larpclient/gb.o (IID)I
      // 0a1e: ldc2_w 0.9
      // 0a21: dload 5
      // 0a23: ldc2_w 0.6
      // 0a26: dmul
      // 0a27: dadd
      // 0a28: invokestatic com/larpclient/hm.g (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIIID)V
      // 0a2b: dload 7
      // 0a2d: ldc2_w 0.001
      // 0a30: dcmpl
      // 0a31: ifle 0a68
      // 0a34: aload 1
      // 0a35: aload 0
      // 0a36: getfield com/larpclient/am.H I
      // 0a39: i2f
      // 0a3a: aload 0
      // 0a3b: getfield com/larpclient/am.p I
      // 0a3e: i2f
      // 0a3f: aload 0
      // 0a40: getfield com/larpclient/am.y I
      // 0a43: i2f
      // 0a44: aload 0
      // 0a45: getfield com/larpclient/am.x I
      // 0a48: i2f
      // 0a49: getstatic com/larpclient/mk.n I
      // 0a4c: i2f
      // 0a4d: getstatic com/larpclient/mk.a I
      // 0a50: ldc2_w 0.34
      // 0a53: dload 7
      // 0a55: dmul
      // 0a56: invokestatic com/larpclient/gb.n (ID)I
      // 0a59: getstatic com/larpclient/mk.a I
      // 0a5c: ldc2_w 0.26
      // 0a5f: dload 7
      // 0a61: dmul
      // 0a62: invokestatic com/larpclient/gb.n (ID)I
      // 0a65: invokestatic com/larpclient/bo.J (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFII)V
      // 0a68: aload 1
      // 0a69: aload 0
      // 0a6a: getfield com/larpclient/am.h Ljava/lang/String;
      // 0a6d: aload 0
      // 0a6e: invokevirtual com/larpclient/am.p ()I
      // 0a71: getstatic com/larpclient/ri$r.x Lcom/larpclient/ri$r;
      // 0a74: invokestatic com/larpclient/ri.m (Ljava/lang/String;ILcom/larpclient/ri$r;)Ljava/lang/String;
      // 0a77: aload 0
      // 0a78: getfield com/larpclient/am.H I
      // 0a7b: bipush 12
      // 0a7d: iadd
      // 0a7e: aload 0
      // 0a7f: getfield com/larpclient/am.p I
      // 0a82: aload 0
      // 0a83: getfield com/larpclient/am.x I
      // 0a86: bipush 2
      // 0a87: idiv
      // 0a88: iadd
      // 0a89: bipush 12
      // 0a8b: isub
      // 0a8c: aload 0
      // 0a8d: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 0a90: invokevirtual com/larpclient/b0.title ()I
      // 0a93: getstatic com/larpclient/ri$r.x Lcom/larpclient/ri$r;
      // 0a96: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 0a99: aload 1
      // 0a9a: aload 0
      // 0a9b: getfield com/larpclient/am.e Ljava/lang/String;
      // 0a9e: aload 0
      // 0a9f: invokevirtual com/larpclient/am.p ()I
      // 0aa2: getstatic com/larpclient/ri$r.S Lcom/larpclient/ri$r;
      // 0aa5: invokestatic com/larpclient/ri.m (Ljava/lang/String;ILcom/larpclient/ri$r;)Ljava/lang/String;
      // 0aa8: aload 0
      // 0aa9: getfield com/larpclient/am.H I
      // 0aac: bipush 12
      // 0aae: iadd
      // 0aaf: aload 0
      // 0ab0: getfield com/larpclient/am.p I
      // 0ab3: aload 0
      // 0ab4: getfield com/larpclient/am.x I
      // 0ab7: bipush 2
      // 0ab8: idiv
      // 0ab9: iadd
      // 0aba: bipush 2
      // 0abb: iadd
      // 0abc: aload 0
      // 0abd: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 0ac0: invokevirtual com/larpclient/b0.subtitle ()I
      // 0ac3: getstatic com/larpclient/ri$r.S Lcom/larpclient/ri$r;
      // 0ac6: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 0ac9: aload 1
      // 0aca: aload 0
      // 0acb: getfield com/larpclient/am.H I
      // 0ace: aload 0
      // 0acf: getfield com/larpclient/am.y I
      // 0ad2: iadd
      // 0ad3: bipush 32
      // 0ad5: isub
      // 0ad6: aload 0
      // 0ad7: invokevirtual com/larpclient/am.m ()I
      // 0ada: dload 11
      // 0adc: aload 0
      // 0add: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 0ae0: invokevirtual com/larpclient/b0.accent ()I
      // 0ae3: aload 0
      // 0ae4: getfield com/larpclient/am.A Lcom/larpclient/b0;
      // 0ae7: invokevirtual com/larpclient/b0.light ()Z
      // 0aea: invokestatic com/larpclient/hm.f (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIDIZ)V
      // 0aed: iload 4
      // 0aef: ifeq 1024
      // 0af2: aload 0
      // 0af3: iload 4
      // 0af5: ifne 0bba
      // 0af8: getfield com/larpclient/am.Y Ljava/lang/Boolean;
      // 0afb: ifnull 0bb9
      // 0afe: dload 5
      // 0b00: ldc2_w 0.001
      // 0b03: dcmpl
      // 0b04: iload 4
      // 0b06: ifne 0b33
      // 0b09: ifle 0b2f
      // 0b0c: aload 1
      // 0b0d: aload 0
      // 0b0e: getfield com/larpclient/am.H I
      // 0b11: aload 0
      // 0b12: getfield com/larpclient/am.p I
      // 0b15: aload 0
      // 0b16: getfield com/larpclient/am.y I
      // 0b19: aload 0
      // 0b1a: getfield com/larpclient/am.x I
      // 0b1d: getstatic com/larpclient/mk.v I
      // 0b20: getstatic com/larpclient/mk.a I
      // 0b23: dload 5
      // 0b25: ldc2_w 0.045
      // 0b28: dmul
      // 0b29: invokestatic com/larpclient/gb.n (ID)I
      // 0b2c: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 0b2f: aload 0
      // 0b30: getfield com/larpclient/am.J Z
      // 0b33: iload 4
      // 0b35: ifne 0b46
      // 0b38: ifeq 0b49
      // 0b3b: getstatic com/larpclient/mk.D I
      // 0b3e: getstatic com/larpclient/mk.a I
      // 0b41: dload 5
      // 0b43: invokestatic com/larpclient/gb.o (IID)I
      // 0b46: goto 0b4c
      // 0b49: getstatic com/larpclient/mk.d I
      // 0b4c: istore 13
      // 0b4e: aload 0
      // 0b4f: getfield com/larpclient/am.h Ljava/lang/String;
      // 0b52: bipush 1
      // 0b53: aload 0
      // 0b54: getfield com/larpclient/am.y I
      // 0b57: bipush 34
      // 0b59: isub
      // 0b5a: invokestatic java/lang/Math.max (II)I
      // 0b5d: invokestatic com/larpclient/ri.G (Ljava/lang/String;I)Ljava/lang/String;
      // 0b60: astore 14
      // 0b62: aload 1
      // 0b63: aload 14
      // 0b65: aload 0
      // 0b66: getfield com/larpclient/am.H I
      // 0b69: bipush 10
      // 0b6b: iadd
      // 0b6c: aload 0
      // 0b6d: getfield com/larpclient/am.p I
      // 0b70: aload 0
      // 0b71: getfield com/larpclient/am.x I
      // 0b74: bipush 9
      // 0b76: isub
      // 0b77: bipush 2
      // 0b78: idiv
      // 0b79: iadd
      // 0b7a: iload 13
      // 0b7c: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 0b7f: aload 1
      // 0b80: aload 0
      // 0b81: getfield com/larpclient/am.Y Ljava/lang/Boolean;
      // 0b84: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b87: ifeq 0b90
      // 0b8a: getstatic com/larpclient/p9.e Lnet/minecraft/resources/Identifier;
      // 0b8d: goto 0b93
      // 0b90: getstatic com/larpclient/p9.c Lnet/minecraft/resources/Identifier;
      // 0b93: aload 0
      // 0b94: getfield com/larpclient/am.H I
      // 0b97: aload 0
      // 0b98: getfield com/larpclient/am.y I
      // 0b9b: iadd
      // 0b9c: bipush 22
      // 0b9e: isub
      // 0b9f: aload 0
      // 0ba0: getfield com/larpclient/am.p I
      // 0ba3: aload 0
      // 0ba4: getfield com/larpclient/am.x I
      // 0ba7: bipush 14
      // 0ba9: isub
      // 0baa: bipush 2
      // 0bab: idiv
      // 0bac: iadd
      // 0bad: bipush 14
      // 0baf: iload 13
      // 0bb1: invokestatic com/larpclient/p9.u (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;IIII)V
      // 0bb4: iload 4
      // 0bb6: ifeq 1024
      // 0bb9: aload 0
      // 0bba: iload 4
      // 0bbc: ifne 0c89
      // 0bbf: getfield com/larpclient/am.K Z
      // 0bc2: ifeq 0c88
      // 0bc5: dload 5
      // 0bc7: ldc2_w 0.001
      // 0bca: dcmpl
      // 0bcb: ifle 0bf1
      // 0bce: aload 1
      // 0bcf: aload 0
      // 0bd0: getfield com/larpclient/am.H I
      // 0bd3: aload 0
      // 0bd4: getfield com/larpclient/am.p I
      // 0bd7: aload 0
      // 0bd8: getfield com/larpclient/am.y I
      // 0bdb: aload 0
      // 0bdc: getfield com/larpclient/am.x I
      // 0bdf: getstatic com/larpclient/mk.v I
      // 0be2: getstatic com/larpclient/mk.a I
      // 0be5: dload 5
      // 0be7: ldc2_w 0.045
      // 0bea: dmul
      // 0beb: invokestatic com/larpclient/gb.n (ID)I
      // 0bee: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 0bf1: aload 1
      // 0bf2: aload 0
      // 0bf3: getfield com/larpclient/am.H I
      // 0bf6: i2f
      // 0bf7: aload 0
      // 0bf8: getfield com/larpclient/am.p I
      // 0bfb: i2f
      // 0bfc: aload 0
      // 0bfd: getfield com/larpclient/am.y I
      // 0c00: i2f
      // 0c01: aload 0
      // 0c02: getfield com/larpclient/am.x I
      // 0c05: i2f
      // 0c06: getstatic com/larpclient/mk.v I
      // 0c09: i2f
      // 0c0a: getstatic com/larpclient/mk.G I
      // 0c0d: ldc2_w 1.3
      // 0c10: dload 5
      // 0c12: ldc2_w 0.7
      // 0c15: dmul
      // 0c16: dadd
      // 0c17: invokestatic com/larpclient/gb.b (ID)I
      // 0c1a: getstatic com/larpclient/mk.I I
      // 0c1d: ldc2_w 1.6
      // 0c20: dload 5
      // 0c22: ldc2_w 0.9
      // 0c25: dmul
      // 0c26: dadd
      // 0c27: invokestatic com/larpclient/gb.b (ID)I
      // 0c2a: invokestatic com/larpclient/bo.J (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFII)V
      // 0c2d: aload 0
      // 0c2e: getfield com/larpclient/am.h Ljava/lang/String;
      // 0c31: bipush 1
      // 0c32: aload 0
      // 0c33: getfield com/larpclient/am.y I
      // 0c36: bipush 12
      // 0c38: isub
      // 0c39: invokestatic java/lang/Math.max (II)I
      // 0c3c: invokestatic com/larpclient/ri.G (Ljava/lang/String;I)Ljava/lang/String;
      // 0c3f: astore 13
      // 0c41: aload 1
      // 0c42: aload 13
      // 0c44: aload 0
      // 0c45: getfield com/larpclient/am.H I
      // 0c48: aload 0
      // 0c49: getfield com/larpclient/am.y I
      // 0c4c: aload 13
      // 0c4e: invokestatic com/larpclient/ri.J (Ljava/lang/String;)I
      // 0c51: isub
      // 0c52: bipush 2
      // 0c53: idiv
      // 0c54: iadd
      // 0c55: aload 0
      // 0c56: getfield com/larpclient/am.p I
      // 0c59: aload 0
      // 0c5a: getfield com/larpclient/am.x I
      // 0c5d: bipush 9
      // 0c5f: isub
      // 0c60: iload 4
      // 0c62: ifne 0c7a
      // 0c65: bipush 2
      // 0c66: idiv
      // 0c67: iadd
      // 0c68: aload 0
      // 0c69: getfield com/larpclient/am.J Z
      // 0c6c: ifeq 0c7d
      // 0c6f: getstatic com/larpclient/mk.D I
      // 0c72: getstatic com/larpclient/mk.a I
      // 0c75: dload 5
      // 0c77: invokestatic com/larpclient/gb.o (IID)I
      // 0c7a: goto 0c80
      // 0c7d: getstatic com/larpclient/mk.d I
      // 0c80: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 0c83: iload 4
      // 0c85: ifeq 1024
      // 0c88: aload 0
      // 0c89: getfield com/larpclient/am.Z Z
      // 0c8c: iload 4
      // 0c8e: ifne 0cd5
      // 0c91: ifeq 0cd2
      // 0c94: dload 7
      // 0c96: dload 5
      // 0c98: ldc2_w 0.6
      // 0c9b: dmul
      // 0c9c: invokestatic java/lang/Math.max (DD)D
      // 0c9f: dstore 13
      // 0ca1: dload 13
      // 0ca3: ldc2_w 0.001
      // 0ca6: dcmpl
      // 0ca7: ifle 0ccd
      // 0caa: aload 1
      // 0cab: aload 0
      // 0cac: getfield com/larpclient/am.H I
      // 0caf: aload 0
      // 0cb0: getfield com/larpclient/am.p I
      // 0cb3: aload 0
      // 0cb4: getfield com/larpclient/am.y I
      // 0cb7: aload 0
      // 0cb8: getfield com/larpclient/am.x I
      // 0cbb: getstatic com/larpclient/mk.v I
      // 0cbe: getstatic com/larpclient/mk.a I
      // 0cc1: ldc2_w 0.065
      // 0cc4: dload 13
      // 0cc6: dmul
      // 0cc7: invokestatic com/larpclient/gb.n (ID)I
      // 0cca: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 0ccd: iload 4
      // 0ccf: ifeq 0d4f
      // 0cd2: invokestatic com/larpclient/mk.Q ()Z
      // 0cd5: ifeq 0d1a
      // 0cd8: dload 7
      // 0cda: ldc2_w 0.65
      // 0cdd: dmul
      // 0cde: dload 5
      // 0ce0: invokestatic java/lang/Math.max (DD)D
      // 0ce3: dstore 13
      // 0ce5: iload 4
      // 0ce7: aload 1
      // 0ce8: aload 0
      // 0ce9: getfield com/larpclient/am.H I
      // 0cec: aload 0
      // 0ced: getfield com/larpclient/am.p I
      // 0cf0: aload 0
      // 0cf1: getfield com/larpclient/am.y I
      // 0cf4: aload 0
      // 0cf5: getfield com/larpclient/am.x I
      // 0cf8: getstatic com/larpclient/mk.v I
      // 0cfb: getstatic com/larpclient/mk.xf I
      // 0cfe: getstatic com/larpclient/mk.N I
      // 0d01: dload 13
      // 0d03: invokestatic com/larpclient/gb.o (IID)I
      // 0d06: ldc2_w 0.055
      // 0d09: ldc2_w 0.035
      // 0d0c: dload 13
      // 0d0e: dmul
      // 0d0f: dadd
      // 0d10: invokestatic com/larpclient/hm.Q (ID)I
      // 0d13: dconst_0
      // 0d14: invokestatic com/larpclient/hm.H (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIIID)V
      // 0d17: ifeq 0d4f
      // 0d1a: aload 1
      // 0d1b: aload 0
      // 0d1c: getfield com/larpclient/am.H I
      // 0d1f: aload 0
      // 0d20: getfield com/larpclient/am.p I
      // 0d23: aload 0
      // 0d24: getfield com/larpclient/am.y I
      // 0d27: aload 0
      // 0d28: getfield com/larpclient/am.x I
      // 0d2b: getstatic com/larpclient/mk.S I
      // 0d2e: getstatic com/larpclient/mk.xf I
      // 0d31: getstatic com/larpclient/mk.N I
      // 0d34: dload 7
      // 0d36: ldc2_w 0.65
      // 0d39: dmul
      // 0d3a: dload 5
      // 0d3c: invokestatic java/lang/Math.max (DD)D
      // 0d3f: invokestatic com/larpclient/gb.o (IID)I
      // 0d42: ldc2_w 0.9
      // 0d45: dload 5
      // 0d47: ldc2_w 0.6
      // 0d4a: dmul
      // 0d4b: dadd
      // 0d4c: invokestatic com/larpclient/hm.g (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIIID)V
      // 0d4f: invokestatic com/larpclient/mk.Q ()Z
      // 0d52: iload 4
      // 0d54: ifne 0d63
      // 0d57: ifeq 0da0
      // 0d5a: aload 0
      // 0d5b: iload 4
      // 0d5d: ifne 0d67
      // 0d60: getfield com/larpclient/am.Z Z
      // 0d63: ifne 0da0
      // 0d66: aload 0
      // 0d67: getfield com/larpclient/am.e Ljava/lang/String;
      // 0d6a: iload 4
      // 0d6c: ifne 0d7e
      // 0d6f: invokevirtual java/lang/String.isEmpty ()Z
      // 0d72: ifeq 0da0
      // 0d75: aload 0
      // 0d76: iload 4
      // 0d78: ifne 0d85
      // 0d7b: getfield com/larpclient/am.s Ljava/lang/String;
      // 0d7e: invokevirtual java/lang/String.isEmpty ()Z
      // 0d81: ifeq 0da0
      // 0d84: aload 0
      // 0d85: iload 4
      // 0d87: ifne 0d91
      // 0d8a: getfield com/larpclient/am.v Ljava/lang/Boolean;
      // 0d8d: ifnonnull 0da0
      // 0d90: aload 0
      // 0d91: getfield com/larpclient/am.I Z
      // 0d94: iload 4
      // 0d96: ifne 0d9d
      // 0d99: ifne 0da0
      // 0d9c: bipush 1
      // 0d9d: goto 0da1
      // 0da0: bipush 0
      // 0da1: istore 13
      // 0da3: aload 0
      // 0da4: getfield com/larpclient/am.s Ljava/lang/String;
      // 0da7: invokevirtual java/lang/String.isEmpty ()Z
      // 0daa: iload 4
      // 0dac: ifne 0db4
      // 0daf: ifeq 0dd7
      // 0db2: iload 13
      // 0db4: iload 4
      // 0db6: ifne 0dd4
      // 0db9: ifeq 0dd2
      // 0dbc: bipush 8
      // 0dbe: aload 0
      // 0dbf: getfield com/larpclient/am.y I
      // 0dc2: aload 0
      // 0dc3: getfield com/larpclient/am.h Ljava/lang/String;
      // 0dc6: invokestatic com/larpclient/ri.J (Ljava/lang/String;)I
      // 0dc9: isub
      // 0dca: bipush 2
      // 0dcb: idiv
      // 0dcc: invokestatic java/lang/Math.max (II)I
      // 0dcf: goto 0dd9
      // 0dd2: bipush 8
      // 0dd4: goto 0dd9
      // 0dd7: bipush 27
      // 0dd9: istore 14
      // 0ddb: bipush 13
      // 0ddd: bipush 1
      // 0dde: aload 0
      // 0ddf: getfield com/larpclient/am.x I
      // 0de2: bipush 2
      // 0de3: isub
      // 0de4: invokestatic java/lang/Math.max (II)I
      // 0de7: invokestatic java/lang/Math.min (II)I
      // 0dea: istore 15
      // 0dec: aload 0
      // 0ded: iload 4
      // 0def: ifne 0e56
      // 0df2: getfield com/larpclient/am.s Ljava/lang/String;
      // 0df5: invokevirtual java/lang/String.isEmpty ()Z
      // 0df8: ifne 0e55
      // 0dfb: aload 1
      // 0dfc: aload 0
      // 0dfd: getfield com/larpclient/am.s Ljava/lang/String;
      // 0e00: invokestatic com/larpclient/p9.K (Ljava/lang/String;)Lnet/minecraft/resources/Identifier;
      // 0e03: aload 0
      // 0e04: getfield com/larpclient/am.H I
      // 0e07: aload 0
      // 0e08: iload 4
      // 0e0a: ifne 0e17
      // 0e0d: getfield com/larpclient/am.h Ljava/lang/String;
      // 0e10: invokevirtual java/lang/String.isEmpty ()Z
      // 0e13: ifeq 0e22
      // 0e16: aload 0
      // 0e17: getfield com/larpclient/am.y I
      // 0e1a: iload 15
      // 0e1c: isub
      // 0e1d: bipush 2
      // 0e1e: idiv
      // 0e1f: goto 0e24
      // 0e22: bipush 8
      // 0e24: iadd
      // 0e25: aload 0
      // 0e26: getfield com/larpclient/am.p I
      // 0e29: aload 0
      // 0e2a: getfield com/larpclient/am.x I
      // 0e2d: iload 15
      // 0e2f: isub
      // 0e30: bipush 2
      // 0e31: iload 4
      // 0e33: ifne 0e4a
      // 0e36: idiv
      // 0e37: iadd
      // 0e38: iload 15
      // 0e3a: aload 0
      // 0e3b: getfield com/larpclient/am.D Z
      // 0e3e: ifeq 0e47
      // 0e41: getstatic com/larpclient/mk.a I
      // 0e44: goto 0e52
      // 0e47: getstatic com/larpclient/mk.D I
      // 0e4a: getstatic com/larpclient/mk.a I
      // 0e4d: dload 5
      // 0e4f: invokestatic com/larpclient/gb.o (IID)I
      // 0e52: invokestatic com/larpclient/p9.u (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;IIII)V
      // 0e55: aload 0
      // 0e56: getfield com/larpclient/am.y I
      // 0e59: iload 14
      // 0e5b: iload 4
      // 0e5d: ifne 0e6a
      // 0e60: isub
      // 0e61: aload 0
      // 0e62: getfield com/larpclient/am.v Ljava/lang/Boolean;
      // 0e65: ifnonnull 0e6d
      // 0e68: bipush 8
      // 0e6a: goto 0e6f
      // 0e6d: bipush 34
      // 0e6f: isub
      // 0e70: istore 16
      // 0e72: iload 16
      // 0e74: iload 4
      // 0e76: ifne 0fd2
      // 0e79: bipush 4
      // 0e7a: if_icmple 0fc6
      // 0e7d: aload 0
      // 0e7e: iload 4
      // 0e80: ifne 0fc7
      // 0e83: getfield com/larpclient/am.L D
      // 0e86: ldc2_w 0.001
      // 0e89: dcmpl
      // 0e8a: ifle 0fc6
      // 0e8d: aload 0
      // 0e8e: iload 4
      // 0e90: ifne 0ebe
      // 0e93: getfield com/larpclient/am.I Z
      // 0e96: ifeq 0ebd
      // 0e99: aload 1
      // 0e9a: aload 0
      // 0e9b: getfield com/larpclient/am.H I
      // 0e9e: iload 14
      // 0ea0: iadd
      // 0ea1: aload 0
      // 0ea2: getfield com/larpclient/am.p I
      // 0ea5: aload 0
      // 0ea6: getfield com/larpclient/am.H I
      // 0ea9: aload 0
      // 0eaa: getfield com/larpclient/am.y I
      // 0ead: iadd
      // 0eae: bipush 8
      // 0eb0: isub
      // 0eb1: aload 0
      // 0eb2: getfield com/larpclient/am.p I
      // 0eb5: aload 0
      // 0eb6: getfield com/larpclient/am.x I
      // 0eb9: iadd
      // 0eba: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.enableScissor (IIII)V
      // 0ebd: aload 0
      // 0ebe: getfield com/larpclient/am.L D
      // 0ec1: invokestatic com/larpclient/g5.C (D)Lcom/larpclient/g5;
      // 0ec4: astore 17
      // 0ec6: aload 1
      // 0ec7: aload 0
      // 0ec8: iload 4
      // 0eca: ifne 0edb
      // 0ecd: getfield com/larpclient/am.I Z
      // 0ed0: ifeq 0eda
      // 0ed3: aload 0
      // 0ed4: getfield com/larpclient/am.h Ljava/lang/String;
      // 0ed7: goto 0ee3
      // 0eda: aload 0
      // 0edb: getfield com/larpclient/am.h Ljava/lang/String;
      // 0ede: iload 16
      // 0ee0: invokestatic com/larpclient/ri.G (Ljava/lang/String;I)Ljava/lang/String;
      // 0ee3: aload 0
      // 0ee4: getfield com/larpclient/am.H I
      // 0ee7: iload 14
      // 0ee9: iadd
      // 0eea: aload 0
      // 0eeb: getfield com/larpclient/am.p I
      // 0eee: aload 0
      // 0eef: iload 4
      // 0ef1: ifne 0efe
      // 0ef4: getfield com/larpclient/am.e Ljava/lang/String;
      // 0ef7: invokevirtual java/lang/String.isEmpty ()Z
      // 0efa: ifeq 0f09
      // 0efd: aload 0
      // 0efe: getfield com/larpclient/am.x I
      // 0f01: bipush 9
      // 0f03: isub
      // 0f04: bipush 2
      // 0f05: idiv
      // 0f06: goto 0f0a
      // 0f09: bipush 4
      // 0f0a: iadd
      // 0f0b: aload 0
      // 0f0c: iload 4
      // 0f0e: ifne 0f18
      // 0f11: getfield com/larpclient/am.J Z
      // 0f14: ifeq 0f6b
      // 0f17: aload 0
      // 0f18: iload 4
      // 0f1a: ifne 0f2a
      // 0f1d: getfield com/larpclient/am.c Z
      // 0f20: ifeq 0f29
      // 0f23: sipush -24915
      // 0f26: goto 0f6e
      // 0f29: aload 0
      // 0f2a: iload 4
      // 0f2c: ifne 0f40
      // 0f2f: getfield com/larpclient/am.m Z
      // 0f32: ifeq 0f3f
      // 0f35: aload 0
      // 0f36: getfield com/larpclient/am.H I
      // 0f39: invokestatic com/larpclient/mk.T (I)I
      // 0f3c: goto 0f6e
      // 0f3f: aload 0
      // 0f40: getfield com/larpclient/am.V Z
      // 0f43: iload 4
      // 0f45: ifne 0f68
      // 0f48: ifeq 0f65
      // 0f4b: aload 0
      // 0f4c: getfield com/larpclient/am.D Z
      // 0f4f: iload 4
      // 0f51: ifne 0f68
      // 0f54: ifne 0f65
      // 0f57: getstatic com/larpclient/mk.D I
      // 0f5a: getstatic com/larpclient/mk.a I
      // 0f5d: dload 5
      // 0f5f: invokestatic com/larpclient/gb.o (IID)I
      // 0f62: goto 0f6e
      // 0f65: getstatic com/larpclient/mk.a I
      // 0f68: goto 0f6e
      // 0f6b: getstatic com/larpclient/mk.D I
      // 0f6e: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 0f71: iload 4
      // 0f73: ifne 0f80
      // 0f76: aload 17
      // 0f78: ifnull 0fa3
      // 0f7b: aload 17
      // 0f7d: invokevirtual com/larpclient/g5.close ()V
      // 0f80: goto 0fa3
      // 0f83: astore 18
      // 0f85: iload 4
      // 0f87: ifne 0f94
      // 0f8a: aload 17
      // 0f8c: ifnull 0fa0
      // 0f8f: aload 17
      // 0f91: invokevirtual com/larpclient/g5.close ()V
      // 0f94: goto 0fa0
      // 0f97: astore 19
      // 0f99: aload 18
      // 0f9b: aload 19
      // 0f9d: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0fa0: aload 18
      // 0fa2: athrow
      // 0fa3: aload 0
      // 0fa4: iload 4
      // 0fa6: ifne 0fc7
      // 0fa9: getfield com/larpclient/am.I Z
      // 0fac: ifeq 0fc6
      // 0faf: aload 1
      // 0fb0: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 0fb3: goto 0fc6
      // 0fb6: astore 21
      // 0fb8: aload 0
      // 0fb9: getfield com/larpclient/am.I Z
      // 0fbc: ifeq 0fc3
      // 0fbf: aload 1
      // 0fc0: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 0fc3: aload 21
      // 0fc5: athrow
      // 0fc6: aload 0
      // 0fc7: iload 4
      // 0fc9: ifne 0ff9
      // 0fcc: getfield com/larpclient/am.e Ljava/lang/String;
      // 0fcf: invokevirtual java/lang/String.isEmpty ()Z
      // 0fd2: ifne 0ff8
      // 0fd5: aload 1
      // 0fd6: aload 0
      // 0fd7: getfield com/larpclient/am.e Ljava/lang/String;
      // 0fda: aload 0
      // 0fdb: getfield com/larpclient/am.y I
      // 0fde: bipush 42
      // 0fe0: isub
      // 0fe1: invokestatic com/larpclient/ri.G (Ljava/lang/String;I)Ljava/lang/String;
      // 0fe4: aload 0
      // 0fe5: getfield com/larpclient/am.H I
      // 0fe8: bipush 8
      // 0fea: iadd
      // 0feb: aload 0
      // 0fec: getfield com/larpclient/am.p I
      // 0fef: bipush 16
      // 0ff1: iadd
      // 0ff2: getstatic com/larpclient/mk.D I
      // 0ff5: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 0ff8: aload 0
      // 0ff9: iload 4
      // 0ffb: ifne 1025
      // 0ffe: getfield com/larpclient/am.v Ljava/lang/Boolean;
      // 1001: ifnull 1024
      // 1004: aload 1
      // 1005: aload 0
      // 1006: getfield com/larpclient/am.H I
      // 1009: aload 0
      // 100a: getfield com/larpclient/am.y I
      // 100d: iadd
      // 100e: bipush 32
      // 1010: isub
      // 1011: aload 0
      // 1012: getfield com/larpclient/am.p I
      // 1015: aload 0
      // 1016: getfield com/larpclient/am.x I
      // 1019: bipush 12
      // 101b: isub
      // 101c: bipush 2
      // 101d: idiv
      // 101e: iadd
      // 101f: dload 11
      // 1021: invokestatic com/larpclient/hm.X (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IID)V
      // 1024: aload 0
      // 1025: getfield com/larpclient/am.U Z
      // 1028: iload 4
      // 102a: ifne 1033
      // 102d: ifeq 1036
      // 1030: getstatic com/larpclient/mk.n I
      // 1033: goto 1039
      // 1036: getstatic com/larpclient/mk.v I
      // 1039: istore 13
      // 103b: dload 9
      // 103d: ldc2_w 0.001
      // 1040: dcmpl
      // 1041: iload 4
      // 1043: ifne 1074
      // 1046: ifle 106b
      // 1049: aload 1
      // 104a: aload 0
      // 104b: getfield com/larpclient/am.H I
      // 104e: aload 0
      // 104f: getfield com/larpclient/am.p I
      // 1052: aload 0
      // 1053: getfield com/larpclient/am.y I
      // 1056: aload 0
      // 1057: getfield com/larpclient/am.x I
      // 105a: iload 13
      // 105c: getstatic com/larpclient/mk.a I
      // 105f: dload 9
      // 1061: ldc2_w 0.07
      // 1064: dmul
      // 1065: invokestatic com/larpclient/gb.n (ID)I
      // 1068: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
      // 106b: aload 0
      // 106c: iload 4
      // 106e: ifne 1078
      // 1071: getfield com/larpclient/am.G Z
      // 1074: ifeq 1094
      // 1077: aload 0
      // 1078: getfield com/larpclient/am.S Z
      // 107b: ifeq 1094
      // 107e: aload 1
      // 107f: aload 0
      // 1080: getfield com/larpclient/am.H I
      // 1083: aload 0
      // 1084: getfield com/larpclient/am.p I
      // 1087: aload 0
      // 1088: getfield com/larpclient/am.y I
      // 108b: aload 0
      // 108c: getfield com/larpclient/am.x I
      // 108f: iload 13
      // 1091: invokestatic com/larpclient/hm.B (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 1094: aload 1
      // 1095: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 1098: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 109b: pop
      // 109c: goto 10ac
      // 109f: astore 22
      // 10a1: aload 1
      // 10a2: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 10a5: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 10a8: pop
      // 10a9: aload 22
      // 10ab: athrow
      // 10ac: return
      // try (1745 -> 1821): 1826 java/lang/Throwable
      // try (1831 -> 1833): 1834 java/lang/Throwable
      // try (1741 -> 1840): 1848 null
      // try (1848 -> 1849): 1848 null
      // try (585 -> 1954): 1959 null
      // try (1959 -> 1960): 1959 null
   }

   public static int T(int var0) {
      return Math.max(1, var0 - 29 - 6);
   }

   private void N(GuiGraphicsExtractor var1, double var2, double var4, double var6) {
      int var10000 = (com.larpclient.DecompiledValues.integer(ab.j));
      int var9 = mk.u;
      double var10 = Math.max(var2, var6) * (1.0 - var4);
      boolean var8 = com.larpclient.DecompiledValues.bool(var10000);
      double var20;
      var10000 = (var20 = var10 - 0.001) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
      if (!var8) {
         if (var10000 > 0) {
            qo.g(var1, this.H, this.p, this.y, this.x, var9, gb.n(mk.a, 0.045 * var10));
         }

         var10000 = gb.o(mk.D, mk.a, 0.45);
      }

      int var12 = var10000;
      int var13 = gb.o(gb.o(var12, mk.a, var2 * 0.85), mk.a, var4);
      int var14 = Math.min(12, this.x - 2);
      int var15 = mk.M(this.H, mk.l);
      var10000 = mk.l;
      if (!var8) {
         if (b0.controlInk(mk.l) == -1) {
            var15 = gb.o(var15, -1, 0.12);
         }

         var10000 = (com.larpclient.DecompiledValues.integer(this.s.isEmpty()));
      }

      if (var10000 == 0) {
         p9.u(var1, p9.K(this.s), this.H + 8, this.p + (this.x - var14) / 2, var14, gb.o(gb.o(mk.D, mk.a, var2 * 0.7), var15, var4));
      }

      ri.r var16 = ri.r.e;
      ri.W(var1, ri.m(this.h, T(this.y), var16), this.H + 29, this.p + (this.x - var16.p()) / 2, var13, var16);
      am var19 = this;
      if (!var8) {
         if (!this.G) {
            return;
         }

         var19 = this;
      }

      if (var19.S) {
         hm.B(var1, this.H, this.p, this.y, this.x, var9);
      }
   }

   private void S(GuiGraphicsExtractor var1, double var2, double var4, double var6) {
      int var42 = 0;
      int var45 = 0;
      int var47 = 0;
      int var51 = 0;
      boolean var40 = false;

      int var38 = 0;
      double var41 = 0;
      boolean var8;
      am var10000;
      var8 = ab.j;
      var10000 = this;
      label390:
      if (!var8) {
         if (!this.P) {
            var10000 = this;
            if (var8) {
               break label390;
            }

            if (this.v != null) {
               this.B.r(this.v ? 1.0 : 0.0);
               this.P = true;
            }
         }

         var10000 = this;
      }

      double var9 = me.O(var10000.B, Boolean.TRUE.equals(this.v) ? 1.0 : 0.0, 180);
      this.A = b0.at(var9, var2, mk.T(this.H));
      mk.v var11 = mk.a();
      int var12 = mk.n;
      boolean var13 = var11.enabled().equals("None");
      double var14 = var13 ? 0.0 : var9;
      var1.pose().pushMatrix();

      try {
         this.T = var11.hoverLift() ? (float)(var2 * 0.8) : 0.0F;
         var1.pose().translate(0.0F, -this.T);
         double var16 = Math.max(var14, var2 * 0.55);
         double var53;
         int var37 = (var53 = var16 - 0.001) == 0.0 ? 0 : (var53 < 0.0 ? -1 : 1);
         if (!var8) {
            label377:
            if (var37 > 0) {
               String var18 = var11.card();
               byte var19 = -1;
               var38 = var18.hashCode();
               label366:
               if (!var8) {
                  switch (var38) {
                     case 558407714:
                        var38 = (byte)(var18.equals("Outline") ? 1 : 0);
                        if (var8) {
                           break label366;
                        }

                        if (var38 == 0) {
                           break;
                        }

                        var19 = 0;
                        if (!var8) {
                           break;
                        }
                     case 2192281:
                        var38 = (byte)(var18.equals("Flat") ? 1 : 0);
                        if (var8) {
                           break label366;
                        }

                        if (var38 != 0) {
                           var19 = 1;
                        }
                  }

                  var38 = var19;
               }

               label360: {
                  label398: {
                     if (!var8) {
                        switch (var38) {
                           case 0:
                              double var54;
                              var38 = (var54 = var2 - 0.001) == 0.0 ? 0 : (var54 < 0.0 ? -1 : 1);
                              break;
                           case 1:
                              break label398;
                           default:
                              break label360;
                        }
                     }

                     if (var38 > 0) {
                        hm.O(var1, this.H, this.p, this.y, this.x, var12, hm.U(0.35 * var2));
                     }

                     bo.J(var1, this.H, this.p, this.y, this.x, var12, gb.n(mk.a, 0.16 * var16), gb.n(mk.a, 0.2 * var16));
                     if (!var8) {
                        break label377;
                     }
                  }

                  hm.O(var1, this.H, this.p, this.y, this.x, var12, hm.U(var16));
                  if (!var8) {
                     break label377;
                  }
               }

               hm.n(var1, this.H, this.p, this.y, this.x, var12, hm.U(var16), var14 + 0.5 * this.T);
            }

            var37 = mk.r(this.H, mk.xf);
         }

         int var32;
         label345: {
            var32 = var37;
            mk.v var39 = var11;
            if (!var8) {
               if (var11.enabled().equals("Tint")) {
                  double var55;
                  var40 = ((var55 = var9 - 0.01) == 0.0 ? (0 != 0) : (var55 < 0.0 ? -1 : 1) != 0);
                  if (var8) {
                     break label345;
                  }

                  if ((var40 ? 1 : 0) > 0) {
                     hm.O(var1, this.H, this.p, this.y, this.x, var12, gb.n(var32, 0.09 * var9));
                  }
               }

               var39 = var11;
            }

            var40 = var39.enabled().equals("Glow");
         }

         label337: {
            label336: {
               if (!var8) {
                  if (var40 == false) {
                     break label336;
                  }

                  var41 = var9;
                  if (var8) {
                     break label337;
                  }

                  double var56;
                  var40 = ((var56 = var9 - 0.01) == 0.0 ? (0 != 0) : (var56 < 0.0 ? -1 : 1) != 0);
               }

               if ((var40 ? 1 : 0) > 0) {
                  var41 = mk.h();
                  if (var8) {
                     break label337;
                  }

                  if (var41 > 0.6) {
                     hm.B(var1, this.H, this.p, this.y, this.x, var12, 6.0F, gb.n(var32, 0.12 * var9));
                  }
               }
            }

            var41 = (System.nanoTime() - this.k) / 6.5E8;
         }

         double var33 = var41;
         var42 = (me.R() ? 1 : 0);
         label323:
         if (!var8) {
            if (var42 != 0) {
               var42 = (var11.ripple() ? 1 : 0);
               if (var8) {
                  break label323;
               }

               if (var42 != 0) {
                  double var57;
                  var42 = (var57 = var33 - 1.0) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1);
                  if (var8) {
                     break label323;
                  }

                  if (var42 < 0) {
                     float var21 = 10.0F + (float)sk.y.G.p(var33) * this.y * 0.9F;
                     bo.F(var1, this.H, this.p, this.y, this.x, var12, this.g, this.f, var21, gb.n(mk.a, 0.08 * (1.0 - var33)));
                  }
               }
            }

            var42 = gb.o(gb.o(mk.D, mk.a, 0.72 + 0.28 * var2), mk.a, var9);
         }

         int var34;
         label313: {
            var34 = var42;
            int var43 = (com.larpclient.DecompiledValues.integer(var11.enabled().equals("Text")));
            if (!var8) {
               if (var43 == 0) {
                  break label313;
               }

               var43 = gb.o(var34, var32, var9);
            }

            var34 = var43;
         }

         ri.r var22;
         label307: {
            var22 = ri.r.x;
            var10000 = this;
            if (!var8) {
               if (this.O) {
                  var45 = this.H + 26;
                  break label307;
               }

               var10000 = this;
            }

            var45 = var10000.H + 12;
         }

         byte var10001;
         label301: {
            int var23 = var45;
            int var24 = this.p + (this.x - var22.p()) / 2 + 1;
            int var25 = Math.max(1, this.H + this.y - 54 - var23);
            String var26 = ri.m(this.h, var25, var22);
            ri.W(var1, var26, var23, var24, var34, var22);
            var10000 = this;
            if (!var8) {
               if (!this.e.isEmpty()) {
                  var47 = var23 + ri.p(var26, var22);
                  var10001 = 6;
                  if (var8) {
                     break label301;
                  }

                  int var27 = var47 + 6;
                  int var28 = this.H + this.y - 54 - var27;
                  if (var28 > 24) {
                     ri.W(var1, ri.m(this.e, var28, ri.r.d), var27, this.p + (this.x - ri.r.d.p()) / 2 + 1, mk.d, ri.r.d);
                  }
               }

               var10000 = this;
            }

            var47 = var10000.H + this.y;
            var10001 = 47;
         }

         int var35 = var47 - var10001;
         int var36 = this.p + (this.x - 9) / 2;
         double var48 = var4;
         if (!var8) {
            if (var4 > 0.001) {
               int var52;
               float var10002;
               label289: {
                  var51 = var35 - 4;
                  var10002 = this.p + (this.x - 17) / 2.0F;
                  var52 = (com.larpclient.DecompiledValues.integer(hm.D()));
                  if (!var8) {
                     if (var52 != 0) {
                        var52 = gb.n(mk.a, (0.07 + 0.03 * var2) * var4);
                        break label289;
                     }

                     var52 = hm.I(mk.xf, var2);
                  }

                  var52 = gb.b(var52, var4);
               }

               bo.a(var1, var51, var10002, 17.0F, 17.0F, 8.5F, var52);
            }

            p9.u(var1, p9.K("chevron-right"), var35, var36, 9, gb.o(gb.o(mk.d, mk.a, var2 * 0.6), mk.a, var4));
            hm.Q(var1, this.H + this.y - 32, this.m(), var9, mk.xf);
            var48 = var6;
         }

         label402: {
            double var58;
            int var49 = (var58 = var48 - 0.001) == 0.0 ? 0 : (var58 < 0.0 ? -1 : 1);
            if (!var8) {
               if (var49 > 0) {
                  hm.O(var1, this.H, this.p, this.y, this.x, var12, gb.n(mk.a, var6 * 0.05));
               }

               var10000 = this;
               if (var8) {
                  break label402;
               }

               var49 = (com.larpclient.DecompiledValues.integer(this.G));
            }

            if (var49 == 0) {
               return;
            }

            var10000 = this;
         }

         if (var10000.S) {
            hm.B(var1, this.H, this.p, this.y, this.x, var12);
         }
      } finally {
         var1.pose().popMatrix();
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void x(GuiGraphicsExtractor var1, double var2, double var4) {
      GuiGraphicsExtractor var21 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(ab.j));
      var1.pose().pushMatrix();
      boolean var6 = com.larpclient.DecompiledValues.bool(var10000);
      boolean var12 = false /* VF: Semaphore variable */;

      label81: {
         try {
            var12 = true;
            var1.pose().translate(this.H + this.y / 2.0F, this.p + this.x / 2.0F);
            float var7 = (float)(1.0 + 0.018 * var2 - 0.025 * var4);
            var1.pose().scale(var7, var7);
            var1.pose().translate(-this.H - this.y / 2.0F, -this.p - this.x / 2.0F);
            hm.O(var1, this.H, this.p, this.y, this.x, 2, gb.b(gb.o(-2144326101, -1337177788, var2), this.W));
            var10000 = (com.larpclient.DecompiledValues.integer(this.J));
            if (!var6) {
               var10000 = this.J ? -1711656 : -6711922;
            }

            int var8 = gb.b(var10000, this.W);
            byte var20 = (byte)(com.larpclient.DecompiledValues.byteValue(this.s.isEmpty()));
            if (!var6) {
               var20 = (byte)(var20 != 0 ? 7 : 22);
            }

            byte var9 = var20;
            if (!var6) {
               if (!this.s.isEmpty()) {
                  p9.u(var1, p9.K(this.s), this.H + 6, this.p + (this.x - 10) / 2, 10, var8);
               }

               var21 = var1;
               if (var6) {
                  var12 = false;
                  break label81;
               }

               ri.N(var1, ri.G(this.h, this.y - var9 - 6), this.H + var9 + (int)Math.round(var2 * 2.0), this.p + (this.x - 9) / 2, var8);
            }

            if (this.G) {
               if (this.S) {
                  hm.H(var1, this.H, this.p, this.y, this.x, gb.b(-1711656, this.W));
                  var12 = false;
               } else {
                  var12 = false;
               }
            } else {
               var12 = false;
            }
         } finally {
            if (var12) {
               var1.pose().popMatrix();
            }
         }

         var21 = var1;
      }

      var21.pose().popMatrix();
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      am var7 = null;
      boolean var6 = ab.j;
      boolean var10000 = this.J;
      if (!var6) {
         if (this.J) {
            if (var6) {
               return com.larpclient.DecompiledValues.bool(var5);
            }

            if (var5 == 0) {
               var10000 = this.contains(var1, var3);
               if (var6) {
                  return var10000;
               }

               if (var10000) {
                  label48: {
                     this.w = System.nanoTime() + 110000000L;
                     if (!var6) {
                        if (this.U) {
                           this.k = System.nanoTime();
                           this.g = (float)var1;
                           this.f = (float)var3;
                        }

                        var7 = this;
                        if (var6) {
                           break label48;
                        }

                        bf.b(this.i);
                     }

                     if (this.l != null && var1 >= this.H + this.y - 38) {
                        this.l.run();
                        if (!var6) {
                           return true;
                        }
                     }

                     var7 = this;
                  }

                  var7.M.run();
                  return true;
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   @Override
   public boolean key(int var1) {
      boolean var2 = ab.j;
      if (!var2) {
         am var4;
         label83: {
            if (this.C) {
               if (var2) {
                  return this.G;
               }

               if (this.G) {
                  if (var2) {
                     return this.J;
                  }

                  if (this.J) {
                     int var3 = var1;
                     if (!var2) {
                        if (var1 != 257) {
                           if (var2) {
                              return com.larpclient.DecompiledValues.bool(var1);
                           }

                           if (var1 != 32) {
                              return false;
                           }
                        }

                        this.w = System.nanoTime() + 110000000L;
                        var4 = this;
                        if (var2) {
                           break label83;
                        }

                        bf.b(this.i);
                        var3 = (com.larpclient.DecompiledValues.integer(this.U));
                     }

                     if (var3 != 0 && var1 == 32) {
                        var4 = this;
                        if (var2) {
                           break label83;
                        }

                        if (this.l != null) {
                           this.l.run();
                           if (!var2) {
                              return true;
                           }
                        }
                     }

                     var4 = this;
                     break label83;
                  }
               }
            }

            return false;
         }

         var4.M.run();
         return true;
      } else {
         return this.C;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
