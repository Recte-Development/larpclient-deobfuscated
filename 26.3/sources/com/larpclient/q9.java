package com.larpclient;

import com.larpclient.module.Module;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

public final class q9 {
   public static final int D = 64;
   private static long E;
   private final BooleanSupplier f;
   private final Predicate<ho.g> s;
   private final List<Module> m;
   private final kx Q;
   private final ArrayDeque<q9.n> x = new ArrayDeque<>();
   private final ArrayDeque<q9.n> S = new ArrayDeque<>();
   private q9.n H;
   private long r;
   private long h;
   private boolean a;
   private boolean X;
   private String b;
   private static  String[] c;
   private static  String[] d;

   public q9(BooleanSupplier var1, Predicate<ho.g> var2) {
      this(var1, var2, List.of());
   }

   public q9(BooleanSupplier var1, Predicate<ho.g> var2, List<Module> var3) {
      boolean var10000 = mz.Y;
      this.r = m1.z;
      this.b = "Saved";
      this.m = List.copyOf(var3);
      this.f = var1;
      boolean var4 = var10000;
      this.s = var2;
      long var5;
      int var10001 = (var5 = E - m1.z) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      if (!var4) {
         var10001 = (!(var10001 != 0) ? 1 : 0);
      }

      this.a = (boolean)(var10001 != 0);
      if (!var4) {
         if (this.a) {
            this.b = "Save failed. Retry";
         }

         this.Q = new kx(this::l, var0 -> {}, () -> {});
         this.Q.H(var2);
      }
   }

   public kx m() {
      return this.Q;
   }

   public ho.g v() {
      return this.Q.p();
   }

   public boolean T() {
      boolean var1 = mz.Y;
      boolean var10000 = this.x.isEmpty();
      if (!var1) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public boolean Q() {
      boolean var1 = mz.Y;
      boolean var10000 = this.S.isEmpty();
      if (!var1) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public int x() {
      return this.x.size();
   }

   public boolean C() {
      return this.a;
   }

   public String p() {
      return this.b;
   }

   public void F(ho.g var1) {
      this.Q.M(var1);
      this.l();
   }

   public void T$V() {
      boolean var1 = mz.Y;
      q9 var10000 = this;
      if (!var1) {
         this.m();
         if (this.H != null) {
            return;
         }

         var10000 = this;
      }

      var10000.H = q9.n.capture(this.m);
   }

   public void P() {
      this.X = true;
   }

   public void H(Runnable var1) {
      this.T$V();
      var1.run();
      this.l();
   }

   public boolean l() {
      boolean var1 = mz.Y;
      q9 var10000 = this;
      if (!var1) {
         if (this.r != m1.z) {
            this.m();
            return true;
         }

         var10000 = this;
      }

      label49: {
         boolean var2 = var10000.X;
         if (!var1) {
            if (this.H != null) {
               var10000 = this;
               if (!var1) {
                  if (!this.H.equals(q9.n.capture(this.m))) {
                     L(this.x, this.H);
                     this.S.clear();
                     var2 = true;
                  }

                  var10000 = this;
               }

               var10000.H = null;
            }

            var10000 = this;
            if (var1) {
               break label49;
            }

            this.a |= var2;
            this.X = false;
         }

         if (var2) {
            return this.r();
         }

         var10000 = this;
      }

      boolean var5 = var10000.a;
      if (!var1) {
         var5 = !var10000.a;
      }

      return var5;
   }

   public boolean r() {
      boolean var1 = mz.Y;
      q9 var10000 = this;
      if (!var1) {
         if (!this.a) {
            return true;
         }

         this.h++;
         var10000 = this;
      }

      if (!var1) {
         if (var10000.f.getAsBoolean()) {
            this.a = false;
            E = -1L;
            this.b = "Saved";
            gw.a("HUD editor", "Saved completed workspace edit");
            return true;
         }

         E = this.r;
         var10000 = this;
      }

      var10000.b = "Save failed. Retry";
      gw.b("HUD editor", "Workspace save failed; pending edits retained for retry");
      return false;
   }

   public boolean L() {
      return this.Y(this.x, this.S);
   }

   public boolean N() {
      return this.Y(this.S, this.x);
   }

   private boolean Y(ArrayDeque<q9.n> var1, ArrayDeque<q9.n> var2) {
      boolean var10000 = mz.Y;
      this.Q.a(0);
      boolean var3 = var10000;
      this.l();
      if (!var3) {
         if (var1.isEmpty()) {
            return false;
         }

         L(var2, q9.n.capture(this.m));
         ((q9.n)var1.removeLast()).restore();
         this.a = true;
         this.r();
      }

      return true;
   }

   private static void L(ArrayDeque<q9.n> var0, q9.n var1) {
      boolean var2 = mz.Y;
      ArrayDeque var10000 = var0;
      if (!var2) {
         if (var0.size() == 64) {
            var0.removeFirst();
         }

         var10000 = var0;
      }

      var10000.addLast(var1);
   }

   public void C(int var1, int var2, int var3, int var4) {
      boolean var10000 = mz.Y;
      ho.g var6 = this.v();
      boolean var5 = var10000;
      if (var6 != null) {
         q9 var7 = this;
         if (!var5) {
            if (this.s.test(var6)) {
               return;
            }

            var7 = this;
         }

         var7.H(() -> var6.S(ry.d(var6.Q(var3) + var1, var6.v(), var3), ry.d(var6.s(var4) + var2, var6.g(), var4), var3, var4));
      }
   }

   public void b() {
      this.H(() -> ho.Y(var1 -> {
         boolean var2 = mz.Y;
         boolean var10000 = this.s.test(var1);
         if (!var2) {
            var10000 = !var10000;
         }

         return var10000;
      }));
   }

   public void y(boolean var1, boolean var2) {
      boolean var3 = mz.Y;
      m1.h var4 = m1.H;
      if (!var3) {
         m1.h var10000;
         label17: {
            if (var4.snapping() == var1) {
               var10000 = var4;
               if (var3) {
                  break label17;
               }

               if (var4.grid() == var2) {
                  return;
               }
            }

            var10000 = new m1.h(var4.panel(), var4.collapsed(), var1, var2);
         }

         m1.H = var10000;
         this.a = true;
         this.r();
      }
   }

   public boolean m$Z() {
      boolean var1 = mz.Y;
      q9 var10000 = this;
      if (!var1) {
         if (this.r == m1.z) {
            return false;
         }

         this.Q.M(true, true);
         this.x.clear();
         this.S.clear();
         this.H = null;
         this.a = this.X = false;
         this.b = "Saved";
         var10000 = this;
      }

      var10000.r = m1.z;
      return true;
   }

   public void q() {
      this.Q.a(0);
      this.l();
   }

   public void J() {
      long var2 = this.h;
      boolean var1 = mz.Y;
      q9 var10000 = this;
      if (!var1) {
         this.Q.E();
         this.l();
         if (this.h != var2) {
            return;
         }

         var10000 = this;
      }

      var10000.r();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum k {
      g(),
      a(),
      u(),
      K(),
      I();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record n(Map<String, m1.z> positions, Map<String, m1.o> styles, Map<com.larpclient.module.p<?>, Object> settings, Map<Module, Boolean> owners) {
      public n(Map<String, m1.z> positions, Map<String, m1.o> styles, Map<com.larpclient.module.p<?>, Object> settings, Map<Module, Boolean> owners) {
         positions = Map.copyOf(positions);
         styles = Map.copyOf(styles);
         settings = Map.copyOf(settings);
         owners = Map.copyOf(owners);
         this.positions = positions;
         this.styles = styles;
         this.settings = settings;
         this.owners = owners;
      }

      public static q9.n capture() {
         return capture(List.of());
      }

      public static q9.n capture(List<Module> var0) {
         boolean var10000 = mz.Y;
         LinkedHashMap var2 = new LinkedHashMap();
         boolean var1 = var10000;
         LinkedHashMap var3 = new LinkedHashMap();

         for (Module var5 : var0) {
            var3.put(var5, var5.isEnabled());

            label27:
            while (true) {
               for (Object var8 : var5.getSettings()) {
                  if (var1) {
                     continue label27;
                  }

                  com.larpclient.module.p var7 = (com.larpclient.module.p)var8;
                  var2.put(var7, var7.getValue());
                  if (var1) {
                     break;
                  }
               }

               if (var1) {
                  return new q9.n(m1.c, m1.D, var2, var3);
               }
               break;
            }
         }

         return new q9.n(m1.c, m1.D, var2, var3);
      }

      private static void restoreSetting(com.larpclient.module.p<?> var0, Object var1) {
         boolean var2 = mz.Y;
         com.larpclient.module.p var10000 = var0;
         if (!var2) {
            if (Objects.equals(var0.getValue(), var1)) {
               return;
            }

            var10000 = var0;
         }

         var10000.setValue(var1);
      }

      public void restore() {
         m1.c.clear();
         m1.c.putAll(this.positions);
         m1.D.clear();
         m1.D.putAll(this.styles);
         this.settings.forEach(q9.n::restoreSetting);
         this.owners.forEach((var0, var1) -> {
            boolean var2 = mz.Y;
            Module var10000 = var0;
            if (!var2) {
               if (var0.isEnabled() == var1) {
                  return;
               }

               var10000 = var0;
            }

            var10000.setEnabled(var1);
         });
      }
   }

   public record q(ry.h dock, ry.h panel, ry.h body, ry.h retry, List<ry.h> tools, int width, int height) {
      public q(ry.h dock, ry.h panel, ry.h body, ry.h retry, List<ry.h> tools, int width, int height) {
         tools = List.copyOf(tools);
         this.dock = dock;
         this.panel = panel;
         this.body = body;
         this.retry = retry;
         this.tools = tools;
         this.width = width;
         this.height = height;
      }

      public static q9.q calculate(int var0, int var1, q9.k var2, int var3, int var4, int var5, boolean var6, boolean var7) {
      com.larpclient.ry.h var30 = null;
      int var33 = 0;
      int var35 = 0;
         boolean var8 = mz.Y;
         int var10000 = (var6 ? 1 : 0);
         if (!var8) {
            if ((var6 ? 1 : 0) == 0) {
               return new q9.q(null, null, null, null, List.of(), var0, var1);
            }

            var10000 = Math.min(12, Math.max(0, var0 / 4));
         }

         int var9 = var10000;
         int var10 = Math.max(1, Math.min(340, var0 - var9 * 2));
         ry.h var11 = new ry.h((var0 - var10) / 2, Math.max(0, var1 - var9 - 42), var10, Math.min(42, var1));
         ArrayList var12 = new ArrayList();
         int var13 = Math.max(2, var10 - 172);
         int[] var14 = new int[]{var13 / 2 + 4, 28, 28, 28, var13 - var13 / 2 - 4, 56};
         double var15 = Math.min(1.0, (double)Math.max(1, var10 - 32) / Arrays.stream(var14).sum());
         int var17 = var11.x() + 6;
         int[] var18 = var14;
         int var19 = var18.length;
         int var20 = 0;

         label76: {
            while (true) {
               if (var20 < var19) {
                  int var21 = var18[var20];
                  int var22 = Math.max(1, (int)Math.floor(var21 * var15));
                  var12.add(new ry.h(var17, var11.y() + 6, var22, Math.min(30, var11.height())));
                  var17 += var22 + 4;
                  if (var8) {
                     break;
                  }

                  var20++;
                  if (!var8) {
                     continue;
                  }
               }

               if ((var7 ? 1 : 0) != 0) {
                  var30 = new ry.h((var0 - Math.min(208, var10)) / 2, Math.max(0, var11.y() - 29), Math.min(208, var10), 22);
                  break label76;
               }
               break;
            }

            var30 = null;
         }

         ry.h var27 = var30;
         if (var2 == q9.k.g) {
            return new q9.q(var11, null, null, var27, var12, var0, var1);
         }

         int var31 = 1;
         int var10001 = var2 == q9.k.a ? 268 : 260;
         int var10002 = var0 - var9 * 2;
         if (!var8) {
            var19 = Math.max(1, Math.min(var10001, var10002));
            var20 = header(var2);
            var31 = 1;
            var10001 = var11.y();
            var10002 = (var7 ? 1 : 0) != 0 ? 40 : 12;
         }

         int var29;
         label62: {
            int var28 = Math.max(var31, var10001 - var10002 - var9);
            var29 = Math.min(var20 + Math.min(Math.max(0, var3), 280) + 10, var28);
            var31 = var4;
            if (!var8) {
               if (var4 < 0) {
                  var33 = var11.x();
                  break label62;
               }

               var31 = var4;
            }

            var33 = var31;
         }

         int var23;
         label56: {
            var23 = Math.clamp(var33, var9, Math.max(var9, var0 - var9 - var19));
            var31 = var5;
            if (!var8) {
               if (var5 < 0) {
                  var35 = var11.y() - var29 - 12;
                  break label56;
               }

               var31 = var5;
            }

            var35 = var31;
         }

         int var10003 = var11.y();
         byte var10004 = (byte)(var7 ? 1 : 0);
         if (!var8) {
            var10004 = (byte)((var7 ? 1 : 0) != 0 ? 40 : 12);
         }

         int var24 = Math.clamp(var35, var9, Math.max(var9, var10003 - var10004 - var29));
         ry.h var25 = new ry.h(var23, var24, var19, var29);
         ry.h var26 = new ry.h(var23 + 10, var24 + Math.min(var20, var29), Math.max(1, var19 - 20), Math.max(0, var29 - var20 - 10));
         return new q9.q(var11, var25, var26, var27, var12, var0, var1);
      }

      public static int header(q9.k var0) {
         boolean var1 = mz.Y;
         q9.k var10000 = var0;
         if (!var1) {
            if (var0 == q9.k.a) {
               return 78;
            }

            var10000 = var0;
         }

         if (!var1) {
            if (var10000 == q9.k.u) {
               return 76;
            }

            var10000 = var0;
         }

         return var10000 != q9.k.K ? 45 : 76;
      }

      public boolean panelContains(double var1, double var3) {
         boolean var5 = mz.Y;
         q9.q var10000 = this;
         if (!var5) {
            if (this.panel == null) {
               return false;
            }

            var10000 = this;
         }

         boolean var6 = var10000.panel.contains(var1, var3, 0);
         return var5 ? var6 : var6;
      }

      public boolean canvasContains(double var1, double var3) {
      com.larpclient.q9.q var7 = null;
         boolean var5 = mz.Y;
         double var10000 = var1;
         if (!var5) {
            if (!(var1 >= 0.0)) {
               return false;
            }

            var10000 = var1;
         }

         if (!var5) {
            if (!(var10000 < this.width)) {
               return false;
            }

            var10000 = var3;
         }

         double var10001 = 0.0;
         if (!var5) {
            if (!(var10000 >= 0.0)) {
               return false;
            }

            var10000 = var3;
            var10001 = this.height;
         }

         label78: {
            double var9;
            int var6 = (var9 = var10000 - var10001) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
            if (!var5) {
               if (var6 >= 0) {
                  return false;
               }

               var7 = this;
               if (var5) {
                  break label78;
               }

               var6 = (this.panelContains(var1, var3) ? 1 : 0);
            }

            if (var6 != 0) {
               return false;
            }

            var7 = this;
         }

         label61:
         if (!var5) {
            if (var7.dock != null) {
               var7 = this;
               if (var5) {
                  break label61;
               }

               if (this.dock.contains(var1, var3, 0)) {
                  return false;
               }
            }

            var7 = this;
         }

         if (!var5) {
            if (var7.retry == null) {
               return true;
            }

            var7 = this;
         }

         boolean var8 = var7.retry.contains(var1, var3, 0);
         return var5 ? var8 : !var8;
      }

      public boolean controlContains(ry.h var1, double var2, double var4) {
         boolean var6 = mz.Y;
         q9.q var10000 = this;
         if (!var6) {
            if (this.body == null) {
               return false;
            }

            var10000 = this;
         }

         ry.h var7 = var10000.body;
         double var10001 = var2;
         double var10002 = var4;
         if (!var6) {
            if (!var10000.body.contains(var2, var4, 0)) {
               return false;
            }

            var7 = var1;
            var10001 = var2;
            var10002 = var4;
         }

         boolean var8 = var7.contains(var10001, var10002, 0);
         return var6 ? var8 : var8;
      }
   }
}
