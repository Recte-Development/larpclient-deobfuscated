package com.larpclient.loader.features.q8;

import com.larpclient.a5;
import com.larpclient.g6;
import com.larpclient.gw;
import com.larpclient.hp;
import com.larpclient.k9;
import com.larpclient.rs;
import com.larpclient.loader.fu;
import com.larpclient.module.ow;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class j3 implements fu {
   private final Matrix4f J = new Matrix4f();
   private float H;
   private boolean k;
   private a5 t;
   private mn B;
   private final Matrix4f m = new Matrix4f();
   private final float[] W = new float[k9.f];
   private boolean K;
   private static  String[] a;
   private static  String[] b;

   public boolean ready(boolean var1) {
      int var2 = __$h.e;
      boolean var10000 = var1;
      if (var2 == 0) {
         if (!var1) {
            return rs.A();
         }

         var10000 = _r.C();
      }

      if (var2 == 0) {
         var10000 = var10000 && this.B != null;
      }

      return var10000;
   }

   public boolean loaded(boolean var1) {
      int var2 = __$h.e;
      boolean var10000 = var1;
      if (var2 == 0) {
         if (var1) {
            var10000 = _r.C();
            if (var2 == 0) {
               label40:
               if (var10000) {
                  j3 var5 = this;
                  if (var2 == 0) {
                     if (this.B == null) {
                        break label40;
                     }

                     var5 = this;
                  }

                  if (var5.B.R() == _r.O()) {
                     return true;
                  }
               }

               var10000 = false;
            }

            return var10000;
         }

         var10000 = rs.A();
      }

      if (var10000) {
         j3 var3 = this;
         if (var2 == 0) {
            if (this.t == null) {
               return false;
            }

            var3 = this;
         }

         if (var3.t.g() == rs.d()) {
            return true;
         }
      }

      return false;
   }

   public void load(boolean var1, double var2) {
      int var4 = __$h.e;
      if (var1) {
         label27: {
            j3 var5;
            _r.s();
            var5 = this;
            label26:
            if (var4 == 0) {
               if (this.B != null) {
                  var5 = this;
                  if (var4 != 0) {
                     break label26;
                  }

                  if (this.B.R() == _r.O()) {
                     break label27;
                  }
               }

               var5 = this;
            }

            var5.B = new mn(_r.O());
         }

         ((com.larpclient.gw)null).a("PlayerModel", "Banana ready: {} triangles, {} vertices, scale={}", new Object[]{this.B.R().triangles(), this.B.R().vertices(), var2});
      } else {
         label38: {
            j3 var10000;
            rs.u();
            var10000 = this;
            label37:
            if (var4 == 0) {
               if (this.t != null) {
                  var10000 = this;
                  if (var4 != 0) {
                     break label37;
                  }

                  if (this.t.g() == rs.d()) {
                     break label38;
                  }
               }

               var10000 = this;
            }

            var10000.t = new a5(rs.d());
         }

         gw.a("PlayerModel", "Sahur ready: walk rig, {} triangles, scale={}", new Object[]{this.t.R().triangles(), var2});
      }
   }

   public long pose(boolean var1, LocalPlayer var2, LivingEntityRenderState var3, float var4, Vec3 var5, float var6) {
      int var7 = __$h.e;
      j3 var10000 = this;
      if (var7 == 0) {
         this.H = var6;
         this.k = var2.isCrouching();
         if (var1) {
            return this.B(var2, var3, var4, var5);
         }

         this.t.m(var3.walkAnimationPos, var3.walkAnimationSpeed);
         var10000 = this;
      }

      h.y(
         var10000.J,
         rs.d(),
         (float)(Mth.lerp(var4, var2.xOld, var2.getX()) - var5.x),
         (float)(Mth.lerp(var4, var2.yOld, var2.getY()) - var5.y),
         (float)(Mth.lerp(var4, var2.zOld, var2.getZ()) - var5.z),
         (float)Math.toRadians(ow.i(var2, Mth.rotLerp(var4, var2.yBodyRotO, var2.yBodyRot), var4)),
         this.H,
         this.k
      );
      return 0L;
   }

   private long B(LocalPlayer var1, LivingEntityRenderState var2, float var3, Vec3 var4) {
      int var5;
      long var6;
      float[] var8;
      float var9;
      label58: {
         var6 = System.nanoTime();
         var8 = null;
         var9 = 0.0F;
         var5 = __$h.e;
         LivingEntityRenderState var10000 = var2;
         if (var5 == 0) {
            if (!(var2 instanceof hp)) {
               break label58;
            }

            var10000 = var2;
         }

         hp var10 = (hp)var10000;
         hp var12 = var10;
         if (var5 == 0) {
            if (!(var10.larp$emoteWeight() > 0.0F)) {
               break label58;
            }

            var12 = var10;
         }

         var8 = var12.larp$emoteSample();
         var9 = var10.larp$emoteWeight();
      }

      j3 var13;
      label59: {
         mn.A(this.W, var2.walkAnimationPos, var2.walkAnimationSpeed, var2.ageInTicks, var2.yRot, var2.xRot, this.k);
         if (var5 == 0) {
            if (var8 != null) {
               mn.T(this.W, var8, var9);
            }

            var13 = this;
            if (var5 != 0) {
               break label59;
            }

            this.B.E(this.W, 1.0F - var9);
         }

         if (var8 != null) {
            var13 = this;
            if (var5 != 0) {
               break label59;
            }

            if (!this.K) {
               gw.a("PlayerModel", "Banana emote started", new Object[0]);
            }
         }

         var13 = this;
      }

      var13.K = var8 != null;
      float var11 = var8 != null ? var2.bodyRot : ow.i(var1, Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot), var3);
      _n.M(
         this.m,
         this.B.R(),
         (float)(Mth.lerp(var3, var1.xOld, var1.getX()) - var4.x),
         (float)(Mth.lerp(var3, var1.yOld, var1.getY()) - var4.y),
         (float)(Mth.lerp(var3, var1.zOld, var1.getZ()) - var4.z),
         (float)Math.toRadians(var11),
         this.H,
         var8,
         var9
      );
      return System.nanoTime() - var6;
   }

   public void render(PoseStack var1, g6 var2, boolean var3) {
      int var4 = __$h.e;
      if (var3) {
         _r.x(var1, var2, this.m, this.B);
         if (var4 == 0) {
            return;
         }
      }

      rs.d(var1, var2, this.J, this.t.P(), this.t.R().colors());
   }

   public void attach(boolean var1, LivingEntityRenderState var2, HumanoidArm var3, PoseStack var4) {
      int var5 = __$h.e;
      boolean var6 = var3 == HumanoidArm.RIGHT;
      if (var5 == 0) {
         if (var1) {
            float var9;
            label27: {
               LivingEntityRenderState var10000 = var2;
               if (var5 == 0) {
                  if (!(var2 instanceof hp)) {
                     var9 = 0.0F;
                     break label27;
                  }

                  var10000 = var2;
               }

               hp var8 = (hp)var10000;
               var9 = var8.larp$emoteWeight();
            }

            float var7 = var9;
            _n.y(var4, this.B.R(), this.B.W(var6), var6, this.H, this.k, var2.scale, var7 > 0.0F ? ((hp)var2).larp$emoteSample() : null, var7);
            return;
         }

         h.o(var4, rs.d(), var6, this.t.W(var6, h.g(var6)), this.H, this.k, var2.scale);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
