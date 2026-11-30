package com.larpclient;

import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

final class b1 {
   final s2 L;
   private final p0 g;
   private final Map<am, pw> G = new IdentityHashMap<>();
   private String q;
   private boolean w;
   private String N = "";
   private String l = "";
   private boolean k;
   private static  String[] a;
   private static  String[] b;

   b1(s2 var1, p0 var2) {
      boolean var10000 = mz.Y;
      this.L = var1;
      this.g = var2;
      boolean var3 = var10000;
      s2 var4 = var1;
      if (!var3) {
         if (var1.N() == null) {
            return;
         }

         var4 = var1;
      }

      if (!var4.n().d()) {
         gw.a("Maparts", "Restored the unsaved mapart form on the Larp Maparts page");
      }
   }

   void I() {
      boolean var1 = mz.Y;
      b1 var10000 = this;
      if (!var1) {
         this.G.clear();
         this.q = this.L.N();
         this.w = this.L.l();
         if (this.q == null) {
            this.g.text("Join a world or server to set maparts. Each one keeps its own list, since map IDs differ between servers.");
            return;
         }

         var10000 = this;
      }

      rw var2 = var10000.L.n();
      this.k(var2);
      this.g.A(new a0(this.L.o() ? "Maparts on this server" : "Maparts in this world"));
      List var3 = this.L.K();
      List var8 = var3;
      if (!var1) {
         if (var3.isEmpty()) {
            this.g.text("Nothing saved yet.");
         }

         var8 = var3;
      }

      Iterator var4 = var8.iterator();

      while (true) {
         if (var4.hasNext()) {
            pw var5 = (pw)var4.next();
            am var6 = new am("Map #" + var5.mapId(), () -> this.y(var5));
            var6.e = this.L.A(var5);
            var6.U = true;
            var6.x = 34;
            var6.D = Objects.equals(var2.W, var5.mapId());
            var6.v = var5.visible();
            var6.l = () -> {
               boolean var2x = mz.Y;
               s2 var10000x = this.L;
               int var10001 = var5.mapId();
               boolean var10002 = var5.visible();
               if (!var2x) {
                  var10002 = !var10002;
               }

               var10000x.q(var10001, var10002);
               this.e();
            };
            var10000 = this;
            if (var1) {
               break;
            }

            label46: {
               if (!var1) {
                  this.G.put(var6, var5);
                  this.g.A(var6);
                  if (!Objects.equals(var2.W, var5.mapId())) {
                     break label46;
                  }

                  var10000 = this;
               }

               var10000.S(var2, var5);
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = this;
         break;
      }

      String var7 = var10000.L.V();
      if (!var7.isEmpty()) {
         this.g.text(var7);
      }
   }

   private void k(rw var1) {
      this.g.A(new a0("New mapart"));
      this.I("Map ID (blank uses the map you hold or look at)", var1.g, var1x -> var1.g = var1x, 16, this::v);
      boolean var10000 = mz.Y;
      this.I("Image file path", var1.X, var1x -> var1.X = var1x, 1024, this::v);
      Object var3 = new Object();
      boolean var2 = var10000;
      am var4 = this.Y(this.L.l() ? "Choosing..." : "Browse", var3, () -> this.L.m(var1.X, var2x -> {
         var1.X = var2x;
         this.N = "";
         this.e();
      }));
      boolean var10001 = this.L.l();
      if (!var2) {
         var10001 = !var10001;
      }

      var4.J = var10001;
      am var5 = this.Y("Use held or aimed map", var3, () -> {
         boolean var10000x = mz.Y;
         String var3x = this.L.M();
         boolean var2x = var10000x;
         var1.g = var3x;
         String var10001x = var3x;
         if (!var2x) {
            var10001x = var3x.isEmpty() ? "Hold a map, or look at one in an item frame." : "";
         }

         this.N = var10001x;
         this.e();
      });
      var5.K = true;
      this.g.A(new ac(var1.P));
      am var6 = this.g.F("Add mapart", this::v);
      var6.m = true;
      b1 var7 = this;
      if (!var2) {
         if (this.N.isEmpty()) {
            return;
         }

         var7 = this;
      }

      var7.g.text(this.N);
   }

   private void S(rw var1, pw var2) {
      this.I("Map ID", var1.e, var1x -> var1.e = var1x, 16, () -> this.G(var2));
      this.I("Image file path", var1.a, var1x -> var1.a = var1x, 1024, () -> this.G(var2));
      this.g.A(new ac(var1.C));
      boolean var10000 = mz.Y;
      Object var4 = new Object();
      boolean var3 = var10000;
      am var5 = this.Y("Save", var4, () -> this.G(var2));
      var5.m = true;
      am var6 = this.Y(this.L.l() ? "Choosing..." : "Browse", var4, () -> this.L.m(var1.a, var2x -> {
         var1.a = var2x;
         this.l = "";
         this.e();
      }));
      boolean var10001 = this.L.l();
      if (!var3) {
         var10001 = !var10001;
      }

      var6.J = var10001;
      am var7 = this.Y(this.k ? "Confirm delete" : "Delete", var4, () -> this.n(var2));
      var7.c = true;
      var7.m = this.k;
      b1 var8 = this;
      if (!var3) {
         if (this.l.isEmpty()) {
            return;
         }

         var8 = this;
      }

      var8.g.text(this.l);
   }

   private void I(String var1, String var2, Consumer<String> var3, int var4, Runnable var5) {
      a_ var6 = new a_(var1, var3, var4);
      var6.h = var2;
      var6.r(var5);
      this.g.A(var6);
   }

   private am Y(String var1, Object var2, Runnable var3) {
      am var4 = new am(var1, var3);
      var4.R = true;
      var4.E = var2;
      var4.x = 24;
      this.g.A(var4);
      return var4;
   }

   private void v() {
      boolean var1;
      rw var2;
      String var6;
      label41: {
         boolean var10000 = mz.Y;
         var2 = this.L.n();
         var1 = var10000;
         rw var5 = var2;
         if (!var1) {
            if (var2.g.isBlank()) {
               var6 = this.L.M();
               break label41;
            }

            var5 = var2;
         }

         var6 = var5.g;
      }

      String var3 = var6;
      var6 = var3;
      if (!var1) {
         if (var3.isBlank()) {
            this.N = "Type a map ID, or hold or look at the map.";
            this.e();
            return;
         }

         var6 = this.L.B(var3, var2.X, var2.P.getValue(), null);
      }

      label34: {
         String var4;
         label44: {
            var4 = var6;
            if (!var1) {
               if (!var4.isEmpty()) {
                  break label44;
               }

               var2.J();
            }

            this.N = this.L.isEnabled() ? "Mapart added." : "Mapart added. Turn the module on to see it.";
            if (!var1) {
               break label34;
            }
         }

         this.N = var4;
      }

      this.e();
   }

   private void y(pw var1) {
      label15: {
         boolean var10000 = mz.Y;
         rw var3 = this.L.n();
         boolean var2 = var10000;
         this.k = false;
         this.l = "";
         rw var4 = var3;
         if (!var2) {
            if (Objects.equals(var3.W, var1.mapId())) {
               var3.u();
               if (!var2) {
                  break label15;
               }
            }

            var4 = var3;
         }

         var4.u(var1);
      }

      this.e();
   }

   private void G(pw var1) {
      boolean var10000 = mz.Y;
      rw var3 = this.L.n();
      boolean var2 = var10000;
      this.k = false;
      this.l = this.L.B(var3.e, var3.a, var3.C.getValue(), var1.mapId());
      if (!var2) {
         if (this.l.isEmpty()) {
            var3.u();
         }

         this.e();
      }
   }

   private void n(pw var1) {
      boolean var2 = mz.Y;
      b1 var10000 = this;
      if (!var2) {
         if (!this.k) {
            this.k = true;
            this.e();
            return;
         }

         this.k = false;
         this.L.n().u();
         this.L.g(var1.mapId());
         var10000 = this;
      }

      var10000.e();
   }

   private void e() {
      this.g.T();
   }

   void d() {
      boolean var1 = mz.Y;
      b1 var10000 = this;
      if (!var1) {
         label20:
         if (Objects.equals(this.q, this.L.N())) {
            var10000 = this;
            if (!var1) {
               if (this.w != this.L.l()) {
                  break label20;
               }

               var10000 = this;
            }

            var10000.G.forEach((var1x, var2x) -> var1x.e = this.L.A(var2x));
            return;
         }

         var10000 = this;
      }

      var10000.e();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
