package com.larpclient;

import com.larpclient.loader.features.q8._d;
import com.larpclient.module.Category;
import com.larpclient.module.Module;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public final class sp extends Module {
   private static  boolean w;
   private static Supplier<com.larpclient.loader.o> R;
   private static Supplier<com.larpclient.loader.o> h;
   private static sp J;
   private final com.larpclient.module.i r;
   private final com.larpclient.module.i M;
   private final com.larpclient.module.f m;
   private final com.larpclient.module.z q;
   private final com.larpclient.module.q l;
   private final com.larpclient.module.q n;
   private final com.larpclient.module.z f;
   private final com.larpclient.module.z c;
   private final com.larpclient.module.z v;
   private final com.larpclient.module.i C;
   private final com.larpclient.loader.o t;
   private static  String[] a;
   private static  String[] b;

   public sp() {
      int var10000 = mu.a.w;
      super("Crystal Chams", "Change end crystal colors and motion, or swap them for Gem, Orb or Prism models", Category.RENDER, -1);
      int var1 = var10000;
      this.r = this.addSetting(
         new com.larpclient.module.i(
            "Model", "Crystal appearance", "Vanilla", "Vanilla", "Gem", "Orb", "Prism"
         )
      );
      this.M = this.addSetting(
         new com.larpclient.module.i(
            "Color mode", "Crystal palette", "Theme", "Theme", "Custom", "Rainbow", "Original"
         )
      );
      this.m = this.addSetting(new com.larpclient.module.f("Color", "Custom crystal tint", -1459895));
      this.q = this.addSetting(new com.larpclient.module.z("Opacity", "Crystal opacity in percent", 100.0, 10.0, 100.0, 5.0));
      this.l = this.addSetting(new com.larpclient.module.q("Glow", "Full brightness and luminous core", true));
      this.n = this.addSetting(new com.larpclient.module.q("Rings", "Thin orbiting rings", true));
      this.f = this.addSetting(new com.larpclient.module.z("Size", "Visual scale in percent", 100.0, 20.0, 300.0, 5.0));
      this.c = this.addSetting(new com.larpclient.module.z("Spin rate", "Rotation speed in percent", 100.0, 0.0, 600.0, 10.0));
      this.v = this.addSetting(new com.larpclient.module.z("Bounce", "Bob height in percent", 100.0, 0.0, 300.0, 10.0));
      this.C = this.addSetting(
         new com.larpclient.module.i("Base", "Base plate visibility", "Default", "Default", "Always", "Never")
      );
      this.t = w ? null : new _d();
      J = this;
      this.m.N(() -> this.M.b("Custom"));
      this.n.N(() -> {
         int var1x = mu.a.w;
         boolean var10000x = this.r.b("Vanilla");
         if (var1x == 0) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      if (Module.Z) {
         mu.a.w = ++var1;
      }
   }

   public static sp V() {
      return J;
   }

   public List<com.larpclient.module.p<?>> d() {
      return List.of(this.r, this.f, this.n, this.C);
   }

   public List<com.larpclient.module.p<?>> N() {
      return List.of(this.M, this.m, this.q, this.l);
   }

   public List<com.larpclient.module.p<?>> C() {
      return List.of(this.c, this.v);
   }

   public boolean X() {
      int var1 = mu.a.w;
      sp var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.r.b("Vanilla");
      return var1 != 0 ? var2 : !var2;
   }

   public float w() {
      int var1 = mu.a.w;
      Object var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return 1.0F;
         }

         var10000 = this.f.getValue();
      }

      return ((Double)var10000).floatValue() / 100.0F;
   }

   public float p() {
      int var1 = mu.a.w;
      Object var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return 1.0F;
         }

         var10000 = this.c.getValue();
      }

      return ((Double)var10000).floatValue() / 100.0F;
   }

   public float y() {
      int var1 = mu.a.w;
      Object var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return 1.0F;
         }

         var10000 = this.v.getValue();
      }

      return ((Double)var10000).floatValue() / 100.0F;
   }

   public boolean S() {
      int var1 = mu.a.w;
      Object var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.l.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 != 0 ? var2 : var2;
   }

   public boolean A() {
      int var1 = mu.a.w;
      double var2;
      int var10000 = (var2 = this.q.getValue() - 100.0) == 0.0 ? 0 : (var2 < 0.0 ? -1 : 1);
      if (var1 == 0) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      return (boolean)(var10000 != 0);
   }

   public boolean F() {
      int var1 = mu.a.w;
      sp var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.M.b("Original");
      if (var1 != 0) {
         return var2;
      }

      if (!var2) {
         return true;
      }

      boolean var3 = this.A();
      if (var1 != 0) {
         return var3;
      }

      if (var3) {
         return true;
      }

      boolean var4 = this.l.getValue();
      return var1 != 0 ? var4 : var4;
   }

   public Boolean f() {
      int var1 = mu.a.w;
      sp var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return null;
         }

         var10000 = this;
      }

      com.larpclient.module.i var2 = var10000.C;
      if (var1 == 0) {
         if (var10000.C.b("Default")) {
            return null;
         }

         var2 = this.C;
      }

      return var2.b("Always");
   }

   public int o(int var1) {

      int var2;
      double var3;
      int var8;
      var3 = pt.S();
      var8 = mu.a.w;
      String var6 = this.M.getValue();
      var2 = var8;
      byte var7 = -1;
      var8 = var6.hashCode();
      label47:
      if (var2 == 0) {
         switch (var8) {
            case 2029746065:
               var8 = (var6.equals("Custom") ? 1 : 0);
               if (var2 != 0) {
                  break label47;
               }

               if (var8 == 0) {
                  break;
               }

               var7 = 0;
               if (var2 == 0) {
                  break;
               }
            case 1443687921:
               var8 = (var6.equals("Original") ? 1 : 0);
               if (var2 != 0) {
                  break label47;
               }

               if (var8 == 0) {
                  break;
               }

               var7 = 1;
               if (var2 == 0) {
                  break;
               }
            case -1656737386:
               var8 = (var6.equals("Rainbow") ? 1 : 0);
               if (var2 != 0) {
                  break label47;
               }

               if (var8 != 0) {
                  var7 = 2;
               }
         }

         var8 = var7;
      }

      label28: {
         if (var2 == 0) {
            switch (var8) {
               case 0:
                  var8 = this.m.getValue();
                  break label28;
               case 1:
                  var8 = -1;
                  break label28;
               case 2:
                  var8 = gb.C((float)((var3 * 0.12 + var1 * 0.13) % 1.0), 0.7F, 1.0F);
                  break label28;
               default:
                  var8 = mk.W;
            }
         }

         var8 = gb.o(var8, mk.x, 0.5 + 0.5 * Math.sin(var3 + var1 * 0.1));
      }

      int var5 = var8;
      return gb.n(var5, this.q.getValue() / 100.0);
   }

   @Override
   public void onEnable() {
      gw.a("CrystalChams", "Native crystal appearance activated: {}", this.r.getValue());
   }

   @Override
   public void onDisable() {
      this.F$V();
   }

   public void F$V() {
      int var10000 = mu.a.w;
      com.larpclient.loader.o var2 = this.A$comlarpclientloadero();
      int var1 = var10000;
      com.larpclient.loader.o var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   public boolean o(Object var1) {
      int var2 = mu.a.w;
      boolean var10000 = r2.B();
      if (var2 == 0) {
         if (var10000) {
            var10000 = this.X();
            if (var2 != 0) {
               return var10000;
            }

            if (var10000) {
               var10000 = var1 instanceof hi;
               if (var2 != 0) {
                  return var10000;
               }

               if (var10000) {
                  hi var3 = (hi)var1;
                  if (var2 == 0) {
                     com.larpclient.loader.o var4 = this.A$comlarpclientloadero();
                     com.larpclient.loader.o var5 = var4;
                     if (var2 == 0) {
                        if (var4 == null) {
                           return false;
                        }

                        var5 = var4;
                     }

                     var10000 = var5.replaces(var3.larpCrystalId());
                     if (var2 != 0) {
                        return var10000;
                     }

                     if (var10000) {
                        return true;
                     }

                     return false;
                  }
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public void B(float var1) {
      int var2 = mu.a.w;
      sp var10000 = this;
      if (var2 == 0) {
         label28:
         if (this.X()) {
            var10000 = this;
            if (var2 == 0) {
               if (!this.isInGame()) {
                  break label28;
               }

               var10000 = this;
            }

            com.larpclient.loader.o var3 = var10000.h();
            if (var2 == 0) {
               if (var3 == null) {
                  return;
               }

               var3.prepare(
                  new com.larpclient.loader.o.m(
                     this.r.getValue(),
                     this.M.b("Original"),
                     this.q.getValue(),
                     this.w(),
                     this.n.getValue(),
                     this.l.getValue(),
                     this.y(),
                     this.p(),
                     this.f()
                  ),
                  this::o,
                  var1
               );
            }

            return;
         }

         var10000 = this;
      }

      var10000.F$V();
   }

   public boolean H() {
      int var10000 = mu.a.w;
      com.larpclient.loader.o var2 = this.A$comlarpclientloadero();
      int var1 = var10000;
      com.larpclient.loader.o var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.glowing();
      return var1 != 0 ? var4 : var4;
   }

   public void V(sd var1, boolean var2) {
      int var10000 = mu.a.w;
      com.larpclient.loader.o var4 = this.A$comlarpclientloadero();
      int var3 = var10000;
      com.larpclient.loader.o var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.render(var1, var2);
   }

   private com.larpclient.loader.o h() {
      int var1 = mu.a.w;
      com.larpclient.loader.o var2;
      if (w) {
         var2 = R;
         if (var1 == 0) {
            if (R == null) {
               return null;
            }

            var2 = R.get();
         }

         var2 = var2;
      } else {
         var2 = this.t;
      }

      return var2;
   }

   private com.larpclient.loader.o A$comlarpclientloadero() {
      int var1 = mu.a.w;
      com.larpclient.loader.o var2;
      if (w) {
         var2 = h;
         if (var1 == 0) {
            if (h == null) {
               return null;
            }

            var2 = h.get();
         }

         var2 = var2;
      } else {
         var2 = this.t;
      }

      return var2;
   }

   public static void v(Supplier<com.larpclient.loader.o> var0, Supplier<com.larpclient.loader.o> var1) {
      if (!w) {
         throw new IllegalStateException("The streamed Crystal Chams host requires its bootstrap marker");
      }

      R = Objects.requireNonNull(var0);
      h = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
