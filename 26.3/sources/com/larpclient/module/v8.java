package com.larpclient.module;

import com.larpclient.loader.u8;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;

public final class v8 extends Module {
   private static v8 P;
   private final i t = this.addSetting(new i("Mode", "When to protect your offhand", "Health", "Health", "Always"));
   private final z X = this.addSetting(new z("Health", "Equip at or below this health; an empty offhand is always protected", 10.0, 1.0, 20.0, 0.5));
   private final com.larpclient.module.q o = this.addSetting(new com.larpclient.module.q("Include Absorption", "Count absorption hearts when comparing health", false));
   private final i n = this.addSetting(new i("Swap Mode", "Route from inventory to offhand", "Direct", "Direct", "Hotbar"));
   private final i h = this.addSetting(new i("Swap Style", "Legit stops and clicks like a player in the inventory; Instant clicks at once and gets flagged", "Instant", "Legit", "Instant"));
   private final z s = this.addSetting(new z("Click Delay", "Shortest pause in milliseconds before each legit inventory step", 100.0, 0.0, 1000.0, 10.0));
   private final z r = this.addSetting(new z("Click Delay Max", "Longest pause in milliseconds before each legit inventory step", 200.0, 0.0, 1000.0, 10.0));
   private final com.larpclient.module.q E = this.addSetting(new com.larpclient.module.q("Offhand Key", "Equip hotbar totems with the swap hands key, which works while moving", true));
   private final com.larpclient.module.q j = this.addSetting(new com.larpclient.module.q("Open Inventory", "Show the inventory during legit clicks, which also stops camera turns", false));
   private final z R = this.addSetting(new z("Delay", "Milliseconds before equipping", 0.0, 0.0, 1000.0, 10.0));
   private final z Q = this.addSetting(new z("Random Delay", "Maximum additional milliseconds, sampled once per equip", 0.0, 0.0, 1000.0, 10.0));
   private final com.larpclient.module.q w = this.addSetting(new com.larpclient.module.q("Hotbar Refill", "Keep spare totems in empty hotbar slots without replacing items", false));
   private final z a = this.addSetting(new z("Hotbar Reserves", "Desired number of hotbar slots holding spare totems", 1.0, 1.0, 9.0, 1.0));
   private final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q("In Inventory", "Allow swaps in the survival inventory when the cursor is empty", true));
   private final u8.e l = new u8.e() {
      @Override
      public Module module() {
         return v8.this;
      }

      @Override
      public i mode() {
         return v8.this.t;
      }

      @Override
      public z healthThreshold() {
         return v8.this.X;
      }

      @Override
      public com.larpclient.module.q absorption() {
         return v8.this.o;
      }

      @Override
      public i swapMode() {
         return v8.this.n;
      }

      @Override
      public i style() {
         return v8.this.h;
      }

      @Override
      public z clickDelay() {
         return v8.this.s;
      }

      @Override
      public z clickDelayMax() {
         return v8.this.r;
      }

      @Override
      public com.larpclient.module.q offhandKey() {
         return v8.this.E;
      }

      @Override
      public com.larpclient.module.q openInventory() {
         return v8.this.j;
      }

      @Override
      public z delay() {
         return v8.this.R;
      }

      @Override
      public z randomDelay() {
         return v8.this.Q;
      }

      @Override
      public com.larpclient.module.q refill() {
         return v8.this.w;
      }

      @Override
      public z reserves() {
         return v8.this.a;
      }

      @Override
      public com.larpclient.module.q inventoryScreen() {
         return v8.this.g;
      }
   };
   private static  boolean q;
   private static Supplier<u8> O;
   private static Supplier<u8> u;
   private u8 d;
   private u8 B;
   private boolean J;
   private static  String[] b;
   private static  String[] c;

   public v8() {
      super("AutoTotem", "Puts a totem in your offhand automatically", Category.COMBAT, -1);
      P = this;
      this.X.N(() -> this.t.b("Health"));
      this.o.N(() -> this.t.b("Health"));
      this.a.N(this.w::getValue);
      this.s.P(this.r).R("Click Delay");
      this.s.N(() -> this.h.b("Legit"));
      this.r.N(() -> this.h.b("Legit"));
      this.E.N(() -> this.h.b("Legit"));
      this.j.N(() -> this.h.b("Legit"));
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public void onEnable() {
      this.J = false;
      this.v();
   }

   @Override
   public void onDisable() {
      boolean var1 = v4.d;
      u8 var2 = this.g();
      if (!var1) {
         if (var2 != null) {
            var2.disable();
         }

         this.J = false;
      }
   }

   public static boolean K(LocalPlayer var0) {
      v8 var2 = P;
      boolean var1 = v4.d;
      if (var2 != null && var0 != null) {
         u8 var3 = var2.v();
         u8 var10000 = var3;
         if (!var1) {
            if (var3 == null) {
               return false;
            }

            var10000 = var3;
         }

         boolean var4 = var10000.holdsInput(var0);
         if (!var1) {
            if (!var4) {
               return false;
            }

            var4 = var2.isRuntimeActive();
         }

         return var1 ? var4 : var4;
      } else {
         return false;
      }
   }

   public static boolean R() {
      return J(false);
   }

   public static boolean j() {
      return J(true);
   }

   private static boolean J(boolean var0) {
      v8 var2 = P;
      boolean var1 = v4.d;
      v8 var10000 = var2;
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

      u8 var3 = var10000.v();
      u8 var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.busy(var0);
      return var1 ? var5 : var5;
   }

   public static void T(int var0, int var1, int var2) {
      boolean var10000 = v4.d;
      u8 var4 = r();
      boolean var3 = var10000;
      u8 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.serverSlot(var0, var1, var2);
   }

   public static void s(int var0) {
      boolean var10000 = v4.d;
      u8 var2 = r();
      boolean var1 = var10000;
      u8 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.serverInventory(var0);
   }

   public static void P(int var0, int var1) {
      boolean var10000 = v4.d;
      u8 var3 = r();
      boolean var2 = var10000;
      u8 var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.serverResync(var0, var1);
   }

   public static void e(Entity var0, byte var1) {
      boolean var10000 = v4.d;
      u8 var3 = r();
      boolean var2 = var10000;
      u8 var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.entityEvent(var0, var1);
   }

   public static void u() {
      boolean var10000 = v4.d;
      u8 var1 = r();
      boolean var0 = var10000;
      u8 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.timeSync();
   }

   public static void W() {
      boolean var10000 = v4.d;
      u8 var1 = r();
      boolean var0 = var10000;
      u8 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.swapSent();
   }

   private static u8 r() {
      v8 var1 = P;
      boolean var0 = v4.d;
      Minecraft var2 = getMc();
      v8 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (var10000.isRuntimeActive()) {
         Minecraft var3 = var2;
         if (!var0) {
            if (var2 == null) {
               return null;
            }

            var3 = var2;
         }

         if (!var0) {
            if (var3.player == null) {
               return null;
            }

            var3 = var2;
         }

         if (var3.isSameThread()) {
            return var1.v();
         }
      }

      return null;
   }

   @Override
   public void onTick() {
      boolean var10000 = v4.d;
      u8 var2 = this.v();
      boolean var1 = var10000;
      u8 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   private u8 v() {
      boolean var1;
      u8 var2;
      label71: {
         var1 = v4.d;
         if (q) {
            u8 var3;
            label65: {
               var3 = O;
               if (!var1) {
                  if (O == null) {
                     var3 = null;
                     break label65;
                  }

                  var3 = O.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label71;
            }
         }

         v8 var4 = this;
         if (!var1) {
            if (this.d == null) {
               this.d = new com.larpclient.loader.features.q2.t();
            }

            var4 = this;
         }

         var2 = var4.d;
      }

      u8 var5;
      var5 = var2;
      label57:
      if (!var1) {
         if (var2 != this.B) {
            this.B = var2;
            this.J = false;
            var5 = var2;
            if (var1) {
               break label57;
            }

            if (var2 != null) {
               var2.attach(this.l);
            }
         }

         var5 = var2;
      }

      if (!var1) {
         label47:
         if (var5 != null) {
            v8 var6 = this;
            if (!var1) {
               if (this.J) {
                  break label47;
               }

               var6 = this;
            }

            if (!var1) {
               if (!var6.isRuntimeActive()) {
                  break label47;
               }

               var6 = this;
            }

            var6.J = true;
            var2.enable();
         }

         var5 = var2;
      }

      return var5;
   }

   private u8 g() {
      boolean var1;
      u8 var3;
      var1 = v4.d;
      label36:
      if (q) {
         var3 = u;
         if (!var1) {
            if (u == null) {
               var3 = null;
               break label36;
            }

            var3 = u.get();
         }

         var3 = var3;
      } else {
         var3 = this.d;
      }

      u8 var2 = var3;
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
         return var3 == this.B ? var2 : null;
      }
   }

   public static void C(Supplier<u8> var0, Supplier<u8> var1) {
      if (!q) {
         throw new IllegalStateException("The streamed AutoTotem host requires its bootstrap marker");
      }

      O = Objects.requireNonNull(var0);
      u = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
