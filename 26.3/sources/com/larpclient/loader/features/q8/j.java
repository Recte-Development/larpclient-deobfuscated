package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.rr;
import com.mojang.blaze3d.vertex.PoseStack;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

public final class j {
   private static  Identifier a;
   private static  Identifier U;
   private static float[] P;
   private static long J;
   private static long t;
   private static  String[] b;
   private static  String[] c;

   private j() {
   }

   private static Identifier F(String var0) {
      return Identifier.fromNamespaceAndPath("larp-client", var0);
   }

   public static boolean l(PlayerModel param0, AvatarRenderState param1, PoseStack param2, SubmitNodeCollector param3, int param4) {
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
      // 003: aload 1
      // 004: checkcast com/larpclient/hp
      // 007: astore 6
      // 009: istore 5
      // 00b: aload 6
      // 00d: invokeinterface com/larpclient/hp.larp$emoteWeight ()F 1
      // 012: fstore 7
      // 014: fload 7
      // 016: fconst_0
      // 017: fcmpg
      // 018: iload 5
      // 01a: ifne 03c
      // 01d: ifle 03b
      // 020: sipush -31770
      // 023: sipush -15816
      // 026: invokestatic com/larpclient/loader/features/q8/j.a (II)Ljava/lang/String;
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
      // 05c: invokestatic com/larpclient/loader/features/q8/j.L ()Z
      // 05f: iload 5
      // 061: ifne 068
      // 064: ifne 069
      // 067: bipush 0
      // 068: ireturn
      // 069: aload 6
      // 06b: invokeinterface com/larpclient/hp.larp$emoteSample ()[F 1
      // 070: astore 9
      // 072: iload 5
      // 074: getstatic com/larpclient/k9$l.D Lcom/larpclient/k9$l;
      // 077: invokevirtual com/larpclient/k9$l.ordinal ()I
      // 07a: bipush 10
      // 07c: imul
      // 07d: istore 10
      // 07f: aload 9
      // 081: iload 10
      // 083: bipush 7
      // 085: iadd
      // 086: faload
      // 087: dconst_1
      // 088: invokestatic com/larpclient/loader/features/q8/j.Z (FD)D
      // 08b: fload 7
      // 08d: f2d
      // 08e: dmul
      // 08f: dstore 11
      // 091: ifne 0f1
      // 094: dload 11
      // 096: ldc2_w 0.001
      // 099: dcmpg
      // 09a: ifge 09f
      // 09d: bipush 1
      // 09e: ireturn
      // 09f: aload 2
      // 0a0: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 0a3: aload 0
      // 0a4: invokevirtual net/minecraft/client/model/player/PlayerModel.root ()Lnet/minecraft/client/model/geom/ModelPart;
      // 0a7: aload 2
      // 0a8: invokevirtual net/minecraft/client/model/geom/ModelPart.translateAndRotate (Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 0ab: aload 2
      // 0ac: aload 9
      // 0ae: iload 10
      // 0b0: faload
      // 0b1: dconst_0
      // 0b2: invokestatic com/larpclient/loader/features/q8/j.Z (FD)D
      // 0b5: aload 9
      // 0b7: iload 10
      // 0b9: bipush 1
      // 0ba: iadd
      // 0bb: faload
      // 0bc: dconst_0
      // 0bd: invokestatic com/larpclient/loader/features/q8/j.Z (FD)D
      // 0c0: aload 9
      // 0c2: iload 10
      // 0c4: bipush 2
      // 0c5: iadd
      // 0c6: faload
      // 0c7: dconst_0
      // 0c8: invokestatic com/larpclient/loader/features/q8/j.Z (FD)D
      // 0cb: aload 9
      // 0cd: iload 10
      // 0cf: bipush 3
      // 0d0: iadd
      // 0d1: faload
      // 0d2: dconst_0
      // 0d3: invokestatic com/larpclient/loader/features/q8/j.Z (FD)D
      // 0d6: aload 9
      // 0d8: iload 10
      // 0da: bipush 4
      // 0db: iadd
      // 0dc: faload
      // 0dd: dconst_0
      // 0de: invokestatic com/larpclient/loader/features/q8/j.Z (FD)D
      // 0e1: aload 9
      // 0e3: iload 10
      // 0e5: bipush 5
      // 0e6: iadd
      // 0e7: faload
      // 0e8: dconst_0
      // 0e9: invokestatic com/larpclient/loader/features/q8/j.Z (FD)D
      // 0ec: dload 11
      // 0ee: invokestatic com/larpclient/r3.Q (Lcom/mojang/blaze3d/vertex/PoseStack;DDDDDDD)V
      // 0f1: getstatic com/larpclient/loader/features/q8/j.P [F
      // 0f4: astore 13
      // 0f6: sipush -31769
      // 0f9: aload 3
      // 0fa: aload 2
      // 0fb: getstatic com/larpclient/loader/features/q8/j.U Lnet/minecraft/resources/Identifier;
      // 0fe: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.entitySolid (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 101: aload 13
      // 103: iload 4
      // 105: invokedynamic render ([FI)Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, com/larpclient/loader/features/q8/j.m ([FILcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V ]
      // 10a: invokeinterface net/minecraft/client/renderer/SubmitNodeCollector.submitCustomGeometry (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer;)V 4
      // 10f: sipush -29644
      // 112: invokestatic com/larpclient/loader/features/q8/j.a (II)Ljava/lang/String;
      // 115: aload 13
      // 117: arraylength
      // 118: bipush 8
      // 11a: idiv
      // 11b: bipush 4
      // 11c: idiv
      // 11d: i2l
      // 11e: invokestatic com/larpclient/q2.i (Ljava/lang/String;J)V
      // 121: aload 2
      // 122: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 125: goto 131
      // 128: astore 14
      // 12a: aload 2
      // 12b: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 12e: aload 14
      // 130: athrow
      // 131: bipush 1
      // 132: ireturn
      // try (74 -> 142): 145 null
      // try (145 -> 146): 145 null
   }

   private static double Z(float var0, double var1) {
      int var3 = __$h.e;
      float var10000 = var0;
      if (var3 == 0) {
         if (Float.isNaN(var0)) {
            return var1;
         }

         var10000 = var0;
      }

      return var10000;
   }

   private static boolean L() {
      int var0 = __$h.e;
      long var9;
      int var10000 = (var9 = t - com.larpclient.bk.U) == 0L ? 0 : (var9 < 0L ? -1 : 1);
      if (var0 == 0) {
         if (var10000 != 0) {
            if (P != null) {
               long var10;
               var10000 = (var10 = J - com.larpclient.bk.U) == 0L ? 0 : (var10 < 0L ? -1 : 1);
               if (var0 != 0) {
                  return (var10000 != 0);
               }

               if ((var10000 == 0)) {
                  return true;
               }
            }

            try {
               InputStream var1 = Minecraft.getInstance().getResourceManager().getResourceOrThrow(a).open();

               boolean var2;
               try {
                  Minecraft.getInstance().getResourceManager().getResourceOrThrow(U);
                  P = com.larpclient.m6.X(rr.b(var1));
                  J = com.larpclient.bk.U;
                  gw.C(a(-31767, -26870), "Pickaxe ready: {} quads, resource generation {}", new Object[]{P.length / 8 / 4, J});
                  var2 = true;
               } catch (Throwable var5) {
                  if (var0 == 0 && var1 != null) {
                     try {
                        var1.close();
                     } catch (Throwable var4) {
                        var5.addSuppressed(var4);
                     }
                  }

                  throw var5;
               }

               InputStream var8 = var1;
               if (var0 == 0) {
                  if (var1 == null) {
                     return var2;
                  }

                  var8 = var1;
               }

               var8.close();
               return var2;
            } catch (IOException | RuntimeException var6) {
               t = com.larpclient.bk.U;
               P = null;
               gw.F(a(-31774, 11290), "Pickaxe model unavailable; Crypto Mining shows held items until resource reload", var6);
               return false;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
