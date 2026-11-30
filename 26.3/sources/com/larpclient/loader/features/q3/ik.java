package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import com.larpclient.kt;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.DispenserScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class ik {
   private static  ik c;
   private boolean k;
   private boolean I;
   private boolean J;
   private boolean n;
   private boolean M;
   private boolean h;
   private boolean x;
   public Item A = Items.APPLE;
   public Item v = Items.DIAMOND;
   public boolean W = true;
   private int K = -1;
   private int U = -1;
   private int d = -1;
   private DispenserMenu a;
   private BlockPos b;
   private final ItemStack[] l = new ItemStack[]{ItemStack.EMPTY, ItemStack.EMPTY};
   private final int[] R = new int[]{-1, -1};
   private ItemStack N = ItemStack.EMPTY;
   private ItemStack o = ItemStack.EMPTY;
   private int p;
   private ik.u r = ik.u.E;
   private long O;
   private long e;
   private static  String[] f;
   private static  String[] g;

   public static ik K() {
      return c;
   }

   public boolean F() {
      return this.k;
   }

   public boolean r() {
      return this.r != ik.u.E;
   }

   public int Y() {
      boolean var1 = iq.Mk;
      int var10000 = (((this.W ? 1 : 0) != 0) ? 1 : 0);
      if (!var1) {
         var10000 = this.W ? 1 : 2;
      }

      return var10000;
   }

   public ItemStack U(ItemStack var1) {
      boolean var10000 = iq.Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      ik var4 = this;
      if (!var2) {
         if (this.K < 0) {
            return var1;
         }

         var4 = this;
      }

      if (var4.r() && var3.player != null) {
         if (var2) {
            return var1;
         }

         if (var1 == var3.player.getInventory().getItem(this.K)) {
            return ItemStack.EMPTY;
         }
      }

      return var1;
   }

   public ItemStack q(Minecraft var1, AbstractContainerMenu var2, Slot var3) {
      boolean var4 = iq.Mk;
      ik var10000 = this;
      if (!var4) {
         if (this.r == ik.u.J) {
            return null;
         }

         var10000 = this;
      }

      if (var10000.r() && var2 == this.a && this.d()) {
         Slot var5 = var3;
         if (!var4) {
            if (var3.container == var1.player.getInventory()) {
               return var3.getContainerSlot() == this.K ? ItemStack.EMPTY : null;
            }

            var5 = var3;
         }

         if (!var4) {
            if (var5.index != this.U) {
               return null;
            }

            if (var4) {
               return this.N;
            }

            var5 = this.a.getSlot(this.U);
         }

         return var5 == var3 ? this.N : null;
      } else {
         return null;
      }
   }

   public String A(int var1) {
      boolean var2 = iq.Mk;
      ItemStack[] var10000 = this.l;
      if (!var2) {
         if (this.l[var1].isEmpty()) {
            return "ITEM " + (var1 + 1);
         }

         var10000 = this.l;
      }

      return var10000[var1].getHoverName().getString();
   }

   public boolean d() {
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      ik var3 = this;
      if (!var1) {
         if (!this.n) {
            return false;
         }

         var3 = this;
      }

      if (var3.a != null) {
         Minecraft var4 = var2;
         if (!var1) {
            if (var2.player == null) {
               return false;
            }

            var4 = var2;
         }

         if (var4.player.containerMenu == this.a) {
            return true;
         }
      }

      return false;
   }

   public void Q(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = (((this.r() ? 1 : 0) != 0) ? 1 : 0);
      if (!var2) {
         if (var10000 != 0 && this.r != ik.u.G) {
            return;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 < 1) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 <= 2) {
         int var10001 = var1;
         if (!var2) {
            var10001 = var1 == 1 ? 1 : 0;
         }

         this.W = (var10001 != 0);
      }
   }

   public void D(boolean var1) {
      this.k = var1;
   }

   private BlockPos f() {
      return i3.G().W(kt.i);
   }

   public void W(Minecraft var1, DispenserMenu var2, BlockPos var3) {
      if (!this.r() && var3 != null) {
         this.a = var2;
         this.b = var3.immutable();
         this.n = false;
      }
   }

   public boolean v(MenuType<?> var1, int var2) {
      boolean var10000 = iq.Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      var10000 = this.I;
      if (!var3) {
         label23:
         if (this.I && var1 == MenuType.GENERIC_3x3) {
            Minecraft var6 = var4;
            if (!var3) {
               if (var4.player == null) {
                  break label23;
               }

               this.a = new DispenserMenu(var2, var4.player.getInventory());
               var6 = var4;
            }

            var6.player.containerMenu = this.a;
            this.I = false;
            this.n = false;
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   static int[] b(List<ItemStack> var0) {
      List<ItemStack> var10000 = null;
      int var2 = -1;
      int var3 = -1;
      int var4 = 0;
      boolean var1 = iq.Mk;

      int var6;
      label74: {
         while (true) {
            if (var4 < 9) {
               var10000 = var0;
               if (var1) {
                  break;
               }

               label84: {
                  int var10001 = var4;
                  if (!var1) {
                     if (((ItemStack)var0.get(var4)).isEmpty()) {
                        break label84;
                     }

                     var10000 = var0;
                     var10001 = var4;
                  }

                  var6 = ((ItemStack)var10000.get(var10001)).getCount();
                  if (!var1) {
                     if (var6 != 1) {
                        return null;
                     }

                     var6 = var2;
                  }

                  if (!var1) {
                     if (var6 < 0) {
                        var2 = var4;
                        if (!var1) {
                           break label84;
                        }
                     }

                     var6 = var3;
                  }

                  if (!var1) {
                     if (var6 >= 0) {
                        return null;
                     }

                     var6 = var4;
                  }

                  var3 = var6;
                  if (var1) {
                     return null;
                  }
               }

               var4++;
               if (!var1) {
                  continue;
               }
            }

            var6 = var3;
            if (var1) {
               break label74;
            }

            if (var3 < 0) {
               return null;
            }

            var10000 = var0.get(var2);
            break;
         }

         var6 = (((ItemStack)var10000).is(((ItemStack)var0.get(var3)).getItem()) ? 1 : 0);
      }

      if (!var1) {
         if (var6 != 0) {
            return null;
         }

         var6 = 2;
      }

      int[] var7 = new int[var6];
      var7[0] = var2;
      var7[1] = var3;
      return var7;
   }

   public void u(int var1, List<ItemStack> var2, ItemStack var3) {
      boolean var4 = iq.Mk;
      if (this.a != null) {
         int var10000 = var1;
         DispenserMenu var10001 = this.a;
         if (!var4) {
            if (var1 != this.a.containerId) {
               return;
            }

            var10000 = var2.size();
            var10001 = this.a;
         }

         if (var10000 == var10001.slots.size()) {
            ik var7 = this;
            if (!var4) {
               this.n = true;
               if (this.r == ik.u.E) {
                  int[] var5 = b(var2);
                  if (var4) {
                     return;
                  }

                  if (var5 != null) {
                     int var6 = 0;

                     while (true) {
                        if (var6 < 2) {
                           this.R[var6] = var5[var6];
                           if (var4) {
                              break;
                           }

                           this.l[var6] = ((ItemStack)var2.get(var5[var6])).copy();
                           var6++;
                           if (!var4) {
                              continue;
                           }
                        }

                        this.A = this.l[0].getItem();
                        break;
                     }

                     this.v = this.l[1].getItem();
                  }
               }

               var7 = this;
            }

            var7.V(var2, var3);
            return;
         }
      }
   }

   public void S(int var1, int var2, ItemStack var3) {
      boolean var4 = iq.Mk;
      ik var10000 = this;
      if (!var4) {
         if (this.a == null) {
            return;
         }

         var10000 = this;
      }

      if (!var4) {
         if (!var10000.r()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.r != ik.u.J) {
         label142: {
            int var5 = var1;
            if (!var4) {
               if (var1 == this.a.containerId) {
                  break label142;
               }

               var5 = var1;
            }

            if (!var4) {
               if (var5 != 0) {
                  return;
               }

               var5 = var2;
            }

            if (var5 != 36 + this.K) {
               return;
            }
         }

         label112: {
            label143: {
               label110: {
                  ik.u var6 = this.r;
                  if (!var4) {
                     if (this.r == ik.u.H) {
                        break label110;
                     }

                     var10000 = this;
                     if (var4) {
                        break label112;
                     }

                     var6 = this.r;
                  }

                  if (var6 != ik.u.h) {
                     break label143;
                  }
               }

               int var8 = var2;
               if (!var4) {
                  if (var2 == this.U) {
                     this.h = this.r == ik.u.H ? var3.isEmpty() : ItemStack.matches(var3, this.N);
                  }

                  var8 = var2;
               }

               if (!var4) {
                  if (var8 == 36 + this.K) {
                     this.x = this.r == ik.u.H ? ItemStack.matches(var3, this.N) : var3.isEmpty();
                  }

                  var10000 = this;
                  if (var4) {
                     break label112;
                  }

                  var8 = (this.h ? 1 : 0);
               }

               if (var8 != 0) {
                  var10000 = this;
                  if (var4) {
                     break label112;
                  }

                  if (this.x) {
                     var10000 = this;
                     if (var4) {
                        break label112;
                     }

                     label98:
                     if (this.a.getCarried().isEmpty()) {
                        var10000 = this;
                        if (!var4) {
                           if (this.r == ik.u.H) {
                              boolean var10001 = ItemStack.matches(this.a.getSlot(this.d).getItem(), this.o);
                              if (!var4) {
                                 var10001 = !var10001;
                              }

                              this.G(var10001);
                              if (!var4) {
                                 break label98;
                              }
                           }

                           var10000 = this;
                        }

                        var10000.L();
                     }
                  }
               }
            }

            var10000 = this;
         }

         if (var10000.r == ik.u.G) {
            int var10 = var2;
            if (!var4) {
               if (var2 != this.d) {
                  return;
               }

               var10 = (ItemStack.matches(var3, this.o) ? 1 : 0);
            }

            if (var10 == 0) {
               this.O();
            }
         }
      }
   }

   public void G(int var1, ItemStack var2) {
      if (this.a != null && var1 == this.K) {
         this.S(this.a.containerId, 36 + var1, var2);
      }
   }

   private void G(boolean var1) {
      ik var10000;
      boolean var2 = iq.Mk;
      var10000 = this;
      label20:
      if (!var2) {
         this.r = ik.u.G;
         this.O = System.nanoTime() + 15000000000L;
         hh.Q(a(21293, -31469), "Trigger swap confirmed: " + this.o.getHoverName().getString());
         if (this.k) {
            var10000 = this;
            if (var2) {
               break label20;
            }

            if (this.Y() == this.p && !var1) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.O();
   }

   private void L() {
      this.r = ik.u.E;
      this.N = ItemStack.EMPTY;
      this.K = -1;
      this.o = ItemStack.EMPTY;
      hh.Q(a(21293, -31469), "Returned held item; dispenser ready");
   }

   private void V(List<ItemStack> var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      ik var10000 = this;
      if (!var3) {
         if (!this.r()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.r == ik.u.J) {
            return;
         }

         var10000 = this;
      }

      int var5 = var10000.K;
      if (!var3) {
         if (var10000.K < 0) {
            return;
         }

         var5 = (var2.isEmpty() ? 1 : 0);
      }

      if (!var3) {
         if (var5 == 0) {
            return;
         }

         var5 = 36 + this.K;
      }

      int var4 = var5;
      Object var6 = this;
      if (!var3) {
         label85:
         if (this.r == ik.u.H) {
            var6 = var1;
            if (!var3) {
               if (!((ItemStack)var1.get(this.U)).isEmpty()) {
                  break label85;
               }

               var6 = var1.get(var4);
            }

            if (ItemStack.matches((ItemStack)var6, this.N)) {
               boolean var10001 = ItemStack.matches((ItemStack)var1.get(this.d), this.o);
               if (!var3) {
                  var10001 = !var10001;
               }

               this.G(var10001);
               if (!var3) {
                  return;
               }
            }
         }

         var6 = this;
      }

      if (!var3) {
         if (((ik)var6).r == ik.u.H && ((ItemStack)var1.get(var4)).isEmpty()) {
            this.r = ik.u.E;
            this.K = -1;
            this.N = ItemStack.EMPTY;
            this.o = ItemStack.EMPTY;
            hh.Q("50/50", "Missed trigger: removal not accepted; no replay");
            if (!var3) {
               return;
            }
         }

         var6 = this;
      }

      if (!var3) {
         if (((ik)var6).r == ik.u.G && !ItemStack.matches((ItemStack)var1.get(this.d), this.o)) {
            this.O();
            if (!var3) {
               return;
            }
         }

         var6 = this;
      }

      if (!var3) {
         if (((ik)var6).r != ik.u.h) {
            return;
         }

         var6 = var1.get(this.U);
      }

      if (!var3) {
         if (!ItemStack.matches((ItemStack)var6, this.N)) {
            return;
         }

         var6 = var1.get(var4);
      }

      if (((ItemStack)var6).isEmpty()) {
         this.L();
      }
   }

   private void O() {
      boolean var1 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      if (!var1) {
         ik var10000;
         label19: {
            if (this.d()) {
               var10000 = this;
               if (var1) {
                  break label19;
               }

               if (this.a.getSlot(this.U).getItem().isEmpty() && ItemStack.matches(var2.player.getInventory().getItem(this.K), this.N)) {
                  this.r = ik.u.h;
                  this.O = System.nanoTime() + 15000000000L;
                  this.S(this.U, this.K);
                  return;
               }
            }

            var10000 = this;
         }

         var10000.H("return state changed");
      }
   }

   private void S(int var1, int var2) {
      this.h = this.x = false;
      Minecraft var3 = Minecraft.getInstance();
      this.J = true;

      try {
         var3.gameMode.handleContainerInput(this.a.containerId, var1, var2, ContainerInput.SWAP, var3.player);
      } finally {
         this.J = false;
      }
   }

   public int A(AbstractContainerMenu var1, int var2) {
      return this.J && var1 == this.a ? 32768 : var2;
   }

   public boolean B() {
      boolean var1 = iq.Mk;
      ik var10000 = this;
      if (!var1) {
         if (!this.r()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.J) {
            return false;
         }

         var10000 = this;
      }

      return var10000.r != ik.u.J;
   }

   public boolean b() {
      return this.r == ik.u.G;
   }

   public boolean e() {
      boolean var1 = iq.Mk;
      int var10000 = (this.B() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            Minecraft var2 = Minecraft.getInstance();
            var10000 = (this.b() ? 1 : 0);
            if (!var1) {
               if (var10000 != 0) {
                  HitResult var4 = var2.hitResult;
                  var10000 = (var4 instanceof BlockHitResult ? 1 : 0);
                  if (var1 != false) {
                     return var10000;
                  }

                  if (var10000 != 0) {
                     BlockHitResult var3 = (BlockHitResult)var4;
                     var10000 = (var2.level.getBlockState(var3.getBlockPos()).is(Blocks.LEVER) ? 1 : 0);
                     if (var1 != false) {
                        return var10000;
                     }

                     label34:
                     if (var10000 != 0) {
                        BlockPos var6 = this.b;
                        if (!var1) {
                           if (this.b == null) {
                              break label34;
                           }

                           var6 = var3.getBlockPos();
                        }

                        double var7;
                        var10000 = (var7 = var6.distSqr(this.b) - 9.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
                        if (var1 != false) {
                           return (var10000 != 0);
                        }

                        if (var10000 <= 0) {
                           return false;
                        }
                     }
                  }
               }

               var10000 = ((1 != 0) ? 1 : 0);
            }

            return var10000;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public boolean w(Minecraft var1, InteractionHand var2, BlockHitResult var3) {
      boolean var4 = iq.Mk;
      ik var10000 = this;
      if (!var4) {
         if (this.J) {
            return false;
         }

         var10000 = this;
      }

      if (!var4) {
         if (var10000.r()) {
            return this.r != ik.u.J;
         }

         var10000 = this;
      }

      boolean var5 = var10000.k;
      if (!var4) {
         if (var10000.k) {
            boolean var9 = this.d();
            if (var4) {
               return var9;
            }

            label64:
            if (var9 && var2 == InteractionHand.MAIN_HAND) {
               Minecraft var6 = var1;
               if (!var4) {
                  if (var1.level == null) {
                     break label64;
                  }

                  var6 = var1;
               }

               boolean var10 = var6.level.getBlockState(var3.getBlockPos()).is(Blocks.LEVER);
               if (var4) {
                  return var10;
               }

               if (var10) {
                  boolean var11 = (Boolean)var1.level.getBlockState(var3.getBlockPos()).getValue(LeverBlock.POWERED);
                  if (var4) {
                     return var11;
                  }

                  label54:
                  if (!var11) {
                     BlockPos var7 = this.b;
                     if (!var4) {
                        if (this.b == null) {
                           break label54;
                        }

                        var7 = var3.getBlockPos();
                     }

                     double var8;
                     int var12 = (var8 = var7.distSqr(this.b) - 9.0) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
                     if (var4 != false) {
                        return (var12 != 0);
                     }

                     if (var12 <= 0) {
                        this.j(var1);
                     }
                  }
               }
            }
         }

         var5 = false;
      }

      return var5;
   }

   public void H(BlockPos var1, BlockState var2) {


      BlockState var7 = null;
      Boolean var8 = null;
      boolean var9 = false;
      boolean var3 = iq.Mk;
      ik var10000 = this;
      if (!var3) {
         if (this.b == null) {
            return;
         }

         var10000 = this;
      }

      label92: {
         label97: {
            label98: {
               boolean var6 = var10000.b.equals(var1);
               if (!var3) {
                  if (!var6) {
                     return;
                  }

                  var7 = var2;
                  if (var3) {
                     break label98;
                  }

                  var6 = var2.hasProperty(DispenserBlock.TRIGGERED);
               }

               if (!var6) {
                  break label97;
               }

               var7 = var2;
            }

            var8 = (Boolean)var7.getValue(DispenserBlock.TRIGGERED);
            if (var3) {
               break label92;
            }

            if (var8) {
               var8 = true;
               break label92;
            }
         }

         var8 = false;
      }

      boolean var4;
      label71: {
         label100: {
            var4 = var8;
            var9 = var4;
            if (!var3) {
               if (!var4) {
                  break label100;
               }

               var9 = this.M;
            }

            if (var3) {
               break label71;
            }

            if (!var9) {
               var9 = true;
               break label71;
            }
         }

         var9 = false;
      }

      boolean var5 = var9;
      var10000 = this;
      if (!var3) {
         this.M = var4;
         if (!var5) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.k) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.d()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.r()) {
            return;
         }

         var10000 = this;
      }

      var10000.j(Minecraft.getInstance());
   }

   private void j(Minecraft var1) {
      ik var10 = null;
      NonNullList var6 = null;
      ik var8 = null;
      int var9 = 0;
      boolean var10000 = iq.Mk;
      NonNullList var3 = this.a.getItems();
      boolean var2 = var10000;
      ItemStack var5 = b(var3);
      if (!var2) {
         if (var5 == null) {
            return;
         }

         var5 = this.R;
      }

      int var10001;
      label86: {
         if (!var2) {
            if (((Object[])var5)[0] < 0) {
               return;
            }

            var6 = var3;
            var10001 = this.R[0];
            if (var2) {
               break label86;
            }

            var5 = (ItemStack)var3.get(var10001);
         }

         if (!ItemStack.matches(var5, this.l[0])) {
            return;
         }

         var6 = var3;
         var10001 = this.R[1];
      }

      label88: {
         var5 = (ItemStack)var6.get(var10001);
         if (!var2) {
            if (!ItemStack.matches(var5, this.l[1])) {
               return;
            }

            var8 = this;
            if (var2) {
               break label88;
            }

            var5 = this.a.getCarried();
         }

         if (!var5.isEmpty()) {
            return;
         }

         var8 = this;
      }

      var8.K = -1;
      int var4 = 0;

      label90: {
         while (true) {
            label53:
            if (var4 < 9) {
               var9 = (var1.player.getInventory().getItem(var4).isEmpty() ? 1 : 0);
               if (var2) {
                  break;
               }

               label50: {
                  if (!var2) {
                     if (var9 == 0) {
                        break label50;
                     }

                     var9 = var4;
                  }

                  if (var9 != var1.player.getInventory().getSelectedSlot()) {
                     this.K = var4;
                     if (!var2) {
                        break label53;
                     }
                  }
               }

               var4++;
               if (!var2) {
                  continue;
               }
            }

            var10 = this;
            if (var2) {
               break label90;
            }

            var9 = this.K;
            break;
         }

         if (var9 < 0) {
            return;
         }

         this.p = this.Y();
         this.d = this.R[this.p - 1];
         this.U = this.R[2 - this.p];
         this.o = ((ItemStack)var3.get(this.d)).copy();
         this.N = ((ItemStack)var3.get(this.U)).copy();
         this.r = ik.u.H;
         this.O = System.nanoTime() + 15000000000L;
         var10 = this;
      }

      var10.S(this.U, this.K);
   }

   private void H(String var1) {
      boolean var10001 = iq.Mk;
      this.r = ik.u.J;
      boolean var2 = var10001;
      this.k = false;
      this.K = -1;
      hh.Q(a(21293, -31469), "Stopped: " + var1 + "; held item remains real, no replay");
      Minecraft var3 = Minecraft.getInstance();
      Minecraft var10000 = var3;
      if (!var2) {
         if (var3.player == null) {
            return;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (var10000.player.containerMenu != this.a) {
            return;
         }

         var10000 = var3;
      }

      var10000.gui.setScreen(new DispenserScreen(this.a, var3.player.getInventory(), Component.literal("50/50 recovery")));
   }

   public void b(Minecraft param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 003: istore 2
      // 004: aload 1
      // 005: iload 2
      // 006: ifne 010
      // 009: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 00c: ifnull 016
      // 00f: aload 1
      // 010: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 013: ifnonnull 037
      // 016: aload 0
      // 017: aconst_null
      // 018: putfield com/larpclient/loader/features/q3/ik.a Lnet/minecraft/world/inventory/DispenserMenu;
      // 01b: aload 0
      // 01c: getstatic com/larpclient/loader/features/q3/ik$u.E Lcom/larpclient/loader/features/q3/ik$u;
      // 01f: putfield com/larpclient/loader/features/q3/ik.r Lcom/larpclient/loader/features/q3/ik$u;
      // 022: aload 0
      // 023: aload 0
      // 024: aload 0
      // 025: bipush 0
      // 026: dup_x1
      // 027: putfield com/larpclient/loader/features/q3/ik.M Z
      // 02a: dup_x1
      // 02b: putfield com/larpclient/loader/features/q3/ik.n Z
      // 02e: putfield com/larpclient/loader/features/q3/ik.I Z
      // 031: aload 0
      // 032: bipush -1
      // 033: putfield com/larpclient/loader/features/q3/ik.K I
      // 036: return
      // 037: aload 0
      // 038: iload 2
      // 039: ifne 066
      // 03c: getfield com/larpclient/loader/features/q3/ik.r Lcom/larpclient/loader/features/q3/ik$u;
      // 03f: getstatic com/larpclient/loader/features/q3/ik$u.J Lcom/larpclient/loader/features/q3/ik$u;
      // 042: if_acmpne 065
      // 045: aload 1
      // 046: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 049: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 04c: aload 0
      // 04d: getfield com/larpclient/loader/features/q3/ik.a Lnet/minecraft/world/inventory/DispenserMenu;
      // 050: if_acmpeq 064
      // 053: aload 0
      // 054: getstatic com/larpclient/loader/features/q3/ik$u.E Lcom/larpclient/loader/features/q3/ik$u;
      // 057: putfield com/larpclient/loader/features/q3/ik.r Lcom/larpclient/loader/features/q3/ik$u;
      // 05a: aload 0
      // 05b: aconst_null
      // 05c: putfield com/larpclient/loader/features/q3/ik.a Lnet/minecraft/world/inventory/DispenserMenu;
      // 05f: aload 0
      // 060: bipush 0
      // 061: putfield com/larpclient/loader/features/q3/ik.n Z
      // 064: return
      // 065: aload 0
      // 066: iload 2
      // 067: ifne 0de
      // 06a: invokevirtual com/larpclient/loader/features/q3/ik.r ()Z
      // 06d: ifeq 0dd
      // 070: aload 1
      // 071: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 074: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 077: aload 0
      // 078: getfield com/larpclient/loader/features/q3/ik.a Lnet/minecraft/world/inventory/DispenserMenu;
      // 07b: if_acmpeq 08c
      // 07e: aload 0
      // 07f: sipush 21289
      // 082: sipush 6178
      // 085: invokestatic com/larpclient/loader/features/q3/ik.a (II)Ljava/lang/String;
      // 088: invokevirtual com/larpclient/loader/features/q3/ik.H (Ljava/lang/String;)V
      // 08b: return
      // 08c: aload 0
      // 08d: invokevirtual com/larpclient/loader/features/q3/ik.b ()Z
      // 090: iload 2
      // 091: ifne 0cc
      // 094: ifeq 0c4
      // 097: aload 0
      // 098: iload 2
      // 099: ifne 0bd
      // 09c: getfield com/larpclient/loader/features/q3/ik.k Z
      // 09f: ifeq 0bc
      // 0a2: aload 0
      // 0a3: iload 2
      // 0a4: ifne 0bd
      // 0a7: invokevirtual com/larpclient/loader/features/q3/ik.Y ()I
      // 0aa: aload 0
      // 0ab: getfield com/larpclient/loader/features/q3/ik.p I
      // 0ae: if_icmpne 0bc
      // 0b1: invokestatic java/lang/System.nanoTime ()J
      // 0b4: aload 0
      // 0b5: getfield com/larpclient/loader/features/q3/ik.O J
      // 0b8: lcmp
      // 0b9: ifle 0dc
      // 0bc: aload 0
      // 0bd: invokevirtual com/larpclient/loader/features/q3/ik.O ()V
      // 0c0: iload 2
      // 0c1: ifeq 0dc
      // 0c4: invokestatic java/lang/System.nanoTime ()J
      // 0c7: aload 0
      // 0c8: getfield com/larpclient/loader/features/q3/ik.O J
      // 0cb: lcmp
      // 0cc: ifle 0dc
      // 0cf: aload 0
      // 0d0: sipush 21292
      // 0d3: sipush 15475
      // 0d6: invokestatic com/larpclient/loader/features/q3/ik.a (II)Ljava/lang/String;
      // 0d9: invokevirtual com/larpclient/loader/features/q3/ik.H (Ljava/lang/String;)V
      // 0dc: return
      // 0dd: aload 0
      // 0de: iload 2
      // 0df: ifne 101
      // 0e2: getfield com/larpclient/loader/features/q3/ik.a Lnet/minecraft/world/inventory/DispenserMenu;
      // 0e5: ifnull 100
      // 0e8: aload 1
      // 0e9: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0ec: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 0ef: aload 0
      // 0f0: getfield com/larpclient/loader/features/q3/ik.a Lnet/minecraft/world/inventory/DispenserMenu;
      // 0f3: if_acmpeq 100
      // 0f6: aload 0
      // 0f7: aconst_null
      // 0f8: putfield com/larpclient/loader/features/q3/ik.a Lnet/minecraft/world/inventory/DispenserMenu;
      // 0fb: aload 0
      // 0fc: bipush 0
      // 0fd: putfield com/larpclient/loader/features/q3/ik.n Z
      // 100: aload 0
      // 101: iload 2
      // 102: ifne 132
      // 105: getfield com/larpclient/loader/features/q3/ik.k Z
      // 108: ifne 131
      // 10b: aload 0
      // 10c: iload 2
      // 10d: ifne 12c
      // 110: invokevirtual com/larpclient/loader/features/q3/ik.d ()Z
      // 113: ifeq 12b
      // 116: aload 1
      // 117: iload 2
      // 118: ifne 125
      // 11b: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 11e: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 121: ifnonnull 12b
      // 124: aload 1
      // 125: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 128: invokevirtual net/minecraft/client/player/LocalPlayer.closeContainer ()V
      // 12b: aload 0
      // 12c: bipush 0
      // 12d: putfield com/larpclient/loader/features/q3/ik.I Z
      // 130: return
      // 131: aload 0
      // 132: iload 2
      // 133: ifne 13e
      // 136: invokevirtual com/larpclient/loader/features/q3/ik.d ()Z
      // 139: ifeq 13d
      // 13c: return
      // 13d: aload 0
      // 13e: getfield com/larpclient/loader/features/q3/ik.I Z
      // 141: iload 2
      // 142: ifne 150
      // 145: ifeq 153
      // 148: invokestatic java/lang/System.nanoTime ()J
      // 14b: aload 0
      // 14c: getfield com/larpclient/loader/features/q3/ik.O J
      // 14f: lcmp
      // 150: iflt 172
      // 153: aload 1
      // 154: iload 2
      // 155: ifne 162
      // 158: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 15b: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 15e: ifnonnull 172
      // 161: aload 1
      // 162: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 165: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 168: aload 1
      // 169: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 16c: getfield net/minecraft/client/player/LocalPlayer.inventoryMenu Lnet/minecraft/world/inventory/InventoryMenu;
      // 16f: if_acmpeq 173
      // 172: return
      // 173: invokestatic java/lang/System.nanoTime ()J
      // 176: aload 0
      // 177: getfield com/larpclient/loader/features/q3/ik.e J
      // 17a: lcmp
      // 17b: ifge 17f
      // 17e: return
      // 17f: aload 0
      // 180: aload 0
      // 181: invokevirtual com/larpclient/loader/features/q3/ik.f ()Lnet/minecraft/core/BlockPos;
      // 184: putfield com/larpclient/loader/features/q3/ik.b Lnet/minecraft/core/BlockPos;
      // 187: aload 0
      // 188: getfield com/larpclient/loader/features/q3/ik.b Lnet/minecraft/core/BlockPos;
      // 18b: ifnull 1a7
      // 18e: aload 1
      // 18f: iload 2
      // 190: ifne 1ce
      // 193: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 196: aload 0
      // 197: getfield com/larpclient/loader/features/q3/ik.b Lnet/minecraft/core/BlockPos;
      // 19a: invokestatic net/minecraft/world/phys/Vec3.atCenterOf (Lnet/minecraft/core/Vec3i;)Lnet/minecraft/world/phys/Vec3;
      // 19d: invokevirtual net/minecraft/client/player/LocalPlayer.distanceToSqr (Lnet/minecraft/world/phys/Vec3;)D
      // 1a0: ldc2_w 16.0
      // 1a3: dcmpl
      // 1a4: ifle 1a8
      // 1a7: return
      // 1a8: aload 0
      // 1a9: bipush 1
      // 1aa: putfield com/larpclient/loader/features/q3/ik.I Z
      // 1ad: aload 0
      // 1ae: bipush 0
      // 1af: putfield com/larpclient/loader/features/q3/ik.n Z
      // 1b2: aload 0
      // 1b3: invokestatic java/lang/System.nanoTime ()J
      // 1b6: ldc2_w 5000000000
      // 1b9: ladd
      // 1ba: putfield com/larpclient/loader/features/q3/ik.O J
      // 1bd: aload 0
      // 1be: invokestatic java/lang/System.nanoTime ()J
      // 1c1: ldc2_w 5000000000
      // 1c4: ladd
      // 1c5: putfield com/larpclient/loader/features/q3/ik.e J
      // 1c8: aload 0
      // 1c9: bipush 1
      // 1ca: putfield com/larpclient/loader/features/q3/ik.J Z
      // 1cd: aload 1
      // 1ce: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 1d1: aload 1
      // 1d2: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 1d5: getstatic net/minecraft/world/InteractionHand.MAIN_HAND Lnet/minecraft/world/InteractionHand;
      // 1d8: new net/minecraft/world/phys/BlockHitResult
      // 1db: dup
      // 1dc: aload 0
      // 1dd: getfield com/larpclient/loader/features/q3/ik.b Lnet/minecraft/core/BlockPos;
      // 1e0: invokestatic net/minecraft/world/phys/Vec3.atCenterOf (Lnet/minecraft/core/Vec3i;)Lnet/minecraft/world/phys/Vec3;
      // 1e3: getstatic net/minecraft/core/Direction.UP Lnet/minecraft/core/Direction;
      // 1e6: aload 0
      // 1e7: getfield com/larpclient/loader/features/q3/ik.b Lnet/minecraft/core/BlockPos;
      // 1ea: bipush 0
      // 1eb: invokespecial net/minecraft/world/phys/BlockHitResult.<init> (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/Direction;Lnet/minecraft/core/BlockPos;Z)V
      // 1ee: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.useItemOn (Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;
      // 1f1: pop
      // 1f2: aload 0
      // 1f3: bipush 0
      // 1f4: putfield com/larpclient/loader/features/q3/ik.J Z
      // 1f7: goto 202
      // 1fa: astore 3
      // 1fb: aload 0
      // 1fc: bipush 0
      // 1fd: putfield com/larpclient/loader/features/q3/ik.J Z
      // 200: aload 3
      // 201: athrow
      // 202: return
      // try (219 -> 236): 240 null
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum u {
      E(),
      H(),
      G(),
      h(),
      J();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
