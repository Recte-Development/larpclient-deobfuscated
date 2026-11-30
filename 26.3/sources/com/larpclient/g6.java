package com.larpclient;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.LinkedHashMap;
import java.util.function.UnaryOperator;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class g6 implements AutoCloseable {
   private final StagedVertexBuffer H = new StagedVertexBuffer(() -> "Larp effects", 524288);
   private final LinkedHashMap<RenderType, Draw> Q = new LinkedHashMap<>();
   private RenderType u;
   private VertexConsumer h;
   private static  String[] a;
   private static  String[] b;

   public VertexConsumer M(RenderType var1) {
      int var2 = gw.v;
      if (var1 == this.u) {
         if (var2 != 0) {
            return this.h = this.H
               .getVertexBuilder(
                  this.Q
                     .computeIfAbsent(
                        var1,
                        var1x -> this.H
                           .appendDraw(
                              var1x.format(), var1x.primitiveTopology(), var1x.sortOnUpload() ? RenderSystem.getProjectionType().vertexSorting() : null
                           )
                     )
               );
         }

         if (this.h != null) {
            return this.h;
         }
      }

      this.u = var1;
      return this.h = this.H
         .getVertexBuilder(
            this.Q
               .computeIfAbsent(
                  var1,
                  var1x -> this.H
                     .appendDraw(var1x.format(), var1x.primitiveTopology(), var1x.sortOnUpload() ? RenderSystem.getProjectionType().vertexSorting() : null)
               )
         );
   }

   public void e() {
      this.u(UnaryOperator.identity());
   }

   public void u(UnaryOperator<PreparedRenderType> param1) {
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
      // 000: getstatic com/larpclient/gw.v I
      // 003: istore 2
      // 004: aload 0
      // 005: iload 2
      // 006: ifne 025
      // 009: getfield com/larpclient/g6.Q Ljava/util/LinkedHashMap;
      // 00c: invokevirtual java/util/LinkedHashMap.isEmpty ()Z
      // 00f: ifeq 013
      // 012: return
      // 013: aload 0
      // 014: aconst_null
      // 015: putfield com/larpclient/g6.u Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 018: aload 0
      // 019: aconst_null
      // 01a: putfield com/larpclient/g6.h Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 01d: aload 0
      // 01e: getfield com/larpclient/g6.H Lnet/minecraft/client/renderer/StagedVertexBuffer;
      // 021: invokevirtual net/minecraft/client/renderer/StagedVertexBuffer.upload ()V
      // 024: aload 0
      // 025: getfield com/larpclient/g6.Q Ljava/util/LinkedHashMap;
      // 028: invokevirtual java/util/LinkedHashMap.entrySet ()Ljava/util/Set;
      // 02b: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 030: astore 3
      // 031: aload 3
      // 032: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 037: ifeq 0e3
      // 03a: aload 3
      // 03b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 040: iload 2
      // 041: ifne 0ff
      // 044: checkcast java/util/Map$Entry
      // 047: astore 4
      // 049: aload 4
      // 04b: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 050: checkcast net/minecraft/client/renderer/rendertype/RenderType
      // 053: invokestatic com/larpclient/g6.J (Lnet/minecraft/client/renderer/rendertype/RenderType;)Z
      // 056: ifeq 05c
      // 059: goto 031
      // 05c: aload 0
      // 05d: getfield com/larpclient/g6.H Lnet/minecraft/client/renderer/StagedVertexBuffer;
      // 060: aload 4
      // 062: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 067: checkcast net/minecraft/client/renderer/StagedVertexBuffer$Draw
      // 06a: invokevirtual net/minecraft/client/renderer/StagedVertexBuffer.getExecuteInfo (Lnet/minecraft/client/renderer/StagedVertexBuffer$Draw;)Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;
      // 06d: astore 5
      // 06f: aload 5
      // 071: iload 2
      // 072: ifne 08b
      // 075: ifnull 0df
      // 078: aload 1
      // 079: aload 4
      // 07b: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 080: checkcast net/minecraft/client/renderer/rendertype/RenderType
      // 083: invokevirtual net/minecraft/client/renderer/rendertype/RenderType.prepare ()Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;
      // 086: invokeinterface java/util/function/UnaryOperator.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 08b: checkcast net/minecraft/client/renderer/rendertype/PreparedRenderType
      // 08e: astore 6
      // 090: aload 6
      // 092: aload 5
      // 094: iload 2
      // 095: ifne 0b3
      // 098: invokestatic com/larpclient/module/w6.B (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;)Z
      // 09b: ifeq 0af
      // 09e: sipush 29324
      // 0a1: sipush -9068
      // 0a4: invokestatic com/larpclient/g6.a (II)Ljava/lang/String;
      // 0a7: lconst_1
      // 0a8: invokestatic com/larpclient/q2.U (Ljava/lang/String;J)V
      // 0ab: iload 2
      // 0ac: ifeq 031
      // 0af: aload 6
      // 0b1: aload 5
      // 0b3: iload 2
      // 0b4: ifne 0c5
      // 0b7: invokestatic com/larpclient/module/xn.L (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;)Z
      // 0ba: ifne 0d2
      // 0bd: aload 6
      // 0bf: iload 2
      // 0c0: ifne 0cd
      // 0c3: aload 5
      // 0c5: invokestatic com/larpclient/aq.f (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;)Z
      // 0c8: ifne 0d2
      // 0cb: aload 6
      // 0cd: aload 5
      // 0cf: invokestatic com/larpclient/k_.V (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;)V
      // 0d2: sipush 29327
      // 0d5: sipush -20039
      // 0d8: invokestatic com/larpclient/g6.a (II)Ljava/lang/String;
      // 0db: lconst_1
      // 0dc: invokestatic com/larpclient/q2.U (Ljava/lang/String;J)V
      // 0df: iload 2
      // 0e0: ifeq 031
      // 0e3: aload 0
      // 0e4: getfield com/larpclient/g6.Q Ljava/util/LinkedHashMap;
      // 0e7: invokevirtual java/util/LinkedHashMap.entrySet ()Ljava/util/Set;
      // 0ea: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0ef: astore 3
      // 0f0: aload 3
      // 0f1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0f6: ifeq 1a2
      // 0f9: aload 3
      // 0fa: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ff: checkcast java/util/Map$Entry
      // 102: astore 4
      // 104: iload 2
      // 105: ifne 1b0
      // 108: aload 4
      // 10a: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 10f: checkcast net/minecraft/client/renderer/rendertype/RenderType
      // 112: invokestatic com/larpclient/g6.J (Lnet/minecraft/client/renderer/rendertype/RenderType;)Z
      // 115: ifne 11b
      // 118: goto 0f0
      // 11b: aload 0
      // 11c: getfield com/larpclient/g6.H Lnet/minecraft/client/renderer/StagedVertexBuffer;
      // 11f: aload 4
      // 121: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 126: checkcast net/minecraft/client/renderer/StagedVertexBuffer$Draw
      // 129: invokevirtual net/minecraft/client/renderer/StagedVertexBuffer.getExecuteInfo (Lnet/minecraft/client/renderer/StagedVertexBuffer$Draw;)Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;
      // 12c: astore 5
      // 12e: aload 5
      // 130: iload 2
      // 131: ifne 14a
      // 134: ifnull 19e
      // 137: aload 1
      // 138: aload 4
      // 13a: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 13f: checkcast net/minecraft/client/renderer/rendertype/RenderType
      // 142: invokevirtual net/minecraft/client/renderer/rendertype/RenderType.prepare ()Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;
      // 145: invokeinterface java/util/function/UnaryOperator.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 14a: checkcast net/minecraft/client/renderer/rendertype/PreparedRenderType
      // 14d: astore 6
      // 14f: aload 6
      // 151: iload 2
      // 152: ifne 170
      // 155: aload 5
      // 157: invokestatic com/larpclient/module/w6.B (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;)Z
      // 15a: ifeq 16e
      // 15d: sipush 29327
      // 160: sipush -20039
      // 163: invokestatic com/larpclient/g6.a (II)Ljava/lang/String;
      // 166: lconst_1
      // 167: invokestatic com/larpclient/q2.U (Ljava/lang/String;J)V
      // 16a: iload 2
      // 16b: ifeq 0f0
      // 16e: aload 6
      // 170: iload 2
      // 171: ifne 17e
      // 174: aload 5
      // 176: invokestatic com/larpclient/module/xn.L (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;)Z
      // 179: ifne 191
      // 17c: aload 6
      // 17e: iload 2
      // 17f: ifne 18c
      // 182: aload 5
      // 184: invokestatic com/larpclient/aq.f (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;)Z
      // 187: ifne 191
      // 18a: aload 6
      // 18c: aload 5
      // 18e: invokestatic com/larpclient/k_.V (Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;)V
      // 191: sipush 29327
      // 194: sipush -20039
      // 197: invokestatic com/larpclient/g6.a (II)Ljava/lang/String;
      // 19a: lconst_1
      // 19b: invokestatic com/larpclient/q2.U (Ljava/lang/String;J)V
      // 19e: iload 2
      // 19f: ifeq 0f0
      // 1a2: aload 0
      // 1a3: getfield com/larpclient/g6.Q Ljava/util/LinkedHashMap;
      // 1a6: invokevirtual java/util/LinkedHashMap.clear ()V
      // 1a9: aload 0
      // 1aa: getfield com/larpclient/g6.H Lnet/minecraft/client/renderer/StagedVertexBuffer;
      // 1ad: invokevirtual net/minecraft/client/renderer/StagedVertexBuffer.endDraw ()V
      // 1b0: goto 1c6
      // 1b3: astore 7
      // 1b5: aload 0
      // 1b6: getfield com/larpclient/g6.Q Ljava/util/LinkedHashMap;
      // 1b9: invokevirtual java/util/LinkedHashMap.clear ()V
      // 1bc: aload 0
      // 1bd: getfield com/larpclient/g6.H Lnet/minecraft/client/renderer/StagedVertexBuffer;
      // 1c0: invokevirtual net/minecraft/client/renderer/StagedVertexBuffer.endDraw ()V
      // 1c3: aload 7
      // 1c5: athrow
      // 1c6: return
      // try (15 -> 166): 173 null
      // try (173 -> 174): 173 null
   }

   static boolean J(RenderType var0) {
      return var0.pipeline() == RenderPipelines.GLINT;
   }

   public void k() {
      this.u = null;
      this.h = null;
      this.Q.clear();
      this.H.endDraw();
   }

   public void E() {
      this.Q.clear();
      this.u = null;
      this.h = null;
      this.H.endFrame();
   }

   @Override
   public void close() {
      this.H.close();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
