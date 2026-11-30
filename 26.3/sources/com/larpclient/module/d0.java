package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.r7;
import com.larpclient.loader.nd;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.ContainerInput;

public final class d0 extends Module {
   private static d0 A;
   private final z t;
   private final com.larpclient.module.q B;
   private final com.larpclient.module.q e;
   private final com.larpclient.module.q y;
   private static  boolean Y;
   private static Supplier<nd> K;
   private static Supplier<nd> n;
   private final nd.c E;
   private final nd U;
   private nd T;
   public static boolean Q;
   private static  String[] a;
   private static  String[] b;

   public d0() {
      boolean var10000 = Q;
      super("ElytraMotion", "Keeps you close to your Kill Aura target while flying with elytra", Category.MOVEMENT, -1);
      boolean var1 = var10000;
      this.t = this.addSetting(new z("Distance", "Distance from your eyes to the Kill Aura target", 3.0, 0.1, 6.0, 0.1));
      this.B = this.addSetting(new com.larpclient.module.q("Swap Chestplate", "Equip a chestplate while holding near the target", true));
      this.e = this.addSetting(new com.larpclient.module.q("Use Firework", "Use a hotbar firework when returning to flight", true));
      this.y = this.addSetting(new com.larpclient.module.q("Legit", "Retained reference preference; takeoff uses normal client actions", false));
      this.E = new nd.c() {
         @Override
         public Module module() {
            return d0.this;
         }

         @Override
         public double distance() {
            return d0.this.t.getValue();
         }

         @Override
         public boolean swapChestplate() {
            return d0.this.B.getValue();
         }

         @Override
         public boolean useFirework() {
            return d0.this.e.getValue();
         }

         @Override
         public boolean shouldFreeze() {
            return d0.this.T();
         }
      };
      this.U = Y ? null : new com.larpclient.loader.features.q5.m();
      d0 var2 = this;
      if (!var1) {
         this.T = this.U;
         A = this;
         this.e.N(this.B::getValue);
         this.y.N(() -> false);
         if (this.U == null) {
            return;
         }

         var2 = this;
      }

      var2.U.attach(this.E);
   }

   public static d0 Z() {
      return A;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.N;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.U);
   }

   private nd B() {
      boolean var1 = Q;
      if (!Y) {
         return this.U;
      }

      nd var3;
      label31: {
         var3 = K;
         if (!var1) {
            if (K == null) {
               var3 = null;
               break label31;
            }

            var3 = K.get();
         }

         var3 = var3;
      }

      nd var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.T) {
            this.T = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               var2.attach(this.E);
               var2.enable();
               gw.a(b(-15488, 14941), "Target hold attached");
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private nd X() {
      boolean var1 = Q;
      if (!Y) {
         return this.U;
      }

      nd var3;
      label36: {
         var3 = n;
         if (!var1) {
            if (n == null) {
               var3 = null;
               break label36;
            }

            var3 = n.get();
         }

         var3 = var3;
      }

      nd var2 = var3;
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
         return var3 == this.T ? var2 : null;
      }
   }

   public static void n(Supplier<nd> var0, Supplier<nd> var1) {
      if (!Y) {
         throw new IllegalStateException("The streamed Elytra Motion host requires its bootstrap marker");
      }

      K = Objects.requireNonNull(var0);
      n = Objects.requireNonNull(var1);
   }

   public boolean T() {
      boolean var1 = Q;
      boolean var10000 = this.isRuntimeActive();
      if (!var1) {
         label39:
         if (var10000) {
            d0 var3 = this;
            if (!var1) {
               if (r7.z(this)) {
                  break label39;
               }

               var3 = this;
            }

            nd var2 = var3.X();
            nd var4 = var2;
            if (!var1) {
               if (var2 == null) {
                  return false;
               }

               var4 = var2;
            }

            var10000 = var4.holds();
            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   @Override
   public void onEnable() {
      boolean var10000 = Q;
      nd var2 = this.X();
      boolean var1 = var10000;
      nd var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.enable();
   }

   @Override
   public void onDisable() {
      boolean var10000 = Q;
      nd var2 = this.X();
      boolean var1 = var10000;
      nd var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.disable();
   }

   @Override
   public void onTick() {
      boolean var10000 = Q;
      nd var2 = this.B();
      boolean var1 = var10000;
      nd var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   public static void s(int var0) {
      Minecraft var1 = getMc();
      int var2 = var1.player.inventoryMenu.containerId;
      var1.gameMode.handleContainerInput(var2, var0, 0, ContainerInput.PICKUP, var1.player);
      var1.gameMode.handleContainerInput(var2, 6, 0, ContainerInput.PICKUP, var1.player);
      var1.gameMode.handleContainerInput(var2, var0, 0, ContainerInput.PICKUP, var1.player);
   }

   @Override
   public String getStatus() {
      boolean var10000 = Q;
      nd var2 = this.X();
      boolean var1 = var10000;
      nd var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      return var3.status();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
