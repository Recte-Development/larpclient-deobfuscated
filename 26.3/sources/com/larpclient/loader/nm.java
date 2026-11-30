package com.larpclient.loader;

import com.larpclient.gw;
import com.larpclient.ho;
import com.larpclient.module.xj;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

public final class nm {
   private static nm D;
   private final xj L;
   private ScheduledThreadPoolExecutor m;
   private fw<z> I;
   private z K;
   private com.larpclient.h T;
   private boolean R;
   private boolean N;
   private ClientLevel q;
   private Object U;
   private boolean b;
   private static  String[] a;
   private static  String[] c;

   private nm(xj var1) {
      this.L = var1;
      ho.Q(() -> {
         int var10000 = fw.x;
         Minecraft var2 = Minecraft.getInstance();
         int var1x = var10000;
         var10000 = (int)this;
         if (var1x == 0) {
            if (this.I == null) {
               return null;
            }

            var10000 = (int)this;
         }

         if (var1x == 0) {
            if (var10000.q == null) {
               return null;
            }

            var10000 = (int)this;
         }

         if (var1x == 0) {
            if (var10000.q != var2.level) {
               return null;
            }

            var10000 = (int)this.U;
         }

         if (var10000 == var2.player) {
            Minecraft var4 = var2;
            if (var1x == 0) {
               if (var2.player == null) {
                  return null;
               }

               var4 = var2;
            }

            if (var4.player.isAlive()) {
               return this.Q();
            }
         }

         return null;
      });
      new ho().Y();
      ClientTickEvents.END_CLIENT_TICK.register(this::E);
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1x -> {
         int var2 = fw.x;
         boolean var5 = false /* VF: Semaphore variable */;

         nm var11;
         label66: {
            try {
               var5 = true;
               var11 = this;
               if (var2 != 0) {
                  var5 = false;
                  break label66;
               }

               this.o(true);
               if (this.I != null) {
                  this.I.close();
                  var5 = false;
               } else {
                  var5 = false;
               }
            } finally {
               if (var5) {
                  label53: {
                     var11 = this;
                     if (var2 == 0) {
                        if (this.m == null) {
                           break label53;
                        }

                        var11 = this;
                     }

                     var11.m.shutdownNow();
                  }
               }
            }

            var11 = this;
         }

         if (var2 == 0) {
            if (var11.m == null) {
               return;
            }

            var11 = this;
         }

         var11.m.shutdownNow();
      });
   }

   public static void D(xj var0) {
      int var1 = fw.x;
      nm var10000 = D;
      if (var1 == 0) {
         if (D != null) {
            return;
         }

         var10000 = new nm(var0);
      }

      D = var10000;
   }

   public static void B() {
      label13: {
         int var0 = fw.x;
         nm var10000 = D;
         if (var0 == 0) {
            if (D == null) {
               break label13;
            }

            var10000 = D;
         }

         var10000.o(true);
      }

      ho.c();
   }

   public static String c() {
      int var0 = fw.x;
      nm var10000 = D;
      if (var0 == 0) {
         if (D == null) {
            return "";
         }

         var10000 = D;
      }

      if (var10000.I != null) {
         return switch (D.I.W()) {
            case R -> "Loading";
            case S -> "Unavailable";
            case n -> "Ready";
            default -> "";
         };
      } else {
         return "";
      }
   }

   private static boolean O() {
      return com.larpclient.auth.a.u().allowed();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private com.larpclient.h Q() {
      int var10000 = fw.x;
      Minecraft var2 = Minecraft.getInstance();
      int var1 = var10000;
      nm var7 = this;
      if (var1 == 0) {
         if (this.I == null) {
            return null;
         }

         var7 = this;
      }

      if (!var7.R) {
         Object var8 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return null;
            }

            var8 = var2;
         }

         if (var1 == 0) {
            if (!var8.isSameThread()) {
               return null;
            }

            var8 = this.I.l();
         }

         z var3 = (z)var8;
         if (var3 == null) {
            return null;
         }

         nm var9 = this;
         if (var1 == 0) {
            if (this.T != null) {
               if (var1 != 0) {
                  return this.T;
               }

               if (this.K == var3) {
                  return this.T;
               }
            }

            this.o(false);

            try {
               this.T = Objects.requireNonNull(var3.e(com.larpclient.h.class));
               var9 = this;
            } catch (Exception | LinkageError var6) {
               this.R = true;
               gw.F("HUD", "Renderer attach failed. Toggle HUD to retry", var6);
               return null;
            }
         }

         try {
            var9.K = var3;
            gw.C("HUD", "Verified renderer attached ({})", this.T.getClass().getName());
         } catch (Exception | LinkageError var5) {
            this.R = true;
            gw.F("HUD", "Renderer attach failed. Toggle HUD to retry", var5);
            return null;
         }

         return this.T;
      } else {
         return null;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void o(boolean var1) {
      int var2;
      com.larpclient.h var3;
      label34: {
         var3 = this.T;
         var2 = fw.x;
         nm var10000 = this;
         if (var2 == 0) {
            this.T = null;
            this.K = null;
            if (!var1) {
               break label34;
            }

            var10000 = this;
         }

         var10000.R = false;
      }

      com.larpclient.h var7 = var3;
      if (var2 != 0) {
         try {
            var7.close();
         } catch (Exception var5) {
            gw.F("HUD", "Renderer cleanup failed", var5);
         }
      } else if (var3 != null) {
         label24:
         try {
            var7 = var3;
            break label24;
         } catch (Exception var6) {
            gw.F("HUD", "Renderer cleanup failed", var6);
         }
      }
   }

   private void E(Minecraft var1) {
      com.larpclient.loader.nm var8 = null;
      com.larpclient.loader.nm var10 = null;
      int var2;
      boolean var5;
      label133: {
         label136: {
            var2 = fw.x;
            Minecraft var10000 = var1;
            if (var2 == 0) {
               if (var1.level == null) {
                  break label136;
               }

               var10000 = var1;
            }

            if (var2 == 0) {
               if (var10000.player == null) {
                  break label136;
               }

               var10000 = var1;
            }

            var5 = var10000.player.isAlive();
            if (var2 != 0) {
               break label133;
            }

            if (var5) {
               var5 = true;
               break label133;
            }
         }

         var5 = false;
      }

      boolean var3 = var5;
      if (this.I == null) {
         if (!O()) {
            return;
         }

         this.m = new ScheduledThreadPoolExecutor(1, var0 -> {
            Thread var1x = new Thread(var0, "Larp-hud-delivery");
            var1x.setDaemon(true);
            return var1x;
         });
         this.m.setRemoveOnCancelPolicy(true);
         this.I = new fw<>("hud", this.m, com.larpclient.auth.a::u, com.larpclient.auth.a::H, var0 -> {
            gw.C("HUD", "HUD feature group ready; kept loaded while signed in");
            return new z(var0);
         }, var0 -> gw.F("HUD", "Renderer " + var0.stage() + " failed", var0.cause()));
      }

      label116: {
         label137: {
            Minecraft var6 = var1;
            if (var2 == 0) {
               if (var1.player == null) {
                  break label137;
               }

               var6 = var1;
            }

            var5 = var6.player.isAlive();
            if (var2 != 0) {
               break label116;
            }

            if (var5) {
               var5 = true;
               break label116;
            }
         }

         var5 = false;
      }

      label105: {
         label104: {
            boolean var4;
            label103: {
               var4 = var5;
               if (var2 == 0) {
                  if (this.q == var1.level) {
                     var8 = this;
                     if (var2 != 0) {
                        break label103;
                     }

                     if (this.U == var1.player) {
                        var5 = this.b;
                        if (var2 != 0) {
                           break label105;
                        }

                        if (this.b == var4) {
                           break label104;
                        }
                     }
                  }

                  B();
                  this.q = var1.level;
                  this.U = var1.player;
               }

               var8 = this;
            }

            var8.b = var4;
         }

         var5 = var3;
      }

      if (var2 == 0) {
         if (!var5) {
            this.o(true);
         }

         var5 = var3;
      }

      label139: {
         label86: {
            if (var2 == 0) {
               if (!var5) {
                  break label86;
               }

               var10 = this;
               if (var2 != 0) {
                  break label139;
               }

               var5 = this.N;
            }

            if (!var5) {
               var10 = this;
               if (var2 != 0) {
                  break label139;
               }

               if (this.I.W() == fw.s.S) {
                  this.I.W();
               }
            }
         }

         this.N = var3;
         if (var2 != 0) {
            return;
         }

         this.I.p(O());
         var10 = this;
      }

      label70:
      if (var10.T != null) {
         nm var11 = this;
         if (var2 == 0) {
            if (this.K == this.I.l()) {
               break label70;
            }

            var11 = this;
         }

         var11.o(false);
      }

      ho.O(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
