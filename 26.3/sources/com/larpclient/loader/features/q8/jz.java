package com.larpclient.loader.features.q8;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToDoubleFunction;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;

public final class jz {
   public static final int Q = 32;
   public static final double m = 0.01890625;
   private final ArrayDeque<com.larpclient.loader.features.q8.jz.c> C = new ArrayDeque<>();
   private final Quaterniond o = new Quaterniond();
   private final Vector3d N = new Vector3d();
   private final Vector3d l = new Vector3d();
   private String b = "";
   private jz.x A;
   private int M = 16;
   private int E;
   private int r = -1;
   private boolean f;
   private double z;
   private double U;
   private double B = 1.0;
   private double h;
   private double y;
   private double g = 8.0;
   private jz.x S;
   private double t = 8.0;

   public void B() {
      this.f = false;
      this.z = this.U = 0.0;
      this.b = "";
      this.r = -1;
      this.E = 0;
      this.A = null;
      this.S = null;
      this.t = 8.0;
      this.C.clear();
   }

   public void j(int var1) {
      this.M = Math.clamp(var1, 4, 32);
      this.H();
   }

   public void Z(double var1) {
      this.t = Math.clamp(var1, 0.6, 8.0);
   }

   private void H() {
      int var2 = 1 + (this.M - 4) * 3 / 28;
      int var1 = __$h.e;

      while (this.C.size() > var2) {
         this.C.removeLast();
         if (var1 != 0) {
            break;
         }
      }
   }

   public void i(List<String> var1) {
      int var2;
      String var4;
      label25: {
         var2 = __$h.e;
         var4 = var1;
         if (var2 == 0) {
            if (var1.isEmpty()) {
               var4 = "";
               break label25;
            }

            var4 = (String)var1.getFirst();
         }

         var4 = var4;
      }

      int var5;
      label19: {
         String var3 = var4;
         jz var10002 = this;
         if (var2 == 0) {
            if (this.b.equals(var3)) {
               var5 = this.r;
               break label19;
            }

            var10002 = this;
         }

         var5 = var10002.r + 1;
      }

      this.T(var1, var5);
   }

   public void T(List<String> var1, int var2) {
      jz var6 = null;
      int var3;
      String var5;
      label47: {
         var3 = __$h.e;
         var5 = var1;
         if (var3 == 0) {
            if (var1.isEmpty()) {
               var5 = "";
               break label47;
            }

            var5 = (String)var1.getFirst();
         }

         var5 = var5;
      }

      String var4;
      var4 = var5;
      var6 = this;
      label41:
      if (var3 == 0) {
         if (this.b.equals(var4)) {
            var6 = this;
            if (var3 != 0) {
               break label41;
            }

            if (this.r == var2) {
               return;
            }
         }

         var6 = this;
      }

      label34:
      if (var3 == 0) {
         if (var6.A != null) {
            var6 = this;
            if (var3 != 0) {
               break label34;
            }

            if (this.A.opacity >= 0.00392156862745098) {
               this.C.addFirst(new com.larpclient.loader.features.q8.jz.c(this.A));
            }
         }

         this.H();
         this.b = var4;
         this.r = var2;
         this.E++;
         var6 = this;
      }

      var6.B = this.E % 2 == 0 ? -1.0 : 1.0;
      this.h = this.B * 0.1;
      this.y = 0.17 + 0.035 * Math.sin(this.E * 2.399);
      this.g = Math.min(7.5 + 0.6 * Math.sin(this.E * 1.7), this.t);
      this.z = this.U = 0.0;
      this.f = false;
      this.A = null;
   }

   public List<jz.x> K(
      double var1,
      double var3,
      double var5,
      Quaterniondc var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      ToDoubleFunction<String> var18
   ) {
      jz var41 = null;
      int var10000 = __$h.e;
      var16 = Math.clamp(var16, 0.0, 0.1);
      this.N.set(var1, var3, var5);
      ArrayList var20 = new ArrayList(5);
      double var21 = 0.65 + this.M / 32.0 * 0.65;
      int var19 = var10000;
      Iterator var23 = this.C.iterator();

      label61: {
         while (true) {
            if (var23.hasNext()) {
               if (var19 != 0) {
                  break;
               }

               com.larpclient.loader.features.q8.jz.c var24 = (com.larpclient.loader.features.q8.jz.c)var23.next();
               var24.Z += var16;
               com.larpclient.loader.features.q8.jz.c var40 = var24;
               if (var19 == 0) {
                  if (var24.Z >= var21) {
                     var23.remove();
                     if (var19 == 0) {
                        continue;
                     }
                  }

                  var40 = var24;
               }

               double var25 = a.W(var40.Z / var21);
               jz.x var27 = var24.I;
               double var28 = var27.opacity * (1.0 - var25);
               if (var19 == 0 && var28 >= 0.00392156862745098) {
                  var20.add(this.j(var27, var28, var27.age, var24.Z / var21));
               }

               if (var19 == 0) {
                  continue;
               }
            }

            var41 = this;
            if (var19 != 0) {
               break label61;
            }

            if (this.b.isBlank()) {
               return List.copyOf(var20);
            }
            break;
         }

         var41 = this;
      }

      if (var19 == 0) {
         if (!var41.f) {
            double var34 = Math.clamp(Math.abs(var8), 0.1, 8.0);
            double var36 = Math.clamp(Math.abs(var10), 0.1, 8.0);
            double var37 = 0.7 * Math.clamp(var34 / var36, 0.25, 4.0);
            double var29 = 0.75 + Math.clamp(var14, 0.0, 2.2) * 0.25;
            this.l.set(this.h * var34 * this.g, this.y * var36 * this.g, -this.g).rotate(var7);
            this.o.set(var7).rotateXYZ(0.07 * Math.sin(this.E * 1.7), this.B * 0.16 * var29, this.B * 0.1 * var29);
            double var31 = 0.098 * this.g / 0.75625 * var12;
            var31 = Math.min(var31, 1.3 * var37 * this.g / (0.01890625 * Math.max(1.0, var18.applyAsDouble(this.b))));
            var31 = Math.min(var31, 0.154 * this.g / 0.75625);
            this.S = new jz.x(this.b, this.l.x, this.l.y, this.l.z, var31, 1.0, this.o.x, this.o.y, this.o.z, this.o.w, 0.0, 0.0);
            this.f = true;
         }

         this.z = Math.min(1.0, this.z + var16 / 0.28);
         var41 = this;
      }

      var41.U += var16;
      jz.x var35 = new jz.x(this.b, this.S.x, this.S.y, this.S.z, this.S.scale, a.W(this.z), this.S.qx, this.S.qy, this.S.qz, this.S.qw, this.U, 0.0);
      this.A = var35;
      if (var19 == 0 && var35.opacity >= 0.00392156862745098) {
         var20.add(this.j(var35, var35.opacity, this.U, 0.0));
      }

      return List.copyOf(var20);
   }

   private jz.x j(jz.x var1, double var2, double var4, double var6) {
      return new jz.x(var1.text, this.N.x + var1.x, this.N.y + var1.y, this.N.z + var1.z, var1.scale, var2, var1.qx, var1.qy, var1.qz, var1.qw, var4, var6);
   }

   public record x(String text, double x, double y, double z, double scale, double opacity, double qx, double qy, double qz, double qw, double age, double exit) {
   }

   public static class c { public c(Object... args) {} 
    public static double Z = 0;

    public static jz.x I = null;
}
}
