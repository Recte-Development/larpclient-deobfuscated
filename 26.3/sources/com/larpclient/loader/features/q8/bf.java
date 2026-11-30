package com.larpclient.loader.features.q8;

import com.larpclient.p5;
import com.larpclient.q2;
import com.larpclient.rc;
import com.larpclient.se;
import com.larpclient.loader.pt;
import com.larpclient.module.o9;
import com.larpclient.module.xo;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class bf {
   static float f;
   static float[][] j;
   private static  float[] k;
   private static  float[] V;
   private static  float[] D;
   private static final float N = 1.0E-6F;
   private static final boolean S = false;
   private static  String[] a;
   private static  String[] b;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static boolean s(
      mv var0,
      com.larpclient.loader.nr.m var1,
      AbstractClientPlayer var2,
      InteractionHand var3,
      ItemStack var4,
      float var5,
      float var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10
   ) {
      Minecraft var12 = Minecraft.getInstance();
      int var10000 = __$h.e;
      pt var13 = var1.kind();
      int var11 = var10000;
      boolean var14 = var2.getSkin().model() == PlayerModelType.SLIM;
      bh var15 = b0.M(var13, var14);
      if (var15 == null) {
         return false;
      }

      HumanoidArm var16 = var3 == InteractionHand.MAIN_HAND ? var2.getMainArm() : var2.getMainArm().getOpposite();
      int var17 = var16 == HumanoidArm.RIGHT ? 1 : -1;
      boolean var55 = var13.M();
      if (var11 == 0) {
         if (!var55) {
            _e var18;
            label499: {
               label498: {
                  var18 = var0.N(var3);
                  var55 = var2.isUsingItem();
                  if (var11 == 0) {
                     if (var55) {
                        break label498;
                     }

                     var55 = var12.isWindowActive();
                  }

                  if (var55) {
                     break label499;
                  }
               }

               var18.d();
            }

            double var19 = com.larpclient.pt.i() + Math.clamp(var7, 0.0F, 1.0F) * 0.05;
            _e.f var21 = var18.X(var0.V(var3, var4), var13, var19, var5, var1.idle());
            Matrix4f[] var22 = var0.n(var3).O(var15, var13, var21, var17, var1.scale(), var19);
            Vector3f var23 = new Vector3f(var17 * var1.x(), var1.y() + var21.V, var1.z());
            Vector3f var24 = var22[0].transformPosition(new Vector3f(var17 * var13.b, var13.p, var13.t));
            var8.pushPose();
            boolean var36 = false /* VF: Semaphore variable */;

            int var63;
            try {
               var36 = true;
               P(var8, var3, var17, new Vector3f(var24).add(var23).mul(f, f, 1.0F));
               var8.scale(f, f, 1.0F);
               var8.translate(var23.x, var23.y, var23.z);
               if (var11 == 0) {
                  if (!var2.isInvisible()) {
                     var8.pushPose();

                     try {
                        rc.a(var8, var22[1]);
                        var8.scale(0.72F, 0.72F, 0.72F);
                        K(var2, var3, var16, var17, var13, var8, var9, var10);
                     } finally {
                        var8.popPose();
                     }
                  }

                  rc.a(var8, var22[0]);
               }

               var63 = 0;

               label485:
               while (var63 < var15.parts().size()) {
                  Object var57 = var15.parts().get(var63);

                  label483:
                  while (true) {
                     bh.x var26 = (bh.x)var57;
                     int var58 = var11;
                     var8.pushPose();
                     boolean var40 = false /* VF: Semaphore variable */;

                     try {
                        label524: {
                           var40 = true;
                           if (var58 != 0) {
                              var36 = false;
                              var40 = false;
                              return (var63 != 0);
                           }

                           rc.a(var8, var22[var63 + 2]);
                           int var10001 = var17;
                           if (var11 == 0) {
                              var10001 = var17 < 0 ? 1 : 0;
                           }

                           p5.V(var3, (var10001 != 0), var8, var26.vertices(), var17);
                           bh.x var59 = var26;
                           if (var11 == 0) {
                              if (var26.name().equals(a(-3578, 29580))) {
                                 float[] var10002 = var26.vertices();
                                 int var10006 = var21.z;
                                 if (var11 == 0) {
                                    var10006 = var21.z == 3 ? 1 : 0;
                                 }

                                 se.v(var3, var4, var10002, var17, var8, var5, (var10006 != 0), var9);
                              }

                              var59 = var26;
                           }

                           if (var59.tint()) {
                              float[] var27;
                              int var28;
                              Identifier var60;
                              boolean var10003;
                              label470: {
                                 label516: {
                                    var27 = j[var1.finish()];
                                    var28 = LightCoordsUtil.pack(Math.max(LightCoordsUtil.block(var10), 11), LightCoordsUtil.sky(var10));
                                    var60 = b0.Y(0);
                                    var10003 = var1.glint();
                                    if (var11 == 0) {
                                       if (!var10003) {
                                          break label516;
                                       }

                                       var10003 = var4.hasFoil();
                                    }

                                    if (var11 != 0) {
                                       break label470;
                                    }

                                    if (var10003) {
                                       var10003 = true;
                                       break label470;
                                    }
                                 }

                                 var10003 = false;
                              }

                              var9.submitCustomGeometry(
                                 var8, y(var60, var10003), (var6x, var7x) -> N(var26, var6x, v(var6x), var7x, var28, var17, 0, var27, var19)
                              );
                              int var29 = 1;

                              while (var29 <= 2) {
                                 int var30 = var29;
                                 var57 = var9;
                                 if (var11 != 0) {
                                    var40 = false;
                                    continue label483;
                                 }

                                 var9.order(1)
                                    .submitCustomGeometry(
                                       var8,
                                       RenderTypes.eyes(b0.Y(var29)),
                                       (var7x, var8x) -> N(var26, var7x, v(var7x), var8x, var28, var17, var30, var27, var19)
                                    );
                                 var29++;
                                 if (var11 != 0) {
                                    break;
                                 }
                              }

                              if (var11 == 0) {
                                 var40 = false;
                                 break label524;
                              }
                           }

                           Identifier var61;
                           boolean var62;
                           label447: {
                              label518: {
                                 var61 = b0.k(var13);
                                 var62 = var1.glint();
                                 if (var11 == 0) {
                                    if (!var62) {
                                       break label518;
                                    }

                                    var62 = var4.hasFoil();
                                 }

                                 if (var11 != 0) {
                                    break label447;
                                 }

                                 if (var62) {
                                    var62 = true;
                                    break label447;
                                 }
                              }

                              var62 = false;
                           }

                           var9.submitCustomGeometry(var8, y(var61, var62), (var3x, var4x) -> V(var26, var3x, var4x, var10, var17, false));
                           var40 = false;
                        }
                     } finally {
                        if (var40) {
                           var8.popPose();
                        }
                     }

                     var8.popPose();
                     var63++;
                     if (var11 != 0) {
                        break label485;
                     }
                     break;
                  }
               }

               var63 = 1;
               var36 = false;
            } finally {
               if (var36) {
                  var8.popPose();
               }
            }

            var8.popPose();
            return (var63 != 0);
         }

         var55 = l(var2, var3, var16, var17, var4, var5, var6, var7, var8, var9, var10, var0, var1, var15);
      }

      return var55;
   }

   private static boolean l(
      AbstractClientPlayer param0,
      InteractionHand param1,
      HumanoidArm param2,
      int param3,
      ItemStack param4,
      float param5,
      float param6,
      float param7,
      PoseStack param8,
      SubmitNodeCollector param9,
      int param10,
      mv param11,
      com.larpclient.loader.nr.m param12,
      bh param13
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q8/__$h.e I
      // 003: istore 14
      // 005: aload 0
      // 006: iload 14
      // 008: ifne 012
      // 00b: invokevirtual net/minecraft/client/player/AbstractClientPlayer.isUsingItem ()Z
      // 00e: ifeq 02a
      // 011: aload 0
      // 012: invokevirtual net/minecraft/client/player/AbstractClientPlayer.getUsedItemHand ()Lnet/minecraft/world/InteractionHand;
      // 015: aload 1
      // 016: if_acmpne 02a
      // 019: aload 4
      // 01b: invokestatic com/larpclient/module/ob.Y (Lnet/minecraft/world/item/ItemStack;)Z
      // 01e: iload 14
      // 020: ifne 027
      // 023: ifne 02a
      // 026: bipush 1
      // 027: goto 02b
      // 02a: bipush 0
      // 02b: istore 15
      // 02d: aload 12
      // 02f: invokevirtual com/larpclient/loader/nr$m.kind ()Lcom/larpclient/loader/pt;
      // 032: astore 16
      // 034: iload 15
      // 036: iload 14
      // 038: ifne 04a
      // 03b: ifeq 048
      // 03e: aload 11
      // 040: aload 1
      // 041: aload 4
      // 043: aload 16
      // 045: invokevirtual com/larpclient/loader/features/q8/mv.A (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;Lcom/larpclient/loader/pt;)V
      // 048: iload 15
      // 04a: iload 14
      // 04c: ifne 056
      // 04f: ifne 067
      // 052: aload 0
      // 053: invokevirtual net/minecraft/client/player/AbstractClientPlayer.isAutoSpinAttack ()Z
      // 056: ifne 067
      // 059: aload 4
      // 05b: invokestatic com/larpclient/ek.r (Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/component/SwingAnimation;
      // 05e: invokevirtual net/minecraft/world/item/component/SwingAnimation.type ()Lnet/minecraft/world/item/SwingAnimationType;
      // 061: getstatic net/minecraft/world/item/SwingAnimationType.WHACK Lnet/minecraft/world/item/SwingAnimationType;
      // 064: if_acmpeq 07a
      // 067: aload 16
      // 069: getstatic com/larpclient/loader/pt.M Lcom/larpclient/loader/pt;
      // 06c: if_acmpne 078
      // 06f: aload 11
      // 071: aload 1
      // 072: invokevirtual com/larpclient/loader/features/q8/mv.h (Lnet/minecraft/world/InteractionHand;)Lcom/larpclient/loader/features/q8/mo;
      // 075: invokevirtual com/larpclient/loader/features/q8/mo.L ()V
      // 078: bipush 0
      // 079: ireturn
      // 07a: aload 8
      // 07c: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 07f: invokestatic com/larpclient/pt.i ()D
      // 082: fload 7
      // 084: fconst_0
      // 085: fconst_1
      // 086: invokestatic java/lang/Math.clamp (FFF)F
      // 089: f2d
      // 08a: ldc2_w 0.05
      // 08d: dmul
      // 08e: dadd
      // 08f: dstore 17
      // 091: fconst_0
      // 092: fstore 19
      // 094: aconst_null
      // 095: astore 20
      // 097: aload 16
      // 099: iload 14
      // 09b: ifne 0a6
      // 09e: getstatic com/larpclient/loader/pt.r Lcom/larpclient/loader/pt;
      // 0a1: if_acmpeq 0ac
      // 0a4: aload 16
      // 0a6: getstatic com/larpclient/loader/pt.M Lcom/larpclient/loader/pt;
      // 0a9: if_acmpne 1c3
      // 0ac: aload 11
      // 0ae: aload 1
      // 0af: invokevirtual com/larpclient/loader/features/q8/mv.u (Lnet/minecraft/world/InteractionHand;)Lcom/larpclient/loader/features/q8/bx;
      // 0b2: astore 22
      // 0b4: aload 11
      // 0b6: aload 1
      // 0b7: aload 4
      // 0b9: invokevirtual com/larpclient/loader/features/q8/mv.V (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Object;
      // 0bc: astore 23
      // 0be: aload 4
      // 0c0: aload 0
      // 0c1: aload 1
      // 0c2: invokevirtual net/minecraft/client/player/AbstractClientPlayer.getItemInHand (Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/item/ItemStack;
      // 0c5: invokestatic com/larpclient/module/ob.k (Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z
      // 0c8: iload 14
      // 0ca: ifne 0d1
      // 0cd: ifne 0d4
      // 0d0: bipush 1
      // 0d1: goto 0d5
      // 0d4: bipush 0
      // 0d5: istore 24
      // 0d7: aload 22
      // 0d9: aload 23
      // 0db: fload 6
      // 0dd: iload 24
      // 0df: invokevirtual com/larpclient/loader/features/q8/bx.C (Ljava/lang/Object;FZ)F
      // 0e2: fstore 25
      // 0e4: aload 12
      // 0e6: invokevirtual com/larpclient/loader/nr$m.scale ()F
      // 0e9: fstore 26
      // 0eb: aload 0
      // 0ec: invokestatic com/larpclient/ek.I (Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/InteractionHand;
      // 0ef: aload 1
      // 0f0: if_acmpne 0f7
      // 0f3: bipush 1
      // 0f4: goto 0f8
      // 0f7: bipush 0
      // 0f8: istore 27
      // 0fa: iload 14
      // 0fc: aload 0
      // 0fd: invokestatic com/larpclient/ek.U (Lnet/minecraft/world/entity/LivingEntity;)I
      // 100: istore 28
      // 102: ifne 124
      // 105: aload 16
      // 107: getstatic com/larpclient/loader/pt.r Lcom/larpclient/loader/pt;
      // 10a: if_acmpne 133
      // 10d: aload 22
      // 10f: iload 27
      // 111: iload 28
      // 113: dload 17
      // 115: invokevirtual com/larpclient/loader/features/q8/bx.x (ZID)V
      // 118: iload 3
      // 119: i2f
      // 11a: aload 22
      // 11c: dload 17
      // 11e: invokevirtual com/larpclient/loader/features/q8/bx.h (D)F
      // 121: fmul
      // 122: fstore 19
      // 124: iload 3
      // 125: fload 25
      // 127: fload 26
      // 129: invokestatic com/larpclient/loader/features/q8/j6.S (IFF)Lcom/larpclient/loader/features/q8/g;
      // 12c: astore 21
      // 12e: iload 14
      // 130: ifeq 1c0
      // 133: aload 11
      // 135: aload 1
      // 136: invokevirtual com/larpclient/loader/features/q8/mv.h (Lnet/minecraft/world/InteractionHand;)Lcom/larpclient/loader/features/q8/mo;
      // 139: aload 23
      // 13b: iload 27
      // 13d: iload 14
      // 13f: ifne 147
      // 142: ifeq 153
      // 145: iload 24
      // 147: iload 14
      // 149: ifne 150
      // 14c: ifne 153
      // 14f: bipush 1
      // 150: goto 154
      // 153: bipush 0
      // 154: iload 28
      // 156: dload 17
      // 158: invokevirtual com/larpclient/loader/features/q8/mo.H (Ljava/lang/Object;ZID)F
      // 15b: fstore 29
      // 15d: aload 0
      // 15e: getfield net/minecraft/client/player/AbstractClientPlayer.walkAnimation Lnet/minecraft/world/entity/WalkAnimationState;
      // 161: astore 30
      // 163: iload 24
      // 165: iload 14
      // 167: ifne 176
      // 16a: ifne 195
      // 16d: aload 0
      // 16e: iload 14
      // 170: ifne 17a
      // 173: invokevirtual net/minecraft/client/player/AbstractClientPlayer.onGround ()Z
      // 176: ifeq 195
      // 179: aload 0
      // 17a: iload 14
      // 17c: ifne 186
      // 17f: invokevirtual net/minecraft/client/player/AbstractClientPlayer.isPassenger ()Z
      // 182: ifne 195
      // 185: aload 0
      // 186: invokevirtual net/minecraft/client/player/AbstractClientPlayer.isInWater ()Z
      // 189: iload 14
      // 18b: ifne 192
      // 18e: ifne 195
      // 191: bipush 1
      // 192: goto 196
      // 195: bipush 0
      // 196: istore 31
      // 198: fload 29
      // 19a: aload 30
      // 19c: fload 7
      // 19e: invokevirtual net/minecraft/world/entity/WalkAnimationState.position (F)F
      // 1a1: iload 31
      // 1a3: ifeq 1b0
      // 1a6: aload 30
      // 1a8: fload 7
      // 1aa: invokevirtual net/minecraft/world/entity/WalkAnimationState.speed (F)F
      // 1ad: goto 1b1
      // 1b0: fconst_0
      // 1b1: invokestatic com/larpclient/loader/features/q8/mo.N (FFF)Lorg/joml/Vector2f;
      // 1b4: astore 20
      // 1b6: iload 3
      // 1b7: fload 25
      // 1b9: fload 26
      // 1bb: invokestatic com/larpclient/loader/features/q8/j6.L (IFF)Lcom/larpclient/loader/features/q8/g;
      // 1be: astore 21
      // 1c0: goto 1cd
      // 1c3: iload 3
      // 1c4: fload 5
      // 1c6: fload 6
      // 1c8: invokestatic com/larpclient/loader/features/q8/j6.O (IFF)Lcom/larpclient/loader/features/q8/g;
      // 1cb: astore 21
      // 1cd: new org/joml/Vector3f
      // 1d0: dup
      // 1d1: iload 3
      // 1d2: i2f
      // 1d3: aload 12
      // 1d5: invokevirtual com/larpclient/loader/nr$m.x ()F
      // 1d8: fmul
      // 1d9: aload 12
      // 1db: invokevirtual com/larpclient/loader/nr$m.y ()F
      // 1de: aload 12
      // 1e0: invokevirtual com/larpclient/loader/nr$m.z ()F
      // 1e3: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 1e6: astore 22
      // 1e8: aload 8
      // 1ea: aload 1
      // 1eb: iload 3
      // 1ec: aload 21
      // 1ee: invokevirtual com/larpclient/loader/features/q8/g.weapon ()Lorg/joml/Matrix4f;
      // 1f1: new org/joml/Vector3f
      // 1f4: dup
      // 1f5: invokespecial org/joml/Vector3f.<init> ()V
      // 1f8: invokevirtual org/joml/Matrix4f.getTranslation (Lorg/joml/Vector3f;)Lorg/joml/Vector3f;
      // 1fb: aload 22
      // 1fd: invokevirtual org/joml/Vector3f.add (Lorg/joml/Vector3fc;)Lorg/joml/Vector3f;
      // 200: invokestatic com/larpclient/loader/features/q8/bf.P (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/InteractionHand;ILorg/joml/Vector3f;)V
      // 203: aload 8
      // 205: aload 22
      // 207: getfield org/joml/Vector3f.x F
      // 20a: aload 22
      // 20c: getfield org/joml/Vector3f.y F
      // 20f: aload 22
      // 211: getfield org/joml/Vector3f.z F
      // 214: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 217: aload 16
      // 219: getstatic com/larpclient/loader/pt.j Lcom/larpclient/loader/pt;
      // 21c: if_acmpne 268
      // 21f: aload 11
      // 221: aload 1
      // 222: invokevirtual com/larpclient/loader/features/q8/mv.N (Lnet/minecraft/world/InteractionHand;)Lcom/larpclient/loader/features/q8/_e;
      // 225: astore 23
      // 227: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 22a: invokevirtual net/minecraft/client/Minecraft.isWindowActive ()Z
      // 22d: ifne 235
      // 230: aload 23
      // 232: invokevirtual com/larpclient/loader/features/q8/_e.d ()V
      // 235: aload 11
      // 237: aload 1
      // 238: invokevirtual com/larpclient/loader/features/q8/mv.q (Lnet/minecraft/world/InteractionHand;)Lcom/larpclient/loader/features/q8/mi;
      // 23b: aload 23
      // 23d: aload 11
      // 23f: aload 1
      // 240: aload 4
      // 242: invokevirtual com/larpclient/loader/features/q8/mv.V (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Object;
      // 245: aload 16
      // 247: dload 17
      // 249: fload 5
      // 24b: bipush 0
      // 24c: invokevirtual com/larpclient/loader/features/q8/_e.X (Ljava/lang/Object;Lcom/larpclient/loader/pt;DFZ)Lcom/larpclient/loader/features/q8/_e$f;
      // 24f: dload 17
      // 251: invokevirtual com/larpclient/loader/features/q8/mi.i (Lcom/larpclient/loader/features/q8/_e$f;D)Lcom/larpclient/loader/features/q8/mi$z;
      // 254: astore 24
      // 256: aload 21
      // 258: iload 3
      // 259: aload 24
      // 25b: invokevirtual com/larpclient/loader/features/q8/mi$z.phase ()F
      // 25e: aload 24
      // 260: invokevirtual com/larpclient/loader/features/q8/mi$z.weight ()F
      // 263: invokestatic com/larpclient/loader/features/q8/j6.d (Lcom/larpclient/loader/features/q8/g;IFF)Lcom/larpclient/loader/features/q8/g;
      // 266: astore 21
      // 268: aload 0
      // 269: iload 14
      // 26b: ifne 28f
      // 26e: invokevirtual net/minecraft/client/player/AbstractClientPlayer.isInvisible ()Z
      // 271: ifne 2af
      // 274: aload 8
      // 276: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 279: aload 8
      // 27b: aload 21
      // 27d: invokevirtual com/larpclient/loader/features/q8/g.arm ()Lorg/joml/Matrix4f;
      // 280: invokestatic com/larpclient/rc.a (Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4fc;)V
      // 283: aload 8
      // 285: ldc 0.72
      // 287: ldc 0.72
      // 289: ldc 0.72
      // 28b: invokevirtual com/mojang/blaze3d/vertex/PoseStack.scale (FFF)V
      // 28e: aload 0
      // 28f: aload 1
      // 290: aload 2
      // 291: iload 3
      // 292: aload 16
      // 294: aload 8
      // 296: aload 9
      // 298: iload 10
      // 29a: invokestatic com/larpclient/loader/features/q8/bf.K (Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/entity/HumanoidArm;ILcom/larpclient/loader/pt;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V
      // 29d: aload 8
      // 29f: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 2a2: goto 2af
      // 2a5: astore 32
      // 2a7: aload 8
      // 2a9: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 2ac: aload 32
      // 2ae: athrow
      // 2af: aload 8
      // 2b1: aload 21
      // 2b3: invokevirtual com/larpclient/loader/features/q8/g.weapon ()Lorg/joml/Matrix4f;
      // 2b6: invokestatic com/larpclient/rc.a (Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4fc;)V
      // 2b9: aload 20
      // 2bb: astore 23
      // 2bd: aload 13
      // 2bf: invokevirtual com/larpclient/loader/features/q8/bh.parts ()Ljava/util/List;
      // 2c2: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2c7: astore 24
      // 2c9: aload 24
      // 2cb: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2d0: ifeq 3fc
      // 2d3: aload 24
      // 2d5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2da: checkcast com/larpclient/loader/features/q8/bh$x
      // 2dd: astore 25
      // 2df: aload 8
      // 2e1: iload 14
      // 2e3: ifne 304
      // 2e6: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 2e9: aload 25
      // 2eb: invokevirtual com/larpclient/loader/features/q8/bh$x.name ()Ljava/lang/String;
      // 2ee: sipush -3577
      // 2f1: sipush -20841
      // 2f4: invokestatic com/larpclient/loader/features/q8/bf.a (II)Ljava/lang/String;
      // 2f7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2fa: iload 14
      // 2fc: ifne 3fd
      // 2ff: ifeq 30c
      // 302: aload 8
      // 304: aload 12
      // 306: invokevirtual com/larpclient/loader/nr$m.scale ()F
      // 309: invokestatic com/larpclient/loader/features/q8/j6.g (Lcom/mojang/blaze3d/vertex/PoseStack;F)V
      // 30c: aload 16
      // 30e: getstatic com/larpclient/loader/pt.r Lcom/larpclient/loader/pt;
      // 311: if_acmpeq 32d
      // 314: aload 25
      // 316: invokevirtual com/larpclient/loader/features/q8/bh$x.name ()Ljava/lang/String;
      // 319: sipush -3582
      // 31c: sipush -4886
      // 31f: invokestatic com/larpclient/loader/features/q8/bf.a (II)Ljava/lang/String;
      // 322: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 325: iload 14
      // 327: ifne 32e
      // 32a: ifeq 331
      // 32d: bipush 1
      // 32e: goto 332
      // 331: iload 3
      // 332: istore 26
      // 334: aload 1
      // 335: iload 3
      // 336: iload 14
      // 338: ifne 33f
      // 33b: ifge 342
      // 33e: bipush 1
      // 33f: goto 343
      // 342: bipush 0
      // 343: aload 8
      // 345: aload 25
      // 347: invokevirtual com/larpclient/loader/features/q8/bh$x.vertices ()[F
      // 34a: iload 26
      // 34c: invokestatic com/larpclient/p5.V (Lnet/minecraft/world/InteractionHand;ZLcom/mojang/blaze3d/vertex/PoseStack;[FI)V
      // 34f: iload 14
      // 351: ifne 36c
      // 354: aload 23
      // 356: ifnull 371
      // 359: aload 25
      // 35b: aload 8
      // 35d: aload 9
      // 35f: iload 10
      // 361: iload 3
      // 362: aload 23
      // 364: invokestatic com/larpclient/loader/features/q8/bf.r (Lcom/larpclient/loader/features/q8/bh$x;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IILorg/joml/Vector2f;)V
      // 367: aload 8
      // 369: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 36c: iload 14
      // 36e: ifeq 2c9
      // 371: fload 19
      // 373: fconst_0
      // 374: fcmpl
      // 375: iload 14
      // 377: ifne 38e
      // 37a: ifeq 3aa
      // 37d: aload 25
      // 37f: invokevirtual com/larpclient/loader/features/q8/bh$x.name ()Ljava/lang/String;
      // 382: sipush -3581
      // 385: sipush -7883
      // 388: invokestatic com/larpclient/loader/features/q8/bf.a (II)Ljava/lang/String;
      // 38b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 38e: ifeq 3aa
      // 391: aload 8
      // 393: aload 25
      // 395: invokevirtual com/larpclient/loader/features/q8/bh$x.x ()F
      // 398: aload 25
      // 39a: invokevirtual com/larpclient/loader/features/q8/bh$x.y ()F
      // 39d: aload 25
      // 39f: invokevirtual com/larpclient/loader/features/q8/bh$x.z ()F
      // 3a2: fload 19
      // 3a4: invokestatic com/larpclient/loader/features/q8/j6.c (FFFF)Lorg/joml/Matrix4f;
      // 3a7: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Matrix4fc;)V
      // 3aa: aload 9
      // 3ac: aload 8
      // 3ae: aload 16
      // 3b0: invokestatic com/larpclient/loader/features/q8/b0.k (Lcom/larpclient/loader/pt;)Lnet/minecraft/resources/Identifier;
      // 3b3: aload 12
      // 3b5: invokevirtual com/larpclient/loader/nr$m.glint ()Z
      // 3b8: iload 14
      // 3ba: ifne 3c5
      // 3bd: ifeq 3d1
      // 3c0: aload 4
      // 3c2: invokevirtual net/minecraft/world/item/ItemStack.hasFoil ()Z
      // 3c5: iload 14
      // 3c7: ifne 3ce
      // 3ca: ifeq 3d1
      // 3cd: bipush 1
      // 3ce: goto 3d2
      // 3d1: bipush 0
      // 3d2: invokestatic com/larpclient/loader/features/q8/bf.y (Lnet/minecraft/resources/Identifier;Z)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 3d5: aload 25
      // 3d7: iload 10
      // 3d9: iload 26
      // 3db: invokedynamic render (Lcom/larpclient/loader/features/q8/bh$x;II)Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, com/larpclient/loader/features/q8/bf.x (Lcom/larpclient/loader/features/q8/bh$x;IILcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V ]
      // 3e0: invokeinterface net/minecraft/client/renderer/SubmitNodeCollector.submitCustomGeometry (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer;)V 4
      // 3e5: aload 8
      // 3e7: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 3ea: goto 3f7
      // 3ed: astore 33
      // 3ef: aload 8
      // 3f1: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 3f4: aload 33
      // 3f6: athrow
      // 3f7: iload 14
      // 3f9: ifeq 2c9
      // 3fc: bipush 1
      // 3fd: istore 24
      // 3ff: aload 8
      // 401: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 404: iload 24
      // 406: ireturn
      // 407: astore 34
      // 409: aload 8
      // 40b: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 40e: aload 34
      // 410: athrow
      // try (287 -> 305): 308 null
      // try (308 -> 309): 308 null
      // try (334 -> 387): 440 null
      // try (391 -> 437): 440 null
      // try (440 -> 441): 440 null
      // try (55 -> 449): 453 null
      // try (453 -> 454): 453 null
   }

   static void r(bh.x var0, PoseStack var1, SubmitNodeCollector var2, int var3, int var4, Vector2f var5) {
      var2.submitCustomGeometry(var1, RenderTypes.entityTranslucent(b0.k(pt.M)), (var4x, var5x) -> p(var0, var4x, v(var4x), var5x, var3, var4, var5));
   }

   static void p(bh.x var0, Pose var1, Vector3fc var2, VertexConsumer var3, int var4, int var5, Vector2f var6) {
      float var29 = 0;
      int var10000 = __$h.e;
      long var8 = q2.W();
      int var7 = var10000;
      float[] var10 = var0.vertices();
      float var11 = var6.length();
      float var27 = var11;
      if (var7 == 0) {
         var27 = var11 > 1.0E-5F ? 1.0F / var11 : 0.0F;
      }

      float var12 = var27;
      float var13 = Math.min(var11, 1.25F) / 0.455F;
      float var14 = var6.x * var12;
      float var15 = var6.y * var12;
      Vector3f var16 = new Vector3f();
      Vector3f var17 = new Vector3f();
      Vector3f var18 = new Vector3f();
      byte var19 = 0;

      while (true) {
         if (var19 < var10.length) {
            if (var7 != 0) {
               break;
            }

            int var20 = 0;

            label46: {
               while (var20 < 4) {
                  if (var7 != 0) {
                     break label46;
                  }

                  int var21;
                  label42: {
                     var21 = var19 + bh.vertexIndex(var5, var20) * 8;
                     Vector3f var28 = var16;
                     if (var7 == 0) {
                        var16.set(var10[var21], var10[var21 + 1], var10[var21 + 2]);
                        var17.set(var10[var21 + 5], var10[var21 + 6], var10[var21 + 7]);
                        mo.I(var13, var14, var15, var16, var17);
                        var16.x *= var5;
                        var17.x *= var5;
                        if (var2 == null) {
                           var29 = 1.0F;
                           break label42;
                        }

                        var28 = var17;
                     }

                     var29 = var28.dot(var18.set(var2).sub(var16).normalize());
                  }

                  float var22 = var29;
                  float var23 = 1.0F - Math.abs(Math.clamp(var22, -1.0F, 1.0F));
                  var23 *= var23;
                  float var24 = 0.27F + 0.3F * Math.clamp(var22 * 3.0F, 0.0F, 1.0F) + 0.4F * var23;
                  int var25 = o(var24, 0.98F + 0.02F * var23, 0.41F + 0.44F * var23, 0.63F + 0.33F * var23);
                  var1.pose().transformPosition(var16);
                  var1.normal().transform(var17).normalize();
                  var3.addVertex(
                     var16.x, var16.y, var16.z, var25, var10[var21 + 3], var10[var21 + 4], OverlayTexture.NO_OVERLAY, var4, var17.x, var17.y, var17.z
                  );
                  var20++;
                  if (var7 != 0) {
                     break;
                  }
               }

               var19 += 32;
            }

            if (var7 == 0) {
               continue;
            }
         }

         M(var8, var10.length / 8);
         break;
      }
   }

   private static void P(PoseStack var0, InteractionHand var1, int var2, Vector3f var3) {
      int var10000 = __$h.e;
      o9 var5 = o9.d();
      int var4 = var10000;
      o9 var6 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return;
         }

         var6 = var5;
      }

      if (var4 == 0) {
         if (!var6.isRuntimeActive()) {
            return;
         }

         var6 = var5;
      }

      int var10003 = var2;
      if (var4 == 0) {
         var10003 = var2 < 0 ? 1 : 0;
      }

      var6.y(var0, var1, (var10003 != 0));
      var0.translate(var3.x, var3.y, var3.z);
      var10003 = var2;
      if (var4 == 0) {
         var10003 = var2 < 0 ? 1 : 0;
      }

      var5.D(var0, var1, (var10003 != 0));
      var0.translate(-var3.x, -var3.y, -var3.z);
   }

   private static void K(
      AbstractClientPlayer var0, InteractionHand var1, HumanoidArm var2, int var3, pt var4, PoseStack var5, SubmitNodeCollector var6, int var7
   ) {
      AvatarRenderer var9 = (AvatarRenderer)Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(var0);
      int var10000 = __$h.e;
      var5.pushPose();
      int var8 = var10000;

      try {
         label69: {
            Identifier var11;
            label68: {
               boolean var10 = var0.getSkin().model() == PlayerModelType.SLIM;
               jj.w(var5, var4, var3, var10);
               var11 = var0.getSkin().body().texturePath();
               if (var8 == 0) {
                  if (var2 != HumanoidArm.RIGHT) {
                     break label68;
                  }

                  var9.renderRightHand(var5, var6, var7, var11, var0.isModelPartShown(PlayerModelPart.RIGHT_SLEEVE));
               }

               if (var8 == 0) {
                  break label69;
               }
            }

            var9.renderLeftHand(var5, var6, var7, var11, var0.isModelPartShown(PlayerModelPart.LEFT_SLEEVE));
         }

         PlayerModel var12 = (PlayerModel)var9.getModel();
         int var10001 = var3;
         if (var8 == 0) {
            var10001 = var3 < 0 ? 1 : 0;
         }

         p5.A(var1, (var10001 != 0), var5, var2 == HumanoidArm.RIGHT ? var12.rightArm : var12.leftArm);
         xo.O(var2, var5, var6, true);
      } finally {
         var5.popPose();
      }
   }

   private static void V(bh.x var0, Pose var1, VertexConsumer var2, int var3, int var4, boolean var5) {
      int var17 = 0;
      int var10000 = __$h.e;
      long var7 = q2.W();
      int var6 = var10000;
      float[] var9 = var0.vertices();
      Vector3f var10 = var5 != false ? null : v(var1);
      Vector3f var11 = new Vector3f();
      Vector3f var12 = new Vector3f();
      byte var13 = 0;
      byte var14 = 0;

      while (true) {
         if (var14 < var9.length) {
            if (var6 != 0) {
               break;
            }

            label64: {
               label74: {
                  label62: {
                     if (var10 != null) {
                        var17 = (R(var9, var14, var4, var10) ? 1 : 0);
                        if (var6 != 0) {
                           break label62;
                        }

                        if (var17 == 0) {
                           break label74;
                        }
                     }

                     var17 = 0;
                  }

                  int var15 = var17;

                  while (var15 < 4) {
                     if (var6 != 0) {
                        break label64;
                     }

                     int var16;
                     float var18;
                     label50: {
                        var16 = var14 + bh.vertexIndex(var4, var15) * 8;
                        int var10008 = (var5 ? 1 : 0);
                        if (var6 == 0) {
                           if (var5 == false) {
                              var18 = var9[var16 + 3];
                              break label50;
                           }

                           var10008 = var4;
                        }

                        var18 = var10008 * var9[var16];
                     }

                     U(var2, var1, var11, var12, var9, var16, var4, -1, var18, var5 != false ? var9[var16 + 1] : var9[var16 + 4], var3);
                     var15++;
                     if (var6 != 0) {
                        break;
                     }
                  }

                  var13 += 4;
               }

               var14 += 32;
            }

            if (var6 == 0) {
               continue;
            }
         }

         M(var7, var13);
         break;
      }
   }

   static void N(bh.x var0, Pose var1, Vector3fc var2, VertexConsumer var3, int var4, int var5, int var6, float[] var7, double var8) {
      long var11 = q2.W();
      int var10000 = __$h.e;
      float[] var13 = var0.vertices();
      float[] var14 = var0.finishUv();
      int var10 = var10000;
      float[] var15 = var0.finishWave();
      int[] var16 = var0.finishColor();
      float var17 = k[var6];
      float var18 = (float)(var8 * V[var6] % 1.0) + (var6 == 1 ? 0.37F : 0.0F);
      float var19 = (float)(var8 * D[var6] % 1.0);
      float var20 = (float)(var8 % 3600.0);
      float var21 = var6 == 1 ? var20 * 1.3F : var20 * 3.1F;
      float var22 = (float)Math.cos(var21);
      float var23 = (float)Math.sin(var21);
      Vector3f var24 = new Vector3f();
      Vector3f var25 = new Vector3f();
      byte var26 = 0;
      byte var27 = 0;

      label80:
      while (true) {
         int var35 = var27;

         label77:
         while (var35 < var13.length) {
            if (var10 != 0) {
               return;
            }

            label86: {
               label73: {
                  if (var2 != null) {
                     var35 = (R(var13, var27, var5, var2) ? 1 : 0);
                     if (var10 != 0) {
                        break label73;
                     }

                     if (var35 == 0) {
                        break label86;
                     }
                  }

                  var26 += 4;
                  var35 = (byte)0;
               }

               int var28 = var35;

               while (var28 < 4) {
                  var35 = var27;
                  if (var10 != 0) {
                     continue label77;
                  }

                  int var29;
                  float var30;
                  float var31;
                  int var32;
                  label88: {
                     var29 = var27 + bh.vertexIndex(var5, var28) * 8;
                     var30 = var14[var29 / 4];
                     var31 = var14[var29 / 4 + 1];
                     var35 = var6;
                     if (var10 == 0) {
                        if (var6 == 0) {
                           float var33 = 1.25F * (var16[var29 / 8] & 0xFF) / 255.0F;
                           var32 = o(1.0F, var7[0] * var33, var7[1] * var33, var7[2] * var33);
                           if (var10 == 0) {
                              break label88;
                           }
                        }

                        var35 = var6;
                     }

                     if (var10 == 0) {
                        if (var35 == 1) {
                           float var34 = 0.5F + 0.5F * (var15[var29 / 2] * var22 - var15[var29 / 2 + 1] * var23);
                           var32 = o(0.85F, var7[3] + (var7[6] - var7[3]) * var34, var7[4] + (var7[7] - var7[4]) * var34, var7[5] + (var7[8] - var7[5]) * var34);
                           if (var10 == 0) {
                              break label88;
                           }
                        }

                        var35 = o(0.75F + 0.25F * (var15[var29 / 2 + 2] * var22 - var15[var29 / 2 + 3] * var23), 1.0F, 1.0F, 1.0F);
                     }

                     var32 = var35;
                  }

                  U(var3, var1, var24, var25, var13, var29, var5, var32, var30 * var17 + var18, var31 * var17 + var19, var4);
                  var28++;
                  if (var10 != 0) {
                     break;
                  }
               }
            }

            var27 += 32;
            if (var10 == 0) {
               continue label80;
            }
            break;
         }

         M(var11, var26);
         return;
      }
   }

   private static Vector3f v(Pose var0) {
      return v(new Matrix4f(RenderSystem.getModelViewStack()).mul(var0.pose()));
   }

   static Vector3f v(Matrix4fc var0) {
      int var10000 = __$h.e;
      Vector3f var2 = new Matrix4f(var0).invert().transformPosition(new Vector3f());
      int var1 = var10000;
      Vector3f var3 = var2;
      if (var1 == 0) {
         var3 = var2.isFinite() ? var2 : null;
      }

      return var3;
   }

   static boolean R(float[] var0, int var1, int var2, Vector3fc var3) {
      int var5 = var1 + bh.vertexIndex(var2, 0) * 8;
      int var10000 = __$h.e;
      int var6 = var1 + bh.vertexIndex(var2, 1) * 8;
      int var7 = var1 + bh.vertexIndex(var2, 2) * 8;
      int var4 = var10000;
      int var8 = var1 + bh.vertexIndex(var2, 3) * 8;
      boolean var9 = a(var0, var5, var6, var7, var2, var3);
      if (var4 == 0) {
         if (!var9) {
            var9 = a(var0, var7, var8, var5, var2, var3);
            if (var4 != 0) {
               return var9;
            }

            if (!var9) {
               return false;
            }
         }

         var9 = true;
      }

      return var9;
   }

   private static boolean a(float[] var0, int var1, int var2, int var3, int var4, Vector3fc var5) {
      float var7 = var4 * var0[var1];
      float var8 = var0[var1 + 1];
      float var9 = var0[var1 + 2];
      int var6 = __$h.e;
      float var10 = var4 * var0[var2] - var7;
      float var11 = var0[var2 + 1] - var8;
      float var12 = var0[var2 + 2] - var9;
      float var13 = var4 * var0[var3] - var7;
      float var14 = var0[var3 + 1] - var8;
      float var15 = var0[var3 + 2] - var9;
      float var16 = var11 * var15 - var12 * var14;
      float var17 = var12 * var13 - var10 * var15;
      float var18 = var10 * var14 - var11 * var13;
      float var19 = var16 * var16 + var17 * var17 + var18 * var18;
      float var10000 = var19;
      if (var6 == 0) {
         if (var19 == 0.0F) {
            return false;
         }

         var10000 = var5.x() - var7;
      }

      float var20 = var10000;
      float var21 = var5.y() - var8;
      float var22 = var5.z() - var9;
      float var23 = var16 * var20 + var17 * var21 + var18 * var22;
      float var25;
      int var24 = (var25 = var23 - 0.0F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
      if (var6 == 0) {
         if (var24 < 0) {
            float var26;
            int var27 = (var26 = var23 * var23 - 1.0E-6F * var19 * (var20 * var20 + var21 * var21 + var22 * var22)) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
            if (var6 != 0) {
               return (var27 != 0);
            }

            if (var27 >= 0) {
               return false;
            }
         }

         var24 = 1;
      }

      return (var24 != 0);
   }

   private static void U(
      VertexConsumer var0, Pose var1, Vector3f var2, Vector3f var3, float[] var4, int var5, int var6, int var7, float var8, float var9, int var10
   ) {
      var1.pose().transformPosition(var6 * var4[var5], var4[var5 + 1], var4[var5 + 2], var2);
      var1.normal().transform(var6 * var4[var5 + 5], var4[var5 + 6], var4[var5 + 7], var3).normalize();
      var0.addVertex(var2.x, var2.y, var2.z, var7, var8, var9, OverlayTexture.NO_OVERLAY, var10, var3.x, var3.y, var3.z);
   }

   private static void M(long var0, int var2) {
      if (var0 != 0L) {
         q2.U(a(-3580, -31152), var2);
         q2.U(a(-3583, -3067), (System.nanoTime() - var0) / 1000L);
      }
   }

   private static int o(float var0, float var1, float var2, float var3) {
      return Math.round(Math.clamp(var0, 0.0F, 1.0F) * 255.0F) << 24
         | Math.round(Math.clamp(var1, 0.0F, 1.0F) * 255.0F) << 16
         | Math.round(Math.clamp(var2, 0.0F, 1.0F) * 255.0F) << 8
         | Math.round(Math.clamp(var3, 0.0F, 1.0F) * 255.0F);
   }

   private bf() {
   }

   private static RenderType y(Identifier var0, boolean var1) {
      return var1 ? RenderTypes.entitySolidGlint(var0) : RenderTypes.entitySolid(var0);
   }

   private static RenderType G() {
      throw new IllegalStateException(a(-3579, 10212));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
