package com.larpclient.loader.features.q3;

import com.larpclient.kt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapId;

@Environment(EnvType.CLIENT)
public class i0 extends in {
   public static final int mY = 0;
   public static final int mR = 1;
   private static  i0 mx;
   private static  int[] mE;
   private static  int[] mc;
   private int mK = 0;
   private int mo = -1;
   private int mi;
   private static  String[] cb;
   private static  String[] db;

   private i0() {
   }

   public static i0 v() {
      return mx;
   }

   public void C() {
      this.W(0);
   }

   public void U() {
      this.W(1);
   }

   public void R() {
      this.W(this.mK);
   }

   public void W(int var1) {
      boolean var10000 = iq.Mk;
      int var3 = h(var1);
      boolean var2 = var10000;
      int var4 = this.R(var3);
      if (!var2) {
         if (!c(var4)) {
            this.clearQueue();
            return;
         }

         this.mo = var3;
         super.queueForceSequence(var4);
      }
   }

   public int E() {
      return this.mK;
   }

   public void k(int var1) {
      this.mK = h(var1);
   }

   public void W() {
      boolean var1 = iq.Mk;
      int var10001 = this.mK;
      if (!var1) {
         var10001 = this.mK == 1 ? 0 : 1;
      }

      this.mK = var10001;
   }

   public String I() {
      return this.mK == 1 ? "Even" : "Odd";
   }

   @Override
   public void queueForce(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 == 1) {
            this.C();
            if (!var2) {
               return;
            }
         }

         var10000 = var1;
      }

      if (var10000 == 2) {
         this.U();
      }
   }

   @Override
   public void queueForceSequence(int... var1) {
      label59: {
         boolean var2 = iq.Mk;
         int[] var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label59;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.length == 0) {
               break label59;
            }

            var10000 = var1;
         }

         int[] var3 = var10000;
         int var4 = var3.length;
         int var5 = 0;

         while (true) {
            if (var5 < var4) {
               int var6 = var3[var5];
               if (var2) {
                  break;
               }

               if (var2) {
                  return;
               }

               if (var6 == 1 || var6 == 2) {
                  this.queueForce(var6);
                  return;
               }

               var5++;
               if (!var2) {
                  continue;
               }
            }

            this.clearQueue();
            break;
         }

         return;
      }

      this.clearQueue();
   }

   @Override
   public void clearQueue() {
      this.mo = -1;
      this.mi = 0;
      super.clearQueue();
   }

   @Override
   public void tick(Minecraft var1) {
      boolean var2 = iq.Mk;
      i0 var10000 = this;
      if (!var2) {
         if (this.mi > 0) {
            this.mi--;
         }

         var10000 = this;
      }

      label24:
      if (!var2) {
         if (var10000.getPendingValue() == -1) {
            var10000 = this;
            if (var2) {
               break label24;
            }

            int var3 = this.R(this.mK);
            if (c(var3)) {
               this.mo = this.mK;
               super.queueForceSequence(var3);
            }
         }

         var10000 = this;
      }

      var10000.tick(var1);
   }

   @Override
   public String pendingLabel() {
      boolean var1 = iq.Mk;
      i0 var10000 = this;
      if (!var1) {
         if (super.getPendingValue() == -1) {
            return "none";
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.mo == -1) {
            return "none";
         }

         var10000 = this;
      }

      return e(var10000.mo);
   }

   @Override
   public int getPendingValue() {
      boolean var1 = iq.Mk;
      int var10000 = super.getPendingValue();
      if (!var1) {
         label19:
         if (var10000 != -1) {
            var10000 = this.mo;
            if (!var1) {
               if (this.mo == -1) {
                  break label19;
               }

               var10000 = this.mo;
            }

            return var10000 + 1;
         }

         var10000 = -1;
      }

      return var10000;
   }

   @Override
   public void setTemplateForValue(int var1, MapId var2) {
      if (c(var1)) {
         super.setTemplateForValue(var1, var2);
      }
   }

   @Override
   public MapId getTemplateForValue(int var1) {
      return c(var1) ? super.getTemplateForValue(var1) : null;
   }

   @Override
   public int getTemplateIdForValue(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         var10000 = c(var1) ? super.getTemplateIdForValue(var1) : -1;
      }

      return var10000;
   }

   @Override
   public void setTemplateIdForValue(int var1, int var2) {
      if (c(var1)) {
         super.setTemplateIdForValue(var1, var2);
      }
   }

   @Override
   public int countTemplates() {
      int var2 = 0;
      int[] var3 = mE;
      boolean var1 = iq.Mk;
      int var4 = var3.length;
      int var5 = 0;

      int var10000;
      while (true) {
         if (var5 < var4) {
            var10000 = var3[var5];
            if (var1) {
               break;
            }

            int var6 = var10000;
            if (!var1) {
               if (this.getTemplateForValue(var6) != null) {
                  var2++;
               }

               var5++;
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

   public void F() {
      if (ip.q().i) {
         this.mi = 40;
      }
   }

   public boolean R$Z() {
      boolean var1 = iq.Mk;
      int var10000 = this.mi;
      if (!var1) {
         if (this.mi <= 0) {
            byte var2 = (byte)(this.isSwapBusy() ? 1 : 0);
            if (var1) {
               return (var2 != 0);
            }

            if (var2 == 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public boolean M(BlockPos var1) {
      boolean var2 = iq.Mk;
      boolean var10000 = this.R$Z();
      if (!var2) {
         if (var10000) {
            var10000 = Objects.equals(var1, this.getAssignedDispenserPosition(Minecraft.getInstance()));
            if (var2) {
               return var10000;
            }

            if (var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   @Override
   public void onDealtCardSlotUpdate(int var1, int var2, int var3) {
      boolean var4 = iq.Mk;
      i0 var10000 = this;
      int var10001 = var1;
      if (!var4) {
         super.onDealtCardSlotUpdate(var1, var2, var3);
         if (this.I(new MapId(var3)) < 1) {
            return;
         }

         var10000 = this;
         var10001 = 0;
      }

      var10000.mi = var10001;
   }

   @Override
   protected boolean supportsPhysicalSwap() {
      return true;
   }

   @Override
   protected boolean swapWorthwhile(int var1, int var2) {
      boolean var3;
      int var4;
      label43: {
         var3 = iq.Mk;
         var4 = var1;
         if (!var3) {
            if (!c(var1)) {
               return false;
            }

            var4 = var2;
            if (var3) {
               break label43;
            }

            var4 = (c(var2) ? 1 : 0);
         }

         if (var4 == 0) {
            return false;
         }

         if (var3) {
            return Y(var1, this.mK);
         }

         var4 = (Y(var1, this.mK) ? 1 : 0);
      }

      if (var4 != 0) {
         return false;
      } else {
         return (boolean)(var3 ? (var2 != 0) : Y(var2, this.mK));
      }
   }

   @Override
   protected BlockPos getAssignedDispenserPosition(Minecraft var1) {
      return i3.G().W(kt.D);
   }

   @Override
   protected int maxQueuedForces() {
      return 1;
   }

   @Override
   public int containerIndexForValue(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (!c(var1)) {
            return -1;
         }

         var10000 = var1 - 1;
      }

      return var10000;
   }

   @Override
   protected boolean allowsReturnSlot(int var1, int var2) {
      boolean var3 = iq.Mk;
      int var10000 = var2;
      if (!var3) {
         if (!c(var2)) {
            return false;
         }

         var10000 = var1;
      }

      return (boolean)(var3 ? (var10000 != 0) : var10000 == this.containerIndexForValue(var2));
   }

   private int R(int var1) {

      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      ArrayList var4 = new ArrayList();
      boolean var2 = (var10000 != 0);
      ArrayList var5 = new ArrayList();
      int[] var6 = mE;
      int var7 = var6.length;
      int var8 = 0;

      while (true) {
         if (var8 < var7) {
            int var9 = var6[var8];
            if (!var2) {
               var10000 = var9;
               if (var2) {
                  break;
               }

               if (Y(var9, var1) && (this.getTemplateForValue(var9) != null || var2)) {
                  var4.add(var9);
               }

               var8++;
            }

            if (!var2) {
               continue;
            }
         }

         label173: {
            Minecraft var20 = var3;
            if (!var2) {
               if (var3 == null) {
                  break label173;
               }

               var20 = var3;
            }

            if (!var2) {
               if (var20.player == null) {
                  break label173;
               }

               var20 = var3;
            }

            AbstractContainerMenu var15 = var20.player.containerMenu;
            var10000 = (var15 instanceof DispenserMenu ? 1 : 0);
            if (var2) {
               break;
            }

            if (var10000 != 0) {
               DispenserMenu var14 = (DispenserMenu)var15;
               Iterator var16 = var4.iterator();

               label133:
               while (true) {
                  Iterator var21 = var16;

                  label130:
                  while (var21.hasNext()) {
                     var10000 = (Integer)var16.next();
                     if (var2) {
                        break label133;
                     }

                     var8 = var10000;
                     MapId var18 = this.getTemplateForValue(var8);
                     if (var18 == null && !var2) {
                        continue label133;
                     }

                     Iterator var10 = var14.slots.iterator();

                     while (var10.hasNext()) {
                        var21 = var10;
                        if (var2) {
                           continue label130;
                        }

                        Slot var11 = (Slot)var10.next();
                        Slot var23 = var11;
                        if (!var2) {
                           if (var11 == null) {
                              continue;
                           }

                           var23 = var11;
                        }

                        if (!var2) {
                           if (var23.container instanceof Inventory && !var2) {
                              continue;
                           }

                           var23 = var11;
                        }

                        ItemStack var12 = var23.getItem();
                        Object var24 = var12;
                        if (!var2) {
                           if (var12 == null) {
                              continue;
                           }

                           var24 = var12;
                        }

                        if (!var2) {
                           if (var24.isEmpty()) {
                              continue;
                           }

                           var24 = var12;
                        }

                        if (!var2) {
                           if (!var24.is(Items.FILLED_MAP) && !var2) {
                              continue;
                           }

                           var24 = var12.getComponents().get(DataComponents.MAP_ID);
                        }

                        label178: {
                           MapId var13 = (MapId)var24;
                           MapId var25 = var13;
                           if (!var2) {
                              if (var13 == null) {
                                 break label178;
                              }

                              var25 = var13;
                           }

                           int var26 = var25.id();
                           if (!var2) {
                              if (var26 != var18.id()) {
                                 break label178;
                              }

                              var5.add(var8);
                           }

                           if (!var2) {
                              break;
                           }
                        }

                        if (var2) {
                           break;
                        }
                     }

                     if (!var2) {
                        continue label133;
                     }
                     break;
                  }

                  var10000 = (var5.isEmpty() ? 1 : 0);
                  break;
               }

               if (!var2) {
                  if (var10000 == 0) {
                     return (Integer)var5.get(ThreadLocalRandom.current().nextInt(var5.size()));
                  }

                  var10000 = -1;
               }

               return var10000;
            }
         }

         var10000 = (var4.isEmpty() ? 1 : 0);
         break;
      }

      if (!var2) {
         if (var10000 == 0) {
            return (Integer)var4.get(ThreadLocalRandom.current().nextInt(var4.size()));
         }

         var10000 = -1;
      }

      return var10000;
   }

   private static int h(int var0) {
      boolean var1 = iq.Mk;
      int var10000 = var0;
      if (!var1) {
         var10000 = var0 == 1 ? 1 : 0;
      }

      return var10000;
   }

   public int[] q() {
      return (int[])mc.clone();
   }

   public int[] G() {
      return (int[])mE.clone();
   }

   private static boolean c(int var0) {
      boolean var1 = iq.Mk;
      int var10000 = var0;
      if (!var1) {
         if (var0 < 1) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 > 9) {
            return false;
         }

         var10000 = var0;
      }

      return (boolean)(var1 ? (var10000 != 0) : var10000 != 5);
   }

   private static boolean Y(int var0, int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var0;
      if (!var2) {
         var10000 = (var0 & 1) == 0 ? 1 : 0;
      }

      int var10001 = var1;
      if (!var2) {
         var10001 = h(var1) == 1 ? 1 : 0;
      }

      return var10000 == var10001;
   }

   private int Y(MapId var1) {
      boolean var2 = iq.Mk;
      if (var1 == null) {
         return -1;
      }

      int[] var3 = mE;
      int var4 = var3.length;
      int var5 = 0;

      int var10000;
      while (true) {
         if (var5 < var4) {
            var10000 = var3[var5];
            if (var2) {
               break;
            }

            int var6 = var10000;
            MapId var7 = this.getTemplateForValue(var6);
            if (!var2) {
               if (var7 != null) {
                  var10000 = var7.id();
                  if (var2) {
                     return var10000;
                  }

                  if (var10000 == var1.id()) {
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

   private static String e(int var0) {
      return h(var0) == 1 ? "Even" : "Odd";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
