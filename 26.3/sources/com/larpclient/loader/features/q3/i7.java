package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import com.larpclient.kt;
import com.larpclient.loader.features.q3.i7.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.ObserverBlock;
import net.minecraft.world.level.block.RedstoneLampBlock;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

@Environment(EnvType.CLIENT)
public final class i7 {
   private static  i7 a;
   private static final double R = 0.5;
   private static final double Y = 1.1;
   private static final double O = 0.85;
   private static final double d = 0.05;
   private static final double M = 0.99;
   private static final double X = 11.7;
   private static final double V = 12.5;
   private static final int J = 120;
   private static final double f = 10.0;
   private static final double A = 4096.0;
   private static final double z = 64.0;
   private static final double G = 4.0;
   public boolean n;
   private i7.v B = i7.v.F;
   private final Random g = new Random();
   private final List<o> j = new ArrayList<>();
   private BlockPos H;
   private BlockState t;
   private final List<com.larpclient.loader.features.q3.i7.u> E = new ArrayList<>();
   private ClientLevel S;
   private long P = -1L;
   private long s = -1L;
   private final Map<BlockPos, BlockState> i = new LinkedHashMap<>();
   private ClientLevel o;
   private int K = -2;
   private long D = -1L;
   private boolean T;
   private final Map<String, int[]> Q = new LinkedHashMap<>();
   private final Map<String, int[]> m = new LinkedHashMap<>();
   private final Map<String, Integer> F = new LinkedHashMap<>();
   private final int[] Z = new int[36];
   private final int[] e = new int[36];
   private int N = 0;
   private int I = 0;
   private ItemStack c = null;
   private ItemStack k = null;
   private static  String[] b;
   private static  String[] h;

   private static boolean S(ItemFrame var0) {
      return var0.getDirection() == Direction.UP;
   }

   private static Vec3 R(Level var0, BlockPos var1) {
      boolean var10000 = iq.Mk;
      Vec3 var3 = new Vec3(var1.getX() + 0.5, var1.getY() + 0.5, var1.getZ() + 0.5);
      boolean var2 = var10000;
      BlockState var4 = var0.getBlockState(var1);
      BlockState var6 = var4;
      if (!var2) {
         if (!(var4.getBlock() instanceof DispenserBlock)) {
            return var3.add(0.0, 0.25, 0.0);
         }

         var6 = var4;
      }

      Direction var5 = (Direction)var6.getValue(DispenserBlock.FACING);
      return var3.add(var5.getStepX() * 0.6, var5.getStepY() * 0.6, var5.getStepZ() * 0.6);
   }

   private i7() {
   }

   public static i7 d() {
      return a;
   }

   public void z(String var1) {
      boolean var2;
      label44: {
         var2 = iq.Mk;
         String var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               this.B = i7.v.F;
               if (!var2) {
                  break label44;
               }
            }

            var10000 = a(27519, -24078);
         }

         String var10001 = var1;
         if (!var2) {
            if (var10000.equalsIgnoreCase(var1)) {
               this.B = i7.v.Y;
               if (!var2) {
                  break label44;
               }
            }

            var10000 = a(27498, 24924);
            var10001 = var1;
         }

         if (var10000.equalsIgnoreCase(var10001)) {
            this.B = i7.v.o;
            if (!var2) {
               break label44;
            }
         }

         this.B = i7.v.F;
      }

      i7 var3 = this;
      if (!var2) {
         if (this.B != i7.v.F) {
            return;
         }

         var3 = this;
      }

      var3.T = false;
   }

   public void R() {
      boolean var1 = iq.Mk;

      label22: {
         this.B = switch (this.B) {
            case F -> i7.v.Y;
            case Y -> i7.v.o;
            case o -> i7.v.F;
         };
         if (!var1) {
            if (this.B != i7.v.F) {
               break label22;
            }

            hh.Q(a(27499, 12034), a(27516, 3683));
         }

         if (!var1) {
            return;
         }
      }

      hh.Q(a(27499, 12034), "Target " + this.B.S);
   }

   public String n() {
      boolean var1 = iq.Mk;
      i7 var10000 = this;
      if (!var1) {
         if (this.B == null) {
            return a(27492, 9263);
         }

         var10000 = this;
      }

      return var10000.B.S;
   }

   public String D() {
      boolean var1 = iq.Mk;
      i7 var10000 = this;
      if (!var1) {
         if (this.B == null) {
            return a(27514, -31745);
         }

         var10000 = this;
      }

      return var10000.B.l;
   }

   public void m() {
      this.T = true;
   }

   public boolean P() {
      return this.T;
   }

   public void X() {
      this.T = false;
   }

   public boolean c() {
      return com.larpclient.loader.features.q3.i.j().k();
   }

   public boolean I(Player var1) {
      boolean var2 = iq.Mk;
      Player var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      ItemStack var3 = var10000.getMainHandItem();
      ItemStack var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.isEmpty();
      if (var2) {
         return var5;
      }

      if (!var5) {
         if (var2) {
            return var3 != null;
         }

         if (var3.is(Items.FILLED_MAP)) {
            return var3.getComponents().get(DataComponents.MAP_ID) != null;
         }
      }

      return false;
   }

   public void w() {
      boolean var1;
      LocalPlayer var6;
      label22: {
         boolean var10000 = iq.Mk;
         Minecraft var2 = Minecraft.getInstance();
         var1 = var10000;
         Minecraft var5 = var2;
         if (!var1) {
            if (var2 == null) {
               var6 = null;
               break label22;
            }

            var5 = var2;
         }

         var6 = var5.player;
      }

      LocalPlayer var3 = var6;
      Object var7 = this;
      if (!var1) {
         if (!this.I(var3)) {
            hh.Q(a(27499, 12034), a(27495, 12639));
            return;
         }

         var7 = var3.getMainHandItem().getComponents().get(DataComponents.MAP_ID);
      }

      MapId var4 = (MapId)var7;
      com.larpclient.loader.features.q3.i.j().Y(var4.id());
      this.T = false;
      hh.Q(
         a(27499, 12034),
         "X map set to map #" + var4.id() + " - frames holding this map are the LOSE target, any other item (elytra, block, ...) is the WIN target"
      );
   }

   public void j() {
      com.larpclient.loader.features.q3.i.j().Y(-1);
      this.T = false;
      hh.Q(a(27493, 39), a(27510, -26754));
   }

   private static boolean r(ItemFrame var0) {
      boolean var1 = iq.Mk;
      ItemFrame var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.getItem() == null) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.getItem().isEmpty();
      return var1 ? var2 : !var2;
   }

   private static boolean L(ItemFrame var0) {
      boolean var1 = iq.Mk;
      boolean var10000 = r(var0);
      if (!var1) {
         label25:
         if (var10000) {
            Object var2 = var0;
            if (!var1) {
               if (!var0.getItem().is(Items.FILLED_MAP)) {
                  break label25;
               }

               var2 = var0.getItem().getComponents().get(DataComponents.MAP_ID);
            }

            return var2 != null;
         }

         var10000 = false;
      }

      return var10000;
   }

   private static boolean k(ItemFrame var0) {
      boolean var1 = iq.Mk;
      int var10000 = (((L(var0) ? 1 : 0) != 0) ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = com.larpclient.loader.features.q3.i.j().N();
      }

      int var2 = var10000;
      var10000 = var2;
      if (!var1) {
         if (var2 < 0) {
            return false;
         }

         var10000 = ((MapId)var0.getItem().getComponents().get(DataComponents.MAP_ID)).id();
      }

      if (!var1) {
         var10000 = var10000 == var2 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private static boolean c(ItemFrame var0) {
      boolean var1 = iq.Mk;
      ItemFrame var10000 = var0;
      if (!var1) {
         if (!r(var0)) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = k(var10000);
      if (!var1) {
         var2 = !var2;
      }

      return var2;
   }

   public boolean a(Minecraft var1, BlockPos var2) {
      boolean var3 = iq.Mk;
      boolean var10000 = this.n;
      if (!var3) {
         if (this.n && this.B != i7.v.F) {
            Minecraft var7 = var1;
            if (!var3) {
               if (var1 == null) {
                  return false;
               }

               var7 = var1;
            }

            if (!var3) {
               if (var7.player == null) {
                  return false;
               }

               var7 = var1;
            }

            if (var7.level != null && var2 != null) {
               BlockState var4 = var1.level.getBlockState(var2);
               var10000 = var4.getBlock() instanceof LeverBlock;
               if (!var3) {
                  if (var10000) {
                     BlockPos var5 = i3.G().W(kt.e);
                     if (!var3 && var5 == null) {
                        return false;
                     }

                     Object var9 = var2;
                     if (!var3) {
                        if (J(var2, var5) > 4.0) {
                           return false;
                        }

                        var9 = var4.getValue(BlockStateProperties.POWERED);
                     }

                     boolean var10 = (Boolean)var9;
                     if (!var3) {
                        var10 = !var10;
                     }

                     boolean var6 = var10;
                     this.m(var1, var2, var4);
                     var10 = var6;
                     if (!var3) {
                        if (var6) {
                           this.b(var1, var5);
                        }

                        var10 = true;
                     }

                     return var10;
                  }

                  var10000 = false;
               }

               return var10000;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public boolean d(BlockPos var1) {
      return com.larpclient.loader.features.q3.i.j().U(var1);
   }

   public void s(Minecraft var1, BlockPos var2) {
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.level != null && var2 != null) {
         BlockState var4 = var1.level.getBlockState(var2);
         if (!var3) {
            if (!(var4.getBlock() instanceof NoteBlock)) {
               return;
            }

            com.larpclient.loader.features.q3.i.j().b(var2);
            hh.Q(a(27499, 12034), "Bound noteblock at " + var2.toShortString());
         }
      }
   }

   public void l() {
      com.larpclient.loader.features.q3.i.j().b(null);
   }

   public boolean K(Minecraft var1, BlockPos var2) {
      boolean var3 = iq.Mk;
      boolean var10000 = this.n;
      if (!var3) {
         if (this.n && this.B != i7.v.F) {
            Minecraft var8 = var1;
            if (!var3) {
               if (var1 == null) {
                  return false;
               }

               var8 = var1;
            }

            if (!var3) {
               if (var8.player == null) {
                  return false;
               }

               var8 = var1;
            }

            if (var8.level != null && var2 != null) {
               var10000 = this.d(var2);
               if (!var3) {
                  if (var10000) {
                     BlockState var4 = var1.level.getBlockState(var2);
                     var10000 = var4.getBlock() instanceof NoteBlock;
                     if (!var3) {
                        if (var10000) {
                           BlockPos var5 = i3.G().W(kt.e);
                           if (var5 == null) {
                              return false;
                           }

                           ClientLevel var11 = this.S;
                           if (!var3) {
                              if (this.S != var1.level) {
                                 this.O();
                              }

                              var11 = var1.level;
                           }

                           long var6 = var11.getGameTime();
                           if (!var3) {
                              if (var6 < this.P) {
                                 return true;
                              }

                              this.P = var6 + 4L;
                              this.h(var1, var4, var2);
                              this.e(var1, var2);
                              this.S = var1.level;
                              this.E.add(new com.larpclient.loader.features.q3.i7.u(var5.immutable(), this.B, var1.level.getGameTime() + 6L));
                           }

                           return true;
                        }

                        var10000 = false;
                     }

                     return var10000;
                  }

                  var10000 = false;
               }

               return var10000;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   private void h(Minecraft var1, BlockState var2, BlockPos var3) {
      boolean var4 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var4) {
         if (var1.level == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.player != null) {
         NoteBlockInstrument var5;
         float var7;
         label32: {
            label31: {
               var5 = (NoteBlockInstrument)var2.getValue(NoteBlock.INSTRUMENT);
               int var6 = (Integer)var2.getValue(NoteBlock.NOTE);
               if (!var4) {
                  if (!var5.isTunable()) {
                     break label31;
                  }

                  var1.level.addParticle(ParticleTypes.NOTE, var3.getX() + 0.5, var3.getY() + 1.2, var3.getZ() + 0.5, var6 / 24.0, 0.0, 0.0);
               }

               var7 = NoteBlock.getPitchFromNote(var6);
               if (!var4) {
                  break label32;
               }
            }

            var7 = 1.0F;
         }

         NoteBlockInstrument var9 = var5;
         if (!var4) {
            if (var5.hasCustomSound()) {
               return;
            }

            var9 = var5;
         }

         Holder var8 = var9.getSoundEvent();
         var1.level.playSound(var1.player, var3, (SoundEvent)var8.value(), SoundSource.RECORDS, 3.0F, var7);
      }
   }

   private void e(Minecraft param1, BlockPos param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 003: aload 0
      // 004: aload 1
      // 005: invokevirtual com/larpclient/loader/features/q3/i7.H (Lnet/minecraft/client/Minecraft;)V
      // 008: istore 3
      // 009: aload 2
      // 00a: invokevirtual net/minecraft/core/BlockPos.below ()Lnet/minecraft/core/BlockPos;
      // 00d: astore 4
      // 00f: aload 1
      // 010: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 013: aload 4
      // 015: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 018: astore 5
      // 01a: aload 5
      // 01c: iload 3
      // 01d: ifne 02b
      // 020: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 023: instanceof net/minecraft/world/level/block/ObserverBlock
      // 026: ifeq 03b
      // 029: aload 5
      // 02b: iload 3
      // 02c: ifne 051
      // 02f: getstatic net/minecraft/world/level/block/ObserverBlock.FACING Lnet/minecraft/world/level/block/state/properties/EnumProperty;
      // 032: invokevirtual net/minecraft/world/level/block/state/BlockState.getValue (Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/lang/Comparable;
      // 035: getstatic net/minecraft/core/Direction.UP Lnet/minecraft/core/Direction;
      // 038: if_acmpeq 03c
      // 03b: return
      // 03c: aload 0
      // 03d: aload 1
      // 03e: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 041: putfield com/larpclient/loader/features/q3/i7.o Lnet/minecraft/client/multiplayer/ClientLevel;
      // 044: aload 0
      // 045: getfield com/larpclient/loader/features/q3/i7.i Ljava/util/Map;
      // 048: aload 4
      // 04a: aload 5
      // 04c: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 051: pop
      // 052: new java/util/ArrayDeque
      // 055: dup
      // 056: invokespecial java/util/ArrayDeque.<init> ()V
      // 059: astore 6
      // 05b: aload 4
      // 05d: invokevirtual net/minecraft/core/BlockPos.below ()Lnet/minecraft/core/BlockPos;
      // 060: astore 7
      // 062: aload 6
      // 064: aload 7
      // 066: invokevirtual java/util/ArrayDeque.add (Ljava/lang/Object;)Z
      // 069: pop
      // 06a: invokestatic net/minecraft/core/Direction.values ()[Lnet/minecraft/core/Direction;
      // 06d: astore 8
      // 06f: aload 8
      // 071: arraylength
      // 072: istore 9
      // 074: bipush 0
      // 075: istore 10
      // 077: iload 10
      // 079: iload 9
      // 07b: if_icmpge 09d
      // 07e: aload 8
      // 080: iload 10
      // 082: aaload
      // 083: astore 11
      // 085: aload 6
      // 087: iload 3
      // 088: ifne 09f
      // 08b: aload 7
      // 08d: aload 11
      // 08f: invokevirtual net/minecraft/core/BlockPos.relative (Lnet/minecraft/core/Direction;)Lnet/minecraft/core/BlockPos;
      // 092: invokevirtual java/util/ArrayDeque.add (Ljava/lang/Object;)Z
      // 095: pop
      // 096: iload 3
      // 097: iinc 10 1
      // 09a: ifeq 077
      // 09d: aload 6
      // 09f: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 0a2: ifne 14d
      // 0a5: aload 0
      // 0a6: iload 3
      // 0a7: ifne 14e
      // 0aa: iload 3
      // 0ab: ifne 14e
      // 0ae: getfield com/larpclient/loader/features/q3/i7.i Ljava/util/Map;
      // 0b1: invokeinterface java/util/Map.size ()I 1
      // 0b6: bipush 32
      // 0b8: if_icmpge 14d
      // 0bb: aload 6
      // 0bd: invokevirtual java/util/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 0c0: checkcast net/minecraft/core/BlockPos
      // 0c3: astore 8
      // 0c5: aload 0
      // 0c6: iload 3
      // 0c7: ifne 0d8
      // 0ca: getfield com/larpclient/loader/features/q3/i7.i Ljava/util/Map;
      // 0cd: aload 8
      // 0cf: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 0d4: ifne 09d
      // 0d7: aload 0
      // 0d8: pop
      // 0d9: aload 8
      // 0db: aload 4
      // 0dd: invokestatic com/larpclient/loader/features/q3/i7.J (Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;)D
      // 0e0: ldc2_w 256.0
      // 0e3: dcmpl
      // 0e4: ifle 0ea
      // 0e7: goto 09d
      // 0ea: aload 1
      // 0eb: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 0ee: aload 8
      // 0f0: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 0f3: astore 9
      // 0f5: iload 3
      // 0f6: aload 9
      // 0f8: invokestatic com/larpclient/loader/features/q3/i7.a (Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/level/block/state/BlockState;
      // 0fb: astore 10
      // 0fd: ifne 116
      // 100: aload 10
      // 102: ifnonnull 108
      // 105: goto 09d
      // 108: aload 0
      // 109: getfield com/larpclient/loader/features/q3/i7.i Ljava/util/Map;
      // 10c: aload 8
      // 10e: aload 9
      // 110: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 115: pop
      // 116: invokestatic net/minecraft/core/Direction.values ()[Lnet/minecraft/core/Direction;
      // 119: astore 11
      // 11b: aload 11
      // 11d: arraylength
      // 11e: istore 12
      // 120: bipush 0
      // 121: istore 13
      // 123: iload 13
      // 125: iload 12
      // 127: if_icmpge 149
      // 12a: aload 11
      // 12c: iload 13
      // 12e: aaload
      // 12f: astore 14
      // 131: iload 3
      // 132: aload 6
      // 134: aload 8
      // 136: aload 14
      // 138: invokevirtual net/minecraft/core/BlockPos.relative (Lnet/minecraft/core/Direction;)Lnet/minecraft/core/BlockPos;
      // 13b: invokevirtual java/util/ArrayDeque.add (Ljava/lang/Object;)Z
      // 13e: pop
      // 13f: ifne 09d
      // 142: iinc 13 1
      // 145: iload 3
      // 146: ifeq 123
      // 149: iload 3
      // 14a: ifeq 09d
      // 14d: aload 0
      // 14e: getfield com/larpclient/loader/features/q3/i7.i Ljava/util/Map;
      // 151: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 156: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 15b: astore 8
      // 15d: aload 8
      // 15f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 164: ifeq 1d0
      // 167: aload 8
      // 169: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 16e: checkcast java/util/Map$Entry
      // 171: astore 9
      // 173: iload 3
      // 174: ifne 1df
      // 177: aload 9
      // 179: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 17e: checkcast net/minecraft/world/level/block/state/BlockState
      // 181: iload 3
      // 182: ifne 1b2
      // 185: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 188: instanceof net/minecraft/world/level/block/ObserverBlock
      // 18b: ifeq 1a8
      // 18e: aload 9
      // 190: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 195: checkcast net/minecraft/world/level/block/state/BlockState
      // 198: getstatic net/minecraft/world/level/block/state/properties/BlockStateProperties.POWERED Lnet/minecraft/world/level/block/state/properties/BooleanProperty;
      // 19b: bipush 1
      // 19c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 19f: invokevirtual net/minecraft/world/level/block/state/BlockState.setValue (Lnet/minecraft/world/level/block/state/properties/Property;Ljava/lang/Comparable;)Ljava/lang/Object;
      // 1a2: checkcast net/minecraft/world/level/block/state/BlockState
      // 1a5: goto 1b5
      // 1a8: aload 9
      // 1aa: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 1af: checkcast net/minecraft/world/level/block/state/BlockState
      // 1b2: invokestatic com/larpclient/loader/features/q3/i7.a (Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/level/block/state/BlockState;
      // 1b5: astore 10
      // 1b7: iload 3
      // 1b8: aload 1
      // 1b9: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 1bc: aload 9
      // 1be: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 1c3: checkcast net/minecraft/core/BlockPos
      // 1c6: aload 10
      // 1c8: bipush 2
      // 1c9: invokevirtual net/minecraft/client/multiplayer/ClientLevel.setBlock (Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z
      // 1cc: pop
      // 1cd: ifeq 15d
      // 1d0: aload 0
      // 1d1: aload 1
      // 1d2: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 1d5: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getGameTime ()J
      // 1d8: ldc2_w 4
      // 1db: ladd
      // 1dc: putfield com/larpclient/loader/features/q3/i7.s J
      // 1df: return
   }

   static BlockState a(BlockState var0) {
      boolean var1;
      BlockState var2;
      label32: {
         var1 = iq.Mk;
         Block var10000 = var0.getBlock();
         if (!var1) {
            if (var10000 instanceof RedstoneWireBlock) {
               return (BlockState)var0.setValue(RedstoneWireBlock.POWER, 15);
            }

            var2 = var0;
            if (var1) {
               break label32;
            }

            var10000 = var0.getBlock();
         }

         if (var10000 instanceof RepeaterBlock) {
            return (BlockState)var0.setValue(BlockStateProperties.POWERED, true);
         }

         var2 = var0;
      }

      if (!var1) {
         if (!(var2.getBlock() instanceof RedstoneLampBlock)) {
            return null;
         }

         var2 = (BlockState)var0.setValue(BlockStateProperties.LIT, true);
      }

      return var2;
   }

   private void H(Minecraft var1) {
      BlockState var7 = null;
      label70: {
         boolean var2 = iq.Mk;
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label70;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.level == null) {
               break label70;
            }

            var10000 = var1;
         }

         if (var10000.level == this.o) {
            for (Entry var4 : this.i.entrySet()) {
               if (var2) {
                  return;
               }

               label52: {
                  Object var6 = var4.getValue();
                  if (!var2) {
                     if (((BlockState)var6).getBlock() instanceof ObserverBlock) {
                        var7 = (BlockState)((BlockState)var4.getValue()).setValue(BlockStateProperties.POWERED, true);
                        break label52;
                     }

                     var6 = var4.getValue();
                  }

                  var7 = a((BlockState)var6);
               }

               label46: {
                  label72: {
                     BlockState var5 = var7;
                     BlockState var8 = var5;
                     if (!var2) {
                        if (var5 == null) {
                           break label46;
                        }

                        var10000 = var1;
                        if (var2) {
                           break label72;
                        }

                        var8 = var1.level.getBlockState((BlockPos)var4.getKey());
                     }

                     if (!var8.equals(var5)) {
                        break label46;
                     }

                     var10000 = var1;
                  }

                  var10000.level.setBlock((BlockPos)var4.getKey(), (BlockState)var4.getValue(), 2);
               }

               if (var2) {
                  break;
               }
            }
         }
      }

      this.i.clear();
      this.o = null;
      this.s = -1L;
   }

   private static AABB p(Vec3 var0) {
      return new AABB(var0.x - 64.0, var0.y - 64.0, var0.z - 64.0, var0.x + 64.0, var0.y + 64.0, var0.z + 64.0);
   }

   private Vec3 V(ItemFrame var1) {
      AABB var2 = var1.getBoundingBox();
      double var3 = 0.2;
      double var5 = Math.max(0.0, var2.getXsize() - 2.0 * var3);
      double var7 = Math.max(0.0, var2.getYsize() - 2.0 * var3);
      double var9 = Math.max(0.0, var2.getZsize() - 2.0 * var3);
      return new Vec3(
         var2.minX + var3 + this.g.nextDouble() * var5, var2.minY + var3 + this.g.nextDouble() * var7, var2.minZ + var3 + this.g.nextDouble() * var9
      );
   }

   public void L(Minecraft var1) {
      int var11 = 0;
      i7 var10 = null;
      boolean var2 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var2) {
         rl.m(var1);
         if (this.S != var1.level) {
            this.O();
            this.S = var1.level;
         }

         var10000 = var1;
      }

      if (var10000.level != null) {
         label93: {
            label94: {
               var10 = this;
               if (!var2) {
                  if (this.s >= 0L) {
                     long var13;
                     var11 = (var13 = var1.level.getGameTime() - this.s) == 0L ? 0 : (var13 < 0L ? -1 : 1);
                     if (var2) {
                        break label94;
                     }

                     if (var11 >= 0) {
                        this.H(var1);
                     }
                  }

                  var10 = this;
               }

               if (var2) {
                  break label93;
               }

               var11 = (var10.n ? 1 : 0);
            }

            if (var11 == 0) {
               this.T = false;
               this.W(var1);
            }

            var10 = this;
         }

         Iterator var3 = var10.E.iterator();

         while (true) {
            if (var3.hasNext()) {
               if (var2) {
                  break;
               }

               label69: {
                  com.larpclient.loader.features.q3.i7.u var4 = (com.larpclient.loader.features.q3.i7.u)var3.next();
                  if (!var2) {
                     if (var1.level.getGameTime() < (long)(var4.due() ? 1 : 0)) {
                        break label69;
                     }

                     var3.remove();
                  }

                  this.M(var1, var4.dispenser(), var4.target());
               }

               if (!var2) {
                  continue;
               }
            }

            if (!this.j.isEmpty()) {
               long var9 = var1.level.getGameTime();
               long var5 = var9 - this.D;
               if (!var2) {
                  if (var5 <= 0L) {
                     break;
                  }

                  this.D = var9;
               }

               long var7 = 0L;

               while (var7 < var5) {
                  i7 var12 = this;
                  if (!var2) {
                     if (this.j.isEmpty()) {
                        return;
                     }

                     var12 = this;
                  }

                  var12.d(var1);
                  var7++;
                  if (var2) {
                     return;
                  }
               }
            }
            break;
         }
      }
   }

   private void d(Minecraft var1) {
      double var20 = 0;
      o var23 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      Iterator var3 = this.j.iterator();
      boolean var2 = (var10000 != 0);

      while (var3.hasNext()) {
         o var4 = (o)var3.next();
         o var17 = var4;
         if (!var2) {
            if (var4.e == null) {
               this.J(var1, var4);
               var3.remove();
               if (!var2) {
                  continue;
               }
            }

            var17 = var4;
         }

         if (!var2) {
            if (var17.M > 0) {
               o var18 = var4;
               if (!var2) {
                  if (var4.A >= var4.M) {
                     var4.E = var4.h;
                     var4.e.discard();
                     var4.e = null;
                     var3.remove();
                     this.J(var1, var4);
                     if (!var2) {
                        continue;
                     }
                  }

                  var18 = var4;
               }

               Vec3 var5;
               int var6;
               double var7;
               label101: {
                  var5 = var18.h;
                  var4.A = a(var4.A, var4.M);
                  var6 = Math.min((int)var4.A, var4.M - 1);
                  var7 = var4.A - var6;
                  var10000 = var6;
                  if (!var2) {
                     if (var6 != 0) {
                        var20 = var4.N[var6 - 1];
                        break label101;
                     }

                     var10000 = 3;
                  }

                  var20 = new double[var10000];
               }

               double[] var9 = var20;
               double[] var10 = var4.N[var6];
               var4.h = new Vec3(
                  var4.i.x + var9[0] + (var10[0] - var9[0]) * var7,
                  var4.i.y + var9[1] + (var10[1] - var9[1]) * var7,
                  var4.i.z + var9[2] + (var10[2] - var9[2]) * var7
               );
               var4.t = var4.h.x - var5.x;
               var4.X = var4.h.y - var5.y;
               var4.L = var4.h.z - var5.z;
               double var11 = Math.sqrt(var4.t * var4.t + var4.L * var4.L);
               float var13 = (float)Math.toDegrees(Math.atan2(var4.t, var4.L));
               float var14 = (float)Math.toDegrees(Math.atan2(var4.X, Math.max(var11, 1.0E-4)));
               var4.T = U(var4.T, var13);
               var4.b = U(var4.b, var14);
               var4.e.setYRot(var4.T);
               var4.e.setXRot(var4.b);
               var4.e.setPos(var4.h.x, var4.h.y, var4.h.z);
               var4.l++;
               double var24;
               var10000 = (var24 = var4.A - var4.M) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
               label95:
               if (!var2) {
                  label86:
                  if (var10000 < 0) {
                     label115: {
                        Vec3 var22 = var4.P;
                        if (!var2) {
                           if (var4.P == null) {
                              break label115;
                           }

                           var22 = var5;
                        }

                        double var25;
                        var10000 = (var25 = U(var22, var4.h, var4.P) - 0.5) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
                        if (var2) {
                           break label95;
                        }

                        if (var10000 <= 0) {
                           break label86;
                        }
                     }

                     var10000 = 0;
                     break label95;
                  }

                  var10000 = 1;
               }

               int var15 = var10000;
               if (!var2) {
                  if (var15 == 0) {
                     continue;
                  }

                  var4.E = var4.h;
                  var4.e.discard();
                  var4.e = null;
                  var3.remove();
                  this.J(var1, var4);
               }

               if (!var2) {
                  continue;
               }
            }

            var4.l++;
            var4.t *= 0.99;
            var4.X = var4.X * 0.99 - 0.05;
            var4.L *= 0.99;
            var4.h = var4.h.add(var4.t, var4.X, var4.L);
            var17 = var4;
         }

         label76: {
            double var16 = Math.sqrt(var17.t * var4.t + var4.L * var4.L);
            var23 = var4;
            label75:
            if (!var2) {
               var4.e.setYRot((float)Math.toDegrees(Math.atan2(var4.t, var4.L)));
               var4.e.setXRot((float)Math.toDegrees(Math.atan2(var4.X, Math.max(var16, 1.0E-4))));
               var4.e.setPos(var4.h.x, var4.h.y, var4.h.z);
               if (var4.l < 120) {
                  var23 = var4;
                  if (!var2) {
                     if (var4.P == null) {
                        break label76;
                     }

                     var23 = var4;
                  }

                  if (var2) {
                     break label75;
                  }

                  if (!(U(var23.h.subtract(var4.t, var4.X, var4.L), var4.h, var4.P) <= 0.5)) {
                     break label76;
                  }
               }

               var4.E = new Vec3(var4.h.x, var4.h.y, var4.h.z);
               var4.e.discard();
               var23 = var4;
            }

            var23.e = null;
            var3.remove();
            this.J(var1, var4);
         }

         if (var2) {
            break;
         }
      }
   }

   static double a(double var0, int var2) {
      return Math.min(var0 + 0.85, var2);
   }

   private void b(Minecraft var1, BlockPos var2) {
      this.M(var1, var2, this.B);
   }

   private void M(Minecraft var1, BlockPos var2, i7.v var3) {
      boolean var4;
      ArrayList var5;
      ArrayList var6;
      Vec3 var7;
      byte var10;
      ArrayList var32;
      label198: {
         label197: {
            label201: {
               this.S = var1.level;
               var5 = new ArrayList();
               var6 = new ArrayList();
               var7 = new Vec3(var2.getX() + 0.5, var2.getY() + 0.5, var2.getZ() + 0.5);
               boolean var10000 = iq.Mk;
               AABB var8 = p(var7);
               var4 = var10000;
               i var9 = com.larpclient.loader.features.q3.i.j();
               var10 = var9.k();
               hh.y("Arrow beginShot: dispenser " + var2 + ", target " + var3.S + ", xMapSet=" + var10 + ", xMapId=" + var9.N() + ", serverKey=" + var9.Q());
               Minecraft var29 = var1;
               if (!var4) {
                  if (var1.level == null) {
                     break label201;
                  }

                  var29 = var1;
               }

               for (ItemFrame var12 : var29.level.getEntitiesOfClass(ItemFrame.class, var8, var0 -> {
                  boolean var1x = iq.Mk;
                  ItemFrame var10000x = var0;
                  if (!var1x) {
                     if (var0.isRemoved()) {
                        return false;
                     }

                     var10000x = var0;
                  }

                  boolean var2x = S(var10000x);
                  return var1x ? var2x : var2x;
               })) {
                  if (var4) {
                     break label197;
                  }

                  double var38;
                  int var30 = (var38 = var12.distanceToSqr(var7) - 4096.0) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                  if (!var4) {
                     if (var30 > 0) {
                        continue;
                     }

                     var30 = var10;
                  }

                  int var13;
                  String var14;
                  label186: {
                     if (!var4) {
                        if (var30 != 0) {
                           ItemFrame var31 = var12;
                           if (!var4) {
                              if (k(var12)) {
                                 var13 = 0;
                                 var14 = a(27513, -14387);
                                 if (!var4) {
                                    break label186;
                                 }
                              }

                              var31 = var12;
                           }

                           if (!var4) {
                              if (r(var31)) {
                                 var13 = 1;
                                 var14 = a(27512, -19581);
                                 if (!var4) {
                                    break label186;
                                 }
                              }

                              var31 = var12;
                           }

                           hh.y("Arrow frame " + var31.blockPosition() + " skipped (empty)");
                           if (!var4) {
                              continue;
                           }
                        }

                        var30 = (r(var12) ? 1 : 0);
                     }

                     int var15 = var30;
                     var13 = var15;
                     var14 = "filled=" + var15;
                  }

                  hh.y(
                     "Arrow frame "
                        + var12.blockPosition()
                        + " id="
                        + var12.getId()
                        + " dist="
                        + String.format(a(27515, 13454), Math.sqrt(var12.distanceToSqr(var7)))
                        + " "
                        + var14
                        + " -> "
                        + (var13 != 0 ? a(27494, 5772) : a(27518, -5998))
                  );
                  label168:
                  if (!var4) {
                     if (var13 != 0) {
                        var5.add(var12);
                        if (!var4) {
                           break label168;
                        }
                     }

                     var6.add(var12);
                  }

                  if (var4) {
                     break;
                  }
               }
            }

            if (var3 == i7.v.Y) {
               var32 = var5;
               break label198;
            }
         }

         var32 = var6;
      }

      ArrayList var18 = var32;
      var32 = var18;
      if (!var4) {
         if (var18.isEmpty()) {
            hh.Q(
               a(27499, 12034),
               "No "
                  + var3.S
                  + " frames found near the dispenser ("
                  + var5.size()
                  + (var10 != 0 ? a(27489, -512) : a(27505, -32396))
                  + ", "
                  + var6.size()
                  + (var10 != 0 ? a(27491, 25924) : a(27506, 22532))
                  + ")"
            );
            return;
         }

         var32 = new ArrayList();
      }

      ArrayList var19 = var32;
      Iterator var20 = this.j.iterator();

      while (true) {
         if (var20.hasNext()) {
            o var22 = (o)var20.next();
            var32 = var19;
            if (var4) {
               break;
            }

            var19.add(var22.k);
            if (!var4) {
               continue;
            }
         }

         var32 = new ArrayList();
         break;
      }

      ArrayList var21 = var32;
      Iterator var23 = var18.iterator();

      while (true) {
         if (var23.hasNext()) {
            ItemFrame var25 = (ItemFrame)var23.next();
            if (var4) {
               break;
            }

            label134: {
               var32 = var19;
               ItemFrame var10001 = var25;
               if (!var4) {
                  if (var19.contains(var25.getId())) {
                     hh.y("Arrow frame " + var25.getId() + " already targeted, not re-firing");
                     if (!var4) {
                        break label134;
                     }
                  }

                  var32 = var21;
                  var10001 = var25;
               }

               var32.add(var10001);
            }

            if (!var4) {
               continue;
            }
         }

         var32 = var21;
         if (!var4) {
            if (var21.isEmpty()) {
               hh.Q(a(27499, 12034), "Every reachable " + var3.S + " frame already has an arrow in flight; skipping this flick");
               return;
            }

            var32 = var21;
         }

         var18 = var32;
         break;
      }

      int var24 = 0;
      if (var1.level != null) {
         double var26 = 64.0;
         AABB var17 = new AABB(var7.x - var26, var7.y - var26, var7.z - var26, var7.x + var26, var7.y + var26, var7.z + var26);
         var24 = var1.level.getEntitiesOfClass(ItemFrame.class, var17, var0 -> {
            boolean var1x = iq.Mk;
            ItemFrame var10000x = var0;
            if (!var1x) {
               if (var0.isRemoved()) {
                  return false;
               }

               var10000x = var0;
            }

            boolean var2x = S(var10000x);
            return var1x ? var2x : var2x;
         }).size();
      }

      hh.Q(
         a(27499, 12034),
         "Scan found "
            + var5.size()
            + (var10 != 0 ? a(27490, 4590) : a(27509, 21269))
            + " and "
            + var6.size()
            + (var10 != 0 ? a(27511, -379) : a(27507, 19326))
            + " frames in range ("
            + (var5.size() + var6.size())
            + " total; "
            + var24
            + " item frames within 64 blocks); target is "
            + var3.S
      );
      Vec3 var27 = R(var1.level, var2);
      ItemFrame var16 = (ItemFrame)var18.get(this.g.nextInt(var18.size()));
      o var28 = new o();
      var28.k = var16.getId();
      var28.h = var27;
      var28.P = this.V(var16);
      if (!var4) {
         var28.i = var28.h;
         if (var1.level != null) {
            label116: {
               o var37 = var28;
               if (!var4) {
                  var28.e = (Arrow)EntityTypes.ARROW.create(var1.level, EntitySpawnReason.COMMAND);
                  if (var28.e == null) {
                     break label116;
                  }

                  var28.e.setId(this.K--);
                  var28.e.setNoGravity(true);
                  var28.e.setNoPhysics(true);
                  var37 = var28;
               }

               var37.e.setPos(var28.h.x, var28.h.y, var28.h.z);
               this.Q(var28);
               var1.level.addEntity(var28.e);
            }

            var1.level.playSound(null, var28.h.x, var28.h.y, var28.h.z, SoundEvents.ARROW_SHOOT, SoundSource.NEUTRAL, 1.0F, 0.4F + this.g.nextFloat() * 1.2F);
         }

         this.j.add(var28);
         if (var4) {
            return;
         }

         this.n(var1, var2);
      }

      if (var1.level != null) {
         this.D = var1.level.getGameTime();
      }

      hh.Q(a(27499, 12034), "Firing at " + var3.S + " frame " + var28.k);
   }

   private void Q(o var1) {
      boolean var2 = iq.Mk;
      o var10000 = var1;
      if (!var2) {
         if (var1.P == null) {
            return;
         }

         var10000 = var1;
      }

      var10000.i = var1.h;
      double var3 = 11.7 + this.g.nextDouble() * 0.8000000000000007;
      var10000 = var1;
      if (!var2) {
         var1.Y = var3;
         if (this.v(var1)) {
            var1.A = 0.0;
            this.k(var1, var1.D[0][0], var1.D[0][1], var1.D[0][2]);
            hh.y(
               "Arrow trajectory targetCrest="
                  + String.format(a(27504, 2509), var1.Y)
                  + " speed="
                  + String.format(a(27508, 26292), var1.o)
                  + " pitch="
                  + String.format(a(27504, 2509), var1.r)
                  + "deg crest="
                  + String.format(a(27504, 2509), var1.B)
                  + " ticks="
                  + var1.M
                  + " to "
                  + var1.P
            );
            if (!var2) {
               return;
            }
         }

         var10000 = var1;
      }

      Vec3 var5 = var10000.P.subtract(var1.h).normalize();
      var1.t = var5.x * 1.1;
      var1.X = var5.y * 1.1;
      var1.L = var5.z * 1.1;
      this.k(var1, var1.t, var1.X, var1.L);
      hh.y("Arrow trajectory FAILED -> straight shot from " + var1.h + " to " + var1.P);
   }

   private void k(o var1, double var2, double var4, double var6) {
      boolean var10000 = iq.Mk;
      double var9 = Math.sqrt(var2 * var2 + var6 * var6);
      float var11 = (float)Math.toDegrees(Math.atan2(var2, var6));
      boolean var8 = var10000;
      float var12 = (float)Math.toDegrees(Math.atan2(var4, var9));
      o var13 = var1;
      if (!var8) {
         var1.T = var11;
         var1.b = var12;
         if (var1.e == null) {
            return;
         }

         var1.e.setYRot(var11);
         var1.e.setXRot(var12);
         var1.e.yRotO = var11;
         var13 = var1;
      }

      var13.e.xRotO = var12;
   }

   private boolean v(o var1) {
      com.larpclient.loader.features.q3.i7.n.p var11 = null;
      double var3 = var1.P.x - var1.h.x;
      boolean var2 = iq.Mk;
      double var5 = var1.P.y - var1.h.y;
      double var7 = var1.P.z - var1.h.z;
      double var9 = Math.sqrt(var3 * var3 + var7 * var7);
      double var10000 = var9;
      if (!var2) {
         if (var9 < 0.001) {
            return false;
         }

         var10000 = var3;
      }

      com.larpclient.loader.features.q3.i7.n.p var11 = ((com.larpclient.loader.features.q3.i7.n)null).x(var10000, var5, var7, var1.Y);
      if (!var2) {
         if (var11 == null) {
            return false;
         }

         var1.N = var11.S;
         var1.D = var11.u;
         var1.M = var11.J;
         var1.r = var11.w;
         var1.o = var11.B;
         var1.x = 0.0;
         var1.B = var11.F;
         var1.J = var11.J;
         var1.t = var11.V;
         var1.X = var11.E;
         var1.L = var11.s;
      }

      return true;
   }

   private static double U(Vec3 var0, Vec3 var1, Vec3 var2) {
      boolean var10000 = iq.Mk;
      Vec3 var4 = var1.subtract(var0);
      Vec3 var5 = var2.subtract(var0);
      boolean var3 = var10000;
      double var6 = var4.dot(var4);
      double var11 = var6;
      if (!var3) {
         var11 = var6 > 1.0E-9 ? var5.dot(var4) / var6 : 0.0;
      }

      double var8 = var11;
      var8 = Math.max(0.0, Math.min(1.0, var8));
      return var2.distanceTo(var0.add(var4.scale(var8)));
   }

   private static float U(float var0, float var1) {
      float var2 = ((var1 - var0) % 360.0F + 540.0F) % 360.0F - 180.0F;
      return var0 + var2 * 0.2F;
   }

   private void J(Minecraft var1, o var2) {
      ItemFrame var11 = null;
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.level != null) {
         label46: {
            o var8 = var2;
            if (!var3) {
               if (var2.E != null) {
                  var9 = var2.E;
                  break label46;
               }

               var8 = var2;
            }

            var9 = var8.h;
         }

         Vec3 var4;
         label40: {
            label56: {
               var4 = var9;
               Entity var5 = var1.level.getEntity(var2.k);
               Entity var10 = var5;
               if (!var3) {
                  if (!(var5 instanceof ItemFrame)) {
                     break label56;
                  }

                  var10 = var5;
               }

               ItemFrame var7 = (ItemFrame)var10;
               var11 = var7;
               if (var3) {
                  break label40;
               }

               if (!var7.isRemoved()) {
                  var11 = var7;
                  break label40;
               }
            }

            var11 = null;
         }

         ItemFrame var6 = var11;
         if (!var3) {
            if (var6 == null) {
               hh.Q(a(27499, 12034), a(27488, 7082));
               return;
            }

            hh.y(
               "Arrow landing target: id="
                  + var6.getId()
                  + " at "
                  + var6.blockPosition()
                  + " (arrow landed at "
                  + String.format(a(27517, -14085), var4.x, var4.y, var4.z)
                  + ")"
            );
            this.g(var1, var6, var4);
            rl.m(var1, var6);
            hh.Q(a(27499, 12034), "Visual hit: item popped from frame " + var6.getId());
         }
      }
   }

   private void g(Minecraft var1, ItemFrame var2, Vec3 var3) {
      boolean var4 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var4) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.level != null && var2 != null) {
         Vec3 var6 = var3;
         if (!var4) {
            var6 = var3 != null ? var3 : var2.getBoundingBox().getCenter();
         }

         Vec3 var5 = var6;
         var10000 = var1;
         if (!var4) {
            if (var1.getSoundManager() == null) {
               return;
            }

            var10000 = var1;
         }

         var10000.getSoundManager()
            .play(
               new SimpleSoundInstance(
                  SoundEvents.ARROW_HIT.location(),
                  SoundSource.NEUTRAL,
                  2.0F,
                  0.8F + this.g.nextFloat() * 0.4F,
                  RandomSource.create(),
                  false,
                  0,
                  Attenuation.NONE,
                  var5.x,
                  var5.y,
                  var5.z,
                  false
               )
            );
      }
   }

   private boolean t(ItemFrame var1) {
      boolean var2 = iq.Mk;
      if (var1 == null) {
         return false;
      }

      boolean var10000 = com.larpclient.loader.features.q3.i.j().k();
      if (!var2) {
         if (var10000) {
            return this.B == i7.v.Y ? c(var1) : k(var1);
         }

         var10000 = r(var1);
      }

      boolean var3 = var10000;
      if (this.B == i7.v.Y) {
         var10000 = var3;
      } else {
         var10000 = var3;
         if (!var2) {
            var10000 = !var3;
         }
      }

      return var10000;
   }

   private void m(Minecraft var1, BlockPos var2, BlockState var3) {

      boolean var10000 = iq.Mk;
      this.H = var2.immutable();
      boolean var4 = var10000;
      BlockState var6 = this.t;
      if (!var4) {
         if (this.t == null) {
            this.t = var3;
         }

         var6 = var3;
      }

      var10000 = (Boolean)var6.getValue(BlockStateProperties.POWERED);
      if (!var4) {
         var10000 = !var10000;
      }

      boolean var5 = var10000;
      Minecraft var8 = var1;
      if (!var4) {
         if (var1.level != null) {
            var1.level.setBlockAndUpdate(var2, (BlockState)var3.setValue(BlockStateProperties.POWERED, var5));
         }

         var8 = var1;
      }

      if (!var4) {
         if (var8.player == null) {
            return;
         }

         var8 = var1;
      }

      var8.player.playSound(SoundEvents.LEVER_CLICK, 0.3F, var5 ? 0.6F : 0.5F);
   }

   private void W(Minecraft var1) {
      boolean var2 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.level != null) {
         i7 var3 = this;
         if (!var2) {
            if (this.H == null) {
               return;
            }

            var3 = this;
         }

         if (!var2) {
            if (var3.t != null) {
               var1.level.setBlockAndUpdate(this.H, this.t);
            }

            this.H = null;
            var3 = this;
         }

         var3.t = null;
      }
   }

   public void O() {
      boolean var10000 = iq.Mk;
      this.T = false;
      boolean var1 = var10000;
      this.H(Minecraft.getInstance());
      Iterator var2 = this.j.iterator();

      while (true) {
         if (var2.hasNext()) {
            o var3 = (o)var2.next();
            if (var1) {
               break;
            }

            label21: {
               o var5 = var3;
               if (!var1) {
                  if (var3.e == null) {
                     break label21;
                  }

                  var5 = var3;
               }

               var5.e.discard();
            }

            if (!var1) {
               continue;
            }
         }

         this.j.clear();
         this.E.clear();
         this.P = -1L;
         this.D = -1L;
         break;
      }

      Minecraft var4 = Minecraft.getInstance();
      this.W(var4);
   }

   public void n(Minecraft var1, BlockPos var2) {

      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.level != null && var2 != null) {
         String var4 = i3.G().E(var1, var2);
         int[] var5 = this.m.get(var4);
         if (!var3) {
            if (var5 != null) {
               ArrayList var6 = new ArrayList();
               int var7 = 0;

               while (true) {
                  if (var7 < var5.length) {
                     if (var3) {
                        break;
                     }

                     if (!var3 && var5[var7] > 0) {
                        var6.add(var7);
                     }

                     var7++;
                     if (!var3) {
                        continue;
                     }
                  }

                  Object var9 = var6;
                  if (!var3) {
                     if (var6.isEmpty()) {
                        return;
                     }

                     var9 = var6.get(this.g.nextInt(var6.size()));
                  }

                  var7 = (Integer)var9;
                  var5[var7] = Math.max(0, var5[var7] - 1);
                  break;
               }

               return;
            }

            this.F.merge(var4, 1, Integer::sum);
         }
      }
   }

   public void P(Minecraft var1, DispenserMenu var2) {


      int var23 = 0;
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.level != null && var2 != null) {
         this.N = 0;
         this.I = 0;
         int[] var4 = new int[9];
         boolean var5 = false;
         Iterator var6 = var2.slots.iterator();

         while (true) {
            if (var6.hasNext()) {
               Slot var7 = (Slot)var6.next();
               if (var3) {
                  break;
               }

               Slot var18 = var7;
               if (!var3) {
                  if (var7.container instanceof Inventory) {
                     continue;
                  }

                  var18 = var7;
               }

               if (!var3) {
                  if (var18.getContainerSlot() < 0) {
                     continue;
                  }

                  var18 = var7;
               }

               if (!var3) {
                  if (var18.getContainerSlot() > 8) {
                     continue;
                  }

                  var18 = var7;
               }

               if (!var3) {
                  if (!var18.hasItem()) {
                     continue;
                  }

                  var18 = var7;
               }

               ItemStack var8 = var18.getItem();
               if (!var3) {
                  if (!P(var8)) {
                     continue;
                  }

                  var4[var7.getContainerSlot()] = var8.getCount();
                  var5 = true;
               }

               if (!var3) {
                  continue;
               }
            }

            if (!var5) {
               return;
            }
            break;
         }

         String var13 = i3.G().E();
         int[] var19 = (int[])var13;
         if (!var3) {
            if (var13 == null) {
               return;
            }

            var19 = this.Q.get(var13);
         }

         int[] var14;
         int[] var15;
         label151: {
            var14 = var19;
            this.Q.put(var13, var4);
            var15 = this.m.get(var13);
            if (!var3) {
               if (var15 != null) {
                  break label151;
               }

               var15 = (int[])var4.clone();
            }

            this.m.put(var13, var15);
         }

         int var9 = 0;

         while (true) {
            if (var9 < var15.length) {
               var19 = var4;
               if (var3) {
                  break;
               }

               label194: {
                  if (!var3) {
                     if (var4[var9] == 0) {
                        var15[var9] = 0;
                        if (!var3) {
                           break label194;
                        }
                     }

                     var19 = var14;
                  }

                  label137: {
                     label136: {
                        if (!var3) {
                           if (var19 != null) {
                              var19 = var14;
                              if (var3) {
                                 break label137;
                              }

                              if (var14[var9] != 0) {
                                 break label136;
                              }
                           }

                           var19 = var15;
                        }

                        ((Object[])var19)[var9] = var4[var9];
                        if (!var3) {
                           break label194;
                        }
                     }

                     var19 = var15;
                  }

                  var19[var9] = Math.min(var15[var9], var4[var9]);
               }

               var9++;
               if (!var3) {
                  continue;
               }
            }

            var19 = this.F.remove(var13);
            break;
         }

         label117: {
            Integer var16 = (Integer)var19;
            Integer var22 = var16;
            if (!var3) {
               if (var16 == null) {
                  var23 = 0;
                  break label117;
               }

               var22 = var16;
            }

            var23 = var22;
         }

         int var10 = var23;

         while (var10 > 0) {
            ArrayList var11 = new ArrayList();
            int var12 = 0;

            while (true) {
               if (var12 < var15.length) {
                  if (var3) {
                     break;
                  }

                  if (!var3 && var15[var12] > 0) {
                     var11.add(var12);
                  }

                  var12++;
                  if (!var3) {
                     continue;
                  }
               }

               Object var24 = var11;
               if (!var3) {
                  if (var11.isEmpty()) {
                     return;
                  }

                  var24 = var11.get(this.g.nextInt(var11.size()));
               }

               var12 = (Integer)var24;
               var15[var12] = Math.max(0, var15[var12] - 1);
               var10--;
               break;
            }

            if (var3) {
               break;
            }
         }
      }
   }

   public void H(String var1, int var2, ItemStack var3) {
      boolean var4 = iq.Mk;
      if (var1 != null) {
         int var15;
         label92: {
            this.c = null;
            this.k = null;
            ItemStack var10000 = var3;
            if (!var4) {
               if (!P(var3)) {
                  var15 = 0;
                  break label92;
               }

               var10000 = var3;
            }

            var15 = var10000.getCount();
         }

         int var5;
         var5 = var15;
         var15 = var2;
         label83:
         if (!var4) {
            if (var2 >= 0) {
               var15 = var2;
               if (var4) {
                  break label83;
               }

               if (var2 <= 8) {
                  int[] var6 = this.Q.get(var1);
                  int[] var7 = this.m.get(var1);
                  int[] var17 = var6;
                  if (!var4) {
                     if (var6 == null) {
                        return;
                     }

                     var17 = var7;
                  }

                  if (!var4) {
                     if (var17 == null) {
                        return;
                     }

                     var17 = var6;
                  }

                  int var8 = var17[var2];
                  int var9 = var7[var2];
                  int var10 = this.G(var8, var9, var5);
                  var6[var2] = var5;
                  var7[var2] = var10;
                  if (!var4) {
                     return;
                  }
               }
            }

            var15 = var2;
         }

         if (!var4) {
            if (var15 < 9) {
               return;
            }

            var15 = var2;
         }

         if (!var4) {
            if (var15 > 44) {
               return;
            }

            var15 = var2;
         }

         if (!var4) {
            var15 = var15 >= 36 ? var2 - 36 : var2;
         }

         int var11 = var15;
         var15 = var11;
         if (!var4) {
            if (var11 < 0) {
               return;
            }

            var15 = var11;
         }

         if (!var4) {
            if (var15 >= 36) {
               return;
            }

            var15 = this.e[var11];
         }

         int var12 = var15;
         int var13 = this.Z[var11];
         int var14 = this.G(var12, var13, var5);
         this.e[var11] = var5;
         this.Z[var11] = var14;
      }
   }

   public void l(int var1, ItemStack var2) {
      ItemStack var7 = null;
      boolean var3 = iq.Mk;
      int var10000 = var1;
      if (!var3) {
         if (var1 < 0) {
            return;
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000 >= 36) {
            return;
         }

         this.c = null;
         this.k = null;
         var10000 = this.Z[var1];
      }

      label42: {
         label55: {
            label40:
            if (!var3) {
               if (var10000 == 0) {
                  var10000 = this.e[var1];
                  if (var3) {
                     break label40;
                  }

                  if (var10000 == 0) {
                     var10000 = this.N;
                     if (var3) {
                        break label40;
                     }

                     if (this.N == 0) {
                        return;
                     }
                  }
               }

               var7 = var2;
               if (var3) {
                  break label55;
               }

               var10000 = (P(var2) ? 1 : 0);
            }

            if (var10000 == 0) {
               var10000 = 0;
               break label42;
            }

            var7 = var2;
         }

         var10000 = var7.getCount();
      }

      int var4 = var10000;
      int var5 = this.e[var1];
      int var6 = this.Z[var1];
      this.e[var1] = var4;
      this.Z[var1] = this.G(var5, var6, var4);
   }

   private int G(int var1, int var2, int var3) {
      boolean var4 = iq.Mk;
      int var10000 = var3;
      if (!var4) {
         if (var3 <= 0) {
            var10000 = var1;
            if (!var4) {
               if (var1 > 0) {
                  if (var4) {
                     return var2;
                  }

                  if (var2 > 0) {
                     this.N += var1;
                     this.I = this.I + Math.max(0, var1 - var2);
                  }
               }

               var10000 = 0;
            }

            return var10000;
         }

         var10000 = var1;
      }

      if (!var4) {
         if (var10000 == var3) {
            return Math.min(var2, var3);
         }

         var10000 = var3;
      }

      if (!var4) {
         if (var10000 > var1) {
            int var9 = var3 - var1;
            int var10 = var9;
            var10000 = this.N;
            if (!var4) {
               if (this.N > 0) {
                  int var7 = Math.min(var9, this.N);
                  int var8 = Math.round((float)((long)this.I * var7 / Math.max(1, this.N)));
                  var10 = var9 - var8;
                  this.N -= var7;
                  this.I = Math.max(0, this.I - var8);
               }

               var10000 = Math.min(var2 + Math.max(0, var10), var3);
            }

            return var10000;
         }

         var10000 = var1 - var3;
      }

      int var5 = var10000;
      int var6 = Math.round((float)((long)var2 * var5 / Math.max(1, var1)));
      this.N += var5;
      this.I = this.I + Math.max(0, var5 - Math.min(var6, var5));
      return Math.max(0, var2 - var6);
   }

   public ItemStack T(Minecraft var1, int var2, ItemStack var3) {
      boolean var4 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var4) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var10000.level != null) {
         ItemStack var9 = var3;
         if (!var4) {
            if (var3 == null) {
               return null;
            }

            var9 = var3;
         }

         int var10 = (var9.isEmpty() ? 1 : 0);
         if (!var4) {
            if (var10 != 0) {
               return null;
            }

            var10 = var2;
         }

         if (!var4) {
            if (var10 < 0) {
               return null;
            }

            var10 = var2;
         }

         if (var10 <= 8) {
            i3 var5 = i3.G();
            String var6 = var5.E();
            int[] var11 = (int[])var6;
            if (!var4) {
               if (var6 == null) {
                  return null;
               }

               var11 = this.m.get(var6);
            }

            int[] var7 = var11;
            var11 = var7;
            if (!var4) {
               if (var7 == null) {
                  return null;
               }

               var11 = var7;
            }

            int var8 = Math.min(var11[var2], var3.getCount());
            int var13 = var8;
            if (!var4) {
               if (var8 == var3.getCount()) {
                  return null;
               }

               var13 = var8;
            }

            return var13 <= 0 ? ItemStack.EMPTY : var3.copyWithCount(var8);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public ItemStack Q(int var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      ItemStack var10000 = var2;
      if (!var3) {
         if (var2 == null) {
            return null;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000.isEmpty()) {
            return null;
         }

         var10000 = var2;
      }

      int var5 = (P(var10000) ? 1 : 0);
      if (!var3) {
         if (var5 == 0) {
            return null;
         }

         var5 = var1;
      }

      if (!var3) {
         if (var5 < 0) {
            return null;
         }

         var5 = var1;
      }

      if (!var3) {
         if (var5 >= 36) {
            return null;
         }

         var5 = this.Z[var1];
      }

      int var4 = var5;
      int var6 = var4;
      if (!var3) {
         if (var4 <= 0) {
            return null;
         }

         var6 = var4;
      }

      return var6 < var2.getCount() ? var2.copyWithCount(var4) : null;
   }

   public ItemStack B(ItemStack var1) {
      int var6 = 0;
      i7 var5 = null;
      boolean var2 = iq.Mk;
      ItemStack var10000 = var1;
      if (!var2) {
         if (var1 != null) {
            if (var2) {
               return var1;
            }

            label53:
            if (!var1.isEmpty()) {
               label100: {
                  label101: {
                     label102: {
                        var10000 = var1;
                        if (!var2) {
                           if (!P(var1)) {
                              break label53;
                           }

                           var5 = this;
                           if (var2) {
                              break label102;
                           }

                           var10000 = this.k;
                        }

                        if (var10000 != null) {
                           var5 = this;
                           if (var2) {
                              break label102;
                           }

                           if (!this.k.isEmpty()) {
                              var5 = this;
                              if (var2) {
                                 break label102;
                              }

                              if (this.c != null) {
                                 var6 = (var1.is(this.c.getItem()) ? 1 : 0);
                                 if (var2) {
                                    break label101;
                                 }

                                 if (var6 != 0) {
                                    var6 = var1.getCount();
                                    if (var2) {
                                       break label101;
                                    }

                                    if (var6 == this.c.getCount()) {
                                       return this.k.copy();
                                    }
                                 }
                              }
                           }
                        }

                        var5 = this;
                     }

                     if (var2) {
                        break label100;
                     }

                     var6 = var5.N;
                  }

                  if (var6 <= 0) {
                     return var1;
                  }

                  var5 = this;
               }

               int var7 = var5.I;
               if (!var2) {
                  if (var5.I <= 0) {
                     return var1;
                  }

                  var7 = var1.getCount() - this.I;
               }

               int var3 = var7;
               int var8 = var3;
               if (!var2) {
                  if (var3 >= var1.getCount()) {
                     return var1;
                  }

                  var8 = var3;
               }

               if (var8 <= 0) {
                  return ItemStack.EMPTY;
               }

               return var1.copyWithCount(var3);
            }
         }

         var10000 = var1;
      }

      return var10000;
   }

   public void f(ItemStack var1, ItemStack var2) {
      i7 var4 = null;
      label30: {
         boolean var3 = iq.Mk;
         ItemStack var10000 = var1;
         if (!var3) {
            if (var1 == null) {
               break label30;
            }

            var10000 = var1;
         }

         if (!var10000.isEmpty()) {
            ItemStack var10001;
            var4 = this;
            var10001 = var1;
            label23:
            if (!var3) {
               this.c = var1;
               var4 = this;
               if (var2 != null) {
                  var10001 = var2;
                  if (var3) {
                     break label23;
                  }

                  if (!var2.isEmpty()) {
                     var10001 = var2;
                     break label23;
                  }
               }

               var10001 = var1;
            }

            var4.k = var10001;
            return;
         }
      }

      this.c = null;
      this.k = null;
   }

   public boolean L() {
      boolean var1 = iq.Mk;
      i7 var10000 = this;
      if (!var1) {
         if (!this.n) {
            return false;
         }

         var10000 = this;
      }

      return var10000.B != i7.v.F;
   }

   private static boolean P(ItemStack var0) {
      boolean var1 = iq.Mk;
      boolean var10000 = var0.is(Items.ARROW);
      if (!var1) {
         if (!var10000) {
            var10000 = var0.is(Items.SPECTRAL_ARROW);
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0.is(Items.TIPPED_ARROW);
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private static double J(BlockPos var0, BlockPos var1) {
      int var2 = var0.getX() - var1.getX();
      int var3 = var0.getY() - var1.getY();
      int var4 = var0.getZ() - var1.getZ();
      return var2 * var2 + var3 * var3 + var4 * var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum v {
      F,
      Y,
      o;

      public final String S;
      public final String l;

      v(String var3, String var4) {
         this.S = var3;
         this.l = var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      v() { this("", ""); }
}

   public static class o { public o(Object... args) {} 
    public static net.minecraft.world.phys.Vec3 h = null;

    public static int A = 0;

    public static int M = 0;

    public static double N = 0;

    public static double t = 0;

    public static double L = 0;

    public static float X = 0;

    public static net.minecraft.world.phys.Vec3 P = null;

    public static double Y = 0;

    public static int x = 0;

    public static double E = 0;

    public static net.minecraft.world.entity.Entity k = null;
}

   public static class u { public u(Object... args) {} 
    public static boolean due(Object... args) { return false; }

    public static <T> T dispenser(Object... args) { return null; }

    public static <T> T target(Object... args) { return null; }
}

public static class n { public record p(double x,double y,double z) {} public static p x(Object... args) { return new p(0,0,0); } }
}
