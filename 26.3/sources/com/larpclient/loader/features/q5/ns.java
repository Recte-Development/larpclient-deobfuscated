package com.larpclient.loader.features.q5;

import com.larpclient.gw;
import com.larpclient.qm;
import com.larpclient.loader.p2;
import com.larpclient.loader.p2.u;
import com.larpclient.module.v6;
import java.util.Iterator;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.parrot.Parrot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class ns implements p2 {
   private int Q;
   private LocalPlayer G;
   private ClientLevel v;
   private int L = -1;
   private AABB r;
   private boolean S;
   private static  String[] a;
   private static  String[] b;

   public static double Q(double var0, int var2) {
      boolean var3 = e.d;
      double var10000 = var0;
      if (!var3) {
         if (!Double.isFinite(var0)) {
            return 0.0;
         }

         var10000 = Math.min(0.08, Math.max(0.0, var0) * Math.max(0, var2));
      }

      return var10000;
   }

   public static AABB l(AABB var0, AABB var1) {
      return var0.minmax(var1).inflate(0.19);
   }

   public static Vec3 l(float var0, float var1, float var2) {
      boolean var3 = e.d;
      float var10000 = var0;
      if (!var3) {
         if (!Float.isFinite(var0)) {
            return Vec3.ZERO;
         }

         var10000 = var1;
      }

      if (!var3) {
         if (!Float.isFinite(var10000)) {
            return Vec3.ZERO;
         }

         var10000 = var2;
      }

      if (!var3) {
         if (!Float.isFinite(var10000)) {
            return Vec3.ZERO;
         }

         var10000 = var2;
      }

      double var4 = Math.toRadians(var10000);
      return new Vec3(Math.cos(var4) * var0 - Math.sin(var4) * var1, 0.0, Math.cos(var4) * var1 + Math.sin(var4) * var0).normalize();
   }

   public static boolean c(Entity var0) {
      boolean var1;
      Entity var10000;
      var1 = e.d;
      var10000 = var0;
      label86:
      if (!var1) {
         if (!(var0 instanceof LivingEntity)) {
            var10000 = var0;
            if (var1) {
               break label86;
            }

            if (!(var0 instanceof AbstractBoat)) {
               var10000 = var0;
               if (var1) {
                  break label86;
               }

               if (!(var0 instanceof AbstractMinecart)) {
                  return false;
               }
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 instanceof ArmorStand) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 instanceof Bat) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 instanceof Parrot) {
            return false;
         }

         var10000 = var0;
      }

      label91: {
         if (!var1) {
            if (var10000.noPhysics) {
               return false;
            }

            var10000 = var0;
            if (var1) {
               break label91;
            }
         }

         if (!var10000.isAlive()) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.isSpectator()) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.isPassenger()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.isPushable();
      return var1 ? var2 : var2;
   }

   public void reset() {
      this.Q = 0;
      this.S = false;
      this.F();
   }

   public void corrected(u var1) {
      boolean var2 = e.d;
      ns var10000 = this;
      if (!var2) {
         if (this.Q == 0) {
            gw.a("GrimSpeed", "Position correction: suspending sprint assistance and collision boost for 20 ticks", new Object[0]);
         }

         this.Q = 20;
         var10000 = this;
      }

      var10000.F();
      var1.status("Recovering after correction");
   }

   public void tick(u var1) {
      u var5;
      label27: {
         boolean var10000 = e.d;
         this.S = false;
         boolean var2 = var10000;
         this.F();
         int var4 = this.Q;
         if (!var2) {
            if (this.Q > 0) {
               if (--this.Q == 0) {
                  gw.a("GrimSpeed", "Correction recovery complete; checking contact next tick", new Object[0]);
               }

               var1.status("Recovering after correction");
               return;
            }

            var5 = var1;
            if (var2) {
               break label27;
            }

            var4 = (var1.available() ? 1 : 0);
         }

         if (var4 == 0) {
            return;
         }

         var5 = var1;
      }

      var5.status("Waiting for collision");
      Minecraft var3 = Minecraft.getInstance();
      this.G = var3.player;
      this.v = var3.level;
      this.L = this.G.tickCount;
      this.r = this.G.getBoundingBox();
   }

   private void F() {
      this.G = null;
      this.v = null;
      this.L = -1;
      this.r = null;
   }

   public Input assistInput(u var1, LocalPlayer var2, Input var3) {
      LocalPlayer var12 = null;
      byte var13 = 0;
      int var10000 = (e.d ? 1 : 0);
      Minecraft var5 = Minecraft.getInstance();
      boolean var4 = (var10000 != 0);
      LocalPlayer var7 = this.G;
      if (!var4) {
         if (this.G != var2) {
            return var3;
         }

         var7 = var2;
      }

      if (var7 == var5.player) {
         ns var8 = this;
         if (!var4) {
            if (this.v != var5.level) {
               return var3;
            }

            var8 = this;
         }

         var10000 = var8.L;
         if (!var4) {
            if (var8.L != var2.tickCount) {
               return var3;
            }

            var10000 = (var1.available() ? 1 : 0);
         }

         label170: {
            if (!var4) {
               if (var10000 == 0) {
                  return var3;
               }

               if (var4) {
                  return var3;
               }

               var10000 = (var3.forward() ? 1 : 0);
            }

            if (var10000 != 0) {
               if (var4) {
                  return var3;
               }

               if (!var3.backward()) {
                  if (var4) {
                     return var3;
                  }

                  if (!var3.shift()) {
                     var10000 = var2.getFoodData().getFoodLevel();
                     if (!var4) {
                        if (var10000 <= 6) {
                           return var3;
                        }

                        var10000 = (qm.Y() ? 1 : 0);
                     }

                     if (var4) {
                        break label170;
                     }

                     if (var10000 == 0) {
                        var10000 = v6.y();
                        break label170;
                     }
                  }
               }
            }

            return var3;
         }

         label100: {
            label150: {
               label151: {
                  if (!var4) {
                     if (var10000 != 0) {
                        return var3;
                     }

                     var12 = var2;
                     if (var4) {
                        break label151;
                     }

                     var10000 = (var2.isSprinting() ? 1 : 0);
                  }

                  if (var10000 == 0) {
                     break label150;
                  }

                  var12 = var2;
               }

               if (!var4) {
                  if (!var12.onGround()) {
                     break label150;
                  }

                  var12 = var2;
               }

               label153: {
                  if (!var4) {
                     if (var12.horizontalCollision) {
                        break label150;
                     }

                     var12 = var2;
                     if (var4) {
                        break label153;
                     }
                  }

                  if (var12.getAbilities().mayfly) {
                     break label150;
                  }

                  var12 = var2;
               }

               double var14;
               var13 = (byte)((var14 = var12.getDeltaMovement().y - 0.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1));
               if (!var4) {
                  if (var13 > 0) {
                     break label150;
                  }

                  var13 = (byte)(var5.level.noCollision(var2, var2.getBoundingBox().expandTowards(0.0, 1.3, 0.0)) ? 1 : 0);
               }

               if (var4) {
                  break label100;
               }

               if (var13 != 0) {
                  var13 = 1;
                  break label100;
               }
            }

            var13 = 0;
         }

         byte var6 = var13;
         this.S = true;
         return new Input(var3.forward(), var3.backward(), var3.left(), var3.right(), var3.jump() || var6 != 0, var3.shift(), true);
      } else {
         return var3;
      }
   }

   public void afterMovement(u var1, LocalPlayer var2) {
      boolean var3 = e.d;
      if (this.G == var2) {
         Minecraft var4;
         AABB var5;
         int var14;
         label86: {
            var4 = Minecraft.getInstance();
            var5 = this.r;
            label85:
            if (var2 == var4.player) {
               ns var10000 = this;
               if (!var3) {
                  if (this.v != var4.level) {
                     break label85;
                  }

                  var10000 = this;
               }

               var14 = var10000.L;
               if (var3) {
                  break label86;
               }

               if (var10000.L == var2.tickCount) {
                  var14 = 1;
                  break label86;
               }
            }

            var14 = 0;
         }

         int var6 = var14;
         if (!var3) {
            this.F();
            if (var6 != 0 && var5 != null) {
               if (!var1.available()) {
                  return;
               }

               Vec3 var7 = l(var2.xxa, var2.zza, var2.getYRot());
               double var16;
               var14 = (var16 = var7.lengthSqr() - 0.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
               if (!var3) {
                  if (var14 == 0) {
                     var1.status("Waiting for movement input");
                     return;
                  }

                  var14 = 0;
               }

               int var8 = var14;
               Iterator var9 = var4.level.getEntities(var2, l(var5, var2.getBoundingBox()), ns::c).iterator();

               while (true) {
                  if (var9.hasNext()) {
                     Entity var10 = (Entity)var9.next();
                     if (!var3) {
                        if (var3) {
                           break;
                        }

                        if (!EntitySelector.pushableBy(var10).test(var2)) {
                           continue;
                        }

                        var8++;
                     }

                     if (var8 < var1.limit() && !var3) {
                        continue;
                     }
                  }

                  if (var8 == 0) {
                     var1.status(this.S ? "Sprint assist" : "Waiting for collision");
                     return;
                  }
                  break;
               }

               Vec3 var12 = var2.getDeltaMovement();
               double var13 = Q(var1.boost(), var8);
               var2.setDeltaMovement(var12.x + var7.x * var13, var12.y, var12.z + var7.z * var13);
               var1.status(String.format(Locale.ROOT, "Boosting: %d %s (+%.2f)", var8, var8 == 1 ? "entity" : "entities", var13));
               return;
            }

            var1.status("Movement unavailable");
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
