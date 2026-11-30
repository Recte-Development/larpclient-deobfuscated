package com.larpclient.module;

import com.larpclient.b8;
import com.larpclient.gw;
import com.larpclient.ha;
import com.larpclient.mk;
import com.larpclient.r2;
import com.larpclient.loader.ph;
import com.larpclient.loader.features.q8._7;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class x8 extends Module {
   private static  boolean S;
   private static Supplier<ph> n;
   private static Supplier<ph> C;
   private static x8 R;
   private final i m;
   private final com.larpclient.module.q K;
   private final z f;
   private final ph k;
   private final i w;
   private final z X;
   private final z Q;
   private final z o;
   private final z s;
   private final z x;
   private final com.larpclient.module.q u;
   private final f g;
   private final f p;
   private final com.larpclient.module.q M;
   private final com.larpclient.module.q J;
   private final com.larpclient.module.q E;
   private final z j;
   private final z A;
   private final com.larpclient.module.q Y;
   private final com.larpclient.module.q c;
   private final z y;
   private final z D;
   private final z q;
   private final z t;
   private final z h;
   private final z F;
   private final z e;
   private final com.larpclient.module.q i;
   private Object V;
   private Object H;
   private int a;
   private static  String[] b;
   private static  String[] d;

   public boolean l() {
      return this.isOperational();
   }

   public boolean y() {
      return this.isRuntimeActive();
   }

   public boolean E() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this.Y.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public int F() {
      boolean var1 = wm.h;
      Object var10000 = this.u.getValue();
      if (!var1) {
         if ((Boolean)var10000) {
            return mk.W;
         }

         var10000 = this.g.getValue();
      }

      return (Integer)var10000;
   }

   private int x() {
      boolean var1 = wm.h;
      Object var10000 = this.u;
      if (!var1) {
         if (this.u.getValue()) {
            return mk.x;
         }

         var10000 = this.p.getValue();
      }

      return (Integer)var10000;
   }

   private static z d(String var0, String var1, double var2, double var4, double var6, final double var8) {
      return new z(var0, var1, var2, var4, var6, var8) {
         private static  String[] d;
         private static  String[] e;

         @Override
         public String getValueAsString() {
            boolean var1x = wm.h;
            double var10001 = var8;
            if (!var1x) {
               if (var8 >= 1.0) {
                  return String.format(Locale.ROOT, "%.0f", this.getValue());
               }

               var10001 = var8;
            }

            double var10002 = 0.1;
            if (!var1x) {
               if (var10001 >= 0.1) {
                  return String.format(Locale.ROOT, "%.1f", this.getValue());
               }

               var10001 = var8;
               var10002 = 0.01;
            }

            return String.format(Locale.ROOT, var10001 >= var10002 ? "%.2f" : "%.3f", this.getValue());
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String b(int var0x, int var1x) { return ""; }
      };
   }

   public x8() {

      boolean var10000 = wm.h;
      super(b(6605, 28731), b(6535, 735), Category.VISUALS, -1);
      boolean var1 = var10000;
      this.m = this.addSetting(
         new i(
            b(6575, -113),
            b(6589, 10974),
            b(6600, -11694),
            b(6600, -11694),
            b(6569, -7000),
            b(6533, -14600),
            b(6592, -22532),
            b(6608, 25086),
            b(6599, -7242),
            b(6570, 12358)
         )
      );
      this.K = this.addSetting(new com.larpclient.module.q(b(6550, 1283), b(6536, -23425), false));
      this.f = this.addSetting(new z(b(6551, -15479), b(6576, 29868), 0.045, 0.01, 0.2, 0.005));
      this.k = S ? null : new _7();
      this.w = this.addSetting(
         new i(
            b(6604, 8286),
            b(6571, 21264),
            b(6586, 22751),
            b(6560, 24976),
            b(6540, -21517),
            b(6613, 8646),
            b(6557, -27532),
            b(6598, -10858),
            b(6559, 28064),
            b(6561, 9988)
         )
      );
      this.X = this.addSetting(new z(b(6548, -6028), b(6587, 5475), 18.0, 1.0, 100.0, 1.0));
      this.Q = this.addSetting(new z(b(6603, -8382), b(6543, -4507), 0.08, 0.02, 0.3, 0.01));
      this.o = this.addSetting(new z(b(6582, 24809), b(6609, 26430), 0.8, 0.2, 4.0, 0.1));
      this.s = this.addSetting(new z(b(6591, 3093), b(6610, -17919), 1000.0, 100.0, 2000.0, 100.0));
      this.x = this.addSetting(new z(b(6601, -6394), b(6590, 22083), 64.0, 8.0, 128.0, 8.0));
      this.u = this.addSetting(new com.larpclient.module.q(b(6564, 23085), b(6614, 24592), true));
      this.g = this.addSetting(new f(b(6577, -5467), b(6584, -28933), mk.W));
      this.p = this.addSetting(new f(b(6528, -32532), b(6572, 661), mk.x));
      this.M = this.addSetting(new com.larpclient.module.q(b(6570, 12358), b(6529, -26214), true));
      this.J = this.addSetting(new com.larpclient.module.q(b(6547, 26808), b(6538, 8208), true));
      this.E = this.addSetting(new com.larpclient.module.q(b(6562, 16557), b(6530, 7344), true));
      this.j = this.addSetting(new z(b(6573, -3241), b(6545, -22259), 0.8, 0.2, 2.0, 0.1));
      this.A = this.addSetting(new z(b(6574, 17101), b(6544, 9449), 1.0, 0.5, 3.0, 0.1));
      this.Y = this.addSetting(new com.larpclient.module.q(b(6606, -22397), b(6556, -18241), false));
      this.c = this.addSetting(new com.larpclient.module.q(b(6534, 7843), b(6531, 28953), true));
      this.y = this.addSetting(new z(b(6611, 24045), b(6558, 19577), 0.7, 0.2, 3.0, 0.1));
      this.D = this.addSetting(d(b(6539, -28723), b(6595, -8380), 15.0, 3.0, 30.0, 1.0));
      this.q = this.addSetting(d(b(6593, 22213), b(6579, 23871), 0.25, 0.05, 0.5, 0.01));
      this.t = this.addSetting(d(b(6565, 4441), b(6553, -18494), 1.5, 0.5, 3.0, 0.1));
      this.h = this.addSetting(d(b(6554, -24531), b(6588, -25874), 0.08, 0.02, 0.15, 0.01));
      this.F = this.addSetting(d(b(6607, 13751), b(6568, -13022), 0.015, 0.005, 0.03, 0.001));
      this.e = this.addSetting(d(b(6532, -14892), b(6615, -1588), 1.0, 0.3, 2.0, 0.1));
      this.i = this.addSetting(new com.larpclient.module.q(b(6549, -12527), b(6583, -24272), false));
      this.a = -1;
      R = this;
      p[] var2 = new p[]{this.j, this.A, this.y, this.f};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var5 = var2[var4];
            var5.N(() -> this.E.getValue());
            if (var1) {
               break;
            }

            var4++;
            if (!var1) {
               continue;
            }
         }

         this.w.N(() -> {
            boolean var1x = wm.h;
            x8 var10000x = this;
            if (!var1x) {
               if (!this.J.getValue()) {
                  return false;
               }

               var10000x = this;
            }

            boolean var2x = var10000x.m.b(b(6537, 5226));
            return var1x ? var2x : var2x;
         });
         break;
      }

      var2 = new p[]{this.X, this.Q, this.o, this.c};
      var3 = var2.length;
      var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var10 = var2[var4];
            if (var1) {
               break;
            }

            var10.N(() -> {
               boolean var1x = wm.h;
               x8 var10000x = this;
               if (!var1x) {
                  if (!this.J.getValue()) {
                     return false;
                  }

                  var10000x = this;
               }

               boolean var2x = var10000x.m.b(b(6567, -9285));
               return var1x ? var2x : !var2x;
            });
            var4++;
            if (!var1) {
               continue;
            }
         }

         var2 = new p[]{this.D, this.q, this.t, this.h, this.F, this.e, this.i};
         var3 = var2.length;
         break;
      }

      var4 = 0;

      while (true) {
         if (var4 < var3) {
            p var11 = var2[var4];
            var11.N(() -> {
               boolean var1x = wm.h;
               x8 var10000x = this;
               if (!var1x) {
                  if (!this.J.getValue()) {
                     return false;
                  }

                  var10000x = this;
               }

               boolean var2x = var10000x.m.b(b(6570, 12358));
               return var1x ? var2x : var2x;
            });
            if (var1) {
               break;
            }

            var4++;
            if (!var1) {
               continue;
            }
         }

         this.g.N(() -> {
            boolean var1x = wm.h;
            boolean var10000x = this.u.getValue();
            if (!var1x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         this.p.N(() -> {
            boolean var1x = wm.h;
            Object var10000x = this;
            if (!var1x) {
               if (this.u.getValue()) {
                  return false;
               }

               var10000x = this.E.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            if (var1x) {
               return var2x;
            }

            if (var2x) {
               return true;
            }

            x8 var3x = this;
            if (!var1x) {
               if (!this.J.getValue()) {
                  return false;
               }

               var3x = this;
            }

            var2x = var3x.m.b(b(6570, 12358));
            return var1x ? var2x : !var2x;
         });
         this.i.N(() -> {
            boolean var1x;
            x8 var2x;
            label34: {
               var1x = wm.h;
               Boolean var10000x = this.u.getValue();
               if (!var1x) {
                  if (var10000x) {
                     return false;
                  }

                  var2x = this;
                  if (var1x) {
                     break label34;
                  }

                  var10000x = this.J.getValue();
               }

               if (!var10000x) {
                  return false;
               }

               var2x = this;
            }

            boolean var3x = var2x.m.b(b(6570, 12358));
            return var1x ? var3x : var3x;
         });
         this.u.h(var0 -> gw.C(b(6612, -11435), b(6597, -22046), var0));
         this.m.h(var0 -> gw.C(b(6605, 28731), b(6541, 6848), var0));
         break;
      }
   }

   public p<?> T() {
      return this.J;
   }

   public static x8 j() {
      return R;
   }

   public p<?> C() {
      return this.m;
   }

   public List<p<?>> j$Listp() {
      return List.of(this.m, this.J, this.w, this.X, this.Q, this.o, this.c, this.D, this.q, this.t);
   }

   public List<p<?>> z() {
      return List.of(this.E, this.j, this.A);
   }

   public List<p<?>> X() {
      return List.of(this.u, this.g, this.p, this.M, this.i);
   }

   public List<p<?>> f() {
      return List.of(this.f, this.y, this.h, this.F, this.e, this.K, this.Y, this.s, this.x);
   }

   public String b() {
      int var10000;
      String var2 = this.m.getValue();
      byte var3 = -1;
      boolean var1 = wm.h;
      var10000 = var2.hashCode();
      label69:
      if (!var1) {
         switch (var10000) {
            case 64280035:
               var10000 = (var2.equals(b(6570, 12358)) ? 1 : 0);
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 2080120488:
               var10000 = (var2.equals(b(6581, 2198)) ? 1 : 0);
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 80085693:
               var10000 = (var2.equals(b(6560, 24976)) ? 1 : 0);
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (!var1) {
                  break;
               }
            case 77005162:
               var10000 = (var2.equals(b(6580, 21919)) ? 1 : 0);
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (!var1) {
                  break;
               }
            case 2092883:
               var10000 = (var2.equals(b(6596, 19937)) ? 1 : 0);
               if (var1) {
                  break label69;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (!var1) {
                  break;
               }
            case 69599399:
               var10000 = (var2.equals(b(6566, -4780)) ? 1 : 0);
               if (var1) {
                  break label69;
               }

               if (var10000 != 0) {
                  var3 = 5;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> b(6622, 15529);
         case 1 -> b(6585, -10620);
         case 2 -> b(6555, 5346);
         case 3 -> b(6552, 26462);
         case 4 -> b(6546, -22943);
         case 5 -> b(6563, -25631);
         default -> b(6578, -24004);
      };
   }

   @Override
   public void onEnable() {
      this.V = this.H = null;
      this.a = -1;
      gw.C(b(6605, 28731), b(6542, 25088), this.m.getValue());
   }

   @Override
   public void onTick() {
      boolean var1 = wm.h;
      x8 var10000 = this;
      if (!var1) {
         label50:
         if (this.isInGame()) {
            var10000 = this;
            if (!var1) {
               if (!this.m.b(b(6570, 12358))) {
                  break label50;
               }

               var10000 = this;
            }

            LocalPlayer var2;
            label40: {
               label39: {
                  var2 = var10000.getPlayer();
                  if (!var1) {
                     if (this.V == var2) {
                        var10000 = this;
                        if (var1) {
                           break label39;
                        }

                        if (this.H == getMc().level) {
                           break label40;
                        }
                     }

                     this.V = var2;
                     this.H = getMc().level;
                  }

                  var10000 = this;
               }

               var10000.a = -1;
            }

            int var5 = var2.hurtTime;
            if (!var1) {
               if (var2.hurtTime != 10) {
                  return;
               }

               var5 = var2.tickCount;
            }

            if (var5 != this.a) {
               this.a = var2.tickCount;
               this.v(var2);
            }

            return;
         }

         this.V = this.H = null;
         var10000 = this;
      }

      var10000.a = -1;
   }

   private ph.k n() {
      return new ph.k(
         this.m.getValue(),
         this.w.getValue(),
         this.X.getValue(),
         this.Q.getValue(),
         this.o.getValue(),
         this.s.getValue().intValue(),
         this.x.getValue(),
         this.F(),
         this.x(),
         this.M.getValue(),
         this.J.getValue(),
         this.E.getValue(),
         this.j.getValue(),
         this.A.getValue(),
         this.f.getValue(),
         this.c.getValue(),
         this.y.getValue(),
         this.D.getValue().intValue(),
         this.q.getValue(),
         this.t.getValue(),
         this.h.getValue(),
         this.F.getValue(),
         this.e.getValue(),
         !this.u.getValue() && this.i.getValue()
      );
   }

   public void v(LivingEntity var1) {
      net.minecraft.world.phys.Vec3 var9 = null;
      net.minecraft.world.phys.Vec3 var11 = null;
      boolean var10000 = wm.h;
      ph var3 = this.c();
      boolean var2 = var10000;
      if (var3 != null) {
         LocalPlayer var4;
         label69: {
            var4 = this.getPlayer();
            LocalPlayer var7 = var4;
            if (!var2) {
               label55:
               if (var4 != null) {
                  var7 = var4;
                  if (!var2) {
                     if (var4 == var1) {
                        break label55;
                     }

                     var7 = var4;
                  }

                  var9 = var7.getEyePosition();
                  break label69;
               }

               var7 = var1;
            }

            var9 = var7.getBoundingBox().getCenter();
         }

         Vec3 var5;
         label44: {
            label65: {
               var5 = var9;
               LocalPlayer var10 = var4;
               if (!var2) {
                  if (var4 == null) {
                     break label65;
                  }

                  var10 = var4;
               }

               if (!var2) {
                  if (var10 == var1) {
                     break label65;
                  }

                  var10 = var4;
               }

               var11 = var10.getViewVector(1.0F);
               break label44;
            }

            var11 = new Vec3(0.0, 0.0, 1.0);
         }

         Vec3 var6 = var11;
         var3.emit(
            r2.I,
            var1.position(),
            var1.getBbWidth(),
            var1.getBbHeight(),
            var1.getBoundingBox(),
            var5,
            var6,
            (var0, var1x) -> ha.t(getMc().level, var0, var1x),
            this.n()
         );
         x8 var12 = this;
         if (!var2) {
            if (!this.K.getValue()) {
               return;
            }

            var12 = this;
         }

         o8.B(var12.F());
      }
   }

   public void G(b8 var1, Vec3 var2, double var3, double var5, Vec3 var7) {
      boolean var8 = wm.h;
      ph var9 = this.c();
      if (!var8) {
         if (var9 == null) {
            return;
         }

         var9.emitImpact(var1, var2, var3, var5, var7, this.n());
      }

      x8 var10000 = this;
      if (!var8) {
         if (!this.K.getValue()) {
            return;
         }

         var10000 = this;
      }

      o8.B(var10000.F());
   }

   @Override
   public void onDisable() {
      this.V = this.H = null;
      this.a = -1;
      r2.I.E(1);
   }

   private ph c() {
      boolean var1 = wm.h;
      ph var2;
      if (S) {
         var2 = n;
         if (!var1) {
            if (n == null) {
               return null;
            }

            var2 = n.get();
         }

         var2 = var2;
      } else {
         var2 = this.k;
      }

      return var2;
   }

   public static void S(Supplier<ph> var0, Supplier<ph> var1) {
      if (!S) {
         throw new IllegalStateException(b(6594, 32288));
      }

      n = Objects.requireNonNull(var0);
      C = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
