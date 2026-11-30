package com.larpclient;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

public final class qv {
   static final double m = 1.45;
   private static final double l = 4.5;
   private static final double K = 0.09;
   private final p4 O;
   private final ky t = new ky();
   private s k;
   private s c;
   private PlayerCapeModel d;
   private int b = -1;
   private int T = -1;
   private p4.b I;
   private double x;
   private p4.z n;
   private p4.d q;
   private s p;
   private Identifier U;
   private double u;
   private long B;
   private static  String[] a;
   private static  String[] e;

   public qv(p4 var1) {
      this.O = var1;
   }

   public static p4.d E(hb var0) {
      return p4.S(var0, ky.A(ky.u(), ky.D()));
   }

   public void i(GuiGraphicsExtractor param1, hb param2, m9 param3, kv param4, int param5, int param6, boolean param7, boolean param8) {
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
      // 000: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 003: astore 10
      // 005: getstatic com/larpclient/p4.J I
      // 008: aload 0
      // 009: aconst_null
      // 00a: putfield com/larpclient/qv.n Lcom/larpclient/p4$z;
      // 00d: istore 9
      // 00f: aload 0
      // 010: getfield com/larpclient/qv.O Lcom/larpclient/p4;
      // 013: invokevirtual com/larpclient/p4.V ()Z
      // 016: iload 9
      // 018: ifne 02a
      // 01b: ifeq 03b
      // 01e: aload 10
      // 020: invokevirtual net/minecraft/client/Minecraft.getWindow ()Lcom/mojang/blaze3d/platform/Window;
      // 023: invokevirtual com/mojang/blaze3d/platform/Window.handle ()J
      // 026: bipush 0
      // 027: invokestatic com/larpclient/g3.d (JI)I
      // 02a: iload 9
      // 02c: ifne 03a
      // 02f: bipush 1
      // 030: if_icmpeq 03b
      // 033: aload 0
      // 034: getfield com/larpclient/qv.O Lcom/larpclient/p4;
      // 037: invokevirtual com/larpclient/p4.W ()Z
      // 03a: pop
      // 03b: invokestatic com/larpclient/ky.u ()Ljava/util/List;
      // 03e: astore 11
      // 040: invokestatic com/larpclient/ky.D ()Lcom/larpclient/module/oq$q;
      // 043: astore 12
      // 045: aload 2
      // 046: aload 11
      // 048: aload 12
      // 04a: invokestatic com/larpclient/ky.A (Ljava/util/List;Lcom/larpclient/module/oq$q;)D
      // 04d: invokestatic com/larpclient/p4.S (Lcom/larpclient/hb;D)Lcom/larpclient/p4$d;
      // 050: astore 13
      // 052: aload 13
      // 054: invokevirtual com/larpclient/p4$d.visible ()Z
      // 057: ifeq 07b
      // 05a: aload 10
      // 05c: iload 9
      // 05e: ifne 06c
      // 061: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 064: invokevirtual net/minecraft/client/gui/Gui.overlay ()Lnet/minecraft/client/gui/screens/Overlay;
      // 067: ifnonnull 07b
      // 06a: aload 10
      // 06c: invokevirtual net/minecraft/client/Minecraft.isWindowActive ()Z
      // 06f: iload 9
      // 071: ifne 078
      // 074: ifeq 07b
      // 077: bipush 1
      // 078: goto 07c
      // 07b: bipush 0
      // 07c: istore 14
      // 07e: invokestatic java/lang/System.nanoTime ()J
      // 081: lstore 15
      // 083: aload 0
      // 084: getfield com/larpclient/qv.O Lcom/larpclient/p4;
      // 087: lload 15
      // 089: iload 14
      // 08b: iload 7
      // 08d: iload 8
      // 08f: aload 3
      // 090: invokevirtual com/larpclient/m9.V ()Z
      // 093: aload 13
      // 095: aload 2
      // 096: invokevirtual com/larpclient/hb.width ()I
      // 099: iload 5
      // 09b: iload 6
      // 09d: invokevirtual com/larpclient/p4.B (JZZZZLcom/larpclient/p4$d;III)Lcom/larpclient/p4$z;
      // 0a0: astore 17
      // 0a2: aload 0
      // 0a3: aload 17
      // 0a5: invokevirtual com/larpclient/p4$z.nameOpacity ()D
      // 0a8: putfield com/larpclient/qv.x D
      // 0ab: aload 0
      // 0ac: aload 17
      // 0ae: invokevirtual com/larpclient/qv.A (Lcom/larpclient/p4$z;)V
      // 0b1: aload 13
      // 0b3: invokevirtual com/larpclient/p4$d.visible ()Z
      // 0b6: ifeq 0c9
      // 0b9: aload 17
      // 0bb: iload 9
      // 0bd: ifne 0cc
      // 0c0: invokevirtual com/larpclient/p4$z.stage ()Lcom/larpclient/p4$b;
      // 0c3: getstatic com/larpclient/p4$b.p Lcom/larpclient/p4$b;
      // 0c6: if_acmpne 0ca
      // 0c9: return
      // 0ca: aload 17
      // 0cc: invokevirtual com/larpclient/p4$z.toy ()Lcom/larpclient/p4$c;
      // 0cf: astore 18
      // 0d1: aload 18
      // 0d3: ifnull 0e0
      // 0d6: aload 0
      // 0d7: aload 10
      // 0d9: aload 18
      // 0db: lload 15
      // 0dd: invokevirtual com/larpclient/qv.T (Lnet/minecraft/client/Minecraft;Lcom/larpclient/p4$c;J)V
      // 0e0: aload 13
      // 0e2: invokevirtual com/larpclient/p4$d.model ()Lcom/larpclient/b5$r;
      // 0e5: astore 19
      // 0e7: aload 13
      // 0e9: invokevirtual com/larpclient/p4$d.centerX ()F
      // 0ec: aload 17
      // 0ee: invokevirtual com/larpclient/p4$z.xOffset ()D
      // 0f1: d2f
      // 0f2: fadd
      // 0f3: invokestatic java/lang/Math.round (F)I
      // 0f6: istore 20
      // 0f8: aload 11
      // 0fa: aload 12
      // 0fc: invokestatic com/larpclient/ky.h (Ljava/util/List;Lcom/larpclient/module/oq$q;)D
      // 0ff: dstore 21
      // 101: aload 13
      // 103: invokevirtual com/larpclient/p4$d.renderWidth ()I
      // 106: ldc2_w 2.0
      // 109: dload 21
      // 10b: dmul
      // 10c: aload 13
      // 10e: invokevirtual com/larpclient/p4$d.scale ()F
      // 111: f2d
      // 112: dmul
      // 113: invokestatic java/lang/Math.ceil (D)D
      // 116: d2i
      // 117: invokestatic java/lang/Math.max (II)I
      // 11a: istore 23
      // 11c: iload 20
      // 11e: iload 23
      // 120: bipush 2
      // 121: idiv
      // 122: isub
      // 123: istore 24
      // 125: aload 13
      // 127: aload 11
      // 129: aload 12
      // 12b: invokestatic com/larpclient/ky.A (Ljava/util/List;Lcom/larpclient/module/oq$q;)D
      // 12e: invokestatic com/larpclient/p4.J (Lcom/larpclient/p4$d;D)I
      // 131: istore 25
      // 133: aload 18
      // 135: iload 9
      // 137: ifne 167
      // 13a: ifnonnull 165
      // 13d: aload 1
      // 13e: aload 2
      // 13f: bipush 0
      // 140: invokevirtual com/larpclient/hb.navigation (I)Lcom/larpclient/b5$r;
      // 143: invokevirtual com/larpclient/b5$r.x ()I
      // 146: aload 2
      // 147: invokevirtual com/larpclient/hb.menuWidth ()I
      // 14a: iadd
      // 14b: bipush 8
      // 14d: iadd
      // 14e: iload 25
      // 150: aload 2
      // 151: invokevirtual com/larpclient/hb.width ()I
      // 154: aload 19
      // 156: invokevirtual com/larpclient/b5$r.y ()I
      // 159: aload 19
      // 15b: invokevirtual com/larpclient/b5$r.height ()I
      // 15e: iadd
      // 15f: bipush 8
      // 161: iadd
      // 162: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.enableScissor (IIII)V
      // 165: aload 18
      // 167: ifnonnull 18d
      // 16a: aload 1
      // 16b: iload 20
      // 16d: i2f
      // 16e: aload 13
      // 170: invokevirtual com/larpclient/p4$d.floorY ()I
      // 173: aload 19
      // 175: invokevirtual com/larpclient/b5$r.width ()I
      // 178: i2f
      // 179: ldc_w 0.3
      // 17c: fmul
      // 17d: aload 13
      // 17f: invokevirtual com/larpclient/p4$d.scale ()F
      // 182: ldc_w 0.62
      // 185: fmul
      // 186: invokestatic java/lang/Math.min (FF)F
      // 189: dconst_1
      // 18a: invokestatic com/larpclient/qv.V (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FIFD)V
      // 18d: aload 0
      // 18e: aload 10
      // 190: invokevirtual com/larpclient/qv.w (Lnet/minecraft/client/Minecraft;)Z
      // 193: ifeq 2b6
      // 196: aload 10
      // 198: invokevirtual net/minecraft/client/Minecraft.getGameProfile ()Lcom/mojang/authlib/GameProfile;
      // 19b: invokevirtual com/mojang/authlib/GameProfile.id ()Ljava/util/UUID;
      // 19e: aload 4
      // 1a0: invokevirtual com/larpclient/kv.r ()Lnet/minecraft/world/entity/player/PlayerSkin;
      // 1a3: invokestatic com/larpclient/ky.F (Ljava/util/UUID;Lnet/minecraft/world/entity/player/PlayerSkin;)Lnet/minecraft/world/entity/player/PlayerSkin;
      // 1a6: astore 26
      // 1a8: aload 26
      // 1aa: invokevirtual net/minecraft/world/entity/player/PlayerSkin.model ()Lnet/minecraft/world/entity/player/PlayerModelType;
      // 1ad: getstatic net/minecraft/world/entity/player/PlayerModelType.SLIM Lnet/minecraft/world/entity/player/PlayerModelType;
      // 1b0: if_acmpne 1ba
      // 1b3: aload 0
      // 1b4: getfield com/larpclient/qv.c Lcom/larpclient/s;
      // 1b7: goto 1be
      // 1ba: aload 0
      // 1bb: getfield com/larpclient/qv.k Lcom/larpclient/s;
      // 1be: astore 27
      // 1c0: aload 27
      // 1c2: aload 17
      // 1c4: invokevirtual com/larpclient/p4$z.pose ()Lcom/larpclient/p4$q;
      // 1c7: aload 18
      // 1c9: iload 9
      // 1cb: ifne 1d7
      // 1ce: ifnonnull 1d5
      // 1d1: aconst_null
      // 1d2: goto 1da
      // 1d5: aload 18
      // 1d7: invokevirtual com/larpclient/p4$c.limbs ()Lcom/larpclient/p4$a;
      // 1da: invokevirtual com/larpclient/s.h (Lcom/larpclient/p4$q;Lcom/larpclient/p4$a;)V
      // 1dd: iload 9
      // 1df: invokestatic com/larpclient/ky.P ()Lcom/larpclient/pb;
      // 1e2: astore 28
      // 1e4: ifne 21d
      // 1e7: aload 28
      // 1e9: ifnull 1f5
      // 1ec: invokestatic com/larpclient/module/x9.a ()Z
      // 1ef: ifne 1f5
      // 1f2: aconst_null
      // 1f3: astore 28
      // 1f5: aload 27
      // 1f7: iload 9
      // 1f9: ifne 276
      // 1fc: aload 0
      // 1fd: getfield com/larpclient/qv.t Lcom/larpclient/ky;
      // 200: aload 26
      // 202: invokestatic com/larpclient/ky.w (Lnet/minecraft/world/entity/player/PlayerSkin;)Lnet/minecraft/resources/Identifier;
      // 205: aload 11
      // 207: aload 12
      // 209: invokestatic com/larpclient/ky.Y ()Z
      // 20c: aload 28
      // 20e: aload 17
      // 210: invokevirtual com/larpclient/p4$z.pose ()Lcom/larpclient/p4$q;
      // 213: aload 0
      // 214: getfield com/larpclient/qv.d Lnet/minecraft/client/model/player/PlayerCapeModel;
      // 217: invokevirtual com/larpclient/ky.Q (Lnet/minecraft/resources/Identifier;Ljava/util/List;Lcom/larpclient/module/oq$q;ZLcom/larpclient/pb;Lcom/larpclient/p4$q;Lnet/minecraft/client/model/player/PlayerCapeModel;)Lcom/larpclient/ky$a;
      // 21a: invokevirtual com/larpclient/s.J (Lcom/larpclient/ky$a;)V
      // 21d: aload 18
      // 21f: ifnull 274
      // 222: aload 0
      // 223: aload 17
      // 225: putfield com/larpclient/qv.n Lcom/larpclient/p4$z;
      // 228: aload 0
      // 229: aload 13
      // 22b: putfield com/larpclient/qv.q Lcom/larpclient/p4$d;
      // 22e: aload 0
      // 22f: aload 27
      // 231: putfield com/larpclient/qv.p Lcom/larpclient/s;
      // 234: aload 0
      // 235: aload 26
      // 237: invokevirtual net/minecraft/world/entity/player/PlayerSkin.body ()Lnet/minecraft/core/ClientAsset$Texture;
      // 23a: invokeinterface net/minecraft/core/ClientAsset$Texture.texturePath ()Lnet/minecraft/resources/Identifier; 1
      // 23f: putfield com/larpclient/qv.U Lnet/minecraft/resources/Identifier;
      // 242: aload 0
      // 243: ldc2_w 1.45
      // 246: ldc2_w 0.85
      // 249: aload 11
      // 24b: aload 12
      // 24d: invokestatic com/larpclient/ky.A (Ljava/util/List;Lcom/larpclient/module/oq$q;)D
      // 250: dadd
      // 251: ldc2_w 0.1
      // 254: dadd
      // 255: dload 21
      // 257: ldc2_w 0.6
      // 25a: invokestatic java/lang/Math.hypot (DD)D
      // 25d: ldc2_w 0.05
      // 260: dadd
      // 261: invokestatic java/lang/Math.max (DD)D
      // 264: invokestatic java/lang/Math.max (DD)D
      // 267: putfield com/larpclient/qv.u D
      // 26a: aload 18
      // 26c: ifnonnull 273
      // 26f: aload 1
      // 270: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 273: return
      // 274: aload 27
      // 276: fconst_0
      // 277: fconst_0
      // 278: fconst_0
      // 279: invokevirtual com/larpclient/s.L (FFF)V
      // 27c: iload 9
      // 27e: aload 1
      // 27f: aload 27
      // 281: aload 26
      // 283: invokevirtual net/minecraft/world/entity/player/PlayerSkin.body ()Lnet/minecraft/core/ClientAsset$Texture;
      // 286: invokeinterface net/minecraft/core/ClientAsset$Texture.texturePath ()Lnet/minecraft/resources/Identifier; 1
      // 28b: aload 13
      // 28d: invokevirtual com/larpclient/p4$d.scale ()F
      // 290: fconst_0
      // 291: aload 17
      // 293: invokevirtual com/larpclient/p4$z.pose ()Lcom/larpclient/p4$q;
      // 296: invokevirtual com/larpclient/p4$q.bodyYaw ()F
      // 299: ldc_w -1.0625
      // 29c: iload 24
      // 29e: iload 25
      // 2a0: iload 24
      // 2a2: iload 23
      // 2a4: iadd
      // 2a5: aload 19
      // 2a7: invokevirtual com/larpclient/b5$r.y ()I
      // 2aa: aload 19
      // 2ac: invokevirtual com/larpclient/b5$r.height ()I
      // 2af: iadd
      // 2b0: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.skin (Lnet/minecraft/client/model/Model$Simple;Lnet/minecraft/resources/Identifier;FFFFIIII)V
      // 2b3: ifeq 2ea
      // 2b6: aload 18
      // 2b8: iload 9
      // 2ba: ifne 2ec
      // 2bd: ifnonnull 2ea
      // 2c0: bipush 48
      // 2c2: aload 19
      // 2c4: invokevirtual com/larpclient/b5$r.width ()I
      // 2c7: bipush 2
      // 2c8: idiv
      // 2c9: invokestatic java/lang/Math.min (II)I
      // 2cc: istore 26
      // 2ce: aload 4
      // 2d0: aload 1
      // 2d1: iload 20
      // 2d3: iload 26
      // 2d5: bipush 2
      // 2d6: idiv
      // 2d7: isub
      // 2d8: aload 19
      // 2da: invokevirtual com/larpclient/b5$r.y ()I
      // 2dd: aload 19
      // 2df: invokevirtual com/larpclient/b5$r.height ()I
      // 2e2: bipush 3
      // 2e3: idiv
      // 2e4: iadd
      // 2e5: iload 26
      // 2e7: invokevirtual com/larpclient/kv.S (Lnet/minecraft/client/gui/GuiGraphicsExtractor;III)V
      // 2ea: aload 18
      // 2ec: ifnonnull 304
      // 2ef: aload 1
      // 2f0: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 2f3: goto 304
      // 2f6: astore 29
      // 2f8: aload 18
      // 2fa: ifnonnull 301
      // 2fd: aload 1
      // 2fe: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 301: aload 29
      // 303: athrow
      // 304: return
      // try (163 -> 275): 342 null
      // try (280 -> 337): 342 null
      // try (342 -> 343): 342 null
   }

   public void q(GuiGraphicsExtractor var1) {
      int var2 = p4.J;
      qv var10000 = this;
      if (var2 == 0) {
         if (this.n == null) {
            return;
         }

         var10000 = this;
      }

      p4.c var3 = var10000.n.toy();
      p4.d var4 = this.q;
      float var5 = var4.scale();
      var1.nextStratum();
      double var6 = Math.abs(Math.sin(var3.roll()));
      double var8 = 1.0 / (1.0 + var3.lift() * 0.9);
      V(
         var1,
         (float)var3.x(),
         var4.floorY(),
         (float)(Math.min(var4.model().width() * 0.3F, var5 * 0.62F) * (1.0 + 0.9 * var6) / (1.0 + var3.lift() * 0.5)),
         var8
      );
      double var10 = this.n.pose().ageInTicks() / 20.0;
      C(var1, var3, var5, false, var10);
      p4.j var12 = p4.j.of(var3, var5, this.u);
      this.p.L(var3.roll(), var12.shiftX(), var12.shiftY());
      var1.skin(
         this.p, this.U, var5, 0.0F, this.n.pose().bodyYaw(), -1.0625F, var12.left(), var12.top(), var12.left() + var12.side(), var12.top() + var12.side()
      );
      var1.nextStratum();
      C(var1, var3, var5, true, var10);
   }

   public double j() {
      return this.x;
   }

   public boolean H(double var1, double var3) {
      return this.O.A(var1, var3);
   }

   public boolean A() {
      return this.O.V();
   }

   public void Z(double var1, double var3) {
      this.O.b(var1, var3);
   }

   public boolean d(double var1, double var3) {
      int var5 = p4.J;
      qv var10000 = this;
      if (var5 == 0) {
         if (!this.O.j(var1, var3)) {
            return false;
         }

         var10000 = this;
      }

      var10000.O.b(var1, var3);
      return true;
   }

   public boolean y() {
      return this.O.W();
   }

   private void A(p4.z var1) {
      qv var5 = null;
      int var10000 = p4.J;
      p4.b var3 = var1.stage();
      int var2 = var10000;
      if (var3 != this.I) {
         p4.c var4 = var1.toy();
         if (var2 == 0) {
            label76: {
               switch (var3) {
                  case f:
                     var5 = this;
                     if (var2 != 0) {
                        break label76;
                     }

                     if (this.I != p4.b.p) {
                        break;
                     }

                     gw.C("Menu", "Account walk-on started after menu reveal; native left-facing stride");
                     if (var2 == 0) {
                        break;
                     }
                  case D:
                     var5 = this;
                     if (var2 == 0) {
                        if (this.I == p4.b.q) {
                           gw.C("Menu", "Account walk-on settled; native idle and pointer tracking active");
                           if (var2 == 0) {
                              break;
                           }
                        }

                        var5 = this;
                     }

                     if (var2 == 0) {
                        if (var5.I == p4.b.n) {
                           gw.C("Menu", "Account model back home; account switcher restored");
                           if (var2 == 0) {
                              break;
                           }
                        }

                        var5 = this;
                     }

                     if (var2 != 0) {
                        break label76;
                     }

                     if (var5.I == null) {
                        break;
                     }

                     var5 = this;
                     if (var2 != 0) {
                        break label76;
                     }

                     if (this.I.ordinal() <= p4.b.D.ordinal()) {
                        break;
                     }

                     gw.C("Menu", "Account model reset to its resting composition from {}", this.I);
                     if (var2 == 0) {
                        break;
                     }
                  case F:
                     gw.C("Menu", "Account model picked up from {}; account switcher hidden", this.I);
                     if (var2 == 0) {
                        break;
                     }
                  case R:
                     gw.C(
                        "Menu",
                        "Account model thrown at {} blocks/s, spin {} rad/s",
                        String.format(Locale.ROOT, "%.1f", Math.hypot(var4.vx(), var4.vy())),
                        String.format(Locale.ROOT, "%.1f", var4.spin())
                     );
                     if (var2 == 0) {
                        break;
                     }
                  case t:
                     gw.C("Menu", "Account model knocked down at roll {} deg{}", Math.round(Math.toDegrees(var4.roll())), var4.dizzy() > 0.0F ? ", dazed" : "");
                     if (var2 == 0) {
                        break;
                     }
                  case e:
                     var5 = this;
                     if (var2 != 0) {
                        break label76;
                     }

                     if (this.I != p4.b.R) {
                        break;
                     }

                     gw.C("Menu", "Account model landed on its feet");
                     if (var2 == 0) {
                        break;
                     }
                  case h:
                     gw.C("Menu", "Account model running home from {} px away", Math.round(Math.abs(var1.xOffset())));
               }

               var5 = this;
            }

            var5.I = var3;
            gw.a("Menu", "Account preview: {}", this.I);
         }
      }
   }

   private void T(Minecraft var1, p4.c var2, long var3) {
      int var5 = p4.J;
      double var10000 = var2.impact();
      double var10001 = 4.5;
      if (var5 == 0) {
         if (var10000 < 4.5) {
            return;
         }

         var10000 = var3 - this.B;
         var10001 = 9.0E7;
      }

      double var8;
      int var7 = (var8 = var10000 - var10001) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      if (var5 == 0) {
         if (var7 < 0) {
            return;
         }

         this.B = var3;
         float var9;
         var7 = (var9 = var2.impact() - 12.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      }

      SoundEvent var6 = var7 >= 0 ? SoundEvents.PLAYER_BIG_FALL : SoundEvents.PLAYER_SMALL_FALL;
      var1.getSoundManager().play(SimpleSoundInstance.forUI(var6, 1.0F, (float)Math.clamp(var2.impact() / 16.0F, 0.18, 0.7)));
   }

   private static void C(GuiGraphicsExtractor var0, p4.c var1, float var2, boolean var3, double var4) {
      int var6 = p4.J;
      p4.c var10000 = var1;
      if (var6 == 0) {
         if (var1.dizzy() <= 0.0F) {
            return;
         }

         var10000 = var1;
      }

      double var7 = Math.cos(var10000.roll());
      double var9 = Math.sin(var1.roll());
      int var11 = 0;

      while (var11 < 3) {
         double var12 = var4 * 4.2 + var11 * Math.PI * 2.0 / 3.0;
         double var14 = Math.sin(var12);
         double var27;
         int var26 = (var27 = var14 - 0.0) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
         if (var6 == 0) {
            var26 = var26 > 0 ? 1 : 0;
         }

         if (var26 == (var3 ? 1 : 0)) {
            double var16 = Math.cos(var12) * 0.42;
            double var18 = -0.99 + var14 * 0.08;
            float var20 = (float)(var1.x() + (var16 * var7 - var18 * var9) * var2);
            float var21 = (float)(var1.y() + (var16 * var9 + var18 * var7) * var2);
            float var22 = (float)(var2 * (0.13 + 0.03 * var14) / 64.0);
            var0.pose().pushMatrix();

            try {
               var0.pose().translate(var20, var21);
               var0.pose().rotate((float)(var4 * 3.0 + var11));
               var0.pose().scale(var22, var22);
               var0.blit(
                  RenderPipelines.GUI_TEXTURED,
                  com.larpclient.n.o(),
                  -32,
                  -32,
                  0.0F,
                  0.0F,
                  64,
                  64,
                  64,
                  64,
                  64,
                  64,
                  gb.n(-855310, var1.dizzy() * (0.75 + 0.25 * var14))
               );
            } finally {
               var0.pose().popMatrix();
            }
         }

         var11++;
         if (var6 != 0) {
            break;
         }
      }
   }

   private boolean w(Minecraft var1) {
      int var3;
      label30: {
         qv var6;
         label32: {
            var3 = bk.U;
            int var2 = p4.J;
            int var10000 = this.T;
            if (var2 == 0) {
               if (this.T == var3) {
                  return false;
               }

               var6 = this;
               if (var2 != 0) {
                  break label32;
               }

               var10000 = this.b;
            }

            if (var10000 != var3) {
               break label30;
            }

            var6 = this;
         }

         if (var6.k != null) {
            return true;
         }
      }

      try {
         EntityModelSet var4 = var1.getEntityModels();
         this.k = new s(var4.bakeLayer(ModelLayers.PLAYER));
         this.c = new s(var4.bakeLayer(ModelLayers.PLAYER_SLIM));
         this.d = new PlayerCapeModel(var4.bakeLayer(ModelLayers.PLAYER_CAPE));
         this.b = var3;
         gw.C(a(-23870, -26502), "Account skin preview ready; native wide/slim models and cape, resource generation {}", var3);
         return true;
      } catch (RuntimeException var5) {
         this.k = this.c = null;
         this.d = null;
         this.T = var3;
         gw.F("Menu", "Account model bake failed; showing the account portrait until reopen or resource reload", var5);
         return false;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void V(GuiGraphicsExtractor var0, float var1, int var2, float var3, double var4) {
      int var10000 = p4.J;
      var0.pose().pushMatrix();
      int var6 = var10000;
      boolean var10 = false /* VF: Semaphore variable */;

      try {
         var10 = true;
         var0.pose().translate(var1, var2);
         var0.pose().scale(1.0F, 0.13F);
         int var7 = 8;

         while (true) {
            if (var7 >= 1) {
               if (var6 != 0) {
                  var10 = false;
                  return;
               }

               qo.E(var0, 0, 0, Math.max(1, Math.round(var3 * var7 / 8.0F)), gb.b(110663832, var4));
               var7--;
               if (var6 == 0) {
                  continue;
               }

               var10 = false;
               break;
            }

            var10 = false;
            break;
         }
      } finally {
         if (var10) {
            var0.pose().popMatrix();
         }
      }

      var0.pose().popMatrix();
   }

   public void D() {
      this.O.L();
   }

   public void G(boolean var1) {
      this.k = this.c = null;
      this.d = null;
      this.n = null;
      this.p = null;
      this.b = this.T = -1;
      this.O.J(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
