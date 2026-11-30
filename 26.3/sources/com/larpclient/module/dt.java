package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.loader.p2;
import com.larpclient.loader.features.q5.ns;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;

public final class dt extends Module {
   private static dt Q;
   private final z Y = this.addSetting(new z("Collision Boost", "Horizontal impulse per colliding entity, up to 0.08 total", 0.02, 0.01, 0.06, 0.01) {
      private static  String d;

      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, d, this.getValue());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final z T = this.addSetting(new z("Collision Limit", "Maximum contributing entities", 1.0, 1.0, 3.0, 1.0));
   private final com.larpclient.module.q v = this.addSetting(new com.larpclient.module.q("Sprint Jump", "Sprint and jump normally while moving forward, including in open space", true));
   private String m = "Waiting for collision";
   private static  boolean x;
   private static Supplier<p2> H;
   private static Supplier<p2> W;
   private final p2 b;
   private p2 A;
   private final p2.u w;
   private static  String[] a;
   private static  String[] c;

   public dt() {
      super("Grim Speed", "Sprint jumps normally and adds an experimental speed boost when you bump into entities", Category.MOVEMENT, -1);
      this.b = x ? null : new ns();
      this.A = this.b;
      this.w = new p2.u() {
         @Override
         public double boost() {
            return dt.this.Y.getValue();
         }

         @Override
         public int limit() {
            return dt.this.T.getValue().intValue();
         }

         @Override
         public boolean available() {
            return dt.this.Z();
         }

         @Override
         public void status(String var1) {
            dt.this.m = var1;
         }
      };
      Q = this;
   }

   private p2 g() {
      boolean var1 = d0.Q;
      if (!x) {
         return this.b;
      }

      p2 var3;
      label31: {
         var3 = H;
         if (!var1) {
            if (H == null) {
               var3 = null;
               break label31;
            }

            var3 = H.get();
         }

         var3 = var3;
      }

      p2 var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.A) {
            this.A = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               gw.a("GrimSpeed", "Sprint assistance and collision boost attached");
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private p2 F() {
      boolean var1 = d0.Q;
      if (!x) {
         return this.b;
      }

      p2 var3;
      label36: {
         var3 = W;
         if (!var1) {
            if (W == null) {
               var3 = null;
               break label36;
            }

            var3 = W.get();
         }

         var3 = var3;
      }

      p2 var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.A ? var2 : null;
      }
   }

   public static void J(Supplier<p2> var0, Supplier<p2> var1) {
      if (!x) {
         throw new IllegalStateException("The streamed Grim Speed host requires its bootstrap marker");
      }

      H = Objects.requireNonNull(var0);
      W = Objects.requireNonNull(var1);
   }

   public static void k(LocalPlayer var0) {
      boolean var1 = d0.Q;
      dt var10000 = Q;
      if (!var1) {
         if (Q == null) {
            return;
         }

         var10000 = Q;
      }

      if (var10000.isRuntimeActive() && var0 == getMc().player) {
         p2 var2 = Q.F();
         p2 var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         var3.corrected(Q.w);
      }
   }

   @Override
   public void onEnable() {
      this.onDisable();
      gw.a("GrimSpeed", "Enabled: sprint jump={}, collision boost={}, limit={}, total collision cap=0.08", this.v.getValue(), this.Y.getValue(), this.T.getValue().intValue());
   }

   @Override
   public void onDisable() {
      boolean var1 = d0.Q;
      p2 var2 = this.F();
      if (!var1) {
         if (var2 != null) {
            var2.reset();
         }

         this.m = "Waiting for collision";
      }
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      dt var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Inactive";
         }

         var10000 = this;
      }

      return var10000.m;
   }

   @Override
   public void onTick() {
      boolean var1 = d0.Q;
      p2 var2 = this.g();
      if (!var1) {
         if (var2 == null) {
            this.m = "Waiting for the feature to load";
            return;
         }

         var2.tick(this.w);
      }
   }

   private boolean Z() {
      net.minecraft.client.player.LocalPlayer var14 = null;
      boolean var1 = d0.Q;
      dt var10000 = this;
      if (!var1) {
         label181:
         if (this.isInGame()) {
            boolean var6 = pk.G();
            if (!var1) {
               if (!var6) {
                  break label181;
               }

               var6 = dy.i();
            }

            if (!var1) {
               if (var6) {
                  this.m = "Pause: Target Strafe is orbiting";
                  return false;
               }

               var6 = pk.A("Speed");
            }

            if (!var1) {
               if (!var6) {
                  label189: {
                     dc var2 = dc.j();
                     dc var7 = var2;
                     if (!var1) {
                        if (var2 == null) {
                           break label189;
                        }

                        var7 = var2;
                     }

                     boolean var8 = var7.j$Z();
                     if (var1) {
                        return var8;
                     }

                     if (var8) {
                        this.m = "Pause: Fly is enabled";
                        return false;
                     }
                  }

                  label191: {
                     ds var3 = ds.e();
                     ds var9 = var3;
                     if (!var1) {
                        if (var3 == null) {
                           break label191;
                        }

                        var9 = var3;
                     }

                     boolean var10 = var9.H();
                     if (var1) {
                        return var10;
                     }

                     if (var10) {
                        this.m = "Pause: AirStuck is enabled";
                        return false;
                     }
                  }

                  label193: {
                     d0 var4 = d0.Z();
                     d0 var11 = var4;
                     if (!var1) {
                        if (var4 == null) {
                           break label193;
                        }

                        var11 = var4;
                     }

                     boolean var12 = var11.T();
                     if (var1) {
                        return var12;
                     }

                     if (var12) {
                        this.m = "Pause: ElytraMotion is holding";
                        return false;
                     }
                  }

                  label223: {
                     LocalPlayer var5 = mc.player;
                     if (!var1) {
                        if (mc.gui.screen() == null) {
                           boolean var13 = var5.isInWater();
                           if (var1) {
                              return var13;
                           }

                           if (!var13) {
                              boolean var16 = var5.isInLava();
                              if (var1) {
                                 return var16;
                              }

                              if (!var16) {
                                 boolean var17 = var5.onClimbable();
                                 if (var1) {
                                    return var17;
                                 }

                                 if (!var17) {
                                    boolean var18 = var5.isPassenger();
                                    if (var1) {
                                       return var18;
                                    }

                                    if (!var18) {
                                       boolean var19 = var5.isSpectator();
                                       if (var1) {
                                          return var19;
                                       }

                                       if (!var19) {
                                          boolean var20 = var5.getAbilities().flying;
                                          if (var1) {
                                             return var20;
                                          }

                                          if (!var20) {
                                             boolean var21 = var5.isFallFlying();
                                             if (var1) {
                                                return var21;
                                             }

                                             if (!var21) {
                                                boolean var22 = var5.isCrouching();
                                                if (var1) {
                                                   return var22;
                                                }

                                                if (!var22) {
                                                   boolean var23 = var5.isShiftKeyDown();
                                                   if (var1) {
                                                      return var23;
                                                   }

                                                   if (!var23) {
                                                      boolean var24 = var5.isSleeping();
                                                      if (var1) {
                                                         return var24;
                                                      }

                                                      if (!var24) {
                                                         boolean var25 = var5.isMobilityRestricted();
                                                         if (var1) {
                                                            return var25;
                                                         }

                                                         if (!var25) {
                                                            if (var1) {
                                                               return var5.noPhysics;
                                                            }

                                                            if (!var5.noPhysics) {
                                                               var14 = var5;
                                                               if (var1) {
                                                                  break label223;
                                                               }

                                                               if (var5.hurtTime <= 0) {
                                                                  var14 = var5;
                                                                  break label223;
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

                        this.m = "Waiting for normal movement";
                     }

                     return false;
                  }

                  boolean var15 = var14.isUsingItem();
                  if (!var1) {
                     if (var15) {
                        this.m = "Pause: using item";
                        return false;
                     }

                     var15 = true;
                  }

                  return var15;
               }

               this.m = "Pause: Speed is enabled";
               var6 = false;
            }

            return var6;
         }

         var10000 = this;
      }

      var10000.m = "Movement unavailable";
      return false;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Input L(LocalPlayer var0, Input var1) {
      com.larpclient.module.dt var8 = null;
      dt var3 = Q;
      boolean var2 = d0.Q;
      if (var0 != null) {
         Object var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               return var1;
            }

            var10000 = var3;
         }

         label50: {
            if (!var2) {
               if (!((dt)var10000).isRuntimeActive()) {
                  return var1;
               }

               var8 = var3;
               if (var2) {
                  break label50;
               }

               var10000 = var3.v.getValue();
            }

            if (!(Boolean)var10000) {
               return var1;
            }

            var8 = var3;
         }

         p2 var4 = var8.F();
         p2 var9 = var4;
         if (var2) {
            try {
               return var9.assistInput(var3.w, var0, var1);
            } catch (RuntimeException var6) {
               gw.F("GrimSpeed", "Input assistance failed; disabling and keeping native input", var6);
               var3.disable();
               return var1;
            }
         } else {
            if (var4 == null) {
               return var1;
            }

            label26:
            try {
               var9 = var4;
               break label26;
            } catch (RuntimeException var7) {
               gw.F("GrimSpeed", "Input assistance failed; disabling and keeping native input", var7);
               var3.disable();
               return var1;
            }
         }
      } else {
         return var1;
      }
   }

   public static void q(LocalPlayer var0) {
      dt var2 = Q;
      boolean var1 = d0.Q;
      if (var0 != null) {
         dt var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var10000 = var2;
         }

         if (!var1) {
            if (!var10000.isRuntimeActive()) {
               return;
            }

            var10000 = var2;
         }

         p2 var3 = var10000.F();
         if (!var1) {
            if (var3 == null) {
               return;
            }

            try {
               var3.afterMovement(var2.w, var0);
            } catch (RuntimeException var5) {
               gw.F("GrimSpeed", "Collision phase failed; disabling and clearing pending boost", var5);
               var2.disable();
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
