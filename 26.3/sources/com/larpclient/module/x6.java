package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.h4;
import com.larpclient.h5;
import com.larpclient.k1;
import com.larpclient.mk;
import com.larpclient.pn;
import com.larpclient.r2;
import com.larpclient.rl;
import com.larpclient.sd;
import com.larpclient.loader.nh;
import com.larpclient.loader.features.q8.jq;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.UvMapping;

public final class x6 extends Module {
   private static  boolean t;
   private static Supplier<nh> s;
   private static Supplier<nh> U;
   private static x6 I;
   private final nh E;
   public final i R;
   public final z w;
   public final i y;
   public final z V;
   public final z i;
   public final z l;
   public final z N;
   public final com.larpclient.module.q L;
   public final f W;
   public final z o;
   public final z P;
   public final com.larpclient.module.q A;
   public final com.larpclient.module.q d;
   public final com.larpclient.module.q D;
   public final z p;
   public final z M;
   public final z h;
   public final z m;
   public final z G;
   public final com.larpclient.module.q e;
   public final com.larpclient.module.q z;
   public final f j;
   public final f J;
   public final z a;
   public final z f;
   public final z x;
   public final z v;
   public final z H;
   public final z O;
   public final com.larpclient.module.q c;
   public final com.larpclient.module.q b;
   public final f Q;
   public final f r;
   public final z B;
   public final z u;
   public final z S;
   private static  List<String> k;
   public final com.larpclient.module.q g;
   public final com.larpclient.module.q T;
   public final com.larpclient.module.q Y;
   public final com.larpclient.module.q n;
   private static  String[] q;
   private static  String[] C;

   public boolean x() {
      return this.R.b("Liquid Glass");
   }

   public boolean U() {
      return k.contains(this.R.getValue());
   }

   private boolean J() {
      boolean var1 = wm.h;
      boolean var10000 = this.R.b("Camo");
      if (!var1) {
         if (!var10000) {
            var10000 = this.R.b("Marble");
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               var10000 = this.R.b("Glitter");
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public int y() {
      boolean var1 = wm.h;
      Object var10000 = this.b;
      if (!var1) {
         if (this.b.getValue()) {
            return mk.W;
         }

         var10000 = this.Q.getValue();
      }

      return (Integer)var10000;
   }

   public int P() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (this.b.getValue()) {
            return mk.x;
         }

         var10000 = this.r.getValue();
      }

      return (Integer)var10000;
   }

   public k1.a w() {
      int var4;
      boolean var10000 = wm.h;
      String var2 = this.R.getValue();
      boolean var1 = var10000;
      byte var3 = -1;
      var4 = var2.hashCode();
      label105:
      if (!var1) {
         switch (var4) {
            case 1946580888:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Rainbow Outline")));
               if (var1) {
                  break label105;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case -440373695:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Hologram")));
               if (var1) {
                  break label105;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 1916586904:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Liquid Glass")));
               if (var1) {
                  break label105;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (!var1) {
                  break;
               }
            case 80066187:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Solid")));
               if (var1) {
                  break label105;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 3;
               if (!var1) {
                  break;
               }
            case 2222509:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Glow")));
               if (var1) {
                  break label105;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 4;
               if (!var1) {
                  break;
               }
            case -385111489:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Metallic")));
               if (var1) {
                  break label105;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 5;
               if (!var1) {
                  break;
               }
            case 2092704:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Camo")));
               if (var1) {
                  break label105;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 6;
               if (!var1) {
                  break;
               }
            case -1997447331:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Marble")));
               if (var1) {
                  break label105;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 7;
               if (!var1) {
                  break;
               }
            case 1780740401:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Glitter")));
               if (var1) {
                  break label105;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 8;
               if (!var1) {
                  break;
               }
            case 68778607:
               var4 = (com.larpclient.DecompiledValues.integer(var2.equals("Ghost")));
               if (var1) {
                  break label105;
               }

               if (var4 != 0) {
                  var3 = 9;
               }
         }

         var4 = var3;
      }
      return switch (var4) {
         case 0 -> k1.a.U;
         case 1 -> k1.a.S;
         case 2 -> k1.a.K;
         case 3 -> k1.a.c;
         case 4 -> k1.a.s;
         case 5 -> k1.a.I;
         case 6 -> k1.a.u;
         case 7 -> k1.a.g;
         case 8 -> k1.a.b;
         case 9 -> k1.a.F;
         default -> null;
      };
   }

   public double P$D() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (this.x()) {
            return this.a.getValue();
         }

         var10000 = this.N.getValue();
      }

      return (Double)var10000;
   }

   public boolean c() {
      boolean var1 = wm.h;
      x6 var10000 = this;
      if (!var1) {
         if (this.R.b("Comets")) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.R.b("Outline");
      return var1 ? var2 : !var2;
   }

   public boolean h() {
      boolean var1 = wm.h;
      boolean var10000 = this.c();
      if (!var1) {
         if (!var10000) {
            var10000 = this.R.b("Outline");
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

   public boolean i() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.R.b("Rainbow Outline")) {
            return false;
         }

         var10000 = this.D.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public x6() {
      p[] var17 = null;
      boolean var10000 = wm.h;
      super("SelfVisuals", "Adds colors and comets to your player", Category.VISUALS, -1);
      boolean var1 = var10000;
      this.E = t ? null : new jq();
      this.R = this.addSetting(
         new i(
            "Style",
            "Player material",
            "Rainbow Outline",
            "Rainbow Outline",
            "Hologram",
            "Comets",
            "Outline",
            "Liquid Glass",
            "Solid",
            "Glow",
            "Metallic",
            "Camo",
            "Marble",
            "Glitter",
            "Ghost"
         )
      );
      this.w = this.addSetting(new z("Rainbow Speed", "Cycles per second", 0.18, 0.0, 2.0, 0.01));
      this.y = this.addSetting(
         new i("Direction", "Gradient flow", "Downward", "Downward", "Upward", "Horizontal", "Static")
      );
      this.V = this.addSetting(new z("Gradient Scale", "Rainbow cycles per block", 0.5, 0.1, 2.0, 0.05));
      this.i = this.addSetting(new z("Saturation", "Rainbow saturation", 0.62, 0.0, 1.0, 0.02));
      this.l = this.addSetting(new z("Brightness", "Rainbow brightness", 0.95, 0.1, 1.0, 0.025));
      this.N = this.addSetting(new z("Model Opacity", "Body opacity", 1.0, 0.05, 1.0, 0.05));
      this.L = this.addSetting(new com.larpclient.module.q("Outline", "Screen-space silhouette outline", true));
      this.W = this.addSetting(new f("Outline Color", "Silhouette border", -1));
      this.o = this.addSetting(new z("Outline Thickness", "Screen pixels", 1.5, 0.5, 5.0, 0.5));
      this.P = this.addSetting(new z("Outline Opacity", "Border opacity", 0.7, 0.0, 1.0, 0.05));
      this.A = this.addSetting(new com.larpclient.module.q("Outline Bloom", "Soft halo outside border", false));
      this.d = this.addSetting(new com.larpclient.module.q("Model Bloom", "Explicit body glow", false));
      this.D = this.addSetting(new com.larpclient.module.q("Affect Cape", "Apply Rainbow Outline to your Minecraft cape", false));
      this.p = this.addSetting(new z("Comet Size", "Core radius in blocks", 0.055, 0.025, 0.12, 0.005));
      this.M = this.addSetting(new z("Orbit Speed", "Orbits per second", 0.32, 0.05, 1.2, 0.01));
      this.h = this.addSetting(new z("Orbit Radius", "Blocks; kept outside the current body", 0.52, 0.3, 1.0, 0.01));
      this.m = this.addSetting(new z("Trail Length", "Seconds of previous orbit positions", 0.24, 0.08, 0.6, 0.01));
      this.G = this.addSetting(new z("Glow Intensity", "Halo and trail brightness", 1.0, 0.2, 2.0, 0.05));
      this.e = this.addSetting(new com.larpclient.module.q("Comet Bloom", "Submit comets to the shared bloom pass", true));
      this.z = this.addSetting(new com.larpclient.module.q("Theme Colors", "Use current theme accents for comets", true));
      this.j = this.addSetting(new f("Comet Color", "Core and trail head", mk.W));
      this.J = this.addSetting(new f("Tail Color", "Faded trail end", mk.x));
      this.a = this.addSetting(new z("Glass Opacity", "Liquid surface opacity", 0.62, 0.1, 1.0, 0.02));
      this.f = this.addSetting(new z("Refraction Strength", "Screen displacement in pixels", 3.5, 0.0, 12.0, 0.25));
      this.x = this.addSetting(new z("Surface Flow", "Fluid surface motion speed", 0.65, 0.0, 2.0, 0.05));
      this.v = this.addSetting(new z("Gloss", "Broad soft reflections to tight highlights", 0.78, 0.0, 1.0, 0.02));
      this.H = this.addSetting(new z("Edge Highlight", "Viewing-angle surface highlights", 0.8, 0.0, 1.0, 0.02));
      this.O = this.addSetting(new z("Iridescence", "Mild viewing-angle interference", 0.18, 0.0, 1.0, 0.02));
      this.c = this.addSetting(new com.larpclient.module.q("Enhanced Refraction", "Local scene refraction where effects quality permits", true));
      this.b = this.addSetting(new com.larpclient.module.q("Theme Palette", "Use current theme accents for chams colors", false));
      this.Q = this.addSetting(new f("Primary Color", "Main chams color", -15814));
      this.r = this.addSetting(new f("Secondary Color", "Pattern, vein and shadow color", -14018044));
      this.B = this.addSetting(new z("Shading", "Flat color to fully lit faces", 0.6, 0.0, 1.0, 0.05));
      this.u = this.addSetting(new z("Pattern Scale", "Pattern cells per skin area", 1.0, 0.25, 4.0, 0.05));
      this.S = this.addSetting(new z("Pattern Speed", "Pattern drift and twinkle cycles per second", 0.25, 0.0, 2.0, 0.05));
      this.g = this.addSetting(new com.larpclient.module.q("Affect Armor", "Apply material to armor", false));
      this.T = this.addSetting(new com.larpclient.module.q("Affect Held Items", "Apply material to equipped items", false));
      this.Y = this.addSetting(new com.larpclient.module.q("First Person Arms", "Apply material to arms independently of held items", false));
      this.n = this.addSetting(new com.larpclient.module.q("Third Person", "Style the local player in third person", true));
      I = this;
      p[] var2 = new p[]{this.w, this.y, this.V, this.i, this.l};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            var17 = var2;
            if (var1) {
               break;
            }

            p var5 = var2[var4];
            var5.N(() -> this.R.b("Rainbow Outline"));
            var4++;
            if (!var1) {
               continue;
            }
         }

         this.w.N(() -> {
            boolean var1x = wm.h;
            i var10000x = this.R;
            String var10001 = "Rainbow Outline";
            if (!var1x) {
               if (!var10000x.b(var10001)) {
                  return false;
               }

               var10000x = this.y;
               var10001 = "Static";
            }

            boolean var2x = var10000x.b(var10001);
            return var1x ? var2x : !var2x;
         });
         var2 = new p[]{this.W, this.o, this.P, this.A};
         var17 = var2;
         break;
      }

      var3 = var17.length;
      var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var13 = var2[var4];
            if (var1) {
               break;
            }

            var13.N(() -> {
               boolean var1x = wm.h;
               Object var10000x = this;
               if (!var1x) {
                  if (!this.h()) {
                     return false;
                  }

                  var10000x = this.L.getValue();
               }

               boolean var2x = (Boolean)var10000x;
               return var1x ? var2x : var2x;
            });
            var4++;
            if (!var1) {
               continue;
            }
         }

         this.D.N(() -> this.R.b("Rainbow Outline"));
         this.b.N(this::U);
         this.Q.N(() -> {
            boolean var1x = wm.h;
            Object var10000x = this;
            if (!var1x) {
               if (!this.U()) {
                  return false;
               }

               var10000x = this.b.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            return var1x ? var2x : !var2x;
         });
         this.r.N(() -> {
            boolean var1x;
            Object var10000x;
            var1x = wm.h;
            var10000x = this;
            label26:
            if (!var1x) {
               if (!this.J()) {
                  var10000x = this;
                  if (var1x) {
                     break label26;
                  }

                  if (!this.R.b("Metallic")) {
                     return false;
                  }
               }

               var10000x = this.b.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            return var1x ? var2x : !var2x;
         });
         this.B.N(() -> {
            boolean var1x = wm.h;
            x6 var10000x = this;
            if (!var1x) {
               if (!this.U()) {
                  return false;
               }

               var10000x = this;
            }

            i var2x = var10000x.R;
            if (!var1x) {
               if (var10000x.R.b("Glow")) {
                  return false;
               }

               var2x = this.R;
            }

            boolean var3x = var2x.b("Ghost");
            return var1x ? var3x : !var3x;
         });
         this.u.N(this::J);
         this.S.N(this::J);
         var2 = new p[]{this.N, this.L, this.d, this.g, this.T, this.Y};
         var3 = var2.length;
         break;
      }

      var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var18 = var2[var4];
            if (var1) {
               break;
            }

            p var14 = var18;
            var14.N(this::c);
            var4++;
            if (!var1) {
               continue;
            }
         }

         this.N.N(() -> {
            boolean var1x = wm.h;
            x6 var10000x = this;
            if (!var1x) {
               if (!this.c()) {
                  return false;
               }

               var10000x = this;
            }

            boolean var2x = var10000x.x();
            return var1x ? var2x : !var2x;
         });
         this.T.N(() -> {
            boolean var1x = wm.h;
            x6 var10000x = this;
            if (!var1x) {
               if (!this.c()) {
                  return false;
               }

               var10000x = this;
            }

            boolean var2x = var10000x.x();
            return var1x ? var2x : !var2x;
         });
         break;
      }

      var2 = new p[]{this.a, this.x, this.v, this.H, this.O, this.c};
      var3 = var2.length;
      var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var15 = var2[var4];
            if (var1) {
               break;
            }

            var15.N(this::x);
            var4++;
            if (!var1) {
               continue;
            }
         }

         this.f.N(() -> {
            boolean var1x = wm.h;
            Object var10000x = this;
            if (!var1x) {
               if (!this.x()) {
                  return false;
               }

               var10000x = this.c.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            return var1x ? var2x : var2x;
         });
         this.L.N(this::h);
         var2 = new p[]{this.p, this.M, this.h, this.m, this.G, this.e, this.z};
         var3 = var2.length;
         break;
      }

      var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var16 = var2[var4];
            var16.N(() -> this.R.b("Comets"));
            if (var1) {
               break;
            }

            var4++;
            if (!var1) {
               continue;
            }
         }

         this.j.N(() -> {
            boolean var1x = wm.h;
            Object var10000x = this.R;
            if (!var1x) {
               if (!this.R.b("Comets")) {
                  return false;
               }

               var10000x = this.z.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            return var1x ? var2x : !var2x;
         });
         this.J.N(() -> {
            boolean var1x = wm.h;
            Object var10000x = this;
            if (!var1x) {
               if (!this.R.b("Comets")) {
                  return false;
               }

               var10000x = this.z.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            return var1x ? var2x : !var2x;
         });
         this.R.h(var0 -> {
            z();
            gw.C("SelfVisuals", "Style: {}", var0);
         });
         break;
      }

      if (Module.Z) {
         wm.h = !var1;
      }
   }

   public List<p<?>> u() {
      return List.of(this.R, this.n, this.L, this.g, this.T, this.Y, this.D);
   }

   public List<p<?>> y$Listp() {
      return List.of(
         this.V,
         this.i,
         this.l,
         this.b,
         this.Q,
         this.r,
         this.B,
         this.u,
         this.N,
         this.W,
         this.o,
         this.P,
         this.A,
         this.d,
         this.p,
         this.G,
         this.e,
         this.z,
         this.j,
         this.J,
         this.a,
         this.v,
         this.H,
         this.O
      );
   }

   public List<p<?>> O() {
      return List.of(this.y, this.w, this.S, this.M, this.h, this.m, this.x);
   }

   public List<p<?>> F() {
      return List.of(this.c, this.f);
   }

   public static x6 D() {
      return I;
   }

   public boolean g() {
      x6 var2 = null;
      x6 var3 = null;
      boolean var1 = wm.h;
      boolean var10000 = r2.B();
      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = r2.k("SelfVisuals");
      }

      label77: {
         label78: {
            label79: {
               if (!var1) {
                  if (!var10000) {
                     return false;
                  }

                  var2 = this;
                  if (var1) {
                     break label79;
                  }

                  var10000 = this.isOperational();
               }

               if (!var10000) {
                  return false;
               }

               var2 = this;
               if (var1) {
                  break label78;
               }
            }

            if (((x6)var2).x()) {
               var2 = xm.N();
               if (var1) {
                  break label78;
               }

               if (var2 != null) {
                  var2 = xm.N();
                  if (var1) {
                     break label78;
                  }

                  if (((xm)var2).c()) {
                     return false;
                  }
               }
            }

            var3 = this;
            if (var1) {
               break label77;
            }

            var2 = this.n.getValue();
         }

         if (!(Boolean)var2) {
            return false;
         }

         var3 = this;
      }

      var10000 = var3.isInGame();
      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = mc.options.getCameraType().isFirstPerson();
      }

      return var1 ? var10000 : !var10000;
   }

   public static boolean k(LivingEntityRenderState var0) {
      LivingEntityRenderState var5 = null;
      boolean var1;
      x6 var2;
      x6 var10000;
      label79: {
         var2 = I;
         var1 = wm.h;
         var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               return false;
            }

            var10000 = var2;
            if (var1) {
               break label79;
            }
         }

         if (!var10000.g()) {
            return false;
         }

         var10000 = var2;
      }

      boolean var4 = var10000.c();
      if (!var1) {
         if (!var4) {
            return false;
         }

         var4 = h4.T();
      }

      if (!var1) {
         if (var4) {
            return false;
         }

         var4 = r2.R(var0);
      }

      if (!var1) {
         if (!var4) {
            return false;
         }

         var4 = var2.x();
      }

      label80: {
         label48:
         if (!var1) {
            if (var4) {
               var4 = rl.c();
               if (var1) {
                  break label48;
               }

               if (!var4) {
                  return false;
               }
            }

            var5 = var0;
            if (var1) {
               break label80;
            }

            var4 = var0 instanceof AvatarRenderState;
         }

         if (!var4) {
            return false;
         }

         var5 = var0;
      }

      AvatarRenderState var3 = (AvatarRenderState)var5;
      return (boolean)(var1 ? (var3.id != 0) : var3.id == getMc().player.getId());
   }

   @Override
   public void onEnable() {
      z();
      gw.C("SelfVisuals", "Style: {}; third-person: {}; first-person arms: {}", this.R.getValue(), this.n.getValue(), this.Y.getValue());
   }

   @Override
   public void onDisable() {
      z();
      k1.w();
      h5.o();
   }

   public static boolean M(HumanoidRenderState var0) {
      boolean var1;
      Object var2;
      label34: {
         var1 = wm.h;
         boolean var10000 = k1.G();
         if (!var1) {
            if (var10000) {
               return false;
            }

            var2 = var0;
            if (var1) {
               break label34;
            }

            var10000 = k(var0);
         }

         if (!var10000) {
            return false;
         }

         var2 = I.g.getValue();
      }

      boolean var3 = (Boolean)var2;
      return var1 ? var3 : var3;
   }

   public static boolean c(LivingEntityRenderState var0) {
      x6 var2 = I;
      boolean var1 = wm.h;
      x6 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var3 = var10000.isEnabled();
      if (!var1) {
         if (!var3) {
            return false;
         }

         var3 = k1.G();
      }

      if (!var1) {
         if (var3) {
            return false;
         }

         var3 = k(var0);
      }

      return var1 ? var3 : var3;
   }

   public static boolean d(AvatarRenderState var0) {
      boolean var1 = wm.h;
      boolean var10000 = k1.G();
      if (!var1) {
         if (var10000) {
            return false;
         }

         var10000 = k(var0);
      }

      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = I.i();
      }

      return var1 ? var10000 : var10000;
   }

   public static boolean p(ModelPart var0, PoseStack var1, SubmitNodeCollector var2, RenderType var3, int var4, int var5, Object var6) {
      boolean var7 = wm.h;

      try {
         boolean var11 = pn.z();
         if (!var7) {
            if (var11) {
               return false;
            }

            var11 = k1.a(var0, var1, var2, var3, var4, var5, (UvMapping)var6);
         }

         return var7 ? var11 : var11;
      } catch (RuntimeException var10) {
         gw.f("SelfVisuals", "First-person arm stage=material shader=model/material failed; restoring vanilla arms", var10);
         x6 var9 = I;
         x6 var10000 = var9;
         if (!var7) {
            if (var9 == null) {
               return false;
            }

            var10000 = var9;
         }

         var10000.disable();
         return false;
      }
   }

   public static void z() {
      boolean var0;
      nh var3;
      label24: {
         x6 var1 = I;
         var0 = wm.h;
         x6 var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label24;
            }

            var10000 = var1;
         }

         var3 = var10000.U$nh();
      }

      nh var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   public static void C(float var0) {
      com.larpclient.loader.nh var6 = null;
      x6 var2 = I;
      boolean var1 = wm.h;
      x6 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      label59: {
         label58: {
            label63: {
               if (!var1) {
                  if (!var10000.g()) {
                     break label63;
                  }

                  var10000 = var2;
               }

               if (var1) {
                  break label58;
               }

               if (var10000.R.b("Comets")) {
                  var10000 = var2;
                  break label58;
               }
            }

            var6 = null;
            break label59;
         }

         var6 = var10000.H();
      }

      nh var3 = var6;
      Object var7 = var3;
      if (!var1) {
         if (var3 == null) {
            nh var5 = var2.U$nh();
            nh var8 = var5;
            if (!var1) {
               if (var5 == null) {
                  return;
               }

               var8 = var5;
            }

            var8.prepare(null, var0);
            return;
         }

         var7 = var2.z.getValue();
      }

      boolean var4 = (Boolean)var7;
      var3.prepare(
         new nh.q(
            var2.p.getValue(),
            var2.M.getValue(),
            var2.h.getValue(),
            var2.m.getValue(),
            var2.G.getValue(),
            var2.e.getValue(),
            var4 ? mk.W : var2.j.getValue(),
            var4 ? mk.x : var2.J.getValue()
         ),
         var0
      );
   }

   public static boolean S() {
      boolean var0;
      nh var3;
      label33: {
         x6 var1 = I;
         var0 = wm.h;
         x6 var10000 = var1;
         if (!var0) {
            if (var1 == null) {
               var3 = null;
               break label33;
            }

            var10000 = var1;
         }

         var3 = var10000.U$nh();
      }

      nh var2 = var3;
      var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var5 = var3.glowing();
      return var0 ? var5 : var5;
   }

   public static void N(sd var0, boolean var1) {
      boolean var2;
      nh var5;
      label24: {
         x6 var3 = I;
         var2 = wm.h;
         x6 var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               var5 = null;
               break label24;
            }

            var10000 = var3;
         }

         var5 = var10000.U$nh();
      }

      nh var4 = var5;
      var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.render(var0, var1);
   }

   private nh H() {
      boolean var1 = wm.h;
      nh var2;
      if (t) {
         var2 = s;
         if (!var1) {
            if (s == null) {
               return null;
            }

            var2 = s.get();
         }

         var2 = var2;
      } else {
         var2 = this.E;
      }

      return var2;
   }

   private nh U$nh() {
      boolean var1 = wm.h;
      nh var2;
      if (t) {
         var2 = U;
         if (!var1) {
            if (U == null) {
               return null;
            }

            var2 = U.get();
         }

         var2 = var2;
      } else {
         var2 = this.E;
      }

      return var2;
   }

   public static void S(Supplier<nh> var0, Supplier<nh> var1) {
      if (!t) {
         throw new IllegalStateException("The streamed SelfVisuals host requires its bootstrap marker");
      }

      s = Objects.requireNonNull(var0);
      U = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
