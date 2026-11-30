package com.larpclient;

import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

final class hv {
   final ge n;
   private final p0 h;
   private final Map<am, af> t = new IdentityHashMap<>();
   private String s;
   private String G = "";
   private String Z = "";
   private String R = "";
   private com.larpclient.module.f p;
   private String x;
   private String H = "";
   private String I = "";
   private String B = "";
   private com.larpclient.module.f J;
   private boolean X;
   private static  String[] a;
   private static  String[] b;

   hv(ge var1, p0 var2) {
      this.n = var1;
      this.h = var2;
      this.p = E(var1.X());
   }

   private static com.larpclient.module.f E(int var0) {
      return new com.larpclient.module.f("Color", "Color of this waypoint's beam and label", var0);
   }

   void U() {
      hv var10 = null;
      boolean var10000 = mz.Y;
      this.t.clear();
      boolean var1 = var10000;
      hv var7 = this;
      if (!var1) {
         this.s = this.n.r();
         if (this.s == null) {
            this.h.text("Join a world or server to set waypoints. Each one keeps its own list.");
            return;
         }

         this.P();
         var7 = this;
      }

      var7.h.A(new a0(this.n.L$Z() ? "Saved on this server" : "Saved in this world"));
      List var2 = this.n.J();
      List var8 = var2;
      if (!var1) {
         if (var2.isEmpty()) {
            this.h.text("Nothing saved yet.");
         }

         var8 = var2;
      }

      Iterator var3 = var8.iterator();

      while (true) {
         if (var3.hasNext()) {
            label47: {
               af var4 = (af)var3.next();
               am var5 = new am(var4.name(), () -> this.H(var4));
               var5.e = this.n.N(var4);
               var5.U = true;
               var5.x = 34;
               var5.D = var4.id().equals(this.x);
               var5.v = var4.visible();
               var5.l = () -> {
                  boolean var2x = mz.Y;
                  ge var10000x = this.n;
                  String var10001 = var4.id();
                  boolean var10002 = var4.visible();
                  if (!var2x) {
                     var10002 = !var10002;
                  }

                  var10000x.d(var10001, var10002);
                  this.z();
               };
               hv var9 = this;
               if (!var1) {
                  this.t.put(var5, var4);
                  var10 = this;
                  if (var1) {
                     break;
                  }

                  this.h.A(var5);
                  if (!var4.id().equals(this.x)) {
                     break label47;
                  }

                  var9 = this;
               }

               var9.h(var4);
            }

            if (!var1) {
               continue;
            }
         }

         var10 = this;
         break;
      }

      String var6 = var10.n.K();
      if (!var6.isEmpty()) {
         this.h.text(var6);
      }
   }

   private void P() {
      this.h.A(new a0("New waypoint"));
      boolean var10000 = mz.Y;
      this.F("Name (optional)", this.G, var1x -> this.G = var1x, 32, this::g);
      this.F("X Y Z (blank uses your position)", this.Z, var1x -> this.Z = var1x, 40, this::g);
      this.h.A(new ac(this.p));
      am var2 = this.h.F("Add waypoint", this::g);
      boolean var1 = var10000;
      am var3 = var2;
      boolean var10001 = true;
      if (!var1) {
         var2.m = true;
         var3 = var2;
         var10001 = !this.n.x();
      }

      var3.J = var10001;
      hv var4 = this;
      if (!var1) {
         if (this.R.isEmpty()) {
            return;
         }

         var4 = this;
      }

      var4.h.text(this.R);
   }

   private void h(af var1) {
      this.F("Name", this.H, var1x -> this.H = var1x, 32, () -> this.y(var1));
      boolean var10000 = mz.Y;
      this.F("X Y Z", this.I, var1x -> this.I = var1x, 40, () -> this.y(var1));
      boolean var2 = var10000;
      this.h.A(new ac(this.J));
      Object var3 = new Object();
      am var4 = this.m("Save", var3, () -> this.y(var1));
      var4.m = true;
      hv var6 = this;
      String var10001 = "Use my position";
      if (!var2) {
         this.m(var10001, var3, () -> {
            this.I = this.n.L$String();
            this.B = "";
            this.z();
         });
         var6 = this;
         var10001 = this.X ? "Confirm delete" : "Delete";
      }

      am var5 = var6.m(var10001, var3, () -> this.M(var1));
      var5.c = true;
      var5.m = this.X;
      hv var7 = this;
      if (!var2) {
         if (this.B.isEmpty()) {
            return;
         }

         var7 = this;
      }

      var7.h.text(this.B);
   }

   private void F(String var1, String var2, Consumer<String> var3, int var4, Runnable var5) {
      a_ var6 = new a_(var1, var3, var4);
      var6.h = var2;
      var6.r(var5);
      this.h.A(var6);
   }

   private am m(String var1, Object var2, Runnable var3) {
      am var4 = new am(var1, var3);
      var4.R = true;
      var4.E = var2;
      var4.x = 24;
      this.h.A(var4);
      return var4;
   }

   private void g() {
      label27: {
         String var2;
         label26: {
            boolean var1;
            hv var10000;
            String var10001;
            label25: {
               var1 = mz.Y;
               var2 = this.n.i(this.G, this.Z, this.p.getValue());
               if (!var1) {
                  if (!var2.isEmpty()) {
                     break label26;
                  }

                  var10000 = this;
                  var10001 = this.Z = "";
                  if (var1) {
                     break label25;
                  }

                  this.G = var10001;
                  this.p = E(this.n.X());
               }

               var10000 = this;
               var10001 = this.n.isEnabled() ? "Waypoint added." : "Waypoint added. Turn the module on to see it.";
            }

            var10000.R = var10001;
            if (!var1) {
               break label27;
            }
         }

         this.R = var2;
      }

      this.z();
   }

   private void H(af var1) {
      label15: {
         boolean var10000 = mz.Y;
         this.X = false;
         boolean var2 = var10000;
         hv var3 = this;
         String var10001 = "";
         if (!var2) {
            this.B = "";
            if (var1.id().equals(this.x)) {
               this.x = null;
               if (!var2) {
                  break label15;
               }
            }

            this.x = var1.id();
            this.H = var1.name();
            var3 = this;
            var10001 = pf.d(var1.position());
         }

         var3.I = var10001;
         this.J = E(var1.color());
      }

      this.z();
   }

   private void y(af var1) {
      boolean var2 = mz.Y;
      hv var10000 = this;
      if (!var2) {
         this.X = false;
         this.B = this.n.B(var1.id(), this.H, this.I, this.J.getValue());
         if (this.B.isEmpty()) {
            this.x = null;
         }

         var10000 = this;
      }

      var10000.z();
   }

   private void M(af var1) {
      boolean var2 = mz.Y;
      hv var10000 = this;
      if (!var2) {
         if (!this.X) {
            this.X = true;
            this.z();
            return;
         }

         this.X = false;
         this.x = null;
         this.n.S(var1.id());
         var10000 = this;
      }

      var10000.z();
   }

   private void z() {
      this.h.T();
   }

   void R() {
      boolean var1 = mz.Y;
      hv var10000 = this;
      if (!var1) {
         if (!Objects.equals(this.s, this.n.r())) {
            this.x = null;
            this.z();
            return;
         }

         var10000 = this;
      }

      var10000.t.forEach((var1x, var2) -> var1x.e = this.n.N(var2));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
