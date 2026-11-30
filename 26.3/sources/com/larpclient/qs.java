package com.larpclient;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

final class qs {
   private final pp G;
   String M = "";
   int J;
   int d;
   long V;
   boolean I;
   List<JsonObject> t = List.of();
   JsonObject e;
   private static  String[] a;
   private static  String[] b;

   qs(pp var1) {
      this.G = var1;
   }

   void i() {
      this.e = null;
   }

   void z() {
      boolean var10000 = mz.Y;
      String var2 = this.M.toLowerCase(Locale.ROOT);
      Iterator var3 = this.t.iterator();
      boolean var1 = var10000;

      while (var3.hasNext()) {
         JsonObject var4 = (JsonObject)var3.next();
         String var5 = h7.w(var4, "name", 32);
         String var6 = h7.w(var4, "description", 4000);
         if ((var5 + " " + var6 + " " + h7.w(var4, "author", 160)).toLowerCase(Locale.ROOT).contains(var2)) {
            this.G.t(var5, h7.w(var4, "author", 160), this.e == var4, () -> {
               this.e = var4;
               this.G.N = 0;
               this.G.build();
            });
            if (var1) {
               break;
            }
         }
      }
   }

   void R() {
      com.larpclient.pp var7 = null;
      boolean var1 = mz.Y;
      qs var10000 = this;
      if (!var1) {
         if (this.e == null) {
            return;
         }

         var10000 = this;
      }

      String var10;
      String var10001;
      label45: {
         String var2 = h7.w(var10000.e, "author", 160);
         var7 = this.G;
         var10001 = h7.w(this.e, "name", 32);
         var10 = var2;
         if (!var1) {
            if (var2.isBlank()) {
               var10 = "";
               break label45;
            }

            var10 = var2;
         }

         var10 = "By " + var10;
      }

      var7.b(var10001, var10);
      String var3 = h7.w(this.e, "description", 4000);
      if (!var3.isBlank()) {
         this.G.text(var3);
      }

      ArrayList var4 = new ArrayList();
      String var5 = h7.w(this.e, "minecraftVersion", 160);
      String var6 = h7.w(this.e, "larpVersion", 160);
      String var8 = var5;
      if (!var1) {
         if (!var5.isBlank()) {
            var4.add("Minecraft " + var5);
         }

         var8 = var6;
      }

      boolean var9 = var8.isBlank();
      if (!var1) {
         if (!var9) {
            var4.add("Larp " + var6);
         }

         var9 = var4.isEmpty();
      }

      if (!var9) {
         this.G.text(String.join(" \u00b7 ", var4));
      }

      this.G.z("Preview import", () -> this.G.D.s(kd.O(this.e))).m = true;
   }

   void Y() {
      this.G.N = 0;
      this.e = null;
      this.I = false;
      this.t = List.of();
      this.G.S("Loading marketplace...", this.G.aE.X.y("/api/configs?limit=30&offset=" + this.J, false).thenApply(var0 -> {
         qk.validate(var0);
         return (JsonObject)var0;
      }), var1 -> {
         this.t = qk.validate(var1).items();
         this.d = var1.get("total").getAsInt();
         this.I = true;
         this.G.aU = "Search filters this loaded page (" + this.t.size() + " of " + this.d + ").";
      });
   }

   void B() {
      com.larpclient.qs var3 = null;
      boolean var1 = mz.Y;
      long var10000 = this.V;
      long var10001 = 0L;
      if (!var1) {
         if (this.V == 0L) {
            return;
         }

         var10000 = System.currentTimeMillis();
         var10001 = this.V;
      }

      label33: {
         long var4;
         int var2 = (var4 = var10000 - var10001) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         if (!var1) {
            if (var2 < 0) {
               return;
            }

            var3 = this;
            if (var1) {
               break label33;
            }

            var2 = (this.G.q() ? 1 : 0);
         }

         if (var2 == 0) {
            return;
         }

         this.V = 0L;
         var3 = this;
      }

      var3.G.U();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
