package com.larpclient.module;

import com.larpclient.loader.fe;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;

public final class oo extends Module {
   public static final int g = 80;
   private static  boolean b;
   private static Supplier<fe> t;
   private final f D = this.addSetting(new f(b(-18707, 8776), b(-18715, -1635), -12845218));
   private final f y = this.addSetting(new f(b(-18701, -9355), b(-18705, 10381), -50373));
   private final z n = this.addSetting(new z(b(-18716, -21844), b(-18717, 12322), 0.0, 0.0, 256.0, 8.0));
   private final com.larpclient.module.q F = this.addSetting(new com.larpclient.module.q(b(-18709, -31504), b(-18712, -32684), true));
   private final z e = this.addSetting(new z(b(-18720, -2815), b(-18711, 1765), 2.0, 0.5, 5.0, 0.5));
   private final com.larpclient.module.q m = this.addSetting(new com.larpclient.module.q(b(-18706, 19851), b(-18708, -7010), true));
   private final com.larpclient.module.q h = this.addSetting(new com.larpclient.module.q(b(-18714, -5850), b(-18718, -26142), true));
   private final fe.y x = new fe.y(this.D, this.y, this.n, this.F, this.e, this.m, this.h);
   private static  String[] a;
   private static  String[] c;

   public oo() {
      super(b(-18719, -17024), b(-18713, 8613), Category.RENDER, -1);
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var1 -> this.b());
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.Z);
   }

   public static int t(Entity var0, boolean var1) {
      boolean var2 = wm.h;
      byte var10000 = (byte)(var0 instanceof PrimedTnt ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            PrimedTnt var4 = (PrimedTnt)var0;
            return var4.getFuse();
         }

         var10000 = (byte)(var1 ? 1 : 0);
      }

      if (!var2) {
         if (var10000 != 0) {
            var10000 = (byte)(var0 instanceof MinecartTNT ? 1 : 0);
            if (var2) {
               return var10000;
            }

            if (var10000 != 0) {
               MinecartTNT var3 = (MinecartTNT)var0;
               var10000 = (byte)(var3.isPrimed() ? 1 : 0);
               if (var2) {
                  return var10000;
               }

               if (var10000 != 0) {
                  return var3.getFuse();
               }
            }
         }

         var10000 = -1;
      }

      return var10000;
   }

   public static double I(int var0, float var1) {
      return Math.clamp((var0 - var1) / 80.0F, 0.0F, 1.0F);
   }

   public static String T(int var0, float var1) {
      return String.format(Locale.ROOT, b(-18704, -4037), Math.max(0.0F, var0 - var1) / 20.0);
   }

   private void b() {
      boolean var1 = wm.h;
      oo var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.isInGame()) {
         fe var2 = d();
         fe var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         var3.draw(this.x);
      }
   }

   private static fe d() {
      boolean var0 = wm.h;
      fe var1;
      if (b) {
         var1 = t;
         if (!var0) {
            if (t == null) {
               return null;
            }

            var1 = t.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.q8.c.n;
      }

      return var1;
   }

   public static void g(Supplier<fe> var0) {
      if (!b) {
         throw new IllegalStateException(b(-18703, 19579));
      }

      t = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
