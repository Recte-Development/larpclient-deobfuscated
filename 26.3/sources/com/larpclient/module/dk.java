package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.r7;
import com.larpclient.loader.features.q5.nd;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public final class dk extends Module {
   private final z B;
   private final com.larpclient.module.q H;
   private final com.larpclient.module.q h;
   private final com.larpclient.module.q m;
   private String C;
   private static  boolean a;
   private static Supplier<com.larpclient.loader.m> t;
   private static Supplier<com.larpclient.loader.m> N;
   private final com.larpclient.loader.m.b x;
   private final com.larpclient.loader.m R;
   private com.larpclient.loader.m e;
   private static  String[] b;
   private static  String[] c;

   public dk() {
      boolean var10000 = d0.Q;
      super("Auto Elytra Swap", "Puts on your elytra after a pearl catch and goes back to your chestplate when someone is in range", Category.MOVEMENT, -1);
      this.B = this.addSetting(new z("Swap Range", "How close an opponent must be, in clear view, to swap back to your chestplate", 3.0, 1.0, 6.0, 0.1));
      this.H = this.addSetting(new com.larpclient.module.q("Start Gliding", "Open the elytra right after equipping it", true));
      this.h = this.addSetting(new com.larpclient.module.q("Swap On Landing", "Put your chestplate back when you land without reaching anyone", true));
      this.m = this.addSetting(new com.larpclient.module.q("Hotbar Only", "Only swap pieces in your hotbar and never click inventory slots, which anticheats can flag while you move", false));
      boolean var1 = var10000;
      this.C = "";
      this.x = new com.larpclient.loader.m.b() {
         @Override
         public Module module() {
            return dk.this;
         }

         @Override
         public boolean active() {
            return dk.this.isRuntimeActive();
         }

         @Override
         public double swapRange() {
            return dk.this.B.getValue();
         }

         @Override
         public boolean startGliding() {
            return dk.this.H.getValue();
         }

         @Override
         public boolean swapOnLanding() {
            return dk.this.h.getValue();
         }

         @Override
         public boolean hotbarOnly() {
            return dk.this.m.getValue();
         }

         @Override
         public boolean claimedByOther() {
            return dk.this.o();
         }

         @Override
         public void status(String var1) {
            dk.this.C = var1;
         }
      };
      this.R = a ? null : new nd();
      this.e = this.R;
      dk var2 = this;
      if (!var1) {
         if (this.R == null) {
            return;
         }

         var2 = this;
      }

      var2.R.attach(this.x);
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   @Override
   public String getStatus() {
      java.lang.String var5 = null;
      boolean var1 = d0.Q;
      dk var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      label29: {
         com.larpclient.loader.m var2 = var10000.v();
         com.larpclient.loader.m var4 = var2;
         if (!var1) {
            if (var2 == null) {
               var5 = null;
               break label29;
            }

            var4 = var2;
         }

         var5 = var4.phaseStatus();
      }

      String var3 = var5;
      String var6 = var3;
      if (!var1) {
         var6 = var3 != null ? var3 : this.C;
      }

      return var6;
   }

   private com.larpclient.loader.m u() {
      boolean var1 = d0.Q;
      if (!a) {
         return this.R;
      }

      com.larpclient.loader.m var3;
      label31: {
         var3 = t;
         if (!var1) {
            if (t == null) {
               var3 = null;
               break label31;
            }

            var3 = t.get();
         }

         var3 = var3;
      }

      com.larpclient.loader.m var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.e) {
            this.e = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               var2.attach(this.x);
               var2.enable();
               gw.a(b(14403, 6525), "Swap cycle attached");
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private com.larpclient.loader.m v() {
      boolean var1 = d0.Q;
      if (!a) {
         return this.R;
      }

      com.larpclient.loader.m var3;
      label36: {
         var3 = N;
         if (!var1) {
            if (N == null) {
               var3 = null;
               break label36;
            }

            var3 = N.get();
         }

         var3 = var3;
      }

      com.larpclient.loader.m var2 = var3;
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
         return var3 == this.e ? var2 : null;
      }
   }

   public static void f(Supplier<com.larpclient.loader.m> var0, Supplier<com.larpclient.loader.m> var1) {
      if (!a) {
         throw new IllegalStateException("The streamed Auto Elytra Swap host requires its bootstrap marker");
      }

      t = Objects.requireNonNull(var0);
      N = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      boolean var10000 = d0.Q;
      this.C = "";
      boolean var1 = var10000;
      com.larpclient.loader.m var2 = this.v();
      com.larpclient.loader.m var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.enable();
   }

   @Override
   public void onDisable() {
      boolean var10000 = d0.Q;
      com.larpclient.loader.m var2 = this.v();
      boolean var1 = var10000;
      com.larpclient.loader.m var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.disable();
   }

   private boolean o() {
      return r7.z(this);
   }

   @Override
   public void onTick() {
      boolean var1 = d0.Q;
      dk var10000 = this;
      if (!var1) {
         if (!this.isInGame()) {
            return;
         }

         var10000 = this;
      }

      com.larpclient.loader.m var2 = var10000.u();
      com.larpclient.loader.m var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
