package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.pt;
import com.larpclient.rt;
import com.larpclient.loader.nb;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class m8 implements nb {
   private final rt u = new rt();
   private final _l l = new _l();
   private int A = -1;
   private static  String[] a;
   private static  String[] b;

   public void clear() {
      this.u.w();
      this.l.G();
   }

   public void damage(ClientboundDamageEventPacket var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      Entity var4 = var3.level.getEntity(var1.entityId());
      Entity var5 = var4;
      if (var2 == 0) {
         if (!(var4 instanceof Player)) {
            return;
         }

         var5 = var4;
      }

      if (var5 != var3.player) {
         rt var6 = this.u;
         int var10002 = var1.sourceCauseId();
         if (var2 == 0) {
            var10002 = var10002 == var3.player.getId() ? 1 : 0;
         }

         var6.N(var4, (var10002 != 0), pt.i());
      }
   }

   public void entityEvent(ClientboundEntityEventPacket var1, com.larpclient.loader.nb.j var2) {
      m8 var10 = null;
      int var10000 = __$h.e;
      Minecraft var4 = Minecraft.getInstance();
      int var3 = var10000;
      Entity var6 = var1.getEntity(var4.level);
      Entity var7 = var6;
      if (var3 == 0) {
         if (!(var6 instanceof Player)) {
            return;
         }

         var7 = var6;
      }

      Player var5 = (Player)var7;
      if (var5 != var4.player) {
         ClientboundEntityEventPacket var8 = var1;
         if (var3 == 0) {
            if (var1.getEventId() == 35) {
               this.u.D(var5);
               return;
            }

            var8 = var1;
         }

         label45: {
            byte var9 = var8.getEventId();
            if (var3 == 0) {
               if (var9 != 3) {
                  return;
               }

               var10 = this;
               if (var3 != 0) {
                  break label45;
               }

               var9 = (byte)(this.u.I(var5, pt.i()) ? 1 : 0);
            }

            if (var9 == 0) {
               return;
            }

            var10 = this;
         }

         var10.d(var5.getGameProfile().name(), var2);
      }
   }

   private void d(String var1, com.larpclient.loader.nb.j var2) {
      int var3 = __$h.e;
      double var4 = pt.i();
      if (var3 == 0) {
         if (this.l.X(var4)) {
            List var6 = var2.templates();
            if (var3 == 0) {
               if (var6.isEmpty()) {
                  gw.C("AutoGG", "Killed {}; every message is empty", new Object[]{var1});
                  return;
               }

               this.A = _l.v(var6.size(), this.A, var2.random(), ThreadLocalRandom.current()::nextInt);
            }

            _l.a var7 = _l.e((String)var6.get(this.A), var1);
            if (var3 == 0) {
               if (var7 == null) {
                  gw.C("AutoGG", "Killed {}; message {} has nothing it may send after cleaning (empty or /pay)", new Object[]{var1, this.A + 1});
                  return;
               }

               this.l.y(var7, var4 + var2.delay());
            }

            String var10000 = "AutoGG";
            String var10001 = "Killed {}; {} queued for {}s from now";
            Object[] var10002 = new Object[3];
            Object[] var10003 = var10002;
            byte var10004 = 0;
            String var10005 = var1;
            if (var3 == 0) {
               var10002[0] = var1;
               var10003 = var10002;
               var10004 = 1;
               var10005 = var7.command() ? "command" : "message";
            }

            var10003[var10004] = var10005;
            var10002[2] = var2.delay();
            gw.C(var10000, var10001, var10002);
            return;
         }

         gw.C("AutoGG", "Killed {}; no message because one is waiting or the cooldown is running", new Object[]{var1});
      }
   }

   public void tick(com.larpclient.loader.nb.j var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      double var4 = pt.i();
      this.u.l(var4, var1x -> {
         int var2x = __$h.e;
         Entity var10000x = (Entity)var1x;
         if (var2x == 0) {
            if (!(var1x instanceof Entity)) {
               return false;
            }

            var10000x = (Entity)var1x;
         }

         Entity var3x = var10000x;
         var10000x = var3x;
         if (var2x == 0) {
            if (var3x.isRemoved()) {
               return false;
            }

            var10000x = var3x;
         }

         return var10000x.level() == var3.level;
      });
      _l.a var6 = this.l.x(var4, var1.cooldown());
      _l.a var7 = var6;
      if (var2 == 0) {
         if (var6 == null) {
            return;
         }

         var7 = var6;
      }

      label23: {
         if (var7.command()) {
            var3.player.connection.sendCommand(var6.text());
            if (var2 == 0) {
               break label23;
            }
         }

         var3.player.connection.sendChat(var6.text());
      }

      gw.C("AutoGG", "Sent {} ({} characters)", new Object[]{var6.command() ? "command" : "message", var6.text().length()});
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
