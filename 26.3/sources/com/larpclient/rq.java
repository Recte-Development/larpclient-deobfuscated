package com.larpclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class rq {
   public static final float O = 0.86F;
   private final List<ab> u = new ArrayList<>();
   private final Runnable X;
   private final Runnable E;
   private ry.h H;
   private ho.g U;
   private ab Y;
   private boolean q;
   private double l;
   private double j;
   private int R;
   private final sk F = new sk(0.0);
   private static  String[] a;
   private static  String[] b;

   public rq(Runnable var1, Runnable var2) {
      this.X = var1;
      this.E = var2;
   }

   public boolean J() {
      return this.H != null;
   }

   public ry.h C() {
      return this.H == null ? null : new ry.h(this.H.x(), this.H.y(), (int)Math.ceil(this.H.width() * 0.86F), (int)Math.ceil(this.H.height() * 0.86F));
   }

   private double g(double var1) {
      return this.H.x() + (var1 - this.H.x()) / 0.86F;
   }

   private double y(double var1) {
      return this.H.y() + (var1 - this.H.y()) / 0.86F;
   }

   public void k() {
      this.u.clear();
      this.H = null;
      this.Y = null;
      this.q = false;
      this.R = 0;
   }

   public void M() {
      boolean var1 = mz.Y;
      rq var10000 = this;
      if (!var1) {
         if (!this.J()) {
            return;
         }

         var10000 = this;
      }

      Iterator var2 = var10000.u.iterator();

      while (true) {
         if (var2.hasNext()) {
            ab var3 = (ab)var2.next();
            if (var1) {
               break;
            }

            var3.blur();
            if (!var1) {
               continue;
            }
         }

         this.u.clear();
         this.H = null;
         this.Y = null;
         this.q = false;
         this.R = 0;
         this.E.run();
         break;
      }
   }

   public void v(int var1, int var2, int var3, int var4) {
      boolean var10000 = mz.Y;
      this.M();
      boolean var5 = var10000;
      this.U = null;
      Iterator var6 = ho.D().iterator();

      while (true) {
         if (var6.hasNext()) {
            ho.g var7 = (ho.g)var6.next();
            am var8 = new am(ho.I(var7.k), () -> {
               boolean var2x = mz.Y;
               boolean var10000x = ho.m(var7);
               if (!var2x) {
                  var10000x = !var10000x;
               }

               boolean var3x = var10000x;
               ho.o(var7, var3x);
               this.X.run();
               this.E.run();
               bf.b(var3x ? bf.z.H : bf.z.t);
            });
            var8.i = null;
            var8.x = 22;
            this.u.add(var8);
            if (var5) {
               break;
            }

            if (!var5) {
               continue;
            }
         }

         this.v(var1, var2, 220, var3, var4);
         break;
      }
   }

   public void o(ho.g var1, int var2, int var3, int var4, int var5) {
      boolean var10000 = mz.Y;
      this.M();
      boolean var6 = var10000;
      this.U = var1;
      com.larpclient.module.z var7 = new com.larpclient.module.z("Widget Size", "Scale this HUD widget", var1.T(), 0.2, 4.0, 0.02);
      var7.h(var2x -> {
         var1.d(var2x);
         this.X.run();
      });
      this.u.add(new ac(var7, true));

      for (com.larpclient.module.p var9 : ho.u(var1)) {
         this.u.add(new ac(var9, true));
         if (var6) {
            break;
         }
      }

      am var10 = new am("Hide widget", () -> {
         var1.N(true);
         this.X.run();
         this.M();
      });
      am var11 = new am("Reset placement", () -> {
         var1.O();
         this.X.run();
         this.E.run();
      });
      this.u.add(var10);
      this.u.add(var11);
      this.v(var2, var3, 252, var4, var5);
      bf.b(bf.z.v);
   }

   private void v(int var1, int var2, int var3, int var4, int var5) {
      var3 = Math.max(1, Math.min(var3, (int)((var4 - 10) / 0.86F)));
      int var6 = Math.max(1, Math.min((int)((var5 - 10) / 0.86F), 46 + this.u.stream().mapToInt(var0 -> var0.x + 2).sum()));
      this.H = new ry.h(ry.d(var1, (int)Math.ceil(var3 * 0.86F), var4), ry.d(var2, (int)Math.ceil(var6 * 0.86F), var5), var3, var6);
      this.R = 0;
      this.F.r(0.0);
      this.F.L(1.0, 300);
      this.q();
   }

   private void q() {
      int var10000 = (mz.Y ? 1 : 0);
      int var2 = this.H.y() + 39 - this.R;
      boolean var1 = (var10000 != 0);

      for (ab var4 : this.u) {
         var4.bounds(this.H.x() + 10, var2, Math.max(1, this.H.width() - 20));
         ab var6 = var4;
         if (!var1) {
            if (var4 instanceof am && this.U == null) {
               var4.x = 22;
            }

            var6 = var4;
         }

         var10000 = (var6 instanceof ac ? 1 : 0);
         if (!var1) {
            if (var10000 != 0) {
               ac var5 = (ac)var4;
               var5.t(this.H.y() + 39, this.H.y() + this.H.height() - 7);
            }

            var10000 = var2 + var4.x + 2;
         }

         var2 = var10000;
         if (var1) {
            break;
         }
      }
   }

   private boolean B(double var1, double var3) {
      boolean var5;
      double var6;
      ry.h var10001;
      label34: {
         var5 = mz.Y;
         byte var10000 = (byte)(this.H.contains(var1, var3, 0) ? 1 : 0);
         if (!var5) {
            if (var10000 == 0) {
               return false;
            }

            var6 = var3;
            var10001 = this.H;
            if (var5) {
               break label34;
            }

            double var8;
            var10000 = (byte)((var8 = var3 - (this.H.y() + 39)) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1));
         }

         if (var10000 < 0) {
            return false;
         }

         var6 = var3;
         var10001 = this.H;
      }

      double var9;
      int var7 = (var9 = var6 - (var10001.y() + this.H.height() - 7)) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      return (boolean)(var5 ? (var7 != 0) : var7 < 0);
   }

   public boolean t(double var1, double var3, int var5, int var6, int var7) {
      double var21 = 0;
      int var24 = 0;
      int var25 = 0;
      boolean var8 = mz.Y;
      rq var10000 = this;
      if (!var8) {
         if (!this.J()) {
            return false;
         }

         this.q();
         var10000 = this;
      }

      int var10001;
      label183: {
         double var9 = var10000.g(var1);
         double var11 = this.y(var3);
         byte var20 = (byte)(this.H.contains(var9, var11, 0) ? 1 : 0);
         if (!var8) {
            if (var20 == 0) {
               this.M();
               return false;
            }

            var21 = var11;
            var10001 = this.H.y() + 34;
            if (var8) {
               break label183;
            }

            double var32;
            var20 = (byte)((var32 = var11 - var10001) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1));
         }

         if (var20 >= 0) {
            Iterator var13 = this.u.iterator();

            label169: {
               while (true) {
                  if (var13.hasNext()) {
                     ab var14 = (ab)var13.next();
                     if (var8) {
                        break;
                     }

                     label188: {
                        ab var22 = var14;
                        if (!var8) {
                           if (!(var14 instanceof ac)) {
                              break label188;
                           }

                           var22 = var14;
                        }

                        ac var15 = (ac)var22;
                        ac var23 = var15;
                        if (!var8) {
                           if (!var15.y()) {
                              break label188;
                           }

                           var23 = var15;
                        }

                        if (!var8) {
                           if (var23.w(var9, var11)) {
                              var15.l(var9, var11, var5);
                              this.Y = var14;
                              this.X.run();
                              return true;
                           }

                           var23 = var15;
                        }

                        var23.b();
                     }

                     if (!var8) {
                        continue;
                     }
                  }

                  var24 = (((this.B(var9, var11) ? 1 : 0) != 0) ? 1 : 0);
                  if (var8) {
                     break label169;
                  }

                  if (var24 == 0) {
                     return true;
                  }
                  break;
               }

               var24 = 0;
            }

            int var17 = var24;

            while (true) {
               if (var17 < this.u.size()) {
                  ab var18 = this.u.get(var17);
                  if (!var8) {
                     var25 = var18.p;
                     if (var8) {
                        break;
                     }

                     label140:
                     if (var18.p >= this.H.y() + 39) {
                        int var26 = var18.p;
                        if (!var8) {
                           if (var18.p + var18.x > this.H.y() + this.H.height() - 7) {
                              break label140;
                           }

                           var26 = (var18.contains(var9, var11) ? 1 : 0);
                        }

                        if (var26 != 0) {
                           var10000 = this;
                           if (!var8) {
                              if (this.U == null) {
                                 if (var8) {
                                    return (var5 != 0);
                                 }

                                 if (var5 == 1) {
                                    this.o(ho.D().get(var17), (int)var1, (int)var3, var6, var7);
                                    return true;
                                 }
                              }

                              var10000 = this;
                           }

                           Iterator var19 = var10000.u.iterator();

                           while (true) {
                              if (var19.hasNext()) {
                                 ab var16 = (ab)var19.next();
                                 if (var8) {
                                    break;
                                 }

                                 label109: {
                                    ab var29 = var16;
                                    if (!var8) {
                                       if (var16 == var18) {
                                          break label109;
                                       }

                                       var29 = var16;
                                    }

                                    var29.blur();
                                 }

                                 if (!var8) {
                                    continue;
                                 }
                              }

                              boolean var30 = var18.click(var9, var11, var5);
                              if (var8) {
                                 return var30;
                              }

                              if (var30) {
                                 this.Y = var18;
                                 this.X.run();
                              }
                              break;
                           }

                           return true;
                        }
                     }

                     var17++;
                  }

                  if (!var8) {
                     continue;
                  }
               }

               var25 = 1;
               break;
            }

            return (var25 != 0);
         }

         var21 = var9;
         var10001 = this.H.x() + this.H.width() - 24;
      }

      double var33;
      int var31 = (var33 = var21 - var10001) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
      if (!var8) {
         if (var31 >= 0) {
            bf.b(bf.z.O);
            this.M();
            if (!var8) {
               return true;
            }
         }

         var31 = var5;
      }

      if (var8) {
         return (var31 != 0);
      }

      if (var31 == 0) {
         this.q = true;
         this.l = var1 - this.H.x();
         this.j = var3 - this.H.y();
      }

      return true;
   }

   public boolean Z(double var1, double var3, int var5, int var6) {
      boolean var7 = mz.Y;
      rq var10000 = this;
      if (!var7) {
         if (!this.J()) {
            return false;
         }

         var10000 = this;
      }

      if (!var7) {
         if (var10000.q) {
            ry.h var8 = this.C();
            this.H = new ry.h(
               ry.d((int)Math.round(var1 - this.l), var8.width(), var5),
               ry.d((int)Math.round(var3 - this.j), var8.height(), var6),
               this.H.width(),
               this.H.height()
            );
            this.q();
            return true;
         }

         var10000 = this;
      }

      if (!var7) {
         if (var10000.Y == null) {
            return false;
         }

         this.Y.drag(this.g(var1), this.y(var3));
         var10000 = this;
      }

      var10000.X.run();
      return true;
   }

   public boolean B() {
      boolean var1 = mz.Y;
      boolean var10000 = this.q;
      if (!var1) {
         var10000 = this.q || this.Y != null;
      }

      boolean var2 = var10000;
      rq var3 = this;
      if (!var1) {
         this.q = false;
         if (this.Y == null) {
            return var2;
         }

         this.Y.release();
         this.Y = null;
         var3 = this;
      }

      var3.E.run();
      return var2;
   }

   public boolean I(int var1) {
      ac var9 = null;
      boolean var10000 = mz.Y;
      Iterator var3 = this.u.iterator();
      boolean var2 = var10000;

      label35: {
         while (true) {
            if (var3.hasNext()) {
               label39: {
                  ab var4 = (ab)var3.next();
                  ab var7 = var4;
                  if (!var2) {
                     var10000 = var4 instanceof ac;
                     if (var2) {
                        break;
                     }

                     if (!var10000) {
                        break label39;
                     }

                     var7 = var4;
                  }

                  ac var5 = (ac)var7;
                  var9 = var5;
                  if (var2) {
                     break label35;
                  }

                  if (var5.A()) {
                     var9 = var5;
                     break label35;
                  }
               }

               if (!var2) {
                  continue;
               }
            }

            var10000 = false;
            break;
         }

         return var10000;
      }

      boolean var6 = var9.key(var1);
      this.X.run();
      return var6;
   }

   public boolean Z(int var1) {
      boolean var10000 = mz.Y;
      Iterator var3 = this.u.iterator();
      boolean var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            label39: {
               ab var4 = (ab)var3.next();
               ab var6 = var4;
               if (!var2) {
                  var10000 = var4 instanceof ac;
                  if (var2) {
                     break;
                  }

                  if (!var10000) {
                     break label39;
                  }

                  var6 = var4;
               }

               ac var5 = (ac)var6;
               if (var2) {
                  return true;
               }

               if (var5.A()) {
                  var5.character(var1);
                  return true;
               }
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   public boolean M(double var1, double var3, double var5) {
      int var18 = 0;
      ac var19 = null;
      boolean var7 = mz.Y;
      rq var10000 = this;
      if (!var7) {
         if (!this.J()) {
            return false;
         }

         var10000 = this;
      }

      double var8 = var10000.g(var1);
      double var10 = this.y(var3);
      var10000 = this;
      if (!var7) {
         if (!this.H.contains(var8, var10, 0)) {
            return false;
         }

         var10000 = this;
      }

      Iterator var12 = var10000.u.iterator();

      label51: {
         while (true) {
            if (var12.hasNext()) {
               label55: {
                  ab var13 = (ab)var12.next();
                  ab var17 = var13;
                  if (!var7) {
                     var18 = (var13 instanceof ac ? 1 : 0);
                     if (var7) {
                        break;
                     }

                     if (var18 == 0) {
                        break label55;
                     }

                     var17 = var13;
                  }

                  ac var14 = (ac)var17;
                  var19 = var14;
                  if (var7) {
                     break label51;
                  }

                  if (var14.w(var8, var10)) {
                     var19 = var14;
                     break label51;
                  }
               }

               if (!var7) {
                  continue;
               }
            }

            var18 = this.u.stream().mapToInt(var0 -> var0.x + 2).sum();
            break;
         }

         int var15 = var18;
         this.R = Math.clamp(this.R - (int)Math.round(var5 * 22.0), 0, Math.max(0, var15 - this.H.height() + 46));
         this.q();
         return true;
      }

      var19.V(var5);
      return true;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void Q(GuiGraphicsExtractor var1, int var2, int var3) {
      java.util.List<com.larpclient.ab> var38 = null;
      ab var39 = null;
      boolean var4 = mz.Y;
      rq var10000 = this;
      if (!var4) {
         if (!this.J()) {
            return;
         }

         this.q();
         var10000 = this;
      }

      int var5 = (int)Math.floor(var10000.g(var2));
      int var6 = (int)Math.floor(this.y(var3));
      var1.pose().pushMatrix();
      var1.pose().translate(this.H.x(), this.H.y()).scale(0.86F).translate(-this.H.x(), -this.H.y());
      boolean var17 = false /* VF: Semaphore variable */;

      try {
         label333: {
            var17 = true;
            g5 var7 = g5.C(this.F.r());

            try {
               String var43;
               label272: {
                  qo.g(var1, this.H.x() - 3, this.H.y() - 3, this.H.width() + 6, this.H.height() + 6, 13.0F, 1593835520);
                  qo.g(var1, this.H.x(), this.H.y(), this.H.width(), this.H.height(), 10.0F, -183957239);
                  rq var10001 = this;
                  if (!var4) {
                     if (this.U == null) {
                        var43 = "HUD Elements";
                        break label272;
                     }

                     var10001 = this;
                  }

                  var43 = ho.I(var10001.U.k);
               }

               p3.w(var1, var43, this.H.x() + 12, ai.I(this.H.y(), 32.0, 13.0), 13.0, -1250068);
               p9.u(var1, p9.K("x"), this.H.x() + this.H.width() - 20, this.H.y() + 12, 12, -5592406);
               qo.M(var1, this.H.x() + 2, this.H.y() + 32, this.H.width() - 4, 1, 675036230);
               var1.enableScissor(this.H.x(), this.H.y() + 39, this.H.x() + this.H.width(), this.H.y() + this.H.height() - 7);
               boolean var22 = false /* VF: Semaphore variable */;

               label299: {
                  try {
                     var22 = true;
                     int var8 = 0;

                     while (true) {
                        if (var8 < this.u.size()) {
                           var38 = this.u;
                           if (var4) {
                              var22 = false;
                              break label299;
                           }

                           ab var9 = this.u.get(var8);
                           if (!var4) {
                              if (var9.p + var9.x >= this.H.y() + 39 && var9.p < this.H.y() + this.H.height() - 7) {
                                 label287: {
                                    if (this.U == null) {
                                       var39 = var9;
                                       if (var4) {
                                          break label287;
                                       }

                                       if (var9 instanceof am var10) {
                                          var10.Z = true;
                                          var10.D = ho.m(ho.D().get(var8));
                                          var10.v = var10.D;
                                       }
                                    }

                                    var39 = var9;
                                 }

                                 byte var10002 = (byte)(this.B(var5, var6) ? 1 : 0);
                                 if (!var4) {
                                    var10002 = (byte)(var10002 != 0 ? var5 : -1);
                                 }

                                 var39.render(var1, var10002, var6);
                              }

                              var8++;
                           }

                           if (!var4) {
                              continue;
                           }

                           var22 = false;
                           break;
                        }

                        var22 = false;
                        break;
                     }
                  } finally {
                     if (var22) {
                        var1.disableScissor();
                     }
                  }

                  var1.disableScissor();
                  var38 = this.u;
               }

               for (ab var28 : var38) {
                  if (var4) {
                     var17 = false;
                     return;
                  }

                  label338: {
                     ab var40 = var28;
                     if (!var4) {
                        if (!(var28 instanceof ac)) {
                           break label338;
                        }

                        var40 = var28;
                     }

                     ac var29 = (ac)var40;
                     ac var41 = var29;
                     if (!var4) {
                        if (!var29.y()) {
                           break label338;
                        }

                        var41 = var29;
                     }

                     var41.s(var1, var5, var6);
                  }

                  if (var4) {
                     break;
                  }
               }
            } catch (Throwable var25) {
               if (!var4 && var7 != null) {
                  try {
                     var7.close();
                  } catch (Throwable var23) {
                     var25.addSuppressed(var23);
                  }
               }

               throw var25;
            }

            g5 var42 = var7;
            if (!var4) {
               if (var7 == null) {
                  var17 = false;
                  break label333;
               }

               var42 = var7;
            }

            var42.close();
            var17 = false;
         }
      } finally {
         if (var17) {
            var1.pose().popMatrix();
         }
      }

      var1.pose().popMatrix();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
