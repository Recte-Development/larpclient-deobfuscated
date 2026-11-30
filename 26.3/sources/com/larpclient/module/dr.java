package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.rm;
import com.larpclient.loader.u3;
import com.larpclient.loader.features.q5.nf;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;

public final class dr extends Module {
   private static  boolean l;
   private static Supplier<u3> a;
   private static dr G;
   private final z F = this.addSetting(new z("Jump Cooldown", "Ticks before a held jump can rearm after a grounded jump", 0.0, 0.0, 10.0, 1.0));
   private static  String[] b;
   private static  String[] c;

   public dr() {
      super("No Jump Delay", "Gets rid of the wait between jumps on the ground", Category.MOVEMENT, -1);
      G = this;
   }

   public static int H(LivingEntity var0, int var1) {
      dr var3 = G;
      boolean var2 = d0.Q;
      dr var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1;
         }

         var10000 = var3;
      }

      byte var8 = (byte)(var10000.isRuntimeActive() ? 1 : 0);
      if (var2) {
         return var8;
      }

      if (var8 != 0) {
         Minecraft var4 = getMc();
         if (var0 == var4.player && var4.player != null) {
            byte var9 = (byte)(pk.G() ? 1 : 0);
            if (var2) {
               return var9;
            }

            if (var9 != 0) {
               byte var16 = (byte)(rm.F() ? 1 : 0);
               if (var2) {
                  return var16;
               }

               if (var16 == 0) {
                  Minecraft var10 = var4;
                  if (!var2) {
                     if (var4.gui.screen() != null) {
                        return var1;
                     }

                     var10 = var4;
                  }

                  byte var17 = (byte)(var10.isWindowActive() ? 1 : 0);
                  if (var2) {
                     return var17;
                  }

                  if (var17 != 0) {
                     byte var18 = (byte)(var0.isPassenger() ? 1 : 0);
                     if (var2) {
                        return var18;
                     }

                     if (var18 == 0) {
                        byte var19 = (byte)(var0.isInWater() ? 1 : 0);
                        if (var2) {
                           return var19;
                        }

                        if (var19 == 0) {
                           byte var20 = (byte)(var0.isInLava() ? 1 : 0);
                           if (var2) {
                              return var20;
                           }

                           if (var20 == 0) {
                              byte var21 = (byte)(var4.player.getAbilities().flying ? 1 : 0);
                              if (var2) {
                                 return var21;
                              }

                              if (var21 == 0) {
                                 byte var22 = (byte)(var4.player.isFallFlying() ? 1 : 0);
                                 if (var2) {
                                    return var22;
                                 }

                                 if (var22 == 0) {
                                    label161: {
                                       dc var6;
                                       label135: {
                                          ds var5 = ds.e();
                                          var6 = dc.j();
                                          ds var11 = var5;
                                          if (!var2) {
                                             if (var5 == null) {
                                                break label135;
                                             }

                                             var11 = var5;
                                          }

                                          byte var12 = (byte)(var11.H() ? 1 : 0);
                                          if (var2) {
                                             return var12;
                                          }

                                          if (var12 != 0) {
                                             return var1;
                                          }
                                       }

                                       byte var23 = (byte)(rm.T() ? 1 : 0);
                                       if (var2) {
                                          return var23;
                                       }

                                       if (var23 == 0) {
                                          dc var13 = var6;
                                          if (!var2) {
                                             if (var6 == null) {
                                                break label161;
                                             }

                                             var13 = var6;
                                          }

                                          byte var24 = var13.j();
                                          if (var2) {
                                             return var24;
                                          }

                                          if (var24 == 0) {
                                             break label161;
                                          }
                                       }

                                       return var1;
                                    }

                                    u3 var7 = s();
                                    u3 var14 = var7;
                                    if (!var2) {
                                       if (var7 == null) {
                                          return var1;
                                       }

                                       var14 = var7;
                                    }

                                    return var14.delay(var3.F.getValue());
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   private static u3 s() {
      boolean var0 = d0.Q;
      u3 var1;
      if (l) {
         var1 = a;
         if (!var0) {
            if (a == null) {
               return null;
            }

            var1 = a.get();
         }

         var1 = var1;
      } else {
         var1 = nf.m;
      }

      return var1;
   }

   public static void B(Supplier<u3> var0) {
      if (!l) {
         throw new IllegalStateException("The streamed No Jump Delay host requires its bootstrap marker");
      }

      a = Objects.requireNonNull(var0);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public void onEnable() {
      gw.a("NoJumpDelay", "Native grounded jump cooldown: {} ticks", this.F.getValue().intValue());
   }

   @Override
   public String getStatus() {
      int var10000 = (d0.Q ? 1 : 0);
      int var2 = this.F.getValue().intValue();
      boolean var1 = (boolean)(var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 == 0) {
            return "Ready immediately";
         }

         var10000 = var2;
      }

      return var10000 + (var2 == 1 ? " tick cooldown" : " ticks cooldown");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
