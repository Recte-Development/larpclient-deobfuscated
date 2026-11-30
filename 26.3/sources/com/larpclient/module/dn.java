package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.qe;
import com.larpclient.loader.fp;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.gui.screens.Screen;

public final class dn extends Module {
   private final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q("Sneak", "Allow sneaking in inventories", true));
   private final com.larpclient.module.q d = this.addSetting(new com.larpclient.module.q("Sprint", "Allow sprinting in inventories", true));
   private String E = "";
   private static  boolean P;
   private static Supplier<fp> q;
   private static Supplier<fp> B;
   private final fp D;
   private fp V;
   private final fp.x X;
   private static  String[] a;
   private static  String[] b;

   public dn() {
      super("InventoryMove", "Keep walking and jumping while an inventory is open", Category.MOVEMENT, -1);
      this.D = P ? null : new com.larpclient.loader.features.q5.o();
      this.V = this.D;
      this.X = new fp.x() {
         private static  String[] a;
         private static  String[] b;

         @Override
         public boolean sneak() {
            return dn.this.g.getValue();
         }

         @Override
         public boolean sprint() {
            return dn.this.d.getValue();
         }

         @Override
         public String blocked() {
            boolean var1 = d0.Q;
            boolean var10000 = dn.this.isInGame();
            if (!var1) {
               if (var10000) {
                  var10000 = pk.G();
                  if (var1) {
                     return var10000 ? "Paused while Freecam is on" : "Waiting";
                  }

                  if (var10000) {
                     return null;
                  }
               }

               var10000 = qe.q();
            }

            return var10000 ? "Paused while Freecam is on" : "Waiting";
         }

         @Override
         public void report(String var1) {
            dn.this.B(var1);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String a(int var0, int var1) { return ""; }
      };
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M);
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.Q;
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      dn var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "";
         }

         var10000 = this;
      }

      return var10000.E;
   }

   private fp I() {
      boolean var1 = d0.Q;
      if (!P) {
         return this.D;
      }

      fp var3;
      label31: {
         var3 = q;
         if (!var1) {
            if (q == null) {
               var3 = null;
               break label31;
            }

            var3 = q.get();
         }

         var3 = var3;
      }

      fp var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.V) {
            this.V = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               gw.a("InventoryMove", "Inventory movement attached");
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private fp f() {
      boolean var1 = d0.Q;
      if (!P) {
         return this.D;
      }

      fp var3;
      label36: {
         var3 = B;
         if (!var1) {
            if (B == null) {
               var3 = null;
               break label36;
            }

            var3 = B.get();
         }

         var3 = var3;
      }

      fp var2 = var3;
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
         return var3 == this.V ? var2 : null;
      }
   }

   public static void W(Supplier<fp> var0, Supplier<fp> var1) {
      if (!P) {
         throw new IllegalStateException("The streamed InventoryMove host requires its bootstrap marker");
      }

      q = Objects.requireNonNull(var0);
      B = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      this.E = "";
      gw.a("InventoryMove", "Enabled; sneak={} sprint={}", this.g.getValue(), this.d.getValue());
   }

   @Override
   public void onDisable() {
      boolean var1 = d0.Q;
      fp var2 = this.f();
      if (!var1) {
         if (var2 != null) {
            var2.release(Q());
         }

         this.E = "";
         gw.a("InventoryMove", "Disabled; movement keys returned to the game");
      }
   }

   @Override
   public void onTick() {
      boolean var1 = d0.Q;
      fp var2 = this.I();
      if (!var1) {
         if (var2 == null) {
            this.B("Waiting for the feature to load");
            return;
         }

         var2.tick(this.X, Q());
      }
   }

   private void B(String var1) {
      boolean var2 = d0.Q;
      String var10000 = var1;
      if (!var2) {
         if (var1.equals(this.E)) {
            return;
         }

         var10000 = "InventoryMove";
      }

      String var3;
      String var10001;
      Object[] var10002;
      label21: {
         var10001 = "{} (was {})";
         var10002 = new Object[]{var1, null};
         dn var10005 = this;
         if (!var2) {
            if (this.E.isEmpty()) {
               var3 = "idle";
               break label21;
            }

            var10005 = this;
         }

         var3 = var10005.E;
      }

      var10002[1] = var3;
      gw.a(var10000, var10001, var10002);
      this.E = var1;
   }

   private static Screen Q() {
      return getMc().gui.screen();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
