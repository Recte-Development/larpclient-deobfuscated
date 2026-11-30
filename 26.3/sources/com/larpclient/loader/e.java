package com.larpclient.loader;

import com.larpclient.sd;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.function.DoubleSupplier;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public interface e extends AutoCloseable {
   boolean play(com.larpclient.p.a var1, int var2, boolean var3, DoubleSupplier var4);

   boolean startIdle(com.larpclient.p.a var1);

   boolean emoting();

   boolean playing();

   boolean idle();

   String label();

   void tick();

   void stop(String var1);

   void end(String var1);

   void extract(AvatarRenderState var1, float var2, boolean var3, boolean var4);

   void clearProps();

   void prepareProps(float var1, boolean var2);

   void renderProps(sd var1, boolean var2);

   boolean handProp(PlayerModel var1, AvatarRenderState var2, PoseStack var3, SubmitNodeCollector var4, int var5);

   @Override
   default void close() {
      this.end("feature closed");
      this.clearProps();
   }
}
