package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.nu;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;

public final class vh extends Module {
   private static vh J;
   private static  boolean t;
   private static Supplier<nu> V;
   private final z i = this.addSetting(new z("Speed", "Model spin speed in degrees per second", 360.0, 15.0, 1440.0, 15.0));
   private final i k = this.addSetting(new i("Direction", "Model spin direction", "Clockwise", "Clockwise", "Counterclockwise"));
   private nu P;
   private nu R;
   private static  String[] a;
   private static  String[] b;

   public vh() {
      super("Spin Bot", "Spins your player model on your screen only. Where you actually face and move doesn't change", Category.COMBAT, -1);
      J = this;
   }

   public static vh m() {
      return J;
   }

   @Override
   public void onEnable() {
      boolean var10000 = v4.d;
      getMc();
      boolean var1 = var10000;
      vh var2 = this;
      if (!var1) {
         this.R = this.w();
         if (this.R != null) {
            this.R.start(this.G());
         }

         var2 = this;
      }

      gw.C(var2.getName(), "Enabled: client-side model spin at {} degrees/s, {}", this.i.getValue(), this.k.getValue());
   }

   @Override
   public void onDisable() {
      this.R = null;
      gw.a(this.getName(), "Disabled: native model facing restored");
   }

   @Override
   public void onTick() {
      boolean var10000 = v4.d;
      nu var2 = this.w();
      boolean var1 = var10000;
      nu var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3 != this.R) {
            this.R = var2;
            var2.start(this.G());
         }

         var3 = var2;
      }

      var3.tick(this.i.getValue().floatValue(), this.k.b("Clockwise"));
   }

   private float G() {
      boolean var1 = v4.d;
      Minecraft var10000 = mc;
      if (!var1) {
         if (mc.player == null) {
            return 0.0F;
         }

         var10000 = mc;
      }

      return var10000.player.yBodyRot;
   }

   public float Q(float var1, float var2) {
      boolean var10000 = v4.d;
      nu var4 = this.i();
      boolean var3 = var10000;
      nu var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return var1;
         }

         var5 = var4;
      }

      return var5.bodyYaw(var2);
   }

   public float f(float var1) {
      return this.i() == null ? var1 : 0.0F;
   }

   private nu i() {
      boolean var1 = v4.d;
      if (this.isRuntimeActive()) {
         Minecraft var10000 = mc;
         if (!var1) {
            if (mc == null) {
               return null;
            }

            var10000 = mc;
         }

         if (!var1) {
            if (var10000.player == null) {
               return null;
            }

            var10000 = mc;
         }

         if (!var1) {
            if (var10000.options == null) {
               return null;
            }

            var10000 = mc;
         }

         if (!var1) {
            if (var10000.options.getCameraType().isFirstPerson()) {
               return null;
            }

            var10000 = mc;
         }

         label49: {
            Screen var2 = var10000.gui.screen();
            Screen var4 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label49;
               }

               var4 = var2;
            }

            if (!(var4 instanceof ChatScreen)) {
               return null;
            }
         }

         nu var3 = this.w();
         nu var5 = var3;
         if (!var1) {
            if (var3 == null) {
               return null;
            }

            var5 = var3;
         }

         if (var1) {
            return var5;
         } else {
            return var5 == this.R ? var3 : null;
         }
      } else {
         return null;
      }
   }

   private nu w() {
      boolean var1 = v4.d;
      if (!t) {
         vh var3 = this;
         if (!var1) {
            if (this.P == null) {
               this.P = new com.larpclient.loader.features.q2.x();
            }

            var3 = this;
         }

         return var3.P;
      } else {
         Object var10000 = V;
         if (!var1) {
            if (V == null) {
               return null;
            }

            var10000 = V.get();
         }

         return (nu)var10000;
      }
   }

   public static void v(Supplier<nu> var0) {
      if (!t) {
         throw new IllegalStateException("The streamed Spin Bot host requires its bootstrap marker");
      }

      V = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
