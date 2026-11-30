package com.larpclient.loader;

import com.larpclient.g6;
import com.larpclient.sd;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.function.Predicate;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4f;

public interface f1 extends AutoCloseable {
   void clear();

   void prepare(f1.w var1, float var2);

   boolean covers(HumanoidRenderState var1);

   boolean renderDragon(PoseStack var1, g6 var2);

   void render(sd var1, g6 var2);

   boolean glowing();

   void renderGlow(sd var1, g6 var2);

   default f1.d menuWearer(f1.d var1) {
      return null;
   }

   @Override
   default void close() {
      this.clear();
   }

   interface d {
      f1.n advance(float var1, float var2, boolean var3);
   }

   interface n {
      float walking();

      void luminous(p0 var1, Matrix4f var2, float var3, float var4, int var5, int var6);

      p0.s dragon(float var1, int var2, int var3);
   }

   record w(boolean self, Predicate<Player> others, float size, int first, int second, boolean dragon, int dragonColor, boolean replaceElytra, String style) {
   }
}
