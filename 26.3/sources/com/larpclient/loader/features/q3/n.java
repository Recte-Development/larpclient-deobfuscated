package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import com.larpclient.kt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.DispenserScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class n {
   private static  int[] h;
   private static final long S = 15000000000L;
   private static final double A = 64.0;
   private static  n y;
   private n.w j = ((n.w)null).h;
   private boolean t;
   private boolean N;
   private boolean T;
   private boolean R;
   private boolean n;
   private boolean J;
   private boolean p;
   private boolean G;
   private boolean e;
   private final int[] C = new int[9];
   private final boolean[] k = new boolean[9];
   private final ItemStack[] W = new ItemStack[9];
   private final List<ItemStack> P = new ArrayList<>();
   private DispenserMenu d;
   private BlockPos r;
   private BlockPos o;
   private long g;
   private long Y;
   private int K;
   private int X;
   private int I = -1;
   private int L = -1;
   private com.larpclient.loader.features.q3.n.p u;
   private boolean w;
   private int Q = -1;
   private String H;
   private long V;
   private final int[] a = new int[11];
   private static  String[] b;
   private static  String[] c;

   public static n y() {
      return y;
   }

   private n() {
      Arrays.fill(this.C, -1);
      Arrays.fill(this.a, -1);
   }

   public String V(Minecraft var1) {
      ItemStack var14 = null;
      MapId var15 = null;
      StringBuilder var16 = null;
      boolean var2 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return "Join a world before importing the hotbar.";
         }

         var10000 = var1;
      }

      if (var10000.player != null) {
         int[] var3 = new int[11];
         Arrays.fill(var3, -1);
         HashSet var4 = new HashSet();
         int var5 = 0;

         while (true) {
            if (var5 < h.length) {
               int var6 = h.length - 1 - var5;
               ItemStack var7 = var1.player.getInventory().getItem(var6);
               if (var2) {
                  break;
               }

               label71: {
                  label70: {
                     label88: {
                        var14 = var7;
                        if (!var2) {
                           if (var7 == null) {
                              break label88;
                           }

                           var14 = var7;
                        }

                        if (var2) {
                           break label70;
                        }

                        if (var14.is(Items.FILLED_MAP)) {
                           var14 = var7.get(DataComponents.MAP_ID);
                           break label70;
                        }
                     }

                     var15 = null;
                     break label71;
                  }

                  var15 = (MapId)var14;
               }

               MapId var8 = var15;
               if (var8 == null) {
                  return "Visible hotbar slot " + (var5 + 1) + " must hold a filled card map.";
               }

               if (!var4.add(var8.id())) {
                  return "Each hotbar slot needs a different card map.";
               }

               var3[h[var5]] = var8.id();
               var5++;
               if (!var2) {
                  continue;
               }
            }

            System.arraycopy(var3, 0, this.a, 0, var3.length);
            break;
         }

         StringBuilder var10 = new StringBuilder("Imported hotbar map mapping:");
         int[] var11 = h;
         int var12 = var11.length;
         int var13 = 0;

         while (true) {
            if (var13 < var12) {
               int var9 = var11[var13];
               if (var2) {
                  break;
               }

               Serializable var17;
               label45: {
                  var16 = var10;
                  int var10001 = 32;
                  if (!var2) {
                     var16 = var10.append(' ');
                     if (var9 == 1) {
                        var17 = "A";
                        break label45;
                     }

                     var10001 = var9;
                  }

                  var17 = var10001;
               }

               var16.append(var17).append("=map#").append(var3[var9]);
               var13++;
               if (!var2) {
                  continue;
               }
            }

            hh.Q("Blackjack FO", var10.toString());
            break;
         }

         return null;
      } else {
         return "Join a world before importing the hotbar.";
      }
   }

   public int[] l() {
      return (int[])this.a.clone();
   }

   public void Z(int[] var1) {
      boolean var2 = iq.Mk;
      int[] var10000 = this.a;
      if (!var2) {
         Arrays.fill(this.a, -1);
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      System.arraycopy(var10000, 0, this.a, 0, Math.min(var1.length, this.a.length));
   }

   public boolean Q() {
      int[] var2 = h;
      int var3 = var2.length;
      boolean var1 = iq.Mk;
      int var4 = 0;

      int var10000;
      while (true) {
         if (var4 < var3) {
            var10000 = var2[var4];
            if (var1) {
               break;
            }

            int var5 = var10000;
            if (!var1) {
               if (this.a[var5] < 0) {
                  return false;
               }

               var4++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = 1;
         break;
      }

      return (var10000 != 0);
   }

   public int Q(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 >= 1) {
            if (var2) {
               return var1;
            }

            if (var1 <= 10) {
               return this.a[var1];
            }
         }

         var10000 = -1;
      }

      return var10000;
   }

   public int M(int var1) {
      return j(this.a, var1);
   }

   static int j(int[] var0, int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         label51:
         if (var1 >= 0) {
            int[] var7 = var0;
            if (!var2) {
               if (var0 == null) {
                  break label51;
               }

               var7 = h;
            }

            int[] var3 = var7;
            int var4 = var3.length;
            int var5 = 0;

            while (true) {
               if (var5 < var4) {
                  var10000 = var3[var5];
                  if (var2) {
                     break;
                  }

                  int var6 = var10000;
                  if (!var2) {
                     if (var6 < var0.length) {
                        var10000 = var0[var6];
                        if (var2) {
                           return var10000;
                        }

                        if (var10000 == var1) {
                           return var6;
                        }
                     }

                     var5++;
                  }

                  if (!var2) {
                     continue;
                  }
               }

               var10000 = -1;
               break;
            }

            return var10000;
         }

         var10000 = -1;
      }

      return var10000;
   }

   public void r(boolean var1) {
      n var3;
      label21: {
         label20: {
            boolean var2 = iq.Mk;
            boolean var10000 = var1;
            if (!var2) {
               if (!var1) {
                  break label20;
               }

               var3 = this;
               if (var2) {
                  break label21;
               }

               var10000 = this.t;
            }

            if (!var10000) {
               this.Y = 0L;
               this.w = false;
            }
         }

         var3 = this;
      }

      var3.t = var1;
   }

   public boolean t() {
      return this.t;
   }

   public boolean w() {
      return this.j != ((n.w)null).h;
   }

   public int E() {
      boolean var1 = iq.Mk;
      byte var10000 = (byte)(this.t ? 1 : 0);
      if (!var1) {
         label22:
         if (this.t) {
            n.w var2 = this.j;
            if (!var1) {
               if (this.j == ((n.w)null).l) {
                  break label22;
               }

               if (var1) {
                  return this.I;
               }

               var2 = this.j;
            }

            if (var2 == ((n.w)null).h) {
               return this.O();
            }

            return this.I;
         }

         var10000 = -1;
      }

      return var10000;
   }

   public int z(int var1, ItemStack var2) {
      int var8 = 0;
      boolean var3 = iq.Mk;
      n.w var10000 = this.j;
      if (!var3) {
         if (this.j == ((n.w)null).h) {
            return 0;
         }

         var10000 = this.j;
      }

      if (var10000 != ((n.w)null).l) {
         ItemStack var5 = var2;
         if (!var3) {
            if (var2 == null) {
               return 0;
            }

            var5 = var2;
         }

         byte var6 = (byte)(var5.isEmpty() ? 1 : 0);
         if (!var3) {
            if (var6 != 0) {
               return 0;
            }

            var6 = 0;
         }

         int var4 = var6;

         while (true) {
            if (var4 < this.C.length) {
               label73: {
                  n var7 = this;
                  if (!var3) {
                     var8 = this.C[var4];
                     if (var3) {
                        break;
                     }

                     if (var8 != var1) {
                        break label73;
                     }

                     var7 = this;
                  }

                  ItemStack var9 = var7.W[var4];
                  if (!var3) {
                     if (var9 == null) {
                        break label73;
                     }

                     var9 = var2;
                  }

                  if (var3) {
                     return Math.min(var9.getCount(), this.W[var4].getCount());
                  }

                  if (ItemStack.isSameItemSameComponents(var9, this.W[var4])) {
                     return Math.min(var2.getCount(), this.W[var4].getCount());
                  }
               }

               var4++;
               if (!var3) {
                  continue;
               }
            }

            var8 = 0;
            break;
         }

         return var8;
      } else {
         return 0;
      }
   }

   public boolean l$Z() {
      boolean var1 = iq.Mk;
      n var10000 = this;
      if (!var1) {
         if (this.j == ((n.w)null).h) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.j == ((n.w)null).l) {
            return false;
         }

         var10000 = this;
      }

      return var1 ? var10000.R : !var10000.R;
   }

   public boolean x() {
      return this.R;
   }

   public boolean F() {
      return this.l$Z();
   }

   public boolean s(Minecraft var1) {
      boolean var10000 = iq.Mk;
      Screen var4 = var1.gui.screen();
      boolean var2 = var10000;
      Screen var5 = var4;
      if (!var2) {
         if (!(var4 instanceof DispenserScreen)) {
            return false;
         }

         var5 = var4;
      }

      DispenserScreen var3 = (DispenserScreen)var5;
      return var3.getMenu() == this.d;
   }

   public boolean W(Minecraft var1) {
      boolean var2 = iq.Mk;
      boolean var10000 = this.t;
      if (!var2) {
         label52:
         if (this.t && this.d != null) {
            Minecraft var5 = var1;
            if (!var2) {
               if (var1.player == null) {
                  break label52;
               }

               var5 = var1;
            }

            if (var5.player.containerMenu == this.d) {
               var10000 = this.d.getCarried().isEmpty();
               if (var2) {
                  return var10000;
               }

               label41:
               if (var10000) {
                  Minecraft var6 = var1;
                  if (!var2) {
                     if (var1.gui.screen() != null) {
                        break label41;
                     }

                     var6 = var1;
                  }

                  HitResult var4 = var6.hitResult;
                  var10000 = var4 instanceof BlockHitResult;
                  if (var2) {
                     return var10000;
                  }

                  label34:
                  if (var10000) {
                     BlockHitResult var3 = (BlockHitResult)var4;
                     if (!var2) {
                        if (!var3.getBlockPos().equals(this.n())) {
                           break label34;
                        }

                        var1.gui.setScreen(new DispenserScreen(this.d, var1.player.getInventory(), Component.translatable("container.dropper")));
                     }

                     return true;
                  }
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public int k(AbstractContainerMenu var1, int var2) {
      return this.R && var1 == this.d ? 32768 : var2;
   }

   public ItemStack D(ItemStack var1) {
      ItemStack var9 = null;
      boolean var10000 = iq.Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      n.w var8 = this.j;
      if (!var2) {
         if (this.j == ((n.w)null).h) {
            return var1;
         }

         var8 = this.j;
      }

      if (var8 != ((n.w)null).l && var3.player != null) {
         int[] var4 = this.C;
         int var5 = var4.length;
         int var6 = 0;

         while (true) {
            if (var6 < var5) {
               int var7 = var4[var6];
               if (!var2) {
                  if (var7 >= 0) {
                     var9 = var1;
                     if (var2) {
                        break;
                     }

                     if (var1 == var3.player.getInventory().getItem(var7)) {
                        var9 = ItemStack.EMPTY;
                        break;
                     }
                  }

                  var6++;
               }

               if (!var2) {
                  continue;
               }
            }

            return var1;
         }

         return var9;
      } else {
         return var1;
      }
   }

   public ItemStack t(Minecraft var1, AbstractContainerMenu var2, Slot var3) {
      boolean var4 = iq.Mk;
      n var10000 = this;
      if (!var4) {
         if (this.j == ((n.w)null).h) {
            return null;
         }

         var10000 = this;
      }

      if (var10000.j != ((n.w)null).l && var2 == this.d && var1.player != null) {
         Slot var9 = var3;
         if (!var4) {
            if (var3.container == var1.player.getInventory()) {
               int[] var5 = this.C;
               int var6 = var5.length;
               int var7 = 0;

               while (var7 < var6) {
                  int var8 = var5[var7];
                  if (!var4) {
                     if (var8 == var3.getContainerSlot()) {
                        return ItemStack.EMPTY;
                     }

                     var7++;
                  }

                  if (var4) {
                     break;
                  }
               }

               return null;
            }

            var9 = var3;
         }

         if (!var4) {
            if (var9.index < 0) {
               return null;
            }

            var9 = var3;
         }

         if (var9.index < 9) {
            if (var4) {
               return this.W[var3.index];
            }

            if (this.W[var3.index] != null) {
               return this.W[var3.index];
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private BlockPos n$BlockPos() {
      return i3.G().W(kt.J);
   }

   public void w(BlockPos var1) {
      boolean var2 = iq.Mk;
      n var10000 = this;
      if (!var2) {
         if (this.R) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.t) {
            return;
         }

         var10000 = this;
      }

      if (var10000.j == ((n.w)null).h && var1.equals(this.n())) {
         this.r = var1;
         this.T = true;
         this.N = false;
         this.g = System.nanoTime() + 3000000000L;
      }
   }

   public void q(AbstractContainerMenu var1) {
      boolean var2 = iq.Mk;
      AbstractContainerMenu var10000 = var1;
      if (!var2) {
         if (!(var1 instanceof DispenserMenu)) {
            return;
         }

         var10000 = var1;
      }

      DispenserMenu var3 = (DispenserMenu)var10000;
      if (!var2) {
         i3 var4 = i3.G();
         if (!var2) {
            if (!this.T) {
               i3 var5 = var4;
               if (!var2) {
                  if (var4.b() != kt.J) {
                     return;
                  }

                  var5 = var4;
               }

               if (var5.Z() != var3.containerId) {
                  return;
               }
            }

            this.d = var3;
            this.P.clear();
            this.T = this.N = this.n = false;
         }
      }
   }

   public boolean N(AbstractContainerMenu var1) {
      boolean var2 = iq.Mk;
      n var10000 = this;
      if (!var2) {
         if (!this.t) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.j != ((n.w)null).l && var1 == this.d) {
         boolean var3 = this.d.getCarried().isEmpty();
         if (var2) {
            return var3;
         }

         if (var3) {
            return true;
         }
      }

      return false;
   }

   public boolean X(MenuType<?> var1, int var2) {
      boolean var10000 = iq.Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      var10000 = this.T;
      if (!var3) {
         if (!this.T) {
            if (var3) {
               return this.N;
            }

            label26:
            if (this.N && var1 == MenuType.GENERIC_3x3) {
               Minecraft var6 = var4;
               if (!var3) {
                  if (var4.player == null) {
                     break label26;
                  }

                  this.d = new DispenserMenu(var2, var4.player.getInventory());
                  var6 = var4;
               }

               var6.player.containerMenu = this.d;
               this.N = this.n = false;
               return true;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public void N(int var1, List<ItemStack> var2, ItemStack var3) {
      boolean var4 = iq.Mk;
      if (this.d != null) {
         List var7;
         label42: {
            int var10000 = var1;
            if (!var4) {
               if (var1 != this.d.containerId) {
                  return;
               }

               var7 = var2;
               if (var4) {
                  break label42;
               }

               var10000 = var2.size();
            }

            if (var10000 != this.d.slots.size()) {
               return;
            }

            this.P.clear();
            var7 = var2;
         }

         Iterator var5 = var7.iterator();

         while (true) {
            if (var5.hasNext()) {
               ItemStack var6 = (ItemStack)var5.next();
               if (var4) {
                  break;
               }

               this.P.add(var6.copy());
               if (!var4) {
                  continue;
               }
            }

            this.n = true;
            this.i(var3);
            break;
         }
      }
   }

   public void H(int var1, int var2, ItemStack var3) {
      int var5 = 0;
      int var6 = 0;
      boolean var4 = iq.Mk;
      n var10000 = this;
      if (!var4) {
         if (this.d == null) {
            return;
         }

         var10000 = this;
      }

      if (!var4) {
         if (var10000.P.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.j != ((n.w)null).l) {
         label74: {
            var5 = var1;
            label57:
            if (!var4) {
               if (var1 == this.d.containerId) {
                  var5 = var2;
                  if (var4) {
                     break label57;
                  }

                  if (var2 >= 0) {
                     var5 = var2;
                     if (var4) {
                        break label57;
                     }

                     if (var2 < this.P.size()) {
                        this.P.set(var2, var3.copy());
                        if (!var4) {
                           break label74;
                        }
                     }
                  }
               }

               var5 = var1;
            }

            label75: {
               if (!var4) {
                  if (var5 != 0) {
                     return;
                  }

                  var6 = var2;
                  if (var4) {
                     break label75;
                  }

                  var5 = Y(var2);
               }

               if (var5 < 0) {
                  return;
               }

               var6 = var2;
            }

            if (var6 >= this.P.size()) {
               return;
            }

            this.P.set(var2, var3.copy());
            if (var4) {
               return;
            }
         }

         this.i(this.d.getCarried());
      }
   }

   public void i(int var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      n var10000 = this;
      if (!var3) {
         if (this.d == null) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.P.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.j != ((n.w)null).l) {
         int var4 = var1;
         if (!var3) {
            if (var1 < 0) {
               return;
            }

            var4 = var1;
         }

         if (var4 < 36) {
            this.P.set(k(var1), var2.copy());
            this.i(this.d.getCarried());
            return;
         }
      }
   }

   private static int k(int var0) {
      boolean var1 = iq.Mk;
      int var10000 = var0;
      if (!var1) {
         var10000 = var0 < 9 ? 36 + var0 : var0;
      }

      return var10000;
   }

   static int X(int var0) {
      int var2 = 0;
      boolean var1 = iq.Mk;

      int var10000;
      while (true) {
         if (var2 < h.length) {
            var10000 = h[var2];
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000 == var0) {
               return var2;
            }

            var2++;
            if (!var1) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   static boolean H(int var0, boolean var1, int var2, int var3) {
      boolean var4 = iq.Mk;
      int var10000 = (var1 ? 1 : 0);
      if (!var4) {
         if (var1 != false) {
            return false;
         }

         if (var4) {
            return var0 > 21;
         }

         var10000 = var0 + var2;
      }

      if (var10000 <= 21) {
         return false;
      } else {
         return (boolean)(var4 ? (var0 != 0) : var0 + var3 > 21);
      }
   }

   static int Y(int var0) {
      boolean var1 = iq.Mk;
      int var10000 = var0;
      if (!var1) {
         if (var0 < 9) {
            return -1;
         }

         var10000 = var0;
      }

      if (var1) {
         return var10000;
      } else {
         return var10000 < 45 ? var0 : -1;
      }
   }

   private boolean G(boolean var1) {
      boolean var2 = iq.Mk;
      int var10000 = this.P.size();
      if (!var2) {
         if (var10000 < 45) {
            return false;
         }

         var10000 = 0;
      }

      int var3 = var10000;

      while (var3 < 9) {
         label79: {
            Object var5 = this;
            if (!var2) {
               int var6 = this.C[var3];
               if (var2) {
                  return (var6 != 0);
               }

               if (var6 < 0) {
                  break label79;
               }

               var5 = this.P.get(var3);
            }

            boolean var7 = ItemStack.matches((ItemStack)var5, var1 ? ItemStack.EMPTY : this.W[var3]);
            if (var2) {
               return var7;
            }

            if (!var7) {
               return false;
            }

            ItemStack var4 = this.P.get(k(this.C[var3]));
            var7 = var1;
            if (!var2) {
               if (var1) {
                  if (!ItemStack.matches(var4, this.W[var3])) {
                     return false;
                  }
                  break label79;
               }

               var7 = var4.isEmpty();
            }

            if (var2) {
               return var7;
            }

            if (!var7) {
               return false;
            }
         }

         var3++;
         if (var2) {
            break;
         }
      }

      return true;
   }

   private boolean S() {
      boolean var1 = iq.Mk;
      int var10000 = this.P.size();
      if (!var1) {
         if (var10000 < 9) {
            return false;
         }

         var10000 = 0;
      }

      int var2 = var10000;

      while (true) {
         if (var2 < 9) {
            label61: {
               n var3 = this;
               if (!var1) {
                  var10000 = this.C[var2];
                  if (var1) {
                     break;
                  }

                  if (var10000 >= 0) {
                     break label61;
                  }

                  var3 = this;
               }

               ItemStack[] var5 = var3.W;
               int var10001 = var2;
               if (!var1) {
                  if (var3.W[var2] == null) {
                     break label61;
                  }

                  var5 = this.W;
                  var10001 = var2;
               }

               ItemStack var6 = var5[var10001];
               if (!var1) {
                  if (var6.isEmpty()) {
                     break label61;
                  }

                  var6 = this.P.get(var2);
               }

               boolean var7 = ItemStack.matches(var6, this.W[var2]);
               if (var1) {
                  return var7;
               }

               if (!var7) {
                  return true;
               }
            }

            var2++;
            if (!var1) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return (var10000 != 0);
   }

   private void i(ItemStack var1) {
      boolean var2 = iq.Mk;
      if (var1.isEmpty()) {
         n var10000;
         var10000 = this;
         label110:
         if (!var2) {
            if (this.j == ((n.w)null).x) {
               var10000 = this;
               if (var2) {
                  break label110;
               }

               if (this.G(true)) {
                  label104: {
                     this.j = ((n.w)null).g;
                     if (!var2) {
                        label101: {
                           if (!this.S()) {
                              var10000 = this;
                              if (var2) {
                                 break label101;
                              }

                              if (!this.G) {
                                 var10000 = this;
                                 if (var2) {
                                    break label101;
                                 }

                                 if (this.t && ru.W().Y() == this.e) {
                                    break label104;
                                 }
                              }
                           }

                           var10000 = this;
                        }

                        var10000.R();
                     }

                     if (!var2) {
                        return;
                     }
                  }

                  hh.Q("Blackjack FO", (this.e ? "Dealer" : "Player") + " draw ready");
                  if (!var2) {
                     return;
                  }
               }
            }

            var10000 = this;
         }

         label83:
         if (!var2) {
            label81:
            if (var10000.j == ((n.w)null).g) {
               var10000 = this;
               label79:
               if (!var2) {
                  if (!this.S()) {
                     var10000 = this;
                     if (var2) {
                        break label79;
                     }

                     if (!this.G) {
                        var10000 = this;
                        if (var2) {
                           break label83;
                        }

                        if (this.G(true)) {
                           break label81;
                        }
                     }
                  }

                  var10000 = this;
               }

               var10000.R();
               if (!var2) {
                  return;
               }
            }

            var10000 = this;
         }

         label117: {
            boolean var10001;
            label118: {
               if (!var2) {
                  if (var10000.j != ((n.w)null).L) {
                     return;
                  }

                  var10000 = this;
                  var10001 = false;
                  if (var2) {
                     break label118;
                  }

                  this.P(false);
                  var10000 = this;
               }

               if (var10000.j != ((n.w)null).L) {
                  return;
               }

               var10000 = this;
               if (var2) {
                  break label117;
               }

               var10001 = false;
            }

            if (!var10000.G(var10001)) {
               return;
            }

            this.j = ((n.w)null).h;
            this.G = false;
            var10000 = this;
         }

         Arrays.fill(var10000.C, -1);
         hh.Q("Blackjack FO", "Other cards returned after dispenser draw");
      }
   }

   static int W(boolean var0, boolean var1, boolean var2, boolean var3) {
      boolean var4;
      byte var10000;
      var4 = iq.Mk;
      var10000 = (byte)(var0 ? 1 : 0);
      label31:
      if (!var4) {
         if (var0 != false) {
            var10000 = (byte)(var3 ? 1 : 0);
            if (var4) {
               break label31;
            }

            if (var3 != false) {
               return 0;
            }
         }

         var10000 = (byte)(var1 ? 1 : 0);
      }

      if (!var4) {
         if (var10000 != 0) {
            if (var4) {
               return var2;
            }

            if (var2 != false) {
               return 1;
            }
         }

         var10000 = -1;
      }

      return var10000;
   }

   static boolean L(int var0, boolean var1) {
      boolean var2 = iq.Mk;
      int var10000 = var0;
      if (!var2) {
         if (var0 != 1) {
            return false;
         }

         var10000 = (var1 ? 1 : 0);
      }

      return (boolean)(var2 ? (var10000 != 0) : var10000 == (false ? 1 : 0));
   }

   static boolean w(boolean var0, boolean var1, long var2, long var4) {
      boolean var6 = iq.Mk;
      byte var10000 = (byte)(var0 ? 1 : 0);
      if (!var6) {
         if (var0 != false) {
            return false;
         }

         var10000 = (byte)(var1 ? 1 : 0);
      }

      if (!var6) {
         if (var10000 != 0) {
            return false;
         }

         long var7;
         var10000 = (byte)((var7 = var2 - var4) == 0L ? 0 : (var7 < 0L ? -1 : 1));
      }

      return (boolean)(var6 ? (var10000 != 0) : var10000 >= 0);
   }

   private int l(int var1) {
      boolean var2 = iq.Mk;
      Object var10000 = this;
      if (!var2) {
         if (this.P.size() < 45) {
            return -1;
         }

         var10000 = this.P.get(var1);
      }

      ItemStack var3 = (ItemStack)var10000;
      ItemStack var4 = this.P.get(k(this.C[var1]));
      return W(ItemStack.matches(var3, this.W[var1]), var3.isEmpty(), ItemStack.matches(var4, this.W[var1]), var4.isEmpty());
   }

   public void N(BlockPos var1, BlockState var2) {


      BlockState var11 = null;
      BlockPos var8 = null;
      boolean var3 = iq.Mk;
      if (this.r != null) {
         boolean var10000 = var2.getBlock() instanceof LeverBlock;
         if (!var3) {
            label115: {
               if (var10000) {
                  var8 = var1;
                  if (var3) {
                     break label115;
                  }

                  if (var1.distSqr(this.r) <= 9.0) {
                     boolean var4;
                     label75: {
                        label74: {
                           label122: {
                              var4 = (Boolean)var2.getValue(LeverBlock.POWERED);
                              var10000 = var4;
                              if (!var3) {
                                 if (!var4) {
                                    break label122;
                                 }

                                 var10000 = var1.equals(this.o);
                              }

                              if (var3) {
                                 break label75;
                              }

                              if (!var10000) {
                                 break label74;
                              }

                              var10000 = this.p;
                              if (var3) {
                                 break label75;
                              }

                              if (!this.p) {
                                 break label74;
                              }
                           }

                           var10000 = false;
                           break label75;
                        }

                        var10000 = true;
                     }

                     boolean var5 = var10000;
                     n var10 = this;
                     if (!var3) {
                        this.o = var1.immutable();
                        this.p = var4;
                        if (!var5) {
                           return;
                        }

                        var10 = this;
                     }

                     var10.o("lever");
                     return;
                  }
               }

               var8 = this.r;
            }

            var10000 = var8.equals(var1);
         }

         label109: {
            label123: {
               label124: {
                  if (!var3) {
                     if (!var10000) {
                        return;
                     }

                     var11 = var2;
                     if (var3) {
                        break label124;
                     }

                     var10000 = var2.getBlock() instanceof DispenserBlock;
                  }

                  if (!var10000) {
                     break label123;
                  }

                  var11 = var2;
               }

               var10000 = (Boolean)var11.getValue(DispenserBlock.TRIGGERED);
               if (var3) {
                  break label109;
               }

               if (var10000) {
                  var10000 = true;
                  break label109;
               }
            }

            var10000 = false;
         }

         boolean var6;
         label93: {
            label126: {
               var6 = var10000;
               var10000 = var6;
               if (!var3) {
                  if (!var6) {
                     break label126;
                  }

                  var10000 = this.J;
               }

               if (var3) {
                  break label93;
               }

               if (!var10000) {
                  var10000 = true;
                  break label93;
               }
            }

            var10000 = false;
         }

         boolean var7 = var10000;
         n var14 = this;
         if (!var3) {
            this.J = var6;
            if (!var7) {
               return;
            }

            var14 = (this ? 1 : 0);
         }

         var14.o("dispenser");
      }
   }

   private void o(String var1) {
      com.larpclient.loader.features.q3.ru var10 = null;
      n var9 = null;
      boolean var2 = iq.Mk;
      int var10000 = (this.t ? 1 : 0);
      if (!var2) {
         if (!this.t) {
            return;
         }

         long var11;
         var10000 = (var11 = System.nanoTime() - this.V) == 0L ? 0 : (var11 < 0L ? -1 : 1);
      }

      if (var10000 >= 0) {
         label65: {
            n var6 = this;
            if (!var2) {
               if (this.j != ((n.w)null).h) {
                  var10000 = -1;
                  break label65;
               }

               var6 = this;
            }

            var10000 = var6.O();
         }

         label59: {
            label58: {
               int var3 = var10000;
               var10000 = var3;
               if (!var2) {
                  if (var3 <= 0) {
                     break label58;
                  }

                  var9 = this;
                  if (var2) {
                     break label59;
                  }

                  var10000 = (this.x(var3) ? 1 : 0);
               }

               if (var10000 != 0) {
                  this.w = true;
                  ru var4 = ru.W();
                  this.Q = var4.d();
                  this.H = var4.n$String();
                  hh.Q(
                     "Blackjack FO",
                     "Started rigging "
                        + var3
                        + " for "
                        + (var4.Y() ? "dealer" : "player")
                        + " on "
                        + var1
                        + ": player="
                        + var4.v()
                        + " dealer="
                        + var4.O()
                  );
                  if (!var2) {
                     return;
                  }
               }
            }

            var9 = this;
         }

         if (var9.j == ((n.w)null).h) {
            var10 = ru.W();
            label44:
            if (!var2) {
               if (!var10.Y()) {
                  var10 = ru.W();
                  if (var2) {
                     break label44;
                  }

                  if (var10.v() < 12) {
                     return;
                  }
               }

               var10 = ru.W();
            }

            ru var5 = var10;
            hh.Q(
               "Blackjack FO",
               (var5.Y() ? "Dealer" : "Player")
                  + " draw unforced on "
                  + var1
                  + ": transfer="
                  + this.j
                  + " connected="
                  + this.n
                  + " slots="
                  + this.P.size()
                  + " cards="
                  + var5.d()
                  + " pending="
                  + var5.a()
                  + " player="
                  + var5.v()
                  + " dealer="
                  + var5.O()
            );
         }
      }
   }

   private int O() {
      com.larpclient.loader.features.q3.ru var8 = null;
      com.larpclient.loader.features.q3.ru var14 = null;
      MapId var12 = null;
      boolean var1 = iq.Mk;
      n var10000 = this;
      if (!var1) {
         label128:
         if (this.n) {
            int var10 = this.P.size();
            if (!var1) {
               if (var10 < 45) {
                  break label128;
               }

               var10 = 11;
            }

            boolean[] var2 = new boolean[var10];
            int var3 = 0;
            int var4 = 0;

            while (var4 < h.length) {
               label114: {
                  ItemStack var5 = this.P.get(var4);
                  Object var11 = var5;
                  if (!var1) {
                     if (!var5.is(Items.FILLED_MAP)) {
                        var12 = null;
                        break label114;
                     }

                     var11 = var5.get(DataComponents.MAP_ID);
                  }

                  var12 = (MapId)var11;
               }

               MapId var6 = var12;
               int var7 = this.Q() ? (var6 == null ? -1 : this.M(var6.id())) : h[var4];
               label107:
               if (!var1) {
                  if (var7 >= 1 && var7 <= 10) {
                     var2[var7] = var6 != null;
                     if (var1) {
                        break label107;
                     }

                     if (var2[var7]) {
                        var3 |= 1 << var7;
                     }
                  }

                  var4++;
               }

               if (var1) {
                  break;
               }
            }

            label95: {
               label94: {
                  label137: {
                     var8 = ru.W();
                     int var13 = (this.w ? 1 : 0);
                     if (!var1) {
                        if (!this.w) {
                           break label95;
                        }

                        var14 = var8;
                        if (var1) {
                           break label137;
                        }

                        var13 = var8.d();
                     }

                     if (var13 != this.Q) {
                        break label94;
                     }

                     var14 = var8;
                  }

                  if (var14.n$String().equals(this.H)) {
                     break label95;
                  }
               }

               this.w = false;
            }

            com.larpclient.loader.features.q3.n.p var9 = new com.larpclient.loader.features.q3.n.p(
               var8.n(), var8.v(), var8.O(), var8.E(), var8.J(), var8.d(), var8.a(), var3
            );
            boolean var15 = var9.equals(this.u);
            if (!var1) {
               if (!var15) {
                  int var18;
                  label74: {
                     this.u = var9;
                     ru var10001 = var8;
                     if (!var1) {
                        if (var8.Y()) {
                           var18 = var8.H(var2);
                           break label74;
                        }

                        var10001 = var8;
                     }

                     var18 = var10001.L(var2);
                  }

                  this.L = var18;
               }

               if (var1) {
                  return this.L;
               }

               var15 = this.w;
            }

            if (var15) {
               return -1;
            }

            return this.L;
         }

         this.u = null;
         var10000 = this;
      }

      var10000.L = -1;
      return -1;
   }

   public void q(BlockPos var1) {
      boolean var2 = iq.Mk;
      n var10000 = this;
      if (!var2) {
         if (this.r == null) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.r.equals(var1)) {
            return;
         }

         var10000 = this;
      }

      label48: {
         label39:
         if (!var2) {
            if (var10000.j != ((n.w)null).x) {
               var10000 = this;
               if (var2) {
                  break label39;
               }

               if (this.j != ((n.w)null).g) {
                  return;
               }
            }

            var10000 = this;
            if (var2) {
               break label48;
            }

            this.G = true;
            var10000 = this;
         }

         if (var10000.j != ((n.w)null).g) {
            return;
         }

         var10000 = this;
      }

      var10000.R();
   }

   public void s(BlockPos var1) {
      boolean var2 = iq.Mk;
      n var10000 = this;
      if (!var2) {
         if (!this.t) {
            return;
         }

         var10000 = this;
      }

      BlockPos var3 = var10000.r;
      if (!var2) {
         if (var10000.r == null) {
            return;
         }

         var3 = var1;
      }

      if (var3.distSqr(this.r) <= 9.0) {
         this.V = System.nanoTime() + 2000000000L;
      }
   }

   static int[] t(int[] var0, boolean[] var1, boolean[] var2, int var3, int var4) {
      boolean[] var16 = null;
      boolean var5 = iq.Mk;
      int var10000 = var0.length;
      if (!var5) {
         if (var10000 != 9) {
            return null;
         }

         var10000 = var1.length;
      }

      if (!var5) {
         if (var10000 != 9) {
            return null;
         }

         var10000 = var2.length;
      }

      if (!var5) {
         if (var10000 != 36) {
            return null;
         }

         var10000 = var3;
      }

      if (!var5) {
         if (var10000 < 0) {
            return null;
         }

         var10000 = var3;
      }

      if (!var5) {
         if (var10000 >= 9) {
            return null;
         }

         var10000 = -1;
      }

      int var6 = var10000;
      int var7 = 0;

      while (true) {
         if (var7 < 9) {
            var10000 = (var1[var7] ? 1 : 0);
            if (var5) {
               break;
            }

            label186: {
               if (!var5) {
                  if (var10000 == 0) {
                     break label186;
                  }

                  var10000 = var0[var7];
               }

               if (!var5) {
                  if (var10000 != var4) {
                     break label186;
                  }

                  var10000 = var6;
               }

               if (!var5) {
                  if (var10000 >= 0) {
                     return null;
                  }

                  var10000 = var7;
               }

               var6 = var10000;
            }

            var7++;
            if (!var5) {
               continue;
            }
         }

         var10000 = var6;
         break;
      }

      if (!var5) {
         if (var10000 < 0) {
            return null;
         }

         var10000 = ((9 != 0) ? 1 : 0);
      }

      int[] var12 = new int[var10000];
      Arrays.fill(var12, -1);
      var12[var6] = -2;
      boolean[] var8 = (boolean[])var2.clone();
      var8[var3] = true;
      int var9 = 0;

      while (var9 < 9) {
         label188: {
            var10000 = (var1[var9] ? 1 : 0);
            if (!var5) {
               if (var10000 == 0) {
                  break label188;
               }

               var10000 = var9;
            }

            if (!var5) {
               if (var10000 == var6) {
                  break label188;
               }

               var10000 = -1;
            }

            int var10 = var10000;
            int var11 = 0;

            int var10001;
            label125: {
               while (true) {
                  label122:
                  if (var11 < 9) {
                     var16 = var8;
                     if (var5) {
                        break;
                     }

                     label119: {
                        var10000 = (var8[var11] ? 1 : 0);
                        if (!var5) {
                           if (var10000 != 0) {
                              break label119;
                           }

                           var10000 = var11;
                        }

                        var10 = var10000;
                        if (!var5) {
                           break label122;
                        }
                     }

                     var11++;
                     if (!var5) {
                        continue;
                     }
                  }

                  var10000 = var10;
                  if (!var5) {
                     if (var10 < 0) {
                        var11 = 35;

                        while (var11 >= 9) {
                           var16 = var8;
                           var10001 = var11;
                           if (var5) {
                              break label125;
                           }

                           label101: {
                              var10000 = (var8[var11] ? 1 : 0);
                              if (!var5) {
                                 if (var10000 != 0) {
                                    break label101;
                                 }

                                 var10000 = var11;
                              }

                              var10 = var10000;
                              if (!var5) {
                                 break;
                              }
                           }

                           var11--;
                           if (var5) {
                              break;
                           }
                        }
                     }

                     var10000 = var10;
                  }

                  if (var10000 < 0) {
                     return null;
                  }

                  var12[var9] = var10;
                  var16 = var8;
                  break;
               }

               var10001 = var10;
            }

            var16[var10001] = true;
         }

         var9++;
         if (var5) {
            break;
         }
      }

      return var12;
   }

   private boolean x(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 003: istore 2
      // 004: iload 2
      // 005: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 008: astore 3
      // 009: ifne 06b
      // 00c: aload 0
      // 00d: getfield com/larpclient/loader/features/q3/n.n Z
      // 010: ifeq 056
      // 013: aload 0
      // 014: getfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 017: ifnull 056
      // 01a: aload 3
      // 01b: iload 2
      // 01c: ifne 026
      // 01f: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 022: ifnull 056
      // 025: aload 3
      // 026: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 029: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 02c: aload 0
      // 02d: getfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 030: if_acmpne 056
      // 033: aload 0
      // 034: getfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 037: invokevirtual net/minecraft/world/inventory/DispenserMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 03a: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 03d: iload 2
      // 03e: ifne 06c
      // 041: ifeq 056
      // 044: aload 0
      // 045: iload 2
      // 046: ifne 06e
      // 049: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 04c: invokeinterface java/util/List.size ()I 1
      // 051: bipush 45
      // 053: if_icmpge 06d
      // 056: sipush -6262
      // 059: sipush -2104
      // 05c: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 05f: sipush -6267
      // 062: sipush -10951
      // 065: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 068: invokestatic com/larpclient/hh.Q (Ljava/lang/String;Ljava/lang/String;)V
      // 06b: bipush 0
      // 06c: ireturn
      // 06d: aload 0
      // 06e: iload 1
      // 06f: invokevirtual com/larpclient/loader/features/q3/n.i (I)I
      // 072: istore 4
      // 074: iload 4
      // 076: ifge 07d
      // 079: aconst_null
      // 07a: goto 094
      // 07d: aload 0
      // 07e: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 081: iload 4
      // 083: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 088: checkcast net/minecraft/world/item/ItemStack
      // 08b: getstatic net/minecraft/core/component/DataComponents.MAP_ID Lnet/minecraft/core/component/DataComponentType;
      // 08e: invokevirtual net/minecraft/world/item/ItemStack.get (Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;
      // 091: checkcast net/minecraft/world/level/saveddata/maps/MapId
      // 094: astore 5
      // 096: aload 5
      // 098: iload 2
      // 099: ifne 0a5
      // 09c: ifnonnull 0a3
      // 09f: bipush -1
      // 0a0: goto 0a8
      // 0a3: aload 5
      // 0a5: invokevirtual net/minecraft/world/level/saveddata/maps/MapId.id ()I
      // 0a8: istore 6
      // 0aa: iload 6
      // 0ac: iload 2
      // 0ad: ifne 0c9
      // 0b0: ifge 0c7
      // 0b3: sipush -6262
      // 0b6: sipush -2104
      // 0b9: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 0bc: iload 1
      // 0bd: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Skipped draw: no card template for rank \u0001" ]
      // 0c2: invokestatic com/larpclient/hh.Q (Ljava/lang/String;Ljava/lang/String;)V
      // 0c5: bipush 0
      // 0c6: ireturn
      // 0c7: bipush 9
      // 0c9: newarray 10
      // 0cb: astore 7
      // 0cd: bipush 9
      // 0cf: newarray 4
      // 0d1: astore 8
      // 0d3: bipush 36
      // 0d5: newarray 4
      // 0d7: astore 9
      // 0d9: invokestatic com/larpclient/loader/features/q3/ru.W ()Lcom/larpclient/loader/features/q3/ru;
      // 0dc: astore 10
      // 0de: aload 0
      // 0df: aload 10
      // 0e1: invokevirtual com/larpclient/loader/features/q3/ru.Y ()Z
      // 0e4: putfield com/larpclient/loader/features/q3/n.e Z
      // 0e7: aload 10
      // 0e9: invokevirtual com/larpclient/loader/features/q3/ru.O ()I
      // 0ec: istore 11
      // 0ee: aload 10
      // 0f0: invokevirtual com/larpclient/loader/features/q3/ru.J ()Z
      // 0f3: istore 12
      // 0f5: bipush 0
      // 0f6: istore 13
      // 0f8: iload 13
      // 0fa: bipush 9
      // 0fc: if_icmpge 1d3
      // 0ff: iload 2
      // 100: ifne 1d6
      // 103: aload 0
      // 104: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 107: iload 13
      // 109: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 10e: checkcast net/minecraft/world/item/ItemStack
      // 111: astore 14
      // 113: aload 14
      // 115: iload 2
      // 116: ifne 12a
      // 119: getstatic net/minecraft/world/item/Items.FILLED_MAP Lnet/minecraft/world/item/Item;
      // 11c: invokevirtual net/minecraft/world/item/ItemStack.is (Ljava/lang/Object;)Z
      // 11f: ifeq 130
      // 122: aload 14
      // 124: getstatic net/minecraft/core/component/DataComponents.MAP_ID Lnet/minecraft/core/component/DataComponentType;
      // 127: invokevirtual net/minecraft/world/item/ItemStack.get (Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;
      // 12a: checkcast net/minecraft/world/level/saveddata/maps/MapId
      // 12d: goto 131
      // 130: aconst_null
      // 131: astore 15
      // 133: aload 7
      // 135: iload 13
      // 137: aload 15
      // 139: iload 2
      // 13a: ifne 146
      // 13d: ifnonnull 144
      // 140: bipush -1
      // 141: goto 149
      // 144: aload 15
      // 146: invokevirtual net/minecraft/world/level/saveddata/maps/MapId.id ()I
      // 149: iastore
      // 14a: aload 0
      // 14b: invokevirtual com/larpclient/loader/features/q3/n.Q ()Z
      // 14e: ifeq 166
      // 151: aload 15
      // 153: ifnonnull 15a
      // 156: bipush -1
      // 157: goto 16c
      // 15a: aload 0
      // 15b: aload 15
      // 15d: invokevirtual net/minecraft/world/level/saveddata/maps/MapId.id ()I
      // 160: invokevirtual com/larpclient/loader/features/q3/n.M (I)I
      // 163: goto 16c
      // 166: getstatic com/larpclient/loader/features/q3/n.h [I
      // 169: iload 13
      // 16b: iaload
      // 16c: istore 16
      // 16e: aload 8
      // 170: iload 13
      // 172: aload 14
      // 174: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 177: iload 2
      // 178: ifne 180
      // 17b: ifne 1ca
      // 17e: iload 13
      // 180: iload 2
      // 181: ifne 1c7
      // 184: iload 4
      // 186: if_icmpeq 1c6
      // 189: aload 15
      // 18b: ifnull 1c6
      // 18e: iload 16
      // 190: iload 2
      // 191: ifne 1c7
      // 194: bipush 1
      // 195: if_icmplt 1c6
      // 198: aload 0
      // 199: getfield com/larpclient/loader/features/q3/n.e Z
      // 19c: iload 2
      // 19d: ifne 1bf
      // 1a0: ifeq 1b7
      // 1a3: iload 11
      // 1a5: iload 2
      // 1a6: ifne 1c7
      // 1a9: iload 12
      // 1ab: iload 1
      // 1ac: iload 16
      // 1ae: invokestatic com/larpclient/loader/features/q3/n.H (IZII)Z
      // 1b1: ifeq 1c6
      // 1b4: goto 1ca
      // 1b7: aload 10
      // 1b9: iload 1
      // 1ba: iload 16
      // 1bc: invokevirtual com/larpclient/loader/features/q3/ru.q (II)Z
      // 1bf: iload 2
      // 1c0: ifne 1c7
      // 1c3: ifne 1ca
      // 1c6: bipush 1
      // 1c7: goto 1cb
      // 1ca: bipush 0
      // 1cb: bastore
      // 1cc: iload 2
      // 1cd: iinc 13 1
      // 1d0: ifeq 0f8
      // 1d3: bipush 0
      // 1d4: istore 13
      // 1d6: iload 13
      // 1d8: bipush 36
      // 1da: if_icmpge 21f
      // 1dd: aload 9
      // 1df: iload 13
      // 1e1: aload 0
      // 1e2: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 1e5: iload 13
      // 1e7: invokestatic com/larpclient/loader/features/q3/n.k (I)I
      // 1ea: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1ef: checkcast net/minecraft/world/item/ItemStack
      // 1f2: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 1f5: iload 2
      // 1f6: ifne 213
      // 1f9: ifeq 212
      // 1fc: aload 3
      // 1fd: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 200: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 203: iload 13
      // 205: invokevirtual net/minecraft/world/entity/player/Inventory.getItem (I)Lnet/minecraft/world/item/ItemStack;
      // 208: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 20b: iload 2
      // 20c: ifne 213
      // 20f: ifne 216
      // 212: bipush 1
      // 213: goto 217
      // 216: bipush 0
      // 217: bastore
      // 218: iload 2
      // 219: iinc 13 1
      // 21c: ifeq 1d6
      // 21f: aload 7
      // 221: aload 8
      // 223: aload 9
      // 225: aload 3
      // 226: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 229: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 22c: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 22f: iload 6
      // 231: invokestatic com/larpclient/loader/features/q3/n.t ([I[Z[ZII)[I
      // 234: astore 13
      // 236: iload 2
      // 237: ifne 266
      // 23a: aload 13
      // 23c: ifnonnull 256
      // 23f: sipush -6262
      // 242: sipush -2104
      // 245: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 248: sipush -6252
      // 24b: sipush -30512
      // 24e: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 251: invokestatic com/larpclient/hh.Q (Ljava/lang/String;Ljava/lang/String;)V
      // 254: bipush 0
      // 255: ireturn
      // 256: aload 0
      // 257: getfield com/larpclient/loader/features/q3/n.C [I
      // 25a: bipush -1
      // 25b: invokestatic java/util/Arrays.fill ([II)V
      // 25e: aload 0
      // 25f: getfield com/larpclient/loader/features/q3/n.k [Z
      // 262: bipush 0
      // 263: invokestatic java/util/Arrays.fill ([ZZ)V
      // 266: bipush 0
      // 267: istore 14
      // 269: iload 14
      // 26b: bipush 9
      // 26d: if_icmpge 2af
      // 270: aload 0
      // 271: getfield com/larpclient/loader/features/q3/n.W [Lnet/minecraft/world/item/ItemStack;
      // 274: iload 14
      // 276: aload 0
      // 277: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 27a: iload 14
      // 27c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 281: checkcast net/minecraft/world/item/ItemStack
      // 284: invokevirtual net/minecraft/world/item/ItemStack.copy ()Lnet/minecraft/world/item/ItemStack;
      // 287: aastore
      // 288: aload 0
      // 289: getfield com/larpclient/loader/features/q3/n.C [I
      // 28c: iload 2
      // 28d: ifne 2f0
      // 290: iload 14
      // 292: aload 13
      // 294: iload 2
      // 295: ifne 2a0
      // 298: iload 14
      // 29a: iaload
      // 29b: iflt 2a6
      // 29e: aload 13
      // 2a0: iload 14
      // 2a2: iaload
      // 2a3: goto 2a7
      // 2a6: bipush -1
      // 2a7: iastore
      // 2a8: iload 2
      // 2a9: iinc 14 1
      // 2ac: ifeq 269
      // 2af: aload 0
      // 2b0: getstatic com/larpclient/loader/features/q3/n$w.x Lcom/larpclient/loader/features/q3/n$w;
      // 2b3: putfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 2b6: aload 0
      // 2b7: iload 1
      // 2b8: putfield com/larpclient/loader/features/q3/n.I I
      // 2bb: aload 0
      // 2bc: bipush 0
      // 2bd: putfield com/larpclient/loader/features/q3/n.G Z
      // 2c0: aload 0
      // 2c1: bipush 0
      // 2c2: putfield com/larpclient/loader/features/q3/n.K I
      // 2c5: aload 0
      // 2c6: bipush 0
      // 2c7: putfield com/larpclient/loader/features/q3/n.X I
      // 2ca: aload 0
      // 2cb: invokestatic java/lang/System.nanoTime ()J
      // 2ce: ldc2_w 15000000000
      // 2d1: ladd
      // 2d2: putfield com/larpclient/loader/features/q3/n.g J
      // 2d5: aload 0
      // 2d6: bipush 1
      // 2d7: putfield com/larpclient/loader/features/q3/n.R Z
      // 2da: bipush 0
      // 2db: istore 14
      // 2dd: iload 14
      // 2df: bipush 9
      // 2e1: if_icmpge 30c
      // 2e4: aload 0
      // 2e5: iload 2
      // 2e6: ifne 30d
      // 2e9: iload 2
      // 2ea: ifne 2f7
      // 2ed: getfield com/larpclient/loader/features/q3/n.C [I
      // 2f0: iload 14
      // 2f2: iaload
      // 2f3: iflt 305
      // 2f6: aload 0
      // 2f7: iload 14
      // 2f9: aload 0
      // 2fa: getfield com/larpclient/loader/features/q3/n.C [I
      // 2fd: iload 14
      // 2ff: iaload
      // 300: bipush 0
      // 301: aload 3
      // 302: invokevirtual com/larpclient/loader/features/q3/n.J (IIZLnet/minecraft/client/Minecraft;)V
      // 305: iinc 14 1
      // 308: iload 2
      // 309: ifeq 2dd
      // 30c: aload 0
      // 30d: bipush 0
      // 30e: putfield com/larpclient/loader/features/q3/n.R Z
      // 311: goto 338
      // 314: astore 14
      // 316: aload 0
      // 317: sipush -6256
      // 31a: sipush -15462
      // 31d: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 320: invokevirtual com/larpclient/loader/features/q3/n.b (Ljava/lang/String;)V
      // 323: bipush 0
      // 324: istore 15
      // 326: aload 0
      // 327: bipush 0
      // 328: putfield com/larpclient/loader/features/q3/n.R Z
      // 32b: iload 15
      // 32d: ireturn
      // 32e: astore 17
      // 330: aload 0
      // 331: bipush 0
      // 332: putfield com/larpclient/loader/features/q3/n.R Z
      // 335: aload 17
      // 337: athrow
      // 338: bipush 1
      // 339: ireturn
      // try (327 -> 353): 357 java/lang/RuntimeException
      // try (327 -> 353): 370 null
      // try (357 -> 365): 370 null
      // try (370 -> 371): 370 null
   }

   private int i(int var1) {
      int var10 = 0;
      MapId var11 = null;
      boolean var2 = iq.Mk;
      n var10000 = this;
      if (!var2) {
         if (!this.Q()) {
            return X(var1);
         }

         var10000 = this;
      }

      int var3 = var10000.Q(var1);
      int var7 = var3;
      if (!var2) {
         label80:
         if (var3 >= 0) {
            int var8 = this.P.size();
            if (!var2) {
               if (var8 < 9) {
                  break label80;
               }

               var8 = -1;
            }

            int var4 = var8;
            int var5 = 0;

            while (true) {
               if (var5 < 9) {
                  label64: {
                     Object var9 = this.P;
                     if (!var2) {
                        var10 = (this.P.get(var5).is(Items.FILLED_MAP) ? 1 : 0);
                        if (var2) {
                           break;
                        }

                        if (var10 == 0) {
                           var11 = null;
                           break label64;
                        }

                        var9 = this.P.get(var5).get(DataComponents.MAP_ID);
                     }

                     var11 = (MapId)var9;
                  }

                  MapId var6 = var11;
                  if (!var2) {
                     label55:
                     if (var6 != null) {
                        int var12 = var6.id();
                        if (!var2) {
                           if (var12 != var3) {
                              break label55;
                           }

                           var12 = var4;
                        }

                        if (!var2) {
                           if (var12 >= 0) {
                              return -1;
                           }

                           var12 = var5;
                        }

                        var4 = var12;
                     }

                     var5++;
                  }

                  if (!var2) {
                     continue;
                  }
               }

               var10 = var4;
               break;
            }

            return var10;
         }

         var7 = -1;
      }

      return var7;
   }

   private void R() {
      n var4 = null;
      n var5 = null;
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      if (this.j != ((n.w)null).l) {
         label35: {
            label34: {
               label33: {
                  Minecraft var3 = var2;
                  if (!var1) {
                     if (var2.player == null) {
                        break label33;
                     }

                     var3 = var2;
                  }

                  if (var3.player.containerMenu == this.d) {
                     var4 = this;
                     if (var1) {
                        break label35;
                     }

                     if (this.d.getCarried().isEmpty()) {
                        var5 = this;
                        if (var1) {
                           break label34;
                        }

                        if (this.P.size() >= 45) {
                           this.j = ((n.w)null).L;
                           this.g = System.nanoTime() + 15000000000L;
                           Arrays.fill(this.k, false);
                           this.P(true);
                           var5 = this;
                           break label34;
                        }
                     }
                  }
               }

               var4 = this;
               break label35;
            }

            var5.i(this.d.getCarried());
            return;
         }

         var4.b("return state changed");
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void P(boolean var1) {
      n var20 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (var10000 != 0);
      Minecraft var19 = var3;
      if (!var2) {
         if (var3.player == null) {
            return;
         }

         var19 = var3;
      }

      if (var19.player.containerMenu == this.d && this.P.size() >= 45) {
         StringBuilder var4 = new StringBuilder();
         this.R = true;
         boolean var11 = false /* VF: Semaphore variable */;

         label149: {
            label148: {
               label147: {
                  try {
                     var11 = true;
                     int var5 = 0;
                     int var6 = 0;

                     while (true) {
                        if (var6 >= 9) {
                           var11 = false;
                           break;
                        }

                        var20 = this;
                        if (var2) {
                           var11 = false;
                           break label148;
                        }

                        label162: {
                           if (!var2) {
                              if (this.C[var6] < 0) {
                                 break label162;
                              }

                              var20 = this;
                           }

                           int var7 = var20.l(var6);
                           var10000 = var7;
                           if (!var2) {
                              if (var7 == 0) {
                                 var5++;
                                 if (!var2) {
                                    break label162;
                                 }
                              }

                              var10000 = var5;
                           }

                           if (!var2) {
                              if (var10000 > this.X) {
                                 this.X = var5;
                                 this.K = 0;
                                 this.g = System.nanoTime() + 15000000000L;
                              }

                              var10000 = var7;
                           }

                           if (!var2) {
                              if (var10000 < 0) {
                                 if (!var1) {
                                    break label162;
                                 }

                                 var4.append(' ')
                                    .append(var6 + 1)
                                    .append('[')
                                    .append(this.P.get(var6))
                                    .append(" / ")
                                    .append(this.P.get(k(this.C[var6])))
                                    .append(']');
                                 if (!var2) {
                                    break label162;
                                 }
                              }

                              var10000 = (L(var7, this.k[var6]) ? 1 : 0);
                           }

                           if (var10000 != 0) {
                              this.J(var6, this.C[var6], true, var3);
                              this.k[var6] = true;
                           }
                        }

                        var6++;
                        if (var2) {
                           var11 = false;
                           break;
                        }
                     }
                  } catch (RuntimeException var12) {
                     this.b("return click failed");
                     var11 = false;
                     break label147;
                  } finally {
                     if (var11) {
                        this.R = false;
                     }
                  }

                  var20 = this;
                  break label148;
               }

               this.R = false;
               break label149;
            }

            var20.R = false;
         }

         if (!var4.isEmpty()) {
            hh.Q("Blackjack FO", "Waiting for changed slots:" + var4);
         }
      }
   }

   private void J(int var1, int var2, boolean var3, Minecraft var4) {
      boolean var5 = iq.Mk;
      int var10000 = var2;
      if (!var5) {
         if (var2 < 9) {
            var4.gameMode.handleContainerInput(this.d.containerId, var1, var2, ContainerInput.SWAP, var4.player);
            if (!var5) {
               return;
            }
         }

         var10000 = (var3 ? 1 : 0);
      }

      if (!var5) {
         var10000 = var10000 != 0 ? k(var2) : var1;
      }

      int var6;
      label26: {
         var6 = var10000;
         var10000 = (var3 ? 1 : 0);
         if (!var5) {
            if (var3 != false) {
               var10000 = var1;
               break label26;
            }

            var10000 = var2;
         }

         var10000 = k(var10000);
      }

      int var7 = var10000;
      var4.gameMode.handleContainerInput(this.d.containerId, var6, 0, ContainerInput.PICKUP, var4.player);
      var4.gameMode.handleContainerInput(this.d.containerId, var7, 0, ContainerInput.PICKUP, var4.player);
   }

   private void b(String var1) {
      boolean var10001 = iq.Mk;
      this.j = ((n.w)null).l;
      boolean var2 = var10001;
      this.t = false;
      hh.Q("Blackjack FO", "Stopped: " + var1 + "; inspect real slots, no automatic replay");
      Minecraft var3 = Minecraft.getInstance();
      Minecraft var10000 = var3;
      if (!var2) {
         if (var3.player == null) {
            return;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (var10000.player.containerMenu != this.d) {
            return;
         }

         var10000 = var3;
      }

      var10000.gui.setScreen(new DispenserScreen(this.d, var3.player.getInventory(), Component.literal("Blackjack FO recovery")));
   }

   public void j(Minecraft param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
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
      // 013: ifnonnull 04e
      // 016: aload 0
      // 017: aconst_null
      // 018: putfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 01b: aload 0
      // 01c: getstatic com/larpclient/loader/features/q3/n$w.h Lcom/larpclient/loader/features/q3/n$w;
      // 01f: putfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 022: aload 0
      // 023: aload 0
      // 024: aload 0
      // 025: aload 0
      // 026: aload 0
      // 027: bipush 0
      // 028: dup_x1
      // 029: putfield com/larpclient/loader/features/q3/n.G Z
      // 02c: dup_x1
      // 02d: putfield com/larpclient/loader/features/q3/n.J Z
      // 030: dup_x1
      // 031: putfield com/larpclient/loader/features/q3/n.n Z
      // 034: dup_x1
      // 035: putfield com/larpclient/loader/features/q3/n.T Z
      // 038: putfield com/larpclient/loader/features/q3/n.N Z
      // 03b: aload 0
      // 03c: bipush 0
      // 03d: putfield com/larpclient/loader/features/q3/n.p Z
      // 040: aload 0
      // 041: aconst_null
      // 042: putfield com/larpclient/loader/features/q3/n.o Lnet/minecraft/core/BlockPos;
      // 045: aload 0
      // 046: getfield com/larpclient/loader/features/q3/n.C [I
      // 049: bipush -1
      // 04a: invokestatic java/util/Arrays.fill ([II)V
      // 04d: return
      // 04e: aload 0
      // 04f: iload 2
      // 050: ifne 07d
      // 053: getfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 056: getstatic com/larpclient/loader/features/q3/n$w.l Lcom/larpclient/loader/features/q3/n$w;
      // 059: if_acmpne 07c
      // 05c: aload 1
      // 05d: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 060: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 063: aload 0
      // 064: getfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 067: if_acmpeq 07b
      // 06a: aload 0
      // 06b: getstatic com/larpclient/loader/features/q3/n$w.h Lcom/larpclient/loader/features/q3/n$w;
      // 06e: putfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 071: aload 0
      // 072: aconst_null
      // 073: putfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 076: aload 0
      // 077: bipush 0
      // 078: putfield com/larpclient/loader/features/q3/n.n Z
      // 07b: return
      // 07c: aload 0
      // 07d: iload 2
      // 07e: ifne 1f1
      // 081: getfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 084: getstatic com/larpclient/loader/features/q3/n$w.h Lcom/larpclient/loader/features/q3/n$w;
      // 087: if_acmpeq 1f0
      // 08a: aload 1
      // 08b: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 08e: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 091: aload 0
      // 092: getfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 095: if_acmpeq 0a6
      // 098: aload 0
      // 099: sipush -6271
      // 09c: sipush 21232
      // 09f: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 0a2: invokevirtual com/larpclient/loader/features/q3/n.b (Ljava/lang/String;)V
      // 0a5: return
      // 0a6: aload 0
      // 0a7: iload 2
      // 0a8: ifne 0f5
      // 0ab: getfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 0ae: getstatic com/larpclient/loader/features/q3/n$w.g Lcom/larpclient/loader/features/q3/n$w;
      // 0b1: if_acmpne 0f4
      // 0b4: aload 0
      // 0b5: iload 2
      // 0b6: ifne 0ed
      // 0b9: getfield com/larpclient/loader/features/q3/n.t Z
      // 0bc: ifeq 0ec
      // 0bf: invokestatic com/larpclient/loader/features/q3/ru.W ()Lcom/larpclient/loader/features/q3/ru;
      // 0c2: invokevirtual com/larpclient/loader/features/q3/ru.Y ()Z
      // 0c5: aload 0
      // 0c6: getfield com/larpclient/loader/features/q3/n.e Z
      // 0c9: if_icmpne 0ec
      // 0cc: aload 0
      // 0cd: iload 2
      // 0ce: ifne 0f5
      // 0d1: getfield com/larpclient/loader/features/q3/n.r Lnet/minecraft/core/BlockPos;
      // 0d4: ifnull 0f4
      // 0d7: aload 1
      // 0d8: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0db: aload 0
      // 0dc: getfield com/larpclient/loader/features/q3/n.r Lnet/minecraft/core/BlockPos;
      // 0df: invokestatic net/minecraft/world/phys/Vec3.atCenterOf (Lnet/minecraft/core/Vec3i;)Lnet/minecraft/world/phys/Vec3;
      // 0e2: invokevirtual net/minecraft/client/player/LocalPlayer.distanceToSqr (Lnet/minecraft/world/phys/Vec3;)D
      // 0e5: ldc2_w 64.0
      // 0e8: dcmpl
      // 0e9: ifle 0f4
      // 0ec: aload 0
      // 0ed: invokevirtual com/larpclient/loader/features/q3/n.R ()V
      // 0f0: iload 2
      // 0f1: ifeq 1ef
      // 0f4: aload 0
      // 0f5: getfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 0f8: getstatic com/larpclient/loader/features/q3/n$w.g Lcom/larpclient/loader/features/q3/n$w;
      // 0fb: if_acmpeq 1ef
      // 0fe: invokestatic java/lang/System.nanoTime ()J
      // 101: aload 0
      // 102: getfield com/larpclient/loader/features/q3/n.g J
      // 105: lcmp
      // 106: ifle 1ef
      // 109: aload 0
      // 10a: getfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 10d: iload 2
      // 10e: ifne 157
      // 111: getstatic com/larpclient/loader/features/q3/n$w.x Lcom/larpclient/loader/features/q3/n$w;
      // 114: if_acmpeq 137
      // 117: aload 0
      // 118: iload 2
      // 119: ifne 1e0
      // 11c: getfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 11f: getstatic com/larpclient/loader/features/q3/n$w.L Lcom/larpclient/loader/features/q3/n$w;
      // 122: if_acmpne 1df
      // 125: aload 0
      // 126: iload 2
      // 127: ifne 1e0
      // 12a: dup
      // 12b: getfield com/larpclient/loader/features/q3/n.K I
      // 12e: dup_x1
      // 12f: bipush 1
      // 130: iadd
      // 131: putfield com/larpclient/loader/features/q3/n.K I
      // 134: ifne 1df
      // 137: sipush -6262
      // 13a: sipush -2104
      // 13d: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 140: aload 0
      // 141: getfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 144: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 147: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Returning parked cards after \u0001 confirmation timeout" ]
      // 14c: invokestatic com/larpclient/hh.Q (Ljava/lang/String;Ljava/lang/String;)V
      // 14f: iload 2
      // 150: ifne 1db
      // 153: aload 0
      // 154: getfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 157: getstatic com/larpclient/loader/features/q3/n$w.x Lcom/larpclient/loader/features/q3/n$w;
      // 15a: if_acmpne 1d7
      // 15d: aload 0
      // 15e: iload 2
      // 15f: ifne 1d8
      // 162: getfield com/larpclient/loader/features/q3/n.G Z
      // 165: ifeq 1d7
      // 168: aload 0
      // 169: iload 2
      // 16a: ifne 1d8
      // 16d: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 170: invokeinterface java/util/List.size ()I 1
      // 175: bipush 45
      // 177: if_icmplt 1d7
      // 17a: bipush 0
      // 17b: istore 3
      // 17c: iload 3
      // 17d: bipush 9
      // 17f: if_icmpge 1d7
      // 182: aload 0
      // 183: iload 2
      // 184: ifne 1d8
      // 187: iload 2
      // 188: ifne 19d
      // 18b: getfield com/larpclient/loader/features/q3/n.C [I
      // 18e: iload 3
      // 18f: iaload
      // 190: iflt 1d0
      // 193: aload 0
      // 194: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 197: iload 3
      // 198: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 19d: iload 2
      // 19e: ifne 1c0
      // 1a1: checkcast net/minecraft/world/item/ItemStack
      // 1a4: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 1a7: ifeq 1d0
      // 1aa: aload 0
      // 1ab: iload 2
      // 1ac: ifne 1ca
      // 1af: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 1b2: aload 0
      // 1b3: getfield com/larpclient/loader/features/q3/n.C [I
      // 1b6: iload 3
      // 1b7: iaload
      // 1b8: invokestatic com/larpclient/loader/features/q3/n.k (I)I
      // 1bb: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1c0: checkcast net/minecraft/world/item/ItemStack
      // 1c3: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 1c6: ifeq 1d0
      // 1c9: aload 0
      // 1ca: getfield com/larpclient/loader/features/q3/n.C [I
      // 1cd: iload 3
      // 1ce: bipush -1
      // 1cf: iastore
      // 1d0: iinc 3 1
      // 1d3: iload 2
      // 1d4: ifeq 17c
      // 1d7: aload 0
      // 1d8: invokevirtual com/larpclient/loader/features/q3/n.R ()V
      // 1db: iload 2
      // 1dc: ifeq 1ef
      // 1df: aload 0
      // 1e0: aload 0
      // 1e1: getfield com/larpclient/loader/features/q3/n.j Lcom/larpclient/loader/features/q3/n$w;
      // 1e4: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1e7: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "server confirmation timed out in \u0001" ]
      // 1ec: invokevirtual com/larpclient/loader/features/q3/n.b (Ljava/lang/String;)V
      // 1ef: return
      // 1f0: aload 0
      // 1f1: iload 2
      // 1f2: ifne 222
      // 1f5: getfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 1f8: ifnull 221
      // 1fb: aload 1
      // 1fc: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 1ff: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 202: aload 0
      // 203: getfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 206: if_acmpeq 221
      // 209: aload 0
      // 20a: aconst_null
      // 20b: putfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 20e: aload 0
      // 20f: bipush 0
      // 210: putfield com/larpclient/loader/features/q3/n.n Z
      // 213: aload 0
      // 214: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 217: invokeinterface java/util/List.clear ()V 1
      // 21c: aload 0
      // 21d: lconst_0
      // 21e: putfield com/larpclient/loader/features/q3/n.Y J
      // 221: aload 0
      // 222: iload 2
      // 223: ifne 22d
      // 226: getfield com/larpclient/loader/features/q3/n.t Z
      // 229: ifne 25d
      // 22c: aload 0
      // 22d: iload 2
      // 22e: ifne 258
      // 231: getfield com/larpclient/loader/features/q3/n.n Z
      // 234: ifeq 257
      // 237: aload 0
      // 238: iload 2
      // 239: ifne 258
      // 23c: getfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 23f: ifnull 257
      // 242: aload 1
      // 243: iload 2
      // 244: ifne 251
      // 247: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 24a: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 24d: ifnonnull 257
      // 250: aload 1
      // 251: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 254: invokevirtual net/minecraft/client/player/LocalPlayer.closeContainer ()V
      // 257: aload 0
      // 258: bipush 0
      // 259: putfield com/larpclient/loader/features/q3/n.N Z
      // 25c: return
      // 25d: invokestatic java/lang/System.nanoTime ()J
      // 260: lstore 3
      // 261: iload 2
      // 262: ifne 27f
      // 265: aload 0
      // 266: getfield com/larpclient/loader/features/q3/n.T Z
      // 269: ifeq 276
      // 26c: lload 3
      // 26d: aload 0
      // 26e: getfield com/larpclient/loader/features/q3/n.g J
      // 271: lcmp
      // 272: ifge 276
      // 275: return
      // 276: aload 0
      // 277: iload 2
      // 278: ifne 2dd
      // 27b: bipush 0
      // 27c: putfield com/larpclient/loader/features/q3/n.T Z
      // 27f: aload 0
      // 280: getfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 283: ifnull 2dc
      // 286: aload 0
      // 287: getfield com/larpclient/loader/features/q3/n.n Z
      // 28a: aload 1
      // 28b: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 28e: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 291: ifnull 298
      // 294: bipush 1
      // 295: goto 299
      // 298: bipush 0
      // 299: lload 3
      // 29a: aload 0
      // 29b: getfield com/larpclient/loader/features/q3/n.g J
      // 29e: invokestatic com/larpclient/loader/features/q3/n.w (ZZJJ)Z
      // 2a1: iload 2
      // 2a2: ifne 2e0
      // 2a5: ifeq 2dc
      // 2a8: aload 1
      // 2a9: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 2ac: invokevirtual net/minecraft/client/player/LocalPlayer.closeContainer ()V
      // 2af: sipush -6262
      // 2b2: aload 0
      // 2b3: aconst_null
      // 2b4: putfield com/larpclient/loader/features/q3/n.d Lnet/minecraft/world/inventory/DispenserMenu;
      // 2b7: sipush -2104
      // 2ba: aload 0
      // 2bb: getfield com/larpclient/loader/features/q3/n.P Ljava/util/List;
      // 2be: invokeinterface java/util/List.clear ()V 1
      // 2c3: aload 0
      // 2c4: bipush 0
      // 2c5: putfield com/larpclient/loader/features/q3/n.N Z
      // 2c8: aload 0
      // 2c9: lconst_0
      // 2ca: putfield com/larpclient/loader/features/q3/n.Y J
      // 2cd: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 2d0: sipush -6255
      // 2d3: sipush 26203
      // 2d6: invokestatic com/larpclient/loader/features/q3/n.a (II)Ljava/lang/String;
      // 2d9: invokestatic com/larpclient/hh.Q (Ljava/lang/String;Ljava/lang/String;)V
      // 2dc: aload 0
      // 2dd: getfield com/larpclient/loader/features/q3/n.n Z
      // 2e0: ifeq 2e4
      // 2e3: return
      // 2e4: aload 1
      // 2e5: iload 2
      // 2e6: ifne 2f3
      // 2e9: getfield net/minecraft/client/Minecraft.gui Lnet/minecraft/client/gui/Gui;
      // 2ec: invokevirtual net/minecraft/client/gui/Gui.screen ()Lnet/minecraft/client/gui/screens/Screen;
      // 2ef: ifnonnull 30c
      // 2f2: aload 1
      // 2f3: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 2f6: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 2f9: aload 1
      // 2fa: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 2fd: getfield net/minecraft/client/player/LocalPlayer.inventoryMenu Lnet/minecraft/world/inventory/InventoryMenu;
      // 300: if_acmpne 30c
      // 303: lload 3
      // 304: aload 0
      // 305: getfield com/larpclient/loader/features/q3/n.Y J
      // 308: lcmp
      // 309: ifge 30d
      // 30c: return
      // 30d: aload 0
      // 30e: aload 0
      // 30f: invokevirtual com/larpclient/loader/features/q3/n.n ()Lnet/minecraft/core/BlockPos;
      // 312: putfield com/larpclient/loader/features/q3/n.r Lnet/minecraft/core/BlockPos;
      // 315: aload 0
      // 316: getfield com/larpclient/loader/features/q3/n.r Lnet/minecraft/core/BlockPos;
      // 319: ifnull 335
      // 31c: aload 1
      // 31d: iload 2
      // 31e: ifne 357
      // 321: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 324: aload 0
      // 325: getfield com/larpclient/loader/features/q3/n.r Lnet/minecraft/core/BlockPos;
      // 328: invokestatic net/minecraft/world/phys/Vec3.atCenterOf (Lnet/minecraft/core/Vec3i;)Lnet/minecraft/world/phys/Vec3;
      // 32b: invokevirtual net/minecraft/client/player/LocalPlayer.distanceToSqr (Lnet/minecraft/world/phys/Vec3;)D
      // 32e: ldc2_w 64.0
      // 331: dcmpl
      // 332: ifle 336
      // 335: return
      // 336: aload 0
      // 337: bipush 1
      // 338: putfield com/larpclient/loader/features/q3/n.N Z
      // 33b: aload 0
      // 33c: invokestatic java/lang/System.nanoTime ()J
      // 33f: ldc2_w 3000000000
      // 342: ladd
      // 343: putfield com/larpclient/loader/features/q3/n.g J
      // 346: aload 0
      // 347: invokestatic java/lang/System.nanoTime ()J
      // 34a: ldc2_w 3000000000
      // 34d: ladd
      // 34e: putfield com/larpclient/loader/features/q3/n.Y J
      // 351: aload 0
      // 352: bipush 1
      // 353: putfield com/larpclient/loader/features/q3/n.R Z
      // 356: aload 1
      // 357: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 35a: aload 1
      // 35b: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 35e: getstatic net/minecraft/world/InteractionHand.MAIN_HAND Lnet/minecraft/world/InteractionHand;
      // 361: new net/minecraft/world/phys/BlockHitResult
      // 364: dup
      // 365: aload 0
      // 366: getfield com/larpclient/loader/features/q3/n.r Lnet/minecraft/core/BlockPos;
      // 369: invokestatic net/minecraft/world/phys/Vec3.atCenterOf (Lnet/minecraft/core/Vec3i;)Lnet/minecraft/world/phys/Vec3;
      // 36c: getstatic net/minecraft/core/Direction.UP Lnet/minecraft/core/Direction;
      // 36f: aload 0
      // 370: getfield com/larpclient/loader/features/q3/n.r Lnet/minecraft/core/BlockPos;
      // 373: bipush 0
      // 374: invokespecial net/minecraft/world/phys/BlockHitResult.<init> (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/Direction;Lnet/minecraft/core/BlockPos;Z)V
      // 377: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.useItemOn (Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;
      // 37a: pop
      // 37b: aload 0
      // 37c: bipush 0
      // 37d: putfield com/larpclient/loader/features/q3/n.R Z
      // 380: goto 38d
      // 383: astore 5
      // 385: aload 0
      // 386: bipush 0
      // 387: putfield com/larpclient/loader/features/q3/n.R Z
      // 38a: aload 5
      // 38c: athrow
      // 38d: return
      // try (396 -> 413): 417 null
      // try (417 -> 418): 417 null
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum w {
      h(),
      x(),
      g(),
      L(),
      l();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public static class p { public p(Object... args) {} }
}
