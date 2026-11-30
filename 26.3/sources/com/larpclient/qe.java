package com.larpclient;

import net.minecraft.client.CameraType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

public final class qe {
   private static  qe.d p;
   private static CameraType x;
   private static CameraType V;
   private static float S;
   private static float R;
   private static Vec3 Q;
   private static Vec3 k;
   public static final int m = 40;
   private static k7 i;
   private static double M;
   private static boolean h;
   private static qe.i Z;
   private static int G;
   public static boolean L;
   private static  String[] a;
   private static  String[] b;

   public static boolean R(qe.i var0) {
      E();
      return p.O(var0);
   }

   public static void k(qe.i var0) {
      com.larpclient.qe.d var4 = null;
      qe.i var5 = null;
      qe.i var7 = null;
      boolean var10000 = L;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      qe.i var3 = E$qei();
      if (!var1) {
         if (!p.O(var0)) {
            return;
         }

         var3 = p.M;
      }

      label115: {
         label116: {
            label117: {
               if (!var1) {
                  if (var3 == var0) {
                     qe.i var8 = var0;
                     if (!var1) {
                        if (w(var0)) {
                           return;
                        }

                        var8 = var0;
                     }

                     Q(var8);
                     return;
                  }

                  var4 = p;
                  if (var1) {
                     break label117;
                  }

                  var3 = p.M;
               }

               if (var3 == qe.i.B) {
                  var5 = var0;
                  if (var1) {
                     break label116;
                  }

                  if (w(var0)) {
                     J("taken over by " + var0);
                     Y();
                     p.c(var0, var2.player, var2.level);
                     S(a(-8936, 18313));
                     return;
                  }
               }

               var4 = p;
            }

            if (var1) {
               break label115;
            }

            var5 = var4.M;
         }

         if (w(var5)) {
            i(p.M);
         }

         var4 = p;
      }

      label94: {
         if (!var1) {
            if (var4.M == qe.i.K) {
               var10000 = w(var0);
               if (var1) {
                  break label94;
               }

               if (!var10000) {
                  x = var2.options.getCameraType();
               }
            }

            var4 = p;
         }

         var10000 = var4.c(var0, var2.player, var2.level);
      }

      label119: {
         if (!var1) {
            if (!var10000) {
               return;
            }

            S = var2.player.getYRot();
            R = var2.player.getXRot();
            V = var2.options.getCameraType();
            var7 = var0;
            if (var1) {
               break label119;
            }

            var10000 = w(var0);
         }

         if (var10000 && V.isMirrored()) {
            S += 180.0F;
            R = -R;
         }

         var7 = var0;
      }

      label77: {
         k = Q = var7 == qe.i.D ? var2.player.position().add(0.0, var2.player.getEyeHeight(Pose.STANDING), 0.0) : var2.player.getEyePosition();
         if (!var1) {
            if (w(var0)) {
               break label77;
            }

            Q(var0);
         }

         if (!var1) {
            return;
         }
      }

      S("acquired");
   }

   public static void i(qe.i var0) {
      boolean var1 = L;
      if (p.M == var0) {
         Minecraft var2 = Minecraft.getInstance();
         if (!var1) {
            if (w(var0)) {
               boolean var5;
               label55: {
                  label64: {
                     Minecraft var10003 = var2;
                     if (!var1) {
                        if (var2.player == null) {
                           break label64;
                        }

                        var10003 = var2;
                     }

                     var5 = var10003.player.isAlive();
                     if (var1) {
                        break label55;
                     }

                     if (var5) {
                        var5 = true;
                        break label55;
                     }
                  }

                  var5 = false;
               }

               if (p.e(var2.player, var2.level, var5)) {
                  A();
                  float[] var3 = Q(S, R, var2.options.getCameraType().isMirrored());
                  var3[0] = var2.player.getYRot() + Mth.wrapDegrees(var3[0] - var2.player.getYRot());
                  var2.player.setYRot(var3[0]);
                  LocalPlayer var10000 = var2.player;
                  if (!var1) {
                     var2.player.setXRot(var3[1]);
                     if (var0 == qe.i.Q) {
                        var2.player.setYHeadRot(var3[0]);
                     }

                     var2.player.yRotO = var3[0];
                     var10000 = var2.player;
                  }

                  var10000.xRotO = var3[1];
               }
            }

            J();
         }

         label41: {
            qe.i var4 = var0;
            if (!var1) {
               if (var0 == qe.i.Y) {
                  break label41;
               }

               var4 = var0;
            }

            if (var4 != qe.i.D) {
               return;
            }
         }

         rm.n();
      }
   }

   public static void T(qe.i var0, k7 var1, double var2, boolean var4) {
      boolean var5 = L;
      qe.i var10000 = p.M;
      if (!var5) {
         if (p.M != var0) {
            return;
         }

         var10000 = var0;
      }

      if (var10000 != qe.i.B) {
         label38: {
            label37:
            if (var1 != null) {
               double var10;
               int var8 = (var10 = var2 - 180.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
               if (!var5) {
                  if (var8 >= 0) {
                     break label37;
                  }

                  var10000 = var0;
                  if (var5) {
                     break label38;
                  }

                  var8 = (w(var0) ? 1 : 0);
               }

               if (var8 != 0 && y()) {
                  Minecraft var6 = Minecraft.getInstance();
                  A();
                  float[] var7 = Q(S, R, var6.options.getCameraType().isMirrored());
                  if (!var5) {
                     if (k7.R(var6.player.getYRot(), var6.player.getXRot(), var7[0], var7[1], k7.Q())) {
                        J();
                        return;
                     }

                     p.w(var0);
                     i = var1;
                     M = var2;
                     h = var4;
                     Z = var0;
                     G = 0;
                     var1.mark();
                  }

                  return;
               }
            }

            var10000 = var0;
         }

         i(var10000);
      }
   }

   public static void E() {
      boolean var0 = L;
      if (E() == qe.i.B) {
         Minecraft var1 = Minecraft.getInstance();
         LocalPlayer var2 = var1.player;
         float[] var3 = Q(S, R, var1.options.getCameraType().isMirrored());
         float var4 = k7.Q();
         int var10000 = (k7.R(var2.getYRot(), var2.getXRot(), var3[0], var3[1], var4) ? 1 : 0);
         if (!var0) {
            if (var10000 != 0) {
               J("done, " + i.summary());
               J();
               return;
            }

            var10000 = ++G;
         }

         if (var10000 > 40) {
            J("not on your look after 40 ticks, so handed back at once; " + i.summary());
            i(qe.i.B);
         } else {
            float[] var5 = i.step(var2.getYRot(), var2.getXRot(), var3[0], var3[1], M, h, var4);
            h_.v(h_.d.O, var5[0], var5[1], 1.0, var2.getYRot(), var2.getXRot());
         }
      }
   }

   public static void Q() {
      boolean var0 = L;
      if (p.M == qe.i.B) {
         boolean var10000 = h_.D();
         if (!var0) {
            if (!var10000) {
               return;
            }

            var10000 = h_.P(h_.d.O);
         }

         if (!var10000) {
            J("ended by another module's turn; " + i.summary());
            J();
            return;
         }
      }
   }

   public static void n() {
      boolean var0 = L;
      if (p.M == qe.i.B) {
         Minecraft var1;
         Minecraft var10000;
         label34: {
            var1 = Minecraft.getInstance();
            if (!var0) {
               if (!p(var1.options.keyAttack)) {
                  var10000 = var1;
                  if (var0) {
                     break label34;
                  }

                  if (!p(var1.options.keyUse)) {
                     return;
                  }
               }

               i("your click");
            }

            var10000 = var1;
         }

         if (!var0) {
            if (var10000.player == null) {
               return;
            }

            var10000 = var1;
         }

         if (var10000.level != null) {
            rm.C();
         }
      }
   }

   public static void i(String var0) {
      boolean var1 = L;
      qe.i var10000 = p.M;
      if (!var1) {
         if (p.M != qe.i.B) {
            return;
         }

         J("finished at once for " + var0 + "; " + i.summary());
         var10000 = qe.i.B;
      }

      i(var10000);
   }

   private static boolean p(KeyMapping var0) {
      boolean var1 = L;
      boolean var10000 = var0.isDown();
      if (!var1) {
         if (!var10000) {
            var10000 = rm.E(var0);
            if (var1) {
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

   public static boolean k() {
      return p.M == qe.i.B;
   }

   private static void Y() {
      i = null;
      Z = qe.i.K;
      G = 0;
   }

   private static void J(String var0) {
      String var1 = switch (Z) {
         case o -> "Auto Builder";
         default -> "Camera";
         case w -> "Mace";
         case h -> "Elytra Mace";
         case v -> "WindHop";
         case L -> "PearlCatch";
      };
      gw.C(var1, "Return to your look {}", var0);
   }

   static boolean y() {
      boolean var0;
      Minecraft var1;
      boolean var4;
      label51: {
         label54: {
            boolean var10000 = L;
            var1 = Minecraft.getInstance();
            var0 = var10000;
            Minecraft var10003 = var1;
            if (!var0) {
               if (var1.player == null) {
                  break label54;
               }

               var10003 = var1;
            }

            var4 = var10003.player.isAlive();
            if (var0) {
               break label51;
            }

            if (var4) {
               var4 = true;
               break label51;
            }
         }

         var4 = false;
      }

      if (p.e(var1.player, var1.level, var4)) {
         Minecraft var2 = var1;
         if (!var0) {
            if (var1.gui.screen() != null) {
               return false;
            }

            var2 = var1;
         }

         if (!var0) {
            if (!var2.isWindowActive()) {
               return false;
            }

            var2 = var1;
         }

         boolean var3 = var2.player.isSpectator();
         if (var0) {
            return var3;
         }

         if (!var3) {
            return true;
         }
      }

      return false;
   }

   public static void J() {
      if (w(p.M)) {
         S("released");
         R();
      }

      if (x != null) {
         Minecraft.getInstance().options.setCameraType(x);
      }

      x = null;
      V = null;
      p.p(p.M);
      Y();
      k = Q = Vec3.ZERO;
      R = 0.0F;
      S = 0.0F;
   }

   public static qe.i E$qei() {
      boolean var10000 = L;
      rm.R(p.M);
      boolean var0 = var10000;
      if (p.M == qe.i.B && !y()) {
         i(qe.i.B);
      }

      label60: {
         Minecraft var1 = Minecraft.getInstance();
         qe.d var2 = p;
         if (!var0) {
            if (p.M != qe.i.K) {
               boolean var4;
               label49: {
                  label62: {
                     Minecraft var10003 = var1;
                     if (!var0) {
                        if (var1.player == null) {
                           break label62;
                        }

                        var10003 = var1;
                     }

                     var4 = var10003.player.isAlive();
                     if (var0) {
                        break label49;
                     }

                     if (var4) {
                        var4 = true;
                        break label49;
                     }
                  }

                  var4 = false;
               }

               var10000 = p.e(var1.player, var1.level, var4);
               if (var0) {
                  break label60;
               }

               if (!var10000) {
                  J();
               }
            }

            var2 = p;
         }

         if (var0) {
            return var2.M;
         }

         var10000 = w(var2.M);
      }

      if (var10000) {
         A();
      }

      return p.M;
   }

   static boolean h() {
      boolean var10000 = L;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var10003 = var1;
      if (!var0) {
         if (var1.player == null) {
            return p.e(var1.player, var1.level, false);
         }

         var10003 = var1;
      }

      boolean var2 = var10003.player.isAlive();
      if (var0) {
         return p.e(var1.player, var1.level, var2);
      } else {
         return var2 ? p.e(var1.player, var1.level, true) : p.e(var1.player, var1.level, false);
      }
   }

   private static boolean w(qe.i var0) {
      boolean var1 = L;
      qe.i var10000 = var0;
      if (!var1) {
         if (var0 == qe.i.z) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.j) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.w) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.h) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.O) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.C) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.d) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.r) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.p) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.Q) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.L) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.v) {
            return true;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == qe.i.B) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == qe.i.o;
   }

   public static boolean s() {
      return w(E());
   }

   private static void A() {
      boolean var0 = L;
      CameraType var1 = Minecraft.getInstance().options.getCameraType();
      if (!var0) {
         CameraType var10000;
         label22: {
            if (V != null) {
               var10000 = V;
               if (var0) {
                  break label22;
               }

               if (V.isMirrored() != var1.isMirrored()) {
                  S = S + (var1.isMirrored() ? 180.0F : -180.0F);
                  R = -R;
               }
            }

            var10000 = var1;
         }

         V = var10000;
      }
   }

   public static boolean q() {
      return E() == qe.i.D;
   }

   public static float Q(float var0) {
      return !s() ? Float.NaN : J(Q(S, R, Minecraft.getInstance().options.getCameraType().isMirrored())[0], var0);
   }

   public static float W() {
      return !s() ? Float.NaN : Q(S, R, Minecraft.getInstance().options.getCameraType().isMirrored())[1];
   }

   public static float J(float var0, float var1) {
      return var1 + Mth.wrapDegrees(var0 - var1);
   }

   public static float I(float var0, float var1) {
      return Math.round((var1 - var0) / 360.0F) * 360.0F;
   }

   private static void R() {
      boolean var10000 = L;
      LocalPlayer var1 = Minecraft.getInstance().player;
      boolean var0 = var10000;
      LocalPlayer var3 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var3 = var1;
      }

      float var2 = I(var3.yBob, var1.getYRot());
      if (!var0) {
         if (var2 == 0.0F) {
            return;
         }

         var1.yBob += var2;
         var1.yBobO += var2;
         gw.a(a(-8947, 10886), "Hand sway moved {} degrees back onto the player's rotation", var2);
      }
   }

   public static void S(double var0, double var2) {
      boolean var4 = L;
      float var10000 = S;
      if (!var4) {
         S += (float)var0 * 0.15F;
         var10000 = q() ? 90.0F : 89.0F;
      }

      float var5 = var10000;
      R = Mth.clamp(R + (float)var2 * 0.15F, -var5, var5);
   }

   public static float H() {
      return S;
   }

   public static float F() {
      return Minecraft.getInstance().options.getCameraType().isMirrored() ? S - 180.0F : S;
   }

   public static float x() {
      return R;
   }

   public static Vec3 h(float var0) {
      return k.lerp(Q, var0);
   }

   public static void w(double var0, double var2, boolean var4) {
      boolean var10000 = L;
      Minecraft var6 = Minecraft.getInstance();
      boolean var5 = var10000;
      k = Q;
      if (q()) {
         Minecraft var7 = var6;
         if (!var5) {
            if (var6.gui.screen() != null) {
               return;
            }

            var7 = var6;
         }

         if (var7.isWindowActive()) {
            Q = Q.add(rm.x(S, var0, var2, var4));
            return;
         }
      }
   }

   private static void Q(qe.i var0) {
      CameraType var7 = null;
      boolean var10000 = L;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      CameraType var5 = x;
      if (!var1) {
         var5 = x == null ? var2.options.getCameraType() : x;
      }

      CameraType var3 = var5;
      label42:
      if (var0 == qe.i.D) {
         label40: {
            var10000 = rm.d();
            if (!var1) {
               if (!var10000) {
                  break label40;
               }

               var7 = var3;
               if (var1) {
                  break label42;
               }

               var10000 = var3.isFirstPerson();
            }

            if (var10000) {
               var7 = CameraType.THIRD_PERSON_BACK;
               break label42;
            }
         }

         var7 = var3;
      } else {
         var7 = CameraType.THIRD_PERSON_BACK;
      }

      CameraType var4 = var7;
      Minecraft var8 = var2;
      if (!var1) {
         if (var2.options.getCameraType() == var4) {
            return;
         }

         var8 = var2;
      }

      var8.options.setCameraType(var4);
   }

   public static float[] Q(float var0, float var1, boolean var2) {
      return new float[]{var2 ? var0 - 180.0F : var0, var2 ? -var1 : var1};
   }

   private static void S(String var0) {
      boolean var1;
      qe.d var2;
      label104: {
         var1 = L;
         qe.i var10000 = p.M;
         if (!var1) {
            if (p.M == qe.i.B) {
               return;
            }

            var2 = p;
            if (var1) {
               break label104;
            }

            var10000 = p.M;
         }

         if (var10000 == qe.i.Q) {
            gw.a("Scaffold", "Independent view {}", var0);
            return;
         }

         var2 = p;
      }

      label106: {
         qe.i var3 = var2.M;
         if (!var1) {
            if (var2.M == qe.i.O) {
               gw.C("AutoTrap", "Independent view {}", var0);
               return;
            }

            var2 = p;
            if (var1) {
               break label106;
            }

            var3 = p.M;
         }

         if (var3 == qe.i.C) {
            gw.C("AutoWeb", "Independent view {}", var0);
            return;
         }

         var2 = p;
      }

      if (!var1) {
         if (var2.M == qe.i.d) {
            gw.C("AutoAnchor", "Independent view {}", var0);
            return;
         }

         var2 = p;
      }

      if (!var1) {
         if (var2.M == qe.i.r) {
            gw.C("AntiTrap", "Independent view {}", var0);
            return;
         }

         var2 = p;
      }

      qe.i var5 = var2.M;
      if (!var1) {
         if (var2.M == qe.i.p) {
            gw.a("AutoCrystal", "Independent view {}", var0);
            return;
         }

         var5 = p.M;
      }

      if (!var1) {
         if (var5 == qe.i.L) {
            gw.C("PearlCatch", "Silent view {}", var0);
            return;
         }

         var5 = p.M;
      }

      if (!var1) {
         if (var5 == qe.i.v) {
            gw.C("WindHop", "Silent view {}", var0);
            return;
         }

         var5 = p.M;
      }

      label108: {
         if (!var1) {
            if (var5 == qe.i.j) {
               gw.a("Aura", "Independent view {}", var0);
            }

            var2 = p;
            if (var1) {
               break label108;
            }

            var5 = p.M;
         }

         if (var5 == qe.i.w) {
            gw.a("Mace", "Independent view {}", var0);
         }

         var2 = p;
      }

      if (var2.M == qe.i.h) {
         gw.C("Elytra Mace", "Independent view {}", var0);
      }
   }

   private qe() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class d {
      private qe.i M = qe.i.K;
      private Object e;
      private Object z;

      public qe.i b() {
         return this.M;
      }

      public boolean O(qe.i var1) {
      d var18 = null;
      d var22 = null;
      d var26 = null;
      d var29 = null;
      d var6 = null;
      d var9 = null;
         boolean var2 = qe.L;
         qe.i var10000 = var1;
         if (!var2) {
            if (var1 == qe.i.B) {
               return false;
            }

            var10000 = this.M;
         }

         if (!var2) {
            if (var10000 == qe.i.B) {
               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.o) {
               var10000 = this.M;
               if (!var2) {
                  if (this.M == qe.i.K) {
                     return true;
                  }

                  var10000 = this.M;
               }

               if (var10000 != var1) {
                  return false;
               }

               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.z) {
               var10000 = this.M;
               if (!var2) {
                  if (this.M == qe.i.K) {
                     return true;
                  }

                  var10000 = this.M;
               }

               if (!var2) {
                  if (var10000 == qe.i.o) {
                     return true;
                  }

                  var10000 = this.M;
               }

               if (var10000 != var1) {
                  return false;
               }

               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.Q) {
               label485: {
                  var10000 = this.M;
                  if (!var2) {
                     if (this.M == qe.i.K) {
                        return true;
                     }

                     var29 = this;
                     if (var2) {
                        break label485;
                     }

                     var10000 = this.M;
                  }

                  if (var10000 == qe.i.o) {
                     return true;
                  }

                  var29 = this;
               }

               if (!var2) {
                  if (var29.M == qe.i.z) {
                     return true;
                  }

                  var29 = this;
               }

               if (var29.M != var1) {
                  return false;
               }

               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (u(var10000)) {
               qe.d var24 = this;
               if (!var2) {
                  if (this.M == qe.i.K) {
                     return true;
                  }

                  var24 = this;
               }

               if (!var2) {
                  if (var24.M == qe.i.Q) {
                     return true;
                  }

                  var24 = this;
               }

               label488: {
                  var10000 = var24.M;
                  if (!var2) {
                     if (var24.M == qe.i.o) {
                        return true;
                     }

                     var26 = this;
                     if (var2) {
                        break label488;
                     }

                     var10000 = this.M;
                  }

                  if (var10000 == qe.i.z) {
                     return true;
                  }

                  var26 = this;
               }

               boolean var27 = u(var26.M);
               if (var2) {
                  return var27;
               }

               if (!var27) {
                  return false;
               }

               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.j) {
               var10000 = this.M;
               if (!var2) {
                  if (this.M == qe.i.K) {
                     return true;
                  }

                  var10000 = this.M;
               }

               label491: {
                  if (!var2) {
                     if (var10000 == qe.i.Q) {
                        return true;
                     }

                     var22 = this;
                     if (var2) {
                        break label491;
                     }

                     var10000 = this.M;
                  }

                  if (var10000 == qe.i.o) {
                     return true;
                  }

                  var22 = this;
               }

               if (!var2) {
                  if (var22.M == qe.i.z) {
                     return true;
                  }

                  var22 = this;
               }

               boolean var23 = u(var22.M);
               if (var2) {
                  return var23;
               }

               if (!var23 && this.M != var1) {
                  return false;
               }

               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.w) {
               qe.d var16 = this;
               if (!var2) {
                  if (this.M == qe.i.K) {
                     return true;
                  }

                  var16 = this;
               }

               if (!var2) {
                  if (var16.M == qe.i.Q) {
                     return true;
                  }

                  var16 = this;
               }

               label494: {
                  var10000 = var16.M;
                  if (!var2) {
                     if (var16.M == qe.i.o) {
                        return true;
                     }

                     var18 = this;
                     if (var2) {
                        break label494;
                     }

                     var10000 = this.M;
                  }

                  if (var10000 == qe.i.z) {
                     return true;
                  }

                  var18 = this;
               }

               boolean var19 = u(var18.M);
               if (var2) {
                  return var19;
               }

               if (!var19) {
                  var10000 = this.M;
                  if (!var2) {
                     if (this.M == qe.i.j) {
                        return true;
                     }

                     var10000 = this.M;
                  }

                  if (var10000 != var1) {
                     return false;
                  }
               }

               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.h) {
               qe.d var12 = this;
               if (!var2) {
                  if (this.M == qe.i.K) {
                     return true;
                  }

                  var12 = this;
               }

               if (!var2) {
                  if (var12.M == qe.i.Q) {
                     return true;
                  }

                  var12 = this;
               }

               if (!var2) {
                  if (var12.M == qe.i.o) {
                     return true;
                  }

                  var12 = this;
               }

               if (!var2) {
                  if (var12.M == qe.i.z) {
                     return true;
                  }

                  var12 = this;
               }

               boolean var13 = u(var12.M);
               if (var2) {
                  return var13;
               }

               if (!var13) {
                  qe.d var14 = this;
                  if (!var2) {
                     if (this.M == qe.i.j) {
                        return true;
                     }

                     var14 = this;
                  }

                  var10000 = var14.M;
                  if (!var2) {
                     if (var14.M == qe.i.w) {
                        return true;
                     }

                     var10000 = this.M;
                  }

                  if (var10000 != var1) {
                     return false;
                  }
               }

               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.p) {
               var10000 = this.M;
               if (!var2) {
                  if (this.M == qe.i.K) {
                     return true;
                  }

                  var10000 = this.M;
               }

               label499: {
                  if (!var2) {
                     if (var10000 == qe.i.Q) {
                        return true;
                     }

                     var9 = this;
                     if (var2) {
                        break label499;
                     }

                     var10000 = this.M;
                  }

                  if (var10000 == qe.i.o) {
                     return true;
                  }

                  var9 = this;
               }

               if (!var2) {
                  if (var9.M == qe.i.z) {
                     return true;
                  }

                  var9 = this;
               }

               boolean var10 = u(var9.M);
               if (var2) {
                  return var10;
               }

               if (!var10) {
                  qe.d var11 = this;
                  if (!var2) {
                     if (this.M == qe.i.j) {
                        return true;
                     }

                     var11 = this;
                  }

                  if (var11.M != var1) {
                     return false;
                  }
               }

               return true;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.v) {
               label501: {
                  var10000 = this.M;
                  if (!var2) {
                     if (this.M == qe.i.Y) {
                        return false;
                     }

                     var6 = this;
                     if (var2) {
                        break label501;
                     }

                     var10000 = this.M;
                  }

                  if (var10000 == qe.i.D) {
                     return false;
                  }

                  var6 = this;
               }

               if (var6.M != qe.i.L) {
                  return true;
               }

               return false;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.L) {
               qe.d var3 = this;
               if (!var2) {
                  if (this.M == qe.i.Y) {
                     return false;
                  }

                  var3 = this;
               }

               if (var3.M != qe.i.D) {
                  return true;
               }

               return false;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 != qe.i.Y) {
               return true;
            }

            var10000 = this.M;
         }

         return var10000 != qe.i.D;
      }

      private static boolean u(qe.i var0) {
         boolean var1 = qe.L;
         qe.i var10000 = var0;
         if (!var1) {
            if (var0 == qe.i.O) {
               return true;
            }

            var10000 = var0;
         }

         if (!var1) {
            if (var10000 == qe.i.C) {
               return true;
            }

            var10000 = var0;
         }

         if (!var1) {
            if (var10000 == qe.i.d) {
               return true;
            }

            var10000 = var0;
         }

         return var10000 == qe.i.r;
      }

      public boolean c(qe.i var1, Object var2, Object var3) {
         boolean var4 = qe.L;
         qe.d var10000 = this;
         if (!var4) {
            if (!this.O(var1)) {
               return false;
            }

            this.M = var1;
            this.e = var2;
            var10000 = this;
         }

         var10000.z = var3;
         return true;
      }

      public boolean w(qe.i var1) {
         boolean var2 = qe.L;
         qe.i var10000 = this.M;
         if (!var2) {
            if (this.M != var1) {
               return false;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 == qe.i.K) {
               return false;
            }

            var10000 = var1;
         }

         if (var10000 != qe.i.B) {
            this.M = qe.i.B;
            return true;
         } else {
            return false;
         }
      }

      public boolean e(Object var1, Object var2, boolean var3) {
         boolean var4 = qe.L;
         if (var1 != null && var3) {
            Object var10000 = this;
            if (!var4) {
               if (this.e != var1) {
                  return false;
               }

               var10000 = this.z;
            }

            if (var10000 == var2) {
               return true;
            }
         }

         return false;
      }

      public boolean p(qe.i var1) {
         boolean var2 = qe.L;
         qe.d var10000 = this;
         if (!var2) {
            if (this.M != var1) {
               return false;
            }

            this.M = qe.i.K;
            var10000 = this;
         }

         var10000.e = this.z = null;
         return true;
      }
   }

   public enum i {
      K(),
      B(),
      o(),
      z(),
      Q(),
      O(),
      C(),
      d(),
      r(),
      j(),
      w(),
      h(),
      p(),
      v(),
      L(),
      Y(),
      D();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
