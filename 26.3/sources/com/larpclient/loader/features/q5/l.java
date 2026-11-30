package com.larpclient.loader.features.q5;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.q_;
import com.larpclient.r7;
import com.larpclient.loader.f0;
import com.larpclient.module.Module;
import com.larpclient.module.dj;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public final class l implements f0 {
   static int A;
   static final int e = 10;
   static final int x = 3;
   static final int O = 8;
   private com.larpclient.loader.f0.p U;
   private r7 Z;
   private LocalPlayer j;
   private ClientLevel P;
   private int W = -1073741824;
   private int C;
   private int S;
   private int n;
   private boolean u;
   private boolean V;
   private boolean L;
   private static  String[] a;
   private static  String[] b;

   public void attach(com.larpclient.loader.f0.p var1) {
      this.U = var1;
      Module var2 = var1.module();
      this.Z = new r7(var2);
   }

   public void enable() {
      l var3;
      int var4;
      label14: {
         boolean var10000 = com.larpclient.loader.features.q5.e.d;
         Minecraft var2 = Minecraft.getInstance();
         this.H();
         boolean var1 = var10000;
         this.Z.B();
         var3 = this;
         LocalPlayer var10001 = var2.player;
         if (!var1) {
            this.j = var2.player;
            this.P = var2.level;
            var3 = this;
            if (var2.player == null) {
               var4 = -1073741824;
               break label14;
            }

            var10001 = var2.player;
         }

         var4 = var10001.tickCount;
      }

      var3.W = var4;
   }

   public void disable() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      l var10000 = this;
      if (!var1) {
         if (this.U == null) {
            return;
         }

         q7.y(this.U.module());
         this.H();
         this.Z.B();
         this.j = null;
         var10000 = this;
      }

      var10000.P = null;
   }

   private void H() {
      this.Z.b();
      this.S = 0;
      this.u = false;
      this.V = false;
      this.L = false;
   }

   private boolean Y() {
      Minecraft var5 = null;
      Minecraft var7 = null;
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      Minecraft var2 = Minecraft.getInstance();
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
         if (var3.player != this.j) {
            return false;
         }

         var3 = var2;
      }

      if (var3.level == this.P) {
         var10000 = pk.G();
         if (!var1) {
            if (!var10000) {
               return false;
            }

            var10000 = q7.n();
         }

         label102: {
            if (!var1) {
               if (!var10000) {
                  return false;
               }

               var5 = var2;
               if (var1) {
                  break label102;
               }

               var10000 = var2.player.getAbilities().flying;
            }

            if (var10000) {
               return false;
            }

            var5 = var2;
         }

         LocalPlayer var6 = var5.player;
         if (!var1) {
            if (var5.player.isPassenger()) {
               return false;
            }

            var6 = var2.player;
         }

         label104: {
            if (!var1) {
               if (var6.isInWater()) {
                  return false;
               }

               var7 = var2;
               if (var1) {
                  break label104;
               }

               var6 = var2.player;
            }

            if (var6.isInLava()) {
               return false;
            }

            var7 = var2;
         }

         var10000 = var7.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
         if (!var1) {
            if (!var10000) {
               return false;
            }

            var10000 = this.U.frozen();
         }

         if (var1) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      }

      return false;
   }

   public void tick() {
      l var11 = null;
      l var14 = null;
      l var15 = null;
      l var6 = null;
      Minecraft var8 = null;
      int var9 = 0;
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      Minecraft var2 = Minecraft.getInstance();
      if (!var1) {
         this.Z.i();
         label214:
         if (this.Y()) {
            int var10000 = (this.U.claimedByOther() ? 1 : 0);
            if (!var1) {
               if (var10000 != 0) {
                  break label214;
               }

               var10000 = var2.player.tickCount;
            }

            int var3 = var10000;
            var10000 = this.S;
            if (!var1) {
               if (this.S != 0) {
                  this.A(var3);
                  return;
               }

               var10000 = (var2.player.onGround() ? 1 : 0);
            }

            label221: {
               if (!var1) {
                  if (var10000 != 0) {
                     label224: {
                        label225: {
                           this.u = false;
                           var15 = this;
                           if (!var1) {
                              if (this.V) {
                                 var10000 = var3;
                                 if (var1) {
                                    break label225;
                                 }

                                 if (var3 - this.C > 10) {
                                    this.V = false;
                                 }
                              }

                              var15 = this;
                           }

                           if (var1) {
                              break label224;
                           }

                           var10000 = (var15.U.combatRelaunch() ? 1 : 0);
                        }

                        if (var10000 == 0) {
                           return;
                        }

                        var15 = this;
                     }

                     if (!var1) {
                        if (var15.V) {
                           return;
                        }

                        this.Z.V();
                        this.C = var3;
                        var15 = this;
                     }

                     var15.V = true;
                     gw.a("ElytraHelper", "Relaunch jump through the jump key; waiting {} ticks", new Object[]{r7.I(this.U.relaunchDelay())});
                     return;
                  }

                  var6 = this;
                  if (var1) {
                     break label221;
                  }

                  var10000 = (this.V ? 1 : 0);
               }

               if (var10000 != 0) {
                  var6 = this;
                  if (var1) {
                     break label221;
                  }

                  if (!this.U.combatRelaunch()) {
                     this.V = false;
                  }
               }

               var6 = this;
            }

            if (!var1) {
               if (var6.V) {
                  if (var3 - this.C >= r7.I(this.U.relaunchDelay())) {
                     this.c(this.U.relaunchFirework());
                     this.V = false;
                     this.u = true;
                  }

                  return;
               }

               var6 = this;
            }

            label190: {
               label226: {
                  label227: {
                     boolean var7 = var6.U.autoStart();
                     if (!var1) {
                        label185: {
                           if (var7) {
                              var8 = var2;
                              if (var1) {
                                 break label185;
                              }

                              if (!var2.player.isFallFlying()) {
                                 var8 = var2;
                                 if (var1) {
                                    break label185;
                                 }

                                 if (var2.player.fallDistance > 0.0) {
                                    boolean var17;
                                    label131: {
                                       label229: {
                                          l var10001 = this;
                                          if (!var1) {
                                             if (!this.U.fastStart()) {
                                                break label229;
                                             }

                                             var10001 = this;
                                          }

                                          var17 = var10001.u;
                                          if (var1) {
                                             break label131;
                                          }

                                          if (!var10001.u) {
                                             var17 = true;
                                             break label131;
                                          }
                                       }

                                       var17 = false;
                                    }

                                    this.c(var17);
                                    this.u = true;
                                    return;
                                 }
                              }
                           }

                           var8 = var2;
                        }

                        if (var1) {
                           break label227;
                        }

                        var7 = var8.player.isFallFlying();
                     }

                     if (!var7) {
                        break label226;
                     }

                     var8 = var2;
                  }

                  var9 = (q_.i(var8.getWindow().handle(), this.U.fireworkKey()) ? 1 : 0);
                  if (var1) {
                     break label190;
                  }

                  if (var9 != 0) {
                     var9 = 1;
                     break label190;
                  }
               }

               var9 = 0;
            }

            label231: {
               byte var4 = var9;
               var10000 = var4;
               label164:
               if (!var1) {
                  if (var4 != 0) {
                     var10000 = var3;
                     if (var1) {
                        break label164;
                     }

                     if (var3 - this.W >= A) {
                        this.h(() -> {
                           boolean var2x;
                           Minecraft var3x;
                           label34: {
                              var2x = com.larpclient.loader.features.q5.e.d;
                              boolean var10000x = this.Y();
                              if (!var2x) {
                                 if (!var10000x) {
                                    return false;
                                 }

                                 var3x = var2;
                                 if (var2x) {
                                    break label34;
                                 }

                                 var10000x = var2.player.isFallFlying();
                              }

                              if (!var10000x) {
                                 return false;
                              }

                              var3x = var2;
                           }

                           boolean var4x = q_.i(var3x.getWindow().handle(), this.U.fireworkKey());
                           return var2x ? var4x : var4x;
                        });
                        if (!var1) {
                           return;
                        }
                     }
                  }

                  var11 = this;
                  if (var1) {
                     break label231;
                  }

                  var10000 = (this.U.autoFirework() ? 1 : 0);
               }

               if (var10000 == 0) {
                  return;
               }

               var11 = this;
            }

            label233: {
               label234: {
                  var10000 = (var11.v() ? 1 : 0);
                  if (!var1) {
                     if (var10000 == 0) {
                        return;
                     }

                     var10000 = var3;
                     if (var1) {
                        break label234;
                     }

                     var10000 = var3 - this.W;
                  }

                  if (var10000 < r7.I(this.U.delay())) {
                     return;
                  }

                  var14 = this;
                  if (var1) {
                     break label233;
                  }

                  var10000 = (this.Y(var3) ? 1 : 0);
               }

               if (var10000 != 0) {
                  return;
               }

               var14 = this;
            }

            var14.h(() -> {
               boolean var2x = com.larpclient.loader.features.q5.e.d;
               l var10000x = this;
               if (!var2x) {
                  if (!this.Y()) {
                     return false;
                  }

                  var10000x = this;
               }

               if (!var2x) {
                  if (!var10000x.v()) {
                     return false;
                  }

                  var10000x = this;
               }

               boolean var3x = var10000x.Y(var2.player.tickCount);
               return var2x ? var3x : !var3x;
            });
            return;
         }

         q7.y(this.U.module());
         this.H();
      }
   }

   private boolean Y(int var1) {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (var10000 != 0);
      var10000 = var1;
      if (!var2) {
         if (var1 - this.W >= 8) {
            byte var5 = (byte)(r7.A(var3.player) ? 1 : 0);
            if (var2) {
               return (var5 != 0);
            }

            if (var5 == 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private void A(int var1) {
      String var6 = null;
      l var7 = null;
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = (var10000 != 0);
      var10000 = var1;
      if (!var2) {
         if (var1 > this.n) {
            q7.y(this.U.module());
            this.H();
            gw.a("ElytraHelper", "Takeoff timed out; released jump input", new Object[0]);
            return;
         }

         var10000 = this.S;
      }

      if (!var2) {
         if (var10000 == 2) {
            if (var3.player.onGround()) {
               this.H();
               return;
            }

            this.Z.V();
            this.S = 3;
            if (!var2) {
               return;
            }
         }

         var10000 = (var3.player.isFallFlying() ? 1 : 0);
      }

      int var4;
      String var10001;
      Object[] var10002;
      int var10005;
      label57: {
         label71: {
            var4 = var10000;
            var6 = "ElytraHelper";
            var10001 = "Takeoff {}; firework={}";
            var10002 = new Object[]{var4 != 0 ? "started" : "did not start", null};
            var10005 = (this.L ? 1 : 0);
            if (!var2) {
               if (!this.L) {
                  break label71;
               }

               var10005 = var4;
            }

            if (var2) {
               break label57;
            }

            if (var10005 != 0) {
               var10005 = 1;
               break label57;
            }
         }

         var10005 = 0;
      }

      label46: {
         var10002[1] = Boolean.valueOf((var10005 != 0));
         gw.a(var6, var10001, var10002);
         if (!var2) {
            if (var4 != 0) {
               var7 = this;
               if (var2) {
                  break label46;
               }

               if (this.L) {
                  this.h(() -> {
                     boolean var2x = com.larpclient.loader.features.q5.e.d;
                     boolean var10000x = this.Y();
                     if (!var2x) {
                        if (!var10000x) {
                           return false;
                        }

                        var10000x = var3.player.isFallFlying();
                     }

                     return var2x ? var10000x : var10000x;
                  });
               }
            }

            this.S = 0;
         }

         var7 = this;
      }

      var7.L = false;
   }

   private void h(BooleanSupplier var1) {
      this.Z.s(var1, 4.0, 0, () -> this.W = Minecraft.getInstance().player.tickCount);
   }

   private void c(boolean var1) {
      this.Z.D();
      this.L = var1;
      this.S = 2;
      this.n = Minecraft.getInstance().player.tickCount + 3;
   }

   private boolean v() {
      int var9 = 0;
      boolean var1;
      Minecraft var2;
      Object var7;
      label54: {
         label53: {
            var7 = com.larpclient.loader.features.q5.e.d;
            var2 = Minecraft.getInstance();
            var1 = (boolean)var7;
            var7 = this.U.onlyWhileGliding();
            if (!var1) {
               if (!var7) {
                  break label53;
               }

               var7 = var2.player;
               if (var1) {
                  break label54;
               }

               var7 = var2.player.isFallFlying();
            }

            if (!var7) {
               return false;
            }
         }

         var7 = dj.i();
      }

      Object var3 = var7;
      if (this.U.onlyWithTarget() && var3 == null) {
         return false;
      }

      double var4 = var2.player.getDeltaMovement().horizontalDistance() * 20.0;
      if (var3 == null) {
         double var10;
         var7 = (var10 = var4 - 22.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
         if (!var1) {
            var9 = var9 <= 0 ? 1 : 0;
         }

         return (var9 != 0);
      } else {
         float var11;
         int var8 = (var11 = var2.player.distanceTo((Entity)var3) - 5.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
         if (!var1) {
            if (var8 < 0) {
               double var12;
               int var13 = (var12 = var4 - var3.getDeltaMovement().horizontalDistance() * 20.0 * 0.9) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
               if (var1) {
                  return (var13 != 0);
               }

               if (var13 > 0) {
                  return false;
               }
            }

            var8 = 1;
         }

         return (var8 != 0);
      }
   }

   public String status() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      l var10000 = this;
      if (!var1) {
         if (this.S != 0) {
            return "Takeoff";
         }

         var10000 = this;
      }

      if (var10000.V) {
         return "Relaunch";
      }

      LocalPlayer var2 = Minecraft.getInstance().player;
      LocalPlayer var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      if (var3 == this.j) {
         boolean var4 = this.U.autoFirework();
         if (!var1) {
            if (!var4) {
               return "";
            }

            var4 = var2.isFallFlying();
         }

         if (!var1) {
            if (!var4) {
               return "";
            }

            var4 = this.Z.U();
         }

         if (!var4) {
            return "No rockets";
         }
      }

      return "";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
