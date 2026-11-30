package com.larpclient.module;

import com.larpclient.bn;
import com.larpclient.gw;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.dimension.DimensionType.Skybox;

public final class xb extends Module {
   private static xb i;
   public final z o = this.A("Start Distance", "Clear range before fog begins, in blocks", 0.0, 0.0, 256.0, 4.0);
   public final z h = this.A("End Distance", "Distance where fog reaches full density, in blocks", 48.0, 16.0, 1024.0, 8.0);
   public final z F = this.A("Height", "Fog thins above sea level over this many blocks", 256.0, 8.0, 256.0, 4.0);
   public final z n = this.A("Sun Glow", "Warm light scattered through the fog toward the sun", 0.45, 0.0, 1.0, 0.05);
   public final i V = this.addSetting(new i("Color", "Sky follows the native and sky module fog color", "Sky", "Sky", "Custom"));
   public final f I = this.addSetting(new f("Custom Color", "Fog color when Color is Custom", -4601895));
   public final z j = this.A("Sky Height", "Degrees above the horizon the fog covers the sky; zero keeps the sky clear", 30.0, 0.0, 30.0, 1.0);
   public final com.larpclient.module.q K = this.addSetting(new com.larpclient.module.q("Clear Sky", "Keep vanilla fog from climbing high up the sky", true));
   public final com.larpclient.module.q S = this.addSetting(new com.larpclient.module.q("Fade Underground", "Fade the fog where the camera cannot see the sky", true));
   public final i M = this.addSetting(new i("Dimension Filter", "Choose where the fog appears", "Overworld", "Overworld", "All"));
   public static final float O = 512.0F;
   public static final float p = 1.0F;
   private double f = 1.0;
   private double u = 1.0;
   private int B;
   private static  String[] a;
   private static  String[] b;

   private z A(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new z(var1, var2, var3, var5, var7, var9));
   }

   public xb() {
      super("Fog", "Adds soft fog in the distance without covering the sky", Category.VISUALS, -1);
      i = this;
      this.I.N(() -> this.V.b("Custom"));
   }

   public static xb g() {
      return i;
   }

   public List<p<?>> r() {
      return List.of(this.o, this.h);
   }

   public List<p<?>> E() {
      return List.of(this.F, this.n, this.V, this.I);
   }

   public List<p<?>> A() {
      return List.of(this.j, this.K);
   }

   public List<p<?>> G() {
      return List.of(this.S, this.M);
   }

   public boolean w() {
      boolean var1 = wm.h;
      boolean var10000 = this.isRuntimeActive();
      if (!var1) {
         label31:
         if (var10000) {
            Minecraft var2 = mc;
            if (!var1) {
               if (mc == null) {
                  break label31;
               }

               var2 = mc;
            }

            if (var2.level != null) {
               var10000 = this.M.b("All");
               if (!var1) {
                  var10000 = var10000 || mc.level.dimensionType().skybox() == Skybox.OVERWORLD;
               }

               return var10000;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean j() {
      boolean var0;
      xb var1;
      label34: {
         var0 = wm.h;
         Object var10000 = i;
         if (!var0) {
            if (i == null) {
               return false;
            }

            var1 = i;
            if (var0) {
               break label34;
            }

            var10000 = i.K.getValue();
         }

         if (!(Boolean)var10000) {
            return false;
         }

         var1 = i;
      }

      boolean var2 = var1.w();
      return var0 ? var2 : var2;
   }

   public float f() {
      return (float)Math.max(this.h.getValue(), this.o.getValue() + 8.0);
   }

   public float v(float var1) {
      return (float)(this.u + (this.f - this.u) * Math.clamp(var1, 0.0F, 1.0F));
   }

   @Override
   public void onTick() {
      double var6 = 0;
      int var10000 = (com.larpclient.DecompiledValues.integer(wm.h));
      this.u = this.f;
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      if (this.isInGame()) {
         double var2 = 1.0;
         if (!var1) {
            if (this.S.getValue()) {
               label35: {
                  BlockPos var4 = BlockPos.containing(mc.gameRenderer.mainCamera().position());
                  Minecraft var5 = mc;
                  if (!var1) {
                     if (!mc.level.hasChunkAt(var4)) {
                        var6 = this.f;
                        break label35;
                     }

                     var5 = mc;
                  }

                  var6 = Math.clamp((var5.level.getBrightness(LightLayer.SKY, var4) - 3) / 7.0, 0.0, 1.0);
               }

               var2 = var6;
            }

            this.f = this.f + Math.clamp(var2 - this.f, -0.04, 0.04);
         }

         var10000 = this.B++;
         if (!var1) {
            if (var10000 % 100 != 0) {
               return;
            }

            double var8;
            var10000 = (var8 = Math.abs(var2 - this.f) - 0.5) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
         }

         if (var10000 > 0) {
            gw.a("Fog", "Underground fade toward {}", var2);
         }
      }
   }

   @Override
   public void onEnable() {
      this.f = this.u = 1.0;
      this.B = 0;
      gw.C(b(-28250, 24675), "Enabled; start={}; end={}; height={}; sky height={} degrees; clear sky={}", this.o.getValue(), this.f(), this.F.getValue(), this.j.getValue(), this.K.getValue());
   }

   @Override
   public void onDisable() {
      bn.q$V();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
