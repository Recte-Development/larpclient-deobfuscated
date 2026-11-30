package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.op;
import com.larpclient.module.vf;
import com.larpclient.module.w7;
import com.larpclient.module.ww;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public enum q4 {
      q(a(-18324, 14865), a(-18351, -3133)),
      g(a(-18403, 6349), a(-18325, 5574)),
      B(a(-18395, -24233), a(-18417, -9993)),
      c(a(-18412, 20587), a(-18322, -6193)),
      D(a(-18390, -18228), a(-18352, -9380)),
      J(a(-18323, -16860), a(-18406, -17210)),
      t(a(-18383, 10334), a(-18331, -12857)),
      u(a(-18384, 276), a(-18318, -4239)),
      G(a(-18326, -6279), a(-18328, 10739));

   public final String b;
   public final String v;
   private static  Set<String> s;
   private static  Set<String> d;
   private static  Set<String> E;
   private static  Set<String> k;
   private static  Set<String> o;
   private static  String[] a;
   private static  String[] e;

   q4(String var3, String var4) {
      this.b = var3;
      this.v = var4;
   }

   public static List<q4> q() {
      return mz.q$Z() ? List.of(q, D, J, u) : List.of(values());
   }

   public boolean m(q4 var1, Runnable var2) {
      if (this == var1) {
         return false;
      }

      var2.run();
      return true;
   }

   public static q4 L(Module var0) {
      java.util.Set<java.lang.String> var3 = null;
      com.larpclient.module.Module var5 = null;
      com.larpclient.module.Module var7 = null;
      boolean var1 = mz.Y;
      String var10000 = var0.getName();
      String var10001 = a(-18432, -15705);
      if (!var1) {
         if (var10000.equals(var10001)) {
            return u;
         }

         var10000 = var0.getName();
         var10001 = a(-18423, 4633);
      }

      if (!var1) {
         if (var10000.equals(var10001)) {
            return u;
         }

         var10000 = var0.getName();
         var10001 = a(-18389, 4180);
      }

      label174: {
         if (!var1) {
            if (var10000.equals(var10001)) {
               return u;
            }

            var10000 = var0.getName();
            if (var1) {
               break label174;
            }

            var10001 = a(-18386, 10467);
         }

         if (var10000.equals(var10001)) {
            return u;
         }

         var10000 = var0.getName();
      }

      var10001 = a(-18382, -20330);
      if (!var1) {
         if (var10000.equals(var10001)) {
            return u;
         }

         var10000 = var0.getName();
         var10001 = a(-18411, -2037);
      }

      boolean var2 = var10000.equals(var10001);
      if (!var1) {
         if (var2) {
            return u;
         }

         var2 = mz.j().clientTool(var0);
      }

      label176: {
         if (!var1) {
            if (var2) {
               return u;
            }

            var3 = s;
            var10001 = var0.getName();
            if (var1) {
               break label176;
            }

            var2 = var3.contains(var10001);
         }

         if (var2) {
            return g;
         }

         var3 = d;
         var10001 = var0.getName();
      }

      label178: {
         if (!var1) {
            if (var3.contains(var10001)) {
               return c;
            }

            var3 = E;
            if (var1) {
               break label178;
            }

            var10001 = var0.getName();
         }

         if (var3.contains(var10001)) {
            return D;
         }

         var3 = o;
      }

      var10001 = var0.getName();
      if (!var1) {
         if (var3.contains(var10001)) {
            return J;
         }

         var3 = k;
         var10001 = var0.getName();
      }

      label181: {
         boolean var4 = var3.contains(var10001);
         if (!var1) {
            if (var4) {
               return t;
            }

            var5 = var0;
            if (var1) {
               break label181;
            }

            var4 = var0 instanceof vf;
         }

         if (var4) {
            return t;
         }

         var5 = var0;
      }

      if (!var1) {
         if (var5 instanceof op) {
            return t;
         }

         var5 = var0;
      }

      boolean var6 = var5 instanceof w7;
      if (!var1) {
         if (var6) {
            return t;
         }

         var6 = mz.j().donutRig(var0);
      }

      label184: {
         if (!var1) {
            if (var6) {
               return G;
            }

            var7 = var0;
            if (var1) {
               break label184;
            }

            var6 = var0 instanceof hu;
         }

         if (var6) {
            return G;
         }

         var7 = var0;
      }

      int var8 = (var7 instanceof ww ? 1 : 0);
      if (!var1) {
         if (var8 != 0) {
            return G;
         }

         var8 = (mz.j().companion(var0) ? 1 : 0);
      }

      if (!var1 && var8 != 0) {
         return u;
      }

      return switch (var0.getCategory()) {
         case COMBAT -> g;
         case MOVEMENT -> B;
         case RENDER -> c;
         case VISUALS, PLAYER -> D;
      };
   }

   public static String x(Module var0) {
      return var0 instanceof hu ? a(-18378, -19077) : mz.j().section(var0);
   }

   public boolean e(String var1) {
      return var1.isBlank() && this != q;
   }

   public boolean i(Module var1, String var2, kz var3) {
      boolean var4 = mz.Y;
      int var10000 = (var2.isBlank() ? 1 : 0);
      if (!var4) {
         if (var10000 != 0) {
            q4 var5 = this;
            if (!var4) {
               if (this == q) {
                  return var3.x(var1.getName());
               }

               var5 = L(var1);
            }

            return var5 == this;
         }

         var10000 = bl.f(var1, var2);
      }

      if (!var4) {
         var10000 = var10000 != Integer.MAX_VALUE ? 1 : 0;
      }

      return (boolean)(var10000 != 0);
   }

   public List<Module> W(List<Module> var1, String var2, kz var3) {
      return sz.I(var1, var3)
         .stream()
         .filter(var3x -> this.i(var3x, var2, var3))
         .sorted(Comparator.<Module, String>comparing(var2x -> this.e(var2) ? x(var2x) : "").thenComparing(var1x -> {
            boolean var2x = mz.Y;
            boolean var10000 = var3.x(var1x.getName());
            if (!var2x) {
               var10000 = !var10000;
            }

            return var10000;
         }).thenComparing(Module::getDisplayName, String.CASE_INSENSITIVE_ORDER).thenComparing(Module::getName))
         .toList();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static q4 F(String var0) {
      boolean var1 = mz.Y;
      String var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return D;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.equals(a(-18430, -6630))) {
            return D;
         }

         var10000 = var0;
      }

      if (var1) {
         try {
            return valueOf(var10000);
         } catch (IllegalArgumentException var3) {
            return D;
         }
      } else {
         if (var10000.equals(a(-18418, 19436))) {
            return D;
         }

         label22:
         try {
            var10000 = var0;
            break label22;
         } catch (IllegalArgumentException var4) {
            return D;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   

   private static String a(int var0, int var1) { return ""; }

      q4() { this("", ""); }
}
