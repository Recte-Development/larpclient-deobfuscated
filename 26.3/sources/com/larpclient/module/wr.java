package com.larpclient.module;

import com.google.gson.JsonObject;
import com.larpclient.gw;
import com.larpclient.qi;
import com.larpclient.loader.mo;
import com.larpclient.loader.features.q8.br;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.HumanoidArm;

public class wr extends Module {
   private static  boolean G;
   private static Supplier<mo> g;
   private static Supplier<mo> X;
   private final i T = this.addSetting(new i("Swing", "Swing preset", "Module 6", mo.N) {
      private static  String c;

      @Override
      public String getDisplayName() {
         return c;
      }

      @Override
      public void setValue(String var1) {
         super.setValue(wr.F(var1));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final com.larpclient.module.q l = this.B("Only with aura", "Use swing presets while Kill Aura has a target", false);
   private final z V = this.A("Legacy Strength", "Classic preset strength", 20.0, 20.0, 75.0, 0.1);
   private final z x = this.A("Swing Strength", "Preset movement strength", 8.0, 1.0, 10.0, 0.1);
   private final z s = this.A("Angle", "Module 2 and Module 4 angle", 100.0, 0.0, 360.0, 1.0);
   private final z I = this.A("Turn", "Shift and Break turn", 0.0, -90.0, 90.0, 0.5);
   private final z D = this.A("Down Strength", "Additional downward swing movement", 0.0, 0.0, 1.0, 0.05);
   private final z Q = this.A("Distance", "Preset depth", 0.25, 0.0, 0.8, 0.01);
   private final com.larpclient.module.q J = this.B("Smooth Motion", "Ease swing progress", true);
   private final z j = this.A("Smooth Amount", "Blend cubic easing", 0.65, 0.0, 1.0, 0.05);
   private final z v = this.A("Motion Curve", "Progress curve exponent", 1.0, 0.45, 2.5, 0.05);
   private final com.larpclient.module.q f = this.B("Item 360", "Continuously rotate held items", false);
   private final i E = this.addSetting(new i("Spin Axis", "Continuous spin axis", "X", "X", "Y", "Z"));
   private final z t = this.A("Spin Speed", "Continuous spin speed", 3.6, 0.2, 12.0, 0.1);
   private final com.larpclient.module.q p = this.B("Slow", "Override local hand swing duration", false);
   private final z o = this.A("Speed", "Swing duration in ticks", 12.0, 1.0, 50.0, 1.0);
   private final mo B;
   private static wr A;
   private static  String[] a;
   private static  String[] b;

   public wr() {
      super("Animations", "Change your swing animation and make held items spin", Category.VISUALS, -1);
      this.B = G ? null : new br();
      A = this;
      this.V.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.T.b("Mode 2");
         if (!var1) {
            if (!var10000) {
               var10000 = this.T.b("Mode 3");
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = this.T.b("Mode 4");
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
      });
      this.x.N(() -> {
         boolean var1;
         int var4;
         boolean var10000 = wm.h;
         String var2 = this.T.getValue();
         var1 = var10000;
         byte var3 = -1;
         var4 = var2.hashCode();
         label115:
         if (!var1) {
            switch (var4) {
               case -539614307:
                  var4 = (var2.equals("Module 1") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 0;
                  if (!var1) {
                     break;
                  }
               case -539614306:
                  var4 = (var2.equals("Module 2") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 1;
                  if (!var1) {
                     break;
                  }
               case -539614305:
                  var4 = (var2.equals("Module 3") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 2;
                  if (!var1) {
                     break;
                  }
               case -539614304:
                  var4 = (var2.equals("Module 4") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 3;
                  if (!var1) {
                     break;
                  }
               case -539614302:
                  var4 = (var2.equals("Module 6") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 4;
                  if (!var1) {
                     break;
                  }
               case -539614301:
                  var4 = (var2.equals("Module 7") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 5;
                  if (!var1) {
                     break;
                  }
               case 79854690:
                  var4 = (var2.equals("Shift") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 6;
                  if (!var1) {
                     break;
                  }
               case 64448735:
                  var4 = (var2.equals("Break") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 7;
                  if (!var1) {
                     break;
                  }
               case 73782147:
                  var4 = (var2.equals("Lunge") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 8;
                  if (!var1) {
                     break;
                  }
               case 80089017:
                  var4 = (var2.equals("Spear") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 9;
                  if (!var1) {
                     break;
                  }
               case 71456702:
                  var4 = (var2.equals("Jelly") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 10;
                  if (!var1) {
                     break;
                  }
               case 79847142:
                  var4 = (var2.equals("Shake") ? 1 : 0);
                  if (var1) {
                     break label115;
                  }

                  if (var4 != 0) {
                     var3 = 11;
                  }
            }

            var4 = var3;
         }

         if (!var1) {
            switch (var4) {
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 10:
               case 11:
                  var4 = 1;
                  break;
               default:
                  var4 = 0;
            }
         }

         return (boolean)(var4 != 0);
      });
      this.D.N(() -> {
         boolean var1;
         int var10000;
         String var2 = this.T.getValue();
         byte var3 = -1;
         var1 = wm.h;
         var10000 = var2.hashCode();
         label67:
         if (!var1) {
            switch (var10000) {
               case -1984934636:
                  var10000 = (var2.equals("Mode 1") ? 1 : 0);
                  if (var1) {
                     break label67;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 0;
                  if (!var1) {
                     break;
                  }
               case -1984934635:
                  var10000 = (var2.equals("Mode 2") ? 1 : 0);
                  if (var1) {
                     break label67;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 1;
                  if (!var1) {
                     break;
                  }
               case -1984934634:
                  var10000 = (var2.equals("Mode 3") ? 1 : 0);
                  if (var1) {
                     break label67;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 2;
                  if (!var1) {
                     break;
                  }
               case -1984934633:
                  var10000 = (var2.equals("Mode 4") ? 1 : 0);
                  if (var1) {
                     break label67;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 3;
                  if (!var1) {
                     break;
                  }
               case -1984934632:
                  var10000 = (var2.equals("Mode 5") ? 1 : 0);
                  if (var1) {
                     break label67;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 4;
                  if (!var1) {
                     break;
                  }
               case -539614300:
                  var10000 = (var2.equals("Module 8") ? 1 : 0);
                  if (var1) {
                     break label67;
                  }

                  if (var10000 != 0) {
                     var3 = 5;
                  }
            }

            var10000 = var3;
         }

         if (!var1) {
            switch (var10000) {
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
                  var10000 = 0;
                  break;
               default:
                  var10000 = 1;
            }
         }

         return (boolean)(var10000 != 0);
      });
      this.Q.N(() -> {
         boolean var1;
         int var4;
         boolean var10000 = wm.h;
         String var2 = this.T.getValue();
         var1 = var10000;
         byte var3 = -1;
         var4 = var2.hashCode();
         label107:
         if (!var1) {
            switch (var4) {
               case -539614306:
                  var4 = (var2.equals("Module 2") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 0;
                  if (!var1) {
                     break;
                  }
               case -539614304:
                  var4 = (var2.equals("Module 4") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 1;
                  if (!var1) {
                     break;
                  }
               case 79966414:
                  var4 = (var2.equals("Slant") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 2;
                  if (!var1) {
                     break;
                  }
               case 1562406440:
                  var4 = (var2.equals("Triangle") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 3;
                  if (!var1) {
                     break;
                  }
               case 79854690:
                  var4 = (var2.equals("Shift") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 4;
                  if (!var1) {
                     break;
                  }
               case 64448735:
                  var4 = (var2.equals("Break") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 5;
                  if (!var1) {
                     break;
                  }
               case 73782147:
                  var4 = (var2.equals("Lunge") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 6;
                  if (!var1) {
                     break;
                  }
               case 80089017:
                  var4 = (var2.equals("Spear") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 7;
                  if (!var1) {
                     break;
                  }
               case 2136258:
                  var4 = (var2.equals("Down") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 8;
                  if (!var1) {
                     break;
                  }
               case 71456702:
                  var4 = (var2.equals("Jelly") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 == 0) {
                     break;
                  }

                  var3 = 9;
                  if (!var1) {
                     break;
                  }
               case 79847142:
                  var4 = (var2.equals("Shake") ? 1 : 0);
                  if (var1) {
                     break label107;
                  }

                  if (var4 != 0) {
                     var3 = 10;
                  }
            }

            var4 = var3;
         }

         if (!var1) {
            switch (var4) {
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 10:
                  var4 = 1;
                  break;
               default:
                  var4 = 0;
            }
         }

         return (boolean)(var4 != 0);
      });
      this.s.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.T.b("Module 2");
         if (!var1) {
            if (!var10000) {
               var10000 = this.T.b("Module 4");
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
      this.I.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.T.b("Shift");
         if (!var1) {
            if (!var10000) {
               var10000 = this.T.b("Break");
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
      this.j.N(this.J::getValue);
      this.E.N(this.f::getValue);
      this.t.N(this.f::getValue);
      this.o.N(this.p::getValue);
      this.T.h(var1 -> {
         boolean var10000 = wm.h;
         mo var3 = this.Y();
         boolean var2 = var10000;
         mo var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.resetCycle();
      });
      this.A("Duration", "Retained legacy value", 1.0, 0.25, 3.0, 0.05).N(() -> false);
      this.A("Strength", "Retained legacy value", 1.0, 0.0, 3.0, 0.05).N(() -> false);
      this.B("Only During Swing", "Retained legacy value", false).N(() -> false);
      this.B("Equip Motion", "Retained legacy value", false).N(() -> false);
      this.B("Animate Offhand", "Retained legacy value", false).N(() -> false);
   }

   private z A(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   private com.larpclient.module.q B(String var1, String var2, boolean var3) {
      return this.addSetting(new com.larpclient.module.q(var1, var2, var3));
   }

   public static wr G() {
      return A;
   }

   public List<p<?>> s() {
      return List.of(this.T, this.l, this.V, this.x, this.s, this.I, this.D, this.Q, this.J, this.p, this.o);
   }

   public List<p<?>> I() {
      return List.of(this.j, this.v, this.f, this.E, this.t);
   }

   @Override
   public String getDisplayName() {
      return "SwingAnimation";
   }

   public String o() {
      return this.T.getValue();
   }

   private boolean T() {
      boolean var10000 = wm.h;
      v6 var2 = v6.t();
      boolean var1 = var10000;
      v6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      return var3.J() != null;
   }

   public boolean T(HumanoidArm var1) {
      boolean var10000 = wm.h;
      LocalPlayer var3 = getMc().player;
      boolean var2 = var10000;
      if (this.isRuntimeActive()) {
         LocalPlayer var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return false;
            }

            var4 = var3;
         }

         if (var4.getMainArm() == var1) {
            return true;
         }
      }

      return false;
   }

   public boolean w(HumanoidArm var1) {
      boolean var2 = wm.h;
      Object var10000 = this;
      if (!var2) {
         if (!this.T(var1)) {
            return false;
         }

         if (var2) {
            return this.d() != null;
         }

         var10000 = this.l.getValue();
      }

      if ((Boolean)var10000) {
         if (var2) {
            return this.d() != null;
         }

         if (!this.T()) {
            return false;
         }
      }

      return this.d() != null;
   }

   public boolean E() {
      return false;
   }

   public boolean A() {
      return this.p.getValue();
   }

   public int C(int var1) {
      boolean var2 = wm.h;
      Object var10000 = this.p;
      if (!var2) {
         if (!this.p.getValue()) {
            return var1;
         }

         var10000 = this.o.getValue();
      }

      return ((Double)var10000).intValue();
   }

   public void g(PoseStack var1, HumanoidArm var2, float var3) {
      boolean var4 = wm.h;
      mo var5 = this.d();
      if (!var4) {
         if (var5 == null) {
            return;
         }

         var5.context(getMc().player, getMc().level);
      }

      var5.swing(
         var1,
         this.T.getValue(),
         var2 == HumanoidArm.LEFT,
         var3,
         new mo.t(
            this.V.getValue().floatValue(),
            this.x.getValue().floatValue(),
            this.s.getValue().floatValue(),
            this.I.getValue().floatValue(),
            this.D.getValue().floatValue(),
            this.Q.getValue().floatValue(),
            this.J.getValue(),
            this.j.getValue().floatValue(),
            this.v.getValue().floatValue()
         )
      );
   }

   public void E(PoseStack var1) {
      boolean var2;
      wr var4;
      label33: {
         var2 = wm.h;
         Object var10000 = this;
         if (!var2) {
            if (!this.isRuntimeActive()) {
               return;
            }

            var4 = this;
            if (var2) {
               break label33;
            }

            var10000 = this.f.getValue();
         }

         if (!(Boolean)var10000) {
            return;
         }

         var4 = this;
      }

      mo var3 = var4.d();
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var3.context(getMc().player, getMc().level);
         var3.spin(var1, this.E.getValue(), this.t.getValue());
      }
   }

   @Override
   public void onEnable() {
      this.z();
      gw.C(b(-8802, -9059), "Activated preset {}", this.T.getValue());
   }

   @Override
   public void onDisable() {
      this.z();
      gw.C(b(-8802, -9059), "Cleared swing cycle and item spin state");
   }

   private void z() {
      boolean var10000 = wm.h;
      mo var2 = this.Y();
      boolean var1 = var10000;
      mo var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   private mo d() {
      boolean var1 = wm.h;
      mo var2;
      if (G) {
         var2 = g;
         if (!var1) {
            if (g == null) {
               return null;
            }

            var2 = g.get();
         }

         var2 = var2;
      } else {
         var2 = this.B;
      }

      return var2;
   }

   private mo Y() {
      boolean var1 = wm.h;
      mo var2;
      if (G) {
         var2 = X;
         if (!var1) {
            if (X == null) {
               return null;
            }

            var2 = X.get();
         }

         var2 = var2;
      } else {
         var2 = this.B;
      }

      return var2;
   }

   public static void c(Supplier<mo> var0, Supplier<mo> var1) {
      if (!G) {
         throw new IllegalStateException("The streamed SwingAnimation host requires its bootstrap marker");
      }

      g = Objects.requireNonNull(var0);
      X = Objects.requireNonNull(var1);
   }

   public static String F(String var0) {
      return qi.M(var0);
   }

   public static void I(JsonObject var0) {
      qi.d(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
