package com.larpclient.loader.features.q3;

import com.larpclient.b_;
import com.larpclient.gw;
import com.larpclient.q0;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class iu {
   private static Map<Integer, f.z> h;
   private static String n;
   private static long M;
   private static Path U;
   private static Map<String, iu.u> i;
   private static Map<Integer, ItemStack> f;
   private static Object t;
   private static boolean q;
   private static  String[] a;
   private static  String[] b;

   public static void f(ItemStack var0, int var1) {
      String var2 = b_.E(var0);
      iu.u var3 = i.get(var2);
      i.put(var2, new iu.u(Math.max(0, var1) + (var3 == null ? 0 : var3.count()), System.currentTimeMillis() + 10000L));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void I() {
      java.nio.file.Path var32 = null;
      int var39 = 0;
      HashMap var33 = null;
      HashMap var35 = null;
      boolean var36 = false;
      f.z var42 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = (var10000 != 0);
      var10000 = (var1.isSameThread() ? 1 : 0);
      if (!var0) {
         if ((var10000 == 0)) {
            return;
         }

         var10000 = (ra.L() ? 1 : 0);
      }

      if ((var10000 == 0)) {
         label349: {
            Minecraft var29 = var1;
            if (!var0) {
               if (var1.player == null) {
                  break label349;
               }

               var29 = var1;
            }

            if (!var0) {
               if (var29.level == null) {
                  break label349;
               }

               var29 = var1;
            }

            label307: {
               if (!var0) {
                  if (var29.getCurrentServer() == null) {
                     var30 = a(-13762, -16714);
                     break label307;
                  }

                  var29 = var1;
               }

               var30 = (var29.getCurrentServer().ip ? 1 : 0);
            }

            String var2 = var30;
            var10000 = (var2.equals(n) ? 1 : 0);
            if (!var0) {
               var10000 = (byte)(var10000 == 0 ? 1 : 0);
            }

            int var3;
            label300: {
               label299: {
                  var3 = var10000;
                  if (!var0) {
                     if (var3 == 0) {
                        break label300;
                     }

                     n = var2;
                     M = 0L;
                     h.clear();
                     var32 = FabricLoader.getInstance().getConfigDir();
                     if (var0) {
                        break label299;
                     }

                     U = var32.resolve("larp-client/fake-spawner-real-stacks-v2-" + b_.T(n) + ".txt");
                  }

                  try {
                     if (!Files.exists(U)) {
                        break label300;
                     }

                     var32 = U;
                  } catch (IOException | NumberFormatException var20) {
                     gw.b(a(-13768, -19594), a(-13761, -19545), new Object[]{var20});
                     break label300;
                  }
               }

               try {
                  for (String var5 : Files.readAllLines(var32)) {
                     if (var0) {
                        break;
                     }

                     String[] var6 = var5.split("\t");
                     if (!var0 && var6.length == 4) {
                        h.put(Integer.parseInt(var6[0]), new f.z(var6[1], Integer.parseInt(var6[2]), Integer.parseInt(var6[3])));
                     }

                     if (var0) {
                        break;
                     }
                  }
               } catch (IOException | NumberFormatException var19) {
                  gw.b(a(-13768, -19594), a(-13761, -19545), new Object[]{var19});
               }
            }

            long var21;
            boolean var22;
            label271: {
               label270: {
                  var21 = System.currentTimeMillis();
                  var22 = i1.k();
                  if (!var0) {
                     if (!var22) {
                        break label270;
                     }

                     M = var21 + 10000L;
                  }

                  if (!var0) {
                     break label271;
                  }
               }

               if (var1.player.containerMenu != var1.player.inventoryMenu) {
                  M = 0L;
               }
            }

            HashMap var7 = new HashMap();
            Inventory var8 = var1.player.getInventory();
            int var9 = 0;

            label261: {
               label260: {
                  label327: {
                     label328: {
                        label347: {
                           int var10001;
                           while (true) {
                              if (var9 < var8.getContainerSize()) {
                                 var33 = var7;
                                 var10001 = var9;
                                 if (var0) {
                                    break;
                                 }

                                 a(var7, var9, var8.getItem(var9));
                                 var9++;
                                 if (!var0) {
                                    continue;
                                 }
                              }

                              var33 = var7;
                              if (var0) {
                                 break label347;
                              }

                              var10001 = -1;
                              break;
                           }

                           a((Map<Integer, ItemStack>)var33, var10001, var1.player.containerMenu.getCarried());
                           if (!var22) {
                              for (Slot var10 : var1.player.containerMenu.slots) {
                                 if (var0) {
                                    break label328;
                                 }

                                 if (var10.container != var8) {
                                    a(var7, 1000 + var10.index, var10.getItem());
                                 }

                                 if (var0) {
                                    break;
                                 }
                              }
                           }

                           var33 = i;
                        }

                        if (var0) {
                           break label327;
                        }

                        var33.values().removeIf(var2x -> {
                           boolean var3x = iq.Mk;
                           long var4;
                           int var10000x = (var4 = var2x.until() - var21) == 0L ? 0 : (var4 < 0L ? -1 : 1);
                           if (!var3x) {
                              var10000x = var10000x < 0 ? 1 : 0;
                           }

                           return (var10000x != 0);
                        });
                     }

                     if (var3 != 0) {
                        break label260;
                     }

                     var33 = t;
                  }

                  label228:
                  if (var33 == var1.player.containerMenu) {
                     label334: {
                        var10000 = (q ? 1 : 0);
                        if (!var0) {
                           if (q != var22) {
                              break label228;
                           }

                           var35 = var7;
                           if (var0) {
                              break label334;
                           }

                           var10000 = var7.size();
                        }

                        if (var10000 != f.size()) {
                           break label228;
                        }

                        var35 = var7;
                     }

                     var36 = var35.entrySet()
                        .stream()
                        .allMatch(var0x -> ItemStack.matches((ItemStack)var0x.getValue(), f.getOrDefault(var0x.getKey(), ItemStack.EMPTY)));
                     if (var0) {
                        break label261;
                     }

                     if (var36) {
                        var36 = true;
                        break label261;
                     }
                  }
               }

               var36 = false;
            }

            boolean var24 = var36;
            if (!var0) {
               if (var24) {
                  return;
               }

               f = new HashMap<>();
               var7.forEach((var0x, var1x) -> f.put(var0x, var1x.copy()));
               t = var1.player.containerMenu;
               q = var22;
            }

            HashMap var25 = new HashMap();
            Map var37 = var7;
            if (!var0) {
               var7.forEach((var1x, var2x) -> {
                  boolean var3x;
                  String var4;
                  f.z var5x;
                  int var8x;
                  label35: {
                     var4 = b_.E(var2x);
                     boolean var10000x = iq.Mk;
                     var5x = h.get(var1x);
                     var3x = var10000x;
                     ItemStack var7x = var2x;
                     if (!var3x) {
                        if (!b_.s(var2x)) {
                           var8x = 0;
                           break label35;
                        }

                        var7x = var2x;
                     }

                     var8x = var7x.getCount();
                  }

                  int var6x = var8x;
                  if (!var3x) {
                     if (var6x > 0) {
                        if (var3x) {
                           return;
                        }

                        if (var5x != null) {
                           if (var3x) {
                              return;
                           }

                           if (var5x.item().equals(var4)) {
                              var6x = Math.min(var6x, var5x.purchased());
                           }
                        }
                     }

                     var25.put(var1x, new f.z(var4, var2x.getCount(), var6x));
                  }
               });
               if (var3 != 0) {
                  h.entrySet().removeIf(var1x -> {
                     boolean var2x = iq.Mk;
                     int var10000x = (var25.containsKey(var1x.getKey()) ? 1 : 0);
                     if (!var2x) {
                        if (var10000x != 0) {
                           var10000x = (((f.z)var25.get(var1x.getKey())).item().equals(var1x.getValue().item()) ? 1 : 0);
                           if (var2x != false) {
                              return var10000x;
                           }

                           if (var10000x != 0) {
                              var10000x = ((f.z)var25.get(var1x.getKey())).count();
                              if (var2x) {
                                 return (var10000x != 0);
                              }

                              if (var10000x == var1x.getValue().count()) {
                                 return false;
                              }
                           }
                        }

                        var10000x = 1;
                     }

                     return (var10000x != 0);
                  });
               }

               var37 = h;
            }

            byte var10002;
            label207: {
               label336: {
                  var10002 = var3;
                  if (!var0) {
                     if (var3 != 0) {
                        break label336;
                     }

                     long var44;
                     var10002 = (byte)((var44 = var21 - M) == 0L ? 0 : (var44 < 0L ? -1 : 1));
                  }

                  if (var0) {
                     break label207;
                  }

                  if (var10002 < 0) {
                     var10002 = 1;
                     break label207;
                  }
               }

               var10002 = 0;
            }

            Map var11 = com.larpclient.loader.features.q3.f.E(var37, var25, (var10002 != 0));
            i.values().removeIf(var2x -> {
               boolean var3x = iq.Mk;
               long var4;
               int var10000x = (var4 = var2x.until() - var21) == 0L ? 0 : (var4 < 0L ? -1 : 1);
               if (!var3x) {
                  var10000x = var10000x < 0 ? 1 : 0;
               }

               return (var10000x != 0);
            });
            Iterator var12 = new TreeMap(var11).entrySet().iterator();

            while (true) {
               if (var12.hasNext()) {
                  Entry var13 = (Entry)var12.next();
                  if (var0) {
                     break;
                  }

                  f.z var14 = (f.z)var13.getValue();
                  iu.u var15 = i.get(var14.item());
                  Object var38 = var15;
                  if (!var0) {
                     if (var15 == null) {
                        continue;
                     }

                     var38 = h.get(var13.getKey());
                  }

                  int var43;
                  label190: {
                     label189: {
                        label338: {
                           f.z var16 = (f.z)var38;
                           var39 = var14.count();
                           var42 = var16;
                           if (!var0) {
                              if (var16 == null) {
                                 break label338;
                              }

                              var42 = var16;
                           }

                           if (var0) {
                              break label189;
                           }

                           if (var42.item().equals(var14.item())) {
                              var42 = var16;
                              break label189;
                           }
                        }

                        var43 = 0;
                        break label190;
                     }

                     var43 = var42.count();
                  }

                  label339: {
                     int var17 = var39 - var43;
                     int var18 = Math.min(Math.max(0, var17), Math.min(var15.count(), var14.count() - var14.purchased()));
                     if (!var0) {
                        if (var18 <= 0) {
                           continue;
                        }

                        if (var0) {
                           break label339;
                        }

                        var11.put((Integer)var13.getKey(), new f.z(var14.item(), var14.count(), var14.purchased() + var18));
                     }

                     if (var18 == var15.count()) {
                        i.remove(var14.item());
                        if (!var0) {
                           break label339;
                        }
                     }

                     i.put(var14.item(), new iu.u(var15.count() - var18, var15.until()));
                  }

                  if (!var0) {
                     continue;
                  }
               }

               var7.forEach((var1x, var2x) -> {
                  boolean var3x = iq.Mk;
                  int var10001x = ((f.z)var11.get(var1x)).purchased();
                  if (!var3x) {
                     var10001x = var10001x == var2x.getCount() ? 1 : 0;
                  }

                  b_.a(var2x, (var10001x != 0));
               });
               break;
            }

            boolean var40 = var11.equals(h);
            if (!var0) {
               var40 = !var40;
            }

            label155: {
               boolean var26 = var40;
               h = var11;
               boolean var27 = l(var1);
               var40 = var26;
               if (!var0) {
                  if (var26) {
                     break label155;
                  }

                  var40 = var27;
               }

               if (!var40) {
                  return;
               }
            }

            u();
            return;
         }

         n = null;
         h.clear();
         i.clear();
         M = 0L;
         f = Map.of();
         t = null;
      }
   }

   private static void u() {
      try {
         Files.createDirectories(U.getParent());
         List var0 = h.entrySet()
            .stream()
            .filter(var0x -> {
               boolean var1x = iq.Mk;
               Object var10000 = var0x.getKey();
               if (!var1x) {
                  if (var10000 >= 1000) {
                     return false;
                  }

                  var10000 = var0x.getValue();
               }

               int var2 = ((f.z)var10000).purchased();
               return (boolean)(var1x ? (var2 != 0) : var2 > 0);
            })
            .map(var0x -> var0x.getKey() + "\t" + var0x.getValue().item() + "\t" + var0x.getValue().count() + "\t" + var0x.getValue().purchased())
            .sorted()
            .toList();
         q0.k(U, String.join("\n", var0));
      } catch (IOException var1) {
         gw.b(a(-13763, 26555), a(-13764, 11402), new Object[]{var1});
      }
   }

   private static boolean l(Minecraft var0) {

      f.z var14 = null;
      boolean var1 = iq.Mk;
      Minecraft var10000 = var0;
      if (!var1) {
         if (var0.gameMode == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.player.containerMenu != var0.player.inventoryMenu) {
            return false;
         }

         var10000 = var0;
      }

      boolean var10 = var10000.player.inventoryMenu.getCarried().isEmpty();
      if (var1) {
         return var10;
      }

      if (var10) {
         Iterator var2 = new TreeMap<>(h).entrySet().iterator();

         label115:
         while (true) {
            int var11;
            if (var2.hasNext()) {
               Entry var3 = (Entry)var2.next();
               var11 = (Integer)var3.getKey();
               if (!var1) {
                  int var4 = var11;
                  Object var12 = var3.getValue();

                  f.z var5;
                  int var6;
                  label109:
                  while (true) {
                     var5 = (f.z)var12;
                     int var13 = var4;
                     if (!var1) {
                        if (var4 < 0) {
                           continue label115;
                        }

                        var13 = var4;
                     }

                     label136: {
                        if (!var1) {
                           if (var13 >= 36) {
                              continue label115;
                           }

                           var14 = var5;
                           if (var1) {
                              break label136;
                           }

                           var13 = var5.purchased();
                        }

                        if (var13 <= 0) {
                           continue label115;
                        }

                        var14 = var5;
                     }

                     var13 = var14.purchased();
                     if (!var1) {
                        if (var13 >= var5.count()) {
                           continue label115;
                        }

                        var13 = -1;
                     }

                     var6 = var13;
                     int var7 = 0;

                     while (true) {
                        if (var7 >= 36) {
                           break label109;
                        }

                        var12 = var0.player;
                        if (var1) {
                           break;
                        }

                        label104: {
                           var13 = (var0.player.getInventory().getItem(var7).isEmpty() ? 1 : 0);
                           if (!var1) {
                              if (var13 == 0) {
                                 break label104;
                              }

                              var13 = var7;
                           }

                           var6 = var13;
                           if (!var1) {
                              break label109;
                           }
                        }

                        var7++;
                        if (var1) {
                           break label109;
                        }
                     }
                  }

                  int var17 = var6;
                  if (!var1) {
                     if (var6 < 0) {
                        return false;
                     }

                     var17 = var4;
                  }

                  if (!var1) {
                     if (var17 < 9) {
                        var17 = var4 + 36;
                     }
                  }

                  if (!var1) {
                     if (var6 < 9) {
                        var17 = var6 + 36;
                     }
                  }

                  var17 = iq.N().s(var4);
                  if (!var1) {
                     if (var17 != 0) {
                        continue;
                     }

                     var17 = var6;
                  }

                  int var9 = var17;
                  return ra.u(a(-13767, -28985), ra.m(var4, var9, var5.purchased(), var5.count()), () -> {
                     b_.a(var0.player.getInventory().getItem(var9), true);
                     h.put(var4, new f.z(var5.item(), var5.count() - var5.purchased(), 0));
                     h.put(var9, new f.z(var5.item(), var5.purchased(), var5.purchased()));
                     f = Map.of();
                     u();
                  }, () -> {
                     f = Map.of();
                     M = 0L;
                  });
               }
            } else {
               var11 = 0;
            }

            return (var11 != 0);
         }
      } else {
         return false;
      }
   }

   private static void a(Map<Integer, ItemStack> var0, int var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      ItemStack var10000 = var2;
      if (!var3) {
         if (var2.isEmpty()) {
            return;
         }

         var10000 = var2;
      }

      String var4 = var10000.getItem().builtInRegistryHolder().key().identifier().toString();
      if (!var3 && iq.N().k(var2.getItem()) != null) {
         var0.put(var1, var2);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record u(int count, long until) {
   }
}
