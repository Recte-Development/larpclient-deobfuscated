package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.mk;
import com.larpclient.loader.p3;
import com.larpclient.loader.features.q8.bs;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import net.minecraft.network.chat.FormattedText;

public final class w3 extends Module {
   private static w3 D;
   private static  boolean r;
   private static Supplier<p3> b;
   private static Supplier<p3> N;
   private final p3 h;
   public static final String L = "Larp";
   public static final String P = "Vanilla";
   public static  List<String> k;
   public static  List<String> H;
   public final i G;
   public final i F;
   public final z n;
   public final z R;
   public final i p;
   public final z a;
   public final z s;
   public final com.larpclient.module.q V;
   public final com.larpclient.module.q O;
   public final com.larpclient.module.q z;
   public final z g;
   public final com.larpclient.module.q I;
   public final i d;
   public final i W;
   public final z E;
   public final z u;
   public final z A;
   public final z Q;
   public final com.larpclient.module.q T;
   private static  String[] c;
   private static  String[] e;

   public w3() {
      super(b(-30553, 840), b(-30554, 7622), Category.RENDER, -1);
      this.h = r ? null : new bs();
      this.G = this.addSetting(new i(b(-30538, 19265), b(-30591, -4128), b(-30539, -3067), b(-30539, -3067), b(-30555, 2790)));
      this.F = this.addSetting(new i(b(-30548, -29117), b(-30581, 17618), b(-30531, -28414), b(-30543, -25764), b(-30545, 6442)));
      this.n = this.addSetting(new z(b(-30565, 10581), b(-30592, 29046), 9.0, 6.0, 14.0, 0.5));
      this.R = this.addSetting(new z(b(-30564, -16599), b(-30556, -19795), 1.32, 1.1, 1.8, 0.02));
      this.p = this.addSetting(
         new i(b(-30532, -12782), b(-30529, -11321), b(-30468, 6723), b(-30468, 6723), b(-30588, 22424), b(-30577, -21808), b(-30563, 9557))
      );
      this.a = this.addSetting(new z(b(-30573, -8400), b(-30466, -30276), 0.45, 0.0, 1.0, 0.05));
      this.s = this.addSetting(new z(b(-30558, -21121), b(-30578, -13453), 6.0, 0.0, 14.0, 0.5));
      this.V = this.addSetting(new com.larpclient.module.q(b(-30542, 1578), b(-30467, -5146), false));
      this.O = this.addSetting(new com.larpclient.module.q(b(-30547, 22747), b(-30561, 1912), false));
      this.z = this.addSetting(new com.larpclient.module.q(b(-30583, -21376), b(-30536, 14569), true));
      this.g = this.addSetting(new z(b(-30546, -7384), b(-30586, 30442), 5.0, 1.0, 20.0, 1.0));
      this.I = this.addSetting(new com.larpclient.module.q(b(-30575, -8430), b(-30566, -14398), false));
      this.d = this.addSetting(new i(b(-30576, 11001), b(-30550, -19773), b(-30533, -17761), H.toArray(String[]::new)));
      this.W = this.addSetting(new i(b(-30570, 13708), b(-30559, -26714), b(-30568, -59), k.toArray(String[]::new)));
      this.E = this.addSetting(new z(b(-30544, 30254), b(-30560, 20457), 1.0, 0.3, 3.0, 0.1));
      this.u = this.addSetting(new z(b(-30584, 29807), b(-30589, -31166), 0.0, 0.0, 600.0, 10.0));
      this.A = this.addSetting(new z(b(-30579, 8479), b(-30562, -23936), 0.0, 0.0, 200.0, 1.0));
      this.Q = this.addSetting(new z(b(-30530, -5519), b(-30582, 2046), 0.0, -100.0, 300.0, 1.0));
      this.T = this.addSetting(new com.larpclient.module.q(b(-30465, 22524), b(-30571, 28346), true));
      D = this;
      BooleanSupplier var1 = () -> this.G.b(b(-30539, -3067));
      this.F.N(var1);
      this.n.N(var1);
      this.R.N(var1);
      this.s.N(() -> {
         boolean var2;
         w3 var3;
         label34: {
            var2 = wm.h;
            boolean var10000 = var1.getAsBoolean();
            if (!var2) {
               if (!var10000) {
                  return false;
               }

               var3 = this;
               if (var2) {
                  break label34;
               }

               var10000 = this.p.b(b(-30541, -2687));
            }

            if (var10000) {
               return false;
            }

            var3 = this;
         }

         boolean var4 = var3.p.b(b(-30540, -29392));
         return var2 ? var4 : !var4;
      });
      this.V.N(() -> {
         boolean var2 = wm.h;
         boolean var10000 = var1.getAsBoolean();
         if (!var2) {
            if (!var10000) {
               return false;
            }

            var10000 = this.p.b(b(-30574, 30640));
         }

         return var2 ? var10000 : var10000;
      });
      this.a.N(() -> {
         boolean var1x = wm.h;
         boolean var10000 = this.p.b(b(-30540, -29392));
         if (!var1x) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.g.N(this.z::getValue);
      this.d.N(this.I::getValue);
      this.E.N(() -> {
         boolean var1x = wm.h;
         boolean var10000 = this.W.b(b(-30540, -29392));
         if (!var1x) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.u.N(var1);
      this.A.N(var1);
      this.Q.N(var1);
      this.G.h(var0 -> gw.C(b(-30567, 17883), b(-30552, 22681), var0));
   }

   public static w3 D() {
      return D;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   @Override
   public void onEnable() {
      gw.C(b(-30567, 17883), b(-30590, -9655), this.G.getValue(), this.F.getValue(), this.p.getValue(), this.z.getValue(), this.I.getValue());
   }

   @Override
   public void onDisable() {
      gw.a(b(-30551, -613), b(-30580, -31492));
   }

   public static boolean k() {
      boolean var0 = wm.h;
      w3 var10000 = D;
      if (!var0) {
         if (D == null) {
            return false;
         }

         var10000 = D;
      }

      boolean var1 = var10000.isRuntimeActive();
      return var0 ? var1 : var1;
   }

   public static boolean q() {
      boolean var0 = wm.h;
      boolean var10000 = k();
      if (!var0) {
         if (!var10000) {
            return false;
         }

         var10000 = D.G.b(b(-30557, -7855));
      }

      return var0 ? var10000 : var10000;
   }

   public static boolean X() {
      return k();
   }

   public static void v(GuiMessage var0, List<GuiMessage> var1, List<Line> var2) {
      boolean var3 = wm.h;
      if (k() && var0 != null) {
         p3 var4 = B$p3();
         p3 var10000 = var4;
         if (!var3) {
            if (var4 == null) {
               return;
            }

            var10000 = var4;
         }

         var10000.arrive(D, var0, var1, var2);
      }
   }

   public static int V(int var0) {
      boolean var1 = wm.h;
      byte var10000 = (byte)(k() ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            return var0;
         }

         var10000 = D.T.getValue();
      }

      if (var1) {
         return var10000;
      } else {
         return var10000 != 0 ? Math.max(var0, 1000) : var0;
      }
   }

   public static FormattedText F(GuiMessage var0, FormattedText var1) {
      boolean var2 = wm.h;
      if (k() && var0 != null) {
         if (var2) {
            return var1;
         }

         if (var1 != null) {
            p3 var3 = B$p3();
            p3 var4 = var3;
            if (!var2) {
               if (var3 == null) {
                  return var1;
               }

               var4 = var3;
            }

            return var4.display(D, var0, var1);
         }
      }

      return var1;
   }

   public static ChatGraphicsAccess d(ChatGraphicsAccess var0) {
      boolean var1 = wm.h;
      if (k()) {
         if (var1) {
            return var0;
         }

         if (var0 != null) {
            p3 var2 = B$p3();
            p3 var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return var0;
               }

               var3 = var2;
            }

            return var3.wrap(var0);
         }
      }

      return var0;
   }

   public static void h(GuiGraphicsExtractor var0) {
      boolean var1 = wm.h;
      p3 var2 = var0 == null ? A() : (k() ? B() : null);
      p3 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      var10000.frame(var0);
   }

   public static void z(Line var0, float var1) {
      boolean var10000 = wm.h;
      p3 var3 = A$p3();
      boolean var2 = var10000;
      p3 var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.line(var0, var1);
   }

   public static void b() {
      boolean var10000 = wm.h;
      p3 var1 = A$p3();
      boolean var0 = var10000;
      p3 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.endLine();
   }

   public static void Z(ChatGraphicsAccess var0) {
      boolean var10000 = wm.h;
      p3 var2 = A$p3();
      boolean var1 = var10000;
      p3 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.flush(var0);
   }

   public static void H(ChatGraphicsAccess var0) {
      boolean var10000 = wm.h;
      p3 var2 = A$p3();
      boolean var1 = var10000;
      p3 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.finish(var0);
   }

   public static int A() {
      boolean var0 = wm.h;
      byte var10000 = (byte)(k() ? 1 : 0);
      if (!var0) {
         if (var10000 != 0) {
            w3 var1 = D;
            return Objects.hash(
               true, var1.G.getValue(), var1.F.getValue(), var1.I.getValue(), var1.d.getValue(), var1.u.getValue(), var1.n.getValue(), mk.W, mk.D
            );
         }

         var10000 = 0;
      }

      return var10000;
   }

   public static int F(int var0) {
      boolean var1 = wm.h;
      int var10000 = (q() ? 1 : 0);
      if (!var1) {
         label20:
         if (var10000 != 0) {
            double var3;
            var10000 = (var3 = D.u.getValue() - 1.0) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
            if (!var1) {
               if (var10000 < 0) {
                  break label20;
               }

               var10000 = Math.max(40, (int)Math.floor(D.u.getValue() / t() + 1.0E-4));
            }

            return var10000;
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static Object N(Object var0) {
      return !q() ? var0 : Math.clamp(D.R.getValue() - 1.0, 0.0, 1.0);
   }

   public static float t() {
      return q() ? (float)(D.n.getValue() / 9.0) : 1.0F;
   }

   public static float v() {
      return q() ? D.A.getValue().floatValue() : 0.0F;
   }

   public static float W() {
      return q() ? D.Q.getValue().floatValue() : 0.0F;
   }

   public static String R() {
      boolean var0 = wm.h;
      Object var10000 = D;
      if (!var0) {
         if (D == null) {
            return b(-30468, 6723);
         }

         var10000 = D.p.getValue();
      }

      return (String)var10000;
   }

   public static float B() {
      boolean var0 = wm.h;
      Object var10000 = D;
      if (!var0) {
         if (D == null) {
            return 0.45F;
         }

         var10000 = D.a.getValue();
      }

      return ((Double)var10000).floatValue();
   }

   public static float C() {
      boolean var0 = wm.h;
      Object var10000 = D;
      if (!var0) {
         if (D == null) {
            return 6.0F;
         }

         var10000 = D.s.getValue();
      }

      return ((Double)var10000).floatValue();
   }

   public static boolean h() {
      boolean var0 = wm.h;
      Object var10000 = D;
      if (!var0) {
         if (D == null) {
            return false;
         }

         var10000 = D.V.getValue();
      }

      boolean var1 = (Boolean)var10000;
      return var0 ? var1 : var1;
   }

   public static boolean f() {
      boolean var0 = wm.h;
      Object var10000 = D;
      if (!var0) {
         if (D == null) {
            return false;
         }

         var10000 = D.O.getValue();
      }

      boolean var1 = (Boolean)var10000;
      return var0 ? var1 : var1;
   }

   public static String S() {
      boolean var0 = wm.h;
      Object var10000 = D;
      if (!var0) {
         if (D == null) {
            return b(-30540, -29392);
         }

         var10000 = D.W.getValue();
      }

      return (String)var10000;
   }

   public static double O() {
      boolean var0 = wm.h;
      Object var10000 = D;
      if (!var0) {
         if (D == null) {
            return 1.0;
         }

         var10000 = D.E.getValue();
      }

      return (Double)var10000;
   }

   private static p3 B$p3() {
      w3 var1 = D;
      boolean var0 = wm.h;
      if (var1 == null) {
         return null;
      }

      p3 var2;
      if (r) {
         var2 = b;
         if (!var0) {
            if (b == null) {
               return null;
            }

            var2 = b.get();
         }

         var2 = var2;
      } else {
         var2 = var1.h;
      }

      return var2;
   }

   private static p3 A$p3() {
      w3 var1 = D;
      boolean var0 = wm.h;
      if (var1 == null) {
         return null;
      }

      p3 var2;
      if (r) {
         var2 = N;
         if (!var0) {
            if (N == null) {
               return null;
            }

            var2 = N.get();
         }

         var2 = var2;
      } else {
         var2 = var1.h;
      }

      return var2;
   }

   public static void o(Supplier<p3> var0, Supplier<p3> var1) {
      if (!r) {
         throw new IllegalStateException(b(-30585, -5941));
      }

      b = Objects.requireNonNull(var0);
      N = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
