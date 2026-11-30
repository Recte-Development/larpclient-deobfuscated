package com.larpclient;

import com.larpclient.module.Module;

public record pb(int legs, int hip, int tip, float glow, float length, float thickness) {
   public static final int RIGHT = 1;
   public static final int LEFT = 2;
   public static int z;

   public pb(int legs, int hip, int tip, float glow, float length, float thickness) {
      this.legs = legs;
      this.hip = hip;
      this.tip = tip;
      int var10000 = z;
      this.glow = glow;
      this.length = length;
      int var7 = var10000;
      this.thickness = thickness;
      if (Module.Z) {
         z = ++var7;
      }
   }

   public boolean right() {
      int var1 = z;
      int var10000 = this.legs;
      if (var1 == 0) {
         var10000 = (this.legs & 1) != 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public boolean left() {
      int var1 = z;
      int var10000 = this.legs;
      if (var1 == 0) {
         var10000 = (this.legs & 2) != 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }
}
