package com.larpclient.loader.features.q5;

import com.larpclient.gw;
import com.larpclient.loader.fc;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;

public final class d implements fc {
   private static  String R;
   private static final double d = 0.5;
   private volatile int C;
   private LocalPlayer X;
   private double I;
   private boolean u;
   private int c;
   private double x;
   private boolean A;
   private Packet<?> g;
   private static  String[] a;
   private static  String[] b;

   public boolean report(LocalPlayer var1, boolean var2, BooleanSupplier var3) {
      boolean var10 = false;
      boolean var4 = e.d;
      LocalPlayer var10000 = var1;
      if (!var4) {
         if (var1 != this.X) {
            this.a(var1);
         }

         var10000 = var1;
      }

      double var5;
      var5 = var10000.fallDistance;
      this.x = Math.max(this.x, var5);
      this.u = false;
      var10 = var2;
      label114:
      if (!var4) {
         if (var2 == false) {
            var10 = var1.isInWater();
            if (var4) {
               break label114;
            }

            if (var10 == false) {
               var10 = var1.isInLava();
               if (var4) {
                  break label114;
               }

               if (var10 == false) {
                  var10 = var1.onClimbable();
                  if (var4) {
                     break label114;
                  }

                  if (var10 == false) {
                     var10 = var1.isPassenger();
                     if (var4) {
                        break label114;
                     }

                     if (var10 == false) {
                        var10 = var1.getAbilities().flying;
                        if (var4) {
                           break label114;
                        }

                        if (var10 == false) {
                           var10 = var1.isAlive();
                           if (var4) {
                              break label114;
                           }

                           if (var10 != false) {
                              var10 = (0 != 0);
                              break label114;
                           }
                        }
                     }
                  }
               }
            }
         }

         var10 = (1 != 0);
      }

      byte var7 = (byte)(var10 ? 1 : 0);
      byte var11 = var7;
      if (!var4) {
         if (var7 != (byte)(false ? 1 : 0)) {
            this.I(var2 != false ? a(-671, -4302) : a(-658, -20023));
            this.I = 0.0;
            return (boolean)var2;
         }

         double var14;
         var11 = (byte)((var14 = var5 - this.I) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1));
      }

      if (!var4) {
         if (var11 < 0) {
            this.I = 0.0;
         }

         var11 = (byte)(var3.getAsBoolean() ? 1 : 0);
      }

      if (!var4) {
         if (var11 != 0) {
            if (var4) {
               return this.A;
            }

            label82:
            if (!this.A) {
               var10000 = var1;
               if (!var4) {
                  if (var1.isFallFlying()) {
                     break label82;
                  }

                  var10000 = var1;
               }

               double var8 = var10000.getAttributeValue(Attributes.SAFE_FALL_DISTANCE) - 0.5;
               if (!var4) {
                  if (var5 - this.I <= var8) {
                     return false;
                  }

                  this.I = var5;
                  this.u = true;
                  this.c++;
               }

               int var13 = this.c;
               if (!var4) {
                  if (this.c == 1) {
                     gw.a(a(-670, -29886), a(-668, -7421), new Object[]{e(var5)});
                  }

                  var13 = 1;
               }

               return (var13 != 0);
            }
         }

         var11 = 0;
      }

      return (var11 != 0);
   }

   public boolean holdGlideStart(Packet<?> var1) {
      boolean var2 = e.d;
      boolean var10000 = this.u;
      if (!var2) {
         label27:
         if (this.u) {
            Packet var4 = this.g;
            if (!var2) {
               if (this.g != null) {
                  break label27;
               }

               var4 = var1;
            }

            var10000 = var4 instanceof ServerboundPlayerCommandPacket;
            if (var2) {
               return var10000;
            }

            if (var10000) {
               ServerboundPlayerCommandPacket var3 = (ServerboundPlayerCommandPacket)var1;
               if (var3.getAction() == Action.START_FALL_FLYING && Minecraft.getInstance().player == this.X) {
                  this.g = var1;
                  return true;
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public void afterPositionSent(LocalPlayer var1) {
      boolean var2 = e.d;
      d var10000 = this;
      if (!var2) {
         if (this.g == null) {
            return;
         }

         var10000 = this;
      }

      Packet var3 = var10000.g;
      this.g = null;
      LocalPlayer var4 = var1;
      if (!var2) {
         if (var1 != this.X) {
            return;
         }

         var4 = var1;
      }

      if (!var2) {
         if (var4.connection == null) {
            return;
         }

         var4 = var1;
      }

      var4.connection.send(var3);
      gw.a(a(-672, 17504), a(-667, -6381), new Object[0]);
   }

   public void corrected(LocalPlayer var1) {
      boolean var2 = e.d;
      LocalPlayer var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 == this.X) {
         d var3 = this;
         if (!var2) {
            if (this.c == 0) {
               return;
            }

            var3 = this;
         }

         if (!var2) {
            if (var3.A) {
               return;
            }

            this.A = true;
            var3 = this;
         }

         var3.u = false;
         gw.C(a(-672, 17504), a(-669, -19878), new Object[]{this.c});
      }
   }

   public boolean correctedFall() {
      return this.A;
   }

   public void restart() {
      this.C++;
   }

   public void close() {
      boolean var1 = e.d;
      d var10000 = this;
      if (!var1) {
         if (this.g != null) {
            LocalPlayer var2 = Minecraft.getInstance().player;
            if (var2 != null) {
               this.afterPositionSent(var2);
            }

            this.g = null;
         }

         var10000 = this;
      }

      var10000.restart();
   }

   public void tick(MinecraftServer var1, UUID var2) {
      int var3 = this.C;
      var1.execute(() -> {
         boolean var10000 = e.d;
         ServerPlayer var5 = var1.getPlayerList().getPlayer(var2);
         boolean var4 = var10000;
         if (this.C == var3) {
            ServerPlayer var6 = var5;
            if (!var4) {
               if (var5 == null) {
                  return;
               }

               var6 = var5;
            }

            if (!var4) {
               if (!var6.isAlive()) {
                  return;
               }

               var6 = var5;
            }

            var6.fallDistance = 0.0;
         }
      });
   }

   private void I(String var1) {
      d var10000;
      label31: {
         label33: {
            boolean var2;
            label34: {
               var2 = e.d;
               var10000 = this;
               if (!var2) {
                  if (this.c > 0) {
                     break label34;
                  }

                  var10000 = this;
               }

               if (var2) {
                  break label31;
               }

               if (!var10000.A) {
                  break label33;
               }
            }

            String var3 = a(-672, 17504);
            String var10001 = a(-657, -6188);
            Object[] var10002 = new Object[4];
            Object[] var10003 = var10002;
            byte var10004 = 0;
            String var10005 = var1;
            if (!var2) {
               var10002[0] = var1;
               var10002[1] = e(this.x);
               var10002[2] = this.c;
               var10003 = var10002;
               var10004 = 3;
               var10005 = this.A ? a(-666, -18051) : "";
            }

            var10003[var10004] = var10005;
            gw.C(var3, var10001, var10002);
         }

         this.c = 0;
         this.x = 0.0;
         var10000 = this;
      }

      var10000.A = false;
   }

   private void a(LocalPlayer var1) {
      this.X = var1;
      this.I = 0.0;
      this.u = false;
      this.c = 0;
      this.x = 0.0;
      this.A = false;
      this.g = null;
   }

   private static double e(double var0) {
      return Math.round(var0 * 10.0) / 10.0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
