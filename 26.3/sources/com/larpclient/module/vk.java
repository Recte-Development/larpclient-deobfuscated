package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.hy;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.qm;
import com.larpclient.rj;
import com.larpclient.loader.fy;
import com.larpclient.loader.features.q2.b3;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.LivingEntity;

public final class vk extends Module implements hy.v, rj.v {
   public static final double z = 1.5;
   public static final double N = 0.75;
   private static vk t;
   private final z m = this.g("Range", "Anchor reach, capped by native block interaction distance", 4.5, 2.0, 6.0, 0.1);
   private final z x = this.g("Delay", "Ticks between confirmed anchor steps", 0.0, 0.0, 20.0, 1.0);
   private final com.larpclient.module.q G = this.M("Auto Switch", "Use hotbar items and restore the selected slot after each step", true);
   private final com.larpclient.module.q e = this.M("Safe Anchor", "Place a block between you and the anchor before detonating, where it leaves you least exposed", true);
   private final i u = this.addSetting(new i("Shield Block", "Block placed as the shield; the blast hurts players before it breaks blocks", "Glowstone", "Glowstone", "Obsidian"));
   private final com.larpclient.module.q H = this.M("Players", "Target other survival players", true);
   private final com.larpclient.module.q s = this.M("Mobs", "Also target hostile mobs for combat or testing", false);
   private final z P = this.g("Target Range", "Search distance for opponents", 8.0, 2.0, 14.0, 0.5);
   private final z i = this.g("Min Damage", "Minimum estimated target damage in HP", 6.0, 0.0, 36.0, 0.5);
   private final com.larpclient.module.q E = this.M("Anti Self", "Reject excessive or lethal estimated self damage", true);
   private final z S = this.g("Max Self Damage", "Maximum estimated self damage in HP", 8.0, 0.0, 36.0, 0.5);
   private final com.larpclient.module.q f = this.M("Pause Using Item", "Pause while eating, drinking or using an item", true);
   private final i F = this.addSetting(new i("Rotation", "Visible turns the player while your camera stays free; Crosshair waits for your aim", "Visible", "Visible", "Crosshair"));
   private final hy M;
   private static  boolean n;
   private static Supplier<fy> C;
   private static Supplier<fy> a;
   private fy W;
   private final vk.y v = new vk.y();
   private String J = "";
   private String O = "Waiting for a target";
   private Object I;
   private Object L;
   private Object c;
   private Object Y;
   private int h;
   private static  String[] b;
   private static  String[] d;

   public vk() {
      super("AutoAnchor", "Places, charges and blows up respawn anchors for you", Category.COMBAT, -1);
      t = this;
      this.u.N(this.e::getValue);
      this.S.N(this.E::getValue);
      this.F.h(var1 -> {
         this.O("Rotation changed");
         this.T();
      });
      this.M = qm.D(this, var1 -> this.addSetting(var1), 1.5, 0.75, true);
   }

   private z g(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   private com.larpclient.module.q M(String var1, String var2, boolean var3) {
      return this.addSetting(new com.larpclient.module.q(var1, var2, var3));
   }

   public static vk r() {
      return t;
   }

   public List<p<?>> f() {
      return List.of(this.m, this.x, this.G, this.e, this.u);
   }

   public List<p<?>> O() {
      return List.of(this.H, this.s, this.P);
   }

   public List<p<?>> L() {
      return List.of(this.i, this.E, this.S, this.f);
   }

   public List<p<?>> B() {
      return List.of(this.F);
   }

   @Override
   public hy placementPreview() {
      return this.M;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<com.larpclient.module.y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.M, com.larpclient.module.y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      vk var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      return var10000.O;
   }

   @Override
   public void onEnable() {
      boolean var10000 = v4.d;
      this.I = this.L = null;
      this.O("Waiting for a target");
      boolean var1 = var10000;
      this.M.onEnable();
      String var2 = "AutoAnchor";
      String var10001 = "Enabled; rotation={}, range={}, safeAnchor={}, minDamage={}, maxSelf={}";
      Object[] var10002 = new Object[]{this.F.getValue(), this.m.getValue(), this.e.getValue(), null, null};
      Object[] var10003 = var10002;
      byte var10004 = 3;
      Object var10005 = this.i;
      if (!var1) {
         var10002[3] = this.i.getValue();
         var10003 = var10002;
         var10004 = 4;
         var10005 = this.E.getValue() ? this.S.getValue() : "off";
      }

      var10003[var10004] = var10005;
      gw.C(var2, var10001, var10002);
   }

   @Override
   public void onDisable() {
      this.O("Waiting for a target");
      this.T();
      this.M.clear();
      this.I = this.L = null;
      gw.C("AutoAnchor", "Disabled; anchor intents and server waits cleared");
   }

   @Override
   public void aimPlacement(float var1, float var2) {
      label26: {
         boolean var3;
         label29: {
            var3 = v4.d;
            boolean var10000 = qe.R(qe.i.d);
            if (!var3) {
               if (!var10000) {
                  return;
               }

               h_.Z(h_.d.W, var1, var2, 1.0);
               if (var3) {
                  break label29;
               }

               var10000 = h_.P(h_.d.W);
            }

            if (!var10000) {
               break label26;
            }

            this.c = mc.player;
            this.Y = mc.level;
            this.h = mc.player.tickCount;
            qe.k(qe.i.d);
         }

         if (!var3) {
            return;
         }
      }

      this.T();
   }

   private void T() {
      this.c = this.Y = null;
      qe.i(qe.i.d);
   }

   public boolean W() {
      int var5 = 0;
      boolean var1 = v4.d;
      vk var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.F.b("Visible")) {
         label72: {
            var10000 = mc;
            if (!var1) {
               if (mc.player == null) {
                  return false;
               }

               var10000 = this;
               if (var1) {
                  break label72;
               }

               var10000 = (vk)this.c;
            }

            if (var10000 != mc.player) {
               return false;
            }

            var10000 = (vk)this.Y;
         }

         if (var10000 == mc.level) {
            label74: {
               int var4 = mc.player.tickCount;
               if (!var1) {
                  if (mc.player.tickCount < this.h) {
                     return false;
                  }

                  var5 = mc.player.tickCount;
                  if (var1) {
                     break label74;
                  }

                  var4 = mc.player.tickCount - this.h;
               }

               if (var4 > 1) {
                  return false;
               }

               var5 = this.f.getValue();
            }

            if (var1) {
               return (boolean)(var5 != 0);
            }

            if (var5 == 0) {
               return true;
            }

            boolean var6 = mc.player.isUsingItem();
            if (var1) {
               return var6;
            }

            if (!var6) {
               return true;
            }
         }
      }

      return false;
   }

   public float g(float var1) {
      if (this.isRuntimeActive() && qe.E() == qe.i.d && h_.P(h_.d.W)) {
         mc.player.setYHeadRot(mc.player.getYRot());
         return mc.player.getYRot();
      } else {
         return var1;
      }
   }

   @Override
   public void onTick() {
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
      // 000: getstatic com/larpclient/module/v4.d Z
      // 003: istore 1
      // 004: aload 0
      // 005: getfield com/larpclient/module/vk.M Lcom/larpclient/hy;
      // 008: iload 1
      // 009: ifne 034
      // 00c: aconst_null
      // 00d: aconst_null
      // 00e: invokeinterface com/larpclient/hy.select (Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;)V 3
      // 013: aload 0
      // 014: invokestatic com/larpclient/rj.A (Lcom/larpclient/module/Module;)V
      // 017: aload 0
      // 018: invokevirtual com/larpclient/module/vk.isInGame ()Z
      // 01b: ifne 02c
      // 01e: aload 0
      // 01f: sipush -24592
      // 022: sipush -20431
      // 025: invokestatic com/larpclient/module/vk.b (II)Ljava/lang/String;
      // 028: invokevirtual com/larpclient/module/vk.O (Ljava/lang/String;)V
      // 02b: return
      // 02c: aload 0
      // 02d: iload 1
      // 02e: ifne 066
      // 031: getfield com/larpclient/module/vk.I Ljava/lang/Object;
      // 034: getstatic com/larpclient/module/vk.mc Lnet/minecraft/client/Minecraft;
      // 037: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 03a: if_acmpne 04e
      // 03d: aload 0
      // 03e: iload 1
      // 03f: ifne 070
      // 042: getfield com/larpclient/module/vk.L Ljava/lang/Object;
      // 045: getstatic com/larpclient/module/vk.mc Lnet/minecraft/client/Minecraft;
      // 048: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 04b: if_acmpeq 06f
      // 04e: aload 0
      // 04f: sipush -24579
      // 052: sipush -26894
      // 055: invokestatic com/larpclient/module/vk.b (II)Ljava/lang/String;
      // 058: invokevirtual com/larpclient/module/vk.O (Ljava/lang/String;)V
      // 05b: aload 0
      // 05c: getstatic com/larpclient/module/vk.mc Lnet/minecraft/client/Minecraft;
      // 05f: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 062: putfield com/larpclient/module/vk.I Ljava/lang/Object;
      // 065: aload 0
      // 066: getstatic com/larpclient/module/vk.mc Lnet/minecraft/client/Minecraft;
      // 069: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 06c: putfield com/larpclient/module/vk.L Ljava/lang/Object;
      // 06f: aload 0
      // 070: invokevirtual com/larpclient/module/vk.w ()Lcom/larpclient/loader/fy;
      // 073: astore 2
      // 074: iload 1
      // 075: ifne 0d2
      // 078: aload 2
      // 079: ifnonnull 0c4
      // 07c: aload 0
      // 07d: sipush -24587
      // 080: sipush 10167
      // 083: invokestatic com/larpclient/module/vk.b (II)Ljava/lang/String;
      // 086: invokevirtual com/larpclient/module/vk.O (Ljava/lang/String;)V
      // 089: aload 0
      // 08a: iload 1
      // 08b: ifne 09c
      // 08e: getfield com/larpclient/module/vk.O Ljava/lang/String;
      // 091: aload 0
      // 092: getfield com/larpclient/module/vk.J Ljava/lang/String;
      // 095: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 098: ifne 0c3
      // 09b: aload 0
      // 09c: aload 0
      // 09d: getfield com/larpclient/module/vk.O Ljava/lang/String;
      // 0a0: putfield com/larpclient/module/vk.J Ljava/lang/String;
      // 0a3: sipush -24606
      // 0a6: sipush -9652
      // 0a9: invokestatic com/larpclient/module/vk.b (II)Ljava/lang/String;
      // 0ac: sipush -24602
      // 0af: sipush -1332
      // 0b2: invokestatic com/larpclient/module/vk.b (II)Ljava/lang/String;
      // 0b5: bipush 1
      // 0b6: anewarray 305
      // 0b9: dup
      // 0ba: bipush 0
      // 0bb: aload 0
      // 0bc: getfield com/larpclient/module/vk.O Ljava/lang/String;
      // 0bf: aastore
      // 0c0: invokestatic com/larpclient/gw.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 0c3: return
      // 0c4: aload 2
      // 0c5: aload 0
      // 0c6: getfield com/larpclient/module/vk.v Lcom/larpclient/module/vk$y;
      // 0c9: invokeinterface com/larpclient/loader/fy.tick (Lcom/larpclient/loader/fy$u;)V 2
      // 0ce: iload 1
      // 0cf: ifne 108
      // 0d2: aload 0
      // 0d3: getfield com/larpclient/module/vk.O Ljava/lang/String;
      // 0d6: aload 0
      // 0d7: getfield com/larpclient/module/vk.J Ljava/lang/String;
      // 0da: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0dd: ifne 148
      // 0e0: aload 0
      // 0e1: aload 0
      // 0e2: getfield com/larpclient/module/vk.O Ljava/lang/String;
      // 0e5: putfield com/larpclient/module/vk.J Ljava/lang/String;
      // 0e8: sipush -24591
      // 0eb: sipush -6509
      // 0ee: invokestatic com/larpclient/module/vk.b (II)Ljava/lang/String;
      // 0f1: sipush -24589
      // 0f4: sipush 23917
      // 0f7: invokestatic com/larpclient/module/vk.b (II)Ljava/lang/String;
      // 0fa: bipush 1
      // 0fb: anewarray 305
      // 0fe: dup
      // 0ff: bipush 0
      // 100: aload 0
      // 101: getfield com/larpclient/module/vk.O Ljava/lang/String;
      // 104: aastore
      // 105: invokestatic com/larpclient/gw.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 108: goto 148
      // 10b: astore 3
      // 10c: aload 0
      // 10d: getfield com/larpclient/module/vk.O Ljava/lang/String;
      // 110: iload 1
      // 111: ifne 12f
      // 114: aload 0
      // 115: getfield com/larpclient/module/vk.J Ljava/lang/String;
      // 118: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 11b: ifne 146
      // 11e: aload 0
      // 11f: aload 0
      // 120: getfield com/larpclient/module/vk.O Ljava/lang/String;
      // 123: putfield com/larpclient/module/vk.J Ljava/lang/String;
      // 126: sipush -24591
      // 129: sipush -6509
      // 12c: invokestatic com/larpclient/module/vk.b (II)Ljava/lang/String;
      // 12f: sipush -24589
      // 132: sipush 23917
      // 135: invokestatic com/larpclient/module/vk.b (II)Ljava/lang/String;
      // 138: bipush 1
      // 139: anewarray 305
      // 13c: dup
      // 13d: bipush 0
      // 13e: aload 0
      // 13f: getfield com/larpclient/module/vk.O Ljava/lang/String;
      // 142: aastore
      // 143: invokestatic com/larpclient/gw.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 146: aload 3
      // 147: athrow
      // 148: return
      // try (47 -> 59): 117 null
      // try (86 -> 92): 117 null
   }

   private String d() {
      net.minecraft.client.Minecraft var4 = null;
      com.larpclient.module.vk var5 = null;
      boolean var1;
      Object var2;
      label71: {
         var1 = v4.d;
         boolean var10000 = q7.n();
         if (!var1) {
            if (!var10000) {
               return "Paused: screen, focus or detached camera";
            }

            var2 = mc;
            if (var1) {
               break label71;
            }

            var10000 = mc.isWindowActive();
         }

         if (!var10000) {
            return "Paused: screen, focus or detached camera";
         }

         var2 = this.f.getValue();
      }

      boolean var3 = (Boolean)var2;
      if (!var1) {
         label54: {
            if (var3) {
               var4 = mc;
               if (var1) {
                  break label54;
               }

               if (mc.player.isUsingItem()) {
                  return "Paused while using an item";
               }
            }

            var4 = mc;
         }

         var3 = var4.player.isSecondaryUseActive();
      }

      label73: {
         if (!var1) {
            if (var3) {
               return "Paused while sneaking";
            }

            var5 = this;
            if (var1) {
               break label73;
            }

            var3 = this.I(mc.player.blockPosition());
         }

         if (var3) {
            return "Anchors set spawn here, so they cannot explode";
         }

         var5 = this;
      }

      var3 = var5.F.b("Visible");
      if (!var1) {
         if (!var3) {
            return null;
         }

         var3 = qe.R(qe.i.d);
      }

      return !var3 ? "Paused for another camera owner" : null;
   }

   private boolean I(BlockPos var1) {
      return Boolean.TRUE.equals(mc.level.environmentAttributes().getValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, var1));
   }

   private fy w() {
      boolean var1 = v4.d;
      if (!n) {
         vk var3 = this;
         if (!var1) {
            if (this.W == null) {
               this.W = new b3();
            }

            var3 = this;
         }

         return var3.W;
      } else {
         Object var10000 = C;
         if (!var1) {
            if (C == null) {
               return null;
            }

            var10000 = C.get();
         }

         return (fy)var10000;
      }
   }

   private fy C() {
      boolean var1 = v4.d;
      fy var2;
      if (n) {
         var2 = a;
         if (!var1) {
            if (a == null) {
               return null;
            }

            var2 = a.get();
         }

         var2 = var2;
      } else {
         var2 = this.W;
      }

      return var2;
   }

   public static void M(Supplier<fy> var0, Supplier<fy> var1) {
      if (!n) {
         throw new IllegalStateException("The streamed AutoAnchor host requires its bootstrap marker");
      }

      C = Objects.requireNonNull(var0);
      a = Objects.requireNonNull(var1);
   }

   private void O(String var1) {
      boolean var2 = v4.d;
      fy var3 = this.C();
      if (!var2) {
         if (var3 != null) {
            var3.clear(this.v, var1);
            return;
         }

         rj.A(this);
         this.O = var1;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class y implements fy.u {
      private static  String[] a;
      private static  String[] b;

      @Override
      public Module module() {
         return vk.this;
      }

      @Override
      public double range() {
         return vk.this.m.getValue();
      }

      @Override
      public int delay() {
         return vk.this.x.getValue().intValue();
      }

      @Override
      public boolean autoSwitch() {
         return vk.this.G.getValue();
      }

      @Override
      public boolean safeAnchor() {
         return vk.this.e.getValue();
      }

      @Override
      public boolean obsidianShield() {
         return vk.this.u.b("Obsidian");
      }

      @Override
      public boolean players() {
         return vk.this.H.getValue();
      }

      @Override
      public boolean mobs() {
         return vk.this.s.getValue();
      }

      @Override
      public double targetRange() {
         return vk.this.P.getValue();
      }

      @Override
      public double minDamage() {
         return vk.this.i.getValue();
      }

      @Override
      public boolean antiSelf() {
         return vk.this.E.getValue();
      }

      @Override
      public double maxSelf() {
         return vk.this.S.getValue();
      }

      @Override
      public boolean visible() {
         return vk.this.F.b("Visible");
      }

      @Override
      public String pauseReason() {
         return vk.this.d();
      }

      @Override
      public void highlight(BlockPos var1, BlockPos var2) {
         vk.this.M.select(var1, var2);
      }

      @Override
      public void engage(LivingEntity var1) {
         qm.C(var1);
      }

      @Override
      public void status(String var1) {
         vk.this.O = var1;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
