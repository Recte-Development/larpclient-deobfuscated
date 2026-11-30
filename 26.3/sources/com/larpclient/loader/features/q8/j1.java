package com.larpclient.loader.features.q8;

import com.larpclient.m.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.world.phys.Vec3;

public final class j1 {
   public static final int z = 6;
   private final List<j1.j> f = new ArrayList<>();

   public void k(j1.j var1) {
      int var2 = __$h.e;
      List var10000 = this.f;
      if (var2 == 0) {
         if (this.f.size() == 6) {
            this.f.removeFirst();
         }

         var10000 = this.f;
      }

      var10000.add(var1);
   }

   public void Z(double var1) {
      this.f.removeIf(var2 -> {
         int var3 = __$h.e;
         double var4;
         int var10000 = (var4 = var1 - var2.born - var2.duration) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
         if (var3 == 0) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         return (var10000 != 0);
      });
   }

   public void e() {
      this.f.clear();
   }

   public List<j1.j> M() {
      return Collections.unmodifiableList(this.f);
   }

   public static double B(j1.j var0, double var1) {
      double var3 = Math.clamp((var1 - var0.born) / var0.duration, 0.0, 1.0);
      return var0.radius * (1.0 - Math.pow(1.0 - var3, 3.0));
   }

   public static double i(j1.j var0, double var1) {
      double var4 = (var1 - var0.born) / var0.duration;
      int var3 = __$h.e;
      double var10000 = var4;
      if (var3 == 0) {
         if (!(var4 < 0.0)) {
            if (var3 != 0) {
               return var4;
            }

            if (!(var4 >= 1.0)) {
               return i.c.S(var4);
            }
         }

         var10000 = 0.0;
      }

      return var10000;
   }

   public static double C(j1.j var0, double var1, double var3) {
      double var6 = (var3 - var0.born) / var0.duration;
      int var5 = __$h.e;
      double var10000 = var6;
      if (var5 == 0) {
         if (!(var6 < 0.0)) {
            if (var5 != 0) {
               return var6;
            }

            label23:
            if (!(var6 >= 1.0)) {
               var10000 = var1;
               if (var5 == 0) {
                  if (var1 > var0.radius) {
                     break label23;
                  }

                  var10000 = var0.radius * (1.0 - Math.pow(1.0 - var6, 3.0));
               }

               double var8 = var10000;
               double var10 = com.larpclient.m.z(1.0 - Math.abs(var1 - var8) / var0.waveWidth);
               return var10 * i.c.S(var6);
            }
         }

         var10000 = 0.0;
      }

      return var10000;
   }

   public record j(
      Vec3 source,
      double born,
      double radius,
      double duration,
      double waveWidth,
      double thickness,
      int from,
      int to,
      double opacity,
      double glow,
      List<com.larpclient.loader.features.q8.b4.z> edges,
      com.larpclient.loader.features.q8.j1.k style
   ) {
      public j(
         Vec3 var1,
         double var2,
         double var4,
         double var6,
         double var8,
         double var10,
         int var12,
         int var13,
         double var14,
         double var16,
         List<com.larpclient.loader.features.q8.b4.z> var18
      ) {
         this(var1, var2, var4, var6, var8, var10, var12, var13, var14, var16, var18, com.larpclient.loader.features.q8.j1.k.h);
      }
   }

   public enum k { Y, h }
}
