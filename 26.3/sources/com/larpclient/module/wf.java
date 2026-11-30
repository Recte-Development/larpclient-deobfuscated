package com.larpclient.module;

import com.google.gson.JsonObject;
import com.larpclient.gw;
import com.larpclient.h4;
import com.larpclient.ho;
import com.larpclient.hx;
import com.larpclient.mk;
import com.larpclient.pm;
import com.larpclient.ry;
import com.larpclient.loader.uk;
import com.larpclient.loader.features.q8.bn;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;

public final class wf extends Module {
   public static final String Y = "Tung Tung";
   public static final String v = "Draw Your Own";
   public static  List<String> x;
   public static  List<String> P;
   private static Map<String, String> z;
   private static  boolean M;
   private static Supplier<uk> k;
   private static Supplier<uk> y;
   private static wf D;
   private final i q;
   private final vp b;
   private final z E;
   private final z o;
   private final com.larpclient.module.q R;
   private final f H;
   private final com.larpclient.module.q U;
   private final com.larpclient.module.q K;
   private final z f;
   private final com.larpclient.module.q O;
   private final z a;
   private final uk X;
   private String m;
   private hx i;
   private static  String[] c;
   private static  String[] d;

   public wf() {
      boolean var14 = false;
      super("CustomCrosshair", "Change how your crosshair looks", Category.RENDER, -1);
      this.q = this.addSetting(
         new i("Style", "Crosshair geometry", "Star of David", Stream.concat(x.stream(), Stream.of("Tung Tung")).toArray(String[]::new)) {
            @Override
            public boolean acceptsValue(String var1) {
               boolean var2 = wm.h;
               boolean var10000 = wf.z.containsKey(var1);
               if (!var2) {
                  if (!var10000) {
                     var10000 = super.acceptsValue(var1);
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
            public void setValue(String var1) {
               super.setValue(wf.z.getOrDefault(var1, var1));
            }
         }
      );
      this.b = this.addSetting(new vp("Drawing", "Cells of the drawn crosshair", hx.u.x()));
      this.E = this.addSetting(new z("Size", "Shape radius; half the image width", 7.0, 2.0, 24.0, 1.0));
      this.o = this.addSetting(new z("Thickness", "Line width", 1.0, 1.0, 5.0, 1.0));
      this.R = this.addSetting(new com.larpclient.module.q("Theme Color", "Follow the interface accent color", true));
      this.H = this.addSetting(new f("Color", "Crosshair color and opacity", -16737281));
      this.U = this.addSetting(new com.larpclient.module.q("Outline", "Thin dark contour for bright and dark scenery", false));
      this.K = this.addSetting(new com.larpclient.module.q("Spin", "Continuously rotate the crosshair", true));
      this.f = this.addSetting(new z("Spin Speed", "Degrees per second", 180.0, 30.0, 720.0, 15.0));
      this.O = this.addSetting(new com.larpclient.module.q("Click Spin", "Turn a quarter on each left click", false));
      this.a = this.addSetting(new z("Click Spin Time", "Milliseconds per quarter turn", 350.0, 100.0, 1000.0, 25.0));
      this.X = M ? null : new bn();
      this.i = hx.u;
      D = this;
      this.f.N(this.K::getValue);
      this.H.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.R.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.a.N(this.O::getValue);
      this.o.N(() -> P.contains(this.q.getValue()));
      this.U.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.q.b("Tung Tung");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.b.N(() -> false);
      this.q.h(var0 -> gw.C("Crosshair", "Style selected: {}", var0));
      this.K.h(var0 -> gw.C("Crosshair", "Spin {}", var0 ? "enabled" : "disabled"));
      this.O.h(var1 -> {
         this.q();
         gw.C("Crosshair", "Click Spin {}", var1 ? "enabled" : "disabled");
      });
      HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(b(-11911, 23828), "customcrosshair"), (var1, var2) -> {
         boolean var3;
         Minecraft var4;
         wf var11;
         label162: {
            boolean var10000 = wm.h;
            var4 = getMc();
            var3 = var10000;
            var11 = this;
            if (!var3) {
               if (!this.isOperational()) {
                  return;
               }

               var11 = this;
               if (var3) {
                  break label162;
               }
            }

            if (!var11.isInGame()) {
               return;
            }

            var11 = this;
         }

         if (var11.j() != null) {
            Minecraft var12 = var4;
            if (!var3) {
               if (var4.gameRenderer.gameRenderState().guiRenderState.isHudHidden) {
                  return;
               }

               var12 = var4;
            }

            if (!var3) {
               if (!var12.options.getCameraType().isFirstPerson()) {
                  return;
               }

               var12 = var4;
            }

            label163: {
               label164: {
                  label165: {
                     if (!var3) {
                        if (var12.gui.screen() == null) {
                           break label165;
                        }

                        var12 = var4;
                     }

                     if (!var3) {
                        if (var12.gui.screen().getClass() == ChatScreen.class) {
                           break label165;
                        }

                        var12 = var4;
                     }

                     Screen var6 = var12.gui.screen();
                     Screen var13 = var6;
                     if (!var3) {
                        if (!(var6 instanceof pm)) {
                           return;
                        }

                        var13 = var6;
                     }

                     pm var5 = (pm)var13;
                     if (var3) {
                        break label164;
                     }

                     if (!var5.i()) {
                        return;
                     }
                  }

                  var14 = h4.Q(var1, false, false);
                  if (var3) {
                     break label163;
                  }

                  var1 = var14;
               }

               if (var1 == null) {
                  return;
               }

               var14 = var1;
            }

            ho.Z(var14);
            ho.g var10 = ho.g("crosshair");
            if (!var3) {
               if (!var10.A()) {
                  var10.T(var4.getWindow().getGuiScaledWidth(), var4.getWindow().getGuiScaledHeight());
                  var10.t(var1, var10.Q(var4.getWindow().getGuiScaledWidth()), var10.s(var4.getWindow().getGuiScaledHeight()));

                  try {
                     this.B(var1, var10.Q(var4.getWindow().getGuiScaledWidth()) + var10.W / 2, var10.s(var4.getWindow().getGuiScaledHeight()) + var10.R / 2);
                  } finally {
                     var10.j(var1);
                  }
               }
            }
         }
      });
   }

   public static void l(GuiGraphicsExtractor var0, int var1, int var2) {
      boolean var3 = wm.h;
      wf var10000 = D;
      if (!var3) {
         if (D == null) {
            return;
         }

         var10000 = D;
      }

      var10000.f(var0, var1, var2, true);
   }

   public static int c() {
      uk var2;
      label18: {
         boolean var0 = wm.h;
         wf var10000 = D;
         if (!var0) {
            if (D == null) {
               var2 = null;
               break label18;
            }

            var10000 = D;
         }

         var2 = var10000.j();
      }

      uk var1 = var2;
      return var1 == null ? 10 : D.r(var1);
   }

   private int r(uk var1) {

      boolean var2 = wm.h;
      boolean var10001 = this.q.b("Tung Tung");
      String var10002 = this.q.getValue();
      int var10003 = this.E.getValue().intValue();
      int var10004 = this.o.getValue().intValue();
      boolean var10005 = this.U.getValue();
      boolean var10006 = this.K.getValue();
      if (!var2) {
         if (!var10006) {
            var10006 = this.O.getValue();
            if (var2) {
               return var1.radius(var10001, var10002, var10003, var10004, var10005, var10006);
            }

            if (!var10006) {
               return var1.radius(var10001, var10002, var10003, var10004, var10005, false);
            }
         }

         var10006 = true;
      }

      return var1.radius(var10001, var10002, var10003, var10004, var10005, var10006);
   }

   public List<p<?>> U() {
      return List.of(this.q, this.b, this.E, this.o);
   }

   public List<p<?>> i() {
      return List.of(this.R, this.H, this.U, this.K, this.f, this.O, this.a);
   }

   public boolean U$Z() {
      return this.q.b("Tung Tung");
   }

   public boolean i$Z() {
      return this.q.b("Draw Your Own");
   }

   public hx u() {
      boolean var1 = wm.h;
      String var2 = this.b.getValue();
      if (!var1 && !var2.equals(this.m)) {
         this.m = var2;

         try {
            this.i = hx.t(var2);
         } catch (IllegalArgumentException var4) {
            this.i = hx.u;
            gw.b("Crosshair", "Saved drawing is unreadable ({}); showing the default until it is edited", var4.getMessage());
         }
      }

      return this.i;
   }

   public void P(int var1, int var2, boolean var3) {
      hx var4 = this.u().c(var1, var2, var3);
      if (var4 != this.i) {
         this.b.I(var4.x());
      }
   }

   public void I() {
      this.b.I(hx.i.x());
      gw.C("Crosshair", "Drawing cleared");
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void s(JsonObject var0) {
      boolean var1 = wm.h;
      JsonObject var10000 = var0;
      String var10001 = "Theme Color";
      if (!var1) {
         if (var0.has(var10001)) {
            return;
         }

         var10000 = var0;
         var10001 = "Color";
      }

      if (var1) {
         try {
            int var10002;
            int var2 = (int)((long)var10000.get(var10001).getAsDouble());
            var10001 = "Theme Color";
            var10002 = var2;
            label31:
            if (!var1) {
               if (var2 != -1381654) {
                  var10002 = var2;
                  if (var1) {
                     break label31;
                  }

                  if (var2 != mk.W) {
                     var10002 = 0;
                     break label31;
                  }
               }

               var10002 = 1;
            }

            var0.addProperty(var10001, Boolean.valueOf((var10002 != 0)));
         } catch (RuntimeException var3) {
         }
      } else if (var10000.has(var10001)) {
         label41:
         try {
            var10000 = var0;
            var10001 = "Color";
            break label41;
         } catch (RuntimeException var4) {
         }
      }
   }

   private int T() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (this.R.getValue()) {
            return mk.W | 0xFF000000;
         }

         var10000 = this.H.getValue();
      }

      return (Integer)var10000;
   }

   public int X() {
      return this.T() | 0xFF000000;
   }

   @Override
   public void onEnable() {
      boolean var10000 = wm.h;
      uk var2 = this.K();
      boolean var1 = var10000;
      uk var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      uk var2 = this.K();
      boolean var1 = var10000;
      uk var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.close();
   }

   public static void i(int var0) {
      wf var4 = null;
      wf var2 = D;
      boolean var1 = wm.h;
      if (var0 == 0) {
         Object var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var10000 = var2;
         }

         label61: {
            if (!var1) {
               if (!((wf)var10000).isOperational()) {
                  return;
               }

               if (var1) {
                  break label61;
               }

               var10000 = var2.O.getValue();
            }

            if (!(Boolean)var10000) {
               return;
            }
         }

         label63: {
            if (!var1) {
               if (getMc().player == null) {
                  return;
               }

               var4 = var2;
               if (var1) {
                  break label63;
               }
            }

            if (getMc().gui.screen() != null) {
               return;
            }

            var4 = var2;
         }

         uk var3 = var4.j();
         uk var5 = var3;
         if (!var1) {
            if (var3 == null) {
               return;
            }

            var5 = var3;
         }

         var5.queueTurn(System.nanoTime(), var2.a.getValue() / 1000.0);
      }
   }

   private void q() {
      boolean var10000 = wm.h;
      uk var2 = this.K();
      boolean var1 = var10000;
      uk var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.resetTurn();
   }

   private double O() {
      boolean var10000 = wm.h;
      uk var2 = this.j();
      boolean var1 = var10000;
      uk var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0.0;
         }

         var3 = var2;
      }

      return var3.spin(this.K.getValue(), this.f.getValue());
   }

   private void B(GuiGraphicsExtractor var1, int var2, int var3) {
      this.f(var1, var2, var3, false);
   }

   private void f(GuiGraphicsExtractor var1, int var2, int var3, boolean var4) {
      int var10000 = (com.larpclient.DecompiledValues.integer(wm.h));
      uk var6 = this.j();
      boolean var5 = com.larpclient.DecompiledValues.bool(var10000);
      if (var6 != null) {
         int var8;
         int var9;
         int var10;
         boolean var11;
         label18: {
            Minecraft var7 = getMc();
            var8 = this.E.getValue().intValue();
            var9 = this.o.getValue().intValue();
            var10 = this.T();
            var11 = this.q.b("Tung Tung");
            var6.prepare(var1, var11, var8, (boolean)var4);
            var10000 = (com.larpclient.DecompiledValues.integer(var4));
            if (!var5) {
               if (var4 != false) {
                  break label18;
               }

               var10000 = var10 >>> 24;
            }

            if (var10000 != 0) {
               ho.g var12 = ho.g("crosshair");
               int var13 = this.r(var6);
               ho.A(
                  var12,
                  new ry.h(
                     var12.Q(var7.getWindow().getGuiScaledWidth()) + (int)Math.floor((var12.W / 2.0 - var13) * var12.L()),
                     var12.s(var7.getWindow().getGuiScaledHeight()) + (int)Math.floor((var12.R / 2.0 - var13) * var12.L()),
                     (int)Math.ceil(2 * var13 * var12.L()),
                     (int)Math.ceil(2 * var13 * var12.L())
                  )
               );
            }
         }

         double var14 = this.O() + var6.turnAngle(this.O.getValue(), this.a.getValue() / 1000.0);
         var6.draw(var1, var2, var3, var11, this.q.getValue(), var8, var9, this.u(), var10, this.U.getValue(), var14, (boolean)var4);
      }
   }

   public static boolean s() {
      boolean var0 = wm.h;
      wf var10000 = D;
      if (!var0) {
         if (D == null) {
            return false;
         }

         var10000 = D;
      }

      if (!var0) {
         if (!var10000.isOperational()) {
            return false;
         }

         var10000 = D;
      }

      return var10000.j() != null;
   }

   private uk j() {
      boolean var1 = wm.h;
      uk var2;
      if (M) {
         var2 = k;
         if (!var1) {
            if (k == null) {
               return null;
            }

            var2 = k.get();
         }

         var2 = var2;
      } else {
         var2 = this.X;
      }

      return var2;
   }

   private uk K() {
      boolean var1 = wm.h;
      uk var2;
      if (M) {
         var2 = y;
         if (!var1) {
            if (y == null) {
               return null;
            }

            var2 = y.get();
         }

         var2 = var2;
      } else {
         var2 = this.X;
      }

      return var2;
   }

   public static void z(Supplier<uk> var0, Supplier<uk> var1) {
      if (!M) {
         throw new IllegalStateException("The streamed Custom Crosshair host requires its bootstrap marker");
      }

      k = Objects.requireNonNull(var0);
      y = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
