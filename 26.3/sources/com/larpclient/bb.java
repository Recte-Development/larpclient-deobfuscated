package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.dz;
import com.larpclient.module.w2;
import com.larpclient.module.wt;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.phys.Vec3;

public final class bb {
   private static  String a;

   private bb() {
   }

   public static List<Module> m() {
      int var10000 = gw.v;
      com.larpclient.loader.pv var1 = com.larpclient.loader.pv.Z();
      int var0 = var10000;
      com.larpclient.loader.pv var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return List.of();
         }

         var2 = var1;
      }

      return var2.E();
   }

   public static Module G(String var0) {
      int var10000 = gw.v;
      com.larpclient.loader.pv var2 = com.larpclient.loader.pv.Z();
      int var1 = var10000;
      com.larpclient.loader.pv var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.A(var0);
   }

   public static boolean r(Screen var0) {
      return false;
   }

   public static boolean g() {
      return wt.q();
   }

   public static int w() {
      return wt.Z();
   }

   public static boolean H() {
      int var10000 = gw.v;
      w2 var1 = w2.p();
      int var0 = var10000;
      w2 var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.isOperational();
      return var0 != 0 ? var3 : var3;
   }

   public static boolean k() {
      return w2.p().l();
   }

   public static boolean M() {
      return w2.p().t();
   }

   public static boolean B(Module var0) {
      return w2.u.contains(var0.getClass());
   }

   public static boolean O(Module var0) {
      return w2.k.contains(var0.getClass());
   }

   public static void K() {
   }

   public static void B() {
   }

   public static void I(String var0, String var1, int var2) {
      t.i().H(var0, var1, t.c.m, var2);
   }

   public static void V(String var0, String var1, String var2, long var3) {
      t.i().p(var0, var1, t.c.valueOf(var2), var3);
   }

   public static boolean O() {
      return dz.p() != null;
   }

   public static void x(PoseStack var0, g6 var1, Vec3 var2) {
      int var10000 = gw.v;
      dz var4 = dz.p$dz();
      int var3 = var10000;
      dz var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.V(var0, var1, var2);
   }

   public static void E(String var0) {
      t.i().p(a, var0, t.c.m, 10000L);
      s1.u();
   }

   public static void C(String var0, String var1) {
      t.i().i(var0, var1, t.c.L);
   }

   public static void F(String var0, String var1) {
      t.i().i(var0, var1, t.c.m);
   }

   public static void J(String var0, String var1) {
      t.i().i(var0, var1, t.c.O);
   }

   public static void J(String var0) {
      t.i().U(var0);
   }

   public static void U(String var0, String var1, String var2, long var3) {
      t.i().H(var0, var1, t.c.valueOf(var2), var3);
   }

   public static PlayerSkin D(UUID var0, PlayerSkin var1) {
      return s9.i(var0, var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
