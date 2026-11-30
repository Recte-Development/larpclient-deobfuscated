package com.larpclient;

import com.larpclient.loader.u0;
import com.larpclient.module.wm;
import com.larpclient.module.x9;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector2f;

public final class bi {
   private static final int y = 15728880;
   private static final float U = 0.101F;
   private static  float v;
   private static  float e;
   private static final double C = 0.4;
   private static final double M = 0.5;
   private static final int m = 26;
   private final kv W = new kv();
   private final ky h = new ky();
   private final List<s> K = new ArrayList<>();
   private final List<u0.c> t = new ArrayList<>();
   private final long Q = System.nanoTime();
   private s c;
   private s j;
   private PlayerCapeModel J;
   private int x = -1;
   private int g = -1;
   private static  String[] a;
   private static  String[] b;

   public boolean S(
      GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, float var10, List<wm.n> var11, List<gy> var12
   ) {
      com.larpclient.ky var61 = null;
      double var59 = 0;
      int var10000 = p4.J;
      Minecraft var14 = Minecraft.getInstance();
      int var13 = var10000;
      int var15 = var12.stream().mapToInt(gy::index).max().orElse(-1) + 1;
      var10000 = var4;
      if (var13 == 0) {
         if (var4 > var2) {
            if (var13 != 0) {
               return com.larpclient.DecompiledValues.bool(var5);
            }

            if (var5 > var3) {
               int var66 = (com.larpclient.DecompiledValues.integer(this.r(var14, var15)));
               if (var13 != 0) {
                  return com.larpclient.DecompiledValues.bool(var66);
               }

               if (var66 != 0) {
                  Matrix3x2fStack var16 = var1.pose();
                  ScreenRectangle var17 = new ScreenRectangle(var2, var3, var4 - var2, var5 - var3).transformAxisAligned(var16);
                  var66 = var17.width();
                  if (var13 == 0) {
                     if (var66 > 0) {
                        var66 = var17.height();
                        if (var13 != 0) {
                           return com.larpclient.DecompiledValues.bool(var66);
                        }

                        if (var66 > 0) {
                           float var18 = var16.m00();
                           double var19 = (System.nanoTime() - this.Q) / 1.0E9;
                           PlayerSkin var21 = ky.F(var14.getGameProfile().id(), this.W.r());
                           s var22 = var21.model() == PlayerModelType.SLIM ? this.j : this.c;
                           Identifier var23 = var21.body().texturePath();
                           List var24 = var11.stream().map(var0 -> t(var0, 0.5)).toList();
                           double var25 = ky.A(var24, null);
                           double var27 = 0.62;
                           Iterator var29 = var24.iterator();

                           double var10001;
                           while (true) {
                              if (var29.hasNext()) {
                                 wm.n var30 = (wm.n)var29.next();
                                 var59 = var27;
                                 var10001 = H(var30);
                                 if (var13 != 0) {
                                    break;
                                 }

                                 var27 = Math.max(var27, var10001 + 0.05);
                                 if (var13 == 0) {
                                    continue;
                                 }
                              }

                              var59 = 1.0;
                              var10001 = Math.min((var9 - 34) / (2.101 + var25 + 0.04), (var8 - 12) / (2.0 * var27));
                              break;
                           }

                           float var55 = (float)Math.max(var59, var10001);
                           float var56 = var55 * var18;
                           Vector2f var31 = var16.transformPosition(var6 + var8 / 2.0F, var7 + var9 - 26, new Vector2f());
                           float var32 = var17.left() + var17.width() / 2.0F;
                           float var33 = (var31.x - var32) / var56;
                           float var34 = (var31.y - var17.bottom()) / var56 + 0.101F;
                           qv.V(var1, var6 + var8 / 2.0F, var7 + var9 - 26, Math.min(var8 * 0.3F, var55 * 0.62F), 1.0);
                           p4.q var35 = new p4.q(var10, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var19 * 20.0));
                           var22.X(var35);
                           var22.L(0.0F, var33, var34);
                           x9 var36 = x9.T();
                           pb var37 = ky.P();
                           if (var37 != null && !x9.a$Z()) {
                              var37 = null;
                           }

                           boolean var65;
                           Identifier var10002;
                           label178: {
                              label210: {
                                 label211: {
                                    var61 = this.h;
                                    var10002 = ky.w(var21);
                                    x9 var10005 = var36;
                                    if (var13 == 0) {
                                       if (var36 == null) {
                                          break label211;
                                       }

                                       var10005 = var36;
                                    }

                                    var65 = var10005.P();
                                    if (var13 != 0) {
                                       break label178;
                                    }

                                    if (var65) {
                                       break label210;
                                    }
                                 }

                                 var65 = var24.stream().anyMatch(wm.n::hidesHead);
                                 if (var13 != 0) {
                                    break label178;
                                 }

                                 if (!var65) {
                                    var65 = false;
                                    break label178;
                                 }
                              }

                              var65 = true;
                           }

                           var22.J(var61.Q(var10002, var24, null, var65, var37, var35, this.J));
                           ArrayList var38 = new ArrayList(var12.size());
                           Iterator var39 = var12.iterator();

                           while (true) {
                              if (var39.hasNext()) {
                                 gy var40 = (gy)var39.next();
                                 wm.n var41 = t(var40.hat(), 0.4);
                                 double var42 = Math.max(0.0, var41.rise());
                                 double var44 = H(var41);
                                 double var46 = Math.min((var40.height() - 6) / (0.5 + var42 + 0.06), (var40.width() - 8) / (2.0 * Math.max(0.3, var44) + 0.04));
                                 Vector2f var48 = var16.transformPosition(
                                    var40.x() + var40.width() / 2.0F, var40.y() + var40.height() / 2.0F - var40.lift(), new Vector2f()
                                 );
                                 float var49 = (float)(var46 / var55);
                                 Matrix4f var50 = new Matrix4f()
                                    .translate((var48.x - var32) / var56 - var33, (var48.y - var17.bottom()) / var56 - var34, 0.0F)
                                    .scale(var49)
                                    .rotateX(e)
                                    .rotateY(v)
                                    .translate(0.0F, (float)((0.5 + var42) / 2.0), 0.0F);
                                 if (var13 != 0) {
                                    break;
                                 }

                                 s var51 = this.K.get(var40.index());
                                 ModelPart var60 = var51.o();
                                 boolean var62 = var41.hidesHead();
                                 if (var13 == 0) {
                                    var62 = !var62;
                                 }

                                 var60.visible = var62;
                                 var38.add(new bi.d(var50, var51, var41, this.t.get(var40.index())));
                                 if (var13 == 0) {
                                    continue;
                                 }
                              }

                              label152: {
                                 ArrayList var63 = var38;
                                 if (var13 == 0) {
                                    if (var38.isEmpty()) {
                                       var64 = null;
                                       break label152;
                                    }

                                    var63 = var38;
                                 }

                                 var64 = (var4x, var5x) -> B(var4x, var5x, var63, var23, var19);
                              }

                              var22.n(var64);
                              var1.enableScissor(var2, var3, var4, var5);

                              try {
                                 var1.skin(var22, var23, var56, 0.0F, var10, -1.0625F, var17.left(), var17.top(), var17.right(), var17.bottom());
                                 break;
                              } finally {
                                 var1.disableScissor();
                              }
                           }

                           return true;
                        }
                     }

                     var66 = 0;
                  }

                  return com.larpclient.DecompiledValues.bool(var66);
               }
            }
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private static void B(Matrix4fc var0, SubmitNodeCollector var1, List<bi.d> var2, Identifier var3, double var4) {
      int var10000 = p4.J;
      PoseStack var7 = new PoseStack();
      var7.last().pose().set(var0);
      Iterator var8 = var2.iterator();
      int var6 = var10000;

      while (var8.hasNext()) {
         bi.d var9 = (bi.d)var8.next();
         ModelPart var10 = var9.head().o();
         PoseStack var11 = new PoseStack();
         PoseStack var14 = var11;
         if (var6 == 0) {
            var11.last().mulPose(new Matrix4f(var0).mul(var9.local()));
            if (var10.visible) {
               var1.submitCustomGeometry(var11, RenderTypes.entityTranslucent(var3), (var1x, var2x) -> {
                  PoseStack var3x = new PoseStack();
                  var3x.last().set(var1x);
                  var10.render(var3x, var2x, 15728880, OverlayTexture.NO_OVERLAY);
               });
            }

            var14 = new PoseStack();
         }

         PoseStack var12 = var14;
         var12.last().pose().set(var9.local());
         var10.translateAndRotate(var12);
         ky.l var13 = new ky.l();
         ky.D(var13, var9.local(), var12.last().pose(), List.of(var9.hat()), var4, var9.wearer());
         var13.A(var1, var7, 2);
         if (var6 != 0) {
            break;
         }
      }
   }

   private static wm.n t(wm.n var0, double var1) {
      double var11 = 0;

      int var10000 = p4.J;
      wm.a var4 = var0.horns();
      int var3 = var10000;
      wm.a var9 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return var0;
         }

         var9 = new wm.a(var4.horn(), var4.fire(), var4.core(), var4.size() * var1, var4.heat(), var4.style());
      }

      wm.a var5;
      label21: {
         var5 = var9;
         wm var6 = wm.d();
         wm var10 = var6;
         if (var3 == 0) {
            if (var6 == null) {
               var11 = 0.0;
               break label21;
            }

            var10 = var6;
         }

         var11 = var10.M(var0.radius(), var5.size(), var5.heat());
      }

      double var7 = var11;
      return new wm.n(false, var0.radius(), var7, 0.0, var0.top(), var0.rim(), false, null, var5);
   }

   private static double H(wm.n var0) {
      int var10000 = p4.J;
      wm var2 = wm.d();
      int var1 = var10000;
      wm var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return var0.radius();
         }

         var3 = var2;
      }

      return var3.O(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private boolean r(Minecraft var1, int var2) {
      bi var10 = null;
      int var11 = 0;
      int var4 = bk.U;
      int var3 = p4.J;
      int var10000 = this.g;
      if (var3 == 0) {
         if (this.g != var4) {
            try {
               label83: {
                  EntityModelSet var5;
                  label84: {
                     var5 = var1.getEntityModels();
                     if (var3 == 0) {
                        if (this.x == var4) {
                           var10 = this;
                           if (var3 != 0) {
                              break label84;
                           }

                           if (this.c != null) {
                              var10 = this;
                              break label84;
                           }
                        }

                        this.K.clear();
                        this.c = new s(var5.bakeLayer(ModelLayers.PLAYER));
                        this.j = new s(var5.bakeLayer(ModelLayers.PLAYER_SLIM));
                        this.J = new PlayerCapeModel(var5.bakeLayer(ModelLayers.PLAYER_CAPE));
                        this.x = var4;
                     }

                     gw.C("Hats", "Catalog picture ready; account body and card heads, resource generation {}", var4);
                     var10 = this;
                  }

                  while (var10.K.size() < var2) {
                     var11 = (this.K.add(new s(var5.bakeLayer(ModelLayers.PLAYER))) ? 1 : 0);
                     if (var3 != 0) {
                        break label83;
                     }

                     if (var3 != 0) {
                        break;
                     }

                     var10 = this;
                  }

                  var11 = 0;
               }

               int var6 = var11;

               while (true) {
                  if (var6 < var2) {
                     var10000 = var6;
                     if (var3 != 0) {
                        break;
                     }

                     u0.c var7 = var6 < this.t.size() ? this.t.get(var6) : null;
                     u0.c var8 = ky.H(var7, var6 + 1);
                     label45:
                     if (var3 == 0) {
                        if (var6 < this.t.size()) {
                           this.t.set(var6, var8);
                           if (var3 == 0) {
                              break label45;
                           }
                        }

                        this.t.add(var8);
                     }

                     var6++;
                     if (var3 == 0) {
                        continue;
                     }
                  }

                  var10000 = 1;
                  break;
               }

               return com.larpclient.DecompiledValues.bool(var10000);
            } catch (RuntimeException var9) {
               this.c = this.j = null;
               this.J = null;
               this.K.clear();
               this.g = var4;
               gw.F(a(-8136, 21546), "Catalog picture bake failed; cards show names only until reopen or resource reload", var9);
               return false;
            }
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record d(Matrix4f local, s head, wm.n hat, u0.c wearer) {
   }
}
