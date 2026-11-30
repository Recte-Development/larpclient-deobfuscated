package com.larpclient.module;

import com.larpclient.pk;
import com.larpclient.loader.nn;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.world.phys.Vec3;

public final class ds extends Module {
   private static  boolean K;
   private static Supplier<nn> P;
   private static ds h;
   private static  String[] a;
   private static  String[] b;

   public ds() {
      super("AirStuck", "Keeps you frozen in place", Category.MOVEMENT, -1);
      h = this;
   }

   public static ds e() {
      return h;
   }

   public boolean H() {
      boolean var1 = d0.Q;
      boolean var10000 = this.isRuntimeActive();
      if (!var1) {
         if (var10000) {
            var10000 = this.isInGame();
            if (var1) {
               return var10000;
            }

            if (var10000) {
               var10000 = pk.G();
               if (var1) {
                  return var10000;
               }

               if (var10000) {
                  nn var2 = v();
                  nn var3 = var2;
                  if (!var1) {
                     if (var2 == null) {
                        return false;
                     }

                     var3 = var2;
                  }

                  var10000 = var3.holds(mc.player);
                  if (var1) {
                     return var10000;
                  }

                  if (var10000) {
                     return true;
                  }

                  return false;
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.N;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public void onTick() {
      if (this.H()) {
         mc.player.setDeltaMovement(Vec3.ZERO);
      }
   }

   @Override
   public String getStatus() {
      return this.H() ? "Holding" : "";
   }

   private static nn v() {
      boolean var0 = d0.Q;
      nn var1;
      if (K) {
         var1 = P;
         if (!var0) {
            if (P == null) {
               return null;
            }

            var1 = P.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.q5.i.P;
      }

      return var1;
   }

   public static void M(Supplier<nn> var0) {
      if (!K) {
         throw new IllegalStateException("The streamed AirStuck host requires its bootstrap marker");
      }

      P = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
