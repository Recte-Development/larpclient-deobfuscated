package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pb;
import com.larpclient.loader.f4;
import com.larpclient.loader.features.q8.jm;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;

public final class x9 extends Module {
   public static final int K = -14935272;
   public static final int F = -10178636;
   private static  boolean U;
   private static Supplier<f4> g;
   private static x9 f;
   public final com.larpclient.module.q d;
   public final com.larpclient.module.q x;
   public final com.larpclient.module.q q;
   public final com.larpclient.module.q T;
   public final com.larpclient.module.q V;
   public final i Y;
   public final z J;
   public final z w;
   public final f I;
   public final f y;
   public final z D;
   private pb O;
   private final f4 l;
   private static  String[] a;
   private static  String[] b;

   public x9() {
      boolean var10000 = wm.h;
      super("Headless Korblox", "Makes you headless and swaps a leg for the Korblox bone leg, like the Roblox combo", Category.VISUALS, -1);
      this.d = this.addSetting(new com.larpclient.module.q("Self", "Wear it on your own player", true));
      boolean var1 = var10000;
      this.x = this.addSetting(new com.larpclient.module.q("Other Players", "Local preview on nearby players; only you see it", false));
      this.q = this.addSetting(new com.larpclient.module.q("Headless", "Hide the head and hat layer like Roblox's Headless Horseman", true));
      this.T = this.addSetting(new com.larpclient.module.q("Hide Helmets", "Also hide helmets, carved pumpkins and skulls so no head shows; off lets them float like Roblox hats", true));
      this.V = this.addSetting(new com.larpclient.module.q("Korblox", "Swap a leg for the Korblox Deathspeaker bone spike", true));
      this.Y = this.addSetting(new i("Leg", "Which leg becomes the bone spike; Roblox's is the right", "Right", "Right", "Left", "Both"));
      this.J = this.addSetting(new z("Length", "Spike length; 1 matches the Roblox leg, the longest reaches the foot", 1.0, 0.6, Math.floor(56.92307949066162) / 20.0, 0.05));
      this.w = this.addSetting(new z("Thickness", "Spike and hip knob width", 1.0, 0.6, 1.5, 0.05));
      this.I = this.addSetting(new f("Hip Color", "Color at the hip knob", -14935272));
      this.y = this.addSetting(new f("Tip Color", "Color the bone fades to at its point", -10178636));
      this.D = this.addSetting(new z("Tip Glow", "How brightly the point glows in the dark", 0.3, 0.0, 1.0, 0.05));
      this.l = U ? null : new jm();
      f = this;
      this.T.N(this.q::getValue);
      p[] var2 = new p[]{this.Y, this.J, this.w, this.I, this.y, this.D};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var6 = var2[var4];
            if (var1) {
               break;
            }

            p var5 = var6;
            var5.N(this.V::getValue);
            var4++;
            if (!var1) {
               continue;
            }
         }

         this.q.h(var0 -> gw.C("Headless", "Headless={}", var0));
         this.T.h(var0 -> gw.C("Headless", "Hide Helmets={}", var0));
         this.V.h(var0 -> gw.C("Korblox", "Korblox={}", var0));
         break;
      }
   }

   public static x9 T() {
      return f;
   }

   @Override
   public void onEnable() {
      gw.C("Headless", "Enabled; headless={}, hideHelmets={}, korblox={}, leg={}, self={}, others={}", this.q.getValue(), this.T.getValue(), this.V.getValue(), this.Y.getValue(), this.d.getValue(), this.x.getValue());
   }

   public int h(Avatar var1) {
      boolean var2 = wm.h;
      byte var10000 = (byte)(this.isRuntimeActive() ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            var10000 = this.q.getValue();
            if (var2) {
               return var10000;
            }

            label31:
            if (var10000 != 0) {
               Object var3 = this;
               if (!var2) {
                  if (!this.x(var1)) {
                     break label31;
                  }

                  var3 = this.T.getValue();
               }

               byte var4 = (Boolean)var3;
               if (!var2) {
                  var4 = (byte)(var4 != 0 ? 2 : 1);
               }

               return var4;
            }
         }

         var10000 = 0;
      }

      return var10000;
   }

   public pb F(Avatar var1) {
      boolean var2;
      x9 var3;
      label32: {
         var2 = wm.h;
         Object var10000 = this;
         if (!var2) {
            if (!this.isRuntimeActive()) {
               return null;
            }

            var3 = this;
            if (var2) {
               break label32;
            }

            var10000 = this.V.getValue();
         }

         if (!(Boolean)var10000) {
            return null;
         }

         var3 = this;
      }

      if (!var2) {
         if (!var3.x(var1)) {
            return null;
         }

         var3 = this;
      }

      return var3.a();
   }

   public boolean P() {

      boolean var1 = wm.h;
      Boolean var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this.d.getValue();
      }

      var10000 = var10000;
      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = this.q.getValue();
      }

      boolean var3 = var10000;
      return var1 ? var3 : var3;
   }

   public pb f() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return null;
         }

         if (var1) {
            return !(Boolean)this ? null : this.a();
         }

         var10000 = this.d.getValue();
      }

      if (!(Boolean)var10000) {
         return null;
      } else if (var1) {
         return this.a();
      } else {
         return !this.V.getValue() ? null : this.a();
      }
   }

   private boolean x(Avatar var1) {

      net.minecraft.world.entity.Avatar var7 = null;
      boolean var2;
      Object var5;
      boolean var10000 = wm.h;
      Minecraft var3 = getMc();
      var2 = var10000;
      var5 = var3;
      label45:
      if (!var2) {
         if (var3 != null) {
            var5 = var1;
            if (var2) {
               break label45;
            }

            if (var1 == var3.player) {
               return this.d.getValue();
            }
         }

         var5 = this.x.getValue();
      }

      label49: {
         var10000 = (Boolean)var5;
         if (!var2) {
            if (!var10000) {
               return false;
            }

            var7 = var1;
            if (var2) {
               break label49;
            }

            var10000 = var1 instanceof Player;
         }

         if (!var10000) {
            return false;
         }

         var7 = var1;
      }

      Player var4 = (Player)var7;
      var10000 = var4.isSpectator();
      return var2 ? var10000 : !var10000;
   }

   private pb a() {


      com.larpclient.pb var12 = null;
      boolean var1;
      byte var9;
      label81: {
         var1 = wm.h;
         i var10000 = this.Y;
         String var10001 = "Both";
         if (!var1) {
            if (var10000.b(var10001)) {
               var9 = 3;
               break label81;
            }

            var10000 = this.Y;
            var10001 = "Left";
         }

         var9 = (byte)(var10000.b(var10001) ? 1 : 0);
         if (!var1) {
            var9 = var9 != 0 ? 2 : 1;
         }
      }

      byte var2;
      int var3;
      int var4;
      float var5;
      float var6;
      float var7;
      label84: {
         var2 = (byte)var9;
         var3 = this.I.getValue();
         var4 = this.y.getValue();
         var5 = this.D.getValue().floatValue();
         var6 = this.J.getValue().floatValue();
         var7 = this.w.getValue().floatValue();
         pb var8 = this.O;
         pb var10 = var8;
         if (!var1) {
            if (var8 == null) {
               break label84;
            }

            var10 = var8;
         }

         var9 = var10.legs();
         if (!var1) {
            if (var9 != var2) {
               break label84;
            }

            var9 = var8.hip();
         }

         label85: {
            if (!var1) {
               if (var9 != var3) {
                  break label84;
               }

               var12 = var8;
               if (var1) {
                  break label85;
               }

               var9 = var8.tip();
            }

            if (var9 != var4) {
               break label84;
            }

            var12 = var8;
         }

         float var13 = var12.glow();
         float var15 = var5;
         if (!var1) {
            if (var13 != var5) {
               break label84;
            }

            var13 = var8.length();
            var15 = var6;
         }

         if (!var1) {
            if (var13 != var15) {
               break label84;
            }

            if (var1) {
               return var8;
            }

            var13 = var8.thickness();
            var15 = var7;
         }

         if (var13 == var15) {
            return var8;
         }
      }

      pb var16;
      this.O = var16 = new pb(var2, var3, var4, var5, var6, var7);
      return var16;
   }

   public static boolean a$Z() {
      boolean var0;
      f4 var2;
      label33: {
         var0 = wm.h;
         x9 var10000 = f;
         if (!var0) {
            if (f == null) {
               var2 = null;
               break label33;
            }

            var10000 = f;
         }

         var2 = var10000.E();
      }

      f4 var1 = var2;
      var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var4 = var2.prepare();
      return var0 ? var4 : var4;
   }

   public static void D(PoseStack var0, OrderedSubmitNodeCollector var1, ModelPart var2, pb var3, int var4, int var5, boolean var6) {
      boolean var7;
      f4 var9;
      label24: {
         var7 = wm.h;
         x9 var10000 = f;
         if (!var7) {
            if (f == null) {
               var9 = null;
               break label24;
            }

            var10000 = f;
         }

         var9 = var10000.E();
      }

      f4 var8 = var9;
      var9 = var8;
      if (!var7) {
         if (var8 == null) {
            return;
         }

         var9 = var8;
      }

      var9.submit(var0, var1, var2, var3, var4, var5, var6);
   }

   private f4 E() {
      boolean var1 = wm.h;
      f4 var2;
      if (U) {
         var2 = g;
         if (!var1) {
            if (g == null) {
               return null;
            }

            var2 = g.get();
         }

         var2 = var2;
      } else {
         var2 = this.l;
      }

      return var2;
   }

   public static void m(Supplier<f4> var0) {
      if (!U) {
         throw new IllegalStateException("The streamed Headless Korblox host requires its bootstrap marker");
      }

      g = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
