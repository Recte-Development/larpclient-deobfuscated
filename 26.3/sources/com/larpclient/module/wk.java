package com.larpclient.module;

import com.larpclient.mv;
import com.larpclient.loader.f7;
import com.larpclient.loader.features.q8.b3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.resources.Identifier;

public final class wk extends Module {
   private static  boolean J;
   private static Supplier<f7> s;
   private static Supplier<f7> L;
   private static wk D;
   private static Map<String, ChatFormatting> H;
   private static  String[] d;
   private static  String[] G;
   private static Map<String, String> n;
   private static Map<String, String> a;
   private final i I = this.addSetting(new i(b(-7486, 32456), b(-7463, -20784), b(-7453, -19533), b(-7453, -19533), b(-7542, 2898), b(-7439, -20186)));
   private final i i;
   private final i z;
   private final i E;
   private final i v;
   private final i t;
   private final vp b;
   private final i k;
   private final com.larpclient.module.q l;
   private final com.larpclient.module.q r;
   private final f7 A;
   public static  Identifier V;
   private static  String[] c;
   private static  String[] e;

   public wk() {
      super(b(-7452, -10216), b(-7541, -21034), Category.PLAYER, -1);
      this.i = this.addSetting(new wk.h(b(-7435, 11508), b(-7437, 26060), b(-7550, 14763), n));
      this.z = this.addSetting(new i(b(-7428, 26385), b(-7521, -25294), b(-7473, -17863), G));
      this.E = this.addSetting(new i(b(-7426, -16213), b(-7447, -15311), b(-7535, -12613), b(-7480, 8140), b(-7548, -22802)));
      this.v = this.addSetting(new wk.h(b(-7479, -15346), b(-7425, 14013), b(-7551, -5753), a));
      this.t = this.addSetting(new i(b(-7547, 14891), b(-7471, 24987), b(-7485, 29110), d));
      this.b = this.addSetting(new vp(b(-7549, -13030), b(-7522, -12194), b(-7438, 31885)));
      this.k = this.addSetting(new i(b(-7546, -5383), b(-7539, -18408), b(-7540, 3649), S()));
      this.l = this.addSetting(new com.larpclient.module.q(b(-7459, -4603), b(-7430, -10489), true));
      this.r = this.addSetting(new com.larpclient.module.q(b(-7444, 7820), b(-7464, 9542), true));
      this.A = J ? null : new b3();
      D = this;
      this.i.N(this::q);
      this.z.N(() -> {
         boolean var1 = w8.S;
         wk var10000 = this;
         if (!var1) {
            if (!this.q()) {
               return false;
            }

            var10000 = this;
         }

         boolean var2 = var10000.O();
         return var1 ? var2 : var2;
      });
      this.E.N(() -> {
         boolean var1 = w8.S;
         Object var10000 = this;
         if (!var1) {
            if (!this.q()) {
               return false;
            }

            var10000 = this.i.getValue();
         }

         boolean var2 = ((String)var10000).equals(b(-7442, 4348));
         return var1 ? var2 : var2;
      });
      this.E.R(b(-7434, -25820));
      this.v.N(() -> this.I.getValue().equals(b(-7530, 11321)));
      this.t.N(() -> {
         boolean var1 = w8.S;
         String var10000 = this.I.getValue();
         if (!var1) {
            if (!var10000.equals(b(-7530, 11321))) {
               return false;
            }

            var10000 = this.v.getValue();
         }

         boolean var2 = var10000.equals(b(-7544, -20679));
         return var1 ? var2 : !var2;
      });
      this.b.N(this::o);
      this.b.z(b(-7458, 19974));
      this.k.N(this::o);
      this.l.N(() -> {
         boolean var1 = w8.S;
         boolean var10000 = this.o();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.r.N(this::q);
   }

   public static wk J() {
      return D;
   }

   private boolean q() {
      return this.I.getValue().equals(b(-7460, 29369));
   }

   private boolean o() {
      return this.I.getValue().equals(b(-7436, 3255));
   }

   private boolean O() {
      return this.i.getValue().startsWith(b(-7478, -23280));
   }

   public mv R() {
      com.larpclient.loader.f7 var6 = null;
      boolean var1 = w8.S;
      wk var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return null;
         }

         var10000 = this;
      }

      f7 var2 = var10000.m();
      if (var2 == null) {
         return null;
      }

      label43: {
         label49: {
            Object var4 = this;
            if (!var1) {
               if (this.o()) {
                  break label49;
               }

               var4 = this.l.getValue();
            }

            boolean var5 = (Boolean)var4;
            if (!var1) {
               if (!var5) {
                  break label49;
               }

               var6 = var2;
               if (var1) {
                  break label43;
               }

               var5 = var2.onServer(this.I.getValue(), v());
            }

            if (!var5) {
               return null;
            }
         }

         var6 = var2;
      }

      mv var3 = var6.build(this.L());
      return var3.g().isBlank() ? null : var3;
   }

   private f7.z L() {
      return new f7.z(
         this.I.getValue(),
         this.i.getValue(),
         H.get(this.z.getValue()),
         this.E.getValue().equals(b(-7480, 8140)),
         this.v.getValue(),
         H.get(this.t.getValue()),
         this.b.getValue(),
         this.k.getValue().equals(b(-7484, 6328)) ? null : H.get(this.k.getValue())
      );
   }

   static String v() {
      boolean var0;
      Minecraft var1;
      ServerData var4;
      label28: {
         boolean var10000 = w8.S;
         var1 = Minecraft.getInstance();
         var0 = var10000;
         Minecraft var3 = var1;
         if (!var0) {
            if (var1 == null) {
               var4 = null;
               break label28;
            }

            var3 = var1;
         }

         var4 = var3.getCurrentServer();
      }

      ServerData var2 = var4;
      var4 = var2;
      if (!var0) {
         if (var2 == null) {
            return null;
         }

         var4 = var2;
      }

      return var4.ip != null && !var1.isLocalServer() ? b(var2.ip) : null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static String b(String var0) {
      int var10000 = (w8.S ? 1 : 0);
      String var2 = var0.strip().toLowerCase(Locale.ROOT);
      boolean var1 = (boolean)(var10000 != 0);
      String var4 = var2;
      if (!var1) {
         if (var2.startsWith("[")) {
            return var2;
         }

         var4 = var2;
      }

      int var3 = var4.indexOf(58);
      var10000 = var3;
      if (!var1) {
         if (var3 >= 0) {
            var2 = var2.substring(0, var3);
         }

         var10000 = (var2.endsWith(".") ? 1 : 0);
      }

      while (var10000 != 0) {
         if (var1) {
            return var2;
         }

         var2 = var2.substring(0, var2.length() - 1);
         if (var1) {
            break;
         }

         var10000 = (var2.endsWith(".") ? 1 : 0);
      }

      return var2;
   }

   public <T> List<T> U(List<T> var1, Predicate<T> var2, Function<T, String> var3) {
      int var8 = 0;
      boolean var4 = w8.S;
      wk var10000 = this;
      if (!var4) {
         if (!this.r.getValue()) {
            return var1;
         }

         var10000 = this;
      }

      if (!var4) {
         if (!var10000.q()) {
            return var1;
         }

         var10000 = this;
      }

      mv var5 = var10000.R();
      if (var5 == null) {
         return var1;
      }

      int var6 = -1;
      int var7 = 0;

      while (true) {
         label41:
         if (var7 < var1.size()) {
            var8 = (var2.test(var1.get(var7)) ? 1 : 0);
            if (var4) {
               break;
            }

            label38: {
               if (!var4) {
                  if (var8 == 0) {
                     break label38;
                  }

                  var8 = var7;
               }

               var6 = var8;
               if (!var4) {
                  break label41;
               }
            }

            var7++;
            if (!var4) {
               continue;
            }
         }

         var8 = var6;
         break;
      }

      return var8 < 0 ? var1 : this.m().placeInTab(var1, var6, var5, var3);
   }

   @Override
   public String getStatus() {
      wk var6 = null;
      boolean var10000 = w8.S;
      f7 var2 = this.W();
      boolean var1 = var10000;
      f7 var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var4 = var2;
      }

      mv var3;
      label45: {
         var3 = var4.build(this.L());
         var10000 = var3.g().isBlank();
         if (!var1) {
            if (var10000) {
               return b(-7527, 21552);
            }

            var6 = this;
            if (var1) {
               break label45;
            }

            var10000 = this.o();
         }

         if (var10000) {
            return "Showing " + var3.g().strip();
         }

         var6 = this.l.getValue();
      }

      var10000 = (Boolean)var6;
      if (!var1) {
         if (!var10000) {
            return "Showing " + var3.g().strip();
         }

         var10000 = var2.onServer(this.I.getValue(), v());
      }

      return !var10000 ? "Shows " + var3.g().strip() + " on " + this.I.getValue() : "Showing " + var3.g().strip();
   }

   private f7 m() {
      boolean var1 = w8.S;
      f7 var2;
      if (J) {
         var2 = s;
         if (!var1) {
            if (s == null) {
               return null;
            }

            var2 = s.get();
         }

         var2 = var2;
      } else {
         var2 = this.A;
      }

      return var2;
   }

   private f7 W() {
      boolean var1 = w8.S;
      f7 var2;
      if (J) {
         var2 = L;
         if (!var1) {
            if (L == null) {
               return null;
            }

            var2 = L.get();
         }

         var2 = var2;
      } else {
         var2 = this.A;
      }

      return var2;
   }

   public static void J(Supplier<f7> var0, Supplier<f7> var1) {
      if (!J) {
         throw new IllegalStateException(b(-7470, -2034));
      }

      s = Objects.requireNonNull(var0);
      L = Objects.requireNonNull(var1);
   }

   private static Map<String, ChatFormatting> h() {
      LinkedHashMap var0 = new LinkedHashMap();
      var0.put(b(-7446, -29418), ChatFormatting.RED);
      var0.put(b(-7480, 8140), ChatFormatting.GOLD);
      var0.put(b(-7432, -32483), ChatFormatting.GREEN);
      var0.put(b(-7537, -28128), ChatFormatting.YELLOW);
      var0.put(b(-7457, -19115), ChatFormatting.LIGHT_PURPLE);
      var0.put(b(-7538, -30250), ChatFormatting.WHITE);
      var0.put(b(-7536, -11319), ChatFormatting.BLUE);
      var0.put(b(-7531, -1616), ChatFormatting.DARK_GREEN);
      var0.put(b(-7427, -29245), ChatFormatting.DARK_RED);
      var0.put(b(-7443, -7852), ChatFormatting.DARK_AQUA);
      var0.put(b(-7461, -18229), ChatFormatting.DARK_PURPLE);
      var0.put(b(-7482, 16703), ChatFormatting.DARK_GRAY);
      var0.put(b(-7465, 20699), ChatFormatting.BLACK);
      var0.put(b(-7468, -27346), ChatFormatting.DARK_BLUE);
      var0.put(b(-7469, -13810), ChatFormatting.AQUA);
      var0.put(b(-7454, 19246), ChatFormatting.GRAY);
      return Collections.unmodifiableMap(var0);
   }

   private static String[] S() {
      ArrayList var0 = new ArrayList();
      var0.add(b(-7484, 6328));
      var0.addAll(H.keySet());
      return var0.toArray(String[]::new);
   }

   private static Map<String, String> t(String... var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for (byte var2 = 0; var2 < var0.length; var2 += 2) {
         var1.put(var0[var2], var0[var2 + 1]);
      }

      return Collections.unmodifiableMap(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private static final class h extends i {
      private final Map<String, String> n;

      h(String var1, String var2, String var3, Map<String, String> var4) {
         super(var1, var2, var3, var4.keySet().toArray(String[]::new));
         this.n = var4;
      }

      @Override
      public String getModeLabel(String var1) {
         return this.n.getOrDefault(var1, var1);
      }
   }
}
