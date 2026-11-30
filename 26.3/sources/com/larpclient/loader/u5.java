package com.larpclient.loader;

import com.larpclient.h2;
import com.larpclient.k2;
import com.larpclient.qz;
import com.larpclient.sm;
import com.larpclient.module.Module;
import com.larpclient.module.d0;
import com.larpclient.module.d9;
import com.larpclient.module.df;
import com.larpclient.module.dh;
import com.larpclient.module.dk;
import com.larpclient.module.dv;
import com.larpclient.module.dz;
import com.larpclient.module.oj;
import com.larpclient.module.v2;
import com.larpclient.module.v3;
import com.larpclient.module.v8;
import com.larpclient.module.vj;
import com.larpclient.module.w8;
import com.larpclient.module.w9;
import com.larpclient.module.wb;
import com.larpclient.module.wl;
import com.larpclient.module.wo;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;

public final class u5 {
   private static final Set<Class<? extends Module>> t = V();

   private u5() {
   }

   private static Set<Class<? extends Module>> V() {
      HashSet var0 = new HashSet();
      var0.add(v8.class);
      var0.add(v2.class);
      var0.add(d0.class);
      var0.add(dk.class);
      var0.add(dh.class);
      var0.add(wl.class);
      var0.add(v3.class);
      var0.add(wb.class);
      var0.add(dz.class);
      var0.add(vj.class);
      return Set.copyOf(var0);
   }

   static boolean I(Module var0) {
      return t.contains(var0.getClass());
   }

   static void l() {
      w8.Q();
   }

   static boolean W(Module var0) {
      int var1 = fw.x;
      Module var10000 = var0;
      if (var1 == 0) {
         if (!(var0 instanceof w8)) {
            return false;
         }

         var10000 = var0;
      }

      w8 var2 = (w8)var10000;
      boolean var3 = var2.b();
      return var1 != 0 ? var3 : var3;
   }

   static boolean V(Module var0) {
      int var1 = fw.x;
      Module var10000 = var0;
      if (var1 == 0) {
         if (!(var0 instanceof w8)) {
            return false;
         }

         var10000 = var0;
      }

      w8 var2 = (w8)var10000;
      boolean var3 = var2.i();
      return var1 != 0 ? var3 : var3;
   }

   static void q() {
      wo.C();
   }

   static void N(int var0) {
      d9.Z(var0);
      dv.t(var0);
   }

   static void d(Minecraft var0) {
      df.c(var0);
   }

   static void h(Minecraft var0) {
      qz.o(var0);
   }

   static void B(pv var0) {
      int var10000 = fw.x;
      w9 var2 = w9.W();
      int var1 = var10000;
      w9 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.i();
   }

   static void G() {
      k2.T();
   }

   static boolean f() {
      return k2.M();
   }

   static boolean t() {
      int var0 = fw.x;
      boolean var10000 = oj.x();
      if (var0 == 0) {
         if (!var10000) {
            var10000 = sm.x();
            if (var0 != 0) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   static boolean W() {
      int var0 = fw.x;
      boolean var10000 = oj.m();
      if (var0 == 0) {
         if (!var10000) {
            var10000 = sm.f();
            if (var0 != 0) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   static boolean k() {
      return oj.J();
   }

   static void w() {
      h2.t();
   }
}
