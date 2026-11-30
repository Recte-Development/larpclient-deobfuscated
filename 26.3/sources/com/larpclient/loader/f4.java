package com.larpclient.loader;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;

public interface f4 extends AutoCloseable {
   double v = 2.846154F;

   boolean prepare();

   void submit(PoseStack var1, OrderedSubmitNodeCollector var2, ModelPart var3, com.larpclient.pb var4, int var5, int var6, boolean var7);

   @Override
   default void close() {
   }
}
