package com.larpclient;

import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.NativeImage;
import java.util.UUID;
import net.minecraft.resources.Identifier;

public final class k {
   public static k.m q;

   public static k.m W(UUID var0, UUID var1) {
      return var1.equals(var0) ? q : null;
   }

   public static k.m R(String var0, go var1, NativeImage var2, NativeImage var3) {
      return new k.m(mw.N(var0 + "/skin", var2), mw.N(var0 + "/cape", var3), var1.slim(), var1.hideCape(), var1.name(), var1.cosmetics());
   }

   public static void e() {
      label13: {
         boolean var0 = h2.B;
         k.m var10000 = q;
         if (!var0) {
            if (q == null) {
               break label13;
            }

            var10000 = q;
         }

         var10000.close();
      }

      q = null;
   }

   private k() {
   }

   public record m(Identifier skin, Identifier cape, boolean slim, boolean hideCape, String name, JsonObject cosmetics) {
      void close() {
         mw.h(this.skin);
         mw.h(this.cape);
      }
   }
}
