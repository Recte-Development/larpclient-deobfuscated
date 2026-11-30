package com.larpclient.loader.features.q5;

import com.larpclient.loader.nw;
import com.larpclient.module.v6;
import java.util.Arrays;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class n1 implements nw {
   private static final int X = 3;
   private static final int t = 10;
   private static final float w = 25.0F;
   private static final double g = Math.PI / 3;
   private static final double T = 0.7;
   private static final double L = 1.0;
   private static  float[] y;
   private LocalPlayer k;
   private LocalPlayer i;
   private ClientLevel D;
   private LivingEntity E;
   private long l;
   private boolean e;
   private int s = 1;
   private int j;
   private int o;
   private int A;
   private float[] H;
   private float W;
   private String c = "";
   private Input P;
   private Input G;
   private Vec2 m;
   private Vec2 p;
   private static  String[] a;
   private static  String[] b;

   public void reset() {
      this.clear();
      this.j = 0;
   }

   public void clear() {
      this.v();
      this.k = null;
      this.D = null;
      this.E = null;
      this.e = false;
      this.c = "";
      this.H = null;
      this.o = this.A = 0;
   }

   public void tick(com.larpclient.loader.nw.i var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      n1 var10000 = this;
      if (!var2) {
         this.v();
         this.e = false;
         if (this.j <= 0) {
            LivingEntity var3 = var1.availableTarget();
            LivingEntity var5 = var3;
            if (!var2) {
               if (var3 == null) {
                  this.clear();
                  return;
               }

               var5 = var3;
            }

            if (var5 != this.E || !var1.direction().equals(this.c)) {
               byte var10001 = (byte)(var1.clockwise() ? 1 : 0);
               if (!var2) {
                  var10001 = (byte)(var10001 != 0 ? 1 : -1);
               }

               this.s = var10001;
               this.c = var1.direction();
               this.H = null;
               this.A = 0;
               var1.diagnostic("Orbit target acquired: entity=" + var3.getId());
            }

            Minecraft var4 = Minecraft.getInstance();
            this.k = var4.player;
            this.D = var4.level;
            this.l = var4.level.getGameTime();
            this.E = var3;
            return;
         }

         this.j--;
         var10000 = this;
      }

      var10000.clear();
      var1.status(a(-15339, -14282));
   }

   public boolean current(com.larpclient.loader.nw.i var1, LocalPlayer var2) {
      boolean var3 = com.larpclient.loader.features.q5.e.d;
      boolean var10000 = var1.active();
      if (!var3) {
         if (!var10000) {
            return false;
         }

         var10000 = this.prepared(var1, var2);
      }

      return var3 ? var10000 : var10000;
   }

   public boolean prepared(com.larpclient.loader.nw.i var1, LocalPlayer var2) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      Minecraft var4 = Minecraft.getInstance();
      boolean var3 = var10000;
      if (this.j == 0) {
         LocalPlayer var5 = var2;
         if (!var3) {
            if (var2 == null) {
               return false;
            }

            var5 = var2;
         }

         if (!var3) {
            if (var5 != this.k) {
               return false;
            }

            var5 = var2;
         }

         if (var5 == var4.player) {
            n1 var6 = this;
            if (!var3) {
               if (this.D != var4.level) {
                  return false;
               }

               var6 = this;
            }

            if (!var3) {
               if (var6.l != var4.level.getGameTime()) {
                  return false;
               }

               var6 = this;
            }

            LivingEntity var7 = var6.E;
            if (!var3) {
               if (var6.E == null) {
                  return false;
               }

               var7 = var1.availableTarget();
            }

            if (var7 == this.E) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean corrected() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      int var10000 = this.j;
      if (!var1) {
         var10000 = this.j == 0 ? 1 : 0;
      }

      int var2 = var10000;
      this.clear();
      this.j = 20;
      return (var2 != 0);
   }

   public double ring(Vec3 var1, AABB var2, double var3, double var5) {
      return i(var1, var2, var3, var5);
   }

   public Input assistInput(com.larpclient.loader.nw.i var1, LocalPlayer var2, Input var3) {
      boolean var4 = com.larpclient.loader.features.q5.e.d;
      boolean var10000 = this.current(var1, var2);
      if (!var4) {
         if (!var10000) {
            return var3;
         }

         var10000 = var3.shift();
      }

      if (!var4) {
         if (var10000) {
            this.clear();
            var1.status(a(-15334, -29057));
            return var3;
         }

         var10000 = var1.fast();
      }

      if (!var10000) {
         return this.r(var1, var2, var3);
      }

      Vec3 var5 = this.Q(var1);
      Vec2 var6 = h(var5, var2.getYRot());
      return this.c(
         var2,
         var3,
         var6,
         new Input(
            var6.y > 0.1F,
            var6.y < -0.1F,
            var6.x > 0.1F,
            var6.x < -0.1F,
            var3.jump() || this.f(var1, var2, var5.lengthSqr() > 0.0),
            var3.shift(),
            var3.sprint()
         )
      );
   }

   private Input r(com.larpclient.loader.nw.i var1, LocalPlayer var2, Input var3) {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      float[] var5 = this.w(var1);
      boolean var4 = (var10000 != 0);
      float var10;
      var10000 = (var10 = var5[0] - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
      if (!var4) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var6;
      var6 = var10000;
      float var11;
      var10000 = (var11 = var5[0] - 0.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
      label58:
      if (!var4) {
         if ((var10000 == 0)) {
            float var12;
            var10000 = (var12 = var5[1] - 0.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
            if (var4) {
               break label58;
            }

            if ((var10000 == 0)) {
               var10000 = 0;
               break label58;
            }
         }

         var10000 = 1;
      }

      int var7 = var10000;
      return this.c(
         var2,
         var3,
         new Vec2(var5[1], var5[0]).normalized(),
         new Input(
            (var6 != 0),
            var5[0] < 0.0F,
            var5[1] > 0.0F,
            var5[1] < 0.0F,
            var3.jump() || this.f(var1, var2, (var7 != 0)),
            var3.shift(),
            var6 != 0 && !var2.horizontalCollision
         )
      );
   }

   private boolean f(com.larpclient.loader.nw.i var1, LocalPlayer var2, boolean var3) {
      LocalPlayer var5 = null;
      boolean var4 = com.larpclient.loader.features.q5.e.d;
      boolean var10000 = var3;
      if (!var4) {
         if (!var3) {
            return false;
         }

         var10000 = var1.autoJump();
      }

      label58: {
         if (!var4) {
            if (!var10000) {
               return false;
            }

            var5 = var2;
            if (var4) {
               break label58;
            }

            var10000 = var2.onGround();
         }

         if (!var10000) {
            return false;
         }

         var5 = var2;
      }

      if (!var4) {
         if (!(var5.getDeltaMovement().y <= 0.0)) {
            return false;
         }

         var5 = var2;
      }

      var10000 = var5.getAbilities().mayfly;
      if (!var4) {
         if (var10000) {
            return false;
         }

         var10000 = Minecraft.getInstance().level.noCollision(var2, var2.getBoundingBox().expandTowards(0.0, 1.3, 0.0));
      }

      return var4 ? var10000 : var10000;
   }

   private Input c(LocalPlayer var1, Input var2, Vec2 var3, Input var4) {
      this.i = var1;
      this.P = var2;
      this.m = var1.input.moveVector;
      this.p = var3;
      this.G = var4;
      var1.input.moveVector = var3;
      return var4;
   }

   public boolean usingOrbitInput() {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      n1 var3 = this;
      if (!var1) {
         if (this.i == null) {
            return false;
         }

         var3 = this;
      }

      if (!var1) {
         if (var3.i != var2.player) {
            return false;
         }

         var3 = this;
      }

      if (!var1) {
         if (var3.D != var2.level) {
            return false;
         }

         var3 = this;
      }

      if (!var1) {
         if (var3.l != var2.level.getGameTime()) {
            return false;
         }

         var3 = this;
      }

      return var3.i.input.moveVector == this.p;
   }

   private void v() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      Minecraft var2 = Minecraft.getInstance();
      if (!var1) {
         n1 var10000;
         label40: {
            if (this.i != null) {
               var10000 = this;
               if (var1) {
                  break label40;
               }

               if (this.i == var2.player) {
                  var10000 = this;
                  if (var1) {
                     break label40;
                  }

                  if (this.D == var2.level) {
                     var10000 = this;
                     if (var1) {
                        break label40;
                     }

                     if (this.l == var2.level.getGameTime()) {
                        LocalPlayer var3 = this.i;
                        if (!var1) {
                           if (this.i.input.keyPresses == this.G) {
                              this.i.input.keyPresses = this.P;
                           }

                           var10000 = this;
                           if (var1) {
                              break label40;
                           }

                           var3 = this.i;
                        }

                        if (var3.input.moveVector == this.p) {
                           this.i.input.moveVector = this.m;
                        }
                     }
                  }
               }
            }

            this.i = null;
            this.P = this.G = null;
            var10000 = this;
         }

         var10000.m = this.p = null;
      }
   }

   public Vec3 movement(com.larpclient.loader.nw.i var1, LocalPlayer var2, Vec3 var3) {
      boolean var4 = com.larpclient.loader.features.q5.e.d;
      n1 var10000 = this;
      if (!var4) {
         if (this.e) {
            return var3;
         }

         var10000 = this;
      }

      if (!var4) {
         if (!var10000.current(var1, var2)) {
            this.v();
            return var3;
         }

         var10000 = this;
      }

      if (!var4) {
         var10000.e = true;
         if (!var1.fast()) {
            return var3;
         }

         var10000 = this;
      }

      Vec3 var5 = var10000.Q(var1);
      Vec3 var6 = new Vec3(var5.x, var3.y, var5.z);
      var2.setDeltaMovement(var6);
      return var6;
   }

   private float[] w(com.larpclient.loader.nw.i var1) {
      boolean var2;
      LocalPlayer var3;
      float var4;
      label91: {
         boolean var10000 = com.larpclient.loader.features.q5.e.d;
         var3 = Minecraft.getInstance().player;
         var2 = var10000;
         var4 = var3.getYRot();
         n1 var10 = this;
         if (!var2) {
            if (this.A <= 0) {
               break label91;
            }

            var10 = this;
         }

         var10.A--;
      }

      double var5 = i(var3.getEyePosition(), this.E.getBoundingBox(), var1.distance(), var1.reach());
      if (!var2) {
         if (!(var5 <= 0.0)) {
            n1 var11;
            var11 = this;
            label81:
            if (!var2) {
               if (this.H != null) {
                  var11 = this;
                  if (var2) {
                     break label81;
                  }

                  label77:
                  if (this.o-- > 0) {
                     float var17;
                     int var13 = (var17 = Math.abs(Mth.wrapDegrees(var4 - this.W)) - 25.0F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
                     if (!var2) {
                        if (var13 > 0) {
                           break label77;
                        }

                        var11 = this;
                        if (var2) {
                           break label81;
                        }

                        var13 = (this.a(var1, this.H, var4) ? 1 : 0);
                     }

                     if (var13 != 0) {
                        return this.H;
                     }
                  }
               }

               var11 = this;
            }

            label107: {
               Vec3 var7 = var11.E.getBoundingBox().getCenter();
               float[] var8 = W(var3.position(), var7, var5, this.s, var4);
               boolean var14 = this.a(var1, var8, var4);
               if (!var2) {
                  if (!var14) {
                     float[] var9 = this.A == 0 ? W(var3.position(), var7, var5, -this.s, var4) : null;
                     if (var2) {
                        return y;
                     }

                     if (var9 == null) {
                        break label107;
                     }

                     var11 = this;
                     if (!var2) {
                        if (!this.a(var1, var9, var4)) {
                           break label107;
                        }

                        this.s = -this.s;
                        var11 = this;
                     }

                     var11.A = 10;
                     var8 = var9;
                     var1.diagnostic(a(-15332, -18277));
                  }

                  if (var2) {
                     return var8;
                  }

                  var14 = Arrays.equals(var8, this.H);
               }

               if (!var14) {
                  var1.diagnostic(String.format(Locale.ROOT, a(-15333, -11478), var8[0], var8[1], var3.position().subtract(var7).horizontalDistance(), var5));
               }

               this.H = var8;
               this.o = 2;
               this.W = var4;
               var1.status(a(-15330, -28638));
               return var8;
            }

            this.H = null;
            var1.status(a(-15336, 7464));
            return y;
         }

         this.H = null;
      }

      return y;
   }

   private boolean a(com.larpclient.loader.nw.i var1, float[] var2, float var3) {
      Vec3 var4 = ns.l(var2[1], var2[0], var3);
      return this.A(var1, var4.scale(Minecraft.getInstance().player.onGround() ? 0.7 : 1.0));
   }

   private Vec3 Q(com.larpclient.loader.nw.i var1) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      LocalPlayer var3 = Minecraft.getInstance().player;
      boolean var2 = var10000;
      double var4 = i(var3.getEyePosition(), this.E.getBoundingBox(), var1.radius(), var1.reach());
      if (var4 <= 0.0) {
         return Vec3.ZERO;
      }

      Vec3 var6 = this.E.getBoundingBox().getCenter();
      Vec3 var7 = t(var3.position(), var6, var4, var1.speed(), this.s, var3.getYRot());
      if (!var2) {
         if (!this.A(var1, var7)) {
            Vec3 var8 = t(var3.position(), var6, var4, var1.speed(), -this.s, var3.getYRot());
            if (!var2) {
               if (this.A(var1, var8)) {
                  this.s = -this.s;
                  var1.diagnostic(a(-15331, -4609));
                  var1.status(a(-15330, -28638));
                  return var8;
               }

               var1.status(a(-15335, 26159));
            }

            return Vec3.ZERO;
         }

         var1.status(a(-15329, 24160));
      }

      return var7;
   }

   private boolean A(com.larpclient.loader.nw.i var1, Vec3 var2) {
      boolean var15 = false;
      Minecraft var4 = Minecraft.getInstance();
      LocalPlayer var5 = var4.player;
      boolean var3 = com.larpclient.loader.features.q5.e.d;
      AABB var6 = var5.getBoundingBox().deflate(0.001);
      int var10000 = (var4.level.noCollision(var5, var6.expandTowards(var2.x, Math.max(0.0, var5.getDeltaMovement().y), var2.z)) ? 1 : 0);
      if (!var3) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = Math.max(1, (int)Math.ceil(var2.horizontalDistance() / 0.25));
      }

      int var7 = var10000;
      double var8 = var5.onGround() ? 0.6 : 2.0;
      int var10 = 1;

      while (true) {
         if (var10 <= var7) {
            double var11 = var5.getX() + var2.x * var10 / var7;
            double var13 = var5.getZ() + var2.z * var10 / var7;
            var15 = var4.level.hasChunkAt(BlockPos.containing(var11, var5.getY(), var13));
            if (var3) {
               break;
            }

            if (!var3) {
               if (!var15) {
                  return false;
               }

               var15 = var1.avoidEdges();
            }

            label61: {
               if (!var3) {
                  if (!var15) {
                     break label61;
                  }

                  var15 = var4.level.noBlockCollision(var5, new AABB(var11 - 0.1, var6.minY - var8, var13 - 0.1, var11 + 0.1, var6.minY, var13 + 0.1));
               }

               if (var3) {
                  return var15;
               }

               if (var15) {
                  return false;
               }
            }

            var10++;
            if (!var3) {
               continue;
            }
         }

         var15 = true;
         break;
      }

      return var15;
   }

   public static float[] W(Vec3 var0, Vec3 var1, double var2, int var4, float var5) {
      Vec3 var9 = null;
      boolean var6 = com.larpclient.loader.features.q5.e.d;
      double var10000 = var2;
      if (!var6) {
         if (!Double.isFinite(var2)) {
            return y;
         }

         var10000 = var2;
      }

      double var10;
      int var7 = (var10 = var10000 - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      if (!var6) {
         if (var7 <= 0) {
            return y;
         }

         var7 = (Float.isFinite(var5) ? 1 : 0);
      }

      label62: {
         label63: {
            if (!var6) {
               if (var7 == 0) {
                  return y;
               }

               var10000 = var0.x;
               if (var6) {
                  break label63;
               }

               var7 = (Double.isFinite(var0.x) ? 1 : 0);
            }

            if (var7 == 0) {
               return y;
            }

            var9 = var0;
            if (var6) {
               break label62;
            }

            var10000 = var0.z;
         }

         if (!Double.isFinite(var10000)) {
            return y;
         }

         var9 = var1;
      }

      if (!var6) {
         if (!Double.isFinite(var9.x)) {
            return y;
         }

         var9 = var1;
      }

      if (!var6) {
         if (!Double.isFinite(var9.z)) {
            return y;
         }

         var9 = var0;
      }

      return v6.T(Z(var9, var1, var2, var4, var5), var5);
   }

   public static double Z(Vec3 var0, Vec3 var1, double var2, int var4, float var5) {
      double var7 = var0.x - var1.x;
      double var9 = var0.z - var1.z;
      boolean var6 = com.larpclient.loader.features.q5.e.d;
      double var11 = Math.hypot(var7, var9);
      double var10000 = var11;
      if (!var6) {
         if (var11 < 1.0E-4) {
            return var5;
         }

         var10000 = var7 / var11;
      }

      double var13 = var10000;
      double var15 = var9 / var11;
      double var17 = var4 >= 0 ? 1.0 : -1.0;
      double var19 = Math.clamp((var11 - var2) * (Math.PI / 3), -Math.PI / 2, Math.PI / 2);
      double var21 = -var15 * var17 * Math.cos(var19) - var13 * Math.sin(var19);
      double var23 = var13 * var17 * Math.cos(var19) - var15 * Math.sin(var19);
      return Mth.wrapDegrees(Math.toDegrees(Math.atan2(var23, var21)) - 90.0);
   }

   public static Vec3 t(Vec3 var0, Vec3 var1, double var2, double var4, int var6, float var7) {
      boolean var8 = com.larpclient.loader.features.q5.e.d;
      double var10000 = var2;
      if (!var8) {
         if (!Double.isFinite(var2)) {
            return Vec3.ZERO;
         }

         var10000 = var4;
      }

      if (!var8) {
         if (!Double.isFinite(var10000)) {
            return Vec3.ZERO;
         }

         var10000 = var2;
      }

      if (!var8) {
         if (var10000 <= 0.0) {
            return Vec3.ZERO;
         }

         var10000 = var4;
      }

      if (!var8) {
         if (var10000 <= 0.0) {
            return Vec3.ZERO;
         }

         if (var8) {
            return var0;
         }

         var10000 = var0.x;
      }

      if (Double.isFinite(var10000)) {
         if (var8) {
            return var0;
         }

         if (Double.isFinite(var0.z)) {
            if (var8) {
               return var1;
            }

            if (Double.isFinite(var1.x)) {
               if (var8) {
                  return var1;
               }

               if (Double.isFinite(var1.z) && Float.isFinite(var7)) {
                  label50: {
                     double var9 = var0.x - var1.x;
                     double var11 = var0.z - var1.z;
                     var10000 = var9 * var9;
                     if (!var8) {
                        if (var10000 + var11 * var11 < 1.0E-8) {
                           var10000 = Math.toRadians(var7);
                           break label50;
                        }

                        var10000 = var11;
                     }

                     var10000 = Math.atan2(var10000, var9);
                  }

                  double var13 = var10000;
                  int var10001 = var6;
                  if (!var8) {
                     var10001 = var6 >= 0 ? 1 : -1;
                  }

                  var13 += var10001 * 2 * Math.asin(Math.min(1.0, var4 / (2.0 * var2)));
                  Vec3 var15 = new Vec3(var1.x + Math.cos(var13) * var2 - var0.x, 0.0, var1.z + Math.sin(var13) * var2 - var0.z);
                  double var16 = var15.length();
                  return var16 > var4 ? var15.scale(var4 / var16) : var15;
               }
            }
         }
      }

      return Vec3.ZERO;
   }

   public static double i(Vec3 var0, AABB var1, double var2, double var4) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      double var7 = Math.max(var1.minY - var0.y, Math.max(0.0, var0.y - var1.maxY));
      boolean var6 = var10000;
      double var9 = Math.max(0.0, var4 - 0.25);
      double var11 = var9 * var9 - var7 * var7;
      double var13 = var11;
      if (!var6) {
         label20:
         if (Double.isFinite(var11)) {
            double var14 = var11;
            if (!var6) {
               if (var11 <= 0.0) {
                  break label20;
               }

               var14 = Math.max(0.0, Math.min(var2, Math.sqrt(var11) + Math.min(var1.getXsize(), var1.getZsize()) / 2.0));
            }

            return var14;
         }

         var13 = 0.0;
      }

      return var13;
   }

   public static Vec2 h(Vec3 var0, float var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      Vec3 var10000 = var0;
      if (!var2) {
         if (var0.horizontalDistanceSqr() < 1.0E-8) {
            return Vec2.ZERO;
         }

         var10000 = var0.normalize();
      }

      Vec3 var3 = var10000;
      double var4 = Math.toRadians(var1);
      double var6 = Math.cos(var4);
      double var8 = Math.sin(var4);
      return new Vec2((float)(var6 * var3.x + var8 * var3.z), (float)(-var8 * var3.x + var6 * var3.z));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
