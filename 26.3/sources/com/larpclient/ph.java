package com.larpclient;

import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import com.larpclient.module.d2;
import com.larpclient.module.v1;
import com.larpclient.module.v3;
import com.larpclient.module.v9;
import com.larpclient.module.vb;
import com.larpclient.module.vq;
import com.larpclient.module.wf;
import com.larpclient.module.wm;
import com.larpclient.module.wr;
import com.larpclient.module.wz;
import com.larpclient.module.xm;
import java.util.Map;

public record ph(boolean enabled, int keybind, Map<com.larpclient.module.p<?>, Object> settings, JsonObject archive) {
   private static  String[] a;
   private static  String[] b;

   public static ph decode(Module var0, JsonObject var1) {
      bq var2 = bq.decode(var0, migrate(var0, var1));
      return new ph(var2.enabled(), var2.keybind(), var2.settings(), var2.archive());
   }

   public static JsonObject migrate(Module var0, JsonObject var1) {
      com.google.gson.JsonObject var5 = null;
      int var2 = kz.z;
      Module var10000 = var0;
      if (var2 == 0) {
         if (var0 instanceof v1) {
            var1 = g2.j$JsonObject(var1);
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000 instanceof xm) {
            var1 = g2.I(var1);
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000 instanceof d2) {
            var1 = g2.l(var1);
         }

         var10000 = var0;
      }

      label93: {
         boolean var4 = var10000 instanceof vq;
         if (var2 == 0) {
            if (var4) {
               var1 = g2.U(var1);
            }

            var5 = var1.deepCopy();
            if (var2 != 0) {
               break label93;
            }

            var1 = var5;
            var4 = var1.has("settings");
         }

         var5 = var4 ? var1.getAsJsonObject("settings") : new JsonObject();
      }

      JsonObject var3 = var5;
      var10000 = var0;
      if (var2 == 0) {
         if (var0 instanceof v9) {
            v9.Z(var3);
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000 instanceof wz) {
            wz.h(var3);
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000 instanceof wf) {
            wf.s(var3);
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000 instanceof wr) {
            wr.I(var3);
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000 instanceof wm) {
            wm.T(var3);
         }

         var10000 = var0;
      }

      if (var2 == 0) {
         if (var10000 instanceof v3) {
            q5.p(var3);
         }

         var10000 = var0;
      }

      if (var10000 instanceof vb) {
         vb.O(var3);
      }

      var1.add("settings", var3);
      return var1;
   }

   public void apply(Module var1) {
      new bq(this.enabled, this.keybind, this.settings, this.archive).apply(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
