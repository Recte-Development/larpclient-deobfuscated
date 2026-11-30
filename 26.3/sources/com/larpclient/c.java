package com.larpclient;

import com.larpclient.update.UpdateLayout;
import com.mojang.realmsclient.RealmsMainScreen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.InputType;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class c extends Screen implements qd {
   private static  m9.i k;
   private static  p4.r r;
   private static  String V;
   private static  ri.j z;
   private static final float i = 0.45F;
   private static final float d = 1.1F;
   private final m9 s;
   private final bj j;
   private final List<ke> M;
   private final List<c.d> R;
   private hb t;
   private ke G;
   private ke F;
   private ke h;
   private ke g;
   private ke q;
   private UpdateLayout.Notice C;
   private boolean e;
   private boolean Z;
   private boolean u;
   private m9.l E;
   private final kv p;
   private final qv n;
   private final ad b;
   private static  String[] a;
   private static  String[] c;

   public c() {
      super(Component.literal("Larp Client"));
      this.s = k.V();
      this.j = new bj(this.s.y());
      this.M = new ArrayList<>();
      this.R = new ArrayList<>();
      this.p = new kv();
      this.n = new qv(r.w());
      this.b = new ad(this);
   }

   public static boolean j() {
      return mz.I();
   }

   protected void init() {
      boolean var10000 = mz.Y;
      this.t = hb.calculate(this.width, this.height, (int)Math.ceil(ri.r("Larp Client", z) * 1.375F));
      boolean var1 = var10000;
      c var6 = this;
      if (!var1) {
         this.K();
         this.M.clear();
         if (!this.J().T) {
            this.s.w();
         }

         var6 = this;
      }

      if (!var1) {
         if (!var6.J().T) {
            this.j.C();
         }

         this.G = (ke)this.addRenderableWidget(
            new ke(Component.translatable("menu.singleplayer"), ke.a.x, () -> this.M(new SelectWorldScreen(this)), this.t.navigation(0))
         );
         this.addRenderableWidget(new ke(Component.translatable("menu.multiplayer"), ke.a.x, () -> this.M(new JoinMultiplayerScreen(this)), this.t.navigation(1)));
         this.addRenderableWidget(new ke(Component.translatable("menu.online"), ke.a.x, () -> this.M(new RealmsMainScreen(this)), this.t.navigation(2)));
         this.addRenderableWidget(
            new ke(Component.literal("Minecraft Settings"), ke.a.w, () -> this.M(new OptionsScreen(this, this.minecraft.options)), this.t.navigation(3))
         );
         this.addRenderableWidget(new ke(Component.literal("Client"), ke.a.w, () -> this.M(new p1(this)), this.t.navigation(4)));
         this.addRenderableWidget(new ke(Component.translatable("menu.quit"), ke.a.l, this.minecraft::stop, this.t.navigation(5)));
         var6 = this;
      }

      p4.d var2 = qv.E(var6.t);
      this.h = (ke)this.addRenderableWidget(
         new ke(
            Component.literal("Switch Microsoft account: " + this.minecraft.getUser().getName()),
            ke.a.K,
            this.b::j,
            var2.visible() ? var2.name() : this.t.account()
         )
      );
      this.b.W(new b5.r(this.h.getX(), this.h.getY(), this.h.getWidth(), this.h.getHeight()));
      this.h.V = var1x -> {
         String var3x = ri.S(this.minecraft.getUser().getName(), this.h.getWidth() - 32, ri.j.M);
         boolean var10000x = mz.Y;
         int var4x = ri.k(var3x, ri.j.M);
         int var5x = this.h.getX() + (this.h.getWidth() - var4x - 14) / 2;
         boolean var2x = var10000x;
         GuiGraphicsExtractor var8 = var1x;
         String var10001 = var3x;
         if (!var2x) {
            ri.N(var1x, var3x, var5x, this.h.getY() + 4, gb.b(-1513240, this.h.e()), ri.j.M);
            var8 = var1x;
            var10001 = this.b.c() ? "chevron-up" : "chevron-down";
         }

         p9.u(var8, p9.K(var10001), var5x + var4x + 5, this.h.getY() + 4, 9, gb.b(-5592406, this.h.e()));
         double var6x = this.h.t();
         ke.W(
            var1x,
            this.h.getX() + this.h.getWidth() / 2.0F,
            this.h.getY() + 17,
            (float)(20.0 + (var4x + 14 - 20) * var6x),
            gb.b(gb.o(-11447983, -4342339, var6x), this.h.e())
         );
      };
      Iterator var3 = this.children().iterator();

      while (true) {
         if (var3.hasNext()) {
            GuiEventListener var4 = (GuiEventListener)var3.next();
            if (var1) {
               break;
            }

            label44: {
               GuiEventListener var7 = var4;
               if (!var1) {
                  if (!(var4 instanceof ke)) {
                     break label44;
                  }

                  var7 = var4;
               }

               ke var5 = (ke)var7;
               if (var5 != this.h) {
                  this.M.add(var5);
               }
            }

            if (!var1) {
               continue;
            }
         }

         this.F = (ke)this.addRenderableWidget(new ke(Component.literal("Press to enter"), ke.a.x, this::I, m9.Z(this.width, this.height)));
         this.C = UpdateLayout.notice(this.width, this.height);
         this.g = (ke)this.addRenderableWidget(new ke(Component.literal("View update"), ke.a.w, () -> {
            mz.y();
            this.M(p1.P(this, "Updates"));
         }, this.C.open()));
         this.q = (ke)this.addRenderableWidget(new ke(Component.literal("Later"), ke.a.l, mz::y, this.C.later()));
         this.L();
         gw.a("Menu", "Text navigation initialized at {}x{}; bordered labels, Realms under Multiplayer, direct Minecraft options", this.width, this.height);
         break;
      }
   }

   protected void setInitialFocus() {
      boolean var1 = mz.Y;
      c var10000 = this;
      if (!var1) {
         if (!this.s.V()) {
            var10000 = this;
            if (!var1) {
               if (this.s.y()) {
                  this.setInitialFocus(this.F);
                  if (!var1) {
                     return;
                  }
               }

               var10000 = this;
            }

            var10000.clearFocus();
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.minecraft.getLastInputType().isKeyboard()) {
            this.setInitialFocus(this.G);
            if (!var1) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.clearFocus();
   }

   public void extractRenderState(GuiGraphicsExtractor param1, int param2, int param3, float param4) {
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
      // 000: getstatic com/larpclient/mz.Y Z
      // 003: istore 5
      // 005: aload 0
      // 006: iload 5
      // 008: ifne 03e
      // 00b: invokevirtual com/larpclient/c.o ()Lcom/larpclient/m9;
      // 00e: pop
      // 00f: aload 0
      // 010: invokevirtual com/larpclient/c.J ()Lcom/larpclient/kz;
      // 013: getfield com/larpclient/kz.T Z
      // 016: ifeq 03d
      // 019: aload 0
      // 01a: iload 5
      // 01c: ifne 03e
      // 01f: getfield com/larpclient/c.j Lcom/larpclient/bj;
      // 022: invokevirtual com/larpclient/bj.e ()Z
      // 025: ifeq 03d
      // 028: aload 0
      // 029: getfield com/larpclient/c.j Lcom/larpclient/bj;
      // 02c: aload 1
      // 02d: aload 0
      // 02e: getfield com/larpclient/c.width I
      // 031: aload 0
      // 032: getfield com/larpclient/c.height I
      // 035: aload 0
      // 036: invokevirtual com/larpclient/c.m ()Z
      // 039: invokevirtual com/larpclient/bj.g (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIZ)V
      // 03c: return
      // 03d: aload 0
      // 03e: invokevirtual com/larpclient/c.A ()Z
      // 041: istore 6
      // 043: iload 5
      // 045: aload 0
      // 046: getfield com/larpclient/c.s Lcom/larpclient/m9;
      // 049: aload 0
      // 04a: getfield com/larpclient/c.t Lcom/larpclient/hb;
      // 04d: aload 0
      // 04e: invokevirtual com/larpclient/c.m ()Z
      // 051: invokevirtual com/larpclient/m9.I (Lcom/larpclient/hb;Z)Lcom/larpclient/m9$t;
      // 054: astore 7
      // 056: ifne 078
      // 059: aload 0
      // 05a: invokevirtual com/larpclient/c.J ()Lcom/larpclient/kz;
      // 05d: getfield com/larpclient/kz.m Z
      // 060: ifeq 074
      // 063: aload 0
      // 064: iload 5
      // 066: ifne 079
      // 069: invokevirtual com/larpclient/c.m ()Z
      // 06c: ifeq 074
      // 06f: aload 0
      // 070: aload 1
      // 071: invokevirtual com/larpclient/c.j (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 074: aload 1
      // 075: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.nextStratum ()V
      // 078: aload 0
      // 079: getfield com/larpclient/c.s Lcom/larpclient/m9;
      // 07c: aload 0
      // 07d: getfield com/larpclient/c.t Lcom/larpclient/hb;
      // 080: aload 0
      // 081: invokevirtual com/larpclient/c.m ()Z
      // 084: invokevirtual com/larpclient/m9.P (Lcom/larpclient/hb;Z)Lcom/larpclient/m9$u;
      // 087: astore 8
      // 089: aload 8
      // 08b: invokevirtual com/larpclient/m9$u.alpha ()D
      // 08e: iload 5
      // 090: ifne 0d6
      // 093: dconst_0
      // 094: dcmpl
      // 095: ifle 0a3
      // 098: aload 0
      // 099: aload 1
      // 09a: aload 8
      // 09c: invokevirtual com/larpclient/c.y (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lcom/larpclient/m9$u;)V
      // 09f: aload 1
      // 0a0: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.nextStratum ()V
      // 0a3: aload 1
      // 0a4: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0a7: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 0aa: pop
      // 0ab: aload 1
      // 0ac: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0af: aload 7
      // 0b1: invokevirtual com/larpclient/m9$t.x ()D
      // 0b4: d2f
      // 0b5: aload 7
      // 0b7: invokevirtual com/larpclient/m9$t.y ()D
      // 0ba: d2f
      // 0bb: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 0be: pop
      // 0bf: aload 1
      // 0c0: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0c3: aload 7
      // 0c5: invokevirtual com/larpclient/m9$t.rotation ()D
      // 0c8: d2f
      // 0c9: invokevirtual org/joml/Matrix3x2fStack.rotate (F)Lorg/joml/Matrix3x2f;
      // 0cc: pop
      // 0cd: aload 7
      // 0cf: invokevirtual com/larpclient/m9$t.size ()D
      // 0d2: ldc2_w 64.0
      // 0d5: ddiv
      // 0d6: d2f
      // 0d7: fstore 9
      // 0d9: aload 7
      // 0db: invokevirtual com/larpclient/m9$t.size ()D
      // 0de: ldc2_w 64.0
      // 0e1: ddiv
      // 0e2: aload 7
      // 0e4: invokevirtual com/larpclient/m9$t.stretch ()D
      // 0e7: dmul
      // 0e8: d2f
      // 0e9: fstore 10
      // 0eb: aload 1
      // 0ec: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 0ef: fload 9
      // 0f1: fload 10
      // 0f3: invokevirtual org/joml/Matrix3x2fStack.scale (FF)Lorg/joml/Matrix3x2f;
      // 0f6: pop
      // 0f7: bipush 0
      // 0f8: istore 11
      // 0fa: iload 11
      // 0fc: bipush 16
      // 0fe: if_icmpge 17e
      // 101: iload 11
      // 103: i2d
      // 104: ldc2_w 3.141592653589793
      // 107: dmul
      // 108: ldc2_w 8.0
      // 10b: ddiv
      // 10c: dstore 12
      // 10e: aload 1
      // 10f: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 112: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 115: pop
      // 116: aload 1
      // 117: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 11a: dload 12
      // 11c: invokestatic java/lang/Math.cos (D)D
      // 11f: ldc2_w 1.100000023841858
      // 122: dmul
      // 123: fload 9
      // 125: f2d
      // 126: ddiv
      // 127: d2f
      // 128: dload 12
      // 12a: invokestatic java/lang/Math.sin (D)D
      // 12d: ldc2_w 1.100000023841858
      // 130: dmul
      // 131: fload 10
      // 133: f2d
      // 134: ddiv
      // 135: d2f
      // 136: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 139: pop
      // 13a: aload 1
      // 13b: getstatic net/minecraft/client/renderer/RenderPipelines.GUI_TEXTURED Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 13e: invokestatic com/larpclient/n.o ()Lnet/minecraft/resources/Identifier;
      // 141: bipush -32
      // 143: bipush -32
      // 145: fconst_0
      // 146: fconst_0
      // 147: bipush 64
      // 149: bipush 64
      // 14b: bipush 64
      // 14d: bipush 64
      // 14f: bipush 64
      // 151: bipush 64
      // 153: ldc_w -16777216
      // 156: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.blit (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIIIII)V
      // 159: aload 1
      // 15a: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 15d: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 160: iload 5
      // 162: ifne 1a4
      // 165: pop
      // 166: goto 176
      // 169: astore 14
      // 16b: aload 1
      // 16c: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 16f: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 172: pop
      // 173: aload 14
      // 175: athrow
      // 176: iinc 11 1
      // 179: iload 5
      // 17b: ifeq 0fa
      // 17e: aload 1
      // 17f: getstatic net/minecraft/client/renderer/RenderPipelines.GUI_TEXTURED Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 182: invokestatic com/larpclient/n.o ()Lnet/minecraft/resources/Identifier;
      // 185: bipush -32
      // 187: bipush -32
      // 189: fconst_0
      // 18a: fconst_0
      // 18b: bipush 64
      // 18d: bipush 64
      // 18f: bipush 64
      // 191: bipush 64
      // 193: bipush 64
      // 195: bipush 64
      // 197: ldc_w -855310
      // 19a: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.blit (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIIIII)V
      // 19d: aload 1
      // 19e: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 1a1: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 1a4: pop
      // 1a5: goto 1b5
      // 1a8: astore 15
      // 1aa: aload 1
      // 1ab: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 1ae: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 1b1: pop
      // 1b2: aload 15
      // 1b4: athrow
      // 1b5: aload 0
      // 1b6: getfield com/larpclient/c.s Lcom/larpclient/m9;
      // 1b9: aload 0
      // 1ba: invokevirtual com/larpclient/c.m ()Z
      // 1bd: invokevirtual com/larpclient/m9.Y (Z)Lcom/larpclient/m9$q;
      // 1c0: astore 9
      // 1c2: iload 5
      // 1c4: ifne 255
      // 1c7: aload 0
      // 1c8: getfield com/larpclient/c.s Lcom/larpclient/m9;
      // 1cb: invokevirtual com/larpclient/m9.V ()Z
      // 1ce: ifne 227
      // 1d1: aload 9
      // 1d3: invokevirtual com/larpclient/m9$q.alpha ()D
      // 1d6: dconst_0
      // 1d7: dcmpl
      // 1d8: iload 5
      // 1da: ifne 257
      // 1dd: ifle 227
      // 1e0: aload 0
      // 1e1: aload 1
      // 1e2: aload 0
      // 1e3: getfield com/larpclient/c.width I
      // 1e6: i2f
      // 1e7: fconst_2
      // 1e8: fdiv
      // 1e9: aload 0
      // 1ea: getfield com/larpclient/c.height I
      // 1ed: i2d
      // 1ee: ldc2_w 0.48
      // 1f1: dmul
      // 1f2: aload 0
      // 1f3: getfield com/larpclient/c.height I
      // 1f6: i2d
      // 1f7: ldc2_w 0.16
      // 1fa: dmul
      // 1fb: ldc2_w 30.0
      // 1fe: ldc2_w 86.0
      // 201: invokestatic java/lang/Math.clamp (DDD)D
      // 204: ldc2_w 2.0
      // 207: ddiv
      // 208: dadd
      // 209: ldc2_w 14.0
      // 20c: dadd
      // 20d: d2f
      // 20e: ldc_w 1.65
      // 211: aload 0
      // 212: getfield com/larpclient/c.t Lcom/larpclient/hb;
      // 215: invokevirtual com/larpclient/hb.brandScale ()F
      // 218: ldc_w 0.15
      // 21b: fadd
      // 21c: invokestatic java/lang/Math.min (FF)F
      // 21f: aload 9
      // 221: invokevirtual com/larpclient/m9$q.alpha ()D
      // 224: invokevirtual com/larpclient/c.i (Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFFD)V
      // 227: aload 0
      // 228: getfield com/larpclient/c.n Lcom/larpclient/qv;
      // 22b: aload 1
      // 22c: aload 0
      // 22d: getfield com/larpclient/c.t Lcom/larpclient/hb;
      // 230: aload 0
      // 231: getfield com/larpclient/c.s Lcom/larpclient/m9;
      // 234: aload 0
      // 235: getfield com/larpclient/c.p Lcom/larpclient/kv;
      // 238: iload 2
      // 239: iload 3
      // 23a: aload 0
      // 23b: invokevirtual com/larpclient/c.m ()Z
      // 23e: aload 0
      // 23f: invokevirtual com/larpclient/c.J ()Lcom/larpclient/kz;
      // 242: getfield com/larpclient/kz.T Z
      // 245: invokevirtual com/larpclient/qv.i (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lcom/larpclient/hb;Lcom/larpclient/m9;Lcom/larpclient/kv;IIZZ)V
      // 248: aload 0
      // 249: invokevirtual com/larpclient/c.Q ()V
      // 24c: aload 1
      // 24d: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.nextStratum ()V
      // 250: aload 0
      // 251: aload 1
      // 252: invokevirtual com/larpclient/c.X (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 255: iload 6
      // 257: iload 5
      // 259: ifne 293
      // 25c: ifne 291
      // 25f: aload 0
      // 260: getfield com/larpclient/c.b Lcom/larpclient/ad;
      // 263: invokevirtual com/larpclient/ad.c ()Z
      // 266: iload 5
      // 268: ifne 293
      // 26b: ifne 291
      // 26e: aload 0
      // 26f: invokevirtual com/larpclient/c.M ()Z
      // 272: iload 5
      // 274: ifne 293
      // 277: ifeq 291
      // 27a: aload 0
      // 27b: iload 2
      // 27c: i2d
      // 27d: iload 3
      // 27e: i2d
      // 27f: invokevirtual com/larpclient/c.O (DD)Z
      // 282: iload 5
      // 284: ifne 293
      // 287: ifeq 291
      // 28a: aload 1
      // 28b: getstatic com/mojang/blaze3d/platform/cursor/CursorTypes.POINTING_HAND Lcom/mojang/blaze3d/platform/cursor/CursorType;
      // 28e: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.requestCursor (Lcom/mojang/blaze3d/platform/cursor/CursorType;)V
      // 291: iload 6
      // 293: iload 5
      // 295: ifne 2a7
      // 298: ifne 2db
      // 29b: aload 0
      // 29c: iload 5
      // 29e: ifne 2ab
      // 2a1: getfield com/larpclient/c.b Lcom/larpclient/ad;
      // 2a4: invokevirtual com/larpclient/ad.c ()Z
      // 2a7: ifne 2db
      // 2aa: aload 0
      // 2ab: iload 5
      // 2ad: ifne 2ba
      // 2b0: getfield com/larpclient/c.n Lcom/larpclient/qv;
      // 2b3: invokevirtual com/larpclient/qv.A ()Z
      // 2b6: ifne 2db
      // 2b9: aload 0
      // 2ba: getfield com/larpclient/c.s Lcom/larpclient/m9;
      // 2bd: invokevirtual com/larpclient/m9.V ()Z
      // 2c0: iload 5
      // 2c2: ifne 2d8
      // 2c5: ifne 2d7
      // 2c8: aload 0
      // 2c9: getfield com/larpclient/c.s Lcom/larpclient/m9;
      // 2cc: invokevirtual com/larpclient/m9.y ()Z
      // 2cf: iload 5
      // 2d1: ifne 2d8
      // 2d4: ifeq 2db
      // 2d7: bipush 1
      // 2d8: goto 2dc
      // 2db: bipush 0
      // 2dc: istore 10
      // 2de: aload 0
      // 2df: iload 10
      // 2e1: iload 5
      // 2e3: ifne 2ea
      // 2e6: ifeq 2ed
      // 2e9: iload 2
      // 2ea: goto 2ee
      // 2ed: bipush -1
      // 2ee: iload 10
      // 2f0: iload 5
      // 2f2: ifne 2f9
      // 2f5: ifeq 2fc
      // 2f8: iload 3
      // 2f9: goto 2fd
      // 2fc: bipush -1
      // 2fd: invokevirtual com/larpclient/c.S (II)V
      // 300: aload 0
      // 301: aload 1
      // 302: iload 10
      // 304: iload 5
      // 306: ifne 30d
      // 309: ifeq 310
      // 30c: iload 2
      // 30d: goto 311
      // 310: bipush -1
      // 311: iload 10
      // 313: iload 5
      // 315: ifne 31c
      // 318: ifeq 31f
      // 31b: iload 3
      // 31c: goto 320
      // 31f: bipush -1
      // 320: fload 4
      // 322: invokespecial net/minecraft/client/gui/screens/Screen.extractRenderState (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V
      // 325: aload 0
      // 326: getfield com/larpclient/c.n Lcom/larpclient/qv;
      // 329: aload 1
      // 32a: invokevirtual com/larpclient/qv.q (Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V
      // 32d: aload 0
      // 32e: getfield com/larpclient/c.n Lcom/larpclient/qv;
      // 331: invokevirtual com/larpclient/qv.A ()Z
      // 334: iload 5
      // 336: ifne 34a
      // 339: ifeq 348
      // 33c: aload 1
      // 33d: getstatic com/mojang/blaze3d/platform/cursor/CursorTypes.RESIZE_ALL Lcom/mojang/blaze3d/platform/cursor/CursorType;
      // 340: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.requestCursor (Lcom/mojang/blaze3d/platform/cursor/CursorType;)V
      // 343: iload 5
      // 345: ifeq 37b
      // 348: iload 6
      // 34a: iload 5
      // 34c: ifne 38c
      // 34f: ifne 37b
      // 352: aload 0
      // 353: iload 5
      // 355: ifne 37c
      // 358: getfield com/larpclient/c.b Lcom/larpclient/ad;
      // 35b: invokevirtual com/larpclient/ad.c ()Z
      // 35e: ifne 37b
      // 361: aload 0
      // 362: iload 5
      // 364: ifne 37c
      // 367: getfield com/larpclient/c.n Lcom/larpclient/qv;
      // 36a: iload 2
      // 36b: i2d
      // 36c: iload 3
      // 36d: i2d
      // 36e: invokevirtual com/larpclient/qv.H (DD)Z
      // 371: ifeq 37b
      // 374: aload 1
      // 375: getstatic com/mojang/blaze3d/platform/cursor/CursorTypes.POINTING_HAND Lcom/mojang/blaze3d/platform/cursor/CursorType;
      // 378: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.requestCursor (Lcom/mojang/blaze3d/platform/cursor/CursorType;)V
      // 37b: aload 0
      // 37c: iload 5
      // 37e: ifne 390
      // 381: getfield com/larpclient/c.b Lcom/larpclient/ad;
      // 384: aload 1
      // 385: iload 2
      // 386: iload 3
      // 387: invokevirtual com/larpclient/ad.H (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 38a: iload 6
      // 38c: ifeq 3a3
      // 38f: aload 0
      // 390: getfield com/larpclient/c.j Lcom/larpclient/bj;
      // 393: aload 1
      // 394: aload 0
      // 395: getfield com/larpclient/c.width I
      // 398: aload 0
      // 399: getfield com/larpclient/c.height I
      // 39c: aload 0
      // 39d: invokevirtual com/larpclient/c.m ()Z
      // 3a0: invokevirtual com/larpclient/bj.g (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIZ)V
      // 3a3: return
      // try (134 -> 169): 176 null
      // try (176 -> 177): 176 null
      // try (80 -> 201): 206 null
      // try (206 -> 207): 206 null
   }

   private void X(GuiGraphicsExtractor var1) {
      boolean var2 = mz.Y;
      c var10000 = this;
      if (!var2) {
         if (this.g == null) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.g.visible) {
            return;
         }

         mz.W();
         var10000 = this;
      }

      if (!var2) {
         if (var10000.C.compact()) {
            return;
         }

         var10000 = this;
      }

      b5.r var3 = var10000.C.surface();
      bo.a(var1, var3.x(), var3.y(), var3.width(), var3.height(), 5.0F, -451208421);
      ri.N(var1, ri.u(mz.H(), var3.width() - 16), var3.x() + 8, var3.y() + 9, -2171170, ri.j.P);
      String var4 = mz.d();
      ri.G(var1, ri.u(var4, var3.width() - 16), var3.x() + 8, var3.y() + 25, -6513508);
   }

   private void i(GuiGraphicsExtractor var1, float var2, float var3, float var4, double var5) {
      float var7 = var4 * 1.375F;
      var1.pose().pushMatrix();

      try {
         var1.pose().translate(var2 - ri.r("Larp Client", z) * var7 / 2.0F, var3 + 4.5F * var4 - 4.6F * var7);
         var1.pose().scale(var7, var7);
         ri.F(var1, "Larp Client", 0, 0, gb.b(-1644826, var5), gb.b(-16777216, var5), 0.45F, z);
      } finally {
         var1.pose().popMatrix();
      }
   }

   private void y(GuiGraphicsExtractor var1, m9.u var2) {
      b5.r var4 = this.t.title();
      boolean var10000 = mz.Y;
      float var5 = this.t.brandScale() * 1.375F;
      boolean var3 = var10000;
      float var6 = (float)(var4.y() + var4.height() / 2.0 - 4.6F * var5 + var2.lift());
      if (!var3) {
         label38:
         if (!(var2.clip() <= var2.x())) {
            c var17 = this;
            if (!var3) {
               if (this.R.isEmpty()) {
                  break label38;
               }

               var17 = this;
            }

            for (c.d var8 : var17.R) {
               double var9 = var2.x() + var8.x() * var5;
               double var11 = Math.max(1.0F, var8.width() * var5);
               double var13 = Math.clamp((var9 + var11 - var2.clip()) / var11, 0.0, 1.0);
               double var15 = var2.alpha() * var13 * var13 * (3.0 - 2.0 * var13);
               if (!var3) {
                  if (var15 < 0.016) {
                     continue;
                  }

                  C(var1, var8.text(), (float)var9, var6, var5, var15);
               }

               if (var3) {
                  break;
               }
            }

            return;
         }

         C(var1, "Larp Client", (float)var2.x(), var6, var5, var2.alpha());
      }
   }

   private static void C(GuiGraphicsExtractor var0, String var1, float var2, float var3, float var4, double var5) {
      var0.pose().pushMatrix();

      try {
         var0.pose().translate(var2, var3);
         var0.pose().scale(var4, var4);
         ri.F(var0, var1, 0, 0, gb.b(-1644826, var5), gb.b(-16777216, var5), 0.45F, z);
      } finally {
         var0.pose().popMatrix();
      }
   }

   private void K() {
      boolean var10000 = mz.Y;
      this.R.clear();
      float var2 = 0.0F;
      boolean var1 = var10000;
      int var3 = 0;

      while (var3 < "Larp Client".length()) {
         int var4 = "Larp Client".codePointAt(var3);
         String var5 = "Larp Client".substring(var3, var3 + Character.charCount(var4));
         var3 += var5.length();
         float var6 = ri.r(var5, z);
         this.R.add(new c.d(var5, var2, var6));
         var2 += var6;
         if (var1) {
            break;
         }
      }
   }

   private void j(GuiGraphicsExtractor param1) {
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
      // 00: getstatic com/larpclient/mz.Y Z
      // 03: bipush 0
      // 04: istore 3
      // 05: istore 2
      // 06: iload 3
      // 07: bipush 12
      // 09: if_icmpge b3
      // 0c: aload 0
      // 0d: getfield com/larpclient/c.s Lcom/larpclient/m9;
      // 10: iload 3
      // 11: aload 0
      // 12: getfield com/larpclient/c.t Lcom/larpclient/hb;
      // 15: invokevirtual com/larpclient/m9.b (ILcom/larpclient/hb;)Lcom/larpclient/m9$o;
      // 18: astore 4
      // 1a: aload 4
      // 1c: invokevirtual com/larpclient/m9$o.alpha ()D
      // 1f: iload 2
      // 20: ifne 5e
      // 23: dconst_0
      // 24: dcmpg
      // 25: ifgt 2b
      // 28: goto ac
      // 2b: aload 1
      // 2c: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 2f: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 32: pop
      // 33: aload 1
      // 34: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 37: aload 4
      // 39: invokevirtual com/larpclient/m9$o.x ()D
      // 3c: d2f
      // 3d: aload 4
      // 3f: invokevirtual com/larpclient/m9$o.y ()D
      // 42: d2f
      // 43: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 46: pop
      // 47: aload 1
      // 48: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 4b: aload 4
      // 4d: invokevirtual com/larpclient/m9$o.rotation ()D
      // 50: d2f
      // 51: invokevirtual org/joml/Matrix3x2fStack.rotate (F)Lorg/joml/Matrix3x2f;
      // 54: pop
      // 55: aload 4
      // 57: invokevirtual com/larpclient/m9$o.size ()D
      // 5a: ldc2_w 64.0
      // 5d: ddiv
      // 5e: d2f
      // 5f: fstore 5
      // 61: aload 1
      // 62: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 65: fload 5
      // 67: fload 5
      // 69: invokevirtual org/joml/Matrix3x2fStack.scale (FF)Lorg/joml/Matrix3x2f;
      // 6c: pop
      // 6d: aload 1
      // 6e: getstatic net/minecraft/client/renderer/RenderPipelines.GUI_TEXTURED Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;
      // 71: invokestatic com/larpclient/n.o ()Lnet/minecraft/resources/Identifier;
      // 74: bipush -32
      // 76: bipush -32
      // 78: fconst_0
      // 79: fconst_0
      // 7a: bipush 64
      // 7c: bipush 64
      // 7e: bipush 64
      // 80: bipush 64
      // 82: bipush 64
      // 84: bipush 64
      // 86: ldc_w -1513240
      // 89: aload 4
      // 8b: invokevirtual com/larpclient/m9$o.alpha ()D
      // 8e: invokestatic com/larpclient/gb.n (ID)I
      // 91: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.blit (Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIIIII)V
      // 94: aload 1
      // 95: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // 98: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 9b: pop
      // 9c: goto ac
      // 9f: astore 6
      // a1: aload 1
      // a2: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
      // a5: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // a8: pop
      // a9: aload 6
      // ab: athrow
      // ac: iinc 3 1
      // af: iload 2
      // b0: ifeq 06
      // b3: return
      // try (26 -> 73): 78 null
      // try (78 -> 79): 78 null
   }

   private void S(int var1, int var2) {
      double var21 = 0;

      ke var4 = null;
      boolean var3 = mz.Y;
      ArrayList var5 = new ArrayList();

      for (GuiEventListener var7 : this.children()) {
         label131: {
            GuiEventListener var10000 = var7;
            if (!var3) {
               if (!(var7 instanceof ke)) {
                  break label131;
               }

               var10000 = var7;
            }

            ke var8 = (ke)var10000;
            ke var18 = var8;
            if (!var3) {
               if (var8 == this.h) {
                  break label131;
               }

               var18 = var8;
            }

            if (!var3) {
               if (!var18.visible) {
                  break label131;
               }

               var18 = var8;
            }

            if (!var3 && var18.active) {
               var5.add(var8);
            }
         }

         if (var3) {
            break;
         }
      }

      double var14;
      Iterator var22;
      label99: {
         label98: {
            var14 = Double.POSITIVE_INFINITY;
            int var19 = var1;
            if (!var3) {
               if (var1 < 0) {
                  break label98;
               }

               var19 = var2;
            }

            if (var19 >= 0) {
               double var15 = Double.POSITIVE_INFINITY;
               Iterator var10 = var5.iterator();

               label84: {
                  while (var10.hasNext()) {
                     ke var11 = (ke)var10.next();
                     if (var3) {
                        break label84;
                     }

                     label80: {
                        ke var20 = var11;
                        if (!var3) {
                           if (var11.isMouseOver(var1, var2)) {
                              var21 = -1.0;
                              break label80;
                           }

                           var20 = var11;
                        }

                        var21 = var20.Q(var1, var2);
                     }

                     label74: {
                        double var12 = var21;
                        if (!var3) {
                           if (!(var12 < var15)) {
                              break label74;
                           }

                           var15 = var12;
                        }

                        var4 = var11;
                     }

                     if (var3) {
                        break;
                     }
                  }

                  var10 = var5.iterator();
               }

               while (var10.hasNext()) {
                  var22 = var10;
                  if (var3) {
                     break label99;
                  }

                  ke var17 = (ke)var10.next();
                  if (var17 != var4) {
                     var14 = Math.min(var14, var17.Q(var1, var2));
                  }

                  if (var3) {
                     break;
                  }
               }
            }
         }

         var22 = var5.iterator();
      }

      Iterator var16 = var22;

      while (var16.hasNext()) {
         ke var9 = (ke)var16.next();
         var9.P(var9 == var4, var14);
         if (var3) {
            break;
         }
      }
   }

   private kz J() {
      return mz.c();
   }

   private void M(Screen var1) {
      label29: {
         boolean var2 = mz.Y;
         Screen var10000 = var1;
         if (!var2) {
            if (var1 instanceof p1 var3) {
               var3.w();
               if (!var2) {
                  break label29;
               }
            }

            var10000 = var1;
         }

         label20: {
            if (!var2) {
               if (!(var10000 instanceof hw)) {
                  break label20;
               }

               var10000 = var1;
            }

            hw var4 = (hw)var10000;
            var4.larpOpenMenuPopup();
            if (!var2) {
               break label29;
            }
         }

         gw.b("Menu", "Popup hook unavailable for {}; opening destination directly", var1.getClass().getSimpleName());
      }

      gw.a("Menu", "Opening {} with the shared {} ms popup", var1.getClass().getSimpleName(), 240);
      this.minecraft.gui.setScreen(var1);
   }

   private boolean m() {
      boolean var1 = mz.Y;
      c var10000 = this;
      if (!var1) {
         if (!this.J().a) {
            return false;
         }

         var10000 = this;
      }

      Object var2 = var10000.J();
      if (!var1) {
         if (((kz)var2).D == pi.p.J) {
            return false;
         }

         var2 = this.minecraft.options.panoramaSpeed().get();
      }

      double var4;
      int var3 = (var4 = (Double)var2 - 0.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
      return (boolean)(var1 ? (var3 != 0) : var3 > 0);
   }

   public m9 o() {
      boolean var1;
      long var2;
      boolean var6;
      label36: {
         label39: {
            this.s.Y(var1x -> gk.A(this.minecraft.getWindow(), var1x));
            var6 = mz.Y;
            var2 = System.nanoTime();
            var1 = var6;
            c var5 = this;
            if (!var1) {
               if (this.minecraft.gui.overlay() != null) {
                  break label39;
               }

               var5 = this;
            }

            var6 = var5.minecraft.isWindowActive();
            if (var1) {
               break label36;
            }

            if (var6) {
               var6 = true;
               break label36;
            }
         }

         var6 = false;
      }

      boolean var4 = var6;
      this.s.D(var2, var4, this.m());
      c var7 = this;
      if (!var1) {
         this.L();
         if (!this.u) {
            if (var1) {
               return this.s;
            }

            if (this.minecraft.gui.overlay() == null) {
               this.u = true;
               gw.C("Menu", "Launch presentation: {}; Enter, Space or click to enter; another press skips motion", this.s.F());
            }
         }

         var7 = this;
      }

      return var7.s;
   }

   private void L() {
      com.larpclient.ke var7 = null;
      com.larpclient.ke var11 = null;
      com.larpclient.ke var15 = null;
      boolean var10 = false;
      boolean var1 = mz.Y;
      c var10000 = this;
      if (!var1) {
         if (this.F == null) {
            return;
         }

         var10000 = this;
      }

      int var13;
      label130: {
         label134: {
            var7 = var10000.F;
            c var10001 = this;
            if (!var1) {
               if (this.s.V()) {
                  break label134;
               }

               var10001 = this;
            }

            double var16;
            var13 = (var16 = var10001.s.V(this.m()).alpha() - 0.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
            if (var1) {
               break label130;
            }

            if (var13 > 0) {
               var13 = 1;
               break label130;
            }
         }

         var13 = 0;
      }

      var7.visible = com.larpclient.DecompiledValues.bool(var13);
      this.F.active = this.s.y();
      this.F.y(this.s.V$m9q(this.m()));
      int var2 = 0;

      label145: {
         while (true) {
            if (var2 < this.M.size()) {
               var10000 = this;
               if (var1) {
                  break;
               }

               ke var3 = this.M.get(var2);
               m9.q var4 = this.s.m(var2);
               var3.y(var4);
               double var17;
               var13 = (var17 = var4.alpha() - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
               if (!var1) {
                  var13 = var13 > 0 ? 1 : 0;
               }

               var3.visible = com.larpclient.DecompiledValues.bool(var13);
               var3.active = this.s.V();
               var2++;
               if (!var1) {
                  continue;
               }
            }

            var10000 = this;
            if (var1) {
               break label145;
            }

            this.Q();
            var10000 = this;
            break;
         }

         if (var10000.g != null) {
            label103: {
               label139: {
                  var10 = this.s.V();
                  if (!var1) {
                     if (!var10) {
                        break label139;
                     }

                     var10 = mz.k();
                  }

                  if (var1) {
                     break label103;
                  }

                  if (var10) {
                     var10 = true;
                     break label103;
                  }
               }

               var10 = false;
            }

            boolean var10002;
            label92: {
               label140: {
                  boolean var5 = var10;
                  var11 = this.g;
                  var15 = this.g;
                  var10002 = var5;
                  if (!var1) {
                     this.g.visible = this.g.active = var5;
                     var11 = this.q;
                     var15 = this.q;
                     if (!var5) {
                        break label140;
                     }

                     var10002 = this.C.compact();
                  }

                  if (var1) {
                     break label92;
                  }

                  if (!var10002) {
                     var10002 = true;
                     break label92;
                  }
               }

               var10002 = false;
            }

            var11.visible = var15.active = var10002;
            this.g.setMessage(Component.literal(this.C.compact() ? mz.H() : mz.q()));
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.E == this.s.F()) {
            return;
         }

         var10000 = this;
      }

      m9.l var6 = var10000.E;
      this.E = this.s.F();
      this.setInitialFocus();
      var10000 = this;
      if (!var1) {
         if (this.s.V()) {
            gw.C("Menu", "Launch reveal settled; native navigation active");
            if (!var1) {
               return;
            }
         }

         var10000 = this;
      }

      if (var10000.s.y() && var6 == m9.l.L) {
         gw.C("Menu", "Entrance replay reached the welcome pose; waiting for entry");
      }
   }

   private void Q() {
      int var3 = 0;
      boolean var1 = mz.Y;
      c var10000 = this;
      if (!var1) {
         if (this.h == null) {
            return;
         }

         var10000 = this;
      }

      label37: {
         label36: {
            label41: {
               if (!var1) {
                  if (!var10000.s.V()) {
                     break label41;
                  }

                  var10000 = this;
               }

               var3 = (p4.y(var10000.t).visible() ? 1 : 0);
               if (var1) {
                  break label37;
               }

               if ((var3 == 0)) {
                  break label36;
               }

               double var4;
               var3 = (var4 = this.n.j() - 1.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
               if (var1) {
                  break label37;
               }

               if ((var3 == 0)) {
                  break label36;
               }
            }

            var3 = 0;
            break label37;
         }

         var3 = 1;
      }

      int var2 = var3;
      this.h.visible = com.larpclient.DecompiledValues.bool(this.h.active = (var2 != 0));
      this.h.y(m9.q.REST);
      this.h.setMessage(Component.literal("Switch Microsoft account: " + this.minecraft.getUser().getName()));
   }

   private void I() {
      boolean var1 = mz.Y;
      c var10000 = this;
      if (!var1) {
         this.o();
         if (!this.s.V(this.m())) {
            return;
         }

         this.clearFocus();
         var10000 = this;
      }

      var10000.L();
      gw.C("Menu", "Entry accepted; logo anticipation and side arc into the lockup, then the wordmark slides out from behind it while the menu staggers in");
   }

   private boolean O(double var1, double var3) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      b5.r var6 = this.t.logo();
      b5.r var7 = this.t.title();
      int var8 = Math.min(var6.x(), var7.x());
      int var9 = Math.min(var6.y(), var7.y());
      boolean var5 = com.larpclient.DecompiledValues.bool(var10000);
      int var10 = Math.max(var6.x() + var6.width(), var7.x() + var7.width());
      int var11 = Math.max(var6.y() + var6.height(), var7.y() + var7.height());
      double var12 = var1;
      if (!var5) {
         if (!(var1 >= var8)) {
            return false;
         }

         var12 = var1;
      }

      label42: {
         int var10001 = var10;
         if (!var5) {
            if (!(var12 < var10)) {
               return false;
            }

            var12 = var3;
            if (var5) {
               break label42;
            }

            var10001 = var9;
         }

         if (!(var12 >= var10001)) {
            return false;
         }

         var12 = var3;
      }

      double var14;
      var10000 = (var14 = var12 - var11) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
      return (boolean)(var5 ? (var10000 != 0) : var10000 < 0);
   }

   private boolean M() {
      boolean var1 = mz.Y;
      c var10000 = this;
      if (!var1) {
         if (!this.s.V()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.J().T) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.j.y();
      return var1 ? var2 : !var2;
   }

   private boolean A() {
      boolean var1 = mz.Y;
      c var10000 = this;
      if (!var1) {
         if (!this.J().T) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.j.y();
      return var1 ? var2 : var2;
   }

   private void J$V() {
      this.F.playDownSound(this.minecraft.getSoundManager());
      this.j.d(this.m());
      this.s.w();
      this.b.A();
      this.L();
      this.setInitialFocus();
   }

   private void Z() {
      this.o();
      this.b.A();
      this.clearFocus();
      this.j.m();
      this.L();
      gw.C("Menu", "Logo clicked; replaying the ASCII launch screen ({})", this.m() ? "animated" : "reduced motion");
   }

   public boolean charTyped(CharacterEvent var1) {
      boolean var2 = mz.Y;
      boolean var10000 = this.b.g(var1);
      if (!var2) {
         if (!var10000) {
            var10000 = super.charTyped(var1);
            if (var2) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean keyPressed(KeyEvent var1) {
      com.larpclient.m9 var9 = null;
      int var7 = 0;
      int var8 = 0;
      boolean var2 = mz.Y;
      c var10000 = this;
      if (!var2) {
         if (this.A()) {
            int var4 = gk.t(var1);
            boolean var10 = this.s.s(var4);
            if (!var2) {
               label72:
               if (!var10) {
                  label70:
                  if (!var2) {
                     if (var4 != 257) {
                        if (var2) {
                           break label70;
                        }

                        if (var4 != 335) {
                           if (var2) {
                              return com.larpclient.DecompiledValues.bool(var4);
                           }

                           if (var4 != 32) {
                              break label72;
                           }
                        }
                     }

                     this.minecraft.setLastInputType(InputType.KEYBOARD_TAB);
                     this.s.D(var4);
                  }

                  this.J$V();
               }

               var10 = true;
            }

            return var10;
         }

         var10000 = this;
      }

      int var5 = (com.larpclient.DecompiledValues.integer(var10000.b.W(var1)));
      if (!var2) {
         if (var5 != 0) {
            return true;
         }

         var5 = gk.t(var1);
      }

      int var3 = var5;
      var10000 = this;
      if (!var2) {
         if (this.s.s(var3)) {
            return true;
         }

         var10000 = this;
      }

      if (!var2) {
         label146: {
            if (!var10000.s.V()) {
               label136: {
                  var7 = var3;
                  label101:
                  if (!var2) {
                     label130: {
                        if (var3 != 257) {
                           var7 = var3;
                           if (var2) {
                              break label101;
                           }

                           if (var3 != 335) {
                              var8 = var3;
                              if (var2) {
                                 break label130;
                              }

                              if (var3 != 32) {
                                 var9 = this.s;
                                 if (var2) {
                                    break label136;
                                 }

                                 var8 = (this.s.y() ? 1 : 0);
                                 break label130;
                              }
                           }
                        }

                        this.minecraft.setLastInputType(InputType.KEYBOARD_TAB);
                        if (var2) {
                           break label146;
                        }

                        this.s.D(var3);
                        var7 = (this.s.y() ? 1 : 0);
                        break label101;
                     }

                     if (var8 == 0) {
                        this.s.d();
                        this.L();
                     }

                     if (var2) {
                        return super.keyPressed(var1);
                     }

                     var9 = this.s;
                     break label136;
                  }

                  if (var7 != 0) {
                     this.F.playDownSound(this.minecraft.getSoundManager());
                     this.I();
                     if (!var2) {
                        return true;
                     }
                  }

                  this.s.d();
                  break label146;
               }

               if (var9.y()) {
                  return true;
               }
            }

            return super.keyPressed(var1);
         }

         this.L();
         return true;
      } else {
         return var10000.keyPressed(var1);
      }
   }

   public boolean keyReleased(KeyEvent var1) {
      boolean var2 = mz.Y;
      boolean var10000 = this.s.u(gk.t(var1));
      if (!var2) {
         if (!var10000) {
            var10000 = super.keyReleased(var1);
            if (var2) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      boolean var3 = mz.Y;
      c var10000 = this;
      if (!var3) {
         if (this.A()) {
            int var8 = gk.z(var1);
            if (!var3) {
               if (var8 == 0) {
                  this.e = true;
                  this.J$V();
               }

               var8 = 1;
            }

            return com.larpclient.DecompiledValues.bool(var8);
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.b.s(var1)) {
            return true;
         }

         var10000 = this;
      }

      int var4 = (com.larpclient.DecompiledValues.integer(var10000.s.V()));
      if (!var3) {
         if (var4 == 0) {
            int var6 = gk.z(var1);
            if (!var3) {
               label68:
               if (var6 == 0) {
                  this.e = true;
                  var10000 = this;
                  if (!var3) {
                     if (this.s.y()) {
                        this.F.playDownSound(this.minecraft.getSoundManager());
                        this.I();
                        if (!var3) {
                           break label68;
                        }
                     }

                     this.s.d();
                     var10000 = this;
                  }

                  var10000.L();
               }

               var6 = 1;
            }

            return com.larpclient.DecompiledValues.bool(var6);
         }

         var4 = gk.z(var1);
      }

      if (!var3) {
         label92: {
            if (var4 == 0) {
               var10000 = this;
               if (var3) {
                  break label92;
               }

               if (this.n.d(var1.x(), var1.y())) {
                  this.Z = true;
                  this.b.A();
                  this.clearFocus();
                  return true;
               }
            }

            var10000 = this;
         }

         var4 = (com.larpclient.DecompiledValues.integer(var10000.mouseClicked(var1, var2)));
      }

      if (!var3) {
         if (var4 != 0) {
            return true;
         }

         var4 = gk.z(var1);
      }

      if (!var3) {
         if (var4 == 0) {
            boolean var9 = this.M();
            if (var3) {
               return var9;
            }

            if (var9) {
               boolean var10 = this.O(var1.x(), var1.y());
               if (var3) {
                  return var10;
               }

               if (var10) {
                  this.e = true;
                  this.F.playDownSound(this.minecraft.getSoundManager());
                  this.Z();
                  return true;
               }
            }
         }

         var4 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var4);
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      int var4 = 0;
      boolean var2;
      c var3;
      label68: {
         var2 = mz.Y;
         int var10000 = gk.z(var1);
         if (!var2) {
            label62: {
               if (var10000 == 0) {
                  var3 = this;
                  if (var2) {
                     break label62;
                  }

                  if (this.Z) {
                     this.Z = false;
                     this.n.y();
                     return true;
                  }
               }

               var3 = this;
            }

            if (var2) {
               break label68;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var3.b.c()));
         }

         if (var10000 != 0) {
            return true;
         }

         var3 = this;
      }

      label53: {
         if (!var2) {
            if (var3.e) {
               var4 = gk.z(var1);
               if (var2) {
                  break label53;
               }

               if (var4 == 0) {
                  this.e = false;
                  return true;
               }
            }

            var3 = this;
         }

         var4 = (var3.s.V() ? 1 : 0);
      }

      if (!var2) {
         if (var4 != 0) {
            boolean var5 = this.A();
            if (var2) {
               return var5;
            }

            if (!var5) {
               byte var6 = (byte)(com.larpclient.DecompiledValues.byteValue(super.mouseReleased(var1)));
               if (var2) {
                  return com.larpclient.DecompiledValues.bool(var6);
               }

               if (var6 == 0) {
                  return false;
               }
            }
         }

         var4 = 1;
      }

      return (var4 != 0);
   }

   public void mouseMoved(double var1, double var3) {
      this.n.Z(var1, var3);
      super.mouseMoved(var1, var3);
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      boolean var10000 = mz.Y;
      this.n.Z(var1.x(), var1.y());
      boolean var6 = var10000;
      var10000 = this.n.A();
      if (!var6) {
         if (!var10000) {
            var10000 = super.mouseDragged(var1, var2, var4);
            if (var6) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public void added() {
      boolean var10001 = mz.Y;
      super.added();
      boolean var1 = var10001;
      String var10000 = a(4626, -1536);
      String var8 = "Main menu opened; atmosphere {}, cinematic entrance {}, quality {}";
      Object[] var10002 = new Object[3];
      Object[] var10003 = var10002;
      byte var10004 = 0;
      String var10005 = this.J().C.s;
      if (!var1) {
         var10002[0] = var10005;
         var10003 = var10002;
         var10004 = 1;
         var10005 = this.J().T ? "on" : "off";
      }

      var10003[var10004] = var10005;
      var10002[2] = this.J().D;
      gw.C(var10000, var8, var10002);
      this.s.Y(var1x -> gk.A(this.minecraft.getWindow(), var1x));
      byte var6 = (byte)(com.larpclient.DecompiledValues.byteValue(this.s.y()));
      if (!var1) {
         if (var6 == 0) {
            return;
         }

         var6 = 3;
      }

      int[] var7 = new int[var6];
      var7[0] = 257;
      var7[1] = 335;
      var7[2] = 32;
      int[] var2 = var7;
      int var3 = var2.length;
      int var4 = 0;

      while (var4 < var3) {
         int var5 = var2[var4];
         if (!var1) {
            if (gk.A(this.minecraft.getWindow(), var5)) {
               this.s.D(var5);
            }

            var4++;
         }

         if (var1) {
            break;
         }
      }
   }

   public void removed() {
      boolean var1 = mz.Y;
      c var10000 = this;
      if (!var1) {
         this.b.A();
         if (!this.s.y()) {
            this.s.d();
         }

         this.Z = false;
         var10000 = this;
      }

      qv var2 = var10000.n;
      boolean var10001 = this.s.y();
      if (!var1) {
         var10001 = !var10001;
      }

      var2.G(var10001);
      super.removed();
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      boolean var9 = mz.Y;
      boolean var10000 = this.b.v(var1, var3, var7);
      if (!var9) {
         if (!var10000) {
            var10000 = super.mouseScrolled(var1, var3, var5, var7);
            if (var9) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean isPauseScreen() {
      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record d(String text, float x, float width) {
   }
}
