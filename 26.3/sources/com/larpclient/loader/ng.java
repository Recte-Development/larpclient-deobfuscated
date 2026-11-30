package com.larpclient.loader;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.function.Predicate;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public interface ng extends AutoCloseable {
   void clear();

   void bind(Object var1, Object var2);

   void attack(LivingEntity var1);

   void damage(ClientLevel var1, Player var2, ClientboundDamageEventPacket var3, boolean var4, boolean var5, Predicate<Entity> var6);

   void animation(ClientLevel var1, ClientboundAnimatePacket var2, Predicate<Entity> var3);

   void tick(ClientLevel var1, Player var2, boolean var3, boolean var4, double var5, Predicate<Entity> var7);

   void prepare(CameraRenderState var1, double var2, boolean var4, int var5);

   void render(PoseStack var1, CameraRenderState var2, Object var3);

   void endFrame();

   @Override
   default void close() {
      this.clear();
   }
}
