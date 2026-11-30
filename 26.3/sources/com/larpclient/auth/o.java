package com.larpclient.auth;

import com.larpclient.ad;
import com.larpclient.b5;
import com.larpclient.bo;
import com.larpclient.g5;
import com.larpclient.gb;
import com.larpclient.gk;
import com.larpclient.gw;
import com.larpclient.hm;
import com.larpclient.ke;
import com.larpclient.mk;
import com.larpclient.mz;
import com.larpclient.p9;
import com.larpclient.qo;
import com.larpclient.rd;
import com.larpclient.ri;
import com.larpclient.sk;
import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;

public class o extends Screen {
   private static  Identifier z;
   private static  Identifier y;
   private static final long b = Long.MIN_VALUE;
   static final int M = 520;
   static final int JK = 340;
   static final int h = 1100;
   static final int C = 420;
   static final int N = 380;
   static final int W = 460;
   static final int JP = 240;
   static final int F = 900;
   static final int q = 320;
   private static final double Jm = 0.88;
   private static final double Jd = 1600.0;
   private static final double v = 1500.0;
   private static final int U = 20;
   private static final int Jl = 30;
   private static final int P = 28;
   private static final int e = 4;
   private static final int K = 11;
   private static  ri.j H;
   private static  ri.j m;
   private static  ri.j f;
   private static final float w = 1.12F;
   private final Screen d;
   private final ClientLevel G;
   private String S = "";
   private String JS = "";
   private String Ja = "";
   private boolean r;
   private boolean Y;
   private Boolean JX;
   private String Jb = "";
   private EditBox E;
   private Button L;
   private Button u;
   private o.m JQ;
   private o.m B;
   private final ad a = new ad(this);
   private final long p = A();
   private long Z = Long.MIN_VALUE;
   private long JO = Long.MIN_VALUE;
   private long X = Long.MIN_VALUE;
   private long Jw = Long.MIN_VALUE;
   private o.u D;
   private String JY = "";
   private double V;
   private int T = -4934470;
   private boolean c;
   private String O = "Contacting larpclient.com";
   private boolean R;
   private final sk n = new sk(0.0, o::A);
   private final sk J = new sk(0.0, o::A);
   private final sk I = new sk(0.0, o::A);
   private boolean A;
   private int s;
   private int k;
   private int Jt;
   private int Q;
   private int l;
   private int g;
   private int t;
   private double Jr = 1.0;
   private double x = 1.0;
   private double i;
   private double o;
   private String j = "";
   private static  String[] ab;
   private static  String[] bb;

   public o() {
      this(null);
   }

   public o(Screen var1) {
      super(Component.literal("Activate Larp Client"));
      this.d = var1;
      this.G = Minecraft.getInstance().level;
      this.Ja = String.valueOf(com.larpclient.auth.v.j());
      this.JS = I(this.Ja);
      String var2 = com.larpclient.auth.v.Q();
      if (var2 != null) {
         this.S = var2;
      }
   }

   private static long A() {
      return System.nanoTime();
   }

   private static double h(long var0) {
      boolean var2 = com.larpclient.auth.l.v;
      long var10000 = var0;
      if (!var2) {
         if (var0 == Long.MIN_VALUE) {
            return 0.0;
         }

         var10000 = A() - var0;
      }

      return var10000 / 1000000.0;
   }

   protected void init() {
      boolean var1;
      label22: {
         boolean var10000 = com.larpclient.auth.l.v;
         this.Jt = Math.min(308, this.width - 24);
         var1 = var10000;
         this.E = new EditBox(this.minecraft.font, 0, 0, 10, 12, Component.literal("License key"));
         this.E.setMaxLength(64);
         this.E.setBordered(false);
         this.E.setTextShadow(false);
         this.E.setTextColor(mk.a);
         this.E.setTextColorUneditable(mk.D);
         this.E.addFormatter((var0, var1x) -> ri.S(var0, ri.j.e).getVisualOrderText());
         this.E.setValue(this.S);
         this.E.setResponder(this::u);
         this.addRenderableWidget(this.E);
         this.L = (Button)this.addRenderableWidget(
            new Button(0, 0, 10, 28, Component.literal("Activate"), var1x -> this.q(), var0 -> (MutableComponent)var0.get()) {
               private final sk B = new sk(0.0, o::A);

               protected void extractContents(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
                  boolean var5;
                  double var20;
                  label76: {
                     label75: {
                        var5 = com.larpclient.auth.l.v;
                        var var10001 = this;
                        if (!var5) {
                           if (!this.active) {
                              break label75;
                           }

                           var10001 = this;
                        }

                        if (var10001.isHoveredOrFocused()) {
                           var20 = 1.0;
                           break label76;
                        }
                     }

                     var20 = 0.0;
                  }

                  double var6 = this.B.L(var20, 160);
                  g5 var8 = g5.C(o.this.x);

                  try {
                     label80: {
                        int var10000x = (com.larpclient.DecompiledValues.integer(this.active));
                        if (!var5) {
                           var10000x = this.active ? gb.o(mk.W | 0xFF000000, -1, 0.16 * var6) : mk.N;
                        }

                        int var9 = var10000x;
                        int var10 = this.getX();
                        int var11 = this.getY();
                        int var12 = this.getWidth();
                        int var13 = this.getHeight();
                        bo.g(var1, var10, var11 + 1, var12, var13, mk.v + 1, 6.0F, 0, 1342177280);
                        hm.g(var1, var10, var11, var12, var13, mk.v + 1, var9, 1.0);
                        String var14 = this.getMessage().getString();
                        float var15 = 1.1F;
                        float var10002 = var10 + (var12 - com.larpclient.auth.o.K(var14, com.larpclient.auth.o.f, var15)) / 2.0F;
                        float var10003 = var11;
                        int var10004 = var13;
                        if (!var5) {
                           var10003 = var10003 + (var13 - 9.0F * var15) / 2.0F + 0.5F;
                           var10004 = this.active ? com.larpclient.auth.o.G(var9) : mk.D;
                        }

                        com.larpclient.auth.o.J(var1, var14, var10002, var10003, var10004, com.larpclient.auth.o.f, var15);
                        boolean var18 = this.isFocused();
                        if (!var5) {
                           if (!var18) {
                              break label80;
                           }

                           var18 = com.larpclient.auth.o.K();
                        }

                        if (var18) {
                           hm.B(var1, var10, var11, var12, var13, mk.v + 1);
                        }
                     }
                  } catch (Throwable var17) {
                     if (!var5 && var8 != null) {
                        try {
                           var8.close();
                        } catch (Throwable var16) {
                           var17.addSuppressed(var16);
                        }
                     }

                     throw var17;
                  }

                  g5 var19 = var8;
                  if (!var5) {
                     if (var8 == null) {
                        return;
                     }

                     var19 = var8;
                  }

                  var19.close();
               }
            }
         );
         this.JQ = (o.m)this.addRenderableWidget(new o.m("Paste", this::F));
         this.B = (o.m)this.addRenderableWidget(new o.m("Client updates", () -> mz.U(this)));
         this.u = (Button)this.addRenderableWidget(
            new ke(Component.literal("Microsoft accounts"), ke.a.w, this.a::j, new b5.r(Math.max(4, this.width - 170), 8, Math.min(162, this.width - 8), 22))
         );
         this.a.W(new b5.r(this.u.getX(), this.u.getY(), this.u.getWidth(), this.u.getHeight()));
         o var2 = this;
         if (!var1) {
            this.A = false;
            this.V();
            this.w();
            if (this.Z != Long.MIN_VALUE) {
               break label22;
            }

            var2 = this;
         }

         var2.setInitialFocus(this.E);
      }

      if (Module.Z) {
         com.larpclient.auth.l.v = !var1;
      }
   }

   private boolean G() {
      boolean var1 = com.larpclient.auth.l.v;
      int var10000 = this.height;
      if (!var1) {
         var10000 = this.height < 270 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private int c() {
      return 50;
   }

   private int y() {
      boolean var1 = com.larpclient.auth.l.v;
      byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.G()));
      if (!var1) {
         var10000 = (byte)(var10000 != 0 ? 76 : 94);
      }

      return var10000;
   }

   private int t() {
      return this.y() + 14;
   }

   private int x(int var1) {
      return this.t() + 30 + 14 + var1;
   }

   private int X(int var1) {
      return this.x(var1) + 28 + 18;
   }

   private List<String> f() {
      boolean var1 = com.larpclient.auth.l.v;
      o var10000 = this;
      if (!var1) {
         if (this.JS.isBlank()) {
            return List.of();
         }

         var10000 = this;
      }

      return W(var10000.JS, this.Jt - 40 - 14, 2);
   }

   private void w() {
      double var16 = 0;

      int var10000 = (com.larpclient.DecompiledValues.integer(com.larpclient.auth.l.v));
      double var2 = sk.y.y.p(h(this.p) / 520.0);
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = this.f().size();
      byte var10001 = 11;
      if (!var1) {
         var10000 *= 11;
         var10001 = (byte)(this.f().isEmpty() ? 0 : 4);
      }

      int var4 = var10000 + var10001;
      if (!var1) {
         if (!this.A) {
            this.I.r(var4);
            this.A = true;
         }

         this.t = (int)Math.round(this.I.f(var4, 220, sk.y.G));
         this.Q = this.X(this.t) + 30;
         this.s = (this.width - this.Jt) / 2;
         this.k = (this.height - this.Q) / 2 + (int)Math.round((1.0 - var2) * 12.0);
      }

      double var5;
      label50: {
         var5 = this.n.f(this.Z != Long.MIN_VALUE ? 1.0 : 0.0, 340, sk.y.n);
         o var15 = this;
         if (!var1) {
            if (this.Jw == Long.MIN_VALUE) {
               var16 = 0.0;
               break label50;
            }

            var15 = this;
         }

         var16 = Math.clamp((h(var15.Jw) - 900.0) / 320.0, 0.0, 1.0);
      }

      label44: {
         label57: {
            double var7 = var16;
            this.o = sk.y.Y.p(var7);
            this.Jr = sk.y.G.p(h(this.p) / 416.0) * (1.0 - this.o);
            this.x = Math.clamp(1.0 - var5 / 0.45, 0.0, 1.0);
            this.i = Math.clamp((var5 - 0.55) / 0.45, 0.0, 1.0);
            this.l = (int)Math.round(-var5 * 8.0);
            this.g = (int)Math.round((1.0 - var5) * 8.0);
            int var9 = (int)Math.round(this.v());
            int var10 = this.s + 20;
            int var11 = this.Jt - 40;
            int var12 = this.k + this.t() + this.l + (int)Math.round(n(this.H(90)));
            this.E.setX(var10 + 11 + var9);
            this.E.setY(var12 + 9 + 2);
            this.E.setWidth(var11 - 22);
            o var17 = this;
            if (!var1) {
               this.JQ.setX(var10 + var11 - this.JQ.getWidth() + 4);
               this.JQ.setY(this.k + this.y() - 4 + this.l + (int)Math.round(n(this.H(90))));
               this.L.setX(var10);
               this.L.setY(this.k + this.x(this.t) + this.l + (int)Math.round(n(this.H(140))));
               this.L.setWidth(var11);
               this.B.setX(this.s + 20 - 4);
               this.B.setY(this.k + this.Q - 22);
               if (!(this.x > 0.02)) {
                  break label57;
               }

               var17 = this;
            }

            long var19;
            var10000 = (var19 = var17.Jw - Long.MIN_VALUE) == 0L ? 0 : (var19 < 0L ? -1 : 1);
            if (var1) {
               break label44;
            }

            if ((var10000 == 0)) {
               var10000 = 1;
               break label44;
            }
         }

         var10000 = 0;
      }

      int var13 = var10000;
      this.E.visible = com.larpclient.DecompiledValues.bool(this.L.visible = this.JQ.visible = (var13 != 0));
      this.JQ.E = this.x;
   }

   private double H(int var1) {
      return sk.y.y.p((h(this.p) - var1) / 520.0);
   }

   private static double n(double var0) {
      return (1.0 - var0) * 6.0;
   }

   private double v() {
      boolean var1 = com.larpclient.auth.l.v;
      o var10000 = this;
      if (!var1) {
         if (this.X == Long.MIN_VALUE) {
            return 0.0;
         }

         var10000 = this;
      }

      double var2 = h(var10000.X) / 460.0;
      double var4 = var2;
      if (!var1) {
         label28:
         if (!(var2 <= 0.0)) {
            double var5 = var2;
            if (!var1) {
               if (var2 >= 1.0) {
                  break label28;
               }

               var5 = Math.sin(var2 * Math.PI * 7.0) * 5.0 * (1.0 - var2) * (1.0 - var2);
            }

            return var5;
         }

         var4 = 0.0;
      }

      return var4;
   }

   private void V() {
      boolean var1;
      int var10000;
      var1 = com.larpclient.auth.l.v;
      long var6;
      var10000 = (var6 = this.Z - Long.MIN_VALUE) == 0L ? 0 : (var6 < 0L ? -1 : 1);
      label64:
      if (!var1) {
         if ((var10000 == 0)) {
            long var7;
            var10000 = (var7 = this.Jw - Long.MIN_VALUE) == 0L ? 0 : (var7 < 0L ? -1 : 1);
            if (var1) {
               break label64;
            }

            if ((var10000 == 0)) {
               var10000 = (com.larpclient.DecompiledValues.integer(com.larpclient.auth.v.h()));
               if (var1) {
                  break label64;
               }

               if ((var10000 == 0)) {
                  var10000 = 0;
                  break label64;
               }
            }
         }

         var10000 = 1;
      }

      int var2 = var10000;
      int var10001 = var2;
      if (!var1) {
         var10001 = ((var2 == 0) ? 1 : 0);
      }

      this.E.setEditable((var10001 != 0));
      var10001 = var2;
      if (!var1) {
         var10001 = ((var2 == 0) ? 1 : 0);
      }

      this.L.active = com.larpclient.DecompiledValues.bool(var10001);
      var10001 = var2;
      if (!var1) {
         var10001 = ((var2 == 0) ? 1 : 0);
      }

      this.JQ.active = com.larpclient.DecompiledValues.bool(var10001);
      long var8;
      var10001 = (var8 = this.Jw - Long.MIN_VALUE) == 0L ? 0 : (var8 < 0L ? -1 : 1);
      if (!var1) {
         var10001 = ((var10001 == 0) ? 1 : 0);
      }

      this.B.active = com.larpclient.DecompiledValues.bool(var10001);
      this.u.active = (var2 == 0) && this.minecraft.level == null;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      boolean var5;
      int var33;
      boolean var10000 = com.larpclient.auth.l.v;
      this.d();
      var5 = var10000;
      this.w();
      this.E.setTextColor(gb.b(mk.a, this.Jr * this.x));
      this.E.setTextColorUneditable(gb.b(mk.D, this.Jr * this.x));
      var33 = (com.larpclient.DecompiledValues.integer(this.a.c()));
      label233:
      if (!var5) {
         if (var33 == 0) {
            long var35;
            var33 = (var35 = this.Jw - Long.MIN_VALUE) == 0L ? 0 : (var35 < 0L ? -1 : 1);
            if (var5) {
               break label233;
            }

            if (var33 == 0) {
               var33 = 0;
               break label233;
            }
         }

         var33 = 1;
      }

      int var6 = var33;
      var1.pose().pushMatrix();
      boolean var19 = false /* VF: Semaphore variable */;

      label224: {
         try {
            var19 = true;
            g5 var7 = g5.C(this.Jr);

            try {
               o var34 = this;
               if (!var5) {
                  if (this.o > 0.0) {
                     float var8 = (float)(1.0 - 0.025 * this.o);
                     var1.pose().translate(this.width / 2.0F, this.height / 2.0F).scale(var8, var8).translate(-this.width / 2.0F, -this.height / 2.0F);
                  }

                  hm.e(var1, this.s, this.k, this.Jt, this.Q);
                  this.R(var1);
                  var34 = this;
               }

               label196:
               if (!var5) {
                  if (var34.x > 0.001) {
                     var34 = this;
                     if (var5) {
                        break label196;
                     }

                     g5 var27 = g5.C(this.x);

                     try {
                        this.o(var1);
                     } catch (Throwable var23) {
                        if (!var5 && var27 != null) {
                           try {
                              var27.close();
                           } catch (Throwable var22) {
                              var23.addSuppressed(var22);
                           }
                        }

                        throw var23;
                     }

                     if (var27 != null) {
                        var27.close();
                     }
                  }

                  var34 = this;
               }

               GuiGraphicsExtractor var10001;
               label208: {
                  if (!var5) {
                     if (var34.i > 0.001) {
                        g5 var28 = g5.C(this.i);

                        try {
                           var34 = this;
                           var10001 = var1;
                           if (var5) {
                              break label208;
                           }

                           this.H(var1);
                        } catch (Throwable var24) {
                           if (!var5 && var28 != null) {
                              try {
                                 var28.close();
                              } catch (Throwable var21) {
                                 var24.addSuppressed(var21);
                              }
                           }

                           throw var24;
                        }

                        if (var28 != null) {
                           var28.close();
                        }
                     }

                     this.U(var1);
                     var34 = this;
                  }

                  var10001 = var1;
               }

               int var10002 = var6;
               if (!var5) {
                  var10002 = var6 != 0 ? -1 : var2;
               }

               int var10003 = var6;
               if (!var5) {
                  var10003 = var6 != 0 ? -1 : var3;
               }

               var34.extractRenderState(var10001, var10002, var10003, var4);
               if (var5) {
                  var19 = false;
                  break label224;
               }
            } catch (Throwable var25) {
               if (!var5 && var7 != null) {
                  try {
                     var7.close();
                  } catch (Throwable var20) {
                     var25.addSuppressed(var20);
                  }
               }

               throw var25;
            }

            if (var7 != null) {
               var7.close();
               var19 = false;
            } else {
               var19 = false;
            }
         } finally {
            if (var19) {
               var1.pose().popMatrix();
            }
         }

         var1.pose().popMatrix();
      }

      this.a.H(var1, var2, var3);
   }

   private void R(GuiGraphicsExtractor var1) {
      int var2 = this.k + 18 + (int)Math.round(n(this.H(0)));
      j(var1, z, this.s + 20, var2, 16.0F, 64, mk.a);
      J(var1, "LarpClient", this.s + 20 + 23, var2 + 3, mk.a, m, 1.12F);
      String var3 = "v" + rd.p;
      J(var1, var3, this.s + this.Jt - 20 - K(var3, H, 1.0F), var2 + 4, mk.d, H, 1.0F);
   }

   private void o(GuiGraphicsExtractor var1) {
      int var3 = this.s + 20;
      boolean var2 = com.larpclient.auth.l.v;
      int var4 = this.Jt - 40;
      int var5 = this.l + (int)Math.round(n(this.H(45)));
      J(var1, "Enter your license key", var3, this.k + this.c() + var5, mk.a, ri.j.m, 1.0F);
      o var10000 = this;
      if (!var2) {
         if (!this.G()) {
            J(var1, "You can find it on your profile at larpclient.com.", var3, this.k + this.c() + 20 + var5, mk.D, H, 1.12F);
         }

         var10000 = this;
      }

      int var7;
      int var8;
      double var26;
      label116: {
         label115: {
            int var6 = var10000.l + (int)Math.round(n(this.H(90)));
            J(var1, "LICENSE KEY", var3, this.k + this.y() + var6, mk.d, ri.j.Y, 1.1F);
            var7 = (int)Math.round(this.v());
            var8 = this.k + this.t() + var6;
            o var10001 = this;
            if (!var2) {
               if (!this.E.isFocused()) {
                  break label115;
               }

               var10001 = this;
            }

            if (var10001.Z == Long.MIN_VALUE) {
               var26 = 1.0;
               break label116;
            }
         }

         var26 = 0.0;
      }

      double var9 = this.J.L(var26, 160);
      hm.G(var1, var3 + var7, var8, var4, 30, mk.v + 1, this.r ? 0.0 : var9);
      var10000 = this;
      if (!var2) {
         if (this.r) {
            bo.J(var1, var3 + var7, var8, var4, 30.0F, mk.v + 1, gb.n(-24915, 0.8), gb.n(-24915, 0.55));
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.S.isEmpty()) {
            J(var1, "Paste or type your key", var3 + 11 + var7, var8 + 9.96F + 0.5F, mk.d, H, 1.12F);
         }

         var10000 = this;
      }

      List var11 = var10000.f();
      if (!var11.isEmpty()) {
         double var12 = Math.clamp(this.I.r() / (var11.size() * 11 + 4.0), 0.0, 1.0);
         g5 var14 = g5.C(var12);

         try {
            int var22 = (com.larpclient.DecompiledValues.integer(this.r));
            if (!var2) {
               var22 = this.r ? -24915 : mk.D;
            }

            int var15 = var22;
            int var16 = var8 + 30 + 8;
            int var23 = (com.larpclient.DecompiledValues.integer(this.r));
            if (!var2) {
               var23 = this.r ? 14 : 1;
            }

            int var17 = var23;
            byte var24 = (byte)(com.larpclient.DecompiledValues.byteValue(this.r));
            if (!var2) {
               if (this.r) {
                  j(var1, y, var3 + 1, var16, 9.0F, 96, var15);
               }

               var24 = 0;
            }

            int var18 = var24;

            while (var18 < var11.size()) {
               J(var1, (String)var11.get(var18), var3 + var17, var16 + var18 * 11, var15, H, 1.064F);
               if (var2) {
                  return;
               }

               var18++;
               if (var2) {
                  break;
               }
            }
         } catch (Throwable var20) {
            if (!var2 && var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var19) {
                  var20.addSuppressed(var19);
               }
            }

            throw var20;
         }

         g5 var25 = var14;
         if (!var2) {
            if (var14 == null) {
               return;
            }

            var25 = var14;
         }

         var25.close();
      }
   }

   private void H(GuiGraphicsExtractor var1) {
      GuiGraphicsExtractor var35 = null;
      int var36 = 0;
      int var41 = 0;
      String var48 = null;
      int var3 = this.s + 20;
      int var4 = this.Jt - 40;
      boolean var2 = com.larpclient.auth.l.v;
      int var5 = this.k + this.c() + this.g;
      double var6 = this.Jw == Long.MIN_VALUE ? 0.0 : sk.y.G.p(h(this.Jw) / 240.0);
      double var10000 = var6;
      if (!var2) {
         label359:
         if (var6 < 1.0) {
            g5 var8 = g5.C(1.0 - var6);

            try {
               GuiGraphicsExtractor var33 = var1;
               String var10001 = "Checking license";
               if (!var2) {
                  J(var1, var10001, var3, var5, mk.a, ri.j.m, 1.0F);
                  var33 = var1;
                  var10001 = this.R ? this.p() : "Checking your saved session";
               }

               J(var33, var10001, var3, var5 + 20, mk.D, H, 1.12F);
               if (var2) {
                  break label359;
               }
            } catch (Throwable var27) {
               if (!var2 && var8 != null) {
                  try {
                     var8.close();
                  } catch (Throwable var24) {
                     var27.addSuppressed(var24);
                  }
               }

               throw var27;
            }

            if (var8 != null) {
               var8.close();
            }
         }

         var10000 = var6;
      }

      double var49;
      int var34 = (var49 = var10000 - 0.0) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1);
      if (!var2) {
         label339:
         if (var34 > 0) {
            g5 var28 = g5.C(var6);

            try {
               float var9;
               String var44;
               label345: {
                  var9 = (float)(2.0 * (1.0 - var6));
                  var35 = var1;
                  var44 = "License activated";
                  if (!var2) {
                     J(var1, var44, var3, var5 + var9, mk.a, ri.j.m, 1.0F);
                     var35 = var1;
                     if (this.j.isEmpty()) {
                        var44 = "Your license is active on this install.";
                        break label345;
                     }

                     var44 = this.j;
                  }

                  var44 = "Signed in as " + var44;
               }

               J(var35, var44, var3, var5 + 20 + var9, mk.D, H, 1.12F);
               if (var2) {
                  break label339;
               }
            } catch (Throwable var26) {
               if (!var2 && var28 != null) {
                  try {
                     var28.close();
                  } catch (Throwable var23) {
                     var26.addSuppressed(var23);
                  }
               }

               throw var26;
            }

            if (var28 != null) {
               var28.close();
            }
         }

         var34 = this.k + this.c() + 32;
      }

      int var10;
      int var29 = var34;
      int var30 = this.k + this.Q - 30;
      var10 = var29 + (var30 - var29 - 22) / 2 + this.g;
      long var50;
      var36 = (var50 = this.Z - Long.MIN_VALUE) == 0L ? 0 : (var50 < 0L ? -1 : 1);
      label335:
      if (!var2) {
         if (var36 == 0) {
            long var51;
            var36 = (var51 = this.Jw - Long.MIN_VALUE) == 0L ? 0 : (var51 < 0L ? -1 : 1);
            if (var2) {
               break label335;
            }

            if (var36 == 0) {
               var36 = 0;
               break label335;
            }
         }

         var36 = 1;
      }

      int var11 = var36;
      int var37 = var11;
      if (!var2) {
         if (var11 != 0) {
            label323: {
               o var38 = this;
               if (!var2) {
                  if (this.JO == Long.MIN_VALUE) {
                     var10000 = 0.0;
                     break label323;
                  }

                  var38 = this;
               }

               var10000 = Math.clamp(h(var38.JO) / 420.0, 0.0, 1.0);
            }

            double var12;
            label317: {
               label369: {
                  var12 = var10000;
                  o var40 = this;
                  if (!var2) {
                     if (this.D != ((o.u)null).B) {
                        break label369;
                     }

                     var40 = this;
                  }

                  long var52;
                  var41 = (var52 = var40.JO - Long.MIN_VALUE) == 0L ? 0 : (var52 < 0L ? -1 : 1);
                  if (var2) {
                     break label317;
                  }

                  if (var41 != 0) {
                     var41 = 1;
                     break label317;
                  }
               }

               var41 = 0;
            }

            int var14 = var41;
            int var15 = gb.o(-4934470, mk.a, var12);
            this.V = this.z();
            int var45 = var14;
            if (!var2) {
               var45 = var14 != 0 ? gb.o(var15, -24915, var12) : var15;
            }

            label305: {
               label370: {
                  this.T = var45;
                  var45 = var14;
                  if (!var2) {
                     if (var14 == 0) {
                        break label370;
                     }

                     double var53;
                     var45 = (var53 = var12 - 0.5) == 0.0 ? 0 : (var53 < 0.0 ? -1 : 1);
                  }

                  if (var2) {
                     break label305;
                  }

                  if (var45 > 0) {
                     var45 = 1;
                     break label305;
                  }
               }

               var45 = 0;
            }

            label294: {
               this.c = com.larpclient.DecompiledValues.bool(var45);
               o var47 = this;
               if (!var2) {
                  if (this.c) {
                     var48 = "Key not accepted";
                     break label294;
                  }

                  var47 = this;
               }

               var48 = var47.Jw != Long.MIN_VALUE ? "Opening Larp Client" : "Contacting larpclient.com";
            }

            this.O = var48;
         }

         var37 = (int)Math.round(var4 * this.V);
      }

      int var31 = var37;
      bo.a(var1, var3, var10, var4, 4.0F, 2.0F, 352321535);
      int var42 = var31;
      if (!var2) {
         if (var31 > 0) {
            bo.a(var1, var3, var10, Math.max(4, var31), 4.0F, 2.0F, this.T);
         }

         var42 = var11;
      }

      label371: {
         if (!var2) {
            if (var42 == 0) {
               break label371;
            }

            long var54;
            var42 = (var54 = this.JO - Long.MIN_VALUE) == 0L ? 0 : (var54 < 0L ? -1 : 1);
         }

         if (!var2) {
            if (var42 != 0) {
               break label371;
            }

            var42 = var31;
         }

         if (var42 > 4) {
            double var13 = h(this.Z) % 1500.0 / 1500.0;
            float var32 = 18.0F;
            float var16 = (float)(var3 - 2.0F * var32 + (var31 + 2.0F * var32) * var13);
            var1.enableScissor(var3, var10, var3 + var31, var10 + 4);

            try {
               bo.j(var1, var16, var10, var32, 4.0F, 0.0F, 16777215, -1711276033);
               bo.j(var1, var16 + var32, var10, var32, 4.0F, 0.0F, -1711276033, 16777215);
            } finally {
               var1.disableScissor();
            }
         }
      }

      float var10002 = var3;
      float var10003 = var10 + 4 + 9;
      int var10004 = (com.larpclient.DecompiledValues.integer(this.c));
      if (!var2) {
         var10004 = this.c ? -24915 : mk.d;
      }

      J(var1, this.O, var10002, var10003, var10004, H, 1.0F);
   }

   private double z() {
      o var4;
      label23: {
         boolean var1 = com.larpclient.auth.l.v;
         long var10000 = this.Z;
         if (!var1) {
            if (this.Z == Long.MIN_VALUE) {
               return 0.0;
            }

            var4 = this;
            if (var1) {
               break label23;
            }

            var10000 = this.JO;
         }

         if (var10000 == Long.MIN_VALUE) {
            return P(h(this.Z));
         }

         var4 = this;
      }

      double var2 = P((var4.JO - this.Z) / 1000000.0);
      return var2 + (1.0 - var2) * sk.y.G.p(h(this.JO) / 420.0);
   }

   private static double P(double var0) {
      return 0.88 * (1.0 - Math.exp(-Math.max(0.0, var0) / 1600.0));
   }

   private void U(GuiGraphicsExtractor var1) {
      int var2 = this.k + this.Q - 30;
      qo.n(var1, this.s + 1, var2, this.Jt - 2, false, mk.G);
      if (this.Jt >= 230) {
         String var3 = "Esc to quit";
         J(var1, var3, this.s + this.Jt - 20 - K(var3, H, 1.0F), var2 + 11, mk.d, H, 1.0F);
      }
   }

   private String p() {
      boolean var10000 = com.larpclient.auth.l.v;
      String var2 = this.S.trim();
      boolean var1 = var10000;
      String var3 = var2;
      if (!var1) {
         if (var2.length() < 8) {
            return "Talking to larpclient.com";
         }

         var3 = "Key ending in " + var2.substring(var2.length() - 4).toUpperCase(Locale.ROOT);
      }

      return var3;
   }

   private static String I(String var0) {
      boolean var1 = com.larpclient.auth.l.v;
      String var10000 = var0;
      if (!var1) {
         if (var0 != null) {
            if (var1) {
               return var0;
            }

            if (!var0.startsWith("Checking")) {
               return var0;
            }
         }

         var10000 = "";
      }

      return var10000;
   }

   private static boolean K() {
      return Minecraft.getInstance().getLastInputType().isKeyboard();
   }

   private static int G(int var0) {
      int var2 = var0 >>> 16 & 0xFF;
      boolean var1 = com.larpclient.auth.l.v;
      int var3 = var0 >>> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      int var10000 = var2 * 299 + var3 * 587 + var4 * 114;
      if (!var1) {
         var10000 = var10000 / 1000 > 150 ? -15658732 : -657931;
      }

      return var10000;
   }

   private void u(String var1) {
      boolean var2 = com.larpclient.auth.l.v;
      o var10000 = this;
      if (!var2) {
         this.S = var1;
         if (!this.r) {
            return;
         }

         this.r = false;
         var10000 = this;
      }

      var10000.JS = "";
   }

   private void F() {
      boolean var1;
      String var5;
      label30: {
         boolean var10000 = com.larpclient.auth.l.v;
         String var2 = this.minecraft.keyboardHandler.getClipboard();
         var1 = var10000;
         var5 = var2;
         if (!var1) {
            if (var2 == null) {
               var5 = "";
               break label30;
            }

            var5 = var2.strip();
         }

         var5 = var5.replaceAll("\\s+", "");
      }

      String var3 = var5;
      if (!var1) {
         if (!var3.isEmpty()) {
            String var10001 = var3;
            if (!var1) {
               var10001 = var3.length() > 64 ? var3.substring(0, 64) : var3;
            }

            this.E.setValue(var10001);
            this.setFocused(this.E);
            this.E.moveCursorToEnd(false);
            gw.C("Auth", "License key pasted on the license screen ({} characters)", this.E.getValue().length());
            return;
         }

         this.JS = "The clipboard has no text to paste.";
         this.r = false;
      }
   }

   public boolean keyPressed(KeyEvent var1) {
      KeyEvent var5 = null;
      boolean var2 = com.larpclient.auth.l.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.a.W(var1)));
      if (!var2) {
         if (var10000 != 0) {
            return true;
         }

         var10000 = gk.t(var1);
      }

      label58: {
         label59: {
            if (!var2) {
               if (var10000 == 256) {
                  this.minecraft.stop();
                  return true;
               }

               var5 = var1;
               if (var2) {
                  break label59;
               }

               var10000 = gk.t(var1);
            }

            if (var10000 == 257) {
               break label58;
            }

            var5 = var1;
         }

         var10000 = gk.t(var5);
         if (var2) {
            return com.larpclient.DecompiledValues.bool(var10000);
         }

         if (var10000 != 335) {
            return super.keyPressed(var1);
         }
      }

      GuiEventListener var4 = this.getFocused();
      if (!var2) {
         if (var4 instanceof Button var3) {
            if (var2) {
               return true;
            }

            if (var3 != this.L) {
               return super.keyPressed(var1);
            }
         }

         this.q();
      }

      return true;
   }

   private void q() {
      boolean var1 = com.larpclient.auth.l.v;
      o var10000 = this;
      if (!var1) {
         if (this.Y) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Z != Long.MIN_VALUE) {
            return;
         }

         var10000 = this;
      }

      long var4;
      int var3 = (var4 = var10000.Jw - Long.MIN_VALUE) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      if (!var1) {
         if (com.larpclient.DecompiledValues.bool(var3)) {
            return;
         }

         var3 = (com.larpclient.DecompiledValues.integer(com.larpclient.auth.v.h()));
      }

      if ((var3 == 0)) {
         String var2 = this.S.trim();
         if (!var1) {
            if (var2.isEmpty()) {
               this.JS = "Enter your license key to continue.";
               this.r = true;
               this.X = A();
               this.setFocused(this.E);
               return;
            }

            this.Y = true;
            this.R = true;
            this.JX = null;
            this.r = false;
            this.JS = "";
            this.Z = A();
            this.JO = Long.MIN_VALUE;
            this.setFocused(null);
            this.V();
            gw.C("Auth", "License submitted from the license screen; checking");
            com.larpclient.auth.v.A(var2).whenComplete((var1x, var2x) -> Minecraft.getInstance().execute(() -> {
               label16: {
                  boolean var2xx = com.larpclient.auth.l.v;
                  this.Jb = com.larpclient.auth.v.j();
                  if (!var2xx) {
                     this.JX = Boolean.TRUE.equals(var1x);
                     if (!Boolean.TRUE.equals(var1x)) {
                        break label16;
                     }

                     gw.C("Auth", "License accepted on the license screen");
                  }

                  if (!var2xx) {
                     return;
                  }
               }

               gw.b("Auth", "License refused on the license screen: {}", this.Jb);
            }));
         }
      }
   }

   private void d() {
      long var5 = 0;
      o var6 = null;
      boolean var1;
      int var10000;
      var1 = com.larpclient.auth.l.v;
      var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.Y));
      label162:
      if (!var1) {
         if (!this.Y) {
            var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(com.larpclient.auth.v.h()));
            if (var1) {
               break label162;
            }

            if (!(var10000 != 0)) {
               var10000 = 0;
               break label162;
            }
         }

         var10000 = 1;
      }

      label166: {
         byte var2 = (byte)var10000;
         var10000 = var2;
         if (!var1) {
            long var10001;
            label167: {
               label149: {
                  if (com.larpclient.DecompiledValues.bool(var2)) {
                     var5 = this.Z;
                     if (var1) {
                        break label149;
                     }

                     if (this.Z == Long.MIN_VALUE) {
                        var5 = this.Jw;
                        var10001 = Long.MIN_VALUE;
                        if (var1) {
                           break label167;
                        }

                        if (this.Jw == Long.MIN_VALUE) {
                           this.Z = A();
                           this.JO = Long.MIN_VALUE;
                           this.R = this.Y;
                           this.setFocused(null);
                           this.V();
                           gw.C("Auth", "License screen shows the session check");
                        }
                     }
                  }

                  var5 = this.Z;
               }

               if (var1) {
                  break label166;
               }

               var10001 = Long.MIN_VALUE;
            }

            long var13;
            var10000 = (var13 = var5 - var10001) == 0L ? 0 : (var13 < 0L ? -1 : 1);
         }

         if (!(var10000 != 0)) {
            return;
         }

         var5 = this.Jw;
      }

      label168: {
         long var12 = Long.MIN_VALUE;
         if (!var1) {
            if (var5 != Long.MIN_VALUE) {
               return;
            }

            var6 = this;
            if (var1) {
               break label168;
            }

            var5 = this.JO;
            var12 = Long.MIN_VALUE;
         }

         if (var5 == var12) {
            o var7 = this;
            if (!var1) {
               if (h(this.Z) < 1100.0) {
                  return;
               }

               var7 = this;
            }

            label171: {
               boolean var8 = var7.Y;
               if (!var1) {
                  if (var7.Y) {
                     o var9 = this;
                     if (!var1) {
                        if (this.JX == null) {
                           return;
                        }

                        var9 = this;
                     }

                     label173: {
                        boolean var3 = var9.JX;
                        o var10 = this;
                        if (!var1) {
                           this.Y = false;
                           this.JX = null;
                           if (Boolean.TRUE.equals(var3) && com.larpclient.auth.v.I()) {
                              this.D = ((o.u)null).N;
                              if (!var1) {
                                 break label173;
                              }
                           }

                           var10 = this;
                        }

                        var10.D = Boolean.TRUE.equals(var3) ? ((o.u)null).F : ((o.u)null).B;
                     }

                     this.JY = this.Jb;
                     if (!var1) {
                        break label171;
                     }
                  }

                  var8 = com.larpclient.auth.v.h();
               }

               if (var8) {
                  return;
               }

               this.D = com.larpclient.auth.v.I() ? ((o.u)null).N : ((o.u)null).F;
               this.JY = com.larpclient.auth.v.j();
               if (var1) {
                  return;
               }
            }

            this.JO = A();
            return;
         }

         var6 = this;
      }

      if (!(h(var6.JO) < 420 + (this.D == ((o.u)null).B ? 380 : 0))) {
         o var11 = this;
         if (!var1) {
            if (this.D == ((o.u)null).N && com.larpclient.auth.v.I()) {
               this.r();
               if (!var1) {
                  return;
               }
            }

            var11 = this;
         }

         var11.s(this.JY, this.D == ((o.u)null).B);
      }
   }

   private void r() {
      String var10001;
      label22: {
         label24: {
            boolean var10000 = com.larpclient.auth.l.v;
            this.Jw = A();
            boolean var1 = var10000;
            String var2 = com.larpclient.auth.v.j();
            var10001 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label24;
               }

               var10001 = var2;
            }

            if (var1) {
               break label22;
            }

            if (var10001.startsWith("Authenticated as ")) {
               var10001 = var2.substring(17).trim();
               break label22;
            }
         }

         var10001 = "";
      }

      this.j = var10001;
      this.V();
      gw.C("Auth", "License screen shows activation; closing in {} ms", 1220);
   }

   private void s(String var1, boolean var2) {
      boolean var3;
      o var4;
      boolean var5;
      label35: {
         label38: {
            boolean var10000 = com.larpclient.auth.l.v;
            this.Z = Long.MIN_VALUE;
            var3 = var10000;
            this.JO = Long.MIN_VALUE;
            this.Ja = String.valueOf(var1);
            var4 = this;
            String var10001 = this.Ja;
            if (!var3) {
               this.JS = I(this.Ja);
               var4 = this;
               if (!var2) {
                  break label38;
               }

               var10001 = this.JS;
            }

            var5 = var10001.isBlank();
            if (var3) {
               break label35;
            }

            if (!var5) {
               var5 = true;
               break label35;
            }
         }

         var5 = false;
      }

      var4.r = var5;
      if (!var3) {
         if (this.r) {
            this.X = A() + 255000000L;
         }

         this.V();
         this.setFocused(this.E);
      }

      gw.C("Auth", "License screen back to the form ({})", this.r ? "refused" : "no session");
   }

   public void tick() {
      boolean var1;
      o var5;
      label63: {
         label67: {
            boolean var10000 = com.larpclient.auth.l.v;
            this.d();
            var1 = var10000;
            boolean var2 = this.minecraft.gui.screen() == this;
            long var8;
            int var4 = (var8 = this.Jw - Long.MIN_VALUE) == 0L ? 0 : (var8 < 0L ? -1 : 1);
            if (!var1) {
               if (com.larpclient.DecompiledValues.bool(var4)) {
                  byte var6 = (byte)(com.larpclient.DecompiledValues.byteValue(com.larpclient.auth.v.I()));
                  if (!var1) {
                     if (var6 == 0) {
                        this.Jw = Long.MIN_VALUE;
                        this.s(com.larpclient.auth.v.j(), false);
                        gw.b("Auth", "Authorization ended during the activation view; license screen kept");
                        if (!var1) {
                           break label67;
                        }
                     }

                     var5 = this;
                     if (var1) {
                        break label63;
                     }

                     double var9;
                     var6 = (byte)((var9 = h(this.Jw) - 1220.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1));
                  }

                  if (var6 >= 0) {
                     this.I();
                     return;
                  }
                  break label67;
               }

               var4 = (com.larpclient.DecompiledValues.integer(com.larpclient.auth.v.I()));
            }

            if (!var1) {
               if ((var4 == 0)) {
                  break label67;
               }

               var5 = this;
               if (var1) {
                  break label63;
               }

               long var10;
               var4 = (var10 = this.Z - Long.MIN_VALUE) == 0L ? 0 : (var10 < 0L ? -1 : 1);
            }

            if ((var4 == 0) && var2) {
               this.I();
               return;
            }
         }

         var5 = this;
      }

      var5.V();
      String var3 = String.valueOf(com.larpclient.auth.v.j());
      long var11;
      int var7 = (var11 = this.Z - Long.MIN_VALUE) == 0L ? 0 : (var11 < 0L ? -1 : 1);
      if (!var1) {
         if (com.larpclient.DecompiledValues.bool(var7)) {
            return;
         }

         var7 = (com.larpclient.DecompiledValues.integer(var3.equals(this.Ja)));
      }

      if ((var7 == 0)) {
         this.Ja = var3;
         this.JS = I(var3);
         this.r = false;
      }
   }

   static o.w n(Object var0, Object var1, boolean var2) {
      boolean var3 = com.larpclient.auth.l.v;
      if (var2) {
         if (var3) {
            return var0 != null ? ((o.w)null).N : ((o.w)null).P;
         }

         if (var0 == var1) {
            return ((o.w)null).X;
         }
      }

      return var1 != null ? ((o.w)null).N : ((o.w)null).P;
   }

   private void I() {
      Minecraft var1 = Minecraft.getInstance();
      if (com.larpclient.auth.v.I() && var1.gui.screen() == this) {
         o.w var2 = n(this.G, var1.level, this.d != null);
         gw.C("Auth", "Authentication complete; returning to {}", var2);

         var1.gui.setScreen((Screen)(switch (var2) {
            case X -> this.d;
            case N -> null;
            case P -> new TitleScreen();
         }));
      }
   }

   public boolean isPauseScreen() {
      return false;
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      boolean var3 = com.larpclient.auth.l.v;
      o var10000 = this;
      if (!var3) {
         if (this.Jw != Long.MIN_VALUE) {
            return true;
         }

         var10000 = this;
      }

      boolean var4 = var10000.a.s(var1);
      if (!var3) {
         if (!var4) {
            boolean var5 = super.mouseClicked(var1, var2);
            if (var3) {
               return var5;
            }

            if (!var5) {
               return false;
            }
         }

         var4 = true;
      }

      return var4;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      boolean var9 = com.larpclient.auth.l.v;
      boolean var10000 = this.a.v(var1, var3, var7);
      if (!var9) {
         if (!var10000) {
            var10000 = super.mouseScrolled(var1, var3, var5, var7);
            if (var9) {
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

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      boolean var6 = com.larpclient.auth.l.v;
      boolean var10000 = this.a.c();
      if (!var6) {
         if (!var10000) {
            var10000 = super.mouseDragged(var1, var2, var4);
            if (var6) {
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

   public boolean mouseReleased(MouseButtonEvent var1) {
      boolean var2 = com.larpclient.auth.l.v;
      boolean var10000 = this.a.c();
      if (!var2) {
         if (!var10000) {
            var10000 = super.mouseReleased(var1);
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

   public boolean charTyped(CharacterEvent var1) {
      boolean var2 = com.larpclient.auth.l.v;
      boolean var10000 = this.a.g(var1);
      if (!var2) {
         if (!var10000) {
            var10000 = super.charTyped(var1);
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

   public void added() {
      String var2;
      String var3;
      String var10000;
      Object[] var10002;
      label17: {
         boolean var10001 = com.larpclient.auth.l.v;
         super.added();
         boolean var1 = var10001;
         var10000 = "Auth";
         var2 = "License screen shown (checking={}, returns to the {})";
         var10002 = new Object[]{com.larpclient.auth.v.h(), null};
         o var10005 = this;
         if (!var1) {
            if (this.d != null) {
               var3 = "previous screen";
               break label17;
            }

            var10005 = this;
         }

         var3 = var10005.G != null ? "world" : "title screen";
      }

      var10002[1] = var3;
      gw.C(var10000, var2, var10002);
   }

   public void removed() {
      this.a.A();
      super.removed();
   }

   private static void J(GuiGraphicsExtractor var0, String var1, float var2, float var3, int var4, ri.j var5, float var6) {
      var0.pose().pushMatrix();

      try {
         var0.pose().translate(var2, var3).scale(var6, var6);
         ri.N(var0, var1, 0, 0, var4, var5);
      } finally {
         var0.pose().popMatrix();
      }
   }

   private static float K(String var0, ri.j var1, float var2) {
      return ri.r(var0, var1) * var2;
   }

   private static void j(GuiGraphicsExtractor var0, Identifier var1, float var2, float var3, float var4, int var5, int var6) {
      var0.pose().pushMatrix();

      try {
         var0.pose().translate(var2, var3).scale(var4 / 16.0F, var4 / 16.0F);
         var0.blit(RenderPipelines.GUI_TEXTURED, var1, 0, 0, 0.0F, 0.0F, 16, 16, var5, var5, var5, var5, g5.q(var6));
      } finally {
         var0.pose().popMatrix();
      }
   }

   private static List<String> W(String var0, float var1, int var2) {
      String var13 = null;
      ArrayList var4 = new ArrayList();
      StringBuilder var5 = new StringBuilder();
      int var10000 = (com.larpclient.DecompiledValues.integer(com.larpclient.auth.l.v));
      String[] var6 = var0.trim().split("\\s+");
      int var7 = var6.length;
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);
      int var8 = 0;

      label117: {
         while (true) {
            label108:
            if (var8 < var7) {
               String var9 = var6[var8];
               if (var3) {
                  break;
               }

               label105: {
                  StringBuilder var12 = var5;
                  if (!var3) {
                     if (var5.isEmpty()) {
                        var13 = var9;
                        break label105;
                     }

                     var12 = var5;
                  }

                  var13 = var12 + " " + var9;
               }

               label99: {
                  label98: {
                     label120: {
                        label96: {
                           String var10 = var13;
                           if (!var3) {
                              if (!(K(var10, H, 1.064F) <= var1)) {
                                 if (var3) {
                                    break label120;
                                 }

                                 if (!var5.isEmpty()) {
                                    break label96;
                                 }
                              }

                              var5.setLength(0);
                              var5.append(var10);
                           }

                           if (!var3) {
                              break label98;
                           }
                        }

                        var4.add(var5.toString());
                        var5.setLength(0);
                        if (var3) {
                           break label99;
                        }

                        var5.append(var9);
                     }

                     if (var4.size() == var2) {
                        break label108;
                     }
                  }

                  var8++;
               }

               if (!var3) {
                  continue;
               }
            }

            var10000 = var4.size();
            if (var3) {
               break label117;
            }

            if (var10000 < var2) {
               var10000 = (com.larpclient.DecompiledValues.integer(var5.isEmpty()));
               if (var3) {
                  break label117;
               }

               if (var10000 == 0) {
                  var4.add(var5.toString());
                  if (!var3) {
                     return var4;
                  }
               }
            }
            break;
         }

         if (var3) {
            return var4;
         }

         var10000 = var4.size();
      }

      if (var10000 == var2) {
         Object var16 = var5;
         if (!var3) {
            if (var5.isEmpty()) {
               return var4;
            }

            var16 = var4.get(var2 - 1);
         }

         String var11 = (String)var16;

         while (!var11.isEmpty()) {
            if (var3 || var3) {
               return var4;
            }

            if (!(K(var11 + "...", H, 1.064F) > var1)) {
               break;
            }

            var11 = var11.substring(0, var11.length() - 1);
            if (var3) {
               break;
            }
         }

         var4.set(var2 - 1, var11.strip() + "...");
      }

      return var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private final class m extends Button {
      private final sk w = new sk(0.0, o::A);
      private double E = 1.0;

      m(String var2, Runnable var3) {
         super(
            0,
            0,
            (int)Math.ceil(com.larpclient.auth.o.K(var2, com.larpclient.auth.o.f, 1.0F)) + 8,
            14,
            Component.literal(var2),
            var1x -> var3.run(),
            DEFAULT_NARRATION
         );
      }

      protected void extractContents(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
         boolean var5;
         double var15;
         label76: {
            label75: {
               var5 = com.larpclient.auth.l.v;
               o.m var10001 = this;
               if (!var5) {
                  if (!this.active) {
                     break label75;
                  }

                  var10001 = this;
               }

               if (var10001.isHoveredOrFocused()) {
                  var15 = 1.0;
                  break label76;
               }
            }

            var15 = 0.0;
         }

         double var6 = this.w.L(var15, 160);
         g5 var8 = g5.C(this.E);

         try {
            label80: {
               String var9 = this.getMessage().getString();
               int var10000 = (com.larpclient.DecompiledValues.integer(this.active));
               if (!var5) {
                  var10000 = this.active ? gb.o(mk.D, mk.a, var6) : mk.d;
               }

               int var10 = var10000;
               com.larpclient.auth.o.J(var1, var9, this.getX() + 4, this.getY() + 3, var10, com.larpclient.auth.o.f, 1.0F);
               double var16;
               var10000 = (var16 = var6 - 0.01) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
               if (!var5) {
                  if (var10000 > 0) {
                     qo.n(var1, this.getX() + 4, this.getY() + 12, this.getWidth() - 8, false, gb.b(mk.a, 0.45 * var6));
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(this.isFocused()));
               }

               if (!var5) {
                  if (var10000 == 0) {
                     break label80;
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(com.larpclient.auth.o.K()));
               }

               if (var10000 != 0) {
                  hm.B(var1, this.getX(), this.getY(), this.getWidth(), this.getHeight(), mk.xb);
               }
            }
         } catch (Throwable var12) {
            if (!var5 && var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         g5 var14 = var8;
         if (!var5) {
            if (var8 == null) {
               return;
            }

            var14 = var8;
         }

         var14.close();
      }
   }

   private enum u {
      N(),
      B(),
      F();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum w {
      X(),
      N(),
      P();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
