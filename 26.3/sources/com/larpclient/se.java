package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.w4;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.core.Direction.Axis;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3fc;

public final class se {
   private static  r4[] T;
   private static  kh[] J;
   private static LinkedHashMap<BakedQuad, g7.s> v;
   private static IdentityHashMap<float[], g7.s> E;
   private static int c;
   private static boolean h;
   private static boolean B;
   private static  String[] a;
   private static  String[] b;

   public static void G() {
      r4[] var1 = T;
      int var0 = hr.W;

      for (r4 var4 : var1) {
         var4.J();
         if (var0 != 0) {
            break;
         }
      }

      kh[] var6 = J;
      int var7 = var6.length;
      int var8 = 0;

      while (true) {
         if (var8 < var7) {
            kh var9 = var6[var8];
            var9.K();
            if (var0 != 0) {
               break;
            }

            var8++;
            if (var0 == 0) {
               continue;
            }
         }

         v.clear();
         E.clear();
         B = false;
         h = false;
         break;
      }

      if (Module.Z) {
         hr.W = ++var0;
      }
   }

   public static void I(InteractionHand var0) {
      int var1 = var0 == InteractionHand.MAIN_HAND ? 0 : 1;
      T[var1].J();
      J[var1].K();
   }

   public static int P() {
      return T[0].T() + T[1].T();
   }

   public static void l(double var0, double var2) {
      r4[] var5 = T;
      int var4 = hr.W;

      for (r4 var8 : var5) {
         var8.L(var0, var2);
         if (var4 != 0) {
            break;
         }
      }
   }

   private static boolean q(ItemStack var0) {
      int var10000 = hr.W;
      w4 var2 = w4.U();
      int var1 = var10000;
      w4 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.V(var0);
      return var1 != 0 ? var4 : var4;
   }

   public static void w(
      ItemStackRenderState var0,
      PoseStack var1,
      SubmitNodeCollector var2,
      SubmitNodeCollector var3,
      ItemStack var4,
      ItemDisplayContext var5,
      InteractionHand var6,
      float var7,
      float var8,
      int var9,
      int var10,
      int var11
   ) {
      label49: {
         int var12 = hr.W;
         boolean var10000 = q(var4);
         if (var12 == 0) {
            if (!var10000) {
               break label49;
            }

            var10000 = var5.firstPerson();
         }

         if (var12 == 0) {
            if (!var10000) {
               break label49;
            }

            var10000 = h;
         }

         if (!var10000) {
            se.n var13 = new se.n();
            SubmitNodeCollector var14 = (SubmitNodeCollector)Proxy.newProxyInstance(
               SubmitNodeCollector.class.getClassLoader(), new Class[]{SubmitNodeCollector.class}, (var2x, var3x, var4x) -> {
                  int var5x = hr.W;
                  Object var10000x = var3x;
                  if (var5x == 0) {
                     if (var3x.getName().equals(a(12706, -1937))) {
                        try {
                           List var6x = k1.z(var4x[6]);
                           var13.O((PoseStack)var4x[0], var6x);
                        } catch (RuntimeException var8x) {
                           O(var8x);
                        }
                     }

                     try {
                        var10000x = var3x.invoke(var2, var4x);
                     } catch (InvocationTargetException var7x) {
                        throw var7x.getCause();
                     }
                  }

                  return var10000x;
               }
            );
            var0.submit(var1, var14, var9, var10, var11);
            if (var13.C != null) {
               float var16;
               int var10005 = (var16 = var7 - 0.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
               if (var12 == 0) {
                  var10005 = var10005 > 0 ? 1 : 0;
               }

               G(var6, var4, var13.s, var13.C, var7, (boolean)(var10005 != 0), var3);
               if (var12 == 0) {
                  return;
               }
            }

            var10000 = B;
            if (var12 == 0) {
               if (B) {
                  return;
               }

               var10000 = true;
            }

            B = var10000;
            gw.a(a(12705, -19046), a(12719, -169));
            return;
         }
      }

      var0.submit(var1, var2, var9, var10, var11);
   }

   public static void v(InteractionHand var0, ItemStack var1, float[] var2, int var3, PoseStack var4, float var5, boolean var6, SubmitNodeCollector var7) {
      int var8 = hr.W;
      boolean var10000 = q(var1);
      if (var8 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = h;
      }

      if (!var10000) {
         try {
            g7.s var9 = E.get(var2);
            if (var8 == 0) {
               if (var9 == null) {
                  var9 = g7.t(var2);
                  if (var9 == null) {
                     return;
                  }

                  if (var8 == 0) {
                     if (E.size() >= 12) {
                        E.clear();
                     }

                     E.put(var2, var9);
                  }
               }

               G(var0, var1, var9, var9.transform(var4.last().pose(), var3), var5, var6, var7);
            }
         } catch (RuntimeException var10) {
            O(var10);
         }
      }
   }

   private static void G(InteractionHand param0, ItemStack param1, g7.s param2, g7.s param3, float param4, boolean param5, SubmitNodeCollector param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/hr.W I
      // 003: invokestatic com/larpclient/module/w4.U ()Lcom/larpclient/module/w4;
      // 006: astore 8
      // 008: istore 7
      // 00a: aload 1
      // 00b: invokestatic com/larpclient/se.q (Lnet/minecraft/world/item/ItemStack;)Z
      // 00e: iload 7
      // 010: ifne 019
      // 013: ifeq 01c
      // 016: getstatic com/larpclient/se.h Z
      // 019: ifeq 01d
      // 01c: return
      // 01d: invokestatic com/larpclient/q2.W ()J
      // 020: lstore 9
      // 022: iload 7
      // 024: ifne 033
      // 027: getstatic com/larpclient/se.c I
      // 02a: getstatic com/larpclient/bk.U I
      // 02d: if_icmpeq 039
      // 030: invokestatic com/larpclient/se.G ()V
      // 033: getstatic com/larpclient/bk.U I
      // 036: putstatic com/larpclient/se.c I
      // 039: aload 0
      // 03a: getstatic net/minecraft/world/InteractionHand.MAIN_HAND Lnet/minecraft/world/InteractionHand;
      // 03d: if_acmpne 044
      // 040: bipush 0
      // 041: goto 045
      // 044: bipush 1
      // 045: istore 11
      // 047: sipush 12713
      // 04a: getstatic com/larpclient/se.T [Lcom/larpclient/r4;
      // 04d: iload 11
      // 04f: aaload
      // 050: astore 12
      // 052: sipush -30167
      // 055: aload 8
      // 057: invokevirtual com/larpclient/module/w4.c ()Lcom/larpclient/hr$v;
      // 05a: astore 13
      // 05c: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 05f: lconst_1
      // 060: invokestatic com/larpclient/q2.U (Ljava/lang/String;J)V
      // 063: sipush 12707
      // 066: sipush 13015
      // 069: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 06c: iload 5
      // 06e: iload 7
      // 070: ifne 07a
      // 073: ifeq 081
      // 076: fload 4
      // 078: fconst_0
      // 079: fcmpl
      // 07a: ifle 081
      // 07d: lconst_1
      // 07e: goto 082
      // 081: lconst_0
      // 082: invokestatic com/larpclient/q2.U (Ljava/lang/String;J)V
      // 085: iload 11
      // 087: ifne 096
      // 08a: sipush 12709
      // 08d: sipush 24135
      // 090: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 093: goto 09f
      // 096: sipush 12704
      // 099: sipush 32031
      // 09c: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 09f: fload 4
      // 0a1: ldc 1000.0
      // 0a3: fmul
      // 0a4: invokestatic java/lang/Math.round (F)I
      // 0a7: i2l
      // 0a8: invokestatic com/larpclient/q2.i (Ljava/lang/String;J)V
      // 0ab: iload 7
      // 0ad: aload 12
      // 0af: getstatic com/larpclient/se.J [Lcom/larpclient/kh;
      // 0b2: iload 11
      // 0b4: aaload
      // 0b5: aload 1
      // 0b6: aload 2
      // 0b7: invokevirtual com/larpclient/kh.O (Lnet/minecraft/world/item/ItemStack;Lcom/larpclient/g7$s;)Ljava/lang/Object;
      // 0ba: aload 3
      // 0bb: invokevirtual com/larpclient/g7$s.root ()Lnet/minecraft/world/phys/Vec3;
      // 0be: aload 3
      // 0bf: invokevirtual com/larpclient/g7$s.tip ()Lnet/minecraft/world/phys/Vec3;
      // 0c2: invokestatic com/larpclient/pt.S ()D
      // 0c5: fload 4
      // 0c7: iload 5
      // 0c9: aload 13
      // 0cb: invokevirtual com/larpclient/hr$v.duration ()D
      // 0ce: aload 8
      // 0d0: invokevirtual com/larpclient/module/w4.I ()I
      // 0d3: invokevirtual com/larpclient/r4.W (Ljava/lang/Object;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;DFZDI)Z
      // 0d6: pop
      // 0d7: aload 12
      // 0d9: invokevirtual com/larpclient/r4.T ()Ljava/util/List;
      // 0dc: invokestatic com/larpclient/pt.S ()D
      // 0df: aload 13
      // 0e1: invokestatic com/larpclient/hr.a (Ljava/util/List;DLcom/larpclient/hr$v;)Lcom/larpclient/hr$g;
      // 0e4: astore 14
      // 0e6: sipush 12710
      // 0e9: sipush 10461
      // 0ec: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 0ef: invokestatic com/larpclient/se.P ()I
      // 0f2: i2l
      // 0f3: invokestatic com/larpclient/q2.i (Ljava/lang/String;J)V
      // 0f6: sipush 12718
      // 0f9: sipush -20802
      // 0fc: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 0ff: aload 14
      // 101: invokevirtual com/larpclient/hr$g.vertices ()I
      // 104: i2l
      // 105: invokestatic com/larpclient/q2.U (Ljava/lang/String;J)V
      // 108: ifne 125
      // 10b: aload 14
      // 10d: invokevirtual com/larpclient/hr$g.vertices ()I
      // 110: ifne 122
      // 113: sipush 12717
      // 116: sipush -23381
      // 119: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 11c: lload 9
      // 11e: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 121: return
      // 122: invokestatic com/larpclient/se$q.Q ()V
      // 125: aload 14
      // 127: iload 7
      // 129: ifne 142
      // 12c: invokevirtual com/larpclient/hr$g.body ()Lcom/larpclient/hr$j;
      // 12f: invokevirtual com/larpclient/hr$j.q ()Z
      // 132: ifne 140
      // 135: aload 6
      // 137: aload 14
      // 139: invokevirtual com/larpclient/hr$g.body ()Lcom/larpclient/hr$j;
      // 13c: bipush 0
      // 13d: invokestatic com/larpclient/se.n (Lnet/minecraft/client/renderer/SubmitNodeCollector;Lcom/larpclient/hr$j;Z)V
      // 140: aload 14
      // 142: invokevirtual com/larpclient/hr$g.light ()Lcom/larpclient/hr$j;
      // 145: invokevirtual com/larpclient/hr$j.q ()Z
      // 148: ifne 156
      // 14b: aload 6
      // 14d: aload 14
      // 14f: invokevirtual com/larpclient/hr$g.light ()Lcom/larpclient/hr$j;
      // 152: bipush 1
      // 153: invokestatic com/larpclient/se.n (Lnet/minecraft/client/renderer/SubmitNodeCollector;Lcom/larpclient/hr$j;Z)V
      // 156: sipush 12711
      // 159: sipush 5967
      // 15c: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 15f: lload 9
      // 161: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 164: goto 192
      // 167: astore 11
      // 169: sipush 12711
      // 16c: aload 11
      // 16e: invokestatic com/larpclient/se.O (Ljava/lang/RuntimeException;)V
      // 171: sipush 5967
      // 174: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 177: lload 9
      // 179: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 17c: goto 192
      // 17f: astore 15
      // 181: sipush 12711
      // 184: sipush 5967
      // 187: invokestatic com/larpclient/se.a (II)Ljava/lang/String;
      // 18a: lload 9
      // 18c: invokestatic com/larpclient/q2.h (Ljava/lang/String;J)V
      // 18f: aload 15
      // 191: athrow
      // 192: return
      // try (16 -> 115): 148 java/lang/RuntimeException
      // try (121 -> 142): 148 java/lang/RuntimeException
      // try (16 -> 115): 157 null
      // try (121 -> 142): 157 null
      // try (148 -> 153): 157 null
      // try (157 -> 160): 157 null
   }

   private static void n(SubmitNodeCollector var0, hr.j var1, boolean var2) {
      int var3 = hr.W;
      byte var10001 = (byte)(var2 ? 1 : 0);
      if (var3 == 0) {
         var10001 = (byte)((var2 ? 1 : 0) != 0 ? 3 : 2);
      }

      var0.order(var10001).submitCustomGeometry(new PoseStack(), se.q.p((boolean)var2), (var1x, var2x) -> {
         int var3x = hr.W;

         try {
            int var4 = 0;

            while (var4 < var1.O()) {
               var2x.addVertex(var1x, var1.t(var4), var1.V(var4), var1.L(var4)).setColor(var1.O(var4));
               if (var3x != 0) {
                  break;
               }

               var4++;
               if (var3x != 0) {
                  break;
               }
            }
         } catch (RuntimeException var5) {
            O(var5);
         }
      });
   }

   private static void O(RuntimeException var0) {
      r4[] var2 = T;
      int var3 = var2.length;
      int var4 = 0;
      int var1 = hr.W;

      while (true) {
         if (var4 < var3) {
            r4 var5 = var2[var4];
            var5.J();
            if (var1 != 0) {
               break;
            }

            var4++;
            if (var1 == 0) {
               continue;
            }
         }

         boolean var10000 = h;
         if (var1 == 0) {
            if (!h) {
               gw.F(a(12708, -1466), a(12716, 8103), var0);
            }

            var10000 = true;
         }

         h = var10000;
         break;
      }
   }

   private se() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class n {
      g7.s C;
      g7.s s;

      void O(PoseStack var1, List<BakedQuad> var2) {
      java.util.ArrayList var19 = null;
         int var3 = hr.W;
         Object var10000 = var2;
         if (var3 == 0) {
            if (var2.isEmpty()) {
               return;
            }

            var10000 = var2.getFirst();
         }

         BakedQuad var4 = (BakedQuad)var10000;
         g7.s var5 = se.v.get(var4);
         g7.s var16 = var5;
         if (var3 == 0) {
            if (var5 == null) {
               ArrayList var6 = new ArrayList(Math.min(4096, var2.size() * 4));
               Iterator var7 = var2.iterator();

               label116:
               while (true) {
                  int var17 = (var7.hasNext() ? 1 : 0);

                  label113:
                  while (var17 != 0) {
                     Object var18 = var7.next();
                     if (var3 != 0) {
                        break label116;
                     }

                     BakedQuad var8 = (BakedQuad)var18;
                     if (var8.direction().getAxis() == Axis.Z) {
                        continue label116;
                     }

                     int var9 = 0;

                     while (var9 < 4) {
                        var17 = var6.size();
                        if (var3 != 0) {
                           continue label113;
                        }

                        if (var17 >= 4096) {
                           break;
                        }

                        Vector3fc var10 = var8.position(var9);
                        var6.add(new Vec3(var10.x(), var10.y(), var10.z()));
                        var9++;
                        if (var3 != 0) {
                           break;
                        }
                     }

                     if (var3 == 0) {
                        continue label116;
                     }
                     break;
                  }

                  label91: {
                     var19 = var6;
                     label90:
                     if (var3 == 0) {
                        if (var6.size() < 4) {
                           for (BakedQuad var13 : var2) {
                              if (var3 != 0) {
                                 break label91;
                              }

                              int var14 = 0;

                              while (var14 < 4) {
                                 var19 = var6;
                                 if (var3 != 0) {
                                    break label90;
                                 }

                                 if (var6.size() >= 4096) {
                                    break;
                                 }

                                 Vector3fc var15 = var13.position(var14);
                                 var6.add(new Vec3(var15.x(), var15.y(), var15.z()));
                                 var14++;
                                 if (var3 != 0) {
                                    break;
                                 }
                              }

                              if (var3 != 0) {
                                 break;
                              }
                           }
                        }

                        var19 = var6;
                     }

                     var5 = g7.q(var19);
                  }

                  if (var5 == null) {
                     return;
                  }

                  if (var3 == 0) {
                     if (se.v.size() >= 32) {
                        se.v.remove(se.v.keySet().iterator().next());
                     }

                     se.v.put(var4, var5);
                  }
                  break;
               }
            }

            var16 = var5.transform(var1.last().pose(), 1);
         }

         g7.s var11 = var16;
         if (var3 == 0) {
            if (this.C != null && !(var11.length() > this.C.length())) {
               return;
            }

            this.C = var11;
         }

         this.s = var5;
      }
   }

   private static final class q {
      private static  RenderType c;
      private static  RenderType L;
      private static int R;
      private static  String[] a;
      private static  String[] b;

      private static RenderType Z(boolean var0) {
         RenderPipeline var1 = RenderPipeline.builder(new Snippet[]{RenderPipelines.DEBUG_FILLED_SNIPPET})
            .withLocation(Identifier.fromNamespaceAndPath("larp-client", var0 ? "weapon_trail_light" : "weapon_trail_body"))
            .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
            .withColorTargetState(new ColorTargetState(var0 ? BlendFunction.LIGHTNING : BlendFunction.TRANSLUCENT))
            .withCull(false)
            .build();
         return RenderType.create(var0 ? "larp_weapon_trail_light" : "larp_weapon_trail_body", RenderSetup.builder(var1).sortOnUpload().createRenderSetup());
      }

      static RenderType p(boolean var0) {
         return var0 ? L : c;
      }

      static void Q() {
         int var0 = hr.W;
         int var10000 = R;
         if (var0 == 0) {
            if (R == bk.U) {
               return;
            }

            bg.V(c.pipeline());
            bg.V(L.pipeline());
            var10000 = bk.U;
         }

         R = var10000;
         gw.a("WeaponTrails", "Native depth-tested hand ribbon materials validated for generation {}", R);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
