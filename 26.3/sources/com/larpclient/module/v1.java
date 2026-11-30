package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.qe;
import com.larpclient.loader.nv;
import com.larpclient.loader.features.q2.bp;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class v1 extends Module {
   private static v1 E;
   private final z n = this.addSetting(new z("Anubis Range", "Maximum eye-to-hitbox acquisition distance", 4.0, 3.0, 6.0, 0.1) {
      private static  String d;

      @Override
      public String getDisplayName() {
         return d;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final z Q = this.addSetting(new z("Anubis FOV", "Total acquisition width around the crosshair", 60.0, 10.0, 180.0, 5.0) {
      private static  String d;

      @Override
      public String getDisplayName() {
         return d;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final z K;
   private final com.larpclient.module.q t;
   private final com.larpclient.module.q R;
   private static  boolean S;
   private static Supplier<nv> f;
   private static Supplier<nv> B;
   private nv X;
   private long N;
   private LocalPlayer e;
   private Object d;
   private static  String Y;
   private String V;
   private String q;
   private String k;
   private static  String[] a;
   private static  String[] b;

   public v1() {
      super("Aim Assist", "Gently pulls your aim toward targets while you're aiming", Category.COMBAT, -1);
      boolean var10000 = v4.d;
      this.K = this.addSetting(new z("Anubis Speed", "Maximum correction in degrees per second, varied slightly for each target", 60.0, 10.0, 180.0, 5.0) {
         private static  String d;

         @Override
         public String getDisplayName() {
            return d;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }
      });
      this.t = this.addSetting(new com.larpclient.module.q("Anubis Weapons Only", "Require a sword, axe, spear, mace or trident", true) {
         private static  String d;

         @Override
         public String getDisplayName() {
            return d;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }
      });
      boolean var1 = var10000;
      this.R = this.addSetting(new com.larpclient.module.q("Anubis Vertical", "Also ease pitch toward the target's core", true) {
         private static  String d;

         @Override
         public String getDisplayName() {
            return d;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }
      });
      this.V = "Waiting for input";
      this.q = "";
      this.k = "";
      E = this;
      Iterator var2 = this.getSettings().iterator();

      while (true) {
         if (var2.hasNext()) {
            p var3 = (p)var2.next();
            if (var1) {
               break;
            }

            var3.h(var1x -> this.h("Settings changed"));
            if (!var1) {
               continue;
            }
         }

         this.H();
         break;
      }
   }

   private void H() {
      boolean var10000 = v4.d;
      Iterator var2 = List.of(
            new com.larpclient.module.q("Require Attack", "Retired profile value", true),
            new com.larpclient.module.q("Weapons Only", "Retired profile value", true),
            new com.larpclient.module.q("Players Only", "Retired profile value", true),
            new com.larpclient.module.q("Vertical Assistance", "Retired profile value", false),
            new z("Range", "Retired profile value", 3.0, 0.5, 6.0, 0.25),
            new z("Aim Cone", "Retired profile value", 60.0, 10.0, 180.0, 5.0),
            new z("Correction Speed", "Retired profile value", 60.0, 5.0, 180.0, 5.0)
         )
         .iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         p var3 = (p)var2.next();
         this.addSetting(var3).N(() -> false);
         if (var1) {
            break;
         }
      }
   }

   private String l() {
      net.minecraft.client.Minecraft var5 = null;
      net.minecraft.client.Minecraft var8 = null;
      boolean var10000 = v4.d;
      Minecraft var2 = getMc();
      boolean var1 = var10000;
      Minecraft var3 = var2;
      if (!var1) {
         if (var2.player == null) {
            return "Waiting for world";
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.level == null) {
            return "Waiting for world";
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3.gameMode == null) {
            return "Waiting for world";
         }

         var3 = var2;
      }

      label146: {
         LocalPlayer var4 = var3.player;
         if (!var1) {
            if (!var3.player.isAlive()) {
               return "Paused: player unavailable";
            }

            var5 = var2;
            if (var1) {
               break label146;
            }

            var4 = var2.player;
         }

         if (var4.isSpectator()) {
            return "Paused: player unavailable";
         }

         var5 = var2;
      }

      if (!var1) {
         if (var5.player.isSleeping()) {
            return "Paused: player unavailable";
         }

         var5 = var2;
      }

      if (!var1) {
         if (var5.gui.screen() != null) {
            return "Paused: menu open";
         }

         var5 = var2;
      }

      if (!var1) {
         if (var5.gui.overlay() != null) {
            return "Paused: menu open";
         }

         var5 = var2;
      }

      if (!var1) {
         if (!var5.isWindowActive()) {
            return "Paused: mouse not captured";
         }

         var5 = var2;
      }

      if (!var1) {
         if (!var5.mouseHandler.isMouseGrabbed()) {
            return "Paused: mouse not captured";
         }

         var5 = var2;
      }

      if (var5.getCameraEntity() != var2.player) {
         return "Paused: camera is on another entity";
      }

      qe.i var6 = qe.E$qei();
      if (!var1) {
         if (var6 == qe.i.K) {
            label151: {
               var10000 = h_.D();
               if (!var1) {
                  if (var10000) {
                     return "Paused: rotation held by " + N(h_.v());
                  }

                  var8 = var2;
                  if (var1) {
                     break label151;
                  }

                  var10000 = var2.player.isUsingItem();
               }

               if (var10000) {
                  return "Paused: using an item";
               }

               var8 = var2;
            }

            Object var9 = var8.options.keyUse;
            if (!var1) {
               if (var8.options.keyUse.isDown()) {
                  return "Paused: using an item";
               }

               var9 = this.t.getValue();
            }

            boolean var10 = (Boolean)var9;
            if (!var1) {
               if (!var10) {
                  return null;
               }

               var10 = p(var2.player);
            }

            if (!var10) {
               return "Waiting for a melee weapon";
            }

            return null;
         }

         var6 = qe.E$qei();
      }

      return "Paused: camera held by " + N(var6);
   }

   private static String N(Enum<?> var0) {
      boolean var1 = v4.d;
      Enum var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return "another module";
         }

         var10000 = var0;
      }

      String var2 = var10000.name().replace('_', ' ').toLowerCase(Locale.ROOT);
      return Character.toUpperCase(var2.charAt(0)) + var2.substring(1);
   }

   private static boolean p(Player var0) {
      boolean var10000 = v4.d;
      ItemStack var2 = var0.getMainHandItem();
      boolean var1 = var10000;
      var10000 = var2.is(ItemTags.SWORDS);
      if (!var1) {
         if (!var10000) {
            var10000 = var2.is(ItemTags.AXES);
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var2.is(ItemTags.SPEARS);
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var2.is(Items.MACE);
                  if (var1) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var2.is(Items.TRIDENT);
                     if (var1) {
                        return var10000;
                     }

                     if (!var10000) {
                        return false;
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static void v(Player var0, Entity var1) {
      v1 var3 = E;
      boolean var2 = v4.d;
      Minecraft var4 = getMc();
      if (var3 != null) {
         Player var10000 = var0;
         if (!var2) {
            if (var0 != var4.player) {
               return;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (!(var10000 instanceof Player)) {
               return;
            }

            var10000 = var1;
         }

         Player var5 = var10000;
         var10000 = var5;
         if (!var2) {
            if (!var5.isAlive()) {
               return;
            }

            var10000 = var5;
         }

         if (!var2) {
            if (var10000.isRemoved()) {
               return;
            }

            var10000 = var5;
         }

         if (var10000.level() == var4.level) {
            nv var6 = var3.W();
            nv var8 = var6;
            if (!var2) {
               if (var6 == null) {
                  return;
               }

               var8 = var6;
            }

            var8.hit(var5, System.nanoTime() / 1000000L);
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static nv.h v(LocalPlayer var0, double var1, double var3, double var5) {
      v1 var8 = E;
      boolean var7 = v4.d;
      v1 var10000 = var8;
      if (!var7) {
         if (var8 == null) {
            return nv.h.STILL;
         }

         var10000 = var8;
      }

      if (var7) {
         try {
            return var10000.e(var0, var1, var3, var5);
         } catch (RuntimeException var10) {
            var8.h("Paused: aim correction failed");
            gw.F("AimAssist", "Mouse correction failed; disabling and retaining native input", var10);
            var8.disable();
            return nv.h.STILL;
         }
      } else {
         if (!var10000.isRuntimeActive()) {
            return nv.h.STILL;
         }

         label18:
         try {
            var10000 = var8;
            break label18;
         } catch (RuntimeException var11) {
            var8.h("Paused: aim correction failed");
            gw.F("AimAssist", "Mouse correction failed; disabling and retaining native input", var11);
            var8.disable();
            return nv.h.STILL;
         }
      }
   }

   private nv.h e(LocalPlayer var1, double var2, double var4, double var6) {
      boolean var10000 = v4.d;
      String var9 = this.l();
      boolean var8 = var10000;
      if (var9 == null && var1 == mc.player) {
         nv var10 = this.O();
         if (!var8) {
            if (var10 == null) {
               this.h("Waiting for the feature to load");
               return nv.h.STILL;
            }

            this.I(var1, var10);
         }

         nv.h var11 = var10.frame(
            var1, var2, var4, var6, System.nanoTime() / 1000000L, this.n.getValue(), this.Q.getValue(), this.K.getValue(), this.R.getValue()
         );
         this.B(var10.status());
         return var11;
      } else {
         String var10001 = var9;
         if (!var8) {
            var10001 = var9 == null ? "Waiting for input" : var9;
         }

         this.h(var10001);
         return nv.h.STILL;
      }
   }

   private void I(LocalPlayer var1, nv var2) {
      label20: {
         boolean var3 = v4.d;
         Object var10000 = this;
         if (!var3) {
            if (this.e != var1) {
               break label20;
            }

            var10000 = this.d;
         }

         if (var10000 == mc.level) {
            return;
         }
      }

      var2.bind(this.e != null, mc.level);
      this.h("Waiting for input");
      this.e = var1;
      this.d = mc.level;
   }

   private String k() {
      boolean var10000 = v4.d;
      nv var2 = this.W();
      boolean var1 = var10000;
      nv var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      return var3.nearestRejection(mc.player, this.n.getValue(), this.Q.getValue());
   }

   private void B(String var1) {
      boolean var2 = v4.d;
      v1 var10000 = this;
      if (!var2) {
         if (this.V.equals(var1)) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         var10000.V = var1;
         if (var1.equals("No eligible target")) {
            return;
         }

         var10000 = this;
      }

      var10000.q = "";
   }

   private void i() {
      boolean var1 = v4.d;
      String var10000 = this.V;
      if (!var1) {
         if (this.V.equals("No eligible target")) {
            this.q = this.k();
         }

         var10000 = this.V + this.q;
      }

      String var2 = var10000;
      long var3 = System.nanoTime() / 1000000L;
      byte var5 = (byte)(var2.equals(this.k) ? 1 : 0);
      if (!var1) {
         if (var5 != 0) {
            return;
         }

         long var6;
         var5 = (byte)((var6 = var3 - this.N - 1000L) == 0L ? 0 : (var6 < 0L ? -1 : 1));
      }

      if (var5 >= 0) {
         this.N = var3;
         this.k = var2;
         gw.C(b(10517, 24409), "{}", var2);
      }
   }

   private void h(String var1) {
      boolean var2 = v4.d;
      nv var3 = this.W();
      if (!var2) {
         if (var3 != null) {
            var3.reset();
         }

         this.B(var1);
      }
   }

   private nv O() {
      boolean var1 = v4.d;
      nv var2;
      if (S) {
         var2 = f;
         if (!var1) {
            if (f == null) {
               return null;
            }

            var2 = f.get();
         }

         var2 = var2;
      } else {
         var2 = this.w();
      }

      return var2;
   }

   private nv W() {
      boolean var1 = v4.d;
      nv var2;
      if (S) {
         var2 = B;
         if (!var1) {
            if (B == null) {
               return null;
            }

            var2 = B.get();
         }

         var2 = var2;
      } else {
         var2 = this.w();
      }

      return var2;
   }

   private nv w() {
      boolean var1 = v4.d;
      v1 var10000 = this;
      if (!var1) {
         if (this.X == null) {
            this.X = new bp();
         }

         var10000 = this;
      }

      return var10000.X;
   }

   public static void V(Supplier<nv> var0, Supplier<nv> var1) {
      if (!S) {
         throw new IllegalStateException("The streamed Aim Assist host requires its bootstrap marker");
      }

      f = Objects.requireNonNull(var0);
      B = Objects.requireNonNull(var1);
   }

   public static void J(LocalPlayer var0) {
      v1 var2 = E;
      boolean var1 = v4.d;
      v1 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.e != var0) {
            return;
         }

         var10000 = var2;
      }

      var10000.h("Waiting for input");
   }

   public static void u() {
      v1 var1 = E;
      boolean var0 = v4.d;
      if (var1 != null) {
         Minecraft var2;
         label51: {
            var2 = getMc();
            nv var3 = var1.W();
            nv var10000 = var3;
            if (!var0) {
               if (var3 == null) {
                  break label51;
               }

               var10000 = var3;
            }

            var10000.expireHit(var2.level, System.nanoTime() / 1000000L);
         }

         v1 var5 = var1;
         if (!var0) {
            if (!var1.isRuntimeActive()) {
               var1.h("Waiting for input");
               return;
            }

            var5 = var1;
         }

         String var4;
         label43: {
            var4 = var5.l();
            if (var4 == null) {
               var5 = var1;
               if (var0) {
                  break label43;
               }

               if (var1.e == var2.player) {
                  var5 = var1;
                  if (var0) {
                     break label43;
                  }

                  if (var1.d == var2.level) {
                     return;
                  }
               }
            }

            var5 = var1;
         }

         String var10001 = var4;
         if (!var0) {
            var10001 = var4 == null ? "Waiting for input" : var4;
         }

         var5.h(var10001);
      }
   }

   @Override
   public void onTick() {
      u();
      this.i();
   }

   @Override
   public void onEnable() {
      this.h("Waiting for input");
      this.k = "";
      gw.C("AimAssist", "Aim assistance active; range={}, FOV={}, speed={}, weapons={}, vertical={}", this.n.getValue(), this.Q.getValue(), this.K.getValue(), this.t.getValue(), this.R.getValue());
   }

   @Override
   public void onDisable() {
      this.h("Waiting for input");
      this.e = null;
      this.d = null;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M);
   }

   @Override
   public String getStatus() {
      return this.V + this.q;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
