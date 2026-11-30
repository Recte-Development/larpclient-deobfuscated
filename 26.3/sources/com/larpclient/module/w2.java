package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.h4;
import com.larpclient.s_;
import com.larpclient.sn;
import com.larpclient.so;
import com.larpclient.sr;
import com.larpclient.sx;
import java.util.Set;

public final class w2 extends Module {
   public static final String y = "Hide Everything";
   public static final String t = "Keep Visuals";
   private static w2 n;
   public final i L = this.addSetting(new i(b(-29680, -3344), b(-29679, -22655), b(-29672, 14472), b(-29671, 10879), b(-29675, 3906)));
   public static final String Q = "Pause";
   public static final String b = "Show";
   public final i J = this.addSetting(new i(b(-29678, 12455), b(-29670, -30369), b(-29665, 1624), b(-29669, 9215), b(-29677, -23395)));
   public static Set<Class<? extends Module>> k;
   public static Set<Class<? extends Module>> u;
   private static  String[] a;
   private static  String[] c;

   public w2() {
      super(b(-29676, -25493), b(-29668, 14731), Category.PLAYER, -1);
      n = this;
      this.L.h(var0 -> gw.C(b(-29674, -28277), b(-29666, -26269), var0));
      this.J.N(this::l);
      this.J.h(var0 -> gw.C(b(-29667, 19053), b(-29673, 9530), var0));
   }

   public static w2 p() {
      return n;
   }

   public boolean l() {
      return this.L.b(b(-29671, 10879));
   }

   public boolean t() {
      boolean var1 = w8.S;
      w2 var10000 = this;
      if (!var1) {
         if (!this.l()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.J.b(b(-29669, 9215));
      return var1 ? var2 : var2;
   }

   @Override
   public String getStatus() {
      return h4.Z(this.l());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
