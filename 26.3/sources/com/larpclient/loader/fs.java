package com.larpclient.loader;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;

public interface fs extends AutoCloseable {
   void spawn(LocalPlayer var1, fs.s var2);

   void tick(LocalPlayer var1, ClientLevel var2, fs.s var3);

   void rename(LocalPlayer var1, fs.s var2);

   void resize(fs.s var1);

   void hugEveryChanged(fs.s var1);

   boolean isGirlfriend(String var1);

   boolean owns(Object var1);

   String status();

   void extract(Avatar var1, AvatarRenderState var2, float var3, fs.s var4);

   void submitProp(AvatarRenderState var1, PoseStack var2, SubmitNodeCollector var3, int var4);

   void remove();

   @Override
   default void close() {
      this.remove();
   }

   interface s {
      String name();

      String skin();

      double height();

      double hugEvery();

      double hugLength();

      int hugKey();

      boolean hugBack();

      boolean hearts();

      boolean messages();

      boolean copyEmotes();

      int crackingKey();
   }
}
