package com.larpclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.resources.Identifier;

public final class pm extends pa {
   private static  List<String> T;
   private final Screen l;
   private q9 H;
   private q9.q j;
   private q9.k x = q9.k.g;
   private final List<pm.r> I = new ArrayList<>();
   private final List<pm.r> C = new ArrayList<>();
   private final List<ab> r = new ArrayList<>();
   private final Set<ab> A = Collections.newSetFromMap(new IdentityHashMap<>());
   private final sk w = new sk(1.0);
   private final Map<com.larpclient.module.p<?>, Object> F = new IdentityHashMap<>();
   private a_ t;
   private pm.r L;
   private pm.r v;
   private pm.r i;
   private pm.r n;
   private com.larpclient.module.z W;
   private com.larpclient.module.z X;
   private com.larpclient.module.z U;
   private com.larpclient.module.i g;
   private com.larpclient.module.q z;
   private com.larpclient.module.q Q;
   private boolean q = true;
   private boolean P;
   private boolean E;
   private boolean J;
   private boolean d = true;
   private boolean b;
   private boolean u;
   private boolean y = true;
   private double m;
   private double R;
   private int o;
   private int Z;
   private int D = -1;
   private int p = -1;
   private static boolean c;
   private String f = "";
   private Object K;
   private static  String[] a;
   private static  String[] e;

   public pm(Screen var1) {
      super(a(-4086, -29944));
      this.l = var1;
   }

   public void M(ho.g var1) {
      this.z(var1);
   }

   public boolean i() {
      return this.E;
   }

   private boolean r(ho.g var1) {
      return gu.s(var1.k);
   }

   protected void init() {
      label15: {
         boolean var1 = mz.Y;
         pm var10000 = this;
         if (!var1) {
            if (this.H == null) {
               com.larpclient.module.m var2 = gu.A();
               List var3 = Stream.of(var2.A(a(-4033, 13999)), var2.A(a(-4038, -16870)), var2.A(a(-4037, -9059)), var2.A(a(-4096, -5007)))
                  .filter(Objects::nonNull)
                  .toList();
               this.H = new q9(gu::n, this::r, var3);
               this.K = this.minecraft.level;
               this.b = c;
               gw.C(a(-4058, 32463), a(-4040, -28058), this.width, this.height, gu.n());
               if (!var1) {
                  break label15;
               }
            }

            var10000 = this;
         }

         var10000.H.q();
      }

      ho.t$V();
      this.q();
   }

   private pm.r r(String var1, String var2, Runnable var3, BooleanSupplier var4) {
      pm.r var5 = new pm.r(var1, var2, var3, var4);
      this.s.add(var5);
      return var5;
   }

   private void E(com.larpclient.module.p<?> var1, boolean var2) {
      boolean var10000 = mz.Y;
      ac var4 = new ac(var1, true);
      boolean var3 = var10000;
      this.r.add(var4);
      this.s.add(var4);
      if (!var3 && var2) {
         this.A.add(var4);
      }
   }

   private void c(String var1, Runnable var2, boolean var3, boolean var4) {
      boolean var10000 = mz.Y;
      am var6 = new am(var1, var2);
      boolean var5 = var10000;
      var6.Z = true;
      var6.c = var4;
      var6.x = 28;
      pm var7 = this;
      if (!var5) {
         this.r.add(var6);
         this.s.add(var6);
         if (!var3) {
            return;
         }

         var7 = this;
      }

      var7.A.add(var6);
   }

   private void P(String var1, String var2, boolean var3, Consumer<Boolean> var4) {
      com.larpclient.module.q var5 = new com.larpclient.module.q(var1, var2, var3);
      var5.h(var4);
      this.E(var5, false);
   }

   private void q() {
      com.larpclient.pm var13 = null;
      this.i();
      this.I.clear();
      this.C.clear();
      this.r.clear();
      this.A.clear();
      this.t = null;
      this.W = this.X = this.U = null;
      this.g = null;
      this.z = this.Q = null;
      this.I.add(this.r(a(-4066, 5485), a(-4082, 29174), () -> this.o(q9.k.a), () -> this.x == q9.k.a));
      boolean var10000 = mz.Y;
      this.L = this.r(a(-4081, 12641), a(-4078, -17482), () -> {
         this.r();
         this.H.L();
      }, () -> false);
      this.L.R = true;
      this.I.add(this.L);
      this.v = this.r(a(-4041, 4185), a(-4071, 16128), () -> {
         this.r();
         this.H.N();
      }, () -> false);
      this.v.R = this.v.i = true;
      this.I.add(this.v);
      pm.r var2 = this.r(a(-4050, -14257), a(-4070, 16922), () -> this.o(q9.k.I), () -> this.x == q9.k.I);
      var2.R = true;
      this.I.add(var2);
      this.i = this.r(a(-4046, -10099), a(-4084, -13205), () -> {
         boolean var1x = mz.Y;
         pm var10000x = this;
         if (!var1x) {
            if (this.H.v() == null) {
               return;
            }

            var10000x = this;
         }

         label27: {
            label26: {
               if (!var1x) {
                  if (var10000x.x != q9.k.u) {
                     var10000x = this;
                     if (var1x) {
                        break label27;
                     }

                     if (this.x != q9.k.K) {
                        break label26;
                     }
                  }

                  var10000x = this;
               }

               var10000x.b(q9.k.g);
               if (!var1x) {
                  return;
               }
            }

            var10000x = this;
         }

         var10000x.z(this.H.v());
      }, () -> {
         boolean var1x = mz.Y;
         pm var10000x = this;
         if (!var1x) {
            if (this.x == q9.k.u) {
               return true;
            }

            var10000x = this;
         }

         return var10000x.x == q9.k.K;
      });
      this.I.add(this.i);
      boolean var1 = var10000;
      pm.r var3 = this.r(a(-4065, -28992), "", this::onClose, () -> false);
      var3.l = true;
      if (!var1) {
         label78: {
            this.I.add(var3);
            this.n = this.r(a(-4035, -31466), a(-4071, 16128), () -> {
               this.H.r();
               this.w();
            }, () -> false);
            label77:
            if (this.x != q9.k.g) {
               pm.r var4 = this.r(a(-4054, -2073), "x", () -> this.b(q9.k.g), () -> false);
               var4.R = true;
               this.C.add(var4);
               var13 = this;
               if (!var1) {
                  if (this.x == q9.k.a) {
                     this.t = new a_(a(-4079, -28813), var1x -> {
                        this.f = var1x;
                        this.o = 0;
                        this.h();
                     }, 80);
                     this.t.h = this.f;
                     this.s.add(this.t);

                     for (ho.g var6 : ho.w()) {
                        pm.v var7 = new pm.v(var6);
                        if (var1) {
                           return;
                        }

                        this.r.add(var7);
                        this.s.add(var7);
                        if (var1) {
                           break;
                        }
                     }

                     if (!var1) {
                        break label77;
                     }
                  }

                  var13 = this;
               }

               if (!var1) {
                  if (var13.x == q9.k.I) {
                     this.P(a(-4076, 28970), a(-4091, -9850), m1.H.snapping(), var1x -> this.H.y(var1x, m1.H.grid()));
                     this.P(a(-4053, -5432), a(-4062, -22964), m1.H.grid(), var1x -> this.H.y(m1.H.snapping(), var1x));
                     com.larpclient.module.q var8 = new com.larpclient.module.q(a(-4060, -22454), a(-4072, 26694), this.P);
                     var8.N(() -> {
                        boolean var1x = mz.Y;
                        boolean var10000x = this.E;
                        if (!var1x) {
                           var10000x = !this.E;
                        }

                        return var10000x;
                     });
                     var8.h(var1x -> this.P = var1x);
                     ac var10 = new ac(var8);
                     this.r.add(var10);
                     this.s.add(var10);
                     this.P(a(-4059, -22602), a(-4042, 13298), this.E, var1x -> {
                        this.H.q();
                        this.E = var1x;
                        ho.t$V();
                     });
                     this.c(a(-4092, 26314), () -> {
                        this.r();
                        this.H.b();
                     }, false, true);
                     if (!var1) {
                        break label77;
                     }
                  }

                  var13 = this;
               }

               if (var1) {
                  break label78;
               }

               label53:
               if (var13.H.v() != null) {
                  this.C.add(this.r(a(-4049, 3212), "", () -> this.b(q9.k.u), () -> this.x == q9.k.u));
                  this.C.add(this.r(a(-4055, -2018), "", () -> this.b(q9.k.K), () -> this.x == q9.k.K));
                  ho.g var9 = this.H.v();
                  if (!var1) {
                     if (this.x == q9.k.u) {
                        this.z = new com.larpclient.module.q(a(-4087, 21464), a(-4077, -27536), ho.m(var9));
                        this.z.h(var2x -> {
                           boolean var3x = mz.Y;
                           pm var10000x = this;
                           if (!var3x) {
                              if (this.J) {
                                 return;
                              }

                              ho.o(var9, var2x);
                              var10000x = this;
                           }

                           var10000x.H.P();
                        });
                        this.E(this.z, false);
                        this.O(var9);

                        for (com.larpclient.module.p var12 : ho.u(var9)) {
                           var13 = this;
                           if (var1) {
                              break label78;
                           }

                           this.E(var12, false);
                           if (var1) {
                              break;
                           }
                        }

                        if (!var1) {
                           break label53;
                        }
                     }

                     this.Q = new com.larpclient.module.q(a(-4075, -12546), a(-4068, -24819), this.r(var9));
                     this.Q.h(var2x -> {
                        boolean var3x = mz.Y;
                        pm var10000x = this;
                        if (!var3x) {
                           if (this.J) {
                              return;
                           }

                           var10000x = this;
                        }

                        var10000x.b(var9, var2x);
                     });
                     this.E(this.Q, false);
                     this.W = new com.larpclient.module.z("X", a(-4063, 21296), var9.Q(this.width), 0.0, this.width, 1.0);
                     this.X = new com.larpclient.module.z("Y", a(-4047, -233), var9.s(this.height), 0.0, this.height, 1.0);
                     this.W.h(var2x -> {
                        boolean var3x = mz.Y;
                        pm var10000x = this;
                        if (!var3x) {
                           if (this.J) {
                              return;
                           }

                           var10000x = this;
                        }

                        if (!var10000x.r(var9)) {
                           var9.S(var2x.intValue(), var9.s(this.height), this.width, this.height);
                        }
                     });
                     this.X.h(var2x -> {
                        boolean var3x = mz.Y;
                        pm var10000x = this;
                        if (!var3x) {
                           if (this.J) {
                              return;
                           }

                           var10000x = this;
                        }

                        if (!var10000x.r(var9)) {
                           var9.S(var9.Q(this.width), var2x.intValue(), this.width, this.height);
                        }
                     });
                     this.E(this.W, true);
                     this.E(this.X, true);
                     this.O(var9);
                     this.g = new com.larpclient.module.i(a(-4036, 12485), a(-4043, 19379), e(var9), T.toArray(String[]::new));
                     this.g.h(var2x -> {
                        boolean var3x = mz.Y;
                        pm var10000x = this;
                        if (!var3x) {
                           if (this.J) {
                              return;
                           }

                           var10000x = this;
                        }

                        int var5 = (var10000x.r(var9) ? 1 : 0);
                        if (!var3x) {
                           if (var5 != 0) {
                              return;
                           }

                           var5 = (var2x.equals(a(-4039, 17310)) ? 1 : 0);
                        }

                        if (!var3x) {
                           if (var5 != 0) {
                              return;
                           }

                           var5 = T.indexOf(var2x) - 1;
                        }

                        int var4x = var5;
                        m1.c.put(var9.k, new m1.z(var4x % 3 * 0.5, var4x / 3 * 0.5));
                     });
                     this.E(this.g, true);
                  }

                  this.c(a(-4090, -26062), () -> {
                     boolean var2x = mz.Y;
                     pm var10000x = this;
                     if (!var2x) {
                        this.r();
                        if (this.r(var9)) {
                           return;
                        }

                        var10000x = this;
                     }

                     var10000x.H.H(var9::O);
                  }, true, false);
               }
            }

            var13 = this;
         }

         var13.h();
      }
   }

   private void O(ho.g var1) {
      this.U = new com.larpclient.module.z(a(-4074, -5209), a(-4083, -28483), var1.T(), 0.2, 4.0, 0.01);
      this.U.h(var2 -> {
         boolean var3 = mz.Y;
         pm var10000 = this;
         if (!var3) {
            if (this.J) {
               return;
            }

            var10000 = this;
         }

         if (!var10000.r(var1)) {
            var1.d(var2);
         }
      });
      this.E(this.U, true);
   }

   private void o(q9.k var1) {
      boolean var2 = mz.Y;
      q9.k var10001 = this.x;
      if (!var2) {
         var10001 = this.x == var1 ? q9.k.g : var1;
      }

      this.b(var10001);
   }

   private void b(q9.k var1) {
      label29: {
         boolean var2 = mz.Y;
         pm var10000 = this;
         if (!var2) {
            this.r();
            this.H.q();
            this.u = false;
            this.q = true;
            label25:
            if (this.x != q9.k.g) {
               q9.k var3 = var1;
               if (!var2) {
                  if (var1 == q9.k.a) {
                     break label25;
                  }

                  var3 = var1;
               }

               if (var3 != q9.k.I) {
                  break label29;
               }
            }

            var10000 = this;
         }

         var10000.D = this.p = -1;
      }

      this.x = var1;
      this.o = 0;
      this.w.r(this.y ? 0.0 : 1.0);
      this.w.L(1.0, 160);
      this.q();
   }

   private void z(ho.g var1) {
      boolean var10000 = mz.Y;
      this.r();
      boolean var2 = var10000;
      this.H.F(var1);
      this.v(var1);
      ry.h var3 = ho.g(ho.V(), var1).orElse(var1.k(this.width, this.height));
      this.D = var3.x() + var3.width() + 14;
      pm var4 = this;
      if (!var2) {
         this.p = var3.y();
         if (this.D + 260 > this.width - 12) {
            this.D = Math.max(12, var3.x() - 274);
         }

         this.x = q9.k.u;
         this.q = true;
         this.o = 0;
         var4 = this;
      }

      var4.w.r(this.y ? 0.0 : 1.0);
      this.w.L(1.0, 160);
      this.q();
   }

   private void w(ho.g var1) {
      this.r();
      this.H.F(var1);
      this.v(var1);
      this.x = q9.k.g;
      this.o = 0;
      this.q();
   }

   private void v(ho.g var1) {
      boolean var2 = mz.Y;
      boolean var10000 = this.E;
      if (!var2) {
         if (!this.E) {
            return;
         }

         var10000 = ho.g(ho.V(), var1).isEmpty();
      }

      if (var10000) {
         this.E = false;
      }
   }

   private void b(ho.g var1, boolean var2) {
      this.H.q();
      gu.A(var1.k, var2);
      this.w();
   }

   private void w() {
      boolean var1 = mz.Y;
      boolean var10001 = gu.U();
      if (!var1) {
         var10001 = !var10001;
      }

      c = var10001;
      this.b = var10001;
   }

   private boolean t(ho.g var1) {
      boolean var2 = mz.Y;
      boolean var10000 = this.f.isBlank();
      if (!var2) {
         if (!var10000) {
            var10000 = (ho.I(var1.k) + " " + var1.k).toLowerCase(Locale.ROOT).contains(this.f.toLowerCase(Locale.ROOT));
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

   private boolean v(ab var1) {
      boolean var2 = mz.Y;
      boolean var10000 = var1 instanceof pm.v;
      if (!var2) {
         if (var10000) {
            pm.v var3 = (pm.v)var1;
            var10000 = this.t(var3.e);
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

   private boolean C(ab var1) {
      boolean var2 = mz.Y;
      boolean var10000 = var1 instanceof ac;
      if (!var2) {
         if (var10000) {
            ac var3 = (ac)var1;
            var10000 = var3.Q();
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

   private void h() {
      com.larpclient.pm.r var15 = null;
      com.larpclient.q9.q var28 = null;
      com.larpclient.pm.r var18 = null;
      com.larpclient.pm var19 = null;
      com.larpclient.ry.h var21 = null;
      com.larpclient.pm var25 = null;
      int var26 = 0;
      boolean var33 = false;
      boolean var1;
      int var10001;
      int var10002;
      q9.k var10003;
      int var10004;
      int var10005;
      int var10006;
      boolean var10007;
      boolean var10008;
      int var10000 = (mz.Y ? 1 : 0);
      this.y = gu.c();
      this.Z = this.r.stream().filter(this::v).filter(this::C).mapToInt(var0 -> var0.x + 4).sum();
      var1 = (boolean)(var10000 != 0);
      var10001 = this.width;
      var10002 = this.height;
      var10003 = this.x;
      var10004 = this.Z;
      var10005 = this.D;
      var10006 = this.p;
      var10007 = this.q;
      var10008 = this.H.C();
      label296:
      if (!var1) {
         if (!var10008) {
            var10008 = this.b;
            if (var1) {
               break label296;
            }

            if (!this.b) {
               var10008 = false;
               break label296;
            }
         }

         var10008 = true;
      }

      this.j = q9.q.calculate(var10001, var10002, var10003, var10004, var10005, var10006, var10007, var10008);
      int var2 = 0;

      while (true) {
         if (var2 < this.I.size()) {
            pm.r var3 = this.I.get(var2);
            var15 = var3;
            var28 = this.j;
            if (var1) {
               break;
            }

            var3.C = this.j.dock() != null;
            if (!var1) {
               if (var3.C) {
                  O(var3, this.j.tools().get(var2));
               }

               var2++;
            }

            if (!var1) {
               continue;
            }
         }

         pm.r var16 = this.L;
         boolean var29 = this.H.T();
         if (!var1) {
            var16.J = var29;
            this.v.J = this.H.Q();
            var16 = this.i;
            var29 = this.H.v() != null;
         }

         var16.J = var29;
         var15 = this.n;
         var28 = this.j;
         break;
      }

      var15.C = var28.retry() != null;
      pm var17 = this;
      if (!var1) {
         if (this.n.C) {
            O(this.n, this.j.retry());
         }

         var17 = this;
      }

      ry.h var10 = var17.j.panel();
      ry.h var11 = this.j.body();
      Iterator var4 = this.C.iterator();

      int var14;
      label301: {
         label276: {
            label275: {
               while (true) {
                  if (var4.hasNext()) {
                     pm.r var5 = (pm.r)var4.next();
                     var18 = var5;
                     if (var1) {
                        break;
                     }

                     var5.C = var10 != null;
                     if (!var1) {
                        continue;
                     }
                  }

                  if (var10 == null) {
                     break label275;
                  }

                  var19 = this;
                  if (var1) {
                     break label276;
                  }

                  if (this.C.isEmpty()) {
                     break label275;
                  }

                  var19 = this;
                  if (var1) {
                     break label276;
                  }

                  this.C.getFirst().bounds(var10.x() + var10.width() - 36, var10.y() + 9, 26);
                  var18 = this.C.getFirst();
                  break;
               }

               var18.x = 26;
               if (this.C.size() == 3) {
                  int var12 = (var10.width() - 24) / 2;
                  var14 = 1;

                  while (var14 < 3) {
                     this.C.get(var14).bounds(var10.x() + 10 + (var14 - 1) * (var12 + 4), var10.y() + 43, var12);
                     var20 = this.C;
                     if (var1) {
                        break label301;
                     }

                     this.C.get(var14).x = 26;
                     var14++;
                     if (var1) {
                        break;
                     }
                  }
               }
            }

            var19 = this;
         }

         label245: {
            label305: {
               if (!var1) {
                  if (var19.t == null) {
                     break label305;
                  }

                  var19 = this;
               }

               var19.t.C = var10 != null;
               var21 = var10;
               if (var1) {
                  break label245;
               }

               if (var10 != null) {
                  this.t.bounds(var10.x() + 10, var10.y() + 43, var10.width() - 20);
                  this.t.x = 25;
               }
            }

            var21 = var11;
         }

         label234: {
            if (!var1) {
               if (var21 == null) {
                  var10000 = 0;
                  break label234;
               }

               var21 = var11;
            }

            var10000 = var21.height();
         }

         label228: {
            int var13 = var10000;
            this.o = Math.clamp(this.o, 0, Math.max(0, this.Z - var13));
            ry.h var23 = var11;
            if (!var1) {
               if (var11 == null) {
                  var10000 = 0;
                  break label228;
               }

               var23 = var11;
            }

            var10000 = var23.y() - this.o;
         }

         var14 = var10000;
         var20 = this.r;
      }

      Iterator var6 = var20.iterator();

      while (true) {
         if (var6.hasNext()) {
            ab var7 = (ab)var6.next();
            var25 = this;
            if (var1) {
               break;
            }

            label216: {
               label307: {
                  ab var30 = var7;
                  if (!var1) {
                     if (!this.v(var7)) {
                        break label307;
                     }

                     var25 = this;
                     var30 = var7;
                  }

                  var26 = (var25.C(var30) ? 1 : 0);
                  if (var1) {
                     break label216;
                  }

                  if (var26 != 0) {
                     var26 = 1;
                     break label216;
                  }
               }

               var26 = 0;
            }

            byte var8;
            label205: {
               var8 = var26;
               label204:
               if (var11 != null) {
                  label308: {
                     var10001 = var8;
                     if (!var1) {
                        if (var8 == 0) {
                           break label204;
                        }

                        var10001 = var14;
                        var10002 = var7.x;
                        if (var1) {
                           break label308;
                        }

                        var10001 = var14 + var7.x;
                     }

                     if (var10001 <= var11.y()) {
                        break label204;
                     }

                     var10001 = var14;
                     if (var1) {
                        break label205;
                     }

                     var10002 = var11.y() + var11.height();
                  }

                  if (var10001 < var10002) {
                     var10001 = 1;
                     break label205;
                  }
               }

               var10001 = 0;
            }

            var7.C = (boolean)(var10001 != 0);
            var33 = this.A.contains(var7);
            label179:
            if (!var1) {
               label185:
               if (var33) {
                  pm var34 = this;
                  if (!var1) {
                     if (this.H.v() == null) {
                        break label185;
                     }

                     var34 = this;
                  }

                  var33 = var34.r(this.H.v());
                  if (var1) {
                     break label179;
                  }

                  if (var33) {
                     var33 = false;
                     break label179;
                  }
               }

               var33 = true;
            }

            var7.J = var33;
            label172:
            if (var11 != null) {
               var10000 = var8;
               if (!var1) {
                  if (var8 == 0) {
                     break label172;
                  }

                  var7.bounds(var11.x(), var14, var11.width());
                  var10000 = (var7 instanceof ac ? 1 : 0);
               }

               if (!var1) {
                  if (var10000 != 0) {
                     ac var9 = (ac)var7;
                     var9.t(var11.y(), var11.y() + var11.height());
                  }

                  var10000 = var14 + var7.x + 4;
               }

               var14 = var10000;
            }

            if (!var1) {
               continue;
            }
         }

         var25 = this;
         break;
      }

      if (!var1) {
         if (var25.k == null) {
            return;
         }

         var25 = this;
      }

      label156:
      if (!var1) {
         if (var25.k.C) {
            var25 = this;
            if (var1) {
               break label156;
            }

            if (this.k.J) {
               return;
            }
         }

         this.k.blur();
         this.k = this.G = null;
         var25 = this;
      }

      var25.J();
   }

   private static void O(ab var0, ry.h var1) {
      var0.bounds(var1.x(), var1.y(), var1.width());
      var0.x = var1.height();
   }

   @Override
   protected boolean accepts(ab var1, double var2, double var4) {
      boolean var6 = mz.Y;
      boolean var10000 = this.r.contains(var1);
      if (!var6) {
         if (!var10000) {
            return var1.contains(var2, var4);
         }

         var10000 = var1.contains(var2, var4);
      }

      if (!var6) {
         if (var10000) {
            var10000 = this.j.controlContains(new ry.h(var1.H, var1.p, var1.y, var1.x), var2, var4);
            if (var6) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   @Override
   protected void focusChanged(ab var1) {
      boolean var2 = mz.Y;
      pm var10000 = this;
      if (!var2) {
         if (!this.r.contains(var1)) {
            return;
         }

         var10000 = this;
      }

      q9.q var4 = var10000.j;
      if (!var2) {
         if (var10000.j.body() == null) {
            return;
         }

         var4 = this.j;
      }

      ry.h var3 = var4.body();
      ab var5 = var1;
      if (!var2) {
         if (var1.p < var3.y()) {
            this.o = this.o - (var3.y() - var1.p);
         }

         var5 = var1;
      }

      if (var5.p + var1.x > var3.y() + var3.height()) {
         this.o = this.o + (var1.p + var1.x - var3.y() - var3.height());
      }

      this.h();
   }

   private static String e(ho.g var0) {
      int var10000 = (mz.Y ? 1 : 0);
      m1.z var2 = m1.c.get(var0.k);
      boolean var1 = (boolean)(var10000 != 0);
      m1.z var5 = var2;
      if (!var1) {
         if (var2 == null) {
            String var10 = var0.k;
            if (!var1) {
               var10 = var0.k.equals(a(-4073, 15016)) ? a(-4089, -120) : a(-4057, 12939);
            }

            return var10;
         }

         var5 = var2;
      }

      int var3 = (int)Math.round(var5.x() * 2.0);
      int var4 = (int)Math.round(var2.y() * 2.0);
      var10000 = var3;
      if (!var1) {
         if (var3 < 0) {
            return a(-4039, 17310);
         }

         var10000 = var3;
      }

      if (!var1) {
         if (var10000 > 2) {
            return a(-4039, 17310);
         }

         var10000 = var4;
      }

      if (!var1) {
         if (var10000 < 0) {
            return a(-4039, 17310);
         }

         var10000 = var4;
      }

      if (!var1) {
         if (var10000 > 2) {
            return a(-4039, 17310);
         }

         double var7 = var2.x();
         if (var1) {
            return var7 < 0.001 ? T.get(var4 * 3 + var3 + 1) : a(-4039, 17310);
         }

         double var11;
         var10000 = (var11 = Math.abs(var7 - var3 * 0.5) - 0.001) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      }

      if (var10000 >= 0) {
         return a(-4039, 17310);
      } else if (var1) {
         return (String)var2;
      } else {
         return Math.abs(var2.y() - var4 * 0.5) < 0.001 ? T.get(var4 * 3 + var3 + 1) : a(-4039, 17310);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void A() {
      boolean var1 = mz.Y;
      ho.g var2 = this.H.v();
      if (!var1) {
         if (var2 == null) {
            return;
         }

         this.J = true;
      }

      boolean var5 = false /* VF: Semaphore variable */;

      pm var10000;
      label113: {
         try {
            var5 = true;
            var10000 = this;
            if (!var1) {
               if (this.W != null) {
                  this.W.Q((double)var2.Q(this.width));
               }

               var10000 = this;
            }

            if (!var1) {
               if (var10000.X != null) {
                  this.X.Q((double)var2.s(this.height));
               }

               var10000 = this;
            }

            if (!var1) {
               if (var10000.U != null) {
                  this.U.Q(var2.T());
               }

               var10000 = this;
            }

            if (!var1) {
               if (var10000.g != null) {
                  this.g.setValue(e(var2));
               }

               var10000 = this;
            }

            if (!var1) {
               if (var10000.z != null) {
                  this.z.setValue(ho.m(var2));
               }

               var10000 = this;
            }

            if (var1) {
               var5 = false;
               break label113;
            }

            if (var10000.Q != null) {
               this.Q.setValue(this.r(var2));
               var5 = false;
            } else {
               var5 = false;
            }
         } finally {
            if (var5) {
               this.J = false;
            }
         }

         var10000 = this;
      }

      var10000.J = false;
   }

   private void H() {
      boolean var1 = mz.Y;
      q9 var10000 = this.H;
      if (!var1) {
         this.H.T();
         if (!this.F.isEmpty()) {
            return;
         }

         var10000 = this.H;
      }

      if (!var1) {
         if (var10000.v() == null) {
            return;
         }

         var10000 = this.H;
      }

      for (com.larpclient.module.p var3 : ho.u(var10000.v())) {
         this.F.put(var3, var3.getValue());
         if (var1) {
            break;
         }
      }
   }

   private void J() {
      boolean var1 = mz.Y;
      pm var10000 = this;
      if (!var1) {
         if (this.F.entrySet().stream().anyMatch(var0 -> {
            boolean var1x = mz.Y;
            boolean var10000x = Objects.equals(var0.getValue(), var0.getKey().getValue());
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         })) {
            this.H.P();
         }

         this.F.clear();
         var10000 = this;
      }

      var10000.H.l();
   }

   private void W() {
      this.k = this.G = null;
      this.s.clear();
      this.F.clear();
      ho.t$V();
      this.x = q9.k.g;
      this.u = false;
      this.o = 0;
   }

   private void r() {
      boolean var1 = mz.Y;
      pm var10000 = this;
      if (!var1) {
         if (this.H.m$Z()) {
            this.W();
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.k != null) {
            this.k.blur();
         }

         this.k = this.G = null;
         var10000 = this;
      }

      var10000.J();
   }

   private boolean t() {
      boolean var1 = mz.Y;
      boolean var10000 = this.k instanceof a_;
      if (!var1) {
         if (!var10000) {
            ab var3 = this.k;
            ab var4 = var3;
            if (!var1) {
               if (!(var3 instanceof ac)) {
                  return false;
               }

               var4 = var3;
            }

            ac var2 = (ac)var4;
            var10000 = var2.A();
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

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      Iterator var11 = null;
      int var20 = 0;
      boolean var3 = mz.Y;
      pm var10000 = this;
      if (!var3) {
         if (this.minecraft.player == null) {
            return true;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.minecraft.level == null) {
            return true;
         }

         var10000 = this;
      }

      label215: {
         q9 var9 = var10000.H;
         if (!var3) {
            if (var10000.H.m()) {
               this.W();
               this.q();
            }

            var10000 = this;
            if (var3) {
               break label215;
            }

            var9 = this.H;
         }

         if (var9.m().c()) {
            return true;
         }

         this.h();
         var10000 = this;
      }

      Iterator var4 = var10000.s.iterator();

      while (true) {
         if (var4.hasNext()) {
            var11 = var4;
            if (var3) {
               break;
            }

            label218: {
               ab var5 = (ab)var4.next();
               ab var12 = var5;
               if (!var3) {
                  if (!(var5 instanceof ac)) {
                     break label218;
                  }

                  var12 = var5;
               }

               ac var6 = (ac)var12;
               ac var13 = var6;
               if (!var3) {
                  if (!var6.y()) {
                     break label218;
                  }

                  var13 = var6;
               }

               if (!var3) {
                  if (var13.w(var1.x(), var1.y())) {
                     this.H();
                     var6.l(var1.x(), var1.y(), gk.z(var1));
                     this.G = var6;
                     return true;
                  }

                  var13 = var6;
               }

               var13.b();
            }

            if (!var3) {
               continue;
            }
         }

         var11 = this.s.stream().filter(var2x -> this.accepts(var2x, var1.x(), var1.y())).findFirst().orElse(null);
         break;
      }

      ab var7 = (ab)var11;
      ab var14 = var7;
      if (!var3) {
         if (var7 != this.k) {
            this.r();
         }

         var14 = var7;
      }

      label226: {
         if (!var3) {
            if (var14 == null) {
               var10000 = this;
               if (!var3) {
                  if (this.j.panelContains(var1.x(), var1.y())) {
                     int var21 = gk.z(var1);
                     if (!var3) {
                        if (var21 == 0) {
                           double var22;
                           int var24 = (var22 = var1.y() - (this.j.panel().y() + 39)) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                           if (var3) {
                              return (boolean)(var24 != 0);
                           }

                           if (var24 < 0) {
                              this.u = true;
                              this.m = var1.x() - this.j.panel().x();
                              this.R = var1.y() - this.j.panel().y();
                           }
                        }

                        var21 = 1;
                     }

                     return (boolean)(var21 != 0);
                  }

                  var10000 = this;
               }

               label150:
               if (!var3) {
                  if (var10000.j.dock() != null) {
                     var10000 = this;
                     if (var3) {
                        break label150;
                     }

                     if (this.j.dock().contains(var1.x(), var1.y(), 0)) {
                        return true;
                     }
                  }

                  var10000 = this;
               }

               if (!var3) {
                  if (var10000.x != q9.k.g) {
                     this.b(q9.k.g);
                  }

                  var10000 = this;
               }

               label142: {
                  if (!var3) {
                     label138:
                     if (var10000.j.canvasContains(var1.x(), var1.y())) {
                        ho.e var8 = ry.U(ho.V(), var0 -> true, ho.e::bounds, var1.x(), var1.y());
                        MouseButtonEvent var19 = var1;
                        if (!var3) {
                           if (gk.z(var1) == 1) {
                              if (var8 == null) {
                                 this.b(q9.k.a);
                                 if (!var3) {
                                    break label138;
                                 }
                              }

                              this.z(var8.element());
                              if (!var3) {
                                 break label138;
                              }
                           }

                           var19 = var1;
                        }

                        var20 = gk.z(var19);
                        if (var3) {
                           break label142;
                        }

                        if (var20 == 0) {
                           this.H();
                           this.H.m().r(var1.x(), var1.y(), 0, this.width, this.height, ho.V(), false);
                        }
                     }

                     var10000 = this;
                  }

                  var20 = (var10000.H.m().c() ? 1 : 0);
               }

               if (!var3) {
                  if (var20 == 0) {
                     this.J();
                  }

                  var20 = 1;
               }

               return (boolean)(var20 != 0);
            }

            this.H();
            var10000 = this;
            if (var3) {
               break label226;
            }

            this.k = var7;
            var7.G = true;
            var7.S = false;
            var14 = var7;
         }

         label167:
         if (var14.click(var1.x(), var1.y(), gk.z(var1))) {
            var10000 = this;
            if (!var3) {
               if (this.s.contains(var7)) {
                  this.G = var7;
                  if (!var3) {
                     break label167;
                  }
               }

               var10000 = this;
            }

            var10000.k = this.G = null;
         }

         var10000 = this;
      }

      boolean var17 = var10000.G instanceof ac;
      if (!var3) {
         if (!var17) {
            boolean var23 = this.t();
            if (var3) {
               return var23;
            }

            if (!var23) {
               this.J();
            }
         }

         var17 = true;
      }

      return var17;
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      boolean var6 = mz.Y;
      pm var10000 = this;
      if (!var6) {
         if (this.H.m$Z()) {
            this.W();
            this.q();
            return true;
         }

         var10000 = this;
      }

      if (!var6) {
         if (!var10000.minecraft.isWindowActive()) {
            this.X();
            return true;
         }

         var10000 = this;
      }

      label38:
      if (!var6) {
         if (var10000.u) {
            var10000 = this;
            if (var6) {
               break label38;
            }

            if (this.j.panel() != null) {
               this.D = Math.max(0, (int)Math.round(var1.x() - this.m));
               this.p = Math.max(0, (int)Math.round(var1.y() - this.R));
               this.h();
               return true;
            }
         }

         var10000 = this;
      }

      if (!var6) {
         if (var10000.H.m().c()) {
            return this.H.m().E(var1.x(), var1.y(), gk.z(var1), this.width, this.height, this.minecraft.hasAltDown(), this.minecraft.hasShiftDown());
         }

         var10000 = this;
      }

      return var10000.mouseDragged(var1, var2, var4);
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      boolean var2 = mz.Y;
      q9 var10000 = this.H;
      if (!var2) {
         if (this.H.m$Z()) {
            this.W();
            this.q();
            return true;
         }

         this.u = false;
         var10000 = this.H;
      }

      var10000.m().a(gk.z(var1));
      boolean var3 = super.mouseReleased(var1);
      if (!var2) {
         if (!this.t()) {
            this.J();
         }

         var3 = true;
      }

      return var3;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      com.larpclient.ac var14 = null;
      boolean var9 = mz.Y;
      pm var10000 = this;
      if (!var9) {
         if (this.H.m$Z()) {
            this.W();
            this.q();
            return true;
         }

         var10000 = this;
      }

      Iterator var10 = var10000.s.iterator();

      double var10001;
      label59: {
         while (true) {
            if (var10.hasNext()) {
               ab var11 = (ab)var10.next();
               if (var9) {
                  break;
               }

               label57: {
                  ab var13 = var11;
                  if (!var9) {
                     if (!(var11 instanceof ac)) {
                        break label57;
                     }

                     var13 = var11;
                  }

                  ac var12 = (ac)var13;
                  var14 = var12;
                  var10001 = var1;
                  if (var9) {
                     break label59;
                  }

                  if (var12.w(var1, var3)) {
                     var14 = var12;
                     var10001 = var7;
                     break label59;
                  }
               }

               if (!var9) {
                  continue;
               }
            }

            boolean var15 = this.j.panelContains(var1, var3);
            if (var9) {
               return var15;
            }

            if (var15) {
               this.r();
               this.o = this.o - (int)Math.round(var7 * 28.0);
               this.h();
            }
            break;
         }

         return true;
      }

      var14.V(var10001);
      return true;
   }

   @Override
   public boolean charTyped(CharacterEvent var1) {
      boolean var2 = mz.Y;
      pm var10000 = this;
      if (!var2) {
         if (this.H.m$Z()) {
            this.W();
            this.q();
            return true;
         }

         var10000 = this;
      }

      return var10000.charTyped(var1);
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      com.larpclient.ac var25 = null;
      com.larpclient.pm var26 = null;
      com.larpclient.pm var17 = null;
      com.larpclient.pm var19 = null;
      boolean var2 = mz.Y;
      int var10000 = this.H.m();
      if (!var2) {
         if (var10000 != 0) {
            this.W();
            this.q();
         }

         var10000 = gk.t(var1);
      }

      int var3 = var10000;
      var10000 = var1.modifiers();
      if (!var2) {
         var10000 = (var10000 & 2) != 0 ? 1 : 0;
      }

      int var4 = var10000;
      var10000 = var1.modifiers();
      if (!var2) {
         var10000 = (var10000 & 1) != 0 ? 1 : 0;
      }

      int var5 = var10000;
      var10000 = (this.t() ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            var10000 = var3;
            if (!var2) {
               if (var3 == 258) {
                  this.r();
                  return super.keyPressed(var1);
               }

               this.H();
               var10000 = (super.keyPressed(var1) ? 1 : 0);
            }

            int var10 = var10000;
            var10000 = (this.t() ? 1 : 0);
            if (!var2) {
               if (var10000 == 0) {
                  this.J();
               }

               var10000 = var10;
            }

            return (boolean)(var10000 != 0);
         }

         var10000 = var3;
      }

      if (!var2) {
         if (var10000 == 256) {
            Iterator var9 = this.r.iterator();

            label362: {
               label200: {
                  while (true) {
                     if (var9.hasNext()) {
                        ab var12 = (ab)var9.next();
                        if (var2) {
                           break;
                        }

                        label325: {
                           ab var24 = var12;
                           if (!var2) {
                              if (!(var12 instanceof ac)) {
                                 break label325;
                              }

                              var24 = var12;
                           }

                           ac var8 = (ac)var24;
                           var25 = var8;
                           if (var2) {
                              break label362;
                           }

                           if (var8.y()) {
                              var25 = var8;
                              break label362;
                           }
                        }

                        if (!var2) {
                           continue;
                        }
                     }

                     var26 = this;
                     if (var2) {
                        break label200;
                     }

                     if (this.x != q9.k.g) {
                        this.b(q9.k.g);
                        if (!var2) {
                           return true;
                        }
                     }
                     break;
                  }

                  var26 = this;
               }

               var26.onClose();
               return true;
            }

            var25.b();
            return true;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (var10000 == 290) {
            this.r();
            this.H.q();
            this.x = q9.k.g;
            pm var23 = this;
            boolean var29 = false;
            if (!var2) {
               this.u = false;
               var23 = this;
               var29 = !this.q;
            }

            var23.q = var29;
            this.q();
            return true;
         }

         var10000 = var4;
      }

      label282:
      if (!var2) {
         label290:
         if (var10000 != 0) {
            label303: {
               label329: {
                  var10000 = var3;
                  if (!var2) {
                     if (var3 != 90) {
                        var10000 = var3;
                        if (var2) {
                           break label282;
                        }

                        if (var3 != 89) {
                           break label290;
                        }
                     }

                     var17 = this;
                     if (var2) {
                        break label329;
                     }

                     this.r();
                     var10000 = var3;
                  }

                  if (var10000 != 89) {
                     if (var2) {
                        return true;
                     }

                     if (var5 == 0) {
                        break label303;
                     }
                  }

                  var17 = this;
               }

               var17.H.N();
               if (!var2) {
                  return true;
               }
            }

            this.H.L();
            return true;
         }

         var10000 = var3;
      }

      label332: {
         if (!var2) {
            if (var10000 != 87) {
               break label332;
            }

            var10000 = var4;
         }

         if (var2) {
            return (boolean)(var10000 != 0);
         }

         if (var10000 == 0) {
            this.o(q9.k.a);
            return true;
         }
      }

      ho.g var6;
      label263: {
         var6 = this.H.v();
         var10000 = var3;
         if (!var2) {
            if (var3 != 69) {
               break label263;
            }

            var10000 = var4;
         }

         if (var10000 == 0 && var6 != null) {
            this.z(var6);
            return true;
         }
      }

      label349: {
         var19 = this;
         label244:
         if (!var2) {
            if (this.k == null && var6 != null) {
               var19 = this;
               if (var2) {
                  break label244;
               }

               label251:
               if (!this.r(var6)) {
                  var10000 = var3;
                  if (!var2) {
                     if (var3 < 262) {
                        break label251;
                     }

                     var10000 = var3;
                  }

                  if (var2) {
                     break label349;
                  }

                  if (var10000 <= 265) {
                     var10000 = var5;
                     break label349;
                  }
               }
            }

            var19 = this;
         }

         label235: {
            if (!var2) {
               label225:
               if (var19.k == null) {
                  label337: {
                     var10000 = var3;
                     if (!var2) {
                        if (var3 == 261) {
                           break label337;
                        }

                        var10000 = var3;
                     }

                     if (var2) {
                        break label235;
                     }

                     if (var10000 != 259) {
                        break label225;
                     }
                  }

                  if (var6 != null) {
                     this.r();
                     this.H.H(() -> var6.N(true));
                     return true;
                  }
               }

               this.H();
               var19 = this;
            }

            var10000 = (var19.keyPressed(var1) ? 1 : 0);
         }

         int var11 = var10000;
         var10000 = (this.t() ? 1 : 0);
         if (!var2) {
            if (var10000 == 0) {
               this.J();
            }

            var10000 = var11;
         }

         return (boolean)(var10000 != 0);
      }

      if (!var2) {
         var10000 = var10000 != 0 ? 10 : 1;
      }

      int var7;
      int var10001;
      label217: {
         var7 = var10000;
         var10001 = var3;
         if (!var2) {
            if (var3 == 262) {
               var10001 = var7;
               break label217;
            }

            var10001 = var3;
         }

         if (!var2) {
            var10001 = var10001 == 263 ? -var7 : 0;
         }
      }

      int var10002;
      label211: {
         var10002 = var3;
         if (!var2) {
            if (var3 == 264) {
               var10002 = var7;
               break label211;
            }

            var10002 = var3;
         }

         if (!var2) {
            var10002 = var10002 == 265 ? -var7 : 0;
         }
      }

      this.H.C(var10001, var10002, this.width, this.height);
      return true;
   }

   private void X() {
      this.u = false;
      this.r();
      this.H.q();
   }

   public void tick() {
      boolean var1 = mz.Y;
      pm var10000 = this;
      if (!var1) {
         if (this.H.m$Z()) {
            this.W();
            this.q();
         }

         var10000 = this;
      }

      if (!var1) {
         label44:
         if (var10000.minecraft.level == this.K) {
            var10000 = this;
            if (!var1) {
               if (this.minecraft.player == null) {
                  break label44;
               }

               var10000 = this;
            }

            boolean var2 = var10000.minecraft.isWindowActive();
            if (!var1) {
               label31: {
                  if (!var2) {
                     var10000 = this;
                     if (var1) {
                        break label31;
                     }

                     if (this.d) {
                        this.X();
                     }
                  }

                  var10000 = this;
               }

               var10000.d = var2;
            }

            return;
         }

         var10000 = this;
      }

      var10000.onClose();
   }

   public void resize(int var1, int var2) {
      boolean var3 = mz.Y;
      pm var10000 = this;
      if (!var3) {
         if (this.H != null) {
            this.X();
         }

         var10000 = this;
      }

      var10000.resize(var1, var2);
   }

   public void onClose() {
      boolean var1 = mz.Y;
      pm var10000 = this;
      if (!var1) {
         if (this.H != null) {
            this.r();
            this.H.J();
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.b) {
            this.w();
         }

         var10000 = this;
      }

      label50: {
         label49: {
            label56: {
               label47:
               if (!var1) {
                  if (var10000.H != null) {
                     var10000 = this;
                     if (var1) {
                        break label47;
                     }

                     if (this.H.C()) {
                        break label56;
                     }
                  }

                  var10000 = this;
               }

               if (var1) {
                  break label50;
               }

               if (!var10000.b) {
                  break label49;
               }
            }

            gu.i();
         }

         var10000 = this;
      }

      Screen var10001 = this;
      if (!var1) {
         var10001 = this.minecraft.level == this.K ? this.l : null;
      }

      var10000.minecraft.gui.setScreen(var10001);
   }

   public void removed() {
      label13: {
         boolean var1 = mz.Y;
         pm var10000 = this;
         if (!var1) {
            if (this.H == null) {
               break label13;
            }

            this.r();
            var10000 = this;
         }

         var10000.H.J();
      }

      gw.a(a(-4056, 4026), a(-4044, -20456));
   }

   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      java.util.Iterator var28 = null;
      java.lang.String var31 = null;
      boolean var5 = mz.Y;
      pm var10000 = this;
      if (!var5) {
         if (this.H == null) {
            return;
         }

         var10000 = this;
      }

      if (!var5) {
         if (var10000.minecraft.player == null) {
            return;
         }

         var10000 = this;
      }

      if (!var5) {
         if (var10000.minecraft.level == null) {
            return;
         }

         var10000 = this;
      }

      if (!var5) {
         if (var10000.H.m()) {
            this.W();
            this.q();
         }

         var10000 = this;
      }

      var10000.h();
      if (!var5) {
         label234: {
            if (m1.H.grid()) {
               var10000 = this;
               if (var5) {
                  break label234;
               }

               if (!this.E) {
                  kx.P(var1, this.width, this.height, this.height, 8, 5, 117440511, 318767103);
               }
            }

            ho.n(var1, this.H.v(), this.P, this.E);
            this.q(var1, var2, var3);
            var10000 = this;
         }

         var10000.A();
      }

      mk.h var6;
      label279: {
         Throwable var7;
         label225: {
            label224: {
               label223: {
                  var6 = mk.o(gu.C(), gu.d(), gu.T(), gu.K());
                  if (!var5) {
                     try {
                        var1.nextStratum();
                        if (this.j.dock() != null) {
                           X(var1, this.j.dock());
                           Iterator var19 = this.I.iterator();

                           while (var19.hasNext()) {
                              var28 = var19;
                              if (var5) {
                                 break label224;
                              }

                              pm.r var8 = (pm.r)var19.next();
                              var8.render(var1, var2, var3);
                              if (var5) {
                                 break;
                              }
                           }

                           var10000 = this;
                           if (!var5) {
                              if (this.n.C) {
                                 this.n.render(var1, var2, var3);
                              }

                              var10000 = this;
                           }

                           if (var5) {
                              break label223;
                           }

                           if (var10000.j.panel() == null) {
                              var10000 = this;
                              if (var5) {
                                 break label223;
                              }

                              if (!this.H.m().c()) {
                                 var10000 = this;
                                 if (var5) {
                                    break label223;
                                 }

                                 if (!this.n.C) {
                                    label209: {
                                       q9 var30 = this.H;
                                       if (!var5) {
                                          if (this.H.v() == null) {
                                             var31 = a(-4056, 4026);
                                             break label209;
                                          }

                                          var30 = this.H;
                                       }

                                       var31 = ho.I(var30.v().k);
                                    }

                                    String var20 = var31;
                                    String var23 = this.H.v() == null ? a(-4052, -28919) : a(-4093, 31074);
                                    int var9 = ri.p(var20, ri.r.x);
                                    int var10 = ri.p(var23, ri.r.d);
                                    int var11 = Math.min(this.width - 24, var9 + var10 + 28);
                                    int var12 = (this.width - var11) / 2;
                                    var10000 = this;
                                    if (var5) {
                                       break label223;
                                    }

                                    int var13 = this.j.dock().y() - 28;
                                    hm.O(var1, var12, var13, var11, 21, 8, mk.i());
                                    ri.W(var1, var20, var12 + 9, var13 + 6, mk.a, ri.r.x);
                                    if (var9 + var10 + 28 <= var11) {
                                       ri.W(var1, var23, var12 + var9 + 19, var13 + 7, mk.D, ri.r.d);
                                    }
                                 }
                              }
                           }
                        }

                        this.x(var1, var2, var3);
                     } catch (Throwable var18) {
                        var7 = var18;
                        if (var5) {
                           throw var18;
                        }
                        break label225;
                     }
                  }

                  try {
                     var10000 = this;
                  } catch (Throwable var17) {
                     var7 = var17;
                     if (var5) {
                        throw var17;
                     }
                     break label225;
                  }
               }

               try {
                  var28 = var10000.r.iterator();
               } catch (Throwable var16) {
                  var7 = var16;
                  if (var5) {
                     throw var16;
                  }
                  break label225;
               }
            }

            try {
               Iterator var21 = var28;

               while (var21.hasNext()) {
                  ab var24 = (ab)var21.next();
                  if (var5) {
                     break label279;
                  }

                  label259: {
                     ab var32 = var24;
                     if (!var5) {
                        if (!(var24 instanceof ac)) {
                           break label259;
                        }

                        var32 = var24;
                     }

                     ac var26 = (ac)var32;
                     ab var33 = var26;
                     if (!var5) {
                        if (!var26.y()) {
                           break label259;
                        }

                        var33 = var24;
                     }

                     if (var33.C) {
                        var26.s(var1, var2, var3);
                     }
                  }

                  if (var5) {
                     break;
                  }
               }

               var10000 = this;
               if (!var5) {
                  if (!this.s.stream().noneMatch(var0 -> {
                     boolean var1x = mz.Y;
                     ab var10000x = var0;
                     if (!var1x) {
                        if (!(var0 instanceof ac)) {
                           return false;
                        }

                        var10000x = var0;
                     }

                     ac var2x = (ac)var10000x;
                     boolean var3x = var2x.y();
                     return var1x ? var3x : var3x;
                  })) {
                     break label279;
                  }

                  var10000 = this;
               }

               Iterator var22 = var10000.I.iterator();

               while (true) {
                  if (!var22.hasNext()) {
                     break label279;
                  }

                  pm.r var25 = (pm.r)var22.next();
                  if (var5) {
                     return;
                  }

                  label261: {
                     pm.r var35 = var25;
                     if (!var5) {
                        if (!var25.C) {
                           break label261;
                        }

                        var35 = var25;
                     }

                     label143:
                     if (!var5) {
                        if (!var35.contains(var2, var3)) {
                           var35 = var25;
                           if (!var5) {
                              if (!var25.G) {
                                 break label261;
                              }

                              var35 = var25;
                           }

                           if (var5) {
                              break label143;
                           }

                           if (!var35.S) {
                              break label261;
                           }
                        }

                        var35 = var25;
                     }

                     var35.B(var1);
                  }

                  if (var5) {
                     break label279;
                  }
               }
            } catch (Throwable var15) {
               var7 = var15;
               if (var5) {
                  throw var15;
               }
            }
         }

         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var14) {
               var7.addSuppressed(var14);
            }
         }

         throw var7;
      }

      mk.h var36 = var6;
      if (!var5) {
         if (var6 == null) {
            return;
         }

         var36 = var6;
      }

      var36.close();
   }

   private static void X(GuiGraphicsExtractor var0, ry.h var1) {
      hm.z(var0, var1.x(), var1.y(), var1.width(), var1.height(), 10);
      hm.g(var0, var1.x(), var1.y(), var1.width(), var1.height(), 10, mk.i(), 0.75);
   }

   private void x(GuiGraphicsExtractor param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/mz.Y Z
      // 003: aload 0
      // 004: getfield com/larpclient/pm.j Lcom/larpclient/q9$q;
      // 007: invokevirtual com/larpclient/q9$q.panel ()Lcom/larpclient/ry$h;
      // 00a: astore 5
      // 00c: istore 4
      // 00e: aload 0
      // 00f: getfield com/larpclient/pm.j Lcom/larpclient/q9$q;
      // 012: invokevirtual com/larpclient/q9$q.body ()Lcom/larpclient/ry$h;
      // 015: astore 6
      // 017: aload 5
      // 019: ifnonnull 01d
      // 01c: return
      // 01d: aload 0
      // 01e: iload 4
      // 020: ifne 032
      // 023: getfield com/larpclient/pm.y Z
      // 026: ifne 031
      // 029: aload 0
      // 02a: getfield com/larpclient/pm.w Lcom/larpclient/sk;
      // 02d: dconst_1
      // 02e: invokevirtual com/larpclient/sk.r (D)V
      // 031: aload 0
      // 032: getfield com/larpclient/pm.w Lcom/larpclient/sk;
      // 035: invokevirtual com/larpclient/sk.r ()D
      // 038: invokestatic com/larpclient/g5.C (D)Lcom/larpclient/g5;
      // 03b: astore 7
      // 03d: aload 1
      // 03e: aload 5
      // 040: invokestatic com/larpclient/pm.X (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lcom/larpclient/ry$h;)V
      // 043: aload 0
      // 044: iload 4
      // 046: ifne 05f
      // 049: getfield com/larpclient/pm.x Lcom/larpclient/q9$k;
      // 04c: getstatic com/larpclient/q9$k.a Lcom/larpclient/q9$k;
      // 04f: if_acmpne 05e
      // 052: sipush -4061
      // 055: sipush -18386
      // 058: invokestatic com/larpclient/pm.a (II)Ljava/lang/String;
      // 05b: goto 086
      // 05e: aload 0
      // 05f: iload 4
      // 061: ifne 07a
      // 064: getfield com/larpclient/pm.x Lcom/larpclient/q9$k;
      // 067: getstatic com/larpclient/q9$k.I Lcom/larpclient/q9$k;
      // 06a: if_acmpne 079
      // 06d: sipush -4034
      // 070: sipush 17135
      // 073: invokestatic com/larpclient/pm.a (II)Ljava/lang/String;
      // 076: goto 086
      // 079: aload 0
      // 07a: getfield com/larpclient/pm.H Lcom/larpclient/q9;
      // 07d: invokevirtual com/larpclient/q9.v ()Lcom/larpclient/ho$g;
      // 080: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 083: invokestatic com/larpclient/ho.I (Ljava/lang/String;)Ljava/lang/String;
      // 086: astore 8
      // 088: aload 0
      // 089: iload 4
      // 08b: ifne 098
      // 08e: getfield com/larpclient/pm.x Lcom/larpclient/q9$k;
      // 091: getstatic com/larpclient/q9$k.u Lcom/larpclient/q9$k;
      // 094: if_acmpeq 0a1
      // 097: aload 0
      // 098: getfield com/larpclient/pm.x Lcom/larpclient/q9$k;
      // 09b: getstatic com/larpclient/q9$k.K Lcom/larpclient/q9$k;
      // 09e: if_acmpne 0ca
      // 0a1: aload 1
      // 0a2: aload 0
      // 0a3: getfield com/larpclient/pm.H Lcom/larpclient/q9;
      // 0a6: invokevirtual com/larpclient/q9.v ()Lcom/larpclient/ho$g;
      // 0a9: getfield com/larpclient/ho$g.k Ljava/lang/String;
      // 0ac: invokestatic com/larpclient/p9.C (Ljava/lang/String;)Ljava/lang/String;
      // 0af: invokestatic com/larpclient/p9.K (Ljava/lang/String;)Lnet/minecraft/resources/Identifier;
      // 0b2: aload 5
      // 0b4: invokevirtual com/larpclient/ry$h.x ()I
      // 0b7: bipush 13
      // 0b9: iadd
      // 0ba: aload 5
      // 0bc: invokevirtual com/larpclient/ry$h.y ()I
      // 0bf: bipush 15
      // 0c1: iadd
      // 0c2: bipush 13
      // 0c4: getstatic com/larpclient/mk.D I
      // 0c7: invokestatic com/larpclient/p9.u (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;IIII)V
      // 0ca: aload 5
      // 0cc: invokevirtual com/larpclient/ry$h.x ()I
      // 0cf: aload 0
      // 0d0: iload 4
      // 0d2: ifne 0df
      // 0d5: getfield com/larpclient/pm.x Lcom/larpclient/q9$k;
      // 0d8: getstatic com/larpclient/q9$k.u Lcom/larpclient/q9$k;
      // 0db: if_acmpeq 0e8
      // 0de: aload 0
      // 0df: getfield com/larpclient/pm.x Lcom/larpclient/q9$k;
      // 0e2: getstatic com/larpclient/q9$k.K Lcom/larpclient/q9$k;
      // 0e5: if_acmpne 0ed
      // 0e8: bipush 34
      // 0ea: goto 0ef
      // 0ed: bipush 14
      // 0ef: iadd
      // 0f0: istore 9
      // 0f2: aload 1
      // 0f3: aload 8
      // 0f5: aload 5
      // 0f7: invokevirtual com/larpclient/ry$h.x ()I
      // 0fa: aload 5
      // 0fc: invokevirtual com/larpclient/ry$h.width ()I
      // 0ff: iadd
      // 100: iload 9
      // 102: isub
      // 103: bipush 42
      // 105: isub
      // 106: invokestatic com/larpclient/ri.G (Ljava/lang/String;I)Ljava/lang/String;
      // 109: iload 9
      // 10b: aload 5
      // 10d: invokevirtual com/larpclient/ry$h.y ()I
      // 110: bipush 16
      // 112: iadd
      // 113: getstatic com/larpclient/mk.a I
      // 116: getstatic com/larpclient/ri$r.x Lcom/larpclient/ri$r;
      // 119: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 11c: aload 0
      // 11d: getfield com/larpclient/pm.C Ljava/util/List;
      // 120: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 125: astore 10
      // 127: aload 10
      // 129: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 12e: ifeq 14f
      // 131: aload 10
      // 133: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 138: checkcast com/larpclient/pm$r
      // 13b: iload 4
      // 13d: ifne 1a8
      // 140: astore 11
      // 142: iload 4
      // 144: aload 11
      // 146: aload 1
      // 147: iload 2
      // 148: iload 3
      // 149: invokevirtual com/larpclient/pm$r.render (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 14c: ifeq 127
      // 14f: aload 0
      // 150: iload 4
      // 152: ifne 18a
      // 155: getfield com/larpclient/pm.t Lcom/larpclient/a_;
      // 158: ifnull 165
      // 15b: aload 0
      // 15c: getfield com/larpclient/pm.t Lcom/larpclient/a_;
      // 15f: aload 1
      // 160: iload 2
      // 161: iload 3
      // 162: invokevirtual com/larpclient/a_.render (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 165: aload 1
      // 166: aload 6
      // 168: invokevirtual com/larpclient/ry$h.x ()I
      // 16b: aload 6
      // 16d: invokevirtual com/larpclient/ry$h.y ()I
      // 170: aload 6
      // 172: invokevirtual com/larpclient/ry$h.x ()I
      // 175: aload 6
      // 177: invokevirtual com/larpclient/ry$h.width ()I
      // 17a: iadd
      // 17b: aload 6
      // 17d: invokevirtual com/larpclient/ry$h.y ()I
      // 180: aload 6
      // 182: invokevirtual com/larpclient/ry$h.height ()I
      // 185: iadd
      // 186: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.enableScissor (IIII)V
      // 189: aload 0
      // 18a: getfield com/larpclient/pm.r Ljava/util/List;
      // 18d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 192: astore 10
      // 194: aload 10
      // 196: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 19b: ifeq 1e0
      // 19e: aload 10
      // 1a0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1a5: checkcast com/larpclient/ab
      // 1a8: astore 11
      // 1aa: iload 4
      // 1ac: ifne 22d
      // 1af: aload 11
      // 1b1: iload 4
      // 1b3: ifne 1be
      // 1b6: getfield com/larpclient/ab.C Z
      // 1b9: ifeq 1db
      // 1bc: aload 11
      // 1be: aload 1
      // 1bf: aload 6
      // 1c1: iload 2
      // 1c2: i2d
      // 1c3: iload 3
      // 1c4: i2d
      // 1c5: bipush 0
      // 1c6: invokevirtual com/larpclient/ry$h.contains (DDI)Z
      // 1c9: iload 4
      // 1cb: ifne 1d2
      // 1ce: ifeq 1d5
      // 1d1: iload 2
      // 1d2: goto 1d7
      // 1d5: bipush -100
      // 1d7: iload 3
      // 1d8: invokevirtual com/larpclient/ab.render (Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V
      // 1db: iload 4
      // 1dd: ifeq 194
      // 1e0: aload 0
      // 1e1: iload 4
      // 1e3: ifne 1f0
      // 1e6: getfield com/larpclient/pm.x Lcom/larpclient/q9$k;
      // 1e9: getstatic com/larpclient/q9$k.a Lcom/larpclient/q9$k;
      // 1ec: if_acmpne 229
      // 1ef: aload 0
      // 1f0: getfield com/larpclient/pm.r Ljava/util/List;
      // 1f3: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 1f8: aload 0
      // 1f9: invokedynamic test (Lcom/larpclient/pm;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, com/larpclient/pm.v (Lcom/larpclient/ab;)Z, (Lcom/larpclient/ab;)Z ]
      // 1fe: invokeinterface java/util/stream/Stream.noneMatch (Ljava/util/function/Predicate;)Z 2
      // 203: ifeq 229
      // 206: aload 1
      // 207: sipush -4045
      // 20a: sipush 26220
      // 20d: invokestatic com/larpclient/pm.a (II)Ljava/lang/String;
      // 210: aload 6
      // 212: invokevirtual com/larpclient/ry$h.x ()I
      // 215: bipush 6
      // 217: iadd
      // 218: aload 6
      // 21a: invokevirtual com/larpclient/ry$h.y ()I
      // 21d: bipush 10
      // 21f: iadd
      // 220: getstatic com/larpclient/mk.D I
      // 223: getstatic com/larpclient/ri$r.S Lcom/larpclient/ri$r;
      // 226: invokestatic com/larpclient/ri.W (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;IIILcom/larpclient/ri$r;)V
      // 229: aload 1
      // 22a: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 22d: goto 239
      // 230: astore 12
      // 232: aload 1
      // 233: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.disableScissor ()V
      // 236: aload 12
      // 238: athrow
      // 239: aload 1
      // 23a: aload 5
      // 23c: invokevirtual com/larpclient/ry$h.x ()I
      // 23f: aload 5
      // 241: invokevirtual com/larpclient/ry$h.width ()I
      // 244: iadd
      // 245: bipush 5
      // 246: isub
      // 247: aload 6
      // 249: invokevirtual com/larpclient/ry$h.y ()I
      // 24c: aload 6
      // 24e: invokevirtual com/larpclient/ry$h.height ()I
      // 251: aload 0
      // 252: getfield com/larpclient/pm.Z I
      // 255: aload 0
      // 256: getfield com/larpclient/pm.o I
      // 259: invokestatic com/larpclient/hm.R (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
      // 25c: iload 4
      // 25e: ifne 26b
      // 261: aload 7
      // 263: ifnull 28e
      // 266: aload 7
      // 268: invokevirtual com/larpclient/g5.close ()V
      // 26b: goto 28e
      // 26e: astore 8
      // 270: iload 4
      // 272: ifne 27f
      // 275: aload 7
      // 277: ifnull 28b
      // 27a: aload 7
      // 27c: invokevirtual com/larpclient/g5.close ()V
      // 27f: goto 28b
      // 282: astore 9
      // 284: aload 8
      // 286: aload 9
      // 288: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 28b: aload 8
      // 28d: athrow
      // 28e: return
      // try (168 -> 233): 236 null
      // try (236 -> 237): 236 null
      // try (27 -> 260): 265 java/lang/Throwable
      // try (270 -> 272): 273 java/lang/Throwable
   }

   private void q(GuiGraphicsExtractor var1, int var2, int var3) {
      com.larpclient.ho.g var11 = null;
      boolean var4;
      List var5;
      ho.e var9;
      label36: {
         boolean var10000 = mz.Y;
         var5 = ho.V();
         var4 = var10000;
         var9 = this;
         if (!var4) {
            if (!this.j.canvasContains(var2, var3)) {
               var9 = null;
               break label36;
            }

            var9 = ry.U(var5, var0 -> true, ho.e::bounds, var2, var3);
         }

         var9 = var9;
      }

      label30: {
         label39: {
            ho.e var6 = var9;
            var9 = var6;
            if (!var4) {
               if (var6 == null) {
                  break label39;
               }

               var9 = var6;
            }

            var11 = var9.element();
            if (var4) {
               break label30;
            }

            if (var11 != this.H.v()) {
               t(var1, var6.bounds(), -2137614688);
            }
         }

         var11 = this.H.v();
      }

      ho.g var7 = var11;
      ho.g(var5, var7).ifPresent(var3x -> {
         boolean var4x;
         int var11x;
         label29: {
            boolean var10000x = mz.Y;
            t(var1, var3x, gb.n(mk.W, 0.85));
            var4x = var10000x;
            pm var10x = this;
            if (!var4x) {
               if (!this.r(var7)) {
                  var11x = (ho.W(var7) ? 1 : 0);
                  if (var4x) {
                     break label29;
                  }

                  if (var11x == 0) {
                     ry.h var5x = ry.L(var3x, this.width, this.height);
                     hm.O(var1, var5x.x() - 1, var5x.y() - 1, var5x.width() + 2, var5x.height() + 2, 3, -1072096999);
                     hm.O(var1, var5x.x() + 1, var5x.y() + 1, var5x.width() - 2, var5x.height() - 2, 2, mk.W);
                  }
               }

               var10x = this;
            }

            var11x = (var10x.H.m().c() ? 1 : 0);
         }

         if (!var4x) {
            if (var11x == 0) {
               return;
            }

            var11x = var7.Q(this.width);
         }

         String var9x = var11x + ", " + var7.s(this.height);
         int var6x = ri.p(var9x, ri.r.d) + 12;
         int var7x = ry.d(var3x.x(), var6x, this.width);
         int var8x = Math.max(2, var3x.y() - 20);
         hm.O(var1, var7x, var8x, var6x, 16, 5, -552003303);
         ri.W(var1, var9x, var7x + 6, var8x + 4, -1381654, ri.r.d);
      });
      if (this.H.m().c()) {
         kx.p(var1, this.width, this.height, this.H.m().V(), this.H.m().n());
      }
   }

   private static void t(GuiGraphicsExtractor var0, ry.h var1, int var2) {
      qo.q(var0, var1.x() - 1, var1.y() - 1, var1.width() + 2, var1.height() + 2, var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private final class r extends ab {
      final String e;
      final String U;
      final Runnable A;
      final BooleanSupplier r;
      final sk P = new sk(0.0);
      boolean R;
      boolean i;
      boolean l;

      r(String var2, String var3, Runnable var4, BooleanSupplier var5) {
         this.e = var2;
         this.U = var3;
         this.A = var4;
         this.r = var5;
      }

      @Override
      public void render(GuiGraphicsExtractor param1, int param2, int param3) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
         //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
         //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
         //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
         //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
         //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
         //
         // Bytecode:
         // 000: getstatic com/larpclient/mz.Y Z
         // 003: istore 4
         // 005: aload 0
         // 006: iload 4
         // 008: ifne 013
         // 00b: getfield com/larpclient/pm$r.C Z
         // 00e: ifne 012
         // 011: return
         // 012: aload 0
         // 013: getfield com/larpclient/pm$r.r Ljava/util/function/BooleanSupplier;
         // 016: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
         // 01b: istore 5
         // 01d: aload 0
         // 01e: iload 2
         // 01f: i2d
         // 020: iload 3
         // 021: i2d
         // 022: invokevirtual com/larpclient/pm$r.contains (DD)Z
         // 025: iload 4
         // 027: ifne 046
         // 02a: ifne 045
         // 02d: aload 0
         // 02e: iload 4
         // 030: ifne 03a
         // 033: getfield com/larpclient/pm$r.G Z
         // 036: ifeq 049
         // 039: aload 0
         // 03a: getfield com/larpclient/pm$r.S Z
         // 03d: iload 4
         // 03f: ifne 046
         // 042: ifeq 049
         // 045: bipush 1
         // 046: goto 04a
         // 049: bipush 0
         // 04a: istore 6
         // 04c: aload 0
         // 04d: iload 4
         // 04f: ifne 06d
         // 052: getfield com/larpclient/pm$r.this$0 Lcom/larpclient/pm;
         // 055: getfield com/larpclient/pm.y Z
         // 058: ifne 06c
         // 05b: aload 0
         // 05c: getfield com/larpclient/pm$r.P Lcom/larpclient/sk;
         // 05f: iload 6
         // 061: ifeq 068
         // 064: dconst_1
         // 065: goto 069
         // 068: dconst_0
         // 069: invokevirtual com/larpclient/sk.r (D)V
         // 06c: aload 0
         // 06d: getfield com/larpclient/pm$r.P Lcom/larpclient/sk;
         // 070: iload 6
         // 072: ifeq 079
         // 075: dconst_1
         // 076: goto 07a
         // 079: dconst_0
         // 07a: sipush 160
         // 07d: invokevirtual com/larpclient/sk.L (DI)D
         // 080: dstore 7
         // 082: aload 0
         // 083: iload 4
         // 085: ifne 095
         // 088: getfield com/larpclient/pm$r.l Z
         // 08b: ifeq 094
         // 08e: getstatic com/larpclient/mk.l I
         // 091: goto 0a9
         // 094: aload 0
         // 095: getfield com/larpclient/pm$r.J Z
         // 098: iload 4
         // 09a: ifne 0a3
         // 09d: ifeq 0a6
         // 0a0: getstatic com/larpclient/mk.a I
         // 0a3: goto 0a9
         // 0a6: getstatic com/larpclient/mk.d I
         // 0a9: istore 9
         // 0ab: aload 0
         // 0ac: getfield com/larpclient/pm$r.l Z
         // 0af: iload 4
         // 0b1: ifne 0b9
         // 0b4: ifne 0cf
         // 0b7: iload 5
         // 0b9: iload 4
         // 0bb: ifne 0c7
         // 0be: ifne 0cf
         // 0c1: dload 7
         // 0c3: ldc2_w 0.001
         // 0c6: dcmpl
         // 0c7: iload 4
         // 0c9: ifne 12b
         // 0cc: ifle 129
         // 0cf: aload 1
         // 0d0: aload 0
         // 0d1: getfield com/larpclient/pm$r.H I
         // 0d4: aload 0
         // 0d5: getfield com/larpclient/pm$r.p I
         // 0d8: aload 0
         // 0d9: getfield com/larpclient/pm$r.y I
         // 0dc: aload 0
         // 0dd: getfield com/larpclient/pm$r.x I
         // 0e0: bipush 7
         // 0e2: aload 0
         // 0e3: getfield com/larpclient/pm$r.l Z
         // 0e6: iload 4
         // 0e8: ifne 103
         // 0eb: ifeq 100
         // 0ee: getstatic com/larpclient/mk.a I
         // 0f1: getstatic com/larpclient/mk.D I
         // 0f4: dload 7
         // 0f6: ldc2_w 0.12
         // 0f9: dmul
         // 0fa: invokestatic com/larpclient/gb.o (IID)I
         // 0fd: goto 126
         // 100: getstatic com/larpclient/mk.l I
         // 103: getstatic com/larpclient/mk.c I
         // 106: iload 5
         // 108: ifeq 10f
         // 10b: dconst_1
         // 10c: goto 111
         // 10f: dload 7
         // 111: invokestatic com/larpclient/gb.o (IID)I
         // 114: ldc2_w 0.075
         // 117: iload 5
         // 119: ifeq 120
         // 11c: dconst_1
         // 11d: goto 122
         // 120: dload 7
         // 122: dmul
         // 123: invokestatic com/larpclient/hm.Q (ID)I
         // 126: invokestatic com/larpclient/hm.O (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIII)V
         // 129: bipush 13
         // 12b: istore 10
         // 12d: aload 0
         // 12e: iload 4
         // 130: ifne 13e
         // 133: getfield com/larpclient/pm$r.R Z
         // 136: ifeq 13d
         // 139: bipush 0
         // 13a: goto 144
         // 13d: aload 0
         // 13e: getfield com/larpclient/pm$r.e Ljava/lang/String;
         // 141: invokestatic com/larpclient/ri.J (Ljava/lang/String;)I
         // 144: istore 11
         // 146: iload 11
         // 148: aload 0
         // 149: getfield com/larpclient/pm$r.U Ljava/lang/String;
         // 14c: invokevirtual java/lang/String.isEmpty ()Z
         // 14f: iload 4
         // 151: ifne 15d
         // 154: ifeq 15b
         // 157: bipush 0
         // 158: goto 16e
         // 15b: iload 10
         // 15d: iload 11
         // 15f: iload 4
         // 161: ifne 168
         // 164: ifne 16b
         // 167: bipush 0
         // 168: goto 16d
         // 16b: bipush 6
         // 16d: iadd
         // 16e: iadd
         // 16f: istore 12
         // 171: aload 0
         // 172: getfield com/larpclient/pm$r.H I
         // 175: bipush 5
         // 176: aload 0
         // 177: getfield com/larpclient/pm$r.y I
         // 17a: iload 12
         // 17c: isub
         // 17d: bipush 2
         // 17e: idiv
         // 17f: invokestatic java/lang/Math.max (II)I
         // 182: iadd
         // 183: istore 13
         // 185: aload 0
         // 186: iload 4
         // 188: ifne 219
         // 18b: getfield com/larpclient/pm$r.U Ljava/lang/String;
         // 18e: invokevirtual java/lang/String.isEmpty ()Z
         // 191: ifne 218
         // 194: aload 1
         // 195: iload 4
         // 197: ifne 1c5
         // 19a: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
         // 19d: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
         // 1a0: pop
         // 1a1: aload 0
         // 1a2: getfield com/larpclient/pm$r.i Z
         // 1a5: ifeq 1c4
         // 1a8: aload 1
         // 1a9: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
         // 1ac: iload 13
         // 1ae: bipush 2
         // 1af: imul
         // 1b0: iload 10
         // 1b2: iadd
         // 1b3: i2f
         // 1b4: fconst_0
         // 1b5: invokevirtual org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
         // 1b8: pop
         // 1b9: aload 1
         // 1ba: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
         // 1bd: ldc -1.0
         // 1bf: fconst_1
         // 1c0: invokevirtual org/joml/Matrix3x2fStack.scale (FF)Lorg/joml/Matrix3x2f;
         // 1c3: pop
         // 1c4: aload 1
         // 1c5: aload 0
         // 1c6: getfield com/larpclient/pm$r.U Ljava/lang/String;
         // 1c9: invokestatic com/larpclient/p9.K (Ljava/lang/String;)Lnet/minecraft/resources/Identifier;
         // 1cc: aload 0
         // 1cd: iload 4
         // 1cf: ifne 1d9
         // 1d2: getfield com/larpclient/pm$r.R Z
         // 1d5: ifeq 1e9
         // 1d8: aload 0
         // 1d9: getfield com/larpclient/pm$r.H I
         // 1dc: aload 0
         // 1dd: getfield com/larpclient/pm$r.y I
         // 1e0: iload 10
         // 1e2: isub
         // 1e3: bipush 2
         // 1e4: idiv
         // 1e5: iadd
         // 1e6: goto 1eb
         // 1e9: iload 13
         // 1eb: aload 0
         // 1ec: getfield com/larpclient/pm$r.p I
         // 1ef: aload 0
         // 1f0: getfield com/larpclient/pm$r.x I
         // 1f3: iload 10
         // 1f5: isub
         // 1f6: bipush 2
         // 1f7: idiv
         // 1f8: iadd
         // 1f9: iload 10
         // 1fb: iload 9
         // 1fd: invokestatic com/larpclient/p9.u (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;IIII)V
         // 200: aload 1
         // 201: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
         // 204: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
         // 207: pop
         // 208: goto 218
         // 20b: astore 14
         // 20d: aload 1
         // 20e: invokevirtual net/minecraft/client/gui/GuiGraphicsExtractor.pose ()Lorg/joml/Matrix3x2fStack;
         // 211: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
         // 214: pop
         // 215: aload 14
         // 217: athrow
         // 218: aload 0
         // 219: iload 4
         // 21b: ifne 276
         // 21e: getfield com/larpclient/pm$r.R Z
         // 221: ifne 275
         // 224: aload 1
         // 225: aload 0
         // 226: getfield com/larpclient/pm$r.e Ljava/lang/String;
         // 229: aload 0
         // 22a: getfield com/larpclient/pm$r.y I
         // 22d: aload 0
         // 22e: getfield com/larpclient/pm$r.U Ljava/lang/String;
         // 231: invokevirtual java/lang/String.isEmpty ()Z
         // 234: iload 4
         // 236: ifne 23e
         // 239: ifeq 241
         // 23c: bipush 12
         // 23e: goto 243
         // 241: bipush 27
         // 243: isub
         // 244: invokestatic com/larpclient/ri.G (Ljava/lang/String;I)Ljava/lang/String;
         // 247: iload 13
         // 249: aload 0
         // 24a: getfield com/larpclient/pm$r.U Ljava/lang/String;
         // 24d: invokevirtual java/lang/String.isEmpty ()Z
         // 250: iload 4
         // 252: ifne 25e
         // 255: ifeq 25c
         // 258: bipush 0
         // 259: goto 261
         // 25c: iload 10
         // 25e: bipush 6
         // 260: iadd
         // 261: iadd
         // 262: aload 0
         // 263: getfield com/larpclient/pm$r.p I
         // 266: aload 0
         // 267: getfield com/larpclient/pm$r.x I
         // 26a: bipush 9
         // 26c: isub
         // 26d: bipush 2
         // 26e: idiv
         // 26f: iadd
         // 270: iload 9
         // 272: invokestatic com/larpclient/ri.N (Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/lang/String;III)V
         // 275: aload 0
         // 276: iload 4
         // 278: ifne 282
         // 27b: getfield com/larpclient/pm$r.G Z
         // 27e: ifeq 29e
         // 281: aload 0
         // 282: getfield com/larpclient/pm$r.S Z
         // 285: ifeq 29e
         // 288: aload 1
         // 289: aload 0
         // 28a: getfield com/larpclient/pm$r.H I
         // 28d: aload 0
         // 28e: getfield com/larpclient/pm$r.p I
         // 291: aload 0
         // 292: getfield com/larpclient/pm$r.y I
         // 295: aload 0
         // 296: getfield com/larpclient/pm$r.x I
         // 299: bipush 7
         // 29b: invokestatic com/larpclient/hm.B (Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIII)V
         // 29e: return
         // try (186 -> 238): 243 null
         // try (243 -> 244): 243 null
      }

      void B(GuiGraphicsExtractor var1) {
         boolean var2 = mz.Y;
         pm.r var10000 = this;
         if (!var2) {
            if (!this.R) {
               return;
            }

            var10000 = this;
         }

         int var3 = ri.p(var10000.e, ri.r.d) + 16;
         int var4 = ry.d(this.H + (this.y - var3) / 2, var3, pm.this.width);
         int var5 = Math.max(0, this.p - 27);
         hm.O(var1, var4, var5, var3, 20, 6, mk.h);
         ri.W(var1, this.e, var4 + 8, var5 + 6, mk.a, ri.r.d);
      }

      @Override
      public boolean click(double var1, double var3, int var5) {
         boolean var6 = mz.Y;
         int var10000 = var5;
         if (!var6) {
            label20:
            if (var5 == 0) {
               pm.r var7 = this;
               if (!var6) {
                  if (!this.contains(var1, var3)) {
                     break label20;
                  }

                  bf.b(bf.z.x);
                  var7 = this;
               }

               var7.A.run();
               return true;
            }

            var10000 = 0;
         }

         return (boolean)(var10000 != 0);
      }

      @Override
      public boolean key(int var1) {
         boolean var2 = mz.Y;
         int var10000 = (this.J ? 1 : 0);
         if (!var2) {
            label19:
            if (this.J) {
               var10000 = var1;
               if (!var2) {
                  if (var1 != 257) {
                     if (var2) {
                        return (boolean)(var1 != 0);
                     }

                     if (var1 != 32) {
                        break label19;
                     }
                  }

                  bf.b(bf.z.x);
                  this.A.run();
                  var10000 = 1;
               }

               return (boolean)(var10000 != 0);
            }

            var10000 = 0;
         }

         return (boolean)(var10000 != 0);
      }
   }

   private final class v extends ab {
      final ho.g e;
      private final sk R = new sk(0.0);
      private final sk u = new sk(0.0);
      private static  String[] a;
      private static  String[] b;

      v(ho.g var2) {
         this.e = var2;
         this.x = 36;
         this.u.r(ho.m(var2) ? 1.0 : 0.0);
      }

      @Override
      public void render(GuiGraphicsExtractor var1, int var2, int var3) {
         int var10000 = (mz.Y ? 1 : 0);
         byte var5 = (byte)(ho.m(this.e) ? 1 : 0);
         boolean var4 = (boolean)(var10000 != 0);
         int var6 = pm.this.H.v() == this.e ? 1 : 0;
         pm.v var9 = this;
         if (!var4) {
            if (!pm.this.y) {
               this.R.r(this.contains(var2, var3) ? 1.0 : 0.0);
               this.u.r(var5 != 0 ? 1.0 : 0.0);
            }

            var9 = this;
         }

         double var14;
         label97: {
            label96: {
               pm.v var10001 = this;
               if (!var4) {
                  if (this.contains(var2, var3)) {
                     break label96;
                  }

                  var10001 = this;
               }

               if (!var10001.G) {
                  var14 = 0.0;
                  break label97;
               }
            }

            var14 = 1.0;
         }

         label102: {
            double var7;
            label87: {
               var7 = var9.R.L(var14, 160);
               var10000 = var6;
               if (!var4) {
                  if (var6 != 0) {
                     break label87;
                  }

                  double var17;
                  var10000 = (var17 = var7 - 0.001) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
               }

               if (var10000 <= 0) {
                  break label102;
               }
            }

            hm.O(var1, this.H, this.p, this.y, this.x, 7, hm.Q(gb.o(mk.l, mk.c, var6 != 0 ? 0.8 : var7 * 0.65), 0.075 * (var6 != 0 ? 1.0 : var7 * 0.7)));
         }

         hm.O(var1, this.H + 4, this.p + 6, 24, 24, 6, hm.Q(mk.P, 0.055));
         Identifier var15 = p9.K(p9.C(this.e.k));
         int var10002 = this.H + 10;
         int var10003 = this.p + 12;
         byte var10005 = var5;
         if (!var4) {
            var10005 = (byte)(var5 != 0 ? mk.a : mk.D);
         }

         p9.u(var1, var15, var10002, var10003, 12, var10005);
         GuiGraphicsExtractor var12 = var1;
         String var16 = this.e.k;
         if (!var4) {
            ri.W(var1, ri.G(ho.I(this.e.k), this.y - 74), this.H + 36, this.p + 7, mk.a, ri.r.x);
            var12 = var1;
            var16 = var5 != 0 ? "Visible" : "Hidden";
         }

         ri.W(var12, var16, this.H + 36, this.p + 21, mk.D, ri.r.d);
         hm.X(var1, this.H + this.y - 30, this.p + 12, this.u.L(var5 != 0 ? 1.0 : 0.0, 180));
         pm.v var13 = this;
         if (!var4) {
            if (!this.G) {
               return;
            }

            var13 = this;
         }

         if (var13.S) {
            hm.B(var1, this.H, this.p, this.y, this.x, 7);
         }
      }

      private void v() {
         pm.this.H.H(() -> {
            boolean var1 = mz.Y;
            ho.g var10000 = this.e;
            boolean var10001 = ho.m(this.e);
            if (!var1) {
               var10001 = !var10001;
            }

            ho.o(var10000, var10001);
            pm.this.H.P();
         });
         bf.b(ho.m(this.e) ? bf.z.H : bf.z.t);
      }

      @Override
      public boolean click(double var1, double var3, int var5) {
         boolean var6 = mz.Y;
         int var10000 = var5;
         if (!var6) {
            if (var5 == 1) {
               pm.this.z(this.e);
               return true;
            }

            var10000 = var5;
         }

         if (!var6) {
            if (var10000 != 0) {
               return false;
            }

            double var7;
            var10000 = (var7 = var1 - (this.H + this.y - 38)) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
         }

         if (var10000 >= 0) {
            this.v();
            if (!var6) {
               return true;
            }
         }

         pm.this.w(this.e);
         return true;
      }

      @Override
      public boolean key(int var1) {
         boolean var2 = mz.Y;
         int var10000 = var1;
         if (!var2) {
            if (var1 == 32) {
               this.v();
               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == 257) {
               pm.this.w(this.e);
               return true;
            }

            var10000 = 0;
         }

         return (boolean)(var10000 != 0);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
