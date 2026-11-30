package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.features.q8.bj;
import java.util.Objects;
import java.util.function.Supplier;

public final class xu extends Module {
   private static  boolean v;
   private static  String o;
   private static Supplier<com.larpclient.loader.p> p;
   private static Supplier<com.larpclient.loader.p> D;
   private static xu s;
   public final com.larpclient.module.q L = this.addSetting(new com.larpclient.module.q("Share Appearance", "Retired sharing preference", false));
   public final com.larpclient.module.q h = this.addSetting(new com.larpclient.module.q("Receive Cosmetics", "Retired receive preference", true));
   private final com.larpclient.loader.p d;
   private com.larpclient.loader.p W;
   private static  String[] a;
   private static  String[] b;

   public xu() {
      super("LARP", "Copies someone's skin, cape and name on your screen only", Category.PLAYER, -1);
      this.d = v ? null : new bj();
      this.L.N(() -> false);
      this.h.N(() -> false);
      s = this;
   }

   public static xu i() {
      return s;
   }

   @Override
   public void onEnable() {
      this.E();
      if (this.W == null) {
         gw.C("Appearance", "LARP enabled; the appearance applies once its implementation attaches");
      }
   }

   @Override
   public void onTick() {
      this.E();
   }

   private void E() {
      boolean var10000 = wm.h;
      com.larpclient.loader.p var2 = this.K();
      boolean var1 = var10000;
      com.larpclient.loader.p var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      if (!var1) {
         if (var3 == this.W) {
            return;
         }

         this.W = var2;
         var3 = var2;
      }

      var3.activate();
   }

   @Override
   public void onDisable() {
      com.larpclient.loader.p var2 = this.S();
      boolean var10000 = wm.h;
      this.W = null;
      boolean var1 = var10000;
      com.larpclient.loader.p var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.deactivate();
   }

   @Override
   public String getStatus() {
      boolean var10000 = wm.h;
      String var2 = this.C();
      boolean var1 = var10000;
      String var3 = var2;
      if (!var1) {
         if (var2.isEmpty()) {
            return "" + "Local only";
         }

         var3 = var2;
      }

      return var3 + " · " + "Local only";
   }

   public String C() {
      boolean var10000 = wm.h;
      com.larpclient.loader.p var2 = this.S();
      boolean var1 = var10000;
      com.larpclient.loader.p var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var3 = var2;
      }

      return var3.status();
   }

   public boolean D() {
      boolean var10000 = wm.h;
      com.larpclient.loader.p var2 = this.S();
      boolean var1 = var10000;
      com.larpclient.loader.p var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      var10000 = var3.importing();
      return var1 ? var10000 : var10000;
   }

   public void m(String var1) {
      boolean var2 = wm.h;
      com.larpclient.loader.p var3 = this.K();
      if (!var2) {
         if (var3 == null) {
            gw.b("Appearance", "Copy of {} skipped: the appearance is not attached", var1);
            return;
         }

         var3.importUser(var1);
      }
   }

   public void f(String var1) {
      boolean var10000 = wm.h;
      com.larpclient.loader.p var3 = this.S();
      boolean var2 = var10000;
      com.larpclient.loader.p var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.report(var1);
   }

   private com.larpclient.loader.p K() {
      boolean var1 = wm.h;
      com.larpclient.loader.p var2;
      if (v) {
         var2 = p;
         if (!var1) {
            if (p == null) {
               return null;
            }

            var2 = p.get();
         }

         var2 = var2;
      } else {
         var2 = this.d;
      }

      return var2;
   }

   private com.larpclient.loader.p S() {
      boolean var1 = wm.h;
      com.larpclient.loader.p var2;
      if (v) {
         var2 = D;
         if (!var1) {
            if (D == null) {
               return null;
            }

            var2 = D.get();
         }

         var2 = var2;
      } else {
         var2 = this.d;
      }

      return var2;
   }

   public static void T(Supplier<com.larpclient.loader.p> var0, Supplier<com.larpclient.loader.p> var1) {
      if (!v) {
         throw new IllegalStateException("The streamed LARP host requires its bootstrap marker");
      }

      p = Objects.requireNonNull(var0);
      D = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
