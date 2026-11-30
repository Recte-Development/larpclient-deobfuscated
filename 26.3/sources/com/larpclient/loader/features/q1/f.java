package com.larpclient.loader.features.q1;

import com.larpclient.loader.pk;
import com.larpclient.loader.pk.v;

public final class f implements pk {
   private v L;
   private String j;
   private double E;
   public static boolean Q;
   public static boolean M;
   private static  String[] a;
   private static  String[] b;

   public static pk f() {
      return new f();
   }

   public void update(v var1, String var2) {
      boolean var3;
      label53: {
         f var4;
         label56: {
            var3 = M;
            v var10000 = var1;
            if (!var3) {
               if (!var1.inWorld()) {
                  return;
               }

               var4 = this;
               if (var3) {
                  break label56;
               }

               var10000 = this.L;
            }

            if (var10000 == var1) {
               break label53;
            }

            this.close();
            var4 = this;
         }

         var4.L = var1;
      }

      String var5 = var2;
      if (!var3) {
         if (!var2.equals(this.j)) {
            f var6 = this;
            if (!var3) {
               this.t();
               if (var2.equals("Gamma")) {
                  this.E = this.L.gamma();
               }

               var6 = this;
            }

            var6.j = var2;
         }

         var5 = var2;
      }

      if (!var3) {
         if (var5.equals("Gamma")) {
            this.L.gamma(16.0);
            if (!var3) {
               return;
            }
         }

         var5 = var2;
      }

      if (var5.equals("NightVision")) {
         this.L.nightVision(true);
      }
   }

   private void t() {
      boolean var1 = M;
      if (this.L != null) {
         f var3;
         label34: {
            label38: {
               String var10000 = "Gamma";
               String var10001 = this.j;
               if (!var1) {
                  if (var10000.equals(this.j)) {
                     this.L.gamma(this.E);
                     if (!var1) {
                        break label38;
                     }
                  }

                  var10000 = "NightVision";
                  var10001 = this.j;
               }

               boolean var2 = var10000.equals(var10001);
               if (!var1) {
                  if (!var2) {
                     break label38;
                  }

                  var3 = this;
                  if (var1) {
                     break label34;
                  }

                  var2 = this.L.inWorld();
               }

               if (var2) {
                  this.L.nightVision(false);
               }
            }

            var3 = this;
         }

         var3.j = null;
      }
   }

   public void close() {
      this.t();
      this.L = null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
