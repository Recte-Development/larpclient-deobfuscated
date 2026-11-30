package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.nb;
import com.larpclient.loader.features.q8.m8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;

public final class d6 extends Module {
   private static  boolean W;
   private static Supplier<nb> q;
   private static Supplier<nb> U;
   static final int B = 5;
   private static  Pattern g;
   private static d6 S;
   private final vp[] D = this.V();
   private final i r = this.addSetting(new i("Order", "Which message to use when you have several", "Random", "Random", "In Order"));
   private final z f = this.addSetting(new z("Delay", "Wait this long after the kill before sending", 0.5, 0.0, 5.0, 0.1).P("s"));
   private final z V = this.addSetting(new z("Cooldown", "Kills within this time of your last message get no message", 3.0, 1.0, 30.0, 0.5).P("s"));
   private final nb Q;
   private final nb.j M;
   private static  String[] a;
   private static  String[] b;

   public d6() {
      super("Auto GG", "Sends a chat message or command of your choice when you kill a player", Category.PLAYER, -1);
      this.Q = W ? null : new m8();
      this.M = new d6.r();
      S = this;
      this.r.N(() -> {
         boolean var1 = w8.S;
         int var10000 = this.Q().size();
         if (!var1) {
            var10000 = var10000 > 1 ? 1 : 0;
         }

         return (boolean)(var10000 != 0);
      });
   }

   public static boolean s(String var0) {
      return g.matcher(var0).find();
   }

   private vp[] V() {
      com.larpclient.module.vp[] var6 = null;
      boolean var10000 = w8.S;
      vp[] var2 = new vp[5];
      var2[0] = this.addSetting(new vp("Message", "Sent after a kill. {player} becomes their name. Start with / to run a command. /pay is not allowed.", "gg {player}").z("gg {player}").u(d6::s, "Auto GG cannot send /pay"));
      boolean var1 = var10000;
      int var3 = 1;

      while (true) {
         if (var3 < 5) {
            var6 = var2;
            if (var1) {
               break;
            }

            vp var4 = var2[var3 - 1];
            vp var5 = this.addSetting(new vp("Message " + (var3 + 1), "Another message to mix in. Leave empty to skip.", "").z("Optional").u(d6::s, "Auto GG cannot send /pay"));
            var5.N(() -> {
               boolean var2x = w8.S;
               boolean var10000x = var4.getValue().isBlank();
               if (!var2x) {
                  if (var10000x) {
                     var10000x = var5.getValue().isBlank();
                     if (var2x) {
                        return var10000x;
                     }

                     if (var10000x) {
                        return false;
                     }
                  }

                  var10000x = true;
               }

               return var10000x;
            });
            var2[var3] = var5;
            var3++;
            if (!var1) {
               continue;
            }
         }

         var6 = var2;
         break;
      }

      return var6;
   }

   public static d6 v() {
      return S;
   }

   public List<p<?>> H() {
      ArrayList var1 = new ArrayList<>(Arrays.asList(this.D));
      var1.add(this.r);
      return var1;
   }

   public List<p<?>> R() {
      return List.of(this.f, this.V);
   }

   @Override
   public List<String> getSearchAliases() {
      return List.of("Kill Message", "Kill Say", "Chat");
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   private List<String> Q() {
      return Arrays.stream(this.D).map(p::getValue).filter(var0 -> {
         boolean var1 = w8.S;
         boolean var10000 = var0.isBlank();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      }).toList();
   }

   @Override
   public void onEnable() {
      gw.C("AutoGG", "Enabled: {} message(s), server-confirmed kills only", this.Q().size());
   }

   @Override
   public void onDisable() {
      boolean var10000 = w8.S;
      nb var2 = this.t();
      boolean var1 = var10000;
      nb var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   public void x(ClientboundDamageEventPacket var1) {
      boolean var2 = w8.S;
      d6 var10000 = this;
      if (!var2) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      nb var3 = var10000.S();
      nb var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.damage(var1);
   }

   public void W(ClientboundEntityEventPacket var1) {
      boolean var2 = w8.S;
      d6 var10000 = this;
      if (!var2) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.isInGame()) {
            return;
         }

         var10000 = this;
      }

      nb var3 = var10000.S();
      nb var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.entityEvent(var1, this.M);
   }

   @Override
   public void onTick() {
      boolean var10000 = w8.S;
      nb var2 = this.S();
      boolean var1 = var10000;
      nb var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.M);
   }

   private nb S() {
      boolean var1 = w8.S;
      nb var2;
      if (W) {
         var2 = q;
         if (!var1) {
            if (q == null) {
               return null;
            }

            var2 = q.get();
         }

         var2 = var2;
      } else {
         var2 = this.Q;
      }

      return var2;
   }

   private nb t() {
      boolean var1 = w8.S;
      nb var2;
      if (W) {
         var2 = U;
         if (!var1) {
            if (U == null) {
               return null;
            }

            var2 = U.get();
         }

         var2 = var2;
      } else {
         var2 = this.Q;
      }

      return var2;
   }

   public static void H(Supplier<nb> var0, Supplier<nb> var1) {
      if (!W) {
         throw new IllegalStateException("The streamed Auto GG host requires its bootstrap marker");
      }

      q = Objects.requireNonNull(var0);
      U = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class r implements nb.j {
      private static  String a;

      @Override
      public List<String> templates() {
         return d6.this.Q();
      }

      @Override
      public boolean random() {
         return d6.this.r.b(a);
      }

      @Override
      public double delay() {
         return d6.this.f.getValue();
      }

      @Override
      public double cooldown() {
         return d6.this.V.getValue();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }
}
