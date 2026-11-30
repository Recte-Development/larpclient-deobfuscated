package com.larpclient.module;

import com.larpclient.loader.pb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.chat.numbers.BlankFormat;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.ScoreAccess;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.criteria.ObjectiveCriteria;
import net.minecraft.world.scores.criteria.ObjectiveCriteria.RenderType;

public final class ww extends Module {
   private static  String u;
   private static  String q;
   private static  String I;
   private static  boolean a;
   private static Supplier<pb> o;
   private final vp O = this.addSetting(f(b(-7458, 13102), b(-7480, 26383)));
   private final com.larpclient.module.q p = this.addSetting(new com.larpclient.module.q(b(-7478, 6716), b(-7468, -16777), true));
   private final vp W = this.addSetting(f(b(-7488, 9002), b(-7479, -23803)));
   private final com.larpclient.module.q S = this.addSetting(new com.larpclient.module.q(b(-7461, -17171), b(-7467, 3813), true));
   private final vp J = this.addSetting(f(b(-7482, -27930), b(-7463, -30232)));
   private final com.larpclient.module.q t = this.addSetting(new com.larpclient.module.q(b(-7459, -32226), b(-7472, -18599), true));
   private final vp T = this.addSetting(f(b(-7466, 10105), b(-7457, -31042)));
   private final com.larpclient.module.q c = this.addSetting(new com.larpclient.module.q(b(-7465, -24072), b(-7462, 10710), true));
   private final vp C = this.addSetting(f(b(-7484, -26348), b(-7487, 16088)));
   private final com.larpclient.module.q M = this.addSetting(new com.larpclient.module.q(b(-7486, 8385), b(-7440, 23619), true));
   private final vp r = this.addSetting(f(b(-7473, 348), b(-7474, 12420)));
   private final List<String> V = new ArrayList<>();
   private Objective P;
   private long L;
   private static  String[] b;
   private static  String[] d;

   public ww() {
      super(b(-7470, 17148), b(-7475, 15519), Category.PLAYER, -1);
      this.W.N(this.p::getValue);
      this.J.N(this.S::getValue);
      this.T.N(this.t::getValue);
      this.C.N(this.c::getValue);
      this.r.N(this.M::getValue);
   }

   private static vp f(String var0, String var1) {
      return new vp(var0, var1, b(-7485, 4517)).z(b(-7464, 13549));
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   @Override
   public void onEnable() {
      this.L = 0L;
      this.T();
   }

   @Override
   public void onDisable() {
      boolean var1 = w8.S;
      ClientLevel var2 = getMc().level;
      if (!var1) {
         if (var2 != null) {
            Scoreboard var3 = var2.getScoreboard();
            this.b(var3);
            g(var3);
            var3.setDisplayObjective(DisplaySlot.SIDEBAR, this.P == null ? null : var3.getObjective(this.P.getName()));
         }

         this.V.clear();
         this.P = null;
      }
   }

   @Override
   public void onTick() {
      boolean var1 = w8.S;
      long var2 = System.currentTimeMillis();
      if (!var1) {
         if (var2 - this.L < 1000L) {
            return;
         }

         this.L = var2;
         this.T();
      }
   }

   private void T() {
      boolean var10000 = w8.S;
      ClientLevel var2 = getMc().level;
      boolean var1 = var10000;
      if (var2 != null) {
         pb var3 = H();
         if (var3 != null) {
            Scoreboard var4 = var2.getScoreboard();
            Objective var5 = var4.getDisplayObjective(DisplaySlot.SIDEBAR);
            if (!var1) {
               if (var5 != null && !b(-7483, -11690).equals(var5.getName())) {
                  this.P = var5;
               }

               this.b(var4);
               g(var4);
            }

            Objective var6 = var4.addObjective(b(-7483, -11690), ObjectiveCriteria.DUMMY, H(this.O.getValue()), RenderType.INTEGER, false, BlankFormat.INSTANCE);
            var4.setDisplayObjective(DisplaySlot.SIDEBAR, var6);
            List var7 = var3.lines(
               new pb.e(
                  this.p.getValue(),
                  this.W.getValue(),
                  this.S.getValue(),
                  this.J.getValue(),
                  this.t.getValue(),
                  this.T.getValue(),
                  this.c.getValue(),
                  this.C.getValue(),
                  this.M.getValue(),
                  this.r.getValue()
               )
            );
            int var8 = 0;

            while (var8 < var7.size()) {
               String var9 = "larpclient_sb_" + var8;
               this.V.add(var9);
               PlayerTeam var10 = var4.getPlayerTeam(var9);
               PlayerTeam var14 = var10;
               if (!var1) {
                  if (var10 != null) {
                     var4.removePlayerTeam(var10);
                  }

                  var14 = var4.addPlayerTeam(var9);
               }

               PlayerTeam var11 = var14;
               var11.setPlayerPrefix((Component)var7.get(var8));
               String var12 = "§" + Integer.toHexString(var8);
               ScoreAccess var13 = var4.getOrCreatePlayerScore(ScoreHolder.forNameOnly(var12), var6);
               var13.set(var7.size() - var8);
               var13.numberFormatOverride(BlankFormat.INSTANCE);
               var4.addPlayerToTeam(var12, var11);
               var8++;
               if (var1) {
                  break;
               }
            }
         }
      }
   }

   private void b(Scoreboard var1) {
      boolean var10000 = w8.S;
      Iterator var3 = this.V.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            if (var2) {
               break;
            }

            PlayerTeam var5 = var1.getPlayerTeam(var4);
            if (var5 != null) {
               var1.removePlayerTeam(var5);
            }

            if (!var2) {
               continue;
            }
         }

         this.V.clear();
         break;
      }
   }

   private static void g(Scoreboard var0) {
      Objective var1 = var0.getObjective(b(-7471, 28764));
      if (var1 != null) {
         var0.removeObjective(var1);
      }
   }

   public static pb H() {
      boolean var0 = w8.S;
      pb var1;
      if (a) {
         var1 = o;
         if (!var0) {
            if (o == null) {
               return null;
            }

            var1 = o.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.qa.t.p;
      }

      return var1;
   }

   public static void J(Supplier<pb> var0) {
      if (!a) {
         throw new IllegalStateException(b(-7469, -6442));
      }

      o = Objects.requireNonNull(var0);
   }

   private static Component H(String var0) {
      boolean var1 = w8.S;
      String var10000 = var0;
      if (!var1) {
         var10000 = var0 == null ? "" : var0;
      }

      return Component.literal(var10000).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(16777215)));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
