package com.larpclient.mixin.spawner;

import com.larpclient.ag;
import com.larpclient.b_;
import com.larpclient.ku;
import com.larpclient.pq;
import com.larpclient.py;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ItemStack.class, remap = false)
public abstract class ItemStackMixin implements b_.e, py.j {
   @Unique
   private boolean Z;
   @Unique
   private boolean i;
   @Unique
   private boolean r;

   @Override
   public boolean fakeSpawner$isPreview() {
      return this.r;
   }

   @Override
   public void fakeSpawner$setPreview(boolean var1) {
      this.r = var1;
   }

   @Override
   public boolean fakeElytra$isRealPurchase() {
      return this.Z;
   }

   @Override
   public void fakeElytra$setRealPurchase(boolean var1) {
      this.Z = var1;
   }

   @Override
   public boolean fakeSpawner$isWithdrawnBone() {
      return this.i;
   }

   @Override
   public void fakeSpawner$setWithdrawnBone(boolean var1) {
      this.i = var1;
   }

   @Inject(method = {"copy", "copyWithCount", "split"}, at = @At("RETURN"))
   private void fakeSpawner$copyFlags(CallbackInfoReturnable<ItemStack> var1) {
      b_.a((ItemStack)var1.getReturnValue(), this.Z);
      py.f((ItemStack)var1.getReturnValue(), this.i);
      if (this.r) {
         b_.P((ItemStack)var1.getReturnValue());
      }
   }

   @Inject(method = "getHoverName", at = @At("HEAD"), cancellable = true)
   private void fakeSpawner$name(CallbackInfoReturnable<Component> var1) {
      ItemStack var2 = (ItemStack)this;
      if (pq.v(var2)) {
         var1.setReturnValue(pq.L(var2));
      }
   }

   @Inject(method = "hasFoil", at = @At("HEAD"), cancellable = true)
   private void fakeSpawner$glint(CallbackInfoReturnable<Boolean> var1) {
      if (pq.v((ItemStack)this)) {
         var1.setReturnValue(pq.H());
      }
   }

   @Inject(method = "getTooltipLines", at = @At("HEAD"), cancellable = true)
   private void fakeSpawner$tooltip(TooltipContext var1, Player var2, TooltipFlag var3, CallbackInfoReturnable<List<Component>> var4) {
      ItemStack var5 = (ItemStack)this;
      if (pq.v(var5)) {
         ArrayList var6 = new ArrayList();
         var6.add(pq.L(var5));
         var6.addAll(pq.Q(var5, !ku.s(), var3 != null && var3.isAdvanced()));
         var4.setReturnValue(var6);
      } else if (pq.L$Z(var5)) {
         var4.setReturnValue(pq.E(var5, false));
      }
   }

   @Inject(method = "getTooltipLines", at = @At("RETURN"), cancellable = true)
   private void fakeSpawner$worth(TooltipContext var1, Player var2, TooltipFlag var3, CallbackInfoReturnable<List<Component>> var4) {
      ItemStack var5 = (ItemStack)this;
      if (pq.p() && !pq.f(var5) && !ku.s()) {
         long var6 = pq.j(var5) ? pq.a() : (!ag.y(var5.getItem()) && !var5.has(DataComponents.CONTAINER) ? 0L : pq.Q(var5));
         if (var6 > 0L) {
            ArrayList var8 = new ArrayList((Collection)var4.getReturnValue());
            var8.removeIf(var0 -> {
               String var1x = var0.getString().trim().toLowerCase(Locale.ROOT);
               return var1x.startsWith("worth:") || var1x.startsWith("~$") || var1x.contains("$");
            });
            var8.add(Math.min(1, var8.size()), pq.K(var6));
            var4.setReturnValue(var8);
         }
      }
   }
}
