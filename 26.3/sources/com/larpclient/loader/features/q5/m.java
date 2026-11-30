package com.larpclient.loader.features.q5;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.r7;
import com.larpclient.loader.nd.c;
import com.larpclient.module.Module;
import com.larpclient.module.d0;
import com.larpclient.module.dj;
import com.larpclient.module.ds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public final class m implements com.larpclient.loader.nd {
   private c s;
   private r7 U;
   private LocalPlayer O;
   private LocalPlayer h;
   private ClientLevel X;
   private ClientLevel H;
   private int d = -1;
   private ItemStack A = ItemStack.EMPTY;
   private ItemStack n = ItemStack.EMPTY;
   private boolean Y;
   private boolean T;
   private static  String[] a;
   private static  String[] b;

   public void attach(c var1) {
      this.s = var1;
      this.U = new r7(var1.module());
   }

   private static Minecraft Z() {
      return Minecraft.getInstance();
   }

   private boolean a() {
      int var10000 = (e.d ? 1 : 0);
      LivingEntity var2 = dj.i();
      boolean var1 = (var10000 != 0);
      if (var2 != null) {
         double var4;
         var10000 = (var4 = Z().player.getEyePosition().distanceTo(var2.position()) - this.s.distance()) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
         if (var1) {
            return (var10000 != 0);
         }

         if (var10000 < 0) {
            return true;
         }
      }

      return false;
   }

   public boolean holds() {
      m var4 = null;
      int var10000 = (e.d ? 1 : 0);
      Minecraft var2 = Z();
      boolean var1 = (var10000 != 0);
      var10000 = (this.u() ? 1 : 0);
      if (!var1) {
         if ((var10000 == 0)) {
            return false;
         }

         var10000 = (pk.G() ? 1 : 0);
      }

      if (!var1) {
         if ((var10000 == 0)) {
            return false;
         }

         var10000 = (var2.player.isPassenger() ? 1 : 0);
      }

      label63: {
         if (!var1) {
            if (var10000 != 0) {
               return false;
            }

            var4 = this;
            if (var1) {
               break label63;
            }

            var10000 = (this.a() ? 1 : 0);
         }

         if ((var10000 == 0)) {
            return false;
         }

         var4 = this;
      }

      var10000 = var4.d;
      if (!var1) {
         if (var4.d >= 0) {
            byte var6 = (byte)(this.x() ? 1 : 0);
            if (var1) {
               return (var6 != 0);
            }

            if (var6 != 0) {
               return true;
            }
         }

         var10000 = (var2.player.isFallFlying() ? 1 : 0);
      }

      return (boolean)(var1 ? (var10000 != 0) : var10000 != 0);
   }

   public void enable() {
      this.Y = false;
      this.T = false;
      this.a$V();
      this.O = Z().player;
      this.X = Z().level;
   }

   private boolean u() {
      boolean var10000 = e.d;
      Minecraft var2 = Z();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.player == null) {
            return false;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.level == null) {
            return false;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.player != this.O) {
            return false;
         }

         var3 = var2;
      }

      return var3.level == this.X;
   }

   private boolean x() {
      boolean var10000 = e.d;
      Minecraft var2 = Z();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.player == null) {
            return false;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.level == null) {
            return false;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.player != this.h) {
            return false;
         }

         var3 = var2;
      }

      return var3.level == this.H;
   }

   public void disable() {
      m var2;
      label39: {
         label41: {
            boolean var1;
            label42: {
               var1 = e.d;
               var2 = this;
               if (!var1) {
                  if (this.s == null) {
                     return;
                  }

                  var2 = this;
                  if (var1) {
                     break label42;
                  }

                  q7.y(this.s.module());
                  var2 = this;
               }

               if (var2.H()) {
                  var2 = this;
                  if (var1) {
                     break label42;
                  }

                  if (this.r()) {
                     this.g();
                     if (!var1) {
                        break label41;
                     }
                  }
               }

               var2 = this;
            }

            if (var1) {
               break label39;
            }

            if (var2.d >= 0) {
               gw.b(a(9319, -29353), a(9313, 455), new Object[0]);
            }
         }

         this.Y = false;
         this.T = false;
         this.a$V();
         this.O = null;
         var2 = this;
      }

      var2.X = null;
   }

   public void tick() {
      m var6 = null;
      m var8 = null;
      int var10000 = (e.d ? 1 : 0);
      Minecraft var2 = Z();
      Module var3 = this.s.module();
      boolean var1 = (var10000 != 0);
      var10000 = (this.u() ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            q7.y(var3);
            this.Y = false;
            this.T = false;
            this.a$V();
            return;
         }

         var10000 = (pk.G() ? 1 : 0);
      }

      label143: {
         if (!var1) {
            if (var10000 == 0) {
               return;
            }

            var6 = this;
            if (var1) {
               break label143;
            }

            var10000 = this.d;
         }

         if (var10000 >= 0) {
            var6 = this;
            if (var1) {
               break label143;
            }

            if (!this.H()) {
               this.a$V();
               this.Y = false;
               gw.a(a(9319, -29353), a(9317, 15662), new Object[0]);
            }
         }

         var6 = this;
      }

      label145: {
         boolean var4 = var6.s.shouldFreeze();
         int var7 = (var4 ? 1 : 0);
         if (!var1) {
            if (var4) {
               var2.player.setDeltaMovement(Vec3.ZERO);
               m var10 = this;
               if (!var1) {
                  if (!this.Y) {
                     gw.a(a(9319, -29353), a(9322, -14435), new Object[0]);
                  }

                  this.Y = true;
                  var10 = this;
               }

               if (!var1) {
                  if (!var10.s.swapChestplate()) {
                     return;
                  }

                  var10 = this;
               }

               var7 = var10.d;
               if (!var1) {
                  if (var10.d >= 0) {
                     return;
                  }

                  var7 = (var2.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA) ? 1 : 0);
               }

               if (!var1) {
                  if (var7 == 0) {
                     return;
                  }

                  var7 = (this.f() ? 1 : 0);
               }

               if (var7 != 0) {
                  q7.j(var3, this::x, () -> {
                     boolean var2x;
                     m var3x;
                     label42: {
                        var2x = e.d;
                        c var10000x = this.s;
                        if (!var2x) {
                           if (!this.s.shouldFreeze()) {
                              return false;
                           }

                           var3x = this;
                           if (var2x) {
                              break label42;
                           }

                           var10000x = this.s;
                        }

                        if (!var10000x.swapChestplate()) {
                           return false;
                        }

                        var3x = this;
                     }

                     boolean var4x = var3x.f();
                     if (!var2x) {
                        if (!var4x) {
                           return false;
                        }

                        var4x = var2.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
                     }

                     return var2x ? var4x : var4x;
                  });
               }

               return;
            }

            var8 = this;
            if (var1) {
               break label145;
            }

            var7 = (this.Y ? 1 : 0);
         }

         if (var7 != 0) {
            m var9 = this;
            boolean var10001 = false;
            if (!var1) {
               this.Y = false;
               var9 = this;
               var10001 = this.d >= 0;
            }

            var9.T = var10001;
            gw.a(a(9319, -29353), a(9320, -31073), new Object[0]);
         }

         var8 = this;
      }

      label118:
      if (!var1) {
         if (var8.d >= 0) {
            var8 = this;
            if (var1) {
               break label118;
            }

            if (this.f()) {
               q7.j(var3, this::g, () -> {
                  boolean var1x = e.d;
                  m var10000x = this;
                  if (!var1x) {
                     if (this.s.shouldFreeze()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  if (!var1x) {
                     if (!var10000x.H()) {
                        return false;
                     }

                     var10000x = this;
                  }

                  boolean var2x = var10000x.f();
                  return var1x ? var2x : var2x;
               });
               if (!var1) {
                  return;
               }
            }
         }

         var8 = this;
      }

      if (!var1) {
         if (!var8.T) {
            return;
         }

         var8 = this;
      }

      if (!var1) {
         if (var8.d >= 0) {
            return;
         }

         var8 = this;
      }

      if (!var1) {
         if (var8.T()) {
            q7.j(var3, () -> {
               boolean var1x = e.d;
               m var10000x = this;
               if (!var1x) {
                  if (!this.T()) {
                     return;
                  }

                  this.U.v();
                  if (var1x) {
                     return;
                  }

                  var10000x = this;
               }

               if (var10000x.s.useFirework()) {
                  this.U.y(4.0, 0, () -> {});
               }

               this.T = false;
               gw.a(a(9319, -29353), a(9316, -4305), new Object[]{this.s.useFirework()});
            }, this::T);
            return;
         }

         var8 = this;
      }

      var8.T = false;
   }

   private boolean T() {
      Minecraft var5 = null;
      Minecraft var7 = null;
      boolean var10000 = e.d;
      Minecraft var2 = Z();
      boolean var1 = var10000;
      ds var3 = ds.e();
      var10000 = this.u();
      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = pk.G();
      }

      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = q7.n();
      }

      label97: {
         if (!var1) {
            if (!var10000) {
               return false;
            }

            var5 = var2;
            if (var1) {
               break label97;
            }

            var10000 = var2.player.getAbilities().flying;
         }

         if (var10000) {
            return false;
         }

         var5 = var2;
      }

      if (!var1) {
         if (var5.player.onGround()) {
            return false;
         }

         var5 = var2;
      }

      label99: {
         LocalPlayer var6 = var5.player;
         if (!var1) {
            if (var5.player.isInWater()) {
               return false;
            }

            var7 = var2;
            if (var1) {
               break label99;
            }

            var6 = var2.player;
         }

         if (var6.isInLava()) {
            return false;
         }

         var7 = var2;
      }

      var10000 = var7.player.isPassenger();
      if (!var1) {
         if (var10000) {
            return false;
         }

         var10000 = this.a();
      }

      if (!var1) {
         if (var10000) {
            return false;
         }

         var10000 = var2.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
      }

      if (var10000) {
         ds var9 = var3;
         if (!var1) {
            if (var3 == null) {
               return true;
            }

            var9 = var3;
         }

         var10000 = var9.H();
         if (var1) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      }

      return false;
   }

   private boolean f() {
      boolean var1 = e.d;
      boolean var10000 = this.r();
      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = q7.n();
      }

      return var1 ? var10000 : var10000;
   }

   private boolean r() {
      boolean var10000 = e.d;
      Minecraft var2 = Z();
      boolean var1 = var10000;
      if (this.u()) {
         Minecraft var3 = var2;
         if (!var1) {
            if (var2.gameMode == null) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (!var3.player.isAlive()) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (var3.player.isUsingItem()) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (var3.player.containerMenu != var2.player.inventoryMenu) {
               return false;
            }

            var3 = var2;
         }

         var10000 = var3.player.inventoryMenu.getCarried().isEmpty();
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   private void x$V() {
      boolean var10000 = e.d;
      Minecraft var2 = Z();
      boolean var1 = var10000;
      int var3 = this.K();
      if (var3 >= 0) {
         label21: {
            ItemStack var4 = var2.player.getItemBySlot(EquipmentSlot.CHEST).copy();
            ItemStack var5 = var2.player.inventoryMenu.getSlot(var3).getItem().copy();
            d0.s(var3);
            ItemStack var6 = var2.player.getItemBySlot(EquipmentSlot.CHEST);
            ItemStack var10001 = var5;
            if (!var1) {
               if (!ItemStack.isSameItemSameComponents(var6, var5)) {
                  break label21;
               }

               var6 = var2.player.inventoryMenu.getSlot(var3).getItem();
               var10001 = var4;
            }

            if (ItemStack.isSameItemSameComponents(var6, var10001)) {
               this.d = var3;
               this.A = var4;
               this.n = var5;
               this.h = var2.player;
               this.H = var2.level;
               gw.a(a(9314, 8500), a(9312, -13833), new Object[]{var3});
               if (!var1) {
                  return;
               }
            }
         }

         gw.b(a(9319, -29353), a(9315, 21272), new Object[0]);
      }
   }

   private int K() {
      Minecraft var2 = Z();
      int var10000 = (e.d ? 1 : 0);
      Item[] var3 = new Item[]{
         Items.NETHERITE_CHESTPLATE,
         Items.DIAMOND_CHESTPLATE,
         Items.IRON_CHESTPLATE,
         Items.GOLDEN_CHESTPLATE,
         Items.CHAINMAIL_CHESTPLATE,
         Items.LEATHER_CHESTPLATE
      };
      boolean var1 = (var10000 != 0);
      int var4 = 9;

      while (true) {
         if (var4 < 45) {
            Item[] var5 = var3;
            var10000 = var5.length;
            if (var1) {
               break;
            }

            int var6 = var10000;
            int var7 = 0;

            label35: {
               while (var7 < var6) {
                  Item var8 = var5[var7];
                  if (!var1) {
                     if (var1) {
                        break label35;
                     }

                     if (var2.player.inventoryMenu.getSlot(var4).getItem().is(var8)) {
                        return var4;
                     }

                     var7++;
                  }

                  if (var1) {
                     break;
                  }
               }

               var4++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private boolean H() {
      net.minecraft.world.item.ItemStack var5 = null;
      boolean var10000 = e.d;
      Minecraft var2 = Z();
      boolean var1 = var10000;
      m var3 = this;
      if (!var1) {
         if (this.d < 0) {
            return false;
         }

         var3 = this;
      }

      label42: {
         var10000 = var3.x();
         if (!var1) {
            if (!var10000) {
               return false;
            }

            var5 = var2.player.getItemBySlot(EquipmentSlot.CHEST);
            if (var1) {
               break label42;
            }

            var10000 = z(var5, this.n);
         }

         if (!var10000) {
            return false;
         }

         var5 = var2.player.inventoryMenu.getSlot(this.d).getItem();
      }

      var10000 = z(var5, this.A);
      return var1 ? var10000 : var10000;
   }

   private static boolean z(ItemStack var0, ItemStack var1) {
      ItemStack var2 = var0.copy();
      var2.setDamageValue(var1.getDamageValue());
      return ItemStack.matches(var2, var1);
   }

   private void g() {
      boolean var1 = e.d;
      m var10000 = this;
      if (!var1) {
         if (!this.H()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.r()) {
            return;
         }

         var10000 = this;
      }

      label23: {
         if (!var1) {
            d0.s(var10000.d);
            if (!Z().player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
               break label23;
            }

            gw.a(a(9319, -29353), a(9323, -23237), new Object[0]);
            var10000 = this;
         }

         var10000.a$V();
         if (!var1) {
            return;
         }
      }

      gw.b(a(9319, -29353), a(9325, 2314), new Object[0]);
   }

   private void a$V() {
      this.d = -1;
      this.A = ItemStack.EMPTY;
      this.n = ItemStack.EMPTY;
      this.h = null;
      this.H = null;
   }

   public String status() {
      boolean var1 = e.d;
      m var10000 = this;
      if (!var1) {
         if (this.Y) {
            return a(9318, 30224);
         }

         var10000 = this;
      }

      return var10000.T ? a(9321, -3401) : "";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
