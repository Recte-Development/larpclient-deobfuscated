package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.loader.pw;
import com.larpclient.loader.features.q8.mf.a;
import com.larpclient.loader.pw.t;
import com.larpclient.module.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gizmos.GizmoProperties;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class mf implements pw {
   public static  pw q;
   private static final int R = 200;
   private static final double n = 0.08;
   private static final double V = 0.2;
   private static  String[] a;
   private static  String[] b;

   public static mf.u J(Item var0) {
      int var1 = __$h.e;
      Item var10000 = var0;
      if (var1 == 0) {
         if (var0 == Items.SNOWBALL) {
            return new mf.u(1.5, 0.0F, com.larpclient.loader.features.q8.m9.e.j);
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == Items.EGG) {
            return new mf.u(1.5, 0.0F, com.larpclient.loader.features.q8.m9.e.j);
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == Items.BLUE_EGG) {
            return new mf.u(1.5, 0.0F, com.larpclient.loader.features.q8.m9.e.j);
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == Items.BROWN_EGG) {
            return new mf.u(1.5, 0.0F, com.larpclient.loader.features.q8.m9.e.j);
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == Items.ENDER_PEARL) {
            return new mf.u(1.5, 0.0F, com.larpclient.loader.features.q8.m9.e.j);
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == Items.SPLASH_POTION) {
            return new mf.u(0.5, -20.0F, com.larpclient.loader.features.q8.m9.e.T);
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == Items.LINGERING_POTION) {
            return new mf.u(0.5, -20.0F, com.larpclient.loader.features.q8.m9.e.T);
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 == Items.EXPERIENCE_BOTTLE) {
            return new mf.u(0.7, -20.0F, com.larpclient.loader.features.q8.m9.e.N);
         }

         var10000 = var0;
      }

      return var10000 == Items.WIND_CHARGE ? new mf.u(1.5, 0.0F, com.larpclient.loader.features.q8.m9.e.S) : null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static mf.f Z(LocalPlayer var0, float var1) {
      LocalPlayer var16 = null;
      ItemStack var17 = null;
      float var3 = var0.getViewYRot(var1);
      int var10000 = __$h.e;
      float var4 = var0.getViewXRot(var1);
      Vec3 var5 = z(var0, var1);
      int var2 = var10000;
      Vec3 var6 = var0.getKnownMovement();
      InteractionHand[] var7 = InteractionHand.values();
      int var8 = var7.length;
      int var9 = 0;

      InteractionHand var10;
      while (true) {
         if (var9 < var8) {
            var10 = var7[var9];
            ItemStack var11 = var0.getItemInHand(var10);
            var16 = var0;
            if (var2 != 0) {
               break;
            }

            label144: {
               int var12;
               Item var10001;
               label121: {
                  label145: {
                     var12 = var2 == 0 ? (var0.isUsingItem() ? (var0.getUsedItemHand() == var10 ? 1 : 0) : 0) : (var0.getUsedItemHand() == var10 ? 1 : 0);
                     var17 = var11;
                     if (var2 == 0) {
                        if (var11.is(Items.BOW)) {
                           var10000 = var12;
                           if (var2 != 0) {
                              break label145;
                           }

                           if (var12 != 0) {
                              float var13 = BowItem.getPowerForTime(var0.getTicksUsingItem());
                              if (var13 >= 0.1F) {
                                 return c(var5, var0, com.larpclient.loader.features.q8.m9.e.v, m9.n(var3, var4, 0.0F, var13 * 3.0, var6, var0.onGround()));
                              }

                              if (var2 == 0) {
                                 break label144;
                              }

                              var17 = var11;
                           } else {
                              var17 = var11;
                           }
                        } else {
                           var17 = var11;
                        }
                     }

                     var10001 = Items.CROSSBOW;
                     if (var2 != 0) {
                        break label121;
                     }

                     var10000 = (var17.is(Items.CROSSBOW) ? 1 : 0);
                  }

                  if (var10000 != 0) {
                     var17 = var11;
                     if (var2 == 0) {
                        if (CrossbowItem.isCharged(var11)) {
                           ChargedProjectiles var15 = (ChargedProjectiles)var11.get(DataComponents.CHARGED_PROJECTILES);
                           if (var2 == 0 ? var15 == null || !var15.contains(Items.FIREWORK_ROCKET) : !var15.contains(Items.FIREWORK_ROCKET)) {
                              return c(var5, var0, com.larpclient.loader.features.q8.m9.e.v, m9.n(var3, var4, 0.0F, 3.15, null, true));
                           }

                           if (var2 == 0) {
                              break label144;
                           }

                           var17 = var11;
                           var10001 = Items.TRIDENT;
                        } else {
                           var17 = var11;
                           var10001 = Items.TRIDENT;
                        }
                     } else {
                        var10001 = Items.TRIDENT;
                     }
                  } else {
                     var17 = var11;
                     var10001 = Items.TRIDENT;
                  }
               }

               var10000 = (var17.is(var10001) ? 1 : 0);
               if (var2 == 0) {
                  if (var10000 == 0) {
                     break label144;
                  }

                  var10000 = var12;
               }

               if (var2 == 0) {
                  if (var10000 == 0) {
                     break label144;
                  }

                  float var20;
                  var10000 = (var20 = EnchantmentHelper.getTridentSpinAttackStrength(var11, var0) - 0.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
               }

               if (var10000 <= 0) {
                  return c(var5, var0, com.larpclient.loader.features.q8.m9.e.k, m9.n(var3, var4, 0.0F, 2.5, var6, var0.onGround()));
               }
            }

            var9++;
            if (var2 == 0) {
               continue;
            }

            var7 = InteractionHand.values();
            var8 = var7.length;
            var9 = 0;
         } else {
            var7 = InteractionHand.values();
            var8 = var7.length;
            var9 = 0;
         }

         if (var9 >= var8) {
            return null;
         }

         var10 = var7[var9];
         var16 = var0;
         break;
      }

      while (true) {
         mf.u var14 = J(var16.getItemInHand(var10).getItem());
         if (var2 == 0) {
            if (var14 != null) {
               return c(var5, var0, var14.kind(), m9.n(var3, var4, var14.pitchOffset(), var14.power(), var6, var0.onGround()));
            }

            var9++;
         }

         if (var2 != 0 || var9 >= var8) {
            return null;
         }

         var10 = var7[var9];
         var16 = var0;
      }
   }

   private static mf.f c(Vec3 var0, LocalPlayer var1, com.larpclient.loader.features.q8.m9.e var2, Vec3 var3) {
      return new mf.f(var0.add(0.0, var1.getEyeHeight() - var2.y, 0.0), var3, var2);
   }

   private static m9$b V(Level var0, LocalPlayer var1) {
      return new a(var0, var1);
   }

   private static com.larpclient.loader.features.q8.mf.n j(Level var0, LocalPlayer var1, List<Vec3> var2) {
      java.util.Optional<net.minecraft.world.phys.Vec3> var24 = null;
      int var3 = __$h.e;
      if (var2.size() < 2) {
         return null;
      }

      AABB var4 = new AABB((Vec3)var2.getFirst(), (Vec3)var2.getFirst());

      for (Vec3 var6 : var2) {
         var4 = var4.minmax(new AABB(var6, var6));
         if (var3 != 0) {
            break;
         }
      }

      List var19 = var0.getEntities(var1, var4.inflate(1.0), var0x -> {
         int var1x = __$h.e;
         Entity var10000x = var0x;
         if (var1x == 0) {
            if (!var0x.isPickable()) {
               return false;
            }

            var10000x = var0x;
         }

         if (var1x == 0) {
            if (var10000x.isSpectator()) {
               return false;
            }

            var10000x = var0x;
         }

         boolean var2x = var10000x.isAlive();
         return var1x != 0 ? var2x : var2x;
      });
      byte var10000 = (byte)(var19.isEmpty() ? 1 : 0);
      if (var3 == 0) {
         if (var10000 != 0) {
            return null;
         }

         var10000 = 0;
      }

      for (int var20 = var10000; var20 + 1 < var2.size(); var20++) {
         Vec3 var7 = (Vec3)var2.get(var20);
         Vec3 var21 = (Vec3)var2.get(var20 + 1);

         Entity var11;
         Vec3 var14;
         label78:
         while (true) {
            Vec3 var8 = var21;
            double var9 = m9.o(var20 + 1);
            if (var3 != 0) {
               return null;
            }

            var11 = null;
            double var12 = Double.POSITIVE_INFINITY;
            var14 = null;
            Iterator var15 = var19.iterator();

            while (true) {
               if (!var15.hasNext()) {
                  break label78;
               }

               Entity var16 = (Entity)var15.next();
               var21 = var16.getBoundingBox();
               if (var3 != 0) {
                  break;
               }

               label73: {
                  AABB var17 = var21.inflate(var9);
                  AABB var23 = var17;
                  if (var3 == 0) {
                     if (var17.contains(var7)) {
                        var24 = Optional.of(var7);
                        break label73;
                     }

                     var23 = var17;
                  }

                  var24 = var23.clip(var7, var8);
               }

               label67: {
                  Optional var18;
                  Vec3 var10001;
                  label97: {
                     var18 = var24;
                     byte var25 = (byte)(var18.isPresent() ? 1 : 0);
                     if (var3 == 0) {
                        if (var25 == 0) {
                           break label67;
                        }

                        var21 = var7;
                        var10001 = (Vec3)var18.get();
                        if (var3 != 0) {
                           break label97;
                        }

                        double var27;
                        var25 = (byte)((var27 = var7.distanceToSqr(var10001) - var12) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1));
                     }

                     if (var25 >= 0) {
                        break label67;
                     }

                     var11 = var16;
                     var21 = var7;
                     var10001 = (Vec3)var18.get();
                  }

                  var12 = var21.distanceToSqr(var10001);
                  var14 = (Vec3)var18.get();
               }

               if (var3 != 0) {
                  break label78;
               }
            }
         }

         if (var11 != null) {
            return new com.larpclient.loader.features.q8.mf.n(var11, var14, var20);
         }
         break;
      }

      return null;
   }

   public void draw(t var1) {

      net.minecraft.world.phys.AABB var23 = null;
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      float var4 = var3.getDeltaTracker().getGameTimeDeltaPartialTick(false);

      try {
         LocalPlayer var5 = var3.player;
         mf.f var6 = Z(var5, var4);
         mf.f var18 = var6;
         if (var2 == 0) {
            if (var6 == null) {
               return;
            }

            var18 = var6;
         }

         ArrayList var8;
         boolean var9;
         com.larpclient.loader.features.q8.mf.n var10;
         label99: {
            com.larpclient.loader.features.q8.m9.r var7 = m9.R(var18.start(), var6.velocity(), var6.kind(), V(var3.level, var5), 200);
            var8 = new ArrayList(var7.points());
            var9 = var7.landed();
            var10 = var1.entities().getValue() ? j(var3.level, var5, var8) : null;
            if (var2 == 0) {
               if (var10 == null) {
                  break label99;
               }

               var8 = new ArrayList(var8.subList(0, var10.segment() + 1));
               var8.add(var10.at());
            }

            var9 = true;
         }

         Object var19 = var8;
         if (var2 == 0) {
            if (var8.size() < 2) {
               return;
            }

            var19 = var1.walls().getValue();
         }

         boolean var11;
         GizmoStyle var25;
         label109: {
            int var13;
            float var14;
            label91: {
               label110: {
                  var11 = (Boolean)var19;
                  int var12 = gb.b((Integer)var1.lineColor().getValue(), (Double)var1.lineOpacity().getValue());
                  var13 = gb.b((Integer)var1.boxColor().getValue(), (Double)var1.boxOpacity().getValue());
                  var14 = ((Double)var1.lineWidth().getValue()).floatValue();
                  i var20 = var1.render();
                  String var10001 = a(32702, -14394);
                  if (var2 == 0) {
                     if (!var20.b(var10001)) {
                        int var15 = 0;

                        while (var15 + 1 < var8.size()) {
                           var19 = var8;
                           if (var2 != 0) {
                              break label110;
                           }

                           a(Gizmos.line((Vec3)var8.get(var15), (Vec3)var8.get(var15 + 1), var12, var14), var11);
                           var15++;
                           if (var2 != 0) {
                              break;
                           }
                        }
                     }

                     var20 = var1.render();
                     var10001 = a(32701, 899);
                  }

                  byte var22 = (byte)(var20.b(var10001) ? 1 : 0);
                  if (var2 == 0) {
                     if (var22 != 0) {
                        break label91;
                     }

                     var22 = 2;
                  }

                  byte var17 = var22;

                  while (var17 < var8.size() - 1) {
                     var23 = y((Vec3)var8.get(var17), 0.08);
                     var25 = GizmoStyle.stroke(var13, 1.0F);
                     if (var2 != 0) {
                        break label109;
                     }

                     a(Gizmos.cuboid(var23, var25), var11);
                     var17 += 2;
                     if (var2 != 0) {
                        break;
                     }
                  }

                  if (!var9) {
                     break label91;
                  }

                  var19 = var8.getLast();
               }

               a(Gizmos.cuboid(y((Vec3)var19, 0.2), GizmoStyle.stroke(var13, 1.5F)), var11);
            }

            com.larpclient.loader.features.q8.mf.n var24 = var10;
            if (var2 == 0) {
               if (var10 == null) {
                  return;
               }

               var24 = var10;
            }

            var23 = U(var24.entity(), var4);
            var25 = GizmoStyle.stroke(var13, var14);
         }

         a(Gizmos.cuboid(var23, var25), var11);
      } catch (RuntimeException var16) {
         gw.f(a(32700, 2393), a(32703, 14039), var16);
      }
   }

   private static AABB y(Vec3 var0, double var1) {
      return new AABB(var0.x - var1, var0.y - var1, var0.z - var1, var0.x + var1, var0.y + var1, var0.z + var1);
   }

   private static void a(GizmoProperties var0, boolean var1) {
      if (var1) {
         var0.setAlwaysOnTop();
      }
   }

   private static Vec3 z(Entity var0, float var1) {
      return new Vec3(Mth.lerp(var1, var0.xOld, var0.getX()), Mth.lerp(var1, var0.yOld, var0.getY()), Mth.lerp(var1, var0.zOld, var0.getZ()));
   }

   private static AABB U(Entity var0, float var1) {
      return var0.getBoundingBox().move(z(var0, var1).subtract(var0.position())).inflate(0.025);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record f(Vec3 start, Vec3 velocity, com.larpclient.loader.features.q8.m9.e kind) {
   }

   public record u(double power, float pitchOffset, com.larpclient.loader.features.q8.m9.e kind) {
   }

   public static class a { public a(Object... args) {} }

   public static class n { public n(Object... args) {} 
    public static java.util.ArrayList segment(Object... args) { return null; }

    public static <T> T at(Object... args) { return null; }

    public static net.minecraft.world.phys.AABB entity(Object... args) { return null; }
}
}
