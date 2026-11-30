package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.r2;
import com.larpclient.r_;
import com.larpclient.sd;
import com.larpclient.loader.uj;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ja implements uj {
   private final com.larpclient.bp o = new com.larpclient.bp();
   private Object W;
   private Object i;
   private Vec3 b;
   private VoxelShape C;
   private com.larpclient.ms n;
   private BlockPos y;
   private int s = -1;
   private boolean B;
   private boolean A;
   private static  RenderStateDataKey<ja.z> f;
   private static  String[] a;
   private static  String[] c;

   public void clear() {
      this.o.G();
      this.n = null;
      this.C = null;
      this.y = null;
      this.W = this.i = null;
      this.b = null;
      this.B = this.A = false;
   }

   public void extract(com.larpclient.loader.uj.x var1, LevelExtractionContext var2, HitResult var3, boolean var4) {
      int var5 = __$h.e;
      LevelRenderState var6 = var2.levelState();
      if (var5 == 0) {
         var6.setData(f, null);
         if (var4) {
            ja var15;
            label105: {
               Vec3 var8;
               label104: {
                  label103: {
                     Minecraft var7 = Minecraft.getInstance();
                     var8 = var2.camera().position();
                     if (var5 == 0) {
                        if (this.W == var2.level()) {
                           var15 = this;
                           if (var5 != 0) {
                              break label103;
                           }

                           if (this.i == var7.player) {
                              var15 = this;
                              if (var5 != 0) {
                                 break label103;
                              }

                              if (this.s == com.larpclient.bk.U) {
                                 var15 = this;
                                 if (var5 != 0) {
                                    break label105;
                                 }

                                 if (this.b == null) {
                                    break label104;
                                 }

                                 var15 = this;
                                 if (var5 != 0) {
                                    break label105;
                                 }

                                 if (!(this.b.distanceTo(var8) > 8.0)) {
                                    break label104;
                                 }
                              }
                           }
                        }

                        this.clear();
                        this.W = var2.level();
                        this.i = var7.player;
                     }

                     var15 = this;
                  }

                  var15.s = com.larpclient.bk.U;
               }

               this.b = var8;
               var15 = this;
            }

            if (var15.B) {
               return;
            }

            try {
               AABB var10;
               BlockOutlineRenderState var9 = var2.levelState().blockOutlineRenderState;
               var10 = null;
               this.y = null;
               label78:
               if (var9 != null) {
                  HitResult var16 = var3;
                  if (var5 == 0) {
                     if (var3 == null) {
                        break label78;
                     }

                     var16 = var3;
                  }

                  label72:
                  if (var16.getType() == Type.BLOCK) {
                     VoxelShape var11 = var9.shape();
                     var15 = this;
                     if (var5 == 0) {
                        this.n = this.i(var11);
                        if (this.n != null) {
                           this.y = var9.pos();
                           var10 = this.n.bounds().move(this.y);
                           break label72;
                        }

                        var15 = this;
                     }

                     if (var5 == 0) {
                        if (var15.A) {
                           break label72;
                        }

                        var15 = this;
                     }

                     var15.A = true;
                     gw.C("BlockOverlay", "Empty or complex selection shape; keeping native outline (limits: {} edges, {} boxes)", new Object[]{128, 32});
                  }
               }

               com.larpclient.bp.g var14 = this.o.s(var10, pt.S(), (Double)var1.transition().getValue() / 1000.0);
               ja.z var12 = this.n != null && var14.bounds() != null
                  ? new ja.z(
                     this.y,
                     this.n,
                     var14.bounds().inflate(0.002),
                     var14.alpha(),
                     var1.colorMode().b("Theme") ? com.larpclient.mk.W : (Integer)var1.color().getValue(),
                     (Double)var1.opacity().getValue(),
                     (Double)var1.width().getValue(),
                     var1.fill().getValue() ? (Double)var1.fillOpacity().getValue() : 0.0,
                     (Double)var1.glow().getValue()
                  )
                  : null;
               var6.setData(f, var12);
            } catch (RuntimeException var13) {
               this.B = true;
               this.y = null;
               gw.F(a(-32516, -25097), "Selection extraction failed; native outline retained, retry on resource reload", var13);
            }

            return;
         }

         this.clear();
      }
   }

   private com.larpclient.ms i(VoxelShape var1) {
      if (var1 != this.C) {
         this.n = com.larpclient.ms.build(var1);
         this.C = var1;
      }

      return this.n;
   }

   private static ja.z c(LevelRenderState var0) {
      return (ja.z)var0.getData(f);
   }

   public boolean replaces(BlockPos var1, LevelRenderState var2) {
      int var10000 = __$h.e;
      ja.z var4 = c(var2);
      int var3 = var10000;
      boolean var5 = this.B;
      if (var3 == 0) {
         if (this.B) {
            return false;
         }

         var5 = r2.B();
      }

      if (var5 && var4 != null) {
         var5 = var1.equals(var4.selected);
         if (var3 != 0) {
            return var5;
         }

         if (var5) {
            return true;
         }
      }

      return false;
   }

   public boolean glowing(LevelRenderState var1) {
      int var10000 = __$h.e;
      ja.z var3 = c(var1);
      int var2 = var10000;
      ja.z var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      double var5 = var4.alpha;
      if (var2 == 0) {
         if (!(var4.alpha > 0.001)) {
            return false;
         }

         var5 = var3.glow;
      }

      double var7;
      var10000 = (var7 = var5 - 0.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      return (boolean)(var2 != 0 ? (var10000 != 0) : var10000 > 0);
   }

   public void render(sd var1, boolean var2, LevelRenderState var3) {
      int var10000 = __$h.e;
      ja.z var5 = c(var3);
      int var4 = var10000;
      ja.z var8 = var5;
      if (var4 == 0) {
         if (var5 == null) {
            return;
         }

         var8 = var5;
      }

      double var10;
      var10000 = (var10 = var8.alpha - 0.001) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      if (var4 == 0) {
         if (var10000 < 0) {
            return;
         }

         var10000 = (var2 ? 1 : 0);
      }

      label32: {
         if (var4 == 0) {
            if (var10000 == 0) {
               break label32;
            }

            double var11;
            var10000 = (var11 = var5.glow - 0.0) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
         }

         if (var10000 <= 0) {
            return;
         }
      }

      long var6 = q2.W();
      r_.L(var1, (boolean)var2, var5.geometry, var5.bounds, var5.alpha, var5.color, var5.opacity, var5.width, var5.fillOpacity, var5.glow);
      q2.h(var2 != false ? "BlockOverlay glow" : "BlockOverlay base", var6);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record z(
      BlockPos selected, com.larpclient.ms geometry, AABB bounds, double alpha, int color, double opacity, double width, double fillOpacity, double glow
   ) {
   }
}
