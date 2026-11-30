package com.larpclient.loader.features.q0;

import com.larpclient.loader.nl;
import com.larpclient.loader.nl.l;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class k implements nl {
   private final e$l I = new e();
   private Object k;
   private Object W;
   private int L = -1;
   private ItemStack B;
   private l F;

   public void enable(l var1) {
      this.F = var1;
      Minecraft var2 = Minecraft.getInstance();
      this.I.E(-1, false);
      this.L = -1;
      this.B = null;
      this.k = var2.level;
      this.W = var2.player;
   }

   public void tick(l var1) {
      label25: {
         Minecraft var3;
         k var4;
         label24: {
            boolean var10000 = a.bP;
            this.F = var1;
            boolean var2 = var10000;
            var3 = Minecraft.getInstance();
            if (!var2) {
               if (this.k == var3.level) {
                  var4 = this;
                  if (var2) {
                     break label24;
                  }

                  if (this.W == var3.player) {
                     break label25;
                  }
               }

               this.I.E(-1, false);
               this.L = -1;
               this.B = null;
               this.k = var3.level;
            }

            var4 = this;
         }

         var4.W = var3.player;
      }

      if (!var1.mining()) {
         this.release(var1);
      }
   }

   public void release(l var1) {
      label50: {
         label52: {
            boolean var10000 = a.bP;
            Minecraft var3 = Minecraft.getInstance();
            boolean var2 = var10000;
            Minecraft var5 = var3;
            if (!var2) {
               if (var3.level != this.k) {
                  break label52;
               }

               var5 = var3;
            }

            if (!var2) {
               if (var5.player != this.W) {
                  break label52;
               }

               var5 = var3;
            }

            if (!var2) {
               if (var5.player == null) {
                  break label52;
               }

               var5 = var3;
            }

            Inventory var4;
            int var6;
            e$l var10001;
            int var10002;
            label33: {
               label32: {
                  var4 = var5.player.getInventory();
                  var10001 = this.I;
                  var10002 = var4.getSelectedSlot();
                  var6 = (var1.restore() ? 1 : 0);
                  if (!var2) {
                     if (var6 == 0) {
                        break label32;
                     }

                     var6 = this.L;
                  }

                  if (var6 >= 0 && var4.getItem(this.L) == this.B) {
                     var6 = 1;
                     break label33;
                  }
               }

               var6 = 0;
            }

            var4.setSelectedSlot(var10001.E(var10002, (var6 != 0)));
            if (!var2) {
               break label50;
            }
         }

         this.I.E(-1, false);
      }

      this.L = -1;
      this.B = null;
   }

   public boolean beforeMine(l var1, BlockPos var2) {
      int var10000 = (a.bP ? 1 : 0);
      this.F = var1;
      boolean var3 = (var10000 != 0);
      Minecraft var4 = Minecraft.getInstance();
      var10000 = ((boolean)this.k ? 1 : 0);
      if (!var3) {
         if (this.k != var4.level) {
            return false;
         }

         var10000 = ((boolean)this.W ? 1 : 0);
      }

      if (var10000 == var4.player) {
         HitResult var6 = var4.hitResult;
         var10000 = (var6 instanceof BlockHitResult ? 1 : 0);
         if (!var3) {
            if (var10000 != 0) {
               BlockHitResult var5 = (BlockHitResult)var6;
               var10000 = (var5.getBlockPos().equals(var2) ? 1 : 0);
               if (var3) {
                  return var10000;
               }

               label104:
               if (var10000 != 0) {
                  Minecraft var14 = var4;
                  if (!var3) {
                     if (!var4.level.hasChunkAt(var2)) {
                        break label104;
                     }

                     var14 = var4;
                  }

                  var10000 = (var14.player.blockActionRestricted(var4.level, var2, var4.gameMode.getPlayerMode()) ? 1 : 0);
                  if (!var3) {
                     label89:
                     if ((var10000 == 0)) {
                        Minecraft var16 = var4;
                        if (!var3) {
                           if (!var4.level.getWorldBorder().isWithinBounds(var2)) {
                              break label89;
                           }

                           var16 = var4;
                        }

                        BlockState var11 = var16.level.getBlockState(var2);
                        var10000 = (var11.isAir() ? 1 : 0);
                        if (!var3) {
                           if ((var10000 == 0)) {
                              float var20;
                              var10000 = (var20 = var11.getDestroySpeed(var4.level, var2) - 0.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
                              if (var3) {
                                 return (var10000 != 0);
                              }

                              if (var10000 > 0) {
                                 Inventory var7 = var4.player.getInventory();
                                 ArrayList var8 = new ArrayList(9);
                                 int var9 = 0;

                                 while (true) {
                                    if (var9 < 9) {
                                       var8.add(e.v(var7.getItem(var9), var11, var1.protect()));
                                       if (var3) {
                                          break;
                                       }

                                       var9++;
                                       if (!var3) {
                                          continue;
                                       }
                                    }

                                    var9 = var7.getSelectedSlot();
                                    break;
                                 }

                                 k var18 = this;
                                 if (!var3) {
                                    if (this.L == var9 && var7.getItem(var9) != this.B) {
                                       this.I.A();
                                    }

                                    var18 = this;
                                 }

                                 int var10 = var18.I.z(var9, e.F(var8, var9));
                                 var10000 = var10;
                                 if (!var3) {
                                    if (var10 != var9) {
                                       var7.setSelectedSlot(var10);
                                       this.L = var10;
                                       this.B = var7.getItem(var10);
                                    }

                                    var10000 = var10;
                                 }

                                 if (!var3) {
                                    var10000 = var10000 != var9 ? 1 : 0;
                                 }

                                 return (var10000 != 0);
                              }
                           }

                           var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
                        }

                        return var10000;
                     }

                     var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
                  }

                  return var10000;
               }
            }

            var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
         }

         return var10000;
      } else {
         return false;
      }
   }

   public void close() {
      boolean var1 = a.bP;
      Minecraft var2 = Minecraft.getInstance();
      if (!var1) {
         if (this.F != null && var2 != null) {
            this.release(this.F);
            if (!var1) {
               return;
            }
         }

         this.I.E(-1, false);
         this.L = -1;
      }

      this.B = null;
   }
}
