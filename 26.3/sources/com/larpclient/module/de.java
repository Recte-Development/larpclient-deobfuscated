package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.loader.uu;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public class de extends Module {
   private static de T;
   private final z H;
   private final i N;
   private final com.larpclient.module.q o;
   private final com.larpclient.module.q q;
   private final com.larpclient.module.q M;
   private final z J;
   private final com.larpclient.module.q B;
   private final z c;
   private final z V;
   private static  boolean a;
   private static Supplier<uu> t;
   private static Supplier<uu> u;
   private final uu l;
   private uu b;
   private final uu.n s;
   private static  String[] d;
   private static  String[] e;

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   public de() {
      super(b(17078, -28680), b(17057, -29767), Category.MOVEMENT, -1);
      boolean var10000 = d0.Q;
      this.H = this.addSetting(new z(b(17078, -28680), b(17051, -917), 1.5, 1.0, 10.0, 0.1));
      this.N = this.addSetting(
         new i(b(17086, 30838), b(17081, 9442), b(17060, -22004), b(17067, -23287), b(17075, -26000), b(17073, -12151), b(17058, 18362), b(17084, -3246))
      );
      this.o = this.addSetting(new com.larpclient.module.q(b(17076, 20924), b(17080, 25182), true));
      this.q = this.addSetting(new com.larpclient.module.q(b(17069, 14335), b(17052, -31566), false));
      boolean var1 = var10000;
      this.M = this.addSetting(new com.larpclient.module.q(b(17082, 4358), b(17079, -13577), false));
      this.J = this.addSetting(new z(b(17073, -12151), b(17050, 32529), 0.8, 0.1, 2.0, 0.1));
      this.B = this.addSetting(new com.larpclient.module.q(b(17071, -9480), b(17077, -26347), true));
      this.c = this.addSetting(new z(b(17059, -9220), b(17048, 6022), 0.02, 0.01, 0.06, 0.01));
      this.V = this.addSetting(new z(b(17074, 21654), b(17083, 17095), 1.0, 1.0, 3.0, 1.0));
      this.l = a ? null : new com.larpclient.loader.features.q5.k();
      this.b = this.l;
      this.s = new uu.n() {
         @Override
         public String mode() {
            return de.this.N.getValue();
         }

         @Override
         public double multiplier() {
            return de.this.H.getValue();
         }

         @Override
         public boolean autoJump() {
            return de.this.o.getValue();
         }

         @Override
         public boolean onlyOnGround() {
            return de.this.q.getValue();
         }

         @Override
         public boolean damageBoost() {
            return de.this.M.getValue();
         }

         @Override
         public double strafeStrength() {
            return de.this.J.getValue();
         }

         @Override
         public boolean smoothAccel() {
            return de.this.B.getValue();
         }

         @Override
         public double collisionBoost() {
            return de.this.c.getValue();
         }

         @Override
         public int collisionLimit() {
            return de.this.V.getValue().intValue();
         }

         @Override
         public boolean moving() {
            return de.this.v();
         }
      };
      T = this;
      this.c.N(() -> this.N.b(b(17084, -3246)));
      this.V.N(() -> this.N.b(b(17084, -3246)));
      this.H.N(() -> {
         boolean var1x = d0.Q;
         boolean var10000x = this.N.b(b(17061, 11303));
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.o.N(() -> {
         boolean var1x = d0.Q;
         boolean var10000x = this.N.b(b(17065, 19466));
         if (!var1x) {
            if (!var10000x) {
               var10000x = this.N.b(b(17073, -12151));
               if (var1x) {
                  return var10000x;
               }

               if (!var10000x) {
                  var10000x = this.N.b(b(17068, 19222));
                  if (var1x) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     return false;
                  }
               }
            }

            var10000x = true;
         }

         return var10000x;
      });
      this.q.N(() -> {
         boolean var1x = d0.Q;
         boolean var10000x = this.N.b(b(17084, -3246));
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.M.N(() -> {
         boolean var1x = d0.Q;
         boolean var10000x = this.N.b(b(17084, -3246));
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.J.N(() -> this.N.b(b(17066, 13900)));
      this.B.N(() -> {
         boolean var1x = d0.Q;
         boolean var10000x = this.N.b(b(17084, -3246));
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      if (var1) {
         Module.Z = !Module.Z;
      }
   }

   private uu c() {
      boolean var1 = d0.Q;
      if (!a) {
         return this.l;
      }

      uu var3;
      label31: {
         var3 = t;
         if (!var1) {
            if (t == null) {
               var3 = null;
               break label31;
            }

            var3 = t.get();
         }

         var3 = var3;
      }

      uu var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.b) {
            this.b = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               var2.enable(this.N.getValue());
               gw.a(b(17072, -1634), b(17070, 32668), this.N.getValue());
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private uu F() {
      boolean var1 = d0.Q;
      if (!a) {
         return this.l;
      }

      uu var3;
      label36: {
         var3 = u;
         if (!var1) {
            if (u == null) {
               var3 = null;
               break label36;
            }

            var3 = u.get();
         }

         var3 = var3;
      }

      uu var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.b ? var2 : null;
      }
   }

   public static void u(Supplier<uu> var0, Supplier<uu> var1) {
      if (!a) {
         throw new IllegalStateException(b(17063, -26057));
      }

      t = Objects.requireNonNull(var0);
      u = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      boolean var10000 = d0.Q;
      uu var2 = this.F();
      boolean var1 = var10000;
      uu var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.enable(this.N.getValue());
   }

   @Override
   public void onDisable() {
      boolean var10000 = d0.Q;
      uu var2 = this.F();
      boolean var1 = var10000;
      uu var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.disable();
   }

   public static void L(LocalPlayer var0) {
      boolean var1 = d0.Q;
      de var10000 = T;
      if (!var1) {
         if (T == null) {
            return;
         }

         var10000 = T;
      }

      if (var10000.isRuntimeActive() && var0 == getMc().player) {
         uu var2 = T.F();
         uu var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         var3.corrected();
      }
   }

   private boolean v() {
      net.minecraft.client.Minecraft var4 = null;
      boolean var1 = d0.Q;
      boolean var10000 = pk.G();
      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = dy.y();
      }

      if (!var10000) {
         Minecraft var2 = mc;
         if (!var1) {
            if (mc.gui.screen() != null) {
               return false;
            }

            var2 = mc;
         }

         label52: {
            LocalPlayer var3 = var2.player;
            if (!var1) {
               if (var2.player.isInWater()) {
                  return false;
               }

               var4 = mc;
               if (var1) {
                  break label52;
               }

               var3 = mc.player;
            }

            if (var3.isInLava()) {
               return false;
            }

            var4 = mc;
         }

         var10000 = var4.player.onClimbable();
         if (var1) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onTick() {
      boolean var10000 = d0.Q;
      uu var2 = this.c();
      boolean var1 = var10000;
      uu var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.s);
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      de var10000 = this;
      if (!var1) {
         if (!this.N.b(b(17084, -3246))) {
            return "";
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.isRuntimeActive()) {
            return b(17085, 14949);
         }

         var10000 = this;
      }

      uu var2 = var10000.F();
      uu var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return b(17087, -1218);
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.recovering()) {
            return b(17049, -32671);
         }

         var3 = var2;
      }

      return var3.collisionEntities() == 0 ? b(17062, 6667) : b(17056, 714);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
