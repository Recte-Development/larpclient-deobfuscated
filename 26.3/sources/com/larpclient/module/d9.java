package com.larpclient.module;

import com.larpclient.gf;
import com.larpclient.gw;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public final class d9 extends Module {
   private static d9 j;
   private final h w = this.addSetting(new h("Catch Bind", "Press for one pearl catch; pressing again while it throws cancels it. Separate from the module toggle", -1));
   private final i V = this.addSetting(new i("Direction", "Up throws straight up for height; Look throws where you aim for distance", "Up", "Up", "Look"));
   private final i d = this.addSetting(new i("Timing", "Instant throws both in one tick for a catch a few blocks out; Solved aims the wind charge a tick or more later for a farther catch; Fixed Delay throws it along the same look after Delay", "Instant", "Instant", "Solved", "Fixed Delay"));
   private final z A = this.addSetting(new z("Delay", "Ticks from the pearl to the wind charge; same-look catches work near straight up", 2.0, 1.0, 10.0, 1.0));
   private final z z = this.addSetting(new z("Turn Speed", "Maximum player turn in degrees per tick; your camera stays on your look. 180 with Humanize off turns at once", 90.0, 10.0, 180.0, 5.0));
   private final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q("Swap Back", "Return to your previous hotbar slot after each throw", true));
   private final z y = this.addSetting(new z("Return Speed", "Most the player turns per tick back to your look after the last throw. 180 returns at once", 40.0, 10.0, 180.0, 5.0));
   private final com.larpclient.module.q x = this.addSetting(new com.larpclient.module.q("Humanize", "Turn like a hand on a mouse: speed up, ease in, drift a little and move in whole sensitivity steps. Off turns in straight lines", true));
   private final gf N = new gf();
   private final com.larpclient.loader.y.q q = new com.larpclient.loader.y.q() {
      @Override
      public Module module() {
         return d9.this;
      }

      @Override
      public h bind() {
         return d9.this.w;
      }

      @Override
      public i direction() {
         return d9.this.V;
      }

      @Override
      public i timing() {
         return d9.this.d;
      }

      @Override
      public z delay() {
         return d9.this.A;
      }

      @Override
      public z turnSpeed() {
         return d9.this.z;
      }

      @Override
      public com.larpclient.module.q swapBack() {
         return d9.this.m;
      }

      @Override
      public z returnSpeed() {
         return d9.this.y;
      }

      @Override
      public com.larpclient.module.q humanize() {
         return d9.this.x;
      }

      @Override
      public gf aim() {
         return d9.this.N;
      }
   };
   private static  boolean t;
   private static Supplier<com.larpclient.loader.y> I;
   private static Supplier<com.larpclient.loader.y> B;
   private com.larpclient.loader.y b;
   private com.larpclient.loader.y G;
   private boolean P;
   private static  String[] a;
   private static  String[] c;

   public d9() {
      super("Auto Pearl Catch", "Throws a pearl and then a wind charge for it to hit, so you teleport in the air", Category.MOVEMENT, -1);
      j = this;
      this.A.N(this::z);
      this.V.h(var1 -> this.f("Direction changed"));
      this.d.h(var1 -> this.f("Timing changed"));
      this.w.h(var1 -> this.f("Bind changed"));
   }

   public static d9 I() {
      return j;
   }

   public List<p<?>> i() {
      return List.of(this.w, this.V, this.d, this.A);
   }

   public List<p<?>> e() {
      return List.of(this.z, this.y, this.x, this.m);
   }

   public gf W() {
      return this.N;
   }

   public double V() {
      return this.y.getValue();
   }

   public boolean M() {
      return this.x.getValue();
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.M, com.larpclient.module.y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      d9 var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      com.larpclient.loader.y var2 = var10000.m();
      com.larpclient.loader.y var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "Waiting for the feature to load";
         }

         var3 = var2;
      }

      return var3.status();
   }

   public boolean D() {
      boolean var1 = d0.Q;
      d9 var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      com.larpclient.loader.y var2 = var10000.m();
      com.larpclient.loader.y var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.wantsView();
      return var1 ? var4 : var4;
   }

   public static void Z(int var0) {
      d9 var2 = j;
      boolean var1 = d0.Q;
      d9 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      int var4 = (var10000.isRuntimeActive() ? 1 : 0);
      if (!var1) {
         if (var4 == 0) {
            return;
         }

         var4 = var0;
      }

      if (!var1) {
         if (var4 <= 0) {
            return;
         }

         var4 = var0;
      }

      if (var4 == var2.w.getValue()) {
         com.larpclient.loader.y var3 = var2.c();
         com.larpclient.loader.y var5 = var3;
         if (!var1) {
            if (var3 == null) {
               return;
            }

            var5 = var3;
         }

         var5.press();
      }
   }

   @Override
   public void onTick() {
      boolean var10000 = d0.Q;
      com.larpclient.loader.y var2 = this.c();
      boolean var1 = var10000;
      com.larpclient.loader.y var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   @Override
   public void onEnable() {
      boolean var10000 = d0.Q;
      this.P = false;
      boolean var1 = var10000;
      com.larpclient.loader.y var2 = this.N(this.f());
      if (!var1) {
         if (var2 == null) {
            return;
         }

         this.P = true;
         var2.enable();
      }
   }

   @Override
   public void onDisable() {
      boolean var1 = d0.Q;
      com.larpclient.loader.y var2 = this.m();
      if (!var1) {
         if (var2 != null) {
            var2.disable();
         }

         this.P = false;
      }
   }

   private boolean z() {
      return this.d.b$Z("Fixed Delay");
   }

   private void f(String var1) {
      boolean var10000 = d0.Q;
      com.larpclient.loader.y var3 = this.m();
      boolean var2 = var10000;
      com.larpclient.loader.y var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.cancel(var1);
   }

   private com.larpclient.loader.y c() {
      boolean var10000 = d0.Q;
      com.larpclient.loader.y var2 = this.N(this.f());
      boolean var1 = var10000;
      com.larpclient.loader.y var3 = var2;
      if (!var1) {
         label24:
         if (var2 != null) {
            d9 var4 = this;
            if (!var1) {
               if (this.P) {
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

            var4.P = true;
            var2.enable();
         }

         var3 = var2;
      }

      return var3;
   }

   private com.larpclient.loader.y m() {
      boolean var1 = d0.Q;
      if (!t) {
         return this.N(this.v());
      }

      com.larpclient.loader.y var3;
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

      com.larpclient.loader.y var2 = var3;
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
         return var3 == this.G ? var2 : null;
      }
   }

   private com.larpclient.loader.y f() {
      boolean var1 = d0.Q;
      com.larpclient.loader.y var2;
      if (t) {
         var2 = I;
         if (!var1) {
            if (I == null) {
               return null;
            }

            var2 = I.get();
         }

         var2 = var2;
      } else {
         var2 = this.v();
      }

      return var2;
   }

   private com.larpclient.loader.y v() {
      boolean var1 = d0.Q;
      d9 var10000 = this;
      if (!var1) {
         if (this.b == null) {
            this.b = new com.larpclient.loader.features.q5.h();
         }

         var10000 = this;
      }

      return var10000.b;
   }

   private com.larpclient.loader.y N(com.larpclient.loader.y var1) {
      boolean var2 = d0.Q;
      com.larpclient.loader.y var10000 = var1;
      if (!var2) {
         if (var1 != this.G) {
            this.G = var1;
            this.P = false;
            if (var2) {
               return var1;
            }

            if (var1 != null) {
               if (var2) {
                  return var1;
               }

               var1.attach(this.q);
               if (t) {
                  gw.C("PearlCatch", "Delivered throws attached");
               }
            }
         }

         var10000 = var1;
      }

      return var10000;
   }

   public static void a(Supplier<com.larpclient.loader.y> var0, Supplier<com.larpclient.loader.y> var1) {
      if (!t) {
         throw new IllegalStateException("The streamed Auto Pearl Catch host requires its bootstrap marker");
      }

      I = Objects.requireNonNull(var0);
      B = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
