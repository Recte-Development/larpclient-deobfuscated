package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.ha;
import com.larpclient.ha.i;
import com.larpclient.loader.ff;
import com.larpclient.m0.t;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaterniond;
import org.joml.Vector3d;

public final class mu implements ff {
   private static final double e = 0.75;
   private static final double s = 0.22;
   private final b_ A = new b_();
   private final jz T = new jz();
   private final Quaterniond O = new Quaterniond();
   private mz H;
   private Object v;
   private Object J;
   private boolean w;
   private boolean M;
   private long t;
   private double l;
   private static  String[] a;
   private static  String[] b;

   public void clear() {
      int var10000 = __$h.e;
      this.A.B();
      int var1 = var10000;
      mu var2 = this;
      if (var1 == 0) {
         this.T.B();
         if (this.H != null) {
            this.H.close();
            this.H = null;
         }

         this.v = this.J = null;
         this.M = this.w = false;
         this.t = 0L;
         var2 = this;
      }

      var2.l = 0.0;
   }

   public void hide() {
      this.M = this.w = false;
   }

   public void prepare(CameraRenderState var1, ClientLevel var2, Object var3, boolean var4, t var5, com.larpclient.loader.ff.s var6) {
      mu var26 = null;
      mu var28 = null;
      int var32 = 0;
      int var7;
      label174: {
         mu var10000;
         var7 = __$h.e;
         var10000 = this;
         label170:
         if (var7 == 0) {
            if (this.v == var2) {
               var10000 = this;
               if (var7 != 0) {
                  break label170;
               }

               if (this.J == var3) {
                  break label174;
               }
            }

            this.clear();
            this.v = var2;
            var10000 = this;
         }

         var10000.J = var3;
         gw.C(
            "WorldLyrics",
            "Lyric planes initialized; player-following placement, per-letter motion, " + (var6.throughWalls() ? "drawn through blocks" : "native scene depth with surface-aware birth"),
            new Object[0]
         );
      }

      long var8;
      double var25;
      label161: {
         var8 = System.nanoTime();
         long var24 = this.t;
         if (var7 == 0) {
            if (this.t == 0L) {
               var25 = 0.0;
               break label161;
            }

            var24 = var8 - this.t;
         }

         var25 = Math.clamp(var24 / 1.0E9, 0.0, 0.1);
      }

      double var10;
      label175: {
         var10 = var25;
         if (var7 == 0) {
            this.t = var8;
            if (var4) {
               var10 = 0.0;
            }

            var26 = this;
            if (var7 != 0) {
               break label175;
            }

            this.l += var10;
            this.T.j(var6.density());
         }

         label148:
         if (var5 != null) {
            boolean var12 = this.A.c(var5, var8, var6.words(), var6.offset());
            boolean var27 = this.A.S$Z();
            if (var7 == 0) {
               if (var27) {
                  this.T.B();
               }

               var27 = var12;
            }

            label178: {
               if (var7 == 0) {
                  if (!var27) {
                     var26 = this;
                     if (var7 != 0) {
                        break label175;
                     }

                     if (!this.A.S$Z()) {
                        break label148;
                     }
                  }

                  var28 = this;
                  if (var7 != 0) {
                     break label178;
                  }

                  var27 = this.A.W$ListString().isEmpty();
               }

               if (!var27) {
                  this.T.Z(var6.throughWalls() ? 8.0 : this.G(var1, var2));
               }

               var28 = this;
            }

            var28.T.T(this.A.W(), this.A.W());
         }

         var26 = this;
      }

      label132: {
         if (var7 == 0) {
            if (var26.H != null) {
               break label132;
            }

            var26 = this;
         }

         var26.H = new mz();
      }

      label126: {
         String var23 = var6.style();
         String var29 = var23;
         String var10001 = "Floating";
         if (var7 == 0) {
            if (var23.equals(var10001)) {
               var25 = 1.5;
               break label126;
            }

            var29 = var23;
            var10001 = "Dreamy";
         }

         var25 = var29.equals(var10001) ? 2.2 : 0.65;
      }

      List var15;
      label120: {
         double var13 = var25;
         var15 = this.T
            .K(
               var1.pos.x,
               var1.pos.y,
               var1.pos.z,
               this.O.set(var1.orientation),
               1.0F / var1.projectionMatrix.m00(),
               1.0F / var1.projectionMatrix.m11(),
               var6.size(),
               var13,
               var10,
               this.H::S
            );
         String var16 = var6.motion();
         String var31 = var16;
         if (var7 == 0) {
            if (var16.equals("Pop")) {
               var32 = 1;
               break label120;
            }

            var31 = var16;
         }

         var32 = (var31.equals("Wave") ? 1 : 0);
         if (var7 == 0) {
            var32 = (byte)(var32 != 0 ? 2 : 0);
         }
      }

      byte var17 = var32;
      byte var33 = (byte)(var6.gradient() ? 1 : 0);
      if (var7 == 0) {
         var33 = (byte)(var33 != 0 ? com.larpclient.mk.W | 0xFF000000 : 0);
      }

      byte var18 = var33;
      double var19 = var6.words() ? 0.22 : 0.75;
      int var21 = var6.color();
      List var22 = var15.stream()
         .map(
            var6x -> new mz.l(
               var6x.text(),
               var6x.x(),
               var6x.y(),
               var6x.z(),
               var6x.scale(),
               gb.b(var21, var17 == 0 ? var6x.opacity() : 1.0),
               (float)var6x.qx(),
               (float)var6x.qy(),
               (float)var6x.qz(),
               (float)var6x.qw(),
               true,
               var17 == 0 && var18 == 0
                  ? null
                  : new com.larpclient.loader.features.q8.mz.x(var17, Math.min(1.0, var6x.age() / var19), var6x.exit(), this.l, var18)
            )
         )
         .toList();
      this.H.Q(var22, var1);
      boolean var34 = var22.isEmpty();
      if (var7 == 0) {
         var34 = !var34;
      }

      label111: {
         label180: {
            this.M = var34;
            var34 = this.M;
            if (var7 == 0) {
               if (!this.M) {
                  break label180;
               }

               var34 = var6.glow();
            }

            if (var7 != 0) {
               break label111;
            }

            if (var34) {
               var34 = true;
               break label111;
            }
         }

         var34 = false;
      }

      this.w = var34;
   }

   private double G(CameraRenderState var1, ClientLevel var2) {
      Vector3d var3 = new Vector3d(0.0, 0.0, -1.0).rotate(this.O.set(var1.orientation)).normalize();
      Vec3 var4 = var1.pos.add(var3.x * 7.99, var3.y * 7.99, var3.z * 7.99);
      i var5 = ha.t(var2, var1.pos, var4);
      return var5 == null ? 8.0 : Math.max(0.6, var1.pos.distanceTo(var5.point()) - 0.35);
   }

   public boolean glowing() {
      int var1 = __$h.e;
      mu var10000 = this;
      if (var1 == 0) {
         if (!this.w) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.H == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.H.f();
      return var1 != 0 ? var2 : var2;
   }

   public void render(PoseStack var1, CameraRenderState var2, Object var3, boolean var4, boolean var5) {
      int var6 = __$h.e;
      Object var10000 = this;
      if (var6 == 0) {
         if (!this.M) {
            return;
         }

         var10000 = this;
      }

      if (var6 == 0) {
         if (((mu)var10000).H == null) {
            return;
         }

         var10000 = this.v;
      }

      if (var10000 == var3) {
         label43: {
            label42: {
               var10000 = var4;
               if (var6 == 0) {
                  if (!var4) {
                     break label42;
                  }

                  var10000 = this;
                  if (var6 != 0) {
                     break label43;
                  }

                  var10000 = this.w;
               }

               if (!var10000) {
                  return;
               }
            }

            var10000 = this;
         }

         boolean var10004 = var4;
         if (var6 == 0) {
            var10004 = !var4;
         }

         ((mu)var10000).H.G(var1, var2, var5, var10004, var4 ? 0.3 : 1.0);
      }
   }

   public void endFrame() {
      int var1 = __$h.e;
      mu var10000 = this;
      if (var1 == 0) {
         if (this.H == null) {
            return;
         }

         var10000 = this;
      }

      var10000.H.W();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
