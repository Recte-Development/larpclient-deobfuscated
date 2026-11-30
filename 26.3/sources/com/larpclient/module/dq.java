package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.qm;
import java.util.Set;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;

public final class dq extends Module {
   private static dq g;
   private String q = "Waiting for movement";
   private static  String[] a;
   private static  String[] b;

   public dq() {
      super("Auto Sprint", "Sprints for you so you don't have to hold the key", Category.MOVEMENT, -1);
      g = this;
   }

   public static dq p() {
      return g;
   }

   public static Input K(Input var0) {
      boolean var1 = d0.Q;
      Input var10000 = var0;
      if (!var1) {
         var10000 = var0.sprint() ? var0 : new Input(var0.forward(), var0.backward(), var0.left(), var0.right(), var0.jump(), var0.shift(), true);
      }

      return var10000;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Input y(LocalPlayer var0, Input var1) {
      dq var3 = g;
      boolean var2 = d0.Q;
      dq var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1;
         }

         var10000 = var3;
      }

      if (var10000.isRuntimeActive()) {
         LocalPlayer var12 = var0;
         if (var2) {
            label74: {
               try {
                  label72: {
                     if (var12 == getMc().player) {
                        var13 = pk.G();
                        if (var2) {
                           break label74;
                        }

                        if (var13) {
                           break label72;
                        }
                     }

                     var3.q = "Movement unavailable";
                     return var1;
                  }
               } catch (RuntimeException var11) {
                  gw.F("AutoSprint", "Input assistance failed; disabling and keeping native input", var11);
                  var3.disable();
                  return var1;
               }

               try {
                  var13 = qm.Y();
               } catch (RuntimeException var7) {
                  gw.F("AutoSprint", "Input assistance failed; disabling and keeping native input", var7);
                  var3.disable();
                  return var1;
               }
            }

            label63: {
               try {
                  if (var2) {
                     break label63;
                  }

                  if (var13) {
                     var3.q = "Pause: AutoTunnel is steering";
                     return var1;
                  }
               } catch (RuntimeException var10) {
                  gw.F("AutoSprint", "Input assistance failed; disabling and keeping native input", var10);
                  var3.disable();
                  return var1;
               }

               try {
                  var13 = v6.y();
               } catch (RuntimeException var6) {
                  gw.F("AutoSprint", "Input assistance failed; disabling and keeping native input", var6);
                  var3.disable();
                  return var1;
               }
            }

            try {
               if (var13) {
                  var3.q = "Pause: critical sprint release";
                  return var1;
               }
            } catch (RuntimeException var9) {
               gw.F("AutoSprint", "Input assistance failed; disabling and keeping native input", var9);
               var3.disable();
               return var1;
            }

            try {
               var3.q = var0.isSprinting() ? "Sprinting" : "Waiting for movement";
               return K(var1);
            } catch (RuntimeException var5) {
               gw.F("AutoSprint", "Input assistance failed; disabling and keeping native input", var5);
               var3.disable();
               return var1;
            }
         } else {
            if (var0 == null) {
               return var1;
            }

            label48:
            try {
               var12 = var0;
               break label48;
            } catch (RuntimeException var8) {
               gw.F("AutoSprint", "Input assistance failed; disabling and keeping native input", var8);
               var3.disable();
               return var1;
            }
         }
      } else {
         return var1;
      }
   }

   @Override
   public void onEnable() {
      this.q = "Waiting for movement";
      gw.a("AutoSprint", "Enabled: holding sprint input, native sprint eligibility");
   }

   @Override
   public void onDisable() {
      this.q = "Waiting for movement";
      gw.a("AutoSprint", "Disabled: sprint follows the physical key again");
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M);
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      dq var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Inactive";
         }

         var10000 = this;
      }

      return var10000.q;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
