package com.larpclient.module;

import com.larpclient.loader.m9;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;

public class d4 extends Module {
   private final com.larpclient.module.q k = this.addSetting(new com.larpclient.module.q("Items", "No item use slowdown", true));
   private final com.larpclient.module.q y = this.addSetting(new com.larpclient.module.q("Webs", "No cobweb slowdown", true));
   private final com.larpclient.module.q O = this.addSetting(new com.larpclient.module.q("Soul Sand", "No soul sand slowdown", true));
   private static  boolean W;
   private static Supplier<m9> l;
   private static d4 e;
   private static  String[] a;
   private static  String[] b;

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.U);
   }

   public d4() {
      super("NoSlowdown", "Stops items and blocks from slowing you down as much", Category.MOVEMENT, -1);
      e = this;
   }

   public static d4 P() {
      return e;
   }

   public boolean C() {
      boolean var1 = d0.Q;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.k.getValue();
      }

      return (Boolean)var10000 && H() != null;
   }

   public boolean K() {
      boolean var1 = d0.Q;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.y.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public boolean R() {
      boolean var1 = d0.Q;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.O.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public static boolean U(BlockState var0) {
      d4 var2 = e;
      boolean var1 = d0.Q;
      d4 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var4 = var10000.K();
      if (var1) {
         return var4;
      }

      if (var4) {
         m9 var3 = H();
         m9 var5 = var3;
         if (!var1) {
            if (var3 == null) {
               return false;
            }

            var5 = var3;
         }

         boolean var6 = var5.skipsStuck(var0);
         return var1 ? var6 : var6;
      } else {
         return false;
      }
   }

   public static boolean U(Entity var0) {
      d4 var2 = e;
      boolean var1 = d0.Q;
      d4 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var4 = var10000.R();
      if (var1) {
         return var4;
      }

      if (var4) {
         m9 var3 = H();
         m9 var5 = var3;
         if (!var1) {
            if (var3 == null) {
               return false;
            }

            var5 = var3;
         }

         boolean var6 = var5.skipsBlockSpeed(
            var0.level().getBlockState(var0.blockPosition()), var0.level().getBlockState(var0.getBlockPosBelowThatAffectsMyMovement())
         );
         return var1 ? var6 : var6;
      } else {
         return false;
      }
   }

   public static m9 H() {
      boolean var0 = d0.Q;
      m9 var1;
      if (W) {
         var1 = l;
         if (!var0) {
            if (l == null) {
               return null;
            }

            var1 = l.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.q5.j.u;
      }

      return var1;
   }

   public static void v(Supplier<m9> var0) {
      if (!W) {
         throw new IllegalStateException("The streamed No Slowdown host requires its bootstrap marker");
      }

      l = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
