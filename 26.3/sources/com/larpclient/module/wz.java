package com.larpclient.module;

import com.google.gson.JsonObject;
import com.larpclient.gw;
import com.larpclient.kf;
import com.larpclient.m4;
import com.larpclient.rm;
import com.larpclient.loader.pf;
import com.larpclient.loader.features.q3.i9;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.AllowChat;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.AllowCommand;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.scores.Objective;

public final class wz extends Module {
   private static  boolean s;
   private static Supplier<pf> C;
   private static Supplier<pf> j;
   private static volatile wz c;
   private volatile boolean d;
   private final com.larpclient.module.q V = this.addSetting(new com.larpclient.module.q(b(21945, -30349), b(21922, -7652), false));
   private final z X = this.addSetting(new z(b(21944, 7032), b(21946, 24402), 1000000.0, 0.0, 1.0E9, 0.01) {
      @Override
      public String getValueAsString() {
         return BigDecimal.valueOf(this.getValue()).stripTrailingZeros().toPlainString();
      }
   });
   private final z r = this.addSetting(new z(b(21942, 26625), b(21933, 30041), 0.0, 0.0, 10000.0, 1.0));
   private final com.larpclient.module.q R = this.addSetting(new com.larpclient.module.q(b(21948, 31242), b(21926, -16918), true));
   private final z n = this.addSetting(new z(b(21928, -18709), b(21951, 21566), 2.0, 0.0, 25.0, 0.5).P("%"));
   private final com.larpclient.module.q p = this.addSetting(new com.larpclient.module.q(b(21931, -1432), b(21943, 18941), true));
   private final com.larpclient.module.q g = this.addSetting(new com.larpclient.module.q(b(21947, -1741), b(21930, 6571), true));
   private final com.larpclient.module.q f = this.addSetting(new com.larpclient.module.q(b(21932, 23794), b(21927, -20428), true));
   private final com.larpclient.module.q u = this.addSetting(new com.larpclient.module.q(b(21925, 12484), b(21924, 30454), false));
   private final pf.y k = new pf.y() {
      @Override
      public boolean spoofMoney() {
         return wz.this.V.getValue();
      }

      @Override
      public boolean deductPayments() {
         return wz.this.R.getValue();
      }

      @Override
      public boolean showTax() {
         return wz.this.p.getValue();
      }

      @Override
      public boolean actionBar() {
         return wz.this.g.getValue();
      }

      @Override
      public boolean sound() {
         return wz.this.f.getValue();
      }

      @Override
      public BigDecimal configuredBalance() {
         return wz.this.k();
      }

      @Override
      public BigDecimal taxOn(BigDecimal var1) {
         return wz.this.b(var1);
      }

      @Override
      public Component errorMessage(String var1) {
         return wz.this.m(var1);
      }
   };
   private pf e;
   private pf Y;
   private static  String[] a;
   private static  String[] b;

   public wz() {
      super(b(21940, 9243), b(21936, 30457), Category.PLAYER, -1);
      c = this;
      this.X.N(this.V::getValue).h(var1 -> this.I());
      this.r.N(() -> false).h(var1 -> this.I());
      this.R.N(this.V::getValue);
      this.p.N(() -> {
         boolean var1 = w8.S;
         double var2;
         int var10000 = (var2 = this.n.getValue() - 0.0) == 0.0 ? 0 : (var2 < 0.0 ? -1 : 1);
         if (!var1) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return (var10000 != 0);
      });
      this.V.h(var1 -> this.I());
      ClientSendMessageEvents.ALLOW_COMMAND.register((AllowCommand)var1 -> {
         boolean var2 = w8.S;
         boolean var10000 = this.C(var1);
         if (!var2) {
            var10000 = !var10000;
         }

         return var10000;
      });
      ClientSendMessageEvents.ALLOW_CHAT.register((AllowChat)var1 -> {
         boolean var2 = w8.S;
         boolean var10000 = var1.strip().startsWith("/");
         if (!var2) {
            if (var10000) {
               var10000 = this.C(var1);
               if (var2) {
                  return var10000;
               }

               if (var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      });
      ClientReceiveMessageEvents.MODIFY_GAME.register(wz::m);
   }

   private boolean C(String var1) {
      return kf.A(this.m(), var1, this::c, wz::f);
   }

   private boolean m() {
      boolean var1 = w8.S;
      wz var10000 = this;
      if (!var1) {
         if (!this.d) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = rm.F(var10000);
      return var1 ? var2 : !var2;
   }

   @Override
   public void enable() {
      this.d = true;
      super.enable();
      this.d = this.isEnabled();
   }

   @Override
   public void disable() {
      this.d = false;
      this.I();
      super.disable();
   }

   private static void f(RuntimeException var0) {
      gw.F(b(21941, 8680), b(21949, -7521), var0);
   }

   private void c(kf.q var1) {
      boolean var10000 = w8.S;
      Minecraft var3 = getMc();
      boolean var2 = var10000;
      Minecraft var5 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var5 = var3;
      }

      if (!var2) {
         if (var5.level == null) {
            return;
         }

         var5 = var3;
      }

      if (var5.player != null) {
         pf var4 = this.K();
         if (!var2) {
            if (var4 == null) {
               gw.a(b(21940, 9243), b(21939, -11763));
               return;
            }

            var4.display(var1);
         }
      }
   }

   public static Component a(kf.q var0) {
      return c(var0, BigDecimal.ZERO);
   }

   public static Component c(kf.q var0, BigDecimal var1) {
      boolean var2 = w8.S;
      kf.q var10000 = var0;
      if (!var2) {
         if (!var0.valid()) {
            throw new IllegalArgumentException(b(21950, 12896));
         }

         var10000 = var0;
      }

      MutableComponent var3 = Component.literal("You paid " + var10000.player() + " ")
         .withStyle(var0x -> var0x.withColor(16777215))
         .append(Component.literal("$").withStyle(var0x -> var0x.withColor(64512)))
         .append(Component.literal(" " + kf.h(var0.amount())).withStyle(var0x -> var0x.withColor(16777215)));
      return var1.signum() <= 0
         ? var3
         : var3.append(Component.literal(b(21920, 26506)).withStyle(var0x -> var0x.withColor(11184810)))
            .append(Component.literal("$").withStyle(var0x -> var0x.withColor(64512)))
            .append(Component.literal(" " + kf.h(var1) + " tax)").withStyle(var0x -> var0x.withColor(11184810)));
   }

   public BigDecimal b(BigDecimal var1) {
      return var1.multiply(BigDecimal.valueOf(this.n.getValue())).movePointLeft(2).setScale(2, RoundingMode.HALF_UP);
   }

   private void I() {
      boolean var10000 = w8.S;
      pf var2 = this.Z();
      boolean var1 = var10000;
      pf var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   public z Q() {
      return this.X;
   }

   private BigDecimal k() {
      return BigDecimal.valueOf(this.r.getValue()).scaleByPowerOfTen(9).add(BigDecimal.valueOf(this.X.getValue())).min(kf.E);
   }

   public String E() {
      return this.k().stripTrailingZeros().toPlainString();
   }

   public static void h(JsonObject var0) {
      JsonObject var10000;
      label24: {
         boolean var1 = w8.S;
         var10000 = var0;
         String var10001 = b(21929, 21796);
         if (!var1) {
            if (!var0.has(var10001)) {
               return;
            }

            var10000 = var0;
            if (var1) {
               break label24;
            }

            var10001 = b(21923, 2775);
         }

         if (var10000.has(var10001)) {
            return;
         }

         var10000 = var0;
      }

      var10000.addProperty(b(21923, 2775), 0);
   }

   public String l(String var1) {
      try {
         BigDecimal var2 = kf.C(var1);
         BigDecimal var3 = BigDecimal.valueOf(1000000000L);
         this.X.Q(var2.remainder(var3).doubleValue());
         this.r.Q(var2.divideToIntegralValue(var3).doubleValue());
         return "";
      } catch (IllegalArgumentException var4) {
         return var4.getMessage();
      }
   }

   public String t() {
      java.math.BigDecimal var10 = null;
      boolean var1;
      Minecraft var2;
      boolean var8;
      label49: {
         label48: {
            var8 = w8.S;
            var2 = getMc();
            var1 = var8;
            Object var6 = this;
            if (!var1) {
               if (!this.m()) {
                  break label48;
               }

               var6 = this.V.getValue();
            }

            label43:
            if ((Boolean)var6) {
               Minecraft var7 = var2;
               if (!var1) {
                  if (var2 == null) {
                     break label43;
                  }

                  var7 = var2;
               }

               if (var7.level != null) {
                  var8 = true;
                  break label49;
               }
            }
         }

         var8 = false;
      }

      label52: {
         boolean var3 = var8;
         pf var4 = var3 ? this.K() : this.Z();
         pf var9 = var4;
         if (!var1) {
            if (var4 == null) {
               var10 = this.k();
               break label52;
            }

            var9 = var4;
         }

         var10 = var9.shownBalance(var3 ? var2.level : null);
      }

      BigDecimal var5 = var10;
      return "Balance: $ " + kf.h(var5);
   }

   public Component m(String var1) {
      return this.u.getValue() ? null : Component.literal("[Larp/FakePay] " + var1).withStyle(var0 -> var0.withColor(15834027));
   }

   public static MutableComponent w(MutableComponent var0, Component var1) {
      return E(var0, var1, "", "");
   }

   public static MutableComponent E(MutableComponent var0, Component var1, String var2, String var3) {
      wz var5 = c;
      boolean var4 = w8.S;
      Minecraft var6 = getMc();
      Object var10000 = var5;
      if (!var4) {
         if (var5 == null) {
            return var0;
         }

         var10000 = var5;
      }

      if (!var4) {
         if (!((wz)var10000).m()) {
            return var0;
         }

         var10000 = var5.V.getValue();
      }

      if ((Boolean)var10000) {
         Minecraft var8 = var6;
         if (!var4) {
            if (var6 == null) {
               return var0;
            }

            var8 = var6;
         }

         if (var8.level != null) {
            pf var7 = var5.K();
            pf var9 = var7;
            if (!var4) {
               if (var7 == null) {
                  return var0;
               }

               var9 = var7;
            }

            return var9.sidebarMoney(var6.level, var0, var1, var2, var3);
         }
      }

      return var0;
   }

   public static Component Z(Component var0) {
      boolean var10000 = w8.S;
      wz var2 = c;
      Minecraft var3 = getMc();
      boolean var1 = var10000;
      Component var5 = var0;
      if (!var1) {
         label47:
         if (var0 != null) {
            Object var6 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label47;
               }

               var6 = var2;
            }

            if (!var1) {
               if (!((wz)var6).m()) {
                  break label47;
               }

               var6 = var2.V.getValue();
            }

            label37:
            if ((Boolean)var6) {
               Minecraft var7 = var3;
               if (!var1) {
                  if (var3 == null) {
                     break label37;
                  }

                  var7 = var3;
               }

               if (var7.level != null) {
                  pf var4 = var2.K();
                  pf var8 = var4;
                  if (!var1) {
                     if (var4 == null) {
                        return var0;
                     }

                     var8 = var4;
                  }

                  return var8.tabMoney(var3.level, var0);
               }
            }
         }

         var5 = var0;
      }

      return var5;
   }

   public static Component m(Component var0, boolean var1) {
      wz var3 = c;
      boolean var2 = w8.S;
      Minecraft var4 = getMc();
      Component var10000 = var0;
      if (!var2) {
         label47:
         if (var0 != null) {
            Object var6 = var3;
            if (!var2) {
               if (var3 == null) {
                  break label47;
               }

               var6 = var3;
            }

            if (!var2) {
               if (!((wz)var6).m()) {
                  break label47;
               }

               var6 = var3.V.getValue();
            }

            label37:
            if ((Boolean)var6) {
               Minecraft var7 = var4;
               if (!var2) {
                  if (var4 == null) {
                     break label37;
                  }

                  var7 = var4;
               }

               if (var7.level != null) {
                  pf var5 = var3.K();
                  pf var8 = var5;
                  if (!var2) {
                     if (var5 == null) {
                        return var0;
                     }

                     var8 = var5;
                  }

                  return var8.balanceMessage(var4.level, var0, var1);
               }
            }
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static void v(Objective var0) {
      wz var2 = c;
      boolean var1 = w8.S;
      Minecraft var3 = getMc();
      Object var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!((wz)var10000).m()) {
            return;
         }

         var10000 = var2.V.getValue();
      }

      if ((Boolean)var10000) {
         Minecraft var5 = var3;
         if (!var1) {
            if (var3 == null) {
               return;
            }

            var5 = var3;
         }

         if (var5.level != null) {
            pf var4 = var2.K();
            pf var6 = var4;
            if (!var1) {
               if (var4 == null) {
                  return;
               }

               var6 = var4;
            }

            var6.diagnoseSidebar(var3.level, var0);
            return;
         }
      }
   }

   public static boolean j(Packet<?> var0) {
      wz var2 = c;
      boolean var1 = w8.S;
      wz var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var4 = var10000.m();
      if (var1) {
         return var4;
      } else if (var4) {
         String var3 = m4.F(var0);
         return var3 == null ? false : kf.A(true, var3, var1x -> {
            boolean var10000x = w8.S;
            Minecraft var3x = getMc();
            boolean var2x = var10000x;
            Minecraft var6 = var3x;
            if (!var2x) {
               if (var3x == null) {
                  return;
               }

               var6 = var3x;
            }

            ClientLevel var4x = var6.level;
            LocalPlayer var5 = var3x.player;
            var3x.execute(() -> {
               boolean var5x;
               Minecraft var9;
               label45: {
                  var5x = w8.S;
                  ClientLevel var10000xx = var4x;
                  if (!var5x) {
                     if (var4x == null) {
                        return;
                     }

                     var9 = var3x;
                     if (var5x) {
                        break label45;
                     }

                     var10000xx = var3x.level;
                  }

                  if (var10000xx != var4x) {
                     return;
                  }

                  var9 = var3x;
               }

               if (var9.player == var5) {
                  wz var10 = var2;
                  if (var5x) {
                     try {
                        var10.c(var1x);
                     } catch (RuntimeException var7) {
                        f(var7);
                     }
                  } else if (var2.m()) {
                     label30:
                     try {
                        var10 = var2;
                        break label30;
                     } catch (RuntimeException var8) {
                        f(var8);
                     }
                  }
               }
            });
            gw.a(b(21940, 9243), b(21937, -27309));
         }, wz::f);
      } else {
         return false;
      }
   }

   private pf K() {
      boolean var1;
      pf var2;
      label47: {
         var1 = w8.S;
         if (s) {
            pf var3;
            label41: {
               var3 = C;
               if (!var1) {
                  if (C == null) {
                     var3 = null;
                     break label41;
                  }

                  var3 = C.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label47;
            }
         }

         wz var4 = this;
         if (!var1) {
            if (this.e == null) {
               this.e = new i9();
            }

            var4 = this;
         }

         var2 = var4.e;
      }

      pf var5 = var2;
      if (!var1) {
         if (var2 != this.Y) {
            this.Y = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               var2.attach(this.k);
            }
         }

         var5 = var2;
      }

      return var5;
   }

   private pf Z() {
      boolean var1;
      pf var3;
      var1 = w8.S;
      label36:
      if (s) {
         var3 = j;
         if (!var1) {
            if (j == null) {
               var3 = null;
               break label36;
            }

            var3 = j.get();
         }

         var3 = var3;
      } else {
         var3 = this.e;
      }

      pf var2 = var3;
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
         return var3 == this.Y ? var2 : null;
      }
   }

   public static void e(Supplier<pf> var0, Supplier<pf> var1) {
      if (!s) {
         throw new IllegalStateException(b(21935, 3073));
      }

      C = Objects.requireNonNull(var0);
      j = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      this.I();
      gw.C(b(21940, 9243), b(21921, 17883));
   }

   @Override
   public void onDisable() {
      boolean var1 = w8.S;
      this.I();
      if (!var1) {
         if (!this.isEnabled()) {
            this.d = false;
         }

         gw.a(b(21940, 9243), b(21934, -19451));
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
