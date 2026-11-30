package com.larpclient.module;

import com.larpclient.bs;
import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.qm;
import com.larpclient.rm;
import com.larpclient.loader.p1;
import com.larpclient.loader.features.q2.bz;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public final class vg extends Module {
   private static vg b;
   private final com.larpclient.module.q h = this.addSetting(new com.larpclient.module.q(b(32122, -15496), b(32104, 488), true));
   private final com.larpclient.module.q E = this.addSetting(new com.larpclient.module.q(b(32111, -9296), b(32123, 11116), true));
   private final z p = this.addSetting(new z(b(32103, -27870), b(32106, -24618), 1.0, 1.0, 3.0, 1.0));
   private static  boolean K;
   private static Supplier<p1> k;
   private static Supplier<p1> G;
   private p1 A;
   private LocalPlayer e;
   private Object S;
   private String Y = b(32125, 1689);
   private static  String[] a;
   private static  String[] c;

   public vg() {
      super(b(32100, 1081), b(32124, -8002), Category.COMBAT, -1);
      b = this;
   }

   public static void z(Player var0, Entity var1) {
      net.minecraft.client.Minecraft var14 = null;
      boolean var16 = false;
      vg var3 = b;
      boolean var2 = v4.d;
      if (var3 != null && var0 == getMc().player) {
         label84: {
            p1 var4 = var3.p();
            p1 var10000 = var4;
            if (!var2) {
               if (var4 == null) {
                  break label84;
               }

               var10000 = var4;
            }

            var10000.forgetAttack();
         }

         if (var3.isRuntimeActive()) {
            Player var12 = var0;
            if (!var2) {
               if (var0 != getMc().player) {
                  return;
               }

               var12 = var0;
            }

            if (!var2) {
               if (!(var12 instanceof LocalPlayer)) {
                  return;
               }

               var12 = var0;
            }

            LocalPlayer var5 = (LocalPlayer)var12;
            if (!var2) {
               p1 var6 = var3.Q();
               if (var6 == null) {
                  return;
               }

               label64: {
                  label92: {
                     label93: {
                        boolean var13 = q7.b();
                        if (!var2) {
                           if (var13) {
                              break label92;
                           }

                           var14 = mc;
                           if (var2) {
                              break label93;
                           }

                           var13 = mc.options.keyAttack.isDown();
                        }

                        if (!var13) {
                           break label92;
                        }

                        var14 = mc;
                     }

                     HitResult var9 = var14.hitResult;
                     HitResult var15 = var9;
                     if (!var2) {
                        if (!(var9 instanceof EntityHitResult)) {
                           break label92;
                        }

                        var15 = var9;
                     }

                     EntityHitResult var8 = (EntityHitResult)var15;
                     if (var8.getEntity() == var1) {
                        var16 = true;
                        break label64;
                     }
                  }

                  var16 = false;
               }

               boolean var7 = var16;
               boolean var10 = var3.L(var1);
               boolean var11 = var6.qualifies(
                  var7,
                  var3.n(var5),
                  var5.isSprinting(),
                  mc.options.keyUp.isDown(),
                  mc.options.keyDown.isDown(),
                  mc.options.keyShift.isDown(),
                  var5.getAttackStrengthScale(0.5F),
                  var10
               );
               if (!var2) {
                  var6.beginAttack(var0, var1, var11);
                  if (!var11) {
                     return;
                  }

                  var3.e = var5;
               }

               var3.S = mc.level;
               return;
            }
         }
      }
   }

   public static void U(Player var0, Entity var1) {
      boolean var2;
      p1 var5;
      label24: {
         vg var3 = b;
         var2 = v4.d;
         vg var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               var5 = null;
               break label24;
            }

            var10000 = var3;
         }

         var5 = var10000.p();
      }

      p1 var4 = var5;
      var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.observeAttack(var0, var1);
   }

   public static void o(Player var0, Entity var1) {
      vg var3 = b;
      boolean var2 = v4.d;
      if (var3 != null && var0 == getMc().player) {
         p1 var4 = var3.p();
         p1 var10000 = var4;
         if (!var2) {
            if (var4 == null) {
               return;
            }

            var10000 = var4;
         }

         boolean var5 = var10000.finishAttack(var0, var1);
         if (!var2) {
            if (!var5) {
               return;
            }

            var5 = var3.isRuntimeActive();
         }

         if (var5 && var0 == var3.e) {
            vg var6 = var3;
            if (!var2) {
               if (!var3.n(var3.e)) {
                  return;
               }

               var4.arm(var3.p.getValue().intValue());
               var6 = var3;
            }

            var6.Y = b(32127, -6462);
            gw.a(b(32126, 15340), b(32097, 31346), var3.p.getValue().intValue());
         }
      }
   }

   public static Input v(LocalPlayer var0, Input var1) {
      com.larpclient.loader.p1 var9 = null;
      vg var3 = b;
      boolean var2 = v4.d;
      vg var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (!var10000.isRuntimeActive()) {
            return var1;
         }

         var10000 = var3;
      }

      p1 var4 = var10000.Q();
      if (var4 == null) {
         return var1;
      }

      label103: {
         var10000 = var3;
         label47:
         if (!var2) {
            if (var3.e == var0) {
               var10000 = var3;
               if (var2) {
                  break label47;
               }

               if (var3.S == getMc().level) {
                  var10000 = var3;
                  if (var2) {
                     break label47;
                  }

                  if (var3.n(var0)) {
                     if (var2) {
                        return var1;
                     }

                     if (var1.forward()) {
                        if (var2) {
                           return var1;
                        }

                        label54:
                        if (!var1.backward()) {
                           boolean var8 = var1.shift();
                           if (!var2) {
                              if (var8) {
                                 break label54;
                              }

                              var9 = var4;
                              if (var2) {
                                 break label103;
                              }

                              var8 = var4.poll(var0.tickCount, true);
                           }

                           if (!var8) {
                              var3.Y = b(32125, 1689);
                              return var1;
                           }

                           var3.Y = b(32108, -31034);
                           bs.P();
                           var0.setSprinting(false);
                           var9 = var4;
                           break label103;
                        }
                     }
                  }
               }
            }

            var10000 = var3;
         }

         var10000.u(b(32101, 11586));
         return var1;
      }

      Input var5 = var9.release(var1);
      var0.input.moveVector = var4.vector(var5);
      return var5;
   }

   public static boolean i() {
      com.larpclient.module.vg var7 = null;
      boolean var10000 = v4.d;
      vg var1 = b;
      Minecraft var2 = getMc();
      boolean var0 = var10000;
      vg var4 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var4 = var1;
      }

      var10000 = var4.isRuntimeActive();
      if (var0) {
         return var10000;
      }

      if (!var10000) {
         return false;
      }

      label83: {
         LocalPlayer var6 = var2.player;
         if (!var0) {
            if (var2.player == null) {
               return false;
            }

            var7 = var1;
            if (var0) {
               break label83;
            }

            var6 = var1.e;
         }

         if (var6 == var2.player) {
            var7 = var1;
            if (var0) {
               break label83;
            }

            label55:
            if (var1.S == var2.level) {
               vg var8 = var1;
               if (!var0) {
                  if (!var1.n(var2.player)) {
                     break label55;
                  }

                  var8 = var1;
               }

               p1 var3 = var8.p();
               p1 var9 = var3;
               if (!var0) {
                  if (var3 == null) {
                     return false;
                  }

                  var9 = var3;
               }

               var10000 = var9.suppressing(var2.player.tickCount);
               if (var0) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }

               return false;
            }
         }

         var7 = var1;
      }

      var7.u(b(32110, 31764));
      return false;
   }

   private boolean n(LocalPlayer var1) {
      boolean var7 = false;
      boolean var2 = v4.d;
      LocalPlayer var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (var10000 == getMc().player) {
         boolean var5 = pk.G();
         if (var2) {
            return var5;
         }

         if (var5) {
            boolean var10 = q7.K();
            if (var2) {
               return var10;
            }

            if (var10) {
               boolean var11 = mc.isWindowActive();
               if (var2) {
                  return var11;
               }

               if (var11 && qe.E() == qe.i.K) {
                  boolean var12 = var1.isUsingItem();
                  if (var2) {
                     return var12;
                  }

                  if (!var12) {
                     boolean var13 = var1.isInWater();
                     if (var2) {
                        return var13;
                     }

                     if (!var13) {
                        boolean var14 = var1.isInLava();
                        if (var2) {
                           return var14;
                        }

                        if (!var14) {
                           boolean var15 = var1.onClimbable();
                           if (var2) {
                              return var15;
                           }

                           if (!var15) {
                              boolean var16 = var1.isPassenger();
                              if (var2) {
                                 return var16;
                              }

                              if (!var16) {
                                 boolean var17 = var1.getAbilities().flying;
                                 if (var2) {
                                    return var17;
                                 }

                                 if (!var17) {
                                    boolean var18 = var1.isFallFlying();
                                    if (var2) {
                                       return var18;
                                    }

                                    if (!var18) {
                                       boolean var19 = var1.isSleeping();
                                       if (var2) {
                                          return var19;
                                       }

                                       if (!var19) {
                                          boolean var20 = var1.isMobilityRestricted();
                                          if (var2) {
                                             return var20;
                                          }

                                          if (!var20) {
                                             if (var2) {
                                                return var1.noPhysics;
                                             }

                                             if (!var1.noPhysics) {
                                                boolean var21 = var1.isCrouching();
                                                if (var2) {
                                                   return var21;
                                                }

                                                if (!var21) {
                                                   boolean var22 = var1.isShiftKeyDown();
                                                   if (var2) {
                                                      return var22;
                                                   }

                                                   if (!var22) {
                                                      boolean var23 = qm.Y();
                                                      if (var2) {
                                                         return var23;
                                                      }

                                                      if (!var23) {
                                                         dc var4;
                                                         label89: {
                                                            label151: {
                                                               ds var3 = ds.e();
                                                               var4 = dc.j();
                                                               ds var6 = var3;
                                                               if (!var2) {
                                                                  if (var3 == null) {
                                                                     break label151;
                                                                  }

                                                                  var6 = var3;
                                                               }

                                                               var7 = var6.H();
                                                               if (var2) {
                                                                  break label89;
                                                               }

                                                               if (var7) {
                                                                  return false;
                                                               }
                                                            }

                                                            var7 = rm.T();
                                                         }

                                                         if (!var7) {
                                                            label76: {
                                                               label153: {
                                                                  dc var8 = var4;
                                                                  if (!var2) {
                                                                     if (var4 == null) {
                                                                        break label153;
                                                                     }

                                                                     var8 = var4;
                                                                  }

                                                                  var9 = var8.j();
                                                                  if (var2) {
                                                                     break label76;
                                                                  }

                                                                  if (var9) {
                                                                     return false;
                                                                  }
                                                               }

                                                               var9 = v6.y();
                                                            }

                                                            if (var2) {
                                                               return var9;
                                                            }

                                                            if (!var9) {
                                                               return true;
                                                            }
                                                         }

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
            }
         }
      }

      return false;
   }

   private boolean L(Entity var1) {

      vg var7 = null;
      boolean var2 = v4.d;
      boolean var10000 = var1 instanceof LivingEntity;
      if (!var2) {
         if (var10000) {
            LivingEntity var3 = (LivingEntity)var1;
            if (var1 != mc.player) {
               var10000 = var3.isAlive();
               if (var2) {
                  return var10000;
               }

               if (var10000) {
                  var10000 = var1.isRemoved();
                  if (var2) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var1.isSpectator();
                     if (var2) {
                        return var10000;
                     }

                     label88:
                     if (!var10000) {
                        Entity var5 = var1;
                        if (!var2) {
                           if (var1.level() != mc.level) {
                              break label88;
                           }

                           var5 = var1;
                        }

                        var10000 = var5.isInvisible();
                        if (var2) {
                           return var10000;
                        }

                        if (!var10000) {
                           var10000 = mc.player.isAlliedTo(var1);
                           if (var2) {
                              return var10000;
                           }

                           label81:
                           if (!var10000) {
                              var10000 = this.h.getValue();
                              if (!var2) {
                                 if (var10000) {
                                    var10000 = var1 instanceof Player;
                                    if (var2) {
                                       return var10000;
                                    }

                                    if (!var10000) {
                                       break label81;
                                    }
                                 }

                                 var10000 = mc.player.hasLineOfSight(var1);
                              }

                              if (var2) {
                                 return var10000;
                              }

                              label75:
                              if (var10000) {
                                 label128: {
                                    Object var6 = var1;
                                    if (!var2) {
                                       if (q7.f(var1) > mc.player.entityInteractionRange() + 1.0E-7) {
                                          break label75;
                                       }

                                       var7 = this;
                                       if (var2) {
                                          break label128;
                                       }

                                       var6 = this.E.getValue();
                                    }

                                    if ((Boolean)var6) {
                                       boolean var8 = r(mc.player);
                                       if (var2) {
                                          return var8;
                                       }

                                       if (!var8) {
                                          return false;
                                       }
                                    }

                                    var7 = rm.O(w0.class);
                                 }

                                 w0 var4 = (w0)var7;
                                 var10000 = var1 instanceof Player;
                                 if (!var2) {
                                    label59:
                                    if (var10000) {
                                       w0 var10 = var4;
                                       if (!var2) {
                                          if (var4 == null) {
                                             break label59;
                                          }

                                          var10 = var4;
                                       }

                                       var10000 = var10.p(var1.getName().getString());
                                       if (var2) {
                                          return var10000;
                                       }

                                       if (var10000) {
                                          return false;
                                       }
                                    }

                                    var10000 = true;
                                 }

                                 return var10000;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean r(Player var0) {
      boolean var10000 = v4.d;
      ItemStack var2 = var0.getMainHandItem();
      boolean var1 = var10000;
      ItemStack var3 = var2;
      if (!var1) {
         if (var2.isEmpty()) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.is(ItemTags.SWORDS);
      if (var1) {
         return var10000;
      }

      if (var10000) {
         return true;
      }

      var10000 = var2.is(ItemTags.AXES);
      if (var1) {
         return var10000;
      }

      if (var10000) {
         return true;
      }

      var10000 = var2.is(ItemTags.MELEE_WEAPON_ENCHANTABLE);
      return var1 ? var10000 : var10000;
   }

   private void u(String var1) {
      boolean var2 = v4.d;
      p1 var3 = this.p();
      if (!var2) {
         if (var3 != null) {
            p1 var10000 = var3;
            if (!var2) {
               if (var3.pending()) {
                  gw.a(b(32120, -2846), b(32107, -3700), var1);
               }

               var10000 = var3;
            }

            var10000.clear();
         }

         this.Y = b(32113, -23864);
      }
   }

   private p1 Q() {
      boolean var1 = v4.d;
      p1 var2;
      if (K) {
         var2 = k;
         if (!var1) {
            if (k == null) {
               return null;
            }

            var2 = k.get();
         }

         var2 = var2;
      } else {
         var2 = this.b();
      }

      return var2;
   }

   private p1 p() {
      boolean var1 = v4.d;
      p1 var2;
      if (K) {
         var2 = G;
         if (!var1) {
            if (G == null) {
               return null;
            }

            var2 = G.get();
         }

         var2 = var2;
      } else {
         var2 = this.b();
      }

      return var2;
   }

   private p1 b() {
      boolean var1 = v4.d;
      vg var10000 = this;
      if (!var1) {
         if (this.A == null) {
            this.A = new bz();
         }

         var10000 = this;
      }

      return var10000.A;
   }

   public static void N(Supplier<p1> var0, Supplier<p1> var1) {
      if (!K) {
         throw new IllegalStateException(b(32099, -12948));
      }

      k = Objects.requireNonNull(var0);
      G = Objects.requireNonNull(var1);
   }

   public static void O(LocalPlayer var0) {
      vg var2 = b;
      boolean var1 = v4.d;
      vg var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.e != var0) {
            return;
         }

         var10000 = var2;
      }

      var10000.u(b(32102, -4643));
   }

   @Override
   public void onEnable() {
      this.u(b(32098, 31671));
   }

   @Override
   public void onDisable() {
      this.u(b(32109, 10703));
      this.e = null;
      this.S = null;
   }

   public static void x() {
      vg var1 = b;
      boolean var0 = v4.d;
      vg var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.isRuntimeActive()) {
            var1.u(b(32096, 4863));
            return;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (var10000.e == null) {
            return;
         }

         var10000 = var1;
      }

      label39:
      if (!var0) {
         if (var10000.e == getMc().player) {
            var10000 = var1;
            if (var0) {
               break label39;
            }

            if (var1.S == mc.level) {
               var10000 = var1;
               if (var0) {
                  break label39;
               }

               if (var1.n(mc.player)) {
                  return;
               }
            }
         }

         var10000 = var1;
      }

      var10000.u(b(32121, 29643));
   }

   @Override
   public void onTick() {
      x();
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M);
   }

   @Override
   public String getStatus() {
      return this.Y;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
