package com.larpclient;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class a_ extends ab {
   public String h = "";
   private final String e;
   private final int i;
   private boolean M;
   private final sk F = new sk(0.0);
   private final mi A = new mi();
   private final Consumer<String> N;
   private Runnable c;
   private Function<String, List<String>> k;
   private List<String> L = List.of();
   private String s;
   private int f;
   private boolean l;
   private boolean K;
   public String E = "";
   public int u = -1;
   private static  String a;

   public a_ N() {
      this.K = true;
      return this;
   }

   public String U() {
      boolean var1 = ab.j;
      a_ var10000 = this;
      if (!var1) {
         if (this.K) {
            return "*".repeat(this.h.codePointCount(0, this.h.length()));
         }

         var10000 = this;
      }

      return var10000.h;
   }

   public a_ p(Function<String, List<String>> var1) {
      this.k = var1;
      this.s = null;
      return this;
   }

   public String j() {
      boolean var1 = ab.j;
      Object var10000 = this;
      if (!var1) {
         if (this.K) {
            return "";
         }

         var10000 = this;
      }

      if (!var1) {
         if (((a_)var10000).k == null) {
            return "";
         }

         var10000 = this;
      }

      if (!var1) {
         if (((a_)var10000).h.isBlank()) {
            return "";
         }

         var10000 = this;
      }

      if (!var1) {
         if (!((a_)var10000).h.equals(this.s)) {
            this.s = this.h;
            this.f = 0;
            this.l = false;
            this.L = this.k.apply(this.h).stream().filter(var1x -> {
               boolean var2 = ab.j;
               int var10000x = var1x.length();
               if (!var2) {
                  var10000x = var10000x <= this.i ? 1 : 0;
               }

               return com.larpclient.DecompiledValues.bool(var10000x);
            }).filter(var1x -> {
               boolean var2 = ab.j;
               boolean var10000x = var1x.equalsIgnoreCase(this.h);
               if (!var2) {
                  var10000x = !var10000x;
               }

               return var10000x;
            }).limit(6L).toList();
         }

         var10000 = this;
      }

      if (!var1) {
         if (((a_)var10000).l) {
            return "";
         }

         var10000 = this;
      }

      if (!var1) {
         if (((a_)var10000).L.isEmpty()) {
            return "";
         }

         var10000 = this.L.get(this.f);
      }

      return (String)var10000;
   }

   public boolean C() {
      boolean var1 = ab.j;
      a_ var10000 = this;
      if (!var1) {
         if (!this.G) {
            return false;
         }

         var10000 = this;
      }

      String var2 = var10000.j();
      if (!var1) {
         if (var2.isEmpty()) {
            return false;
         }

         this.h = var2;
         this.M = false;
         this.A();
         this.l = true;
         this.s = this.h;
      }

      return true;
   }

   private void A() {
      this.s = null;
      this.l = false;
      this.N.accept(this.h);
   }

   private boolean n(int var1) {
      boolean var2 = ab.j;
      int var10000 = var1;
      if (!var2) {
         if (var1 == 262) {
            return this.C();
         }

         var10000 = var1;
      }

      label56:
      if (!var2) {
         if (var10000 != 264) {
            var10000 = var1;
            if (var2) {
               break label56;
            }

            if (var1 != 265) {
               if (var2) {
                  return com.larpclient.DecompiledValues.bool(var1);
               }

               if (var1 != 256) {
                  return false;
               }
            }
         }

         var10000 = (com.larpclient.DecompiledValues.integer(this.j().isEmpty()));
      }

      if (!var2) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = var1;
      }

      if (var10000 == 256) {
         this.l = true;
         if (!var2) {
            return true;
         }
      }

      int var10002 = var1;
      if (!var2) {
         var10002 = var1 == 265 ? -1 : 1;
      }

      this.f = Math.floorMod(this.f + var10002, this.L.size());
      return true;
   }

   public void j$V() {
      this.M = true;
   }

   public a_ r(Runnable var1) {
      this.c = var1;
      return this;
   }

   public a_(String var1, Consumer<String> var2) {
      this(var1, var2, 64);
   }

   public a_(String var1, Consumer<String> var2, int var3) {
      this.i = var3;
      this.e = var1;
      this.N = var2;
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
      // 000: getstatic com/larpclient/ab.j Z
      // 003: istore 4
      // 005: aload 0
      // 006: getfield com/larpclient/a_.F Lcom/larpclient/sk;
      // 009: aload 0
      // 00a: getfield com/larpclient/a_.G Z
      // 00d: ifeq 014
      // 010: dconst_1
      // 011: goto 015
      // 014: dconst_0
      // 015: sipush 180
      // 018: invokestatic com/larpclient/me.O (Lcom/larpclient/sk;DI)D
      // 01b: dstore 5
      // 01d: iload 4
      // 01f: ifne 03f
      // 022: aload 0
      // 023: getfield com/larpclient/a_.u I
      // 026: ifge 052
      // 029: aload 1
      // 02a: aload 0
      // 02b: getfield com/larpclient/a_.H I
      // 02e: aload 0
      // 02f: getfield com/larpclient/a_.p I
      // 032: aload 0
      // 033: getfield com/larpclient/a_.y I
      // 036: aload 0
      // 037: getfield com/larpclient/a_.x I
      // 03a: dload 5
      // 03c: invokestatic com/larpclient/hm.v (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIID)V
      // 03f: iload 4
      // 041: ifeq 06c
      // 044: getstatic com/larpclient/module/Module.Z Z
      // 047: ifeq 04e
      // 04a: bipush 0
      // 04b: goto 04f
      // 04e: bipush 1
      // 04f: putstatic com/larpclient/module/Module.Z Z
      // 052: aload 1
      // 053: aload 0
      // 054: getfield com/larpclient/a_.H I
      // 057: aload 0
      // 058: getfield com/larpclient/a_.p I
      // 05b: aload 0
      // 05c: getfield com/larpclient/a_.y I
      // 05f: aload 0
      // 060: getfield com/larpclient/a_.x I
      // 063: aload 0
      // 064: getfield com/larpclient/a_.u I
      // 067: dload 5
      // 069: invokestatic com/larpclient/hm.G (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIID)V
      // 06c: aload 0
      // 06d: invokevirtual com/larpclient/a_.U ()Ljava/lang/String;
      // 070: astore 7
      // 072: aload 0
      // 073: getfield com/larpclient/a_.A Lcom/larpclient/mi;
      // 076: aload 7
      // 078: invokestatic java/lang/System.nanoTime ()J
      // 07b: aload 0
      // 07c: iload 4
      // 07e: ifne 088
      // 081: getfield com/larpclient/a_.K Z
      // 084: ifne 0a2
      // 087: aload 0
      // 088: getfield com/larpclient/a_.G Z
      // 08b: iload 4
      // 08d: ifne 096
      // 090: ifeq 0a2
      // 093: invokestatic com/larpclient/me.i ()Z
      // 096: iload 4
      // 098: ifne 09f
      // 09b: ifeq 0a2
      // 09e: bipush 1
      // 09f: goto 0a3
      // 0a2: bipush 0
      // 0a3: invokevirtual com/larpclient/mi.j (Ljava/lang/String;JZ)V
      // 0a6: aload 0
      // 0a7: getfield com/larpclient/a_.p I
      // 0aa: aload 0
      // 0ab: getfield com/larpclient/a_.x I
      // 0ae: bipush 9
      // 0b0: isub
      // 0b1: bipush 2
      // 0b2: idiv
      // 0b3: iadd
      // 0b4: istore 8
      // 0b6: aload 0
      // 0b7: getfield com/larpclient/a_.E Ljava/lang/String;
      // 0ba: invokevirtual java/lang/String.isEmpty ()Z
      // 0bd: iload 4
      // 0bf: ifne 0c7
      // 0c2: ifeq 0ca
      // 0c5: bipush 6
      // 0c7: goto 0cc
      // 0ca: bipush 26
      // 0cc: istore 9
      // 0ce: aload 0
      // 0cf: getfield com/larpclient/a_.E Ljava/lang/String;
      // 0d2: iload 4
      // 0d4: ifne 13a
      // 0d7: invokevirtual java/lang/String.isEmpty ()Z
      // 0da: ifne 10e
      // 0dd: aload 1
      // 0de: aload 0
      // 0df: getfield com/larpclient/a_.E Ljava/lang/String;
      // 0e2: invokestatic com/larpclient/p9.K (Ljava/lang/String;)Lnet/minecraft/resources/Identifier;
      // 0e5: aload 0
      // 0e6: getfield com/larpclient/a_.H I
      // 0e9: bipush 9
      // 0eb: iadd
      // 0ec: aload 0
      // 0ed: getfield com/larpclient/a_.p I
      // 0f0: aload 0
      // 0f1: getfield com/larpclient/a_.x I
      // 0f4: bipush 12
      // 0f6: isub
      // 0f7: bipush 2
      // 0f8: idiv
      // 0f9: iadd
      // 0fa: bipush 12
      // 0fc: getstatic com/larpclient/mk.d I
      // 0ff: getstatic com/larpclient/mk.a I
      // 102: dload 5
      // 104: ldc2_w 0.6
      // 107: dmul
      // 108: invokestatic com/larpclient/gb.o (IID)I
      // 10b: invokestatic com/larpclient/p9.u (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;IIII)V
      // 10e: aload 1
      // 10f: aload 0
      // 110: getfield com/larpclient/a_.H I
      // 113: iload 9
      // 115: iadd
      // 116: aload 0
      // 117: getfield com/larpclient/a_.p I
      // 11a: bipush 2
      // 11b: iadd
      // 11c: aload 0
      // 11d: getfield com/larpclient/a_.H I
      // 120: aload 0
      // 121: getfield com/larpclient/a_.y I
      // 124: iadd
      // 125: bipush 6
      // 127: isub
      // 128: aload 0
      // 129: getfield com/larpclient/a_.p I
      // 12c: aload 0
      // 12d: getfield com/larpclient/a_.x I
      // 130: iadd
      // 131: bipush 2
      // 132: isub
      // 133: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.enableScissor (IIII)V
      // 136: aload 0
      // 137: getfield com/larpclient/a_.h Ljava/lang/String;
      // 13a: iload 4
      // 13c: ifne 16d
      // 13f: invokevirtual java/lang/String.isEmpty ()Z
      // 142: ifeq 16b
      // 145: aload 1
      // 146: aload 0
      // 147: getfield com/larpclient/a_.e Ljava/lang/String;
      // 14a: aload 0
      // 14b: getfield com/larpclient/a_.y I
      // 14e: iload 9
      // 150: isub
      // 151: bipush 6
      // 153: isub
      // 154: invokestatic com/larpclient/ri.G (Ljava/lang/String;I)Ljava/lang/String;
      // 157: aload 0
      // 158: getfield com/larpclient/a_.H I
      // 15b: iload 9
      // 15d: iadd
      // 15e: iload 8
      // 160: getstatic com/larpclient/mk.d I
      // 163: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 166: iload 4
      // 168: ifeq 332
      // 16b: aload 7
      // 16d: invokestatic com/larpclient/ri.J (Ljava/lang/String;)I
      // 170: istore 10
      // 172: aload 0
      // 173: getfield com/larpclient/a_.H I
      // 176: iload 9
      // 178: iadd
      // 179: bipush 0
      // 17a: iload 10
      // 17c: aload 0
      // 17d: getfield com/larpclient/a_.G Z
      // 180: iload 4
      // 182: ifne 18e
      // 185: ifeq 191
      // 188: ldc_w "_"
      // 18b: invokestatic com/larpclient/ri.J (Ljava/lang/String;)I
      // 18e: goto 192
      // 191: bipush 0
      // 192: iadd
      // 193: aload 0
      // 194: getfield com/larpclient/a_.y I
      // 197: iload 9
      // 199: isub
      // 19a: bipush 6
      // 19c: isub
      // 19d: isub
      // 19e: invokestatic java/lang/Math.max (II)I
      // 1a1: isub
      // 1a2: istore 11
      // 1a4: aload 0
      // 1a5: getfield com/larpclient/a_.A Lcom/larpclient/mi;
      // 1a8: invokevirtual com/larpclient/mi.z ()Z
      // 1ab: iload 4
      // 1ad: ifne 1c6
      // 1b0: ifne 1c5
      // 1b3: aload 1
      // 1b4: aload 7
      // 1b6: iload 11
      // 1b8: iload 8
      // 1ba: getstatic com/larpclient/mk.a I
      // 1bd: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 1c0: iload 4
      // 1c2: ifeq 283
      // 1c5: bipush 0
      // 1c6: istore 12
      // 1c8: iload 12
      // 1ca: aload 7
      // 1cc: invokevirtual java/lang/String.length ()I
      // 1cf: if_icmpge 283
      // 1d2: aload 7
      // 1d4: iload 4
      // 1d6: ifne 293
      // 1d9: iload 12
      // 1db: invokevirtual java/lang/String.codePointAt (I)I
      // 1de: istore 13
      // 1e0: new java/lang/String
      // 1e3: dup
      // 1e4: iload 13
      // 1e6: invokestatic java/lang/Character.toChars (I)[C
      // 1e9: invokespecial java/lang/String.<init> ([C)V
      // 1ec: astore 14
      // 1ee: iload 11
      // 1f0: aload 7
      // 1f2: bipush 0
      // 1f3: iload 12
      // 1f5: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 1f8: invokestatic com/larpclient/ri.J (Ljava/lang/String;)I
      // 1fb: iadd
      // 1fc: istore 15
      // 1fe: iload 15
      // 200: aload 14
      // 202: invokestatic com/larpclient/ri.J (Ljava/lang/String;)I
      // 205: iload 4
      // 207: ifne 27b
      // 20a: iadd
      // 20b: aload 0
      // 20c: getfield com/larpclient/a_.H I
      // 20f: iload 9
      // 211: iadd
      // 212: if_icmplt 274
      // 215: iload 15
      // 217: aload 0
      // 218: getfield com/larpclient/a_.H I
      // 21b: iload 4
      // 21d: ifne 27b
      // 220: aload 0
      // 221: getfield com/larpclient/a_.y I
      // 224: iadd
      // 225: bipush 6
      // 227: isub
      // 228: if_icmpge 274
      // 22b: aload 1
      // 22c: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 22f: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 232: pop
      // 233: aload 1
      // 234: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 237: fconst_0
      // 238: aload 0
      // 239: getfield com/larpclient/a_.A Lcom/larpclient/mi;
      // 23c: iload 12
      // 23e: invokevirtual com/larpclient/mi.C (I)D
      // 241: d2f
      // 242: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 245: pop
      // 246: aload 1
      // 247: aload 14
      // 249: iload 15
      // 24b: iload 8
      // 24d: aload 0
      // 24e: getfield com/larpclient/a_.A Lcom/larpclient/mi;
      // 251: getstatic com/larpclient/mk.a I
      // 254: iload 12
      // 256: invokevirtual com/larpclient/mi.u (II)I
      // 259: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 25c: aload 1
      // 25d: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 260: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 263: pop
      // 264: goto 274
      // 267: astore 16
      // 269: aload 1
      // 26a: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 26d: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 270: pop
      // 271: aload 16
      // 273: athrow
      // 274: iload 12
      // 276: iload 13
      // 278: invokestatic java/lang/Character.charCount (I)I
      // 27b: iadd
      // 27c: istore 12
      // 27e: iload 4
      // 280: ifeq 1c8
      // 283: aload 0
      // 284: iload 4
      // 286: ifne 290
      // 289: getfield com/larpclient/a_.G Z
      // 28c: ifeq 332
      // 28f: aload 0
      // 290: invokevirtual com/larpclient/a_.j ()Ljava/lang/String;
      // 293: astore 12
      // 295: aload 12
      // 297: iload 4
      // 299: ifne 2a4
      // 29c: invokevirtual java/lang/String.isEmpty ()Z
      // 29f: ifne 321
      // 2a2: aload 12
      // 2a4: iload 4
      // 2a6: ifne 2e9
      // 2a9: bipush 1
      // 2aa: bipush 0
      // 2ab: aload 0
      // 2ac: getfield com/larpclient/a_.h Ljava/lang/String;
      // 2af: bipush 0
      // 2b0: aload 0
      // 2b1: getfield com/larpclient/a_.h Ljava/lang/String;
      // 2b4: invokevirtual java/lang/String.length ()I
      // 2b7: invokevirtual java/lang/String.regionMatches (ZILjava/lang/String;II)Z
      // 2ba: ifeq 2e2
      // 2bd: aload 1
      // 2be: aload 12
      // 2c0: aload 0
      // 2c1: getfield com/larpclient/a_.h Ljava/lang/String;
      // 2c4: invokevirtual java/lang/String.length ()I
      // 2c7: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 2ca: iload 11
      // 2cc: iload 10
      // 2ce: iadd
      // 2cf: iload 8
      // 2d1: getstatic com/larpclient/mk.D I
      // 2d4: ldc2_w 0.65
      // 2d7: invokestatic com/larpclient/gb.b (ID)I
      // 2da: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 2dd: iload 4
      // 2df: ifeq 321
      // 2e2: aload 12
      // 2e4: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Tab: \u0001" ]
      // 2e9: astore 13
      // 2eb: aload 13
      // 2ed: getstatic com/larpclient/ri$r.d Lcom/larpclient/ri$r;
      // 2f0: invokestatic com/larpclient/ri.p (Ljava/lang/String;Lcom/larpclient/ri$r;)I
      // 2f3: istore 14
      // 2f5: iload 10
      // 2f7: iload 14
      // 2f9: iadd
      // 2fa: bipush 18
      // 2fc: iadd
      // 2fd: aload 0
      // 2fe: getfield com/larpclient/a_.y I
      // 301: if_icmpgt 321
      // 304: aload 1
      // 305: aload 13
      // 307: aload 0
      // 308: getfield com/larpclient/a_.H I
      // 30b: aload 0
      // 30c: getfield com/larpclient/a_.y I
      // 30f: iadd
      // 310: iload 14
      // 312: isub
      // 313: bipush 6
      // 315: isub
      // 316: iload 8
      // 318: getstatic com/larpclient/mk.D I
      // 31b: getstatic com/larpclient/ri$r.d Lcom/larpclient/ri$r;
      // 31e: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 321: aload 1
      // 322: iload 11
      // 324: iload 10
      // 326: iadd
      // 327: iload 8
      // 329: bipush 1
      // 32a: bipush 9
      // 32c: getstatic com/larpclient/mk.a I
      // 32f: invokestatic com/larpclient/qo.M (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 332: aload 1
      // 333: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 336: goto 342
      // 339: astore 17
      // 33b: aload 1
      // 33c: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 33f: aload 17
      // 341: athrow
      // 342: return
      // try (280 -> 290): 295 null
      // try (295 -> 296): 295 null
      // try (150 -> 390): 393 null
      // try (393 -> 394): 393 null
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      a_ var10000;
      boolean var10001;
      label22: {
         label24: {
            boolean var6 = ab.j;
            var10000 = this;
            var10001 = false;
            if (!var6) {
               this.M = false;
               var10000 = this;
               if (var5 != 0) {
                  break label24;
               }

               var10001 = this.contains(var1, var3);
            }

            if (var6) {
               break label22;
            }

            if (var10001) {
               var10001 = true;
               break label22;
            }
         }

         var10001 = false;
      }

      var10000.G = var10001;
      return this.G;
   }

   @Override
   public boolean character(int var1) {
      a_ var4 = null;
      boolean var2 = ab.j;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.G));
      if (!var2) {
         label31:
         if (this.G) {
            label45: {
               var10000 = var1;
               if (!var2) {
                  if (Character.isISOControl(var1)) {
                     break label31;
                  }

                  var4 = this;
                  if (var2) {
                     break label45;
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(this.M));
               }

               if (var10000 != 0) {
                  this.h = "";
                  this.M = false;
               }

               var4 = this;
            }

            if (!var2) {
               if (var4.h.length() + Character.charCount(var1) > this.i) {
                  return false;
               }

               this.h = this.h + new String(Character.toChars(var1));
               var4 = this;
            }

            var4.A();
            bf.b(bf.z.C);
            return true;
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   @Override
   public boolean key(int var1) {
      int var10 = 0;
      int var9 = 0;
      boolean var2 = ab.j;
      a_ var10000 = this;
      if (!var2) {
         if (!this.G) {
            return false;
         }

         var10000 = this;
      }

      int var7 = (com.larpclient.DecompiledValues.integer(var10000.n(var1)));
      if (!var2) {
         if (var7 != 0) {
            return true;
         }

         var7 = var1;
      }

      label134: {
         label127: {
            label118: {
               if (!var2) {
                  if (var7 == 257) {
                     break label118;
                  }

                  var7 = var1;
               }

               if (var7 != 335) {
                  break label127;
               }
            }

            var10000 = this;
            if (var2) {
               break label134;
            }

            if (this.c != null) {
               var10000 = this;
               break label134;
            }
         }

         Minecraft var3;
         var3 = Minecraft.getInstance();
         long var4 = var3.getWindow().handle();
         var9 = g3.g(var4, 341);
         label105:
         if (!var2) {
            if (var9 != 1) {
               var9 = g3.g(var4, 345);
               if (var2) {
                  break label105;
               }

               if (var9 != 1) {
                  var9 = 0;
                  break label105;
               }
            }

            var9 = 1;
         }

         int var6 = var9;
         var10 = var6;
         label95:
         if (!var2) {
            if (var6 != 0) {
               var10 = var1;
               if (var2) {
                  break label95;
               }

               if (var1 == 86) {
                  this.f(var3.keyboardHandler.getClipboard());
                  if (!var2) {
                     return true;
                  }
               }
            }

            var10 = var6;
         }

         label85:
         if (!var2) {
            if (var10 != 0) {
               var10 = var1;
               if (var2) {
                  break label85;
               }

               if (var1 == 65) {
                  this.M = true;
                  if (!var2) {
                     return true;
                  }
               }
            }

            var10 = var1;
         }

         label75:
         if (!var2) {
            if (var10 == 259) {
               var10 = (this.h.isEmpty() ? 1 : 0);
               if (var2) {
                  break label75;
               }

               if (var10 == 0) {
                  bf.b(bf.z.C);
                  if (!var2) {
                     if (this.M) {
                        this.h = "";
                        this.M = false;
                        this.A();
                        return true;
                     }

                     this.h = this.h.substring(0, this.h.offsetByCodePoints(this.h.length(), -1));
                     this.A();
                  }

                  if (!var2) {
                     return true;
                  }
               }
            }

            var10 = var1;
         }

         if (var2) {
            return (var10 != 0);
         }

         if (var10 == 256) {
            this.G = false;
         }

         return true;
      }

      var10000.c.run();
      return true;
   }

   public void f(String var1) {
      boolean var2 = ab.j;
      if (this.G) {
         String var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return;
            }

            var10000 = var1.replaceAll(a, " ");
         }

         String var3 = var10000;
         int var5 = (com.larpclient.DecompiledValues.integer(this.M));
         if (!var2) {
            if (this.M) {
               this.h = "";
               this.M = false;
            }

            var5 = Math.min(var3.length(), Math.max(0, this.i - this.h.length()));
         }

         int var4 = var5;
         if (!var2) {
            label33:
            if (var4 > 0) {
               int var10001;
               label56: {
                  int var6 = var4;
                  if (!var2) {
                     if (var4 >= var3.length()) {
                        break label33;
                     }

                     var10000 = var3;
                     var10001 = var4 - 1;
                     if (var2) {
                        break label56;
                     }

                     var6 = (com.larpclient.DecompiledValues.integer(Character.isHighSurrogate(var3.charAt(var10001))));
                  }

                  if (var6 == 0) {
                     break label33;
                  }

                  var10000 = var3;
                  var10001 = var4;
               }

               if (Character.isLowSurrogate(var10000.charAt(var10001))) {
                  var4--;
               }
            }

            this.h = this.h + var3.substring(0, var4);
            this.A();
            bf.b(bf.z.C);
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
