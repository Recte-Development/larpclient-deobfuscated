package com.larpclient;

import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;

public final class rp {
   private static final bc B = new bc();

   public static void y(final bc.q var0, int var1, final Predicate<ItemStack> var2) {
      boolean var10000 = qe.L;
      final Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      final LocalPlayer var5 = var4.player;
      if (!var3) {
         if (var5 == null) {
            B.q(var0);
            return;
         }

         B.z(var0, new bc.n() {
            private static  String[] a;
            private static  String[] b;

            @Override
            public Object player() {
               return var5;
            }

            @Override
            public int tick() {
               return var5.tickCount;
            }

            @Override
            public boolean current() {
               boolean var1x = qe.L;
               var var10000x = this;
               if (!var1x) {
                  if (var4.player != var5) {
                     return false;
                  }

                  var10000x = this;
               }

               if (!var1x) {
                  if (var4.level != var5.level()) {
                     return false;
                  }

                  var10000x = this;
               }

               boolean var2x = var5.isAlive();
               return var1x ? var2x : var2x;
            }

            @Override
            public boolean allowed() {
               boolean var1x = qe.L;
               var var10000x = this;
               if (!var1x) {
                  if (!this.current()) {
                     return false;
                  }

                  var10000x = this;
               }

               boolean var2x = var5.isSpectator();
               if (!var1x) {
                  if (var2x) {
                     return false;
                  }

                  var2x = qe.q();
               }

               return var1x ? var2x : !var2x;
            }

            @Override
            public int selected() {
               return var5.getInventory().selected;
            }

            @Override
            public void select(int var1) {
               var5.getInventory().selected = var1;
            }

            @Override
            public boolean usable(int var1) {
               boolean var10000x = qe.L;
               ItemStack var3x = var5.getInventory().getItem(var1);
               boolean var2x = var10000x;
               var10000x = var3x.isEmpty();
               if (!var2x) {
                  if (var10000x) {
                     return false;
                  }

                  var10000x = var2.test(var3x);
               }

               return var2x ? var10000x : var10000x;
            }

            @Override
            public boolean usingItem() {
               return var5.isUsingItem();
            }

            @Override
            public boolean manualUse() {
               boolean var1x = qe.L;
               if (rp.v() == null) {
                  boolean var10000x = pk.M(var4.options.keyUse);
                  if (var1x) {
                     return var10000x;
                  }

                  if (var10000x) {
                     return true;
                  }
               }

               return false;
            }

            @Override
            public void holdUse(boolean var1) {
               var4.options.keyUse.setDown(var1);
            }

            @Override
            public void releaseUse() {
      $anon1 var5x = null;
               boolean var1x;
               boolean var3x;
               label51: {
                  label54: {
                     var1x = qe.L;
                     var var10000x = this;
                     if (!var1x) {
                        if (var4.player == null) {
                           break label54;
                        }

                        var10000x = this;
                     }

                     var3x = var10000x.manualUse();
                     if (var1x) {
                        break label51;
                     }

                     if (var3x) {
                        var3x = true;
                        break label51;
                     }
                  }

                  var3x = false;
               }

               boolean var2x;
               label56: {
                  var2x = var3x;
                  Minecraft var4x = var4;
                  if (!var1x) {
                     var4.options.keyUse.setDown(var2x);
                     if (var4.player != var5) {
                        return;
                     }

                     var5x = this;
                     if (var1x) {
                        break label56;
                     }

                     var4x = var4;
                  }

                  if (var4x.gameMode == null) {
                     return;
                  }

                  var5x = this;
               }

               var3x = var5.isUsingItem();
               if (!var1x) {
                  if (!var3x) {
                     return;
                  }

                  var3x = var2x;
               }

               if (!var3x) {
                  var4.gameMode.releaseUsingItem(var5);
               }
            }

            @Override
            public boolean startUnderScreen() {
               boolean var10000x = qe.L;
               Screen var2x = rp.v();
               boolean var1x = var10000x;
               if (var2x != null) {
                  Minecraft var3x = var4;
                  if (!var1x) {
                     if (var4.gameMode == null) {
                        return false;
                     }

                     var3x = var4;
                  }

                  var10000x = var3x.gameMode.isDestroying();
                  if (var1x) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     var10000x = var5.isHandsBusy();
                     if (var1x) {
                        return var10000x;
                     }

                     if (!var10000x) {
                        if (var1x) {
                           return q7.a(() -> {
                              InteractionResult var4xxx = var4.gameMode.useItem(var5, InteractionHand.MAIN_HAND);
                              gw.C(a(-17687, -14320), a(-17688, 6318), var0, var5.getInventory().selected, var2x.getClass().getSimpleName(), var4xxx);
                           });
                        }

                        if (var5.connection.hasClientLoaded()) {
                           return q7.a(() -> {
                              InteractionResult var4xxx = var4.gameMode.useItem(var5, InteractionHand.MAIN_HAND);
                              gw.C(a(-17687, -14320), a(-17688, 6318), var0, var5.getInventory().selected, var2x.getClass().getSimpleName(), var4xxx);
                           });
                        }
                     }
                  }
               }

               return false;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            static { /* Obfuscated string initialization removed. */ }

            private static String a(int var0x, int var1x) { return ""; }
         }, var1);
      }
   }

   private static Screen v() {
      return Minecraft.getInstance().gui.screen();
   }

   public static void A(bc.q var0) {
      B.q(var0);
   }

   public static void a() {
      B.t();
   }

   private rp() {
   }
}
