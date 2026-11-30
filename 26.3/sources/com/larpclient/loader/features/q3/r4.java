package com.larpclient.loader.features.q3;

import java.util.stream.IntStream;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class r4 {
   private static final r4 H = new r4();
   public Item t = Items.STONE;
   public Item K = Items.COBBLESTONE;
   public Item R = Items.DIAMOND;
   public r4.y v = ((r4.y)null).Y;
   public boolean y;
   private final q C = new q(true);
   private final r4.y[] E = new r4.y[9];
   private boolean M;
   private boolean G;

   public r4() {
      this.B();
   }

   public static r4 u() {
      return H;
   }

   public void S() {
      this.v = this.v.C();
   }

   public Item j() {
      boolean var1 = iq.Mk;
      r4 var10000 = this;
      if (!var1) {
         switch (this.v) {
            case Y:
               return this.t;
            case B:
               return this.K;
            case o:
               var10000 = this;
               break;
            default:
               throw new MatchException(null, null);
         }
      }

      return var10000.R;
   }

   public boolean l(Minecraft var1, BlockPos var2, DispenserMenu var3) {
      r4 var14 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      this.C.Y = this.v.ordinal() + 1;
      boolean var4 = (var10000 != 0);
      if (var2 != null && var1 != null) {
         label185: {
            label186: {
               var10000 = (this.C.t() ? 1 : 0);
               if ((var4 == false)) {
                  if ((var10000 == 0)) {
                     break label186;
                  }

                  var10000 = (var2.equals(this.C.U(0)) ? 1 : 0);
               }

               if ((var4 == false)) {
                  if ((var10000 == 0)) {
                     break label186;
                  }

                  var14 = this;
                  if (var4) {
                     break label185;
                  }

                  var10000 = (this.C.K(var1) ? 1 : 0);
               }

               if (var10000 != 0) {
                  var14 = this;
                  break label185;
               }
            }

            Item var5 = null;
            Item var6 = null;
            Item var7 = null;
            int var8 = 0;
            int var9 = 0;

            label163: {
               while (true) {
                  if (var9 < 9) {
                     ItemStack var10 = var3.getSlot(var9).getItem();
                     if (var4) {
                        break;
                     }

                     label190: {
                        label156: {
                           label191: {
                              if (!var4) {
                                 if (var10.isEmpty()) {
                                    break label190;
                                 }

                                 var8++;
                                 if (var4) {
                                    break label191;
                                 }
                              }

                              if (var9 != 4) {
                                 break label156;
                              }

                              var7 = var10.getItem();
                           }

                           if (!var4) {
                              break label190;
                           }
                        }

                        Item var15 = var5;
                        if (!var4) {
                           if (var5 == null) {
                              var5 = var10.getItem();
                              if (!var4) {
                                 break label190;
                              }
                           }

                           var15 = var10.getItem();
                        }

                        if (!var4) {
                           if (var15 == var5) {
                              break label190;
                           }

                           var15 = var6;
                        }

                        if (!var4) {
                           if (var15 != null) {
                              break label190;
                           }

                           var15 = var10.getItem();
                        }

                        var6 = var15;
                     }

                     var9++;
                     if (!var4) {
                        continue;
                     }
                  }

                  var10000 = var8;
                  if (var4) {
                     break label163;
                  }

                  if (var8 == 0) {
                     return false;
                  }
                  break;
               }

               var10000 = (this.C.t() ? 1 : 0);
            }

            label124: {
               label192: {
                  label193: {
                     if (!var4) {
                        if (var10000 == 0) {
                           break label193;
                        }

                        var10000 = (var2.equals(this.C.U(0)) ? 1 : 0);
                     }

                     if (!var4) {
                        if (var10000 == 0) {
                           break label193;
                        }

                        var10000 = var8;
                     }

                     if (var4) {
                        break label124;
                     }

                     if (var10000 != 9) {
                        break label192;
                     }
                  }

                  Item var17 = var5;
                  if (!var4) {
                     if (var5 != null) {
                        this.t = var5;
                     }

                     var17 = var6;
                  }

                  if (!var4) {
                     if (var17 != null) {
                        this.K = var6;
                     }

                     var17 = var7;
                  }

                  if (var17 != null) {
                     this.R = var7;
                  }
               }

               var10000 = 0;
            }

            var9 = var10000;

            while (true) {
               if (var9 < 9) {
                  if (var4) {
                     break;
                  }

                  ItemStack var12 = var3.getSlot(var9).getItem();
                  if (!var12.isEmpty()) {
                     r4.y var18;
                     label98: {
                        int var10002 = var9;
                        if (!var4) {
                           if (var9 == 4) {
                              var18 = ((r4.y)null).o;
                              break label98;
                           }

                           var10002 = (var12.is(this.K) ? 1 : 0);
                        }

                        var18 = var10002 != 0 ? ((r4.y)null).B : ((r4.y)null).Y;
                     }

                     this.p(var9, var18);
                  }

                  var9++;
                  if (!var4) {
                     continue;
                  }
               }

               this.C.h(var1, var2, var3, this.t, this.K, this.R, this.E());
               break;
            }

            return true;
         }

         var14.C.I(var3, 0, true);
         return true;
      } else {
         return false;
      }
   }

   public void B() {
      this.d(new int[]{1, 1, 2, 1, 3, 2, 1, 2, 2});
   }

   public r4.y x(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 0) {
            return null;
         }

         var10000 = var1;
      }

      return var10000 < 9 ? this.E[var1] : null;
   }

   public void p(int var1, r4.y var2) {
      boolean var3 = iq.Mk;
      int var10000 = var1;
      if (!var3) {
         if (var1 < 0) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 < 9) {
         this.E[var1] = var2;
      }
   }

   public void x$V(int var1) {
      this.p(var1, null);
   }

   public int[] E() {
      int[] var2 = new int[9];
      boolean var1 = iq.Mk;
      int var3 = 0;

      int[] var10000;
      while (true) {
         if (var3 < 9) {
            var10000 = var2;
            if (var1) {
               break;
            }

            int var4;
            label22: {
               r4 var10002 = this;
               if (!var1) {
                  if (this.E[var3] == null) {
                     var4 = 0;
                     break label22;
                  }

                  var10002 = this;
               }

               var4 = var10002.E[var3].ordinal() + 1;
            }

            var2[var3] = var4;
            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public void d(int[] var1) {
      if (var1 != null && var1.length == 9) {
         for (int var2 = 0; var2 < 9; var2++) {
            this.E[var2] = var1[var2] >= 1 && var1[var2] <= 3 ? ((r4.y)null).values()[var1[var2] - 1] : null;
         }
      } else {
         this.B();
      }
   }

   public int[] u(r4.y var1) {
      return IntStream.range(0, 9).filter(var2 -> {
         boolean var3 = iq.Mk;
         r4.y var10000 = var1;
         if (!var3) {
            if (var1 == null) {
               return false;
            }

            var10000 = this.E[var2];
         }

         return var10000 == var1;
      }).toArray();
   }

   public void i() {
   }

   public ItemStack E(ItemStack var1, boolean var2) {
      return this.a(var1);
   }

   public String c(ItemStack var1, String var2) {
      return var2;
   }

   public static ItemStack n(Item var0, ItemStack var1, boolean var2) {
      ItemStack var7 = null;
      boolean var10000 = iq.Mk;
      ItemStack var4 = new ItemStack(var0, var1.getCount());
      int var5 = 1;
      boolean var3 = var10000;

      while (true) {
         label40:
         if (var5 <= 3) {
            ItemStack var6 = H.C.J(var5);
            if (!var3) {
               var7 = var6;
               if (var3) {
                  break;
               }

               if (var6.is(var0)) {
                  var4 = var6.copyWithCount(var1.getCount());
                  if (!var3) {
                     break label40;
                  }
               }

               var5++;
            }

            if (!var3) {
               continue;
            }
         }

         label28: {
            var10000 = var2;
            if (!var3) {
               if (!var2) {
                  break label28;
               }

               var7 = var1;
               if (var3) {
                  break;
               }

               var10000 = var1.has(DataComponents.CUSTOM_NAME);
            }

            if (var10000) {
               var4.set(DataComponents.CUSTOM_NAME, (Component)var1.get(DataComponents.CUSTOM_NAME));
            }
         }

         var7 = var4;
         break;
      }

      return var7;
   }

   private boolean x(Minecraft var1, DispenserMenu var2) {
      int var10000 = (iq.Mk ? 1 : 0);
      i3 var4 = i3.G();
      boolean var3 = (var10000 != 0);
      BlockPos var5 = this.C.U(0);
      if (this.y && var5 != null) {
         Minecraft var6 = var1;
         if (!var3) {
            if (var1 == null) {
               return false;
            }

            var6 = var1;
         }

         if (var6.player != null) {
            DispenserMenu var7 = var2;
            if (!var3) {
               if (var2 != var1.player.containerMenu) {
                  return false;
               }

               var7 = var2;
            }

            var10000 = var7.containerId;
            if (!var3) {
               if (var7.containerId != var4.Z()) {
                  return false;
               }

               var10000 = (var4.E(var1, var5).equals(var4.E()) ? 1 : 0);
            }

            if (var3) {
               return (var10000 != 0);
            }

            if (var10000 != 0) {
               return true;
            }
         }
      }

      return false;
   }

   public void s(Minecraft var1) {
      boolean var2;
      label52: {
         var2 = iq.Mk;
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label52;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.player == null) {
               break label52;
            }

            var10000 = var1;
         }

         if (var10000.level != null) {
            r4 var3 = this;
            if (!var2) {
               if (!this.y) {
                  r4 var4 = this;
                  if (!var2) {
                     if (this.G) {
                        this.C.o(var1);
                     }

                     var4 = this;
                  }

                  var4.G = false;
                  return;
               }

               this.G = true;
               this.C.Y = this.v.ordinal() + 1;
               var3 = this;
            }

            var3.C.G(var1);
            return;
         }
      }

      r4 var5 = this;
      if (!var2) {
         if (this.G && var1 != null) {
            this.C.o(var1);
         }

         var5 = this;
      }

      var5.G = false;
   }

   public ItemStack a(ItemStack var1) {
      boolean var2 = iq.Mk;
      if (this.y) {
         ItemStack var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return var1;
            }

            var10000 = var1;
         }

         if (var2) {
            return var10000;
         }

         if (!var10000.isEmpty()) {
            return this.C.M(var1);
         }
      }

      return var1;
   }

   public ItemStack h(ItemStack var1) {
      return this.a(var1);
   }

   public boolean S(ItemStack var1) {
      boolean var2;
      ItemStack var10000;
      var2 = iq.Mk;
      var10000 = var1;
      label26:
      if (!var2) {
         if (!var1.is(Items.WATER_BUCKET)) {
            var10000 = var1;
            if (var2) {
               break label26;
            }

            if (!var1.is(Items.LAVA_BUCKET)) {
               return false;
            }
         }

         var10000 = this.a(var1);
      }

      boolean var3 = var10000.is(Items.TOTEM_OF_UNDYING);
      return var2 ? var3 : var3;
   }

   public ItemStack U(LivingEntity var1, ItemStack var2) {
      Minecraft var3 = Minecraft.getInstance();
      return var3 != null && var1 == var3.player ? this.a(var2) : var2;
   }

   public ItemStack Y(ItemEntity var1, ItemStack var2) {
      boolean var10000 = iq.Mk;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      if (this.y && var1 != null) {
         Minecraft var6 = var4;
         if (!var3) {
            if (var4 == null) {
               return var2;
            }

            var6 = var4;
         }

         if (var6.level != null) {
            ItemStack var5 = this.C.N(var4, var1);
            ItemStack var7 = var5;
            if (!var3) {
               var7 = var5 == var1.getItem() ? var2 : var5;
            }

            return var7;
         }
      }

      return var2;
   }

   public ItemStack X(Minecraft var1, Slot var2) {
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var10000.player != null && var2.container != var1.player.getInventory()) {
         AbstractContainerMenu var5 = var1.player.containerMenu;
         AbstractContainerMenu var6 = var5;
         if (!var3) {
            if (!(var5 instanceof DispenserMenu)) {
               return null;
            }

            var6 = var5;
         }

         DispenserMenu var4 = (DispenserMenu)var6;
         Slot var7 = var2;
         if (!var3) {
            if (var2.getContainerSlot() < 0) {
               return null;
            }

            var7 = var2;
         }

         int var8 = var7.getContainerSlot();
         if (!var3) {
            if (var8 >= 9) {
               return null;
            }

            if (var3) {
               return this.C.E(var1, var4, 0, var2.getContainerSlot());
            }

            var8 = (this.x(var1, var4) ? 1 : 0);
         }

         return var8 == 0 ? null : this.C.E(var1, var4, 0, var2.getContainerSlot());
      } else {
         return null;
      }
   }

   public boolean y(Minecraft var1, int var2, int var3, int var4, ContainerInput var5) {
      int var13 = 0;
      boolean var6 = iq.Mk;
      int var10000 = (this.M ? 1 : 0);
      if (!var6) {
         label219:
         if (!this.M) {
            Minecraft var14 = var1;
            if (!var6) {
               if (var1 == null) {
                  break label219;
               }

               var14 = var1;
            }

            if (!var6) {
               if (var14.player == null) {
                  break label219;
               }

               var14 = var1;
            }

            if (!var6) {
               if (var14.gameMode == null) {
                  break label219;
               }

               var14 = var1;
            }

            AbstractContainerMenu var8 = var14.player.containerMenu;
            var10000 = (var8 instanceof DispenserMenu ? 1 : 0);
            if (var6) {
               return (var10000 != 0);
            }

            if (var10000 != 0) {
               DispenserMenu var7 = (DispenserMenu)var8;
               if (var6) {
                  return (var7.containerId != 0);
               }

               if (var7.containerId == var2) {
                  if (var6) {
                     return (var3 != 0);
                  }

                  if (var3 >= 0) {
                     if (var6) {
                        return (var3 != 0);
                     }

                     label195:
                     if (var3 < 9) {
                        r4 var15 = this;
                        if (!var6) {
                           if (!this.x(var1, var7)) {
                              break label195;
                           }

                           var15 = this;
                        }

                        label226: {
                           var13 = var15.C.v(var1, var7, 0, var3);
                           ContainerInput var16 = var5;
                           if (!var6) {
                              label177:
                              if (var5 == ContainerInput.SWAP) {
                                 var10000 = var4;
                                 if (!var6) {
                                    if (var4 < 0) {
                                       break label177;
                                    }

                                    var10000 = var4;
                                 }

                                 if (var6) {
                                    break label226;
                                 }

                                 if (var10000 < 9) {
                                    var10000 = var4;
                                    break label226;
                                 }
                              }

                              var16 = var5;
                           }

                           if (var16 == ContainerInput.PICKUP) {
                              var10000 = var4;
                              if (var6) {
                                 break label226;
                              }

                              if (var4 == 0) {
                                 var10000 = 36;
                                 break label226;
                              }
                           }

                           var10000 = -1;
                        }

                        int var9 = var10000;
                        var10000 = var9;
                        label160:
                        if (!var6) {
                           if (var9 >= 0) {
                              var10000 = (this.C.x(var1, var7, var13, var9) ? 1 : 0);
                              if (var6) {
                                 break label160;
                              }

                              if (var10000 != 0) {
                                 return true;
                              }
                           }

                           var10000 = var13;
                        }

                        if (!var6) {
                           if (var10000 != var3) {
                              this.M = true;

                              try {
                                 var1.gameMode.handleContainerInput(var2, var13, var4, var5, var1.player);
                              } finally {
                                 this.M = false;
                              }

                              return true;
                           }

                           var10000 = 0;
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

   public enum y {
      Y,
      B,
      o;

      public final String f;

      y(String var3) {
         this.f = var3;
      }

      public r4.y C() {
         return switch (this) {
            case Y -> o;
            case B -> Y;
            case o -> B;
         };
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      y() { this(""); }
}
}
