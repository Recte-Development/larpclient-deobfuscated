package com.larpclient;

import com.larpclient.mixin.WorldBobInvoker;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.gizmos.GizmoProperties;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.gizmos.TextGizmo.Style;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class q6 {
   private final com.larpclient.module.i s = new com.larpclient.module.i(
      "Color", "Theme follows your live accent colors", "Theme", "Theme", "Category", "Custom", "Distance", "Health", "Rainbow"
   );
   private final com.larpclient.module.f Z;
   private final com.larpclient.module.z A;
   private final com.larpclient.module.z z;
   private final com.larpclient.module.q b;
   private static  String[] a;
   private static  String[] c;

   public q6(Consumer<com.larpclient.module.p<?>> var1) {
      this(var1, true);
   }

   public q6(Consumer<com.larpclient.module.p<?>> var1, boolean var2) {
      int var10000 = gw.v;
      this.Z = new com.larpclient.module.f("Custom Color", "Color used by Custom mode", -4291585);
      int var3 = var10000;
      this.A = new com.larpclient.module.z("Line Width", "Outline width in pixels", 1.5, 0.5, 4.0, 0.25);
      this.z = new com.larpclient.module.z("Fill Opacity", "Soft fill for Filled mode", 0.12, 0.0, 0.5, 0.02);
      this.b = new com.larpclient.module.q("Through Walls", "Show boxes and lines behind solid blocks; silhouettes always show through", true);
      this.Z.N(() -> this.s.b("Custom"));
      Iterator var4 = List.of(this.s, this.Z, this.A, this.b).iterator();

      while (true) {
         if (var4.hasNext()) {
            com.larpclient.module.p var5 = (com.larpclient.module.p)var4.next();
            if (var3 != 0) {
               break;
            }

            var1.accept(var5);
            if (var3 == 0) {
               continue;
            }
         }

         if (var2) {
            var1.accept(this.z);
         }
         break;
      }
   }

   public void k(BooleanSupplier var1, BooleanSupplier var2, BooleanSupplier var3, BooleanSupplier var4) {
      this.s.N(var1);
      this.Z.N(() -> {
         int var2x = gw.v;
         boolean var10000 = var1.getAsBoolean();
         if (var2x == 0) {
            if (!var10000) {
               return false;
            }

            var10000 = this.s.b("Custom");
         }

         return var2x != 0 ? var10000 : var10000;
      });
      this.A.N(var2);
      this.b.N(var3);
      this.z.N(var4);
   }

   public List<com.larpclient.module.p<?>> l() {
      return List.of(this.s, this.Z);
   }

   public List<com.larpclient.module.p<?>> f() {
      return List.of(this.A, this.b);
   }

   public List<com.larpclient.module.p<?>> P() {
      return List.of(this.z);
   }

   public boolean E() {
      return this.b.getValue();
   }

   public double J() {
      return this.z.getValue();
   }

   public float V() {
      return this.A.getValue().floatValue();
   }

   public int l(int var1, double var2, double var4, double var6, int var8) {

      int var9;
      int var13;
      var13 = gw.v;
      String var11 = this.s.getValue();
      var9 = var13;
      byte var12 = -1;
      var13 = var11.hashCode();
      label63:
      if (var9 == 0) {
         switch (var13) {
            case 115155230:
               var13 = (var11.equals("Category") ? 1 : 0);
               if (var9 != 0) {
                  break label63;
               }

               if (var13 == 0) {
                  break;
               }

               var12 = 0;
               if (var9 == 0) {
                  break;
               }
            case 2029746065:
               var13 = (var11.equals("Custom") ? 1 : 0);
               if (var9 != 0) {
                  break label63;
               }

               if (var13 == 0) {
                  break;
               }

               var12 = 1;
               if (var9 == 0) {
                  break;
               }
            case 353103893:
               var13 = (var11.equals("Distance") ? 1 : 0);
               if (var9 != 0) {
                  break label63;
               }

               if (var13 == 0) {
                  break;
               }

               var12 = 2;
               if (var9 == 0) {
                  break;
               }
            case -2137395588:
               var13 = (var11.equals("Health") ? 1 : 0);
               if (var9 != 0) {
                  break label63;
               }

               if (var13 == 0) {
                  break;
               }

               var12 = 3;
               if (var9 == 0) {
                  break;
               }
            case -1656737386:
               var13 = (var11.equals("Rainbow") ? 1 : 0);
               if (var9 != 0) {
                  break label63;
               }

               if (var13 != 0) {
                  var12 = 4;
               }
         }

         var13 = var12;
      }

      if (var9 == 0) {
         switch (var13) {
            case 0:
               var13 = var1;
               break;
            case 1:
               var13 = this.Z.getValue();
               break;
            case 2:
               var13 = mk.J(Math.clamp(var2 / var4, 0.0, 1.0));
               break;
            case 3:
               var13 = gb.o(-1017711, -7347266, var6);
               break;
            case 4:
               var13 = gb.C((float)(System.currentTimeMillis() % 6000L) / 6000.0F + var8 * 0.037F, 0.45F, 1.0F);
               break;
            default:
               var13 = mk.J(0.25);
         }
      }

      int var10 = var13;
      return gb.b(var10, o(var2, var4));
   }

   public static double o(double var0, double var2) {
      int var4 = gw.v;
      double var10000 = var2;
      if (var4 == 0) {
         label20:
         if (!(var2 <= 0.0)) {
            var10000 = var0;
            if (var4 == 0) {
               if (var0 >= var2) {
                  break label20;
               }

               var10000 = Math.clamp((var0 / var2 - 0.65) / 0.35, 0.0, 1.0);
            }

            double var5 = var10000;
            return 1.0 - var5 * var5 * (3.0 - 2.0 * var5);
         }

         var10000 = 0.0;
      }

      return var10000;
   }

   public static List<Entity> g(Iterable<Entity> var0, Entity var1, double var2, int var4, Predicate<Entity> var5) {
      double var7 = var2 * var2;
      int var6 = gw.v;
      ArrayList var9 = new ArrayList();
      Iterator var10 = var0.iterator();

      List var13;
      label63: {
         while (true) {
            if (var10.hasNext()) {
               Entity var11 = (Entity)var10.next();
               if (var6 != 0) {
                  break;
               }

               label69: {
                  Entity var10000 = var11;
                  if (var6 == 0) {
                     if (var11 == var1) {
                        break label69;
                     }

                     var10000 = var11;
                  }

                  if (var6 == 0) {
                     if (!var10000.isAlive()) {
                        break label69;
                     }

                     var10000 = var1;
                  }

                  double var14;
                  int var12 = (var14 = var10000.distanceToSqr(var11) - var7) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                  if (var6 == 0) {
                     if (var12 > 0) {
                        break label69;
                     }

                     var12 = (var5.test(var11) ? 1 : 0);
                  }

                  if (var6 == 0 && var12 != 0) {
                     var9.add(var11);
                  }
               }

               if (var6 == 0) {
                  continue;
               }
            }

            var13 = var9;
            if (var6 != 0) {
               break label63;
            }

            if (var9.size() > 1) {
               var9.sort(Comparator.comparingDouble(var1::distanceToSqr));
            }
            break;
         }

         var13 = var9;
      }

      if (var6 == 0) {
         var13 = var13.size() > var4 ? List.copyOf(var9.subList(0, Math.max(0, var4))) : var9;
      }

      return var13;
   }

   public static Matrix4f D(Matrix4f var0) {
      int var1;
      Minecraft var2;
      GameRenderState var3;
      CameraRenderState var4;
      label67: {
         var2 = Minecraft.getInstance();
         var3 = var2.gameRenderer.gameRenderState();
         var4 = var3.levelRenderState.cameraRenderState;
         var1 = gw.v;
         CameraRenderState var10000 = var4;
         if (var1 == 0) {
            if (var4 == null) {
               return var2.gameRenderer.mainCamera().getViewRotationProjectionMatrix(var0);
            }

            var10000 = var4;
         }

         if (var1 != 0) {
            return var10000.projectionMatrix;
         }

         if (var10000.projectionMatrix != null) {
            if (var1 != 0) {
               break label67;
            }

            if (var4.viewRotationMatrix != null) {
               var0.set(var4.projectionMatrix);
               break label67;
            }
         }

         return var2.gameRenderer.mainCamera().getViewRotationProjectionMatrix(var0);
      }

      try {
         WorldBobInvoker var5 = (WorldBobInvoker)var2.gameRenderer;
         PoseStack var6 = new PoseStack();
         if (var1 == 0) {
            var5.larpBobHurt(var4, var6);
            if (var3.optionsRenderState.bobView) {
               var5.larpBobView(var4, var6);
            }

            var0.mul(var6.last().pose());
         }

         LocalPlayer var7 = var2.player;
         if (var7 != null) {
            float var8 = var2.getDeltaTracker().getGameTimeDeltaPartialTick(false);
            float var9 = var3.optionsRenderState.screenEffectScale;
            float var10 = Mth.lerp(var8, var7.oPortalEffectIntensity, var7.portalEffectIntensity);
            float var11 = var7.getEffectBlendFactor(MobEffects.NAUSEA, var8);
            float var12 = Math.max(var10, var11) * var9 * var9;
            float var19 = var12;
            if (var1 == 0) {
               if (!(var12 > 0.0F)) {
                  return var0.mul(var4.viewRotationMatrix);
               }

               var19 = 5.0F / (var12 * var12 + 5.0F) - var12 * 0.04F;
            }

            float var13 = var19;
            var13 *= var13;
            Vector3f var14 = new Vector3f(0.0F, Mth.SQRT_OF_TWO / 2.0F, Mth.SQRT_OF_TWO / 2.0F);
            float var15 = var7.getSpinningEffectAngle(var8) * (float) (Math.PI / 180.0);
            var0.rotate(var15, var14).scale(1.0F / var13, 1.0F, 1.0F).rotate(-var15, var14);
         }
      } catch (RuntimeException var16) {
         gw.f("ESP", "Live world projection fell back to the unbobbed camera", var16);
         var0.set(var4.projectionMatrix);
      }

      return var0.mul(var4.viewRotationMatrix);
   }

   public static Vec3 B(Entity var0, float var1) {
      return new Vec3(Mth.lerp(var1, var0.xOld, var0.getX()), Mth.lerp(var1, var0.yOld, var0.getY()), Mth.lerp(var1, var0.zOld, var0.getZ()));
   }

   public static AABB S(Entity var0, float var1) {
      return var0.getBoundingBox().move(B(var0, var1).subtract(var0.position())).inflate(0.025);
   }

   private void k(GizmoProperties var1) {
      if (this.b.getValue()) {
         var1.setAlwaysOnTop();
      }
   }

   public void B(Vec3 var1, Vec3 var2, int var3) {
      this.k(Gizmos.line(var1, var2, var3, this.V()));
   }

   public void m(AABB var1, String var2, int var3) {
      q6 var17 = null;
      int var4;
      String var16;
      label131: {
         var4 = gw.v;
         int var10000 = var3;
         if (var4 == 0) {
            if (var3 >>> 24 == 0) {
               return;
            }

            var16 = var2;
            if (var4 != 0) {
               break label131;
            }

            var10000 = (var2.equals("Corners") ? 1 : 0);
         }

         if (var10000 != 0) {
            double var5 = var1.getXsize() * 0.25;
            double var7 = var1.getYsize() * 0.18;
            double var9 = var1.getZsize() * 0.25;
            int var11 = 0;

            while (var11 < 2) {
               if (var4 != 0) {
                  return;
               }

               int var12 = 0;

               while (true) {
                  if (var12 < 2) {
                     if (var4 != 0) {
                        break;
                     }

                     int var13 = 0;

                     label103: {
                        while (var13 < 2) {
                           if (var4 != 0) {
                              break label103;
                           }

                           Vec3 var14;
                           double var19;
                           Vec3 var10001;
                           Vec3 var10002;
                           double var10003;
                           label99: {
                              var14 = new Vec3(var11 == 0 ? var1.minX : var1.maxX, var12 == 0 ? var1.minY : var1.maxY, var13 == 0 ? var1.minZ : var1.maxZ);
                              var17 = this;
                              var10001 = var14;
                              var10002 = var14;
                              var10003 = var11 == 0 ? var5 : -var5;
                              var19 = 0.0;
                              if (var4 == 0) {
                                 this.B(var14, var14.add(var10003, 0.0, 0.0), var3);
                                 var17 = this;
                                 var10001 = var14;
                                 var10002 = var14;
                                 var10003 = 0.0;
                                 if (var12 == 0) {
                                    var19 = var7;
                                    break label99;
                                 }

                                 var19 = var7;
                              }

                              var19 = -var19;
                           }

                           double var20;
                           label93: {
                              var20 = 0.0;
                              if (var4 == 0) {
                                 var17.B(var10001, var10002.add(var10003, var19, 0.0), var3);
                                 var17 = this;
                                 var10001 = var14;
                                 var10002 = var14;
                                 var10003 = 0.0;
                                 var19 = 0.0;
                                 if (var13 == 0) {
                                    var20 = var9;
                                    break label93;
                                 }

                                 var20 = var9;
                              }

                              var20 = -var20;
                           }

                           var17.B(var10001, var10002.add(var10003, var19, var20), var3);
                           var13++;
                           if (var4 != 0) {
                              break;
                           }
                        }

                        var12++;
                     }

                     if (var4 == 0) {
                        continue;
                     }
                  }

                  var11++;
                  break;
               }

               if (var4 != 0) {
                  break;
               }
            }

            if (var4 == 0) {
               return;
            }
         }

         var16 = var2;
      }

      byte var18 = (byte)(var16.equals("Filled") ? 1 : 0);
      if (var4 == 0) {
         var18 = (byte)(var18 != 0 ? gb.b(var3, this.z.getValue()) : 0);
      }

      byte var15 = var18;
      this.k(Gizmos.cuboid(var1, GizmoStyle.strokeAndFill(var3, this.V(), var15)));
   }

   public void m(AABB var1, double var2, int var4) {
      Vec3 var5 = new Vec3(var1.minX - 0.08, var1.minY, var1.minZ);
      this.k(Gizmos.line(var5, var5.add(0.0, var1.getYsize(), 0.0), gb.b(mk.j, (var4 >>> 24) / 255.0), this.V() + 1.0F));
      int var6 = gb.o(-1017711, -7347266, var2);
      this.B(var5, var5.add(0.0, var1.getYsize() * Math.clamp(var2, 0.0, 1.0), 0.0), gb.n(var6, (var4 >>> 24) / 255.0));
   }

   public void L(Vec3 var1, String var2, int var3) {
      this.k(Gizmos.billboardText(var2, var1, Style.forColorAndCentered(var3).withScale(0.7F)));
   }

   public static double d(LivingEntity var0) {
      return ht.R(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
