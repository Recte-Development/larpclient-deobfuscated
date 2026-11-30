package com.larpclient.loader;

import com.larpclient.sd;
import com.larpclient.module.w6;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;

public interface k extends AutoCloseable {
   void enable();

   void clear();

   void reload();

   void prepare(w6 var1, float var2, CameraRenderState var3);

   void render(w6 var1, sd var2, boolean var3);

   boolean showsShape(int var1);

   void explosion(Vec3 var1);

   boolean nearCrystal(double var1, double var3, double var5);

   boolean drawGroup(PreparedRenderType var1, ExecuteInfo var2);

   @Override
   default void close() {
      this.reload();
   }
}
