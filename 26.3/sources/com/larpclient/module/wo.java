package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.fj;
import io.netty.channel.ChannelFutureListener;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;

public final class wo extends Module {
   private static wo H;
   private final z V = this.addSetting(new z("Delay", "Delay native movement and its input state in milliseconds", 200.0, 0.0, 1000.0, 10.0));
   private final com.larpclient.module.q A = this.addSetting(new com.larpclient.module.q("Grim Compatibility", "Hold ping and chunk replies with movement. Off flags on Grim", false));
   private static LocalPlayer G;
   private static ClientLevel Y;
   private static ClientPacketListener j;
   private static  boolean a;
   private static Supplier<fj> p;
   private static Supplier<fj> c;
   private final fj m;
   private fj q;
   private final fj.d O;
   private static  String[] b;
   private static  String[] d;

   public wo() {
      super("Fake Lag", "Holds back your movement updates so you look laggy", Category.PLAYER, -1);
      this.m = a ? null : new com.larpclient.loader.features.q5.c();
      this.q = this.m;
      this.O = new fj.d() {
         @Override
         public Minecraft client() {
            return wo.mc;
         }

         @Override
         public int delay() {
            return wo.this.V.getValue().intValue();
         }

         @Override
         public boolean compatibility() {
            return wo.this.A.getValue();
         }

         @Override
         public boolean resendMatches(LocalPlayer var1, ClientLevel var2, ClientPacketListener var3) {
            return wo.G == var1 && wo.Y == var2 && wo.j == var3;
         }

         @Override
         public boolean resendPending() {
            return wo.G != null;
         }

         @Override
         public void requestResend(LocalPlayer var1, ClientLevel var2, ClientPacketListener var3) {
            wo.G = var1;
            wo.Y = var2;
            wo.j = var3;
         }

         @Override
         public void clearResendFor(LocalPlayer var1) {
            if (wo.G == var1) {
               wo.N();
            }
         }
      };
      H = this;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public String getStatus() {
      boolean var1;
      wo var3;
      label35: {
         var1 = w8.S;
         Object var10000 = this;
         if (!var1) {
            if (!this.isRuntimeActive()) {
               return "Inactive";
            }

            var3 = this;
            if (var1) {
               break label35;
            }

            var10000 = this.V.getValue();
         }

         if ((Double)var10000 == 0.0) {
            return "No delay";
         }

         var3 = this;
      }

      fj var2 = var3.F();
      fj var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return "Waiting for the feature to load";
         }

         var4 = var2;
      }

      return var4.status();
   }

   public static boolean G() {
      boolean var0 = w8.S;
      wo var10000 = H;
      if (!var0) {
         if (H == null) {
            return false;
         }

         var10000 = H;
      }

      boolean var1 = var10000.isRuntimeActive();
      return var0 ? var1 : var1;
   }

   private fj o() {
      boolean var1 = w8.S;
      if (!a) {
         return this.m;
      }

      fj var3;
      label31: {
         var3 = p;
         if (!var1) {
            if (p == null) {
               var3 = null;
               break label31;
            }

            var3 = p.get();
         }

         var3 = var3;
      }

      fj var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.q) {
            this.q = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               gw.a("FakeLag", "Delayed movement stream attached");
               var2.enable(this.O);
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private fj F() {
      boolean var1 = w8.S;
      if (!a) {
         return this.m;
      }

      fj var3;
      label36: {
         var3 = c;
         if (!var1) {
            if (c == null) {
               var3 = null;
               break label36;
            }

            var3 = c.get();
         }

         var3 = var3;
      }

      fj var2 = var3;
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
         return var3 == this.q ? var2 : null;
      }
   }

   public static void n(Supplier<fj> var0, Supplier<fj> var1) {
      if (!a) {
         throw new IllegalStateException("The streamed Fake Lag host requires its bootstrap marker");
      }

      p = Objects.requireNonNull(var0);
      c = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      boolean var10000 = w8.S;
      fj var2 = this.F();
      boolean var1 = var10000;
      fj var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.enable(this.O);
   }

   @Override
   public void onDisable() {
      boolean var10000 = w8.S;
      fj var2 = this.F();
      boolean var1 = var10000;
      fj var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.disable(this.O);
   }

   @Override
   public void onTick() {
      boolean var10000 = w8.S;
      fj var2 = this.o();
      boolean var1 = var10000;
      fj var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.O);
   }

   private static void N() {
      G = null;
      Y = null;
      j = null;
   }

   public static void C() {
      N();
   }

   public static boolean Z(LocalPlayer var0) {
      boolean var1 = w8.S;
      LocalPlayer var10000 = G;
      if (!var1) {
         if (G == null) {
            return false;
         }

         var10000 = G;
      }

      label40:
      if (var10000 == var0) {
         Minecraft var2 = getMc();
         if (!var1) {
            if (var2 == null) {
               break label40;
            }

            var2 = getMc();
         }

         if (!var1) {
            if (var2.player != var0) {
               break label40;
            }

            var2 = getMc();
         }

         if (!var1) {
            if (var2.level != Y) {
               break label40;
            }

            var2 = getMc();
         }

         if (var2.getConnection() == j) {
            N();
            return true;
         }
      }

      N();
      return false;
   }

   public static boolean p(Connection var0, Packet<?> var1, ChannelFutureListener var2, boolean var3) {
      boolean var4;
      wo var5;
      wo var9;
      label62: {
         var5 = H;
         var4 = w8.S;
         Minecraft var6 = getMc();
         if (var5 != null) {
            Minecraft var10000 = var6;
            if (!var4) {
               if (var6 == null) {
                  return false;
               }

               var10000 = var6;
            }

            boolean var8 = var10000.isSameThread();
            if (var4) {
               return var8;
            }

            if (var8) {
               var9 = var5;
               if (var4) {
                  break label62;
               }

               if (var5.isRuntimeActive()) {
                  var9 = var5;
                  break label62;
               }
            }
         }

         return false;
      }

      fj var7 = var9.F();
      fj var10 = var7;
      if (!var4) {
         if (var7 == null) {
            return false;
         }

         var10 = var7;
      }

      boolean var11 = var10.intercept(var5.O, var0, var1, var2, var3);
      return var4 ? var11 : var11;
   }

   public static void N(LocalPlayer var0) {
      wo var2 = H;
      boolean var1 = w8.S;
      wo var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.isRuntimeActive()) {
            return;
         }

         var10000 = var2;
      }

      fj var3 = var10000.F();
      fj var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.corrected(var2.O, var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
