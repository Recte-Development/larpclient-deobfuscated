package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.us;
import java.util.Objects;
import java.util.function.Supplier;

public final class xt extends Module {
   private static  boolean Q;
   private static Supplier<us> g;
   private static xt J;
   private final i I = this.addSetting(new i("Physics", "Dropped-item presentation", "Normal", "Normal", "2D"));
   private static  String[] a;
   private static  String[] b;

   public xt() {
      super("Item Physic", "Dropped items lie flat on the ground, float in water and tumble through the air", Category.VISUALS, -1);
      J = this;
   }

   public static xt X() {
      return J;
   }

   public boolean i() {
      return this.isRuntimeActive();
   }

   public boolean Z() {
      return this.I.b("2D");
   }

   @Override
   public void onEnable() {
      gw.C("ItemPhysic", "Dropped-item render choreography enabled; native physics retained");
   }

   public static us L() {
      boolean var0 = wm.h;
      us var1;
      if (Q) {
         var1 = g;
         if (!var0) {
            if (g == null) {
               return null;
            }

            var1 = g.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.qa.g.u;
      }

      return var1;
   }

   public static void i(Supplier<us> var0) {
      if (!Q) {
         throw new IllegalStateException("The streamed Item Physic host requires its bootstrap marker");
      }

      g = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
