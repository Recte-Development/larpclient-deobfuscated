package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import com.larpclient.loader.features.q3.rg.s;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

final class q {
   private final Set<ItemStack> N = Collections.newSetFromMap(new WeakHashMap<>());
   private final rg j = new rg();
   private final Set<UUID> n = new HashSet<>();
   private final Set<String> V = new HashSet<>();
   private final id R = new id();
   private final boolean Q;
   private final boolean L;
   private boolean r;
   private boolean k;
   private boolean E;
   private final rj J = new rj();
   public int Y = 1;
   private int A;
   private final BlockPos[] c = new BlockPos[2];
   private final ItemStack[][] e = new ItemStack[2][10];
   private final int[][] p = new int[2][9];
   private final int[] G = new int[]{0, 0};
   private final int[] F = new int[]{0, 0};
   private final boolean[] W = new boolean[]{false, false};
   private final int[] M = new int[]{-1, -1};
   private final int[] D = new int[]{-1, -1};
   private final Map<UUID, Integer> g = new HashMap<>();
   private final Set<UUID> C = new HashSet<>();
   private final Set<UUID> b = new HashSet<>();
   private final i6 I = new i6();
   private final List<Map<Integer, Integer>> l = List.of(new HashMap<>(), new HashMap<>());
   private DispenserMenu w;
   private int Z = -1;
   private final Map<Integer, Integer> O = new HashMap<>();
   private final Map<Integer, Integer> v = new HashMap<>();
   public int T;
   public boolean m = true;
   private static  String[] a;
   private static  String[] d;

   private ItemStack d(ItemStack var1, int var2) {
      ItemStack var3 = var1.copyWithCount(var2);
      this.N.add(var3);
      return var3;
   }

   public boolean u() {
      boolean var1 = this.r;
      this.r = false;
      return var1;
   }

   public static q m() {
      q var0 = new q(true);
      var0.E = true;
      return var0;
   }

   public static q O() {
      q var0 = new q(true);
      var0.k = true;
      return var0;
   }

   public q() {
      this(false);
   }

   public q(boolean var1) {
      this(var1, false);
   }

   public q(boolean var1, boolean var2) {
      this.Q = var1;
      this.L = var2;
   }

   public ItemStack J(int var1) {
      boolean var2 = iq.Mk;
      q var10000 = this;
      if (!var2) {
         if (this.e[0][var1] == null) {
            return ItemStack.EMPTY;
         }

         var10000 = this;
      }

      return var10000.e[0][var1].copy();
   }

   public int[] X() {
      return (int[])this.p[0].clone();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void B(Minecraft var1, BlockPos var2, DispenserMenu var3) {
      q var13 = null;
      q var14 = null;
      boolean var4;
      boolean var11;
      label109: {
         label112: {
            var4 = iq.Mk;
            q var10000 = this;
            if (!var4) {
               if (!this.t()) {
                  break label112;
               }

               var10000 = this;
            }

            var11 = Objects.equals(var10000.c[0], var2);
            if (var4) {
               break label109;
            }

            if (var11) {
               var11 = true;
               break label109;
            }
         }

         var11 = false;
      }

      label121: {
         boolean var5 = var11;
         label54:
         if (!var4) {
            label94: {
               IllegalArgumentException var10;
               label93: {
                  label92: {
                     if (var5) {
                        boolean var6 = true;
                        int var7 = 0;

                        label88: {
                           while (var7 < 9) {
                              var11 = var3.getSlot(var7).getItem().isEmpty();
                              if (var4) {
                                 break label88;
                              }

                              label84: {
                                 if (!var4) {
                                    if (!var11) {
                                       break label84;
                                    }

                                    var11 = false;
                                 }

                                 var6 = var11;
                              }

                              var7++;
                              if (var4) {
                                 break;
                              }
                           }

                           var11 = var6;
                        }

                        if (!var4) {
                           if (!var11) {
                              break label94;
                           }

                           var13 = this;
                           if (var4) {
                              break label121;
                           }

                           var11 = this.K(var1);
                        }

                        if (var11) {
                           break label94;
                        }

                        var14 = this;
                        if (var4) {
                           break label92;
                        }

                        if (this.L) {
                           var14 = this;
                           if (var4) {
                              break label92;
                           }

                           if (this.j.J()) {
                              break label94;
                           }
                        }
                     }

                     try {
                        var14 = this;
                     } catch (IllegalArgumentException var9) {
                        var10 = var9;
                        if (var4) {
                           return;
                        }
                        break label93;
                     }
                  }

                  try {
                     var14.h(var1, var2, var3);
                     break label54;
                  } catch (IllegalArgumentException var8) {
                     var10 = var8;
                     if (var4) {
                        return;
                     }
                  }
               }

               if (!var5) {
                  throw var10;
               }
               break label54;
            }

            var13 = this;
            break label121;
         }

         this.I(var3, 0, true);
         return;
      }

      var13.I(var3, 0, true);
   }

   public void h(Minecraft var1, BlockPos var2, DispenserMenu var3, Item var4, Item var5, Item var6, int[] var7) {
      boolean var8;
      int var10000;
      var8 = iq.Mk;
      var10000 = (byte)(this.t() ? 1 : 0);
      label122:
      if (!var8) {
         if (var10000 != 0) {
            var10000 = (byte)(Objects.equals(this.c[0], var2) ? 1 : 0);
            if (var8) {
               break label122;
            }

            if (var10000 != 0) {
               var10000 = (byte)(this.K(var1) ? 1 : 0);
               if (var8) {
                  break label122;
               }

               if (var10000 != 0) {
                  this.I(var3, 0, true);
                  return;
               }
            }
         }

         var10000 = 4;
      }

      ItemStack[] var16 = new ItemStack[var10000];
      var16[0] = ItemStack.EMPTY;
      var16[1] = new ItemStack(var4);
      var16[2] = new ItemStack(var5);
      var16[3] = new ItemStack(var6);
      ItemStack[] var9 = var16;
      int var10 = 0;

      while (true) {
         if (var10 < 9) {
            ItemStack var11 = var3.getSlot(var10).getItem();
            var10000 = var7[var10];
            if (var8) {
               break;
            }

            int var12 = var10000;
            if (!var8) {
               label104:
               if (!var11.isEmpty()) {
                  var10000 = var12;
                  if (!var8) {
                     if (var12 <= 0) {
                        break label104;
                     }

                     var10000 = var12;
                  }

                  if (var10000 < 4) {
                     var9[var12] = var11.copyWithCount(1);
                  }
               }

               var10++;
            }

            if (!var8) {
               continue;
            }
         }

         var10000 = (byte)(Objects.equals(this.c[0], var2) ? 1 : 0);
         break;
      }

      label92:
      if (!var8) {
         if (var10000 != 0) {
            var10000 = (byte)(Arrays.equals(this.p[0], var7) ? 1 : 0);
            if (var8) {
               break label92;
            }

            if (var10000 != 0) {
               var10000 = 0;
               break label92;
            }
         }

         var10000 = 1;
      }

      var10 = var10000;
      int var14 = 1;

      while (true) {
         if (var14 <= 3) {
            var10000 = var10;
            if (var8) {
               break;
            }

            byte var20;
            label78: {
               label128: {
                  ItemStack[][] var10001 = this.e;
                  byte var10002 = 0;
                  if (!var8) {
                     if (this.e[0][var14] == null) {
                        break label128;
                     }

                     var10001 = this.e;
                     var10002 = 0;
                  }

                  var20 = (byte)(ItemStack.isSameItemSameComponents(var10001[var10002][var14], var9[var14]) ? 1 : 0);
                  if (var8) {
                     break label78;
                  }

                  if (var20 != 0) {
                     var20 = 0;
                     break label78;
                  }
               }

               var20 = 1;
            }

            var10 |= var20;
            var14++;
            if (!var8) {
               continue;
            }
         }

         this.c[0] = var2.immutable();
         this.p[0] = (int[])var7.clone();
         var10000 = 1;
         break;
      }

      var14 = var10000;

      while (true) {
         if (var14 <= 3) {
            this.e[0][var14] = var9[var14];
            if (var8) {
               break;
            }

            var14++;
            if (!var8) {
               continue;
            }
         }

         if (var10 != 0) {
            this.o(var1);
         }

         this.I(var3, 0, true);
         break;
      }
   }

   public void p() {
      this.Y = this.Y % this.X$I() + 1;
   }

   public String X(int var1) {
      boolean var2 = iq.Mk;
      ItemStack[] var10000 = this.e[0];
      int var10001 = var1;
      if (!var2) {
         if (var10000[var1] == null) {
            return "";
         }

         var10000 = this.e[0];
         var10001 = var1;
      }

      return var10000[var10001].getHoverName().getString().replace('\n', ' ').replace('\r', ' ');
   }

   private int X$I() {
      boolean var1 = iq.Mk;
      q var10000 = this;
      if (!var1) {
         if (this.E) {
            return 4;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.L) {
            return 2;
         }

         var10000 = this;
      }

      int var2 = (var10000.Q ? 1 : 0);
      if (!var1) {
         var2 = var10000.Q != false ? 3 : 9;
      }

      return var2;
   }

   public boolean K(Minecraft var1) {
      boolean var2 = iq.Mk;
      if (var1 != null) {
         int var10000 = (this.t() ? 1 : 0);
         if (var2) {
            return (var10000 != 0);
         }

         if (var10000 && (var1.player != null ? 1 : 0)) {
            q var7 = this;
            if (!var2) {
               if (!this.L) {
                  if (var2) {
                     return this.j.G();
                  }

                  label106:
                  if (!this.k) {
                     q var8 = this;
                     if (!var2) {
                        if (this.E) {
                           break label106;
                        }

                        var8 = this;
                     }

                     if (!var2) {
                        if (var8.k(var1)) {
                           return true;
                        }

                        var8 = this;
                     }

                     Map var3 = var8.J(var1);
                     int var4 = 0;

                     while (var4 < 2) {
                        label125: {
                           int[] var9 = this.G;
                           int var10001 = var4;
                           if (!var2) {
                              var10000 = this.G[var4];
                              if (var2) {
                                 return (var10000 != 0);
                              }

                              if (var10000 <= 0) {
                                 break label125;
                              }

                              var9 = this.F;
                              var10001 = var4;
                           }

                           if (!var2) {
                              if (var9[var10001] <= 0) {
                                 break label125;
                              }

                              var9 = this.G;
                              var10001 = var4;
                           }

                           var10000 = var9[var10001];
                           int[] var14 = this.F;
                           if (!var2) {
                              if (var10000 == this.F[var4]) {
                                 break label125;
                              }

                              var10000 = var4 * 10;
                              var14 = this.G;
                           }

                           int var5 = var10000 + var14[var4];
                           int var6 = var4 * 10 + this.F[var4];
                           var10000 = var3.getOrDefault(var5, 0);
                           if (var2) {
                              return (var10000 != 0);
                           }

                           if (var10000 > this.v.getOrDefault(var5, 0)) {
                              return true;
                           }

                           Object var13 = this.W;
                           if (!var2) {
                              if (!this.W[var4]) {
                                 break label125;
                              }

                              var13 = var3.getOrDefault(var6, 0);
                           }

                           int var15 = (Integer)var13;
                           if (var2) {
                              return (var15 != 0);
                           }

                           if (var15 > this.v.getOrDefault(var6, 0)) {
                              return true;
                           }
                        }

                        var4++;
                        if (var2) {
                           break;
                        }
                     }

                     return false;
                  }
               }

               this.S(var1);
               var7 = this;
            }

            return var7.j.G();
         }
      }

      return false;
   }

   public boolean t(int var1) {
      return this.c[var1] != null;
   }

   public boolean t() {
      boolean var1 = iq.Mk;
      q var10000 = this;
      if (!var1) {
         if (!this.t(0)) {
            return false;
         }

         var10000 = this;
      }

      if (var1) {
         return var10000.Q;
      }

      if (var10000.Q) {
         return true;
      }

      boolean var2 = this.t(1);
      return var1 ? var2 : var2;
   }

   public BlockPos U(int var1) {
      return this.c[var1];
   }

   public String h(int var1) {
      boolean var2 = iq.Mk;
      int[] var10000 = this.G;
      int var10001 = var1;
      if (!var2) {
         if (this.G[var1] == 0) {
            return "";
         }

         var10000 = this.F;
         var10001 = var1;
      }

      return Integer.toString(var10000[var10001]);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void h(Minecraft var1, BlockPos var2, DispenserMenu var3) {
      int[] var33 = null;
      ItemStack var26 = null;
      ItemStack[] var27 = null;
      q var31 = null;
      boolean var4 = iq.Mk;
      int var10000 = (var2.equals(this.c[1 - this.T]) ? 1 : 0);
      if (!var4) {
         if (var10000 != 0) {
            throw new IllegalArgumentException(a(12466, -3358));
         }

         var10000 = 10;
      }

      ItemStack[] var5 = new ItemStack[var10000];
      int[] var6 = new int[9];
      q var23 = this;
      if (!var4) {
         if (this.E) {
            this.T = 0;
            int var7 = 0;
            int var8 = 0;

            while (true) {
               if (var8 < 9) {
                  if (var4) {
                     break;
                  }

                  label334: {
                     ItemStack var9 = var3.getSlot(var8).getItem();
                     ItemStack var24 = var9;
                     if (!var4) {
                        if (var9.isEmpty()) {
                           break label334;
                        }

                        var24 = var9;
                     }

                     int var10;
                     label335: {
                        label336: {
                           var10 = z(var24);
                           var10000 = var10;
                           if (!var4) {
                              if (var10 < 1) {
                                 throw new IllegalArgumentException(a(12476, -22407));
                              }

                              var26 = var9;
                              if (var4) {
                                 break label336;
                              }

                              var10000 = var9.getCount();
                           }

                           if (var10000 != 1) {
                              throw new IllegalArgumentException(a(12476, -22407));
                           }

                           var27 = var5;
                           if (var4) {
                              break label335;
                           }

                           var26 = var5[var10];
                        }

                        if (var26 != null) {
                           throw new IllegalArgumentException(a(12476, -22407));
                        }

                        var27 = var5;
                     }

                     var27[var10] = var9.copyWithCount(1);
                     var6[var8] = var10;
                     var7++;
                  }

                  var8++;
                  if (!var4) {
                     continue;
                  }
               }

               if (var7 != 4) {
                  throw new IllegalArgumentException(a(12464, -15269));
               }
               break;
            }

            if (!var4) {
               this.e[this.T] = var5;
               this.c[this.T] = var2.immutable();
               this.p[this.T] = var6;
               this.o(var1);
               return;
            }
         }

         var23 = this;
      }

      label338: {
         int var28 = (var23.Q ? 1 : 0);
         if (!var4) {
            if (var23.Q != false) {
               this.T = 0;
               ItemStack[] var13 = new ItemStack[9];
               int[] var15 = new int[9];
               int var17 = 0;
               int var19 = 0;

               label285: {
                  label284: {
                     while (true) {
                        label281:
                        if (var19 < 9) {
                           if (var4) {
                              if (var3.getSlot(var19).getItem().getMaxStackSize() != 1) {
                                 throw new IllegalArgumentException(a(12471, -17644));
                              }

                              if (var4 || ++var19 >= 9) {
                                 break label284;
                              }

                              var28 = var6[var19];
                              if (var4) {
                                 break label285;
                              }
                              break;
                           }

                           ItemStack var11 = var3.getSlot(var19).getItem();
                           var28 = (this.k ? 1 : 0);
                           if (!var4) {
                              if (this.k) {
                                 var28 = var11.getCount();
                                 if (!var4) {
                                    if (var28 != 1) {
                                       throw new IllegalArgumentException(a(12478, 8323));
                                    }

                                    var28 = (BuiltInRegistries.ITEM.getKey(var11.getItem()).getPath().endsWith(a(12479, -22071)) ? 1 : 0);
                                 }

                                 if (!var4) {
                                    if (var28 == 0) {
                                       throw new IllegalArgumentException(a(12478, 8323));
                                    }

                                    var28 = (var11.isEmpty() ? 1 : 0);
                                 }
                              } else {
                                 var28 = (var11.isEmpty() ? 1 : 0);
                              }
                           }

                           if (!var4) {
                              if (var28 != 0) {
                                 throw new IllegalArgumentException(a(12475, 27164));
                              }

                              var28 = 0;
                           }

                           int var12 = var28;

                           while (true) {
                              if (var12 < var17) {
                                 var31 = (this ? 1 : 0);
                                 if (var4) {
                                    break label281;
                                 }

                                 var28 = (this.a(var13[var12], var11) ? 1 : 0);
                                 if (var4) {
                                    break;
                                 }

                                 if (var28 == 0) {
                                    var12++;
                                    if (!var4) {
                                       continue;
                                    }

                                    var28 = var12;
                                    break;
                                 }

                                 var28 = var12;
                                 break;
                              }

                              var28 = var12;
                              break;
                           }

                           if (var28 == var17) {
                              var13[var17++] = var11.copyWithCount(1);
                           }

                           var15[var19] = var12;
                           var19++;
                           if (!var4) {
                              continue;
                           }

                           var31 = this;
                        } else {
                           var31 = this;
                        }

                        label201: {
                           if (!var4) {
                              if (var31.k) {
                                 var33 = rj.A(var15);
                                 break label201;
                              }

                              var31 = this;
                           }

                           var33 = var31.L ? rv.V(var15) : rv.w(var15);
                        }

                        var6 = var33;
                        var28 = (this.L ? 1 : 0);
                        if (var4) {
                           break label285;
                        }

                        if (!this.L) {
                           break label284;
                        }

                        var19 = 0;
                        if (var19 >= 9) {
                           break label284;
                        }

                        var28 = var6[var19];
                        if (var4) {
                           break label285;
                        }
                        break;
                     }

                     label262:
                     while (true) {
                        while (var4) {
                           if (var28 != 1) {
                              throw new IllegalArgumentException(a(12471, -17644));
                           }

                           if (var4 || ++var19 >= 9) {
                              break label262;
                           }

                           var28 = var6[var19];
                           if (var4) {
                              break label285;
                           }
                        }

                        if (var28 == 1) {
                           if (var3.getSlot(var19).getItem().getMaxStackSize() != 1) {
                              throw new IllegalArgumentException(a(12471, -17644));
                           }

                           if (var4 || ++var19 >= 9) {
                              break;
                           }

                           var28 = var6[var19];
                           if (var4) {
                              break label285;
                           }
                        } else {
                           if (var4 || ++var19 >= 9) {
                              break;
                           }

                           var28 = var6[var19];
                           if (var4) {
                              break label285;
                           }
                        }
                     }
                  }

                  var28 = 0;
               }

               var19 = var28;

               while (var19 < 9) {
                  var5[var6[var19]] = var3.getSlot(var19).getItem().copyWithCount(1);
                  if (var4) {
                     return;
                  }

                  var19++;
                  if (var4) {
                     break;
                  }
               }

               if (!var4) {
                  break label338;
               }
            }

            var28 = 0;
         }

         int var14 = var28;

         while (var14 < 9) {
            ItemStack var16 = var3.getSlot(var14).getItem();
            int var18 = r3.w(var16.getHoverName().getString());
            if (var4) {
               return;
            }

            String var22 = var16.getHoverName().getString();
            var28 = (var16.isEmpty() ? 1 : 0);
            if (!var4) {
               if (var28 != 0) {
                  throw new IllegalArgumentException("Paper Game slot " + (var14 + 1) + " is empty.");
               }

               var28 = var18;
            }

            if (!var4) {
               if (var28 < 1) {
                  throw new IllegalArgumentException("Paper Game slot " + (var14 + 1) + ": cannot read rank from [" + var22 + "].");
               }

               var28 = (r3.C(var22) ? 1 : 0);
            }

            int var36 = this.T;
            if (!var4) {
               var36 = this.T == 0 ? 1 : 0;
            }

            if (var28 != var36) {
               throw new IllegalArgumentException(
                  "Paper Game slot "
                     + (var14 + 1)
                     + ": ["
                     + var22
                     + "] belongs to the "
                     + (this.T == 0 ? a(12474, -14300) : a(12477, 13879))
                     + " side; change the setup side."
               );
            }

            ItemStack[] var35 = var5;
            if (!var4) {
               if (var5[var18] != null) {
                  throw new IllegalArgumentException("Paper Game slot " + (var14 + 1) + ": duplicate rank " + var18 + " in [" + var22 + "].");
               }

               var35 = var5;
            }

            var35[var18] = var16.copyWithCount(1);
            var6[var14] = var18;
            var14++;
            if (var4) {
               break;
            }
         }
      }

      this.e[this.T] = var5;
      this.c[this.T] = var2.immutable();
      this.p[this.T] = var6;
      this.o(var1);
   }

   private boolean a(ItemStack var1, ItemStack var2) {
      boolean var3;
      boolean var4;
      label47: {
         var3 = iq.Mk;
         var4 = var1.is(var2.getItem());
         if (!var3) {
            if (!var4) {
               return false;
            }

            var4 = (boolean)this;
            if (var3) {
               break label47;
            }

            var4 = this.L;
         }

         if (!var4) {
            var4 = (boolean)this;
            if (var3) {
               break label47;
            }

            if (!this.k) {
               if (var3) {
                  return this.E;
               }

               if (!this.E) {
                  return true;
               }
            }
         }

         var4 = (boolean)var1.get(DataComponents.CUSTOM_NAME);
      }

      var4 = Objects.equals(var4, var2.get(DataComponents.CUSTOM_NAME));
      return var3 ? var4 : var4;
   }

   private int b(ItemStack var1) {
      int var9 = 0;
      boolean var2 = iq.Mk;
      int var10000 = (((var1.isEmpty() ? 1 : 0) != 0) ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            return -1;
         }

         var10000 = (this.Q ? 1 : 0);
      }

      if (!var2) {
         if (var10000 == 0) {
            String var7 = var1.getHoverName().getString();
            int var4 = r3.w(var7);
            var10000 = (var4 ? 1 : 0);
            if (!var2) {
               if (var4 < 1) {
                  return -1;
               }

               var10000 = (r3.C(var7) ? 1 : 0);
            }

            if (!var2) {
               var10000 = var10000 != 0 ? 0 : 1;
            }

            int var5 = var10000;
            ItemStack var6 = this.e[var5][var4];
            if (this.t(var5)) {
               ItemStack var12 = var6;
               if (!var2) {
                  if (var6 == null) {
                     return -1;
                  }

                  var12 = var1;
               }

               byte var13 = (byte)(var12.is(var6.getItem()) ? 1 : 0);
               if (var2) {
                  return var13;
               }

               if (var13 != 0) {
                  return var5 * 10 + var4;
               }
            }

            return -1;
         }

         var10000 = 1;
      }

      int var3 = var10000;

      while (true) {
         if (var3 <= this.X()) {
            label101: {
               q var8 = this;
               if (!var2) {
                  var9 = (this.t(0) ? 1 : 0);
                  if (var2) {
                     break;
                  }

                  if (var9 == 0) {
                     break label101;
                  }

                  var8 = this;
               }

               if (!var2) {
                  if (var8.e[0][var3] == null) {
                     break label101;
                  }

                  var8 = this;
               }

               byte var10 = (byte)(var8.a(var1, this.e[0][var3]) ? 1 : 0);
               if (var2) {
                  return var10;
               }

               if (var10 != 0) {
                  return var3;
               }
            }

            var3++;
            if (!var2) {
               continue;
            }
         }

         var9 = -1;
         break;
      }

      return var9;
   }

   private Map<Integer, Integer> J(Minecraft var1) {
      q var23 = null;
      boolean var2;
      label103: {
         AbstractContainerMenu var4 = var1.player.containerMenu;
         var2 = iq.Mk;
         AbstractContainerMenu var10000 = var4;
         if (!var2) {
            if (!(var4 instanceof DispenserMenu)) {
               break label103;
            }

            var10000 = var4;
         }

         DispenserMenu var3 = (DispenserMenu)var10000;
         if (var3 == this.w) {
            this.r(var3, this.Z);
         }
      }

      HashMap var12 = new HashMap();

      for (Map var5 : this.l) {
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
            int var6 = this.b(var16);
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

      ItemStack var15 = var19.containerMenu.getCarried();
      int var17 = this.b(var15);
      if (var17 >= 0) {
         var12.merge(var17, var15.getCount(), Integer::sum);
      }

      ItemStack var18 = var1.player.getOffhandItem();
      int var7 = this.b(var18);
      if (var7 >= 0) {
         var12.merge(var7, var18.getCount(), Integer::sum);
      }

      Minecraft var20 = var1;
      if (!var2) {
         if (var1.level == null) {
            return var12;
         }

         var20 = var1;
      }

      for (Entity var10 : var20.level.entitiesForRendering()) {
         label109: {
            Entity var21 = var10;
            if (!var2) {
               if (!(var10 instanceof ItemEntity)) {
                  break label109;
               }

               var21 = var10;
            }

            ItemEntity var8;
            label110: {
               var8 = (ItemEntity)var21;
               boolean var22 = var8.isRemoved();
               if (!var2) {
                  if (var22) {
                     break label109;
                  }

                  var23 = this;
                  if (var2) {
                     break label110;
                  }

                  var22 = this.b.contains(var8.getUUID());
               }

               if (!var22) {
                  break label109;
               }

               var23 = this;
            }

            int var11 = var23.b(var8.getItem());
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

   private void r(DispenserMenu var1, int var2) {
      Map var4 = this.l.get(var2);
      boolean var10000 = iq.Mk;
      var4.clear();
      int var5 = 0;
      boolean var3 = var10000;

      while (var5 < 9) {
         ItemStack var6;
         int var7;
         int var8;
         label24: {
            var6 = var1.getSlot(var5).getItem();
            var7 = this.b(var6);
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

         if (ii.o(var2, var8, false)) {
            var4.merge(var7, var6.getCount(), Integer::sum);
         }

         var5++;
         if (var3) {
            break;
         }
      }
   }

   public void I(DispenserMenu var1, int var2, boolean var3) {
      q var6;
      label44: {
         boolean var4 = iq.Mk;
         boolean var10000 = var3;
         if (!var4) {
            label45: {
               if (!var3) {
                  var6 = this;
                  if (var4) {
                     break label45;
                  }

                  if (this.w != var1) {
                     return;
                  }
               }

               var6 = this;
               if (var4) {
                  break label44;
               }

               this.w = var1;
               this.Z = var2;
               this.r(var1, var2);
               var6 = this;
            }

            var10000 = var6.L;
         }

         if (!var10000) {
            var6 = this;
            if (var4) {
               break label44;
            }

            if (!this.k) {
               var6 = this;
               if (var4) {
                  break label44;
               }

               if (!this.E) {
                  return;
               }
            }
         }

         var6 = this;
      }

      var6.S(Minecraft.getInstance());
   }

   private void z(Minecraft var1) {
      q var14 = null;
      q var16 = null;
      BlockState var20 = null;
      boolean var2 = iq.Mk;
      if (var1.level != null) {
         label146: {
            q var10000 = this;
            if (!var2) {
               if (!this.Q) {
                  break label146;
               }

               var10000 = this;
            }

            if (!var2) {
               if (!var10000.R.Y()) {
                  break label146;
               }

               var10000 = this;
            }

            var10000.E(var1, this.P(var1));
         }

         for (Entity var4 : var1.level.entitiesForRendering()) {
            label157: {
               Entity var12 = var4;
               if (!var2) {
                  if (!(var4 instanceof ItemEntity)) {
                     break label157;
                  }

                  var12 = var4;
               }

               ItemEntity var5;
               label149: {
                  var5 = (ItemEntity)var12;
                  boolean var13 = var5.isRemoved();
                  if (!var2) {
                     if (var13) {
                        break label157;
                     }

                     var14 = this;
                     if (var2) {
                        break label149;
                     }

                     var13 = this.C.contains(var5.getUUID());
                  }

                  if (var13) {
                     break label157;
                  }

                  var14 = this;
               }

               int var6;
               label151: {
                  var6 = var14.b(var5.getItem());
                  int var15 = var6;
                  if (!var2) {
                     if (var6 < 0) {
                        continue;
                     }

                     var16 = this;
                     if (var2) {
                        break label151;
                     }

                     var15 = (this.Q ? 1 : 0);
                  }

                  if (var15 != 0) {
                     var16 = this;
                     if (var2) {
                        break label151;
                     }

                     label106:
                     if (this.F[0] > 0 && var1.player != null) {
                        double var21;
                        int var17 = (var21 = var5.distanceToSqr(var1.player) - 9.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                        if (!var2) {
                           if (var17 > 0) {
                              break label106;
                           }

                           var17 = this.R.U(var6, -1);
                        }

                        int var7;
                        label98: {
                           var7 = var17;
                           int var18 = var7;
                           if (!var2) {
                              if (var7 > 0) {
                                 break label98;
                              }

                              var18 = var6;
                           }

                           if (var18 != this.G[0]) {
                              break label106;
                           }
                        }

                        Map var19 = this.g;
                        UUID var10001 = var5.getUUID();
                        int var10002 = var7;
                        if (!var2) {
                           var10002 = var7 > 0 ? var7 : this.F[0];
                        }

                        var19.put(var10001, var10002);
                        this.b.add(var5.getUUID());
                        this.C.add(var5.getUUID());
                        if (!var2) {
                           continue;
                        }
                     }
                  }

                  var16 = this;
               }

               BlockPos var11 = var16.c[var6 / 10];
               if (var11 == null) {
                  continue;
               }

               BlockState var8 = var1.level.getBlockState(var11);
               var20 = var8;
               label82:
               if (!var2) {
                  if (!var8.is(Blocks.DROPPER)) {
                     var20 = var8;
                     if (var2) {
                        break label82;
                     }

                     if (!var8.is(Blocks.DISPENSER)) {
                        continue;
                     }
                  }

                  var20 = var8;
               }

               Direction var9 = (Direction)var20.getValue(DispenserBlock.FACING);
               Vec3 var10 = Vec3.atCenterOf(var11).add(var9.getStepX() * 0.7, var9.getStepY() * 0.7, var9.getStepZ() * 0.7);
               if (!var2) {
                  if (!(var5.distanceToSqr(var10) <= 2.25)) {
                     break label157;
                  }

                  this.b.add(var5.getUUID());
               }

               this.C.add(var5.getUUID());
            }

            if (var2) {
               break;
            }
         }
      }
   }

   public ItemStack N(Minecraft var1, ItemEntity var2) {
      boolean var3;
      q var4;
      label74: {
         var3 = iq.Mk;
         var4 = this;
         label60:
         if (!var3) {
            this.G(var1);
            if (!this.L) {
               var4 = this;
               if (var3) {
                  break label60;
               }

               if (!this.k) {
                  var4 = this;
                  if (var3) {
                     break label74;
                  }

                  if (!this.E) {
                     var4 = this;
                     break label74;
                  }
               }
            }

            var4 = this;
         }

         if (!var3) {
            if (!var4.n.contains(var2.getUUID())) {
               return var2.getItem();
            }

            var4 = this;
         }

         return var4.J(var2.getItem(), this.j.X("world:" + var2.getUUID(), 1));
      }

      label42:
      if (!var3) {
         if (var4.Q) {
            var4 = this;
            if (var3) {
               break label42;
            }

            if (this.g.containsKey(var2.getUUID())) {
               return this.J(var2.getItem(), this.g.get(var2.getUUID()));
            }
         }

         var4 = this;
      }

      if (!var3) {
         if (!var4.b.contains(var2.getUUID())) {
            return var2.getItem();
         }

         var4 = this;
      }

      return var4.M(var2.getItem());
   }

   public void o(Minecraft var1) {
      net.minecraft.world.item.ItemStack var15 = null;
      Map var18 = null;
      boolean var2;
      q var13;
      label181: {
         label184: {
            label179: {
               label178: {
                  label185: {
                     boolean var10000 = iq.Mk;
                     this.J.g();
                     this.r = false;
                     var2 = var10000;
                     var13 = this;
                     if (!var2) {
                        this.j.l(this.p[0]);
                        this.n.clear();
                        this.V.clear();
                        if (this.L) {
                           break label185;
                        }

                        var13 = this;
                     }

                     if (!var2) {
                        if (var13.k) {
                           break label185;
                        }

                        var13 = this;
                     }

                     if (var2) {
                        break label179;
                     }

                     if (!var13.E) {
                        break label178;
                     }
                  }

                  if (var1.player != null) {
                     int var3 = 0;

                     while (var3 < 38) {
                        if (var2) {
                           break label184;
                        }

                        label159: {
                           int var14 = var3;
                           if (!var2) {
                              if (var3 < 36) {
                                 var15 = var1.player.getInventory().getItem(var3);
                                 break label159;
                              }

                              var14 = var3;
                           }

                           var15 = var14 == 36 ? var1.player.containerMenu.getCarried() : var1.player.getOffhandItem();
                        }

                        ItemStack var4 = var15;
                        if (!var2) {
                           if (this.b(var4) > 0) {
                              this.V.add("player:" + var3);
                           }

                           var3++;
                        }

                        if (var2) {
                           break;
                        }
                     }
                  }
               }

               var13 = this;
            }

            if (var2) {
               break label181;
            }

            label142:
            if (var13.E) {
               Minecraft var16 = var1;
               if (!var2) {
                  if (var1.level == null) {
                     break label142;
                  }

                  var16 = var1;
               }

               for (Entity var5 : var16.level.entitiesForRendering()) {
                  if (var2) {
                     break label184;
                  }

                  Object var17 = var5;

                  label132:
                  while (true) {
                     if (!var2) {
                        if (!(var17 instanceof ArmorStand)) {
                           break;
                        }

                        var17 = var5;
                     }

                     ArmorStand var7 = (ArmorStand)var17;
                     int var6 = 1;

                     while (true) {
                        if (var6 > 4) {
                           break label132;
                        }

                        var17 = var7;
                        if (var2) {
                           break;
                        }

                        if (!var2 && !var7.getItemBySlot(L(var6)).isEmpty()) {
                           this.V.add("stand:" + var7.getUUID() + ":" + var6);
                        }

                        var6++;
                        if (var2) {
                           break label132;
                        }
                     }
                  }

                  if (var2) {
                     break;
                  }
               }
            }

            this.R.u();
            this.g.clear();
            this.A = ThreadLocalRandom.current().nextInt(2520);
            Arrays.fill(this.G, 0);
            Arrays.fill(this.F, 0);
            this.I.Y();
         }

         var13 = this;
      }

      Iterator var8 = var13.l.iterator();

      label191: {
         label192: {
            while (true) {
               if (var8.hasNext()) {
                  Map var11 = (Map)var8.next();
                  var18 = var11;
                  if (var2) {
                     break;
                  }

                  var11.clear();
                  if (!var2) {
                     continue;
                  }
               }

               this.w = null;
               this.Z = -1;
               Arrays.fill(this.W, false);
               Arrays.fill(this.M, -1);
               Arrays.fill(this.D, -1);
               this.b.clear();
               if (var2) {
                  break label192;
               }

               this.C.clear();
               if (var1.level != null) {
                  for (Entity var12 : var1.level.entitiesForRendering()) {
                     this.C.add(var12.getUUID());
                     if (var2) {
                        break label192;
                     }

                     if (var2) {
                        break;
                     }
                  }
               }

               var18 = this.O;
               break;
            }

            if (var2) {
               break label191;
            }

            var18.clear();
         }

         if (var1.player != null) {
            this.O.putAll(this.J(var1));
         }

         this.v.clear();
         var18 = this.v;
      }

      var18.putAll(this.O);
   }

   public void G(Minecraft var1) {
      com.larpclient.loader.features.q3.i6 var15 = null;
      boolean[] var34 = null;
      int var19 = 0;
      java.util.concurrent.ThreadLocalRandom var10 = null;
      q var13 = null;
      q var17 = null;
      q var18 = null;
      q var25 = null;
      boolean var2 = iq.Mk;
      if (var1 != null && this.t()) {
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1.player == null) {
               return;
            }

            var10000 = var1;
         }

         if (var10000.level != null) {
            var13 = this;
            label272:
            if (!var2) {
               if (!this.L) {
                  var13 = this;
                  if (var2) {
                     break label272;
                  }

                  label279:
                  if (!this.k) {
                     int var14 = (int)this;
                     if (!var2) {
                        if (this.E) {
                           break label279;
                        }

                        this.z(var1);
                        var14 = (int)this.G.clone();
                     }

                     int[] var3;
                     Map var4;
                     int var27;
                     label267: {
                        label266: {
                           label298: {
                              var3 = (int[])var14;
                              var4 = this.J(var1);
                              var15 = this.I;
                              q var10001 = this;
                              if (!var2) {
                                 if (this.G[0] <= 0) {
                                    break label298;
                                 }

                                 var10001 = this;
                              }

                              var27 = (var10001.Q ? 1 : 0);
                              if (var2) {
                                 break label267;
                              }

                              if (var10001.Q != false) {
                                 break label266;
                              }

                              var27 = this.G[1];
                              if (var2) {
                                 break label267;
                              }

                              if (var27 > 0) {
                                 break label266;
                              }
                           }

                           var27 = 0;
                           break label267;
                        }

                        var27 = 1;
                     }

                     int var35;
                     label250: {
                        label249: {
                           label299: {
                              Integer var10002 = this;
                              if (!var2) {
                                 if (this.k(var1)) {
                                    break label299;
                                 }

                                 var10002 = var4.getOrDefault(this.G[0], 0);
                              }

                              var10002 = var10002;
                              if (!var2) {
                                 if (var10002 > this.v.getOrDefault(this.G[0], 0)) {
                                    break label299;
                                 }

                                 var10002 = var4.getOrDefault(10 + this.G[1], 0);
                              }

                              label244: {
                                 label300: {
                                    int var33 = var10002;
                                    if (!var2) {
                                       if (var33 > this.v.getOrDefault(10 + this.G[1], 0)) {
                                          break label299;
                                       }

                                       var34 = this.W;
                                       if (var2) {
                                          break label300;
                                       }

                                       var33 = (this.W[0] ? 1 : 0);
                                    }

                                    if (var33 != 0) {
                                       var35 = var4.getOrDefault(this.F[0], 0);
                                       if (var2) {
                                          break label244;
                                       }

                                       if (var35 > this.v.getOrDefault(this.F[0], 0)) {
                                          break label299;
                                       }
                                    }

                                    var34 = this.W;
                                 }

                                 var35 = (var34[1] ? 1 : 0);
                              }

                              if (var2) {
                                 break label250;
                              }

                              if (var35 == 0) {
                                 break label249;
                              }

                              var35 = var4.getOrDefault(10 + this.F[1], 0);
                              if (var2) {
                                 break label250;
                              }

                              if (var35 <= this.v.getOrDefault(10 + this.F[1], 0)) {
                                 break label249;
                              }
                           }

                           var35 = 0;
                           break label250;
                        }

                        var35 = 1;
                     }

                     if (var15.S((var27 != 0), (var35 != 0), var1.level.getGameTime())) {
                        this.o(var1);
                        return;
                     }

                     Iterator var5 = var4.entrySet().iterator();

                     label212: {
                        while (true) {
                           if (var5.hasNext()) {
                              Entry var6 = (Entry)var5.next();
                              if (var2) {
                                 break;
                              }

                              label304: {
                                 Integer var16 = (Integer)var6.getValue();
                                 if (!var2) {
                                    if (var16 <= this.O.getOrDefault(var6.getKey(), 0)) {
                                       break label304;
                                    }

                                    var16 = (Integer)var6.getKey();
                                 }

                                 int var7;
                                 int var8;
                                 label204: {
                                    label305: {
                                       var7 = var16 / 10;
                                       var8 = (Integer)var6.getKey() % 10;
                                       var17 = this;
                                       label202:
                                       if (!var2) {
                                          if (!this.L) {
                                             var17 = this;
                                             if (var2) {
                                                break label202;
                                             }

                                             if (!this.k) {
                                                var18 = this;
                                                if (var2) {
                                                   break label204;
                                                }

                                                if (!this.E) {
                                                   break label305;
                                                }
                                             }
                                          }

                                          var17 = this;
                                       }

                                       label191: {
                                          var19 = var17.G[var7];
                                          int[] var28 = this.F;
                                          if (!var2) {
                                             if (this.F[var7] == 0) {
                                                var27 = this.Y;
                                                break label191;
                                             }

                                             var28 = this.F;
                                          }

                                          var27 = var28[var7];
                                       }

                                       label185: {
                                          int var9 = rv.F(var19, var27, var8);
                                          if (!var2) {
                                             if (var9 == this.G[var7]) {
                                                break label185;
                                             }

                                             this.R.u();
                                          }

                                          this.G[var7] = var9;
                                       }

                                       if (!var2) {
                                          break label304;
                                       }
                                    }

                                    var18 = this;
                                 }

                                 int[] var20 = var18.G;
                                 if (!var2) {
                                    if (var18.G[var7] != 0) {
                                       break label304;
                                    }

                                    var20 = this.G;
                                 }

                                 var20[var7] = var8;
                              }

                              if (!var2) {
                                 continue;
                              }
                           }

                           var14 = this.F[0];
                           if (var2) {
                              break label212;
                           }

                           if (var14 == 0) {
                              q var22 = this;
                              if (!var2) {
                                 if (this.G[0] <= 0) {
                                    var14 = this.G[1];
                                    if (var2) {
                                       break label212;
                                    }

                                    if (var14 <= 0) {
                                       break;
                                    }
                                 }

                                 var22 = this;
                              }

                              label157: {
                                 if (!var2) {
                                    if (!var22.Q) {
                                       break label157;
                                    }

                                    var22 = this;
                                 }

                                 var22.F[0] = this.Y;
                                 if (!var2) {
                                    break;
                                 }
                              }

                              label149: {
                                 var10 = ThreadLocalRandom.current();
                                 q var23 = this;
                                 if (!var2) {
                                    if (this.G[0] <= 0) {
                                       var14 = var10.nextInt(1, 10);
                                       break label149;
                                    }

                                    var23 = this;
                                 }

                                 var14 = var23.G[0];
                              }

                              label143: {
                                 int[] var30 = this.G;
                                 byte var36 = 1;
                                 if (!var2) {
                                    if (this.G[1] <= 0) {
                                       var27 = var10.nextInt(1, 10);
                                       break label143;
                                    }

                                    var30 = this.G;
                                    var36 = 1;
                                 }

                                 var27 = var30[var36];
                              }

                              com.larpclient.loader.features.q3.r3.d var12 = r3.f(var14, var27, this.m, var10.nextInt());
                              this.F[0] = var12.host();
                              this.F[1] = var12.viewer();
                           }
                           break;
                        }

                        var14 = 0;
                     }

                     int var11 = var14;

                     while (true) {
                        if (var11 < 2) {
                           var25 = this;
                           if (var2) {
                              break;
                           }

                           label127: {
                              int[] var26 = this.G;
                              if (!var2) {
                                 if (this.G[var11] <= 0) {
                                    break label127;
                                 }

                                 var26 = var3;
                              }

                              if (var26[var11] == 0) {
                                 this.O(var11, this.G[var11], this.F[var11]);
                              }
                           }

                           var11++;
                           if (!var2) {
                              continue;
                           }
                        }

                        this.O.clear();
                        var25 = this;
                        break;
                     }

                     var25.O.putAll(var4);
                     return;
                  }
               }

               var13 = this;
            }

            var13.S(var1);
            return;
         }
      }
   }

   private void O(int var1, int var2, int var3) {
      java.lang.String var7 = null;
      boolean var4 = iq.Mk;
      int var10000 = var2;
      if (!var4) {
         if (var2 < 1) {
            return;
         }

         var10000 = var3;
      }

      if (var10000 >= 1) {
         String var5;
         String var6;
         String var8;
         label31: {
            var5 = this.e[var1][var2].getHoverName().getString();
            var6 = this.e[var1][var3].getHoverName().getString();
            var7 = this.L ? a(12465, 29773) : a(12468, 9747);
            int var10001 = (this.Q ? 1 : 0);
            if (!var4) {
               if (this.Q) {
                  var8 = "";
                  break label31;
               }

               var10001 = var1;
            }

            var8 = var10001 == 0 ? a(12467, -27874) : a(12470, -21140);
         }

         hh.Q(var7, var8 + "Drew " + var5 + (var2 == var3 ? a(12469, -15447) : "; spoofed as " + var6 + " (visual only)."));
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void S(Minecraft var1) {
      net.minecraft.world.item.ItemStack var28 = null;
      BlockState var30 = null;
      Entity var31 = null;
      Iterator var36 = null;
      q var41 = null;
      boolean var2 = iq.Mk;
      if (this.t()) {
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1.player == null) {
               return;
            }

            var10000 = var1;
         }

         if (var10000.level != null) {
            LinkedHashMap var3;
            HashSet var4;
            DispenserMenu var5;
            int var6;
            label359: {
               var3 = new LinkedHashMap();
               var4 = new HashSet();
               var5 = this.P(var1);
               if (var5 != null) {
                  var6 = 0;

                  while (var6 < 9) {
                     var3.put("stock:" + var6, this.b(var5.getSlot(var6).getItem()));
                     if (var2) {
                        break label359;
                     }

                     var6++;
                     if (var2) {
                        break;
                     }
                  }
               }

               var6 = 0;
            }

            while (var6 < 38) {
               label344: {
                  int var27 = var6;
                  if (!var2) {
                     if (var6 < 36) {
                        var28 = var1.player.getInventory().getItem(var6);
                        break label344;
                     }

                     var27 = var6;
                  }

                  var28 = var27 == 36 ? var1.player.containerMenu.getCarried() : var1.player.getOffhandItem();
               }

               label338: {
                  label372: {
                     String var8;
                     label373: {
                        ItemStack var7 = var28;
                        var8 = "player:" + var6;
                        int var9 = this.b(var7);
                        int var29 = var9;
                        if (!var2) {
                           if (var9 < 0) {
                              this.V.remove(var8);
                           }

                           if (var2) {
                              break label373;
                           }

                           var29 = (this.V.contains(var8) ? 1 : 0);
                        }

                        if (var29 != 0) {
                           break label372;
                        }

                        var3.put(var8, var9);
                     }

                     if (var2) {
                        break label338;
                     }

                     if (var5 == null) {
                        var4.add(var8);
                     }
                  }

                  var6++;
               }

               if (var2) {
                  break;
               }
            }

            Vec3 var17;
            label320: {
               BlockPos var15 = this.c[0];
               BlockState var16 = var1.level.getBlockState(var15);
               var17 = Vec3.atCenterOf(var15);
               var30 = var16;
               label319:
               if (!var2) {
                  if (!var16.is(Blocks.DROPPER)) {
                     var30 = var16;
                     if (var2) {
                        break label319;
                     }

                     if (!var16.is(Blocks.DISPENSER)) {
                        break label320;
                     }
                  }

                  var30 = var16;
               }

               Direction var18 = (Direction)var30.getValue(DispenserBlock.FACING);
               var17 = var17.add(var18.getStepX() * 0.7, var18.getStepY() * 0.7, var18.getStepZ() * 0.7);
            }

            Iterator var19 = var1.level.entitiesForRendering().iterator();

            while (true) {
               if (var19.hasNext()) {
                  var31 = (Entity)var19.next();
                  if (var2) {
                     break;
                  }

                  label377: {
                     Object var10 = var31;
                     Object var32 = var10;
                     if (!var2) {
                        if (!(var10 instanceof ItemEntity)) {
                           break label377;
                        }

                        var32 = var10;
                     }

                     ItemEntity var11 = (ItemEntity)var32;
                     int var33 = (var11.isRemoved() ? 1 : 0);
                     if (!var2) {
                        if (var33 != 0) {
                           break label377;
                        }

                        var33 = this.b(var11.getItem());
                     }

                     if (!var2) {
                        if (var33 <= 0) {
                           break label377;
                        }

                        double var42;
                        var33 = (var42 = var11.distanceToSqr(var17) - 2.25) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                        if (!var2) {
                           var33 = var33 <= 0 ? 1 : 0;
                        }
                     } else if (!var2) {
                        var33 = var33 <= 0 ? 1 : 0;
                     }

                     int var12;
                     var12 = var33;
                     label298:
                     if (!var2) {
                        if (!this.C.contains(var11.getUUID())) {
                           label295:
                           if (!var2) {
                              if (var12 == 0) {
                                 double var43;
                                 var33 = (var43 = var11.distanceToSqr(var1.player) - 9.0) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                                 if (var2) {
                                    break label298;
                                 }

                                 if (var33 > 0) {
                                    break label295;
                                 }
                              }

                              this.n.add(var11.getUUID());
                           }
                        }

                        var33 = (this.n.contains(var11.getUUID()) ? 1 : 0);
                     } else {
                        var33 = (this.C.contains(var11.getUUID()) ? 1 : 0);
                     }

                     if (var33 != 0) {
                        String var13 = "world:" + var11.getUUID();
                        var3.put(var13, this.b(var11.getItem()));
                        if (!var2) {
                           if (var12 != 0) {
                              var4.add(var13);
                           }
                        }
                     }
                  }

                  if (!var2) {
                     continue;
                  }
               }

               label381: {
                  q var35 = this;
                  if (!var2) {
                     if (this.E) {
                        Iterator var22 = var1.level.entitiesForRendering().iterator();

                        while (var22.hasNext()) {
                           var36 = var22;
                           if (var2) {
                              break label381;
                           }

                           Object var37 = var22.next();

                           label245:
                           while (true) {
                              Entity var24 = (Entity)var37;
                              Entity var38 = var24;
                              if (!var2) {
                                 if (!(var24 instanceof ArmorStand)) {
                                    break;
                                 }

                                 var38 = var24;
                              }

                              ArmorStand var20 = (ArmorStand)var38;
                              double var44;
                              int var39 = (var44 = var20.distanceToSqr(var17) - 9.0) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                              if (!var2) {
                                 if (var39 >= 0) {
                                    break;
                                 }

                                 var39 = 1;
                              }

                              int var25 = var39;

                              while (true) {
                                 if (var25 > 4) {
                                    break label245;
                                 }

                                 var37 = "stand:" + var20.getUUID() + ":" + var25;
                                 if (var2) {
                                    break;
                                 }

                                 label240: {
                                    Object var26;
                                    label386: {
                                       var26 = var37;
                                       int var14 = this.b(var20.getItemBySlot(L(var25)));
                                       int var40 = var14;
                                       if (!var2) {
                                          if (var14 < 1) {
                                             this.V.remove(var26);
                                          }

                                          if (var2) {
                                             break label386;
                                          }

                                          var40 = (this.V.contains(var26) ? 1 : 0);
                                       }

                                       if (var40 != 0) {
                                          break label240;
                                       }

                                       var3.put(var26, var14);
                                    }

                                    var4.add(var26);
                                 }

                                 var25++;
                                 if (var2) {
                                    break label245;
                                 }
                              }
                           }

                           if (var2) {
                              break;
                           }
                        }
                     }

                     var35 = this;
                  }

                  if (!var2) {
                     if (var35.L && var5 != null) {
                        this.j.v(var3);
                     }

                     var35 = this;
                  }

                  label388: {
                     if (!var2) {
                        if (var35.k) {
                           this.j.Q(var3, var4, () -> this.J.A(this.Y), this.A, var5 != null);
                           if (!var2) {
                              break label388;
                           }
                        }

                        var35 = this;
                     }

                     var35.j.q(var3, var4, this.Y, this.A, var5 != null);
                  }

                  var41 = this;
                  label199:
                  if (!var2) {
                     if (this.L) {
                        int var21 = 0;

                        while (var21 < 9) {
                           var41 = this;
                           if (var2) {
                              break label199;
                           }

                           label192: {
                              if (!var2) {
                                 if (this.p[0][var21] != 2) {
                                    break label192;
                                 }

                                 var41 = this;
                              }

                              var41.j.U(2, var21);
                           }

                           var21++;
                           if (var2) {
                              break;
                           }
                        }
                     }

                     var41 = this;
                  }

                  label179:
                  if (!var2) {
                     if (var41.k && var5 != null) {
                        var41 = this;
                        if (var2) {
                           break label179;
                        }

                        if (this.j.C()) {
                           this.J.g();
                        }
                     }

                     var41 = this;
                  }

                  var36 = var41.j.b().iterator();
               }

               var19 = var36;
               if (!var19.hasNext()) {
                  return;
               }

               var31 = var19.next();
               break;
            }

            while (true) {
               s var23 = (s)var31;
               if (!var2) {
                  if (this.L && var23.display() == 2) {
                     this.r = true;
                     this.Y = 1;
                  }

                  this.O(0, var23.actual(), var23.display());
               }

               if (var2 || !var19.hasNext()) {
                  return;
               }

               var31 = var19.next();
            }
         }
      }
   }

   private static EquipmentSlot L(int var0) {
      return switch (var0) {
         case 1 -> EquipmentSlot.HEAD;
         case 2 -> EquipmentSlot.CHEST;
         case 3 -> EquipmentSlot.LEGS;
         default -> EquipmentSlot.FEET;
      };
   }

   private static int z(ItemStack var0) {
      boolean var10000 = iq.Mk;
      Equippable var2 = (Equippable)var0.get(DataComponents.EQUIPPABLE);
      boolean var1 = var10000;
      if (var2 == null) {
         return -1;
      }

      int var3 = 1;

      while (var3 <= 4) {
         if (var2.slot() == L(var3)) {
            return var3;
         }

         var3++;
         if (var1) {
            break;
         }
      }

      return -1;
   }

   public ItemStack[] B(ArmorStand var1) {
      boolean var2 = iq.Mk;
      q var10000 = this;
      if (!var2) {
         if (!this.E) {
            return null;
         }

         var10000 = this;
      }

      byte var7 = (byte)(var10000.t() ? 1 : 0);
      if (!var2) {
         if (var7 == 0) {
            return null;
         }

         double var9;
         var7 = (byte)((var9 = var1.distanceToSqr(Vec3.atCenterOf(this.c[0])) - 16.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1));
      }

      if (!var2) {
         if (var7 > 0) {
            return null;
         }

         this.S(Minecraft.getInstance());
         var7 = 5;
      }

      ItemStack[] var3 = new ItemStack[var7];
      Arrays.fill(var3, ItemStack.EMPTY);
      int var4 = 1;

      while (var4 <= 4) {
         ItemStack var5 = var1.getItemBySlot(L(var4));
         int var6 = this.j.X("stand:" + var1.getUUID() + ":" + var4, var4);
         if (!var2) {
            if (!var5.isEmpty()) {
               ItemStack var8;
               label36: {
                  q var10002 = this;
                  if (!var2) {
                     if (this.b(var5) <= 0) {
                        var8 = var5;
                        break label36;
                     }

                     var10002 = this;
                  }

                  var8 = var10002.J(var5, var6);
               }

               var3[var6] = var8;
            }

            var4++;
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   private ItemStack e(ItemStack var1) {
      net.minecraft.world.item.ItemStack var7 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (var10000 != 0);
      this.S(var3);
      if (var3.player == null) {
         return var1;
      }

      int var4 = 0;

      while (var4 < 38) {
         label52: {
            var10000 = var4;
            if (!var2) {
               if (var4 < 36) {
                  var7 = var3.player.getInventory().getItem(var4);
                  break label52;
               }

               var10000 = var4;
            }

            var7 = var10000 == 36 ? var3.player.containerMenu.getCarried() : var3.player.getOffhandItem();
         }

         ItemStack var5 = var7;
         if (!var2) {
            if (var1 == var5) {
               rg var10002 = this.j;
               String var10003 = "player:" + var4;
               q var10004 = this;
               if (!var2) {
                  if (this.V.contains("player:" + var4)) {
                     return this.J(var1, var10002.X(var10003, this.b(var1)));
                  }

                  var10004 = this;
               }

               int var8 = var10004.b(var1);
               if (!var2) {
                  var8 = var8 > 0 ? 1 : -1;
               }

               return this.J(var1, var10002.X(var10003, var8));
            }

            var4++;
         }

         if (var2) {
            break;
         }
      }

      return var1;
   }

   private void E(Minecraft var1, DispenserMenu var2) {
      net.minecraft.world.item.ItemStack var12 = null;
      boolean var3 = iq.Mk;
      if (this.Q && var1.player != null) {
         int[] var10000 = this.F;
         if (!var3) {
            if (this.F[0] == 0) {
               return;
            }

            var10000 = new int[47];
         }

         int[] var4 = var10000;
         int[] var5 = new int[47];
         Arrays.fill(var4, -2);
         Arrays.fill(var5, -1);
         int var6 = 0;

         while (true) {
            if (var6 < 38) {
               if (var3) {
                  break;
               }

               label94: {
                  int var11 = var6;
                  if (!var3) {
                     if (var6 < 36) {
                        var12 = var1.player.getInventory().getItem(var6);
                        break label94;
                     }

                     var11 = var6;
                  }

                  var12 = var11 == 36 ? var1.player.containerMenu.getCarried() : var1.player.getOffhandItem();
               }

               ItemStack var7 = var12;
               int var8 = this.b(var7);
               var10000 = var4;
               int var10001 = var6;
               int var10002 = var8;
               if (!var3) {
                  var4[var6] = var8;
                  var10000 = var5;
                  var10001 = var6;
                  var10002 = var8 == this.G[0] ? this.F[0] : var8;
               }

               var10000[var10001] = var10002;
               var6++;
               if (!var3) {
                  continue;
               }
            }

            if (var2 != null) {
               var6 = 0;

               while (var6 < 9) {
                  int var10 = this.b(var2.getSlot(var6).getItem());
                  if (var3) {
                     return;
                  }

                  var4[38 + var6] = var10;
                  if (!var3) {
                     var5[38 + var6] = var10;
                     label64:
                     if (this.W[0]) {
                        label75: {
                           int var14 = var6;
                           int[] var15 = this.M;
                           if (!var3) {
                              if (var6 == this.M[0]) {
                                 break label75;
                              }

                              var14 = var6;
                              var15 = this.D;
                           }

                           if (var14 != var15[0]) {
                              break label64;
                           }
                        }

                        int var16;
                        int var17;
                        label69: {
                           var16 = 38;
                           var17 = var6;
                           if (!var3) {
                              var16 = 38 + var6;
                              if (var10 == this.G[0]) {
                                 var17 = this.F[0];
                                 break label69;
                              }

                              var17 = var10;
                           }

                           if (!var3) {
                              var17 = var17 == this.F[0] ? this.G[0] : var10;
                           }
                        }

                        var5[var16] = var17;
                     }

                     var6++;
                  }

                  if (var3) {
                     break;
                  }
               }
            }

            this.R.G(var4, var5);
            break;
         }
      }
   }

   private boolean k(Minecraft var1) {
      boolean var2 = iq.Mk;
      int var10000 = (this.Q ? 1 : 0);
      if (!var2) {
         if (this.Q) {
            if (var2) {
               return this.L;
            }

            if (!this.L) {
               if (var2) {
                  return this.k;
               }

               if (!this.k) {
                  if (var2) {
                     return this.E;
                  }

                  if (!this.E) {
                     var10000 = (this.W[0] ? 1 : 0);
                     if (var2) {
                        return var10000;
                     }

                     label58:
                     if (var10000 != 0) {
                        q var6 = this;
                        if (!var2) {
                           if (!this.R.Y()) {
                              break label58;
                           }

                           var6 = this;
                        }

                        DispenserMenu var3 = var6.P(var1);
                        if (var3 != null) {
                           this.E(var1, var3);
                        }

                        int var4 = 0;

                        while (true) {
                           if (var4 < 9) {
                              var10000 = var4;
                              if (var2) {
                                 break;
                              }

                              int var5 = ii.V(var4, this.M[0], this.D[0], true);
                              if (!var2) {
                                 if (this.R.e(38 + var5) != this.p[0][var4]) {
                                    return true;
                                 }

                                 var4++;
                              }

                              if (!var2) {
                                 continue;
                              }
                           }

                           var10000 = 0;
                           break;
                        }

                        return (var10000 != 0);
                     }
                  }
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private DispenserMenu P(Minecraft var1) {
      boolean var2 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var2) {
         if (var1.player == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var10000.player.containerMenu == this.w) {
         if (var2) {
            return this.w;
         }

         if (this.Z == 0) {
            return this.w;
         }
      }

      return null;
   }

   private ItemStack J(ItemStack var1, int var2) {
      boolean var3 = iq.Mk;
      int var10000 = var2;
      if (!var3) {
         if (var2 <= 0) {
            return var1;
         }

         var10000 = var2;
      }

      if (var10000 <= this.X()) {
         if (var3) {
            return this.d(this.e[0][var2], var1.getCount());
         }

         if (this.e[0][var2] != null) {
            return this.d(this.e[0][var2], var1.getCount());
         }
      }

      return var1;
   }

   public ItemStack M(ItemStack var1) {
      int[] var13 = null;
      int var12 = 0;
      ItemStack var9 = null;
      boolean var2 = iq.Mk;
      q var10000 = this;
      if (!var2) {
         if (this.N.contains(var1)) {
            return var1;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.L) {
            if (var2) {
               return this.e(var1);
            }

            label154:
            if (!this.k) {
               var10000 = this;
               if (!var2) {
                  if (this.E) {
                     break label154;
                  }

                  var10000 = this;
               }

               label119:
               if (!var2) {
                  if (var10000.Q) {
                     var10000 = this;
                     if (var2) {
                        break label119;
                     }

                     if (this.R.Y()) {
                        Minecraft var3 = Minecraft.getInstance();
                        var10000 = this;
                        if (var2) {
                           break label119;
                        }

                        this.E(var3, this.P(var3));
                        if (var3.player != null) {
                           int var4 = 0;

                           LocalPlayer var10001;
                           label131: {
                              while (var4 < 36) {
                                 var9 = var1;
                                 if (var2) {
                                    return var1;
                                 }

                                 var10001 = var3.player;
                                 if (var2) {
                                    break label131;
                                 }

                                 if (var1 == var3.player.getInventory().getItem(var4)) {
                                    return this.J(var1, this.R.e(var4));
                                 }

                                 var4++;
                                 if (var2) {
                                    break;
                                 }
                              }

                              var9 = var1;
                              var10001 = var3.player;
                           }

                           if (!var2) {
                              if (var9 == var10001.containerMenu.getCarried()) {
                                 return this.J(var1, this.R.e(36));
                              }

                              var9 = var1;
                              if (var2) {
                                 return var1;
                              }

                              var10001 = var3.player;
                           }

                           if (var9 == var10001.getOffhandItem()) {
                              return this.J(var1, this.R.e(37));
                           }
                        }
                     }
                  }

                  var10000 = this;
               }

               int var6 = var10000.b(var1);
               int var10 = var6;
               if (!var2) {
                  if (var6 < 0) {
                     return var1;
                  }

                  var10 = var6 / 10;
               }

               int var5;
               int var7;
               label172: {
                  label173: {
                     label174: {
                        var7 = var10;
                        var5 = var6 % 10;
                        var10000 = this;
                        label98:
                        if (!var2) {
                           if (!this.Q) {
                              var10000 = this;
                              if (var2) {
                                 break label98;
                              }

                              if (this.W[var7]) {
                                 var12 = var5;
                                 if (var2) {
                                    break label174;
                                 }

                                 if (var5 == this.F[var7]) {
                                    return this.d(this.e[var7][this.G[var7]], var1.getCount());
                                 }
                              }
                           }

                           var10000 = this;
                        }

                        var13 = var10000.G;
                        if (var2) {
                           break label173;
                        }

                        var12 = var10000.G[var7];
                     }

                     if (var12 != var5) {
                        return var1;
                     }

                     var10000 = this;
                     if (var2) {
                        break label172;
                     }

                     var13 = this.F;
                  }

                  if (var13[var7] == 0) {
                     return var1;
                  }

                  var10000 = this;
               }

               if (!var2) {
                  if (var10000.F[var7] == var5) {
                     return var1;
                  }

                  var10000 = this;
               }

               return var10000.d(this.e[var7][this.F[var7]], var1.getCount());
            }
         }

         var10000 = this;
      }

      return var10000.e(var1);
   }

   public ItemStack E(Minecraft var1, DispenserMenu var2, int var3, int var4) {
      boolean var10000 = iq.Mk;
      ItemStack var6 = this.H(var1, var2, var3, var4);
      boolean var5 = var10000;
      ItemStack var7 = var6;
      if (!var5) {
         var7 = var6.isEmpty() ? var6 : this.d(var6, var6.getCount());
      }

      return var7;
   }

   private ItemStack H(Minecraft var1, DispenserMenu var2, int var3, int var4) {
      int[][] var34 = null;
      ItemStack var31 = null;
      int var33 = 0;
      int var35 = 0;
      int[] var38 = null;
      boolean var5;
      q var10000;
      label308: {
         ItemStack var6;
         label278: {
            var5 = iq.Mk;
            var6 = var2.getSlot(var4).getItem();
            if (!var5) {
               if (!this.L) {
                  var10000 = this;
                  if (var5) {
                     break label308;
                  }

                  if (!this.k) {
                     var10000 = this;
                     if (var5) {
                        break label278;
                     }

                     if (!this.E) {
                        var10000 = this;
                        break label278;
                     }
                  }
               }

               this.S(var1);
            }

            var10000 = this;
            break label308;
         }

         ItemStack var7 = var10000.j(var6, var3, false);
         int var8 = this.G[var3];
         int var9 = this.F[var3];
         int var27 = var8;
         if (!var5) {
            if (var8 == 0) {
               return var7;
            }

            var27 = var9;
         }

         if (!var5) {
            if (var27 == 0) {
               return var7;
            }

            var27 = var8;
         }

         label284: {
            int var10001;
            label285: {
               label286: {
                  if (!var5) {
                     if (var27 == var9) {
                        return var7;
                     }

                     this.X(var1, var2, var3);
                     var10000 = this;
                     if (var5) {
                        break label286;
                     }

                     var27 = (this.Q ? 1 : 0);
                  }

                  if (var27 != 0) {
                     var29 = this.W;
                     var10001 = var3;
                     if (var5) {
                        break label285;
                     }

                     if (this.W[var3]) {
                        this.E(var1, var2);
                        int var10 = ii.V(var4, this.M[var3], this.D[var3], true);
                        return this.J(var2.getSlot(var10).getItem(), this.R.e(38 + var10));
                     }
                  }

                  var10000 = this;
               }

               var29 = var10000.W;
               if (var5) {
                  break label284;
               }

               var10001 = var3;
            }

            if (((Object[])var29)[var10001] != 0) {
               int var21 = ii.V(var4, this.M[var3], this.D[var3], true);
               ItemStack var11 = var2.getSlot(var21).getItem();
               int var10003 = var21;
               if (!var5) {
                  var10003 = var21 != var4 ? 1 : 0;
               }

               return this.j(var11, var3, (var10003 != 0));
            }

            var29 = this.J(var1).getOrDefault(var3 * 10 + var8, 0);
         }

         int var30 = (Integer)var29;
         if (!var5) {
            var30 = var30 > this.v.getOrDefault(var3 * 10 + var8, 0) ? 1 : 0;
         }

         int var22 = var30;
         int var23 = -1;
         int var12 = -1;
         int var13 = -1;
         int var14 = 0;
         int[] var15 = new int[9];
         int var16 = 0;

         while (true) {
            if (var16 < 9) {
               var31 = var2.getSlot(var16).getItem();
               if (var5) {
                  break;
               }

               ItemStack var17 = var31;
               var15[var16] = var17.getCount();
               int var18 = this.b(var17);
               int var32 = var18;
               if (!var5) {
                  if (var18 == var3 * 10 + var8) {
                     var23 = var16;
                  }

                  var32 = var18;
               }

               if (!var5) {
                  if (var32 == var3 * 10 + var9) {
                     var12 = var16;
                  }

                  var32 = (var17.isEmpty() ? 1 : 0);
               }

               label290: {
                  label291: {
                     if (!var5) {
                        if (var32 != 0) {
                           var13 = var16;
                           var14++;
                           if (!var5) {
                              break label290;
                           }
                        }

                        var33 = var18;
                        if (var5) {
                           break label291;
                        }

                        var32 = var18 / 10;
                     }

                     if (var32 != var3) {
                        break label290;
                     }

                     var33 = var18;
                  }

                  label293: {
                     if (!var5) {
                        if (var33 <= 0) {
                           break label290;
                        }

                        var34 = this.p;
                        if (var5) {
                           break label293;
                        }

                        var33 = this.p[var3][var16];
                     }

                     if (var33 != 0) {
                        break label290;
                     }

                     var34 = this.p;
                  }

                  var34[var3][var16] = var18 % 10;
               }

               var16++;
               if (!var5) {
                  continue;
               }
            }

            var35 = var23;
            label204:
            if (!var5) {
               label202: {
                  if (var23 < 0) {
                     var16 = 0;

                     while (var16 < 9) {
                        var10000 = this;
                        if (var5) {
                           break label202;
                        }

                        label297: {
                           int var37 = this.p[var3][var16];
                           if (!var5) {
                              if (var37 != var8) {
                                 break label297;
                              }

                              var37 = (var2.getSlot(var16).getItem().isEmpty() ? 1 : 0);
                           }

                           if (!var5) {
                              if (var37 == 0) {
                                 break label297;
                              }

                              var37 = var16;
                           }

                           var23 = var37;
                           if (!var5) {
                              break;
                           }
                        }

                        var16++;
                        if (var5) {
                           break;
                        }
                     }

                     var35 = var23;
                     if (var5) {
                        break label204;
                     }

                     if (var23 < 0) {
                        var35 = var14;
                        if (var5) {
                           break label204;
                        }

                        if (var14 == 1) {
                           var23 = var13;
                        }
                     }
                  }

                  var10000 = this;
               }

               var35 = (var10000.Q ? 1 : 0);
            }

            if (!var5) {
               if (var35 != 0) {
                  var12 = this.k(var2, var9);
               }

               var35 = var23;
            }

            label169: {
               label168: {
                  if (!var5) {
                     if (var35 < 0) {
                        break label168;
                     }

                     var38 = var15;
                     if (var5) {
                        break label169;
                     }

                     var35 = var15[var23];
                  }

                  if (var35 >= this.e[var3][var8].getMaxStackSize()) {
                     var31 = var7;
                     break;
                  }
               }

               var38 = it.k(var15, var23, var12, (var22 != 0));
            }

            int[] var25 = var38;
            int[] var39 = var25;
            if (!var5) {
               if (var25[var4] == var15[var4]) {
                  return var7;
               }

               var39 = var25;
            }

            int var40 = var39[var4];
            if (!var5) {
               if (var40 == 0) {
                  return ItemStack.EMPTY;
               }

               if (var5) {
                  return var6.copyWithCount(var25[var4]);
               }

               var40 = (var6.isEmpty() ? 1 : 0);
            }

            return (var40 != 0 ? this.e[var3][var8] : var6).copyWithCount(var25[var4]);
         }

         return var31;
      }

      int var19 = var10000.j.f(var4);
      ItemStack var20 = var2.getSlot(var19).getItem();
      rg var10002 = this.j;
      String var42 = "stock:" + var19;
      int var10004 = (this.b(var20) ? 1 : 0);
      if (!var5) {
         var10004 = var10004 > 0 ? 1 : -1;
      }

      return this.J(var20, var10002.X(var42, var10004));
   }

   private ItemStack j(ItemStack var1, int var2, boolean var3) {
      boolean var4;
      int var5;
      int var6;
      boolean var10000 = iq.Mk;
      var5 = this.b(var1);
      var4 = var10000;
      var6 = (this.Q ? 1 : 0);
      label38:
      if (!var4) {
         if (!this.Q) {
            var6 = var5;
            if (var4) {
               break label38;
            }

            if (var5 >= 0) {
               var6 = (this.W[var5 / 10] ? 1 : 0);
               if (var4) {
                  break label38;
               }

               if (var6 != 0) {
                  return this.M(var1);
               }
            }
         }

         var6 = var2;
      }

      int var10001 = var5;
      if (!var4) {
         if (var5 < 0) {
            return ii.o(var6, -1, var3) ? this.M(var1) : var1;
         }

         var10001 = var5;
      }

      return ii.o(var6, var10001 / 10, var3) ? this.M(var1) : var1;
   }

   private int k(DispenserMenu var1, int var2) {
      int[] var4 = new int[9];
      boolean var3 = iq.Mk;
      int var5 = 0;

      int[] var10000;
      int var10001;
      while (true) {
         if (var5 < 9) {
            var10000 = var4;
            var10001 = var5;
            if (var3) {
               break;
            }

            var4[var5] = this.b(var1.getSlot(var5).getItem());
            var5++;
            if (!var3) {
               continue;
            }
         }

         var10000 = var4;
         var10001 = var2;
         break;
      }

      return rv.H(var10000, var10001, this.A);
   }

   private void X(Minecraft var1, DispenserMenu var2, int var3) {
      int var14 = 0;
      int var16 = 0;
      boolean var4 = iq.Mk;
      q var10000 = this;
      if (!var4) {
         if (this.W[var3]) {
            return;
         }

         var10000 = this;
      }

      int[] var11 = var10000.G;
      if (!var4) {
         if (var10000.G[var3] == 0) {
            return;
         }

         var11 = this.F;
      }

      int var10001 = var3;
      if (!var4) {
         if (var11[var3] == 0) {
            return;
         }

         var11 = this.G;
         var10001 = var3;
      }

      int var12 = var11[var10001];
      if (!var4) {
         if (var12 == this.F[var3]) {
            return;
         }

         var12 = -1;
      }

      int var5 = var12;
      int var6 = -1;
      int var7 = -1;
      int var8 = 0;
      int var9 = 0;

      label169: {
         while (true) {
            if (var9 < 9) {
               int var10 = this.b(var2.getSlot(var9).getItem());
               if (var4) {
                  break;
               }

               label193: {
                  label194: {
                     label161: {
                        var10000 = this;
                        if (!var4) {
                           if (this.p[var3][var9] == 0) {
                              var14 = var10;
                              if (var4) {
                                 break label161;
                              }

                              if (var10 > 0) {
                                 var14 = var10;
                                 var10001 = 10;
                                 if (var4) {
                                    break label194;
                                 }

                                 if (var10 / 10 == var3) {
                                    this.p[var3][var9] = var10 % 10;
                                 }
                              }
                           }

                           var10000 = this;
                        }

                        var14 = var10000.p[var3][var9];
                     }

                     if (var4) {
                        break label193;
                     }

                     var10001 = this.G[var3];
                  }

                  label149:
                  if (var14 == var10001) {
                     int var15 = var5;
                     if (!var4) {
                        if (var5 >= 0) {
                           var14 = (var2.getSlot(var9).getItem().isEmpty() ? 1 : 0);
                           if (var4) {
                              break label193;
                           }

                           if (var14 == 0) {
                              break label149;
                           }
                        }

                        var15 = var9;
                     }

                     var5 = var15;
                  }

                  var14 = var10;
               }

               if (!var4) {
                  if (var14 == var3 * 10 + this.F[var3]) {
                     var6 = var9;
                  }

                  var14 = (var2.getSlot(var9).getItem().isEmpty() ? 1 : 0);
               }

               label135: {
                  if (!var4) {
                     if (var14 == 0) {
                        break label135;
                     }

                     var14 = var9;
                  }

                  var7 = var14;
                  var8++;
               }

               var9++;
               if (!var4) {
                  continue;
               }
            }

            var16 = (this.Q ? 1 : 0);
            if (var4) {
               break label169;
            }

            if (this.Q) {
               var6 = this.k(var2, this.F[var3]);
            }
            break;
         }

         var16 = var5;
      }

      label123:
      if (!var4) {
         if (var16 < 0) {
            var16 = var8;
            if (var4) {
               break label123;
            }

            if (var8 == 1) {
               var5 = var7;
               this.p[var3][var5] = this.G[var3];
            }
         }

         var16 = var5;
      }

      if (!var4) {
         if (var16 < 0) {
            return;
         }

         var16 = var6;
      }

      if (!var4) {
         if (var16 < 0) {
            return;
         }

         var16 = var5;
      }

      if (!var4) {
         if (var16 == var6) {
            return;
         }

         var16 = this.b(var2.getSlot(var5).getItem());
      }

      label196: {
         label197: {
            var10001 = var3;
            if (!var4) {
               if (var16 == var3 * 10 + this.G[var3]) {
                  return;
               }

               var17 = var2.getSlot(var6);
               if (var4) {
                  break label197;
               }

               var16 = var17.getItem().getCount();
               var10001 = 1;
            }

            if (var16 != var10001) {
               return;
            }

            var10000 = this;
            if (var4 != false) {
               break label196;
            }

            var17 = this.J(var1).getOrDefault(var3 * 10 + this.G[var3], 0);
         }

         if ((Integer)var17 <= this.v.getOrDefault(var3 * 10 + this.G[var3], 0)) {
            return;
         }

         this.M[var3] = var5;
         this.D[var3] = var6;
         var10000 = this;
      }

      var10000.W[var3] = true;
   }

   public int x(Minecraft var1, int var2) {
      this.S(var1);
      return this.j.E("player:" + var2);
   }

   public void N(DispenserMenu var1, int var2) {
      int var10000 = (iq.Mk ? 1 : 0);
      int var4 = this.j.X("player:" + var2, -1);
      boolean var3 = (var10000 != 0);
      int var5 = 0;

      while (var5 < 9) {
         label40: {
            var10000 = (this.L ? 1 : 0);
            if (!var3) {
               if (this.L) {
                  var10000 = this.p[0][var5];
                  if (!var3) {
                     var10000 = var10000 == 2 ? 1 : 0;
                  }

                  int var10001 = var4;
                  if (!var3) {
                     var10001 = var4 == 2 ? 1 : 0;
                  }

                  if (var10000 != var10001) {
                     break label40;
                  }
               }

               var10000 = (var1.getSlot(this.j.f(var5)).getItem().isEmpty() ? 1 : 0);
            }

            if (var10000 != 0) {
               this.j.o("player:" + var2, var5);
               return;
            }
         }

         var5++;
         if (var3) {
            break;
         }
      }
   }

   public boolean x(Minecraft var1, DispenserMenu var2, int var3, int var4) {
      boolean var5 = iq.Mk;
      int var10000 = (this.Q ? 1 : 0);
      if (!var5) {
         if (this.Q) {
            if (var5) {
               return this.L;
            }

            if (!this.L) {
               if (var5 != false) {
                  return this.k;
               }

               if (!this.k) {
                  if (var5) {
                     return this.E;
                  }

                  label61:
                  if (!this.E) {
                     var10000 = (this.W[0] ? 1 : 0);
                     if (!var5) {
                        if (var10000 == 0) {
                           break label61;
                        }

                        var10000 = var4;
                     }

                     ItemStack var6 = var10000 == 36 ? var2.getCarried() : var1.player.getInventory().getItem(var4);
                     ItemStack var7 = var2.getSlot(var3).getItem();
                     var10000 = var7.getCount();
                     if (!var5) {
                        if (var10000 == 1) {
                           var10000 = var7.getMaxStackSize();
                           if (var5) {
                              return (var10000 != 0);
                           }

                           label41:
                           if (var10000 == 1) {
                              boolean var10 = ItemStack.matches(var7, var6);
                              if (!var5) {
                                 if (!var10) {
                                    break label41;
                                 }

                                 this.E(var1, var2);
                                 var10 = this.R.Q(38 + var3, var4);
                              }

                              return var10;
                           }
                        }

                        var10000 = 0;
                     }

                     return (var10000 != 0);
                  }
               }
            }
         }

         var10000 = ((0 != 0) ? 1 : 0);
      }

      return (var10000 != 0);
   }

   public int v(Minecraft var1, DispenserMenu var2, int var3, int var4) {
      boolean var5 = iq.Mk;
      q var10000 = this;
      if (!var5) {
         if (!this.L) {
            if (var5) {
               return this.j.f(var4);
            }

            label37:
            if (!this.k) {
               var10000 = this;
               if (!var5) {
                  if (this.E) {
                     break label37;
                  }

                  this.X(var1, var2, var3);
                  var10000 = this;
               }

               int var7 = (var10000.Q ? 1 : 0);
               if (!var5) {
                  if (var10000.Q) {
                     byte var8 = (byte)(this.W[var3] ? 1 : 0);
                     if (var5) {
                        return var8;
                     }

                     if (var8 != 0) {
                        this.E(var1, var2);
                     }
                  }

                  var7 = ii.V(var4, this.M[var3], this.D[var3], this.W[var3]);
               }

               return var7;
            }
         }

         this.S(var1);
         var10000 = this;
      }

      return var10000.j.f(var4);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
