package com.larpclient.loader.features.q8;

import com.larpclient.af;
import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.pf;
import com.larpclient.q6;
import com.larpclient.qo;
import com.larpclient.m5.t;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class mk implements com.larpclient.loader.r {
   private static final int V = 64;
   private static final int n = -1;
   private static final int J = 14211288;
   private static final int z = 1073741824;
   private static final int D = 5;
   public static final double k = 64.0;
   private static final float L = 2.0F;
   private static  String[] a;
   private static  String[] b;

   public static double V(double var0) {
      int var2 = __$h.e;
      double var10000 = var0;
      if (var2 == 0) {
         var10000 = var0 > 64.0 ? 64.0 / var0 : 1.0;
      }

      return var10000;
   }

   public static float v(List<float[]> var0, float var1, float var2, float var3, float var4) {
      float var11 = 0;
      float var12 = 0;
      float var6 = var2;
      int var5 = __$h.e;
      boolean var7 = true;

      label75:
      while (true) {
         if (var7) {
            if (var5 != 0) {
               break;
            }

            var7 = false;

            for (float[] var9 : var0) {
               if (var5 != 0) {
                  continue label75;
               }

               int var13;
               label67: {
                  label81: {
                     label82: {
                        float var14;
                        label83: {
                           float var10000 = var1 - var3;
                           float[] var10001 = var9;
                           if (var5 == 0) {
                              if (!(var10000 < var9[2])) {
                                 break label81;
                              }

                              var11 = var1;
                              var14 = var3;
                              if (var5 != 0) {
                                 break label83;
                              }

                              var10000 = var1 + var3;
                              var10001 = var9;
                           }

                           if (!(var10000 > var10001[0])) {
                              break label81;
                           }

                           var12 = var6;
                           if (var5 != 0) {
                              break label82;
                           }

                           var11 = var6 - var4;
                           var14 = var9[3];
                        }

                        if (!(var11 < var14)) {
                           break label81;
                        }

                        var12 = var6 + var4;
                     }

                     float var15;
                     var13 = (var15 = var12 - var9[1]) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
                     if (var5 != 0) {
                        break label67;
                     }

                     if (var13 > 0) {
                        var13 = 1;
                        break label67;
                     }
                  }

                  var13 = 0;
               }

               int var10 = var13;
               if (var5 == 0) {
                  if (var10 == 0) {
                     continue;
                  }

                  var6 = var9[1] - var4 - 2.0F;
                  var7 = true;
               }

               if (var5 != 0) {
                  break;
               }
            }

            if (var5 == 0) {
               continue;
            }
         }

         var0.add(new float[]{var1 - var3, var6 - var4, var1 + var3, var6 + var4});
         break;
      }

      return var6;
   }

   public static double V(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static List<af> b(com.larpclient.loader.r.y var0, Vec3 var1) {
      int var10000 = __$h.e;
      String var3 = var0.dimension();
      int var2 = var10000;
      ArrayList var4 = new ArrayList();
      Iterator var5 = var0.waypoints().iterator();

      while (true) {
         if (var5.hasNext()) {
            af var6 = (af)var5.next();
            if (var2 != 0) {
               break;
            }

            label49: {
               af var7 = var6;
               if (var2 == 0) {
                  if (!var6.visible()) {
                     break label49;
                  }

                  var7 = var6;
               }

               if (var2 == 0 && var7.dimension().equals(var3)) {
                  var4.add(var6);
               }
            }

            if (var2 == 0) {
               continue;
            }
         }

         if (var2 != 0) {
            return var4;
         }

         var4.sort(Comparator.comparingDouble(var1x -> var1.distanceToSqr(var1x.x() + 0.5, var1x.y() + 0.5, var1x.z() + 0.5)));
         break;
      }

      return var4.size() > 64 ? var4.subList(0, 64) : var4;
   }

   private static Vec3 B(Vec3 var0, double var1, double var3, double var5, double var7) {
      return new Vec3(V(var0.x, var1, var7), V(var0.y, var3, var7), V(var0.z, var5, var7));
   }

   public void drawWorld(com.larpclient.loader.r.y var1) {
      int var2 = __$h.e;

      try {
         Minecraft var3 = Minecraft.getInstance();
         Camera var4 = var3.gameRenderer.mainCamera();
         Vec3 var5 = var4.position();
         Vector3f var6 = new Vector3f(0.0F, 0.0F, -1.0F).rotate(var4.rotation());
         Vec3 var7 = var5.add(var6.x * 0.5, var6.y * 0.5, var6.z * 0.5);
         int var8 = var3.level.getMinY();
         int var9 = var3.level.getMaxY() + 1;
         byte var10 = (byte)(var1.beams() ? 1 : 0);
         byte var11 = (byte)(var1.tracers() ? 1 : 0);

         for (af var13 : b(var1, var5)) {
            if (var2 != 0) {
               break;
            }

            double var14;
            double var16;
            double var18;
            double var20;
            int var10000;
            var14 = var13.x() + 0.5;
            var16 = var13.y() + 0.5;
            var18 = var13.z() + 0.5;
            var20 = Math.sqrt(var5.distanceToSqr(var14, var16, var18));
            int var22 = gb.n(var13.color(), Math.clamp((var20 - 1.0) / 6.0, 0.0, 1.0) * 0.85);
            var10000 = var10;
            label36:
            if (var2 == 0) {
               if (var10 != 0) {
                  double var23 = V(Math.hypot(var14 - var5.x, var18 - var5.z));
                  Gizmos.line(B(var5, var14, var8, var18, var23), B(var5, var14, var9, var18, var23), var22, 2.5F).setAlwaysOnTop();
                  double var27;
                  var10000 = (var27 = var20 - 64.0) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
                  if (var2 != 0) {
                     break label36;
                  }

                  if (var10000 <= 0) {
                     Gizmos.cuboid(
                           new AABB(var13.x(), var13.y(), var13.z(), var13.x() + 1, var13.y() + 1, var13.z() + 1),
                           GizmoStyle.strokeAndFill(var22, 1.5F, gb.n(var13.color(), 0.12))
                        )
                        .setAlwaysOnTop();
                  }
               }

               var10000 = var11;
            }

            if (var10000 != 0) {
               double var26 = V(var20);
               Gizmos.line(var7, B(var5, var14, var16, var18, var26), gb.n(var13.color(), 0.7), 1.5F).setAlwaysOnTop();
            }

            if (var2 != 0) {
               break;
            }
         }
      } catch (RuntimeException var25) {
         gw.f("Waypoints", "World markers failed", var25);
      }
   }

   public void drawLabels(com.larpclient.loader.r.y var1, GuiGraphicsExtractor var2) {
      int var3 = __$h.e;

      try {
         Minecraft var4 = Minecraft.getInstance();
         Camera var5 = var4.gameRenderer.mainCamera();
         Vec3 var6 = var5.position();
         Matrix4f var7 = q6.D(new Matrix4f());
         Vector3f var8 = var5.rotation().transform(new Vector3f(0.0F, 0.025F, 0.0F));
         int var9 = var4.getWindow().getGuiScaledWidth();
         int var10 = var4.getWindow().getGuiScaledHeight();
         boolean var11 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
         ArrayList var12 = new ArrayList();

         for (af var14 : b(var1, var6)) {
            if (var3 != 0) {
               break;
            }

            double var15 = var14.x() + 0.5;
            double var17 = var14.y() + 1.5;
            double var19 = var14.z() + 0.5;
            double var21 = Math.sqrt(var6.distanceToSqr(var15, var17, var19));
            double var23 = V(var21);
            t var25 = com.larpclient.m5.n(B(var6, var15, var17, var19, var23), var6, var7, var8, var9, var10, var11);
            if (var25 != null) {
               r(var1, var2, var14, var25, var21, var12);
            }

            if (var3 != 0) {
               break;
            }
         }
      } catch (RuntimeException var26) {
         gw.f("Waypoints", "Labels failed", var26);
      }
   }

   private static float U(float var0) {
      double var1 = Minecraft.getInstance().getWindow().getGuiScale();
      return (float)(Math.round(var0 * var1) / var1);
   }

   private static void r(com.larpclient.loader.r.y var0, GuiGraphicsExtractor var1, af var2, t var3, double var4, List<float[]> var6) {
      Minecraft var8 = Minecraft.getInstance();
      int var10000 = __$h.e;
      MutableComponent var9 = Component.literal(var2.name());
      int var7 = var10000;
      var10000 = (var0.distance() ? 1 : 0);
      if (var7 == 0) {
         if (var10000 != 0) {
            var9.append(Component.literal(" " + pf.n(var4)).withColor(14211288));
         }

         var10000 = var8.font.width(var9);
      }

      int var10 = var10000;
      float var11 = var0.labelScale();
      float var12 = (var10 + 2) * var11 / 2.0F;
      float var13 = 5.5F * var11;
      float var14 = var0.beams() ? var3.x() + 5.0F + var12 : var3.x();
      float var15 = v(var6, var14, var3.y(), var12, var13);
      var1.pose().pushMatrix();

      try {
         var1.pose().translate(U(var14 - var12), U(var15 - var13)).scale(var11);
         qo.M(var1, 0, 0, var10 + 2, 11, 1073741824);
         var1.text(var8.font, var9, 1, 1, -1, true);
      } finally {
         var1.pose().popMatrix();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
