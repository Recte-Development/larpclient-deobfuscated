package com.larpclient;

import com.larpclient.loader.nz;
import com.larpclient.module.Module;
import com.larpclient.module.vs;
import net.minecraft.world.phys.Vec3;

public final class bx {
   private static  String a;

   public static Vec3 z(Vec3 var0, boolean var1) {
      boolean var10000 = qe.L;
      vs var3 = R();
      boolean var2 = var10000;
      nz var4 = var3 == null ? null : vs.m();
      nz var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return var0;
         }

         var5 = var4;
      }

      return var5.apply(var0, var1, var3.u(), var3.j());
   }

   public static void t() {
      boolean var10000 = qe.L;
      nz var1 = vs.m();
      boolean var0 = var10000;
      nz var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.localDamage();
   }

   public static Vec3 k(Vec3 var0, Vec3 var1) {
      boolean var10000 = qe.L;
      nz var3 = vs.m();
      boolean var2 = var10000;
      if (var3 == null) {
         return var1;
      }

      vs var4;
      double var5;
      boolean var10003;
      label31: {
         var4 = R();
         var10003 = var4 != null;
         vs var10004 = var4;
         if (!var2) {
            if (var4 == null) {
               var5 = 1.0;
               break label31;
            }

            var10004 = var4;
         }

         var5 = var10004.u();
      }

      vs var10005 = var4;
      if (!var2) {
         if (var4 == null) {
            return var3.localMotion(var0, var1, var10003, var5, 1.0);
         }

         var10005 = var4;
      }

      return var3.localMotion(var0, var1, var10003, var5, var10005.j());
   }

   private static vs R() {
      boolean var10000 = qe.L;
      Module var1 = rm.J(a);
      boolean var0 = var10000;
      Module var3 = var1;
      if (!var0) {
         if (!(var1 instanceof vs)) {
            return null;
         }

         var3 = var1;
      }

      vs var2 = (vs)var3;
      if (var0) {
         return var2;
      } else {
         return var2.isRuntimeActive() ? var2 : null;
      }
   }

   private bx() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
