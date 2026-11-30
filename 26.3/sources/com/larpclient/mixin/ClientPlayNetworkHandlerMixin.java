package com.larpclient.mixin;

import com.larpclient.a6;
import com.larpclient.bx;
import com.larpclient.sg;
import com.larpclient.module.d6;
import com.larpclient.module.d8;
import com.larpclient.module.dc;
import com.larpclient.module.de;
import com.larpclient.module.dt;
import com.larpclient.module.du;
import com.larpclient.module.dy;
import com.larpclient.module.dz;
import com.larpclient.module.o;
import com.larpclient.module.v1;
import com.larpclient.module.v3;
import com.larpclient.module.v8;
import com.larpclient.module.ve;
import com.larpclient.module.vg;
import com.larpclient.module.vq;
import com.larpclient.module.vw;
import com.larpclient.module.w6;
import com.larpclient.module.w8;
import com.larpclient.module.wo;
import com.larpclient.module.x2;
import com.larpclient.module.x6;
import com.larpclient.module.xa;
import com.larpclient.module.xn;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ClientPacketListener.class, remap = false)
public class ClientPlayNetworkHandlerMixin {
   @Inject(method = "handleContainerContent(Lnet/minecraft/network/protocol/game/ClientboundContainerSetContentPacket;)V", at = @At("TAIL"))
   private void larpOrdersMenuLoaded(ClientboundContainerSetContentPacket var1, CallbackInfo var2) {
      dz.H(var1.containerId());
      v8.P(var1.containerId(), var1.stateId());
   }

   @Inject(method = "handleContainerSetSlot(Lnet/minecraft/network/protocol/game/ClientboundContainerSetSlotPacket;)V", at = @At("TAIL"))
   private void larpAutoTotemSlot(ClientboundContainerSetSlotPacket var1, CallbackInfo var2) {
      v8.T(var1.getContainerId(), var1.getSlot(), var1.getStateId());
   }

   @Inject(method = "handleSetPlayerInventory(Lnet/minecraft/network/protocol/game/ClientboundSetPlayerInventoryPacket;)V", at = @At("TAIL"))
   private void larpAutoTotemInventory(ClientboundSetPlayerInventoryPacket var1, CallbackInfo var2) {
      v8.s(var1.slot());
   }

   @Inject(method = "handleContainerClose(Lnet/minecraft/network/protocol/game/ClientboundContainerClosePacket;)V", at = @At("RETURN"))
   private void larpSellMenuClosed(ClientboundContainerClosePacket var1, CallbackInfo var2) {
      v3.O(var1.getContainerId());
   }

   @Inject(method = "handleSetTime", at = @At("TAIL"))
   private void larpServerTps(ClientboundSetTimePacket var1, CallbackInfo var2) {
      o.z();
      v8.u();
   }

   @Inject(method = "handleDamageEvent", at = @At("TAIL"))
   private void larpDamageMarkers(ClientboundDamageEventPacket var1, CallbackInfo var2) {
      LocalPlayer var3 = Minecraft.getInstance().player;
      if (var3 != null && var1.entityId() == var3.getId()) {
         bx.t();
      }

      xa var4 = xa.N();
      if (var4 != null) {
         var4.Z(var1);
      }

      x2 var5 = x2.S();
      if (var5 != null) {
         var5.j(var1);
      }

      d6 var6 = d6.v();
      if (var6 != null && var6.isEnabled()) {
         var6.x(var1);
      }
   }

   @Inject(method = "handleEntityEvent", at = @At("TAIL"))
   private void larpEntityEvent(ClientboundEntityEventPacket var1, CallbackInfo var2) {
      x2 var3 = x2.S();
      if (var3 != null) {
         var3.j(var1);
      }

      d6 var4 = d6.v();
      if (var4 != null && var4.isEnabled()) {
         var4.W(var1);
      }

      vq var5 = vq.X();
      if (var5 != null) {
         var5.L(var1);
      }

      ClientLevel var6 = Minecraft.getInstance().level;
      if (var1.getEventId() == 35 && var6 != null) {
         v8.e(var1.getEntity(var6), var1.getEventId());
      }
   }

   @Inject(method = "handleMoveVehicle", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;absSnapTo(DDDFF)V", shift = Shift.AFTER))
   private void larpBoatFlyCorrected(ClientboundMoveVehiclePacket var1, CallbackInfo var2) {
      d8.k();
   }

   @Inject(method = "handleAnimate", at = @At("TAIL"))
   private void larpFriendDamageMarkers(ClientboundAnimatePacket var1, CallbackInfo var2) {
      xa var3 = xa.N();
      if (var3 != null) {
         var3.A(var1);
      }
   }

   @Inject(method = "setValuesFromPositionPacket", at = @At("HEAD"))
   private static void larpBeforePositionCorrection(
      PositionMoveRotation var0, Set<Relative> var1, Entity var2, boolean var3, CallbackInfoReturnable<Boolean> var4
   ) {
      if (var2 instanceof LocalPlayer var5) {
         sg.C(var5);
      }
   }

   @Inject(method = "setValuesFromPositionPacket", at = @At("RETURN"))
   private static void rebaseSpeedAfterCorrection(
      PositionMoveRotation var0, Set<Relative> var1, Entity var2, boolean var3, CallbackInfoReturnable<Boolean> var4
   ) {
      if (var2 instanceof LocalPlayer var5) {
         a6.s();
         wo.N(var5);
         de.L(var5);
         dy.S(var5);
         dt.k(var5);
         du.g(var5);
         v1.J(var5);
         vg.O(var5);
         sg.K(var5);
         x6.z();
         xn var6 = xn.F();
         if (var6 != null) {
            var6.t();
         }
      }
   }

   @WrapOperation(
      method = "handleSetEntityMotion",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;lerpMotion(Lnet/minecraft/world/phys/Vec3;)V")
   )
   private void larpHitKnockback(Entity var1, Vec3 var2, Operation<Void> var3) {
      if (var1 == Minecraft.getInstance().player) {
         var2 = bx.k(var1.getDeltaMovement(), var2);
      }

      var3.call(new Object[]{var1, var2});
   }

   @Redirect(
      method = "handleExplosion",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/game/ClientboundExplodePacket;playerKnockback()Ljava/util/Optional;")
   )
   private Optional<Vec3> explosionImpulse(ClientboundExplodePacket var1) {
      return var1.playerKnockback().map(var0 -> bx.z(var0, true));
   }

   @WrapOperation(
      method = "handleUpdateAttributes",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;setBaseValue(D)V")
   )
   private void authoritativeBase(AttributeInstance var1, double var2, Operation<Void> var4) {
      ve var5 = ve.L();
      if (var5 != null) {
         var5.j(var1);
      }

      var4.call(new Object[]{var1, var2});
   }

   @Inject(
      method = "handlePlayerAbilities",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;getAbilities()Lnet/minecraft/world/entity/player/Abilities;", ordinal = 0)
   )
   private void beforeAbilities(ClientboundPlayerAbilitiesPacket var1, CallbackInfo var2) {
      dc var3 = dc.j();
      if (var3 != null) {
         var3.c();
      }

      w8.R();
   }

   @Inject(method = "handleExplosion", at = @At("RETURN"))
   private void larpExplosionObserved(ClientboundExplodePacket var1, CallbackInfo var2) {
      vw.J(var1.center(), var1.radius());
      w6.W(var1.center());
   }
}
