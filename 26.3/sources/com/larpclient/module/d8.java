package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.loader.ut;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

public final class d8 extends Module {
   private static d8 P;
   private final z u = this.addSetting(new z("Speed", "Horizontal flight speed", 20.0, 2.0, 80.0, 1.0)).P(" b/s");
   private final z z = this.addSetting(new z("Vertical Speed", "Climb speed while holding Jump and descent speed while holding Sprint", 10.0, 1.0, 40.0, 1.0)).P(" b/s");
   private final z f = this.addSetting(new z("Fall Speed", "Slow descent with no vertical input; 0 hovers in place", 0.0, 0.0, 10.0, 0.1)).P(" b/s");
   private final z W = this.addSetting(new z("Smoothing", "Ticks to reach full speed or come to a stop; 0 is instant", 3.0, 0.0, 20.0, 1.0));
   private final com.larpclient.module.q V = this.addSetting(new com.larpclient.module.q("Anti Kick", "Dip slightly every 2 seconds in open air so a vanilla server does not kick you for floating", true));
   private String d = "Ride a boat";
   private static  boolean B;
   private static Supplier<ut> v;
   private static Supplier<ut> I;
   private final ut q;
   private ut M;
   private final ut.o m;
   private static  String[] a;
   private static  String[] b;

   public d8() {
      super("Boat Fly", "Flies your boat wherever you look. Jump goes up and sprint goes down", Category.MOVEMENT, -1);
      this.q = B ? null : new com.larpclient.loader.features.q5.t();
      this.M = this.q;
      this.m = new ut.o() {
         @Override
         public double speed() {
            return d8.this.u.getValue();
         }

         @Override
         public double verticalSpeed() {
            return d8.this.z.getValue();
         }

         @Override
         public double fallSpeed() {
            return d8.this.f.getValue();
         }

         @Override
         public int smoothing() {
            return d8.this.W.getValue().intValue();
         }

         @Override
         public boolean antiKick() {
            return d8.this.V.getValue();
         }

         @Override
         public void status(String var1) {
            d8.this.d = var1;
         }
      };
      P = this;
   }

   public static d8 X() {
      return P;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      d8 var10000 = this;
      if (!var1) {
         if (!this.isEnabled()) {
            return "";
         }

         var10000 = this;
      }

      return var10000.d;
   }

   private ut W() {
      boolean var1 = d0.Q;
      if (!B) {
         return this.q;
      }

      ut var3;
      label31: {
         var3 = v;
         if (!var1) {
            if (v == null) {
               var3 = null;
               break label31;
            }

            var3 = v.get();
         }

         var3 = var3;
      }

      ut var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 != this.M) {
            this.M = var2;
            if (var1) {
               return var2;
            }

            if (var2 != null) {
               gw.a("BoatFly", "Boat flight attached");
            }
         }

         var3 = var2;
      }

      return var3;
   }

   private ut B() {
      boolean var1 = d0.Q;
      if (!B) {
         return this.q;
      }

      ut var3;
      label36: {
         var3 = I;
         if (!var1) {
            if (I == null) {
               var3 = null;
               break label36;
            }

            var3 = I.get();
         }

         var3 = var3;
      }

      ut var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.M ? var2 : null;
      }
   }

   public static void h(Supplier<ut> var0, Supplier<ut> var1) {
      if (!B) {
         throw new IllegalStateException("The streamed Boat Fly host requires its bootstrap marker");
      }

      v = Objects.requireNonNull(var0);
      I = Objects.requireNonNull(var1);
   }

   @Override
   public void onEnable() {
      this.B(null);
      gw.a("BoatFly", "Enabled: speed {} b/s, vertical {} b/s, fall {} b/s, smoothing {}, anti kick {}", this.u.getValue(), this.z.getValue(), this.f.getValue(), this.W.getValue(), this.V.getValue());
   }

   @Override
   public void onTick() {
      boolean var10000 = d0.Q;
      ut var2 = this.B();
      boolean var1 = var10000;
      ut var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.tick(this.m);
   }

   @Override
   public void onDisable() {
      this.B("Disabled");
   }

   public static boolean A(AbstractBoat var0) {
      d8 var2 = P;
      boolean var1 = d0.Q;
      d8 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var6 = var10000.isRuntimeActive();
      if (var1) {
         return var6;
      }

      if (var6 && var0 != null) {
         try {
            Minecraft var3 = getMc();
            Minecraft var7 = var3;
            if (!var1) {
               if (var3.player == null) {
                  return false;
               }

               var7 = var3;
            }

            boolean var8 = var7.player.isAlive();
            if (var1) {
               return var8;
            }

            if (var8) {
               AbstractBoat var9 = var0;
               if (!var1) {
                  if (var0.level() != var3.level) {
                     return false;
                  }

                  var9 = var0;
               }

               if (var9.getControllingPassenger() == var3.player) {
                  ut var4 = var2.W();
                  if (!var1) {
                     if (var4 == null) {
                        return false;
                     }

                     var4.fly(var2.m, var0);
                  }

                  return true;
               }
            }

            return false;
         } catch (RuntimeException var5) {
            gw.F("BoatFly", "Boat control failed; disabling and returning native boat steering", var5);
            var2.disable();
            return false;
         }
      } else {
         return false;
      }
   }

   public static void k() {
      d8 var1 = P;
      boolean var0 = d0.Q;
      d8 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      ut var2 = var10000.B();
      ut var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.corrected(var1.m);
   }

   private void B(String var1) {
      label16: {
         boolean var2 = d0.Q;
         ut var3 = this.B();
         if (!var2) {
            if (var3 == null) {
               break label16;
            }

            var3.release(this.m, var1);
         }

         if (!var2) {
            return;
         }
      }

      this.d = "Ride a boat";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
