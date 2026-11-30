package com.larpclient.module;

import com.larpclient.bc;
import com.larpclient.rp;
import com.larpclient.loader.nq;
import java.util.Objects;
import java.util.function.Supplier;

public class d3 extends Module {
   private final z A = this.addSetting(new z("Health", "Eat below this HP", 14.0, 2.0, 20.0, 1.0));
   private final com.larpclient.module.q W = this.addSetting(new com.larpclient.module.q("Golden Apple", "Use golden apples", true));
   private final com.larpclient.module.q t = this.addSetting(new com.larpclient.module.q("Enchanted", "Use enchanted golden apples", true));
   private static  boolean k;
   private static Supplier<nq> p;
   private static  String[] a;
   private static  String[] b;

   public d3() {
      super("AutoGap", "Eats golden apples for you when your health drops", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      boolean var1 = w8.S;
      d3 var10000 = this;
      if (!var1) {
         if (this.isInGame() && !(mc.player.getHealth() > this.A.getValue())) {
            nq var2 = z();
            if (!var1) {
               if (var2 == null) {
                  this.onDisable();
                  return;
               }

               var2.eat(mc.player, this.W::getValue, this.t::getValue);
            }

            return;
         }

         var10000 = this;
      }

      var10000.onDisable();
   }

   @Override
   public void onDisable() {
      rp.A(bc.q.w);
   }

   private static nq z() {
      boolean var0 = w8.S;
      nq var1;
      if (k) {
         var1 = p;
         if (!var0) {
            if (p == null) {
               return null;
            }

            var1 = p.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.q5.r.g;
      }

      return var1;
   }

   public static void G(Supplier<nq> var0) {
      if (!k) {
         throw new IllegalStateException("The streamed AutoGap host requires its bootstrap marker");
      }

      p = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
