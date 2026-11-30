package com.larpclient;

import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.ToIntFunction;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class r7 {
   public static final double D = 4.0;
   private final Module s;
   private KeyMapping m;
   private boolean l;
   private boolean L;
   private int g = Integer.MIN_VALUE;
   private r7.b y = r7.b.z;
   private int f;
   private boolean X;
   private static Module k;
   private static Module a;
   private static Module N;
   private static  Item[] O;
   private static  String[] b;
   private static  String[] c;

   public r7(Module var1) {
      this.s = var1;
   }

   public r7 j(boolean var1) {
      this.X = var1;
      return this;
   }

   public boolean I(int var1) {
      int var10000 = (qe.L ? 1 : 0);
      LocalPlayer var3 = Minecraft.getInstance().player;
      boolean var2 = (var10000 != 0);
      LocalPlayer var5 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var5 = var3;
      }

      r7.s var4 = S(var5, var1).rocket();
      r7.s var6 = var4;
      if (!var2) {
         if (var4 == null) {
            return false;
         }

         var6 = var4;
      }

      if (!var2) {
         if (var6.hand() == InteractionHand.OFF_HAND) {
            return true;
         }

         var6 = var4;
      }

      var10000 = var6.slot();
      if (!var2) {
         if (var10000 == var3.getInventory().getSelectedSlot()) {
            return true;
         }

         var10000 = (m3.W(this.s) ? 1 : 0);
      }

      if (!var2) {
         if (var10000 == 0) {
            return false;
         }

         var3.getInventory().setSelectedSlot(var4.slot());
         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static void M(Module var0) {
      k = var0;
   }

   public static void y(Module var0) {
      if (k == var0) {
         k = null;
      }
   }

   public static Module V() {
      Module var1 = k;
      boolean var0 = qe.L;
      Module var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var0) {
         return var10000;
      } else {
         return var10000.isRuntimeActive() ? var1 : null;
      }
   }

   public static boolean z(Module var0) {
      Module var2 = k;
      boolean var1 = qe.L;
      Module var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000 == var0) {
            return false;
         }

         var10000 = var2;
      }

      boolean var3 = var10000.isRuntimeActive();
      return var1 ? var3 : var3;
   }

   public static void q(Module var0) {
      a = var0;
   }

   public static void u(Module var0) {
      if (a == var0) {
         a = null;
      }
   }

   public static boolean O() {
      Module var1 = a;
      boolean var0 = qe.L;
      Module var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      boolean var2 = var10000.isRuntimeActive();
      return var0 ? var2 : var2;
   }

   public static void i(Module var0) {
      N = var0;
   }

   public static void v(Module var0) {
      if (N == var0) {
         N = null;
      }
   }

   public static boolean l() {
      Module var1 = N;
      boolean var0 = qe.L;
      Module var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      boolean var2 = var10000.isRuntimeActive();
      return var0 ? var2 : var2;
   }

   public static int U(ItemStack var0) {
      int var2 = 0;
      boolean var1 = qe.L;

      byte var10000;
      while (true) {
         if (var2 < O.length) {
            var10000 = (byte)(var0.is(O[var2]) ? 1 : 0);
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000 != 0) {
               return O.length - var2;
            }

            var2++;
            if (!var1) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return var10000;
   }

   public static int u(ItemStack var0) {
      boolean var1 = qe.L;
      ItemStack var10000 = var0;
      if (!var1) {
         if (!var0.is(Items.ELYTRA)) {
            return 0;
         }

         var10000 = var0;
      }

      if (var1) {
         return var10000.getMaxDamage() - var0.getDamageValue();
      } else {
         return !var10000.nextDamageWillBreak() ? var0.getMaxDamage() - var0.getDamageValue() : 0;
      }
   }

   public static boolean i(LocalPlayer var0) {
      return var0.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
   }

   public static int Z(LocalPlayer var0, ToIntFunction<ItemStack> var1, boolean var2) {
      int var10000 = (qe.L ? 1 : 0);
      int var4 = P(var0, var1, 0, 9);
      boolean var3 = (var10000 != 0);
      var10000 = var4;
      if (!var3) {
         if (var4 < 0) {
            if (var3) {
               return var2;
            }

            if (var2 == false) {
               return P(var0, var1, 9, 36);
            }
         }

         var10000 = var4;
      }

      return var10000;
   }

   private static int P(LocalPlayer var0, ToIntFunction<ItemStack> var1, int var2, int var3) {
      Inventory var5 = var0.getInventory();
      int var6 = -1;
      boolean var4 = qe.L;
      int var7 = 0;
      int var8 = var2;

      int var10000;
      while (true) {
         if (var8 < var3) {
            var10000 = var1.applyAsInt(var5.getItem(var8));
            if (var4) {
               break;
            }

            int var9 = var10000;
            if (!var4) {
               if (var9 > var7) {
                  var7 = var9;
                  var6 = var8;
               }

               var8++;
            }

            if (!var4) {
               continue;
            }
         }

         var10000 = var6;
         break;
      }

      return var10000;
   }

   public static boolean w(Minecraft param0, LocalPlayer param1, m3 param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/qe.L Z
      // 003: istore 5
      // 005: iload 3
      // 006: iload 5
      // 008: ifne 01a
      // 00b: iflt 019
      // 00e: iload 3
      // 00f: iload 5
      // 011: ifne 01c
      // 014: bipush 9
      // 016: if_icmplt 01b
      // 019: bipush 0
      // 01a: ireturn
      // 01b: iload 3
      // 01c: iload 5
      // 01e: ifne 04b
      // 021: aload 1
      // 022: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 025: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 028: if_icmpeq 03b
      // 02b: aload 2
      // 02c: aload 1
      // 02d: iload 3
      // 02e: invokevirtual com/larpclient/m3.h (Lnet/minecraft/client/player/LocalPlayer;I)Z
      // 031: iload 5
      // 033: ifne 04b
      // 036: ifne 03b
      // 039: bipush 0
      // 03a: ireturn
      // 03b: aload 0
      // 03c: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 03f: aload 1
      // 040: getstatic net/minecraft/world/InteractionHand.MAIN_HAND Lnet/minecraft/world/InteractionHand;
      // 043: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.useItem (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;
      // 046: invokeinterface net/minecraft/world/InteractionResult.consumesAction ()Z 1
      // 04b: istore 6
      // 04d: iload 6
      // 04f: iload 5
      // 051: ifne 060
      // 054: ifeq 05e
      // 057: aload 1
      // 058: getstatic net/minecraft/world/InteractionHand.MAIN_HAND Lnet/minecraft/world/InteractionHand;
      // 05b: invokestatic com/larpclient/ek.m (Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/InteractionHand;)V
      // 05e: iload 6
      // 060: istore 7
      // 062: aload 1
      // 063: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 066: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 069: istore 8
      // 06b: iload 4
      // 06d: iload 5
      // 06f: ifne 086
      // 072: iflt 082
      // 075: aload 2
      // 076: aload 1
      // 077: iload 4
      // 079: invokevirtual com/larpclient/m3.h (Lnet/minecraft/client/player/LocalPlayer;I)Z
      // 07c: pop
      // 07d: iload 5
      // 07f: ifeq 094
      // 082: aload 2
      // 083: invokevirtual com/larpclient/m3.k ()Z
      // 086: iload 5
      // 088: ifne 096
      // 08b: ifeq 094
      // 08e: aload 2
      // 08f: aload 0
      // 090: bipush 1
      // 091: invokevirtual com/larpclient/m3.g (Lnet/minecraft/client/Minecraft;Z)V
      // 094: iload 8
      // 096: iload 5
      // 098: ifne 0b3
      // 09b: aload 1
      // 09c: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 09f: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 0a2: if_icmpeq 0b1
      // 0a5: aload 0
      // 0a6: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 0a9: checkcast com/larpclient/mixin/LungeGameModeAccessor
      // 0ac: invokeinterface com/larpclient/mixin/LungeGameModeAccessor.larpSyncCarriedItem ()V 1
      // 0b1: iload 7
      // 0b3: ireturn
      // 0b4: astore 9
      // 0b6: aload 1
      // 0b7: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 0ba: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 0bd: istore 10
      // 0bf: iload 4
      // 0c1: iload 5
      // 0c3: ifne 0da
      // 0c6: iflt 0d6
      // 0c9: aload 2
      // 0ca: aload 1
      // 0cb: iload 4
      // 0cd: invokevirtual com/larpclient/m3.h (Lnet/minecraft/client/player/LocalPlayer;I)Z
      // 0d0: pop
      // 0d1: iload 5
      // 0d3: ifeq 0e8
      // 0d6: aload 2
      // 0d7: invokevirtual com/larpclient/m3.k ()Z
      // 0da: iload 5
      // 0dc: ifne 0ea
      // 0df: ifeq 0e8
      // 0e2: aload 2
      // 0e3: aload 0
      // 0e4: bipush 1
      // 0e5: invokevirtual com/larpclient/m3.g (Lnet/minecraft/client/Minecraft;Z)V
      // 0e8: iload 10
      // 0ea: aload 1
      // 0eb: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 0ee: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 0f1: if_icmpeq 100
      // 0f4: aload 0
      // 0f5: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 0f8: checkcast com/larpclient/mixin/LungeGameModeAccessor
      // 0fb: invokeinterface com/larpclient/mixin/LungeGameModeAccessor.larpSyncCarriedItem ()V 1
      // 100: aload 9
      // 102: athrow
      // try (29 -> 45): 82 null
      // try (82 -> 83): 82 null
   }

   public static boolean l(ItemStack var0) {
      boolean var1 = qe.L;
      Object var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (!var10000.is(Items.FIREWORK_ROCKET)) {
            return false;
         }

         var10000 = var0.get(DataComponents.FIREWORKS);
      }

      Fireworks var2 = (Fireworks)var10000;
      Fireworks var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return true;
         }

         var3 = var2;
      }

      boolean var4 = var3.explosions().isEmpty();
      return var1 ? var4 : var4;
   }

   public static int X(ItemStack var0) {
      boolean var1;
      Fireworks var3;
      label25: {
         var1 = qe.L;
         var3 = var0;
         if (!var1) {
            if (var0 == null) {
               var3 = null;
               break label25;
            }

            var3 = (Fireworks)var0.get(DataComponents.FIREWORKS);
         }

         var3 = var3;
      }

      Fireworks var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      return var3.flightDuration();
   }

   public static r7.g v(ItemStack var0, List<ItemStack> var1, int var2, int var3) {
      ItemStack var15 = null;
      boolean var4;
      boolean var12;
      label125: {
         label128: {
            var4 = qe.L;
            ItemStack var10000 = var0;
            if (!var4) {
               if (var0 == null) {
                  break label128;
               }

               var10000 = var0;
            }

            if (!var4) {
               if (!var10000.is(Items.FIREWORK_ROCKET)) {
                  break label128;
               }

               var10000 = var0;
            }

            var12 = l(var10000);
            if (var4) {
               break label125;
            }

            if (!var12) {
               var12 = (1 != 0);
               break label125;
            }
         }

         var12 = (0 != 0);
      }

      boolean var5 = (boolean)var12;
      var12 = l(var0);
      if (!var4) {
         if (var12 != false) {
            return new r7.g(new r7.s(InteractionHand.OFF_HAND, -1, X(var0)), false);
         }

         var12 = (byte)-1;
      }

      int var6 = (var12 ? 1 : 0);
      int var7 = Integer.MIN_VALUE;
      int var8 = 0;

      while (true) {
         if (var8 < var1.size()) {
            var12 = var8;
            if (var4 || var4) {
               break;
            }

            if (var8 < 9) {
               ItemStack var9;
               var9 = (ItemStack)var1.get(var8);
               var15 = var9;
               label101:
               if (!var4) {
                  if (var9 != null) {
                     var15 = var9;
                     if (var4) {
                        break label101;
                     }

                     if (var9.is(Items.FIREWORK_ROCKET)) {
                        var15 = var9;
                        if (var4) {
                           break label101;
                        }

                        if (!l(var9)) {
                           var5 = true;
                        }
                     }
                  }

                  var15 = var9;
               }

               label91: {
                  label132: {
                     if (!var4) {
                        if (!l(var15)) {
                           break label132;
                        }

                        var15 = var9;
                     }

                     label84: {
                        int var10 = X(var15);
                        var12 = var3;
                        if (!var4) {
                           if (var3 <= 0) {
                              var12 = var10;
                              break label84;
                           }

                           var12 = var10;
                        }

                        if (!var4) {
                           var12 = ((var12 ? 1 : 0) == var3 ? (1000 != 0) : -Math.abs(var10 - var3) != 0);
                        }
                     }

                     byte var10001 = 10;
                     if (!var4) {
                        var12 *= 10;
                        var10001 = (byte)(var8 == var2 ? 1 : 0);
                     }

                     int var11 = (byte)(var12 ? 1 : 0) + var10001;
                     if (var4) {
                        break label91;
                     }

                     if (var11 > var7) {
                        var7 = var11;
                        var6 = var8;
                     }
                  }

                  var8++;
               }

               if (!var4) {
                  continue;
               }
            }
         }

         var12 = var6;
         break;
      }

      return (var12 ? 1 : 0) < 0 ? new r7.g(null, var5) : new r7.g(new r7.s(InteractionHand.MAIN_HAND, var6, X((ItemStack)var1.get(var6))), false);
   }

   public static r7.g S(LocalPlayer var0, int var1) {
      Inventory var3 = var0.getInventory();
      boolean var10000 = qe.L;
      ArrayList var4 = new ArrayList(9);
      boolean var2 = var10000;
      int var5 = 0;

      while (var5 < 9) {
         var4.add(var3.getItem(var5));
         var5++;
         if (var2) {
            break;
         }
      }

      return v(var0.getOffhandItem(), var4, var3.getSelectedSlot(), var1);
   }

   public static int H(LocalPlayer var0) {
      boolean var1;
      int var5;
      label36: {
         var1 = qe.L;
         LocalPlayer var10000 = var0;
         if (!var1) {
            if (!l(var0.getOffhandItem())) {
               var5 = 0;
               break label36;
            }

            var10000 = var0;
         }

         var5 = var10000.getOffhandItem().getCount();
      }

      int var2 = var5;
      int var3 = 0;

      while (true) {
         if (var3 < 9) {
            ItemStack var4 = var0.getInventory().getItem(var3);
            if (!var1) {
               var5 = (l(var4) ? 1 : 0);
               if (var1) {
                  break;
               }

               if (var5 != 0) {
                  var2 += var4.getCount();
               }

               var3++;
            }

            if (!var1) {
               continue;
            }
         }

         var5 = var2;
         break;
      }

      return var5;
   }

   public static boolean J(LocalPlayer var0, double var1) {
      boolean var3 = qe.L;
      double var7;
      int var10000 = (var7 = var1 - 0.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      if (!var3) {
         if (var10000 > 0) {
            Vec3 var4 = var0.getEyePosition();
            Vec3 var5 = var4.add(var0.getLookAngle().scale(var1));
            BlockHitResult var6 = var0.level().clip(new ClipContext(var4, var5, Block.COLLIDER, Fluid.NONE, var0));
            return var6.getType() == Type.BLOCK;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public static boolean A(LocalPlayer var0) {
      boolean var1 = qe.L;
      boolean var10000 = var0.level().getEntitiesOfClass(FireworkRocketEntity.class, var0.getBoundingBox().inflate(3.0), var1x -> {
         boolean var2;
         FireworkRocketEntity var3;
         label34: {
            var2 = qe.L;
            Object var10000x = var1x;
            if (!var2) {
               if (!var1x.isAlive()) {
                  return false;
               }

               var3 = var1x;
               if (var2) {
                  break label34;
               }

               var10000x = var1x.getOwner();
            }

            if (var10000x != var0) {
               return false;
            }

            var3 = var1x;
         }

         boolean var4 = var3.isShotAtAngle();
         return var2 ? var4 : !var4;
      }).isEmpty();
      if (!var1) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public boolean U() {
      boolean var10000 = qe.L;
      LocalPlayer var2 = Minecraft.getInstance().player;
      boolean var1 = var10000;
      LocalPlayer var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      return S(var3, 0).rocket() != null;
   }

   public void s(BooleanSupplier var1, double var2, int var4, Runnable var5) {
      q7.j(this.s, () -> this.y(var2, var4, var5), var1);
   }

   public r7.b y(double param1, int param3, Runnable param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/qe.L Z
      // 003: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 006: astore 6
      // 008: istore 5
      // 00a: aload 6
      // 00c: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 00f: astore 7
      // 011: aload 7
      // 013: ifnull 03a
      // 016: aload 6
      // 018: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 01b: ifnull 03a
      // 01e: aload 0
      // 01f: iload 5
      // 021: ifne 03b
      // 024: getfield com/larpclient/r7.s Lcom/larpclient/module/Module;
      // 027: invokestatic com/larpclient/q7.z (Lcom/larpclient/module/Module;)Z
      // 02a: ifeq 03a
      // 02d: aload 7
      // 02f: iload 5
      // 031: ifne 044
      // 034: invokevirtual net/minecraft/client/player/LocalPlayer.isUsingItem ()Z
      // 037: ifeq 042
      // 03a: aload 0
      // 03b: getstatic com/larpclient/r7$b.f Lcom/larpclient/r7$b;
      // 03e: invokevirtual com/larpclient/r7.T (Lcom/larpclient/r7$b;)Lcom/larpclient/r7$b;
      // 041: areturn
      // 042: aload 7
      // 044: iload 3
      // 045: invokestatic com/larpclient/r7.S (Lnet/minecraft/client/player/LocalPlayer;I)Lcom/larpclient/r7$g;
      // 048: astore 8
      // 04a: aload 8
      // 04c: invokevirtual com/larpclient/r7$g.rocket ()Lcom/larpclient/r7$s;
      // 04f: astore 9
      // 051: aload 9
      // 053: ifnonnull 06c
      // 056: aload 0
      // 057: aload 8
      // 059: invokevirtual com/larpclient/r7$g.starsOnly ()Z
      // 05c: ifeq 065
      // 05f: getstatic com/larpclient/r7$b.t Lcom/larpclient/r7$b;
      // 062: goto 068
      // 065: getstatic com/larpclient/r7$b.r Lcom/larpclient/r7$b;
      // 068: invokevirtual com/larpclient/r7.T (Lcom/larpclient/r7$b;)Lcom/larpclient/r7$b;
      // 06b: areturn
      // 06c: aload 7
      // 06e: iload 5
      // 070: ifne 084
      // 073: dload 1
      // 074: invokestatic com/larpclient/r7.J (Lnet/minecraft/client/player/LocalPlayer;D)Z
      // 077: ifeq 082
      // 07a: aload 0
      // 07b: getstatic com/larpclient/r7$b.H Lcom/larpclient/r7$b;
      // 07e: invokevirtual com/larpclient/r7.T (Lcom/larpclient/r7$b;)Lcom/larpclient/r7$b;
      // 081: areturn
      // 082: aload 7
      // 084: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 087: astore 10
      // 089: aload 10
      // 08b: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 08e: istore 11
      // 090: aload 9
      // 092: iload 5
      // 094: ifne 0a2
      // 097: invokevirtual com/larpclient/r7$s.hand ()Lnet/minecraft/world/InteractionHand;
      // 09a: getstatic net/minecraft/world/InteractionHand.MAIN_HAND Lnet/minecraft/world/InteractionHand;
      // 09d: if_acmpne 0b3
      // 0a0: aload 9
      // 0a2: invokevirtual com/larpclient/r7$s.slot ()I
      // 0a5: iload 5
      // 0a7: ifne 0b0
      // 0aa: iload 11
      // 0ac: if_icmpeq 0b3
      // 0af: bipush 1
      // 0b0: goto 0b4
      // 0b3: bipush 0
      // 0b4: istore 12
      // 0b6: iload 12
      // 0b8: iload 5
      // 0ba: ifne 0d9
      // 0bd: ifeq 0d7
      // 0c0: aload 0
      // 0c1: getfield com/larpclient/r7.s Lcom/larpclient/module/Module;
      // 0c4: invokestatic com/larpclient/m3.W (Lcom/larpclient/module/Module;)Z
      // 0c7: iload 5
      // 0c9: ifne 0d9
      // 0cc: ifne 0d7
      // 0cf: aload 0
      // 0d0: getstatic com/larpclient/r7$b.R Lcom/larpclient/r7$b;
      // 0d3: invokevirtual com/larpclient/r7.T (Lcom/larpclient/r7$b;)Lcom/larpclient/r7$b;
      // 0d6: areturn
      // 0d7: iload 12
      // 0d9: iload 5
      // 0db: ifne 0ff
      // 0de: ifeq 0eb
      // 0e1: aload 10
      // 0e3: aload 9
      // 0e5: invokevirtual com/larpclient/r7$s.slot ()I
      // 0e8: invokevirtual net/minecraft/world/entity/player/Inventory.setSelectedSlot (I)V
      // 0eb: aload 6
      // 0ed: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 0f0: aload 7
      // 0f2: aload 9
      // 0f4: invokevirtual com/larpclient/r7$s.hand ()Lnet/minecraft/world/InteractionHand;
      // 0f7: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.useItem (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;
      // 0fa: invokeinterface net/minecraft/world/InteractionResult.consumesAction ()Z 1
      // 0ff: iload 5
      // 101: ifne 124
      // 104: ifeq 122
      // 107: aload 7
      // 109: aload 9
      // 10b: invokevirtual com/larpclient/r7$s.hand ()Lnet/minecraft/world/InteractionHand;
      // 10e: invokestatic com/larpclient/ek.m (Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/InteractionHand;)V
      // 111: aload 0
      // 112: dup
      // 113: getfield com/larpclient/r7.f I
      // 116: bipush 1
      // 117: iadd
      // 118: putfield com/larpclient/r7.f I
      // 11b: aload 4
      // 11d: invokeinterface java/lang/Runnable.run ()V 1
      // 122: iload 12
      // 124: iload 5
      // 126: ifne 135
      // 129: ifeq 188
      // 12c: aload 0
      // 12d: iload 5
      // 12f: ifne 189
      // 132: getfield com/larpclient/r7.X Z
      // 135: ifne 188
      // 138: aload 10
      // 13a: iload 5
      // 13c: ifne 14c
      // 13f: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 142: aload 9
      // 144: invokevirtual com/larpclient/r7$s.slot ()I
      // 147: if_icmpne 188
      // 14a: aload 10
      // 14c: iload 11
      // 14e: invokevirtual net/minecraft/world/entity/player/Inventory.setSelectedSlot (I)V
      // 151: goto 188
      // 154: astore 13
      // 156: iload 12
      // 158: iload 5
      // 15a: ifne 164
      // 15d: ifeq 185
      // 160: aload 0
      // 161: getfield com/larpclient/r7.X Z
      // 164: iload 5
      // 166: ifne 176
      // 169: ifne 185
      // 16c: aload 10
      // 16e: iload 5
      // 170: ifne 180
      // 173: invokevirtual net/minecraft/world/entity/player/Inventory.getSelectedSlot ()I
      // 176: aload 9
      // 178: invokevirtual com/larpclient/r7$s.slot ()I
      // 17b: if_icmpne 185
      // 17e: aload 10
      // 180: iload 11
      // 182: invokevirtual net/minecraft/world/entity/player/Inventory.setSelectedSlot (I)V
      // 185: aload 13
      // 187: athrow
      // 188: aload 0
      // 189: iload 5
      // 18b: ifne 1ba
      // 18e: getfield com/larpclient/r7.y Lcom/larpclient/r7$b;
      // 191: getstatic com/larpclient/r7$b.z Lcom/larpclient/r7$b;
      // 194: if_acmpeq 1b9
      // 197: sipush -15462
      // 19a: sipush 20016
      // 19d: invokestatic com/larpclient/r7.a (II)Ljava/lang/String;
      // 1a0: sipush -15463
      // 1a3: bipush -68
      // 1a5: invokestatic com/larpclient/r7.a (II)Ljava/lang/String;
      // 1a8: bipush 1
      // 1a9: anewarray 4
      // 1ac: dup
      // 1ad: bipush 0
      // 1ae: aload 0
      // 1af: getfield com/larpclient/r7.s Lcom/larpclient/module/Module;
      // 1b2: invokevirtual com/larpclient/module/Module.getName ()Ljava/lang/String;
      // 1b5: aastore
      // 1b6: invokestatic com/larpclient/gw.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 1b9: aload 0
      // 1ba: getstatic com/larpclient/r7$b.z Lcom/larpclient/r7$b;
      // 1bd: putfield com/larpclient/r7.y Lcom/larpclient/r7$b;
      // 1c0: getstatic com/larpclient/r7$b.z Lcom/larpclient/r7$b;
      // 1c3: areturn
      // try (99 -> 121): 141 null
      // try (141 -> 142): 141 null
   }

   private r7.b T(r7.b var1) {
      boolean var2 = qe.L;
      r7.b var10000 = var1;
      if (!var2) {
         if (var1 != this.y) {
            if (var2) {
               return var1;
            }

            if (var1 != r7.b.f) {
               gw.a("ElytraControl", "{}: no boost, {}", this.s.getName(), var1.q);
            }
         }

         this.y = var1;
         var10000 = var1;
      }

      return var10000;
   }

   public r7.b T() {
      return this.y;
   }

   public int b() {
      return this.f;
   }

   public void V$V() {
      this.e(true);
   }

   public void D() {
      this.e(false);
   }

   public boolean H() {
      boolean var10000 = qe.L;
      LocalPlayer var2 = Minecraft.getInstance().player;
      boolean var1 = var10000;
      r7 var3 = this;
      if (!var1) {
         if (!this.L) {
            return false;
         }

         var3 = this;
      }

      if (var3.l) {
         LocalPlayer var4 = var2;
         if (!var1) {
            if (var2 == null) {
               return false;
            }

            var4 = var2;
         }

         if (var1) {
            return (var4.tickCount != 0);
         }

         if (var4.tickCount == this.g) {
            return true;
         }
      }

      return false;
   }

   public void i() {
      boolean var10000 = qe.L;
      LocalPlayer var2 = Minecraft.getInstance().player;
      boolean var1 = var10000;
      if (this.L) {
         label17: {
            LocalPlayer var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label17;
               }

               var3 = var2;
            }

            if (var3.tickCount == this.g) {
               return;
            }
         }

         this.b$V();
      }
   }

   private void e(boolean var1) {
      r7 var4;
      int var5;
      label14: {
         boolean var10000 = qe.L;
         Minecraft var3 = Minecraft.getInstance();
         boolean var2 = var10000;
         var4 = this;
         Minecraft var10001 = var3;
         if (!var2) {
            this.m = var3.options.keyJump;
            this.m.setDown(var1);
            this.l = var1;
            this.L = true;
            var4 = this;
            if (var3.player == null) {
               var5 = Integer.MIN_VALUE;
               break label14;
            }

            var10001 = var3;
         }

         var5 = var10001.player.tickCount;
      }

      var4.g = var5;
   }

   public void b$V() {
      r7 var10000;
      boolean var1 = qe.L;
      var10000 = this;
      label22:
      if (!var1) {
         if (this.L) {
            var10000 = this;
            if (var1) {
               break label22;
            }

            if (this.m != null) {
               var10000 = this;
               if (var1) {
                  break label22;
               }

               if (this.m.isDown() == this.l) {
                  this.m.setDown(pk.M(this.m));
               }
            }
         }

         this.L = false;
         var10000 = this;
      }

      var10000.m = null;
   }

   public boolean v() {
      boolean var10000 = qe.L;
      LocalPlayer var2 = Minecraft.getInstance().player;
      boolean var1 = var10000;
      LocalPlayer var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var4 = var2;
      }

      var10000 = var4.tryToStartFallFlying();
      if (var1) {
         return var10000;
      }

      if (var10000) {
         ServerboundPlayerCommandPacket var3 = new ServerboundPlayerCommandPacket(var2, Action.START_FALL_FLYING);
         if (!var1) {
            if (!qm.T(var3)) {
               var2.connection.send(var3);
            }

            gw.a("ElytraControl", "{}: glide started directly", this.s.getName());
         }

         return true;
      } else {
         return false;
      }
   }

   public void B() {
      this.b$V();
      this.y = r7.b.z;
      this.f = 0;
   }

   public static int I(double var0) {
      return (int)Math.ceil(Math.max(0.0, var0) / 50.0 - 1.0E-9);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum b {
      z,
      r,
      t,
      H,
      R,
      f;

      public final String q;

      b(String var3) {
         this.q = var3;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      b() { this(""); }
}

   public record g(r7.s rocket, boolean starsOnly) {
   }

   public record s(InteractionHand hand, int slot, int duration) {
   }
}
