package com.larpclient;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3f;
import org.joml.Vector3f;

public final class h3 {
   private static  Identifier t;
   private static  Identifier M;
   private static final int S = 15728880;
   private static float[] K;
   private static long k;
   private static long f;
   private static  String[] a;
   private static  String[] b;

   private h3() {
   }

   private static Identifier g(String var0) {
      return Identifier.fromNamespaceAndPath(a(31994, -31873), var0);
   }

   public static boolean H(PlayerModel param0, AvatarRenderState param1, PoseStack param2, SubmitNodeCollector param3, int param4) {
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
      // 000: aload 1
      // 001: checkcast com/larpclient/hp
      // 004: astore 6
      // 006: getstatic com/larpclient/k9.p Z
      // 009: aload 6
      // 00b: invokeinterface com/larpclient/hp.larp$emoteWeight ()F 1
      // 010: fstore 7
      // 012: istore 5
      // 014: fload 7
      // 016: fconst_0
      // 017: fcmpg
      // 018: iload 5
      // 01a: ifne 03c
      // 01d: ifle 03b
      // 020: sipush 31996
      // 023: sipush -15872
      // 026: invokestatic com/larpclient/h3.a (II)Ljava/lang/String;
      // 029: aload 6
      // 02b: invokeinterface com/larpclient/hp.larp$emoteProp ()Ljava/lang/String; 1
      // 030: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 033: iload 5
      // 035: ifne 03c
      // 038: ifne 03d
      // 03b: bipush 0
      // 03c: ireturn
      // 03d: invokestatic com/larpclient/module/xm.N ()Lcom/larpclient/module/xm;
      // 040: astore 8
      // 042: aload 8
      // 044: iload 5
      // 046: ifne 04e
      // 049: ifnull 05c
      // 04c: aload 8
      // 04e: aload 1
      // 04f: invokevirtual com/larpclient/module/xm.I (Lnet/minecraft/client/renderer/entity/state/EntityRenderState;)Z
      // 052: iload 5
      // 054: ifne 05f
      // 057: ifeq 05c
      // 05a: bipush 0
      // 05b: ireturn
      // 05c: invokestatic com/larpclient/h3.a ()Z
      // 05f: iload 5
      // 061: ifne 068
      // 064: ifne 069
      // 067: bipush 0
      // 068: ireturn
      // 069: aload 6
      // 06b: invokeinterface com/larpclient/hp.larp$emoteSample ()[F 1
      // 070: astore 9
      // 072: getstatic com/larpclient/k9$l.z Lcom/larpclient/k9$l;
      // 075: invokevirtual com/larpclient/k9$l.ordinal ()I
      // 078: bipush 10
      // 07a: imul
      // 07b: istore 10
      // 07d: aload 9
      // 07f: iload 10
      // 081: bipush 7
      // 083: iadd
      // 084: faload
      // 085: dconst_1
      // 086: invokestatic com/larpclient/h3.a (FD)D
      // 089: fload 7
      // 08b: f2d
      // 08c: dmul
      // 08d: dstore 11
      // 08f: dload 11
      // 091: iload 5
      // 093: ifne 0ab
      // 096: ldc2_w 0.001
      // 099: dcmpg
      // 09a: ifge 09f
      // 09d: bipush 1
      // 09e: ireturn
      // 09f: aload 9
      // 0a1: iload 10
      // 0a3: bipush 9
      // 0a5: iadd
      // 0a6: faload
      // 0a7: dconst_0
      // 0a8: invokestatic com/larpclient/h3.a (FD)D
      // 0ab: ldc2_w 0.5
      // 0ae: dcmpl
      // 0af: iload 5
      // 0b1: ifne 0b8
      // 0b4: iflt 0bb
      // 0b7: bipush 1
      // 0b8: goto 0bc
      // 0bb: bipush 0
      // 0bc: istore 13
      // 0be: iload 5
      // 0c0: ifne 0e2
      // 0c3: aload 2
      // 0c4: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 0c7: iload 13
      // 0c9: ifeq 0da
      // 0cc: aload 0
      // 0cd: aload 1
      // 0ce: getstatic net/minecraft/world/entity/HumanoidArm.RIGHT Lnet/minecraft/world/entity/HumanoidArm;
      // 0d1: aload 2
      // 0d2: invokevirtual net/minecraft/client/model/player/PlayerModel.translateToHand (Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/world/entity/HumanoidArm;Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 0d5: iload 5
      // 0d7: ifeq 0ea
      // 0da: aload 0
      // 0db: invokevirtual net/minecraft/client/model/player/PlayerModel.root ()Lnet/minecraft/client/model/geom/ModelPart;
      // 0de: aload 2
      // 0df: invokevirtual net/minecraft/client/model/geom/ModelPart.translateAndRotate (Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 0e2: aload 0
      // 0e3: getfield net/minecraft/client/model/player/PlayerModel.body Lnet/minecraft/client/model/geom/ModelPart;
      // 0e6: aload 2
      // 0e7: invokevirtual net/minecraft/client/model/geom/ModelPart.translateAndRotate (Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 0ea: aload 2
      // 0eb: iload 13
      // 0ed: aload 9
      // 0ef: iload 10
      // 0f1: bipush 3
      // 0f2: iadd
      // 0f3: faload
      // 0f4: dconst_0
      // 0f5: invokestatic com/larpclient/h3.a (FD)D
      // 0f8: aload 9
      // 0fa: iload 10
      // 0fc: bipush 4
      // 0fd: iadd
      // 0fe: faload
      // 0ff: dconst_0
      // 100: invokestatic com/larpclient/h3.a (FD)D
      // 103: aload 9
      // 105: iload 10
      // 107: bipush 5
      // 108: iadd
      // 109: faload
      // 10a: dconst_0
      // 10b: invokestatic com/larpclient/h3.a (FD)D
      // 10e: dload 11
      // 110: invokestatic com/larpclient/m6.t (Lcom/mojang/blaze3d/vertex/PoseStack;ZDDDD)V
      // 113: iload 5
      // 115: getstatic com/larpclient/h3.K [F
      // 118: astore 14
      // 11a: ifne 167
      // 11d: aload 3
      // 11e: aload 2
      // 11f: getstatic com/larpclient/h3.M Lnet/minecraft/resources/Identifier;
      // 122: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.entitySolid (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 125: aload 14
      // 127: iload 4
      // 129: invokedynamic render ([FI)Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, com/larpclient/h3.R ([FILcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V ]
      // 12e: invokeinterface net/minecraft/client/renderer/SubmitNodeCollector.submitCustomGeometry (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer;)V 4
      // 133: sipush 31986
      // 136: sipush -12348
      // 139: invokestatic com/larpclient/h3.a (II)Ljava/lang/String;
      // 13c: aload 14
      // 13e: arraylength
      // 13f: bipush 8
      // 141: idiv
      // 142: bipush 4
      // 143: idiv
      // 144: i2l
      // 145: invokestatic com/larpclient/q2.i (Ljava/lang/String;J)V
      // 148: iload 13
      // 14a: ifeq 163
      // 14d: fload 7
      // 14f: ldc 0.999
      // 151: fcmpl
      // 152: iflt 163
      // 155: aload 2
      // 156: aload 3
      // 157: iload 4
      // 159: aload 6
      // 15b: invokeinterface com/larpclient/hp.larp$emoteCycle ()F 1
      // 160: invokestatic com/larpclient/h3.U (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IF)V
      // 163: aload 2
      // 164: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 167: goto 173
      // 16a: astore 15
      // 16c: aload 2
      // 16d: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 170: aload 15
      // 172: athrow
      // 173: bipush 1
      // 174: ireturn
      // try (92 -> 169): 172 null
      // try (172 -> 173): 172 null
   }

   private static void U(PoseStack var0, SubmitNodeCollector var1, int var2, float var3) {
      boolean var10000 = k9.p;
      float[] var5 = m6.f(var3);
      boolean var4 = var10000;
      if (var5.length > 0) {
         var1.order(1).submitCustomGeometry(var0, RenderTypes.eyes(M), (var1x, var2x) -> E(var5, var1x, var2x, 15728880));
      }

      Vector3f var6 = new Matrix3f(var0.last().normal()).invert().transform(new Vector3f(0.0F, -1.0F, 0.0F));
      float var8 = var6.lengthSquared();
      if (!var4) {
         if (!(var8 > 1.0E-8F)) {
            return;
         }

         var8 = var3;
      }

      float[] var7 = m6.o(var8, var6.normalize());
      if (var7.length > 0) {
         var1.submitCustomGeometry(var0, RenderTypes.entitySolid(M), (var2x, var3x) -> E(var7, var2x, var3x, var2));
      }
   }

   private static double a(float var0, double var1) {
      boolean var3 = k9.p;
      float var10000 = var0;
      if (!var3) {
         if (Float.isNaN(var0)) {
            return var1;
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static void E(float[] var0, Pose var1, VertexConsumer var2, int var3) {
      byte var5 = 0;
      boolean var4 = k9.p;

      while (var5 < var0.length) {
         var2.addVertex(var1, var0[var5], var0[var5 + 1], var0[var5 + 2])
            .setColor(-1)
            .setUv(var0[var5 + 3], var0[var5 + 4])
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(var3)
            .setNormal(var1, var0[var5 + 5], var0[var5 + 6], var0[var5 + 7]);
         var5 += 8;
         if (var4) {
            break;
         }
      }
   }

   private static boolean a() {
      boolean var0 = k9.p;
      long var9;
      int var10000 = (var9 = f - bk.U) == 0L ? 0 : (var9 < 0L ? -1 : 1);
      if (!var0) {
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            if (K != null) {
               long var10;
               var10000 = (var10 = k - bk.U) == 0L ? 0 : (var10 < 0L ? -1 : 1);
               if (var0) {
                  return com.larpclient.DecompiledValues.bool(var10000);
               }

               if ((var10000 == 0)) {
                  return true;
               }
            }

            try {
               InputStream var1 = Minecraft.getInstance().getResourceManager().getResourceOrThrow(t).open();

               boolean var2;
               try {
                  Minecraft.getInstance().getResourceManager().getResourceOrThrow(M);
                  K = m6.X(rr.b(var1));
                  k = bk.U;
                  gw.C(a(31997, -27706), a(31999, -24794), K.length / 8 / 4, k);
                  var2 = true;
               } catch (Throwable var5) {
                  if (!var0 && var1 != null) {
                     try {
                        var1.close();
                     } catch (Throwable var4) {
                        var5.addSuppressed(var4);
                     }
                  }

                  throw var5;
               }

               InputStream var8 = var1;
               if (!var0) {
                  if (var1 == null) {
                     return var2;
                  }

                  var8 = var1;
               }

               var8.close();
               return var2;
            } catch (IOException | RuntimeException var6) {
               f = bk.U;
               K = null;
               gw.F(a(31993, -797), a(31992, 30126), var6);
               return false;
            }
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
