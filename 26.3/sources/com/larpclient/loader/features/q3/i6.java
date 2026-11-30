package com.larpclient.loader.features.q3;

public final class i6 {
   private long p = -1L;

   public void Y() {
      this.p = -1L;
   }

   public boolean S(boolean var1, boolean var2, long var3) {
      long var7 = 0;
      boolean var5 = iq.Mk;
      int var10000 = (var1 ? 1 : 0);
      if (!var5) {
         label31:
         if (var1) {
            label45: {
               var10000 = (var2 ? 1 : 0);
               if (!var5) {
                  if (var2 == false) {
                     break label31;
                  }

                  var7 = this.p;
                  if (var5) {
                     break label45;
                  }

                  long var9;
                  var10000 = (byte)((var9 = this.p - 0L) == 0L ? 0 : (var9 < 0L ? -1 : 1));
               }

               if (var10000 < 0) {
                  this.p = var3;
               }

               var7 = var3 - this.p;
            }

            long var10;
            var10000 = (var10 = var7 - 3L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
            if (!var5) {
               var10000 = var10000 >= 0 ? 1 : 0;
            }

            return (var10000 != 0);
         }

         this.Y();
         var10000 = 0;
      }

      return (var10000 != 0);
   }
}
