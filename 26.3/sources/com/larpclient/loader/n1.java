package com.larpclient.loader;

import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public interface n1 extends AutoCloseable {
   float[] pose(String var1, float var2, PlayerModel var3, AvatarRenderState var4);

   @Override
   default void close() {
   }
}
