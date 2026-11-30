package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.ub;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class dm extends Module {
   public static final long T = 120000L;
   private static final int m = 512;
   private static Map<BlockPos, Long> J;
   private final z a = this.addSetting(new z(b(24323, 11301), b(24321, -8071), 4.5, 2.0, 6.0, 0.5));
   private final z s = this.addSetting(new z(b(24328, -11551), b(24326, 3360), 2.0, 0.0, 20.0, 1.0));
   private final com.larpclient.module.q x = this.addSetting(new com.larpclient.module.q(b(24324, 17437), b(24332, -27326), false));
   private final com.larpclient.module.q B = this.addSetting(new com.larpclient.module.q(b(24329, 19481), b(24327, -13006), true));
   private final ub.w K = new ub.w() {
      @Override
      public Module module() {
         return dm.this;
      }

      @Override
      public z range() {
         return dm.this.a;
      }

      @Override
      public z delay() {
         return dm.this.s;
      }

      @Override
      public com.larpclient.module.q waterlogged() {
         return dm.this.x;
      }

      @Override
      public com.larpclient.module.q ignoreOwn() {
         return dm.this.B;
      }

      @Override
      public Long ownWater(BlockPos var1) {
         return dm.J.get(var1);
      }

      @Override
      public void pruneOwnWater(long var1) {
         dm.J.values().removeIf(var2 -> {
            boolean var3 = w8.S;
            long var4;
            int var10000 = (var4 = var1 - var2 - 120000L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
            if (!var3) {
               var10000 = var10000 >= 0 ? 1 : 0;
            }

            return (boolean)(var10000 != 0);
         });
      }

      @Override
      public void clearOwnWater() {
         dm.J.clear();
      }
   };
   private static  boolean r;
   private static Supplier<ub> Y;
   private static Supplier<ub> P;
   private ub b;
   private ub I;
   private boolean D;
   private static  String[] c;
   private static  String[] d;

   public dm() {
      super(b(24335, 11857), b(24320, 11691), Category.PLAYER, -1);
   }

   public static void x(Player var0, InteractionHand var1) {
      boolean var10000 = w8.S;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      if (var0 == var3.player && var3.level != null) {
         Player var9 = var0;
         if (!var2) {
            if (!var0.getItemInHand(var1).is(Items.WATER_BUCKET)) {
               return;
            }

            var9 = var0;
         }

         Vec3 var4 = var9.getEyePosition();
         Vec3 var5 = var4.add(var0.getLookAngle().scale(var0.blockInteractionRange()));
         BlockHitResult var6 = var3.level.clip(new ClipContext(var4, var5, Block.OUTLINE, Fluid.NONE, var0));
         if (var6.getType() == Type.BLOCK) {
            long var7 = System.currentTimeMillis();
            if (!var2) {
               if (J.size() >= 512) {
                  J.clear();
               }

               J.put(var6.getBlockPos().immutable(), var7);
               J.put(var6.getBlockPos().relative(var6.getDirection()).immutable(), var7);
            }
         }
      }
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = w8.S;
      dm var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      ub var2 = var10000.b();
      ub var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return b(24334, -1477);
         }

         var3 = var2;
      }

      return var3.status();
   }

   @Override
   public void onEnable() {
      boolean var10000 = w8.S;
      this.D = false;
      boolean var1 = var10000;
      ub var2 = this.u(this.T());
      if (!var1) {
         if (var2 == null) {
            return;
         }

         this.D = true;
         var2.enable();
      }
   }

   @Override
   public void onDisable() {
      boolean var1 = w8.S;
      ub var2 = this.b();
      if (!var1) {
         if (var2 != null) {
            var2.disable();
         }

         this.D = false;
      }
   }

   @Override
   public void onTick() {
      boolean var10000 = w8.S;
      ub var2 = this.x();
      boolean var1 = var10000;
      ub var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   private ub x() {
      boolean var10000 = w8.S;
      ub var2 = this.u(this.T());
      boolean var1 = var10000;
      ub var3 = var2;
      if (!var1) {
         label24:
         if (var2 != null) {
            dm var4 = this;
            if (!var1) {
               if (this.D) {
                  break label24;
               }

               var4 = this;
            }

            if (!var1) {
               if (!var4.isRuntimeActive()) {
                  break label24;
               }

               var4 = this;
            }

            var4.D = true;
            var2.enable();
         }

         var3 = var2;
      }

      return var3;
   }

   private ub b() {
      boolean var1 = w8.S;
      if (!r) {
         return this.u(this.L());
      }

      ub var3;
      label36: {
         var3 = P;
         if (!var1) {
            if (P == null) {
               var3 = null;
               break label36;
            }

            var3 = P.get();
         }

         var3 = var3;
      }

      ub var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.I ? var2 : null;
      }
   }

   private ub T() {
      boolean var1 = w8.S;
      ub var2;
      if (r) {
         var2 = Y;
         if (!var1) {
            if (Y == null) {
               return null;
            }

            var2 = Y.get();
         }

         var2 = var2;
      } else {
         var2 = this.L();
      }

      return var2;
   }

   private ub L() {
      boolean var1 = w8.S;
      dm var10000 = this;
      if (!var1) {
         if (this.b == null) {
            this.b = new com.larpclient.loader.features.q5.s();
         }

         var10000 = this;
      }

      return var10000.b;
   }

   private ub u(ub var1) {
      boolean var2 = w8.S;
      ub var10000 = var1;
      if (!var2) {
         if (var1 != this.I) {
            this.I = var1;
            this.D = false;
            if (var2) {
               return var1;
            }

            if (var1 != null) {
               if (var2) {
                  return var1;
               }

               var1.attach(this.K);
               if (r) {
                  gw.C(b(24330, 12129), b(24331, -24696));
               }
            }
         }

         var10000 = var1;
      }

      return var10000;
   }

   public static void h(Supplier<ub> var0, Supplier<ub> var1) {
      if (!r) {
         throw new IllegalStateException(b(24333, -7044));
      }

      Y = Objects.requireNonNull(var0);
      P = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
