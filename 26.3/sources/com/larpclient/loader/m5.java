package com.larpclient.loader;

import com.larpclient.gw;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;

public final class m5 {
   private final BooleanSupplier j;
   private ScheduledThreadPoolExecutor f;
   private fw<z> w;
   private z b;
   private mx l;
   private boolean d;
   private boolean X;
   private ClientLevel R;
   private static  String[] a;
   private static  String[] c;

   public m5(BooleanSupplier var1) {
      this.j = var1;
      ClientTickEvents.END_CLIENT_TICK.register(this::Y);
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1x -> {
         int var2 = fw.x;
         boolean var5 = false /* VF: Semaphore variable */;

         m5 var11;
         label66: {
            try {
               var5 = true;
               var11 = this;
               if (var2 != 0) {
                  var5 = false;
                  break label66;
               }

               this.v(true);
               if (this.w != null) {
                  this.w.close();
                  var5 = false;
               } else {
                  var5 = false;
               }
            } finally {
               if (var5) {
                  label53: {
                     var11 = this;
                     if (var2 == 0) {
                        if (this.f == null) {
                           break label53;
                        }

                        var11 = this;
                     }

                     var11.f.shutdownNow();
                  }
               }
            }

            var11 = this;
         }

         if (var2 == 0) {
            if (var11.f == null) {
               return;
            }

            var11 = this;
         }

         var11.f.shutdownNow();
      });
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public mx r() {
      int var10000 = fw.x;
      Minecraft var2 = Minecraft.getInstance();
      int var1 = var10000;
      Minecraft var7 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var7 = var2;
      }

      if (var7.isSameThread()) {
         m5 var8 = this;
         if (var1 == 0) {
            if (this.w == null) {
               return null;
            }

            var8 = this;
         }

         if (var1 == 0) {
            if (var8.R == null) {
               return null;
            }

            var8 = this;
         }

         if (var8.R == var2.level && var2.player != null) {
            m5 var9 = this;
            if (var1 == 0) {
               if (!this.j.getAsBoolean()) {
                  return null;
               }

               var9 = this;
            }

            if (var1 == 0) {
               if (var9.d) {
                  return null;
               }

               var9 = this;
            }

            z var3 = var9.w.l();
            if (var3 == null) {
               return null;
            }

            m5 var10 = this;
            if (var1 == 0) {
               if (this.l != null) {
                  if (var1 != 0) {
                     return this.l;
                  }

                  if (this.b == var3) {
                     return this.l;
                  }
               }

               this.v(false);

               try {
                  this.l = Objects.requireNonNull(var3.e(mx.class));
                  var10 = this;
               } catch (Exception | LinkageError var6) {
                  this.d = true;
                  X(new fw.g(fw.o.A, var6));
                  return null;
               }
            }

            try {
               var10.b = var3;
            } catch (Exception | LinkageError var5) {
               this.d = true;
               X(new fw.g(fw.o.A, var5));
               return null;
            }

            return this.l;
         }
      }

      return null;
   }

   public void w() {
      this.v(true);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void v(boolean var1) {
      int var2;
      mx var3;
      label34: {
         var3 = this.l;
         var2 = fw.x;
         m5 var10000 = this;
         if (var2 == 0) {
            this.l = null;
            this.b = null;
            if (!var1) {
               break label34;
            }

            var10000 = this;
         }

         var10000.d = false;
      }

      mx var7 = var3;
      if (var2 != 0) {
         try {
            var7.close();
         } catch (Exception var5) {
            X(new fw.g(fw.o.W, var5));
         }
      } else if (var3 != null) {
         label24:
         try {
            var7 = var3;
            break label24;
         } catch (Exception var6) {
            X(new fw.g(fw.o.W, var6));
         }
      }
   }

   private void Y(Minecraft var1) {
      com.larpclient.loader.m5 var8 = null;
      com.larpclient.loader.m5 var9 = null;
      int var2;
      boolean var5;
      label93: {
         var2 = fw.x;
         label92:
         if (this.j.getAsBoolean()) {
            Minecraft var10000 = var1;
            if (var2 == 0) {
               if (var1.level == null) {
                  break label92;
               }

               var10000 = var1;
            }

            if (var10000.player != null) {
               var5 = true;
               break label93;
            }
         }

         var5 = false;
      }

      boolean var3 = var5;
      boolean var4 = com.larpclient.auth.a.u().allowed();
      m5 var6 = this;
      if (var2 == 0) {
         if (this.w == null) {
            if (!var4) {
               return;
            }

            this.f = new ScheduledThreadPoolExecutor(1, var0 -> {
               Thread var1x = new Thread(var0, "Larp-time-delivery");
               var1x.setDaemon(true);
               return var1x;
            });
            this.f.setRemoveOnCancelPolicy(true);
            this.w = new fw<>("time-changer", this.f, com.larpclient.auth.a::u, com.larpclient.auth.a::H, z::new, m5::X);
         }

         var6 = this;
      }

      label82: {
         if (var2 == 0) {
            if (var6.R == var1.level) {
               break label82;
            }

            this.w();
            var6 = this;
         }

         var6.R = var1.level;
      }

      var5 = var3;
      if (var2 == 0) {
         if (!var3) {
            this.v(true);
         }

         var5 = var3;
      }

      label97: {
         label98: {
            label72: {
               if (var2 == 0) {
                  if (!var5) {
                     break label72;
                  }

                  var8 = this;
                  if (var2 != 0) {
                     break label98;
                  }

                  var5 = this.X;
               }

               if (!var5) {
                  var8 = this;
                  if (var2 != 0) {
                     break label98;
                  }

                  if (this.w.W() == fw.s.S) {
                     this.w.W();
                  }
               }
            }

            this.X = var3;
            var9 = this;
            if (var2 != 0) {
               break label97;
            }

            this.w.p(var4);
            var8 = this;
         }

         if (var8.l == null) {
            return;
         }

         var9 = this;
      }

      if (var2 == 0) {
         if (var9.b == this.w.l()) {
            return;
         }

         var9 = this;
      }

      var9.v(false);
   }

   private static void X(fw.g var0) {
      int var10000 = fw.x;
      gw.F("TimeChanger", "Loader " + var0.stage() + " failed", var0.cause());
      int var1 = var10000;
      Minecraft var2 = Minecraft.getInstance();
      if (var0.stage() != fw.o.W) {
         Minecraft var3 = var2;
         if (var1 == 0) {
            if (var2.player == null) {
               return;
            }

            var3 = var2;
         }

         var3.gui.chatListener().handleSystemMessage(Component.literal("TimeChanger could not load. Toggle it to retry."), false);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
