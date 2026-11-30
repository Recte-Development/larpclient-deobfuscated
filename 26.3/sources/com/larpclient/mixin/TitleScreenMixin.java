package com.larpclient.mixin;

import com.larpclient.c;
import com.larpclient.kg;
import com.larpclient.p1;
import com.larpclient.auth.o;
import com.larpclient.auth.v;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TitleScreen.class, remap = false)
public abstract class TitleScreenMixin extends Screen {
   protected TitleScreenMixin(Component var1) {
      super(var1);
   }

   @Inject(method = "init", at = @At("TAIL"))
   private void larpMenu(CallbackInfo var1) {
      Minecraft var2 = Minecraft.getInstance();
      kg.u = true;
      if (v.I() && !c.j()) {
         Screen var3 = this;
         this.addRenderableWidget(Button.builder(Component.literal("Larp client"), var2x -> var2.gui.setScreen(new p1(var3))).bounds(4, 4, 90, 20).build());
      } else {
         var2.execute(() -> {
            if (var2.gui.screen() instanceof TitleScreen) {
               if (!v.I()) {
                  var2.gui.setScreen(new o());
               } else if (c.j()) {
                  var2.gui.setScreen(new c());
               }
            }
         });
      }
   }
}
