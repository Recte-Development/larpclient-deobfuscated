package com.larpclient.module;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class e {
   public float N;
   public float X;

   public e(float var1, float var2) {
      this.N = var1;
      this.X = var2;
   }

   public e U() {
      return new e(this.N, this.X);
   }

   public float a(e var1) {
      return Math.abs(Mth.wrapDegrees(this.N - var1.N)) + Math.abs(Mth.wrapDegrees(this.X - var1.X));
   }

   public Vec3 L() {
      return j.A(this.N, this.X);
   }

   @Override
   public String toString() {
      return "Rotation(yaw=" + this.N + ", pitch=" + this.X + ")";
   }
}
