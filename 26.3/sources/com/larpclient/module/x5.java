package com.larpclient.module;

import com.larpclient.bb;
import com.larpclient.gw;
import com.larpclient.rm;
import com.larpclient.loader.uq;
import com.larpclient.loader.features.q8.b9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.PlayerInfo;

public final class x5 extends Module {
   private static  boolean R;
   private static Supplier<uq> G;
   private static Supplier<uq> c;
   public final com.larpclient.module.q P = this.addSetting(new com.larpclient.module.q(b(-6404, -31790), b(-6427, -20815), true));
   public final com.larpclient.module.q M = this.addSetting(new com.larpclient.module.q(b(-6425, -9115), b(-6424, 21071), true));
   public final vp d = this.addSetting(new vp(b(-6429, 23892), b(-6408, -22572), ""));
   private static volatile x5.w B;
   private final uq a;
   private static  String[] b;
   private static  String[] e;

   public x5() {
      super(b(-6406, 6828), b(-6432, -4655), Category.RENDER, -1);
      this.a = R ? null : new b9();
      this.d.z(b(-6402, -6240));
   }

   private static x5 H() {
      return rm.O(x5.class);
   }

   public static boolean e() {
      boolean var10000 = wm.h;
      x5 var1 = H();
      boolean var0 = var10000;
      x5 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (!var2.isOperational()) {
            return false;
         }

         var2 = var1;
      }

      return var2.D() != null;
   }

   public static boolean k() {
      boolean var10000 = wm.h;
      x5 var1 = H();
      boolean var0 = var10000;
      Object var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return true;
         }

         var2 = var1.P.getValue();
      }

      boolean var3 = (Boolean)var2;
      return var0 ? var3 : var3;
   }

   public static Set<String> z() {
      boolean var0;
      String var5;
      label22: {
         boolean var10000 = wm.h;
         x5 var1 = H();
         var0 = var10000;
         var5 = var1;
         if (!var0) {
            if (var1 == null) {
               var5 = "";
               break label22;
            }

            var5 = var1.d.getValue();
         }

         var5 = var5;
      }

      String var2 = var5;
      x5.w var3 = B;
      x5.w var6 = var3;
      if (!var0) {
         if (!var3.raw().equals(var2)) {
            B = var3 = new x5.w(var2, W(var2));
         }

         var6 = var3;
      }

      return var6.lowerCase();
   }

   public static Set<String> W(String var0) {
      boolean var10000 = wm.h;
      LinkedHashSet var2 = new LinkedHashSet();
      String[] var3 = var0.split(b(-6418, -31647));
      int var4 = var3.length;
      boolean var1 = var10000;
      int var5 = 0;

      while (var5 < var4) {
         String var6 = var3[var5];
         if (!var1) {
            if (!var6.isEmpty()) {
               var2.add(var6.toLowerCase(Locale.ROOT));
            }

            var5++;
         }

         if (var1) {
            break;
         }
      }

      return Collections.unmodifiableSet(var2);
   }

   public static List<x5.x> Y() {
      boolean var0;
      uq var4;
      label25: {
         boolean var10000 = wm.h;
         x5 var1 = H();
         var0 = var10000;
         x5 var3 = var1;
         if (!var0) {
            if (var1 == null) {
               var4 = null;
               break label25;
            }

            var3 = var1;
         }

         var4 = var3.D();
      }

      uq var2 = var4;
      var4 = var2;
      if (!var0) {
         if (var2 == null) {
            return new ArrayList<>();
         }

         var4 = var2;
      }

      return var4.snapshot(z());
   }

   @Override
   public void onEnable() {
      this.c();
   }

   @Override
   public void onDisable() {
      this.c();
   }

   private void c() {
      boolean var10000 = wm.h;
      uq var2 = this.e$uq();
      boolean var1 = var10000;
      uq var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reset();
   }

   @Override
   public void onTick() {
      boolean var10000 = wm.h;
      uq var2 = this.D();
      boolean var1 = var10000;
      if (var2 != null) {
         Set var3 = z();
         uq.s var4 = var2.tick(var2.snapshot(var3), var3);
         if (!var1) {
            if (!this.M.getValue()) {
               return;
            }

            x(b(-6430, -31852), var4.online(), b(-6431, 28219), 5000L);
            x(b(-6419, 27352), var4.joined(), b(-6426, 24886), 5000L);
            x(b(-6417, -26662), var4.left(), b(-6428, 6043), 4000L);
            x(b(-6407, -30877), var4.vanished(), b(-6422, -24313), 6000L);
         }
      }
   }

   private static void x(String var0, List<String> var1, String var2, long var3) {
      boolean var5 = wm.h;
      List var10000 = var1;
      if (!var5) {
         if (var1.isEmpty()) {
            return;
         }

         var10000 = var1;
      }

      String var6 = var10000.size() <= 3 ? String.join(b(-6401, 10683), var1) : String.join(b(-6421, -25315), var1.subList(0, 3)) + " +" + (var1.size() - 3);
      gw.C(b(-6420, -18989), b(-6403, 2146), var0, String.join(b(-6421, -25315), var1));
      com.larpclient.bb.V(var0, var6, var2, var3);
   }

   private uq D() {
      boolean var1 = wm.h;
      uq var2;
      if (R) {
         var2 = G;
         if (!var1) {
            if (G == null) {
               return null;
            }

            var2 = G.get();
         }

         var2 = var2;
      } else {
         var2 = this.a;
      }

      return var2;
   }

   private uq e$uq() {
      boolean var1 = wm.h;
      uq var2;
      if (R) {
         var2 = c;
         if (!var1) {
            if (c == null) {
               return null;
            }

            var2 = c.get();
         }

         var2 = var2;
      } else {
         var2 = this.a;
      }

      return var2;
   }

   public static void B(Supplier<uq> var0, Supplier<uq> var1) {
      if (!R) {
         throw new IllegalStateException(b(-6405, -18413));
      }

      G = Objects.requireNonNull(var0);
      c = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   public enum l {
      r,
      R,
      k,
      f;

      public final String K;
      public final int F;

      l(String var3, int var4) {
         this.K = var3;
         this.F = var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static { /* Obfuscated string initialization removed. */ }
   
      l() { this("", 0); }
}

   private record w(String raw, Set<String> lowerCase) {
   }

   public record x(String name, PlayerInfo info, x5.l status) {
      public boolean vanished() {
         return this.status == x5.l.f;
      }
   }
}
