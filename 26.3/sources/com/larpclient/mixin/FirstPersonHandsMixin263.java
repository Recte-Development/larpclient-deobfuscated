package com.larpclient.mixin;

import com.larpclient.ek;
import com.larpclient.k1;
import com.larpclient.p5;
import com.larpclient.se;
import com.larpclient.module.o9;
import com.larpclient.module.ob;
import com.larpclient.module.wr;
import com.larpclient.module.xo;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwingAnimationType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FirstPersonHandsAndItemsRenderer.class, remap = false)
public class FirstPersonHandsMixin263 {
   @Unique
   private float J;
   @Unique
   private float a;
   @Unique
   private InteractionHand h = InteractionHand.MAIN_HAND;
   @Unique
   private ItemStack d = ItemStack.EMPTY;
   @Unique
   private HumanoidArm l = HumanoidArm.RIGHT;
   @Unique
   private boolean B;

   @Shadow
   private void swingArm(float var1, PoseStack var2, int var3, HumanoidArm var4) {
      throw new AssertionError("Mixin shadow");
   }

   @Shadow
   private void applyItemArmTransform(PoseStack var1, HumanoidArm var2, float var3) {
      throw new AssertionError("Mixin shadow");
   }

   @Inject(method = "submitHandsWithItems", at = @At("HEAD"))
   private void larpHandFrame(
      float var1, PoseStack var2, SubmitNodeCollector var3, PlayerRenderState var4, FirstPersonHandsAndItemsRenderState var5, CallbackInfo var6
   ) {
      p5.V();
   }

   @ModifyExpressionValue(
      method = {"submitArmWithItem", "renderOneHandedMap", "renderTwoHandedMap"},
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;isInvisible:Z"),
      require = 3,
      allow = 3
   )
   private boolean larpFirstPersonInvisible(boolean var1) {
      LocalPlayer var2 = Minecraft.getInstance().player;
      return var2 != null ? var2.isInvisible() : var1;
   }

   @Inject(method = "submitArmWithItem", at = @At("HEAD"), cancellable = true)
   private void larpArmStart(
      PlayerRenderState var1,
      FirstPersonHandsAndItemsRenderState var2,
      float var3,
      float var4,
      InteractionHand var5,
      float var6,
      ItemStack var7,
      float var8,
      PoseStack var9,
      SubmitNodeCollector var10,
      int var11,
      CallbackInfo var12
   ) {
      LocalPlayer var13 = Minecraft.getInstance().player;
      this.h = var5;
      this.J = var6;
      this.a = var8;
      this.d = var7;
      this.l = var13 != null && var5 != InteractionHand.MAIN_HAND ? var13.getMainArm().getOpposite() : (var13 == null ? HumanoidArm.RIGHT : var13.getMainArm());
      if (var13 != null && ob.X(var13, var5, var7, var6, var8, var3, var9, var10, var11)) {
         var12.cancel();
      } else {
         var9.pushPose();
         o9 var14 = o9.d();
         if (var14 != null && var14.isRuntimeActive()) {
            var14.y(var9, var5, this.l == HumanoidArm.LEFT);
         }
      }
   }

   @Inject(method = "submitArmWithItem", at = @At("RETURN"))
   private void larpArmEnd(
      PlayerRenderState var1,
      FirstPersonHandsAndItemsRenderState var2,
      float var3,
      float var4,
      InteractionHand var5,
      float var6,
      ItemStack var7,
      float var8,
      PoseStack var9,
      SubmitNodeCollector var10,
      int var11,
      CallbackInfo var12
   ) {
      var9.popPose();
   }

   @Redirect(
      method = "submitArmWithItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;swingArm(FLcom/mojang/blaze3d/vertex/PoseStack;ILnet/minecraft/world/entity/HumanoidArm;)V",
         ordinal = 2
      ),
      require = 1,
      allow = 1
   )
   private void larpSwing(FirstPersonHandsAndItemsRenderer var1, float var2, PoseStack var3, int var4, HumanoidArm var5) {
      if (!this.J(var5)) {
         this.swingArm(var2, var3, var4, var5);
      }
   }

   @Redirect(
      method = "submitArmWithItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V",
         ordinal = 4
      ),
      require = 1,
      allow = 1
   )
   private void larpEquip(FirstPersonHandsAndItemsRenderer var1, PoseStack var2, HumanoidArm var3, float var4) {
      if (this.J(var3)) {
         wr.G().g(var2, var3, this.J);
      } else {
         this.applyItemArmTransform(var2, var3, var4);
      }
   }

   @Unique
   private boolean J(HumanoidArm var1) {
      wr var2 = wr.G();
      return var2 != null && var2.w(var1) && ek.r(this.d).type() == SwingAnimationType.WHACK;
   }

   @WrapOperation(
      method = "submitArmWithItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"
      )
   )
   private void larpHeldItem(ItemStackRenderState var1, PoseStack var2, SubmitNodeCollector var3, int var4, int var5, int var6, Operation<Void> var7) {
      boolean var8 = this.l == HumanoidArm.LEFT;
      ItemDisplayContext var9 = var8 ? ItemDisplayContext.FIRST_PERSON_LEFT_HAND : ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
      if (!this.d.isEmpty()) {
         xo.O(this.l, var2, var3, true);
      }

      var2.pushPose();

      try {
         o9 var10 = o9.d();
         if (var10 != null && var10.isRuntimeActive()) {
            var10.D(var2, this.h, var8);
         }

         wr var11 = wr.G();
         if (var11 != null && !this.d.isEmpty() && !this.d.has(DataComponents.MAP_ID)) {
            var11.E(var2);
         }

         SubmitNodeCollector var12 = k1.V(var3);
         p5.B(this.h, var8, var2, var1);
         se.w(var1, var2, var12, var3, this.d, var9, this.h, this.J, this.a, var4, var5, var6);
      } finally {
         var2.popPose();
      }
   }

   @WrapOperation(
      method = "renderPlayerArm",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;renderPlayerHand(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/world/entity/HumanoidArm;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;)V"
      ),
      require = 1,
      allow = 1
   )
   private void larpBareArm(
      FirstPersonHandsAndItemsRenderer var1, PoseStack var2, SubmitNodeCollector var3, int var4, HumanoidArm var5, PlayerRenderState var6, Operation<Void> var7
   ) {
      this.B = true;

      try {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      } finally {
         this.B = false;
      }

      LocalPlayer var8 = Minecraft.getInstance().player;
      if (var8 != null) {
         ItemStack var9 = var5 == var8.getMainArm() ? var8.getMainHandItem() : var8.getOffhandItem();
         xo.O(var5, var2, var3, !var9.isEmpty());
      }
   }

   @WrapOperation(
      method = "renderPlayerHand",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;renderRightHand(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;Z)V"
      ),
      require = 1,
      allow = 1
   )
   private void larpRightArm(AvatarRenderer<?> var1, PoseStack var2, SubmitNodeCollector var3, int var4, Identifier var5, boolean var6, Operation<Void> var7) {
      if (this.B) {
         c(var2, false);
      }

      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      if (this.B) {
         p5.A(InteractionHand.MAIN_HAND, false, var2, ((PlayerModel)var1.getModel()).rightArm);
      }
   }

   @WrapOperation(
      method = "renderPlayerHand",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;renderLeftHand(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;Z)V"
      ),
      require = 1,
      allow = 1
   )
   private void larpLeftArm(AvatarRenderer<?> var1, PoseStack var2, SubmitNodeCollector var3, int var4, Identifier var5, boolean var6, Operation<Void> var7) {
      if (this.B) {
         c(var2, true);
      }

      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      if (this.B) {
         p5.A(InteractionHand.MAIN_HAND, true, var2, ((PlayerModel)var1.getModel()).leftArm);
      }
   }

   @Inject(
      method = "renderMapHand",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V", shift = Shift.BEFORE),
      require = 1,
      allow = 1
   )
   private void larpFlameMapHand(PoseStack var1, SubmitNodeCollector var2, int var3, HumanoidArm var4, PlayerRenderState var5, CallbackInfo var6) {
      xo.O(var4, var1, var2, true);
   }

   @Unique
   private static void c(PoseStack var0, boolean var1) {
      o9 var2 = o9.d();
      if (var2 != null && var2.isRuntimeActive()) {
         var2.K(var0, InteractionHand.MAIN_HAND, var1);
      }
   }
}
