package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.rc;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.List;
import net.minecraft.world.InteractionHand;

public final class o9 extends Module {
   public static final double K = 0.1;
   public static final double J = 2.0;
   private static final int r = 2;
   private final o9.d i = this.S(b(29135, 21322), b(29125, -22753));
   private final o9.d N = this.S(b(29128, 11640), b(29124, 3720));
   private final z O = this.y(b(29139, 15672), b(29129, -378), b(29130, 19789), 1.0, 0.25, 3.0, 0.25);
   private static o9 R;
   private static  String[] a;
   private static  String[] b;

   public o9() {
      super(b(29138, 17761), b(29131, -3338), Category.VISUALS, -1);
      R = this;
   }

   public static o9 d() {
      return R;
   }

   public List<p<?>> S() {
      return List.of(this.O);
   }

   public List<p<?>> N() {
      return this.i.settings();
   }

   public List<p<?>> g() {
      return this.N.settings();
   }

   public int S(int var1) {
      int var10000 = (wm.h ? 1 : 0);
      double var3 = this.O.getValue();
      boolean var2 = (boolean)(var10000 != 0);
      double var7;
      var10000 = (var7 = var3 - 1.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      if (!var2) {
         if (var10000 == 0) {
            return var1;
         }

         var10000 = 2;
      }

      return Math.max(var10000, (int)Math.round(var1 / var3));
   }

   private o9.d Y(InteractionHand var1) {
      return var1 == InteractionHand.OFF_HAND ? this.N : this.i;
   }

   public void y(PoseStack var1, InteractionHand var2, boolean var3) {
      boolean var10000 = wm.h;
      o9.d var5 = this.Y(var2);
      boolean var4 = var10000;
      byte var10001 = (byte)(var3 ? 1 : 0);
      if (!var4) {
         var10001 = (byte)((var3 ? 1 : 0) != 0 ? -1 : 1);
      }

      var1.translate(var10001 * var5.x().getValue(), var5.y().getValue(), var5.z().getValue());
   }

   public void D(PoseStack var1, InteractionHand var2, boolean var3) {
      o9.d var4 = this.Y(var2);
      float var5 = var3 ? -1.0F : 1.0F;
      rc.q(var1, Axis.XP.rotationDegrees(var4.pitch().getValue().floatValue()));
      rc.q(var1, Axis.YP.rotationDegrees(var5 * var4.yaw().getValue().floatValue()));
      rc.q(var1, Axis.ZP.rotationDegrees(var5 * var4.roll().getValue().floatValue()));
      float var6 = var4.scale().getValue().floatValue();
      var1.scale(var6, var6, var6);
   }

   public void K(PoseStack var1, InteractionHand var2, boolean var3) {
      boolean var4 = wm.h;
      byte var10000 = (byte)(var3 ? 1 : 0);
      if (!var4) {
         var10000 = (byte)((var3 ? 1 : 0) != 0 ? 6 : -6);
      }

      float var5 = var10000 / 16.0F;
      float var6 = 0.75F;
      var1.translate(var5, var6, 0.0F);
      this.D(var1, var2, (boolean)var3);
      var1.translate(-var5, -var6, 0.0F);
   }

   public double Z(InteractionHand var1) {
      return this.Y(var1).scale().getValue();
   }

   public double F(InteractionHand var1) {
      return this.Y(var1).x().getValue();
   }

   public double B(InteractionHand var1) {
      return this.Y(var1).y().getValue();
   }

   public void w(InteractionHand var1, double var2, double var4) {
      o9.d var6 = this.Y(var1);
      var6.x().Q(var2);
      var6.y().Q(var4);
   }

   public void b(InteractionHand var1, double var2) {
      o9.d var4 = this.Y(var1);
      var4.scale().Q(var4.scale().getValue() + var2 * 0.05);
   }

   public void X(InteractionHand var1) {
      boolean var10000 = wm.h;
      o9.d var3 = this.Y(var1);
      boolean var2 = var10000;

      for (z var5 : List.of(var3.scale(), var3.x(), var3.y(), var3.z())) {
         var5.K();
         if (var2) {
            break;
         }
      }
   }

   @Override
   public void onEnable() {
      gw.C(b(29121, 9293), b(29133, 24519), this.i.scale().getValue(), this.N.scale().getValue(), this.O.getValue());
   }

   @Override
   public void onDisable() {
      gw.C(b(29121, 9293), b(29127, -16584));
   }

   private o9.d S(String var1, String var2) {
      return new o9.d(
         this.y(var1 + " Scale", b(29134, 22273), "Size of the " + var2 + " item or arm", 1.0, 0.1, 2.0, 0.05),
         this.y(var1 + " X", b(29123, 16206), "Positive moves the " + var2 + " outward", 0.0, -2.5, 2.5, 0.01),
         this.y(var1 + " Y", b(29122, -7910), "Vertical offset of the " + var2, 0.0, -2.0, 2.0, 0.01),
         this.y(var1 + " Z", b(29137, -6953), "Negative moves the " + var2 + " away from you", 0.0, -2.0, 1.0, 0.01),
         this.y(var1 + " Pitch", b(29132, 4186), "Tilt of the " + var2 + " item", 0.0, -180.0, 180.0, 1.0),
         this.y(var1 + " Yaw", b(29126, 3667), "Turn of the " + var2 + " item", 0.0, -180.0, 180.0, 1.0),
         this.y(var1 + " Roll", b(29120, -6896), "Roll of the " + var2 + " item", 0.0, -180.0, 180.0, 1.0)
      );
   }

   private z y(String var1, String var2, String var3, double var4, double var6, double var8, double var10) {
      z var12 = this.addSetting(new z(var1, var3, var4, var6, var8, var10));
      var12.R(var2);
      return var12;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private record d(z scale, z x, z y, z z, z pitch, z yaw, z roll) {
      List<p<?>> settings() {
         return List.of(this.scale, this.x, this.y, this.z, this.pitch, this.yaw, this.roll);
      }
   }
}
