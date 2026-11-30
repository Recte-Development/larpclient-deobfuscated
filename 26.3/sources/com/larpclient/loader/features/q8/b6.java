package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.k_;
import com.larpclient.q2;
import com.larpclient.sw;
import com.larpclient.loader.f_;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class b6 implements f_ {
   static final float j = 0.033333335F;
   static final float u = 0.1F;
   static final float f = 0.03F;
   static final float t = 60.0F;
   private static  RenderPipeline m;
   private static  RenderPipeline g;
   private static  RenderPipeline Y;
   private final sw q = new sw();
   private final sw k = new sw(GpuFormat.RGBA16_FLOAT);
   private GpuBuffer A;
   private int i = -1;
   private int C;
   private int S;
   private int p;
   private boolean N;
   private boolean X;
   private boolean G;
   private long a;
   private float r;
   private float w;
   private float z;
   private float y;
   private static  String[] b;
   private static  String[] c;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render(String var1, float var2, String var3, float var4) {
      float var70 = 0;
      int var71 = 0;
      RenderPass var74 = null;
      int var10000 = __$h.e;
      Minecraft var6 = Minecraft.getInstance();
      int var5 = var10000;
      b6 var68 = this;
      if (var5 == 0) {
         if (this.i != com.larpclient.bk.U) {
            this.close();
            this.N = false;
            this.i = com.larpclient.bk.U;
         }

         var68 = this;
      }

      if (!var68.N) {
         Camera var7;
         long var8;
         float var10;
         float var11;
         float var12;
         int var13;
         label458: {
            float var14;
            float var15;
            label457: {
               var7 = var6.gameRenderer.mainCamera();
               var8 = System.nanoTime();
               var10 = this.G ? (float)(var8 - this.a) / 1.0E9F : 0.0F;
               var11 = var7.yRot();
               var12 = var7.xRot();
               var13 = System.identityHashCode(var6.level) * 31 + System.identityHashCode(var7.entity());
               var14 = Mth.wrapDegrees(var11 - this.r);
               var15 = var12 - this.w;
               if (var5 == 0) {
                  label439:
                  if (this.G) {
                     label466: {
                        var10000 = var13;
                        if (var5 == 0) {
                           if (var13 != this.p) {
                              break label439;
                           }

                           var70 = var10;
                           if (var5 != 0) {
                              break label466;
                           }

                           float var78;
                           var10000 = (var78 = var10 - 0.0F) == 0.0F ? 0 : (var78 < 0.0F ? -1 : 1);
                        }

                        if (var10000 <= 0) {
                           break label439;
                        }

                        var70 = var10;
                     }

                     label468: {
                        float var10001 = 0.25F;
                        if (var5 == 0) {
                           if (var70 > 0.25F) {
                              break label439;
                           }

                           var70 = Math.abs(var14);
                           if (var5 != 0) {
                              break label468;
                           }

                           var10001 = 60.0F;
                        }

                        if (var70 > var10001) {
                           break label439;
                        }

                        var70 = Math.abs(var15);
                     }

                     if (!(var70 > 60.0F)) {
                        break label457;
                     }
                  }

                  this.z = this.y = 0.0F;
                  this.X = false;
               }

               if (var5 == 0) {
                  break label458;
               }
            }

            this.z = u(this.z, var14 / var10, var10);
            this.y = u(this.y, var15 / var10, var10);
         }

         boolean var16;
         float var17;
         label426: {
            this.G = true;
            this.p = var13;
            this.a = var8;
            this.r = var11;
            this.w = var12;
            var16 = var1.equals(a(-8534, 25141));
            var17 = var2 * 0.033333335F;
            if (var5 == 0) {
               if (var16) {
                  this.q.close();
                  this.X = this.X & this.k.q != null;
                  if (var5 == 0) {
                     break label426;
                  }
               }

               this.k.close();
               this.X = false;
            }

            if (Math.max(Math.abs(this.z), Math.abs(this.y)) * var17 < 0.02F) {
               return;
            }
         }

         long var18 = q2.W();
         String var20 = a(-8526, -3413);
         boolean var42 = false /* VF: Semaphore variable */;

         label498: {
            short var75;
            try {
               var42 = true;
               if (this.A == null) {
                  RenderPipeline[] var21 = new RenderPipeline[]{m, g, Y};
                  int var22 = var21.length;
                  int var23 = 0;

                  while (true) {
                     if (var23 < var22) {
                        RenderPipeline var24 = var21[var23];
                        com.larpclient.bg.V(var24);
                        if (var5 != 0) {
                           break;
                        }

                        var23++;
                        if (var5 == 0) {
                           continue;
                        }
                     }

                     this.A = RenderSystem.getDevice().createBuffer(() -> a(-8525, 27061), 136, 96L);
                     break;
                  }

                  gw.C(a(-8529, -22776), a(-8541, -25337), new Object[0]);
               }

               RenderTarget var54 = var6.gameRenderer.mainRenderTarget();
               CommandEncoder var55 = RenderSystem.getDevice().createCommandEncoder();
               float var56 = (float)Math.tan(Math.toRadians(var7.getFov()) / 2.0);
               MemoryStack var57 = MemoryStack.stackPush();

               label365: {
                  try {
                     ByteBuffer var25 = var57.malloc(96);
                     g(var11, var12, var11 - this.z * var17, var12 - this.y * var17).get(var25);
                     var25.position(64);
                     var25.putFloat(var56 * var54.width / Math.max(1, var54.height)).putFloat(var56).putFloat(var4 / 100.0F).putFloat(W(var3));
                     ByteBuffer var72 = var25;
                     float var76 = 1.0F / var54.width;
                     if (var5 == 0) {
                        var72 = var25.putFloat(var76).putFloat(1.0F / var54.height);
                        var76 = this.X ? Z(var10, var2) : 0.0F;
                     }

                     var72.putFloat(var76).putFloat(this.X ? 0.0F : 1.0F);
                     var25.flip();
                     var55.writeToBuffer(this.A.slice(), var25);
                     if (var5 != 0) {
                        break label365;
                     }
                  } catch (Throwable var48) {
                     if (var5 == 0 && var57 != null) {
                        try {
                           var57.close();
                        } catch (Throwable var47) {
                           var48.addSuppressed(var47);
                        }
                     }

                     throw var48;
                  }

                  if (var57 != null) {
                     var57.close();
                  }
               }

               GpuSampler var58 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
               GpuSampler var59 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
               if (var5 == 0) {
                  if (var16) {
                     label405: {
                        label404: {
                           var20 = a(-8536, -23956);
                           var10000 = var54.width;
                           b6 var77 = this;
                           if (var5 == 0) {
                              if (var54.width != this.C) {
                                 break label404;
                              }

                              var10000 = var54.height;
                              var77 = this;
                           }

                           if (var10000 == var77.S) {
                              break label405;
                           }
                        }

                        this.X = false;
                     }

                     this.k.q(var54.width, var54.height, 1, com.larpclient.sw.h.l);
                     this.C = var54.width;
                     this.S = var54.height;
                     RenderPass var26 = var55.createRenderPass(() -> a(-8515, -12791), this.k.l.getColorTextureView(), Optional.empty());

                     label395: {
                        try {
                           k_.x(var26, g);
                           if (var5 != 0) {
                              break label395;
                           }

                           var26.setUniform(a(-8529, -22776), this.A.slice());
                           k_.Q(var26, a(-8520, -11193), var54.getColorTextureView(), var59);
                           k_.Q(var26, a(-8531, -418), this.k.q.getColorTextureView(), var59);
                           k_.Q(var26, a(-8521, 23168), var54.getDepthTextureView(), var59);
                           var26.draw(3, 1, 0, 0);
                        } catch (Throwable var51) {
                           if (var5 == 0 && var26 != null) {
                              try {
                                 var26.close();
                              } catch (Throwable var46) {
                                 var51.addSuppressed(var46);
                              }
                           }

                           throw var51;
                        }

                        if (var26 != null) {
                           var26.close();
                        }
                     }

                     TextureTarget var60 = this.k.l;
                     this.k.l = this.k.q;
                     this.k.q = var60;
                     this.X = true;
                     var20 = a(-8528, 14262);
                     RenderPass var27 = var55.createRenderPass(() -> a(-8523, -19346), var54.getColorTextureView(), Optional.empty());

                     label388: {
                        label474: {
                           try {
                              k_.x(var27, Y);
                              var74 = var27;
                              if (var5 != 0) {
                                 break label474;
                              }

                              k_.Q(var27, a(-8531, -418), var60.getColorTextureView(), var59);
                              k_.Q(var27, a(-8521, 23168), var54.getDepthTextureView(), var59);
                              var27.draw(3, 1, 0, 0);
                           } catch (Throwable var50) {
                              if (var5 == 0 && var27 != null) {
                                 try {
                                    var27.close();
                                 } catch (Throwable var45) {
                                    var50.addSuppressed(var45);
                                 }
                              }

                              throw var50;
                           }

                           if (var27 == null) {
                              break label388;
                           }

                           var74 = var27;
                        }

                        var74.close();
                     }

                     if (var5 == 0) {
                        var42 = false;
                        break label498;
                     }
                  }

                  var20 = a(-8542, 5788);
                  this.q.q(var54.width, var54.height, 1, com.larpclient.sw.h.Q);
                  com.larpclient.bk.D(com.larpclient.bg.Q, var54, this.q.q);
               }

               RenderPass var61 = var55.createRenderPass(() -> a(-8544, -25513), var54.getColorTextureView(), Optional.empty());

               try {
                  k_.x(var61, m);
                  var61.setUniform(a(-8529, -22776), this.A.slice());
                  k_.Q(var61, a(-8520, -11193), this.q.q.getColorTextureView(), var58);
                  if (var5 != 0) {
                     var42 = false;
                     return;
                  }

                  k_.Q(var61, a(-8521, 23168), var54.getDepthTextureView(), var59);
                  var61.draw(3, 1, 0, 0);
               } catch (Throwable var49) {
                  if (var5 == 0 && var61 != null) {
                     try {
                        var61.close();
                     } catch (Throwable var44) {
                        var49.addSuppressed(var44);
                     }
                  }

                  throw var49;
               }

               if (var61 != null) {
                  var61.close();
                  var42 = false;
               } else {
                  var42 = false;
               }
               break label498;
            } catch (RuntimeException var52) {
               this.N = true;

               try {
                  this.close();
               } catch (RuntimeException var43) {
                  var52.addSuppressed(var43);
               }

               gw.F(a(-8529, -22776), "MotionBlurRenderer stage=" + var20 + " mode=" + var1 + " framebuffer=scene; disabled until resource reload", var52);
               var71 = -8529;
               var75 = -22776;
               var42 = false;
            } finally {
               if (var42) {
                  q2.h(a(-8529, -22776), var18);
               }
            }

            q2.h(a(var71, var75), var18);
            return;
         }

         q2.h(a(-8529, -22776), var18);
      }
   }

   public static float u(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp(-var2 / 0.03F));
   }

   public static float Z(float var0, float var1) {
      return (float)Math.exp(-var0 / (var1 * 0.1F));
   }

   public static int W(String var0) {
      int var1;
      int var10000;
      String var2 = var0;
      byte var3 = -1;
      var1 = __$h.e;
      var10000 = var2.hashCode();
      label36:
      if (var1 == 0) {
         switch (var10000) {
            case 76596:
               var10000 = (var2.equals(a(-8518, -12121)) ? 1 : 0);
               if (var1 != 0) {
                  break label36;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case 2249154:
               var10000 = (var2.equals(a(-8532, -26838)) ? 1 : 0);
               if (var1 != 0) {
                  break label36;
               }

               if (var10000 != 0) {
                  var3 = 1;
               }
         }

         var10000 = var3;
      }

      if (var1 == 0) {
         switch (var10000) {
            case 0:
               var10000 = 8;
               break;
            case 1:
               var10000 = 20;
               break;
            default:
               var10000 = 12;
         }
      }

      return var10000;
   }

   public static Matrix4f g(float var0, float var1, float var2, float var3) {
      return B(var2, var3).mul(B(var0, var1).transpose());
   }

   private static Matrix4f B(float var0, float var1) {
      return new Matrix4f().rotateX((float)Math.toRadians(var1)).rotateY((float)Math.toRadians(var0) + (float) Math.PI);
   }

   public void invalidate() {
      this.G = this.X = false;
      this.z = this.y = 0.0F;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void close() {
      int var1 = __$h.e;
      this.invalidate();
      if (var1 == 0) {
         boolean var4 = false /* VF: Semaphore variable */;

         try {
            var4 = true;
            this.q.close();
            this.k.close();
            var4 = false;
         } finally {
            if (var4) {
               label36: {
                  if (var1 == 0) {
                     if (this.A == null) {
                        break label36;
                     }

                     this.A.close();
                  }

                  this.A = null;
               }
            }
         }

         if (this.A != null) {
            this.A.close();
            this.A = null;
         }
      }
   }

   private static RenderPipeline a(String var0, String var1, boolean var2, boolean var3, ColorTargetState var4) {
      Builder var5 = BindGroupLayout.builder();
      if (var2) {
         var5.withUniform(a(-8535, 29758), k_.D);
      }

      if (var1.equals(a(-8524, 5982))) {
         var5.withUniform(a(-8533, 11389), k_.D);
      } else {
         var5.withUniform(a(-8517, -11364), k_.D).withUniform(a(-8521, 23168), k_.D);
      }

      if (var3) {
         var5.withUniform(a(-8522, 30721), UniformType.UNIFORM_BUFFER);
      }

      return RenderPipeline.builder(new Snippet[0])
         .withLocation(s(var0))
         .withVertexShader(s(a(-8514, -4187)))
         .withFragmentShader(s("post/" + var1))
         .withBindGroupLayout(var5.build())
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withColorTargetState(var4)
         .withCull(false)
         .build();
   }

   private static Identifier s(String var0) {
      return Identifier.fromNamespaceAndPath(a(-8530, -8510), var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
