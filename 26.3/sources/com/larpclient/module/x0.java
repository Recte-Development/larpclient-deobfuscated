package com.larpclient.module;

import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.kb;
import java.util.Arrays;
import java.util.Set;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;

public final class x0 extends Module {
   private static x0 W;
   public final i C = this.addSetting(new x1.b("Emote", "Loops after you stand still for the delay and stops when you move", "Sad", g()));
   public final z u = this.addSetting(new z("Delay", "Seconds of standing still before the emote starts", 3.0, 1.0, 30.0, 0.5)).P("s");
   private int I;
   private static  String[] a;
   private static  String[] b;

   public x0() {
      super("Idle Emote", "Plays an emote on loop when you stand still for a few seconds", Category.RENDER, -1);
      W = this;
   }

   public static x0 b() {
      return W;
   }

   private static String[] g() {
      String[] var0 = com.larpclient.p.p();
      return Arrays.copyOfRange(var0, 1, var0.length);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   @Override
   public void onEnable() {
      this.I = 0;
      gw.a("Idle Emote", "Ready; {} after {}s standing still", this.C.getValue(), this.u.getValue());
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      this.I = 0;
      x1 var2 = x1.h();
      boolean var1 = var10000;
      x1 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.f("Idle Emote turned off");
   }

   @Override
   public void onTick() {
      int var5 = 0;
      int var6 = 0;
      boolean var1 = wm.h;
      x1 var2 = x1.h();
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var2.q();
      }

      LocalPlayer var3 = getMc().player;
      com.larpclient.p.a var4 = com.larpclient.p.H(this.C.getValue());
      if (!var1) {
         x0 var10000;
         label89: {
            label81: {
               if (var4 != null && var3 != null) {
                  var10000 = this;
                  if (var1) {
                     break label89;
                  }

                  label77:
                  if (this.isInGame()) {
                     var5 = (var2.k() ? 1 : 0);
                     label75:
                     if (!var1) {
                        if (var5 != 0) {
                           var5 = (var2.V() ? 1 : 0);
                           if (var1) {
                              break label75;
                           }

                           if (var5 == 0) {
                              break label77;
                           }
                        }

                        var5 = (this.K(var3) ? 1 : 0);
                     }

                     if (var1) {
                        break label81;
                     }

                     if (var5 != 0) {
                        var5 = (var2.k() ? 1 : 0);
                        break label81;
                     }
                  }
               }

               var10000 = this;
               break label89;
            }

            label91: {
               if (!var1) {
                  if (var5 != 0) {
                     return;
                  }

                  var6 = ++this.I;
                  if (var1) {
                     break label91;
                  }

                  long var8;
                  var5 = (byte)((var8 = var6 - Math.round(this.u.getValue() * 20.0)) == 0L ? 0 : (var8 < 0L ? -1 : 1));
               }

               if (var5 < 0) {
                  return;
               }

               this.I = 0;
               var6 = (var2.x(var4) ? 1 : 0);
            }

            if (var6 != 0) {
               String var7 = "Idle Emote";
               String var10001 = "Started {} after {}s standing still (wheel module {})";
               Object[] var10002 = new Object[3];
               Object[] var10003 = var10002;
               byte var10004 = 0;
               String var10005 = var4.label();
               if (!var1) {
                  var10002[0] = var10005;
                  var10002[1] = this.u.getValue();
                  var10003 = var10002;
                  var10004 = 2;
                  var10005 = var2.isRuntimeActive() ? "on" : "off";
               }

               var10003[var10004] = var10005;
               gw.C(var7, var10001, var10002);
            }

            return;
         }

         var10000.I = 0;
      }
   }

   private boolean K(LocalPlayer var1) {
      net.minecraft.client.player.LocalPlayer var8 = null;
      Input var3 = var1.input.keyPresses;
      boolean var2 = wm.h;
      boolean var10000 = var3.forward();
      if (!var2) {
         if (!var10000) {
            var10000 = var3.backward();
            if (var2) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var3.left();
               if (var2) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var3.right();
                  if (var2) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var3.jump();
                     if (var2) {
                        return var10000;
                     }

                     label156:
                     if (!var10000) {
                        var10000 = var3.shift();
                        if (!var2) {
                           if (var10000) {
                              break label156;
                           }

                           var10000 = getMc().gui.screen() instanceof kb;
                        }

                        if (!var2) {
                           if (!var10000) {
                              label176: {
                                 label177: {
                                    label178: {
                                       o_ var4 = o_.F();
                                       o_ var6 = var4;
                                       if (!var2) {
                                          if (var4 == null) {
                                             break label178;
                                          }

                                          var6 = var4;
                                       }

                                       var10000 = var6.i();
                                       if (var2) {
                                          break label177;
                                       }

                                       if (var10000) {
                                          return false;
                                       }
                                    }

                                    var8 = var1;
                                    if (var2) {
                                       break label176;
                                    }

                                    var10000 = var1.isAlive();
                                 }

                                 if (!var10000) {
                                    return false;
                                 }

                                 var8 = var1;
                              }

                              if (!var2) {
                                 if (var8.isSpectator()) {
                                    return false;
                                 }

                                 var8 = var1;
                              }

                              if (!var2) {
                                 if (!var8.onGround()) {
                                    return false;
                                 }

                                 var8 = var1;
                              }

                              label179: {
                                 label180: {
                                    if (!var2) {
                                       if (var8.hurtTime != 0) {
                                          return false;
                                       }

                                       var8 = var1;
                                       if (var2) {
                                          break label180;
                                       }
                                    }

                                    if (!(var8.getDeltaMovement().horizontalDistanceSqr() < 1.0E-4)) {
                                       return false;
                                    }

                                    var8 = var1;
                                    if (var2) {
                                       break label179;
                                    }
                                 }

                                 if (ek.K(var8)) {
                                    return false;
                                 }

                                 var8 = var1;
                              }

                              label181: {
                                 if (!var2) {
                                    if (var8.isUsingItem()) {
                                       return false;
                                    }

                                    var8 = var1;
                                    if (var2) {
                                       break label181;
                                    }
                                 }

                                 if (var8.isPassenger()) {
                                    return false;
                                 }

                                 var8 = var1;
                              }

                              if (!var2) {
                                 if (var8.isFallFlying()) {
                                    return false;
                                 }

                                 var8 = var1;
                              }

                              if (!var2) {
                                 if (var8.isSwimming()) {
                                    return false;
                                 }

                                 var8 = var1;
                              }

                              if (!var2) {
                                 if (var8.isSleeping()) {
                                    return false;
                                 }

                                 var8 = var1;
                              }

                              var10000 = var8.getAbilities().flying;
                              if (var2) {
                                 return var10000;
                              }

                              if (!var10000) {
                                 return true;
                              }

                              return false;
                           }

                           var10000 = false;
                        }

                        return var10000;
                     }
                  }
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   @Override
   public String getStatus() {
      boolean var10000 = wm.h;
      x1 var2 = x1.h();
      boolean var1 = var10000;
      Object var3 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return (String)var2;
            }

            if (var2.V()) {
               return "Playing " + this.C.getValue();
            }
         }

         var3 = this.C.getValue();
      }

      return (String)var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
