package com.larpclient.update;

import com.larpclient.b5;
import com.larpclient.hb;

public final class UpdateLayout {
   private UpdateLayout() {
   }

   public static UpdateLayout.Notice notice(int var0, int var1) {
      int var9;
      var9 = UpdateService.M;
      hb var3 = hb.calculate(var0, var1);
      int var4 = var3.navigation(0).x() - 24;
      int var2 = var9;
      var9 = var4;
      label17:
      if (var2 == 0) {
         if (var4 >= 180) {
            var9 = var1;
            if (var2 != 0) {
               break label17;
            }

            if (var1 >= 300) {
               int var5 = Math.min(208, var4);
               int var6 = var1 - 84;
               return new UpdateLayout.Notice(
                  new b5.r(12, var6, var5, 72), new b5.r(20, var6 + 44, var5 - 80, 22), new b5.r(12 + var5 - 64, var6 + 44, 56, 22), false
               );
            }
         }

         var9 = Math.max(1, Math.min(144, (var0 - 40) / 2));
      }

      int var7 = var9;
      b5.r var8 = new b5.r(var0 - 12 - var7, 10, var7, 22);
      return new UpdateLayout.Notice(var8, var8, new b5.r(0, 0, 0, 0), true);
   }

   public static UpdateLayout.Dialog dialog(int var0, int var1) {
      int var2 = Math.max(1, Math.min(440, var0 - 24));
      int var3 = Math.max(1, Math.min(358, var1 - 16));
      int var4 = (var0 - var2) / 2;
      int var5 = (var1 - var3) / 2;
      return new UpdateLayout.Dialog(var4, var5, var2, var3, var5 + 56, var5 + var3 - 92, var5 + var3 - 82);
   }

   public record Dialog(int x, int y, int width, int height, int textTop, int textBottom, int actionsY) {
      public int textHeight() {
         return Math.max(1, this.textBottom - this.textTop);
      }
   }

   public record Notice(b5.r surface, b5.r open, b5.r later, boolean compact) {
   }
}
