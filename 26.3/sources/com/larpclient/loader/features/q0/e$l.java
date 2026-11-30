package com.larpclient.loader.features.q0;

public final class e$l {
   private int d = -1;
   private int l = -1;
   private boolean L;

   public void A() {
      this.d = this.l = -1;
      this.L = true;
   }

   public int z(int var1, int var2) {
      e var6 = null;
      boolean var3;
      int var4;
      label50: {
         var3 = a.bP;
         e$l var10000 = this;
         if (!var3) {
            if (this.l >= 0) {
               var4 = var1;
               if (var3) {
                  break label50;
               }

               if (var1 != this.l) {
                  this.A();
               }
            }

            var10000 = this;
         }

         var4 = (var10000.L ? 1 : 0);
      }

      if (!var3) {
         label32:
         if (var4 == 0) {
            label55: {
               var4 = var1;
               if (!var3) {
                  if (var1 == var2) {
                     break label32;
                  }

                  var6 = this;
                  if (var3) {
                     break label55;
                  }

                  var4 = this.d;
               }

               if (var4 < 0) {
                  this.d = var1;
               }

               var6 = this;
            }

            var6.l = var2;
            return var2;
         }

         var4 = var1;
      }

      return var4;
   }

   public int E(int var1, boolean var2) {
      e var5 = null;
      int var6;
      label31: {
         label30: {
            label33: {
               boolean var3 = a.bP;
               var6 = (var2 ? 1 : 0);
               if (!var3) {
                  if (var2 == false) {
                     break label33;
                  }

                  var6 = var1;
               }

               if (!var3) {
                  if (var6 != this.l) {
                     break label33;
                  }

                  var5 = this;
                  if (var3) {
                     break label30;
                  }

                  var6 = this.d;
               }

               if (var6 >= 0) {
                  var5 = this;
                  break label30;
               }
            }

            var6 = var1;
            break label31;
         }

         var6 = var5.d;
      }

      int var4 = var6;
      this.d = this.l = -1;
      this.L = false;
      return var4;
   }
}
