package com.larpclient.loader.features.q3;

import com.larpclient.kt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.saveddata.maps.MapId;

@Environment(EnvType.CLIENT)
public class ir extends in {
   private static  ir A2;
   private static  String cb;

   private ir() {
   }

   public static ir Q() {
      return A2;
   }

   @Override
   public void queueForce(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 1) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 <= 9) {
         super.queueForce(var1);
      }
   }

   @Override
   public void queueForceSequence(int... var1) {
      int var10 = 0;
      label62: {
         boolean var2 = iq.Mk;
         int[] var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label62;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.length == 0) {
               break label62;
            }

            var10000 = new int[var1.length];
         }

         int[] var3 = var10000;
         int var4 = 0;
         int[] var5 = var1;
         int var6 = var5.length;
         int var7 = 0;

         label49: {
            while (true) {
               if (var7 < var6) {
                  int var8 = var5[var7];
                  if (!var2) {
                     if (var2) {
                        break;
                     }

                     if (var8 >= 1 && var8 <= 9) {
                        var3[var4++] = var8;
                     }

                     var7++;
                  }

                  if (!var2) {
                     continue;
                  }
               }

               var10 = var4;
               if (var2) {
                  break label49;
               }

               if (var4 == 0) {
                  this.clearQueue();
                  return;
               }
               break;
            }

            var10 = var4;
         }

         if (!var2) {
            if (var10 == var3.length) {
               super.queueForceSequence(var3);
               return;
            }

            var10 = var4;
         }

         var5 = new int[var10];
         System.arraycopy(var3, 0, var5, 0, var4);
         super.queueForceSequence(var5);
         return;
      }

      this.clearQueue();
   }

   @Override
   public int getPendingValue() {
      int var10000 = (iq.Mk ? 1 : 0);
      int var2 = super.getPendingValue();
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 < 1) {
            return -1;
         }

         var10000 = var2;
      }

      if (var1) {
         return var10000;
      } else {
         return var10000 <= 9 ? var2 : -1;
      }
   }

   @Override
   public String pendingLabel() {
      int var10000 = (iq.Mk ? 1 : 0);
      int var2 = this.getPendingValue();
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 == -1) {
            return cb;
         }

         var10000 = var2;
      }

      return String.valueOf(var10000);
   }

   @Override
   public void setTemplateForValue(int var1, MapId var2) {
      boolean var3 = iq.Mk;
      int var10000 = var1;
      if (!var3) {
         if (var1 < 1) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 <= 9) {
         super.setTemplateForValue(var1, var2);
      }
   }

   @Override
   public MapId getTemplateForValue(int var1) {
      boolean var2 = iq.Mk;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 1) {
            return null;
         }

         var10000 = var1;
      }

      return var10000 <= 9 ? super.getTemplateForValue(var1) : null;
   }

   @Override
   public int getTemplateIdForValue(int var1) {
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
         return var10000 <= 9 ? super.getTemplateIdForValue(var1) : -1;
      }
   }

   @Override
   public void setTemplateIdForValue(int var1, int var2) {
      boolean var3 = iq.Mk;
      int var10000 = var1;
      if (!var3) {
         if (var1 < 1) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 <= 9) {
         super.setTemplateIdForValue(var1, var2);
      }
   }

   @Override
   protected boolean supportsPhysicalSwap() {
      return true;
   }

   @Override
   protected boolean swapWorthwhile(int var1, int var2) {
      return true;
   }

   @Override
   protected BlockPos getAssignedDispenserPosition(Minecraft var1) {
      return i3.G().W(kt.N);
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

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
