package com.larpclient;

import com.larpclient.mixin.CombatLocalPlayerAccessor;
import com.larpclient.module.Category;
import com.larpclient.module.Module;
import com.larpclient.module.va;
import com.larpclient.module.vb;
import com.larpclient.module.vi;
import com.larpclient.module.vk;
import com.larpclient.module.vu;
import com.larpclient.module.w0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.CollisionContext;

public final class rj {
   private static Map<Module, rj.p> W;
   private static Map<Module, String> z;
   private static Map<Module, Long> T;
   private static  Direction[] m;
   private static  String[] a;
   private static  String[] b;

   public static boolean Z(Object var0, Object var1, Object var2, Object var3, int var4, int var5) {
      int var8 = 0;
      int var7 = var5 - var4;
      boolean var6 = qe.L;
      Z var10000 = (Z)var0;
      if (!var6) {
         if (var0 == null) {
            return false;
         }

         var10000 = (Z)var0;
      }

      if (!var6) {
         if (var10000 != var1) {
            return false;
         }

         var10000 = (Z)var2;
      }

      if (!var6) {
         if (var10000 == null) {
            return false;
         }

         var10000 = (Z)var2;
      }

      if (var10000 == var3) {
         var10000 = var7;
         if (!var6) {
            if (var7 < 0) {
               return false;
            }

            var8 = var7;
         }

         if (var6) {
            return (var8 != 0);
         }

         if (var8 <= 1) {
            return true;
         }
      }

      return false;
   }

   public static String I(Module var0) {
      return z.getOrDefault(var0, "No supported face within native reach");
   }

   private static void Y(Module var0, String var1) {
      z.put(var0, var1);
   }

   private static void s(Module var0, String var1) {
      boolean var10000 = qe.L;
      Y(var0, var1);
      boolean var2 = var10000;
      long var3 = System.nanoTime();
      long var5 = T.getOrDefault(var0, Long.MIN_VALUE);
      if (!var2) {
         if (var5 != Long.MIN_VALUE && var3 - var5 < 2000000000L) {
            return;
         }

         T.put(var0, var3);
      }

      gw.C(var0.getName(), "Placement paused: {}", var1);
   }

   public static void A(Module var0) {
      W.remove(var0);
      q7.y(var0);
   }

   public static void V() {
      W.clear();
      z.clear();
      T.clear();
   }

   public static void B() {
      W.values().removeIf(var0 -> {
         boolean var1 = qe.L;
         boolean var10000 = var0.source.isRuntimeActive();
         if (!var1) {
            if (var10000) {
               var10000 = var0.source.allowsScreenInteractions();
               if (var1) {
                  return var10000;
               }

               if (var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      });
   }

   public static void P() {
      W.values().removeIf(var0 -> {
         boolean var1 = qe.L;
         boolean var10000 = q7.N(var0.source);
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   private static boolean f(Module var0) {
      boolean var1 = qe.L;
      Module var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return q7.n();
         }

         var10000 = var0;
      }

      return q7.z(var10000);
   }

   public static boolean g(Module var0) {
      boolean var10000 = qe.L;
      rj.p var2 = W.get(var0);
      boolean var1 = var10000;
      Minecraft var3 = Minecraft.getInstance();
      if (var2 != null) {
         Z var4 = var3;
         if (!var1) {
            if (var3.player == null) {
               return false;
            }

            var4 = (Z)var2.world;
         }

         var4 = Z(var4, var3.level, var2.player, var3.player, var2.tick, var3.player.tickCount);
         if (var1) {
            return var5;
         }

         if (var5) {
            return true;
         }
      }

      return false;
   }

   public static int g(Item var0, boolean var1) {
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(qe.L));
      LocalPlayer var3 = Minecraft.getInstance().player;
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);
      LocalPlayer var6 = var3;
      if (!var2) {
         if (var3 == null) {
            return -1;
         }

         var6 = var3;
      }

      int var4 = var6.getInventory().getSelectedSlot();
      ItemStack var7 = var3.getMainHandItem();
      if (!var2) {
         if (x(var7, var0)) {
            return var4;
         }

         var7 = var3.getOffhandItem();
      }

      var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(x(var7, var0)));
      if (!var2) {
         if (var10000 != 0) {
            return -2;
         }

         var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(var1));
      }

      if (!var2) {
         if (var10000 != 0) {
            int var5 = 0;

            while (var5 < 9) {
               var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(x(var3.getInventory().getItem(var5), var0)));
               if (var2) {
                  return var10000;
               }

               if (var2) {
                  return var10000;
               }

               if (var10000 != 0) {
                  return var5;
               }

               var5++;
               if (var2) {
                  break;
               }
            }
         }

         var10000 = -1;
      }

      return var10000;
   }

   private static boolean x(ItemStack var0, Item var1) {
      return var1 == Items.AIR ? var0.isEmpty() : var0.is(var1);
   }

   public static boolean K(BlockPos var0) {
      Minecraft var5 = null;
      boolean var10000 = qe.L;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.level == null) {
            return false;
         }

         var3 = var2;
      }

      label50: {
         ClientLevel var4 = var3.level;
         if (!var1) {
            if (!var3.level.hasChunkAt(var0)) {
               return false;
            }

            var5 = var2;
            if (var1) {
               break label50;
            }

            var4 = var2.level;
         }

         if (var4.isOutsideBuildHeight(var0)) {
            return false;
         }

         var5 = var2;
      }

      ClientLevel var6 = var5.level;
      if (!var1) {
         if (!var5.level.getWorldBorder().isWithinBounds(var0)) {
            return false;
         }

         var6 = var2.level;
      }

      var10000 = var6.getBlockState(var0).canBeReplaced();
      return var1 ? var10000 : var10000;
   }

   public static boolean v(BlockPos var0, Item var1) {
      boolean var2 = qe.L;
      boolean var10000 = K(var0);
      if (!var2) {
         if (!var10000) {
            Minecraft var3 = Minecraft.getInstance();
            Item var5 = var1;
            if (!var2) {
               if (!(var1 instanceof BlockItem)) {
                  return false;
               }

               var5 = var1;
            }

            BlockItem var4 = (BlockItem)var5;
            Minecraft var6 = var3;
            if (!var2) {
               if (var3.level == null) {
                  return false;
               }

               var6 = var3;
            }

            ClientLevel var7 = var6.level;
            if (!var2) {
               if (!var6.level.hasChunkAt(var0)) {
                  return false;
               }

               var7 = var3.level;
            }

            label64: {
               if (!var2) {
                  if (var7.isOutsideBuildHeight(var0)) {
                     return false;
                  }

                  var7 = var3.level;
                  if (var2) {
                     break label64;
                  }
               }

               if (!var7.getWorldBorder().isWithinBounds(var0)) {
                  return false;
               }

               var7 = var3.level;
            }

            var10000 = var7.getBlockState(var0).is(var4.getBlock());
            if (var2) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = true;
      }

      return var10000;
   }

   private static BlockHitResult O(Module var0, BlockPos var1, Vec3 var2, double var3, boolean var5) {
      boolean var6 = qe.L;
      Module var10000 = var0;
      if (!var6) {
         if (!f(var0)) {
            return null;
         }

         var10000 = var0;
      }

      return W(var10000, Minecraft.getInstance().player.getEyePosition(), var1, var2, var3, var5);
   }

   private static BlockHitResult W(Module var0, Vec3 var1, BlockPos var2, Vec3 var3, double var4, boolean var6) {
      boolean var7 = qe.L;
      if (!f(var0)) {
         return null;
      }

      Minecraft var8 = Minecraft.getInstance();
      double var9 = Math.min(var4, var8.player.blockInteractionRange());
      Vec3 var11 = var1.add(var3.normalize().scale(var9));
      BlockHitResult var12 = var8.level.clip(new ClipContext(var1, var11, Block.OUTLINE, Fluid.NONE, var8.player));
      BlockHitResult var10000 = var12;
      if (!var7) {
         if (var12.getType() != Type.BLOCK) {
            return null;
         }

         var10000 = var12;
      }

      boolean var15 = var10000.getBlockPos().equals(var2);
      if (!var7) {
         if (!var15) {
            return null;
         }

         var15 = var6;
      }

      if (var15) {
         return var12;
      }

      for (Entity var14 : var8.level.getEntities(var8.player, new AABB(var1, var12.getLocation()).inflate(1.0))) {
         Entity var16 = var14;
         if (!var7) {
            if (!var14.isPickable()) {
               continue;
            }

            var16 = var14;
         }

         if (!var7) {
            if (var16.isSpectator()) {
               continue;
            }

            var16 = var14;
         }

         boolean var17 = vu.F(var16);
         if (!var7) {
            if (var17) {
               continue;
            }

            var17 = by.N(var1, var12.getLocation(), var14.getBoundingBox());
         }

         if (var17) {
            return null;
         }

         if (var7) {
            break;
         }
      }

      return var12;
   }

   public static BlockHitResult j(BlockPos var0, Vec3 var1, Vec3 var2, double var3, boolean var5, rj.u var6) {
      boolean var7 = qe.L;
      if (!var6.replaceable(var0)) {
         return null;
      }

      Direction[] var8 = Direction.values();
      int var9 = var8.length;
      int var10 = 0;

      while (var10 < var9) {
         label62: {
            Direction var11 = var8[var10];
            BlockPos var12 = var0.relative(var11);
            if (var6.usableSupport(var12)) {
               Direction var13 = var11.getOpposite();

               for (Vec3 var15 : D(var12, var13)) {
                  if (var7) {
                     break label62;
                  }

                  boolean var17;
                  label56: {
                     label55: {
                        BlockHitResult var16 = var6.ray(var12, var5 ? var15.subtract(var1) : var2, var3);
                        BlockHitResult var10000 = var16;
                        if (!var7) {
                           if (var16 == null) {
                              break label55;
                           }

                           var10000 = var16;
                        }

                        if (var10000.getDirection() == var13) {
                           var17 = var6.contextMatches(var16, var0);
                           if (var7) {
                              break label56;
                           }

                           if (var17) {
                              return var16;
                           }
                        }
                     }

                     var17 = var5;
                  }

                  if (!var17 || var7) {
                     break;
                  }
               }
            }

            var10++;
         }

         if (var7) {
            break;
         }
      }

      return null;
   }

   public static List<Vec3> D(BlockPos var0, Direction var1) {
      Vec3 var3 = Vec3.atCenterOf(var0).add(new Vec3(var1.getStepX(), var1.getStepY(), var1.getStepZ()).scale(0.499));
      boolean var10000 = qe.L;
      ArrayList var4 = new ArrayList(9);
      boolean var2 = var10000;
      double[] var5 = new double[]{0.0, -0.42, 0.42};
      int var6 = var5.length;
      int var7 = 0;

      while (var7 < var6) {
         double[] var15 = var5;
         int var10001 = var7;

         label34:
         while (true) {
            double var8 = var15[var10001];
            double[] var10 = new double[]{0.0, -0.42, 0.42};
            int var11 = var10.length;
            int var12 = 0;

            while (var12 < var11) {
               var15 = var10;
               var10001 = var12;
               if (var2) {
                  continue label34;
               }

               double var13 = var10[var12];

               var4.add(switch (var1.getAxis()) {
                  case X -> var3.add(0.0, var8, var13);
                  case Y -> var3.add(var8, 0.0, var13);
                  case Z -> var3.add(var8, var13, 0.0);
                  default -> throw new MatchException(null, null);
               });
               var12++;
               if (var2) {
                  break;
               }
            }

            var7++;
            if (var2) {
               return var4;
            }
            break;
         }
      }

      return var4;
   }

   public static rj.b n(final Module var0, Collection<BlockPos> var1, final Item var2, final boolean var3) {
      final Minecraft var4 = Minecraft.getInstance();
      return new rj.b(var1, var4.player.getEyePosition(), new rj.c() {
         @Override
         public boolean usableSupport(BlockPos var1) {
            boolean var2x = qe.L;
            boolean var10000 = rj.b(var1);
            if (!var2x) {
               if (!var10000) {
                  return false;
               }

               var10000 = rj.t(var0, var1);
            }

            return var2x ? var10000 : var10000;
         }

         @Override
         public BlockHitResult clip(Vec3 var1, Vec3 var2x) {
            return var4.level.clip(new ClipContext(var1, var2x, Block.OUTLINE, Fluid.NONE, var4.player));
         }

         @Override
         public boolean fits(BlockHitResult var1, BlockPos var2x) {
            return rj.C(var1, var2x, var2, var3);
         }
      });
   }

   private static boolean t(Module var0, BlockPos var1) {
      boolean var2 = qe.L;
      boolean var10000 = var0 instanceof rj.v;
      if (!var2) {
         if (var10000) {
            rj.v var3 = (rj.v)var0;
            var10000 = var3.trustsSupport(var1);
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

   public static boolean k(BlockPos var0, Item var1) {
      boolean var10000 = qe.L;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Item var5 = var1;
      if (!var2) {
         if (!(var1 instanceof BlockItem)) {
            return false;
         }

         var5 = var1;
      }

      BlockItem var4 = (BlockItem)var5;
      Minecraft var6 = var3;
      if (!var2) {
         if (var3.level == null) {
            return false;
         }

         var6 = var3;
      }

      if (!var2) {
         if (var6.player == null) {
            return false;
         }

         var6 = var3;
      }

      var10000 = var6.level.isUnobstructed(var4.getBlock().defaultBlockState(), var0, CollisionContext.placementContext(var3.player));
      return var2 ? var10000 : var10000;
   }

   public static boolean b(BlockPos var0) {
      boolean var10000 = qe.L;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      Minecraft var4 = var2;
      if (!var1) {
         if (!var2.level.hasChunkAt(var0)) {
            return false;
         }

         var4 = var2;
      }

      BlockState var3 = var4.level.getBlockState(var0);
      var10000 = var3.canBeReplaced();
      if (!var1) {
         if (var10000) {
            return false;
         }

         var10000 = var2.player.isShiftKeyDown();
      }

      if (var1) {
         return var10000;
      }

      if (var10000) {
         return true;
      }

      BlockState var6 = var3;
      if (!var1) {
         if (var3.hasBlockEntity()) {
            return false;
         }

         var6 = var3;
      }

      net.minecraft.world.level.block.Block var7 = var6.getBlock();
      if (!var1) {
         if (var7 instanceof RespawnAnchorBlock) {
            return false;
         }

         var7 = var3.getBlock();
      }

      return var1 ? var7 instanceof CraftingTableBlock : !(var7 instanceof CraftingTableBlock);
   }

   public static BlockHitResult T(BlockPos var0, Item var1, double var2, boolean var4) {
      return g(var0, var1, var2, var4, true);
   }

   public static BlockHitResult g(BlockPos var0, Item var1, double var2, boolean var4, boolean var5) {
      return S(null, var0, var1, var2, var4, var5);
   }

   public static BlockHitResult S(final Module var0, BlockPos var1, final Item var2, double var3, boolean var5, final boolean var6) {
      boolean var7 = qe.L;
      boolean var10000 = var2 instanceof BlockItem;
      if (!var7) {
         if (!var10000) {
            return null;
         }

         var10000 = f(var0);
      }

      if (var10000) {
         Minecraft var8 = Minecraft.getInstance();
         return j(var1, var8.player.getEyePosition(), var8.player.getLookAngle(), Math.min(var3, var8.player.blockInteractionRange()), var5, new rj.u() {
            @Override
            public boolean replaceable(BlockPos var1) {
               return rj.K(var1);
            }

            @Override
            public boolean usableSupport(BlockPos var1) {
               boolean var2x = qe.L;
               boolean var10000x = rj.b(var1);
               if (!var2x) {
                  if (!var10000x) {
                     return false;
                  }

                  var10000x = rj.t(var0, var1);
               }

               return var2x ? var10000x : var10000x;
            }

            @Override
            public BlockHitResult ray(BlockPos var1, Vec3 var2x, double var3x) {
               return rj.O(var0, var1, var2x, var3x, true);
            }

            @Override
            public boolean contextMatches(BlockHitResult var1, BlockPos var2x) {
               return rj.C(var1, var2x, var2, var6);
            }
         });
      } else {
         return null;
      }
   }

   private static boolean C(BlockHitResult var0, BlockPos var1, Item var2, boolean var3) {
      return P(var0, var2, var3, var1) != null;
   }

   public static rj.g Y(BlockHitResult var0, Item var1, boolean var2) {
      return P(var0, var1, var2, null);
   }

   private static rj.g P(BlockHitResult var0, Item var1, boolean var2, BlockPos var3) {
      boolean var4;
      Minecraft var5;
      int var6;
      Item var14;
      label79: {
         boolean var10000 = qe.L;
         var5 = Minecraft.getInstance();
         var4 = var10000;
         var6 = g(var1, var2);
         int var13 = var6;
         if (!var4) {
            if (var6 == -1) {
               return null;
            }

            var14 = var1;
            if (var4) {
               break label79;
            }

            var13 = (com.larpclient.DecompiledValues.integer(var1 instanceof BlockItem));
         }

         if (var13 == 0) {
            return null;
         }

         var14 = var1;
      }

      BlockItem var7 = (BlockItem)var14;
      if (!var4) {
         ItemStack var8 = var6 == -2 ? var5.player.getOffhandItem() : var5.player.getInventory().getItem(var6);
         InteractionHand var9 = var6 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
         BlockPlaceContext var10 = new BlockPlaceContext(var5.player, var9, var8, var0);
         BlockPlaceContext var15 = var10;
         if (!var4) {
            if (!var10.canPlace()) {
               return null;
            }

            var15 = var10;
         }

         BlockPos var11;
         label63: {
            var11 = var15.getClickedPos();
            BlockPos var16 = var3;
            if (!var4) {
               if (var3 == null) {
                  break label63;
               }

               var16 = var11;
            }

            if (!var16.equals(var3)) {
               return null;
            }
         }

         BlockState var12 = var7.getBlock().getStateForPlacement(var10);
         BlockState var17 = var12;
         if (!var4) {
            if (var12 == null) {
               return null;
            }

            var17 = var12;
         }

         boolean var18 = var17.canSurvive(var5.level, var11);
         if (!var4) {
            if (!var18) {
               return null;
            }

            var18 = var5.level.isUnobstructed(var12, var11, CollisionContext.placementContext(var5.player));
         }

         return var18 ? new rj.g(var11, var12) : null;
      } else {
         return null;
      }
   }

   public static BlockHitResult w(BlockPos var0, Vec3 var1, double var2) {
      return A(null, var0, var1, var2);
   }

   public static BlockHitResult A(Module var0, BlockPos var1, Vec3 var2, double var3) {
      return O(var0, var1, var2, var3, true);
   }

   public static BlockHitResult N(Vec3 var0, BlockPos var1, Vec3 var2, double var3) {
      return T(null, var0, var1, var2, var3);
   }

   public static BlockHitResult T(Module var0, Vec3 var1, BlockPos var2, Vec3 var3, double var4) {
      return W(var0, var1, var2, var3, var4, true);
   }

   public static boolean M(BlockPos var0, double var1) {
      return D(null, var0, var1);
   }

   public static boolean D(Module var0, BlockPos var1, double var2) {
      boolean var10000 = qe.L;
      LocalPlayer var5 = Minecraft.getInstance().player;
      boolean var4 = var10000;
      LocalPlayer var9 = var5;
      if (!var4) {
         if (var5 == null) {
            return false;
         }

         var9 = var5;
      }

      CombatLocalPlayerAccessor var6 = (CombatLocalPlayerAccessor)var9;
      float var7 = var6.larpYRotLast();
      float var8 = var6.larpXRotLast();
      float var10 = var7;
      if (!var4) {
         if (!Float.isFinite(var7)) {
            return false;
         }

         var10 = var8;
      }

      return Float.isFinite(var10) && O(var0, var1, Vec3.directionFromRotation(var8, var7), var2, true) != null;
   }

   public static boolean v(Module var0, BlockPos var1, Item var2, double var3, boolean var5, boolean var6, BooleanSupplier var7, Consumer<Boolean> var8) {
      return C(var0, var1, var2, var3, var5, var6, var7, () -> true, var8);
   }

   public static boolean C(
      Module var0, BlockPos var1, Item var2, double var3, boolean var5, boolean var6, BooleanSupplier var7, BooleanSupplier var8, Consumer<Boolean> var9
   ) {
      boolean var10 = qe.L;
      int var10000 = g(var2, var6);
      if (!var10) {
         if (var10000 != -1) {
            BlockHitResult var11 = S(var0, var1, var2, var3, var5, var6);
            if (!var10) {
               if (var11 != null) {
                  return k(var0, var1, var11, var2, var3, true, var5, var6, var7, var8, var9);
               }

               Y(var0, "No valid supported face, collision-free position or aim within native reach");
            }

            return false;
         }

         Y(var0, "Required item missing from held hands or hotbar");
         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public static boolean X(
      Module var0, BlockPos var1, BlockHitResult var2, Item var3, double var4, boolean var6, BooleanSupplier var7, BooleanSupplier var8, Consumer<Boolean> var9
   ) {
      Module var12 = null;
      boolean var10 = qe.L;
      int var10000 = g(var3, var6);
      if (!var10) {
         if (var10000 != -1) {
            label39: {
               if (var2 != null) {
                  boolean var11 = var3 instanceof BlockItem;
                  if (var10) {
                     return var11;
                  }

                  if (var11) {
                     var12 = var0;
                     if (var10) {
                        break label39;
                     }

                     if (f(var0)) {
                        var11 = v(var1, var3);
                        if (var10) {
                           return var11;
                        }

                        if (var11) {
                           var11 = C(var2, var1, var3, var6);
                           if (var10) {
                              return var11;
                           }

                           if (var11) {
                              return k(var0, var1, var2, var3, var4, true, true, var6, var7, var8, var9);
                           }
                        }
                     }
                  }
               }

               var12 = var0;
            }

            Y(var12, "The chosen support face no longer accepts this block");
            return false;
         }

         Y(var0, "Required item missing from held hands or hotbar");
         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public static boolean n(
      Module var0, BlockPos var1, Item var2, double var3, boolean var5, boolean var6, BooleanSupplier var7, BooleanSupplier var8, Consumer<Boolean> var9
   ) {
      boolean var10 = qe.L;
      int var10000 = (com.larpclient.DecompiledValues.integer(f(var0)));
      if (!var10) {
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            var10000 = g(var2, var6);
            if (var10) {
               return com.larpclient.DecompiledValues.bool(var10000);
            }

            if (var10000 != -1) {
               Minecraft var11 = Minecraft.getInstance();
               Vec3 var12 = var5 ? Vec3.atCenterOf(var1).subtract(var11.player.getEyePosition()) : var11.player.getLookAngle();
               BlockHitResult var13 = O(var0, var1, var12, var3, false);
               BlockHitResult var14 = var13;
               if (!var10) {
                  if (var13 == null && var5) {
                     var13 = s(var0, var1, var11.player.getEyePosition(), var3);
                  }

                  var14 = var13;
               }

               if (var14 == null) {
                  return false;
               }

               return k(var0, var1, var13, var2, var3, false, var5, var6, var7, var8, var9);
            }
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public static boolean G(Module var0, BlockPos var1, Item var2, double var3, boolean var5, boolean var6, BooleanSupplier var7, Consumer<Boolean> var8) {
      return n(var0, var1, var2, var3, var5, var6, var7, () -> true, var8);
   }

   private static BlockHitResult s(Module var0, BlockPos var1, Vec3 var2, double var3) {
      Vec3 var6 = Vec3.atCenterOf(var1);
      Direction[] var7 = m;
      int var8 = var7.length;
      boolean var5 = qe.L;
      int var9 = 0;

      while (var9 < var8) {
         Direction var10 = var7[var9];
         Vec3 var11 = new Vec3(var10.getStepX(), var10.getStepY(), var10.getStepZ());
         if (!(var2.subtract(var6.add(var11.scale(0.5))).dot(var11) <= 0.0)) {
            Iterator var10000 = D(var1, var10).iterator();

            label47:
            while (true) {
               Iterator var12 = var10000;

               while (true) {
                  if (!var12.hasNext()) {
                     break label47;
                  }

                  var10000 = var12;
                  if (var5) {
                     break;
                  }

                  label59: {
                     Vec3 var13 = (Vec3)var12.next();
                     BlockHitResult var14 = O(var0, var1, var13.subtract(var2), var3, false);
                     BlockHitResult var15 = var14;
                     if (!var5) {
                        if (var14 == null) {
                           break label59;
                        }

                        var15 = var14;
                     }

                     if (var5) {
                        return var15;
                     }

                     if (var15.getDirection() == var10) {
                        return var14;
                     }
                  }

                  if (var5) {
                     break label47;
                  }
               }
            }
         }

         var9++;
         if (var5) {
            break;
         }
      }

      return null;
   }

   private static boolean k(
      Module var0,
      BlockPos var1,
      BlockHitResult var2,
      Item var3,
      double var4,
      boolean var6,
      boolean var7,
      boolean var8,
      BooleanSupplier var9,
      BooleanSupplier var10,
      Consumer<Boolean> var11
   ) {
      Minecraft var12 = Minecraft.getInstance();
      rj.p var13 = new rj.p(var0, var1.immutable(), var2, var3, var4, var6, var7, var9, var10, var11, var12.level, var12.player, var12.player.tickCount);
      W.put(var0, var13);
      q7.j(var0, () -> X(var13, var8), () -> {
         boolean var3x = qe.L;
         rj.p var10000 = var13;
         if (!var3x) {
            if (!E(var13)) {
               return false;
            }

            var10000 = var13;
         }

         int var4x = (com.larpclient.DecompiledValues.integer(var10000.actionReady.getAsBoolean()));
         if (!var3x) {
            if (var4x == 0) {
               return false;
            }

            var4x = g(var3, var8);
         }

         return var4x != -1 && W(var13, var8) != null;
      });
      return true;
   }

   private static boolean E(rj.p var0) {
      boolean var10000 = qe.L;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      rj.p var3 = W;
      if (!var1) {
         if (W.get(var0.source) != var0) {
            return false;
         }

         var3 = (rj.p)var0.world;
      }

      int var8;
      label67: {
         Minecraft var10005 = var2;
         if (!var1) {
            if (var2.player == null) {
               var8 = 0;
               break label67;
            }

            var10005 = var2;
         }

         var8 = var10005.player.tickCount;
      }

      label77: {
         boolean var4 = Z(var3, var2.level, var0.player, var2.player, var0.tick, var8);
         if (!var1) {
            if (!var4) {
               return false;
            }

            var3 = var0;
            if (var1) {
               break label77;
            }

            var4 = var0.source.isRuntimeActive();
         }

         if (!var4) {
            return false;
         }

         var3 = var0;
      }

      boolean var6 = q7.z(var3.source);
      if (!var1) {
         if (!var6) {
            return false;
         }

         var6 = var2.isWindowActive();
      }

      if (!var1) {
         label43: {
            if (!var6) {
               var3 = var0;
               if (var1) {
                  break label43;
               }

               if (!var0.source.allowsScreenInteractions()) {
                  return false;
               }
            }

            var3 = var0;
         }

         var6 = var3.valid.getAsBoolean();
      }

      return var1 ? var6 : var6;
   }

   private static BlockHitResult W(rj.p var0, boolean var1) {
      boolean var12 = false;
      boolean var13 = false;
      rj.p var10 = null;
      boolean var2 = qe.L;
      if (!E(var0)) {
         return null;
      }

      BlockHitResult var4;
      label160: {
         Minecraft var3 = Minecraft.getInstance();
         var4 = O(var0.source, var0.hit.getBlockPos(), var3.player.getLookAngle(), var0.range, var0.place);
         BlockHitResult var10000 = var4;
         if (!var2) {
            if (var4 == null) {
               break label160;
            }

            var10000 = var4;
         }

         if (var10000.getDirection() == var0.hit.getDirection()) {
            label195: {
               var10 = var0;
               label151:
               if (!var2) {
                  if (var0.place) {
                     boolean var11 = b(var4.getBlockPos());
                     if (!var2) {
                        if (!var11) {
                           break label195;
                        }

                        var10 = var0;
                        if (var2) {
                           break label151;
                        }

                        var11 = t(var0.source, var4.getBlockPos());
                     }

                     if (!var11) {
                        break label195;
                     }
                  }

                  var10 = var0;
               }

               label168: {
                  label169: {
                     label170: {
                        label171: {
                           label126:
                           if (!var2) {
                              if (var10.place) {
                                 var10 = var0;
                                 if (var2) {
                                    break label126;
                                 }

                                 if (var0.source instanceof rj.v var5) {
                                    var12 = var5.waitsForSentLook();
                                    if (var2) {
                                       break label171;
                                    }

                                    if (var12) {
                                       CombatLocalPlayerAccessor var9 = (CombatLocalPlayerAccessor)var3.player;
                                       BlockHitResult var7 = O(
                                          var0.source,
                                          var0.hit.getBlockPos(),
                                          Vec3.directionFromRotation(var9.larpXRotLast(), var9.larpYRotLast()),
                                          var0.range,
                                          true
                                       );
                                       if (var2) {
                                          return null;
                                       }

                                       if (var7 == null || var7.getDirection() != var0.hit.getDirection()) {
                                          s(
                                             var0.source,
                                             "The look the server has does not reach the support face "
                                                + var0.hit.getDirection().getSerializedName()
                                                + " of "
                                                + var0.hit.getBlockPos().toShortString()
                                                + " yet; waiting a tick"
                                          );
                                          return null;
                                       }
                                    }
                                 }
                              }

                              var10 = var0;
                           }

                           if (var2) {
                              break label170;
                           }

                           var12 = var10.place;
                        }

                        if (var12) {
                           var13 = var3.player.isShiftKeyDown();
                           if (var2) {
                              break label169;
                           }

                           if (!var13) {
                              BlockState var8 = var3.level.getBlockState(var4.getBlockPos());
                              BlockState var14 = var8;
                              if (!var2) {
                                 if (var8.hasBlockEntity()) {
                                    return null;
                                 }

                                 var14 = var8;
                              }

                              if (!var2) {
                                 if (var14.getBlock() instanceof RespawnAnchorBlock) {
                                    return null;
                                 }

                                 var14 = var8;
                              }

                              var13 = var14.getBlock() instanceof CraftingTableBlock;
                              if (var2) {
                                 break label169;
                              }

                              if (var13) {
                                 return null;
                              }
                           }
                        }

                        var10 = var0;
                     }

                     if (var2) {
                        break label168;
                     }

                     var13 = var10.place;
                  }

                  if (!var13) {
                     return var4;
                  }

                  var10 = var0;
               }

               if (!var2) {
                  if (v(var10.target, var0.item)) {
                     if (var2) {
                        return var4;
                     }

                     if (C(var4, var0.target, var0.item, var1)) {
                        return var4;
                     }
                  }

                  var10 = var0;
               }

               s(var10.source, "Native placement context rejects the current block position, support or entity collision");
               return null;
            }

            s(var0.source, "The support " + var4.getBlockPos().toShortString() + " is gone or not trusted yet; waiting instead of an air place");
            return null;
         }
      }

      Module var16;
      String var17;
      String var10001;
      String var10002;
      label69: {
         var16 = var0.source;
         var10001 = var0.hit.getDirection().getSerializedName();
         var10002 = var0.hit.getBlockPos().toShortString();
         BlockHitResult var10003 = var4;
         if (!var2) {
            if (var4 == null) {
               var17 = " (looking at no block of it)";
               break label69;
            }

            var10003 = var4;
         }

         var17 = " (looking at its " + var10003.getDirection().getSerializedName() + " face)";
      }

      s(var16, "Current look does not reach the planned support face " + var10001 + " of " + var10002 + var17 + "; check competing rotations or Crosshair aim");
      return null;
   }

   public static void J() {
      boolean var0;
      Optional var1;
      Object var8;
      label119: {
         label118: {
            label117: {
               W.values().removeIf(var0x -> {
                  boolean var1x = qe.L;
                  rj.p var10000x = var0x;
                  if (!var1x) {
                     if (E(var0x)) {
                        return false;
                     }

                     var10000x = var0x;
                  }

                  s(var10000x.source, "Intent expired or its target, player, world, focus or pause condition changed");
                  return true;
               });
               boolean var10000 = qe.L;
               var1 = W.values().stream().filter(var0x -> {
                  boolean var1x = qe.L;
                  rj.p var10000x = var0x;
                  if (!var1x) {
                     if (!var0x.visible) {
                        return false;
                     }

                     var10000x = var0x;
                  }

                  if (!var1x) {
                     if (!E(var10000x)) {
                        return false;
                     }

                     var10000x = var0x;
                  }

                  boolean var2x = q7.i(var10000x.source);
                  return var1x ? var2x : var2x;
               }).max(Comparator.comparingInt(var0x -> q7.K(var0x.source.getName())));
               var0 = var10000;
               Object var7 = var1;
               if (!var0) {
                  if (var1.isEmpty()) {
                     break label117;
                  }

                  var8 = var1;
                  if (var0) {
                     break label119;
                  }

                  var7 = var1.get();
               }

               if (((rj.p)var7).source instanceof vb) {
                  break label118;
               }
            }

            qe.i(qe.i.O);
         }

         var8 = var1;
      }

      label106: {
         label105: {
            label104: {
               if (!var0) {
                  if (var8.isEmpty()) {
                     break label104;
                  }

                  var8 = var1;
                  if (var0) {
                     break label106;
                  }

                  var8 = var1.get();
               }

               if (((rj.p)var8).source instanceof vi) {
                  break label105;
               }
            }

            qe.i(qe.i.C);
         }

         var8 = var1;
      }

      label93: {
         label92: {
            label91: {
               if (!var0) {
                  if (var8.isEmpty()) {
                     break label91;
                  }

                  var8 = var1;
                  if (var0) {
                     break label93;
                  }

                  var8 = var1.get();
               }

               if (((rj.p)var8).source instanceof vk) {
                  break label92;
               }
            }

            qe.i(qe.i.d);
         }

         var8 = var1;
      }

      label80: {
         label79: {
            label78: {
               if (!var0) {
                  if (var8.isEmpty()) {
                     break label78;
                  }

                  var8 = var1;
                  if (var0) {
                     break label80;
                  }

                  var8 = var1.get();
               }

               if (((rj.p)var8).source instanceof va) {
                  break label79;
               }
            }

            qe.i(qe.i.r);
         }

         var8 = var1;
      }

      label67:
      if (!var0) {
         if (var8.isPresent()) {
            var8 = var1;
            if (var0) {
               break label67;
            }

            if (!qm.p(((rj.p)var1.get()).source)) {
               qe.i(qe.i.Q);
            }
         }

         var8 = var1;
      }

      if (!var0) {
         if (var8.isEmpty()) {
            return;
         }

         var8 = var1.get();
      }

      label59: {
         float[] var4;
         label58: {
            rj.p var2 = (rj.p)var8;
            Minecraft var3 = Minecraft.getInstance();
            var4 = h_.J(var3.player.getEyePosition(), var2.hit.getLocation());
            Module var6 = var2.source;
            Module var12 = var6;
            if (!var0) {
               if (!(var6 instanceof rj.v)) {
                  break label58;
               }

               var12 = var6;
            }

            rj.v var5 = (rj.v)var12;
            var5.aimPlacement(var4[0], var4[1]);
            if (!var0) {
               break label59;
            }
         }

         h_.Z(h_.d.W, var4[0], var4[1], 1.0);
      }

      h_.k();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void X(rj.p var0, boolean var1) {
      boolean var2 = qe.L;
      rj.p var10000 = var0;
      if (!var2) {
         if (!var0.actionReady.getAsBoolean()) {
            return;
         }

         var10000 = var0;
      }

      BlockHitResult var3 = W(var10000, var1);
      int var4 = g(var0.item, var1);
      if (!var2) {
         if (var3 != null && var4 != -1) {
            Minecraft var5 = Minecraft.getInstance();
            int var6 = var5.player.getInventory().getSelectedSlot();
            boolean var11 = false /* VF: Semaphore variable */;

            try {
               var11 = true;
               int var16 = var4;
               if (!var2) {
                  if (var4 >= 0) {
                     var5.player.getInventory().setSelectedSlot(var4);
                  }

                  var16 = var4;
               }

               InteractionHand var7 = var16 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
               boolean var8 = var5.gameMode.useItemOn(var5.player, var7, var3).consumesAction();
               if (var2) {
                  var11 = false;
                  return;
               }

               if (var8) {
                  ek.m(var5.player, var7);
               }

               var0.completed.accept(var8);
               var11 = false;
            } finally {
               if (var11) {
                  var5.player.getInventory().setSelectedSlot(var6);
                  W.remove(var0.source, var0);
               }
            }

            var5.player.getInventory().setSelectedSlot(var6);
            W.remove(var0.source, var0);
            return;
         }

         s(var0.source, "Execution lost its valid support ray or inventory item");
      }
   }

   private rj() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public abstract static class a extends Module implements rj.v {
      protected final com.larpclient.module.z T;
      protected final com.larpclient.module.z W;
      protected final com.larpclient.module.z c;
      protected final com.larpclient.module.i z;
      protected final com.larpclient.module.q J;
      protected final com.larpclient.module.q V;
      protected final com.larpclient.module.q P;
      private long o;
      private String K;
      private static  String[] t;
      private static  String[] v;

      protected a(String var1, String var2) {
         this(var1, var2, 0);
      }

      protected a(String var1, String var2, int var3) {
         boolean var10000 = qe.L;
         super(var1, var2, Category.COMBAT, -1);
         boolean var4 = var10000;
         this.T = this.d("Range", "Placement reach capped by native block reach", 4.1, 1.0, 6.0, 0.1);
         this.W = this.d("Target Range", "Search distance for survival opponents", 6.0, 1.0, 12.0, 0.5);
         this.K = "Waiting for a target";
         this.c = this.d("Delay Per Action", "Ticks between native placement attempts", var3, 0.0, 20.0, 1.0);
         this.z = this.addSetting(new com.larpclient.module.i("Rotation", "Visible turns the player; Crosshair waits for your aim", "Visible", "Visible", "Crosshair"));
         this.J = this.H("Auto Switch", "Use hotbar blocks and restore the selected slot", true);
         this.V = this.H("Pause Using Item", "Pause while eating or using an item", true);
         this.P = this.H("Pause Mining", "Pause while the attack key is held", true);
         if (var4) {
            Module.Z = !Module.Z;
         }
      }

      protected void aim(float var1, float var2) {
         h_.Z(h_.d.W, var1, var2, 1.0);
      }

      @Override
      public final void aimPlacement(float var1, float var2) {
         this.aim(var1, var2);
      }

      protected final void p(boolean var1) {
         this.o = mc.level.getGameTime() + Math.max(1, this.c.getValue().intValue());
         this.c(var1 ? "Waiting for world update" : "Placement rejected; retrying");
      }

      protected final com.larpclient.module.z d(String var1, String var2, double var3, double var5, double var7, double var9) {
         return this.addSetting(new com.larpclient.module.z(var1, var2, var3, var5, var7, var9));
      }

      protected final com.larpclient.module.q H(String var1, String var2, boolean var3) {
         return this.addSetting(new com.larpclient.module.q(var1, var2, var3));
      }

      @Override
      public Module.q getTickPhase() {
         return Module.q.w;
      }

      @Override
      public Set<com.larpclient.module.y> getNetworkImpacts() {
         return Set.of(com.larpclient.module.y.U);
      }

      protected final void c(String var1) {
         label25: {
            boolean var2 = qe.L;
            String var10000 = var1;
            String var10001 = this.K;
            if (!var2) {
               if (var1.equals(this.K)) {
                  break label25;
               }

               var10000 = var1;
               var10001 = "Preparing";
            }

            if (!var2) {
               if (var10000.startsWith(var10001)) {
                  break label25;
               }

               var10000 = var1;
               var10001 = "Waiting for world update";
            }

            if (!var10000.equals(var10001)) {
               rj.s(this, var1);
            }
         }

         this.K = var1;
      }

      @Override
      public String getStatus() {
         return this.K;
      }

      protected final boolean X() {
         boolean var1 = qe.L;
         byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.T()));
         if (!var1) {
            if (var10000 == 0) {
               return false;
            }

            long var2;
            var10000 = (byte)((var2 = mc.level.getGameTime() - this.o) == 0L ? 0 : (var2 < 0L ? -1 : 1));
         }

         return (boolean)(var1 ? (var10000 != 0) : var10000 >= 0);
      }

      protected final boolean T() {
         boolean var1;
         Object var3;
         label57: {
            label58: {
               var1 = qe.L;
               boolean var10000 = q7.n();
               if (!var1) {
                  if (!var10000) {
                     return false;
                  }

                  var3 = mc;
                  if (var1) {
                     break label58;
                  }

                  var10000 = mc.isWindowActive();
               }

               if (!var10000) {
                  return false;
               }

               var3 = this.V;
               if (var1) {
                  break label57;
               }

               var3 = this.V.getValue();
            }

            if ((Boolean)var3) {
               var3 = mc;
               if (var1) {
                  break label57;
               }

               if (mc.player.isUsingItem()) {
                  return false;
               }
            }

            var3 = this.P.getValue();
         }

         boolean var4 = (Boolean)var3;
         if (var1) {
            return var4;
         }

         if (!var4) {
            return true;
         }

         var4 = mc.options.keyAttack.isDown();
         return var1 ? var4 : !var4;
      }

      protected final boolean V(BlockPos var1, Item var2) {
         return rj.g(var2, this.J.getValue()) != -1 && rj.g(var1, var2, this.T.getValue(), this.z.b("Visible"), this.J.getValue()) != null;
      }

      protected final boolean T(Player var1) {
         boolean var2 = qe.L;
         Player var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return false;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == mc.player) {
               return false;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.level() != mc.level) {
               return false;
            }

            var10000 = var1;
         }

         boolean var4 = var10000.isAlive();
         if (var2) {
            return var4;
         }

         if (var4) {
            boolean var8 = var1.isSpectator();
            if (var2) {
               return var8;
            }

            if (!var8) {
               boolean var9 = var1.isCreative();
               if (var2) {
                  return var9;
               }

               if (!var9) {
                  boolean var10 = var1.isRemoved();
                  if (var2) {
                     return var10;
                  }

                  if (!var10) {
                     double var7;
                     int var11 = (var7 = mc.player.distanceToSqr(var1) - this.W.getValue() * this.W.getValue()) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
                     if (var2) {
                        return com.larpclient.DecompiledValues.bool(var11);
                     }

                     if (var11 <= 0) {
                        w0 var3 = rm.O(w0.class);
                        w0 var5 = var3;
                        if (!var2) {
                           if (var3 == null) {
                              return true;
                           }

                           var5 = var3;
                        }

                        boolean var6 = var5.p(var1.getName().getString());
                        if (var2) {
                           return var6;
                        }

                        if (var6) {
                           return false;
                        }

                        return true;
                     }
                  }
               }
            }
         }

         return false;
      }

      protected final Player f() {
         return mc.level.players().stream().filter(this::T).min(Comparator.comparingDouble(mc.player::distanceToSqr)).orElse(null);
      }

      protected final boolean S(BlockPos var1, Item var2, Player var3) {
         return rj.v(this, var1, var2, this.T.getValue(), this.z.b("Visible"), this.J.getValue(), () -> {
            boolean var2x = qe.L;
            rj.a var10000 = this;
            if (!var2x) {
               if (!this.X()) {
                  return false;
               }

               var10000 = this;
            }

            boolean var3x = var10000.T(var3);
            return var2x ? var3x : var3x;
         }, this::p);
      }

      @Override
      public void onEnable() {
         this.o = 0L;
         rj.T.remove(this);
         rj.z.remove(this);
         gw.C(this.getName(), "Native placement enabled; rotation={}, range={}, autoSwitch={}", this.z.getValue(), this.T.getValue(), this.J.getValue());
      }

      @Override
      public void onDisable() {
         rj.A(this);
         this.o = 0L;
         this.K = "Waiting for a target";
         gw.a(this.getName(), "Placement intents cleared");
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String b(int var0, int var1) { return ""; }
   }

   public static final class b {
      private final Vec3 V;
      private final Set<BlockPos> Z;
      private final Map<BlockPos, List<rj.b.k>> i;
      private final Set<BlockPos> a;

      public b(Collection<BlockPos> var1, Vec3 var2, rj.c var3) {
      b var31 = null;
         int var10000 = (com.larpclient.DecompiledValues.integer(qe.L));
         this.i = new HashMap<>();
         this.a = new HashSet<>();
         boolean var4 = com.larpclient.DecompiledValues.bool(var10000);
         this.V = var2;
         this.Z = new LinkedHashSet<>(var1);
         Iterator var5 = this.Z.iterator();

         while (true) {
            if (var5.hasNext()) {
               BlockPos var6 = (BlockPos)var5.next();
               ArrayList var7 = new ArrayList();
               Direction[] var8 = Direction.values();
               var10000 = var8.length;
               if (var4) {
                  break;
               }

               int var9 = var10000;
               int var10 = 0;

               label146: {
                  while (var10 < var9) {
                     if (var4) {
                        break label146;
                     }

                     label142: {
                        Direction var11;
                        BlockPos var12;
                        boolean var13;
                        label141: {
                           var11 = var8[var10];
                           var12 = var6.relative(var11);
                           var13 = this.Z.contains(var12);
                           boolean var24 = var13;
                           if (!var4) {
                              if (var13) {
                                 break label141;
                              }

                              var24 = var3.usableSupport(var12);
                           }

                           if (!var24) {
                              break label142;
                           }
                        }

                        Direction var14 = var11.getOpposite();
                        Vec3 var15 = new Vec3(var14.getStepX(), var14.getStepY(), var14.getStepZ());
                        if (!(var2.subtract(Vec3.atCenterOf(var12).add(var15.scale(0.5))).dot(var15) <= 1.0E-4)) {
                           for (Object var25 : rj.D(var12, var14)) {
                              if (var4) {
                                 break label146;
                              }

                              label128: {
                                 Vec3 var17 = (Vec3)var25;
                                 if (var13) {
                                    BlockHitResult var18 = var3.clip(var2, var17);
                                    if (var4) {
                                       break label128;
                                    }

                                    if (var18.getType() == Type.BLOCK) {
                                       boolean var26 = var18.getBlockPos().equals(var12);
                                       if (var4) {
                                          break label128;
                                       }

                                       if (!var26) {
                                          continue;
                                       }
                                    }
                                 } else {
                                    BlockHitResult var22 = var3.clip(var2, var17.add(var17.subtract(var2).normalize().scale(0.05)));
                                    BlockHitResult var27 = var22;
                                    if (!var4) {
                                       if (var22.getType() != Type.BLOCK) {
                                          continue;
                                       }

                                       var27 = var22;
                                    }

                                    if (!var4) {
                                       if (!var27.getBlockPos().equals(var12)) {
                                          continue;
                                       }

                                       var27 = var22;
                                    }

                                    if (var27.getDirection() != var14) {
                                       continue;
                                    }

                                    boolean var28 = var3.fits(var22, var6);
                                    if (var4) {
                                       break label128;
                                    }

                                    if (!var28) {
                                       continue;
                                    }
                                 }

                                 var7.add(new rj.b.k(var12, var17));
                              }

                              if (var4) {
                                 break;
                              }
                           }
                        }
                     }

                     var10++;
                     if (var4) {
                        break;
                     }
                  }

                  this.i.put(var6, var7);
               }

               if (!var4) {
                  continue;
               }
            }

            var10000 = 1;
            break;
         }

         int var19 = var10000;

         while (var19 != 0) {
            var19 = 0;
            rj.b var29 = this;

            label85:
            while (true) {
               for (BlockPos var21 : var29.Z) {
                  var29 = this;
                  if (var4) {
                     continue label85;
                  }

                  label79: {
                     label162: {
                        Object var30 = this.a;
                        if (!var4) {
                           if (this.a.contains(var21)) {
                              break label79;
                           }

                           var31 = this;
                           if (var4) {
                              break label162;
                           }

                           var30 = this.i.get(var21);
                        }

                        if (!((List)var30).stream().anyMatch(this::H)) {
                           break label79;
                        }

                        var31 = this;
                     }

                     var31.a.add(var21);
                     var19 = 1;
                  }

                  if (var4) {
                     break;
                  }
               }

               if (var4) {
                  return;
               }
               break;
            }
         }
      }

      private boolean H(rj.b.k var1) {
         boolean var2 = qe.L;
         boolean var10000 = this.Z.contains(var1.support());
         if (!var2) {
            if (var10000) {
               var10000 = this.a.contains(var1.support());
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

      public BlockPos p(BlockPos var1) {
         boolean var10000 = qe.L;
         AABB var3 = new AABB(var1);
         Iterator var4 = this.a.iterator();
         boolean var2 = var10000;

         while (var4.hasNext()) {
            BlockPos var5 = (BlockPos)var4.next();
            Object var6 = var5;
            if (!var2) {
               if (var5.equals(var1)) {
                  continue;
               }

               var6 = this.i.get(var5);
            }

            if (((List)var6).stream().filter(this::H).noneMatch(var3x -> {
               boolean var4x = qe.L;
               boolean var10000x = var3x.support().equals(var1);
               if (!var4x) {
                  if (!var10000x) {
                     var10000x = var3.clip(this.V, var3x.point()).isEmpty();
                     if (var4x) {
                        return var10000x;
                     }

                     if (!var10000x) {
                        return false;
                     }
                  }

                  var10000x = true;
               }

               return var10000x;
            })) {
               return var5;
            }

            if (var2) {
               break;
            }
         }

         return null;
      }

      private record k(BlockPos support, Vec3 point) {
      }
   }

   public interface c {
      boolean usableSupport(BlockPos var1);

      BlockHitResult clip(Vec3 var1, Vec3 var2);

      boolean fits(BlockHitResult var1, BlockPos var2);
   }

   public record g(BlockPos target, BlockState state) {
   }

   private record p(
      Module source,
      BlockPos target,
      BlockHitResult hit,
      Item item,
      double range,
      boolean place,
      boolean visible,
      BooleanSupplier valid,
      BooleanSupplier actionReady,
      Consumer<Boolean> completed,
      Object world,
      Object player,
      int tick
   ) {
   }

   public interface u {
      boolean replaceable(BlockPos var1);

      boolean usableSupport(BlockPos var1);

      BlockHitResult ray(BlockPos var1, Vec3 var2, double var3);

      boolean contextMatches(BlockHitResult var1, BlockPos var2);
   }

   public interface v {
      void aimPlacement(float var1, float var2);

      default boolean trustsSupport(BlockPos var1) {
         return true;
      }

      default boolean waitsForSentLook() {
         return false;
      }
   }
}
