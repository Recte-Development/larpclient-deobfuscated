package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.q_;
import com.larpclient.qe;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;

public class xz extends Module {
   private final z U = this.addSetting(new z(b(10020, 8993), b(10018, -2740), 4.0, 1.0, 10.0, 0.5));
   private final i O = this.addSetting(new i(b(10017, 17143), b(10025, 3787), b(10023, 761), b(10021, 18196), b(10030, 32149)));
   private static  boolean f;
   private static Supplier<com.larpclient.loader.s> I;
   private static xz J;
   private boolean W;
   private static  String[] a;
   private static  String[] b;

   @Override
   public Module.q getTickPhase() {
      return Module.q.Q;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M);
   }

   public xz() {
      super(b(10022, -2651), b(10028, -19186), Category.RENDER, -1);
      J = this;
      this.O.h(var1 -> {
         xz var10000;
         boolean var2 = wm.h;
         var10000 = this;
         label18:
         if (!var2) {
            if (!this.q()) {
               var10000 = this;
               if (var2) {
                  break label18;
               }

               if (!this.W) {
                  return;
               }
            }

            var10000 = this;
         }

         var10000.setEnabled(false);
      });
   }

   public boolean q() {
      return this.O.b(b(10027, 2594));
   }

   private boolean b() {
      int var10000 = (wm.h ? 1 : 0);
      int var2 = this.getKeyBind();
      boolean var1 = (boolean)(var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (!q_.l(var2)) {
            return false;
         }

         var10000 = (q_.i(getMc().getWindow().handle(), var2) ? 1 : 0);
      }

      return (boolean)(var1 ? (var10000 != 0) : var10000 != 0);
   }

   public static boolean w(boolean var0, boolean var1, boolean var2, boolean var3) {
      boolean var4 = wm.h;
      boolean var10000 = var0;
      if (!var4) {
         if (!var0) {
            return false;
         }

         var10000 = var1;
      }

      if (!var4) {
         if (var10000) {
            return false;
         }

         var10000 = var2;
      }

      if (!var4) {
         if (!var10000) {
            return false;
         }

         var10000 = var3;
      }

      return var4 ? var10000 : var10000;
   }

   public boolean R() {
      boolean var1 = wm.h;
      boolean var10000 = this.q();
      if (!var1) {
         label20:
         if (var10000) {
            xz var2 = this;
            if (!var1) {
               if (!this.b()) {
                  break label20;
               }

               this.W = true;
               this.enable();
               var2 = this;
            }

            return var2.isEnabled();
         }

         var10000 = false;
      }

      return var10000;
   }

   @Override
   public void enable() {
      xz var10000;
      boolean var1 = wm.h;
      var10000 = this;
      label18:
      if (!var1) {
         if (this.q()) {
            var10000 = this;
            if (var1) {
               break label18;
            }

            if (!this.W) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.enable();
   }

   @Override
   public void disable() {
      this.W = false;
      super.disable();
   }

   @Override
   public void suspendForDisconnect() {
      boolean var1 = wm.h;
      xz var10000 = this;
      if (!var1) {
         if (this.q()) {
            this.disable();
            if (!var1) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.suspendForDisconnect();
   }

   public static void n() {
      boolean var6 = false;
      boolean var7 = false;
      xz var1 = J;
      boolean var0 = wm.h;
      xz var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.q()) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.isEnabled()) {
         Minecraft var2;
         label100: {
            label116: {
               var2 = getMc();
               Minecraft var5 = var2;
               if (!var0) {
                  if (var2 == null) {
                     break label116;
                  }

                  var5 = var2;
               }

               if (!var0) {
                  if (var5.player == null) {
                     break label116;
                  }

                  var5 = var2;
               }

               if (!var0) {
                  if (var5.level == null) {
                     break label116;
                  }

                  var5 = var2;
               }

               var6 = var5.player.isAlive();
               if (var0) {
                  break label100;
               }

               if (var6) {
                  var6 = true;
                  break label100;
               }
            }

            var6 = false;
         }

         boolean var3;
         var3 = var6;
         var7 = var3;
         label79:
         if (!var0) {
            label77:
            if (var3) {
               Minecraft var8 = var2;
               if (!var0) {
                  if (var2.gui.screen() != null) {
                     break label77;
                  }

                  var8 = var2;
               }

               if (!var0) {
                  if (var8.gui.overlay() != null) {
                     break label77;
                  }

                  var8 = var2;
               }

               var7 = var8.isWindowActive();
               if (var0) {
                  break label79;
               }

               if (var7) {
                  var7 = false;
                  break label79;
               }
            }

            var7 = true;
         }

         boolean var4;
         boolean var10002;
         boolean var10003;
         label61: {
            label118: {
               var4 = var7;
               var10002 = com.larpclient.auth.v.I();
               var10003 = var4;
               if (!var0) {
                  if (var4) {
                     break label118;
                  }

                  var10003 = var1.b();
               }

               if (var0) {
                  break label61;
               }

               if (var10003) {
                  var10003 = true;
                  break label61;
               }
            }

            var10003 = false;
         }

         if (!w(var3, var4, var10002, var10003)) {
            var1.setEnabled(false);
            gw.a(b(10031, -921), b(10019, -4711));
         }
      }
   }

   @Override
   public void setKeyBind(int var1) {
      boolean var2 = wm.h;
      xz var10000 = this;
      if (!var2) {
         if (this.q() && var1 != this.getKeyBind()) {
            this.setEnabled(false);
         }

         var10000 = this;
      }

      var10000.setKeyBind(var1);
   }

   @Override
   public void onEnable() {
      this.J();
      gw.a(b(10031, -921), b(10029, -30423), this.O.getValue());
   }

   @Override
   public void onDisable() {
      this.W = false;
      qe.i(qe.i.Y);
   }

   @Override
   public void onTick() {
      boolean var10000 = wm.h;
      n();
      boolean var1 = var10000;
      xz var2 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var2 = this;
      }

      var2.J();
   }

   private void J() {
      if (x() == null) {
         qe.i(qe.i.Y);
      } else {
         if (!pk.A(b(10016, -5082))) {
            qe.k(qe.i.Y);
         }
      }
   }

   public static com.larpclient.loader.s x() {
      boolean var0 = wm.h;
      com.larpclient.loader.s var1;
      if (f) {
         var1 = I;
         if (!var0) {
            if (I == null) {
               return null;
            }

            var1 = I.get();
         }

         var1 = var1;
      } else {
         var1 = com.larpclient.loader.features.qa.e.p;
      }

      return var1;
   }

   public static void F(Supplier<com.larpclient.loader.s> var0) {
      if (!f) {
         throw new IllegalStateException(b(10024, -25477));
      }

      I = Objects.requireNonNull(var0);
   }

   public static boolean W() {
      return qe.E() == qe.i.Y;
   }

   public static float k() {
      return qe.H();
   }

   public static float U() {
      return qe.x();
   }

   public static float v() {
      boolean var0 = wm.h;
      Object var10000 = J;
      if (!var0) {
         if (J == null) {
            return 4.0F;
         }

         var10000 = J.U.getValue();
      }

      return ((Double)var10000).floatValue();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
