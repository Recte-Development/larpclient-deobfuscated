package com.larpclient.loader;

import com.larpclient.sd;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;

public interface fm extends AutoCloseable {
   double L = 8.0;
   List<String> K = List.of(
      "Ripple", "Shockwave", "Rune", "Bloom", "Corona", "Vortex", "Spectrum", "Cloud", "End Rod", "Crit", "Flame", "Soul Flame", "Happy Villager"
   );

   static int j(String var0) {
      int var10000 = fw.x;
      int var2 = K.indexOf(var0);
      int var1 = var10000;
      var10000 = var2;
      if (var1 == 0) {
         if (var2 < 0) {
            return -1;
         }

         var10000 = var2;
      }

      if (var1 != 0) {
         return var10000;
      } else {
         return var10000 < 7 ? var2 : -1;
      }
   }

   static boolean a(String var0) {
      int var1 = fw.x;
      int var10000 = K.indexOf(var0);
      if (var1 == 0) {
         var10000 = var10000 >= 7 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   static boolean c(String var0) {
      return K.contains(var0);
   }

   void clear();

   void clearEffects();

   void prepare(fm.b var1, boolean var2);

   void groundJump(fm.b var1, ClientLevel var2, LocalPlayer var3, boolean var4);

   void afterMovement(fm.b var1, ClientLevel var2, LocalPlayer var3, boolean var4);

   boolean glowing();

   void render(sd var1, boolean var2);

   RenderType circleType(int var1, boolean var2);

   boolean drawCircle(PreparedRenderType var1, ExecuteInfo var2);

   @Override
   default void close() {
      this.clear();
   }

   record b(
      String mode,
      String trigger,
      double radius,
      double duration,
      double wave,
      double thickness,
      String theme,
      int color,
      double opacity,
      double glow,
      int circleColor,
      int circleColor2,
      double circleSize,
      double circleDuration,
      boolean circleWalls,
      double particleRadius,
      int points,
      boolean sprinting
   ) {
   }
}
