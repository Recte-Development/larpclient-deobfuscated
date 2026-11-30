package com.larpclient.loader.features.q2;

import com.larpclient.a6;
import com.larpclient.ek;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.hj;
import com.larpclient.q7;
import com.larpclient.rj;
import com.larpclient.rm;
import com.larpclient.h_.d;
import com.larpclient.loader.c;
import com.larpclient.loader.features.q2.bo.m;
import com.larpclient.module.Module;
import com.larpclient.module.v6;
import com.larpclient.module.w0;
import com.larpclient.rj.g;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class bo implements c {
   private static  Item[] k;
   private static final int f = 20;
   private final Minecraft X = Minecraft.getInstance();
   private bo.w B = ((bo.w)null).O;
   private m w;
   private m z;
   private com.larpclient.loader.features.q2.bo.u v;
   private double[] S;
   private BlockPos M;
   private Vec3 K;
   private long c;
   private float g = -1.0F;
   private String l = "";
   private Module r;
   private static  String[] a;
   private static  String[] b;

   public void explosion(Vec3 var1, float var2) {
      int var3 = com.larpclient.loader.features.q2.f.p;
      bo var10000 = this;
      if (var3 == 0) {
         if (this.B != ((bo.w)null).D) {
            return;
         }

         var10000 = this;
      }

      Vec3 var4 = var10000.K;
      if (var3 == 0) {
         if (var10000.K == null) {
            return;
         }

         var4 = var1;
      }

      if (var4.distanceToSqr(this.K) < 1.0) {
         this.g = var2;
      }
   }

   public void tick(com.larpclient.loader.c.l var1, long var2) {
      int var4;
      int var11;
      label97: {
         label100: {
            var4 = com.larpclient.loader.features.q2.f.p;
            bo var10000 = this;
            com.larpclient.loader.c.l var10001 = var1;
            if (var4 == 0) {
               this.r = var1.module();
               if (this.B != ((bo.w)null).D) {
                  break label100;
               }

               var10000 = this;
               var10001 = var1;
            }

            var11 = (var10000.p(var10001, var2) ? 1 : 0);
            if (var4 != 0) {
               break label97;
            }

            if (var11 != 0) {
               return;
            }
         }

         var11 = (var1.paused() ? 1 : 0);
      }

      if (var4 == 0) {
         if (var11 != 0) {
            this.R(var1, "Paused: screen, focus or another camera owner");
            return;
         }

         var11 = this.s();
      }

      int var5 = var11;
      if (var4 == 0) {
         if (var5 >= 0) {
            Item var6 = p();
            if (var4 == 0) {
               label79:
               if (var6 != null) {
                  var11 = rj.g(Items.TNT_MINECART, true);
                  if (var4 == 0) {
                     if (var11 == -1) {
                        break label79;
                     }

                     var11 = (v6.Q() ? 1 : 0);
                  }

                  if (var4 == 0) {
                     if (var11 != 0) {
                        this.R(var1, "Paused while Kill Aura lowers your shield");
                        return;
                     }

                     var11 = Math.max(var5, var1.charge());
                  }

                  double[] var7 = b0.S(b0.a(var11));
                  this.w = var1.visible() ? this.n(var1, var6, var7) : this.J(var1, var6, var7);
                  if (var4 == 0) {
                     if (this.w == null) {
                        this.B = ((bo.w)null).O;
                        this.v = null;
                        var1.report(this.l);
                        return;
                     }

                     this.B = ((bo.w)null).A;
                     var1.highlight(this.w.rail());
                  }

                  var11 = (var1.visible() ? 1 : 0);
                  label65:
                  if (var4 == 0) {
                     if (var11 != 0) {
                        var11 = (q7.i(var1.module()) ? 1 : 0);
                        if (var4 != 0) {
                           break label65;
                        }

                        if (var11 != 0) {
                           float[] var8 = h_.J(this.X.player.getEyePosition(), this.w.aim());
                           float[] var9 = hj.i(this.X.player.getYRot(), this.X.player.getXRot(), var8[0], var8[1], var1.turnSpeed());
                           h_.S(var1.module(), d.v, var9[0], var9[1], 1.0);
                        }
                     }

                     var11 = var5;
                  }

                  if (var11 < var1.charge()) {
                     var1.status(String.format(Locale.ROOT, "Drawing %d/%d; expected %.1f HP", var5, var1.charge(), this.w.damage()));
                     return;
                  }

                  var1.status(String.format(Locale.ROOT, "Armed; expected %.1f HP, worst self %.1f HP", this.w.damage(), this.w.self()));
                  m var10 = this.w;
                  q7.j(var1.module(), () -> this.u(var1), () -> {
                     int var3 = com.larpclient.loader.features.q2.f.p;
                     bo var10000x = this;
                     if (var3 == 0) {
                        if (this.w != var10) {
                           return false;
                        }

                        var10000x = this;
                     }

                     if (var3 == 0) {
                        if (var10000x.B != ((bo.w)null).A) {
                           return false;
                        }

                        var10000x = this;
                     }

                     boolean var4x = var10000x.z(var1);
                     return var3 != 0 ? var4x : var4x;
                  });
                  return;
               }

               this.R(var1, "Rails and TNT carts must be in your hotbar or hands");
            }

            return;
         }

         this.R(var1, "Draw a Flame bow to arm");
      }
   }

   private m n(com.larpclient.loader.c.l var1, Item var2, double[] var3) {
      m var21 = null;
      int var10000 = com.larpclient.loader.features.q2.f.p;
      List var5 = this.m(var1);
      int var4 = var10000;
      if (var5.isEmpty()) {
         return this.k(var1.mobs() ? "No target in range" : "No target (enable Mobs to test on hostile mobs)");
      }

      label132: {
         bo var16 = this;
         if (var4 == 0) {
            if (this.w == null) {
               break label132;
            }

            var16 = this;
         }

         if (var16.w.target() != null && var5.contains(this.w.target())) {
            m var6 = this.x(var1, this.w.rail(), this.w.aim(), var2, var3, var5);
            if (var4 != 0) {
               return var6;
            }

            if (var6 != null) {
               return var6;
            }
         }
      }

      m var15 = null;
      HashSet var7 = new HashSet();
      Iterator var8 = var5.iterator();

      label118:
      while (true) {
         int var18 = (var8.hasNext() ? 1 : 0);

         label114:
         while (true) {
            if (var18 != 0) {
               LivingEntity var9 = (LivingEntity)var8.next();
               if (var4 != 0) {
                  break;
               }

               int var10 = -1;

               label109:
               do {
                  var18 = var10;

                  label106:
                  while (true) {
                     if (var18 > 0) {
                        break label109;
                     }

                     var18 = -1;
                     if (var4 != 0) {
                        continue label114;
                     }

                     int var11 = -1;

                     while (true) {
                        if (var11 > 1) {
                           break label106;
                        }

                        var18 = -1;
                        if (var4 != 0) {
                           break;
                        }

                        int var12 = -1;

                        while (var12 <= 1) {
                           BlockPos var20 = var9.blockPosition().offset(var11, var10, var12);
                           if (var4 != 0) {
                              return (m)var20;
                           }

                           label98: {
                              BlockPos var13 = var20;
                              if (var7.add(var13)) {
                                 m var14 = this.x(var1, var13, null, var2, var3, var5);
                                 if (var4 != 0) {
                                    break label98;
                                 }

                                 label95:
                                 if (var14 != null) {
                                    var21 = var15;
                                    label93:
                                    if (var4 == 0) {
                                       if (var15 != null) {
                                          var21 = var14;
                                          if (var4 != 0) {
                                             break label93;
                                          }

                                          if (!(d(var14) > d(var15))) {
                                             break label95;
                                          }
                                       }

                                       var21 = var14;
                                    }

                                    var15 = var21;
                                 }
                              }

                              var12++;
                           }

                           if (var4 != 0) {
                              break;
                           }
                        }

                        var11++;
                        if (var4 != 0) {
                           break label106;
                        }
                     }
                  }

                  var10++;
               } while (var4 == 0);

               if (var4 == 0) {
                  continue label118;
               }
            }

            if (var4 != 0) {
               return var15;
            }

            if (var15 != null) {
               return var15;
            }
            break;
         }

         return this.k("No reachable rail spot meets the damage limits");
      }
   }

   private static double d(m var0) {
      return var0.damage() - var0.self() * 0.25;
   }

   private m x(com.larpclient.loader.c.l var1, BlockPos var2, Vec3 var3, Item var4, double[] var5, List<LivingEntity> var6) {
      java.util.List<net.minecraft.world.phys.Vec3> var17 = null;
      int var7;
      bo var15;
      label59: {
         var7 = com.larpclient.loader.features.q2.f.p;
         ClientLevel var10000 = this.X.level;
         if (var7 == 0) {
            if (!this.X.level.hasChunkAt(var2)) {
               return null;
            }

            var15 = this;
            if (var7 != 0) {
               break label59;
            }

            var10000 = this.X.level;
         }

         if (!var10000.getBlockState(var2).is(BlockTags.RAILS) && !rj.K(var2)) {
            return null;
         }

         var15 = this;
      }

      Vec3 var8 = var15.X.player.getEyePosition();
      double var9 = this.I(var1);
      Vec3 var16 = var8;
      if (var7 == 0) {
         if (var8.distanceToSqr(Vec3.atCenterOf(var2)) > (var9 + 1.0) * (var9 + 1.0)) {
            return null;
         }

         var16 = var3;
      }

      label48: {
         if (var7 == 0) {
            if (var16 == null) {
               var17 = r(var2);
               break label48;
            }

            var16 = var3;
         }

         var17 = List.of(var16);
      }

      for (Vec3 var12 : var17) {
         Vec3 var13 = var12.subtract(var8);
         com.larpclient.loader.features.q2.bo.u var14 = this.T(var1, var13, var13, var2, var4);
         if (var14 != null) {
            return this.d(var1, var14, var12, var5, var6, true);
         }

         if (var7 != 0) {
            break;
         }
      }

      return null;
   }

   private static List<Vec3> r(BlockPos var0) {
      ArrayList var2 = new ArrayList(9);
      double[] var3 = new double[]{0.0, -0.42, 0.42};
      int var4 = var3.length;
      int var5 = 0;
      int var1 = com.larpclient.loader.features.q2.f.p;

      label29:
      while (true) {
         int var10000 = var5;

         label27:
         while (var10000 < var4) {
            double var6 = var3[var5];

            for (double var11 : new double[]{0.0, -0.42, 0.42}) {
               var10000 = (var2.add(new Vec3(var0.getX() + 0.5 + var6, var0.getY() + 0.0625, var0.getZ() + 0.5 + var11)) ? 1 : 0);
               if (var1 != 0) {
                  continue label27;
               }

               if (var1 != 0) {
                  break;
               }
            }

            var5++;
            if (var1 != 0) {
               return var2;
            }
            continue label29;
         }

         return var2;
      }
   }

   private m J(com.larpclient.loader.c.l var1, Item var2, double[] var3) {
      Vec3 var4 = this.X.player.getLookAngle();
      com.larpclient.loader.features.q2.bo.u var5 = this.T(var1, var4, var4, null, var2);
      return var5 == null ? null : this.d(var1, var5, var5.center(), var3, this.m(var1), false);
   }

   private m d(com.larpclient.loader.c.l var1, com.larpclient.loader.features.q2.bo.u var2, Vec3 var3, double[] var4, List<LivingEntity> var5, boolean var6) {
      int var7;
      double var8;
      label54: {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         var8 = com.larpclient.loader.features.q2.a.k(this.X.player, var2.center(), var4[2]);
         var7 = var10000;
         boolean var17 = var1.antiSelf();
         if (var7 == 0) {
            if (!var17) {
               break label54;
            }

            var17 = com.larpclient.loader.features.q2.a.c(var8, var1.maxSelf(), this.X.player.getHealth() + this.X.player.getAbsorptionAmount());
         }

         if (!var17) {
            return this.k(String.format(Locale.ROOT, "Worst-case self damage %.1f HP is over the limit", var8));
         }
      }

      LivingEntity var10 = null;
      double var11 = 0.0;
      Iterator var13 = var5.iterator();

      while (true) {
         if (var13.hasNext()) {
            LivingEntity var14 = (LivingEntity)var13.next();
            if (var7 != 0) {
               break;
            }

            label41: {
               double var15 = b0.r(com.larpclient.loader.features.q2.a.k(var14, var2.center(), var4));
               if (var7 == 0) {
                  if (!(var15 > var11)) {
                     break label41;
                  }

                  var11 = var15;
               }

               var10 = var14;
            }

            if (var7 == 0) {
               continue;
            }
         }

         if (var6) {
            if (var7 != 0) {
               return (m)var10;
            }

            if (var10 == null || var11 < var1.minDamage()) {
               return this.k(String.format(Locale.ROOT, "Expected %.1f HP is below Min Damage", var11));
            }
         }
         break;
      }

      return new m(var2.rail(), var3, var10, var11, var8);
   }

   private com.larpclient.loader.features.q2.bo.u T(com.larpclient.loader.c.l var1, Vec3 var2, Vec3 var3, BlockPos var4, Item var5) {
      com.larpclient.rj.g var31 = null;
      BlockState var35 = null;
      boolean var37 = false;
      Vec3 var7 = this.X.player.getEyePosition();
      int var10000 = com.larpclient.loader.features.q2.f.p;
      double var8 = this.I(var1);
      int var6 = var10000;
      Vec3 var10 = var7.add(var2.normalize().scale(var8));
      BlockHitResult var11 = this.X.level.clip(new ClipContext(var7, var10, Block.OUTLINE, Fluid.NONE, this.X.player));
      Object var28 = var11;
      if (var6 == 0) {
         if (var11.getType() == Type.BLOCK) {
            BlockPos var12;
            BlockState var13;
            BlockHitResult var14;
            label164: {
               var14 = null;
               BlockState var15 = this.X.level.getBlockState(var11.getBlockPos());
               if (var15.is(BlockTags.RAILS)) {
                  BlockPos var29 = var11.getBlockPos();
                  if (var6 == 0) {
                     if (rj.w(var29, var2, var8) == null) {
                        return this.k("That rail is outside native reach");
                     }

                     var29 = var11.getBlockPos();
                  }

                  var12 = var29;
                  var13 = var15;
                  if (var6 == 0) {
                     break label164;
                  }
               }

               label151: {
                  var14 = rj.w(var11.getBlockPos(), var2, var8);
                  BlockHitResult var30 = var14;
                  if (var6 == 0) {
                     if (var14 == null) {
                        var31 = null;
                        break label151;
                     }

                     var30 = var14;
                  }

                  var31 = rj.Y(var30, var5, true);
               }

               g var16 = var31;
               g var32 = var16;
               if (var6 == 0) {
                  if (var16 == null) {
                     return this.k("A rail cannot be placed on that support");
                  }

                  var32 = var16;
               }

               var12 = var32.target();
               var13 = var16.state();
            }

            label166: {
               BlockPos var33 = var4;
               if (var6 == 0) {
                  if (var4 == null) {
                     break label166;
                  }

                  var33 = var12;
               }

               if (var6 != 0) {
                  return (com.larpclient.loader.features.q2.bo.u)var33;
               }

               if (!var33.equals(var4)) {
                  return this.k("Aim does not reach the planned rail");
               }
            }

            label133: {
               label132: {
                  BlockHitResult var34 = var14;
                  if (var6 == 0) {
                     if (var14 == null) {
                        break label132;
                     }

                     var35 = var13;
                     if (var6 != 0) {
                        break label133;
                     }

                     var34 = var13.getShape(this.X.level, var12).clip(var7, var10, var12);
                  }

                  if (var34 == null) {
                     return this.k("Aim at a top face so the cart lands on the new rail");
                  }
               }

               var35 = var13;
            }

            label123: {
               label168: {
                  net.minecraft.world.level.block.Block var18 = var35.getBlock();
                  net.minecraft.world.level.block.Block var36 = var18;
                  if (var6 == 0) {
                     if (!(var18 instanceof BaseRailBlock)) {
                        break label168;
                     }

                     var36 = var18;
                  }

                  BaseRailBlock var17 = (BaseRailBlock)var36;
                  var37 = ((RailShape)var13.getValue(var17.getShapeProperty())).isSlope();
                  if (var6 != 0) {
                     break label123;
                  }

                  if (var37) {
                     var37 = true;
                     break label123;
                  }
               }

               var37 = false;
            }

            boolean var25 = var37;
            Vec3 var26 = new Vec3(var12.getX() + 0.5, var12.getY() + 0.0625 + (var25 ? 0.5 : 0.0), var12.getZ() + 0.5);
            AABB var27 = EntityTypes.TNT_MINECART.getDimensions().makeBoundingBox(var26);
            var28 = this.X.level;
            if (var6 == 0) {
               if (this.X.level.getEntities((Entity)null, var27, var0 -> var0 instanceof AbstractMinecart).isEmpty()) {
                  Vec3 var19;
                  Vec3 var20;
                  label107: {
                     var19 = var7.subtract(0.0, 0.1, 0.0);
                     var20 = var19.add(var3.normalize().scale(var19.distanceTo(var26) + 2.0));
                     BlockHitResult var21 = this.X.level.clip(new ClipContext(var19, var20, Block.COLLIDER, Fluid.NONE, this.X.player));
                     BlockHitResult var39 = var21;
                     if (var6 == 0) {
                        if (var21.getType() == Type.MISS) {
                           break label107;
                        }

                        var39 = var21;
                     }

                     var20 = var39.getLocation();
                  }

                  ArrayList var22 = new ArrayList();
                  Iterator var23 = this.X.level.getEntities(this.X.player, new AABB(var19, var20).inflate(1.0), var0 -> {
                     int var1x = com.larpclient.loader.features.q2.f.p;
                     Entity var10000x = var0;
                     if (var1x == 0) {
                        if (!var0.canBeHitByProjectile()) {
                           return false;
                        }

                        var10000x = var0;
                     }

                     boolean var2x = var10000x.isSpectator();
                     return var1x != 0 ? var2x : !var2x;
                  }).iterator();

                  while (true) {
                     if (var23.hasNext()) {
                        var28 = (Entity)var23.next();
                        if (var6 != 0) {
                           break;
                        }

                        Object var24 = var28;
                        var22.add(var24.getBoundingBox());
                        if (var6 == 0) {
                           continue;
                        }
                     }

                     boolean var41 = b0.C(var19, var20, var27, var22);
                     if (var6 == 0) {
                        if (!var41) {
                           return this.k("The arrow would hit something before the cart");
                        }

                        var28 = this;
                        if (var6 != 0) {
                           break;
                        }

                        var41 = this.d(var19);
                     }

                     if (!var41) {
                        var28 = this;
                        if (var6 != 0) {
                           break;
                        }

                        if (!this.d(var26)) {
                           return new com.larpclient.loader.features.q2.bo.u(var12, var14, var5, var26);
                        }
                     }

                     var28 = this.k("Rain or water would put out the Flame arrow");
                     break;
                  }

                  return (com.larpclient.loader.features.q2.bo.u)var28;
               }

               var28 = this.k("A minecart already occupies that rail");
            }

            return (com.larpclient.loader.features.q2.bo.u)var28;
         }

         var28 = this.k("Aim at the top of a block within reach");
      }

      return (com.larpclient.loader.features.q2.bo.u)var28;
   }

   private boolean d(Vec3 var1) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      BlockPos var3 = BlockPos.containing(var1);
      int var2 = var10000;
      boolean var4 = this.X.level.isRainingAt(var3);
      if (var2 == 0) {
         if (!var4) {
            var4 = this.X.level.getFluidState(var3).is(FluidTags.WATER);
            if (var2 != 0) {
               return var4;
            }

            if (!var4) {
               return false;
            }
         }

         var4 = true;
      }

      return var4;
   }

   private boolean z(com.larpclient.loader.c.l var1) {
      this.v = null;
      int var10000 = com.larpclient.loader.features.q2.f.p;
      int var3 = this.s();
      int var2 = var10000;
      int var10 = (var1.running() ? 1 : 0);
      if (var2 == 0) {
         if (var10 != 0 && this.w != null) {
            if (var2 != 0) {
               return (var3 != 0);
            }

            if (var3 >= var1.charge()) {
               var10 = (v6.Q() ? 1 : 0);
               if (var2 != 0) {
                  return (var10 != 0);
               }

               label75:
               if (var10 == 0) {
                  label89:
                  if (this.w.target() != null) {
                     var10 = (var1.visible() ? 1 : 0);
                     if (var2 == 0) {
                        if (var10 == 0) {
                           break label89;
                        }

                        var10 = this.o(var1, this.w.target());
                     }

                     if (var2 != 0) {
                        return (var10 != 0);
                     }

                     if (var10 == 0) {
                        break label75;
                     }
                  }

                  Item var4 = p();
                  Item var11 = var4;
                  if (var2 == 0) {
                     if (var4 == null) {
                        return false;
                     }

                     var11 = Items.TNT_MINECART;
                  }

                  var10 = rj.g(var11, true);
                  if (var2 != 0) {
                     return (var10 != 0);
                  }

                  if (var10 != -1) {
                     Vec3 var5 = this.X.player.getLookAngle();
                     Vec3 var6 = a6.P(var5);
                     com.larpclient.loader.features.q2.bo.u var7 = this.T(var1, var5, var6, this.w.rail(), var4);
                     if (var7 == null) {
                        var1.report(var6.dot(var5) < Math.cos(Math.toRadians(0.5)) ? "Waiting for the aim to reach the server" : this.l);
                        return false;
                     }

                     double[] var8;
                     List var13;
                     Vec3 var10003;
                     label52: {
                        var8 = b0.S(b0.a(var3));
                        var10003 = this.w.aim();
                        bo var10005 = this;
                        if (var2 == 0) {
                           if (this.w.target() == null) {
                              var13 = List.of();
                              break label52;
                           }

                           var10005 = this;
                        }

                        var13 = List.of(var10005.w.target());
                     }

                     m var9 = this.d(var1, var7, var10003, var8, var13, var1.visible());
                     if (var2 == 0) {
                        if (var9 == null) {
                           var1.report(this.l);
                           return false;
                        }

                        this.v = var7;
                        this.z = var9;
                        this.S = var8;
                     }

                     return true;
                  }

                  return false;
               }
            }
         }

         var10 = 0;
      }

      return (var10 != 0);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void u(com.larpclient.loader.c.l var1) {
      int var21 = 0;
      com.larpclient.loader.features.q2.bo.u var23 = null;
      String var26 = null;
      com.larpclient.loader.features.q2.bo.u var3 = this.v;
      int var2 = com.larpclient.loader.features.q2.f.p;
      bo var10000 = this;
      if (var2 == 0) {
         this.v = null;
         if (var3 == null) {
            return;
         }

         var10000 = this;
      }

      Inventory var4;
      int var5;
      label203: {
         var4 = var10000.X.player.getInventory();
         var5 = var4.getSelectedSlot();
         com.larpclient.loader.features.q2.bo.u var20 = var3;
         if (var2 == 0) {
            if (var3.railHit() == null) {
               var21 = var5;
               break label203;
            }

            var20 = var3;
         }

         var21 = rj.g(var20.railItem(), true);
      }

      int var6 = var21;
      int var7 = rj.g(Items.TNT_MINECART, true);
      int var22 = var6;
      if (var2 == 0) {
         if (var6 == -1) {
            return;
         }

         var22 = var7;
      }

      if (var2 == 0) {
         if (var22 == -1) {
            return;
         }

         var22 = this.s();
      }

      int var8 = var22;
      boolean var12 = false /* VF: Semaphore variable */;

      label184: {
         label225: {
            label208: {
               try {
                  label214: {
                     var12 = true;
                     this.X.gameMode.releaseUsingItem(this.X.player);
                     var23 = var3;
                     label150:
                     if (var2 == 0) {
                        label157: {
                           if (var3.railHit() != null) {
                              var10000 = this;
                              if (var2 != 0) {
                                 break label157;
                              }

                              if (!this.Y(var6, var3.railHit())) {
                                 var10000 = this;
                                 break label157;
                              }
                           }

                           var23 = var3;
                           break label150;
                        }

                        var10000.P(var1, "Rail placement rejected; the arrow flew without a cart");
                        var12 = false;
                        break label184;
                     }

                     BlockHitResult var9 = rj.w(var23.rail(), this.X.player.getLookAngle(), this.I(var1));
                     if (var2 != 0) {
                        var12 = false;
                        return;
                     }

                     label177:
                     if (var9 != null) {
                        var10000 = this;
                        if (var2 == 0) {
                           if (!this.X.level.getBlockState(var3.rail()).is(BlockTags.RAILS)) {
                              break label177;
                           }

                           var10000 = this;
                        }

                        if (var2 == 0) {
                           if (var10000.Y(var7, var9)) {
                              var12 = false;
                              break label214;
                           }

                           var10000 = this;
                        }

                        var10000.P(var1, "Cart use rejected; the arrow flew without a cart");
                        var12 = false;
                        break label225;
                     }

                     this.P(var1, "Placed rail is off the look; the arrow flew without a cart");
                     var12 = false;
                     break label208;
                  }
               } finally {
                  if (var12) {
                     var4.setSelectedSlot(var5);
                  }
               }

               String var27;
               String var10001;
               Object[] var10002;
               Object[] var10003;
               byte var10004;
               label144: {
                  var4.setSelectedSlot(var5);
                  this.B = ((bo.w)null).D;
                  this.M = var3.rail();
                  this.K = var3.center();
                  this.c = this.X.level.getGameTime();
                  this.g = -1.0F;
                  var1.status("Released; waiting for detonation");
                  var26 = "AutoCart";
                  var10001 = "Released after {} draw ticks into a cart on {}{}; power {} to {}, expected {} HP{}, worst self {} HP";
                  var10002 = new Object[]{var8, var3.rail(), var3.railHit() == null ? " (existing rail)" : "", M(this.S[0]), null, null, null, null};
                  var10003 = var10002;
                  var10004 = 4;
                  var27 = M(this.S[2]);
                  if (var2 == 0) {
                     var10002[4] = var27;
                     var10002[5] = M(this.z.damage());
                     var10003 = var10002;
                     var10004 = 6;
                     if (this.z.target() == null) {
                        var27 = "";
                        break label144;
                     }

                     var27 = this.z.target().getName().getString();
                  }

                  var27 = " to " + var27;
               }

               var10003[var10004] = var27;
               var10002[7] = M(this.z.self());
               gw.C(var26, var10001, var10002);
               return;
            }

            var4.setSelectedSlot(var5);
            return;
         }

         var4.setSelectedSlot(var5);
         return;
      }

      var4.setSelectedSlot(var5);
   }

   private boolean Y(int var1, BlockHitResult var2) {
      int var3 = com.larpclient.loader.features.q2.f.p;
      int var10000 = var1;
      if (var3 == 0) {
         if (var1 >= 0) {
            this.X.player.getInventory().setSelectedSlot(var1);
         }

         var10000 = var1;
      }

      InteractionHand var4 = var10000 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
      boolean var5 = this.X.gameMode.useItemOn(this.X.player, var4, var2).consumesAction();
      boolean var6 = var5;
      if (var3 == 0) {
         if (var5) {
            ek.m(this.X.player, var4);
         }

         var6 = var5;
      }

      return var6;
   }

   private boolean p(com.larpclient.loader.c.l var1, long var2) {
      int var4 = com.larpclient.loader.features.q2.f.p;
      float var8;
      int var10000 = (var8 = this.g - 0.0F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      if (var4 == 0) {
         if (var10000 >= 0) {
            gw.C("AutoCart", "Cart on {} detonated {} ticks after release with server power {}", new Object[]{this.M, var2 - this.c, M(this.g)});
            this.done(var1, String.format(Locale.ROOT, "Detonated with power %.2f", this.g));
            return false;
         }

         long var9;
         var10000 = (var9 = var2 - this.c - 20L) == 0L ? 0 : (var9 < 0L ? -1 : 1);
      }

      if (var4 == 0) {
         if (var10000 > 0) {
            BlockPos var5 = this.M;
            boolean var7 = this.X.level.getEntities((Entity)null, new AABB(var5), var0 -> var0 instanceof MinecartTNT).isEmpty();
            if (var4 == 0) {
               var7 = !var7;
            }

            boolean var6 = var7;
            this.P(var1, (var6 ? "No detonation; the cart remains, so the arrow missed or was put out" : "No detonation observed within one second") + " at " + var5.toShortString());
            return false;
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private boolean o(com.larpclient.loader.c.l var1, LivingEntity var2) {
      int var3;
      LivingEntity var7;
      label132: {
         var3 = com.larpclient.loader.features.q2.f.p;
         var7 = var2;
         if (var3 == 0) {
            if (var2 == this.X.player) {
               return false;
            }

            var7 = var2;
         }

         boolean var6 = var7.isAlive();
         if (var3 != 0) {
            return var6;
         }

         if (var6) {
            boolean var13 = var2.isRemoved();
            if (var3 != 0) {
               return var13;
            }

            if (!var13) {
               boolean var14 = var2.isSpectator();
               if (var3 != 0) {
                  return var14;
               }

               if (!var14 && var2.level() == this.X.level) {
                  double var12;
                  int var15 = (var12 = this.X.player.distanceTo(var2) - var1.targetRange()) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
                  if (var3 != 0) {
                     return (var15 != 0);
                  }

                  if (var15 <= 0) {
                     var7 = this.X.player;
                     if (var3 != 0) {
                        break label132;
                     }

                     if (!this.X.player.isAlliedTo(var2)) {
                        var7 = var2;
                        break label132;
                     }
                  }
               }
            }
         }

         return false;
      }

      boolean var8 = var7 instanceof Player;
      if (var3 == 0) {
         if (var8) {
            Player var4 = (Player)var2;
            boolean var9 = var1.players();
            if (var3 == 0) {
               if (var9) {
                  boolean var16 = var4.getAbilities().invulnerable;
                  if (var3 != 0) {
                     return var16;
                  }

                  if (!var16) {
                     w0 var5 = (w0)rm.O(w0.class);
                     w0 var10 = var5;
                     if (var3 == 0) {
                        if (var5 == null) {
                           return true;
                        }

                        var10 = var5;
                     }

                     boolean var11 = var10.p(var4.getName().getString());
                     if (var3 != 0) {
                        return var11;
                     }

                     if (var11) {
                        return false;
                     }

                     return true;
                  }
               }

               var9 = false;
            }

            return var9;
         }

         var8 = var1.mobs();
      }

      if (var3 == 0) {
         if (!var8) {
            return false;
         }

         var8 = var2 instanceof Enemy;
      }

      return var3 != 0 ? var8 : var8;
   }

   private List<LivingEntity> m(com.larpclient.loader.c.l var1) {
      ArrayList var3 = new ArrayList();
      int var10000 = com.larpclient.loader.features.q2.f.p;
      Iterator var4 = this.X.level.entitiesForRendering().iterator();
      int var2 = var10000;

      while (true) {
         if (var4.hasNext()) {
            Entity var5 = (Entity)var4.next();
            if (var2 != 0) {
               break;
            }

            label49: {
               Entity var7 = var5;
               if (var2 == 0) {
                  if (!(var5 instanceof LivingEntity)) {
                     break label49;
                  }

                  var7 = var5;
               }

               LivingEntity var6 = (LivingEntity)var7;
               if (var2 == 0 && this.o(var1, var6)) {
                  var3.add(var6);
               }
            }

            if (var2 == 0) {
               continue;
            }
         }

         if (var2 != 0) {
            return var3;
         }

         var3.sort(Comparator.comparingDouble(this.X.player::distanceToSqr));
         break;
      }

      return var3.size() > 4 ? new ArrayList<>(var3.subList(0, 4)) : var3;
   }

   private int s() {
      LocalPlayer var2 = this.X.player;
      int var1 = com.larpclient.loader.features.q2.f.p;
      LocalPlayer var10000 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return -1;
         }

         var10000 = var2;
      }

      if (var1 == 0) {
         if (!var10000.isUsingItem()) {
            return -1;
         }

         var10000 = var2;
      }

      ItemStack var3 = var10000.getUseItem();
      ItemStack var4 = var3;
      if (var1 == 0) {
         if (!var3.is(Items.BOW)) {
            return -1;
         }

         var4 = var3;
      }

      byte var5 = (byte)(u(var4) ? 1 : 0);
      if (var1 != 0) {
         return var5;
      } else {
         return var5 != 0 ? var2.getTicksUsingItem() : -1;
      }
   }

   private static boolean u(ItemStack var0) {
      boolean var6 = false;
      int var10000 = com.larpclient.loader.features.q2.f.p;
      ItemEnchantments var2 = (ItemEnchantments)var0.get(DataComponents.ENCHANTMENTS);
      int var1 = var10000;
      ItemEnchantments var5 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var5 = var2;
      }

      Iterator var3 = var5.entrySet().iterator();

      while (true) {
         if (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            var6 = ((Holder)var4.getKey()).is(Enchantments.FLAME);
            if (var1 != 0) {
               break;
            }

            if (var1 != 0) {
               return var6;
            }

            if (var6) {
               return true;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var6 = false;
         break;
      }

      return var6;
   }

   private static Item p() {
      Item[] var1 = k;
      int var2 = var1.length;
      int var0 = com.larpclient.loader.features.q2.f.p;
      int var3 = 0;

      while (var3 < var2) {
         Item var4 = var1[var3];
         if (var0 == 0) {
            if (rj.g(var4, true) != -1) {
               return var4;
            }

            var3++;
         }

         if (var0 != 0) {
            break;
         }
      }

      return null;
   }

   private double I(com.larpclient.loader.c.l var1) {
      return Math.min(var1.range(), this.X.player.blockInteractionRange());
   }

   private static String M(double var0) {
      return String.format(Locale.ROOT, "%.2f", var0);
   }

   private <T> T k(String var1) {
      this.l = var1;
      return null;
   }

   private void R(com.larpclient.loader.c.l var1, String var2) {
      this.B = ((bo.w)null).O;
      this.w = null;
      this.v = null;
      var1.report(var2);
   }

   private void P(com.larpclient.loader.c.l var1, String var2) {
      gw.C("AutoCart", "{}", new Object[]{var2});
      this.done(var1, var2);
   }

   public void done(com.larpclient.loader.c.l var1, String var2) {
      this.o();
      var1.status(var2);
   }

   public void forget() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      bo var10000 = this;
      if (var1 == 0) {
         if (this.r != null) {
            q7.y(this.r);
         }

         var10000 = this;
      }

      var10000.o();
   }

   private void o() {
      this.B = ((bo.w)null).O;
      this.w = null;
      this.v = null;
      this.M = null;
      this.K = null;
      this.g = -1.0F;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum w {
      O(),
      A(),
      D();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public static class m { public m(Object... args) {} 
    public static <T> T rail(Object... args) { return null; }

    public static float[] aim(Object... args) { return null; }

    public static <T> T damage(Object... args) { return null; }

    public static <T> T self(Object... args) { return null; }

    public static boolean target(Object... args) { return false; }
}

   public static class u { public u(Object... args) {} 
    public static <T> T center(Object... args) { return null; }

    public static <T> T rail(Object... args) { return null; }

    public static boolean railHit(Object... args) { return false; }

    public static int railItem(Object... args) { return 0; }
}
}
