package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.pe;
import com.larpclient.loader.features.q2.bq;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public final class vu extends Module {
   private static vu M;
   private static  boolean m;
   private static Supplier<pe> d;
   private static  String[] a;
   private static  String[] b;

   public vu() {
      super(b(-15436, -10602), b(-15434, -20743), Category.COMBAT, -1);
      M = this;
   }

   public static boolean F(Entity var0) {
      boolean var10000 = v4.d;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      vu var4 = M;
      if (!var1) {
         if (M == null) {
            return false;
         }

         var4 = M;
      }

      var10000 = var4.isRuntimeActive();
      if (var1) {
         return var10000;
      }

      if (var10000 && var0 != null) {
         Minecraft var6 = var2;
         if (!var1) {
            if (var2.player == null) {
               return false;
            }

            var6 = var2;
         }

         if (!var1) {
            if (var6.level == null) {
               return false;
            }

            var6 = var2;
         }

         var10000 = var6.options.keyUse.isDown();
         if (var1) {
            return var10000;
         }

         if (var10000) {
            pe var3 = b();
            pe var7 = var3;
            if (!var1) {
               if (var3 == null) {
                  return false;
               }

               var7 = var3;
            }

            var10000 = var7.placing(var2.player);
            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }
      }

      return false;
   }

   private static pe b() {
      boolean var0 = v4.d;
      pe var1;
      if (m) {
         var1 = d;
         if (!var0) {
            if (d == null) {
               return null;
            }

            var1 = d.get();
         }

         var1 = var1;
      } else {
         var1 = bq.e;
      }

      return var1;
   }

   public static void E(Supplier<pe> var0) {
      if (!m) {
         throw new IllegalStateException(b(-15437, 24145));
      }

      d = Objects.requireNonNull(var0);
   }

   @Override
   public void onEnable() {
      gw.a(b(-15436, -10602), b(-15438, 30026));
   }

   @Override
   public void onDisable() {
      gw.a(b(-15440, -5357), b(-15439, 10517));
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
