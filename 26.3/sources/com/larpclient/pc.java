package com.larpclient;

import com.larpclient.update.UpdateConsentKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;

final class pc extends pz {
   private String Z = b(27004, -17511);
   private boolean g3;
   private final Map<ab, BooleanSupplier> b = new IdentityHashMap<>();
   private am t;
   private am i;
   private am ge;
   private final UpdateConsentKeys gW = new UpdateConsentKeys();
   private final List<pc.k> D = new ArrayList<>();
   private final sk C = new sk(0.0);
   private ho.g gU;
   private final Map<am, ho.g> z = new LinkedHashMap<>();
   private com.larpclient.module.z gz;
   private com.larpclient.module.z gr;
   private com.larpclient.module.z n;
   private com.larpclient.module.q u;
   private com.larpclient.module.i gK;
   private static  String[] cb;
   private static  String[] db;

   void E(ho.g var1) {
      this.gU = var1;
   }

   pc() {
      super(b(27004, -17511));
   }

   boolean N() {
      return this.Z.equals(b(26942, 3226));
   }

   void e(String var1) {
      this.Z = var1;
   }

   @Override
   protected void build() {
      java.lang.String var9 = null;
      int var10 = 0;
      boolean var1;
      pc var8;
      String var11;
      label93: {
         boolean var10000 = mz.Y;
         this.A();
         var1 = var10000;
         this.D.clear();
         this.z.clear();
         this.b.clear();
         var8 = this;
         pc var10001 = this;
         if (!var1) {
            this.gz = this.gr = this.n = null;
            this.u = null;
            this.gK = null;
            this.t = this.i = this.ge = null;
            var8 = this;
            if (this.Z.equals(b(27004, -17511))) {
               var11 = b(26928, -14976);
               break label93;
            }

            var10001 = this;
         }

         var11 = var10001.Z;
      }

      var8.q = var11;
      String[] var2 = new String[]{b(27004, -17511), b(27005, 16461), b(26992, 6472), b(27006, 4131)};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            var9 = var2[var4];
            if (var1) {
               break;
            }

            String var5 = var9;
            var11 = var5;
            if (!var1) {
               var11 = var5.equals(b(27004, -17511)) ? b(26894, -14078) : var5;
            }

            this.X(var11, this.Z.equals(var5), () -> {
               boolean var2x = mz.Y;
               pc var10000x = this;
               if (!var2x) {
                  if (this.Z.equals(var5)) {
                     return;
                  }

                  this.Z = var5;
                  this.N = 0;
                  this.I();
                  gw.C(b(26966, -32163), b(26960, 16591), var5);
                  var10000x = this;
               }

               var10000x.build();
            });
            var4++;
            if (!var1) {
               continue;
            }
         }

         var9 = this.Z;
         break;
      }

      String var6 = var9;
      var10 = -1;
      label77:
      if (!var1) {
         byte var7 = -1;
         switch (var6.hashCode()) {
            case -1788375783:
               var10 = (var6.equals(b(27004, -17511)) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 0;
               if (!var1) {
                  break;
               }
            case 71895:
               var10 = (var6.equals(b(27005, 16461)) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 1;
               if (!var1) {
                  break;
               }
            case 487334413:
               var10 = (var6.equals(b(26925, 14567)) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (var10 == 0) {
                  break;
               }

               var7 = 2;
               if (!var1) {
                  break;
               }
            case 1430223018:
               var10 = (var6.equals(b(27006, 4131)) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (var10 != 0) {
                  var7 = 3;
               }
         }

         var10 = var7;
      }

      switch (var10) {
         case 0:
            this.l();
            if (!var1) {
               break;
            }
         case 1:
            this.Q();
            if (!var1) {
               break;
            }
         case 2:
            this.z();
            if (!var1) {
               break;
            }
         case 3:
            this.w();
            if (var1) {
               throw new IllegalStateException(b(26893, 3500));
            }
            break;
         default:
            throw new IllegalStateException(b(26893, 3500));
      }
   }

   private void z() {
      boolean var10000 = mz.Y;
      this.g(b(26918, 24896), () -> this.x.client().getUser().getName());
      boolean var1 = var10000;
      this.g(b(27064, 4709), () -> {
         boolean var0 = mz.Y;
         if (!com.larpclient.auth.v.I()) {
            return b(27000, -11838);
         }

         String var1x = mz.C();
         String var10000x = var1x;
         if (!var0) {
            var10000x = var1x.isBlank() ? b(26881, -31821) : var1x;
         }

         return var10000x;
      });
      var10000 = mz.D();
      if (!var1) {
         if (var10000) {
            am var2 = new am(b(26965, 30061), () -> mz.b(this.x.screen()));
            var2.R = true;
            var2.x = 24;
            this.A(var2);
         }

         var10000 = mz.h();
      }

      if (var10000) {
         this.A(new a0(b(27049, 28377)));
         com.larpclient.module.q var3 = new com.larpclient.module.q(b(27048, 24145), b(26943, -8409), mz.c().Y);
         var3.h(var1x -> {
            if (!mz.c(var1x)) {
               var3.setValue(mz.c().Y);
            }
         });
         this.A(new ac(var3));
      }
   }

   private void w() {
      this.gW.begin(this::r);
      this.g(b(26947, -16984), () -> rd.p);
      this.g(b(26950, -28488), mz::F);
      this.b.put(this.o.getLast(), () -> {
         boolean var0 = mz.Y;
         boolean var10000 = mz.F().isEmpty();
         if (!var0) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.g(b(26934, -26963), mz::j);
      kz var1 = mz.c();
      com.larpclient.module.q var2 = new com.larpclient.module.q(b(27044, 26831), b(27065, 11918), var1.d);
      var2.h(var2x -> {
         if (!mz.b(var2x)) {
            var2.setValue(var1.d);
         }
      });
      this.A(new ac(var2));
      Object var3 = new Object();
      this.t = this.m(var3, mz::G);
      this.i = this.m(var3, mz::s);
      this.ge = this.m(var3, mz::n);
      this.ge.h = b(26936, -30275);
      this.b.put(this.ge, mz::W);
      this.n();
      this.O(mz::O);
      this.b.put(this.o.getLast(), () -> {
         boolean var0 = mz.Y;
         boolean var10000 = mz.O().isEmpty();
         if (!var0) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.A(new a0(b(26963, 215), () -> {
         boolean var0 = mz.Y;
         boolean var10000 = mz.Q().isEmpty();
         if (!var0) {
            var10000 = !var10000;
         }

         return var10000;
      }));
      this.O(mz::Q);
      this.b.put(this.o.getLast(), () -> {
         boolean var0 = mz.Y;
         boolean var10000 = mz.Q().isEmpty();
         if (!var0) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   private am m(Object var1, Runnable var2) {
      am var3 = new am("", var2);
      var3.R = true;
      var3.E = var1;
      var3.x = 24;
      this.A(var3);
      return var3;
   }

   private void n() {
      boolean var1 = mz.Y;
      pc var10000 = this;
      if (!var1) {
         if (this.t == null) {
            return;
         }

         this.t.h = mz.y$String();
         this.t.J = mz.L();
         this.i.h = mz.U();
         var10000 = this;
      }

      var10000.i.J = mz.J();
   }

   private boolean r(int var1) {
      return gk.A(this.x.client().getWindow(), var1);
   }

   @Override
   protected boolean componentShown(ab var1) {
      boolean var2;
      label35: {
         boolean var10000 = mz.Y;
         BooleanSupplier var3 = this.b.get(var1);
         var2 = var10000;
         BooleanSupplier var4 = var3;
         if (!var2) {
            if (var3 == null) {
               break label35;
            }

            var4 = var3;
         }

         var10000 = var4.getAsBoolean();
         if (var2) {
            return var2 ? var10000 : var10000;
         }

         if (!var10000) {
            return false;
         }
      }

      boolean var6 = super.componentShown(var1);
      return var2 ? var6 : var6;
   }

   private void D(Runnable var1) {
      var1.run();
      mz.K();
   }

   private void j(String var1, String var2, ab... var3) {
      a1 var5 = new a1(var1, var2);
      this.A(var5);
      ab[] var6 = var3;
      int var7 = var6.length;
      int var8 = 0;
      boolean var4 = mz.Y;

      while (true) {
         if (var8 < var7) {
            ab var9 = var6[var8];
            if (var4) {
               break;
            }

            ab var11;
            label22: {
               var11 = var9;
               if (!var4) {
                  if (!(var9 instanceof ac)) {
                     var11 = var9;
                     break label22;
                  }

                  var11 = var9;
               }

               ac var10 = (ac)var11;
               var11 = var10.i();
            }

            this.A(var11);
            var8++;
            if (!var4) {
               continue;
            }
         }

         this.D.add(new pc.k(var5, List.of(var3)));
         break;
      }
   }

   private void l() {
      kz var2 = mz.c();
      this.j(b(26915, 14685), b(26998, -15057), new ax(() -> var2.h, var2x -> this.D(() -> var2.h = var2x)));
      com.larpclient.module.f var3 = new com.larpclient.module.f(b(26974, 8272), b(26884, 24343), mk.W);
      var3.h(var0 -> mk.W = var0);
      com.larpclient.module.f var4 = new com.larpclient.module.f(b(26971, -3084), b(26979, 17109), mk.x);
      var4.h(var0 -> mk.x = var0);
      am var5 = new am(b(26944, 4673), () -> {
         mk.W = -1381654;
         mk.x = -6250336;
         this.build();
      });
      var5.K = true;
      com.larpclient.module.q var6 = new com.larpclient.module.q(b(26890, -26238), b(26982, -4925), var2.i);
      var6.h(var2x -> this.D(() -> var2.i = var2x));
      this.j(b(27003, 20900), b(26949, -23270), new az(var1x -> {
         mk.W = var1x;
         var3.setValue(var1x);
      }), new ac(var3), new ac(var4), new ac(var6), var5);
      com.larpclient.module.i var7 = new com.larpclient.module.i(b(26927, -21112), b(26901, 28594), var2.M, q1.v.toArray(String[]::new));
      var7.h(var2x -> this.D(() -> var2.M = var2x));
      com.larpclient.module.i var8 = new com.larpclient.module.i(b(26990, -12379), b(26910, -19150), var2.I, kz.y.toArray(String[]::new));
      var8.h(var2x -> this.D(() -> var2.I = var2x));
      com.larpclient.module.z var9 = new com.larpclient.module.z(b(27058, 8403), b(26986, -29407), var2.ZF, 100.0, 1000.0, 10.0);
      var9.h(var2x -> this.D(() -> var2.ZF = var2x.intValue()));
      this.j(b(26920, -22835), b(27057, -4161), new ac(var7), new ac(var8), new ac(var9));
      com.larpclient.module.z var10 = new com.larpclient.module.z(b(26913, 4341), b(27062, -12436), var2.N * 100.0, 0.0, 100.0, 1.0);
      var10.h(var2x -> this.D(() -> var2.N = var2x / 100.0));
      this.j(b(26896, 7198), b(27068, 22337), new ac(var10));
      com.larpclient.module.i var11 = new com.larpclient.module.i(b(26885, -15645), b(26984, 19364), var2.X, kz.r.toArray(String[]::new));
      var11.h(var2x -> this.D(() -> var2.X = var2x));
      com.larpclient.module.z var12 = new com.larpclient.module.z(b(26907, 10688), b(26897, 15472), var2.J * 100.0, 0.0, 90.0, 1.0);
      boolean var10000 = mz.Y;
      var12.h(var2x -> this.D(() -> var2.J = var2x / 100.0));
      com.larpclient.module.z var13 = new com.larpclient.module.z(b(26909, 23459), b(26995, 9635), var2.Zr, 0.0, 4.0, 1.0);
      var13.h(var2x -> this.D(() -> var2.Zr = var2x.intValue()));
      com.larpclient.module.i var14 = new com.larpclient.module.i(b(26941, 20267), b(26951, -7489), var2.F, kz.Zz.toArray(String[]::new));
      var14.h(var2x -> this.D(() -> var2.F = var2x));
      this.j(b(27002, -24861), b(27053, -9809), new ac(var11), new ac(var12), new ac(var13), new ap(var14));
      com.larpclient.module.i var15 = new com.larpclient.module.i(b(26912, -7083), b(27070, 28131), var2.Q, kz.f.toArray(String[]::new));
      var15.h(var2x -> this.D(() -> var2.Q = var2x));
      com.larpclient.module.i var16 = new com.larpclient.module.i(b(26996, -1908), b(26930, 1798), var2.W, kz.p.toArray(String[]::new));
      var16.h(var2x -> this.D(() -> var2.W = var2x));
      com.larpclient.module.i var17 = new com.larpclient.module.i(b(26945, 7107), b(26962, 30356), var2.j, kz.k.toArray(String[]::new));
      var17.h(var2x -> this.D(() -> var2.j = var2x));
      com.larpclient.module.i var18 = new com.larpclient.module.i(b(26958, -2863), b(26967, 8524), var2.Zb, kz.g.toArray(String[]::new));
      boolean var1 = var10000;
      var18.h(var2x -> this.D(() -> var2.Zb = var2x));
      com.larpclient.module.z var19 = new com.larpclient.module.z(b(26959, 29661), b(27071, -12291), var2.Zg * 100.0, 0.0, 200.0, 5.0);
      var19.h(var2x -> this.D(() -> var2.Zg = var2x / 100.0));
      com.larpclient.module.q var20 = new com.larpclient.module.q(b(26926, -6008), b(26880, 27091), var2.G);
      var20.h(var2x -> this.D(() -> var2.G = var2x));
      com.larpclient.module.q var21 = new com.larpclient.module.q(b(26889, 3452), b(26955, 11497), var2.ZR);
      var21.h(var2x -> this.D(() -> var2.ZR = var2x));
      com.larpclient.module.q var22 = new com.larpclient.module.q(b(26911, -4614), b(26899, -14055), var2.Z);
      var22.h(var2x -> this.D(() -> var2.Z = var2x));
      this.j(
         b(26902, 18484),
         b(27055, -2619),
         new ac(var15),
         new ac(var16),
         new ac(var17),
         new ac(var18),
         new ac(var19),
         new ac(var20),
         new ac(var21),
         new ac(var22)
      );
      com.larpclient.module.z var23 = new com.larpclient.module.z(b(26938, 26092), b(26904, -546), bk.t, 0.0, 2.0, 0.05);
      var23.h(var0 -> bk.t = var0.floatValue());
      com.larpclient.module.z var24 = new com.larpclient.module.z(b(26895, 32466), b(26900, 31791), bk.Y, 0.5, 3.0, 0.1);
      var24.h(var0 -> bk.Y = var0.floatValue());
      this.j(b(27069, -23094), b(26989, -24980), new ac(var23), new ac(var24));
      com.larpclient.module.h var25 = new com.larpclient.module.h(b(26887, 9166), b(26888, -30568), 344).v();
      var25.g(mz.g());
      var25.h(mz::J);
      com.larpclient.module.z var26 = new com.larpclient.module.z(b(26931, 29769), b(26961, -27370), var2.v * 100.0, 50.0, 200.0, 5.0);
      var26.h(var2x -> this.D(() -> var2.v = var2x / 100.0));
      am var27 = new am(b(26898, 9451), () -> var26.Q(80.0));
      var27.K = true;
      this.j(b(26969, -3044), b(26905, 14697), new ac(var25), new ac(var26), var27);
      com.larpclient.module.q var28 = new com.larpclient.module.q(b(27056, -1322), b(27054, 13170), var2.b);
      var28.h(var2x -> {
         this.D(() -> var2.b = var2x);
         gw.C(b(26906, -12654), b(27001, -2599), var2x ? b(26977, 14260) : b(26997, -20818));
      });
      this.j(b(26882, -3313), b(26940, -31072), new ac(var28));
      if (mz.Z()) {
         com.larpclient.module.h var29;
         label17: {
            var29 = new com.larpclient.module.h(b(26903, 11747), b(27067, -6450), var2.H).v();
            if (!var1) {
               var29.h(var3x -> {
                  boolean var4x = mz.Y;
                  if (q_.L(var3x)) {
                     this.D(() -> var2.H = var3x);
                     gw.C(b(27063, 5255), b(26972, -16528), var3x);
                     if (!var4x) {
                        return;
                     }
                  }

                  var29.g(47);
               });
               if (!mz.q$Z()) {
                  break label17;
               }

               this.j(b(26948, 16892), b(27007, -26279), new ac(var29));
            }

            if (!var1) {
               return;
            }
         }

         com.larpclient.module.q var30 = new com.larpclient.module.q(b(26948, 16892), b(26935, -16329), false);
         var30.h(var0 -> {
            boolean var1x = mz.Y;
            boolean var10000x = var0;
            if (!var1x) {
               if (!var10000x) {
                  return;
               }

               var10000x = true;
            }

            mz.i(var10000x);
         });
         this.j(b(26948, 16892), b(27052, 8123), new ac(var30), new ac(var29));
      }
   }

   private static int w(int var0, int var1) {
      boolean var2 = mz.Y;
      int var10000 = var1;
      if (!var2) {
         if (var1 != 3) {
            return var0 % var1;
         }

         var10000 = var0;
      }

      if (!var2) {
         switch (var10000) {
            case 0:
            case 5:
            case 8:
               var10000 = 0;
               break;
            case 1:
            case 4:
            case 6:
            case 9:
               var10000 = 1;
               break;
            case 2:
            case 3:
            case 7:
            default:
               var10000 = 2;
         }
      }

      return var10000;
   }

   private static int d(int[] var0) {
      int var2 = 0;
      boolean var1 = mz.Y;
      int var3 = 1;

      int var10000;
      while (true) {
         if (var3 < var0.length) {
            var10000 = var0[var3];
            if (var1) {
               break;
            }

            label21: {
               if (!var1) {
                  if (var10000 >= var0[var2]) {
                     break label21;
                  }

                  var10000 = var3;
               }

               var2 = var10000;
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   @Override
   protected boolean layoutCustomContent() {
      com.larpclient.pc var23 = null;
      boolean var1 = mz.Y;
      int var10000 = (this.Z.equals(b(27004, -17511)) ? 1 : 0);
      if (!var1) {
         label127:
         if (var10000 != 0) {
            pc var21 = this;
            if (!var1) {
               if (this.D.isEmpty()) {
                  break label127;
               }

               var21 = this;
            }

            int var2;
            label117: {
               var2 = var21.a - this.f - 16;
               var10000 = var2;
               if (!var1) {
                  if (var2 >= 470) {
                     var10000 = 3;
                     break label117;
                  }

                  var10000 = var2;
               }

               if (!var1) {
                  var10000 = var10000 >= 320 ? 2 : 1;
               }
            }

            int var3;
            int[] var4;
            int[] var5;
            label111: {
               label110: {
                  var3 = var10000;
                  var4 = new int[var3];
                  var5 = new int[var3];
                  if (!var1) {
                     if (var3 != 3) {
                        break label110;
                     }

                     var5[0] = (var2 - 16) * 31 / 100;
                     var5[1] = (var2 - 16) * 38 / 100;
                     var5[2] = var2 - 16 - var5[0] - var5[1];
                  }

                  if (!var1) {
                     break label111;
                  }
               }

               Arrays.fill(var5, Math.max(1, (var2 - 8 * (var3 - 1)) / var3));
            }

            this.L = 0;
            int[] var6 = new int[this.D.size()];
            int var7 = 0;

            while (true) {
               if (var7 < this.D.size()) {
                  var23 = this;
                  if (var1) {
                     break;
                  }

                  pc.k var8 = this.D.get(var7);
                  var10000 = var3;
                  if (!var1) {
                     var10000 = var3 == 3 ? w(var7, var3) : d(var4);
                  }

                  int var9 = var10000;
                  var6[var7] = var9;
                  var8.panel.x = 40 + var8.controls.stream().mapToInt(var0 -> var0.x + 4).sum();
                  var4[var9] += var8.panel.x + 8;
                  this.L = Math.max(this.L, var4[var9] - 8);
                  var7++;
                  if (!var1) {
                     continue;
                  }
               }

               this.N = Math.clamp(this.N, 0, Math.max(0, this.L - (this.P - this.g)));
               var23 = this;
               break;
            }

            var7 = (int)Math.round(var23.C.L(this.N, 150));
            Arrays.fill(var4, 0);
            int var18 = 0;

            while (true) {
               if (var18 < this.D.size()) {
                  pc.k var19 = this.D.get(var18);
                  int var10 = var6[var18];
                  var10000 = this.f;
                  if (var1) {
                     break;
                  }

                  int var11 = this.f + 8;
                  int var12 = 0;

                  int var10001;
                  label86: {
                     while (var12 < var10) {
                        var10000 = var11;
                        var10001 = var5[var12] + 8;
                        if (var1) {
                           break label86;
                        }

                        var11 += var10001;
                        var12++;
                        if (var1) {
                           break;
                        }
                     }

                     var12 = this.g + var4[var10] - var7;
                     var19.panel.bounds(var11, var12, var5[var10]);
                     var10000 = var12;
                     var10001 = 36;
                  }

                  int var13 = var10000 + var10001;

                  label75: {
                     for (ab var15 : var19.controls) {
                        if (var1) {
                           break label75;
                        }

                        var15.bounds(var11 + 6, var13, Math.max(1, var5[var10] - 12));
                        if (!var1) {
                           if (var15 instanceof ac var16) {
                              var16.t(this.d.top() + 12, this.P);
                           }

                           var13 += var15.x + 4;
                        }

                        if (var1) {
                           break;
                        }
                     }

                     var4[var10] += var19.panel.x + 8;
                     var18++;
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var10000 = 1;
               break;
            }

            return (boolean)(var10000 != 0);
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   private void Q() {
      boolean var1;
      String var14;
      label72: {
         var1 = mz.Y;
         pc var10001 = this;
         if (!var1) {
            if (this.gU == null) {
               var14 = b(26976, -19503);
               break label72;
            }

            var10001 = this;
         }

         var14 = "HUD / " + ho.I(var10001.gU.k);
      }

      this.q = var14;
      pc var10000 = this;
      if (!var1) {
         if (this.gU == null) {
            this.F(b(27066, -4625), () -> this.x.openHudEditor());
            this.text(b(26991, -1619));
            Iterator var6 = ho.w().iterator();

            while (true) {
               if (var6.hasNext()) {
                  ho.g var9 = (ho.g)var6.next();
                  am var12 = this.F(ho.I(var9.k), () -> {
                     this.gU = var9;
                     this.N = 0;
                     this.I();
                     this.build();
                  });
                  var12.e = ho.s(var9);
                  var12.U = true;
                  var12.x = 34;
                  var12.v = ho.m(var9);
                  if (var1) {
                     break;
                  }

                  var12.l = () -> {
                     boolean var1x = mz.Y;
                     boolean var10001x = ho.m(var9);
                     if (!var1x) {
                        var10001x = !var10001x;
                     }

                     ho.o(var9, var10001x);
                     gw.a(b(26964, 15404), b(26892, -15664), var9.k, ho.m(var9));
                  };
                  this.z.put(var12, var9);
                  if (!var1) {
                     continue;
                  }
               }

               this.A(new a0(b(27060, 25806)));
               break;
            }

            com.larpclient.module.q var7 = new com.larpclient.module.q(b(27051, -29965), b(27050, -11539), m1.H.snapping());
            var7.h(var0 -> m1.H = new m1.h(m1.H.panel(), m1.H.collapsed(), var0, m1.H.grid()));
            this.A(new ac(var7));
            com.larpclient.module.q var10 = new com.larpclient.module.q(b(26924, 32275), b(26929, -7990), m1.H.grid());
            var10.h(var0 -> m1.H = new m1.h(m1.H.panel(), m1.H.collapsed(), m1.H.snapping(), var0));
            this.A(new ac(var10));
            return;
         }

         var10000 = this;
      }

      ho.g var2 = var10000.gU;
      var2.T(this.width, this.height);
      this.F(b(26946, -18865), () -> {
         this.gU = null;
         this.N = 0;
         this.I();
         this.build();
      });
      this.text(ho.s(var2) + ". Visibility restores the required module and content toggle.");
      this.u = new com.larpclient.module.q(b(26993, 26142), b(26981, -4858), ho.m(var2));
      this.u.h(var2x -> {
         if (!this.g3) {
            ho.o(var2, var2x);
         }
      });
      this.gz = new com.larpclient.module.z("X", b(26932, 16822), var2.Q(this.width), 0.0, this.width, 1.0);
      this.gr = new com.larpclient.module.z("Y", b(26923, 695), var2.s(this.height), 0.0, this.height, 1.0);
      this.gz.h(var2x -> {
         if (!this.g3) {
            var2.S(var2x.intValue(), var2.s(this.height), this.width, this.height);
         }
      });
      this.gr.h(var2x -> {
         if (!this.g3) {
            var2.S(var2.Q(this.width), var2x.intValue(), this.width, this.height);
         }
      });
      this.n = new com.larpclient.module.z(b(26985, 5484), b(26908, 4164), var2.T(), 0.5, 2.5, 0.05);
      this.n.h(var2x -> {
         if (!this.g3) {
            var2.d(var2x);
         }
      });
      this.gK = new com.larpclient.module.i(
         b(26939, -12124),
         b(26968, 7779),
         I(var2),
         b(26999, -14343),
         b(26953, 17882),
         b(26933, -31434),
         b(26937, -12532),
         b(26886, 15550),
         b(26978, 18239),
         b(27059, 23534),
         b(26983, 11698),
         b(26970, -5780),
         b(26883, 29860)
      );
      this.gK.h(var2x -> {
         boolean var3 = mz.Y;
         int var10000x = (this.g3 ? 1 : 0);
         if (!var3) {
            if (this.g3) {
               return;
            }

            var10000x = (var2x.equals(b(26999, -14343)) ? 1 : 0);
         }

         if (!var3) {
            if (var10000x != 0) {
               return;
            }

            var10000x = this.gK.e().indexOf(var2x) - 1;
         }

         int var4x = var10000x;
         m1.c.put(var2.k, new m1.z(var4x % 3 * 0.5, var4x / 3 * 0.5));
      });
      this.A(new a0(b(26954, -23819)));

      for (com.larpclient.module.p var4 : List.of(this.u, this.gz, this.gr, this.n, this.gK)) {
         this.A(new ac(var4));
         if (var1) {
            break;
         }
      }

      List var8 = ho.u(var2);
      List var13 = var8;
      if (!var1) {
         if (!var8.isEmpty()) {
            this.A(new a0(b(26956, 7929)));
         }

         var13 = var8;
      }

      Iterator var11 = var13.iterator();

      while (true) {
         if (var11.hasNext()) {
            com.larpclient.module.p var5 = (com.larpclient.module.p)var11.next();
            if (var1) {
               break;
            }

            this.A(new ac(var5, true));
            if (!var1) {
               continue;
            }
         }

         if (var2.k.equals(b(26994, 15937))) {
            this.F(b(26988, 14929), () -> {
               var2.Z();
               this.build();
            });
         }

         this.F(b(26987, -8921), () -> {
            var2.O();
            this.build();
         });
         break;
      }
   }

   private static String I(ho.g var0) {
      boolean var10000 = mz.Y;
      m1.z var2 = m1.c.get(var0.k);
      boolean var1 = var10000;
      m1.z var5 = var2;
      if (!var1) {
         if (var2 == null) {
            String var8 = var0.k;
            if (!var1) {
               var8 = var0.k.equals(b(26952, -13632)) ? b(26916, -31204) : b(26921, -5053);
            }

            return var8;
         }

         var5 = var2;
      }

      int var3 = (int)Math.round(var5.x() * 2.0);
      int var4 = (int)Math.round(var2.y() * 2.0);
      m1.z var6 = var2;
      if (!var1) {
         if (!(Math.abs(var2.x() - var3 * 0.5) < 0.001)) {
            return b(26999, -14343);
         }

         var6 = var2;
      }

      if (var1) {
         return (String)var6;
      } else {
         return Math.abs(var6.y() - var4 * 0.5) < 0.001
            ? List.of(
                  b(26975, 15050),
                  b(26957, -19028),
                  b(27061, -6234),
                  b(26919, 2287),
                  b(26978, 18239),
                  b(26980, 16090),
                  b(26914, 24993),
                  b(26891, -30671),
                  b(26922, -18498)
               )
               .get(var4 * 3 + var3)
            : b(26999, -14343);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected void renderExtra(GuiGraphicsExtractor var1, int var2, int var3) {
      boolean var4 = mz.Y;
      pc var10000 = this;
      if (!var4) {
         if (this.Z.equals(b(27006, 4131))) {
            this.gW.reconcile(this::r);
         }

         var10000 = this;
      }

      Iterator var5 = var10000.z.entrySet().iterator();

      while (true) {
         if (var5.hasNext()) {
            Entry var6 = (Entry)var5.next();
            if (var4) {
               break;
            }

            ((am)var6.getKey()).v = ho.m((ho.g)var6.getValue());
            ((am)var6.getKey()).e = ho.s((ho.g)var6.getValue());
            if (!var4) {
               continue;
            }
         }

         var10000 = this;
         if (!var4) {
            if (this.gU == null) {
               break;
            }

            var10000 = this;
         }

         if (!var4) {
            if (var10000.gz == null) {
               break;
            }

            this.g3 = true;
            boolean var9 = false /* VF: Semaphore variable */;

            try {
               var9 = true;
               this.gz.Q((double)this.gU.Q(this.width));
               this.gr.Q((double)this.gU.s(this.height));
               this.n.Q(this.gU.T());
               this.u.setValue(ho.m(this.gU));
               this.gK.setValue(I(this.gU));
               var9 = false;
            } finally {
               if (var9) {
                  this.g3 = false;
               }
            }

            var10000 = this;
         }

         var10000.g3 = false;
         return;
      }
   }

   @Override
   protected void layout() {
      int var2;
      label14: {
         boolean var10000 = mz.Y;
         this.n();
         super.layout();
         boolean var1 = var10000;
         pc var10001 = this;
         if (!var1) {
            if (this.Z.equals(b(26917, -8928))) {
               var2 = this.d.right();
               break label14;
            }

            var10001 = this;
         }

         var2 = Math.min(var10001.d.right(), this.f + 440);
      }

      this.a = var2;
      this.N();
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      boolean var3 = mz.Y;
      if (!var3) {
         if (var2) {
            if (var3) {
               return super.mouseClicked(var1, var2);
            }

            if (this.t != null) {
               boolean var5 = this.t.contains(var1.x(), var1.y());
               if (var3) {
                  return var5;
               }

               if (var5) {
                  return true;
               }

               var5 = this.i.contains(var1.x(), var1.y());
               if (var3) {
                  return var5;
               }

               if (var5) {
                  return true;
               }

               if (var3) {
                  return super.mouseClicked(var1, var2);
               }

               if (this.ge.contains(var1.x(), var1.y())) {
                  return true;
               }
            }
         }

         return super.mouseClicked(var1, var2);
      } else {
         return var2;
      }
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      boolean var2 = mz.Y;
      pc var10000 = this;
      if (!var2) {
         if (this.Z.equals(b(26973, -30538))) {
            if (var2) {
               return super.keyPressed(var1);
            }

            if (!this.gW.press(gk.t(var1))) {
               return true;
            }
         }

         var10000 = this;
      }

      return var10000.keyPressed(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private record k(a1 panel, List<ab> controls) {
   }
}
