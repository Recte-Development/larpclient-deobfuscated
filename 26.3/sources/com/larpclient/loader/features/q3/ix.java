package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import com.larpclient.k3;
import com.larpclient.kt;
import com.larpclient.loader.features.q3.ix.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.DispenserScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.FirstPersonHandsAndItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.phys.BlockHitResult;

@Environment(EnvType.CLIENT)
public final class ix extends in {
   private static  ix wU;
   private final Map<Integer, Integer> wy = new HashMap<>();
   private final Map<Integer, ItemStack> w6 = new HashMap<>();
   private ItemStack[] wp;
   private Map<Integer, Integer> w_;
   private ix.w wf = ix.w.q;
   private ix.w wV = ix.w.q;
   private int w9 = -1;
   private int wl = -1;
   private int wk = -1;
   private ItemStack wj = ItemStack.EMPTY;
   private int w2 = -1;
   private int wP;
   private int wt;
   private boolean wh;
   private String w8;
   private BlockPos wo;
   private int wY = -1;
   private ClientLevel wI;
   private long wq = -1L;
   private j wH;
   private int wN = -1;
   private ItemStack wg;
   private boolean we;
   private long wZ;
   private boolean wR;
   private boolean w7;
   private long wL;
   private String wG = b(-12195, 8547);
   private static  String[] cb;
   private static  String[] db;

   private ix() {
   }

   public static ix J() {
      return wU;
   }

   public ix.w K() {
      return this.wf;
   }

   public String O() {
      return this.wf.Z();
   }

   public int z() {
      return this.w9;
   }

   public int X() {
      return this.w2;
   }

   public boolean I() {
      return this.wh;
   }

   public int B(int var1) {
      return this.wy.getOrDefault(this.getTemplateIdForValue(var1), 0);
   }

   public void L(String var1) {
      boolean var2;
      ix.w var3;
      label27: {
         var2 = iq.Mk;
         String var10001 = b(-12211, 18819);
         if (!var2) {
            if (var10001.equalsIgnoreCase(var1)) {
               var3 = ix.w.Q;
               break label27;
            }

            var10001 = b(-12207, -2933);
         }

         var3 = var10001.equalsIgnoreCase(var1) ? ix.w.E : ix.w.q;
      }

      this.wf = var3;
      ix var10000 = this;
      if (!var2) {
         if (this.wf != ix.w.q) {
            return;
         }

         var10000 = this;
      }

      var10000.C();
   }

   public void E() {
      this.L(switch (this.wf) {
         case q -> b(-12202, -9977);
         case Q -> b(-12220, 6948);
         case E -> b(-12216, 11435);
      });
   }

   public void C() {
      this.clearQueue();
      this.w9 = this.wl = this.wk = -1;
      this.wj = ItemStack.EMPTY;
      this.w_ = null;
      this.wt = 0;
   }

   @Override
   public void clearQueue() {
      boolean var10000 = iq.Mk;
      this.wh = false;
      boolean var1 = var10000;
      ix var2 = this;
      if (!var1) {
         this.w2 = -1;
         if (this.wH != null) {
            this.abortSwap();
            if (!var1) {
               return;
            }
         }

         var2 = this;
      }

      var2.wy.clear();
   }

   @Override
   protected boolean supportsPhysicalSwap() {
      return false;
   }

   @Override
   protected BlockPos getAssignedDispenserPosition(Minecraft var1) {
      boolean var10000 = iq.Mk;
      i3 var3 = i3.G();
      boolean var2 = var10000;
      i3 var4 = var3;
      if (!var2) {
         if (!var3.e(kt.K).contains(this.Z())) {
            return null;
         }

         var4 = var3;
      }

      return var4.z(this.Z());
   }

   @Override
   public boolean hasQueuedForce() {
      boolean var1 = iq.Mk;
      ix var10000 = this;
      if (!var1) {
         if (!this.wh) {
            return false;
         }

         var10000 = this;
      }

      return (boolean)(var1 ? (var10000.w2 != 0) : var10000.w2 > 0);
   }

   @Override
   public int getPendingValue() {
      boolean var1 = iq.Mk;
      ix var10000 = this;
      if (!var1) {
         if (!this.hasQueuedForce()) {
            return -1;
         }

         var10000 = this;
      }

      return var10000.w2;
   }

   @Override
   public int getQueuedValueAt(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         var10000 = var1 == 0 ? this.getPendingValue() : -1;
      }

      return var10000;
   }

   @Override
   public String pendingLabel() {
      boolean var1 = iq.Mk;
      ix var10000 = this;
      if (!var1) {
         if (this.getPendingValue() < 1) {
            return b(-12205, 24985);
         }

         var10000 = this;
      }

      return String.valueOf(var10000.getPendingValue());
   }

   @Override
   public int containerIndexForValue(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 1) {
            return -1;
         }

         var10000 = var1;
      }

      if (var2) {
         return var10000;
      } else {
         return var10000 <= 9 ? var1 - 1 : -1;
      }
   }

   @Override
   public void setContainerContext(String var1) {
      ix var3;
      label23: {
         boolean var2 = iq.Mk;
         String var10000 = var1;
         if (!var2) {
            if (Objects.equals(var1, this.Z())) {
               return;
            }

            var3 = this;
            if (var2) {
               break label23;
            }

            var10000 = this.Z();
         }

         if (var10000 != null) {
            this.C();
         }

         var3 = this;
      }

      var3.setContainerContext(var1);
   }

   @Override
   public boolean scanCurrentContainerTemplateSlots(Minecraft var1) {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      boolean var3 = super.scanCurrentContainerTemplateSlots(var1);
      boolean var2 = (var10000 != 0);
      Minecraft var9 = var1;
      if (!var2) {
         if (var1 == null) {
            return var3;
         }

         var9 = var1;
      }

      if (!var2) {
         if (var9.player == null) {
            return var3;
         }

         var9 = var1;
      }

      AbstractContainerMenu var5 = var9.player.containerMenu;
      var10000 = (((var5 instanceof DispenserMenu ? 1 : 0) != 0) ? 1 : 0);
      if (var2) {
         return var10000;
      }

      if (var10000 != 0) {
         DispenserMenu var4 = (DispenserMenu)var5;
         int var8 = 0;

         while (var8 < 9) {
            ItemStack var6 = var4.getSlot(var8).getItem();
            var10000 = this.h(var6);
            if (var2) {
               return (var10000 != 0);
            }

            int var7 = var10000;
            if (!var2) {
               if (var7 > 0) {
                  this.w6.put(var7, var6.copyWithCount(1));
               }

               var8++;
            }

            if (var2) {
               break;
            }
         }
      }

      return var3;
   }

   public void Y(Minecraft var1) {
      ix var10 = null;
      ix var13 = null;
      ix var18 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      this.S(var1);
      boolean var2 = (var10000 != 0);
      Minecraft var7 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var7 = var1;
      }

      if (var7.player != null && com.larpclient.loader.features.q3.b.x().F) {
         in var8 = this;
         if (!var2) {
            if (this.wf == ix.w.q) {
               return;
            }

            var8 = this;
         }

         label189: {
            if (!var2) {
               if (var8.wh) {
                  return;
               }

               var8 = this;
               if (var2) {
                  break label189;
               }
            }

            if (var8.isSwapBusy()) {
               return;
            }

            var8 = in.L();
         }

         label163: {
            label190: {
               label203: {
                  label192: {
                     in var3 = var8;
                     if (!var2) {
                        if (var3 != this) {
                           var10000 = (var3.isSwapBusy() ? 1 : 0);
                           if (var2) {
                              break label192;
                           }

                           if (var10000 != 0) {
                              return;
                           }
                        }

                        this.wp = o(var1);
                     }

                     var10 = this;
                     if (var2) {
                        break label203;
                     }

                     var10000 = this.w9;
                  }

                  label100:
                  if (var10000 > 0) {
                     label147: {
                        label146: {
                           label194: {
                              ix var11 = this;
                              if (!var2) {
                                 if (this.wl < 0) {
                                    break label194;
                                 }

                                 var11 = this;
                              }

                              if (!var2) {
                                 if (var11.wl >= this.wp.length) {
                                    break label194;
                                 }

                                 var11 = this;
                              }

                              ItemStack var12 = var11.wj;
                              if (!var2) {
                                 if (var11.wj.isEmpty()) {
                                    break label194;
                                 }

                                 var13 = this;
                                 if (var2) {
                                    break label146;
                                 }

                                 var12 = this.wj;
                              }

                              if (d(var12, this.wp[this.wl])) {
                                 var13 = this;
                                 break label146;
                              }
                           }

                           var10000 = -1;
                           break label147;
                        }

                        var10000 = var13.wl;
                     }

                     int var4;
                     label126: {
                        var4 = var10000;
                        var10000 = var4;
                        if (!var2) {
                           if (var4 < 0) {
                              int var5 = 0;

                              while (var5 < this.wp.length) {
                                 if (var2) {
                                    break label126;
                                 }

                                 label198: {
                                    ItemStack var16 = this.wj;
                                    if (!var2) {
                                       if (this.wj.isEmpty()) {
                                          break label198;
                                       }

                                       var16 = (this.wj ? 1 : 0);
                                    }

                                    var10000 = (d(var16, this.wp[var5]) ? 1 : 0);
                                    if (!var2) {
                                       if (var10000 == 0) {
                                          break label198;
                                       }

                                       var10000 = var4;
                                    }

                                    if (!var2) {
                                       if (var10000 >= 0) {
                                          this.clearQueue();
                                          hh.Q(b(-12200, -21711), b(-12175, -24861));
                                          return;
                                       }

                                       var10000 = var5;
                                    }

                                    var4 = var10000;
                                 }

                                 var5++;
                                 if (var2) {
                                    break;
                                 }
                              }
                           }

                           var10000 = var4;
                        }

                        if (var10000 < 0) {
                           this.C();
                           hh.Q(b(-12200, -21711), b(-12224, 13282));
                           if (!var2) {
                              break label100;
                           }
                        }
                     }

                     this.wl = var4;
                  }

                  this.wy.clear();
                  if (var2) {
                     break label190;
                  }

                  this.wy.putAll(L(this.wp));
                  var10 = this;
               }

               if (var10.w9 < 1) {
                  var18 = this;
                  if (var2) {
                     break label163;
                  }

                  if (this.w_ == null) {
                     this.w_ = y(var1);
                  }
               }

               this.wk = this.w9;
               this.wV = this.wf;
               this.w8 = this.Z();
            }

            var18 = this;
         }

         BlockPos var19;
         label87: {
            BlockPos var6 = var18.getAssignedDispenserPosition(var1);
            var19 = var6;
            if (!var2) {
               if (var6 == null) {
                  var19 = null;
                  break label87;
               }

               var19 = var6;
            }

            var19 = var19.immutable();
         }

         this.wo = var19;
         this.w2 = this.A();
         this.wY = this.b(this.w2);
         this.wh = true;
         this.wP = 0;
         this.wG = b(-12196, 26579);
         hh.y("HigherLower Activation target=" + this.wV.Z() + " reference=" + this.wk + " recommendation=" + this.w2);
      }
   }

   @Override
   public void onDealtCardSlotUpdate(int var1, int var2, int var3) {
      this.S(Minecraft.getInstance());
   }

   private void S(Minecraft var1) {
      int var32 = 0;
      int var16 = 0;
      ItemStack var18 = null;
      ItemStack[] var21 = null;
      Object var23 = null;
      int var25 = 0;
      int var28 = 0;
      int var30 = 0;
      ix var33 = null;
      int var34 = 0;
      Object var40 = null;
      boolean var2 = iq.Mk;
      ix var10000 = this;
      if (!var2) {
         if (!this.wh) {
            return;
         }

         var10000 = this;
      }

      if (var10000.wH == null) {
         Minecraft var20 = var1;
         if (!var2) {
            if (var1 == null) {
               return;
            }

            var20 = var1;
         }

         if (!var2) {
            if (var20.player == null) {
               return;
            }

            var20 = var1;
         }

         ItemStack[] var3 = o(var20);
         Map var4 = L(var3);
         int var5 = -1;
         int var6 = -1;
         int var7 = 0;

         label374: {
            Object var8;
            ItemStack var9;
            int var10;
            label353: {
               label352: {
                  while (true) {
                     if (var7 < var3.length) {
                        var21 = var3;
                        if (var2) {
                           break;
                        }

                        label377: {
                           int var10001 = var7;
                           if (!var2) {
                              if (Z(var3[var7], this.wp[var7])) {
                                 break label377;
                              }

                              var21 = this.wp;
                              var10001 = var7;
                           }

                           var8 = ((Object[])var21)[var10001];
                           var9 = var3[var7];
                           var10 = this.h(var9);
                           int var22 = var5;
                           if (!var2) {
                              if (var5 >= 0) {
                                 break label353;
                              }

                              var22 = var10;
                           }

                           label378: {
                              if (!var2) {
                                 if (var22 < 1) {
                                    break label353;
                                 }

                                 var23 = var8;
                                 if (var2) {
                                    break label378;
                                 }

                                 var22 = var8.isEmpty();
                              }

                              if (var22 == 0) {
                                 var23 = var8;
                                 if (var2) {
                                    break label378;
                                 }

                                 if (!d((ItemStack)var8, var9)) {
                                    break label353;
                                 }
                              }

                              var23 = var9;
                           }

                           int var24 = var23.getCount();
                           if (!var2) {
                              if (var24 != var8.getCount() + 1) {
                                 break label353;
                              }

                              var5 = var7;
                              var24 = var10;
                           }

                           var6 = var24;
                        }

                        var7++;
                        if (!var2) {
                           continue;
                        }
                     }

                     var25 = var5;
                     if (var2) {
                        break label352;
                     }

                     if (var5 < 0) {
                        break label374;
                     }

                     var21 = var4.getOrDefault(z(var3[var5]), 0);
                     break;
                  }

                  var25 = (Integer)var21;
               }

               if (var25 == this.wy.getOrDefault(z(var3[var5]), 0) + 1) {
                  int var26;
                  if (this.wV == ix.w.Q) {
                     var26 = var6;
                     if (!var2) {
                        var26 = var6 > this.wk ? 1 : 0;
                     }
                  } else {
                     var26 = var6;
                     if (!var2) {
                        var26 = var6 < this.wk ? 1 : 0;
                     }
                  }

                  var7 = var26;
                  if (!var2) {
                     label382: {
                        label302: {
                           if (this.wk >= 1) {
                              var10000 = this;
                              if (var2) {
                                 break label382;
                              }

                              label299:
                              if (this.w2 >= 1) {
                                 var28 = var7;
                                 if (!var2) {
                                    if (var7 != 0) {
                                       break label299;
                                    }

                                    var28 = var6;
                                 }

                                 if (var2) {
                                    break label302;
                                 }

                                 if (var28 != this.w2) {
                                    var28 = (r_.l(var1) ? 1 : 0);
                                    break label302;
                                 }
                              }
                           }

                           var10000 = this;
                           break label382;
                        }

                        label282:
                        if (!var2) {
                           if (var28 != 0) {
                              var28 = (r_.m(this, var5, this.w2) ? 1 : 0);
                              if (var2) {
                                 break label282;
                              }

                              if (var28 != 0) {
                                 int var14 = this.w2;
                                 this.C(var14, var5, var6, true);
                                 return;
                              }
                           }

                           var28 = -1;
                        }

                        int var15 = var28;
                        int var29 = this.w2;
                        if (!var2) {
                           var29 = this.w2 == this.wk ? 1 : 0;
                        }

                        label274: {
                           label384: {
                              var16 = var29;
                              var30 = var16;
                              label272:
                              if (!var2) {
                                 if (var16 != 0) {
                                    var30 = this.wl;
                                    if (var2) {
                                       break label272;
                                    }

                                    if (this.wl >= 0) {
                                       var30 = this.h(this.wp[this.wl]);
                                       if (var2) {
                                          break label272;
                                       }

                                       if (var30 == this.w2) {
                                          var15 = this.wl;
                                          if (!var2) {
                                             break label384;
                                          }
                                       }
                                    }
                                 }

                                 var30 = var16;
                              }

                              label259: {
                                 label258: {
                                    label385: {
                                       label386: {
                                          if (!var2) {
                                             if (var30 != 0) {
                                                break label384;
                                             }

                                             var10000 = this;
                                             if (var2) {
                                                break label386;
                                             }

                                             var30 = this.wl;
                                          }

                                          if (var30 < 0) {
                                             break label385;
                                          }

                                          var10000 = this;
                                       }

                                       if (var2) {
                                          break label258;
                                       }

                                       if (var10000.wl < 9) {
                                          var10000 = this;
                                          break label258;
                                       }
                                    }

                                    var32 = var1.player.getInventory().getSelectedSlot();
                                    break label259;
                                 }

                                 var32 = var10000.wl;
                              }

                              var10 = var32;
                              int var11 = 1;

                              while (var11 <= 9) {
                                 int var12 = (var10 + var11) % 9;
                                 if (!var2) {
                                    var33 = this;
                                    if (var2) {
                                       break label274;
                                    }

                                    label225:
                                    if (this.wp[var12].isEmpty()) {
                                       var34 = (var3[var12].isEmpty() ? 1 : 0);
                                       label231:
                                       if (!var2) {
                                          if (var34 == 0) {
                                             var34 = var12;
                                             if (var2) {
                                                break label231;
                                             }

                                             if (var12 != var5) {
                                                break label225;
                                             }
                                          }

                                          var34 = var12;
                                       }

                                       var15 = var34;
                                       if (!var2) {
                                          break;
                                       }
                                    }

                                    var11++;
                                 }

                                 if (var2) {
                                    break;
                                 }
                              }
                           }

                           var33 = this.w6.get(this.w2);
                        }

                        label214: {
                           var18 = (ItemStack)var33;
                           int var35 = var16;
                           if (!var2) {
                              if (var16 == 0) {
                                 break label214;
                              }

                              var35 = var15;
                           }

                           if (var35 >= 0) {
                              var18 = this.wp[var15].copyWithCount(1);
                           }
                        }

                        label208: {
                           label207: {
                              label391: {
                                 ItemStack var36 = var18;
                                 if (!var2) {
                                    if (var18 == null) {
                                       break label391;
                                    }

                                    var36 = var18;
                                 }

                                 int var37 = z(var36);
                                 if (!var2) {
                                    if (var37 != this.getTemplateIdForValue(this.w2)) {
                                       break label391;
                                    }

                                    var37 = var15;
                                 }

                                 if (var37 >= 0) {
                                    var10000 = this;
                                    if (var2) {
                                       break label208;
                                    }

                                    if (this.wo != null) {
                                       int var39 = var16;
                                       if (!var2) {
                                          if (var16 == 0) {
                                             break label207;
                                          }

                                          var10000 = this;
                                          if (var2) {
                                             break label208;
                                          }

                                          var39 = (d(this.wp[var15], var18) ? 1 : 0);
                                       }

                                       if (var39 != 0) {
                                          var10000 = this;
                                          if (var2) {
                                             break label208;
                                          }

                                          if (this.wp[var15].getCount() < var18.getMaxStackSize()) {
                                             break label207;
                                          }
                                       }
                                    }
                                 }
                              }

                              hh.Q(b(-12200, -21711), b(-12219, 4547));
                              var10000 = this;
                              break label208;
                           }

                           j var19 = new j(this.w8, this.wo, this.wV, this.wk, this.w2, var6, var5, var15, this.wp, var3[var5], this.wy);
                           var19.o = this.wY;
                           var19.k.merge(this.getTemplateIdForValue(var19.t), 1, Integer::sum);
                           var19.D.put(var5, var19.Z[var5].copy());
                           var19.D.put(var15, var18.copyWithCount(var19.Z[var15].getCount() + 1));
                           this.wH = var19;
                           var19.z = 1;
                           this.wh = false;
                           this.j(var1);
                           hh.Q(
                              b(-12200, -21711),
                              "One-card exchange real="
                                 + var6
                                 + " ->"
                                 + var19.t
                                 + " target="
                                 + var19.N.Z()
                                 + " reference="
                                 + var19.p
                                 + " arrival="
                                 + var5
                                 + " destination="
                                 + var15
                           );
                           this.T();
                           return;
                        }

                        var10000.H(var6, var5);
                        return;
                     }

                     var10000.H(var6, var5);
                  }

                  return;
               }
               break label374;
            }

            String var41;
            label393: {
               int var10002 = var5;
               if (!var2) {
                  if (var5 >= 0) {
                     var41 = b(-12193, 4842);
                     break label393;
                  }

                  var10002 = var10;
               }

               label172: {
                  label394: {
                     if (!var2) {
                        if (var10002 < 1) {
                           var41 = b(-12172, 14263);
                           break label393;
                        }

                        var40 = var8;
                        if (var2) {
                           break label394;
                        }

                        var10002 = var8.isEmpty();
                     }

                     if (var10002 != 0) {
                        break label172;
                     }

                     var40 = var8;
                  }

                  if (!d((ItemStack)var40, var9)) {
                     var41 = b(-12213, 23992);
                     break label393;
                  }
               }

               var41 = b(-12197, -19840);
            }

            this.wG = "slot=" + var7 + " reason=" + var41 + " before=" + k((ItemStack)var8) + " after=" + k(var9);
            return;
         }

         this.wG = "reason=no +1 map total arrival=" + var5;
      }
   }

   private void H(int var1, int var2) {
      this.C(var1, var2, var1, false);
   }

   private void C(int var1, int var2, int var3, boolean var4) {
      java.lang.String var6 = null;
      boolean var5 = iq.Mk;
      ix var10000 = this;
      if (!var5) {
         if (this.wH == null) {
            int var7;
            String var10001;
            String var10002;
            label28: {
               label35: {
                  var6 = b(-12200, -21711);
                  var10001 = Integer.toString(var3);
                  var10002 = Integer.toString(var1);
                  ix var10003 = this;
                  if (!var5) {
                     if (this.wk <= 0) {
                        break label35;
                     }

                     var10003 = this;
                  }

                  var7 = var10003.w2;
                  if (var5 != false) {
                     break label28;
                  }

                  if (var10003.w2 > 0) {
                     var7 = 1;
                     break label28;
                  }
               }

               var7 = 0;
            }

            hh.Q(var6, hh.F(var10001, var10002, (var7 != 0), var4));
         }

         this.w9 = var1;
         this.wl = var2;
         this.wj = Minecraft.getInstance().player.getInventory().getItem(var2).copyWithCount(1);
         this.wh = false;
         this.w2 = -1;
         var10000 = this;
      }

      var10000.wy.clear();
   }

   @Override
   public void tick(Minecraft var1) {
      net.minecraft.client.multiplayer.ClientLevel var9 = null;
      ix var11 = null;
      int var13 = 0;
      ix var14 = null;
      ix var8 = null;
      label182: {
         boolean var2 = iq.Mk;
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label182;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.player == null) {
               break label182;
            }

            var10000 = var1;
         }

         label165: {
            Minecraft var10001;
            label166: {
               label167: {
                  ClientLevel var7 = var10000.level;
                  if (!var2) {
                     if (var10000.level == null) {
                        break label182;
                     }

                     var8 = this;
                     if (var2) {
                        break label167;
                     }

                     var7 = this.wI;
                  }

                  if (var7 != null) {
                     var9 = this.wI;
                     var10001 = var1;
                     if (var2) {
                        break label166;
                     }

                     if (this.wI != var1.level) {
                        this.wH = null;
                        this.wN = -1;
                        this.C();
                     }
                  }

                  var8 = this;
               }

               if (var2) {
                  break label165;
               }

               var9 = var8.wI;
               var10001 = var1;
            }

            if (var9 == var10001.level) {
               var8 = this;
               if (var2) {
                  break label165;
               }

               if (this.wq == var1.level.getGameTime()) {
                  return;
               }
            }

            this.wI = var1.level;
            this.wq = var1.level.getGameTime();
            if (var2) {
               return;
            }

            var8 = this;
         }

         if (var8.wH == null) {
            label170: {
               boolean var10 = com.larpclient.loader.features.q3.b.x().F;
               if (!var2) {
                  if (!var10) {
                     return;
                  }

                  var11 = this;
                  if (var2) {
                     break label170;
                  }

                  this.S(var1);
                  var10 = this.wh;
               }

               if (var10) {
                  var11 = this;
                  if (var2) {
                     break label170;
                  }

                  if (++this.wP > 100) {
                     hh.Q(b(-12200, -21711), "Draw timed out: " + this.wG + " baselineMapCounts=" + this.wy + " receivedMapCounts=" + L(o(var1)));
                     this.clearQueue();
                  }
               }

               var11 = this;
            }

            if (!var2) {
               if (var11.wH != null) {
                  return;
               }

               var11 = this;
            }

            if (!var2) {
               if (var11.wh) {
                  return;
               }

               var11 = this;
            }

            if (!var2) {
               if (var11.w9 <= 0) {
                  return;
               }

               var11 = this;
            }

            Map var12 = var11.w_;
            if (!var2) {
               if (var11.w_ == null) {
                  return;
               }

               var12 = y(var1);
            }

            Map var3 = var12;
            int var4 = 0;
            Iterator var5 = var3.entrySet().iterator();

            label173: {
               while (true) {
                  if (var5.hasNext()) {
                     Entry var6 = (Entry)var5.next();
                     var13 = var4;
                     if (var2) {
                        break;
                     }

                     var4 += Math.max(0, (Integer)var6.getValue() - this.w_.getOrDefault(var6.getKey(), 0));
                     if (!var2) {
                        continue;
                     }
                  }

                  int var15 = var4;
                  if (!var2) {
                     var15 = var4 == 0 ? this.wt + 1 : 0;
                  }

                  this.wt = var15;
                  var14 = this;
                  if (var2) {
                     break label173;
                  }

                  var13 = this.wt;
                  break;
               }

               if (var13 < 6) {
                  return;
               }

               var14 = this;
            }

            var14.C();
            return;
         }

         this.wH.z++;
         this.T(var1);
         return;
      }

      this.wH = null;
      this.wN = -1;
      this.C();
      this.wI = null;
   }

   private void T(Minecraft var1) {
      net.minecraft.world.item.ItemStack var41 = null;
      int var17 = 0;
      j var21 = null;
      j var22 = null;
      j var24 = null;
      j var27 = null;
      int var29 = 0;
      int var31 = 0;
      j var32 = null;
      AbstractContainerMenu var33 = null;
      AbstractContainerMenu var36 = null;
      ix var38 = null;
      j var49 = null;
      boolean var51 = false;
      boolean var52 = false;
      int var53 = 0;
      ItemStack var55 = null;
      boolean var56 = false;
      int var64 = 0;
      boolean var2;
      j var3;
      label711: {
         label714: {
            j var10000;
            var3 = this.wH;
            var2 = iq.Mk;
            var10000 = var3;
            label709:
            if (!var2) {
               if ((var3 == 0).b) {
                  var10000 = var3;
                  if (var2) {
                     break label709;
                  }

                  if (var3.F.P(var3.Y)) {
                     break label714;
                  }
               }

               var10000 = var3;
            }

            if (!var2) {
               if (!Objects.equals(var10000.Q, this.Z())) {
                  break label714;
               }

               var10000 = var3;
            }

            if (var10000.s.equals(this.getAssignedDispenserPosition(var1))) {
               break label711;
            }
         }

         this.W("timeout or assignment changed step=" + var3.a + " sync=" + var3.y + " ready=" + var3.g + " " + var3.X.Q());
      }

      label715: {
         AbstractContainerMenu var4;
         AbstractContainerMenu var19;
         label716: {
            var4 = var1.player.containerMenu;
            int var18 = var3.y;
            if (!var2) {
               if (var3.y < 0) {
                  j var58 = var3;
                  if (!var2) {
                     if (var3.z >= 100) {
                        this.W(b(-12209, -2382));
                     }

                     var58 = var3;
                  }

                  boolean var59 = var58.c;
                  if (!var2) {
                     if (!var58.c) {
                        if (var1.gui.screen() == null) {
                           var19 = var4;
                           if (!var2) {
                              if (var4 != var1.player.inventoryMenu) {
                                 return;
                              }

                              var19 = var4;
                           }

                           boolean var61 = var19.getCarried().isEmpty();
                           if (!var2) {
                              if (!var61) {
                                 return;
                              }

                              var61 = var3.X.d(var3.z);
                           }

                           if (var61) {
                              this.y(var1, var3);
                           }
                        }

                        return;
                     }

                     var59 = var4.getCarried().isEmpty();
                  }

                  if (!var59) {
                     var3.D.clear();
                     this.wN = -1;
                  }

                  this.Z(var1, false);
                  return;
               }

               var19 = var4;
               if (var2) {
                  break label716;
               }

               var18 = (var4 instanceof DispenserMenu ? 1 : 0);
            }

            if (var18 == 0) {
               break label715;
            }

            var19 = var4;
         }

         if (!var2) {
            if (var19 != var3.E) {
               break label715;
            }

            var19 = var4;
         }

         label720: {
            int var20 = var19.containerId;
            if (!var2) {
               if (var19.containerId != var3.y) {
                  break label715;
               }

               var21 = var3;
               if (var2) {
                  break label720;
               }

               var20 = var3.l;
            }

            if (var20 != 0) {
               return;
            }

            var21 = var3;
         }

         if (!var2) {
            if (var21.g && var1.gameMode != null) {
               var22 = var3;
               label664:
               if (!var2) {
                  if (!var3.c) {
                     var22 = var3;
                     if (var2) {
                        break label664;
                     }

                     if (!var3.X.s()) {
                        return;
                     }
                  }

                  var22 = var3;
               }

               label765: {
                  label629:
                  if (!var2) {
                     label654: {
                        if (var22.b) {
                           int var10001;
                           var10001 = var3.u;
                           label651:
                           if (!var2) {
                              if (var3.u >= 0) {
                                 var10001 = r8.d((ItemStack)var3.d.get(var3.u), var3.O);
                                 if (var2) {
                                    break label651;
                                 }

                                 if (var10001 == 0) {
                                    var10001 = 0;
                                    break label651;
                                 }
                              }

                              var10001 = 1;
                           }

                           var23 = var3.F.q((var10001 != 0), r8.d((ItemStack)var3.d.get(var3.W), var3.i), r8.d(var3.K, var3.x));
                           if (var2) {
                              break label765;
                           }

                           if (!var23) {
                              break label654;
                           }

                           hh.y("HigherLower Click confirmed " + b(var3));
                           var24 = var3;
                           label647:
                           if (!var2) {
                              var3.b = (false ? 1 : 0);
                              if (!var3.c) {
                                 var24 = var3;
                                 if (var2) {
                                    break label647;
                                 }

                                 if (var3.a == 3) {
                                    var3.D.put(var3.A, ((ItemStack)var3.d.get(var3.W)).copy());
                                 }
                              }

                              var22 = var3;
                              if (var2) {
                                 break label629;
                              }

                              var3.e = 0;
                              var24 = var3;
                           }

                           if (!var24.c) {
                              var3.a += 3;
                              if (var2) {
                                 break label654;
                              }
                           }
                        }

                        var22 = var3;
                        break label629;
                     }

                     var23 = var3.F.L();
                     break label765;
                  }

                  int var25 = (var22.c ? 1 : 0);
                  if (!var2) {
                     if (var22.c) {
                        this.l(var1, var4, var3);
                        return;
                     }

                     var25 = F(var4, var1, var3.r);
                  }

                  int var5 = var25;
                  int var6 = F(var4, var1, var3.A);
                  if (!var2) {
                     label417:
                     if (var5 >= 0) {
                        int var7;
                        ItemStack var8;
                        ItemStack var9;
                        label616: {
                           label615: {
                              label614: {
                                 label613: {
                                    label776: {
                                       label768: {
                                          int var26 = var6;
                                          if (!var2) {
                                             if (var6 < 0) {
                                                break label417;
                                             }

                                             var27 = var3;
                                             if (var2) {
                                                break label768;
                                             }

                                             var26 = var3.a;
                                          }

                                          if (var26 == 0) {
                                             byte var28 = (byte)(var4.getCarried().isEmpty() ? 1 : 0);
                                             if (!var2) {
                                                if (var28 == 0) {
                                                   this.W(b(-12194, -26182));
                                                   return;
                                                }

                                                var28 = 0;
                                             }

                                             var7 = var28;

                                             j var62;
                                             label601:
                                             while (true) {
                                                if (var7 < var3.Z.length) {
                                                   var29 = var7;
                                                   var62 = var3;
                                                   if (var2) {
                                                      break;
                                                   }

                                                   label596: {
                                                      label595: {
                                                         var8 = var7 == var3.r ? var3.T.copyWithCount(var3.Z[var7].getCount() + 1) : var3.Z[var7];
                                                         var9 = var1.player.getInventory().getItem(var7);
                                                         int var30 = var7;
                                                         if (!var2) {
                                                            if (var7 != var3.r) {
                                                               var31 = var7;
                                                               if (var2) {
                                                                  break label595;
                                                               }

                                                               if (var7 != var3.A) {
                                                                  var31 = (Z(var9, var8) ? 1 : 0);
                                                                  break label595;
                                                               }
                                                            }

                                                            var30 = r8.d(var9, var8);
                                                         }

                                                         if (var30 == 0) {
                                                            break label616;
                                                         }
                                                         break label596;
                                                      }

                                                      if (var31 == 0) {
                                                         break label616;
                                                      }
                                                   }

                                                   var7++;
                                                   if (!var2) {
                                                      continue;
                                                   }
                                                }

                                                var32 = var3;
                                                label581:
                                                if (!var2) {
                                                   if (var3.R < 0) {
                                                      var7 = 0;

                                                      while (var7 < 9) {
                                                         label737: {
                                                            label738: {
                                                               var29 = var7;
                                                               if (!var2) {
                                                                  var62 = var3;
                                                                  if (var2) {
                                                                     break label601;
                                                                  }

                                                                  if (var7 == var3.o) {
                                                                     break label737;
                                                                  }

                                                                  var33 = var4;
                                                                  if (var2) {
                                                                     break label738;
                                                                  }

                                                                  var29 = ItemStack.isSameItemSameComponents(
                                                                     var4.getSlot(var7).getItem(), var4.getSlot(var5).getItem()
                                                                  );
                                                               }

                                                               if (var29 == 0) {
                                                                  break label737;
                                                               }

                                                               var33 = var3.d.get(var7);
                                                            }

                                                            boolean var34 = ((net.minecraft.world.item.ItemStack)null).isSameItemSameComponents((ItemStack)var33, (ItemStack)var3.d.get(var5));
                                                            if (!var2) {
                                                               if (!var34) {
                                                                  break label737;
                                                               }

                                                               var34 = s(var4.getSlot(var7), var3.T, 1);
                                                            }

                                                            if (var34) {
                                                               var3.R = var7;
                                                               if (!var2) {
                                                                  break;
                                                               }
                                                            }
                                                         }

                                                         var7++;
                                                         if (var2) {
                                                            break;
                                                         }
                                                      }

                                                      var7 = 0;

                                                      while (var7 < 9) {
                                                         var32 = var3;
                                                         if (var2) {
                                                            break label581;
                                                         }

                                                         label741: {
                                                            int var35 = var3.R;
                                                            if (!var2) {
                                                               if (var3.R >= 0) {
                                                                  break label741;
                                                               }

                                                               var35 = var7;
                                                            }

                                                            label742: {
                                                               if (!var2) {
                                                                  if (var35 == var3.o) {
                                                                     break label741;
                                                                  }

                                                                  var36 = var4;
                                                                  if (var2) {
                                                                     break label742;
                                                                  }

                                                                  var35 = (var4.getSlot(var7).getItem().isEmpty() ? 1 : 0);
                                                               }

                                                               if (var35 == 0) {
                                                                  break label741;
                                                               }

                                                               var36 = var3.d.get(var7);
                                                            }

                                                            boolean var37 = ((ItemStack)var36).isEmpty();
                                                            if (!var2) {
                                                               if (!var37) {
                                                                  break label741;
                                                               }

                                                               var37 = s(var4.getSlot(var7), var3.T, 1);
                                                            }

                                                            if (var37) {
                                                               var3.R = var7;
                                                               if (!var2) {
                                                                  break;
                                                               }
                                                            }
                                                         }

                                                         var7++;
                                                         if (var2) {
                                                            break;
                                                         }
                                                      }
                                                   }

                                                   var32 = var3;
                                                }

                                                if (!var2) {
                                                   if (var32.o < 0) {
                                                      break label776;
                                                   }

                                                   var32 = var3;
                                                }

                                                if (!var2) {
                                                   if (var32.o >= 9) {
                                                      break label776;
                                                   }

                                                   var32 = var3;
                                                }

                                                var29 = var32.R;
                                                if (!var2) {
                                                   if (var32.R < 0) {
                                                      break label776;
                                                   }

                                                   var38 = this;
                                                   if (var2) {
                                                      break label615;
                                                   }

                                                   var29 = this.h(var4.getSlot(var3.o).getItem());
                                                }

                                                var62 = var3;
                                                break;
                                             }

                                             if (var29 != var62.t) {
                                                break label776;
                                             }

                                             var19 = var4;
                                             int var63 = var3.o;
                                             if (!var2) {
                                                if (!var4.getSlot(var3.o).mayPickup(var1.player)) {
                                                   break label776;
                                                }

                                                var19 = var4;
                                                var63 = var6;
                                             }

                                             label496: {
                                                label745: {
                                                   boolean var40 = var19.getSlot(var63).mayPlace(var4.getSlot(var3.o).getItem());
                                                   if (!var2) {
                                                      if (!var40) {
                                                         break label776;
                                                      }

                                                      var41 = var3.Z;
                                                      if (var2) {
                                                         break label745;
                                                      }

                                                      var40 = var3.Z[var3.A].isEmpty();
                                                   }

                                                   if (!var40) {
                                                      var42 = var3.Z[var3.A];
                                                      if (var2) {
                                                         break label496;
                                                      }

                                                      if (!d(var42, var4.getSlot(var3.o).getItem())) {
                                                         break label776;
                                                      }
                                                   }

                                                   var41 = var3.Z;
                                                }

                                                var42 = var41[var3.A];
                                             }

                                             label747: {
                                                int var43 = var42.getCount();
                                                if (!var2) {
                                                   if (var43 + 1 > var4.getSlot(var6).getMaxStackSize(var4.getSlot(var3.o).getItem())) {
                                                      break label776;
                                                   }

                                                   var19 = var4;
                                                   var64 = var5;
                                                   if (var2) {
                                                      break label747;
                                                   }

                                                   var43 = (var4.getSlot(var5).mayPickup(var1.player) ? 1 : 0);
                                                }

                                                if (var43 == 0) {
                                                   break label776;
                                                }

                                                var19 = var4;
                                                var64 = var3.o;
                                             }

                                             ItemStack var14 = var19.getSlot(var64).getItem();
                                             label512:
                                             if (!var2) {
                                                if (!var3.Z[var3.A].isEmpty()) {
                                                   ItemStack var45 = var14;
                                                   if (!var2) {
                                                      if (!ItemStack.isSameItemSameComponents(var14, var4.getSlot(var6).getItem())) {
                                                         break label614;
                                                      }

                                                      if (var2) {
                                                         break label512;
                                                      }

                                                      var45 = (ItemStack)var3.d.get(var3.o);
                                                   }

                                                   if (!((net.minecraft.world.item.ItemStack)null).isSameItemSameComponents(var45, (ItemStack)var3.d.get(var6))) {
                                                      break label614;
                                                   }
                                                }

                                                var3.I = var14.copy();
                                                var3.P = var4.getSlot(var3.R).getItem().copy();
                                                var3.D.put(var3.A, var14.copyWithCount(var3.Z[var3.A].getCount() + 1));
                                             }

                                             this.C(var1, var4, var5, var3.R);
                                             if (!var2) {
                                                return;
                                             }
                                          }

                                          var27 = var3;
                                       }

                                       if (!var2) {
                                          if (var27.a == 3) {
                                             var19 = var4;
                                             if (!var2) {
                                                if (!var4.getCarried().isEmpty()) {
                                                   break label613;
                                                }

                                                var19 = var4;
                                             }

                                             int var65;
                                             label751: {
                                                label752: {
                                                   var65 = var3.o;
                                                   if (!var2) {
                                                      if (!r8.d(var19.getSlot(var3.o).getItem(), var3.I)) {
                                                         break label613;
                                                      }

                                                      var19 = var4;
                                                      var65 = var5;
                                                      if (var2) {
                                                         break label752;
                                                      }
                                                   }

                                                   if (!r8.d(var19.getSlot(var65).getItem(), var3.Z[var3.r])) {
                                                      break label613;
                                                   }

                                                   var19 = var4;
                                                   var65 = var6;
                                                   if (var2) {
                                                      break label751;
                                                   }
                                                }

                                                if (!r8.d(var19.getSlot(var65).getItem(), var3.Z[var3.A])) {
                                                   break label613;
                                                }

                                                var19 = var4;
                                                var65 = var6;
                                             }

                                             if (!s(var19.getSlot(var65), var4.getSlot(var3.o).getItem(), 1)) {
                                                break label613;
                                             }

                                             this.C(var1, var4, var3.o, var6);
                                             if (!var2) {
                                                return;
                                             }
                                          }

                                          var27 = var3;
                                       }

                                       label409: {
                                          label753: {
                                             ItemStack var47 = var27.K;
                                             if (!var2) {
                                                if (!var27.K.isEmpty()) {
                                                   break label753;
                                                }

                                                var47 = var4.getCarried();
                                             }

                                             label754: {
                                                boolean var48 = var47.isEmpty();
                                                if (!var2) {
                                                   if (!var48) {
                                                      break label753;
                                                   }

                                                   var49 = var3;
                                                   if (var2) {
                                                      break label754;
                                                   }

                                                   var48 = var3.k.equals(L(o(var1)));
                                                }

                                                if (!var48) {
                                                   break label753;
                                                }

                                                var49 = var3.d.get(var3.o);
                                             }

                                             ItemStack var50 = (ItemStack)var49;
                                             ItemStack var66 = var3.I;
                                             int var10002 = var3.I.getCount();
                                             if (!var2) {
                                                if (!r8.d(var50, var66.copyWithCount(var10002 - 1))) {
                                                   break label753;
                                                }

                                                var50 = (ItemStack)var3.d.get(var3.R);
                                                var66 = var3.T;
                                                var10002 = var3.P.getCount() + 1;
                                             }

                                             var51 = r8.d(var50, var66.copyWithCount(var10002));
                                             if (var2) {
                                                break label409;
                                             }

                                             if (var51) {
                                                var51 = true;
                                                break label409;
                                             }
                                          }

                                          var51 = false;
                                       }

                                       boolean var15 = var51;
                                       int var16 = 0;

                                       label381: {
                                          while (var16 < var3.Z.length) {
                                             var52 = var15;
                                             if (var2 || var2) {
                                                break label381;
                                             }

                                             if (!var15) {
                                                break;
                                             }

                                             ItemStack var10;
                                             var17 = F(var4, var1, var16);
                                             var10 = var16 == var3.A ? (ItemStack)var3.D.get(var16) : var3.Z[var16];
                                             var53 = var16;
                                             label377:
                                             if (!var2) {
                                                if (var16 != var3.r) {
                                                   var53 = var16;
                                                   if (var2) {
                                                      break label377;
                                                   }

                                                   if (var16 != var3.A) {
                                                      var53 = 0;
                                                      break label377;
                                                   }
                                                }

                                                var53 = 1;
                                             }

                                             label369: {
                                                label368: {
                                                   label757: {
                                                      int var11 = var53;
                                                      int var54 = var17;
                                                      if (!var2) {
                                                         if (var17 < 0) {
                                                            break label757;
                                                         }

                                                         var54 = var11;
                                                      }

                                                      label758: {
                                                         if (!var2) {
                                                            if (var54 != 0) {
                                                               ItemStack var57 = (ItemStack)var3.d.get(var17);
                                                               if (!var2) {
                                                                  if (!r8.d(var57, var10)) {
                                                                     break label757;
                                                                  }

                                                                  var57 = var1.player.getInventory().getItem(var16);
                                                               }

                                                               if (r8.d(var57, var10)) {
                                                                  break label368;
                                                               }
                                                               break label757;
                                                            }

                                                            var55 = (ItemStack)var3.d.get(var17);
                                                            if (var2) {
                                                               break label758;
                                                            }

                                                            var54 = (Z(var55, var10) ? 1 : 0);
                                                         }

                                                         if (var54 == 0) {
                                                            break label757;
                                                         }

                                                         var55 = var1.player.getInventory().getItem(var16);
                                                      }

                                                      var56 = Z(var55, var10);
                                                      if (var2) {
                                                         break label369;
                                                      }

                                                      if (var56) {
                                                         break label368;
                                                      }
                                                   }

                                                   var56 = false;
                                                   break label369;
                                                }

                                                var56 = true;
                                             }

                                             var15 = var56;
                                             if (!var2) {
                                                if (!var15) {
                                                   this.W(
                                                      "final slot="
                                                         + var16
                                                         + " expected="
                                                         + k(var10)
                                                         + " server="
                                                         + (var17 < 0 ? b(-12218, -16423) : k((ItemStack)var3.d.get(var17)))
                                                         + " local="
                                                         + k(var1.player.getInventory().getItem(var16))
                                                   );
                                                }

                                                var16++;
                                             }

                                             if (var2) {
                                                break;
                                             }
                                          }

                                          var52 = var15;
                                       }

                                       if (!var52) {
                                          this.W(
                                             "final quantity ledger mismatch expectedCounts="
                                                + var3.k
                                                + " receivedCounts="
                                                + L(o(var1))
                                                + " source="
                                                + k((ItemStack)var3.d.get(var3.o))
                                                + " expectedSource="
                                                + k(var3.I.copyWithCount(var3.I.getCount() - 1))
                                                + " deposit="
                                                + k((ItemStack)var3.d.get(var3.R))
                                                + " expectedDeposit="
                                                + k(var3.T.copyWithCount(var3.P.getCount() + 1))
                                          );
                                          return;
                                       }

                                       this.Z(var1, true);
                                       return;
                                    }

                                    var38 = this;
                                    break label615;
                                 }

                                 this.W(b(-12169, 16212));
                                 return;
                              }

                              this.W(b(-12199, 4323));
                              return;
                           }

                           var38.W(b(-12208, 17360));
                           return;
                        }

                        this.W("inventory changed before extraction slot=" + var7 + " expected=" + k(var8) + " received=" + k(var9));
                        return;
                     }

                     this.W(b(-12201, 22262));
                  }

                  return;
               }

               if (var23) {
                  this.W("click not confirmed; no replay " + b(var3));
                  this.U(var1, var4, var3);
               }

               return;
            }

            var21 = var3;
         }

         if (var21.c) {
            this.U(var1, var4, var3);
         }

         return;
      }

      this.W(b(-12223, 26829));
      var3.D.clear();
      this.wN = -1;
      this.Z(var1, false);
   }

   private void C(Minecraft var1, AbstractContainerMenu var2, int var3, int var4) {
      net.minecraft.world.inventory.Slot var27 = null;
      net.minecraft.client.multiplayer.@org.jspecify.annotations.Nullable PlayerInfo var40 = null;
      net.minecraft.world.inventory.Slot var37 = null;
      AbstractContainerMenu var31 = null;
      ItemStack var32 = null;
      boolean var33 = false;
      Slot var35 = null;
      int var41 = 0;
      int var42 = 0;
      int var45 = 0;
      j var6 = this.wH;
      boolean var5 = iq.Mk;
      j var10000 = var6;
      if (!var5) {
         if (var6.b) {
            return;
         }

         var10000 = var6;
      }

      if (!var5) {
         if (var10000.c) {
            return;
         }

         var10000 = var6;
      }

      if (!var5) {
         if (var10000.l) {
            return;
         }

         var10000 = var6;
      }

      label508:
      if (var10000.g && var2 == var6.E) {
         var10000 = var6;
         if (!var5) {
            if (var6.d.size() != var2.slots.size()) {
               break label508;
            }

            var10000 = var6;
         }

         ItemStack var29 = var10000.K;
         if (!var5) {
            if (!var10000.K.isEmpty()) {
               break label508;
            }

            var29 = var2.getCarried();
         }

         byte var30 = (byte)(var29.isEmpty() ? 1 : 0);
         if (!var5) {
            if (var30 == 0) {
               break label508;
            }

            var30 = 0;
         }

         int var7 = var30;

         int var10001;
         while (true) {
            if (var7 < var6.d.size()) {
               var31 = var2;
               var10001 = var7;
               if (var5) {
                  break;
               }

               if (!r8.d(var2.getSlot(var7).getItem(), (ItemStack)var6.d.get(var7))) {
                  this.W("pre-batch local/server mismatch slot=" + var7);
                  this.U(var1, var2, var6);
                  return;
               }

               var7++;
               if (!var5) {
                  continue;
               }
            }

            var31 = var2;
            var10001 = var3;
            break;
         }

         Slot var8;
         ItemStack var9;
         ItemStack var10;
         ItemStack var11;
         ItemStack var12;
         label480: {
            label479: {
               label528: {
                  var27 = var31.getSlot(var10001);
                  var8 = var2.getSlot(var4);
                  var9 = var27.getItem().copy();
                  var10 = var8.getItem().copy();
                  var11 = (ItemStack)var6.d.get(var3);
                  var12 = (ItemStack)var6.d.get(var4);
                  var32 = var10;
                  label477:
                  if (!var5) {
                     if (!var10.isEmpty()) {
                        var32 = var9;
                        if (var5) {
                           break label477;
                        }

                        if (!ItemStack.isSameItemSameComponents(var9, var10)) {
                           break label528;
                        }
                     }

                     var32 = var12;
                  }

                  var33 = var32.isEmpty();
                  if (var5) {
                     break label480;
                  }

                  if (var33) {
                     break label479;
                  }

                  var33 = ItemStack.isSameItemSameComponents(var11, var12);
                  if (var5) {
                     break label480;
                  }

                  if (var33) {
                     break label479;
                  }
               }

               var33 = false;
               break label480;
            }

            var33 = true;
         }

         boolean var13 = var33;
         com.larpclient.loader.features.q3.rs.j var14 = rs.batch(
            var3,
            var4,
            var11.getCount(),
            var12.getCount(),
            var13,
            Math.min(var27.getMaxStackSize(var11), var11.getMaxStackSize()),
            Math.min(var8.getMaxStackSize(var11), var11.getMaxStackSize())
         );
         com.larpclient.loader.features.q3.rs.j var15 = rs.batch(
            var3,
            var4,
            var9.getCount(),
            var10.getCount(),
            var13,
            Math.min(var27.getMaxStackSize(var9), var9.getMaxStackSize()),
            Math.min(var8.getMaxStackSize(var9), var9.getMaxStackSize())
         );
         if (!var5) {
            label436:
            if (var14 != null) {
               label531: {
                  boolean var34 = var14.equals(var15);
                  if (!var5) {
                     if (!var34) {
                        break label436;
                     }

                     var35 = var27;
                     if (var5) {
                        break label531;
                     }

                     var34 = var27.mayPickup(var1.player);
                  }

                  if (!var34) {
                     break label436;
                  }

                  var35 = var8;
               }

               if (!var5) {
                  if (!var35.mayPlace(var9)) {
                     break label436;
                  }

                  var35 = var8;
               }

               int var36 = (var35.mayPlace(var11) ? 1 : 0);
               if (!var5) {
                  if (var36 == 0) {
                     break label436;
                  }

                  var36 = var14.clicks();
               }

               label445: {
                  label533: {
                     if (!var5) {
                        if (var36 != 3) {
                           break label445;
                        }

                        var37 = var27;
                        if (var5) {
                           break label533;
                        }

                        var36 = (var27.mayPlace(var9) ? 1 : 0);
                     }

                     if (var36 == 0) {
                        break label436;
                     }

                     var37 = var27;
                  }

                  if (!var37.mayPlace(var11)) {
                     break label436;
                  }
               }

               var6.u = var3;
               var10000 = var6;
               ItemStack var48 = var11.copyWithCount(var14.returned().slotCount());
               if (!var5) {
                  var6.O = var48;
                  var6.W = var4;
                  var10000 = var6;
                  var48 = var12.isEmpty() ? var11 : var12;
               }

               label417: {
                  var10000.i = var48.copyWithCount(var14.placement().slotCount());
                  var6.x = ItemStack.EMPTY;
                  var6.b = (true ? 1 : 0);
                  var6.e = 0;
                  ClientPacketListener var16 = var1.getConnection();
                  ClientPacketListener var39 = var16;
                  if (!var5) {
                     if (var16 == null) {
                        var40 = null;
                        break label417;
                     }

                     var39 = var16;
                  }

                  var40 = var39.getPlayerInfo(var1.player.getUUID());
               }

               label411: {
                  PlayerInfo var17 = var40;
                  PlayerInfo var49 = var17;
                  if (!var5) {
                     if (var17 == null) {
                        var10001 = 0;
                        break label411;
                     }

                     var49 = var17;
                  }

                  var10001 = var49.getLatency();
               }

               var6.F.o(var10001);
               var6.F.K(var2, var4, var3, this.wL);
               var6.j = var6.C = var6.n = b(-12217, -2877);
               int var18 = 0;

               label559: {
                  label402: {
                     while (var18 < var14.clicks()) {
                        var41 = var18;
                        if (var5) {
                           break label559;
                        }

                        if (!var5) {
                           var41 = var18 == 1 ? var4 : var3;
                        }

                        int var19;
                        label398: {
                           var19 = var41;
                           var42 = var18;
                           if (!var5) {
                              if (var18 == 0) {
                                 var42 = var14.pickupButton();
                                 break label398;
                              }

                              var42 = var18;
                           }

                           if (!var5) {
                              var42 = var42 == 1 ? 1 : 0;
                           }
                        }

                        int var20 = var42;
                        var6.S = var20;
                        var10001 = var18;
                        if (!var5) {
                           var10001 = var18 == var14.clicks() - 1 ? 1 : 0;
                        }

                        this.wR = (var10001 != 0);

                        try {
                           var1.gameMode.handleContainerInput(var2.containerId, var19, var20, ContainerInput.PICKUP, var1.player);
                        } finally {
                           this.wR = false;
                        }

                        int var43 = var18;
                        if (!var5) {
                           var43 = var18 == 2 ? var14.returned().slotCount() : var14.pickup().slotCount();
                        }

                        int var21 = var43;
                        int var44 = var18;
                        if (!var5) {
                           var44 = var18 == 0 ? var10.getCount() : var14.placement().slotCount();
                        }

                        int var22;
                        label386: {
                           var22 = var44;
                           var45 = var18;
                           if (!var5) {
                              if (var18 == 0) {
                                 var45 = var14.pickup().cursorCount();
                                 break label386;
                              }

                              var45 = var18;
                           }

                           if (!var5) {
                              var45 = var45 == 1 ? var14.placement().cursorCount() : 0;
                           }
                        }

                        int var23 = var45;
                        ItemStack var46 = var10;
                        if (!var5) {
                           var46 = var10.isEmpty() ? var9 : var10;
                        }

                        ItemStack var24 = var46.copyWithCount(var22);
                        if (var5) {
                           return;
                        }

                        if (!ItemStack.matches(var27.getItem(), var9.copyWithCount(var21))) {
                           break label402;
                        }

                        ItemStack var47 = var8.getItem();
                        ItemStack var52 = var24;
                        if (!var5) {
                           if (!ItemStack.matches(var47, var24)) {
                              break label402;
                           }

                           var47 = var2.getCarried();
                           var52 = var9.copyWithCount(var23);
                        }

                        if (!ItemStack.matches(var47, var52)) {
                           break label402;
                        }

                        var18++;
                        if (var5) {
                           break;
                        }
                     }

                     var41 = var14.clicks();
                     break label559;
                  }

                  this.W("batch prediction diverged after click=" + var18 + "; no replay");
                  this.U(var1, var2, var6);
                  return;
               }

               hh.y("HigherLower Batch issued clicks=" + var41 + " source=" + var3 + " " + b(var6));
               return;
            }

            this.W(b(-12215, 7494));
         }

         return;
      }

      this.W(b(-12210, -18526));
   }

   private void M(Minecraft var1, AbstractContainerMenu var2, int var3, int var4) {
      int var13 = 0;
      boolean var5 = iq.Mk;
      j var6 = this.wH;
      if (!var5) {
         var6.u = -1;
         label157:
         if (r8.d(var2.getSlot(var3).getItem(), (ItemStack)var6.d.get(var3))) {
            Object var10000 = var2;
            if (!var5) {
               if (!r8.d(var2.getCarried(), var6.K)) {
                  break label157;
               }

               var10000 = var6.d.get(var3);
            }

            ItemStack var7;
            ItemStack var8;
            int var10001;
            boolean var10003;
            var7 = (ItemStack)var10000;
            var8 = var6.K;
            var13 = var7.getCount();
            var10001 = var8.getCount();
            var10003 = var8.isEmpty();
            label147:
            if (!var5) {
               if (!var10003) {
                  Slot var17 = var2.getSlot(var3);
                  int var10005 = var4;
                  if (!var5) {
                     var10005 = var4 == 1 ? 1 : var8.getCount();
                  }

                  var10003 = s(var17, var8, var10005);
                  if (var5) {
                     break label147;
                  }

                  if (!var10003) {
                     var10003 = false;
                     break label147;
                  }
               }

               var10003 = true;
            }

            int var18;
            label138: {
               var18 = (var8.isEmpty() ? 1 : 0);
               if (!var5) {
                  if (var18 != 0) {
                     var18 = 0;
                     break label138;
                  }

                  var18 = var2.getSlot(var3).getMaxStackSize(var8);
               }

               var18 = Math.min(var18, var8.getMaxStackSize());
            }

            rs var9 = rs.plan(var13, var10001, var4, var10003, var18);
            if (!var5) {
               if (var9 != null) {
                  j var14 = var6;
                  ItemStack var15 = var7;
                  if (!var5) {
                     var15 = var7.isEmpty() ? var8 : var7;
                  }

                  ItemStack var16 = var15.copyWithCount(var9.slotCount());
                  if (!var5) {
                     var6.i = var16;
                     var14 = var6;
                     var16 = var8.isEmpty() ? var7 : var8;
                  }

                  var14.x = var16.copyWithCount(var9.cursorCount());
                  var6.b = (true ? 1 : 0);
                  var6.W = var3;
                  var6.S = var4;
                  var6.e = 0;
                  var6.F.B(var2, var3, this.wL);
                  var6.j = var6.C = var6.n = b(-12205, 24985);
                  this.wR = true;

                  try {
                     var1.gameMode.handleContainerInput(var2.containerId, var3, var4, ContainerInput.PICKUP, var1.player);
                  } finally {
                     this.wR = false;
                  }

                  hh.y("HigherLower Click issued " + b(var6));
                  if (!var5) {
                     if (!r8.d(var6.i, (ItemStack)var6.d.get(var3)) && !r8.d(var6.x, var6.K)) {
                        return;
                     }

                     this.W(b(-12206, 217));
                  }

                  this.U(var1, var2, var6);
                  return;
               }

               this.W("transfer unavailable before click slot=" + var3);
            }

            return;
         }

         this.W(
            "pre-click local/server mismatch step="
               + var6.a
               + " slot="
               + var3
               + " localSlot="
               + k(var2.getSlot(var3).getItem())
               + " serverSlot="
               + k((ItemStack)var6.d.get(var3))
               + " localCursor="
               + k(var2.getCarried())
               + " serverCursor="
               + k(var6.K)
         );
         this.U(var1, var2, var6);
      }
   }

   @Override
   public void onInventorySynchronized(int var1, List<ItemStack> var2, ItemStack var3) {
      boolean var10000 = iq.Mk;
      long var5 = ++this.wL;
      boolean var4 = var10000;
      Minecraft var7 = Minecraft.getInstance();
      j var8 = this.wH;
      j var11 = var8;
      if (!var4) {
         if (var8 != null) {
            var8.j = "full seq=" + var5 + " sync=" + var1 + " size=" + var2.size();
         }

         var11 = var8;
      }

      label51:
      if (var11 != null && var7.player != null && var1 == var8.y && var7.player.containerMenu == var8.E) {
         List var12 = var2;
         if (!var4) {
            if (var2.size() != var8.E.slots.size()) {
               break label51;
            }

            var8.d.clear();
            var12 = var2;
         }

         label57: {
            for (ItemStack var10 : var12) {
               var8.d.add(var10.copy());
               if (var4) {
                  break label57;
               }

               if (var4) {
                  break;
               }
            }

            var8.K = var3.copy();
            if (var4) {
               return;
            }

            var8.C = var8.n = b(-12171, 19924);
            var8.g = true;
            var8.X.E();
         }

         if (var8.b) {
            var8.F.y(var8.E, var5, true, -1, true);
         }
      }

      this.S(var7);
      this.T();
   }

   @Override
   public void onServerSlot(int var1, int var2, ItemStack var3) {
      j var16 = null;
      long var5 = ++this.wL;
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var7 = Minecraft.getInstance();
      boolean var4 = (var10000 != 0);
      j var8 = this.wH;
      j var11 = var8;
      if (!var4) {
         if (var8 != null) {
            var8.j = "slot seq=" + var5 + " sync=" + var1 + " slot=" + var2 + " " + k(var3);
         }

         var11 = var8;
      }

      label146: {
         if (!var4) {
            if (var11 == null) {
               break label146;
            }

            var11 = var8;
         }

         label141:
         if (var11.g) {
            Minecraft var12 = var7;
            if (!var4) {
               if (var7.player == null) {
                  break label141;
               }

               var12 = var7;
            }

            label135:
            if (var12.player.containerMenu == var8.E) {
               var10000 = var1;
               label133:
               if (!var4) {
                  if (var1 == -1) {
                     var10000 = var2;
                     if (var4) {
                        break label133;
                     }

                     if (var2 == -1) {
                        var8.K = var3.copy();
                        if (var4) {
                           return;
                        }

                        var8.n = b(-12198, 30982);
                        if ((var8 == 0).b) {
                           break label135;
                        }

                        var8.F.y(var8.E, var5, false, -1, true);
                        if (!var4) {
                           break label135;
                        }
                     }
                  }

                  var10000 = var1;
               }

               label120:
               if (!var4) {
                  if (var10000 == var8.y) {
                     var10000 = var2;
                     if (var4) {
                        break label120;
                     }

                     if (var2 >= 0) {
                        var10000 = var2;
                        if (var4) {
                           break label120;
                        }

                        if (var2 < var8.d.size()) {
                           j var14 = var8;
                           if (!var4) {
                              var8.d.set(var2, var3.copy());
                              if (var2 == var8.W) {
                                 var8.C = b(-12222, 28831);
                              }

                              var14 = var8;
                           }

                           if (!var4) {
                              if ((var14 == 0).b) {
                                 break label135;
                              }

                              var14 = var8;
                           }

                           var14.F.y(var8.E, var5, false, var2, false);
                           if (!var4) {
                              break label135;
                           }
                        }
                     }
                  }

                  var10000 = var1;
               }

               if (!var4) {
                  if (var10000 != 0) {
                     break label135;
                  }

                  var10000 = var2;
               }

               if (!var4) {
                  if (var10000 < 0) {
                     break label135;
                  }

                  var10000 = var2;
               }

               if (var10000 < var7.player.inventoryMenu.slots.size()) {
                  Slot var9 = var7.player.inventoryMenu.getSlot(var2);
                  int var10 = var9.container == var7.player.getInventory() ? F(var8.E, var7, var9.getContainerSlot()) : -1;
                  if (var4) {
                     return;
                  }

                  label91:
                  if (var10 >= 0) {
                     label156: {
                        var10000 = var10;
                        j var10001 = var8;
                        if (!var4) {
                           if (var10 >= var8.d.size()) {
                              break label91;
                           }

                           var16 = var8;
                           if (var4) {
                              break label156;
                           }

                           var8.d.set(var10, var3.copy());
                           var10000 = var10;
                           var10001 = var8;
                        }

                        if (var10000 == var10001.W) {
                           var8.C = b(-12203, -24216);
                        }

                        var16 = var8;
                     }

                     if (!var4) {
                        if ((var16 == 0).b) {
                           break label91;
                        }

                        var16 = var8;
                     }

                     var16.F.y(var8.E, var5, false, var10, false);
                  }
               }
            }
         }
      }

      this.S(Minecraft.getInstance());
      this.T();
   }

   @Override
   public void onPlayerInventorySlot(int var1, ItemStack var2) {
      j var12 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      long var4 = ++this.wL;
      Minecraft var6 = Minecraft.getInstance();
      boolean var3 = (var10000 != 0);
      j var7 = this.wH;
      j var9 = var7;
      if (!var3) {
         if (var7 != null) {
            var7.j = "player-inventory seq=" + var4 + " index=" + var1 + " " + k(var2);
         }

         var9 = var7;
      }

      label71: {
         if (!var3) {
            if (var9 == null) {
               break label71;
            }

            var9 = var7;
         }

         label66:
         if (var9.g) {
            Minecraft var10 = var6;
            if (!var3) {
               if (var6.player == null) {
                  break label66;
               }

               var10 = var6;
            }

            if (!var3) {
               if (var10.player.containerMenu != var7.E) {
                  break label66;
               }

               var10 = var6;
            }

            int var8 = F(var10.player.containerMenu, var6, var1);
            if (var3) {
               return;
            }

            label54:
            if (var8 >= 0) {
               label78: {
                  var10000 = var8;
                  if (!var3) {
                     if (var8 >= var7.d.size()) {
                        break label54;
                     }

                     var12 = var7;
                     if (var3) {
                        break label78;
                     }

                     var7.d.set(var8, var2.copy());
                     var10000 = var8;
                  }

                  if (var10000 == var7.W) {
                     var7.C = b(-12170, 11458);
                  }

                  var12 = var7;
               }

               if (!var3) {
                  if ((var12 == 0).b) {
                     break label54;
                  }

                  var12 = var7;
               }

               var12.F.y(var7.E, var4, false, var8, false);
            }
         }
      }

      this.S(var6);
      this.T();
   }

   @Override
   public boolean hidesCursor(AbstractContainerMenu var1) {
      boolean var2 = iq.Mk;
      if (this.wH != null) {
         int var10000 = var1.containerId;
         if (!var2) {
            if (var1.containerId != this.wH.y) {
               return false;
            }

            var10000 = (this.wH.D.isEmpty() ? 1 : 0);
         }

         if (var2) {
            return (var10000 != 0);
         }

         if (var10000 == 0) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean blocksUserInteraction() {
      boolean var1 = iq.Mk;
      ix var10000 = this;
      if (!var1) {
         if (this.wH == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.wH.D.isEmpty();
      return var1 ? var2 : !var2;
   }

   @Override
   public int clickRevision(AbstractContainerMenu var1) {
      char var10000 = iq.Mk;
      int var3 = var1.getStateId();
      boolean var2 = (boolean)(var10000 != 0);
      j var4 = this.wH;
      if (var4 != null && var1 == var4.E) {
         var10000 = this.wR;
         label31:
         if (!var2) {
            if (!this.wR) {
               var10000 = var4.l;
               if (var2) {
                  break label31;
               }

               if ((var4 == 0).l) {
                  return var3;
               }
            }

            var10000 = '耀';
         }

         char var5 = var10000;
         var10000 = this.wR;
         if (!var2) {
            if (this.wR) {
               var4.m = var3;
               var4.h = var5;
            }

            var10000 = var5;
         }

         return var10000;
      } else {
         return var3;
      }
   }

   @Override
   public boolean blocksClose() {
      int var10000 = (iq.Mk ? 1 : 0);
      j var2 = this.wH;
      Minecraft var3 = Minecraft.getInstance();
      boolean var1 = (var10000 != 0);
      if (var2 != null && var3.player != null) {
         var10000 = var2.l;
         if (!var1) {
            if ((var2 == 0).l) {
               AbstractContainerMenu var4 = var3.player.containerMenu;
               var10000 = var4.containerId;
               if (!var1) {
                  if (var4.containerId != var2.y) {
                     return false;
                  }

                  var10000 = var2.b;
               }

               if (var1) {
                  return (var10000 != 0);
               }

               if (var10000 != 0) {
                  return true;
               }

               if (var1) {
                  return var2.g;
               }

               if (!var2.g) {
                  return true;
               }

               byte var7 = (byte)(var4.getCarried().isEmpty() ? 1 : 0);
               if (var1) {
                  return (var7 != 0);
               }

               if (var7 == 0) {
                  return true;
               }

               boolean var8 = var2.K.isEmpty();
               if (var1) {
                  return var8;
               }

               if (!var8) {
                  return true;
               }

               return false;
            }

            var10000 = ((0 != 0) ? 1 : 0);
         }

         return var10000;
      } else {
         return false;
      }
   }

   @Override
   public boolean allowsRecoveryOpen(BlockPos var1) {
      boolean var2 = iq.Mk;
      ix var10000 = this;
      if (!var2) {
         if (this.wH == null) {
            return false;
         }

         var10000 = this;
      }

      j var3 = var10000.wH;
      if (!var2) {
         if (var10000.wH.y >= 0) {
            return false;
         }

         var3 = this.wH;
      }

      boolean var4 = var3.s.equals(var1);
      return var2 ? var4 : var4;
   }

   public boolean S(BlockPos var1) {
      boolean var2 = iq.Mk;
      ix var10000 = this;
      if (!var2) {
         if (this.wH == null) {
            return true;
         }

         var10000 = this;
      }

      j var3 = var10000.wH;
      if (!var2) {
         if (var10000.wH.y >= 0) {
            return false;
         }

         var3 = this.wH;
      }

      boolean var4 = var3.s.equals(var1);
      return var2 ? var4 : var4;
   }

   private void l(Minecraft var1, AbstractContainerMenu var2, j var3) {
      int var13 = 0;
      AbstractContainerMenu var18 = null;
      boolean var4 = iq.Mk;
      if ((var3 == 0).l) {
         ItemStack var5;
         ItemStack var10000;
         var5 = var2.getCarried();
         var10000 = var5;
         label146:
         if (!var4) {
            if (var5.isEmpty()) {
               var10000 = var3.K;
               if (var4) {
                  break label146;
               }

               if (var3.K.isEmpty()) {
                  label160: {
                     var13 = (var3.I.isEmpty() ? 1 : 0);
                     label96:
                     if (!var4) {
                        if (var13 == 0) {
                           ItemStack var6;
                           var6 = var2.getSlot(var3.o).getItem();
                           var10000 = var6;
                           label103:
                           if (!var4) {
                              if (!var6.isEmpty()) {
                                 var10000 = var6;
                                 if (var4) {
                                    break label103;
                                 }

                                 if (!d(var6, var3.I)) {
                                    break label160;
                                 }
                              }

                              var10000 = var3.I;
                           }

                           var13 = var10000.getCount();
                           if (var4) {
                              break label96;
                           }

                           if (var13 - var6.getCount() > 1) {
                              break label160;
                           }
                        }

                        var13 = 0;
                     }

                     int var9 = var13;

                     label86: {
                        while (true) {
                           if (var9 < var3.Z.length) {
                              ItemStack var7 = var3.Z[var9];
                              ItemStack var8 = var1.player.getInventory().getItem(var9);
                              if (var4) {
                                 break;
                              }

                              if (!var4) {
                                 if (!var7.isEmpty()) {
                                    var10000 = var7;
                                    if (!var4) {
                                       if (!d(var7, var8)) {
                                          break label86;
                                       }

                                       var10000 = var8;
                                    }

                                    if (var10000.getCount() < var7.getCount()) {
                                       break label86;
                                    }
                                 }

                                 var9++;
                              }

                              if (!var4) {
                                 continue;
                              }
                           }

                           this.Z(var1, false);
                           break;
                        }

                        return;
                     }

                     this.U(var1, var2, var3);
                     return;
                  }

                  this.U(var1, var2, var3);
                  return;
               }
            }

            var10000 = var5;
         }

         int var16 = r8.d(var10000, var3.K);
         if (!var4) {
            if (var16 == 0) {
               return;
            }

            var16 = this.h(var5);
         }

         if (!var4) {
            var16 = var16 == var3.t ? var3.o : F(var2, var1, var3.r);
         }

         label136: {
            label135: {
               int var10 = var16;
               int var17 = var10;
               if (!var4) {
                  if (var10 < 0) {
                     break label135;
                  }

                  var18 = var2;
                  if (var4) {
                     break label136;
                  }

                  var17 = (s(var2.getSlot(var10), var5, var5.getCount()) ? 1 : 0);
               }

               if (var17 != 0) {
                  this.M(var1, var2, var10, 0);
                  return;
               }
            }

            var18 = var2;
         }

         Iterator var11 = var18.slots.iterator();

         while (true) {
            if (var11.hasNext()) {
               Slot var12 = (Slot)var11.next();
               if (var4) {
                  break;
               }

               if (var4) {
                  return;
               }

               if (s(var12, var5, var5.getCount())) {
                  this.M(var1, var2, var12.index, 0);
                  return;
               }

               if (!var4) {
                  continue;
               }
            }

            this.U(var1, var2, var3);
            break;
         }
      }
   }

   private void U(Minecraft var1, AbstractContainerMenu var2, j var3) {
      var3.D.clear();
      boolean var10000 = iq.Mk;
      var3.b = (false ? 1 : 0);
      this.wN = -1;
      boolean var4 = var10000;
      var10000 = var3.l;
      if (!var4) {
         if ((var3 == 0).l) {
            var3.l = (true ? 1 : 0);
            hh.Q(b(-12200, -21711), b(-12204, 30439));
         }

         var10000 = var2 instanceof DispenserMenu;
      }

      if (var10000) {
         Minecraft var8 = var1;
         if (!var4) {
            if (var1.gui.screen() != null) {
               Screen var6 = var1.gui.screen();
               Screen var9 = var6;
               if (!var4) {
                  if (!(var6 instanceof AbstractContainerScreen)) {
                     return;
                  }

                  var9 = var6;
               }

               AbstractContainerScreen var5 = (AbstractContainerScreen)var9;
               if (var5.getMenu() == var2) {
                  return;
               }
            }

            var8 = var1;
         }

         var8.gui.setScreen(new DispenserScreen((DispenserMenu)var2, var1.player.getInventory(), Component.literal("HigherLower recovery: " + var3.V)));
      }
   }

   private void W(String var1) {
      boolean var2 = iq.Mk;
      ix var10000 = this;
      if (!var2) {
         if (this.wH == null) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.wH.c) {
            return;
         }

         this.wH.c = true;
         var10000 = this;
      }

      var10000.wH.V = var1;
      hh.Q(b(-12214, 14832), "Exchange failed: " + var1 + "; parking cursor without replay");
   }

   @Override
   public void abortSwap() {
      this.W(b(-12221, 264));
   }

   private void Z(Minecraft var1, boolean var2) {
      j var4 = this.wH;
      boolean var3 = iq.Mk;
      AbstractContainerMenu var5 = var1.player.containerMenu;
      AbstractContainerMenu var10000 = var5;
      if (!var3) {
         if (!var5.getCarried().isEmpty()) {
            return;
         }

         var10000 = var5;
      }

      if (var10000 == var4.E) {
         var1.player.closeContainer();
      }

      label35: {
         if (var2) {
            label32: {
               hh.k(b(-12200, -21711), var4.v, var4.t, this.getTemplateIdForValue(var4.t));
               this.H(var4.t, var4.A);
               this.we = true;
               FirstPersonHandsAndItems var7 = var1.player.firstPersonHandsAndItems();
               FirstPersonHandsAndItems var8 = var7;
               if (!var3) {
                  if (!(var7 instanceof k3)) {
                     break label32;
                  }

                  var8 = var7;
               }

               k3 var6 = (k3)var8;
               il.w(var6, this, var1.player.getMainHandItem());
            }

            if (!var3) {
               break label35;
            }
         }

         this.w9 = this.wl = -1;
         this.wj = ItemStack.EMPTY;
         this.w_ = null;
         this.wN = -1;
         this.w2 = -1;
      }

      this.wH = null;
      this.wy.clear();
      hh.Q(
         b(-12200, -21711),
         var2
            ? "One-card exchange confirmed (open=" + (var4.q - var4.Y) / 1000000L + "ms, transfer=" + (System.nanoTime() - var4.q) / 1000000L + "ms)"
            : "Exchange stopped: " + var4.V
      );
   }

   private void y(Minecraft var1, j var2) {
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1.gameMode == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000.getConnection() == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000.player.isShiftKeyDown()) {
            return;
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000.options.keyUse.isDown()) {
            return;
         }

         var10000 = var1;
      }

      BlockHitResult var4 = C(var10000, var2.s);
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var2.L = true;
         this.t(var1, var4, var1x -> var2.X.R(var1x, var2.z));
      }
   }

   @Override
   public void onBlockInteractionAcknowledged(int var1) {
      j var3 = this.wH;
      boolean var2 = iq.Mk;
      j var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var10000 = var3;
      }

      m var5 = var10000.X;
      if (!var2) {
         if (!var10000.X.n()) {
            return;
         }

         var5 = var3.X;
      }

      boolean var4 = var5.s();
      if (!var2) {
         var3.X.c(var1);
         label24:
         if (!var4) {
            var10000 = var3;
            if (!var2) {
               if (!var3.X.s()) {
                  break label24;
               }

               var10000 = var3;
            }

            ((com.larpclient.hh)null).y("HigherLower Dispenser interaction processed sync=" + var10000.y + " " + var3.X.Q());
         }

         this.T();
      }
   }

   private void T() {
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      ix var6 = this;
      if (!var1) {
         if (this.w7) {
            return;
         }

         var6 = this;
      }

      if (!var1) {
         if (var6.wR) {
            return;
         }

         var6 = this;
      }

      if (var6.wH != null) {
         Minecraft var7 = var2;
         if (!var1) {
            if (var2.player == null) {
               return;
            }

            var7 = var2;
         }

         if (var7.level != null) {
            this.w7 = true;

            try {
               this.T(var2);
            } finally {
               this.w7 = false;
            }

            return;
         }
      }
   }

   @Override
   public boolean isSwapActive() {
      return this.wH != null;
   }

   @Override
   public boolean isSwapBusy() {
      return this.wH != null;
   }

   @Override
   public boolean isSwapSuppressing() {
      boolean var1 = iq.Mk;
      ix var10000 = this;
      if (!var1) {
         if (this.wH == null) {
            return false;
         }

         var10000 = this;
      }

      return var1 ? var10000.wH.L : var10000.wH.L;
   }

   @Override
   public boolean shouldSuppressOpen(MenuType<?> var1) {
      boolean var2 = iq.Mk;
      if (var1 == MenuType.GENERIC_3x3) {
         boolean var10000 = this.isSwapSuppressing();
         if (var2) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onSwapContainerOpened(MenuType<?> var1, int var2) {
      j var4 = this.wH;
      boolean var3 = iq.Mk;
      if (var4 != null && var1 == MenuType.GENERIC_3x3) {
         int var10000;
         var10000 = var4.X.n();
         label38:
         if (!var3) {
            if (var10000 != 0) {
               var10000 = var4.b;
               if (var3) {
                  break label38;
               }

               if ((var4 == 0).b) {
                  var10000 = var4.a;
                  if (var3) {
                     break label38;
                  }

                  if (var4.a <= 0) {
                     var10000 = 0;
                     break label38;
                  }
               }
            }

            var10000 = 1;
         }

         int var5 = var10000;
         if (!var3) {
            ((com.larpclient.hh)null).y("HigherLower Dispenser opened sync=" + var2 + " " + var4.X.Q());
            if (var5 != 0) {
               this.W(b(-12212, -15751));
               var4.b = (false ? 1 : 0);
            }

            var4.y = var2;
            var4.q = System.nanoTime();
            var4.g = false;
            var4.E = Minecraft.getInstance().player.containerMenu;
            var4.F.B(var4.E, -1, this.wL);
            var4.e = 0;
            var4.d.clear();
            var4.K = ItemStack.EMPTY;
         }

         if (var5 != 0) {
            Minecraft var6 = Minecraft.getInstance();
            this.U(var6, var6.player.containerMenu, var4);
         }
      }
   }

   @Override
   public int getSwapSyncId() {
      boolean var1 = iq.Mk;
      ix var10000 = this;
      if (!var1) {
         if (this.wH == null) {
            return -1;
         }

         var10000 = this;
      }

      return var10000.wH.y;
   }

   @Override
   public int getSwapValue() {
      boolean var1 = iq.Mk;
      ix var10000 = this;
      if (!var1) {
         if (this.wH == null) {
            return this.w9;
         }

         var10000 = this;
      }

      return var10000.wH.t;
   }

   @Override
   public int getSwapRealMapId() {
      boolean var1 = iq.Mk;
      ix var10000 = this;
      if (!var1) {
         if (this.wH == null) {
            return -1;
         }

         var10000 = this;
      }

      return z(var10000.wH.T);
   }

   @Override
   public boolean isSwapJuggling() {
      return this.wH != null;
   }

   @Override
   public boolean isSwapFreezing() {
      return this.wH != null;
   }

   @Override
   public boolean isSwapFreezingPassThrough() {
      return false;
   }

   @Override
   public boolean isDealBobAllowed(ItemStack var1) {
      return this.wH == null;
   }

   @Override
   public boolean isHotbarBobAllowed(ItemStack var1) {
      return this.wH == null;
   }

   @Override
   public ItemStack getVisualOverride(ItemStack var1) {
      return null;
   }

   @Override
   public ItemStack getInventorySlotProjection(int var1) {
      boolean var10000 = iq.Mk;
      ItemStack var3 = r_.v(var1);
      boolean var2 = var10000;
      ItemStack var4 = var3;
      if (!var2) {
         if (var3 == null) {
            Object var5 = this;
            if (!var2) {
               if (this.wH == null) {
                  return null;
               }

               var5 = this.wH.D.get(var1);
            }

            return (ItemStack)var5;
         }

         var4 = var3;
      }

      return var4;
   }

   @Override
   public ItemStack projectSlot(int var1, ItemStack var2) {
      boolean var10000 = iq.Mk;
      ItemStack var4 = this.getInventorySlotProjection(var1);
      boolean var3 = var10000;
      ItemStack var5 = var4;
      if (!var3) {
         var5 = var4 == null ? var2 : var4;
      }

      return var5;
   }

   private void j(Minecraft var1) {
      boolean var2 = iq.Mk;
      int var3 = var1.player.getInventory().getSelectedSlot();
      if (!var2) {
         if (var3 != this.wN) {
            this.wZ++;
         }

         this.wN = var3;
         this.we = false;
         this.wg = this.projectSlot(var3, var1.player.getMainHandItem()).copy();
      }
   }

   @Override
   public boolean isDealtHandLocked() {
      ix var5 = null;
      boolean var1;
      int var6;
      label48: {
         label47: {
            label46: {
               label51: {
                  int var10000 = (iq.Mk ? 1 : 0);
                  Minecraft var2 = Minecraft.getInstance();
                  var1 = (var10000 != 0);
                  Minecraft var3 = var2;
                  if (!var1) {
                     if (var2.player == null) {
                        break label51;
                     }

                     var3 = var2;
                  }

                  var10000 = var3.player.getInventory().getSelectedSlot();
                  if (!var1) {
                     if (var10000 != this.wN) {
                        break label51;
                     }

                     var5 = this;
                     if (var1) {
                        break label47;
                     }

                     var10000 = (this.we ? 1 : 0);
                  }

                  if (var10000 == 0) {
                     break label46;
                  }

                  var6 = (d(var2.player.getMainHandItem(), this.wg) ? 1 : 0);
                  if (var1) {
                     break label48;
                  }

                  if (var6 != 0) {
                     break label46;
                  }
               }

               this.wN = -1;
            }

            var5 = this;
         }

         var6 = var5.wN;
      }

      if (!var1) {
         var6 = var6 >= 0 ? 1 : 0;
      }

      return (var6 != 0);
   }

   @Override
   public ItemStack getDealtHandVisual(ItemStack var1) {
      boolean var2 = iq.Mk;
      ix var10000 = this;
      if (!var2) {
         if (!this.isDealtHandLocked()) {
            return var1;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.we) {
            return var1;
         }

         var10000 = this;
      }

      return var10000.projectSlot(this.wN, var1);
   }

   @Override
   public long getDealtHandSequence() {
      return this.wZ;
   }

   @Override
   public boolean isDealtHandSettled() {
      return this.we;
   }

   @Override
   public void signalFramePlacement(ItemFrame var1) {
      boolean var10000 = iq.Mk;
      this.wN = -1;
      boolean var2 = var10000;
      FirstPersonHandsAndItems var4 = Minecraft.getInstance().player.firstPersonHandsAndItems();
      FirstPersonHandsAndItems var5 = var4;
      if (!var2) {
         if (!(var4 instanceof k3)) {
            return;
         }

         var5 = var4;
      }

      k3 var3 = (k3)var5;
      il.w(var3, this, Minecraft.getInstance().player.getMainHandItem());
   }

   private int A() {
      ix var10 = null;
      ix var5 = null;
      boolean var1 = iq.Mk;
      int var10000 = this.w9;
      if (!var1) {
         if (this.w9 >= 1 && this.wf != ix.w.q) {
            ArrayList var2 = new ArrayList();
            int var3 = 1;

            while (true) {
               if (var3 <= 9) {
                  var5 = this;
                  if (var1) {
                     break;
                  }

                  if (this.wf == ix.w.Q) {
                     var10000 = var3;
                     if (!var1) {
                        var10000 = var3 > this.w9 ? 1 : 0;
                     }
                  } else {
                     var10000 = var3;
                     if (!var1) {
                        var10000 = var3 < this.w9 ? 1 : 0;
                     }
                  }

                  int var4 = var10000;
                  if (!var1) {
                     label107:
                     if (var4 != 0) {
                        ix var7 = this;
                        if (!var1) {
                           if (this.getTemplateForValue(var3) == null) {
                              break label107;
                           }

                           var7 = this;
                        }

                        if (!var1 && var7.b(var3) >= 0) {
                           var2.add(var3);
                        }
                     }

                     var3++;
                  }

                  if (!var1) {
                     continue;
                  }
               }

               if (var1) {
                  return (Integer)var2;
               }

               if (!var2.isEmpty()) {
                  return (Integer)var2.get(ThreadLocalRandom.current().nextInt(var2.size()));
               }

               var5 = this;
               break;
            }

            label85: {
               label133: {
                  label134: {
                     ix.w var9 = var5.wf;
                     if (!var1) {
                        if (var5.wf == ix.w.E) {
                           var10 = this;
                           if (var1) {
                              break label85;
                           }

                           if (this.w9 == 1) {
                              break label133;
                           }
                        }

                        var10 = this;
                        if (var1) {
                           break label134;
                        }

                        var9 = this.wf;
                     }

                     if (var9 != ix.w.Q) {
                        return -1;
                     }

                     var10 = this;
                  }

                  if (var1) {
                     break label85;
                  }

                  if (var10.w9 != 9) {
                     return -1;
                  }
               }

               var10 = this;
            }

            if (var1) {
               return var10.w9;
            }

            if (var10.b(this.w9) >= 0) {
               return this.w9;
            }

            return -1;
         }

         var10000 = -1;
      }

      return var10000;
   }

   private int h(ItemStack var1) {
      int var10000 = (iq.Mk ? 1 : 0);
      int var3 = z(var1);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 < 0) {
            return -1;
         }

         var10000 = 1;
      }

      int var4 = var10000;

      while (true) {
         if (var4 <= 9) {
            var10000 = this.getTemplateIdForValue(var4);
            if (var2) {
               break;
            }

            if (var2) {
               return var10000;
            }

            if (var10000 == var3) {
               return var4;
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private static int z(ItemStack var0) {
      boolean var1;
      MapId var3;
      label25: {
         var1 = iq.Mk;
         var3 = var0;
         if (!var1) {
            if (!var0.is(Items.FILLED_MAP)) {
               var3 = null;
               break label25;
            }

            var3 = (MapId)var0.get(DataComponents.MAP_ID);
         }

         var3 = var3;
      }

      MapId var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return -1;
         }

         var3 = var2;
      }

      return var3.id();
   }

   private static boolean d(ItemStack var0, ItemStack var1) {
      return r8.L(var0, var1);
   }

   private static boolean Z(ItemStack var0, ItemStack var1) {
      boolean var2 = iq.Mk;
      ItemStack var10000 = var0;
      if (!var2) {
         if (!var0.is(Items.FILLED_MAP)) {
            boolean var3 = var1.is(Items.FILLED_MAP);
            if (var2) {
               return var3;
            }

            if (!var3) {
               return true;
            }
         }

         var10000 = var0;
      }

      boolean var4 = r8.d(var10000, var1);
      return var2 ? var4 : var4;
   }

   private static String k(ItemStack var0) {
      return "map=" + z(var0) + "/count=" + var0.getCount() + "/filled=" + var0.is(Items.FILLED_MAP);
   }

   private static String b(j var0) {
      boolean var1 = iq.Mk;
      int var10000 = var0.a;
      int var10001 = var0.W;
      int var10002 = var0.S;
      int var10003 = var0.y;
      int var10004 = var0.m;
      int var10005 = var0.h;
      String var10006 = var0.F.l();
      String var10007 = var0.C;
      String var10008 = var0.n;
      String var10009 = var0.j;
      String var10010 = k(var0.i);
      String var10011 = k((ItemStack)var0.d.get(var0.W));
      String var10012 = k(var0.x);
      String var10013 = k(var0.K);
      j var10014 = var0;
      if (!var1) {
         if (var0.u < 0) {
            return "step="
               + var10000
               + " slot="
               + var10001
               + " button="
               + var10002
               + " sync="
               + var10003
               + " revision="
               + var10004
               + " probe="
               + var10005
               + " ack["
               + var10006
               + "] slotSource="
               + var10007
               + " cursorSource="
               + var10008
               + " lastPacket=["
               + var10009
               + "] expectedSlot="
               + var10010
               + " receivedSlot="
               + var10011
               + " expectedCursor="
               + var10012
               + " receivedCursor="
               + var10013
               + ""
               + " slotIdentity="
               + r8.d((ItemStack)var0.d.get(var0.W), var0.i)
               + " cursorIdentity="
               + r8.d(var0.K, var0.x)
               + " slotComponentsExact="
               + ((net.minecraft.world.item.ItemStack)null).isSameItemSameComponents((ItemStack)var0.d.get(var0.W), var0.i)
               + " cursorComponentsExact="
               + ItemStack.isSameItemSameComponents(var0.K, var0.x);
         }

         var10014 = var0;
      }

      return "step="
         + var10000
         + " slot="
         + var10001
         + " button="
         + var10002
         + " sync="
         + var10003
         + " revision="
         + var10004
         + " probe="
         + var10005
         + " ack["
         + var10006
         + "] slotSource="
         + var10007
         + " cursorSource="
         + var10008
         + " lastPacket=["
         + var10009
         + "] expectedSlot="
         + var10010
         + " receivedSlot="
         + var10011
         + " expectedCursor="
         + var10012
         + " receivedCursor="
         + var10013
         + " batchSource="
         + var10014.u
         + " expectedSource="
         + k(var0.O)
         + " receivedSource="
         + k((ItemStack)var0.d.get(var0.u))
         + " slotIdentity="
         + r8.d((ItemStack)var0.d.get(var0.W), var0.i)
         + " cursorIdentity="
         + r8.d(var0.K, var0.x)
         + " slotComponentsExact="
         + ((net.minecraft.world.item.ItemStack)null).isSameItemSameComponents((ItemStack)var0.d.get(var0.W), var0.i)
         + " cursorComponentsExact="
         + ItemStack.isSameItemSameComponents(var0.K, var0.x);
   }

   private static ItemStack[] o(Minecraft var0) {
      ItemStack[] var4 = null;
      boolean var10000 = iq.Mk;
      ItemStack[] var2 = new ItemStack[36];
      int var3 = 0;
      boolean var1 = var10000;

      while (true) {
         if (var3 < var2.length) {
            var4 = var2;
            if (var1) {
               break;
            }

            var2[var3] = var0.player.getInventory().getItem(var3).copy();
            var3++;
            if (!var1) {
               continue;
            }
         }

         var4 = var2;
         break;
      }

      return var4;
   }

   private static Map<Integer, Integer> L(ItemStack[] var0) {
      HashMap var2 = new HashMap();
      ItemStack[] var3 = var0;
      int var4 = var3.length;
      boolean var1 = iq.Mk;
      int var5 = 0;

      while (var5 < var4) {
         ItemStack var6 = var3[var5];
         if (!var1) {
            if (z(var6) >= 0) {
               var2.merge(z(var6), var6.getCount(), Integer::sum);
            }

            var5++;
         }

         if (var1) {
            break;
         }
      }

      return var2;
   }

   private static Map<Integer, Integer> y(Minecraft var0) {
      Map var2 = L(o(var0));
      boolean var10000 = iq.Mk;
      ItemStack var3 = var0.player.containerMenu.getCarried();
      boolean var1 = var10000;
      if (!var1 && z(var3) >= 0) {
         var2.merge(z(var3), var3.getCount(), Integer::sum);
      }

      Minecraft var8 = var0;
      if (!var1) {
         if (var0.level == null) {
            return var2;
         }

         var8 = var0;
      }

      for (Entity var5 : var8.level.entitiesForRendering()) {
         label55: {
            Entity var9 = var5;
            if (!var1) {
               if (!(var5 instanceof ItemFrame)) {
                  break label55;
               }

               var9 = var5;
            }

            ItemFrame var6 = (ItemFrame)var9;
            ItemStack var7 = var6.getItem();
            if (!var1 && z(var7) >= 0) {
               var2.merge(z(var7), var7.getCount(), Integer::sum);
            }
         }

         if (var1) {
            break;
         }
      }

      return var2;
   }

   private static int F(AbstractContainerMenu var0, Minecraft var1, int var2) {
      boolean var10000 = iq.Mk;
      Iterator var4 = var0.slots.iterator();
      boolean var3 = var10000;

      while (var4.hasNext()) {
         label37: {
            Slot var5 = (Slot)var4.next();
            Slot var6 = var5;
            if (!var3) {
               if (var5.container != var1.player.getInventory()) {
                  break label37;
               }

               var6 = var5;
            }

            if (var3) {
               return var6.index;
            }

            if (var6.getContainerSlot() == var2) {
               return var5.index;
            }
         }

         if (var3) {
            break;
         }
      }

      return -1;
   }

   private static boolean s(Slot var0, ItemStack var1, int var2) {
      ItemStack var6 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      ItemStack var4 = var0.getItem();
      boolean var3 = (var10000 != 0);
      var10000 = (var1.isEmpty() ? 1 : 0);
      if (!var3) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (var0.mayPlace(var1) ? 1 : 0);
      }

      label48: {
         if (!var3) {
            if ((var10000 == 0)) {
               return false;
            }

            var6 = var4;
            if (var3) {
               break label48;
            }

            var10000 = (var4.isEmpty() ? 1 : 0);
         }

         if ((var10000 == 0)) {
            var6 = var4;
            if (var3) {
               break label48;
            }

            if (!d(var4, var1)) {
               return false;
            }
         }

         var6 = var4;
      }

      var10000 = var6.getCount();
      return (boolean)(var3 ? (var10000 != 0) : var10000 + var2 <= Math.min(var0.getMaxStackSize(var1), var1.getMaxStackSize()));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   public enum w {
      q,
      Q,
      E;

      private final String l;

      w(String var3) {
         this.l = var3;
      }

      public String Z() {
         return this.l;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      w() { this(""); }
}

   public static class j { public j(Object... args) {} 
    public static int z = 0;

    public static int y = 0;

    public static boolean c = false;

    public static boolean X = false;

    public static int l = 0;

    public static int u = 0;

    public static int d = 0;

    public static int O = 0;

    public static java.lang.Object F = null;

    public static java.lang.Object W = null;

    public static java.lang.Object i = null;

    public static java.lang.Object K = null;

    public static int x = 0;

    public static int r = 0;

    public static int A = 0;

    public static int a = 0;

    public static net.minecraft.world.item.ItemStack Z = null;

    public static net.minecraft.world.item.ItemStack T = null;

    public static int R = 0;

    public static int o = 0;

    public static boolean k = false;

    public static net.minecraft.world.item.ItemStack I = null;

    public static int P = 0;

    public static net.minecraft.world.item.ItemStack D = null;

    public static int E = 0;

    public static int b = 0;

    public static boolean s = false;

    public static int t = 0;

    public static int S = 0;

    public static int m = 0;

    public static int h = 0;

    public static java.lang.String C = null;

    public static java.lang.String n = null;

    public static java.lang.String j = null;
}
}
