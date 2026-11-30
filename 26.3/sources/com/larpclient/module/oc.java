package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.me;
import com.larpclient.q_;
import com.larpclient.loader.fv;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;

public final class oc extends Module {
   private static  boolean G;
   private static Supplier<fv> e;
   private static oc s;
   public final h d = this.addSetting(new h("Zoom Key", "Key used while this module is enabled", 67));
   public final i w = this.addSetting(new i("Activation", "Hold the zoom key or press it to toggle the zoom", "Hold", "Hold", "Toggle"));
   public final z v = this.addSetting(new z("Magnification", "Optical magnification before scroll adjustment", 4.0, 1.25, 16.0, 0.25));
   public final com.larpclient.module.q J = this.addSetting(new com.larpclient.module.q("Scroll Zoom", "Adjust magnification with the mouse wheel while zoomed", true));
   public final com.larpclient.module.q X = this.addSetting(new com.larpclient.module.q("Remember Magnification", "Keep the last wheel adjustment for the next zoom", false));
   public final com.larpclient.module.q i = this.addSetting(new com.larpclient.module.q("Reduce Sensitivity", "Scale mouse motion with optical magnification", true));
   public final com.larpclient.module.q U = this.addSetting(new com.larpclient.module.q("Smooth Transition", "Ease into and out of zoom without delaying input", true));
   public final z W = this.addSetting(new z("Transition Time", "Seconds to reach approximately 99 percent of a new zoom", 0.15, 0.0, 0.5, 0.01));
   private final fv Q;
   private Object f;
   private Object u;
   private boolean y;
   private static  String[] a;
   private static  String[] b;

   public oc() {
      super("Zoom", "Hold a key to zoom in. Scroll to change how far, and your mouse slows down so you can aim", Category.RENDER, -1);
      this.Q = G ? null : new com.larpclient.loader.features.qa.u();
      s = this;
      this.W.N(this.U::getValue);
      this.X.N(this.J::getValue);
      this.d.h(var1 -> this.n());
      this.w.h(var1 -> this.n());
      this.v.h(var1 -> this.n());
   }

   public static oc C() {
      return s;
   }

   public List<p<?>> s() {
      return List.of(this.d, this.w, this.J, this.X);
   }

   public List<p<?>> D() {
      return List.of(this.v, this.i, this.U, this.W);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.Z);
   }

   @Override
   public void onEnable() {
      this.n();
      gw.a(b(9245, -25251), "Ready; activation={}, key={}", this.w.getValue(), this.d.getValue());
   }

   @Override
   public void onDisable() {
      this.n();
   }

   @Override
   public void onTick() {
      this.l();
   }

   private void n() {
      boolean var1 = wm.h;
      fv var2 = this.Q();
      if (!var1) {
         if (var2 != null) {
            var2.reset(true);
         }

         this.f = this.u = null;
         this.y = false;
      }
   }

   private fv Q() {
      boolean var1 = wm.h;
      fv var2;
      if (G) {
         var2 = e;
         if (!var1) {
            if (e == null) {
               return null;
            }

            var2 = e.get();
         }

         var2 = var2;
      } else {
         var2 = this.Q;
      }

      return var2;
   }

   public static void g(Supplier<fv> var0) {
      if (!G) {
         throw new IllegalStateException("The streamed Zoom host requires its bootstrap marker");
      }

      e = Objects.requireNonNull(var0);
   }

   private boolean Z() {
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      if (this.isRuntimeActive()) {
         Minecraft var3 = var2;
         if (!var1) {
            if (var2 == null) {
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
            if (var3.level == null) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (!var3.player.isAlive()) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (var3.player.isSleeping()) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (var3.player.isScoping()) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (var3.gui.screen() != null) {
               return false;
            }

            var3 = var2;
         }

         if (!var1) {
            if (var3.gui.overlay() != null) {
               return false;
            }

            var3 = var2;
         }

         var10000 = var3.isWindowActive();
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   private void l() {

      com.larpclient.module.oc var8 = null;
      java.lang.Boolean var10 = null;
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      oc var6 = this;
      if (!var1) {
         if (!this.Z()) {
            this.n();
            return;
         }

         var6 = this;
      }

      fv var3;
      label68: {
         label72: {
            var3 = var6.Q();
            var10000 = (boolean)var3;
            if (!var1) {
               if (var3 == null) {
                  return;
               }

               var8 = this;
               if (var1) {
                  break label72;
               }

               var10000 = (boolean)this.f;
            }

            if (var10000 == var2.player) {
               var8 = this;
               if (var1) {
                  break label72;
               }

               if (this.u == var2.level) {
                  break label68;
               }
            }

            var3.reset(true);
            this.f = var2.player;
            var8 = this;
         }

         var8.u = var2.level;
      }

      boolean var4 = q_.i(var2.getWindow().handle(), this.d.getValue());
      var3.input(true, var4, this.w.b("Hold"), this.v.getValue(), this.X.getValue());
      Object var9 = this;
      if (!var1) {
         if (this.y != var3.active()) {
            this.y = var3.active();
            gw.a("Zoom", "{}; magnification={}", this.y ? "Engaged" : "Released", var3.magnification());
         }

         var9 = this.U.getValue();
      }

      label52: {
         label74: {
            var10 = (Boolean)var9;
            if (!var1) {
               if (!var10) {
                  break label74;
               }

               var10 = me.G();
            }

            if (var1) {
               break label52;
            }

            if (var10) {
               var10 = true;
               break label52;
            }
         }

         var10 = false;
      }

      boolean var5 = var10;
      var3.sample(System.nanoTime(), this.W.getValue(), var5);
   }

   public static float W(float var0, boolean var1) {
      oc var3 = s;
      boolean var2 = wm.h;
      if (var3 != null && !var1) {
         var3.l();
         fv var4 = var3.Q();
         fv var10000 = var4;
         if (!var2) {
            if (var4 == null) {
               return var0;
            }

            var10000 = var4;
         }

         return var10000.fieldOfView(var0);
      } else {
         return var0;
      }
   }

   public static double s$D() {
      boolean var0 = wm.h;
      oc var1 = s;
      if (!var0) {
         if (var1 == null) {
            return 1.0;
         }

         var1.l();
      }

      fv var2 = var1.Q();
      Object var10000 = var2;
      if (!var0) {
         if (var2 == null) {
            return 1.0;
         }

         var10000 = var1.i.getValue();
      }

      return (Boolean)var10000 ? var2.factor() : 1.0;
   }

   public static boolean T(double var0) {
      boolean var2 = wm.h;
      oc var3 = s;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var3.l();
      }

      fv var4 = var3.Q();
      Object var10000 = var4;
      if (!var2) {
         if (var4 == null) {
            return false;
         }

         var10000 = var3.J.getValue();
      }

      boolean var5 = (Boolean)var10000;
      if (!var2) {
         if (!var5) {
            return false;
         }

         var5 = var4.scroll(var0);
      }

      return var2 ? var5 : var5;
   }

   @Override
   public String getStatus() {
      boolean var1 = wm.h;
      oc var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Idle";
         }

         var10000 = this;
      }

      fv var2 = var10000.Q();
      fv var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "Loading";
         }

         var3 = var2;
      }

      return var3.active() ? String.format(Locale.ROOT, "%.2fx", var2.magnification()) : "Waiting for zoom key";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
