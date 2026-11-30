package com.larpclient;

import com.larpclient.module.Module;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;

public final class m4 {
   private m4() {
   }

   public static String F(Packet<?> var0) {
      int var1;
      String var9;
      label36: {
         Object var3 = var0;
         var1 = kf.Q;
         var10000 = var3;
         if (var1 == 0) {
            switch (var3) {
               case Object var10000:
                  break;
               case ServerboundChatCommandSignedPacket var6:
                  var9 = var6.command();
                  break label36;
               case ServerboundChatPacket var7:
                  ServerboundChatPacket var10 = var7;
                  if (var1 == 0) {
                     if (!var7.message().strip().startsWith("/")) {
                        var9 = null;
                        break label36;
                     }

                     var10 = var7;
                  }

                  var9 = var10.message();
                  break label36;
               default:
                  var9 = null;
                  break label36;
            }
         }

         ServerboundChatCommandPacket var5 = (ServerboundChatCommandPacket)var10000;
         var9 = var5.command();
      }

      String var2 = var9;
      var9 = var2;
      if (var1 == 0) {
         var9 = kf.n(var2) ? var2 : null;
      }

      if (Module.Z) {
         kf.Q = ++var1;
      }

      return var9;
   }
}
