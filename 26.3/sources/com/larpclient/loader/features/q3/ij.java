package com.larpclient.loader.features.q3;

import com.larpclient.gw;
import com.larpclient.m_;
import com.larpclient.loader.uz;
import com.larpclient.module.v3;
import java.util.BitSet;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class ij implements uz {
   private static final int y = 2;
   private static final int I = Integer.MAX_VALUE;
   private com.larpclient.loader.uz.g P;
   private Minecraft g;
   private int A;
   private int i;
   private int p = Integer.MAX_VALUE;
   private int b;
   private int V;
   private ChestMenu k;
   private ItemStack[] F;
   private final BitSet D = new BitSet();
   private boolean H;
   private boolean N;
   private static  String[] a;
   private static  String[] c;

   public void attach(com.larpclient.loader.uz.g var1) {
      this.P = var1;
      this.g = Minecraft.getInstance();
   }

   public void reset() {
      boolean var1 = iq.Mk;
      ij var10000 = this;
      if (!var1) {
         if (this.b > 0) {
            gw.C("ChestStealer", "Chest finished: {} clicks, {} server corrections", new Object[]{this.b, this.V});
         }

         this.A = 0;
         this.i = 0;
         this.p = Integer.MAX_VALUE;
         this.b = 0;
         this.V = 0;
         this.k = null;
         this.F = null;
         this.D.clear();
         this.H = false;
         var10000 = this;
      }

      var10000.N = false;
   }

   private void X(ChestMenu var1, int var2) {
      boolean var3 = iq.Mk;
      if (var1 != this.k) {
         this.reset();
         this.k = var1;
         this.A = 2;
      }

      ij var10000 = this;
      if (!var3) {
         if (!this.T(var1)) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.p > var2) {
            return;
         }

         this.A = Math.max(this.A, var2 + 1);
         var10000 = this;
      }

      var10000.V++;
      gw.a("ChestStealer", "Server corrected the menu; pausing {} ticks", new Object[]{this.A});
   }

   private boolean T(ChestMenu var1) {
      ij var9 = null;
      boolean var2;
      int var6;
      label81: {
         label84: {
            var2 = iq.Mk;
            ij var10000 = this;
            if (!var2) {
               if (this.F == null) {
                  break label84;
               }

               var10000 = this;
            }

            var6 = var10000.F.length;
            if (var2) {
               break label81;
            }

            if (var6 == var1.slots.size()) {
               var6 = 0;
               break label81;
            }
         }

         var6 = 1;
      }

      int var3 = var6;
      var6 = var3;
      if (!var2) {
         if (var3 == 0) {
            int var4 = 0;

            while (var4 < this.F.length) {
               if (var2 != false) {
                  return (var3 != 0);
               }

               label62: {
                  byte var8 = (byte)(ItemStack.matches(this.F[var4], var1.getSlot(var4).getItem()) ? 1 : 0);
                  if (!var2) {
                     if (var8 != 0) {
                        break label62;
                     }

                     var8 = 1;
                  }

                  var3 = var8;
                  if (!var2) {
                     break;
                  }
               }

               var4++;
               if (var2) {
                  break;
               }
            }
         }

         var6 = var3;
      }

      if (var2 != false) {
         return (var6 != 0);
      }

      if (var6 != 0) {
         this.F = new ItemStack[var1.slots.size()];
         int var5 = 0;

         label43: {
            while (var5 < this.F.length) {
               var9 = this;
               if (var2) {
                  break label43;
               }

               this.F[var5] = var1.getSlot(var5).getItem().copy();
               var5++;
               if (var2) {
                  break;
               }
            }

            this.D.clear();
            var9 = this;
         }

         var9.H = false;
      }

      return (var3 != 0);
   }

   private boolean f(ChestMenu var1, ItemStack var2, int var3) {
      int var5 = var3;
      boolean var4 = iq.Mk;

      int var8;
      while (true) {
         if (var5 < var1.slots.size()) {
            label69: {
               Slot var6 = var1.getSlot(var5);
               ItemStack var7 = var6.getItem();
               ItemStack var10000 = var7;
               if (!var4) {
                  var8 = (var7.isEmpty() ? 1 : 0);
                  if (var4) {
                     break;
                  }

                  if (var8 != 0) {
                     Slot var10 = var6;
                     if (!var4) {
                        if (!var6.mayPlace(var2)) {
                           break label69;
                        }

                        var10 = var6;
                     }

                     var8 = var10.getMaxStackSize(var2);
                     if (var4 != false) {
                        return (var8 != 0);
                     }

                     if (var8 > 0) {
                        return true;
                     }
                     break label69;
                  }

                  var10000 = var2;
               }

               if (!var4) {
                  if (!var10000.isStackable()) {
                     break label69;
                  }

                  var10000 = var2;
               }

               if (!var4) {
                  if (!ItemStack.isSameItemSameComponents(var10000, var7)) {
                     break label69;
                  }

                  var10000 = var7;
               }

               var8 = var10000.getCount();
               if (var4 != false) {
                  return (var8 != 0);
               }

               if (var8 < var6.getMaxStackSize(var7)) {
                  return true;
               }
            }

            var5++;
            if (!var4) {
               continue;
            }
         }

         var8 = 0;
         break;
      }

      return (var8 != 0);
   }

   private boolean l() {
      boolean var10000 = iq.Mk;
      Input var2 = this.g.player.getLastSentInput();
      boolean var1 = var10000;
      var10000 = var2.forward();
      if (!var1) {
         if (!var10000) {
            var10000 = var2.backward();
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var2.left();
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var2.right();
                  if (var1) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var2.shift();
                     if (var1) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = this.g.player.isSprinting();
                        if (var1) {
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

   public void tick() {
      boolean var15 = false;
      ij var10000;
      boolean var1 = iq.Mk;
      var10000 = this;
      label158:
      if (!var1) {
         if (this.P.inGame()) {
            var10000 = this;
            if (var1) {
               break label158;
            }

            if (this.g.player.containerMenu instanceof ChestMenu var2 && !var1) {
               int var10 = (v3.v(var2) ? 1 : 0);
               if (!var1) {
                  if (var10 != 0) {
                     this.reset();
                     return;
                  }

                  var10 = m_.M(this.g.player);
               }

               int var9;
               label161: {
                  var9 = var10;
                  var10000 = this;
                  if (!var1) {
                     if (this.p != Integer.MAX_VALUE) {
                        this.p++;
                     }

                     var10000 = this;
                     if (var1) {
                        break label161;
                     }

                     this.i++;
                     this.X(var2, var9);
                     var10000 = this;
                  }

                  if (var10000.A > 0) {
                     this.A--;
                     return;
                  }

                  var10000 = this;
               }

               if (!var1) {
                  if (var10000.g.gameMode == null) {
                     return;
                  }

                  var10000 = this;
               }

               if (!var1) {
                  if (var10000.l()) {
                     var10000 = this;
                     if (!var1) {
                        if (this.N) {
                           return;
                        }

                        var10000 = this;
                     }

                     var10000.N = true;
                     gw.a("ChestStealer", "Waiting for the player to stop moving", new Object[0]);
                     return;
                  }

                  var10000 = this;
               }

               var10000.N = false;
               int var4 = var2.getRowCount() * 9;
               boolean var5 = false;
               int var6 = 0;

               ChestMenu var10001;
               label176: {
                  label163: {
                     label164: {
                        while (true) {
                           if (var6 < var4) {
                              if (var1) {
                                 break;
                              }

                              label130: {
                                 label129: {
                                    Slot var7 = var2.getSlot(var6);
                                    ItemStack var8 = var7.getItem();
                                    if (!var1) {
                                       if (var8.isEmpty()) {
                                          break label129;
                                       }

                                       var5 = true;
                                       if (var1) {
                                          break label130;
                                       }
                                    }

                                    label124:
                                    if (!this.D.get(var6)) {
                                       boolean var13 = var7.mayPickup(this.g.player);
                                       if (!var1) {
                                          if (!var13) {
                                             break label124;
                                          }

                                          var10000 = this;
                                          var10001 = var2;
                                          if (var1) {
                                             break label176;
                                          }

                                          var13 = this.f(var2, var8, var4);
                                       }

                                       if (var13) {
                                          this.D.set(var6);
                                          this.g.gameMode.handleContainerInput(var2.containerId, var6, 0, ContainerInput.QUICK_MOVE, this.g.player);
                                          this.p = 0;
                                          this.b++;
                                          var10000 = this;
                                          var10001 = var2;
                                          break label176;
                                       }
                                    }
                                 }

                                 var6++;
                              }

                              if (!var1) {
                                 continue;
                              }
                           }

                           var15 = var5;
                           if (var1) {
                              break label164;
                           }

                           if (!var5) {
                              var10000 = this;
                              if (!var1) {
                                 if (this.i <= var9) {
                                    return;
                                 }

                                 var10000 = this;
                              }

                              if (!var1) {
                                 if (var10000.p <= var9) {
                                    return;
                                 }

                                 this.g.player.closeContainer();
                                 var10000 = this;
                              }

                              var10000.reset();
                              if (!var1) {
                                 return;
                              }
                           }
                           break;
                        }

                        var10000 = this;
                        if (var1) {
                           break label163;
                        }

                        var15 = this.H;
                     }

                     if (var15) {
                        return;
                     }

                     var10000 = this;
                  }

                  var10000.H = true;
                  gw.a("ChestStealer", "Waiting for inventory capacity or container update", new Object[0]);
                  return;
               }

               var10000.T(var10001);
               this.A = this.P.delay();
               return;
            }
         }

         var10000 = this;
      }

      var10000.reset();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
