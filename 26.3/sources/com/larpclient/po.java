package com.larpclient;

import com.larpclient.module.Module;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.IndexType;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;

public final class po {
   private static po.@Nullable f I;
   private static boolean Q;
   private static  String[] a;
   private static  String[] b;

   public static RenderPass r(RenderPass var0, Supplier<String> var1, GpuTextureView var2, @Nullable GpuTextureView var3) {
      po.f var4 = new po.f(var0, var1, var2, var3);
      I = var4;
      return (RenderPass)Proxy.newProxyInstance(RenderPass.class.getClassLoader(), new Class[]{RenderPass.class}, var4);
   }

   public static boolean L() {
      po.f var1 = I;
      boolean var0 = g3.b;
      po.f var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (var10000.q == null) {
            return false;
         }

         var10000 = var1;
      }

      var10000.T();
      boolean var2 = Q;
      if (!var0) {
         if (!Q) {
            Q = true;
            gw.C("Render", "Main level pass splits around Larp commands; vanilla resumes on the same attachments");
         }

         var2 = true;
      }

      return var2;
   }

   private po() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class f implements InvocationHandler {
      private final Supplier<String> C;
      private final GpuTextureView R;
      private final @Nullable GpuTextureView f;
      private @Nullable RenderPass q;
      private boolean y;
      private Object @Nullable [] J;
      private Object @Nullable [] a;
      private Object @Nullable [] n;
      private @Nullable ByteBuffer D;
      private final Map<String, Object[]> i;
      private final Map<Integer, Object> k;
      private final ArrayDeque<Supplier<String>> A;
      private static  String[] b;
      private static  String[] c;

      f(RenderPass var1, Supplier<String> var2, GpuTextureView var3, @Nullable GpuTextureView var4) {
         boolean var10000 = g3.b;
         super();
         this.i = new LinkedHashMap<>();
         boolean var5 = var10000;
         this.k = new LinkedHashMap<>();
         this.A = new ArrayDeque<>();
         this.q = var1;
         this.C = var2;
         this.R = var3;
         this.f = var4;
         if (Module.Z) {
            g3.b = !var5;
         }
      }

      void T() {
         boolean var1 = g3.b;
         RenderPass var2 = this.q;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            this.q = null;
         }

         int var3 = 0;

         while (true) {
            if (var3 < this.A.size()) {
               var2.popDebugGroup();
               if (var1) {
                  break;
               }

               var3++;
               if (!var1) {
                  continue;
               }
            }

            var2.close();
            break;
         }
      }

      private RenderPass Z() {
      com.larpclient.po.f var7 = null;
      java.lang.Object[] var8 = null;
      com.larpclient.po.f var9 = null;
         boolean var10000 = g3.b;
         RenderPass var2 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(this.C, this.R, Optional.empty(), this.f, OptionalDouble.empty());
         this.q = var2;
         Iterator var3 = this.A.reversed().iterator();
         boolean var1 = var10000;

         label60: {
            while (true) {
               if (var3.hasNext()) {
                  Supplier var4 = (Supplier)var3.next();
                  if (var1) {
                     break;
                  }

                  var2.pushDebugGroup(var4);
                  if (!var1) {
                     continue;
                  }
               }

               var7 = this;
               if (var1) {
                  break label60;
               }

               if (this.J != null) {
                  var2.setPipeline((CompiledRenderPipeline)this.J[0]);
               }
               break;
            }

            var7 = this;
         }

         var3 = var7.i.values().iterator();

         label65: {
            while (true) {
               if (var3.hasNext()) {
                  var8 = (Object[])var3.next();
                  if (var1) {
                     break;
                  }

                  Object[] var6 = var8;
                  J(var2, var6);
                  if (!var1) {
                     continue;
                  }
               }

               var9 = this;
               if (var1) {
                  break label65;
               }

               this.k.forEach((var1x, var2x) -> var2.setVertexBuffer(var1x, (GpuBufferSlice)var2x));
               var8 = this.a;
               break;
            }

            if (var8 != null) {
               var2.setIndexBuffer((GpuBuffer)this.a[0], (IndexType)this.a[1]);
            }

            var9 = this;
         }

         if (!var1) {
            if (var9.n != null) {
               var2.enableScissor((Integer)this.n[0], (Integer)this.n[1], (Integer)this.n[2], (Integer)this.n[3]);
            }

            var9 = this;
         }

         if (var9.D != null) {
            var2.pushConstants(this.D.duplicate());
         }

         return var2;
      }

      private static void J(RenderPass var0, Object[] var1) {
         String var3 = (String)var1[0];
         boolean var2 = g3.b;
         Object var10000 = var1;
         if (!var2) {
            if (var1.length == 3) {
               var0.setUniform(var3, (GpuTextureView)var1[1], (GpuSampler)var1[2]);
               if (!var2) {
                  return;
               }
            }

            var10000 = var1[1];
         }

         label20: {
            Object var5 = var10000;
            var10000 = var5;
            if (!var2) {
               if (!(var5 instanceof GpuBufferSlice)) {
                  break label20;
               }

               var10000 = var5;
            }

            GpuBufferSlice var4 = (GpuBufferSlice)var10000;
            var0.setUniform(var3, var4);
            if (!var2) {
               return;
            }
         }

         var0.setUniform(var3, (GpuBuffer)var1[1]);
      }

      @Override
      public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
      com.mojang.renderpearl.api.commands.@org.jspecify.annotations.Nullable RenderPass var18 = null;
      com.larpclient.po.f var14 = null;
      com.larpclient.po.f var15 = null;
         int var10000 = (g3.b ? 1 : 0);
         String var5 = var2.getName();
         boolean var4 = (boolean)(var10000 != 0);
         if (var2.getDeclaringClass() == Object.class) {
            String var11 = var5;
            byte var12 = -1;
            var10000 = var11.hashCode();
            label73:
            if (!var4) {
               switch (var10000) {
                  case -1295482945:
                     var10000 = (var11.equals("equals") ? 1 : 0);
                     if (var4) {
                        break label73;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var12 = 0;
                     if (!var4) {
                        break;
                     }
                  case 147696667:
                     var10000 = (var11.equals("hashCode") ? 1 : 0);
                     if (var4) {
                        break label73;
                     }

                     if (var10000 != 0) {
                        var12 = 1;
                     }
               }

               var10000 = var12;
            }
            return switch (var10000) {
               case 0 -> var1 == var3[0];
               case 1 -> System.identityHashCode(var1);
               default -> "MainPass[" + (String)this.C.get() + "]";
            };
         } else {
            label105: {
               label106: {
                  boolean var13 = var5.equals("close");
                  if (!var4) {
                     if (!var13) {
                        label80: {
                           po.f var17 = this;
                           if (!var4) {
                              if (this.q != null) {
                                 var18 = this.q;
                                 break label80;
                              }

                              var17 = this;
                           }

                           var18 = var17.Z();
                        }

                        RenderPass var10 = var18;

                        Object var7;
                        try {
                           var7 = var2.invoke(var10, var3);
                        } catch (InvocationTargetException var9) {
                           throw var9.getCause();
                        }

                        this.B(var5, var3);
                        return var7;
                     }

                     var14 = this;
                     if (var4) {
                        break label106;
                     }

                     var13 = this.y;
                  }

                  if (var13) {
                     return null;
                  }

                  var15 = this;
                  if (var4) {
                     break label105;
                  }

                  this.y = true;
                  var14 = po.I;
               }

               if (var14 == this) {
                  po.I = null;
               }

               var15 = this;
            }

            RenderPass var6 = var15.q;
            this.q = null;
            RenderPass var16 = var6;
            if (!var4) {
               if (var6 == null) {
                  return null;
               }

               var16 = var6;
            }

            var16.close();
            return null;
         }
      }

      private void B(String var1, Object @Nullable [] var2) {
         boolean var3;
         int var10000;
         String var4 = var1;
         var3 = g3.b;
         byte var5 = -1;
         var10000 = var4.hashCode();
         label112:
         if (!var3) {
            switch (var10000) {
               case 1617250596:
                  var10000 = (var4.equals("setPipeline") ? 1 : 0);
                  if (var3) {
                     break label112;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var5 = 0;
                  if (!var3) {
                     break;
                  }
               case -1608228110:
                  var10000 = (var4.equals("setUniform") ? 1 : 0);
                  if (var3) {
                     break label112;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var5 = 1;
                  if (!var3) {
                     break;
                  }
               case 403829894:
                  var10000 = (var4.equals("setVertexBuffer") ? 1 : 0);
                  if (var3) {
                     break label112;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var5 = 2;
                  if (!var3) {
                     break;
                  }
               case -1554645520:
                  var10000 = (var4.equals("setIndexBuffer") ? 1 : 0);
                  if (var3) {
                     break label112;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var5 = 3;
                  if (!var3) {
                     break;
                  }
               case -1256991527:
                  var10000 = (var4.equals("enableScissor") ? 1 : 0);
                  if (var3) {
                     break label112;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var5 = 4;
                  if (!var3) {
                     break;
                  }
               case -801444908:
                  var10000 = (var4.equals("disableScissor") ? 1 : 0);
                  if (var3) {
                     break label112;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var5 = 5;
                  if (!var3) {
                     break;
                  }
               case -865116506:
                  var10000 = (var4.equals("pushDebugGroup") ? 1 : 0);
                  if (var3) {
                     break label112;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var5 = 6;
                  if (!var3) {
                     break;
                  }
               case -617150179:
                  var10000 = (var4.equals("popDebugGroup") ? 1 : 0);
                  if (var3) {
                     break label112;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var5 = 7;
                  if (!var3) {
                     break;
                  }
               case 1549557589:
                  var10000 = (var4.equals("pushConstants") ? 1 : 0);
                  if (var3) {
                     break label112;
                  }

                  if (var10000 != 0) {
                     var5 = 8;
                  }
            }

            var10000 = var5;
         }

         switch (var10000) {
            case 0:
               this.J = (Object[])var2.clone();
               if (!var3) {
                  break;
               }
            case 1:
               this.i.put((String)var2[0], (Object[])var2.clone());
               if (!var3) {
                  break;
               }
            case 2:
               this.k.put((Integer)var2[0], var2[1]);
               if (!var3) {
                  break;
               }
            case 3:
               this.a = (Object[])var2.clone();
               if (!var3) {
                  break;
               }
            case 4:
               this.n = (Object[])var2.clone();
               if (!var3) {
                  break;
               }
            case 5:
               this.n = null;
               if (!var3) {
                  break;
               }
            case 6:
               this.A.push(Y(var2[0]));
               if (!var3) {
                  break;
               }
            case 7:
               if (!var3) {
                  if (this.A.isEmpty()) {
                     break;
                  }

                  this.A.pop();
               }

               if (!var3) {
                  break;
               }
            case 8:
               ByteBuffer var6 = ((ByteBuffer)var2[0]).duplicate();
               ByteBuffer var7 = ByteBuffer.allocateDirect(var6.remaining()).order(var6.order());
               var7.put(var6).flip();
               this.D = var7;
         }
      }

      private static Supplier<String> Y(Object var0) {
         return (Supplier<String>)var0;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
