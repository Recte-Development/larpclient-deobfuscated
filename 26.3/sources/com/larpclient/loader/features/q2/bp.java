package com.larpclient.loader.features.q2;

import com.larpclient.rm;
import com.larpclient.loader.nv;
import com.larpclient.loader.nv.h;
import com.larpclient.module.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class bp implements nv {
   static final String A = "No eligible target";
   private final z.s P = new z.s();
   private Player w;
   private Player d;
   private long m;
   private double j = 1.0;
   private String C = "Waiting for input";
   private static  String[] a;
   private static  String[] b;

   public h frame(LocalPlayer var1, double var2, double var4, double var6, long var8, double var10, double var12, double var14, boolean var16) {
      double var32 = 0;
      float var34 = 0;
      int var17;
      Minecraft var18;
      int var30;
      var30 = f.p;
      var18 = Minecraft.getInstance();
      var17 = var30;
      double var36;
      var30 = (var36 = var2 - 0.0) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
      label93:
      if (var17 == 0) {
         if ((var30 == 0)) {
            double var37;
            var30 = (var37 = var4 - 0.0) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
            if (var17 != 0) {
               break label93;
            }

            if ((var30 == 0)) {
               var30 = (this.P.h(var8) ? 1 : 0);
               if (var17 != 0) {
                  break label93;
               }

               if ((var30 == 0)) {
                  var30 = 0;
                  break label93;
               }
            }
         }

         var30 = 1;
      }

      int var19 = var30;
      if (var17 == 0) {
         if (var19 != 0) {
            float[] var20;
            float[] var22;
            label77: {
               var20 = z.v(var1.getYRot(), var1.getXRot(), var2, var4);
               Vec3 var21 = Vec3.directionFromRotation(var20[1], var20[0]);
               this.m(this.E(var1, var8, var20[0], var20[1], var21, var10, var12));
               var22 = this.w == null ? null : z.M(var1.getEyePosition(), var21, z.m(this.w.getBoundingBox()), var10);
               float[] var31 = var22;
               if (var17 == 0) {
                  if (var22 == null) {
                     var32 = 0.0;
                     break label77;
                  }

                  var31 = var22;
               }

               var32 = bh.r(var31[0] - var20[0]);
            }

            double var23;
            label71: {
               var23 = var32;
               float[] var33 = var22;
               if (var17 == 0) {
                  if (var22 == null) {
                     var34 = 0.0;
                     break label71;
                  }

                  var33 = var22;
               }

               var34 = var33[1] - var20[1];
            }

            double var25;
            h var29;
            label63: {
               var25 = var34;
               double var27 = z.j((Double)var18.options.sensitivity().get(), var18.options.getCameraType().isFirstPerson(), var1.isScoping());
               var29 = this.P.C(var2, var4, var23, var25, var22 != null, var16, var6, var14, this.j, var27, var8);
               if (var17 == 0) {
                  if (this.w != null) {
                     break label63;
                  }

                  this.C = "No eligible target";
               }

               if (var17 == 0) {
                  return var29;
               }
            }

            if (var22 == null) {
               this.C = "On target";
               if (var17 == 0) {
                  return var29;
               }
            }

            bp var35 = this;
            if (var17 == 0) {
               if (this.P.D(var23, var25, var16)) {
                  this.C = "Following your mouse direction";
                  if (var17 == 0) {
                     return var29;
                  }
               }

               var35 = this;
            }

            var35.C = "Assisting " + this.w.getName().getString();
            return var29;
         }

         this.P.k();
         this.C = "Waiting for mouse movement";
      }

      return h.STILL;
   }

   public String status() {
      return this.C;
   }

   public void hit(Player var1, long var2) {
      this.d = var1;
      this.m = var2;
   }

   public void bind(boolean var1, Object var2) {
      bp var10000;
      label23: {
         int var3 = f.p;
         if (!var1) {
            var10000 = this;
            if (var3 == 0) {
               if (this.d == null) {
                  return;
               }

               var10000 = this;
            }

            if (var3 != 0) {
               break label23;
            }

            if (var10000.d.level() == var2) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.d = null;
   }

   public void expireHit(Object var1, long var2) {
      int var4 = f.p;
      bp var10000 = this;
      if (var4 == 0) {
         if (this.d == null) {
            return;
         }

         var10000 = this;
      }

      label28:
      if (var4 == 0) {
         if (var10000.d.isAlive()) {
            var10000 = this;
            if (var4 != 0) {
               break label28;
            }

            if (!this.d.isRemoved()) {
               var10000 = this;
               if (var4 != 0) {
                  break label28;
               }

               if (this.d.level() == var1 && var2 - this.m <= 30000L) {
                  return;
               }
            }
         }

         var10000 = this;
      }

      var10000.d = null;
   }

   public void reset() {
      this.P.k();
      this.w = null;
   }

   private Player E(LocalPlayer var1, long var2, float var4, float var5, Vec3 var6, double var7, double var9) {
      int var11;
      Minecraft var12;
      ArrayList var13;
      long var14;
      z.k var16;
      label57: {
         label56: {
            int var10000 = f.p;
            var12 = Minecraft.getInstance();
            var11 = var10000;
            var13 = new ArrayList(2);
            var14 = var2 - this.m;
            long var22 = var14;
            long var10001 = 0L;
            if (var11 == 0) {
               if (var14 < 0L) {
                  break label56;
               }

               var22 = var14;
               var10001 = 1500L;
            }

            if (var22 <= var10001) {
               var16 = this.N(this.d, var4, var5, var6, var7, var9);
               if (var11 != 0) {
                  break label57;
               }

               if (var16 != null) {
                  var13.add(var16);
               }
            }
         }

         var16 = this.N(this.w, var4, var5, var6, var7, var9);
      }

      Player var23 = var16;
      if (var11 == 0) {
         if (var16 != null) {
            var13.add(var16);
         }

         var23 = z.U(var13, this.d, var14, this.w, var7, var9);
      }

      Player var17 = var23;
      var23 = var17;
      if (var11 == 0) {
         if (var17 == null) {
            ArrayList var18 = new ArrayList();
            Iterator var19 = var12.level.getEntitiesOfClass(Player.class, var1.getBoundingBox().inflate(var7 + 0.5)).iterator();

            while (true) {
               if (var19.hasNext()) {
                  var23 = (Player)var19.next();
                  if (var11 != 0) {
                     break;
                  }

                  Player var20 = var23;
                  z.k var21 = this.N(var20, var4, var5, var6, var7, var9);
                  if (var21 != null) {
                     var18.add(var21);
                  }

                  if (var11 == 0) {
                     continue;
                  }
               }

               var23 = z.U(var18, this.d, var2 - this.m, this.w, var7, var9);
               break;
            }

            return var23;
         }

         var23 = var17;
      }

      return var23;
   }

   private void m(Player var1) {
      int var2 = f.p;
      bp var10000 = this;
      if (var2 == 0) {
         if (this.w == var1) {
            return;
         }

         this.w = var1;
         this.j = ThreadLocalRandom.current().nextDouble(0.85, 1.15);
         var10000 = this;
      }

      var10000.P.w();
   }

   private z.k<Player> N(Player var1, float var2, float var3, Vec3 var4, double var5, double var7) {
      double[] var10 = new double[2];
      int var9 = f.p;
      Player var10000 = var1;
      if (var9 == 0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var9 == 0) {
         if (var10000 == Minecraft.getInstance().player) {
            return null;
         }

         var10000 = var1;
      }

      return K(var10000, var2, var3, var4, var10, true, var5, var7) == null ? new z.k<>(var1, var10[0], var10[1]) : null;
   }

   private static String K(Player var0, float var1, float var2, Vec3 var3, double[] var4, boolean var5, double var6, double var8) {
      Minecraft var27 = null;
      int var10000 = f.p;
      Minecraft var11 = Minecraft.getInstance();
      int var10 = var10000;
      Object var26 = var0;
      if (var10 == 0) {
         if (!var0.isAlive()) {
            return "not alive in this world";
         }

         var26 = var0;
      }

      if (var10 == 0) {
         if (var26.isRemoved()) {
            return "not alive in this world";
         }

         var26 = var0;
      }

      if (var10 == 0) {
         if (var26.level() != var11.level) {
            return "not alive in this world";
         }

         var26 = var0;
      }

      if (var10 == 0) {
         if (var26.isSpectator()) {
            return "in spectator mode";
         }

         var26 = var0;
      }

      if (var10 == 0) {
         if (var26.isCreative()) {
            return "in creative mode";
         }

         var26 = var0;
      }

      if (var10 == 0) {
         if (!var26.isAttackable()) {
            return "not attackable";
         }

         var26 = var0;
      }

      label129: {
         if (var10 == 0) {
            if (var26.isInvisible()) {
               return "invisible";
            }

            var27 = var11;
            if (var10 != 0) {
               break label129;
            }

            var26 = var11.player.getVehicle();
         }

         if (var26 == var0) {
            return "your vehicle";
         }

         var27 = var11;
      }

      if (var10 == 0) {
         if (!var27.player.canHarmPlayer(var0)) {
            return "on your team";
         }

         var27 = var11;
      }

      if (var27.player.connection.getPlayerInfo(var0.getUUID()) == null) {
         return "not in the player list (NPC or bot)";
      }

      label98: {
         w0 var12 = (w0)rm.O(w0.class);
         w0 var28 = var12;
         if (var10 == 0) {
            if (var12 == null) {
               break label98;
            }

            var28 = var12;
         }

         if (var28.p(var0.getName().getString())) {
            return "a friend";
         }
      }

      Vec3 var13 = var11.player.getEyePosition();
      double var14 = var13.distanceTo(z.g(var13, var0.getBoundingBox()));
      double var16 = var6 + (var5 ? 0.5 : 0.0);
      var4[0] = var14;
      if (var14 > var16) {
         return String.format(Locale.ROOT, "out of range (%.1f of %.1f blocks)", var14, var16);
      }

      AABB var18 = z.m(var0.getBoundingBox());
      float[] var19 = z.M(var13, var3, var18, var6);
      double var20 = z.m(var1, var2, var19);
      double var29 = var8;
      double var10001 = 2.0;
      if (var10 == 0) {
         var29 = var8 / 2.0;
         var10001 = var5 ? 1.3 : 1.0;
      }

      double var22 = var29 * var10001;
      var4[1] = var20;
      if (var20 > var22) {
         return String.format(Locale.ROOT, "outside FOV (%.0f of %.0f degrees)", var20, var22);
      }

      Vec3 var24 = z.V(var13, var3, var18, var6);
      BlockHitResult var25 = var11.level.clip(new ClipContext(var13, var24, Block.COLLIDER, Fluid.NONE, var11.player));
      BlockHitResult var30 = var25;
      if (var10 == 0) {
         if (var25.getType() == Type.MISS) {
            return null;
         }

         var30 = var25;
      }

      return var30.getLocation().distanceToSqr(var13) < var24.distanceToSqr(var13) - 0.001 ? "behind a block" : null;
   }

   public String nearestRejection(LocalPlayer var1, double var2, double var4) {
      int var10000 = f.p;
      Minecraft var7 = Minecraft.getInstance();
      int var6 = var10000;
      if (var1 != null && var7.level != null) {
         Player var8 = null;
         double var9 = Double.MAX_VALUE;
         Iterator var11 = var7.level.getEntitiesOfClass(Player.class, var1.getBoundingBox().inflate(16.0)).iterator();

         while (true) {
            if (var11.hasNext()) {
               Player var12 = (Player)var11.next();
               if (var6 != 0) {
                  break;
               }

               Player var17 = var12;
               if (var6 == 0) {
                  if (var12 == var1) {
                     continue;
                  }

                  var17 = var12;
               }

               label42: {
                  double var13 = var17.distanceToSqr(var1);
                  if (var6 == 0) {
                     if (!(var13 < var9)) {
                        break label42;
                     }

                     var9 = var13;
                  }

                  var8 = var12;
               }

               if (var6 == 0) {
                  continue;
               }
            }

            if (var8 == null) {
               return "; no other players within 16 blocks";
            }
            break;
         }

         Vec3 var15 = Vec3.directionFromRotation(var1.getXRot(), var1.getYRot());
         String var16 = K(var8, var1.getYRot(), var1.getXRot(), var15, new double[2], false, var2, var4);
         String var18 = var8.getName().getString();
         String var10001 = var16;
         if (var6 == 0) {
            var10001 = var16 == null ? "eligible" : var16;
         }

         return "; nearest " + var18 + " is " + var10001;
      } else {
         return "";
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
