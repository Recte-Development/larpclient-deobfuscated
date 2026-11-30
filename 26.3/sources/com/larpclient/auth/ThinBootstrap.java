package com.larpclient.auth;

import com.larpclient.kg;
import com.larpclient.loader.pv;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;

// Keyless build: the license-screen tick gate is removed. v.I() is forced true in the
// keyless v.java, so this handler only has to flip the one boot latch the original
// client used on first title-screen entry.
public final class ThinBootstrap implements ClientModInitializer {

   @Override
   public void onInitializeClient() {
      pv.z();
      ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
      ClientLifecycleEvents.CLIENT_STOPPING.register(ignored -> v.x());
   }

   private void onTick(Minecraft mc) {
      if (mc.gui.screen() instanceof TitleScreen) {
         kg.u = true;
      }
   }
}
