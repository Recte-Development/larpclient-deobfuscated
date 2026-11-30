package com.larpclient;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;

public final class gm {
   public static final int x = 39;
   public static final int G = 19;
   public static final int Z = 9;
   public static final int W = 12;
   public static final int r = 14;
   public static final int h = 132;
   public static final String R = "Modules";
   public static final String v = "list";
   private static Map<String, Float> o;
   private static Map<String, Integer> B;
   private static Object X;
   private static long C;
   private static gm.c s;
   private static List<g1.n> t;
   private static int I;
   private static  String[] a;
   private static  String[] b;

   private gm() {
   }

   public static void H() {
      o.clear();
      B.clear();
      X = null;
      C = 0L;
      s = null;
      t = null;
   }

   public static gm.c i(List<g1.n> var0, boolean var1, int var2) {
      boolean var3;
      ArrayList var4;
      int var5;
      label149: {
         label162: {
            var4 = new ArrayList();
            var5 = 0;
            var3 = mz.Y;
            if (var1) {
               for (g1.n var7 : var0) {
                  if (var3) {
                     break label149;
                  }

                  var4.add(new gm.o(var7.name(), var7.width(), 1.0F));
                  if (var3) {
                     break;
                  }
               }

               if (!var3) {
                  break label162;
               }
            }

            label135: {
               ClientLevel var17 = Minecraft.getInstance().level;
               if (!var3) {
                  if (X == var17) {
                     break label135;
                  }

                  H();
               }

               X = var17;
            }

            long var19;
            double var24;
            label129: {
               var19 = System.nanoTime();
               long var10000 = C;
               if (!var3) {
                  if (C == 0L) {
                     var24 = 0.016666666666666666;
                     break label129;
                  }

                  var10000 = Math.max(0L, var19 - C);
               }

               var24 = var10000 / 1.0E9;
            }

            double var9 = var24;
            C = var19;
            if (s != null && var0 == t && var2 == I) {
               return s;
            }

            HashSet var11 = new HashSet();
            Iterator var12 = var0.iterator();

            label105: {
               while (var12.hasNext()) {
                  g1.n var13 = (g1.n)var12.next();
                  var11.add(var13.name());
                  B.put(var13.name(), var13.width());
                  if (var3) {
                     break label105;
                  }

                  if (var3) {
                     break;
                  }
               }

               var12 = o.entrySet().iterator();
            }

            while (var12.hasNext()) {
               if (var3) {
                  break label149;
               }

               Entry var20 = (Entry)var12.next();
               if (!var3) {
                  if (var11.contains(var20.getKey())) {
                     continue;
                  }

                  var5 = 1;
               }

               float var14 = p3.H((Float)var20.getValue(), false, var9);
               if (!var3) {
                  if (var14 <= 0.05F) {
                     var12.remove();
                     B.remove(var20.getKey());
                     if (!var3) {
                        continue;
                     }
                  }

                  var20.setValue(var14);
               }

               if (var3) {
                  break;
               }
            }

            for (String var22 : var11) {
               float var15 = o.getOrDefault(var22, 0.0F);
               float var16 = p3.H(var15, true, var9);
               if (var3) {
                  break;
               }

               float var26;
               int var10001 = (var26 = var15 - var16) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
               if (!var3) {
                  ;
               }

               var5 |= var10001;
               o.put(var22, var16);
               if (var3) {
                  break;
               }
            }

            for (Entry var23 : o.entrySet()) {
               if (var3) {
                  break label149;
               }

               var4.add(new gm.o((String)var23.getKey(), B.getOrDefault(var23.getKey(), 0), (Float)var23.getValue()));
               if (var3) {
                  break;
               }
            }
         }

         var4.sort(Comparator.comparing(gm.o::name, String.CASE_INSENSITIVE_ORDER).thenComparing(gm.o::name));
      }

      gm.c var18 = P(var4, var0.size(), var2, d(var0.size()));
      int var25 = (com.larpclient.DecompiledValues.integer(var1));
      if (!var3) {
         if (var1) {
            return var18;
         }

         var25 = var5;
      }

      s = com.larpclient.DecompiledValues.bool(var25 ? null : var18);
      t = var0;
      I = var2;
      return var18;
   }

   public static int d(int var0) {
      return 12 + p3.b("Modules") + 12 + p3.b(Integer.toString(var0)) + 6 + 14 + 12;
   }

   public static gm.c P(List<gm.o> var0, int var1, int var2, int var3) {
      int var5 = Math.max(1, var2);
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      ArrayList var6 = new ArrayList();
      int var7 = 0;
      boolean var4 = com.larpclient.DecompiledValues.bool(var10000);

      while (true) {
         if (var7 < var0.size()) {
            var10000 = (com.larpclient.DecompiledValues.integer(var6.add(List.copyOf(var0.subList(var7, Math.min(var0.size(), var7 + var5))))));
            if (var4) {
               break;
            }

            var7 += var5;
            if (!var4) {
               continue;
            }
         }

         var7 = var0.stream().mapToInt(gm.o::width).max().orElse(0);
         var10000 = Math.max(132, Math.max(var3, 24 + var6.size() * var7 + Math.max(0, var6.size() - 1) * 14));
         break;
      }

      int var8 = var10000;
      double var9 = 0.0;

      for (List var12 : var6) {
         var9 = Math.max(var9, var12.stream().mapToDouble(var0x -> 19.0F * var0x.alpha()).sum());
         if (var4) {
            break;
         }
      }

      return new gm.c(List.copyOf(var6), var1, var7, var8, (int)Math.ceil(39.0 + var9 + 9.0));
   }

   public static int Q(int var0, double var1) {
      return Math.max(1, (int)((var0 - 24) / Math.max(0.1, var1) - 39.0 - 9.0) / 19);
   }

   public static void E(GuiGraphicsExtractor var0, gm.c var1, int var2, int var3) {
      boolean var4;
      int var21;
      label86: {
         boolean var10000 = mz.Y;
         p6.N(var0, var2, var3, var1.width(), var1.height(), "Modules", "list", true);
         String var5 = Integer.toString(var1.count());
         p3.a(var0, var5, var2 + var1.width() - 26 - 6 - p3.b(var5), ai.I(var3, 32.0, 13.0), -7697772);
         var4 = var10000;
         gm.c var20 = var1;
         if (!var4) {
            if (var1.columns().size() == 1) {
               var21 = var1.width() - 24;
               break label86;
            }

            var20 = var1;
         }

         var21 = var20.columnWidth();
      }

      int var6 = var21;
      int var7 = 0;

      while (var7 < var1.columns().size()) {
         int var8 = var2 + 12 + var7 * (var1.columnWidth() + 14);
         double var9 = var3 + 39;
         Object var22 = var1.columns().get(var7);

         label77:
         while (true) {
            for (gm.o var12 : (List)var22) {
               double var13 = 19.0F * var12.alpha();
               int var15 = (int)Math.floor(var9);
               int var16 = (int)Math.ceil(var9 + var13);
               var22 = var0;
               if (var4) {
                  continue label77;
               }

               var0.enableScissor(var8, var15, var8 + var6, var16);

               try {
                  p3.a(var0, p3.a(var12.name(), var6, 13.0), var8, ai.I(var9, var13, 13.0), gb.b(-1250068, var12.alpha()));
               } finally {
                  var0.disableScissor();
               }

               var9 += var13;
               if (var4) {
                  break;
               }
            }

            var7++;
            if (var4) {
               return;
            }
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record c(List<List<gm.o>> columns, int count, int columnWidth, int width, int height) {
      public boolean empty() {
         return this.columns.isEmpty();
      }
   }

   public record o(String name, int width, float alpha) {
   }
}
