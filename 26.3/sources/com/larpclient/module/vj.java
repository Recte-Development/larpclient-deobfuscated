package com.larpclient.module;

import com.larpclient.loader.n4;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;

public final class vj extends Module {
   private static vj m;
   private static  boolean N;
   private static Supplier<n4> W;
   private static Supplier<n4> K;
   private n4 v;
   private final i L = this.addSetting(new i("Mode", "Silent refills with no screen open; Inventory refills only while your inventory is open", "Silent", "Silent", "Inventory"));
   private final i Q = this.addSetting(new i("Target", "Fill empty hotbar slots, or keep one chosen slot stocked", "Empty Slots", "Empty Slots", "Slot"));
   private final z w = this.addSetting(new z("Hotbar Stacks", "Stop filling once this many hotbar slots hold carts", 9.0, 1.0, 9.0, 1.0));
   private final z A = this.addSetting(new z("Slot", "Hotbar slot to keep stocked", 1.0, 1.0, 9.0, 1.0));
   private final com.larpclient.module.q X = this.addSetting(new com.larpclient.module.q("Only If Empty", "Leave the slot alone while it holds another item", true));
   private final com.larpclient.module.q h = this.addSetting(new com.larpclient.module.q("Stand Still", "Hold your movement keys while silent clicks run, as a player with the inventory open would", true));
   private final z d = this.addSetting(new z("Open Delay", "Shortest pause in milliseconds before the first move", 50.0, 0.0, 500.0, 10.0));
   private final z g = this.addSetting(new z("Open Delay Max", "Longest pause in milliseconds before the first move", 60.0, 0.0, 500.0, 10.0));
   private final z i = this.addSetting(new z("Move Delay", "Shortest pause in milliseconds between moves", 30.0, 0.0, 500.0, 10.0));
   private final z f = this.addSetting(new z("Move Delay Max", "Longest pause in milliseconds between moves", 60.0, 0.0, 500.0, 10.0));
   private final z z = this.addSetting(new z("Close Delay", "Shortest pause in milliseconds before the silent inventory closes", 0.0, 0.0, 500.0, 10.0));
   private final z q = this.addSetting(new z("Close Delay Max", "Longest pause in milliseconds before the silent inventory closes", 0.0, 0.0, 500.0, 10.0));
   private final vj.y Y = new vj.y();
   private static  String[] a;
   private static  String[] b;

   public vj() {
      super("Cart Refill", "Moves TNT minecarts from your inventory into your hotbar", Category.COMBAT, -1);
      m = this;
      this.w.N(() -> this.Q.b("Empty Slots"));
      this.A.N(() -> this.Q.b("Slot"));
      this.X.N(() -> this.Q.b("Slot"));
      this.h.N(() -> this.L.b("Silent"));
      this.d.P(this.g).R("Open Delay");
      this.i.P(this.f).R("Move Delay");
      this.z.P(this.q).R("Close Delay");
      this.z.N(() -> this.L.b("Silent"));
      this.q.N(() -> this.L.b("Silent"));
   }

   public static vj X() {
      return m;
   }

   @Override
   public Set<com.larpclient.module.y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.U);
   }

   public static boolean Z(LocalPlayer var0) {
      boolean var1;
      vj var4;
      label61: {
         vj var2 = m;
         var1 = v4.d;
         if (var2 != null && var0 != null) {
            boolean var10000 = var2.L.b("Silent");
            if (var1) {
               return var10000;
            }

            if (var10000) {
               boolean var7 = var2.h.getValue();
               if (var1) {
                  return var7;
               }

               if (var7) {
                  var4 = var2;
                  if (var1) {
                     break label61;
                  }

                  if (var2.isRuntimeActive()) {
                     var4 = var2;
                     break label61;
                  }
               }
            }
         }

         return false;
      }

      n4 var3 = var4.I();
      n4 var5 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var5 = var3;
      }

      boolean var6 = var5.visiting(var0);
      return var1 ? var6 : var6;
   }

   @Override
   public void onEnable() {
      boolean var10000 = v4.d;
      n4 var2 = this.I();
      boolean var1 = var10000;
      n4 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   @Override
   public void onDisable() {
      boolean var10000 = v4.d;
      n4 var2 = this.I();
      boolean var1 = var10000;
      n4 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.finish(this.Y, "module disabled");
   }

   @Override
   public String getStatus() {
      boolean var10000 = v4.d;
      n4 var2 = this.I();
      boolean var1 = var10000;
      n4 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      return var3.refilling() ? "Refilling carts" : "";
   }

   @Override
   public void onTick() {
      boolean var1 = v4.d;
      vj var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            n4 var3 = this.I();
            n4 var5 = var3;
            if (!var1) {
               if (var3 == null) {
                  return;
               }

               var5 = var3;
            }

            var5.reset();
            return;
         }

         var10000 = this;
      }

      n4 var2 = var10000.S();
      n4 var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var4 = var2;
      }

      var4.tick(this.Y);
   }

   private n4 S() {
      boolean var1 = v4.d;
      if (!N) {
         vj var3 = this;
         if (!var1) {
            if (this.v == null) {
               this.v = new com.larpclient.loader.features.q2.j();
            }

            var3 = this;
         }

         return var3.v;
      } else {
         Object var10000 = W;
         if (!var1) {
            if (W == null) {
               return null;
            }

            var10000 = W.get();
         }

         return (n4)var10000;
      }
   }

   private n4 I() {
      boolean var1 = v4.d;
      n4 var2;
      if (N) {
         var2 = K;
         if (!var1) {
            if (K == null) {
               return null;
            }

            var2 = K.get();
         }

         var2 = var2;
      } else {
         var2 = this.S();
      }

      return var2;
   }

   public static void g(Supplier<n4> var0, Supplier<n4> var1) {
      if (!N) {
         throw new IllegalStateException("The streamed Cart Refill host requires its bootstrap marker");
      }

      W = Objects.requireNonNull(var0);
      K = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class y implements n4.e {
      private static  String[] a;
      private static  String[] b;

      @Override
      public Module module() {
         return vj.this;
      }

      @Override
      public boolean silent() {
         return vj.this.L.b("Silent");
      }

      @Override
      public boolean fixedSlot() {
         return vj.this.Q.b("Slot");
      }

      @Override
      public int slot() {
         return vj.this.A.getValue().intValue();
      }

      @Override
      public boolean onlyIfEmpty() {
         return vj.this.X.getValue();
      }

      @Override
      public int stacks() {
         return vj.this.w.getValue().intValue();
      }

      @Override
      public boolean standStill() {
         return vj.this.h.getValue();
      }

      @Override
      public double openDelay() {
         return vj.this.d.getValue();
      }

      @Override
      public double openDelayMax() {
         return vj.this.g.getValue();
      }

      @Override
      public double moveDelay() {
         return vj.this.i.getValue();
      }

      @Override
      public double moveDelayMax() {
         return vj.this.f.getValue();
      }

      @Override
      public double closeDelay() {
         return vj.this.z.getValue();
      }

      @Override
      public double closeDelayMax() {
         return vj.this.q.getValue();
      }

      @Override
      public String mode() {
         return vj.this.L.getValue();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
