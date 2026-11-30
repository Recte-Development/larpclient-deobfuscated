package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.py;
import com.larpclient.loader.features.q8.bd;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.HumanoidArm;

public final class xo extends Module {
   private static  boolean L;
   private static Supplier<py> T;
   private static Supplier<py> y;
   private static xo r;
   public final i M = this.addSetting(new i("Hands", "Hands that emit flames", "Both", "Both", "Main Only", "Off Only"));
   public final i l = this.addSetting(new i("Render Mode", "Reference particle texture", "Bloom", "Bloom", "Glow"));
   public final i s = this.addSetting(new i("Color Mode", "Particle color animation", "Static", "Static", "Gradient", "Rainbow"));
   public final f W = this.addSetting(new f("Primary Color", "Color at emission", -45036));
   public final f i = this.addSetting(new f("Secondary Color", "Gradient destination", -14336));
   public final z R = this.addSetting(n("Size", "Particle diameter", 0.25, 0.05, 0.8, 0.01));
   public final z e = this.addSetting(n("Density", "Particles emitted per second per hand", 100.0, 10.0, 300.0, 5.0));
   public final z q = this.addSetting(n("Lifetime", "Particle life in seconds", 0.35, 0.1, 2.0, 0.05));
   public final z N = this.addSetting(n("Buoyancy", "Upward acceleration", 0.5, 0.0, 2.0, 0.05));
   public final z j = this.addSetting(n("Turbulence", "Random swirling motion", 0.3, 0.0, 1.0, 0.05));
   public final z t = this.addSetting(n("Inertia Lag", "Response to camera and player movement", 0.5, 0.0, 1.0, 0.05));
   public final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q("Only When Holding", "Emit only from hands holding an item", false));
   private final py S;
   private static  String[] a;
   private static  String[] b;

   private static z n(final String var0, String var1, double var2, double var4, double var6, final double var8) {
      return new z(var0, var1, var2, var4, var6, var8) {
         private static  String[] d;
         private static  String[] e;

         @Override
         public String getDisplayName() {
            boolean var1x = wm.h;
            var var10000 = this;
            if (!var1x) {
               if (var0.equals("Inertia Lag")) {
                  return "Inertia/Lag";
               }

               var10000 = this;
            }

            return var0;
         }

         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, var8 >= 1.0 ? "%.0f" : "%.2f", this.getValue());
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String b(int var0x, int var1x) { return ""; }
      };
   }

   public xo() {
      super("Flame Hands", "Puts animated flames on your hands in first person", Category.VISUALS, -1);
      this.S = L ? null : new bd();
      r = this;
      this.W.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.s.b("Rainbow");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.i.N(() -> this.s.b("Gradient"));
      this.M.h(var1 -> this.n());
      this.m.h(var1 -> this.n());
   }

   public static xo U() {
      return r;
   }

   public List<p<?>> c() {
      return List.of(this.M, this.m, this.l, this.R, this.e, this.q);
   }

   public List<p<?>> x() {
      return List.of(this.s, this.W, this.i);
   }

   public List<p<?>> E() {
      return List.of(this.N, this.j, this.t);
   }

   public boolean X(boolean var1, boolean var2) {
      com.larpclient.module.xo var10000 = null;
      boolean var3;
      boolean var5;
      label52: {
         label58: {
            label59: {
               var3 = wm.h;
               var10000 = this;
               if (!var3) {
                  if (this.m.getValue()) {
                     var5 = var2;
                     if (var3) {
                        break label59;
                     }

                     if (!var2) {
                        return false;
                     }
                  }

                  var10000 = this;
               }

               if (var3) {
                  break label58;
               }

               var5 = var10000.M.b("Main Only");
            }

            if (var5) {
               var5 = var1;
               if (var3) {
                  break label52;
               }

               if (!var1) {
                  return false;
               }
            }

            var10000 = this;
         }

         var5 = var10000.M.b("Off Only");
      }

      if (var3) {
         return var5;
      } else if (!var5) {
         return true;
      } else {
         return var3 ? var1 : !var1;
      }
   }

   public py.r d() {
      return new py.r(
         this.R.getValue().floatValue(),
         this.e.getValue().floatValue(),
         this.q.getValue().floatValue(),
         this.N.getValue().floatValue(),
         this.j.getValue().floatValue(),
         this.t.getValue().floatValue(),
         this.W.getValue(),
         this.i.getValue(),
         this.s.getValue()
      );
   }

   @Override
   public void onEnable() {
      this.n();
      gw.a(b(-6279, 23934), "Activated hand-attached reference particles");
   }

   @Override
   public void onDisable() {
      this.n();
      gw.a(b(-6310, 6063), "Cleared both hand particle histories");
   }

   @Override
   public void onTick() {
      R();
   }

   public static void O(HumanoidArm var0, PoseStack var1, SubmitNodeCollector var2, boolean var3) {
      boolean var10000 = wm.h;
      xo var5 = r;
      Minecraft var6 = Minecraft.getInstance();
      boolean var4 = var10000;
      xo var8 = var5;
      if (!var4) {
         if (var5 == null) {
            return;
         }

         var8 = var5;
      }

      if (var8.isRuntimeActive()) {
         Minecraft var9 = var6;
         if (!var4) {
            if (var6.player == null) {
               return;
            }

            var9 = var6;
         }

         if (!var4) {
            if (var9.level == null) {
               return;
            }

            var9 = var6;
         }

         if (var9.options.getCameraType().isFirstPerson()) {
            py var7 = var5.O();
            py var10 = var7;
            if (!var4) {
               if (var7 == null) {
                  return;
               }

               var10 = var7;
            }

            var10.capture(var5, var0, var1, var2, var3);
            return;
         }
      }
   }

   public static void R() {
      boolean var0;
      py var3;
      label24: {
         xo var1 = r;
         var0 = wm.h;
         xo var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label24;
            }

            var10000 = var1;
         }

         var3 = var10000.m();
      }

      py var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.checkContext();
   }

   public static void e() {
      xo var1 = r;
      boolean var0 = wm.h;
      xo var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      var10000.n();
   }

   private void n() {
      boolean var10000 = wm.h;
      py var2 = this.m();
      boolean var1 = var10000;
      py var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private py O() {
      boolean var1 = wm.h;
      py var2;
      if (L) {
         var2 = T;
         if (!var1) {
            if (T == null) {
               return null;
            }

            var2 = T.get();
         }

         var2 = var2;
      } else {
         var2 = this.S;
      }

      return var2;
   }

   private py m() {
      boolean var1 = wm.h;
      py var2;
      if (L) {
         var2 = y;
         if (!var1) {
            if (y == null) {
               return null;
            }

            var2 = y.get();
         }

         var2 = var2;
      } else {
         var2 = this.S;
      }

      return var2;
   }

   public static void u(Supplier<py> var0, Supplier<py> var1) {
      if (!L) {
         throw new IllegalStateException("The streamed Flame Hands host requires its bootstrap marker");
      }

      T = Objects.requireNonNull(var0);
      y = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
