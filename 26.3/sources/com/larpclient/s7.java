package com.larpclient;

import com.larpclient.loader.ux;
import com.larpclient.module.vp;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.Game;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec3;

public final class s7 extends sy implements hu {
   private static s7 L;
   private static boolean v;
   public static  List<String> z;
   public static  List<String> N;
   private final vp f;
   private final com.larpclient.module.z m;
   private final com.larpclient.module.q u;
   private final com.larpclient.module.q e;
   private final com.larpclient.module.q I;
   private final com.larpclient.module.q l;
   private final com.larpclient.module.i G;
   private final com.larpclient.module.q g;
   private final com.larpclient.module.z P;
   private final com.larpclient.module.q A;
   private final com.larpclient.module.z o;
   private final com.larpclient.module.i b;
   private final com.larpclient.module.i U;
   private final ux.r k;
   private static  boolean E;
   private static Supplier<ux> w;
   private static Supplier<ux> D;
   private ux B;
   private ux j;
   private ux V;
   private static  String[] a;
   private static  String[] c;

   public s7() {

      boolean var10000 = hu.g.T;
      super("Auto Elytra Pilot", "Flies you to an X Z spot on an elytra. It handles takeoff, landing, rockets and stops to mend");
      boolean var1 = var10000;
      this.f = this.addSetting(new vp("Destination", "Where to fly, as X Z (for example 1200 -3400). X Y Z works too; the height is not used", "").z("X Z"));
      this.m = this.L("Flight Height", "Height to cruise at. Lower on long trips over flat land saves rockets; higher clears mountains and loads fewer chunks", 290.0, 180.0, 320.0, 10.0);
      this.u = this.K("Auto Mending", "Land on the way and throw XP bottles from your hotbar to repair a Mending elytra long before it can break", true);
      this.e = this.K("Log Off On Arrival", "Leave the server after landing, with a trip summary. Also leaves if the trip has to stop. Never in singleplayer", true);
      this.I = this.K("Waypoint Line", "Draw the planned flight, a beacon at the destination and the landing spot", true);
      this.l = this.K("Status Card", "Show a card at the top of the screen with distance, time left, rockets and elytra health", true);
      this.G = this.addSetting(
         new com.larpclient.module.i("Notifications", "How the pilot tells you what it is doing", "Toast", "Toast", "Chat", "Off")
      );
      this.g = this.K("Auto Buy Rockets", "On DonutSMP, buy Flight Duration 3 rockets from /ah on the ground when you run low, within the price limit and budget", false);
      this.P = this.L("Rocket Stacks", "How many stacks of rockets to keep; it buys up to this many", 3.0, 1.0, 3.0, 1.0);
      this.A = this.K("Auto Buy XP Bottles", "On DonutSMP, buy XP bottles from /ah on the ground to mend a Mending elytra, within the price limit and budget", false);
      this.o = this.L("XP Bottle Stacks", "How many stacks of XP bottles to keep; it buys up to this many", 2.0, 1.0, 3.0, 1.0);
      this.b = this.addSetting(new com.larpclient.module.i("Price Limit", "Most it pays per stack of 64. Cheap: rockets $35K, XP $320K. Normal: rockets $60K, XP $450K. High: rockets $150K, XP $700K", "Normal", z.toArray(String[]::new)));
      this.U = this.addSetting(new com.larpclient.module.i("Trip Budget", "Most money it spends on one trip", "$2M", N.toArray(String[]::new)));
      L = this;
      if (!var1) {
         this.f.R("Destination (X Z)");
         this.P.N(this.g::getValue);
         this.o.N(this.A::getValue);
         this.b.N(() -> {
            boolean var1x = hu.g.T;
            boolean var10000x = this.g.getValue();
            if (!var1x) {
               if (!var10000x) {
                  var10000x = this.A.getValue();
                  if (var1x) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     return false;
                  }
               }

               var10000x = true;
            }

            return var10000x;
         });
         this.U.N(() -> {
            boolean var1x = hu.g.T;
            boolean var10000x = this.g.getValue();
            if (!var1x) {
               if (!var10000x) {
                  var10000x = this.A.getValue();
                  if (var1x) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     return false;
                  }
               }

               var10000x = true;
            }

            return var10000x;
         });
         this.k = new ux.r(this.f, this.m, this.u, this.e, this.I, this.l, this.G, this.g, this.P, this.A, this.o, this.b, this.U);
         if (v) {
            return;
         }

         v = true;
         ClientReceiveMessageEvents.GAME.register((Game)(var0, var1x) -> {
            s7 var3 = L;
            boolean var2 = hu.g.T;
            if (!var1x) {
               s7 var10000x = var3;
               if (!var2) {
                  if (var3 == null) {
                     return;
                  }

                  var10000x = var3;
               }

               ux var4 = var10000x.Q();
               ux var5 = var4;
               if (!var2) {
                  if (var4 == null) {
                     return;
                  }

                  var5 = var4;
               }

               var5.chat(var0);
            }
         });
         ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
            s7 var2 = L;
            boolean var1x = hu.g.T;
            s7 var10000x = var2;
            if (!var1x) {
               if (var2 == null) {
                  return;
               }

               var10000x = var2;
            }

            ux var3 = var10000x.q();
            ux var4 = var3;
            if (!var1x) {
               if (var3 == null) {
                  return;
               }

               var4 = var3;
            }

            var4.clientTick();
         });
      }

      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var0 -> {
         s7 var2 = L;
         boolean var1x = hu.g.T;
         s7 var10000x = var2;
         if (!var1x) {
            if (var2 == null) {
               return;
            }

            var10000x = var2;
         }

         var10000x.z();
      });
   }

   public static s7 n() {
      return L;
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

      boolean var2 = var10000.gui.screen() instanceof AbstractContainerScreen;
      return var1 ? var2 : !var2;
   }

   @Override
   public void disable() {
      label16: {
         boolean var1 = hu.g.T;
         ux var2 = this.Q();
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

   public static double[] k(String var0) {
      boolean var1 = hu.g.T;
      String[] var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return null;
         }

         var10000 = var0.trim().replace(',', ' ');
      }

      String[] var2;
      var2 = var10000.split("\\s+");
      var10000 = var2;
      label76:
      if (!var1) {
         if (var2.length != 2) {
            var10000 = var2;
            if (var1) {
               break label76;
            }

            if (var2.length != 3) {
               return null;
            }
         }

         var10000 = var2;
      }

      double[] var3 = new double[var10000.length];

      try {
         int var4 = 0;

         while (var4 < var2.length) {
            var3[var4] = Double.parseDouble(var2[var4]);
            if (var1) {
               break;
            }

            var4++;
            if (var1) {
               break;
            }
         }
      } catch (NumberFormatException var8) {
         return null;
      }

      double var9 = var3[0];
      double var6 = var3[var2.length - 1];
      double var11 = var9;
      if (!var1) {
         if (!Double.isFinite(var9)) {
            return null;
         }

         var11 = var6;
      }

      if (!var1) {
         if (!Double.isFinite(var11)) {
            return null;
         }

         var11 = Math.abs(var9);
      }

      if (!var1) {
         if (var11 > 2.9999984E7) {
            return null;
         }

         var11 = Math.abs(var6);
      }

      double var14;
      int var12 = (var14 = var11 - 2.9999984E7) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
      if (!var1) {
         if (var12 > 0) {
            return null;
         }

         var12 = 2;
      }

      double[] var13 = new double[var12];
      var13[0] = var9;
      var13[1] = var6;
      return var13;
   }

   public static String W(double var0, double var2) {
      return (long)Math.floor(var0) + " " + (long)Math.floor(var2);
   }

   public static String N(double var0) {
      return String.format(Locale.ROOT, "%,d", Math.round(var0));
   }

   public static double z(double var0) {
      return var0 / 27.0 + 50.0;
   }

   @Override
   public List<hu.v> commands() {
      boolean var10000 = hu.g.T;
      ux var2 = this.q();
      boolean var1 = var10000;
      ux var3 = var2;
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
      ux var2 = this.q();
      boolean var1 = var10000;
      ux var3 = var2;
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
      ux var2 = this.q();
      boolean var1 = var10000;
      ux var3 = var2;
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
         new hu.t("Destination", List.of(this.f)),
         new hu.t("While flying", List.of(this.u, this.e)),
         new hu.t("Buying on DonutSMP", List.of(this.g, this.P, this.A, this.o, this.b, this.U)),
         new hu.t("Display", List.of(this.I, this.l, this.G)),
         hu.t.advanced("Advanced", List.of(this.m))
      );
   }

   @Override
   public void onEnable() {
      boolean var1 = hu.g.T;
      ux var2 = this.q();
      if (!var1) {
         this.V = var2;
         if (var2 != null) {
            var2.enable(() -> super.onEnable());
            return;
         }

         super.onEnable();
         gw.C(this.getName(), "Waiting for the pilot to load; the trip starts once it arrives");
         this.o("Waiting for the feature to load");
      }
   }

   @Override
   public void onDisable() {
      label16: {
         boolean var10000 = hu.g.T;
         this.V = null;
         boolean var1 = var10000;
         ux var2 = this.Q();
         if (!var1) {
            if (var2 == null) {
               break label16;
            }

            var2.disable(() -> super.onDisable());
         }

         if (!var1) {
            return;
         }
      }

      super.onDisable();
   }

   @Override
   public void onTick() {
      boolean var10000 = hu.g.T;
      ux var2 = this.q();
      boolean var1 = var10000;
      ux var3 = var2;
      if (!var1) {
         if (var2 == null) {
            this.o("Waiting for the feature to load");
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3 != this.V) {
            this.V = var2;
            if (var1) {
               return;
            }

            gw.C(this.getName(), "Pilot attached while on; starting the trip");
            var2.enable(() -> {});
            if (!this.isRuntimeActive()) {
               return;
            }
         }

         var3 = var2;
      }

      var3.tick();
   }

   private void z() {
      boolean var10000 = hu.g.T;
      ux var2 = this.q();
      boolean var1 = var10000;
      ux var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.draw();
   }

   private ux q() {
      boolean var1;
      ux var2;
      label52: {
         var1 = hu.g.T;
         if (E) {
            ux var3;
            label46: {
               var3 = w;
               if (!var1) {
                  if (w == null) {
                     var3 = null;
                     break label46;
                  }

                  var3 = w.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label52;
            }
         }

         s7 var4 = this;
         if (!var1) {
            if (this.B == null) {
               this.B = new com.larpclient.loader.features.q0.j();
            }

            var4 = this;
         }

         var2 = var4.B;
      }

      ux var5 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return var2;
            }

            if (var2 != this.j) {
               this.j = var2;
               if (var1) {
                  return var2;
               }

               var2.attach(this, this.k);
               if (E) {
                  gw.C(this.getName(), "Delivered pilot attached");
               }
            }
         }

         var5 = var2;
      }

      return var5;
   }

   private ux Q() {
      boolean var1;
      ux var3;
      var1 = hu.g.T;
      label36:
      if (E) {
         var3 = D;
         if (!var1) {
            if (D == null) {
               var3 = null;
               break label36;
            }

            var3 = D.get();
         }

         var3 = var3;
      } else {
         var3 = this.B;
      }

      ux var2 = var3;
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
         return var3 == this.j ? var2 : null;
      }
   }

   public static void n(Supplier<ux> var0, Supplier<ux> var1) {
      if (!E) {
         throw new IllegalStateException("The streamed Auto Elytra Pilot host requires its bootstrap marker");
      }

      w = Objects.requireNonNull(var0);
      D = Objects.requireNonNull(var1);
   }

   public static Input j() {
      s7 var1 = L;
      boolean var0 = hu.g.T;
      s7 var10000 = var1;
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

      ux var2 = var10000.q();
      ux var3 = var2;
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
      ux var2 = this.q();
      boolean var1 = var10000;
      ux var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.hudCard();
   }

   public s7.b W() {
      boolean var10000 = hu.g.T;
      ux var2 = this.Q();
      boolean var1 = var10000;
      ux var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return ((s7.b)null).N;
         }

         var3 = var2;
      }

      return var3.state();
   }

   public boolean l() {
      boolean var10000 = hu.g.T;
      ux var2 = this.Q();
      boolean var1 = var10000;
      ux var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.flying();
      return var1 ? var10000 : var10000;
   }

   public double v() {
      boolean var10000 = hu.g.T;
      ux var2 = this.Q();
      boolean var1 = var10000;
      ux var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return -1.0;
         }

         var3 = var2;
      }

      return var3.distanceLeft();
   }

   public int N() {
      boolean var10000 = hu.g.T;
      ux var2 = this.Q();
      boolean var1 = var10000;
      ux var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      return var3.rocketsUsed();
   }

   public Vec3 y() {
      boolean var10000 = hu.g.T;
      ux var2 = this.Q();
      boolean var1 = var10000;
      ux var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.landingSpot();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }

   public enum b {
      N(),
      h(),
      Q(),
      Z(),
      E(),
      u(),
      e(),
      K(),
      r();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
