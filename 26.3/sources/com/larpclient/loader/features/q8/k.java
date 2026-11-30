package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.pt;
import com.larpclient.sd;
import com.larpclient.loader.fm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

public final class k implements fm {
   private final mw.j D = new mw.j();
   private final ArrayList<Particle> A = new ArrayList<>();
   private com.larpclient.loader.features.q8.k.r h;
   private final w Z = new w();
   private final j1 Q = new j1();
   private Object g;
   private Object O;
   private static  String[] a;
   private static  String[] b;

   private static boolean C(com.larpclient.loader.fm.b var0) {
      int var1 = __$h.e;
      boolean var10000 = var0.mode().equals("Terrain");
      if (var1 == 0) {
         if (!var10000) {
            var10000 = var0.mode().equals("Star of David");
            if (var1 != 0) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public void clearEffects() {
      this.Q.e();
      this.D.L();
      this.h = null;
      int var10000 = __$h.e;
      Iterator var2 = this.A.iterator();
      int var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            Particle var3 = (Particle)var2.next();
            if (var1 != 0) {
               break;
            }

            var3.remove();
            if (var1 == 0) {
               continue;
            }
         }

         this.A.clear();
         bc.G();
         break;
      }
   }

   public void clear() {
      this.Z.X();
      this.clearEffects();
      this.g = this.O = null;
   }

   public void prepare(com.larpclient.loader.fm.b var1, boolean var2) {
      k var6 = null;
      int var10000 = __$h.e;
      this.h = null;
      int var3 = var10000;
      int var4 = mw.p(var1.mode());
      var10000 = (var2 ? 1 : 0);
      if (var3 == 0) {
         if (var2 == false) {
            return;
         }

         var10000 = var4;
      }

      label32: {
         if (var3 == 0) {
            if (var10000 < 0) {
               return;
            }

            var6 = this;
            if (var3 != 0) {
               break label32;
            }

            var10000 = (this.D.N().isEmpty() ? 1 : 0);
         }

         if (var10000 != 0) {
            return;
         }

         var6 = this;
      }

      var6.h = new com.larpclient.loader.features.q8.k.r(
         var4, var1.circleColor(), var1.circleSize(), var1.circleDuration(), var1.circleWalls(), (float)var1.glow(), pt.S()
      );
      bc.u(var1.circleColor2());
   }

   private w.h Y(ClientLevel var1, LocalPlayer var2, boolean var3) {
      k var10000;
      int var4 = __$h.e;
      var10000 = this;
      label18:
      if (var4 == 0) {
         if (this.g == var1) {
            var10000 = this;
            if (var4 != 0) {
               break label18;
            }

            if (this.O == var2) {
               return new w.h(this.g, var2, var2.position(), var2.onGround(), var3);
            }
         }

         this.clear();
         this.g = var1;
         var10000 = this;
      }

      var10000.O = var2;
      return new w.h(this.g, var2, var2.position(), var2.onGround(), var3);
   }

   public void groundJump(com.larpclient.loader.fm.b var1, ClientLevel var2, LocalPlayer var3, boolean var4) {
      this.D(var1, var3, this.Z.Y(this.Y(var2, var3, var4)));
   }

   public void afterMovement(com.larpclient.loader.fm.b var1, ClientLevel var2, LocalPlayer var3, boolean var4) {
      this.Q.Z(pt.i());
      this.D.H(pt.i(), var1.circleDuration());
      this.A.removeIf(var0 -> {
         int var1x = __$h.e;
         boolean var10000 = var0.isAlive();
         if (var1x == 0) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.D(var1, var3, this.Z.M(this.Y(var2, var3, var4)));
   }

   private void D(com.larpclient.loader.fm.b var1, LocalPlayer var2, w.d var3) {
      int var11 = 0;
      int var4 = __$h.e;
      com.larpclient.loader.fm.b var10000 = var1;
      if (var4 == 0) {
         if (!w.h(var1.trigger(), var3.event())) {
            return;
         }

         var10000 = var1;
      }

      if (var4 == 0) {
         if (C(var10000)) {
            j1.j var10 = this.t(var1, var3.source(), pt.i(), var1.mode().equals("Terrain") ? Z(var2, var3.source().y) : null);
            if (var10 != null) {
               this.Q.k(var10);
            }

            return;
         }

         var10000 = var1;
      }

      label82: {
         if (var4 == 0) {
            if (var10000.sprinting()) {
               var11 = (var2.isSprinting() ? 1 : 0);
               if (var4 != 0) {
                  break label82;
               }

               if (var11 == 0) {
                  return;
               }
            }

            var10000 = var1;
         }

         var11 = mw.p(var10000.mode());
      }

      label73: {
         int var5 = var11;
         if (var4 == 0) {
            if (var5 < 0) {
               break label73;
            }

            this.D.q(new mw.z(var3.source(), pt.i(), ThreadLocalRandom.current().nextFloat()));
         }

         if (var4 == 0) {
            return;
         }
      }

      ParticleOptions var6 = mw.q(var1.mode());
      if (var6 != null) {
         for (Vec3 var8 : mw.D(var3.source(), var1.particleRadius(), var1.points())) {
            label62: {
               Object var12 = this;
               if (var4 == 0) {
                  if (this.A.size() != 384) {
                     break label62;
                  }

                  var12 = this.A.removeFirst();
               }

               ((Particle)var12).remove();
            }

            Particle var9 = Minecraft.getInstance().particleEngine.createParticle(var6, var8.x, var8.y, var8.z, 0.0, 0.02, 0.0);
            if (var9 != null) {
               this.A.add(var9);
            }

            if (var4 != 0) {
               break;
            }
         }
      }
   }

   public j1.j t(com.larpclient.loader.fm.b var1, Vec3 var2, double var3, com.larpclient.loader.features.q8.b4.x var5) {
      java.lang.String var12 = null;
      int var14 = 0;
      int var6 = __$h.e;
      com.larpclient.loader.fm.b var10000 = var1;
      if (var6 == 0) {
         if (!C(var1)) {
            return null;
         }

         var10000 = var1;
      }

      boolean var7;
      List var8;
      label57: {
         label63: {
            String var10001;
            label64: {
               var7 = var10000.mode().equals("Star of David");
               var8 = var7 ? bq.Y : b4.L(var2, var1.radius(), var5);
               boolean var11 = var8.isEmpty();
               if (var6 == 0) {
                  if (var11) {
                     return null;
                  }

                  var12 = var1.theme();
                  var10001 = "Theme";
                  if (var6 != 0) {
                     break label64;
                  }

                  var11 = var12.equals(var10001);
               }

               if (var11) {
                  var14 = com.larpclient.mk.W;
                  break label57;
               }

               var10000 = var1;
               if (var6 != 0) {
                  break label63;
               }

               var12 = var1.theme();
               var10001 = "White";
            }

            if (var12.equals(var10001)) {
               var14 = -1;
               break label57;
            }

            var10000 = var1;
         }

         var14 = var10000.color();
      }

      int var9 = var14;
      byte var15 = (byte)(var1.theme().equals("Theme") ? 1 : 0);
      if (var6 == 0) {
         var15 = (byte)(var15 != 0 ? com.larpclient.mk.x : var9);
      }

      byte var10 = var15;
      return new j1.j(
         var2,
         var3,
         var1.radius(),
         var1.duration(),
         var1.wave(),
         var1.thickness(),
         var9,
         var10,
         var1.opacity(),
         var1.glow(),
         var8,
         var7 ? com.larpclient.loader.features.q8.j1.k.Y : com.larpclient.loader.features.q8.j1.k.h
      );
   }

   private static com.larpclient.loader.features.q8.b4.x Z(LocalPlayer var0, double var1) {
      ClientLevel var3 = Minecraft.getInstance().level;
      CollisionContext var4 = CollisionContext.of(var0);
      return (var4x, var5) -> {
         int var10000 = __$h.e;
         ArrayList var7 = new ArrayList();
         int var6 = var10000;
         int var8 = (int)Math.floor(var1);
         int var9 = var8 - 3;

         while (var9 <= var8 + 3) {
            label64: {
               BlockPos var10 = new BlockPos(var4x, var9, var5);
               ClientLevel var14 = var3;
               if (var6 == 0) {
                  if (!var3.hasChunkAt(var10)) {
                     break label64;
                  }

                  var14 = var3;
               }

               BlockState var11 = var14.getBlockState(var10);
               BlockState var15 = var11;
               if (var6 == 0) {
                  if (!var11.getFluidState().isEmpty()) {
                     break label64;
                  }

                  var15 = var11;
               }

               Iterator var16 = var15.getCollisionShape(var3, var10, var4).toAabbs().iterator();

               label44:
               while (true) {
                  Iterator var12 = var16;

                  while (true) {
                     if (!var12.hasNext()) {
                        break label44;
                     }

                     var16 = var12;
                     if (var6 != 0) {
                        break;
                     }

                     AABB var13 = (AABB)var12.next();
                     if (var6 != 0) {
                        return var7;
                     }

                     var7.add(var13.move(var4x, var9, var5));
                     if (var7.size() > 32) {
                        return var7;
                     }

                     if (var6 != 0) {
                        break label44;
                     }
                  }
               }
            }

            var9++;
            if (var6 != 0) {
               break;
            }
         }

         return var7;
      };
   }

   public boolean glowing() {
      int var1 = __$h.e;
      k var10000 = this;
      if (var1 == 0) {
         if (this.h != null) {
            float var3;
            int var2 = (var3 = this.h.glow() - 0.0F) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
            if (var1 != 0) {
               return (var2 != 0);
            }

            if (var2 > 0) {
               return true;
            }
         }

         var10000 = this;
      }

      byte var4 = var10000.Q.M().stream().anyMatch(var0 -> {
         int var1x = __$h.e;
         double var2x;
         int var10000x = (var2x = var0.glow() - 0.0) == 0.0 ? 0 : (var2x < 0.0 ? -1 : 1);
         if (var1x == 0) {
            var10000x = var10000x > 0 ? 1 : 0;
         }

         return (var10000x != 0);
      });
      return (boolean)(var1 != 0 ? (var4 != 0) : var4 != 0);
   }

   public void render(sd var1, boolean var2) {
      double var39 = 0;
      int var3;
      label125: {
         label128: {
            var3 = __$h.e;
            k var10000 = this;
            if (var3 == 0) {
               if (this.h == null) {
                  break label128;
               }

               var10000 = this;
            }

            com.larpclient.loader.features.q8.k.r var4 = var10000.h;
            float var5 = var2 != false ? Math.clamp(var4.glow() * 0.2F, 0.0F, 1.0F) : 1.0F;
            if (var3 != 0) {
               break label125;
            }

            if (var5 > 0.0F) {
               for (mw.z var7 : this.D.N()) {
                  float var8 = (float)((var4.now() - var7.born()) / var4.duration());
                  if (var3 != 0) {
                     break label125;
                  }

                  label113: {
                     float var36 = var8;
                     if (var3 == 0) {
                        if (!(var8 >= 0.0F)) {
                           break label113;
                        }

                        var36 = var8;
                     }

                     if (var36 < 1.0F) {
                        var1.e(var7.source(), var4.size(), var8, var7.seed(), var4.primary(), var4.style(), var4.walls(), var5);
                     }
                  }

                  if (var3 != 0) {
                     break;
                  }
               }
            }
         }

         var1.blend(((com.larpclient.h0.q)null).q);
      }

      double var32 = pt.S();

      label97:
      for (Object var37 : this.Q.M()) {
         while (true) {
            j1.j var34 = (j1.j)var37;
            if (var3 != 0) {
               return;
            }

            label83: {
               label82: {
                  byte var38 = (byte)(var2 ? 1 : 0);
                  if (var3 == 0) {
                     if (var2 == false) {
                        break label82;
                     }

                     var39 = var34.glow();
                     if (var3 != 0) {
                        break label83;
                     }

                     double var40;
                     var38 = (byte)((var40 = var39 - 0.0) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1));
                  }

                  if (var38 <= 0) {
                     continue label97;
                  }
               }

               var39 = Math.clamp((var32 - var34.born()) / var34.duration(), 0.0, 1.0);
            }

            double var35 = var39;
            int var10 = gb.o(var34.from(), var34.to(), var35);
            boolean var11 = var34.style() == com.larpclient.loader.features.q8.j1.k.Y;
            double var12 = var11 ? j1.B(var34, var32) : 1.0;
            Iterator var14 = var34.edges().iterator();

            while (true) {
               if (!var14.hasNext()) {
                  break;
               }

               var37 = var14.next();
               if (var3 != 0) {
                  break;
               }

               com.larpclient.loader.features.q8.b4.z var15 = (com.larpclient.loader.features.q8.b4.z)var37;
               double var16 = (var11 ? j1.i(var34, var32) : j1.C(var34, var15.distance(), var32)) * var34.opacity();
               if (!(var16 < 0.003)) {
                  Vec3 var18 = var15.from();
                  Vec3 var19 = var15.to();
                  double var20 = var18.x;
                  double var22 = var18.y;
                  double var24 = var18.z;
                  double var26 = var19.x;
                  double var28 = var19.y;
                  double var30 = var19.z;
                  if (var3 == 0) {
                     if (var11) {
                        var20 = bq.W(var34.source().x, var20, var12);
                        var24 = bq.W(var34.source().z, var24, var12);
                        var26 = bq.W(var34.source().x, var26, var12);
                        var30 = bq.W(var34.source().z, var30, var12);
                        var22 = var28 = var34.source().y + 0.012;
                     }

                     N(var1, var34, (boolean)var2, var10, var16, var20, var22, var24, var26, var28, var30);
                  }

                  if (var3 != 0) {
                     break;
                  }
               }
            }
         }

         if (var3 != 0) {
            break;
         }
      }

      var1.blend(((com.larpclient.h0.q)null).m);
   }

   private static void N(
      sd var0, j1.j var1, boolean var2, int var3, double var4, double var6, double var8, double var10, double var12, double var14, double var16
   ) {
      int var18 = __$h.e;
      int var10000 = (var2 ? 1 : 0);
      if (var18 == 0) {
         if (var2 != false) {
            int var19 = gb.b(var3, var4 * var1.glow() * 0.2);
            var0.w(var6, var8, var10, var12, var14, var16, var1.thickness() * 2.0, var1.thickness() * 2.0, var19, var19);
            if (var18 == 0) {
               return;
            }
         }

         var10000 = 0;
      }

      int var23 = var10000;

      label29: {
         while (var23 < 3) {
            double var26;
            var10000 = (var26 = var1.glow() - 0.0) == 0.0 ? 0 : (var26 < 0.0 ? -1 : 1);
            if (var18 != 0 || var18 != 0) {
               break label29;
            }

            if (var10000 <= 0) {
               break;
            }

            double var20 = var1.thickness() * (2.0 + var23 * 1.5);
            int var22 = gb.b(var3, var4 * var1.glow() * 0.065 / (var23 + 1));
            var0.w(var6, var8, var10, var12, var14, var16, var20, var20, var22, var22);
            var23++;
            if (var18 != 0) {
               break;
            }
         }

         var10000 = gb.b(gb.o(var3, var3 & 0xFF000000 | 16777215, 0.4), var4);
      }

      var23 = var10000;
      var0.w(var6, var8, var10, var12, var14, var16, var1.thickness(), var1.thickness(), var23, var23);
   }

   public RenderType circleType(int var1, boolean var2) {
      return bc.w(var1, var2);
   }

   public boolean drawCircle(PreparedRenderType var1, ExecuteInfo var2) {
      return bc.G(var1, var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class r { public r(Object... args) {} 
    public static int glow(Object... args) { return 0; }

    public static float now(Object... args) { return 0; }

    public static float duration(Object... args) { return 0; }

    public static int size(Object... args) { return 0; }

    public static <T> T primary(Object... args) { return null; }

    public static <T> T style(Object... args) { return null; }

    public static <T> T walls(Object... args) { return null; }
}
}
