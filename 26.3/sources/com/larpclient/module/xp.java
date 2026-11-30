package com.larpclient.module;

import com.larpclient.al;
import com.larpclient.pt;
import com.larpclient.loader.p9;
import com.larpclient.loader.features.q8.m1;
import com.mojang.blaze3d.pipeline.RenderTarget;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.dimension.DimensionType.Skybox;
import net.minecraft.world.level.material.FogType;

public class xp extends Module {
   private static  boolean x;
   private static Supplier<p9> P;
   private static Supplier<p9> o;
   private static xp s;
   private final p9 C;
   private final i d;
   private final z A;
   private final com.larpclient.module.q R;
   private final z U;
   private final com.larpclient.module.q r;
   private final com.larpclient.module.q c;
   private final z y;
   private final z S;
   private final z K;
   private final z h;
   private final z M;
   private final i g;
   private final z t;
   private final z T;
   private final f v;
   private final z I;
   private final z p;
   private final com.larpclient.module.q f;
   private final com.larpclient.module.q H;
   private final com.larpclient.module.q e;
   private final z n;
   private final z w;
   private final i J;
   private final z j;
   private final z V;
   private final z i;
   private final f O;
   private final f L;
   private al b;
   private static  String[] a;
   private static  String[] k;

   private z V(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   public i C() {
      return this.d;
   }

   public List<p<?>> m() {
      int var4;
      boolean var10000 = wm.h;
      String var2 = this.Y();
      boolean var1 = var10000;
      byte var3 = -1;
      var4 = var2.hashCode();
      label33:
      if (!var1) {
         switch (var4) {
            case -1965582497:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Nebula")));
               if (var1) {
                  break label33;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 76007646:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Ocean")));
               if (var1) {
                  break label33;
               }

               if (var4 != 0) {
                  var3 = 1;
               }
         }

         var4 = var3;
      }
      return switch (var4) {
         case 0 -> List.of(this.S, this.K, this.h, this.g, this.M, this.t, this.T, this.v, this.p);
         case 1 -> List.of(this.j, this.V, this.i, this.O, this.L);
         default -> List.of();
      };
   }

   public List<p<?>> w() {
      return List.of(this.S, this.K, this.h, this.v, this.V, this.O, this.L, this.n);
   }

   public List<p<?>> l() {
      return List.of(this.A, this.g, this.M, this.p, this.w);
   }

   public List<p<?>> A() {
      return List.of(this.R, this.U, this.I, this.r, this.f, this.H, this.e, this.c, this.y);
   }

   public List<p<?>> d() {
      return List.of(this.t, this.T, this.j, this.i, this.J);
   }

   public String Y() {
      return this.d.getValue();
   }

   public float Z() {
      return this.A.getValue().floatValue();
   }

   public float V() {
      return this.w.getValue().floatValue();
   }

   public float N() {
      return this.n.getValue().floatValue();
   }

   public boolean y() {
      return this.e.getValue();
   }

   public float U() {
      return this.J.e().indexOf(this.J.getValue());
   }

   public float S() {
      return this.j.getValue().floatValue();
   }

   public float h() {
      return this.V.getValue().floatValue();
   }

   public float r() {
      return this.i.getValue().floatValue();
   }

   public int r$I() {
      return this.O.getValue();
   }

   public int d$I() {
      return this.L.getValue();
   }

   public boolean K() {
      return this.f.getValue();
   }

   public boolean E() {
      return this.H.getValue();
   }

   public boolean L() {
      boolean var1 = wm.h;
      boolean var10000 = this.d.b("Israel Flag");
      if (!var1) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public boolean p() {
      return this.d.b("Nebula");
   }

   public float v() {
      return this.S.getValue().floatValue();
   }

   public float f() {
      return this.K.getValue().floatValue();
   }

   public float s() {
      return this.h.getValue().floatValue();
   }

   public float z() {
      return this.I.getValue().floatValue();
   }

   public float A$F() {
      return this.M.getValue().floatValue();
   }

   public float E$F() {
      return this.p.getValue().floatValue();
   }

   public boolean c() {
      return this.g.b("Flow");
   }

   public float o() {
      return this.t.getValue().floatValue();
   }

   public float Q() {
      return this.T.getValue().floatValue();
   }

   public int i() {
      return this.v.getValue();
   }

   public xp() {
      boolean var10000 = wm.h;
      super("CustomSky", "Swaps the sky for an animated custom one", Category.VISUALS, -1);
      boolean var1 = var10000;
      this.C = x ? null : new m1();
      this.d = this.addSetting(new i("Sky Style", "World sky effect", "Nebula", "Nebula", "Ocean", "Israel Flag"));
      this.A = this.addSetting(new z("Animation Speed", "Effect motion speed; zero freezes it", 0.5, 0.0, 2.0, 0.1));
      this.R = this.addSetting(new com.larpclient.module.q("Stars", "Keep a star field visible in the custom sky", true));
      this.U = this.addSetting(new z("Star Brightness", "Star field brightness", 0.65, 0.0, 1.0, 0.05));
      this.r = this.addSetting(new com.larpclient.module.q("Clouds", "Show vanilla clouds", false));
      this.c = this.addSetting(new com.larpclient.module.q("Match Fog", "Blend atmospheric fog into the horizon", true));
      this.y = this.addSetting(new z("Fog Distance", "Multiplier of vanilla atmospheric distance", 1.0, 0.1, 10.0, 0.1));
      this.S = this.addSetting(new z("Nebula Brightness", "Overall nebula exposure", 1.0, 0.2, 2.0, 0.05));
      this.K = this.addSetting(new z("Nebula Saturation", "Nebula color richness", 0.9, 0.0, 1.5, 0.05));
      this.h = this.addSetting(new z("Nebula Intensity", "Cloud and highlight strength", 0.85, 0.0, 1.5, 0.05));
      this.M = this.addSetting(new z("Nebula Animation Speed", "Cloud motion multiplier; zero freezes cloud motion", 1.0, 0.0, 3.0, 0.1));
      this.g = this.addSetting(new i("Nebula Motion", "Flowing clouds or the original slow drift", "Flow", "Flow", "Classic"));
      this.t = this.V("Nebula Flow Strength", "Cloud deformation", 0.35, 0.0, 1.0, 0.05);
      this.T = this.V("Nebula Scale", "Cloud pattern scale", 1.0, 0.5, 2.0, 0.05);
      this.v = this.addSetting(new f("Nebula Color", "Cloud artwork tint", -1));
      this.I = this.addSetting(new z("Star Density", "Procedural star field density", 0.45, 0.0, 1.0, 0.05));
      this.p = this.addSetting(new z("Nebula Rotation Speed", "Degrees per second; zero stops rotation", 0.02, 0.0, 0.15, 0.01));
      this.f = this.addSetting(new com.larpclient.module.q("Show Vanilla Sun", "Show Minecraft's sun", false));
      this.H = this.addSetting(new com.larpclient.module.q("Show Vanilla Moon", "Show Minecraft's moon", false));
      this.e = this.addSetting(new com.larpclient.module.q("Horizon Blend", "Subtle fade into the fog palette", true));
      this.n = this.V("Exposure", "Sky brightness", 1.0, 0.25, 2.0, 0.05);
      this.w = this.V("Rotation Speed", "Degrees per second", 0.02, -0.2, 0.2, 0.01);
      this.J = this.addSetting(new i("Sky Quality", "Procedural noise and caustic detail", "High", "Low", "Medium", "High", "Ultra"));
      this.j = this.V("Caustic Scale", "Size of the fluid light cells", 5.0, 2.0, 10.0, 0.25);
      this.V = this.V("Caustic Intensity", "Brightness of converging light", 0.65, 0.0, 1.5, 0.05);
      this.i = this.V("Caustic Distortion", "Fluid warping strength", 0.8, 0.0, 2.0, 0.1);
      this.O = this.addSetting(new f("Ocean Base Color", "Deep water color", -16635057));
      this.L = this.addSetting(new f("Ocean Highlight Color", "Caustic light color", -12133155));
      s = this;
      p[] var2 = new p[]{this.S, this.K, this.h, this.M, this.p, this.g, this.t, this.T, this.v};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var5 = var2[var4];
            var5.N(this::p);
            if (var1) {
               break;
            }

            var4++;
            if (!var1) {
               continue;
            }
         }

         this.t.N(() -> {
            boolean var1x = wm.h;
            xp var10000x = this;
            if (!var1x) {
               if (!this.p()) {
                  return false;
               }

               var10000x = this;
            }

            boolean var2x = var10000x.c();
            return var1x ? var2x : var2x;
         });
         var2 = new p[]{this.j, this.V, this.i, this.O, this.L};
         var3 = var2.length;
         break;
      }

      var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var7 = var2[var4];
            if (var1) {
               break;
            }

            var7.N(() -> this.d.b("Ocean"));
            var4++;
            if (!var1) {
               continue;
            }
         }

         this.A.N(() -> this.d.b("Ocean"));
         this.w.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.p();
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.n.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.p();
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.e.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.p();
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.J.N(() -> this.d.b("Ocean"));
         this.R.N(this::p);
         this.U.N(() -> {
            boolean var1x = wm.h;
            Object var10000x = this;
            if (!var1x) {
               if (!this.R.r()) {
                  return false;
               }

               var10000x = this.R.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            return var1x ? var2x : var2x;
         });
         this.I.N(this.U::r);
         break;
      }
   }

   @Override
   public void onEnable() {
      boolean var10000 = wm.h;
      p9 var2 = this.o$p9();
      boolean var1 = var10000;
      p9 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.requestRetry();
   }

   public static xp h$xp() {
      return s;
   }

   public static boolean o(Skybox var0) {
      boolean var1 = wm.h;
      Skybox var10000 = var0;
      if (!var1) {
         if (var0 == Skybox.OVERWORLD) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == Skybox.END;
   }

   public static boolean U$Z() {
      boolean var0;
      Minecraft var1;
      xp var3;
      label54: {
         boolean var10000 = wm.h;
         var1 = Minecraft.getInstance();
         var0 = var10000;
         var3 = s;
         if (!var0) {
            if (s == null) {
               return false;
            }

            var3 = s;
            if (var0) {
               break label54;
            }
         }

         if (!var3.isOperational()) {
            return false;
         }

         var3 = s;
      }

      p9 var2;
      p9 var4 = var2 = var3.B();
      if (!var0) {
         if (var4 == null) {
            return false;
         }

         var4 = var2;
      }

      if (var4.available(s.Y())) {
         Minecraft var5 = var1;
         if (!var0) {
            if (var1.level == null) {
               return false;
            }

            var5 = var1;
         }

         if (!var0) {
            if (!o(var5.level.dimensionType().skybox())) {
               return false;
            }

            var5 = var1;
         }

         if (var5.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE) {
            return true;
         }
      }

      return false;
   }

   public boolean w(RenderTarget var1) {
      boolean var10000 = wm.h;
      p9 var3 = this.B();
      boolean var2 = var10000;
      p9 var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      var10000 = var4.render(var1, this);
      return var2 ? var10000 : var10000;
   }

   public static void W() {
      boolean var0 = wm.h;
      xp var10000 = s;
      if (!var0) {
         if (s == null) {
            return;
         }

         var10000 = s;
      }

      p9 var1 = var10000.o$p9();
      p9 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.beginFrame(s.isOperational() && Minecraft.getInstance().level != null);
   }

   public static void I() {
      boolean var0 = wm.h;
      xp var10000 = s;
      if (!var0) {
         if (s == null) {
            return;
         }

         var10000 = s;
      }

      p9 var1 = var10000.o$p9();
      p9 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.close();
   }

   private p9 B() {
      boolean var1 = wm.h;
      p9 var2;
      if (x) {
         var2 = P;
         if (!var1) {
            if (P == null) {
               return null;
            }

            var2 = P.get();
         }

         var2 = var2;
      } else {
         var2 = this.C;
      }

      return var2;
   }

   private p9 o$p9() {
      boolean var1 = wm.h;
      p9 var2;
      if (x) {
         var2 = o;
         if (!var1) {
            if (o == null) {
               return null;
            }

            var2 = o.get();
         }

         var2 = var2;
      } else {
         var2 = this.C;
      }

      return var2;
   }

   public static void a(Supplier<p9> var0, Supplier<p9> var1) {
      if (!x) {
         throw new IllegalStateException("The streamed CustomSky host requires its bootstrap marker");
      }

      P = Objects.requireNonNull(var0);
      o = Objects.requireNonNull(var1);
   }

   private al Y(int var1, int var2) {
      xp var10000;
      boolean var3 = wm.h;
      var10000 = this;
      label25:
      if (!var3) {
         if (this.b != null) {
            var10000 = this;
            if (var3) {
               break label25;
            }

            if (this.b.zenith() == var1) {
               if (var3) {
                  return this.b;
               }

               if (this.b.horizon() == var2) {
                  return this.b;
               }
            }
         }

         var10000 = this;
      }

      var10000.b = new al(var1, var2);
      return this.b;
   }

   public al q() {
      boolean var1 = wm.h;
      xp var10000 = this;
      if (!var1) {
         if (this.d.b("Ocean")) {
            return this.Y(this.O.getValue(), this.O.getValue());
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.d.b("Israel Flag")) {
            return this.Y(-1, -1);
         }

         var10000 = this;
      }

      return var10000.Y(this.X(-16251885), this.X(-15265755));
   }

   private int X(int var1) {
      float var2 = var1 >> 16 & 0xFF;
      float var3 = var1 >> 8 & 0xFF;
      float var4 = var1 & 0xFF;
      float var5 = var2 * 0.2126F + var3 * 0.7152F + var4 * 0.0722F;
      float var6 = this.f();
      float var7 = this.v();
      int var8 = (int)Math.clamp((var5 + (var2 - var5) * var6) * var7, 0.0F, 255.0F);
      int var9 = (int)Math.clamp((var5 + (var3 - var5) * var6) * var7, 0.0F, 255.0F);
      int var10 = (int)Math.clamp((var5 + (var4 - var5) * var6) * var7, 0.0F, 255.0F);
      return 0xFF000000 | var8 << 16 | var9 << 8 | var10;
   }

   public float x() {
      return (float)(pt.S() * this.A.getValue());
   }

   public float m$F() {
      boolean var1 = wm.h;
      Object var10000 = this.d;
      if (!var1) {
         if (this.d.b("Israel Flag")) {
            return 0.0F;
         }

         if (var1) {
            return ((Double)this.R).floatValue();
         }

         var10000 = this.R.getValue();
      }

      return (Boolean)var10000 ? this.U.getValue().floatValue() : 0.0F;
   }

   public boolean l$Z() {
      return this.r.getValue();
   }

   public boolean m$Z() {
      return this.c.getValue();
   }

   public float O() {
      return this.y.getValue().floatValue();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
