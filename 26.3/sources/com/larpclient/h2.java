package com.larpclient;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.StringDecomposer;

public final class h2 {
   private static Map<String, String> i;
   private static mv g;
   private static Object k;
   private static long e;
   private static  ReferenceQueue<FormattedText> r;
   private static  Set<h2.m> D;
   private static  TextColor n;
   private static  TextColor E;
   public static boolean B;
   private static  String[] a;
   private static  String[] b;

   public static long o() {
      return e;
   }

   public static void t() {
      boolean var0;
      label37: {
         boolean var10000 = B;
         Minecraft var1 = Minecraft.getInstance();
         HashMap var2 = new HashMap();
         var0 = var10000;
         mv var3 = null;
         if (var1.level != null && s9.x()) {
            String var4 = s9.s(var1.getUser().getProfileId());
            var3 = s9.V(var1.getUser().getProfileId());
            A(var2, var1.getUser().getName(), var4, var3 != null);
            if (var0) {
               break label37;
            }

            if (var1.player != null) {
               A(var2, var1.player.getGameProfile().name(), var4, var3 != null);
            }
         }

         S(var1.level, var2, var3);
      }

      Reference var5 = r.poll();

      while (var5 != null) {
         D.remove(var5);
         var5 = r.poll();
         if (var0) {
            break;
         }
      }
   }

   static void c(Object var0, Map<String, String> var1) {
      S(var0, var1, null);
   }

   static void S(Object var0, Map<String, String> var1, mv var2) {
      java.lang.String var6 = null;
      Map<String, String> var4 = null;
      boolean var3;
      mv var5;
      label39: {
         label38: {
            var3 = B;
            var5 = (mv)k;
            if (!var3) {
               if (k == var0) {
                  var4 = var1;
                  if (var3) {
                     break label38;
                  }

                  if (var1.equals(i)) {
                     var5 = var2;
                     if (var3) {
                        break label39;
                     }

                     if (Objects.equals(var2, g)) {
                        return;
                     }
                  }
               }

               var5 = (mv)var0;
            }

            k = var5;
            var4 = Map.copyOf(var1);
         }

         i = var4;
         var5 = var2;
      }

      String var7;
      String var10001;
      Object[] var10002;
      label24: {
         g = var5;
         e++;
         D.clear();
         var6 = a(18825, 12705);
         var10001 = a(18824, 5439);
         var10002 = new Object[]{i.size(), null};
         mv var10005 = g;
         if (!var3) {
            if (g == null) {
               var7 = a(18827, -18804);
               break label24;
            }

            var10005 = g;
         }

         var7 = "'" + var10005.g() + "'";
      }

      var10002[1] = var7;
      gw.a(var6, var10001, var10002);
   }

   private static void A(Map<String, String> var0, String var1, String var2, boolean var3) {
      boolean var10000;
      boolean var4 = B;
      var10000 = var2.isEmpty();
      label22:
      if (!var4) {
         if (!var10000) {
            var10000 = var1.equals(var2);
            if (var4) {
               break label22;
            }

            if (!var10000) {
               var0.put(var1.toLowerCase(Locale.ROOT), var2);
               if (!var4) {
                  return;
               }
            }
         }

         var10000 = var3;
      }

      if (var10000) {
         var0.put(var1.toLowerCase(Locale.ROOT), var1);
      }
   }

   public static Component L(Component var0) {
      return (Component)a(var0);
   }

   public static FormattedText a(FormattedText var0) {
      boolean var1 = B;
      boolean var10000 = i.isEmpty();
      if (!var1) {
         if (var10000) {
            return var0;
         }

         var10000 = s9.x();
      }

      return var10000 && Minecraft.getInstance().level != null ? P(var0) : var0;
   }

   static FormattedText P(FormattedText var0) {
      boolean var1 = B;
      if (D.contains(new h2.m(var0, null))) {
         return var0;
      }

      Component var2 = g(var0, i, g);
      Component var10000 = var2;
      if (!var1) {
         if (var2 != var0) {
            D.add(new h2.m(var2, r));
         }

         var10000 = var2;
      }

      return var10000;
   }

   public static Component k(UUID var0, String var1, Component var2) {
      boolean var10000 = B;
      String var4 = s9.s(var0);
      mv var5 = s9.V(var0);
      boolean var3 = var10000;
      if (var4.isEmpty() && var5 == null) {
         return var2;
      }

      String var10001 = var1.toLowerCase(Locale.ROOT);
      String var10002 = var4;
      if (!var3) {
         var10002 = var4.isEmpty() ? var1 : var4;
      }

      Component var6 = g(var2, Map.of(var10001, var10002), var5);
      Component var7 = var6;
      if (!var3) {
         if (var6 != var2) {
            D.add(new h2.m(var6, r));
         }

         var7 = var6;
      }

      return var7;
   }

   public static Component W(FormattedText var0, Map<String, String> var1) {
      return g(var0, var1, null);
   }

   static Component g(FormattedText var0, Map<String, String> var1, mv var2) {
      int var23 = 0;
      h2.f var27 = null;
      int var29 = 0;
      boolean var3 = B;
      if (var1.isEmpty()) {
         return T(var0);
      }

      String var4 = var0.getString();
      List var5 = null;
      if (var4.indexOf(167) >= 0) {
         var5 = S(var0);
         StringBuilder var6 = new StringBuilder();

         StringBuilder var10000;
         label213: {
            for (h2.f var8 : var5) {
               var10000 = var6;
               if (var3) {
                  break label213;
               }

               var6.append(var8.text());
               if (var3) {
                  break;
               }
            }

            var10000 = var6;
         }

         var4 = var10000.toString();
      }

      ArrayList var16 = new ArrayList();
      int var17 = 0;

      List var24;
      label222: {
         label201:
         while (true) {
            if (var17 < var4.length()) {
               String var22 = var4;
               int var10001 = var17;

               int var19;
               label196: {
                  label195:
                  while (true) {
                     var23 = var22.charAt(var10001);
                     if (var3) {
                        break label201;
                     }

                     if (!var3) {
                        if (!x((char)var23)) {
                           var17++;
                           if (!var3) {
                              continue label201;
                           }
                        }

                        var23 = var17;
                     }

                     var19 = var23;

                     while (true) {
                        if (var17 >= var4.length()) {
                           break label195;
                        }

                        var22 = var4;
                        if (var3) {
                           break label196;
                        }

                        var10001 = var17;
                        if (var3) {
                           break;
                        }

                        if (!x(var4.charAt(var17))) {
                           break label195;
                        }

                        var17++;
                        if (var3) {
                           break label195;
                        }
                     }
                  }

                  var22 = (String)var1.get(var4.substring(var19, var17).toLowerCase(Locale.ROOT));
               }

               String var9 = var22;
               if (var9 != null && (var2 != null || !var3 && !var9.equals(var4.substring(var19, var17)))) {
                  var16.add(new h2.g(var19, var17, var9));
               }

               if (!var3) {
                  continue;
               }
            }

            var24 = var16;
            if (var3) {
               break label222;
            }

            var23 = (var16.isEmpty() ? 1 : 0);
            break;
         }

         if (var23 != 0) {
            return T(var0);
         }

         var24 = var5;
      }

      label157: {
         if (!var3) {
            if (var24 != null) {
               break label157;
            }

            var24 = S(var0);
         }

         var5 = var24;
      }

      MutableComponent var18 = Component.empty();
      int var20 = 0;
      int var21 = 0;

      label150:
      for (Object var25 : var16) {
         h2.g var11 = (h2.g)var25;
         if (var3) {
            return var18;
         }

         int var12 = var11.start();
         if (!var3) {
            if (var2 != null) {
               var12 = var2.O(var4, var11.start(), var20);
            }

            K(var18, var5, var20, var12, (var21 != 0));
         }

         Style var13 = Style.EMPTY;

         for (h2.f var15 : var5) {
            if (var3) {
               continue label150;
            }

            label140: {
               label231: {
                  int var26 = var15.start();
                  if (!var3) {
                     if (var26 > var11.start()) {
                        break label140;
                     }

                     var27 = var15;
                     if (var3) {
                        break label231;
                     }

                     var26 = var15.end();
                  }

                  if (var26 <= var11.start()) {
                     break label140;
                  }

                  var27 = var15;
               }

               var13 = var27.style();
               if (!var3) {
                  break;
               }
            }

            if (var3) {
               break;
            }
         }

         label233: {
            mv var28 = var2;
            if (!var3) {
               if (var2 == null) {
                  break label233;
               }

               var18.append(var2.G().copy()).append(Component.literal(" "));
               var28 = var2;
            }

            if (!var3) {
               if (var28.b() != null) {
                  var13 = var13.withColor(var2.b());
               }

               var28 = var2;
            }

            label116: {
               label234: {
                  var29 = (var28.S() ? 1 : 0);
                  if (!var3) {
                     if (var29 == 0) {
                        break label234;
                     }

                     var29 = var12;
                  }

                  if (!var3) {
                     if (var29 != var11.start()) {
                        break label234;
                     }

                     var29 = (var4.startsWith(":", var11.end()) ? 1 : 0);
                  }

                  if (var3) {
                     break label116;
                  }

                  if (var29 != 0) {
                     var29 = 1;
                     break label116;
                  }
               }

               var29 = 0;
            }

            var21 = var29;
         }

         var18.append(Component.literal(var11.name()).setStyle(var13));
         var20 = var11.end();
         if (var3) {
            break;
         }
      }

      K(var18, var5, var20, var4.length(), (var21 != 0));
      return var18;
   }

   private static List<h2.f> S(FormattedText var0) {
      ArrayList var1 = new ArrayList();
      int[] var2 = new int[]{0};
      var0.visit((var2x, var3) -> {
         label16: {
            boolean var4 = B;
            int var10000 = var3.indexOf(167);
            if (!var4) {
               if (var10000 >= 0) {
                  break label16;
               }

               var1.add(new h2.f(var2[0], var2[0] + var3.length(), var2x, var3));
            }

            var2[0] += var3.length();
            if (!var4) {
               return Optional.empty();
            }
         }

         StringBuilder var5 = new StringBuilder();
         Style[] var6 = new Style[]{var2x};
         StringDecomposer.iterateFormatted(var3, var2x, (var4x, var5x, var6x) -> {
            boolean var7 = B;
            boolean var10000x = var5x.equals(var6[0]);
            if (!var7) {
               if (!var10000x) {
                  o(var1, var2, var6[0], var5);
                  var6[0] = var5x;
               }

               var5.appendCodePoint(var6x);
               var10000x = true;
            }

            return var10000x;
         });
         o(var1, var2, var6[0], var5);
         return Optional.empty();
      }, Style.EMPTY);
      return var1;
   }

   private static void o(List<h2.f> var0, int[] var1, Style var2, StringBuilder var3) {
      boolean var4 = B;
      StringBuilder var10000 = var3;
      if (!var4) {
         if (var3.isEmpty()) {
            return;
         }

         var10000 = var3;
      }

      String var5 = var10000.toString();
      var0.add(new h2.f(var1[0], var1[0] + var5.length(), var2, var5));
      var1[0] += var5.length();
      var3.setLength(0);
   }

   private static Component T(FormattedText var0) {
      boolean var1 = B;
      FormattedText var10000 = var0;
      if (!var1) {
         if (!(var0 instanceof Component)) {
            MutableComponent var2 = Component.empty();
            var0.visit((var1x, var2x) -> {
               var2.append(Component.literal(var2x).setStyle(var1x));
               return Optional.empty();
            }, Style.EMPTY);
            return var2;
         }

         var10000 = var0;
      }

      return (Component)var10000;
   }

   private static void K(MutableComponent var0, List<h2.f> var1, int var2, int var3, boolean var4) {
      net.minecraft.network.chat.Style var12 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(B));
      Iterator var6 = var1.iterator();
      boolean var5 = com.larpclient.DecompiledValues.bool(var10000);

      while (var6.hasNext()) {
         h2.f var7 = (h2.f)var6.next();
         int var8 = Math.max(var2, var7.start());
         int var9 = Math.min(var3, var7.end());
         var10000 = var8;
         if (!var5) {
            if (var8 >= var9) {
               continue;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var4));
         }

         label32: {
            label31: {
               if (!var5) {
                  if (var10000 == 0) {
                     break label31;
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(n.equals(var7.style().getColor())));
               }

               if (var10000 != 0) {
                  var12 = var7.style().withColor(E);
                  break label32;
               }
            }

            var12 = var7.style();
         }

         Style var10 = var12;
         var0.append(Component.literal(var7.text().substring(var8 - var7.start(), var9 - var7.start())).setStyle(var10));
         if (var5) {
            break;
         }
      }
   }

   private static boolean x(char var0) {
      boolean var1 = B;
      char var10000 = var0;
      if (!var1) {
         if (var0 >= 'a') {
            if (var1) {
               return (boolean)(var0 != 0);
            }

            if (var0 <= 'z') {
               return true;
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 >= 'A') {
            if (var1) {
               return (boolean)(var0 != 0);
            }

            if (var0 <= 'Z') {
               return true;
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 >= '0') {
            if (var1) {
               return (boolean)(var0 != 0);
            }

            if (var0 <= '9') {
               return true;
            }
         }

         var10000 = var0;
      }

      return (boolean)(var1 ? (var10000 != 0) : var10000 == '_');
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record f(int start, int end, Style style, String text) {
   }

   private record g(int start, int end, String name) {
   }

   private static final class m extends WeakReference<FormattedText> {
      private final int H;

      m(FormattedText var1, ReferenceQueue<FormattedText> var2) {
         super(var1, var2);
         this.H = System.identityHashCode(var1);
      }

      @Override
      public int hashCode() {
         return this.H;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = h2.B;
         Object var10000 = this;
         if (!var2) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (!(var10000 instanceof h2.m)) {
               return false;
            }

            var10000 = var1;
         }

         h2.m var3 = (h2.m)var10000;
         var10000 = this;
         if (!var2) {
            if (this.get() == null) {
               return false;
            }

            var10000 = this.get();
         }

         return var10000 == var3.get();
      }
   }
}
