package com.larpclient.module;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.Equippable;

public class dh extends Module {
   private final com.larpclient.module.q M = new com.larpclient.module.q("Diamond", "Equip diamond armor upgrades", true);
   private final com.larpclient.module.q r = new com.larpclient.module.q("Netherite", "Equip netherite armor upgrades", true);
   private final com.larpclient.module.q b = new com.larpclient.module.q("Gold", "Equip gold armor upgrades", true);
   private final com.larpclient.module.q u = new com.larpclient.module.q("Iron", "Equip iron armor upgrades", true);
   private static  Set<Item> C;
   private static  Set<Item> m;
   private static  Set<Item> e;
   private static  Set<Item> d;
   private static  Set<Item> P;
   private static  boolean c;
   private static Supplier<com.larpclient.loader.x> X;
   private static Supplier<com.larpclient.loader.x> W;
   private final com.larpclient.loader.x v;
   private final com.larpclient.loader.x.w R;
   private static  String[] a;
   private static  String[] f;

   public dh() {
      super("AutoArmor", "Puts on better armor for you, only from the types you allow", Category.PLAYER, -1);
      this.v = c ? null : new com.larpclient.loader.features.q5.y();
      this.R = new com.larpclient.loader.x.w() {
         @Override
         public boolean canEquip(ItemStack var1, EquipmentSlot var2) {
            return dh.this.T(var1, var2);
         }

         @Override
         public int protection(ItemStack var1, EquipmentSlot var2) {
            return dh.B(var1, var2);
         }
      };
      this.addSetting(this.M);
      this.addSetting(this.r);
      this.addSetting(this.b);
      this.addSetting(this.u);
   }

   public List<p<?>> w() {
      return List.of(this.M, this.r, this.b, this.u);
   }

   public boolean T(ItemStack var1, EquipmentSlot var2) {
      boolean var3 = w8.S;
      ItemStack var10000 = var1;
      if (!var3) {
         if (!N(var1, var2)) {
            return false;
         }

         var10000 = var1;
      }

      Item var4 = var10000.getItem();
      Set var5 = C;
      if (!var3) {
         if (C.contains(var4)) {
            return this.M.getValue();
         }

         var5 = m;
      }

      if (!var3) {
         if (var5.contains(var4)) {
            return this.r.getValue();
         }

         var5 = e;
      }

      Item var10001 = var4;
      if (!var3) {
         if (var5.contains(var4)) {
            return this.b.getValue();
         }

         var5 = d;
         if (var3) {
            return d.contains(var4);
         }

         var10001 = var4;
      }

      return var5.contains(var10001) ? this.u.getValue() : P.contains(var4);
   }

   @Override
   public void onDisable() {
      boolean var1;
      com.larpclient.loader.x var3;
      var1 = w8.S;
      label27:
      if (c) {
         var3 = W;
         if (!var1) {
            if (W == null) {
               var3 = null;
               break label27;
            }

            var3 = W.get();
         }

         var3 = var3;
      } else {
         var3 = this.v;
      }

      com.larpclient.loader.x var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   @Override
   public void onTick() {
      boolean var1 = w8.S;
      if (this.isInGame()) {
         if (mc.gui.screen() == null) {
            com.larpclient.loader.x var3;
            label32:
            if (c) {
               var3 = X;
               if (!var1) {
                  if (X == null) {
                     var3 = null;
                     break label32;
                  }

                  var3 = X.get();
               }

               var3 = var3;
            } else {
               var3 = this.v;
            }

            com.larpclient.loader.x var2 = var3;
            var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var3 = var2;
            }

            var3.tick(this.R);
         }
      }
   }

   public static void Y(Supplier<com.larpclient.loader.x> var0, Supplier<com.larpclient.loader.x> var1) {
      if (!c) {
         throw new IllegalStateException("The streamed AutoArmor host requires its bootstrap marker");
      }

      X = Objects.requireNonNull(var0);
      W = Objects.requireNonNull(var1);
   }

   private static boolean N(ItemStack var0, EquipmentSlot var1) {
      boolean var2 = w8.S;
      ItemStack var10000 = var0;
      if (!var2) {
         if (var0.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      Item var3 = var10000.getItem();
      var5 = C;
      label54:
      if (!var2) {
         if (!C.contains(var3)) {
            var5 = m;
            if (var2) {
               break label54;
            }

            if (!m.contains(var3)) {
               var5 = e;
               if (var2) {
                  break label54;
               }

               if (!e.contains(var3)) {
                  var5 = d;
                  if (var2) {
                     break label54;
                  }

                  if (!d.contains(var3)) {
                     var5 = P;
                     if (var2) {
                        break label54;
                     }

                     if (!P.contains(var3)) {
                        return false;
                     }
                  }
               }
            }
         }

         var5 = var0.get(DataComponents.EQUIPPABLE);
      }

      Equippable var4 = (Equippable)var5;
      Equippable var6 = var4;
      if (!var2) {
         if (var4 == null) {
            return false;
         }

         var6 = var4;
      }

      return var6.slot() == var1;
   }

   private static int B(ItemStack var0, EquipmentSlot var1) {
      boolean var2 = w8.S;
      byte var10000 = (byte)(var0.isEmpty() ? 1 : 0);
      if (!var2) {
         label20:
         if (var10000 == 0) {
            var10000 = (byte)(N(var0, var1) ? 1 : 0);
            if (!var2) {
               if (var10000 == 0) {
                  break label20;
               }

               var10000 = 1;
            }

            double[] var5 = new double[var10000];
            var5[0] = 0.0;
            double[] var3 = var5;
            var0.forEachModifier(var1, (var1x, var2x) -> {
               if (var1x.is(Attributes.ARMOR) && var2x.operation() == Operation.ADD_VALUE) {
                  var3[0] += var2x.amount();
               }
            });
            return (int)Math.round(var3[0]);
         }

         var10000 = -1;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
