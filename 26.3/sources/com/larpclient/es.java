package com.larpclient;

public final class es {
   private Object c;
   private Object F;
   private boolean f;

   public boolean n(Object var1, Object var2, boolean var3) {
      es var6 = null;
      boolean var7;
      label31: {
         label33: {
            boolean var4;
            label34: {
               var4 = qe.L;
               var7 = (boolean)this.c;
               if (!var4) {
                  if (this.c != var1) {
                     break label33;
                  }

                  var6 = this;
                  if (var4) {
                     break label34;
                  }

                  var7 = (boolean)this.F;
               }

               if (var7 != var2) {
                  break label33;
               }

               var6 = this;
            }

            var7 = var6.f;
            if (var4) {
               break label31;
            }

            if (var6.f == var3) {
               var7 = false;
               break label31;
            }
         }

         var7 = true;
      }

      boolean var5 = var7;
      this.c = var1;
      this.F = var2;
      this.f = var3;
      return var5;
   }
}
