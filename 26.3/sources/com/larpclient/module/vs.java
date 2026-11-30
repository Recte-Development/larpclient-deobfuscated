package com.larpclient.module;

import com.larpclient.loader.nz;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public class vs extends Module {
   private static  boolean T;
   private static Supplier<nz> h;
   private final z e = this.addSetting(new z("Horizontal", "Horizontal KB multiplier", 0.0, 0.0, 1.0, 0.05));
   private final z M = this.addSetting(new z("Vertical", "Vertical KB multiplier", 0.0, 0.0, 1.0, 0.05));
   private static  String[] a;
   private static  String[] b;

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   public vs() {
      super("AntiKnockback", "Cuts down knockback from hits and explosions", Category.COMBAT, -1);
   }

   public double u() {
      return this.e.getValue();
   }

   public double j() {
      return this.M.getValue();
   }

   public static nz m() {
      boolean var0 = v4.d;
      nz var1;
      if (T) {
         var1 = h;
         if (!var0) {
            if (h == null) {
               return null;
            }

            var1 = h.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.q5.w.L;
      }

      return var1;
   }

   public static void A(Supplier<nz> var0) {
      if (!T) {
         throw new IllegalStateException("The streamed AntiKnockback host requires its bootstrap marker");
      }

      h = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
