package com.larpclient.loader.features.q8;

import com.larpclient.g6;
import com.larpclient.gb;
import com.larpclient.h0;
import com.larpclient.k5;
import com.larpclient.r2;
import com.larpclient.loader.f8;
import com.larpclient.m.i;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;

public final class mg implements f8 {
   private static final int F = 3;
   private final h0 H = new h0();
   private final bp b = new bp();
   private static  String[] a;
   private static  String[] c;

   public void tick(Minecraft var1, com.larpclient.loader.f8.j var2) {
      com.larpclient.j.v var12 = null;
      com.larpclient.loader.f8.j var11 = null;
      com.larpclient.loader.f8.j var16 = null;
      int var17 = 0;
      int var3 = __$h.e;
      String var10000 = var2.style();
      if (var3 == 0) {
         if (B(var10000, "Ghost Echo")) {
            this.b.o = var2.interval();
            this.b.M = var2.ghostLife();
            mg var18 = this;
            if (var3 == 0) {
               this.b.A = var2.ghostCount();
               this.b.C = var2.ghostOpacity();
               this.b.k = var2.ghostStyle();
               this.b.b = var2.ghostFade();
               this.b.n = var2.bloom();
               this.b.X = var2.from();
               this.b.M();
               if (!var2.sparks()) {
                  return;
               }

               var18 = this;
            }

            var18.W(var2, var1.player, var1.player.getBbHeight(), 1.0);
            return;
         }

         var10000 = var2.style();
      }

      label132: {
         label136: {
            String var10001 = "Comet";
            if (var3 == 0) {
               if (B(var10000, var10001)) {
                  var12 = com.larpclient.j.v.p;
                  break label132;
               }

               var11 = var2;
               if (var3 != 0) {
                  break label136;
               }

               var10000 = var2.style();
               var10001 = "Stardust";
            }

            if (B(var10000, var10001)) {
               var12 = com.larpclient.j.v.C;
               break label132;
            }

            var11 = var2;
         }

         var12 = com.larpclient.j.v.valueOf(var11.taper());
      }

      com.larpclient.j.v var4 = var12;
      k5 var5 = r2.O;
      var5.B = G(var2);
      var5.I = i.valueOf(var2.alpha());
      var5.v = var4;
      var5.e = var2.width();
      var5.y = var2.life();
      var5.m = var2.bloom();
      var5.a = var2.smooth();
      var5.G = var2.from();
      var5.x = var2.to();
      com.larpclient.j var6 = r2.M;
      var6.G = var5.I;
      boolean var19 = B(var2.style(), "Ribbon");
      if (var3 == 0) {
         var19 = !var19;
      }

      var6.b = var19;
      var6.E = var4;
      var6.Y = B(var2.style(), "Ribbon") ? ((com.larpclient.h0.q)null).m : ((com.larpclient.h0.q)null).q;
      var6.B = var2.width();
      var6.U = var2.life();
      var6.I = var2.bloom();
      var6.X = var2.smooth();
      var6.J = var2.from();
      var6.W = var2.to();
      byte var13 = (byte)(var2.player() ? 1 : 0);
      if (var3 == 0) {
         if (var13 != 0) {
            this.g(var2, var1.player, 1.0);
         }

         var13 = 0;
      }

      int var7 = var13;
      int var8 = 0;

      for (Entity var10 : var1.level.entitiesForRendering()) {
         Entity var14 = var10;
         if (var3 == 0) {
            if (var10 == var1.player) {
               continue;
            }

            var14 = var10;
         }

         label139: {
            label115: {
               label140: {
                  double var20;
                  int var15 = (var20 = var14.distanceToSqr(var1.player) - 2304.0) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
                  if (var3 == 0) {
                     if (var15 > 0) {
                        continue;
                     }

                     var16 = var2;
                     if (var3 != 0) {
                        break label140;
                     }

                     var15 = (var2.entities() ? 1 : 0);
                  }

                  if (var15 != 0) {
                     var17 = (var10 instanceof LivingEntity ? 1 : 0);
                     if (var3 != 0) {
                        break label115;
                     }

                     if (var17 != 0) {
                        var17 = var7;
                        if (var3 != 0) {
                           break label115;
                        }

                        if (var7 < 15) {
                           this.g(var2, var10, 0.35);
                           var7++;
                           if (var3 == 0) {
                              break label139;
                           }
                        }
                     }
                  }

                  var16 = var2;
               }

               var17 = (var16.projectiles() ? 1 : 0);
            }

            if (var3 == 0) {
               if (var17 == 0) {
                  break label139;
               }

               var17 = (var10 instanceof Projectile ? 1 : 0);
            }

            if (var3 == 0) {
               if (var17 == 0) {
                  break label139;
               }

               var6.x(var10.getId(), var10.position().add(0.0, 0.15, 0.0));
               var17 = ++var8;
            }

            if (var17 >= 31) {
               break;
            }
         }

         if (var3 != 0) {
            break;
         }
      }
   }

   private static boolean B(String var0, String var1) {
      return var0.equalsIgnoreCase(var1);
   }

   private static com.larpclient.k5.k G(com.larpclient.loader.f8.j var0) {
      int var10000;
      String var2 = var0.style();
      byte var3 = -1;
      int var1 = __$h.e;
      var10000 = var2.hashCode();
      label51:
      if (var1 == 0) {
         switch (var10000) {
            case 2222509:
               var10000 = (var2.equals("Glow") ? 1 : 0);
               if (var1 != 0) {
                  break label51;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case 65290704:
               var10000 = (var2.equals("Comet") ? 1 : 0);
               if (var1 != 0) {
                  break label51;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 == 0) {
                  break;
               }
            case 69609566:
               var10000 = (var2.equals("Helix") ? 1 : 0);
               if (var1 != 0) {
                  break label51;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 == 0) {
                  break;
               }
            case 1380985892:
               var10000 = (var2.equals("Stardust") ? 1 : 0);
               if (var1 != 0) {
                  break label51;
               }

               if (var10000 != 0) {
                  var3 = 3;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> com.larpclient.k5.k.y;
         case 1 -> com.larpclient.k5.k.A;
         case 2 -> com.larpclient.k5.k.P;
         case 3 -> com.larpclient.k5.k.J;
         default -> com.larpclient.k5.k.Q;
      };
   }

   private void g(com.larpclient.loader.f8.j var1, Entity var2, double var3) {
      double var5 = var1.fullBody() ? var2.getBbHeight() : 0.3;
      r2.O.w(var2.getId(), var2.position(), var5, var2.getBbWidth());
      if (var1.sparks()) {
         this.W(var1, var2, var5, var3);
      }
   }

   private void W(com.larpclient.loader.f8.j var1, Entity var2, double var3, double var5) {
      double var32 = 0;
      int var7;
      Vec3 var8;
      Vec3 var9;
      double var10;
      label107: {
         int var10000 = __$h.e;
         var8 = var2.position();
         var9 = new Vec3(var2.xo, var2.yo, var2.zo);
         var7 = var10000;
         var10 = var8.distanceTo(var9);
         if (var7 == 0) {
            if (!(var10 > 4.0)) {
               break label107;
            }

            var9 = var8;
         }

         var10 = 0.0;
      }

      ThreadLocalRandom var12;
      int var28;
      var12 = ThreadLocalRandom.current();
      String var15 = var1.style();
      byte var16 = -1;
      var28 = var15.hashCode();
      label101:
      if (var7 == 0) {
         switch (var28) {
            case 2222509:
               var28 = (var15.equals("Glow") ? 1 : 0);
               if (var7 != 0) {
                  break label101;
               }

               if (var28 == 0) {
                  break;
               }

               var16 = 0;
               if (var7 == 0) {
                  break;
               }
            case 65290704:
               var28 = (var15.equals("Comet") ? 1 : 0);
               if (var7 != 0) {
                  break label101;
               }

               if (var28 == 0) {
                  break;
               }

               var16 = 1;
               if (var7 == 0) {
                  break;
               }
            case 69609566:
               var28 = (var15.equals("Helix") ? 1 : 0);
               if (var7 != 0) {
                  break label101;
               }

               if (var28 == 0) {
                  break;
               }

               var16 = 2;
               if (var7 == 0) {
                  break;
               }
            case 1380985892:
               var28 = (var15.equals("Stardust") ? 1 : 0);
               if (var7 != 0) {
                  break label101;
               }

               if (var28 != 0) {
                  var16 = 3;
               }
         }

         var28 = var16;
      }
      double var13 = switch (var28) {
         case 0 -> 8.0;
         case 1 -> 9.0;
         case 2 -> 6.0;
         case 3 -> 12.0;
         default -> 4.0;
      };
      double var27 = B(var1.style(), "Stardust") ? 0.12 : 0.0;
      double var17 = (var13 * var10 + var27) * var1.density() * var5;
      var28 = (int)var17;
      double var33;
      int var10001 = (var33 = var12.nextDouble() - (var17 - (int)var17)) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
      if (var7 == 0) {
         var10001 = var10001 < 0 ? 1 : 0;
      }

      int var19 = var28 + var10001;
      if (var19 != 0) {
         h0 var20;
         label73: {
            var20 = this.H;
            e(var1, var20, var3);
            var20.Y = var20.o = var2.getBbWidth() * 1.15;
            com.larpclient.loader.f8.j var31 = var1;
            if (var7 == 0) {
               if (B(var1.style(), "Comet")) {
                  var32 = 7.0;
                  break label73;
               }

               var31 = var1;
            }

            var32 = B(var31.style(), "Stardust") ? 1.2 : 3.0;
         }

         double var21 = var32;
         var20.J = (var9.x - var8.x) * var21;
         var20.c = (var9.z - var8.z) * var21;
         double var23 = B(var1.style(), "Comet") ? 0.55 : 0.5;
         int var25 = 0;

         while (var25 < Math.min(var19, 24)) {
            var20.F = y(var1, var12.nextDouble());
            Vec3 var26 = var9.lerp(var8, var12.nextDouble()).add(0.0, var3 * var23, 0.0);
            r2.I.s(var26, var20);
            var25++;
            if (var7 != 0) {
               break;
            }
         }
      }
   }

   private static void e(com.larpclient.loader.f8.j var0, h0 var1, double var2) {
      int var4;
      int var5;
      int var6;
      int var9;
      var5 = var0.from();
      var9 = __$h.e;
      var6 = var0.to();
      var1.V = 3;
      var1.s = 1;
      var1.d = com.larpclient.h0.k.g;
      var1.g = var2;
      var1.q = ((com.larpclient.h0.q)null).q;
      var1.P = var0.bloom();
      var1.y = (int)Math.round(140.0 + 260.0 * var0.density());
      var1.O = gb.b(var5, 0.9);
      var1.M = gb.b(var6, 0.25);
      var1.x = 0.0;
      var1.H = 1.0;
      var1.b = 0.0;
      var4 = var9;
      var1.p = 0.0;
      var1.A = 3.0;
      String var7 = var0.style();
      byte var8 = -1;
      var9 = var7.hashCode();
      label56:
      if (var4 == 0) {
         switch (var9) {
            case 2222509:
               var9 = (var7.equals("Glow") ? 1 : 0);
               if (var4 != 0) {
                  break label56;
               }

               if (var9 == 0) {
                  break;
               }

               var8 = 0;
               if (var4 == 0) {
                  break;
               }
            case 65290704:
               var9 = (var7.equals("Comet") ? 1 : 0);
               if (var4 != 0) {
                  break label56;
               }

               if (var9 == 0) {
                  break;
               }

               var8 = 1;
               if (var4 == 0) {
                  break;
               }
            case 69609566:
               var9 = (var7.equals("Helix") ? 1 : 0);
               if (var4 != 0) {
                  break label56;
               }

               if (var9 == 0) {
                  break;
               }

               var8 = 2;
               if (var4 == 0) {
                  break;
               }
            case 1380985892:
               var9 = (var7.equals("Stardust") ? 1 : 0);
               if (var4 != 0) {
                  break label56;
               }

               if (var9 != 0) {
                  var8 = 3;
               }
         }

         var9 = var8;
      }

      switch (var9) {
         case 0:
            var1.f = 0.025;
            var1.R = 0.06;
            var1.S = 0.45;
            var1.W = 0.95;
            var1.z = 0.18;
            var1.i = 0.45;
            var1.I = -0.35;
            var1.t = 1.6;
            var1.X = 0.4;
            var1.K = i.n;
            var1.Z = com.larpclient.m.d.R;
            if (var4 == 0) {
               break;
            }
         case 1:
            var1.g = var2 * 0.5;
            var1.f = 0.018;
            var1.R = 0.038;
            var1.S = 0.25;
            var1.W = 0.55;
            var1.z = 0.9;
            var1.i = 0.2;
            var1.I = 0.7;
            var1.t = 1.8;
            var1.X = 0.1;
            var1.K = i.m;
            var1.Z = com.larpclient.m.d.R;
            var1.M = gb.b(gb.o(var5, var6, 0.6), 0.3);
            if (var4 == 0) {
               break;
            }
         case 2:
            var1.f = 0.02;
            var1.R = 0.045;
            var1.S = 0.5;
            var1.W = 0.9;
            var1.z = 0.45;
            var1.i = 0.05;
            var1.I = -0.05;
            var1.t = 1.4;
            var1.X = 0.15;
            var1.x = 3.2;
            var1.H = 1.2;
            var1.K = i.n;
            var1.Z = com.larpclient.m.d.i;
            if (var4 == 0) {
               break;
            }
         case 3:
            var1.f = 0.016;
            var1.R = 0.05;
            var1.S = 0.8;
            var1.W = 1.7;
            var1.z = 0.06;
            var1.i = 0.02;
            var1.I = -0.03;
            var1.t = 2.5;
            var1.X = 0.15;
            var1.A = 1.2;
            var1.K = i.c;
            var1.Z = com.larpclient.m.d.t;
            var1.O = gb.b(gb.o(var5, -1, 0.35), 0.95);
            var1.M = gb.b(var6, 0.35);
            if (var4 == 0) {
               break;
            }
         default:
            var1.f = 0.02;
            var1.R = 0.045;
            var1.S = 0.55;
            var1.W = 1.0;
            var1.z = 0.06;
            var1.i = 0.08;
            var1.I = -0.04;
            var1.t = 2.0;
            var1.X = 0.25;
            var1.K = i.n;
            var1.Z = com.larpclient.m.d.R;
      }
   }

   private static com.larpclient.b8.y y(com.larpclient.loader.f8.j var0, double var1) {
      int var3;
      int var6;
      var6 = __$h.e;
      String var4 = var0.style();
      var3 = var6;
      byte var5 = -1;
      var6 = var4.hashCode();
      label101:
      if (var3 == 0) {
         switch (var6) {
            case 2222509:
               var6 = (var4.equals("Glow") ? 1 : 0);
               if (var3 != 0) {
                  break label101;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 0;
               if (var3 == 0) {
                  break;
               }
            case 65290704:
               var6 = (var4.equals("Comet") ? 1 : 0);
               if (var3 != 0) {
                  break label101;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 1;
               if (var3 == 0) {
                  break;
               }
            case 69609566:
               var6 = (var4.equals("Helix") ? 1 : 0);
               if (var3 != 0) {
                  break label101;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 2;
               if (var3 == 0) {
                  break;
               }
            case 1380985892:
               var6 = (var4.equals("Stardust") ? 1 : 0);
               if (var3 != 0) {
                  break label101;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 3;
               if (var3 == 0) {
                  break;
               }
            case -1844412074:
               var6 = (var4.equals("Ghost Echo") ? 1 : 0);
               if (var3 != 0) {
                  break label101;
               }

               if (var6 != 0) {
                  var5 = 4;
               }
         }

         var6 = var5;
      }

      if (var3 == 0) {
         switch (var6) {
            case 0:
               return var1 < 0.72 ? com.larpclient.b8.y.e : com.larpclient.b8.y.P;
            case 1:
               double var9 = var1;
               if (var3 == 0) {
                  if (var1 < 0.6) {
                     return com.larpclient.b8.y.W;
                  }

                  var9 = var1;
               }

               return var9 < 0.85 ? com.larpclient.b8.y.P : com.larpclient.b8.y.Y;
            case 2:
               return var1 < 0.5 ? com.larpclient.b8.y.o : com.larpclient.b8.y.e;
            case 3:
               double var8 = var1;
               double var10001 = 0.5;
               if (var3 == 0) {
                  if (var1 < 0.5) {
                     return com.larpclient.b8.y.Y;
                  }

                  var8 = var1;
                  var10001 = 0.75;
               }

               return var8 < var10001 ? com.larpclient.b8.y.o : com.larpclient.b8.y.e;
            case 4:
               return var1 < 0.6 ? com.larpclient.b8.y.o : com.larpclient.b8.y.e;
            default:
               double var10;
               var6 = (var10 = var1 - 0.7) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
         }
      }

      return var6 < 0 ? com.larpclient.b8.y.z : com.larpclient.b8.y.e;
   }

   public void prepareGhosts(Vec3 var1) {
      this.b.b(var1);
   }

   public void tickGhosts() {
      this.b.J();
   }

   public boolean ghostsGlowing() {
      return this.b.N();
   }

   public void renderGhosts(PoseStack var1, g6 var2, boolean var3) {
      this.b.A(var1, var2, var3);
   }

   public void clearGhosts() {
      this.b.L();
   }

   public void close() {
      r2.I.E(3);
      r2.M.J();
      r2.O.I();
      this.b.L();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
