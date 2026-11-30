package com.larpclient;

import com.larpclient.mixin.larp.cosmetic.WalkModelPartAccess;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.geom.ModelPart.Polygon;
import net.minecraft.client.model.geom.ModelPart.Vertex;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.HumanoidArm;

public final class qn {
   private static final float D = 4.0F;
   private static final float G = 6.0F;
   private final ModelPart[] B;
   private final ModelPart[] e;
   private final ModelPart[] g;
   private final ModelPart[] v;
   private final boolean[] P = new boolean[8];
   private final boolean[] V = new boolean[8];
   private boolean h;
   private static  String[] a;
   private static  String[] b;

   public qn(PlayerModel var1) {
      com.larpclient.qn.x var12 = null;
      net.minecraft.client.model.geom.ModelPart var13 = null;
      this.B = new ModelPart[]{var1.rightArm, var1.leftArm, var1.rightLeg, var1.leftLeg, var1.rightSleeve, var1.leftSleeve, var1.rightPants, var1.leftPants};
      int var10000 = mu.a.w;
      this.e = new ModelPart[4];
      this.g = new ModelPart[4];
      int var2 = var10000;
      this.v = new ModelPart[8];
      int var3 = 0;

      while (var3 < 4) {
         float var4 = var3 < 2 ? 4.0F : 6.0F;
         qn.x var5 = qn.x.of(this.B[var3]);
         if (var5 != null) {
            label46: {
               ModelPart var6 = this.B[var3 + 4];
               ModelPart var11 = var6;
               if (var2 == 0) {
                  if (!var6.getInitialPose().equals(PartPose.ZERO)) {
                     var12 = null;
                     break label46;
                  }

                  var11 = var6;
               }

               var12 = qn.x.of(var11);
            }

            label57: {
               qn.x var7 = var12;
               LinkedHashMap var8 = new LinkedHashMap();
               LinkedHashMap var9 = new LinkedHashMap();
               if (var2 == 0) {
                  if (var7 != null) {
                     this.v[var3] = new ModelPart(List.of(var7.upper(var4)), Map.of());
                     this.v[var3 + 4] = new ModelPart(var7.lower(var4), Map.of());
                     var9.put("layer", this.v[var3 + 4]);
                     this.V[var3 + 4] = true;
                  }

                  this.g[var3] = new ModelPart(var5.lower(var4), var9);
                  this.g[var3].setInitialPose(PartPose.offset(0.0F, var4, 0.0F));
                  var13 = this.g[var3];
                  if (var2 != 0) {
                     break label57;
                  }

                  var13.resetPose();
                  var8.put("joint", this.g[var3]);
               }

               if (this.v[var3] != null) {
                  var8.put("layer", this.v[var3]);
               }

               var13 = new ModelPart(List.of(var5.upper(var4)), var8);
            }

            ModelPart var10 = var13;
            var10.visible = false;
            this.e[var3] = var10;
            this.V[var3] = true;
            ((WalkModelPartAccess)this.B[var3]).larpWalkChildren().put("larp_walk_joint", var10);
         }

         var3++;
         if (var2 != 0) {
            break;
         }
      }
   }

   public static ModelPart h(int var0, boolean var1) {
      float var19 = 0;
      int var2 = mu.a.w;
      int var10000 = var0;
      if (var2 == 0) {
         var10000 = var0 < 2 ? 1 : 0;
      }

      int var3 = var10000;
      var10000 = var0;
      if (var2 == 0) {
         var10000 = (var0 & 1) == 1 ? 1 : 0;
      }

      int var4;
      label130: {
         label136: {
            var4 = var10000;
            var10000 = var3;
            if (var2 == 0) {
               if (var3 == 0) {
                  break label136;
               }

               var10000 = (var1 ? 1 : 0);
            }

            if (var2 != 0) {
               break label130;
            }

            if (var10000 != 0) {
               var10000 = 3;
               break label130;
            }
         }

         var10000 = 4;
      }

      int var5;
      label137: {
         var5 = var10000;
         var10000 = var3;
         if (var2 == 0) {
            if (var3 == 0) {
               var19 = -2.0F;
               break label137;
            }

            var10000 = var4;
         }

         if (var2 == 0) {
            if (var10000 != 0) {
               var19 = -1.0F;
               break label137;
            }

            var10000 = (var1 ? 1 : 0);
         }

         var19 = var10000 != 0 ? -2.0F : -3.0F;
      }

      float var6;
      float var7;
      float var8;
      label107: {
         var6 = var19;
         var7 = var3 != 0 ? -2.0F : 0.0F;
         var8 = var3 != 0 ? 4.0F : 6.0F;
         var10000 = var3;
         if (var2 == 0) {
            if (var3 != 0) {
               var10000 = var4;
               if (var2 == 0) {
                  var10000 = var4 != 0 ? 32 : 40;
               }
               break label107;
            }

            var10000 = var4;
         }

         if (var2 == 0) {
            var10000 = var10000 != 0 ? 16 : 0;
         }
      }

      int var9 = var10000;
      var10000 = var4;
      if (var2 == 0) {
         var10000 = var4 != 0 ? 48 : 16;
      }

      int var10;
      label100: {
         var10 = var10000;
         var10000 = var3;
         if (var2 == 0) {
            if (var3 != 0) {
               var10000 = var4;
               if (var2 == 0) {
                  var10000 = var4 != 0 ? 48 : 40;
               }
               break label100;
            }

            var10000 = var4;
         }

         if (var2 == 0) {
            var10000 = var10000 != 0 ? 0 : 0;
         }
      }

      int var11 = var10000;
      var10000 = var4;
      if (var2 == 0) {
         var10000 = var4 != 0 ? 48 : 32;
      }

      int var12 = var10000;
      MeshDefinition var13 = new MeshDefinition();
      PartDefinition var14 = var13.getRoot()
         .addOrReplaceChild("upper", CubeListBuilder.create().texOffs(var9, var10).addBox(var6, var7, -2.0F, var5, 6.0F, 4.0F), PartPose.ZERO);
      var14.addOrReplaceChild(
         "layer",
         CubeListBuilder.create().texOffs(var11, var12).addBox(var6, var7, -2.0F, var5, 6.0F, 4.0F, new CubeDeformation(0.25F)),
         PartPose.ZERO
      );
      PartDefinition var15 = var14.addOrReplaceChild(
         "joint", CubeListBuilder.create().texOffs(var9, var10 + 5).addBox(var6, -1.0F, -2.0F, var5, 7.0F, 4.0F), PartPose.offset(0.0F, var8, 0.0F)
      );
      var15.addOrReplaceChild(
         "layer",
         CubeListBuilder.create().texOffs(var11, var12 + 5).addBox(var6, -1.0F, -2.0F, var5, 7.0F, 4.0F, new CubeDeformation(0.25F)),
         PartPose.ZERO
      );
      return LayerDefinition.create(var13, 64, 64).bakeRoot().getChild("upper");
   }

   public static Cube u(List<Cube> var0) {
      int var10000 = mu.a.w;
      qn.x var2 = qn.x.of(var0);
      int var1 = var10000;
      qn.x var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.whole();
   }

   public static List<Cube> r(List<Cube> var0, boolean var1) {
      int var10000 = mu.a.w;
      qn.x var3 = qn.x.of(var0);
      int var2 = var10000;
      qn.x var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3;
      }

      return var4.lower(var1 ? 6.0F : 4.0F);
   }

   public void w() {
      int var1;
      qn var10000;
      var1 = mu.a.w;
      var10000 = this;
      label56:
      if (var1 == 0) {
         if (this.h) {
            int var2 = 0;

            while (var2 < 8) {
               var10000 = this;
               if (var1 != 0) {
                  break label56;
               }

               label49: {
                  if (var1 == 0) {
                     if (!this.V[var2]) {
                        break label49;
                     }

                     var10000 = this;
                  }

                  var10000.B[var2].skipDraw = this.P[var2];
               }

               var2++;
               if (var1 != 0) {
                  break;
               }
            }
         }

         var10000 = this;
      }

      ModelPart[] var6 = var10000.e;
      int var3 = var6.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            ModelPart var5 = var6[var4];
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               if (var5 != null) {
                  var5.visible = false;
               }

               var4++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         this.h = false;
         break;
      }
   }

   public void H(HumanoidArm var1, PoseStack var2) {
      ModelPart var3 = this.g[var1 == HumanoidArm.RIGHT ? 0 : 1];
      if (this.h && var3 != null) {
         var2.translate(0.0, 0.25, 0.0);
         rc.q(var2, Axis.XP.rotation(var3.xRot));
         var2.translate(0.0, -0.25, 0.0);
      }
   }

   public void L(float[] var1, AvatarRenderState var2) {
      int var3 = mu.a.w;
      if (var1 != null) {
         int var4 = 0;

         qn var10000;
         while (true) {
            if (var4 < 8) {
               var10000 = this;
               if (var3 != 0) {
                  break;
               }

               label60: {
                  boolean[] var6 = this.V;
                  if (var3 == 0) {
                     if (!this.V[var4]) {
                        break label60;
                     }

                     var6 = this.P;
                  }

                  var6[var4] = this.B[var4].skipDraw;
                  this.B[var4].skipDraw = true;
               }

               var4++;
               if (var3 == 0) {
                  continue;
               }
            }

            var4 = 0;

            while (var4 < 4) {
               if (var3 != 0) {
                  return;
               }

               label48: {
                  label47: {
                     ModelPart[] var7 = this.e;
                     if (var3 == 0) {
                        if (this.e[var4] == null) {
                           break label47;
                        }

                        this.e[var4].visible = true;
                        if (var3 != 0) {
                           break label48;
                        }

                        this.g[var4].xRot = var1[var4];
                        var7 = this.v;
                     }

                     if (var7[var4] != null) {
                        this.v[var4].visible = this.v[var4 + 4].visible = this.B[var4 + 4].visible;
                     }
                  }

                  var4++;
               }

               if (var3 != 0) {
                  break;
               }
            }

            var10000 = this;
            break;
         }

         var10000.h = true;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record x(
      int u, int v, float x, float y, float z, float w, float h, float d, float growX, float growY, float growZ, boolean mirror, float texW, float texH
   ) {
      static qn.x of(ModelPart var0) {
         return of(((WalkModelPartAccess)var0).larpWalkCubes());
      }

      static qn.x of(List<Cube> var0) {

      int var42 = 0;
         int var1 = mu.a.w;
         Object var10000 = var0;
         if (var1 == 0) {
            if (var0.size() != 1) {
               return null;
            }

            var10000 = var0.getFirst();
         }

         Cube var2 = (Cube)var10000;
         float var3 = var2.maxX - var2.minX;
         float var4 = var2.maxY - var2.minY;
         float var5 = var2.maxZ - var2.minZ;
         float var40 = var3;
         float var10001 = 0.0F;
         if (var1 == 0) {
            if (var3 <= 0.0F) {
               return null;
            }

            var40 = var4;
            var10001 = 0.0F;
         }

         label172: {
            if (var1 == 0) {
               if (var40 <= var10001) {
                  return null;
               }

               var40 = var5;
               if (var1 != 0) {
                  break label172;
               }

               var10001 = 0.0F;
            }

            if (var40 <= var10001) {
               return null;
            }

            var40 = Float.MAX_VALUE;
         }

         float var6 = var40;
         float var7 = -Float.MAX_VALUE;
         float var8 = Float.MAX_VALUE;
         float var9 = -Float.MAX_VALUE;
         float var10 = Float.MAX_VALUE;
         float var11 = -Float.MAX_VALUE;
         float var12 = Float.MAX_VALUE;
         float var13 = Float.MAX_VALUE;
         Polygon[] var14 = var2.polygons;
         int var15 = var14.length;
         int var16 = 0;

         while (var16 < var15) {
            Polygon var17 = var14[var16];
            Vertex[] var18 = var17.vertices();
            int var19 = var18.length;
            int var20 = 0;

            while (true) {
               if (var20 < var19) {
                  Vertex var21 = var18[var20];
                  var6 = Math.min(var6, var21.x());
                  var7 = Math.max(var7, var21.x());
                  var8 = Math.min(var8, var21.y());
                  var9 = Math.max(var9, var21.y());
                  var10 = Math.min(var10, var21.z());
                  var11 = Math.max(var11, var21.z());
                  var12 = Math.min(var12, var21.u());
                  var13 = Math.min(var13, var21.v());
                  if (var1 != 0) {
                     break;
                  }

                  var20++;
                  if (var1 == 0) {
                     continue;
                  }
               }

               var16++;
               break;
            }

            if (var1 != 0) {
               break;
            }
         }

         float var32 = 0.0F;
         float var33 = 0.0F;
         Boolean var34 = null;
         Polygon[] var35 = var2.polygons;
         int var36 = var35.length;
         int var37 = 0;

         label131:
         while (true) {
            if (var37 < var36) {
               Polygon var38 = var35[var37];
               Vertex[] var39 = var38.vertices();
               if (var1 != 0) {
                  return null;
               }

               float var22 = Float.MAX_VALUE;
               float var23 = -Float.MAX_VALUE;
               float var24 = Float.MAX_VALUE;
               float var25 = -Float.MAX_VALUE;
               int var26 = 1;
               int var27 = 1;

               for (Vertex var31 : var39) {
                  var40 = var22;
                  if (var1 != 0) {
                     break label131;
                  }

                  var22 = Math.min(var22, var31.u());
                  var23 = Math.max(var23, var31.u());
                  var24 = Math.min(var24, var31.v());
                  var25 = Math.max(var25, var31.v());
                  double var47;
                  int var45 = (var47 = Math.abs(var31.y() - var8) - 1.0E-4) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
                  if (var1 == 0) {
                     var45 = var45 < 0 ? 1 : 0;
                  }

                  var26 &= var45;
                  double var48;
                  int var46 = (var48 = Math.abs(var31.x() - var39[0].x()) - 1.0E-4) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
                  if (var1 == 0) {
                     var46 = var46 < 0 ? 1 : 0;
                  }

                  var27 &= var46;
                  if (var1 != 0) {
                     break;
                  }
               }

               var42 = var26;
               label115:
               if (var1 == 0) {
                  if (var26 != 0) {
                     float var49;
                     var42 = (var49 = var23 - var22) == 0.0F ? 0 : (var49 < 0.0F ? -1 : 1);
                     if (var1 != 0) {
                        break label115;
                     }

                     if (var42 > 0) {
                        float var50;
                        var42 = (var50 = var25 - var24) == 0.0F ? 0 : (var50 < 0.0F ? -1 : 1);
                        if (var1 != 0) {
                           break label115;
                        }

                        if (var42 > 0) {
                           var32 = var3 / (var23 - var22);
                           var33 = var5 / (var25 - var24);
                        }
                     }
                  }

                  var42 = var27;
               }

               label179: {
                  label180: {
                     if (var1 == 0) {
                        if (var42 == 0) {
                           break label179;
                        }

                        var40 = var22 - var12;
                        if (var1 != 0) {
                           break label180;
                        }

                        double var51;
                        var42 = (var51 = Math.abs(var40) - 1.0E-5) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
                     }

                     if (var42 >= 0) {
                        break label179;
                     }

                     var40 = Math.abs(var39[0].x() - var7);
                  }

                  double var52;
                  int var44 = (var52 = var40 - 1.0E-4) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1);
                  if (var1 == 0) {
                     var44 = var44 < 0 ? 1 : 0;
                  }

                  var34 = Boolean.valueOf((boolean)(var44 != 0));
               }

               var37++;
               if (var1 == 0) {
                  continue;
               }
            }

            var40 = var32;
            break;
         }

         if (var1 == 0) {
            if (var40 <= 0.0F) {
               return null;
            }

            var40 = var33;
         }

         return !(var40 <= 0.0F) && var34 != null
            ? new qn.x(
               Math.round(var12 * var32),
               Math.round(var13 * var33),
               var2.minX,
               var2.minY,
               var2.minZ,
               var3,
               var4,
               var5,
               (var7 - var6 - var3) / 2.0F,
               (var9 - var8 - var4) / 2.0F,
               (var11 - var10 - var5) / 2.0F,
               var34,
               Math.round(var32),
               Math.round(var33)
            )
            : null;
      }

      Cube whole() {
         return this.cube(this.y, this.h, 0);
      }

      Cube upper(float var1) {
         return this.cube(this.y, var1 - this.y, 0);
      }

      List<Cube> lower(float var1) {
         float var2 = var1 - 1.0F;
         EnumSet var3 = EnumSet.of(Direction.UP);
         return List.of(
            this.cube(var2 - var1, this.y + this.h - var2, Math.round(var2 - this.y), EnumSet.complementOf(var3)),
            this.cube(var2 - var1, this.y + this.h - var2, 0, var3)
         );
      }

      private Cube cube(float var1, float var2, int var3) {
         return this.cube(var1, var2, var3, EnumSet.allOf(Direction.class));
      }

      private Cube cube(float var1, float var2, int var3, EnumSet<Direction> var4) {
         return new Cube(
            this.u, this.v + var3, this.x, var1, this.z, this.w, var2, this.d, this.growX, this.growY, this.growZ, this.mirror, this.texW, this.texH, var4
         );
      }
   }
}
