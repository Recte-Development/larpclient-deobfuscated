package com.larpclient;

import com.larpclient.module.od;
import com.larpclient.module.xj;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class hq {
   private static final int v = 224;
   private static final int C = 52;
   private static final int U = 36;
   private static final int R = 12;
   private static final int y = 79;
   private static  EquipmentSlot[] o;
   private static  sk X;
   private static  sk E;
   private static  sk H;
   private static double B;
   private static long Q;
   private static  Identifier V;
   private static  Identifier z;
   private static LivingEntity N;
   private static  i L;
   private static float I;
   private static long t;
   private static  String[] a;
   private static  String[] b;

   private hq() {
   }

   public static boolean u() {
      boolean var0 = mz.Y;
      if (N != null) {
         double var1;
         int var10000 = (var1 = E.r() - 0.01) == 0.0 ? 0 : (var1 < 0.0 ? -1 : 1);
         if (var0) {
            return com.larpclient.DecompiledValues.bool(var10000);
         }

         if (var10000 >= 0) {
            return false;
         }
      }

      return true;
   }

   public static void T(GuiGraphicsExtractor var0, int var1, int var2, boolean var3) {
      boolean var4 = mz.Y;
      if (var3) {
         F(var0, var1, var2);
         if (!var4) {
            return;
         }
      }

      V(var0, var1, var2);
   }

   public static void g() {
      N = null;
      X.r(1.0);
      H.r(1.0);
      B = 1.0;
      Q = 0L;
      E.r(0.0);
      L.d();
      t = 0L;
      I = 0.0F;
   }

   private static void F(GuiGraphicsExtractor var0, int var1, int var2) {
      X(var0, var1, var2, Minecraft.getInstance().player, "Sample opponent", 14.0F, 20.0F, 2.0F, 6.0);
   }

   private static void X(GuiGraphicsExtractor var0, int var1, int var2, LivingEntity var3, String var4, float var5, float var6, float var7, double var8) {
      double var10 = Math.clamp(var5 / Math.max(1.0F, var6), 0.0F, 1.0F);
      e(var0, var1, var2, var3, var4, var5, var6, var7, var8, 1.0, var10, var10, true);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void V(GuiGraphicsExtractor var0, int var1, int var2) {
      net.minecraft.world.entity.LivingEntity var29 = null;
      float var32 = 0;

      short var10000 = mz.Y;
      long var4 = q2.W();
      boolean var3 = (boolean)(var10000 != 0);
      boolean var22 = false /* VF: Semaphore variable */;

      label172: {
         short var10001;
         try {
            label181: {
               Minecraft var6;
               var22 = true;
               var6 = Minecraft.getInstance();
               var29 = N;
               label159:
               if (!var3) {
                  if (N != null) {
                     var29 = N;
                     if (var3) {
                        break label159;
                     }

                     if (N.level() != var6.level) {
                        g();
                     }
                  }

                  var29 = r2.Q();
               }

               LivingEntity var7;
               label178: {
                  var7 = var29;
                  LivingEntity var30 = var7;
                  if (!var3) {
                     if (var7 == null) {
                        break label178;
                     }

                     var30 = var7;
                  }

                  if (!var3) {
                     if (var30 == N) {
                        break label178;
                     }

                     N = var7;
                     gw.a("TargetHUD", "Target {}: {} x {} blocks, portrait scale {} before HUD transform", var7.getType(), var7.getBbWidth(), var7.getBbHeight(), o(var7.getBbWidth(), var7.getBbHeight()));
                     L.d();
                     I = ht.w(var7);
                     t = System.nanoTime();
                     var30 = var7;
                  }

                  double var8 = ht.R(var30);
                  X.r(var8);
                  H.r(var8);
                  B = var8;
                  Q = 0L;
               }

               long var24 = System.nanoTime();
               if (!var3) {
                  if (t != 0L) {
                     L.o((var24 - t) / 1.0E9);
                  }

                  t = var24;
               }

               label141: {
                  LivingEntity var31 = N;
                  if (!var3) {
                     if (N == null) {
                        var32 = 0.0F;
                        break label141;
                     }

                     var31 = N;
                  }

                  var32 = ht.w(var31);
               }

               float var10;
               label135: {
                  var10 = var32;
                  if (!var3) {
                     if (N == null) {
                        break label135;
                     }

                     L.F(I - var10, ThreadLocalRandom.current());
                  }

                  I = var10;
               }

               double var11 = E.L(var7 == null ? 0.0 : 1.0, 200);
               LivingEntity var33 = N;
               if (!var3) {
                  if (N != null && !(var11 < 0.01)) {
                     double var16;
                     double var18;
                     double var35;
                     LivingEntity var10003;
                     String var10004;
                     float var10005;
                     float var10006;
                     float var10007;
                     label129: {
                        ho.g var13 = ho.g("target");
                        double var14 = 0.92 + 0.08 * var11;
                        ho.A(var13, O(var1, var2, var13.L(), var14, new ry.h(0, 0, 224, 52)));
                        var16 = Math.clamp(var10 / Math.max(1.0F, N.getMaxHealth()), 0.0F, 1.0F);
                        var18 = X.L(var16, 220);
                        var10003 = N;
                        var10004 = s9.k(N.getUUID(), N.getName().getString());
                        var10005 = Math.max(0.0F, var10);
                        var10006 = Math.max(1.0F, N.getMaxHealth());
                        var10007 = Math.max(0.0F, N.getAbsorptionAmount());
                        Minecraft var10008 = var6;
                        if (!var3) {
                           if (var6.player == null) {
                              var35 = 0.0;
                              break label129;
                           }

                           var10008 = var6;
                        }

                        var35 = var10008.player.distanceTo(N);
                     }

                     e(var0, var1, var2, var10003, var10004, var10005, var10006, var10007, var35, var11, var18, R(var16, var18, var24), false);
                     var10000 = -14578;
                     var10001 = 2660;
                     var22 = false;
                     break label181;
                  }

                  var33 = var7;
               }

               if (var33 == null) {
                  N = null;
                  L.d();
                  var22 = false;
               } else {
                  var22 = false;
               }
               break label172;
            }
         } finally {
            if (var22) {
               q2.h("TargetHUD", var4);
            }
         }

         q2.h(a(var10000, var10001), var4);
         return;
      }

      q2.h("TargetHUD", var4);
   }

   private static double R(double var0, double var2, long var4) {
      boolean var6 = mz.Y;
      double var10000 = var0;
      if (!var6) {
         if (var0 < B) {
            H.r(Math.max(H.r(), var2));
            Q = var4 + 400000000L;
         }

         var10000 = var0;
      }

      if (!var6) {
         B = var10000;
         var10000 = var4 < Q ? H.r() : H.f(var0, 450, sk.y.t);
      }

      double var7 = var10000;
      return Math.max(var7, var2);
   }

   private static ry.h O(int var0, int var1, double var2, double var4, ry.h var6) {
      double var7 = 112.0;
      double var9 = 26.0;
      double var11 = var0 + (var7 + (var6.x() - var7) * var4) * var2;
      double var13 = var1 + (var9 + (var6.y() - var9) * var4) * var2;
      int var15 = (int)Math.floor(var11);
      int var16 = (int)Math.floor(var13);
      return new ry.h(var15, var16, (int)Math.ceil(var11 + var6.width() * var4 * var2) - var15, (int)Math.ceil(var13 + var6.height() * var4 * var2) - var16);
   }

   private static float o(float var0, float var1) {
      boolean var2 = mz.Y;
      float var10000 = var0;
      if (!var2) {
         if (Float.isFinite(var0)) {
            if (var2) {
               return var1;
            }

            if (Float.isFinite(var1)) {
               if (var2) {
                  return var0;
               }

               label26:
               if (!(var0 <= 0.0F)) {
                  var10000 = var1;
                  if (!var2) {
                     if (var1 <= 0.0F) {
                        break label26;
                     }

                     var10000 = Math.min(32.0F, 42.0F / Math.max(var0, var1));
                  }

                  return var10000;
               }
            }
         }

         var10000 = 0.0F;
      }

      return var10000;
   }

   private static void j(GuiGraphicsExtractor var0, int var1, int var2, LivingEntity var3) {
      EntityRenderState var6;
      float var7;
      label54: {
         EntityRenderState var13;
         label57: {
            boolean var10000 = mz.Y;
            EntityRenderer var5 = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(var3);
            boolean var4 = var10000;
            var6 = var5.createRenderState(var3, 1.0F);
            var7 = o(var6.boundingBoxWidth, var6.boundingBoxHeight);
            if (!var4) {
               if (var7 <= 0.0F) {
                  gw.f("TargetHUD", "Invalid portrait dimensions; using an icon until target state recovers", null);
                  p3.A(var0, "user", var1 + 10, var2 + 10, 30, -5592406);
                  return;
               }

               var13 = var6;
               if (var4) {
                  break label57;
               }

               var6.shadowPieces.clear();
               var6.outlineColor = 0;
            }

            if (!(var6 instanceof LivingEntityRenderState)) {
               break label54;
            }

            var13 = var6;
         }

         LivingEntityRenderState var8 = (LivingEntityRenderState)var13;
         var8.bodyRot = 180.0F;
         var8.yRot = 0.0F;
         var8.xRot = 0.0F;
      }

      ScreenRectangle var12 = new ScreenRectangle(var1, var2, 50, 50).transformAxisAligned(var0.pose());
      var0.enableScissor(var1, var2, var1 + 50, var2 + 50);

      try {
         var0.entity(
            var6,
            var7 * var0.pose().m00(),
            new Vector3f(0.0F, var6.boundingBoxHeight / 2.0F, 0.0F),
            new Quaternionf().rotateZ((float) Math.PI),
            new Quaternionf(),
            var12.left(),
            var12.top(),
            var12.right(),
            var12.bottom()
         );
      } finally {
         var0.disableScissor();
      }
   }

   private static List<hq.x> c(boolean var0, boolean var1) {
      boolean var2 = mz.Y;
      boolean var10000 = var1;
      if (!var2) {
         if (var1) {
            return var0 ? List.of(hq.x.W, hq.x.l, hq.x.Z) : List.of(hq.x.l, hq.x.Z, hq.x.W);
         }

         var10000 = var0;
      }

      return var10000 ? List.of(hq.x.Z, hq.x.W, hq.x.l) : List.of(hq.x.Z, hq.x.l, hq.x.W);
   }

   private static String H(float var0) {
      boolean var1 = mz.Y;
      float var10000 = var0;
      if (!var1) {
         if (var0 != Math.rint(var0)) {
            return String.format(Locale.ROOT, "%.1f", var0);
         }

         var10000 = var0;
      }

      return String.valueOf((int)var10000);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void e(
      GuiGraphicsExtractor var0,
      int var1,
      int var2,
      LivingEntity var3,
      String var4,
      float var5,
      float var6,
      float var7,
      double var8,
      double var10,
      double var12,
      double var14,
      boolean var16
   ) {
      boolean var78 = false;
      LivingEntity var81 = null;
      boolean var83 = false;
      boolean var85 = false;
      boolean var87 = false;
      Minecraft var18 = Minecraft.getInstance();
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      od var19 = rm.O(od.class);
      short var20 = 224;
      boolean var17 = com.larpclient.DecompiledValues.bool(var10000);
      byte var21 = 52;
      double var22 = 0.92 + 0.08 * var10;
      var0.pose().pushMatrix();
      var0.pose().translate(var1 + var20 / 2.0F, var2 + var21 / 2.0F).scale((float)var22).translate(-var1 - var20 / 2.0F, -var2 - var21 / 2.0F);
      boolean var47 = false /* VF: Semaphore variable */;

      try {
         label613: {
            var47 = true;
            xj var24 = xj.G();
            if (!var17) {
               if (var24 != null) {
                  var10000 = (com.larpclient.DecompiledValues.integer(var24.d()));
                  if (var17) {
                     break label613;
                  }

                  if (var10000 != 0) {
                     var10000 = (com.larpclient.DecompiledValues.integer(var18.gui.screen() instanceof p1));
                     if (var17) {
                        break label613;
                     }

                     if (var10000 == 0) {
                        var10000 = (com.larpclient.DecompiledValues.integer(bk.W()));
                        if (var17) {
                           break label613;
                        }

                        if (var10000 != 0) {
                           hm.b(var0, var1, var2, var20, var21, 10.0F, var10);
                        }
                     }
                  }
               }

               qo.g(var0, var1, var2, var20, var21, 10.0F, gb.b(-468906478, var10));
            }

            var10000 = var1 + 8;
         }

         int var26;
         label643: {
            int var25;
            label644: {
               int var27;
               int var28;
               label645: {
                  var25 = var10000;
                  var26 = var2 + 8;
                  var27 = var25 + 18;
                  var28 = var26 + 18;
                  if (!var17) {
                     if (!var16) {
                        var78 = L.O().isEmpty();
                        if (var17) {
                           break label645;
                        }

                        label575:
                        if (!var78) {
                           var0.enableScissor(var1, var2, var1 + var20, var2 + var21);
                           boolean var54 = false /* VF: Semaphore variable */;

                           try {
                              var54 = true;
                              Iterator var29 = L.O().iterator();

                              while (true) {
                                 if (var29.hasNext()) {
                                    i.n var30 = (i.n)var29.next();
                                    if (var17) {
                                       var54 = false;
                                       break label575;
                                    }

                                    double var31 = Math.clamp(var30.E / var30.F, 0.0, 1.0);
                                    double var79 = var10;
                                    double var10001 = 1.0;
                                    if (!var17) {
                                       var79 = var10 * (1.0 - var31);
                                       var10001 = var30.x ? 1.0 : 0.72;
                                    }

                                    double var33 = var79 * var10001;
                                    int var35 = Math.max(1, (int)Math.round(var30.A * (1.0 - var31 * 0.35)));
                                    int var36 = var27 + (int)Math.round(var30.Z);
                                    int var37 = var28 + (int)Math.round(var30.z);
                                    var10000 = (com.larpclient.DecompiledValues.integer(var30.x));
                                    if (!var17) {
                                       var10000 = var30.x ? mk.W : -419430401;
                                    }

                                    int var38 = var10000;
                                    qo.E(var0, var36, var37, (int)Math.ceil(var35 * 1.125), gb.b(var38, var33 * 0.22));
                                    qo.E(var0, var36, var37, Math.max(1, var35 / 2), gb.b(var38, var33));
                                    if (!var17) {
                                       continue;
                                    }

                                    var54 = false;
                                    break;
                                 }

                                 var54 = false;
                                 break;
                              }
                           } finally {
                              if (var54) {
                                 var0.disableScissor();
                              }
                           }

                           var0.disableScissor();
                        }
                     }

                     qo.g(var0, var25 - 1, var26 - 1, 38.0F, 38.0F, 3.0F, gb.b(822083583, var10));
                  }

                  var81 = var3;
                  if (var17) {
                     break label644;
                  }

                  var78 = var3 instanceof AbstractClientPlayer;
               }

               if (var78) {
                  AbstractClientPlayer var58 = (AbstractClientPlayer)var3;
                  int var60 = Math.min(140, var58.hurtTime * 16);
                  var0.pose().pushMatrix();
                  float var62 = (float)Math.sin(var58.hurtTime / 10.0 * Math.PI * 2.0) * 0.07F;
                  var0.pose().translate(var27, var28).rotate(var62).translate(-var27, -var28);
                  PlayerFaceExtractor.extractRenderState(var0, var58.getSkin(), var25, var26, 36, gb.b(-65536 | 255 - var60 << 8 | 255 - var60, var10));
                  var0.pose().popMatrix();
                  if (!var17) {
                     break label643;
                  }
               }

               var81 = var3;
            }

            if (var81 != null) {
               var0.pose().pushMatrix();
               var0.pose().translate(var25, var26).scale(0.72F).translate(-var25, -var26);

               try {
                  j(var0, var25, var26, var3);
               } finally {
                  var0.pose().popMatrix();
               }

               if (!var17) {
                  break label643;
               }
            }

            p3.A(var0, "user", var25 + 7, var26 + 7, 22, gb.b(-5592406, var10));
         }

         label559: {
            label649: {
               od var82 = var19;
               if (!var17) {
                  if (var19 == null) {
                     break label649;
                  }

                  var82 = var19;
               }

               var83 = var82.w.b("Above");
               if (var17) {
                  break label559;
               }

               if (!var83) {
                  var83 = false;
                  break label559;
               }
            }

            var83 = true;
         }

         boolean var59;
         label548: {
            label650: {
               var59 = var83;
               od var84 = var19;
               if (!var17) {
                  if (var19 == null) {
                     break label650;
                  }

                  var84 = var19;
               }

               var85 = var84.h.b("Above");
               if (var17) {
                  break label548;
               }

               if (var85) {
                  var85 = true;
                  break label548;
               }
            }

            var85 = false;
         }

         boolean var61;
         label537: {
            label651: {
               var61 = var85;
               od var86 = var19;
               if (!var17) {
                  if (var19 == null) {
                     break label651;
                  }

                  var86 = var19;
               }

               var87 = var86.I.b("Left");
               if (var17) {
                  break label537;
               }

               if (var87) {
                  var87 = true;
                  break label537;
               }
            }

            var87 = false;
         }

         boolean var63 = var87;
         int var32 = var1 + 53;
         int var64 = var1 + var20 - 9;
         int var34 = gb.b(-1, var10);
         int var65 = gb.b(-6645086, var10);
         double var66 = var26;
         Iterator var67 = c(var59, var61).iterator();

         while (true) {
            if (var67.hasNext()) {
               hq.x var39 = (hq.x)var67.next();
               if (var17) {
                  var47 = false;
                  return;
               }

               int var40 = (int)Math.round(var66);
               if (!var17) {
                  switch (var39) {
                     case Z:
                        String var41 = String.format(Locale.ROOT, var8 >= 100.0 ? "%.0fm" : "%.1fm", var8);
                        int var42 = var64 - p3.b(var41, 10.0);
                        p3.w(var0, var41, var42, var40 + 1.5, 10.0, var65);
                        p3.w(var0, p3.a(var4, Math.max(0, var42 - 6 - var32), 13.0), var32, var40, 13.0, var34);
                        if (!var17) {
                           break;
                        }
                     case W:
                        var0.blitSprite(RenderPipelines.GUI_TEXTURED, V, var32, var40 + 2, 9, 9, var34);
                        var0.blitSprite(RenderPipelines.GUI_TEXTURED, z, var32, var40 + 2, 9, 9, var34);
                        String var68 = H(var5);
                        p3.w(var0, var68, var32 + 12, var40 + 1, 12.0, var34);
                        float var89;
                        var10000 = (var89 = var7 - 0.0F) == 0.0F ? 0 : (var89 < 0.0F ? -1 : 1);
                        if (!var17) {
                           if (var10000 > 0) {
                              p3.w(var0, "+" + H(var7), var32 + 16 + p3.b(var68, 12.0), var40 + 2.5, 10.0, gb.b(-14003, var10));
                           }

                           var10000 = (com.larpclient.DecompiledValues.integer(var3 instanceof AbstractClientPlayer));
                        }

                        if (var10000 != 0) {
                           F(var0, var3, var64 - 79, var40, var63, var10);
                        }

                        if (!var17) {
                           break;
                        }
                     case l:
                        k(var0, var32, var40, var64 - var32, var12, var14, var6, var7, var10);
                  }

                  var66 += var39.c + 1.5;
               }

               if (!var17) {
                  continue;
               }

               var47 = false;
               break;
            }

            var47 = false;
            break;
         }
      } finally {
         if (var47) {
            var0.pose().popMatrix();
         }
      }

      var0.pose().popMatrix();
   }

   private static void k(GuiGraphicsExtractor var0, int var1, int var2, int var3, double var4, double var6, float var8, float var9, double var10) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      double var13 = var8 / (var8 + Math.max(0.0F, var9));
      boolean var12 = com.larpclient.DecompiledValues.bool(var10000);
      qo.g(var0, var1, var2, var3, 5.0F, 2.0F, gb.b(620756991, var10));
      int var15 = (int)Math.round(var3 * Math.clamp(var4, 0.0, 1.0) * var13);
      int var16 = (int)Math.round(var3 * Math.clamp(var6, 0.0, 1.0) * var13);
      var10000 = var16;
      if (!var12) {
         if (var16 > var15) {
            qo.g(var0, var1, var2, var16, 5.0F, 2.0F, gb.b(-1862270977, var10));
         }

         var10000 = var15;
      }

      if (!var12) {
         if (var10000 > 0) {
            bo.j(var0, var1, var2, var15, 5.0F, 2.0F, gb.b(-4776932, var10), gb.b(-42418, var10));
         }

         float var19;
         var10000 = (var19 = var9 - 0.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
      }

      if (!var12) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = Math.min(var3 - var15, Math.round(var3 * var9 / (var8 + var9)));
      }

      int var17 = var10000;
      if (var17 > 0) {
         qo.g(var0, var1 + var15, var2, var17, 5.0F, 2.0F, gb.b(-14003, var10));
      }
   }

   private static void F(GuiGraphicsExtractor var0, LivingEntity var1, int var2, int var3, boolean var4, double var5) {
      ItemStack var21 = null;
      int var8 = var2;
      boolean var7 = mz.Y;
      int var9 = 0;

      while (var9 < 2) {
         int var10001 = var9;
         if (!var7) {
            var10001 = var9 == 0 ? 1 : 0;
         }

         int var10 = (var4 ? 1 : 0) == var10001 ? 1 : 0;
         int var10000 = var10;
         if (!var7) {
            var10000 = var10 != 0 ? 4 : 0;
         }

         int var11 = var10000;
         var10000 = var10;
         if (!var7) {
            var10000 = var10 != 0 ? 6 : 4;
         }

         int var12 = var10000;
         int var13 = var11;

         while (true) {
            if (var13 < var12) {
               ItemStack var14 = var1.getItemBySlot(o[var13]);
               if (var7) {
                  break;
               }

               label168: {
                  var10000 = (com.larpclient.DecompiledValues.integer(var14.isEmpty()));
                  if (!var7) {
                     if (var10000 != 0) {
                        qo.g(var0, var8 + 3, var3 + 3, 6.0F, 6.0F, 2.0F, gb.b(486539263, var5));
                        if (!var7) {
                           break label168;
                        }
                     }

                     double var22;
                     var10000 = (var22 = var5 - 0.5) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                  }

                  label169: {
                     if (!var7) {
                        if (var10000 > 0) {
                           var0.pose().pushMatrix();
                           var0.pose().translate(var8, var3).scale(0.75F);

                           try {
                              var0.item(var14, 0, 0);
                           } finally {
                              var0.pose().popMatrix();
                           }
                        }

                        var21 = var14;
                        if (var7) {
                           break label169;
                        }

                        var10000 = (com.larpclient.DecompiledValues.integer(var14.isDamageableItem()));
                     }

                     if (var10000 == 0) {
                        break label168;
                     }

                     var21 = var14;
                  }

                  if (!var7) {
                     if (var21.getDamageValue() <= 0) {
                        break label168;
                     }

                     var21 = var14;
                  }

                  double var15 = Math.clamp((double)(var21.getMaxDamage() - var14.getDamageValue()) / Math.max(1, var14.getMaxDamage()), 0.0, 1.0);
                  qo.g(var0, var8 + 1, var3 + 12, 10.0F, 1.5F, 0.75F, gb.b(-1610612736, var5));
                  qo.g(var0, var8 + 1, var3 + 12, (float)Math.max(1.0, 10.0 * var15), 1.5F, 0.75F, gb.b(gb.o(-43434, -10755203, var15), var5));
               }

               var8 += 13;
               var13++;
               if (!var7) {
                  continue;
               }
            }

            var8 += 2;
            var9++;
            break;
         }

         if (var7) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum x {
      Z(14),
      W(14),
      l(5);

      final int c;

      x(int var3) {
         this.c = var3;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   
      x() { this(0); }
}
}
