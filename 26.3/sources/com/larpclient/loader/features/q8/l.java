package com.larpclient.loader.features.q8;

import com.larpclient.sd;
import com.larpclient.loader.p7;
import java.nio.ByteBuffer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class l implements p7 {
   private final j7 v = new j7();
   private final mh m = new mh();
   private Vec3 L = Vec3.ZERO;

   public j7 N() {
      return this.v;
   }

   public mh O() {
      return this.m;
   }

   public void clear() {
      this.v.H();
      this.m.W();
      this.L = Vec3.ZERO;
   }

   public void clearSnowfall() {
      this.v.H();
   }

   public void clearTrail() {
      this.m.W();
   }

   public void feet(Vec3 var1) {
      this.L = var1;
   }

   public void footsteps(Vec3 var1, boolean var2, double var3, double var5) {
      this.m.x(var1, var2, var3, var5);
   }

   public void snowfall(Vec3 var1, double var2, double var4, double var6, int var8, ClientLevel var9) {
      int var11 = 0;
      this.v.A(var1, new com.larpclient.loader.features.q8.j7.j(var2, var4, var6, var8), (var1x, var2x) -> {
         int var3 = __$h.e;
         ClientLevel var10000 = var9;
         if (var3 == 0) {
            if (!var9.hasChunk(var1x >> 4, var2x >> 4)) {
               return com.larpclient.loader.features.q8.j7.x.UNAVAILABLE;
            }

            var10000 = var9;
         }

         BlockPos var5;
         double var12;
         label25: {
            label24: {
               int var4x = var10000.getHeight(Types.MOTION_BLOCKING, var1x, var2x) - 1;
               var5 = new BlockPos(var1x, var4x, var2x);
               BlockState var6x = var9.getBlockState(var5);
               VoxelShape var7 = var6x.getCollisionShape(var9, var5);
               var11 = var4x;
               boolean var10001 = var7.isEmpty();
               if (var3 == 0) {
                  if (var10001) {
                     break label24;
                  }

                  var10001 = var6x.getFluidState().isEmpty();
               }

               if (var10001) {
                  var12 = var7.max(Axis.Y);
                  break label25;
               }
            }

            var12 = 1.0;
         }

         double var8x = var11 + var12;
         int var10 = var9.getMaxLocalRawBrightness(var5.above());
         return new com.larpclient.loader.features.q8.j7.x(var8x, var10 / 15.0);
      });
   }

   public void prepare(Vec3 var1, float var2) {
      this.v.v(var1, var2);
   }

   public boolean prepared() {
      int var1 = __$h.e;
      int var10000 = this.v.H$I();
      if (var1 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public void render(sd var1) {
      this.v.W(var1);
   }

   public void writeTrail(ByteBuffer var1, Vec3 var2, double var3, double var5, boolean var7) {
      this.m.S(var1, var2, this.L, var3, var5, var7);
   }
}
