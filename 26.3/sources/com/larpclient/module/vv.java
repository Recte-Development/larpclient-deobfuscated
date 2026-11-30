package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.m3;
import com.larpclient.m_;
import com.larpclient.q7;
import com.larpclient.loader.features.q2.be;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class vv extends Module {
   private static vv X;
   private static  boolean M;
   private static Supplier<com.larpclient.loader.b> x;
   private static Supplier<com.larpclient.loader.b> O;
   private final com.larpclient.module.q N = this.addSetting(new com.larpclient.module.q("Swap Back", "Return to your previous hotbar slot on the tick after the hit", true));
   private final m3 d = new m3(this);
   private String t = "Ready";
   private com.larpclient.loader.b a;
   private static  String[] b;
   private static  String[] c;

   public vv() {
      super("Shield Breaker", "When you hit a raised shield it swaps to your best axe for the hit, then back to your slot", Category.COMBAT, -1);
      X = this;
   }

   @Override
   public String getDisplayName() {
      return "Axe Shield Breaker";
   }

   public static void e(LocalPlayer var0, Entity var1) {
      net.minecraft.world.entity.Entity var9 = null;
      int var13 = 0;
      vv var3 = X;
      boolean var2 = v4.d;
      vv var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var10000 = var3;
      }

      boolean var8 = var10000.isRuntimeActive();
      if (!var2) {
         if (!var8) {
            return;
         }

         var8 = q7.b();
      }

      label105: {
         if (!var2) {
            if (var8) {
               return;
            }

            var9 = var1;
            if (var2) {
               break label105;
            }

            var8 = var1 instanceof Player;
         }

         if (!var8) {
            return;
         }

         var9 = var1;
      }

      Player var4 = (Player)var9;
      if (!var2) {
         if (var0 == getMc().player) {
            var10000 = var3;
            if (!var2) {
               if (var3.d.k()) {
                  return;
               }

               var10000 = var3;
            }

            com.larpclient.loader.b var5 = var10000.D();
            com.larpclient.loader.b var11 = var5;
            if (!var2) {
               if (var5 == null) {
                  return;
               }

               var11 = var5;
            }

            if (var11.blocks(var0, var4)) {
               label63: {
                  label109: {
                     v4 var6 = v4.N();
                     v4 var12 = var6;
                     if (!var2) {
                        if (var6 == null) {
                           break label109;
                        }

                        var12 = var6;
                     }

                     var13 = (var12.C(var0, var4) ? 1 : 0);
                     if (var2) {
                        break label63;
                     }

                     if (var13 != 0) {
                        var3.t = "Stun Slam by Auto Mace";
                        return;
                     }
                  }

                  var13 = var5.axe(var0);
               }

               int var7;
               label110: {
                  var7 = var13;
                  int var14 = var7;
                  if (!var2) {
                     if (var7 < 0) {
                        var3.t = "No axe in hotbar";
                        return;
                     }

                     var10000 = var3;
                     if (var2) {
                        break label110;
                     }

                     var14 = (var3.d.h(var0, var7) ? 1 : 0);
                  }

                  if (var14 == 0) {
                     var3.t = "Hotbar busy";
                     return;
                  }

                  var5.hit(var4);
                  var10000 = var3;
               }

               var10000.t = "Shield break hit";
               gw.a("ShieldBreaker", "Hit {} through a raised shield with hotbar slot {}, shield used {} ticks, ping {} ticks", var4.getId(), var7 + 1, var4.getTicksUsingItem(), m_.M(var0));
            }
         }
      }
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      vv var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      return var10000.t;
   }

   @Override
   public void onEnable() {
      this.t = "Ready";
      this.z();
      gw.C(b(-19857, -23495), "Enabled; swap back {}", this.N.getValue());
   }

   @Override
   public void onDisable() {
      boolean var1 = v4.d;
      vv var10000 = this;
      if (!var1) {
         if (this.d.k()) {
            this.d.g(getMc(), this.N.getValue());
         }

         var10000 = this;
      }

      var10000.z();
   }

   @Override
   public void onTick() {
      boolean var4 = false;
      vv var6;
      label45: {
         label46: {
            boolean var1;
            label47: {
               label48: {
                  boolean var10000 = v4.d;
                  com.larpclient.loader.b var2 = this.D();
                  var1 = var10000;
                  com.larpclient.loader.b var3 = var2;
                  if (!var1) {
                     if (var2 == null) {
                        break label48;
                     }

                     var3 = var2;
                  }

                  var4 = var3.retry(mc.level);
                  if (var1) {
                     break label47;
                  }

                  if (var4) {
                     this.t = "Retrying";
                  }
               }

               var6 = this;
               if (var1) {
                  break label46;
               }

               var4 = this.d.k();
            }

            if (!var4) {
               return;
            }

            var6 = this;
            if (var1) {
               break label45;
            }

            this.d.S(mc, this.N.getValue());
            var6 = this;
         }

         if (var6.d.k()) {
            return;
         }

         var6 = this;
      }

      var6.t = "Ready";
   }

   private void z() {
      boolean var10000 = v4.d;
      com.larpclient.loader.b var2 = this.X();
      boolean var1 = var10000;
      com.larpclient.loader.b var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private com.larpclient.loader.b D() {
      boolean var1 = v4.d;
      if (!M) {
         vv var3 = this;
         if (!var1) {
            if (this.a == null) {
               this.a = new be();
            }

            var3 = this;
         }

         return var3.a;
      } else {
         Object var10000 = x;
         if (!var1) {
            if (x == null) {
               return null;
            }

            var10000 = x.get();
         }

         return (com.larpclient.loader.b)var10000;
      }
   }

   private com.larpclient.loader.b X() {
      boolean var1 = v4.d;
      com.larpclient.loader.b var2;
      if (M) {
         var2 = O;
         if (!var1) {
            if (O == null) {
               return null;
            }

            var2 = O.get();
         }

         var2 = var2;
      } else {
         var2 = this.a;
      }

      return var2;
   }

   public static void w(Supplier<com.larpclient.loader.b> var0, Supplier<com.larpclient.loader.b> var1) {
      if (!M) {
         throw new IllegalStateException("The streamed Shield Breaker host requires its bootstrap marker");
      }

      x = Objects.requireNonNull(var0);
      O = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
