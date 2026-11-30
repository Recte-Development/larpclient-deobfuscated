package com.larpclient.loader.features.q8;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public final class ba {
   private static final Set<Block> g = Set.of(Blocks.BEACON, Blocks.RESPAWN_ANCHOR, Blocks.ENCHANTING_TABLE, Blocks.CRAFTER, Blocks.OBSERVER, Blocks.CONDUIT);
   private static final Set<Block> j = Set.of(Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.BARREL, Blocks.HOPPER, Blocks.DISPENSER, Blocks.DROPPER);
   private static final Set<Block> B = Set.of(
      Blocks.CRAFTING_TABLE,
      Blocks.FURNACE,
      Blocks.BLAST_FURNACE,
      Blocks.SMOKER,
      Blocks.ANVIL,
      Blocks.CHIPPED_ANVIL,
      Blocks.DAMAGED_ANVIL,
      Blocks.BREWING_STAND,
      Blocks.SMITHING_TABLE,
      Blocks.LOOM,
      Blocks.STONECUTTER,
      Blocks.GRINDSTONE,
      Blocks.CARTOGRAPHY_TABLE,
      Blocks.FLETCHING_TABLE,
      Blocks.COMPOSTER
   );
   private static final Set<Block> X = Set.of(
      Blocks.GLASS,
      Blocks.GLASS_PANE,
      Blocks.TINTED_GLASS,
      Blocks.IRON_BLOCK,
      Blocks.GOLD_BLOCK,
      Blocks.DIAMOND_BLOCK,
      Blocks.EMERALD_BLOCK,
      Blocks.NETHERITE_BLOCK,
      Blocks.REDSTONE_BLOCK,
      Blocks.POLISHED_DEEPSLATE,
      Blocks.DEEPSLATE_BRICKS,
      Blocks.DEEPSLATE_TILES
   );

   public static boolean G(BlockState var0) {
      int var1;
      BlockState var10000;
      var1 = __$h.e;
      var10000 = var0;
      label26:
      if (var1 == 0) {
         if (!var0.is(Blocks.BEEHIVE)) {
            var10000 = var0;
            if (var1 != 0) {
               break label26;
            }

            if (!var0.is(Blocks.BEE_NEST)) {
               return false;
            }
         }

         var10000 = var0;
      }

      int var2 = (Integer)var10000.getValue(BlockStateProperties.LEVEL_HONEY);
      return (boolean)(var1 != 0 ? (var2 != 0) : var2 == 5);
   }

   public static ba.f C(BlockState var0, int var1, boolean var2) {
      java.util.Set<net.minecraft.world.level.block.Block> var8 = null;
      Block var10 = null;
      BlockState var12 = null;
      BlockState var6 = null;
      int var10000 = __$h.e;
      Block var4 = var0.getBlock();
      int var3 = var10000;
      int var5 = (var4 instanceof ShulkerBoxBlock ? 1 : 0);
      if (var3 == 0) {
         if (var5 != 0) {
            return ba.f.h;
         }

         var5 = (g.contains(var4) ? 1 : 0);
      }

      label128: {
         if (var3 == 0) {
            if (var5 != 0) {
               return ba.f.h;
            }

            var6 = var0;
            if (var3 != 0) {
               break label128;
            }

            var5 = (G(var0) ? 1 : 0);
         }

         if (var5 != 0) {
            return ba.f.h;
         }

         var6 = var0;
      }

      Block var10001;
      label130: {
         var5 = (var6.is(Blocks.ENDER_CHEST) ? 1 : 0);
         if (var3 == 0) {
            if (var5 != 0) {
               return var2 ? ba.f.k : ba.f.h;
            }

            var8 = j;
            var10001 = var4;
            if (var3 != 0) {
               break label130;
            }

            var5 = (j.contains(var4) ? 1 : 0);
         }

         if (var5 != 0) {
            return ba.f.k;
         }

         var8 = B;
         var10001 = var4;
      }

      if (var3 == 0) {
         if (var8.contains(var10001)) {
            return ba.f.z;
         }

         var8 = X;
         var10001 = var4;
      }

      label133: {
         var5 = (var8.contains(var10001) ? 1 : 0);
         if (var3 == 0) {
            if (var5 != 0) {
               return ba.f.G;
            }

            var10 = var4;
            if (var3 != 0) {
               break label133;
            }

            var5 = (var4 instanceof StainedGlassBlock ? 1 : 0);
         }

         if (var5 != 0) {
            return ba.f.G;
         }

         var10 = var4;
      }

      label135: {
         var5 = (var10 instanceof StainedGlassPaneBlock ? 1 : 0);
         if (var3 == 0) {
            if (var5 != 0) {
               return ba.f.G;
            }

            var12 = var0;
            if (var3 != 0) {
               break label135;
            }

            var5 = (var0.is(Blocks.DEEPSLATE) ? 1 : 0);
         }

         if (var5 != 0) {
            var12 = var0;
            if (var3 != 0) {
               break label135;
            }

            if (var0.getValue(BlockStateProperties.AXIS) != Axis.Y) {
               return ba.f.J;
            }
         }

         var12 = var0;
      }

      var5 = (var12.is(Blocks.COBBLED_DEEPSLATE) ? 1 : 0);
      if (var3 == 0) {
         if (var5 != 0) {
            return ba.f.J;
         }

         var5 = var1;
      }

      if (var3 == 0) {
         if (var5 < 16) {
            return ba.f.n;
         }

         var5 = (var0.is(Blocks.DEEPSLATE) ? 1 : 0);
      }

      return var5 != 0 ? ba.f.J : ba.f.n;
   }

   public enum f {
      n(),
      k(),
      z(),
      G(),
      J(),
      h();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public static final class o {
      private static final ba.f[] V = ba.f.values();
      private static final int r = 256;
      private final BlockState[] v = new BlockState[256];
      private final byte[] C = new byte[256];
      private final byte[] B = new byte[256];
      private boolean E;

      public ba.f b(BlockState var1, int var2, boolean var3) {
         int var4 = __$h.e;
         int var10000 = (var3 ? 1 : 0);
         if (var4 == 0) {
            if (var3 != this.E) {
               this.w();
               this.E = (boolean)var3;
            }

            var10000 = System.identityHashCode(var1) & 0xFF;
         }

         int var5;
         label28: {
            var5 = var10000;
            BlockState[] var6 = this.v;
            if (var4 == 0) {
               if (this.v[var5] == var1) {
                  break label28;
               }

               this.C[var5] = (byte)ba.C(var1, 15, (boolean)var3).ordinal();
               this.B[var5] = (byte)ba.C(var1, 16, (boolean)var3).ordinal();
               var6 = this.v;
            }

            var6[var5] = var1;
         }

         int var10001 = var2;
         if (var4 == 0) {
            var10001 = var2 >= 16 ? this.B[var5] : this.C[var5];
         }

         return V[var10001];
      }

      public void w() {
         Arrays.fill(this.v, null);
      }
   }

   public static final class w {
      private final Map<Integer, com.larpclient.loader.features.q8.ba.w.x> j = new HashMap<>();
      private final ba.o Y = new ba.o();
      private com.larpclient.loader.features.q8.ba.w.x I;
      private int n;

      public void i() {
         this.j.clear();
         this.I = null;
      }

      public int W() {
         return this.j.size();
      }

      public ba.f k(BlockState var1, int var2, boolean var3) {
         return this.Y.b(var1, var2, var3);
      }

      public void m(BlockState var1, int var2, boolean var3, boolean var4) {
         this.m(var1, 0, var2, 0, var3, var4);
      }

      public void m(BlockState var1, int var2, int var3, int var4, boolean var5, boolean var6) {
         this.H(this.Y.b(var1, var3, var5), var1, var2, var3, var4, var5, var6);
      }

      public void H(ba.f var1, BlockState var2, int var3, int var4, int var5, boolean var6, boolean var7) {
      boolean var11 = false;
      w var12 = null;
      com.larpclient.loader.features.q8.ba.w.x var13 = null;
         int var8 = __$h.e;
         ba.f var10000 = var1;
         if (var8 == 0) {
            if (var1 == ba.f.n) {
               return;
            }

            var10000 = var1;
         }

         label89: {
            if (var10000 == ba.f.J) {
               var11 = var7;
               if (var8 != 0) {
                  break label89;
               }

               if (var7 == false) {
                  return;
               }
            }

            var11 = var4 >> 4;
         }

         int var9;
         label78: {
            var9 = (var11 ? 1 : 0);
            var12 = this;
            label77:
            if (var8 == 0) {
               if (this.I != null) {
                  var12 = this;
                  if (var8 != 0) {
                     break label77;
                  }

                  if (this.n == var9) {
                     var13 = this.I;
                     break label78;
                  }
               }

               var12 = this.j.get(var9);
            }

            var13 = (com.larpclient.loader.features.q8.ba.w.x)var12;
         }

         com.larpclient.loader.features.q8.ba.w.x var10 = var13;
         if (var8 == 0) {
            if (var10 == null) {
               this.j.put(var9, var10 = new com.larpclient.loader.features.q8.ba.w.x(var4));
            }

            this.I = var10;
            this.n = var9;
         }

         label67: {
            boolean var14 = var2.is(Blocks.ENDER_CHEST);
            if (var8 == 0) {
               if (!var14) {
                  break label67;
               }

               var14 = var6;
            }

            if (!var14) {
               var10.i++;
            }
         }

         var10000 = var1;
         if (var8 == 0) {
            if (var1 != ba.f.J) {
               var10.G(var3, var4, var5);
            }

            var10000 = var1;
         }

         switch (var10000) {
            case k:
               var10.W++;
               if (var8 == 0) {
                  break;
               }
            case z:
               var10.J++;
               if (var8 == 0) {
                  break;
               }
            case G:
               var10.k++;
               if (var8 == 0) {
                  break;
               }
            case J:
               var10.F++;
               if (var8 == 0) {
                  break;
               }
            case h:
               com.larpclient.loader.features.q8.ba.w.x var16 = var10;
               int var10001 = var10.I;
               if (var8 == 0) {
                  var10.I++;
                  if (!var10.v.isEmpty()) {
                     return;
                  }

                  var10.v = var2.getBlock().getName().getString();
                  var16 = var10;
                  var10001 = var4;
               }

               var16.q = var10001;
         }
      }

      public bt C(String var1, int var2, int var3) {
         return this.b(var1, var2, var3, 1);
      }

      public bt b(String var1, int var2, int var3, int var4) {
      int var12 = 0;
         bt var6 = bt.EMPTY;
         int var5 = __$h.e;
         Iterator var7 = this.j.values().iterator();

         bt var10000;
         while (true) {
            if (var7.hasNext()) {
               com.larpclient.loader.features.q8.ba.w.x var8 = (com.larpclient.loader.features.q8.ba.w.x)var7.next();
               bt var9 = var8.Y();
               var10000 = var9;
               if (var5 != 0) {
                  break;
               }

               label56: {
                  label55: {
                     label66: {
                        byte var11;
                        byte var10 = (byte)(var9.qualifies(var1, var2, var3, var4) ? 1 : 0);
                        var11 = (byte)(var6.qualifies(var1, var2, var3, var4) ? 1 : 0);
                        var12 = var10;
                        label53:
                        if (var5 == 0) {
                           if (var10 != 0) {
                              var12 = var11;
                              if (var5 != 0) {
                                 break label53;
                              }

                              if (var11 == 0) {
                                 break label66;
                              }
                           }

                           var12 = var10;
                        }

                        if (var5 == 0) {
                           if (var12 != var11) {
                              break label56;
                           }

                           var10000 = var9;
                           if (var5 != 0) {
                              break label55;
                           }

                           var12 = var9.weight();
                        }

                        if (var12 <= var6.weight()) {
                           int var14 = var9.weight();
                           bt var10001 = var6;
                           if (var5 == 0) {
                              if (var14 != var6.weight()) {
                                 break label56;
                              }

                              var10000 = var9;
                              if (var5 != 0) {
                                 break label55;
                              }

                              var14 = var9.sampleY();
                              var10001 = var6;
                           }

                           if (var14 >= var10001.sampleY()) {
                              break label56;
                           }
                        }
                     }

                     var10000 = var9;
                  }

                  var6 = var10000;
               }

               if (var5 == 0) {
                  continue;
               }
            }

            var10000 = var6;
            break;
         }

         return var10000;
      }
   
   public static class x { public x(Object... args) {} 
    public static <T> T G(Object... args) { return null; }

    public static int I = 0;

    public static bt Y(Object... args) { return null; }
}
}
}
