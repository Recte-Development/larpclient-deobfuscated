package com.larpclient.loader;

import com.larpclient.gb;
import com.larpclient.sd;
import com.larpclient.module.wm;
import java.util.List;
import java.util.Map;
import org.joml.Matrix4f;

public interface u0 extends AutoCloseable {
   int g = -61184;
   int x = -42752;
   int Y = -2304;

   static int B(int var0) {
      return gb.o(var0, -1, 0.45);
   }

   void clear();

   void prepare(u0.v var1, float var2);

   void render(sd var1, Object var2);

   boolean glowing(Object var1);

   void renderGlow(sd var1);

   boolean hooded(int var1);

   double hornsRise(double var1, double var3, double var5);

   double hoodRise(double var1);

   double modelRise(u0.f var1, double var2);

   double accessoryRise(u0.w var1, double var2);

   double bandReach();

   default u0.c menuWearer(u0.c var1, int var2) {
      return null;
   }

   default void drawMenu(p0 var1, Matrix4f var2, Matrix4f var3, List<wm.n> var4, double var5, u0.c var7) {
   }

   default double menuHalfWidth(wm.n var1) {
      return var1.radius();
   }

   @Override
   default void close() {
      this.clear();
   }

   enum b {
      k,
      O,
      c;

      public final String K;
      public final String j;
      public final int y;
      public final int q;
      public final int T;
      public final int e;

      b(String var3, String var4, int var5, int var6, int var7, int var8) {
         this.K = var3;
         this.j = var4;
         this.y = var5;
         this.q = var6;
         this.T = var7;
         this.e = var8;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      b() { this("", "", 0, 0, 0, 0); }
}

   interface c {
   }

   enum f {
      F,
      m,
      l,
      S,
      i,
      Y,
      p,
      g,
      v,
      w,
      u,
      M,
      a,
      A,
      j,
      E,
      N,
      X,
      H,
      T,
      t,
      b;

      public final String d;
      public final String Z;
      public final String Q;
      public final boolean I;

      f(String var3, String var4) {
         this(var3, var4, var3, false);
      }

      f(String var3, String var4, String var5, boolean var6) {
         this.d = var3;
         this.Z = var4;
         this.Q = var5;
         this.I = var6;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      f() { this("", ""); }
}

   enum g {
      f,
      m,
      P,
      d;

      public final String j;

      g(String var3) {
         this.j = var3;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      g() { this(""); }
}

   record j(u0.g design, int cloth, int accent, int tip, boolean emblem, boolean shift, double tails) {
   }

   record v(
      boolean operational,
      boolean enabled,
      boolean self,
      boolean others,
      boolean cone,
      int coneTop,
      int coneRim,
      double coneRadius,
      double coneHeight,
      double coneOffset,
      double coneOpacity,
      boolean outline,
      boolean kippah,
      int capColor,
      int capStar,
      double capRadius,
      double capHeight,
      double capOffset,
      List<u0.w> accessories,
      Map<String, Double> sizes,
      int accessoryColor,
      wm.a horns,
      boolean dominus,
      int dominusTint,
      List<u0.f> models,
      u0.j headband
   ) {
      private static  String a;

      public v(
         boolean operational,
         boolean enabled,
         boolean self,
         boolean others,
         boolean cone,
         int coneTop,
         int coneRim,
         double coneRadius,
         double coneHeight,
         double coneOffset,
         double coneOpacity,
         boolean outline,
         boolean kippah,
         int capColor,
         int capStar,
         double capRadius,
         double capHeight,
         double capOffset,
         List<u0.w> accessories,
         Map<String, Double> sizes,
         int accessoryColor,
         wm.a horns,
         boolean dominus,
         int dominusTint,
         List<u0.f> models,
         u0.j headband
      ) {
         sizes = Map.copyOf(sizes);
         this.operational = operational;
         this.enabled = enabled;
         this.self = self;
         this.others = others;
         this.cone = cone;
         this.coneTop = coneTop;
         this.coneRim = coneRim;
         this.coneRadius = coneRadius;
         this.coneHeight = coneHeight;
         this.coneOffset = coneOffset;
         this.coneOpacity = coneOpacity;
         this.outline = outline;
         this.kippah = kippah;
         this.capColor = capColor;
         this.capStar = capStar;
         this.capRadius = capRadius;
         this.capHeight = capHeight;
         this.capOffset = capOffset;
         this.accessories = accessories;
         this.sizes = sizes;
         this.accessoryColor = accessoryColor;
         this.horns = horns;
         this.dominus = dominus;
         this.dominusTint = dominusTint;
         this.models = models;
         this.headband = headband;
      }

      public double size(u0.w var1) {
         return this.size(var1.S);
      }

      public double size(u0.b var1) {
         return this.size(var1.K);
      }

      public double size(u0.f var1) {
         return this.size(var1.Z);
      }

      public double hoodSize() {
         return this.size(a);
      }

      private double size(String var1) {
         int var10000 = fw.x;
         Double var3 = this.sizes.get(var1);
         int var2 = var10000;
         Double var4 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return 1.0;
            }

            var4 = var3;
         }

         return var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   enum w {
      l,
      G;

      public final String S;

      w(String var3) {
         this.S = var3;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      w() { this(""); }
}
}
