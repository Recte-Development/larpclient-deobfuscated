package com.larpclient.module;

import com.larpclient.mk;
import com.larpclient.pt;
import com.larpclient.loader.ua;
import com.larpclient.loader.features.q8.ju;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class xd extends Module {
   private static  boolean m;
   private static Supplier<ua> p;
   private static Supplier<ua> q;
   private static xd H;
   public final i s;
   public final com.larpclient.module.q E;
   public final z o;
   public final z Q;
   public final z Y;
   public final z j;
   public final f x;
   public final com.larpclient.module.q S;
   public final i A;
   public final f C;
   public final z z;
   public final z g;
   public final z L;
   public final z a;
   public final z t;
   public final z B;
   public final z F;
   public final z D;
   public final com.larpclient.module.q M;
   private final ua d;
   private static  String[] b;
   private static  String[] c;

   public xd() {
      boolean var10000 = wm.h;
      super("EchoHand", "Leaves colored afterimages behind your hands and items in first person", Category.RENDER, -1);
      this.s = this.addSetting(new i("Mode", "History material", "Echo Trail", "Echo Trail", "Flame"));
      boolean var1 = var10000;
      this.E = this.addSetting(new com.larpclient.module.q("Echo Trail", "Enable the echo trail material", true));
      this.o = this.a("Strength", 0.75, 0.05, 1.5, 0.05, false);
      this.Q = this.a("Radius", 11.0, 2.0, 28.0, 0.5, false);
      this.Y = this.a("Trail", 0.84, 0.55, 0.96, 0.01, false);
      this.j = this.a("Lag", 1.15, 0.0, 3.0, 0.05, false);
      this.x = this.addSetting(new f("Color", "Echo color and opacity", -924394030));
      this.S = this.addSetting(new com.larpclient.module.q("Outside Only", "Keep echoes outside the current hand silhouette", true));
      this.A = this.addSetting(new i("Flame Color", "Flame color source", "Custom", "Custom", "Client", "Rainbow"));
      this.C = this.addSetting(new f("Flame Color Value", "Flame color and opacity", -419430401));
      this.z = this.a("Flame Strength", 0.85, 0.0, 2.0, 0.05, true);
      this.g = this.a("Rise Speed", 0.0, 0.0, 2.0, 0.05, true);
      this.L = this.a("Wobble", 0.65, 0.0, 2.0, 0.05, true);
      this.a = this.a("Length", 0.95, 0.1, 2.5, 0.05, true);
      this.t = this.a("Flame Brightness", 0.9, 0.0, 2.0, 0.05, true);
      this.B = this.a("Width", 1.0, 0.1, 3.0, 0.05, true);
      this.F = this.a("Fire", 1.0, 0.0, 3.0, 0.05, true);
      this.D = this.a("Turbulence", 1.0, 0.0, 3.0, 0.05, true);
      this.M = this.addSetting(new com.larpclient.module.q("Only Items", "Require an item in either hand for the flame material", false));
      this.d = m ? null : new ju();
      H = this;
      this.E.N(() -> {
         boolean var1x = wm.h;
         boolean var10000x = this.h();
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      Iterator var2 = List.of(this.o, this.Q, this.Y, this.j, this.x, this.S).iterator();

      while (true) {
         if (var2.hasNext()) {
            p var4 = (p)var2.next();
            if (var1) {
               break;
            }

            p var3 = var4;
            var3.N(() -> {
               boolean var1x = wm.h;
               Object var10000x = this;
               if (!var1x) {
                  if (this.h()) {
                     return false;
                  }

                  var10000x = this.E.getValue();
               }

               boolean var2x = (Boolean)var10000x;
               return var1x ? var2x : var2x;
            });
            if (!var1) {
               continue;
            }
         }

         this.A.N(this::h);
         this.C.N(() -> {
            boolean var1x = wm.h;
            Object var10000x = this;
            if (!var1x) {
               if (!this.h()) {
                  return false;
               }

               var10000x = this.A.getValue();
            }

            boolean var2x = ((String)var10000x).equals("Custom");
            return var1x ? var2x : var2x;
         });
         this.M.N(this::h);
         this.s.h(var1x -> this.j());
         this.E.h(var1x -> this.j());
         break;
      }
   }

   private z a(String var1, double var2, double var4, double var6, final double var8, boolean var10) {
      z var11 = this.addSetting(new z(var1, var1 + " of the history material", var2, var4, var6, var8) {
         private static  String[] d;
         private static  String[] e;

         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, var8 >= 0.5 ? "%.1f" : "%.2f", this.getValue());
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String b(int var0, int var1x) { return ""; }
      });
      var11.N(() -> {
         boolean var2x = wm.h;
         boolean var10000 = this.h();
         if (!var2x) {
            var10000 = var10000 == var10;
         }

         return var10000;
      });
      return var11;
   }

   public boolean h() {
      return this.s.getValue().equals("Flame");
   }

   public List<p<?>> s() {
      return List.of(this.s, this.E, this.M);
   }

   public List<p<?>> n() {
      return List.of(this.o, this.x, this.S, this.A, this.C, this.z, this.t, this.a, this.B);
   }

   public List<p<?>> k() {
      return List.of(this.Q, this.Y, this.j, this.g, this.L, this.F, this.D);
   }

   public static xd Q() {
      return H;
   }

   public int M() {

      int var4 = 0;
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.h()) {
            return this.x.getValue();
         }

         var10000 = this.A.getValue();
      }

      String var2 = (String)var10000;
      byte var3 = -1;
      var4 = var2.hashCode();
      label43:
      if (!var1) {
         switch (var4) {
            case 2021122027:
               var4 = (var2.equals("Client") ? 1 : 0);
               if (var1) {
                  break label43;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case -1656737386:
               var4 = (var2.equals("Rainbow") ? 1 : 0);
               if (var1) {
                  break label43;
               }

               if (var4 != 0) {
                  var3 = 1;
               }
         }

         var4 = var3;
      }

      if (!var1) {
         switch (var4) {
            case 0:
               var4 = -436207616 | mk.W & 16777215;
               break;
            case 1:
               var4 = -436207616 | Color.HSBtoRGB((float)(pt.S() / 4.0 % 1.0), 0.72F, 1.0F) & 16777215;
               break;
            default:
               var4 = this.C.getValue();
         }
      }

      return var4;
   }

   public boolean L() {

      com.larpclient.module.xd var6 = null;
      boolean var10000 = wm.h;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      if (this.isRuntimeActive()) {
         Minecraft var3 = var2;
         if (!var1) {
            if (var2.level == null) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (var3.player == null) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (!var3.options.getCameraType().isFirstPerson()) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (var3.gameRenderer.gameRenderState().guiRenderState.isHudHidden) {
               return false;
            }

            var3 = var2;
         }

         LocalPlayer var4 = var3.player;
         if (!var1) {
            if (var3.player.isSleeping()) {
               return false;
            }

            var4 = var2.player;
         }

         label99: {
            var10000 = var4.isSpectator();
            if (!var1) {
               if (var10000) {
                  return false;
               }

               var6 = this;
               if (var1) {
                  break label99;
               }

               var10000 = this.h();
            }

            if (!var10000) {
               var6 = this;
               if (var1) {
                  break label99;
               }

               if (!this.E.getValue()) {
                  return false;
               }
            }

            var6 = this;
         }

         var10000 = var6.h();
         if (var1) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }

         var10000 = this.M.getValue();
         if (var1) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }

         var10000 = var2.player.getMainHandItem().isEmpty();
         if (var1) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }

         var10000 = var2.player.getOffhandItem().isEmpty();
         if (var1) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      this.j();
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      xd var10000 = this;
      if (!var1) {
         if (!this.L()) {
            this.j();
            return;
         }

         var10000 = this;
      }

      ua var2 = var10000.O();
      ua var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.validateContext();
   }

   public static boolean v() {
      xd var1 = H;
      boolean var0 = wm.h;
      xd var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.L()) {
            var1.j();
            return false;
         }

         var10000 = var1;
      }

      ua var2 = var10000.O();
      ua var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.beforeHand(var1);
      return var0 ? var4 : var4;
   }

   public static void l() {
      boolean var0;
      xd var1;
      ua var3;
      label24: {
         var1 = H;
         var0 = wm.h;
         xd var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label24;
            }

            var10000 = var1;
         }

         var3 = var10000.g();
      }

      ua var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.afterHand(var1);
   }

   public static void D() {
      boolean var0;
      ua var3;
      label24: {
         xd var1 = H;
         var0 = wm.h;
         xd var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label24;
            }

            var10000 = var1;
         }

         var3 = var10000.g();
      }

      ua var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.abortHand();
   }

   public static void u() {
      xd var1 = H;
      boolean var0 = wm.h;
      xd var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      var10000.j();
   }

   private void j() {
      boolean var10000 = wm.h;
      ua var2 = this.g();
      boolean var1 = var10000;
      ua var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.close();
   }

   private ua O() {
      boolean var1 = wm.h;
      ua var2;
      if (m) {
         var2 = p;
         if (!var1) {
            if (p == null) {
               return null;
            }

            var2 = p.get();
         }

         var2 = var2;
      } else {
         var2 = this.d;
      }

      return var2;
   }

   private ua g() {
      boolean var1 = wm.h;
      ua var2;
      if (m) {
         var2 = q;
         if (!var1) {
            if (q == null) {
               return null;
            }

            var2 = q.get();
         }

         var2 = var2;
      } else {
         var2 = this.d;
      }

      return var2;
   }

   public static void P(Supplier<ua> var0, Supplier<ua> var1) {
      if (!m) {
         throw new IllegalStateException("The streamed EchoHand host requires its bootstrap marker");
      }

      p = Objects.requireNonNull(var0);
      q = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
