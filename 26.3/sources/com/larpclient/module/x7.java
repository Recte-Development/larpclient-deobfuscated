package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.f_;
import com.larpclient.loader.features.q8.b6;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;

public final class x7 extends Module {
   private static  boolean e;
   private static Supplier<f_> S;
   private static Supplier<f_> o;
   private static x7 I;
   public final i i = this.addSetting(new i(b(-16216, 5054), b(-16218, -11572), b(-16214, -2532), b(-16209, 29238), b(-16213, 1351)));
   public final z k = this.addSetting(new z(b(-16217, -21859), b(-16207, -26546), 0.5, 0.1, 1.0, 0.05));
   public final i B = this.addSetting(new i(b(-16211, -14871), b(-16208, 20090), b(-16223, 29260), b(-16220, 9850), b(-16215, 604), b(-16203, -17392)));
   public final z m = this.addSetting(new z(b(-16224, 10588), b(-16222, 17132), 12.0, 2.0, 25.0, 1.0));
   private final f_ Q;
   private static  String[] a;
   private static  String[] b;

   public x7() {
      super(b(-16206, -12270), b(-16219, -6895), Category.RENDER, -1);
      this.Q = e ? null : new b6();
      I = this;
      this.B.N(() -> this.i.getValue().equals(b(-16209, 29238)));
      this.m.N(() -> this.i.getValue().equals(b(-16209, 29238)));
   }

   public static x7 Y() {
      return I;
   }

   public boolean M() {
      return this.isRuntimeActive();
   }

   public static void b() {
      com.larpclient.loader.f_ var6 = null;
      boolean var0;
      x7 var1;
      x7 var4;
      label61: {
         label53: {
            var1 = I;
            var0 = wm.h;
            if (Minecraft.getInstance().level != null) {
               var4 = var1;
               if (var0) {
                  break label53;
               }

               if (var1 != null) {
                  var4 = var1;
                  if (var0) {
                     break label61;
                  }

                  if (var1.M()) {
                     var4 = var1;
                     break label61;
                  }
               }
            }

            var4 = var1;
         }

         label42: {
            if (!var0) {
               if (var4 == null) {
                  var6 = null;
                  break label42;
               }

               var4 = var1;
            }

            var6 = var4.t();
         }

         f_ var3 = var6;
         f_ var7 = var3;
         if (!var0) {
            if (var3 == null) {
               return;
            }

            var7 = var3;
         }

         var7.invalidate();
         return;
      }

      f_ var2 = var4.w();
      f_ var5 = var2;
      if (!var0) {
         if (var2 == null) {
            return;
         }

         var5 = var2;
      }

      var5.render(var1.i.getValue(), var1.k.getValue().floatValue(), var1.B.getValue(), var1.m.getValue().floatValue());
   }

   public static void I() {
      boolean var0;
      f_ var2;
      label24: {
         var0 = wm.h;
         x7 var10000 = I;
         if (!var0) {
            if (I == null) {
               var2 = null;
               break label24;
            }

            var10000 = I;
         }

         var2 = var10000.t();
      }

      f_ var1 = var2;
      var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      var2.close();
   }

   @Override
   public void onEnable() {
      gw.C(b(-16210, 25208), b(-16212, -1167), this.i.getValue(), this.k.getValue(), this.B.getValue());
   }

   @Override
   public void onDisable() {
      boolean var10000 = wm.h;
      f_ var2 = this.t();
      boolean var1 = var10000;
      f_ var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.close();
   }

   private f_ w() {
      boolean var1 = wm.h;
      f_ var2;
      if (e) {
         var2 = S;
         if (!var1) {
            if (S == null) {
               return null;
            }

            var2 = S.get();
         }

         var2 = var2;
      } else {
         var2 = this.Q;
      }

      return var2;
   }

   private f_ t() {
      boolean var1 = wm.h;
      f_ var2;
      if (e) {
         var2 = o;
         if (!var1) {
            if (o == null) {
               return null;
            }

            var2 = o.get();
         }

         var2 = var2;
      } else {
         var2 = this.Q;
      }

      return var2;
   }

   public static void U(Supplier<f_> var0, Supplier<f_> var1) {
      if (!e) {
         throw new IllegalStateException(b(-16221, 5701));
      }

      S = Objects.requireNonNull(var0);
      o = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
