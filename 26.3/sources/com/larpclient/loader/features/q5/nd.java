package com.larpclient.loader.features.q5;

import com.larpclient.by;
import com.larpclient.gw;
import com.larpclient.m3;
import com.larpclient.m_;
import com.larpclient.q7;
import com.larpclient.r7;
import com.larpclient.loader.m.b;
import com.larpclient.module.d0;
import com.larpclient.module.dj;
import com.larpclient.module.v6;
import java.util.function.ToIntFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class nd implements com.larpclient.loader.m {
   public static final double X = 1.2;
   public static final double l = 1.5;
   private static final int n = 40;
   private static final int j = 5;
   private static final int x = 10;
   private static final int H = 5;
   private b N;
   private r7 G;
   private m3 Z;
   private LocalPlayer W;
   private ClientLevel h;
   private ItemStack I;
   private Vec3 e;
   private Vec3 b = Vec3.ZERO;
   private nd.f T = nd.f.M;
   private boolean B;
   private long P;
   private long E = -1L;
   private long R;
   private long M;
   private long o = -1L;
   private int p = -1;
   private static  String[] a;
   private static  String[] c;

   public void attach(b var1) {
      this.N = var1;
      this.G = new r7(var1.module());
      this.Z = new m3(var1.module());
   }

   private static Minecraft d() {
      return Minecraft.getInstance();
   }

   public String phaseStatus() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      nd var10000 = this;
      if (!var1) {
         if (this.T == nd.f.C) {
            return a(-13588, -1086);
         }

         var10000 = this;
      }

      return var10000.T == nd.f.u ? a(-13585, 20027) : null;
   }

   public void enable() {
      this.s();
      this.W = null;
      this.h = null;
      this.N.status("");
      gw.C(a(-13594, 8528), a(-13591, 1736), new Object[]{this.N.swapRange(), this.N.startGliding(), this.N.swapOnLanding(), this.N.hotbarOnly()});
   }

   public void disable() {
      boolean var1;
      nd var2;
      label32: {
         var1 = com.larpclient.loader.features.q5.e.d;
         var2 = this;
         if (!var1) {
            if (this.N == null) {
               return;
            }

            var2 = this;
            if (var1) {
               break label32;
            }

            q7.y(this.N.module());
            var2 = this;
         }

         if (var2.Z.k()) {
            this.Z.g(d(), true);
         }

         var2 = this;
      }

      if (!var1) {
         if (var2.T != nd.f.M) {
            gw.C(a(-13597, 28734), a(-13598, 7572), new Object[0]);
         }

         this.s();
         this.W = null;
         var2 = this;
      }

      var2.h = null;
   }

   private void s() {
      this.T = nd.f.M;
      this.p = -1;
      this.o = this.E = -1L;
      this.e = null;
      this.b = Vec3.ZERO;
      this.B = false;
      r7.u(this.N.module());
      this.G.B();
   }

   public void tick() {
      Minecraft var2 = d();
      LocalPlayer var3 = var2.player;
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      if (var3 != this.W || var2.level != this.h) {
         nd var10000 = this;
         if (!var1) {
            if (this.T != nd.f.M) {
               gw.C(a(-13594, 8528), a(-13589, 512), new Object[0]);
            }

            this.s();
            this.W = var3;
            var10000 = this;
         }

         var10000.h = var2.level;
      }

      nd var5 = this;
      if (!var1) {
         this.P++;
         if (this.N.claimedByOther()) {
            var5 = this;
            if (!var1) {
               if (this.T == nd.f.M) {
                  return;
               }

               gw.C(a(-13594, 8528), a(-13586, 23052), new Object[0]);
               var5 = this;
            }

            var5.s();
            return;
         }

         var5 = this;
      }

      boolean var4 = var5.Z(var3);
      var5 = this;
      label65:
      if (!var1) {
         this.A(var3);
         if (var4) {
            var5 = this;
            if (var1) {
               break label65;
            }

            if (this.P <= this.E) {
               this.E = -1L;
               this.j(var3);
            }
         }

         var5 = this;
      }

      if (!var1) {
         if (var5.T == nd.f.u) {
            this.g();
            if (!var1) {
               return;
            }
         }

         var5 = this;
      }

      if (!var1) {
         if (var5.T != nd.f.C) {
            return;
         }

         var5 = this;
      }

      var5.n(var3);
   }

   private boolean Z(LocalPlayer var1) {
      Vec3 var3;
      boolean var6;
      label22: {
         label24: {
            var6 = com.larpclient.loader.features.q5.e.d;
            var3 = var1.position();
            boolean var2 = var6;
            Vec3 var5 = this.e;
            if (!var2) {
               if (this.e == null) {
                  break label24;
               }

               var5 = var3.subtract(this.e);
            }

            var6 = r(var5, this.b);
            if (var2) {
               break label22;
            }

            if (var6) {
               var6 = true;
               break label22;
            }
         }

         var6 = false;
      }

      boolean var4 = var6;
      this.e = var3;
      this.b = var1.getDeltaMovement();
      return var4;
   }

   private void A(LocalPlayer var1) {
      boolean var2;
      label59: {
         var2 = com.larpclient.loader.features.q5.e.d;
         nd var10000 = this;
         if (!var2) {
            if (this.I != null) {
               break label59;
            }

            var10000 = this;
         }

         var10000.I = new ItemStack(Items.ENDER_PEARL);
      }

      boolean var3 = var1.getCooldowns().isOnCooldown(this.I);
      if (!var2) {
         nd var7;
         label51: {
            if (var3) {
               var7 = this;
               if (var2) {
                  break label51;
               }

               if (!this.B) {
                  this.E = Math.max(this.E, this.P + 40L);
               }
            }

            var7 = this;
         }

         var7.B = var3;
      }

      for (Entity var5 : d().level.entitiesForRendering()) {
         label63: {
            Entity var8 = var5;
            if (!var2) {
               if (!(var5 instanceof ThrownEnderpearl)) {
                  break label63;
               }

               var8 = var5;
            }

            ThrownEnderpearl var6 = (ThrownEnderpearl)var8;
            Object var9 = var6;
            if (!var2) {
               if (var6.isRemoved()) {
                  break label63;
               }

               var9 = var6.getOwner();
            }

            if (var9 == var1) {
               this.E = Math.max(this.E, this.P + 5L);
               return;
            }
         }

         if (var2) {
            break;
         }
      }
   }

   private void j(LocalPlayer var1) {
      nd var4 = null;
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      if (this.T == nd.f.M) {
         label67: {
            LocalPlayer var10000 = var1;
            if (!var2) {
               if (var1.onGround()) {
                  break label67;
               }

               var10000 = var1;
            }

            if (!var2) {
               if (var10000.isInWater()) {
                  break label67;
               }

               var10000 = var1;
            }

            if (!var2) {
               if (var10000.isInLava()) {
                  break label67;
               }

               var10000 = var1;
            }

            boolean var3 = var10000.isPassenger();
            if (!var2) {
               if (var3) {
                  break label67;
               }

               var3 = d().level.noCollision(var1, var1.getBoundingBox().expandTowards(0.0, -1.5, 0.0));
            }

            label68: {
               if (!var2) {
                  if (!var3) {
                     break label67;
                  }

                  var4 = this;
                  if (var2) {
                     break label68;
                  }

                  var3 = this.b(var1);
               }

               if (var3) {
                  gw.C(a(-13594, 8528), a(-13580, -15237), new Object[0]);
                  return;
               }

               var4 = this;
            }

            if (!var2) {
               var4.N.status("");
               if (x(var1)) {
                  this.p = -1;
                  this.L();
                  gw.C(a(-13594, 8528), a(-13592, -20568), new Object[0]);
                  return;
               }

               this.T = nd.f.u;
               var4 = this;
            }

            var4.R = this.P + 10L;
            gw.C(a(-13594, 8528), a(-13590, 6593), new Object[]{Math.round(var1.getY())});
            return;
         }

         gw.a(a(-13594, 8528), a(-13596, 10148), new Object[0]);
      }
   }

   private void g() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      nd var10000 = this;
      if (!var1) {
         if (this.P > this.R) {
            this.b(a(-13593, -27441));
            return;
         }

         var10000 = this;
      }

      q7.j(var10000.N.module(), this::u, () -> {
         boolean var1x = com.larpclient.loader.features.q5.e.d;
         nd var10000x = this;
         if (!var1x) {
            if (this.T != nd.f.u) {
               return false;
            }

            var10000x = this;
         }

         boolean var2 = var10000x.o();
         return var1x ? var2 : var2;
      });
   }

   private void n(LocalPlayer var1) {
      LocalPlayer var11 = null;
      nd var13 = null;
      nd var14 = null;
      boolean var5 = false;
      nd var8 = null;
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      int var10000 = (x(var1) ? 1 : 0);
      if (!var2) {
         if (var10000 == 0) {
            gw.C(a(-13594, 8528), a(-13599, 6011), new Object[0]);
            this.c();
            return;
         }

         var10000 = (this.b(var1) ? 1 : 0);
      }

      byte var3;
      label122: {
         label126: {
            var3 = (byte)var10000;
            var5 = this.N.swapOnLanding();
            if (!var2) {
               if (!var5) {
                  break label126;
               }

               var5 = var1.onGround();
            }

            if (var2) {
               break label122;
            }

            if (var5) {
               var5 = true;
               break label122;
            }
         }

         var5 = false;
      }

      label138: {
         boolean var4 = var5;
         var10000 = var3;
         label95:
         if (!var2) {
            label139: {
               label105:
               if (var3 == 0) {
                  boolean var7 = var4;
                  if (!var2) {
                     if (var4) {
                        break label105;
                     }

                     var8 = this;
                     if (var2) {
                        break label139;
                     }

                     var7 = this.N.startGliding();
                  }

                  if (!var7) {
                     return;
                  }

                  var8 = this;
                  break label139;
               }

               var14 = this;
               if (var2) {
                  break label138;
               }

               var10000 = this.a();
               break label95;
            }

            long var9 = var8.P;
            if (!var2) {
               if (var8.P <= this.M) {
                  return;
               }

               var9 = this.P;
            }

            label132: {
               long var15;
               var10000 = (var15 = var9 - this.o) == 0L ? 0 : (var15 < 0L ? -1 : 1);
               if (!var2) {
                  if (var10000 > 0) {
                     return;
                  }

                  var11 = var1;
                  if (var2) {
                     break label132;
                  }

                  var10000 = (var1.isFallFlying() ? 1 : 0);
               }

               if (var10000 != 0) {
                  return;
               }

               var11 = var1;
            }

            boolean var12 = var11.onGround();
            if (!var2) {
               if (var12) {
                  return;
               }

               var12 = q7.n();
            }

            label134: {
               if (!var2) {
                  if (!var12) {
                     return;
                  }

                  var13 = this;
                  if (var2) {
                     break label134;
                  }

                  var12 = this.G.v();
               }

               if (!var12) {
                  return;
               }

               var13 = this;
            }

            var13.o = -1L;
            return;
         }

         if (var10000 < 0) {
            this.N.status(a(-13595, -279));
            return;
         }

         var14 = this;
      }

      q7.j(var14.N.module(), () -> this.Z(var3 ? a(-13577, 18016) : a(-13600, -6351)), () -> {
         boolean var1x = com.larpclient.loader.features.q5.e.d;
         nd var10000x = this;
         if (!var1x) {
            if (this.T != nd.f.C) {
               return false;
            }

            var10000x = this;
         }

         boolean var2x = var10000x.o();
         return var1x ? var2x : var2x;
      });
   }

   private void L() {
      this.T = nd.f.C;
      this.M = this.P;
      this.o = this.P + 5L;
      r7.q(this.N.module());
   }

   private void c() {
      this.T = nd.f.M;
      this.p = -1;
      this.o = -1L;
      r7.u(this.N.module());
   }

   private void b(String var1) {
      this.c();
      this.N.status(var1);
      gw.C(a(-13594, 8528), a(-13584, 5147), new Object[]{var1});
   }

   private void u() {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var2 = this.N(nd::m);
      boolean var1 = (var10000 != 0);
      if (var2 < 0) {
         this.b(this.N.hotbarOnly() ? a(-13587, 5709) : a(-13578, 31067));
      } else {
         LocalPlayer var3 = d().player;
         var10000 = R(var3.getItemBySlot(EquipmentSlot.CHEST));
         if (!var1) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         int var4 = var10000;
         boolean var6 = this.w(var2);
         if (!var1) {
            if (!var6) {
               return;
            }

            var6 = x(var3);
         }

         if (var6) {
            int var10001 = var4;
            if (!var1) {
               var10001 = var4 != 0 ? var2 : -1;
            }

            this.p = var10001;
            this.L();
            gw.C(a(-13594, 8528), a(-13583, 9286), new Object[]{var2, Boolean.valueOf((var4 != 0))});
         }
      }
   }

   private void Z(String var1) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      int var3 = this.a();
      boolean var2 = var10000;
      if (var3 >= 0) {
         LocalPlayer var4 = d().player;
         var10000 = this.w(var3);
         if (!var2) {
            if (!var10000) {
               return;
            }

            var10000 = x(var4);
         }

         if (!var10000) {
            this.c();
            gw.C(a(-13594, 8528), a(-13579, 13939), new Object[]{var3, var1});
         }
      }
   }

   private int a() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      nd var10000 = this;
      if (!var1) {
         if (this.p >= 0) {
            int var2 = R(d().player.getInventory().getItem(this.p));
            if (var1) {
               return var2;
            }

            if (var2 > 0) {
               return this.p;
            }
         }

         var10000 = this;
      }

      return var10000.N(nd::R);
   }

   private int N(ToIntFunction<ItemStack> var1) {
      return r7.Z(d().player, var1, this.N.hotbarOnly());
   }

   private boolean w(int var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      int var10000 = var1;
      if (!var2) {
         if (var1 < 9) {
            return this.G(var1);
         }

         var10000 = (this.q() ? 1 : 0);
      }

      if (!var2) {
         if (var10000 == 0) {
            return false;
         }

         d0.s(var1);
         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private boolean G(int var1) {
      Minecraft var2 = d();
      return r7.w(var2, var2.player, this.Z, var1, -1);
   }

   private boolean o() {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      Minecraft var2 = d();
      boolean var1 = var10000;
      if (this.N.active()) {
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

         if (var3.player == this.W) {
            var10000 = q7.n();
            if (!var1) {
               if (!var10000) {
                  return false;
               }

               var10000 = var2.player.isUsingItem();
            }

            if (!var1) {
               if (var10000) {
                  return false;
               }

               var10000 = v6.Q();
            }

            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean q() {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      Minecraft var2 = d();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.player.containerMenu != var2.player.inventoryMenu) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.player.inventoryMenu.getCarried().isEmpty();
      return var1 ? var10000 : var10000;
   }

   private static boolean x(LocalPlayer var0) {
      return r7.i(var0);
   }

   private boolean b(LocalPlayer var1) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      LivingEntity var3 = dj.i();
      boolean var2 = var10000;
      if (var3 != null) {
         var10000 = this.p(var1, var3);
         if (var2) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      for (AbstractClientPlayer var5 : d().level.players()) {
         label35:
         if (var5 != var1) {
            var10000 = m_.W(var1, var5);
            if (!var2) {
               if (!var10000) {
                  break label35;
               }

               var10000 = this.p(var1, var5);
            }

            if (var2) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         if (var2) {
            break;
         }
      }

      return false;
   }

   private boolean p(LocalPlayer var1, LivingEntity var2) {
      boolean var3 = com.larpclient.loader.features.q5.e.d;
      LocalPlayer var10000 = var1;
      if (!var3) {
         if (!Y(var1.getEyePosition(), var1.getDeltaMovement(), var2.getBoundingBox(), this.N.swapRange())) {
            return false;
         }

         var10000 = var1;
      }

      boolean var4 = var10000.hasLineOfSight(var2);
      return var3 ? var4 : var4;
   }

   public static boolean r(Vec3 var0, Vec3 var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      double var10000 = var0.length();
      if (!var2) {
         if (!(var10000 > 1.2)) {
            return false;
         }

         var10000 = var0.subtract(var1).length();
      }

      double var4;
      int var3 = (var4 = var10000 - 1.2) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
      return (boolean)(var2 ? (var3 != 0) : var3 > 0);
   }

   public static boolean Y(Vec3 var0, Vec3 var1, AABB var2, double var3) {
      boolean var5 = com.larpclient.loader.features.q5.e.d;
      double var6;
      int var10000 = (var6 = Math.min(by.Z(var0, var2), by.Z(var0.add(var1), var2)) - var3) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (!var5) {
         var10000 = var10000 <= 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public static int R(ItemStack var0) {
      return r7.U(var0);
   }

   public static int m(ItemStack var0) {
      return r7.u(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum f {
      M(),
      u(),
      C();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
