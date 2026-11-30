package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.d6;
import com.larpclient.module.d7;
import com.larpclient.module.d9;
import com.larpclient.module.dh;
import com.larpclient.module.di;
import com.larpclient.module.dz;
import com.larpclient.module.v3;
import com.larpclient.module.vd;
import com.larpclient.module.w1;
import com.larpclient.module.w2;
import com.larpclient.module.w9;
import com.larpclient.module.wd;
import com.larpclient.module.ws;
import com.larpclient.module.wt;
import com.larpclient.module.wz;
import com.larpclient.module.xu;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class kw implements ro {
   private static final ro Z = new ro() {
      private static  String a;

      @Override
      public void groups(Module var1, List<mr.w> var2, Set<com.larpclient.module.p<?>> var3) {
         boolean var4 = mz.Y;
         Module var10000 = var1;
         if (!var4) {
            if (!(var1 instanceof d7)) {
               return;
            }

            var10000 = var1;
         }

         d7 var5 = (d7)var10000;
         var2.add(new mr.w(a, var5.c()));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   };
   private static final ro C = new ro() {
      private static  String[] a;
      private static  String[] b;

      @Override
      public void groups(Module var1, List<mr.w> var2, Set<com.larpclient.module.p<?>> var3) {
         boolean var4 = mz.Y;
         Module var10000 = var1;
         if (!var4) {
            if (var1 instanceof d9 var5) {
               var2.add(new mr.w("Catch", var5.i()));
               var2.add(new mr.w("Aim", var5.e()));
            }

            var10000 = var1;
         }

         if (!var4) {
            if (!(var10000 instanceof dh)) {
               return;
            }

            var10000 = var1;
         }

         dh var6 = (dh)var10000;
         var2.add(new mr.w("Armor materials", var6.w()));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   };
   private static final ro b = new ro() {
      @Override
      public boolean widePage(Module var1) {
         return var1 instanceof s4;
      }

      @Override
      public boolean standingPicture(ab var1) {
         return var1 instanceof aa;
      }

      @Override
      public void placePicture(ab var1, int var2, int var3, int var4, int var5) {
         ((aa)var1).X(var2, var3, var4, var5);
      }

      @Override
      public ro.r page(Module var1) {
         boolean var2 = mz.Y;
         Module var10000 = var1;
         if (!var2) {
            if (!(var1 instanceof sf)) {
               return null;
            }

            var10000 = var1;
         }

         sf var3 = (sf)var10000;
         return new kw.f(var3);
      }
   };
   private static final ro k = new ro() {
      private static  String[] a;
      private static  String[] b;

      @Override
      public boolean donutRig(Module var1) {
         boolean var2 = mz.Y;
         boolean var10000 = var1 instanceof wz;
         if (!var2) {
            if (!var10000) {
               var10000 = var1 instanceof dz;
               if (var2) {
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

      @Override
      public void groups(Module var1, List<mr.w> var2, Set<com.larpclient.module.p<?>> var3) {
         boolean var4 = mz.Y;
         Module var10000 = var1;
         if (!var4) {
            if (var1 instanceof v3 var5) {
               var2.add(new mr.w("Items", var5.G()));
               var2.add(new mr.w("Sell menu", var5.w()));
               var2.add(new mr.w("Timing", var5.V()));
               var2.add(new mr.w("Feedback", var5.L()));
            }

            var10000 = var1;
         }

         if (!var4) {
            if (var10000 instanceof di) {
               di var6 = (di)var1;
               var2.add(new mr.w("Home replacement", var6.v()));
            }

            var10000 = var1;
         }

         if (!var4) {
            if (!(var10000 instanceof dz)) {
               return;
            }

            var10000 = var1;
         }

         dz var7 = (dz)var10000;
         var2.add(new mr.w("Orders", var7.G()));
         var2.add(new mr.w("Shulkers", var7.X()));
         var2.add(new mr.w("Timing and safety", var7.K()));
      }

      @Override
      public ro.r page(Module var1) {
         boolean var2 = mz.Y;
         Module var10000 = var1;
         if (!var2) {
            if (var1 instanceof v3 var5) {
               return new kw.v(var5);
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 instanceof dz) {
               dz var4 = (dz)var1;
               return new kw.y(var4);
            }

            var10000 = var1;
         }

         if (!var2) {
            if (!(var10000 instanceof wz)) {
               return null;
            }

            var10000 = var1;
         }

         wz var3 = (wz)var10000;
         return new kw.b(var3);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   };
   private static final ro B = new ro() {
      private static  String[] a;
      private static  String[] b;

      @Override
      public boolean donutRig(Module var1) {
         boolean var2 = mz.Y;
         boolean var10000 = var1 instanceof vd;
         if (!var2) {
            if (!var10000) {
               var10000 = var1 instanceof w9;
               if (var2) {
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

      @Override
      public String section(Module var1) {
         return var1 instanceof vd ? "DonutSmp Gambling Rigs" : "";
      }

      @Override
      public void groups(Module var1, List<mr.w> var2, Set<com.larpclient.module.p<?>> var3) {
         boolean var4 = mz.Y;
         Module var10000 = var1;
         if (!var4) {
            if (var1 instanceof vd var5) {
               var3.addAll(var5.m());
            }

            var10000 = var1;
         }

         if (!var4) {
            if (!(var10000 instanceof w9)) {
               return;
            }

            var10000 = var1;
         }

         w9 var6 = (w9)var10000;
         var2.add(new mr.w("Backing blocks", var6.a()));
         var2.add(new mr.w("Appearance", var6.i()));
         var2.add(new mr.w("Loot worth", var6.b()));
      }

      @Override
      public List<mr.w> trailingGroups(Module var1) {
         boolean var2 = mz.Y;
         Module var10000 = var1;
         if (!var2) {
            if (!(var1 instanceof vd)) {
               return List.of();
            }

            var10000 = var1;
         }

         vd var3 = (vd)var10000;
         return List.of(mr.w.advanced("Shortcuts", var3.m()));
      }

      @Override
      public ro.r page(Module var1) {
         boolean var2 = mz.Y;
         Module var10000 = var1;
         if (!var2) {
            if (var1 instanceof vd var4) {
               return new kw.x(var4);
            }

            var10000 = var1;
         }

         if (!var2) {
            if (!(var10000 instanceof w9)) {
               return null;
            }

            var10000 = var1;
         }

         w9 var3 = (w9)var10000;
         return new kw.p(var3);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   };
   private static final ro p = new ro() {
      private static  String[] a;
      private static  String[] b;

      @Override
      public boolean clientTool(Module var1) {
         boolean var2 = mz.Y;
         boolean var10000 = var1 instanceof wt;
         if (!var2) {
            if (!var10000) {
               var10000 = var1 instanceof w2;
               if (var2) {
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

      @Override
      public boolean companion(Module var1) {
         boolean var2 = mz.Y;
         boolean var10000 = var1 instanceof ws;
         if (!var2) {
            if (!var10000) {
               var10000 = var1 instanceof wd;
               if (var2) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var1 instanceof w1;
                  if (var2) {
                     return var10000;
                  }

                  if (!var10000) {
                     return false;
                  }
               }
            }

            var10000 = true;
         }

         return var10000;
      }

      @Override
      public void groups(Module var1, List<mr.w> var2, Set<com.larpclient.module.p<?>> var3) {
         boolean var4 = mz.Y;
         Module var10000 = var1;
         if (!var4) {
            if (var1 instanceof wt var5) {
               var2.add(new mr.w("Render quality", var5.F()));
               var2.add(new mr.w("Chunks and frame rate", var5.W()));
               var2.add(new mr.w("Aggressive", var5.X()));
            }

            var10000 = var1;
         }

         if (!var4) {
            if (var10000 instanceof d6) {
               d6 var6 = (d6)var1;
               var2.add(new mr.w("Messages", var6.H()));
               var2.add(new mr.w("Timing", var6.R()));
            }

            var10000 = var1;
         }

         if (!var4) {
            if (var10000 instanceof ws) {
               ws var7 = (ws)var1;
               var2.add(new mr.w("Identity", var7.y()));
               var2.add(new mr.w("Equipment", var7.w()));
               var2.add(new mr.w("Pose", var7.G()));
            }

            var10000 = var1;
         }

         if (!var4) {
            if (var10000 instanceof wd) {
               wd var8 = (wd)var1;
               var2.add(new mr.w("Identity", var8.v()));
               var2.add(new mr.w("Behavior", var8.y()));
            }

            var10000 = var1;
         }

         if (!var4) {
            if (!(var10000 instanceof w1)) {
               return;
            }

            var10000 = var1;
         }

         w1 var9 = (w1)var10000;
         var2.add(new mr.w("Identity", var9.b()));
         var2.add(new mr.w("Hugs", var9.L()));
         var2.add(new mr.w("Extras", var9.h()));
         var2.add(new mr.w("Figure", var9.l()));
      }

      @Override
      public ro.r page(Module var1) {
         boolean var2 = mz.Y;
         Module var10000 = var1;
         if (!var2) {
            if (!(var1 instanceof xu)) {
               return null;
            }

            var10000 = var1;
         }

         xu var3 = (xu)var10000;
         return new kw.k(var3);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   };
   private static final List<ro> O = List.of(Z, C, b, k, B, p);
   static final kw q = new kw();

   private kw() {
   }

   @Override
   public boolean clientTool(Module var1) {
      boolean var10000 = mz.Y;
      Iterator var3 = O.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            ro var4 = (ro)var3.next();
            var10000 = var4.clientTool(var1);
            if (var2) {
               break;
            }

            if (var2) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   @Override
   public boolean donutRig(Module var1) {
      boolean var10000 = mz.Y;
      Iterator var3 = O.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            ro var4 = (ro)var3.next();
            var10000 = var4.donutRig(var1);
            if (var2) {
               break;
            }

            if (var2) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   @Override
   public boolean companion(Module var1) {
      boolean var10000 = mz.Y;
      Iterator var3 = O.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            ro var4 = (ro)var3.next();
            var10000 = var4.companion(var1);
            if (var2) {
               break;
            }

            if (var2) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   @Override
   public String section(Module var1) {
      String var6 = null;
      boolean var10000 = mz.Y;
      Iterator var3 = O.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            ro var4 = (ro)var3.next();
            var6 = var4.section(var1);
            if (var2) {
               break;
            }

            String var5 = var6;
            if (var2) {
               return var5;
            }

            if (!var5.isEmpty()) {
               return var5;
            }

            if (!var2) {
               continue;
            }
         }

         var6 = "";
         break;
      }

      return var6;
   }

   @Override
   public void groups(Module var1, List<mr.w> var2, Set<com.larpclient.module.p<?>> var3) {
      boolean var10000 = mz.Y;
      Iterator var5 = O.iterator();
      boolean var4 = var10000;

      while (var5.hasNext()) {
         ro var6 = (ro)var5.next();
         var6.groups(var1, var2, var3);
         if (var4) {
            break;
         }
      }
   }

   @Override
   public List<mr.w> trailingGroups(Module var1) {
      boolean var10000 = mz.Y;
      Iterator var3 = O.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            ro var4 = (ro)var3.next();
            var6 = var4.trailingGroups(var1);
            if (var2) {
               break;
            }

            List var5 = var6;
            if (var2) {
               return var5;
            }

            if (!var5.isEmpty()) {
               return var5;
            }

            if (!var2) {
               continue;
            }
         }

         var6 = List.of();
         break;
      }

      return var6;
   }

   @Override
   public boolean widePage(Module var1) {
      boolean var10000 = mz.Y;
      Iterator var3 = O.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            ro var4 = (ro)var3.next();
            var10000 = var4.widePage(var1);
            if (var2) {
               break;
            }

            if (var2) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   @Override
   public boolean standingPicture(ab var1) {
      boolean var10000 = mz.Y;
      Iterator var3 = O.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            ro var4 = (ro)var3.next();
            var10000 = var4.standingPicture(var1);
            if (var2) {
               break;
            }

            if (var2) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   @Override
   public void placePicture(ab var1, int var2, int var3, int var4, int var5) {
      boolean var10000 = mz.Y;
      Iterator var7 = O.iterator();
      boolean var6 = var10000;

      while (true) {
         if (!var7.hasNext()) {
            return;
         }

         ro var8 = (ro)var7.next();
         if (var6) {
            break;
         }

         if (var8.standingPicture(var1)) {
            var8.placePicture(var1, var2, var3, var4, var5);
            break;
         }
      }
   }

   @Override
   public ro.r page(Module var1) {
      ro.r var6 = null;
      boolean var10000 = mz.Y;
      Iterator var3 = O.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            ro var4 = (ro)var3.next();
            ro.r var5 = var4.page(var1);
            var6 = var5;
            if (var2) {
               break;
            }

            if (var5 != null) {
               var6 = var5;
               break;
            }

            if (!var2) {
               continue;
            }
         }

         return null;
      }

      return var6;
   }

   private static final class b implements ro.r {
      private final wz W;
      private String u = "";
      private String h = "";
      private static  String[] a;
      private static  String[] b;

      b(wz var1) {
         this.W = var1;
      }

      @Override
      public void select() {
         this.u = this.W.E();
         this.h = "";
      }

      @Override
      public boolean setting(ro.p var1, com.larpclient.module.p<?> var2) {
         if (var2 == this.W.Q()) {
            var1.add(new a0("Fake balance"));
            a_ var3 = new a_("Amount, e.g. 10T, 1B or 61.4", var1x -> {
               this.u = var1x;
               this.h = "";
            }, 40);
            var3.h = this.u;
            Runnable var4 = () -> {
               boolean var10000 = mz.Y;
               String var2x = this.W.l(this.u);
               boolean var1x = var10000;
               String var10001 = var2x;
               if (!var1x) {
                  var10001 = var2x.isEmpty() ? "Balance submitted" : var2x;
               }

               this.h = var10001;
            };
            var3.r(var4);
            var1.add(var3);
            var1.command("Submit", var4);
            var1.text(() -> {
               boolean var1x = mz.Y;
               String var10000 = this.W.t();
               kw.b var10001 = this;
               if (!var1x) {
                  if (this.h.isEmpty()) {
                     return (var10000 + "" != 0);
                  }

                  var10001 = this;
               }

               return (var10000 + "\n" + var10001.h != 0);
            });
            return true;
         } else {
            return false;
         }
      }

      @Override
      public void reset() {
         this.u = this.W.E();
         this.h = "";
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private static final class f implements ro.r {
      private final sf G;
      private am U;
      private ro.p O;
      private int Q;
      private String c = "";
      private static  String[] a;
      private static  String[] b;

      f(sf var1) {
         this.G = var1;
      }

      @Override
      public void select() {
         this.c = "";
      }

      @Override
      public void beforeSettings(ro.p var1) {
         this.O = var1;
         this.Q = this.G.i();
         var1.add(new a0("Drawing"));
         var1.add(new ar(this.G));
         var1.text(() -> {
            boolean var1x = mz.Y;
            String var10000 = this.G.T();
            kw.f var10001 = this;
            if (!var1x) {
               if (this.c.isEmpty()) {
                  return var10000 + "\n" + this.G.getStatus();
               }

               var10001 = this;
            }

            return var10000 + "\n" + var10001.c;
         });
         this.U = var1.command(this.G.m() ? "Stop print" : "Print", () -> this.c = this.G.k$String());
         this.U.m = true;
         var1.command("Clear drawing", () -> {
            this.G.k();
            this.c = "Drawing cleared";
         });
      }

      @Override
      public void tick() {
         boolean var1 = mz.Y;
         kw.f var10000 = this;
         if (!var1) {
            if (this.U != null) {
               this.U.h = this.G.m() ? "Stop print" : "Print";
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.O == null) {
               return;
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.G.i() == this.Q) {
               return;
            }

            this.Q = this.G.i();
            var10000 = this;
         }

         var10000.O.rebuild();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private static final class k implements ro.r {
      private final xu H;
      private String A = "";
      private am M;
      private static  String[] a;
      private static  String[] b;

      k(xu var1) {
         this.H = var1;
      }

      @Override
      public void afterSettings(ro.p var1) {
         a_ var2 = new a_("Minecraft username", var1x -> this.A = var1x, 16);
         var2.h = this.A;
         var1.add(var2);
         this.M = new am("Start larping", () -> {
            boolean var1x = mz.Y;
            kw.k var10000 = this;
            if (!var1x) {
               if (!this.A.trim().matches("[A-Za-z0-9_]{1,16}")) {
                  this.H.f("Enter a Minecraft username");
                  return;
               }

               this.H.setEnabled(true);
               var10000 = this;
            }

            var10000.H.m(this.A.trim());
         });
         var1.add(this.M);
      }

      @Override
      public void tick() {
         boolean var1 = mz.Y;
         kw.k var10000 = this;
         if (!var1) {
            if (this.M == null) {
               return;
            }

            var10000 = this;
         }

         am var2 = var10000.M;
         boolean var10001 = this.H.D();
         if (!var1) {
            var10001 = !var10001;
         }

         var2.J = var10001;
         this.M.h = this.M.J ? "Start larping" : "Starting...";
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private static final class p implements ro.r {
      private final w9 O;

      p(w9 var1) {
         this.O = var1;
      }

      @Override
      public void reset() {
         this.O.V();
      }
   }

   private static final class v implements ro.r {
      private final v3 b;
      private String H = "";
      private static  String[] a;
      private static  String[] c;

      v(v3 var1) {
         this.b = var1;
      }

      @Override
      public void select() {
         this.H = "";
      }

      @Override
      public void beforeSettings(ro.p var1) {
         var1.text(this.b::w);
         var1.command("Choose items to sell", () -> this.b.a(var1.screen(), false));
         var1.command("Choose excluded items", () -> this.b.a(var1.screen(), true));
         var1.command("Add held item to selection", () -> {
            try {
               this.b.J(false);
               this.H = "Held item added.";
            } catch (IllegalArgumentException var2) {
               this.H = var2.getMessage();
            }
         });
         var1.text(() -> this.H);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private static final class x implements ro.r {
      private final vd I;
      private final Map<am, vd.w> C = new IdentityHashMap<>();
      private static  String a;

      x(vd var1) {
         this.I = var1;
      }

      @Override
      public void beforeSettings(ro.p var1) {
         boolean var10000 = mz.Y;
         this.C.clear();
         boolean var2 = var10000;
         var1.add(new a0(a));
         var1.text(this.I::setupSummary);
         var1.text(this.I::F);

         for (vd.w var4 : this.I.s()) {
            am var5 = var1.command(var4.currentLabel(), var4.run());
            this.C.put(var5, var4);
            if (var2) {
               break;
            }
         }
      }

      @Override
      public void tick() {
         this.C.forEach((var0, var1) -> var0.h = var1.currentLabel());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private static final class y implements ro.r {
      private final dz U;
      private String H = "";
      private static  String[] a;
      private static  String[] b;

      y(dz var1) {
         this.U = var1;
      }

      @Override
      public void select() {
         this.H = "";
      }

      @Override
      public void beforeSettings(ro.p var1) {
         var1.text(this.U::E);
         var1.command("Use held item", () -> {
            try {
               this.U.g();
               this.H = "Order item set from your hand.";
            } catch (IllegalArgumentException var2) {
               this.H = var2.getMessage();
            }
         });
         var1.text(() -> "Hold the Select Shulker Key and sweep over boxes to select them; start on a selected box to remove. Or use Select shulkers: right-click adds, left-click removes, sneak-click covers an area, Esc finishes.");
         var1.command("Select shulkers", () -> {
            try {
               this.U.O();
               this.H = "";
            } catch (IllegalArgumentException var2) {
               this.H = var2.getMessage();
            }
         });
         var1.command("Clear selected shulkers", () -> {
            try {
               this.U.r();
               this.H = "Shulker selection cleared.";
            } catch (IllegalArgumentException var2) {
               this.H = var2.getMessage();
            }
         });
         var1.command("Rescan selected shulkers", () -> {
            try {
               this.U.j();
               this.H = "Shulkers will be scanned when enabled. Run progress retained.";
            } catch (IllegalArgumentException var2) {
               this.H = var2.getMessage();
            }
         });
         var1.command("Reset run progress", () -> {
            try {
               this.U.B();
               this.H = "Run progress reset. Shulker selection retained.";
            } catch (IllegalArgumentException var2) {
               this.H = var2.getMessage();
            }
         });
         var1.text(() -> this.H);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
