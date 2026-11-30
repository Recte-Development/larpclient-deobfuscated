package com.larpclient;

import java.util.Objects;

public final class rw {
   private String M;
   public String g = "";
   public String X = "";
   public com.larpclient.module.i P = n(h1.a.x.J);
   public Integer W;
   public String e = "";
   public String a = "";
   public com.larpclient.module.i C;
   private static  String[] b;
   private static  String[] c;

   public static com.larpclient.module.i n(String var0) {
      return new com.larpclient.module.i("Fit", "Fill crops the picture to a square, Fit shows all of it with clear bars, Stretch ignores its shape", var0, h1.a.x.J, h1.a.k.J, h1.a.O.J);
   }

   void O(String var1) {
      boolean var2 = s2.Q;
      rw var10000 = this;
      if (!var2) {
         if (Objects.equals(this.M, var1)) {
            return;
         }

         var10000 = this;
      }

      label24:
      if (!var2) {
         if (var10000.M != null) {
            var10000 = this;
            if (var2) {
               break label24;
            }

            if (!this.d()) {
               gw.a("Maparts", "Cleared the unsaved mapart draft after changing server or world");
            }
         }

         this.M = var1;
         this.J();
         var10000 = this;
      }

      var10000.u();
   }

   public void J() {
      this.g = this.X = "";
      this.P = n(h1.a.x.J);
   }

   public void u(pw var1) {
      this.W = var1.mapId();
      this.e = Integer.toString(var1.mapId());
      this.a = var1.image();
      this.C = n(var1.fit());
   }

   public void u() {
      this.W = null;
      this.e = this.a = "";
      this.C = null;
   }

   public boolean d() {
      boolean var1 = s2.Q;
      String var10000 = this.g;
      if (!var1) {
         if (!this.g.isBlank()) {
            return false;
         }

         if (var1) {
            return this.W == null;
         }

         var10000 = this.X;
      }

      return !var10000.isBlank() ? false : this.W == null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
