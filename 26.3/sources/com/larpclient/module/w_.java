package com.larpclient.module;

public final class w_ extends Module {
   private static w_ e;
   private final vp Y = this.addSetting(new vp("Name", "Shown instead of your username on your screen. Any text works", ""));
   private static  String[] a;
   private static  String[] b;

   public w_() {
      super("Name Changer", "Shows any name you want instead of your username. Only you can see it", Category.PLAYER, -1);
      e = this;
      this.Y.z("Type any name");
   }

   public static w_ N() {
      return e;
   }

   public String a() {
      boolean var1 = w8.S;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return "";
         }

         var10000 = this.Y.getValue();
      }

      return ((String)var10000).strip();
   }

   @Override
   public String getStatus() {
      boolean var10000 = w8.S;
      String var2 = this.Y.getValue().strip();
      boolean var1 = var10000;
      String var3 = var2;
      if (!var1) {
         if (var2.isEmpty()) {
            return "Type a name to use";
         }

         var3 = var2;
      }

      return "Showing as " + var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
