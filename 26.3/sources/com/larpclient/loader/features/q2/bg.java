package com.larpclient.loader.features.q2;

import com.larpclient.a6;
import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.m3;
import com.larpclient.m_;
import com.larpclient.q7;
import com.larpclient.module.Module;
import com.larpclient.module.d;
import com.larpclient.module.v6;
import com.larpclient.module.vq;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;

public final class bg {
   private final Module R;
   private final m3 G;
   private int g;
   private boolean o;
   private long N;
   private long h;
   private long v;
   private long H;
   private boolean K = true;
   private float n = 1.0F;
   private boolean S;
   private boolean l;
   private long b = Long.MIN_VALUE;
   private boolean E;
   private long s;
   private static  String[] a;
   private static  String[] c;

   public bg(Module var1) {
      this.R = var1;
      this.G = new m3(var1);
   }

   public void M(Minecraft var1) {
      this.G.S(var1, true);
   }

   public void J(Minecraft var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      bg var10000 = this;
      if (var2 == 0) {
         if (!this.G.k()) {
            return;
         }

         var10000 = this;
      }

      var10000.G.g(var1, true);
   }

   public void P(LocalPlayer var1) {
      this.h = 0L;
      v6.f = false;
   }

   public boolean D(LocalPlayer var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      int var10000 = (v6.f ? 1 : 0);
      if (var2 == 0) {
         if (v6.f) {
            label39: {
               LocalPlayer var3 = var1;
               if (var2 == 0) {
                  if (var1 == null) {
                     break label39;
                  }

                  var3 = var1;
               }

               var10000 = (var3.onGround() ? 1 : 0);
               if (var2 == 0) {
                  if (var10000 != 0) {
                     break label39;
                  }

                  long var5;
                  var10000 = (var5 = System.currentTimeMillis() - this.h) == 0L ? 0 : (var5 < 0L ? -1 : 1);
               }

               if (var2 == 0) {
                  if (var10000 <= 0) {
                     return true;
                  }

                  this.P(var1);
                  var10000 = 0;
               }

               return (var10000 != 0);
            }

            this.P(var1);
            return false;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public boolean s() {
      return this.D(Minecraft.getInstance().player);
   }

   public void T() {
      this.s++;
   }

   public bg.j c(LocalPlayer var1, bg.t var2) {
      net.minecraft.world.phys.AABB var15 = null;
      bg.t var14 = null;
      int var17 = 0;
      bg var18 = null;
      boolean var19 = false;
      bg.t var20 = null;
      int var21 = 0;
      byte var23 = 0;
      LocalPlayer var24 = null;
      bg var26 = null;
      bg var30 = null;
      int var3 = com.larpclient.loader.features.q2.f.p;
      LivingEntity var4 = var2.target();
      if (var3 == 0) {
         label285:
         if (var1 != null) {
            LivingEntity var10000 = var4;
            if (var3 == 0) {
               if (var4 == null) {
                  break label285;
               }

               var10000 = var4;
            }

            label300: {
               boolean var13 = var10000.isAlive();
               if (var3 == 0) {
                  if (!var13) {
                     break label285;
                  }

                  this.q(var1, var2.crit(), var2.sprint());
                  var14 = var2;
                  if (var3 != 0) {
                     break label300;
                  }

                  var13 = var2.pauseWhileEating();
               }

               if (var13 && d.Z()) {
                  this.P(var1);
                  return bg.j.W;
               }

               var14 = var2;
            }

            label275: {
               if (var3 == 0) {
                  if (var14.box() == null) {
                     var15 = var4.getBoundingBox();
                     break label275;
                  }

                  var14 = var2;
               }

               var15 = var14.box();
            }

            AABB var5 = var15;
            AABB var6 = var5.inflate(var4.getPickRadius());
            double var31;
            int var16 = (var31 = d.J(var1, var5) - var2.range()) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
            if (var3 == 0) {
               if (var16 > 0) {
                  this.P(var1);
                  return bg.j.L;
               }

               var16 = (this.Y(var1, var2.crit(), var2.predictCrits(), var2.blatant()) ? 1 : 0);
            }

            int var7;
            label268: {
               LocalPlayer var10001;
               label267: {
                  var7 = var16;
                  if (var2.sprint() != bg.f.w) {
                     var17 = var7;
                     if (var3 != 0) {
                        break label268;
                     }

                     if (var7 != 0) {
                        var18 = this;
                        var10001 = var1;
                        if (var3 != 0) {
                           break label267;
                        }

                        if (!this.D(var1)) {
                           var19 = var1.isSprinting();
                           label259:
                           if (var3 == 0) {
                              if (!var19) {
                                 var19 = l();
                                 if (var3 != 0) {
                                    break label259;
                                 }

                                 if (!var19) {
                                    var19 = false;
                                    break label259;
                                 }
                              }

                              var19 = true;
                           }

                           boolean var8 = var19;
                           var18 = this;
                           var10001 = var1;
                           if (var3 != 0) {
                              break label267;
                           }

                           this.r(var1);
                           if (var8 && var2.sprint() == bg.f.y) {
                              return bg.j.u;
                           }
                        }
                     }
                  }

                  var18 = this;
                  var10001 = var1;
               }

               var17 = (((var18.O(var10001, var2.legacy(), var2.tpsSync(), var2.randomize(), var2.blatant()) ? 1 : 0) != 0) ? 1 : 0);
            }

            label245: {
               label304: {
                  label305: {
                     if (var3 == 0) {
                        if (var17 == 0) {
                           label307: {
                              int var29 = var7;
                              if (var3 == 0) {
                                 if (var7 != 0) {
                                    return bg.j.P;
                                 }

                                 var30 = this;
                                 if (var3 != 0) {
                                    break label307;
                                 }

                                 var29 = (this.D(var1) ? 1 : 0);
                              }

                              if (var29 != 0) {
                                 return bg.j.P;
                              }

                              var30 = this;
                           }

                           var30.P(var1);
                           return bg.j.P;
                        }

                        var20 = var2;
                        if (var3 != 0) {
                           break label305;
                        }

                        var17 = (((var2.ignoreWalls() ? 1 : 0) != 0) ? 1 : 0);
                     }

                     if (var17 == 0) {
                        break label304;
                     }

                     var20 = var2;
                  }

                  var21 = (((var20.raycastWalls() ? 1 : 0) != 0) ? 1 : 0);
                  if (var3 != 0) {
                     break label245;
                  }

                  if (var21 == 0) {
                     var21 = 1;
                     break label245;
                  }
               }

               var21 = 0;
            }

            label309: {
               byte var11 = var21;
               byte var9 = (byte)((byte)(d.X(var1, var6, var2.yaw(), var2.pitch(), var2.range(), (var11 != 0)) ? 1 : 0) ? 1 : 0);
               int var22 = (var2.entityHit() ? 1 : 0);
               if (var3 == 0) {
                  if (var22 != 0) {
                     var23 = var9;
                     if (var3 != 0) {
                        break label309;
                     }

                     if (var9 != 0) {
                        var23 = (byte)((byte)(var2.autoJump() ? 1 : 0) ? 1 : 0);
                        break label309;
                     }
                  }

                  var22 = var7;
               }

               label219:
               if (var3 == 0) {
                  if (var22 == 0) {
                     var22 = (this.D(var1) ? 1 : 0);
                     if (var3 != 0) {
                        break label219;
                     }

                     if (var22 == 0) {
                        this.P(var1);
                     }
                  }

                  var22 = var9;
               }

               label212: {
                  label310: {
                     if (var3 == 0) {
                        if (var22 != 0) {
                           break label310;
                        }

                        var22 = var11;
                     }

                     if (var3 == 0) {
                        if (var22 != 0) {
                           break label310;
                        }

                        var22 = (d.X(var1, var6, var2.yaw(), var2.pitch(), var2.range(), true) ? 1 : 0);
                     }

                     if (var3 != 0) {
                        break label212;
                     }

                     if (var22 != 0) {
                        var22 = 1;
                        break label212;
                     }
                  }

                  var22 = 0;
               }

               int var10 = var22;
               return var10 != 0 ? bg.j.j : bg.j.A;
            }

            label311: {
               if (var3 == 0) {
                  label193: {
                     if (var23 != 0 && var2.crit() != bg.c.O) {
                        var24 = var1;
                        if (var3 != 0) {
                           break label193;
                        }

                        if (B(var1)) {
                           var1.jumpFromGround();
                           return bg.j.I;
                        }
                     }

                     var24 = var1;
                  }

                  if (var3 != 0) {
                     break label311;
                  }

                  var23 = (byte)((byte)(W(var24, var2.crit()) ? 1 : 0) ? 1 : 0);
               }

               if (var23 == 0) {
                  label313: {
                     int var25 = var7;
                     if (var3 == 0) {
                        if (var7 != 0) {
                           return bg.j.M;
                        }

                        var26 = this;
                        if (var3 != 0) {
                           break label313;
                        }

                        var25 = (this.D(var1) ? 1 : 0);
                     }

                     if (var25 != 0) {
                        return bg.j.M;
                     }

                     var26 = this;
                  }

                  var26.P(var1);
                  return bg.j.M;
               }

               var24 = var1;
            }

            boolean var27 = var24.isSprinting();
            if (var3 == 0) {
               if (!a6.n(var27)) {
                  bg var28 = this;
                  if (var3 == 0) {
                     if (!this.o) {
                        gw.a("Aura", "Attack deferred: waiting for vanilla sprint report; localSprint=" + var1.isSprinting(), new Object[0]);
                     }

                     var28 = this;
                  }

                  var28.o = true;
                  return bg.j.r;
               }

               this.o = false;
               var27 = q7.n(this.R, var4, () -> {
                  label13: {
                     int var4x = com.larpclient.loader.features.q2.f.p;
                     bg.t var10000x = var2;
                     if (var4x == 0) {
                        if (var2.beforeAttack() == null) {
                           break label13;
                        }

                        var10000x = var2;
                     }

                     var10000x.beforeAttack().run();
                  }

                  this.D(var1, var4, var2.shieldBreaker());
               });
            }

            boolean var12 = var27;
            if (var3 == 0) {
               if (!var12) {
                  return bg.j.d;
               }

               vq.q(var4);
               if (var3 != 0) {
                  return bg.j.h;
               }

               this.v = 0L;
               this.S = false;
            }

            if (var2.legacy()) {
               this.s(var2.minCps(), var2.maxCps(), var2.tpsSync(), var2.blatant());
            }

            v6.f = false;
            this.h = 0L;
            return bg.j.h;
         }

         this.P(var1);
      }

      return bg.j.c;
   }

   private void D(LocalPlayer var1, LivingEntity var2, boolean var3) {
      LocalPlayer var10 = null;
      int var4 = com.larpclient.loader.features.q2.f.p;
      Minecraft var5 = Minecraft.getInstance();
      if (var4 == 0) {
         bg var10000;
         label52: {
            label51: {
               if (var3) {
                  var10000 = this;
                  if (var4 != 0) {
                     break label52;
                  }

                  label48:
                  if (!this.G.k()) {
                     LivingEntity var8 = var2;
                     if (var4 == 0) {
                        if (!(var2 instanceof Player)) {
                           break label48;
                        }

                        var8 = var2;
                     }

                     Player var6 = (Player)var8;
                     if (var4 != 0) {
                        return;
                     }

                     label41:
                     if (m_.N(var6, var1)) {
                        int var9 = (m_.i(var6) ? 1 : 0);
                        if (var4 == 0) {
                           if (var9 != 0) {
                              break label41;
                           }

                           var10 = var1;
                           if (var4 != 0) {
                              break label51;
                           }

                           var9 = m_.u(var1);
                        }

                        int var7 = var9;
                        if (var7 >= 0) {
                           var10000 = this;
                           if (var4 != 0) {
                              break label52;
                           }

                           if (this.G.h(var1, var7)) {
                              m_.v(var6);
                              gw.a("Aura", "Shield Breaker: hit " + var6.getId() + " with hotbar slot " + (var7 + 1), new Object[0]);
                           }
                        }
                     }
                  }
               }

               v6.o(var1, "attack-before");
               var5.gameMode.attack(var1, var2);
               v6.o(var1, "attack-after");
               var10 = var1;
            }

            ek.T(var10, InteractionHand.MAIN_HAND);
            this.K = false;
            var10000 = this;
         }

         var10000.g++;
      }
   }

   public void p() {
      this.K = true;
      this.v = 0L;
      this.b = Long.MIN_VALUE;
   }

   public boolean O(LocalPlayer var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return var1 == null ? false : this.z(() -> this.V(var1, var2, var4, var5));
   }

   public boolean z(BooleanSupplier var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      bg var10000 = this;
      if (var2 == 0) {
         if (this.b == this.s) {
            return this.E;
         }

         this.E = var1.getAsBoolean();
         this.b = this.s;
         var10000 = this;
      }

      return var10000.E;
   }

   public static boolean h(boolean var0, boolean var1, boolean var2, boolean var3) {
      int var4 = com.larpclient.loader.features.q2.f.p;
      boolean var10000 = var0;
      if (var4 == 0) {
         if (!var0) {
            return false;
         }

         var10000 = var1;
      }

      if (var4 == 0) {
         if (var10000) {
            return false;
         }

         var10000 = var2;
      }

      if (var4 == 0) {
         if (var10000) {
            return false;
         }

         var10000 = var3;
      }

      return var4 != 0 ? var10000 : !var10000;
   }

   private boolean V(LocalPlayer var1, boolean var2, boolean var3, boolean var4) {
      float var11 = 0;
      boolean var9 = false;
      int var5 = com.larpclient.loader.features.q2.f.p;
      int var10000 = (var2 ? 1 : 0);
      if (var5 == 0) {
         if (var2) {
            long var17;
            var10000 = (var17 = System.nanoTime() - this.N) == 0L ? 0 : (var17 < 0L ? -1 : 1);
            if (var5 == 0) {
               var10000 = var10000 >= 0 ? 1 : 0;
            }

            return (var10000 != 0);
         }

         var10000 = (d.u() ? 1 : 0);
      }

      boolean var6 = (var10000 != 0);
      var9 = d.V(var1);
      label93:
      if (var5 == 0) {
         label84:
         if (!var9) {
            label98: {
               var9 = var6;
               if (var5 == 0) {
                  if (!var6) {
                     break label98;
                  }

                  var9 = var1.onGround();
               }

               if (var5 != 0) {
                  break label93;
               }

               if (!var9) {
                  break label84;
               }
            }

            var9 = false;
            break label93;
         }

         var9 = true;
      }

      boolean var7;
      label77: {
         label76: {
            var7 = var9;
            boolean var10 = var4;
            if (var5 == 0) {
               if (var4) {
                  break label76;
               }

               var10 = var7;
            }

            if (!var10) {
               var11 = this.w(var3, var4);
               break label77;
            }
         }

         var11 = 0.9F;
      }

      float var8 = var11;
      float var18;
      var10000 = (var18 = var1.getAttackStrengthScale(0.5F) - var8) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
      if (var5 == 0) {
         if (var10000 < 0) {
            this.v = 0L;
            return false;
         }

         if (var5 != 0) {
            return var3;
         }

         var10000 = (h(var3, var4, this.K, var7) ? 1 : 0);
      }

      if (var10000 != 0) {
         long var14 = this.v;
         if (var5 == 0) {
            if (this.v == 0L) {
               this.v = System.nanoTime();
               this.H = n(Math.random());
            }

            var14 = System.nanoTime() - this.v;
         }

         long var19;
         var10000 = (var19 = var14 - this.H) == 0L ? 0 : (var19 < 0L ? -1 : 1);
         if (var5 == 0) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         return (var10000 != 0);
      } else {
         this.v = 0L;
         return true;
      }
   }

   public float y(LocalPlayer var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      int var6 = com.larpclient.loader.features.q2.f.p;
      if (var2) {
         return Math.max(0.0F, (float)(this.N - System.nanoTime()) / 5.0E7F);
      }

      LocalPlayer var10000 = var1;
      if (var6 == 0) {
         if (var1 == null) {
            return Float.POSITIVE_INFINITY;
         }

         var10000 = var1;
      }

      double var7 = var10000.getAttributeValue(Attributes.ATTACK_SPEED);
      double var10 = var7;
      if (var6 == 0) {
         if (var7 <= 0.0) {
            return Float.POSITIVE_INFINITY;
         }

         var10 = 20.0 / var7;
      }

      float var9 = (float)var10;
      return Math.max(0.0F, (this.w(var4, var5) - var1.getAttackStrengthScale(0.5F)) * var9);
   }

   public float w(boolean var1, boolean var2) {
      bg var4;
      label33: {
         int var3 = com.larpclient.loader.features.q2.f.p;
         boolean var10000 = var2;
         if (var3 == 0) {
            if (var2) {
               return 1.0F;
            }

            var4 = this;
            if (var3 != 0) {
               break label33;
            }

            var10000 = this.S;
         }

         if (var10000) {
            if (var3 != 0) {
               return this.n;
            }

            if (this.l == var1) {
               return this.n;
            }
         }

         this.n = H(var1, Math.random());
         this.l = var1;
         var4 = this;
      }

      var4.S = true;
      return this.n;
   }

   public float E() {
      return this.n;
   }

   private void r(LocalPlayer var1) {
      this.h = System.currentTimeMillis() + 1200L;
      v6.f = true;
      E(var1);
   }

   private void q(LocalPlayer var1, bg.c var2, bg.f var3) {
      int var4 = com.larpclient.loader.features.q2.f.p;
      label22:
      if (var3 != bg.f.w && var2 != bg.c.O) {
         boolean var10000 = var1.getMainHandItem().is(Items.MACE);
         if (var4 == 0) {
            if (var10000) {
               break label22;
            }

            var10000 = this.D(var1);
         }

         if (var10000) {
            E(var1);
         }

         return;
      }

      this.P(var1);
   }

   private static void E(LocalPlayer var0) {
      int var1 = com.larpclient.loader.features.q2.f.p;
      LocalPlayer var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return;
         }

         var10000 = var0;
      }

      var10000.setSprinting(false);
   }

   private static boolean l() {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      Minecraft var1 = Minecraft.getInstance();
      int var0 = var10000;
      Minecraft var2 = var1;
      if (var0 == 0) {
         if (var1.options == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.options.keySprint.isDown();
      return var0 != 0 ? var3 : var3;
   }

   private static float J() {
      return Mth.clamp(20.0F / com.larpclient.module.o.m(), 1.0F, 3.0F);
   }

   public static float H(boolean var0, double var1) {
      return !var0 ? 1.0F : Math.min(0.97F + (float)(var1 * 0.03F), 1.0F);
   }

   public static long n(double var0) {
      return (long)((5.0 + var0 * 15.0) * 1000000.0);
   }

   private void s(float var1, float var2, boolean var3, boolean var4) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      float var6 = Math.max(1.0F, Math.min(var1, var2));
      float var7 = Math.max(var6, Math.max(var1, var2));
      int var5 = var10000;
      float var8 = var4 ? var7 : var6 + (float)(Math.random() * (var7 - var6));
      long var9 = (long)(1.0E9F / var8);
      if (var5 == 0) {
         if (var3) {
            var9 = Math.max(50000000L, (long)((float)var9 * J()));
         }

         this.N = System.nanoTime() + var9;
      }
   }

   private static boolean W(LocalPlayer var0, bg.c var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      boolean var10000 = var0.getMainHandItem().is(Items.MACE);
      if (var2 == 0) {
         label62:
         if (!var10000 && var1 != bg.c.O) {
            LocalPlayer var5 = var0;
            if (var2 == 0) {
               if (!d.d(var0)) {
                  break label62;
               }

               var5 = var0;
            }

            boolean var3 = d.V(var5);
            if (var1 == bg.c.x) {
               return var3;
            }

            var10000 = var3;
            if (var2 == 0) {
               if (var3) {
                  return true;
               }

               var10000 = var0.onGround();
            }

            if (var2 == 0) {
               if (var10000) {
                  Minecraft var4 = Minecraft.getInstance();
                  Minecraft var7 = var4;
                  if (var2 == 0) {
                     if (var4.options == null) {
                        return true;
                     }

                     var7 = var4;
                  }

                  var10000 = var7.options.keyJump.isDown();
                  if (var2 != 0) {
                     return var10000;
                  }

                  if (var10000) {
                     return false;
                  }

                  return true;
               }

               var10000 = false;
            }

            return var10000;
         }

         var10000 = true;
      }

      return var10000;
   }

   private boolean Y(LocalPlayer var1, bg.c var2, boolean var3, boolean var4) {
      int var5 = com.larpclient.loader.features.q2.f.p;
      if (var2 != bg.c.O) {
         LocalPlayer var10000 = var1;
         if (var5 == 0) {
            if (var1.getMainHandItem().is(Items.MACE)) {
               return false;
            }

            var10000 = var1;
         }

         int var7 = (L(var10000) ? 1 : 0);
         if (var5 == 0) {
            if (var7 != 0) {
               return false;
            }

            var7 = (v6.f ? 1 : 0);
         }

         if (var5 == 0) {
            label93: {
               if (var7 != 0) {
                  var10000 = var1;
                  if (var5 != 0) {
                     break label93;
                  }

                  if (!var1.onGround()) {
                     return true;
                  }
               }

               var10000 = var1;
            }

            var7 = (var10000.onGround() ? 1 : 0);
         }

         label87:
         if (var5 == 0) {
            if (var7 == 0) {
               double var13;
               var7 = (var13 = var1.fallDistance - 0.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
               if (var5 != 0) {
                  break label87;
               }

               if (var7 > 0) {
                  return true;
               }
            }

            var7 = (var3 ? 1 : 0);
         }

         if (var5 == 0) {
            if (var7 == 0) {
               var10000 = var1;
               if (var5 == 0) {
                  if (var1.onGround()) {
                     return false;
                  }

                  var10000 = var1;
               }

               double var14;
               int var12 = (var14 = var10000.getDeltaMovement().y - 0.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
               if (var5 != 0) {
                  return (var12 != 0);
               }

               if (var12 < 0) {
                  return true;
               }

               return false;
            }

            var7 = Q(var1);
         }

         int var6 = var7;
         int var9 = var6;
         if (var5 == 0) {
            if (var6 < 0) {
               return false;
            }

            var9 = var6;
         }

         byte var10001 = (byte)(var4 ? 1 : 0);
         if (var5 == 0) {
            var10001 = (byte)(var4 != false ? 1 : 2);
         }

         return var9 <= var10001;
      } else {
         return false;
      }
   }

   private static int Q(LocalPlayer var0) {
      byte var11 = 0;
      int var1 = com.larpclient.loader.features.q2.f.p;
      LocalPlayer var10000 = var0;
      if (var1 == 0) {
         if (d.V(var0)) {
            return 0;
         }

         var10000 = var0;
      }

      double var2 = var10000.getDeltaMovement().y;
      var10000 = var0;
      if (var1 == 0) {
         if (var0.onGround()) {
            Minecraft var4 = Minecraft.getInstance();
            Minecraft var9 = var4;
            if (var1 == 0) {
               if (var4.options == null) {
                  return -1;
               }

               var9 = var4;
            }

            byte var10 = (byte)(var9.options.keyJump.isDown() ? 1 : 0);
            if (var1 != 0) {
               return var10;
            }

            if (var10 == 0) {
               return -1;
            }

            var2 = 0.42;
         }

         var10000 = var0;
      }

      double var7 = var10000.fallDistance;
      int var6 = 1;

      while (true) {
         if (var6 <= 8) {
            var2 = (var2 - 0.08) * 0.98;
            label44:
            if (var1 == 0) {
               double var12;
               var11 = (byte)((var12 = var2 - 0.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1));
               if (var1 != 0) {
                  break;
               }

               if (var11 < 0) {
                  var7 += -var2;
                  if (var1 != 0) {
                     break label44;
                  }

                  if (var7 > 0.0) {
                     return var6;
                  }
               }

               var6++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var11 = -1;
         break;
      }

      return var11;
   }

   private static boolean L(LocalPlayer var0) {
      int var1 = com.larpclient.loader.features.q2.f.p;
      boolean var10000 = var0.onClimbable();
      if (var1 == 0) {
         if (!var10000) {
            var10000 = var0.isInWater();
            if (var1 != 0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0.isInLava();
               if (var1 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var0.isPassenger();
                  if (var1 != 0) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var0.getAbilities().flying;
                     if (var1 != 0) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = var0.isFallFlying();
                        if (var1 != 0) {
                           return var10000;
                        }

                        if (!var10000) {
                           var10000 = var0.hasEffect(MobEffects.BLINDNESS);
                           if (var1 != 0) {
                              return var10000;
                           }

                           if (!var10000) {
                              var10000 = var0.hasEffect(MobEffects.LEVITATION);
                              if (var1 != 0) {
                                 return var10000;
                              }

                              if (!var10000) {
                                 var10000 = var0.hasEffect(MobEffects.SLOW_FALLING);
                                 if (var1 != 0) {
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

         var10000 = true;
      }

      return var10000;
   }

   private static boolean B(LocalPlayer var0) {
      int var1 = com.larpclient.loader.features.q2.f.p;
      LocalPlayer var10000 = var0;
      if (var1 == 0) {
         if (!var0.onGround()) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.onClimbable()) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isInWater()) {
            return false;
         }

         var10000 = var0;
      }

      label56: {
         if (var1 == 0) {
            if (var10000.isInLava()) {
               return false;
            }

            var10000 = var0;
            if (var1 != 0) {
               break label56;
            }
         }

         if (var10000.isPassenger()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.getAbilities().flying;
      return var1 != 0 ? var2 : !var2;
   }

   public int M() {
      return this.g;
   }

   public void X() {
      this.g = 0;
      this.K = true;
      this.N = 0L;
      this.o = false;
      this.h = 0L;
      this.v = 0L;
      this.S = false;
      this.b = Long.MIN_VALUE;
      v6.f = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum c {
      O(),
      h(),
      x();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum f {
      y(),
      x(),
      w();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum j {
      h,
      c,
      W,
      L,
      u,
      P,
      A,
      j,
      I,
      M,
      r,
      d;

      public final String Z;

      j(String var3) {
         this.Z = var3;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      j() { this(""); }
}

   public record t(
      LivingEntity target,
      AABB box,
      float yaw,
      float pitch,
      double range,
      boolean ignoreWalls,
      bg.c crit,
      bg.f sprint,
      boolean shieldBreaker,
      boolean pauseWhileEating,
      boolean raycastWalls,
      boolean entityHit,
      boolean autoJump,
      boolean predictCrits,
      Runnable beforeAttack,
      boolean legacy,
      boolean tpsSync,
      boolean randomize,
      boolean blatant,
      float minCps,
      float maxCps
   ) {
   }
}
