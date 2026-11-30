package com.larpclient.module;

import com.larpclient.bs;
import com.larpclient.gw;
import com.larpclient.q7;
import com.larpclient.loader.pj;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;

public class vm extends Module {
   private final z y = this.addSetting(new z("Delay", "Attack delay (ticks)", 0.0, 0.0, 10.0, 1.0));
   private final com.larpclient.module.q B = this.addSetting(new com.larpclient.module.q("Players Only", "Only attack players", false));
   private final com.larpclient.module.q u = this.addSetting(new com.larpclient.module.q("Smart Delay", "Wait for attack cooldown", true));
   private static  boolean o;
   private static Supplier<pj> R;
   private pj p;
   private Entity z;
   private String j = "Waiting for a target";
   private long r;
   private static  String[] a;
   private static  String[] b;

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.M);
   }

   @Override
   public void onDisable() {
      this.E("Waiting for a target");
      gw.a("TriggerBot", "Released target and queued attack");
   }

   private void E(String var1) {
      boolean var10000 = v4.d;
      this.z = null;
      boolean var2 = var10000;
      pj var3 = this.F();
      if (!var2) {
         if (var3 != null) {
            var3.clear();
         }

         q7.y(this);
         this.c(var1);
      }
   }

   public vm() {
      super("TriggerBot", "Attacks whatever you're aiming at", Category.COMBAT, -1);
   }

   @Override
   public void onTick() {
      boolean var1 = v4.d;
      vm var10000 = this;
      if (!var1) {
         if (!this.z()) {
            this.E("Paused: input unavailable");
            return;
         }

         var10000 = this;
      }

      pj var2 = var10000.F();
      pj var5 = var2;
      if (!var1) {
         if (var2 == null) {
            this.E("Waiting for the feature to load");
            return;
         }

         var5 = var2;
      }

      Entity var3 = var5.target(mc.player, mc.level, this.B.getValue());
      Entity var6 = var3;
      if (!var1) {
         if (var3 == null) {
            this.E("Waiting for a target");
            return;
         }

         var6 = var3;
      }

      String var4 = q7.E(var6, mc.player.entityInteractionRange(), mc.player.getLookAngle());
      if (!var1) {
         if (var4 != null) {
            this.E("Waiting: " + var4);
            return;
         }

         this.z = var3;
      }

      label58: {
         Object var7 = var2;
         if (!var1) {
            if (!var2.ready(var3, mc.level.getGameTime(), this.y.getValue().intValue())) {
               this.c("Waiting for delay");
               return;
            }

            var10000 = this;
            if (var1) {
               break label58;
            }

            var7 = this.u.getValue();
         }

         if ((Boolean)var7 && !q7.L()) {
            this.c("Waiting for attack cooldown");
            return;
         }

         this.c("Ready");
         var10000 = this;
      }

      q7.I(var10000, var3, mc.player.entityInteractionRange(), this.u.getValue(), () -> {
         boolean var3x = v4.d;
         vm var10000x = this;
         if (!var3x) {
            if (!this.z()) {
               return false;
            }

            var10000x = this;
         }

         if (var10000x.z == var3) {
            boolean var4x = var2.valid(var3, mc.player, mc.level, this.B.getValue());
            if (var3x) {
               return var4x;
            }

            if (var4x) {
               return true;
            }
         }

         return false;
      }, 1, () -> {
         var2.completed(var3, mc.level.getGameTime());
         bs.w();
         this.c("Attacked " + var3.getName().getString());
      }, var1x -> this.c("Waiting: " + var1x));
   }

   private boolean z() {
      net.minecraft.client.Minecraft var2 = null;
      boolean var1 = v4.d;
      boolean var10000 = this.isInGame();
      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = q7.n();
      }

      label58: {
         if (!var1) {
            if (!var10000) {
               return false;
            }

            var2 = mc;
            if (var1) {
               break label58;
            }

            var10000 = mc.isWindowActive();
         }

         if (!var10000) {
            return false;
         }

         var2 = mc;
      }

      if (!var1) {
         if (var2.gui.overlay() != null) {
            return false;
         }

         var2 = mc;
      }

      if (!var1) {
         if (var2.player.isUsingItem()) {
            return false;
         }

         var2 = mc;
      }

      var10000 = var2.options.keyUse.isDown();
      return var1 ? var10000 : !var10000;
   }

   private pj F() {
      boolean var1 = v4.d;
      if (!o) {
         vm var3 = this;
         if (!var1) {
            if (this.p == null) {
               this.p = new com.larpclient.loader.features.q5.u();
            }

            var3 = this;
         }

         return var3.p;
      } else {
         Object var10000 = R;
         if (!var1) {
            if (R == null) {
               return null;
            }

            var10000 = R.get();
         }

         return (pj)var10000;
      }
   }

   public static void D(Supplier<pj> var0) {
      if (!o) {
         throw new IllegalStateException("The streamed TriggerBot host requires its bootstrap marker");
      }

      R = Objects.requireNonNull(var0);
   }

   private void c(String var1) {
      boolean var2 = v4.d;
      vm var10000 = this;
      if (!var2) {
         if (this.j.equals(var1)) {
            return;
         }

         var10000 = this;
      }

      var10000.j = var1;
      long var3 = System.nanoTime() / 1000000L;
      if (!var2) {
         if (var3 - this.r < 1000L) {
            return;
         }

         this.r = var3;
      }

      gw.a("TriggerBot", "{}", var1);
   }

   @Override
   public void onEnable() {
      this.E("Waiting for a target");
      gw.a("TriggerBot", "Fresh body-ray trigger active; delay={}, cooldown={}, players={}", this.y.getValue(), this.u.getValue(), this.B.getValue());
   }

   @Override
   public String getStatus() {
      return this.j;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
