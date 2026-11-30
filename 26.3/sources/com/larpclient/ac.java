package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.vp;
import java.awt.Color;
import java.math.BigDecimal;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

public final class ac extends ab {
   private final com.larpclient.module.p<?> L;
   private final boolean W;
   private boolean f;
   private boolean a;
   private boolean o;
   private boolean F;
   private boolean Y;
   private boolean K;
   private boolean M;
   private boolean E;
   private static final long O = 300000000L;
   private long V;
   private Module n;
   private boolean i;
   private String U;
   private long h;
   private long b;
   private String w;
   private final sk s;
   private final sk B;
   private final sk X;
   private final sk r;
   private final sk Z;
   private final sk t;
   private static final int c = 20;
   private static final int P = 4;
   private static final int e = 72;
   private int k;
   private int R;
   private int Q;
   private int l;
   private int D;
   private int q;
   private int d;
   private int A;
   private int I;
   private int g;
   private final a_ u;
   private final a_ v;
   private boolean T;
   private List<String> N;
   private int m;
   private static  String[] z;
   private static  String[] ab;

   public ac(com.larpclient.module.p<?> var1) {
      this(var1, false);
   }

   public ac(com.larpclient.module.p<?> var1, boolean var2) {
      int var17 = 0;
      boolean var3;
      ac var9;
      a_ var11;
      label84: {
         label83: {
            this.U = "";
            boolean var10000 = com.larpclient.ab.j;
            this.s = new sk(0.0);
            var3 = var10000;
            this.B = new sk(0.0);
            this.X = new sk(0.0);
            this.k = 1;
            this.R = -1;
            this.N = List.of();
            this.W = var2;
            var9 = this;
            com.larpclient.module.p var10001 = var1;
            if (!var3) {
               this.L = var1;
               var9 = this;
               if (!(var1 instanceof com.larpclient.module.i)) {
                  break label83;
               }

               var10001 = var1;
            }

            com.larpclient.module.i var4 = (com.larpclient.module.i)var10001;
            if (var4.isSearchable()) {
               var11 = new a_("Search options...", var1x -> this.g(), 96);
               break label84;
            }
         }

         var11 = null;
      }

      label75: {
         var9.u = var11;
         com.larpclient.module.p var12 = var1;
         if (!var3) {
            if (!(var1 instanceof vp)) {
               var11 = null;
               break label75;
            }

            var12 = var1;
         }

         vp var5 = (vp)var12;
         var11 = new a_(var5.s(), var0 -> {}, 128).r(this::v);
      }

      label69: {
         this.v = var11;
         com.larpclient.module.p var10 = var1;
         if (!var3) {
            if (!(var1 instanceof com.larpclient.module.i)) {
               break label69;
            }

            var10 = var1;
         }

         com.larpclient.module.i var6 = (com.larpclient.module.i)var10;
         this.N = var6.getVisibleModes();
      }

      label57: {
         this.r = new sk(var1 instanceof com.larpclient.module.q var7 && var7.getValue() ? 1 : 0);
         this.Z = new sk(var1 instanceof com.larpclient.module.z var8 ? var8.a() : 0.0);
         this.t = new sk(this.W() != null ? this.W().a() : 0.0);
         ac var16 = this;
         if (!var3) {
            if (this.U() > 0) {
               var17 = this.U() + 6;
               break label57;
            }

            var16 = this;
         }

         var17 = (var16.K() ? 1 : 0);
         if (!var3) {
            var17 = var17 != 0 ? 38 : 26;
         }
      }

      this.x = var17;
      if (Module.Z) {
         com.larpclient.ab.j = !var3;
      }
   }

   public ac i() {
      boolean var1 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var1) {
         if (this.L instanceof com.larpclient.module.z) {
            if (var1) {
               return this;
            }

            if (this.U() == 0) {
               this.a = true;
               this.R = -1;
               this.x = 38;
            }
         }

         var10000 = this;
      }

      return var10000;
   }

   public boolean Q() {
      boolean var1 = com.larpclient.ab.j;
      boolean var10000 = this.W;
      if (!var1) {
         if (!this.W) {
            var10000 = this.L.r();
            if (var1) {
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

   public static ac h(com.larpclient.module.p<?> var0) {
      if (!(var0 instanceof com.larpclient.module.q)) {
         throw new IllegalArgumentException("Toggle chips require boolean settings");
      }

      ac var1 = new ac(var0);
      var1.f = true;
      var1.x = 24;
      return var1;
   }

   public boolean m() {
      return this.f;
   }

   public int C() {
      int var10000 = (com.larpclient.DecompiledValues.integer(com.larpclient.ab.j));
      String var2 = this.T();
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = ri.J(this.L.getDisplayName());
      int var10001 = 20;
      if (!var1) {
         var10000 += 20;
         if (var2 == null) {
            return var10000 + 0;
         }

         var10001 = r(var2);
      }

      return var10000 + var10001 + 4;
   }

   public String O() {
      String var6 = null;
      boolean var1 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var1) {
         if (this.N() == null) {
            return this.L.D();
         }

         var10000 = this;
      }

      label24: {
         int var2 = var10000.x();
         String var3 = this.L instanceof com.larpclient.module.q ? "toggle" : "cycle";
         int var5 = var2;
         if (!var1) {
            if (var2 == -1) {
               var6 = "Middle click to bind a key or mouse button that " + var3 + "s this.";
               break label24;
            }

            var5 = var2;
         }

         var6 = "Shortcut: " + q_.R(var5) + ". Middle click to change, then Escape/Delete to clear.";
      }

      String var4 = var6;
      return this.L.D() + " " + var4;
   }

   private Module N() {
      boolean var1 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var1) {
         if (!this.i) {
            this.i = true;
            this.n = me.p(this.L);
         }

         var10000 = this;
      }

      return var10000.n;
   }

   private int x() {
      Module var1 = this.N();
      return me.D(var1, this.L);
   }

   private void e(int var1) {
      Module var2 = this.N();
      if (me.B(var2, this.L, var1)) {
         bf.b(bf.z.x);
      }
   }

   private String T() {
      boolean var1 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var1) {
         if (this.K) {
            return "Press key\u2026";
         }

         var10000 = this;
      }

      int var2 = var10000.x();
      int var3 = var2;
      if (!var1) {
         if (var2 == -1) {
            return null;
         }

         var3 = var2;
      }

      return q_.R(var3);
   }

   private static int r(String var0) {
      return ri.p(var0, ri.r.d) + 8;
   }

   private void A(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      boolean var10000 = com.larpclient.ab.j;
      String var8 = this.T();
      boolean var7 = var10000;
      String var12 = var8;
      if (!var7) {
         if (var8 == null) {
            ri.N(var1, ri.G(this.L.getDisplayName(), var2), var3, var4, var5);
            return;
         }

         var12 = var8;
      }

      int var13;
      String var10001;
      int var10002;
      label21: {
         int var9 = Math.min(r(var12), Math.max(1, var2 / 2));
         String var10 = ri.G(this.L.getDisplayName(), Math.max(1, var2 - var9 - 4));
         ri.N(var1, var10, var3, var4, var5);
         int var11 = var3 + ri.J(var10) + 4;
         hm.O(var1, var11, var4 - 2, var9, 13, 3, gb.n(var5, 0.08));
         var10001 = ri.m(var8, var9 - 8, ri.r.d);
         var10002 = var11 + 4;
         var13 = (com.larpclient.DecompiledValues.integer(this.K));
         if (!var7) {
            if (this.K) {
               var13 = var6;
               break label21;
            }

            var13 = var5;
         }

         var13 = gb.n(var13, 0.7);
      }

      ri.W(var1, var10001, var10002, var4, var13, ri.r.d);
   }

   public boolean y() {
      boolean var1 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var1) {
         if (!this.o) {
            return false;
         }

         var10000 = this;
      }

      return var1 ? var10000.C : var10000.C;
   }

   public void b() {
      this.o = false;
      boolean var10000 = com.larpclient.ab.j;
      this.F = false;
      boolean var1 = var10000;
      ac var2 = this;
      if (!var1) {
         this.B.r(0.0);
         if (this.u == null) {
            return;
         }

         var2 = this;
      }

      var2.u.blur();
   }

   private int w() {
      return this.u == null ? 0 : Math.min(24, this.d);
   }

   private int B() {
      return Math.max(0, (this.d - this.w()) / this.r());
   }

   private int U() {
      com.larpclient.module.p var3 = this.L;
      boolean var1 = com.larpclient.ab.j;
      com.larpclient.module.p var10000 = var3;
      if (!var1) {
         if (!(var3 instanceof com.larpclient.module.i)) {
            return 0;
         }

         var10000 = var3;
      }

      com.larpclient.module.i var2 = (com.larpclient.module.i)var10000;
      return var2.previewSize();
   }

   private int r() {
      boolean var1 = com.larpclient.ab.j;
      int var10000 = this.U();
      if (!var1) {
         var10000 = var10000 > 0 ? 30 : 20;
      }

      return var10000;
   }

   private void g() {
      this.N = ((com.larpclient.module.i)this.L).m(this.u.h);
      this.A = this.m = 0;
      this.t(this.I, this.g);
   }

   private int b$I() {
      return Math.min(148, this.y / 2 - 4);
   }

   private int m$I() {
      return this.H + this.y - this.b$I() - 4;
   }

   private int Y() {
      return Math.max(this.b$I() - 20 - 4, Math.min(this.b(), 72));
   }

   private int R() {
      return this.d() - 4 - this.Y();
   }

   private int d() {
      return this.H + this.y - 4 - 20;
   }

   private boolean M(double var1, double var3) {
      boolean var5 = com.larpclient.ab.j;
      boolean var10000 = this.L instanceof com.larpclient.module.h;
      if (!var5) {
         if (!var10000) {
            return false;
         }

         var10000 = qo.T(var1, var3, this.d(), this.p + 2, 20, 20);
      }

      return var5 ? var10000 : var10000;
   }

   private boolean K() {
      com.larpclient.module.p var3 = this.L;
      boolean var1 = com.larpclient.ab.j;
      com.larpclient.module.p var10000 = var3;
      if (!var1) {
         if (!(var3 instanceof com.larpclient.module.z)) {
            return false;
         }

         var10000 = var3;
      }

      com.larpclient.module.z var2 = (com.larpclient.module.z)var10000;
      if (var1) {
         return this.a;
      }

      if (this.a) {
         return true;
      }

      boolean var4 = var2.C$Z();
      return var1 ? var4 : var4 || var2.N() != null;
   }

   private int X() {
      boolean var1 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var1) {
         if (this.K()) {
            return this.H + 6;
         }

         var10000 = this;
      }

      return var10000.m$I();
   }

   private int n() {
      boolean var1 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var1) {
         if (this.K()) {
            return this.p + 29;
         }

         var10000 = this;
      }

      return var10000.p + 11;
   }

   private int V() {
      boolean var1 = com.larpclient.ab.j;
      ac var10001 = this;
      if (!var1) {
         if (this.K()) {
            return Math.max(1, this.y - 12);
         }

         var10001 = this;
      }

      return Math.max(1, var10001.b$I() - this.y$I() - 14);
   }

   private com.larpclient.module.z W() {
      com.larpclient.module.p var3 = this.L;
      boolean var1 = com.larpclient.ab.j;
      com.larpclient.module.p var10000 = var3;
      if (!var1) {
         if (!(var3 instanceof com.larpclient.module.z)) {
            return null;
         }

         var10000 = var3;
      }

      com.larpclient.module.z var2 = (com.larpclient.module.z)var10000;
      return var2.N();
   }

   private int y$I() {
      boolean var1 = com.larpclient.ab.j;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.K()));
      if (!var1) {
         if (var10000 != 0) {
            if (Minecraft.getInstance() == null) {
               return 44;
            }

            ac var2 = this;
            if (!var1) {
               if (this.R < 0) {
                  this.R = Math.clamp(ri.J(((com.larpclient.module.z)this.L).p()) + 10, 44, 96);
               }

               var2 = this;
            }

            return var2.R;
         }

         var10000 = 44;
      }

      return var10000;
   }

   private int D() {
      return this.H + this.y - 4 - this.y$I();
   }

   private String N$String() {
      com.larpclient.module.z var10001 = null;
      ac var13 = null;
      boolean var1 = com.larpclient.ab.j;
      com.larpclient.module.z var3 = this.L;
      if (!var1) {
         if (var3 instanceof com.larpclient.module.z var9) {
            long var4;
            long var12;
            label82: {
               var3 = var9.N();
               var4 = Double.doubleToLongBits(var9.getValue());
               Object var11 = var3;
               if (!var1) {
                  if (var3 == null) {
                     var12 = 0L;
                     break label82;
                  }

                  var11 = var3.getValue();
               }

               var12 = Double.doubleToLongBits((Double)var11);
            }

            long var6;
            var6 = var12;
            var13 = this;
            label74:
            if (!var1) {
               if (this.w != null) {
                  var13 = this;
                  if (var1) {
                     break label74;
                  }

                  if (this.h == var4) {
                     if (var1) {
                        return this.w;
                     }

                     if (this.b == var6) {
                        return this.w;
                     }
                  }
               }

               var13 = this;
            }

            String var16;
            label105: {
               var10001 = var9;
               label49:
               if (!var1) {
                  if (!var9.C$Z()) {
                     var10001 = var3;
                     if (var1) {
                        break label49;
                     }

                     label56:
                     if (var3 == null) {
                        Object var15 = var9;
                        if (!var1) {
                           if (var9.X()) {
                              break label56;
                           }

                           var15 = var9.getValue();
                        }

                        var16 = BigDecimal.valueOf((Double)var15).stripTrailingZeros().toPlainString();
                        break label105;
                     }
                  }

                  var10001 = var9;
               }

               var16 = var10001.e();
            }

            var13.w = var16;
            this.h = var4;
            this.b = var6;
            return this.w;
         }

         var3 = this.L;
      }

      if (!var1) {
         if (var3 instanceof com.larpclient.module.h var8) {
            return q_.R(var8.getValue());
         }

         if (var1) {
            return this.L.getValueAsString();
         }

         var3 = this.L;
      }

      return var3 instanceof com.larpclient.module.i var2 ? var2.getModeLabel(var2.getValue()) : this.L.getValueAsString();
   }

   public void t(int var1, int var2) {
      int var9 = 0;
      boolean var3;
      ac var10000;
      var3 = com.larpclient.ab.j;
      var10000 = this;
      label78:
      if (!var3) {
         if (this.u == null) {
            var10000 = this;
            if (var3) {
               break label78;
            }

            if (this.L instanceof com.larpclient.module.i var4) {
               this.N = var4.getVisibleModes();
            }
         }

         this.I = var1;
         this.g = var2;
         var10000 = this;
      }

      int var11;
      label71: {
         ac var10001 = this;
         if (!var3) {
            if (this.L instanceof com.larpclient.module.i) {
               var11 = (com.larpclient.DecompiledValues.integer(this.m()));
               break label71;
            }

            var10001 = this;
         }

         var11 = var10001.H;
      }

      label65: {
         var10000.l = var11;
         ac var12 = this;
         if (!var3) {
            if (this.L instanceof com.larpclient.module.i) {
               var11 = this.b$I();
               break label65;
            }

            var12 = this;
         }

         var11 = var12.y;
      }

      label81: {
         this.q = var11;
         var10000 = this;
         if (!var3) {
            if (!(this.L instanceof com.larpclient.module.i)) {
               var9 = 80;
               break label81;
            }

            var10000 = this;
         }

         var9 = (var10000.u == null ? 0 : 24) + Math.max(1, Math.min(8, this.N.size())) * this.r();
      }

      int var6 = var9;
      this.d = Math.min(var6, Math.max(0, var2 - var1));
      int var7 = (int)Math.round((1.0 - me.O(this.B, this.o ? 1.0 : 0.0, 160)) * 4.0);
      var10000 = this;
      if (!var3) {
         this.D = Math.clamp(this.p + this.x + var7, var1, Math.max(var1, var2 - this.d));
         if (this.L instanceof com.larpclient.module.i) {
            this.A = Math.clamp(this.A, 0, Math.max(0, this.N.size() - Math.max(1, this.B())));
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.u == null) {
            return;
         }

         this.u.H = this.l + 3;
         this.u.p = this.D + 2;
         this.u.y = Math.max(1, this.q - 6);
         var10000 = this;
      }

      var10000.u.x = Math.max(0, this.w() - 4);
   }

   public boolean w(double var1, double var3) {
      boolean var5 = com.larpclient.ab.j;
      boolean var10000 = this.y();
      if (!var5) {
         if (!var10000) {
            return false;
         }

         var10000 = qo.T(var1, var3, this.l, this.D, this.q, this.d);
      }

      return var5 ? var10000 : var10000;
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {

      int var47 = 0;
      int var82 = 0;
      int var83 = 0;
      int var66 = 0;
      int var68 = 0;
      int var79 = 0;
      java.lang.String var86 = null;
      int var37 = 0;
      com.larpclient.module.p var53 = null;
      int var55 = 0;
      boolean var57 = false;
      GuiGraphicsExtractor var63 = null;
      int var73 = 0;
      int var75 = 0;
      String var77 = null;
      String var85 = null;
      int var97 = 0;
      boolean var4 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var4) {
         if (!this.C) {
            return;
         }

         var10000 = this;
      }

      double var81;
      label486: {
         label485: {
            boolean var5 = var10000.contains(var2, var3);
            boolean var10001 = var5;
            if (!var4) {
               if (var5) {
                  break label485;
               }

               var10001 = this.G;
            }

            if (!var10001) {
               var81 = 0.0;
               break label486;
            }
         }

         var81 = 1.0;
      }

      double var6;
      int var8;
      var6 = me.O(this.s, var81, 150);
      var8 = b0.readableAccent(mk.T(this.H), mk.l);
      var47 = (this.f ? 1 : 0);
      label477:
      if (!var4) {
         if (this.f) {
            com.larpclient.module.p var10 = this.L;
            var47 = (var10 instanceof com.larpclient.module.q ? 1 : 0);
            if (var4) {
               break label477;
            }

            if (var47 != 0) {
               com.larpclient.module.q var9 = (com.larpclient.module.q)var10;
               double var25 = me.O(this.r, var9.getValue() ? 1.0 : 0.0, 150);
               int var12 = b0.readableAccent(mk.T(this.H), mk.xf | 0xFF000000);
               int var13 = gb.o(mk.P | 0xFF000000, mk.N | 0xFF000000, var6);
               int var14 = gb.o(var13, var12, var25);
               byte var48 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
               if (!var4) {
                  var48 = (byte)(var48 != 0 ? this.x / 2 : 7);
               }

               byte var15 = var48;
               if (!var4) {
                  if (var25 > 0.01) {
                     hm.B(var1, this.H, this.p, this.y, this.x, var15, 5.0F, gb.n(var12, 0.22 * var25));
                  }

                  hm.O(var1, this.H, this.p, this.y, this.x, var15, gb.o(hm.Q(var13, 0.055 + 0.03 * var6), var12, var25));
                  if (var4) {
                     return;
                  }

                  hm.U(var1, this.H, this.p, this.y, this.x, var15, gb.o(mk.j, var12, var25));
               }

               label273: {
                  if (this.G) {
                     var10000 = this;
                     if (var4) {
                        break label273;
                     }

                     if (this.S) {
                        hm.B(var1, this.H, this.p, this.y, this.x, var15);
                     }
                  }

                  var10000 = this;
               }

               var10000.A(var1, this.y - 16, this.H + 8, this.p + (this.x - 9) / 2, b0.controlInk(var14), var8);
               return;
            }
         }

         double var104;
         var47 = (var104 = var6 - 0.001) == 0.0 ? 0 : (var104 < 0.0 ? -1 : 1);
      }

      label470:
      if (!var4) {
         if (var47 > 0) {
            var47 = (mk.Q() ? 1 : 0);
            if (var4) {
               break label470;
            }

            if (var47 != 0) {
               hm.O(var1, this.H, this.p, this.y, this.x, mk.v + 1, gb.n(mk.a, 0.028 * var6));
            }
         }

         var47 = this.U();
      }

      int var24 = var47;
      int var50 = var24;
      if (!var4) {
         var50 = var24 > 0 ? var24 + 8 : 0;
      }

      int var26 = var50;
      int var51 = var24;
      if (!var4) {
         var51 = var24 > 0 ? this.p + (this.x - 26) / 2 : this.p;
      }

      int var11;
      label460: {
         label493: {
            var11 = var51;
            int var52 = var24;
            if (!var4) {
               label494: {
                  if (var24 > 0) {
                     com.larpclient.module.p var29 = this.L;
                     var53 = var29;
                     if (var4) {
                        break label494;
                     }

                     if (var29 instanceof com.larpclient.module.i var27) {
                        var27.drawPreview(var1, var27.getValue(), this.H + 4, this.p + 3, var24);
                     }
                  }

                  var10000 = this;
                  if (var4) {
                     break label493;
                  }

                  var53 = this.L;
               }

               var52 = (com.larpclient.DecompiledValues.integer(var53 instanceof com.larpclient.module.h));
            }

            if (var52 == 0) {
               var55 = 0;
               break label460;
            }

            var10000 = this;
         }

         var55 = var10000.m$I() - this.R();
      }

      int var87;
      label495: {
         int var28 = var55;
         ac var10002 = this;
         if (!var4) {
            if (this.L instanceof com.larpclient.module.q) {
               var87 = this.y - 42;
               break label495;
            }

            var10002 = this;
         }

         if (!var4) {
            if (var10002.K()) {
               var87 = this.y - this.y$I() - 16;
               break label495;
            }

            var10002 = this;
         }

         var87 = var10002.y / 2 - 12 - var26 - var28;
      }

      label433: {
         label496: {
            this.A(var1, var87, this.H + 4 + var26, var11 + 7, mk.a, var8);
            var10000 = this;
            if (!var4) {
               if (!this.G) {
                  break label496;
               }

               var10000 = this;
            }

            var57 = var10000.S;
            if (var4) {
               break label433;
            }

            if (var10000.S) {
               var57 = true;
               break label433;
            }
         }

         var57 = false;
      }

      boolean var30;
      label498: {
         var30 = var57;
         com.larpclient.module.p var16 = this.L;
         com.larpclient.module.p var58 = var16;
         if (!var4) {
            if (var16 instanceof com.larpclient.module.q var31) {
               if (var30) {
                  hm.B(var1, this.H + this.y - 28, this.p + 6, 24, 13, 6);
               }

               hm.X(var1, this.H + this.y - 28, this.p + 6, me.O(this.r, var31.getValue() ? 1.0 : 0.0, 180));
               if (!var4) {
                  return;
               }
            }

            var10000 = this;
            if (var4) {
               break label498;
            }

            var16 = this.L;
            var58 = var16;
         }

         if (var58 instanceof com.larpclient.module.z) {
            com.larpclient.module.z var32;
            double var100;
            int var10003;
            label406: {
               label405: {
                  var32 = (com.larpclient.module.z)var16;
                  var82 = this.D();
                  var87 = this.p + 3;
                  var10003 = (com.larpclient.DecompiledValues.integer(this.y()));
                  boolean var10005 = this.M;
                  if (!var4) {
                     if (this.M) {
                        break label405;
                     }

                     var10005 = var30;
                  }

                  if (!var10005) {
                     var100 = var6 * 0.3;
                     break label406;
                  }
               }

               var100 = 1.0;
            }

            label397: {
               hm.v(var1, var82, var87, var10003, 20, var100);
               var10000 = this;
               if (!var4) {
                  if (this.M) {
                     var61 = this.U + "_";
                     break label397;
                  }

                  var10000 = this;
               }

               var61 = var10000.N();
            }

            int var96;
            label391: {
               var33 = ri.G(var61, this.y$I() - 10);
               var87 = this.D() + this.y$I() - 6 - ri.J(var33);
               var10003 = this.p;
               var96 = 7;
               if (!var4) {
                  var10003 = this.p + 7;
                  if (this.M) {
                     var96 = mk.a;
                     break label391;
                  }

                  var96 = mk.D;
               }

               var96 = gb.o(var96, mk.a, var6);
            }

            ri.N(var1, var33, var87, var10003, var96);
            var10000 = this;
            if (!var4) {
               if (this.F) {
                  this.Z.r(var32.a());
               }

               var10000 = this;
            }

            double var17;
            com.larpclient.module.z var19;
            label384: {
               label502: {
                  var17 = me.O(var10000.Z, var32.a(), 160);
                  var19 = this.W();
                  if (!var4) {
                     if (mk.Q()) {
                        double var38 = -1.0;
                        if (var19 != null) {
                           var10000 = this;
                           if (!var4) {
                              if (this.F) {
                                 this.t.r(var19.a());
                              }

                              var10000 = this;
                           }

                           var38 = me.O(var10000.t, var19.a(), 160);
                        }

                        this.q(var1, var17, var38, Math.max(var6, this.F ? 1.0 : 0.0), var8);
                        return;
                     }

                     var63 = var1;
                     var83 = this.X();
                     var87 = this.n() + 1;
                     var10003 = this.V();
                     var97 = 2;
                     if (var4) {
                        break label502;
                     }

                     hm.O(var1, var83, var87, var10003, 2, 1, mk.j);
                  }

                  if (var19 != null) {
                     break label384;
                  }

                  var63 = var1;
                  var83 = this.X();
                  var87 = this.n() + 1;
                  var10003 = (int)(this.V() * var17);
                  var97 = 2;
               }

               hm.O(var63, var83, var87, var10003, var97, 1, var8);
               s(var1, this.X() + (int)(this.V() * var17), this.n() + 2, var6);
               if (!var4) {
                  return;
               }
            }

            var10000 = this;
            if (!var4) {
               if (this.F) {
                  this.t.r(var19.a());
               }

               var10000 = this;
            }

            double var20 = me.O(var10000.t, var19.a(), 160);
            int var22 = (int)(this.V() * var17);
            int var23 = (int)(this.V() * var20);
            hm.O(var1, this.X() + var22, this.n() + 1, Math.max(0, var23 - var22), 2, 1, var8);
            s(var1, this.X() + var22, this.n() + 2, var6);
            s(var1, this.X() + var23, this.n() + 2, var6);
            return;
         }

         var10000 = this;
      }

      label371: {
         if (!var4) {
            if (var10000.L instanceof com.larpclient.module.h) {
               var66 = this.R();
               break label371;
            }

            var10000 = this;
         }

         var66 = (var10000.m() ? 1 : 0);
      }

      int var34;
      label365: {
         var34 = var66;
         var10000 = this;
         if (!var4) {
            if (this.L instanceof com.larpclient.module.h) {
               var68 = this.Y();
               break label365;
            }

            var10000 = this;
         }

         var68 = var10000.b$I();
      }

      int var35;
      double var103;
      label359: {
         label505: {
            var35 = var68;
            var87 = var11 + 2;
            ac var101 = this;
            if (!var4) {
               if (this.o) {
                  break label505;
               }

               var101 = this;
            }

            boolean var102 = var101.Y;
            if (!var4) {
               if (var101.Y) {
                  break label505;
               }

               var102 = var30;
            }

            if (!var102) {
               var103 = var6 * 0.3;
               break label359;
            }
         }

         var103 = 1.0;
      }

      hm.v(var1, var34, var87, var35, 20, var103);
      var10000 = this;
      if (!var4) {
         if (this.L instanceof vp) {
            this.v.bounds(var34, this.p + 2, var35);
            var10000 = this;
            if (!var4) {
               this.v.x = 20;
               if (!this.T) {
                  this.v.h = this.N$String();
               }

               var10000 = this;
            }

            var10000.v.render(var1, var2, var3);
            if (!var4) {
               return;
            }
         }

         var10000 = this;
      }

      com.larpclient.module.p var36 = var10000.L;
      com.larpclient.module.p var71 = var36;
      if (!var4) {
         if (var36 instanceof com.larpclient.module.f var18) {
            ri.N(var1, ri.G(U(var18.getValue()), var35 - 28), var34 + 6, var11 + 7, mk.D);
            hm.O(var1, this.H + this.y - 23, this.p + 6, 14, 12, 3, var18.getValue());
            bo.J(var1, this.H + this.y - 23, this.p + 6, 14.0F, 12.0F, 3.0F, gb.b(mk.G, 2.0), gb.b(mk.I, 2.5));
            if (!var4) {
               return;
            }
         }

         var71 = this.L;
      }

      label332: {
         com.larpclient.module.p var21 = var71;
         com.larpclient.module.p var72 = var21;
         if (!var4) {
            if (!(var21 instanceof com.larpclient.module.i)) {
               var73 = 0;
               break label332;
            }

            var72 = var21;
         }

         com.larpclient.module.i var39 = (com.larpclient.module.i)var72;
         var73 = d(var1, var39, var39.getValue(), var34 + 6, var11 + 4);
      }

      label326: {
         label506: {
            var37 = var73;
            com.larpclient.module.p var43 = this.L;
            com.larpclient.module.p var74 = var43;
            if (!var4) {
               if (!(var43 instanceof com.larpclient.module.h)) {
                  break label506;
               }

               var74 = var43;
            }

            com.larpclient.module.h var41 = (com.larpclient.module.h)var74;
            var75 = var41.getValue();
            if (var4) {
               break label326;
            }

            if (var75 < 0) {
               var75 = 1;
               break label326;
            }
         }

         var75 = 0;
      }

      int var40;
      label315: {
         label314: {
            var40 = var75;
            com.larpclient.module.p var46 = this.L;
            com.larpclient.module.p var76 = var46;
            if (!var4) {
               if (!(var46 instanceof com.larpclient.module.h)) {
                  break label314;
               }

               var76 = var46;
            }

            com.larpclient.module.h var44 = (com.larpclient.module.h)var76;
            if (var44.K()) {
               var77 = "Press or click\u2026";
               break label315;
            }
         }

         var77 = "Press key\u2026";
      }

      String var42;
      label306: {
         var42 = var77;
         int var78 = (com.larpclient.DecompiledValues.integer(this.L instanceof com.larpclient.module.h));
         if (!var4) {
            if (var78 != 0) {
               var79 = var35 - 12;
               break label306;
            }

            var78 = var35;
         }

         var79 = var78 - 22;
      }

      int var45;
      label300: {
         var45 = var79 - var37;
         ac var84 = this;
         if (!var4) {
            if (this.Y) {
               var85 = var42;
               break label300;
            }

            var84 = this;
         }

         var85 = var84.N$String();
      }

      int var95;
      int var98;
      label294: {
         var86 = ri.G(var85, var45);
         var87 = var34 + 6 + var37;
         var95 = var11;
         var98 = 7;
         if (!var4) {
            var95 = var11 + 7;
            if (this.Y) {
               var98 = var8;
               break label294;
            }

            var98 = var40;
         }

         if (!var4) {
            var98 = var98 != 0 ? mk.D : mk.a;
         }
      }

      ri.N(var1, var86, var87, var95, var98);
      var10000 = this;
      if (!var4) {
         if (this.L instanceof com.larpclient.module.i) {
            p9.u(var1, this.o ? p9.e : p9.c, this.H + this.y - 20, var11 + 5, 14, mk.D);
         }

         var10000 = this;
      }

      if (!var4) {
         if (!(var10000.L instanceof com.larpclient.module.h)) {
            return;
         }

         var10000 = this;
      }

      var98 = var40;
      if (!var4) {
         var98 = var40 == 0 ? 1 : 0;
      }

      var10000.p(var1, var2, var3, (var98 != 0), var6);
   }

   static String U(int var0) {
      int var1 = var0 >>> 24;
      String var2 = String.format(a(-14637, 25377), var0 & 16777215);
      return var1 == 255 ? var2 : var2 + "  " + Math.round(var1 * 100 / 255.0F) + "%";
   }

   private void p(GuiGraphicsExtractor var1, int var2, int var3, boolean var4, double var5) {
      boolean var7;
      int var8;
      int var9;
      double var14;
      label34: {
         label33: {
            var8 = this.d();
            var9 = this.p + 2;
            var7 = com.larpclient.ab.j;
            byte var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(var4));
            if (!var7) {
               if (var4 == false) {
                  break label33;
               }

               var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(this.M(var2, var3)));
            }

            if (var10001 != 0) {
               var14 = 1.0;
               break label34;
            }
         }

         var14 = 0.0;
      }

      int var13;
      label24: {
         double var10 = me.O(this.X, var14, 160);
         hm.v(var1, var8, var9, 20, 20, var4 != false ? Math.max(var5 * 0.3, var10 * 0.6) : 0.0);
         var13 = (com.larpclient.DecompiledValues.integer(var4));
         if (!var7) {
            if (var4 != false) {
               var13 = gb.o(mk.D, mk.a, var10);
               break label24;
            }

            var13 = mk.D;
         }

         var13 = gb.n(var13, 0.35);
      }

      int var12 = var13;
      p9.u(var1, p9.K("x"), var8 + 4, var9 + 4, 12, var12);
   }

   private void q(GuiGraphicsExtractor var1, double var2, double var4, double var6, int var8) {
      boolean var9;
      int var26;
      int var10000 = (com.larpclient.DecompiledValues.integer(com.larpclient.ab.j));
      String var10 = mk.a().slider();
      byte var11 = -1;
      var9 = com.larpclient.DecompiledValues.bool(var10000);
      var26 = var10.hashCode();
      label103:
      if (!var9) {
         switch (var26) {
            case -1565776511:
               var26 = (com.larpclient.DecompiledValues.integer(var10.equals("Minimal")));
               if (var9) {
                  break label103;
               }

               if (var26 == 0) {
                  break;
               }

               var11 = 0;
               if (!var9) {
                  break;
               }
            case -1776693134:
               var26 = (com.larpclient.DecompiledValues.integer(var10.equals("Classic")));
               if (var9) {
                  break label103;
               }

               if (var26 != 0) {
                  var11 = 1;
               }
         }

         var26 = var11;
      }

      if (!var9) {
         switch (var26) {
            case 0:
            case 1:
               this.C(var1, var2, var4, var6, var8, mk.a().slider().equals("Classic"));
               return;
            default:
               var26 = this.n() + 2;
         }
      }

      float var24 = var26;
      float var25 = this.V();
      float var12 = this.X();
      float var13 = 6.0F + (float)var6;
      float var14 = var13 / 2.0F;
      float var15 = var24 - var14;
      double var32;
      var10000 = (var32 = var4 - 0.0) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
      if (!var9) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      int var16 = var10000;
      bo.a(var1, var12, var15, var25, var13, var14, gb.n(mk.a, 0.1));
      bo.J(var1, var12, var15, var25, var13, var14, gb.n(mk.j, 0.5), gb.n(mk.j, 0.5));
      float var17 = var16 != 0 ? (float)(var25 * Math.min(var2, var4)) : 0.0F;
      float var18 = (float)(var25 * (var16 != 0 ? Math.max(var2, var4) : var2));
      float var19 = var12 + Math.max(0.0F, Math.min(var17 - var14, var25 - var13));
      float var20 = var12 + Math.min(var25, Math.max(var18 + var14, var17 + var13));
      float var21 = Math.max(var13, var20 - var19);
      int var22 = gb.o(var8, mk.x | 0xFF000000, 0.6);
      if (!var9) {
         if (var6 > 0.01) {
            hm.B(var1, var19, var15, var21, var13, var14, 5.0F, gb.n(var8, 0.35 * var6));
         }

         bo.j(var1, var19, var15, var21, var13, var14, var22, var8);
         bo.H(var1, var19, var15, var21, var13 / 2.0F, var14, 956301311, 16777215);
      }

      float var23 = var13 - 2.5F;
      if (var16 != 0) {
         double var29;
         float var10001;
         label82: {
            label81: {
               var10001 = var19 + var14;
               ac var10004 = this;
               if (!var9) {
                  if (!this.F) {
                     break label81;
                  }

                  var10004 = this;
               }

               if (var10004.k == 1) {
                  var29 = 1.0;
                  break label82;
               }
            }

            var29 = 0.0;
         }

         label73: {
            label72: {
               W(var1, var10001, var24, var23, var29, var8);
               var10001 = var19 + var21 - var14;
               ac var30 = this;
               if (!var9) {
                  if (!this.F) {
                     break label72;
                  }

                  var30 = this;
               }

               if (var30.k == 2) {
                  var29 = 1.0;
                  break label73;
               }
            }

            var29 = 0.0;
         }

         W(var1, var10001, var24, var23, var29, var8);
         if (!var9) {
            return;
         }
      }

      W(var1, var19 + var21 - var14, var24, var23, this.F ? 1.0 : 0.0, var8);
   }

   private void C(GuiGraphicsExtractor var1, double var2, double var4, double var6, int var8, boolean var9) {
      int var10000 = (com.larpclient.DecompiledValues.integer(com.larpclient.ab.j));
      float var11 = this.n() + 2;
      boolean var10 = com.larpclient.DecompiledValues.bool(var10000);
      float var12 = this.V();
      float var13 = this.X();
      float var14 = var9 != false ? 4.0F : 2.5F + (float)var6;
      float var15 = var11 - var14 / 2.0F;
      double var24;
      var10000 = (var24 = var4 - 0.0) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
      if (!var10) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      int var16;
      float var17;
      float var18;
      label61: {
         float var19;
         label68: {
            var16 = var10000;
            bo.a(var1, var13, var15, var12, var14, var14 / 2.0F, gb.n(mk.a, var9 != false ? 0.14 : 0.16));
            var17 = var16 != 0 ? (float)(var12 * Math.min(var2, var4)) : 0.0F;
            var18 = (float)(var12 * (var16 != 0 ? Math.max(var2, var4) : var2));
            var19 = Math.max(var14, var18 - var17);
            byte var22 = (byte)(com.larpclient.DecompiledValues.byteValue(var9));
            if (!var10) {
               if (var9 == false) {
                  break label68;
               }

               double var25;
               var22 = (byte)((var25 = var6 - 0.01) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1));
            }

            if (var22 > 0) {
               hm.B(var1, var13 + var17, var15, var19, var14, var14 / 2.0F, 5.0F, gb.n(var8, 0.4 * var6));
            }

            bo.j(var1, var13 + var17, var15, var19, var14, var14 / 2.0F, gb.o(var8, mk.x | 0xFF000000, 0.6), var8);
            if (!var10) {
               break label61;
            }
         }

         bo.a(var1, var13 + var17, var15, var19, var14, var14 / 2.0F, var8);
      }

      byte var23 = (byte)(com.larpclient.DecompiledValues.byteValue(var9));
      if (!var10) {
         var23 = (byte)(var9 != false ? 7 : 6);
      }

      float var20 = var23 + 2.0F * (float)var6;
      if (!var10) {
         if (var16 != 0) {
            I(var1, var13 + var17, var11, var20, var8, (boolean)var9);
         }

         I(var1, var13 + var18, var11, var20, var8, (boolean)var9);
      }
   }

   private static void I(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4, boolean var5) {
      float var7;
      float var8;
      int var9;
      float var10005;
      label14: {
         var7 = var1 - var3 / 2.0F;
         var8 = var2 - var3 / 2.0F;
         boolean var6 = com.larpclient.ab.j;
         bo.g(var0, var7, var8, var3, var3, var3 / 2.0F, 1.5F, 1073741824, 1342177280);
         var10005 = var3 / 2.0F;
         var9 = (com.larpclient.DecompiledValues.integer(var5));
         if (!var6) {
            if (var5 != false) {
               var9 = -1;
               break label14;
            }

            var9 = mk.l;
         }

         var9 |= -16777216;
      }

      bo.a(var0, var7, var8, var3, var3, var10005, var9);
      bo.M(var0, var7, var8, var3, var3, var3 / 2.0F, var4);
   }

   private static void W(GuiGraphicsExtractor var0, float var1, float var2, float var3, double var4, int var6) {
      float var8 = var1 - var3 / 2.0F;
      boolean var7 = com.larpclient.ab.j;
      float var9 = var2 - var3 / 2.0F;
      GuiGraphicsExtractor var10000 = var0;
      float var10001 = var8;
      if (!var7) {
         bo.g(var0, var8, var9, var3, var3, var3 / 2.0F, 1.5F, 1174405120, 1375731712);
         if (var4 > 0.01) {
            hm.B(var0, var8, var9, var3, var3, var3 / 2.0F, 5.0F, gb.n(var6, 0.45 * var4));
         }

         var10000 = var0;
         var10001 = var8;
      }

      bo.a(var10000, var10001, var9, var3, var3, var3 / 2.0F, -1);
   }

   private static void s(GuiGraphicsExtractor var0, int var1, int var2, double var3) {
      int var5 = 8 + (int)Math.round(var3);
      bo.a(var0, var1 - var5 / 2 - 1, var2 - var5 / 2 - 1, var5 + 2, var5 + 2, var5 / 2.0F + 1.0F, 855638016);
      bo.a(var0, var1 - var5 / 2, var2 - var5 / 2, var5, var5, var5 / 2.0F, -723722);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void s(GuiGraphicsExtractor var1, int var2, int var3) {
      int var28 = 0;
      int var48 = 0;
      float var49 = 0;
      int var46 = 0;
      int var51 = 0;
      int var52 = 0;
      int var53 = 0;
      int var55 = 0;
      boolean var4 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var4) {
         if (!this.y()) {
            return;
         }

         var10000 = this;
      }

      g5 var5 = g5.C(me.O(var10000.B, 1.0, 160));

      try {
         byte var6;
         label324: {
            var6 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
            if (!var4) {
               if (var6 != 0) {
                  hm.H(var1, this.l, this.D, this.q, this.d, mk.S, mk.h, 1.0);
                  if (!var4) {
                     break label324;
                  }
               }

               hm.D(var1, this.l, this.D, this.q, this.d);
            }

            hm.g(var1, this.l, this.D, this.q, this.d, mk.v, mk.h, 1.0);
         }

         var1.enableScissor(this.l, this.D, this.l + this.q, this.D + this.d);
         boolean var23 = false /* VF: Semaphore variable */;

         label446: {
            label445: {
               try {
                  label443: {
                     var23 = true;
                     com.larpclient.module.p var9 = this.L;
                     com.larpclient.module.p var45 = var9;
                     if (!var4) {
                        if (var9 instanceof com.larpclient.module.i var7) {
                           var10000 = this;
                           if (!var4) {
                              if (this.u != null) {
                                 this.u.render(var1, var2, var3);
                              }

                              var10000 = this;
                           }

                           int var29;
                           int var30;
                           var28 = var10000.D + this.w();
                           var29 = Math.min(this.N.size() - this.A, this.B());
                           var30 = this.r();
                           var51 = (this.N.isEmpty() ? 1 : 0);
                           label435:
                           if (!var4) {
                              if (var51 != 0) {
                                 var51 = this.B();
                                 if (var4) {
                                    break label435;
                                 }

                                 if (var51 > 0) {
                                    ri.N(var1, "No matching blocks", this.l + 8, var28 + 6, mk.D);
                                 }
                              }

                              var51 = 0;
                           }

                           int var31 = var51;

                           while (var31 < var29) {
                              String var32 = this.N.get(var31 + this.A);
                              int var34 = var28 + var31 * var30;
                              var52 = var2;
                              if (var4) {
                                 var23 = false;
                                 break label446;
                              }

                              byte var35;
                              byte var36;
                              var35 = (byte)(com.larpclient.DecompiledValues.byteValue(qo.T(var2, var3, this.l, var34, this.q, var30)));
                              var36 = (byte)(com.larpclient.DecompiledValues.byteValue(var7.b(var32)));
                              var53 = var35;
                              label424:
                              if (!var4) {
                                 label415:
                                 if (var35 == 0) {
                                    label461: {
                                       var10000 = this;
                                       if (!var4) {
                                          if (this.u == null) {
                                             break label461;
                                          }

                                          var10000 = this;
                                       }

                                       var53 = var10000.m;
                                       if (var4) {
                                          break label424;
                                       }

                                       if (var10000.m == var31 + this.A) {
                                          break label415;
                                       }
                                    }

                                    var53 = 0;
                                    break label424;
                                 }

                                 var53 = 1;
                              }

                              label408: {
                                 label462: {
                                    int var17 = var53;
                                    var55 = var6;
                                    label406:
                                    if (!var4) {
                                       if (var6 != 0) {
                                          var55 = var36;
                                          if (var4) {
                                             break label406;
                                          }

                                          if (var36 != 0) {
                                             hm.O(var1, this.l + 2, var34 + 1, this.q - 4, var30 - 2, mk.v, mk.j(this.l, var17 != 0 ? 1.3 : 1.0));
                                             if (!var4) {
                                                break label462;
                                             }
                                          }
                                       }

                                       var55 = var17;
                                    }

                                    label463: {
                                       if (!var4) {
                                          if (var55 != 0) {
                                             break label463;
                                          }

                                          var55 = var36;
                                       }

                                       if (var4) {
                                          break label408;
                                       }

                                       if (var55 == 0) {
                                          break label462;
                                       }
                                    }

                                    int var10001 = this.l + 2;
                                    int var10002 = var34 + 1;
                                    int var10003 = this.q - 4;
                                    int var10004 = var30 - 2;
                                    byte var10006 = var6;
                                    if (!var4) {
                                       var10006 = (byte)(var6 != 0 ? gb.n(mk.a, 0.08) : mk.N);
                                    }

                                    hm.O(var1, var10001, var10002, var10003, var10004, mk.v, var10006);
                                 }

                                 var55 = var7.previewSize();
                              }

                              int var18;
                              label384: {
                                 if (!var4) {
                                    if (var55 > 0) {
                                       var7.drawPreview(var1, var32, this.l + 5, var34 + 3, var30 - 6);
                                       var18 = var30 - 4;
                                       if (!var4) {
                                          break label384;
                                       }
                                    }

                                    var55 = d(var1, var7, var32, this.l + 8, var34 + 2);
                                 }

                                 var18 = var55;
                              }

                              String var57;
                              int var58;
                              int var59;
                              int var60;
                              var57 = ri.G(var7.getModeLabel(var32), this.q - 16 - var18);
                              var58 = this.l + 8 + var18;
                              var59 = var34;
                              var60 = (var30 - 8) / 2;
                              label377:
                              if (!var4) {
                                 var59 = var34 + var60;
                                 label374:
                                 if (var36 == 0) {
                                    var60 = var35;
                                    if (!var4) {
                                       if (var35 != 0) {
                                          break label374;
                                       }

                                       var60 = mk.D;
                                    }

                                    var60 = gb.o(var60, mk.a, 0.5);
                                    break label377;
                                 }

                                 var60 = mk.a;
                              }

                              ri.N(var1, var57, var58, var59, var60);
                              var31++;
                              if (var4) {
                                 break;
                              }
                           }

                           hm.R(var1, this.l + this.q - 3, var28, this.B() * var30, this.N.size() * var30, this.A * var30);
                           var23 = false;
                           break label443;
                        }

                        var9 = this.L;
                        if (var4) {
                           var23 = false;
                           break label445;
                        }

                        var45 = var9;
                     }

                     if (var45 instanceof com.larpclient.module.f) {
                        com.larpclient.module.f var8 = (com.larpclient.module.f)var9;
                        float[] var27 = Color.RGBtoHSB(var8.getValue() >> 16 & 0xFF, var8.getValue() >> 8 & 0xFF, var8.getValue() & 0xFF, null);
                        String[] var10 = new String[]{"H", "S", "V", "A"};
                        int var11 = Math.max(1, this.q - 28);
                        int var12 = 0;

                        while (true) {
                           if (var12 >= 4) {
                              var23 = false;
                              break;
                           }

                           int var13 = this.D + 6 + var12 * 18;
                           if (var4) {
                              var23 = false;
                              break label445;
                           }

                           ri.N(var1, var10[var12], this.l + 5, var13, mk.D);
                           byte var14 = 0;

                           label350: {
                              while (var14 < var11) {
                                 var46 = var14;
                                 if (var4) {
                                    break label350;
                                 }

                                 label346: {
                                    float var15 = (float)var14 / var11;
                                    int var47 = var12;
                                    if (!var4) {
                                       switch (var12) {
                                          case 0:
                                             var48 = gb.C(var15, 1.0F, 1.0F);
                                             break label346;
                                          case 1:
                                             var48 = gb.C(var27[0], var15, var27[2]);
                                             break label346;
                                          case 2:
                                             var48 = gb.C(var27[0], var27[1], var15);
                                             break label346;
                                          default:
                                             var47 = mk.xQ;
                                       }
                                    }

                                    var48 = gb.o(var47, var8.getValue() | 0xFF000000, var15);
                                 }

                                 int var16 = var48;
                                 qo.M(var1, this.l + 20 + var14, var13, Math.min(3, var11 - var14), 10, var16);
                                 var14 += 3;
                                 if (var4) {
                                    break;
                                 }
                              }

                              var46 = var12;
                           }

                           label357: {
                              if (!var4) {
                                 if (var46 < 3) {
                                    var49 = var27[var12];
                                    break label357;
                                 }

                                 var46 = var8.getValue() >>> 24;
                              }

                              var49 = var46 / 255.0F;
                           }

                           float var33 = var49;
                           qo.q(var1, this.l + 19 + (int)(var33 * var11), var13 - 1, 3, 12, mk.a);
                           var12++;
                           if (var4) {
                              var23 = false;
                              break;
                           }
                        }
                     } else {
                        var23 = false;
                     }
                  }
               } finally {
                  if (var23) {
                     var1.disableScissor();
                  }
               }

               var1.disableScissor();
            }

            var52 = var6;
         }

         if (var52 == 0) {
            bo.J(var1, this.l, this.D, this.q, this.d, mk.v, gb.b(mk.G, 1.5), gb.b(mk.I, 1.5));
         }
      } catch (Throwable var26) {
         if (!var4 && var5 != null) {
            try {
               var5.close();
            } catch (Throwable var24) {
               var26.addSuppressed(var24);
            }
         }

         throw var26;
      }

      g5 var56 = var5;
      if (!var4) {
         if (var5 == null) {
            return;
         }

         var56 = var5;
      }

      var56.close();
   }

   private static int d(GuiGraphicsExtractor var0, com.larpclient.module.i var1, String var2, int var3, int var4) {
      int var10000 = (com.larpclient.DecompiledValues.integer(com.larpclient.ab.j));
      int var6 = var1.drawModeIcon(var0, var2, var3, var4);
      boolean var5 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = var6;
      if (!var5) {
         if (var6 <= 0) {
            ItemStack var7 = var1.getModeIcon(var2);
            if (!var5) {
               if (var7.isEmpty()) {
                  return 0;
               }

               var0.item(var7, var3, var4);
            }

            return 18;
         }

         var10000 = var6;
      }

      return var10000;
   }

   public boolean l(double var1, double var3, int var5) {
      double var12 = 0;
      boolean var6 = com.larpclient.ab.j;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.w(var1, var3)));
      if (!var6) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = var5;
      }

      if (!var6) {
         if (var10000 == 0) {
            com.larpclient.module.p var8 = this.L;
            com.larpclient.module.p var10 = var8;
            if (!var6) {
               if (var8 instanceof com.larpclient.module.i var7) {
                  double var10001;
                  label63: {
                     if (this.u != null) {
                        var12 = var3;
                        var10001 = this.D + this.w();
                        if (var6) {
                           break label63;
                        }

                        if (var3 < var10001) {
                           this.u.click(var1, var3, var5);
                           return true;
                        }
                     }

                     var12 = var3 - this.D;
                     var10001 = this.w();
                  }

                  int var9 = (int)(var12 - var10001) / this.r();
                  if (var6) {
                     return com.larpclient.DecompiledValues.bool(var9);
                  }

                  if (var9 < 0) {
                     return true;
                  }

                  if (var6) {
                     return com.larpclient.DecompiledValues.bool(var9);
                  }

                  if (var9 >= this.B()) {
                     return true;
                  }

                  if (var6) {
                     return com.larpclient.DecompiledValues.bool(var9);
                  }

                  if (var9 + this.A >= this.N.size()) {
                     return true;
                  }

                  this.y(var7, this.N.get(var9 + this.A));
                  this.b();
                  bf.b(bf.z.x);
                  return true;
               }

               var10 = this.L;
            }

            boolean var11 = var10 instanceof com.larpclient.module.f;
            if (var6) {
               return var11;
            }

            if (var11) {
               this.Q = Math.clamp((int)(var3 - this.D - 6.0) / 18, 0, 3);
               this.F = true;
               this.drag(var1, var3);
            }

            return true;
         }

         var10000 = 1;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private void y(com.larpclient.module.i var1, String var2) {
      me.J(var1, var2);
   }

   public void V(double var1) {
      boolean var3 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var3) {
         if (!(this.L instanceof com.larpclient.module.i)) {
            return;
         }

         this.A -= (int)var1;
         var10000 = this;
      }

      var10000.t(this.I, this.g);
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      int var28 = 0;
      int var21 = 0;
      boolean var6 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var6) {
         if (!this.contains(var1, var3)) {
            return false;
         }

         var10000 = this;
      }

      label342:
      if (!var6) {
         var10000.G = true;
         if (var5 == 0) {
            var10000 = this;
            if (var6) {
               break label342;
            }

            if (this.M(var1, var3)) {
               var10000 = this;
               if (var6) {
                  break label342;
               }

               if (this.L instanceof com.larpclient.module.h var7) {
                  this.Y = false;
                  int var20 = var7.getValue();
                  if (!var6) {
                     if (var20 != -1) {
                        var7.g(-1);
                        bf.b(bf.z.x);
                     }

                     var20 = 1;
                  }

                  return com.larpclient.DecompiledValues.bool(var20);
               }
            }
         }

         var10000 = this;
      }

      var21 = (var10000.Y ? 1 : 0);
      label332:
      if (!var6) {
         label330:
         if (var10000.Y) {
            label347: {
               var21 = var5;
               if (!var6) {
                  if (var5 == 0) {
                     break label347;
                  }

                  var21 = var5;
               }

               if (var6) {
                  break label332;
               }

               if (var21 != 1) {
                  break label330;
               }
            }

            com.larpclient.module.p var15 = this.L;
            var21 = (var15 instanceof com.larpclient.module.h ? 1 : 0);
            if (var6) {
               break label332;
            }

            if (var21 != 0) {
               com.larpclient.module.h var12 = (com.larpclient.module.h)var15;
               var21 = (var12.K() ? 1 : 0);
               if (var6) {
                  break label332;
               }

               if (var21 != 0) {
                  long var36;
                  int var22 = (var36 = System.nanoTime() - this.V - 300000000L) == 0L ? 0 : (var36 < 0L ? -1 : 1);
                  if (!var6) {
                     if (var22 < 0) {
                        return true;
                     }

                     var12.g(q_.o(var5));
                     this.Y = false;
                     bf.b(bf.z.x);
                     var22 = 1;
                  }

                  return com.larpclient.DecompiledValues.bool(var22);
               }
            }
         }

         var21 = var5;
      }

      label312:
      if (!var6) {
         label310:
         if (var21 == 2) {
            var10000 = this;
            if (!var6) {
               if (this.N() == null) {
                  break label310;
               }

               var10000 = this;
            }

            var21 = (var10000.K ? 1 : 0);
            if (var6) {
               break label312;
            }

            if (!var10000.K) {
               this.M = false;
               this.T = false;
               this.Y = false;
               this.b();
               if (!var6) {
                  if (this.v != null) {
                     this.v.blur();
                  }

                  this.K = true;
                  bf.b(bf.z.x);
               }

               return true;
            }
         }

         var21 = var5;
      }

      if (!var6) {
         if (var21 == 1) {
            var10000 = this;
            if (!var6) {
               this.M = false;
               this.T = false;
               this.Y = false;
               this.K = false;
               if (this.v != null) {
                  this.v.blur();
               }

               var10000 = this;
            }

            label203: {
               com.larpclient.module.p var17 = var10000.L;
               com.larpclient.module.p var32 = var17;
               if (!var6) {
                  if (var17 instanceof com.larpclient.module.i var14) {
                     this.y(var14, var14.M());
                     if (!var6) {
                        break label203;
                     }
                  }

                  var32 = this.L;
               }

               var32.K();
            }

            label196: {
               var10000 = this;
               if (!var6) {
                  if (this.W() == null) {
                     break label196;
                  }

                  var10000 = this;
               }

               var10000.W().K();
            }

            bf.b(bf.z.x);
            return true;
         }

         var21 = var5;
      }

      label350: {
         if (!var6) {
            if (var21 != 0) {
               return false;
            }

            var10000 = this;
            if (var6) {
               break label350;
            }

            var21 = (this.K ? 1 : 0);
         }

         if (var21 != 0) {
            this.K = false;
            return true;
         }

         var10000 = this;
      }

      label370: {
         com.larpclient.module.p var10 = var10000.L;
         com.larpclient.module.p var25 = var10;
         if (!var6) {
            if (var10 instanceof com.larpclient.module.q var13) {
               var13.L();
               bf.b(var13.getValue() ? bf.z.H : bf.z.t);
               if (!var6) {
                  return true;
               }
            }

            var10000 = this;
            if (var6) {
               break label370;
            }

            var10 = this.L;
            var25 = var10;
         }

         if (var25 instanceof com.larpclient.module.z) {
            com.larpclient.module.z var16 = (com.larpclient.module.z)var10;
            var10000 = this;
            if (!var6) {
               if (this.W() != null) {
                  double var37;
                  int var45 = (var37 = var3 - (this.p + 22)) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
                  if (var6) {
                     return com.larpclient.DecompiledValues.bool(var45);
                  }

                  if (var45 >= 0) {
                     double var18 = this.I(var1);
                     double var38;
                     int var10001 = (var38 = Math.abs(var18 - var16.getValue()) - Math.abs(var18 - this.W().getValue())) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                     if (!var6) {
                        var10001 = var10001 > 0 ? 2 : 1;
                     }

                     this.k = var10001;
                     this.F = true;
                     this.drag(var1, var3);
                  }

                  return true;
               }

               var10000 = this;
            }

            label281: {
               label280: {
                  label356: {
                     var28 = (var10000.K() ? 1 : 0);
                     if (!var6) {
                        if (var28 != 0) {
                           double var39;
                           var28 = (var39 = var3 - (this.p + 24)) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                           if (var6) {
                              break label281;
                           }

                           if (var28 >= 0) {
                              break label280;
                           }

                           double var40;
                           var28 = (var40 = var1 - (this.D() - 4)) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                           if (var6) {
                              break label281;
                           }

                           if (var28 < 0) {
                              break label280;
                           }
                           break label356;
                        }

                        double var41;
                        var28 = (var41 = var1 - (this.D() - 4)) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                     }

                     if (var6) {
                        break label281;
                     }

                     if (var28 < 0) {
                        break label280;
                     }
                  }

                  this.U = var16.getEditValueAsString();
                  this.M = true;
                  this.E = true;
                  if (!var6) {
                     return true;
                  }
               }

               var28 = (this.K() ? 1 : 0);
            }

            label358: {
               if (!var6) {
                  if (var28 != 0) {
                     double var42;
                     int var44 = (var42 = var3 - (this.p + 22)) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                     if (var6) {
                        return com.larpclient.DecompiledValues.bool(var44);
                     }

                     if (var44 < 0) {
                        return true;
                     }
                     break label358;
                  }

                  double var43;
                  var28 = (var43 = var1 - (this.m$I() - 4)) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
               }

               if (var6) {
                  return (var28 != 0);
               }

               if (var28 < 0) {
                  return true;
               }
            }

            this.r$V();
            this.F = true;
            this.drag(var1, var3);
            if (!var6) {
               return true;
            }
         }

         var10000 = this;
      }

      label359: {
         com.larpclient.module.p var29 = var10000.L;
         if (!var6) {
            if (var10000.L instanceof com.larpclient.module.i var9) {
               boolean var34 = this.o;
               if (!var6) {
                  var34 = !this.o;
               }

               this.o = var34;
               bf.b(this.o ? bf.z.v : bf.z.O);
               if (!var6) {
                  if (this.u != null) {
                     this.u.h = "";
                     this.u.G = this.o;
                  }

                  this.N = var9.getVisibleModes();
                  this.m = Math.max(0, this.N.indexOf(var9.getValue()));
                  this.A = Math.max(0, this.m - 2);
                  this.t(this.I, this.g);
               }

               if (!var6) {
                  return true;
               }
            }

            var10000 = this;
            if (var6) {
               break label359;
            }

            var29 = this.L;
         }

         if (var29 instanceof com.larpclient.module.f) {
            boolean var35 = this.o;
            if (!var6) {
               var35 = !this.o;
            }

            this.o = var35;
            bf.b(this.o ? bf.z.v : bf.z.O);
            if (!var6) {
               return true;
            }
         }

         var10000 = this;
      }

      if (!var6) {
         if (var10000.L instanceof vp) {
            this.v.bounds(this.m(), this.p + 2, this.b());
            this.v.x = 20;
            this.v.h = this.N$String();
            this.T = true;
            this.v.click(this.m$I() + 2, this.p + 4, 0);
            this.v.j();
            if (!var6) {
               return true;
            }
         }

         var10000 = this;
      }

      boolean var46 = var10000.L instanceof com.larpclient.module.h;
      if (var6) {
         return var46;
      }

      if (var46) {
         this.Y = true;
         this.V = System.nanoTime();
         bf.b(bf.z.x);
      }

      return true;
   }

   @Override
   public void drag(double var1, double var3) {
      com.larpclient.module.z var15 = null;
      int var18 = 0;
      boolean var5 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var5) {
         if (!this.F) {
            return;
         }

         var10000 = this;
      }

      com.larpclient.module.p var7;
      label75: {
         label74: {
            label79: {
               if (!var5) {
                  if (var10000.W() != null) {
                     var10000 = this;
                     if (var5) {
                        break label74;
                     }

                     if (!this.Q(this.I(var1))) {
                        break label79;
                     }

                     bf.b(bf.z.Z);
                     if (!var5) {
                        break label79;
                     }
                  }

                  var10000 = this;
               }

               if (var5) {
                  break label74;
               }

               var7 = var10000.L;
               if (var7 instanceof com.larpclient.module.z var6) {
                  var15 = var6;
                  if (var5) {
                     break label75;
                  }

                  double var13 = var6.getValue();
                  var6.B((var1 - this.X()) / this.V());
                  if (var13 != var6.getValue()) {
                     bf.b(bf.z.Z);
                  }
               }
            }

            var10000 = this;
         }

         var7 = var10000.L;
         var15 = var7;
      }

      if (!var5) {
         if (!(var15 instanceof com.larpclient.module.f)) {
            return;
         }

         var15 = var7;
      }

      com.larpclient.module.f var12 = (com.larpclient.module.f)var15;
      double var14 = Math.clamp((var1 - this.l - 20.0) / Math.max(1, this.q - 28), 0.0, 1.0);
      int var9 = var12.getValue();
      float[] var10 = Color.RGBtoHSB(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, null);
      var10000 = this;
      if (!var5) {
         if (this.Q < 3) {
            var10[this.Q] = (float)var14;
         }

         var10000 = this;
      }

      label48: {
         int var17 = var10000.Q;
         if (!var5) {
            if (var10000.Q == 3) {
               var18 = (int)(var14 * 255.0);
               break label48;
            }

            var17 = var9;
         }

         var18 = var17 >>> 24;
      }

      int var11 = var18;
      var12.setValue(gb.C(var10[0], var10[1], var10[2]) & 16777215 | var11 << 24);
      if (var9 != var12.getValue()) {
         bf.b(bf.z.Z);
      }
   }

   private double I(double var1) {
      com.larpclient.module.z var3 = (com.larpclient.module.z)this.L;
      return var3.n() + Math.clamp((var1 - this.X()) / this.V(), 0.0, 1.0) * (var3.x() - var3.n());
   }

   private boolean Q(double var1) {


      boolean var3;
      com.larpclient.module.z var4;
      com.larpclient.module.z var5;
      double var6;
      double var8;
      label32: {
         label31: {
            var4 = (com.larpclient.module.z)this.L;
            var3 = com.larpclient.ab.j;
            var5 = this.W();
            var6 = var4.getValue();
            var8 = var5.getValue();
            if (!var3) {
               if (this.k != 1) {
                  break label31;
               }

               var4.Q(Math.min(var1, var5.getValue()));
            }

            if (!var3) {
               break label32;
            }
         }

         var5.Q(Math.max(var1, var4.getValue()));
      }

      double var10;
      int var10000 = (var10 = var6 - var4.getValue()) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      if (!var3) {
         if ((var10000 == 0)) {
            double var11;
            var10000 = (var11 = var8 - var5.getValue()) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
            if (var3) {
               return com.larpclient.DecompiledValues.bool(var10000);
            }

            if ((var10000 == 0)) {
               return false;
            }
         }

         var10000 = 1;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void r$V() {
      label22: {
         boolean var1 = com.larpclient.ab.j;
         ac var10000 = this;
         if (!var1) {
            if (!this.M) {
               return;
            }

            try {
               var10000 = this;
            } catch (IllegalArgumentException var4) {
               break label22;
            }
         }

         try {
            ((com.larpclient.module.z)var10000.L).setFromEditString(this.U);
         } catch (IllegalArgumentException var3) {
         }
      }

      this.M = false;
   }

   private void v() {
      boolean var1 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var1) {
         if (!this.T) {
            return;
         }

         var10000 = this;
      }

      com.larpclient.module.p var3 = var10000.L;
      com.larpclient.module.p var5 = var3;
      if (!var1) {
         if (!(var3 instanceof vp)) {
            return;
         }

         var5 = var3;
      }

      vp var2 = (vp)var5;
      if (!var1) {
         try {
            var2.I(this.v.h);
         } catch (IllegalArgumentException var4) {
         }

         this.T = false;
         this.v.blur();
      }
   }

   @Override
   public void release() {
      this.F = false;
   }

   @Override
   public void blur() {
      super.blur();
      this.Y = false;
      this.K = false;
      this.b();
      this.r$V();
      this.v();
   }

   public boolean A() {
      boolean var1 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var1) {
         if (!this.G) {
            return false;
         }

         var10000 = this;
      }

      if (var1) {
         return var10000.M;
      }

      if (var10000.M) {
         return true;
      }

      if (var1) {
         return this.T;
      }

      if (this.T) {
         return true;
      }

      if (var1) {
         return this.Y;
      }

      if (this.Y) {
         return true;
      }

      if (var1) {
         return this.K;
      }

      if (this.K) {
         return true;
      }

      var10000 = this;
      if (!var1) {
         if (!this.o) {
            return false;
         }

         var10000 = this;
      }

      return var10000.u != null;
   }

   @Override
   public boolean captureMouse(int var1) {
      ac var7 = null;
      boolean var2 = com.larpclient.ab.j;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.G));
      if (!var2) {
         label42:
         if (this.G) {
            var10000 = var1;
            if (!var2) {
               if (!q_.H(var1)) {
                  break label42;
               }

               var10000 = q_.o(var1);
            }

            int var3;
            var3 = var10000;
            var7 = this;
            label32:
            if (!var2) {
               if (this.Y) {
                  var7 = this;
                  if (var2) {
                     break label32;
                  }

                  if (this.L instanceof com.larpclient.module.h var4) {
                     var4.g(var3);
                     this.Y = false;
                     bf.b(bf.z.x);
                     return true;
                  }
               }

               var7 = this;
            }

            boolean var8 = var7.K;
            if (!var2) {
               if (var7.K) {
                  this.K = false;
                  this.e(var3);
                  return true;
               }

               var8 = false;
            }

            return var8;
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   @Override
   public boolean character(int var1) {
      String var7 = null;
      String var9 = null;
      boolean var2;
      ac var10000;
      var2 = com.larpclient.ab.j;
      var10000 = this;
      label114:
      if (!var2) {
         if (this.G) {
            var10000 = this;
            if (var2) {
               break label114;
            }

            if (this.T) {
               return this.v.character(var1);
            }
         }

         var10000 = this;
      }

      label107:
      if (!var2) {
         if (var10000.G) {
            var10000 = this;
            if (var2) {
               break label107;
            }

            if (this.o) {
               var10000 = this;
               if (var2) {
                  break label107;
               }

               if (this.u != null) {
                  return this.u.character(var1);
               }
            }
         }

         var10000 = this;
      }

      label97: {
         label117: {
            com.larpclient.module.p var5 = var10000.L;
            com.larpclient.module.p var6 = var5;
            if (!var2) {
               if (!(var5 instanceof com.larpclient.module.z)) {
                  break label117;
               }

               var6 = var5;
            }

            com.larpclient.module.z var4 = (com.larpclient.module.z)var6;
            var7 = var4.X();
            if (!var2) {
               if (var7 == 0) {
                  break label117;
               }

               var7 = "kKmMbBtT,$".indexOf(var1);
            }

            if (var2) {
               break label97;
            }

            if (var7 >= 0) {
               var7 = 1;
               break label97;
            }
         }

         var7 = 0;
      }

      int var3 = var7;
      boolean var8 = this.G;
      if (!var2) {
         if (this.G) {
            if (var2) {
               return this.M;
            }

            label64:
            if (this.M) {
               label120: {
                  var9 = "0123456789.-+eE".indexOf(var1);
                  label76:
                  if (!var2) {
                     if (var9 < 0) {
                        var9 = var3;
                        if (var2) {
                           break label76;
                        }

                        if (var3 == 0) {
                           break label64;
                        }
                     }

                     var10000 = this;
                     if (var2) {
                        break label120;
                     }

                     var9 = this.E;
                  }

                  if (var9 != 0) {
                     this.U = "";
                     this.E = false;
                  }

                  var10000 = this;
               }

               int var11 = var10000.U.length();
               if (!var2) {
                  if (var11 < 24) {
                     this.U = this.U + (char)var1;
                     bf.b(bf.z.C);
                  }

                  var11 = 1;
               }

               return com.larpclient.DecompiledValues.bool(var11);
            }
         }

         var8 = false;
      }

      return var8;
   }

   @Override
   public boolean key(int var1) {
      int var15 = 0;
      com.larpclient.module.i var20 = null;
      int var21 = 0;
      com.larpclient.module.p var22 = null;
      int var24 = 0;
      int var25 = 0;
      ac var26 = null;
      Double var27 = null;
      com.larpclient.module.z var8 = null;
      com.larpclient.module.z var9 = null;
      boolean var2 = com.larpclient.ab.j;
      ac var10000 = this;
      if (!var2) {
         if (!this.G) {
            return false;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.T) {
            int var32 = var1;
            if (!var2) {
               if (var1 == 256) {
                  this.T = false;
                  this.v.blur();
                  return true;
               }

               var32 = var1;
            }

            if (!var2) {
               label234:
               if (var32 != 257) {
                  int var33 = var1;
                  if (!var2) {
                     if (var1 == 335) {
                        break label234;
                     }

                     var33 = (com.larpclient.DecompiledValues.integer(this.v.key(var1)));
                  }

                  return com.larpclient.DecompiledValues.bool(var33);
               }

               this.v();
               var32 = 1;
            }

            return com.larpclient.DecompiledValues.bool(var32);
         }

         var10000 = this;
      }

      label449:
      if (!var2) {
         if (var10000.Y) {
            var10000 = this;
            if (var2) {
               break label449;
            }

            if (this.L instanceof com.larpclient.module.h var3) {
               int var10001;
               var10001 = var1;
               label250:
               if (!var2) {
                  if (var1 != 256) {
                     var10001 = var1;
                     if (var2) {
                        break label250;
                     }

                     if (var1 != 261) {
                        var10001 = var1;
                        break label250;
                     }
                  }

                  var10001 = -1;
               }

               var3.g(var10001);
               this.Y = false;
               return true;
            }
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.K) {
            int var39;
            var10000 = this;
            var39 = 0;
            label259:
            if (!var2) {
               this.K = false;
               var10000 = this;
               if (var1 != 256) {
                  var39 = var1;
                  if (var2) {
                     break label259;
                  }

                  if (var1 != 261) {
                     var39 = var1;
                     break label259;
                  }
               }

               var39 = -1;
            }

            var10000.e(var39);
            return true;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.M) {
            int var30 = var1;
            if (!var2) {
               if (var1 == 256) {
                  this.M = false;
                  if (!var2) {
                     return true;
                  }
               }

               var30 = var1;
            }

            if (!var2) {
               if (var30 == 257) {
                  this.r$V();
                  if (!var2) {
                     return true;
                  }
               }

               var30 = var1;
            }

            if (var2) {
               return com.larpclient.DecompiledValues.bool(var30);
            }

            if (var30 == 259) {
               String var38;
               label276: {
                  label457: {
                     ac var37 = this;
                     if (!var2) {
                        if (this.E) {
                           break label457;
                        }

                        var37 = this;
                     }

                     if (!var2) {
                        if (var37.U.isEmpty()) {
                           break label457;
                        }

                        var37 = this;
                     }

                     var38 = var37.U.substring(0, this.U.length() - 1);
                     break label276;
                  }

                  var38 = "";
               }

               this.U = var38;
               this.E = false;
            }

            return true;
         }

         var10000 = this;
      }

      label441: {
         label458: {
            label459: {
               if (!var2) {
                  if (var10000.o) {
                     var15 = var1;
                     if (var2) {
                        break label459;
                     }

                     if (var1 == 256) {
                        this.b();
                        return true;
                     }
                  }

                  var10000 = this;
               }

               if (var2) {
                  break label458;
               }

               var15 = (var10000.o ? 1 : 0);
            }

            if (var15 != 0) {
               var10000 = this;
               if (var2) {
                  break label458;
               }

               if (this.u != null) {
                  var16 = this.L;
                  if (var2) {
                     break label441;
                  }

                  if (this.L instanceof com.larpclient.module.i var6) {
                     label499: {
                        int var17 = var1;
                        if (!var2) {
                           if (var1 == 264) {
                              break label499;
                           }

                           var17 = var1;
                        }

                        if (!var2) {
                           if (var17 == 265) {
                              break label499;
                           }

                           var17 = var1;
                        }

                        if (!var2) {
                           if (var17 != 257) {
                              if (var2) {
                                 return com.larpclient.DecompiledValues.bool(var1);
                              }

                              if (var1 != 335) {
                                 return this.u.key(var1);
                              }
                           }

                           var17 = (com.larpclient.DecompiledValues.integer(this.N.isEmpty()));
                        }

                        if (!var2) {
                           if (var17 == 0) {
                              this.y(var6, this.N.get(this.m));
                              this.b();
                              bf.b(bf.z.x);
                           }

                           var17 = 1;
                        }

                        return com.larpclient.DecompiledValues.bool(var17);
                     }

                     int var10002 = var1;
                     if (!var2) {
                        var10002 = var1 == 264 ? 1 : -1;
                     }

                     label307: {
                        label463: {
                           this.m = Math.clamp(this.m + var10002, 0, Math.max(0, this.N.size() - 1));
                           var10000 = this;
                           if (!var2) {
                              if (this.m < this.A) {
                                 this.A = this.m;
                                 if (!var2) {
                                    break label463;
                                 }
                              }

                              var10000 = this;
                           }

                           if (var2) {
                              break label307;
                           }

                           if (var10000.m >= this.A + Math.max(1, this.B())) {
                              this.A = this.m - Math.max(1, this.B()) + 1;
                           }
                        }

                        var10000 = this;
                     }

                     var10000.t(this.I, this.g);
                     return true;
                  }
               }
            }

            var10000 = this;
         }

         var16 = var10000.L;
      }

      com.larpclient.module.p var7;
      label464: {
         label465: {
            com.larpclient.module.p var11;
            label417: {
               label416: {
                  label466: {
                     label414: {
                        label413: {
                           var11 = var16;
                           if (!var2) {
                              if (var11 instanceof com.larpclient.module.i) {
                                 var20 = (com.larpclient.module.i)var11;
                                 if (var2) {
                                    break label413;
                                 }

                                 var7 = var20;
                                 if (this.o) {
                                    var21 = var1;
                                    if (!var2) {
                                       if (var1 == 264) {
                                          break label464;
                                       }

                                       var21 = var1;
                                    }

                                    if (var2) {
                                       break label414;
                                    }

                                    if (var21 == 265) {
                                       break label464;
                                    }
                                 }
                              }

                              var22 = this.L;
                              if (var2) {
                                 break label466;
                              }

                              var11 = this.L;
                           }

                           var20 = var11;
                        }

                        var21 = (var20 instanceof com.larpclient.module.z ? 1 : 0);
                     }

                     label469: {
                        label487: {
                           if (var21 != 0) {
                              var8 = (com.larpclient.module.z)var11;
                              if (var2) {
                                 break label469;
                              }

                              label394:
                              if (this.W() != null) {
                                 var24 = var1;
                                 if (var2) {
                                    break label487;
                                 }

                                 if (var1 != 262) {
                                    var25 = var1;
                                    if (var2) {
                                       break label417;
                                    }

                                    if (var1 != 263) {
                                       break label394;
                                    }
                                 }

                                 var26 = this;
                                 if (var2) {
                                    break label416;
                                 }

                                 var24 = this.k;
                                 break label487;
                              }
                           }

                           var11 = this.L;
                           break label469;
                        }

                        if (var24 == 1) {
                           var27 = var8.getValue();
                           break label465;
                        }

                        var26 = this.W().getValue();
                        break label416;
                     }

                     var22 = var11;
                  }

                  var25 = (var22 instanceof com.larpclient.module.z ? 1 : 0);
                  break label417;
               }

               var27 = (Double)var26;
               break label465;
            }

            label500: {
               label362:
               if (!var2) {
                  if (var25 != 0) {
                     var9 = (com.larpclient.module.z)var11;
                     var25 = var1;
                     if (!var2) {
                        if (var1 == 262) {
                           break label500;
                        }

                        var25 = var1;
                     }

                     if (var2) {
                        break label362;
                     }

                     if (var25 == 263) {
                        break label500;
                     }
                  }

                  var25 = var1;
               }

               label475: {
                  if (!var2) {
                     if (var25 == 257) {
                        break label475;
                     }

                     var25 = var1;
                  }

                  if (var2) {
                     return (var25 != 0);
                  }

                  if (var25 != 32) {
                     return false;
                  }
               }

               ac var35 = this;
               if (!var2) {
                  if (this.f) {
                     return this.click(this.H + this.y / 2.0, this.p + 2, 0);
                  }

                  var35 = this;
               }

               return this.click(var35.H + 2, this.p + 2, 0);
            }

            double var14 = var9.getValue();
            int var41 = var1;
            if (!var2) {
               var41 = var1 == 262 ? 1 : -1;
            }

            var9.Q(var14 + var41 * var9.e());
            double var42;
            int var29 = (var42 = var14 - var9.getValue()) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
            if (!var2) {
               if (com.larpclient.DecompiledValues.bool(var29)) {
                  bf.b(bf.z.Z);
               }

               var29 = 1;
            }

            return com.larpclient.DecompiledValues.bool(var29);
         }

         double var13 = var27;
         int var40 = var1;
         if (!var2) {
            var40 = var1 == 262 ? 1 : -1;
         }

         boolean var28 = this.Q(var13 + var40 * var8.e());
         if (!var2) {
            if (var28) {
               bf.b(bf.z.Z);
            }

            var28 = true;
         }

         return var28;
      }

      List var12 = var7.getVisibleModes();
      int var23 = var12.indexOf(var7.getValue());
      int var34 = var1;
      if (!var2) {
         var34 = var1 == 264 ? 1 : -1;
      }

      int var5 = Math.clamp(var23 + var34, 0, var12.size() - 1);
      this.y(var7, (String)var12.get(var5));
      this.A = Math.max(0, var5 - 2);
      this.t(this.I, this.g);
      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
