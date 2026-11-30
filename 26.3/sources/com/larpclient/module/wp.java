package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.q7;
import com.larpclient.loader.nl;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class wp extends Module {
   private static wp q;
   private final com.larpclient.module.q i = this.addSetting(new com.larpclient.module.q("Switch Back", "Restore the previous slot after mining", true));
   private final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q("Protect Tools", "Avoid tools with only one durability remaining", true));
   private static  boolean F;
   private static Supplier<nl> V;
   private static Supplier<nl> h;
   private nl v;
   private final wp.k S = new wp.k();
   private static  String[] a;
   private static  String[] b;

   public wp() {
      super("AutoTool", "Switches to the best tool in your hotbar while you mine", Category.PLAYER, -1);
      q = this;
   }

   @Override
   public void onEnable() {
      label17: {
         label16: {
            boolean var1 = w8.S;
            nl var2 = this.Q();
            if (!var1) {
               if (var2 == null) {
                  break label16;
               }

               var2.enable(this.S);
            }

            if (!var1) {
               break label17;
            }
         }

         gw.C("AutoTool", "Tool choice not loaded yet; mining stays manual until the feature arrives");
      }

      gw.C("AutoTool", "AutoTool active: hotbar tools, harvestability, Efficiency and durability protection");
   }

   @Override
   public void onDisable() {
      boolean var10000 = w8.S;
      nl var2 = this.p();
      boolean var1 = var10000;
      nl var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.release(this.S);
   }

   private boolean r() {
      boolean var1;
      Minecraft var4;
      label54: {
         var1 = w8.S;
         boolean var10000 = q7.n();
         if (!var1) {
            if (!var10000) {
               return false;
            }

            var4 = mc;
            if (var1) {
               break label54;
            }

            var10000 = mc.player.isCreative();
         }

         if (var10000) {
            return false;
         }

         var4 = mc;
      }

      if (!var1) {
         if (var4.player.isUsingItem()) {
            return false;
         }

         var4 = mc;
      }

      if (!var1) {
         if (!var4.options.keyAttack.isDown()) {
            return false;
         }

         var4 = mc;
      }

      HitResult var3 = var4.hitResult;
      HitResult var5 = var3;
      if (!var1) {
         if (!(var3 instanceof BlockHitResult)) {
            return false;
         }

         var5 = var3;
      }

      BlockHitResult var2 = (BlockHitResult)var5;
      return var2.getType() == Type.BLOCK;
   }

   @Override
   public void onTick() {
      boolean var10000 = w8.S;
      nl var2 = this.Q();
      boolean var1 = var10000;
      nl var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.S);
   }

   public static boolean t(BlockPos var0) {
      boolean var1;
      wp var2;
      wp var5;
      label70: {
         var2 = q;
         var1 = w8.S;
         var5 = var2;
         if (!var1) {
            if (var2 == null) {
               return false;
            }

            var5 = var2;
         }

         boolean var4 = var5.isRuntimeActive();
         if (var1) {
            return var4;
         }

         if (var4) {
            boolean var8 = q7.t();
            if (var1) {
               return var8;
            }

            if (!var8) {
               var5 = var2;
               if (var1) {
                  break label70;
               }

               if (var2.r()) {
                  var5 = var2;
                  break label70;
               }
            }
         }

         return false;
      }

      nl var3 = var5.Q();
      nl var6 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var6 = var3;
      }

      boolean var7 = var6.beforeMine(var2.S, var0);
      return var1 ? var7 : var7;
   }

   private nl Q() {
      boolean var1 = w8.S;
      if (!F) {
         wp var3 = this;
         if (!var1) {
            if (this.v == null) {
               this.v = new com.larpclient.loader.features.q0.k();
            }

            var3 = this;
         }

         return var3.v;
      } else {
         Object var10000 = V;
         if (!var1) {
            if (V == null) {
               return null;
            }

            var10000 = V.get();
         }

         return (nl)var10000;
      }
   }

   private nl p() {
      boolean var1 = w8.S;
      nl var2;
      if (F) {
         var2 = h;
         if (!var1) {
            if (h == null) {
               return null;
            }

            var2 = h.get();
         }

         var2 = var2;
      } else {
         var2 = this.v;
      }

      return var2;
   }

   public static void w(Supplier<nl> var0, Supplier<nl> var1) {
      if (!F) {
         throw new IllegalStateException("The streamed AutoTool host requires its bootstrap marker");
      }

      V = Objects.requireNonNull(var0);
      h = Objects.requireNonNull(var1);
      gw.C(b(7984, 22373), "Streamed tool choice bound");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class k implements nl.l {
      @Override
      public boolean restore() {
         return wp.this.i.getValue();
      }

      @Override
      public boolean protect() {
         return wp.this.m.getValue();
      }

      @Override
      public boolean mining() {
         return wp.this.r();
      }
   }
}
