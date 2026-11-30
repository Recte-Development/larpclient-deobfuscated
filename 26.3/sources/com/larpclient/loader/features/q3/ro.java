package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

final class ro {
   final BlockPos[] b = new BlockPos[2];
   private final ItemStack[][] Z = new ItemStack[2][10];
   private final int[][] r = new int[2][9];
   private final int[] i = new int[]{0, 0};
   private final int[] e = new int[]{0, 0};
   private final boolean[] Y = new boolean[]{false, false};
   private final boolean[] C = new boolean[]{false, false};
   private final int[] h = new int[]{-1, -1};
   private final int[] n = new int[]{-1, -1};
   private final Set<UUID> o = new HashSet<>();
   private final Set<UUID> f = new HashSet<>();
   private final Set<Integer> U = new HashSet<>();
   private final i6 d = new i6();
   private final List<Map<Integer, Integer>> x = List.of(new HashMap<>(), new HashMap<>());
   private DispenserMenu v;
   private int l = -1;
   private final Map<Integer, Integer> N = new HashMap<>();
   private final Map<Integer, Integer> A = new HashMap<>();
   boolean K = true;
   private boolean P = true;
   private boolean j;
   private final Set<ItemStack> E = Collections.newSetFromMap(new WeakHashMap<>());
   private ClientLevel M;
   private static  String[] a;
   private static  String[] c;

   ro() {
      for (ItemStack[] var4 : this.Z) {
         Arrays.fill(var4, ItemStack.EMPTY);
      }
   }

   void S(Minecraft var1, r var2, BlockPos var3, BlockPos var4) {
      ro var13 = null;
      boolean var5;
      boolean var9;
      label106: {
         label109: {
            var5 = iq.Mk;
            ro var10000 = this;
            if (!var5) {
               if (this.M != var1.level) {
                  break label109;
               }

               var10000 = this;
            }

            var9 = var10000.P;
            if (var5) {
               break label106;
            }

            if (var10000.P == var2.V) {
               var9 = Objects.equals(this.b[0], var3);
               if (var5) {
                  break label106;
               }

               if (var9) {
                  var9 = Objects.equals(this.b[1], var4);
                  if (var5) {
                     break label106;
                  }

                  if (var9) {
                     var9 = false;
                     break label106;
                  }
               }
            }
         }

         var9 = true;
      }

      boolean var6 = var9;
      ro var10 = this;
      boolean var10001 = var2.V;
      if (!var5) {
         this.P = var2.V;
         this.b[0] = var3;
         this.b[1] = var4;
         this.M = var1.level;
         var10 = this;
         var10001 = var2.y() == r.u.J;
      }

      var10.K = var10001;
      int var7 = 0;

      while (true) {
         if (var7 < 2) {
            var9 = true;
            if (var5) {
               break;
            }

            int var8 = 1;

            label83: {
               while (var8 <= 9) {
                  if (var5) {
                     break label83;
                  }

                  ItemStack[] var12 = this.Z[var7];
                  int var10003 = var7;
                  if (!var5) {
                     var10003 = var7 == 0 ? 1 : 0;
                  }

                  var12[var8] = var2.z((var10003 != 0), var8 - 1);
                  if (!var5) {
                     if (this.r[var7][var8 - 1] == 0) {
                        this.r[var7][var8 - 1] = var8;
                     }

                     var8++;
                  }

                  if (var5) {
                     break;
                  }
               }

               var7++;
            }

            if (!var5) {
               continue;
            }
         }

         var9 = var6;
         break;
      }

      label65: {
         label64: {
            if (!var5) {
               if (var9) {
                  break label64;
               }

               var13 = this;
               if (var5) {
                  break label65;
               }

               var9 = this.j;
            }

            if (var9) {
               return;
            }
         }

         this.i(var1);
         var13 = this;
      }

      var13.j = true;
   }

   boolean c() {
      boolean var1 = iq.Mk;
      int var10000 = this.i[0];
      if (!var1) {
         if (var10000 <= 0) {
            var10000 = this.i[1];
            if (var1 != false) {
               return (var10000 != 0);
            }

            if (var10000 <= 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   void R(int var1, int var2, int var3) {
      boolean var4 = iq.Mk;
      int var10000 = this.i[var1];
      if (!var4) {
         if (var10000 != 0) {
            return;
         }

         var10000 = var2;
      }

      if (!var4) {
         if (var10000 < 0) {
            return;
         }

         var10000 = var2;
      }

      if (!var4) {
         if (var10000 >= 9) {
            return;
         }

         var10000 = var3;
      }

      if (!var4) {
         if (var10000 < 1) {
            return;
         }

         var10000 = var3;
      }

      if (var10000 <= 9) {
         this.r[var1][var2] = var3;
      }
   }

   boolean n(int var1) {
      return this.b[var1] != null;
   }

   boolean w() {
      boolean var1 = iq.Mk;
      ro var10000 = this;
      byte var10001 = 0;
      if (!var1) {
         if (!this.n(0)) {
            return false;
         }

         var10000 = this;
         var10001 = 1;
      }

      boolean var2 = var10000.n(var10001);
      return var1 ? var2 : var2;
   }

   private int K(ItemStack var1) {
      int var14 = 0;
      boolean var2 = iq.Mk;
      ItemStack var10000 = var1;
      if (!var2) {
         if (var1.isEmpty()) {
            return -1;
         }

         var10000 = var1;
      }

      String var3 = var10000.getHoverName().getString();
      int var4 = r3.w(var3);
      int var11 = var4;
      if (!var2) {
         if (var4 < 1) {
            int var9 = -1;
            int var10 = 0;

            while (true) {
               if (var10 < 2) {
                  var14 = 1;
                  if (var2) {
                     break;
                  }

                  int var7 = 1;

                  label103: {
                     while (var7 <= 9) {
                        if (var2) {
                           break label103;
                        }

                        ItemStack var8 = this.Z[var10][var7];
                        if (!var2) {
                           label96:
                           if (this.n(var10)) {
                              var10000 = var8;
                              if (!var2) {
                                 if (var8 == null) {
                                    break label96;
                                 }

                                 var10000 = var8;
                              }

                              if (!var2) {
                                 if (var10000.isEmpty()) {
                                    break label96;
                                 }

                                 var10000 = var1;
                              }

                              int var16 = (var10000.is(var8.getItem()) ? 1 : 0);
                              if (!var2) {
                                 if (var16 == 0) {
                                    break label96;
                                 }

                                 var16 = (var3.equals(var8.getHoverName().getString()) ? 1 : 0);
                              }

                              if (!var2) {
                                 if (var16 == 0) {
                                    break label96;
                                 }

                                 var16 = var9;
                              }

                              if (!var2) {
                                 if (var16 >= 0) {
                                    return -1;
                                 }

                                 var16 = var10 * 10 + var7;
                              }

                              var9 = var16;
                           }

                           var7++;
                        }

                        if (var2) {
                           break;
                        }
                     }

                     var10++;
                  }

                  if (!var2) {
                     continue;
                  }
               }

               var14 = var9;
               break;
            }

            return var14;
         }

         var11 = (r3.C(var3) ? 1 : 0);
      }

      if (!var2) {
         var11 = var11 != 0 ? 0 : 1;
      }

      int var5 = var11;
      ItemStack var6 = this.Z[var5][var4];
      if (this.n(var5)) {
         var10000 = var6;
         if (!var2) {
            if (var6 == null) {
               return -1;
            }

            var10000 = var6;
         }

         if (!var2) {
            if (var10000.isEmpty()) {
               return -1;
            }

            var10000 = var1;
         }

         byte var13 = (byte)(var10000.is(var6.getItem()) ? 1 : 0);
         if (var2) {
            return var13;
         }

         if (var13 != 0) {
            return var5 * 10 + var4;
         }
      }

      return -1;
   }

   private Map<Integer, Integer> X(Minecraft var1) {
      net.minecraft.world.item.ItemStack var20 = null;
      ro var24 = null;
      boolean var2;
      label122: {
         AbstractContainerMenu var4 = var1.player.containerMenu;
         var2 = iq.Mk;
         AbstractContainerMenu var10000 = var4;
         if (!var2) {
            if (!(var4 instanceof DispenserMenu)) {
               break label122;
            }

            var10000 = var4;
         }

         DispenserMenu var3 = (DispenserMenu)var10000;
         if (var3 == this.v) {
            this.U(var3, this.l);
         }
      }

      HashMap var12 = new HashMap();

      for (Map var5 : this.x) {
         var5.forEach((var1x, var2x) -> var12.merge(var1x, var2x, Integer::sum));
         if (var2) {
            break;
         }
      }

      int var14 = 0;

      LocalPlayer var19;
      while (true) {
         if (var14 < 36) {
            var19 = var1.player;
            if (var2) {
               break;
            }

            ItemStack var16 = var1.player.getInventory().getItem(var14);
            int var6 = this.K(var16);
            if (!var2) {
               if (var6 >= 0) {
                  var12.merge(var6, var16.getCount(), Integer::sum);
               }

               var14++;
            }

            if (!var2) {
               continue;
            }
         }

         var19 = var1.player;
         break;
      }

      label99: {
         if (!var2) {
            if (var19.containerMenu == null) {
               var20 = ItemStack.EMPTY;
               break label99;
            }

            var19 = var1.player;
         }

         var20 = var19.containerMenu.getCarried();
      }

      ItemStack var15 = var20;
      int var17 = this.K(var15);
      if (var17 >= 0) {
         var12.merge(var17, var15.getCount(), Integer::sum);
      }

      ItemStack var18 = var1.player.getOffhandItem();
      int var7 = this.K(var18);
      if (var7 >= 0) {
         var12.merge(var7, var18.getCount(), Integer::sum);
      }

      Minecraft var21 = var1;
      if (!var2) {
         if (var1 == null) {
            return var12;
         }

         var21 = var1;
      }

      if (!var2) {
         if (var21.level == null) {
            return var12;
         }

         var21 = var1;
      }

      for (Entity var10 : var21.level.entitiesForRendering()) {
         label128: {
            Entity var22 = var10;
            if (!var2) {
               if (!(var10 instanceof ItemEntity)) {
                  break label128;
               }

               var22 = var10;
            }

            ItemEntity var8;
            label129: {
               var8 = (ItemEntity)var22;
               boolean var23 = var8.isRemoved();
               if (!var2) {
                  if (var23) {
                     break label128;
                  }

                  var24 = this;
                  if (var2) {
                     break label129;
                  }

                  var23 = this.f.contains(var8.getUUID());
               }

               if (!var23) {
                  break label128;
               }

               var24 = this;
            }

            int var11 = var24.K(var8.getItem());
            if (var11 >= 0) {
               var12.merge(var11, var8.getItem().getCount(), Integer::sum);
            }
         }

         if (var2) {
            break;
         }
      }

      return var12;
   }

   private void U(DispenserMenu var1, int var2) {
      boolean var10000 = iq.Mk;
      Map var4 = this.x.get(var2);
      var4.clear();
      boolean var3 = var10000;
      int var5 = 0;

      while (var5 < 9) {
         ItemStack var6;
         int var7;
         int var8;
         label24: {
            var6 = var1.getSlot(var5).getItem();
            var7 = this.K(var6);
            var8 = var7;
            if (!var3) {
               if (var7 < 0) {
                  var8 = -1;
                  break label24;
               }

               var8 = var7;
            }

            var8 /= 10;
         }

         if (ii.o(var2, var8, this.T(var2, var5, var6))) {
            var4.merge(var7, var6.getCount(), Integer::sum);
         }

         var5++;
         if (var3) {
            break;
         }
      }
   }

   public void R(DispenserMenu var1, int var2, boolean var3) {
      ro var10000;
      label15: {
         boolean var4 = iq.Mk;
         if (!var3) {
            var10000 = this;
            if (var4) {
               break label15;
            }

            if (this.v != var1) {
               return;
            }
         }

         this.v = var1;
         this.l = var2;
         var10000 = this;
      }

      var10000.U(var1, var2);
   }

   private void O(Minecraft var1) {
      ro var13 = null;
      BlockState var14 = null;
      boolean var2 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var2) {
         if (var1.level == null) {
            return;
         }

         var10000 = var1;
      }

      for (Entity var4 : var10000.level.entitiesForRendering()) {
         label92: {
            Entity var11 = var4;
            if (!var2) {
               if (!(var4 instanceof ItemEntity)) {
                  break label92;
               }

               var11 = var4;
            }

            ItemEntity var5;
            label88: {
               var5 = (ItemEntity)var11;
               boolean var12 = var5.isRemoved();
               if (!var2) {
                  if (var12) {
                     break label92;
                  }

                  var13 = this;
                  if (var2) {
                     break label88;
                  }

                  var12 = this.o.contains(var5.getUUID());
               }

               if (var12) {
                  break label92;
               }

               var13 = this;
            }

            int var6 = var13.K(var5.getItem());
            if (!var2) {
               if (var6 < 0) {
                  continue;
               }

               this.o.add(var5.getUUID());
            }

            BlockPos var7 = this.b[var6 / 10];
            if (var7 == null) {
               continue;
            }

            BlockState var8 = var1.level.getBlockState(var7);
            var14 = var8;
            label58:
            if (!var2) {
               if (!var8.is(Blocks.DROPPER)) {
                  var14 = var8;
                  if (var2) {
                     break label58;
                  }

                  if (!var8.is(Blocks.DISPENSER)) {
                     continue;
                  }
               }

               var14 = var8;
            }

            Direction var9 = (Direction)var14.getValue(DispenserBlock.FACING);
            Vec3 var10 = Vec3.atCenterOf(var7).add(var9.getStepX() * 0.7, var9.getStepY() * 0.7, var9.getStepZ() * 0.7);
            if (!var2) {
               if (!(var5.distanceToSqr(var10) <= 2.25)) {
                  break label92;
               }

               this.f.add(var5.getUUID());
            }

            this.U.add(var6);
         }

         if (var2) {
            break;
         }
      }
   }

   public ItemStack l(Minecraft var1, ItemEntity var2) {
      boolean var3 = iq.Mk;
      ro var10000 = this;
      if (!var3) {
         this.p(var1);
         if (!this.f.contains(var2.getUUID())) {
            return var2.getItem();
         }

         var10000 = this;
      }

      return var10000.W(var2.getItem());
   }

   public void i(Minecraft var1) {
      Map var7 = null;
      ro var8 = null;
      Minecraft var9 = null;
      boolean var10000 = iq.Mk;
      Arrays.fill(this.i, 0);
      Arrays.fill(this.e, 0);
      Arrays.fill(this.C, false);
      boolean var2 = var10000;
      this.d.Y();
      Iterator var3 = this.x.iterator();

      label64: {
         label59: {
            label58: {
               while (true) {
                  if (var3.hasNext()) {
                     var7 = (Map)var3.next();
                     if (var2) {
                        break;
                     }

                     Map var4 = var7;
                     var4.clear();
                     if (!var2) {
                        continue;
                     }
                  }

                  this.v = null;
                  this.l = -1;
                  Arrays.fill(this.Y, false);
                  Arrays.fill(this.h, -1);
                  var8 = this;
                  if (!var2) {
                     Arrays.fill(this.n, -1);
                     this.f.clear();
                     this.o.clear();
                     this.U.clear();
                     if (var1 != null) {
                        var9 = var1;
                        if (var2) {
                           break label59;
                        }

                        if (var1.level != null) {
                           for (Entity var6 : var1.level.entitiesForRendering()) {
                              this.o.add(var6.getUUID());
                              if (var2) {
                                 break label58;
                              }

                              if (var2) {
                                 break;
                              }
                           }
                        }
                     }

                     var8 = this;
                  }

                  if (var2) {
                     break label64;
                  }

                  var7 = var8.N;
                  break;
               }

               var7.clear();
            }

            var9 = var1;
         }

         if (var9 != null && var1.player != null) {
            this.N.putAll(this.X(var1));
         }

         this.A.clear();
         var8 = this;
      }

      var8.A.putAll(this.N);
   }

   public void p(Minecraft var1) {
      boolean var2 = iq.Mk;
      if (this.w()) {
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.player == null) {
               return;
            }

            var10000 = var1;
         }

         if (var10000.level != null) {
            this.O(var1);
            this.R(var1, this.X(var1), var1.level.getGameTime());
            return;
         }
      }
   }

   void R(Minecraft var1, Map<Integer, Integer> var2, long var3) {

      boolean[] var36 = null;
      java.util.concurrent.ThreadLocalRandom var11 = null;
      int var23 = 0;
      net.minecraft.world.item.ItemStack[] var26 = null;
      ro var18 = null;
      int var20 = 0;
      boolean var24 = false;
      int var25 = 0;
      ro var27 = null;
      ArrayList var28 = null;
      ro var29 = null;
      ro var31 = null;
      int var39 = 0;
      boolean var5;
      int var32;
      i6 var10000;
      label323: {
         label326: {
            var5 = iq.Mk;
            var10000 = this.d;
            ro var10001 = this;
            if (!var5) {
               if (this.i[0] <= 0) {
                  break label326;
               }

               var10001 = this;
            }

            var32 = var10001.i[1];
            if (var5) {
               break label323;
            }

            if (var32 > 0) {
               var32 = 1;
               break label323;
            }
         }

         var32 = 0;
      }

      int var37;
      label312: {
         label311: {
            label327: {
               Map var10002 = var2;
               Integer var10003 = this.i[0];
               if (!var5) {
                  if (var2.getOrDefault(var10003, 0) > this.A.getOrDefault(this.i[0], 0)) {
                     break label327;
                  }

                  var10002 = var2;
                  var10003 = ((10 + this.i[1] != 0) ? 1 : 0);
               }

               label308: {
                  label328: {
                     var37 = var10002.getOrDefault(var10003, 0);
                     if (!var5) {
                        if (var37 > this.A.getOrDefault(10 + this.i[1], 0)) {
                           break label327;
                        }

                        var36 = this.Y;
                        var39 = 0;
                        if (var5) {
                           break label328;
                        }

                        var37 = (this.Y[0] ? 1 : 0);
                     }

                     if (var37 != 0) {
                        var37 = var2.getOrDefault(this.e[0], 0);
                        if (var5) {
                           break label308;
                        }

                        if (var37 > this.A.getOrDefault(this.e[0], 0)) {
                           break label327;
                        }
                     }

                     var36 = this.Y;
                     var39 = 1;
                  }

                  var37 = (var36[var39] ? 1 : 0);
               }

               if (var5) {
                  break label312;
               }

               if (var37 == 0) {
                  break label311;
               }

               var37 = var2.getOrDefault(10 + this.e[1], 0);
               if (var5) {
                  break label312;
               }

               if (var37 <= this.A.getOrDefault(10 + this.e[1], 0)) {
                  break label311;
               }
            }

            var37 = 0;
            break label312;
         }

         var37 = 1;
      }

      if (var10000.S((var32 != 0), (var37 != 0), var3)) {
         this.i(var1);
      } else {
         Iterator var6 = var2.entrySet().iterator();

         while (true) {
            if (var6.hasNext()) {
               Entry var7 = (Entry)var6.next();
               var18 = this;
               if (var5) {
                  break;
               }

               label331: {
                  if (!var5) {
                     if (!this.U.contains(var7.getKey())) {
                        break label331;
                     }

                     var18 = var7.getValue();
                  }

                  if (!var5) {
                     if ((Integer)var18 <= this.N.getOrDefault(var7.getKey(), 0)) {
                        break label331;
                     }

                     var18 = var7.getKey();
                  }

                  int var8 = (Integer)var18 / 10;
                  int var9 = (Integer)var7.getKey() % 10;
                  int[] var19 = this.i;
                  if (!var5) {
                     if (this.i[var8] != 0) {
                        break label331;
                     }

                     var19 = this.i;
                  }

                  var19[var8] = var9;
               }

               if (!var5) {
                  continue;
               }
            }

            var18 = this;
            break;
         }

         if (!var5) {
            if (!((ro)var18).P) {
               System.arraycopy(this.i, 0, this.e, 0, 2);
            }

            var18 = this;
         }

         var20 = (((ro)var18).P ? 1 : 0);
         label255:
         if (!var5) {
            if (((ro)var18).P) {
               var20 = this.e[0];
               if (var5) {
                  break label255;
               }

               label251:
               if (var20 == 0) {
                  label333: {
                     ro var21 = this;
                     if (!var5) {
                        if (this.i[0] > 0) {
                           break label333;
                        }

                        var21 = this;
                     }

                     var20 = var21.i[1];
                     if (var5) {
                        break label255;
                     }

                     if (var20 <= 0) {
                        break label251;
                     }
                  }

                  label240: {
                     var11 = ThreadLocalRandom.current();
                     int[] var22 = this.i;
                     if (!var5) {
                        if (this.i[0] <= 0) {
                           var23 = var11.nextInt(1, 10);
                           break label240;
                        }

                        var22 = this.i;
                     }

                     var23 = var22[0];
                  }

                  label234: {
                     int[] var33 = this.i;
                     byte var38 = 1;
                     if (!var5) {
                        if (this.i[1] <= 0) {
                           var32 = var11.nextInt(1, 10);
                           break label234;
                        }

                        var33 = this.i;
                        var38 = 1;
                     }

                     var32 = var33[var38];
                  }

                  com.larpclient.loader.features.q3.r3.d var13 = r3.f(var23, var32, this.K, var11.nextInt());
                  ArrayList var14 = new ArrayList();
                  int var15 = 1;

                  label227: {
                     while (var15 <= 9) {
                        var24 = true;
                        if (var5) {
                           break label227;
                        }

                        int var10 = 1;

                        while (true) {
                           if (var10 <= 9) {
                              if (var5) {
                                 break;
                              }

                              label336: {
                                 label337: {
                                    label338: {
                                       label339: {
                                          var25 = (this.K ? 1 : 0);
                                          if (!var5) {
                                             if (this.K) {
                                                if (var15 <= var10) {
                                                   break label336;
                                                }
                                                break label339;
                                             }

                                             var25 = var10;
                                          }

                                          if (var5) {
                                             break label338;
                                          }

                                          if (var25 <= var15) {
                                             break label336;
                                          }
                                       }

                                       var26 = this.Z[0];
                                       if (var5) {
                                          break label337;
                                       }

                                       var25 = (var26[var15].isEmpty() ? 1 : 0);
                                    }

                                    if (var25 != 0) {
                                       break label336;
                                    }

                                    var26 = this.Z[1];
                                 }

                                 if (!var5 && !var26[var10].isEmpty()) {
                                    var14.add(new com.larpclient.loader.features.q3.r3.d(var15, var10));
                                 }
                              }

                              var10++;
                              if (!var5) {
                                 continue;
                              }
                           }

                           var15++;
                           break;
                        }

                        if (var5) {
                           break;
                        }
                     }

                     var24 = ((((this.Z[0][var13.host()].isEmpty() ? 1 : 0) != 0) ? 1 : 0) != 0);
                  }

                  label183: {
                     label340: {
                        label341: {
                           if (!var5) {
                              if (!var24) {
                                 var27 = this;
                                 if (var5) {
                                    break label183;
                                 }

                                 if (!this.Z[1][var13.viewer()].isEmpty()) {
                                    break label340;
                                 }
                              }

                              var28 = var14;
                              if (var5) {
                                 break label341;
                              }

                              var24 = var14.isEmpty();
                           }

                           if (var24) {
                              return;
                           }

                           var28 = var14.stream().filter(var1x -> {
                              boolean var2x = iq.Mk;
                              int var10000x = var1x.host();
                              if (!var2x) {
                                 if (var10000x != this.i[0]) {
                                    var10000x = var1x.viewer();
                                    if (var2x) {
                                       return (var10000x != 0);
                                    }

                                    if (var10000x != this.i[1]) {
                                       return false;
                                    }
                                 }

                                 var10000x = 1;
                              }

                              return (var10000x != 0);
                           }).toList();
                        }

                        List var16 = var28;
                        List var17 = var16.isEmpty() ? var14 : var16;
                        var13 = (com.larpclient.loader.features.q3.r3.d)var17.get(var11.nextInt(var17.size()));
                     }

                     this.e[0] = var13.host();
                     var27 = this;
                  }

                  var27.e[1] = var13.viewer();
               }
            }

            var20 = 0;
         }

         int var12 = var20;

         while (true) {
            if (var12 < 2) {
               var29 = this;
               if (var5) {
                  break;
               }

               label344: {
                  if (!var5) {
                     if (this.C[var12]) {
                        break label344;
                     }

                     var29 = this;
                  }

                  label345: {
                     int[] var30 = var29.i;
                     if (!var5) {
                        if (var29.i[var12] <= 0) {
                           break label344;
                        }

                        var31 = this;
                        if (var5) {
                           break label345;
                        }

                        var30 = this.e;
                     }

                     if (var30[var12] <= 0) {
                        break label344;
                     }

                     var31 = this;
                  }

                  var31.C[var12] = true;
                  hh.Q(
                     "Paper",
                     (var12 == 0 ? "Host: " : "Viewer: ") + hh.F(Integer.toString(this.i[var12]), Integer.toString(this.e[var12]), this.P, true)
                  );
               }

               var12++;
               if (!var5) {
                  continue;
               }
            }

            this.N.clear();
            var29 = this;
            break;
         }

         var29.N.putAll(var2);
      }
   }

   public ItemStack W(ItemStack var1) {
      int[] var9 = null;
      int var8 = 0;
      boolean var2 = iq.Mk;
      ro var10000 = this;
      if (!var2) {
         if (this.E.contains(var1)) {
            return var1;
         }

         var10000 = this;
      }

      int var3 = var10000.K(var1);
      int var6 = var3;
      if (!var2) {
         if (var3 < 0) {
            return var1;
         }

         var6 = var3 / 10;
      }

      int var4;
      int var5;
      label68: {
         label69: {
            var4 = var6;
            var5 = var3 % 10;
            var10000 = this;
            if (!var2) {
               if (this.Y[var4]) {
                  var8 = var5;
                  if (var2) {
                     break label69;
                  }

                  if (var5 == this.e[var4]) {
                     return this.I(this.Z[var4][this.i[var4]], var1.getCount());
                  }
               }

               var10000 = this;
            }

            var9 = var10000.i;
            if (var2) {
               break label68;
            }

            var8 = var10000.i[var4];
         }

         if (var8 != var5) {
            return var1;
         }

         var9 = this.e;
      }

      if (!var2) {
         if (var9[var4] == 0) {
            return var1;
         }

         if (var2) {
            return this.I(this.Z[var4][this.e[var4]], var1.getCount());
         }

         var9 = this.e;
      }

      return var9[var4] == var5 ? var1 : this.I(this.Z[var4][this.e[var4]], var1.getCount());
   }

   private ItemStack I(ItemStack var1, int var2) {
      ItemStack var3 = var1.copyWithCount(var2);
      this.E.add(var3);
      return var3;
   }

   public ItemStack t(Minecraft var1, DispenserMenu var2, int var3, int var4) {
      boolean var10000 = iq.Mk;
      ItemStack var6 = this.T(var1, var2, var3, var4);
      boolean var5 = var10000;
      ItemStack var7 = var6;
      if (!var5) {
         var7 = var6.isEmpty() ? var6 : this.I(var6, var6.getCount());
      }

      return var7;
   }

   private ItemStack T(Minecraft var1, DispenserMenu var2, int var3, int var4) {
      ro var24 = null;
      ItemStack var26 = null;
      ro var29 = null;
      int[] var31 = null;
      int[] var33 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      ItemStack var6 = var2.getSlot(var4).getItem();
      boolean var5 = (var10000 != 0);
      ItemStack var7 = this.h(var6, var3, false);
      int var8 = this.i[var3];
      int var9 = this.e[var3];
      var10000 = var8;
      if (!var5) {
         if (var8 == 0) {
            return var7;
         }

         var10000 = (var9 ? 1 : 0);
      }

      if (!var5) {
         if (var10000 == 0) {
            return var7;
         }

         var10000 = var8;
      }

      label232: {
         if (!var5) {
            if (var10000 == var9) {
               return var7;
            }

            var24 = this;
            if (var5) {
               break label232;
            }

            this.r(var1, var2, var3);
            var10000 = (this.Y[var3] ? 1 : 0);
         }

         if (var10000 != 0) {
            int var10 = ii.V(var4, this.h[var3], this.n[var3], true);
            ItemStack var11 = var2.getSlot(var10).getItem();
            int var10003 = var10;
            if (!var5) {
               if (var10 == var4) {
                  byte var38 = (byte)(this.T(var3, var10, var11) ? 1 : 0);
                  if (var5) {
                     return this.h(var11, var3, (var38 != 0));
                  }

                  if (var38 == 0) {
                     return this.h(var11, var3, false);
                  }
               }

               var10003 = 1;
            }

            return this.h(var11, var3, (var10003 != 0));
         }

         var24 = this.X(var1).getOrDefault(var3 * 10 + var8, 0);
      }

      var10000 = (Integer)var24;
      if (!var5) {
         var10000 = var10000 > this.A.getOrDefault(var3 * 10 + var8, 0) ? 1 : 0;
      }

      int var19 = var10000;
      int var20 = -1;
      int var12 = -1;
      int var13 = -1;
      int var14 = 0;
      int[] var15 = new int[9];
      int var16 = 0;

      while (true) {
         if (var16 < 9) {
            var26 = var2.getSlot(var16).getItem();
            if (var5) {
               break;
            }

            int var18;
            label236: {
               ItemStack var17 = var26;
               var15[var16] = var17.getCount();
               var18 = this.K(var17);
               var10000 = var18;
               int var10001 = var3;
               if (!var5) {
                  if (var18 == var3 * 10 + var8) {
                     var20 = var16;
                  }

                  var10000 = var18;
                  if (var5) {
                     break label236;
                  }

                  var10001 = var3 * 10 + var9;
               }

               if (var10000 == var10001) {
                  var12 = var16;
               }

               var10000 = (var17.isEmpty() ? 1 : 0);
            }

            label238: {
               label239: {
                  if (!var5) {
                     if (var10000 != 0) {
                        var13 = var16;
                        var14++;
                        if (!var5) {
                           break label238;
                        }
                     }

                     var10000 = var18;
                     if (var5) {
                        break label239;
                     }

                     var10000 = var18 / 10;
                  }

                  if (var10000 != var3) {
                     break label238;
                  }

                  var10000 = var18;
               }

               label241: {
                  if (!var5) {
                     if (var10000 <= 0) {
                        break label238;
                     }

                     var29 = this;
                     if (var5) {
                        break label241;
                     }

                     var10000 = this.r[var3][var16];
                  }

                  if (var10000 != 0) {
                     break label238;
                  }

                  var29 = this;
               }

               var29.r[var3][var16] = var18 % 10;
            }

            var16++;
            if (!var5) {
               continue;
            }
         }

         label175: {
            int var37;
            label243: {
               var10000 = var20;
               label173:
               if (!var5) {
                  if (var20 < 0) {
                     var16 = 0;

                     while (var16 < 9) {
                        var31 = this.r[var3];
                        var37 = var16;
                        if (var5) {
                           break label243;
                        }

                        label246: {
                           var10000 = var31[var16];
                           if (!var5) {
                              if (var10000 != var8) {
                                 break label246;
                              }

                              var10000 = (var2.getSlot(var16).getItem().isEmpty() ? 1 : 0);
                           }

                           if (!var5) {
                              if (var10000 == 0) {
                                 break label246;
                              }

                              var10000 = var16;
                           }

                           var20 = var10000;
                           if (!var5) {
                              break;
                           }
                        }

                        var16++;
                        if (var5) {
                           break;
                        }
                     }

                     var10000 = var20;
                     if (var5) {
                        break label173;
                     }

                     if (var20 < 0) {
                        var10000 = var14;
                        if (var5) {
                           break label173;
                        }

                        if (var14 == 1) {
                           var20 = var13;
                        }
                     }
                  }

                  var10000 = var20;
               }

               label140: {
                  if (!var5) {
                     if (var10000 < 0) {
                        break label140;
                     }

                     var33 = var15;
                     if (var5) {
                        break label175;
                     }

                     var10000 = var15[var20];
                  }

                  if (var10000 >= this.Z[var3][var8].getMaxStackSize()) {
                     var26 = var7;
                     break;
                  }
               }

               var31 = var15;
               var37 = var20;
            }

            var33 = (it.k(var31, var37, var12, (var19 != 0)) ? 1 : 0);
         }

         int[] var22 = var33;
         int[] var34 = var22;
         if (!var5) {
            if (var22[var4] == var15[var4]) {
               return var7;
            }

            var34 = var22;
         }

         var10000 = var34[var4];
         if (!var5) {
            if (var10000 == 0) {
               return ItemStack.EMPTY;
            }

            if (var5) {
               return var6.copyWithCount(var22[var4]);
            }

            var10000 = (var6.isEmpty() ? 1 : 0);
         }

         return (var10000 != 0 ? this.Z[var3][var8] : var6).copyWithCount(var22[var4]);
      }

      return var26;
   }

   private boolean T(int var1, int var2, ItemStack var3) {
      boolean var4 = iq.Mk;
      ro var10000 = this;
      if (!var4) {
         if (!this.Y[var1]) {
            return false;
         }

         var10000 = this;
      }

      int var5 = var10000.K(var3);
      int var6 = var5;
      int var10001 = var1 * 10;
      int var10002 = this.i[var1];
      if (!var4) {
         if (var5 == var10001 + var10002) {
            if (var4) {
               return (var2 != 0);
            }

            if (var2 != this.h[var1]) {
               return true;
            }
         }

         var6 = var5;
         if (var4) {
            return (boolean)(var4 ? (var5 != 0) : var5 != this.n[var1]);
         }

         var10001 = var1 * 10;
         var10002 = this.e[var1];
      }

      if (var6 != var10001 + var10002) {
         return false;
      } else {
         return (boolean)(var4 ? (var2 != 0) : var2 != this.n[var1]);
      }
   }

   private ItemStack h(ItemStack var1, int var2, boolean var3) {
      boolean var4;
      int var5;
      int var6;
      boolean var10000 = iq.Mk;
      var5 = this.K(var1);
      var4 = var10000;
      var6 = var5;
      label33:
      if (!var4) {
         if (var5 >= 0) {
            var6 = (this.Y[var5 / 10] ? 1 : 0);
            if (var4) {
               break label33;
            }

            if (var6 != 0) {
               return this.W(var1);
            }
         }

         var6 = var2;
      }

      int var10001 = var5;
      if (!var4) {
         if (var5 < 0) {
            return ii.o(var6, -1, var3) ? this.W(var1) : var1;
         }

         var10001 = var5;
      }

      return ii.o(var6, var10001 / 10, var3) ? this.W(var1) : var1;
   }

   private void r(Minecraft var1, DispenserMenu var2, int var3) {
      int var13 = 0;
      int var14 = 0;
      boolean var4 = iq.Mk;
      ro var10000 = this;
      if (!var4) {
         if (this.Y[var3]) {
            return;
         }

         var10000 = this;
      }

      if (!var4) {
         if (var10000.i[var3] == 0) {
            return;
         }

         var10000 = this;
      }

      if (!var4) {
         if (var10000.e[var3] == 0) {
            return;
         }

         var10000 = this;
      }

      int var11 = var10000.i[var3];
      if (!var4) {
         if (var11 == this.e[var3]) {
            return;
         }

         var11 = -1;
      }

      int var5 = var11;
      int var6 = -1;
      int var7 = -1;
      int var8 = 0;
      int var9 = 0;

      label149: {
         while (true) {
            if (var9 < 9) {
               int var10 = this.K(var2.getSlot(var9).getItem());
               if (var4) {
                  break;
               }

               label143: {
                  int[] var12 = this.r[var3];
                  if (!var4) {
                     if (var12[var9] == 0) {
                        var13 = var10;
                        if (var4) {
                           break label143;
                        }

                        if (var10 > 0) {
                           var13 = var10 / 10;
                           if (var4) {
                              break label143;
                           }

                           if (var13 == var3) {
                              this.r[var3][var9] = var10 % 10;
                           }
                        }
                     }

                     var12 = this.r[var3];
                  }

                  var13 = var12[var9];
               }

               label131:
               if (!var4) {
                  if (var13 == this.i[var3]) {
                     var13 = (var2.getSlot(var9).getItem().isEmpty() ? 1 : 0);
                     if (var4) {
                        break label131;
                     }

                     if (var13 != 0) {
                        var5 = var9;
                     }
                  }

                  var13 = var10;
               }

               if (!var4) {
                  if (var13 == var3 * 10 + this.e[var3]) {
                     var6 = var9;
                  }

                  var13 = (var2.getSlot(var9).getItem().isEmpty() ? 1 : 0);
               }

               label123: {
                  if (!var4) {
                     if (var13 == 0) {
                        break label123;
                     }

                     var13 = var9;
                  }

                  var7 = var13;
                  var8++;
               }

               var9++;
               if (!var4) {
                  continue;
               }
            }

            var14 = var5;
            if (var4) {
               break label149;
            }

            if (var5 < 0) {
               var14 = var8;
               if (var4) {
                  break label149;
               }

               if (var8 == 1) {
                  var5 = var7;
                  this.r[var3][var5] = this.i[var3];
               }
            }
            break;
         }

         var14 = var5;
      }

      if (!var4) {
         if (var14 < 0) {
            return;
         }

         var14 = var6;
      }

      if (!var4) {
         if (var14 < 0) {
            return;
         }

         var14 = var5;
      }

      if (!var4) {
         if (var14 == var6) {
            return;
         }

         var14 = this.K(var2.getSlot(var5).getItem());
      }

      label175: {
         label176: {
            int var10001 = var3;
            if (!var4) {
               if (var14 == var3 * 10 + this.i[var3]) {
                  return;
               }

               var15 = var2.getSlot(var6).getItem();
               if (var4) {
                  break label176;
               }

               var14 = var15.getCount();
               var10001 = 1;
            }

            if (var14 != var10001) {
               return;
            }

            var10000 = this;
            if (var4) {
               break label175;
            }

            var15 = this.X(var1).getOrDefault(var3 * 10 + this.i[var3], 0);
         }

         if ((Integer)var15 <= this.A.getOrDefault(var3 * 10 + this.i[var3], 0)) {
            return;
         }

         this.h[var3] = var5;
         this.n[var3] = var6;
         var10000 = this;
      }

      var10000.Y[var3] = true;
   }

   public int U(Minecraft var1, DispenserMenu var2, int var3, int var4) {
      this.r(var1, var2, var3);
      return ii.V(var4, this.h[var3], this.n[var3], this.Y[var3]);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
