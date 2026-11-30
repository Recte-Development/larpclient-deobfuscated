package com.larpclient.loader.features.q6;

import com.larpclient.g1;
import com.larpclient.gm;
import com.larpclient.h;
import com.larpclient.ho;
import com.larpclient.p3;
import com.larpclient.rf;
import com.larpclient.ry;
import com.larpclient.sk;
import com.larpclient.ho.g;
import com.larpclient.module.xj;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class w implements h {
   public static  h x;
   private final g1 D = new g1();
   private final sk s = new sk(0.0);
   private long X = Long.MIN_VALUE;
   private boolean V;
   private static final int B = 21;
   private static final int j = 17;
   private static  EquipmentSlot[] I;
   private final rf Y = new rf();
   private List<ItemStack> F;
   public static int p;
   public static boolean h;
   private static  String[] a;
   private static  String[] b;

   private static boolean V(g var0, boolean var1, boolean var2, g var3) {
      boolean var10000 = h;
      boolean var5 = ho.m(var0);
      boolean var4 = var10000;
      var10000 = var1;
      if (!var4) {
         if (!var1) {
            return var5;
         }

         var10000 = var5;
      }

      return ry.F(var10000, var2, var3 == var0);
   }

   private static boolean b(xj var0, Player var1) {
      boolean var2 = h;
      Object var10000 = var0;
      if (!var2) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0.n.getValue();
      }

      if ((Boolean)var10000) {
         Player var3 = var1;
         if (!var2) {
            if (var1 == null) {
               return false;
            }

            var3 = var1;
         }

         if (!var2) {
            if (!var3.isAlive()) {
               return false;
            }

            var3 = var1;
         }

         double var5;
         int var4 = (var5 = var3.getHealth() + Math.max(0.0F, var1.getAbsorptionAmount()) - (Double)var0.l.getValue() * 2.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         if (var2) {
            return (var4 != 0);
         }

         if (var4 <= 0) {
            return true;
         }
      }

      return false;
   }

   public void close() {
      this.Y.E();
      p3.F();
      gm.H();
      ho.t$V();
   }

   public void tick(Minecraft var1) {
      Minecraft var7 = null;
      boolean var2 = h;
      xj var4 = xj.G();
      if (!var2) {
         label36:
         if (var1.level != null && var1.player != null) {
            xj var10000 = var4;
            if (!var2) {
               if (var4 == null) {
                  break label36;
               }

               var10000 = var4;
            }

            label47: {
               label55: {
                  boolean var6 = var10000.isOperational();
                  if (!var2) {
                     if (!var6) {
                        break label36;
                     }

                     var7 = var1;
                     if (var2) {
                        break label55;
                     }

                     var6 = var1.isPaused();
                  }

                  if (var6) {
                     break label47;
                  }

                  var7 = var1;
               }

               if (var7.level.tickRateManager().runsNormally()) {
                  this.Y.A(var1.level, var1.player, var1.player.getX(), var1.player.getZ(), var1.level.tickRateManager().tickrate());
                  if (var2) {
                     int var3 = p;
                     p = ++var3;
                  }

                  return;
               }
            }

            this.Y.t();
            return;
         }

         this.Y.E();
      }
   }

   private List<ItemStack> u() {
      boolean var1 = h;
      w var10000 = this;
      if (!var1) {
         if (this.F == null) {
            this.F = List.of(
               new ItemStack(Items.DIAMOND_HELMET),
               new ItemStack(Items.DIAMOND_CHESTPLATE),
               new ItemStack(Items.DIAMOND_LEGGINGS),
               new ItemStack(Items.DIAMOND_BOOTS)
            );
         }

         var10000 = this;
      }

      return var10000.F;
   }

   public void render(GuiGraphicsExtractor param1, boolean param2, g param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 0000: getstatic com/larpclient/loader/features/q6/w.h Z
      // 0003: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 0006: astore 6
      // 0008: istore 5
      // 000a: aload 6
      // 000c: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 000f: ifnonnull 001c
      // 0012: iload 2
      // 0013: iload 5
      // 0015: ifne 001d
      // 0018: ifne 001c
      // 001b: return
      // 001c: iload 2
      // 001d: ifeq 002a
      // 0020: new java/util/ArrayList
      // 0023: dup
      // 0024: invokespecial java/util/ArrayList.<init> ()V
      // 0027: goto 002b
      // 002a: aconst_null
      // 002b: astore 7
      // 002d: iload 2
      // 002e: ifeq 0034
      // 0031: invokestatic com/larpclient/ho.t ()V
      // 0034: invokestatic com/larpclient/q2.W ()J
      // 0037: lstore 8
      // 0039: invokestatic com/larpclient/module/xj.G ()Lcom/larpclient/module/xj;
      // 003c: astore 10
      // 003e: aload 6
      // 0040: invokevirtual net/minecraft/client/Minecraft.getWindow ()Lcom/mojang/blaze3d/platform/Window;
      // 0043: invokevirtual com/mojang/blaze3d/platform/Window.getGuiScaledWidth ()I
      // 0046: istore 11
      // 0048: aload 6
      // 004a: invokevirtual net/minecraft/client/Minecraft.getWindow ()Lcom/mojang/blaze3d/platform/Window;
      // 004d: invokevirtual com/mojang/blaze3d/platform/Window.getGuiScaledHeight ()I
      // 0050: istore 12
      // 0052: iload 2
      // 0053: iload 5
      // 0055: ifne 005e
      // 0058: ifne 006a
      // 005b: invokestatic com/larpclient/ho.t ()Z
      // 005e: iload 5
      // 0060: ifne 0067
      // 0063: ifeq 006a
      // 0066: bipush 1
      // 0067: goto 006b
      // 006a: bipush 0
      // 006b: istore 13
      // 006d: iload 2
      // 006e: iload 5
      // 0070: ifne 0078
      // 0073: ifne 00af
      // 0076: iload 13
      // 0078: aload 0
      // 0079: getfield com/larpclient/loader/features/q6/w.V Z
      // 007c: if_icmpeq 00af
      // 007f: aload 0
      // 0080: iload 13
      // 0082: putfield com/larpclient/loader/features/q6/w.V Z
      // 0085: sipush -23198
      // 0088: sipush -341
      // 008b: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 008e: iload 13
      // 0090: ifeq 009f
      // 0093: sipush -23222
      // 0096: sipush -5483
      // 0099: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 009c: goto 00a8
      // 009f: sipush -23183
      // 00a2: sipush -24920
      // 00a5: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 00a8: bipush 0
      // 00a9: anewarray 4
      // 00ac: invokestatic com/larpclient/gw.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 00af: aload 0
      // 00b0: getfield com/larpclient/loader/features/q6/w.D Lcom/larpclient/g1;
      // 00b3: invokestatic com/larpclient/gu.G ()Ljava/util/List;
      // 00b6: aload 6
      // 00b8: getfield net/minecraft/client/Minecraft.font Lnet/minecraft/client/gui/Font;
      // 00bb: invokestatic com/larpclient/ri.c ()I
      // 00be: invokestatic com/larpclient/me.Z ()I
      // 00c1: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, com/larpclient/p3.b (Ljava/lang/String;)I, (Ljava/lang/String;)I ]
      // 00c6: invokevirtual com/larpclient/g1.I (Ljava/util/List;Ljava/lang/Object;IILjava/util/function/ToIntFunction;)Ljava/util/List;
      // 00c9: astore 14
      // 00cb: iload 2
      // 00cc: iload 5
      // 00ce: ifne 00e5
      // 00d1: ifne 00de
      // 00d4: iload 13
      // 00d6: iload 5
      // 00d8: ifne 00e5
      // 00db: ifeq 00f1
      // 00de: aload 14
      // 00e0: invokeinterface java/util/List.isEmpty ()Z 1
      // 00e5: iload 5
      // 00e7: ifne 00ee
      // 00ea: ifeq 00f1
      // 00ed: bipush 1
      // 00ee: goto 00f2
      // 00f1: bipush 0
      // 00f2: istore 15
      // 00f4: iload 15
      // 00f6: ifeq 0136
      // 00f9: new com/larpclient/g1$n
      // 00fc: dup
      // 00fd: sipush -23199
      // 0100: sipush -28057
      // 0103: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0106: sipush -23227
      // 0109: sipush 12208
      // 010c: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 010f: invokestatic com/larpclient/p3.b (Ljava/lang/String;)I
      // 0112: invokespecial com/larpclient/g1$n.<init> (Ljava/lang/String;I)V
      // 0115: new com/larpclient/g1$n
      // 0118: dup
      // 0119: sipush -23210
      // 011c: sipush 15619
      // 011f: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0122: sipush -23203
      // 0125: sipush 11306
      // 0128: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 012b: invokestatic com/larpclient/p3.b (Ljava/lang/String;)I
      // 012e: invokespecial com/larpclient/g1$n.<init> (Ljava/lang/String;I)V
      // 0131: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 0134: astore 14
      // 0136: sipush -23204
      // 0139: sipush -16230
      // 013c: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 013f: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 0142: astore 16
      // 0144: aload 16
      // 0146: invokevirtual com/larpclient/ho$g.T ()D
      // 0149: dstore 17
      // 014b: bipush 1
      // 014c: iload 12
      // 014e: bipush 24
      // 0150: isub
      // 0151: i2d
      // 0152: dload 17
      // 0154: ddiv
      // 0155: ldc2_w 17.0
      // 0158: ddiv
      // 0159: d2i
      // 015a: invokestatic java/lang/Math.max (II)I
      // 015d: istore 19
      // 015f: bipush 1
      // 0160: aload 14
      // 0162: invokeinterface java/util/List.size ()I 1
      // 0167: iload 19
      // 0169: iadd
      // 016a: bipush 1
      // 016b: isub
      // 016c: iload 19
      // 016e: idiv
      // 016f: invokestatic java/lang/Math.max (II)I
      // 0172: istore 20
      // 0174: bipush 20
      // 0176: aload 14
      // 0178: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 017d: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, com/larpclient/loader/features/q6/w.k (Lcom/larpclient/g1$n;)I, (Lcom/larpclient/g1$n;)I ]
      // 0182: invokeinterface java/util/stream/Stream.mapToInt (Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream; 2
      // 0187: invokeinterface java/util/stream/IntStream.max ()Ljava/util/OptionalInt; 1
      // 018c: bipush 0
      // 018d: invokevirtual java/util/OptionalInt.orElse (I)I
      // 0190: invokestatic java/lang/Math.max (II)I
      // 0193: istore 21
      // 0195: aload 10
      // 0197: iload 5
      // 0199: ifne 01a1
      // 019c: ifnull 01a7
      // 019f: aload 10
      // 01a1: invokevirtual com/larpclient/module/xj.b ()Z
      // 01a4: ifeq 01ce
      // 01a7: aload 14
      // 01a9: iload 2
      // 01aa: iload 5
      // 01ac: ifne 01bd
      // 01af: ifne 01bc
      // 01b2: iload 15
      // 01b4: iload 5
      // 01b6: ifne 01bd
      // 01b9: ifeq 01c0
      // 01bc: bipush 1
      // 01bd: goto 01c1
      // 01c0: bipush 0
      // 01c1: iload 12
      // 01c3: dload 17
      // 01c5: invokestatic com/larpclient/gm.Q (ID)I
      // 01c8: invokestatic com/larpclient/gm.i (Ljava/util/List;ZI)Lcom/larpclient/gm$c;
      // 01cb: goto 01cf
      // 01ce: aconst_null
      // 01cf: astore 22
      // 01d1: iload 5
      // 01d3: ifne 0206
      // 01d6: aload 22
      // 01d8: ifnull 01f4
      // 01db: aload 16
      // 01dd: aload 22
      // 01df: invokevirtual com/larpclient/gm$c.width ()I
      // 01e2: putfield com/larpclient/ho$g.W I
      // 01e5: iload 5
      // 01e7: aload 16
      // 01e9: aload 22
      // 01eb: invokevirtual com/larpclient/gm$c.height ()I
      // 01ee: putfield com/larpclient/ho$g.R I
      // 01f1: ifeq 021f
      // 01f4: aload 16
      // 01f6: iload 20
      // 01f8: iload 21
      // 01fa: imul
      // 01fb: iload 20
      // 01fd: bipush 1
      // 01fe: isub
      // 01ff: bipush 8
      // 0201: imul
      // 0202: iadd
      // 0203: putfield com/larpclient/ho$g.W I
      // 0206: aload 16
      // 0208: bipush 20
      // 020a: iload 19
      // 020c: aload 14
      // 020e: invokeinterface java/util/List.size ()I 1
      // 0213: invokestatic java/lang/Math.min (II)I
      // 0216: bipush 17
      // 0218: imul
      // 0219: invokestatic java/lang/Math.max (II)I
      // 021c: putfield com/larpclient/ho$g.R I
      // 021f: aload 16
      // 0221: ldc2_w 0.1
      // 0224: ldc2_w 4.0
      // 0227: iload 11
      // 0229: i2d
      // 022a: ldc2_w 16.0
      // 022d: dsub
      // 022e: aload 16
      // 0230: getfield com/larpclient/ho$g.W I
      // 0233: i2d
      // 0234: ddiv
      // 0235: iload 12
      // 0237: i2d
      // 0238: ldc2_w 16.0
      // 023b: dsub
      // 023c: aload 16
      // 023e: getfield com/larpclient/ho$g.R I
      // 0241: i2d
      // 0242: ddiv
      // 0243: invokestatic java/lang/Math.min (DD)D
      // 0246: invokestatic java/lang/Math.min (DD)D
      // 0249: invokestatic java/lang/Math.max (DD)D
      // 024c: invokevirtual com/larpclient/ho$g.R (D)V
      // 024f: new java/util/ArrayList
      // 0252: dup
      // 0253: invokespecial java/util/ArrayList.<init> ()V
      // 0256: astore 23
      // 0258: aload 6
      // 025a: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 025d: ifnull 030d
      // 0260: aload 10
      // 0262: ifnull 030d
      // 0265: getstatic com/larpclient/loader/features/q6/w.I [Lnet/minecraft/world/entity/EquipmentSlot;
      // 0268: astore 24
      // 026a: aload 24
      // 026c: arraylength
      // 026d: istore 25
      // 026f: bipush 0
      // 0270: istore 26
      // 0272: iload 26
      // 0274: iload 25
      // 0276: if_icmpge 02f2
      // 0279: aload 24
      // 027b: iload 26
      // 027d: aaload
      // 027e: astore 27
      // 0280: iload 5
      // 0282: ifne 030d
      // 0285: aload 27
      // 0287: iload 5
      // 0289: ifne 02a7
      // 028c: getstatic net/minecraft/world/entity/EquipmentSlot.MAINHAND Lnet/minecraft/world/entity/EquipmentSlot;
      // 028f: if_acmpeq 029f
      // 0292: aload 27
      // 0294: iload 5
      // 0296: ifne 02a7
      // 0299: getstatic net/minecraft/world/entity/EquipmentSlot.OFFHAND Lnet/minecraft/world/entity/EquipmentSlot;
      // 029c: if_acmpne 02b3
      // 029f: aload 10
      // 02a1: getfield com/larpclient/module/xj.o Lcom/larpclient/module/q;
      // 02a4: invokevirtual com/larpclient/module/q.getValue ()Ljava/lang/Object;
      // 02a7: checkcast java/lang/Boolean
      // 02aa: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 02ad: ifne 02b3
      // 02b0: goto 02ea
      // 02b3: aload 6
      // 02b5: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 02b8: aload 27
      // 02ba: invokevirtual net/minecraft/client/player/LocalPlayer.getItemBySlot (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
      // 02bd: astore 28
      // 02bf: aload 28
      // 02c1: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 02c4: iload 5
      // 02c6: ifne 02e9
      // 02c9: ifeq 02e2
      // 02cc: aload 10
      // 02ce: getfield com/larpclient/module/xj.C Lcom/larpclient/module/q;
      // 02d1: invokevirtual com/larpclient/module/q.getValue ()Ljava/lang/Object;
      // 02d4: checkcast java/lang/Boolean
      // 02d7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 02da: iload 5
      // 02dc: ifne 02e9
      // 02df: ifeq 02ea
      // 02e2: aload 23
      // 02e4: aload 28
      // 02e6: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 02e9: pop
      // 02ea: iinc 26 1
      // 02ed: iload 5
      // 02ef: ifeq 0272
      // 02f2: aload 10
      // 02f4: getfield com/larpclient/module/xj.v Lcom/larpclient/module/q;
      // 02f7: invokevirtual com/larpclient/module/q.getValue ()Ljava/lang/Object;
      // 02fa: checkcast java/lang/Boolean
      // 02fd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0300: iload 5
      // 0302: ifne 030e
      // 0305: ifeq 030d
      // 0308: aload 23
      // 030a: invokestatic java/util/Collections.reverse (Ljava/util/List;)V
      // 030d: iload 2
      // 030e: iload 5
      // 0310: ifne 0334
      // 0313: ifne 0320
      // 0316: iload 13
      // 0318: iload 5
      // 031a: ifne 0334
      // 031d: ifeq 036b
      // 0320: aload 23
      // 0322: iload 5
      // 0324: ifne 033e
      // 0327: invokevirtual java/util/ArrayList.stream ()Ljava/util/stream/Stream;
      // 032a: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, net/minecraft/world/item/ItemStack.isEmpty ()Z, (Lnet/minecraft/world/item/ItemStack;)Z ]
      // 032f: invokeinterface java/util/stream/Stream.allMatch (Ljava/util/function/Predicate;)Z 2
      // 0334: ifeq 036b
      // 0337: aload 23
      // 0339: invokevirtual java/util/ArrayList.clear ()V
      // 033c: aload 23
      // 033e: aload 0
      // 033f: invokevirtual com/larpclient/loader/features/q6/w.u ()Ljava/util/List;
      // 0342: invokevirtual java/util/ArrayList.addAll (Ljava/util/Collection;)Z
      // 0345: pop
      // 0346: aload 10
      // 0348: iload 5
      // 034a: ifne 036d
      // 034d: ifnull 036b
      // 0350: aload 10
      // 0352: iload 5
      // 0354: ifne 036d
      // 0357: getfield com/larpclient/module/xj.v Lcom/larpclient/module/q;
      // 035a: invokevirtual com/larpclient/module/q.getValue ()Ljava/lang/Object;
      // 035d: checkcast java/lang/Boolean
      // 0360: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0363: ifeq 036b
      // 0366: aload 23
      // 0368: invokestatic java/util/Collections.reverse (Ljava/util/List;)V
      // 036b: aload 10
      // 036d: iload 5
      // 036f: ifne 0377
      // 0372: ifnull 0393
      // 0375: aload 10
      // 0377: getfield com/larpclient/module/xj.t Lcom/larpclient/module/i;
      // 037a: sipush -23197
      // 037d: sipush -13769
      // 0380: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0383: invokevirtual com/larpclient/module/i.b (Ljava/lang/String;)Z
      // 0386: iload 5
      // 0388: ifne 0390
      // 038b: ifeq 0393
      // 038e: bipush 46
      // 0390: goto 0395
      // 0393: bipush 26
      // 0395: istore 24
      // 0397: aload 10
      // 0399: iload 5
      // 039b: ifne 03a3
      // 039e: ifnull 03bf
      // 03a1: aload 10
      // 03a3: getfield com/larpclient/module/xj.t Lcom/larpclient/module/i;
      // 03a6: sipush -23178
      // 03a9: sipush -13488
      // 03ac: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 03af: invokevirtual com/larpclient/module/i.b (Ljava/lang/String;)Z
      // 03b2: iload 5
      // 03b4: ifne 03bc
      // 03b7: ifne 03bf
      // 03ba: bipush 37
      // 03bc: goto 03c1
      // 03bf: bipush 27
      // 03c1: istore 25
      // 03c3: aload 10
      // 03c5: iload 5
      // 03c7: ifne 03d9
      // 03ca: ifnonnull 03d1
      // 03cd: bipush 5
      // 03ce: goto 03df
      // 03d1: aload 10
      // 03d3: getfield com/larpclient/module/xj.O Lcom/larpclient/module/z;
      // 03d6: invokevirtual com/larpclient/module/z.getValue ()Ljava/lang/Object;
      // 03d9: checkcast java/lang/Double
      // 03dc: invokevirtual java/lang/Double.intValue ()I
      // 03df: istore 26
      // 03e1: aload 10
      // 03e3: iload 5
      // 03e5: ifne 03ed
      // 03e8: ifnull 0408
      // 03eb: aload 10
      // 03ed: getfield com/larpclient/module/xj.F Lcom/larpclient/module/i;
      // 03f0: sipush -23181
      // 03f3: sipush -21323
      // 03f6: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 03f9: invokevirtual com/larpclient/module/i.b (Ljava/lang/String;)Z
      // 03fc: iload 5
      // 03fe: ifne 0405
      // 0401: ifeq 0408
      // 0404: bipush 1
      // 0405: goto 0409
      // 0408: bipush 0
      // 0409: istore 27
      // 040b: iload 27
      // 040d: iload 5
      // 040f: ifne 0448
      // 0412: ifeq 043f
      // 0415: aload 10
      // 0417: iload 5
      // 0419: ifne 0421
      // 041c: ifnull 043f
      // 041f: aload 10
      // 0421: getfield com/larpclient/module/xj.t Lcom/larpclient/module/i;
      // 0424: sipush -23176
      // 0427: sipush 10287
      // 042a: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 042d: invokevirtual com/larpclient/module/i.b (Ljava/lang/String;)Z
      // 0430: iload 5
      // 0432: ifne 0448
      // 0435: ifne 043f
      // 0438: iinc 24 38
      // 043b: bipush 26
      // 043d: istore 25
      // 043f: bipush 1
      // 0440: aload 23
      // 0442: invokevirtual java/util/ArrayList.size ()I
      // 0445: invokestatic java/lang/Math.max (II)I
      // 0448: istore 28
      // 044a: aload 10
      // 044c: iload 5
      // 044e: ifne 045c
      // 0451: ifnull 046e
      // 0454: aload 10
      // 0456: getfield com/larpclient/module/xj.n Lcom/larpclient/module/q;
      // 0459: invokevirtual com/larpclient/module/q.getValue ()Ljava/lang/Object;
      // 045c: checkcast java/lang/Boolean
      // 045f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0462: iload 5
      // 0464: ifne 046b
      // 0467: ifeq 046e
      // 046a: bipush 1
      // 046b: goto 046f
      // 046e: bipush 0
      // 046f: istore 29
      // 0471: iload 29
      // 0473: iload 5
      // 0475: ifne 047c
      // 0478: ifeq 04a4
      // 047b: iload 2
      // 047c: iload 5
      // 047e: ifne 04a1
      // 0481: ifne 04a0
      // 0484: iload 13
      // 0486: iload 5
      // 0488: ifne 04a1
      // 048b: ifne 04a0
      // 048e: aload 10
      // 0490: aload 6
      // 0492: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0495: invokestatic com/larpclient/loader/features/q6/w.b (Lcom/larpclient/module/xj;Lnet/minecraft/world/entity/player/Player;)Z
      // 0498: iload 5
      // 049a: ifne 04a1
      // 049d: ifeq 04a4
      // 04a0: bipush 1
      // 04a1: goto 04a5
      // 04a4: bipush 0
      // 04a5: istore 30
      // 04a7: iload 29
      // 04a9: iload 5
      // 04ab: ifne 04b6
      // 04ae: ifeq 04b9
      // 04b1: iload 26
      // 04b3: bipush 21
      // 04b5: iadd
      // 04b6: goto 04ba
      // 04b9: bipush 0
      // 04ba: istore 31
      // 04bc: sipush -23208
      // 04bf: sipush -9966
      // 04c2: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 04c5: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 04c8: bipush 6
      // 04ca: iload 27
      // 04cc: iload 5
      // 04ce: ifne 04f7
      // 04d1: ifeq 04ec
      // 04d4: iload 24
      // 04d6: iload 29
      // 04d8: iload 5
      // 04da: ifne 04e2
      // 04dd: ifeq 04e5
      // 04e0: bipush 21
      // 04e2: goto 04e6
      // 04e5: bipush 0
      // 04e6: invokestatic java/lang/Math.max (II)I
      // 04e9: goto 04fa
      // 04ec: iload 28
      // 04ee: iload 24
      // 04f0: iload 26
      // 04f2: iadd
      // 04f3: imul
      // 04f4: iload 26
      // 04f6: isub
      // 04f7: iload 31
      // 04f9: iadd
      // 04fa: iadd
      // 04fb: putfield com/larpclient/ho$g.W I
      // 04fe: sipush -23201
      // 0501: sipush 22945
      // 0504: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0507: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 050a: bipush 6
      // 050c: iload 27
      // 050e: iload 5
      // 0510: ifne 0524
      // 0513: ifeq 0527
      // 0516: iload 28
      // 0518: iload 25
      // 051a: iload 26
      // 051c: iadd
      // 051d: imul
      // 051e: iload 26
      // 0520: isub
      // 0521: iload 31
      // 0523: iadd
      // 0524: goto 0529
      // 0527: iload 25
      // 0529: iadd
      // 052a: putfield com/larpclient/ho$g.R I
      // 052d: aload 6
      // 052f: invokevirtual net/minecraft/client/Minecraft.getFps ()I
      // 0532: invokestatic com/larpclient/gu.z (I)I
      // 0535: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 fps" ]
      // 053a: astore 32
      // 053c: aload 6
      // 053e: iload 5
      // 0540: ifne 0557
      // 0543: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0546: ifnonnull 0555
      // 0549: sipush -23221
      // 054c: sipush 12065
      // 054f: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0552: goto 056d
      // 0555: aload 6
      // 0557: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 055a: invokevirtual net/minecraft/client/player/LocalPlayer.getUUID ()Ljava/util/UUID;
      // 055d: aload 6
      // 055f: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0562: invokevirtual net/minecraft/client/player/LocalPlayer.getName ()Lnet/minecraft/network/chat/Component;
      // 0565: invokeinterface net/minecraft/network/chat/Component.getString ()Ljava/lang/String; 1
      // 056a: invokestatic com/larpclient/gu.N (Ljava/util/UUID;Ljava/lang/String;)Ljava/lang/String;
      // 056d: astore 33
      // 056f: aload 33
      // 0571: iload 5
      // 0573: ifne 059f
      // 0576: ldc2_w 110.0
      // 0579: ldc2_w 11.0
      // 057c: invokestatic com/larpclient/p3.a (Ljava/lang/String;DD)Ljava/lang/String;
      // 057f: astore 33
      // 0581: aload 6
      // 0583: invokevirtual net/minecraft/client/Minecraft.hasSingleplayerServer ()Z
      // 0586: ifne 0596
      // 0589: aload 6
      // 058b: iload 5
      // 058d: ifne 05a4
      // 0590: invokevirtual net/minecraft/client/Minecraft.getCurrentServer ()Lnet/minecraft/client/multiplayer/ServerData;
      // 0593: ifnonnull 05a2
      // 0596: sipush -23225
      // 0599: sipush -15322
      // 059c: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 059f: goto 05aa
      // 05a2: aload 6
      // 05a4: invokevirtual net/minecraft/client/Minecraft.getCurrentServer ()Lnet/minecraft/client/multiplayer/ServerData;
      // 05a7: getfield net/minecraft/client/multiplayer/ServerData.ip Ljava/lang/String;
      // 05aa: astore 34
      // 05ac: aload 34
      // 05ae: ldc2_w 130.0
      // 05b1: ldc2_w 11.0
      // 05b4: invokestatic com/larpclient/p3.a (Ljava/lang/String;DD)Ljava/lang/String;
      // 05b7: astore 34
      // 05b9: invokestatic java/time/LocalTime.now ()Ljava/time/LocalTime;
      // 05bc: sipush -23194
      // 05bf: sipush 17091
      // 05c2: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 05c5: invokestatic java/time/format/DateTimeFormatter.ofPattern (Ljava/lang/String;)Ljava/time/format/DateTimeFormatter;
      // 05c8: invokevirtual java/time/LocalTime.format (Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;
      // 05cb: astore 35
      // 05cd: aload 6
      // 05cf: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 05d2: ifnonnull 05e1
      // 05d5: sipush -23186
      // 05d8: sipush 17903
      // 05db: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 05de: goto 061e
      // 05e1: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 05e4: sipush -23217
      // 05e7: sipush -31781
      // 05ea: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 05ed: bipush 3
      // 05ee: anewarray 4
      // 05f1: dup
      // 05f2: bipush 0
      // 05f3: aload 6
      // 05f5: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 05f8: invokevirtual net/minecraft/client/player/LocalPlayer.getX ()D
      // 05fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 05fe: aastore
      // 05ff: dup
      // 0600: bipush 1
      // 0601: aload 6
      // 0603: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0606: invokevirtual net/minecraft/client/player/LocalPlayer.getY ()D
      // 0609: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 060c: aastore
      // 060d: dup
      // 060e: bipush 2
      // 060f: aload 6
      // 0611: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0614: invokevirtual net/minecraft/client/player/LocalPlayer.getZ ()D
      // 0617: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 061a: aastore
      // 061b: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 061e: astore 36
      // 0620: sipush -23179
      // 0623: sipush -16887
      // 0626: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0629: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 062c: aload 36
      // 062e: invokestatic com/larpclient/r8.O (Ljava/lang/String;)I
      // 0631: putfield com/larpclient/ho$g.W I
      // 0634: sipush -23209
      // 0637: sipush 1918
      // 063a: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 063d: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 0640: astore 37
      // 0642: sipush -23212
      // 0645: sipush 12232
      // 0648: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 064b: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 064e: astore 38
      // 0650: aload 37
      // 0652: iload 2
      // 0653: iload 4
      // 0655: aload 3
      // 0656: invokestatic com/larpclient/loader/features/q6/w.V (Lcom/larpclient/ho$g;ZZLcom/larpclient/ho$g;)Z
      // 0659: istore 39
      // 065b: iload 39
      // 065d: iload 5
      // 065f: ifne 0673
      // 0662: ifeq 068f
      // 0665: aload 38
      // 0667: iload 5
      // 0669: ifne 0678
      // 066c: iload 2
      // 066d: iload 4
      // 066f: aload 3
      // 0670: invokestatic com/larpclient/loader/features/q6/w.V (Lcom/larpclient/ho$g;ZZLcom/larpclient/ho$g;)Z
      // 0673: ifeq 068f
      // 0676: aload 38
      // 0678: invokestatic com/larpclient/ho.W (Lcom/larpclient/ho$g;)Z
      // 067b: iload 5
      // 067d: ifne 068c
      // 0680: ifne 068b
      // 0683: invokestatic com/larpclient/ho.B ()Lcom/larpclient/ho$g;
      // 0686: aload 38
      // 0688: if_acmpne 068f
      // 068b: bipush 1
      // 068c: goto 0690
      // 068f: bipush 0
      // 0690: istore 40
      // 0692: aload 0
      // 0693: iload 5
      // 0695: ifne 06bb
      // 0698: getfield com/larpclient/loader/features/q6/w.X J
      // 069b: getstatic com/larpclient/m1.z J
      // 069e: lcmp
      // 069f: ifeq 06ba
      // 06a2: aload 0
      // 06a3: getstatic com/larpclient/m1.z J
      // 06a6: putfield com/larpclient/loader/features/q6/w.X J
      // 06a9: aload 0
      // 06aa: getfield com/larpclient/loader/features/q6/w.s Lcom/larpclient/sk;
      // 06ad: iload 40
      // 06af: ifeq 06b6
      // 06b2: dconst_1
      // 06b3: goto 06b7
      // 06b6: dconst_0
      // 06b7: invokevirtual com/larpclient/sk.r (D)V
      // 06ba: aload 0
      // 06bb: getfield com/larpclient/loader/features/q6/w.s Lcom/larpclient/sk;
      // 06be: iload 40
      // 06c0: ifeq 06c7
      // 06c3: dconst_1
      // 06c4: goto 06c8
      // 06c7: dconst_0
      // 06c8: sipush 220
      // 06cb: invokevirtual com/larpclient/sk.L (DI)D
      // 06ce: dconst_0
      // 06cf: dconst_1
      // 06d0: invokestatic java/lang/Math.clamp (DDD)D
      // 06d3: dstore 41
      // 06d5: iload 39
      // 06d7: iload 5
      // 06d9: ifne 06f5
      // 06dc: invokestatic com/larpclient/ho.U (Z)V
      // 06df: aload 10
      // 06e1: ifnull 0701
      // 06e4: aload 10
      // 06e6: getfield com/larpclient/module/xj.S Lcom/larpclient/module/i;
      // 06e9: sipush -23207
      // 06ec: sipush -3830
      // 06ef: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 06f2: invokevirtual com/larpclient/module/i.b (Ljava/lang/String;)Z
      // 06f5: iload 5
      // 06f7: ifne 06fe
      // 06fa: ifeq 0701
      // 06fd: bipush 1
      // 06fe: goto 0702
      // 0701: bipush 0
      // 0702: istore 43
      // 0704: aconst_null
      // 0705: astore 44
      // 0707: aload 37
      // 0709: aload 33
      // 070b: aload 34
      // 070d: aload 32
      // 070f: aload 35
      // 0711: invokestatic com/larpclient/r8.C (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
      // 0714: aload 36
      // 0716: dload 41
      // 0718: invokestatic com/larpclient/r8.H (ILjava/lang/String;D)I
      // 071b: putfield com/larpclient/ho$g.W I
      // 071e: aload 37
      // 0720: dload 41
      // 0722: invokestatic com/larpclient/r8.t (D)I
      // 0725: putfield com/larpclient/ho$g.R I
      // 0728: iload 13
      // 072a: iload 5
      // 072c: ifne 0735
      // 072f: ifeq 0741
      // 0732: invokestatic com/larpclient/gu.i ()Z
      // 0735: iload 5
      // 0737: ifne 073e
      // 073a: ifeq 0741
      // 073d: bipush 1
      // 073e: goto 0742
      // 0741: bipush 0
      // 0742: istore 45
      // 0744: sipush -23224
      // 0747: new java/util/HashMap
      // 074a: dup
      // 074b: invokespecial java/util/HashMap.<init> ()V
      // 074e: astore 46
      // 0750: sipush -27994
      // 0753: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0756: sipush -23211
      // 0759: sipush 19255
      // 075c: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 075f: sipush -23231
      // 0762: sipush 18174
      // 0765: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0768: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 076b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0770: astore 47
      // 0772: aload 47
      // 0774: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0779: ifeq 07be
      // 077c: aload 47
      // 077e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0783: checkcast java/lang/String
      // 0786: astore 48
      // 0788: iload 5
      // 078a: aload 48
      // 078c: iload 2
      // 078d: invokestatic com/larpclient/p6.O (Ljava/lang/String;Z)Lcom/larpclient/p6$a;
      // 0790: astore 49
      // 0792: aload 46
      // 0794: aload 48
      // 0796: aload 49
      // 0798: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 079b: pop
      // 079c: ifne 07eb
      // 079f: aload 48
      // 07a1: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 07a4: aload 49
      // 07a6: invokevirtual com/larpclient/p6$a.width ()I
      // 07a9: putfield com/larpclient/ho$g.W I
      // 07ac: iload 5
      // 07ae: aload 48
      // 07b0: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 07b3: aload 49
      // 07b5: invokevirtual com/larpclient/p6$a.height ()I
      // 07b8: putfield com/larpclient/ho$g.R I
      // 07bb: ifeq 0772
      // 07be: aload 10
      // 07c0: ifnull 07eb
      // 07c3: sipush -23214
      // 07c6: sipush -22030
      // 07c9: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 07cc: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 07cf: aload 10
      // 07d1: invokestatic com/larpclient/bs.r (Lcom/larpclient/module/xj;)I
      // 07d4: putfield com/larpclient/ho$g.W I
      // 07d7: sipush -23215
      // 07da: sipush 20896
      // 07dd: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 07e0: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 07e3: aload 10
      // 07e5: invokestatic com/larpclient/bs.t (Lcom/larpclient/module/xj;)I
      // 07e8: putfield com/larpclient/ho$g.R I
      // 07eb: iload 2
      // 07ec: invokestatic com/larpclient/p3.F (Z)Lcom/larpclient/p3$a;
      // 07ef: astore 47
      // 07f1: sipush -23220
      // 07f4: iload 2
      // 07f5: invokestatic com/larpclient/p3.g (Z)Lcom/larpclient/p3$a;
      // 07f8: astore 48
      // 07fa: sipush 17564
      // 07fd: iload 2
      // 07fe: invokestatic com/larpclient/p3.w (Z)Lcom/larpclient/p3$a;
      // 0801: astore 49
      // 0803: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0806: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 0809: aload 49
      // 080b: invokevirtual com/larpclient/p3$a.width ()I
      // 080e: putfield com/larpclient/ho$g.W I
      // 0811: sipush -23232
      // 0814: sipush -17764
      // 0817: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 081a: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 081d: aload 49
      // 081f: invokevirtual com/larpclient/p3$a.height ()I
      // 0822: putfield com/larpclient/ho$g.R I
      // 0825: invokestatic com/larpclient/gu.Q ()Ljava/util/List;
      // 0828: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 082d: astore 50
      // 082f: aload 50
      // 0831: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0836: ifeq 0855
      // 0839: aload 50
      // 083b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0840: checkcast com/larpclient/ho$m
      // 0843: astore 51
      // 0845: iload 5
      // 0847: ifne 0880
      // 084a: aload 51
      // 084c: iload 2
      // 084d: invokevirtual com/larpclient/ho$m.R (Z)V
      // 0850: iload 5
      // 0852: ifeq 082f
      // 0855: iload 13
      // 0857: ifeq 0880
      // 085a: aload 6
      // 085c: iload 5
      // 085e: ifne 0869
      // 0861: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0864: ifnull 087c
      // 0867: aload 6
      // 0869: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 086c: invokevirtual net/minecraft/client/player/LocalPlayer.getActiveEffects ()Ljava/util/Collection;
      // 086f: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 0874: iload 5
      // 0876: ifne 087d
      // 0879: ifeq 0880
      // 087c: bipush 1
      // 087d: goto 0881
      // 0880: bipush 0
      // 0881: istore 50
      // 0883: iload 5
      // 0885: ifne 08e3
      // 0888: iload 50
      // 088a: ifeq 0893
      // 088d: bipush 1
      // 088e: invokestatic com/larpclient/p3.g (Z)Lcom/larpclient/p3$a;
      // 0891: astore 48
      // 0893: sipush -23229
      // 0896: sipush 19360
      // 0899: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 089c: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 089f: aload 47
      // 08a1: invokevirtual com/larpclient/p3$a.width ()I
      // 08a4: putfield com/larpclient/ho$g.W I
      // 08a7: sipush -23191
      // 08aa: sipush 28079
      // 08ad: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 08b0: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 08b3: aload 47
      // 08b5: invokevirtual com/larpclient/p3$a.height ()I
      // 08b8: putfield com/larpclient/ho$g.R I
      // 08bb: sipush -23195
      // 08be: sipush 1677
      // 08c1: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 08c4: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 08c7: aload 48
      // 08c9: invokevirtual com/larpclient/p3$a.width ()I
      // 08cc: putfield com/larpclient/ho$g.W I
      // 08cf: sipush -23173
      // 08d2: sipush -4496
      // 08d5: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 08d8: invokestatic com/larpclient/ho.g (Ljava/lang/String;)Lcom/larpclient/ho$g;
      // 08db: aload 48
      // 08dd: invokevirtual com/larpclient/p3$a.height ()I
      // 08e0: putfield com/larpclient/ho$g.R I
      // 08e3: aload 10
      // 08e5: iload 5
      // 08e7: ifne 08ef
      // 08ea: ifnull 0909
      // 08ed: aload 10
      // 08ef: invokevirtual com/larpclient/module/xj.d ()Z
      // 08f2: iload 5
      // 08f4: ifne 08fd
      // 08f7: ifeq 0909
      // 08fa: invokestatic com/larpclient/gu.p ()Z
      // 08fd: iload 5
      // 08ff: ifne 0906
      // 0902: ifne 0909
      // 0905: bipush 1
      // 0906: goto 090a
      // 0909: bipush 0
      // 090a: istore 51
      // 090c: invokestatic com/larpclient/ho.w ()Ljava/util/List;
      // 090f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0914: astore 52
      // 0916: aload 52
      // 0918: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 091d: ifeq 1805
      // 0920: aload 52
      // 0922: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0927: checkcast com/larpclient/ho$g
      // 092a: astore 53
      // 092c: iload 5
      // 092e: aload 53
      // 0930: iload 11
      // 0932: iload 12
      // 0934: invokevirtual com/larpclient/ho$g.T (II)V
      // 0937: ifne 1813
      // 093a: aload 53
      // 093c: iload 11
      // 093e: invokevirtual com/larpclient/ho$g.Q (I)I
      // 0941: istore 54
      // 0943: aload 53
      // 0945: iload 12
      // 0947: invokevirtual com/larpclient/ho$g.s (I)I
      // 094a: istore 55
      // 094c: aload 53
      // 094e: invokestatic com/larpclient/ho.m (Lcom/larpclient/ho$g;)Z
      // 0951: istore 56
      // 0953: iload 2
      // 0954: iload 5
      // 0956: ifne 097b
      // 0959: ifeq 0979
      // 095c: iload 56
      // 095e: iload 4
      // 0960: aload 3
      // 0961: aload 53
      // 0963: if_acmpne 096a
      // 0966: bipush 1
      // 0967: goto 096b
      // 096a: bipush 0
      // 096b: invokestatic com/larpclient/ry.F (ZZZ)Z
      // 096e: iload 5
      // 0970: ifne 0989
      // 0973: ifne 0988
      // 0976: goto 0916
      // 0979: iload 56
      // 097b: iload 5
      // 097d: ifne 0989
      // 0980: ifne 0988
      // 0983: iload 5
      // 0985: ifeq 0916
      // 0988: iload 2
      // 0989: iload 5
      // 098b: ifne 0a07
      // 098e: ifne 0a06
      // 0991: aload 53
      // 0993: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0996: sipush -23218
      // 0999: sipush -7062
      // 099c: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 099f: iload 5
      // 09a1: ifne 09e1
      // 09a4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 09a7: ifeq 09d3
      // 09aa: aload 22
      // 09ac: iload 5
      // 09ae: ifne 09c8
      // 09b1: ifnonnull 09c6
      // 09b4: aload 14
      // 09b6: invokeinterface java/util/List.isEmpty ()Z 1
      // 09bb: iload 5
      // 09bd: ifne 09e4
      // 09c0: ifeq 09d3
      // 09c3: goto 0916
      // 09c6: aload 22
      // 09c8: invokevirtual com/larpclient/gm$c.empty ()Z
      // 09cb: iload 5
      // 09cd: ifne 09e4
      // 09d0: ifne 0916
      // 09d3: aload 53
      // 09d5: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 09d8: sipush -23201
      // 09db: sipush 22945
      // 09de: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 09e1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 09e4: iload 5
      // 09e6: ifne 0a07
      // 09e9: ifeq 0a06
      // 09ec: aload 23
      // 09ee: invokestatic com/larpclient/ho.z (Ljava/util/List;)Z
      // 09f1: iload 5
      // 09f3: ifne 0a07
      // 09f6: ifne 0a06
      // 09f9: iload 30
      // 09fb: iload 5
      // 09fd: ifne 0a07
      // 0a00: ifne 0a06
      // 0a03: goto 0916
      // 0a06: iload 2
      // 0a07: iload 5
      // 0a09: ifne 0a4c
      // 0a0c: ifne 0a4b
      // 0a0f: iload 13
      // 0a11: iload 5
      // 0a13: ifne 0a4c
      // 0a16: ifne 0a4b
      // 0a19: aload 46
      // 0a1b: aload 53
      // 0a1d: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0a20: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 0a23: iload 5
      // 0a25: ifne 0a4c
      // 0a28: ifeq 0a4b
      // 0a2b: aload 53
      // 0a2d: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0a30: aload 46
      // 0a32: aload 53
      // 0a34: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0a37: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0a3a: checkcast com/larpclient/p6$a
      // 0a3d: invokestatic com/larpclient/p6.y (Ljava/lang/String;Lcom/larpclient/p6$a;)Z
      // 0a40: iload 5
      // 0a42: ifne 0a4c
      // 0a45: ifne 0a4b
      // 0a48: goto 0916
      // 0a4b: iload 2
      // 0a4c: iload 5
      // 0a4e: ifne 0a9d
      // 0a51: ifne 0a9c
      // 0a54: iload 50
      // 0a56: iload 5
      // 0a58: ifne 0a9d
      // 0a5b: ifne 0a9c
      // 0a5e: aload 53
      // 0a60: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0a63: sipush -23173
      // 0a66: sipush -4496
      // 0a69: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0a6c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0a6f: iload 5
      // 0a71: ifne 0a9d
      // 0a74: ifeq 0a9c
      // 0a77: aload 6
      // 0a79: iload 5
      // 0a7b: ifne 0a86
      // 0a7e: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0a81: ifnull 0916
      // 0a84: aload 6
      // 0a86: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0a89: invokevirtual net/minecraft/client/player/LocalPlayer.getActiveEffects ()Ljava/util/Collection;
      // 0a8c: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 0a91: iload 5
      // 0a93: ifne 0a9d
      // 0a96: ifeq 0a9c
      // 0a99: goto 0916
      // 0a9c: iload 2
      // 0a9d: iload 5
      // 0a9f: ifne 0abb
      // 0aa2: ifne 0aba
      // 0aa5: iload 13
      // 0aa7: iload 5
      // 0aa9: ifne 0ab2
      // 0aac: ifeq 0abe
      // 0aaf: invokestatic com/larpclient/gu.k ()Z
      // 0ab2: iload 5
      // 0ab4: ifne 0abb
      // 0ab7: ifne 0abe
      // 0aba: bipush 1
      // 0abb: goto 0abf
      // 0abe: bipush 0
      // 0abf: istore 57
      // 0ac1: iload 2
      // 0ac2: iload 5
      // 0ac4: ifne 0b0c
      // 0ac7: ifne 0afb
      // 0aca: aload 53
      // 0acc: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0acf: iload 5
      // 0ad1: ifne 0b00
      // 0ad4: sipush -23185
      // 0ad7: sipush 7216
      // 0ada: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0add: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ae0: ifeq 0afb
      // 0ae3: iload 57
      // 0ae5: iload 5
      // 0ae7: ifne 0b0c
      // 0aea: ifne 0afb
      // 0aed: invokestatic com/larpclient/gu.k ()Z
      // 0af0: iload 5
      // 0af2: ifne 0b0c
      // 0af5: ifne 0afb
      // 0af8: goto 0916
      // 0afb: aload 53
      // 0afd: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0b00: sipush -23192
      // 0b03: sipush -1307
      // 0b06: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0b09: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b0c: iload 5
      // 0b0e: ifne 0b2e
      // 0b11: ifne 0b2d
      // 0b14: aload 53
      // 0b16: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0b19: sipush -23205
      // 0b1c: sipush -21541
      // 0b1f: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0b22: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b25: iload 5
      // 0b27: ifne 0b2e
      // 0b2a: ifeq 0b31
      // 0b2d: bipush 1
      // 0b2e: goto 0b32
      // 0b31: bipush 0
      // 0b32: istore 58
      // 0b34: iload 58
      // 0b36: iload 5
      // 0b38: ifne 0b3f
      // 0b3b: ifeq 0b45
      // 0b3e: iload 2
      // 0b3f: ifne 0b45
      // 0b42: goto 0916
      // 0b45: aload 53
      // 0b47: iload 5
      // 0b49: ifne 0b8d
      // 0b4c: aload 38
      // 0b4e: if_acmpne 0b8b
      // 0b51: iload 40
      // 0b53: iload 5
      // 0b55: ifne 0b97
      // 0b58: ifeq 0b8b
      // 0b5b: aload 44
      // 0b5d: ifnull 0916
      // 0b60: iload 2
      // 0b61: iload 5
      // 0b63: ifne 0b79
      // 0b66: ifeq 0b7f
      // 0b69: aload 7
      // 0b6b: new com/larpclient/ho$e
      // 0b6e: dup
      // 0b6f: aload 53
      // 0b71: aload 44
      // 0b73: invokespecial com/larpclient/ho$e.<init> (Lcom/larpclient/ho$g;Lcom/larpclient/ry$h;)V
      // 0b76: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 0b79: pop
      // 0b7a: iload 5
      // 0b7c: ifeq 0916
      // 0b7f: aload 53
      // 0b81: aload 44
      // 0b83: invokestatic com/larpclient/ho.A (Lcom/larpclient/ho$g;Lcom/larpclient/ry$h;)V
      // 0b86: iload 5
      // 0b88: ifeq 0916
      // 0b8b: aload 53
      // 0b8d: aload 1
      // 0b8e: iload 54
      // 0b90: iload 55
      // 0b92: invokevirtual com/larpclient/ho$g.t (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 0b95: iload 51
      // 0b97: invokestatic com/larpclient/hm.x (Z)Lcom/larpclient/hm$d;
      // 0b9a: astore 59
      // 0b9c: aload 53
      // 0b9e: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0ba1: astore 60
      // 0ba3: bipush -1
      // 0ba4: istore 61
      // 0ba6: aload 60
      // 0ba8: invokevirtual java/lang/String.hashCode ()I
      // 0bab: iload 5
      // 0bad: ifne 0ebf
      // 0bb0: lookupswitch 781 20 -2020599460 232 -1833928446 693 -1367569419 724 -1206091904 538 -1179387371 262 -892495469 202 -880905839 631 -213424028 383 3237038 569 93086015 755 103900799 445 106669752 507 109641799 414 230944667 476 250472040 172 503572695 662 1123654140 292 1227433863 600 1272354024 322 1397962786 352
      // 0c5c: aload 60
      // 0c5e: sipush -23213
      // 0c61: sipush 799
      // 0c64: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0c67: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c6a: iload 5
      // 0c6c: ifne 0ebf
      // 0c6f: ifeq 0ebd
      // 0c72: bipush 0
      // 0c73: istore 61
      // 0c75: iload 5
      // 0c77: ifeq 0ebd
      // 0c7a: aload 60
      // 0c7c: sipush -23200
      // 0c7f: sipush -29660
      // 0c82: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0c85: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c88: iload 5
      // 0c8a: ifne 0ebf
      // 0c8d: ifeq 0ebd
      // 0c90: bipush 1
      // 0c91: istore 61
      // 0c93: iload 5
      // 0c95: ifeq 0ebd
      // 0c98: aload 60
      // 0c9a: sipush -23202
      // 0c9d: sipush -21891
      // 0ca0: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0ca3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ca6: iload 5
      // 0ca8: ifne 0ebf
      // 0cab: ifeq 0ebd
      // 0cae: bipush 2
      // 0caf: istore 61
      // 0cb1: iload 5
      // 0cb3: ifeq 0ebd
      // 0cb6: aload 60
      // 0cb8: sipush -23184
      // 0cbb: sipush -18862
      // 0cbe: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0cc1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0cc4: iload 5
      // 0cc6: ifne 0ebf
      // 0cc9: ifeq 0ebd
      // 0ccc: bipush 3
      // 0ccd: istore 61
      // 0ccf: iload 5
      // 0cd1: ifeq 0ebd
      // 0cd4: aload 60
      // 0cd6: sipush -23215
      // 0cd9: sipush 20896
      // 0cdc: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0cdf: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ce2: iload 5
      // 0ce4: ifne 0ebf
      // 0ce7: ifeq 0ebd
      // 0cea: bipush 4
      // 0ceb: istore 61
      // 0ced: iload 5
      // 0cef: ifeq 0ebd
      // 0cf2: aload 60
      // 0cf4: sipush -23188
      // 0cf7: sipush 5132
      // 0cfa: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0cfd: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d00: iload 5
      // 0d02: ifne 0ebf
      // 0d05: ifeq 0ebd
      // 0d08: bipush 5
      // 0d09: istore 61
      // 0d0b: iload 5
      // 0d0d: ifeq 0ebd
      // 0d10: aload 60
      // 0d12: sipush -23219
      // 0d15: sipush -2405
      // 0d18: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0d1b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d1e: iload 5
      // 0d20: ifne 0ebf
      // 0d23: ifeq 0ebd
      // 0d26: bipush 6
      // 0d28: istore 61
      // 0d2a: iload 5
      // 0d2c: ifeq 0ebd
      // 0d2f: aload 60
      // 0d31: sipush -23177
      // 0d34: sipush -13713
      // 0d37: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0d3a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d3d: iload 5
      // 0d3f: ifne 0ebf
      // 0d42: ifeq 0ebd
      // 0d45: bipush 7
      // 0d47: istore 61
      // 0d49: iload 5
      // 0d4b: ifeq 0ebd
      // 0d4e: aload 60
      // 0d50: sipush -23196
      // 0d53: sipush 25582
      // 0d56: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0d59: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d5c: iload 5
      // 0d5e: ifne 0ebf
      // 0d61: ifeq 0ebd
      // 0d64: bipush 8
      // 0d66: istore 61
      // 0d68: iload 5
      // 0d6a: ifeq 0ebd
      // 0d6d: aload 60
      // 0d6f: sipush -23226
      // 0d72: sipush 20719
      // 0d75: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0d78: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d7b: iload 5
      // 0d7d: ifne 0ebf
      // 0d80: ifeq 0ebd
      // 0d83: bipush 9
      // 0d85: istore 61
      // 0d87: iload 5
      // 0d89: ifeq 0ebd
      // 0d8c: aload 60
      // 0d8e: sipush -23230
      // 0d91: sipush 26933
      // 0d94: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0d97: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d9a: iload 5
      // 0d9c: ifne 0ebf
      // 0d9f: ifeq 0ebd
      // 0da2: bipush 10
      // 0da4: istore 61
      // 0da6: iload 5
      // 0da8: ifeq 0ebd
      // 0dab: aload 60
      // 0dad: sipush -23190
      // 0db0: sipush -2779
      // 0db3: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0db6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0db9: iload 5
      // 0dbb: ifne 0ebf
      // 0dbe: ifeq 0ebd
      // 0dc1: bipush 11
      // 0dc3: istore 61
      // 0dc5: iload 5
      // 0dc7: ifeq 0ebd
      // 0dca: aload 60
      // 0dcc: sipush -23206
      // 0dcf: sipush 12577
      // 0dd2: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0dd5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0dd8: iload 5
      // 0dda: ifne 0ebf
      // 0ddd: ifeq 0ebd
      // 0de0: bipush 12
      // 0de2: istore 61
      // 0de4: iload 5
      // 0de6: ifeq 0ebd
      // 0de9: aload 60
      // 0deb: sipush -23212
      // 0dee: sipush 12232
      // 0df1: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0df4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0df7: iload 5
      // 0df9: ifne 0ebf
      // 0dfc: ifeq 0ebd
      // 0dff: bipush 13
      // 0e01: istore 61
      // 0e03: iload 5
      // 0e05: ifeq 0ebd
      // 0e08: aload 60
      // 0e0a: sipush -23218
      // 0e0d: sipush -7062
      // 0e10: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0e13: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0e16: iload 5
      // 0e18: ifne 0ebf
      // 0e1b: ifeq 0ebd
      // 0e1e: bipush 14
      // 0e20: istore 61
      // 0e22: iload 5
      // 0e24: ifeq 0ebd
      // 0e27: aload 60
      // 0e29: sipush -23193
      // 0e2c: sipush 29343
      // 0e2f: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0e32: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0e35: iload 5
      // 0e37: ifne 0ebf
      // 0e3a: ifeq 0ebd
      // 0e3d: bipush 15
      // 0e3f: istore 61
      // 0e41: iload 5
      // 0e43: ifeq 0ebd
      // 0e46: aload 60
      // 0e48: sipush -23191
      // 0e4b: sipush 28079
      // 0e4e: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0e51: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0e54: iload 5
      // 0e56: ifne 0ebf
      // 0e59: ifeq 0ebd
      // 0e5c: bipush 16
      // 0e5e: istore 61
      // 0e60: iload 5
      // 0e62: ifeq 0ebd
      // 0e65: aload 60
      // 0e67: sipush -23173
      // 0e6a: sipush -4496
      // 0e6d: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0e70: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0e73: iload 5
      // 0e75: ifne 0ebf
      // 0e78: ifeq 0ebd
      // 0e7b: bipush 17
      // 0e7d: istore 61
      // 0e7f: iload 5
      // 0e81: ifeq 0ebd
      // 0e84: aload 60
      // 0e86: sipush -23232
      // 0e89: sipush -17764
      // 0e8c: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0e8f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0e92: iload 5
      // 0e94: ifne 0ebf
      // 0e97: ifeq 0ebd
      // 0e9a: bipush 18
      // 0e9c: istore 61
      // 0e9e: iload 5
      // 0ea0: ifeq 0ebd
      // 0ea3: aload 60
      // 0ea5: sipush -23201
      // 0ea8: sipush 22945
      // 0eab: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 0eae: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0eb1: iload 5
      // 0eb3: ifne 0ebf
      // 0eb6: ifeq 0ebd
      // 0eb9: bipush 19
      // 0ebb: istore 61
      // 0ebd: iload 61
      // 0ebf: tableswitch 2093 0 19 93 93 93 125 145 182 195 224 405 423 423 423 423 539 592 1011 1048 1048 1048 1295
      // 0f1c: aload 1
      // 0f1d: aload 53
      // 0f1f: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0f22: aload 46
      // 0f24: aload 53
      // 0f26: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0f29: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0f2c: checkcast com/larpclient/p6$a
      // 0f2f: iload 54
      // 0f31: iload 55
      // 0f33: iload 2
      // 0f34: invokestatic com/larpclient/p6.b (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;Lcom/larpclient/p6$a;IIZ)V
      // 0f37: iload 5
      // 0f39: ifeq 16ec
      // 0f3c: aload 1
      // 0f3d: iload 54
      // 0f3f: iload 55
      // 0f41: aload 53
      // 0f43: getfield com/larpclient/ho$g.W I
      // 0f46: iload 57
      // 0f48: invokestatic com/larpclient/gu.C (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIZ)V
      // 0f4b: iload 5
      // 0f4d: ifeq 16ec
      // 0f50: aload 10
      // 0f52: ifnonnull 0f65
      // 0f55: aload 59
      // 0f57: invokevirtual com/larpclient/hm$d.close ()V
      // 0f5a: iload 5
      // 0f5c: aload 53
      // 0f5e: aload 1
      // 0f5f: invokevirtual com/larpclient/ho$g.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 0f62: ifeq 0916
      // 0f65: aload 1
      // 0f66: aload 10
      // 0f68: iload 54
      // 0f6a: iload 55
      // 0f6c: iload 2
      // 0f6d: invokestatic com/larpclient/bs.i (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lcom/larpclient/module/xj;IIZ)V
      // 0f70: iload 5
      // 0f72: ifeq 16ec
      // 0f75: aload 1
      // 0f76: iload 54
      // 0f78: iload 55
      // 0f7a: invokestatic com/larpclient/gu.S (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 0f7d: iload 5
      // 0f7f: ifeq 16ec
      // 0f82: aload 1
      // 0f83: iload 54
      // 0f85: aload 53
      // 0f87: getfield com/larpclient/ho$g.W I
      // 0f8a: bipush 2
      // 0f8b: idiv
      // 0f8c: iadd
      // 0f8d: iload 55
      // 0f8f: aload 53
      // 0f91: getfield com/larpclient/ho$g.R I
      // 0f94: bipush 2
      // 0f95: idiv
      // 0f96: iadd
      // 0f97: invokestatic com/larpclient/gu.o (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 0f9a: iload 5
      // 0f9c: ifeq 16ec
      // 0f9f: iload 2
      // 0fa0: iload 5
      // 0fa2: ifne 0fe5
      // 0fa5: ifne 0fc5
      // 0fa8: aload 10
      // 0faa: invokevirtual com/larpclient/module/xj.m ()Z
      // 0fad: iload 5
      // 0faf: ifne 0fe5
      // 0fb2: ifne 0fc5
      // 0fb5: aload 59
      // 0fb7: invokevirtual com/larpclient/hm$d.close ()V
      // 0fba: iload 5
      // 0fbc: aload 53
      // 0fbe: aload 1
      // 0fbf: invokevirtual com/larpclient/ho$g.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 0fc2: ifeq 0916
      // 0fc5: aload 1
      // 0fc6: iload 54
      // 0fc8: iload 55
      // 0fca: aload 53
      // 0fcc: getfield com/larpclient/ho$g.W I
      // 0fcf: aload 33
      // 0fd1: aload 34
      // 0fd3: aload 32
      // 0fd5: aload 35
      // 0fd7: aload 36
      // 0fd9: dload 41
      // 0fdb: invokestatic com/larpclient/r8.y (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V
      // 0fde: iload 5
      // 0fe0: ifne 16f7
      // 0fe3: iload 40
      // 0fe5: ifeq 16ec
      // 0fe8: iload 54
      // 0fea: iload 55
      // 0fec: aload 53
      // 0fee: getfield com/larpclient/ho$g.W I
      // 0ff1: iload 43
      // 0ff3: aload 36
      // 0ff5: invokestatic com/larpclient/r8.R (IIIZLjava/lang/String;)Lcom/larpclient/ry$h;
      // 0ff8: astore 62
      // 0ffa: iload 5
      // 0ffc: new com/larpclient/ry$h
      // 0fff: dup
      // 1000: iload 54
      // 1002: aload 62
      // 1004: invokevirtual com/larpclient/ry$h.x ()I
      // 1007: iload 54
      // 1009: isub
      // 100a: i2d
      // 100b: aload 53
      // 100d: invokevirtual com/larpclient/ho$g.L ()D
      // 1010: dmul
      // 1011: invokestatic java/lang/Math.floor (D)D
      // 1014: d2i
      // 1015: iadd
      // 1016: iload 55
      // 1018: aload 62
      // 101a: invokevirtual com/larpclient/ry$h.y ()I
      // 101d: iload 55
      // 101f: isub
      // 1020: i2d
      // 1021: aload 53
      // 1023: invokevirtual com/larpclient/ho$g.L ()D
      // 1026: dmul
      // 1027: invokestatic java/lang/Math.floor (D)D
      // 102a: d2i
      // 102b: iadd
      // 102c: aload 62
      // 102e: invokevirtual com/larpclient/ry$h.width ()I
      // 1031: i2d
      // 1032: aload 53
      // 1034: invokevirtual com/larpclient/ho$g.L ()D
      // 1037: dmul
      // 1038: invokestatic java/lang/Math.ceil (D)D
      // 103b: d2i
      // 103c: aload 62
      // 103e: invokevirtual com/larpclient/ry$h.height ()I
      // 1041: i2d
      // 1042: aload 53
      // 1044: invokevirtual com/larpclient/ho$g.L ()D
      // 1047: dmul
      // 1048: invokestatic java/lang/Math.ceil (D)D
      // 104b: d2i
      // 104c: invokespecial com/larpclient/ry$h.<init> (IIII)V
      // 104f: astore 44
      // 1051: ifeq 16ec
      // 1054: aload 1
      // 1055: iload 54
      // 1057: iload 55
      // 1059: aload 0
      // 105a: getfield com/larpclient/loader/features/q6/w.Y Lcom/larpclient/rf;
      // 105d: iload 2
      // 105e: invokestatic com/larpclient/r8.n (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IILcom/larpclient/rf;Z)V
      // 1061: iload 5
      // 1063: ifeq 16ec
      // 1066: aload 53
      // 1068: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 106b: invokestatic com/larpclient/ho.X (Ljava/lang/String;)Lcom/larpclient/ho$m;
      // 106e: astore 62
      // 1070: iload 5
      // 1072: ifne 10d5
      // 1075: aload 62
      // 1077: getfield com/larpclient/ho$m.Z Lcom/larpclient/hu$g;
      // 107a: ifnonnull 108d
      // 107d: aload 59
      // 107f: invokevirtual com/larpclient/hm$d.close ()V
      // 1082: iload 5
      // 1084: aload 53
      // 1086: aload 1
      // 1087: invokevirtual com/larpclient/ho$g.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 108a: ifeq 0916
      // 108d: aload 1
      // 108e: iload 54
      // 1090: iload 55
      // 1092: aload 53
      // 1094: getfield com/larpclient/ho$g.W I
      // 1097: aload 62
      // 1099: getfield com/larpclient/ho$m.u Ljava/lang/String;
      // 109c: sipush -23180
      // 109f: sipush -22765
      // 10a2: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 10a5: aload 62
      // 10a7: getfield com/larpclient/ho$m.Z Lcom/larpclient/hu$g;
      // 10aa: invokevirtual com/larpclient/hu$g.headline ()Ljava/lang/String;
      // 10ad: aload 62
      // 10af: getfield com/larpclient/ho$m.Z Lcom/larpclient/hu$g;
      // 10b2: invokevirtual com/larpclient/hu$g.value ()Ljava/lang/String;
      // 10b5: aload 62
      // 10b7: getfield com/larpclient/ho$m.Z Lcom/larpclient/hu$g;
      // 10ba: invokevirtual com/larpclient/hu$g.action ()Ljava/lang/String;
      // 10bd: aload 62
      // 10bf: getfield com/larpclient/ho$m.Z Lcom/larpclient/hu$g;
      // 10c2: invokevirtual com/larpclient/hu$g.time ()Ljava/lang/String;
      // 10c5: aload 62
      // 10c7: getfield com/larpclient/ho$m.b D
      // 10ca: aload 62
      // 10cc: getfield com/larpclient/ho$m.Z Lcom/larpclient/hu$g;
      // 10cf: invokevirtual com/larpclient/hu$g.alert ()Z
      // 10d2: invokestatic com/larpclient/p3.g (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZ)V
      // 10d5: iload 5
      // 10d7: ifeq 16ec
      // 10da: iload 2
      // 10db: iload 5
      // 10dd: ifne 10e8
      // 10e0: ifne 10fb
      // 10e3: aload 10
      // 10e5: invokevirtual com/larpclient/module/xj.e ()Z
      // 10e8: ifne 10fb
      // 10eb: aload 59
      // 10ed: invokevirtual com/larpclient/hm$d.close ()V
      // 10f0: iload 5
      // 10f2: aload 53
      // 10f4: aload 1
      // 10f5: invokevirtual com/larpclient/ho$g.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 10f8: ifeq 0916
      // 10fb: aload 1
      // 10fc: iload 54
      // 10fe: iload 55
      // 1100: aload 53
      // 1102: getfield com/larpclient/ho$g.W I
      // 1105: aload 36
      // 1107: invokestatic com/larpclient/r8.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIILjava/lang/String;)V
      // 110a: iload 5
      // 110c: ifeq 16ec
      // 110f: iload 2
      // 1110: iload 5
      // 1112: ifne 111d
      // 1115: ifne 1130
      // 1118: aload 10
      // 111a: invokevirtual com/larpclient/module/xj.R ()Z
      // 111d: ifne 1130
      // 1120: aload 59
      // 1122: invokevirtual com/larpclient/hm$d.close ()V
      // 1125: iload 5
      // 1127: aload 53
      // 1129: aload 1
      // 112a: invokevirtual com/larpclient/ho$g.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 112d: ifeq 0916
      // 1130: aload 22
      // 1132: ifnull 115b
      // 1135: aload 1
      // 1136: aload 22
      // 1138: iload 54
      // 113a: iload 55
      // 113c: invokestatic com/larpclient/gm.E (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lcom/larpclient/gm$c;II)V
      // 113f: iload 2
      // 1140: iload 5
      // 1142: ifne 127e
      // 1145: ifne 127d
      // 1148: aload 53
      // 114a: aload 53
      // 114c: iload 11
      // 114e: iload 12
      // 1150: invokevirtual com/larpclient/ho$g.k (II)Lcom/larpclient/ry$h;
      // 1153: invokestatic com/larpclient/ho.A (Lcom/larpclient/ho$g;Lcom/larpclient/ry$h;)V
      // 1156: iload 5
      // 1158: ifeq 127d
      // 115b: bipush 0
      // 115c: istore 62
      // 115e: iload 62
      // 1160: aload 14
      // 1162: invokeinterface java/util/List.size ()I 1
      // 1167: if_icmpge 127d
      // 116a: aload 14
      // 116c: iload 62
      // 116e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1173: checkcast com/larpclient/g1$n
      // 1176: invokevirtual com/larpclient/g1$n.name ()Ljava/lang/String;
      // 1179: astore 63
      // 117b: iload 62
      // 117d: iload 19
      // 117f: idiv
      // 1180: iload 5
      // 1182: ifne 127e
      // 1185: istore 64
      // 1187: iload 62
      // 1189: iload 19
      // 118b: irem
      // 118c: istore 65
      // 118e: iload 54
      // 1190: iload 5
      // 1192: ifne 11a5
      // 1195: aload 53
      // 1197: invokevirtual com/larpclient/ho$g.v ()I
      // 119a: bipush 2
      // 119b: idiv
      // 119c: iadd
      // 119d: iload 11
      // 119f: bipush 2
      // 11a0: idiv
      // 11a1: if_icmple 11a8
      // 11a4: bipush 1
      // 11a5: goto 11a9
      // 11a8: bipush 0
      // 11a9: istore 66
      // 11ab: iload 66
      // 11ad: iload 5
      // 11af: ifne 11d4
      // 11b2: ifeq 11c9
      // 11b5: iload 54
      // 11b7: aload 53
      // 11b9: getfield com/larpclient/ho$g.W I
      // 11bc: iadd
      // 11bd: iload 64
      // 11bf: iload 21
      // 11c1: bipush 8
      // 11c3: iadd
      // 11c4: imul
      // 11c5: isub
      // 11c6: goto 11e7
      // 11c9: iload 54
      // 11cb: iload 64
      // 11cd: iload 21
      // 11cf: bipush 8
      // 11d1: iadd
      // 11d2: imul
      // 11d3: iadd
      // 11d4: aload 14
      // 11d6: iload 62
      // 11d8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 11dd: checkcast com/larpclient/g1$n
      // 11e0: invokevirtual com/larpclient/g1$n.width ()I
      // 11e3: invokestatic com/larpclient/r8.u (I)I
      // 11e6: iadd
      // 11e7: istore 67
      // 11e9: iload 5
      // 11eb: aload 14
      // 11ed: iload 62
      // 11ef: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 11f4: checkcast com/larpclient/g1$n
      // 11f7: invokevirtual com/larpclient/g1$n.width ()I
      // 11fa: istore 68
      // 11fc: iload 68
      // 11fe: invokestatic com/larpclient/r8.u (I)I
      // 1201: istore 69
      // 1203: iload 67
      // 1205: iload 69
      // 1207: isub
      // 1208: istore 70
      // 120a: iload 55
      // 120c: iload 65
      // 120e: bipush 17
      // 1210: imul
      // 1211: iadd
      // 1212: istore 71
      // 1214: ifne 1278
      // 1217: aload 1
      // 1218: aload 63
      // 121a: iload 68
      // 121c: iload 67
      // 121e: iload 71
      // 1220: iload 66
      // 1222: invokestatic com/larpclient/r8.r (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIIZ)V
      // 1225: iload 2
      // 1226: ifne 1275
      // 1229: aload 53
      // 122b: new com/larpclient/ry$h
      // 122e: dup
      // 122f: iload 54
      // 1231: iload 70
      // 1233: iload 54
      // 1235: isub
      // 1236: i2d
      // 1237: aload 53
      // 1239: invokevirtual com/larpclient/ho$g.L ()D
      // 123c: dmul
      // 123d: invokestatic java/lang/Math.floor (D)D
      // 1240: d2i
      // 1241: iadd
      // 1242: iload 55
      // 1244: iload 71
      // 1246: iload 55
      // 1248: isub
      // 1249: i2d
      // 124a: aload 53
      // 124c: invokevirtual com/larpclient/ho$g.L ()D
      // 124f: dmul
      // 1250: invokestatic java/lang/Math.floor (D)D
      // 1253: d2i
      // 1254: iadd
      // 1255: iload 69
      // 1257: i2d
      // 1258: aload 53
      // 125a: invokevirtual com/larpclient/ho$g.L ()D
      // 125d: dmul
      // 125e: invokestatic java/lang/Math.ceil (D)D
      // 1261: d2i
      // 1262: ldc2_w 17.0
      // 1265: aload 53
      // 1267: invokevirtual com/larpclient/ho$g.L ()D
      // 126a: dmul
      // 126b: invokestatic java/lang/Math.ceil (D)D
      // 126e: d2i
      // 126f: invokespecial com/larpclient/ry$h.<init> (IIII)V
      // 1272: invokestatic com/larpclient/ho.A (Lcom/larpclient/ho$g;Lcom/larpclient/ry$h;)V
      // 1275: iinc 62 1
      // 1278: iload 5
      // 127a: ifeq 115e
      // 127d: iload 2
      // 127e: iload 5
      // 1280: ifne 128d
      // 1283: ifeq 16ec
      // 1286: aload 14
      // 1288: invokeinterface java/util/List.isEmpty ()Z 1
      // 128d: ifeq 16ec
      // 1290: aload 22
      // 1292: ifnonnull 16ec
      // 1295: aload 1
      // 1296: sipush -23228
      // 1299: sipush -14045
      // 129c: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 129f: iload 54
      // 12a1: bipush 4
      // 12a2: iadd
      // 12a3: iload 55
      // 12a5: bipush 5
      // 12a6: iadd
      // 12a7: getstatic com/larpclient/mk.D I
      // 12aa: invokestatic com/larpclient/ri.G (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 12ad: iload 5
      // 12af: ifeq 16ec
      // 12b2: aload 1
      // 12b3: iload 54
      // 12b5: iload 55
      // 12b7: iload 2
      // 12b8: iload 5
      // 12ba: ifne 12cb
      // 12bd: ifne 12ca
      // 12c0: iload 45
      // 12c2: iload 5
      // 12c4: ifne 12cb
      // 12c7: ifeq 12ce
      // 12ca: bipush 1
      // 12cb: goto 12cf
      // 12ce: bipush 0
      // 12cf: invokestatic com/larpclient/gu.w (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIZ)V
      // 12d2: iload 5
      // 12d4: ifeq 16ec
      // 12d7: aload 53
      // 12d9: iload 5
      // 12db: ifne 12f7
      // 12de: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 12e1: sipush -23191
      // 12e4: sipush 28079
      // 12e7: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 12ea: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 12ed: ifeq 12f5
      // 12f0: aload 47
      // 12f2: goto 1310
      // 12f5: aload 53
      // 12f7: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 12fa: sipush -23232
      // 12fd: sipush -17764
      // 1300: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 1303: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1306: ifeq 130e
      // 1309: aload 49
      // 130b: goto 1310
      // 130e: aload 48
      // 1310: astore 62
      // 1312: iload 54
      // 1314: iload 5
      // 1316: ifne 1329
      // 1319: aload 53
      // 131b: invokevirtual com/larpclient/ho$g.v ()I
      // 131e: bipush 2
      // 131f: idiv
      // 1320: iadd
      // 1321: iload 11
      // 1323: bipush 2
      // 1324: idiv
      // 1325: if_icmple 132c
      // 1328: bipush 1
      // 1329: goto 132d
      // 132c: bipush 0
      // 132d: istore 63
      // 132f: aload 1
      // 1330: aload 62
      // 1332: iload 54
      // 1334: iload 55
      // 1336: iload 63
      // 1338: invokestatic com/larpclient/p3.t (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lcom/larpclient/p3$a;IIZ)V
      // 133b: iload 2
      // 133c: ifne 13c9
      // 133f: aload 62
      // 1341: iload 54
      // 1343: iload 55
      // 1345: iload 63
      // 1347: invokestatic com/larpclient/p3.l (Lcom/larpclient/p3$a;IIZ)Ljava/util/List;
      // 134a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 134f: astore 64
      // 1351: aload 64
      // 1353: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1358: ifeq 13c9
      // 135b: aload 64
      // 135d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1362: checkcast com/larpclient/ry$h
      // 1365: astore 65
      // 1367: iload 5
      // 1369: ifne 16f7
      // 136c: aload 53
      // 136e: new com/larpclient/ry$h
      // 1371: dup
      // 1372: iload 54
      // 1374: aload 65
      // 1376: invokevirtual com/larpclient/ry$h.x ()I
      // 1379: iload 54
      // 137b: isub
      // 137c: i2d
      // 137d: aload 53
      // 137f: invokevirtual com/larpclient/ho$g.L ()D
      // 1382: dmul
      // 1383: invokestatic java/lang/Math.floor (D)D
      // 1386: d2i
      // 1387: iadd
      // 1388: iload 55
      // 138a: aload 65
      // 138c: invokevirtual com/larpclient/ry$h.y ()I
      // 138f: iload 55
      // 1391: isub
      // 1392: i2d
      // 1393: aload 53
      // 1395: invokevirtual com/larpclient/ho$g.L ()D
      // 1398: dmul
      // 1399: invokestatic java/lang/Math.floor (D)D
      // 139c: d2i
      // 139d: iadd
      // 139e: aload 65
      // 13a0: invokevirtual com/larpclient/ry$h.width ()I
      // 13a3: i2d
      // 13a4: aload 53
      // 13a6: invokevirtual com/larpclient/ho$g.L ()D
      // 13a9: dmul
      // 13aa: invokestatic java/lang/Math.ceil (D)D
      // 13ad: d2i
      // 13ae: aload 65
      // 13b0: invokevirtual com/larpclient/ry$h.height ()I
      // 13b3: i2d
      // 13b4: aload 53
      // 13b6: invokevirtual com/larpclient/ho$g.L ()D
      // 13b9: dmul
      // 13ba: invokestatic java/lang/Math.ceil (D)D
      // 13bd: d2i
      // 13be: invokespecial com/larpclient/ry$h.<init> (IIII)V
      // 13c1: invokestatic com/larpclient/ho.A (Lcom/larpclient/ho$g;Lcom/larpclient/ry$h;)V
      // 13c4: iload 5
      // 13c6: ifeq 1351
      // 13c9: iload 5
      // 13cb: ifeq 16ec
      // 13ce: iload 2
      // 13cf: iload 5
      // 13d1: ifne 1402
      // 13d4: ifne 13f4
      // 13d7: aload 10
      // 13d9: iload 5
      // 13db: ifne 13fc
      // 13de: invokevirtual com/larpclient/module/xj.r ()Z
      // 13e1: ifne 13f4
      // 13e4: aload 59
      // 13e6: invokevirtual com/larpclient/hm$d.close ()V
      // 13e9: iload 5
      // 13eb: aload 53
      // 13ed: aload 1
      // 13ee: invokevirtual com/larpclient/ho$g.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 13f1: ifeq 0916
      // 13f4: aload 10
      // 13f6: getfield com/larpclient/module/xj.c Lcom/larpclient/module/q;
      // 13f9: invokevirtual com/larpclient/module/q.getValue ()Ljava/lang/Object;
      // 13fc: checkcast java/lang/Boolean
      // 13ff: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1402: iload 5
      // 1404: ifne 1484
      // 1407: ifeq 1483
      // 140a: aload 23
      // 140c: invokestatic com/larpclient/ho.z (Ljava/util/List;)Z
      // 140f: iload 5
      // 1411: ifne 1419
      // 1414: ifne 1421
      // 1417: iload 30
      // 1419: iload 5
      // 141b: ifne 1484
      // 141e: ifeq 1483
      // 1421: aload 1
      // 1422: iload 54
      // 1424: i2f
      // 1425: iload 55
      // 1427: i2f
      // 1428: aload 53
      // 142a: getfield com/larpclient/ho$g.W I
      // 142d: i2f
      // 142e: aload 53
      // 1430: getfield com/larpclient/ho$g.R I
      // 1433: i2f
      // 1434: ldc_w 6.0
      // 1437: invokestatic com/larpclient/hm.e (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFF)V
      // 143a: aload 1
      // 143b: iload 54
      // 143d: i2f
      // 143e: iload 55
      // 1440: i2f
      // 1441: aload 53
      // 1443: getfield com/larpclient/ho$g.W I
      // 1446: i2f
      // 1447: aload 53
      // 1449: getfield com/larpclient/ho$g.R I
      // 144c: i2f
      // 144d: ldc_w 6.0
      // 1450: invokestatic com/larpclient/r8.u ()I
      // 1453: invokestatic com/larpclient/qo.g (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFFI)V
      // 1456: aload 1
      // 1457: iload 54
      // 1459: i2f
      // 145a: iload 55
      // 145c: i2f
      // 145d: aload 53
      // 145f: getfield com/larpclient/ho$g.W I
      // 1462: i2f
      // 1463: aload 53
      // 1465: getfield com/larpclient/ho$g.R I
      // 1468: i2f
      // 1469: ldc_w 6.0
      // 146c: invokestatic com/larpclient/r8.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFFF)V
      // 146f: aload 1
      // 1470: iload 54
      // 1472: iload 55
      // 1474: aload 53
      // 1476: getfield com/larpclient/ho$g.W I
      // 1479: aload 53
      // 147b: getfield com/larpclient/ho$g.R I
      // 147e: bipush 6
      // 1480: invokestatic com/larpclient/r8.p (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 1483: bipush 0
      // 1484: istore 62
      // 1486: iload 62
      // 1488: aload 23
      // 148a: invokevirtual java/util/ArrayList.size ()I
      // 148d: if_icmpge 164e
      // 1490: aload 23
      // 1492: iload 62
      // 1494: iload 5
      // 1496: ifne 116e
      // 1499: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 149c: checkcast net/minecraft/world/item/ItemStack
      // 149f: astore 63
      // 14a1: iload 54
      // 14a3: bipush 3
      // 14a4: iload 5
      // 14a6: ifne 14b5
      // 14a9: iadd
      // 14aa: iload 27
      // 14ac: ifeq 14b3
      // 14af: bipush 0
      // 14b0: goto 14bb
      // 14b3: iload 62
      // 14b5: iload 24
      // 14b7: iload 26
      // 14b9: iadd
      // 14ba: imul
      // 14bb: iadd
      // 14bc: istore 64
      // 14be: iload 55
      // 14c0: bipush 3
      // 14c1: iload 5
      // 14c3: ifne 14d4
      // 14c6: iadd
      // 14c7: iload 27
      // 14c9: ifeq 14d7
      // 14cc: iload 62
      // 14ce: iload 25
      // 14d0: iload 26
      // 14d2: iadd
      // 14d3: imul
      // 14d4: goto 14d8
      // 14d7: bipush 0
      // 14d8: iadd
      // 14d9: istore 65
      // 14db: aload 63
      // 14dd: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 14e0: iload 5
      // 14e2: ifne 14ed
      // 14e5: ifeq 14eb
      // 14e8: goto 1646
      // 14eb: iload 27
      // 14ed: iload 5
      // 14ef: ifne 14fc
      // 14f2: ifeq 14fa
      // 14f5: iload 64
      // 14f7: goto 1504
      // 14fa: iload 64
      // 14fc: iload 24
      // 14fe: bipush 21
      // 1500: isub
      // 1501: bipush 2
      // 1502: idiv
      // 1503: iadd
      // 1504: istore 66
      // 1506: iload 5
      // 1508: aload 1
      // 1509: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 150c: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 150f: pop
      // 1510: aload 1
      // 1511: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 1514: iload 66
      // 1516: i2f
      // 1517: iload 65
      // 1519: i2f
      // 151a: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 151d: ldc_w 1.3125
      // 1520: invokevirtual org/joml/Matrix3x2f.scale (F)Lorg/joml/Matrix3x2f;
      // 1523: pop
      // 1524: ifne 1649
      // 1527: aload 1
      // 1528: aload 63
      // 152a: bipush 0
      // 152b: bipush 0
      // 152c: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.item (Lnet/minecraft/world/item/ItemStack;II)V
      // 152f: aload 1
      // 1530: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 1533: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 1536: pop
      // 1537: aload 63
      // 1539: invokevirtual net/minecraft/world/item/ItemStack.isDamageableItem ()Z
      // 153c: ifeq 1646
      // 153f: bipush 0
      // 1540: aload 63
      // 1542: invokevirtual net/minecraft/world/item/ItemStack.getMaxDamage ()I
      // 1545: aload 63
      // 1547: invokevirtual net/minecraft/world/item/ItemStack.getDamageValue ()I
      // 154a: isub
      // 154b: invokestatic java/lang/Math.max (II)I
      // 154e: istore 67
      // 1550: iload 67
      // 1552: i2d
      // 1553: bipush 1
      // 1554: aload 63
      // 1556: invokevirtual net/minecraft/world/item/ItemStack.getMaxDamage ()I
      // 1559: invokestatic java/lang/Math.max (II)I
      // 155c: i2d
      // 155d: ddiv
      // 155e: dstore 68
      // 1560: ldc_w -43434
      // 1563: ldc_w -8790368
      // 1566: dload 68
      // 1568: invokestatic com/larpclient/gb.o (IID)I
      // 156b: istore 70
      // 156d: aload 10
      // 156f: iload 5
      // 1571: ifne 15b6
      // 1574: getfield com/larpclient/module/xj.f Lcom/larpclient/module/q;
      // 1577: invokevirtual com/larpclient/module/q.getValue ()Ljava/lang/Object;
      // 157a: checkcast java/lang/Boolean
      // 157d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1580: ifeq 15b4
      // 1583: aload 1
      // 1584: iload 64
      // 1586: bipush 2
      // 1587: iadd
      // 1588: iload 65
      // 158a: bipush 23
      // 158c: iadd
      // 158d: iload 24
      // 158f: bipush 4
      // 1590: isub
      // 1591: bipush 2
      // 1592: ldc_w 1879048192
      // 1595: invokestatic com/larpclient/qo.M (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 1598: aload 1
      // 1599: iload 64
      // 159b: bipush 2
      // 159c: iadd
      // 159d: iload 65
      // 159f: bipush 23
      // 15a1: iadd
      // 15a2: iload 24
      // 15a4: bipush 4
      // 15a5: isub
      // 15a6: i2d
      // 15a7: dload 68
      // 15a9: dmul
      // 15aa: invokestatic java/lang/Math.round (D)J
      // 15ad: l2i
      // 15ae: bipush 2
      // 15af: iload 70
      // 15b1: invokestatic com/larpclient/qo.M (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 15b4: aload 10
      // 15b6: getfield com/larpclient/module/xj.t Lcom/larpclient/module/i;
      // 15b9: iload 5
      // 15bb: ifne 15d2
      // 15be: sipush -23176
      // 15c1: sipush 10287
      // 15c4: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 15c7: invokevirtual com/larpclient/module/i.b (Ljava/lang/String;)Z
      // 15ca: ifne 1646
      // 15cd: aload 10
      // 15cf: getfield com/larpclient/module/xj.t Lcom/larpclient/module/i;
      // 15d2: sipush -23187
      // 15d5: sipush 6671
      // 15d8: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 15db: invokevirtual com/larpclient/module/i.b (Ljava/lang/String;)Z
      // 15de: iload 5
      // 15e0: ifne 15fa
      // 15e3: ifeq 15f8
      // 15e6: dload 68
      // 15e8: ldc2_w 100.0
      // 15eb: dmul
      // 15ec: invokestatic java/lang/Math.ceil (D)D
      // 15ef: d2i
      // 15f0: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001%" ]
      // 15f5: goto 15fd
      // 15f8: iload 67
      // 15fa: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 15fd: astore 71
      // 15ff: iload 27
      // 1601: iload 5
      // 1603: ifne 1613
      // 1606: ifeq 1611
      // 1609: iload 64
      // 160b: bipush 28
      // 160d: iadd
      // 160e: goto 1621
      // 1611: iload 64
      // 1613: iload 24
      // 1615: aload 71
      // 1617: ldc2_w 10.4
      // 161a: invokestatic com/larpclient/p3.b (Ljava/lang/String;D)I
      // 161d: isub
      // 161e: bipush 2
      // 161f: idiv
      // 1620: iadd
      // 1621: istore 72
      // 1623: aload 1
      // 1624: aload 71
      // 1626: iload 72
      // 1628: i2d
      // 1629: iload 65
      // 162b: iload 27
      // 162d: iload 5
      // 162f: ifne 1637
      // 1632: ifeq 163a
      // 1635: bipush 7
      // 1637: goto 163c
      // 163a: bipush 28
      // 163c: iadd
      // 163d: i2d
      // 163e: ldc2_w 10.4
      // 1641: iload 70
      // 1643: invokestatic com/larpclient/p3.w (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;DDDI)V
      // 1646: iinc 62 1
      // 1649: iload 5
      // 164b: ifeq 1486
      // 164e: iload 30
      // 1650: iload 5
      // 1652: ifne 1667
      // 1655: ifeq 16ec
      // 1658: bipush 2
      // 1659: istore 62
      // 165b: iload 54
      // 165d: bipush 3
      // 165e: iload 5
      // 1660: ifne 1672
      // 1663: iadd
      // 1664: iload 62
      // 1666: iadd
      // 1667: iload 27
      // 1669: ifeq 1670
      // 166c: bipush 0
      // 166d: goto 1678
      // 1670: iload 28
      // 1672: iload 24
      // 1674: iload 26
      // 1676: iadd
      // 1677: imul
      // 1678: iadd
      // 1679: istore 63
      // 167b: iload 55
      // 167d: bipush 3
      // 167e: iload 5
      // 1680: ifne 1694
      // 1683: iadd
      // 1684: iload 62
      // 1686: iadd
      // 1687: iload 27
      // 1689: ifeq 1697
      // 168c: iload 28
      // 168e: iload 25
      // 1690: iload 26
      // 1692: iadd
      // 1693: imul
      // 1694: goto 1698
      // 1697: bipush 0
      // 1698: iadd
      // 1699: istore 64
      // 169b: invokestatic java/lang/System.nanoTime ()J
      // 169e: ldc2_w 1000000000
      // 16a1: lrem
      // 16a2: l2d
      // 16a3: ldc2_w 1.0E9
      // 16a6: ddiv
      // 16a7: dstore 65
      // 16a9: iload 2
      // 16aa: ifeq 16b1
      // 16ad: dconst_1
      // 16ae: goto 16c6
      // 16b1: ldc2_w 0.8
      // 16b4: ldc2_w 0.2
      // 16b7: dload 65
      // 16b9: ldc2_w 3.141592653589793
      // 16bc: dmul
      // 16bd: ldc2_w 2.0
      // 16c0: dmul
      // 16c1: invokestatic java/lang/Math.cos (D)D
      // 16c4: dmul
      // 16c5: dadd
      // 16c6: dstore 67
      // 16c8: aload 1
      // 16c9: sipush -23174
      // 16cc: sipush -9161
      // 16cf: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 16d2: iload 63
      // 16d4: iload 64
      // 16d6: bipush 17
      // 16d8: dload 67
      // 16da: ldc2_w 255.0
      // 16dd: dmul
      // 16de: invokestatic java/lang/Math.round (D)J
      // 16e1: l2i
      // 16e2: bipush 24
      // 16e4: ishl
      // 16e5: ldc_w 16733782
      // 16e8: ior
      // 16e9: invokestatic com/larpclient/p3.A (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIII)V
      // 16ec: aload 59
      // 16ee: invokevirtual com/larpclient/hm$d.close ()V
      // 16f1: aload 53
      // 16f3: aload 1
      // 16f4: invokevirtual com/larpclient/ho$g.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 16f7: goto 170a
      // 16fa: astore 73
      // 16fc: aload 59
      // 16fe: invokevirtual com/larpclient/hm$d.close ()V
      // 1701: aload 53
      // 1703: aload 1
      // 1704: invokevirtual com/larpclient/ho$g.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 1707: aload 73
      // 1709: athrow
      // 170a: iload 2
      // 170b: iload 5
      // 170d: ifne 17ac
      // 1710: ifne 17ab
      // 1713: aload 53
      // 1715: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 1718: iload 5
      // 171a: ifne 173e
      // 171d: sipush -23189
      // 1720: sipush -14024
      // 1723: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 1726: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1729: ifeq 1739
      // 172c: iload 45
      // 172e: iload 5
      // 1730: ifne 17ac
      // 1733: ifeq 17ab
      // 1736: goto 179d
      // 1739: aload 53
      // 173b: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 173e: sipush -23218
      // 1741: sipush -7062
      // 1744: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 1747: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 174a: iload 5
      // 174c: ifne 17ac
      // 174f: ifne 17ab
      // 1752: aload 53
      // 1754: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 1757: sipush -23191
      // 175a: sipush 28079
      // 175d: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 1760: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1763: iload 5
      // 1765: ifne 17ac
      // 1768: ifne 17ab
      // 176b: aload 53
      // 176d: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 1770: sipush -23173
      // 1773: sipush -4496
      // 1776: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 1779: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 177c: iload 5
      // 177e: ifne 17ac
      // 1781: ifne 17ab
      // 1784: aload 53
      // 1786: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 1789: sipush -23232
      // 178c: sipush -17764
      // 178f: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 1792: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1795: iload 5
      // 1797: ifne 17ac
      // 179a: ifne 17ab
      // 179d: aload 53
      // 179f: aload 53
      // 17a1: iload 11
      // 17a3: iload 12
      // 17a5: invokevirtual com/larpclient/ho$g.k (II)Lcom/larpclient/ry$h;
      // 17a8: invokestatic com/larpclient/ho.A (Lcom/larpclient/ho$g;Lcom/larpclient/ry$h;)V
      // 17ab: iload 2
      // 17ac: iload 5
      // 17ae: ifne 17cd
      // 17b1: ifeq 17cc
      // 17b4: aload 7
      // 17b6: new com/larpclient/ho$e
      // 17b9: dup
      // 17ba: aload 53
      // 17bc: aload 53
      // 17be: iload 11
      // 17c0: iload 12
      // 17c2: invokevirtual com/larpclient/ho$g.k (II)Lcom/larpclient/ry$h;
      // 17c5: invokespecial com/larpclient/ho$e.<init> (Lcom/larpclient/ho$g;Lcom/larpclient/ry$h;)V
      // 17c8: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 17cb: pop
      // 17cc: iload 2
      // 17cd: iload 5
      // 17cf: ifne 17d7
      // 17d2: ifeq 1800
      // 17d5: iload 56
      // 17d7: ifne 1800
      // 17da: aload 53
      // 17dc: iload 11
      // 17de: iload 12
      // 17e0: invokevirtual com/larpclient/ho$g.k (II)Lcom/larpclient/ry$h;
      // 17e3: astore 60
      // 17e5: aload 1
      // 17e6: aload 60
      // 17e8: invokevirtual com/larpclient/ry$h.x ()I
      // 17eb: aload 60
      // 17ed: invokevirtual com/larpclient/ry$h.y ()I
      // 17f0: aload 60
      // 17f2: invokevirtual com/larpclient/ry$h.width ()I
      // 17f5: aload 60
      // 17f7: invokevirtual com/larpclient/ry$h.height ()I
      // 17fa: ldc_w 1882207290
      // 17fd: invokestatic com/larpclient/qo.M (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 1800: iload 5
      // 1802: ifeq 0916
      // 1805: iload 2
      // 1806: iload 5
      // 1808: ifne 1814
      // 180b: ifeq 1813
      // 180e: aload 7
      // 1810: invokestatic com/larpclient/ho.J (Ljava/util/List;)V
      // 1813: iload 2
      // 1814: iload 5
      // 1816: ifne 182d
      // 1819: ifne 1909
      // 181c: sipush -23216
      // 181f: sipush -16717
      // 1822: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 1825: iload 5
      // 1827: ifne 1912
      // 182a: invokestatic java/lang/Boolean.getBoolean (Ljava/lang/String;)Z
      // 182d: ifeq 1909
      // 1830: iload 12
      // 1832: bipush 15
      // 1834: isub
      // 1835: istore 52
      // 1837: invokestatic com/larpclient/q2.K ()Ljava/util/Map;
      // 183a: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 183f: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 1844: astore 53
      // 1846: aload 53
      // 1848: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 184d: ifeq 1899
      // 1850: aload 53
      // 1852: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1857: checkcast java/util/Map$Entry
      // 185a: astore 54
      // 185c: aload 54
      // 185e: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 1863: checkcast java/lang/String
      // 1866: aload 54
      // 1868: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 186d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1870: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // 1875: astore 55
      // 1877: aload 1
      // 1878: iload 5
      // 187a: ifne 18e8
      // 187d: aload 55
      // 187f: iload 11
      // 1881: aload 55
      // 1883: invokestatic com/larpclient/ri.a (Ljava/lang/String;)I
      // 1886: isub
      // 1887: bipush 5
      // 1888: isub
      // 1889: iload 52
      // 188b: getstatic com/larpclient/mk.D I
      // 188e: invokestatic com/larpclient/ri.G (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 1891: iload 5
      // 1893: iinc 52 -11
      // 1896: ifeq 1846
      // 1899: invokestatic com/larpclient/q2.k ()Ljava/util/Map;
      // 189c: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 18a1: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 18a6: astore 53
      // 18a8: aload 53
      // 18aa: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 18af: ifeq 1909
      // 18b2: aload 53
      // 18b4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 18b9: checkcast java/util/Map$Entry
      // 18bc: astore 54
      // 18be: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 18c1: sipush -23223
      // 18c4: sipush -4692
      // 18c7: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 18ca: bipush 2
      // 18cb: anewarray 4
      // 18ce: dup
      // 18cf: bipush 0
      // 18d0: aload 54
      // 18d2: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 18d7: aastore
      // 18d8: dup
      // 18d9: bipush 1
      // 18da: aload 54
      // 18dc: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 18e1: aastore
      // 18e2: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 18e5: astore 55
      // 18e7: aload 1
      // 18e8: aload 55
      // 18ea: iload 11
      // 18ec: aload 55
      // 18ee: invokestatic com/larpclient/ri.a (Ljava/lang/String;)I
      // 18f1: isub
      // 18f2: bipush 5
      // 18f3: isub
      // 18f4: iload 52
      // 18f6: getstatic com/larpclient/mk.D I
      // 18f9: invokestatic com/larpclient/ri.G (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
      // 18fc: iload 5
      // 18fe: ifne 1917
      // 1901: iinc 52 -11
      // 1904: iload 5
      // 1906: ifeq 18a8
      // 1909: sipush -23182
      // 190c: sipush 6005
      // 190f: invokestatic com/larpclient/loader/features/q6/w.a (II)Ljava/lang/String;
      // 1912: lload 8
      // 1914: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 1917: getstatic com/larpclient/loader/features/q6/w.p I
      // 191a: ifeq 192a
      // 191d: iload 5
      // 191f: ifeq 1926
      // 1922: bipush 0
      // 1923: goto 1927
      // 1926: bipush 1
      // 1927: putstatic com/larpclient/loader/features/q6/w.h Z
      // 192a: return
      // try (1201 -> 1476): 2391 null
      // try (1483 -> 1522): 2391 null
      // try (1529 -> 1617): 2391 null
      // try (1624 -> 1661): 2391 null
      // try (1668 -> 1684): 2391 null
      // try (1691 -> 2011): 2391 null
      // try (2018 -> 2385): 2391 null
      // try (2391 -> 2392): 2391 null
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
