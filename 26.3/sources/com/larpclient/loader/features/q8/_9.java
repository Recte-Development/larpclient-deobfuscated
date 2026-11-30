package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.pt;
import com.larpclient.loader.ng;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public final class _9 implements ng {
   private final u t = new u(21463920019784013L);
   private final HashMap<LivingEntity, Double> W = new HashMap<>();
   private mz b;
   private Object J;
   private Object c;
   private Vec3 O;

   public void clear() {
      this.t.L$V();
      int var10000 = __$h.e;
      this.W.clear();
      int var1 = var10000;
      this.J = this.c = null;
      if (var1 == 0) {
         this.O = null;
         if (this.b == null) {
            return;
         }

         this.b.close();
      }

      this.b = null;
   }

   public void bind(Object var1, Object var2) {
      _9 var10000;
      int var3 = __$h.e;
      var10000 = this;
      label18:
      if (var3 == 0) {
         if (this.J == var1) {
            var10000 = this;
            if (var3 != 0) {
               break label18;
            }

            if (this.c == var2) {
               return;
            }
         }

         this.clear();
         this.J = var1;
         var10000 = this;
      }

      var10000.c = var2;
   }

   public void attack(LivingEntity var1) {
      this.t.D(var1.getId(), var1, var1.getHealth(), pt.i());
   }

   public void damage(ClientLevel var1, Player var2, ClientboundDamageEventPacket var3, boolean var4, boolean var5, Predicate<Entity> var6) {
      int var10000 = __$h.e;
      Entity var8 = var1.getEntity(var3.entityId());
      int var7 = var10000;
      Entity var11 = var8;
      if (var7 == 0) {
         if (!(var8 instanceof LivingEntity)) {
            return;
         }

         var11 = var8;
      }

      LivingEntity var9 = (LivingEntity)var11;
      Entity var12 = var8;
      if (var7 == 0) {
         if (var8 == var2 && !var4) {
            return;
         }

         var12 = var3.getSource(var1).getEntity();
      }

      label33: {
         Entity var10 = var12;
         Entity var13 = var8;
         if (var7 == 0) {
            if (var8 == var2) {
               break label33;
            }

            var13 = var10;
         }

         if (var13 != var2) {
            boolean var14 = var5;
            if (var7 == 0) {
               if (!var5) {
                  return;
               }

               var14 = var6.test(var10);
            }

            if (!var14) {
               return;
            }
         }
      }

      this.t.D(var8.getId(), var8, var9.getHealth(), pt.i());
   }

   public void animation(ClientLevel var1, ClientboundAnimatePacket var2, Predicate<Entity> var3) {
      int var4;
      label48: {
         var4 = __$h.e;
         ClientboundAnimatePacket var10000 = var2;
         if (var4 == 0) {
            if (var2.getAction() == 0) {
               break label48;
            }

            var10000 = var2;
         }

         if (var10000.getAction() != 3) {
            return;
         }
      }

      Entity var5 = var1.getEntity(var2.getId());
      Entity var7 = var5;
      if (var4 == 0) {
         if (!(var5 instanceof LivingEntity)) {
            return;
         }

         var7 = var5;
      }

      LivingEntity var6 = (LivingEntity)var7;
      int var8 = (var3.test(var6) ? 1 : 0);
      if (var4 == 0) {
         if (var8 == 0 || var4 != 0) {
            return;
         }

         var8 = this.W.size();
      }

      if (var8 < 128 || var4 == 0 && this.W.containsKey(var6)) {
         this.W.put(var6, pt.i() + 2.5);
      }
   }

   public void tick(ClientLevel var1, Player var2, boolean var3, boolean var4, double var5, Predicate<Entity> var7) {
      Entity var23 = null;
      int var8;
      double var10000;
      label118: {
         var8 = __$h.e;
         Vec3 var9 = var2.position();
         if (var8 == 0) {
            if (this.O != null) {
               var10000 = var9.distanceToSqr(this.O);
               if (var8 != 0) {
                  break label118;
               }

               if (var10000 > 256.0) {
                  this.clear();
                  this.J = var1;
                  this.c = var2;
               }
            }

            this.O = var9;
         }

         var10000 = pt.i();
      }

      double var10 = var10000;
      this.W.entrySet().removeIf(var2x -> {
         int var3x = __$h.e;
         double var4x;
         int var10000x = (var4x = var10 - var2x.getValue()) == 0.0 ? 0 : (var4x < 0.0 ? -1 : 1);
         if (var3x == 0) {
            if (var10000x <= 0) {
               byte var5x = (byte)(var2x.getKey().isRemoved() ? 1 : 0);
               if (var3x != 0) {
                  return (var5x != 0);
               }

               if (var5x == 0) {
                  return false;
               }
            }

            var10000x = 1;
         }

         return (var10000x != 0);
      });
      this.t.t(var10, var0 -> ((Entity)var0).isRemoved());

      for (Entity var13 : var1.entitiesForRendering()) {
         Entity var20 = var13;
         if (var8 == 0) {
            if (!(var13 instanceof LivingEntity)) {
               continue;
            }

            var20 = var13;
         }

         LivingEntity var14 = (LivingEntity)var20;
         Entity var21 = var13;
         if (var8 == 0) {
            if (var13.isRemoved()) {
               continue;
            }

            var21 = var13;
         }

         if (!(var21.distanceToSqr(var2) > 64.0)) {
            Object var15 = var14.getLastHurtByMob();
            var10000 = (double)var15;
            if (var8 == 0) {
               if (var15 == null) {
                  var15 = var14.getLastHurtByPlayer();
               }

               var10000 = (double)var13;
            }

            boolean var16;
            label100: {
               label122: {
                  var16 = var10000 == var2 ? var3 : var15 == var2;
                  var23 = var13;
                  if (var8 == 0) {
                     label84:
                     if (var13 != var2) {
                        boolean var24 = var4;
                        if (var8 == 0) {
                           if (!var4) {
                              break label84;
                           }

                           var16 |= var7.test(var15);
                           var24 = var16;
                        }

                        if (!var24) {
                           for (LivingEntity var18 : this.W.keySet()) {
                              label92: {
                                 if (var8 == 0) {
                                    if (var8 != 0) {
                                       break label122;
                                    }

                                    if (!(var13.distanceToSqr(var18) <= 16.0)) {
                                       break label92;
                                    }

                                    var16 = true;
                                 }

                                 if (var8 == 0) {
                                    break;
                                 }
                              }

                              if (var8 != 0) {
                                 break;
                              }
                           }
                        }
                     }

                     var23 = var13;
                  }

                  if (var8 != 0) {
                     break label100;
                  }

                  if (var23 == var2 && !var3) {
                     this.t.L(var13.getId());
                  }
               }

               var23 = var13;
            }

            Vec3 var19 = var23.position();
            this.t.K(var13.getId(), var13, var14.getHealth(), var19.x, var19.y, var19.z, var14.getBbHeight(), var16, var10, var5);
            if (var8 != 0) {
               break;
            }
         }
      }
   }

   public void prepare(CameraRenderState var1, double var2, boolean var4, int var5) {
      int var6;
      label43: {
         var6 = __$h.e;
         _9 var10000 = this;
         if (var6 == 0) {
            if (this.b != null) {
               break label43;
            }

            var10000 = this;
         }

         var10000.b = new mz();
      }

      ArrayList var7 = new ArrayList();
      double var8 = pt.S();
      Vector3f var10 = new Vector3f(0.0F, 0.0F, -1.0F).rotate(var1.orientation);
      double var11 = Math.max(0.01, Math.abs(var1.projectionMatrix.m11()));
      double var13 = Math.max(1, Minecraft.getInstance().getWindow().getGuiScaledHeight());
      Iterator var15 = this.t.P(var8).iterator();

      while (true) {
         if (var15.hasNext()) {
            com.larpclient.loader.features.q8.u.v var16 = (com.larpclient.loader.features.q8.u.v)var15.next();
            if (var6 != 0) {
               break;
            }

            double var17 = var16.x() - var1.pos.x;
            double var19 = var16.y() - var1.pos.y;
            double var21 = var16.z() - var1.pos.z;
            double var23 = var17 * var10.x + var19 * var10.y + var21 * var10.z;
            double var29;
            int var28 = (var29 = var23 - 0.05) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
            if (var6 == 0) {
               if (var28 <= 0) {
                  continue;
               }

               var28 = (var4 ? 1 : 0);
            }

            if (var6 == 0) {
               var28 = var28 != 0 ? var5 : u.q(var16.damage());
            }

            int var25 = var28;
            double var26 = 0.5 * var23 / (var13 * var11 * 0.01890625);
            var7.add(new mz.l(var16.text(), var16.x(), var16.y(), var16.z(), var26 * var2 * var16.scale(), gb.n(var25, var16.opacity())));
            if (var6 == 0) {
               continue;
            }
         }

         this.b.Q(var7, var1);
         break;
      }
   }

   public void render(PoseStack var1, CameraRenderState var2, Object var3) {
      _9 var5;
      label24: {
         int var4 = __$h.e;
         var5 = this;
         if (var4 == 0) {
            if (this.b == null) {
               return;
            }

            var5 = this;
            if (var4 != 0) {
               break label24;
            }

            var5 = (_9)this.J;
         }

         if (var5 != var3) {
            return;
         }

         var5 = this;
      }

      var5.b.J(var1, var2, true);
   }

   public void endFrame() {
      int var1 = __$h.e;
      _9 var10000 = this;
      if (var1 == 0) {
         if (this.b == null) {
            return;
         }

         var10000 = this;
      }

      var10000.b.W();
   }
}
