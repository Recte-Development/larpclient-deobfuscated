package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.sd;
import com.larpclient.loader.uj;
import com.larpclient.loader.features.q8.ja;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;

public final class we extends Module {
   private static  boolean b;
   private static Supplier<uj> u;
   private static Supplier<uj> p;
   private static we y;
   private final z H = this.addSetting(new z("Transition", "Time to glide to another block, in milliseconds; 0 is instant", 240.0, 0.0, 300.0, 10.0));
   private final i e = this.addSetting(new i("Color Mode", "Use your interface accent or a custom color", "Theme", "Theme", "Custom"));
   private final f m = this.addSetting(new f("Color", "Custom highlight color", -1381654));
   private final z i = this.addSetting(C("Outline Opacity", "Outline visibility", 0.85, 0.1, 1.0, 0.05));
   private final z W = this.addSetting(new z("Outline Thickness", "Stroke width in blocks", 0.015, 0.005, 0.05, 0.005) {
      private static  String d;

      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, d, this.getValue());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final com.larpclient.module.q c = this.addSetting(new com.larpclient.module.q("Fill", "Subtle tint over the selected shape", true));
   private final z o = this.addSetting(C("Fill Opacity", "Keep the block texture visible", 0.15, 0.01, 0.3, 0.01));
   private final z B = this.addSetting(C("Glow", "Soft edge halo and shared quality-controlled bloom", 1.5, 0.0, 1.5, 0.05));
   private final uj.x G = new uj.x(this.H, this.e, this.m, this.i, this.W, this.c, this.o, this.B);
   private final uj r;
   private static  String[] a;
   private static  String[] d;

   public we() {
      super("Block Overlay", "Highlight the block you aim at", Category.VISUALS, -1);
      this.r = b ? null : new ja();
      y = this;
      this.m.N(() -> this.e.b("Custom"));
      this.o.N(this.c::getValue);
   }

   private static z C(String var0, String var1, double var2, double var4, double var6, double var8) {
      return new z(var0, var1, var2, var4, var6, var8) {
         @Override
         public String getValueAsString() {
            return this.getEditValueAsString() + "%";
         }

         @Override
         public String getEditValueAsString() {
            return Long.toString(Math.round(this.getValue() * 100.0));
         }

         @Override
         public void setFromEditString(String var1) {
            this.Q(Double.parseDouble(var1) / 100.0);
         }
      };
   }

   public static we p() {
      return y;
   }

   public List<p<?>> F() {
      return List.of(this.e, this.m, this.i, this.W, this.c, this.o, this.B);
   }

   public List<p<?>> v() {
      return List.of(this.H);
   }

   @Override
   public void onEnable() {
      this.c();
      gw.C(b(-18513, -18586), "Selection overlay enabled; cached native shapes, interruptible {} ms transition, shared glow", this.H.getValue());
   }

   @Override
   public void onDisable() {
      this.c();
   }

   public void c() {
      boolean var10000 = wm.h;
      uj var2 = this.F$uj();
      boolean var1 = var10000;
      uj var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   public void W(LevelExtractionContext var1, HitResult var2) {
      boolean var3;
      boolean var8;
      label62: {
         var8 = wm.h;
         Minecraft var4 = getMc();
         var3 = var8;
         label61:
         if (this.isRuntimeActive()) {
            Minecraft var7 = var4;
            if (!var3) {
               if (var4.gui.screen() != null) {
                  break label61;
               }

               var7 = var4;
            }

            label66: {
               if (!var3) {
                  if (var7.gameRenderer.gameRenderState().guiRenderState.isHudHidden) {
                     break label61;
                  }

                  var7 = var4;
                  if (var3) {
                     break label66;
                  }
               }

               if (!var7.isWindowActive()) {
                  break label61;
               }

               var7 = var4;
            }

            if (!var3) {
               if (var7.player == null) {
                  break label61;
               }

               var7 = var4;
            }

            var8 = var7.player.isAlive();
            if (var3) {
               break label62;
            }

            if (var8) {
               var8 = true;
               break label62;
            }
         }

         var8 = false;
      }

      boolean var5 = var8;
      uj var6 = var5 ? this.A() : this.F();
      uj var9 = var6;
      if (!var3) {
         if (var6 == null) {
            return;
         }

         var9 = var6;
      }

      var9.extract(this.G, var1, var2, var5);
   }

   public boolean V(BlockPos var1, LevelRenderState var2) {
      boolean var3 = wm.h;
      we var10000 = this;
      if (!var3) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      uj var4 = var10000.A();
      uj var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      boolean var6 = var5.replaces(var1, var2);
      return var3 ? var6 : var6;
   }

   public boolean L(LevelRenderState var1) {
      boolean var2 = wm.h;
      we var10000 = this;
      if (!var2) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      uj var3 = var10000.A();
      uj var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.glowing(var1);
      return var2 ? var5 : var5;
   }

   public void Y(sd var1, boolean var2, LevelRenderState var3) {
      boolean var4 = wm.h;
      we var10000 = this;
      if (!var4) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      uj var5 = var10000.A();
      uj var6 = var5;
      if (!var4) {
         if (var5 == null) {
            return;
         }

         var6 = var5;
      }

      var6.render(var1, var2, var3);
   }

   private uj A() {
      boolean var1 = wm.h;
      uj var2;
      if (b) {
         var2 = u;
         if (!var1) {
            if (u == null) {
               return null;
            }

            var2 = u.get();
         }

         var2 = var2;
      } else {
         var2 = this.r;
      }

      return var2;
   }

   private uj F$uj() {
      boolean var1 = wm.h;
      uj var2;
      if (b) {
         var2 = p;
         if (!var1) {
            if (p == null) {
               return null;
            }

            var2 = p.get();
         }

         var2 = var2;
      } else {
         var2 = this.r;
      }

      return var2;
   }

   public static void j(Supplier<uj> var0, Supplier<uj> var1) {
      if (!b) {
         throw new IllegalStateException("The streamed Block Overlay host requires its bootstrap marker");
      }

      u = Objects.requireNonNull(var0);
      p = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
