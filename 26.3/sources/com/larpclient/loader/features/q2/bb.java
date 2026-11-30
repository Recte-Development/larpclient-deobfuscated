package com.larpclient.loader.features.q2;

import com.larpclient.rm;
import com.larpclient.module.d;
import com.larpclient.module.v6;
import com.larpclient.module.w0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class bb {
   public static final int U = 3;
   public static final double t = 0.1;
   private LivingEntity x;
   private Integer r;
   private int L;
   private String g = "";
   private static  String[] a;
   private static  String[] b;

   public LivingEntity Z(bb.x var1, ToDoubleFunction<LivingEntity> var2) {
      bb var22 = null;
      LivingEntity var28 = null;
      ArrayList var30 = null;
      Object var32 = null;
      int var10000 = f.p;
      Minecraft var4 = Minecraft.getInstance();
      int var3 = var10000;
      bb var20 = this;
      if (var3 == 0) {
         this.g = "";
         label246:
         if (var4.player != null) {
            Minecraft var21 = var4;
            if (var3 == 0) {
               if (var4.level == null) {
                  break label246;
               }

               var21 = var4;
            }

            double var7;
            Object var9;
            double var5 = var21.player.getDeltaMovement().length() * 2.0;
            var7 = var1.searchRange() + Math.min(3.0, var5);
            var9 = null;
            label196:
            if (var1.focus() && this.r != null) {
               label255: {
                  label232: {
                     label275: {
                        Entity var11 = var4.level.getEntity(this.r);
                        label212:
                        if (var3 == 0) {
                           if (var11 instanceof LivingEntity var10) {
                              if (var3 != 0) {
                                 break label212;
                              }

                              if (var10.isAlive()) {
                                 var22 = this;
                                 if (var3 != 0) {
                                    break label255;
                                 }

                                 label224:
                                 if (this.Y(var10, var1)) {
                                    LivingEntity var23 = var10;
                                    if (var3 == 0) {
                                       if (!(M(var10) <= var7)) {
                                          break label224;
                                       }

                                       var23 = var10;
                                    }

                                    boolean var24 = q(var23, var1.fov());
                                    if (var3 == 0) {
                                       if (!var24) {
                                          break label224;
                                       }

                                       var24 = var1.ignoreWalls();
                                    }

                                    if (var3 == 0) {
                                       if (var24) {
                                          break label275;
                                       }

                                       var10000 = (int)var4.player;
                                       if (var3 != 0) {
                                          break label232;
                                       }

                                       var24 = var4.player.hasLineOfSight(var10);
                                    }

                                    if (var24) {
                                       break label275;
                                    }
                                 }
                              }
                           }

                           this.g = "focus lost";
                           this.r = null;
                        }

                        var22 = this;
                        break label255;
                     }

                     var10000 = (int)var10;
                  }

                  var9 = var10000;
                  if (var3 == 0) {
                     if (G(var10, var2) >= 0.0) {
                        this.L = 0;
                        this.x = (LivingEntity)var9;
                        return this.x;
                     }

                     this.L++;
                     if (var3 != 0) {
                        return this.x;
                     }
                  }

                  if (this.L < 3) {
                     this.x = (LivingEntity)var9;
                     return this.x;
                  }
                  break label196;
               }

               var22.L = 0;
            }

            ArrayList var14 = new ArrayList();
            Iterator var15 = var4.level.entitiesForRendering().iterator();

            label259: {
               while (true) {
                  if (var15.hasNext()) {
                     Entity var12 = (Entity)var15.next();
                     if (var3 != 0) {
                        break;
                     }

                     label262: {
                        Entity var26 = var12;
                        if (var3 == 0) {
                           if (!(var12 instanceof LivingEntity)) {
                              break label262;
                           }

                           var26 = var12;
                        }

                        LivingEntity var13;
                        label263: {
                           var13 = (LivingEntity)var26;
                           byte var27 = (byte)(this.Y(var13, var1) ? 1 : 0);
                           if (var3 == 0) {
                              if (var27 == 0) {
                                 break label262;
                              }

                              var28 = var13;
                              if (var3 != 0) {
                                 break label263;
                              }

                              double var34;
                              var27 = (byte)((var34 = M(var13) - var7) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1));
                           }

                           if (var27 > 0) {
                              break label262;
                           }

                           var28 = var13;
                        }

                        boolean var29 = q(var28, var1.fov());
                        if (var3 == 0) {
                           if (!var29) {
                              break label262;
                           }

                           var29 = var1.ignoreWalls();
                        }

                        if (var3 == 0 && (var29 || var3 == 0 && var4.player.hasLineOfSight(var13))) {
                           var14.add(var13);
                        }
                     }

                     if (var3 == 0) {
                        continue;
                     }
                  }

                  var30 = var14;
                  if (var3 == 0) {
                     if (var14.isEmpty()) {
                        this.O();
                        return null;
                     }

                     var30 = var14;
                  }

                  if (var3 != 0) {
                     break label259;
                  }

                  var30.sort(j(var1.sort()));
                  break;
               }

               if (!var1.focus()) {
                  this.x = (LivingEntity)var14.getFirst();
                  return this.x;
               }

               var30 = var14;
            }

            double[] var16 = new double[var30.size()];
            int var17 = 0;

            label142: {
               while (true) {
                  if (var17 < var16.length) {
                     var16[var17] = G((LivingEntity)var14.get(var17), var2);
                     if (var3 != 0) {
                        break;
                     }

                     var17++;
                     if (var3 == 0) {
                        continue;
                     }
                  }

                  if (var9 == null) {
                     var10000 = -1;
                     break label142;
                  }
                  break;
               }

               var10000 = var14.indexOf(var9);
            }

            LivingEntity var19;
            label131: {
               label265: {
                  var17 = J(var10000, var16, this.L);
                  var19 = (LivingEntity)var14.get(var17);
                  var32 = var9;
                  label129:
                  if (var3 == 0) {
                     if (var9 != null) {
                        var32 = var19;
                        if (var3 != 0) {
                           break label129;
                        }

                        if (var19 != var9) {
                           this.g = "focus out of reach, another target in reach";
                           if (var3 == 0) {
                              break label265;
                           }
                        }
                     }

                     var32 = var9;
                  }

                  if (var3 != 0) {
                     break label131;
                  }

                  label119:
                  if (var32 == null) {
                     bb var33 = this;
                     if (var3 == 0) {
                        if (!this.g.isEmpty()) {
                           break label119;
                        }

                        var33 = this;
                     }

                     var33.g = var16[var17] >= 0.0 ? "acquired in reach" : "acquired in tracking range";
                  }
               }

               var32 = var19;
            }

            if (var3 == 0) {
               if (var32 != var9) {
                  this.L = 0;
               }

               this.x = var19;
               this.r = this.x.getId();
               var32 = this.x;
            }

            return (LivingEntity)var32;
         }

         var20 = this;
      }

      var20.O();
      return null;
   }

   public static int J(int var0, double[] var1, int var2) {
      int var3 = f.p;
      int var10000 = var1.length;
      if (var3 == 0) {
         if (var10000 == 0) {
            return -1;
         }

         var10000 = var0;
      }

      if (var3 == 0) {
         if (var10000 >= 0) {
            double var10;
            var10000 = (var10 = var1[var0] - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (var3 == 0) {
               label74:
               if (var10000 < 0) {
                  var10000 = var2;
                  if (var3 == 0) {
                     if (var2 < 3) {
                        break label74;
                     }

                     var10000 = 0;
                  }

                  int var5 = var10000;

                  while (true) {
                     if (var5 < var1.length) {
                        var10000 = var5;
                        if (var3 != 0) {
                           break;
                        }

                        label104: {
                           if (var3 == 0) {
                              if (var5 == var0) {
                                 break label104;
                              }

                              double var11;
                              var10000 = (var11 = var1[var5] - 0.1) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
                           }

                           if (var3 != 0) {
                              return var10000;
                           }

                           if (var10000 >= 0) {
                              return var5;
                           }
                        }

                        var5++;
                        if (var3 == 0) {
                           continue;
                        }
                     }

                     var10000 = var0;
                     break;
                  }

                  return var10000;
               }

               var10000 = var0;
            }

            return var10000;
         }

         var10000 = 0;
      }

      int var4 = var10000;

      while (true) {
         if (var4 < var1.length) {
            double var12;
            var10000 = (var12 = var1[var4] - 0.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            if (var3 != 0) {
               break;
            }

            if (var3 != 0) {
               return var10000;
            }

            if (var10000 >= 0) {
               return var4;
            }

            var4++;
            if (var3 == 0) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return var10000;
   }

   private static double G(LivingEntity var0, ToDoubleFunction<LivingEntity> var1) {
      return var1.applyAsDouble(var0) - d.J(Minecraft.getInstance().player, var0.getBoundingBox());
   }

   public String v() {
      return this.g;
   }

   public boolean Y(LivingEntity var1, bb.x var2) {
      bb.x var13 = null;
      boolean var14 = false;
      int var10000 = f.p;
      Minecraft var4 = Minecraft.getInstance();
      int var3 = var10000;
      LivingEntity var6 = var1;
      if (var3 == 0) {
         if (var1 == var4.player) {
            return false;
         }

         var6 = var1;
      }

      int var7 = (var6.isAlive() ? 1 : 0);
      if (var3 == 0) {
         if (var7 != 0) {
            float var15;
            var7 = (var15 = var1.getHealth() - 0.0F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
            if (var3 != 0) {
               return (var7 != 0);
            }

            label133:
            if (var7 > 0) {
               LivingEntity var8 = var1;
               if (var3 == 0) {
                  if (var1.isRemoved()) {
                     break label133;
                  }

                  var8 = var1;
               }

               if (var3 == 0) {
                  if (var8 == var4.player.getControlledVehicle()) {
                     return false;
                  }

                  var8 = var1;
               }

               if (var3 == 0) {
                  if (var8 instanceof Player) {
                     Player var5 = (Player)var1;
                     Player var11 = var5;
                     if (var3 == 0) {
                        if (var5.isSpectator()) {
                           return false;
                        }

                        var11 = var5;
                     }

                     label146: {
                        boolean var12 = x(var11);
                        if (var3 == 0) {
                           if (var12) {
                              return false;
                           }

                           var13 = var2;
                           if (var3 != 0) {
                              break label146;
                           }

                           var12 = var2.players();
                        }

                        if (!var12) {
                           return false;
                        }

                        var13 = var2;
                     }

                     label93: {
                        if (var3 == 0) {
                           if (!var13.invisibles()) {
                              var14 = var5.isInvisible();
                              if (var3 != 0) {
                                 break label93;
                              }

                              if (var14) {
                                 return false;
                              }
                           }

                           var13 = var2;
                        }

                        var14 = var13.naked();
                     }

                     if (var3 == 0) {
                        if (!var14) {
                           boolean var17 = j(var5);
                           if (var3 != 0) {
                              return var17;
                           }

                           if (var17) {
                              return false;
                           }
                        }

                        var14 = true;
                     }

                     return var14;
                  }

                  var8 = var1;
               }

               if (var3 == 0) {
                  if (var8 instanceof Animal) {
                     return var2.animals();
                  }

                  var8 = var1;
               }

               boolean var9 = var8 instanceof Mob;
               if (var3 == 0) {
                  label114:
                  if (var9) {
                     var9 = var1 instanceof ArmorStand;
                     if (var3 == 0) {
                        if (var9) {
                           break label114;
                        }

                        var9 = var2.mobs();
                     }

                     return var9;
                  }

                  var9 = false;
               }

               return var9;
            }
         }

         var7 = 0;
      }

      return (var7 != 0);
   }

   private static boolean x(Player var0) {
      int var10000 = f.p;
      w0 var2 = (w0)rm.O(w0.class);
      int var1 = var10000;
      w0 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.p(var0.getName().getString());
      return var1 != 0 ? var4 : var4;
   }

   private static boolean j(Player var0) {
      EquipmentSlot[] var2 = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
      int var3 = var2.length;
      int var4 = 0;
      int var1 = f.p;

      boolean var10000;
      while (true) {
         if (var4 < var3) {
            EquipmentSlot var5 = var2[var4];
            if (var1 == 0) {
               var10000 = var0.getItemBySlot(var5).isEmpty();
               if (var1 != 0) {
                  break;
               }

               if (!var10000) {
                  return false;
               }

               var4++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var10000 = true;
         break;
      }

      return var10000;
   }

   private static double M(LivingEntity var0) {
      return d.g(var0).subtract(Minecraft.getInstance().player.getEyePosition()).length();
   }

   private static double F(LivingEntity var0) {
      LocalPlayer var1 = Minecraft.getInstance().player;
      Vec3 var2 = var1.getEyePosition();
      Vec3 var3 = v6.p();
      Vec3 var4 = d.g(var0).subtract(var2).normalize();
      return Math.acos(Mth.clamp(var3.dot(var4), -1.0, 1.0)) * (180.0 / Math.PI);
   }

   private static boolean q(LivingEntity var0, double var1) {
      int var3 = f.p;
      double var4;
      int var10000 = (var4 = var1 - 360.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
      if (var3 == 0) {
         if (var10000 < 0) {
            double var5;
            var10000 = (var5 = F(var0) - Math.max(0.0, var1) * 0.5) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
            if (var3 != 0) {
               return (var10000 != 0);
            }

            if (var10000 > 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private static Comparator<LivingEntity> j(String var0) {
      Comparator var3;
      int var6;
      var6 = f.p;
      LocalPlayer var2 = Minecraft.getInstance().player;
      var3 = Comparator.comparingDouble(var2::distanceToSqr);
      int var1 = var6;
      String var4 = var0;
      byte var5 = -1;
      var6 = var4.hashCode();
      label42:
      if (var1 == 0) {
         switch (var6) {
            case -2137395588:
               var6 = (var4.equals("Health") ? 1 : 0);
               if (var1 != 0) {
                  break label42;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 0;
               if (var1 == 0) {
                  break;
               }
            case 69805:
               var6 = (var4.equals("FOV") ? 1 : 0);
               if (var1 != 0) {
                  break label42;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 1;
               if (var1 == 0) {
                  break;
               }
            case 63533343:
               var6 = (var4.equals("Armor") ? 1 : 0);
               if (var1 != 0) {
                  break label42;
               }

               if (var6 != 0) {
                  var5 = 2;
               }
         }

         var6 = var5;
      }
      return switch (var6) {
         case 0 -> Comparator.<LivingEntity>comparingDouble(var0x -> var0x.getHealth() + var0x.getAbsorptionAmount()).thenComparing(var3);
         case 1 -> Comparator.comparingDouble(bb::F).thenComparing(var3);
         case 2 -> Comparator.comparingDouble(LivingEntity::getArmorValue).thenComparingDouble(var0x -> var0x.getHealth() + var0x.getAbsorptionAmount());
         default -> var3;
      };
   }

   public LivingEntity H() {
      return this.x;
   }

   public void O() {
      this.x = null;
      this.r = null;
      this.L = 0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record x(
      double searchRange,
      boolean players,
      boolean mobs,
      boolean animals,
      boolean invisibles,
      boolean naked,
      boolean focus,
      boolean ignoreWalls,
      String sort,
      double fov
   ) {
   }
}
