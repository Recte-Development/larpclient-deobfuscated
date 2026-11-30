package com.larpclient.module;

import com.larpclient.a6;
import com.larpclient.gw;
import com.larpclient.m_;
import com.larpclient.q7;
import com.larpclient.q_;
import com.larpclient.qe;
import com.larpclient.qm;
import com.larpclient.rj;
import com.larpclient.rm;
import com.larpclient.loader.ul;
import com.larpclient.loader.features.q2.b1;
import com.larpclient.mixin.CombatLocalPlayerAccessor;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class v6 extends Module {
   private static v6 m;
   public static volatile boolean f;
   private final i o = (i)this.addSetting(new i(b(-18648, -8371), b(-18658, 1946), b(-18641, -6455), b(-18653, 23598), b(-18503, 27779))).R(b(-18549, 27839));
   private final i RR = this.addSetting(
      new i(b(-18462, -31265), b(-18513, 23380), b(-18439, 20294), b(-18440, 16918), b(-18488, 22685), b(-18517, 17515), b(-18460, -28835), b(-18449, 13024)) {
         @Override
         public void setValue(String var1) {
            super.setValue(v6.e(var1));
         }

         @Override
         public boolean acceptsValue(String var1) {
            return super.acceptsValue(v6.e(var1));
         }
      }
   );
   private final i a = this.addSetting(new i(b(-18470, -4236), b(-18463, -11601), b(-18654, -4812), b(-18662, 14421), b(-18654, -4812)) {
      @Override
      public void setValue(String var1) {
         super.setValue(v6.r(var1));
      }

      @Override
      public boolean acceptsValue(String var1) {
         return super.acceptsValue(v6.r(var1));
      }
   });
   private final i J = this.addSetting(new i(b(-18555, -17642), b(-18544, 11634), b(-18683, 25), b(-18688, -24824), b(-18458, -28377)) {
      private static  String[] c;
      private static  String[] d;

      @Override
      public void setValue(String var1) {
         boolean var2 = v6.q;
         String var10001 = "1.9+";
         if (!var2) {
            var10001 = var10001.equals(var1) ? "1.9" : var1;
         }

         super.setValue(var10001);
      }

      @Override
      public boolean acceptsValue(String var1) {
         boolean var2 = v6.q;
         boolean var10000 = "1.9+".equals(var1);
         if (!var2) {
            if (!var10000) {
               var10000 = super.acceptsValue(var1);
               if (var2) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      }

      @Override
      public String getModeLabel(String var1) {
         boolean var2 = v6.q;
         String var10000 = a(-17838, -24096);
         if (!var2) {
            var10000 = var10000.equals(var1) ? "1.9+" : var1;
         }

         return var10000;
      }

      @Override
      public String getValueAsString() {
         return this.getModeLabel(this.getValue());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   });
   private final z k = this.addSetting(new z(b(-18481, -18664), b(-18469, -3405), 3.0, 2.0, 6.0, 0.1));
   private final z F = this.addSetting(new z(b(-18542, -28015), b(-18489, 7205), 1.5, 0.0, 9.0, 0.1));
   private final z Y = this.addSetting(new z(b(-18631, -13820), b(-18529, -22635), 360.0, 30.0, 360.0, 5.0));
   private final com.larpclient.module.q Rz = this.addSetting(new com.larpclient.module.q(b(-18543, -1464), b(-18526, -32747), true));
   private final com.larpclient.module.q n = this.addSetting(new com.larpclient.module.q(b(-18559, -24511), b(-18509, 26330), true));
   private final com.larpclient.module.q s = this.addSetting(new com.larpclient.module.q(b(-18434, 22745), b(-18669, -19101), false));
   private final com.larpclient.module.q RV = this.addSetting(new com.larpclient.module.q(b(-18487, 14211), b(-18444, -27255), true));
   private final com.larpclient.module.q M = this.addSetting(new com.larpclient.module.q(b(-18433, -2768), b(-18647, -32209), true));
   private final i u = this.addSetting(new i(b(-18491, 10984), b(-18523, -21257), b(-18448, 22684), b(-18477, 425), b(-18474, -1244), b(-18441, 9586)));
   private final i B = this.addSetting(
      new i(b(-18655, -12259), b(-18661, 25272), b(-18640, 3486), b(-18686, 27806), b(-18508, -22727), b(-18541, -14611), b(-18553, 18832), b(-18524, 31218))
   );
   private final com.larpclient.module.q Q = this.addSetting(new com.larpclient.module.q(b(-18627, 9401), b(-18671, -27739), false));
   private final z RB = this.addSetting(new z(b(-18634, -6890), b(-18499, 20049), 1.0, 0.0, 4.0, 0.1));
   private final z P = this.addSetting(new z(b(-18545, -18134), b(-18511, -8100), 0.2, 0.0, 1.0, 0.05));
   private final com.larpclient.module.q A = this.addSetting(new com.larpclient.module.q(b(-18479, -17182), b(-18485, 3321), true));
   private final com.larpclient.module.q C = this.addSetting(new com.larpclient.module.q(b(-18652, 12700), b(-18676, 21581), true));
   private final com.larpclient.module.q X = this.addSetting(new com.larpclient.module.q(b(-18637, 232), b(-18492, -22180), true));
   private final com.larpclient.module.q V = this.addSetting(new com.larpclient.module.q(b(-18473, -28319), b(-18465, -12210), true));
   private final com.larpclient.module.q E = this.addSetting(new com.larpclient.module.q(b(-18483, 2450), b(-18496, -31049), true));
   private final i D = this.addSetting(new i(b(-18447, -16825), b(-18438, 32711), b(-18449, 13024), b(-18449, 13024), b(-18502, -26389), b(-18441, 9586)));
   private final com.larpclient.module.q l = this.addSetting(new com.larpclient.module.q(b(-18650, -13588), b(-18498, 14375), false));
   private final com.larpclient.module.q G = this.addSetting(new com.larpclient.module.q(b(-18454, 17997), b(-18501, 6800), false));
   private final com.larpclient.module.q d = this.addSetting(new com.larpclient.module.q(b(-18644, 25085), b(-18436, -19760), true));
   private final com.larpclient.module.q H = this.addSetting(new com.larpclient.module.q(b(-18468, 2374), b(-18445, 21556), false));
   private final com.larpclient.module.q v = this.addSetting(new com.larpclient.module.q(b(-18643, 4287), b(-18521, -8513), true));
   private final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q(b(-18518, -1674), b(-18476, -25625), true));
   private final com.larpclient.module.q w = this.addSetting(new com.larpclient.module.q(b(-18642, -11173), b(-18645, 1825), true));
   private final com.larpclient.module.q U = this.addSetting(new com.larpclient.module.q(b(-18459, -4994), b(-18480, 19239), false));
   private final com.larpclient.module.q RK = this.addSetting(new com.larpclient.module.q(b(-18550, 9689), b(-18520, 27346), false));
   private final com.larpclient.module.q N = this.addSetting(new com.larpclient.module.q(b(-18493, 32170), b(-18680, -19705), false));
   private final com.larpclient.module.q e = this.addSetting(new com.larpclient.module.q(b(-18557, 14288), b(-18497, 29656), false));
   private final com.larpclient.module.q t = this.addSetting(new com.larpclient.module.q(b(-18457, -17601), b(-18665, 15301), false));
   private final com.larpclient.module.q z = this.addSetting(new com.larpclient.module.q(b(-18516, -27119), b(-18538, -30547), false));
   private final i Rr = this.addSetting(new i(b(-18668, 19768), b(-18552, 16424), b(-18651, 18521), b(-18651, 18521), b(-18635, 26398)));
   private final i I = this.addSetting(
      new i(b(-18494, 24574), b(-18514, -25017), b(-18500, 14961), b(-18495, 19760), b(-18660, 30372), b(-18558, -1239), b(-18441, 9586))
   );
   private final z Rd = this.addSetting(new z(b(-18461, -94), b(-18522, -13997), 8.0, 4.0, 16.0, 0.5));
   private final z y = this.addSetting(new z(b(-18442, -22046), b(-18657, -11453), 11.0, 4.0, 16.0, 0.5));
   private final com.larpclient.module.q b = this.addSetting(new com.larpclient.module.q(b(-18446, 10630), b(-18512, -30197), false));
   private final com.larpclient.module.q Rs = this.addSetting(new com.larpclient.module.q(b(-18535, -31586), b(-18531, 24887), true) {
      private static  String d;

      @Override
      public String getDisplayName() {
         return d;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final com.larpclient.module.q RW = this.addSetting(new com.larpclient.module.q(b(-18554, 3867), b(-18681, 31421), true));
   private final i j = this.addSetting(
      new i(b(-18537, -326), b(-18472, 31306), b(-18626, 19615), b(-18649, -1738), b(-18548, -25632), b(-18540, 17389), b(-18482, 8138))
   );
   private final com.larpclient.module.q K = this.addSetting(new com.larpclient.module.q(b(-18466, 132), b(-18455, 24156), false));
   private final z RE = this.addSetting(new z(b(-18679, -3886), b(-18547, 20431), 28.0, 10.0, 80.0, 1.0));
   private final com.larpclient.module.q O = this.addSetting(new com.larpclient.module.q(b(-18528, 28866), b(-18674, 13432), true));
   private final z Rm = this.addSetting(new z(b(-18507, -24885), b(-18490, 14196), 3.5, 1.0, 6.0, 0.5));
   private final com.larpclient.module.q RC = this.addSetting(new com.larpclient.module.q(b(-18670, -492), b(-18659, -16589), false));
   private final com.larpclient.module.q x = this.addSetting(new com.larpclient.module.q(b(-18435, 18897), b(-18646, 13972), true));
   private final z S = this.addSetting(new z(b(-18672, 4956), b(-18533, -4912), 2.0, 1.0, 6.0, 0.5));
   private final z h = this.addSetting(new z(b(-18536, -20426), b(-18684, -7444), 0.65, 0.05, 1.0, 0.05));
   private final com.larpclient.module.q p = this.addSetting(new com.larpclient.module.q(b(-18515, 15322), b(-18452, 19115), false));
   private final com.larpclient.module.q Rf = this.addSetting(new com.larpclient.module.q(b(-18478, -29493), b(-18464, 8170), true));
   private final com.larpclient.module.q c = this.addSetting(new com.larpclient.module.q(b(-18443, -26005), b(-18675, 28856), true));
   private final ul.a r = new ul.a(
      this.RR,
      this.a,
      this.J,
      this.k,
      this.F,
      this.Y,
      this.Rz,
      this.n,
      this.s,
      this.RV,
      this.M,
      this.u,
      this.B,
      this.Q,
      this.RB,
      this.C,
      this.X,
      this.V,
      this.E,
      this.D,
      this.l,
      this.G,
      this.d,
      this.H,
      this.v,
      this.g,
      this.w,
      this.Rd,
      this.y,
      this.b,
      this.Rs,
      this.RW,
      this.j,
      this.K,
      this.RE
   );
   private static  boolean T;
   private static Supplier<ul> L;
   private static Supplier<ul> W;
   private ul R7;
   private ul i;
   private String RZ = b(-18667, -22393);
   private int R;
   private int R8 = Integer.MIN_VALUE;
   public static boolean q;
   private static  String[] cb;
   private static  String[] db;

   public v6() {
      super(b(-18663, 10232), b(-18639, 9108), Category.COMBAT, -1);
      m = this;
      this.RB.N(this.Q::getValue);
      this.I.N(() -> this.Rr.b(b(-18635, 26398)));
      boolean var10000 = q;
      this.V.N(() -> {
         boolean var1x = q;
         boolean var10000x = this.u.b(b(-18441, 9586));
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.E.N(() -> {
         boolean var1x = q;
         boolean var10000x = this.n$Z();
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.Rd.N(this::n);
      this.y.N(this::n);
      this.RE.N(this.K::getValue);
      boolean var1 = var10000;
      this.Rm.N(this.O::getValue);
      this.RC.N(this.O::getValue);
      this.S.N(this.x::getValue);
      this.h.N(this.x::getValue);
      this.p.N(this.x::getValue);
      this.Rf.N(this.x::getValue);
      this.c.N(this.x::getValue);
      this.RR.h(var1x -> this.t("Rotation engine: " + var1x));
      if (var1) {
         Module.Z = !Module.Z;
      }
   }

   public static v6 t() {
      return m;
   }

   @Override
   public String getDisplayName() {
      return b(-18628, -10947);
   }

   public boolean c() {
      return this.o.b(b(-18664, -13253));
   }

   @Override
   public i keybindMode() {
      return this.o;
   }

   @Override
   public void toggle() {
      boolean var1 = q;
      v6 var10000 = this;
      if (!var1) {
         label29:
         if (this.c()) {
            Minecraft var2 = mc;
            if (!var1) {
               if (mc == null) {
                  break label29;
               }

               var2 = mc;
            }

            if (!var1) {
               if (var2.gui == null) {
                  break label29;
               }

               var2 = mc;
            }

            if (var2.gui.screen() == null) {
               this.setEnabled(true);
               if (!var1) {
                  return;
               }
            }
         }

         var10000 = this;
      }

      var10000.toggle();
   }

   private boolean M() {
      boolean var1 = q;
      v6 var10000 = this;
      if (!var1) {
         if (!this.c()) {
            return true;
         }

         var10000 = this;
      }

      int var2 = var10000.getKeyBind();
      int var3 = var2;
      if (!var1) {
         label46:
         if (q_.l(var2)) {
            Minecraft var4 = mc;
            if (!var1) {
               if (mc.getWindow() == null) {
                  break label46;
               }

               var4 = mc;
            }

            if (!var1) {
               if (var4.gui.screen() != null) {
                  return false;
               }

               var4 = mc;
            }

            if (!var1) {
               if (!var4.isWindowActive()) {
                  return false;
               }

               var4 = mc;
            }

            return q_.i(var4.getWindow().handle(), var2);
         }

         var3 = 0;
      }

      return (var3 != 0);
   }

   private static String r(String var0) {
      boolean var1 = q;
      String var10000 = b(-18560, 16581);
      if (!var1) {
         label28:
         if (!var10000.equalsIgnoreCase(var0)) {
            var10000 = b(-18673, 30893);
            if (!var1) {
               if (var10000.equalsIgnoreCase(var0)) {
                  break label28;
               }

               var10000 = b(-18551, -5586);
            }

            if (!var1) {
               if (var10000.equalsIgnoreCase(var0)) {
                  return b(-18654, -4812);
               }

               var10000 = var0;
            }

            return var10000;
         }

         var10000 = b(-18453, -17373);
      }

      return var10000;
   }

   private static String e(String var0) {
      boolean var1 = q;
      String var10000 = b(-18532, -29743);
      if (!var1) {
         if (var10000.equalsIgnoreCase(var0)) {
            return b(-18449, 13024);
         }

         var10000 = b(-18475, 30225);
      }

      if (!var1) {
         if (!var10000.equals(var0)) {
            var10000 = b(-18638, 5161);
            if (var1) {
               return var10000;
            }

            if (!var10000.equals(var0)) {
               var10000 = b(-18556, 24527);
               if (var1) {
                  return var10000;
               }

               if (!var10000.equals(var0)) {
                  return var0;
               }
            }
         }

         var10000 = b(-18440, 16918);
      }

      return var10000;
   }

   @Override
   public boolean allowsScreenInteractions() {
      boolean var1 = q;
      boolean var10000 = this.N.getValue();
      if (!var1) {
         var10000 = !var10000;
      }

      return var10000;
   }

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.M, com.larpclient.module.y.U);
   }

   public List<p<?>> e() {
      return List.of(this.RR, this.a, this.Rr, this.I, this.B, this.Q, this.RB, this.Rs, this.A);
   }

   public List<p<?>> A() {
      return List.of(this.J, this.k, this.F, this.P, this.X, this.u, this.V, this.D, this.b, this.E, this.Rd, this.y, this.C, this.K, this.RE);
   }

   public List<p<?>> W() {
      return List.of(this.Rz, this.n, this.s, this.RV, this.M);
   }

   public List<p<?>> y() {
      return List.of(this.Y, this.j, this.RW);
   }

   public List<p<?>> h() {
      return List.of(this.l, this.G, this.d, this.H, this.v, this.g);
   }

   public List<p<?>> j() {
      return List.of(this.w, this.U, this.RK, this.N, this.e, this.t, this.z);
   }

   public List<p<?>> w() {
      return List.of(this.O, this.Rm, this.RC, this.x, this.S, this.h, this.p, this.Rf, this.c);
   }

   @Override
   public void onEnable() {
      boolean var10000 = q;
      this.R = 3;
      this.R8 = Integer.MIN_VALUE;
      boolean var1 = var10000;
      ul var2 = this.k();
      if (!var1) {
         if (var2 != null) {
            var2.enable(this);
         }

         this.i = var2;
         f = false;
         this.RZ = b(-18525, -22574);
         gw.C(
            b(-18437, 3317),
            "Movement: Reference="
               + this.Rr.getValue()
               + "; Move Fix="
               + this.I.getValue()
               + "; vanilla sprint eligibility; attacks wait for matching sprint reports"
         );
      }
   }

   @Override
   public void onDisable() {
      label17: {
         label16: {
            boolean var1 = q;
            ul var2 = this.k();
            if (!var1) {
               if (var2 == null) {
                  break label16;
               }

               var2.disable(this);
            }

            if (!var1) {
               break label17;
            }
         }

         this.n();
      }

      this.RZ = b(-18525, -22574);
   }

   @Override
   public void onTick() {
      net.minecraft.client.player.@org.jspecify.annotations.Nullable LocalPlayer var4 = null;
      boolean var1 = q;
      ul var2 = this.n$ul();
      if (!var1) {
         if (var2 == null) {
            this.n();
            this.RZ = b(-18506, -11189);
            return;
         }

         var2.returnShieldSlot();
      }

      v6 var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.M()) {
            var2.pause(this, b(-18451, 21824));
            return;
         }

         var10000 = this;
      }

      label44: {
         label51: {
            boolean var3 = q7.z(var10000);
            if (!var1) {
               if (!var3) {
                  break label44;
               }

               var4 = mc.player;
               if (var1) {
                  break label51;
               }

               var3 = mc.player.isSpectator();
            }

            if (var3) {
               break label44;
            }

            var4 = mc.player;
         }

         if (var4.isAlive()) {
            var2.tick(this, this.r, this.A$String());
            return;
         }
      }

      var2.pause(this, b(-18625, 732));
   }

   private void n() {
      f = false;
      qe.i(qe.i.j);
   }

   private ul n$ul() {
      boolean var1 = q;
      if (!T) {
         return this.o();
      }

      ul var3;
      label31: {
         var3 = L;
         if (!var1) {
            if (L == null) {
               var3 = null;
               break label31;
            }

            var3 = L.get();
         }

         var3 = var3;
      }

      ul var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return var2;
            }

            if (var2 != this.i) {
               this.i = var2;
               var2.enable(this);
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private ul k() {
      boolean var1 = q;
      ul var2;
      if (T) {
         var2 = W;
         if (!var1) {
            if (W == null) {
               return null;
            }

            var2 = W.get();
         }

         var2 = var2;
      } else {
         var2 = this.o();
      }

      return var2;
   }

   private ul o() {
      boolean var1 = q;
      v6 var10000 = this;
      if (!var1) {
         if (this.R7 == null) {
            this.R7 = new b1();
         }

         var10000 = this;
      }

      return var10000.R7;
   }

   public static void G(Supplier<ul> var0, Supplier<ul> var1) {
      if (!T) {
         throw new IllegalStateException(b(-18636, 20751));
      }

      L = Objects.requireNonNull(var0);
      W = Objects.requireNonNull(var1);
   }

   private LivingEntity b() {
      boolean var10000 = q;
      ul var2 = this.k();
      boolean var1 = var10000;
      ul var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.target();
   }

   public double D(LivingEntity var1) {
      boolean var10000 = q;
      ul var3 = this.k();
      boolean var2 = var10000;
      ul var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return Math.max(0.0, this.O());
         }

         var4 = var3;
      }

      return var4.meleeReach(this, this.r, var1);
   }

   public static double L(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var13 = var0 * var0 + var2 * var2;
      boolean var12 = q;
      double var10000 = var13;
      if (!var12) {
         if (var13 <= 1.0E-6) {
            return 0.0;
         }

         var10000 = 1.0 / Math.sqrt(var13);
      }

      double var15 = var10000;
      return Math.abs((var8 - var4) * var0 * var15 + (var10 - var6) * var2 * var15);
   }

   public static double T(double var0, double var2, boolean var4) {
      boolean var5 = q;
      double var10000 = var0;
      double var10001 = var2;
      if (!var5) {
         var10000 = var0 * var2;
         var10001 = var4 ? 0.15 : 0.4;
      }

      double var6 = var10000 * var10001;
      return Mth.clamp(var6, 0.0, var4 ? 0.08 : 0.25);
   }

   private boolean n$Z() {
      return this.J.b(b(-18527, 2778));
   }

   private String A$String() {



      boolean var8 = false;
      Boolean var10 = null;
      v6 var11 = null;
      v6 var13 = null;
      Boolean var16 = null;
      v6 var9 = null;
      boolean var1 = q;
      Minecraft var10000 = mc;
      if (!var1) {
         if (mc.player == null) {
            return b(-18632, -21367);
         }

         var10000 = mc;
      }

      if (var10000.level != null) {
         vi var3;
         label215: {
            vb var2 = vb.p$vb();
            var3 = rm.O(vi.class);
            vb var5 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label215;
               }

               var5 = var2;
            }

            if (!var1) {
               if (!var5.isRuntimeActive()) {
                  break label215;
               }

               var5 = var2;
            }

            if (rj.g(var5)) {
               return b(-18484, 1127);
            }
         }

         label216: {
            vi var6 = var3;
            if (!var1) {
               if (var3 == null) {
                  break label216;
               }

               var6 = var3;
            }

            if (!var1) {
               if (!var6.isRuntimeActive()) {
                  break label216;
               }

               var6 = var3;
            }

            if (rj.g(var6)) {
               return b(-18467, 5583);
            }
         }

         label183: {
            label217: {
               vk var4 = vk.r();
               vk var7 = var4;
               if (!var1) {
                  if (var4 == null) {
                     break label217;
                  }

                  var7 = var4;
               }

               var8 = var7.isRuntimeActive();
               if (var1) {
                  break label183;
               }

               if (var8) {
                  var8 = rj.g(var4);
                  if (var1) {
                     break label183;
                  }

                  if (var8) {
                     return b(-18630, -14281);
                  }
               }
            }

            var8 = vq.y();
         }

         label218: {
            label169: {
               label219: {
                  if (!var1) {
                     if (var8) {
                        return b(-18685, -1048);
                     }

                     var9 = this;
                     if (var1) {
                        break label219;
                     }

                     var8 = this.w.getValue();
                  }

                  if (var8) {
                     var10 = com.larpclient.module.d.Z();
                     if (var1) {
                        break label169;
                     }

                     if (var10) {
                        return b(-18687, -20220);
                     }
                  }

                  var11 = this.U;
                  if (var1) {
                     break label218;
                  }

                  var9 = this.U.getValue();
               }

               var10 = (Boolean)var9;
            }

            if (var10) {
               var11 = this;
               if (var1) {
                  break label218;
               }

               if (this.s()) {
                  return b(-18682, -18542);
               }
            }

            var11 = this.RK.getValue();
         }

         label221: {
            Boolean var12 = (Boolean)var11;
            if (!var1) {
               label145: {
                  if (var12) {
                     var13 = this;
                     if (var1) {
                        break label145;
                     }

                     if (this.H()) {
                        return b(-18629, 23220);
                     }
                  }

                  var13 = this.N.getValue();
               }

               if (var1) {
                  break label221;
               }

               var12 = (Boolean)var13;
            }

            if (var12) {
               var13 = mc.gui;
               if (var1) {
                  break label221;
               }

               if (mc.gui.screen() != null) {
                  return b(-18656, 24854);
               }
            }

            var13 = this.e.getValue();
         }

         label131: {
            label223: {
               Boolean var14 = (Boolean)var13;
               if (!var1) {
                  label127: {
                     if (var14) {
                        var15 = mc.player;
                        if (var1) {
                           break label127;
                        }

                        if (mc.player.isInLava()) {
                           return b(-18456, 28477);
                        }
                     }

                     var15 = this.t.getValue();
                  }

                  if (var1) {
                     break label223;
                  }

                  var14 = (Boolean)var15;
               }

               if (var14) {
                  var16 = com.larpclient.module.d.u();
                  if (var1) {
                     break label131;
                  }

                  if (var16) {
                     return b(-18450, -18726);
                  }
               }

               var15 = this.z.getValue();
            }

            var16 = (Boolean)var15;
         }

         if (!var1) {
            if (!var16) {
               return null;
            }

            if (var1) {
               return mc.player.isUnderWater() ? b(-18633, -3090) : null;
            }

            var16 = mc.player.isInWater();
         }

         if (var16) {
            return b(-18633, -3090);
         } else {
            return mc.player.isUnderWater() ? b(-18633, -3090) : null;
         }
      } else {
         return b(-18632, -21367);
      }
   }

   private boolean s() {
      boolean var1;
      Minecraft var10000;
      var1 = q;
      var10000 = mc;
      label48:
      if (!var1) {
         if (mc.gameMode != null) {
            var10000 = mc;
            if (var1) {
               break label48;
            }

            if (mc.gameMode.isDestroying()) {
               return true;
            }
         }

         var10000 = mc;
      }

      if (!var1) {
         if (var10000.options == null) {
            return false;
         }

         var10000 = mc;
      }

      if (!var1) {
         if (!var10000.options.keyAttack.isDown()) {
            return false;
         }

         var10000 = mc;
      }

      if (!var1) {
         if (var10000.hitResult == null) {
            return false;
         }

         var10000 = mc;
      }

      return var10000.hitResult.getType() == Type.BLOCK;
   }

   private boolean H() {
      boolean var1 = q;
      Minecraft var10000 = mc;
      if (!var1) {
         if (mc.options == null) {
            return false;
         }

         var10000 = mc;
      }

      if (!var1) {
         if (!var10000.options.keyUse.isDown()) {
            return false;
         }

         var10000 = mc;
      }

      boolean var2 = var10000.player.getMainHandItem().getItem() instanceof BlockItem;
      if (!var1) {
         if (!var2) {
            boolean var3 = mc.player.getOffhandItem().getItem() instanceof BlockItem;
            if (var1) {
               return var3;
            }

            if (!var3) {
               return false;
            }
         }

         var2 = true;
      }

      return var2;
   }

   private static e G(LocalPlayer var0) {
      CombatLocalPlayerAccessor var1 = (CombatLocalPlayerAccessor)var0;
      return new e(var1.larpYRotLast(), var1.larpXRotLast());
   }

   public boolean q() {
      boolean var1 = q;
      v6 var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.b() == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = q7.J(var10000);
      return var1 ? var2 : var2;
   }

   public boolean B() {
      boolean var1 = q;
      v6 var10000 = this;
      if (!var1) {
         if (!this.q()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.Rr.b(b(-18635, 26398))) {
            return false;
         }

         var10000 = this;
      }

      return var10000.I.b(b(-18441, 9586)) && qe.E() == qe.i.j;
   }

   public static Input V(LocalPlayer var0, Input var1) {
      net.minecraft.world.entity.LivingEntity var17 = null;
      float var20 = 0;
      com.larpclient.module.i var22 = null;
      int var23 = 0;
      Input var25 = null;
      boolean var2;
      v6 var3;
      ul var15;
      label168: {
         var3 = m;
         var2 = q;
         v6 var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               var15 = null;
               break label168;
            }

            var10000 = var3;
         }

         var15 = var10000.k();
      }

      ul var4;
      label162: {
         var4 = var15;
         var15 = var4;
         if (!var2) {
            if (var4 == null) {
               var17 = null;
               break label162;
            }

            var15 = var4;
         }

         var17 = var15.target();
      }

      LivingEntity var5 = var17;
      v6 var18 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1;
         }

         var18 = var3;
      }

      if (var18.isRuntimeActive() && var5 != null && var0 != null) {
         label147: {
            Input var19 = var1;
            if (!var2) {
               if (var1.forward() == var1.backward()) {
                  var20 = 0.0F;
                  break label147;
               }

               var19 = var1;
            }

            var20 = var19.forward() ? 1.0F : -1.0F;
         }

         label141: {
            boolean var7;
            label172: {
               float var6;
               label139: {
                  label173: {
                     var6 = var20;
                     var7 = var1.sprint();
                     boolean var21 = var4.resetting(var0);
                     if (!var2) {
                        if (var21) {
                           var7 = false;
                           if (!var2) {
                              break label172;
                           }
                        }

                        var22 = var3.D;
                        if (var2) {
                           break label173;
                        }

                        var21 = var3.D.b(b(-18546, -30911));
                     }

                     if (var21) {
                        float var27;
                        var23 = (var27 = var6 - 0.0F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
                        if (var2) {
                           break label139;
                        }

                        if (var23 > 0) {
                           var23 = (var1.shift() ? 1 : 0);
                           if (var2) {
                              break label139;
                           }

                           if (var23 == 0) {
                              var23 = (var0.horizontalCollision ? 1 : 0);
                              if (var2) {
                                 break label139;
                              }

                              if (!var0.horizontalCollision) {
                                 var23 = (var0.isInWater() ? 1 : 0);
                                 if (var2) {
                                    break label139;
                                 }

                                 if (var23 == 0) {
                                    var23 = (var0.isUnderWater() ? 1 : 0);
                                    if (var2) {
                                       break label139;
                                    }

                                    if (var23 == 0) {
                                       var7 = true;
                                       if (!var2) {
                                          break label172;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     var22 = var3.D;
                  }

                  var23 = (var22.b(b(-18449, 13024)) ? 1 : 0);
               }

               if (!var2) {
                  if (var23 == 0) {
                     break label172;
                  }

                  var23 = (var1.sprint() ? 1 : 0);
               }

               label104:
               if (!var2) {
                  if (var23 == 0) {
                     Minecraft var24 = getMc();
                     if (!var2) {
                        if (var24.options == null) {
                           break label172;
                        }

                        var24 = getMc();
                     }

                     var23 = (var24.options.keySprint.isDown() ? 1 : 0);
                     if (var2) {
                        break label104;
                     }

                     if (var23 == 0) {
                        break label172;
                     }
                  }

                  float var28;
                  var23 = (var28 = var6 - 0.0F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
               }

               if (!var2) {
                  if (var23 <= 0) {
                     break label172;
                  }

                  var25 = var1;
                  if (var2) {
                     break label141;
                  }

                  var23 = (var1.shift() ? 1 : 0);
               }

               label87:
               if (var23 == 0) {
                  boolean var26 = var0.horizontalCollision;
                  if (!var2) {
                     if (var0.horizontalCollision) {
                        break label87;
                     }

                     var26 = true;
                  }

                  var7 = var26;
               }
            }

            var25 = new Input(var1.forward(), var1.backward(), var1.left(), var1.right(), var1.jump(), var1.shift(), var7);
         }

         Input var8 = var25;
         if (qe.E() == qe.i.j) {
            double var9 = var5.getX() - var0.getX();
            double var11 = var5.getZ() - var0.getZ();
            double var13 = Mth.wrapDegrees(Math.toDegrees(Math.atan2(var11, var9)) - 90.0);
            var8 = var3.d(var0.input, var8, var0.getYRot(), var3.Rr.b(b(-18530, 27195)) ? C() : var0.getYRot(), var13);
         }

         return var8;
      } else {
         return var1;
      }
   }

   public Input d(ClientInput var1, Input var2, float var3, float var4, double var5) {
      float var15 = 0;
      float var17 = 0;
      int var18 = 0;
      Input var14 = null;
      float var19 = 0;
      double var20 = 0;
      boolean var7 = q;
      i var10000 = this.Rr;
      if (!var7) {
         if (this.Rr.b(b(-18504, -28617))) {
            return var2;
         }

         var10000 = this.I;
      }

      label108: {
         label113: {
            boolean var13 = var10000.b(b(-18539, 15121));
            if (!var7) {
               if (var13) {
                  return var2;
               }

               var14 = var2;
               if (var7) {
                  break label113;
               }

               var13 = var2.forward();
            }

            if (var13 == var2.backward()) {
               var15 = 0.0F;
               break label108;
            }

            var14 = var2;
         }

         var15 = var14.forward() ? 1.0F : -1.0F;
      }

      float var8;
      label92: {
         var8 = var15;
         Input var16 = var2;
         if (!var7) {
            if (var2.left() == var2.right()) {
               var17 = 0.0F;
               break label92;
            }

            var16 = var2;
         }

         var17 = var16.left() ? 1.0F : -1.0F;
      }

      float var9;
      var9 = var17;
      float var21;
      var18 = (var21 = var8 - 0.0F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
      label86:
      if (!var7) {
         if (var18 == 0) {
            float var22;
            var18 = (var22 = var9 - 0.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
            if (var7) {
               break label86;
            }

            if (var18 == 0) {
               return var2;
            }
         }

         var18 = (this.I.b(b(-18666, -23415)) ? 1 : 0);
      }

      label79: {
         label78: {
            label77: {
               if (!var7) {
                  if (var18 == 0) {
                     break label77;
                  }

                  var19 = var8;
                  if (var7) {
                     break label78;
                  }

                  float var23;
                  var18 = (var23 = var8 - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
               }

               if (var18 > 0) {
                  var19 = var9;
                  if (var7) {
                     break label78;
                  }

                  if (var9 == 0.0F) {
                     var20 = var5;
                     break label79;
                  }
               }
            }

            var19 = var4;
         }

         var20 = Mth.wrapDegrees(Math.toDegrees(D(var19, var8, var9)));
      }

      double var10 = var20;
      float[] var12 = T(var10, var3);
      var1.moveVector = new Vec2(var12[1], var12[0]).normalized();
      return new Input(var12[0] > 0.0F, var12[0] < 0.0F, var12[1] > 0.0F, var12[1] < 0.0F, var2.jump(), var2.shift(), var2.sprint());
   }

   public static double D(float var0, float var1, float var2) {
      boolean var3 = q;
      float var10000 = var1;
      if (!var3) {
         if (var1 < 0.0F) {
            var0 += 180.0F;
         }

         var10000 = 1.0F;
      }

      float var4 = var10000;
      var10000 = var1;
      if (!var3) {
         if (var1 < 0.0F) {
            var4 = -0.5F;
         }

         var10000 = var1;
      }

      float var10001 = 0.0F;
      if (!var3) {
         if (var10000 > 0.0F) {
            var4 = 0.5F;
         }

         var10000 = var2;
         var10001 = 0.0F;
      }

      if (!var3) {
         if (var10000 > var10001) {
            var0 -= 90.0F * var4;
         }

         var10000 = var2;
         if (var3) {
            return Math.toRadians(var2);
         }

         var10001 = 0.0F;
      }

      if (var10000 < var10001) {
         var0 += 90.0F * var4;
      }

      return Math.toRadians(var0);
   }

   public static float[] T(double var0, float var2) {
      int var9 = 0;
      boolean var3;
      double var4;
      double var6;
      label121: {
         double var10001;
         label122: {
            boolean var10000 = q;
            var4 = Mth.wrapDegrees(var0 - var2);
            var3 = var10000;
            var6 = var4;
            if (!var3) {
               if (var4 >= -22.5) {
                  var6 = var4;
                  var10001 = 22.5;
                  if (var3) {
                     break label122;
                  }

                  if (var4 <= 22.5) {
                     return new float[]{1.0F, 0.0F};
                  }
               }

               var6 = var4;
            }

            if (var3) {
               break label121;
            }

            var10001 = 22.5;
         }

         if (var6 > var10001) {
            var6 = var4;
            if (var3) {
               break label121;
            }

            if (var4 <= 67.5) {
               return new float[]{1.0F, -1.0F};
            }
         }

         var6 = var4;
      }

      double var13;
      label101: {
         label123: {
            var13 = 67.5;
            if (!var3) {
               label97: {
                  if (var6 > 67.5) {
                     var6 = var4;
                     if (var3) {
                        break label97;
                     }

                     if (var4 <= 112.5) {
                        return new float[]{0.0F, -1.0F};
                     }
                  }

                  var6 = var4;
               }

               if (var3) {
                  break label123;
               }

               var13 = 112.5;
            }

            if (var6 > var13) {
               var6 = var4;
               var13 = 157.5;
               if (var3) {
                  break label101;
               }

               if (var4 <= 157.5) {
                  return new float[]{-1.0F, -1.0F};
               }
            }

            var6 = var4;
         }

         var13 = 157.5;
      }

      double var15;
      int var7 = (var15 = var6 - var13) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      if (!var3) {
         label80:
         if (var7 <= 0) {
            var6 = var4;
            if (!var3) {
               if (var4 <= -157.5) {
                  break label80;
               }

               var6 = var4;
            }

            var13 = -22.5;
            label69:
            if (!var3) {
               if (var6 < -22.5) {
                  var6 = var4;
                  var13 = -67.5;
                  if (var3) {
                     break label69;
                  }

                  if (var4 >= -67.5) {
                     return new float[]{1.0F, 1.0F};
                  }
               }

               var6 = var4;
               var13 = -67.5;
            }

            double var16;
            var9 = (var16 = var6 - var13) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
            label62:
            if (!var3) {
               if (var9 < 0) {
                  double var17;
                  var9 = (var17 = var4 - -112.5) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                  if (var3) {
                     break label62;
                  }

                  if (var9 >= 0) {
                     return new float[]{0.0F, 1.0F};
                  }
               }

               var9 = 2;
            }

            float[] var10 = new float[var9];
            var10[0] = -1.0F;
            var10[1] = 1.0F;
            return var10;
         }

         var7 = 2;
      }

      float[] var11 = new float[var7];
      var11[0] = -1.0F;
      var11[1] = 0.0F;
      return var11;
   }

   public static boolean Q() {
      v6 var1 = m;
      boolean var0 = q;
      v6 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      boolean var3 = var10000.isRuntimeActive();
      if (var0) {
         return var3;
      }

      if (var3) {
         boolean var6 = var1.H.getValue();
         if (var0) {
            return var6;
         }

         if (var6 && A() != null) {
            ul var2 = var1.k();
            ul var4 = var2;
            if (!var0) {
               if (var2 == null) {
                  return false;
               }

               var4 = var2;
            }

            boolean var5 = var4.blocksUse();
            if (var0) {
               return var5;
            }

            if (var5) {
               return true;
            }

            return false;
         }
      }

      return false;
   }

   public float P(float var1, float var2) {
      boolean var3 = q;
      v6 var10000 = this;
      if (!var3) {
         if (!this.q()) {
            return var1;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.b$Z()) {
            float var5 = Mth.wrapDegrees(C() - var1);
            float var6 = var5;
            if (!var3) {
               var6 = Math.abs(var5) > 0.5F ? var1 + var5 * 0.45F : C();
            }

            return var6;
         }

         var10000 = this;
      }

      boolean var4 = var10000.a.b(b(-18510, 12129));
      return S(var1, var2, var4 ? 35.0F : 50.0F, var4 ? 0.25F : 0.3F);
   }

   public static float S(float var0, float var1, float var2, float var3) {
      float var8 = 0;
      boolean var10000 = q;
      float var5 = Mth.wrapDegrees(var1 - var0);
      boolean var4 = var10000;
      float var7 = Math.abs(var5);
      if (!var4) {
         if (var7 <= var2) {
            return var0;
         }

         var7 = var5;
      }

      label21: {
         if (!var4) {
            if (var7 < 0.0F) {
               var8 = var1 + var2;
               break label21;
            }

            var7 = var1;
         }

         var8 = var7 - var2;
      }

      float var6 = var8;
      return var0 + Mth.wrapDegrees(var6 - var0) * var3;
   }

   private boolean b$Z() {
      int var10000 = (q ? 1 : 0);
      LocalPlayer var2 = A$LocalPlayer();
      boolean var1 = (var10000 != 0);
      LivingEntity var3 = this.b();
      var10000 = (this.Rr.b(b(-18635, 26398)) ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            var10000 = (this.I.b(b(-18660, 30372)) ? 1 : 0);
            if (var1) {
               return var10000;
            }

            label60:
            if (var10000 != 0) {
               var10000 = (boolean)var2;
               if (!var1) {
                  if (var2 == null) {
                     break label60;
                  }

                  var10000 = (boolean)var2;
               }

               if (!var1) {
                  if (var10000.input == null) {
                     break label60;
                  }

                  var10000 = (boolean)var3;
               }

               if (var10000 != null) {
                  Vec2 var4 = var2.input.getMoveVector();
                  float var11;
                  var10000 = (var11 = var4.y - 0.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
                  if (!var1) {
                     label42:
                     if (var10000 > 0) {
                        float var9 = var4.x;
                        if (!var1) {
                           if (Math.abs(var4.x) > 0.05F) {
                              break label42;
                           }

                           var9 = Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(var3.getZ() - var2.getZ(), var3.getX() - var2.getX())) - 90.0F);
                        }

                        float var5 = var9;
                        float var12;
                        var10000 = (var12 = Math.abs(Mth.wrapDegrees(var5 - C())) - 15.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
                        if (!var1) {
                           var10000 = var10000 <= 0 ? 1 : 0;
                        }

                        return (var10000 != 0);
                     }

                     var10000 = 0;
                  }

                  return (var10000 != 0);
               }
            }
         }

         var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
      }

      return var10000;
   }

   private static LocalPlayer A$LocalPlayer() {
      return getMc().player;
   }

   public static boolean y$Z() {
      v6 var1 = m;
      boolean var0 = q;
      v6 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      boolean var2 = var10000.isRuntimeActive();
      if (!var0) {
         if (!var2) {
            return false;
         }

         var2 = f;
      }

      return var0 ? var2 : var2;
   }

   public static float C() {
      Minecraft var0 = Minecraft.getInstance();
      return R() ? qe.Q(qe.H(), qe.x(), var0.options.getCameraType().isMirrored())[0] : var0.player.getYRot();
   }

   private static boolean R() {
      boolean var10000 = q;
      qe.i var1 = qe.E$qei();
      boolean var0 = var10000;
      qe.i var2 = var1;
      if (!var0) {
         if (var1 == qe.i.j) {
            return true;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2 == qe.i.w) {
            return true;
         }

         var2 = var1;
      }

      return var2 == qe.i.B;
   }

   public static float k$F() {
      Minecraft var0 = Minecraft.getInstance();
      return R() ? qe.Q(qe.H(), qe.x(), var0.options.getCameraType().isMirrored())[1] : var0.player.getXRot();
   }

   public static Vec3 p() {
      return com.larpclient.module.j.A(C(), k$F());
   }

   public double u() {
      return this.k.getValue();
   }

   public LivingEntity J() {
      boolean var1 = q;
      v6 var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return null;
         }

         var10000 = this;
      }

      return var10000.b();
   }

   public double M$D() {
      return this.Y.getValue();
   }

   public double O() {
      return q7.M(this.E());
   }

   private double E() {
      return Math.max(0.0, this.k.getValue() - this.P.getValue());
   }

   public double Y() {
      boolean var1;
      LivingEntity var2;
      double var7;
      label26: {
         boolean var10000 = q;
         var2 = this.J();
         var1 = var10000;
         ul var3 = this.k();
         ul var6 = var3;
         if (!var1) {
            if (var3 == null) {
               var7 = Double.NaN;
               break label26;
            }

            var6 = var3;
         }

         var7 = var6.indicatorReach(var2);
      }

      double var4 = var7;
      if (var2 != null) {
         if (var1) {
            return var4;
         }

         if (Double.isFinite(var4)) {
            return var4;
         }
      }

      return this.O();
   }

   public boolean h$Z() {
      boolean var1 = q;
      v6 var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.isInGame()) {
         label44: {
            Object var2 = mc;
            if (!var1) {
               if (mc.gui.screen() != null) {
                  return false;
               }

               var10000 = this;
               if (var1) {
                  break label44;
               }

               var2 = this.O.getValue();
            }

            if (!(Boolean)var2) {
               return false;
            }

            var10000 = this;
         }

         boolean var4 = var10000.M();
         if (var1) {
            return var4;
         }

         if (var4) {
            return true;
         }
      }

      return false;
   }

   public float c$F() {
      return this.Rm.getValue().floatValue();
   }

   public boolean a() {
      return this.RC.getValue();
   }

   public boolean j$Z() {
      boolean var1 = q;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (((v6)var10000).b() == null) {
            return false;
         }

         var10000 = this.x.getValue();
      }

      boolean var2 = (Boolean)var10000;
      if (!var1) {
         if (!var2) {
            return false;
         }

         var2 = q7.n();
      }

      if (!var1) {
         if (!var2) {
            return false;
         }

         var2 = this.M();
      }

      return var1 ? var2 : var2;
   }

   public float N() {
      return this.S.getValue().floatValue();
   }

   public double y$D() {
      return this.h.getValue();
   }

   public boolean p$Z() {
      return this.p.getValue();
   }

   public boolean D() {
      return this.Rf.getValue();
   }

   public boolean C$Z() {
      return this.c.getValue();
   }

   public String O$String() {
      boolean var10000 = q;
      LivingEntity var2 = this.b();
      boolean var1 = var10000;
      ul var3 = this.k();
      if (var2 != null && mc.player != null) {
         ul var4 = var3;
         if (!var1) {
            if (var3 == null) {
               return b(-18534, 6003);
            }

            var4 = var3;
         }

         return var4.zone(var2);
      } else {
         return b(-18534, 6003);
      }
   }

   @Override
   public String getStatus() {
      boolean var10000 = q;
      ul var2 = this.k();
      boolean var1 = var10000;
      ul var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return this.RZ;
         }

         var3 = var2;
      }

      return var3.status();
   }

   private void t(String var1) {
      gw.a(b(-18437, 3317), var1);
   }

   public static void o(LocalPlayer var0, String var1) {
      LocalPlayer var15 = null;
      boolean var2;
      v6 var3;
      LivingEntity var11;
      label56: {
         var3 = m;
         var2 = q;
         v6 var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               var11 = null;
               break label56;
            }

            var10000 = var3;
         }

         var11 = var10000.b();
      }

      LivingEntity var4 = var11;
      v6 var12 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var12 = var3;
      }

      if (var12.isRuntimeActive() && var4 != null && var0 != null) {
         label59: {
            int var13 = (var1.equals(b(-18519, 28599)) ? 1 : 0);
            if (!var2) {
               if (var13 != 0) {
                  v6 var14 = var3;
                  if (!var2) {
                     if (var3.R <= 0) {
                        return;
                     }

                     var3.R--;
                     var14 = var3;
                  }

                  var14.R8 = var0.tickCount + 16;
               }

               var15 = var0;
               if (var2) {
                  break label59;
               }

               var13 = var0.tickCount;
            }

            if (var13 > var3.R8) {
               return;
            }

            var15 = var0;
         }

         Input var5 = var15.input.keyPresses;
         Vec2 var6 = var0.input.getMoveVector();
         Vec3 var7 = var0.getDeltaMovement();
         e var8 = G(var0);
         Options var9 = getMc().options;
         Input var10 = new Input(
            var9.keyUp.isDown(),
            var9.keyDown.isDown(),
            var9.keyLeft.isDown(),
            var9.keyRight.isDown(),
            var9.keyJump.isDown(),
            var9.keyShift.isDown(),
            var9.keySprint.isDown()
         );
         gw.C(
            b(-18486, 22704),
            String.format(
               Locale.ROOT,
               b(-18505, -21248),
               var1,
               var0.tickCount,
               var3.RR.getValue(),
               var3.I.getValue(),
               var3.D.getValue(),
               var3.Rr.getValue(),
               var4.getId(),
               var0.onGround(),
               var0.isSprinting(),
               a6.n(var0.isSprinting()),
               f,
               var0.getYRot(),
               var8.N,
               var5,
               var10,
               var6.x,
               var6.y,
               var0.getX(),
               var0.getY(),
               var0.getZ(),
               var7.x,
               var7.y,
               var7.z,
               var0.fallDistance,
               qm.C()
            )
         );
      }
   }

   public static Input W(Input var0) {
      return m_.w(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
