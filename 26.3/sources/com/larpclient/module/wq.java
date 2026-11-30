package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.q7;
import com.larpclient.loader.uf;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;

public final class wq extends Module {
   public static final int u = 4;
   private static  boolean d;
   private static Supplier<uf> C;
   private static wq b;
   private final z L = this.addSetting(new z("Use Interval", "Ticks between uses while Use is held. Vanilla is 4", 1.0, 1.0, 4.0, 1.0));
   private final com.larpclient.module.q s = this.addSetting(new com.larpclient.module.q("Blocks", "Place blocks faster", true));
   private final com.larpclient.module.q k = this.addSetting(new com.larpclient.module.q("Projectiles", "Throw experience bottles, pearls, snowballs, eggs, potions, wind charges and fireworks faster", true));
   private final com.larpclient.module.q v = this.addSetting(new com.larpclient.module.q("Other Items", "Use every other item faster", true));
   private static  String[] a;
   private static  String[] c;

   public wq() {
      super("Fast Use", "Gets rid of the wait between using items", Category.PLAYER, -1);
      b = this;
   }

   public static int y(int var0) {
      wq var2 = b;
      boolean var1 = w8.S;
      wq var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return var0;
         }

         var10000 = var2;
      }

      byte var6 = (byte)(var10000.isRuntimeActive() ? 1 : 0);
      if (var1) {
         return var6;
      }

      if (var6 != 0) {
         byte var10 = (byte)(q7.t() ? 1 : 0);
         if (var1) {
            return var10;
         }

         if (var10 == 0) {
            LocalPlayer var3 = getMc().player;
            if (var3 == null) {
               return var0;
            }

            uf var4 = d();
            uf var7 = var4;
            if (!var1) {
               if (var4 == null) {
                  return var0;
               }

               var7 = var4;
            }

            int var5 = var7.interval(var3.getMainHandItem(), var3.getOffhandItem(), var2.s.getValue(), var2.k.getValue(), var2.v.getValue(), var2.L.getValue());
            int var8 = var5;
            if (!var1) {
               if (var5 < 0) {
                  return var0;
               }

               var8 = var0;
            }

            return Math.min(var8, var5);
         }
      }

      return var0;
   }

   private static uf d() {
      boolean var0 = w8.S;
      uf var1;
      if (d) {
         var1 = C;
         if (!var0) {
            if (C == null) {
               return null;
            }

            var1 = C.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.q5.g.u;
      }

      return var1;
   }

   public static void m(Supplier<uf> var0) {
      if (!d) {
         throw new IllegalStateException("The streamed Fast Use host requires its bootstrap marker");
      }

      C = Objects.requireNonNull(var0);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public void onEnable() {
      gw.a("FastUse", "Enabled; use interval {} ticks (blocks {}, projectiles {}, other items {})", this.L.getValue().intValue(), this.s.getValue(), this.k.getValue(), this.v.getValue());
   }

   @Override
   public String getStatus() {
      int var10000 = (w8.S ? 1 : 0);
      int var2 = this.L.getValue().intValue();
      boolean var1 = (boolean)(var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 == 1) {
            return "Every tick";
         }

         var10000 = var2;
      }

      return var10000 + " ticks";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
