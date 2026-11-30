package com.larpclient.loader;

import com.larpclient.bh;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.joml.Matrix4f;

public interface p0 extends bh {
   void submit(p0.g var1, p0.s var2);

   void coin(int var1, Matrix4f var2);

   enum g {
      p(),
      M();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   @FunctionalInterface
   interface h {
      void r(Pose var1, VertexConsumer var2);
   }

   record s(RenderType type, p0.h emitter) {
   }
}
