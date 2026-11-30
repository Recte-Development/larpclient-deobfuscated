package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.k1;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.sd;
import com.larpclient.loader.p0;
import com.larpclient.loader.u0;
import com.larpclient.module.wm.a;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class bi implements u0 {
   private final List<com.larpclient.loader.features.q8.bi.k> f = new ArrayList<>();
   private List<com.larpclient.loader.features.q8.bi.f> w = List.of();
   private ClientLevel c;
   private final Map<Integer, jw> L = new HashMap<>();
   private final Map<Integer, bu> H = new HashMap<>();
   private final Set<Integer> n = new HashSet<>();
   private long E;
   private long Q = -1L;
   private static  double[] O;
   private static  double[] b;
   private static  String[] a;
   private static  String[] d;

   public void clear() {
      this.w = List.of();
      this.c = null;
      this.L.clear();
      this.H.clear();
      this.Q = -1L;
      this.n.clear();
      this.f.clear();
   }

   public boolean hooded(int var1) {
      return this.n.contains(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void prepare(com.larpclient.loader.u0.v var1, float var2) {
      boolean var35 = false;
      com.larpclient.loader.u0.v var36 = null;
      AbstractClientPlayer var37 = null;
      AbstractClientPlayer var41 = null;
      com.larpclient.loader.u0.v var45 = null;
      int var3 = __$h.e;
      Minecraft var4 = Minecraft.getInstance();
      if (var3 == 0) {
         bi var10000;
         label361: {
            if (this.c != null) {
               var10000 = this;
               if (var3 != 0) {
                  break label361;
               }

               if (this.c != var4.level) {
                  this.L.clear();
                  this.H.clear();
               }
            }

            this.w = List.of();
            this.c = null;
            this.Q = -1L;
            if (var3 != 0) {
               return;
            }

            var10000 = this;
         }

         var10000.n.clear();
      }

      if (var1 != null) {
         ArrayList var5 = new ArrayList();
         List var6 = var1.accessories();
         jd.h var7 = var1.horns() != null ? jd.f() : null;
         a var8 = var7 == null ? null : var1.horns();
         int var9 = var1.dominus() && mt.Q() != null ? 1 : 0;
         ArrayList var10 = new ArrayList(var1.models().size());

         for (com.larpclient.loader.u0.f var12 : var1.models()) {
            com.larpclient.loader.features.q8.f var13 = com.larpclient.loader.features.q8.f.Y(var12);
            if (var13.b() != null) {
               var10.add(var13);
            }

            if (var3 != 0) {
               break;
            }
         }

         com.larpclient.loader.u0.j var24 = var1.headband();
         int var32 = var6.size() + (var7 != null ? 1 : 0);
         int var10001 = var9;
         if (var3 == 0) {
            var10001 = var9 != 0 ? 1 : 0;
         }

         var32 += var10001;
         var10001 = var10.size();
         if (var3 == 0) {
            var32 += var10001;
            var10001 = var1.kippah() ? 1 : 0;
         }

         int var25 = var32 + var10001 + (var24 != null ? 1 : 0);
         int var26 = 0;
         Iterator var14 = var4.level.players().iterator();

         while (true) {
            if (var14.hasNext()) {
               AbstractClientPlayer var15 = (AbstractClientPlayer)var14.next();
               if (var3 != 0) {
                  break;
               }

               label365: {
                  label366: {
                     label322: {
                        label367: {
                           if (var15 == var4.player) {
                              com.larpclient.loader.u0.v var34 = var1;
                              if (var3 == 0) {
                                 if (!var1.operational()) {
                                    continue;
                                 }

                                 var34 = var1;
                              }

                              var35 = var34.self();
                              if (var3 == 0) {
                                 if (!var35) {
                                    continue;
                                 }

                                 var35 = var4.options.getCameraType().isFirstPerson();
                              }

                              if (var3 != 0) {
                                 break label366;
                              }

                              if (!var35) {
                                 break label367;
                              }

                              if (var3 == 0) {
                                 continue;
                              }
                           }

                           var36 = var1;
                           if (var3 == 0) {
                              if (!var1.operational()) {
                                 continue;
                              }

                              var36 = var1;
                           }

                           if (var3 != 0) {
                              break label322;
                           }

                           if (!var36.others()) {
                              continue;
                           }
                        }

                        var36 = var1;
                     }

                     if (var3 != 0) {
                        break label365;
                     }

                     var35 = var36.enabled();
                  }

                  if (!var35) {
                     continue;
                  }

                  var36 = var1;
               }

               int var16;
               int var17;
               label369: {
                  label370: {
                     label371: {
                        label372: {
                           label373: {
                              label374: {
                                 var16 = gb.n(var36.coneTop(), var1.coneOpacity());
                                 var17 = gb.n(var1.coneRim(), var1.coneOpacity());
                                 var37 = var15;
                                 if (var3 == 0) {
                                    if (!var15.isAlive()) {
                                       continue;
                                    }

                                    var37 = var15;
                                    if (var3 != 0) {
                                       break label374;
                                    }
                                 }

                                 if (var37.isInvisible()) {
                                    continue;
                                 }

                                 var37 = var15;
                                 if (var3 != 0) {
                                    break label373;
                                 }
                              }

                              if (var37.isSpectator()) {
                                 continue;
                              }

                              var37 = var15;
                              if (var3 != 0) {
                                 break label372;
                              }
                           }

                           if (var37.isSwimming()) {
                              continue;
                           }

                           var37 = var15;
                           if (var3 != 0) {
                              break label371;
                           }
                        }

                        if (var37.isFallFlying()) {
                           continue;
                        }

                        var37 = var15;
                        if (var3 != 0) {
                           break label370;
                        }
                     }

                     if (var37.isVisuallyCrawling()) {
                        continue;
                     }

                     var37 = var15;
                     if (var3 != 0) {
                        break label369;
                     }
                  }

                  if (var37.isSleeping()) {
                     continue;
                  }

                  var37 = var15;
               }

               double var48;
               var32 = (var48 = var37.distanceToSqr(var4.player) - 2304.0) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
               if (var3 == 0) {
                  if (var32 > 0) {
                     continue;
                  }

                  var32 = var25;
               }

               label275: {
                  label274: {
                     if (var32 > 0) {
                        if (var15 == var4.player) {
                           break label274;
                        }

                        var32 = var26;
                        if (var3 != 0) {
                           break label275;
                        }

                        if (var26 + var25 <= 16) {
                           break label274;
                        }
                     }

                     var32 = 0;
                     break label275;
                  }

                  var32 = 1;
               }

               int var18;
               var18 = var32;
               var32 = var18;
               label263:
               if (var3 == 0) {
                  if (var18 == 0) {
                     var32 = (var1.cone() ? 1 : 0);
                     if (var3 != 0) {
                        break label263;
                     }

                     if (var32 == 0) {
                        continue;
                     }
                  }

                  var32 = var18;
               }

               label256: {
                  if (var32 != 0) {
                     var41 = var15;
                     if (var3 != 0) {
                        break label256;
                     }

                     if (var15 != var4.player) {
                        var26 += var25;
                     }
                  }

                  var41 = var15;
               }

               EntityRenderState var19 = k1.P(var41, var2);
               double var20 = 0.28 + 0.72 * var4.level.getRawBrightness(BlockPos.containing(var15.getEyePosition(var2)), var4.level.getSkyDarken()) / 15.0;
               var32 = var18;
               if (var3 == 0) {
                  label248: {
                     label247:
                     if (var18 != 0) {
                        label245: {
                           Object var43 = var7;
                           if (var3 == 0) {
                              if (var7 == null) {
                                 break label245;
                              }

                              var43 = this.L.computeIfAbsent(var15.getId(), var0 -> new jw(var0.intValue()));
                           }

                           jw var22 = (jw)var43;
                           var5.add(
                              new com.larpclient.loader.features.q8.bi.f(
                                 false, null, var19, var1.size(var8.style()), 0.0, 0.0, -1, 0, false, null, var8, var22, false, var20
                              )
                           );
                        }

                        if (var3 == 0) {
                           if (var9 != 0) {
                              var5.add(
                                 new com.larpclient.loader.features.q8.bi.f(
                                    false, null, var19, var1.hoodSize(), 0.0, 0.0, var1.dominusTint(), 0, false, null, null, null, true, var20
                                 )
                              );
                              this.n.add(var15.getId());
                           }
                        }

                        label238:
                        while (true) {
                           Iterator var27 = var10.iterator();
                           if (!var27.hasNext()) {
                              break;
                           }

                           while (true) {
                              com.larpclient.loader.features.q8.f var23 = (com.larpclient.loader.features.q8.f)var27.next();
                              com.larpclient.loader.features.q8.bi.f var47 = new com.larpclient.loader.features.q8.bi.f(
                                 false, null, var19, var1.size(var23.M), 0.0, 0.0, -1, 0, false, null, null, null, false, var20, var23
                              );
                              if (var3 != 0) {
                                 var5.add(var47);
                                 this.n.add(var15.getId());
                                 break;
                              }

                              var5.add(var47);
                              if (var3 == 0) {
                                 if (var23.M.I) {
                                    this.n.add(var15.getId());
                                 }
                              }

                              if (var3 != 0 || !var27.hasNext()) {
                                 break label238;
                              }
                           }
                        }

                        label210: {
                           Object var44 = var24;
                           if (var3 == 0) {
                              if (var24 == null) {
                                 break label210;
                              }

                              var44 = this.H.computeIfAbsent(var15.getId(), var0 -> new bu());
                           }

                           bu var28 = (bu)var44;
                           var5.add(
                              new com.larpclient.loader.features.q8.bi.f(
                                 false, null, var19, m0.L, 0.0, 0.0, -1, 0, false, null, null, null, false, var20, null, var24, var28
                              )
                           );
                        }

                        for (com.larpclient.loader.u0.w var31 : var6) {
                           if (var3 != 0) {
                              break label247;
                           }

                           var5.add(
                              new com.larpclient.loader.features.q8.bi.f(
                                 false, null, var19, var1.size(var31), 0.0, 0.0, var1.accessoryColor(), 0, false, var31, null, null, false, var20
                              )
                           );
                           if (var3 != 0) {
                              break;
                           }
                        }

                        var45 = var1;
                        if (var3 != 0) {
                           break label248;
                        }

                        if (var1.kippah()) {
                           var5.add(
                              new com.larpclient.loader.features.q8.bi.f(
                                 true,
                                 null,
                                 var19,
                                 var1.capRadius(),
                                 var1.capHeight(),
                                 var1.capOffset(),
                                 var1.capColor(),
                                 var1.capStar(),
                                 var1.outline(),
                                 var20
                              )
                           );
                        }
                     }

                     var45 = var1;
                  }

                  var32 = (var45.cone() ? 1 : 0);
               }

               if (var32 != 0) {
                  Vec3 var30 = var15.getPosition(var2).add(0.0, var15.getBbHeight() + var1.coneOffset(), 0.0);
                  var5.add(
                     new com.larpclient.loader.features.q8.bi.f(
                        false, var30, var19, var1.coneRadius(), var1.coneHeight(), var1.coneOffset(), var16, var17, var1.outline(), var20
                     )
                  );
               }

               if (var3 == 0) {
                  continue;
               }
            }

            this.c = var4.level;
            this.w = List.copyOf(var5);
            this.L.values().removeIf(var1x -> var5.stream().noneMatch(var1xx -> var1xx.fire == var1x));
            this.H.values().removeIf(var1x -> var5.stream().noneMatch(var1xx -> var1xx.tails == var1x));
            break;
         }
      } else {
         this.L.clear();
         this.H.clear();
      }
   }

   public void render(sd var1, Object var2) {
      int var3 = __$h.e;
      this.E++;
      if (var3 == 0) {
         this.f.clear();
         if (this.c != var2) {
            return;
         }

         var1.blend(((com.larpclient.h0.q)null).m);
      }

      double var4 = pt.S();
      Iterator var6 = this.w.iterator();

      Iterator var10000;
      while (true) {
         if (var6.hasNext()) {
            var10000 = var6;
            if (var3 != 0) {
               break;
            }

            label160: {
               com.larpclient.loader.features.q8.bi.f var7 = (com.larpclient.loader.features.q8.bi.f)var6.next();
               com.larpclient.loader.features.q8.bi.f var14 = var7;
               if (var3 == 0) {
                  if (var7.headband != null) {
                     if (var7.model == null) {
                        break label160;
                     }

                     v(var1, var7.model, var7.headband, var7.tails, var7.lit, var4);
                     if (var3 == 0) {
                        break label160;
                     }
                  }

                  var14 = var7;
               }

               if (var3 == 0) {
                  if (var14.dominus) {
                     if (var7.model == null) {
                        break label160;
                     }

                     N(var1, var7.model, var7.radius, var7.top);
                     if (var3 == 0) {
                        break label160;
                     }
                  }

                  var14 = var7;
               }

               if (var3 == 0) {
                  if (var14.textured != null) {
                     if (var7.model == null) {
                        break label160;
                     }

                     B(var1, var7.model, var7.textured, var7.radius);
                     if (var3 == 0) {
                        break label160;
                     }
                  }

                  var14 = var7;
               }

               if (var3 == 0) {
                  if (var14.horns != null) {
                     com.larpclient.loader.features.q8.bi.f var15 = var7;
                     if (var3 == 0) {
                        if (!jd.H(var7.horns.style(), var7.horns.horn(), var7.horns.fire(), var7.horns.core())) {
                           continue;
                        }

                        var15 = var7;
                     }

                     Matrix4f var8 = var15.model == null ? null : u(var1, var7.model, var7.horns.style(), var7.radius);
                     if (var3 == 0) {
                        if (var8 == null) {
                           continue;
                        }

                        var7.fire.d.set(var8);
                        var7.fire.w = this.Q = this.E;
                     }

                     if (var3 == 0) {
                        break label160;
                     }
                  }

                  var14 = var7;
               }

               if (var3 == 0) {
                  if (var14.accessory != null) {
                     com.larpclient.loader.features.q8.bi.f var16 = var7;
                     if (var3 == 0) {
                        if (var7.model == null) {
                           continue;
                        }

                        var16 = var7;
                     }

                     double var13 = (var16.top >>> 24) / 255.0;
                     Matrix4f var10 = j(var1, var7.model, var7.accessory, var7.radius, var13, var7.lit, var4);
                     if (var10 != null && var7.accessory == com.larpclient.loader.u0.w.G) {
                        this.f.add(new com.larpclient.loader.features.q8.bi.k(var10, var7.radius, var13));
                        this.Q = this.E;
                     }

                     if (var3 == 0) {
                        break label160;
                     }
                  }

                  var14 = var7;
               }

               label142:
               if (var3 == 0) {
                  if (var14.kippah) {
                     var14 = var7;
                     if (var3 != 0) {
                        break label142;
                     }

                     if (var7.model != null) {
                        M(var1, var7.model, var7.radius, var7.height, var7.offset, var7.top, var7.rim, var7.outline, var7.lit);
                        if (var3 == 0) {
                           break label160;
                        }
                     }
                  }

                  var14 = var7;
               }

               if (!var14.kippah) {
                  a(var1, var7.model, var7.base, var7.radius, var7.height, var7.offset, var7.top, var7.rim, var7.outline);
               }
            }

            if (var3 == 0) {
               continue;
            }
         }

         var10000 = this.w.iterator();
         break;
      }

      var6 = var10000;

      while (var6.hasNext()) {
         label87: {
            com.larpclient.loader.features.q8.bi.f var12 = (com.larpclient.loader.features.q8.bi.f)var6.next();
            com.larpclient.loader.features.q8.bi.f var17 = var12;
            if (var3 == 0) {
               if (var12.fire == null) {
                  break label87;
               }

               var17 = var12;
            }

            if (var17.fire.w == this.E) {
               P(var1, var12.fire, var12.fire.d, var12.radius, var12.horns, var4);
            }
         }

         if (var3 != 0) {
            break;
         }
      }
   }

   public boolean glowing(Object var1) {
      int var2 = __$h.e;
      bi var10000 = this;
      if (var2 == 0) {
         if (this.c != var1) {
            return false;
         }

         var10000 = this;
      }

      long var4;
      int var3 = (var4 = var10000.Q - this.E) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      return (boolean)(var2 != 0 ? (var3 != 0) : (var3 == 0));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void renderGlow(sd var1) {
      com.larpclient.loader.features.q8.bi.f var9 = null;
      double var3 = pt.S();
      int var10000 = __$h.e;
      Iterator var5 = this.f.iterator();
      int var2 = var10000;

      com.larpclient.loader.features.q8.bi.f var7;
      label86:
      while (true) {
         if (var5.hasNext()) {
            Object var8 = var5.next();
            if (var2 != 0) {
               var7 = (com.larpclient.loader.features.q8.bi.f)var8;
               var9 = var7;
               break;
            }

            com.larpclient.loader.features.q8.bi.k var6 = (com.larpclient.loader.features.q8.bi.k)var8;
            jf.P(var1, var6.head, var6.scale, var6.opacity, var3);
            if (var2 == 0) {
               continue;
            }

            var5 = this.w.iterator();
         } else {
            var5 = this.w.iterator();
         }

         while (var5.hasNext()) {
            var7 = (com.larpclient.loader.features.q8.bi.f)var5.next();
            var9 = var7;
            if (var2 != 0) {
               break label86;
            }

            if (var2 == 0) {
               if (var7.fire != null && var7.fire.w == this.E) {
                  n(var1, var7.fire.d, var7.horns.style(), var7.radius);
               }
            } else if (var7.fire.w == this.E) {
               n(var1, var7.fire.d, var7.horns.style(), var7.radius);
            }

            if (var2 != 0) {
               var5 = this.w.iterator();
               if (!var5.hasNext()) {
                  return;
               }

               var7 = (com.larpclient.loader.features.q8.bi.f)var5.next();
               var9 = var7;
               break label86;
            }
         }

         var5 = this.w.iterator();
         if (!var5.hasNext()) {
            return;
         }

         var7 = (com.larpclient.loader.features.q8.bi.f)var5.next();
         var9 = var7;
         break;
      }

      while (true) {
         if (var2 == 0) {
            if (var9.fire != null) {
               if (var7.fire.w == this.E) {
                  o(var1, var7.fire, true, var7.horns, 0.6);
               }

               if (var2 != 0) {
                  break;
               }
            } else if (var2 != 0) {
               break;
            }
         } else {
            if (var9.fire.w == this.E) {
               o(var1, var7.fire, true, var7.horns, 0.6);
            }

            if (var2 != 0) {
               break;
            }
         }

         if (!var5.hasNext()) {
            break;
         }

         var7 = (com.larpclient.loader.features.q8.bi.f)var5.next();
         var9 = var7;
      }
   }

   public double hornsRise(double var1, double var3, double var5) {
      double var7 = (0.24F + jw.R(1.0, var5) * var3) * var1;
      return Math.max(jd.h(var1), var7);
   }

   public double hoodRise(double var1) {
      return mt.z(var1);
   }

   public double modelRise(com.larpclient.loader.u0.f var1, double var2) {
      return com.larpclient.loader.features.q8.f.Y(var1).I(var2);
   }

   public double accessoryRise(com.larpclient.loader.u0.w var1, double var2) {
      return p.o(var1, var2);
   }

   public double bandReach() {
      return m0.L;
   }

   private static void M(sd var0, EntityRenderState var1, double var2, double var4, double var6, int var8, int var9, boolean var10, double var11) {
      Matrix4f var13 = k1.A(var1, var0.E());
      if (var13 != null) {
         j8.V(var0, var13, var2, var4, var6, var8, var9, var10, var11);
      }
   }

   private static void v(sd var0, EntityRenderState var1, com.larpclient.loader.u0.j var2, bu var3, double var4, double var6) {
      Matrix4f var8 = k1.A(var1, var0.E());
      if (var8 != null) {
         Vec3 var9 = var0.B();
         var3.e(var6, var0.t(var8), var9.x, var9.y, var9.z, 0.0, -1.0, 0.0, var2.tails());
         m0.x(var0, var8, var2, var3, var4, var6);
      }
   }

   private static Matrix4f j(sd var0, EntityRenderState var1, com.larpclient.loader.u0.w var2, double var3, double var5, double var7, double var9) {
      boolean var18 = false;
      int var10000 = __$h.e;
      Matrix4f var12 = k1.A(var1, var0.E());
      int var11 = var10000;
      if (var12 == null) {
         return null;
      }

      List var13;
      label45: {
         label49: {
            var13 = p.E(var2);
            var18 = var13.isEmpty();
            if (var11 == 0) {
               if (var18) {
                  break label49;
               }

               var18 = com.larpclient.be.y(a(6093, 13660));
            }

            if (var11 != 0) {
               break label45;
            }

            if (var18) {
               var18 = true;
               break label45;
            }
         }

         var18 = false;
      }

      boolean var14 = var18;
      if (var11 == 0) {
         if (var14) {
            Matrix4f var15 = new Matrix4f();

            for (p.j var17 : var13) {
               if (var11 != 0) {
                  return var12;
               }

               com.larpclient.be.p(var0, (com.larpclient.be.s)com.larpclient.be.e.get(var17.coin()), p.h(var12, var17, var3, var15));
               if (var11 != 0) {
                  break;
               }
            }
         }

         p.z(var0, var12, var2, var3, var5, var14, var7, var9);
      }

      return var12;
   }

   private static Matrix4f u(sd var0, EntityRenderState var1, com.larpclient.loader.u0.b var2, double var3) {
      int var10000 = __$h.e;
      jd.h var6 = jd.f();
      int var5 = var10000;
      if (var6 == null) {
         return null;
      }

      Matrix4f var7 = k1.A(var1, var0.E());
      if (var5 == 0) {
         if (var7 == null) {
            return null;
         }

         jd.E(var0.h().M(jd.W(var2)), var7, var6, var3);
      }

      return var7;
   }

   private static void N(sd var0, EntityRenderState var1, double var2, int var4) {
      jd.h var5 = mt.Q();
      if (var5 != null) {
         Matrix4f var6 = k1.A(var1, var0.E());
         if (var6 != null) {
            mt.C(var0.h().M(mt.V()), var6, var5, var2, var4);
         }
      }
   }

   private static void B(sd var0, EntityRenderState var1, com.larpclient.loader.features.q8.f var2, double var3) {
      jd.h var5 = var2.b();
      if (var5 != null) {
         Matrix4f var6 = k1.A(var1, var0.E());
         if (var6 != null) {
            var2.O(var0.h().M(var2.J()), var6, var5, var3);
         }
      }
   }

   private static void n(sd var0, Matrix4f var1, com.larpclient.loader.u0.b var2, double var3) {
      jd.h var5 = jd.f();
      if (var5 != null) {
         jd.N(var0.h().M(jd.W(var2)), var1, var5, var3);
      }
   }

   private static void P(sd var0, jw var1, Matrix4f var2, double var3, a var5, double var6) {
      int var10000 = __$h.e;
      double var9 = var5.size();
      int var8 = var10000;
      double var11 = var5.heat();
      jd.h var13 = jd.f();
      if (var13 != null) {
         Vector3f var14 = var0.t(var2).transformPosition(0.0F, -0.5F, var13.centerZ() * (float)var3, new Vector3f());
         Vec3 var15 = var0.B();
         var1.f(var6, var15.x + var14.x, var15.y + var14.y + 0.24F * var3, var15.z + var14.z, 0.0, 1.0, 0.0, var3 * var9, var11);
         o(var0, var1, false, var5, 1.0);
         o(var0, var1, true, var5, 1.0);
         RenderType var16 = jw.S();
         boolean[] var17 = new boolean[]{false, true};
         int var18 = var17.length;
         int var19 = 0;

         while (true) {
            if (var19 < var18) {
               boolean var20 = var17[var19];
               if (var8 != 0) {
                  break;
               }

               var1.w(
                  (var2x, var4, var6x, var8x, var10, var12, var14x) -> var0.J(var16, var2x, var4, var6x, var8x, var10, var12, var14x),
                  var20,
                  var5.fire(),
                  var5.core(),
                  var5.style().e,
                  1.0
               );
               var19++;
               if (var8 == 0) {
                  continue;
               }
            }

            q2.i(a(6095, 29091), var1.z());
            break;
         }
      }
   }

   private static void o(sd var0, jw var1, boolean var2, a var3, double var4) {
      RenderType var6 = jw.N(var2);
      var1.w(
         (var2x, var4x, var6x, var8, var10, var12, var14) -> var0.J(var6, var2x, var4x, var6x, var8, var10, var12, var14),
         var2,
         var3.fire(),
         var3.core(),
         var3.style().e,
         var4
      );
   }

   private static void a(sd var0, EntityRenderState var1, Vec3 var2, double var3, double var5, double var7, int var9, int var10, boolean var11) {
      label16: {
         int var12 = __$h.e;
         Matrix4f var13 = k1.A(var1, var0.E());
         if (var12 == 0) {
            if (var13 == null) {
               break label16;
            }

            mm.y(var0, var13, var3, var5, var7, var9, var10, var11);
         }

         if (var12 == 0) {
            return;
         }
      }

      S(var0, var2, var3, var5, var9, var10, var11);
   }

   private static void S(sd var0, Vec3 var1, double var2, double var4, int var6, int var7, boolean var8) {
      int var10 = 0;
      int var9 = __$h.e;

      while (true) {
         if (var10 < 64) {
            var0.vertex(var1.x, var1.y + var4, var1.z, var6);
            if (var9 != 0) {
               break;
            }

            var0.vertex(var1.x + O[var10 + 1] * var2, var1.y, var1.z + b[var10 + 1] * var2, var7);
            var0.vertex(var1.x + O[var10] * var2, var1.y, var1.z + b[var10] * var2, var7);
            var0.vertex(var1.x, var1.y + var4, var1.z, var6);
            var10++;
            if (var9 == 0) {
               continue;
            }
         }

         if (var8) {
            var0.S(var1, var2, 0.009, gb.o(var7, var7 & 0xFF000000 | 16777215, 0.4));
         }
         break;
      }
   }

   public com.larpclient.loader.u0.c menuWearer(com.larpclient.loader.u0.c var1, int var2) {
      int var3 = __$h.e;
      com.larpclient.loader.u0.c var10000 = var1;
      if (var3 == 0) {
         if (!(var1 instanceof bi.r)) {
            return new bi.r(this, new jw(var2), new bu());
         }

         var10000 = var1;
      }

      bi.r var4 = (bi.r)var10000;
      if (var3 != 0) {
         return var4;
      } else {
         return var4.owner() == this ? var1 : new bi.r(this, new jw(var2), new bu());
      }
   }

   public double menuHalfWidth(com.larpclient.module.wm.n var1) {
      int var2 = __$h.e;
      com.larpclient.module.wm.n var10000 = var1;
      if (var2 == 0) {
         if (var1.dominus()) {
            return V(mt.Q()) * var1.radius();
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000.model() != null) {
            return V(com.larpclient.loader.features.q8.f.Y(var1.model()).b()) * var1.radius();
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000.horns() != null) {
            return V(jd.f()) * var1.radius();
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000.accessory() != null) {
            return (var1.accessory() == com.larpclient.loader.u0.w.l ? 0.303F : 0.2735F) * var1.radius();
         }

         var10000 = var1;
      }

      return var10000.radius();
   }

   private static double V(jd.h var0) {
      int var1 = __$h.e;
      if (var0 == null) {
         return 0.3;
      }

      float var2 = 0.0F;
      float[] var3 = var0.points();
      byte var4 = 0;

      float var10000;
      while (true) {
         if (var4 < var3.length) {
            var10000 = var2;
            if (var1 != 0) {
               break;
            }

            var2 = Math.max(var2, (float)Math.hypot(var3[var4], var3[var4 + 2]));
            var4 += 3;
            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public void drawMenu(p0 var1, Matrix4f var2, Matrix4f var3, List<com.larpclient.module.wm.n> var4, double var5, com.larpclient.loader.u0.c var7) {
      com.larpclient.module.wm.a var54 = null;
      boolean var52 = false;
      int var55 = 0;
      int var8 = __$h.e;
      bi.r var10000 = var7;
      if (var8 == 0) {
         if (!(var7 instanceof bi.r)) {
            return;
         }

         var10000 = var7;
      }

      bi.r var9 = var10000;
      var10000 = var9;
      if (var8 == 0) {
         if (var9.owner() != this) {
            return;
         }

         var10000 = var9;
      }

      jw var10 = var10000.fire();
      var1.blend(((com.larpclient.h0.q)null).m);
      com.larpclient.module.wm.n var11 = null;
      com.larpclient.module.wm.n var12 = null;
      double var13 = 0.0;
      Matrix4f var15 = null;
      Matrix4f var16 = null;
      ArrayList var17 = new ArrayList();
      ArrayList var18 = new ArrayList();

      for (com.larpclient.module.wm.n var20 : var4) {
         label209: {
            com.larpclient.module.wm.n var51 = var20;
            if (var8 == 0) {
               if (var20.headband() != null) {
                  Vector3f var21 = var2.transformDirection(0.0F, 1.0F, 0.0F, new Vector3f());
                  var9.tails().e(var5, var3, 0.0, 0.0, 0.0, var21.x, var21.y, var21.z, var20.headband().tails());
                  m0.x(var1, var3, var20.headband(), var9.tails(), 1.0, var5);
                  if (var8 == 0) {
                     break label209;
                  }
               }

               var51 = var20;
            }

            if (var8 == 0) {
               if (var51.dominus()) {
                  var12 = var20;
                  var16 = new Matrix4f(var3);
                  if (var8 == 0) {
                     break label209;
                  }
               }

               var51 = var20;
            }

            if (var8 == 0) {
               if (var51.model() != null) {
                  var17.add(var20);
                  var18.add(new Matrix4f(var3));
                  if (var8 == 0) {
                     break label209;
                  }
               }

               var51 = var20;
            }

            if (var8 == 0) {
               if (var51.horns() != null) {
                  jd.h var32 = jd.f();
                  if (var32 == null) {
                     continue;
                  }

                  Vector3f var22 = var2.transformDirection(0.0F, -1.0F, 0.0F, new Vector3f());
                  float var23 = (float)var20.radius() * var22.length();
                  var22.normalize();
                  Vector3f var24 = var3.transformPosition(0.0F, -0.5F, var32.centerZ() * (float)var20.radius(), new Vector3f())
                     .add(new Vector3f(var22).mul(0.24F * var23));
                  var10.f(var5, var24.x, var24.y, var24.z, var22.x, var22.y, var22.z, var23 * var20.horns().size(), var20.horns().heat());
                  var11 = var20;
                  var13 = var20.radius();
                  var15 = new Matrix4f(var3);
                  if (var8 == 0) {
                     break label209;
                  }
               }

               var51 = var20;
            }

            if (var8 == 0) {
               if (var51.accessory() != null) {
                  List var33;
                  label161: {
                     label211: {
                        var33 = p.E(var20.accessory());
                        var52 = var33.isEmpty();
                        if (var8 == 0) {
                           if (var52) {
                              break label211;
                           }

                           var52 = com.larpclient.be.y(a(6092, 26075));
                        }

                        if (var8 != 0) {
                           break label161;
                        }

                        if (var52) {
                           var52 = true;
                           break label161;
                        }
                     }

                     var52 = false;
                  }

                  boolean var35 = var52;
                  p.z(var1, var3, var20.accessory(), var20.radius(), (var20.top() >>> 24) / 255.0, var35, 1.0, var5);
                  if (var35) {
                     for (p.j var43 : var33) {
                        if (var8 != 0) {
                           break label209;
                        }

                        var1.coin(var43.coin(), p.h(var3, var43, var20.radius(), new Matrix4f()));
                        if (var8 != 0) {
                           break;
                        }
                     }
                  }

                  if (var8 == 0) {
                     break label209;
                  }
               }

               var51 = var20;
            }

            if (var51.kippah()) {
               j8.V(var1, var3, var20.radius(), var20.height(), var20.offset(), var20.top(), var20.rim(), var20.outline(), 1.0);
               if (var8 == 0) {
                  break label209;
               }
            }

            mm.y(var1, var3, var20.radius(), var20.height(), var20.offset(), var20.top(), var20.rim(), var20.outline());
         }

         if (var8 != 0) {
            break;
         }
      }

      jd.h var30;
      label128: {
         var30 = jd.f();
         com.larpclient.module.wm.n var53 = var11;
         if (var8 == 0) {
            if (var11 == null) {
               var54 = null;
               break label128;
            }

            var53 = var11;
         }

         var54 = var53.horns();
      }

      a var31;
      label122: {
         var31 = var54;
         if (var31 != null && var30 != null) {
            var55 = (jd.H(var31.style(), var31.horn(), var31.fire(), var31.core()) ? 1 : 0);
            if (var8 != 0) {
               break label122;
            }

            if (var55 != 0) {
               var55 = 1;
               break label122;
            }
         }

         var55 = 0;
      }

      byte var34 = var55;
      if (var34 != 0) {
         Matrix4f var36 = var15;
         double var39 = var13;
         var1.submit(
            com.larpclient.loader.p0.g.p,
            new com.larpclient.loader.p0.s(jd.W(var31.style()), (var4x, var5x) -> jd.E(var5x, new Matrix4f(var4x.pose()).mul(var36), var30, var39))
         );
      }

      jd.h var37 = mt.Q();
      if (var12 != null && var37 != null) {
         Matrix4f var40 = var16;
         double var44 = var12.radius();
         int var26 = var12.top();
         var1.submit(
            com.larpclient.loader.p0.g.p,
            new com.larpclient.loader.p0.s(mt.V(), (var5x, var6) -> mt.C(var6, new Matrix4f(var5x.pose()).mul(var40), var37, var44, var26))
         );
      }

      int var41 = 0;

      while (true) {
         if (var41 < var17.size()) {
            com.larpclient.module.wm.n var45 = (com.larpclient.module.wm.n)var17.get(var41);
            com.larpclient.loader.features.q8.f var25 = com.larpclient.loader.features.q8.f.Y(var45.model());
            if (var8 != 0) {
               break;
            }

            label108: {
               jd.h var48 = var25.b();
               Object var56 = var48;
               if (var8 == 0) {
                  if (var48 == null) {
                     break label108;
                  }

                  var56 = var18.get(var41);
               }

               Matrix4f var27 = (Matrix4f)var56;
               double var28 = var45.radius();
               var1.submit(
                  com.larpclient.loader.p0.g.p,
                  new com.larpclient.loader.p0.s(var25.J(), (var5x, var6) -> var25.O(var6, new Matrix4f(var5x.pose()).mul(var27), var48, var28))
               );
            }

            var41++;
            if (var8 == 0) {
               continue;
            }
         }

         byte var57 = var34;
         if (var8 == 0) {
            if (var34 == 0) {
               break;
            }

            var57 = 2;
         }

         boolean[] var58 = new boolean[var57];
         var58[0] = false;
         var58[1] = true;
         boolean[] var42 = var58;
         int var46 = var42.length;
         int var47 = 0;

         while (var47 < var46) {
            boolean var49 = var42[var47];
            var1.submit(com.larpclient.loader.p0.g.M, new com.larpclient.loader.p0.s(jw.N(var49), (var3x, var4x) -> a(var3x, var4x, var10, var31, var49)));
            var47++;
            if (var8 != 0) {
               return;
            }
         }

         return;
      }
   }

   private static void a(Pose var0, VertexConsumer var1, jw var2, a var3, boolean var4) {
      var2.w(
         (var2x, var4x, var6, var8, var10, var12, var14) -> {
            float var16 = (float)Math.cos(var12);
            float var17 = (float)Math.sin(var12);
            float var18 = (float)var8;
            float var19 = (float)(var8 * var10);
            int var15 = __$h.e;
            float var20 = (float)var2x;
            float var21 = (float)var4x;
            float var22 = (float)var6;
            int var23 = 0;

            while (var23 < 4) {
               float var26;
               label29: {
                  label28: {
                     int var10000 = var23;
                     if (var15 == 0) {
                        if (var23 == 0) {
                           break label28;
                        }

                        var10000 = var23;
                     }

                     if (var10000 != 3) {
                        var26 = 1.0F;
                        break label29;
                     }
                  }

                  var26 = -1.0F;
               }

               float var24 = var26;
               float var25 = var23 < 2 ? -1.0F : 1.0F;
               var1.addVertex(var0, var20 + var24 * var18 * var16 - var25 * var19 * var17, var21 + var24 * var18 * var17 + var25 * var19 * var16, var22)
                  .setUv((var24 + 1.0F) * 0.5F, (var25 + 1.0F) * 0.5F)
                  .setColor(var14);
               var23++;
               if (var15 != 0) {
                  break;
               }
            }
         },
         var4,
         var3.fire(),
         var3.core(),
         var3.style().e,
         1.0
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record r(bi owner, jw fire, bu tails) implements com.larpclient.loader.u0.c {
   }

   public static class k { public k(Object... args) {} 
    public static float scale = 0;

    public static float opacity = 0;
}
}
