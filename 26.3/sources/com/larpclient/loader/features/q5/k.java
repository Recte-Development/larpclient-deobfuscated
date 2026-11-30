package com.larpclient.loader.features.q5;

import com.larpclient.pk;
import com.larpclient.loader.uu;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class k implements uu {
   private double T;
   private String a = "";
   private boolean v;
   private int F;
   private boolean A;
   private String p = "";
   private int e;
   private int H;
   private static  String[] b;
   private static  String[] c;

   public void enable(String var1) {
      this.disable();
      this.p = var1;
   }

   public void disable() {
      this.v();
      this.p = "";
      this.e = 0;
      this.H = 0;
   }

   private void v() {
      this.T = 0.0;
      this.a = "";
      this.F = 0;
      this.A = false;
      this.v = false;
   }

   public void corrected() {
      this.e = 20;
      this.H = 0;
   }

   public boolean recovering() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      int var10000 = this.e;
      if (!var1) {
         var10000 = this.e > 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public int collisionEntities() {
      return this.H;
   }

   public void tick(com.larpclient.loader.uu.n var1) {
      double var32 = 0;
      k var25 = null;
      String var27 = null;
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      this.H = 0;
      boolean var2 = (var10000 != 0);
      var10000 = this.e;
      if (!var2) {
         var10000 = this.e > 0 ? 1 : 0;
      }

      int var3 = var10000;
      if (var3 != 0) {
         this.e--;
      }

      Minecraft var4 = Minecraft.getInstance();
      Minecraft var21 = var4;
      if (!var2) {
         if (var4.player == null) {
            return;
         }

         var21 = var4;
      }

      if (var21.level != null) {
         String var5 = var1.mode();
         int var22 = (this.p.equals(var5) ? 1 : 0);
         if (!var2) {
            if ((var22 == 0)) {
               this.v();
               this.p = var5;
            }

            var22 = (var1.moving() ? 1 : 0);
         }

         if ((var22 == 0)) {
            this.v();
         } else {
            Vec3 var6 = pk.p();
            byte var7 = (byte)(var4.player.onGround() ? 1 : 0);
            var22 = (var5.equals("Entity Collision") ? 1 : 0);
            if (!var2) {
               if (var22 != 0) {
                  if (var3 == 0) {
                     this.s(var1, var4, var6);
                  }

                  return;
               }

               double var35;
               var22 = (var35 = var6.lengthSqr() - 0.0) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
            }

            label299: {
               if (!var2) {
                  if (var22 == 0) {
                     break label299;
                  }

                  var22 = (var1.onlyOnGround() ? 1 : 0);
               }

               label248:
               if (!var2) {
                  if (var22 != 0) {
                     var22 = var7;
                     if (var2) {
                        break label248;
                     }

                     if (var7 == 0) {
                        break label299;
                     }
                  }

                  var22 = (this.a.equals(var5) ? 1 : 0);
               }

               if (!var2) {
                  if (var22 == 0) {
                     this.T = 0.0;
                     this.a = var5;
                  }

                  var22 = var4.player.hurtTime;
               }

               if (!var2) {
                  var22 = var22 > 0 ? 1 : 0;
               }

               int var10001;
               label232: {
                  label271: {
                     label272: {
                        label229: {
                           int var8 = var22;
                           if (!var2) {
                              label225:
                              if (var1.damageBoost()) {
                                 var22 = var8;
                                 if (!var2) {
                                    if (var8 == 0) {
                                       break label225;
                                    }

                                    var25 = this;
                                    if (var2) {
                                       break label229;
                                    }

                                    var22 = (this.A ? 1 : 0);
                                 }

                                 if (var22 == 0) {
                                    this.F = 10;
                                 }
                              }

                              var25 = this;
                              var10001 = var8;
                              if (var2) {
                                 break label272;
                              }

                              this.A = (var8 != 0);
                           }

                           var25 = this;
                        }

                        if (!var1.damageBoost()) {
                           break label271;
                        }

                        var10001 = this.F--;
                     }

                     if (var2) {
                        break label232;
                     }

                     if (var10001 > 0) {
                        var10001 = 1;
                        break label232;
                     }
                  }

                  var10001 = 0;
               }

               label276: {
                  var25.v = (var10001 != 0);
                  var22 = this.F;
                  if (!var2) {
                     if (this.F < 0) {
                        this.F = 0;
                     }

                     var27 = var5;
                     if (var2) {
                        break label276;
                     }

                     var22 = (var5.equals("Vanilla") ? 1 : 0);
                  }

                  if (var22 != 0 && var7 == 0) {
                     return;
                  }

                  var27 = var5;
               }

               String var11 = var27;
               byte var12 = -1;
               var22 = var11.hashCode();
               label198:
               if (!var2) {
                  switch (var22) {
                     case 2038951:
                        var22 = (var11.equals("BHop") ? 1 : 0);
                        if (var2) {
                           break label198;
                        }

                        if (var22 == 0) {
                           break;
                        }

                        var12 = 0;
                        if (!var2) {
                           break;
                        }
                     case -1808126673:
                        var22 = (var11.equals("Strafe") ? 1 : 0);
                        if (var2) {
                           break label198;
                        }

                        if (var22 == 0) {
                           break;
                        }

                        var12 = 1;
                        if (!var2) {
                           break;
                        }
                     case -2013023115:
                        var22 = (var11.equals("LowHop") ? 1 : 0);
                        if (var2) {
                           break label198;
                        }

                        if (var22 != 0) {
                           var12 = 2;
                        }
                  }

                  var22 = var12;
               }
               double var9 = switch (var22) {
                  case 0 -> 0.26;
                  case 1 -> 0.28;
                  case 2 -> 0.22;
                  default -> 0.13;
               };
               double var30 = var9;
               double var34 = var1.multiplier();
               if (!var2) {
                  var30 = var9 * var34;
                  var34 = this.v ? 1.15 : 1.0;
               }

               Vec3 var13;
               Vec3 var14;
               Vec3 var15;
               label175: {
                  label174: {
                     double var18 = var30 * var34;
                     this.T = var1.smoothAccel() ? this.T + (var18 - this.T) * 0.3 : var18;
                     var13 = var4.player.getDeltaMovement();
                     var14 = var6.scale(this.T);
                     var15 = new Vec3(var13.x, 0.0, var13.z);
                     byte var31 = (byte)(var5.equals("Strafe") ? 1 : 0);
                     if (!var2) {
                        if (var31 == 0) {
                           break label174;
                        }

                        var31 = var7;
                     }

                     if (var31 == 0) {
                        var32 = 0.04 * var1.strafeStrength();
                        break label175;
                     }
                  }

                  var32 = 0.08;
               }

               double var16 = var32 * w(var1.multiplier());
               var15 = pk.t(var15, var14, var16);
               var4.player.setDeltaMovement(var15.x, var13.y, var15.z);
               byte var33 = var7;
               if (!var2) {
                  if (var7 == 0) {
                     return;
                  }

                  var33 = (byte)(var1.autoJump() ? 1 : 0);
               }

               if (!var2) {
                  if (var33 == 0) {
                     return;
                  }

                  var33 = (byte)(var5.equals("Vanilla") ? 1 : 0);
               }

               if (!var2) {
                  if (var33 != 0) {
                     return;
                  }

                  double var36;
                  var33 = (byte)((var36 = var13.y - 0.0) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1));
               }

               if (!var2) {
                  if (var33 > 0) {
                     return;
                  }

                  var33 = (byte)(var5.equals("LowHop") ? 1 : 0);
               }

               if (var33 != 0) {
                  var4.player.setDeltaMovement(var15.x, 0.32, var15.z);
                  if (!var2) {
                     return;
                  }
               }

               var4.player.jumpFromGround();
               return;
            }

            this.T = 0.0;
         }
      }
   }

   public static double w(double var0) {
      return Math.max(1.0, var0 - 4.0);
   }

   private void s(com.larpclient.loader.uu.n var1, Minecraft var2, Vec3 var3) {
      boolean var4;
      LocalPlayer var5;
      LocalPlayer var11;
      label87: {
         label88: {
            label89: {
               label90: {
                  label91: {
                     var5 = var2.player;
                     var4 = com.larpclient.loader.features.q5.e.d;
                     double var13;
                     int var10000 = (var13 = var3.lengthSqr() - 0.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
                     if (!var4) {
                        if ((var10000 == 0)) {
                           return;
                        }

                        var11 = var5;
                        if (var4) {
                           break label91;
                        }

                        var10000 = (var5.isPassenger() ? 1 : 0);
                     }

                     if (var10000 != 0) {
                        return;
                     }

                     var11 = var5;
                     if (var4) {
                        break label90;
                     }
                  }

                  if (var11.isSpectator()) {
                     return;
                  }

                  var11 = var5;
                  if (var4) {
                     break label89;
                  }
               }

               if (var11.getAbilities().flying) {
                  return;
               }

               var11 = var5;
               if (var4) {
                  break label88;
               }
            }

            if (var11.isFallFlying()) {
               return;
            }

            var11 = var5;
            if (var4) {
               break label87;
            }
         }

         if (var11.isCrouching()) {
            return;
         }

         var11 = var5;
      }

      if (!var4) {
         if (var11.hurtTime > 0) {
            return;
         }

         var11 = var5;
      }

      AABB var6 = var11.getBoundingBox().inflate(0.19);
      Iterator var7 = var2.level.getEntities(var5, var6, var0 -> {
         boolean var1x = com.larpclient.loader.features.q5.e.d;
         Entity var10000x = var0;
         if (!var1x) {
            if (!(var0 instanceof LivingEntity)) {
               return false;
            }

            var10000x = var0;
         }

         label54: {
            label55: {
               label56: {
                  if (!var1x) {
                     if (var10000x instanceof ArmorStand) {
                        return false;
                     }

                     var10000x = var0;
                     if (var1x) {
                        break label56;
                     }
                  }

                  if (!var10000x.isAlive()) {
                     return false;
                  }

                  var10000x = var0;
                  if (var1x) {
                     break label55;
                  }
               }

               if (var10000x.isSpectator()) {
                  return false;
               }

               var10000x = var0;
               if (var1x) {
                  break label54;
               }
            }

            if (var10000x.isPassenger()) {
               return false;
            }

            var10000x = var0;
         }

         boolean var2x = var10000x.isPushable();
         return var1x ? var2x : var2x;
      }).iterator();

      while (true) {
         if (var7.hasNext()) {
            Entity var8 = (Entity)var7.next();
            if (var4) {
               break;
            }

            int var12 = (EntitySelector.pushableBy(var8).test(var5) ? 1 : 0);
            if (!var4) {
               if (var12 == 0) {
                  continue;
               }

               var12 = ++this.H;
            }

            if (var12 < var1.collisionLimit() && !var4) {
               continue;
            }
         }

         if (this.H == 0) {
            return;
         }
         break;
      }

      double var10 = Math.min(0.08, var1.collisionBoost() * this.H);
      Vec3 var9 = var5.getDeltaMovement();
      var5.setDeltaMovement(var9.x + var3.x * var10, var9.y, var9.z + var3.z * var10);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
