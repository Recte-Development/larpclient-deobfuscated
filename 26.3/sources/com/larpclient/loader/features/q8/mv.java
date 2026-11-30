package com.larpclient.loader.features.q8;

import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.loader.nr;
import com.larpclient.loader.pt;
import com.larpclient.module.ob;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public final class mv implements nr {
   private final _e[] B = new _e[]{new _e(), new _e()};
   private final r[] L = new r[]{new r(), new r()};
   private final mi[] U = new mi[]{new mi(), new mi()};
   private final bx[] l = new bx[]{new bx(), new bx()};
   private final mo[] m = new mo[]{new mo(), new mo()};
   private final ItemStack[] N = new ItemStack[]{ItemStack.EMPTY, ItemStack.EMPTY};
   private final ItemStack[] f = new ItemStack[]{ItemStack.EMPTY, ItemStack.EMPTY};
   private final Object[] e = new Object[]{new Object(), new Object()};
   private final Set<String> Y = new HashSet<>();
   private int a = -1;
   private LocalPlayer j;
   private ClientLevel E;
   private static  String[] b;
   private static  String[] c;

   private static int Y(InteractionHand var0) {
      return var0 == InteractionHand.MAIN_HAND ? 0 : 1;
   }

   Object V(InteractionHand var1, ItemStack var2) {
      int var10000 = __$h.e;
      int var4 = Y(var1);
      int var3 = var10000;
      ItemStack[] var5 = var2;
      if (var3 == 0) {
         if (var2 != this.f[var4]) {
            var5 = this.f;
            if (var3 == 0) {
               if (!ob.k(this.f[var4], var2)) {
                  this.e[var4] = new Object();
               }

               var5 = this.f;
            }

            var5[var4] = var2;
         }

         var5 = (ItemStack[])this.e[var4];
      }

      return var5;
   }

   _e N(InteractionHand var1) {
      return this.B[Y(var1)];
   }

   r n(InteractionHand var1) {
      return this.L[Y(var1)];
   }

   mi q(InteractionHand var1) {
      return this.U[Y(var1)];
   }

   bx u(InteractionHand var1) {
      return this.l[Y(var1)];
   }

   mo h(InteractionHand var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      LocalPlayer var4 = var3.player;
      ClientLevel var5 = var3.level;
      if (var4 != this.j || var5 != this.E) {
         mo[] var6 = this.m;
         int var7 = var6.length;
         int var8 = 0;

         while (var8 < var7) {
            if (var2 != 0) {
               return var6[Y(var1)];
            }

            mo var9 = var6[var8];
            var9.L();
            var8++;
            if (var2 != 0) {
               break;
            }
         }

         this.j = var4;
         this.E = var5;
      }

      return this.m[Y(var1)];
   }

   private void R(int var1) {
      this.B[var1].t();
      this.L[var1].h();
      this.U[var1].s();
      this.l[var1].P();
      this.m[var1].L();
   }

   public void clear() {
      int var2 = 0;
      int var1 = __$h.e;

      mv var10000;
      while (true) {
         if (var2 < this.B.length) {
            var10000 = this;
            if (var1 != 0) {
               break;
            }

            this.R(var2);
            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         this.N[0] = this.N[1] = ItemStack.EMPTY;
         this.f[0] = this.f[1] = ItemStack.EMPTY;
         this.j = null;
         this.E = null;
         var10000 = this;
         break;
      }

      var10000.a = -1;
   }

   public void forgetSwaps() {
      this.Y.clear();
   }

   public void tick(LocalPlayer var1) {
      ItemStack var12 = null;
      mv var13 = null;
      int var10000 = __$h.e;
      int var3 = var1.getInventory().getSelectedSlot();
      int var2 = var10000;
      var10000 = var3;
      if (var2 == 0) {
         var10000 = var3 != this.a ? 1 : 0;
      }

      int var4;
      label77: {
         var4 = var10000;
         if (var2 == 0) {
            if (var4 == 0) {
               break label77;
            }

            this.R(0);
         }

         this.a = var3;
      }

      InteractionHand[] var5 = InteractionHand.values();
      int var6 = var5.length;
      int var7 = 0;

      while (var7 < var6) {
         InteractionHand var8;
         int var9;
         ItemStack var10;
         label67: {
            label66: {
               label65: {
                  label82: {
                     var8 = var5[var7];
                     var9 = Y(var8);
                     var10 = var1.getItemInHand(var8);
                     var12 = var10;
                     mv var10001 = this;
                     if (var2 == 0) {
                        if (var10 != this.N[var9] && (var4 == 0 || var8 != InteractionHand.MAIN_HAND)) {
                           this.x(var1, var8, this.N[var9], var10);
                        }

                        var12 = var10;
                        if (var2 != 0) {
                           break label82;
                        }

                        var10001 = this;
                     }

                     if (var12 != var10001.N[var9]) {
                        var13 = this;
                        if (var2 != 0) {
                           break label66;
                        }

                        if (!ob.k(this.N[var9], var10)) {
                           break label65;
                        }
                     }

                     var12 = var10;
                  }

                  if (ob.a(var12)) {
                     break label67;
                  }
               }

               var13 = this;
            }

            var13.R(var9);
         }

         this.N[var9] = var10;
         if (var2 == 0) {
            if (ek.I(var1) == var8) {
               this.B[var9].d();
            }

            var7++;
         }

         if (var2 != 0) {
            break;
         }
      }
   }

   private void x(LocalPlayer var1, InteractionHand var2, ItemStack var3, ItemStack var4) {
      int var5 = __$h.e;
      ItemStack var10000 = var3;
      if (var5 == 0) {
         if (!ob.a(var3)) {
            return;
         }

         var10000 = var4;
      }

      if (var5 == 0) {
         if (var10000.isEmpty()) {
            return;
         }

         var10000 = var4;
      }

      boolean var6;
      label38: {
         var6 = ob.Y(var10000);
         boolean var9 = var6;
         if (var5 == 0) {
            if (var6) {
               break label38;
            }

            var9 = ob.a(var4);
         }

         if (var9) {
            return;
         }
      }

      String var7 = BuiltInRegistries.ITEM.getKey(var4.getItem()).toString();
      Identifier var8 = (Identifier)var4.get(DataComponents.ITEM_MODEL);
      boolean var10 = this.Y.add(var2 + "|" + var7 + "|" + var8);
      if (var5 == 0) {
         if (!var10) {
            return;
         }

         var10 = var6;
      }

      if (var10) {
         gw.C("SwordModels", "{} sword swapped to {} drawn with sword model {}; keeping the skin", new Object[]{var2, var7, var8});
         if (var5 == 0) {
            return;
         }
      }

      gw.C("SwordModels", "{} sword swapped to {} (item model {}, use {}, using {}); not a sword model, vanilla draws it", new Object[]{var2, var7, var8, var4.getUseAnimation(), var1.isUsingItem()});
   }

   void A(InteractionHand var1, ItemStack var2, pt var3) {
      String var4 = BuiltInRegistries.ITEM.getKey(var2.getItem()).toString();
      if (this.Y.add("use|" + var1 + "|" + var4)) {
         gw.C("SwordModels", "{} {} is being used ({}); vanilla draws its use pose instead of {}", new Object[]{var1, var4, var2.getUseAnimation(), var3.C});
      }
   }

   public boolean available(pt var1) {
      b0.N();
      return b0.e(var1) != null;
   }

   public boolean inspect(InteractionHand var1, double var2, double var4) {
      return this.N(var1).H(var2, var4);
   }

   public boolean render(
      AbstractClientPlayer var1,
      InteractionHand var2,
      ItemStack var3,
      float var4,
      float var5,
      float var6,
      PoseStack var7,
      SubmitNodeCollector var8,
      int var9,
      com.larpclient.loader.nr.m var10
   ) {
      int var11 = __$h.e;
      mv var10000 = this;
      com.larpclient.loader.nr.m var10001 = var10;
      if (var11 == 0) {
         if (!this.available(var10.kind())) {
            return false;
         }

         var10000 = this;
         var10001 = var10;
      }

      return bf.s(var10000, var10001, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public void reload() {
      b0.h();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
