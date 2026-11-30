package com.larpclient.loader.features.q5;

import com.larpclient.pk;
import com.larpclient.loader.ui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.phys.Vec3;

public final class n implements ui {
   private LocalPlayer V;
   private boolean c;
   private boolean O;
   private boolean Q;
   private float M;
   private float a;

   public void tick(LocalPlayer var1, boolean var2, double var3, double var5) {
      boolean var7 = e.d;
      if (var2) {
         this.y(var1, var3);
         if (!var7) {
            return;
         }
      }

      this.c(var1, var3, var5);
   }

   private void y(LocalPlayer var1, double var2) {
      boolean var4;
      Abilities var5;
      label49: {
         var4 = e.d;
         var5 = var1.getAbilities();
         if (!var4) {
            if (this.V == var1) {
               break label49;
            }

            this.release();
            this.V = var1;
            this.Q = var5.mayfly;
            this.c = var5.flying;
         }

         this.M = var5.flyingSpeed;
      }

      Abilities var10000 = var5;
      if (!var4) {
         if (var5.flying != this.O) {
            this.c = var5.flying;
         }

         var10000 = var5;
      }

      if (!var4) {
         if (var10000.flyingSpeed != this.a) {
            this.M = var5.flyingSpeed;
         }

         var10000 = var5;
      }

      if (!var4) {
         if (!var10000.mayfly) {
            this.Q = false;
         }

         var10000 = var5;
      }

      boolean var7 = var10000.flying;
      if (!var4) {
         var7 = !var10000.flying;
      }

      boolean var6 = var7;
      var5.mayfly = true;
      var5.flying = this.O = true;
      var5.flyingSpeed = this.a = (float)var2 * 0.05F;
      if (var6) {
         var1.onUpdateAbilities();
      }
   }

   private void c(LocalPlayer var1, double var2, double var4) {
      LocalPlayer var11 = null;
      byte var10000 = (byte)(e.d ? 1 : 0);
      this.release();
      Vec3 var7 = var1.getDeltaMovement();
      boolean var6 = (var10000 != 0);
      var10000 = (byte)(var1.onGround() ? 1 : 0);
      if (!var6) {
         if (var10000 != 0) {
            return;
         }

         double var12;
         var10000 = (byte)((var12 = var7.y - 0.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1));
      }

      label35: {
         if (!var6) {
            if (var10000 >= 0) {
               return;
            }

            var11 = var1;
            if (var6) {
               break label35;
            }

            var10000 = (byte)(var1.isInWater() ? 1 : 0);
         }

         if (var10000 != 0) {
            return;
         }

         var11 = var1;
      }

      if (!var11.isInLava()) {
         Vec3 var8 = pk.p().scale(var2 * 0.15);
         Vec3 var9 = pk.t(new Vec3(var7.x, 0.0, var7.z), var8, 0.04);
         var1.setDeltaMovement(var9.x, Math.min(0.0, var7.y + Math.min(0.08, -var4 - var7.y)), var9.z);
      }
   }

   public void release() {
      boolean var1 = e.d;
      n var10000 = this;
      if (!var1) {
         if (this.V == null) {
            return;
         }

         var10000 = this;
      }

      Abilities var2 = var10000.V.getAbilities();
      byte var3 = (byte)(var2.flying ? 1 : 0);
      Abilities var4 = var2;
      if (!var1) {
         if (var2.mayfly) {
            var2.mayfly = this.Q;
         }

         var4 = var2;
      }

      if (!var1) {
         if (var4.flying == this.O) {
            boolean var10001;
            label66: {
               label77: {
                  var10001 = var2.mayfly;
                  if (!var1) {
                     if (!var2.mayfly) {
                        break label77;
                     }

                     var10001 = this.c;
                  }

                  if (var1) {
                     break label66;
                  }

                  if (var10001) {
                     var10001 = true;
                     break label66;
                  }
               }

               var10001 = false;
            }

            var2.flying = var10001;
         }

         var4 = var2;
      }

      float var7;
      int var5 = (var7 = var4.flyingSpeed - this.a) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      if (!var1) {
         if ((var5 == 0)) {
            var2.flyingSpeed = this.M;
         }

         var5 = var3;
      }

      label52: {
         if (var5 != (var2.flying ? 1 : 0)) {
            var10000 = this;
            if (var1) {
               break label52;
            }

            if (this.V == Minecraft.getInstance().player) {
               var10000 = this;
               if (var1) {
                  break label52;
               }

               if (this.V.isAlive()) {
                  this.V.onUpdateAbilities();
               }
            }
         }

         var10000 = this;
      }

      var10000.V = null;
   }

   public void serverAbilities() {
      this.V = null;
   }
}
