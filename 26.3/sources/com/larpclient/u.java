package com.larpclient;

import com.larpclient.module.o9;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.InteractionHand;

public final class u {
   private static final long V = 750000000L;
   private final BooleanSupplier K;
   private InteractionHand X;
   private InteractionHand y;
   private p5.u O;
   private double W;
   private double T;
   private double B;
   private double C;
   private double H;
   private boolean h;
   private long U;
   private static  String[] a;
   private static  String[] b;

   public u() {
      this(gu::n);
   }

   public u(BooleanSupplier var1) {
      this.K = var1;
   }

   private static o9 o() {
      boolean var10000 = mz.Y;
      o9 var1 = o9.d();
      boolean var0 = var10000;
      o9 var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var2 = var1;
      }

      if (var0) {
         return var2;
      } else {
         return var2.isRuntimeActive() ? var1 : null;
      }
   }

   public boolean i() {
      return this.y != null;
   }

   public InteractionHand j() {
      return this.X;
   }

   private InteractionHand u(double var1, double var3) {
      boolean var5;
      label42: {
         var5 = mz.Y;
         u var10000 = this;
         if (!var5) {
            if (this.X == null) {
               break label42;
            }

            var10000 = this;
         }

         if (var5) {
            return var10000.X;
         }

         if (v(var10000.X, var1, var3)) {
            return this.X;
         }
      }

      InteractionHand[] var6 = InteractionHand.values();
      int var7 = var6.length;
      int var8 = 0;

      while (var8 < var7) {
         InteractionHand var9 = var6[var8];
         if (!var5) {
            if (v(var9, var1, var3)) {
               return var9;
            }

            var8++;
         }

         if (var5) {
            break;
         }
      }

      return null;
   }

   private static boolean v(InteractionHand var0, double var1, double var3) {
      boolean var10000 = mz.Y;
      p5.u var6 = p5.u(var0);
      boolean var5 = var10000;
      p5.u var7 = var6;
      if (!var5) {
         if (var6 == null) {
            return false;
         }

         var7 = var6;
      }

      var10000 = var7.contains(var1, var3);
      return var5 ? var10000 : var10000;
   }

   public boolean N(double var1, double var3, int var5) {
      int var10000 = (mz.Y ? 1 : 0);
      o9 var7 = o();
      boolean var6 = (boolean)(var10000 != 0);
      var10000 = (this.i() ? 1 : 0);
      if (!var6) {
         if (!(var10000 != 0)) {
            InteractionHand var8 = var7 == null ? null : this.u(var1, var3);
            if (!var6) {
               if (var8 != null) {
                  var10000 = var5;
                  if (!var6) {
                     if (var5 == 0) {
                        this.O = p5.u(var8);
                        this.X = this.y = var8;
                        this.W = var1;
                        this.T = var3;
                        this.B = var7.F(var8);
                        this.C = var7.B(var8);
                        gw.a(a(-8774, -25849), "Dragging {} in chat", X(var8));
                        return true;
                     }

                     var10000 = var5;
                  }

                  if (!var6) {
                     if (var10000 == 1) {
                        this.X = var8;
                        var7.X(var8);
                        this.S();
                        this.C();
                        gw.a("ViewModel", "Reset {} size and position from chat", X(var8));
                        return true;
                     }

                     var10000 = 0;
                  }

                  return (boolean)(var10000 != 0);
               }

               this.P();
            }

            return false;
         }

         var10000 = ((boolean)(1 != 0) ? 1 : 0);
      }

      return var10000;
   }

   public boolean Y(double var1, double var3, int var5) {
      boolean var6 = mz.Y;
      boolean var10000 = this.i();
      if (!var6) {
         if (var10000) {
            if (var6) {
               return (boolean)(var5 != 0);
            }

            if (var5 == 0) {
               o9 var7 = o();
               if (!var6) {
                  if (var7 != null) {
                     if (this.O == null) {
                        return true;
                     }

                     double var12 = (var1 - this.W) * this.O.unitsPerPixelX();
                     byte var10001 = (byte)(this.O.left() ? 1 : 0);
                     if (!var6) {
                        var10001 = (byte)(var10001 != 0 ? -1 : 1);
                     }

                     double var8 = var12 * var10001;
                     double var10 = -(var3 - this.T) * this.O.unitsPerPixelY();
                     var7.w(this.y, this.B + var8, this.C + var10);
                     this.S();
                     return true;
                  }

                  this.d();
               }

               return true;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public boolean P(int var1) {
      boolean var2 = mz.Y;
      int var10000 = (this.i() ? 1 : 0);
      if (!var2) {
         label20:
         if (var10000 != 0) {
            var10000 = var1;
            if (!var2) {
               if (var1 != 0) {
                  break label20;
               }

               this.d();
               var10000 = 1;
            }

            return (boolean)(var10000 != 0);
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   public boolean N(double var1, double var3, double var5) {
      int var10000 = (mz.Y ? 1 : 0);
      o9 var8 = o();
      boolean var7 = (boolean)(var10000 != 0);
      if (var8 != null) {
         u var10 = this;
         if (!var7) {
            if (this.X == null) {
               return false;
            }

            var10 = this;
         }

         if (!var7) {
            if (!v(var10.X, var1, var3)) {
               return false;
            }

            this.H += var5;
            var10 = this;
         }

         int var9 = (int)var10.H;
         var10000 = var9;
         if (!var7) {
            if (var9 != 0) {
               this.H -= var9;
               var8.b(this.X, var9);
               this.S();
            }

            var10000 = 1;
         }

         return (boolean)(var10000 != 0);
      } else {
         return false;
      }
   }

   public void P() {
      boolean var1 = mz.Y;
      u var10000 = this;
      if (!var1) {
         if (this.i()) {
            this.d();
         }

         this.X = null;
         var10000 = this;
      }

      var10000.H = 0.0;
   }

   public void k(boolean var1) {
      u var3;
      label24: {
         boolean var2 = mz.Y;
         boolean var10000 = var1;
         if (!var2) {
            if (var1) {
               return;
            }

            var3 = this;
            if (var2) {
               break label24;
            }

            var10000 = this.i();
         }

         if (!var10000) {
            return;
         }

         var3 = this;
      }

      var3.d();
   }

   public void G() {
      this.P();
      this.C();
   }

   private void d() {
      this.y = null;
      this.O = null;
      this.C();
   }

   private void S() {
      this.h = true;
      this.U = System.nanoTime();
   }

   private void C() {
      boolean var1 = mz.Y;
      u var10000 = this;
      if (!var1) {
         if (!this.h) {
            return;
         }

         var10000 = this;
      }

      label23: {
         if (!var1) {
            if (!var10000.K.getAsBoolean()) {
               break label23;
            }

            var10000 = this;
         }

         var10000.h = false;
         gw.a("ViewModel", "Saved chat hand placement to the active profile");
         if (!var1) {
            return;
         }
      }

      gw.b("ViewModel", "Hand placement save failed; retrying on the next edit or when chat closes");
   }

   public void S(GuiGraphicsExtractor var1, int var2, int var3, boolean var4) {
      net.minecraft.world.InteractionHand var17 = null;
      com.larpclient.u var21 = null;
      com.larpclient.u var16 = null;
      net.minecraft.world.InteractionHand var18 = null;
      int var10000 = (mz.Y ? 1 : 0);
      o9 var6 = o();
      boolean var5 = (boolean)(var10000 != 0);
      if (var6 == null) {
         var21 = this;
         label67:
         if (!var5) {
            if (this.X == null) {
               var21 = this;
               if (var5) {
                  break label67;
               }

               if (!this.i()) {
                  return;
               }
            }

            var21 = this;
         }

         var21.P();
      } else {
         var10000 = (this.h ? 1 : 0);
         label131:
         if (!var5) {
            if (this.h) {
               var10000 = (this.i() ? 1 : 0);
               if (var5) {
                  break label131;
               }

               if (var10000 == 0) {
                  long var23;
                  var10000 = (byte)((var23 = System.nanoTime() - this.U - 750000000L) == 0L ? 0 : (var23 < 0L ? -1 : 1));
                  if (var5) {
                     break label131;
                  }

                  if (var10000 > 0) {
                     this.C();
                  }
               }
            }

            var10000 = (var4 ? 1 : 0);
         }

         label121: {
            label120: {
               label135: {
                  if (!var5) {
                     if (var10000 != 0) {
                        break label120;
                     }

                     var16 = this;
                     if (var5) {
                        break label135;
                     }

                     var10000 = (this.i() ? 1 : 0);
                  }

                  if (var10000 != 0) {
                     break label120;
                  }

                  var16 = this;
               }

               var17 = var16.u(var2, var3);
               break label121;
            }

            var17 = null;
         }

         InteractionHand var7 = var17;
         hk.s(this.X, var7);
         InteractionHand[] var8 = InteractionHand.values();
         int var9 = var8.length;
         int var10 = 0;

         while (var10 < var9) {
            InteractionHand var11 = var8[var10];
            p5.u var12 = p5.u(var11);
            label103:
            if (!var5) {
               label101:
               if (var12 != null) {
                  var18 = var11;
                  label99:
                  if (!var5) {
                     if (var11 != this.X) {
                        var18 = var11;
                        if (var5) {
                           break label99;
                        }

                        if (var11 != var7) {
                           break label101;
                        }
                     }

                     var18 = var11;
                  }

                  String var13;
                  label90: {
                     var13 = X(var18) + " " + String.format(Locale.ROOT, "%.2fx", var6.Z(var11));
                     p5.u var19 = var12;
                     if (!var5) {
                        if (var12.y() > 16) {
                           var10000 = var12.y() - 13;
                           break label90;
                        }

                        var19 = var12;
                     }

                     var10000 = var19.y() + var12.height() + 3;
                  }

                  int var14 = var10000;
                  p3.w(var1, var13, Math.max(2, var12.x()), var14, 10.0, var11 == this.X ? -1 : -1325400065);
                  if (var5) {
                     break label103;
                  }

                  if (var11 == this.X && !this.i()) {
                     double var22;
                     String var10001;
                     double var10002;
                     label81: {
                        var10001 = "Drag to move, scroll to resize, right-click to reset";
                        var10002 = Math.max(2, var12.x());
                        int var10003 = var12.y();
                        if (!var5) {
                           if (var10003 > 16) {
                              var22 = var14 - 11;
                              break label81;
                           }

                           var10003 = var14 + 11;
                        }

                        var22 = var10003;
                     }

                     p3.w(var1, var10001, var10002, var22, 9.0, -1694498817);
                  }
               }

               var10++;
            }

            if (var5) {
               break;
            }
         }
      }
   }

   private static String X(InteractionHand var0) {
      return var0 == InteractionHand.OFF_HAND ? "Offhand" : "Main hand";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
