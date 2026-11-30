package com.larpclient;

import com.larpclient.loader.fg;
import com.larpclient.module.Category;
import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public final class s0 extends Module {
   public static final int t = 12;
   private static  boolean m;
   private static Supplier<fg> R;
   private static Supplier<fg> l;
   private static s0 d;
   private final Map<be.s, com.larpclient.module.q> N;
   private final com.larpclient.module.z B;
   private final com.larpclient.module.z T;
   private final com.larpclient.module.z L;
   private final com.larpclient.module.z z;
   private final com.larpclient.module.q q;
   private final com.larpclient.module.q k;
   private final fg H;
   private static  String[] a;
   private static  String[] b;

   public s0() {
      int var10000 = mu.a.w;
      super("Crypto Pets", "Crypto coins that spin around you", Category.RENDER, -1);
      this.N = new LinkedHashMap<>();
      int var1 = var10000;
      this.B = this.addSetting(new com.larpclient.module.z("Count", "How many coins circle you", 5.0, 1.0, 12.0, 1.0));
      this.T = this.addSetting(new com.larpclient.module.z("Size", "Coin size", 1.3, 0.5, 2.5, 0.05));
      this.L = this.addSetting(new com.larpclient.module.z("Radius", "Distance from you in blocks", 1.2, 0.6, 3.0, 0.05));
      this.z = this.addSetting(new com.larpclient.module.z("Orbit speed", "How fast the ring turns", 1.0, 0.0, 3.0, 0.05));
      this.q = this.addSetting(new com.larpclient.module.q("Sparkle trail", "Sparks follow each coin", true));
      this.k = this.addSetting(new com.larpclient.module.q("In first person", "Show the coins in first person", true));
      this.H = m ? null : new com.larpclient.loader.features.q8.be();
      d = this;

      for (be.s var3 : be.e) {
         this.N.put(var3, this.addSetting(new com.larpclient.module.q(var3.style(), "Include " + var3.style() + " coins", true)));
         if (var1 != 0) {
            break;
         }
      }
   }

   public static s0 Z() {
      return d;
   }

   public List<com.larpclient.module.p<?>> y() {
      return List.copyOf(this.N.values());
   }

   public List<com.larpclient.module.p<?>> C() {
      return List.of(this.B, this.T, this.L, this.z, this.q, this.k);
   }

   @Override
   public void onEnable() {
      this.L();
      gw.a(b(-15960, -3949), "Crypto Pets activated: {} coins", this.B.getValue().intValue());
   }

   @Override
   public void onDisable() {
      this.L();
   }

   public void L() {
      int var10000 = mu.a.w;
      fg var2 = this.q();
      int var1 = var10000;
      fg var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private List<be.s> w() {
      ArrayList var1 = new ArrayList();
      this.N.forEach((var1x, var2) -> {
         int var3 = mu.a.w;
         if (var3 == 0 && var2.getValue()) {
            var1.add(var1x);
         }
      });
      return var1;
   }

   public void E(float var1, CameraRenderState var2) {
      int var3;
      s0 var6;
      label46: {
         var3 = mu.a.w;
         var6 = this;
         if (var3 == 0) {
            if (this.isRuntimeActive()) {
               var6 = this;
               if (var3 != 0) {
                  break label46;
               }

               if (this.isInGame()) {
                  var6 = this;
                  break label46;
               }
            }

            var6 = this;
         }

         fg var4 = var6.q();
         fg var7 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               return;
            }

            var7 = var4;
         }

         var7.prepare(null, var1);
         return;
      }

      fg var5 = var6.I();
      fg var8 = var5;
      if (var3 == 0) {
         if (var5 == null) {
            return;
         }

         var8 = var5;
      }

      var8.prepare(
         new fg.b(this.w(), this.B.getValue().intValue(), this.T.getValue(), this.L.getValue(), this.z.getValue(), this.q.getValue(), this.k.getValue()), var1
      );
   }

   public static double L(be.s var0, double var1) {
      return var1 * var0.scale();
   }

   public boolean M() {
      int var10000 = mu.a.w;
      fg var2 = this.q();
      int var1 = var10000;
      fg var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.glowing();
      return var1 != 0 ? var4 : var4;
   }

   public void f(sd var1, boolean var2) {
      int var10000 = mu.a.w;
      fg var4 = this.q();
      int var3 = var10000;
      fg var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.render(var1, var2, this.T.getValue());
   }

   private fg I() {
      int var1 = mu.a.w;
      fg var2;
      if (m) {
         var2 = R;
         if (var1 == 0) {
            if (R == null) {
               return null;
            }

            var2 = R.get();
         }

         var2 = var2;
      } else {
         var2 = this.H;
      }

      return var2;
   }

   private fg q() {
      int var1 = mu.a.w;
      fg var2;
      if (m) {
         var2 = l;
         if (var1 == 0) {
            if (l == null) {
               return null;
            }

            var2 = l.get();
         }

         var2 = var2;
      } else {
         var2 = this.H;
      }

      return var2;
   }

   public static void v(Supplier<fg> var0, Supplier<fg> var1) {
      if (!m) {
         throw new IllegalStateException("The streamed Crypto Pets host requires its bootstrap marker");
      }

      R = Objects.requireNonNull(var0);
      l = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
