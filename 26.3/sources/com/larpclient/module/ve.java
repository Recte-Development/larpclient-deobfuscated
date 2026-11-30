package com.larpclient.module;

import com.larpclient.q7;
import com.larpclient.loader.po;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ve extends Module {
   private final z Q = this.addSetting(new z("Combat", "Combat interaction range", 3.5, 3.0, 6.0, 0.1));
   private final z t = this.addSetting(new z("Block", "Block interaction range", 4.5, 4.5, 8.0, 0.1));
   private final i h = this.addSetting(new i("Mode", "Fixed or nearby-target-limited range", "Normal", "Normal", "Dynamic"));
   private final com.larpclient.module.q O = this.addSetting(new com.larpclient.module.q("OnlySword", "Only while holding a supported weapon (includes axes, trident and mace)", false));
   private static ve Y;
   private static  boolean C;
   private static Supplier<po> j;
   private static Supplier<po> A;
   private po B;
   private static  String[] a;
   private static  String[] b;

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   public ve() {
      super("Reach", "Changes how far you can hit and reach blocks", Category.COMBAT, -1);
      Y = this;
   }

   public static ve L() {
      return Y;
   }

   public static boolean w() {
      boolean var10000 = v4.d;
      LocalPlayer var1 = getMc().player;
      boolean var0 = var10000;
      LocalPlayer var3 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var3 = var1;
      }

      ItemStack var2 = var3.getMainHandItem();
      var10000 = var2.is(Items.WOODEN_SWORD);
      if (!var0) {
         if (!var10000) {
            var10000 = var2.is(Items.STONE_SWORD);
            if (var0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var2.is(Items.IRON_SWORD);
               if (var0) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var2.is(Items.GOLDEN_SWORD);
                  if (var0) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var2.is(Items.DIAMOND_SWORD);
                     if (var0) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = var2.is(Items.NETHERITE_SWORD);
                        if (var0) {
                           return var10000;
                        }

                        if (!var10000) {
                           var10000 = var2.is(Items.WOODEN_AXE);
                           if (var0) {
                              return var10000;
                           }

                           if (!var10000) {
                              var10000 = var2.is(Items.STONE_AXE);
                              if (var0) {
                                 return var10000;
                              }

                              if (!var10000) {
                                 var10000 = var2.is(Items.IRON_AXE);
                                 if (var0) {
                                    return var10000;
                                 }

                                 if (!var10000) {
                                    var10000 = var2.is(Items.GOLDEN_AXE);
                                    if (var0) {
                                       return var10000;
                                    }

                                    if (!var10000) {
                                       var10000 = var2.is(Items.DIAMOND_AXE);
                                       if (var0) {
                                          return var10000;
                                       }

                                       if (!var10000) {
                                          var10000 = var2.is(Items.NETHERITE_AXE);
                                          if (var0) {
                                             return var10000;
                                          }

                                          if (!var10000) {
                                             var10000 = var2.is(Items.TRIDENT);
                                             if (var0) {
                                                return var10000;
                                             }

                                             if (!var10000) {
                                                var10000 = var2.is(Items.MACE);
                                                if (var0) {
                                                   return var10000;
                                                }

                                                if (!var10000) {
                                                   return false;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private boolean G() {
      return this.isInGame();
   }

   private boolean v() {
      boolean var1 = v4.d;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!((ve)var10000).G()) {
            return false;
         }

         var10000 = this.O.getValue();
      }

      boolean var2 = (Boolean)var10000;
      if (var1) {
         return var2;
      }

      if (!var2) {
         return true;
      }

      var2 = w();
      return var1 ? var2 : var2;
   }

   @Override
   public String getStatus() {
      return this.v() ? "Configured range active" : "Waiting for player or weapon condition";
   }

   @Override
   public void onTick() {
      boolean var1;
      po var3;
      label35: {
         var1 = v4.d;
         ve var10000 = this;
         if (!var1) {
            if (!this.isRuntimeActive()) {
               var3 = null;
               break label35;
            }

            var10000 = this;
         }

         var3 = var10000.f();
      }

      po var2 = var3;
      if (!var1) {
         label26:
         if (this.v()) {
            var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label26;
               }

               var3 = var2;
            }

            var3.apply(mc.player, mc.level, this.Q.getValue(), this.t.getValue(), this.h.b("Dynamic"), mc.getSingleplayerServer());
            return;
         }

         this.A();
      }
   }

   @Override
   public void onDisable() {
      this.A();
   }

   private void A() {
      boolean var10000 = v4.d;
      po var2 = this.s();
      boolean var1 = var10000;
      po var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.release();
   }

   public void j(AttributeInstance var1) {
      boolean var10000 = v4.d;
      po var3 = this.s();
      boolean var2 = var10000;
      po var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.serverAttribute(var1);
   }

   private po f() {
      boolean var1 = v4.d;
      if (!C) {
         ve var3 = this;
         if (!var1) {
            if (this.B == null) {
               this.B = new com.larpclient.loader.features.q2.v();
            }

            var3 = this;
         }

         return var3.B;
      } else {
         Object var10000 = j;
         if (!var1) {
            if (j == null) {
               return null;
            }

            var10000 = j.get();
         }

         return (po)var10000;
      }
   }

   private po s() {
      boolean var1 = v4.d;
      po var2;
      if (C) {
         var2 = A;
         if (!var1) {
            if (A == null) {
               return null;
            }

            var2 = A.get();
         }

         var2 = var2;
      } else {
         var2 = this.B;
      }

      return var2;
   }

   public static void w(Supplier<po> var0, Supplier<po> var1) {
      if (!C) {
         throw new IllegalStateException("The streamed Reach host requires its bootstrap marker");
      }

      j = Objects.requireNonNull(var0);
      A = Objects.requireNonNull(var1);
   }

   public double L$D() {
      boolean var1 = v4.d;
      Minecraft var10000 = getMc();
      if (!var1) {
         if (var10000.player == null) {
            return 3.0;
         }

         var10000 = getMc();
      }

      return var10000.player.entityInteractionRange();
   }

   public double I() {
      return this.L$D();
   }

   public double V() {
      return this.L$D();
   }

   public double v$D() {
      boolean var1 = v4.d;
      Minecraft var10000 = getMc();
      if (!var1) {
         if (var10000.player == null) {
            return 4.5;
         }

         var10000 = getMc();
      }

      return var10000.player.blockInteractionRange();
   }

   public boolean K(Entity var1) {
      return q7.V(var1, this.L$D());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
