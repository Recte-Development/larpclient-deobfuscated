package com.larpclient.loader.features.q3;

import com.larpclient.loader.features.q3.rc.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapId;

public final class r_ {
   private static  rm r;
   private static Map<String, Map<Integer, Integer>> C;
   private static Map<Integer, ItemStack> Z;
   private static Map<rm.j, Entity> O;
   private static Map<rm.q, com.larpclient.loader.features.q3.r_.m> j;
   private static ClientLevel s;
   private static long t;
   private static Map<Integer, com.larpclient.loader.features.q3.rc.z> N;
   private static Map<Integer, ItemStack> l;
   private static boolean e;
   private static int V;
   private static int f;
   private static boolean v;
   private static  String[] a;
   private static  String[] b;

   private static Map<Integer, com.larpclient.loader.features.q3.rc.z> K() {
      boolean var0 = iq.Mk;
      Minecraft var1 = Minecraft.getInstance();
      if (!var0) {
         label74:
         if (var1.player != null) {
            byte var10000 = (byte)((byte)(r.b.isEmpty() ? 1 : 0) ? 1 : 0);
            if (!var0) {
               if (var10000 != 0) {
                  break label74;
               }

               var10000 = 36;
            }

            int[] var2 = new int[var10000];
            int[] var3 = new int[36];
            int var4 = 0;

            while (var4 < 36) {
               ItemStack var5 = var1.player.getInventory().getItem(var4);
               var2[var4] = e(var5);
               var3[var4] = var5.getCount();
               var4++;
               if (var0) {
                  break;
               }
            }

            ArrayList var7 = new ArrayList();

            for (rm.q var6 : r.b) {
               label82: {
                  rm.q var10 = var6;
                  if (!var0) {
                     if (var6.G == null) {
                        break label82;
                     }

                     var10 = var6;
                  }

                  if (!var0) {
                     if (!var10.G.kind().equals("inventory")) {
                        break label82;
                     }

                     var10 = var6;
                  }

                  if (!var0 && var10.G.slot() < 36) {
                     var7.add(new v(var6.G.slot(), var6.X, var6.t, 1));
                  }
               }

               if (var0) {
                  break;
               }
            }

            Map var9 = rc.K(var2, var3, var7, N);
            Map var11 = var9;
            if (!var0) {
               if (!var9.equals(N)) {
                  N = var9;
                  l.clear();
                  var9.forEach((var1x, var2x) -> {
                     boolean var3x = iq.Mk;
                     if (!var3x) {
                        if (var2x.count() != 0) {
                           ItemStack var4x = var1.player.getInventory().getItem(((v)var2x.portions().getFirst()).source()).copyWithCount(var2x.count());
                           var4x.set(DataComponents.MAP_ID, new MapId(var2x.shown()));
                           l.put(var1x, var4x);
                           return;
                        }

                        l.put(var1x, ItemStack.EMPTY);
                     }
                  });
               }

               var11 = N;
            }

            return var11;
         }

         N = Map.of();
         l.clear();
      }

      return N;
   }

   public static int H(int var0) {
      boolean var1 = iq.Mk;
      int var10000 = (((v ? 1 : 0) != 0) ? 1 : 0);
      if (!var1) {
         if (v) {
            return var0;
         }

         V = var0;
         var10000 = var0;
      }

      f = var10000;
      com.larpclient.loader.features.q3.rc.z var2 = K().get(var0);
      Object var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return var0;
         }

         var4 = var2;
      }

      if (!var1) {
         if (var4.portions().isEmpty()) {
            return var0;
         }

         var4 = var2.portions().getFirst();
      }

      v var3 = (v)var4;
      if (!var1) {
         if (var3.source() >= 9) {
            return var0;
         }

         f = var3.source();
         r.G(e(var3.source()), var2.shown());
      }

      return var3.source();
   }

   public static int k() {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = (var10000 != 0);
      Minecraft var8 = var1;
      if (!var0) {
         if (var1.player == null) {
            return -1;
         }

         var8 = var1;
      }

      int var2 = var8.player.getInventory().getSelectedSlot();
      var10000 = (((in.L().isSwapActive() ? 1 : 0) != 0) ? 1 : 0);
      if (!var0) {
         label153:
         if (var10000 == 0) {
            var10000 = (((ih.s().E() ? 1 : 0) != 0) ? 1 : 0);
            if (!var0) {
               if (var10000 != 0) {
                  break label153;
               }

               var10000 = V;
            }

            label142: {
               label141:
               if (!var0) {
                  if (var10000 >= 0) {
                     var10000 = V;
                     if (var0) {
                        break label141;
                     }

                     if (V < 9) {
                        var10000 = var2;
                        if (var0) {
                           break label141;
                        }

                        if (var2 == f) {
                           break label142;
                        }
                     }
                  }

                  V = var2;
                  var10000 = var2;
               }

               f = var10000;
            }

            label129: {
               label162: {
                  com.larpclient.loader.features.q3.rc.z var3 = K().get(V);
                  Object var11 = var3;
                  if (!var0) {
                     if (var3 == null) {
                        break label162;
                     }

                     var11 = var3;
                  }

                  if (!var0) {
                     if (var11.portions().isEmpty()) {
                        break label162;
                     }

                     var11 = var3.portions().getFirst();
                  }

                  var10000 = ((v)var11).source();
                  break label129;
               }

               var10000 = V;
            }

            int var4 = var10000;
            var10000 = var4;
            if (!var0) {
               if (var4 < 9) {
                  if (var0) {
                     return var4;
                  }

                  if (var4 != var2) {
                     v = true;

                     try {
                        var1.player.getInventory().setSelectedSlot(var4);
                        f = var4;
                     } finally {
                        v = false;
                     }
                  }
               }

               var10000 = V;
            }

            return var10000;
         }

         var10000 = var2;
      }

      return var10000;
   }

   public static boolean l() {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      com.larpclient.loader.features.q3.rc.z var1 = K().get(k());
      boolean var0 = (var10000 != 0);
      com.larpclient.loader.features.q3.rc.z var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return true;
         }

         var2 = var1;
      }

      var10000 = var2.count();
      return (boolean)(var0 ? (var10000 != 0) : var10000 > 0);
   }

   public static boolean o(boolean var0) {
      boolean var1 = iq.Mk;
      int var10000 = (((l() ? 1 : 0) != 0) ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            com.larpclient.loader.features.q3.rc.z var2 = K().get(k());
            Minecraft var3 = Minecraft.getInstance();
            var10000 = (((var0 ? 1 : 0) != 0) ? 1 : 0);
            if (!var1) {
               label30:
               if (var0 != false) {
                  com.larpclient.loader.features.q3.rc.z var5 = var2;
                  if (!var1) {
                     if (var2 == null) {
                        break label30;
                     }

                     var5 = var2;
                  }

                  var10000 = var5.portions().size();
                  if (!var1) {
                     if (var10000 != 1) {
                        return false;
                     }

                     var10000 = var2.count();
                  }

                  if (var1) {
                     return (var10000 != 0);
                  }

                  if (var10000 != var3.player.getMainHandItem().getCount()) {
                     return false;
                  }
               }

               var10000 = (byte)1;
            }

            return (var10000 != 0);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public static boolean h(int var0) {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      com.larpclient.loader.features.q3.rc.z var2 = K().get(var0);
      boolean var1 = (var10000 != 0);
      com.larpclient.loader.features.q3.rc.z var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.portions().size();
      return (boolean)(var1 ? (var10000 != 0) : var10000 > 1);
   }

   public static void P() {
      boolean var10000 = iq.Mk;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Object var3 = var1;
      if (!var0) {
         if (var1.player == null) {
            return;
         }

         var3 = K().get(k());
      }

      com.larpclient.loader.features.q3.rc.z var2 = (com.larpclient.loader.features.q3.rc.z)var3;
      if (var2 != null) {
         r.G(e(var1.player.getInventory().getSelectedSlot()), var2.shown());
      }
   }

   private static int Y(int var0) {
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;

      for (Slot var4 : var2.player.containerMenu.slots) {
         label37: {
            Slot var5 = var4;
            if (!var1) {
               if (var4.container != var2.player.getInventory()) {
                  break label37;
               }

               var5 = var4;
            }

            if (var1) {
               return var5.index;
            }

            if (var5.getContainerSlot() == var0) {
               return var4.index;
            }
         }

         if (var1) {
            break;
         }
      }

      return -1;
   }

   private static void h(int var0, int var1, ContainerInput var2) {
      Minecraft var3 = Minecraft.getInstance();
      var3.gameMode.handleContainerInput(var3.player.containerMenu.containerId, var0, var1, var2, var3.player);
      K$V();
   }

   private static void E(v var0, int var1) {
      rm.q var16 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      int var4 = Y(var0.source());
      boolean var2 = (var10000 != 0);
      int var5 = var3.player.getInventory().getItem(var0.source()).getCount();
      r.G(e(var0.source()), var0.shown());
      h(var4, 0, ContainerInput.PICKUP);
      int var6 = var1;

      while (var6 < var5) {
         int var7 = e(var3.player.containerMenu.getCarried());
         long var8 = r.b.stream().filter(var0x -> P$rmj().equals(var0x.G)).count();
         var10000 = var3.player.containerMenu.getCarried().getCount();
         if (!var2) {
            var10000 = var10000 > var8 ? var7 : var0.shown();
         }

         label61: {
            int var10 = var10000;
            var10000 = var10;
            if (!var2) {
               if (var10 == var0.shown()) {
                  for (rm.q var12 : r.b) {
                     if (var2) {
                        break label61;
                     }

                     label54: {
                        label71: {
                           var10000 = (P$rmj().equals(var12.G) ? 1 : 0);
                           if (!var2) {
                              if (var10000 == 0) {
                                 break label54;
                              }

                              var16 = var12;
                              if (var2) {
                                 break label71;
                              }

                              var10000 = var12.t;
                           }

                           if (var10000 == var0.shown()) {
                              break label54;
                           }

                           var16 = var12;
                        }

                        var10 = var16.t;
                        if (!var2) {
                           break;
                        }
                     }

                     if (var2) {
                        break;
                     }
                  }
               }

               r.G(P(), var10);
               var10000 = var4;
            }

            h(var10000, 1, ContainerInput.PICKUP);
            var6++;
         }

         if (var2) {
            break;
         }
      }
   }

   public static void O(Minecraft param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 003: istore 1
      // 004: aload 0
      // 005: iload 1
      // 006: ifne 010
      // 009: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 00c: ifnull 083
      // 00f: aload 0
      // 010: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // 013: ifnull 083
      // 016: getstatic com/larpclient/loader/features/q3/r_.r Lcom/larpclient/loader/features/q3/rm;
      // 019: getfield com/larpclient/loader/features/q3/rm.b Ljava/util/List;
      // 01c: invokeinterface java/util/List.isEmpty ()Z 1
      // 021: iload 1
      // 022: ifne 02b
      // 025: ifne 083
      // 028: getstatic com/larpclient/loader/features/q3/r_.e Z
      // 02b: iload 1
      // 02c: ifne 03c
      // 02f: ifne 083
      // 032: invokestatic com/larpclient/loader/features/q3/in.L ()Lcom/larpclient/loader/features/q3/in;
      // 035: iload 1
      // 036: ifne 042
      // 039: invokevirtual com/larpclient/loader/features/q3/in.isSwapActive ()Z
      // 03c: ifne 083
      // 03f: invokestatic com/larpclient/loader/features/q3/in.L ()Lcom/larpclient/loader/features/q3/in;
      // 042: invokevirtual com/larpclient/loader/features/q3/in.blocksUserInteraction ()Z
      // 045: iload 1
      // 046: ifne 052
      // 049: ifne 083
      // 04c: invokestatic com/larpclient/loader/features/q3/ik.K ()Lcom/larpclient/loader/features/q3/ik;
      // 04f: invokevirtual com/larpclient/loader/features/q3/ik.B ()Z
      // 052: iload 1
      // 053: ifne 05f
      // 056: ifne 083
      // 059: invokestatic com/larpclient/loader/features/q3/n.y ()Lcom/larpclient/loader/features/q3/n;
      // 05c: invokevirtual com/larpclient/loader/features/q3/n.l ()Z
      // 05f: iload 1
      // 060: ifne 06c
      // 063: ifne 083
      // 066: invokestatic com/larpclient/loader/features/q3/in.L ()Lcom/larpclient/loader/features/q3/in;
      // 069: invokevirtual com/larpclient/loader/features/q3/in.isSwapFreezingPassThrough ()Z
      // 06c: iload 1
      // 06d: ifne 080
      // 070: ifne 083
      // 073: aload 0
      // 074: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 077: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 07a: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 07d: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 080: ifne 084
      // 083: return
      // 084: invokestatic com/larpclient/loader/features/q3/r_.K ()V
      // 087: getstatic com/larpclient/loader/features/q3/r_.r Lcom/larpclient/loader/features/q3/rm;
      // 08a: getfield com/larpclient/loader/features/q3/rm.b Ljava/util/List;
      // 08d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 092: astore 2
      // 093: aload 2
      // 094: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 099: ifeq 20b
      // 09c: aload 2
      // 09d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a2: checkcast com/larpclient/loader/features/q3/rm$q
      // 0a5: astore 3
      // 0a6: aload 3
      // 0a7: iload 1
      // 0a8: ifne 0b2
      // 0ab: getfield com/larpclient/loader/features/q3/rm$q.G Lcom/larpclient/loader/features/q3/rm$j;
      // 0ae: ifnull 093
      // 0b1: aload 3
      // 0b2: iload 1
      // 0b3: ifne 0cc
      // 0b6: getfield com/larpclient/loader/features/q3/rm$q.G Lcom/larpclient/loader/features/q3/rm$j;
      // 0b9: invokevirtual com/larpclient/loader/features/q3/rm$j.kind ()Ljava/lang/String;
      // 0bc: sipush 8456
      // 0bf: sipush 7906
      // 0c2: invokestatic com/larpclient/loader/features/q3/r_.a (II)Ljava/lang/String;
      // 0c5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c8: ifeq 093
      // 0cb: aload 3
      // 0cc: getfield com/larpclient/loader/features/q3/rm$q.G Lcom/larpclient/loader/features/q3/rm$j;
      // 0cf: iload 1
      // 0d0: ifne 0e2
      // 0d3: invokevirtual com/larpclient/loader/features/q3/rm$j.slot ()I
      // 0d6: bipush 36
      // 0d8: if_icmplt 0de
      // 0db: goto 093
      // 0de: aload 3
      // 0df: getfield com/larpclient/loader/features/q3/rm$q.G Lcom/larpclient/loader/features/q3/rm$j;
      // 0e2: invokevirtual com/larpclient/loader/features/q3/rm$j.slot ()I
      // 0e5: istore 4
      // 0e7: aload 3
      // 0e8: getfield com/larpclient/loader/features/q3/rm$q.X I
      // 0eb: istore 5
      // 0ed: aload 3
      // 0ee: getfield com/larpclient/loader/features/q3/rm$q.t I
      // 0f1: istore 6
      // 0f3: aload 0
      // 0f4: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0f7: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 0fa: iload 4
      // 0fc: invokevirtual net/minecraft/world/entity/player/Inventory.getItem (I)Lnet/minecraft/world/item/ItemStack;
      // 0ff: astore 7
      // 101: aload 7
      // 103: invokestatic com/larpclient/loader/features/q3/r_.e (Lnet/minecraft/world/item/ItemStack;)I
      // 106: iload 1
      // 107: ifne 133
      // 10a: iload 5
      // 10c: if_icmpeq 112
      // 10f: goto 093
      // 112: getstatic com/larpclient/loader/features/q3/r_.r Lcom/larpclient/loader/features/q3/rm;
      // 115: getfield com/larpclient/loader/features/q3/rm.b Ljava/util/List;
      // 118: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 11d: iload 4
      // 11f: iload 5
      // 121: iload 6
      // 123: invokedynamic test (III)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, com/larpclient/loader/features/q3/r_.S (IIILcom/larpclient/loader/features/q3/rm$q;)Z, (Lcom/larpclient/loader/features/q3/rm$q;)Z ]
      // 128: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 12d: invokeinterface java/util/stream/Stream.count ()J 1
      // 132: l2i
      // 133: istore 8
      // 135: iload 8
      // 137: iload 1
      // 138: ifne 147
      // 13b: aload 7
      // 13d: invokevirtual net/minecraft/world/item/ItemStack.getCount ()I
      // 140: if_icmplt 146
      // 143: goto 093
      // 146: bipush -1
      // 147: istore 9
      // 149: bipush 0
      // 14a: istore 10
      // 14c: iload 10
      // 14e: bipush 36
      // 150: if_icmpge 188
      // 153: aload 0
      // 154: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 157: iload 1
      // 158: ifne 1de
      // 15b: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 15e: iload 10
      // 160: invokevirtual net/minecraft/world/entity/player/Inventory.getItem (I)Lnet/minecraft/world/item/ItemStack;
      // 163: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 166: iload 1
      // 167: ifne 176
      // 16a: ifeq 181
      // 16d: iload 10
      // 16f: iload 1
      // 170: ifne 17b
      // 173: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 176: iflt 181
      // 179: iload 10
      // 17b: istore 9
      // 17d: iload 1
      // 17e: ifeq 188
      // 181: iinc 10 1
      // 184: iload 1
      // 185: ifeq 14c
      // 188: iload 9
      // 18a: iload 1
      // 18b: ifne 19a
      // 18e: iflt 19d
      // 191: iload 4
      // 193: iload 1
      // 194: ifne 1af
      // 197: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 19a: ifge 19e
      // 19d: return
      // 19e: bipush 1
      // 19f: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 1a2: iload 4
      // 1a4: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 1a7: bipush 0
      // 1a8: getstatic net/minecraft/world/inventory/ContainerInput.PICKUP Lnet/minecraft/world/inventory/ContainerInput;
      // 1ab: invokestatic com/larpclient/loader/features/q3/r_.h (IILnet/minecraft/world/inventory/ContainerInput;)V
      // 1ae: bipush 0
      // 1af: istore 10
      // 1b1: iload 10
      // 1b3: iload 8
      // 1b5: if_icmpge 1da
      // 1b8: getstatic com/larpclient/loader/features/q3/r_.r Lcom/larpclient/loader/features/q3/rm;
      // 1bb: invokestatic com/larpclient/loader/features/q3/r_.P ()Lcom/larpclient/loader/features/q3/rm$j;
      // 1be: iload 6
      // 1c0: invokevirtual com/larpclient/loader/features/q3/rm.G (Lcom/larpclient/loader/features/q3/rm$j;I)V
      // 1c3: iload 9
      // 1c5: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 1c8: bipush 1
      // 1c9: getstatic net/minecraft/world/inventory/ContainerInput.PICKUP Lnet/minecraft/world/inventory/ContainerInput;
      // 1cc: iload 1
      // 1cd: ifne 1f7
      // 1d0: invokestatic com/larpclient/loader/features/q3/r_.h (IILnet/minecraft/world/inventory/ContainerInput;)V
      // 1d3: iload 1
      // 1d4: iinc 10 1
      // 1d7: ifeq 1b1
      // 1da: aload 0
      // 1db: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 1de: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 1e1: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 1e4: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 1e7: iload 1
      // 1e8: ifne 1fb
      // 1eb: ifne 1fa
      // 1ee: iload 4
      // 1f0: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 1f3: bipush 0
      // 1f4: getstatic net/minecraft/world/inventory/ContainerInput.PICKUP Lnet/minecraft/world/inventory/ContainerInput;
      // 1f7: invokestatic com/larpclient/loader/features/q3/r_.h (IILnet/minecraft/world/inventory/ContainerInput;)V
      // 1fa: bipush 0
      // 1fb: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 1fe: goto 20a
      // 201: astore 11
      // 203: bipush 0
      // 204: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 207: aload 11
      // 209: athrow
      // 20a: return
      // 20b: return
      // try (170 -> 207): 210 null
      // try (210 -> 211): 210 null
   }

   public static boolean u(int param0, int param1, int param2, ContainerInput param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q3/iq.Mk Z
      // 003: invokestatic net/minecraft/client/Minecraft.getInstance ()Lnet/minecraft/client/Minecraft;
      // 006: astore 5
      // 008: istore 4
      // 00a: getstatic com/larpclient/loader/features/q3/r_.e Z
      // 00d: iload 4
      // 00f: ifne 05b
      // 012: ifne 05a
      // 015: aload 5
      // 017: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 01a: ifnull 05a
      // 01d: getstatic com/larpclient/loader/features/q3/r_.r Lcom/larpclient/loader/features/q3/rm;
      // 020: getfield com/larpclient/loader/features/q3/rm.b Ljava/util/List;
      // 023: invokeinterface java/util/List.isEmpty ()Z 1
      // 028: iload 4
      // 02a: ifne 05b
      // 02d: ifne 05a
      // 030: invokestatic com/larpclient/loader/features/q3/in.L ()Lcom/larpclient/loader/features/q3/in;
      // 033: invokevirtual com/larpclient/loader/features/q3/in.isSwapActive ()Z
      // 036: iload 4
      // 038: ifne 05b
      // 03b: ifne 05a
      // 03e: invokestatic com/larpclient/loader/features/q3/ik.K ()Lcom/larpclient/loader/features/q3/ik;
      // 041: invokevirtual com/larpclient/loader/features/q3/ik.B ()Z
      // 044: iload 4
      // 046: ifne 05b
      // 049: ifne 05a
      // 04c: invokestatic com/larpclient/loader/features/q3/n.y ()Lcom/larpclient/loader/features/q3/n;
      // 04f: invokevirtual com/larpclient/loader/features/q3/n.l ()Z
      // 052: iload 4
      // 054: ifne 05b
      // 057: ifeq 05c
      // 05a: bipush 0
      // 05b: ireturn
      // 05c: aload 5
      // 05e: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 061: getfield net/minecraft/client/player/LocalPlayer.containerMenu Lnet/minecraft/world/inventory/AbstractContainerMenu;
      // 064: astore 6
      // 066: aload 6
      // 068: getfield net/minecraft/world/inventory/AbstractContainerMenu.containerId I
      // 06b: iload 4
      // 06d: ifne 08f
      // 070: iload 0
      // 071: if_icmpne 08e
      // 074: iload 1
      // 075: iload 4
      // 077: ifne 08f
      // 07a: iflt 08e
      // 07d: iload 1
      // 07e: iload 4
      // 080: ifne 08f
      // 083: aload 6
      // 085: getfield net/minecraft/world/inventory/AbstractContainerMenu.slots Lnet/minecraft/core/NonNullList;
      // 088: invokevirtual net/minecraft/core/NonNullList.size ()I
      // 08b: if_icmplt 090
      // 08e: bipush 0
      // 08f: ireturn
      // 090: aload 6
      // 092: iload 1
      // 093: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 096: astore 7
      // 098: aload 7
      // 09a: iload 4
      // 09c: ifne 0af
      // 09f: getfield net/minecraft/world/inventory/Slot.container Lnet/minecraft/world/Container;
      // 0a2: aload 5
      // 0a4: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 0a7: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 0aa: if_acmpne 0c9
      // 0ad: aload 7
      // 0af: invokevirtual net/minecraft/world/inventory/Slot.getContainerSlot ()I
      // 0b2: iload 4
      // 0b4: ifne 0ca
      // 0b7: iflt 0c9
      // 0ba: aload 7
      // 0bc: iload 4
      // 0be: ifne 0de
      // 0c1: invokevirtual net/minecraft/world/inventory/Slot.getContainerSlot ()I
      // 0c4: bipush 36
      // 0c6: if_icmplt 0cb
      // 0c9: bipush 0
      // 0ca: ireturn
      // 0cb: invokestatic com/larpclient/loader/features/q3/r_.K ()V
      // 0ce: invokestatic com/larpclient/loader/features/q3/r_.K ()Ljava/util/Map;
      // 0d1: aload 7
      // 0d3: invokevirtual net/minecraft/world/inventory/Slot.getContainerSlot ()I
      // 0d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d9: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0de: checkcast com/larpclient/loader/features/q3/rc$z
      // 0e1: astore 8
      // 0e3: aload 8
      // 0e5: ifnonnull 0ea
      // 0e8: bipush 0
      // 0e9: ireturn
      // 0ea: aload 3
      // 0eb: iload 4
      // 0ed: ifne 0f7
      // 0f0: getstatic net/minecraft/world/inventory/ContainerInput.PICKUP Lnet/minecraft/world/inventory/ContainerInput;
      // 0f3: if_acmpeq 10b
      // 0f6: aload 3
      // 0f7: iload 4
      // 0f9: ifne 103
      // 0fc: getstatic net/minecraft/world/inventory/ContainerInput.QUICK_MOVE Lnet/minecraft/world/inventory/ContainerInput;
      // 0ff: if_acmpeq 10b
      // 102: aload 3
      // 103: getstatic net/minecraft/world/inventory/ContainerInput.THROW Lnet/minecraft/world/inventory/ContainerInput;
      // 106: if_acmpeq 10b
      // 109: bipush 1
      // 10a: ireturn
      // 10b: bipush 1
      // 10c: iload 4
      // 10e: ifne 2dd
      // 111: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 114: aload 6
      // 116: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 119: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 11c: ifne 2d3
      // 11f: aload 3
      // 120: getstatic net/minecraft/world/inventory/ContainerInput.PICKUP Lnet/minecraft/world/inventory/ContainerInput;
      // 123: if_acmpeq 130
      // 126: bipush 1
      // 127: istore 9
      // 129: bipush 0
      // 12a: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 12d: iload 9
      // 12f: ireturn
      // 130: aload 6
      // 132: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 135: invokestatic com/larpclient/loader/features/q3/r_.k (Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/ItemStack;
      // 138: astore 9
      // 13a: bipush -1
      // 13b: istore 10
      // 13d: aload 8
      // 13f: invokevirtual com/larpclient/loader/features/q3/rc$z.shown ()I
      // 142: iload 4
      // 144: ifne 1cf
      // 147: aload 9
      // 149: invokestatic com/larpclient/loader/features/q3/r_.e (Lnet/minecraft/world/item/ItemStack;)I
      // 14c: if_icmpne 1cd
      // 14f: aload 8
      // 151: invokevirtual com/larpclient/loader/features/q3/rc$z.portions ()Ljava/util/List;
      // 154: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 159: astore 11
      // 15b: aload 11
      // 15d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 162: ifeq 1cd
      // 165: aload 11
      // 167: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 16c: checkcast com/larpclient/loader/features/q3/rc$v
      // 16f: astore 12
      // 171: iload 4
      // 173: ifne 231
      // 176: aload 5
      // 178: iload 4
      // 17a: ifne 198
      // 17d: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 180: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 183: aload 12
      // 185: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 188: invokevirtual net/minecraft/world/entity/player/Inventory.getItem (I)Lnet/minecraft/world/item/ItemStack;
      // 18b: aload 6
      // 18d: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 190: invokestatic net/minecraft/world/item/ItemStack.isSameItemSameComponents (Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z
      // 193: ifeq 1c8
      // 196: aload 5
      // 198: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 19b: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 19e: aload 12
      // 1a0: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 1a3: invokevirtual net/minecraft/world/entity/player/Inventory.getItem (I)Lnet/minecraft/world/item/ItemStack;
      // 1a6: invokevirtual net/minecraft/world/item/ItemStack.getCount ()I
      // 1a9: iload 4
      // 1ab: ifne 1c1
      // 1ae: aload 6
      // 1b0: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 1b3: invokevirtual net/minecraft/world/item/ItemStack.getMaxStackSize ()I
      // 1b6: if_icmpge 1c8
      // 1b9: aload 12
      // 1bb: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 1be: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 1c1: istore 10
      // 1c3: iload 4
      // 1c5: ifeq 1cd
      // 1c8: iload 4
      // 1ca: ifeq 15b
      // 1cd: iload 10
      // 1cf: iload 4
      // 1d1: ifne 233
      // 1d4: ifge 231
      // 1d7: aload 8
      // 1d9: invokevirtual com/larpclient/loader/features/q3/rc$z.count ()I
      // 1dc: iload 4
      // 1de: ifne 1f7
      // 1e1: ifeq 1f6
      // 1e4: aload 8
      // 1e6: invokevirtual com/larpclient/loader/features/q3/rc$z.shown ()I
      // 1e9: iload 4
      // 1eb: ifne 233
      // 1ee: aload 9
      // 1f0: invokestatic com/larpclient/loader/features/q3/r_.e (Lnet/minecraft/world/item/ItemStack;)I
      // 1f3: if_icmpne 231
      // 1f6: bipush 0
      // 1f7: istore 11
      // 1f9: iload 11
      // 1fb: bipush 36
      // 1fd: if_icmpge 231
      // 200: aload 5
      // 202: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 205: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 208: iload 11
      // 20a: invokevirtual net/minecraft/world/entity/player/Inventory.getItem (I)Lnet/minecraft/world/item/ItemStack;
      // 20d: iload 4
      // 20f: ifne 269
      // 212: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 215: iload 4
      // 217: ifne 222
      // 21a: ifeq 229
      // 21d: iload 11
      // 21f: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 222: istore 10
      // 224: iload 4
      // 226: ifeq 231
      // 229: iinc 11 1
      // 22c: iload 4
      // 22e: ifeq 1f9
      // 231: iload 10
      // 233: iload 4
      // 235: ifne 2ba
      // 238: ifge 2b8
      // 23b: aload 8
      // 23d: invokevirtual com/larpclient/loader/features/q3/rc$z.shown ()I
      // 240: iload 4
      // 242: ifne 2ba
      // 245: aload 9
      // 247: invokestatic com/larpclient/loader/features/q3/r_.e (Lnet/minecraft/world/item/ItemStack;)I
      // 24a: if_icmpeq 2b8
      // 24d: aload 8
      // 24f: invokevirtual com/larpclient/loader/features/q3/rc$z.portions ()Ljava/util/List;
      // 252: invokeinterface java/util/List.isEmpty ()Z 1
      // 257: iload 4
      // 259: ifne 2ba
      // 25c: ifne 2b8
      // 25f: aload 8
      // 261: invokevirtual com/larpclient/loader/features/q3/rc$z.portions ()Ljava/util/List;
      // 264: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 269: checkcast com/larpclient/loader/features/q3/rc$v
      // 26c: astore 11
      // 26e: aload 5
      // 270: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 273: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 276: aload 11
      // 278: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 27b: invokevirtual net/minecraft/world/entity/player/Inventory.getItem (I)Lnet/minecraft/world/item/ItemStack;
      // 27e: astore 12
      // 280: aload 12
      // 282: aload 6
      // 284: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 287: invokestatic net/minecraft/world/item/ItemStack.isSameItemSameComponents (Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z
      // 28a: iload 4
      // 28c: ifne 2a1
      // 28f: ifeq 29c
      // 292: bipush 1
      // 293: istore 13
      // 295: bipush 0
      // 296: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 299: iload 13
      // 29b: ireturn
      // 29c: aload 11
      // 29e: invokevirtual com/larpclient/loader/features/q3/rc$v.count ()I
      // 2a1: iload 4
      // 2a3: ifne 2ba
      // 2a6: aload 12
      // 2a8: invokevirtual net/minecraft/world/item/ItemStack.getCount ()I
      // 2ab: if_icmpne 2b8
      // 2ae: aload 11
      // 2b0: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 2b3: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 2b6: istore 10
      // 2b8: iload 10
      // 2ba: iload 4
      // 2bc: ifne 2ca
      // 2bf: iflt 2c9
      // 2c2: iload 10
      // 2c4: iload 2
      // 2c5: aload 3
      // 2c6: invokestatic com/larpclient/loader/features/q3/r_.h (IILnet/minecraft/world/inventory/ContainerInput;)V
      // 2c9: bipush 1
      // 2ca: istore 11
      // 2cc: bipush 0
      // 2cd: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 2d0: iload 11
      // 2d2: ireturn
      // 2d3: aload 8
      // 2d5: invokevirtual com/larpclient/loader/features/q3/rc$z.portions ()Ljava/util/List;
      // 2d8: invokeinterface java/util/List.isEmpty ()Z 1
      // 2dd: iload 4
      // 2df: ifne 2e6
      // 2e2: ifeq 2ef
      // 2e5: bipush 1
      // 2e6: istore 9
      // 2e8: bipush 0
      // 2e9: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 2ec: iload 9
      // 2ee: ireturn
      // 2ef: aload 3
      // 2f0: iload 4
      // 2f2: ifne 482
      // 2f5: getstatic net/minecraft/world/inventory/ContainerInput.QUICK_MOVE Lnet/minecraft/world/inventory/ContainerInput;
      // 2f8: if_acmpne 478
      // 2fb: aload 8
      // 2fd: invokevirtual com/larpclient/loader/features/q3/rc$z.portions ()Ljava/util/List;
      // 300: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 305: astore 9
      // 307: aload 9
      // 309: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 30e: ifeq 473
      // 311: aload 9
      // 313: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 318: checkcast com/larpclient/loader/features/q3/rc$v
      // 31b: astore 10
      // 31d: aload 5
      // 31f: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 322: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 325: aload 10
      // 327: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 32a: invokevirtual net/minecraft/world/entity/player/Inventory.getItem (I)Lnet/minecraft/world/item/ItemStack;
      // 32d: invokevirtual net/minecraft/world/item/ItemStack.getCount ()I
      // 330: iload 4
      // 332: ifne 4e1
      // 335: istore 11
      // 337: iload 11
      // 339: iload 4
      // 33b: ifne 370
      // 33e: aload 10
      // 340: invokevirtual com/larpclient/loader/features/q3/rc$v.count ()I
      // 343: if_icmpne 36b
      // 346: getstatic com/larpclient/loader/features/q3/r_.r Lcom/larpclient/loader/features/q3/rm;
      // 349: aload 10
      // 34b: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 34e: invokestatic com/larpclient/loader/features/q3/r_.e (I)Lcom/larpclient/loader/features/q3/rm$j;
      // 351: aload 10
      // 353: invokevirtual com/larpclient/loader/features/q3/rc$v.shown ()I
      // 356: invokevirtual com/larpclient/loader/features/q3/rm.G (Lcom/larpclient/loader/features/q3/rm$j;I)V
      // 359: iload 4
      // 35b: aload 10
      // 35d: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 360: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 363: bipush 0
      // 364: aload 3
      // 365: invokestatic com/larpclient/loader/features/q3/r_.h (IILnet/minecraft/world/inventory/ContainerInput;)V
      // 368: ifeq 307
      // 36b: aload 6
      // 36d: instanceof net/minecraft/world/inventory/DispenserMenu
      // 370: iload 4
      // 372: ifne 37c
      // 375: ifne 37b
      // 378: goto 307
      // 37b: bipush -1
      // 37c: istore 12
      // 37e: aload 5
      // 380: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 383: invokevirtual net/minecraft/client/player/LocalPlayer.getInventory ()Lnet/minecraft/world/entity/player/Inventory;
      // 386: aload 10
      // 388: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 38b: invokevirtual net/minecraft/world/entity/player/Inventory.getItem (I)Lnet/minecraft/world/item/ItemStack;
      // 38e: astore 13
      // 390: bipush 0
      // 391: istore 14
      // 393: iload 14
      // 395: bipush 9
      // 397: if_icmpge 3f0
      // 39a: aload 6
      // 39c: iload 14
      // 39e: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 3a1: invokevirtual net/minecraft/world/inventory/Slot.getItem ()Lnet/minecraft/world/item/ItemStack;
      // 3a4: astore 15
      // 3a6: iload 4
      // 3a8: ifne 3eb
      // 3ab: aload 15
      // 3ad: iload 4
      // 3af: ifne 459
      // 3b2: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 3b5: ifne 3e8
      // 3b8: aload 15
      // 3ba: iload 4
      // 3bc: ifne 3c9
      // 3bf: aload 13
      // 3c1: invokestatic net/minecraft/world/item/ItemStack.isSameItemSameComponents (Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z
      // 3c4: ifeq 3e8
      // 3c7: aload 15
      // 3c9: invokevirtual net/minecraft/world/item/ItemStack.getCount ()I
      // 3cc: iload 4
      // 3ce: ifne 3e1
      // 3d1: aload 10
      // 3d3: invokevirtual com/larpclient/loader/features/q3/rc$v.count ()I
      // 3d6: iadd
      // 3d7: aload 15
      // 3d9: invokevirtual net/minecraft/world/item/ItemStack.getMaxStackSize ()I
      // 3dc: if_icmpgt 3e8
      // 3df: iload 14
      // 3e1: istore 12
      // 3e3: iload 4
      // 3e5: ifeq 3f0
      // 3e8: iinc 14 1
      // 3eb: iload 4
      // 3ed: ifeq 393
      // 3f0: iload 12
      // 3f2: iload 4
      // 3f4: ifne 431
      // 3f7: ifge 42f
      // 3fa: bipush 0
      // 3fb: istore 14
      // 3fd: iload 14
      // 3ff: bipush 9
      // 401: if_icmpge 42f
      // 404: aload 6
      // 406: iload 14
      // 408: iload 4
      // 40a: ifne 39e
      // 40d: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getSlot (I)Lnet/minecraft/world/inventory/Slot;
      // 410: invokevirtual net/minecraft/world/inventory/Slot.getItem ()Lnet/minecraft/world/item/ItemStack;
      // 413: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 416: iload 4
      // 418: ifne 420
      // 41b: ifeq 427
      // 41e: iload 14
      // 420: istore 12
      // 422: iload 4
      // 424: ifeq 42f
      // 427: iinc 14 1
      // 42a: iload 4
      // 42c: ifeq 3fd
      // 42f: iload 12
      // 431: iload 4
      // 433: ifne 45c
      // 436: ifge 43c
      // 439: goto 307
      // 43c: aload 10
      // 43e: aload 10
      // 440: invokevirtual com/larpclient/loader/features/q3/rc$v.count ()I
      // 443: invokestatic com/larpclient/loader/features/q3/r_.E (Lcom/larpclient/loader/features/q3/rc$v;I)V
      // 446: iload 12
      // 448: iload 4
      // 44a: ifne 467
      // 44d: bipush 0
      // 44e: getstatic net/minecraft/world/inventory/ContainerInput.PICKUP Lnet/minecraft/world/inventory/ContainerInput;
      // 451: invokestatic com/larpclient/loader/features/q3/r_.h (IILnet/minecraft/world/inventory/ContainerInput;)V
      // 454: aload 6
      // 456: invokevirtual net/minecraft/world/inventory/AbstractContainerMenu.getCarried ()Lnet/minecraft/world/item/ItemStack;
      // 459: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 45c: ifne 46e
      // 45f: aload 10
      // 461: invokevirtual com/larpclient/loader/features/q3/rc$v.source ()I
      // 464: invokestatic com/larpclient/loader/features/q3/r_.Y (I)I
      // 467: bipush 0
      // 468: getstatic net/minecraft/world/inventory/ContainerInput.PICKUP Lnet/minecraft/world/inventory/ContainerInput;
      // 46b: invokestatic com/larpclient/loader/features/q3/r_.h (IILnet/minecraft/world/inventory/ContainerInput;)V
      // 46e: iload 4
      // 470: ifeq 307
      // 473: iload 4
      // 475: ifeq 4e0
      // 478: aload 8
      // 47a: invokevirtual com/larpclient/loader/features/q3/rc$z.portions ()Ljava/util/List;
      // 47d: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 482: checkcast com/larpclient/loader/features/q3/rc$v
      // 485: astore 9
      // 487: aload 3
      // 488: getstatic net/minecraft/world/inventory/ContainerInput.THROW Lnet/minecraft/world/inventory/ContainerInput;
      // 48b: if_acmpne 4a3
      // 48e: iload 2
      // 48f: iload 4
      // 491: ifne 4a0
      // 494: ifne 49b
      // 497: bipush 1
      // 498: goto 4c6
      // 49b: aload 9
      // 49d: invokevirtual com/larpclient/loader/features/q3/rc$v.count ()I
      // 4a0: goto 4c6
      // 4a3: aload 9
      // 4a5: invokevirtual com/larpclient/loader/features/q3/rc$v.count ()I
      // 4a8: iload 2
      // 4a9: iload 4
      // 4ab: ifne 4bb
      // 4ae: bipush 1
      // 4af: if_icmpne 4be
      // 4b2: aload 8
      // 4b4: invokevirtual com/larpclient/loader/features/q3/rc$z.count ()I
      // 4b7: bipush 1
      // 4b8: iadd
      // 4b9: bipush 2
      // 4ba: idiv
      // 4bb: goto 4c3
      // 4be: aload 9
      // 4c0: invokevirtual com/larpclient/loader/features/q3/rc$v.count ()I
      // 4c3: invokestatic java/lang/Math.min (II)I
      // 4c6: istore 10
      // 4c8: aload 9
      // 4ca: iload 10
      // 4cc: invokestatic com/larpclient/loader/features/q3/r_.E (Lcom/larpclient/loader/features/q3/rc$v;I)V
      // 4cf: aload 3
      // 4d0: getstatic net/minecraft/world/inventory/ContainerInput.THROW Lnet/minecraft/world/inventory/ContainerInput;
      // 4d3: if_acmpne 4e0
      // 4d6: sipush -999
      // 4d9: bipush 0
      // 4da: getstatic net/minecraft/world/inventory/ContainerInput.PICKUP Lnet/minecraft/world/inventory/ContainerInput;
      // 4dd: invokestatic com/larpclient/loader/features/q3/r_.h (IILnet/minecraft/world/inventory/ContainerInput;)V
      // 4e0: bipush 1
      // 4e1: istore 9
      // 4e3: bipush 0
      // 4e4: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 4e7: iload 9
      // 4e9: ireturn
      // 4ea: astore 16
      // 4ec: bipush 0
      // 4ed: putstatic com/larpclient/loader/features/q3/r_.e Z
      // 4f0: aload 16
      // 4f2: athrow
      // try (113 -> 122): 512 null
      // try (126 -> 263): 512 null
      // try (267 -> 288): 512 null
      // try (292 -> 300): 512 null
      // try (304 -> 508): 512 null
      // try (512 -> 513): 512 null
   }

   private static rm.j e(int var0) {
      return new rm.j("inventory", "", var0);
   }

   private static rm.j P$rmj() {
      return new rm.j("cursor", "", 0);
   }

   private static rm.j w(Entity var0) {
      return new rm.j("entity", var0.getStringUUID(), 0);
   }

   private static int e(ItemStack var0) {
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

   private static void k(Map<rm.j, com.larpclient.loader.features.q3.rm.z> var0, rm.j var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      var0.put(var1, new com.larpclient.loader.features.q3.rm.z(e(var2), var2.getCount()));
      if (!var3 && e(var2) >= 0) {
         Z.put(e(var2), var2.copyWithCount(1));
      }
   }

   private static String J(Minecraft var0) {
      boolean var10000 = iq.Mk;
      i3 var2 = i3.G();
      boolean var1 = var10000;
      Minecraft var5 = var0;
      if (!var1) {
         if (var0.player == null) {
            return null;
         }

         var5 = var0;
      }

      AbstractContainerMenu var4 = var5.player.containerMenu;
      AbstractContainerMenu var6 = var4;
      if (!var1) {
         if (!(var4 instanceof DispenserMenu)) {
            return null;
         }

         var6 = var4;
      }

      DispenserMenu var3 = (DispenserMenu)var6;
      if (var1) {
         return var2.E();
      } else {
         return var2.Z() == var3.containerId ? var2.E() : null;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static Map<rm.j, com.larpclient.loader.features.q3.rm.z> e(Minecraft var0) {
      Minecraft var15 = null;
      Entity var16 = null;
      boolean var10000 = iq.Mk;
      LinkedHashMap var2 = new LinkedHashMap();
      boolean var1 = var10000;
      Minecraft var13 = var0;
      if (!var1) {
         if (var0.player == null) {
            return var2;
         }

         var13 = var0;
      }

      if (var13.level != null) {
         int var3 = 0;

         while (true) {
            if (var3 < var0.player.getInventory().getContainerSize()) {
               k(var2, e(var3), var0.player.getInventory().getItem(var3));
               if (var1) {
                  break;
               }

               var3++;
               if (!var1) {
                  continue;
               }
            }

            k(var2, P(), var0.player.containerMenu.getCarried());
            break;
         }

         label102: {
            label121: {
               String var8 = J(var0);
               Object var14 = var8;
               if (!var1) {
                  if (var8 == null) {
                     break label121;
                  }

                  var14 = C.computeIfAbsent(var8, var0x -> new HashMap<>());
               }

               Map var4 = (Map)var14;
               int var5 = 0;

               while (var5 < 9) {
                  var15 = var0;
                  if (var1) {
                     break label102;
                  }

                  ItemStack var6 = var0.player.containerMenu.getSlot(var5).getItem();
                  if (!var1) {
                     k(var2, new rm.j("stock", var8, var5), var6);
                     if (e(var6) >= 0) {
                        var4.put(e(var6), var5);
                     }

                     var5++;
                  }

                  if (var1) {
                     break;
                  }
               }
            }

            var15 = var0;
         }

         Iterator var9 = var15.level.entitiesForRendering().iterator();

         while (true) {
            if (var9.hasNext()) {
               Entity var10 = (Entity)var9.next();
               var16 = var10;
               if (var1) {
                  break;
               }

               if (!var1) {
                  if (!(var10 instanceof ItemFrame)) {
                     var16 = var10;
                     if (!var1) {
                        if (!(var10 instanceof ItemEntity)) {
                           continue;
                        }

                        var16 = var10;
                     }
                  } else {
                     var16 = var10;
                  }
               }

               rm.j var12 = w((Entity)var16);
               O.put(var12, var10);
               k(var2, var12, !var1 ? (var10 instanceof ItemFrame var7 ? var7.getItem() : ((ItemEntity)var10).getItem()) : ((ItemEntity)var10).getItem());
               if (!var1) {
                  continue;
               }

               var9 = O.entrySet().iterator();
            } else {
               var9 = O.entrySet().iterator();
            }

            if (!var9.hasNext()) {
               return var2;
            }

            var16 = var9.next();
            break;
         }

         while (true) {
            Entry var11 = (Entry)var16;
            if (((Entity)var11.getValue()).isRemoved()) {
               k(var2, (rm.j)var11.getKey(), ItemStack.EMPTY);
            }

            if (var1 || !var9.hasNext()) {
               return var2;
            }

            var16 = var9.next();
         }
      } else {
         return var2;
      }
   }

   public static void T() {
      r.m();
      C.clear();
      Z.clear();
      O.clear();
      j.clear();
      t = Long.MIN_VALUE;
      N = Map.of();
      l.clear();
      V = -1;
      f = -1;
   }

   public static void C(Minecraft var0) {
      boolean var1;
      label47: {
         var1 = iq.Mk;
         ClientLevel var10000 = s;
         if (!var1) {
            if (s == var0.level) {
               break label47;
            }

            T();
            var10000 = var0.level;
         }

         s = var10000;
      }

      Minecraft var2 = var0;
      if (!var1) {
         if (var0.player == null) {
            return;
         }

         var2 = var0;
      }

      if (!var1) {
         if (var2.level == null) {
            return;
         }

         var2 = var0;
      }

      ClientLevel var3 = var2.level;
      if (!var1) {
         if (var2.level.getGameTime() == t) {
            return;
         }

         var3 = var0.level;
      }

      t = var3.getGameTime();
      if (!var1) {
         if (!r.b.isEmpty()) {
            r.v(e(var0));
         }

         j.keySet().retainAll(r.b);
      }

      k();
   }

   public static void K$V() {
      boolean var10000 = iq.Mk;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var2 = var1;
      if (!var0) {
         C(var1);
         if (var1.player == null) {
            return;
         }

         var2 = var1;
      }

      if (var2.level != null) {
         rm var3 = r;
         if (!var0) {
            if (r.b.isEmpty()) {
               return;
            }

            var3 = r;
         }

         var3.v(e(var1));
      }
   }

   public static boolean l(Minecraft var0) {
      Input var2 = var0.player.input.keyPresses;
      boolean var1 = iq.Mk;
      int var10000 = (var0.player.onGround() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            double var3;
            var10000 = (var3 = var0.player.getDeltaMovement().horizontalDistanceSqr() - 1.0E-6) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
            if (var1) {
               return (var10000 != 0);
            }

            if (var10000 <= 0) {
               byte var5 = (byte)(var2.forward() ? 1 : 0);
               if (var1) {
                  return (var5 != 0);
               }

               if (!(var5 != 0)) {
                  var5 = (byte)(var2.backward() ? 1 : 0);
                  if (var1) {
                     return var5;
                  }

                  if (!(var5 != 0)) {
                     var5 = (byte)(var2.left() ? 1 : 0);
                     if (var1) {
                        return var5;
                     }

                     if (!(var5 != 0)) {
                        var5 = (byte)(var2.right() ? 1 : 0);
                        if (var1) {
                           return var5;
                        }

                        if (!(var5 != 0)) {
                           var5 = (byte)(var2.jump() ? 1 : 0);
                           if (var1) {
                              return var5;
                           }

                           if (!(var5 != 0)) {
                              var5 = (byte)(var0.options.keyUp.isDown() ? 1 : 0);
                              if (var1) {
                                 return var5;
                              }

                              if (!(var5 != 0)) {
                                 var5 = (byte)(var0.options.keyDown.isDown() ? 1 : 0);
                                 if (var1) {
                                    return var5;
                                 }

                                 if (!(var5 != 0)) {
                                    var5 = (byte)(var0.options.keyLeft.isDown() ? 1 : 0);
                                    if (var1) {
                                       return var5;
                                    }

                                    if (!(var5 != 0)) {
                                       var5 = (byte)(var0.options.keyRight.isDown() ? 1 : 0);
                                       if (var1) {
                                          return var5;
                                       }

                                       if (!(var5 != 0)) {
                                          var5 = (byte)(var0.options.keyJump.isDown() ? 1 : 0);
                                          if (var1) {
                                             return (var5 != 0);
                                          }

                                          if (var5 == 0) {
                                             return false;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static boolean m(in var0, int var1, int var2) {
      boolean var3;
      Minecraft var4;
      String var5;
      Minecraft var15;
      label92: {
         var4 = Minecraft.getInstance();
         boolean var10000 = iq.Mk;
         C(var4);
         var3 = var10000;
         var5 = var0.Z();
         if (var5 != null) {
            if (var3) {
               return (var1 != 0);
            }

            if (var1 >= 0) {
               var15 = var4;
               if (var3) {
                  break label92;
               }

               if (var4.player != null) {
                  var15 = var4;
                  break label92;
               }
            }
         }

         return false;
      }

      ItemStack var6 = var15.player.getInventory().getItem(var1);
      int var7 = e(var6);
      int var8 = var0.getTemplateIdForValue(var2);
      int var16 = var7;
      if (!var3) {
         if (var7 >= 0) {
            if (var3) {
               return (var8 != 0);
            }

            if (var8 >= 0) {
               if (var3) {
                  return (var7 != 0);
               }

               if (var7 != var8) {
                  Map var9 = C.computeIfAbsent(var5, var0x -> new HashMap<>());
                  int var10 = 1;

                  while (var10 <= 10) {
                     int var11 = var0.getTemplateIdForValue(var10);
                     int var12 = var0.b(var10);
                     int var17 = var12;
                     if (!var3) {
                        if (var12 < 0) {
                           var12 = var0.containerIndexForValue(var10);
                        }

                        var17 = var11;
                     }

                     label85: {
                        if (!var3) {
                           if (var17 < 0) {
                              break label85;
                           }

                           var17 = var12;
                        }

                        if (!var3) {
                           if (var17 < 0) {
                              break label85;
                           }

                           var17 = var12;
                        }

                        if (var17 < 9) {
                           var9.putIfAbsent(var11, var12);
                        }
                     }

                     var10++;
                     if (var3) {
                        break;
                     }
                  }

                  ItemStack var13 = var6.copyWithCount(1);
                  var13.set(DataComponents.MAP_ID, new MapId(var8));
                  Z.putIfAbsent(var8, var13);
                  r.V(var5, var7, var8, e(var1), e(var4));
                  return true;
               }
            }
         }

         var16 = 0;
      }

      return (var16 != 0);
   }

   private static ItemStack O(rm.j var0, ItemStack var1) {
      net.minecraft.world.item.ItemStack var8 = null;
      boolean var10000 = iq.Mk;
      rm.q var3 = r.e(var0, e(var1));
      boolean var2 = var10000;
      com.larpclient.loader.features.q3.r_.m var6 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         var6 = j.get(var3);
      }

      label28: {
         label32: {
            com.larpclient.loader.features.q3.r_.m var4 = var6;
            var6 = var4;
            if (!var2) {
               if (var4 == null) {
                  break label32;
               }

               var6 = var4;
            }

            var8 = var6.actual();
            if (var2) {
               break label28;
            }

            if (ItemStack.matches(var8, var1)) {
               return var4.visual();
            }
         }

         var8 = var1.copy();
      }

      ItemStack var5 = var8;
      var5.set(DataComponents.MAP_ID, new MapId(var3.t));
      j.put(var3, new com.larpclient.loader.features.q3.r_.m(var1.copy(), var5));
      return var5;
   }

   public static ItemStack v(int var0) {
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = (var10000 != 0);
      if (var2.player != null) {
         var10000 = var0;
         if (!var1) {
            if (var0 < 0) {
               return null;
            }

            var10000 = var0;
         }

         if (!var1) {
            if (var10000 >= var2.player.getInventory().getContainerSize()) {
               return null;
            }

            var10000 = (r.b.isEmpty() ? 1 : 0);
         }

         if (!var1) {
            if (var10000 != 0) {
               return null;
            }

            C(var2);
            var10000 = var0;
         }

         if (!var1) {
            if (var10000 < 36) {
               K$V();
               return l.get(var0);
            }

            var10000 = var0;
         }

         return O(e(var10000), var2.player.getInventory().getItem(var0));
      } else {
         return null;
      }
   }

   public static ItemStack F(String var0, ItemStack var1) {
      boolean var7 = false;
      C(Minecraft.getInstance());
      boolean var10000 = iq.Mk;
      Iterator var3 = r.b.iterator();
      boolean var2 = var10000;

      rm.q var4;
      while (true) {
         if (var3.hasNext()) {
            var4 = (rm.q)var3.next();
            Object var6 = var4;
            if (!var2) {
               if (var4.G == null) {
                  continue;
               }

               var6 = var4;
            }

            if (!var2) {
               if (((rm.q)var6).P()) {
                  continue;
               }

               var6 = var4;
            }

            if (!var2) {
               if (((rm.q)var6).X != e(var1)) {
                  continue;
               }

               var6 = O.get(var4.G);
            }

            Entity var5;
            var5 = (Entity)var6;
            var7 = var4.G.kind().equals("inventory");
            label52:
            if (!var2) {
               if (var7) {
                  var7 = var0.equals("inventory[" + var4.G.slot() + "]");
                  if (var2) {
                     break label52;
                  }

                  if (var7) {
                     break;
                  }
               }

               var7 = var5 instanceof ItemFrame;
            }

            label45: {
               if (!var2) {
                  if (!var7) {
                     break label45;
                  }

                  var7 = var0.equals("item_frame[" + var5.getId() + "]");
               }

               if (var7) {
                  break;
               }
            }

            if (!var2) {
               continue;
            }
         }

         return var1;
      }

      return O(var4.G, var1);
   }

   public static ItemStack k(ItemStack var0) {
      boolean var10000 = iq.Mk;
      C(Minecraft.getInstance());
      ItemStack var2 = O(P(), var0);
      boolean var1 = var10000;
      ItemStack var3 = var2;
      if (!var1) {
         var3 = var2 == null ? var0 : var2;
      }

      return var3;
   }

   public static ItemStack k(Entity var0, ItemStack var1) {
      boolean var2 = iq.Mk;
      if (r.b.isEmpty()) {
         return var1;
      }

      ItemStack var3;
      ItemStack var10000;
      C(Minecraft.getInstance());
      var3 = O(w(var0), var1);
      var10000 = var3;
      label28:
      if (!var2) {
         if (var3 == null) {
            var10000 = var1;
            if (var2) {
               break label28;
            }

            if (e(var1) >= 0) {
               K$V();
               var3 = O(w(var0), var1);
            }
         }

         var10000 = var3;
      }

      if (!var2) {
         var10000 = var10000 == null ? var1 : var3;
      }

      return var10000;
   }

   public static ItemStack v(Slot var0) {


      java.lang.Object var19 = null;
      Iterator var17 = null;
      ItemStack var21 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = (var10000 != 0);
      if (var2.player != null) {
         Slot var12 = var0;
         if (!var1) {
            if (var0 == null) {
               return null;
            }

            var12 = var0;
         }

         if (!var1) {
            if (var12.container != var2.player.getInventory()) {
               String var3 = J(var2);
               if (var3 != null) {
                  Slot var13 = var0;
                  if (!var1) {
                     if (var0.index < 0) {
                        return null;
                     }

                     var13 = var0;
                  }

                  label136: {
                     var10000 = var13.index;
                     if (!var1) {
                        if (var13.index >= 9) {
                           return null;
                        }

                        var15 = (r ? 1 : 0);
                        if (var1) {
                           break label136;
                        }

                        var10000 = (r.b.isEmpty() ? 1 : 0);
                     }

                     if (var10000 != 0) {
                        return null;
                     }

                     C(var2);
                     var15 = C.getOrDefault(var3, Map.of());
                  }

                  Map var4 = (Map)var15;
                  ItemStack var5 = var0.getItem();
                  int var6 = e(var5);
                  var10000 = var6;
                  if (!var1) {
                     label99: {
                        if (var6 < 0) {
                           Iterator var7 = var4.entrySet().iterator();

                           while (var7.hasNext()) {
                              var17 = var7;
                              if (var1) {
                                 break label99;
                              }

                              label93: {
                                 label139: {
                                    Entry var8 = (Entry)var7.next();
                                    var10000 = (Integer)var8.getValue();
                                    if (!var1) {
                                       if (var10000 != var0.index) {
                                          break label93;
                                       }

                                       var19 = r;
                                       if (var1) {
                                          break label139;
                                       }

                                       var10000 = r.e(var3, (Integer)var8.getKey());
                                    }

                                    if (var10000 <= 0) {
                                       break label93;
                                    }

                                    var19 = var8.getKey();
                                 }

                                 var6 = (Integer)var19;
                                 if (!var1) {
                                    break;
                                 }
                              }

                              if (var1) {
                                 break;
                              }
                           }
                        }

                        var17 = var4.getOrDefault(var6, -1);
                     }

                     var10000 = (Integer)var17;
                  }

                  if (!var1) {
                     var10000 = var10000 == var0.index ? r.e(var3, var6) : 0;
                  }

                  int var10;
                  label72: {
                     var10 = var10000;
                     var10000 = var10;
                     if (!var1) {
                        if (var10 == 0) {
                           return null;
                        }

                        var21 = (var5 ? 1 : 0);
                        if (var1) {
                           break label72;
                        }

                        var10000 = (var5.isEmpty() ? 1 : 0);
                     }

                     var21 = var10000 != 0 ? Z.get(var6) : var5;
                  }

                  ItemStack var11 = var21;
                  if (var11 == null) {
                     return null;
                  }

                  int var9 = Math.max(0, var5.getCount() + var10);
                  return var9 == 0 ? ItemStack.EMPTY : var11.copyWithCount(var9);
               }

               return null;
            }

            var12 = var0;
         }

         return v(var12.getContainerSlot());
      } else {
         return null;
      }
   }

   public static void H(int var0, int var1) {
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (var10000 != 0);
      Minecraft var5 = var3;
      if (!var2) {
         if (var3.player == null) {
            return;
         }

         var5 = var3;
      }

      var10000 = var5.player.containerMenu.containerId;
      if (!var2) {
         if (var5.player.containerMenu.containerId != var0) {
            return;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 < 0) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 < 9) {
         String var4 = J(var3);
         if (!var2) {
            if (var4 == null) {
               return;
            }

            K$V();
            r.D(new rm.j("stock", var4, var1));
         }
      }
   }

   public static void w(int var0) {
      boolean var10000 = iq.Mk;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.player == null) {
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.player.containerMenu.containerId != var0) {
            return;
         }

         var3 = var2;
      }

      if (J(var3) != null) {
         K$V();
         r.D();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class m { public m(Object... args) {} 
    public static net.minecraft.world.item.ItemStack actual(Object... args) { return null; }

    public static <T> T visual(Object... args) { return null; }
}
}
