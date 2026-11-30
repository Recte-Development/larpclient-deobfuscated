package com.larpclient;

public final class mk {
   public static final int xO = -1381654;
   public static final int M = -6250336;
   public static int W = -1381654;
   public static int x = -6250336;
   public static int xQ = -434562791;
   public static int xf = -920509918;
   public static int N = -534173399;
   public static int a = -1381654;
   public static int D = -6250336;
   public static int j = -13882324;
   public static int xv = -1341058799;
   public static int d = -8947849;
   public static int P = -921036262;
   public static int h = -98426334;
   public static int l = -15132391;
   public static final int r = -1381654;
   public static final int s = -7873104;
   public static final int O = -996986;
   public static final int T = -24915;
   public static int xb = 2;
   public static int v = 3;
   public static int S = 3;
   public static int u = 5;
   public static int f = 7;
   public static int n = 5;
   public static int i = 0;
   public static int xY = 0;
   public static final int C = 100;
   public static final int K = 160;
   public static final int J = 180;
   public static final int o = 150;
   public static final int z = 160;
   public static final int A = 160;
   public static final int U = 200;
   public static final int E = 280;
   public static final int X = 270;
   public static final int F = 4;
   public static final int xc = 26;
   public static final int t = 38;
   public static int c = -533976020;
   public static int p = -233038818;
   public static int V = 1075978786;
   public static int xU = -8947844;
   public static int G = 569043690;
   public static int I = 166390506;
   public static final int Y = 8;
   public static final int Z = 12;
   public static final int B = 8;
   public static final int q = 11;
   public static final int y = 22;
   public static final int xW = 22;
   public static final int L = 20;
   public static final int w = 44;
   public static final int g = 44;
   public static final int b = -15658731;
   public static final int R = -16250869;
   public static final int H = 402653183;
   public static final int xr = 184549375;
   private static boolean xZ;
   private static boolean k;
   private static long Q;
   private static double m = 1.0;
   private static mk.v x1 = ((mk.v)null).DEFAULT;
   public static boolean e;

   public static mk.h X(boolean var0, double var1) {
      return D(var0, var1, false);
   }

   public static int i() {
      return gb.b(l, m);
   }

   public static boolean Q() {
      return k;
   }

   public static int r(int var0, int var1) {
      int var3 = T(var0) | 0xFF000000;
      int var4 = var3 >>> 16 & 0xFF;
      int var5 = var3 >>> 8 & 0xFF;
      int var2 = gw.v;
      int var6 = var3 & 0xFF;
      int var7 = Math.max(var4, Math.max(var5, var6));
      int var8 = Math.min(var4, Math.min(var5, var6));
      int var10000 = var7;
      int var10001 = var8;
      if (var2 == 0) {
         if (var7 - var8 < 40) {
            return a | 0xFF000000;
         }

         var10000 = var3;
         var10001 = var1 | 0xFF000000;
      }

      return b0.readableAccent(var10000, var10001);
   }

   public static int M(int var0, int var1) {
      return b0.readableAccent(T(var0), var1 | 0xFF000000);
   }

   public static int T(int var0) {
      int var1 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(xZ));
      if (var1 == 0) {
         var10000 = xZ ? J(0.5 + 0.5 * Math.sin(Q / 800.0 + var0 * 0.008)) : W;
      }

      return var10000;
   }

   public static mk.v a() {
      return x1;
   }

   public static mk.h D(boolean var0, double var1, boolean var3) {
      return o(var0, var1, var3, ((mk.v)null).DEFAULT);
   }

   public static mk.h o(boolean var0, double var1, boolean var3, mk.v var4) {
      int[] var6;
      boolean var7;
      boolean var8;
      long var9;
      double var11;
      mk.v var13;
      label15: {
         var6 = s();
         var7 = xZ;
         var8 = k;
         int var5 = gw.v;
         var9 = Q;
         var11 = m;
         var13 = x1;
         x1 = var4;
         int var10000 = (com.larpclient.DecompiledValues.integer(var3));
         if (var5 == 0) {
            xZ = (boolean)var3;
            k = true;
            Q = System.currentTimeMillis();
            m = var1;
            if (var0) {
               xQ = -592136;
               xf = -1;
               N = -921100;
               a = -15263974;
               D = -10592664;
               j = -2302750;
               xv = -1447443;
               d = -7697772;
               P = -1;
               h = -1;
               l = -1;
               c = -1052685;
               p = -1184272;
               V = -855307;
               xU = -6710880;
               G = 385875968;
               I = 520093696;
               i = -1250065;
               xY = 706485284;
               if (var5 == 0) {
                  break label15;
               }
            }

            var10000 = c(-16250869, 0.09);
         }

         int var14 = var10000;
         int var15 = c(-15658731, 0.11);
         int var16 = c(-14408663, 0.2);
         a = -657929;
         D = -7434600;
         d = -10329493;
         xQ = var15;
         j = var16;
         xf = gb.o(var15, gb.o(var14, a, 0.035), 0.62);
         N = gb.o(var15, gb.o(var14, a, 0.06), 0.62);
         xv = var14;
         P = gb.o(var14, a, 0.04);
         h = gb.o(var15, a, 0.025);
         l = var15;
         c = gb.o(var15, a, 0.05);
         p = var14;
         V = gb.n(var15, 0.25);
         xU = -6908257;
         G = 402653183;
         I = 184549375;
         i = gb.n(var14, 0.45);
         xY = 1929379840;
      }

      i = gb.b(i, 0.5 + 0.3 * Math.clamp(var1, 0.0, 1.0));
      xQ = gb.b(xQ, var1);
      p = gb.b(p, var1);
      double var17 = Math.clamp(var4.rounding(), 0.0, 2.0);
      xb = u(4, var17);
      v = u(6, var17);
      S = u(10, var17);
      u = u(9, var17);
      f = u(18, var17);
      n = u(10, var17);
      return new mk.h(var6, var7, var8, var9, var11, var13);
   }

   public static double h() {
      return 0.4 + 0.6 * H();
   }

   public static double H() {
      int var1 = W >>> 16 & 0xFF;
      int var2 = W >>> 8 & 0xFF;
      int var10000 = gw.v;
      int var3 = W & 0xFF;
      int var4 = Math.max(var1, Math.max(var2, var3));
      int var0 = var10000;
      int var5 = Math.min(var1, Math.min(var2, var3));
      var10000 = var4;
      if (var0 == 0) {
         if (var4 == 0) {
            return 0.0;
         }

         var10000 = var4 - var5;
      }

      return (double)var10000 / var4;
   }

   static int c(int var0, double var1) {
      int var4 = W >>> 16 & 0xFF;
      int var5 = W >>> 8 & 0xFF;
      int var6 = W & 0xFF;
      double var7 = 0.2126 * var4 + 0.7152 * var5 + 0.0722 * var6;
      int[] var9 = new int[]{var0 >>> 16 & 0xFF, var0 >>> 8 & 0xFF, var0 & 0xFF};
      int[] var10 = new int[]{var4, var5, var6};
      int var3 = gw.v;
      int var11 = var0 & 0xFF000000;
      int var12 = 0;

      int var10000;
      while (true) {
         if (var12 < 3) {
            var10000 = var11;
            if (var3 != 0) {
               break;
            }

            var11 |= Math.clamp(Math.round(var9[var12] + (var10[var12] - var7) * var1), 0, 255) << 16 - 8 * var12;
            var12++;
            if (var3 == 0) {
               continue;
            }
         }

         var10000 = var11;
         break;
      }

      return var10000;
   }

   private static int[] s() {
      return new int[]{xQ, xf, N, a, D, j, xv, d, P, h, l, c, p, V, xU, G, I, i, xY, xb, v, S, u, f, n};
   }

   private static int u(int var0, double var1) {
      return (int)Math.round(var0 * var1);
   }

   public static double v() {
      return m;
   }

   public static int j(int var0, double var1) {
      return gb.n(T(var0), Math.clamp(var1, 0.0, 1.0) * 0.2);
   }

   public static int J(double var0) {
      return gb.o(W, x, var0);
   }

   public record h(int[] previous, boolean animatedAccent, boolean style, long millis, double opacity, mk.v look) implements AutoCloseable {
      @Override
      public void close() {
         mk.xQ = this.previous[0];
         mk.xf = this.previous[1];
         mk.N = this.previous[2];
         mk.a = this.previous[3];
         mk.D = this.previous[4];
         mk.j = this.previous[5];
         mk.xv = this.previous[6];
         mk.d = this.previous[7];
         mk.P = this.previous[8];
         mk.h = this.previous[9];
         mk.l = this.previous[10];
         mk.c = this.previous[11];
         mk.p = this.previous[12];
         mk.V = this.previous[13];
         mk.xU = this.previous[14];
         mk.G = this.previous[15];
         mk.I = this.previous[16];
         mk.i = this.previous[17];
         mk.xY = this.previous[18];
         mk.xb = this.previous[19];
         mk.v = this.previous[20];
         mk.S = this.previous[21];
         mk.u = this.previous[22];
         mk.f = this.previous[23];
         mk.n = this.previous[24];
         mk.xZ = this.animatedAccent;
         mk.k = this.style;
         mk.Q = this.millis;
         mk.m = this.opacity;
         mk.x1 = this.look;
      }
   }

   public record v(String card, String enabled, String switches, String slider, double rounding, boolean accentGlow, boolean ripple, boolean hoverLift) {
      public static  mk.v DEFAULT;

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
