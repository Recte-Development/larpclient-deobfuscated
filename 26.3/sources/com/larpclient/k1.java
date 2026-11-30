package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.x6;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector.CustomGeometryRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup.RenderSetupBuilder;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.client.resources.model.geometry.BakedQuad.MaterialInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class k1 implements InvocationHandler {
   private static Map<k1.t, RenderType> E;
   private static Map<k1.q, RenderPipeline> A;
   private static  k1 O;
   private final SubmitNodeCollector t = (SubmitNodeCollector)Proxy.newProxyInstance(
      SubmitNodeCollector.class.getClassLoader(), new Class[]{SubmitNodeCollector.class}, this
   );
   private final PoseStack H = new PoseStack();
   private final CameraRenderState K = new CameraRenderState();
   private final QuadInstance k = new QuadInstance();
   private g6 W;
   private k1.a e;
   private int R;
   private double F;
   private double y;
   private double p;
   private boolean b;
   private boolean z;
   private boolean Y;
   private x6 c;
   private int v = -1;
   private boolean a;
   private boolean Q;
   private boolean M;
   private boolean d;
   private Pose D;
   private boolean q;
   private boolean V;
   private boolean P;
   private int S;
   private int f;
   private int j;
   private double G = 1.0;
   private double J;
   private float o;
   private float u;
   private float l;
   private float C;
   private float I;
   private float N;
   private float B;
   private float L;
   private float s;
   private float i;
   private final Matrix4f r = new Matrix4f();
   private static  Identifier m;
   private static  EnumSet<k1.a> T;
   private static  EnumSet<k1.a> U;
   private static  String[] g;
   private static  String[] h;

   public static void v(int var0, int var1) {
      k1 var3 = O;
      int var10000 = gw.v;
      var3.S = var0;
      int var2 = var10000;
      k1 var4 = var3;
      int var10001 = var1;
      if (var2 == 0) {
         var3.f = var1;
         var3.o = var3.u = Float.POSITIVE_INFINITY;
         var3.l = var3.C = Float.NEGATIVE_INFINITY;
         var4 = var3;
         var10001 = !bn.j(var3.r) ? 1 : 0;
      }

      var4.V = com.larpclient.DecompiledValues.bool(var10001);
      if (var2 == 0) {
         if (var3.V) {
            k1 var5 = var3;
            if (var2 == 0) {
               if (var3.P) {
                  return;
               }

               var5 = var3;
            }

            var5.P = true;
            gw.b(a(-3897, -17066), a(-3887, 5187));
            return;
         }

         var3.r.mul(RenderSystem.getModelViewMatrixCopy());
         var3.q = true;
         var3.Y();
      }
   }

   public static int[] Q() {
      k1 var1 = O;
      int var0 = gw.v;
      var1.q = false;
      k1 var10000 = var1;
      if (var0 == 0) {
         if (var1.V) {
            return null;
         }

         var10000 = var1;
      }

      float var4 = var10000.o;
      if (var0 == 0) {
         if (var10000.o > var1.l) {
            return new int[4];
         }

         var4 = var1.o;
      }

      int var2 = (int)Math.floor(var4);
      int var3 = (int)Math.floor(var1.u);
      return new int[]{var2, var3, (int)Math.ceil(var1.l) - var2, (int)Math.ceil(var1.C) - var3};
   }

   private void Y() {
      this.I = this.N = this.B = Float.POSITIVE_INFINITY;
      this.L = this.s = this.i = Float.NEGATIVE_INFINITY;
   }

   private void Z() {
      int var4 = 0;
      int var1 = gw.v;
      k1 var10000 = this;
      if (var1 == 0) {
         if (this.I > this.L) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.V) {
            return;
         }

         var10000 = this;
      }

      float var6;
      var4 = (var6 = var10000.I - 0.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      label52:
      if (var1 == 0) {
         if (var4 <= 0) {
            float var7;
            var4 = (var7 = this.L - 0.0F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
            if (var1 != 0) {
               break label52;
            }

            if (var4 >= 0) {
               float var8;
               var4 = (var8 = this.N - 0.0F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
               if (var1 != 0) {
                  break label52;
               }

               if (var4 <= 0) {
                  float var9;
                  var4 = (var9 = this.s - 0.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
                  if (var1 != 0) {
                     break label52;
                  }

                  if (var4 >= 0) {
                     float var10;
                     var4 = (var10 = this.B - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
                     if (var1 != 0) {
                        break label52;
                     }

                     if (var4 <= 0) {
                        float var11;
                        var4 = (var11 = this.i - 0.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
                        if (var1 != 0) {
                           break label52;
                        }

                        if (var4 >= 0) {
                           this.V = true;
                           return;
                        }
                     }
                  }
               }
            }
         }

         var4 = (RenderSystem.getDevice().getDeviceInfo().isZZeroToOne() ? 1 : 0);
      }

      int var2 = var4;
      m5.p var3 = com.larpclient.DecompiledValues.bool(m5.j(new AABB(this.I, this.N, this.B, this.L, this.s, this.i), Vec3.ZERO, this.r, this.S, this.f, (var2 != 0)));
      var10000 = this;
      if (var1 == 0) {
         this.Y();
         if (var3 == null) {
            return;
         }

         this.o = Math.min(this.o, var3.left());
         this.l = Math.max(this.l, var3.right());
         this.u = Math.min(this.u, var3.top());
         var10000 = this;
      }

      var10000.C = Math.max(this.C, var3.bottom());
   }

   public static EntityRenderState P(Entity var0, float var1) {
      return Minecraft.getInstance().getEntityRenderDispatcher().extractEntity(var0, var1);
   }

   public static boolean G() {
      int var0 = gw.v;
      k1 var10000 = O;
      if (var0 == 0) {
         if (O.W != null) {
            return true;
         }

         var10000 = O;
      }

      return var0 != 0 ? var10000.a : var10000.a;
   }

   public static Matrix4f A(EntityRenderState var0, PoseStack var1) {
      int var10000 = gw.v;
      Pose var3 = U(var0, var1, false);
      int var2 = var10000;
      Pose var4 = var3;
      if (var2 == 0) {
         label22:
         if (var3 == null) {
            k1 var5 = O;
            if (var2 == 0) {
               if (O.M) {
                  break label22;
               }

               var5 = O;
            }

            var5.M = true;
            gw.b(a(-3877, -9549), a(-3879, -11383));
         }

         var4 = var3;
      }

      return var4 == null ? null : new Matrix4f(var3.pose());
   }

   public static Pose r(EntityRenderState var0, PoseStack var1) {
      int var10000 = gw.v;
      Pose var3 = U(var0, var1, true);
      int var2 = var10000;
      Pose var4 = var3;
      if (var2 == 0) {
         label17:
         if (var3 == null) {
            k1 var5 = O;
            if (var2 == 0) {
               if (O.d) {
                  break label17;
               }

               var5 = O;
            }

            var5.d = true;
            gw.b(a(-3872, 7412), a(-3893, 19993));
         }

         var4 = var3;
      }

      return var4;
   }

   private static Pose U(EntityRenderState var0, PoseStack var1, boolean var2) {
      k1 var4 = O;
      Minecraft var5 = Minecraft.getInstance();
      Vec3 var6 = var5.gameRenderer.mainCamera().position();
      int var10000 = gw.v;
      var4.K.pos = var6;
      var4.K.orientation.set(var5.gameRenderer.mainCamera().rotation());
      var4.H.last().set(var1.last());
      var4.a = true;
      int var3 = var10000;
      var4.Q = var2;
      var4.D = null;

      try {
         var5.getEntityRenderDispatcher().submit(var0, var4.K, var0.x - var6.x, var0.y - var6.y, var0.z - var6.z, var4.H, var4.t);
         return var4.D;
      } finally {
         var4.a = false;
         var4.D = null;

         while (!var4.H.isEmpty()) {
            var4.H.popPose();
            if (var3 != 0) {
               break;
            }
         }
      }
   }

   public static void w() {
      O.M = false;
      O.d = false;
      E.clear();
      A.clear();
   }

   public static void J(ModelPart var0, PoseStack var1, g6 var2, Identifier var3, int var4, double var5, double var7, boolean var9) {
      com.larpclient.k1.a var13 = null;
      int var10 = gw.v;
      int var10000 = O.v;
      if (var10 == 0) {
         if (O.v != bk.U) {
            w();
            O.v = bk.U;
         }

         double var15;
         var10000 = (var15 = var7 - 0.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      }

      label36: {
         if (var10 == 0) {
            if (var10000 <= 0) {
               var13 = ((k1.a)null).w;
               break label36;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var9));
         }

         var13 = var10000 != 0 ? ((k1.a)null).q : ((k1.a)null).i;
      }

      k1.a var11;
      label30: {
         var11 = var13;
         byte var14 = (byte)(com.larpclient.DecompiledValues.byteValue(var9));
         if (var10 == 0) {
            if (var9 == false) {
               break label30;
            }

            double var16;
            var14 = (byte)((var16 = var7 - 0.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1));
         }

         if (var14 <= 0) {
            return;
         }
      }

      k1.r var12 = new k1.r(var2.M(v(var3, var11, false)), var11, var4, var5, 0.0, 0.0, null);
      var12.T = (int)(Math.clamp(var7, 0.0, 1.0) * 4096.0);
      var0.render(var1, var12, 15728880, OverlayTexture.NO_OVERLAY);
   }

   public static void B(EntityRenderState var0, PoseStack var1, g6 var2, k1.a var3, int var4, double var5, boolean var7) {
      r(var0, var1, var2, var3, var4, var5, var7, true);
   }

   public static void r(EntityRenderState var0, PoseStack var1, g6 var2, k1.a var3, int var4, double var5, boolean var7, boolean var8) {
      O.W(var0, var1, var2, var3, var4, var5, var7, var8);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void W(EntityRenderState var1, PoseStack var2, g6 var3, k1.a var4, int var5, double var6, boolean var8, boolean var9) {
      int var10;
      k1 var10000;
      int var10001;
      label139: {
         var10 = gw.v;
         var10000 = this;
         if (var10 == 0) {
            if (this.v != bk.U) {
               w();
               this.v = bk.U;
            }

            this.W = var3;
            this.e = var4;
            var10000 = this;
            var10001 = var5;
            if (var10 != 0) {
               break label139;
            }

            this.R = var5;
            this.F = var6;
            this.b = var8;
            this.Y = var9;
            var10000 = this;
         }

         var10001 = var4 == ((k1.a)null).M ? 1 : 0;
      }

      var10000.z = com.larpclient.DecompiledValues.bool(var10001);
      this.c = var8 ? x6.D() : null;
      Minecraft var11 = Minecraft.getInstance();
      Vec3 var12 = var11.gameRenderer.mainCamera().position();
      this.y = var1.y - var12.y;
      this.p = var1.x - var12.x;
      this.K.pos = var12;
      this.K.orientation.set(var11.gameRenderer.mainCamera().rotation());
      this.H.last().set(var2.last());
      boolean var17 = false /* VF: Semaphore variable */;

      try {
         var17 = true;
         var11.getEntityRenderDispatcher().submit(var1, this.K, var1.x - var12.x, var1.y - var12.y, var1.z - var12.z, this.H, this.t);
         var17 = false;
      } catch (RuntimeException var18) {
         throw new IllegalStateException("ModelVisualRenderer stage=vanilla layer submission material=" + var4 + " entity=" + var1.entityType, var18);
      } finally {
         if (var17) {
            label116: {
               label144: {
                  while (true) {
                     if (!this.H.isEmpty()) {
                        var10000 = this;
                        if (var10 != 0) {
                           break;
                        }

                        this.H.popPose();
                        if (var10 == 0) {
                           continue;
                        }
                     }

                     this.W = null;
                     var10000 = this;
                     if (var10 != 0) {
                        break label144;
                     }

                     this.c = null;
                     var10000 = this;
                     break;
                  }

                  if (!var10000.q) {
                     break label116;
                  }

                  var10000 = this;
               }

               var10000.Z();
            }
         }
      }

      while (true) {
         if (!this.H.isEmpty()) {
            var10000 = this;
            if (var10 != 0) {
               break;
            }

            this.H.popPose();
            if (var10 == 0) {
               continue;
            }
         }

         this.W = null;
         if (var10 != 0) {
            return;
         }

         this.c = null;
         var10000 = this;
         break;
      }

      if (var10000.q) {
         this.Z();
      }
   }

   @Override
   public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
      boolean var37 = false;
      Method var27 = null;
      k1 var29 = null;
      k1 var32 = null;
      k1 var36 = null;
      int var4 = gw.v;
      int var10000 = (com.larpclient.DecompiledValues.integer(var2.isDefault()));
      if (var4 == 0) {
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            return InvocationHandler.invokeDefault(var1, var2, var3);
         }

         var10000 = (com.larpclient.DecompiledValues.integer(this.a));
      }

      label592: {
         if (com.larpclient.DecompiledValues.bool(var10000)) {
            var27 = var2;
            if (var4 != 0) {
               break label592;
            }

            if (var2.getDeclaringClass() != Object.class) {
               var27 = var2;
               if (var4 != 0) {
                  break label592;
               }

               if (!var2.getName().equals(a(-3890, -2772))) {
                  var27 = var2;
                  if (var4 != 0) {
                     break label592;
                  }

                  if (!var2.getName().equals(a(-3863, -19592))) {
                     return null;
                  }
               }
            }
         }

         var27 = var2;
      }

      String var5 = var27.getName();
      byte var6 = -1;
      var10000 = var5.hashCode();
      label580:
      if (var4 == 0) {
         switch (var10000) {
            case 106006350:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals(a(-3863, -19592))));
               if (var4 != 0) {
                  break label580;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 0;
               if (var4 == 0) {
                  break;
               }
            case 36772337:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals(a(-3873, 29694))));
               if (var4 != 0) {
                  break label580;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 1;
               if (var4 == 0) {
                  break;
               }
            case -2077138101:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals(a(-3883, -17055))));
               if (var4 != 0) {
                  break label580;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 2;
               if (var4 == 0) {
                  break;
               }
            case 1798830395:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals(a(-3885, 21619))));
               if (var4 != 0) {
                  break label580;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 3;
               if (var4 == 0) {
                  break;
               }
            case -1776922004:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals(a(-3866, 27391))));
               if (var4 != 0) {
                  break label580;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 4;
               if (var4 == 0) {
                  break;
               }
            case 147696667:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals(a(-3898, -17723))));
               if (var4 != 0) {
                  break label580;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 5;
               if (var4 == 0) {
                  break;
               }
            case -1295482945:
               var10000 = (com.larpclient.DecompiledValues.integer(var5.equals(a(-3880, -13453))));
               if (var4 != 0) {
                  break label580;
               }

               if (var10000 != 0) {
                  var6 = 6;
               }
         }

         var10000 = var6;
      }

      switch (var10000) {
         case 0:
            return this.t;
         case 1:
            Model var18 = (Model)var3[0];
            Object var20 = var3[1];
            PoseStack var21 = (PoseStack)var3[2];
            Object var35 = this;
            if (var4 == 0) {
               if (this.a) {
                  if (this.D == null) {
                     Model var40 = var18;
                     if (var4 == 0) {
                        if (!(var18 instanceof PlayerModel)) {
                           return null;
                        }

                        var40 = var18;
                     }

                     PlayerModel var23 = (PlayerModel)var40;
                     var18.setupAnim(var20);
                     var21.pushPose();

                     try {
                        (this.Q ? var23.body : var23.head).translateAndRotate(var21);
                        this.D = var21.last().copy();
                     } finally {
                        var21.popPose();
                     }
                  }

                  return null;
               }

               var35 = var3[3];
            }

            RenderType var22;
            label538: {
               label537: {
                  boolean var24;
                  label614: {
                     var22 = (RenderType)var35;
                     var24 = var18 instanceof PlayerModel;
                     var36 = this;
                     if (var4 == 0) {
                        if (this.b) {
                           var37 = var18 instanceof PlayerCapeModel;
                           if (var4 != 0) {
                              break label614;
                           }

                           if (var37) {
                              var36 = this;
                              if (var4 == 0) {
                                 if (N(this.e)) {
                                    return null;
                                 }

                                 var36 = this;
                              }

                              if (var4 == 0) {
                                 if (var36.c == null) {
                                    return null;
                                 }

                                 var36 = this;
                              }

                              if (var4 != 0) {
                                 break label538;
                              }

                              if (!var36.c.i()) {
                                 return null;
                              }
                              break label537;
                           }
                        }

                        var36 = this;
                     }

                     if (var4 != 0) {
                        break label538;
                     }

                     var37 = var36.b;
                  }

                  if (var37) {
                     var36 = this;
                     if (var4 != 0) {
                        break label538;
                     }

                     label525:
                     if (!this.z && !var24) {
                        var35 = this;
                        if (var4 == 0) {
                           if (this.c == null) {
                              return null;
                           }

                           var35 = this;
                        }

                        if (var4 == 0) {
                           if (N(((k1)var35).e)) {
                              if (!rl.n()) {
                                 return null;
                              }
                              break label525;
                           }

                           var36 = this;
                           if (var4 != 0) {
                              break label538;
                           }

                           var35 = this.c.g.getValue();
                        }

                        if (!(Boolean)var35) {
                           return null;
                        }
                     }
                  }
               }

               var36 = this;
            }

            VertexConsumer var25 = var36.K(var22);
            var35 = var25;
            if (var4 == 0) {
               if (var25 == null) {
                  return null;
               }

               var35 = var3[7];
            }

            Object var14 = var35;
            if (var4 == 0) {
               if (var14 instanceof UvMapping var26) {
                  var25 = var26.wrap(var25);
               }

               var18.setupAnim(var20);
               var18.renderToBuffer(var21, var25, (Integer)var3[4], (Integer)var3[5], (Integer)var3[6]);
            }

            return null;
         case 2:
            var32 = this;
            label476:
            if (var4 == 0) {
               if (this.b) {
                  var32 = this;
                  if (var4 != 0) {
                     break label476;
                  }

                  if (!this.z) {
                     k1 var33 = this;
                     if (var4 == 0) {
                        if (this.c == null) {
                           return null;
                        }

                        var33 = this;
                     }

                     Object var34 = var33.c;
                     if (var4 == 0) {
                        if (var33.c.x()) {
                           return null;
                        }

                        var32 = this.c.T;
                        if (var4 != 0) {
                           break label476;
                        }

                        var34 = this.c.T.getValue();
                     }

                     if (!(Boolean)var34) {
                        return null;
                     }
                  }
               }

               var32 = var3[0];
            }

            PoseStack var17 = (PoseStack)var32;
            int[] var19 = (int[])var3[5];
            this.k.setLightCoords((Integer)var3[2]);
            this.k.setOverlayCoords((Integer)var3[3]);

            for (BakedQuad var10 : z(var3[6])) {
               MaterialInfo var11 = var10.materialInfo();
               Object var12 = (Object)var11.itemRenderType().state.textures.get(a(-3889, -23780));
               if (var12 != null) {
                  int var10001;
                  label451: {
                     label611: {
                        int var13 = var11.tintIndex();
                        var10001 = var13;
                        if (var4 == 0) {
                           if (var13 < 0) {
                              break label611;
                           }

                           var10001 = var13;
                        }

                        if (var4 != 0) {
                           break label451;
                        }

                        if (var10001 < var19.length) {
                           var10001 = var19[var13];
                           break label451;
                        }
                     }

                     var10001 = -1;
                  }

                  this.k.setColor(var10001);
                  this.z(MinecraftPrivateAccess.textureLocation(var12)).putBakedQuad(var17.last(), var10, this.k);
                  if (var4 != 0) {
                     break;
                  }
               }
            }

            return null;
         case 3:
            var29 = this;
            label433:
            if (var4 == 0) {
               if (this.b) {
                  var29 = this;
                  if (var4 != 0) {
                     break label433;
                  }

                  if (!this.z) {
                     Object var30 = this;
                     if (var4 == 0) {
                        if (this.c == null) {
                           return null;
                        }

                        var30 = this;
                     }

                     if (var4 == 0) {
                        if (((k1)var30).c.x()) {
                           return null;
                        }

                        var29 = this.c;
                        if (var4 != 0) {
                           break label433;
                        }

                        var30 = this.c.T.getValue();
                     }

                     if (!(Boolean)var30) {
                        return null;
                     }
                  }
               }

               var29 = var3[1];
            }

            RenderType var7 = (RenderType)var29;
            VertexConsumer var8 = this.K(var7);
            Object var31 = var8;
            if (var4 == 0) {
               if (var8 == null) {
                  return null;
               }

               var31 = var3[2];
            }

            ((CustomGeometryRenderer)var31).render(((PoseStack)var3[0]).last(), var8);
            return null;
         case 4:
            return a(-3868, -17647);
         case 5:
            return System.identityHashCode(this);
         case 6:
            return var1 == var3[0];
         default:
            return null;
      }
   }

   public static List<BakedQuad> z(Object var0) {
      return ((ItemQuads)var0).all();
   }

   public static SubmitNodeCollector V(SubmitNodeCollector var0) {
      x6 var4 = null;
      int var1;
      x6 var2;
      x6 var5;
      label54: {
         label55: {
            label56: {
               label57: {
                  int var10000 = gw.v;
                  var2 = x6.D();
                  var1 = var10000;
                  var4 = var2;
                  if (var1 == 0) {
                     if (var2 == null) {
                        return var0;
                     }

                     var4 = var2;
                     if (var1 != 0) {
                        break label57;
                     }
                  }

                  if (!((x6)var4).isOperational()) {
                     return var0;
                  }

                  var4 = var2;
                  if (var1 != 0) {
                     break label56;
                  }
               }

               if (!((x6)var4).c()) {
                  return var0;
               }

               var4 = var2;
               if (var1 != 0) {
                  break label55;
               }
            }

            if (((x6)var4).x()) {
               return var0;
            }

            var5 = var2;
            if (var1 != 0) {
               break label54;
            }

            var4 = var2.T.getValue();
         }

         if (!(Boolean)var4) {
            return var0;
         }

         var5 = var2;
      }

      k1.a var3 = var5.w();
      Object var6 = var3;
      if (var1 == 0) {
         if (var3 == null) {
            return var0;
         }

         var6 = x(var0, var2, var3, true);
      }

      return (SubmitNodeCollector)var6;
   }

   private static Object x(OrderedSubmitNodeCollector var0, x6 var1, k1.a var2, boolean var3) {
      Class<SubmitNodeCollector> var4 = var3 ? SubmitNodeCollector.class : OrderedSubmitNodeCollector.class;
      return Proxy.newProxyInstance(var4.getClassLoader(), new Class[]{var4}, (var3x, var4x, var5) -> {
         int var6 = gw.v;
         Method var10000 = var4x;
         if (var6 == 0) {
            if (var4x.isDefault()) {
               return InvocationHandler.invokeDefault(var3x, var4x, var5);
            }

            var10000 = var4x;
         }

         if (var6 == 0) {
            if (var10000.getName().equals(a(-3871, 19811))) {
               return x(((SubmitNodeCollector)var0).order((Integer)var5[0]), var1, var2, false);
            }

            var10000 = var4x;
         }

         if (var6 != 0) {
            return var10000;
         }

         if (var10000.getName().equals(a(-3862, 30006))) {
            PoseStack var7 = (PoseStack)var5[0];
            int var8 = (Integer)var5[2];
            int var9 = (Integer)var5[3];
            int[] var10 = (int[])((int[])var5[5]).clone();
            List var11 = List.copyOf(z(var5[6]));
            LinkedHashMap var12 = new LinkedHashMap();

            for (BakedQuad var14 : var11) {
               Object var15 = (Object)var14.materialInfo().itemRenderType().state.textures.get(a(-3892, 26286));
               if (var6 == 0) {
                  if (var15 == null) {
                     return var4x.invoke(var0, var5);
                  }

                  var12.computeIfAbsent(MinecraftPrivateAccess.textureLocation(var15), var0xx -> new ArrayList<>()).add(var14);
               }

               if (var6 != 0) {
                  break;
               }
            }

            double var23 = var7.last().pose().m30();
            double var24 = var7.last().pose().m31();
            double var17 = var1.N.getValue();

            for (Entry var20 : var12.entrySet()) {
               List var21 = List.copyOf((Collection)var20.getValue());
               var0.submitCustomGeometry(var7, v((Identifier)var20.getKey(), var2, true), (var12x, var13) -> {
                  QuadInstance var15x = new QuadInstance();
                  var15x.setLightCoords(var8);
                  int var10000x = gw.v;
                  var15x.setOverlayCoords(var9);
                  k1.r var16 = new k1.r(var13, var2, mk.W, var17, var23, var24, var1);
                  Iterator var17x = var21.iterator();
                  int var14x = var10000x;

                  while (var17x.hasNext()) {
                     BakedQuad var18;
                     int var10001;
                     label28: {
                        label36: {
                           var18 = (BakedQuad)var17x.next();
                           int var19 = var18.materialInfo().tintIndex();
                           var10001 = var19;
                           if (var14x == 0) {
                              if (var19 < 0) {
                                 break label36;
                              }

                              var10001 = var19;
                           }

                           if (var14x != 0) {
                              break label28;
                           }

                           if (var10001 < var10.length) {
                              var10001 = var10[var19];
                              break label28;
                           }
                        }

                        var10001 = -1;
                     }

                     var15x.setColor(var10001);
                     var16.putBakedQuad(var12x, var18, var15x);
                     if (var14x != 0) {
                        break;
                     }
                  }
               });
               if (var6 != 0) {
                  break;
               }
            }

            return null;
         } else {
            try {
               return var4x.invoke(var0, var5);
            } catch (InvocationTargetException var22) {
               throw var22.getCause();
            }
         }
      });
   }

   public static boolean a(ModelPart var0, PoseStack var1, SubmitNodeCollector var2, RenderType var3, int var4, int var5, UvMapping var6) {

      com.larpclient.k1.a var19 = null;
      int var29 = 0;
      int var7;
      x6 var8;
      Object var17;
      label81: {
         int var10000 = gw.v;
         var8 = x6.D();
         var7 = var10000;
         x6 var15 = var8;
         if (var7 == 0) {
            if (var8 == null) {
               return false;
            }

            var15 = var8;
         }

         boolean var16 = var15.isOperational();
         if (var7 != 0) {
            return var16;
         }

         if (var16) {
            var16 = var8.c();
            if (var7 != 0) {
               return var16;
            }

            if (var16) {
               var16 = var8.Y.getValue();
               if (var7 != 0) {
                  return var16;
               }

               if (var16) {
                  var17 = var8;
                  if (var7 != 0) {
                     break label81;
                  }

                  if (var8.x()) {
                     var16 = rl.c();
                     if (var7 != 0) {
                        return var16;
                     }

                     if (!var16) {
                        return false;
                     }
                  }

                  var17 = var3.state.textures.get(a(-3889, -23780));
                  break label81;
               }
            }
         }

         return false;
      }

      Object var9 = (Object)var17;
      if (var9 == null) {
         return false;
      }

      label33: {
         x6 var18 = var8;
         if (var7 == 0) {
            if (var8.w() == null) {
               var19 = ((k1.a)null).p;
               break label33;
            }

            var18 = var8;
         }

         var19 = var18.w();
      }

      k1.a var10 = var19;
      double var11 = var1.last().pose().m31();
      double var13 = var1.last().pose().m30();
      var2.submitCustomGeometry(var1, v(MinecraftPrivateAccess.textureLocation(var9), var10, true), (var10x, var11x) -> {
         int var10000x = gw.v;
         long var13x = q2.W();
         PoseStack var15x = new PoseStack();
         var15x.last().set(var10x);
         int var12 = var10000x;
         VertexConsumer var16x = new k1.r(var11x, var10, mk.W, var8.P(), var13, var11, var8);
         if (var12 == 0) {
            if (var6 != null) {
               var16x = var6.wrap(var16x);
            }

            boolean var21x = false /* VF: Semaphore variable */;

            short var10001;
            label65: {
               try {
                  var21x = true;
                  var0.render(var15x, var16x, var4, var5);
                  var29 = -3901;
                  var10001 = -10753;
                  var21x = false;
                  break label65;
               } catch (RuntimeException var22x) {
                  label49: {
                     gw.f(a(-3896, -20611), a(-3878, 17736), var22x);
                     x6 var28 = var8;
                     if (var12 == 0) {
                        if (var8.x()) {
                           rl.H(var22x);
                           if (var12 == 0) {
                              var21x = false;
                              break label49;
                           }
                        }

                        var28 = var8;
                     }

                     var28.disable();
                     var21x = false;
                  }
               } finally {
                  if (var21x) {
                     q2.h(a(-3896, -20611), var13x);
                  }
               }

               q2.h(a(-3896, -20611), var13x);
               return;
            }

            q2.h(a(var29, var10001), var13x);
         }
      });
      return true;
   }

   public static VertexConsumer E(g6 var0, k1.a var1) {
      k1 var3;
      label25: {
         int var2 = gw.v;
         int var10000 = (com.larpclient.DecompiledValues.integer(Z(var1)));
         if (var2 == 0) {
            if (var10000 == 0) {
               throw new IllegalArgumentException("World surfaces use chams styles, not " + var1);
            }

            var3 = O;
            if (var2 != 0) {
               break label25;
            }

            var10000 = O.v;
         }

         if (var10000 == bk.U) {
            return var0.M(v(m, var1, false));
         }

         w();
         var3 = O;
      }

      var3.v = bk.U;
      return var0.M(v(m, var1, false));
   }

   public static void o(
      VertexConsumer var0,
      Pose var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      double var12,
      double var14,
      double var16,
      double var18
   ) {
      var0.addVertex(var1, var2, var3, var4);
      var0.setColor(gb.b(var10, var12));
      var0.setUv(var5, var6);
      var0.setUv1(var11 >> 8 & 65535, var11 & 0xFF | (int)Math.round(Math.clamp(var14, 0.0, 1.0) * 255.0) << 8);
      var0.setUv2(Math.floorMod((long)(var18 * 4096.0), 4096), (int)Math.round(var16 * 256.0));
      var0.setNormal(var1, var7, var8, var9);
   }

   public static int r(g6 var0, Pose var1, k1.a var2, AABB var3, int var4) {
      int var5;
      label87: {
         k1 var14;
         label90: {
            var5 = gw.v;
            int var10000 = (com.larpclient.DecompiledValues.integer(K(var2)));
            if (var5 == 0) {
               if (var10000 == 0) {
                  throw new IllegalArgumentException("Surface boxes use mask materials, not " + var2);
               }

               var14 = O;
               if (var5 != 0) {
                  break label90;
               }

               var10000 = O.v;
            }

            if (var10000 == bk.U) {
               break label87;
            }

            w();
            var14 = O;
         }

         var14.v = bk.U;
      }

      k1.r var6 = new k1.r(var0.M(z(m, var2, true, false)), var2, var4, 1.0, var3.minX, var3.minY, null);
      float var7 = (float)var3.minX;
      float var8 = (float)var3.minY;
      float var9 = (float)var3.minZ;
      float var10 = (float)var3.maxX;
      float var11 = (float)var3.maxY;
      float var12 = (float)var3.maxZ;
      int var13 = m5.k(var3);
      int var15 = var13;
      byte var10001 = 1;
      if (var5 == 0) {
         if ((var13 & 1) != 0) {
            l(var6, var1, 0.0F, -1.0F, 0.0F, var7, var8, var9, var10, var8, var9, var10, var8, var12, var7, var8, var12);
         }

         var15 = var13;
         var10001 = 2;
      }

      label92: {
         label93: {
            label94: {
               label95: {
                  if (var5 == 0) {
                     if ((var15 & var10001) != 0) {
                        l(var6, var1, 0.0F, 1.0F, 0.0F, var7, var11, var9, var7, var11, var12, var10, var11, var12, var10, var11, var9);
                     }

                     var15 = var13;
                     if (var5 != 0) {
                        break label95;
                     }

                     var10001 = 4;
                  }

                  if ((var15 & var10001) != 0) {
                     l(var6, var1, 0.0F, 0.0F, -1.0F, var7, var8, var9, var7, var11, var9, var10, var11, var9, var10, var8, var9);
                  }

                  var15 = var13;
                  if (var5 != 0) {
                     break label94;
                  }

                  var15 = var13 & 8;
               }

               if (var15 != 0) {
                  l(var6, var1, 0.0F, 0.0F, 1.0F, var7, var8, var12, var10, var8, var12, var10, var11, var12, var7, var11, var12);
               }

               var15 = var13;
               var10001 = 16;
               if (var5 != 0) {
                  break label93;
               }

               var15 = var13 & 16;
            }

            if (var15 != 0) {
               l(var6, var1, -1.0F, 0.0F, 0.0F, var7, var8, var9, var7, var8, var12, var7, var11, var12, var7, var11, var9);
            }

            var15 = var13;
            if (var5 != 0) {
               break label92;
            }

            var10001 = 32;
         }

         if ((var15 & var10001) != 0) {
            l(var6, var1, 1.0F, 0.0F, 0.0F, var10, var8, var9, var10, var11, var9, var10, var11, var12, var10, var8, var12);
         }

         var15 = (com.larpclient.DecompiledValues.integer(O.q));
      }

      if (var5 == 0) {
         if (var15 != 0) {
            O.Z();
         }

         var15 = Integer.bitCount(var13);
      }

      return var15;
   }

   private static void l(
      VertexConsumer var0,
      Pose var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16
   ) {
      z(var0, var1, var5, var6, var7, 0.0F, 0.0F, var2, var3, var4);
      z(var0, var1, var8, var9, var10, 1.0F, 0.0F, var2, var3, var4);
      z(var0, var1, var11, var12, var13, 1.0F, 1.0F, var2, var3, var4);
      z(var0, var1, var14, var15, var16, 0.0F, 1.0F, var2, var3, var4);
   }

   private static void z(VertexConsumer var0, Pose var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      var0.addVertex(var1, var2, var3, var4);
      var0.setColor(-1);
      var0.setUv(var5, var6);
      var0.setUv1(0, 0);
      var0.setUv2(240, 240);
      var0.setNormal(var1, var7, var8, var9);
   }

   public static void b() {
      v(Identifier.fromNamespaceAndPath(a(-3881, 6709), a(-3895, 24745)), ((k1.a)null).K, true);
   }

   public static boolean N(k1.a var0) {
      int var1 = gw.v;
      k1.a var10000 = var0;
      if (var1 == 0) {
         if (var0 == ((k1.a)null).K) {
            return true;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == ((k1.a)null).h) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == ((k1.a)null).m;
   }

   public static boolean Z(k1.a var0) {
      return T.contains(var0);
   }

   public static boolean J(k1.a var0) {
      return U.contains(var0);
   }

   public static boolean W(k1.a var0) {
      int var1 = gw.v;
      k1.a var10000 = var0;
      if (var1 == 0) {
         if (var0 == ((k1.a)null).Q) {
            return true;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == ((k1.a)null).a) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == ((k1.a)null).E;
   }

   public static void l(int var0, double var1, double var3) {
      int var10000 = gw.v;
      O.j = var0;
      int var5 = var10000;
      k1 var6 = O;
      double var10001 = var1;
      if (var5 == 0) {
         O.G = Math.clamp(var1, 0.05, 4.0);
         var6 = O;
         var10001 = Double.isFinite(var3) ? var3 - Math.floor(var3) : 0.0;
      }

      var6.J = var10001;
   }

   private static boolean K(k1.a var0) {
      int var1 = gw.v;
      k1.a var10000 = var0;
      if (var1 == 0) {
         if (var0 == ((k1.a)null).Z) {
            return true;
         }

         var10000 = var0;
      }

      boolean var2 = J(var10000);
      return var1 != 0 ? var2 : var2;
   }

   private VertexConsumer z(Identifier var1) {
      boolean var2 = K(this.e);
      return new k1.r(
         this.W.M(z(var1, this.e, var2 || this.b && !this.z && this.e != ((k1.a)null).h && this.e != ((k1.a)null).m, !var2)), this.e, this.R, this.F, this.p, this.y, this.c
      );
   }

   static boolean V(k1.a var0, boolean var1, boolean var2) {
      int var3 = gw.v;
      boolean var10000 = var1;
      if (var3 == 0) {
         if (!var1) {
            return false;
         }

         var10000 = var2;
      }

      if (var10000) {
         k1.a var4 = var0;
         if (var3 == 0) {
            if (var0 == ((k1.a)null).U) {
               return true;
            }

            var4 = var0;
         }

         if (var3 == 0) {
            if (var4 == ((k1.a)null).S) {
               return true;
            }

            var4 = var0;
         }

         if (var3 == 0) {
            if (var4 == ((k1.a)null).p) {
               return true;
            }

            var4 = var0;
         }

         if (var3 == 0) {
            if (var4 == ((k1.a)null).w) {
               return true;
            }

            var4 = var0;
         }

         label68: {
            if (var3 == 0) {
               if (var4 == ((k1.a)null).K) {
                  return true;
               }

               var4 = var0;
               if (var3 != 0) {
                  break label68;
               }
            }

            if (!Z(var4)) {
               return false;
            }

            var4 = var0;
         }

         if (var4 != ((k1.a)null).F) {
            return true;
         }
      }

      return false;
   }

   private VertexConsumer K(RenderType var1) {
      int var2 = gw.v;
      Object var10000 = var1;
      if (var2 == 0) {
         if (var1.pipeline() == RenderPipelines.GLINT) {
            k1 var4 = this;
            if (var2 == 0) {
               if (!V(this.e, this.b, this.Y)) {
                  return null;
               }

               var4 = this;
            }

            return var4.W.M(var1);
         }

         var10000 = var1.state.textures.get(a(-3889, -23780));
      }

      Object var3 = (Object)var10000;
      return var3 == null ? null : this.z(MinecraftPrivateAccess.textureLocation(var3));
   }

   private static RenderType v(Identifier var0, k1.a var1, boolean var2) {
      return z(var0, var1, var2, true);
   }

   private static RenderType z(Identifier var0, k1.a var1, boolean var2, boolean var3) {
      com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder var15 = null;
      int var10000 = gw.v;
      k1.t var5 = new k1.t(var0, var1, var2, var3);
      int var4 = var10000;
      RenderType var6 = E.get(var5);
      RenderType var12 = var6;
      if (var4 == 0) {
         if (var6 == null) {
            label229: {
               Map var13 = E;
               if (var4 == 0) {
                  if (E.size() < 256) {
                     break label229;
                  }

                  var13 = E;
               }

               var13.clear();
            }

            k1.q var7 = new k1.q(var1, var2);
            RenderPipeline var8 = A.get(var7);
            RenderPipeline var14 = var8;
            if (var4 == 0) {
               if (var8 == null) {
                  boolean var17;
                  label219: {
                     label237: {
                        var15 = RenderPipeline.builder(new Snippet[]{RenderPipelines.GUI_TEXTURED_SNIPPET})
                           .withLocation(
                              Identifier.fromNamespaceAndPath(
                                 a(-3859, -2528), "model_" + var1.name().toLowerCase(Locale.ROOT) + (var2 ? a(-3874, -58) : a(-3891, 23547))
                              )
                           )
                           .withFragmentShader(Identifier.fromNamespaceAndPath(a(-3904, 8780), a(-3882, 19261)))
                           .withVertexShader(Identifier.fromNamespaceAndPath(a(-3904, 8780), a(-3857, -2674)))
                           .withVertexBinding(0, DefaultVertexFormat.ENTITY)
                           .withDepthStencilState(new DepthStencilState(var1 == ((k1.a)null).z ? CompareOp.LESS_THAN : CompareOp.GREATER_THAN_OR_EQUAL, var2));
                        k1.a var10001 = var1;
                        if (var4 == 0) {
                           if (var1 == ((k1.a)null).M) {
                              break label237;
                           }

                           var10001 = var1;
                        }

                        var17 = K(var10001);
                        if (var4 != 0) {
                           break label219;
                        }

                        if (!var17) {
                           var17 = true;
                           break label219;
                        }
                     }

                     var17 = false;
                  }

                  Builder var9 = var15.withCull(var17);
                  k1.a var16 = var1;
                  if (var4 == 0) {
                     if (K(var1)) {
                        var9.withColorTargetState(ColorTargetState.DEFAULT);
                        var9.withShaderDefine(a(-3888, -31470));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (J(var16)) {
                        var9.withShaderDefine(a(-3903, 27669));
                        var9.withShaderDefine("FX_" + var1.name().substring(a(-3899, -3413).length()));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (N(var16)) {
                        var9.withShaderDefine(a(-3900, 24842));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (var16 == ((k1.a)null).h) {
                        var9.withShaderDefine(a(-3886, -9028));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (var16 == ((k1.a)null).m) {
                        var9.withShaderDefine(a(-3864, -14069));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (var16 == ((k1.a)null).h) {
                        var9.withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.RGBA16_FLOAT, 15));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (var16 == ((k1.a)null).U) {
                        var9.withShaderDefine(a(-3858, 20106));
                     }

                     var16 = var1;
                  }

                  label198: {
                     label197: {
                        label238: {
                           if (var4 == 0) {
                              if (var16 == ((k1.a)null).M) {
                                 break label238;
                              }

                              var16 = var1;
                           }

                           if (var4 == 0) {
                              if (var16 == ((k1.a)null).j) {
                                 break label238;
                              }

                              var16 = var1;
                           }

                           if (var4 == 0) {
                              if (var16 == ((k1.a)null).A) {
                                 break label238;
                              }

                              var16 = var1;
                           }

                           if (var4 != 0) {
                              break label198;
                           }

                           if (var16 != ((k1.a)null).z) {
                              break label197;
                           }
                        }

                        var9.withShaderDefine(a(-3894, -15523));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (var16 == ((k1.a)null).S) {
                        var9.withShaderDefine(a(-3902, -18024));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (var16 == ((k1.a)null).M) {
                        var9.withShaderDefine(a(-3861, 20947));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (Z(var16)) {
                        var9.withShaderDefine(a(-3867, 10858));
                        var9.withShaderDefine("STYLE_" + var1.name().substring(a(-3875, 5014).length()));
                     }

                     var16 = var1;
                  }

                  label171: {
                     label170: {
                        label239: {
                           if (var4 == 0) {
                              if (var16 == ((k1.a)null).A) {
                                 break label239;
                              }

                              var16 = var1;
                           }

                           if (var4 != 0) {
                              break label171;
                           }

                           if (var16 != ((k1.a)null).z) {
                              break label170;
                           }
                        }

                        var9.withShaderDefine(a(-3841, 3855));
                     }

                     var16 = var1;
                  }

                  label158: {
                     label157: {
                        label240: {
                           if (var4 == 0) {
                              if (var16 == ((k1.a)null).i) {
                                 break label240;
                              }

                              var16 = var1;
                           }

                           if (var4 != 0) {
                              break label158;
                           }

                           if (var16 != ((k1.a)null).q) {
                              break label157;
                           }
                        }

                        var9.withShaderDefine(a(-3869, -10498));
                     }

                     var16 = var1;
                  }

                  if (var4 == 0) {
                     if (var16 == ((k1.a)null).q) {
                        var9.withShaderDefine(a(-3842, -17613));
                     }

                     var8 = var9.build();
                     bg.V(var8);
                     A.put(var7, var8);
                  }

                  gw.C(a(-3870, 22282), a(-3865, -2861), var1);
               }

               var14 = var8;
            }

            RenderSetupBuilder var11 = RenderSetup.builder(var14).withTexture(a(-3889, -23780), var0);
            if (var3) {
               var11.sortOnUpload();
            }

            RenderType var10 = RenderType.create("larp_model_" + var1 + (var3 ? "" : a(-3860, 12526)), var11.createRenderSetup());
            E.put(var5, var10);
            return var10;
         }

         var12 = var6;
      }

      return var12;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum a {
      w(),
      p(),
      S(),
      j(),
      U(),
      M(),
      A(),
      z(),
      i(),
      q(),
      K(),
      h(),
      m(),
      Z(),
      c(),
      s(),
      I(),
      u(),
      g(),
      b(),
      F(),
      Q(),
      a(),
      W(),
      V(),
      E();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   private record q(k1.a material, boolean depthWrite) {
   }

   static final class r implements VertexConsumer {
      private final VertexConsumer S;
      private final k1.a F;
      private final int b;
      private final double P;
      private final double Z;
      private final double t;
      private final boolean a;
      private final boolean M;
      private final boolean O;
      private final boolean U;
      private final boolean H;
      private final boolean K;
      private final int u;
      private final int I;
      private final int s;
      private final int C;
      private final int h;
      private final int B;
      private final int W;
      private final int w;
      private final int R;
      private final double X;
      private final double o;
      private final double e;
      private final int n;
      private float N;
      private float r;
      private int T;
      private int y;
      private static  String[] c;
      private static  String[] d;

      r(VertexConsumer var1, k1.a var2, int var3, double var4, double var6, double var8, x6 var10) {

      double var27 = 0;
      boolean var25 = false;
      double var31 = 0;
      boolean var32 = false;

         int var10000 = gw.v;
         super();
         int var11 = var10000;
         this.y = -1;
         this.S = var1;
         this.F = var2;
         this.b = var3;
         this.P = var4;
         this.Z = var6;
         this.t = var8;
         this.U = k1.N(var2) && var10 != null;
         this.u = rl.S();
         this.I = (com.larpclient.DecompiledValues.integer(rl.n()));
         this.X = this.U ? rl.M(var10) : 0.0;
         this.H = k1.Z(var2) && var10 != null;
         var10000 = (com.larpclient.DecompiledValues.integer(this.H));
         if (var11 == 0) {
            var10000 = this.H ? var10.P() : 0;
         }

         int var12 = var10000;
         k1.r var15 = this;
         int var10001 = var12;
         if (var11 == 0) {
            this.s = var12 >> 8 & 65535;
            var15 = this;
            var10001 = this.H ? var12 & 0xFF | (int)Math.round(var10.B.getValue() * 255.0) << 8 : 0;
         }

         label236: {
            var15.C = var10001;
            Object var19 = this;
            if (var11 == 0) {
               if (!this.H) {
                  var10001 = 0;
                  break label236;
               }

               var19 = var10.u.getValue();
            }

            var10001 = (int)Math.round((Double)var19 * 256.0);
         }

         this.h = var10001;
         k1.r var16 = this;
         var10001 = (com.larpclient.DecompiledValues.integer(k1.J(var2)));
         if (var11 == 0) {
            this.K = com.larpclient.DecompiledValues.bool(var10001);
            var16 = this;
            var10001 = this.K ? k1.O.j >> 8 & 65535 : 0;
         }

         var16.B = var10001;
         var10001 = (com.larpclient.DecompiledValues.integer(this.K));
         if (var11 == 0) {
            var10001 = this.K ? k1.O.j & 0xFF : 0;
         }

         this.W = var10001;
         var10001 = (com.larpclient.DecompiledValues.integer(this.K));
         if (var11 == 0) {
            var10001 = this.K ? (int)Math.round(k1.O.G * 256.0) : 0;
         }

         this.w = var10001;
         var10001 = (com.larpclient.DecompiledValues.integer(this.K));
         if (var11 == 0) {
            var10001 = this.K ? (int)Math.min(4095L, Math.round(k1.O.J * 4096.0)) : 0;
         }

         label219: {
            label253: {
               this.R = var10001;
               this.a = var2 == ((k1.a)null).U && var10 != null;
               var25 = this.a;
               if (var11 == 0) {
                  if (!this.a) {
                     break label253;
                  }

                  var25 = var10.y.b("Horizontal");
               }

               if (var11 != 0) {
                  break label219;
               }

               if (var25) {
                  var25 = true;
                  break label219;
               }
            }

            var25 = false;
         }

         label208: {
            this.M = var25;
            Object var26 = this;
            if (var11 == 0) {
               if (!this.a) {
                  var27 = 0.0;
                  break label208;
               }

               var26 = var10.V.getValue();
            }

            var27 = (Double)var26;
         }

         label254: {
            this.o = var27;
            k1.r var28 = this;
            if (var11 == 0) {
               if (this.H) {
                  var31 = pt.S() * var10.S.getValue() % 1.0;
                  break label254;
               }

               var28 = this;
            }

            label196: {
               boolean var29 = var28.a;
               if (var11 == 0) {
                  if (!var28.a) {
                     break label196;
                  }

                  var29 = var10.y.b("Static");
               }

               if (!var29) {
                  double var30 = pt.S() * var10.w.getValue();
                  byte var10002 = (byte)(com.larpclient.DecompiledValues.byteValue(var10.y.b("Upward")));
                  if (var11 == 0) {
                     var10002 = (byte)(var10002 != 0 ? -1 : 1);
                  }

                  var31 = var30 * var10002 % 1.0;
                  break label254;
               }
            }

            var31 = 0.0;
         }

         this.e = var31;
         var32 = this.a;
         label188:
         if (var11 == 0) {
            if (!this.a) {
               var32 = this.U;
               if (var11 != 0) {
                  break label188;
               }

               if (!this.U) {
                  var32 = this.H;
                  if (var11 != 0) {
                     break label188;
                  }

                  if (!this.H) {
                     var32 = this.K;
                     if (var11 != 0) {
                        break label188;
                     }

                     label180:
                     if (!this.K) {
                        k1.a var33 = var2;
                        if (var11 == 0) {
                           if (var2 == ((k1.a)null).M) {
                              break label180;
                           }

                           var33 = var2;
                        }

                        if (var11 == 0) {
                           if (var33 == ((k1.a)null).j) {
                              break label180;
                           }

                           var33 = var2;
                        }

                        if (var11 == 0) {
                           if (var33 == ((k1.a)null).A) {
                              break label180;
                           }

                           var33 = var2;
                        }

                        if (var11 == 0) {
                           if (var33 == ((k1.a)null).Z) {
                              break label180;
                           }

                           var33 = var2;
                        }

                        if (var33 != ((k1.a)null).z) {
                           var32 = false;
                           break label188;
                        }
                     }
                  }
               }
            }

            var32 = true;
         }

         label256: {
            this.O = var32;
            k1.r var17 = this;
            if (var11 == 0) {
               if (this.a) {
                  var10000 = 0xFF000000 | (int)(var10.i.getValue() * 255.0) << 16 | (int)(var10.l.getValue() * 255.0) << 8;
                  break label256;
               }

               var17 = this;
            }

            if (var11 == 0) {
               if (var17.U) {
                  var10000 = rl.B(var10, 1.0);
                  break label256;
               }

               var17 = this;
            }

            var10000 = (com.larpclient.DecompiledValues.integer(var17.H));
            if (var11 == 0) {
               var10000 = var17.H != false ? var10.y() : var3;
            }
         }

         int var13 = var10000;
         this.n = gb.b(var13, var4);
         if (var11 != 0) {
            Module.Z = !Module.Z;
         }
      }

      public VertexConsumer addVertex(float var1, float var2, float var3) {
         label30: {
            k1.r var7;
            label33: {
               int var10000 = gw.v;
               this.N = var1;
               int var4 = var10000;
               this.r = var2;
               k1 var5 = k1.O;
               boolean var6 = var5.q;
               if (var4 == 0) {
                  if (var5.q) {
                     var5.I = Math.min(var5.I, var1);
                     var5.L = Math.max(var5.L, var1);
                     var5.N = Math.min(var5.N, var2);
                     var5.s = Math.max(var5.s, var2);
                     var5.B = Math.min(var5.B, var3);
                     var5.i = Math.max(var5.i, var3);
                  }

                  var7 = this;
                  if (var4 != 0) {
                     break label33;
                  }

                  var6 = this.U;
               }

               if (!var6) {
                  if (var4 != 0) {
                     return this;
                  }

                  if (!this.K) {
                     break label30;
                  }
               }

               var7 = this;
            }

            var7.y++;
         }

         this.S.addVertex(var1, var2, var3);
         return this;
      }

      public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
         return this.setColor(var4 << 24 | var1 << 16 | var2 << 8 | var3);
      }

      public VertexConsumer setColor(int var1) {
      double var10 = 0;
      int var11 = 0;
         int var2;
         int var3;
         k1.r var10000;
         label116: {
            label119: {
               var3 = this.T;
               var2 = gw.v;
               var10000 = this;
               if (var2 == 0) {
                  if (this.U) {
                     var3 = (int)(this.X * 4096.0);
                     if (var2 == 0) {
                        break label119;
                     }
                  }

                  var10000 = this;
               }

               if (var2 == 0) {
                  if (var10000.H) {
                     var3 = (int)(this.e * 4096.0);
                     if (var2 == 0) {
                        break label119;
                     }
                  }

                  var10000 = this;
               }

               if (var2 == 0) {
                  if (var10000.K) {
                     var3 = this.R;
                     if (var2 == 0) {
                        break label119;
                     }
                  }

                  var10000 = this;
               }

               if (var2 != 0) {
                  break label116;
               }

               if (var10000.a) {
                  label94: {
                     var10000 = this;
                     if (var2 == 0) {
                        if (this.M) {
                           var10 = this.N - this.Z;
                           break label94;
                        }

                        var10000 = this;
                     }

                     var10 = var10000.r - this.t;
                  }

                  double var4 = var10;
                  double var6 = var4 * this.o + this.e;
                  var3 = Math.clamp(Math.round(var6 * 4096.0), -32768, 32767);
               }
            }

            var10000 = this;
         }

         label86: {
            int var8 = var10000.y & 3;
            var11 = var8;
            if (var2 == 0) {
               if (var8 == 2) {
                  var11 = 3;
                  break label86;
               }

               var11 = var8;
            }

            if (var2 == 0) {
               var11 = var11 == 3 ? 2 : var8;
            }
         }

         int var13;
         label120: {
            int var5 = var11;
            k1.r var10002 = this;
            if (var2 == 0) {
               if (this.U) {
                  var13 = var5;
                  break label120;
               }

               var10002 = this;
            }

            if (var2 == 0) {
               if (var10002.H) {
                  var13 = this.h;
                  break label120;
               }

               var10002 = this;
            }

            if (var2 == 0) {
               if (!var10002.K) {
                  var13 = 0;
                  break label120;
               }

               var10002 = this;
            }

            var13 = var10002.w << 2 | var5;
         }

         int var12;
         label121: {
            this.S.setUv2(var3, var13);
            k1.r var10001 = this;
            if (var2 == 0) {
               if (this.O) {
                  var12 = this.n;
                  break label121;
               }

               var10001 = this;
            }

            var12 = gb.b(var10001.F == ((k1.a)null).w ? var1 : gb.o(var1, this.b, 0.85), this.P);
         }

         this.S.setColor(var12);
         return this;
      }

      public VertexConsumer setUv(float var1, float var2) {
         this.S.setUv(var1, var2);
         return this;
      }

      public VertexConsumer setUv1(int var1, int var2) {
         int var3 = gw.v;
         VertexConsumer var10000 = this;
         if (var3 == 0) {
            if (this.K) {
               int var4 = Math.clamp(Math.round((this.r - this.t) * 32.0), 0, 255);
               this.S.setUv1(this.B, this.W | var4 << 8);
               return this;
            }

            var10000 = this.S;
         }

         int var5;
         label54: {
            k1.r var10001 = this;
            if (var3 == 0) {
               if (this.U) {
                  var5 = this.u;
                  break label54;
               }

               var10001 = this;
            }

            if (var3 == 0) {
               if (!var10001.H) {
                  var5 = var1;
                  break label54;
               }

               var10001 = this;
            }

            var5 = var10001.s;
         }

         int var6;
         label55: {
            k1.r var10002 = this;
            if (var3 == 0) {
               if (this.U) {
                  var6 = this.I;
                  break label55;
               }

               var10002 = this;
            }

            if (var3 == 0) {
               if (!var10002.H) {
                  var6 = var2;
                  break label55;
               }

               var10002 = this;
            }

            var6 = var10002.C;
         }

         var10000.setUv1(var5, var6);
         return this;
      }

      public VertexConsumer setUv3(float var1, float var2) {
         return this;
      }

      public VertexConsumer setUv2(int var1, int var2) {
         return this;
      }

      public VertexConsumer setNormal(float var1, float var2, float var3) {
         this.S.setNormal(var1, var2, var3);
         return this;
      }

      public VertexConsumer setLineWidth(float var1) {
         return this;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private record t(Identifier texture, k1.a material, boolean depthWrite, boolean sorted) {
   }
}
