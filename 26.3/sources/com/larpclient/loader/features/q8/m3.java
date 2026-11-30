package com.larpclient.loader.features.q8;

import com.larpclient.g6;
import com.larpclient.gb;
import com.larpclient.pt;
import com.larpclient.loader.ny;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.phys.Vec3;

public final class m3 implements ny {
   private final HashMap<Integer, ThrownEnderpearl> T = new HashMap<>();
   private final ArrayList<m3.n> R = new ArrayList<>();
   private final Random U = new Random();
   private Object W;
   private Object G;
   private Vec3 P;
   private int n;

   public void clear() {
      this.T.clear();
      this.R.clear();
      this.W = this.G = null;
      this.P = null;
      this.n = 0;
   }

   public void tick(Entity var1, ClientLevel var2, int var3, double var4, double var6, double var8) {
      int var27 = 0;
      m3 var20 = null;
      m3 var21 = null;
      int var10;
      double var22;
      label130: {
         Vec3 var11;
         label129: {
            label128: {
               int var10000 = __$h.e;
               var11 = var1.position();
               var10 = var10000;
               var20 = this;
               label127:
               if (var10 == 0) {
                  if (this.W == var2) {
                     var20 = this;
                     if (var10 != 0) {
                        break label127;
                     }

                     if (this.G == var1) {
                        var21 = this;
                        if (var10 != 0) {
                           break label129;
                        }

                        if (this.P == null) {
                           break label128;
                        }

                        var22 = var11.distanceToSqr(this.P);
                        if (var10 != 0) {
                           break label130;
                        }

                        if (!(var22 > 256.0)) {
                           break label128;
                        }
                     }
                  }

                  var20 = this;
               }

               var20.clear();
            }

            this.W = var2;
            this.G = var1;
            var21 = this;
         }

         var21.P = var11;
         var22 = pt.i();
      }

      double var12 = var22;
      this.T.entrySet().removeIf(var1x -> {
         int var2x = __$h.e;
         Object var10000x = var2;
         if (var2x == 0) {
            if (var2.getEntity(var1x.getKey()) != var1x.getValue()) {
               return true;
            }

            var10000x = var1x.getValue();
         }

         boolean var3x = ((ThrownEnderpearl)var10000x).isRemoved();
         return var2x != 0 ? var3x : var3x;
      });
      HashSet var14 = new HashSet();
      int var15 = 0;
      Iterator var16 = var2.entitiesForRendering().iterator();

      while (true) {
         label106:
         if (var16.hasNext()) {
            Entity var17 = (Entity)var16.next();
            if (var10 != 0) {
               break;
            }

            Entity var23 = var17;
            if (var10 == 0) {
               if (!(var17 instanceof ThrownEnderpearl)) {
                  continue;
               }

               var23 = var17;
            }

            ThrownEnderpearl var18 = (ThrownEnderpearl)var23;
            ThrownEnderpearl var24 = var18;
            if (var10 == 0) {
               if (var18.isRemoved()) {
                  continue;
               }

               var24 = var18;
            }

            label135: {
               double var28;
               int var25 = (var28 = var24.distanceToSqr(var1) - 16384.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
               if (var10 == 0) {
                  if (var25 > 0) {
                     continue;
                  }

                  var15++;
                  if (var10 != 0) {
                     break label135;
                  }

                  var25 = var15;
               }

               if (var25 > 32) {
                  break label106;
               }

               var14.add(var18.getId());
            }

            label137: {
               label138: {
                  m3 var26 = this;
                  if (var10 == 0) {
                     if (this.T.get(var18.getId()) == var18) {
                        int var19 = 0;

                        while (var19 < var3) {
                           if (var10 != 0) {
                              break label137;
                           }

                           var27 = this.R.size();
                           if (var10 != 0) {
                              break label138;
                           }

                           if (var27 >= 4096) {
                              break;
                           }

                           this.R
                              .add(
                                 new m3.n(
                                    var18.position(),
                                    new Vec3(
                                       (this.U.nextDouble() * 2.0 - 1.0) * var4,
                                       (this.U.nextDouble() * 2.0 - 1.0) * var4 * 0.25,
                                       (this.U.nextDouble() * 2.0 - 1.0) * var4
                                    ),
                                    var6,
                                    var12,
                                    this.n++
                                 )
                              );
                           var19++;
                           if (var10 != 0) {
                              break;
                           }
                        }
                     }

                     var26 = this;
                  }

                  if (var10 != 0) {
                     break label137;
                  }

                  var27 = var26.T.size();
               }

               if (var27 < 32 || var10 == 0 && this.T.containsKey(var18.getId())) {
                  this.T.put(var18.getId(), var18);
               }
            }

            if (var10 == 0) {
               continue;
            }
         }

         this.T.keySet().retainAll(var14);
         this.R.removeIf(var4x -> var4x.c(var12, var8));
         break;
      }
   }

   public boolean glowing(Object var1, double var2, double var4, double var6, boolean var8, int var9) {
      int var15 = 0;
      int var10 = __$h.e;
      m3 var10000 = this;
      if (var10 == 0) {
         if (this.W != var1) {
            return false;
         }

         var10000 = this;
      }

      Iterator var11 = var10000.R.iterator();

      while (true) {
         if (var11.hasNext()) {
            m3.n var12 = (m3.n)var11.next();
            double var13 = F(var12, var2, var4, var6);
            double var17;
            var15 = (var17 = var13 - 0.001) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            if (var10 != 0) {
               break;
            }

            label37: {
               if (var10 == 0) {
                  if (var15 < 0) {
                     break label37;
                  }

                  int var16 = x(var12, var2, var8, var9);
                  if (var10 != 0) {
                     return (var16 != 0);
                  }

                  var15 = gb.b(var16, var13) >>> 24;
               }

               if (var15 != 0) {
                  return true;
               }
            }

            if (var10 == 0) {
               continue;
            }
         }

         var15 = 0;
         break;
      }

      return (boolean)(var15 != 0);
   }

   private static double F(m3.n var0, double var1, double var3, double var5) {
      double var7 = Math.clamp((var1 - var0.q) / var3, 0.0, 1.0);
      return Math.pow(1.0 - var7, var5);
   }

   private static int x(m3.n var0, double var1, boolean var3, int var4) {
      int var5 = __$h.e;
      byte var10000 = (byte)(var3 ? 1 : 0);
      if (var5 == 0) {
         var10000 = (byte)(var3 != false ? gb.o(com.larpclient.mk.W, com.larpclient.mk.x, 0.5 + 0.5 * Math.sin(var1 * 2.0 + var0.e * 0.04)) : var4);
      }

      return var10000;
   }

   public void render(
      PoseStack var1, g6 var2, CameraRenderState var3, Object var4, double var5, double var7, double var9, double var11, boolean var13, int var14
   ) {
      int var15 = __$h.e;
      if (this.W == var4) {
         com.larpclient.b6 var16 = new com.larpclient.b6(var1, var2, var3);

         for (m3.n var18 : this.R) {
            double var19 = F(var18, var5, var9, var11);
            if (!(var19 < 0.001)) {
               Vec3 var21 = var18.m.lerp(var18.V, pt.d());
               int var22 = x(var18, var5, var13, var14);
               double var23 = Math.clamp((var5 - var18.q) / var9, 0.0, 1.0);
               var22 = gb.o(var22, var22 & 0xFF000000 | 16777215, 0.22 * Math.pow(1.0 - var23, 4.0));
               var16.v(var21, j(var7, var23, var18.e), gb.b(var22, var19));
               if (var15 != 0) {
                  break;
               }
            }
         }
      }
   }

   public static double j(double var0, double var2, int var4) {
      int var5 = var4 * -1640531527;
      var5 ^= var5 >>> 16;
      double var6 = 0.74 + 0.26 * (var5 >>> 8 & 65535) / 65535.0;
      return var0 * var6 * (1.0 - 0.55 * com.larpclient.m.z(var2));
   }

   private static final class n {
      Vec3 V;
      Vec3 m;
      Vec3 h;
      final double j;
      final double q;
      final int e;

      n(Vec3 var1, Vec3 var2, double var3, double var5, int var7) {
         this.V = this.m = var1;
         this.h = var2;
         this.j = var3;
         this.q = var5;
         this.e = var7;
      }

      boolean c(double var1, double var3) {
         int var10000 = __$h.e;
         this.m = this.V;
         int var5 = var10000;
         this.V = this.V.add(this.h);
         this.h = this.h.add(0.0, -this.j, 0.0).scale(0.96);
         double var7;
         var10000 = (var7 = var1 - this.q - var3) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
         if (var5 == 0) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         return (var10000 != 0);
      }
   }
}
