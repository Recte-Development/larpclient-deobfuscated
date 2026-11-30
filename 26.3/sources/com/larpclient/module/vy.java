package com.larpclient.module;

import com.larpclient.loader.f6;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class vy extends Module {
   private static vy p;
   private final i M = this.addSetting(new i("Mode", "Cast Only returns once the bobber hits or misses; Hook and Reel pulls a hooked player once", "Cast Only", "Cast Only", "Hook and Reel"));
   private final z i = this.addSetting(new z("Range", "Farthest player distance for a throw; Kill Aura tracks players this far while a rod is ready", 6.0, 3.0, 8.0, 0.25));
   private final z X = this.addSetting(new z("Delay", "Milliseconds with your weapon back in hand before the next throw", 1000.0, 250.0, 5000.0, 50.0));
   private final z J = this.addSetting(new z("Timeout", "Longest a throw keeps the rod out before returning to your weapon", 1000.0, 250.0, 2000.0, 50.0));
   private final f6.n B = new f6.n() {
      @Override
      public Module module() {
         return vy.this;
      }

      @Override
      public i mode() {
         return vy.this.M;
      }

      @Override
      public z range() {
         return vy.this.i;
      }

      @Override
      public z delay() {
         return vy.this.X;
      }

      @Override
      public z timeout() {
         return vy.this.J;
      }
   };
   private static  boolean x;
   private static Supplier<f6> K;
   private static Supplier<f6> A;
   private f6 W;
   private f6 q;
   private boolean F;
   private static  String[] a;
   private static  String[] b;

   public vy() {
      super("Rod Swap", "Kill Aura throws a rod from your hotbar at its target after a delay, then switches back to the weapon", Category.COMBAT, -1);
      p = this;
      this.M.h(var1 -> {
         boolean var10000 = v4.d;
         f6 var3 = this.z();
         boolean var2 = var10000;
         f6 var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.modeChanged();
      });
   }

   @Override
   public String getDisplayName() {
      return "Auto Rod";
   }

   public List<p<?>> m() {
      return List.of(this.M);
   }

   public List<p<?>> W() {
      return List.of(this.i, this.X, this.J);
   }

   public static void K() {
      boolean var0 = v4.d;
      vy var10000 = p;
      if (!var0) {
         if (p == null) {
            return;
         }

         var10000 = p;
      }

      if (!var0) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = p;
      }

      f6 var1 = var10000.V();
      f6 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.manualSelection();
   }

   public static boolean a() {
      boolean var0 = v4.d;
      vy var10000 = p;
      if (!var0) {
         if (p == null) {
            return false;
         }

         var10000 = p;
      }

      if (!var0) {
         if (!var10000.isRuntimeActive()) {
            return false;
         }

         var10000 = p;
      }

      f6 var1 = var10000.V();
      f6 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.holdingRod();
      return var0 ? var3 : var3;
   }

   public static void r() {
      if (a()) {
         p.V().yieldForAttack();
      }
   }

   public static double B() {
      vy var1 = p;
      boolean var0 = v4.d;
      vy var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return 0.0;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.isRuntimeActive()) {
            return 0.0;
         }

         var10000 = var1;
      }

      f6 var2 = var10000.V();
      f6 var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return 0.0;
         }

         var3 = var2;
      }

      return var3.trackingRange();
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = v4.d;
      vy var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      f6 var2 = var10000.z();
      f6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return x ? "Waiting for the feature to load" : "Enable Kill Aura";
         }

         var3 = var2;
      }

      return var3.status();
   }

   @Override
   public void onEnable() {
      this.F = false;
      this.V();
   }

   @Override
   public void onDisable() {
      boolean var1 = v4.d;
      f6 var2 = this.z();
      if (!var1) {
         if (var2 != null) {
            var2.disable();
         }

         this.F = false;
      }
   }

   public static Vec3 W(LivingEntity var0) {
      vy var2 = p;
      boolean var1 = v4.d;
      vy var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var10000 = var2;
      }

      f6 var3 = var10000.V();
      f6 var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4.auraAim(var0);
   }

   public void g() {
      boolean var1 = v4.d;
      vy var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      f6 var2 = var10000.V();
      f6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.beforeInput();
   }

   @Override
   public void onTick() {
      boolean var10000 = v4.d;
      f6 var2 = this.V();
      boolean var1 = var10000;
      f6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   private f6 V() {
      boolean var1;
      f6 var2;
      label71: {
         var1 = v4.d;
         if (x) {
            f6 var3;
            label65: {
               var3 = K;
               if (!var1) {
                  if (K == null) {
                     var3 = null;
                     break label65;
                  }

                  var3 = K.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label71;
            }
         }

         vy var4 = this;
         if (!var1) {
            if (this.W == null) {
               this.W = new com.larpclient.loader.features.q2.l();
            }

            var4 = this;
         }

         var2 = var4.W;
      }

      f6 var5;
      var5 = var2;
      label57:
      if (!var1) {
         if (var2 != this.q) {
            this.q = var2;
            this.F = false;
            var5 = var2;
            if (var1) {
               break label57;
            }

            if (var2 != null) {
               var2.attach(this.B);
            }
         }

         var5 = var2;
      }

      if (!var1) {
         label47:
         if (var5 != null) {
            vy var6 = this;
            if (!var1) {
               if (this.F) {
                  break label47;
               }

               var6 = this;
            }

            if (!var1) {
               if (!var6.isRuntimeActive()) {
                  break label47;
               }

               var6 = this;
            }

            var6.F = true;
            var2.enable();
         }

         var5 = var2;
      }

      return var5;
   }

   private f6 z() {
      boolean var1;
      f6 var3;
      var1 = v4.d;
      label36:
      if (x) {
         var3 = A;
         if (!var1) {
            if (A == null) {
               var3 = null;
               break label36;
            }

            var3 = A.get();
         }

         var3 = var3;
      } else {
         var3 = this.W;
      }

      f6 var2 = var3;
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
         return var3 == this.q ? var2 : null;
      }
   }

   public static void r(Supplier<f6> var0, Supplier<f6> var1) {
      if (!x) {
         throw new IllegalStateException("The streamed Rod Swap host requires its bootstrap marker");
      }

      K = Objects.requireNonNull(var0);
      A = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
