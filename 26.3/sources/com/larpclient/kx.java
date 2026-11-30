package com.larpclient;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public final class kx {
   private final BooleanSupplier q;
   private final Consumer<ho.g> Q;
   private final Runnable c;
   private ho.g o;
   private ho.g h;
   private ry.q P;
   private ry.g D;
   private m1.z f;
   private m1.o k;
   private ry.h R;
   private int j = -1;
   private int a = -1;
   private long H = m1.z;
   private boolean S;
   private boolean s;
   private double B;
   private double y;
   private String N = "";
   private boolean K;
   private final rq G = new rq(() -> this.S = true, this::O);
   private final g4 i = new g4();
   private double p;
   private double b;
   private boolean n;
   private long v;
   private boolean V;
   private Predicate<ho.g> U = var0 -> false;
   private int C;
   private int E;
   private int u = -1;
   private static  String[] d;
   private static  String[] e;

   public kx() {
      this(gu::n, gu::y, () -> Minecraft.getInstance().gui.hud.getChat().addClientSystemMessage(Component.literal(a(-28866, -20235))));
      this.K = true;
      this.U = var0 -> gu.s(var0.k);
   }

   public kx(BooleanSupplier var1, Consumer<ho.g> var2, Runnable var3) {
      this.q = var1;
      this.Q = var2;
      this.c = var3;
   }

   public void H(Predicate<ho.g> var1) {
      this.V = true;
      this.U = Objects.requireNonNull(var1);
   }

   public void M(ho.g var1) {
      boolean var2 = mz.Y;
      kx var10000 = this;
      if (!var2) {
         if (this.c()) {
            this.U();
         }

         this.o = var1;
         var10000 = this;
      }

      var10000.R = null;
   }

   public int V() {
      return this.j;
   }

   public int n() {
      return this.a;
   }

   public ho.g p() {
      return this.o;
   }

   public void B() {
      this.R = null;
      this.G.M();
   }

   public boolean c() {
      return this.h != null;
   }

   public boolean V(double var1, double var3, int var5, int var6, List<ho.e> var7) {
      kx var10 = null;
      boolean var8 = mz.Y;
      boolean var10000 = this.c();
      if (!var8) {
         label72:
         if (!var10000) {
            var10 = this;
            label78:
            if (!var8) {
               if (this.R != null) {
                  var10 = this;
                  if (var8) {
                     break label78;
                  }

                  if (this.R.contains(var1, var3, 0)) {
                     break label72;
                  }
               }

               var10 = this;
            }

            label89: {
               if (!var8) {
                  if (!var10.K) {
                     break label89;
                  }

                  var10 = this;
               }

               if (!var8) {
                  if (!var10.G.J()) {
                     break label89;
                  }

                  var10 = this;
               }

               var10000 = var10.G.C().contains(var1, var3, 0);
               if (var8) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }
            }

            List var9 = var7.stream().filter(var1x -> {
               boolean var2 = mz.Y;
               boolean var10000x = this.V;
               if (!var2) {
                  if (!this.V) {
                     var10000x = var1x.element().A();
                     if (var2) {
                        return var10000x;
                     }

                     if (var10000x) {
                        return false;
                     }
                  }

                  var10000x = true;
               }

               return var10000x;
            }).toList();
            var10000 = var9.stream().anyMatch(var4 -> var4.bounds().contains(var1, var3, 0));
            if (!var8) {
               if (var10000) {
                  return true;
               }

               var10000 = this.K;
            }

            if (!var8) {
               if (!var10000) {
                  return false;
               }

               var10000 = ho.w().stream().filter(var1x -> {
                  boolean var2 = mz.Y;
                  boolean var10000x = this.U.test(var1x);
                  if (!var2) {
                     if (var10000x) {
                        return false;
                     }

                     var10000x = ho.W(var1x);
                  }

                  return var2 ? var10000x : !var10000x;
               }).anyMatch(var7x -> ho.g(var9, var7x).map(var6x -> ry.L(var6x, var5, var6).contains(var1, var3, 0)).orElse(false));
            }

            if (var8) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean r(double var1, double var3, int var5, int var6, int var7, List<ho.e> var8, boolean var9) {
      com.larpclient.ho.g var31 = null;
      kx var18 = null;
      kx var23 = null;
      kx var28 = null;
      kx var29 = null;
      boolean var10 = mz.Y;
      int var10000 = (this.c() ? 1 : 0);
      if (!var10) {
         if (var10000 != 0) {
            return true;
         }

         var10000 = (var9 ? 1 : 0);
      }

      label230: {
         if (!var10) {
            if (var10000 != 0) {
               this.R = null;
               return false;
            }

            var18 = this;
            if (var10) {
               break label230;
            }

            var10000 = (this.K ? 1 : 0);
         }

         if (var10000 != 0) {
            var18 = this;
            if (var10) {
               break label230;
            }

            if (this.G.t(var1, var3, var5, var6, var7)) {
               return true;
            }
         }

         var18 = this;
      }

      label214: {
         label213:
         if (!var10) {
            if (var18.R != null) {
               var18 = this;
               if (var10) {
                  break label213;
               }

               if (this.R.contains(var1, var3, 0)) {
                  var10000 = var5;
                  if (var10) {
                     break label214;
                  }

                  if (var5 == 0) {
                     int var11 = (int)(var3 - this.R.y()) / 20;
                     this.R = null;
                     var10000 = var11;
                     if (!var10) {
                        switch (var11) {
                           case 0:
                              this.o.N(true);
                              this.S = true;
                              this.O();
                              this.o = null;
                              if (!var10) {
                                 break;
                              }
                           case 1:
                              this.O();
                              this.Q.accept(this.o);
                              if (!var10) {
                                 break;
                              }
                           case 2:
                              this.o.O();
                              this.S = true;
                              this.O();
                              if (!var10) {
                                 break;
                              }
                           case 3:
                              this.O();
                        }

                        var10000 = 1;
                     }

                     return (var10000 != 0);
                  }
               }
            }

            var18 = this;
         }

         var18.R = null;
         var10000 = var5;
      }

      label233: {
         if (!var10) {
            if (var10000 == 0) {
               break label233;
            }

            var10000 = var5;
         }

         if (var10) {
            return (var10000 != 0);
         }

         if (var10000 != 1) {
            return false;
         }
      }

      Optional var12;
      List var16;
      label190: {
         label189: {
            var16 = var8.stream().filter(var1x -> {
               boolean var2 = mz.Y;
               boolean var10000x = this.V;
               if (!var2) {
                  if (!this.V) {
                     var10000x = var1x.element().A();
                     if (var2) {
                        return var10000x;
                     }

                     if (var10000x) {
                        return false;
                     }
                  }

                  var10000x = true;
               }

               return var10000x;
            }).toList();
            var12 = ho.g(var16, this.o);
            var10000 = (this.K ? 1 : 0);
            if (!var10) {
               if (!this.K) {
                  break label189;
               }

               var10000 = var5;
            }

            if (var10000 == 0) {
               var22 = ho.w()
                  .stream()
                  .filter(var1x -> {
                     boolean var2 = mz.Y;
                     boolean var10000x = this.U.test(var1x);
                     if (!var2) {
                        if (var10000x) {
                           return false;
                        }

                        var10000x = ho.W(var1x);
                     }

                     return var2 ? var10000x : !var10000x;
                  })
                  .filter(var7x -> ho.g(var16, var7x).map(var6x -> ry.L(var6x, var6, var7).contains(var1, var3, 0)).orElse(false))
                  .reduce((var0, var1x) -> var1x)
                  .orElse(null);
               break label190;
            }
         }

         var22 = null;
      }

      label181: {
         ho.g var13 = var22;
         if (!var10) {
            if (var13 == null) {
               break label181;
            }

            this.o = var13;
         }

         var12 = ho.g(var16, this.o);
      }

      label175: {
         if (var5 == 0) {
            var23 = this;
            if (var10) {
               break label175;
            }

            if (this.o != null) {
               var23 = this;
               if (var10) {
                  break label175;
               }

               if (!this.U.test(this.o)) {
                  var23 = this;
                  if (var10) {
                     break label175;
                  }

                  if (!ho.W(this.o)) {
                     var23 = var12;
                     if (var10) {
                        break label175;
                     }

                     if (var12.isPresent()) {
                        var23 = (ry.h)var12.get();
                        if (var10) {
                           break label175;
                        }

                        if (ry.L((ry.h)var23, var6, var7).contains(var1, var3, 0)) {
                           this.a(this.o);
                           this.C = this.o.Q(var6);
                           this.E = this.o.s(var7);
                           ry.h var14 = (ry.h)var12.get();
                           this.D = new ry.g(var14, var1, var3, this.o.L());
                           this.B = (var14.x() - this.o.Q(var6)) / this.o.L();
                           this.y = (var14.y() - this.o.s(var7)) / this.o.L();
                           return true;
                        }
                     }
                  }
               }
            }
         }

         var23 = ry.U(var16, var0 -> true, ho.e::bounds, var1, var3);
      }

      ho.e var17 = (ho.e)var23;
      if (!var10) {
         if (var17 == null) {
            this.o = null;
            boolean var30 = this.K;
            if (!var10) {
               if (this.K) {
                  if (var10) {
                     return (var5 != 0);
                  }

                  if (var5 == 1) {
                     this.G.v((int)var1, (int)var3, var6, var7);
                     return true;
                  }
               }

               var30 = false;
            }

            return var30;
         }

         this.o = var17.element();
      }

      String var24 = a(-28867, 32661);
      String var10001 = a(-28865, -8174);
      Object[] var10002 = new Object[2];
      Object[] var10003 = var10002;
      byte var10004 = 0;
      String var10005 = this.o.k;
      if (!var10) {
         var10002[0] = this.o.k;
         var10003 = var10002;
         var10004 = 1;
         var10005 = this.V ? a(-28868, -2636) : a(-28870, 743);
      }

      label234: {
         label235: {
            var10003[var10004] = var10005;
            gw.a(var24, var10001, var10002);
            var10000 = var5;
            if (!var10) {
               if (var5 == 1) {
                  kx var26 = this;
                  if (!var10) {
                     if (this.K) {
                        this.G.o(this.o, (int)var1, (int)var3, var6, var7);
                        return true;
                     }

                     var26 = this;
                  }

                  byte var27 = (byte)(var26.N.isEmpty() ? 1 : 0);
                  if (!var10) {
                     var27 = (byte)(var27 != 0 ? 60 : 80);
                  }

                  byte var15 = var27;
                  this.R = new ry.h(ry.d((int)var1, 142, var6), ry.d((int)var3, var15, var7), Math.min(142, var6), Math.min(var15, var7));
                  if (!var10) {
                     return true;
                  }
               }

               var28 = this;
               if (var10) {
                  break label235;
               }

               var10000 = (this.U.test(this.o) ? 1 : 0);
            }

            if (var10000 != 0) {
               return true;
            }

            var29 = this;
            var31 = this.o;
            if (var10) {
               break label234;
            }

            this.a(this.o);
            var28 = this;
         }

         if (ho.W(var28.o)) {
            this.o.S(var17.bounds().x(), var17.bounds().y(), var6, var7);
            this.o.H(null);
            ho.E(this.o);
            gw.a(a(-28867, 32661), a(-28894, 27868), this.o.k, ho.M(this.o.k));
         }

         this.C = this.o.Q(var6);
         var29 = this;
         var31 = this.o;
      }

      var29.E = var31.s(var7);
      this.P = new ry.q(var1 - this.o.Q(var6), var3 - this.o.s(var7));
      this.i.c(this.o.Q(var6), this.o.s(var7));
      this.p = var1;
      this.b = var3;
      this.n = false;
      this.v = System.nanoTime();
      return true;
   }

   private void a(ho.g var1) {
      this.h = var1;
      this.u = -1;
      this.f = m1.c.get(var1.k);
      this.k = m1.D.get(var1.k);
   }

   public boolean J(double var1, double var3, int var5, int var6, int var7, boolean var8) {
      return this.E(var1, var3, var5, var6, var7, var8, false);
   }

   public boolean E(double var1, double var3, int var5, int var6, int var7, boolean var8, boolean var9) {
      com.larpclient.ho.g var18 = null;
      kx var10000 = null;
      kx var21 = null;
      boolean var10;
      int var16;
      label177: {
         var10 = mz.Y;
         var10000 = this;
         label176:
         if (!var10) {
            if (this.K) {
               var16 = var5;
               if (var10) {
                  break label177;
               }

               if (var5 == 0) {
                  var10000 = this;
                  if (var10) {
                     break label176;
                  }

                  if (this.G.Z(var1, var3, var6, var7)) {
                     return true;
                  }
               }
            }

            var10000 = this;
         }

         var16 = (((var10000.c() ? 1 : 0) != 0) ? 1 : 0);
      }

      if (!var10) {
         if (var16 != 0) {
            if (var10) {
               return (var5 != 0);
            }

            if (var5 == 0) {
               kx var17 = this;
               if (!var10) {
                  if (this.D != null) {
                     double var23;
                     label152: {
                        var18 = this.h;
                        kx var10001 = this;
                        if (!var10) {
                           if (this.K) {
                              var23 = g4.S(this.D, var1, var3);
                              break label152;
                           }

                           var10001 = this;
                        }

                        var23 = var10001.D.scale(var1, var3);
                     }

                     var18.d(var23);
                     this.h
                        .S((int)Math.round(this.D.bounds().x() - this.B * this.h.L()), (int)Math.round(this.D.bounds().y() - this.y * this.h.L()), var6, var7);
                     if (!var10) {
                        return true;
                     }
                  }

                  var17 = this;
               }

               if (!var10) {
                  if (var17.K) {
                     this.p = var1;
                     this.b = var3;
                     this.n = var8;
                     return true;
                  }

                  var17 = this;
               }

               ry.c var11;
               int var12;
               int var13;
               label141: {
                  var11 = var17.P.move(var1, var3, this.h.C(var6, var7), var6, var7, m1.H.snapping(), m1.H.grid(), var8, this.j, this.a);
                  var12 = var11.x();
                  var13 = var11.y();
                  kx var19 = this;
                  if (!var10) {
                     label114:
                     if (this.V) {
                        var16 = (var9 ? 1 : 0);
                        if (!var10) {
                           if (var9 == false) {
                              break label114;
                           }

                           var16 = var12 - this.C;
                        }

                        label183: {
                           label184: {
                              label185: {
                                 int var14 = var16;
                                 int var15 = var13 - this.E;
                                 var21 = this;
                                 if (!var10) {
                                    if (this.u < 0) {
                                       var16 = Math.abs(var14);
                                       if (var10) {
                                          break label185;
                                       }

                                       if (Math.max(var16, Math.abs(var15)) >= 3) {
                                          int var24 = var14;
                                          if (!var10) {
                                             var24 = Math.abs(var14) >= Math.abs(var15) ? 0 : 1;
                                          }

                                          this.u = var24;
                                       }
                                    }

                                    var21 = this;
                                 }

                                 if (var10) {
                                    break label184;
                                 }

                                 var16 = var21.u;
                              }

                              if (var16 == 0) {
                                 var13 = this.E;
                                 if (!var10) {
                                    break label183;
                                 }
                              }

                              var21 = this;
                           }

                           if (!var10) {
                              if (var21.u != 1) {
                                 break label183;
                              }

                              var21 = this;
                           }

                           var12 = var21.C;
                        }

                        if (!var10) {
                           break label141;
                        }
                     }

                     var19 = this;
                  }

                  var19.u = -1;
               }

               int var25;
               label106: {
                  label186: {
                     this.h.S(var12, var13, var6, var7);
                     var25 = (var9 ? 1 : 0);
                     if (!var10) {
                        if (var9 == false) {
                           break label186;
                        }

                        var25 = this.u;
                     }

                     if (var10) {
                        break label106;
                     }

                     if (var25 == 1) {
                        var25 = -1;
                        break label106;
                     }
                  }

                  var25 = var11.guideX();
               }

               label95: {
                  label187: {
                     this.j = var25;
                     var25 = (var9 ? 1 : 0);
                     if (!var10) {
                        if (var9 == false) {
                           break label187;
                        }

                        var25 = this.u;
                     }

                     if (var10) {
                        break label95;
                     }

                     if (var25 == 0) {
                        var25 = -1;
                        break label95;
                     }
                  }

                  var25 = var11.guideY();
               }

               this.a = var25;
               this.S(var6, var7, var8);
               return true;
            }
         }

         var16 = 0;
      }

      return (var16 != 0);
   }

   private void S(int var1, int var2, boolean var3) {
      boolean var6 = false;
      boolean var4 = mz.Y;
      kx var10000 = this;
      if (!var4) {
         if (this.h == null) {
            return;
         }

         var10000 = this;
      }

      if (!var4) {
         if (ho.M(var10000.h.k) == null) {
            return;
         }

         var10000 = this;
      }

      label40: {
         label39:
         if (var10000.D == null) {
            var6 = var3;
            if (!var4) {
               if (var3) {
                  break label39;
               }

               var6 = ho.n(this.h, var1, var2);
            }

            if (var4) {
               break label40;
            }

            if (var6) {
               var6 = true;
               break label40;
            }
         }

         var6 = false;
      }

      boolean var5 = var6;
      ho.E(var5 ? this.h : null);
      if (var5) {
         this.j = this.a = -1;
      }
   }

   public boolean a(int var1) {
      kx var10000 = null;
      boolean var2;
      int var3;
      label46: {
         var2 = mz.Y;
         var10000 = this;
         label45:
         if (!var2) {
            if (this.K) {
               var3 = var1;
               if (var2) {
                  break label46;
               }

               if (var1 == 0) {
                  var10000 = this;
                  if (var2) {
                     break label45;
                  }

                  if (this.G.B()) {
                     return true;
                  }
               }
            }

            var10000 = this;
         }

         var3 = (((var10000.c() ? 1 : 0) != 0) ? 1 : 0);
      }

      if (!var2) {
         label31:
         if (var3 != 0) {
            var3 = var1;
            if (!var2) {
               if (var1 != 0) {
                  break label31;
               }

               this.U();
               var3 = 1;
            }

            return (var3 != 0);
         }

         var3 = 0;
      }

      return (var3 != 0);
   }

   private void U() {
      boolean var1;
      ho.g var3;
      label50: {
         var1 = mz.Y;
         kx var10000 = this;
         if (!var1) {
            if (this.h != null) {
               var3 = ho.B();
               if (var1) {
                  break label50;
               }

               if (var3 == this.h) {
                  String var2 = ho.M(this.h.k);
                  this.h.H(var2);
                  gw.C(a(-28867, 32661), a(-28890, -25442), this.h.k, var2);
               }
            }

            ho.E(null);
            if (var1) {
               return;
            }

            var10000 = this;
         }

         var3 = var10000.h;
      }

      if (var3 != null) {
         boolean var10001;
         boolean var10002;
         var10001 = this.S;
         var10002 = Objects.equals(this.f, m1.c.get(this.h.k));
         label37:
         if (!var1) {
            if (var10002) {
               var10002 = Objects.equals(this.k, m1.D.get(this.h.k));
               if (var1) {
                  break label37;
               }

               if (var10002) {
                  var10002 = false;
                  break label37;
               }
            }

            var10002 = true;
         }

         this.S = var10001 | var10002;
         gw.a(a(-28867, 32661), a(-28893, -4909), this.D == null ? a(-28892, 30660) : a(-28888, -14413), this.h.k);
      }

      this.h = null;
      this.P = null;
      this.D = null;
      this.f = null;
      this.k = null;
      this.j = this.a = -1;
      this.O();
   }

   private void O() {
      boolean var1 = mz.Y;
      kx var10000 = this;
      if (!var1) {
         if (!this.S) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.q.getAsBoolean()) {
            this.S = false;
            this.N = "";
            gw.a(a(-28877, 16087), a(-28887, -27166), this.V ? a(-28869, -26976) : a(-28882, -24545));
            if (!var1) {
               return;
            }
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.N.isEmpty()) {
            this.c.run();
         }

         var10000 = this;
      }

      var10000.N = a(-28896, -22146);
      gw.b(a(-28867, 32661), a(-28872, -16482));
   }

   public void M(boolean var1, boolean var2) {
      kx var4 = null;
      boolean var3 = mz.Y;
      long var5;
      int var10000 = (var5 = this.H - m1.z) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      if (!var3) {
         if (var10000 != 0) {
            this.G.k();
            this.h = null;
            this.P = null;
            this.D = null;
            this.S = false;
            this.N = "";
            ho.E(null);
            this.j = this.a = -1;
            this.o = null;
            this.R = null;
            this.H = m1.z;
            gw.a(a(-28867, 32661), a(-28885, 18002));
         }

         var10000 = (var1 ? 1 : 0);
      }

      label39: {
         label44: {
            label37:
            if (!var3) {
               if (var10000 != 0) {
                  var10000 = (var2 ? 1 : 0);
                  if (var3) {
                     break label37;
                  }

                  if (var2) {
                     break label39;
                  }
               }

               var4 = this;
               if (var3) {
                  break label44;
               }

               var10000 = (this.s ? 1 : 0);
            }

            if ((var10000 == 0)) {
               this.E();
            }

            var4 = this;
         }

         var4.s = true;
         if (!var3) {
            return;
         }
      }

      this.s = false;
   }

   public void E() {
      this.G.M();
      this.U();
      this.o = null;
      this.R = null;
   }

   public boolean T(int var1) {
      boolean var2 = mz.Y;
      kx var10000 = this;
      if (!var2) {
         if (!this.K) {
            return false;
         }

         var10000 = this;
      }

      boolean var3 = var10000.G.I(var1);
      return var2 ? var3 : var3;
   }

   public boolean I(int var1) {
      boolean var2 = mz.Y;
      kx var10000 = this;
      if (!var2) {
         if (!this.K) {
            return false;
         }

         var10000 = this;
      }

      boolean var3 = var10000.G.Z(var1);
      return var2 ? var3 : var3;
   }

   public boolean C(double var1, double var3, double var5, boolean var7) {
      boolean var8 = mz.Y;
      boolean var10000 = this.K;
      if (!var8) {
         if (!this.K) {
            return false;
         }

         var10000 = var7;
      }

      if (!var8) {
         if (var10000) {
            return false;
         }

         var10000 = this.G.M(var1, var3, var5);
      }

      return var8 ? var10000 : var10000;
   }

   static void P(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var9 = var1 / 2;
      int var10 = var2 / 2;
      int var11 = var4 * var5;
      boolean var8 = mz.Y;
      int var12 = ry.O(var1, var4);

      while (true) {
         if (var12 < var1) {
            if (var8) {
               break;
            }

            int var10000 = var12;
            if (!var8) {
               if (var12 != var9) {
                  int var10005 = var12 - var9;
                  if (!var8) {
                     var10005 = var10005 % var11 == 0 ? var7 : var6;
                  }

                  qo.M(var0, var12, 0, 1, var2, var10005);
               }

               var10000 = var12 + var4;
            }

            var12 = var10000;
            if (!var8) {
               continue;
            }
         }

         var12 = ry.O(var2, var4);
         break;
      }

      while (var12 < var3) {
         int var13 = var12;
         if (!var8) {
            if (var12 != var10) {
               int var14 = var12 - var10;
               if (!var8) {
                  var14 = var14 % var11 == 0 ? var7 : var6;
               }

               qo.M(var0, 0, var12, var1, 1, var14);
            }

            var13 = var12 + var4;
         }

         var12 = var13;
         if (var8) {
            break;
         }
      }
   }

   static void p(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      int var6 = var1 / 2;
      boolean var5 = mz.Y;
      int var7 = var2 / 2;
      int var8 = gb.n(mk.W, 0.9);
      int var9 = 1224736767;
      int var10005 = var3;
      if (!var5) {
         var10005 = var3 == var6 ? var8 : var9;
      }

      qo.M(var0, var6, 0, 1, var2, var10005);
      var10005 = var4;
      if (!var5) {
         var10005 = var4 == var7 ? var8 : var9;
      }

      int var10000;
      qo.M(var0, 0, var7, var1, 1, var10005);
      var10000 = var3;
      label42:
      if (!var5) {
         if (var3 >= 0) {
            var10000 = var3;
            if (var5) {
               break label42;
            }

            if (var3 != var6) {
               qo.M(var0, Math.min(var1 - 1, var3), 0, 1, var2, var8);
            }
         }

         var10000 = var4;
      }

      if (!var5) {
         if (var10000 < 0) {
            return;
         }

         var10000 = var4;
      }

      if (var10000 != var7) {
         qo.M(var0, 0, Math.min(var2 - 1, var4), var1, 1, var8);
      }
   }

   public void P(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, boolean var6) {
      kx var23 = null;
      boolean var7;
      label163: {
         var7 = mz.Y;
         kx var10000 = this;
         if (!var7) {
            if (!this.K) {
               break label163;
            }

            var10000 = this;
         }

         if (!var7) {
            if (var10000.h == null) {
               break label163;
            }

            var10000 = this;
         }

         if (var10000.P != null) {
            long var8 = System.nanoTime();
            ry.c var10 = this.P.move(this.p, this.b, this.h.C(var4, var5), var4, var5, m1.H.snapping(), m1.H.grid(), this.n, this.j, this.a);
            ry.c var11 = this.i.t(var10.x(), var10.y(), Minecraft.getInstance().hasShiftDown(), (var8 - this.v) / 1.0E9);
            this.v = var8;
            this.h.S(var11.x(), var11.y(), var4, var5);
            this.j = var10.guideX();
            this.a = var10.guideY();
            this.S(var4, var5, this.n);
         }
      }

      Optional var9;
      List var13;
      int var20;
      label149: {
         var13 = ho.I();
         var9 = ho.g(var13, this.o);
         if (this.o != null) {
            var20 = (byte)(var9.isEmpty() ? 1 : 0);
            if (var7) {
               break label149;
            }

            if (var20 != 0) {
               var20 = (byte)(this.c() ? 1 : 0);
               if (var7) {
                  break label149;
               }

               if (var20 == 0) {
                  this.o = null;
                  this.R = null;
               }
            }
         }

         var20 = (byte)(var6 ? 1 : 0);
      }

      label139: {
         ho.e var14 = var20 != 0 ? null : ry.U(var13, var0 -> true, ho.e::bounds, var2, var3);
         ho.e var21 = var14;
         if (!var7) {
            if (var14 == null) {
               break label139;
            }

            var21 = var14;
         }

         if (var21.element() != this.o) {
            q(var1, var14.bounds(), 1620481696);
         }
      }

      label164: {
         boolean var22 = var9.isPresent();
         if (!var7) {
            label130: {
               if (var22) {
                  ry.h var15 = (ry.h)var9.get();
                  q(var1, var15, gb.n(mk.W, 0.8));
                  var23 = this;
                  if (var7) {
                     break label130;
                  }

                  if (!this.U.test(this.o)) {
                     var23 = this;
                     if (var7) {
                        break label130;
                     }

                     if (!ho.W(this.o)) {
                        ry.h var12 = ry.L(var15, var4, var5);
                        qo.g(var1, var12.x(), var12.y(), var12.width(), var12.height(), 2.0F, mk.W);
                     }
                  }
               }

               var23 = this;
            }

            if (var7) {
               break label164;
            }

            var22 = var23.c();
         }

         if (var22) {
            if (this.K) {
               P(var1, var4, var5, var5 - 14, 20, 4, 268435455, 587202559);
            }

            p(var1, var4, var5, this.j, this.a);
         }

         var23 = this;
      }

      if (!var7) {
         label101:
         if (var23.K) {
            for (ho.g var18 : ho.w()) {
               if (var7) {
                  break label101;
               }

               label111: {
                  boolean var24 = this.U.test(var18);
                  if (!var7) {
                     if (var24) {
                        break label111;
                     }

                     var24 = ho.W(var18);
                  }

                  if (!var24) {
                     ho.g(var13, var18).ifPresent(var5x -> {
                        ry.h var6x = ry.L(var5x, var4, var5);
                        qo.g(var1, var6x.x(), var6x.y(), var6x.width(), var6x.height(), 2.0F, gb.n(mk.W, var6x.contains(var2, var3, 0) ? 0.6 : 0.35));
                        qo.M(var1, var6x.x() + 2, var6x.y() + var6x.height() - 2, var6x.width() - 4, 1, -1073741825);
                        qo.M(var1, var6x.x() + var6x.width() - 2, var6x.y() + 2, 1, var6x.height() - 4, -1073741825);
                     });
                  }
               }

               if (var7) {
                  break;
               }
            }

            this.G.Q(var1, var2, var3);
         }

         var23 = this;
      }

      if (var23.R != null) {
         qo.g(var1, this.R.x(), this.R.y(), this.R.width(), this.R.height(), 6.0F, -267645934);
         String[] var17 = new String[]{a(-28886, 29427), a(-28895, 4627), a(-28881, 12823), a(-28871, -31682)};
         int var19 = 0;

         while (var19 < this.R.height() / 20) {
            label169: {
               var20 = (byte)(var6 ? 1 : 0);
               if (!var7) {
                  if (var6 != false) {
                     break label169;
                  }

                  var20 = (byte)(this.R.contains(var2, var3, 0) ? 1 : 0);
               }

               if (!var7) {
                  if (var20 == 0) {
                     break label169;
                  }

                  var20 = (var3 - this.R.y()) / 20;
               }

               if (var20 == var19) {
                  qo.g(var1, this.R.x() + 2, this.R.y() + var19 * 20, this.R.width() - 4, 20.0F, 4.0F, 905969663);
               }
            }

            p9.u(
               var1,
               p9.K(new String[]{a(-28883, 29078), a(-28889, -6278), a(-28884, 5823), a(-28891, 17084)}[var19]),
               this.R.x() + 7,
               this.R.y() + var19 * 20 + 4,
               12,
               mk.W
            );
            p3.w(var1, var17[var19], this.R.x() + 25, ai.I(this.R.y() + var19 * 20, 20.0, 11.0), 11.0, -1);
            var19++;
            if (var7) {
               break;
            }
         }
      }
   }

   private static void q(GuiGraphicsExtractor var0, ry.h var1, int var2) {
      qo.q(var0, var1.x() - 1, var1.y() - 1, var1.width() + 2, var1.height() + 2, var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
