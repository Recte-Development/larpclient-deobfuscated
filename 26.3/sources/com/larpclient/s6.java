package com.larpclient;

import java.util.Objects;
import java.util.function.Supplier;

public final class s6 extends sy {
   private final com.larpclient.module.q L = this.K("Legit", "Repeat normal crosshair placement at normal use speed", false);
   private final com.larpclient.module.z N = this.L("Range", "Distance along your view to search for a supported position", 4.5, 1.0, 6.0, 0.5);
   private final com.larpclient.module.z f = this.L("Delay", "Ticks between placement attempts", 4.0, 0.0, 20.0, 1.0);
   private static  boolean M;
   private static Supplier<com.larpclient.loader.m3> i;
   private static Supplier<com.larpclient.loader.m3> r;
   private com.larpclient.loader.m3 d;
   private final s6.y g = new s6.y();
   private static  String[] a;
   private static  String[] b;

   public s6() {
      super("Air Place", "Places your held block where you aim, using nearby block faces to place against");
   }

   @Override
   public void onTick() {
      boolean var1 = sy.p;
      s6 var10000 = this;
      if (!var1) {
         if (this.h() && mc.options.keyUse.isDown()) {
            com.larpclient.loader.m3 var2 = this.O();
            if (!var1) {
               if (var2 == null) {
                  this.o("Waiting for the feature to load");
                  return;
               }

               var2.tick(this.g);
            }

            return;
         }

         var10000 = this;
      }

      rj.A(var10000);
   }

   private com.larpclient.loader.m3 O() {
      boolean var1 = sy.p;
      if (!M) {
         s6 var3 = this;
         if (!var1) {
            if (this.d == null) {
               this.d = new com.larpclient.loader.features.q0.i();
            }

            var3 = this;
         }

         return var3.d;
      } else {
         Object var10000 = i;
         if (!var1) {
            if (i == null) {
               return null;
            }

            var10000 = i.get();
         }

         return (com.larpclient.loader.m3)var10000;
      }
   }

   private com.larpclient.loader.m3 D() {
      boolean var1 = sy.p;
      com.larpclient.loader.m3 var2;
      if (M) {
         var2 = r;
         if (!var1) {
            if (r == null) {
               return null;
            }

            var2 = r.get();
         }

         var2 = var2;
      } else {
         var2 = this.d;
      }

      return var2;
   }

   public static void L(Supplier<com.larpclient.loader.m3> var0, Supplier<com.larpclient.loader.m3> var1) {
      if (!M) {
         throw new IllegalStateException("The streamed Air Place host requires its bootstrap marker");
      }

      i = Objects.requireNonNull(var0);
      r = Objects.requireNonNull(var1);
      gw.C(c(27760, -11925), "Streamed placement bound");
   }

   @Override
   public void onEnable() {
      boolean var10000 = sy.p;
      super.onEnable();
      boolean var1 = var10000;
      com.larpclient.loader.m3 var2 = this.D();
      com.larpclient.loader.m3 var3 = var2;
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
      super.onDisable();
      boolean var10000 = sy.p;
      rj.A(this);
      boolean var1 = var10000;
      com.larpclient.loader.m3 var2 = this.D();
      com.larpclient.loader.m3 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }

   private final class y implements com.larpclient.loader.m3.v {
      @Override
      public sy module() {
         return s6.this;
      }

      @Override
      public boolean ready() {
         return s6.this.h();
      }

      @Override
      public boolean legit() {
         return s6.this.L.getValue();
      }

      @Override
      public double range() {
         return s6.this.N.getValue();
      }

      @Override
      public int delay() {
         return s6.this.f.getValue().intValue();
      }

      @Override
      public void status(String var1) {
         s6.this.o(var1);
      }
   }
}
