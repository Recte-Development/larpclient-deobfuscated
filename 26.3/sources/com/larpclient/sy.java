package com.larpclient;

import com.larpclient.module.Category;
import com.larpclient.module.Module;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public abstract class sy extends Module {
   private String W = "Waiting";
   private Object x;
   private long O;
   private int S;
   private int H;
   public static boolean p;
   private static  String[] cb;
   private static  String[] db;

   protected sy(String var1, String var2) {
      super(var1, var2, Category.PLAYER, -1);
   }

   protected final com.larpclient.module.q K(String var1, String var2, boolean var3) {
      return this.addSetting(new com.larpclient.module.q(var1, var2, var3));
   }

   protected final com.larpclient.module.z L(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new com.larpclient.module.z(var1, var2, var3, var5, var7, var9));
   }

   public final boolean h() {
      boolean var1 = p;
      sy var10000 = this;
      if (!var1) {
         if (this.W() != null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = q7.z(var10000);
      return var1 ? var2 : var2;
   }

   private boolean v() {
      boolean var1;
      int var10000;
      label41: {
         label44: {
            long var2;
            label39: {
               var1 = p;
               var2 = mc.level.getGameTime();
               if (!var1) {
                  if (this.x == mc.player) {
                     break label39;
                  }

                  this.x = mc.player;
                  this.O = var2;
                  this.S = mc.player.tickCount;
                  this.H = 0;
               }

               if (!var1) {
                  break label44;
               }
            }

            long var4;
            var10000 = (var4 = var2 - this.O) == 0L ? 0 : (var4 < 0L ? -1 : 1);
            if (var1) {
               break label41;
            }

            if (var10000 != 0) {
               int var10001 = mc.player.tickCount;
               if (!var1) {
                  var10001 = mc.player.tickCount == this.S ? this.H + 1 : 0;
               }

               this.H = var10001;
               this.O = var2;
               this.S = mc.player.tickCount;
            }
         }

         var10000 = this.H;
      }

      if (!var1) {
         var10000 = var10000 < 2 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public final String W() {
      sy var6 = null;
      boolean var1 = p;
      Minecraft var10000 = getMc();
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Waiting to start";
         }

         var10000 = mc;
      }

      if (!var1) {
         if (var10000.player == null) {
            return "Waiting for the world";
         }

         var10000 = mc;
      }

      if (!var1) {
         if (var10000.level == null) {
            return "Waiting for the world";
         }

         var10000 = mc;
      }

      if (!var1) {
         if (var10000.gameMode == null) {
            return "Waiting for the world";
         }

         var10000 = mc;
      }

      if (!var1) {
         if (!var10000.player.isAlive()) {
            return "Waiting to respawn";
         }

         var10000 = mc;
      }

      if (!var1) {
         if (var10000.player.isSpectator()) {
            return "Paused in spectator mode";
         }

         var10000 = mc;
      }

      Screen var2 = var10000.gui.screen();
      boolean var3 = q7.w(var2 != null, this);
      if (!var1) {
         if (!var3) {
            return "Paused while a screen is open";
         }

         var3 = qe.q();
      }

      if (var3) {
         return "Paused while Freecam is on";
      }

      var10000 = mc;
      if (!var1) {
         if (mc.gui.overlay() != null) {
            return "Waiting for the loading screen";
         }

         var10000 = mc;
      }

      label136: {
         boolean var5 = var10000.player.connection.hasClientLoaded();
         if (!var1) {
            if (!var5) {
               return "Waiting for the world to load";
            }

            var6 = this;
            if (var1) {
               break label136;
            }

            var5 = this.v();
         }

         if (!var5) {
            return "Waiting for the world to load";
         }

         var6 = this;
      }

      boolean var7 = var6.allowsScreenInteractions();
      if (!var1) {
         label92: {
            if (!var7) {
               var10000 = mc;
               if (var1) {
                  break label92;
               }

               if (!mc.isWindowActive()) {
                  return "Paused while the game is unfocused";
               }
            }

            var10000 = mc;
         }

         if (var1) {
            return var10000.isWindowActive() && var2 == null && mc.options.keyAttack.isDown() ? "Paused while you hold attack" : null;
         }

         var7 = var10000.player.isUsingItem();
      }

      if (var7) {
         return "Paused while an item is in use";
      } else {
         return mc.isWindowActive() && var2 == null && mc.options.keyAttack.isDown() ? "Paused while you hold attack" : null;
      }
   }

   protected boolean holdsToolBetweenBlocks() {
      return false;
   }

   public boolean aimsAtOpenFaces(BlockPos var1) {
      return false;
   }

   public boolean aimFaceAllowed(BlockPos var1, Direction var2) {
      return true;
   }

   public boolean aimsAtFaceCentre(BlockPos var1) {
      return false;
   }

   public void digFinished(BlockPos var1) {
   }

   protected void aimAt(Vec3 var1, float var2) {
      double var7;
      float var10002;
      float var10003;
      label14: {
         boolean var10000 = p;
         float[] var4 = h_.J(mc.player.getEyePosition(), var1);
         boolean var3 = var10000;
         double var5 = Math.max(Math.abs(Mth.wrapDegrees(var4[0] - mc.player.getYRot())), Math.abs(var4[1] - mc.player.getXRot()));
         var10002 = var4[0];
         var10003 = var4[1];
         var7 = var5;
         if (!var3) {
            if (var5 <= var2) {
               var7 = 1.0;
               break label14;
            }

            var7 = var2;
         }

         var7 /= var5;
      }

      h_.S(this, h_.d.W, var10002, var10003, var7);
   }

   public final void o(String var1) {
      boolean var2 = p;
      String var10000 = var1;
      if (!var2) {
         if (var1.equals(this.W)) {
            return;
         }

         this.W = var1;
         var10000 = this.getName();
      }

      gw.a(var10000, "State: {}", var1);
   }

   @Override
   public String getStatus() {
      return this.W;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<com.larpclient.module.y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.U);
   }

   @Override
   public void onEnable() {
      getMc();
      this.o("Waiting");
      gw.C(this.getName(), this.allowsScreenInteractions() ? "World automation enabled; mining continues in screens and while unfocused; manual movement, mining, item use and freecam yield control" : "World automation enabled; manual mining, item use, screens and focus loss pause actions");
   }

   @Override
   public void onDisable() {
      q7.y(this);
      qt.P(this);
      this.o("Waiting");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
