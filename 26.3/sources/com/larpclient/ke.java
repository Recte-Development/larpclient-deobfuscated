package com.larpclient;

import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public final class ke extends Button {
   private final ke.a i;
   private final sk B = new sk(0.0);
   private m9.q Z = m9.q.REST;
   private double n;
   private float O;
   private float m;
   private long y;
   private float J;
   private float H;
   private double w;
   private double U;
   private long t;
   private boolean v = true;
   private double K = Double.POSITIVE_INFINITY;
   public Consumer<GuiGraphicsExtractor> V;
   public static final int f = -16777216;
   public static final float L = 0.55F;
   public static final ri.j M = ri.j.W;
   public static final float d = 1.375F;
   public static final float C = 4.6F;
   public static final float W = 10.2F;
   public static final float l = 2.6F;
   public static final float X = 56.0F;
   public static final float s = 45.0F;
   public static final float R = 110.0F;
   public static final float k = 3.0F;
   public static final float h = 3.0F;
   public static final float N = 56.0F;
   public static final float P = 90.0F;

   public ke(Component var1, ke.a var2, Runnable var3, b5.r var4) {
      super(var4.x(), var4.y(), var4.width(), var4.height(), var1, var1x -> var3.run(), DEFAULT_NARRATION);
      this.i = var2;
   }

   public static int o(ke.a var0, double var1) {
      int var3 = switch (var0) {
         case x -> -2171170;
         case w -> -5592406;
         case l -> -6513508;
         case K -> -3618616;
      };
      return gb.o(var3, -657931, var1);
   }

   public static int H(double var0, boolean var2) {
      int var3 = p4.J;
      int var10000 = (com.larpclient.DecompiledValues.integer(var2));
      if (var3 == 0) {
         if (var2 != false) {
            return -657931;
         }

         var10000 = -3092272;
      }

      return gb.n(var10000, var0 * 0.65);
   }

   public static float H(ke.a var0) {
      return switch (var0) {
         case x -> 1.2F;
         case w -> 1.12F;
         case l, K -> 1.05F;
      };
   }

   public static double G(double var0, double var2) {
      double var4 = Math.clamp(1.0 - var0 / var2, 0.0, 1.0);
      return var4 * var4 * (3.0 - 2.0 * var4);
   }

   public static void W(GuiGraphicsExtractor var0, float var1, int var2, float var3, int var4) {
      int var5 = p4.J;
      float var9;
      int var10000 = (var9 = var3 - 0.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      if (var5 == 0) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = var4 >>> 24;
      }

      if (var10000 != 0) {
         var0.pose().pushMatrix();

         try {
            var0.pose().translate(var1, var2);
            var0.pose().scale(var3 / 2.0F, 1.0F);
            var0.fill(-1, 0, 1, 1, var4);
         } finally {
            var0.pose().popMatrix();
         }
      }
   }

   public void y(m9.q var1) {
      this.Z = var1;
   }

   public void P(boolean var1, double var2) {
      this.v = var1;
      this.K = var2;
   }

   public double Q(double var1, double var3) {
      ke.g var5 = this.e$keg();
      double var6 = Math.max(0.0, Math.max(var5.left - var1, var1 - (var5.left + var5.width)));
      double var8 = Math.max(0.0, Math.max(var5.top - var3, var3 - (var5.top + 11.0F * var5.scale)));
      return Math.hypot(var6, var8);
   }

   public double e() {
      return this.Z.alpha();
   }

   public double t() {
      return this.n;
   }

   protected void extractContents(GuiGraphicsExtractor param1, int param2, int param3, float param4) {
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
      // 00: getstatic com/larpclient/p4.J I
      // 03: istore 5
      // 05: aload 0
      // 06: iload 5
      // 08: ifne 20
      // 0b: getfield com/larpclient/ke.Z Lcom/larpclient/m9$q;
      // 0e: invokevirtual com/larpclient/m9$q.alpha ()D
      // 11: dconst_0
      // 12: dcmpg
      // 13: ifgt 17
      // 16: return
      // 17: aload 1
      // 18: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 1b: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 1e: pop
      // 1f: aload 0
      // 20: invokevirtual com/larpclient/ke.getX ()I
      // 23: i2f
      // 24: aload 0
      // 25: invokevirtual com/larpclient/ke.getWidth ()I
      // 28: i2f
      // 29: fconst_2
      // 2a: fdiv
      // 2b: fadd
      // 2c: fstore 6
      // 2e: aload 0
      // 2f: invokevirtual com/larpclient/ke.getY ()I
      // 32: i2f
      // 33: aload 0
      // 34: invokevirtual com/larpclient/ke.getHeight ()I
      // 37: i2f
      // 38: fconst_2
      // 39: fdiv
      // 3a: fadd
      // 3b: fstore 7
      // 3d: aload 1
      // 3e: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 41: fload 6
      // 43: f2d
      // 44: aload 0
      // 45: getfield com/larpclient/ke.Z Lcom/larpclient/m9$q;
      // 48: invokevirtual com/larpclient/m9$q.x ()D
      // 4b: dadd
      // 4c: d2f
      // 4d: fload 7
      // 4f: f2d
      // 50: aload 0
      // 51: getfield com/larpclient/ke.Z Lcom/larpclient/m9$q;
      // 54: invokevirtual com/larpclient/m9$q.y ()D
      // 57: dadd
      // 58: d2f
      // 59: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 5c: pop
      // 5d: aload 1
      // 5e: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 61: aload 0
      // 62: getfield com/larpclient/ke.Z Lcom/larpclient/m9$q;
      // 65: invokevirtual com/larpclient/m9$q.rotation ()D
      // 68: d2f
      // 69: invokevirtual org/joml/Matrix3x2fStack.rotate (F)Lorg/joml/Matrix3x2f;
      // 6c: pop
      // 6d: aload 1
      // 6e: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 71: aload 0
      // 72: getfield com/larpclient/ke.Z Lcom/larpclient/m9$q;
      // 75: invokevirtual com/larpclient/m9$q.scaleX ()D
      // 78: d2f
      // 79: aload 0
      // 7a: getfield com/larpclient/ke.Z Lcom/larpclient/m9$q;
      // 7d: invokevirtual com/larpclient/m9$q.scaleY ()D
      // 80: d2f
      // 81: invokevirtual org/joml/Matrix3x2fStack.scale (FF)Lorg/joml/Matrix3x2f;
      // 84: pop
      // 85: aload 1
      // 86: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 89: fload 6
      // 8b: fneg
      // 8c: fload 7
      // 8e: fneg
      // 8f: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 92: pop
      // 93: aload 0
      // 94: aload 1
      // 95: iload 2
      // 96: iload 3
      // 97: invokevirtual com/larpclient/ke.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 9a: aload 1
      // 9b: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 9e: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // a1: pop
      // a2: goto b2
      // a5: astore 8
      // a7: aload 1
      // a8: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // ab: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // ae: pop
      // af: aload 8
      // b1: athrow
      // b2: return
      // try (15 -> 86): 91 null
      // try (91 -> 92): 91 null
   }

   private void N(GuiGraphicsExtractor var1, int var2, int var3) {
      double var42 = 0;

      ke var43 = null;
      int var4;
      byte var5;
      byte var6;
      int var39;
      label422: {
         label425: {
            var39 = p4.J;
            var5 = (byte)(com.larpclient.DecompiledValues.byteValue(mz.c().a));
            var4 = var39;
            var6 = (byte)(com.larpclient.DecompiledValues.byteValue(Minecraft.getInstance().getLastInputType().isKeyboard()));
            ke var38 = this;
            if (var4 == 0) {
               if (!this.active) {
                  break label425;
               }

               var38 = this;
            }

            var39 = (com.larpclient.DecompiledValues.integer(var38.isFocused()));
            if (var4 == 0) {
               if (var39 == 0) {
                  break label425;
               }

               var39 = var6;
            }

            if (var4 != 0) {
               break label422;
            }

            if (var39 != 0) {
               var39 = 1;
               break label422;
            }
         }

         var39 = 0;
      }

      byte var7;
      label406: {
         label426: {
            var7 = (byte)var39;
            ke var40 = this;
            if (var4 == 0) {
               if (!this.active) {
                  break label426;
               }

               var40 = this;
            }

            byte var41 = (byte)(com.larpclient.DecompiledValues.byteValue(var40.isHovered()));
            if (var4 == 0) {
               if (var41 == 0) {
                  break label426;
               }

               var41 = var6;
            }

            if (var41 == 0) {
               var42 = 1.0;
               break label406;
            }
         }

         var42 = 0.0;
      }

      double var10;
      label427: {
         double var8 = var42;
         var10 = var5 != 0 ? this.B.L(var8, 140) : var8;
         if (var4 == 0) {
            if (var7 != 0) {
               var10 = 1.0;
            }

            var43 = this;
            if (var4 != 0) {
               break label427;
            }

            this.n = var10;
         }

         if (this.V != null) {
            this.V.accept(var1);
            return;
         }

         var43 = this;
      }

      int var12;
      int var13;
      int var14;
      int var15;
      double var16;
      String var19;
      float var20;
      float var21;
      float var22;
      float var23;
      label384: {
         label429: {
            var12 = var43.getX();
            var13 = this.getY();
            var14 = this.getWidth();
            var15 = this.getHeight();
            var16 = this.Z.alpha();
            ke.g var18 = this.e$keg();
            var19 = var18.text;
            var20 = var18.scale;
            var21 = var18.width;
            var22 = var18.left;
            var23 = var18.top;
            var39 = (com.larpclient.DecompiledValues.integer(this.active));
            if (var4 == 0) {
               if (!this.active) {
                  break label429;
               }

               var39 = var2;
            }

            if (var4 == 0) {
               if (var39 < 0) {
                  break label429;
               }

               var39 = var3;
            }

            if (var4 == 0) {
               if (var39 < 0) {
                  break label429;
               }

               var39 = var6;
            }

            if (var4 != 0) {
               break label384;
            }

            if (var39 == 0) {
               var39 = 1;
               break label384;
            }
         }

         var39 = 0;
      }

      int var24;
      float var25;
      float var26;
      int var10001;
      label363: {
         label430: {
            var24 = var39;
            var25 = var22 + var21 / 2.0F;
            var26 = var13 + var15 / 2.0F;
            var10001 = var24;
            if (var4 == 0) {
               if (var24 == 0) {
                  break label430;
               }

               var10001 = var5;
            }

            if (var4 != 0) {
               break label363;
            }

            if (var10001 != 0) {
               var10001 = 1;
               break label363;
            }
         }

         var10001 = 0;
      }

      this.R((var10001 != 0), var2, var3, var22, var23, var21, 11.0F * var20, var25, var26);
      this.J((var24 != 0), (var5 != 0), var2, var3, var22, var23, var21, 11.0F * var20);
      var22 += this.O;
      var23 += this.m;
      var1.pose().pushMatrix();

      boolean var27;
      try {
         var1.pose().translate(var22, var23);
         var1.pose().scale(var20, var20);
         var27 = gt.H(
            var1,
            var19,
            M,
            (this.J - var22) / var20,
            (this.H - var23) / var20,
            this.w,
            this.U,
            var7 != 0 ? 1.0 : 0.0,
            mk.W,
            var16,
            var5 != 0 ? (float)(System.nanoTime() / 1.0E9 % 3600.0) : 0.0F
         );
      } finally {
         var1.pose().popMatrix();
      }

      if (!var27) {
         float var45;
         double var10005;
         label348: {
            var10005 = var7 != 0 ? 1.0 : 0.0;
            int var10006 = var24;
            if (var4 == 0) {
               if (var24 == 0) {
                  var45 = Float.NaN;
                  break label348;
               }

               var10006 = var2;
            }

            var45 = var10006;
         }

         float var46;
         label342: {
            int var10007 = var24;
            if (var4 == 0) {
               if (var24 == 0) {
                  var46 = Float.NaN;
                  break label342;
               }

               var10007 = var3;
            }

            var46 = var10007;
         }

         G(var1, var19, var22, var23, var20, var10005, var45, var46, var16);
      }

      var1.pose().pushMatrix();

      try {
         var1.pose().translate(var22, var23);
         var1.pose().scale(var20, var20);
         ri.F(var1, var19, 0, 0, gb.b(o(this.i, var10), var16), gb.b(-16777216, var16), 0.55F, M);
      } finally {
         var1.pose().popMatrix();
      }

      if (var10 > 0.0) {
         W(
            var1,
            var12 + var14 / 2.0F + this.O,
            (int)Math.min(var23 + 10.2F * var20, var13 + var15 - 1),
            (float)(var21 * var10),
            gb.b(H(var10, (var7 != 0)), var16)
         );
      }
   }

   private ke.g e$keg() {
      int var1 = this.getX();
      int var2 = this.getY();
      int var3 = this.getWidth();
      int var4 = this.getHeight();
      float var5 = Math.min(H(this.i), (var4 - 4) / 9.0F) * 1.375F;
      String var6 = ri.S(this.getMessage().getString(), (int)((var3 - 40) / var5), M);
      float var7 = ri.k(var6, M) * var5;
      return new ke.g(var6, var5, var1 + (var3 - var7) / 2.0F, var2 + var4 / 2.0F - 4.6F * var5, var7);
   }

   private void J(boolean var1, boolean var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      boolean var27 = false;
      int var9;
      double var10;
      double var12;
      var10 = 0.0;
      var12 = 0.0;
      var9 = p4.J;
      label84:
      if (var1 != false) {
         double var14 = Math.max(0.0F, Math.max(var5 - var3, var3 - (var5 + var7)));
         double var16 = Math.max(0.0F, Math.max(var6 - var4, var4 - (var6 + var8)));
         var10 = G(Math.hypot(var14, var16), 56.0);
         double var18 = 4.6F * var8 / 11.0F;
         ke var10000 = this;
         if (var9 == 0) {
            if (!this.v) {
               break label84;
            }

            var10000 = this;
         }

         var12 = Math.clamp((var10000.K - 3.0) / var18, 0.0, var10);
      }

      long var22;
      double var26;
      label77: {
         var22 = System.nanoTime();
         long var25 = this.t;
         if (var9 == 0) {
            if (this.t == 0L) {
               var26 = Double.POSITIVE_INFINITY;
               break label77;
            }

            var25 = var22 - this.t;
         }

         var26 = var25 / 1000000.0;
      }

      double var23;
      var23 = var26;
      this.t = var22;
      var27 = var1;
      label71:
      if (var9 == 0) {
         if (var1 != false) {
            double var29;
            var27 = (byte)((var29 = this.w - 0.01) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1));
            if (var9 != 0) {
               break label71;
            }

            if ((var27 ? 1 : 0) < 0) {
               this.J = var3;
               this.H = var4;
            }
         }

         var27 = var2;
      }

      double var24 = var27 != false ? 1.0 - Math.exp(-var23 / 45.0) : 1.0;
      double var20 = var2 != false ? 1.0 - Math.exp(-var23 / 110.0) : 1.0;
      if (var9 == 0) {
         if (var1 != false) {
            this.J = this.J + (float)((var3 - this.J) * var24);
            this.H = this.H + (float)((var4 - this.H) * var24);
         }

         this.w = this.w + (var10 - this.w) * var20;
         this.U = this.U + (var12 - this.U) * var20;
      }

      var26 = this.w;
      label63:
      if (var9 == 0) {
         if (this.w < 0.002) {
            var26 = var10;
            if (var9 != 0) {
               break label63;
            }

            if (var10 == 0.0) {
               this.w = 0.0;
            }
         }

         var26 = this.U;
      }

      double var10001 = 0.002;
      if (var9 == 0) {
         if (!(var26 < 0.002)) {
            return;
         }

         var26 = var12;
         var10001 = 0.0;
      }

      if (var26 == var10001) {
         this.U = 0.0;
      }
   }

   private void R(boolean var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      int var10;
      float var11;
      float var12;
      var11 = 0.0F;
      var10 = p4.J;
      var12 = 0.0F;
      label57:
      if (var1) {
         double var19;
         double var21;
         double var23;
         double var10000;
         label60: {
            double var13 = Math.max(0.0F, Math.max(var4 - var2, var2 - (var4 + var6)));
            double var15 = Math.max(0.0F, Math.max(var5 - var3, var3 - (var5 + var7)));
            double var17 = G(Math.hypot(var13, var15), 56.0);
            var19 = var2 - var8;
            var21 = var3 - var9;
            var23 = Math.hypot(var19, var21);
            var10000 = var17;
            double var10001 = 0.0;
            if (var10 == 0) {
               if (!(var17 > 0.0)) {
                  break label57;
               }

               var10000 = var23;
               if (var10 != 0) {
                  break label60;
               }

               var10001 = 0.001;
            }

            if (!(var10000 > var10001)) {
               break label57;
            }

            var10000 = 3.0 * var17 * Math.min(1.0, var23 / 24.0);
         }

         double var25 = var10000;
         var11 = (float)(var19 / var23 * var25);
         var12 = (float)(var21 / var23 * var25 * 0.6);
      }

      long var27 = System.nanoTime();
      float var28 = this.y == 0L ? 1.0F : (float)(1.0 - Math.exp(-(var27 - this.y) / 1000000.0 / 90.0));
      ke var29 = this;
      if (var10 == 0) {
         this.y = var27;
         this.O = this.O + (var11 - this.O) * var28;
         this.m = this.m + (var12 - this.m) * var28;
         if (!(Math.abs(this.O) < 0.01F)) {
            return;
         }

         var29 = this;
      }

      float var30 = Math.abs(var29.m);
      if (var10 == 0) {
         if (!(var30 < 0.01F)) {
            return;
         }

         var30 = var11;
      }

      if (var10 == 0) {
         if (var30 != 0.0F) {
            return;
         }

         var30 = var12;
      }

      if (var30 == 0.0F) {
         this.O = this.m = 0.0F;
      }
   }

   private static void G(GuiGraphicsExtractor var0, String var1, float var2, float var3, float var4, double var5, float var7, float var8, double var9) {
      double var27 = 0;

      int var11;
      int var10000;
      var11 = p4.J;
      double var28;
      var10000 = (var28 = var5 - 0.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      label91:
      if (var11 == 0) {
         if (var10000 <= 0) {
            var10000 = (com.larpclient.DecompiledValues.integer(Float.isNaN(var7)));
            if (var11 != 0) {
               break label91;
            }

            if (var10000 != 0) {
               return;
            }
         }

         var10000 = mk.W | 0xFF000000;
      }

      int var12 = var10000;
      float var13 = var3 + 4.6F * var4;
      float var14 = 0.0F;
      int var15 = 0;

      while (var15 < var1.length()) {
         String var17;
         float var18;
         label80: {
            int var16 = var1.codePointAt(var15);
            var17 = var1.substring(var15, var15 + Character.charCount(var16));
            var15 += var17.length();
            var18 = ri.r(var17, M);
            float var26 = var7;
            if (var11 == 0) {
               if (Float.isNaN(var7)) {
                  var27 = 0.0;
                  break label80;
               }

               var26 = var7 - (var2 + (var14 + var18 / 2.0F) * var4);
            }

            var27 = G(Math.hypot(var26, var8 - var13), 56.0);
         }

         double var19 = var27;
         double var21 = Math.max(var5 * 0.8, var19) * var9;
         if (var11 == 0) {
            if (var21 > 0.01 && !var17.isBlank()) {
               var0.pose().pushMatrix();

               try {
                  var0.pose().translate(var2 + var14 * var4, var3);
                  var0.pose().scale(var4, var4);
                  ri.n(var0, var17, 0, 0, gb.n(var12, var21), 2.6F, M);
               } finally {
                  var0.pose().popMatrix();
               }
            }

            var14 += var18;
         }

         if (var11 != 0) {
            break;
         }
      }
   }

   public enum a {
      x(),
      w(),
      l(),
      K();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   private record g(String text, float scale, float left, float top, float width) {
   }
}
