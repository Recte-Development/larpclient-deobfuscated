package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.v8;
import com.larpclient.module.vr;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class m3 {
   private static m3 D;
   private final Module u;
   private final v z = new v();
   private LocalPlayer i;
   private Object B;

   public m3(Module var1) {
      this.u = var1;
   }

   public boolean k() {
      return this.z.I();
   }

   public boolean L() {
      boolean var1 = qe.L;
      m3 var10000 = this;
      if (!var1) {
         if (!this.k()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.T()) {
            return false;
         }

         var10000 = D;
      }

      if (!var1) {
         if (var10000 != this) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.z.R(this.i.getInventory().getSelectedSlot());
      return var1 ? var2 : var2;
   }

   public static boolean W(Module var0) {
      boolean var1;
      m3 var10000;
      var1 = qe.L;
      var10000 = D;
      label66:
      if (!var1) {
         if (D != null) {
            var10000 = D;
            if (var1) {
               break label66;
            }

            if (!D.T()) {
               D.W();
            }
         }

         var10000 = D;
      }

      label57: {
         if (!var1) {
            if (var10000 == null) {
               break label57;
            }

            var10000 = D;
         }

         if (var10000.u != var0) {
            return false;
         }
      }

      boolean var3 = v8.j();
      if (var1) {
         return var3;
      }

      if (!var3) {
         vr var2 = rm.O(vr.class);
         vr var4 = var2;
         if (!var1) {
            if (var2 == null) {
               return true;
            }

            var4 = var2;
         }

         if (!var1) {
            if (var4 == var0) {
               return true;
            }

            var4 = var2;
         }

         boolean var5 = var4.R();
         return var1 ? var5 : !var5;
      } else {
         return false;
      }
   }

   public boolean h(LocalPlayer var1, int var2) {
      m3 var8 = null;
      boolean var3 = qe.L;
      int var10000 = var2;
      if (!var3) {
         if (var2 >= 0) {
            if (var3) {
               return (var2 != 0);
            }

            if (var2 < 9 && var1 != null) {
               int var9 = (W(this.u) ? 1 : 0);
               if (var3) {
                  return (var9 != 0);
               }

               if (var9 != 0) {
                  Minecraft var4 = Minecraft.getInstance();
                  LocalPlayer var6 = var1;
                  if (!var3) {
                     if (var1 != var4.player) {
                        return false;
                     }

                     var6 = var1;
                  }

                  if (var6.level() == var4.level) {
                     var9 = (this.k() ? 1 : 0);
                     label47:
                     if (!var3) {
                        if (var9 != 0) {
                           var9 = (this.T() ? 1 : 0);
                           if (var3) {
                              break label47;
                           }

                           if (var9 == 0) {
                              this.W();
                           }
                        }

                        var9 = var1.getInventory().getSelectedSlot();
                     }

                     int var5 = var9;
                     if (!var3) {
                        label38: {
                           if (var5 == var2) {
                              var8 = this;
                              if (var3) {
                                 break label38;
                              }

                              if (!this.k()) {
                                 return true;
                              }
                           }

                           this.z.q(var5, var2);
                           this.i = var1;
                           this.B = var4.level;
                           var8 = this;
                        }

                        D = var8;
                        var1.getInventory().setSelectedSlot(var2);
                     }

                     return true;
                  }

                  return false;
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public void S(Minecraft var1, boolean var2) {
      boolean var3 = qe.L;
      m3 var10000 = this;
      if (!var3) {
         if (!this.k()) {
            return;
         }

         var10000 = this;
      }

      boolean var4 = var10000.T();
      if (!var3) {
         if (!var4) {
            this.W();
            return;
         }

         var4 = v8.j();
      }

      if (var4) {
         if (D != this) {
            return;
         }

         D = null;
         if (!var3) {
            return;
         }
      }

      if (var1.gui.screen() == null) {
         var10000 = this;
         if (!var3) {
            if (m_.Z(this.i)) {
               return;
            }

            var10000 = this;
         }

         var10000.g(var1, var2);
      }
   }

   public void g(Minecraft var1, boolean var2) {
      boolean var10000 = qe.L;
      byte var4 = (byte)(this.T() ? 1 : 0);
      boolean var3 = var10000;
      byte var10001 = var4;
      if (!var3) {
         var10001 = (byte)(var4 != 0 ? this.i.getInventory().getSelectedSlot() : -1);
      }

      byte var10002;
      label37: {
         label41: {
            var10002 = (byte)(var2 ? 1 : 0);
            if (!var3) {
               if (var2 == false) {
                  break label41;
               }

               var10002 = var4;
            }

            if (var3) {
               break label37;
            }

            if (var10002 != 0) {
               var10002 = 1;
               break label37;
            }
         }

         var10002 = 0;
      }

      int var5 = this.z.f(var10001, (var10002 != 0));
      if (!var3) {
         if (var5 >= 0) {
            this.i.getInventory().setSelectedSlot(var5);
         }

         this.W();
      }
   }

   private boolean T() {
      m3 var4 = null;
      boolean var10000 = qe.L;
      Minecraft var2 = Minecraft.getInstance();
      boolean var1 = var10000;
      var10000 = (boolean)this;
      if (!var1) {
         if (this.i == null) {
            return false;
         }

         var10000 = (boolean)this;
      }

      label42: {
         if (!var1) {
            if (var10000.i != var2.player) {
               return false;
            }

            var4 = this;
            if (var1) {
               break label42;
            }

            var10000 = (boolean)this.B;
         }

         if (var10000 != var2.level) {
            return false;
         }

         var4 = this;
      }

      var10000 = var4.i.isAlive();
      return var1 ? var10000 : var10000;
   }

   private void W() {
      boolean var1 = qe.L;
      m3 var10000 = D;
      if (!var1) {
         if (D == this) {
            D = null;
         }

         this.z.F();
         this.i = null;
         var10000 = this;
      }

      var10000.B = null;
   }
}
