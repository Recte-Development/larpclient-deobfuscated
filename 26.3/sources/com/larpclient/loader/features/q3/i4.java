package com.larpclient.loader.features.q3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapId;

public final class i4 {
   private static  i4 k;
   private final List<Integer> h = new ArrayList<>();
   private final List<Integer> A = new ArrayList<>();
   private final Deque<com.larpclient.loader.features.q3.i4.p> E = new ArrayDeque<>();
   private final Map<Integer, Integer> D = new HashMap<>();
   private Map<Integer, Integer> a;
   private Map<String, Integer> B = new HashMap<>();
   private i4.l W = i4.l.h;
   private int d = -1;
   private boolean p;
   private boolean o;
   private int v;
   private static  String[] b;
   private static  String[] c;

   private i4() {
   }

   public static i4 Z() {
      return k;
   }

   public void w(Minecraft var1, ir var2) {
      com.larpclient.loader.features.q3.i4.p var8 = null;
      boolean var3 = iq.Mk;
      i4 var10000 = this;
      if (!var3) {
         if (!this.p) {
            this.S(var1);
         }

         var10000 = this;
      }

      int var4;
      label61: {
         var4 = var10000.f() + this.E.size();
         int var7 = var4;
         if (!var3) {
            if (var4 == 0) {
               var8 = ((com.larpclient.loader.features.q3.i4.p)null).z;
               break label61;
            }

            var7 = var4;
         }

         var8 = var7 == 1
            ? ((com.larpclient.loader.features.q3.i4.p)null).G
            : (this.W == ((i4.l)null).I ? ((com.larpclient.loader.features.q3.i4.p)null).G : ((com.larpclient.loader.features.q3.i4.p)null).z);
      }

      com.larpclient.loader.features.q3.i4.p var5 = var8;
      var10000 = this;
      if (!var3) {
         this.E.addLast(var5);
         if (var2.isSwapBusy()) {
            return;
         }

         var10000 = this;
      }

      int var6 = var10000.d;
      this.G(var2);
      if (var4 >= 2 && var5 == ((com.larpclient.loader.features.q3.i4.p)null).G && this.W == ((i4.l)null).I && ((com.larpclient.loader.features.q3.ic)null).S().q) {
         int var10001 = var6;
         if (!var3) {
            var10001 = var6 >= 1 ? var6 : this.h(var2);
         }

         this.d = var10001;
         if (!var3) {
            if (this.d < 1) {
               return;
            }

            var2.queueForce(this.d);
         }

         this.o = true;
      }
   }

   public void U(Minecraft var1, ir var2, boolean var3) {
      boolean var4 = iq.Mk;
      label94:
      if (var3) {
         Minecraft var10000 = var1;
         if (!var4) {
            if (var1 == null) {
               break label94;
            }

            var10000 = var1;
         }

         if (var10000.player != null) {
            if (var2.isSwapBusy()) {
               return;
            }

            Map var5 = this.n(var1);
            Map var6 = this.T(var1);
            i4 var11 = this;
            if (!var4) {
               if (this.a == null) {
                  this.a = new HashMap<>(var5);
                  this.B = new HashMap<>(var6);
                  return;
               }

               var11 = this;
            }

            label82:
            if (!var4) {
               if (var11.p) {
                  var11 = this;
                  if (var4) {
                     break label82;
                  }

                  if (!this.E.isEmpty()) {
                     label76:
                     for (Object var12 : var5.entrySet()) {
                        Entry var8 = (Entry)var12;
                        if (var4) {
                           return;
                        }

                        int var9 = Math.max(0, (Integer)var8.getValue() - this.a.getOrDefault(var8.getKey(), 0));

                        while (var9-- > 0) {
                           i4 var14 = this;
                           if (!var4) {
                              if (var4) {
                                 continue label76;
                              }

                              if (this.E.isEmpty()) {
                                 break;
                              }

                              var14 = this;
                           }

                           label68: {
                              int var10 = var14.X(var1, var2, (Integer)var8.getKey(), var6);
                              int var15 = var10;
                              if (!var4) {
                                 if (var10 < 1) {
                                    break label68;
                                 }

                                 var15 = var10;
                              }

                              if (var15 <= 9) {
                                 this.F(this.E.removeFirst(), var10, (Integer)var8.getKey());
                              }
                           }

                           if (var4) {
                              break;
                           }
                        }

                        if (var4) {
                           break;
                        }
                     }
                  }
               }

               this.a = new HashMap<>(var5);
               this.B = new HashMap<>(var6);
               this.X(var2, var5);
               var11 = this;
            }

            var11.x(var2);
            return;
         }
      }

      this.r(var2);
   }

   private void X(ir var1, Map<Integer, Integer> var2) {
      boolean var3 = iq.Mk;
      int var10000 = this.f();
      if (!var3) {
         if (var10000 <= 0) {
            this.v = 0;
            return;
         }

         var10000 = 0;
      }

      int var4 = var10000;
      Iterator var5 = this.D.entrySet().iterator();

      while (true) {
         if (var5.hasNext()) {
            Entry var6 = (Entry)var5.next();
            if (var3) {
               break;
            }

            int var7 = var2.getOrDefault(var6.getKey(), 0);
            var4 += Math.min((Integer)var6.getValue(), var7);
            if (!var3) {
               continue;
            }
         }

         int var10001 = var4;
         if (!var3) {
            var10001 = var4 <= 0 ? this.v + 1 : 0;
         }

         this.v = var10001;
         break;
      }

      i4 var8 = this;
      if (!var3) {
         if (this.v < 6) {
            return;
         }

         var8 = this;
      }

      var8.K(var1, var2);
   }

   public void d(ir var1) {
      this.G(var1);

      this.W = switch (this.W) {
         case h -> i4.l.I;
         case I -> i4.l.h;
      };
      this.x(var1);
   }

   public void k(String var1, ir var2) {
      int var7 = 0;
      boolean var3 = iq.Mk;
      String var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10000 = var1.trim().toLowerCase(Locale.ROOT);
      }

      String var5 = var10000;
      byte var6 = -1;
      var7 = var5.hashCode();
      label61:
      if (!var3) {
         switch (var7) {
            case -985752863:
               var7 = (byte)((byte)(var5.equals("player") ? 1 : 0) ? 1 : 0);
               if (var3) {
                  break label61;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 0;
               if (!var3) {
                  break;
               }
            case -1335779815:
               var7 = (byte)((byte)(var5.equals("dealer") ? 1 : 0) ? 1 : 0);
               if (var3) {
                  break label61;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 1;
               if (!var3) {
                  break;
               }
            case 109935:
               var7 = (byte)((byte)(var5.equals("off") ? 1 : 0) ? 1 : 0);
               if (var3) {
                  break label61;
               }

               if (var7 != 0) {
                  var6 = 2;
               }
         }

         var7 = var6;
      }
      i4.l var4 = switch (var7) {
         case 0 -> i4.l.h;
         case 1 -> i4.l.I;
         case 2 -> i4.l.h;
         default -> null;
      };
      i4.l var9 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var9 = var4;
      }

      if (var9 != this.W) {
         this.G(var2);
         this.W = var4;
         this.x(var2);
      }
   }

   private void x(ir var1) {
      int var4 = 0;
      boolean var2;
      i4 var3;
      label62: {
         var2 = iq.Mk;
         boolean var10000 = var1.isSwapBusy();
         if (!var2) {
            if (var10000) {
               return;
            }

            var3 = this;
            if (var2) {
               break label62;
            }

            var10000 = this.E.isEmpty();
         }

         if (!var10000) {
            return;
         }

         var3 = this;
      }

      label64: {
         label65: {
            label44: {
               label43:
               if (!var2) {
                  if (var3.W == i4.l.I) {
                     var3 = this;
                     if (var2) {
                        break label43;
                     }

                     if (this.f() >= 2) {
                        var4 = (ic.S().q ? 1 : 0);
                        if (var2) {
                           break label65;
                        }

                        if (var4 != 0) {
                           break label44;
                        }
                     }
                  }

                  var3 = this;
               }

               var3.d = -1;
               if (!var2) {
                  return;
               }
            }

            var3 = this;
            if (var2) {
               break label64;
            }

            var4 = this.d;
         }

         if (var4 >= 1) {
            return;
         }

         var3 = this;
      }

      var3.d = this.h(var1);
   }

   private void S(Minecraft var1) {
      boolean var10000 = iq.Mk;
      ir.Q().t();
      boolean var2 = var10000;
      this.h.clear();
      this.A.clear();
      this.D.clear();
      this.d = -1;
      this.E.clear();
      this.v = 0;
      this.p = true;
      this.o = false;
      Minecraft var3 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var3 = var1;
      }

      if (var3.player != null) {
         this.a = this.n(var1);
         this.B = this.T(var1);
      }
   }

   private void F(com.larpclient.loader.features.q3.i4.p var1, int var2, int var3) {
      label17: {
         label16: {
            boolean var4 = iq.Mk;
            ir.Q().J(var2, var3);
            if (!var4) {
               if (var1 != ((com.larpclient.loader.features.q3.i4.p)null).z) {
                  break label16;
               }

               this.h.add(var2);
            }

            if (!var4) {
               break label17;
            }
         }

         this.A.add(var2);
      }

      this.D.merge(var3, 1, Integer::sum);
      this.o = false;
      this.d = -1;
   }

   private int h(ir var1) {
      ir var11 = null;
      int var10000 = (iq.Mk ? 1 : 0);
      int var3 = t(this.h);
      int var4 = t(this.A);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 <= 9) {
            if (var2) {
               return var4;
            }

            if (var4 < 9) {
               ArrayList var5 = new ArrayList();
               ArrayList var6 = new ArrayList();
               int var7 = -1;
               int var8 = 1;

               while (true) {
                  if (var8 <= 9) {
                     var11 = var1;
                     if (var2) {
                        break;
                     }

                     label69:
                     if (var1.getTemplateForValue(var8) != null) {
                        int var9 = var4 + var8;
                        var10000 = var9;
                        if (!var2) {
                           if (var9 > 9) {
                              break label69;
                           }

                           var10000 = var3;
                        }

                        label76:
                        if (!var2) {
                           if (var10000 >= 1) {
                              var10000 = var9;
                              if (var2) {
                                 break label76;
                              }

                              if (var9 >= var3) {
                                 var5.add(var8);
                              }
                           }

                           var10000 = var9;
                        }

                        if (!var2) {
                           if (var10000 > var7) {
                              var7 = var9;
                              var6.clear();
                              var6.add(var8);
                              if (!var2) {
                                 break label69;
                              }
                           }

                           var10000 = var9;
                        }

                        if (!var2 && var10000 == var7) {
                           var6.add(var8);
                        }
                     }

                     var8++;
                     if (!var2) {
                        continue;
                     }
                  }

                  var11 = var5;
                  if (!var2) {
                     if (!var5.isEmpty()) {
                        return (Integer)var5.get(ThreadLocalRandom.current().nextInt(var5.size()));
                     }

                     var11 = var6;
                  }

                  if (!var2) {
                     if (var11.isEmpty()) {
                        return -1;
                     }

                     var11 = var6.get(ThreadLocalRandom.current().nextInt(var6.size()));
                  }
                  break;
               }

               return (Integer)var11;
            }
         }

         var10000 = -1;
      }

      return var10000;
   }

   private void G(ir var1) {
      label13: {
         boolean var2 = iq.Mk;
         ir var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label13;
            }

            var10000 = var1;
         }

         var10000.clearQueue();
      }

      this.o = false;
      this.d = -1;
   }

   private void r(ir var1) {
      var1.t();
      this.G(var1);
      this.h.clear();
      this.A.clear();
      this.D.clear();
      this.a = null;
      this.B.clear();
      this.E.clear();
      this.v = 0;
      this.p = false;
   }

   private Map<Integer, Integer> n(Minecraft var1) {
      HashMap var3 = new HashMap();
      int var4 = 0;
      boolean var2 = iq.Mk;

      HashMap var10000;
      Minecraft var10001;
      while (true) {
         if (var4 < var1.player.getInventory().getContainerSize()) {
            var10000 = var3;
            var10001 = var1;
            if (var2) {
               break;
            }

            J(var3, var1.player.getInventory().getItem(var4));
            var4++;
            if (!var2) {
               continue;
            }
         }

         if (var1.player.containerMenu == null) {
            return var3;
         }

         var10000 = var3;
         var10001 = var1;
         break;
      }

      J(var10000, var10001.player.containerMenu.getCarried());
      return var3;
   }

   private static void J(Map<Integer, Integer> var0, ItemStack var1) {
      boolean var2 = iq.Mk;
      Object var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000.isEmpty()) {
            return;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (!var10000.is(Items.FILLED_MAP)) {
            return;
         }

         var10000 = var1.getComponents().get(DataComponents.MAP_ID);
      }

      MapId var3 = (MapId)var10000;
      if (!var2 && var3 != null) {
         var0.merge(var3.id(), var1.getCount(), Integer::sum);
      }
   }

   private Map<String, Integer> T(Minecraft var1) {
      boolean var10000 = iq.Mk;
      HashMap var3 = new HashMap();
      boolean var2 = var10000;
      int var4 = 0;

      while (var4 < var1.player.getInventory().getContainerSize()) {
         ItemStack var5 = var1.player.getInventory().getItem(var4);
         label40:
         if (!var2) {
            label38:
            if (var5 != null) {
               Object var7 = var5;
               if (!var2) {
                  if (var5.isEmpty()) {
                     break label38;
                  }

                  var7 = var5;
               }

               if (!var2) {
                  if (!var7.is(Items.FILLED_MAP)) {
                     break label38;
                  }

                  var7 = var5.getComponents().get(DataComponents.MAP_ID);
               }

               MapId var6 = (MapId)var7;
               if (var2) {
                  break label40;
               }

               if (var6 != null) {
                  var3.put("inventory[" + var4 + "]#" + var6.id(), var5.getCount());
               }
            }

            var4++;
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   private int X(Minecraft var1, ir var2, int var3, Map<String, Integer> var4) {
      int var6 = 0;
      boolean var5 = iq.Mk;

      while (true) {
         if (var6 < var1.player.getInventory().getContainerSize()) {
            ItemStack var7 = var1.player.getInventory().getItem(var6);
            label88:
            if (!var5) {
               if (var5) {
                  break;
               }

               label107:
               if (var7 != null) {
                  Object var10000 = var7;
                  if (!var5) {
                     if (var7.isEmpty()) {
                        break label107;
                     }

                     var10000 = var7;
                  }

                  if (!var5) {
                     if (!var10000.is(Items.FILLED_MAP)) {
                        break label107;
                     }

                     var10000 = var7.getComponents().get(DataComponents.MAP_ID);
                  }

                  MapId var8 = (MapId)var10000;
                  String var9 = "inventory[" + var6 + "]";
                  if (var5) {
                     break label88;
                  }

                  String var10 = var9 + "#" + var3;
                  label95:
                  if (var8 != null) {
                     var10000 = var8;
                     if (!var5) {
                        if (var8.id() != var3) {
                           break label95;
                        }

                        var10000 = var4.getOrDefault(var10, 0);
                     }

                     int var14 = (Integer)var10000;
                     if (var5) {
                        return var14;
                     }

                     if (var14 > this.B.getOrDefault(var10, 0)) {
                        return var2.z(var9, var7);
                     }
                  }
               }

               var6++;
            }

            if (!var5) {
               continue;
            }
         }

         var6 = 0;
         break;
      }

      while (var6 < var1.player.getInventory().getContainerSize()) {
         ItemStack var11 = var1.player.getInventory().getItem(var6);
         label72:
         if (!var5) {
            label70:
            if (var11 != null) {
               Object var15 = var11;
               if (!var5) {
                  if (var11.isEmpty()) {
                     break label70;
                  }

                  var15 = var11;
               }

               if (!var5) {
                  if (!var15.is(Items.FILLED_MAP)) {
                     break label70;
                  }

                  var15 = var11.getComponents().get(DataComponents.MAP_ID);
               }

               MapId var12 = (MapId)var15;
               if (var5) {
                  break label72;
               }

               if (var12 != null) {
                  int var16 = var12.id();
                  if (var5) {
                     return var16;
                  }

                  if (var16 == var3) {
                     return var2.z("inventory[" + var6 + "]", var11);
                  }
               }
            }

            var6++;
         }

         if (var5) {
            break;
         }
      }

      return -1;
   }

   private void K(ir var1, Map<Integer, Integer> var2) {
      this.G(var1);
      this.h.clear();
      this.A.clear();
      this.D.clear();
      this.E.clear();
      this.v = 0;
      this.p = false;
      this.a = new HashMap<>(var2);
      this.B = this.T(Minecraft.getInstance());
   }

   private String N(List<Integer> var1) {
      boolean var2 = iq.Mk;
      if (var1.isEmpty()) {
         return "-";
      }

      StringBuilder var3 = new StringBuilder();
      Iterator var4 = var1.iterator();

      while (true) {
         if (var4.hasNext()) {
            int var5 = (Integer)var4.next();
            if (!var2) {
               if (var2) {
                  break;
               }

               if (!var3.isEmpty()) {
                  var3.append(", ");
               }

               var3.append(var5);
            }

            if (!var2) {
               continue;
            }
         }

         StringBuilder var10000 = var3.append(" = ");
         if (var2) {
            return var10000.toString();
         }

         var10000.append(t(var1));
         break;
      }

      if (t(var1) > 9) {
         var3.append(" BUST");
      }

      return var3.toString();
   }

   private int f() {
      return this.D.values().stream().mapToInt(Integer::intValue).sum();
   }

   private static int t(List<Integer> var0) {

      int var2 = 0;
      boolean var1 = iq.Mk;
      Iterator var3 = var0.iterator();

      int var10000;
      while (true) {
         if (var3.hasNext()) {
            var10000 = (Integer)var3.next();
            if (var1) {
               break;
            }

            int var4 = var10000;
            var2 += var4;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public int A() {
      return t(this.h);
   }

   public int D() {
      return t(this.A);
   }

   public String i() {
      return this.N(this.h);
   }

   public String w() {
      return this.N(this.A);
   }

   public int O() {
      return this.d;
   }

   public int x() {
      int var10000 = (iq.Mk ? 1 : 0);
      int var2 = ir.Q().getPendingValue();
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         var10000 = var2 >= 1 ? var2 : this.d;
      }

      return var10000;
   }

   public String D$String() {
      return this.W.name().toLowerCase(Locale.ROOT);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum l {
      h(),
      I();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum p { G, z }
}
