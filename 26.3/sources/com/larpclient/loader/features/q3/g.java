package com.larpclient.loader.features.q3;

import com.larpclient.b_;
import com.larpclient.gw;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen.ItemPickerMenu;
import com.larpclient.MinecraftPrivateAccess;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class g {
   private static rd T;
   private static Object D;
   private static int[] W;
   private static int N;
   private static int y;
   private static boolean m;
   private static AbstractContainerMenu r;
   private static AbstractContainerMenu O;
   private static Map<Slot, g.w> K;
   private static Map<Slot, Slot> d;
   private static  SimpleContainer h;
   private static boolean l;
   private static Object C;
   private static long t;
   private static int o;
   private static  String[] a;
   private static  String[] b;

   public static boolean s() {
      return ra.L();
   }

   public static void F() {
      l = true;
   }

   public static long k() {
      return t;
   }

   public static void t() {
      C = null;
      D = null;
      W = null;
      O = null;
      r = null;
      K.clear();
      d.clear();
      o = -1;
      y = -1;
      m = false;
      T = new rd();
      l = true;
   }

   public static boolean d() {
      boolean var10000 = iq.Mk;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      if (var1.player != null) {
         var10000 = iq.N().u();
         if (var0) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public static void P() {
      l = true;
      f();
   }

   private static void f() {
      int var12 = 0;
      boolean var0;
      Minecraft var1;
      Object var9;
      label117: {
         var9 = iq.Mk;
         var1 = Minecraft.getInstance();
         var0 = (boolean)var9;
         var9 = d();
         if (!var0) {
            if (!var9) {
               D = null;
               W = null;
               return;
            }

            var9 = var1.player.containerMenu;
            if (var0) {
               break label117;
            }

            var9 = var1.player.containerMenu.getCarried().isEmpty();
         }

         if (var9) {
            o = -1;
         }

         var9 = (iq)D;
      }

      Minecraft var10001 = var1;
      if (!var0) {
         if (var9 != var1.player) {
            D = var1.player;
            T = new rd();
            W = null;
            y = var1.player.getInventory().getSelectedSlot();
            N = y;
            m = false;
            l = true;
            gw.a(a(10423, 9070), a(10421, -8368), new Object[0]);
         }

         var9 = (iq)C;
         var10001 = var1;
      }

      if (var9 != var10001.player.containerMenu) {
         C = var1.player.containerMenu;
         l = true;
      }

      label104: {
         if (!l) {
            var9 = W;
            if (var0) {
               break label104;
            }

            if (W != null) {
               return;
            }
         }

         var9 = W;
      }

      if (var9 == null || !s()) {
         long var2 = 0L;
         long var4 = 0L;
         int var6 = 0;

         while (true) {
            if (var6 < 36) {
               if (var0) {
                  break;
               }

               label92: {
                  label91: {
                     label90: {
                        label120: {
                           boolean var11 = var1.player.getInventory().getItem(var6).isEmpty();
                           if (!var0) {
                              if (!var11) {
                                 break label90;
                              }

                              var12 = var6;
                              if (var0) {
                                 break label120;
                              }

                              var11 = rb.K(var6);
                           }

                           if (var11) {
                              break label90;
                           }

                           var9 = iq.N();
                           if (var0) {
                              break label92;
                           }

                           var12 = var9.b(var6);
                        }

                        if (var12 == 0) {
                           break label91;
                        }
                     }

                     var2 |= 1L << var6;
                  }

                  var9 = iq.N();
               }

               label73: {
                  int var14 = var6;
                  if (!var0) {
                     if (!var9.s(var6)) {
                        break label73;
                     }

                     var9 = iq.N();
                     var14 = var6;
                  }

                  if (var9.X(var14, var1.player.getInventory().getItem(var6)) == 0) {
                     var4 |= 1L << var6;
                  }
               }

               var6++;
               if (!var0) {
                  continue;
               }
            }

            l = false;
            break;
         }

         int[] var7 = T.C(var2, var4);
         if (!var0) {
            if (var7 == W) {
               return;
            }

            W = var7;
            t++;
            gw.a(a(10423, 9070), a(10422, 27952), new Object[]{t, Long.toHexString(var2), Long.toHexString(var4)});
         }
      }
   }

   public static int Y(int var0) {
      boolean var10000 = iq.Mk;
      f();
      boolean var1 = var10000;
      if (W != null) {
         if (var1) {
            return var0;
         }

         if (var0 >= 0) {
            if (var1) {
               return var0;
            }

            if (var0 < 36) {
               return W[var0];
            }
         }
      }

      return var0;
   }

   public static ItemStack s(int var0) {
      int var10000 = (iq.Mk ? 1 : 0);
      int var2 = Y(var0);
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 < 0) {
            return ItemStack.EMPTY;
         }

         var10000 = var2;
      }

      return H(var10000, Minecraft.getInstance().player.getInventory().getItem(var2));
   }

   public static ItemStack H(int var0, ItemStack var1) {
      boolean var2 = iq.Mk;
      iq var10000 = iq.N();
      if (!var2) {
         if (var10000.s$Z(var0)) {
            return iq.N().j(var0, var1);
         }

         var10000 = iq.N();
      }

      return var10000.U(var0, rb.M(var0, var1));
   }

   public static int j(int var0) {
      int[] var5 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      f();
      boolean var1 = (var10000 != 0);
      var10000 = (d() ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            return var0;
         }

         var10000 = var0;
      }

      label91: {
         label92: {
            if (!var1) {
               if (var10000 != y) {
                  N = var0;
                  m = false;
               }

               var10000 = var0;
               if (var1) {
                  break label92;
               }

               y = var0;
               var10000 = (m ? 1 : 0);
            }

            if (var10000 != 0) {
               var5 = W;
               if (var1) {
                  break label91;
               }

               if (W != null) {
                  var10000 = N;
                  if (var1) {
                     break label92;
                  }

                  if (N >= 0) {
                     var10000 = N;
                     if (var1) {
                        break label92;
                     }

                     if (N < 9) {
                        var5 = W;
                        if (var1) {
                           break label91;
                        }

                        if (W[N] < 0) {
                           return N;
                        }
                     }
                  }
               }
            }

            var10000 = 0;
         }

         if (var1) {
            return var10000;
         }

         m = (var10000 != 0);
         var5 = W;
      }

      if (var5 != null) {
         int var2 = 0;

         while (var2 < 9) {
            var10000 = W[var2];
            if (var1) {
               return var10000;
            }

            label54: {
               if (!var1) {
                  if (var10000 != var0) {
                     break label54;
                  }

                  var10000 = var2;
               }

               N = var10000;
               if (!var1) {
                  break;
               }
            }

            var2++;
            if (var1) {
               break;
            }
         }
      }

      return N;
   }

   public static int y() {
      int var10000 = (iq.Mk ? 1 : 0);
      f();
      boolean var0 = (var10000 != 0);
      int var1 = 0;

      while (true) {
         if (var1 < 36) {
            label53: {
               int[] var3 = W;
               if (!var0) {
                  if (W == null) {
                     var10000 = var1;
                     break label53;
                  }

                  var3 = W;
               }

               var10000 = var3[var1];
            }

            int var2 = var10000;
            var10000 = var2;
            if (var0) {
               break;
            }

            label34:
            if (var2 >= 0) {
               label63: {
                  boolean var6 = Minecraft.getInstance().player.getInventory().getItem(var2).isEmpty();
                  if (!var0) {
                     if (!var6) {
                        break label63;
                     }

                     var6 = iq.N().b(var2);
                  }

                  if (!var0) {
                     if (var6) {
                        break label63;
                     }

                     var10000 = var2;
                     if (var0) {
                        break;
                     }

                     var6 = rb.K(var2);
                  }

                  if (!var6) {
                     break label34;
                  }
               }

               var1++;
               if (!var0) {
                  continue;
               }

               return -1;
            }

            var10000 = var1;
            break;
         }

         return -1;
      }

      return var10000;
   }

   public static void Q(int var0, ItemStack var1, int var2) {
      if (var2 >= 0) {
         T.O(var2, var0);
      }

      P();
   }

   public static void A(int var0, ItemStack var1) {
      Q(var0, var1, y());
   }

   public static Slot s(AbstractContainerMenu var0, Slot var1) {
      Slot var12 = null;
      Slot var13 = null;
      boolean var10000 = iq.Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      var10000 = var0 instanceof ItemPickerMenu;
      if (!var2) {
         if (var10000) {
            var10000 = d();
            if (!var2) {
               if (!var10000) {
                  return var1;
               }

               if (var2) {
                  return var1;
               }

               var10000 = MinecraftPrivateAccess.isCreativeSlotWrapper(var1);
            }

            if (var10000) {
               Slot var8 = (Slot)var1;
               if (var2) {
                  return k(var1, s(var3.player.inventoryMenu, MinecraftPrivateAccess.unwrapCreativeSlot(var8)));
               }

               if (!(MinecraftPrivateAccess.unwrapCreativeSlot(var8) instanceof g.w)) {
                  R(var0);
                  return k(var1, s(var3.player.inventoryMenu, MinecraftPrivateAccess.unwrapCreativeSlot(var8)));
               }
            }

            return var1;
         }

         var10000 = d();
      }

      label161: {
         if (!var2) {
            if (!var10000) {
               return var1;
            }

            if (var2) {
               return var1;
            }

            var10000 = var1 instanceof g.w;
         }

         if (!var10000) {
            if (var2) {
               return var1;
            }

            if (var1.container == var3.player.getInventory()) {
               if (var2) {
                  return var1;
               }

               if (var1.getContainerSlot() >= 0) {
                  var12 = var1;
                  if (var2) {
                     break label161;
                  }

                  if (var1.getContainerSlot() < 36) {
                     var12 = var1;
                     break label161;
                  }
               }
            }
         }

         return var1;
      }

      Slot var5;
      int var4 = Y(var12.getContainerSlot());
      var5 = null;
      label108:
      if (var4 >= 0) {
         Iterator var6 = var0.slots.iterator();

         while (true) {
            Slot var7;
            while (true) {
               if (!var6.hasNext()) {
                  break label108;
               }

               var7 = (Slot)var6.next();
               var13 = var7;
               if (var2) {
                  break;
               }

               if (var7.container == var1.container) {
                  var13 = var7;
                  break;
               }
            }

            if (var2) {
               break;
            }

            if (var13.getContainerSlot() == var4) {
               var13 = var7;
               break;
            }
         }

         var5 = var13;
      }

      Object var14 = r;
      if (!var2) {
         if (r != var0) {
            K.clear();
            d.clear();
            r = var0;
         }

         var14 = K.get(var1);
      }

      g.w var9 = (g.w)var14;
      if (!var2) {
         if (var9 != null) {
            if (var2) {
               return var9;
            }

            if (var9.V == var5) {
               return var9;
            }
         }

         var9 = new g.w(var1, var5);
      }

      K.put(var1, var9);
      return var9;
   }

   private static Slot k(Slot var0, Slot var1) {
      boolean var2 = iq.Mk;
      Slot var3 = d.get(var0);
      if (!var2) {
         if (var3 != null) {
            if (var2) {
               return var3;
            }

            if (MinecraftPrivateAccess.unwrapCreativeSlot(var3) == var1) {
               return var3;
            }
         }

         var3 = MinecraftPrivateAccess.newCreativeSlot(var1, var0.getContainerSlot(), var0.x, var0.y);
         var3.index = var0.index;
      }

      d.put(var0, var3);
      return var3;
   }

   private static void R(AbstractContainerMenu var0) {
      boolean var1 = iq.Mk;
      AbstractContainerMenu var10000 = O;
      if (!var1) {
         if (O == var0) {
            return;
         }

         d.clear();
         var10000 = var0;
      }

      O = var10000;
   }

   public static Slot n(Slot var0) {
      boolean var1 = iq.Mk;
      Slot var10000 = var0;
      if (!var1) {
         if (!(MinecraftPrivateAccess.isCreativeSlotWrapper(var0))) {
            return var0;
         }

         var10000 = var0;
      }

      Slot var2 = (Slot)var10000;
      return MinecraftPrivateAccess.unwrapCreativeSlot(var2);
   }

   public static Slot e(AbstractContainerMenu var0, Slot var1, Set<Slot> var2) {
      AbstractContainerMenu var28 = null;
      AbstractContainerMenu var34 = null;
      int var37 = 0;
      int var38 = 0;
      Set<Slot> var41 = null;
      boolean var3;
      Slot var29;
      label353: {
         label352: {
            label351: {
               var3 = iq.Mk;
               boolean var10000 = d();
               if (!var3) {
                  if (!var10000) {
                     break label351;
                  }

                  var28 = var0;
                  if (var3) {
                     break label352;
                  }

                  var10000 = var0 instanceof ItemPickerMenu;
               }

               if (var10000) {
                  var29 = var1;
                  if (var3) {
                     break label353;
                  }

                  if (MinecraftPrivateAccess.isCreativeSlotWrapper(var1)) {
 Slot var4 = var1;
                     R(var0);
                     InventoryMenu var5 = Minecraft.getInstance().player.inventoryMenu;
                     HashSet var6 = new HashSet();
                     Iterator var7 = var2.iterator();

                     while (true) {
                        if (var7.hasNext()) {
                           var29 = (Slot)var7.next();
                           if (var3) {
                              break;
                           }

                           Slot var8 = var29;
                           var6.add(n(var8));
                           if (!var3) {
                              continue;
                           }
                        }

                        var29 = e(var5, MinecraftPrivateAccess.unwrapCreativeSlot(var4), var6);
                        break;
                     }

                     Slot var20 = var29;
                     if (!var3) {
                        if (var2.isEmpty()) {
                           return k(var1, var20);
                        }

                        var2.clear();
                     }

                     for (Slot slotIter : var6) {
                        var29 = slotIter;
                        if (var3) {
                           return var29;
                        }

                        Slot var9 = var29;

                        for (Slot var11 : var0.slots) {
                           label142: {
                              Slot var12 = s(var0, var11);
                              if (!var3) {
                                 var29 = n(var12);
                                 if (var3) {
                                    return var29;
                                 }

                                 if (var29 != var9) {
                                    break label142;
                                 }

                                 var2.add(var12);
                              }

                              if (!var3) {
                                 break;
                              }
                           }

                           if (var3) {
                              break;
                           }
                        }

                        if (var3) {
                           break;
                        }
                     }

                     return k(var1, var20);
                  }
               }
            }

            var28 = var0;
         }

         var29 = s(var28, var1);
      }

      Slot var17 = var29;
      var29 = var17;
      if (!var3) {
         if (var17 instanceof g.w var47) {
            if (var3) {
               return var47;
            }

            g.w var18 = var47;
            label334:
            if (var18.V == null) {
               label362: {
                  label363: {
                     int var33 = (s() ? 1 : 0);
                     if (!var3) {
                        if (var33 != 0) {
                           break label334;
                        }

                        var34 = var0;
                        if (var3) {
                           break label363;
                        }

                        var33 = var0.containerId;
                     }

                     if (var33 < 0) {
                        break label334;
                     }

                     var34 = var0;
                     if (var3) {
                        break label362;
                     }
                  }

                  if (var34.getCarried().isEmpty()) {
                     break label334;
                  }

                  var34 = var0;
               }

               if (!b_.v(var34.getCarried())) {
                  Inventory var19 = Minecraft.getInstance().player.getInventory();
                  int var21 = 0;

                  label309:
                  while (var21 < 2) {
                     Iterator var23 = var0.slots.iterator();

                     int var25;
                     while (true) {
                        while (true) {
                           Slot var24;
                           while (true) {
                              while (true) {
                                 label252:
                                 while (true) {
                                    Iterator var35 = var23;

                                    while (true) {
                                       if (!var35.hasNext()) {
                                          var21++;
                                          if (!var3) {
                                             continue label309;
                                          }

                                          return var17;
                                       }

                                       var35 = var23;
                                       if (!var3) {
                                          var29 = (Slot)var23.next();
                                          if (var3) {
                                             return var29;
                                          }

                                          var24 = var29;
                                          var25 = var24.getContainerSlot();
                                          if (var24.container == var19) {
                                             var37 = var25;
                                             if (var3) {
                                                break;
                                             }

                                             if (var25 >= 0) {
                                                var37 = var25;
                                                break;
                                             }
                                          }
                                          continue label252;
                                       }
                                    }

                                    if (var3) {
                                       break;
                                    }

                                    if (var37 < 36) {
                                       var37 = (((var24.hasItem() ? 1 : 0) != 0) ? 1 : 0);
                                       break;
                                    }
                                 }

                                 if (var3) {
                                    break;
                                 }

                                 if (var37 == 0) {
                                    var37 = var21;
                                    break;
                                 }
                              }

                              if (var3) {
                                 break;
                              }

                              if (var37 == 0) {
                                 var37 = var25;
                                 if (var3) {
                                    break;
                                 }

                                 if (var25 == o) {
                                    continue;
                                 }
                              }

                              var37 = var21;
                              break;
                           }

                           label374: {
                              label375: {
                                 label290:
                                 if (!var3) {
                                    if (var37 == 1) {
                                       var37 = var25;
                                       if (var3) {
                                          break label290;
                                       }

                                       if (var25 != o) {
                                          continue;
                                       }
                                    }

                                    var38 = var25;
                                    if (var3) {
                                       break label375;
                                    }

                                    var37 = (((Y(var25, var24.getItem()) ? 1 : 0) != 0) ? 1 : 0);
                                 }

                                 if (var37 != 0) {
                                    continue;
                                 }

                                 var29 = var24;
                                 if (var3) {
                                    break label374;
                                 }

                                 var38 = (((var24.mayPlace(var0.getCarried()) ? 1 : 0) != 0) ? 1 : 0);
                              }

                              if (var38 == 0) {
                                 continue;
                              }

                              var29 = var24;
                              if (var3) {
                                 break;
                              }
                           }

                           if (var29.isActive()) {
                              var29 = var24;
                              break;
                           }
                        }

                        int var40 = var29.getMaxStackSize(var0.getCarried());
                        if (!var3) {
                           if (var40 < 1) {
                              continue;
                           }

                           var41 = var2;
                           if (var3) {
                              break;
                           }

                           var40 = var2.stream().anyMatch(var2x -> {
                              boolean var3x = iq.Mk;
                              Slot var10000x = var2x;
                              if (!var3x) {
                                 if (var2x.container != var19) {
                                    return false;
                                 }

                                 var10000x = var2x;
                              }

                              int var4x = var10000x.getContainerSlot();
                              return (boolean)(var3x ? (var4x != 0) : var4x == var25);
                           });
                        }

                        if (var40 == 0) {
                           T.O(var18.F, var25);
                           F();
                           if (var3) {
                              return s(var0, var1);
                           }

                           f();
                           var41 = var2;
                           break;
                        }
                     }

                     if (!var41.isEmpty()) {
                        ArrayList var26 = new ArrayList(var2.size());

                        for (Slot var13 : var2) {
                           if (var3) {
                              return var13;
                           }

                           Slot var14 = var13;
                           label215:
                           if (!var3) {
                              if (var13.container == var19) {
                                 for (Slot var16 : var0.slots) {
                                    if (var3) {
                                       break label215;
                                    }

                                    label381: {
                                       label382: {
                                          var29 = var16;
                                          if (!var3) {
                                             if (var16.container != var19) {
                                                break label381;
                                             }

                                             var29 = var16;
                                             if (var3) {
                                                break label382;
                                             }
                                          }

                                          if (var29.getContainerSlot() < 0) {
                                             break label381;
                                          }

                                          var29 = var16;
                                       }

                                       label383: {
                                          int var44 = var29.getContainerSlot();
                                          if (!var3) {
                                             if (var44 >= 36) {
                                                break label381;
                                             }

                                             var29 = var16;
                                             if (var3) {
                                                break label383;
                                             }

                                             var44 = Y(var16.getContainerSlot());
                                          }

                                          if (var44 != var13.getContainerSlot()) {
                                             break label381;
                                          }

                                          var29 = s(var0, var16);
                                       }

                                       var14 = var29;
                                       if (!var3) {
                                          break;
                                       }
                                    }

                                    if (var3) {
                                       break;
                                    }
                                 }
                              }

                              var26.add(var14);
                           }

                           if (var3) {
                              break;
                           }
                        }

                        var2.clear();
                        var2.addAll(var26);
                     }

                     gw.a(a(10418, -4821), a(10419, 2980), new Object[]{var18.F, var25, var0.containerId});
                     return s(var0, var1);
                  }

                  return var17;
               }
            }
         }

         var29 = var17;
      }

      return var29;
   }

   public static Slot H(AbstractContainerMenu var0, Slot var1) {
      boolean var2 = iq.Mk;
      Slot var10000 = var1;
      if (!var2) {
         if (var1 instanceof g.w var8) {
            if (var2) {
               return var8;
            }

            g.w var3 = var8;
            if (var3.V != null) {
               Iterator var4 = var0.slots.iterator();

               while (true) {
                  if (var4.hasNext()) {
                     var10000 = (Slot)var4.next();
                     if (var2) {
                        break;
                     }

                     label29: {
                        Slot var5 = var10000;
                        var10000 = var5;
                        if (!var2) {
                           if (var5.container != var1.container) {
                              break label29;
                           }

                           var10000 = var5;
                        }

                        if (var10000.getContainerSlot() == var1.getContainerSlot()) {
                           return new g.w(new Slot(var1.container, var3.F, var1.x, var1.y), var5);
                        }
                     }

                     if (!var2) {
                        continue;
                     }
                  }

                  var10000 = var1;
                  break;
               }

               return var10000;
            }
         }

         var10000 = var1;
      }

      return var10000;
   }

   public static void a(Slot var0) {
      boolean var1;
      Slot var3;
      label46: {
         var1 = iq.Mk;
         boolean var10000 = s();
         if (!var1) {
            if (var10000) {
               return;
            }

            var3 = var0;
            if (var1) {
               break label46;
            }

            var10000 = var0 instanceof g.w;
         }

         if (!var10000) {
            return;
         }

         var3 = var0;
      }

      g.w var2 = (g.w)var3;
      if (var2.V != null) {
         label32: {
            label48: {
               boolean var4 = Minecraft.getInstance().player.containerMenu.getCarried().isEmpty();
               if (!var1) {
                  if (!var4) {
                     break label32;
                  }

                  var3 = var2;
                  if (var1) {
                     break label48;
                  }

                  var4 = var2.hasItem();
               }

               if (!var4) {
                  break label32;
               }

               var3 = var2.V;
            }

            o = var3.getContainerSlot();
         }

         T.O(var2.F, var2.V.getContainerSlot());
         F();
      }
   }

   private static boolean Y(int var0, ItemStack var1) {
      boolean var2 = iq.Mk;
      int var10000 = var0;
      if (!var2) {
         if (var0 >= 0) {
            byte var3 = iq.N().s(var0);
            if (var2) {
               return (var3 != 0);
            }

            if (!(var3 != 0)) {
               if (var2) {
                  return (var0 != 0);
               }

               if (!rb.K(var0)) {
                  var3 = (byte)(iq.N().b(var0) ? 1 : 0);
                  if (var2) {
                     return (var3 != 0);
                  }

                  if (var3 == 0) {
                     return false;
                  }
               }
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static boolean e(Slot var0) {
      boolean var1 = iq.Mk;
      Slot var10000 = var0;
      if (!var1) {
         if (!(var0 instanceof g.w)) {
            return false;
         }

         var10000 = var0;
      }

      g.w var2 = (g.w)var10000;
      var10000 = var2;
      if (!var1) {
         if (var2.V == null) {
            return true;
         }

         var10000 = var2.V;
      }

      int var4 = var10000.getContainerSlot();
      return (boolean)(var1 ? (var4 != 0) : Y(var4, var2.V.getItem()));
   }

   public static void h(int var0, int var1) {
      T.O(var0, var1);
      P();
   }

   public static void z(AbstractContainerMenu var0, Slot var1, int var2) {
      net.minecraft.world.item.ItemStack var20 = null;
      boolean var22 = false;
      int var17 = 0;
      int var21 = 0;
      int var24 = 0;
      boolean var3 = iq.Mk;
      if (!s()) {
         Minecraft var4 = Minecraft.getInstance();
         Slot var10000 = var1;
         if (!var3) {
            if (var1 == null) {
               return;
            }

            var10000 = var1;
         }

         if (!e(var10000) && var4.gameMode != null) {
            int var13 = (var0.getCarried().isEmpty() ? 1 : 0);
            if (!var3) {
               if (var13 == 0) {
                  return;
               }

               var13 = Y(var2);
            }

            int var5 = var13;
            Slot var6 = null;

            for (Slot var8 : var0.slots) {
               var10000 = var8;
               if (!var3) {
                  if (var8.container != var4.player.getInventory()) {
                     continue;
                  }

                  var10000 = var8;
               }

               if (!var3) {
                  if (var10000.getContainerSlot() != var5) {
                     continue;
                  }

                  var10000 = var8;
               }

               var6 = var10000;
               break;
            }

            var10000 = var6;
            if (!var3) {
               if (var6 == null) {
                  return;
               }

               var10000 = var6;
            }

            label181: {
               label221: {
                  label222: {
                     LocalPlayer var10001;
                     label223: {
                        label224: {
                           int var16 = var10000.index;
                           if (!var3) {
                              if (var10000.index == var1.index) {
                                 return;
                              }

                              var17 = var5;
                              if (var3) {
                                 break label224;
                              }

                              var16 = (Y(var5, var6.getItem()) ? 1 : 0);
                           }

                           if (var16 != 0) {
                              return;
                           }

                           var10000 = var1;
                           var10001 = var4.player;
                           if (var3) {
                              break label223;
                           }

                           var17 = (((var1.mayPickup(var4.player) ? 1 : 0) != 0) ? 1 : 0);
                        }

                        if (var17 == 0) {
                           return;
                        }

                        var10000 = var6;
                        if (var3) {
                           break label222;
                        }

                        var10001 = var4.player;
                     }

                     if (!var10000.mayPickup(var10001)) {
                        return;
                     }

                     var10000 = var6;
                     if (var3) {
                        break label221;
                     }
                  }

                  if (!var10000.getItem().isEmpty()) {
                     var10000 = var1;
                     if (!var3) {
                        if (!var1.mayPlace(var6.getItem())) {
                           return;
                        }

                        var10000 = var6;
                     }

                     var20 = var10000.getItem();
                     if (var3) {
                        break label181;
                     }

                     if (var20.getCount() > var1.getMaxStackSize(var6.getItem())) {
                        return;
                     }
                  }

                  var10000 = var1;
               }

               var20 = var10000.getItem();
            }

            var21 = (var20.isEmpty() ? 1 : 0);
            label152:
            if (!var3) {
               if (var21 == 0) {
                  var21 = (((var6.mayPlace(var1.getItem()) ? 1 : 0) != 0) ? 1 : 0);
                  if (var3) {
                     break label152;
                  }

                  if (var21 == 0) {
                     return;
                  }
               }

               var21 = var5;
            }

            label129: {
               label228: {
                  label229: {
                     label126: {
                        label125: {
                           label230: {
                              if (!var3) {
                                 if (var21 < 9) {
                                    var22 = iq.N().y(var0, List.of(new com.larpclient.loader.features.q3.ra.d(var1.index, var5, ContainerInput.SWAP)));
                                    if (var3) {
                                       break label229;
                                    }

                                    if (var22) {
                                       break label230;
                                    }

                                    var4.gameMode.handleContainerInput(var0.containerId, var1.index, var5, ContainerInput.SWAP, var4.player);
                                    if (!var3) {
                                       break label230;
                                    }
                                 }

                                 var21 = 0;
                              }

                              int var11 = var21;

                              label113: {
                                 while (var1.container == var4.player.getInventory()) {
                                    var10000 = var1;
                                    if (var3) {
                                       break label126;
                                    }

                                    var24 = var1.getContainerSlot();
                                    if (var3) {
                                       break label113;
                                    }

                                    if (var24 != var11) {
                                       break;
                                    }

                                    var11++;
                                    if (var3) {
                                       break;
                                    }
                                 }

                                 var24 = var11;
                              }

                              int var12 = var24;
                              Slot var9 = var6;
                              if (iq.N().s(var12)) {
                                 return;
                              }

                              List var10 = List.of(
                                 new com.larpclient.loader.features.q3.ra.d(var1.index, var12, ContainerInput.SWAP),
                                 new com.larpclient.loader.features.q3.ra.d(var9.index, var12, ContainerInput.SWAP),
                                 new com.larpclient.loader.features.q3.ra.d(var1.index, var12, ContainerInput.SWAP)
                              );
                              if (var3) {
                                 break label125;
                              }

                              if (!iq.N().y(var0, var10)) {
                                 ra.B(var0, a(10420, 13731), var10, g::F, g::F);
                              }
                           }

                           T.O(var2, var5);
                        }

                        var10000 = var1;
                     }

                     if (var3) {
                        break label228;
                     }

                     var22 = var10000 instanceof g.w;
                  }

                  if (var22) {
                     a(var1);
                     if (!var3) {
                        break label129;
                     }
                  }

                  var10000 = var1;
               }

               if (var10000.container == var4.player.getInventory()) {
                  T.O(var1.getContainerSlot(), var1.getContainerSlot());
               }
            }

            P();
         }
      }
   }

   public static void U(int var0) {
      com.larpclient.loader.features.q3.iq var12 = null;
      net.minecraft.world.entity.player.Inventory var15 = null;
      boolean var1 = iq.Mk;
      if (!s()) {
         Minecraft var2 = Minecraft.getInstance();
         int var10000 = (d() ? 1 : 0);
         if (!var1) {
            if (var10000 == 0) {
               var2.player.getInventory().setSelectedSlot(var0);
               return;
            }

            var10000 = Y(var0);
         }

         label196: {
            int var3 = var10000;
            if (!var1) {
               if (var3 < 0) {
                  int var6 = 0;

                  label221: {
                     int var7;
                     label134: {
                        while (var6 < 36) {
                           if (var1) {
                              break label221;
                           }

                           label130: {
                              label201: {
                                 var10000 = var6;
                                 if (!var1) {
                                    if (Y(var6, var2.player.getInventory().getItem(var6))) {
                                       break label201;
                                    }

                                    var10000 = (var2.player.getInventory().getItem(var6).isEmpty() ? 1 : 0);
                                 }

                                 if (!var1) {
                                    if (var10000 == 0) {
                                       break label201;
                                    }

                                    var10000 = var6;
                                 }

                                 var7 = var10000;
                                 if (var1) {
                                    return;
                                 }

                                 if (var6 < 9) {
                                    break label134;
                                 }

                                 var7 = var0;
                                 if (var1) {
                                    break label130;
                                 }

                                 if (iq.N().s(var6, var7)) {
                                    T.x(var6, var7);
                                    T.O(var0, var7);
                                    break label130;
                                 }
                              }

                              var6++;
                              if (!var1) {
                                 continue;
                              }
                              break;
                           }

                           F();
                           break label134;
                        }

                        var6 = var0;
                        break label221;
                     }

                     var2.player.getInventory().setSelectedSlot(var7);
                     y = var7;
                     N = var0;
                     m = true;
                     return;
                  }

                  int var8 = 0;

                  while (true) {
                     label98:
                     if (var8 < 9) {
                        var10000 = iq.N().s(var8);
                        if (var1) {
                           break;
                        }

                        label95: {
                           if (!var1) {
                              if (var10000 == 0) {
                                 break label95;
                              }

                              var10000 = var8;
                           }

                           var6 = var10000;
                           if (!var1) {
                              break label98;
                           }
                        }

                        var8++;
                        if (!var1) {
                           continue;
                        }
                     }

                     var2.player.getInventory().setSelectedSlot(var6);
                     y = var6;
                     N = var0;
                     var10000 = 1;
                     break;
                  }

                  m = (var10000 != 0);
                  return;
               }

               var10000 = 0;
               if (var1) {
                  break label196;
               }

               m = false;
            }

            if (var3 >= 9) {
               Minecraft var10 = var2;
               if (!var1) {
                  if (var2.gameMode == null) {
                     return;
                  }

                  var10 = var2;
               }

               if (!var1) {
                  if (var10.player.containerMenu != var2.player.inventoryMenu) {
                     return;
                  }

                  var10 = var2;
               }

               int var11 = (var10.player.inventoryMenu.getCarried().isEmpty() ? 1 : 0);
               if (!var1) {
                  if (var11 == 0) {
                     return;
                  }

                  var11 = 0;
               }

               int var4 = var11;

               while (true) {
                  if (var4 < 9) {
                     if (var1) {
                        return;
                     }

                     var12 = iq.N();
                     if (var1) {
                        break;
                     }

                     if (!var12.s$Z(var4)) {
                        var12 = iq.N();
                        break;
                     }

                     var4++;
                     if (!var1) {
                        continue;
                     }
                  }

                  var11 = (iq.N().s(var3, var0) ? 1 : 0);
                  if (!var1) {
                     if (var11 == 0) {
                        return;
                     }

                     T.x(var3, var0);
                     T.O(var0, var0);
                     var2.player.getInventory().setSelectedSlot(var0);
                     y = var0;
                     var11 = var0;
                  }

                  N = var11;
                  P();
                  return;
               }

               int var18;
               label207: {
                  iq var5 = var12;
                  ItemStack var14 = var2.player.getInventory().getItem(var3);
                  Item var10001 = Items.BONE;
                  if (!var1) {
                     if (var14.is(Items.BONE)) {
                        var5.s(var4);
                     }

                     var15 = var2.player.getInventory();
                     var18 = var4;
                     if (var1) {
                        break label207;
                     }

                     var14 = var15.getItem(var4);
                     var10001 = Items.BONE;
                  }

                  if (var14.is(var10001)) {
                     var5.s$V(var3);
                  }

                  var2.gameMode.handleContainerInput(0, var3, var4, ContainerInput.SWAP, var2.player);
                  T.x(var3, var4);
                  F();
                  var15 = var2.player.getInventory();
                  var18 = var4;
               }

               var15.setSelectedSlot(var18);
               y = var4;
               N = var0;
               return;
            }

            var2.player.getInventory().setSelectedSlot(var3);
            y = var3;
            var10000 = var0;
         }

         N = var10000;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class w extends Slot {
      private final Slot V;
      private final int F;

      w(Slot var1, Slot var2) {
         int var4;
         g.w var10000;
         label23: {
            boolean var3 = iq.Mk;
            super((Container)(var2 == null ? g.h : var2.container), var2 == null ? 0 : var2.getContainerSlot(), var1.x, var1.y);
            this.V = var2;
            var10000 = this;
            Slot var10001 = var1;
            if (!var3) {
               this.F = var1.getContainerSlot();
               var10000 = this;
               if (var2 == null) {
                  var4 = -1;
                  break label23;
               }

               var10001 = var2;
            }

            var4 = var10001.index;
         }

         var10000.index = var4;
      }

      public ItemStack getItem() {
         boolean var1 = iq.Mk;
         Slot var10000 = this;
         if (!var1) {
            if (this.V == null) {
               return ItemStack.EMPTY;
            }

            var10000 = this.V;
         }

         return g.H(var10000.getContainerSlot(), this.V.getItem());
      }

      public boolean mayPlace(ItemStack var1) {
         boolean var2 = iq.Mk;
         Slot var10000 = this;
         if (!var2) {
            if (this.V == null) {
               return false;
            }

            var10000 = this;
         }

         if (!var2) {
            if (g.e(var10000)) {
               return false;
            }

            var10000 = this.V;
         }

         boolean var3 = var10000.mayPlace(var1);
         return var2 ? var3 : var3;
      }

      public boolean mayPickup(Player var1) {
         boolean var2;
         Slot var10000;
         label40: {
            var2 = iq.Mk;
            var10000 = this;
            if (!var2) {
               if (this.V == null) {
                  return false;
               }

               var10000 = this;
               if (var2) {
                  break label40;
               }
            }

            if (g.e(var10000)) {
               int var3 = iq.N().X(this.V.getContainerSlot(), this.V.getItem());
               if (var2) {
                  return (boolean)(var2 ? (var3 != 0) : var3 != 0);
               }

               if (var3 <= 0) {
                  return false;
               }
            }

            var10000 = this.V;
         }

         byte var4 = (byte)(var10000.mayPickup(var1) ? 1 : 0);
         return (boolean)(var2 ? (var4 != 0) : var4 != 0);
      }

      public int getMaxStackSize() {
         boolean var1 = iq.Mk;
         Slot var10000 = this;
         if (!var1) {
            if (this.V == null) {
               return 0;
            }

            var10000 = this.V;
         }

         return var10000.getMaxStackSize();
      }

      public int getMaxStackSize(ItemStack var1) {
         boolean var2 = iq.Mk;
         Slot var10000 = this;
         if (!var2) {
            if (this.V == null) {
               return 0;
            }

            var10000 = this.V;
         }

         return var10000.getMaxStackSize(var1);
      }

      public boolean isActive() {
         boolean var1 = iq.Mk;
         Slot var10000 = this;
         if (!var1) {
            if (this.V == null) {
               return false;
            }

            var10000 = this.V;
         }

         boolean var2 = var10000.isActive();
         return var1 ? var2 : var2;
      }

      public Identifier getNoItemIcon() {
         boolean var1 = iq.Mk;
         Slot var10000 = this;
         if (!var1) {
            if (this.V == null) {
               return null;
            }

            var10000 = this.V;
         }

         return var10000.getNoItemIcon();
      }

      public boolean isFake() {
         boolean var1 = iq.Mk;
         Slot var10000 = this;
         if (!var1) {
            if (this.V == null) {
               return false;
            }

            var10000 = this.V;
         }

         boolean var2 = var10000.isFake();
         return var1 ? var2 : var2;
      }
   }

   public static class SlotWrapper extends Slot {
      public final Slot target;
      public SlotWrapper(Slot target,int slot,int x,int y) {
         super(target.container,slot,x,y); this.target=target;
      }
   }
}
