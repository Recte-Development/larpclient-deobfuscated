package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.sd;
import com.larpclient.module.w6;
import com.larpclient.module.xl;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart.Polygon;
import net.minecraft.client.model.geom.ModelPart.Vertex;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class ma implements com.larpclient.loader.k {
   private static final long p = 1000000000L;
   private static final long L = 450000000L;
   private static final long K = 800000000L;
   private static final double v = 6.25;
   private static  long i;
   private final Map<Integer, com.larpclient.loader.features.q8.ma.v> Y = new HashMap<>();
   private final List<ma.w> y = new ArrayList<>();
   private final List<ma.m> O = new ArrayList<>();
   private final List<com.larpclient.loader.features.q8.ma.j> X = new ArrayList<>();
   private boolean a = true;
   private Vector3f b = new Vector3f(0.0F, 0.0F, 1.0F);
   private double D;
   private double h;
   private double Z;
   private EndCrystalModel F;
   private final EndCrystalRenderState l = new EndCrystalRenderState();
   private boolean o;
   private w6 m;
   private static  String[] c;
   private static  String[] d;

   public void enable() {
      this.a = true;
      this.o = false;
   }

   public void clear() {
      this.Y.clear();
      this.y.clear();
      this.O.clear();
      this.X.clear();
      this.a = true;
   }

   public void reload() {
      this.clear();
      j_.G();
   }

   public void prepare(w6 var1, float var2, CameraRenderState var3) {

      Boolean var37 = null;
      com.larpclient.loader.features.q8.ma.j var38 = null;
      com.larpclient.loader.features.q8.ma.v var40 = null;
      com.larpclient.loader.features.q8.ma.v var42 = null;
      int var46 = 0;
      ma var49 = null;
      int var10000 = __$h.e;
      this.m = var1;
      int var4 = var10000;
      Minecraft var5 = Minecraft.getInstance();
      if (var4 == 0) {
         if (var5.level != null && var5.player != null) {
            long var6;
            label247: {
               label255: {
                  this.b = new Vector3f(0.0F, 0.0F, 1.0F).rotate(var3.orientation);
                  this.D = var3.pos.x;
                  this.h = var3.pos.y;
                  this.Z = var3.pos.z;
                  var6 = System.nanoTime();
                  Object var36 = this;
                  if (var4 == 0) {
                     if (this.a) {
                        break label255;
                     }

                     var36 = var1.J.getValue();
                  }

                  var37 = (Boolean)var36;
                  if (var4 != 0) {
                     break label247;
                  }

                  if (var37) {
                     var37 = true;
                     break label247;
                  }
               }

               var37 = false;
            }

            boolean var8 = var37;
            boolean var9 = (Boolean)var1.K.getValue();
            float var10 = ((Double)var1.O.getValue()).floatValue();
            Iterator var11 = this.Y.values().iterator();

            while (true) {
               if (var11.hasNext()) {
                  com.larpclient.loader.features.q8.ma.v var12 = (com.larpclient.loader.features.q8.ma.v)var11.next();
                  var12.v = false;
                  if (var4 != 0) {
                     break;
                  }

                  if (var4 == 0) {
                     continue;
                  }
               }

               var11 = var5.level.entitiesForRendering().iterator();
               break;
            }

            label227:
            while (true) {
               if (var11.hasNext()) {
                  var38 = var11.next();
                  if (var4 != 0) {
                     break;
                  }

                  Entity var29 = (Entity)var38;
                  Entity var39 = var29;
                  if (var4 == 0) {
                     if (!(var29 instanceof EndCrystal)) {
                        continue;
                     }

                     var39 = var29;
                  }

                  EndCrystal var13;
                  com.larpclient.loader.features.q8.ma.v var14;
                  label266: {
                     var13 = (EndCrystal)var39;
                     var14 = this.Y.get(var13.getId());
                     label220:
                     if (var4 == 0) {
                        if (var14 != null) {
                           var40 = var14;
                           if (var4 != 0) {
                              break label266;
                           }

                           if (var14.b == var13) {
                              break label220;
                           }
                        }

                        this.Y.put(var13.getId(), var14 = new com.larpclient.loader.features.q8.ma.v(var13, var6, var8));
                     }

                     var14.v = true;
                     var14.d = Mth.lerp(var2, var13.xo, var13.getX());
                     var14.n = Mth.lerp(var2, var13.yo, var13.getY());
                     var14.f = Mth.lerp(var2, var13.zo, var13.getZ());
                     var14.Y = var13.time + var2;
                     var14.R = var14.n + 1.2 + i(var14.Y, var9);
                     var14.W = var14.Y * 0.0523599F * var10 + var14.S * 6.2832F;
                     var40 = var14;
                  }

                  label258: {
                     byte var41 = var40.s;
                     if (var4 == 0) {
                        if (var40.s == 0) {
                           break label258;
                        }

                        var41 = (byte)(var13.isRemoved() ? 1 : 0);
                     }

                     if (var4 == 0) {
                        if (var41 != 0) {
                           break label258;
                        }

                        long var50;
                        var41 = (byte)((var50 = var6 - var14.P - 450000000L) == 0L ? 0 : (var50 < 0L ? -1 : 1));
                     }

                     if (var41 > 0) {
                        var14.s = (byte)(false ? 1 : 0);
                     }
                  }

                  if (var4 == 0) {
                     continue;
                  }
               }

               this.a = false;
               var11 = this.X.iterator();

               while (var11.hasNext()) {
                  var38 = (com.larpclient.loader.features.q8.ma.j)var11.next();
                  if (var4 != 0) {
                     break label227;
                  }

                  Object var30 = var38;
                  if (!this.J((com.larpclient.loader.features.q8.ma.j)var30)) {
                     com.larpclient.loader.features.q8.ma.v var32 = null;
                     double var34 = 1.0;
                     Iterator var16 = this.Y.values().iterator();

                     while (true) {
                        if (var16.hasNext()) {
                           var42 = (com.larpclient.loader.features.q8.ma.v)var16.next();
                           if (var4 != 0) {
                              break;
                           }

                           com.larpclient.loader.features.q8.ma.v var17 = var42;
                           com.larpclient.loader.features.q8.ma.v var43 = var17;
                           if (var4 == 0) {
                              if (var17.s) {
                                 continue;
                              }

                              var43 = var17;
                           }

                           if (var4 == 0) {
                              if (var43.L > var30.nanos()) {
                                 continue;
                              }

                              var43 = var17;
                           }

                           label182: {
                              double var18 = var43.d - var30.x();
                              double var20 = var17.n - var30.y();
                              double var22 = var17.f - var30.z();
                              double var24 = var18 * var18 + var20 * var20 + var22 * var22;
                              if (var4 == 0) {
                                 if (!(var24 < var34)) {
                                    break label182;
                                 }

                                 var34 = var24;
                              }

                              var32 = var17;
                           }

                           if (var4 == 0) {
                              continue;
                           }
                        }

                        var42 = var32;
                        break;
                     }

                     if (var42 != null) {
                        this.G(var32, var6, true);
                     }

                     if (var4 != 0) {
                        break;
                     }
                  }
               }

               this.X.clear();
               var11 = this.Y.values().iterator();

               while (var11.hasNext()) {
                  var38 = (com.larpclient.loader.features.q8.ma.v)var11.next();
                  if (var4 != 0) {
                     break label227;
                  }

                  Object var31;
                  var31 = var38;
                  var10000 = (int)var31;
                  label154:
                  if (var4 == 0) {
                     if (((com.larpclient.loader.features.q8.ma.v)var31).v) {
                        var10000 = (int)var31;
                        if (var4 != 0) {
                           break label154;
                        }

                        if (!((com.larpclient.loader.features.q8.ma.v)var31).b.isRemoved()) {
                           continue;
                        }
                     }

                     var10000 = (int)var31;
                  }

                  label147: {
                     label262: {
                        RemovalReason var33 = var10000.b.getRemovalReason();
                        RemovalReason var45 = var33;
                        if (var4 == 0) {
                           if (var33 == RemovalReason.UNLOADED_TO_CHUNK) {
                              break label262;
                           }

                           var45 = var33;
                        }

                        if (var4 == 0) {
                           if (var45 == RemovalReason.UNLOADED_WITH_PLAYER) {
                              break label262;
                           }

                           var45 = var33;
                        }

                        if (var45 != RemovalReason.CHANGED_DIMENSION) {
                           var46 = 0;
                           break label147;
                        }
                     }

                     var46 = 1;
                  }

                  byte var35 = var46;
                  if (var4 == 0) {
                     label130:
                     if (!(((com.larpclient.loader.features.q8.ma.v)var31).s != 0)) {
                        byte var47 = var35;
                        if (var4 == 0) {
                           if (var35 != 0) {
                              break label130;
                           }

                           double var51;
                           var47 = (byte)((
                                    var51 = var5.player
                                          .distanceToSqr(
                                             ((com.larpclient.loader.features.q8.ma.v)var31).d,
                                             ((com.larpclient.loader.features.q8.ma.v)var31).n,
                                             ((com.larpclient.loader.features.q8.ma.v)var31).f
                                          )
                                       - 16384.0
                                 )
                                 == 0.0
                              ? 0
                              : (var51 < 0.0 ? -1 : 1));
                        }

                        if (var47 < 0) {
                           this.G((com.larpclient.loader.features.q8.ma.v)var31, var6, false);
                        }
                     }

                     var11.remove();
                  }

                  if (var4 != 0) {
                     break;
                  }
               }

               var38 = var1.z.getValue();
               break;
            }

            label264: {
               long var28 = (long)((Double)var38 * 1.0E9);
               this.y.removeIf(var4x -> {
                  int var5x = __$h.e;
                  long var6x;
                  int var10000x = (var6x = var6 - var4x.nanos() - var28) == 0L ? 0 : (var6x < 0L ? -1 : 1);
                  if (var5x == 0) {
                     var10000x = var10000x > 0 ? 1 : 0;
                  }

                  return (var10000x != 0);
               });
               boolean var48 = this.O.removeIf(var2x -> {
                  int var3x = __$h.e;
                  long var4x;
                  int var10000x = (var4x = var6 - var2x.j - 1000000000L) == 0L ? 0 : (var4x < 0L ? -1 : 1);
                  if (var3x == 0) {
                     var10000x = var10000x > 0 ? 1 : 0;
                  }

                  return (var10000x != 0);
               });
               if (var4 == 0) {
                  if (this.o) {
                     return;
                  }

                  var49 = this;
                  if (var4 != 0) {
                     break label264;
                  }

                  var48 = this.Y.isEmpty();
               }

               if (var48) {
                  return;
               }

               var49 = this;
            }

            var49.o = true;
            gw.a("CrystalView", "Tracking {} crystal(s) with {}", new Object[]{this.Y.size(), var1.f.getValue()});
            return;
         }

         this.clear();
      }
   }

   private void G(com.larpclient.loader.features.q8.ma.v var1, long var2, boolean var4) {
      int var10000 = __$h.e;
      var1.s = (byte)(true ? 1 : 0);
      int var5 = var10000;
      var1.P = var2;
      ma var6 = this;
      if (var5 == 0) {
         this.O.add(new ma.m(var1.d, var1.n, var1.f, var2, var4));
         if ((Boolean)this.m.r.getValue()) {
            this.y.add(new ma.w(var1.d, var1.n, var1.f, var1.R, var2, var1.W, var1.S, var1.Y));
         }

         var6 = this;
      }

      var6.s(var1.d, var1.n, var1.f);
   }

   private boolean J(com.larpclient.loader.features.q8.ma.j var1) {
      ma.m var3 = null;
      double var4 = 1.0;
      int var2 = __$h.e;
      Iterator var6 = this.O.iterator();

      while (true) {
         if (var6.hasNext()) {
            ma.m var7 = (ma.m)var6.next();
            if (var2 != 0) {
               break;
            }

            ma.m var10000 = var7;
            if (var2 == 0) {
               if (var7.c) {
                  continue;
               }

               var10000 = var7;
            }

            if (var2 == 0) {
               if (var10000.j > (long)(var1.nanos() ? 1 : 0) + 50000000L) {
                  continue;
               }

               var10000 = var7;
            }

            label41: {
               double var8 = var10000.Q - var1.x();
               double var10 = var7.H - var1.y();
               double var12 = var7.v - var1.z();
               double var14 = var8 * var8 + var10 * var10 + var12 * var12;
               if (var2 == 0) {
                  if (!(var14 < var4)) {
                     break label41;
                  }

                  var4 = var14;
               }

               var3 = var7;
            }

            if (var2 == 0) {
               continue;
            }
         }

         ma.m var16 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return false;
            }

            var16 = var3;
         }

         var16.c = true;
         break;
      }

      return true;
   }

   private void s(double var1, double var3, double var5) {
      net.minecraft.client.multiplayer.@org.jspecify.annotations.Nullable ClientLevel var17 = null;
      int var7;
      int var14;
      var14 = __$h.e;
      String var9 = (String)this.m.v.getValue();
      byte var10 = -1;
      var7 = var14;
      var14 = var9.hashCode();
      label86:
      if (var7 == 0) {
         switch (var14) {
            case -576022087:
               var14 = (var9.equals("Shatter") ? 1 : 0);
               if (var7 != 0) {
                  break label86;
               }

               if (var14 == 0) {
                  break;
               }

               var10 = 0;
               if (var7 == 0) {
                  break;
               }
            case -541882737:
               var14 = (var9.equals("Kill Pop") ? 1 : 0);
               if (var7 != 0) {
                  break label86;
               }

               if (var14 == 0) {
                  break;
               }

               var10 = 1;
               if (var7 == 0) {
                  break;
               }
            case -1582753002:
               var14 = (var9.equals("Crystal") ? 1 : 0);
               if (var7 != 0) {
                  break label86;
               }

               if (var14 == 0) {
                  break;
               }

               var10 = 2;
               if (var7 == 0) {
                  break;
               }
            case 68884316:
               var14 = (var9.equals("Glass") ? 1 : 0);
               if (var7 != 0) {
                  break label86;
               }

               if (var14 == 0) {
                  break;
               }

               var10 = 3;
               if (var7 == 0) {
                  break;
               }
            case 65078556:
               var14 = (var9.equals("Chime") ? 1 : 0);
               if (var7 != 0) {
                  break label86;
               }

               if (var14 == 0) {
                  break;
               }

               var10 = 4;
               if (var7 == 0) {
                  break;
               }
            case -1725900883:
               var14 = (var9.equals("Amethyst") ? 1 : 0);
               if (var7 != 0) {
                  break label86;
               }

               if (var14 != 0) {
                  var10 = 5;
               }
         }

         var14 = var10;
      }
      SoundEvent var8;
      label51: {
         var8 = switch (var14) {
            case 0 -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("larp-crystal", "pop.shatter"));
            case 1 -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("larp-crystal", "pop.burst"));
            case 2 -> SoundEvent.createVariableRangeEvent(xl.L("Crystal"));
            case 3 -> SoundEvent.createVariableRangeEvent(xl.L("Glass 2"));
            case 4 -> SoundEvents.AMETHYST_BLOCK_RESONATE;
            case 5 -> SoundEvents.AMETHYST_CLUSTER_BREAK;
            default -> null;
         };
         Minecraft var12 = Minecraft.getInstance();
         Minecraft var16 = var12;
         if (var7 == 0) {
            if (var12 == null) {
               var17 = null;
               break label51;
            }

            var16 = var12;
         }

         var17 = var16.level;
      }

      ClientLevel var13 = var17;
      if (var8 != null && var13 != null) {
         float var11 = 0.94F + (float)Math.random() * 0.12F;
         var13.playLocalSound(var1, var3, var5, var8, SoundSource.BLOCKS, ((Double)this.m.C.getValue()).floatValue(), var11, false);
      }
   }

   public void render(w6 var1, sd var2, boolean var3) {

      int var4 = __$h.e;
      ma var10000 = this;
      if (var4 == 0) {
         this.m = var1;
         if (var3) {
            return;
         }

         var10000 = this;
      }

      label40: {
         if (var4 == 0) {
            if (!var10000.Y.isEmpty()) {
               break label40;
            }

            var10000 = this;
         }

         if (var10000.y.isEmpty()) {
            return;
         }
      }

      long var5;
      boolean var11;
      float var12;
      boolean var13;
      label29: {
         String var10;
         label28: {
            var5 = System.nanoTime();
            float var7 = (float)((var5 - i) / 1.0E9 % 3600.0);
            int[] var8 = this.F(var7);
            boolean var9 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
            j_.i(var8[0], var8[1], var7, ((Double)var1.q.getValue()).floatValue(), var2.m(), var2.c(), this.b, var9);
            var10 = (String)var1.f.getValue();
            var11 = (Boolean)var1.h.getValue();
            var12 = Math.max(0.1F, ((Double)var1.z.getValue()).floatValue());
            var13 = var1.n.b("Explosion");
            if (var4 == 0) {
               if (!w6.u(var10)) {
                  break label28;
               }

               this.F(var2, var5, var10, var11, var12, var13);
            }

            if (var4 == 0) {
               break label29;
            }
         }

         this.G(var2, var5, U(var10), var11, var12, var13);
      }

      if (var13) {
         this.x(var2, var5, var11, var12);
      }
   }

   private int[] F(float var1) {
      int var2;
      int var5;
      var5 = __$h.e;
      String var3 = (String)this.m.w.getValue();
      byte var4 = -1;
      var2 = var5;
      var5 = var3.hashCode();
      label38:
      if (var2 == 0) {
         switch (var5) {
            case 2029746065:
               var5 = (var3.equals("Custom") ? 1 : 0);
               if (var2 != 0) {
                  break label38;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 == 0) {
                  break;
               }
            case 2017705622:
               var5 = (var3.equals("Chroma") ? 1 : 0);
               if (var2 != 0) {
                  break label38;
               }

               if (var5 != 0) {
                  var4 = 1;
               }
         }

         var5 = var4;
      }

      if (var2 == 0) {
         switch (var5) {
            case 0:
               return new int[]{(Integer)this.m.T.getValue(), (Integer)this.m.N.getValue()};
            case 1:
               return new int[]{gb.C(var1 * 0.08F % 1.0F, 0.6F, 1.0F), gb.C((var1 * 0.08F + 0.33F) % 1.0F, 0.7F, 0.75F)};
            default:
               var5 = 2;
         }
      }

      int[] var6 = new int[var5];
      var6[0] = com.larpclient.mk.W;
      var6[1] = com.larpclient.mk.x;
      return var6;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void G(sd var1, long var2, int var4, boolean var5, float var6, boolean var7) {
      com.larpclient.loader.features.q8.ma.v var24 = null;
      RenderType var9 = j_.d(var4, var5);
      int var10000 = __$h.e;
      float var10 = ((Double)this.m.a.getValue()).floatValue();
      Iterator var11 = this.Y.values().iterator();
      int var8 = var10000;

      while (true) {
         if (var11.hasNext()) {
            var24 = (com.larpclient.loader.features.q8.ma.v)var11.next();
            if (var8 != 0) {
               break;
            }

            Object var12 = var24;
            if (((com.larpclient.loader.features.q8.ma.v)var12).s) {
               continue;
            }

            float var13 = (float)(var2 - ((com.larpclient.loader.features.q8.ma.v)var12).A) / 1.0E9F;
            float var14 = l(var13 / 0.35F);
            float var15 = H(var13 / 0.18F);
            A(
               var1,
               var9,
               ((com.larpclient.loader.features.q8.ma.v)var12).d,
               ((com.larpclient.loader.features.q8.ma.v)var12).R,
               ((com.larpclient.loader.features.q8.ma.v)var12).f,
               0.95F * var10 * Math.max(var14, 1.0F),
               ((com.larpclient.loader.features.q8.ma.v)var12).W,
               0.0F,
               var10 * var14,
               var15,
               ((com.larpclient.loader.features.q8.ma.v)var12).S
            );
            if (var8 == 0) {
               continue;
            }

            var11 = this.y.iterator();
         } else {
            var11 = this.y.iterator();
         }

         if (!var11.hasNext()) {
            return;
         }

         var24 = var11.next();
         break;
      }

      while (true) {
         ma.w var18 = (ma.w)var24;
         float var19 = (float)(var2 - var18.nanos()) / 1.0E9F;
         if (var7) {
            float var20 = H(var19 / var6 / 0.4F);
            float var25 = var20;
            if (var8 == 0) {
               if (var20 >= 1.0F) {
                  if (!var11.hasNext()) {
                     break;
                  }

                  var24 = var11.next();
                  continue;
               }

               var25 = var10 * (1.0F + 0.22F * var20);
            }

            float var22 = var25;
            A(
               var1,
               var9,
               var18.footX(),
               var18.centerY(),
               var18.footZ(),
               0.95F * var22,
               var18.spin() + var20 * 2.0F,
               var20,
               var22,
               1.0F - var20 * var20,
               var18.seed()
            );
            if (var8 == 0) {
               if (var8 != 0 || !var11.hasNext()) {
                  break;
               }

               var24 = var11.next();
               continue;
            }
         }

         float var21 = H(var19 / var6);
         float var26 = var21;
         if (var8 == 0) {
            if (var21 >= 1.0F) {
               if (!var11.hasNext()) {
                  break;
               }

               var24 = var11.next();
               continue;
            }

            var26 = 1.0F - (1.0F - var21) * (1.0F - var21);
         }

         float var23 = var26;
         float var16 = var10 * (1.0F + 0.12F * var23);
         float var17 = (1.0F - var21) * (1.0F - var21);
         A(
            var1,
            var9,
            var18.footX(),
            var18.centerY() + 0.15 * var23,
            var18.footZ(),
            0.95F * var16,
            var18.spin(),
            -Math.max(0.35F, var23),
            var16,
            var17,
            var18.seed()
         );
         if (var8 != 0 || !var11.hasNext()) {
            break;
         }

         var24 = var11.next();
      }
   }

   private static void A(
      sd var0, RenderType var1, double var2, double var4, double var6, float var8, float var9, float var10, float var11, float var12, float var13
   ) {
      float var22 = 0;
      int var10000 = __$h.e;
      Vector3fc var15 = var0.m();
      int var14 = var10000;
      Vector3fc var16 = var0.c();
      int var17 = E(var8, var10, var11, var12);
      int var18 = 0;

      while (var18 < 4) {
         label29: {
            label28: {
               var10000 = var18;
               if (var14 == 0) {
                  if (var18 == 0) {
                     break label28;
                  }

                  var10000 = var18;
               }

               if (var10000 != 3) {
                  var22 = 1.0F;
                  break label29;
               }
            }

            var22 = -1.0F;
         }

         float var19 = var22;
         float var20 = var18 < 2 ? -1.0F : 1.0F;
         var0.n(
            var1,
            var2 + (var15.x() * var19 + var16.x() * var20) * var8,
            var4 + (var15.y() * var19 + var16.y() * var20) * var8,
            var6 + (var15.z() * var19 + var16.z() * var20) * var8,
            var17,
            var19,
            var20,
            var9,
            var13
         );
         var18++;
         if (var14 != 0) {
            break;
         }
      }
   }

   public static int E(float var0, float var1, float var2, float var3) {
      int var4 = Math.clamp(Math.round(var0 / 4.0F * 255.0F), 0, 255);
      int var5 = Math.clamp(Math.round((Math.clamp(var1, -1.0F, 1.0F) * 0.5F + 0.5F) * 255.0F), 0, 255);
      int var6 = Math.clamp(Math.round(var2 / 4.0F * 255.0F), 0, 255);
      int var7 = Math.clamp(Math.round(var3 * 255.0F), 0, 255);
      return var7 << 24 | var4 << 16 | var5 << 8 | var6;
   }

   private void x(sd var1, long var2, boolean var4, float var5) {
      float var23 = 0;
      float var25 = 0;
      int var6 = __$h.e;
      int var10000 = (this.y.isEmpty() ? 1 : 0);
      if (var6 == 0) {
         if (var10000 != 0) {
            return;
         }

         var10000 = (var4 ? 1 : 0);
      }

      RenderType var7 = j_.I((var10000 != 0));
      float var8 = ((Double)this.m.a.getValue()).floatValue() * ((Double)this.m.l.getValue()).floatValue();
      Vector3fc var9 = var1.m();
      Vector3fc var10 = var1.c();

      label88:
      for (ma.w var12 : this.y) {
         float var13 = H((float)(var2 - var12.nanos()) / 1.0E9F / var5);
         float var14 = 3.2F * var8;
         int var15 = 0;

         while (true) {
            if (var15 < 4) {
               if (var6 != 0) {
                  break;
               }

               label80: {
                  label79: {
                     var10000 = var15;
                     if (var6 == 0) {
                        if (var15 == 0) {
                           break label79;
                        }

                        var10000 = var15;
                     }

                     if (var10000 != 3) {
                        var23 = 1.0F;
                        break label80;
                     }
                  }

                  var23 = -1.0F;
               }

               float var16 = var23;
               float var17 = var15 < 2 ? -1.0F : 1.0F;
               var1.n(
                  var7,
                  var12.footX() + (var9.x() * var16 + var10.x() * var17) * var14,
                  var12.centerY() + (var9.y() * var16 + var10.y() * var17) * var14,
                  var12.footZ() + (var9.z() * var16 + var10.z() * var17) * var14,
                  -1,
                  var16,
                  var17,
                  var13,
                  var12.seed()
               );
               var15++;
               if (var6 == 0) {
                  continue;
               }
            }

            if (!(Boolean)this.m.S.getValue()) {
               continue label88;
            }
            break;
         }

         float var19 = 3.5F * var8;
         int var20 = 0;

         while (true) {
            if (var20 < 4) {
               if (var6 != 0) {
                  break;
               }

               label62: {
                  label61: {
                     var10000 = var20;
                     if (var6 == 0) {
                        if (var20 == 0) {
                           break label61;
                        }

                        var10000 = var20;
                     }

                     if (var10000 != 3) {
                        var25 = 1.0F;
                        break label62;
                     }
                  }

                  var25 = -1.0F;
               }

               float var21 = var25;
               float var18 = var20 < 2 ? -1.0F : 1.0F;
               var1.n(var7, var12.footX() + var21 * var19, var12.footY() + 0.03, var12.footZ() + var18 * var19, -1, var21, var18, var13, 1.0F + var12.seed());
               var20++;
               if (var6 == 0) {
                  continue;
               }
            }

            if (var6 != 0) {
               return;
            }
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void F(sd var1, long var2, String var4, boolean var5, float var6, boolean var7) {
      com.larpclient.loader.features.q8.ma.v var20 = null;
      int var10000 = __$h.e;
      RenderType var9 = j_.V(C(var4), var5);
      int var8 = var10000;
      float var10 = Math.max(0.2F, ((Double)this.m.q.getValue()).floatValue());
      float var11 = var7 ? var6 * 0.45F : var6;
      float var12 = var7 ? 0.45F : 0.1F;
      Iterator var13 = this.Y.values().iterator();

      while (true) {
         if (var13.hasNext()) {
            var20 = (com.larpclient.loader.features.q8.ma.v)var13.next();
            if (var8 != 0) {
               break;
            }

            Object var14 = var20;
            if (((com.larpclient.loader.features.q8.ma.v)var14).s) {
               continue;
            }

            float var15 = H((float)(var2 - ((com.larpclient.loader.features.q8.ma.v)var14).A) / 1.0E9F / 0.25F) * var10;
            this.Q(
               var1,
               var9,
               ((com.larpclient.loader.features.q8.ma.v)var14).d,
               ((com.larpclient.loader.features.q8.ma.v)var14).n,
               ((com.larpclient.loader.features.q8.ma.v)var14).f,
               ((com.larpclient.loader.features.q8.ma.v)var14).Y,
               var15,
               1.012F,
               ((com.larpclient.loader.features.q8.ma.v)var14).S
            );
            if (var8 == 0) {
               continue;
            }

            var13 = this.y.iterator();
         } else {
            var13 = this.y.iterator();
         }

         if (!var13.hasNext()) {
            return;
         }

         var20 = var13.next();
         break;
      }

      while (true) {
         ma.w var18 = (ma.w)var20;
         float var19 = H((float)(var2 - var18.nanos()) / 1.0E9F / var11);
         float var21 = var19;
         if (var8 == 0) {
            if (var19 >= 1.0F) {
               if (!var13.hasNext()) {
                  break;
               }

               var20 = var13.next();
               continue;
            }

            var21 = 1.0F - (1.0F - var19) * (1.0F - var19);
         }

         float var16 = var21;
         float var17 = (1.0F - var19) * (1.0F - var19);
         this.Q(var1, var9, var18.footX(), var18.footY(), var18.footZ(), var18.age(), var17 * var10, 1.012F + var12 * var16, var18.seed());
         if (var8 != 0 || !var13.hasNext()) {
            break;
         }

         var20 = var13.next();
      }
   }

   private void Q(sd var1, RenderType var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12) {
      int var13 = __$h.e;
      if (!(var10 <= 0.002F)) {
         ma var10000 = this;
         if (var13 == 0) {
            if (this.F == null) {
               this.F = new EndCrystalModel(EndCrystalModel.createBodyLayer().bakeRoot());
            }

            this.l.ageInTicks = var9;
            this.l.showsBottom = false;
            var10000 = this;
         }

         var10000.F.setupAnim(this.l);
         PoseStack var14 = new PoseStack();
         var14.translate(var3 - this.D, var5 - this.h, var7 - this.Z);
         var14.scale(2.0F, 2.0F, 2.0F);
         var14.translate(0.0F, -0.5F, 0.0F);
         int var15 = Math.clamp(Math.round(var10 / 2.0F * 255.0F), 0, 255);
         Vector3f var16 = new Vector3f();
         this.F
            .root()
            .visit(
               var14,
               (var7x, var8, var9x, var10x) -> {
                  int var10000x = __$h.e;
                  float var12x = M(var8);
                  int var11x = var10000x;
                  float var28 = var12x;
                  if (var11x == 0) {
                     if (var12x < 0.0F) {
                        return;
                     }

                     var28 = (var10x.minX + var10x.maxX) * 0.5F;
                  }

                  float var13x = var28;
                  float var14x = (var10x.minY + var10x.maxY) * 0.5F;
                  float var15x = (var10x.minZ + var10x.maxZ) * 0.5F;
                  int var16x = Math.round(var12x / 2.0F * 255.0F);
                  Polygon[] var17 = var10x.polygons;
                  int var18 = var17.length;
                  int var19 = 0;

                  label70:
                  while (true) {
                     var10000x = var19;

                     label68:
                     while (var10000x < var18) {
                        label75: {
                           Polygon var20 = var17[var19];
                           Vertex[] var21 = var20.vertices();
                           var10000x = var21.length;
                           if (var11x == 0) {
                              if (var10000x != 4) {
                                 break label75;
                              }

                              var10000x = 0;
                           }

                           int var22 = var10000x;

                           while (var22 < 4) {
                              Vertex var23 = var21[var22];
                              var16.set(
                                 (var13x + (var23.x() - var13x) * var11) * 0.0625F,
                                 (var14x + (var23.y() - var14x) * var11) * 0.0625F,
                                 (var15x + (var23.z() - var15x) * var11) * 0.0625F
                              );
                              var7x.pose().transformPosition(var16);
                              var10000x = var22;
                              if (var11x != 0) {
                                 continue label68;
                              }

                              label56:
                              if (var11x == 0) {
                                 if (var22 != 1) {
                                    var10000x = var22;
                                    if (var11x != 0) {
                                       break label56;
                                    }

                                    if (var22 != 2) {
                                       var10000x = 0;
                                       break label56;
                                    }
                                 }

                                 var10000x = 255;
                              }

                              int var24 = var10000x;
                              var10000x = var22;
                              if (var11x == 0) {
                                 var10000x = var22 >= 2 ? 255 : 0;
                              }

                              int var25 = var10000x;
                              double var26 = var16.y + this.h;
                              var1.n(
                                 var2,
                                 var16.x + this.D,
                                 var26,
                                 var16.z + this.Z,
                                 var15 << 24 | var24 << 16 | var25 << 8 | var16x,
                                 var23.u(),
                                 var23.v(),
                                 (float)var26,
                                 var12
                              );
                              var22++;
                              if (var11x != 0) {
                                 break;
                              }
                           }
                        }

                        var19++;
                        if (var11x != 0) {
                           return;
                        }
                        continue label70;
                     }

                     return;
                  }
               }
            );
      }
   }

   public boolean showsShape(int var1) {
      int var10000 = __$h.e;
      com.larpclient.loader.features.q8.ma.v var3 = this.Y.get(var1);
      int var2 = var10000;
      com.larpclient.loader.features.q8.ma.v var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      return var2 != 0 ? (var4.s != 0) : !(var4.s != 0);
   }

   public void explosion(Vec3 var1) {
      this.X.add(new com.larpclient.loader.features.q8.ma.j(var1.x, var1.y, var1.z, System.nanoTime()));
   }

   public boolean nearCrystal(double var1, double var3, double var5) {
      net.minecraft.client.multiplayer.@org.jspecify.annotations.Nullable ClientLevel var25 = null;
      boolean var28 = false;
      int var10000 = __$h.e;
      Iterator var8 = this.Y.values().iterator();
      int var7 = var10000;

      while (true) {
         if (var8.hasNext()) {
            com.larpclient.loader.features.q8.ma.v var9 = (com.larpclient.loader.features.q8.ma.v)var8.next();
            double var30;
            var10000 = (var30 = var9.b.distanceToSqr(var1, var3, var5) - 6.25) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
            if (var7 != 0) {
               break;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break;
            }

            if (var7 == 0) {
               continue;
            }
         }

         long var18 = System.nanoTime();

         for (ma.m var11 : this.O) {
            label111: {
               double var12 = var11.Q - var1;
               double var14 = var11.H - var3;
               double var16 = var11.v - var5;
               long var31;
               var10000 = (var31 = var18 - var11.j - 800000000L) == 0L ? 0 : (var31 < 0L ? -1 : 1);
               if (var7 == 0) {
                  if (var10000 >= 0) {
                     break label111;
                  }

                  double var32;
                  var10000 = (var32 = var12 * var12 + var14 * var14 + var16 * var16 - 6.25) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
               }

               if (var7 != 0) {
                  return (var10000 != 0);
               }

               if (var10000 < 0) {
                  return true;
               }
            }

            if (var7 != 0) {
               break;
            }
         }

         label72: {
            Minecraft var19 = Minecraft.getInstance();
            Minecraft var24 = var19;
            if (var7 == 0) {
               if (var19 == null) {
                  var25 = null;
                  break label72;
               }

               var24 = var19;
            }

            var25 = var24.level;
         }

         ClientLevel var20 = var25;
         ClientLevel var26 = var20;
         if (var7 == 0) {
            if (var20 == null) {
               return false;
            }

            var26 = var20;
         }

         Iterator var21 = var26.entitiesForRendering().iterator();

         while (true) {
            if (var21.hasNext()) {
               label112: {
                  Entity var13 = (Entity)var21.next();
                  Entity var27 = var13;
                  if (var7 == 0) {
                     var28 = var13 instanceof EndCrystal;
                     if (var7 != 0) {
                        break;
                     }

                     if (!var28) {
                        break label112;
                     }

                     var27 = var13;
                  }

                  double var33;
                  var10000 = (var33 = var27.distanceToSqr(var1, var3, var5) - 6.25) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
                  if (var7 != 0) {
                     return (var10000 != 0);
                  }

                  if (var10000 < 0) {
                     return true;
                  }
               }

               if (var7 == 0) {
                  continue;
               }
            }

            var28 = false;
            break;
         }

         return var28;
      }

      return (var10000 != 0);
   }

   public boolean drawGroup(PreparedRenderType var1, ExecuteInfo var2) {
      return j_.m(var1, var2);
   }

   public static int U(String var0) {
      return Math.max(0, w6.b.indexOf(var0));
   }

   public static int C(String var0) {
      return Math.max(0, w6.L.indexOf(var0));
   }

   public static float M(String var0) {
      int var1 = __$h.e;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0.contains("base")) {
            return -1.0F;
         }

         var10000 = var0;
      }

      String var10001 = "cube";
      if (var1 == 0) {
         if (var10000.contains(var10001)) {
            return 2.0F;
         }

         var10000 = var0;
         var10001 = "inner";
      }

      return var10000.contains(var10001) ? 1.0F : 0.0F;
   }

   public static float i(float var0, boolean var1) {
      if (!var1) {
         return 0.2F;
      }

      float var2 = Mth.sin(var0 * 0.2F) / 2.0F + 0.5F;
      return (var2 * var2 + var2) * 0.4F * 0.55F;
   }

   public static float H(float var0) {
      int var1 = __$h.e;
      float var10000 = var0;
      if (var1 == 0) {
         if (var0 < 0.0F) {
            return 0.0F;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000 > 1.0F ? 1.0F : var0;
      }

      return var10000;
   }

   public static float l(float var0) {
      var0 = H(var0) - 1.0F;
      float var1 = 1.7F;
      return 1.0F + (var1 + 1.0F) * var0 * var0 * var0 + var1 * var0 * var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class m {
      final double Q;
      final double H;
      final double v;
      final long j;
      boolean c;

      m(double var1, double var3, double var5, long var7, boolean var9) {
         this.Q = var1;
         this.H = var3;
         this.v = var5;
         this.j = var7;
         this.c = var9;
      }
   }

   private record w(double footX, double footY, double footZ, double centerY, long nanos, float spin, float seed, float age) {
   }

   public static class j { public j(Object... args) {} 
    public static boolean nanos(Object... args) { return false; }

    public static int x(Object... args) { return 0; }

    public static int y(Object... args) { return 0; }

    public static int z(Object... args) { return 0; }
}

   public static class v { public v(Object... args) {} 
    public static byte s = 0;

    public static byte P = 0;

    public static double d = 0;

    public static double n = 0;

    public static double f = 0;

    public static float A = 0;

    public static int b = 0;
}
}
