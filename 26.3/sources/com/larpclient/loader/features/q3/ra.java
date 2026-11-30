package com.larpclient.loader.features.q3;

import com.larpclient.gw;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;

public final class ra {
   private static AbstractContainerMenu l;
   private static Object c;
   private static Object M;
   private static List<com.larpclient.loader.features.q3.ra.d> t;
   private static List<ItemStack> Y;
   private static ItemStack L;
   private static ItemStack O;
   private static Runnable b;
   private static Runnable k;
   private static String n;
   private static int w;
   private static int v;
   private static boolean P;
   private static  String[] a;
   private static  String[] d;

   private ra() {
   }

   public static boolean L() {
      return l != null;
   }

   public static boolean r() {
      return P;
   }

   public static void K(Runnable var0) {
      boolean var10000;
      boolean var1 = iq.Mk;
      var10000 = L();
      label41:
      if (!var1) {
         if (var10000) {
            var10000 = P;
            if (var1) {
               break label41;
            }

            if (!P) {
               return;
            }
         }

         var10000 = P;
      }

      boolean var2 = var10000;
      P = true;

      try {
         var0.run();
      } finally {
         P = var2;
      }
   }

   public static int d(int var0) {
      boolean var1 = iq.Mk;
      int var10000 = var0;
      if (!var1) {
         if (var0 == 40) {
            return 45;
         }

         var10000 = var0;
      }

      if (!var1) {
         var10000 = var10000 < 9 ? var0 + 36 : var0;
      }

      return var10000;
   }

   public static List<com.larpclient.loader.features.q3.ra.d> m(int var0, int var1, int var2, int var3) {
      ArrayList var8 = null;
      boolean var4 = iq.Mk;
      int var10000 = var0;
      if (!var4) {
         if (var0 == var1) {
            throw new IllegalArgumentException("Invalid backing transfer");
         }

         var10000 = var2;
      }

      if (!var4) {
         if (var10000 <= 0) {
            throw new IllegalArgumentException("Invalid backing transfer");
         }

         var10000 = var2;
      }

      if (!var4) {
         if (var10000 > var3) {
            throw new IllegalArgumentException("Invalid backing transfer");
         }

         var10000 = var3;
      }

      if (var10000 <= 64) {
         ArrayList var5 = new ArrayList();
         byte var7 = (byte)(var5.add(new com.larpclient.loader.features.q3.ra.d(d(var0), 0, ContainerInput.PICKUP)) ? 1 : 0);
         if (!var4) {
            if (var2 == var3) {
               var5.add(new com.larpclient.loader.features.q3.ra.d(d(var1), 0, ContainerInput.PICKUP));
               if (!var4) {
                  return var5;
               }
            }

            var7 = 0;
         }

         int var6 = var7;

         label34: {
            while (var6 < var2) {
               var8 = var5;
               if (var4) {
                  break label34;
               }

               var5.add(new com.larpclient.loader.features.q3.ra.d(d(var1), 1, ContainerInput.PICKUP));
               var6++;
               if (var4) {
                  break;
               }
            }

            var8 = var5;
         }

         var8.add(new com.larpclient.loader.features.q3.ra.d(d(var0), 0, ContainerInput.PICKUP));
         return var5;
      } else {
         throw new IllegalArgumentException("Invalid backing transfer");
      }
   }

   public static boolean u(String var0, List<com.larpclient.loader.features.q3.ra.d> var1, Runnable var2, Runnable var3) {
      boolean var10000 = iq.Mk;
      Minecraft var5 = Minecraft.getInstance();
      boolean var4 = var10000;
      Minecraft var6 = var5;
      if (!var4) {
         if (var5.player == null) {
            return false;
         }

         var6 = var5;
      }

      var10000 = B(var6.player.inventoryMenu, var0, var1, var2, var3);
      return var4 ? var10000 : var10000;
   }

   public static boolean B(AbstractContainerMenu var0, String var1, List<com.larpclient.loader.features.q3.ra.d> var2, Runnable var3, Runnable var4) {
      return I(var0, var1, var2, ItemStack.EMPTY, var3, var4);
   }

   public static boolean I(
      AbstractContainerMenu var0, String var1, List<com.larpclient.loader.features.q3.ra.d> var2, ItemStack var3, Runnable var4, Runnable var5
   ) {
      int var10000 = (iq.Mk ? 1 : 0);
      Minecraft var7 = Minecraft.getInstance();
      boolean var6 = (var10000 != 0);
      var10000 = (L() ? 1 : 0);
      if (!var6) {
         if (var10000 == 0) {
            var10000 = (var2.isEmpty() ? 1 : 0);
            if (var6 != false) {
               return (var10000 != 0);
            }

            if (var10000 == 0) {
               var10000 = var2.size();
               if (var6 != false) {
                  return (var10000 != 0);
               }

               label47:
               if (var10000 <= 132) {
                  Minecraft var9 = var7;
                  if (!var6) {
                     if (var7.player == null) {
                        break label47;
                     }

                     var9 = var7;
                  }

                  if (!var6) {
                     if (var9.gameMode == null) {
                        break label47;
                     }

                     var9 = var7;
                  }

                  AbstractContainerMenu var10 = var9.player.containerMenu;
                  if (!var6) {
                     if (var9.player.containerMenu != var0) {
                        break label47;
                     }

                     var10 = var0;
                  }

                  ItemStack var11 = var10.getCarried();
                  if (!var6) {
                     if (!var11.isEmpty()) {
                        break label47;
                     }

                     l = var0;
                     c = var7.player;
                     M = var7.level;
                     t = List.copyOf(var2);
                     v = 0;
                     w = 0;
                     b = var4;
                     k = var5;
                     n = var1;
                     var11 = var3.copy();
                  }

                  O = var11;
                  Q();
                  gw.a(a(-12789, -21493), "Transaction started: {} clicks={} container={}", new Object[]{var1, var2.size(), l.containerId});
                  return true;
               }
            }
         }

         var10000 = (byte)0;
      }

      return (var10000 != 0);
   }

   private static void Q() {
      Y = l.slots.stream().map(var0 -> var0.getItem().copy()).toList();
      L = l.getCarried().copy();
   }

   static boolean f(AbstractContainerMenu var0, List<ItemStack> var1, ItemStack var2) {
      boolean var6 = false;
      boolean var3 = iq.Mk;
      int var10000 = var0.slots.size();
      if (!var3) {
         label45:
         if (var10000 == var1.size()) {
            byte var5 = (byte)(ItemStack.matches(var0.getCarried(), var2) ? 1 : 0);
            if (!var3) {
               if (var5 == 0) {
                  break label45;
               }

               var5 = 0;
            }

            int var4 = var5;

            while (true) {
               if (var4 < var1.size()) {
                  var6 = ItemStack.matches(var0.getSlot(var4).getItem(), (ItemStack)var1.get(var4));
                  if (var3) {
                     break;
                  }

                  if (var3) {
                     return var6;
                  }

                  if (!var6) {
                     return false;
                  }

                  var4++;
                  if (!var3) {
                     continue;
                  }
               }

               var6 = true;
               break;
            }

            return var6;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public static void U() {
      label15: {
         boolean var0 = iq.Mk;
         boolean var10000 = L();
         if (!var0) {
            if (!var10000) {
               break label15;
            }

            var10000 = f(l, Y, L);
         }

         if (!var10000) {
            E("server inventory correction");
         }
      }

      g.F();
   }

   public static void w() {
      boolean var0 = iq.Mk;
      if (L()) {
         Minecraft var1 = Minecraft.getInstance();
         if (!var0) {
            label169:
            if (var1.player == c) {
               Minecraft var10000 = var1;
               if (!var0) {
                  if (var1.level != M) {
                     break label169;
                  }

                  var10000 = var1;
               }

               if (!var0) {
                  if (var10000.player.containerMenu != l) {
                     break label169;
                  }

                  var10000 = var1;
               }

               int var8 = (var10000.player.isAlive() ? 1 : 0);
               if (!var0) {
                  if (var8 == 0) {
                     break label169;
                  }

                  var8 = (iq.N().u() ? 1 : 0);
               }

               int var10001;
               label210: {
                  if (!var0) {
                     if (var8 == 0) {
                        break label169;
                     }

                     var8 = v + 1;
                     var10001 = v + 1;
                     if (var0) {
                        break label210;
                     }

                     v = var10001;
                  }

                  label183:
                  if (var8 <= 200) {
                     int var9 = (f(l, Y, L) ? 1 : 0);
                     if (!var0) {
                        if (var9 == 0) {
                           break label183;
                        }

                        var9 = w;
                     }

                     if (!var0) {
                        if (var9 == t.size()) {
                           if (!ItemStack.matches(l.getCarried(), O)) {
                              E("unexpected cursor at completion");
                              return;
                           }

                           Runnable var7 = b;
                           if (!var0) {
                              gw.a("FakeSpawner", "Transaction predicted complete: {} clicks={}", new Object[]{n, w});
                              D();
                              if (var7 != null) {
                                 var7.run();
                              }

                              g.F();
                           }

                           return;
                        }

                        var9 = 0;
                     }

                     int var2 = var9;

                     while (var2 < 4 && w < t.size()) {
                        com.larpclient.loader.features.q3.ra.d var3 = t.get(w++);
                        P = true;

                        try {
                           var1.gameMode.handleContainerInput(l.containerId, var3.slot, var3.button, var3.type, var1.player);
                        } finally {
                           P = false;
                        }

                        Q();
                        g.F();
                        var2++;
                        if (var0) {
                           break;
                        }
                     }

                     return;
                  }

                  var8 = v;
                  var10001 = 200;
               }

               E(var8 > var10001 ? "timeout" : "inventory changed");
               return;
            }

            E("owner or container changed");
         }
      }
   }

   public static void E(String var0) {
      boolean var1 = iq.Mk;
      if (L()) {
         Minecraft var2;
         Runnable var3;
         boolean var5;
         label43: {
            label47: {
               var2 = Minecraft.getInstance();
               var3 = k;
               Minecraft var10000 = var2;
               if (!var1) {
                  if (var2.player != c) {
                     break label47;
                  }

                  var10000 = var2;
               }

               if (!var1) {
                  if (var10000.level != M) {
                     break label47;
                  }

                  var10000 = var2;
               }

               if (var10000.player.containerMenu == l) {
                  var5 = true;
                  break label43;
               }
            }

            var5 = false;
         }

         boolean var4 = var5;
         gw.a("FakeSpawner", "Transaction cancelled: {} step={}/{} reason={}; native cursor recovery={}", new Object[]{n, w, t.size(), var0, var4});
         D();
         if (var4) {
            var2.player.closeContainer();
         }

         label28: {
            Runnable var6 = var3;
            if (!var1) {
               if (var3 == null) {
                  break label28;
               }

               var6 = var3;
            }

            var6.run();
         }

         g.F();
      }
   }

   private static void D() {
      l = null;
      M = null;
      c = null;
      t = List.of();
      Y = List.of();
      L = O = ItemStack.EMPTY;
      k = null;
      b = null;
      n = null;
      v = 0;
      w = 0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class d { public d(Object... args) {} 
    public static int slot(Object... args) { return 0; }

    public static <T> T button(Object... args) { return null; }

    public static <T> T type(Object... args) { return null; }

    public static int slot = 0;
}
}
