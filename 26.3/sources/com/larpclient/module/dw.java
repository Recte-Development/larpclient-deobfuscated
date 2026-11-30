package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.nt;
import com.larpclient.loader.features.q5.n2;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public final class dw extends Module {
   private final z C = this.addSetting(new z("Fall Distance", "Blocks fallen before the water bucket is readied", 8.0, 3.0, 40.0, 1.0));
   private final com.larpclient.module.q l = this.addSetting(new com.larpclient.module.q("Pick Up", "Pick the water back up after landing", true));
   private final nt.w G = new nt.w() {
      @Override
      public Module module() {
         return dw.this;
      }

      @Override
      public z fallDistance() {
         return dw.this.C;
      }

      @Override
      public com.larpclient.module.q pickUp() {
         return dw.this.l;
      }
   };
   private static  boolean o;
   private static Supplier<nt> x;
   private static Supplier<nt> J;
   private nt N;
   private nt F;
   private boolean m;
   private static  String[] a;
   private static  String[] b;

   public dw() {
      super("Auto MLG", "Places water under you right before you land from a big fall", Category.MOVEMENT, -1);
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
      boolean var1 = d0.Q;
      dw var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      nt var2 = var10000.r();
      nt var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "Waiting for the feature to load";
         }

         var3 = var2;
      }

      return var3.status();
   }

   @Override
   public void onEnable() {
      boolean var10000 = d0.Q;
      this.m = false;
      boolean var1 = var10000;
      nt var2 = this.c(this.u());
      if (!var1) {
         if (var2 == null) {
            return;
         }

         this.m = true;
         var2.enable();
      }
   }

   @Override
   public void onDisable() {
      boolean var1 = d0.Q;
      nt var2 = this.r();
      if (!var1) {
         if (var2 != null) {
            var2.disable();
         }

         this.m = false;
      }
   }

   @Override
   public void onTick() {
      boolean var10000 = d0.Q;
      nt var2 = this.z();
      boolean var1 = var10000;
      nt var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   private nt z() {
      boolean var10000 = d0.Q;
      nt var2 = this.c(this.u());
      boolean var1 = var10000;
      nt var3 = var2;
      if (!var1) {
         label24:
         if (var2 != null) {
            dw var4 = this;
            if (!var1) {
               if (this.m) {
                  break label24;
               }

               var4 = this;
            }

            if (!var1) {
               if (!var4.isRuntimeActive()) {
                  break label24;
               }

               var4 = this;
            }

            var4.m = true;
            var2.enable();
         }

         var3 = var2;
      }

      return var3;
   }

   private nt r() {
      boolean var1 = d0.Q;
      if (!o) {
         return this.c(this.l());
      }

      nt var3;
      label36: {
         var3 = J;
         if (!var1) {
            if (J == null) {
               var3 = null;
               break label36;
            }

            var3 = J.get();
         }

         var3 = var3;
      }

      nt var2 = var3;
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
         return var3 == this.F ? var2 : null;
      }
   }

   private nt u() {
      boolean var1 = d0.Q;
      nt var2;
      if (o) {
         var2 = x;
         if (!var1) {
            if (x == null) {
               return null;
            }

            var2 = x.get();
         }

         var2 = var2;
      } else {
         var2 = this.l();
      }

      return var2;
   }

   private nt l() {
      boolean var1 = d0.Q;
      dw var10000 = this;
      if (!var1) {
         if (this.N == null) {
            this.N = new n2();
         }

         var10000 = this;
      }

      return var10000.N;
   }

   private nt c(nt var1) {
      boolean var2 = d0.Q;
      nt var10000 = var1;
      if (!var2) {
         if (var1 != this.F) {
            this.F = var1;
            this.m = false;
            if (var2) {
               return var1;
            }

            if (var1 != null) {
               if (var2) {
                  return var1;
               }

               var1.attach(this.G);
               if (o) {
                  gw.C("AutoMLG", "Delivered landing attached");
               }
            }
         }

         var10000 = var1;
      }

      return var10000;
   }

   public static void e(Supplier<nt> var0, Supplier<nt> var1) {
      if (!o) {
         throw new IllegalStateException("The streamed Auto MLG host requires its bootstrap marker");
      }

      x = Objects.requireNonNull(var0);
      J = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
