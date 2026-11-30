package com.larpclient.loader.features.q8;

import com.larpclient.g6;
import com.larpclient.gw;
import com.larpclient.k1;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.r2;
import com.larpclient.sd;
import com.larpclient.loader.f1;
import com.larpclient.loader.p0;
import com.larpclient.module.oq;
import com.larpclient.module.ow;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class b7 implements f1 {
   private List<b7.r> x = List.of();
   private List<com.larpclient.loader.features.q8.b7.m> d = List.of();
   private final IdentityHashMap<Object, _3.o> r = new IdentityHashMap<>();
   private ClientLevel s;
   private ClientLevel e;
   private com.larpclient.loader.features.q8.my.b V;
   private final PoseStack t = new PoseStack();
   private final PoseStack o = new PoseStack();
   private Set<EntityRenderState> v = Set.of();
   private Map<Integer, EntityRenderState> l = Map.of();
   private boolean h;
   private boolean i;
   private static  String[] a;
   private static  String[] b;

   public void clear() {
      this.x = List.of();
      this.d = List.of();
      this.s = null;
      this.r.clear();
      this.e = null;
      this.v = Set.of();
      this.l = Map.of();
      this.h = false;
      this.i = false;
   }

   public boolean covers(HumanoidRenderState var1) {
      Set var3 = this.v;
      int var2 = __$h.e;
      Set var10000 = var3;
      if (var2 == 0) {
         if (var3.isEmpty()) {
            return false;
         }

         var10000 = var3;
      }

      boolean var6 = var10000.contains(var1);
      if (var2 == 0) {
         if (var6) {
            return true;
         }

         var6 = var1 instanceof AvatarRenderState;
      }

      if (var2 == 0) {
         if (var6) {
            AvatarRenderState var4 = (AvatarRenderState)var1;
            boolean var8 = k1.G();
            if (var2 != 0) {
               return var8;
            }

            if (var8) {
               EntityRenderState var5 = this.l.get(var4.id);
               if (var5 != null) {
                  boolean var7 = r2.J().contains(var5);
                  if (var2 != 0) {
                     return var7;
                  }

                  if (var7) {
                     return true;
                  }
               }

               return false;
            }
         }

         var6 = false;
      }

      return var6;
   }

   private static boolean v(Player var0) {
      int var10000 = __$h.e;
      ItemStack var2 = var0.getItemBySlot(EquipmentSlot.CHEST);
      int var1 = var10000;
      boolean var3 = var2.is(Items.ELYTRA);
      if (var1 == 0) {
         if (!var3) {
            var3 = var2.has(DataComponents.GLIDER);
            if (var1 != 0) {
               return var3;
            }

            if (!var3) {
               return false;
            }
         }

         var3 = true;
      }

      return var3;
   }

   private static boolean U(Minecraft var0, Player var1) {
      int var2 = __$h.e;
      boolean var10000 = var1.isFallFlying();
      if (var2 == 0) {
         if (!var10000) {
            return false;
         }

         var10000 = var0.level.getEntitiesOfClass(FireworkRocketEntity.class, var1.getBoundingBox().inflate(1.5), var0x -> {
            int var1x = __$h.e;
            FireworkRocketEntity var10000x = var0x;
            if (var1x == 0) {
               if (!var0x.isAlive()) {
                  return false;
               }

               var10000x = var0x;
            }

            boolean var2x = var10000x.isShotAtAngle();
            return var1x != 0 ? var2x : !var2x;
         }).isEmpty();
      }

      if (var2 == 0) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public void prepare(com.larpclient.loader.f1.w var1, float var2) {
      AbstractClientPlayer var46 = null;
      boolean var49 = false;
      int var10000 = __$h.e;
      this.x = List.of();
      this.d = List.of();
      int var3 = var10000;
      b7 var42 = this;
      Object var10001 = null;
      if (var3 == 0) {
         this.s = null;
         this.v = Set.of();
         this.l = Map.of();
         if (var1 != null) {
            Minecraft var4;
            label247: {
               var4 = Minecraft.getInstance();
               if (var3 == 0) {
                  if (this.e == var4.level) {
                     break label247;
                  }

                  this.r.clear();
               }

               this.e = var4.level;
            }

            ArrayList var5 = new ArrayList();
            ArrayList var6 = new ArrayList();
            Set var7 = Collections.newSetFromMap(new IdentityHashMap());
            int var8 = 0;
            float var9 = var1.size();
            boolean var10 = var1.dragon();
            byte var11 = (byte)(var1.replaceElytra() ? 1 : 0);
            HashSet var12 = new HashSet();
            int var13 = 0;
            byte var14 = 0;
            int var15 = var1.dragonColor();
            int var16 = var1.first();
            int var17 = var1.second();
            int var18 = oq.z(var16, var17, pt.S());
            int var19 = oq.T(var16, var17, pt.S());
            Iterator var20 = var4.level.players().iterator();

            while (true) {
               if (var20.hasNext()) {
                  AbstractClientPlayer var21 = (AbstractClientPlayer)var20.next();
                  if (var3 != 0) {
                     break;
                  }

                  label235: {
                     if (var21 == var4.player) {
                        var10000 = (var1.self() ? 1 : 0);
                        if (var3 == 0) {
                           if (var10000 == 0) {
                              continue;
                           }

                           var10000 = (var4.options.getCameraType().isFirstPerson() ? 1 : 0);
                        }

                        if (var3 != 0) {
                           break label235;
                        }

                        if (var10000 != 0) {
                           continue;
                        }
                     } else {
                        var10000 = (var1.others().test(var21) ? 1 : 0);
                        if (var3 == 0) {
                           if (var10000 == 0) {
                              continue;
                           }

                           var10000 = var8;
                        }

                        if (var3 != 0) {
                           break label235;
                        }

                        if (var10000 >= 32) {
                           continue;
                        }
                     }

                     var10000 = (v(var21) ? 1 : 0);
                  }

                  int var22 = var10000;
                  AbstractClientPlayer var44 = var21;
                  if (var3 == 0) {
                     if (!var21.isAlive()) {
                        continue;
                     }

                     var44 = var21;
                  }

                  if (var3 == 0) {
                     if (var44.isInvisible()) {
                        continue;
                     }

                     var44 = var21;
                  }

                  if (var3 == 0) {
                     if (var44.isSpectator()) {
                        continue;
                     }

                     var44 = var21;
                  }

                  label257: {
                     if (var3 == 0) {
                        if (var44.isSleeping()) {
                           continue;
                        }

                        var44 = var21;
                        if (var3 != 0) {
                           break label257;
                        }
                     }

                     if (var44.isInWater()) {
                        continue;
                     }

                     var44 = var21;
                  }

                  var10000 = (var44.isVisuallyCrawling() ? 1 : 0);
                  if (var3 == 0) {
                     if (var10000 != 0) {
                        continue;
                     }

                     var10000 = var22;
                  }

                  label258: {
                     label213:
                     if (var3 == 0) {
                        if (var10000 != 0) {
                           var10000 = var11;
                           if (var3 != 0) {
                              break label213;
                           }

                           if (var11 == 0) {
                              continue;
                           }
                        }

                        var46 = var21;
                        if (var3 != 0) {
                           break label258;
                        }

                        double var51;
                        var10000 = (var51 = var21.distanceToSqr(var4.player) - 9216.0) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
                     }

                     if (var10000 > 0) {
                        continue;
                     }

                     var46 = var21;
                  }

                  if (var3 == 0) {
                     if (var46 != var4.player) {
                        var8++;
                     }

                     var46 = var21;
                  }

                  float var23 = ow.i(var46, Mth.rotLerp(var2, var21.yBodyRotO, var21.yBodyRot), var2);
                  float var24 = var21.tickCount + var2;
                  float var25 = var21.walkAnimation.speed(var2);
                  Vec3 var26 = var21.getPosition(var2);
                  _3.o var27 = this.r.computeIfAbsent(var21, var0 -> new _3.o());
                  var27.W(var24, var21.isCrouching(), var25, var21.isFallFlying(), r(var21), var26);
                  byte var28 = (byte)(U(var4, var21) ? 1 : 0);
                  var27.j((var28 != 0));
                  float var29 = _3.P(var21.elytraAnimationState.getRotZ(var2));
                  var7.add(var21);
                  if (var10) {
                     float var30 = my.Y(var27.A(), var21.isFallFlying(), var21.getFallFlyingTicks() + var2);
                     _3.o var47 = var27;
                     if (var3 == 0) {
                        var27.F(my.X(var27.X(), var27.O(), var27.B(), var30));
                        if (var15 >>> 24 == 0) {
                           continue;
                        }

                        var47 = var27;
                     }

                     com.larpclient.loader.features.q8.my.y var31 = my.Z(
                        var47.l() + my.n(var21.getId()), var27.X(), var27.O(), var27.B(), var30, var29, var27.o(), var27.Q()
                     );
                     var6.add(new com.larpclient.loader.features.q8.b7.m(k1.P(var21, var2), var31, var9, var15));
                     if (var3 == 0 && var22 != 0) {
                        var12.add(var21.getId());
                     }

                     if (var21 != var4.player) {
                        continue;
                     }

                     var13 = var22;
                     var14 = var28;
                     if (var3 == 0) {
                        continue;
                     }
                  }

                  Pose var40;
                  label191: {
                     label261: {
                        EntityRenderState var39 = k1.P(var21, var2);
                        var40 = k1.r(var39, this.o);
                        EntityRenderState var48 = var39;
                        if (var3 == 0) {
                           if (!(var39 instanceof HumanoidRenderState)) {
                              break label261;
                           }

                           var48 = var39;
                        }

                        HumanoidRenderState var33 = (HumanoidRenderState)var48;
                        var49 = var33.isCrouching;
                        if (var3 != 0) {
                           break label191;
                        }

                        if (var33.isCrouching) {
                           var49 = true;
                           break label191;
                        }
                     }

                     var49 = false;
                  }

                  boolean var32 = var49;
                  float var41 = var40 == null ? var27.A() : my.Y(var27.A(), var21.isFallFlying(), var21.getFallFlyingTicks() + var2);
                  _3.d var34 = _3.Z(var27.O(), var41, var21.getFallFlyingTicks() + var2, var21.getViewXRot(var2), var29, var27.o(), var27.Q());
                  _3.n var35 = _3.y(var24, var27.X(), var27.O(), var41, var29, var27.o(), var27.Q());
                  Vec3 var36 = var40 == null ? var26 : var4.gameRenderer.mainCamera().position();
                  Matrix4f var37 = var40 == null
                     ? _3.F(var34, var23, var24, var27.X(), var9, -1)
                     : new Matrix4f(var40.pose()).mul(_3.j(var34, var24, var27.X(), var9, -1, var32));
                  Matrix4f var38 = var40 == null
                     ? _3.F(var34, var23, var24, var27.X(), var9, 1)
                     : new Matrix4f(var40.pose()).mul(_3.j(var34, var24, var27.X(), var9, 1, var32));
                  var5.add(new b7.r(_3.Y(var36, var37, -1, var35, var18, var19, var9), _3.Y(var36, var38, 1, var35, var18, var19, var9)));
                  if (var3 == 0 && var22 != 0) {
                     var12.add(var21.getId());
                  }

                  if (var21 == var4.player) {
                     var13 = var22;
                     var14 = var28;
                  }

                  if (var3 == 0) {
                     continue;
                  }
               }

               this.r.keySet().removeIf(var1x -> {
                  int var2x = __$h.e;
                  boolean var10000x = var7.contains(var1x);
                  if (var2x == 0) {
                     var10000x = !var10000x;
                  }

                  return var10000x;
               });
               this.s = var4.level;
               this.x = List.copyOf(var5);
               this.d = List.copyOf(var6);
               this.O(var12);
               break;
            }

            var10000 = var13;
            if (var3 == 0) {
               if (var13 != (this.h ? 1 : 0)) {
                  this.h = (var13 != 0);
                  gw.C(
                     a(16246, 31335),
                     var13 != 0
                        ? "Replacing your elytra with "
                           + var1.style()
                           + " wings; native elytra layer "
                           + (this.l.containsKey(var4.player.getId()) ? a(16242, -12819) : a(16240, 6229))
                        : a(16247, 12897),
                     new Object[0]
                  );
               }

               var10000 = var14;
            }

            if (var3 == 0) {
               if (var10000 == (this.i ? 1 : 0)) {
                  return;
               }

               this.i = (var14 != 0);
               var10000 = var14;
            }

            if (var10000 != 0) {
               gw.a(a(16244, -31813), a(16241, 19215), new Object[0]);
            }

            return;
         }

         this.r.clear();
         var42 = this;
         var10001 = null;
      }

      var42.e = (ClientLevel)var10001;
   }

   private void O(Set<Integer> var1) {
      int var2 = __$h.e;
      Set var10000 = var1;
      if (var2 == 0) {
         if (var1.isEmpty()) {
            return;
         }

         var10000 = Collections.newSetFromMap(new IdentityHashMap());
      }

      Set var3 = var10000;
      HashMap var4 = new HashMap();
      Iterator var5 = r2.J().iterator();

      while (true) {
         if (var5.hasNext()) {
            EntityRenderState var6 = (EntityRenderState)var5.next();
            if (var2 != 0) {
               break;
            }

            label46: {
               EntityRenderState var8 = var6;
               if (var2 == 0) {
                  if (!(var6 instanceof AvatarRenderState)) {
                     break label46;
                  }

                  var8 = var6;
               }

               AvatarRenderState var7 = (AvatarRenderState)var8;
               var10000 = var1;
               Object var10001 = var7;
               if (var2 == 0) {
                  if (!var1.contains(var7.id)) {
                     break label46;
                  }

                  var10000 = var3;
                  var10001 = var6;
               }

               var10000.add(var10001);
               var4.put(var7.id, var6);
            }

            if (var2 == 0) {
               continue;
            }
         }

         this.v = var3;
         this.l = var4;
         break;
      }
   }

   private static boolean r(Player var0) {
      int var1 = __$h.e;
      Player var10000 = var0;
      if (var1 == 0) {
         if (var0.onGround()) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.isPassenger()) {
            return false;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000.onClimbable()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.isFallFlying();
      return var1 != 0 ? var2 : !var2;
   }

   public boolean renderDragon(PoseStack var1, g6 var2) {
      boolean var14 = false;
      int var3 = __$h.e;
      b7 var10000 = this;
      if (var3 == 0) {
         if (this.s != Minecraft.getInstance().level) {
            return false;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.d.isEmpty()) {
            return false;
         }

         var10000 = this;
      }

      label61: {
         if (var3 == 0) {
            if (var10000.V != null) {
               break label61;
            }

            var10000 = this;
         }

         var10000.V = com.larpclient.loader.features.q8.my.b.m();
         gw.C(a(16244, -31813), a(16245, 1949), new Object[]{my.V});
      }

      long var4 = q2.W();
      boolean var6 = false;
      Iterator var7 = this.d.iterator();

      while (true) {
         if (var7.hasNext()) {
            com.larpclient.loader.features.q8.b7.m var8 = (com.larpclient.loader.features.q8.b7.m)var7.next();
            if (var3 != 0) {
               break;
            }

            Pose var9 = k1.r(var8.state, var1);
            if (var3 == 0) {
               if (var9 == null) {
                  continue;
               }

               this.t.last().set(var9);
               this.V.x(var8.angles);
            }

            label49: {
               label75: {
                  EntityRenderState var12 = var8.state;
                  EntityRenderState var13 = var12;
                  if (var3 == 0) {
                     if (!(var12 instanceof HumanoidRenderState)) {
                        break label75;
                     }

                     var13 = var12;
                  }

                  HumanoidRenderState var11 = (HumanoidRenderState)var13;
                  var14 = var11.isCrouching;
                  if (var3 != 0) {
                     break label49;
                  }

                  if (var11.isCrouching) {
                     var14 = true;
                     break label49;
                  }
               }

               var14 = false;
            }

            boolean var10 = var14;
            this.V.n(this.t, var2.M(my.T(var8.color)), var8.size, var10, var8.state.lightCoords, var8.color);
            var6 = true;
            if (var3 == 0) {
               continue;
            }
         }

         q2.h(a(16243, 21639), var4);
         break;
      }

      return var6;
   }

   public void render(sd var1, g6 var2) {
      int var3 = __$h.e;
      if (this.s == Minecraft.getInstance().level) {
         _3.b[] var4 = _3.b.values();
         int var5 = var4.length;
         int var6 = 0;

         while (var6 < var5) {
            _3.b var7 = var4[var6];
            Iterator var8 = this.x.iterator();

            while (true) {
               if (var8.hasNext()) {
                  b7.r var9 = (b7.r)var8.next();
                  _3.Z(var1, var9.left, var7);
                  if (var3 != 0) {
                     break;
                  }

                  _3.Z(var1, var9.right, var7);
                  if (var3 == 0) {
                     continue;
                  }
               }

               var2.e();
               var6++;
               break;
            }

            if (var3 != 0) {
               break;
            }
         }
      }
   }

   public boolean glowing() {
      int var1 = __$h.e;
      b7 var10000 = this;
      if (var1 == 0) {
         if (this.s != Minecraft.getInstance().level) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.x.stream().anyMatch(var0 -> _3.C(var0.left));
      return var1 != 0 ? var2 : var2;
   }

   public void renderGlow(sd var1, g6 var2) {
      int var3 = __$h.e;
      b7 var10000 = this;
      if (var3 == 0) {
         if (!this.glowing()) {
            return;
         }

         var10000 = this;
      }

      Iterator var4 = var10000.x.iterator();

      while (true) {
         if (var4.hasNext()) {
            b7.r var5 = (b7.r)var4.next();
            _3.r(var1, var5.left);
            if (var3 != 0) {
               break;
            }

            _3.r(var1, var5.right);
            if (var3 == 0) {
               continue;
            }
         }

         var2.e();
         break;
      }
   }

   public com.larpclient.loader.f1.d menuWearer(com.larpclient.loader.f1.d var1) {
      int var2 = __$h.e;
      com.larpclient.loader.f1.d var10000 = var1;
      if (var2 == 0) {
         if (!(var1 instanceof b7.b)) {
            return new b7.b(this);
         }

         var10000 = var1;
      }

      b7.b var3 = (b7.b)var10000;
      if (var2 != 0) {
         return var3;
      } else {
         return var3.P == this ? var1 : new b7.b(this);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class b implements com.larpclient.loader.f1.d {
      private final b7 P;
      private final _3.o g = new _3.o();
      private com.larpclient.loader.features.q8.my.b k;

      b(b7 var1) {
         this.P = var1;
      }

      public com.larpclient.loader.f1.n advance(float var1, float var2, boolean var3) {
         int var10000 = __$h.e;
         this.g.W(var1, false, var2, false, false, Vec3.ZERO);
         com.larpclient.loader.features.q8.my.y var5 = null;
         int var4 = var10000;
         if (var3) {
            b7.b var6 = this;
            if (var4 == 0) {
               if (this.k == null) {
                  this.k = com.larpclient.loader.features.q8.my.b.m();
               }

               this.g.F(my.X(this.g.X(), 0.0F, 0.0F, 0.0F));
               var6 = this;
            }

            var5 = my.o(var6.g.l(), this.g.X(), 0.0F, 0.0F, 0.0F);
         }

         return new b7.g(this.g.X(), this.k, var5);
      }
   }

   public record g(float walking, com.larpclient.loader.features.q8.my.b dragon, com.larpclient.loader.features.q8.my.y angles)
      implements com.larpclient.loader.f1.n {
      public void luminous(p0 var1, Matrix4f var2, float var3, float var4, int var5, int var6) {
         int var10000 = __$h.e;
         _3.d var8 = _3.l(0.0F, 0.0F, 0.0F, 0.0F);
         _3.n var9 = _3.i(var3, this.walking, 0.0F, 0.0F);
         _3.s[] var10 = new _3.s[2];
         int var7 = var10000;
         byte var11 = -1;
         int var12 = 0;

         while (var11 <= 1) {
            Matrix4f var13 = new Matrix4f(var2).mul(_3.j(var8, var3, this.walking, var4, var11, false));
            var10[var12] = _3.Y(Vec3.ZERO, var13, var11, var9, var5, var6, var4);
            var11 += 2;
            var12++;
            if (var7 != 0) {
               break;
            }
         }

         for (_3.b var14 : _3.b.values()) {
            _3.s[] var15 = var10;
            _3.s[] var22 = var15;

            label30:
            while (true) {
               int var16 = var22.length;
               int var17 = 0;

               while (var17 < var16) {
                  var22 = var15;
                  if (var7 != 0) {
                     continue label30;
                  }

                  _3.s var18 = var15[var17];
                  _3.Z(var1, var18, var14);
                  var17++;
                  if (var7 != 0) {
                     break;
                  }
               }

               if (var7 != 0) {
                  return;
               }
               break;
            }
         }
      }

      public com.larpclient.loader.p0.s dragon(float var1, int var2, int var3) {
         int var4 = __$h.e;
         b7.g var10000 = this;
         if (var4 == 0) {
            if (this.dragon == null) {
               return null;
            }

            var10000 = this;
         }

         if (var4 == 0) {
            if (var10000.angles == null) {
               return null;
            }

            var10000 = this;
         }

         com.larpclient.loader.features.q8.my.b var5 = var10000.dragon;
         com.larpclient.loader.features.q8.my.y var6 = this.angles;
         return new com.larpclient.loader.p0.s(my.T(var2), (var5x, var6x) -> {
            PoseStack var7 = new PoseStack();
            var7.last().set(var5x);
            var5.x(var6);
            var5.n(var7, var6x, var1, false, var3, var2);
         });
      }
   }

   private record r(_3.s left, _3.s right) {
   }

   public static class m { public m(Object... args) {} 
    public static com.mojang.blaze3d.vertex.PoseStack.Pose state = null;

    public static int size = 0;
}
}
