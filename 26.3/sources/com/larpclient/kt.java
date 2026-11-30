package com.larpclient;

public enum kt {
      Q("paper_host", "Paper host"),
      f("paper_viewer", "Paper viewer"),
      d("forty_five_ten", "45/45/10"),
      i("fifty_fifty", "50/50"),
      T("blackjack", "Blackjack"),
      J("blackjack_fo", "Blackjack Force Only"),
      D("odd_even", "Even or Odd"),
      K("higher_lower", "Higher or Lower"),
      b("baccarat_player", "Baccarat Player"),
      q("baccarat_banker", "Baccarat Banker"),
      N("mexican_jack", "Mexican Jack"),
      o("russian", "Russian Roulette"),
      t("horse_racing", "Horse Racing"),
      H("armor_game", "Armor Game"),
      e("arrow", "Arrow Game");

   public final String C;
   public final String j;
   public static int z;
   private static  String[] a;
   private static  String[] c;

   kt(String var3, String var4) {
      this.C = var3;
      this.j = var4;
   }

   public static kt l(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = var0.trim();
      if ("paper".equalsIgnoreCase(var1)) {
         return Q;
      }

      if ("baccarat".equalsIgnoreCase(var1)) {
         return b;
      }

      if (!"blackjack_force".equalsIgnoreCase(var1) && !"blackjack_normal".equalsIgnoreCase(var1)) {
         for (kt var5 : values()) {
            if (var5.C.equalsIgnoreCase(var1)) {
               return var5;
            }
         }

         return null;
      } else {
         return T;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   

   private static String a(int var0, int var1) { return ""; }

      kt() { this("", ""); }
}
