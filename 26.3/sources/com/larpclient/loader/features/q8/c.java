package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.loader.fe;
import com.larpclient.module.oo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.gizmos.GizmoProperties;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.gizmos.TextGizmo.Style;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class c implements fe {
   public static  fe n;
   private static final int Y = 64;
   private static final int P = 1024;
   private static  String[] a;
   private static  String[] b;

   public void draw(com.larpclient.loader.fe.y var1) {
      Double var18 = null;
      Minecraft var3 = Minecraft.getInstance();
      int var10000 = __$h.e;
      float var4 = var3.getDeltaTracker().getGameTimeDeltaPartialTick(false);
      int var2 = var10000;

      try {
         label52: {
            Object var17 = var1.range();
            if (var2 == 0) {
               if ((Double)var17.getValue() < 0.5) {
                  var18 = 1024.0;
                  break label52;
               }

               var17 = var1.range().getValue();
            }

            var18 = (Double)var17;
         }

         double var5 = var18;
         boolean var7 = (Boolean)var1.carts().getValue();
         byte var8 = (Boolean)var1.walls().getValue();

         for (Entity var10 : h(var3.level.entitiesForRendering(), var3.player, var5, var7)) {
            int var11 = oo.t(var10, var7);
            int var12 = gb.o((Integer)var1.danger().getValue(), (Integer)var1.safe().getValue(), oo.I(var11, var4)) | 0xFF000000;
            AABB var13 = J(var10, var4).inflate(0.075);
            GizmoProperties var14 = Gizmos.cuboid(var13, GizmoStyle.stroke(var12, ((Double)var1.width().getValue()).floatValue()));
            if (var2 != 0) {
               break;
            }

            var10000 = var8;
            if (var2 == 0) {
               if (var8 != 0) {
                  var14.setAlwaysOnTop();
               }

               var10000 = (Boolean)var1.countdown().getValue();
            }

            label43: {
               if (var2 == 0) {
                  if (var10000 == 0) {
                     break label43;
                  }

                  var10000 = var11;
               }

               GizmoProperties var15 = Gizmos.billboardText(
                  oo.T(var10000, var4), new Vec3(var13.getCenter().x, var13.maxY + 0.35, var13.getCenter().z), Style.forColorAndCentered(var12).withScale(1.0F)
               );
               if (var8 != 0) {
                  var15.setAlwaysOnTop();
               }
            }

            if (var2 != 0) {
               break;
            }
         }
      } catch (RuntimeException var16) {
         gw.f("TntTimer", "Fuse overlay failed", var16);
      }
   }

   private static List<Entity> h(Iterable<Entity> var0, Entity var1, double var2, boolean var4) {
      ArrayList var12 = null;
      double var6 = var2 * var2;
      int var10000 = __$h.e;
      ArrayList var8 = new ArrayList();
      Iterator var9 = var0.iterator();
      int var5 = var10000;

      label63: {
         while (true) {
            if (var9.hasNext()) {
               Entity var10 = (Entity)var9.next();
               if (var5 != 0) {
                  break;
               }

               label69: {
                  Entity var11 = var10;
                  if (var5 == 0) {
                     if (var10 == var1) {
                        break label69;
                     }

                     var11 = var10;
                  }

                  if (var5 == 0) {
                     if (!var11.isAlive()) {
                        break label69;
                     }

                     var11 = var1;
                  }

                  if (var5 == 0) {
                     if (!(var11.distanceToSqr(var10) <= var6)) {
                        break label69;
                     }

                     var11 = var10;
                  }

                  if (var5 == 0 && oo.t(var11, var4) >= 0) {
                     var8.add(var10);
                  }
               }

               if (var5 == 0) {
                  continue;
               }
            }

            var12 = var8;
            if (var5 != 0) {
               break label63;
            }

            if (var8.size() > 1) {
               var8.sort(Comparator.comparingDouble(var1::distanceToSqr));
            }
            break;
         }

         var12 = var8;
      }

      if (var5 == 0) {
         var12 = var12.size() > 64 ? List.copyOf(var8.subList(0, 64)) : var8;
      }

      return var12;
   }

   private static Vec3 S(Entity var0, float var1) {
      return new Vec3(Mth.lerp(var1, var0.xOld, var0.getX()), Mth.lerp(var1, var0.yOld, var0.getY()), Mth.lerp(var1, var0.zOld, var0.getZ()));
   }

   private static AABB J(Entity var0, float var1) {
      return var0.getBoundingBox().move(S(var0, var1).subtract(var0.position())).inflate(0.025);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
