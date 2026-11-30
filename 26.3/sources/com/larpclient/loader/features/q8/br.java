package com.larpclient.loader.features.q8;

import com.larpclient.pt;
import com.larpclient.qr;
import com.larpclient.rc;
import com.larpclient.loader.mo.t;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

public final class br implements com.larpclient.loader.mo {
   private final me.b k = new me.b();
   private final qr O = new qr();
   private Object w;
   private Object B;

   public void context(Object var1, Object var2) {
      br var10000;
      int var3 = __$h.e;
      var10000 = this;
      label18:
      if (var3 == 0) {
         if (this.w == var1) {
            var10000 = this;
            if (var3 != 0) {
               break label18;
            }

            if (this.B == var2) {
               return;
            }
         }

         this.k.L();
         this.O.W();
         this.w = var1;
         var10000 = this;
      }

      var10000.B = var2;
   }

   public void swing(PoseStack var1, String var2, boolean var3, float var4, t var5) {
      me.U(var1, var2, var3, var4, var5, this.k);
   }

   public void spin(PoseStack var1, String var2, double var3) {
      float var6;
      int var10001;
      int var10000 = __$h.e;
      var6 = (float)Math.toDegrees(this.O.o(pt.S(), var3 / 4.0) % (Math.PI * 2));
      int var5 = var10000;
      String var7 = var2;
      byte var8 = -1;
      var10001 = var7.hashCode();
      label33:
      if (var5 == 0) {
         switch (var10001) {
            case 89:
               var10001 = (var7.equals("Y") ? 1 : 0);
               if (var5 != 0) {
                  break label33;
               }

               if (var10001 == 0) {
                  break;
               }

               var8 = 0;
               if (var5 == 0) {
                  break;
               }
            case 90:
               var10001 = (var7.equals("Z") ? 1 : 0);
               if (var5 != 0) {
                  break label33;
               }

               if (var10001 != 0) {
                  var8 = 1;
               }
         }

         var10001 = var8;
      }
      rc.q(var1, switch (var10001) {
         case 0 -> Axis.YP.rotationDegrees(var6);
         case 1 -> Axis.ZP.rotationDegrees(var6);
         default -> Axis.XP.rotationDegrees(var6);
      });
   }

   public void resetCycle() {
      this.k.L();
   }

   public void reset() {
      this.k.L();
      this.w = this.B = null;
      this.O.W();
   }
}
