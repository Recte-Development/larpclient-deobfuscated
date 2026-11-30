package com.larpclient.loader.features.q2;

import com.larpclient.ek;
import com.larpclient.module.e;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;

public final class ba {
   private static final long h = 350L;
   private int e;
   private int Y = 40;
   private int z = 35;
   private boolean a;
   private long Z;
   private int M;
   private float b;
   private float S;

   public void K() {
      this.e++;
   }

   public void W(int var1) {
      ba var10000;
      int var2 = f.p;
      var10000 = this;
      label18:
      if (var2 == 0) {
         this.Y = Math.max(10, var1);
         if (this.z != 35) {
            var10000 = this;
            if (var2 != 0) {
               break label18;
            }

            if (this.z >= 10) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.s();
   }

   private void s() {
      int var1 = Math.max(2, this.Y / 5);
      this.z = this.Y + (int)((Math.random() - 0.5) * 2.0 * var1);
   }

   public void C() {
      net.minecraft.client.player.@org.jspecify.annotations.Nullable LocalPlayer var8 = null;
      int var9 = 0;
      long var10 = 0;
      int var1;
      ba var10000;
      var1 = f.p;
      var10000 = this;
      label64:
      if (var1 == 0) {
         if (!this.a) {
            var10000 = this;
            if (var1 != 0) {
               break label64;
            }

            if (this.e >= this.z) {
               this.a = true;
               this.Z = System.currentTimeMillis();
               this.e = 0;
               this.M = 0;
               this.s();
               float var2 = Math.random() < 0.5 ? -1.0F : 1.0F;
               float var3 = Math.random() < 0.5 ? -1.0F : 1.0F;
               this.b = var2 * (2.2F + (float)(Math.random() * 2.3));
               this.S = var3 * (1.2F + (float)(Math.random() * 1.8));
            }
         }

         var10000 = this;
      }

      if (var10000.a) {
         long var6;
         label55: {
            var6 = System.currentTimeMillis() - this.Z;
            Minecraft var4 = Minecraft.getInstance();
            Minecraft var7 = var4;
            if (var1 == 0) {
               if (var4 == null) {
                  var8 = null;
                  break label55;
               }

               var7 = var4;
            }

            var8 = var7.player;
         }

         label49: {
            label48: {
               LocalPlayer var5 = var8;
               if (var5 != null) {
                  var9 = this.M;
                  if (var1 != 0) {
                     break label49;
                  }

                  if (this.M == 0) {
                     var10 = var6;
                     if (var1 != 0) {
                        break label48;
                     }

                     if (var6 >= 60L) {
                        ek.T(var5, InteractionHand.MAIN_HAND);
                        this.M++;
                     }
                  }
               }

               var10 = var6;
            }

            long var11;
            var9 = (var11 = var10 - 350L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
         }

         if (var9 >= 0) {
            this.a = false;
            this.b = 0.0F;
            this.S = 0.0F;
         }
      }
   }

   public e k(e var1) {
      int var2 = f.p;
      e var10000 = var1;
      if (var2 == 0) {
         if (var1 != null && this.a) {
            long var3 = System.currentTimeMillis() - this.Z;
            float var5 = Math.min(1.0F, (float)var3 / 350.0F);
            float var6 = (float)Math.sin(var5 * Math.PI);
            return new e(var1.N + this.b * var6, Mth.clamp(var1.X + this.S * var6, -90.0F, 90.0F));
         }

         var10000 = var1;
      }

      return var10000;
   }

   public void h() {
      this.e = 0;
      this.a = false;
      this.M = 0;
      this.b = 0.0F;
      this.S = 0.0F;
      this.s();
   }

   public boolean y() {
      return this.a;
   }
}
