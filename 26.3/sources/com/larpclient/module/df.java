package com.larpclient.module;

import com.larpclient.gw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

public final class df extends Module {
   private static df a;
   private final z A = this.addSetting(new z("Delay", "Seconds to wait before reconnecting", 3.5, 0.0, 60.0, 0.1));
   private ServerAddress Y;
   private ServerData r;
   private Screen z;
   private long P = -1L;
   private boolean J;
   private static  String[] b;
   private static  String[] c;

   public df() {
      super("Auto Reconnect", "Joins the server again if you get disconnected", Category.PLAYER, -1);
      a = this;
   }

   public static void X(ServerAddress var0, ServerData var1) {
      df var2 = a;
      if (var2 != null && var0 != null && var1 != null) {
         var2.Y = var0;
         var2.r = var1;
      }
   }

   public static void c(Minecraft var0) {
      df var2 = a;
      boolean var1 = w8.S;
      df var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      var10000.i(var0);
   }

   private void i(Minecraft var1) {
      boolean var2 = w8.S;
      df var10000 = this;
      if (!var2) {
         if (this.isOperational()) {
            Screen var3;
            label66: {
               label73: {
                  var3 = var1.gui.screen();
                  if (!var2) {
                     if (var3 == this.z) {
                        break label66;
                     }

                     var10000 = this;
                     if (var2) {
                        break label73;
                     }

                     this.z = var3;
                  }

                  if (!(var3 instanceof DisconnectedScreen)) {
                     break label66;
                  }

                  var10000 = this;
               }

               var10000.s();
            }

            ServerData var4 = var1.getCurrentServer();
            if (var4 != null && var1.getConnection() != null) {
               X(ServerAddress.parseString(var4.ip), var4);
               this.s();
            }

            if (var3 instanceof DisconnectedScreen) {
               var10000 = this;
               if (!var2) {
                  if (this.Y == null) {
                     return;
                  }

                  var10000 = this;
               }

               if (!var2) {
                  if (var10000.r == null) {
                     return;
                  }

                  var10000 = this;
               }

               if (!var10000.J) {
                  long var5 = System.currentTimeMillis();
                  long var9 = this.P;
                  if (!var2) {
                     if (this.P < 0L) {
                        this.P = var5;
                     }

                     var9 = var5 - this.P;
                  }

                  if (var9 < (long)(this.A.getValue() * 1000.0)) {
                     return;
                  }

                  this.J = true;
                  gw.C("AutoReconnect", "Reconnecting to {}", this.r.ip);
                  ConnectScreen.startConnecting(var3, var1, this.Y, this.r, false, null);
                  return;
               }
            }

            return;
         }

         this.z = null;
         var10000 = this;
      }

      var10000.s();
   }

   private void s() {
      this.P = -1L;
      this.J = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
