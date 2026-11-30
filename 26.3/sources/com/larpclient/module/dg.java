package com.larpclient.module;

import com.larpclient.bc;
import com.larpclient.rp;
import com.larpclient.loader.fr;
import com.larpclient.loader.features.q5.nn;
import java.util.Objects;
import java.util.function.Supplier;

public class dg extends Module {
   private final z j = this.addSetting(new z("Hunger", "Eat below this hunger", 14.0, 1.0, 20.0, 1.0));
   private static  boolean D;
   private static Supplier<fr> C;
   private static  String[] a;
   private static  String[] b;

   public dg() {
      super("AutoEat", "Eats food for you when you get hungry", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      boolean var1 = w8.S;
      dg var10000 = this;
      if (!var1) {
         if (this.isInGame() && !(mc.player.getFoodData().getFoodLevel() >= this.j.getValue())) {
            fr var2 = c();
            if (!var1) {
               if (var2 == null) {
                  this.onDisable();
                  return;
               }

               var2.eat(mc.player);
            }

            return;
         }

         var10000 = this;
      }

      var10000.onDisable();
   }

   @Override
   public void onDisable() {
      rp.A(bc.q.A);
   }

   private static fr c() {
      boolean var0 = w8.S;
      fr var1;
      if (D) {
         var1 = C;
         if (!var0) {
            if (C == null) {
               return null;
            }

            var1 = C.get();
         }

         var1 = var1;
      } else {
         var1 = nn.q;
      }

      return var1;
   }

   public static void j(Supplier<fr> var0) {
      if (!D) {
         throw new IllegalStateException("The streamed AutoEat host requires its bootstrap marker");
      }

      C = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
