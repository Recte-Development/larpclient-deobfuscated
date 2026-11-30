package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.q7;
import com.larpclient.rj;
import com.larpclient.rm;
import com.larpclient.loader.px;
import com.larpclient.loader.features.q2.b9;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class vo extends Module {
   private static vo k;
   private final z h = this.addSetting(new z("Delay", "Milliseconds to wait after a slot switch before using the anchor", 0.0, 0.0, 500.0, 5.0));
   private final z L = this.addSetting(new z("Charge Delay", "Minimum milliseconds between glowstone charges", 0.0, 0.0, 500.0, 5.0));
   private final z B = this.addSetting(new z("Totem Slot", "Hotbar slot to move to once the anchor is charged", 1.0, 1.0, 9.0, 1.0));
   private final com.larpclient.module.q u = this.addSetting(new com.larpclient.module.q("Auto Explode", "Detonate the charged anchor from the totem slot", false));
   private final com.larpclient.module.q w = this.addSetting(new com.larpclient.module.q("Spam", "Keep working on anchors while Use stays held; off needs a new press for each one", true));
   private static  boolean d;
   private static Supplier<px> J;
   private static Supplier<px> Q;
   private px S;
   private final vo.h R = new vo.h();
   private String Y = "Hold Use on an anchor";
   private static  String[] a;
   private static  String[] b;

   public vo() {
      super("Anchor Macro", "Hold use on an anchor to charge it, then it switches to your totem slot", Category.COMBAT, -1);
      k = this;
   }

   public static boolean a() {
      boolean var0;
      vo var1;
      vo var4;
      label68: {
         var1 = k;
         var0 = v4.d;
         var4 = var1;
         if (!var0) {
            if (var1 == null) {
               return false;
            }

            var4 = var1;
         }

         boolean var3 = var4.isRuntimeActive();
         if (var0) {
            return var3;
         }

         if (var3) {
            var4 = var1;
            if (var0) {
               break label68;
            }

            if (!var1.N()) {
               var4 = var1;
               break label68;
            }
         }

         return false;
      }

      px var2 = var4.t();
      px var5 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var5 = var2;
      }

      boolean var6 = var5.claimed();
      if (!var0) {
         var6 = var6 || mc.options.keyUse.isDown() && var1.k() != null;
      }

      return var6;
   }

   @Override
   public String getStatus() {
      return this.Y;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public void onTick() {
      boolean var1 = v4.d;
      vo var10000 = this;
      if (!var1) {
         rj.A(this);
         label40:
         if (q7.n()) {
            boolean var3 = mc.isWindowActive();
            if (!var1) {
               if (!var3) {
                  break label40;
               }

               var3 = this.N();
            }

            if (!var1) {
               if (var3) {
                  this.J("AnchorTap handles anchors while it is enabled");
                  return;
               }

               var3 = mc.options.keyUse.isDown();
            }

            if (!var3) {
               this.J("Hold Use on an anchor");
               return;
            }

            px var2 = this.m();
            if (!var1) {
               if (var2 == null) {
                  this.J("Waiting for the feature to load");
                  return;
               }

               var2.tick(this.R, System.currentTimeMillis());
            }

            return;
         }

         var10000 = this;
      }

      var10000.J("Anchor interaction suspended");
   }

   private BlockHitResult k() {
      boolean var1;
      Minecraft var5;
      label65: {
         var1 = v4.d;
         boolean var10000 = q7.n();
         if (!var1) {
            if (!var10000) {
               return null;
            }

            var5 = mc;
            if (var1) {
               break label65;
            }

            var10000 = mc.isWindowActive();
         }

         if (!var10000) {
            return null;
         }

         var5 = mc;
      }

      if (!var1) {
         if (var5.player.isUsingItem()) {
            return null;
         }

         var5 = mc;
      }

      if (!var1) {
         if (var5.player.isSecondaryUseActive()) {
            return null;
         }

         var5 = mc;
      }

      HitResult var3 = var5.hitResult;
      HitResult var6 = var3;
      if (!var1) {
         if (!(var3 instanceof BlockHitResult)) {
            return null;
         }

         var6 = var3;
      }

      BlockHitResult var2 = (BlockHitResult)var6;
      BlockHitResult var7 = var2;
      if (!var1) {
         if (var2.getType() != Type.BLOCK) {
            return null;
         }

         var7 = var2;
      }

      BlockPos var4 = var7.getBlockPos();
      boolean var8 = mc.level.getBlockState(var4).is(Blocks.RESPAWN_ANCHOR);
      if (!var1) {
         if (!var8) {
            return null;
         }

         var8 = Boolean.TRUE.equals(mc.level.environmentAttributes().getValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, var4));
      }

      return !var8 ? var2 : null;
   }

   private boolean N() {
      boolean var10000 = v4.d;
      vz var2 = rm.O(vz.class);
      boolean var1 = var10000;
      vz var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.isRuntimeActive();
      return var1 ? var10000 : var10000;
   }

   private px m() {
      boolean var1 = v4.d;
      if (!d) {
         vo var3 = this;
         if (!var1) {
            if (this.S == null) {
               this.S = new b9();
            }

            var3 = this;
         }

         return var3.S;
      } else {
         Object var10000 = J;
         if (!var1) {
            if (J == null) {
               return null;
            }

            var10000 = J.get();
         }

         return (px)var10000;
      }
   }

   private px t() {
      boolean var1 = v4.d;
      px var2;
      if (d) {
         var2 = Q;
         if (!var1) {
            if (Q == null) {
               return null;
            }

            var2 = Q.get();
         }

         var2 = var2;
      } else {
         var2 = this.m();
      }

      return var2;
   }

   public static void U(Supplier<px> var0, Supplier<px> var1) {
      if (!d) {
         throw new IllegalStateException("The streamed Anchor Macro host requires its bootstrap marker");
      }

      J = Objects.requireNonNull(var0);
      Q = Objects.requireNonNull(var1);
   }

   private void J(String var1) {
      boolean var2 = v4.d;
      px var3 = this.t();
      if (!var2) {
         if (var3 != null) {
            var3.endPress();
         }

         this.Y = var1;
      }
   }

   @Override
   public void onEnable() {
      boolean var1 = v4.d;
      px var2 = this.t();
      if (!var1) {
         if (var2 != null) {
            var2.reset();
         }

         this.J("Hold Use on an anchor");
         gw.C(
            "AnchorMacro",
            "Enabled; totemSlot={}, autoExplode={}, spam={}, delay={}ms, chargeDelay={}ms",
            this.B.getValue().intValue(),
            this.u.getValue(),
            this.w.getValue(),
            this.h.getValue().intValue(),
            this.L.getValue().intValue()
         );
      }
   }

   @Override
   public void onDisable() {
      rj.A(this);
      this.J("Hold Use on an anchor");
      gw.a("AnchorMacro", "Anchor intents cleared");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class h implements px.y {
      @Override
      public Module module() {
         return vo.this;
      }

      @Override
      public long switchDelay() {
         return Math.round(vo.this.h.getValue());
      }

      @Override
      public long chargeDelay() {
         return Math.round(vo.this.L.getValue());
      }

      @Override
      public int totemSlot() {
         return vo.this.B.getValue().intValue() - 1;
      }

      @Override
      public boolean autoExplode() {
         return vo.this.u.getValue();
      }

      @Override
      public boolean spam() {
         return vo.this.w.getValue();
      }

      @Override
      public BlockHitResult anchorTarget() {
         return vo.this.k();
      }

      @Override
      public void status(String var1) {
         vo.this.Y = var1;
      }
   }
}
