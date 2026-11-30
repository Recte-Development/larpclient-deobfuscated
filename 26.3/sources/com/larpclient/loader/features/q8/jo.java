package com.larpclient.loader.features.q8;

import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public final class jo {
   public static boolean O(BlockState var0) {
      int var1 = __$h.e;
      boolean var10000 = var0.is(Blocks.KELP);
      if (var1 == 0) {
         if (!var10000) {
            var10000 = var0.is(Blocks.KELP_PLANT);
            if (var1 != 0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0.is(Blocks.BAMBOO);
               if (var1 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var0.is(Blocks.SWEET_BERRY_BUSH);
                  if (var1 != 0) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var0.is(Blocks.VINE);
                     if (var1 != 0) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = var0.is(Blocks.POINTED_DRIPSTONE);
                        if (var1 != 0) {
                           return var10000;
                        }

                        if (!var10000) {
                           return false;
                        }
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static com.larpclient.loader.features.q8.jo.h I(BlockState var0, BlockPos var1, Function<BlockPos, BlockState> var2) {
      int var3;
      BlockState var6;
      label177: {
         var3 = __$h.e;
         var6 = var0;
         if (var3 == 0) {
            if (!var0.is(Blocks.KELP)) {
               var6 = var0;
               if (var3 != 0) {
                  break label177;
               }

               if (!var0.is(Blocks.KELP_PLANT)) {
                  var6 = var0;
                  break label177;
               }
            }

            var6 = (BlockState)var2.apply(var1.above());
         }

         int var7 = (G(var6) ? 1 : 0);
         if (var3 == 0) {
            if (var7 != 0) {
               return null;
            }

            var7 = L(var1, Direction.DOWN, var2, Blocks.KELP, Blocks.KELP_PLANT);
         }

         int var4;
         label155: {
            var4 = var7;
            int var8 = var4;
            if (var3 == 0) {
               if (var4 >= 14) {
                  return com.larpclient.loader.features.q8.jo.h.d;
               }

               var6 = var0;
               if (var3 != 0) {
                  break label155;
               }

               var8 = (var0.is(Blocks.KELP) ? 1 : 0);
            }

            if (var8 == 0) {
               return null;
            }

            var6 = var0;
         }

         int var10 = (Integer)var6.getValue(BlockStateProperties.AGE_25);
         if (var3 == 0) {
            if (var10 != 25) {
               return null;
            }

            var10 = var4;
         }

         if (var10 >= 8) {
            return com.larpclient.loader.features.q8.jo.h.d;
         }

         return null;
      }

      Block var10001 = Blocks.BAMBOO;
      if (var3 == 0) {
         if (var6.is(Blocks.BAMBOO)) {
            int var14 = (((BlockState)var2.apply(var1.below())).is(Blocks.BAMBOO) ? 1 : 0);
            if (var3 == 0) {
               if (var14 != 0) {
                  return null;
               }

               var14 = L(var1, Direction.UP, var2, Blocks.BAMBOO);
            }

            return var14 >= 12 ? com.larpclient.loader.features.q8.jo.h.P : null;
         }

         var6 = var0;
         var10001 = Blocks.SWEET_BERRY_BUSH;
      }

      if (var3 == 0) {
         if (var6.is(var10001)) {
            return var0.getValue(BlockStateProperties.AGE_3) == 3 ? com.larpclient.loader.features.q8.jo.h.L : null;
         }

         var6 = var0;
         var10001 = Blocks.VINE;
      }

      label159: {
         if (var3 == 0) {
            if (var6.is(var10001)) {
               int var13 = (((BlockState)var2.apply(var1.above())).is(Blocks.VINE) ? 1 : 0);
               if (var3 == 0) {
                  if (var13 != 0) {
                     return null;
                  }

                  var13 = L(var1, Direction.DOWN, var2, Blocks.VINE);
               }

               return var13 >= 7 ? com.larpclient.loader.features.q8.jo.h.x : null;
            }

            var6 = var0;
            if (var3 != 0) {
               break label159;
            }

            var10001 = Blocks.POINTED_DRIPSTONE;
         }

         if (!var6.is(var10001)) {
            return null;
         }

         var6 = var0;
      }

      if (var3 == 0) {
         if (var6.getValue(BlockStateProperties.VERTICAL_DIRECTION) != Direction.DOWN) {
            return null;
         }

         var6 = (BlockState)var2.apply(var1.above());
      }

      BlockState var5 = var6;
      int var12 = (var5.is(Blocks.POINTED_DRIPSTONE) ? 1 : 0);
      if (var3 == 0) {
         if (var12 != 0 && var5.getValue(BlockStateProperties.VERTICAL_DIRECTION) == Direction.DOWN) {
            return null;
         }

         var12 = L(var1, Direction.DOWN, var1x -> {
            int var10000x = __$h.e;
            BlockState var3x = (BlockState)var2.apply(var1x);
            int var2x = var10000x;
            BlockState var4x = var3x;
            if (var2x == 0) {
               if (!var3x.is(Blocks.POINTED_DRIPSTONE)) {
                  return var3x;
               }

               var4x = var3x;
            }

            if (var2x != 0) {
               return var4x;
            } else {
               return var4x.getValue(BlockStateProperties.VERTICAL_DIRECTION) != Direction.DOWN ? Blocks.AIR.defaultBlockState() : var3x;
            }
         }, Blocks.POINTED_DRIPSTONE);
      }

      return var12 >= 5 ? com.larpclient.loader.features.q8.jo.h.R : null;
   }

   private static boolean G(BlockState var0) {
      int var1 = __$h.e;
      boolean var10000 = var0.is(Blocks.KELP);
      if (var1 == 0) {
         if (!var10000) {
            var10000 = var0.is(Blocks.KELP_PLANT);
            if (var1 != 0) {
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

   public static int L(BlockPos var0, Direction var1, Function<BlockPos, BlockState> var2, Block... var3) {
      int var5 = 1;
      int var10000 = __$h.e;
      MutableBlockPos var6 = var0.mutable();
      int var4 = var10000;

      while (var5 < 40) {
         var6.move(var1);
         BlockState var13 = (BlockState)var2.apply(var6);

         boolean var8;
         label40:
         while (true) {
            BlockState var7 = var13;
            if (var4 != 0) {
               return 0;
            }

            var8 = false;
            Block[] var9 = var3;
            int var10 = var9.length;
            int var11 = 0;

            while (true) {
               if (var11 >= var10) {
                  break label40;
               }

               Block var12 = var9[var11];
               if (var4 == 0) {
                  var13 = var7;
                  if (var4 != 0) {
                     break;
                  }

                  if (var7.is(var12)) {
                     var8 = true;
                     if (var4 == 0) {
                        break label40;
                     }
                  }

                  var11++;
               }

               if (var4 != 0) {
                  break label40;
               }
            }
         }

         if (var8) {
            var5++;
            if (var4 == 0) {
               continue;
            }
         }
         break;
      }

      return var5;
   }

   public static boolean m(BlockState var0, int var1, BlockPos var2, Function<BlockPos, BlockState> var3) {
      int var9 = 0;
      int var4 = __$h.e;
      int var10000 = var1;
      if (var4 == 0) {
         label107:
         if (var1 == 5) {
            var9 = (var0.isAir() ? 1 : 0);
            label113:
            if (var4 == 0) {
               if (var9 == 0) {
                  var9 = (var0.is(Blocks.AMETHYST_CLUSTER) ? 1 : 0);
                  if (var4 != 0) {
                     break label113;
                  }

                  if (var9 == 0) {
                     break label107;
                  }
               }

               var9 = -1;
            }

            int var5 = var9;

            label100:
            while (true) {
               var10000 = var5;

               label94:
               while (var10000 <= 1) {
                  if (var4 != 0) {
                     return true;
                  }

                  int var6 = -1;

                  while (var6 <= 1) {
                     var10000 = -1;
                     if (var4 != 0) {
                        continue label94;
                     }

                     int var7 = -1;

                     label87: {
                        while (var7 <= 1) {
                           if (var4 != 0) {
                              break label87;
                           }

                           label127: {
                              label128: {
                                 var10000 = var5;
                                 if (var4 == 0) {
                                    if (var5 != 0) {
                                       break label128;
                                    }

                                    var10000 = var6;
                                 }

                                 if (var4 == 0) {
                                    if (var10000 != 0) {
                                       break label128;
                                    }

                                    var10000 = var7;
                                 }

                                 if (var10000 == 0) {
                                    break label127;
                                 }
                              }

                              BlockState var8 = (BlockState)var3.apply(var2.offset(var5, var6, var7));
                              boolean var13 = var8.is(Blocks.AMETHYST_BLOCK);
                              if (var4 != 0) {
                                 return var13;
                              }

                              if (var13) {
                                 return true;
                              }

                              var13 = var8.is(Blocks.BUDDING_AMETHYST);
                              if (var4 != 0) {
                                 return var13;
                              }

                              if (var13) {
                                 return true;
                              }
                           }

                           var7++;
                           if (var4 != 0) {
                              break;
                           }
                        }

                        var6++;
                     }

                     if (var4 != 0) {
                        break;
                     }
                  }

                  var5++;
                  if (var4 == 0) {
                     continue label100;
                  }

                  return false;
               }

               return false;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private jo() {
   }

   public enum h { L, P, R, d, x }
}
