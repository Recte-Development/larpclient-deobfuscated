package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.pc;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public final class xq extends Module {
   private static volatile xq a;
   private static  boolean T;
   private static Supplier<pc> J;
   public final com.larpclient.module.q R = this.addSetting(new com.larpclient.module.q(b(-30827, 23022), b(-30824, 23993), false));
   private static  String[] b;
   private static  String[] c;

   public xq() {
      super(b(-30830, -5703), b(-30823, -28654), Category.RENDER, -1);
      a = this;
      this.R.h(var0 -> gw.C(b(-30826, 18535), b(-30821, 18317), N(var0)));
   }

   @Override
   public List<String> getSearchAliases() {
      return List.of(b(-30818, 13734), b(-30820, 25441), b(-30817, 12188));
   }

   public static boolean b(AvatarRenderState var0) {
      com.larpclient.loader.pc var7 = null;
      xq var2 = a;
      boolean var1 = wm.h;
      xq var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var5 = var10000.isOperational();
      if (!var1) {
         if (!var5) {
            return false;
         }

         var5 = T;
      }

      label41:
      if (var5) {
         Object var6 = J;
         if (!var1) {
            if (J == null) {
               var7 = null;
               break label41;
            }

            var6 = J.get();
         }

         var7 = (pc)var6;
      } else {
         var7 = com.larpclient.loader.features.qa.q.R;
      }

      pc var3 = var7;
      if (var3 == null) {
         return false;
      }

      LocalPlayer var4 = var2.getPlayer();
      boolean var10001 = var2.R.getValue();
      if (var4 != null) {
         if (var1) {
            return var3.hides(var10001, (boolean)(var0.id != 0));
         }

         if (var0.id == var4.getId()) {
            return var3.hides(var10001, true);
         }
      }

      return var3.hides(var10001, false);
   }

   public static void H(Supplier<pc> var0) {
      if (!T) {
         throw new IllegalStateException(b(-30828, -13285));
      }

      J = Objects.requireNonNull(var0);
   }

   @Override
   public void onEnable() {
      gw.C(b(-30825, -6450), b(-30831, -24709), N(this.R.getValue()));
   }

   private static String N(boolean var0) {
      return var0 ? b(-30822, 18017) : b(-30829, 21403);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
