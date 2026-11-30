package com.larpclient.loader.features.q3;

import com.larpclient.gw;
import com.larpclient.loader.fl;
import com.larpclient.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class r5 implements fl {
   private com.larpclient.loader.fl.f x;
   private Module B;
   private Minecraft T;
   private Object v;
   private Object u;
   private Object F;
   private final com.larpclient.rh.r d = new com.larpclient.rh.r();
   private int b;
   private static  String[] a;
   private static  String[] c;

   public void attach(com.larpclient.loader.fl.f var1) {
      this.x = var1;
      this.B = var1.module();
      this.T = Minecraft.getInstance();
   }

   public int pendingSlot() {
      boolean var1 = iq.Mk;
      r5 var10000 = this;
      if (!var1) {
         if (!this.d.P()) {
            return 0;
         }

         var10000 = this;
      }

      return var10000.b;
   }

   public void enable() {
      boolean var1 = iq.Mk;
      this.disable();
      if (!var1) {
         label20:
         if (this.x.inGame()) {
            r5 var10000 = this;
            if (!var1) {
               if (this.T.player.connection == null) {
                  break label20;
               }

               this.v = this.T.player;
               this.u = this.T.level;
               this.F = this.T.player.connection;
               this.b = this.x.homeSlot();
               this.d.q(this.b, System.nanoTime());
               var10000 = this;
            }

            var10000.T.player.connection.sendCommand("delhome " + this.b);
            gw.a("HomeMacro", "Delete sent for home {}; replacement waits one second", new Object[]{this.b});
            return;
         }

         this.B.disable();
      }
   }

   public void tick() {
      boolean var1 = iq.Mk;
      r5 var10000 = this;
      if (!var1) {
         if (!this.d.P()) {
            return;
         }

         var10000 = this;
      }

      label46:
      if (!var1) {
         if (var10000.x.inGame()) {
            var10000 = this;
            if (var1) {
               break label46;
            }

            if (this.T.player == this.v) {
               var10000 = this;
               if (var1) {
                  break label46;
               }

               if (this.T.level == this.u) {
                  var10000 = this;
                  if (var1) {
                     break label46;
                  }

                  label53:
                  if (this.T.player.connection == this.F) {
                     var10000 = this;
                     if (!var1) {
                        if (!this.T.player.isAlive()) {
                           break label53;
                        }

                        var10000 = this;
                     }

                     int var2 = var10000.d.s(System.nanoTime());
                     if (!var1) {
                        if (var2 == 0) {
                           return;
                        }

                        this.T.player.connection.sendCommand("sethome " + this.b);
                        if (var1) {
                           return;
                        }
                     }

                     if (this.x.feedback()) {
                        this.T.gui.chatListener().handleSystemMessage(Component.literal("[LARP] Home " + this.b + " replacement command sent."), false);
                     }

                     gw.a("HomeMacro", "Replacement command sent for home {}", new Object[]{this.b});
                     this.B.disable();
                     return;
                  }
               }
            }
         }

         gw.a("HomeMacro", "Replacement cancelled because the active session changed", new Object[0]);
         var10000 = this;
      }

      var10000.B.disable();
   }

   public void disable() {
      this.d.R();
      this.b = 0;
      this.v = this.u = this.F = null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
