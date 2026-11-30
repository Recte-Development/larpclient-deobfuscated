package com.larpclient;

import com.larpclient.module.wm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class a7 {
   static final String y = "Click a hat to wear it. You can wear several at once.";
   private static final int h = 104;
   private static final int H = 156;
   private static final int A = 236;
   private static final float M = -24.0F;
   private static final float Y = 0.9F;
   final wm u;
   final a7.r L;
   private final List<a7.l> q;
   private static  kv k;
   private final Runnable n;
   private com.larpclient.module.p<?> p;
   private float U;
   private boolean F;
   private int x;
   private boolean D;
   private static  String[] a;
   private static  String[] b;

   a7(wm var1, Runnable var2) {
      boolean var10000 = mz.Y;
      this.L = new a7.r();
      this.q = new ArrayList<>();
      this.U = -24.0F;
      boolean var3 = var10000;
      this.x = -1;
      this.u = var1;
      this.n = var2;
      Iterator var4 = var1.A().iterator();

      while (true) {
         if (var4.hasNext()) {
            com.larpclient.module.p var5 = (com.larpclient.module.p)var4.next();
            if (var3) {
               break;
            }

            this.q.add(new a7.l(var5));
            if (!var3) {
               continue;
            }
         }

         this.p = var1.A().stream().filter(a7::v).findFirst().orElse(var1.A().getFirst());
         break;
      }
   }

   static boolean v(com.larpclient.module.p<?> var0) {
      return Boolean.TRUE.equals(var0.getValue());
   }

   List<a7.l> P() {
      return this.q;
   }

   com.larpclient.module.p<?> f() {
      return this.p;
   }

   static int C(int var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      int var2 = Math.clamp(Math.round(var0 * 0.3F), 104, 156);
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = var0 - var2;
      if (!var1) {
         var10000 = var10000 - 10 >= 236 ? var2 : 0;
      }

      return var10000;
   }

   private void f(com.larpclient.module.p<?> var1) {
      if (var1 != this.p) {
         this.p = var1;
         gw.a("Hats", "Catalog shows {} settings", var1.P());
         this.n.run();
      }
   }

   private void i(com.larpclient.module.p<?> var1) {
      com.larpclient.module.q var3 = (com.larpclient.module.q)var1;
      boolean var2 = mz.Y;
      var3.L();
      bf.b(var3.getValue() ? bf.z.H : bf.z.t);
      String var10000 = "Hats";
      String var10001 = "{} {} from the catalog";
      Object[] var10002 = new Object[2];
      Object[] var10003 = var10002;
      byte var10004 = 0;
      String var10005 = var3.P();
      if (!var2) {
         var10002[0] = var10005;
         var10003 = var10002;
         var10004 = 1;
         var10005 = var3.getValue() ? "worn" : "taken off";
      }

      var10003[var10004] = var10005;
      gw.a(var10000, var10001, var10002);
   }

   void i(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      boolean var6 = mz.Y;
      if (!(g5.F() < 0.6)) {
         ArrayList var7 = new ArrayList(this.q.size());
         int var8 = 0;

         int var11;
         label97: {
            while (true) {
               if (var8 < this.q.size()) {
                  a7.l var9 = this.q.get(var8);
                  if (!var6) {
                     if (var6) {
                        break;
                     }

                     label86:
                     if (var9.C) {
                        var11 = var9.p;
                        int var10001 = var9.x;
                        if (!var6) {
                           if (var9.p + var9.x <= var3) {
                              break label86;
                           }

                           var11 = var9.p;
                           if (var6) {
                              break label86;
                           }

                           var10001 = var5;
                        }

                        if (var11 < var10001) {
                           var7.add(new gy(var8, var9.H + 4, var9.p + 4, var9.y - 8, var9.c(), var9.s(), this.u.e(var9.h)));
                        }
                     }

                     var8++;
                  }

                  if (!var6) {
                     continue;
                  }
               }

               List var12;
               int var10005;
               int var10006;
               int var10007;
               int var10008;
               float var10009;
               label68: {
                  var10005 = this.L.H;
                  var10006 = this.L.p;
                  var10007 = this.L.y;
                  var10008 = this.L.x;
                  var10009 = this.U;
                  a7 var10010 = this;
                  if (!var6) {
                     if (!this.L.C) {
                        var12 = List.of();
                        break label68;
                     }

                     var10010 = this;
                  }

                  var12 = var10010.u.s();
               }

               var11 = (com.larpclient.DecompiledValues.integer(mz.X(var1, var2, var3, var4, var5, var10005, var10006, var10007, var10008, var10009, var12, var7)));
               if (var6) {
                  break label97;
               }

               var8 = var11;
               break;
            }

            if (var8 == 0) {
               var11 = (com.larpclient.DecompiledValues.integer(this.F));
               if (var6) {
                  break label97;
               }

               if (!this.F) {
                  this.F = true;
                  gw.b("Hats", "Catalog picture unavailable; showing the account face and hat names");
               }
            }

            var11 = var8;
         }

         if (!var6) {
            if (var11 != 0) {
               return;
            }

            var11 = (com.larpclient.DecompiledValues.integer(this.L.C));
         }

         if (!var6) {
            if (var11 == 0) {
               return;
            }

            var11 = Math.min(48, this.L.y / 2);
         }

         int var10 = var11;
         k.S(var1, this.L.H + (this.L.y - var10) / 2, this.L.p + this.L.x / 3, var10);
      }
   }

   private boolean h(int var1) {
      boolean var2 = mz.Y;
      int var10000 = var1;
      if (!var2) {
         if (var1 != this.x) {
            this.x = var1;
            this.D = this.q.stream().allMatch(var1x -> {
               boolean var2x = mz.Y;
               int var10000x = ri.p(var1x.h.getDisplayName(), ri.r.x);
               if (!var2x) {
                  var10000x = var10000x <= var1 ? 1 : 0;
               }

               return com.larpclient.DecompiledValues.bool(var10000x);
            });
         }

         var10000 = (com.larpclient.DecompiledValues.integer(this.D));
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   final class l extends ab implements pz.u {
      private static final int b = 24;
      private static final int U = 80;
      private static final int r = 3;
      final com.larpclient.module.p<?> h;
      private final sk s = new sk(0.0);
      private final sk L = new sk(0.0);
      private final sk V = new sk(0.0);
      private final sk R = new sk(0.0);
      private boolean Q;
      private long o;
      private float g;
      private static  String[] a;
      private static  String[] c;

      l(com.larpclient.module.p<?> var2) {
         this.h = var2;
         this.x = 90;
      }

      float s() {
         return this.g;
      }

      int c() {
         return Math.max(1, this.x - 24 - 4);
      }

      @Override
      public int tileColumns(int var1) {
         return Math.clamp((var1 + 6) / 86, 1, 3);
      }

      @Override
      public int tileHeight(int var1) {
         return Math.round(var1 * 0.66F) + 24;
      }

      private boolean t(double var1, double var3) {
         boolean var5 = mz.Y;
         double var10000 = var1;
         int var10001 = this.H + this.y;
         if (!var5) {
            if (!(var1 >= var10001 - 36)) {
               return false;
            }

            var10000 = var3;
            var10001 = this.p + this.x - 24;
         }

         double var7;
         int var6 = (var7 = var10000 - var10001) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
         return (boolean)(var5 ? (var6 != 0) : var6 >= 0);
      }

      @Override
      public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      byte var27 = 0;
      double var29 = 0;
         boolean var4 = mz.Y;
         a7.l var10000 = this;
         if (!var4) {
            if (!this.C) {
               return;
            }

            var10000 = this;
         }

         if (!var4) {
            if (!var10000.Q) {
               this.L.r(a7.v(this.h) ? 1.0 : 0.0);
               this.V.r(this.h == a7.this.p ? 1.0 : 0.0);
               this.Q = true;
            }

            var10000 = this;
         }

         double var33;
         label316: {
            label323: {
               a7.l var10001 = this;
               if (!var4) {
                  if (this.contains(var2, var3)) {
                     break label323;
                  }

                  var10001 = this;
               }

               label313: {
                  if (!var4) {
                     if (!var10001.G) {
                        break label313;
                     }

                     var10001 = this;
                  }

                  if (var10001.S) {
                     break label323;
                  }
               }

               var33 = 0.0;
               break label316;
            }

            var33 = 1.0;
         }

         double var5;
         double var7;
         double var9;
         double var11;
         mk.v var13;
         b0 var14;
         int var15;
         int var16;
         byte var17;
         var5 = var10000.s.L(var33, 160);
         var7 = this.L.L(a7.v(this.h) ? 1.0 : 0.0, 180);
         var9 = this.V.L(this.h == a7.this.p ? 1.0 : 0.0, 180);
         var11 = this.R.L(System.nanoTime() < this.o ? 1.0 : 0.0, 100);
         var13 = mk.a();
         var14 = b0.at(var7, var5, mk.T(this.H));
         var15 = var14.accent();
         var16 = mk.n;
         var17 = (byte)(com.larpclient.DecompiledValues.byteValue(var13.enabled().equals("Glow")));
         var27 = var17;
         label300:
         if (!var4) {
            if (var17 == 0) {
               var27 = (byte)(var13.enabled().equals("Tint") ? 1 : 0);
               if (var4) {
                  break label300;
               }

               if (var27 == 0) {
                  var27 = 0;
                  break label300;
               }
            }

            var27 = 1;
         }

         byte var18 = var27;
         this.g = var13.hoverLift() ? (float)var5 : 0.0F;
         var1.pose().pushMatrix();

         try {
            var1.pose().translate(0.0F, -this.g);
            int var28 = var17;
            if (!var4) {
               label287: {
                  if (var17 != 0) {
                     var29 = var7;
                     if (var4) {
                        break label287;
                     }

                     if (var7 > 0.01) {
                        hm.B(var1, this.H, this.p, this.y, this.x, var16, 9.0F, gb.n(var15, 0.14 * var7));
                     }
                  }

                  var29 = var5;
               }

               double var35;
               var28 = (var35 = var29 - 0.001) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
            }

            if (!var4) {
               if (var28 > 0) {
                  hm.O(var1, this.H, this.p, this.y, this.x, var16, gb.n(mk.a, 0.035 * var5));
               }

               var28 = var18;
            }

            label277:
            if (!var4) {
               if (var28 != 0) {
                  double var36;
                  var28 = (var36 = var7 - 0.01) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
                  if (var4) {
                     break label277;
                  }

                  if (var28 > 0) {
                     bo.j(var1, this.H, this.p, this.y * 0.7F, this.x, var16, gb.n(var15, (var17 != 0 ? 0.15 : 0.22) * var7), gb.n(var15, 0.0));
                  }
               }

               var28 = (com.larpclient.DecompiledValues.integer(var13.card().equals("Flat")));
            }

            if (!var4) {
               if (var28 == 0) {
                  double var19 = (var13.card().equals("Outline") ? 0.85 : 0.55) + 0.25 * var5;
                  int var30 = gb.n(mk.j, var19);
                  int var34 = var15;
                  double var10002 = 0.55;
                  if (!var4) {
                     var34 = gb.n(var15, 0.55);
                     var10002 = var18 != 0 ? 0.8 * var7 : 0.0;
                  }

                  int var21 = gb.o(var30, var34, var10002);
                  bo.J(var1, this.H, this.p, this.y, this.x, var16, var21, var21);
               }

               double var37;
               var28 = (var37 = var9 - 0.001) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
            }

            if (!var4) {
               if (var28 > 0) {
                  hm.O(var1, this.H, this.p, this.y, this.x, var16, gb.n(mk.a, 0.045 * var9));
                  bo.J(var1, this.H, this.p, this.y, this.x, var16, gb.n(var15, 0.28 * var9), gb.n(var15, 0.18 * var9));
                  hm.g(var1, this.H, this.p, this.y, this.x, var16, gb.n(var15, var9));
               }

               var28 = this.p + this.x - 24;
            }

            int var25 = var28;
            int var20 = gb.o(gb.o(var14.subtitle(), var14.title(), 0.75 + 0.25 * var5), var14.title(), var7);
            if (!var4) {
               if (var13.enabled().equals("Text")) {
                  var20 = gb.o(var20, var15, var7);
               }

               D(var1, this.h.getDisplayName(), this.H + 8, var25, Math.max(1, this.y - 8 - 34), var20, a7.this.h(Math.max(1, this.y - 8 - 34)));
               hm.f(var1, this.H + this.y - 30, var25 + 5, var7, var15, var14.light());
            }

            label329: {
               double var38;
               int var31 = (var38 = var11 - 0.001) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
               if (!var4) {
                  if (var31 > 0) {
                     hm.O(var1, this.H, this.p, this.y, this.x, var16, gb.n(mk.a, var11 * 0.07));
                  }

                  var10000 = this;
                  if (var4) {
                     break label329;
                  }

                  var31 = (com.larpclient.DecompiledValues.integer(this.G));
               }

               if (var31 == 0) {
                  return;
               }

               var10000 = this;
            }

            if (var10000.S) {
               hm.B(var1, this.H, this.p, this.y, this.x, var16);
            }
         } finally {
            var1.pose().popMatrix();
         }
      }

      private static void D(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, int var5, boolean var6) {
         boolean var7 = mz.Y;
         ri.r var8 = ri.r.x;
         if (!var7) {
            if (!var6) {
               ri.r var9 = ri.r.S;
               ArrayList<String> var10 = new ArrayList<>();
               Iterator var11 = pz.v(var1, var4, var1x -> ri.p(var1x.strip(), var9)).iterator();

               int var10000;
               label38: {
                  while (true) {
                     if (var11.hasNext()) {
                        String var12 = (String)var11.next();
                        if (var7) {
                           break;
                        }

                        var10.add(var12.strip());
                        if (!var7) {
                           continue;
                        }
                     }

                     var10000 = var10.size();
                     if (var7) {
                        break label38;
                     }

                     if (var10000 > 2) {
                        var10 = new ArrayList<>(List.of(var10.get(0), String.join(" ", var10.subList(1, var10.size()))));
                     }
                     break;
                  }

                  var10000 = var9.p() + 1;
               }

               int var15 = var10000;
               int var16 = var3 + (24 - var10.size() * var15) / 2 + 1;

               for (String var14 : var10) {
                  ri.W(var0, ri.m(var14, var4, var9), var2, var16, var5, var9);
                  var16 += var15;
                  if (var7) {
                     break;
                  }
               }

               return;
            }

            ri.W(var0, var1, var2, var3 + (24 - var8.p()) / 2, var5, var8);
         }
      }

      @Override
      public boolean click(double var1, double var3, int var5) {
      l var8 = null;
         boolean var6 = mz.Y;
         int var10000 = var5;
         if (!var6) {
            label22:
            if (var5 == 0) {
               label41: {
                  a7.l var7 = this;
                  double var10001 = var1;
                  if (!var6) {
                     if (!this.contains(var1, var3)) {
                        break label22;
                     }

                     var8 = this;
                     if (var6) {
                        break label41;
                     }

                     this.o = System.nanoTime() + 110000000L;
                     var7 = this;
                     var10001 = var1;
                  }

                  if (var7.t(var10001, var3)) {
                     a7.this.i(this.h);
                     if (!var6) {
                        return true;
                     }
                  }

                  var8 = this;
               }

               var8.L();
               return true;
            }

            var10000 = 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      @Override
      public boolean key(int var1) {
         boolean var2 = mz.Y;
         int var10000 = (com.larpclient.DecompiledValues.integer(this.G));
         if (!var2) {
            label36:
            if (this.G) {
               var10000 = (com.larpclient.DecompiledValues.integer(this.C));
               if (!var2) {
                  if (!this.C) {
                     break label36;
                  }

                  var10000 = var1;
               }

               if (!var2) {
                  if (var10000 == 32) {
                     this.o = System.nanoTime() + 110000000L;
                     a7.this.i(this.h);
                     return true;
                  }

                  var10000 = var1;
               }

               if (!var2) {
                  if (var10000 == 257) {
                     this.o = System.nanoTime() + 110000000L;
                     this.L();
                     return true;
                  }

                  var10000 = 0;
               }

               return com.larpclient.DecompiledValues.bool(var10000);
            }

            var10000 = 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      private void L() {
         label17: {
            label16: {
               boolean var1 = mz.Y;
               a7.l var10000 = this;
               if (!var1) {
                  if (a7.v(this.h)) {
                     break label16;
                  }

                  var10000 = this;
               }

               a7.this.i(this.h);
               if (!var1) {
                  break label17;
               }
            }

            bf.b(bf.z.x);
         }

         a7.this.f(this.h);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   final class r extends ab {
      private double f;
      private boolean z;
      private static  String a;

      r() {
         this.x = 0;
      }

      void p(int var1, int var2, int var3, int var4) {
         a7.r var6;
         int var10001;
         label22: {
            label24: {
               boolean var10000 = mz.Y;
               this.bounds(var1, var2, var3);
               boolean var5 = var10000;
               var6 = this;
               var10001 = var4;
               if (!var5) {
                  this.x = var4;
                  var6 = this;
                  if (var3 <= 0) {
                     break label24;
                  }

                  var10001 = var4;
               }

               if (var5) {
                  break label22;
               }

               if (var10001 > 0) {
                  var10001 = 1;
                  break label22;
               }
            }

            var10001 = 0;
         }

         var6.C = com.larpclient.DecompiledValues.bool(var10001);
      }

      @Override
      public void render(GuiGraphicsExtractor var1, int var2, int var3) {
         boolean var4 = mz.Y;
         if (this.C) {
            hm.O(var1, this.H, this.p, this.y, this.x, mk.n, b0.at(0.0, 0.0, mk.T(this.H)).background());
            bo.J(var1, this.H, this.p, this.y, this.x, mk.n, gb.n(mk.j, 0.55), gb.n(mk.j, 0.55));
            ri.r var5 = ri.r.d;
            String var6 = ri.m(a, Math.max(1, this.y - 12), var5);
            ri.W(var1, var6, this.H + (this.y - ri.p(var6, var5)) / 2, this.p + this.x - 8 - var5.p(), mk.d, var5);
            a7.r var10000 = this;
            if (!var4) {
               if (!this.G) {
                  return;
               }

               var10000 = this;
            }

            if (var10000.S) {
               hm.B(var1, this.H, this.p, this.y, this.x, mk.n);
            }
         }
      }

      @Override
      public boolean click(double var1, double var3, int var5) {
         boolean var6 = mz.Y;
         int var10000 = var5;
         if (!var6) {
            label20:
            if (var5 == 0) {
               a7.r var7 = this;
               if (!var6) {
                  if (!this.contains(var1, var3)) {
                     break label20;
                  }

                  this.z = true;
                  var7 = this;
               }

               var7.f = var1;
               return true;
            }

            var10000 = 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      @Override
      public void drag(double var1, double var3) {
         boolean var5 = mz.Y;
         a7.r var10000 = this;
         if (!var5) {
            if (!this.z) {
               return;
            }

            a7.this.U = (float)((a7.this.U + (var1 - this.f) * 0.9F) % 360.0);
            var10000 = this;
         }

         var10000.f = var1;
      }

      @Override
      public void release() {
         this.z = false;
      }

      @Override
      public boolean key(int var1) {
         boolean var2 = mz.Y;
         int var10000 = (com.larpclient.DecompiledValues.integer(this.G));
         if (!var2) {
            label29:
            if (this.G) {
               label42: {
                  var10000 = var1;
                  if (!var2) {
                     if (var1 == 262) {
                        break label42;
                     }

                     var10000 = var1;
                  }

                  if (var2) {
                     return com.larpclient.DecompiledValues.bool(var10000);
                  }

                  if (var10000 != 263) {
                     break label29;
                  }
               }

               int var10002 = var1;
               if (!var2) {
                  var10002 = var1 == 262 ? 15 : -15;
               }

               a7.this.U = (a7.this.U + var10002) % 360.0F;
               return true;
            }

            var10000 = 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
