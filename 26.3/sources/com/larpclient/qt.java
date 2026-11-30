package com.larpclient;

import com.larpclient.mixin.CombatLocalPlayerAccessor;
import com.larpclient.mixin.LungeGameModeAccessor;
import com.larpclient.module.Module;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.ToIntFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class qt {
   private static sy s;
   private static BlockPos I;
   private static Object g;
   private static Object S;
   private static int L;
   private static int v;
   private static int M;
   private static ItemStack c;
   private static boolean w;
   private static BlockPos k;
   private static BlockPos y;
   private static  ArrayDeque<qt.w> j;
   private static int U;
   private static  BlockPos P;
   private static int u;
   private static int E;
   private static int n;
   static final int Z = 10;
   static final int N = 200;
   static final double W = 0.03;
   static final double m = 0.3;
   public static final int G = 3;
   static final int J = 64;
   private static Map<BlockPos, Integer> R;
   private static  String[] a;
   private static  String[] b;

   private static void t(BlockPos var0, String var1) {
      boolean var10000 = sy.p;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      if (var3.player != null) {
         ArrayDeque var4 = j;
         if (!var2) {
            if (j.size() >= 80) {
               j.removeFirst();
            }

            var4 = j;
         }

         var4.addLast(new qt.w(var3.player.tickCount, var0, var1));
      }
   }

   private static String M() {
      Minecraft var1;
      LungeGameModeAccessor var2;
      CombatLocalPlayerAccessor var3;
      String var4;
      Locale var10000;
      String var10001;
      Object[] var10002;
      label28: {
         var1 = Minecraft.getInstance();
         var2 = (LungeGameModeAccessor)var1.gameMode;
         var3 = (CombatLocalPlayerAccessor)var1.player;
         boolean var0 = sy.p;
         var10000 = Locale.ROOT;
         var10001 = "%s %s p%.2f d%d slot%d/sent%d %s%s look %.1f/%.1f sent %.1f/%.1f";
         var10002 = new Object[]{
            var2.larpIsDestroying() ? "digging" : "idle", null, null, null, null, null, null, null, null, null, null, null
         };
         LungeGameModeAccessor var10005 = var2;
         if (!var0) {
            if (var2.larpDestroyBlockPos() == null) {
               var4 = "-";
               break label28;
            }

            var10005 = var2;
         }

         var4 = var10005.larpDestroyBlockPos().toShortString();
      }

      var10002[1] = var4;
      var10002[2] = var2.larpDestroyProgress();
      var10002[3] = var2.larpDestroyDelay();
      var10002[4] = var1.player.getInventory().getSelectedSlot();
      var10002[5] = var2.larpCarriedIndex();
      var10002[6] = var1.player.onGround() ? "ground" : "air";
      var10002[7] = var1.player.isShiftKeyDown() ? " sneak" : "";
      var10002[8] = var1.player.getYRot();
      var10002[9] = var1.player.getXRot();
      var10002[10] = var3.larpYRotLast();
      var10002[11] = var3.larpXRotLast();
      return String.format(var10000, var10001, var10002);
   }

   public static void y() {
      boolean var10000 = sy.p;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var3 = var1;
      if (!var0) {
         if (var1.gameMode == null) {
            return;
         }

         var3 = var1;
      }

      if (!var0) {
         if (var3.player == null) {
            return;
         }

         var3 = var1;
      }

      LungeGameModeAccessor var2 = (LungeGameModeAccessor)var3.gameMode;
      LungeGameModeAccessor var4 = var2;
      if (!var0) {
         if (!var2.larpIsDestroying()) {
            return;
         }

         var4 = var2;
      }

      if (!var0) {
         if (var4.larpDestroyBlockPos() == null) {
            return;
         }

         var4 = var2;
      }

      t(var4.larpDestroyBlockPos(), "vanilla abort (attack released) " + M());
   }

   public static void y(String var0, BlockPos var1) {
      int var10000 = (sy.p ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (boolean)(var10000 != 0);
      if (var3.player != null) {
         var10000 = U;
         if (!var2) {
            if (U >= 12) {
               return;
            }

            U++;
            var10000 = var3.player.tickCount;
         }

         int var4 = var10000;
         StringBuilder var5 = new StringBuilder();
         Iterator var6 = j.iterator();

         while (true) {
            if (var6.hasNext()) {
               qt.w var7 = (qt.w)var6.next();
               if (var2) {
                  break;
               }

               if (var4 - var7.tick() > 120) {
                  continue;
               }

               StringBuilder var9 = var5;
               String var10001 = System.lineSeparator();
               if (!var2) {
                  var9 = var5.append(var10001).append("  ").append(var7.tick() - var4).append(' ');
                  var10001 = var7.pos().equals(var1) ? "*" : " ";
               }

               var9.append(var10001).append(var7.pos().toShortString()).append(' ').append(var7.text());
               if (!var2) {
                  continue;
               }
            }

            gw.C(var0, "Dig trace before {} came back ({} of 12):{}", var1.toShortString(), U, var5);
            break;
         }
      }
   }

   public static boolean D(BlockPos var0) {
      boolean var1;
      Minecraft var2;
      Minecraft var6;
      label88: {
         boolean var10000 = sy.p;
         var2 = Minecraft.getInstance();
         var1 = var10000;
         var6 = var2;
         if (!var1) {
            if (var2.level == null) {
               return false;
            }

            var6 = var2;
         }

         if (!var1) {
            if (var6.player == null) {
               return false;
            }

            var6 = var2;
         }

         boolean var5 = var6.level.hasChunkAt(var0);
         if (var1) {
            return var5;
         }

         if (var5) {
            boolean var10 = var2.level.isOutsideBuildHeight(var0);
            if (var1) {
               return var10;
            }

            if (!var10) {
               var6 = var2;
               if (var1) {
                  break label88;
               }

               if (var2.level.getWorldBorder().isWithinBounds(var0)) {
                  var6 = var2;
                  break label88;
               }
            }
         }

         return false;
      }

      BlockState var3 = var6.level.getBlockState(var0);
      BlockState var7 = var3;
      if (!var1) {
         if (var3.isAir()) {
            return false;
         }

         var7 = var3;
      }

      if (!var1) {
         if (!var7.getFluidState().isEmpty()) {
            return false;
         }

         var7 = var3;
      }

      float var9;
      int var8 = (var9 = var7.getDestroySpeed(var2.level, var0) - 0.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      return (boolean)(var1 ? (var8 != 0) : var8 >= 0);
   }

   public static BlockHitResult J(BlockPos var0, double var1) {
      return o(null, var0, var1);
   }

   public static BlockHitResult o(sy var0, BlockPos var1, double var2) {
      return r(var0, var1, var2, 0);
   }

   static BlockHitResult r(sy var0, BlockPos var1, double var2, int var4) {
      boolean var28 = false;
      java.util.ArrayList var29 = null;
      java.util.ArrayList var25 = null;
      int var10000 = (sy.p ? 1 : 0);
      Minecraft var6 = Minecraft.getInstance();
      boolean var5 = (boolean)(var10000 != 0);
      var10000 = (q7.z(var0) ? 1 : 0);
      if (!var5) {
         if (var10000 == 0) {
            return null;
         }

         var10000 = var4;
      }

      label151:
      if (!var5) {
         label149:
         if (var10000 == 0) {
            sy var24 = var0;
            if (!var5) {
               if (var0 == null) {
                  break label149;
               }

               var24 = var0;
            }

            var10000 = (var24.aimsAtOpenFaces(var1) ? 1 : 0);
            if (var5) {
               break label151;
            }

            if (var10000 != 0) {
               return w(var0, var1, var2);
            }
         }

         var10000 = var4;
      }

      if (var10000 > 0) {
         ArrayList var16 = new ArrayList();
         Iterator var17 = t(var1).iterator();

         while (true) {
            if (var17.hasNext()) {
               Vec3 var9 = (Vec3)var17.next();
               BlockHitResult var18 = y(var1, var9, var2);
               if (var5) {
                  break;
               }

               label77:
               if (var18 != null) {
                  label160: {
                     label161: {
                        label162: {
                           sy var27 = var0;
                           if (!var5) {
                              if (var0 == null) {
                                 break label162;
                              }

                              var27 = var0;
                           }

                           var28 = var27.aimFaceAllowed(var1, var18.getDirection());
                           if (var5) {
                              break label161;
                           }

                           if (!var28) {
                              break label77;
                           }
                        }

                        var29 = var16;
                        if (var5) {
                           break label160;
                        }

                        var28 = var16.stream().noneMatch(var1x -> {
                           boolean var2x = sy.p;
                           double var3;
                           int var10000x = (var3 = var1x.getLocation().distanceToSqr(var18.getLocation()) - 0.01) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
                           if (!var2x) {
                              var10000x = var10000x < 0 ? 1 : 0;
                           }

                           return (boolean)(var10000x != 0);
                        });
                     }

                     if (!var28) {
                        break label77;
                     }

                     var29 = var16;
                  }

                  var29.add(var18);
               }

               if (!var5) {
                  continue;
               }
            }

            if (var5) {
               return (BlockHitResult)var16;
            }

            if (var16.isEmpty()) {
               return null;
            }
            break;
         }

         return (BlockHitResult)var16.get(var4 % var16.size());
      } else {
         Vec3 var7 = var6.player.getEyePosition();
         double var8 = Math.min(var2, var6.player.blockInteractionRange());
         VoxelShape var10 = var6.level.getBlockState(var1).getShape(var6.level, var1);
         ArrayList var11 = new ArrayList();
         if (!var5 && !var10.isEmpty()) {
            var11.add(var10.bounds().getCenter().add(var1.getX(), var1.getY(), var1.getZ()));
         }

         Direction[] var12 = Direction.values();
         int var13 = var12.length;
         int var14 = 0;

         while (true) {
            if (var14 < var13) {
               Direction var15 = var12[var14];
               var25 = var11;
               if (var5) {
                  break;
               }

               var11.addAll(rj.D(var1, var15));
               var14++;
               if (!var5) {
                  continue;
               }
            }

            var25 = var11;
            break;
         }

         for (Vec3 var20 : var25) {
            Vec3 var21 = var20.subtract(var7);
            if (!(var21.lengthSqr() > var8 * var8)) {
               label164: {
                  BlockHitResult var22 = var6.level
                     .clip(new ClipContext(var7, var7.add(var21.normalize().scale(var8)), Block.OUTLINE, Fluid.NONE, var6.player));
                  BlockHitResult var26 = var22;
                  if (!var5) {
                     if (var22.getType() != Type.BLOCK) {
                        break label164;
                     }

                     var26 = var22;
                  }

                  if (var5) {
                     return var26;
                  }

                  if (var26.getBlockPos().equals(var1)) {
                     return var22;
                  }
               }

               if (var5) {
                  break;
               }
            }
         }

         return null;
      }
   }

   public static BlockHitResult T(BlockPos var0, double var1) {
      return w(null, var0, var1);
   }

   public static BlockHitResult w(sy var0, BlockPos var1, double var2) {
      List var25 = null;
      int var10000 = (sy.p ? 1 : 0);
      Minecraft var5 = Minecraft.getInstance();
      boolean var4 = (boolean)(var10000 != 0);
      double var6 = Math.min(var2, var5.player.blockInteractionRange());
      Vec3 var24 = var5.player.getEyePosition();
      if (!var4) {
         if (var24.distanceToSqr(Vec3.atCenterOf(var1)) > var6 * var6) {
            return null;
         }

         var24 = var5.player.getEyePosition();
      }

      List var8;
      label118: {
         label119: {
            label110: {
               var8 = M(var24, var1, var6);
               if (var0 != null) {
                  EnumMap var9 = new EnumMap(Direction.class);
                  var25 = var8;
                  if (var4) {
                     break label110;
                  }

                  var8.removeIf(var3 -> {
                     boolean var4x = sy.p;
                     boolean var10000x = var9.computeIfAbsent(var3.hit().getDirection(), var2xx -> var0.aimFaceAllowed(var1, var2xx));
                     if (!var4x) {
                        var10000x = !var10000x;
                     }

                     return var10000x;
                  });
                  if (var0.aimsAtFaceCentre(var1)) {
                     for (qt.f var11 : var8) {
                        if (var4) {
                           return var11.hit();
                        }

                        var10000 = var11.index();
                        if (var4) {
                           break label119;
                        }

                        if (var10000 % 9 == 0) {
                           return var11.hit();
                        }

                        if (var4) {
                           break;
                        }
                     }
                  }
               }

               var25 = var8;
            }

            if (var4) {
               break label118;
            }

            var10000 = var25.isEmpty();
         }

         if (var10000 != 0) {
            return null;
         }

         var25 = R.get(var1);
      }

      Integer var19 = (Integer)var25;
      if (var19 != null) {
         for (qt.f var22 : var8) {
            if (var4) {
               return var22.hit();
            }

            if (var22.index() == var19) {
               return var22.hit();
            }

            if (var4) {
               break;
            }
         }
      }

      Vec3 var21 = var5.player.getEyePosition();
      Vec3 var23 = var5.player.getViewVector(1.0F);
      qt.f var12 = null;
      double var13 = -2.0;
      Iterator var15 = var8.iterator();

      while (true) {
         if (var15.hasNext()) {
            qt.f var16 = (qt.f)var15.next();
            double var17 = var16.hit().getLocation().subtract(var21).normalize().dot(var23);
            if (var4) {
               break;
            }

            label63: {
               if (!var4) {
                  if (!(var17 > var13)) {
                     break label63;
                  }

                  var13 = var17;
               }

               var12 = var16;
            }

            if (!var4) {
               continue;
            }
         }

         if (!var4) {
            if (R.size() >= 64) {
               R.clear();
            }

            R.put(var1.immutable(), var12.index());
         }
         break;
      }

      return var12.hit();
   }

   public static boolean J(Vec3 var0, BlockPos var1, double var2) {
      boolean var4 = sy.p;
      boolean var10000 = M(var0, var1, var2).isEmpty();
      if (!var4) {
         var10000 = !var10000;
      }

      return var10000;
   }

   private static List<qt.f> M(Vec3 var0, BlockPos var1, double var2) {
      Minecraft var5 = Minecraft.getInstance();
      ArrayList var6 = new ArrayList();
      Vec3 var7 = Vec3.atCenterOf(var1);
      int var10000 = (sy.p ? 1 : 0);
      Direction[] var8 = Direction.values();
      boolean var4 = (boolean)(var10000 != 0);

      for (Direction var11 : var8) {
         Vec3 var12 = Vec3.atLowerCornerOf(var11.getUnitVec3i());
         Vec3 var13 = var7.add(var12.scale(0.499));
         label91:
         if (!(var0.subtract(var13).dot(var12) <= 0.0)) {
            ArrayList var14 = new ArrayList(9);
            int var15 = 0;
            double[] var16 = new double[]{0.0, -0.3, 0.3};
            double[] var30 = var16;

            label88:
            while (true) {
               int var17 = var30.length;
               int var18 = 0;

               while (true) {
                  var10000 = var18;

                  label83:
                  while (true) {
                     if (var10000 >= var17) {
                        break label88;
                     }

                     double var19 = var16[var18];
                     var30 = new double[]{0.0, 0.0, 0.0};
                     if (var4) {
                        continue label88;
                     }

                     var30[1] = -0.3;
                     var30[2] = 0.3;
                     double[] var21 = var30;
                     int var22 = var21.length;
                     int var23 = 0;

                     while (true) {
                        if (var23 >= var22) {
                           break label83;
                        }

                        double var24 = var21[var23];
                        var10000 = var11.ordinal() * 9;
                        if (var4) {
                           break;
                        }

                        int var26 = var10000 + var15++;

                        Vec3 var27 = switch (var11.getAxis()) {
                           case X -> var13.add(0.0, var19, var24);
                           case Y -> var13.add(var19, 0.0, var24);
                           case Z -> var13.add(var19, var24, 0.0);
                           default -> throw new MatchException(null, null);
                        };
                        Vec3 var28 = var27.subtract(var0);
                        label78:
                        if (!var4) {
                           if (!(var28.lengthSqr() > var2 * var2) && !(var28.lengthSqr() < 1.0E-8)) {
                              BlockHitResult var29 = var5.level
                                 .clip(new ClipContext(var0, var0.add(var28.normalize().scale(var2)), Block.OUTLINE, Fluid.NONE, var5.player));
                              if (var4) {
                                 break label78;
                              }

                              label73:
                              if (var29.getType() == Type.BLOCK) {
                                 BlockHitResult var33 = var29;
                                 if (!var4) {
                                    if (!var29.getBlockPos().equals(var1)) {
                                       break label73;
                                    }

                                    var33 = var29;
                                 }

                                 if (var33.getDirection() == var11) {
                                    var14.add(new qt.f(var29, var26));
                                 }
                              }
                           }

                           var23++;
                        }

                        if (var4) {
                           break label83;
                        }
                     }
                  }

                  var18++;
                  if (var4) {
                     break label88;
                  }
               }
            }

            ArrayList var34 = var14;
            if (!var4) {
               if (var14.size() < 3) {
                  break label91;
               }

               var34 = var6;
            }

            var34.addAll(var14);
         }

         if (var4) {
            break;
         }
      }

      return var6;
   }

   private static List<Vec3> t(BlockPos var0) {
      java.util.ArrayList var9 = null;
      boolean var10000 = sy.p;
      Minecraft var2 = Minecraft.getInstance();
      VoxelShape var3 = var2.level.getBlockState(var0).getShape(var2.level, var0);
      boolean var1 = var10000;
      ArrayList var4 = new ArrayList();
      if (!var1 && !var3.isEmpty()) {
         var4.add(var3.bounds().getCenter().add(var0.getX(), var0.getY(), var0.getZ()));
      }

      Direction[] var5 = Direction.values();
      int var6 = var5.length;
      int var7 = 0;

      while (true) {
         if (var7 < var6) {
            Direction var8 = var5[var7];
            var9 = var4;
            if (var1) {
               break;
            }

            var4.addAll(rj.D(var0, var8));
            var7++;
            if (!var1) {
               continue;
            }
         }

         var9 = var4;
         break;
      }

      return var9;
   }

   private static BlockHitResult y(BlockPos var0, Vec3 var1, double var2) {
      boolean var10000 = sy.p;
      Minecraft var5 = Minecraft.getInstance();
      boolean var4 = var10000;
      Vec3 var6 = var5.player.getEyePosition();
      Vec3 var7 = var1.subtract(var6);
      double var8 = Math.min(var2, var5.player.blockInteractionRange());
      double var11 = var7.lengthSqr();
      if (!var4) {
         if (var11 > var8 * var8) {
            return null;
         }

         var11 = var7.lengthSqr();
      }

      if (!(var11 < 1.0E-8)) {
         BlockHitResult var10 = var5.level.clip(new ClipContext(var6, var6.add(var7.normalize().scale(var8)), Block.OUTLINE, Fluid.NONE, var5.player));
         BlockHitResult var12 = var10;
         if (!var4) {
            if (var10.getType() != Type.BLOCK) {
               return null;
            }

            var12 = var10;
         }

         if (var4) {
            return var12;
         } else {
            return var12.getBlockPos().equals(var0) ? var10 : null;
         }
      } else {
         return null;
      }
   }

   public static boolean X(BlockPos var0, Direction var1, double var2) {
      net.minecraft.world.phys.AABB var20 = null;
      boolean var10000 = sy.p;
      Minecraft var5 = Minecraft.getInstance();
      boolean var4 = var10000;
      LocalPlayer var6 = var5.player;
      if (var6 != null && var5.level != null) {
         CombatLocalPlayerAccessor var7 = (CombatLocalPlayerAccessor)var6;
         float var8 = var7.larpYRotLast();
         float var9 = var7.larpXRotLast();
         var10000 = Float.isFinite(var8);
         if (!var4) {
            label62:
            if (var10000) {
               float var17 = var9;
               if (!var4) {
                  if (!Float.isFinite(var9)) {
                     break label62;
                  }

                  var17 = var9;
               }

               Vec3 var10 = Vec3.directionFromRotation(var17, var8);
               double var11 = Math.min(var2, var6.blockInteractionRange());
               AABB var13 = new AABB(var0);
               Vec3 var14 = new Vec3(var7.larpXLast(), var7.larpYLast() + var6.getEyeHeight(), var7.larpZLast());
               var10000 = y(var13, var14, var10, var11);
               if (!var4) {
                  if (var10000) {
                     var10000 = y(var13, var6.getEyePosition(), var10, var11);
                     if (var4) {
                        return var10000;
                     }

                     if (var10000) {
                        VoxelShape var15 = var5.level.getBlockState(var0).getShape(var5.level, var0);
                        if (var1 != null) {
                           label40: {
                              VoxelShape var19 = var15;
                              if (!var4) {
                                 if (var15.isEmpty()) {
                                    var20 = var13;
                                    break label40;
                                 }

                                 var19 = var15;
                              }

                              var20 = var19.bounds().move(var0);
                           }

                           var10000 = O(var20, var1, var14);
                           if (var4) {
                              return var10000;
                           }

                           if (!var10000) {
                              return false;
                           }
                        }

                        return true;
                     }
                  }

                  var10000 = false;
               }

               return var10000;
            }

            var10000 = false;
         }

         return var10000;
      } else {
         return false;
      }
   }

   public static boolean y(AABB var0, Vec3 var1, Vec3 var2, double var3) {
      boolean var5 = sy.p;
      boolean var10000 = var0.inflate(0.03).contains(var1);
      if (!var5) {
         if (!var10000) {
            var10000 = var0.clip(var1, var1.add(var2.scale(var3))).isPresent();
            if (var5) {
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

   public static boolean O(AABB var0, Direction var1, Vec3 var2) {
      boolean var3 = sy.p;
      int var10000 = (var0.inflate(0.03).contains(var2) ? 1 : 0);
      if (!var3) {
         if (!(var10000 != 0)) {
            Axis var4 = var1.getAxis();
            double var5 = var4.choose(var2.x, var2.y, var2.z);
            if (var1.getAxisDirection() == AxisDirection.POSITIVE) {
               double var8;
               var10000 = (var8 = var5 + 0.03 - var0.max(var4)) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
               if (!var3) {
                  var10000 = var10000 >= 0 ? 1 : 0;
               }
            } else {
               double var9;
               var10000 = (var9 = var5 - 0.03 - var0.min(var4)) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
               if (!var3) {
                  var10000 = var10000 <= 0 ? 1 : 0;
               }
            }

            return (boolean)(var10000 != 0);
         }

         var10000 = 1;
      }

      return (boolean)(var10000 != 0);
   }

   public static boolean f(BlockPos var0, Vec3 var1, double var2) {
      Minecraft var5 = Minecraft.getInstance();
      Vec3 var6 = var5.player.getEyePosition();
      int var10000 = (sy.p ? 1 : 0);
      Vec3 var7 = var1.subtract(var6);
      boolean var4 = (boolean)(var10000 != 0);
      double var8 = Math.min(var2, var5.player.blockInteractionRange());
      double var14;
      var10000 = (var14 = var7.lengthSqr() - var8 * var8) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
      if (!var4) {
         if (var10000 <= 0) {
            double var15;
            var10000 = (var15 = var7.lengthSqr() - 1.0E-8) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
            if (var4) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 >= 0) {
               BlockHitResult var10 = var5.level.clip(new ClipContext(var6, var6.add(var7.normalize().scale(var8)), Block.OUTLINE, Fluid.NONE, var5.player));
               BlockHitResult var12 = var10;
               if (!var4) {
                  if (var10.getType() != Type.BLOCK) {
                     return false;
                  }

                  var12 = var10;
               }

               boolean var13 = var12.getBlockPos().equals(var0);
               if (var4) {
                  return var13;
               }

               if (var13) {
                  return true;
               }

               return false;
            }
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   public static BlockHitResult I(BlockPos var0, double var1) {
      Minecraft var4 = Minecraft.getInstance();
      Vec3 var5 = var4.player.getEyePosition();
      boolean var10000 = sy.p;
      BlockHitResult var6 = var4.level
         .clip(
            new ClipContext(
               var5, var5.add(var4.player.getLookAngle().scale(Math.min(var1, var4.player.blockInteractionRange()))), Block.OUTLINE, Fluid.NONE, var4.player
            )
         );
      boolean var3 = var10000;
      BlockHitResult var7 = var6;
      if (!var3) {
         if (var6.getType() != Type.BLOCK) {
            return null;
         }

         var7 = var6;
      }

      if (var3) {
         return var7;
      } else {
         return var7.getBlockPos().equals(var0) ? var6 : null;
      }
   }

   public static boolean Z(sy var0, BlockPos var1, double var2, boolean var4, float var5, boolean var6, BooleanSupplier var7) {
      return D(var0, var1, var2, var4, var5, var6 ? qt::e : null, var7);
   }

   public static boolean D(sy var0, BlockPos var1, double var2, boolean var4, float var5, ToIntFunction<BlockState> var6, BooleanSupplier var7) {
      int var20 = 0;
      net.minecraft.core.BlockPos var19x = null;
      net.minecraft.core.Direction var27 = null;
      com.larpclient.mixin.LungeGameModeAccessor var29 = null;
      boolean var8 = sy.p;
      boolean var9 = var6 != null;
      sy var10000 = var0;
      if (!var8) {
         if (var0.h()) {
            boolean var18 = D(var1);
            if (var8) {
               return var18;
            }

            if (var18) {
               Minecraft var10;
               BlockPos var11;
               BlockState var15;
               BooleanSupplier var16;
               label67: {
                  label66: {
                     var10 = Minecraft.getInstance();
                     var11 = var1.immutable();
                     ClientLevel var12 = var10.level;
                     LocalPlayer var13 = var10.player;
                     int var14 = var10.player.tickCount;
                     var15 = var10.level.getBlockState(var11);
                     var16 = () -> {
                        boolean var10x;
                        boolean var11x;
                        label70: {
                           var10x = sy.p;
                           var11x = var0.h();
                           if (!var10x) {
                              if (!var11x) {
                                 return false;
                              }

                              var11x = (int)var7;
                              if (var10x) {
                                 break label70;
                              }

                              var11x = var7.getAsBoolean();
                           }

                           if (!var11x) {
                              return false;
                           }

                           var11x = (int)var12;
                        }

                        int var15x;
                        label54: {
                           Minecraft var10005 = var10;
                           if (!var10x) {
                              if (var10.player == null) {
                                 var15x = -10;
                                 break label54;
                              }

                              var10005 = var10;
                           }

                           var15x = var10005.player.tickCount;
                        }

                        var11x = rj.Z(var11x, var10.level, var13, var10.player, var14, var15x);
                        if (!var10x) {
                           if (!var11x) {
                              return false;
                           }

                           var11x = D(var11);
                        }

                        label72: {
                           if (!var10x) {
                              if (!var11x) {
                                 return false;
                              }

                              var13x = var10;
                              if (var10x) {
                                 break label72;
                              }

                              var11x = var10.level.getBlockState(var11).equals(var15);
                           }

                           if (!var11x) {
                              return false;
                           }

                           var13x = var10;
                        }

                        double var16x;
                        var11x = ((var16x = var13x.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var11)) - var2 * var2) == 0.0
                           ? (0 != 0)
                           : (var16x < 0.0 ? -1 : 1) != 0);
                        return (boolean)(var10x ? var11x : (var11x ? 1 : 0) <= 0);
                     };
                     BlockPos var19 = var11;
                     if (!var8) {
                        if (!var11.equals(k)) {
                           k = var11;
                           u = 0;
                           E = 0;
                           if (!var8) {
                              break label66;
                           }
                        }

                        var19 = var11;
                     }

                     if (I(var19, var2) != null) {
                        var20 = u + 1;
                        if (var8) {
                           break label67;
                        }

                        u = var20;
                        if (var20 > u(var15, var11)) {
                           u = 0;
                           E++;
                           gw.a(var0.getName(), "{} has not broken; aiming at another point of it ({})", var11.toShortString(), E);
                        }
                     }
                  }

                  var20 = (var4 ? 1 : 0);
               }

               BlockHitResult var17 = var20 != 0 ? r(var0, var11, var2, E) : null;
               byte var21 = (byte)(var4 ? 1 : 0);
               if (!var8) {
                  if ((var4 ? 1 : 0) != 0 && var17 == null) {
                     P(var0);
                     return false;
                  }

                  var21 = (byte)(var4 ? 1 : 0);
               }

               if (!var8) {
                  label52: {
                     if (var21 != 0) {
                        var10000 = var0;
                        if (var8) {
                           break label52;
                        }

                        if (q7.i(var0)) {
                           var0.aimAt(var17.getLocation(), var5);
                        }
                     }

                     var10000 = var0;
                  }

                  q7.j(
                     var10000,
                     () -> {
                        boolean var10x = sy.p;
                        int var10000x = (var16.getAsBoolean() ? 1 : 0);
                        if (!var10x) {
                           if (!(var10000x != 0)) {
                              return;
                           }

                           var10000x = (var4 ? 1 : 0);
                        }

                        BlockHitResult var11x = var10000x ? I(var11, var2) : null;
                        if (!var4 || var11x != null) {
                           label211: {
                              sy var17x = s;
                              if (!var10x) {
                                 if (s == null) {
                                    break label211;
                                 }

                                 var17x = s;
                              }

                              if (!var10x) {
                                 if (var17x == var0) {
                                    break label211;
                                 }

                                 var17x = s;
                              }

                              P(var17x);
                           }

                           label212: {
                              label193: {
                                 var10000x = (var4 ? 1 : 0);
                                 if (!var10x) {
                                    if (!var4) {
                                       break label193;
                                    }

                                    var19x = var11;
                                    if (var10x) {
                                       break label212;
                                    }

                                    var10000x = (X(var11, var11x.getDirection(), var2) ? 1 : 0);
                                 }

                                 if (!(var10000x != 0)) {
                                    t(var11, "hold: sent look misses " + M());
                                    var19x = var11;
                                    break label212;
                                 }
                              }

                              y = null;
                              sy var21x = s;
                              if (!var10x) {
                                 if (s != null && var10.player.getInventory().getSelectedSlot() != v) {
                                    P(var0);
                                    return;
                                 }

                                 var21x = s;
                              }

                              label181: {
                                 if (!var10x) {
                                    if (var21x != null) {
                                       break label181;
                                    }

                                    var21x = var0;
                                 }

                                 s = var21x;
                                 g = var10.level;
                                 S = var10.player;
                                 L = var10.player.getInventory().getSelectedSlot();
                              }

                              var10000x = (var11.equals(I) ? 1 : 0);
                              if (!var10x) {
                                 if (var10000x == 0) {
                                    BlockPos var23 = I;
                                    if (!var10x) {
                                       if (I != null) {
                                          gw.a(var0.getName(), "Next block {}, {}, {}", var11.getX(), var11.getY(), var11.getZ());
                                       }

                                       var23 = var11;
                                    }

                                    I = var23;
                                    int var24 = (var9 ? 1 : 0);
                                    if (!var10x) {
                                       var24 = (var9 ? 1 : 0) != 0 ? var6.applyAsInt(var15) : -1;
                                    }

                                    label168: {
                                       label215: {
                                          byte var12x = (byte)var24;
                                          var24 = var12x;
                                          if (!var10x) {
                                             if (var12x < 0) {
                                                break label215;
                                             }

                                             var24 = var12x;
                                          }

                                          if (var10x) {
                                             break label168;
                                          }

                                          if (var24 < 9) {
                                             var24 = var12x;
                                             break label168;
                                          }
                                       }

                                       var24 = var10.player.getInventory().getSelectedSlot();
                                    }

                                    v = var24;
                                    c = var10.player.getInventory().getItem(v);
                                 }

                                 var10000x = (var9 ? 1 : 0);
                              }

                              if (!var10x) {
                                 if (var10000x != 0) {
                                    var10.player.getInventory().setSelectedSlot(v);
                                 }

                                 var10000x = var10.player.tickCount;
                              }

                              label154: {
                                 M = var10000x;
                                 BlockHitResult var26 = var11x;
                                 if (!var10x) {
                                    if (var11x == null) {
                                       var27 = Direction.UP;
                                       break label154;
                                    }

                                    var26 = var11x;
                                 }

                                 var27 = var26.getDirection();
                              }

                              Direction var16x;
                              label216: {
                                 var16x = var27;
                                 LungeGameModeAccessor var13x = (LungeGameModeAccessor)var10.gameMode;
                                 var10000x = (var13x.larpIsDestroying() ? 1 : 0);
                                 if (!var10x) {
                                    if (var10000x != 0) {
                                       break label216;
                                    }

                                    var10000x = (var11.equals(var13x.larpDestroyBlockPos()) ? 1 : 0);
                                 }

                                 label217: {
                                    if (!var10x) {
                                       if (var10000x == 0) {
                                          break label216;
                                       }

                                       var29 = var13x;
                                       if (var10x) {
                                          break label217;
                                       }

                                       var10000x = var13x.larpDestroyDelay();
                                    }

                                    if (var10000x != 0) {
                                       break label216;
                                    }

                                    var29 = var13x;
                                 }

                                 var29.larpDestroyBlockPos(P);
                              }

                              String var14x = M();
                              boolean var15x = var10.gameMode.continueDestroyBlock(var11, var16x);
                              if (var10.level.getBlockState(var11).isAir()) {
                                 var0.digFinished(var11);
                              }

                              t(
                                 var11,
                                 "dig "
                                    + var16x.getSerializedName()
                                    + (var15x ? " swing" : "")
                                    + (var10.level.getBlockState(var11).isAir() ? " BROKEN" : "")
                                    + " | "
                                    + var14x
                                    + " -> "
                                    + M()
                              );
                              if (!var10x) {
                                 if (var15x) {
                                    var10.level.addBreakingBlockEffects(var11, var16x, true);
                                    ek.T(var10.player, InteractionHand.MAIN_HAND);
                                 }

                                 var0.o("Mining " + var11.getX() + ", " + var11.getY() + ", " + var11.getZ());
                              }

                              return;
                           }

                           var10000x = (var19x.equals(y) ? 1 : 0);
                           if (!var10x) {
                              if (var10000x == 0) {
                                 y = var11;
                                 n = 0;
                              }

                              var10000x = ++n;
                           }

                           if (var10000x == 20) {
                              gw.C(var0.getName(), "Holding the break of {} for 20 ticks: the look the server has does not reach it", var11.toShortString());
                           }

                           if (s == var0) {
                              M = var10.player.tickCount;
                           }
                        }
                     },
                     () -> {
                        boolean var5x = sy.p;
                        boolean var10000x = var16.getAsBoolean();
                        if (!var5x) {
                           if (!var10000x) {
                              return false;
                           }

                           var10000x = var4;
                        }

                        return var5x ? var10000x : !var10000x || I(var11, var2) != null;
                     }
                  );
                  var21 = 1;
               }

               return (boolean)(var21 != 0);
            }
         }

         var10000 = var0;
      }

      P(var10000);
      return false;
   }

   private static int u(BlockState var0, BlockPos var1) {
      int var7;
      label14: {
         boolean var10000 = sy.p;
         Minecraft var3 = Minecraft.getInstance();
         boolean var2 = var10000;
         float var4 = var0.getDestroyProgress(var3.player, var3.level, var1);
         float var6 = var4;
         if (!var2) {
            if (var4 <= 0.0F) {
               var7 = 200;
               break label14;
            }

            var6 = 1.0F / var4;
         }

         var7 = (int)Math.ceil(var6);
      }

      int var5 = var7;
      return Math.clamp(2L * var5, 10, 200);
   }

   public static int e(BlockState var0) {
      float var10 = 0;
      Inventory var2 = Minecraft.getInstance().player.getInventory();
      int var10000 = (sy.p ? 1 : 0);
      int var3 = var2.getSelectedSlot();
      boolean var1 = (boolean)(var10000 != 0);
      float var8 = var2.getItem(var3).getDestroySpeed(var0);
      byte var10001 = (byte)(var2.getItem(var3).isCorrectToolForDrops(var0) ? 1 : 0);
      if (!var1) {
         var10001 = (byte)(var10001 != 0 ? 1000 : 0);
      }

      float var4 = var8 + var10001;
      int var5 = 0;

      while (true) {
         if (var5 < 9) {
            ItemStack var6 = var2.getItem(var5);
            float var7 = var6.getDestroySpeed(var0);
            var10000 = (var6.isCorrectToolForDrops(var0) ? 1 : 0);
            if (var1) {
               break;
            }

            label39: {
               label49: {
                  if (!var1) {
                     if (var10000 != 0) {
                        var7 += 1000.0F;
                     }

                     var10 = var7;
                     if (var1) {
                        break label49;
                     }

                     float var11;
                     var10000 = (var11 = var7 - var4) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
                  }

                  if (var10000 <= 0) {
                     break label39;
                  }

                  var10 = var7;
               }

               var4 = var10;
               var3 = var5;
            }

            var5++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   public static boolean Z() {
      int var10000 = (sy.p ? 1 : 0);
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = (boolean)(var10000 != 0);
      if (!w) {
         sy var2 = s;
         if (!var0) {
            if (s == null) {
               return false;
            }

            var2 = s;
         }

         if (var2.h()) {
            Minecraft var3 = var1;
            if (!var0) {
               if (var1.level != g) {
                  return false;
               }

               var3 = var1;
            }

            if (!var0) {
               if (var3.player != S) {
                  return false;
               }

               var3 = var1;
            }

            var10000 = var3.player.tickCount;
            if (!var0) {
               if (var3.player.tickCount - M > 1) {
                  return false;
               }

               var10000 = (D(I) ? 1 : 0);
            }

            if (!var0) {
               if (var10000 == 0) {
                  return false;
               }

               var10000 = var1.player.getInventory().getSelectedSlot();
            }

            if (var0) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 == v) {
               return true;
            }
         }
      }

      return false;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void P(Module var0) {
      int var10000 = 0;
      com.larpclient.module.Module var28 = null;
      boolean var29 = false;
      boolean var1 = sy.p;
      if (s == var0) {
         Minecraft var2 = Minecraft.getInstance();
         boolean var7 = false /* VF: Semaphore variable */;

         ItemStack var30;
         label184: {
            label183: {
               try {
                  var7 = true;
                  var10000 = 1;
                  if (var1) {
                     var7 = false;
                     break label183;
                  }

                  w = true;
                  label180:
                  if (var2.level == g) {
                     Minecraft var25 = var2;
                     if (!var1) {
                        if (var2.player != S) {
                           var7 = false;
                           break label180;
                        }

                        var25 = var2;
                     }

                     if (!var1) {
                        if (var25.gameMode == null) {
                           var7 = false;
                           break label180;
                        }

                        var25 = var2;
                     }

                     label168: {
                        label192: {
                           label193: {
                              boolean var26 = var25.options.keyAttack.isDown();
                              if (!var1) {
                                 if (!var26) {
                                    label161: {
                                       BlockPos var27 = I;
                                       if (!var1) {
                                          if (I == null) {
                                             break label161;
                                          }

                                          var27 = I;
                                       }

                                       t(var27, "release (abort) " + M());
                                    }

                                    var2.gameMode.stopDestroyBlock();
                                 }

                                 var28 = var0;
                                 if (var1) {
                                    break label193;
                                 }

                                 var26 = var0 instanceof sy;
                              }

                              if (!var26) {
                                 break label192;
                              }

                              var28 = var0;
                           }

                           sy var4 = (sy)var28;
                           var29 = var4.holdsToolBetweenBlocks();
                           if (var1) {
                              break label168;
                           }

                           if (var29) {
                              var29 = true;
                              break label168;
                           }
                        }

                        var29 = false;
                     }

                     boolean var3 = var29;
                     if (var1) {
                        var7 = false;
                        return;
                     }

                     if (!var3) {
                        var10000 = (var2.options.keyAttack.isDown() ? 1 : 0);
                        if (var1) {
                           var7 = false;
                           break label183;
                        }

                        if (var10000 == 0) {
                           var10000 = v;
                           if (var1) {
                              var7 = false;
                              break label183;
                           }

                           if (v != L) {
                              var10000 = var2.player.getInventory().getSelectedSlot();
                              if (var1) {
                                 var7 = false;
                                 break label183;
                              }

                              if (var10000 == v) {
                                 var30 = var2.player.getInventory().getItem(v);
                                 if (var1) {
                                    var7 = false;
                                    break label184;
                                 }

                                 if (var30 == c) {
                                    var2.player.getInventory().setSelectedSlot(L);
                                    var7 = false;
                                 } else {
                                    var7 = false;
                                 }
                              } else {
                                 var7 = false;
                              }
                           } else {
                              var7 = false;
                           }
                        } else {
                           var7 = false;
                        }
                     } else {
                        var7 = false;
                     }
                  } else {
                     var7 = false;
                  }
               } finally {
                  if (var7) {
                     w = false;
                     s = null;
                     I = null;
                     g = null;
                     S = null;
                     y = null;
                     k = null;
                     n = 0;
                     E = 0;
                     u = 0;
                     L = -1;
                     v = -1;
                     c = ItemStack.EMPTY;
                  }
               }

               w = false;
               s = null;
               I = null;
               g = null;
               S = null;
               y = null;
               k = null;
               n = 0;
               E = 0;
               u = 0;
               var10000 = L = -1;
            }

            v = var10000;
            var30 = ItemStack.EMPTY;
         }

         c = var30;
      }
   }

   private qt() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record f(BlockHitResult hit, int index) {
   }

   private record w(int tick, BlockPos pos, String text) {
   }
}
