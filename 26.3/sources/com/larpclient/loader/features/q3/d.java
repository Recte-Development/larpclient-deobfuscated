package com.larpclient.loader.features.q3;

import com.larpclient.loader.fa;
import com.larpclient.loader.fk;
import com.larpclient.loader.fl;
import com.larpclient.loader.fn;
import com.larpclient.loader.j;
import com.larpclient.loader.n7;
import com.larpclient.loader.n9;
import com.larpclient.loader.nc;
import com.larpclient.loader.nf;
import com.larpclient.loader.no;
import com.larpclient.loader.p4;
import com.larpclient.loader.pd;
import com.larpclient.loader.pf;
import com.larpclient.loader.pn;
import com.larpclient.loader.pz;
import com.larpclient.loader.u2;
import com.larpclient.loader.u9;
import com.larpclient.loader.up;
import com.larpclient.loader.uv;
import com.larpclient.loader.uz;

public final class d implements u2 {
   public <T extends AutoCloseable> T create(Class<T> var1) {
      boolean var10000 = iq.Mk;
      Object var3 = v(var1);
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

   private static Object v(Class<?> var0) {
      boolean var1 = iq.Mk;
      Class var10000 = var0;
      if (!var1) {
         if (var0 == pn.class) {
            return new rz();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == uz.class) {
            return new ij();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == pf.class) {
            return new i9();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == fl.class) {
            return new r5();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == com.larpclient.loader.t.class) {
            return new t();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == fa.class) {
            return new is();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == nf.class) {
            return new x();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == pz.class) {
            return new rf();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == u9.class) {
            return new p$V();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == j.class) {
            return new ib();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == n9.class) {
            return new e$V();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == n7.class) {
            return new rk();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == fk.class) {
            return new c();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == p4.class) {
            return new u();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == up.class) {
            return new rp();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == nc.class) {
            return new w();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == pd.class) {
            return new ie();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == uv.class) {
            return new r1();
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == no.class) {
            return new z();
         }

         var10000 = var0;
      }

      return var10000 == fn.class ? new l() : null;
   }
}
