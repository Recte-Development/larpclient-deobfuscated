package com.larpclient.loader;

import com.larpclient.g6;
import com.larpclient.sd;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;

public interface l extends AutoCloseable {
   void clear();

   void track(ClientLevel var1, LocalPlayer var2, int var3);

   void damage(ClientboundDamageEventPacket var1);

   void entityEvent(ClientboundEntityEventPacket var1, l.r var2);

   void tick();

   void endFrame();

   void prepare(CameraRenderState var1, double var2);

   boolean hasFinishers();

   void tag(Entity var1, EntityRenderState var2);

   boolean replaces(EntityRenderState var1, Object var2, int var3);

   boolean glowing();

   void render(sd var1, PoseStack var2, g6 var3, boolean var4);

   @Override
   default void close() {
      this.clear();
   }

   record r(String style, String colors, int primary, int secondary, boolean bloom, boolean sound, double volume, double distance) {
   }
}
