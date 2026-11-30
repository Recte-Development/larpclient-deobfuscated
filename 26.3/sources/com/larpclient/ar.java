package com.larpclient;

import com.larpclient.loader.f3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class ar extends ab {
   private static final int V = 6;
   private static final int D = 22;
   private static final int c = 6;
   private static final int W = 14;
   private static final int k = -14999514;
   private static final int F = -14275533;
   private static final int n = -13880517;
   private static final int t = -12958899;
   private final sf B;
   private int m = -1;
   private int s;
   private int d;
   private boolean r;
   private static  String[] a;
   private static  String[] b;

   public ar(sf var1) {
      this.B = var1;
      this.x = 102;
   }

   @Override
   public void bounds(int var1, int var2, int var3) {
      super.bounds(var1, var2, var3);
      this.x = 40 + this.x() * this.X() + 14;
   }

   private int x() {
      return this.B.i();
   }

   private int X() {
      return Math.clamp((this.y - 12) / this.x(), 3, 10);
   }

   private int V() {
      return (this.y - 24) / 9;
   }

   private int V(int var1) {
      return this.H + (var1 - 1) * (this.V() + 3);
   }

   private int i() {
      return this.p + 22 + 6;
   }

   private int g() {
      return this.H + (this.y - this.x() * this.X()) / 2;
   }

   private int v() {
      return this.i() + 6;
   }

   private int P(double var1) {
      return f3.f.Y(this.x()) + (int)Math.floor((var1 - this.g()) / this.X());
   }

   private int S(double var1) {
      return f3.f.Y(this.x()) + (int)Math.floor((var1 - this.v()) / this.X());
   }

   private boolean r(int var1, int var2) {
      return f3.f.X(var1, var2, this.x());
   }

   private int G(double var1, double var3) {
      byte var9 = 0;
      boolean var5 = sy.p;
      double var11;
      int var10000 = (var11 = var3 - this.p) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      if (!var5) {
         label53:
         if (var10000 >= 0) {
            double var12;
            var10000 = (var12 = var3 - (this.p + 22)) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            if (!var5) {
               if (var10000 >= 0) {
                  break label53;
               }

               var10000 = 1;
            }

            int var6 = var10000;

            while (true) {
               if (var6 <= 9) {
                  label60: {
                     double var8 = var1;
                     int var10001 = this.V(var6);
                     if (!var5) {
                        double var13;
                        var9 = (byte)((var13 = var1 - var10001) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1));
                        if (var5) {
                           break;
                        }

                        if (var9 < 0) {
                           break label60;
                        }

                        var8 = var1;
                        var10001 = this.V(var6) + this.V();
                     }

                     double var14;
                     var10000 = (var14 = var8 - var10001) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                     if (var5) {
                        return var10000;
                     }

                     if (var10000 < 0) {
                        return var6;
                     }
                  }

                  var6++;
                  if (!var5) {
                     continue;
                  }
               }

               var9 = 0;
               break;
            }

            return var9;
         }

         var10000 = 0;
      }

      return var10000;
   }

   private static ItemStack u(int var0) {
      boolean var10000 = sy.p;
      LocalPlayer var2 = Minecraft.getInstance().player;
      boolean var1 = var10000;
      LocalPlayer var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return ItemStack.EMPTY;
         }

         var3 = var2;
      }

      return var3.getInventory().getItem(var0 - 1);
   }

   private static String c(int var0) {
      boolean var10000 = sy.p;
      ItemStack var2 = u(var0);
      boolean var1 = var10000;
      ItemStack var10001 = var2;
      if (!var1) {
         if (var2.isEmpty()) {
            return "Slot " + var0 + ": " + "empty, put a block here";
         }

         var10001 = var2;
      }

      return "Slot " + var0 + ": " + var10001.getHoverName().getString();
   }

   @Override
   public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      com.larpclient.sf var26 = null;
      int var25 = 0;
      int var28 = 0;
      int var29 = 0;
      String var31 = null;
      String var33 = null;
      int var5 = 1;
      boolean var4 = sy.p;

      ar var10000;
      while (true) {
         if (var5 <= 9) {
            var10000 = this;
            if (var4) {
               break;
            }

            this.k(var1, var5, var2, var3);
            var5++;
            if (!var4) {
               continue;
            }
         }

         var5 = this.x();
         var10000 = this;
         break;
      }

      int var6 = var10000.X();
      int var7 = this.g();
      int var8 = this.v();
      int var9 = f3.f.Y(var5);
      int var24 = var6;
      if (!var4) {
         var24 = var6 >= 5 ? 1 : 0;
      }

      int var10 = var24;
      hm.O(var1, this.H, this.i(), this.y, this.x - 22 - 6, 5, -14999514);
      int var11 = 0;

      label191: {
         label204: {
            int var12;
            label205: {
               while (true) {
                  if (var11 < var5) {
                     var25 = 0;
                     if (var4) {
                        break;
                     }

                     var12 = 0;

                     while (var12 < var5) {
                        int var13 = var9 + var12;
                        int var14 = var9 + var11;
                        var26 = this.B;
                        if (var4) {
                           break label205;
                        }

                        label216: {
                           int var15 = this.B.Q(var13, var14);
                           int var16 = var7 + var12 * var6;
                           int var17 = var8 + var11 * var6;
                           int var27 = var15;
                           if (!var4) {
                              if (var15 > 0) {
                                 qo.M(var1, var16, var17, var6, var6, sf.g[var15 - 1]);
                                 if (!var4) {
                                    break label216;
                                 }
                              }

                              var27 = var13;
                           }

                           label173: {
                              label209: {
                                 if (!var4) {
                                    if (var27 != 16) {
                                       break label209;
                                    }

                                    var27 = var14;
                                 }

                                 if (var4) {
                                    break label173;
                                 }

                                 if (var27 == 16) {
                                    var27 = 1;
                                    break label173;
                                 }
                              }

                              var27 = 0;
                           }

                           int var18;
                           var18 = var27;
                           var28 = var13;
                           label161:
                           if (!var4) {
                              if (var13 != 16) {
                                 var28 = var14;
                                 if (var4) {
                                    break label161;
                                 }

                                 if (var14 != 16) {
                                    var28 = 0;
                                    break label161;
                                 }
                              }

                              var28 = 1;
                           }

                           int var10003;
                           int var10004;
                           int var10005;
                           label153: {
                              int var19 = var28;
                              var10003 = var6 - var10;
                              var10004 = var6;
                              var10005 = var10;
                              if (!var4) {
                                 var10004 = var6 - var10;
                                 if (var18 != 0) {
                                    var10005 = -12958899;
                                    break label153;
                                 }

                                 var10005 = var19;
                              }

                              if (!var4) {
                                 var10005 = var10005 != 0 ? -13880517 : -14275533;
                              }
                           }

                           qo.M(var1, var16, var17, var10003, var10004, var10005);
                        }

                        var12++;
                        if (var4) {
                           break;
                        }
                     }

                     var11++;
                     if (!var4) {
                        continue;
                     }
                  }

                  qo.q(var1, var7 + (16 - var9) * var6 - 1, var8 + (16 - var9) * var6 - 1, var6 + 1, var6 + 1, -2130706433);
                  var11 = this.P(var2);
                  var25 = this.S(var3);
                  break;
               }

               label137: {
                  label211: {
                     var12 = var25;
                     var29 = var2;
                     if (!var4) {
                        if (var2 < var7) {
                           break label211;
                        }

                        var29 = var3;
                     }

                     if (!var4) {
                        if (var29 < var8) {
                           break label211;
                        }

                        var29 = (this.r(var11, var12) ? 1 : 0);
                     }

                     if (var4) {
                        break label137;
                     }

                     if (var29 != 0) {
                        var29 = 1;
                        break label137;
                     }
                  }

                  var29 = 0;
               }

               int var20 = var29;
               if (!var4) {
                  if (var20 == 0) {
                     break label204;
                  }

                  qo.q(var1, var7 + (var11 - var9) * var6 - 1, var8 + (var12 - var9) * var6 - 1, var6 + 1, var6 + 1, -1056964609);
               }

               var26 = this.B;
            }

            int var21;
            label116: {
               label115: {
                  var21 = var26.Q(var11, var12);
                  int var30 = var11;
                  if (!var4) {
                     if (var11 != 16) {
                        break label115;
                     }

                     var30 = var12;
                  }

                  if (var30 == 16) {
                     var31 = " (where you stand)";
                     break label116;
                  }
               }

               var31 = "";
            }

            String var23;
            label107: {
               var23 = var31;
               int var32 = var21;
               if (!var4) {
                  if (var21 > 0) {
                     break label107;
                  }

                  var33 = var23;
                  if (var4) {
                     break label191;
                  }

                  var32 = (com.larpclient.DecompiledValues.integer(var23.isEmpty()));
               }

               if (var32 != 0) {
                  break label204;
               }
            }

            String var34;
            label99: {
               int var10001 = var21;
               if (!var4) {
                  if (var21 <= 0) {
                     var34 = "Empty";
                     break label99;
                  }

                  var10001 = var21;
               }

               var34 = c(var10001);
            }

            var1.setTooltipForNextFrame(Component.literal(var34 + var23), var2, var3);
         }

         var33 = ri.m("Top is ahead of you. Left click paints, right click erases", Math.max(1, this.y - 12), ri.r.d);
      }

      String var22 = var33;
      ri.W(var1, var22, this.H + 6, var8 + var5 * var6 + 4, -6643287, ri.r.d);
   }

   private void k(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      int var10000 = (com.larpclient.DecompiledValues.integer(sy.p));
      int var6 = this.V(var2);
      boolean var5 = com.larpclient.DecompiledValues.bool(var10000);
      int var7 = this.V();
      var10000 = this.B.n();
      if (!var5) {
         var10000 = var10000 == var2 ? 1 : 0;
      }

      int var8 = var10000;
      var10000 = this.G(var3, var4);
      if (!var5) {
         var10000 = var10000 == var2 ? 1 : 0;
      }

      int var9;
      int var10006;
      label59: {
         var9 = var10000;
         var10006 = var8;
         if (!var5) {
            if (var8 != 0) {
               var10006 = -12958899;
               break label59;
            }

            var10006 = var9;
         }

         if (!var5) {
            var10006 = var10006 != 0 ? -13880517 : -14999514;
         }
      }

      label53: {
         label52: {
            hm.O(var1, var6, this.p, var7, 22, 4, var10006);
            qo.M(var1, var6 + 3, this.p + 22 - 3, var7 - 6, 2, sf.g[var2 - 1]);
            ItemStack var10 = u(var2);
            if (!var5) {
               if (var10.isEmpty()) {
                  break label52;
               }

               var1.item(var10, var6 + (var7 - 16) / 2, this.p + 2);
            }

            if (!var5) {
               break label53;
            }
         }

         ri.W(var1, String.valueOf(var2), var6 + (var7 - ri.p(String.valueOf(var2), ri.r.d)) / 2, this.p + 6, mk.d, ri.r.d);
      }

      var10000 = var8;
      if (!var5) {
         if (var8 != 0) {
            qo.q(var1, var6, this.p, var7, 22, mk.T(var6));
         }

         var10000 = var9;
      }

      if (var10000 != 0) {
         var1.setTooltipForNextFrame(Component.literal(c(var2)), var3, var4);
      }
   }

   @Override
   public boolean click(double var1, double var3, int var5) {
      int var10000 = (com.larpclient.DecompiledValues.integer(sy.p));
      int var7 = this.G(var1, var3);
      boolean var6 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = var7;
      if (!var6) {
         if (var7 > 0) {
            this.B.D(var7);
            return true;
         }

         var10000 = this.P(var1);
      }

      int var8 = var10000;
      int var9 = this.S(var3);
      double var15;
      var10000 = (var15 = var1 - this.g()) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      if (!var6) {
         if (var10000 >= 0) {
            double var16;
            var10000 = (var16 = var3 - this.v()) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
            if (var6) {
               return com.larpclient.DecompiledValues.bool(var10000);
            }

            label55:
            if (var10000 >= 0) {
               var10000 = (com.larpclient.DecompiledValues.integer(this.r(var8, var9)));
               if (!var6) {
                  if (var10000 == 0) {
                     break label55;
                  }

                  var10000 = var5;
               }

               if (!var6) {
                  if (var10000 == 2) {
                     int var10 = this.B.Q(var8, var9);
                     var10000 = var10;
                     if (!var6) {
                        if (var10 > 0) {
                           this.B.D(var10);
                        }

                        var10000 = 1;
                     }

                     return com.larpclient.DecompiledValues.bool(var10000);
                  }

                  var10000 = var5;
               }

               if (!var6) {
                  if (var10000 > 1) {
                     return false;
                  }

                  this.m = var5;
                  this.r = false;
                  this.s = var8;
                  this.d = var9;
                  this.r = this.r | this.B.g(var8, var9, this.r());
                  var10000 = 1;
               }

               return com.larpclient.DecompiledValues.bool(var10000);
            }
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private int r() {
      boolean var1 = sy.p;
      ar var10000 = this;
      if (!var1) {
         if (this.m == 1) {
            return 0;
         }

         var10000 = this;
      }

      return var10000.B.n();
   }

   @Override
   public void drag(double var1, double var3) {
      boolean var5 = sy.p;
      ar var10000 = this;
      if (!var5) {
         if (this.m < 0) {
            return;
         }

         var10000 = this;
      }

      int var6 = var10000.P(var1);
      int var7 = this.S(var3);
      int var8 = var6 - this.s;
      int var9 = var7 - this.d;
      int var10 = Math.max(Math.abs(var8), Math.abs(var9));
      int var11 = 1;

      while (true) {
         if (var11 <= var10) {
            int var12 = this.s + (int)Math.round((double)var8 * var11 / var10);
            if (var5) {
               break;
            }

            int var13 = this.d + (int)Math.round((double)var9 * var11 / var10);
            if (!var5) {
               if (this.r(var12, var13)) {
                  this.r = this.r | this.B.g(var12, var13, this.r());
               }

               var11++;
            }

            if (!var5) {
               continue;
            }
         }

         this.s = var6;
         this.d = var7;
         break;
      }
   }

   @Override
   public void release() {
      ar var2;
      byte var10001;
      label23: {
         boolean var1 = sy.p;
         var2 = this;
         if (!var1) {
            if (this.m < 0) {
               return;
            }

            var2 = this;
            var10001 = -1;
            if (var1) {
               break label23;
            }

            this.m = -1;
            var2 = this;
         }

         if (var2.r) {
            this.B.z();
         }

         var2 = this;
         var10001 = 0;
      }

      var2.r = com.larpclient.DecompiledValues.bool(var10001);
   }

   public boolean L(int var1) {
      boolean var2 = sy.p;
      int var10000 = var1;
      if (!var2) {
         var10000 = var1 != this.x() ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
