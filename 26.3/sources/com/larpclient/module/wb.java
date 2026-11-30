package com.larpclient.module;

import com.larpclient.loader.uz;
import com.larpclient.loader.features.q3.ij;
import java.util.Objects;
import java.util.function.Supplier;

public class wb extends Module {
   private static  boolean B;
   private static Supplier<uz> E;
   private static Supplier<uz> Y;
   private final z e = this.addSetting(new z("Delay", "Ticks between items", 2.0, 0.0, 10.0, 1.0));
   private final uz.g u = new uz.g() {
      @Override
      public Module module() {
         return wb.this;
      }

      @Override
      public boolean inGame() {
         return wb.this.isInGame();
      }

      @Override
      public int delay() {
         return wb.this.e.getValue().intValue();
      }
   };
   private uz k;
   private uz w;
   private static  String[] a;
   private static  String[] b;

   public wb() {
      super("ChestStealer", "Grabs the items out of chests you open", Category.PLAYER, -1);
   }

   @Override
   public void onDisable() {
      boolean var10000 = w8.S;
      uz var2 = this.e();
      boolean var1 = var10000;
      uz var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   @Override
   public void onTick() {
      boolean var10000 = w8.S;
      uz var2 = this.a();
      boolean var1 = var10000;
      uz var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   private uz a() {
      boolean var1;
      uz var2;
      label47: {
         var1 = w8.S;
         if (B) {
            uz var3;
            label41: {
               var3 = E;
               if (!var1) {
                  if (E == null) {
                     var3 = null;
                     break label41;
                  }

                  var3 = E.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label47;
            }
         }

         wb var4 = this;
         if (!var1) {
            if (this.k == null) {
               this.k = new ij();
            }

            var4 = this;
         }

         var2 = var4.k;
      }

      uz var5 = var2;
      if (!var1) {
         if (var2 != this.w) {
            this.w = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               var2.attach(this.u);
            }
         }

         var5 = var2;
      }

      return var5;
   }

   private uz e() {
      boolean var1;
      uz var3;
      var1 = w8.S;
      label36:
      if (B) {
         var3 = Y;
         if (!var1) {
            if (Y == null) {
               var3 = null;
               break label36;
            }

            var3 = Y.get();
         }

         var3 = var3;
      } else {
         var3 = this.k;
      }

      uz var2 = var3;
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
         return var3 == this.w ? var2 : null;
      }
   }

   public static void H(Supplier<uz> var0, Supplier<uz> var1) {
      if (!B) {
         throw new IllegalStateException("The streamed ChestStealer host requires its bootstrap marker");
      }

      E = Objects.requireNonNull(var0);
      Y = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
