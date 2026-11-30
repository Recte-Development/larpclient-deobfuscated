package com.larpclient.module;

import com.larpclient.pk;
import com.larpclient.r7;
import java.util.Set;
import net.minecraft.world.phys.Vec3;

public class dl extends Module {
   private final z b = this.addSetting(new z("Speed", "Target flight speed", 1.5, 0.5, 5.0, 0.1));
   private final i g = this.addSetting(new i("Mode", "Bounded elytra assistance", "Boost", "Boost", "Glide", "Control"));
   private static  String[] a;
   private static  String[] c;

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   public dl() {
      super("ElytraFly", "Gives you control over elytra speed and flight", Category.MOVEMENT, -1);
   }

   @Override
   public void onTick() {
      boolean var1 = d0.Q;
      boolean var10000 = this.isInGame();
      if (!var1) {
         if (!var10000) {
            return;
         }

         var10000 = mc.player.isFallFlying();
      }

      if (!var1) {
         if (!var10000) {
            return;
         }

         var10000 = pk.G();
      }

      if (!var1) {
         if (!var10000) {
            return;
         }

         var10000 = r7.z(this);
      }

      if (!var10000) {
         Vec3 var2 = mc.player.getDeltaMovement();
         Vec3 var3 = mc.player.getLookAngle().scale(this.b.getValue());
         if (this.g.b("Glide")) {
            Vec3 var4 = new Vec3(var2.x, 0.0, var2.z);
            Vec3 var5 = var4;
            if (!var1) {
               if (var4.length() > this.b.getValue()) {
                  var4 = var4.normalize().scale(this.b.getValue());
               }

               var5 = new Vec3(var4.x, Math.max(var2.y, -0.02), var4.z);
            }

            var3 = var5;
         }

         mc.player.setDeltaMovement(pk.t(var2, var3, this.g.b("Boost") ? 0.04 : 0.08));
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
