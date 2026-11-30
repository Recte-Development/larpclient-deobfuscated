package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.qe;
import com.larpclient.sk;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.CameraType;
import net.minecraft.world.inventory.Slot;

public final class xk extends Module {
   private static xk v;
   private final com.larpclient.module.q h = this.b(b(9398, 30499), b(9390, -6430), true);
   private final com.larpclient.module.q l = this.b(b(9376, 25220), b(9377, 6806), true);
   private final com.larpclient.module.q A = this.b(b(9385, 1713), b(9380, -13783), false);
   public final com.larpclient.module.q C = this.addSetting(new com.larpclient.module.q(b(9393, -11329), b(9395, -848), true) {
      private static  String d;

      @Override
      public String getDisplayName() {
         return d;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final com.larpclient.module.q L = this.b(b(9389, -17294), b(9383, -13719), false);
   private final com.larpclient.module.q B = this.b(b(9406, 26628), b(9379, -21531), true);
   private final com.larpclient.module.q a = this.b(b(9387, -13552), b(9394, 9382), true);
   private final i W = this.addSetting(new i(b(9405, 25141), b(9407, 30230), b(9382, -580), b(9397, -20084), b(9396, -1868), b(9399, -16119), b(9378, -20950)));
   private final z d = this.addSetting(new z(b(9402, -21015), b(9403, -22067), 6.0, 2.0, 10.0, 1.0) {
      private static  String[] d;
      private static  String[] e;

      @Override
      public String getDisplayName() {
         return "Duration";
      }

      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, "%.1f s", this.getValue() / 10.0);
      }

      @Override
      public String getEditValueAsString() {
         return BigDecimal.valueOf(this.getValue() / 10.0).stripTrailingZeros().toPlainString();
      }

      @Override
      public void setFromEditString(String var1) {
         super.setFromEditString(Double.toString(Double.parseDouble(var1.strip().replace("s", "")) * 10.0));
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String b(int var0, int var1) { return ""; }
   });
   private final sk j = new sk(0.0);
   private final sk y = new sk(0.0);
   private final Map<Slot, xk.u> s = new WeakHashMap<>();
   private Object x;
   private float o = Float.NaN;
   private long i;
   private static  String[] b;
   private static  String[] c;

   public xk() {

      super(b(9400, 1418), b(9381, 6716), Category.RENDER, -1);
      v = this;
      this.W.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.C.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.d.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.C.getValue();
         if (!var1) {
            if (var10000) {
               var10000 = this.l.getValue();
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      });
   }

   private com.larpclient.module.q b(String var1, String var2, boolean var3) {
      return this.addSetting(new com.larpclient.module.q(var1, var2, var3));
   }

   public static xk e() {
      return v;
   }

   public List<p<?>> Q() {
      return List.of(this.h, this.l, this.B, this.a);
   }

   public List<p<?>> D() {
      return List.of(this.A, this.L);
   }

   public List<p<?>> j() {
      return List.of(this.C, this.W, this.d);
   }

   public boolean O() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.l.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public boolean Y() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.a.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public boolean Q$Z() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.B.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public boolean n() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.C.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : !var2;
   }

   public boolean F() {
      boolean var10000 = wm.h;
      wn var2 = wn.I();
      boolean var1 = var10000;
      Object var3 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var3 = this.L.getValue();
      }

      if ((Boolean)var3 && qe.E() == qe.i.K) {
         wn var4 = var2;
         if (!var1) {
            if (var2 == null) {
               return true;
            }

            var4 = var2;
         }

         boolean var5 = var4.isRuntimeActive();
         if (var1) {
            return var5;
         }

         if (!var5) {
            return true;
         }
      }

      return false;
   }

   public float Q$F() {
      boolean var1;
      byte var3;
      label40: {
         var1 = wm.h;
         boolean var10000 = this.isRuntimeActive();
         if (!var1) {
            if (var10000) {
               var3 = this.h.getValue();
               if (var1) {
                  break label40;
               }

               if (var3 != 0) {
                  var3 = (byte)(getMc().options.keyPlayerList.isDown() ? 1 : 0);
                  break label40;
               }
            }

            var10000 = getMc().options.keyPlayerList.isDown();
         }

         return var10000 ? 1.0F : 0.0F;
      }

      byte var2 = var3;
      double var10001 = var2 != 0 ? 1.0 : 0.0;
      byte var10002 = var2;
      if (!var1) {
         var10002 = (byte)(var2 != 0 ? 240 : 190);
      }

      return (float)Math.clamp(this.j.L(var10001, var10002), 0.0, 1.0);
   }

   public boolean j$Z() {
      boolean var1 = wm.h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.h.getValue();
      }

      boolean var2 = (Boolean)var10000;
      return var1 ? var2 : var2;
   }

   public long Z() {
      return Math.round(this.d.getValue() * 100.0);
   }

   public float j(long var1) {
      if (!this.O()) {
         return 1.0F;
      }

      double var3 = Math.clamp((System.nanoTime() - var1) / (this.Z() * 1000000.0), 0.0, 1.0);
      return (float)(0.86 + 0.14 * sk.y.j.p(var3));
   }

   public double A(double var1, double var3, float var5) {
      return var3 + (var1 - var3) / Math.max(0.01F, var5);
   }

   public float h(Slot var1, boolean var2) {
      long var4;
      xk.u var6;
      float var12;
      label29: {
         boolean var10000 = wm.h;
         var4 = System.nanoTime();
         boolean var3 = var10000;
         var6 = this.s.get(var1);
         xk.u var11 = var6;
         if (!var3) {
            if (var6 == null) {
               var12 = 1.0F;
               break label29;
            }

            var11 = var6;
         }

         var12 = var11.scale;
      }

      float var7 = var12;
      double var8 = var6 == null ? 0.0 : Math.clamp((var4 - var6.time) * 1.0E-9, 0.0, 0.1);
      float var10 = (float)(var7 + ((var2 ? 1.12 : 1.0) - var7) * (1.0 - Math.exp(-(var2 ? 6.5 : 5.0) * var8)));
      this.s.put(var1, new xk.u(var10, var4));
      return var10;
   }

   public double Y(double var1) {
      int var10000;
      var1 = Math.clamp(var1, 0.0, 1.0);
      String var4 = this.W.getValue();
      byte var5 = -1;
      boolean var3 = wm.h;
      var10000 = var4.hashCode();
      label42:
      if (!var3) {
         switch (var10000) {
            case 2100535:
               var10000 = (var4.equals(b(9388, 26169)) ? 1 : 0);
               if (var3) {
                  break label42;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 0;
               if (!var3) {
                  break;
               }
            case 2577069:
               var10000 = (var4.equals(b(9386, -13218)) ? 1 : 0);
               if (var3) {
                  break label42;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 1;
               if (!var3) {
                  break;
               }
            case 65458986:
               var10000 = (var4.equals(b(9404, -20090)) ? 1 : 0);
               if (var3) {
                  break label42;
               }

               if (var10000 != 0) {
                  var5 = 2;
               }
         }

         var10000 = var5;
      }
      return switch (var10000) {
         case 0 -> Math.sqrt(1.0 - (var1 - 1.0) * (var1 - 1.0));
         case 1 -> Math.sin(var1 * Math.PI / 2.0);
         case 2 -> 1.0 - Math.pow(1.0 - var1, 3.0);
         default -> 1.0 - Math.pow(1.0 - var1, 4.0);
      };
   }

   public float s(boolean var1) {
      CameraType var3;
      label59: {
         boolean var2;
         Object var5;
         label63: {
            var5 = wm.h;
            var3 = getMc().options.getCameraType();
            var2 = (boolean)var5;
            var5 = this;
            if (!var2) {
               if (!this.F()) {
                  this.x = var3;
                  this.y.r(var1 ? 1.0 : 0.0);
                  return var1 ? 1.0F : 0.0F;
               }

               var5 = this;
               if (var2) {
                  break label63;
               }

               var5 = this.x;
            }

            if (var5 == null) {
               this.y.r(var1 ? 1.0 : 0.0);
               if (!var2) {
                  break label59;
               }
            }

            if (var2) {
               return (float)this.y.L(var1 ? 1.0 : 0.0, 320);
            }

            var5 = this.x;
         }

         if (var5 != var3 && var1) {
            if (var2) {
               return (float)this.y.L(var1 ? 1.0 : 0.0, 320);
            }

            if (this.x != CameraType.FIRST_PERSON) {
               this.y.r(0.0);
            }
         }
      }

      this.x = var3;
      return (float)this.y.L(var1 ? 1.0 : 0.0, 320);
   }

   public float W(float var1) {
      xk var10000;
      boolean var2 = wm.h;
      var10000 = this;
      label31:
      if (!var2) {
         if (this.isRuntimeActive()) {
            var10000 = this;
            if (var2) {
               break label31;
            }

            if (this.A.getValue() && qe.E() == qe.i.K) {
               long var3;
               label22: {
                  var3 = System.nanoTime();
                  var10000 = this;
                  if (!var2) {
                     if (Float.isNaN(this.o)) {
                        this.o = var1;
                        if (!var2) {
                           break label22;
                        }
                     }

                     var10000 = this;
                  }

                  var10000.o = var10000.o + (var1 - this.o) * (float)(1.0 - Math.exp(-12.0 * Math.clamp((var3 - this.i) * 1.0E-9, 0.0, 0.1)));
               }

               this.i = var3;
               return this.o;
            }
         }

         var10000 = this;
      }

      var10000.o = Float.NaN;
      return var1;
   }

   @Override
   public void onEnable() {
      gw.a(b(9384, -4166), b(9401, 2620), this.B.getValue());
   }

   @Override
   public void onDisable() {
      gw.a(b(9392, -11848), b(9391, 12682));
      this.j.r(0.0);
      this.y.r(0.0);
      this.s.clear();
      this.x = null;
      this.o = Float.NaN;
      this.i = 0L;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private record u(float scale, long time) {
   }
}
