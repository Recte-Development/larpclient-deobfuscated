package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.mixin.larp.cosmetic.WalkModelPartAccess;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Avatar;

public final class x {
   public static final int TR = 0;
   public static final int e = 1;
   public static final int l = 2;
   public static final int TB = 3;
   public static final double o = 0.5;
   public static final double h = 2.5;
   public static final int Y = 0;
   public static final int D = 1;
   public static final int B = 2;
   public static final int X = 3;
   public static final int Th = 4;
   public static final int C = 5;
   static final String q = "larp_boobs";
   static final String Q = "larp_butt";
   static final int u = 2;
   static final float d = -2.0F;
   static final float O = 5.0F;
   static final int K = 4;
   static final float i = 1.7F;
   static float g;
   static final float U = 0.12F;
   static final float S = 0.06F;
   static final float s = 0.25F;
   static final float E = 1.0F;
   static final int R = 20;
   static final int L = 36;
   static final int a = 24;
   private static  Set<Direction> Tz;
   private static  Set<Direction> Tw;
   static final float J = 11.5F;
   static final float Tl = 2.0F;
   static int[][] j;
   static final int N = 8;
   static float n;
   static final float G = 0.45F;
   static final float y = 0.25F;
   static final float T9 = 0.35F;
   static x.l v;
   static x.l b;
   static x.l c;
   static x.l TQ;
   private static  x W;
   private static  float[] V;
   static Function<ModelPart, Map<String, ModelPart>> r;
   private final ModelPart Ty;
   private final ModelPart f;
   private final ModelPart TE;
   private final ModelPart k;
   private final ModelPart T;
   private final ModelPart[] w;
   private final float[] A;
   private final int[] I;
   private final float m;
   private final boolean t;
   private final ModelPart[] x;
   private final List<ModelPart> M = new ArrayList<>();
   private final x.l[] z;
   private ModelPart p;
   private ModelPart[] Z = new ModelPart[0];
   private float F = -1.0F;
   private x.h H;
   Object P;
   private static  String[] ab;
   private static  String[] bb;

   private x() {
      this.Ty = this.f = this.TE = this.k = this.T = null;
      this.w = new ModelPart[0];
      this.A = new float[0];
      this.I = new int[0];
      this.m = 64.0F;
      this.t = false;
      this.x = new ModelPart[0];
      this.z = new x.l[0];
   }

   private x(int var1, ModelPart var2, ModelPart var3, ModelPart var4, ModelPart var5, ModelPart var6, ModelPart var7) {
      x.l var12 = null;
      int var10000 = __$h.e;
      super();
      this.M = new ArrayList<>();
      int var8 = var10000;
      x var9 = this;
      boolean var10001 = false;
      if (var8 == 0) {
         this.Z = new ModelPart[0];
         this.F = -1.0F;
         this.Ty = var2;
         this.f = var4;
         this.TE = var5;
         this.k = var6;
         this.T = var7;
         var9 = this;
         var10001 = var1 == 2;
      }

      label62: {
         var9.t = var10001;
         var10000 = var1;
         if (var8 == 0) {
            if (var1 == 2) {
               this.w = new ModelPart[]{var2};
               this.A = new float[]{1.0F};
               this.I = new int[]{20};
               this.m = 32.0F;
               this.z = new x.l[]{TQ};
               if (var8 == 0) {
                  break label62;
               }
            }

            var10000 = var1;
         }

         if (var10000 == 3) {
            this.w = new ModelPart[0];
            this.A = new float[0];
            this.I = new int[0];
            this.m = 32.0F;
            this.z = new x.l[]{c};
            if (var8 == 0) {
               break label62;
            }
         }

         label46: {
            label45: {
               this.w = var3 != null ? new ModelPart[]{var2, var3} : new ModelPart[]{var2};
               this.A = var3 != null ? new float[]{0.0F, 0.25F} : new float[]{0.0F};
               this.I = var3 != null ? new int[]{20, 36} : new int[]{20};
               this.m = 64.0F;
               ModelPart var11 = var6;
               if (var8 == 0) {
                  if (var6 != null) {
                     break label45;
                  }

                  var11 = var7;
               }

               if (var11 == null) {
                  var12 = new x.l[]{v};
                  break label46;
               }
            }

            var12 = new x.l[]{v, b};
         }

         this.z = var12;
      }

      this.x = new ModelPart[this.w.length];
   }

   public static void b(Avatar var0, AvatarRenderState var1, float var2, float var3, float var4, float[] var5) {
      AvatarRenderState var8 = null;
      int var6 = __$h.e;
      float var10000 = var4;
      float var10001 = 0.0F;
      if (var6 == 0) {
         if (var4 > 0.0F) {
            bk.q(var0, var2, var4, var5);
            var5[4] = h(var4);
         }

         var10000 = var3;
         var10001 = 0.0F;
      }

      label33: {
         float var9;
         int var7 = (var9 = var10000 - var10001) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
         if (var6 == 0) {
            if (var7 <= 0) {
               return;
            }

            var8 = var1;
            if (var6 != 0) {
               break label33;
            }

            var7 = (var1.showCape ? 1 : 0);
         }

         if (var7 == 0) {
            return;
         }

         var8 = var1;
      }

      b(var8, var3, var5);
   }

   static float h(float var0) {
      return 0.25F * Math.min(var0, 1.6F);
   }

   public static x a(PlayerModel var0, x var1, int var2, float var3, float var4, float[] var5) {
      int var6 = __$h.e;
      x var10000 = var1;
      if (var6 == 0) {
         if (var1 == null) {
            int var7 = var2;
            if (var6 == 0) {
               if (var2 == 0) {
                  return null;
               }

               float var9;
               var7 = (var9 = var3 - 0.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
            }

            label47:
            if (var6 == 0) {
               if (var7 <= 0) {
                  float var10;
                  var7 = (var10 = var4 - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
                  if (var6 != 0) {
                     break label47;
                  }

                  if (var7 <= 0) {
                     return null;
                  }
               }

               var7 = var2;
            }

            var1 = var7 == 1
               ? new x(var2, var0.body, var0.jacket, var0.rightLeg, var0.leftLeg, var0.rightPants, var0.leftPants)
               : new x(var2, var0.body, null, var0.rightLeg, var0.leftLeg, null, null);
         }

         var10000 = var1;
      }

      int var10004 = var2;
      if (var6 == 0) {
         if (var2 == 1) {
            return d(var10000, var3, var4, var5, a(-28721, -20293));
         }

         var10004 = var2;
      }

      return d(var10000, var3, var4, var5, var10004 == 2 ? a(-28729, 32459) : a(-28722, -15221));
   }

   public static x R(ModelPart var0, ModelPart var1, ModelPart var2, AvatarRenderState var3, x var4, float var5, float var6, float var7) {
      int var8 = __$h.e;
      if (var4 == null) {
         label41: {
            float var10000 = var5;
            if (var8 == 0) {
               if (!(var5 <= 0.0F)) {
                  break label41;
               }

               var10000 = var6;
            }

            if (var10000 <= 0.0F) {
               return null;
            }
         }

         var4 = new x(1, var0, b(var0, a(-28733, -23408)), var1, var2, b(var1, a(-28730, 9500)), b(var2, a(-28713, -9734)));
      }

      float var10002 = var6;
      if (var8 == 0) {
         var10002 = var6 > 0.0F ? h(var7) : 0.0F;
      }

      V[4] = var10002;
      x var10 = var4;
      if (var8 == 0) {
         var4 = d(var4, var5, var6, V, a(-28723, 11394));
         if (var6 > 0.0F && var3 != null) {
            if (var8 != 0) {
               return var4;
            }

            if (var4 != W) {
               b(var3, var6, V);
            }
         }

         var10 = var4;
      }

      return var10;
   }

   private static ModelPart b(ModelPart var0, String var1) {
      int var2 = __$h.e;
      ModelPart var10000 = var0;
      if (var2 == 0) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0;
      }

      if (var2 != 0) {
         return var10000;
      } else {
         return var10000.hasChild(var1) ? var0.getChild(var1) : null;
      }
   }

   void Q() {
      ModelPart[] var2 = this.x;
      int var3 = var2.length;
      int var1 = __$h.e;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            ModelPart var5 = var2[var4];
            if (var1 == 0) {
               if (var1 != 0) {
                  break;
               }

               if (var5 != null) {
                  var5.visible = false;
               }

               var4++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         x var10000 = this;
         if (var1 == 0) {
            if (this.p == null) {
               break;
            }

            var10000 = this;
         }

         var10000.p.visible = false;
         break;
      }
   }

   private static x d(x var0, float var1, float var2, float[] var3, String var4) {
      int var5 = __$h.e;

      try {
         var0.c(var1, var2, var3, var4);
         return var0;
      } catch (RuntimeException var11) {
         ModelPart[] var7 = var0.x;
         int var8 = var7.length;
         int var9 = 0;

         while (true) {
            if (var9 < var8) {
               ModelPart var10 = var7[var9];
               if (var5 != 0) {
                  break;
               }

               if (var5 == 0) {
                  if (var10 != null) {
                     var10.visible = false;
                  }

                  var9++;
               }

               if (var5 == 0) {
                  continue;
               }
            }

            if (var5 != 0) {
               return var0;
            }

            if (var0.p != null) {
               var0.p.visible = false;
            }

            gw.f(a(-28732, -32229), "Boobs and butt unavailable on this " + var4 + " model; it stays flat", var11);
            break;
         }

         return W;
      }
   }

   private void c(float var1, float var2, float[] var3, String var4) {
      float var29 = 0;
      float var31 = 0;
      float var36 = 0;
      int var20 = 0;
      float var26 = 0;
      x var33 = null;
      boolean var43 = false;
      int var5;
      int var10000;
      label256: {
         label259: {
            var5 = __$h.e;
            var10000 = this.x.length;
            if (var5 == 0) {
               if (var10000 <= 0) {
                  break label259;
               }

               float var44;
               var10000 = (var44 = var1 - 0.0F) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1);
            }

            if (var5 != 0) {
               break label256;
            }

            if (var10000 > 0) {
               var10000 = 1;
               break label256;
            }
         }

         var10000 = 0;
      }

      int var6;
      label260: {
         label261: {
            var6 = var10000;
            var10000 = var6;
            if (var5 == 0) {
               if (var6 == 0) {
                  break label260;
               }

               var26 = var1;
               if (var5 != 0) {
                  break label261;
               }

               float var45;
               var10000 = (var45 = var1 - this.F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1);
            }

            if (var10000 == 0) {
               break label260;
            }

            var26 = this.F;
         }

         float var46;
         var10000 = (var46 = var26 - 0.0F) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1);
         if (var5 == 0) {
            var10000 = var10000 < 0 ? 1 : 0;
         }

         int var7 = var10000;
         this.H(var1);
         if (var7 != 0) {
            gw.C(a(-28736, 23699), a(-28724, -31498), new Object[]{var4, var1});
         }
      }

      label233: {
         float[] var28 = var3;
         if (var5 == 0) {
            if (var3 == null) {
               var29 = 0.0F;
               break label233;
            }

            var28 = var3;
         }

         var29 = var28[0];
      }

      float var18;
      label227: {
         var18 = var29;
         float[] var30 = var3;
         if (var5 == 0) {
            if (var3 == null) {
               var31 = 0.0F;
               break label227;
            }

            var30 = var3;
         }

         var31 = var30[1];
      }

      float var8 = var31;
      float var9 = this.H == null ? 0.0F : Math.clamp(-(var18 * 0.05F + var8 * 0.2F), -this.H.lift(), this.H.droop());

      for (ModelPart var13 : this.x) {
         label217: {
            if (var5 == 0) {
               if (var13 == null) {
                  break label217;
               }

               var13.visible = (var6 != 0);
            }

            var13.y = -var18;
         }

         if (var5 != 0) {
            break;
         }
      }

      Iterator var19 = this.M.iterator();

      label207: {
         while (true) {
            if (var19.hasNext()) {
               ModelPart var21 = (ModelPart)var19.next();
               if (var5 != 0) {
                  break;
               }

               var21.xRot = var21.getInitialPose().xRot() + var9;
               if (var5 == 0) {
                  continue;
               }
            }

            var10000 = this.z.length;
            if (var5 == 0) {
               if (var10000 <= 0) {
                  break;
               }

               float var47;
               var10000 = (var47 = var2 - 0.0F) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
            }

            if (var5 != 0) {
               break label207;
            }

            if (var10000 > 0) {
               var10000 = 1;
               break label207;
            }
            break;
         }

         var10000 = 0;
      }

      label189: {
         var20 = var10000;
         if (var20 != 0) {
            var33 = this;
            if (var5 != 0) {
               break label189;
            }

            if (this.p == null) {
               this.F();
               gw.C(a(-28732, -32229), a(-28727, -11067), new Object[]{var4, var2});
            }
         }

         var33 = this;
      }

      if (var5 == 0) {
         if (var33.p == null) {
            return;
         }

         var33 = this;
      }

      if (var5 == 0) {
         var33.p.visible = (boolean)(var20 != 0);
         if (var20 == 0) {
            return;
         }

         var33 = this;
      }

      float var39;
      label180: {
         float[] var10001 = var3;
         if (var5 == 0) {
            if (var3 == null) {
               var39 = 0.0F;
               break label180;
            }

            var10001 = var3;
         }

         var39 = -var10001[2];
      }

      label174: {
         var33.p.y = var39;
         float[] var40 = var3;
         if (var5 == 0) {
            if (var3 == null) {
               var39 = 0.0F;
               break label174;
            }

            var40 = var3;
         }

         var39 = Math.min(-var40[3], 0.45F * var2);
      }

      float var22;
      label168: {
         this.p.z = var39;
         var22 = 0.5F * var2;
         float[] var35 = var3;
         if (var5 == 0) {
            if (var3 == null) {
               var36 = 0.0F;
               break label168;
            }

            var35 = var3;
         }

         var36 = var35[4];
      }

      float var23 = var36;
      int var24 = 0;

      while (var24 < this.Z.length) {
         ModelPart var14 = this.Z[var24];
         var10000 = var24;
         if (var5 == 0) {
            var10000 = var24 % 2 == 0 ? 1 : 0;
         }

         int var15 = var10000;
         ModelPart var38 = var14;
         if (var5 == 0) {
            var14.xScale = var14.yScale = var14.zScale = var22;
            var38 = var15 != 0 ? this.f : this.TE;
         }

         ModelPart var16 = var38;
         var14.xRot = var16 == null ? 0.0F : var23 * var16.xRot;
         if (var5 == 0) {
            if (this.z[var24 / 2] == b) {
               label151: {
                  label267: {
                     ModelPart var17 = var15 != 0 ? this.k : this.T;
                     ModelPart var42 = var17;
                     if (var5 == 0) {
                        if (var17 == null) {
                           break label267;
                        }

                        var42 = var17;
                     }

                     var43 = var42.visible;
                     if (var5 != 0) {
                        break label151;
                     }

                     if (!var42.visible) {
                        var43 = false;
                        break label151;
                     }
                  }

                  var43 = true;
               }

               var14.visible = var43;
            }

            var24++;
         }

         if (var5 != 0) {
            break;
         }
      }
   }

   private void H(float var1) {
      int var10000 = __$h.e;
      x.h var3 = O(var1);
      this.H = var3;
      this.M.clear();
      int var4 = 0;
      int var2 = var10000;

      while (true) {
         if (var4 < this.w.length) {
            if (var2 != 0) {
               break;
            }

            Map var5 = this.t
               ? Map.of(a(-28725, 29261), b(-4, 8, var3, this.A[var4], this.I[var4], this.m, 0.0F))
               : Map.of(
                  a(-28734, 3050),
                  b(-4, 4, var3, this.A[var4], this.I[var4], this.m, var3.splay()),
                  a(-28726, 2221),
                  b(0, 4, var3, this.A[var4], this.I[var4], this.m, -var3.splay())
               );
            this.M.addAll(var5.values());
            ModelPart var6 = new ModelPart(List.of(), var5);
            var6.visible = false;
            r.apply(this.w[var4]).put(a(-28735, -8316), var6);
            this.x[var4] = var6;
            var4++;
            if (var2 == 0) {
               continue;
            }
         }

         this.F = var1;
         break;
      }
   }

   private void F() {
      int var10000 = __$h.e;
      LinkedHashMap var2 = new LinkedHashMap();
      int var1 = var10000;
      ModelPart[] var3 = new ModelPart[this.z.length * 2];
      int var4 = 0;

      while (var4 < this.z.length) {
         var3[2 * var4] = j(this.z[var4], true);
         var3[2 * var4 + 1] = j(this.z[var4], false);
         var2.put(this.z[var4].name() + "_right", var3[2 * var4]);
         var2.put(this.z[var4].name() + "_left", var3[2 * var4 + 1]);
         var4++;
         if (var1 != 0) {
            break;
         }
      }

      ModelPart var5 = new ModelPart(List.of(), var2);
      var5.visible = false;
      r.apply(this.Ty).put(a(-28716, -29779), var5);
      this.Z = var3;
      this.p = var5;
   }

   static x.h O(float var0) {
      float var2;
      float var3;
      float var4;
      float var5;
      float var8;
      float var9;
      float var13;
      label14: {
         var2 = 5.0F * (float)Math.pow(var0, 0.45);
         var3 = 1.7F * (float)Math.pow(var0, 0.73);
         var4 = (float)Math.asin(Math.min(1.0F, var3 / var2));
         var5 = g * Math.min(1.0F, var0);
         int var10000 = __$h.e;
         float var6 = (4.19F - 4.25F * (float)Math.sin(var5)) / (float)Math.cos(var5) - 0.25F * (float)Math.sqrt(2.0);
         float var7 = Math.max(0.0F, var6 / (float)Math.cos(var4) - 0.05F - var2 * (float)Math.tan(var4));
         int var1 = var10000;
         var8 = Math.clamp((float)Math.atan(Math.tan(var4) + var7 / (2.0F * var2)) - var4, 0.0F, 0.12F);
         var9 = var2 * (float)Math.tan(var4 + var8) + 0.05F;
         var13 = var9;
         if (var1 == 0) {
            if (var9 <= var6) {
               var13 = 0.12F;
               break label14;
            }

            var13 = var4 - (float)Math.acos(var6 / var9);
         }

         var13 = Math.clamp(var13, 0.0F, 0.12F);
      }

      float var10 = var13;
      int var11 = Math.max(1, (int)Math.ceil(var9 - 1.0E-4F));
      return new x.h(var2, var3, var4, var11, var9 / var11, var5, var8, var10);
   }

   static ModelPart b(int var0, int var1, x.h var2, float var3, int var4, float var5, float var6) {
      int var7 = var2.depth();
      float var8 = var2.slope();
      Cube var9 = new Cube(24 + var0 - var7, var4 + 2 - var7, var0, 0.0F, 0.0F, var1, var8, var7, var3, var3, var3, false, 64.0F, var5, Tz);
      Cube var10 = new Cube(
         24 + var0 - var7 - var1, Math.round(var4 + 2 + var8) - var7, var0, 0.0F, 0.0F, var1, var8, var7, var3, var3, var3, false, 64.0F, var5, Tw
      );
      ModelPart var11 = new ModelPart(List.of(var9, var10), Map.of());
      PartPose var12 = new PartPose(0.0F, 2.0F, -2.0F, -var2.tilt(), var6, 0.0F, 1.0F, 1.0F, var2.depthScale());
      var11.setInitialPose(var12);
      var11.loadPose(var12);
      return var11;
   }

   static ModelPart j(x.l param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q8/__$h.e I
      // 003: istore 2
      // 004: iload 1
      // 005: iload 2
      // 006: ifne 010
      // 009: ifeq 013
      // 00c: aload 0
      // 00d: invokevirtual com/larpclient/loader/features/q8/x$l.rightU ()I
      // 010: goto 017
      // 013: aload 0
      // 014: invokevirtual com/larpclient/loader/features/q8/x$l.leftU ()I
      // 017: istore 3
      // 018: iload 1
      // 019: iload 2
      // 01a: ifne 024
      // 01d: ifeq 027
      // 020: aload 0
      // 021: invokevirtual com/larpclient/loader/features/q8/x$l.rightV ()I
      // 024: goto 02b
      // 027: aload 0
      // 028: invokevirtual com/larpclient/loader/features/q8/x$l.leftV ()I
      // 02b: istore 4
      // 02d: iload 1
      // 02e: iload 2
      // 02f: ifne 03d
      // 032: ifeq 040
      // 035: getstatic com/larpclient/loader/features/q8/x.j [[I
      // 038: bipush 0
      // 039: aaload
      // 03a: bipush 0
      // 03b: iaload
      // 03c: ineg
      // 03d: goto 047
      // 040: getstatic com/larpclient/loader/features/q8/x.j [[I
      // 043: bipush 0
      // 044: aaload
      // 045: bipush 1
      // 046: iaload
      // 047: istore 5
      // 049: aload 0
      // 04a: invokevirtual com/larpclient/loader/features/q8/x$l.grow ()F
      // 04d: fstore 6
      // 04f: new java/util/ArrayList
      // 052: dup
      // 053: invokespecial java/util/ArrayList.<init> ()V
      // 056: astore 7
      // 058: bipush 0
      // 059: istore 8
      // 05b: iload 8
      // 05d: getstatic com/larpclient/loader/features/q8/x.j [[I
      // 060: arraylength
      // 061: if_icmpge 251
      // 064: getstatic com/larpclient/loader/features/q8/x.j [[I
      // 067: iload 8
      // 069: aaload
      // 06a: astore 9
      // 06c: iload 1
      // 06d: iload 2
      // 06e: ifne 079
      // 071: ifeq 07c
      // 074: aload 9
      // 076: bipush 1
      // 077: iaload
      // 078: ineg
      // 079: goto 080
      // 07c: aload 9
      // 07e: bipush 0
      // 07f: iaload
      // 080: istore 10
      // 082: iload 1
      // 083: iload 2
      // 084: ifne 08f
      // 087: ifeq 092
      // 08a: aload 9
      // 08c: bipush 0
      // 08d: iaload
      // 08e: ineg
      // 08f: goto 096
      // 092: aload 9
      // 094: bipush 1
      // 095: iaload
      // 096: istore 11
      // 098: aload 9
      // 09a: bipush 2
      // 09b: iaload
      // 09c: istore 12
      // 09e: aload 9
      // 0a0: bipush 3
      // 0a1: iaload
      // 0a2: istore 13
      // 0a4: aload 9
      // 0a6: bipush 4
      // 0a7: iaload
      // 0a8: istore 14
      // 0aa: aload 9
      // 0ac: bipush 5
      // 0ad: iaload
      // 0ae: istore 15
      // 0b0: iload 11
      // 0b2: iload 10
      // 0b4: isub
      // 0b5: istore 16
      // 0b7: iload 13
      // 0b9: iload 12
      // 0bb: isub
      // 0bc: istore 17
      // 0be: iload 15
      // 0c0: iload 14
      // 0c2: isub
      // 0c3: istore 18
      // 0c5: iload 3
      // 0c6: iload 5
      // 0c8: iadd
      // 0c9: iload 11
      // 0cb: isub
      // 0cc: istore 19
      // 0ce: iload 4
      // 0d0: iload 12
      // 0d2: iadd
      // 0d3: istore 20
      // 0d5: iload 8
      // 0d7: bipush 2
      // 0d8: if_icmpge 0f3
      // 0db: getstatic net/minecraft/core/Direction.SOUTH Lnet/minecraft/core/Direction;
      // 0de: getstatic net/minecraft/core/Direction.NORTH Lnet/minecraft/core/Direction;
      // 0e1: getstatic net/minecraft/core/Direction.WEST Lnet/minecraft/core/Direction;
      // 0e4: getstatic net/minecraft/core/Direction.EAST Lnet/minecraft/core/Direction;
      // 0e7: getstatic net/minecraft/core/Direction.DOWN Lnet/minecraft/core/Direction;
      // 0ea: getstatic net/minecraft/core/Direction.UP Lnet/minecraft/core/Direction;
      // 0ed: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 0f0: goto 105
      // 0f3: getstatic net/minecraft/core/Direction.SOUTH Lnet/minecraft/core/Direction;
      // 0f6: getstatic net/minecraft/core/Direction.WEST Lnet/minecraft/core/Direction;
      // 0f9: getstatic net/minecraft/core/Direction.EAST Lnet/minecraft/core/Direction;
      // 0fc: getstatic net/minecraft/core/Direction.DOWN Lnet/minecraft/core/Direction;
      // 0ff: getstatic net/minecraft/core/Direction.UP Lnet/minecraft/core/Direction;
      // 102: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 105: astore 21
      // 107: aload 21
      // 109: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 10e: astore 22
      // 110: aload 22
      // 112: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 117: ifeq 24a
      // 11a: aload 22
      // 11c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 121: checkcast net/minecraft/core/Direction
      // 124: iload 2
      // 125: ifne 0f6
      // 128: astore 23
      // 12a: aload 23
      // 12c: iload 2
      // 12d: ifne 14f
      // 130: getstatic net/minecraft/core/Direction.SOUTH Lnet/minecraft/core/Direction;
      // 133: if_acmpne 14d
      // 136: iload 19
      // 138: bipush 2
      // 139: iload 18
      // 13b: imul
      // 13c: isub
      // 13d: iload 16
      // 13f: isub
      // 140: istore 24
      // 142: iload 2
      // 143: iload 20
      // 145: iload 18
      // 147: isub
      // 148: istore 25
      // 14a: ifeq 209
      // 14d: aload 23
      // 14f: iload 2
      // 150: ifne 16d
      // 153: getstatic net/minecraft/core/Direction.NORTH Lnet/minecraft/core/Direction;
      // 156: if_acmpne 16b
      // 159: iload 19
      // 15b: iload 18
      // 15d: isub
      // 15e: istore 24
      // 160: iload 2
      // 161: iload 20
      // 163: iload 18
      // 165: isub
      // 166: istore 25
      // 168: ifeq 209
      // 16b: aload 23
      // 16d: iload 2
      // 16e: ifne 197
      // 171: getstatic net/minecraft/core/Direction.WEST Lnet/minecraft/core/Direction;
      // 174: if_acmpne 195
      // 177: iload 19
      // 179: iload 16
      // 17b: iadd
      // 17c: i2l
      // 17d: iload 3
      // 17e: iload 3
      // 17f: bipush 8
      // 181: iadd
      // 182: iload 18
      // 184: isub
      // 185: invokestatic java/lang/Math.clamp (JII)I
      // 188: istore 24
      // 18a: iload 2
      // 18b: iload 20
      // 18d: iload 18
      // 18f: isub
      // 190: istore 25
      // 192: ifeq 209
      // 195: aload 23
      // 197: iload 2
      // 198: ifne 1c7
      // 19b: getstatic net/minecraft/core/Direction.EAST Lnet/minecraft/core/Direction;
      // 19e: if_acmpne 1c5
      // 1a1: iload 19
      // 1a3: iload 18
      // 1a5: isub
      // 1a6: i2l
      // 1a7: iload 3
      // 1a8: iload 3
      // 1a9: bipush 8
      // 1ab: iadd
      // 1ac: iload 18
      // 1ae: isub
      // 1af: invokestatic java/lang/Math.clamp (JII)I
      // 1b2: iload 18
      // 1b4: isub
      // 1b5: iload 16
      // 1b7: isub
      // 1b8: istore 24
      // 1ba: iload 2
      // 1bb: iload 20
      // 1bd: iload 18
      // 1bf: isub
      // 1c0: istore 25
      // 1c2: ifeq 209
      // 1c5: aload 23
      // 1c7: getstatic net/minecraft/core/Direction.DOWN Lnet/minecraft/core/Direction;
      // 1ca: if_acmpne 1ea
      // 1cd: iload 19
      // 1cf: iload 18
      // 1d1: isub
      // 1d2: istore 24
      // 1d4: iload 2
      // 1d5: iload 20
      // 1d7: i2l
      // 1d8: iload 4
      // 1da: iload 4
      // 1dc: bipush 8
      // 1de: iadd
      // 1df: iload 18
      // 1e1: isub
      // 1e2: invokestatic java/lang/Math.clamp (JII)I
      // 1e5: istore 25
      // 1e7: ifeq 209
      // 1ea: iload 19
      // 1ec: iload 18
      // 1ee: isub
      // 1ef: iload 16
      // 1f1: isub
      // 1f2: istore 24
      // 1f4: iload 4
      // 1f6: iload 13
      // 1f8: iadd
      // 1f9: i2l
      // 1fa: iload 4
      // 1fc: iload 4
      // 1fe: bipush 8
      // 200: iadd
      // 201: iload 18
      // 203: isub
      // 204: invokestatic java/lang/Math.clamp (JII)I
      // 207: istore 25
      // 209: aload 7
      // 20b: new net/minecraft/client/model/geom/ModelPart$Cube
      // 20e: dup
      // 20f: iload 24
      // 211: iload 25
      // 213: iload 10
      // 215: i2f
      // 216: iload 12
      // 218: i2f
      // 219: ldc_w 4.0
      // 21c: fsub
      // 21d: iload 14
      // 21f: i2f
      // 220: iload 16
      // 222: i2f
      // 223: iload 17
      // 225: i2f
      // 226: iload 18
      // 228: i2f
      // 229: fload 6
      // 22b: fload 6
      // 22d: fload 6
      // 22f: bipush 0
      // 230: ldc_w 128.0
      // 233: bipush 2
      // 234: aload 0
      // 235: invokevirtual com/larpclient/loader/features/q8/x$l.texHeight ()I
      // 238: imul
      // 239: i2f
      // 23a: aload 23
      // 23c: invokestatic java/util/EnumSet.of (Ljava/lang/Enum;)Ljava/util/EnumSet;
      // 23f: invokespecial net/minecraft/client/model/geom/ModelPart$Cube.<init> (IIFFFFFFFFFZFFLjava/util/Set;)V
      // 242: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 245: pop
      // 246: iload 2
      // 247: ifeq 110
      // 24a: iinc 8 1
      // 24d: iload 2
      // 24e: ifeq 05b
      // 251: new net/minecraft/client/model/geom/ModelPart
      // 254: dup
      // 255: aload 7
      // 257: invokestatic java/util/Map.of ()Ljava/util/Map;
      // 25a: invokespecial net/minecraft/client/model/geom/ModelPart.<init> (Ljava/util/List;Ljava/util/Map;)V
      // 25d: astore 8
      // 25f: new net/minecraft/client/model/geom/PartPose
      // 262: dup
      // 263: fconst_0
      // 264: ldc 11.5
      // 266: fconst_2
      // 267: fconst_0
      // 268: iload 1
      // 269: ifeq 273
      // 26c: getstatic com/larpclient/loader/features/q8/x.n F
      // 26f: fneg
      // 270: goto 276
      // 273: getstatic com/larpclient/loader/features/q8/x.n F
      // 276: fconst_0
      // 277: ldc_w 0.5
      // 27a: ldc_w 0.5
      // 27d: ldc_w 0.5
      // 280: invokespecial net/minecraft/client/model/geom/PartPose.<init> (FFFFFFFFF)V
      // 283: astore 9
      // 285: aload 8
      // 287: aload 9
      // 289: invokevirtual net/minecraft/client/model/geom/ModelPart.setInitialPose (Lnet/minecraft/client/model/geom/PartPose;)V
      // 28c: aload 8
      // 28e: aload 9
      // 290: invokevirtual net/minecraft/client/model/geom/ModelPart.loadPose (Lnet/minecraft/client/model/geom/PartPose;)V
      // 293: aload 8
      // 295: areturn
   }

   static void b(AvatarRenderState var0, float var1, float[] var2) {
      float var14 = 0;
      int var3;
      boolean var10;
      label59: {
         label62: {
            var3 = __$h.e;
            AvatarRenderState var10000 = var0;
            if (var3 == 0) {
               if (var0.chestEquipment == null) {
                  break label62;
               }

               var10000 = var0;
            }

            var10 = var10000.chestEquipment.isEmpty();
            if (var3 != 0) {
               break label59;
            }

            if (!var10) {
               var10 = true;
               break label59;
            }
         }

         var10 = false;
      }

      boolean var4;
      label48: {
         label63: {
            var4 = var10;
            AvatarRenderState var11 = var0;
            if (var3 == 0) {
               if (var0.legsEquipment == null) {
                  break label63;
               }

               var11 = var0;
            }

            var10 = var11.legsEquipment.isEmpty();
            if (var3 != 0) {
               break label48;
            }

            if (!var10) {
               var10 = true;
               break label48;
            }
         }

         var10 = false;
      }

      label37: {
         boolean var5 = var10;
         var10 = var4;
         if (var3 == 0) {
            if (var4) {
               var14 = TQ.grow();
               break label37;
            }

            var10 = var5;
         }

         var14 = var10 ? c.grow() : b.grow();
      }

      float var6 = var14;
      float var7 = Math.abs((float)Math.cos(var0.walkAnimationPos * 0.6662F)) * 1.4F * Math.min(1.0F, var0.walkAnimationSpeed);
      float var8 = z(var1, var6, var2[2], var2[3], var2[4] * var7, var4);
      float var9 = 2.0F * (var8 - 6.0F - var0.capeFlap);
      if (var9 > var0.capeLean) {
         var0.capeLean = Math.min(150.0F, var9);
      }
   }

   static float z(float var0, float var1, float var2, float var3, float var4, boolean var5) {
      int var6 = __$h.e;
      float var7 = var5 ? -0.85F : 0.0F;
      float var8 = 2.0F + (var5 ? 1.1F : 0.0F);
      float var9 = 0.5F * var0;
      float var10 = (float)Math.sin(n);
      float var11 = (float)Math.cos(n);
      double var12 = 0.0;

      for (int[] var17 : j) {
         float[] var10000 = new float[]{var4, 0.0F};
         float[] var10001 = var10000;
         byte var10002 = 1;
         float var10003 = -var4;

         label69:
         while (true) {
            var10001[var10002] = var10003;
            float[] var18 = var10000;
            var10000 = var18;

            label66:
            while (true) {
               int var19 = var10000.length;
               int var20 = 0;

               while (true) {
                  if (var20 >= var19) {
                     break label66;
                  }

                  float var21 = var18[var20];
                  float var22 = (float)Math.cos(var21);
                  float var23 = (float)Math.sin(var21);
                  var10000 = new float[]{-(var17[1] + var1), 0.0F};
                  var10001 = var10000;
                  var10002 = 1;
                  var10003 = var17[0] - var1;
                  if (var6 != 0) {
                     continue label69;
                  }

                  var10000[1] = -var10003;
                  float[] var24 = var10000;
                  int var25 = var24.length;
                  int var26 = 0;

                  while (var26 < var25) {
                     var10000 = var24;
                     if (var6 != 0) {
                        continue label66;
                     }

                     float var27 = var24[var26];

                     label58: {
                        for (float var31 : new float[]{var17[2] - var1 - 4.0F, var17[3] + var1 - 4.0F}) {
                           float var32 = var27 * var9;
                           if (var6 != 0) {
                              break label58;
                           }

                           float var33 = var31 * var9;
                           float var34 = (var17[5] + var1) * var9;
                           float var35 = var33 * var22 - var34 * var23;
                           float var36 = var33 * var23 + var34 * var22;
                           float var37 = var32 * var10 + var36 * var11;
                           float var38 = 11.5F - var2 + var35;
                           float var39 = 2.0F - var3 + var37;
                           var12 = Math.max(var12, Math.toDegrees(Math.atan2(var39 - var8 + 0.35F, var38 - var7)));
                           if (var6 != 0) {
                              break;
                           }
                        }

                        var26++;
                     }

                     if (var6 != 0) {
                        break;
                     }
                  }

                  var20++;
                  if (var6 != 0) {
                     break label66;
                  }
               }
            }

            if (var6 != 0) {
               return (float)var12;
            }
            break;
         }
      }

      return (float)var12;
   }

   static List<ModelPart> i(x var0) {
      int var1 = __$h.e;
      x var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return List.of();
         }

         var10000 = var0;
      }

      return Arrays.stream(var10000.x).filter(Objects::nonNull).toList();
   }

   static List<ModelPart> I(x var0) {
      int var1 = __$h.e;
      x var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return List.of();
         }

         var10000 = var0;
      }

      return List.of(var10000.Z);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record h(float slope, float protrusion, float tilt, int depth, float depthScale, float splay, float lift, float droop) {
   }

   record l(String name, float grow, int rightU, int rightV, int leftU, int leftV, int texHeight) {
   }
}
