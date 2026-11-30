package com.larpclient.module;

import com.larpclient.bk;
import com.larpclient.gw;
import com.larpclient.mk;
import com.larpclient.loader.fz;
import com.larpclient.loader.features.q8.jy;
import com.mojang.blaze3d.pipeline.RenderTarget;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.world.level.material.FogType;

public final class xf extends Module {
   private static  boolean G;
   private static Supplier<fz> T;
   private static Supplier<fz> O;
   private static xf A;
   private final i f = this.addSetting(
      new i(
         "Mode",
         "Larp sky shader",
         "Core Caustic",
         "Water",
         "Caustic",
         "Nebula",
         "Aurora",
         "Starfall",
         "BlackHole",
         "Plasma",
         "Voronoi",
         "Core Caustic",
         "Core Nebula",
         "Sunset",
         "Thunderstorm",
         "Volcano",
         "Sandstorm",
         "Christmas"
      )
   );
   private final z n = this.Y("Speed", "Animation speed", 1.2, 0.1, 5.0, 0.1);
   private final z g = this.Y("Scale", "Pattern scale", 5.0, 1.0, 20.0, 0.5);
   private final z V = this.Y("Intensity", "Pattern intensity", 0.01, 0.001, 0.05, 0.001);
   private final z t = this.Y("Alpha", "Sky opacity", 1.0, 0.3, 1.0, 0.05);
   private final com.larpclient.module.q d = this.addSetting(new com.larpclient.module.q("Theme Color", "Use the client accent", true));
   private final f L = this.addSetting(new f("Custom Color", "Sky tint", -1));
   private final z b = this.Y("Lightning Rate", "How often lightning strikes", 1.0, 0.25, 3.0, 0.05);
   private final fz J;
   private int B;
   private Object q;
   private String s;
   private boolean X;
   private boolean c;
   private String E;
   private String M;
   private int a;
   private float D;
   private int j;
   private static  String[] e;
   private static  String[] h;

   public xf() {
      super("Sky Shader", "Adds animated sky effects", Category.VISUALS, -1);
      this.J = G ? null : new jy();
      this.B = -1;
      A = this;
      this.L.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.d.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.g.N(() -> {
         boolean var1 = wm.h;
         xf var10000 = this;
         if (!var1) {
            if (this.C()) {
               return false;
            }

            var10000 = this;
         }

         boolean var2 = var10000.f.b("BlackHole");
         return var1 ? var2 : !var2;
      });
      this.V.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.C();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.t.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.C();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.b.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.f.b("Thunderstorm");
         if (!var1) {
            if (!var10000) {
               var10000 = this.f.b("Volcano");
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
      });
   }

   private z Y(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   public static xf H() {
      return A;
   }

   public i H$i() {
      return this.f;
   }

   public List<p<?>> Z() {
      return List.of(this.d, this.L, this.V, this.t);
   }

   public List<p<?>> A() {
      return List.of(this.n, this.g, this.b);
   }

   private boolean C() {
      boolean var1 = wm.h;
      boolean var10000 = this.f.b("Core Caustic");
      if (!var1) {
         if (!var10000) {
            var10000 = this.f.b("Core Nebula");
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               var10000 = this.f.b("Sunset");
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = this.f.b("Thunderstorm");
                  if (var1) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = this.f.b("Volcano");
                     if (var1) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = this.f.b("Sandstorm");
                        if (var1) {
                           return var10000;
                        }

                        if (!var10000) {
                           var10000 = this.f.b("Christmas");
                           if (var1) {
                              return var10000;
                           }

                           if (!var10000) {
                              return false;
                           }
                        }
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public int F() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (this.d.getValue()) {
            return mk.W;
         }

         var10000 = this.L.getValue();
      }

      return (Integer)var10000;
   }

   public float f() {
      return this.n.getValue().floatValue();
   }

   public float l() {
      return this.g.getValue().floatValue();
   }

   public float e() {
      return this.V.getValue().floatValue();
   }

   public float s() {
      return this.b.getValue().floatValue();
   }

   public float I() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (this.C()) {
            return 1.0F;
         }

         var10000 = this.t.getValue();
      }

      return ((Double)var10000).floatValue();
   }

   public int c() {
      boolean var1;
      String var2;
      int var3;
      float var4;
      label42: {
         int var10000 = (com.larpclient.DecompiledValues.integer(wm.h));
         var2 = this.f.getValue();
         var3 = this.F();
         var1 = com.larpclient.DecompiledValues.bool(var10000);
         var4 = this.e();
         var10000 = (com.larpclient.DecompiledValues.integer(var2.equals(this.M)));
         if (!var1) {
            if (var10000 == 0) {
               break label42;
            }

            var10000 = var3;
         }

         if (!var1) {
            if (var10000 != this.a) {
               break label42;
            }

            float var7;
            var10000 = (var7 = var4 - this.D) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
         }

         if (var1) {
            return var10000;
         }

         if (var10000 == 0) {
            return this.j;
         }
      }

      fz var5 = this.T();
      if (!var1) {
         if (var5 == null) {
            return this.j;
         }

         this.M = var2;
         this.a = var3;
         this.D = var4;
      }

      this.j = var5.horizon(var2, var3, var4);
      return this.j;
   }

   public boolean P() {
      net.minecraft.client.Minecraft var7 = null;
      boolean var10000 = wm.h;
      xp var2 = xp.h$xp();
      boolean var1 = var10000;
      xf var4 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var4 = this;
      }

      if (var4.isInGame()) {
         label67: {
            label68: {
               label69: {
                  xp var5 = var2;
                  if (!var1) {
                     if (var2 == null) {
                        break label69;
                     }

                     var5 = var2;
                  }

                  var10000 = var5.isOperational();
                  if (var1) {
                     break label68;
                  }

                  if (var10000) {
                     return false;
                  }
               }

               var7 = getMc();
               if (var1) {
                  break label67;
               }

               var10000 = xp.o(var7.level.dimensionType().skybox());
            }

            if (!var10000) {
               return false;
            }

            var7 = getMc();
         }

         fz var3;
         if (var7.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE && (var3 = this.T()) != null) {
            if (var1) {
               return com.larpclient.DecompiledValues.bool(this.B);
            }

            if (this.B != bk.U) {
               return true;
            }

            var10000 = var3.available(this.f.getValue());
            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }
      }

      return false;
   }

   public void u() {
      this.c = false;
   }

   public boolean g() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.c) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!((xf)var10000).P()) {
            return false;
         }

         var10000 = this.f.getValue();
      }

      boolean var2 = ((String)var10000).equals(this.E);
      return var1 ? var2 : var2;
   }

   @Override
   public void onEnable() {
      this.q();
      gw.C(b(18394, 5628), "Enabled; mode={}; CustomSky takes precedence when enabled", this.f.getValue());
   }

   @Override
   public void onDisable() {
      this.q();
   }

   @Override
   public void onTick() {
      xf var7 = null;
      boolean var1;
      label68: {
         var1 = wm.h;
         xf var10000 = this;
         if (!var1) {
            if (this.q == getMc().level) {
               break label68;
            }

            this.q();
            var10000 = this;
         }

         var10000.q = getMc().level;
      }

      boolean var6;
      label62: {
         label71: {
            xp var2 = xp.h$xp();
            xp var5 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label71;
               }

               var5 = var2;
            }

            var6 = var5.isOperational();
            if (var1) {
               break label62;
            }

            if (var6) {
               var6 = true;
               break label62;
            }
         }

         var6 = false;
      }

      label73: {
         boolean var3 = var6;
         if (!var1) {
            label47: {
               if (var3) {
                  var7 = this;
                  if (var1) {
                     break label47;
                  }

                  if (!this.X) {
                     gw.C("SkyShader", "CustomSky is enabled; Larp sky is suspended without changing either preference");
                  }
               }

               var7 = this;
            }

            if (var1) {
               break label73;
            }

            var7.X = var3;
         }

         if (!var3) {
            return;
         }

         var7 = this;
      }

      fz var4 = var7.W();
      fz var8 = var4;
      if (!var1) {
         if (var4 == null) {
            return;
         }

         var8 = var4;
      }

      var8.suspend();
   }

   public boolean e(RenderTarget var1) {
      boolean var2 = wm.h;
      String var10000 = this;
      if (!var2) {
         this.c = false;
         if (!this.P()) {
            return false;
         }

         var10000 = this.f.getValue();
      }

      String var3;
      label48: {
         label52: {
            var3 = var10000;
            int var5 = this.B;
            if (!var2) {
               if (this.B != bk.U) {
                  this.q();
                  this.B = bk.U;
                  this.q = getMc().level;
               }

               var10000 = var3;
               if (var2) {
                  break label52;
               }

               var5 = (com.larpclient.DecompiledValues.integer(var3.equals(this.s)));
            }

            if (var5 != 0) {
               break label48;
            }

            this.s = var3;
            var10000 = "SkyShader";
         }

         gw.C(var10000, "Rendering Larp shader {}; full-screen coverage, vanilla celestial/dark-disc/cloud suppression after success", var3);
      }

      fz var4 = this.T();
      fz var7 = var4;
      if (!var2) {
         if (var4 == null) {
            return false;
         }

         var7 = var4;
      }

      boolean var8 = var7.render(var1, var3, this);
      if (!var2) {
         if (!var8) {
            return false;
         }

         this.c = true;
         this.E = var3;
         var8 = true;
      }

      return var8;
   }

   public void q() {
      boolean var10000 = wm.h;
      this.c = false;
      this.E = null;
      boolean var1 = var10000;
      fz var2 = this.W();
      if (!var1) {
         if (var2 != null) {
            var2.clear();
         }

         this.B = -1;
         this.q = null;
         this.s = null;
         this.X = false;
      }
   }

   private fz T() {
      boolean var1 = wm.h;
      fz var2;
      if (G) {
         var2 = T;
         if (!var1) {
            if (T == null) {
               return null;
            }

            var2 = T.get();
         }

         var2 = var2;
      } else {
         var2 = this.J;
      }

      return var2;
   }

   private fz W() {
      boolean var1 = wm.h;
      fz var2;
      if (G) {
         var2 = O;
         if (!var1) {
            if (O == null) {
               return null;
            }

            var2 = O.get();
         }

         var2 = var2;
      } else {
         var2 = this.J;
      }

      return var2;
   }

   public static void F(Supplier<fz> var0, Supplier<fz> var1) {
      if (!G) {
         throw new IllegalStateException("The streamed Sky Shader host requires its bootstrap marker");
      }

      T = Objects.requireNonNull(var0);
      O = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
