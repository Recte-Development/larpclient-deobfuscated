package com.larpclient.loader.features.q3;

import com.larpclient.ag;
import com.larpclient.at;
import com.larpclient.gk;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ia extends ContainerScreen {
   private final BlockPos q;
   private ItemStack L;
   private int D;
   private long n;
   private long y;
   private int m;
   private int j;
   private boolean c;
   private static  SimpleContainer R;
   private static  String a;

   private void J() {
      boolean var1 = iq.Mk;
      ia var10000 = this;
      if (!var1) {
         if (this.L.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.D < 54) {
            ((ChestMenu)this.menu).getSlot(this.D).set(this.L);
         }

         this.L = ItemStack.EMPTY;
         var10000 = this;
      }

      var10000.D = -1;
   }

   private void X(int var1) {
      boolean var10000 = iq.Mk;
      this.D = var1;
      Slot var3 = ((ChestMenu)this.menu).getSlot(var1);
      boolean var2 = var10000;
      this.L = (var1 < 54 ? var3 : g.s(this.menu, var3)).getItem().copy();
      if (!var2) {
         if (var1 < 54) {
            var3.set(ItemStack.EMPTY);
         }

         ((ChestMenu)this.menu).setCarried(this.L);
         this.n = System.currentTimeMillis() + 200L;
      }
   }

   private int H(Item var1) {
      int var3 = 0;
      int var4 = 0;
      boolean var2 = iq.Mk;

      int var10000;
      while (true) {
         if (var4 < 45) {
            var10000 = (((((ChestMenu)this.menu).getSlot(var4).getItem().is(var1) ? 1 : 0) != 0) ? 1 : 0);
            if (var2) {
               break;
            }

            label21: {
               if (!var2) {
                  if (var10000 == 0) {
                     break label21;
                  }

                  var10000 = var3 + ((ChestMenu)this.menu).getSlot(var4).getItem().getCount();
               }

               var3 = var10000;
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   public ia(ChestMenu var1, Inventory var2, Component var3) {
      this(var1, var2, var3, null);
   }

   public ia(ChestMenu var1, Inventory var2, Component var3, BlockPos var4) {
      BlockPos var6;
      label14: {
         boolean var10000 = iq.Mk;
         super(var1, var2, var3);
         boolean var5 = var10000;
         this.L = ItemStack.EMPTY;
         this.D = -1;
         var6 = var4;
         if (!var5) {
            if (var4 == null) {
               var6 = null;
               break label14;
            }

            var6 = var4;
         }

         var6 = var6.immutable();
      }

      this.q = var6;
   }

   protected void addItemSlotMouseAction(ItemSlotMouseAction var1) {
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      int var6 = 0;
      ChestMenu var7 = null;
      boolean var5;
      ia var10000;
      label55: {
         label56: {
            var5 = iq.Mk;
            var10000 = this;
            if (!var5) {
               if (!this.L.isEmpty()) {
                  long var9;
                  var6 = (var9 = System.currentTimeMillis() - this.n) == 0L ? 0 : (var9 < 0L ? -1 : 1);
                  if (var5) {
                     break label56;
                  }

                  if (var6 >= 0) {
                     this.J();
                  }
               }

               var10000 = this;
            }

            if (var5) {
               break label55;
            }

            var6 = (var10000.c ? 1 : 0);
         }

         if (var6 != 0 && System.currentTimeMillis() >= this.y) {
            this.c = false;
            this.minecraft.gui.setScreen(new i5(this.q, iq.N().s(this.q), this.m, this.j));
            return;
         }

         var10000 = this;
      }

      if (!var5) {
         if (var10000.minecraft.player != null) {
            ItemStack var8;
            label36: {
               var7 = (ChestMenu)this.menu;
               ia var10001 = this;
               if (!var5) {
                  if (this.L.isEmpty()) {
                     var8 = this.minecraft.player.inventoryMenu.getCarried();
                     break label36;
                  }

                  var10001 = this;
               }

               var8 = var10001.L;
            }

            var7.setCarried(var8);
         }

         super.extractRenderState(var1, var2, var3, var4);
         var10000 = this;
      }

      var10000.extractTooltip(var1, var2, var3);
   }

   protected void extractSlot(GuiGraphicsExtractor var1, Slot var2, int var3, int var4) {
      ia var10000;
      boolean var5 = iq.Mk;
      var10000 = this;
      label28:
      if (!var5) {
         label26:
         if (this.D >= 54) {
            int var7 = var2.index;
            if (!var5) {
               if (var2.index != this.D) {
                  break label26;
               }

               var10000 = this;
               if (var5) {
                  break label28;
               }

               var7 = (this.L.isEmpty() ? 1 : 0);
            }

            if (var7 == 0) {
               Slot var6 = new Slot(R, 0, var2.x, var2.y);
               var6.index = var2.index;
               super.extractSlot(var1, var6, var3, var4);
               if (!var5) {
                  return;
               }
            }
         }

         var10000 = this;
      }

      var10000.extractSlot(var1, var2, var3, var4);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      net.minecraft.world.item.ItemStack var27 = null;
      int var19 = ((0 != 0) ? 1 : 0);
      ia var22 = null;
      ChestMenu var23 = null;
      boolean var3 = iq.Mk;
      int var10000 = (((this.L.isEmpty() ? 1 : 0) != 0) ? 1 : 0);
      if (!var3) {
         label242:
         if (var10000 != 0) {
            var10000 = (this.c ? 1 : 0);
            if (!var3) {
               if (this.c) {
                  break label242;
               }

               var10000 = gk.z(var1);
            }

            label232:
            if (!var3) {
               if (var10000 != 0) {
                  var10000 = gk.z(var1);
                  if (var3) {
                     break label232;
                  }

                  if (var10000 != 1) {
                     return true;
                  }
               }

               var10000 = 0;
            }

            int var4 = var10000;

            while (true) {
               label222:
               if (var4 < ((ChestMenu)this.menu).slots.size()) {
                  Slot var5 = (Slot)((ChestMenu)this.menu).slots.get(var4);
                  var10000 = this.leftPos + var5.x;
                  if (var3) {
                     break;
                  }

                  int var6 = var10000;
                  int var7 = this.topPos + var5.y;
                  if (!var3) {
                     label128:
                     if (!(var1.x() < var6)) {
                        MouseButtonEvent var16 = var1;
                        if (!var3) {
                           if (var1.x() >= var6 + 16) {
                              break label128;
                           }

                           var16 = var1;
                        }

                        double var17 = var16.y();
                        int var10001 = var7;
                        if (!var3) {
                           if (var17 < var7) {
                              break label128;
                           }

                           var17 = var1.y();
                           var10001 = var7 + 16;
                        }

                        if (!(var17 >= var10001)) {
                           label212: {
                              label251: {
                                 iq var8;
                                 var8 = iq.N();
                                 var10000 = (var4 ? 1 : 0);
                                 label210:
                                 if (!var3) {
                                    if (var4 < 45) {
                                       var10000 = (ag.y(var5.getItem().getItem()) ? 1 : 0);
                                       if (var3) {
                                          break label210;
                                       }

                                       if (var10000 != 0) {
                                          var19 = (this.minecraft.options.keyShift.isDown() ? 1 : 0);
                                          label202:
                                          if (!var3) {
                                             if (var19 == 0) {
                                                var19 = (this.minecraft.player.isShiftKeyDown() ? 1 : 0);
                                                if (var3) {
                                                   break label202;
                                                }

                                                if (var19 == 0) {
                                                   var19 = 0;
                                                   break label202;
                                                }
                                             }

                                             var19 = 1;
                                          }

                                          byte var9 = var19;
                                          var10000 = var9;
                                          if (!var3) {
                                             if (var9 != 0) {
                                                var10000 = var8.M(var5.getItem().getItem(), var5.getItem().getCount());
                                             } else {
                                                Item var24 = var5.getItem().getItem();
                                                int var10002 = gk.z(var1);
                                                if (!var3) {
                                                   var10002 = var10002 == 1 ? 1 : var5.getItem().getCount();
                                                }

                                                var10000 = var8.f(var24, var10002);
                                             }
                                          }

                                          int var10 = var10000;
                                          if (var10 > 0) {
                                             var5.getItem().shrink(var10);
                                          }

                                          if (!var3) {
                                             break label251;
                                          }
                                       }
                                    }

                                    var10000 = var4;
                                 }

                                 label189: {
                                    label253: {
                                       if (!var3) {
                                          if (var10000 != 48) {
                                             var10000 = var4;
                                             if (var3) {
                                                break label189;
                                             }

                                             if (var4 != 50) {
                                                break label253;
                                             }
                                          }

                                          var10000 = (this.minecraft.player.inventoryMenu.getCarried().isEmpty() ? 1 : 0);
                                       }

                                       if (var3) {
                                          break label189;
                                       }

                                       if (var10000 != 0) {
                                          label178: {
                                             ag var12 = var8.s(this.q);
                                             int var13 = this.H(var12.r);
                                             int var11 = this.H(var12.V);
                                             var10000 = var13;
                                             var10001 = var11;
                                             if (!var3) {
                                                if (var13 + var11 == 0) {
                                                   this.X(var4);
                                                   if (!var3) {
                                                      if (var4 != 48) {
                                                         break label178;
                                                      }

                                                      at.b(Component.literal(a).withStyle(ChatFormatting.RED), true);
                                                   }

                                                   if (!var3) {
                                                      break label178;
                                                   }
                                                }

                                                var10000 = var4;
                                                var10001 = 48;
                                             }

                                             if (var10000 == var10001) {
                                                this.X(var4);
                                                this.m = var13;
                                                this.j = var11;
                                                this.y = this.n + 50L;
                                                this.c = true;
                                             }
                                          }

                                          if (!var3) {
                                             break label251;
                                          }
                                       }
                                    }

                                    var10000 = var4;
                                 }

                                 label162:
                                 if (!var3) {
                                    if (var10000 == 49) {
                                       var10000 = (this.minecraft.player.inventoryMenu.getCarried().isEmpty() ? 1 : 0);
                                       if (var3) {
                                          break label162;
                                       }

                                       if (var10000 != 0) {
                                          this.X(var4);
                                          if (!var3) {
                                             break label251;
                                          }
                                       }
                                    }

                                    var10000 = var4;
                                 }

                                 if (!var3) {
                                    if (var10000 < 54) {
                                       var8.x(var4);
                                       if (!var3) {
                                          break label251;
                                       }
                                    }

                                    var10000 = var4;
                                 }

                                 if (!var3) {
                                    if (var10000 < 54) {
                                       break label251;
                                    }

                                    var22 = this;
                                    if (var3) {
                                       break label212;
                                    }

                                    var10000 = (g.s(this.menu, var5).getItem().isEmpty() ? 1 : 0);
                                 }

                                 if (var10000 == 0) {
                                    var22 = this;
                                    if (var3) {
                                       break label212;
                                    }

                                    if (this.minecraft.player.inventoryMenu.getCarried().isEmpty()) {
                                       this.X(var4);
                                    }
                                 }
                              }

                              var22 = this;
                           }

                           if (!var3) {
                              if (var22.minecraft.player == null) {
                                 break label222;
                              }

                              var22 = this;
                           }

                           label134: {
                              var23 = (ChestMenu)var22.menu;
                              ia var26 = this;
                              if (!var3) {
                                 if (this.L.isEmpty()) {
                                    var27 = this.minecraft.player.inventoryMenu.getCarried();
                                    break label134;
                                 }

                                 var26 = this;
                              }

                              var27 = var26.L;
                           }

                           var23.setCarried(var27);
                           if (!var3) {
                              break label222;
                           }
                        }
                     }

                     var4++;
                  }

                  if (!var3) {
                     continue;
                  }
               }

               var10000 = 1;
               break;
            }

            return (var10000 != 0);
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   protected void slotClicked(Slot var1, int var2, int var3, ContainerInput var4) {
   }

   public void onClose() {
      this.minecraft.gui.setScreen(null);
      rb.s(this.q);
   }

   public void removed() {
      this.J();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
