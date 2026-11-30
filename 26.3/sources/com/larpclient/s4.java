package com.larpclient;

import com.larpclient.loader.n6;
import com.larpclient.module.Module;
import com.larpclient.module.vp;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.Game;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec3;

public final class s4 extends sy implements hu, rj.v {
   private static s4 wu;
   private static boolean o;
   public static final int m = 16;
   static final double J = 35.0;
   private final vp N;
   private final vp X;
   private final com.larpclient.module.i l;
   private final com.larpclient.module.i q;
   private final com.larpclient.module.q s;
   private final com.larpclient.module.q D;
   private final com.larpclient.module.q M;
   private final com.larpclient.module.q G;
   private final com.larpclient.module.z b;
   private final com.larpclient.module.z wR;
   private final com.larpclient.module.q U;
   private final com.larpclient.module.q r;
   private final com.larpclient.module.q E;
   private final com.larpclient.module.z h;
   private final com.larpclient.module.q v;
   private final com.larpclient.module.q wW;
   private final com.larpclient.module.q i;
   private final com.larpclient.module.q y;
   private final com.larpclient.module.q F;
   private final com.larpclient.module.z z;
   private final com.larpclient.module.i wE;
   private final com.larpclient.module.q n;
   private final com.larpclient.module.q f;
   private final com.larpclient.module.h c;
   private final vp a;
   private final com.larpclient.module.z T;
   private final com.larpclient.module.q A;
   private final com.larpclient.module.q Q;
   private final com.larpclient.module.z w5;
   private final com.larpclient.module.z u;
   private final vp wM;
   private final com.larpclient.module.q g;
   private final com.larpclient.module.z e;
   private final com.larpclient.module.z K;
   private final com.larpclient.module.z B;
   private final com.larpclient.module.i wi;
   private final com.larpclient.module.q w;
   private final com.larpclient.module.q C;
   private final List<vp> t;
   private final vp j;
   private final com.larpclient.module.q P;
   private final gf V;
   private final n6.c wh;
   private static  boolean Y;
   private static Supplier<n6> R;
   private static Supplier<n6> d;
   private n6 k;
   private n6 I;
   private n6 L;
   private static  String[] eb;
   private static  String[] fb;

   public s4() {
      super("Auto Builder", "Builds a .litematic or .schem file block by block and walks over to parts it can't reach. It can also mine one out");
      boolean var1;
      label22: {
         
         this.N = this.addSetting(new vp("Schematic", "File name in the schematics folder (a .litematic or .schem file). The list at the top picks one", "").z("house.litematic"));
         this.X = this.addSetting(new vp("Origin", "Where the schematic's origin goes, as x y z. The buttons under Set where it goes set it", "").z("x y z"));
         this.l = this.addSetting(new com.larpclient.module.i("Rotation", "Turn the schematic clockwise around its origin, seen from above", "0", "0", "90", "180", "270"));
         this.q = this.addSetting(new com.larpclient.module.i("Mirror", "Mirror the schematic first: X flips east and west, Z flips north and south", "None", "None", "X", "Z"));
         boolean var10000 = hu.g.T;
         this.s = this.K("Auto Move", "Walk to blocks that are out of reach. Off: only blocks within reach of where you stand", true);
         this.D = this.K("Sprint", "Sprint on longer walks", true);
         this.M = this.K("Safe Sneak", "Crouch next to drops so the bot never walks off an edge while it places", true);
         var1 = var10000;
         this.G = this.K("Refill Hotbar", "Move the block it needs from your inventory into the hotbar, standing still. Only empty slots and blocks the build no longer needs are replaced", true);
         this.b = this.L("Reach", "How far blocks are placed from, capped by your real reach", 4.5, 3.0, 6.0, 0.5);
         this.wR = this.L("Place Delay", "Ticks between two placements (20 ticks are one second)", 3.0, 1.0, 20.0, 1.0);
         this.U = this.K("Auto Eat", "Eat food from your hotbar at 10 hunger or less", true);
         this.r = this.K("Show Preview", "Draw the schematic in the world: missing blocks in the theme color, wrong blocks red, wrongly turned blocks orange", true);
         this.E = this.K("Show Correct", "Also draw the blocks that are already right, in green", false);
         this.h = this.L("Preview Range", "How far from you the preview draws blocks", 48.0, 8.0, 160.0, 8.0);
         this.v = this.K("Show Path", "Draw the route the builder walks and the block it places next", true);
         this.wW = this.K("Status Card", "Show a card at the top of the screen with the progress and what the builder is doing", true);
         this.i = this.K("Notify When Done", "Show a notification when the build is finished", true);
         this.y = this.K("Pause In GUI", "Stop while a menu other than chat or the pause menu is open, such as the ClickGUI. Chat and the pause menu never stop it; inventories always make it hold still", true);
         this.F = this.K("Temporary Pillars", "Pillar up on throwaway blocks to place blocks that are too high to reach from the ground, then dig the pillar away", true);
         this.z = this.L("Max Pillar Height", "Tallest temporary pillar, in blocks", 6.0, 1.0, 64.0, 1.0);
         this.wE = this.addSetting(
            new com.larpclient.module.i("Pillar Block", "Throwaway block the pillars are built of. Never one the schematic uses. Custom uses the block named in Custom Pillar Block", "Dirt", "Dirt", "Cobblestone", "Netherrack", "Cobbled Deepslate", "Custom")
         );
         this.n = this.K("Restock From Containers", "Layer by layer, walk to the chests, barrels or shulker boxes you marked and take what the layer being built needs, and no more", true);
         this.f = this.K("Put Back Spares", "On a restock trip, put blocks the build no longer needs into the container, so the marked containers are the build's stockpile; with the inventory full, also blocks the current layer does not need", true);
         this.c = this.addSetting(new com.larpclient.module.h("Mark Restock Key", "Look at a chest, barrel or shulker box and press this to mark it as a restock container, or to unmark it", -1));
         this.a = this.addSetting(new vp("Restock Containers", "The first marked containers, as dimension x y z, separated by commas; more are kept in hidden fields. The Mark Restock Key and the Select chest and Clear chests buttons set them all", "").z("minecraft:overworld x y z"));
         this.T = this.L("Restock Distance", "Farthest a marked container may be for the builder to walk to it", 64.0, 8.0, 256.0, 8.0);
         this.A = this.K("Show Restock Containers", "Outline the marked containers in the world", true);
         this.Q = this.K("Stop On Staff Nearby", "Stop building and log off when someone Staff List counts as staff comes within range, invisible ones included", true);
         this.w5 = this.L("Staff Range", "How close staff may come before the builder stops, in blocks", 48.0, 8.0, 128.0, 4.0);
         this.u = this.L("Log Off Delay", "Seconds between stopping and logging off", 5.0, 0.0, 30.0, 0.5);
         this.wM = this.addSetting(new vp("Log Off Message", "Shown on the disconnect screen when staff nearby makes the builder log off", "Auto Builder stopped: staff nearby"));
         this.g = this.K("Buy Missing Blocks", "When a block runs out and no marked container has it, buy it from /ah on DonutSMP, then go on building. Spends your in-game money", false);
         this.e = this.L("Max Price Per Item", "Most it pays for one block, whatever the size of the listing. Type amounts like 50, 2K or 1.5M", 100.0, 1.0, 1.0E7, 1.0).C();
         this.K = this.L("Max Price Per Buy", "Most it pays for one listing. Type amounts like 10K, 5M or 1B", 10000.0, 100.0, 1.0E10, 100.0).C();
         this.B = this.L("Max Total Spend", "Most it spends in one run, all purchases together. Type amounts like 100K, 10M or 1.5B", 100000.0, 1000.0, 1.0E12, 1000.0).C();
         this.wi = this.addSetting(new com.larpclient.module.i("Placement Mode", "Normal: your camera turns to every block with the builder, like a player's. Aggressive: while it places, your camera stays where you look and only the look sent to the server turns, easing back to your look afterwards. Walking still turns your camera", "Normal", "Normal", "Aggressive"));
         this.w = this.K("Follow Recording", "Build in the order you placed the blocks when you recorded this schematic with the Build Recorder. Ignored when it has no recording", true);
         if (!var1) {
            this.C = this.K("Relog On Ghost Blocks", "When the server keeps taking placed blocks back (8 in a minute), log off, rejoin the same server and carry on building. At most once every 5 minutes and 3 times a build, never while temporary blocks stand", false);
            this.t = this.K();
            this.j = this.addSetting(new vp("Custom Pillar Block", "Block id used for pillars, supports and walkways when Pillar Block is Custom, such as oak_planks. Use held block fills it in. It must be a full solid block that does not fall and is not one the schematic uses", "").z("oak_planks"));
            this.P = this.K("Use Carried Shulkers", "When the inventory is full and a block must be bought, set down a shulker box you carry beside you, move blocks the current layer does not need into it, then break it and pick it back up. Blocks in it come out the same way when the build needs them", true);
            this.V = new gf();
            wu = this;
            this.wR.R("Ticks Between Blocks");
            this.y.R("Pause In Other Menus");
            this.N.R("Schematic (file name)");
            this.X.R("Origin (x y z)");
            this.l.R("Rotation");
            this.a.R("Restock Containers");
            this.n.R("Take Blocks From Chests");
            this.f.R("Put Unused Blocks Back");
            this.c.R("Select Chest Key");
            this.w5.N(this.Q::getValue);
            this.u.N(this.Q::getValue);
            this.wM.N(this.Q::getValue);
            this.f.N(this.n::getValue);
            this.T.N(this.n::getValue);
            this.z.N(this.F::getValue);
            this.wE.N(this.F::getValue);
            this.j.R("Custom Pillar Block");
            this.j.N(() -> {
               boolean var1x = hu.g.T;
               Object var10000x = this.F;
               if (!var1x) {
                  if (!this.F.getValue()) {
                     return false;
                  }

                  var10000x = this.wE.getValue();
               }

               boolean var2 = ((String)var10000x).equals("Custom");
               return var1x ? var2 : var2;
            });
            this.E.N(this.r::getValue);
            this.h.N(this.r::getValue);
            this.N.h(var1x -> {
               boolean var10000x = hu.g.T;
               n6 var3 = this.d();
               boolean var2 = var10000x;
               n6 var4 = var3;
               if (!var2) {
                  if (var3 == null) {
                     return;
                  }

                  var4 = var3;
               }

               var4.schematicChanged();
            });
            this.X.h(var1x -> this.Q());
            this.l.h(var1x -> this.Q());
            this.q.h(var1x -> this.Q());
            this.wh = new n6.c(
               this.N,
               this.X,
               this.l,
               this.q,
               this.s,
               this.D,
               this.M,
               this.G,
               this.b,
               this.wR,
               this.U,
               this.r,
               this.E,
               this.h,
               this.v,
               this.wW,
               this.i,
               this.y,
               this.F,
               this.z,
               this.wE,
               this.n,
               this.f,
               this.c,
               this.a,
               this.T,
               this.A,
               this.Q,
               this.w5,
               this.u,
               this.wM,
               this.g,
               this.e,
               this.K,
               this.B,
               this.wi,
               this.w,
               this.C,
               this.t,
               this.j,
               this.P
            );
            if (o) {
               break label22;
            }

            o = true;
            LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var0 -> {
               s4 var2 = wu;
               boolean var1x = hu.g.T;
               s4 var10000x = var2;
               if (!var1x) {
                  if (var2 == null) {
                     return;
                  }

                  var10000x = var2;
               }

               var10000x.k();
            });
            ClientReceiveMessageEvents.GAME.register((Game)(var0, var1x) -> {
               s4 var3 = wu;
               boolean var2 = hu.g.T;
               if (!var1x) {
                  s4 var10000x = var3;
                  if (!var2) {
                     if (var3 == null) {
                        return;
                     }

                     var10000x = var3;
                  }

                  n6 var4 = var10000x.p();
                  n6 var5 = var4;
                  if (!var2) {
                     if (var4 == null) {
                        return;
                     }

                     var5 = var4;
                  }

                  var5.chat(var0);
               }
            });
         }

         ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
            s4 var2 = wu;
            boolean var1x = hu.g.T;
            s4 var10000x = var2;
            if (!var1x) {
               if (var2 == null) {
                  return;
               }

               var10000x = var2;
            }

            n6 var3 = var10000x.d();
            n6 var4 = var3;
            if (!var1x) {
               if (var3 == null) {
                  return;
               }

               var4 = var3;
            }

            var4.clientTick();
         });
      }

      if (var1) {
         Module.Z = !Module.Z;
      }
   }

   public static s4 e() {
      return wu;
   }

   public static Path e$Path() {
      return FabricLoader.getInstance().getGameDir().resolve("schematics");
   }

   private List<vp> K() {
      ArrayList var2 = new ArrayList();
      int var3 = 2;
      boolean var1 = hu.g.T;

      List var10000;
      while (true) {
         if (var3 <= 16) {
            vp var4 = this.addSetting(new vp("Restock Containers " + var3, "More marked containers, after Restock Containers. Select chest and Clear chests set them", ""));
            var4.N(() -> false);
            var10000 = var2;
            if (var1) {
               break;
            }

            var2.add(var4);
            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = List.copyOf(var2);
         break;
      }

      return var10000;
   }

   private void Q() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.p();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.placementChanged();
   }

   @Override
   public void disable() {
      label16: {
         boolean var1 = hu.g.T;
         n6 var2 = this.p();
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
   public boolean allowsScreenInteractions() {
      boolean var1;
      Screen var3;
      label43: {
         var1 = hu.g.T;
         Minecraft var10000 = getMc();
         if (!var1) {
            if (var10000 == null) {
               var3 = null;
               break label43;
            }

            var10000 = mc;
         }

         var3 = var10000.gui.screen();
      }

      Screen var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return true;
         }

         var3 = var2;
      }

      boolean var5 = var3 instanceof ChatScreen;
      if (var1) {
         return var5;
      }

      if (!var5) {
         boolean var6 = var2 instanceof PauseScreen;
         if (var1) {
            return var6;
         }

         if (!var6) {
            boolean var7 = this.y.getValue();
            if (var1) {
               return var7;
            }

            if (var7) {
               return false;
            }
         }
      }

      return true;
   }

   @Override
   public List<hu.v> commands() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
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
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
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
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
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
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return List.of();
         }

         var3 = var2;
      }

      return var3.settingGroups();
   }

   @Override
   public void panelTick() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.panelTick();
   }

   @Override
   public hu.h status() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.status();
   }

   @Override
   public void onEnable() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      s4 var3 = this;
      if (!var1) {
         this.L = var2;
         if (var2 != null) {
            var2.enable(() -> super.onEnable());
            return;
         }

         super.onEnable();
         gw.C(this.getName(), "Waiting for the builder to load; the build starts once it arrives");
         var3 = this;
      }

      var3.o("Waiting for the feature to load");
   }

   @Override
   public void onDisable() {
      boolean var10000 = hu.g.T;
      this.L = null;
      boolean var1 = var10000;
      n6 var2 = this.p();
      if (!var1) {
         if (var2 != null) {
            var2.disable(() -> super.onDisable());
            if (!var1) {
               return;
            }
         }

         super.onDisable();
         rj.A(this);
      }

      qt.P(this);
   }

   @Override
   public void onTick() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            this.o("Waiting for the feature to load");
            return;
         }

         var3 = var2;
      }

      label24:
      if (!var1) {
         if (var3 != this.L) {
            this.L = var2;
            gw.C(this.getName(), "Builder attached while on; starting the build");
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

   private void k() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.draw();
   }

   private n6 d() {
      boolean var1;
      n6 var2;
      label52: {
         var1 = hu.g.T;
         if (Y) {
            n6 var3;
            label46: {
               var3 = R;
               if (!var1) {
                  if (R == null) {
                     var3 = null;
                     break label46;
                  }

                  var3 = R.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label52;
            }
         }

         s4 var4 = this;
         if (!var1) {
            if (this.k == null) {
               this.k = new com.larpclient.loader.features.q0.a();
            }

            var4 = this;
         }

         var2 = var4.k;
      }

      n6 var5 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return var2;
            }

            if (var2 != this.I) {
               this.I = var2;
               if (var1) {
                  return var2;
               }

               var2.attach(this, this.wh);
               if (Y) {
                  gw.C(this.getName(), "Delivered builder attached");
               }
            }
         }

         var5 = var2;
      }

      return var5;
   }

   private n6 p() {
      boolean var1;
      n6 var3;
      var1 = hu.g.T;
      label36:
      if (Y) {
         var3 = d;
         if (!var1) {
            if (d == null) {
               var3 = null;
               break label36;
            }

            var3 = d.get();
         }

         var3 = var3;
      } else {
         var3 = this.k;
      }

      n6 var2 = var3;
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
         return var3 == this.I ? var2 : null;
      }
   }

   public static void m(Supplier<n6> var0, Supplier<n6> var1) {
      if (!Y) {
         throw new IllegalStateException("The streamed Auto Builder host requires its bootstrap marker");
      }

      R = Objects.requireNonNull(var0);
      d = Objects.requireNonNull(var1);
   }

   @Override
   protected void aimAt(Vec3 var1, float var2) {
      boolean var10000 = hu.g.T;
      n6 var4 = this.p();
      boolean var3 = var10000;
      n6 var5 = var4;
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
      n6 var4 = this.p();
      boolean var3 = var10000;
      n6 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.aimPlacement(var1, var2);
   }

   public boolean H() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.p();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.wantsView();
      return var1 ? var10000 : var10000;
   }

   public gf R() {
      return this.V;
   }

   public double l() {
      return 35.0;
   }

   public static Input W() {
      s4 var1 = wu;
      boolean var0 = hu.g.T;
      s4 var10000 = var1;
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

      n6 var2 = var10000.d();
      n6 var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.steeringKeys();
   }

   @Override
   public hu.g hudCard() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.hudCard();
   }

   @Override
   public ab preview() {
      return new aa(this);
   }

   pl S() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.previewSchematic();
   }

   String K$String() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.d();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "Waiting for the feature to load";
         }

         var3 = var2;
      }

      return var3.previewEmpty();
   }

   public boolean Z() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.p();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.running();
      return var1 ? var10000 : var10000;
   }

   public int g() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.p();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      return var3.placedCount();
   }

   public pl L() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.p();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.schematic();
   }

   public String E() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.p();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.loadError();
   }

   public boolean d$Z() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.p();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.loading();
      return var1 ? var10000 : var10000;
   }

   public int[] w() {
      boolean var10000 = hu.g.T;
      n6 var2 = this.p();
      boolean var1 = var10000;
      n6 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.counts();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }
}
