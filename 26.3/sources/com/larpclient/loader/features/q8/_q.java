package com.larpclient.loader.features.q8;

import com.larpclient.k_;
import com.larpclient.pt;
import com.larpclient.sw;
import com.larpclient.module.o8;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.nio.ByteBuffer;
import net.minecraft.resources.Identifier;

public final class _q implements com.larpclient.loader.v {
   private static  RenderPipeline R;
   private final sw M = new sw();
   private GpuBuffer e;
   private double J = -100.0;
   private int k;
   private int d = -1;
   private boolean G;
   private static  String[] a;
   private static  String[] b;

   public void impact(int var1) {
      this.J = pt.S();
      this.k = var1;
   }

   public void render(o8 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q8/__$h.e I
      // 003: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 006: astore 4
      // 008: istore 3
      // 009: aload 4
      // 00b: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 00e: ifnonnull 012
      // 011: return
      // 012: dconst_0
      // 013: dconst_1
      // 014: invokestatic com/larpclient/pt.S ()D
      // 017: aload 0
      // 018: getfield com/larpclient/loader/features/q8/_q.J D
      // 01b: dsub
      // 01c: ldc2_w 0.24
      // 01f: ddiv
      // 020: dsub
      // 021: invokestatic java/lang/Math.max (DD)D
      // 024: dstore 5
      // 026: dload 5
      // 028: dload 5
      // 02a: dmul
      // 02b: dstore 5
      // 02d: iload 2
      // 02e: iload 3
      // 02f: ifne 049
      // 032: ifne 041
      // 035: dload 5
      // 037: dconst_0
      // 038: dcmpl
      // 039: iload 3
      // 03a: ifne 049
      // 03d: ifne 041
      // 040: return
      // 041: aload 0
      // 042: iload 3
      // 043: ifne 060
      // 046: getfield com/larpclient/loader/features/q8/_q.d I
      // 049: getstatic com/larpclient/bk.U I
      // 04c: if_icmpeq 05f
      // 04f: aload 0
      // 050: invokevirtual com/larpclient/loader/features/q8/_q.close ()V
      // 053: aload 0
      // 054: bipush 0
      // 055: putfield com/larpclient/loader/features/q8/_q.G Z
      // 058: aload 0
      // 059: getstatic com/larpclient/bk.U I
      // 05c: putfield com/larpclient/loader/features/q8/_q.d I
      // 05f: aload 0
      // 060: getfield com/larpclient/loader/features/q8/_q.G Z
      // 063: ifeq 067
      // 066: return
      // 067: invokestatic com/larpclient/q2.W ()J
      // 06a: lstore 7
      // 06c: iload 3
      // 06d: ifne 094
      // 070: aload 0
      // 071: getfield com/larpclient/loader/features/q8/_q.e Lcom/mojang/renderpearl/api/buffers/GpuBuffer;
      // 074: ifnonnull 0ad
      // 077: getstatic com/larpclient/loader/features/q8/_q.R Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 07a: invokestatic com/larpclient/bg.V (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)V
      // 07d: aload 0
      // 07e: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/renderpearl/api/device/GpuDevice;
      // 081: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/larpclient/loader/features/q8/_q.n ()Ljava/lang/String;, ()Ljava/lang/String; ]
      // 086: sipush 136
      // 089: ldc2_w 96
      // 08c: invokeinterface com/mojang/renderpearl/api/device/GpuDevice.createBuffer (Ljava/util/function/Supplier;IJ)Lcom/mojang/renderpearl/api/buffers/GpuBuffer; 5
      // 091: putfield com/larpclient/loader/features/q8/_q.e Lcom/mojang/renderpearl/api/buffers/GpuBuffer;
      // 094: sipush 4749
      // 097: sipush 16149
      // 09a: invokestatic com/larpclient/loader/features/q8/_q.a (II)Ljava/lang/String;
      // 09d: sipush 4746
      // 0a0: sipush -23117
      // 0a3: invokestatic com/larpclient/loader/features/q8/_q.a (II)Ljava/lang/String;
      // 0a6: bipush 0
      // 0a7: anewarray 4
      // 0aa: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 0ad: aload 4
      // 0af: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 0b2: invokevirtual net/minecraft/client/renderer/GameRenderer.mainRenderTarget ()Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 0b5: astore 9
      // 0b7: aload 0
      // 0b8: getfield com/larpclient/loader/features/q8/_q.M Lcom/larpclient/sw;
      // 0bb: aload 9
      // 0bd: getfield com/mojang/blaze3d/pipeline/RenderTarget.width I
      // 0c0: aload 9
      // 0c2: getfield com/mojang/blaze3d/pipeline/RenderTarget.height I
      // 0c5: bipush 1
      // 0c6: getstatic com/larpclient/sw$h.Q Lcom/larpclient/sw$h;
      // 0c9: invokevirtual com/larpclient/sw.q (IIILcom/larpclient/sw$h;)V
      // 0cc: getstatic com/larpclient/bg.Q Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 0cf: aload 9
      // 0d1: aload 0
      // 0d2: getfield com/larpclient/loader/features/q8/_q.M Lcom/larpclient/sw;
      // 0d5: getfield com/larpclient/sw.q Lcom/mojang/blaze3d/pipeline/TextureTarget;
      // 0d8: invokestatic com/larpclient/bk.D (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lcom/mojang/blaze3d/pipeline/RenderTarget;Lcom/mojang/blaze3d/pipeline/RenderTarget;)V
      // 0db: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/renderpearl/api/device/GpuDevice;
      // 0de: invokeinterface com/mojang/renderpearl/api/device/GpuDevice.createCommandEncoder ()Lcom/mojang/renderpearl/api/commands/CommandEncoder; 1
      // 0e3: astore 10
      // 0e5: invokestatic org/lwjgl/system/MemoryStack.stackPush ()Lorg/lwjgl/system/MemoryStack;
      // 0e8: astore 11
      // 0ea: aload 11
      // 0ec: bipush 96
      // 0ee: invokevirtual org/lwjgl/system/MemoryStack.malloc (I)Ljava/nio/ByteBuffer;
      // 0f1: astore 12
      // 0f3: aload 12
      // 0f5: iload 2
      // 0f6: ifeq 109
      // 0f9: aload 1
      // 0fa: getfield com/larpclient/module/o8.d Lcom/larpclient/module/z;
      // 0fd: invokevirtual com/larpclient/module/z.getValue ()Ljava/lang/Object;
      // 100: checkcast java/lang/Double
      // 103: invokevirtual java/lang/Double.floatValue ()F
      // 106: goto 10a
      // 109: fconst_1
      // 10a: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 10d: iload 2
      // 10e: ifeq 121
      // 111: aload 1
      // 112: getfield com/larpclient/module/o8.W Lcom/larpclient/module/z;
      // 115: invokevirtual com/larpclient/module/z.getValue ()Ljava/lang/Object;
      // 118: checkcast java/lang/Double
      // 11b: invokevirtual java/lang/Double.floatValue ()F
      // 11e: goto 122
      // 121: fconst_1
      // 122: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 125: iload 2
      // 126: ifeq 139
      // 129: aload 1
      // 12a: getfield com/larpclient/module/o8.o Lcom/larpclient/module/z;
      // 12d: invokevirtual com/larpclient/module/z.getValue ()Ljava/lang/Object;
      // 130: checkcast java/lang/Double
      // 133: invokevirtual java/lang/Double.floatValue ()F
      // 136: goto 13a
      // 139: fconst_0
      // 13a: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 13d: iload 2
      // 13e: ifeq 151
      // 141: aload 1
      // 142: getfield com/larpclient/module/o8.n Lcom/larpclient/module/z;
      // 145: invokevirtual com/larpclient/module/z.getValue ()Ljava/lang/Object;
      // 148: checkcast java/lang/Double
      // 14b: invokevirtual java/lang/Double.floatValue ()F
      // 14e: goto 152
      // 151: fconst_1
      // 152: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 155: pop
      // 156: aload 12
      // 158: iload 2
      // 159: iload 3
      // 15a: ifne 16d
      // 15d: ifeq 170
      // 160: aload 1
      // 161: getfield com/larpclient/module/o8.k Lcom/larpclient/module/f;
      // 164: invokevirtual com/larpclient/module/f.getValue ()Ljava/lang/Object;
      // 167: checkcast java/lang/Integer
      // 16a: invokevirtual java/lang/Integer.intValue ()I
      // 16d: goto 171
      // 170: bipush -1
      // 171: iload 2
      // 172: ifeq 185
      // 175: aload 1
      // 176: getfield com/larpclient/module/o8.s Lcom/larpclient/module/z;
      // 179: invokevirtual com/larpclient/module/z.getValue ()Ljava/lang/Object;
      // 17c: checkcast java/lang/Double
      // 17f: invokevirtual java/lang/Double.floatValue ()F
      // 182: goto 186
      // 185: fconst_0
      // 186: invokestatic com/larpclient/loader/features/q8/_q.f (Ljava/nio/ByteBuffer;IF)V
      // 189: aload 12
      // 18b: iload 2
      // 18c: iload 3
      // 18d: ifne 1a0
      // 190: ifeq 1a3
      // 193: aload 1
      // 194: getfield com/larpclient/module/o8.z Lcom/larpclient/module/f;
      // 197: invokevirtual com/larpclient/module/f.getValue ()Ljava/lang/Object;
      // 19a: checkcast java/lang/Integer
      // 19d: invokevirtual java/lang/Integer.intValue ()I
      // 1a0: goto 1a4
      // 1a3: bipush -1
      // 1a4: fconst_0
      // 1a5: invokestatic com/larpclient/loader/features/q8/_q.f (Ljava/nio/ByteBuffer;IF)V
      // 1a8: aload 12
      // 1aa: iload 2
      // 1ab: iload 3
      // 1ac: ifne 1bf
      // 1af: ifeq 1c2
      // 1b2: aload 1
      // 1b3: getfield com/larpclient/module/o8.I Lcom/larpclient/module/f;
      // 1b6: invokevirtual com/larpclient/module/f.getValue ()Ljava/lang/Object;
      // 1b9: checkcast java/lang/Integer
      // 1bc: invokevirtual java/lang/Integer.intValue ()I
      // 1bf: goto 1c3
      // 1c2: bipush -1
      // 1c3: fconst_0
      // 1c4: invokestatic com/larpclient/loader/features/q8/_q.f (Ljava/nio/ByteBuffer;IF)V
      // 1c7: aload 12
      // 1c9: aload 0
      // 1ca: getfield com/larpclient/loader/features/q8/_q.k I
      // 1cd: dload 5
      // 1cf: d2f
      // 1d0: invokestatic com/larpclient/loader/features/q8/_q.f (Ljava/nio/ByteBuffer;IF)V
      // 1d3: aload 12
      // 1d5: fconst_1
      // 1d6: aload 9
      // 1d8: getfield com/mojang/blaze3d/pipeline/RenderTarget.width I
      // 1db: i2f
      // 1dc: fdiv
      // 1dd: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 1e0: fconst_1
      // 1e1: aload 9
      // 1e3: getfield com/mojang/blaze3d/pipeline/RenderTarget.height I
      // 1e6: i2f
      // 1e7: fdiv
      // 1e8: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 1eb: fconst_0
      // 1ec: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 1ef: fconst_0
      // 1f0: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 1f3: pop
      // 1f4: aload 12
      // 1f6: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/ByteBuffer;
      // 1f9: pop
      // 1fa: aload 10
      // 1fc: iload 3
      // 1fd: ifne 23e
      // 200: aload 0
      // 201: getfield com/larpclient/loader/features/q8/_q.e Lcom/mojang/renderpearl/api/buffers/GpuBuffer;
      // 204: invokeinterface com/mojang/renderpearl/api/buffers/GpuBuffer.slice ()Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice; 1
      // 209: aload 12
      // 20b: invokeinterface com/mojang/renderpearl/api/commands/CommandEncoder.writeToBuffer (Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Ljava/nio/ByteBuffer;)V 3
      // 210: aload 11
      // 212: ifnull 23c
      // 215: aload 11
      // 217: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 21a: goto 23c
      // 21d: astore 12
      // 21f: iload 3
      // 220: ifne 22d
      // 223: aload 11
      // 225: ifnull 239
      // 228: aload 11
      // 22a: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 22d: goto 239
      // 230: astore 13
      // 232: aload 12
      // 234: aload 13
      // 236: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 239: aload 12
      // 23b: athrow
      // 23c: aload 10
      // 23e: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/larpclient/loader/features/q8/_q.b ()Ljava/lang/String;, ()Ljava/lang/String; ]
      // 243: aload 9
      // 245: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getColorTextureView ()Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 248: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 24b: invokeinterface com/mojang/renderpearl/api/commands/CommandEncoder.createRenderPass (Ljava/util/function/Supplier;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Ljava/util/Optional;)Lcom/mojang/renderpearl/api/commands/RenderPass; 4
      // 250: astore 11
      // 252: aload 11
      // 254: getstatic com/larpclient/loader/features/q8/_q.R Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 257: invokestatic com/larpclient/k_.x (Lcom/mojang/renderpearl/api/commands/RenderPass;Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)V
      // 25a: iload 3
      // 25b: aload 11
      // 25d: sipush 4747
      // 260: sipush 27536
      // 263: invokestatic com/larpclient/loader/features/q8/_q.a (II)Ljava/lang/String;
      // 266: aload 0
      // 267: getfield com/larpclient/loader/features/q8/_q.e Lcom/mojang/renderpearl/api/buffers/GpuBuffer;
      // 26a: invokeinterface com/mojang/renderpearl/api/buffers/GpuBuffer.slice ()Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice; 1
      // 26f: invokeinterface com/mojang/renderpearl/api/commands/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;)V 3
      // 274: ifne 2e1
      // 277: aload 11
      // 279: sipush 4748
      // 27c: sipush -9152
      // 27f: invokestatic com/larpclient/loader/features/q8/_q.a (II)Ljava/lang/String;
      // 282: aload 0
      // 283: getfield com/larpclient/loader/features/q8/_q.M Lcom/larpclient/sw;
      // 286: getfield com/larpclient/sw.q Lcom/mojang/blaze3d/pipeline/TextureTarget;
      // 289: invokevirtual com/mojang/blaze3d/pipeline/TextureTarget.getColorTextureView ()Lcom/mojang/renderpearl/api/textures/GpuTextureView;
      // 28c: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSamplerCache ()Lcom/mojang/blaze3d/systems/SamplerCache;
      // 28f: getstatic com/mojang/renderpearl/api/textures/FilterMode.LINEAR Lcom/mojang/renderpearl/api/textures/FilterMode;
      // 292: invokevirtual com/mojang/blaze3d/systems/SamplerCache.getClampToEdge (Lcom/mojang/renderpearl/api/textures/FilterMode;)Lcom/mojang/renderpearl/api/textures/GpuSampler;
      // 295: invokestatic com/larpclient/k_.Q (Lcom/mojang/renderpearl/api/commands/RenderPass;Ljava/lang/String;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Lcom/mojang/renderpearl/api/textures/GpuSampler;)V
      // 298: aload 11
      // 29a: bipush 3
      // 29b: bipush 1
      // 29c: bipush 0
      // 29d: bipush 0
      // 29e: invokeinterface com/mojang/renderpearl/api/commands/RenderPass.draw (IIII)V 5
      // 2a3: aload 11
      // 2a5: ifnull 2d3
      // 2a8: aload 11
      // 2aa: invokeinterface com/mojang/renderpearl/api/commands/RenderPass.close ()V 1
      // 2af: goto 2d3
      // 2b2: astore 12
      // 2b4: iload 3
      // 2b5: ifne 2c4
      // 2b8: aload 11
      // 2ba: ifnull 2d0
      // 2bd: aload 11
      // 2bf: invokeinterface com/mojang/renderpearl/api/commands/RenderPass.close ()V 1
      // 2c4: goto 2d0
      // 2c7: astore 13
      // 2c9: aload 12
      // 2cb: aload 13
      // 2cd: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 2d0: aload 12
      // 2d2: athrow
      // 2d3: sipush 4738
      // 2d6: sipush 6071
      // 2d9: invokestatic com/larpclient/loader/features/q8/_q.a (II)Ljava/lang/String;
      // 2dc: lload 7
      // 2de: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 2e1: goto 32a
      // 2e4: astore 9
      // 2e6: sipush 4750
      // 2e9: aload 0
      // 2ea: bipush 1
      // 2eb: putfield com/larpclient/loader/features/q8/_q.G Z
      // 2ee: sipush 18424
      // 2f1: aload 0
      // 2f2: invokevirtual com/larpclient/loader/features/q8/_q.close ()V
      // 2f5: invokestatic com/larpclient/loader/features/q8/_q.a (II)Ljava/lang/String;
      // 2f8: sipush 4740
      // 2fb: sipush 7409
      // 2fe: invokestatic com/larpclient/loader/features/q8/_q.a (II)Ljava/lang/String;
      // 301: aload 9
      // 303: invokestatic com/larpclient/gw.F (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 306: sipush 4750
      // 309: sipush 18424
      // 30c: invokestatic com/larpclient/loader/features/q8/_q.a (II)Ljava/lang/String;
      // 30f: lload 7
      // 311: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 314: goto 32a
      // 317: astore 14
      // 319: sipush 4750
      // 31c: sipush 18424
      // 31f: invokestatic com/larpclient/loader/features/q8/_q.a (II)Ljava/lang/String;
      // 322: lload 7
      // 324: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 327: aload 14
      // 329: athrow
      // 32a: return
      // try (101 -> 232): 237 java/lang/Throwable
      // try (242 -> 244): 245 java/lang/Throwable
      // try (258 -> 289): 294 java/lang/Throwable
      // try (299 -> 301): 302 java/lang/Throwable
      // try (56 -> 308): 314 java/lang/RuntimeException
      // try (56 -> 308): 334 null
      // try (314 -> 330): 334 null
      // try (334 -> 337): 334 null
   }

   private static void f(ByteBuffer var0, int var1, float var2) {
      var0.putFloat((var1 >> 16 & 0xFF) / 255.0F).putFloat((var1 >> 8 & 0xFF) / 255.0F).putFloat((var1 & 0xFF) / 255.0F).putFloat(var2);
   }

   public void close() {
      int var1 = __$h.e;
      _q var10000 = this;
      if (var1 == 0) {
         this.M.close();
         if (this.e == null) {
            return;
         }

         this.e.close();
         var10000 = this;
      }

      var10000.e = null;
   }

   public void reset() {
      this.J = -100.0;
      this.close();
   }

   private static Identifier a(String var0) {
      return Identifier.fromNamespaceAndPath(a(4737, 8083), var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
