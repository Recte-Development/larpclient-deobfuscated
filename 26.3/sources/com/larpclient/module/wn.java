package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.qe;
import com.larpclient.loader.pp;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class wn extends Module {
   private static wn r;
   private final i H;
   private final com.larpclient.module.q m;
   private final com.larpclient.module.q G;
   private final z c;
   private final z R;
   private final z E;
   private final z U;
   private static  boolean u;
   private static Supplier<pp> v;
   private final pp T;
   private Object y;
   private Object P;
   private Object M;
   private Vec3 F;
   private long K;
   private static  String[] a;
   private static  String[] b;

   public wn() {
      boolean var10000 = w8.S;
      super("SmoothCamera", "Smooths out your camera as you move", Category.PLAYER, -1);
      boolean var1 = var10000;
      this.H = this.addSetting(new i("Mode", "How the camera follows movement", "Default", "Default", "Smooth"));
      this.m = this.addSetting(new com.larpclient.module.q("Enable First POV", "Also smooth camera movement in first person", false));
      this.G = this.addSetting(new com.larpclient.module.q("Reset On Perspective", "Reset smoothing when switching perspective", true));
      this.c = this.v("Horizontal Factor", "Higher values add more horizontal lag", 0.9);
      this.R = this.v("Vertical Factor", "Higher values add more vertical lag", 0.93);
      this.E = this.addSetting(new z("Smooth Horizontal Speed", "Horizontal follow speed in blocks per second", 2.2, 0.1, 10.0, 0.1));
      this.U = this.addSetting(new z("Smooth Vertical Speed", "Higher values make vertical movement catch up faster", 1.4, 0.1, 10.0, 0.1));
      this.T = u ? null : new com.larpclient.loader.features.qa.p();
      r = this;
      this.c.N(() -> this.H.b("Default"));
      this.R.N(() -> this.H.b("Default"));
      this.E.N(() -> this.H.b("Smooth"));
      this.U.N(() -> this.H.b("Smooth"));

      for (p var3 : this.getSettings()) {
         var3.h(var1x -> this.d());
         if (var1) {
            break;
         }
      }
   }

   public static wn I() {
      return r;
   }

   public static boolean h(qe.i var0) {
      boolean var1 = w8.S;
      qe.i var10000 = var0;
      if (!var1) {
         if (var0 == qe.i.K) {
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
         if (var10000 == qe.i.p) {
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

      return var10000 == qe.i.B;
   }

   private z v(String var1, String var2, double var3) {
      return this.addSetting(new z(var1, var2, var3, 0.0, 1.0, 0.01) {
         private static  String d;

         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, d, this.getValue());
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }
      });
   }

   public Vec3 B(Camera var1, Vec3 var2) {
      Minecraft var16 = null;
      wn var19 = null;
      net.minecraft.client.Camera var14 = null;
      int var21 = 0;
      boolean var3 = w8.S;
      Minecraft var4 = getMc();
      if (!var3) {
         wn var17;
         label174: {
            label168: {
               label167:
               if (this.isRuntimeActive()) {
                  Minecraft var10000 = var4;
                  if (!var3) {
                     if (var4 == null) {
                        break label167;
                     }

                     var10000 = var4;
                  }

                  if (!var3) {
                     if (var10000.level == null) {
                        break label167;
                     }

                     var10000 = var4;
                  }

                  if (!var3) {
                     if (var10000.player == null) {
                        break label167;
                     }

                     var10000 = var4;
                  }

                  label176: {
                     Object var13 = var10000.player;
                     if (!var3) {
                        if (!var10000.player.isAlive()) {
                           break label167;
                        }

                        var14 = var1;
                        if (var3) {
                           break label176;
                        }

                        var13 = var1.entity();
                     }

                     if (var13 == null) {
                        break label167;
                     }

                     var14 = var1;
                  }

                  Entity var6 = var14.entity();
                  boolean var15 = var6 instanceof LivingEntity;
                  if (!var3) {
                     if (var15) {
                        LivingEntity var5 = (LivingEntity)var6;
                        if (var3) {
                           return var2;
                        }

                        if (var5.isSleeping()) {
                           break label167;
                        }
                     }

                     var15 = var1.isPanoramicMode();
                  }

                  if (!var3) {
                     if (var15) {
                        break label167;
                     }

                     var15 = h(qe.E());
                  }

                  label178: {
                     if (!var3) {
                        if (!var15) {
                           break label167;
                        }

                        var16 = var4;
                        if (var3) {
                           break label178;
                        }

                        var15 = var4.options.getCameraType().isFirstPerson();
                     }

                     if (!var15) {
                        break label168;
                     }

                     var17 = this;
                     if (var3) {
                        break label174;
                     }

                     var16 = this.m.getValue();
                  }

                  if ((Boolean)var16) {
                     break label168;
                  }
               }

               var17 = this;
               break label174;
            }

            CameraType var7;
            double var8;
            long var12;
            label107: {
               label180: {
                  label181: {
                     label182: {
                        var12 = System.nanoTime();
                        var7 = var4.options.getCameraType();
                        var8 = (var12 - this.K) * 1.0E-9;
                        Object var18 = this;
                        if (!var3) {
                           if (this.y != var4.level) {
                              break label180;
                           }

                           var19 = this;
                           if (var3) {
                              break label182;
                           }

                           var18 = this.P;
                        }

                        if (var18 != var1.entity()) {
                           break label180;
                        }

                        var17 = this;
                        if (var3) {
                           break label181;
                        }

                        var19 = this.G.getValue();
                     }

                     if ((Boolean)var19) {
                        var17 = this;
                        if (var3) {
                           break label181;
                        }

                        if (this.M != var7) {
                           break label180;
                        }
                     }

                     var17 = this;
                  }

                  if (!var3) {
                     if (var17.F == null) {
                        break label180;
                     }

                     var17 = this;
                  }

                  double var22;
                  var21 = (var22 = var17.F.distanceToSqr(var2) - 256.0) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                  if (var3) {
                     break label107;
                  }

                  if (var21 <= 0) {
                     double var23;
                     var21 = (var23 = var8 - 0.25) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
                     if (var3) {
                        break label107;
                     }

                     if (var21 <= 0) {
                        var21 = 0;
                        break label107;
                     }
                  }
               }

               var21 = 1;
            }

            int var10 = var21;
            this.y = var4.level;
            this.P = var1.entity();
            this.M = var7;
            this.F = var2;
            this.K = var12;
            pp var11 = this.E();
            if (!var3) {
               if (var11 != null) {
                  if (var10 != 0) {
                     var11.clear();
                  }

                  return var11.advance(var2, var8, this.H.b("Smooth"), this.c.getValue(), this.R.getValue(), this.E.getValue(), this.U.getValue());
               }

               this.d();
            }

            return var2;
         }

         var17.d();
      }

      return var2;
   }

   private void d() {
      boolean var1 = w8.S;
      pp var2 = this.E();
      if (!var1) {
         if (var2 != null) {
            var2.clear();
         }

         this.y = this.P = this.M = null;
         this.F = null;
         this.K = 0L;
      }
   }

   @Override
   public void onEnable() {
      this.d();
      gw.a(b(-32328, -14217), "Position smoothing enabled; mode={}, first POV={}", this.H.getValue(), this.m.getValue());
   }

   @Override
   public void onDisable() {
      this.d();
   }

   private pp E() {
      boolean var1 = w8.S;
      pp var2;
      if (u) {
         var2 = v;
         if (!var1) {
            if (v == null) {
               return null;
            }

            var2 = v.get();
         }

         var2 = var2;
      } else {
         var2 = this.T;
      }

      return var2;
   }

   public static void f(Supplier<pp> var0) {
      if (!u) {
         throw new IllegalStateException("The streamed SmoothCamera host requires its bootstrap marker");
      }

      v = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
