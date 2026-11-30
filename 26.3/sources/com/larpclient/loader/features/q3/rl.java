package com.larpclient.loader.features.q3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public final class rl {
   private static ClientLevel K;
   private static final Map<UUID, ItemStack> q = new HashMap<>();
   private static final List<ItemEntity> f = new ArrayList<>();
   private static final Map<Integer, ItemStack> r = new HashMap<>();
   private static ItemStack Y = ItemStack.EMPTY;
   private static AbstractContainerMenu W;
   private static int s = -1900000000;

   private static void Z(Minecraft var0) {
      boolean var1 = iq.Mk;
      if (K != var0.level) {
         Minecraft var10000;
         label72: {
            if (var0.player != null) {
               for (Entry var3 : r.entrySet()) {
                  var10000 = var0;
                  if (var1) {
                     break label72;
                  }

                  label61: {
                     Inventory var6 = var0.player.getInventory();
                     Object var10001 = var3;
                     if (!var1) {
                        if (var6.getItem((Integer)var3.getKey()) != var3.getValue()) {
                           break label61;
                        }

                        var6 = var0.player.getInventory();
                        var10001 = var3.getKey();
                     }

                     var6.setItem((Integer)var10001, ItemStack.EMPTY);
                  }

                  if (var1) {
                     break;
                  }
               }
            }

            label74: {
               AbstractContainerMenu var7 = W;
               if (!var1) {
                  if (W == null) {
                     break label74;
                  }

                  var7 = W;
               }

               if (!var1) {
                  if (var7.getCarried() != Y) {
                     break label74;
                  }

                  var7 = W;
               }

               var7.setCarried(ItemStack.EMPTY);
            }

            for (ItemEntity var5 : f) {
               var5.discard();
               if (var1) {
                  return;
               }

               if (var1) {
                  break;
               }
            }

            q.clear();
            f.clear();
            r.clear();
            Y = ItemStack.EMPTY;
            W = null;
            var10000 = var0;
         }

         K = var10000.level;
      }
   }

   public static ItemStack X(ItemFrame var0) {
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      Z(var2);
      boolean var1 = var10000;
      Object var3 = var0;
      if (!var1) {
         if (var0.level() != K) {
            return null;
         }

         var3 = q.get(var0.getUUID());
      }

      return (ItemStack)var3;
   }

   public static void W(ItemFrame var0) {
      q.remove(var0.getUUID());
   }

   public static void m(Minecraft var0, ItemFrame var1) {
      Z(var0);
      ItemStack var2 = var1.getItem().copy();
      q.put(var1.getUUID(), ItemStack.EMPTY);
      if (!var2.isEmpty()) {
         f(var0, var2.copyWithCount(1), new Vec3(var1.getX(), var1.getY(), var1.getZ()).add(0.0, 0.15, 0.0));
      }
   }

   private static void f(Minecraft var0, ItemStack var1, Vec3 var2) {
      ItemEntity var3 = new ItemEntity(var0.level, var2.x, var2.y, var2.z, var1.copy());
      var3.setId(s--);
      var3.setDefaultPickUpDelay();
      var3.setUnlimitedLifetime();
      var0.level.addEntity(var3);
      f.add(var3);
   }

   private static int A(Minecraft var0, int var1, int var2) {
      int var4 = var1;
      boolean var3 = iq.Mk;

      byte var10000;
      while (true) {
         if (var4 < var2) {
            var10000 = (byte)((byte)(var0.player.getInventory().getItem(var4).isEmpty() ? 1 : 0) ? 1 : 0);
            if (var3) {
               break;
            }

            label40: {
               if (!var3) {
                  if (var10000 == 0) {
                     break label40;
                  }

                  var10000 = (byte)((byte)(r.containsKey(var4) ? 1 : 0) ? 1 : 0);
               }

               if (var3) {
                  return var10000;
               }

               if (var10000 == 0) {
                  return var4;
               }
            }

            var4++;
            if (!var3) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private static void J(Minecraft var0, int var1, ItemStack var2) {
      r.put(var1, var2);
      var0.player.getInventory().setItem(var1, var2);
   }

   private static int R(ItemStack var0, ItemStack var1, int var2) {
      boolean var3 = iq.Mk;
      int var10000 = (((ItemStack.isSameItemSameComponents(var0, var1) ? 1 : 0) != 0) ? 1 : 0);
      if (!var3) {
         if (var10000 == 0) {
            return 0;
         }

         var10000 = Math.min(var2, Math.min(var1.getCount(), Math.max(0, var0.getMaxStackSize() - var0.getCount())));
      }

      int var4 = var10000;
      var0.grow(var4);
      var1.shrink(var4);
      return var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void D(Minecraft var0, ItemStack var1, int var2, int var3) {
      boolean var4;
      label85: {
         boolean var10000 = iq.Mk;
         ItemStack var5 = r.get(40);
         var4 = var10000;
         ItemStack var9 = var5;
         if (!var4) {
            if (var5 == null) {
               break label85;
            }

            var9 = var5;
         }

         if (!var4) {
            if (var9 == var1) {
               break label85;
            }

            var9 = var0.player.getInventory().getItem(40);
         }

         if (!var4) {
            if (var9 != var5) {
               break label85;
            }

            var9 = var5;
         }

         R(var9, var1, var1.getCount());
      }

      int var6 = var2;

      while (true) {
         ItemStack var10;
         if (var6 < var3) {
            var10 = var1;
            if (!var4 && !var4) {
               if (!var1.isEmpty()) {
                  ItemStack var7 = r.get(var6);
                  if (!var4) {
                     label51:
                     if (var7 != null) {
                        var10 = var0.player.getInventory().getItem(var6);
                        if (!var4) {
                           if (var10 != var7) {
                              break label51;
                           }

                           var10 = var7;
                        }

                        R(var10, var1, var1.getCount());
                     }

                     var6++;
                  }

                  if (!var4) {
                     continue;
                  }
               }

               var10 = var1;
            }
         } else {
            var10 = var1;
         }

         while (!var10.isEmpty()) {
            int var12 = A(var0, var2, var3);
            if (!var4) {
               var6 = var12;
               if (var6 < 0) {
                  return;
               }

               var12 = Math.min(var1.getCount(), var1.getMaxStackSize());
            }

            int var8 = var12;
            J(var0, var6, var1.copyWithCount(var8));
            var1.shrink(var8);
            if (var4) {
               return;
            }

            var10 = var1;
         }

         return;
      }
   }

   private static void s(Minecraft var0, int var1, ItemStack var2) {
      Inventory var4;
      label25: {
         boolean var3 = iq.Mk;
         ItemStack var10000 = var2;
         if (!var3) {
            if (!var2.isEmpty()) {
               return;
            }

            r.remove(var1);
            var4 = var0.player.getInventory();
            if (var3) {
               break label25;
            }

            var10000 = var4.getItem(var1);
         }

         if (var10000 != var2) {
            return;
         }

         var4 = var0.player.getInventory();
      }

      var4.setItem(var1, ItemStack.EMPTY);
   }

   public static boolean s(Minecraft var0, InteractionHand var1) {
      boolean var2 = iq.Mk;
      if (var0.player != null) {
         boolean var10000 = r.containsKey(var1 == InteractionHand.OFF_HAND ? 40 : var0.player.getInventory().getSelectedSlot());
         if (var2) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public static void m(Minecraft var0) {
      ItemEntity var16 = null;
      boolean var1 = iq.Mk;
      Minecraft var10000 = var0;
      if (!var1) {
         Z(var0);
         if (var0.level == null) {
            return;
         }

         var10000 = var0;
      }

      if (var10000.player != null) {
         if (!Y.isEmpty() && W != var0.player.containerMenu) {
            e(var0);
         }

         Iterator var2 = new ArrayList<>(r.entrySet()).iterator();

         while (true) {
            if (var2.hasNext()) {
               Entry var3 = (Entry)var2.next();
               if (var1) {
                  break;
               }

               int var4 = (Integer)var3.getKey();
               ItemStack var5 = (ItemStack)var3.getValue();
               ItemStack var6 = var0.player.getInventory().getItem(var4);
               ItemStack var12 = var6;
               if (!var1) {
                  if (var6 == var5) {
                     continue;
                  }

                  var12 = var6;
               }

               label133: {
                  label150: {
                     if (!var1) {
                        if (var12.isEmpty()) {
                           var0.player.getInventory().setItem(var4, var5);
                           if (!var1) {
                              break label133;
                           }
                        }

                        r.remove(var4);
                        var10000 = var0;
                        if (var1) {
                           break label150;
                        }

                        D(var0, var5, 0, 36);
                        var12 = var5;
                     }

                     if (var12.isEmpty()) {
                        break label133;
                     }

                     var10000 = var0;
                  }

                  f(var10000, var5, new Vec3(var0.player.getX(), var0.player.getY(), var0.player.getZ()));
               }

               if (!var1) {
                  continue;
               }
            }

            if (!Y.isEmpty()) {
               AbstractContainerMenu var14 = W;
               if (!var1) {
                  if (W != var0.player.containerMenu) {
                     break;
                  }

                  var14 = W;
               }

               if (!var1) {
                  if (var14.getCarried().isEmpty()) {
                     W.setCarried(Y);
                     if (!var1) {
                        break;
                     }
                  }

                  var14 = W;
               }

               if (var14.getCarried() != Y) {
                  e(var0);
               }
            }
            break;
         }

         var2 = f.iterator();

         while (var2.hasNext()) {
            ItemEntity var8 = (ItemEntity)var2.next();
            ItemEntity var15 = var8;
            if (!var1) {
               if (var8.isRemoved()) {
                  var2.remove();
                  if (!var1) {
                     continue;
                  }
               }

               var15 = var8;
            }

            if (!var1) {
               if (var15.hasPickUpDelay()) {
                  continue;
               }

               var15 = var8;
            }

            if (!var1) {
               if (!var15.getBoundingBox().intersects(var0.player.getBoundingBox().inflate(1.0, 0.5, 1.0))) {
                  continue;
               }

               var15 = var8;
            }

            label94: {
               label154: {
                  ItemStack var9 = var15.getItem().copy();
                  int var10 = var9.getCount();
                  D(var0, var9, 0, 36);
                  int var11 = var10 - var9.getCount();
                  if (!var1) {
                     if (var11 == 0) {
                        continue;
                     }

                     var0.getConnection().handleTakeItemEntity(new ClientboundTakeItemEntityPacket(var8.getId(), var0.player.getId(), var11));
                     if (var1) {
                        break label154;
                     }
                  }

                  label87: {
                     if (!var8.isRemoved()) {
                        var16 = var8;
                        if (var1) {
                           break label87;
                        }

                        if (!var8.getItem().isEmpty()) {
                           break label94;
                        }
                     }

                     var16 = var8;
                  }

                  var16.discard();
               }

               var2.remove();
            }

            if (var1) {
               break;
            }
         }
      }
   }

   public static boolean H(Minecraft var0, ItemFrame var1, InteractionHand var2) {
      boolean var3 = iq.Mk;
      Minecraft var10000 = var0;
      if (!var3) {
         Z(var0);
         if (!var1.getItem().isEmpty()) {
            boolean var8 = q.containsKey(var1.getUUID());
            if (!var3) {
               if (!var8) {
                  boolean var9 = s(var0, var2);
                  if (var3) {
                     return var9;
                  }

                  if (!var9) {
                     return false;
                  }
               }

               var1.setRotation((var1.getRotation() + 1) % 8);
               var1.playSound(var1.getRotateItemSound(), 1.0F, 1.0F);
               var8 = true;
            }

            return var8;
         }

         var10000 = var0;
      }

      boolean var6 = s(var10000, var2);
      if (!var3) {
         if (var6) {
            label52: {
               int var4 = var2 == InteractionHand.OFF_HAND ? 40 : var0.player.getInventory().getSelectedSlot();
               ItemStack var5 = r.get(var4);
               q.put(var1.getUUID(), var5.copyWithCount(1));
               ItemStack var7 = var5;
               if (!var3) {
                  if (var5.getCount() == 1) {
                     r.remove(var4);
                     if (var3) {
                        return true;
                     }

                     if (var0.player.getInventory().getItem(var4) != var5) {
                        break label52;
                     }

                     var0.player.getInventory().setItem(var4, ItemStack.EMPTY);
                     if (!var3) {
                        break label52;
                     }
                  }

                  var7 = var5;
               }

               var7.shrink(1);
            }

            var1.playSound(SoundEvents.ITEM_FRAME_ADD_ITEM, 1.0F, 1.0F);
            return true;
         }

         var6 = q.containsKey(var1.getUUID());
      }

      return var6;
   }

   public static boolean i(Minecraft var0, ItemFrame var1) {
      Z(var0);
      q.remove(var1.getUUID());
      return false;
   }

   public static boolean H(Minecraft var0) {
      net.minecraft.client.player.@org.jspecify.annotations.Nullable LocalPlayer var7 = null;
      ItemStack var5 = null;
      boolean var1 = iq.Mk;
      Minecraft var10000 = var0;
      if (!var1) {
         if (var0.player == null) {
            return false;
         }

         var10000 = var0;
      }

      int var2;
      ItemStack var3;
      ItemStack var4;
      var2 = var10000.player.getInventory().getSelectedSlot();
      var3 = r.get(var2);
      var4 = r.get(40);
      var5 = var3;
      label72:
      if (!var1) {
         if (var3 == null) {
            var5 = var4;
            if (var1) {
               break label72;
            }

            if (var4 == null) {
               return false;
            }
         }

         var5 = var3;
      }

      if (!var1) {
         if (var5 == null) {
            boolean var6 = var0.player.getMainHandItem().isEmpty();
            if (var1) {
               return var6;
            }

            if (!var6) {
               return true;
            }
         }

         var5 = var4;
      }

      if (!var1) {
         label59: {
            if (var5 == null) {
               var7 = var0.player;
               if (var1) {
                  break label59;
               }

               if (!var0.player.getOffhandItem().isEmpty()) {
                  return true;
               }
            }

            r.remove(var2);
            r.remove(40);
            var0.player.getInventory().setItem(var2, ItemStack.EMPTY);
            var7 = var0.player;
         }

         var7.getInventory().setItem(40, ItemStack.EMPTY);
         var5 = var3;
      }

      if (!var1) {
         if (var5 != null) {
            J(var0, 40, var3);
         }

         var5 = var4;
      }

      if (var5 != null) {
         J(var0, var2, var4);
      }

      return true;
   }

   public static boolean l(Minecraft var0, boolean var1) {
      boolean var2 = iq.Mk;
      Minecraft var10000 = var0;
      if (!var2) {
         if (!s(var0, InteractionHand.MAIN_HAND)) {
            return false;
         }

         var10000 = var0;
      }

      int var3 = (byte)(var10000.player.getInventory().getSelectedSlot() ? 1 : 0);
      ItemStack var4 = r.get(var3);
      byte var10001 = (byte)(var1 ? 1 : 0);
      if (!var2) {
         var10001 = (byte)(var1 != false ? var4.getCount() : 1);
      }

      ItemStack var5 = var4.split(var10001);
      s(var0, var3, var4);
      f(var0, var5, var0.player.getEyePosition().add(var0.player.getViewVector(1.0F).scale(0.3)));
      return true;
   }

   public static void e(Minecraft var0) {
      boolean var1 = iq.Mk;
      if (!Y.isEmpty() && var0.player != null) {
         ItemStack var2;
         label49: {
            label50: {
               AbstractContainerMenu var10000 = W;
               if (!var1) {
                  if (W == null) {
                     break label50;
                  }

                  var10000 = W;
               }

               var2 = var10000.getCarried();
               if (var1) {
                  break label49;
               }

               if (var2 == Y) {
                  W.setCarried(ItemStack.EMPTY);
               }
            }

            D(var0, Y, 0, 36);
            if (var1) {
               return;
            }

            var2 = Y;
         }

         label28:
         if (!var2.isEmpty()) {
            Minecraft var3 = var0;
            if (!var1) {
               if (var0.level == null) {
                  break label28;
               }

               var3 = var0;
            }

            f(var3, Y, new Vec3(var0.player.getX(), var0.player.getY(), var0.player.getZ()));
         }

         Y = ItemStack.EMPTY;
         W = null;
      }
   }

   public static boolean u(Minecraft var0, int var1, int var2, ContainerInput var3) {
      net.minecraft.world.inventory.Slot var17 = null;
      net.minecraft.world.entity.player.Inventory var36 = null;
      Slot var18 = null;
      int var19 = 0;
      boolean var21 = false;
      ItemStack var22 = null;
      boolean var23 = false;
      ItemStack var30 = null;
      int var31 = 0;
      ItemStack var33 = null;
      ItemStack var35 = null;
      boolean var4 = iq.Mk;
      Minecraft var10000 = var0;
      if (!var4) {
         if (var0.player == null) {
            return false;
         }

         var10000 = var0;
      }

      AbstractContainerMenu var5;
      label468: {
         label467: {
            var5 = var10000.player.containerMenu;
            int var16 = var1;
            if (!var4) {
               if (var1 < 0) {
                  break label467;
               }

               var16 = var1;
            }

            if (var16 < var5.slots.size()) {
               var17 = var5.getSlot(var1);
               break label468;
            }
         }

         var17 = null;
      }

      Slot var6;
      label459: {
         label458: {
            label472: {
               var6 = var17;
               var18 = var6;
               if (!var4) {
                  if (var6 == null) {
                     break label472;
                  }

                  var18 = var6;
               }

               if (var4) {
                  break label458;
               }

               if (var18.container == var0.player.getInventory()) {
                  var18 = var6;
                  break label458;
               }
            }

            var19 = -1;
            break label459;
         }

         var19 = var18.getContainerSlot();
      }

      int var7;
      ItemStack var8;
      label446: {
         var7 = var19;
         var8 = r.get(var7);
         ItemStack var20 = var8;
         if (!var4) {
            if (var8 == null) {
               break label446;
            }

            var20 = var6.getItem();
         }

         if (var20 != var8) {
            m(var0);
            return true;
         }
      }

      label440: {
         if (var3 == ContainerInput.SWAP) {
            var21 = r.containsKey(var2);
            if (var4) {
               break label440;
            }

            if (var21) {
               var21 = true;
               break label440;
            }
         }

         var21 = false;
      }

      label474: {
         label475: {
            label476: {
               boolean var9 = var21;
               var22 = var8;
               label429:
               if (!var4) {
                  if (var8 == null) {
                     var22 = Y;
                     if (var4) {
                        break label429;
                     }

                     if (Y.isEmpty()) {
                        var23 = var9;
                        if (var4) {
                           break label476;
                        }

                        if (!var9) {
                           ItemStack var24;
                           if (var3 == ContainerInput.PICKUP_ALL) {
                              var24 = var5.getCarried();
                           } else {
                              label256: {
                                 Slot var25 = var6;
                                 if (!var4) {
                                    if (var6 == null) {
                                       var24 = ItemStack.EMPTY;
                                       break label256;
                                    }

                                    var25 = var6;
                                 }

                                 var24 = var25.getItem();
                              }
                           }

                           ItemStack var10;
                           label247: {
                              var10 = var24;
                              ContainerInput var26 = var3;
                              if (!var4) {
                                 if (var3 == ContainerInput.PICKUP_ALL) {
                                    break label247;
                                 }

                                 var26 = var3;
                              }

                              if (var26 != ContainerInput.QUICK_MOVE) {
                                 return false;
                              }
                           }

                           for (ItemStack var12 : r.values()) {
                              boolean var27 = ItemStack.isSameItemSameComponents(var10, var12);
                              if (var4) {
                                 return var27;
                              }

                              if (var4) {
                                 return var27;
                              }

                              if (var27) {
                                 return true;
                              }

                              if (var4) {
                                 break;
                              }
                           }

                           return false;
                        }
                     }
                  }

                  var22 = Y;
               }

               if (var4) {
                  break label475;
               }

               var23 = var22.isEmpty();
            }

            if (!var23) {
               break label474;
            }

            var22 = var5.getCarried();
         }

         boolean var28 = var22.isEmpty();
         if (var4) {
            return var28;
         }

         if (!var28) {
            return true;
         }
      }

      ContainerInput var29 = var3;
      if (!var4) {
         if (var3 == ContainerInput.PICKUP) {
            label482: {
               label483: {
                  label400: {
                     label484: {
                        var30 = Y;
                        if (!var4) {
                           if (!Y.isEmpty()) {
                              var31 = var7;
                              label394:
                              if (!var4) {
                                 label392:
                                 if (var7 >= 0) {
                                    label487: {
                                       int var32 = var7;
                                       if (!var4) {
                                          if (var7 >= 36) {
                                             var31 = var7;
                                             if (var4) {
                                                break label394;
                                             }

                                             if (var7 != 40) {
                                                break label392;
                                             }
                                          }

                                          var33 = var6.getItem();
                                          if (var4) {
                                             break label487;
                                          }

                                          var32 = (var33.isEmpty() ? 1 : 0);
                                       }

                                       if (var32 == 0) {
                                          var33 = var8;
                                          if (var4) {
                                             break label487;
                                          }

                                          if (var8 == null) {
                                             break label392;
                                          }
                                       }

                                       var33 = var8;
                                    }

                                    if (!var4) {
                                       if (var33 == null) {
                                          int var10003 = var2;
                                          if (!var4) {
                                             var10003 = var2 == 1 ? 1 : Y.getCount();
                                          }

                                          J(var0, var7, Y.split(var10003));
                                          if (!var4) {
                                             break label484;
                                          }
                                       }

                                       var33 = var8;
                                    }

                                    if (!var4) {
                                       if (ItemStack.isSameItemSameComponents(var33, Y)) {
                                          int var10002 = var2;
                                          if (!var4) {
                                             var10002 = var2 == 1 ? 1 : Y.getCount();
                                          }

                                          R(var8, Y, var10002);
                                          if (!var4) {
                                             break label484;
                                          }
                                       }

                                       var33 = var8;
                                    }

                                    ItemStack var13 = var33;
                                    J(var0, var7, Y);
                                    Y = var13;
                                    if (!var4) {
                                       break label484;
                                    }
                                 }

                                 var31 = var1;
                              }

                              if (var4) {
                                 break label483;
                              }

                              if (var31 != -999) {
                                 break label484;
                              }

                              int var40 = var2;
                              if (!var4) {
                                 var40 = var2 == 1 ? 1 : Y.getCount();
                              }

                              f(var0, Y.split(var40), var0.player.getEyePosition());
                              if (!var4) {
                                 break label484;
                              }
                           }

                           var30 = var8;
                        }

                        if (var4) {
                           break label400;
                        }

                        if (var30 != null) {
                           var30 = var5.getCarried();
                           if (var4) {
                              break label400;
                           }

                           if (var30.isEmpty()) {
                              int var10001 = var2;
                              if (!var4) {
                                 var10001 = var2 == 1 ? (var8.getCount() + 1) / 2 : var8.getCount();
                              }

                              Y = var8.split(var10001);
                              s(var0, var7, var8);
                           }
                        }
                     }

                     var30 = Y;
                  }

                  if (var4) {
                     break label482;
                  }

                  var31 = (var30.isEmpty() ? 1 : 0);
               }

               if (var31 != 0) {
                  Y = ItemStack.EMPTY;
               }

               var5.setCarried(Y);
               var30 = Y;
            }

            W = var30.isEmpty() ? null : var5;
            if (!var4) {
               return true;
            }
         }

         var29 = var3;
      }

      if (!var4) {
         if (var29 == ContainerInput.QUICK_MOVE && var8 != null) {
            int var41 = var7;
            if (!var4) {
               var41 = var7 < 9 ? 9 : 0;
            }

            int var42;
            var42 = var7;
            label330:
            if (!var4) {
               if (var7 >= 9) {
                  var42 = var7;
                  if (var4) {
                     break label330;
                  }

                  if (var7 != 40) {
                     var42 = 9;
                     break label330;
                  }
               }

               var42 = 36;
            }

            D(var0, var8, var41, var42);
            s(var0, var7, var8);
            if (!var4) {
               return true;
            }
         }

         var29 = var3;
      }

      if (!var4) {
         label277:
         if (var29 == ContainerInput.SWAP) {
            int var34 = var7;
            if (!var4) {
               if (var7 < 0) {
                  break label277;
               }

               var34 = var7;
            }

            label311:
            if (!var4) {
               if (var34 >= 36) {
                  var34 = var7;
                  if (var4) {
                     break label311;
                  }

                  if (var7 != 40) {
                     break label277;
                  }
               }

               var34 = var2;
            }

            if (!var4) {
               if (var34 < 0) {
                  break label277;
               }

               var34 = var2;
            }

            label303: {
               if (!var4) {
                  if (var34 < 9) {
                     break label303;
                  }

                  var34 = var2;
               }

               if (var34 != 40) {
                  break label277;
               }
            }

            label491: {
               ItemStack var14;
               var14 = r.get(var2);
               var35 = var8;
               label296:
               if (!var4) {
                  if (var8 == null) {
                     var35 = var6.getItem();
                     if (var4) {
                        break label296;
                     }

                     if (!var35.isEmpty()) {
                        break label491;
                     }
                  }

                  var35 = var14;
               }

               if (!var4) {
                  int var38;
                  label285: {
                     if (var35 == null) {
                        var36 = var0.player.getInventory();
                        var38 = var2;
                        if (var4) {
                           break label285;
                        }

                        if (!var36.getItem(var2).isEmpty()) {
                           break label491;
                        }
                     }

                     r.remove(var7);
                     r.remove(var2);
                     var0.player.getInventory().setItem(var7, ItemStack.EMPTY);
                     var36 = var0.player.getInventory();
                     var38 = var2;
                  }

                  var36.setItem(var38, ItemStack.EMPTY);
                  var35 = var8;
               }

               if (!var4) {
                  if (var35 != null) {
                     J(var0, var2, var8);
                  }

                  var35 = var14;
               }

               if (var35 != null) {
                  J(var0, var7, var14);
               }
            }

            if (!var4) {
               return true;
            }
         }

         var29 = var3;
      }

      if (var29 == ContainerInput.THROW) {
         ItemStack var37 = var8;
         if (!var4) {
            if (var8 == null) {
               return true;
            }

            var37 = var8;
         }

         int var39 = var2;
         if (!var4) {
            var39 = var2 == 0 ? 1 : var8.getCount();
         }

         ItemStack var15 = var37.split(var39);
         s(var0, var7, var8);
         f(var0, var15, var0.player.getEyePosition());
      }

      return true;
   }
}
