package com.larpclient.module;

import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.loader.fb;
import com.larpclient.loader.features.q2.b7;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;

public class v0 extends Module {
   private final i L = this.addSetting(new i("Mode", "Actual jump assistance; waits for falling eligibility", "Jump", "Jump", "MiniJump"));
   private static v0 l;
   private static  boolean p;
   private static Supplier<fb> Y;
   private static  String[] a;
   private static  String[] b;

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.M, y.U);
   }

   public v0() {
      super("Criticals", "Helps you time jumps so your hits crit", Category.COMBAT, -1);
      l = this;
   }

   @Override
   public Set<y> getCurrentNetworkImpacts() {
      return Set.of(this.L.b("Jump") ? y.M : y.U);
   }

   @com.larp.l
   public static boolean c() {
      boolean var0 = v4.d;
      v0 var10000 = l;
      if (!var0) {
         if (l == null) {
            return false;
         }

         var10000 = l;
      }

      boolean var2 = var10000.isRuntimeActive();
      if (var0) {
         return var2;
      }

      if (var2) {
         boolean var5 = q7.n();
         if (var0) {
            return var5;
         }

         if (var5) {
            boolean var6 = pk.h();
            if (var0) {
               return var6;
            }

            if (var6) {
               fb var1 = M();
               fb var3 = var1;
               if (!var0) {
                  if (var1 == null) {
                     return false;
                  }

                  var3 = var1;
               }

               boolean var4 = var3.steady(getMc().player);
               if (var0) {
                  return var4;
               }

               if (var4) {
                  return true;
               }

               return false;
            }
         }
      }

      return false;
   }

   @com.larp.l
   public static boolean x() {
      boolean var0 = v4.d;
      boolean var10000 = c();
      if (!var0) {
         if (var10000) {
            var10000 = Z();
            if (var0) {
               return var10000;
            }

            if (!var10000) {
               fb var1 = M();
               fb var2 = var1;
               if (!var0) {
                  if (var1 == null) {
                     return i();
                  }

                  var2 = var1;
               }

               var10000 = var2.rising(getMc().player);
               if (var0) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }

               return i();
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   @com.larp.l
   public static boolean i() {
      boolean var0 = v4.d;
      boolean var10000 = c();
      if (!var0) {
         if (var10000) {
            fb var1 = M();
            fb var2 = var1;
            if (!var0) {
               if (var1 == null) {
                  return false;
               }

               var2 = var1;
            }

            LocalPlayer var10001 = getMc().player;
            boolean var10002 = l.L.b("Jump");
            if (!var0) {
               var10002 = !var10002;
            }

            var10000 = var2.jump(var10001, var10002);
            if (var0) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   @com.larp.l
   public static boolean Z() {
      boolean var0 = v4.d;
      boolean var10000 = c();
      if (!var0) {
         if (var10000) {
            fb var1 = M();
            fb var2 = var1;
            if (!var0) {
               if (var1 == null) {
                  return false;
               }

               var2 = var1;
            }

            var10000 = var2.falling(getMc().player);
            if (var0) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   private static fb M() {
      boolean var0 = v4.d;
      fb var1;
      if (p) {
         var1 = Y;
         if (!var0) {
            if (Y == null) {
               return null;
            }

            var1 = Y.get();
         }

         var1 = var1;
      } else {
         var1 = b7.V;
      }

      return var1;
   }

   public static void K(Supplier<fb> var0) {
      if (!p) {
         throw new IllegalStateException("The streamed Criticals host requires its bootstrap marker");
      }

      Y = Objects.requireNonNull(var0);
   }

   @Override
   public void onDisable() {
      q7.V$V();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
