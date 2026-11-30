package com.larpclient;

import com.larpclient.mixin.CombatKeyAccessor;
import com.larpclient.mixin.CombatLocalPlayerAccessor;
import com.larpclient.mixin.CombatMinecraftAccessor;
import com.larpclient.module.Module;
import com.larpclient.module.v4;
import com.larpclient.module.w0;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class m_ {
   private static Player y;
   private static Object O;
   private static int S = -1;
   private static LivingEntity n;
   private static int i;
   private static final double L = Math.toRadians(10.0);

   public static void X(Player var0) {
      boolean var1 = qe.L;
      Minecraft var2 = Minecraft.getInstance();
      if (!var1) {
         if (var0 != var2.player) {
            return;
         }

         y = var0;
         O = var2.level;
         S = var0.tickCount;
      }
   }

   public static boolean Z(LocalPlayer var0) {
      boolean var1 = qe.L;
      Object var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = y;
      }

      if (!var1) {
         if (var10000 != var0) {
            return false;
         }

         var10000 = O;
      }

      if (var10000 == var0.level()) {
         if (var1) {
            return (boolean)(S != 0);
         }

         if (S == var0.tickCount) {
            return true;
         }
      }

      return false;
   }

   public static void o() {
      y = null;
      O = null;
      S = -1;
      n = null;
   }

   public static boolean J(Minecraft var0) {
      return R(var0, qe.i.K);
   }

   public static boolean R(Minecraft var0, qe.i var1) {
      boolean var10000 = qe.L;
      qe.i var3 = qe.E$qei();
      boolean var2 = var10000;
      if (q7.n()) {
         Minecraft var4 = var0;
         if (!var2) {
            if (var0.gui.overlay() != null) {
               return false;
            }

            var4 = var0;
         }

         if (!var2) {
            if (!var4.isWindowActive()) {
               return false;
            }

            var4 = var0;
         }

         if (var4.getCameraEntity() == var0.player) {
            qe.i var5 = var3;
            if (!var2) {
               if (var3 == qe.i.K) {
                  return true;
               }

               var5 = var3;
            }

            if (!var2) {
               if (var5 == var1) {
                  return true;
               }

               var5 = var3;
            }

            if (!var2) {
               if (var5 != qe.i.B) {
                  return false;
               }

               var5 = var1;
            }

            if (var5 != qe.i.K) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean R(Minecraft var0, LocalPlayer var1) {
      boolean var2 = qe.L;
      boolean var10000 = var1.isUsingItem();
      if (!var2) {
         if (!var10000) {
            var10000 = var1.isHandsBusy();
            if (var2) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0.gameMode.isDestroying();
               if (var2) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = Y(var0.options.keySwapOffhand);
                  if (var2) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = Y(var0.options.keyDrop);
                     if (var2) {
                        return var10000;
                     }

                     if (!var10000) {
                        Input var3 = var1.getLastSentInput();
                        var10000 = var1.getVehicle() instanceof AbstractBoat;
                        if (!var2) {
                           if (var10000) {
                              var10000 = var3.forward();
                              if (!var2) {
                                 if (var10000 != var3.backward()) {
                                    return false;
                                 }

                                 var10000 = var3.left();
                              }

                              if (var2) {
                                 return var10000;
                              }

                              if (var10000 != var3.right()) {
                                 return false;
                              }
                           }

                           var10000 = true;
                        }

                        return var10000;
                     }
                  }
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean Y(KeyMapping var0) {
      boolean var1 = qe.L;
      int var10000 = ((CombatKeyAccessor)var0).larpClickCount();
      if (!var1) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return (boolean)(var10000 != 0);
   }

   public static boolean O(Minecraft var0) {
      return Y(var0.options.keyAttack);
   }

   public static boolean R(Minecraft var0) {
      boolean var1 = qe.L;
      boolean var10000 = var0.options.keyUse.isDown();
      if (!var1) {
         if (!var10000) {
            var10000 = Y(var0.options.keyUse);
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static Input w(Input var0) {
      boolean var1 = qe.L;
      Input var10000 = var0;
      if (!var1) {
         var10000 = !var0.sprint() ? var0 : new Input(var0.forward(), var0.backward(), var0.left(), var0.right(), var0.jump(), var0.shift(), false);
      }

      return var10000;
   }

   public static int U(Minecraft var0) {
      return ((CombatMinecraftAccessor)var0).larpAttackDelay();
   }

   public static void i(Minecraft var0, int var1) {
      ((CombatMinecraftAccessor)var0).larpAttackDelay(var1);
   }

   public static void J$V(Minecraft var0) {
      while (var0.options.keyAttack.consumeClick()) {
      }

      while (var0.options.keyUse.consumeClick()) {
      }

      CombatMinecraftAccessor var1 = (CombatMinecraftAccessor)var0;
      var1.larpAttackDelay(Math.max(var1.larpAttackDelay(), 1));
      var1.larpUseDelay(Math.max(var1.larpUseDelay(), 2));
   }

   public static boolean W(LocalPlayer var0, Entity var1) {
      boolean var2 = qe.L;
      boolean var10000 = var1 instanceof LivingEntity;
      if (!var2) {
         label106:
         if (var10000) {
            LivingEntity var3 = (LivingEntity)var1;
            Entity var6 = var1;
            if (!var2) {
               if (var1 == var0) {
                  break label106;
               }

               var6 = var1;
            }

            var10000 = var6 instanceof ArmorStand;
            if (var2) {
               return var10000;
            }

            if (!var10000 && var1 != var0.getVehicle()) {
               var10000 = var3.isAlive();
               if (var2) {
                  return var10000;
               }

               if (var10000) {
                  var10000 = var1.isAttackable();
                  if (var2) {
                     return var10000;
                  }

                  if (var10000) {
                     var10000 = var1.isRemoved();
                     if (var2) {
                        return var10000;
                     }

                     label88:
                     if (!var10000) {
                        Entity var7 = var1;
                        if (!var2) {
                           if (var1.level() != var0.level()) {
                              break label88;
                           }

                           var7 = var1;
                        }

                        var10000 = var7 instanceof Player;
                        if (!var2) {
                           if (var10000) {
                              Player var4 = (Player)var1;
                              var10000 = var4.isSpectator();
                              if (var2) {
                                 return var10000;
                              }

                              if (var10000) {
                                 return false;
                              }

                              var10000 = var4.isCreative();
                              if (var2) {
                                 return var10000;
                              }

                              if (var10000) {
                                 return false;
                              }

                              var10000 = var0.canHarmPlayer(var4);
                              if (var2) {
                                 return var10000;
                              }

                              if (!var10000 || var0.connection.getPlayerInfo(var4.getUUID()) == null) {
                                 return false;
                              }

                              w0 var5 = rm.O(w0.class);
                              w0 var10 = var5;
                              if (!var2) {
                                 if (var5 == null) {
                                    return true;
                                 }

                                 var10 = var5;
                              }

                              var10000 = var10.p(var4.getName().getString());
                              if (var2) {
                                 return var10000;
                              }

                              if (var10000) {
                                 return false;
                              }
                           }

                           return true;
                        }

                        return var10000;
                     }
                  }
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean X(LocalPlayer var0, Vec3 var1, Vec3 var2) {
      int var10000 = (qe.L ? 1 : 0);
      BlockHitResult var4 = var0.level().clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, var0));
      boolean var3 = (boolean)(var10000 != 0);
      if (var4.getType() != Type.MISS) {
         double var6;
         var10000 = (var6 = var1.distanceToSqr(var4.getLocation()) - (var1.distanceToSqr(var2) - 0.001)) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
         if (var3) {
            return (boolean)(var10000 != 0);
         }

         if (var10000 < 0) {
            return false;
         }
      }

      return true;
   }

   public static EntityHitResult m(Minecraft var0) {
      boolean var1 = qe.L;
      Minecraft var10000 = var0;
      if (!var1) {
         if (var0.player == null) {
            return null;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.level == null) {
            return null;
         }

         var10000 = var0;
      }

      HitResult var2 = var10000.player.raycastHitResult(1.0F, var0.player);
      HitResult var4 = var2;
      if (!var1) {
         if (!(var2 instanceof EntityHitResult)) {
            return null;
         }

         var4 = var2;
      }

      EntityHitResult var3 = (EntityHitResult)var4;
      return X(var0.player, var0.player.getEyePosition(), var2.getLocation()) ? var3 : null;
   }

   public static float v(LocalPlayer var0) {
      return var0.getAttackStrengthScale(0.5F);
   }

   public static double q(ItemStack var0) {
      double[] var1 = new double[]{0.0};
      var0.forEachModifier(EquipmentSlot.MAINHAND, (var1x, var2) -> {
         if (var1x.equals(Attributes.ATTACK_DAMAGE) && var2.operation() == Operation.ADD_VALUE) {
            var1[0] += var2.amount();
         }
      });
      return var1[0];
   }

   public static boolean P(LocalPlayer var0, LivingEntity var1) {
      boolean var2 = qe.L;
      LocalPlayer var10000 = var0;
      if (!var2) {
         if (!(v(var0) > 0.9F)) {
            return false;
         }

         var10000 = var0;
      }

      if (!var2) {
         if (!(var10000.fallDistance > 0.0)) {
            return false;
         }

         var10000 = var0;
      }

      if (!var2) {
         if (var10000.onGround()) {
            return false;
         }

         var10000 = var0;
      }

      label72: {
         if (!var2) {
            if (var10000.onClimbable()) {
               return false;
            }

            var10000 = var0;
            if (var2) {
               break label72;
            }
         }

         if (var10000.isInWater()) {
            return false;
         }

         var10000 = var0;
      }

      if (!var2) {
         if (var10000.isMobilityRestricted()) {
            return false;
         }

         var10000 = var0;
      }

      if (!var2) {
         if (var10000.isPassenger()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var3 = var10000.isSprinting();
      return var2 ? var3 : !var3;
   }

   public static boolean N(LivingEntity var0, LocalPlayer var1) {
      boolean var2 = qe.L;
      LivingEntity var10000 = var0;
      if (!var2) {
         if (!var0.isUsingItem()) {
            return false;
         }

         var10000 = var0;
      }

      ItemStack var3 = var10000.getUseItem();
      BlocksAttacks var4 = (BlocksAttacks)var3.get(DataComponents.BLOCKS_ATTACKS);
      if (var4 != null) {
         int var9 = var0.getTicksUsingItem();
         if (var2) {
            return (boolean)(var9 != 0);
         }

         if (var9 + M(var1) >= var4.blockDelayTicks()) {
            DamageSource var5 = var1.damageSources().playerAttack(var1);
            boolean var10 = var4.bypassedBy().map(var1x -> var1x.contains(var5.typeHolder())).orElse(false);
            if (!var2) {
               if (!var10) {
                  Vec3 var6 = var1.position().subtract(var0.position()).multiply(1.0, 0.0, 1.0).normalize();
                  double var7 = Math.acos(Math.clamp(var6.dot(Vec3.directionFromRotation(0.0F, var0.getYHeadRot())), -1.0, 1.0));
                  float var12;
                  int var11 = (var12 = var4.resolveBlockedDamage(var5, 1.0F, Math.max(0.0, var7 - L)) - 0.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
                  if (!var2) {
                     var11 = var11 > 0 ? 1 : 0;
                  }

                  return (boolean)(var11 != 0);
               }

               var10 = false;
            }

            return var10;
         }
      }

      return false;
   }

   public static int M(LocalPlayer var0) {
      PlayerInfo var1 = var0.connection.getPlayerInfo(var0.getUUID());
      return var1 == null ? 1 : Math.max(0, (var1.getLatency() + 49) / 50) + 1;
   }

   public static void v(LivingEntity var0) {
      long var3;
      label14: {
         LocalPlayer var2 = Minecraft.getInstance().player;
         boolean var10000 = qe.L;
         n = var0;
         boolean var1 = var10000;
         LocalPlayer var10001 = var2;
         if (!var1) {
            if (var2 == null) {
               var3 = 3L;
               break label14;
            }

            var10001 = var2;
         }

         var3 = M(var10001) + 2;
      }

      i = var0.tickCount + Math.clamp(var3, 3, 20);
   }

   public static boolean i(LivingEntity var0) {
      boolean var1 = qe.L;
      LivingEntity var10000 = var0;
      if (!var1) {
         if (var0 != n) {
            return false;
         }

         var10000 = var0;
      }

      return (boolean)(var1 ? (var10000.tickCount != 0) : var10000.tickCount < i);
   }

   public static int u(LocalPlayer var0) {
      int var2 = -1;
      double var3 = Double.NEGATIVE_INFINITY;
      int var5 = 0;
      boolean var1 = qe.L;

      int var10000;
      while (true) {
         if (var5 < Inventory.getSelectionSize()) {
            ItemStack var6 = var0.getInventory().getItem(var5);
            Weapon var7 = (Weapon)var6.get(DataComponents.WEAPON);
            label29:
            if (!var1) {
               var10000 = (var6.nextDamageWillBreak() ? 1 : 0);
               if (var1) {
                  break;
               }

               label36:
               if (var10000 == 0) {
                  Weapon var10 = var7;
                  if (!var1) {
                     if (var7 == null) {
                        break label36;
                     }

                     var10 = var7;
                  }

                  if (!(var10.disableBlockingForSeconds() <= 0.0F)) {
                     double var8 = q(var6);
                     if (var1) {
                        break label29;
                     }

                     if (var8 > var3) {
                        var2 = var5;
                        var3 = var8;
                     }
                  }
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

   public static boolean x(Minecraft var0, EntityHitResult var1) {
      return o(var0, var1, v4.N());
   }

   public static boolean o(Minecraft var0, EntityHitResult var1, Module var2) {
      boolean var3;
      LocalPlayer var4;
      LocalPlayer var6;
      label83: {
         var4 = var0.player;
         var3 = qe.L;
         if (var4 != null) {
            int var10000 = U(var0);
            if (var3) {
               return (boolean)(var10000 != 0);
            }

            if (var10000 <= 0) {
               boolean var10 = Z(var4);
               if (var3) {
                  return var10;
               }

               if (!var10) {
                  boolean var11 = R(var0, var4);
                  if (var3) {
                     return var11;
                  }

                  if (var11) {
                     boolean var12 = var4.isSpectator();
                     if (var3) {
                        return var12;
                     }

                     if (!var12) {
                        var6 = var4;
                        if (var3) {
                           break label83;
                        }

                        if (var4.isSprinting() == ((CombatLocalPlayerAccessor)var4).larpWasSprinting()) {
                           var6 = var4;
                           break label83;
                        }
                     }
                  }
               }
            }
         }

         return false;
      }

      ItemStack var5 = var6.getMainHandItem();
      boolean var7 = var5.has(DataComponents.PIERCING_WEAPON);
      if (!var3) {
         if (!var7) {
            boolean var9 = var5.isItemEnabled(var0.level.enabledFeatures());
            if (var3) {
               return var9;
            }

            label38:
            if (var9) {
               boolean var8 = var4.cannotAttackWithItem(var5, 0);
               if (!var3) {
                  if (var8) {
                     break label38;
                  }

                  var8 = q7.W(var2, var1.getEntity(), var4.entityInteractionRange());
               }

               return var8;
            }
         }

         var7 = false;
      }

      return var7;
   }

   private m_() {
   }
}
