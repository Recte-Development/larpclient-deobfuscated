package com.larpclient;

public final class v {
   private int P = -1;
   private int V = -1;
   private static  String a;

   public boolean I() {
      boolean var1 = qe.L;
      int var10000 = this.V;
      if (!var1) {
         var10000 = this.V >= 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public boolean R(int var1) {
      boolean var2 = qe.L;
      int var10000 = (this.I() ? 1 : 0);
      if (!var2) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = var1;
      }

      return (boolean)(var2 ? (var10000 != 0) : var10000 == this.V);
   }

   public void q(int var1, int var2) {
      v var4 = null;
      boolean var3 = qe.L;
      int var10000 = var1;
      if (!var3) {
         if (var1 < 0) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var1;
      }

      if (!var3) {
         if (var10000 > 8) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var2;
      }

      if (!var3) {
         if (var10000 < 0) {
            throw new IllegalArgumentException(a);
         }

         var10000 = var2;
      }

      label47: {
         if (!var3) {
            if (var10000 > 8) {
               throw new IllegalArgumentException(a);
            }

            var4 = this;
            if (var3) {
               break label47;
            }

            var10000 = (this.I() ? 1 : 0);
         }

         if (var10000 == 0) {
            this.P = var1;
         }

         var4 = this;
      }

      var4.V = var2;
   }

   public int f(int var1, boolean var2) {
      v var5 = null;
      int var6;
      label31: {
         label30: {
            label33: {
               boolean var3 = qe.L;
               var6 = (var2 ? 1 : 0);
               if (!var3) {
                  if (var2 == false) {
                     break label33;
                  }

                  var6 = var1;
               }

               v var10001 = this;
               if (!var3) {
                  if (var6 != this.V) {
                     break label33;
                  }

                  var5 = this;
                  if (var3) {
                     break label30;
                  }

                  var6 = this.P;
                  var10001 = this;
               }

               if (var6 != var10001.V) {
                  var5 = this;
                  break label30;
               }
            }

            var6 = -1;
            break label31;
         }

         var6 = var5.P;
      }

      int var4 = var6;
      this.F();
      return var4;
   }

   public void F() {
      this.P = this.V = -1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
