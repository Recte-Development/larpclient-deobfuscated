package com.larpclient.mixin;

import com.larpclient.gk;
import com.larpclient.gw;
import com.larpclient.ho;
import com.larpclient.kx;
import com.larpclient.u;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.ActiveTextCollector.ClickableStyleFinder;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.ChatComponent.DisplayMode;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ChatScreen.class, remap = false)
public abstract class ChatScreenMixin extends Screen {
   @Shadow
   protected EditBox input;
   @Shadow
   private CommandSuggestions commandSuggestions;
   @Shadow
   private DisplayMode displayMode;
   @Unique
   private final kx f = new kx();
   @Unique
   private final u u = new u();
   @Unique
   private Object e;

   protected ChatScreenMixin(Component var1) {
      super(var1);
   }

   @Unique
   private boolean A() {
      return this.getClass() == ChatScreen.class && this.minecraft.player != null && this.minecraft.level != null;
   }

   @Unique
   private boolean d(double var1, double var3) {
      if (!(var3 >= this.height - 14) && !this.input.isMouseOver(var1, var3)) {
         if (this.commandSuggestions.suggestions != null && this.commandSuggestions.suggestions.rect.contains((int)var1, (int)var3)) {
            return true;
         }

         ClickableStyleFinder var5 = new ClickableStyleFinder(this.getFont(), (int)var1, (int)var3).includeInsertions(true);
         this.minecraft.gui.hud.getChat().captureClickableText(var5, this.height, this.minecraft.gui.hud.getGuiTicks(), this.displayMode);
         return var5.result() != null;
      } else {
         return true;
      }
   }

   @Inject(method = "init", at = @At("HEAD"))
   private void larpResizeRelease(CallbackInfo var1) {
      this.f.M(this.minecraft.isWindowActive(), this.e == null || this.e == this.minecraft.level);
      this.f.E();
      this.u.G();
   }

   @Inject(method = "init", at = @At("TAIL"))
   private void larpStart(CallbackInfo var1) {
      this.e = this.minecraft.level;
      if (this.A()) {
         gw.a("HUD editor", "Chat mouse editing ready");
      }
   }

   @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
   private void larpCapture(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      this.f.M(this.minecraft.isWindowActive(), this.e == this.minecraft.level);
      if (!this.A() || !this.f.c() && !this.u.i()) {
         if (this.A() && this.d(var1.x(), var1.y())) {
            this.f.B();
            this.u.P();
         }
      } else {
         var3.setReturnValue(true);
      }
   }

   @Inject(method = "mouseClicked", at = @At("RETURN"), cancellable = true)
   private void larpClick(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      if (!(Boolean)var3.getReturnValue() && this.A() && this.minecraft.isWindowActive()) {
         List var4 = ho.I();
         boolean var5 = this.d(var1.x(), var1.y());
         if (!var5 && !this.f.V(var1.x(), var1.y(), this.width, this.height, var4) && this.u.N(var1.x(), var1.y(), gk.z(var1))) {
            this.f.M(null);
            var3.setReturnValue(true);
         } else {
            this.u.P();
            if (this.f.r(var1.x(), var1.y(), gk.z(var1), this.width, this.height, var4, var5)) {
               var3.setReturnValue(true);
            }
         }
      }
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      this.f.M(this.minecraft.isWindowActive(), this.e == this.minecraft.level);
      if (this.A() && this.u.Y(var1.x(), var1.y(), gk.z(var1))) {
         return true;
      } else {
         return this.A() && this.f.J(var1.x(), var1.y(), gk.z(var1), this.width, this.height, this.minecraft.hasAltDown())
            ? true
            : super.mouseDragged(var1, var2, var4);
      }
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      this.f.M(this.minecraft.isWindowActive(), this.e == this.minecraft.level);
      if (this.A() && this.u.P(gk.z(var1))) {
         return true;
      } else {
         return this.A() && this.f.a(gk.z(var1)) ? true : super.mouseReleased(var1);
      }
   }

   @Inject(method = "mouseScrolled", at = @At("HEAD"), cancellable = true)
   private void larpPanelScroll(double var1, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      if (this.A() && this.minecraft.isWindowActive()) {
         boolean var10 = this.d(var1, var3);
         if (this.f.C(var1, var3, var7, var10) || !var10 && !this.f.V(var1, var3, this.width, this.height, ho.I()) && this.u.N(var1, var3, var7)) {
            var9.setReturnValue(true);
         }
      }
   }

   @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
   private void larpPanelKey(KeyEvent var1, CallbackInfoReturnable<Boolean> var2) {
      if (this.A() && this.minecraft.isWindowActive() && this.f.T(gk.t(var1))) {
         var2.setReturnValue(true);
      }
   }

   public boolean charTyped(CharacterEvent var1) {
      return this.A() && this.minecraft.isWindowActive() && this.f.I(var1.codepoint()) ? true : super.charTyped(var1);
   }

   public void tick() {
      super.tick();
      this.f.M(this.minecraft.isWindowActive(), this.e == this.minecraft.level);
      this.u.k(this.minecraft.isWindowActive());
   }

   @Inject(method = "extractRenderState", at = @At("HEAD"))
   private void larpDecorations(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      this.f.M(this.minecraft.isWindowActive(), this.e == this.minecraft.level);
      if (this.A() && this.minecraft.isWindowActive()) {
         var1.nextStratum();
         boolean var6 = this.d(var2, var3);
         this.u.S(var1, var2, var3, var6 || this.f.V(var2, var3, this.width, this.height, ho.I()));
         this.f.P(var1, var2, var3, this.width, this.height, var6);
         var1.nextStratum();
      }
   }

   @Inject(method = "removed", at = @At("HEAD"))
   private void larpStop(CallbackInfo var1) {
      this.f.M(true, true);
      this.f.E();
      this.u.G();
   }
}
