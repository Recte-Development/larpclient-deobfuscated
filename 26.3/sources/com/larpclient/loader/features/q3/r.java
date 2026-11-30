package com.larpclient.loader.features.q3;

import com.larpclient.hh;
import com.larpclient.kt;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

@Environment(EnvType.CLIENT)
public final class r {
   private static  Item[] R;
   private static  String a;
   private static  String S;
   private static  r T;
   public Item y;
   public Item h;
   public boolean V;
   private final Item[] L = new Item[9];
   private final Item[] b = new Item[9];
   private final ItemStack[] d = new ItemStack[9];
   private final ItemStack[] K = new ItemStack[9];
   private boolean A;
   private boolean x;
   private long i;
   private r.u X;
   private String m;
   private String o;
   private final ro e = new ro();
   private boolean G;
   private boolean I;
   private static  String[] c;
   private static  String[] f;

   private r() {
      this.y = Items.APPLE;
      this.h = Items.DIAMOND;
      this.V = false;

      for (int var1 = 0; var1 < R.length; var1++) {
         this.L[var1] = R[var1];
         this.b[var1] = R[var1];
         this.d[var1] = new ItemStack(R[var1]);
         this.K[var1] = new ItemStack(R[var1]);
      }

      this.A = true;
      this.x = false;
      this.X = r.u.J;
      this.m = a(21744, -16708);
      this.o = a(21749, 2175);
   }

   public static r w() {
      return T;
   }

   public r.u y() {
      return this.X;
   }

   public String W() {
      return this.X.f();
   }

   public String N() {
      boolean var1 = iq.Mk;
      r var10000 = this;
      if (!var1) {
         if (!this.V) {
            return a(21745, 30736);
         }

         var10000 = this;
      }

      return var10000.W();
   }

   public String A() {
      return this.X.R();
   }

   public boolean a(r.u var1) {
      r var3;
      label24: {
         boolean var2 = iq.Mk;
         r.u var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return false;
            }

            var3 = this;
            if (var2) {
               break label24;
            }

            var10000 = this.X;
         }

         if (var10000 == var1) {
            return false;
         }

         this.X = var1;
         var3 = this;
      }

      var3.o();
      hh.Q(a(21747, 26804), "Visual winner target switched to " + var1.R());
      return true;
   }

   public boolean a(String var1) {
      int var5 = 0;
      boolean var2 = iq.Mk;
      String var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1.trim().toLowerCase(Locale.ROOT);
      }

      String var3 = var10000;
      byte var4 = -1;
      var5 = var3.hashCode();
      label43:
      if (!var2) {
         switch (var5) {
            case 3208616:
               var5 = (byte)(var3.equals(a(21746, -7877)) ? 1 : 0);
               if (var2) {
                  break label43;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (!var2) {
                  break;
               }
            case -816631278:
               var5 = (byte)(var3.equals(a(21751, 15594)) ? 1 : 0);
               if (var2) {
                  break label43;
               }

               if (var5 != 0) {
                  var4 = 1;
               }
         }

         var5 = var4;
      }

      if (!var2) {
         switch (var5) {
            case 0:
               var5 = (byte)(this.a(r.u.J) ? 1 : 0);
               break;
            case 1:
               var5 = (byte)(this.a(r.u.Y) ? 1 : 0);
               break;
            default:
               var5 = 0;
         }
      }

      return (boolean)(var5 != 0);
   }

   public void A$V() {
      boolean var1 = iq.Mk;
      r.u var10001 = this.X;
      if (!var1) {
         var10001 = this.X == r.u.J ? r.u.Y : r.u.J;
      }

      this.a(var10001);
   }

   public boolean d() {
      return this.A;
   }

   public long E() {
      return this.i;
   }

   public boolean f(boolean var1) {
      boolean var2 = iq.Mk;
      r var10000 = this;
      if (!var2) {
         if (this.A == var1) {
            return false;
         }

         var10000 = this;
      }

      var10000.A = var1;
      if (!var2) {
         if (var1) {
            int var3 = 0;

            while (var3 < this.L.length) {
               this.b[var3] = this.L[var3];
               this.K[var3] = R(this.d[var3]);
               if (var2) {
                  return true;
               }

               var3++;
               if (var2) {
                  break;
               }
            }
         }

         this.i++;
         this.o();
      }

      return true;
   }

   public boolean w$Z() {
      return this.x;
   }

   public void c(boolean var1) {
      this.x = var1;
   }

   public String x() {
      return this.m;
   }

   public void Z(String var1) {
      String var2 = C(var1);
      if (var2 != null) {
         this.m = var2;
      }
   }

   public String k() {
      return this.o;
   }

   public void x(String var1) {
      String var2 = C(var1);
      if (var2 != null) {
         this.o = var2;
      }
   }

   public Item P(boolean var1, int var2) {
      boolean var3 = iq.Mk;
      int var10000 = var2;
      if (!var3) {
         if (var2 < 0) {
            return Items.PAPER;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 >= this.L.length) {
            return Items.PAPER;
         }

         var10000 = (this.A ? 1 : 0);
      }

      if (!var3) {
         if (var10000 != 0) {
            return this.L[var2];
         }

         var10000 = (var1 ? 1 : 0);
      }

      return var10000 != 0 ? this.L[var2] : this.b[var2];
   }

   public ItemStack z(boolean var1, int var2) {
      net.minecraft.world.item.ItemStack var5 = null;
      boolean var3 = iq.Mk;
      int var10000 = var2;
      if (!var3) {
         if (var2 < 0) {
            return ItemStack.EMPTY;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 >= this.d.length) {
            return ItemStack.EMPTY;
         }

         var10000 = (this.A ? 1 : 0);
      }

      label24: {
         if (!var3) {
            if (var10000 != 0) {
               var5 = this.d[var2];
               break label24;
            }

            var10000 = (var1 ? 1 : 0);
         }

         var5 = var10000 != 0 ? this.d[var2] : this.K[var2];
      }

      ItemStack var4 = var5;
      return R(var4);
   }

   public boolean G(boolean var1) {
      net.minecraft.world.item.ItemStack var6 = null;
      int var3 = 0;
      boolean var2 = iq.Mk;

      boolean var5;
      while (true) {
         if (var3 < R.length) {
            label33: {
               r var10000 = this;
               if (!var2) {
                  var5 = this.A;
                  if (var2) {
                     break;
                  }

                  if (!this.A && !var1) {
                     var6 = this.K[var3];
                     break label33;
                  }

                  var10000 = this;
               }

               var6 = var10000.d[var3];
            }

            ItemStack var4 = var6;
            if (!var2) {
               if (!o(var4, new ItemStack(R[var3]))) {
                  return true;
               }

               var3++;
            }

            if (!var2) {
               continue;
            }
         }

         var5 = false;
         break;
      }

      return var5;
   }

   public void E(boolean var1, int var2, Item var3) {
      boolean var4 = iq.Mk;
      int var10000 = var2;
      if (!var4) {
         if (var2 < 0) {
            return;
         }

         var10000 = var2;
      }

      if (var10000 < this.L.length) {
         Item var5 = var3;
         if (!var4) {
            if (var3 == null) {
               return;
            }

            var5 = var3;
         }

         if (var5 != Items.AIR) {
            this.e(var1, var2, new ItemStack(var3));
            return;
         }
      }
   }

   public boolean e(boolean var1, int var2, ItemStack var3) {
      r var12 = null;
      boolean var4 = iq.Mk;
      int var10000 = var2;
      if (!var4) {
         if (var2 >= 0) {
            if (var4) {
               return (var2 != 0);
            }

            label121:
            if (var2 < this.L.length) {
               ItemStack var9 = var3;
               if (!var4) {
                  if (var3 == null) {
                     break label121;
                  }

                  var9 = R(var3);
               }

               label109: {
                  label131: {
                     ItemStack var5 = var9;
                     boolean var10 = this.A;
                     if (!var4) {
                        if (this.A) {
                           var10 = o(this.d[var2], var5);
                           label103:
                           if (!var4) {
                              if (var10) {
                                 var10 = o(this.K[var2], var5);
                                 if (var4) {
                                    break label103;
                                 }

                                 if (var10) {
                                    var10 = false;
                                    break label103;
                                 }
                              }

                              var10 = true;
                           }

                           boolean var6 = var10;
                           if (!var4) {
                              if (!var6) {
                                 return false;
                              }

                              this.d[var2] = var5;
                              var12 = this;
                              if (var4) {
                                 break label109;
                              }

                              this.K[var2] = R(var5);
                           }

                           if (var5.isEmpty()) {
                              break label131;
                           }

                           this.L[var2] = var5.getItem();
                           this.b[var2] = var5.getItem();
                           if (!var4) {
                              break label131;
                           }
                        }

                        var10 = var1;
                     }

                     if (!var4) {
                        if (var10) {
                           var10 = o(this.d[var2], var5);
                           if (!var4) {
                              var10 = !var10;
                           }

                           boolean var7 = var10;
                           if (!var4) {
                              if (!var7) {
                                 return false;
                              }

                              this.d[var2] = var5;
                              if (var4) {
                                 return true;
                              }
                           }

                           if (var5.isEmpty()) {
                              break label131;
                           }

                           this.L[var2] = var5.getItem();
                           if (!var4) {
                              break label131;
                           }
                        }

                        var10 = o(this.K[var2], var5);
                     }

                     if (!var4) {
                        var10 = !var10;
                     }

                     boolean var8 = var10;
                     if (!var4) {
                        if (!var8) {
                           return false;
                        }

                        var12 = this;
                        if (var4) {
                           break label109;
                        }

                        this.K[var2] = var5;
                     }

                     if (!var5.isEmpty()) {
                        this.b[var2] = var5.getItem();
                     }
                  }

                  var12 = this;
               }

               var12.i++;
               return true;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public boolean v(boolean var1, int var2, ItemStack var3) {
      boolean var4 = iq.Mk;
      int var10000 = (var3.isEmpty() ? 1 : 0);
      if ((var4 == false)) {
         label52:
         if ((var10000 == 0)) {
            var10000 = (this.e.c() ? 1 : 0);
            if (!var4) {
               if (var10000 != 0) {
                  break label52;
               }

               var10000 = r3.w(var3.getHoverName().getString());
            }

            int var5;
            var5 = var10000;
            var10000 = var5;
            label42:
            if (!var4) {
               if (var5 > 0) {
                  var10000 = (r3.C(var3.getHoverName().getString()) ? 1 : 0);
                  if (var4) {
                     break label42;
                  }

                  if (var10000 != (var1 ? 1 : 0)) {
                     return false;
                  }
               }

               var10000 = var5;
            }

            label35: {
               if (!var4) {
                  if (var10000 >= 1) {
                     break label35;
                  }

                  var10000 = var2 + 1;
               }

               var5 = var10000;
            }

            byte var10001 = (byte)(var1 ? 1 : 0);
            if (!var4) {
               var10001 = (byte)(var1 != false ? 0 : 1);
            }

            this.e.R(var10001, var2, var5);
            return this.e((boolean)var1, var5 - 1, var3);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public void i(Minecraft var1, boolean var2, BlockPos var3) {
   }

   public void D(Minecraft var1) {
      boolean var2;
      label34: {
         var2 = iq.Mk;
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label34;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.player == null) {
               break label34;
            }

            var10000 = var1;
         }

         if (var10000.level != null) {
            i3 var3 = i3.G();
            this.e.S(var1, this, var3.W(kt.Q), var3.W(kt.f));
            this.G = this.V;
            this.e.p(var1);
            return;
         }
      }

      r var4 = this;
      if (!var2) {
         if (this.G) {
            this.e.i(var1);
         }

         var4 = this;
      }

      var4.G = false;
   }

   public void S(Minecraft var1, int var2, int var3, int var4) {
   }

   public ItemStack i(ItemEntity var1, ItemStack var2) {
      return this.V && var1 != null ? this.e.l(Minecraft.getInstance(), var1) : var2;
   }

   public ItemStack T(int var1, ItemStack var2) {
      boolean var3 = iq.Mk;
      r var10000 = this;
      if (!var3) {
         if (!this.V) {
            return var2;
         }

         var10000 = this;
      }

      return var10000.e.W(var2);
   }

   public ItemStack y(ItemStack var1) {
      boolean var2 = iq.Mk;
      r var10000 = this;
      if (!var2) {
         if (!this.V) {
            return var1;
         }

         var10000 = this;
      }

      return var10000.e.W(var1);
   }

   public ItemStack c(LivingEntity var1, ItemStack var2) {
      return this.V && var1 == Minecraft.getInstance().player ? this.e.W(var2) : var2;
   }

   private int n(Minecraft var1, DispenserMenu var2) {
      int var10000 = (iq.Mk ? 1 : 0);
      i3 var4 = i3.G();
      boolean var3 = (var10000 != 0);
      var10000 = (this.V ? 1 : 0);
      if (!var3) {
         label62:
         if (this.V) {
            Minecraft var8 = var1;
            if (!var3) {
               if (var1 == null) {
                  break label62;
               }

               var8 = var1;
            }

            label56:
            if (var8.player != null) {
               DispenserMenu var9 = var2;
               if (!var3) {
                  if (var2 != var1.player.containerMenu) {
                     break label56;
                  }

                  var9 = var2;
               }

               var10000 = var9.containerId;
               if (!var3) {
                  if (var9.containerId != var4.Z()) {
                     break label56;
                  }

                  var10000 = 0;
               }

               int var5 = var10000;

               while (true) {
                  if (var5 < 2) {
                     BlockPos var6 = this.e.b[var5];
                     if (!var3) {
                        if (var6 != null) {
                           var10000 = (var4.E(var1, var6).equals(var4.E()) ? 1 : 0);
                           if (var3) {
                              break;
                           }

                           if (var10000 != 0) {
                              var10000 = var5;
                              break;
                           }
                        }

                        var5++;
                     }

                     if (!var3) {
                        continue;
                     }
                  }

                  return -1;
               }

               return var10000;
            }
         }

         var10000 = (byte)-1;
      }

      return var10000;
   }

   public void d(Minecraft var1, DispenserMenu var2) {
      i3 var3 = i3.G();
      this.e.S(var1, this, var3.W(kt.Q), var3.W(kt.f));
      int var4 = this.n(var1, var2);
      if (var4 >= 0) {
         this.e.R(var2, var4, true);
      }
   }

   public ItemStack v(Minecraft var1, Slot var2) {
      boolean var3 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var10000.player != null && var2.container != var1.player.getInventory()) {
         AbstractContainerMenu var5 = var1.player.containerMenu;
         AbstractContainerMenu var7 = var5;
         if (!var3) {
            if (!(var5 instanceof DispenserMenu)) {
               return null;
            }

            var7 = var5;
         }

         DispenserMenu var4 = (DispenserMenu)var7;
         if (!var3) {
            int var6 = this.n(var1, var4);
            return var6 < 0 ? null : this.e.t(var1, var4, var6, var2.getContainerSlot());
         }
      }

      return null;
   }

   public boolean S(Minecraft var1, int var2, int var3, int var4, ContainerInput var5) {
      boolean var6 = iq.Mk;
      int var10000 = (this.I ? 1 : 0);
      if (!var6) {
         label138:
         if (!this.I) {
            Minecraft var14 = var1;
            if (!var6) {
               if (var1 == null) {
                  break label138;
               }

               var14 = var1;
            }

            if (!var6) {
               if (var14.player == null) {
                  break label138;
               }

               var14 = var1;
            }

            if (!var6) {
               if (var14.gameMode == null) {
                  break label138;
               }

               var14 = var1;
            }

            AbstractContainerMenu var8 = var14.player.containerMenu;
            var10000 = (var8 instanceof DispenserMenu ? 1 : 0);
            if (var6) {
               return (var10000 != 0);
            }

            if (var10000 != 0) {
               DispenserMenu var7 = (DispenserMenu)var8;
               if (var6) {
                  return (var7.containerId != 0);
               }

               if (var7.containerId == var2) {
                  if (var6) {
                     return (var3 != 0);
                  }

                  label117:
                  if (var3 >= 0) {
                     var10000 = var3;
                     if (!var6) {
                        if (var3 >= 9) {
                           break label117;
                        }

                        var10000 = this.n(var1, var7);
                     }

                     int var13 = var10000;
                     var10000 = var13;
                     if (!var6) {
                        if (var13 < 0) {
                           return false;
                        }

                        var10000 = this.e.U(var1, var7, var13, var3);
                     }

                     int var9 = var10000;
                     if (!var6) {
                        if (var9 == var3) {
                           return false;
                        }

                        this.I = true;

                        try {
                           var1.gameMode.handleContainerInput(var2, var9, var4, var5, var1.player);
                        } finally {
                           this.I = false;
                        }
                     }

                     return true;
                  }
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private void o() {
      this.e.i(Minecraft.getInstance());
      this.G = false;
   }

   private static boolean o(ItemStack var0, ItemStack var1) {
      boolean var2;
      boolean var5;
      label64: {
         label67: {
            var2 = iq.Mk;
            ItemStack var10000 = var0;
            if (!var2) {
               if (var0 == null) {
                  break label67;
               }

               var10000 = var0;
            }

            var5 = var10000.isEmpty();
            if (var2) {
               break label64;
            }

            if (!var5) {
               var5 = false;
               break label64;
            }
         }

         var5 = true;
      }

      boolean var3;
      label53: {
         label68: {
            var3 = var5;
            ItemStack var6 = var1;
            if (!var2) {
               if (var1 == null) {
                  break label68;
               }

               var6 = var1;
            }

            var5 = var6.isEmpty();
            if (var2) {
               break label53;
            }

            if (!var5) {
               var5 = false;
               break label53;
            }
         }

         var5 = true;
      }

      boolean var4;
      var4 = var5;
      var5 = var3;
      label41:
      if (!var2) {
         if (!var3) {
            var5 = var4;
            if (var2) {
               break label41;
            }

            if (!var4) {
               return ItemStack.isSameItemSameComponents(var0, var1);
            }
         }

         var5 = var3;
      }

      if (!var2) {
         var5 = var5 == var4;
      }

      return var5;
   }

   private static ItemStack R(ItemStack var0) {
      boolean var1 = iq.Mk;
      ItemStack var10000 = var0;
      if (!var1) {
         label19:
         if (var0 != null) {
            var10000 = var0;
            if (!var1) {
               if (var0.isEmpty()) {
                  break label19;
               }

               var10000 = var0;
            }

            return var10000.copyWithCount(1);
         }

         var10000 = ItemStack.EMPTY;
      }

      return var10000;
   }

   private static String C(String var0) {
      boolean var1 = iq.Mk;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0.trim();
      }

      String var2 = var10000;
      var10000 = var2;
      if (!var1) {
         if (var2.length() > 24) {
            var2 = var2.substring(0, 24);
         }

         var10000 = var2;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum u {
      J,
      Y;

      private final String I;
      private final String B;

      u(String var3, String var4) {
         this.I = var3;
         this.B = var4;
      }

      public String f() {
         return this.I;
      }

      public String R() {
         return this.B;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      u() { this("", ""); }
}
}
