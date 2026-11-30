package com.larpclient.loader.features.q3;

import com.larpclient.loader.n8;
import com.larpclient.loader.up;
import com.larpclient.loader.features.q3.rp.i;
import net.minecraft.world.item.Item;

public final class rp implements up {
   private final ry M = new ry();
   private static  String[] a;
   private static  String[] b;

   public n8 engine() {
      return this.M;
   }

   public int[] slotTargets() {
      return r4.u().E();
   }

   public void applySlotTargets(int[] var1) {
      r4.u().d(var1);
   }

   public Item item(int var1) {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      r4 var3 = r4.u();
      boolean var2 = (var10000 != 0);
      var10000 = var1;
      if (!var2) {
         if (var1 == 0) {
            return var3.t;
         }

         var10000 = var1;
      }

      return var10000 == 1 ? var3.K : var3.R;
   }

   public void setItem(int var1, Item var2) {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      r4 var4 = r4.u();
      boolean var3 = (var10000 != 0);
      var10000 = var1;
      if (!var3) {
         if (var1 == 0) {
            var4.t = var2;
            if (!var3) {
               return;
            }
         }

         var10000 = var1;
      }

      if (var10000 == 1) {
         var4.K = var2;
         if (!var3) {
            return;
         }
      }

      var4.R = var2;
   }

   public void setWinner(String var1) {
      r4 var10000;
      int var10001;
      boolean var2 = iq.Mk;
      var10000 = r4.u();
      String var3 = var1;
      byte var4 = -1;
      var10001 = var3.hashCode();
      label33:
      if (!var2) {
         switch (var10001) {
            case -1822412652:
               var10001 = (((var3.equals("Second") ? 1 : 0) != 0) ? 1 : 0);
               if (var2) {
                  break label33;
               }

               if (var10001 == 0) {
                  break;
               }

               var4 = 0;
               if (!var2) {
                  break;
               }
            case -1990474315:
               var10001 = (((var3.equals("Middle") ? 1 : 0) != 0) ? 1 : 0);
               if (var2) {
                  break label33;
               }

               if (var10001 != 0) {
                  var4 = 1;
               }
         }

         var10001 = var4;
      }
      var10000.v = switch (var10001) {
         case 0 -> ((r4.y)null).B;
         case 1 -> ((r4.y)null).o;
         default -> ((r4.y)null).Y;
      };
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Item winnerItem() {
      r4 var1 = r4.u();

      return switch (i.y[var1.v.ordinal()]) {
         case 1 -> var1.t;
         case 2 -> var1.K;
         case 3 -> var1.R;
         default -> throw new MatchException(null, null);
      };
   }

   public void close() {
      this.M.close();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class i { public i(Object... args) {} 
    public static int y = 0;
}
}
