package com.larpclient.loader.features.q3;

import com.larpclient.ag;
import com.larpclient.at;
import com.larpclient.b_;
import com.larpclient.gw;
import com.larpclient.loader.features.q3.io.j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;

public final class rb {
   private static Map<Integer, ItemStack> D;
   private static Map<Item, Integer> f;
   private static Map<Item, Integer> g;
   private static Object F;
   private static Object n;
   private static BlockPos U;
   private static AbstractContainerMenu i;
   private static boolean c;
   private static boolean K;
   private static boolean G;
   private static boolean r;
   private static boolean u;
   private static boolean s;
   private static int I;
   private static int E;
   private static int w;
   private static int T;
   private static int O;
   private static int P;
   private static int H;
   private static int S;
   private static Item j;
   private static boolean d;
   private static  String[] a;
   private static  String[] b;

   public static boolean K(int var0) {
      return D.containsKey(var0);
   }

   public static int m(Item var0) {
      int var2 = 0;
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      Iterator var3 = D.values().iterator();
      boolean var1 = (var10000 != 0);

      while (true) {
         if (var3.hasNext()) {
            ItemStack var4 = (ItemStack)var3.next();
            var10000 = (((var4.is(var0) ? 1 : 0) != 0) ? 1 : 0);
            if (var1) {
               break;
            }

            label21: {
               if (!var1) {
                  if (var10000 == 0) {
                     break label21;
                  }

                  var10000 = var2 + var4.getCount();
               }

               var2 = var10000;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public static ItemStack M(int var0, ItemStack var1) {
      ItemStack var10 = null;
      boolean var2 = iq.Mk;
      ItemStack var10000 = var1;
      if (!var2) {
         if (!var1.isEmpty()) {
            return var1;
         }

         var10000 = D.get(var0);
      }

      ItemStack var3 = var10000;
      Object var8 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1;
         }

         var8 = g.getOrDefault(var3.getItem(), 0);
      }

      int var4 = (Integer)var8;
      Iterator var5 = D.entrySet().iterator();

      while (true) {
         if (var5.hasNext()) {
            Entry var6 = (Entry)var5.next();
            var8 = var6.getValue();
            if (!var2) {
               var10 = (ItemStack)var8;
               if (var2) {
                  break;
               }

               if (!var10.is(var3.getItem())) {
                  continue;
               }

               var8 = var6.getKey();
            }

            int var11 = (Integer)var8;
            if (!var2) {
               if (var11 == var0) {
                  int var7 = var3.getCount() - Math.min(var4, var3.getCount());
                  return var7 <= 0 ? var1 : b_.P(new ItemStack(var3.getItem(), var7));
               }

               var11 = Math.max(0, var4 - ((ItemStack)var6.getValue()).getCount());
            }

            var4 = var11;
            if (!var2) {
               continue;
            }
         }

         var10 = var1;
         break;
      }

      return var10;
   }

   public static int f(Item var0, int var1) {
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (var10000 != 0);
      var10000 = (c ? 1 : 0);
      if (!var2) {
         if (!c) {
            if (var2) {
               return var1;
            }

            if (var1 > 0) {
               var10000 = (ag.y(var0) ? 1 : 0);
               if (var2) {
                  return var10000;
               }

               label139:
               if (var10000 != 0) {
                  Minecraft var9 = var3;
                  if (!var2) {
                     if (var3.player == null) {
                        break label139;
                     }

                     var9 = var3;
                  }

                  if (!var2) {
                     if (var9.player.containerMenu != var3.player.inventoryMenu) {
                        break label139;
                     }

                     var9 = var3;
                  }

                  var10000 = (byte)var9.player.inventoryMenu;
                  if (!var2) {
                     if (!var9.player.inventoryMenu.getCarried().isEmpty()) {
                        break label139;
                     }

                     var10000 = (byte)F;
                  }

                  label119: {
                     label118: {
                        if (!var2) {
                           if (var10000 != var3.player) {
                              break label118;
                           }

                           var10000 = (byte)n;
                        }

                        if (var10000 == var3.level) {
                           break label119;
                        }
                     }

                     j();
                  }

                  F = var3.player;
                  n = var3.level;
                  int var4 = 0;

                  int var5;
                  ItemStack var6;
                  label108: {
                     while (true) {
                        if (var4 < 36) {
                           if (var2) {
                              return var4;
                           }

                           var5 = com.larpclient.loader.features.q3.g.Y(var4);
                           if (!var2) {
                              label100:
                              if (var5 >= 0) {
                                 label156: {
                                    boolean var12 = iq.N().s(var5);
                                    if (!var2) {
                                       if (var12) {
                                          break label100;
                                       }

                                       var13 = var3.player.getInventory();
                                       if (var2) {
                                          break label156;
                                       }

                                       var12 = var13.getItem(var5).isEmpty();
                                    }

                                    if (!var12) {
                                       break label100;
                                    }

                                    var13 = D.get(var5);
                                 }

                                 var6 = (ItemStack)var13;
                                 ItemStack var14 = var6;
                                 if (!var2) {
                                    if (var6 == null) {
                                       break;
                                    }

                                    var14 = var6;
                                 }

                                 if (!var2) {
                                    if (!var14.is(var0)) {
                                       break label100;
                                    }

                                    var14 = var6;
                                 }

                                 var10000 = var14.getCount();
                                 if (var2) {
                                    break label108;
                                 }

                                 if (var10000 < 64) {
                                    break;
                                 }
                              }

                              var4++;
                           }

                           if (!var2) {
                              continue;
                           }
                        }

                        return 0;
                     }

                     var10000 = var1;
                  }

                  int var16;
                  label67: {
                     ItemStack var10002 = var6;
                     if (!var2) {
                        if (var6 == null) {
                           var16 = 0;
                           break label67;
                        }

                        var10002 = var6;
                     }

                     var16 = var10002.getCount();
                  }

                  int var7 = Math.min(var10000, 64 - var16);
                  D.put(var5, new ItemStack(var0, var7 + (var6 == null ? 0 : var6.getCount())));
                  com.larpclient.loader.features.q3.g.h(var4, var5);
                  return var7;
               }
            }
         }

         var10000 = (byte)0;
      }

      return var10000;
   }

   public static void V() {
      s(null);
   }

   public static void s(BlockPos var0) {
      net.minecraft.core.BlockPos var8 = null;
      java.util.Map<net.minecraft.world.item.Item,java.lang.Integer> var9 = null;
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      var10000 = D.isEmpty();
      if (!var1) {
         if (var10000) {
            return;
         }

         var10000 = c;
      }

      if (!var10000) {
         Minecraft var6 = var2;
         if (!var1) {
            if (var2.player == null) {
               return;
            }

            var6 = var2;
         }

         label48: {
            if (!var1) {
               if (var6.player.containerMenu != var2.player.inventoryMenu) {
                  break label48;
               }

               var6 = var2;
            }

            if (var6.player.inventoryMenu.getCarried().isEmpty()) {
               label41: {
                  f.clear();
                  BlockPos var7 = var0;
                  if (!var1) {
                     if (var0 == null) {
                        var8 = null;
                        break label41;
                     }

                     var7 = var0;
                  }

                  var8 = var7.immutable();
               }

               U = var8;
               Iterator var3 = D.values().iterator();

               while (true) {
                  if (var3.hasNext()) {
                     ItemStack var4 = (ItemStack)var3.next();
                     var9 = f;
                     if (var1) {
                        break;
                     }

                     f.merge(var4.getItem(), var4.getCount(), Integer::sum);
                     if (!var1) {
                        continue;
                     }
                  }

                  var9 = f;
                  break;
               }

               var9.replaceAll((var0x, var1x) -> io.B(var1x));
               K = true;
               c = true;
               w = I + 120;
               E = I + 100;
               var2.player.connection.sendCommand("shop");
               return;
            }
         }

         X("Empty your cursor before withdrawing loot.");
      }
   }

   public static boolean V(ClientboundOpenScreenPacket var0) {
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      var10000 = var2.isSameThread();
      if (!var1) {
         if (var10000) {
            if (var1) {
               return K;
            }

            label59:
            if (K) {
               Minecraft var5 = var2;
               if (!var1) {
                  if (var2.player == null) {
                     break label59;
                  }

                  var5 = var2;
               }

               label69: {
                  if (!var1) {
                     if (var5.gui.screen() != null) {
                        break label69;
                     }

                     var5 = var2;
                  }

                  if (!var1) {
                     if (var5.player != F) {
                        break label69;
                     }

                     var5 = var2;
                  }

                  if (var5.level == n) {
                     if (var1 != false) {
                        return (I != 0);
                     }

                     if (I <= E) {
                        AbstractContainerMenu var3 = var0.getType().create(var0.getContainerId(), var2.player.getInventory());
                        if (!var1) {
                           if (!(var3 instanceof ChestMenu)) {
                              X("Unsupported shop menu.");
                              return false;
                           }

                           i = var3;
                           var2.player.containerMenu = var3;
                           K = false;
                           E = I + 100;
                        }

                        return true;
                     }
                  }
               }

               X("Shop purchase stopped: another screen opened or the request expired.");
               return false;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public static void W() {
      boolean var0;
      int var1;
      label42: {
         var0 = iq.Mk;
         boolean var10000 = Minecraft.getInstance().isSameThread();
         if (!var0) {
            if (!var10000) {
               return;
            }

            var1 = T;
            if (var0) {
               break label42;
            }

            T++;
            var10000 = c;
         }

         if (!var10000) {
            return;
         }

         var1 = (G ? 1 : 0);
      }

      if (!var0) {
         if (var1 == 0) {
            return;
         }

         var1 = (s ? 1 : 0);
      }

      if (!var0) {
         if (var1 != 0) {
            return;
         }

         var1 = 1;
      }

      s = (var1 != 0);
      re.f(0L, () -> {
         boolean var0x = iq.Mk;
         boolean var10000x = false;
         if (!var0x) {
            s = false;
            if (!c) {
               return;
            }

            var10000x = G;
         }

         if (var10000x) {
            P(Minecraft.getInstance());
         }
      });
   }

   public static boolean P() {
      boolean var0 = iq.Mk;
      int var10000 = (Minecraft.getInstance().isSameThread() ? 1 : 0);
      if (!var0) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = I;
      }

      return (boolean)(var0 ? (var10000 != 0) : var10000 < w);
   }

   public static boolean D(Component var0, boolean var1) {
      boolean var2 = iq.Mk;
      boolean var10000 = P();
      if (!var2) {
         if (var10000) {
            String var3;
            var3 = var0.getString().toLowerCase(Locale.ROOT);
            var10000 = var3.contains("not enough");
            label116:
            if (!var2) {
               if (!var10000) {
                  var10000 = var3.contains("insufficient");
                  if (var2) {
                     break label116;
                  }

                  if (!var10000) {
                     var10000 = var3.contains("inventory full");
                     if (var2) {
                        break label116;
                     }

                     if (!var10000) {
                        var10000 = var3.contains("inventory is full");
                        if (var2) {
                           break label116;
                        }

                        if (!var10000) {
                           var10000 = var3.contains("cannot afford");
                           if (var2) {
                              break label116;
                           }

                           if (!var10000) {
                              var10000 = var3.contains("can't afford");
                              if (var2) {
                                 break label116;
                              }

                              if (!var10000) {
                                 var10000 = false;
                                 break label116;
                              }
                           }
                        }
                     }
                  }
               }

               var10000 = true;
            }

            boolean var4;
            var4 = var10000;
            var10000 = var4;
            label96:
            if (!var2) {
               if (!var4) {
                  var10000 = var3.contains("bought");
                  if (var2) {
                     break label96;
                  }

                  if (!var10000) {
                     var10000 = var3.contains("purchas");
                     if (var2) {
                        break label96;
                     }

                     if (!var10000) {
                        var10000 = var3.contains("paid");
                        if (var2) {
                           break label96;
                        }

                        if (!var10000) {
                           var10000 = var3.contains("shop");
                           if (var2) {
                              break label96;
                           }

                           if (!var10000) {
                              var10000 = var3.contains("received");
                              if (var2) {
                                 break label96;
                              }

                              if (!var10000) {
                                 var10000 = var3.contains("successfully");
                                 if (var2) {
                                    break label96;
                                 }

                                 if (!var10000) {
                                    var10000 = var3.contains("deducted");
                                    if (var2) {
                                       break label96;
                                    }

                                    if (!var10000) {
                                       var10000 = false;
                                       break label96;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               var10000 = true;
            }

            boolean var5;
            var5 = var10000;
            var10000 = var4;
            label70:
            if (!var2) {
               if (var4) {
                  var10000 = c;
                  if (var2) {
                     break label70;
                  }

                  if (c) {
                     X("Shop purchase failed; remaining withdrawals cancelled.");
                  }
               }

               var10000 = var1;
            }

            if (!var2) {
               if (!var10000) {
                  if (var2) {
                     return var5;
                  }

                  if (!var5) {
                     return false;
                  }
               }

               var10000 = true;
            }

            return var10000;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static void I(Minecraft var0) {
      I++;
      P(var0);
   }

   private static void P(Minecraft var0) {
      net.minecraft.world.item.Item var20 = null;
      Minecraft var10 = null;
      Slot var15 = null;
      label294: {
         boolean var1;
         boolean var7;
         label266: {
            label270: {
               var1 = iq.Mk;
               var7 = (boolean)F;
               if (!var1) {
                  if (F == null) {
                     break label270;
                  }

                  var7 = (boolean)F;
               }

               if (!var1) {
                  if (var7 != var0.player) {
                     break label294;
                  }

                  var7 = (boolean)n;
               }

               if (var7 != var0.level) {
                  break label294;
               }

               var7 = iq.N().u();
               if (var1) {
                  break label266;
               }

               if (!var7) {
                  break label294;
               }
            }

            var7 = c;
         }

         if (!var1) {
            if (var7) {
               label271: {
                  Minecraft var8 = var0;
                  if (!var1) {
                     if (var0.player == null) {
                        break label271;
                     }

                     var8 = var0;
                  }

                  if (!var1) {
                     if (var8.gameMode == null) {
                        break label271;
                     }

                     var8 = var0;
                  }

                  label272: {
                     label273: {
                        Gui var9 = var8.gui;
                        if (!var1) {
                           if (var8.gui.screen() instanceof InventoryScreen) {
                              u = true;
                              var0.gui.setScreen(null);
                           }

                           var10 = var0;
                           if (var1) {
                              break label273;
                           }

                           var9 = var0.gui;
                        }

                        if (var9.screen() != null) {
                           break label272;
                        }

                        var10 = var0;
                     }

                     var7 = var10.player.isDeadOrDying();
                     if (!var1) {
                        if (var7 != false) {
                           break label272;
                        }

                        var7 = I;
                     }

                     if (!var1) {
                        if ((var7 ? 1 : 0) > E) {
                           X(d ? "Shop purchase stopped: cannot read the server price (details in latest.log)." : "Shop purchase timed out; no retry was sent.");
                           return;
                        }

                        var7 = K;
                     }

                     if (!var1) {
                        if (var7 != false) {
                           return;
                        }

                        var7 = r;
                     }

                     if (var7 != false) {
                        z(var0);
                        return;
                     }

                     label207: {
                        AbstractContainerMenu var12 = i;
                        if (!var1) {
                           if (i == null) {
                              break label207;
                           }

                           var12 = var0.player.containerMenu;
                        }

                        if (var12 == i) {
                           label276: {
                              var7 = G;
                              if (!var1) {
                                 if (!G) {
                                    break label276;
                                 }

                                 var7 = T;
                              }

                              if (!var1) {
                                 if ((var7 ? 1 : 0) <= O) {
                                    return;
                                 }

                                 var7 = E(j);
                              }

                              label277: {
                                 if (!var1) {
                                    if ((var7 ? 1 : 0) < P + 64) {
                                       return;
                                    }

                                    ItemStack var14 = i.getCarried();
                                    if (var1) {
                                       break label277;
                                    }

                                    var7 = var14.isEmpty();
                                 }

                                 if (var7 == false) {
                                    return;
                                 }

                                 f.computeIfPresent(j, (var0x, var1x) -> var1x - 1);
                                 g.merge(j, 64, Integer::sum);
                              }

                              w = I + 20;
                              G = false;
                              E = I + 100;
                           }

                           j = f.entrySet().stream().filter(var0x -> {
                              boolean var1x = iq.Mk;
                              int var10000x = var0x.getValue();
                              if (!var1x) {
                                 var10000x = var10000x > 0 ? 1 : 0;
                              }

                              return (var10000x != 0);
                           }).map(Entry::getKey).findFirst().orElse(null);
                           if (!var1) {
                              if (j != null) {
                                 Iterator var2 = i.slots.iterator();

                                 List var5;
                                 j var6;
                                 do {
                                    Slot var3;
                                    while (true) {
                                       while (true) {
                                          if (!var2.hasNext()) {
                                             return;
                                          }

                                          var3 = (Slot)var2.next();
                                          var15 = var3;
                                          if (var1) {
                                             break;
                                          }

                                          if (var3.container != var0.player.getInventory()) {
                                             var15 = var3;
                                             break;
                                          }
                                       }

                                       if (var1) {
                                          break;
                                       }

                                       if (var15.getItem().is(j)) {
                                          var15 = var3.getItem().get(DataComponents.LORE);
                                          break;
                                       }
                                    }

                                    label160: {
                                       ItemLore var4 = (ItemLore)var15;
                                       ItemLore var16 = var4;
                                       if (!var1) {
                                          if (var4 == null) {
                                             var17 = List.of();
                                             break label160;
                                          }

                                          var16 = var4;
                                       }

                                       var17 = var16.lines().stream().map(Component::getString).toList();
                                    }

                                    var5 = var17;
                                    var6 = io.t(var5);
                                    j var18 = var6;
                                    if (!var1) {
                                       if (var6 == com.larpclient.loader.features.q3.io.j.K) {
                                          label138: {
                                             label284: {
                                                var7 = i.getCarried().isEmpty();
                                                if (!var1) {
                                                   if (var7 == false) {
                                                      break label138;
                                                   }

                                                   var20 = j;
                                                   if (var1) {
                                                      break label284;
                                                   }

                                                   var7 = L(j);
                                                }

                                                if ((var7 ? 1 : 0) < 64) {
                                                   break label138;
                                                }

                                                d = false;
                                                var20 = j;
                                             }

                                             P = E(var20);
                                             O = T;
                                             G = true;
                                             w = I + 120;
                                             E = I + 100;
                                             var0.gameMode.handleContainerInput(i.containerId, var3.index, 0, ContainerInput.PICKUP, var0.player);
                                             return;
                                          }

                                          X("Shop purchase stopped: inventory or cursor is full.");
                                          return;
                                       }

                                       var18 = var6;
                                    }

                                    if (!var1) {
                                       if (var18 == com.larpclient.loader.features.q3.io.j.X && !d) {
                                          gw.b("FakeSpawner", "Waiting for shop price for {}. Server lore: {}", new Object[]{BuiltInRegistries.ITEM.getKey(j), var5});
                                       }

                                       var18 = var6;
                                    }

                                    if (var18 != com.larpclient.loader.features.q3.io.j.X) {
                                       break;
                                    }

                                    d = true;
                                 } while (!var1);

                                 gw.b("FakeSpawner", "Purchase blocked for {}: {}. Server lore: {}", new Object[]{BuiltInRegistries.ITEM.getKey(j), var6, var5});
                                 X("Shop purchase blocked: server listing is above $3M.");
                                 return;
                              }

                              var0.player.closeContainer();
                              i = null;
                              r = true;
                              E = I + 100;
                           }

                           return;
                        }
                     }

                     X("Shop closed before purchases completed.");
                     return;
                  }

                  X("Shop purchase cancelled.");
                  return;
               }

               j();
               return;
            }

            var7 = D.isEmpty();
         }

         if (!var1) {
            if (var7) {
               return;
            }

            var7 = var0.gui.screen() instanceof ia;
         }

         if (!var7) {
            j();
         }

         return;
      }

      X(null);
      w = 0;
   }

   private static int E(Item var0) {
      int var10000 = (iq.Mk ? 1 : 0);
      Inventory var2 = Minecraft.getInstance().player.getInventory();
      boolean var1 = (var10000 != 0);
      int var3 = 0;
      int var4 = 0;

      while (true) {
         if (var4 < 36) {
            var10000 = (var2.getItem(var4).is(var0) ? 1 : 0);
            if (var1) {
               break;
            }

            label21: {
               if (!var1) {
                  if (var10000 == 0) {
                     break label21;
                  }

                  var10000 = var3 + var2.getItem(var4).getCount();
               }

               var3 = var10000;
            }

            var4++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private static int L(Item var0) {
      Inventory var2 = Minecraft.getInstance().player.getInventory();
      int var3 = 0;
      int var4 = 0;
      boolean var1 = iq.Mk;

      int var10000;
      while (true) {
         if (var4 < 36) {
            var10000 = iq.N().s(var4);
            if (var1) {
               break;
            }

            label33:
            if (var10000 == 0) {
               ItemStack var5 = var2.getItem(var4);
               ItemStack var6 = var5;
               if (!var1) {
                  if (var5.isEmpty()) {
                     var3 += 64;
                     if (!var1) {
                        break label33;
                     }
                  }

                  var6 = (var5 ? 1 : 0);
               }

               var10000 = (var6.is(var0) ? 1 : 0);
               if (!var1) {
                  if (var10000 == 0) {
                     break label33;
                  }

                  var10000 = var3 + Math.max(0, var5.getMaxStackSize() - var5.getCount());
               }

               var3 = var10000;
            }

            var4++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private static int O(int var0) {
      boolean var1 = iq.Mk;
      int var10000 = var0;
      if (!var1) {
         var10000 = var0 < 9 ? var0 + 36 : var0;
      }

      return var10000;
   }

   private static void z(Minecraft var0) {

      java.util.Map<java.lang.Integer,net.minecraft.world.item.ItemStack> var18 = null;
      net.minecraft.world.item.ItemStack var19 = null;
      ItemStack var15 = null;
      boolean var1 = iq.Mk;
      if (var0.player.containerMenu != var0.player.inventoryMenu) {
         X("Inventory changed; purchased loot kept.");
      } else {
         int var10000 = (ra.L() ? 1 : 0);
         if (!var1) {
            if (var10000 != 0) {
               return;
            }

            var10000 = H;
         }

         if (!var1) {
            if (var10000 >= 0) {
               ItemStack var13 = var0.player.getInventory().getItem(H);
               if (!var1) {
                  if (var13.getCount() < S) {
                     return;
                  }

                  var13 = var0.player.inventoryMenu.getCarried();
               }

               byte var14 = (byte)(var13.isEmpty() ? 1 : 0);
               if (!var1) {
                  if (var14 == 0) {
                     return;
                  }

                  var14 = -1;
               }

               H = var14;
            }

            var10000 = (var0.player.inventoryMenu.getCarried().isEmpty() ? 1 : 0);
         }

         if (var10000 != 0) {
            Iterator var2 = D.entrySet().iterator();

            int var4;
            int var8;
            ItemStack var9;
            int var11;
            label124: {
               label123:
               while (true) {
                  if (var2.hasNext()) {
                     Entry var3 = (Entry)var2.next();
                     if (var1) {
                        break;
                     }

                     ItemStack var5;
                     ItemStack var6;
                     var4 = (Integer)var3.getKey();
                     var5 = (ItemStack)var3.getValue();
                     var6 = var0.player.getInventory().getItem(var4);
                     var15 = var6;
                     label117:
                     if (!var1) {
                        if (!var6.isEmpty()) {
                           var15 = var6;
                           if (var1) {
                              break label117;
                           }

                           if (!var6.is(var5.getItem())) {
                              continue;
                           }
                        }

                        var15 = var5;
                     }

                     int var7 = var15.getCount() - var6.getCount();
                     var10000 = var7;
                     if (!var1) {
                        if (var7 <= 0) {
                           continue;
                        }

                        var10000 = 0;
                     }

                     var8 = var10000;

                     while (var8 < 36) {
                        if (var1) {
                           continue label123;
                        }

                        label106:
                        if (var8 != var4) {
                           label104: {
                              label103: {
                                 label152: {
                                    int var10001;
                                    label153: {
                                       var9 = var0.player.getInventory().getItem(var8);
                                       boolean var17 = var9.is(var5.getItem());
                                       if (!var1) {
                                          if (!var17) {
                                             break label106;
                                          }

                                          var18 = D;
                                          var10001 = var8;
                                          if (var1) {
                                             break label153;
                                          }

                                          var17 = D.containsKey(var8);
                                       }

                                       if (!var17) {
                                          break label152;
                                       }

                                       var18 = D;
                                       var10001 = var8;
                                    }

                                    var19 = var18.get(var10001);
                                    if (var1) {
                                       break label103;
                                    }

                                    if (((ItemStack)var19).is(var9.getItem())) {
                                       var19 = D.get(var8);
                                       break label103;
                                    }
                                 }

                                 var10000 = 0;
                                 break label104;
                              }

                              var10000 = ((ItemStack)var19).getCount();
                           }

                           int var10 = var10000;
                           var11 = Math.min(var7, var9.getCount() - var10);
                           if (var1) {
                              break label124;
                           }

                           if (var11 > 0) {
                              H = var4;
                              S = var6.getCount() + var11;
                              O = T;
                              E = I + 100;
                              break label124;
                           }
                        }

                        var8++;
                        if (var1) {
                           break;
                        }
                     }

                     if (!var1) {
                        continue;
                     }
                  }

                  X(null);
                  break;
               }

               return;
            }

            int var12 = var9.getCount();
            ra.u("arrange purchased loot", ra.m(var8, var4, var11, var12), g::F, () -> X("Inventory corrected; purchased loot kept in its real slots."));
         }
      }
   }

   private static void X(String var0) {
      Minecraft var11 = null;
      Minecraft var8 = null;
      LinkedHashMap var9 = null;
      boolean var1;
      Minecraft var2;
      int var3;
      LocalPlayer var7;
      label86: {
         label85: {
            boolean var10000 = iq.Mk;
            var2 = Minecraft.getInstance();
            var1 = var10000;
            var3 = u && var2.player == F ? 1 : 0;
            if (U != null) {
               var7 = var2.player;
               if (var1) {
                  break label86;
               }

               if (var2.player == F) {
                  var8 = var2;
                  if (var1) {
                     break label85;
                  }

                  if (var2.level == n) {
                     LinkedHashMap var4 = new LinkedHashMap();

                     label77: {
                        for (ItemStack var6 : D.values()) {
                           var9 = var4;
                           if (var1) {
                              break label77;
                           }

                           var4.merge(var6.getItem(), var6.getCount(), Integer::sum);
                           if (var1) {
                              break;
                           }
                        }

                        var9 = var4;
                     }

                     var9.forEach((var0x, var1x) -> iq.N().j(U, var0x, Math.min(var1x, g.getOrDefault(var0x, 0))));
                  }
               }
            }

            var8 = var2;
         }

         var7 = var8.player;
      }

      label63:
      if (var7 == F) {
         label96: {
            AbstractContainerMenu var10 = i;
            if (!var1) {
               if (i == null) {
                  break label63;
               }

               var11 = var2;
               if (var1) {
                  break label96;
               }

               var10 = var2.player.containerMenu;
            }

            if (var10 != i) {
               break label63;
            }

            var11 = var2;
         }

         var11.player.closeContainer();
      }

      j();
      int var12 = I;
      if (!var1) {
         w = I + 20;
         if (var0 != null && var2.player != null) {
            at.b(Component.literal(var0), false);
         }

         var12 = var3;
      }

      if (var12 != 0) {
         Minecraft var13 = var2;
         if (!var1) {
            if (var2.player == null) {
               return;
            }

            var13 = var2;
         }

         var13.gui.setScreen(new InventoryScreen(var2.player));
      }
   }

   public static void I() {
      X(null);
      w = 0;
   }

   private static void j() {
      D.clear();
      f.clear();
      g.clear();
      i = null;
      U = null;
      n = null;
      F = null;
      s = false;
      u = false;
      d = false;
      r = false;
      G = false;
      K = false;
      c = false;
      H = -1;
      com.larpclient.loader.features.q3.g.F();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
