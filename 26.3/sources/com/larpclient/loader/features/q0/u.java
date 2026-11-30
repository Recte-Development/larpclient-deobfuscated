package com.larpclient.loader.features.q0;

import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.q7;
import com.larpclient.rp;
import com.larpclient.module.Module;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;

public final class u {
   private static  Set<Item> s;
   public static final int U = 10;
   public static final int M = 150;
   private final Module C;
   private int V = 20;
   private int K = -100;
   private com.larpclient.bc.q t;
   private boolean I;
   private boolean d;
   private static  String[] a;
   private static  String[] b;

   public u(Module var1) {
      this.C = var1;
   }

   public void A() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      u var10000 = this;
      if (!var1) {
         if (this.t != null) {
            rp.A(this.t);
         }

         this.t = null;
         this.I = this.d = false;
         this.V = 20;
         var10000 = this;
      }

      var10000.K = -100;
   }

   public void e() {
      this.A();
      LocalPlayer var1 = Minecraft.getInstance().player;
      if (var1 != null) {
         this.V = var1.getFoodData().getFoodLevel();
      }
   }

   public static String g() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      LocalPlayer var1 = Minecraft.getInstance().player;
      boolean var0 = var10000;
      LocalPlayer var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2.isInLava()) {
            return "In lava";
         }

         var2 = var1;
      }

      if (!var0) {
         if (!var2.isUnderWater()) {
            return null;
         }

         var2 = var1;
      }

      return var2.getAirSupply() < var1.getMaxAirSupply() / 3 ? "Low on air" : null;
   }

   public boolean G(int var1) {
      boolean var2;
      int var4;
      boolean var5;
      u var8;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      LocalPlayer var3 = Minecraft.getInstance().player;
      var2 = var10000;
      var4 = var3.getFoodData().getFoodLevel();
      var5 = var3.isUsingItem();
      var8 = this;
      label99:
      if (!var2) {
         if (this.t != null) {
            var8 = this;
            if (var2) {
               break label99;
            }

            if (this.d && !var5) {
               gw.a(this.C.getName(), "Finished eating ({}); hunger {}", new Object[]{this.t, var4});
               rp.A(this.t);
               this.t = null;
               this.V = var4;
            }
         }

         var8 = this;
      }

      var8.d = var5 && this.t != null;
      if (var4 > this.V) {
         this.V = var4;
      }

      com.larpclient.bc.q var6;
      int var7;
      label86: {
         var6 = null;
         var7 = -1;
         if (!var2) {
            if (var4 > 10) {
               break label86;
            }

            var7 = f();
         }

         if (var7 >= 0) {
            var6 = com.larpclient.bc.q.A;
         }
      }

      com.larpclient.bc.q var9 = var6;
      if (!var2) {
         label77:
         if (var6 == null) {
            int var10 = this.V;
            if (!var2) {
               if (this.V - var4 < var1 * 2) {
                  break label77;
               }

               var7 = J(u::L);
               var10 = var7;
            }

            if (var10 >= 0) {
               var6 = com.larpclient.bc.q.w;
            }
         }

         var9 = var6;
      }

      label103: {
         if (!var2) {
            if (var9 == null) {
               this.W();
               return false;
            }

            var8 = this;
            if (var2) {
               break label103;
            }

            var9 = this.t;
         }

         if (var9 != var6) {
            var8 = this;
            if (!var2) {
               if (this.t != null) {
                  rp.A(this.t);
               }

               var8 = this;
            }

            gw.C(var8.C.getName(), "Eating {} at hunger {}", new Object[]{var6 == com.larpclient.bc.q.A ? "food" : "a golden apple", var4});
         }

         var8 = this;
      }

      var8.t = var6;
      rp.y(var6, var7, var6 == com.larpclient.bc.q.A ? u::d : u::L);
      return true;
   }

   private static boolean d(ItemStack var0) {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      if (var0.get(DataComponents.FOOD) != null) {
         boolean var10000 = s.contains(var0.getItem());
         if (var1) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      }

      return false;
   }

   private static boolean L(ItemStack var0) {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      boolean var10000 = var0.is(Items.GOLDEN_APPLE);
      if (!var1) {
         if (!var10000) {
            var10000 = var0.is(Items.ENCHANTED_GOLDEN_APPLE);
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public void W() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      u var10000 = this;
      if (!var1) {
         if (this.t != null) {
            rp.A(this.t);
         }

         this.t = null;
         var10000 = this;
      }

      var10000.d = false;
   }

   private static int f() {
      FoodProperties var10 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Inventory var1 = Minecraft.getInstance().player.getInventory();
      int var2 = -1;
      boolean var0 = (var10000 != 0);
      int var3 = Integer.MIN_VALUE;
      int var4 = 0;

      while (true) {
         if (var4 < 9) {
            ItemStack var5;
            label55: {
               var5 = var1.getItem(var4);
               Object var8 = var5;
               if (!var0) {
                  var10000 = (var5.isEmpty() ? 1 : 0);
                  if (var0) {
                     break;
                  }

                  if (var10000 != 0) {
                     var10 = null;
                     break label55;
                  }

                  var8 = var5.get(DataComponents.FOOD);
               }

               var10 = (FoodProperties)var8;
            }

            FoodProperties var6 = var10;
            label40:
            if (!var0) {
               label46:
               if (var6 != null) {
                  byte var11 = (byte)(s.contains(var5.getItem()) ? 1 : 0);
                  if (!var0) {
                     if (var11 != 0) {
                        break label46;
                     }

                     var11 = (byte)(var5.is(Items.ROTTEN_FLESH) ? 1 : 0);
                  }

                  if (!var0) {
                     var11 = (byte)(var11 != 0 ? var6.nutrition() - 100 : var6.nutrition());
                  }

                  byte var7 = var11;
                  if (var0) {
                     break label40;
                  }

                  if (var7 > var3) {
                     var3 = var7;
                     var2 = var4;
                  }
               }

               var4++;
            }

            if (!var0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public static int J(Predicate<ItemStack> var0) {
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Inventory var2 = Minecraft.getInstance().player.getInventory();
      boolean var1 = (var10000 != 0);
      int var3 = 0;

      while (true) {
         if (var3 < 9) {
            var10000 = (byte)(var0.test(var2.getItem(var3)) ? 1 : 0);
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000 != 0) {
               return var3;
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   public static boolean U(ItemStack var0) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Iterator var2 = var0.getEnchantments().keySet().iterator();
      boolean var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            Holder var3 = (Holder)var2.next();
            var10000 = var3.is(Enchantments.MENDING);
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   public static int L$I(ItemStack var0) {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      ItemStack var10000 = var0;
      if (!var1) {
         if (!var0.isDamageableItem()) {
            return Integer.MAX_VALUE;
         }

         var10000 = var0;
      }

      return var10000.getMaxDamage() - var0.getDamageValue();
   }

   public com.larpclient.loader.features.q0.u.v V(int var1, int var2) {
      u var14 = null;
      u var15 = null;
      LocalPlayer var17 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = (var10000 != 0);
      LocalPlayer var5 = var4.player;
      if (!var3) {
         if (var1 >= 0 && var1 <= 8) {
            ItemStack var6 = var5.getInventory().getItem(var1);
            int var7 = L$I(var6);
            var10000 = var7;
            if (!var3) {
               if (var7 == Integer.MAX_VALUE) {
                  this.I = false;
                  return com.larpclient.loader.features.q0.u.v.L;
               }

               var10000 = (this.I ? 1 : 0);
            }

            label131: {
               if (!var3) {
                  if (var10000 != 0) {
                     var10000 = var7;
                     if (!var3) {
                        var10000 = var7 < Math.min(var6.getMaxDamage(), var2 + 150) ? 1 : 0;
                     }
                     break label131;
                  }

                  var10000 = var7;
               }

               if (!var3) {
                  var10000 = var10000 <= var2 ? 1 : 0;
               }
            }

            int var8 = var10000;
            var10000 = var8;
            if (!var3) {
               if (var8 == 0) {
                  u var18 = this;
                  if (!var3) {
                     if (this.I) {
                        gw.C(this.C.getName(), "Tool repaired to {} uses", new Object[]{var7});
                     }

                     var18 = this;
                  }

                  var18.I = false;
                  return com.larpclient.loader.features.q0.u.v.L;
               }

               var10000 = J(var0 -> var0.is(Items.EXPERIENCE_BOTTLE));
            }

            label151: {
               label141: {
                  label142: {
                     int var9 = var10000;
                     boolean var12 = U(var6);
                     if (!var3) {
                        if (var12) {
                           var10000 = var9;
                           if (var3) {
                              break label142;
                           }

                           if (var9 >= 0) {
                              var15 = this;
                              if (var3) {
                                 break label141;
                              }

                              var10000 = (this.I ? 1 : 0);
                              break label142;
                           }
                        }

                        var14 = this;
                        if (var3) {
                           break label151;
                        }

                        var12 = this.I;
                     }

                     if (var12) {
                        gw.C(this.C.getName(), "Stopped repairing at {} uses: {}", new Object[]{var7, U(var6) ? "no XP bottles left in the hotbar" : "no Mending"});
                     }

                     var14 = this;
                     break label151;
                  }

                  if (var10000 == 0) {
                     gw.C(this.C.getName(), "Repairing tool at {} uses with XP bottles", new Object[]{var7});
                  }

                  var15 = this;
               }

               if (!var3) {
                  var15.I = true;
                  if (var5.getInventory().getSelectedSlot() != var1) {
                     var5.getInventory().setSelectedSlot(var1);
                  }

                  var15 = this;
               }

               label144: {
                  byte var16 = (byte)((byte)(q7.i(var15.C) ? 1 : 0) ? 1 : 0);
                  if (!var3) {
                     if (var16 != 0) {
                        h_.S(this.C, com.larpclient.h_.d.P, var5.getYRot(), 88.0F, 0.35);
                     }

                     var17 = var5;
                     if (var3) {
                        break label144;
                     }

                     float var19;
                     var16 = (byte)((var19 = var5.getXRot() - 70.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1));
                  }

                  if (var16 < 0) {
                     return com.larpclient.loader.features.q0.u.v.B;
                  }

                  var17 = var5;
               }

               if (var17.tickCount - this.K >= 4) {
                  q7.j(this.C, () -> {
                     boolean var10000x = com.larpclient.loader.features.q0.a.bP;
                     int var5x = J(var0 -> var0.is(Items.EXPERIENCE_BOTTLE));
                     boolean var4x = var10000x;
                     if (var5x >= 0) {
                        Inventory var6x = var5.getInventory();
                        Inventory var14x = var6x;
                        if (!var4x) {
                           var6x.setSelectedSlot(var5x);
                           boolean var9x = false /* VF: Semaphore variable */;

                           try {
                              var9x = true;
                              if (var4.gameMode.useItem(var5, InteractionHand.MAIN_HAND).consumesAction()) {
                                 ek.m(var5, InteractionHand.MAIN_HAND);
                                 var9x = false;
                              } else {
                                 var9x = false;
                              }
                           } finally {
                              if (var9x) {
                                 var6x.setSelectedSlot(var1);
                              }
                           }

                           var14x = var6x;
                        }

                        var14x.setSelectedSlot(var1);
                        this.K = var5.tickCount;
                     }
                  }, () -> {
                     boolean var3x = com.larpclient.loader.features.q0.a.bP;
                     if (var4.player == var5) {
                        byte var10000x = (byte)(this.C.isRuntimeActive() ? 1 : 0);
                        if (!var3x) {
                           if (var10000x == 0) {
                              return false;
                           }

                           float var4x;
                           var10000x = (byte)((var4x = var5.getXRot() - 70.0F) == 0.0F ? 0 : (var4x < 0.0F ? -1 : 1));
                        }

                        if (var3x) {
                           return (var10000x != 0);
                        }

                        if (var10000x >= 0) {
                           return true;
                        }
                     }

                     return false;
                  });
               }

               return com.larpclient.loader.features.q0.u.v.B;
            }

            var14.I = false;
            return var7 <= var2 ? com.larpclient.loader.features.q0.u.v.a : com.larpclient.loader.features.q0.u.v.L;
         }

         this.I = false;
      }

      return com.larpclient.loader.features.q0.u.v.L;
   }

   public boolean C() {
      return this.I;
   }

   public boolean Q(Runnable var1) {
      Minecraft var3 = Minecraft.getInstance();
      LocalPlayer var4 = var3.player;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var5 = J(var0 -> var0.is(Items.EXPERIENCE_BOTTLE));
      boolean var2 = (var10000 != 0);
      var10000 = var5;
      if (!var2) {
         if (var5 < 0) {
            return false;
         }

         var10000 = var4.getInventory().getSelectedSlot();
      }

      if (!var2) {
         if (var10000 != var5) {
            var4.getInventory().setSelectedSlot(var5);
         }

         var10000 = (q7.i(this.C) ? 1 : 0);
      }

      if (!var2) {
         if (var10000 != 0) {
            h_.S(this.C, com.larpclient.h_.d.P, var4.getYRot(), 88.0F, 0.35);
         }

         float var7;
         var10000 = (var7 = var4.getXRot() - 70.0F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      }

      if (!var2) {
         if (var10000 >= 0) {
            if (var2) {
               return (var4.tickCount != 0);
            }

            if (var4.tickCount - this.K >= 4) {
               boolean var8 = var4.isUsingItem();
               if (var2) {
                  return var8;
               }

               if (!var8) {
                  q7.j(this.C, () -> {
                     boolean var4x = com.larpclient.loader.features.q0.a.bP;
                     int var5x = J(var0 -> var0.is(Items.EXPERIENCE_BOTTLE));
                     if (!var4x) {
                        if (var5x < 0) {
                           return;
                        }

                        var4.getInventory().setSelectedSlot(var5x);
                        if (var4x) {
                           return;
                        }
                     }

                     if (var3.gameMode.useItem(var4, InteractionHand.MAIN_HAND).consumesAction()) {
                        ek.m(var4, InteractionHand.MAIN_HAND);
                        var1.run();
                     }

                     this.K = var4.tickCount;
                  }, () -> {
                     boolean var3x = com.larpclient.loader.features.q0.a.bP;
                     if (var3.player == var4) {
                        byte var10000x = (byte)(this.C.isRuntimeActive() ? 1 : 0);
                        if (!var3x) {
                           if (var10000x == 0) {
                              return false;
                           }

                           float var4x;
                           var10000x = (byte)((var4x = var4.getXRot() - 70.0F) == 0.0F ? 0 : (var4x < 0.0F ? -1 : 1));
                        }

                        if (var3x) {
                           return (var10000x != 0);
                        }

                        if (var10000x >= 0) {
                           return true;
                        }
                     }

                     return false;
                  });
               }
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum v { B, L, a }
}
