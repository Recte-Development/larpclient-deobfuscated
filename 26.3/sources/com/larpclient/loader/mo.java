package com.larpclient.loader;

import com.mojang.blaze3d.vertex.PoseStack;

public interface mo extends AutoCloseable {
   String[] N = new String[]{
      "Mode 1",
      "Mode 2",
      "Mode 3",
      "Mode 4",
      "Mode 5",
      "Module 1",
      "Module 2",
      "Module 3",
      "Module 4",
      "Module 5",
      "Module 6",
      "Module 7",
      "Module 8",
      "360",
      "Slant",
      "Triangle",
      "Shift",
      "Break",
      "Lunge",
      "Spear",
      "Down",
      "Jelly",
      "Shake"
   };

   void context(Object var1, Object var2);

   void swing(PoseStack var1, String var2, boolean var3, float var4, mo.t var5);

   void spin(PoseStack var1, String var2, double var3);

   void resetCycle();

   void reset();

   @Override
   default void close() {
      this.reset();
   }

   record t(float legacyStrength, float strength, float angle, float turn, float down, float distance, boolean smooth, float smoothAmount, float curve) {
   }
}
