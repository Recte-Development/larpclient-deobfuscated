package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.oj;
import com.larpclient.module.ot;
import com.larpclient.module.wm;
import com.larpclient.update.UpdateRuntime;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;

public final class mz {
   private static  kz K;
   private static volatile boolean x;
   private static volatile String X;
   public static boolean Y;
   private static  String[] a;
   private static  String[] b;

   private mz() {
   }

   public static kz c() {
      boolean var10000 = Y;
      com.larpclient.loader.pv var1 = com.larpclient.loader.pv.Z();
      boolean var0 = var10000;
      com.larpclient.loader.pv var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return K;
         }

         var2 = var1;
      }

      return var2.f().I();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static boolean u() {
      boolean var0 = Y;
      com.larpclient.loader.pv var1 = com.larpclient.loader.pv.Z();
      label18:
      if (var0) {
         try {
            return true;
         } catch (IOException | RuntimeException var3) {
            gw.F("Config", "Loader interface preferences could not be saved", var3);
            return false;
         }
      } else {
         if (var1 == null) {
            return false;
         }

         try {
            var1.f().T();
            break label18;
         } catch (IOException | RuntimeException var4) {
            gw.F("Config", "Loader interface preferences could not be saved", var4);
            return false;
         }
      }
   }

   public static void K() {
      x = true;
   }

   public static void B() {
      boolean var0 = Y;
      if (!var0) {
         if (!x) {
            return;
         }

         x = false;
         u();
      }
   }

   public static boolean i() {
      return c().a;
   }

   public static void U(Screen var0) {
      UpdateRuntime.open(var0);
   }

   public static boolean I() {
      return c().b;
   }

   public static PlayerSkin l(UUID var0, PlayerSkin var1) {
      return s9.i(var0, var1);
   }

   public static boolean k() {
      return UpdateRuntime.notice();
   }

   public static void W() {
      UpdateRuntime.noticeShown();
   }

   public static String H() {
      return UpdateRuntime.noticeTitle();
   }

   public static String q() {
      return UpdateRuntime.noticeAction();
   }

   public static String d() {
      return UpdateRuntime.noticeDetail();
   }

   public static void y() {
      UpdateRuntime.later();
   }

   static ro j() {
      return kw.q;
   }

   public static List<Module> i$ListModule() {
      return com.larpclient.loader.pv.Z().E();
   }

   public static List<Module> s() {
      return com.larpclient.loader.pv.Z().S();
   }

   public static Module t(String var0) {
      return com.larpclient.loader.pv.Z().A(var0);
   }

   public static String K$String() {
      return com.larpclient.loader.pv.Z().f().x();
   }

   public static String f() {
      return X;
   }

   public static void H$V() {
      boolean var10000 = Y;
      com.larpclient.loader.pv var1 = com.larpclient.loader.pv.Z();
      boolean var0 = var10000;
      com.larpclient.loader.pv var5 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var5 = var1;
      }

      bm var2 = var5.f();

      try {
         var2.E();
         X = "";
      } catch (IOException | RuntimeException var4) {
         X = "Save failed. Changes are retained for retry; see the Config log.";
         gw.F("Config", "Loader profile " + var2.x() + " could not be saved", var4);
      }

      K();
   }

   public static boolean U(boolean var0) {
      com.larpclient.kz var6 = null;
      kz var2 = c();
      boolean var10000 = Y;
      List var3 = i();
      boolean var1 = var10000;
      String var4 = K$String();
      var10000 = var0;
      if (!var1) {
         label22: {
            if (var0) {
               var6 = var2;
               if (var1) {
                  break label22;
               }

               if (var2.U.n()) {
                  var6 = var2;
                  if (var1) {
                     break label22;
                  }

                  if (!var2.U.t(false, var3, var4, mz::u)) {
                     return false;
                  }
               }
            }

            var6 = var2;
         }

         var10000 = var6.O.E(var0, var3, var4, mz::u);
      }

      return var10000;
   }

   public static boolean m(boolean var0) {
      com.larpclient.kz var6 = null;
      kz var2 = c();
      boolean var10000 = Y;
      List var3 = i();
      boolean var1 = var10000;
      String var4 = K$String();
      var10000 = var0;
      if (!var1) {
         label22: {
            if (var0) {
               var6 = var2;
               if (var1) {
                  break label22;
               }

               if (var2.O.q()) {
                  var6 = var2;
                  if (var1) {
                     break label22;
                  }

                  if (!var2.O.E(false, var3, var4, mz::u)) {
                     return false;
                  }
               }
            }

            var6 = var2;
         }

         var10000 = var6.U.t(var0, var3, var4, mz::u);
      }

      return var10000;
   }

   public static int g() {
      return com.larpclient.loader.pv.z$I();
   }

   public static void J(int var0) {
      com.larpclient.loader.pv.v(var0);
   }

   public static String C() {
      return com.larpclient.auth.v.R();
   }

   public static boolean D() {
      return true;
   }

   public static void b(Screen var0) {
      gw.C("Auth", "License change requested from Settings > Account");
      com.larpclient.auth.v.l();
      Minecraft.getInstance().gui.setScreen(new com.larpclient.auth.o(var0));
   }

   public static boolean h() {
      return true;
   }

   public static boolean c(boolean var0) {
      boolean var10000 = Y;
      com.larpclient.loader.pv var2 = com.larpclient.loader.pv.Z();
      boolean var1 = var10000;
      if (var2 == null) {
         return false;
      }

      kz var3 = c();
      boolean var4 = var3.Y;
      if (!var1) {
         if (var4 == var0) {
            return true;
         }

         var3.Y = var0;
         if (var1) {
            return true;
         }
      }

      if (!u()) {
         var3.Y = var4;
         return false;
      } else {
         var2.X().A(var0);
         return true;
      }
   }

   public static ak i$ak() {
      y var0 = y.current();
      return new ak(var0.account() != null ? var0.account().name() : null, var0.state().l(), var0.state().r());
   }

   public static boolean G(GuiGraphicsExtractor var0, int var1, int var2, int var3) {
      return mz.k.n.z(var0, var1, var2, var3);
   }

   public static boolean X(
      GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, float var9, List<wm.n> var10, List<gy> var11
   ) {
      boolean var10000 = Y;
      com.larpclient.loader.pv var13 = com.larpclient.loader.pv.Z();
      boolean var12 = var10000;
      com.larpclient.loader.pv var14 = var13;
      if (!var12) {
         if (var13 == null) {
            return mz.i.U.S(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         }

         var14 = var13;
      }

      var14.K();
      return mz.i.U.S(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public static boolean q$Z() {
      return ot.g();
   }

   public static boolean Y(Module var0) {
      return ot.K(var0);
   }

   public static boolean Z() {
      return true;
   }

   public static void i(boolean var0) {
      com.larpclient.loader.pv.Z().I(var0);
   }

   public static boolean b(p1 var0) {
      return oj.i(var0);
   }

   public static boolean I(p1 var0) {
      return oj.F(var0);
   }

   public static boolean i(p1 var0, double var1, double var3, int var5, kk var6) {
      return oj.P(var0, var1, var3, var5, var6);
   }

   public static boolean R(kk var0, double var1, double var3) {
      return oj.V(var0, var1, var3);
   }

   public static void o(GuiGraphicsExtractor var0, p1 var1, kk var2, int var3, int var4) {
      oj.n(var0, var1, var2, var3, var4);
   }

   public static boolean U$Z(Screen var0) {
      return var0 instanceof c;
   }

   public static Identifier r() {
      return n.o();
   }

   public static boolean V() {
      return hw.K();
   }

   public static String F() {
      return UpdateRuntime.offeredVersion();
   }

   public static String j$String() {
      return UpdateRuntime.status();
   }

   public static String O() {
      return UpdateRuntime.statusDetail();
   }

   public static String Q() {
      return UpdateRuntime.releaseNotes();
   }

   public static boolean b(boolean var0) {
      return UpdateRuntime.automatic(var0);
   }

   public static void G() {
      UpdateRuntime.primary();
   }

   public static String y$String() {
      return UpdateRuntime.primaryLabel();
   }

   public static boolean L() {
      return UpdateRuntime.primaryEnabled();
   }

   public static void s$V() {
      UpdateRuntime.secondary();
   }

   public static String U() {
      return UpdateRuntime.secondaryLabel();
   }

   public static boolean J() {
      return UpdateRuntime.secondaryEnabled();
   }

   public static boolean n() {
      return UpdateRuntime.skip();
   }

   public static boolean W$Z() {
      return UpdateRuntime.skippable();
   }

   public static boolean b(bk.z var0) {
      boolean var10000 = Y;
      Objects.requireNonNull(var0);
      boolean var1 = var10000;
      kz var2 = c();
      bk.z var3 = var2.Zu;
      if (!var1) {
         if (var0 == var3) {
            return true;
         }

         var2.Zu = var0;
         if (var1) {
            return true;
         }
      }

      if (!u()) {
         var2.Zu = var3;
         return false;
      } else {
         k8.E = var0;
         return true;
      }
   }

   public static boolean Y(boolean var0) {
      boolean var10000 = Y;
      kz var2 = c();
      boolean var1 = var10000;
      kz var4 = var2;
      if (!var1) {
         if (var2.m == var0) {
            return true;
         }

         var4 = var2;
      }

      boolean var3 = var4.m;
      if (!var1) {
         var2.m = var0;
         if (!u()) {
            var2.m = var3;
            return false;
         }

         aq.d = var0;
      }

      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class i {
      static final bi U = new bi();
   }

   private static final class k {
      static final r1 n = new r1();
   }
}
