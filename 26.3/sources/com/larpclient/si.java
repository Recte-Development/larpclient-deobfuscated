package com.larpclient;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.Game;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;

public final class si extends sy implements hu, rj.v {
   private static si U;
   private static boolean n;
   public static  List<String> o;
   private final com.larpclient.module.i i;
   private final com.larpclient.module.z I;
   private final com.larpclient.module.q T;
   private final com.larpclient.module.q X;
   private final com.larpclient.module.q e;
   private final com.larpclient.module.q q;
   private final com.larpclient.module.q J;
   private final com.larpclient.module.z l;
   private final com.larpclient.module.i c;
   private final com.larpclient.module.q K;
   private final com.larpclient.module.q k;
   private final com.larpclient.module.q b;
   private final com.larpclient.module.q u;
   private final com.larpclient.loader.pa.j F;
   private static  boolean f;
   private static Supplier<com.larpclient.loader.pa> E;
   private static Supplier<com.larpclient.loader.pa> a;
   private com.larpclient.loader.pa z;
   private com.larpclient.loader.pa Q;
   private com.larpclient.loader.pa y;
   private static  String[] d;
   private static  String[] g;

   public si() {
      super("Anchor Hunter", "For DonutSMP. Uses /rtp to look for respawn anchors, then walks or digs to them and mines them");
      this.i = this.addSetting(new com.larpclient.module.i("Region", "Which /rtp region to use. Random takes the overworld regions in turn; the Nether is never used", "Random", o.toArray(new String[0])));
      this.I = this.L("Player Range", "Any player closer than this makes the bot leave by the next /rtp. Servers only show players up to about 48 to 128 blocks away, so the default means anyone you can see", 96.0, 8.0, 160.0, 1.0);
      boolean var10000 = hu.g.T;
      this.T = this.K("Ignore Friends", "Players on your friends list (MCFriend) do not make the bot leave", true);
      this.X = this.K("Log Out If Caught", "If a player gets within 5 blocks while /rtp is still cooling down, log out instead of running. Never logs out while a player has hit you in the last 15 seconds", false);
      this.e = this.K("Dig To Hidden Anchors", "Dig a tunnel to anchors inside walls or underground. Off: only anchors you can walk up to", true);
      this.q = this.K("Pearl Travel", "Throw ender pearls from your hotbar to reach far anchors fast. Only while you wear armour and have enough health", true);
      this.J = this.K("Ender Chest Stash", "When your inventory is full, put the anchors in your ender chest. Needs an ender chest and a Silk Touch pickaxe in your hotbar", true);
      this.l = this.L("Stop After", "Stop after this many anchors (0 never stops)", 0.0, 0.0, 2304.0, 1.0);
      this.c = this.addSetting(new com.larpclient.module.i("Notifications", "How the bot tells you about finds and problems", "Toast", "Toast", "Chat", "Off"));
      boolean var1 = var10000;
      this.K = this.K("Status Card", "Show a card at the top of the screen with anchors found, the /rtp timer and what the bot is doing", true);
      this.k = this.K("Show Path", "Draw the route, the blocks it digs, the anchor it is going to and its pearl throws", true);
      this.b = this.K("Fight Mobs", "Hit zombies, spiders and other melee mobs that come for you, with the best sword or axe in your hotbar. Creepers and skeletons are still run from, and it runs at 8 health or less", false);
      this.u = this.K("Auto Sell Anchors", "After picking up an anchor, sell your anchors with /sell, standing still. Only anchors go into the Sell menu; if the menu looks wrong it stops selling for five minutes", false);
      U = this;
      this.l.R("Stop After (anchors, 0 never)");
      if (!var1) {
         this.F = new com.larpclient.loader.pa.j(this.i, this.I, this.T, this.X, this.e, this.q, this.J, this.l, this.c, this.K, this.k, this.b, this.u);
         if (n) {
            return;
         }

         n = true;
         LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var0 -> {
            si var2 = U;
            boolean var1x = hu.g.T;
            si var10000x = var2;
            if (!var1x) {
               if (var2 == null) {
                  return;
               }

               var10000x = var2;
            }

            var10000x.g();
         });
      }

      ClientReceiveMessageEvents.GAME.register((Game)(var0, var1x) -> K(var0.getString()));
   }

   public static si r() {
      return U;
   }

   public static void K(String var0) {
      si var2 = U;
      boolean var1 = hu.g.T;
      si var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      com.larpclient.loader.pa var3 = var10000.t();
      com.larpclient.loader.pa var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.serverLine(var0);
   }

   @Override
   public boolean allowsScreenInteractions() {
      boolean var1 = hu.g.T;
      Minecraft var10000 = mc;
      if (!var1) {
         if (mc == null) {
            return true;
         }

         var10000 = Minecraft.getInstance();
      }

      Screen var2 = var10000.gui.screen();
      boolean var4 = var2 instanceof AbstractContainerScreen;
      if (!var1) {
         if (var4) {
            com.larpclient.loader.pa var3 = this.t();
            com.larpclient.loader.pa var5 = var3;
            if (!var1) {
               if (var3 == null) {
                  return false;
               }

               var5 = var3;
            }

            boolean var6 = var5.ownsScreen();
            if (var1) {
               return var6;
            }

            if (var6) {
               return true;
            }

            return false;
         }

         var4 = true;
      }

      return var4;
   }

   @Override
   public void disable() {
      label16: {
         boolean var1 = hu.g.T;
         com.larpclient.loader.pa var2 = this.t();
         if (!var1) {
            if (var2 == null) {
               break label16;
            }

            var2.turnOff(() -> super.disable());
         }

         if (!var1) {
            return;
         }
      }

      super.disable();
   }

   @Override
   public List<hu.v> commands() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.Z();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return List.of();
         }

         var3 = var2;
      }

      return var3.commands();
   }

   @Override
   public String summary() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.Z();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "Waiting for the feature to load.";
         }

         var3 = var2;
      }

      return var3.summary();
   }

   @Override
   public String detail() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.Z();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      return var3.detail();
   }

   @Override
   public List<hu.t> settingGroups() {
      return List.of(
         new hu.t("Where to go", List.of(this.i)),
         new hu.t("Other players", List.of(this.T, this.X)),
         new hu.t("While hunting", List.of(this.u, this.J, this.l, this.e, this.q, this.b)),
         new hu.t("Display", List.of(this.K, this.k, this.c)),
         hu.t.advanced("Advanced", List.of(this.I))
      );
   }

   @Override
   public void onEnable() {
      boolean var1 = hu.g.T;
      com.larpclient.loader.pa var2 = this.Z();
      if (!var1) {
         this.y = var2;
         if (var2 != null) {
            var2.enable(() -> super.onEnable());
            return;
         }

         super.onEnable();
         gw.C(this.getName(), "Waiting for the hunter to load; the run starts once it arrives");
         this.o("Waiting for the feature to load");
      }
   }

   @Override
   public void onDisable() {
      boolean var10000 = hu.g.T;
      this.y = null;
      boolean var1 = var10000;
      com.larpclient.loader.pa var2 = this.t();
      if (!var1) {
         if (var2 != null) {
            var2.disable(() -> super.onDisable());
            if (!var1) {
               return;
            }
         }

         super.onDisable();
      }

      rj.A(this);
   }

   @Override
   public void onTick() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.Z();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            this.o("Waiting for the feature to load");
            return;
         }

         var3 = var2;
      }

      label24:
      if (!var1) {
         if (var3 != this.y) {
            this.y = var2;
            gw.C(this.getName(), "Hunter attached while on; starting the run");
            var3 = var2;
            if (var1) {
               break label24;
            }

            var2.enable(() -> {});
            if (!this.isRuntimeActive()) {
               return;
            }
         }

         var3 = var2;
      }

      var3.tick();
   }

   private void g() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.Z();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.draw();
   }

   private com.larpclient.loader.pa Z() {
      boolean var1;
      com.larpclient.loader.pa var2;
      label52: {
         var1 = hu.g.T;
         if (f) {
            com.larpclient.loader.pa var3;
            label46: {
               var3 = E;
               if (!var1) {
                  if (E == null) {
                     var3 = null;
                     break label46;
                  }

                  var3 = E.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label52;
            }
         }

         si var4 = this;
         if (!var1) {
            if (this.z == null) {
               this.z = new com.larpclient.loader.features.q0.d();
            }

            var4 = this;
         }

         var2 = var4.z;
      }

      com.larpclient.loader.pa var5 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return var2;
            }

            if (var2 != this.Q) {
               this.Q = var2;
               if (var1) {
                  return var2;
               }

               var2.attach(this, this.F);
               if (f) {
                  gw.C(this.getName(), "Delivered hunter attached");
               }
            }
         }

         var5 = var2;
      }

      return var5;
   }

   private com.larpclient.loader.pa t() {
      boolean var1;
      com.larpclient.loader.pa var3;
      var1 = hu.g.T;
      label36:
      if (f) {
         var3 = a;
         if (!var1) {
            if (a == null) {
               var3 = null;
               break label36;
            }

            var3 = a.get();
         }

         var3 = var3;
      } else {
         var3 = this.z;
      }

      com.larpclient.loader.pa var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.Q ? var2 : null;
      }
   }

   public static void s(Supplier<com.larpclient.loader.pa> var0, Supplier<com.larpclient.loader.pa> var1) {
      if (!f) {
         throw new IllegalStateException("The streamed Anchor Hunter host requires its bootstrap marker");
      }

      E = Objects.requireNonNull(var0);
      a = Objects.requireNonNull(var1);
   }

   public static boolean m(ItemStack var0) {
      boolean var10000 = hu.g.T;
      Iterator var2 = var0.getEnchantments().keySet().iterator();
      boolean var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            Holder var3 = (Holder)var2.next();
            var10000 = var3.is(Enchantments.SILK_TOUCH);
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   @Override
   protected void aimAt(Vec3 var1, float var2) {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var4 = this.t();
      boolean var3 = var10000;
      com.larpclient.loader.pa var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.aimAt(var1, var2);
   }

   @Override
   public void aimPlacement(float var1, float var2) {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var4 = this.t();
      boolean var3 = var10000;
      com.larpclient.loader.pa var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.aimPlacement(var1, var2);
   }

   public static Input N() {
      si var1 = U;
      boolean var0 = hu.g.T;
      si var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.isRuntimeActive()) {
            return null;
         }

         var10000 = var1;
      }

      com.larpclient.loader.pa var2 = var10000.Z();
      com.larpclient.loader.pa var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.steeringKeys();
   }

   public static String z(int var0, String var1) {
      return var0 + " " + var1 + (var0 == 1 ? "" : "s");
   }

   public static String z(long var0) {
      return (var0 + 999L) / 1000L + "s";
   }

   @Override
   public hu.g hudCard() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.Z();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.hudCard();
   }

   public si.n V() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.t();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return ((si.n)null).D;
         }

         var3 = var2;
      }

      return var3.state();
   }

   public boolean T() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.t();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.running();
      return var1 ? var10000 : var10000;
   }

   public int L() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.t();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      return var3.anchorsMined();
   }

   public BlockPos f() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.t();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.target();
   }

   public int p() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.t();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      return var3.dug();
   }

   public double r$D() {
      boolean var10000 = hu.g.T;
      com.larpclient.loader.pa var2 = this.t();
      boolean var1 = var10000;
      com.larpclient.loader.pa var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0.0;
         }

         var3 = var2;
      }

      return var3.sprintShare();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }

   public enum n {
      D,
      Q,
      Y,
      J,
      t,
      q,
      L,
      j,
      P,
      F,
      K,
      i,
      b,
      B,
      I,
      r,
      z;

      public final String O;

      n(String var3) {
         this.O = var3;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      n() { this(""); }
}
}
