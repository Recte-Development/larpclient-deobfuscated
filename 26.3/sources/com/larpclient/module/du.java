package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.fc;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.network.protocol.Packet;

public class du extends Module {
   private static  String q;
   private static  boolean K;
   private static Supplier<fc> U;
   private static Supplier<fc> C;
   private static du D;
   private final fc m;
   private fc b;
   private static  String[] a;
   private static  String[] c;

   public du() {
      super("NoFall", "Tries to cut down fall damage", Category.MOVEMENT, -1);
      this.m = K ? null : new com.larpclient.loader.features.q5.d();
      this.b = this.m;
      D = this;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   private fc L() {
      boolean var1 = d0.Q;
      if (!K) {
         return this.m;
      }

      fc var3;
      label31: {
         var3 = U;
         if (!var1) {
            if (U == null) {
               var3 = null;
               break label31;
            }

            var3 = U.get();
         }

         var3 = var3;
      }

      fc var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.b) {
            this.b = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               gw.a("No Fall", "Ground reports attached");
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private fc a() {
      boolean var1 = d0.Q;
      fc var2;
      if (K) {
         var2 = C;
         if (!var1) {
            if (C == null) {
               return null;
            }

            var2 = C.get();
         }

         var2 = var2;
      } else {
         var2 = this.m;
      }

      return var2;
   }

   public static void Q(Supplier<fc> var0, Supplier<fc> var1) {
      if (!K) {
         throw new IllegalStateException("The streamed NoFall host requires its bootstrap marker");
      }

      U = Objects.requireNonNull(var0);
      C = Objects.requireNonNull(var1);
   }

   public static boolean f(boolean var0) {
      boolean var10000 = d0.Q;
      du var2 = D;
      LocalPlayer var3 = getMc().player;
      boolean var1 = var10000;
      if (var2 != null && var3 != null) {
         fc var4 = var2.L();
         fc var5 = var4;
         if (!var1) {
            if (var4 == null) {
               return var0;
            }

            var5 = var4;
         }

         return var5.report(var3, var0, var2::isRuntimeActive);
      } else {
         return var0;
      }
   }

   public static boolean d(Packet<?> var0) {
      du var2 = D;
      boolean var1 = d0.Q;
      du var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      fc var3 = var10000.a();
      fc var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.holdGlideStart(var0);
      return var1 ? var5 : var5;
   }

   public static void q(LocalPlayer var0) {
      du var2 = D;
      boolean var1 = d0.Q;
      du var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      fc var3 = var10000.a();
      fc var4 = var3;
      if (!var1) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.afterPositionSent(var0);
   }

   public static void g(LocalPlayer var0) {
      du var2 = D;
      boolean var1 = d0.Q;
      if (var2 != null && var0 != null) {
         fc var3 = var2.a();
         fc var10000 = var3;
         if (!var1) {
            if (var3 == null) {
               return;
            }

            var10000 = var3;
         }

         var10000.corrected(var0);
      }
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      du var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Inactive";
         }

         var10000 = this;
      }

      fc var2 = var10000.a();
      fc var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "Fall protection active";
         }

         var3 = var2;
      }

      return var3.correctedFall() ? "Paused until landing (server corrected position)" : "Fall protection active";
   }

   @Override
   public void onEnable() {
      boolean var10000 = d0.Q;
      fc var2 = this.a();
      boolean var1 = var10000;
      fc var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.restart();
   }

   @Override
   public void onDisable() {
      boolean var10000 = d0.Q;
      fc var2 = this.a();
      boolean var1 = var10000;
      fc var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.restart();
   }

   @Override
   public void onTick() {
      boolean var1 = d0.Q;
      if (this.isInGame()) {
         IntegratedServer var2 = mc.getSingleplayerServer();
         if (var2 != null) {
            fc var3 = this.L();
            fc var10000 = var3;
            if (!var1) {
               if (var3 == null) {
                  return;
               }

               var10000 = var3;
            }

            var10000.tick(var2, mc.player.getUUID());
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
