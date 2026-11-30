package com.larpclient.loader.features.q8;

import com.larpclient.g6;
import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.k_;
import com.larpclient.q2;
import com.larpclient.ri;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.gui.Font.GlyphVisitor;
import net.minecraft.client.gui.Font.PreparedText;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;

public final class mz implements AutoCloseable, GlyphVisitor {
   private static final double N = 0.55;
   private static final int J = 15728880;
   private static final int s = 256;
   private static  Comparator<mz.h> t;
   private final mz.h[] h = new mz.h[256];
   private final mz.h[] v = new mz.h[256];
   private int M;
   private static final double m = 0.01890625;
   private final LinkedHashMap<String, com.larpclient.loader.features.q8.mz.e> S = new LinkedHashMap<>(64, 0.75F, true);
   private final Matrix4f P = new Matrix4f();
   private final Matrix4f D = new Matrix4f();
   private com.larpclient.loader.features.q8.mz.x Y;
   private int e;
   private int W;
   private float G;
   private boolean U;
   private final Quaternionf y = new Quaternionf();
   private final Vector3f u = new Vector3f();
   private final b1 o = new b1();
   private final jn[] E = new jn[96];
   private final double[] n = new double[96];
   private final RenderPipeline[][] B = new RenderPipeline[3][2];
   private g6 A;
   private Font T;
   private int c = -1;
   private int j = -1;
   private int x;
   private boolean k;
   private int i;
   private static  String[] a;
   private static  String[] b;

   public void H(_b var1, CameraRenderState var2) {
      this.i = this.C(var1, var2);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void Q(List<mz.l> var1, CameraRenderState var2) {
      int var3 = __$h.e;
      this.k();
      if (var3 == 0) {
         mz var10000;
         label25: {
            if (this.k) {
               var10000 = this;
               if (var3 != 0) {
                  break label25;
               }

               if (this.j == com.larpclient.bk.U) {
                  return;
               }
            }

            try {
               this.J();
               var10000 = this;
            } catch (RuntimeException var6) {
               this.v(var6);
               return;
            }
         }

         try {
            var10000.G(var1, var2);
         } catch (RuntimeException var5) {
            this.v(var5);
         }
      }
   }

   private void G(List<mz.l> var1, CameraRenderState var2) {
      mz.l var16 = null;
      mz.l var18 = null;
      mz.l var20 = null;
      mz.l var22 = null;
      int var10000 = __$h.e;
      Iterator var4 = var1.iterator();
      int var3 = var10000;

      while (true) {
         if (var4.hasNext()) {
            mz.l var5 = (mz.l)var4.next();
            if (var3 != 0) {
               break;
            }

            if (this.M != 256) {
               mz.l var14 = var5;
               if (var3 == 0) {
                  if (var5 == null) {
                     continue;
                  }

                  var14 = var5;
               }

               if (var3 == 0) {
                  if (var14.text() == null) {
                     continue;
                  }

                  var14 = var5;
               }

               if (var3 == 0) {
                  if (var14.text().isBlank()) {
                     continue;
                  }

                  var14 = var5;
               }

               label143: {
                  double var15 = var14.x();
                  if (var3 == 0) {
                     if (!Double.isFinite(var15)) {
                        continue;
                     }

                     var16 = var5;
                     if (var3 != 0) {
                        break label143;
                     }

                     var15 = var5.y();
                  }

                  if (!Double.isFinite(var15)) {
                     continue;
                  }

                  var16 = var5;
               }

               label145: {
                  label146: {
                     double var17 = var16.z();
                     if (var3 == 0) {
                        if (!Double.isFinite(var17)) {
                           continue;
                        }

                        var18 = var5;
                        if (var3 != 0) {
                           break label146;
                        }

                        var17 = var5.scale();
                     }

                     if (!Double.isFinite(var17)) {
                        continue;
                     }

                     var18 = var5;
                     if (var3 != 0) {
                        break label145;
                     }
                  }

                  if (var18.scale() <= 0.0) {
                     continue;
                  }

                  var18 = var5;
               }

               label148: {
                  label149: {
                     var10000 = var18.color();
                     if (var3 == 0) {
                        if (var10000 >>> 24 == 0) {
                           continue;
                        }

                        var20 = var5;
                        if (var3 != 0) {
                           break label149;
                        }

                        var10000 = (var5.worldAligned() ? 1 : 0);
                     }

                     if (var10000 == 0) {
                        break label148;
                     }

                     var20 = var5;
                  }

                  float var21 = var20.qx();
                  if (var3 == 0) {
                     if (!Float.isFinite(var21)) {
                        continue;
                     }

                     var21 = var5.qy();
                  }

                  if (var3 == 0) {
                     if (!Float.isFinite(var21)) {
                        continue;
                     }

                     var21 = var5.qz();
                  }

                  label151: {
                     if (var3 == 0) {
                        if (!Float.isFinite(var21)) {
                           continue;
                        }

                        var22 = var5;
                        if (var3 != 0) {
                           break label151;
                        }

                        var21 = var5.qw();
                     }

                     if (!Float.isFinite(var21)) {
                        continue;
                     }

                     var22 = var5;
                  }

                  if (var22.qx() * var5.qx() + var5.qy() * var5.qy() + var5.qz() * var5.qz() + var5.qw() * var5.qw() < 1.0E-4F) {
                     continue;
                  }
               }

               com.larpclient.loader.features.q8.mz.e var6 = this.g(var5.text());
               mz.h var7 = this.h[this.M];
               if (var3 == 0) {
                  if (var7 == null) {
                     this.h[this.M] = var7 = new mz.h();
                  }

                  var7.Y = var5;
                  var7.a = var6;
               }

               double var8 = var5.x() - var2.pos.x;
               double var10 = var5.y() - var2.pos.y;
               double var12 = var5.z() - var2.pos.z;
               var7.X = var8 * var8 + var10 * var10 + var12 * var12;
               this.v[this.M++] = var7;
               if (var3 == 0) {
                  continue;
               }
            }
         }

         Arrays.sort(this.v, 0, this.M, t);
         break;
      }
   }

   private void k() {
      int var2 = 0;
      int var1 = __$h.e;

      mz var10000;
      while (true) {
         if (var2 < this.M) {
            var10000 = this;
            if (var1 != 0) {
               break;
            }

            this.v[var2].Y = null;
            this.v[var2].a = null;
            this.v[var2] = null;
            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = this;
         break;
      }

      var10000.M = 0;
   }

   public void J(PoseStack var1, CameraRenderState var2, boolean var3) {
      this.G(var1, var2, var3, true, 1.0);
   }

   public void G(PoseStack param1, CameraRenderState param2, boolean param3, boolean param4, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q8/__$h.e I
      // 003: istore 7
      // 005: aload 0
      // 006: iload 7
      // 008: ifne 012
      // 00b: getfield com/larpclient/loader/features/q8/mz.M I
      // 00e: ifeq 029
      // 011: aload 0
      // 012: iload 7
      // 014: ifne 01e
      // 017: getfield com/larpclient/loader/features/q8/mz.k Z
      // 01a: ifne 029
      // 01d: aload 0
      // 01e: iload 7
      // 020: ifne 02b
      // 023: getfield com/larpclient/loader/features/q8/mz.A Lcom/larpclient/g6;
      // 026: ifnonnull 02a
      // 029: return
      // 02a: aload 0
      // 02b: iload 3
      // 02c: iload 7
      // 02e: ifne 035
      // 031: ifeq 038
      // 034: bipush 1
      // 035: goto 039
      // 038: bipush 0
      // 039: putfield com/larpclient/loader/features/q8/mz.x I
      // 03c: aload 0
      // 03d: getfield com/larpclient/loader/features/q8/mz.u Lorg/joml/Vector3f;
      // 040: fconst_0
      // 041: fconst_0
      // 042: ldc_w -1.0
      // 045: invokevirtual org/joml/Vector3f.set (FFF)Lorg/joml/Vector3f;
      // 048: aload 2
      // 049: getfield net/minecraft/client/renderer/state/level/CameraRenderState.orientation Lorg/joml/Quaternionf;
      // 04c: invokevirtual org/joml/Vector3f.rotate (Lorg/joml/Quaternionfc;)Lorg/joml/Vector3f;
      // 04f: pop
      // 050: bipush 0
      // 051: istore 8
      // 053: iload 8
      // 055: aload 0
      // 056: getfield com/larpclient/loader/features/q8/mz.M I
      // 059: if_icmpge 203
      // 05c: aload 0
      // 05d: getfield com/larpclient/loader/features/q8/mz.v [Lcom/larpclient/loader/features/q8/mz$h;
      // 060: iload 8
      // 062: aaload
      // 063: astore 9
      // 065: iload 7
      // 067: ifne 21d
      // 06a: aload 9
      // 06c: getfield com/larpclient/loader/features/q8/mz$h.Y Lcom/larpclient/loader/features/q8/mz$l;
      // 06f: astore 10
      // 071: aload 9
      // 073: getfield com/larpclient/loader/features/q8/mz$h.a Lcom/larpclient/loader/features/q8/mz$e;
      // 076: astore 11
      // 078: aload 10
      // 07a: invokevirtual com/larpclient/loader/features/q8/mz$l.x ()D
      // 07d: aload 2
      // 07e: getfield net/minecraft/client/renderer/state/level/CameraRenderState.pos Lnet/minecraft/world/phys/Vec3;
      // 081: getfield net/minecraft/world/phys/Vec3.x D
      // 084: dsub
      // 085: dstore 12
      // 087: aload 10
      // 089: invokevirtual com/larpclient/loader/features/q8/mz$l.y ()D
      // 08c: aload 2
      // 08d: getfield net/minecraft/client/renderer/state/level/CameraRenderState.pos Lnet/minecraft/world/phys/Vec3;
      // 090: getfield net/minecraft/world/phys/Vec3.y D
      // 093: dsub
      // 094: dstore 14
      // 096: aload 10
      // 098: invokevirtual com/larpclient/loader/features/q8/mz$l.z ()D
      // 09b: aload 2
      // 09c: getfield net/minecraft/client/renderer/state/level/CameraRenderState.pos Lnet/minecraft/world/phys/Vec3;
      // 09f: getfield net/minecraft/world/phys/Vec3.z D
      // 0a2: dsub
      // 0a3: dstore 16
      // 0a5: aload 11
      // 0a7: getfield com/larpclient/loader/features/q8/mz$e.width I
      // 0aa: bipush 12
      // 0ac: iadd
      // 0ad: i2d
      // 0ae: aload 11
      // 0b0: getfield com/larpclient/loader/features/q8/mz$e.height I
      // 0b3: bipush 8
      // 0b5: iadd
      // 0b6: i2d
      // 0b7: invokestatic java/lang/Math.hypot (DD)D
      // 0ba: ldc2_w 0.01890625
      // 0bd: dmul
      // 0be: aload 10
      // 0c0: invokevirtual com/larpclient/loader/features/q8/mz$l.scale ()D
      // 0c3: dmul
      // 0c4: dstore 18
      // 0c6: dload 12
      // 0c8: iload 7
      // 0ca: ifne 12c
      // 0cd: aload 0
      // 0ce: getfield com/larpclient/loader/features/q8/mz.u Lorg/joml/Vector3f;
      // 0d1: getfield org/joml/Vector3f.x F
      // 0d4: f2d
      // 0d5: dmul
      // 0d6: dload 14
      // 0d8: aload 0
      // 0d9: getfield com/larpclient/loader/features/q8/mz.u Lorg/joml/Vector3f;
      // 0dc: getfield org/joml/Vector3f.y F
      // 0df: f2d
      // 0e0: dmul
      // 0e1: dadd
      // 0e2: dload 16
      // 0e4: aload 0
      // 0e5: getfield com/larpclient/loader/features/q8/mz.u Lorg/joml/Vector3f;
      // 0e8: getfield org/joml/Vector3f.z F
      // 0eb: f2d
      // 0ec: dmul
      // 0ed: dadd
      // 0ee: dload 18
      // 0f0: dneg
      // 0f1: dcmpg
      // 0f2: ifge 0f8
      // 0f5: goto 1fb
      // 0f8: aload 0
      // 0f9: getfield com/larpclient/loader/features/q8/mz.P Lorg/joml/Matrix4f;
      // 0fc: aload 1
      // 0fd: invokevirtual com/mojang/blaze3d/vertex/PoseStack.last ()Lcom/mojang/blaze3d/vertex/PoseStack$Pose;
      // 100: invokevirtual com/mojang/blaze3d/vertex/PoseStack$Pose.pose ()Lorg/joml/Matrix4f;
      // 103: invokevirtual org/joml/Matrix4f.set (Lorg/joml/Matrix4fc;)Lorg/joml/Matrix4f;
      // 106: dload 12
      // 108: d2f
      // 109: dload 14
      // 10b: d2f
      // 10c: dload 16
      // 10e: d2f
      // 10f: invokevirtual org/joml/Matrix4f.translate (FFF)Lorg/joml/Matrix4f;
      // 112: pop
      // 113: aload 0
      // 114: aload 10
      // 116: aload 2
      // 117: getfield net/minecraft/client/renderer/state/level/CameraRenderState.orientation Lorg/joml/Quaternionf;
      // 11a: invokevirtual com/larpclient/loader/features/q8/mz.t (Lcom/larpclient/loader/features/q8/mz$l;Lorg/joml/Quaternionfc;)V
      // 11d: ldc2_w 0.01890625
      // 120: ldc2_w 32.0
      // 123: aload 10
      // 125: invokevirtual com/larpclient/loader/features/q8/mz$l.scale ()D
      // 128: invokestatic java/lang/Math.min (DD)D
      // 12b: dmul
      // 12c: d2f
      // 12d: fstore 20
      // 12f: aload 0
      // 130: getfield com/larpclient/loader/features/q8/mz.P Lorg/joml/Matrix4f;
      // 133: fload 20
      // 135: fload 20
      // 137: fneg
      // 138: fload 20
      // 13a: invokevirtual org/joml/Matrix4f.scale (FFF)Lorg/joml/Matrix4f;
      // 13d: fconst_0
      // 13e: aload 11
      // 140: getfield com/larpclient/loader/features/q8/mz$e.centerY F
      // 143: fneg
      // 144: fconst_0
      // 145: invokevirtual org/joml/Matrix4f.translate (FFF)Lorg/joml/Matrix4f;
      // 148: pop
      // 149: aload 0
      // 14a: aload 10
      // 14c: invokevirtual com/larpclient/loader/features/q8/mz$l.motion ()Lcom/larpclient/loader/features/q8/mz$x;
      // 14f: putfield com/larpclient/loader/features/q8/mz.Y Lcom/larpclient/loader/features/q8/mz$x;
      // 152: aload 0
      // 153: iload 7
      // 155: ifne 1ec
      // 158: aload 11
      // 15a: getfield com/larpclient/loader/features/q8/mz$e.width I
      // 15d: putfield com/larpclient/loader/features/q8/mz.W I
      // 160: aload 0
      // 161: aload 11
      // 163: getfield com/larpclient/loader/features/q8/mz$e.height I
      // 166: i2f
      // 167: ldc_w 9.0
      // 16a: fdiv
      // 16b: putfield com/larpclient/loader/features/q8/mz.G F
      // 16e: iload 4
      // 170: ifeq 1c7
      // 173: aload 0
      // 174: getfield com/larpclient/loader/features/q8/mz.P Lorg/joml/Matrix4f;
      // 177: fconst_1
      // 178: fconst_1
      // 179: ldc_w -0.03
      // 17c: invokevirtual org/joml/Matrix4f.translate (FFF)Lorg/joml/Matrix4f;
      // 17f: pop
      // 180: aload 0
      // 181: getfield com/larpclient/loader/features/q8/mz.o Lcom/larpclient/loader/features/q8/b1;
      // 184: aload 0
      // 185: ldc_w -15724520
      // 188: aload 10
      // 18a: invokevirtual com/larpclient/loader/features/q8/mz$l.color ()I
      // 18d: bipush 24
      // 18f: iushr
      // 190: i2d
      // 191: ldc2_w 255.0
      // 194: ddiv
      // 195: ldc2_w 0.65
      // 198: dmul
      // 199: dload 5
      // 19b: dmul
      // 19c: invokestatic com/larpclient/gb.n (ID)I
      // 19f: dup_x1
      // 1a0: putfield com/larpclient/loader/features/q8/mz.e I
      // 1a3: putfield com/larpclient/loader/features/q8/b1.y I
      // 1a6: aload 0
      // 1a7: bipush 1
      // 1a8: putfield com/larpclient/loader/features/q8/mz.U Z
      // 1ab: aload 11
      // 1ad: getfield com/larpclient/loader/features/q8/mz$e.text Lnet/minecraft/client/gui/Font$PreparedText;
      // 1b0: aload 0
      // 1b1: invokeinterface net/minecraft/client/gui/Font$PreparedText.visit (Lnet/minecraft/client/gui/Font$GlyphVisitor;)V 2
      // 1b6: aload 0
      // 1b7: getfield com/larpclient/loader/features/q8/mz.P Lorg/joml/Matrix4f;
      // 1ba: ldc_w -1.0
      // 1bd: ldc_w -1.0
      // 1c0: ldc_w 0.03
      // 1c3: invokevirtual org/joml/Matrix4f.translate (FFF)Lorg/joml/Matrix4f;
      // 1c6: pop
      // 1c7: aload 0
      // 1c8: getfield com/larpclient/loader/features/q8/mz.o Lcom/larpclient/loader/features/q8/b1;
      // 1cb: aload 0
      // 1cc: aload 10
      // 1ce: invokevirtual com/larpclient/loader/features/q8/mz$l.color ()I
      // 1d1: aload 10
      // 1d3: invokevirtual com/larpclient/loader/features/q8/mz$l.color ()I
      // 1d6: bipush 24
      // 1d8: iushr
      // 1d9: i2d
      // 1da: ldc2_w 255.0
      // 1dd: ddiv
      // 1de: dload 5
      // 1e0: dmul
      // 1e1: invokestatic com/larpclient/gb.n (ID)I
      // 1e4: dup_x1
      // 1e5: putfield com/larpclient/loader/features/q8/mz.e I
      // 1e8: putfield com/larpclient/loader/features/q8/b1.y I
      // 1eb: aload 0
      // 1ec: bipush 0
      // 1ed: putfield com/larpclient/loader/features/q8/mz.U Z
      // 1f0: aload 11
      // 1f2: getfield com/larpclient/loader/features/q8/mz$e.text Lnet/minecraft/client/gui/Font$PreparedText;
      // 1f5: aload 0
      // 1f6: invokeinterface net/minecraft/client/gui/Font$PreparedText.visit (Lnet/minecraft/client/gui/Font$GlyphVisitor;)V 2
      // 1fb: iinc 8 1
      // 1fe: iload 7
      // 200: ifeq 053
      // 203: aload 0
      // 204: getfield com/larpclient/loader/features/q8/mz.A Lcom/larpclient/g6;
      // 207: aload 0
      // 208: invokedynamic apply (Lcom/larpclient/loader/features/q8/mz;)Ljava/util/function/UnaryOperator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/larpclient/loader/features/q8/mz.c (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;)Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;, (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;)Lnet/minecraft/client/renderer/rendertype/PreparedRenderType; ]
      // 20d: invokevirtual com/larpclient/g6.u (Ljava/util/function/UnaryOperator;)V
      // 210: aload 0
      // 211: getfield com/larpclient/loader/features/q8/mz.o Lcom/larpclient/loader/features/q8/b1;
      // 214: aconst_null
      // 215: putfield com/larpclient/loader/features/q8/b1.O Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 218: aload 0
      // 219: aconst_null
      // 21a: putfield com/larpclient/loader/features/q8/mz.Y Lcom/larpclient/loader/features/q8/mz$x;
      // 21d: goto 24a
      // 220: astore 8
      // 222: aload 0
      // 223: aload 8
      // 225: invokevirtual com/larpclient/loader/features/q8/mz.v (Ljava/lang/RuntimeException;)V
      // 228: aload 0
      // 229: getfield com/larpclient/loader/features/q8/mz.o Lcom/larpclient/loader/features/q8/b1;
      // 22c: aconst_null
      // 22d: putfield com/larpclient/loader/features/q8/b1.O Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 230: aload 0
      // 231: aconst_null
      // 232: putfield com/larpclient/loader/features/q8/mz.Y Lcom/larpclient/loader/features/q8/mz$x;
      // 235: goto 24a
      // 238: astore 21
      // 23a: aload 0
      // 23b: getfield com/larpclient/loader/features/q8/mz.o Lcom/larpclient/loader/features/q8/b1;
      // 23e: aconst_null
      // 23f: putfield com/larpclient/loader/features/q8/b1.O Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 242: aload 0
      // 243: aconst_null
      // 244: putfield com/larpclient/loader/features/q8/mz.Y Lcom/larpclient/loader/features/q8/mz$x;
      // 247: aload 21
      // 249: athrow
      // 24a: return
      // try (18 -> 254): 262 java/lang/RuntimeException
      // try (18 -> 254): 274 null
      // try (262 -> 266): 274 null
      // try (274 -> 275): 274 null
   }

   private boolean M(TextRenderable var1) {

      double var35 = 0;
      double var34 = 0;
      int var10000 = __$h.e;
      com.larpclient.loader.features.q8.mz.x var3 = this.Y;
      float var4 = (var1.left() + var1.right()) * 0.5F;
      int var2 = var10000;
      float var5 = (var1.top() + var1.bottom()) * 0.5F;
      double var6 = this.W <= 0 ? 0.0 : Math.clamp((var4 + this.W * 0.5) / this.W, 0.0, 1.0);
      double var8 = 1.0;
      double var10 = 0.0;
      double var12 = 0.0;
      double var14 = 0.0;
      double var16 = 0.0;
      double var18 = 1.0;
      double var20 = this.G;
      com.larpclient.loader.features.q8.mz.x var31 = var3;
      if (var2 == 0) {
         label76:
         if (var3.kind() != false) {
            var8 = Math.clamp((var3.reveal() - var6 * 0.55) / 0.44999999999999996, 0.0, 1.0);
            var10 = Math.clamp((var3.exit() - var6 * 0.4) / 0.6, 0.0, 1.0);
            double var22 = 1.0 - Math.pow(1.0 - var8, 3.0);
            com.larpclient.loader.features.q8.mz.x var32 = var3;
            if (var2 == 0) {
               if ((var3.kind() ? 1 : 0) == 3) {
                  double var24 = m(var8);
                  double var26 = Math.sin(var6 * 91.7 + 1.3) * 0.55;
                  var14 = var20 * 9.0 * (-12.0 * (1.0 - var24) + 14.0 * var10 * var10);
                  var16 = var26 * (1.0 - var24) + var26 * 1.6 * var10;
                  if (var2 == 0) {
                     break label76;
                  }
               }

               var32 = var3;
            }

            if ((var32.kind() ? 1 : 0) == 1) {
               double var29 = 1.0 + 2.2 * Math.pow(var8 - 1.0, 3.0) + 1.2 * Math.pow(var8 - 1.0, 2.0);
               var14 = var20 * (7.0 * (1.0 - var22) + 0.7 * Math.sin(var3.time() * 2.4 - var6 * 6.0) * var22 - 10.0 * var10 * var10);
               var12 = var20 * (var6 - 0.5) * 8.0 * var10 * var10;
               var16 = (var6 - 0.5) * 0.6 * var10;
               var18 = (0.4 + 0.6 * var29) * (1.0 - 0.3 * var10);
               if (var2 == 0) {
                  break label76;
               }
            }

            var12 = var20 * -6.0 * (1.0 - var22);
            var14 = var20 * (1.4 * Math.sin(var3.time() * 3.0 - var6 * 7.0) * var22 + 7.0 * var10 * var10);
         }

         var31 = var3;
      }

      label65: {
         label64: {
            label84: {
               var10000 = (var31.kind() ? 1 : 0);
               if (var2 == 0) {
                  if (var10000 != 3) {
                     var36 = com.larpclient.loader.features.q8.a.W(var8) * (1.0 - com.larpclient.loader.features.q8.a.W(var10));
                     break label65;
                  }

                  var34 = var8;
                  if (var2 != 0) {
                     break label84;
                  }

                  double var39;
                  var10000 = (var39 = var8 - 0.0) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
               }

               if (var10000 <= 0) {
                  var35 = 0.0;
                  break label64;
               }

               var34 = var8 * 5.0;
            }

            var35 = com.larpclient.loader.features.q8.a.W(var34);
         }

         var36 = var35 * (1.0 - com.larpclient.loader.features.q8.a.W(var10 * 1.15));
      }

      double var28 = var36;
      double var40;
      var10000 = (var40 = var28 - 0.00392156862745098) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
      if (var2 == 0) {
         if (var10000 < 0) {
            return false;
         }

         var10000 = this.e;
      }

      int var30 = var10000;
      if (var2 == 0) {
         if (!this.U) {
            var10000 = var3.accent();
            if (var2 != 0) {
               return (var10000 != 0);
            }

            if (var10000 >>> 24 != 0) {
               double var25 = 0.5 - 0.5 * Math.cos(var6 * 2.4 - var3.time() * 1.2);
               var30 = gb.o(var30, var3.accent() & 16777215 | var30 & 0xFF000000, var25 * 0.85);
            }
         }

         this.o.y = gb.b(var30, var28);
         this.D.set(this.P).translate(var4 + (float)var12, var5 + (float)var14, 0.0F).rotateZ((float)var16).scale((float)var18).translate(-var4, -var5, 0.0F);
      }

      return true;
   }

   public static double m(double var0) {
      int var10000 = __$h.e;
      var0 = Math.clamp(var0, 0.0, 1.0);
      double var3 = 7.5625;
      double var5 = 2.75;
      int var2 = var10000;
      double var11 = var0;
      if (var2 == 0) {
         if (var0 < 1.0 / var5) {
            return var3 * var0 * var0;
         }

         var11 = var0;
      }

      if (var2 == 0) {
         if (var11 < 2.0 / var5) {
            var0 -= 1.5 / var5;
            return var3 * var0 * var0 + 0.75;
         }

         var11 = var0;
      }

      double var10001 = 2.5;
      if (var2 == 0) {
         if (var11 < 2.5 / var5) {
            var0 -= 2.25 / var5;
            return var3 * var0 * var0 + 0.9375;
         }

         var0 -= 2.625 / var5;
         var11 = var3 * var0 * var0;
         var10001 = 0.984375;
      }

      return var11 + var10001;
   }

   private void t(mz.l var1, Quaternionfc var2) {
      this.P.rotate((Quaternionfc)(var1.worldAligned() ? this.y.set(var1.qx(), var1.qy(), var1.qz(), var1.qw()).normalize() : var2));
   }

   private void v(RuntimeException var1) {
      int var2 = __$h.e;
      this.k = true;
      if (var2 == 0) {
         this.k();
         this.S.clear();
         if (this.A != null) {
            this.A.close();
            this.A = null;
         }

         gw.F(a(10572, -32139), a(10562, -10254), var1);
      }
   }

   private void J() {
      int var1;
      mz var10000;
      label87: {
         label86: {
            var1 = __$h.e;
            Font var2 = Minecraft.getInstance().font;
            if (var1 == 0) {
               if (this.T == var2) {
                  var10000 = this;
                  if (var1 != 0) {
                     break label87;
                  }

                  if (this.c == ri.c()) {
                     break label86;
                  }
               }

               this.S.clear();
               this.T = var2;
            }

            this.c = ri.c();
         }

         var10000 = this;
      }

      if (var1 == 0) {
         label55:
         if (var10000.j != com.larpclient.bk.U) {
            this.S.clear();
            this.k = false;
            this.j = com.larpclient.bk.U;
            int var3 = 0;

            while (var3 < 3) {
               if (var1 != 0) {
                  break label55;
               }

               int var4 = 0;

               while (true) {
                  if (var4 < 2) {
                     if (var1 != 0) {
                        break;
                     }

                     Builder var5 = RenderPipeline.builder(new Snippet[]{RenderPipelines.WORLD_TEXT_SNIPPET})
                        .withLocation(Identifier.fromNamespaceAndPath(a(10563, 1050), "world_text_" + var3 + "_" + var4))
                        .withVertexShader(a(10564, 7884))
                        .withFragmentShader(Identifier.fromNamespaceAndPath(a(10565, 862), a(10573, 27640)))
                        .withCull(false)
                        .withDepthStencilState(
                           var3 == 1
                              ? Optional.empty()
                              : Optional.of(new DepthStencilState(var3 == 2 ? CompareOp.LESS_THAN : CompareOp.GREATER_THAN_OR_EQUAL, false))
                        );
                     if (var1 == 0) {
                        if (var4 == 1) {
                           var5.withShaderDefine(a(10560, -1545));
                        }

                        this.B[var3][var4] = var5.build();
                        com.larpclient.bg.V(this.B[var3][var4]);
                        var4++;
                     }

                     if (var1 == 0) {
                        continue;
                     }
                  }

                  var3++;
                  break;
               }

               if (var1 != 0) {
                  break;
               }
            }

            gw.C(a(10567, 26423), a(10561, -18669), new Object[0]);
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.A != null) {
            return;
         }

         var10000 = this;
      }

      var10000.A = new g6();
   }

   private com.larpclient.loader.features.q8.mz.e g(String var1) {
      int var10000 = __$h.e;
      com.larpclient.loader.features.q8.mz.e var3 = this.S.get(var1);
      int var2 = var10000;
      com.larpclient.loader.features.q8.mz.e var9 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            Component var4 = ri.P(var1);
            int var5 = this.T.width(var4);
            PreparedText var6 = this.T.prepareText(var4.getVisualOrderText(), -var5 / 2.0F, 0.0F, -1, false, false, 0);
            ScreenRectangle var7 = var6.bounds();
            com.larpclient.loader.features.q8.mz.e var8 = new com.larpclient.loader.features.q8.mz.e(
               var6, var5, var7 == null ? 32 : var7.height(), var7 == null ? 16.0F : var7.top() + var7.height() / 2.0F
            );
            if (var2 == 0) {
               if (this.S.size() >= 256) {
                  this.S.remove(this.S.keySet().iterator().next());
               }

               this.S.put(var1, var8);
            }

            return var8;
         }

         var9 = var3;
      }

      return var9;
   }

   public boolean f() {
      int var1 = __$h.e;
      boolean var10000 = this.k;
      if (var1 == 0) {
         var10000 = !this.k;
      }

      return var10000;
   }

   public int S(String var1) {
      int var2 = __$h.e;
      int var10000 = (var1.isEmpty() ? 1 : 0);
      if (var2 == 0) {
         if (var10000 != 0) {
            return 0;
         }

         this.J();
         var10000 = this.g(var1).width;
      }

      return var10000;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void N(PoseStack var1, CameraRenderState var2, _b var3, mq var4, boolean var5) {
      mq var20 = null;
      int var21 = 0;
      int var22 = 0;
      int var6;
      int var10000;
      var6 = __$h.e;
      var10000 = (this.k ? 1 : 0);
      label143:
      if (var6 == 0) {
         if (this.k) {
            var10000 = this.j;
            if (var6 != 0) {
               break label143;
            }

            if (this.j == com.larpclient.bk.U) {
               return;
            }
         }

         var10000 = (var5 ? 1 : 0);
      }

      label135: {
         label147: {
            if (var6 == 0) {
               if (var10000 == 0) {
                  break label135;
               }

               var20 = var4;
               if (var6 != 0) {
                  break label147;
               }

               var10000 = var4.f;
            }

            if (var10000 == 0) {
               return;
            }

            var20 = var4;
         }

         if (var20.V <= 0.0) {
            return;
         }
      }

      long var7 = q2.W();
      boolean var13 = false /* VF: Semaphore variable */;

      short var10001;
      label159: {
         try {
            int var9;
            label108: {
               var13 = true;
               this.J();
               var9 = this.i;
               if (var6 == 0) {
                  if (var4.L != com.larpclient.loader.features.q8.mq.v.f) {
                     break label108;
                  }

                  this.x = 2;
               }

               this.m(var1, var2, var3, var4, (boolean)var5, var9, 0.18);
            }

            this.x = var4.L == com.larpclient.loader.features.q8.mq.v.a ? 1 : 0;
            var22 = 10572;
            this.m(var1, var2, var3, var4, (boolean)var5, var9, 1.0);
            var10001 = -32139;
            var13 = false;
            break label159;
         } catch (RuntimeException var14) {
            if (var6 != 0) {
               var13 = false;
               return;
            }

            this.k = true;
            if (this.A != null) {
               this.A.close();
               this.A = null;
            }

            this.S.clear();
            gw.F(a(10572, -32139), a(10566, 12836), var14);
            var21 = 10572;
            var13 = false;
         } finally {
            if (var13) {
               this.o.O = null;
               q2.h(a(10572, -32139), var7);
            }
         }

         this.o.O = null;
         q2.h(a(var21, -32139), var7);
         return;
      }

      this.o.O = null;
      q2.h(a(var22, var10001), var7);
   }

   private int C(_b var1, CameraRenderState var2) {
      double[] var31 = null;
      mz var30 = null;
      int var4 = 0;
      int var10000 = __$h.e;
      double var5 = Math.sin(var1.C);
      double var7 = Math.cos(var1.C);
      Vec3 var9 = var2.pos;
      jn[] var10 = var1.G();
      int var11 = var10.length;
      int var3 = var10000;
      int var12 = 0;

      while (true) {
         if (var12 < var11) {
            jn var13 = var10[var12];
            if (var3 == 0) {
               var10000 = (var13.b ? 1 : 0);
               if (var3 != 0) {
                  break;
               }

               label51:
               if (var13.b) {
                  jn var28 = var13;
                  if (var3 == 0) {
                     if (var13.S < 0.00392156862745098) {
                        break label51;
                     }

                     var28 = var13;
                  }

                  double var14 = var28.X + var13.s;
                  double var16 = var13.m + var13.q;
                  double var18 = var1.m + var14 * var7 + var16 * var5 - var9.x;
                  double var20 = var1.Q + var13.N + var13.p - var9.y;
                  double var22 = var1.s + var16 * var7 - var14 * var5 - var9.z;
                  double var24 = var18 * var18 + var20 * var20 + var22 * var22;
                  int var26 = var4++;

                  label43: {
                     int var10001;
                     while (true) {
                        if (var26 > 0) {
                           var30 = this;
                           if (var3 != 0) {
                              break label43;
                           }

                           var31 = this.n;
                           var10001 = var26;
                           if (var3 != 0) {
                              break;
                           }

                           if (this.n[var26 - 1] < var24) {
                              this.n[var26] = this.n[var26 - 1];
                              this.E[var26] = this.E[var26 - 1];
                              var26--;
                              if (var3 == 0) {
                                 continue;
                              }
                           }
                        }

                        var31 = this.n;
                        var10001 = var26;
                        break;
                     }

                     var31[var10001] = var24;
                     var30 = this;
                  }

                  var30.E[var26] = var13;
               }

               var12++;
            }

            if (var3 == 0) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void m(PoseStack var1, CameraRenderState var2, _b var3, mq var4, boolean var5, int var6, double var7) {
      mz var40 = null;
      mz var44 = null;
      int var10000 = __$h.e;
      double var10 = Math.sin(var3.C);
      int var9 = var10000;
      double var12 = Math.cos(var3.C);
      Vec3 var14 = var2.pos;
      this.u.set(0.0F, 0.0F, -1.0F).rotate(var2.orientation);
      int var15 = 0;

      while (true) {
         if (var15 < var6) {
            var40 = this;
            if (var9 != 0) {
               break;
            }

            label110: {
               jn var16 = this.E[var15];
               double var17 = Math.sqrt(this.n[var15]);
               double var41 = var17;
               mq var10001 = var4;
               if (var9 == 0) {
                  if (var17 >= var4.S) {
                     break label110;
                  }

                  var41 = var16.S;
                  var10001 = var4;
               }

               double var19 = var41 * var10001.p * var7;
               if (var9 == 0) {
                  if (var4.K) {
                     double var21 = Math.min(var4.y, var4.S - 0.1);
                     var19 *= 1.0 - com.larpclient.loader.features.q8.a.W((var17 - var21) / (var4.S - var21));
                  }

                  var19 *= com.larpclient.loader.features.q8.a.W(var17 / 0.8);
               }

               var10000 = (var5 ? 1 : 0);
               if (var9 == 0) {
                  if (var5 != false) {
                     var19 *= var4.V;
                  }

                  var10000 = ((com.larpclient.loader.features.q8.mz)null).c.v[var4.m.ordinal()];
               }
               int var38 = switch (var10000) {
                  case 1 -> var4.Y;
                  case 2 -> gb.o(var4.Y, var4.j, (Math.sin(var16.R) + 1.0) * 0.5);
                  case 3 -> gb.C((float)((var3.U() * 0.035 + var16.R / (Math.PI * 2)) % 1.0), 0.45F, 1.0F);
                  default -> throw new MatchException(null, null);
               };
               var38 = gb.b(var38, var19);
               label66:
               if (var38 >>> 24 >= 1) {
                  com.larpclient.loader.features.q8.mz.e var22;
                  label87: {
                     label86: {
                        double var27;
                        double var31;
                        label85: {
                           label84: {
                              var22 = this.g(var16.U);
                              double var23 = var16.X + var16.s;
                              double var25 = var16.m + var16.q;
                              var27 = var3.m + var23 * var12 + var25 * var10 - var14.x;
                              double var29 = var3.Q + var16.N + var16.p - var14.y;
                              var31 = var3.s + var25 * var12 - var23 * var10 - var14.z;
                              double var33 = Math.hypot(var22.width + 12, var22.height + 8) * 0.01890625 * var4.T * (1.0 + var16.h * var4.Q) * var16.f * 0.5;
                              if (var9 == 0) {
                                 if (var27 * this.u.x + var29 * this.u.y + var31 * this.u.z < -var33) {
                                    break label66;
                                 }

                                 var44 = this;
                                 if (var9 != 0) {
                                    break label84;
                                 }

                                 this.P.set(var1.last().pose()).translate((float)var27, (float)var29, (float)var31);
                              }

                              switch (((com.larpclient.loader.features.q8.mz)null).c.W[var4.n.ordinal()]) {
                                 case 1:
                                    var44 = this;
                                    break;
                                 case 2:
                                    break label85;
                                 case 3:
                                    break label86;
                                 default:
                                    break label87;
                              }
                           }

                           var44.P.rotate(var2.orientation);
                           if (var9 == 0) {
                              break label87;
                           }
                        }

                        this.P.rotateY((float)Math.atan2(-var27, -var31));
                        if (var9 == 0) {
                           break label87;
                        }
                     }

                     this.P.rotateY((float)var16.L).rotateX((float)var16.W);
                  }

                  double var35 = var4.B == com.larpclient.loader.features.q8.mq.s.Z ? 0.0 : var16.g;
                  this.P.rotateZ((float)(var16.O + var35));
                  float var37 = (float)(0.01890625 * var4.T * (1.0 + var16.h * var4.Q) * var16.f);
                  mz var45 = this;
                  if (var9 == 0) {
                     this.P.scale(var37, -var37, var37).translate(0.0F, -var22.centerY, 0.0F);
                     if (var4.g && var5 == false) {
                        this.P.translate(2.0F, 2.0F, -0.03F);
                        this.o.y = gb.n(-15724520, (var38 >>> 24) / 255.0 * 0.5);
                        var22.text.visit(this);
                        this.P.translate(-2.0F, -2.0F, 0.03F);
                     }

                     var45 = this;
                  }

                  var45.o.y = var38;
                  var22.text.visit(this);
               }
            }

            var15++;
            if (var9 == 0) {
               continue;
            }
         }

         var40 = this;
         break;
      }

      var40.A.u(this::c);
   }

   private PreparedRenderType c(PreparedRenderType var1) {
      int var2 = var1.pipeline() == RenderPipelines.TEXT_GRAYSCALE ? 1 : 0;
      return k_.v(var1, this.B[this.x][var2]);
   }

   public void acceptRenderable(TextRenderable var1) {
      int var2 = __$h.e;
      mz var10000 = this;
      if (var2 == 0) {
         this.o.O = this.A.M(var1.renderType(DisplayMode.NORMAL));
         if (this.Y == null) {
            var1.render(this.P, this.o, 15728880, false);
            if (var2 == 0) {
               return;
            }
         }

         var10000 = this;
      }

      if (var10000.M(var1)) {
         var1.render(this.D, this.o, 15728880, false);
      }
   }

   public void W() {
      int var1 = __$h.e;
      mz var10000 = this;
      if (var1 == 0) {
         if (this.A == null) {
            return;
         }

         var10000 = this;
      }

      var10000.A.E();
   }

   @Override
   public void close() {
      int var10000 = __$h.e;
      this.S.clear();
      int var1 = var10000;
      this.k();
      mz var2 = this;
      if (var1 == 0) {
         Arrays.fill(this.E, null);
         if (this.A != null) {
            this.A.close();
            this.A = null;
         }

         this.k = false;
         var2 = this;
      }

      var2.j = -1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class h {
      mz.l Y;
      com.larpclient.loader.features.q8.mz.e a;
      double X;
   }

   public record l(
      String text,
      double x,
      double y,
      double z,
      double scale,
      int color,
      float qx,
      float qy,
      float qz,
      float qw,
      boolean worldAligned,
      com.larpclient.loader.features.q8.mz.x motion
   ) {
      public l(String var1, double var2, double var4, double var6, double var8, int var10) {
         this(var1, var2, var4, var6, var8, var10, 0.0F, 0.0F, 0.0F, 1.0F, false);
      }

      public l(String var1, double var2, double var4, double var6, double var8, int var10, float var11, float var12, float var13, float var14, boolean var15) {
         this(var1, var2, var4, var6, var8, var10, var11, var12, var13, var14, var15, null);
      }
   }

   public static class e { public e(Object... args) {} 
    public static int width = 0;

    public static int height = 0;

    public static java.lang.String text = null;
}

   public static class x { public x(Object... args) {} 
    public static boolean kind(Object... args) { return false; }

    public static double reveal(Object... args) { return 0; }

    public static double exit(Object... args) { return 0; }

    public static double time(Object... args) { return 0; }

    public static int accent(Object... args) { return 0; }
}
}
