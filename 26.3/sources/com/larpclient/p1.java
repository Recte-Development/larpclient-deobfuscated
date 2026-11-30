package com.larpclient;

import com.larpclient.module.Module;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;

public final class p1 extends pa implements ga {
   private final Screen i;
   private final List<am> d;
   private final List<am> R;
   private final Map<am, Module> q;
   private final Map<am, aj> n;
   private final Map<am, a0> h;
   private int a;
   private boolean f;
   private boolean r;
   private long P;
   private final p0 L;
   private final pc m;
   private pp j;
   private pz u;
   private kk t;
   private au o;
   private q4 E;
   private int V;
   private Module D;
   private String W;
   private String v;
   private String Y;
   private boolean I;
   private boolean X;
   private boolean b;
   private static p1 y;
   private Object g;
   private br T;
   private int J;
   private int p;
   private double c;
   private double B;
   private boolean Z;
   private boolean K;
   private boolean O;
   private final sk e;
   private final sk F;
   private a_ M;
   private am z;
   private am l;
   private am w;
   private am H;
   private final kv Xd;
   private final sk x;
   private final sk U;
   private final sk N;
   private final sk S;
   private boolean X1;
   private boolean X8;
   private boolean A;
   private ra C;
   private final Matrix3x2f Q;
   private static  String[] ab;
   private static  String[] bb;

   public p1() {
      this(null);
   }

   public p1(Screen var1) {
      p1 var3;
      q4 var4;
      label14: {
         super(a(-22557, -30836));
         this.d = new ArrayList<>();
         this.R = new ArrayList<>();
         this.q = new IdentityHashMap<>();
         boolean var10000 = mz.Y;
         this.n = new IdentityHashMap<>();
         this.h = new IdentityHashMap<>();
         this.L = new p0();
         boolean var2 = var10000;
         this.m = new pc();
         var3 = this;
         String var10001 = a(-22543, 20534);
         if (!var2) {
            this.W = var10001;
            this.v = "";
            this.Y = "";
            this.B = 1.0;
            this.e = new sk(0.0);
            this.F = new sk(1.0);
            this.Xd = new kv();
            this.x = new sk(0.0);
            this.U = new sk(0.0);
            this.N = new sk(0.0);
            this.S = new sk(0.0);
            this.Q = new Matrix3x2f();
            this.i = var1;
            var3 = this;
            if (mz.c().w) {
               var4 = q4.q;
               break label14;
            }

            var10001 = m1.g;
         }

         var4 = q4.F(var10001);
      }

      var3.E = var4;
   }

   public void w() {
      this.C = new ra();
   }

   public static p1 y(Screen var0, String var1, boolean var2) {
      boolean var10000 = mz.Y;
      p1 var4 = new p1(var0);
      boolean var3 = var10000;
      var4.Z = true;
      if (!var3) {
         var4.W = a(-22535, -20948);
         var4.j = new pp(var4);
         if (var1 != null) {
            var4.j.D.E = var1;
         }

         var4.j.b = var2;
      }

      return var4;
   }

   public static p1 v(Screen var0) {
      p1 var1 = y(var0, null, false);
      var1.I = true;
      return var1;
   }

   public static p1 P(Screen var0, String var1) {
      p1 var2 = new p1(var0);
      var2.Z = true;
      var2.W = a(-22556, 21499);
      var2.m.e(var1);
      return var2;
   }

   public static p1 M(Screen var0, ho.g var1) {
      p1 var2 = P(var0, a(-22584, -23947));
      var2.m.E(var1);
      return var2;
   }

   @Override
   public Minecraft client() {
      return this.minecraft;
   }

   @Override
   public Screen screen() {
      return this;
   }

   @Override
   public int viewportWidth() {
      return this.width;
   }

   @Override
   public int viewportHeight() {
      return this.height;
   }

   @Override
   public boolean embeds(pz var1) {
      return this.u == var1;
   }

   @Override
   public void onClose() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         if (this.K) {
            return;
         }

         var10000 = this;
      }

      label48: {
         label49: {
            if (!var1) {
               if (var10000.u != null) {
                  this.u.suspend();
               }

               this.L.R();
               bf.b(bf.z.R);
               this.K = true;
               this.x.L(0.0, this.s());
               if (var1) {
                  break label49;
               }

               var10000 = this;
            }

            if (mz.b(var10000)) {
               return;
            }

            this.g = this.minecraft.level;
            y = this;
            var10000 = this;
            if (var1) {
               break label48;
            }

            this.T = this.k();
         }

         if (mz.U(this.i) && !mz.c().b) {
            gw.C(a(-22585, -31969), a(-22532, 25936));
            this.minecraft.gui.setScreen(new TitleScreen());
            if (!var1) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.minecraft.gui.setScreen(this.i);
   }

   private int s() {
      return mz.c().ZF;
   }

   private br k() {
      com.larpclient.p1 var10 = null;
      kz var2 = mz.c();
      String var3 = var2.I;
      boolean var1 = mz.Y;
      boolean var10000 = var3.equals(a(-22553, 2822));
      if (!var1) {
         if (var10000) {
            return null;
         }

         var10000 = var2.a;
      }

      if (var10000) {
         ArrayList var4;
         float var5;
         var4 = new ArrayList();
         var5 = this.Q.m00();
         Vector2f var6 = this.Q.transformPosition(this.t.left(), this.t.top(), new Vector2f());
         var4.add(new br.l(var6.x, var6.y, this.t.width() * var5, this.t.height() * var5, mk.f * var5));
         var10 = this;
         label32:
         if (!var1) {
            if (this.D != null) {
               var10 = this;
               if (var1) {
                  break label32;
               }

               if (this.u == null) {
                  var10 = this;
                  if (var1) {
                     break label32;
                  }

                  if (this.t.detachedInspector()) {
                     var10 = this;
                     if (var1) {
                        break label32;
                     }

                     if (this.X$D() > 0.5) {
                        kk var7 = this.t.moduleInspector(this.c);
                        Vector2f var8 = this.Q.transformPosition(var7.inspectorX(), var7.top(), new Vector2f());
                        var4.add(new br.l(var8.x, var8.y, (var7.right() - var7.inspectorX()) * var5, var7.height() * var5, mk.f * var5));
                     }
                  }
               }
            }

            var10 = this;
         }

         Vector2f var9 = var10.Q.transformPosition(this.t.sidebarX(), this.t.top(), new Vector2f());
         var4.add(new br.l(var9.x, var9.y, 124.0F * var5, this.t.height() * var5, mk.f * var5));
         return br.h(var3, var4, this.s());
      } else {
         return null;
      }
   }

   public static boolean J() {
      return y != null;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void M(GuiGraphicsExtractor var0, float var1) {
      com.larpclient.br var15 = null;
      p1 var3 = y;
      boolean var2 = mz.Y;
      if (var3 != null) {
         br var5;
         label119: {
            Minecraft var4 = Minecraft.getInstance();
            var5 = var3.T;
            Minecraft var10000 = var4;
            if (!var2) {
               if (var4.gui.screen() != var3.i) {
                  break label119;
               }

               var10000 = var4;
            }

            if (!var2) {
               if (var10000.level != var3.g) {
                  break label119;
               }

               var10000 = var4;
            }

            label90:
            if (var10000.gui.overlay() == null) {
               p1 var14 = var3;
               if (!var2) {
                  if (var3.width != var0.guiWidth()) {
                     break label90;
                  }

                  var14 = var3;
               }

               if (!var2) {
                  if (var14.height != var0.guiHeight()) {
                     break label90;
                  }

                  var14 = var3;
               }

               label84:
               if (var14.o.equals(D(var4))) {
                  label105: {
                     label120: {
                        var15 = var5;
                        if (!var2) {
                           if (var5 == null) {
                              if (var3.x.r() <= 0.0) {
                                 break label84;
                              }
                              break label120;
                           }

                           var15 = var5;
                        }

                        if (var2) {
                           break label105;
                        }

                        if (var15.K()) {
                           break label84;
                        }
                     }

                     try {
                        var0.nextStratum();
                        var15 = var5;
                     } catch (RuntimeException var13) {
                        Q();
                        gw.F(a(-22552, 20280), a(-22573, 18528), var13);
                        return;
                     }
                  }

                  try {
                     if (var15 != null) {
                        kz var6 = mz.c();
                        mk.h var7 = mk.D(var6.h, var6.N, var6.i);
                        if (!var2) {
                           try {
                              K(var0, var0.guiWidth(), var0.guiHeight(), 1.0 - var5.S(), var6);
                           } catch (Throwable var11) {
                              if (!var2 && var7 != null) {
                                 try {
                                    var7.close();
                                 } catch (Throwable var10) {
                                    var11.addSuppressed(var10);
                                 }
                              }

                              throw var11;
                           }

                           if (var7 != null) {
                              var7.close();
                           }

                           var5.U(var0);
                        }

                        if (!var2) {
                           return;
                        }
                     }

                     var3.extractRenderState(var0, -10000, -10000, var1);
                  } catch (RuntimeException var12) {
                     Q();
                     gw.F(a(-22552, 20280), a(-22573, 18528), var12);
                  }

                  return;
               }
            }
         }

         if (var5 != null) {
            gw.a(a(-22552, 20280), a(-22576, 507), var5.K() ? a(-22588, -6578) : a(-22583, -4913));
         }

         Q();
      }
   }

   private static void Q() {
      label23: {
         boolean var0 = mz.Y;
         p1 var10000 = y;
         if (!var0) {
            if (y == null) {
               break label23;
            }

            var10000 = y;
         }

         if (!var0) {
            if (var10000.T == null) {
               break label23;
            }

            var10000 = y;
         }

         var10000.T = null;
         br.f();
      }

      y = null;
   }

   private static au D(Minecraft var0) {
      return au.paired(var0.getWindow(), mz.c().v);
   }

   protected void init() {
      com.larpclient.p1 var7 = null;
      double var13 = 0;
      int var10000 = (mz.Y ? 1 : 0);
      this.o = D(this.minecraft);
      boolean var1 = (boolean)(var10000 != 0);
      this.Q.set(this.o.transform());
      Q();
      var10000 = (this.Z ? 1 : 0);
      if (!var1) {
         if (!this.Z) {
            m1.n var2 = m1.y;
            p1 var5 = this;
            if (!var1) {
               this.W = var2.page();
               this.v = var2.query();
               this.J = var2.moduleScroll();
               this.D = mz.t(var2.module());
               this.D = sz.M(this.D, mz.i$ListModule(), mz.c());
               label135:
               if (this.D == null) {
                  String var6 = var2.module();
                  if (!var1) {
                     if (var6.isEmpty()) {
                        break label135;
                     }

                     var6 = a(-22552, 20280);
                  }

                  gw.C(var6, a(-22577, 28980), var2.module());
               }

               var5 = this;
            }

            label128:
            if (!var1) {
               if (var5.D != null) {
                  var5 = this;
                  if (var1) {
                     break label128;
                  }

                  if (this.v.isBlank()) {
                     var5 = this;
                     if (var1) {
                        break label128;
                     }

                     if (this.E != q4.q) {
                        this.E = q4.L(this.D);
                     }
                  }
               }

               var5 = this;
            }

            var5.Z = true;
         }

         var10000 = (q4.q().contains(this.E) ? 1 : 0);
      }

      if (!(var10000 != 0)) {
         this.E = q4.D;
      }

      var7 = this;
      label115:
      if (!var1) {
         if (this.D != null) {
            var7 = this;
            if (var1) {
               break label115;
            }

            if (!(this.D instanceof sz)) {
               var7 = this;
               if (var1) {
                  break label115;
               }

               if (mz.Y(this.D)) {
                  this.D = null;
               }
            }
         }

         var7 = this;
      }

      kk var11;
      label105: {
         p1 var10001 = this;
         if (!var1) {
            if (this.W.equals(a(-22543, 20534))) {
               var11 = this.O(this.D == null ? 0.0 : 1.0);
               break label105;
            }

            var10001 = this;
         }

         var11 = kk.calculate(var10001.o.width(), this.o.height());
      }

      var7.t = var11;
      this.X8 = this.t.catalog();
      this.K = false;
      this.x.r(this.C == null ? 0.0 : 1.0);
      sk var8 = this.x;
      if (!var1) {
         this.x.L(1.0, this.s());
         if (!this.X) {
            this.X = true;
            bf.b(bf.z.V);
         }

         this.O = false;
         var8 = this.U;
      }

      label98: {
         label97: {
            p1 var12 = this;
            if (!var1) {
               if (this.D == null) {
                  break label97;
               }

               var12 = this;
            }

            if (var12.W.equals(a(-22543, 20534))) {
               var13 = 1.0;
               break label98;
            }
         }

         var13 = 0.0;
      }

      var8.r(var13);
      if (!var1) {
         this.e.r(this.J);
         this.O();
         this.e.r(this.J);
         if (this.D != null) {
            label85: {
               p1 var9 = this;
               if (!var1) {
                  if (this.L.d == null) {
                     var10000 = m1.y.settingScroll();
                     break label85;
                  }

                  var9 = this;
               }

               var10000 = var9.L.N;
            }

            int var3 = var10000;
            this.L.s(this, this.t);
            this.L.D(this.D);
            this.L.N = var3;
            this.U.r(this.W.equals(a(-22543, 20534)) ? 1.0 : 0.0);
         }

         this.a();
         gw.a(
            a(-22552, 20280),
            a(-22579, -1026),
            this.width,
            this.height,
            this.minecraft.getWindow().getGuiScale(),
            this.o.width(),
            this.o.height(),
            this.o.scale(),
            this.W
         );
      }
   }

   private void a() {
      boolean var1;
      int var10001;
      var1 = mz.Y;
      String var2 = this.W;
      byte var3 = -1;
      var10001 = var2.hashCode();
      label67:
      if (!var1) {
         switch (var10001) {
            case -1679196847:
               var10001 = (var2.equals(a(-22548, 2814)) ? 1 : 0);
               if (var1) {
                  break label67;
               }

               if (var10001 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 1499275331:
               var10001 = (var2.equals(a(-22559, 24252)) ? 1 : 0);
               if (var1) {
                  break label67;
               }

               if (var10001 != 0) {
                  var3 = 1;
               }
         }

         var10001 = var3;
      }
      this.u = switch (var10001) {
         case 0 -> {
            p1 var5 = this;
            if (!var1) {
               if (this.j == null) {
                  this.j = new pp(this);
               }

               var5 = this;
            }

            yield var5.j;
         }
         case 1 -> this.m;
         default -> null;
      };
      p1 var10000 = this;
      if (!var1) {
         if (this.u != null) {
            this.u.s(this, this.t);
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.I) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.u != this.j) {
            return;
         }

         this.I = false;
         var10000 = this;
      }

      var10000.j.G(a(-22540, 26930));
   }

   private void A(String var1) {
      boolean var2 = mz.Y;
      p1 var10000 = this;
      if (!var2) {
         if (!this.W.equals(var1)) {
            bf.b(bf.z.K);
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.O) {
            this.D = null;
            this.O = false;
            this.U.r(0.0);
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.u != null) {
            this.u.suspend();
         }

         this.L.suspend();
         if (var2) {
            return;
         }

         this.W = var1;
         this.O();
         this.a();
         var10000 = this;
      }

      label35: {
         if (var10000.u == null) {
            var10000 = this;
            if (var2) {
               break label35;
            }

            if (this.D != null) {
               this.L.s(this, this.t);
               this.L.D(this.D);
            }
         }

         var10000 = this;
      }

      var10000.rememberView();
      gw.a(a(-22552, 20280), a(-22534, 13904), var1);
   }

   void L() {
      this.m.e(a(-22542, 3230));
      this.m.E(null);
      this.m.N = 0;
      this.A(a(-22559, 24252));
   }

   @Override
   public void openHudEditor() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         label20:
         if (this.minecraft.player != null) {
            var10000 = this;
            if (!var1) {
               if (this.minecraft.level == null) {
                  break label20;
               }

               this.rememberView();
               var10000 = this;
            }

            var10000.minecraft.gui.setScreen(new pm(this));
            return;
         }

         var10000 = this;
      }

      var10000.Y = a(-22558, 6063);
   }

   @Override
   public void closeSelection() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         if (this.D == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.O) {
            return;
         }

         bf.b(bf.z.O);
         this.O = true;
         this.L.R();
         var10000 = this;
      }

      var10000.U.L(0.0, 270);
   }

   private kk O(double var1) {
      boolean var3 = mz.Y;
      p1 var10000 = this;
      if (!var3) {
         if (this.D != null) {
            if (var3) {
               return kk.calculateModules(this.o.width(), this.o.height(), var1);
            }

            if (p0.t(this.D)) {
               return kk.calculateCatalog(this.o.width(), this.o.height(), var1);
            }
         }

         var10000 = this;
      }

      return kk.calculateModules(var10000.o.width(), this.o.height(), var1);
   }

   private void u() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         if (!this.O) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.U.r() != 0.0) {
            return;
         }

         this.D = null;
         this.O = false;
         var10000 = this;
      }

      var10000.L.suspend();
   }

   private void L(q4 var1) {
      p1 var5;
      label24: {
         boolean var10000 = mz.Y;
         boolean var3 = var1.m(this.E, () -> {
            boolean var2x = mz.Y;
            p1 var10000x = this;
            if (!var2x) {
               if (this.W.equals(a(-22543, 20534))) {
                  bf.b(bf.z.K);
               }

               var10000x = this;
            }

            var10000x.F.I(220);
            kz var3x = mz.c();
            if (var3x.w != (var1 == q4.q)) {
               var3x.w = var1 == q4.q;
               this.r = true;
               this.A();
            }

            this.E = var1;
            this.J = 0;
            this.e.r(0.0);
            this.D = null;
            this.O = false;
            this.v = "";
            this.A(a(-22543, 20534));
         });
         boolean var2 = var10000;
         boolean var4 = var3;
         if (!var2) {
            if (var3) {
               return;
            }

            var5 = this;
            if (var2) {
               break label24;
            }

            var4 = this.W.equals(a(-22543, 20534));
         }

         if (var4) {
            return;
         }

         var5 = this;
      }

      var5.A(a(-22543, 20534));
   }

   private void O() {
      com.larpclient.am var16 = null;
      byte var10000 = (byte)(mz.Y ? 1 : 0);
      this.i();
      this.d.clear();
      boolean var1 = (boolean)(var10000 != 0);
      this.R.clear();
      this.q.clear();
      this.n.clear();
      List var2 = q4.q();
      this.V = var2.size();
      Iterator var3 = var2.iterator();

      while (true) {
         if (var3.hasNext()) {
            q4 var4 = (q4)var3.next();
            am var5 = new am(var4.b, () -> this.L(var4));
            var5.i = null;
            var5.s = var4.v;
            var5.Z = true;
            var5.X = true;
            var10000 = (byte)(this.d.add(var5) ? 1 : 0);
            if (var1) {
               break;
            }

            this.s.add(var5);
            if (!var1) {
               continue;
            }
         }

         var10000 = 3;
         break;
      }

      String[] var15 = new String[var10000];
      var15[0] = a(-22551, 11787);
      var15[1] = a(-22535, -20948);
      var15[2] = a(-22559, 24252);
      String[] var8 = var15;
      int var10 = var8.length;
      int var12 = 0;

      while (true) {
         if (var12 < var10) {
            String var6 = var8[var12];
            if (var1) {
               break;
            }

            am var7;
            String var10001;
            label57: {
               var7 = new am(var6, () -> {
                  boolean var2x = mz.Y;
                  if (var6.equals(a(-22590, 22801))) {
                     this.openHudEditor();
                     if (!var2x) {
                        return;
                     }
                  }

                  this.A(var6);
               });
               var7.i = null;
               var10001 = var6;
               if (!var1) {
                  if (var6.equals(a(-22551, 11787))) {
                     var10001 = a(-22536, -17052);
                     break label57;
                  }

                  var10001 = var6;
               }

               if (!var1) {
                  var10001 = var10001.equals(a(-22535, -20948)) ? a(-22541, 2152) : a(-22586, 22562);
               }
            }

            var7.s = var10001;
            var7.Z = true;
            var7.X = true;
            this.d.add(var7);
            this.s.add(var7);
            var12++;
            if (!var1) {
               continue;
            }
         }

         this.H = new am(a(-22547, 21112), () -> {
            this.m.e(a(-22533, -31383));
            this.A(a(-22559, 24252));
         });
         this.s.add(this.H);
         break;
      }

      int var9 = am.T(108);
      Iterator var11 = this.d.iterator();

      while (true) {
         if (var11.hasNext()) {
            am var13 = (am)var11.next();
            var16 = var13;
            if (var1) {
               break;
            }

            label42: {
               String var17 = var13.h;
               if (!var1) {
                  if (ri.p(var13.h, ri.r.e) <= var9) {
                     break label42;
                  }

                  var17 = a(-22552, 20280);
               }

               gw.a(var17, a(-22566, -14581), var13.h, var9);
            }

            if (!var1) {
               continue;
            }
         }

         this.l = new am(a(-22592, -13511), this::Z);
         this.l.Z = true;
         this.s.add(this.l);
         this.w = new am(a(-22582, -2643), this::F);
         this.w.Z = true;
         this.s.add(this.w);
         this.M = new a_(a(-22578, 16994), var1x -> {
            this.v = var1x;
            this.J = 0;
            this.e.r(0.0);
            this.m();
         }, 256);
         this.M.p(var0 -> bl.E(sz.I(mz.s(), mz.c()), var0));
         this.M.h = this.v;
         this.M.E = a(-22549, -9275);
         this.s.add(this.M);
         this.z = new am("", this::closeSelection);
         this.z.s = "x";
         this.z.Z = true;
         this.s.add(this.z);
         var16 = this.z;
         break;
      }

      var16.i = null;
      this.m();
   }

   private void m() {
      Iterator var23 = null;
      com.larpclient.p1 var19 = null;
      com.larpclient.ab var20 = null;
      com.larpclient.p1 var5x = null;
      boolean var1;
      int var2;
      byte var18;
      label192: {
         label195: {
            this.f = false;
            var2 = -1;
            var1 = mz.Y;
            p1 var10000 = this;
            if (!var1) {
               if (this.k == null) {
                  break label195;
               }

               var10000 = this;
            }

            var18 = (byte)(var10000.k.S ? 1 : 0);
            if (var1) {
               break label192;
            }

            if (var10000.k.S) {
               var18 = 1;
               break label192;
            }
         }

         var18 = 0;
      }

      byte var3 = (byte)var18;
      int var4 = 0;
      Module var5 = null;
      int var6 = 0;

      while (true) {
         if (var6 < this.R.size()) {
            var19 = this;
            if (var1) {
               break;
            }

            label175: {
               label174: {
                  Object var10001;
                  var20 = this.k;
                  var10001 = this.R;
                  label173:
                  if (!var1) {
                     if (this.k != this.R.get(var6)) {
                        var20 = this.k;
                        var10001 = this.n;
                        if (var1) {
                           break label173;
                        }

                        if (this.k != this.n.get(this.R.get(var6))) {
                           break label175;
                        }
                     }

                     var18 = var6;
                     if (var1) {
                        break label174;
                     }

                     var2 = var6;
                     var5 = this.q.get(this.R.get(var6));
                     var20 = this.k;
                     var10001 = this.n.get(this.R.get(var6));
                  }

                  var18 = var20 == var10001 ? 1 : 0;
               }

               var4 = var18;
            }

            var6++;
            if (!var1) {
               continue;
            }
         }

         var19 = this;
         break;
      }

      label158: {
         label157: {
            if (!var1) {
               if (!var19.R.contains(this.k)) {
                  var22 = this.n;
                  if (var1) {
                     break label158;
                  }

                  if (!this.n.containsValue(this.k)) {
                     break label157;
                  }
               }

               this.k.blur();
               var19 = this;
            }

            var19.k = null;
         }

         this.s.removeAll(this.R);
         this.s.removeAll(this.n.values());
         this.R.clear();
         this.q.clear();
         this.n.clear();
         var22 = this.h;
      }

      var22.clear();
      kz var14 = mz.c();
      String var7 = "";
      Iterator var8 = this.E.W(mz.s(), this.v, var14).iterator();

      label217: {
         while (true) {
            if (var8.hasNext()) {
               var23 = var8;
               if (var1) {
                  break;
               }

               Module var9 = (Module)var8.next();
               String var10 = this.E.e(this.v) ? q4.x(var9) : "";
               boolean var24 = var10.equals(var7);
               if (!var1) {
                  var24 = !var24;
               }

               am var12;
               label202: {
                  boolean var11 = var24;
                  var7 = var10;
                  var12 = new am(var9.getDisplayName(), () -> {
                     boolean var2x = mz.Y;
                     boolean var3x = this.D == null;
                     boolean var4x = this.D != var9;
                     boolean var10000x = var4x;
                     if (!var2x) {
                        if (var4x) {
                           bf.b(bf.z.v);
                        }

                        var10000x = var3x;
                     }

                     label59:
                     if (!var2x) {
                        label57: {
                           if (!var10000x) {
                              var10000x = var4x;
                              if (var2x) {
                                 break label59;
                              }

                              if (var4x) {
                                 var5x = this;
                                 if (var2x) {
                                    break label57;
                                 }

                                 if (!this.O) {
                                    var10000x = p0.t(var9);
                                    if (var2x) {
                                       break label59;
                                    }

                                    if (var10000x != p0.t(this.D)) {
                                       this.U.r(0.0);
                                    }
                                 }
                              }
                           }

                           this.O = false;
                           var5x = this;
                        }

                        var5x.D = var9;
                        var10000x = var3x;
                     }

                     if (!var2x) {
                        if (var10000x) {
                           this.L.s(this, this.t.moduleInspector(this.c));
                        }

                        var10000x = var4x;
                     }

                     if (var10000x) {
                        this.L.D(var9);
                     }

                     this.U.L(1.0, 270);
                     this.p();
                  });
                  var12.i = null;
                  var12.U = var12.O = var12.Q = true;
                  var12.l = () -> {
                     var9.toggle();
                     bf.b(var9.isEnabled() ? bf.z.H : bf.z.t);
                  };
                  var12.v = var9.isEnabled();
                  var24 = this.R.add(var12);
                  if (!var1) {
                     this.q.put(var12, var9);
                     if (!var11 || var1) {
                        break label202;
                     }

                     var24 = var7.isEmpty();
                  }

                  if (!var24) {
                     this.h.put(var12, a0.u(var7));
                  }
               }

               aj var13 = new aj(() -> var14.x(var9.getName()), () -> {
                  boolean var3x = mz.Y;
                  String var10001x = var9.getName();
                  boolean var10002 = var14.x(var9.getName());
                  if (!var3x) {
                     var10002 = !var10002;
                  }

                  var14.w(var10001x, var10002);
                  this.r = true;
                  this.A();
                  this.f = true;
                  this.P = System.nanoTime() + 160000000L;
               });
               this.n.put(var12, var13);
               this.s.add(var13);
               this.s.add(var12);
               if (!var1) {
                  continue;
               }
            }

            this.p();
            var18 = var2;
            if (var1) {
               break label217;
            }

            if (var2 >= 0) {
               var18 = var3;
               if (var1) {
                  break label217;
               }

               if (var3 != 0) {
                  var18 = (byte)(this.R.isEmpty() ? 1 : 0);
                  if (var1) {
                     break label217;
                  }

                  if (var18 == 0) {
                     var23 = this.R.get(Math.min(var2, this.R.size() - 1));
                     break;
                  }
               }
            }

            var18 = var2;
            break label217;
         }

         am var15 = (am)var23;

         for (am var17 : this.R) {
            if (var1) {
               return;
            }

            label105: {
               if (!var1) {
                  if (this.q.get(var17) != var5) {
                     break label105;
                  }

                  var15 = var17;
               }

               if (!var1) {
                  break;
               }
            }

            if (var1) {
               break;
            }
         }

         this.k = var4 != 0 ? this.n.get(var15) : var15;
         this.k.G = this.k.S = true;
         this.focusChanged(this.k);
         return;
      }

      if (!var1) {
         if (var18 < 0) {
            return;
         }

         var18 = var3;
      }

      if (var18 != 0) {
         this.k = this.M;
         this.k.G = this.k.S = true;
      }
   }

   private boolean A() {
      mz.K();
      this.r = false;
      return true;
   }

   private void Z() {
      com.larpclient.p1 var6 = null;
      boolean var10000 = mz.Y;
      qp var2 = mz.c().O;
      boolean var1 = var10000;
      var10000 = var2.q();
      if (!var1) {
         var10000 = !var10000;
      }

      label48: {
         label47: {
            boolean var3 = mz.U(var10000);
            var10000 = var3;
            if (!var1) {
               if (!var3) {
                  this.Y = a(-22554, 23191);
                  gw.b(a(-22552, 20280), a(-22572, -9199));
                  if (!var1) {
                     break label47;
                  }
               }

               var6 = this;
               if (var1) {
                  break label48;
               }

               var10000 = this.Y.startsWith(a(-22591, -3599));
            }

            if (var10000) {
               this.Y = "";
            }
         }

         var6 = this;
      }

      if (!var1) {
         if (var6.D == null) {
            return;
         }

         var6 = this;
      }

      if (!var1) {
         if (var6.u != null) {
            return;
         }

         var6 = this;
      }

      var6.L.T();
   }

   private void F() {
      com.larpclient.p1 var3 = null;
      boolean var1 = mz.Y;
      boolean var10000 = mz.c().U.n();
      if (!var1) {
         var10000 = !var10000;
      }

      label48: {
         label47: {
            var10000 = mz.m(var10000);
            if (!var1) {
               if (!var10000) {
                  this.Y = a(-22529, 18739);
                  gw.b(a(-22552, 20280), a(-22589, -20726));
                  if (!var1) {
                     break label47;
                  }
               }

               var3 = this;
               if (var1) {
                  break label48;
               }

               var10000 = this.Y.startsWith(a(-22567, -30443));
            }

            if (var10000) {
               this.Y = "";
            }
         }

         var3 = this;
      }

      if (!var1) {
         if (var3.D == null) {
            return;
         }

         var3 = this;
      }

      if (!var1) {
         if (var3.u != null) {
            return;
         }

         var3 = this;
      }

      var3.L.T();
   }

   private Vector2f l(double var1, double var3) {
      return new Matrix3x2f(this.Q).invert().transformPosition((float)var1, (float)var3, new Vector2f());
   }

   private MouseButtonEvent S(MouseButtonEvent var1) {
      Vector2f var2 = this.l(var1.x(), var1.y());
      return new MouseButtonEvent(var2.x, var2.y, var1.buttonInfo());
   }

   private pz w$pz() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         if (this.u != null) {
            return this.u;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.D == null) {
            return null;
         }

         var10000 = this;
      }

      return var10000.L;
   }

   private boolean X() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         if (this.u != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.D == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.O) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.t.columns();
      return var1 ? var2 : !var2;
   }

   private int K() {
      return this.t.moduleListRight(this.c);
   }

   private double X$D() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         if (this.t.detachedInspector()) {
            return Math.clamp(this.c * 2.0 - 1.0, 0.0, 1.0);
         }

         var10000 = this;
      }

      return var10000.c;
   }

   private int Q$I() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         if (this.t.detachedInspector()) {
            return this.t.top();
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.t.catalog()) {
            return this.t.top() + 12;
         }

         var10000 = this;
      }

      return var10000.t.bodyTop();
   }

   private int b() {
      byte var10000 = (byte)(mz.Y ? 1 : 0);
      int var2 = this.t.moduleInspector(this.c).right();
      boolean var1 = (boolean)(var10000 != 0);
      var10000 = (byte)(this.t.catalog() ? 1 : 0);
      if (!var1) {
         var10000 = (byte)(var10000 != 0 ? Math.min(var2, this.t.left() + this.t.width() - 1) : var2);
      }

      return var10000;
   }

   private int u$I() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         if (this.t.detachedInspector()) {
            return this.t.top() + this.t.height();
         }

         var10000 = this;
      }

      return var10000.t.bottom();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void p() {
      java.lang.String var31 = null;
      java.lang.String var40 = null;
      java.lang.Object[] var49 = null;
      int var32 = 0;
      boolean var43 = false;
      com.larpclient.a_ var33 = null;
      int var44 = 0;
      int var50 = 0;
      java.lang.Object var34 = null;
      com.larpclient.am var36 = null;
      com.larpclient.p1 var45 = null;
      boolean var46 = false;
      boolean var47 = false;
      boolean var1;
      kz var2;
      p1 var29;
      boolean var10000 = mz.Y;
      var2 = mz.c();
      var1 = var10000;
      var29 = this;
      label326:
      if (!var1) {
         if (!this.b) {
            var29 = this;
            if (var1) {
               break label326;
            }

            au var3 = D(this.minecraft);
            if (!var3.equals(this.o)) {
               this.o = var3;
               gw.a(a(-22552, 20280), a(-22571, 17299), Math.round(var2.v * 100.0), this.o.width(), this.o.height(), this.o.scale());
            }
         }

         var29 = this;
      }

      double var19;
      double var48;
      label318: {
         label329: {
            var19 = var29.x.L(this.K ? 0.0 : 1.0, var2.ZF);
            p1 var10002 = this;
            if (!var1) {
               if (!this.W.equals(a(-22543, 20534))) {
                  break label329;
               }

               var10002 = this;
            }

            if (!var1) {
               if (var10002.D == null) {
                  break label329;
               }

               var10002 = this;
            }

            if (!var10002.O) {
               var48 = 1.0;
               break label318;
            }
         }

         var48 = 0.0;
      }

      kk var39;
      label304: {
         this.c = this.U.L(var48, 270);
         p1 var10001 = this;
         if (!var1) {
            if (this.W.equals(a(-22543, 20534))) {
               var39 = this.O(this.c);
               break label304;
            }

            var10001 = this;
         }

         var39 = kk.calculate(var10001.o.width(), this.o.height(), this.c);
      }

      int var10003 = (var2.M.equals(a(-22574, -32293)) ? 1 : 0);
      if (!var1) {
         var10003 = var10003 != 0 ? (int)Math.round((1.0 - var19) * 8.0) : 0;
      }

      this.t = var39.offset(0, var10003);
      kk var30 = this.t;
      if (!var1) {
         if (this.t.catalog() != this.X8) {
            String var54;
            label293: {
               this.X8 = this.t.catalog();
               this.A = true;
               this.F.I(220);
               var31 = a(-22552, 20280);
               var40 = a(-22569, -7114);
               var49 = new Object[]{this.X8 ? a(-22530, -10041) : a(-22544, 8082), null};
               p1 var10005 = this;
               if (!var1) {
                  if (this.D == null) {
                     var54 = a(-22568, 8347);
                     break label293;
                  }

                  var10005 = this;
               }

               var54 = var10005.D.getName();
            }

            var49[1] = var54;
            gw.a(var31, var40, var49);
         }

         var30 = this.t;
      }

      int var5 = var30.navigationPitch(this.d.size());
      this.p = Math.clamp(this.p, 0, this.t.navigationScrollLimit(this.d.size()));
      int var6 = this.t.navigationTop() - this.p;
      int var7 = Math.min(24, var5 - 2);
      int var8 = this.t.sidebarX() + 8;
      byte var9 = 108;
      int var10 = 0;

      while (true) {
         if (var10 < this.d.size()) {
            var32 = var10;
            if (var1) {
               break;
            }

            label278: {
               p1 var41 = this;
               if (!var1) {
                  if (var10 != this.V) {
                     break label278;
                  }

                  var32 = var6;
                  var41 = this;
               }

               var6 = var32 + var41.t.navigationGap();
            }

            am var11;
            label272: {
               var11 = this.d.get(var10);
               var11.bounds(var8, var6 + (var5 - var7) / 2, var9);
               var11.x = var7;
               var6 += var5;
               String var42 = this.W;
               if (!var1) {
                  if (this.W.equals(a(-22543, 20534))) {
                     var43 = var11.h.equals(this.E.b);
                     break label272;
                  }

                  var42 = var11.h;
               }

               var43 = var42.equals(this.W);
            }

            var11.D = var43;
            var10++;
            if (!var1) {
               continue;
            }
         }

         var32 = this.t.accountSize();
         break;
      }

      label263: {
         var10 = var32;
         this.H.bounds(var8, this.t.accountY() - 4, var9);
         this.H.x = var10 + 8;
         this.l.bounds(this.t.presetLeft(), this.t.themeSwitchY(), this.t.presetWidth());
         this.l.x = this.t.themeSwitchHeight();
         this.l.v = mz.c().O.q();
         this.w.bounds(this.t.larpPresetLeft(), this.t.themeSwitchY(), this.t.presetWidth());
         this.w.x = this.t.themeSwitchHeight();
         this.w.v = mz.c().U.n();
         this.M.C = this.W.equals(a(-22543, 20534));
         var33 = this.M;
         var44 = this.t.contentX();
         var50 = this.t.top() + 12;
         p1 var52 = this;
         if (!var1) {
            if (this.t.catalog()) {
               var10003 = this.t.moduleListRight(this.c);
               break label263;
            }

            var52 = this;
         }

         var10003 = var52.t.right();
      }

      var33.bounds(var44, var50, var10003 - this.t.contentX());
      this.M.x = 26;
      this.B = this.F.r();
      int var22 = Math.max(1, this.t.bottom() - this.t.bodyTop());
      int var12 = this.t.moduleGridColumns();
      int var13 = 0;
      int var14 = 3;
      int var15 = var12 * this.t.moduleCardWidth() + (var12 - 1) * 8;
      Iterator var16 = this.R.iterator();

      label332: {
         label333: {
            label254: {
               while (true) {
                  label251:
                  if (var16.hasNext()) {
                     var34 = var16.next();
                     if (var1) {
                        break;
                     }

                     am var17 = (am)var34;
                     a0 var18 = this.h.get(var17);
                     if (!var1) {
                        if (var18 != null) {
                           int var35 = var13;
                           if (!var1) {
                              if (var13 > 0) {
                                 var13 = 0;
                                 var14 += 34;
                              }

                              var18.bounds(this.t.moduleCardX(0, this.B), var14, var15);
                              var35 = var14 + var18.x;
                           }

                           var14 = var35;
                        }

                        var17.bounds(this.t.moduleCardX(var13, this.B), var14, this.t.moduleCardWidth());
                        if (var1) {
                           var14 += 34;
                           if (!var1) {
                              continue;
                           }
                           break label251;
                        }

                        var13++;
                     }

                     if (var13 == var12) {
                        var13 = 0;
                        var14 += 34;
                     }

                     if (!var1) {
                        continue;
                     }
                  }

                  int var51 = var13;
                  if (!var1) {
                     var51 = var13 > 0 ? 34 : 0;
                  }

                  this.a = var14 + var51;
                  this.J = Math.clamp(this.J, 0, Math.max(0, this.a - var22));
                  var6 = this.t.bodyTop() - (int)Math.round(this.e.L(this.J, 150));

                  for (am var25 : this.R) {
                     var36 = var25;
                     var45 = this;
                     if (var1) {
                        break label333;
                     }

                     label222: {
                        label338: {
                           if (!var1) {
                              if (!this.W.equals(a(-22543, 20534))) {
                                 break label338;
                              }

                              var45 = this;
                           }

                           var46 = var45.X();
                           if (var1) {
                              break label222;
                           }

                           if (!var46) {
                              var46 = true;
                              break label222;
                           }
                        }

                        var46 = false;
                     }

                     label211: {
                        var25.C = var46;
                        var25.p += var6;
                        var25.x = 28;
                        this.n.get(var25).q(var25);
                        a0 var28 = this.h.get(var25);
                        if (!var1) {
                           if (var28 == null) {
                              break label211;
                           }

                           var28.C = var25.C;
                        }

                        var28.p += var6;
                     }

                     if (var1) {
                        break;
                     }
                  }

                  if (var1) {
                     var36 = this.z;
                     var45 = this;
                     break label333;
                  }

                  if (!this.A) {
                     break label254;
                  }

                  this.A = false;
                  var16 = this.R.iterator();
                  if (!var16.hasNext()) {
                     break label254;
                  }

                  var34 = var16.next();
                  break;
               }

               while (true) {
                  am var26 = (am)var34;
                  if (var1) {
                     break label332;
                  }

                  label199:
                  if (this.q.get(var26) == this.D) {
                     am var37 = var26;
                     if (!var1) {
                        if (!var26.C) {
                           break label199;
                        }

                        var37 = var26;
                     }

                     label192: {
                        if (!var1) {
                           if (var37.p < this.t.bodyTop()) {
                              this.J = this.J - (this.t.bodyTop() - var26.p);
                              if (!var1) {
                                 break label192;
                              }
                           }

                           var37 = var26;
                        }

                        if (var37.p + var26.x > this.t.bottom()) {
                           this.J = this.J + (var26.p + var26.x - this.t.bottom());
                        }
                     }

                     this.J = Math.clamp(this.J, 0, Math.max(0, this.a - var22));
                     this.e.r(this.J);
                  }

                  if (var1 || !var16.hasNext()) {
                     break;
                  }

                  var34 = var16.next();
               }
            }

            var36 = this.z;
            var45 = this;
         }

         label169: {
            label168: {
               if (!var1) {
                  if (!var45.W.equals(a(-22543, 20534))) {
                     break label168;
                  }

                  var45 = this;
               }

               if (var45.D != null) {
                  var47 = true;
                  break label169;
               }
            }

            var47 = false;
         }

         var36.C = var47;
      }

      kk var24 = this.t.moduleInspector(this.c);
      var29 = this;
      if (!var1) {
         this.z.bounds(var24.right() - 30, var24.bodyTop() + 1, 22);
         this.z.x = 22;
         if (this.u != null) {
            this.u.F(this.t);
            if (!var1) {
               return;
            }
         }

         var29 = this;
      }

      if (!var1) {
         if (var29.D == null) {
            return;
         }

         var29 = this;
      }

      kk var27 = var29.t.moduleInspector(this.c);
      this.L.l(var27, this.t.moduleInspectorClipLeft(this.c), var27.right());
   }

   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      boolean var5 = mz.Y;
      p1 var10000 = this;
      if (!var5) {
         if (this.minecraft.level == null) {
            super.extractBackground(var1, var2, var3, var4);
            return;
         }

         var10000 = this;
      }

      var10000.minecraft.gui.hud.extractDeferredSubtitles();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      com.larpclient.k0.h var163 = null;
      com.larpclient.ra var162 = null;
      com.larpclient.am var167 = null;
      com.larpclient.am var168 = null;
      com.larpclient.module.Module var172 = null;
      java.lang.String var176 = null;
      com.larpclient.p1 var178 = null;
      com.larpclient.kk var130 = null;
      net.minecraft.client.gui.GuiGraphicsExtractor var181 = null;
      com.larpclient.p1 var182 = null;
      com.larpclient.p1 var184 = null;
      com.larpclient.aj var187 = null;
      com.larpclient.aj var188 = null;
      com.larpclient.p1 var193 = null;
      boolean var5;
      long var6;
      double var8;
      kz var10;
      byte var11;
      int var159;
      var6 = q2.W();
      this.u();
      this.p();
      var8 = this.x.r();
      var10 = mz.c();
      int var10000 = (mz.Y ? 1 : 0);
      var11 = (byte)(mz.I(this) ? 1 : 0);
      var5 = (boolean)(var10000 != 0);
      var159 = var10.Zr;
      label2890:
      if (!var5) {
         bk.Y(var10.Zr);
         if (var11 == 0 && this.minecraft.level != null) {
            var159 = (var10.F.equals(a(-22570, 5815)) ? 1 : 0);
            if (var5) {
               break label2890;
            }

            if (var159 != 0) {
               bk.d();
            }
         }

         var159 = var11;
      }

      if (var159 == 0) {
         K(var1, this.width, this.height, var8, var10);
      }

      p1 var160 = this;
      if (!var5) {
         this.Q.set(this.o.transform()).mul(q1.q(var10.M, var8, this.t.left() + this.t.width() / 2.0, this.t.top() + this.t.height() / 2.0));
         if (this.C != null) {
            label2894: {
               p1 var161 = this;
               if (!var5) {
                  if (this.K) {
                     var163 = this.C.J();
                     break label2894;
                  }

                  var161 = this;
               }

               boolean var207;
               long var10001;
               label2871: {
                  label2895: {
                     var162 = var161.C;
                     var10001 = System.nanoTime();
                     p1 var10002 = this;
                     if (!var5) {
                        if (this.minecraft.gui.overlay() != null) {
                           break label2895;
                        }

                        var10002 = this;
                     }

                     var207 = var10002.minecraft.isWindowActive();
                     if (var5) {
                        break label2871;
                     }

                     if (var207) {
                        var207 = true;
                        break label2871;
                     }
                  }

                  var207 = false;
               }

               var163 = var162.n(var10001, var207, mz.V());
            }

            k0.h var12 = var163;
            this.Q
               .set(this.o.transform())
               .mul(var12.matrix(this.o.width() / 2.0, this.o.height() / 2.0))
               .mul(q1.q(var10.M, var8, this.t.left() + this.t.width() / 2.0, this.t.top() + this.t.height() / 2.0));
         }

         var160 = this;
      }

      label2858: {
         label2896: {
            Vector2f var128 = var160.l(var2, var3);
            var2 = Math.round(var128.x);
            var3 = Math.round(var128.y);
            p1 var164 = this;
            if (!var5) {
               if (this.w() == null) {
                  break label2896;
               }

               var164 = this;
            }

            var10000 = var164.w().Y();
            if (var5) {
               break label2858;
            }

            if (var10000 != 0) {
               var10000 = (byte)1;
               break label2858;
            }
         }

         var10000 = (byte)0;
      }

      byte var13 = var10000;
      var10000 = var13;
      if (!var5) {
         var10000 = (byte)(var13 != 0 ? -1 : var2);
      }

      byte var14 = var10000;
      var1.pose().pushMatrix();
      var1.pose().mul(this.Q);

      try {
         label2897: {
            mk.h var15 = mk.o(var10.h, var11 != 0 ? 1.0 : var10.N, var10.i, var10.R());

            try {
               label2898: {
                  ri.f var16 = ri.j();

                  try {
                     label2899: {
                        g5 var17;
                        label2967: {
                           Throwable var18;
                           label2829: {
                              var17 = g5.C(q1.n(var10.M, var8));
                              if (!var5) {
                                 try {
                                    if (var11 == 0 && mk.a().accentGlow()) {
                                       hm.X(var1, this.t.left(), this.t.top(), this.t.width(), this.t.height());
                                    }

                                    hm.c(var1, this.t.left(), this.t.top(), this.t.width(), this.t.height());
                                    hm.J(var1, this.t.left(), this.t.top(), this.t.width(), this.t.height());
                                 } catch (Throwable var122) {
                                    var18 = var122;
                                    if (var5) {
                                       throw var122;
                                    }
                                    break label2829;
                                 }
                              }

                              try {
                                 int var209;
                                 label2515: {
                                    label2902: {
                                       var167 = this.l;
                                       p1 var208 = this;
                                       if (!var5) {
                                          if (this.w() == null) {
                                             break label2902;
                                          }

                                          var208 = this;
                                       }

                                       var209 = var208.w().Y();
                                       if (var5) {
                                          break label2515;
                                       }

                                       if (var209 != 0) {
                                          var209 = -1;
                                          break label2515;
                                       }
                                    }

                                    var209 = var2;
                                 }

                                 label2525: {
                                    label2903: {
                                       var167.render(var1, var209, var3);
                                       var168 = this.w;
                                       p1 var210 = this;
                                       if (!var5) {
                                          if (this.w() == null) {
                                             break label2903;
                                          }

                                          var210 = this;
                                       }

                                       var209 = var210.w().Y();
                                       if (var5) {
                                          break label2525;
                                       }

                                       if (var209 != 0) {
                                          var209 = -1;
                                          break label2525;
                                       }
                                    }

                                    var209 = var2;
                                 }

                                 label2758: {
                                    label2904: {
                                       var168.render(var1, var209, var3);
                                       if (!var5) {
                                          if (this.u != null) {
                                             this.u.extractRenderState(var1, var2, var3, var4);
                                             if (!var5) {
                                                break label2904;
                                             }

                                             Module.Z = !Module.Z;
                                          }

                                          this.M.render(var1, var2, var3);
                                          var1.enableScissor(this.t.moduleClipLeft(), this.t.bodyTop() - 4, this.K(), this.t.bottom());
                                       }

                                       boolean var106 = false /* VF: Semaphore variable */;

                                       label2906: {
                                          label2907: {
                                             try {
                                                label2908: {
                                                   var106 = true;
                                                   g5 var129 = g5.C(0.35 + 0.65 * this.B);

                                                   try {
                                                      label2964: {
                                                         Iterator var19 = this.h.values().iterator();

                                                         label2717:
                                                         while (true) {
                                                            Object var169;
                                                            if (var19.hasNext()) {
                                                               var169 = (a0)var19.next();
                                                               if (!var5) {
                                                                  label2661: {
                                                                     label2911: {
                                                                        Object var20 = var169;
                                                                        int var170 = ((a0)var20).p + ((a0)var20).x;
                                                                        p1 var199 = this;
                                                                        if (!var5) {
                                                                           if (var170 <= this.t.bodyTop()) {
                                                                              break label2661;
                                                                           }

                                                                           var169 = var20;
                                                                           if (var5) {
                                                                              break label2911;
                                                                           }

                                                                           var170 = ((a0)var20).p;
                                                                           var199 = this;
                                                                        }

                                                                        if (var170 >= var199.t.bottom()) {
                                                                           break label2661;
                                                                        }

                                                                        var169 = var20;
                                                                     }

                                                                     ((a0)var169).render(var1, -1, var3);
                                                                  }

                                                                  if (!var5) {
                                                                     continue;
                                                                  }

                                                                  var19 = this.R.iterator();
                                                                  if (!var19.hasNext()) {
                                                                     break;
                                                                  }

                                                                  var169 = (am)var19.next();
                                                               }
                                                            } else {
                                                               var19 = this.R.iterator();
                                                               if (!var19.hasNext()) {
                                                                  break;
                                                               }

                                                               var169 = (am)var19.next();
                                                            }

                                                            while (true) {
                                                               am var138 = var169;
                                                               var172 = this.q.get(var138);
                                                               if (var5) {
                                                                  var106 = false;
                                                                  break label2907;
                                                               }

                                                               Module var21 = var172;
                                                               var138.D = var21 == this.D;
                                                               var169 = var138;
                                                               String var200;
                                                               if (!var5) {
                                                                  var138.v = var21.isEnabled();
                                                                  var169 = var138;
                                                                  var200 = this.v.isBlank() ? "" : q4.L(var21).b;
                                                               } else {
                                                                  var200 = q4.L(var21).b;
                                                               }

                                                               label2915: {
                                                                  var169.e = var200;
                                                                  int var174 = var138.p + var138.x;
                                                                  kk var201 = this.t;
                                                                  if (!var5) {
                                                                     if (var174 <= this.t.bodyTop() - 4) {
                                                                        if (var5) {
                                                                           break label2717;
                                                                        }
                                                                        break label2915;
                                                                     }

                                                                     var174 = var138.p;
                                                                     var201 = this.t;
                                                                  }

                                                                  label2916: {
                                                                     label2917: {
                                                                        if (!var5) {
                                                                           if (var174 >= var201.bottom()) {
                                                                              if (var5) {
                                                                                 break label2717;
                                                                              }
                                                                              break label2915;
                                                                           }

                                                                           var174 = var3;
                                                                           if (var5) {
                                                                              break label2917;
                                                                           }

                                                                           var201 = this.t;
                                                                        }

                                                                        if (var174 < var201.bodyTop()) {
                                                                           var174 = -1;
                                                                           break label2916;
                                                                        }

                                                                        var174 = var3;
                                                                     }

                                                                     if (!var5) {
                                                                        if (var174 >= this.t.bottom()) {
                                                                           var174 = -1;
                                                                           break label2916;
                                                                        }

                                                                        var174 = var2;
                                                                     }

                                                                     if (!var5) {
                                                                        if (var174 >= this.t.contentX()) {
                                                                           var174 = var2;
                                                                           if (!var5) {
                                                                              var174 = var2 < this.K() ? var2 : -1;
                                                                           }
                                                                        } else {
                                                                           var174 = -1;
                                                                        }
                                                                     } else if (!var5) {
                                                                        var174 = var174 < this.K() ? var2 : -1;
                                                                     }
                                                                  }

                                                                  int var22 = var174;
                                                                  var138.render(var1, var22, var3);
                                                                  this.n.get(var138).render(var1, var22, var3);
                                                                  if (var5) {
                                                                     break label2717;
                                                                  }
                                                               }

                                                               if (!var19.hasNext()) {
                                                                  break label2717;
                                                               }

                                                               var169 = (am)var19.next();
                                                            }
                                                         }

                                                         p1 var175 = this;
                                                         if (!var5) {
                                                            if (!this.R.isEmpty()) {
                                                               break label2964;
                                                            }

                                                            var175 = this;
                                                         }

                                                         if (!var5) {
                                                            if (var175.X()) {
                                                               break label2964;
                                                            }

                                                            var175 = this;
                                                         }

                                                         label2730: {
                                                            label2919: {
                                                               if (!var5) {
                                                                  if (var175.E != q4.q) {
                                                                     break label2919;
                                                                  }

                                                                  var175 = this;
                                                               }

                                                               var176 = var175.v;
                                                               if (var5) {
                                                                  break label2730;
                                                               }

                                                               if (var175.v.isBlank()) {
                                                                  var176 = a(-22587, -4982);
                                                                  break label2730;
                                                               }
                                                            }

                                                            var176 = a(-22537, -7514);
                                                         }

                                                         String var134 = var176;
                                                         ri.N(
                                                            var1,
                                                            ri.G(var134, this.K() - this.t.contentX() - 16),
                                                            this.t.moduleListLeft(this.B) + 8,
                                                            this.t.bodyTop() + 12,
                                                            mk.D
                                                         );
                                                      }
                                                   } catch (Throwable var119) {
                                                      if (!var5 && var129 != null) {
                                                         try {
                                                            var129.close();
                                                         } catch (Throwable var113) {
                                                            var119.addSuppressed(var113);
                                                         }
                                                      }

                                                      throw var119;
                                                   }

                                                   g5 var177 = var129;
                                                   if (!var5) {
                                                      if (var129 == null) {
                                                         var106 = false;
                                                         break label2908;
                                                      }

                                                      var177 = var129;
                                                   }

                                                   var177.close();
                                                   var106 = false;
                                                }
                                             } finally {
                                                if (var106) {
                                                   var1.disableScissor();
                                                }
                                             }

                                             var1.disableScissor();
                                             var178 = this;
                                             if (!var5) {
                                                if (!this.X()) {
                                                   hm.R(
                                                      var1,
                                                      this.t.moduleScrollbarX(this.c),
                                                      this.t.bodyTop(),
                                                      Math.max(1, this.t.bottom() - this.t.bodyTop()),
                                                      this.a,
                                                      (int)Math.round(this.e.r())
                                                   );
                                                }

                                                var178 = this;
                                             }

                                             if (var5) {
                                                break label2906;
                                             }

                                             var172 = var178.D;
                                          }

                                          if (var172 != null) {
                                             label2621: {
                                                var130 = this.t.moduleInspector(this.c);
                                                kk var179 = this.t;
                                                if (!var5) {
                                                   if (this.t.columns()) {
                                                      var10000 = var130.inspectorX();
                                                      break label2621;
                                                   }

                                                   var179 = var130;
                                                }

                                                var10000 = var179.contentX();
                                             }

                                             int var135 = var10000;
                                             double var139 = this.X$D();
                                             if (!var5) {
                                                int var202;
                                                int var10003;
                                                int var10004;
                                                label2613: {
                                                   if (this.t.detachedInspector()) {
                                                      g5 var144 = g5.C(var139);

                                                      try {
                                                         var181 = var1;
                                                         var202 = var135;
                                                         var209 = var130.top();
                                                         var10003 = var130.right();
                                                         var10004 = var135;
                                                         if (var5) {
                                                            break label2613;
                                                         }

                                                         hm.e(var1, var135, var209, var10003 - var135, var130.height());
                                                      } catch (Throwable var118) {
                                                         if (!var5 && var144 != null) {
                                                            try {
                                                               var144.close();
                                                            } catch (Throwable var112) {
                                                               var118.addSuppressed(var112);
                                                            }
                                                         }

                                                         throw var118;
                                                      }

                                                      if (var144 != null) {
                                                         var144.close();
                                                      }
                                                   }

                                                   var181 = var1;
                                                   var202 = this.t.moduleInspectorClipLeft(this.c);
                                                   var209 = this.Q$I();
                                                   var10003 = this.b();
                                                   var10004 = this.u$I();
                                                }

                                                var181.enableScissor(var202, var209, var10003, var10004);
                                             }

                                             boolean var86 = false /* VF: Semaphore variable */;

                                             label2601: {
                                                try {
                                                   var86 = true;
                                                   g5 var145 = g5.C(var139);
                                                   if (!var5) {
                                                      try {
                                                         label2923: {
                                                            if (!this.t.detachedInspector()) {
                                                               var182 = this;
                                                               if (var5) {
                                                                  break label2923;
                                                               }

                                                               if (!this.t.catalog()) {
                                                                  hm.Y(
                                                                     var1,
                                                                     var135,
                                                                     this.t.bodyTop(),
                                                                     var130.right() - var135,
                                                                     this.t.bottom() - this.t.bodyTop()
                                                                  );
                                                               }
                                                            }

                                                            this.L.extractRenderState(var1, var2, var3, var4);
                                                            if (var5) {
                                                               var86 = false;
                                                               break label2601;
                                                            }

                                                            var182 = this;
                                                         }

                                                         var182.z.render(var1, var2, var3);
                                                      } catch (Throwable var116) {
                                                         if (!var5 && var145 != null) {
                                                            try {
                                                               var145.close();
                                                            } catch (Throwable var111) {
                                                               var116.addSuppressed(var111);
                                                            }
                                                         }

                                                         throw var116;
                                                      }
                                                   }

                                                   if (var145 != null) {
                                                      var145.close();
                                                      var86 = false;
                                                   } else {
                                                      var86 = false;
                                                   }
                                                } finally {
                                                   if (var86) {
                                                      var1.disableScissor();
                                                   }
                                                }

                                                var1.disableScissor();
                                             }

                                             GuiGraphicsExtractor var183 = var1;
                                             if (!var5) {
                                                var1.enableScissor(this.t.moduleInspectorClipLeft(this.c), var130.top() + 12, this.b(), this.u());
                                                boolean var66 = false /* VF: Semaphore variable */;

                                                try {
                                                   var66 = true;
                                                   g5 var146 = g5.C(var139);

                                                   try {
                                                      this.L.v(var1, var2, var3);
                                                   } catch (Throwable var114) {
                                                      if (!var5 && var146 != null) {
                                                         try {
                                                            var146.close();
                                                         } catch (Throwable var110) {
                                                            var114.addSuppressed(var110);
                                                         }
                                                      }

                                                      throw var114;
                                                   }

                                                   if (var146 != null) {
                                                      var146.close();
                                                      var66 = false;
                                                   } else {
                                                      var66 = false;
                                                   }
                                                } finally {
                                                   if (var66) {
                                                      var1.disableScissor();
                                                   }
                                                }

                                                var183 = var1;
                                             }

                                             var183.disableScissor();
                                          }

                                          var178 = this;
                                       }

                                       for (am var136 : var178.R) {
                                          var184 = this;
                                          if (var5) {
                                             break label2758;
                                          }

                                          label2927: {
                                             aj var140;
                                             byte var142;
                                             label2575: {
                                                label2928: {
                                                   var140 = this.n.get(var136);
                                                   var142 = (byte)(this.accepts(var140, var2, var3) ? 1 : 0);
                                                   p1 var185 = this;
                                                   if (!var5) {
                                                      if (this.w() == null) {
                                                         break label2928;
                                                      }

                                                      var185 = this;
                                                   }

                                                   var10000 = var185.w().Y();
                                                   if (var5) {
                                                      break label2575;
                                                   }

                                                   if (var10000 != 0) {
                                                      break label2927;
                                                   }
                                                }

                                                var10000 = (var140.C ? 1 : 0);
                                             }

                                             if (!var5) {
                                                if (var10000 == 0) {
                                                   break label2927;
                                                }

                                                var10000 = var142;
                                             }

                                             if (!var5) {
                                                label2556: {
                                                   if (var10000 == 0) {
                                                      var187 = var140;
                                                      if (!var5) {
                                                         if (!var140.G) {
                                                            break label2927;
                                                         }

                                                         var187 = var140;
                                                      }

                                                      if (var5) {
                                                         break label2556;
                                                      }

                                                      if (!var187.S) {
                                                         break label2927;
                                                      }
                                                   }

                                                   var187 = var140;
                                                }

                                                var10000 = var187.p;
                                             }

                                             label2930: {
                                                kk var203 = this.t;
                                                if (!var5) {
                                                   if (var10000 < this.t.bodyTop()) {
                                                      break label2927;
                                                   }

                                                   var188 = var140;
                                                   if (var5) {
                                                      break label2930;
                                                   }

                                                   var10000 = var140.p + var140.x;
                                                   var203 = this.t;
                                                }

                                                if (var10000 > var203.bottom()) {
                                                   break label2927;
                                                }

                                                var188 = var140;
                                             }

                                             var188.U(var1, this.o.width(), this.o.height());
                                             if (!var5) {
                                                break;
                                             }
                                          }

                                          if (var5) {
                                             break;
                                          }
                                       }
                                    }

                                    var184 = this;
                                 }

                                 String var205;
                                 label2764: {
                                    var132 = var184.w();
                                    pz var204 = var132;
                                    if (!var5) {
                                       if (var132 == null) {
                                          var205 = "";
                                          break label2764;
                                       }

                                       var204 = var132;
                                    }

                                    var205 = var204.helpText(var2, var3);
                                 }

                                 String var137 = u(var132, var205);
                                 String var141 = mz.f();
                                 String var189 = var141;
                                 if (!var5) {
                                    if (!var141.isBlank()) {
                                       var137 = var141;
                                    }

                                    var189 = this.Y;
                                 }

                                 if (!var5) {
                                    if (!var189.isBlank()) {
                                       var137 = this.Y;
                                    }

                                    var189 = var137;
                                 }

                                 label2790: {
                                    if (!var5) {
                                       label2780:
                                       if (var189.isBlank()) {
                                          label2934: {
                                             am var190 = this.l;
                                             if (!var5) {
                                                if (this.l.contains(var2, var3)) {
                                                   break label2934;
                                                }

                                                var190 = this.l;
                                             }

                                             var10000 = (var190.G ? 1 : 0);
                                             if (var5) {
                                                break label2790;
                                             }

                                             if ((var190.G ? 1 : 0) == 0) {
                                                break label2780;
                                             }

                                             var10000 = (this.l.S ? 1 : 0);
                                             if (var5) {
                                                break label2790;
                                             }

                                             if (!this.l.S) {
                                                break label2780;
                                             }
                                          }

                                          var137 = a(-22555, 26178);
                                       }

                                       var189 = var137;
                                    }

                                    var10000 = (var189.isBlank() ? 1 : 0);
                                 }

                                 if (!var5) {
                                    label2811: {
                                       label2810:
                                       if (var10000 != 0) {
                                          label2935: {
                                             am var192 = this.w;
                                             if (!var5) {
                                                if (this.w.contains(var2, var3)) {
                                                   break label2935;
                                                }

                                                var193 = this;
                                                if (var5) {
                                                   break label2811;
                                                }

                                                var192 = this.w;
                                             }

                                             if (!var192.G) {
                                                break label2810;
                                             }

                                             var193 = this;
                                             if (var5) {
                                                break label2811;
                                             }

                                             if (!this.w.S) {
                                                break label2810;
                                             }
                                          }

                                          var137 = a(-22550, -23624);
                                       }

                                       var193 = this;
                                    }

                                    var10000 = var193.t.profileLeft();
                                 }

                                 int var143 = var10000;
                                 String var147 = "Profile: " + mz.K();
                                 GuiGraphicsExtractor var194 = var1;
                                 var205 = ri.m(var147, this.t.profileWidth(), ri.r.d);
                                 var209 = var143;
                                 int var214 = this.t.profileY();
                                 int var215 = mk.D;
                                 if (!var5) {
                                    ri.W(var1, var205, var143, var214, mk.D, ri.r.d);
                                    var194 = var1;
                                    var205 = ri.m(var137, this.t.helpWidth(), ri.r.d);
                                    var209 = this.t.helpLeft();
                                    var214 = this.t.helpY();
                                    var215 = this.Y.isBlank() ? mk.D : -24915;
                                 }

                                 ri.W(var194, var205, var209, var214, var215, ri.r.d);
                                 this.p(var1, var14, var3);
                                 double var133 = q1.i(var10.M, var8);
                                 double var216;
                                 var10000 = (var216 = var133 - 0.01) == 0.0 ? 0 : (var216 < 0.0 ? -1 : 1);
                                 if (!var5) {
                                    if (var10000 > 0) {
                                       bo.a(var1, this.t.left(), this.t.top(), this.t.width(), this.t.height(), mk.f, gb.n(-1, var133));
                                       bo.a(var1, this.t.sidebarX(), this.t.top(), 124.0F, this.t.height(), mk.f, gb.n(-1, var133));
                                    }

                                    var10000 = var11;
                                 }

                                 if (var10000 != 0) {
                                    mz.o(var1, this, this.t, var2, var3);
                                 }
                                 break label2967;
                              } catch (Throwable var121) {
                                 var18 = var121;
                                 if (var5) {
                                    throw var121;
                                 }
                              }
                           }

                           if (var17 != null) {
                              try {
                                 var17.close();
                              } catch (Throwable var109) {
                                 var18.addSuppressed(var109);
                              }
                           }

                           throw var18;
                        }

                        g5 var196 = var17;
                        if (!var5) {
                           if (var17 == null) {
                              break label2899;
                           }

                           var196 = var17;
                        }

                        var196.close();
                     }
                  } catch (Throwable var123) {
                     if (!var5 && var16 != null) {
                        try {
                           var16.close();
                        } catch (Throwable var108) {
                           var123.addSuppressed(var108);
                        }
                     }

                     throw var123;
                  }

                  ri.f var197 = var16;
                  if (!var5) {
                     if (var16 == null) {
                        break label2898;
                     }

                     var197 = var16;
                  }

                  var197.close();
               }
            } catch (Throwable var124) {
               if (!var5 && var15 != null) {
                  try {
                     var15.close();
                  } catch (Throwable var107) {
                     var124.addSuppressed(var107);
                  }
               }

               throw var124;
            }

            mk.h var198 = var15;
            if (!var5) {
               if (var15 == null) {
                  break label2897;
               }

               var198 = var15;
            }

            var198.close();
         }
      } finally {
         var1.pose().popMatrix();
      }

      q2.h(a(-22581, -9895), var6);
   }

   public double[] w$D() {
      float var1 = this.o.scale();
      return new double[]{this.t.sidebarX() * var1, this.t.top() * var1, (this.t.left() + this.t.width()) * var1, (this.t.top() + this.t.height()) * var1};
   }

   public Screen D() {
      return this.i;
   }

   public boolean M() {
      boolean var1 = mz.Y;
      p1 var10000 = this;
      if (!var1) {
         if (!this.K) {
            return false;
         }

         var10000 = this;
      }

      double var3;
      int var2 = (var3 = var10000.x.r() - 0.0) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
      return (boolean)(var1 ? (var2 != 0) : var2 <= 0);
   }

   public boolean T(double var1, double var3) {
      float var9 = 0;
      boolean var5;
      Vector2f var6;
      label98: {
         Vector2f var10;
         label99: {
            int var10001;
            label100: {
               boolean var10000 = mz.Y;
               var6 = this.l(var1, var3);
               var5 = var10000;
               byte var8 = (byte)(this.t.containsSidebar(var6.x, var6.y) ? 1 : 0);
               if (!var5) {
                  if (var8 != 0) {
                     return true;
                  }

                  var9 = var6.x;
                  var10001 = this.t.left();
                  if (var5) {
                     break label100;
                  }

                  float var18;
                  var8 = (byte)((var18 = var9 - var10001) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1));
               }

               if (var8 < 0) {
                  break label98;
               }

               var10 = var6;
               if (var5) {
                  break label99;
               }

               var9 = var6.x;
               var10001 = this.t.left() + this.t.width();
            }

            if (!(var9 < var10001)) {
               break label98;
            }

            var10 = var6;
         }

         float var11 = var10.y;
         p1 var16 = this;
         if (!var5) {
            if (!(var10.y >= this.t.top())) {
               break label98;
            }

            var11 = var6.y;
            var16 = this;
         }

         float var19;
         int var12 = (var19 = var11 - (var16.t.top() + this.t.height())) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
         if (var5) {
            return (boolean)(var12 != 0);
         }

         if (var12 < 0) {
            return true;
         }
      }

      p1 var13 = this;
      if (!var5) {
         if (this.D != null) {
            if (var5) {
               return mz.R(this.t, var6.x, var6.y);
            }

            if (this.t.detachedInspector()) {
               if (var5) {
                  return mz.R(this.t, var6.x, var6.y);
               }

               if (this.X$D() > 0.2) {
                  if (var5) {
                     return mz.R(this.t, this.c, var6.y);
                  }

                  kk var7 = this.t.moduleInspector(this.c);
                  if (var6.x >= var7.inspectorX()) {
                     float var20;
                     int var15 = (var20 = var6.x - var7.right()) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
                     if (var5) {
                        return (boolean)(var15 != 0);
                     }

                     if (var15 < 0) {
                        float var21;
                        int var23 = (var21 = var6.y - var7.top()) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
                        if (var5) {
                           return (boolean)(var23 != 0);
                        }

                        if (var23 >= 0) {
                           float var22;
                           int var24 = (var22 = var6.y - (var7.top() + var7.height())) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                           if (var5) {
                              return (boolean)(var24 != 0);
                           }

                           if (var24 < 0) {
                              return true;
                           }
                        }
                     }
                  }
               }
            }
         }

         var13 = this;
      }

      return mz.R(var13.t, var6.x, var6.y);
   }

   public boolean G() {
      boolean var10000 = mz.Y;
      pz var2 = this.w$pz();
      boolean var1 = var10000;
      var10000 = p(this.k);
      if (!var1) {
         if (!var10000) {
            pz var4 = var2;
            if (!var1) {
               if (var2 == null) {
                  return false;
               }

               var4 = var2;
            }

            var10000 = p(var4.d());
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

   static boolean p(ab var0) {
      boolean var1 = mz.Y;
      ab var10000 = var0;
      if (!var1) {
         if (var0 instanceof a_ var3) {
            if (var1) {
               return var3.G;
            }

            if (var3.G) {
               return true;
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         if (!(var10000 instanceof ac)) {
            return false;
         }

         var10000 = var0;
      }

      ac var2 = (ac)var10000;
      boolean var4 = var2.A();
      return var1 ? var4 : var4;
   }

   public void h() {
      com.larpclient.p1 var7 = null;
      boolean var1;
      ab var5;
      label38: {
         boolean var10000 = mz.Y;
         pz var2 = this.w$pz();
         var1 = var10000;
         pz var4 = var2;
         if (!var1) {
            if (var2 == null) {
               var5 = null;
               break label38;
            }

            var4 = var2;
         }

         var5 = var4.d();
      }

      label41: {
         ab var3 = var5;
         var5 = var3;
         if (!var1) {
            if (var3 != null) {
               var3.key(256);
            }

            var7 = this;
            if (var1) {
               break label41;
            }

            var5 = this.k;
         }

         if (var5 != null) {
            var7 = this;
            if (var1) {
               break label41;
            }

            if (this.k != var3) {
               this.k.key(256);
            }
         }

         var7 = this;
      }

      var7.H();
   }

   public void H() {
      boolean var1;
      label21: {
         boolean var10000 = mz.Y;
         pz var2 = this.w$pz();
         var1 = var10000;
         pz var3 = var2;
         if (!var1) {
            if (var2 == null) {
               break label21;
            }

            var3 = var2;
         }

         var3.R();
      }

      p1 var4 = this;
      if (!var1) {
         if (this.k != null) {
            this.k.blur();
         }

         var4 = this;
      }

      var4.k = this.G = null;
   }

   private static void K(GuiGraphicsExtractor var0, int var1, int var2, double var3, kz var5) {
      boolean var6;
      int var7;
      int var10000;
      var7 = gb.n(-16777216, var5.J);
      String var8 = var5.X;
      byte var9 = -1;
      var6 = mz.Y;
      var10000 = var8.hashCode();
      label72:
      if (!var6) {
         switch (var10000) {
            case 2433880:
               var10000 = (var8.equals(a(-22531, 5937)) ? 1 : 0);
               if (var6) {
                  break label72;
               }

               if (var10000 == 0) {
                  break;
               }

               var9 = 0;
               if (!var6) {
                  break;
               }
            case 154295120:
               var10000 = (var8.equals(a(-22560, 1713)) ? 1 : 0);
               if (var6) {
                  break label72;
               }

               if (var10000 == 0) {
                  break;
               }

               var9 = 1;
               if (!var6) {
                  break;
               }
            case 1972453248:
               var10000 = (var8.equals(a(-22546, 23200)) ? 1 : 0);
               if (var6) {
                  break label72;
               }

               if (var10000 == 0) {
                  break;
               }

               var9 = 2;
               if (!var6) {
                  break;
               }
            case -1965582497:
               var10000 = (var8.equals(a(-22539, -15507)) ? 1 : 0);
               if (var6) {
                  break label72;
               }

               if (var10000 == 0) {
                  break;
               }

               var9 = 3;
               if (!var6) {
                  break;
               }
            case 83352698:
               var10000 = (var8.equals(a(-22538, -10915)) ? 1 : 0);
               if (var6) {
                  break label72;
               }

               if (var10000 != 0) {
                  var9 = 4;
               }
         }

         var10000 = var9;
      }

      switch (var10000) {
         case 0:
            if (!var6) {
               break;
            }
         case 1:
            int var10 = gb.b(var7, var3);
            int var11 = gb.b(gb.o(var7, gb.n(mk.W, 0.5), 0.35), var3);
            qo.q(var0, 0, 0, var1, var2, var10, var11);
            if (!var6) {
               break;
            }
         case 2:
         case 3:
         case 4:
            label41: {
               qw.f var12 = qw.f.valueOf(var5.X.toUpperCase(Locale.ROOT));
               GuiGraphicsExtractor var13 = var0;
               int var10001 = var1;
               if (!var6) {
                  if (qw.y(var0, var1, var2, var3, mk.W, mk.x, var5.h, var5.a, var12, var5.J)) {
                     break label41;
                  }

                  var13 = var0;
                  var10001 = 0;
               }

               qo.M(var13, var10001, 0, var1, var2, gb.b(var7, var3));
            }

            if (!var6) {
               break;
            }
         default:
            qo.M(var0, 0, 0, var1, var2, gb.b(var7, var3));
      }
   }

   static String u(pz var0, String var1) {
      boolean var2 = mz.Y;
      pz var10000 = var0;
      if (!var2) {
         if (!(var0 instanceof pp)) {
            return var1;
         }

         var10000 = var0;
      }

      pp var3 = (pp)var10000;
      if (var2) {
         return var3.aU;
      } else {
         return !var3.aU.isBlank() ? var3.aU : var1;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void p(GuiGraphicsExtractor var1, int var2, int var3) {
      com.larpclient.am var34 = null;
      int var40 = 0;
      java.lang.String var38 = null;
      byte var5 = 124;
      boolean var4 = mz.Y;
      int var6 = this.t.sidebarX();
      byte var7 = 20;
      byte var8 = 14;
      hm.e(var1, var6, this.t.top(), var5, this.t.height());
      int var10000 = mk.l | 0xFF000000;
      if (!var4) {
         var10000 = b0.controlInk(var10000) == -15132391 ? 1 : 0;
      }

      int var9 = var10000;
      RenderPipeline var10001 = RenderPipelines.GUI_TEXTURED;
      Identifier var10002 = mz.r();
      int var10003 = var6 + var8;
      int var10004 = this.t.logoY();
      int var10013 = var9;
      if (!var4) {
         var10013 = var9 != 0 ? -14013904 : -1;
      }

      var1.blit(var10001, var10002, var10003, var10004, 0.0F, 0.0F, var7, var7, 64, 64, 64, 64, g5.q(var10013));
      int var10 = var6 + var8 + var7 + 8;
      int var11 = Math.max(1, var6 + var5 - 10 - var10);
      String var12 = ri.m(a(-22575, -20475), var11, ri.r.F);
      String var13 = ri.m("Version " + rd.p, var11, ri.r.d);
      ri.W(var1, var12, var10, this.t.logoY() - 2, mk.a, ri.r.F);
      ri.W(var1, var13, var10, this.t.logoY() + 12, mk.d, ri.r.d);
      qo.n(var1, var6 + 10, this.t.navigationTop() - 9, var5 - 20, false, mk.I);
      var1.enableScissor(var6, this.t.navigationTop() - 2, var6 + var5, this.t.navigationBottom() + 2);
      boolean var25 = false /* VF: Semaphore variable */;

      label188: {
         try {
            var25 = true;
            p1 var33 = this;
            if (!var4) {
               this.m(var1);
               if (this.V < this.d.size()) {
                  int var14 = this.d.get(this.V).p - (this.t.navigationPitch(this.d.size()) - this.d.get(this.V).x) / 2 - this.t.navigationGap() / 2;
                  qo.n(var1, var6 + 10, var14, var5 - 20, false, mk.I);
               }

               var33 = this;
            }

            Iterator var27 = var33.d.iterator();

            while (true) {
               if (var27.hasNext()) {
                  var34 = (am)var27.next();
                  if (var4) {
                     var25 = false;
                     break label188;
                  }

                  am var15;
                  label173: {
                     label191: {
                        var15 = var34;
                        var40 = var3;
                        if (!var4) {
                           if (var3 < this.t.navigationTop()) {
                              break label191;
                           }

                           var40 = var3;
                        }

                        if (var4) {
                           break label173;
                        }

                        if (var40 < this.t.navigationBottom()) {
                           var40 = var2;
                           break label173;
                        }
                     }

                     var40 = -1;
                  }

                  var15.render(var1, var40, var3);
                  if (!var4) {
                     continue;
                  }

                  var25 = false;
                  break;
               }

               var25 = false;
               break;
            }
         } finally {
            if (var25) {
               var1.disableScissor();
            }
         }

         var1.disableScissor();
         p1 var35 = this;
         if (!var4) {
            if (this.t.navigationScrollLimit(this.d.size()) > 0) {
               hm.R(
                  var1,
                  var6 + var5 - 4,
                  this.t.navigationTop(),
                  this.t.navigationBottom() - this.t.navigationTop(),
                  this.d.size() * this.t.navigationPitch(this.d.size()) + this.t.navigationGap(),
                  this.p
               );
            }

            qo.n(var1, var6 + 10, this.t.navigationBottom() + 6, var5 - 20, false, mk.I);
            var35 = this;
         }

         var34 = var35.H;
      }

      double var28 = var34.K(var2, var3);
      double var41;
      var10000 = (var41 = var28 - 0.001) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
      if (!var4) {
         if (var10000 > 0) {
            bo.a(var1, this.H.H, this.H.p, this.H.y, this.H.x, mk.u, gb.n(mk.a, var28 * 0.05));
         }

         var10000 = this.t.accountSize();
      }

      int var16 = var10000;
      int var17 = this.H.H + 6;
      int var18 = this.t.accountY();
      ak var19 = mz.i$ak();
      if (!var4) {
         if (!mz.G(var1, var17, var18, var16)) {
            this.Xd.S(var1, var17, var18, var16);
         }

         qo.E(var1, var17 + var16 - 3, var18 + var16 - 3, 4, mk.l | 0xFF000000);
         qo.E(var1, var17 + var16 - 3, var18 + var16 - 3, 3, var19.dot());
      }

      int var20;
      int var21;
      label154: {
         var20 = var17 + var16 + 8;
         var21 = Math.max(1, this.H.H + this.H.y - 6 - var20);
         ak var37 = var19;
         if (!var4) {
            if (var19.name() == null) {
               var38 = this.minecraft.getUser().getName();
               break label154;
            }

            var37 = var19;
         }

         var38 = var37.name();
      }

      String var22 = ri.D(var38, var21, ri.j.P);
      String var23 = ri.m(var19.status(), var21, ri.r.d);
      ri.x(var1, var22, var20, var18 + 1, mk.a, ri.j.P);
      ri.W(var1, var23, var20, var18 + 13, mk.D, ri.r.d);
      am var39 = this.H;
      if (!var4) {
         if (!this.H.G) {
            return;
         }

         var39 = this.H;
      }

      if (var39.S) {
         hm.B(var1, this.H.H, this.H.p, this.H.y, this.H.x, mk.u);
      }
   }

   private void m(GuiGraphicsExtractor var1) {
      am var3 = null;
      boolean var2 = mz.Y;

      for (am var5 : this.d) {
         am var10000 = var5;
         if (!var2) {
            if (!var5.D) {
               continue;
            }

            var10000 = var5;
         }

         var3 = var10000;
         break;
      }

      double var8;
      label59: {
         var8 = this.S.L(var3 != null ? 1.0 : 0.0, 180);
         am var10 = var3;
         if (!var2) {
            if (var3 == null) {
               break label59;
            }

            var10 = var3;
         }

         int var6 = var10.p - this.t.navigationTop() + this.p;
         p1 var11 = this;
         if (!var2) {
            if (!this.X1) {
               this.N.r(var6);
               this.X1 = true;
            }

            var11 = this;
         }

         var11.N.L(var6, 200);
      }

      byte var12 = (byte)(this.X1 ? 1 : 0);
      if (!var2) {
         if (!this.X1) {
            return;
         }

         double var13;
         var12 = (byte)((var13 = var8 - 0.01) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1));
      }

      if (var12 >= 0) {
         am var9 = this.d.getFirst();
         float var7 = this.t.navigationTop() - this.p + (float)this.N.r();
         bo.a(var1, var9.H, var7, var9.y, var9.x, mk.u, gb.n(mk.a, 0.075 * var8));
      }
   }

   @Override
   protected boolean accepts(ab var1, double var2, double var4) {
      double var15 = 0;
      int var19 = 0;
      double var9 = 0;
      boolean var6 = mz.Y;
      p1 var10000 = this;
      if (!var6) {
         if (!super.accepts(var1, var2, var4)) {
            return false;
         }

         var10000 = this;
      }

      byte var7 = (byte)(var10000.t.containsSidebar(var2, var4) ? 1 : 0);
      byte var8 = (byte)(this.d.contains(var1) ? 1 : 0);
      if (!var6) {
         if (var8 == 0) {
            if (var1 == this.H) {
               return (boolean)(var7 != 0);
            }

            label128: {
               byte var11 = var7;
               if (!var6) {
                  if (var7 != 0) {
                     return false;
                  }

                  var10000 = this;
                  if (var6) {
                     break label128;
                  }

                  var11 = (byte)(this.R.contains(var1) ? 1 : 0);
               }

               if (var11 == 0) {
                  boolean var13 = this.n.containsValue(var1);
                  if (var6) {
                     return var13;
                  }

                  if (!var13) {
                     return true;
                  }
               }

               var10000 = this;
            }

            p1 var17;
            label131: {
               byte var14 = (byte)(var10000.X() ? 1 : 0);
               if (!var6) {
                  if (var14 != 0) {
                     return false;
                  }

                  var15 = var4;
                  var17 = this;
                  if (var6) {
                     break label131;
                  }

                  double var20;
                  var14 = (byte)((var20 = var4 - this.t.bodyTop()) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1));
               }

               if (var14 < 0) {
                  return false;
               }

               var15 = var4;
               var17 = this;
            }

            label133: {
               double var18 = var17.t.bottom();
               if (!var6) {
                  if (!(var15 < var18)) {
                     return false;
                  }

                  var15 = var2;
                  var19 = this.t.contentX();
                  if (var6) {
                     break label133;
                  }

                  var18 = var19;
               }

               if (!(var15 >= var18)) {
                  return false;
               }

               var15 = var2;
               var19 = this.K();
            }

            double var21;
            int var16 = (var21 = var15 - var19) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
            if (var6) {
               return (boolean)(var16 != 0);
            }

            if (var16 < 0) {
               return true;
            }

            return false;
         }

         var8 = var7;
      }

      p1 var10001;
      label136: {
         if (!var6) {
            if (var8 == 0) {
               return false;
            }

            var9 = var4;
            var10001 = this;
            if (var6) {
               break label136;
            }

            double var22;
            var8 = (byte)((var22 = var4 - this.t.navigationTop()) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1));
         }

         if (var8 < 0) {
            return false;
         }

         var9 = var4;
         var10001 = this;
      }

      double var23;
      int var10 = (var23 = var9 - var10001.t.navigationBottom()) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
      return (boolean)(var6 ? (var10 != 0) : var10 < 0);
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      com.larpclient.ab var10 = null;
      int var12 = 0;
      boolean var14 = false;
      com.larpclient.am var17 = null;
      boolean var18 = false;
      int var26 = 0;
      int var23 = 0;
      net.minecraft.client.input.MouseButtonEvent var24 = null;
      double var25 = 0;
      com.larpclient.pz var30 = null;
      boolean var3 = mz.Y;
      p1 var10000 = this;
      if (!var3) {
         if (this.K) {
            return true;
         }

         this.b = true;
         var1 = this.S(var1);
         this.p();
         var10000 = this;
      }

      pz var4;
      label291: {
         var4 = var10000.w$pz();
         pz var9 = var4;
         if (!var3) {
            if (var4 == null) {
               var10 = null;
               break label291;
            }

            var9 = var4;
         }

         var10 = var9.d();
      }

      label285: {
         label295: {
            ab var5 = var10;
            ab var11 = var5;
            if (!var3) {
               if (var5 == null) {
                  break label295;
               }

               var11 = var5;
            }

            var12 = (var11.captureMouse(gk.z(var1)) ? 1 : 0);
            if (var3) {
               break label285;
            }

            if (var12 != 0) {
               return true;
            }
         }

         var12 = gk.z(var1);
      }

      label297: {
         if (!var3) {
            if (var12 <= 1) {
               break label297;
            }

            var12 = mz.g();
         }

         if (var3) {
            return (boolean)(var12 != 0);
         }

         if (var12 == q_.o(gk.z(var1))) {
            this.onClose();
            return true;
         }
      }

      label298: {
         label299: {
            label300: {
               pz var13 = var4;
               if (!var3) {
                  if (var4 == null) {
                     break label300;
                  }

                  var13 = var4;
               }

               var14 = var13.Y();
               if (var3) {
                  break label299;
               }

               if (var14) {
                  return var4.mouseClicked(var1, var2);
               }
            }

            var10000 = this;
            if (var3) {
               break label298;
            }

            var14 = mz.i(this, var1.x(), var1.y(), gk.z(var1), this.t);
         }

         if (var14) {
            pz var16 = var4;
            if (!var3) {
               if (var4 == null) {
                  return true;
               }

               var16 = var4;
            }

            var16.R();
            return true;
         }

         var10000 = this;
      }

      Iterator var6 = var10000.d.iterator();

      am var7;
      label323: {
         label246: {
            label245: {
               while (true) {
                  if (var6.hasNext()) {
                     var17 = (am)var6.next();
                     if (var3) {
                        break;
                     }

                     var7 = var17;
                     var18 = this.accepts(var7, var1.x(), var1.y());
                     if (var3) {
                        break label323;
                     }

                     if (var18) {
                        var18 = var7.D;
                        break label323;
                     }

                     if (!var3) {
                        continue;
                     }
                  }

                  var10000 = this;
                  if (!var3) {
                     if (this.t.containsSidebar(var1.x(), var1.y())) {
                        pz var20 = var4;
                        if (!var3) {
                           if (var4 == null) {
                              return super.mouseClicked(var1, var2);
                           }

                           var20 = var4;
                        }

                        var20.R();
                        return super.mouseClicked(var1, var2);
                     }

                     var10000 = this;
                  }

                  if (var3) {
                     break label246;
                  }

                  if (!(var10000.X$D() > 0.2)) {
                     break label245;
                  }

                  var10000 = this;
                  if (var3) {
                     break label246;
                  }

                  var17 = this.z;
                  break;
               }

               if (var17.contains(var1.x(), var1.y())) {
                  double var32;
                  int var22 = (var32 = var1.x() - this.b()) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
                  if (var3) {
                     return (boolean)(var22 != 0);
                  }

                  if (var22 < 0) {
                     return super.mouseClicked(var1, var2);
                  }
               }
            }

            var10000 = this;
         }

         label216: {
            label305: {
               label306: {
                  if (!var3) {
                     if (var10000.u != null) {
                        var26 = (this.t.containsWorkspace(var1.x(), var1.y()) ? 1 : 0);
                        break label216;
                     }

                     var10000 = this;
                     if (var3) {
                        break label306;
                     }
                  }

                  if (!(var10000.X$D() > 0.2)) {
                     break label305;
                  }

                  var10000 = this;
               }

               label307: {
                  var23 = (var10000.O ? 1 : 0);
                  label204:
                  if (!var3) {
                     if (var10000.O) {
                        var23 = (this.t.columns() ? 1 : 0);
                        if (var3) {
                           break label204;
                        }

                        if (var23 == 0) {
                           break label305;
                        }
                     }

                     var24 = var1;
                     if (var3) {
                        break label307;
                     }

                     double var33;
                     var23 = (byte)((var33 = var1.x() - this.t.moduleInspectorClipLeft(this.c)) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1));
                  }

                  if (var23 < 0) {
                     break label305;
                  }

                  var24 = var1;
               }

               p1 var31;
               label309: {
                  var25 = var24.x();
                  int var10001 = this.b();
                  if (!var3) {
                     if (!(var25 < var10001)) {
                        break label305;
                     }

                     var25 = var1.y();
                     var31 = this;
                     if (var3) {
                        break label309;
                     }

                     var10001 = this.Q$I();
                  }

                  if (!(var25 >= var10001)) {
                     break label305;
                  }

                  var25 = var1.y();
                  var31 = this;
               }

               double var34;
               var26 = (var34 = var25 - var31.u()) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
               if (var3) {
                  break label216;
               }

               if (var26 < 0) {
                  var26 = 1;
                  break label216;
               }
            }

            var26 = 0;
         }

         int var8 = var26;
         pz var27 = var4;
         if (!var3) {
            if (var4 != null && var8 != 0) {
               var10000 = this;
               if (!var3) {
                  if (this.k != null) {
                     this.k.blur();
                  }

                  this.k = this.G = null;
                  var10000 = this;
               }

               boolean var29 = var10000.O;
               if (!var3) {
                  label160: {
                     if (var10000.O) {
                        var30 = this.u;
                        if (var3) {
                           break label160;
                        }

                        if (this.u == null) {
                           return true;
                        }
                     }

                     var30 = var4;
                  }

                  var29 = var30.mouseClicked(var1, var2);
               }

               return var29;
            }

            var27 = var4;
         }

         if (!var3) {
            if (var27 == null) {
               return super.mouseClicked(var1, var2);
            }

            var27 = var4;
         }

         var27.R();
         return super.mouseClicked(var1, var2);
      }

      if (!var3) {
         label143: {
            if (var18) {
               var10000 = this;
               if (var3) {
                  break label143;
               }

               if (this.W.equals(a(-22543, 20534))) {
                  return var7.click(var1.x(), var1.y(), gk.z(var1));
               }
            }

            var10000 = this;
         }

         var18 = var10000.mouseClicked(var1, var2);
      }

      return var18;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      com.larpclient.pz var14 = null;
      int var15 = 0;
      boolean var17 = false;
      boolean var9 = mz.Y;
      p1 var10000 = this;
      if (!var9) {
         if (this.K) {
            return true;
         }

         var10000 = this;
      }

      label124: {
         pz var11;
         label119: {
            label125: {
               label126: {
                  Vector2f var10 = var10000.l(var1, var3);
                  var1 = var10.x;
                  var3 = var10.y;
                  this.p();
                  var11 = this.w$pz();
                  var14 = var11;
                  if (!var9) {
                     if (var11 == null) {
                        break label126;
                     }

                     var14 = var11;
                  }

                  if (var9) {
                     break label119;
                  }

                  if (var14.Y()) {
                     break label125;
                  }
               }

               var15 = (this.t.containsSidebar(var1, var3) ? 1 : 0);
               if (var9) {
                  break label124;
               }

               if (var15 != 0) {
                  double var18;
                  var15 = (var18 = var3 - this.t.navigationTop()) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
                  break label124;
               }
            }

            var14 = var11;
         }

         label101: {
            label100: {
               if (var14 != null) {
                  var10000 = this;
                  if (var9) {
                     break label100;
                  }

                  label97:
                  if (!this.O) {
                     var17 = this.t.detachedInspector();
                     if (!var9) {
                        if (var17) {
                           var10000 = this;
                           if (var9) {
                              break label100;
                           }

                           if (!(this.X$D() > 0.2)) {
                              break label97;
                           }
                        }

                        var17 = var11.mouseScrolled(var1, var3, var5, var7);
                     }

                     if (var9) {
                        break label101;
                     }

                     if (var17) {
                        return true;
                     }
                  }
               }

               var10000 = this;
            }

            var17 = var10000.W.equals(a(-22580, 4347));
         }

         if (!var9) {
            if (var17) {
               boolean var25 = this.X();
               if (var9) {
                  return var25;
               }

               if (!var25) {
                  double var19;
                  int var26 = (var19 = var1 - this.t.contentX()) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
                  if (var9) {
                     return (boolean)(var26 != 0);
                  }

                  if (var26 >= 0) {
                     double var20;
                     int var27 = (var20 = var1 - this.K()) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
                     if (var9) {
                        return (boolean)(var27 != 0);
                     }

                     if (var27 < 0) {
                        double var21;
                        int var28 = (var21 = var3 - this.t.bodyTop()) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                        if (var9) {
                           return (boolean)(var28 != 0);
                        }

                        if (var28 >= 0) {
                           double var22;
                           int var29 = (var22 = var3 - this.t.bottom()) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                           if (var9) {
                              return (boolean)(var29 != 0);
                           }

                           if (var29 < 0) {
                              this.J -= (int)(var7 * 27.0);
                              this.p();
                              return true;
                           }
                        }
                     }
                  }
               }
            }

            var17 = false;
         }

         return var17;
      }

      if (!var9) {
         if (var15 >= 0) {
            double var23;
            int var24 = (var23 = var3 - this.t.navigationBottom()) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
            if (var9) {
               return (boolean)(var24 != 0);
            }

            if (var24 < 0) {
               this.p -= (int)(var7 * 28.0);
               this.p();
            }
         }

         var15 = 1;
      }

      return (boolean)(var15 != 0);
   }

   @Override
   protected void focusChanged(ab var1) {
      Iterator var7 = null;
      int var8 = 0;
      boolean var2 = mz.Y;
      p1 var10000 = this;
      if (!var2) {
         if (this.d.contains(var1)) {
            label88: {
               int var6 = var1.p;
               kk var10001 = this.t;
               if (!var2) {
                  if (var1.p < this.t.navigationTop()) {
                     this.p = this.p - (this.t.navigationTop() - var1.p);
                     if (!var2) {
                        break label88;
                     }
                  }

                  var6 = var1.p + var1.x;
                  var10001 = this.t;
               }

               if (var6 > var10001.navigationBottom()) {
                  this.p = this.p + (var1.p + var1.x - this.t.navigationBottom());
               }
            }

            this.p();
         }

         var10000 = this;
      }

      label78:
      if (!var2) {
         if (!var10000.R.contains(var1)) {
            var10000 = this;
            if (var2) {
               break label78;
            }

            if (!this.n.containsValue(var1)) {
               return;
            }
         }

         var10000 = this;
      }

      Iterator var3 = var10000.n.entrySet().iterator();

      label68: {
         while (true) {
            label65:
            if (var3.hasNext()) {
               var7 = var3;
               if (var2) {
                  break;
               }

               label62: {
                  Entry var4 = (Entry)var3.next();
                  if (!var2) {
                     if (var4.getValue() != var1) {
                        break label62;
                     }

                     var1 = (ab)var4.getKey();
                  }

                  if (!var2) {
                     break label65;
                  }
               }

               if (!var2) {
                  continue;
               }
            }

            var7 = this;
            if (!var2) {
               if (!this.h.containsKey(var1)) {
                  var8 = var1.p;
                  break label68;
               }

               var7 = this.h.get(var1);
            }
            break;
         }

         var8 = ((a0)var7).p;
      }

      label47: {
         int var5 = var8;
         int var9 = var5;
         p1 var10 = this;
         if (!var2) {
            if (var5 < this.t.bodyTop()) {
               this.J = this.J - (this.t.bodyTop() - var5);
               if (!var2) {
                  break label47;
               }
            }

            var9 = var1.p + var1.x;
            var10 = this;
         }

         if (var9 > var10.t.bottom()) {
            this.J = this.J + (var1.p + var1.x - this.t.bottom());
         }
      }

      this.e.r(this.J);
      this.p();
   }

   static boolean b(int var0, ab var1, ab var2, Runnable var3) {
      boolean var4 = mz.Y;
      int var10000 = var0;
      if (!var4) {
         if (var0 == 256) {
            ab var5 = var1;
            if (!var4) {
               if (var1 != null) {
                  var1.key(var0);
               }

               var5 = var2;
            }

            label40: {
               if (!var4) {
                  if (var5 == null) {
                     break label40;
                  }

                  var5 = var2;
               }

               if (!var4) {
                  if (var5 == var1) {
                     break label40;
                  }

                  var5 = var2;
               }

               var5.key(var0);
            }

            var3.run();
            return true;
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      int var9 = 0;
      int var12 = 0;
      int var24 = 0;
      com.larpclient.pz var14 = null;
      com.larpclient.ab var18 = null;
      boolean var2 = mz.Y;
      p1 var10000 = this;
      if (!var2) {
         if (this.K) {
            return true;
         }

         var10000 = this;
      }

      pz var3;
      ab var23;
      label243: {
         var3 = var10000.w$pz();
         var9 = gk.t(var1);
         pz var10001 = var3;
         if (!var2) {
            if (var3 == null) {
               var23 = null;
               break label243;
            }

            var10001 = var3;
         }

         var23 = var10001.d();
      }

      boolean var10 = b(var9, var23, this.k, this::onClose);
      if (!var2) {
         if (!var10) {
            label233: {
               label232: {
                  label248: {
                     var10000 = this;
                     if (!var2) {
                        if (this.M == null) {
                           break label248;
                        }

                        var10000 = this;
                     }

                     var12 = (var10000.W.equals(a(-22543, 20534)) ? 1 : 0);
                     if (var2) {
                        break label232;
                     }

                     label225:
                     if (var12 != 0 && this.k == this.M) {
                        label250: {
                           pz var13 = var3;
                           if (!var2) {
                              if (var3 == null) {
                                 break label250;
                              }

                              var13 = var3;
                           }

                           var12 = (var13.Y() ? 1 : 0);
                           if (var2) {
                              break label232;
                           }

                           if (var12 != 0) {
                              break label225;
                           }
                        }

                        var12 = gk.t(var1);
                        if (var2) {
                           break label232;
                        }

                        if (var12 == 258) {
                           var12 = var1.modifiers();
                           var24 = 1;
                           if (var2) {
                              break label233;
                           }

                           if ((var12 & 1) == 0) {
                              var12 = (this.M.C() ? 1 : 0);
                              if (var2) {
                                 break label232;
                              }

                              if (var12 != 0) {
                                 return true;
                              }
                           }
                        }
                     }
                  }

                  var12 = gk.t(var1);
               }

               var24 = 258;
            }

            label274: {
               label200: {
                  if (var12 == var24) {
                     var14 = var3;
                     if (!var2) {
                        if (var3 == null) {
                           break label274;
                        }

                        var14 = var3;
                     }

                     if (var2) {
                        break label200;
                     }

                     if (!var14.Y()) {
                        break label274;
                     }
                  }

                  var14 = var3;
               }

               if (!var2) {
                  if (var14 == null) {
                     return super.keyPressed(var1);
                  }

                  var14 = var3;
               }

               if (var2) {
                  return var14.keyPressed(var1);
               }

               if (var14.d() != null) {
                  return var3.keyPressed(var1);
               }

               boolean var15 = var3.Y();
               if (var2) {
                  return var15;
               }

               if (var15) {
                  return var3.keyPressed(var1);
               }

               return super.keyPressed(var1);
            }

            ArrayList var4 = new ArrayList();
            this.s.stream().filter(var0 -> {
               boolean var1x = mz.Y;
               ab var10000x = var0;
               if (!var1x) {
                  if (!var0.C) {
                     return false;
                  }

                  var10000x = var0;
               }

               return var1x ? var10000x.J : var10000x.J;
            }).forEach(var4::add);
            pz var16 = var3;
            if (!var2) {
               label156:
               if (var3 != null) {
                  var10000 = this;
                  if (!var2) {
                     if (this.O) {
                        break label156;
                     }

                     var10000 = this;
                  }

                  if (!var2 && (!var10000.t.detachedInspector() || !var2 && this.X$D() > 0.2)) {
                     var4.addAll(var3.G());
                  }
               }

               var16 = var3;
            }

            label149: {
               label148: {
                  label255: {
                     if (!var2) {
                        if (var16 == null) {
                           break label255;
                        }

                        var16 = var3;
                     }

                     if (var2) {
                        break label148;
                     }

                     if (var16.d() != null) {
                        var16 = var3;
                        break label148;
                     }
                  }

                  var18 = this.k;
                  break label149;
               }

               var18 = var16.d();
            }

            ab var5 = var18;
            int var19 = var1.modifiers();
            if (!var2) {
               var19 = (var19 & 1) != 0 ? -1 : 1;
            }

            int var6 = var19;
            int var20;
            if (var5 == null) {
               var20 = var6;
               if (!var2) {
                  var20 = var6 > 0 ? -1 : 0;
               }
            } else {
               var20 = var4.indexOf(var5);
            }

            int var7 = var20;
            if (!var2) {
               if (this.k != null) {
                  this.k.blur();
               }

               this.k = null;
            }

            label133: {
               pz var21 = var3;
               if (!var2) {
                  if (var3 == null) {
                     break label133;
                  }

                  var21 = var3;
               }

               var21.R();
            }

            boolean var22 = var4.isEmpty();
            if (!var2) {
               label118:
               if (!var22) {
                  ab var8;
                  label123: {
                     var8 = (ab)var4.get(Math.floorMod(var7 + var6, var4.size()));
                     if (!var2) {
                        if (!this.s.contains(var8)) {
                           break label123;
                        }

                        this.k = var8;
                        var8.G = var8.S = true;
                        this.focusChanged(var8);
                     }

                     if (!var2) {
                        break label118;
                     }
                  }

                  var3.S(var8);
               }

               var22 = true;
            }

            return var22;
         }

         var10 = true;
      }

      return var10;
   }

   @Override
   public boolean charTyped(CharacterEvent var1) {
      boolean var2 = mz.Y;
      p1 var10000 = this;
      if (!var2) {
         if (this.K) {
            return true;
         }

         var10000 = this;
      }

      pz var3 = var10000.w$pz();
      pz var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return super.charTyped(var1);
         }

         var4 = var3;
      }

      if (var2) {
         return var4.charTyped(var1);
      } else {
         return var4.d() != null ? var3.charTyped(var1) : super.charTyped(var1);
      }
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      boolean var6 = mz.Y;
      boolean var10000 = this.K;
      if (!var6) {
         label46:
         if (!this.K) {
            p1 var13 = this;
            if (!var6) {
               if (this.O) {
                  break label46;
               }

               var13 = this;
            }

            label54: {
               Vector2f var7 = var13.l(var1.x(), var1.y());
               Vector2f var8 = this.l(var1.x() - var2, var1.y() - var4);
               var1 = this.S(var1);
               var2 = var7.x - var8.x;
               var4 = var7.y - var8.y;
               pz var9 = this.w$pz();
               pz var14 = var9;
               if (!var6) {
                  if (var9 == null) {
                     break label54;
                  }

                  var14 = var9;
               }

               var10000 = var14.mouseDragged(var1, var2, var4);
               if (var6) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }
            }

            var10000 = super.mouseDragged(var1, var2, var4);
            if (var6) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }

            return true;
         }

         var10000 = true;
      }

      return var10000;
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      boolean var2 = mz.Y;
      p1 var10000 = this;
      if (!var2) {
         this.b = false;
         var1 = this.S(var1);
         if (this.w() != null) {
            this.w().mouseReleased(var1);
         }

         var10000 = this;
      }

      return var10000.mouseReleased(var1);
   }

   public void tick() {
      int var2 = 0;
      boolean var1;
      p1 var10000;
      label42: {
         label43: {
            var1 = mz.Y;
            var10000 = this;
            if (!var1) {
               this.u();
               if (this.f) {
                  long var3;
                  var2 = (var3 = System.nanoTime() - this.P) == 0L ? 0 : (var3 < 0L ? -1 : 1);
                  if (var1) {
                     break label43;
                  }

                  if (var2 >= 0) {
                     this.f = false;
                     this.m();
                  }
               }

               var10000 = this;
            }

            if (var1) {
               break label42;
            }

            var2 = (var10000.K ? 1 : 0);
         }

         if (var2 != 0) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.w() == null) {
            return;
         }

         var10000 = this;
      }

      var10000.w().tick();
   }

   @Override
   public void rememberView() {
      label18: {
         boolean var1 = mz.Y;
         p1 var10000 = this;
         if (!var1) {
            if (this.E == q4.q) {
               break label18;
            }

            var10000 = this;
         }

         m1.g = var10000.E.name();
      }

      m1.y = new m1.n(this.W, this.D == null ? "" : this.D.getName(), this.v, this.J, this.L.N);
   }

   public void removed() {
      boolean var1;
      p1 var10000;
      var1 = mz.Y;
      var10000 = this;
      label35:
      if (!var1) {
         if (this.C != null) {
            var10000 = this;
            if (var1) {
               break label35;
            }

            if (!this.K) {
               this.C.f();
            }
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.u != null) {
            this.u.suspend();
         }

         this.L.suspend();
         if (var1) {
            return;
         }

         this.rememberView();
         var10000 = this;
      }

      if (var10000.r) {
         this.A();
      }

      mz.H$V();
      gw.a(a(-22552, 20280), a(-22545, -24487));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
