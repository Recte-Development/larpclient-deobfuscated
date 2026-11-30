package com.larpclient.loader;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;

public interface p8 extends AutoCloseable {
   int F = 0;
   int S = 1;
   int A = 2;
   int g = 3;
   double E = 0.5;
   double C = 2.5;
   int m = 0;
   int J = 1;
   int W = 2;
   int Q = 3;
   int Y = 4;
   int f = 5;

   void motion(Avatar var1, AvatarRenderState var2, float var3, float var4, float var5, float[] var6);

   Object apply(PlayerModel var1, Object var2, int var3, float var4, float var5, float[] var6);

   Object preview(ModelPart var1, ModelPart var2, ModelPart var3, AvatarRenderState var4, Object var5, float var6, float var7, float var8);

   @Override
   void close();

   interface d {
      float larp$boobs();

      void larp$boobs(float var1);

      float larp$butt();

      void larp$butt(float var1);

      float[] larp$motion();
   }

   interface v {
      void larp$boobsKind(int var1);
   }
}
