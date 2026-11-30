package com.larpclient.loader.features.q8;

import com.larpclient.ae;
import com.larpclient.as;
import com.larpclient.g6;
import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.k1;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.q6;
import com.larpclient.as.o;
import com.larpclient.k1.a;
import com.larpclient.loader.fi;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class b8 implements fi {
   private static final double d = 4.0;
   private final as J = new as("Chams");
   private final com.larpclient.ae.p k = new com.larpclient.ae.p();
   private List<o> v = List.of();
   private com.larpclient.ae.w n;
   private a D = com.larpclient.k1.a.Z;
   private double h = 1.0;
   private float z;
   private Object x;
   private Object X;
   private boolean T;
   private boolean r;
   private static  String[] a;
   private static  String[] b;

   public void prepare(com.larpclient.loader.fi.r var1, float var2, Frustum var3, boolean var4) {
      this.A(var1, var2, var3, var4);
   }

   private void A(com.larpclient.loader.fi.r var1, float var2, Frustum var3, boolean var4) {

      Minecraft var16 = null;
      int var10000 = __$h.e;
      this.v = List.of();
      int var5 = var10000;
      this.n = null;
      if (var4) {
         Minecraft var6;
         label90: {
            var6 = Minecraft.getInstance();
            ae var7 = var1.appearance();
            this.x = var6.level;
            this.X = var6.player;
            b8 var14 = this;
            if (var5 == 0) {
               this.T = (Boolean)var1.throughWalls().getValue();
               this.n = var7.r((Boolean)var1.teamColors().getValue());
               this.D = t((String)var1.style().getValue());
               this.h = (Double)var1.patternScale().getValue();
               this.z = this.k.x(pt.S(), (Double)var7.f.getValue() / 4.0);
               if (this.D == com.larpclient.k1.a.Z) {
                  break label90;
               }

               var14 = this;
            }

            com.larpclient.ae.w var8 = var14.n;
            this.n = new com.larpclient.ae.w(
               var8.color1(),
               var8.color2(),
               var8.lineWidth(),
               var8.scale(),
               ((Double)var1.styleOpacity().getValue()).floatValue(),
               var8.outline(),
               var8.radius(),
               var8.intensity(),
               var8.phase(),
               var8.entityColor()
            );
         }

         ArrayList var13;
         label94: {
            label95: {
               var13 = new ArrayList();
               boolean var15 = (Boolean)var1.renderSelf().getValue();
               if (var5 == 0) {
                  if (!var15) {
                     break label94;
                  }

                  var16 = var6;
                  if (var5 != 0) {
                     break label95;
                  }

                  var15 = var6.options.getCameraType().isFirstPerson();
               }

               if (var15) {
                  break label94;
               }

               var16 = var6;
            }

            if (var5 == 0 && var16.player.isAlive()) {
               var13.add(new o(k1.P(var6.player, var2), I(var1, var6.player)));
            }
         }

         b8.g var9 = b8.g.of(var3, this.n);
         int var10 = 0;
         Iterator var11 = q6.g(
               var6.level.entitiesForRendering(),
               var6.player,
               (Double)var1.range().getValue(),
               ((Double)var1.limit().getValue()).intValue() - var13.size(),
               var1x -> {
                  int var2x = __$h.e;
                  Entity var10000x = var1x;
                  if (var2x == 0) {
                     if (!(var1x instanceof LivingEntity)) {
                        return false;
                     }

                     var10000x = var1x;
                  }

                  LivingEntity var3x = (LivingEntity)var10000x;
                  Boolean var4x = var3x;
                  if (var2x == 0) {
                     if (!var3x.isAlive()) {
                        return false;
                     }

                     var4x = var1x;
                  }

                  label29: {
                     if (var2x == 0) {
                        if (var4x instanceof Player) {
                           var4x = (Boolean)var1.players().getValue();
                           break label29;
                        }

                        var4x = (Boolean)var1.mobs().getValue();
                     }

                     var4x = var4x;
                  }

                  boolean var6x = var4x;
                  return var2x != 0 ? var6x : var6x;
               }
            )
            .iterator();

         while (true) {
            if (var11.hasNext()) {
               Entity var12 = (Entity)var11.next();
               if (var5 != 0) {
                  break;
               }

               label54:
               if (var5 == 0) {
                  if (var9 != null) {
                     boolean var17 = var9.reaches(var12);
                     if (var5 != 0) {
                        break label54;
                     }

                     if (!var17) {
                        var10++;
                        if (var5 == 0) {
                           continue;
                        }
                     }
                  }

                  var13.add(new o(k1.P(var12, var2), gb.b(I(var1, var12), q6.o(var6.player.distanceTo(var12), (Double)var1.range().getValue()))));
               }

               if (var5 == 0) {
                  continue;
               }
            }

            this.v = List.copyOf(var13);
            q2.i("Chams models", this.v.size());
            q2.i("Chams off-screen skipped", var10);
            break;
         }

         if (var9 == null && var3 != null) {
            b8 var18 = this;
            if (var5 == 0) {
               if (this.r) {
                  return;
               }

               var18 = this;
            }

            var18.r = true;
            gw.b("Chams", "World projection not captured yet; off-screen targets are drawn this frame", new Object[0]);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean render(PoseStack var1, g6 var2, Object var3, Object var4) {
      int var15 = 0;
      b8 var14;
      label58: {
         int var5 = __$h.e;
         var14 = this;
         if (var5 == 0) {
            if (this.x != var3) {
               return false;
            }

            var14 = this;
            if (var5 != 0) {
               break label58;
            }

            var14 = (b8)this.X;
         }

         if (var14 != var4) {
            return false;
         }

         var14 = this;
      }

      if (var14.n != null) {
         var2.e();
         long var6 = q2.W();
         boolean var10 = false /* VF: Semaphore variable */;

         short var10001;
         try {
            var10 = true;
            this.J.Y(this.v, var1, this.n, this.T, this.D, this.h, this.z);
            var15 = 29344;
            var10001 = 1458;
            var10 = false;
         } finally {
            if (var10) {
               q2.h(a(29357, -17561), var6);
            }
         }

         q2.h(a(var15, var10001), var6);
         return true;
      } else {
         return false;
      }
   }

   public boolean stale(Object var1, Object var2) {
      int var3 = __$h.e;
      Object var10000 = this;
      if (var3 == 0) {
         if (this.x == null) {
            return false;
         }

         if (var3 != 0) {
            return this != var2;
         }

         var10000 = this.x;
      }

      return var10000 != var1 ? true : this.X != var2;
   }

   public static a t(String var0) {
      int var10000;
      String var2 = var0;
      byte var3 = -1;
      int var1 = __$h.e;
      var10000 = var2.hashCode();
      label60:
      if (var1 == 0) {
         switch (var10000) {
            case -1901891230:
               var10000 = (var2.equals("Plasma") ? 1 : 0);
               if (var1 != 0) {
                  break label60;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case -294986939:
               var10000 = (var2.equals("Force Field") ? 1 : 0);
               if (var1 != 0) {
                  break label60;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 == 0) {
                  break;
               }
            case -1589095550:
               var10000 = (var2.equals("Fracture") ? 1 : 0);
               if (var1 != 0) {
                  break label60;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 == 0) {
                  break;
               }
            case 2125565744:
               var10000 = (var2.equals("Galaxy") ? 1 : 0);
               if (var1 != 0) {
                  break label60;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 == 0) {
                  break;
               }
            case 1062183912:
               var10000 = (var2.equals("Wireframe") ? 1 : 0);
               if (var1 != 0) {
                  break label60;
               }

               if (var10000 != 0) {
                  var3 = 4;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> com.larpclient.k1.a.Q;
         case 1 -> com.larpclient.k1.a.a;
         case 2 -> com.larpclient.k1.a.W;
         case 3 -> com.larpclient.k1.a.V;
         case 4 -> com.larpclient.k1.a.E;
         default -> com.larpclient.k1.a.Z;
      };
   }

   private static int I(com.larpclient.loader.fi.r var0, Entity var1) {
      int var2 = __$h.e;
      com.larpclient.loader.fi.r var10000 = var0;
      if (var2 == 0) {
         if ((Boolean)var0.teamColors().getValue()) {
            return 0xFF000000 | var1.getTeamColor();
         }

         var10000 = var0;
      }

      int var3 = (var10000.style().b("Gradient") ? 1 : 0);
      if (var2 == 0) {
         if (var3 != 0) {
            return -1;
         }

         var3 = -16777216;
      }

      return var3 | (Integer)var0.appearance().Q.getValue();
   }

   public void clear() {
      this.v = List.of();
      this.n = null;
      this.x = this.X = null;
      this.J.close();
      this.k.Z();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   record g(Frustum frustum, double camX, double camY, double camZ, double blocksPerPixelPerDistance) {
      private static final double MODEL_SLACK = 1.0;

      static b8.g of(Frustum var0, com.larpclient.ae.w var1) {
         int var2 = __$h.e;
         if (var0 != null && var1 != null) {
            Matrix4f var3 = new Matrix4f();
            if (!com.larpclient.bn.j(var3)) {
               return null;
            }

            double var5;
            double var7;
            double var10000;
            label48: {
               RenderTarget var4 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
               var5 = Math.abs(var3.m00()) * var4.width;
               var7 = Math.abs(var3.m11()) * var4.height;
               var10000 = var5;
               double var10001 = 0.0;
               if (var2 == 0) {
                  if (!(var5 > 0.0)) {
                     return null;
                  }

                  var10000 = var7;
                  if (var2 != 0) {
                     break label48;
                  }

                  var10001 = 0.0;
               }

               if (!(var10000 > var10001)) {
                  return null;
               }

               var10000 = Math.ceil(Math.max(var1.lineWidth(), 1.0F));
            }

            double var12;
            label27: {
               com.larpclient.ae.w var11 = var1;
               if (var2 == 0) {
                  if (!var1.glowing()) {
                     var12 = 0.0;
                     break label27;
                  }

                  var11 = var1;
               }

               var12 = Math.ceil(Math.clamp(var11.radius(), 1.0F, 32.0F));
            }

            double var9 = var10000 + var12 + 2.0;
            return new b8.g(var0, var0.getCamX(), var0.getCamY(), var0.getCamZ(), var9 * 2.0 / Math.min(var5, var7) * 1.5);
         } else {
            return null;
         }
      }

      boolean reaches(Entity var1) {
         int var2 = __$h.e;
         Entity var10000 = var1;
         if (var2 == 0) {
            if (var1 instanceof EnderDragon) {
               return true;
            }

            var10000 = var1;
         }

         AABB var3 = var10000.getBoundingBox().expandTowards(var1.xo - var1.getX(), var1.yo - var1.getY(), var1.zo - var1.getZ());
         Vec3 var4 = var3.getCenter();
         double var5 = Math.max(var3.getXsize(), Math.max(var3.getYsize(), var3.getZsize())) * 0.87;
         double var7 = Math.sqrt(var4.distanceToSqr(this.camX, this.camY, this.camZ)) + var5 + 1.0;
         return this.frustum.isVisible(var3.inflate(1.0 + var7 * this.blocksPerPixelPerDistance));
      }
   }
}
