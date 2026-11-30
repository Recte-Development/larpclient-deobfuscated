package com.larpclient;

import com.larpclient.mixin.CombatKeyAccessor;
import com.larpclient.mixin.CombatMinecraftAccessor;
import com.larpclient.module.Module;
import com.larpclient.module.d0;
import com.larpclient.module.d7;
import com.larpclient.module.d9;
import com.larpclient.module.dv;
import com.larpclient.module.ot;
import com.larpclient.module.v0;
import com.larpclient.module.v4;
import com.larpclient.module.v6;
import com.larpclient.module.va;
import com.larpclient.module.vb;
import com.larpclient.module.vc;
import com.larpclient.module.vi;
import com.larpclient.module.vk;
import com.larpclient.module.vo;
import com.larpclient.module.vq;
import com.larpclient.module.vt;
import com.larpclient.module.vy;
import com.larpclient.module.vz;
import com.larpclient.module.w8;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec3;

public final class rm {
   private rm() {
   }

   public static Module J(String var0) {
      boolean var10000 = qe.L;
      com.larpclient.loader.pv var2 = com.larpclient.loader.pv.Z();
      boolean var1 = var10000;
      com.larpclient.loader.pv var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.A(var0);
   }

   public static <T extends Module> T O(Class<T> var0) {
      boolean var10000 = qe.L;
      com.larpclient.loader.pv var2 = com.larpclient.loader.pv.Z();
      boolean var1 = var10000;
      com.larpclient.loader.pv var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.n(var0);
   }

   public static void L() {
      boolean var10000 = qe.L;
      com.larpclient.loader.pv var1 = com.larpclient.loader.pv.Z();
      boolean var0 = var10000;
      com.larpclient.loader.pv var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.g();
   }

   public static boolean L$Z() {
      return qe.q();
   }

   public static boolean F() {
      return qe.E() != qe.i.K;
   }

   public static float f(float var0) {
      return p7.B(var0);
   }

   public static float Y() {
      return d7.a();
   }

   public static Vec3 H() {
      Input var0 = w8.S();
      return pk.a(var0.forward(), var0.backward(), var0.left(), var0.right());
   }

   public static boolean y() {
      boolean var0 = qe.L;
      boolean var10000 = vz.N();
      if (!var0) {
         if (!var10000) {
            var10000 = vo.a();
            if (var0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = vc.o();
               if (var0) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static boolean M() {
      return vy.a();
   }

   public static void J() {
      vy.r();
   }

   public static void w() {
      boolean var10000 = qe.L;
      vq var1 = vq.X();
      boolean var0 = var10000;
      vq var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.A();
   }

   public static void p() {
      rj.J();
   }

   public static void o() {
      rj.V();
   }

   public static void K() {
      rj.P();
   }

   public static void y$V() {
      rj.B();
   }

   public static boolean q() {
      return v0.x();
   }

   public static boolean a() {
      return v0.c();
   }

   public static boolean s() {
      return v0.Z();
   }

   public static boolean c(LocalPlayer var0) {
      return m_.Z(var0);
   }

   public static boolean T() {
      boolean var10000 = qe.L;
      d0 var1 = d0.Z();
      boolean var0 = var10000;
      d0 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.T();
      return var0 ? var10000 : var10000;
   }

   public static void R(qe.i var0) {
      com.larpclient.module.v4 var21 = null;
      boolean var22 = false;
      com.larpclient.module.vq var23 = null;
      com.larpclient.module.d9 var24 = null;
      com.larpclient.module.dv var25 = null;
      com.larpclient.s4 var26 = null;
      com.larpclient.sf var27 = null;
      boolean var1 = qe.L;
      qe.i var10000 = var0;
      if (!var1) {
         label343:
         if (var0 == qe.i.Q) {
            d7 var2 = d7.U();
            label349:
            if (qe.y()) {
               d7 var15 = var2;
               if (!var1) {
                  if (var2 == null) {
                     break label349;
                  }

                  var15 = var2;
               }

               if (var15.w()) {
                  break label343;
               }
            }

            qe.i(qe.i.Q);
         }

         var10000 = var0;
      }

      if (!var1) {
         label329:
         if (var10000 == qe.i.O) {
            vb var3 = vb.p$vb();
            label335:
            if (qe.y()) {
               vb var16 = var3;
               if (!var1) {
                  if (var3 == null) {
                     break label335;
                  }

                  var16 = var3;
               }

               if (var16.j()) {
                  break label329;
               }
            }

            qe.i(qe.i.O);
         }

         var10000 = var0;
      }

      if (!var1) {
         label315:
         if (var10000 == qe.i.C) {
            vi var4 = vi.Z();
            label321:
            if (qe.y()) {
               vi var17 = var4;
               if (!var1) {
                  if (var4 == null) {
                     break label321;
                  }

                  var17 = var4;
               }

               if (var17.z()) {
                  break label315;
               }
            }

            qe.i(qe.i.C);
         }

         var10000 = var0;
      }

      if (!var1) {
         label301:
         if (var10000 == qe.i.d) {
            vk var5 = vk.r();
            label307:
            if (qe.y()) {
               vk var18 = var5;
               if (!var1) {
                  if (var5 == null) {
                     break label307;
                  }

                  var18 = var5;
               }

               if (var18.W()) {
                  break label301;
               }
            }

            qe.i(qe.i.d);
         }

         var10000 = var0;
      }

      if (!var1) {
         label287:
         if (var10000 == qe.i.r) {
            va var6 = va.y();
            label293:
            if (qe.y()) {
               va var19 = var6;
               if (!var1) {
                  if (var6 == null) {
                     break label293;
                  }

                  var19 = var6;
               }

               if (var19.P()) {
                  break label287;
               }
            }

            qe.i(qe.i.r);
         }

         var10000 = var0;
      }

      if (!var1) {
         label273:
         if (var10000 == qe.i.j) {
            v6 var7 = v6.t();
            label279:
            if (qe.y()) {
               v6 var20 = var7;
               if (!var1) {
                  if (var7 == null) {
                     break label279;
                  }

                  var20 = var7;
               }

               if (var20.q()) {
                  break label273;
               }
            }

            qe.i(qe.i.j);
         }

         var10000 = var0;
      }

      if (!var1) {
         label255:
         if (var10000 == qe.i.w) {
            v4 var8;
            label265: {
               label264: {
                  var8 = v4.N();
                  if (!var1) {
                     if (qe.y()) {
                        var21 = var8;
                        if (var1) {
                           break label265;
                        }

                        if (var8 != null) {
                           break label264;
                        }
                     }

                     qe.i(qe.i.w);
                  }

                  if (!var1) {
                     break label255;
                  }
               }

               var21 = var8;
            }

            if (!var21.A()) {
               qe.T(qe.i.w, var8.s(), var8.M(), true);
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         label237:
         if (var10000 == qe.i.h) {
            vt var9;
            label247: {
               label246: {
                  var9 = vt.j();
                  if (!var1) {
                     if (var9 != null) {
                        var22 = qe.h();
                        if (var1) {
                           break label247;
                        }

                        if (var22) {
                           break label246;
                        }
                     }

                     qe.i(qe.i.h);
                  }

                  if (!var1) {
                     break label237;
                  }
               }

               var22 = var9.h();
            }

            if (!var22) {
               qe.T(qe.i.h, var9.B(), var9.A(), true);
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         label219:
         if (var10000 == qe.i.p) {
            vq var10;
            label229: {
               label228: {
                  var10 = vq.X();
                  if (!var1) {
                     if (qe.y()) {
                        var23 = var10;
                        if (var1) {
                           break label229;
                        }

                        if (var10 != null) {
                           break label228;
                        }
                     }

                     qe.i(qe.i.p);
                  }

                  if (!var1) {
                     break label219;
                  }
               }

               var23 = var10;
            }

            if (!var23.K()) {
               qe.T(qe.i.p, var10.V$k7(), var10.H(), true);
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         label201:
         if (var10000 == qe.i.L) {
            d9 var11;
            label211: {
               label210: {
                  var11 = d9.I();
                  if (!var1) {
                     if (qe.y()) {
                        var24 = var11;
                        if (var1) {
                           break label211;
                        }

                        if (var11 != null) {
                           break label210;
                        }
                     }

                     qe.i(qe.i.L);
                  }

                  if (!var1) {
                     break label201;
                  }
               }

               var24 = var11;
            }

            if (!var24.D()) {
               qe.T(qe.i.L, var11.W(), var11.V(), var11.M());
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         label183:
         if (var10000 == qe.i.v) {
            dv var12;
            label193: {
               label192: {
                  var12 = dv.t();
                  if (!var1) {
                     if (qe.y()) {
                        var25 = var12;
                        if (var1) {
                           break label193;
                        }

                        if (var12 != null) {
                           break label192;
                        }
                     }

                     qe.i(qe.i.v);
                  }

                  if (!var1) {
                     break label183;
                  }
               }

               var25 = var12;
            }

            if (!var25.w()) {
               qe.T(qe.i.v, var12.Q(), var12.m(), var12.N());
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         label165:
         if (var10000 == qe.i.o) {
            s4 var13;
            label175: {
               label174: {
                  var13 = s4.e();
                  if (!var1) {
                     if (qe.y()) {
                        var26 = var13;
                        if (var1) {
                           break label175;
                        }

                        if (var13 != null) {
                           break label174;
                        }
                     }

                     qe.i(qe.i.o);
                  }

                  if (!var1) {
                     break label165;
                  }
               }

               var26 = var13;
            }

            if (!var26.H()) {
               qe.T(qe.i.o, var13.R(), var13.l(), true);
            }
         }

         var10000 = var0;
      }

      if (var10000 == qe.i.z) {
         sf var14;
         label159: {
            label158: {
               var14 = sf.Y();
               if (!var1) {
                  if (qe.y()) {
                     var27 = var14;
                     if (var1) {
                        break label159;
                     }

                     if (var14 != null) {
                        break label158;
                     }
                  }

                  qe.i(qe.i.z);
               }

               if (!var1) {
                  return;
               }
            }

            var27 = var14;
         }

         if (!var27.I()) {
            qe.T(qe.i.z, var14.e(), var14.D(), true);
         }
      }
   }

   public static void n() {
      d7.Y();
   }

   public static void C() {
      ((CombatMinecraftAccessor)Minecraft.getInstance()).larpPick(1.0F);
   }

   public static boolean E(KeyMapping var0) {
      boolean var1 = qe.L;
      int var10000 = ((CombatKeyAccessor)var0).larpClickCount();
      if (!var1) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return (boolean)(var10000 != 0);
   }

   public static Vec3 x(float var0, double var1, double var3, boolean var5) {
      return w8.Y(var0, var1, var3, var5);
   }

   public static boolean d() {
      return w8.P();
   }

   public static boolean F(Module var0) {
      return ot.K(var0);
   }
}
