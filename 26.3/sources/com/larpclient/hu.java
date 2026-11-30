package com.larpclient;

import com.larpclient.module.Module;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public interface hu {
   default hu.g hudCard() {
      return null;
   }

   List<hu.v> commands();

   String summary();

   default String detail() {
      return "";
   }

   default ab preview() {
      return null;
   }

   default hu.h status() {
      return null;
   }

   default void panelTick() {
   }

   List<hu.t> settingGroups();

   default hu.a B(String var1, String var2) {
      return this.commands().stream().filter(var1x -> var1x.label().equals(var2)).findFirst().map(var1x -> new hu.a(var1, var1x.run())).orElseThrow();
   }

   static String s(long var0) {
      boolean var10000 = hu.g.T;
      long var3 = Math.max(0L, var0 / 1000L);
      boolean var2 = var10000;
      long var5 = var3;
      long var10001 = 3600L;
      if (!var2) {
         if (var3 >= 3600L) {
            return var3 / 3600L + "h " + var3 % 3600L / 60L + "m";
         }

         var5 = var3;
         if (var2) {
            return var3 + "s";
         }

         var10001 = 60L;
      }

      return var5 >= var10001 ? var3 / 60L + "m " + var3 % 60L + "s" : var3 + "s";
   }

   static String n(Module var0) {
      boolean var10000 = hu.g.T;
      com.larpclient.module.m var2 = gu.A();
      boolean var1 = var10000;
      com.larpclient.module.m var5 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var5 = var2;
      }

      for (Module var4 : var5.E()) {
         label53: {
            Module var6 = var4;
            if (!var1) {
               if (var4 == var0) {
                  break label53;
               }

               var6 = var4;
            }

            if (!var1) {
               if (!(var6 instanceof hu)) {
                  break label53;
               }

               var6 = var4;
            }

            if (var1) {
               return var6.getName();
            }

            if (var6.isRuntimeActive()) {
               return var4.getName();
            }
         }

         if (var1) {
            break;
         }
      }

      return null;
   }

   record a(String label, Supplier<String> run, BooleanSupplier available) {
      public a(String var1, Supplier<String> var2) {
         this(var1, var2, () -> true);
      }

      public hu.a availableWhen(BooleanSupplier var1) {
         return new hu.a(this.label, this.run, var1);
      }
   }

   record g(String headline, String value, String action, String time, double progress, boolean alert) {
      public static boolean T;

      public g(String var1, String var2, String var3, String var4, double var5) {
         this(var1, var2, var3, var4, var5, false);
      }
   }

   record h(String text, boolean problem) {
   }

   record i(Supplier<String> value, List<List<hu.a>> rows, Supplier<ab> picture, boolean settingsFirst) {
      public i(Supplier<String> var1, List<List<hu.a>> var2) {
         this(var1, var2, () -> null, false);
      }
   }

   record t(String title, List<com.larpclient.module.p<?>> settings, boolean advanced, hu.i setup) {
      public t(String var1, List<com.larpclient.module.p<?>> var2) {
         this(var1, var2, false, null);
      }

      public static hu.t advanced(String var0, List<com.larpclient.module.p<?>> var1) {
         return new hu.t(var0, var1, true, null);
      }

      public hu.t with(hu.i var1) {
         return new hu.t(this.title, this.settings, this.advanced, var1);
      }
   }

   record v(String section, String label, Supplier<String> run) {
   }
}
