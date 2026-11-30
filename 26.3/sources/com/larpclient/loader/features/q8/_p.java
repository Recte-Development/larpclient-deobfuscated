package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.ht;
import com.larpclient.q2;
import com.larpclient.q6;
import com.larpclient.qo;
import com.larpclient.ri;
import com.larpclient.m5.t;
import com.larpclient.module.i;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class _p implements com.larpclient.loader.q {
   private static final int S = -670364656;
   private final Set<Integer> X = new HashSet<>();
   private final Map<Integer, Boolean> h = new HashMap<>();
   private final Set<Integer> c = new HashSet<>();
   private final Set<Integer> f = new HashSet<>();
   private boolean C = true;
   private static  String[] a;
   private static  String[] b;

   public void clear() {
      this.X.clear();
      this.h.clear();
      this.c.clear();
      this.f.clear();
      this.C = true;
   }

   public void tick(com.larpclient.loader.q.l var1, boolean var2) {
      boolean var20 = false;
      com.larpclient.loader.features.q8._p var23 = null;
      int var10000 = __$h.e;
      this.h.clear();
      int var3 = var10000;
      if (var2) {
         Minecraft var4;
         var4 = Minecraft.getInstance();
         var18 = this.X;
         label119:
         if (var3 == 0) {
            this.X.clear();
            if (var1.mode().b("Outline")) {
               for (Entity var6 : q6.g(
                  var4.level.entitiesForRendering(),
                  var4.player,
                  (Double)var1.range().getValue(),
                  ((Double)var1.limit().getValue()).intValue(),
                  var1x -> d(var1, var1x)
               )) {
                  var18 = this.X;
                  if (var3 != 0) {
                     break label119;
                  }

                  this.X.add(var6.getId());
                  if (var3 != 0) {
                     break;
                  }
               }
            }

            var18 = var1.notifications().getValue();
         }

         if (!(Boolean)var18) {
            this.c.clear();
            this.f.clear();
            this.C = true;
         } else {
            HashSet var16 = new HashSet();
            Iterator var17 = var4.level.entitiesForRendering().iterator();

            while (true) {
               if (var17.hasNext()) {
                  Entity var7 = (Entity)var17.next();
                  if (var3 != 0) {
                     break;
                  }

                  Entity var19 = var7;
                  if (var3 == 0) {
                     if (var7 == var4.player) {
                        continue;
                     }

                     var19 = var7;
                  }

                  if (var3 == 0) {
                     if (!(var19 instanceof Player)) {
                        continue;
                     }

                     var19 = var7;
                  }

                  Player var8 = (Player)var19;
                  if (!var8.isAlive()) {
                     continue;
                  }

                  double var9;
                  label97: {
                     var9 = var4.player.distanceTo(var7);
                     if (var3 == 0) {
                        if (var9 > (Double)var1.range().getValue()) {
                           continue;
                        }

                        var20 = var16.add(var7.getId());
                        if (var3 != 0) {
                           break label97;
                        }
                     }

                     var20 = !this.c.contains(var7.getId());
                  }

                  boolean var11 = var20;
                  boolean var21 = this.f.contains(var7.getId());
                  if (var3 == 0) {
                     var21 = !var21;
                  }

                  label88: {
                     label87: {
                        label86: {
                           boolean var12 = var21;
                           var21 = var11;
                           if (var3 == 0) {
                              if (!var11) {
                                 if (var3 != 0) {
                                    break label88;
                                 }

                                 if (!var12) {
                                    break label86;
                                 }
                              }

                              var23 = this;
                              if (var3 != 0) {
                                 break label87;
                              }

                              var21 = this.C;
                           }

                           if (!var21) {
                              this.c.add(var7.getId());
                              String var13 = var8.getName().getString();
                              int var14 = (int)ht.w(var8);
                              String var15 = String.format("%.0fm", var9);
                              com.larpclient.bb.E(var13 + " - " + var14 + "HP - " + var15);
                              if (var3 == 0) {
                                 break label88;
                              }
                           }
                        }

                        var23 = this;
                     }

                     var23.c.add(var7.getId());
                  }

                  if (var3 == 0) {
                     continue;
                  }
               }

               this.c.retainAll(var16);
               this.f.clear();
               this.f.addAll(var16);
               this.C = false;
               break;
            }
         }
      }
   }

   private static boolean d(com.larpclient.loader.q.l var0, Entity var1) {
      int var2 = __$h.e;
      Object var10000 = var1;
      if (var2 == 0) {
         if (!(var1 instanceof LivingEntity)) {
            return false;
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000 instanceof Player) {
            if ((Boolean)var0.players().getValue()) {
               return true;
            }

            return false;
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000 instanceof Enemy) {
            if ((Boolean)var0.mobs().getValue()) {
               return true;
            }

            return false;
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (!(var10000 instanceof Animal)) {
            return false;
         }

         var10000 = var0.animals().getValue();
      }

      boolean var3 = (Boolean)var10000;
      return var2 != 0 ? var3 : var3;
   }

   public boolean outlining() {
      int var1 = __$h.e;
      boolean var10000 = this.X.isEmpty();
      if (var1 == 0) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public int outlineColor(com.larpclient.loader.q.l var1, LivingEntity var2) {
      int var3 = __$h.e;
      int var10000 = (d(var1, var2) ? 1 : 0);
      if (var3 == 0) {
         if (var10000 != 0) {
            var10000 = (this.X.contains(var2.getId()) ? 1 : 0);
            if (var3 != 0) {
               return var10000;
            }

            if (var10000 != 0) {
               double var4 = Minecraft.getInstance().player.distanceTo(var2);
               double var7;
               var10000 = (var7 = var4 - (Double)var1.range().getValue()) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
               if (var3 == 0) {
                  if (var10000 >= 0) {
                     return 0;
                  }

                  var10000 = p(var1, var2, var4);
               }

               return var10000;
            }
         }

         var10000 = 0;
      }

      return var10000;
   }

   private static int p(com.larpclient.loader.q.l var0, LivingEntity var1, double var2) {
      int var6;
      label20: {
         int var4 = __$h.e;
         LivingEntity var10000 = var1;
         if (var4 == 0) {
            if (var1 instanceof Player) {
               var6 = -4221441;
               break label20;
            }

            var10000 = var1;
         }

         var6 = (var10000 instanceof Enemy ? 1 : 0);
         if (var4 == 0) {
            var6 = var6 != 0 ? -943189 : -7677757;
         }
      }

      int var5 = var6;
      return var0.style().l(var5, var2, (Double)var0.range().getValue(), q6.d(var1), var1.getId());
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void renderBoxes(com.larpclient.loader.q.l var1) {
      int var22 = 0;
      Minecraft var3 = Minecraft.getInstance();
      int var10000 = __$h.e;
      float var4 = var3.getDeltaTracker().getGameTimeDeltaPartialTick(false);
      int var2 = var10000;
      long var5 = q2.W();
      boolean var14 = false /* VF: Semaphore variable */;

      label69: {
         short var10001;
         try {
            var14 = true;

            for (Entity var8 : q6.g(
               var3.level.entitiesForRendering(),
               var3.player,
               (Double)var1.range().getValue(),
               ((Double)var1.limit().getValue()).intValue(),
               var1x -> d(var1, var1x)
            )) {
               if (var2 != 0) {
                  var14 = false;
                  return;
               }

               int var9 = p(var1, (LivingEntity)var8, var3.player.distanceTo(var8));
               AABB var10 = q6.S(var8, var4);
               var1.style().m(var10, "Box", var9);
               if (var2 != 0) {
                  var14 = false;
                  break label69;
               }
            }

            var14 = false;
            break label69;
         } catch (RuntimeException var15) {
            gw.f("ESP", "Entity overlay failed", var15);
            var22 = -20051;
            var10001 = 18531;
            var14 = false;
         } finally {
            if (var14) {
               q2.h("ESP", var5);
            }
         }

         q2.h(a(var22, var10001), var5);
         return;
      }

      q2.h("ESP", var5);
   }

   public void renderScreen(com.larpclient.loader.q.l var1, GuiGraphicsExtractor var2, float var3) {
      i var49 = null;
      java.lang.String var56 = null;
      com.larpclient.loader.q.l var54 = null;
      int var10000 = __$h.e;
      Minecraft var5 = Minecraft.getInstance();
      q6 var6 = var1.style();
      i var7 = var1.mode();
      Camera var8 = var5.gameRenderer.mainCamera();
      Matrix4f var9 = q6.D(new Matrix4f());
      int var10 = var5.getWindow().getGuiScaledWidth();
      int var11 = var5.getWindow().getGuiScaledHeight();
      float var12 = 1.0F / Math.max(1, var5.getWindow().getGuiScale());
      boolean var13 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
      float var14 = e(var6.V(), var12);
      float var15 = e(0.5F, var12);
      List var16 = q6.g(
         var5.level.entitiesForRendering(), var5.player, (Double)var1.range().getValue(), ((Double)var1.limit().getValue()).intValue(), var1x -> d(var1, var1x)
      );
      int var17 = var16.size() - 1;
      int var4 = var10000;

      while (var17 >= 0) {
         label187: {
            label195: {
               Entity var18;
               label185: {
                  var18 = (Entity)var16.get(var17);
                  Object var45 = var6;
                  if (var4 == 0) {
                     if (var6.E()) {
                        break label185;
                     }

                     var45 = this.h.computeIfAbsent(var18.getId(), var2x -> var5.player.hasLineOfSight(var18));
                  }

                  if (!(Boolean)var45 && var4 == 0) {
                     break label195;
                  }
               }

               com.larpclient.m5.p var19 = com.larpclient.m5.j(q6.S(var18, var3), var8.position(), var9, var10, var11, var13);
               com.larpclient.m5.p var46 = var19;
               if (var4 == 0) {
                  if (var19 == null) {
                     break label195;
                  }

                  var46 = var19;
               }

               float var20 = G(var46.left(), var12);
               if (var4 != 0) {
                  break label187;
               }

               float var21 = G(var19.top(), var12);
               float var22 = G(var19.right(), var12);
               float var23 = G(var19.bottom(), var12);
               label171:
               if (!(var22 - var20 < 2.0F) && !(var23 - var21 < 3.0F)) {
                  LivingEntity var24 = (LivingEntity)var18;
                  int var25 = p(var1, var24, var5.player.distanceTo(var18));
                  var10000 = var25;
                  byte var10001 = 24;
                  if (var4 == 0) {
                     if (var25 >>> 24 == 0) {
                        break label171;
                     }

                     var10000 = var25;
                     var10001 = 24;
                  }

                  double var26;
                  int var28;
                  label197: {
                     label198: {
                        label199: {
                           label160: {
                              label159: {
                                 label200: {
                                    label201: {
                                       var26 = (var10000 >>> var10001) / 255.0;
                                       var28 = gb.b(-670364656, var26);
                                       i var48 = var7;
                                       String var55 = "Box";
                                       if (var4 == 0) {
                                          if (!var7.b(var55)) {
                                             var49 = var7;
                                             var56 = "Filled";
                                             if (var4 != 0) {
                                                break label200;
                                             }

                                             if (!var7.b(var56)) {
                                                break label201;
                                             }
                                          }

                                          var48 = var7;
                                          var55 = "Filled";
                                       }

                                       label149: {
                                          var10000 = (var48.b(var55) ? 1 : 0);
                                          if (var4 == 0) {
                                             if (var10000 == 0) {
                                                break label149;
                                             }

                                             var10000 = gb.b(var25, var6.J());
                                          }

                                          int var29 = var10000;
                                          qo.V(
                                             var2,
                                             var20 + var14 + var15,
                                             var21 + var14 + var15,
                                             var22 - var14 - var15,
                                             var23 - var14 - var15,
                                             var29,
                                             gb.b(var29, 0.45)
                                          );
                                       }

                                       J(var2, var20 - var15, var21 - var15, var22 + var15, var23 + var15, var14 + 2.0F * var15, var28);
                                       J(var2, var20, var21, var22, var23, var14, var25);
                                       if (var4 == 0) {
                                          break label159;
                                       }
                                    }

                                    var49 = var7;
                                    if (var4 != 0) {
                                       break label160;
                                    }

                                    var56 = "Corners";
                                 }

                                 if (var49.b(var56)) {
                                    float var42 = var22 - var20;
                                    float var30 = var23 - var21;
                                    float var31 = Math.min(Math.max(G(var42 * 0.28F, var12), 2.0F * var14), var42 / 2.0F - var15);
                                    float var32 = Math.min(Math.max(G(var30 * 0.2F, var12), 2.0F * var14), var30 / 2.0F - var15);
                                    var31 = Math.max(var31, var14);
                                    var32 = Math.max(var32, var14);
                                    int var33 = 0;

                                    label138:
                                    do {
                                       var10000 = var33;

                                       label135:
                                       while (true) {
                                          if (var10000 >= 2) {
                                             break label138;
                                          }

                                          if (var4 != 0) {
                                             break label199;
                                          }

                                          float var34 = var33 == 0 ? var15 : 0.0F;
                                          var10000 = var33;
                                          if (var4 == 0) {
                                             var10000 = var33 == 0 ? var28 : var25;
                                          }

                                          int var35 = var10000;
                                          int var36 = 0;

                                          while (true) {
                                             if (var36 >= 4) {
                                                break label135;
                                             }

                                             var10000 = var36;
                                             if (var4 != 0) {
                                                break;
                                             }

                                             if (var4 == 0) {
                                                var10000 = (var36 & 1) == 0 ? 1 : -1;
                                             }

                                             int var37 = var10000;
                                             var10000 = var36;
                                             if (var4 == 0) {
                                                var10000 = var36 < 2 ? 1 : -1;
                                             }

                                             int var38 = var10000;
                                             float var39 = (var37 > 0 ? var20 : var22) - var37 * var34;
                                             float var40 = (var38 > 0 ? var21 : var23) - var38 * var34;
                                             S(var2, var39, var40, var37, var38, var31 + 2.0F * var34, var32 + 2.0F * var34, var14 + 2.0F * var34, var35);
                                             var36++;
                                             if (var4 != 0) {
                                                break label135;
                                             }
                                          }
                                       }

                                       var33++;
                                    } while (var4 == 0);
                                 }
                              }

                              var49 = var7;
                           }

                           if (var4 != 0) {
                              break label198;
                           }

                           if (var49.b("Skeleton")) {
                              try {
                                 A(var2, var24, var3, var8, var9, var10, var11, var13, var25, var14, var15);
                              } catch (RuntimeException var41) {
                                 gw.f("ESP", "Skeleton overlay failed", var41);
                              }
                           }
                        }

                        var54 = var1;
                        if (var4 != 0) {
                           break label197;
                        }

                        var49 = var1.healthBars().getValue();
                     }

                     if (!(Boolean)var49) {
                        break label171;
                     }

                     var54 = var1;
                  }

                  A(var54, var2, var24, var20, var21, var22, var23, var10, var11, var12, var15, var26, var28);
               }
            }

            var17--;
         }

         if (var4 != 0) {
            break;
         }
      }
   }

   private static void A(
      com.larpclient.loader.q.l var0,
      GuiGraphicsExtractor var1,
      LivingEntity var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      int var8,
      float var9,
      float var10,
      double var11,
      int var13
   ) {
      float var36 = 0;
      float var15 = e(((Double)var0.healthWidth().getValue()).floatValue(), var9);
      int var10000 = __$h.e;
      float var16 = G(2.0F, var9);
      int var14 = var10000;
      float var41;
      var10000 = (var41 = var3 - var10 - var16 - var15 - var10 - 1.0F) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
      if (var14 == 0) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      int var17;
      label95: {
         var17 = var10000;
         var10000 = var17;
         if (var14 == 0) {
            if (var17 != 0) {
               var36 = var3 - var10 - var16 - var15;
               break label95;
            }

            var10000 = var7;
         }

         var36 = Math.min(var10000 - var15 - var10, var5 + var10 + var16);
      }

      float var18;
      float var21;
      label89: {
         var18 = var36;
         double var19 = Math.clamp(q6.d(var2), 0.0, 1.0);
         var21 = G(var6 - (var6 - var4) * (float)var19, var9);
         double var42;
         var10000 = (var42 = var19 - 0.5) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
         if (var14 == 0) {
            if (var10000 < 0) {
               var10000 = gb.o(-44442, -10660, var19 * 2.0);
               break label89;
            }

            var10000 = -10660;
         }

         var10000 = gb.o(var10000, -10951269, (var19 - 0.5) * 2.0);
      }

      int var22 = var10000;
      Object var39 = var1;
      if (var14 == 0) {
         qo.x(var1, var18 - var10, var4 - var10, var18 + var15 + var10, var6 + var10, var13);
         qo.x(var1, var18, var4, var18 + var15, var6, gb.b(-1070977739, var11));
         qo.V(var1, var18, var21, var18 + var15, var6, gb.b(var22, var11), gb.b(gb.o(var22, -16777216, 0.22), var11));
         if (var2.getAbsorptionAmount() > 0.0F) {
            double var23 = Math.min(1.0F, var2.getAbsorptionAmount() / Math.max(1.0F, var2.getMaxHealth()));
            float var25 = Math.max(var9, G(var15 / 3.0F, var9));
            float var26 = G(var6 - (var6 - var4) * (float)var23, var9);
            float var27 = var17 != 0 ? var18 : var18 + var15 - var25;
            qo.x(var1, var27, var26, var27 + var25, var6, gb.b(-10660, var11));
         }

         var39 = var0.healthText().getValue();
      }

      int var40 = (Boolean)var39;
      if (var14 == 0) {
         if (var40 == 0) {
            return;
         }

         var40 = (int)Math.ceil(ht.w(var2));
      }

      String var31 = var40 + " HP";
      int var24 = ri.a(var31);
      float var32 = G(Math.clamp((var3 + var5 - var24) / 2.0F, 3.0F, Math.max(3, var7 - var24 - 3)), var9);
      float var33 = G(Math.min(var8 - 11, var6 + var10 + 3.0F), var9);
      qo.x(var1, var32 - 3.0F, var33 - 1.5F, var32 + var24 + 3.0F, var33 + 9.5F, var13);
      var1.pose().pushMatrix();

      try {
         var1.pose().translate(var32, var33);
         ri.G(var1, var31, 0, 0, gb.b(-723464, var11));
      } finally {
         var1.pose().popMatrix();
      }
   }

   private static float G(float var0, float var1) {
      return Math.round(var0 / var1) * var1;
   }

   private static float e(float var0, float var1) {
      return Math.max(var1, G(var0, var1));
   }

   private static void J(GuiGraphicsExtractor var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      qo.x(var0, var1, var2, var3, var2 + var5, var6);
      qo.x(var0, var1, var4 - var5, var3, var4, var6);
      qo.x(var0, var1, var2 + var5, var1 + var5, var4 - var5, var6);
      qo.x(var0, var3 - var5, var2 + var5, var3, var4 - var5, var6);
   }

   private static void S(GuiGraphicsExtractor var0, float var1, float var2, int var3, int var4, float var5, float var6, float var7, int var8) {
      qo.x(
         var0,
         Math.min(var1, var1 + var3 * var5),
         Math.min(var2, var2 + var4 * var7),
         Math.max(var1, var1 + var3 * var5),
         Math.max(var2, var2 + var4 * var7),
         var8
      );
      qo.x(
         var0,
         Math.min(var1, var1 + var3 * var7),
         Math.min(var2 + var4 * var7, var2 + var4 * var6),
         Math.max(var1, var1 + var3 * var7),
         Math.max(var2 + var4 * var7, var2 + var4 * var6),
         var8
      );
   }

   private static void A(
      GuiGraphicsExtractor var0, LivingEntity var1, float var2, Camera var3, Matrix4f var4, int var5, int var6, boolean var7, int var8, float var9, float var10
   ) {
      net.minecraft.world.phys.Vec3 var52 = null;
      net.minecraft.client.gui.GuiGraphicsExtractor var54 = null;
      int var10000 = __$h.e;
      Vec3 var12 = q6.B(var1, var2);
      double var13 = var1.getBbHeight();
      double var15 = var1.getBbWidth();
      double var17 = Math.toRadians(Mth.rotLerp(var2, var1.yBodyRotO, var1.yBodyRot));
      int var11 = var10000;
      Vec3 var19 = new Vec3(-Math.sin(var17), 0.0, Math.cos(var17));
      Vec3 var20 = new Vec3(Math.cos(var17), 0.0, Math.sin(var17));
      double var21 = var1.walkAnimation.position(var2) * 0.6662;
      double var23 = Math.min(1.0F, var1.walkAnimation.speed(var2));
      double var25 = Math.cos(var21) * 1.4 * var23;
      double var27 = Math.cos(var21) * var23;
      Vec3 var29 = var12.add(0.0, var13 * 0.375, 0.0);
      Vec3 var30 = var12.add(0.0, var13 * 0.75, 0.0);
      Vec3 var31 = var12.add(0.0, var13 * 0.6875, 0.0);
      Vec3 var32 = var31.add(var20.scale(var15 * 0.55));
      Vec3 var33 = var31.add(var20.scale(-var15 * 0.55));
      Vec3 var34 = var29.add(var20.scale(var15 * 0.18));
      Vec3 var35 = var29.add(var20.scale(-var15 * 0.18));
      Vec3[][] var36 = new Vec3[][]{
         {var29, var30},
         {var32, var33},
         {var34, var35},
         {var32, S(var32, var19, var13 * 0.3125, var27)},
         {var33, S(var33, var19, var13 * 0.3125, -var27)},
         {var34, S(var34, var19, var13 * 0.375, -var25)},
         {var35, S(var35, var19, var13 * 0.375, var25)}
      };
      Vec3 var37 = var3.position();
      ArrayList var38 = new ArrayList(var36.length);
      Vec3[][] var39 = var36;
      int var40 = var39.length;
      int var41 = 0;

      while (true) {
         if (var41 < var40) {
            Vec3[] var42 = var39[var41];
            var52 = var42[0];
            if (var11 != 0) {
               break;
            }

            com.larpclient.m5.z var43 = com.larpclient.m5.X(var52, var42[1], var37, var4, var5, var6, var7);
            if (var11 == 0) {
               if (var43 != null) {
                  var38.add(var43);
               }

               var41++;
            }

            if (var11 == 0) {
               continue;
            }
         }

         var52 = var12.add(0.0, var13 * 0.875, 0.0);
         break;
      }

      t var47 = com.larpclient.m5.n(var52, var37, var4, new Vector3f(var3.upVector()), var5, var6, var7);
      var40 = var47 == null ? 0 : Math.max(1, Math.round(var47.scale() * (float)var13 * 0.125F));
      var41 = gb.b(-670364656, (var8 >>> 24) / 255.0);
      int var50 = 0;

      while (var50 < 2) {
         var10000 = var50;
         if (var11 == 0) {
            var10000 = var50 == 0 ? var41 : var8;
         }

         int var51 = var10000;
         float var44 = var50 == 0 ? var9 + 2.0F * var10 : var9;
         Iterator var45 = var38.iterator();

         label87: {
            float var10001;
            while (true) {
               if (var45.hasNext()) {
                  com.larpclient.m5.z var46 = (com.larpclient.m5.z)var45.next();
                  var54 = var0;
                  var10001 = var46.x1();
                  if (var11 != 0) {
                     break;
                  }

                  qo.c(var0, var10001, var46.y1(), var46.x2(), var46.y2(), var44, var51);
                  if (var11 == 0) {
                     continue;
                  }
               }

               if (var47 == null) {
                  break label87;
               }

               var54 = var0;
               var10001 = var47.x();
               break;
            }

            int var55 = Math.round(var10001);
            int var10002 = Math.round(var47.y());
            int var10004 = var50;
            if (var11 == 0) {
               var10004 = var50 == 0 ? 1 : 0;
            }

            qo.E(var54, var55, var10002, var40 + var10004, var51);
         }

         var50++;
         if (var11 != 0) {
            break;
         }
      }
   }

   private static Vec3 S(Vec3 var0, Vec3 var1, double var2, double var4) {
      return var0.add(var1.scale(-Math.sin(var4) * var2)).add(0.0, -Math.cos(var4) * var2, 0.0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
