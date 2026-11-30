package com.larpclient.loader.features.q8;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;

public final class _f {
   public static final int T = 4;

   public static boolean p(BlockPos var0, int var1, _f.v var2) {
      int var3 = __$h.e;
      int var10000 = var1;
      if (var3 == 0) {
         var10000 = var1 == 1 ? 1 : 0;
      }

      int var4 = var10000;
      var10000 = var1;
      if (var3 == 0) {
         var10000 = var1 == 2 ? 1 : 0;
      }

      int var5 = var10000;
      var10000 = var1;
      if (var3 == 0) {
         var10000 = var1 == 0 ? 1 : 3;
      }

      int var6 = var10000;
      int var7 = 0;

      while (true) {
         if (var7 < var6) {
            if (var3 != 0) {
               break;
            }

            BlockPos var8 = var0.offset(var4 * var7, 0, var5 * var7);
            if (var2.F(var8) != _f.p.d) {
               return false;
            }

            var10000 = var1;
            if (var3 == 0) {
               if (var1 != 2) {
                  _f.v var12 = var2;
                  BlockPos var10001 = var8;
                  if (var3 == 0) {
                     if (var2.F(var8.north()) != _f.p.F) {
                        return false;
                     }

                     var12 = var2;
                     var10001 = var8.south();
                  }

                  if (var12.F(var10001) != _f.p.F) {
                     return false;
                  }
               }

               var10000 = var1;
            }

            if (var10000 != 1) {
               _f.v var13 = var2;
               BlockPos var16 = var8.east();
               if (var3 == 0) {
                  if (var2.F(var16) != _f.p.F) {
                     return false;
                  }

                  var13 = var2;
                  var16 = var8.west();
               }

               if (var13.F(var16) != _f.p.F) {
                  return false;
               }
            }

            var7++;
            if (var3 == 0) {
               continue;
            }
         }

         if (var3 != 0) {
            return (var1 != 0);
         }

         if (var1 == 0) {
            break;
         }

         _f.v var15 = var2;
         BlockPos var17 = var0;
         int var10002 = -var4;
         byte var10003 = 0;
         if (var3 == 0) {
            if (var2.F(var0.offset(var10002, 0, -var5)) != _f.p.F) {
               return false;
            }

            var15 = var2;
            var17 = var0;
            var10002 = var4 * 3;
            var10003 = 0;
         }

         if (var15.F(var17.offset(var10002, var10003, var5 * 3)) == _f.p.F) {
            break;
         }

         return false;
      }

      return true;
   }

   public static int f(BlockPos var0, int var1, _f.v var2) {
      int var7 = 0;
      int var8 = 0;
      int var3 = __$h.e;
      int var10000 = var0.getY();
      if (var3 == 0) {
         if (var10000 <= var1 - 3 && var2.F(var0) == _f.p.d) {
            int var4 = 0;

            while (true) {
               if (var4 < 3) {
                  var7 = 1;
                  if (var3 != 0) {
                     break;
                  }

                  int var5 = 1;
                  int var6 = 0;

                  label53: {
                     while (var6 < 4) {
                        var8 = (p(var0.above(var6), var4, var2) ? 1 : 0);
                        if (var3 != 0) {
                           break label53;
                        }

                        label49: {
                           if (var3 == 0) {
                              if (var8 != 0) {
                                 break label49;
                              }

                              var8 = 0;
                           }

                           var5 = var8;
                           if (var3 == 0) {
                              break;
                           }
                        }

                        var6++;
                        if (var3 != 0) {
                           break;
                        }
                     }

                     var8 = var5;
                  }

                  if (var3 != 0) {
                     return var8;
                  }

                  if (var8 != 0) {
                     return var4;
                  }

                  var4++;
                  if (var3 == 0) {
                     continue;
                  }
               }

               var7 = -1;
               break;
            }

            return var7;
         }

         var10000 = -1;
      }

      return var10000;
   }

   public static AABB l(BlockPos var0, int var1) {
      return new AABB(var0.getX(), var0.getY(), var0.getZ(), var0.getX() + (var1 == 1 ? 3 : 1), var0.getY() + 4, var0.getZ() + (var1 == 2 ? 3 : 1));
   }

   private _f() {
   }

   public enum p {
      d(),
      F(),
      g();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   @FunctionalInterface
   public interface v {
      _f.p F(BlockPos var1);
   }
}
