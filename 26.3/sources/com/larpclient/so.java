package com.larpclient;

import com.larpclient.module.Category;
import com.larpclient.module.Module;
import com.larpclient.module.xg;
import com.larpclient.module.xv;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;

public final class so extends Module {
   public static final int a = 48;
   public static final int O = 800;
   private static  boolean p;
   private static Supplier<com.larpclient.loader.p7> s;
   private static Supplier<com.larpclient.loader.p7> J;
   private static so X;
   public final com.larpclient.module.z b = this.d(b(-27695, -22388), b(-27694, -25398), 100.0, 0.0, 100.0, 5.0);
   public final com.larpclient.module.z R = this.d(b(-27710, 25275), b(-27683, -25322), 75.0, 0.0, 100.0, 5.0);
   public final com.larpclient.module.z q;
   public final com.larpclient.module.q l;
   public final com.larpclient.module.z C;
   public final com.larpclient.module.z W;
   public final com.larpclient.module.z o;
   public final com.larpclient.module.i U;
   public final com.larpclient.module.q B;
   public final com.larpclient.module.z F;
   private final com.larpclient.loader.p7 I;
   private Object n;
   private Object d;
   private int L;
   private int Q;
   private boolean N;
   private static  String[] c;
   private static  String[] e;

   private com.larpclient.module.z d(String var1, String var2, double var3, double var5, double var7, double var9) {
      return this.addSetting(new com.larpclient.module.z(var1, var2, var3, var5, var7, var9));
   }

   public so() {
      super(b(-27706, -20648), b(-27705, -30677), Category.RENDER, -1);
      int var10000 = mo.w;
      this.q = this.d(b(-27698, -29951), b(-27704, 2406), 30.0, 0.0, 100.0, 5.0);
      int var1 = var10000;
      this.l = this.addSetting(new com.larpclient.module.q(b(-27682, -32048), b(-27688, -32481), true));
      this.C = this.d(b(-27677, 21205), b(-27693, -29167), 85.0, 0.0, 100.0, 5.0);
      this.W = this.d(b(-27689, -26332), b(-27697, 31894), 35.0, 0.0, 100.0, 5.0);
      this.o = this.d(b(-27709, -22005), b(-27678, 31440), 24.0, 12.0, 40.0, 2.0);
      this.U = this.addSetting(
         new com.larpclient.module.i(b(-27701, 14062), b(-27692, -22350), b(-27684, -25971), b(-27679, -17488), b(-27674, -32316), b(-27684, -25971))
      );
      this.B = this.addSetting(new com.larpclient.module.q(b(-27680, -12462), b(-27686, 9401), true));
      this.F = this.d(b(-27681, 2019), b(-27702, -29856), 12.0, 2.0, 30.0, 1.0);
      this.I = p ? null : new com.larpclient.loader.features.q8.l();
      this.L = -1;
      so var2 = this;
      byte var10001 = -1;
      if (var1 == 0) {
         this.Q = -1;
         var2 = this;
         var10001 = (byte)(!p ? 1 : 0);
      }

      var2.N = (boolean)(var10001 != 0);
      X = this;
      this.C.N(this.l::getValue);
      this.W.N(this.l::getValue);
      this.o.N(this.l::getValue);
      this.F.N(this.B::getValue);
      this.B.h(var1x -> this.Y());
      this.l.h(var1x -> this.T());
      this.U.h(var1x -> this.T());
      this.o.h(var1x -> this.T());
      if (var1 != 0) {
         Module.Z = !Module.Z;
      }
   }

   public static boolean u() {
      int var0 = mo.w;
      so var10000 = X;
      if (var0 == 0) {
         if (X == null) {
            return false;
         }

         var10000 = X;
      }

      boolean var1 = var10000.isRuntimeActive();
      return var0 != 0 ? var1 : var1;
   }

   public static boolean b() {
      so var1 = X;
      int var0 = mo.w;
      so var10000 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (var0 == 0) {
         if (!var10000.isRuntimeActive()) {
            return false;
         }

         var10000 = var1;
      }

      return var10000.G() != null;
   }

   public static so F() {
      return X;
   }

   public int Y() {
      int var1 = mo.w;
      com.larpclient.module.i var10000 = this.U;
      String var10001 = b(-27685, 19118);
      if (var1 == 0) {
         if (var10000.b(var10001)) {
            return 2;
         }

         var10000 = this.U;
         var10001 = b(-27699, 6506);
      }

      byte var2 = (byte)(var10000.b(var10001) ? 1 : 0);
      if (var1 == 0) {
         var2 = (byte)(var2 != 0 ? 1 : 0);
      }

      return var2;
   }

   public static int U(int var0) {
      int var1 = mo.w;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 >= 2) {
            return 3200;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000 == 1 ? 1600 : 800;
      }

      return var10000;
   }

   public static boolean x() {
      so var1 = X;
      int var0 = mo.w;
      if (var1 != null) {
         Object var2;
         label60: {
            int var10000 = (u() ? 1 : 0);
            if (var0 == 0) {
               if (var10000 == 0) {
                  return false;
               }

               var2 = var1;
               if (var0 != 0) {
                  break label60;
               }

               var10000 = var1.L;
            }

            if (var10000 == bk.U) {
               return false;
            }

            var2 = var1.l.getValue();
         }

         var2 = (Boolean)var2;
         if (var0 == 0) {
            if (!var2) {
               return false;
            }

            var2 = var1.C.getValue();
         }

         double var5;
         int var4 = (var5 = (Double)var2 - 0.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         if (var0 == 0) {
            if (var4 <= 0) {
               return false;
            }

            var4 = (xv.b() ? 1 : 0);
         }

         if (var0 == 0) {
            if (var4 != 0) {
               return false;
            }

            var4 = (xg.q(b(-27703, 31410)) ? 1 : 0);
         }

         if (var0 != 0) {
            return (boolean)(var4 != 0);
         }

         if (var4 == 0) {
            return true;
         }
      }

      return false;
   }

   public void w() {
      int var1 = mo.w;
      com.larpclient.loader.p7 var2 = this.W();
      if (var1 == 0) {
         if (var2 != null) {
            var2.clear();
         }

         this.n = this.d = null;
      }
   }

   private void T() {
      int var10000 = mo.w;
      com.larpclient.loader.p7 var2 = this.W();
      int var1 = var10000;
      com.larpclient.loader.p7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clearSnowfall();
   }

   private void Y$V() {
      int var10000 = mo.w;
      com.larpclient.loader.p7 var2 = this.W();
      int var1 = var10000;
      com.larpclient.loader.p7 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clearTrail();
   }

   public void E(ByteBuffer var1, Vec3 var2, double var3, boolean var5) {


      java.lang.Object var10 = null;
      int var10000 = mo.w;
      com.larpclient.loader.p7 var7 = this.G();
      int var6 = var10000;
      com.larpclient.loader.p7 var9 = var7;
      if (var6 == 0) {
         if (var7 == null) {
            int var8 = 0;

            while (var8 < 100) {
               var1.putLong(0L);
               var8++;
               if (var6 != 0) {
                  break;
               }
            }

            return;
         }

         var9 = var7;
      }

      boolean var11;
      double var10004;
      label60: {
         label65: {
            var10004 = this.F.getValue();
            var11 = var5;
            if (var6 == 0) {
               if (!var5) {
                  break label65;
               }

               var11 = u();
            }

            label66: {
               if (var6 == 0) {
                  if (!var11) {
                     break label65;
                  }

                  var10 = this.B.getValue();
                  if (var6 != 0) {
                     break label66;
                  }

                  var11 = (Boolean)var10;
               }

               if (!var11) {
                  break label65;
               }

               var10 = this.n;
            }

            if (var6 == 0) {
               if (var10 != mc.level) {
                  break label65;
               }

               var10 = this.d;
            }

            if (var10 == mc.player) {
               var11 = true;
               break label60;
            }
         }

         var11 = false;
      }

      var9.writeTrail(var1, var2, var3, var10004, var11);
   }

   public void n() {
      this.w();
      this.L = bk.U;
   }

   public static boolean B() {
      int var0 = mo.w;
      boolean var10000 = x();
      if (var0 == 0) {
         if (var10000) {
            com.larpclient.loader.p7 var1 = X.G();
            com.larpclient.loader.p7 var2 = var1;
            if (var0 == 0) {
               if (var1 == null) {
                  return false;
               }

               var2 = var1;
            }

            var10000 = var2.prepared();
            if (var0 != 0) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   @Override
   public void onEnable() {
      this.w();
      mo.N();
      mo.o();
      gw.C(b(-27687, 20520), b(-27700, -13742), this.U.getValue(), U(this.Y()), this.o.getValue(), this.B.getValue(), this.F.getValue());
      mo.R();
   }

   @Override
   public void onDisable() {
      this.w();
      mo.o();
      mo.Q();
   }

   @Override
   public String getStatus() {
      int var1 = mo.w;
      boolean var10000 = this.isRuntimeActive();
      if (var1 == 0) {
         if (!var10000) {
            return "";
         }

         var10000 = mo.Z();
      }

      return var10000 ? b(-27690, -296) : "";
   }

   @Override
   public void onTick() {
      int var1;
      Object var5;
      label129: {
         var1 = mo.w;
         int var2 = this.G() != null ? 1 : 0;
         int var10000 = var2;
         if (var1 == 0) {
            if (var2 != (this.N ? 1 : 0)) {
               this.N = (boolean)(var2 != 0);
               mo.o();
               gw.C(b(-27712, -25926), b(-27708, -2320), var2 != 0 ? b(-27707, 29977) : b(-27691, 15867));
            }

            var5 = this;
            if (var1 != 0) {
               break label129;
            }

            var10000 = this.Q;
         }

         if (var10000 != bk.U) {
            this.w();
            this.Q = bk.U;
         }

         var5 = this;
      }

      label118: {
         label131: {
            if (var1 == 0) {
               if (!var5.isInGame()) {
                  this.w();
                  return;
               }

               var5 = this;
               if (var1 != 0) {
                  break label131;
               }

               var5 = (so)this.n;
            }

            if (var5 == mc.level) {
               var5 = this;
               if (var1 != 0) {
                  break label131;
               }

               if (this.d == mc.player) {
                  break label118;
               }
            }

            this.w();
            this.n = mc.level;
            var5 = this;
         }

         var5.d = mc.player;
      }

      if (!mc.isPaused()) {
         com.larpclient.loader.p7 var3 = this.G();
         if (var3 != null) {
            label100: {
               Vec3 var4 = new Vec3(mc.player.getX(), mc.player.getBoundingBox().minY, mc.player.getZ());
               com.larpclient.loader.p7 var7 = var3;
               if (var1 == 0) {
                  var3.feet(var4);
                  if (this.B.getValue()) {
                     boolean var9;
                     label95: {
                        label134: {
                           Minecraft var10002 = mc;
                           if (var1 == 0) {
                              if (!mc.player.onGround()) {
                                 break label134;
                              }

                              var10002 = mc;
                           }

                           if (var1 == 0) {
                              if (var10002.player.isPassenger()) {
                                 break label134;
                              }

                              var10002 = mc;
                           }

                           if (var1 == 0) {
                              if (var10002.player.isSpectator()) {
                                 break label134;
                              }

                              var10002 = mc;
                           }

                           LocalPlayer var8 = var10002.player;
                           if (var1 == 0) {
                              if (var10002.player.isInWater()) {
                                 break label134;
                              }

                              var8 = mc.player;
                           }

                           var9 = var8.getAbilities().flying;
                           if (var1 != 0) {
                              break label95;
                           }

                           if (!var9) {
                              var9 = true;
                              break label95;
                           }
                        }

                        var9 = false;
                     }

                     var3.footsteps(var4, var9, pt.i(), this.F.getValue());
                     if (var1 == 0) {
                        break label100;
                     }
                  }

                  var7 = var3;
               }

               var7.clearTrail();
            }

            if (!x()) {
               var3.clearSnowfall();
            } else {
               var3.snowfall(
                  mc.gameRenderer.mainCamera().position(), this.o.getValue(), this.C.getValue() / 100.0, this.W.getValue() / 100.0, U(this.Y()), mc.level
               );
            }
         }
      }
   }

   public void Z(float var1, CameraRenderState var2) {
      com.larpclient.loader.p7 var6 = null;
      so var10000;
      label43: {
         int var3;
         label40: {
            var3 = mo.w;
            if (u()) {
               var10000 = this;
               if (var3 != 0) {
                  break label43;
               }

               if (this.n == mc.level) {
                  var10000 = this;
                  if (var3 != 0) {
                     break label40;
                  }

                  if (this.d == mc.player) {
                     var10000 = this;
                     break label40;
                  }
               }
            }

            var10000 = this;
            break label43;
         }

         Vec3 var10001;
         label44: {
            com.larpclient.loader.p7 var4 = var10000.G();
            if (var3 == 0) {
               if (var4 == null) {
                  return;
               }

               var6 = var4;
               var10001 = mc.player.getEyePosition(var1);
               if (var3 != 0) {
                  break label44;
               }

               var4.feet(var10001.subtract(0.0, mc.player.getEyeHeight(), 0.0));
            }

            if (!x()) {
               var4.clearSnowfall();
               return;
            }

            var6 = var4;
            var10001 = var2.pos;
         }

         var6.prepare(var10001, var1);
         return;
      }

      var10000.w();
   }

   public void N(sd var1) {
      com.larpclient.so var5 = null;
      int var2 = mo.w;
      boolean var10000 = u();
      if (var2 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = x();
      }

      if (var10000) {
         label45: {
            var10000 = (boolean)this.n;
            if (var2 == 0) {
               if (this.n != mc.level) {
                  return;
               }

               var5 = this;
               if (var2 != 0) {
                  break label45;
               }

               var10000 = (boolean)this.d;
            }

            if (var10000 != mc.player) {
               return;
            }

            var5 = this;
         }

         com.larpclient.loader.p7 var3 = var5.G();
         com.larpclient.loader.p7 var6 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return;
            }

            var6 = var3;
         }

         var6.render(var1);
      }
   }

   private com.larpclient.loader.p7 G() {
      int var1 = mo.w;
      com.larpclient.loader.p7 var2;
      if (p) {
         var2 = s;
         if (var1 == 0) {
            if (s == null) {
               return null;
            }

            var2 = s.get();
         }

         var2 = var2;
      } else {
         var2 = this.I;
      }

      return var2;
   }

   private com.larpclient.loader.p7 W() {
      int var1 = mo.w;
      com.larpclient.loader.p7 var2;
      if (p) {
         var2 = J;
         if (var1 == 0) {
            if (J == null) {
               return null;
            }

            var2 = J.get();
         }

         var2 = var2;
      } else {
         var2 = this.I;
      }

      return var2;
   }

   public static void W(Supplier<com.larpclient.loader.p7> var0, Supplier<com.larpclient.loader.p7> var1) {
      if (!p) {
         throw new IllegalStateException(b(-27696, -1187));
      }

      s = Objects.requireNonNull(var0);
      J = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
