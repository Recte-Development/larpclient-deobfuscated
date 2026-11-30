package com.larpclient.loader.features.qa;

import com.larpclient.loader.fh;
import com.larpclient.loader.fv;
import com.larpclient.loader.h;
import com.larpclient.loader.n2;
import com.larpclient.loader.pb;
import com.larpclient.loader.pc;
import com.larpclient.loader.pp;
import com.larpclient.loader.s;
import com.larpclient.loader.u2;
import com.larpclient.loader.ue;
import com.larpclient.loader.us;

public final class c implements u2 {
   public <T extends AutoCloseable> T create(Class<T> var1) {
      boolean var10000 = p.D;
      Object var3 = e(var1);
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

   private static Object e(Class<?> var0) {
      boolean var1 = p.D;
      Class var10000 = var0;
      if (!var1) {
         if (var0 == us.class) {
            return new g();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == fh.class) {
            return new m();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == h.class) {
            return new v$V();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == pc.class) {
            return new q$V();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == ue.class) {
            return n.K();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == pb.class) {
            return new t();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == fv.class) {
            return new u();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == n2.class) {
            return new z();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == s.class) {
            return new e();
         }

         var10000 = var0;
      }

      return var10000 == pp.class ? new p() : null;
   }
}
