package com.larpclient.loader.features.q0;

import com.larpclient.loader.f3;
import com.larpclient.loader.m3;
import com.larpclient.loader.n6;
import com.larpclient.loader.nl;
import com.larpclient.loader.pa;
import com.larpclient.loader.u1;
import com.larpclient.loader.u2;
import com.larpclient.loader.uw;
import com.larpclient.loader.ux;

public final class z6 implements u2 {
   public <T extends AutoCloseable> T create(Class<T> var1) {
      boolean var10000 = a.bP;
      Object var3 = s(var1);
      boolean var2 = var10000;
      Object var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         var4 = var1.cast(var3);
      }

      return (T)var4;
   }

   private static Object s(Class<?> var0) {
      boolean var1 = a.bP;
      Class var10000 = var0;
      if (!var1) {
         if (var0 == m3.class) {
            return new i();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == pa.class) {
            return new d();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == uw.class) {
            return new c();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == n6.class) {
            return new a();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == com.larpclient.loader.u.class) {
            return new g();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == nl.class) {
            return new k();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == u1.class) {
            return new o();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == ux.class) {
            return new j();
         }

         var10000 = var0;
      }

      return var10000 == f3.class ? new h() : null;
   }
}
