package com.larpclient;

import java.util.Objects;
import java.util.function.Supplier;

public final class su extends sy {
   private final com.larpclient.module.q g = this.K("Legit", "Look at reachable crops and harvest through the real crosshair", false);
   private final com.larpclient.module.z f = this.L("Range", "Harvest radius measured from your eyes", 4.0, 1.0, 6.0, 1.0);
   private static  boolean B;
   private static Supplier<com.larpclient.loader.u> l;
   private com.larpclient.loader.u e;
   private final su.v J = new su.v();
   private static  String[] a;
   private static  String[] b;

   public su() {
      super("Auto Farm", "Harvests grown crops around you as you walk through a farm");
   }

   @Override
   public void onTick() {
      boolean var1 = sy.p;
      su var10000 = this;
      if (!var1) {
         if (!this.h()) {
            qt.P(this);
            return;
         }

         var10000 = this;
      }

      com.larpclient.loader.u var2 = var10000.L();
      if (!var1) {
         if (var2 == null) {
            qt.P(this);
            this.o("Waiting for the feature to load");
            return;
         }

         var2.tick(this.J);
      }
   }

   private com.larpclient.loader.u L() {
      boolean var1 = sy.p;
      if (!B) {
         su var3 = this;
         if (!var1) {
            if (this.e == null) {
               this.e = new com.larpclient.loader.features.q0.g();
            }

            var3 = this;
         }

         return var3.e;
      } else {
         Object var10000 = l;
         if (!var1) {
            if (l == null) {
               return null;
            }

            var10000 = l.get();
         }

         return (com.larpclient.loader.u)var10000;
      }
   }

   public static void I(Supplier<com.larpclient.loader.u> var0) {
      if (!B) {
         throw new IllegalStateException("The streamed Auto Farm host requires its bootstrap marker");
      }

      l = Objects.requireNonNull(var0);
      gw.C("Auto Farm", "Streamed harvest bound");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }

   private final class v implements com.larpclient.loader.u.d {
      @Override
      public sy module() {
         return su.this;
      }

      @Override
      public boolean legit() {
         return su.this.g.getValue();
      }

      @Override
      public double range() {
         return su.this.f.getValue();
      }

      @Override
      public void status(String var1) {
         su.this.o(var1);
      }
   }
}
