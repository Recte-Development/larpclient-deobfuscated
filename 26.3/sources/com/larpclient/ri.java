package com.larpclient;

import java.util.Arrays;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;

public final class ri {
   private static int S;
   private static  qx Z;
   private static  Style[] G;
   private static  Style k;
   private static int d;
   private static  String[] a;
   private static  String[] b;

   public static int c() {
      return S;
   }

   public static void g() {
      Z.o(null, -1);
      S++;
   }

   public static int p(String var0, ri.r var1) {
      int var2 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(b()));
      if (var2 == 0) {
         if (var10000 != 0) {
            return k(var0, var1.k);
         }

         var10000 = (int)Math.ceil(m(var0, var1.D) * var1.J);
      }

      return var10000;
   }

   public static String m(String var0, int var1, ri.r var2) {
      return b() ? S(var0, var1, var2.k) : D(var0, Math.max(0, (int)Math.floor(var1 / var2.J)), var2.D);
   }

   public static void W(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, ri.r var5) {
      int var6 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(b()));
      if (var6 == 0) {
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            N(var0, var1, var2, var3, var4, var5.k);
            return;
         }

         float var10;
         var10000 = (var10 = var5.J - 1.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
      }

      if ((var10000 == 0)) {
         x(var0, var1, var2, var3, var4, var5.D);
      } else {
         var0.pose().pushMatrix();

         try {
            var0.pose().translate(var2, var3);
            var0.pose().scale(var5.J, var5.J);
            x(var0, var1, 0, 0, var4, var5.D);
         } finally {
            var0.pose().popMatrix();
         }
      }
   }

   public static Component P(String var0) {
      return Component.literal(var0).setStyle(k);
   }

   public static ri.f j() {
      d++;
      return () -> d--;
   }

   private static boolean b() {
      int var0 = gw.v;
      int var10000 = d;
      if (var0 == 0) {
         if (d > 0) {
            return true;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(me.y()));
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private static ri.j l(ri.j var0) {
      int var1 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(b()));
      if (var1 == 0) {
         if (var10000 == 0) {
            return var0;
         }

         if (var1 != 0) {
            return var0;
         }

         var10000 = var0.ordinal();
      }
      return switch (var10000) {
         case 0 -> ri.j.W;
         case 1 -> ri.j.T;
         case 2 -> ri.j.T;
         default -> var0;
      };
   }

   public static int J(String var0) {
      return m(var0, ri.j.e);
   }

   public static int m(String var0, ri.j var1) {
      return k(var0, l(var1));
   }

   public static void N(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4) {
      x(var0, var1, var2, var3, var4, ri.j.e);
   }

   public static void x(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, ri.j var5) {
      N(var0, var1, var2, var3, var4, l(var5));
   }

   public static String G(String var0, int var1) {
      return D(var0, var1, ri.j.e);
   }

   public static String D(String var0, int var1, ri.j var2) {
      return S(var0, var1, l(var2));
   }

   public static Component S(String var0, ri.j var1) {
      return Component.literal(var0).setStyle(G[var1.ordinal()]);
   }

   public static int a(String var0) {
      return k(var0, ri.j.e);
   }

   public static int k(String var0, ri.j var1) {
      Font var2 = Minecraft.getInstance().font;
      Z.o(var2, me.Z());
      return Z.o(var0, var1.ordinal(), () -> {
         int var3 = gw.v;
         byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(ma.a(var1, var0)));
         if (var3 == 0) {
            var10000 = (byte)(var10000 != 0 ? ma.I(var0, var1) : var2.width(S(var0, var1)));
         }

         return var10000;
      });
   }

   public static void G(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4) {
      N(var0, var1, var2, var3, var4, ri.j.e);
   }

   public static void N(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, ri.j var5) {
      GuiGraphicsExtractor var7;
      label23: {
         int var6 = gw.v;
         int var10000 = var4;
         if (var6 == 0) {
            var4 = g5.q(var4);
            if (var4 >>> 24 < 4) {
               return;
            }

            var7 = var0;
            if (var6 != 0) {
               break label23;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(ma.C(var0, var1, var2, var3, var4, var5)));
         }

         if (var10000 != 0) {
            return;
         }

         var7 = var0;
      }

      var7.text(Minecraft.getInstance().font, S(var1, var5), var2, var3, var4, false);
   }

   public static void F(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, int var5, float var6, ri.j var7) {
      int var10000 = gw.v;
      var4 = g5.q(var4);
      int var8 = var10000;
      var5 = g5.q(var5);
      var10000 = var4;
      if (var8 == 0) {
         if (var4 >>> 24 < 4) {
            return;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(ma.a(var0, var1, var2, var3, var4, var7, var5, var6)));
      }

      label108: {
         label109: {
            if (var8 == 0) {
               if (var10000 != 0) {
                  return;
               }

               var10000 = var5;
               if (var8 != 0) {
                  break label109;
               }

               var10000 = var5 >>> 24;
            }

            if (var10000 < 4) {
               break label108;
            }

            float var19;
            var10000 = (var19 = var6 - 0.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
         }

         if (var8 == 0) {
            if (var10000 <= 0) {
               break label108;
            }

            var10000 = 0;
         }

         int var9 = var10000;

         while (var9 < 8) {
            double var10 = var9 * Math.PI / 4.0;
            if (var8 != 0) {
               return;
            }

            var0.pose().pushMatrix();

            try {
               var0.pose().translate((float)(Math.cos(var10) * var6), (float)(Math.sin(var10) * var6));
               var0.text(Minecraft.getInstance().font, S(var1, var7), var2, var3, var5, false);
            } finally {
               var0.pose().popMatrix();
            }

            var9++;
            if (var8 != 0) {
               break;
            }
         }
      }

      var0.text(Minecraft.getInstance().font, S(var1, var7), var2, var3, var4, false);
   }

   public static void n(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, float var5, ri.j var6) {
      int var7 = gw.v;
      int var10000 = g5.q(var4);
      if (var7 == 0) {
         var4 = var10000;
         if (var4 >>> 24 < 2) {
            return;
         }

         ma.j(var0, var1, var2, var3, var4, var6, var5);
      }
   }

   public static float r(String var0, ri.j var1) {
      return ma.a(var1, var0) ? ma.z(var0, var1) : Minecraft.getInstance().font.getSplitter().stringWidth(S(var0, var1));
   }

   public static void M(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4) {
      G(var0, var1, var2 - a(var1) / 2, var3, var4);
   }

   public static String u(String var0, int var1) {
      return S(var0, var1, ri.j.e);
   }

   public static String S(String var0, int var1, ri.j var2) {
      int var6 = 0;
      Z.o(Minecraft.getInstance().font, me.Z());
      return Z.r(var0, var2.ordinal(), var1, () -> {
         int var3 = gw.v;
         String var10000 = var0;
         if (var3 == 0) {
            if (k(var0, var2) <= var1) {
               return var0;
            }

            var10000 = var0;
         }

         int var4 = var10000.length();

         while (true) {
            if (var4 > 0) {
               var10000 = var0.substring(0, var4);
               if (var3 != 0) {
                  return var10000 + "…";
               }

               var6 = k(var10000 + "…", var2);
               if (var3 != 0) {
                  break;
               }

               if (var6 > var1) {
                  var4 = var0.offsetByCodePoints(var4, -1);
                  if (var3 == 0) {
                     continue;
                  }
               }
            }

            var6 = var4;
            break;
         }

         return var6 == 0 ? "" : var0.substring(0, var4) + "…";
      });
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public interface f extends AutoCloseable {
      @Override
      void close();
   }

   public enum j {
      e(),
      P(),
      M(),
      t(),
      R(),
      c(),
      W(),
      T(),
      A(),
      m(),
      E(),
      d(),
      v(),
      S(),
      G(),
      Y();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum r {
      F(ri.j.M, 1.2F, ri.j.A),
      l(ri.j.M, 1.15F, ri.j.m),
      x(ri.j.P, 1.0F, ri.j.E),
      S(ri.j.e, 1.0F, ri.j.d),
      e(ri.j.P, 0.9F, ri.j.v),
      Q(ri.j.P, 0.9F, ri.j.S),
      d(ri.j.e, 0.85F, ri.j.G),
      T(ri.j.M, 0.8F, ri.j.Y);

      public final ri.j D;
      public final float J;
      final ri.j k;

      r(ri.j var3, float var4, ri.j var5) {
         this.D = var3;
         this.J = var4;
         this.k = var5;
      }

      public int p() {
         return (int)Math.ceil(9.0F * this.J);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   
      r() { this(null, 0, null); }
}
}
