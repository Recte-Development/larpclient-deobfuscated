package com.larpclient;

public final class m {
   public static double z(double var0) {
      var0 = Math.clamp(var0, 0.0, 1.0);
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   private m() {
   }

   public enum d {
      L(),
      R(),
      F(),
      i(),
      t();

      public double K(double var1) {
         int var3 = gw.v;
         double var10000 = var1;
         if (var3 == 0) {
            var1 = Math.clamp(var1, 0.0, 1.0);
            switch (this) {
               case L:
                  return 1.0;
               case R:
                  return 1.0 - var1;
               case F:
                  return 0.15 + 0.85 * m.z(var1);
               case i:
                  var10000 = var1;
                  if (var3 == 0) {
                     if (var1 < 0.16) {
                        return 1.18 * m.z(var1 / 0.16) * Math.min(1.0, (1.0 - var1) / 0.25);
                     }

                     var10000 = 1.0;
                  }

                  return (var10000 + 0.18 * Math.exp(-(var1 - 0.16) * 15.0)) * Math.min(1.0, (1.0 - var1) / 0.25);
               case t:
                  var10000 = 0.8 + 0.2 * Math.sin(var1 * Math.PI * 6.0);
                  break;
               default:
                  throw new MatchException(null, null);
            }
         }

         return var10000 * Math.min(1.0, var1 / 0.08);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum i {
      Q(),
      L(),
      n(),
      c(),
      m();

      public double S(double var1) {
         int var3 = gw.v;
         double var10000 = var1;
         double var10001 = 0.0;
         double var10002 = 1.0;
         if (var3 == 0) {
            var1 = Math.clamp(var1, 0.0, 1.0);
            switch (this) {
               case Q:
                  return 1.0 - var1;
               case L:
                  return m.z(Math.min(var1 / 0.08, 1.0)) * m.z(1.0 - var1);
               case n:
                  return m.z(Math.min(var1 / 0.15, 1.0)) * m.z(Math.min((1.0 - var1) / 0.55, 1.0));
               case c:
                  return m.z(Math.min(var1 / 0.06, 1.0)) * m.z(Math.min((1.0 - var1) / 0.3, 1.0));
               case m:
                  var10000 = m.z(Math.min(var1 / 0.04, 1.0));
                  var10001 = 1.0 - var1;
                  var10002 = 3.0;
                  break;
               default:
                  throw new MatchException(null, null);
            }
         }

         return var10000 * Math.pow(var10001, var10002);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
