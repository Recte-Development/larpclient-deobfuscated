package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.ne;
import com.larpclient.loader.features.q8.jh;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public final class wd extends Module {
   private static  boolean T;
   private static Supplier<ne> N;
   private static Supplier<ne> p;
   private static wd m;
   private final vp W = this.addSetting(u("Friend 1", "Name shown above the friend on your left", "LarpFriend1"));
   private final vp h = this.addSetting(u("Friend 2", "Name shown above the friend on your right", "LarpFriend2"));
   private final i o = this.addSetting(new i("Skin", "Default gives each friend a vanilla skin, Yours dresses them like you, From Names copies the Minecraft account with each friend's name", "Default", "Default", "Yours", "From Names"));
   private final i n = this.addSetting(new i("Behavior", "Follow walks beside you and looks where you look; Stay keeps them where they spawned, facing you", "Follow", "Follow", "Stay"));
   private final z Q = this.addSetting(new z("Spacing", "Blocks between you and each friend", 1.2, 0.8, 3.0, 0.1));
   private final com.larpclient.module.q C = this.addSetting(new com.larpclient.module.q("Copy Sneak", "Friends crouch when you crouch", true));
   private final com.larpclient.module.q V = this.addSetting(new com.larpclient.module.q("Copy Emotes", "Friends play your emote with you; held props come along, the Maybach and boulder stay yours", true));
   private final ne g;
   private final ne.v K;
   private ne S;
   private static  String[] a;
   private static  String[] b;

   public wd() {
      com.larpclient.module.wd var3 = null;
      super("Fake Friends", "Spawns two fake friends beside you that follow you and copy your emotes", Category.PLAYER, -1);
      this.g = T ? null : new jh();
      this.K = new wd.e();
      m = this;
      this.C.N(() -> this.n.b("Follow"));
      this.W.h(var1 -> this.i(0));
      this.h.h(var1 -> this.i(1));
      x1.W(var0 -> {
         wd var2 = m;
         boolean var1 = w8.S;
         Object var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               return false;
            }

            var10000 = var2;
         }

         label42: {
            if (!var1) {
               if (!((wd)var10000).isRuntimeActive()) {
                  return false;
               }

               var3 = var2;
               if (var1) {
                  break label42;
               }

               var10000 = var2.V.getValue();
            }

            if (!(Boolean)var10000) {
               return false;
            }

            var3 = var2;
         }

         boolean var4 = var3.k(var0);
         return var1 ? var4 : var4;
      });
   }

   private static vp u(String var0, String var1, String var2) {
      return new vp(var0, var1, var2).u(var0x -> {
         boolean var1x = w8.S;
         boolean var10000 = x3.H(var0x);
         if (!var1x) {
            var10000 = !var10000;
         }

         return var10000;
      }, "Use 1 to 16 letters, digits or underscores").z("Name");
   }

   public List<p<?>> v() {
      return List.of(this.W, this.h, this.o);
   }

   public List<p<?>> y() {
      return List.of(this.n, this.Q, this.C, this.V);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   @Override
   public String getStatus() {
      boolean var1 = w8.S;
      wd var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "";
         }

         var10000 = this;
      }

      ne var2 = var10000.E();
      ne var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3 != this.S) {
            return "";
         }

         var3 = var2;
      }

      return var3.status(this.K);
   }

   public static boolean W(String var0) {
      wd var2 = m;
      boolean var1 = w8.S;
      wd var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.isRuntimeActive()) {
            return false;
         }

         var10000 = var2;
      }

      ne var3 = var10000.E();
      ne var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      if (!var1) {
         if (var4 != var2.S) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.isFriend(var0);
      return var1 ? var5 : var5;
   }

   private boolean k(Object var1) {
      boolean var10000 = w8.S;
      ne var3 = this.E();
      boolean var2 = var10000;
      ne var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      if (!var2) {
         if (var4 != this.S) {
            return false;
         }

         var4 = var3;
      }

      var10000 = var4.owns(var1);
      return var2 ? var10000 : var10000;
   }

   @Override
   public void onEnable() {
      this.K();
      if (this.S == null) {
         gw.C("FakeFriends", "Enabled; the friends spawns once its implementation attaches");
      }
   }

   @Override
   public void onDisable() {
      boolean var10000 = w8.S;
      ne var2 = this.E();
      boolean var1 = var10000;
      this.S = null;
      ne var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.remove();
   }

   @Override
   public void onTick() {
      boolean var10000 = w8.S;
      LocalPlayer var2 = this.getPlayer();
      ClientLevel var3 = getMc().level;
      boolean var1 = var10000;
      if (var2 != null && var3 != null) {
         wd var4 = this;
         if (!var1) {
            this.K();
            if (this.S == null) {
               return;
            }

            var4 = this;
         }

         var4.S.tick(var2, var3, this.K);
      }
   }

   private void K() {
      ne var2 = this.Z();
      boolean var10000 = w8.S;
      LocalPlayer var3 = getMc().player;
      boolean var1 = var10000;
      ne var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var4 = var2;
      }

      if (var4 != this.S && var3 != null) {
         wd var5 = this;
         if (!var1) {
            if (this.S != null) {
               gw.C("FakeFriends", "Implementation replaced; spawning again");
               this.S.remove();
            }

            var5 = this;
         }

         var5.S = var2;
         var2.spawn(var3, this.K);
      }
   }

   private void i(int var1) {
      boolean var2 = w8.S;
      wd var10000 = this;
      if (!var2) {
         if (this.S == null) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      ne var3 = var10000.E();
      ne var4 = var3;
      if (!var2) {
         if (var3 != this.S) {
            return;
         }

         var4 = var3;
      }

      var4.rename(var1, this.getPlayer(), this.K);
   }

   private ne Z() {
      boolean var1 = w8.S;
      ne var2;
      if (T) {
         var2 = N;
         if (!var1) {
            if (N == null) {
               return null;
            }

            var2 = N.get();
         }

         var2 = var2;
      } else {
         var2 = this.g;
      }

      return var2;
   }

   private ne E() {
      boolean var1 = w8.S;
      ne var2;
      if (T) {
         var2 = p;
         if (!var1) {
            if (p == null) {
               return null;
            }

            var2 = p.get();
         }

         var2 = var2;
      } else {
         var2 = this.g;
      }

      return var2;
   }

   public static void T(Supplier<ne> var0, Supplier<ne> var1) {
      if (!T) {
         throw new IllegalStateException("The streamed Fake Friends host requires its bootstrap marker");
      }

      N = Objects.requireNonNull(var0);
      p = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class e implements ne.v {
      @Override
      public String name(int var1) {
         return (var1 == 0 ? wd.this.W : wd.this.h).getValue();
      }

      @Override
      public String skin() {
         return wd.this.o.getValue();
      }

      @Override
      public String behavior() {
         return wd.this.n.getValue();
      }

      @Override
      public double spacing() {
         return wd.this.Q.getValue();
      }

      @Override
      public boolean copySneak() {
         return wd.this.C.getValue();
      }

      @Override
      public boolean copyEmotes() {
         return wd.this.V.getValue();
      }
   }
}
