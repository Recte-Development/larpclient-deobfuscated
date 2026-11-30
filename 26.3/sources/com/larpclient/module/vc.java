package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.q7;
import com.larpclient.loader.uc;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class vc extends Module {
   private static vc Y;
   private final z u = this.addSetting(new z("Delay", "Extra ticks to wait once the crystal appears; 0 hits it on the first tick it exists", 0.0, 0.0, 10.0, 1.0));
   private final z X = this.addSetting(new z("Random Delay", "Adds up to this many more ticks at random to each hit", 0.0, 0.0, 5.0, 1.0));
   private final z k = this.addSetting(new z("Hit Window", "Ticks your crosshair has to reach a new crystal before it is left alone", 8.0, 1.0, 40.0, 1.0));
   private final z a = this.addSetting(new z("Range", "Hit reach in blocks, capped by your real reach", 3.0, 1.0, 6.0, 0.1));
   private final com.larpclient.module.q e = this.addSetting(new com.larpclient.module.q("Anti Suicide", "Leave a crystal alone when its blast would kill you", true));
   private static  boolean H;
   private static Supplier<uc> t;
   private static Supplier<uc> g;
   private uc O;
   private final vc.k n = new vc.k();
   private LocalPlayer r;
   private ClientLevel G;
   private BlockPos B;
   private String T = "Place a crystal";
   private String U = "";
   private static  String[] b;
   private static  String[] c;

   public vc() {
      super("Crystal Tap", "Hits your crystal the moment it shows up", Category.COMBAT, -1);
      Y = this;
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      vc var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      return var10000.T;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   public static void o(LocalPlayer var0, InteractionHand var1, BlockHitResult var2) {
      boolean var3 = v4.d;
      vc var4 = Y;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var4.B = null;
      }

      if (var4.isRuntimeActive() && var0 == mc.player) {
         boolean var10000 = q7.t();
         if (!var3) {
            if (var10000) {
               return;
            }

            var10000 = var0.getItemInHand(var1).is(Items.END_CRYSTAL);
         }

         if (var10000) {
            label30: {
               BlockState var5 = mc.level.getBlockState(var2.getBlockPos());
               BlockState var6 = var5;
               Block var10001 = Blocks.OBSIDIAN;
               if (!var3) {
                  if (var5.is(Blocks.OBSIDIAN)) {
                     break label30;
                  }

                  var6 = var5;
                  var10001 = Blocks.BEDROCK;
               }

               if (!var6.is(var10001)) {
                  return;
               }
            }

            var4.B = var2.getBlockPos().immutable();
            return;
         }
      }
   }

   public static void C(InteractionResult var0) {
      vc var2 = Y;
      boolean var1 = v4.d;
      vc var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.B == null) {
            return;
         }

         var10000 = var2;
      }

      BlockPos var3 = var10000.B;
      var2.B = null;
      boolean var5 = var2.isRuntimeActive();
      if (!var1) {
         if (!var5) {
            return;
         }

         var5 = var0.consumesAction();
      }

      if (var5) {
         uc var4 = var2.T();
         if (!var1) {
            if (var4 == null) {
               return;
            }

            var4.placed(var3, mc.player.tickCount, var2.u.getValue().intValue(), var2.X.getValue().intValue());
            var2.x("Waiting for the crystal");
         }
      }
   }

   public static boolean o() {
      vc var1 = Y;
      boolean var0 = v4.d;
      vc var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.isRuntimeActive()) {
            return false;
         }

         var10000 = var1;
      }

      uc var2 = var10000.o$uc();
      uc var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      if (!var3.isEmpty()) {
         var10000 = var1;
         if (!var0) {
            if (var1.r != mc.player) {
               return false;
            }

            var10000 = var1;
         }

         if (var10000.G == mc.level && var2.next(var1.n, mc.player) != null) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onTick() {
      com.larpclient.loader.uc.s var9 = null;
      boolean var1 = v4.d;
      vc var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            this.o$V();
            return;
         }

         var10000 = this;
      }

      label59: {
         label58: {
            if (!var1) {
               if (var10000.r == mc.player) {
                  var10000 = this;
                  if (var1) {
                     break label59;
                  }

                  if (this.G == mc.level) {
                     break label58;
                  }
               }

               this.o$V();
               this.r = mc.player;
               var10000 = this;
            }

            var10000.G = mc.level;
         }

         var10000 = this;
      }

      uc var2 = var10000.T();
      if (!var1) {
         if (var2 != null) {
            boolean var3;
            label44: {
               var3 = mc.gameMode.isDestroying();
               uc var8 = var2;
               if (!var1) {
                  if (var2.isEmpty()) {
                     var9 = null;
                     break label44;
                  }

                  var8 = var2;
               }

               var9 = var8.next(this.n, mc.player);
            }

            uc.s var4 = var9;
            Object var10 = var2;
            if (!var1) {
               var2.mined(var3);
               if (var4 == null) {
                  if (var2.isEmpty()) {
                     this.x("Place a crystal");
                  }

                  return;
               }

               var10 = this.a.getValue();
            }

            double var5 = q7.M((Double)var10);
            q7.I(
               this,
               var4.crystal(),
               var5,
               false,
               () -> var2.rejection(this.n, mc.player, var4.crystal()) == null,
               1,
               () -> this.w(var2, var4),
               var1x -> this.x("Waiting: " + var1x)
            );
            return;
         }

         this.o$V();
         this.x("Waiting for the feature to load");
      }
   }

   private void w(uc var1, uc.s var2) {
      long var3 = var1.finish(var2.base(), mc.player.tickCount);
      this.x("Hit");
      gw.a("CrystalTap", "Hit crystal {} on {}, {} ticks after placing it", var2.crystal().getId(), var2.base().toShortString(), var3);
   }

   private uc T() {
      boolean var1 = v4.d;
      if (!H) {
         vc var3 = this;
         if (!var1) {
            if (this.O == null) {
               this.O = new com.larpclient.loader.features.q2.s();
            }

            var3 = this;
         }

         return var3.O;
      } else {
         Object var10000 = t;
         if (!var1) {
            if (t == null) {
               return null;
            }

            var10000 = t.get();
         }

         return (uc)var10000;
      }
   }

   private uc o$uc() {
      boolean var1 = v4.d;
      uc var2;
      if (H) {
         var2 = g;
         if (!var1) {
            if (g == null) {
               return null;
            }

            var2 = g.get();
         }

         var2 = var2;
      } else {
         var2 = this.O;
      }

      return var2;
   }

   public static void g(Supplier<uc> var0, Supplier<uc> var1) {
      if (!H) {
         throw new IllegalStateException("The streamed Crystal Tap host requires its bootstrap marker");
      }

      t = Objects.requireNonNull(var0);
      g = Objects.requireNonNull(var1);
   }

   private void x(String var1) {
      boolean var2 = v4.d;
      this.T = var1;
      if (!var2) {
         if (var1.equals(this.U)) {
            return;
         }

         this.U = var1;
         gw.a("CrystalTap", "Status: {}", var1);
      }
   }

   private void o$V() {
      boolean var1 = v4.d;
      uc var2 = this.o$uc();
      if (!var1) {
         if (var2 != null) {
            var2.clear();
         }

         q7.y(this);
         this.B = null;
         this.r = null;
         this.G = null;
         this.T = "Place a crystal";
      }
   }

   @Override
   public void onEnable() {
      this.o$V();
      gw.C("CrystalTap", "Enabled; hits your own placed crystals with the native attack on your real look");
   }

   @Override
   public void onDisable() {
      this.o$V();
      gw.a("CrystalTap", "Disabled; tracked placements cleared");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class k implements uc.b {
      @Override
      public int hitWindow() {
         return vc.this.k.getValue().intValue();
      }

      @Override
      public double range() {
         return vc.this.a.getValue();
      }

      @Override
      public boolean antiSuicide() {
         return vc.this.e.getValue();
      }

      @Override
      public void show(String var1) {
         vc.this.x(var1);
      }
   }
}
