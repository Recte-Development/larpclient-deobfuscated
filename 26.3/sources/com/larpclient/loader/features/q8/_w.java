package com.larpclient.loader.features.q8;

import com.larpclient.ek;
import com.larpclient.gb;
import com.larpclient.pt;
import com.larpclient.rs;
import com.larpclient.sd;
import com.larpclient.loader.f2;
import com.larpclient.m5.t;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class _w implements f2 {
   private Object m;
   private Object T;
   private Vec3 g;
   private Vec3 M = Vec3.ZERO;
   private float n = Float.NaN;
   private float R;
   private float S;
   private double K;
   private double W;
   private double f;
   private double k;
   private double e;
   private double O;
   private double E = 6.5;
   private double d;
   private double X;
   private double Q;
   private int h;
   private boolean r;
   private int l;
   private String Y;
   private final ArrayDeque<_w.p> V = new ArrayDeque<>();
   private long A;
   private _w.k p;
   private final Random D = new Random(1279349328L);
   private double q;
   private static  String[] a;
   private static  String[] b;

   public void clear() {
      this.p = null;
      this.A = 0L;
      this.m = this.T = null;
      this.g = null;
      this.M = Vec3.ZERO;
      this.n = Float.NaN;
      this.V.clear();
      this.Q = pt.S();
      this.Y = null;
      this.K = this.W = this.f = this.k = this.O = this.d = this.X = 0.0;
      this.e = 1.0;
      this.E = 6.5;
      this.h = 0;
      this.r = false;
      this.l = 0;
      this.q = 0.0;
      this.D.setSeed(1279349328L);
   }

   public void react(double var1, boolean var3) {
      int var4 = __$h.e;
      _w var10000 = this;
      if (var4 == 0) {
         this.k = Math.max(this.k, var1);
         if (!var3) {
            return;
         }

         var10000 = this;
      }

      var10000.e = 0.0;
   }

   public t label() {
      _w.k var2 = this.p;
      int var1 = __$h.e;
      _w.k var10000 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var10000 = var2;
      }

      return var10000.label;
   }

   public long visibleAt() {
      return this.A;
   }

   public boolean prepare(com.larpclient.loader.f2.y var1, float var2, CameraRenderState var3) {
      net.minecraft.client.KeyMapping var51 = null;
      net.minecraft.world.phys.Vec3 var63 = null;
      net.minecraft.world.phys.Vec3 var65 = null;
      java.util.ArrayDeque<com.larpclient.loader.features.q8._w.p> var73 = null;
      net.minecraft.world.phys.Vec3 var75 = null;
      _w var49 = null;
      Vec3 var52 = null;
      Vec3 var53 = null;
      float var62 = 0;
      Minecraft var64 = null;
      _w var67 = null;
      int var68 = 0;
      com.larpclient.loader.f2.y var70 = null;
      _w var72 = null;
      int var10000 = __$h.e;
      this.p = null;
      int var4 = var10000;
      if (var1 == null) {
         return false;
      }

      Minecraft var5;
      boolean var6;
      String var7;
      byte var8;
      boolean var9;
      label381: {
         label380: {
            var5 = Minecraft.getInstance();
            var6 = var1.realism();
            var7 = var1.style();
            var8 = (byte)(var1.still() ? 1 : 0);
            var9 = false;
            if (var4 == 0) {
               if (this.m == var5.level) {
                  var49 = this;
                  if (var4 != 0) {
                     break label380;
                  }

                  if (this.T == var5.player) {
                     var49 = this;
                     if (var4 != 0) {
                        break label380;
                     }

                     if (Objects.equals(this.Y, var7 + ":" + var6)) {
                        break label381;
                     }
                  }
               }

               this.clear();
               var9 = true;
               this.m = var5.level;
               this.T = var5.player;
               this.Y = var7 + ":" + var6;
            }

            var49 = this;
         }

         var49.Q = pt.S();
      }

      double var10 = Math.clamp(pt.S() - this.Q, 0.0, 0.1);
      this.Q = pt.S();
      this.X += var10;
      double var12 = var1.scale();
      Vec3 var14 = var5.player.getEyePosition(var2);
      Vec3 var15 = var5.player.getDeltaMovement();
      float var16 = (float)Math.toRadians(var5.player.getViewYRot(var2));
      var10000 = (Float.isNaN(this.n) ? 1 : 0);
      if (var4 == 0) {
         if (var10000 != 0) {
            this.n = var16;
         }

         double var81;
         var10000 = (var81 = var15.horizontalDistance() * 20.0 - 1.0) == 0.0 ? 0 : (var81 < 0.0 ? -1 : 1);
      }

      Vec3 var17;
      label366: {
         label365: {
            label385: {
               label363: {
                  label386: {
                     if (var4 == 0) {
                        if (var10000 > 0) {
                           this.n = this.n + d((float)Math.atan2(-var15.x, var15.z) - this.n) * (float)Math.min(1.0, var10 * 3.0);
                           if (var4 == 0) {
                              break label385;
                           }
                        }

                        var51 = var5.options.keyUse;
                        if (var4 != 0) {
                           break label386;
                        }

                        var10000 = (var5.options.keyUse.isDown() ? 1 : 0);
                     }

                     if (var10000 != 0) {
                        break label363;
                     }

                     var51 = var5.options.keyAttack;
                  }

                  if (!var51.isDown()) {
                     break label385;
                  }
               }

               var52 = this.g;
               if (var4 != 0) {
                  break label365;
               }

               if (this.g != null) {
                  var52 = this.g;
                  if (var4 != 0) {
                     break label365;
                  }

                  var17 = this.g.subtract(var14);
                  if (var17.length() < 6.0) {
                     var53 = var17;
                     if (var4 != 0) {
                        break label366;
                     }

                     if (var17.length() > 0.001) {
                        var53 = var17;
                        if (var4 != 0) {
                           break label366;
                        }

                        if (var17.normalize().dot(var5.player.getViewVector(var2)) > Math.cos(Math.toRadians(28.0))) {
                           this.n = this.n + d(var16 - this.n) * (float)Math.min(1.0, var10 * 6.0);
                        }
                     }
                  }
               }
            }

            var52 = new Vec3(-Math.sin(this.n), 0.0, Math.cos(this.n));
         }

         var17 = var52;
         var53 = new Vec3(-var17.z, 0.0, var17.x);
      }

      Vec3 var18;
      int var21;
      var18 = var53;
      String var20 = var1.position();
      var21 = -1;
      var10000 = var20.hashCode();
      label335:
      if (var4 == 0) {
         switch (var10000) {
            case 76451882:
               var10000 = (var20.equals("Orbit") ? 1 : 0);
               if (var4 != 0) {
                  break label335;
               }

               if (var10000 == 0) {
                  break;
               }

               var21 = 0;
               if (var4 == 0) {
                  break;
               }
            case 1986002266:
               var10000 = (var20.equals("Behind") ? 1 : 0);
               if (var4 != 0) {
                  break label335;
               }

               if (var10000 != 0) {
                  var21 = 1;
               }
         }

         var10000 = var21;
      }
      Vec3 var19;
      label320: {
         var19 = switch (var10000) {
            case 0 -> var14.add(Math.cos(this.X * 0.9) * 1.3 * var12, -0.15 + Math.sin(this.X * 1.7) * 0.15, Math.sin(this.X * 0.9) * 1.3 * var12);
            case 1 -> var14.add(var17.scale(-1.4 * var12)).add(var18.scale(0.35)).add(0.0, -0.95, 0.0);
            default -> var14.add(var18.scale(0.72 * var12)).add(var17.scale(-0.35)).add(0.0, 0.28 * var12, 0.0);
         };
         BlockHitResult var47 = var5.level.clip(new ClipContext(var14, var19, Block.COLLIDER, Fluid.NONE, var5.player));
         BlockHitResult var56 = var47;
         if (var4 == 0) {
            if (var47.getType() != Type.BLOCK) {
               break label320;
            }

            var56 = var47;
         }

         var19 = var56.getLocation().subtract(var19.subtract(var14).normalize().scale(0.3 * var12));
      }

      label389: {
         label390: {
            label312: {
               _w var57 = this;
               if (var4 == 0) {
                  if (this.g != null) {
                     double var82;
                     var10000 = (var82 = this.g.distanceToSqr(var19) - 400.0) == 0.0 ? 0 : (var82 < 0.0 ? -1 : 1);
                     if (var4 != 0) {
                        break label390;
                     }

                     if (var10000 <= 0) {
                        break label312;
                     }
                  }

                  this.g = var19;
                  this.M = Vec3.ZERO;
                  var57 = this;
               }

               var57.V.clear();
            }

            var10000 = var5.player.hurtTime;
            if (var4 != 0) {
               break label389;
            }

            var21 = var5.player.hurtTime;
            var10000 = var8;
         }

         if (var10000 == 0) {
            var10000 = var21;
            if (var4 != 0) {
               break label389;
            }

            if (var21 > this.h) {
               var10000 = var21;
               if (var4 != 0) {
                  break label389;
               }

               if (var21 >= 6) {
                  this.f = 1.0;
                  this.M = this.M.add(this.g.subtract(var14).normalize().scale(2.5));
               }
            }
         }

         this.h = var21;
         this.f = Math.max(0.0, this.f - var10 * 1.6);
         this.k = Math.max(0.0, this.k - var10);
         var10000 = (ek.K(var5.player) ? 1 : 0);
      }

      int var22 = var10000;
      int var23 = ek.U(var5.player);
      if (var4 == 0) {
         label288:
         if (var22 != 0) {
            _w var60 = this;
            if (var4 == 0) {
               if (this.r && var23 >= this.l) {
                  break label288;
               }

               this.k = Math.max(this.k, 1.1);
               var60 = this;
            }

            var60.e = 0.0;
         }

         this.r = (var22 != 0);
         this.l = var23;
         this.e = Math.min(1.0, this.e + var10 / 0.65);
         this.M = this.M.add(var19.subtract(this.g).scale(26.0 * var10)).scale(Math.pow(0.004, var10));
         this.g = this.g.add(this.M.scale(var10));
      }

      double var24;
      label280: {
         var24 = this.M.length();
         double var61 = var24;
         if (var4 == 0) {
            if (!(var24 > 0.6)) {
               var62 = this.n;
               break label280;
            }

            var61 = Math.atan2(-this.M.x, this.M.z);
         }

         var62 = (float)var61;
      }

      double var10002;
      double var10003;
      label274: {
         label392: {
            float var26 = var62;
            this.R = this.R + d(var26 - this.R) * (float)Math.min(1.0, var10 * 6.0);
            this.S = this.S + ((float)Math.clamp(-this.M.y * 0.35, -0.6, 0.6) - this.S) * (float)Math.min(1.0, var10 * 5.0);
            var63 = this.g;
            var10002 = Math.sin(this.X * 2.1);
            var10003 = 0.05;
            if (var4 == 0) {
               var10002 = var10002 * 0.05 * var12;
               if (var8 != 0) {
                  break label392;
               }

               var10003 = this.e;
            }

            if (var4 != 0) {
               break label274;
            }

            if (var10003 < 1.0) {
               var10003 = Math.sin(this.e * Math.PI) * 0.12 * var12;
               break label274;
            }
         }

         var10003 = 0.0;
      }

      Vec3 var27;
      label263: {
         label262: {
            label393: {
               var27 = var63.add(0.0, var10002 + var10003, 0.0);
               var64 = var5;
               if (var4 == 0) {
                  if (var5.hitResult == null) {
                     break label393;
                  }

                  var64 = var5;
               }

               if (var4 != 0) {
                  break label262;
               }

               if (var64.hitResult.getType() != Type.MISS) {
                  var64 = var5;
                  break label262;
               }
            }

            var65 = var14.add(var5.player.getViewVector(var2).scale(6.0));
            break label263;
         }

         var65 = var64.hitResult.getLocation();
      }

      Vec3 var28 = var65.subtract(var27);
      double var29 = d((float)(Math.atan2(-var28.x, var28.z) - this.R));
      double var31 = -Math.atan2(var28.y, var28.horizontalDistance());
      double var83;
      var10000 = (var83 = Math.abs(var29) - 1.6) == 0.0 ? 0 : (var83 < 0.0 ? -1 : 1);
      if (var4 == 0) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      double var10001;
      label247: {
         int var33 = var10000;
         var67 = this;
         var10001 = this.K;
         var10002 = (var33 != 0 ? Math.clamp(var29, -1.1, 1.1) : Math.sin(this.X * 0.6) * 0.35) - this.K;
         var10003 = 1.0;
         double var10004 = -4.0 * var10;
         if (var4 == 0) {
            this.K = var10001 + var10002 * (1.0 - Math.exp(var10004));
            var67 = this;
            var10001 = this.W;
            if (var33 == 0) {
               var10002 = 0.0;
               break label247;
            }

            var10002 = var31;
            var10003 = -0.6;
            var10004 = 0.6;
         }

         var10002 = Math.clamp(var10002, var10003, var10004);
      }

      double var34;
      var67.W = var10001 + (var10002 - this.W) * (1.0 - Math.exp(-4.0 * var10));
      this.d = this.d + (Math.clamp((var24 - 2.5) / 3.0, 0.0, 1.0) - this.d) * Math.min(1.0, var10 * 3.0);
      this.E = this.E + (6.5 + Math.min(var24, 2.5) * 0.6 - this.d * 3.0 - this.E) * Math.min(1.0, var10 * 2.0);
      this.O = (this.O + var10 * this.E) % (Math.PI * 2);
      var34 = Math.sin(this.O) * (1.0 - this.d * 0.75) + this.d * 0.15;
      var68 = (var5.options.getCameraType().isFirstPerson() ? 1 : 0);
      label241:
      if (var4 == 0) {
         if (var68 != 0) {
            var68 = (var1.firstPerson() ? 1 : 0);
            if (var4 != 0) {
               break label241;
            }

            if (var68 == 0) {
               var68 = 0;
               break label241;
            }
         }

         var68 = 1;
      }

      byte var36 = var68;
      int var69 = var36;
      if (var4 == 0) {
         if (var36 == 0) {
            return var9;
         }

         var69 = var8;
      }

      label232: {
         label231: {
            label394: {
               label229: {
                  label406: {
                     if (var4 == 0) {
                        if (var69 != 0) {
                           rs.u();
                        }

                        this.V.removeIf(var1x -> {
                           int var2x = __$h.e;
                           double var3x;
                           int var10000x = (var3x = this.X - var1x.birth - var1x.lifetime) == 0.0 ? 0 : (var3x < 0.0 ? -1 : 1);
                           if (var2x == 0) {
                              var10000x = var10000x > 0 ? 1 : 0;
                           }

                           return (var10000x != 0);
                        });
                        var70 = var1;
                        if (var4 != 0) {
                           break label406;
                        }

                        var69 = (var1.trail() ? 1 : 0);
                     }

                     if (var69 != 0) {
                        double var84;
                        var69 = (var84 = var10 - 0.0) == 0.0 ? 0 : (var84 < 0.0 ? -1 : 1);
                        if (var4 != 0) {
                           break label229;
                        }

                        if (var69 > 0) {
                           this.q = this.q + var10 * (15.0 + Math.min(36.0, var24 * 18.0));

                           while (this.q >= 1.0) {
                              var72 = this;
                              var10001 = this.q - 1.0;
                              if (var4 != 0) {
                                 break label231;
                              }

                              this.q = var10001;
                              Vec3 var37 = var27.add(
                                 this.D.nextGaussian() * 0.06 * var12, this.D.nextGaussian() * 0.06 * var12, this.D.nextGaussian() * 0.06 * var12
                              );
                              this.V.addLast(new _w.p(var37, this.X, 0.8 + this.D.nextDouble() * 0.8, 0.8 + this.D.nextDouble() * 0.8));

                              while (this.V.size() > 96) {
                                 var73 = this.V;
                                 if (var4 != 0) {
                                    break label394;
                                 }

                                 this.V.removeFirst();
                                 if (var4 != 0) {
                                    break;
                                 }
                              }

                              if (var4 != 0) {
                                 break;
                              }
                           }
                        }
                     }

                     var70 = var1;
                  }

                  var69 = (var70.trail() ? 1 : 0);
               }

               if (var69 != 0) {
                  break label232;
               }

               var73 = this.V;
            }

            var73.clear();
            var72 = this;
            var10001 = 0.0;
         }

         var72.q = var10001;
      }

      label191: {
         BlockHitResult var48 = var5.level.clip(new ClipContext(var27, var27.add(0.0, -4.5, 0.0), Block.COLLIDER, Fluid.ANY, var5.player));
         BlockHitResult var74 = var48;
         if (var4 == 0) {
            if (var48.getType() != Type.BLOCK) {
               var75 = null;
               break label191;
            }

            var74 = var48;
         }

         var75 = var74.getLocation().add(0.0, 0.012, 0.0);
      }

      Vec3 var38 = var75;
      double var39 = var38 == null ? 0.0 : Math.pow(Math.max(0.0, 1.0 - (var27.y - var38.y) / 4.5), 2.0) * 0.4;
      Matrix4f var41 = new Matrix4f(var3.projectionMatrix).mul(var3.viewRotationMatrix);
      Vector3f var42 = new Quaternionf(var3.orientation).transform(new Vector3f(0.0F, 1.0F, 0.0F));
      t var43 = com.larpclient.m5.n(
         var27.add(0.0, 0.32 * var12, 0.0),
         var3.pos,
         var41,
         var42,
         var5.getWindow().getGuiScaledWidth(),
         var5.getWindow().getGuiScaledHeight(),
         RenderSystem.getDevice().getDeviceInfo().isZZeroToOne()
      );
      if (var43 != null) {
         this.A = System.nanoTime();
      }

      double var76 = this.e;
      if (var4 == 0) {
         var76 = this.e < 1.0 ? (1.0 - Math.pow(1.0 - this.e, 3.0)) * Math.PI * 2.0 : 0.0;
      }

      double var44 = var76;
      Quaternionf var46 = var8 != 0 ? new Quaternionf().rotationY(-this.R) : new Quaternionf().rotationY((float)(-this.R + var44)).rotateX(this.S);
      this.p = new _w.k(
         var7,
         var1.finish(),
         var6,
         var27,
         var3.pos.subtract(var27).normalize(),
         var46,
         var12,
         this.X,
         var24,
         var34,
         this.K,
         this.W,
         Math.max(this.k, this.f),
         var1.body(),
         var1.glow(),
         var1.glowStrength(),
         var38,
         var39,
         List.copyOf(this.V),
         var43
      );
      return var9;
   }

   private static float d(float var0) {
      return (float)Math.atan2(Math.sin(var0), Math.cos(var0));
   }

   public boolean glowing() {
      int var1 = __$h.e;
      _w var10000 = this;
      if (var1 == 0) {
         if (this.p == null) {
            return false;
         }

         var10000 = this;
      }

      double var3;
      int var2 = (var3 = var10000.p.glowStrength - 0.0) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
      return (boolean)(var1 != 0 ? (var2 != 0) : var2 > 0);
   }

   public void render(sd var1, boolean var2) {
      _w.k var9 = null;
      _w.k var4 = this.p;
      int var3 = __$h.e;
      if (var4 != null) {
         int var10000;
         var10000 = (var2 ? 1 : 0);
         label42:
         if (var3 == 0) {
            if (var2 != false) {
               double var10;
               var10000 = (var10 = var4.glowStrength - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
               if (var3 != 0) {
                  break label42;
               }

               if (var10000 <= 0) {
                  return;
               }
            }

            var10000 = (var2 ? 1 : 0);
         }

         label32: {
            if (var10000 == 0) {
               var9 = var4;
               if (var3 != 0) {
                  break label32;
               }

               if (var4.shadow != null) {
                  var1.S(var4.shadow, 0.18 * var4.scale, 0.16 * var4.scale, gb.n(-16777216, var4.shadowAlpha));
               }
            }

            je.U(var1, var4, (boolean)var2);
            var9 = var4;
         }

         for (_w.p var6 : var9.sparks) {
            double var7 = Math.clamp(1.0 - (var4.time - var6.birth) / var6.lifetime, 0.0, 1.0);
            var1.b(
               var6.point.x,
               var6.point.y + 0.08 * (1.0 - var7),
               var6.point.z,
               0.035 * var4.scale * var7 * var6.scale,
               var4.time,
               gb.n(var4.glow, var7 * var7 * var4.glowStrength)
            );
            if (var3 != 0) {
               break;
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record k(
      String style,
      String finish,
      boolean realism,
      Vec3 center,
      Vec3 view,
      Quaternionf rotation,
      double scale,
      double time,
      double speed,
      double wings,
      double gazeYaw,
      double gazePitch,
      double reaction,
      int body,
      int glow,
      double glowStrength,
      Vec3 shadow,
      double shadowAlpha,
      List<_w.p> sparks,
      t label
   ) {
   }

   private record p(Vec3 point, double birth, double lifetime, double scale) {
   }
}
