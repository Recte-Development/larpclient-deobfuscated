package com.larpclient;

import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;

public final class pp extends pz {
   final gn aE = gn.l;
   final kn al = q8.R();
   final mg D = new mg(this);
   private final qs t = new qs(this);
   String aU = "";
   String aD = "";
   String aN = "";
   boolean at;
   boolean b;
   private boolean z;
   private boolean a1;
   private String av = "";
   private String a7 = "";
   private Runnable ao;
   private Runnable ad;
   private String aV = "";
   private String aQ = b(-3934, -21337);
   private String aZ = "";
   private String aB = b(-3949, 28804);
   private boolean aR;
   private final List<am> i = new ArrayList<>();
   private final List<am> a3 = new ArrayList<>();
   private final Map<am, List<am>> aJ = new LinkedHashMap<>();
   private a_ C;
   private a_ ae;
   private a_ u;
   private int aS;
   private int Z;
   private int aC = 62;
   private final sk aK = new sk(0.0);
   private final qy<JsonObject> n = new qy<>(var1x -> this.I().execute(var1x), this::d);
   private static  String[] cb;
   private static  String[] db;

   pp(ga var1) {
      super(b(-3948, -23981));
      this.x = var1;
   }

   private boolean d() {
      boolean var1 = mz.Y;
      pp var10000 = this;
      if (!var1) {
         if (this.I().gui.screen() != this.x.screen()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.x.embeds(this);
      return var1 ? var2 : var2;
   }

   List<Module> f() {
      return q8.t();
   }

   Minecraft I() {
      return this.x.client();
   }

   void J(ab var1) {
      this.s.add(var1);
   }

   @Override
   protected void text(String var1) {
      super.text(var1);
   }

   am r(String var1, Runnable var2) {
      return this.F(var1, () -> {
         boolean var2x = mz.Y;
         pp var10000 = this;
         if (!var2x) {
            if (this.at) {
               return;
            }

            var10000 = this;
         }

         var10000.t(var2);
      });
   }

   @Override
   protected am option(String var1, String var2, Runnable var3) {
      return super.option(var1, var2, () -> {
         boolean var2x = mz.Y;
         pp var10000 = this;
         if (!var2x) {
            if (this.at) {
               return;
            }

            var10000 = this;
         }

         var10000.t(var3);
      });
   }

   am z(String var1, Runnable var2) {
      return this.y(var1, () -> {
         boolean var2x = mz.Y;
         pp var10000 = this;
         if (!var2x) {
            if (this.at) {
               return;
            }

            var10000 = this;
         }

         var10000.t(var2);
      });
   }

   void b(String var1, String var2) {
      this.c = var1;
      this.R = var2;
   }

   a_ A(String var1, String var2, int var3, Consumer<String> var4) {
      a_ var5 = new a_(var1, var4, var3);
      var5.h = var2;
      this.A(var5);
      return var5;
   }

   void t(String var1, String var2, boolean var3, Runnable var4) {
      am var5 = new am(var1, () -> {
         boolean var2x = mz.Y;
         pp var10000 = this;
         if (!var2x) {
            if (this.at) {
               return;
            }

            this.aD = "";
            this.I();
            var10000 = this;
         }

         var10000.t(var4);
      });
      var5.Z = true;
      var5.z = true;
      var5.e = var2;
      var5.D = var2.equals(b(-3937, -5307));
      this.i.add(var5);
      this.s.add(var5);
   }

   void g(String var1, Runnable var2) {
      boolean var3 = mz.Y;
      Object var10000 = this;
      if (!var3) {
         if (this.i.isEmpty()) {
            return;
         }

         var10000 = this.i.getLast();
      }

      am var4;
      am var5;
      boolean var10001;
      var4 = (am)var10000;
      var5 = new am(var1, () -> {
         boolean var2x = mz.Y;
         pp var10000x = this;
         if (!var2x) {
            if (this.at) {
               return;
            }

            var10000x = this;
         }

         var10000x.t(var2);
      });
      var10001 = var1.equals(b(-3964, -10341));
      label25:
      if (!var3) {
         if (!var10001) {
            var10001 = var1.equals(b(-3923, 21936));
            if (var3) {
               break label25;
            }

            if (!var10001) {
               var10001 = false;
               break label25;
            }
         }

         var10001 = true;
      }

      var5.m = var10001;
      var5.c = var1.equals(b(-3965, 7368));
      var5.R = true;
      this.aJ.computeIfAbsent(var4, var0 -> new ArrayList<>()).add(var5);
      this.s.add(var5);
   }

   private void a(String var1, Runnable var2) {
      am var3 = new am(var1, () -> {
         boolean var2x = mz.Y;
         pp var10000 = this;
         if (!var2x) {
            if (this.at) {
               return;
            }

            var10000 = this;
         }

         var10000.t(var2);
      });
      var3.Z = true;
      this.a3.add(var3);
      this.s.add(var3);
   }

   private void t(Runnable var1) {
      try {
         var1.run();
      } catch (IllegalArgumentException var3) {
         this.aU = var3.getMessage();
         gw.b(b(-3951, 26943), b(-3907, 3561), this.aU);
         this.build();
      } catch (RuntimeException var4) {
         this.aU = b(-3960, 20028);
         gw.F(b(-3927, 6786), b(-3945, -8964), var4);
         this.build();
      }
   }

   @Override
   protected void build() {
      java.lang.String var22 = null;
      com.larpclient.pp var8 = null;
      com.larpclient.pp var13 = null;
      com.larpclient.pp var14 = null;
      com.larpclient.pp var25 = null;
      boolean var1;
      boolean var10001;
      int var10000 = (mz.Y ? 1 : 0);
      this.A();
      this.i.clear();
      this.a3.clear();
      this.aJ.clear();
      var1 = (boolean)(var10000 != 0);
      this.ae = this.u = null;
      var10001 = this.z;
      label343:
      if (!var1) {
         if (!this.z) {
            var10001 = this.b;
            if (var1) {
               break label343;
            }

            label339:
            if (!this.b) {
               pp var19 = this;
               if (!var1) {
                  if (this.D.W != null) {
                     break label339;
                  }

                  var19 = this;
               }

               if (!var1) {
                  if (var19.ao != null) {
                     break label339;
                  }

                  var19 = this;
               }

               var10001 = var19.av.isEmpty();
               if (var1) {
                  break label343;
               }

               if (var10001) {
                  var10001 = this.U$Z();
                  if (var1) {
                     break label343;
                  }

                  if (!var10001) {
                     var10001 = (0 != 0);
                     break label343;
                  }
               }
            }
         }

         var10001 = (1 != 0);
      }

      this.y = (boolean)var10001;
      String var20 = b(-3946, 32072);
      boolean var10002 = this.a1;
      if (!var1) {
         var10002 = !this.a1;
      }

      label316: {
         this.X(var20, var10002, () -> this.G(b(-3905, 5892)));
         this.X(b(-3953, -27832), this.a1, () -> this.G(b(-3857, -1968)));
         this.C = new a_(this.a1 ? b(-3917, -28075) : b(-3943, 17617), var1x -> {
            boolean var2x = mz.Y;
            pp var10000x = this;
            if (!var2x) {
               if (this.a1) {
                  this.t.M = var1x;
                  this.t.V = System.currentTimeMillis() + 180L;
                  if (!var2x) {
                     return;
                  }
               }

               this.aN = var1x;
               var10000x = this;
            }

            var10000x.s();
         }, 80);
         pp var21 = this;
         if (!var1) {
            if (this.a1) {
               var22 = this.t.M;
               break label316;
            }

            var21 = this;
         }

         var22 = var21.aN;
      }

      label347: {
         this.C.h = var22;
         if (!var1) {
            this.s.add(this.C);
            if (!this.a1) {
               label305: {
                  label349: {
                     var8 = this;
                     label303:
                     if (!var1) {
                        this.a(b(-3916, 32613), () -> this.U(b(-3912, 9258), ""));
                        this.a(b(-3947, -2914), () -> {
                           boolean var10000x = mz.Y;
                           this.b = true;
                           boolean var1x = var10000x;
                           pp var2x = this;
                           if (!var1x) {
                              this.N = 0;
                              this.build();
                              if (this.u == null) {
                                 return;
                              }

                              var2x = this;
                           }

                           var2x.m(this.u);
                        });
                        if (this.d != null) {
                           var8 = this;
                           if (var1) {
                              break label303;
                           }

                           if (!this.d.columns()) {
                              this.a(b(-3966, 11599), () -> {
                                 this.z = true;
                                 this.N = 0;
                                 this.build();
                              });
                              if (!var1) {
                                 break label349;
                              }
                           }
                        }

                        this.a(b(-3921, -24852), () -> this.D.K(false));
                        var8 = this;
                     }

                     if (var1) {
                        break label305;
                     }

                     if (var8.aE.C()) {
                        this.a(this.D.X ? b(-3930, -1980) : b(-3935, 17814), this::B);
                     }
                  }

                  var8 = this;
               }

               if (!var1) {
                  if (!var8.aD.isEmpty()) {
                     this.a(b(-3942, -25402), () -> {
                        this.I().keyboardHandler.setClipboard(this.aD);
                        this.aU = b(-3925, -11009);
                     });
                  }

                  var8 = this;
               }

               var8.a(b(-3911, 5929), this.D::q);
               if (!var1) {
                  break label347;
               }
            }

            this.a(b(-3961, 393), this.t::Y);
            this.a(b(-3919, 12965), () -> {
               boolean var1x = mz.Y;
               pp var10000x = this;
               if (!var1x) {
                  if (this.t.J <= 0) {
                     return;
                  }

                  this.t.J = Math.max(0, this.t.J - 30);
                  var10000x = this;
               }

               var10000x.t.Y();
            });
            this.a(b(-3952, -20789), () -> {
               boolean var1x = mz.Y;
               pp var10000x = this;
               if (!var1x) {
                  if (this.t.J + 30 >= this.t.d) {
                     return;
                  }

                  this.t.J += 30;
                  var10000x = this;
               }

               var10000x.t.Y();
            });
         }

         am var9 = this.a3.get(1);
         var10001 = this.t.J;
         if (!var1) {
            var10001 = (this.t.J > 0 ? (1 != 0) : 0 != 0);
         }

         var9.J = (boolean)var10001;
         am var10 = this.a3.get(2);
         var10001 = this.t.J;
         if (!var1) {
            var10001 = (this.t.J + 30 < this.t.d ? (1 != 0) : 0 != 0);
         }

         var10.J = (boolean)var10001;
      }

      label285: {
         pp var11 = this;
         if (!var1) {
            if (this.a1) {
               this.t.z();
               if (!var1) {
                  break label285;
               }
            }

            var11 = this;
         }

         var11.D.o();
      }

      label278: {
         label350: {
            pp var12 = this;
            if (!var1) {
               if (this.z) {
                  this.b(b(-3928, 26679), "");
                  var13 = this;
                  if (var1) {
                     break label278;
                  }

                  this.option(b(-3944, -24627), b(-3858, 32480), () -> {
                     this.z = false;
                     this.D.K(false);
                  });
                  if (!this.aE.C()) {
                     break label350;
                  }

                  this.option(this.D.X ? b(-3941, -32264) : b(-3922, 8080), this.D.X ? b(-3950, 3566) : b(-3954, -18176), () -> {
                     this.z = false;
                     this.B();
                  });
                  if (!var1) {
                     break label350;
                  }
               }

               var12 = this;
            }

            if (!var1) {
               if (var12.ao != null) {
                  label353: {
                     int var2 = this.aV.indexOf(10);
                     this.b(var2 < 0 ? this.aV : this.aV.substring(0, var2), "");
                     if (!var1) {
                        if (var2 >= 0) {
                           this.text(this.aV.substring(var2 + 1));
                        }

                        var14 = this;
                        var25 = this;
                        if (var1) {
                           break label353;
                        }

                        this.z(this.aB, () -> {
                           this.ao = this.ad = null;
                           this.build();
                        });
                     }

                     if (this.ad != null) {
                        this.z(this.aZ, () -> this.r(this.ad));
                     }

                     var14 = this;
                     var25 = this;
                  }

                  am var3 = var14.z(var25.aQ, () -> this.r(this.ao));
                  var3.m = true;
                  var3.c = this.aR;
                  if (!var1) {
                     break label350;
                  }
               }

               var12 = this;
            }

            if (!var1) {
               if (var12.D.W != null) {
                  this.D.x();
                  if (!var1) {
                     break label350;
                  }
               }

               var12 = this;
            }

            if (!var1) {
               if (var12.b) {
                  this.b(b(-3963, 18554), b(-3936, 19047));
                  this.u = this.D.D();
                  this.z(b(-3931, 13897), () -> {
                     this.b = false;
                     this.build();
                  });
                  this.z(b(-3933, 26025), () -> this.D.s(kd.B(this.D.e))).m = true;
                  if (!var1) {
                     break label350;
                  }
               }

               var12 = this;
            }

            if (!var1) {
               if (!var12.av.isEmpty()) {
                  String var4 = this.av;
                  byte var6 = -1;
                  var10000 = var4.hashCode();
                  label234:
                  if (!var1) {
                     switch (var10000) {
                        case 78208:
                           var10000 = (var4.equals(b(-3967, -17022)) ? 1 : 0);
                           if (var1) {
                              break label234;
                           }

                           if (var10000 == 0) {
                              break;
                           }

                           var6 = 0;
                           if (!var1) {
                              break;
                           }
                        case -1089311509:
                           var10000 = (var4.equals(b(-3920, 275)) ? 1 : 0);
                           if (var1) {
                              break label234;
                           }

                           if (var10000 != 0) {
                              var6 = 1;
                           }
                     }

                     var10000 = var6;
                  }

                  switch (var10000) {
                     case 0:
                        this.b(b(-3955, -27406), b(-3918, -12984));
                        if (!var1) {
                           break;
                        }
                     case 1:
                        this.b("Duplicate “" + this.D.E + "”", b(-3913, 16622));
                        if (!var1) {
                           break;
                        }
                     default:
                        this.b(this.av + " “" + this.D.E + "”", "");
                  }

                  this.ae = this.A(b(-3929, 4495), this.a7, 32, var1x -> this.a7 = var1x);
                  pp var16 = this;
                  String var26 = b(-3949, 28804);
                  if (!var1) {
                     this.z(var26, () -> {
                        this.av = "";
                        this.build();
                     });
                     var16 = this;
                     var26 = this.av.equals(b(-3956, 5179)) ? b(-3915, 26688) : b(-3940, 25906);
                  }

                  var16.z(var26, this::e).m = true;
                  if (!var1) {
                     break label350;
                  }
               }

               var12 = this;
            }

            if (!var1) {
               if (var12.a1) {
                  this.t.R();
                  if (!var1) {
                     break label350;
                  }
               }

               var12 = this;
            }

            var12.D.J();
         }

         var13 = this;
      }

      var13.q = this.a1 ? b(-3953, -27832) : b(-3946, 32072);
      Iterator var5 = this.s.iterator();

      while (true) {
         if (var5.hasNext()) {
            ab var7 = (ab)var5.next();
            if (var1) {
               break;
            }

            label359: {
               ab var17 = var7;
               if (!var1) {
                  if (var7 instanceof a0) {
                     break label359;
                  }

                  var17 = var7;
               }

               var10002 = this.at;
               if (!var1) {
                  var10002 = !this.at;
               }

               var17.J &= var10002;
            }

            if (!var1) {
               continue;
            }
         }

         pp var18 = this;
         if (!var1) {
            if (this.d == null) {
               break;
            }

            var18 = this;
         }

         var18.layout();
         break;
      }
   }

   private void B() {
      boolean var1 = mz.Y;
      boolean var10001 = this.D.X;
      if (!var1) {
         var10001 = !this.D.X;
      }

      this.D.X = var10001;
      this.D.g();
      this.D.x = List.of();
      this.D.K(false);
   }

   void U() {
      this.s();
   }

   private void s() {
      boolean var1;
      boolean var3;
      label32: {
         label35: {
            var1 = mz.Y;
            pp var10000 = this;
            if (!var1) {
               if (this.C == null) {
                  break label35;
               }

               var10000 = this;
            }

            var3 = var10000.C.G;
            if (var1) {
               break label32;
            }

            if (var10000.C.G) {
               var3 = true;
               break label32;
            }
         }

         var3 = false;
      }

      boolean var2 = var3;
      pp var4 = this;
      if (!var1) {
         this.aS = 0;
         this.build();
         if (!var2) {
            return;
         }

         var4 = this;
      }

      var4.m(this.C);
   }

   void U(String var1, String var2) {
      boolean var10000 = mz.Y;
      this.av = var1;
      boolean var3 = var10000;
      pp var4 = this;
      if (!var3) {
         this.a7 = var2;
         this.N = 0;
         this.build();
         if (this.ae == null) {
            return;
         }

         var4 = this;
      }

      var4.m(this.ae);
   }

   private void e() {
      com.larpclient.pp var6 = null;
      boolean var10000 = mz.Y;
      this.x.rememberView();
      boolean var1 = var10000;
      String var2 = h7.r(this.a7);

      try {
         label32: {
            label38: {
               String var5 = this.av;
               String var10001 = b(-3915, 26688);
               if (!var1) {
                  if (var5.equals(var10001)) {
                     this.al.renameProfile(this.D.E, var2);
                     if (!var1) {
                        break label32;
                     }
                  }

                  var6 = this;
                  if (var1) {
                     break label38;
                  }

                  var5 = this.av;
                  var10001 = b(-3932, -21533);
               }

               if (var5.equals(var10001)) {
                  this.al.duplicateProfile(this.D.E, var2);
                  if (!var1) {
                     break label32;
                  }
               }

               var6 = this;
            }

            var6.al.saveCurrentAs(var2, false);
         }

         this.D.E = var2;
         this.av = "";
         this.aU = "Saved " + var2;
         this.build();
      } catch (IOException var4) {
         this.aU = var4.getMessage();
         gw.b(b(-3927, 6786), b(-3924, 32660), this.av, var4.toString());
         this.build();
      }
   }

   void G(String var1) {
      boolean var2 = mz.Y;
      pp var10000 = this;
      if (!var2) {
         if (this.at) {
            return;
         }

         this.I();
         this.a1 = var1.equals(b(-3953, -27832));
         this.D.W = null;
         this.b = false;
         this.z = false;
         this.av = "";
         this.ao = null;
         this.t.i();
         this.N = this.aS = 0;
         this.aD = "";
         var10000 = this;
      }

      var10000.aU = "";
      gw.C(b(-3959, -5870), b(-3908, -3192), this.a1 ? b(-3953, -27832) : b(-3946, 32072));
      var10000 = this;
      label30:
      if (!var2) {
         if (this.a1) {
            var10000 = this;
            if (var2) {
               break label30;
            }

            if (!this.t.I) {
               this.t.Y();
               if (!var2) {
                  return;
               }
            }
         }

         var10000 = this;
      }

      var10000.build();
   }

   boolean q() {
      boolean var1 = mz.Y;
      pp var10000 = this;
      if (!var1) {
         if (!this.a1) {
            return false;
         }

         var10000 = this;
      }

      return var1 ? var10000.y : !var10000.y;
   }

   void u(String var1, String var2, Runnable var3) {
      this.E(var1, var2, var3, "", null);
   }

   void x(String var1, String var2, Runnable var3) {
      this.E(var1, var2, var3, "", null);
      this.aR = true;
      this.build();
   }

   void E(String var1, String var2, Runnable var3, String var4, Runnable var5) {
      this.aV = var1;
      this.aQ = var2;
      this.ao = var3;
      this.aR = false;
      this.aB = b(-3949, 28804);
      this.aZ = var4;
      this.ad = var5;
      this.N = 0;
      this.build();
   }

   void D(String var1, String var2, Runnable var3, String var4) {
      this.E(var1, var2, var3, "", null);
      this.aB = var4;
      this.build();
   }

   private void r(Runnable var1) {
      this.ao = this.ad = null;
      this.b = false;
      var1.run();
   }

   void S(String var1, CompletableFuture<JsonObject> var2, Consumer<JsonObject> var3) {
      com.larpclient.h9 var9 = null;
      boolean var4 = mz.Y;
      pp var10000 = this;
      if (!var4) {
         if (this.at) {
            var2.cancel(true);
            return;
         }

         this.at = true;
         this.aU = var1;
         this.build();
         hg.m(b(-3939, -19728), hg.l.N);
         var10000 = this;
      }

      var10000.n.Z(var2, (var3x, var4x) -> {
         boolean var5 = mz.Y;
         this.at = false;
         label72:
         if (!var5) {
            if (var4x != null) {
               h9 var6;
               int var8;
               label68: {
                  hg.m(b(-3914, -9463), hg.l.n);
                  this.aU = this.aE.D(var4x);
                  gw.b(b(-3939, -19728), b(-3906, 16506), this.aU);
                  var6 = gn.A(var4x);
                  h9 var10000x = var6;
                  if (!var5) {
                     if (var6.i().equals(b(-3957, 22890))) {
                        var8 = (var1.equals(b(-3938, -12783)) ? 1 : 0);
                        if (var5) {
                           break label68;
                        }

                        if (var8 == 0) {
                           this.D.K(true);
                           return;
                        }
                     }

                     var10000x = var6;
                  }

                  var8 = var10000x.l();
               }

               label59:
               if (!var5) {
                  if (var8 == 403) {
                     var8 = (this.D.X ? 1 : 0);
                     if (var5) {
                        break label59;
                     }

                     if (this.D.X) {
                        this.D.O();
                     }
                  }

                  var8 = var6.l();
               }

               label52: {
                  label51: {
                     label76: {
                        if (!var5) {
                           if (var8 == 401) {
                              break label51;
                           }

                           var9 = var6;
                           if (var5) {
                              break label76;
                           }

                           var8 = var6.l();
                        }

                        if (var8 == 503) {
                           break label51;
                        }

                        var9 = var6;
                     }

                     if (!var9.i().equals(b(-3910, 29210))) {
                        break label52;
                     }
                  }

                  this.aE.c();
               }

               if (!var5) {
                  break label72;
               }
            }

            try {
               var3.accept(var3x);
               hg.m(b(-3939, -19728), hg.l.h);
            } catch (RuntimeException var7) {
               this.aU = b(-3926, -31898);
               gw.b(b(-3939, -19728), b(-3909, -14629), var7.toString());
            }
         }

         this.build();
      });
   }

   @Override
   protected boolean showTitle() {
      return false;
   }

   @Override
   protected boolean contentShown() {
      return this.y;
   }

   @Override
   protected int bodyTop() {
      return this.d.bodyTop() + this.aC;
   }

   private int M() {
      return this.d.right();
   }

   private boolean U$Z() {
      boolean var1 = mz.Y;
      pp var10000 = this;
      if (!var1) {
         if (this.a1) {
            return this.t.e != null;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.D.u != null) {
            return true;
         }

         var10000 = this;
      }

      return var10000.D.E != null;
   }

   @Override
   protected void layout() {
      int var2 = this.d.contentX();
      boolean var10000 = mz.Y;
      int var3 = this.d.right() - var2;
      boolean var1 = var10000;
      int var4 = Math.min(68, Math.max(1, var3 - 60));
      int var5 = Math.min(180, Math.max(1, var3 - var4));
      this.C.bounds(var2 + var4, this.d.bodyTop(), var5);
      this.C.x = 20;
      rz.r var6 = rz.s(var3, this.a3.stream().map(var0 -> ri.p(var0.h, ri.r.d) + 12).toList());
      this.aC = 27 + var6.height() + 8;
      int var7 = 0;

      while (true) {
         if (var7 < this.a3.size()) {
            am var8 = this.a3.get(var7);
            rz.q var9 = var6.cells().get(var7);
            var8.R = true;
            var8.bounds(var2 + var9.x(), this.d.bodyTop() + 27 + var9.y(), var9.width());
            var8.x = 24;
            if (var1) {
               break;
            }

            var7++;
            if (!var1) {
               continue;
            }
         }

         super.layout();
         break;
      }

      m2 var13 = m2.calculate(var3, this.i.size());
      int var14 = Math.max(1, this.d.bottom() - this.bodyTop());
      this.Z = var13.height();
      this.aS = Math.clamp(this.aS, 0, Math.max(0, this.Z - var14));
      int var15 = (int)Math.round(this.aK.L(this.aS, 150));
      int var10 = 0;

      while (var10 < this.i.size()) {
         am var11 = this.i.get(var10);
         var11.bounds(var2 + var13.x(var10), this.bodyTop() + var13.y(var10) - var15, var13.cardWidth());
         var11.x = 48;
         List var12 = this.aJ.getOrDefault(var11, List.of());
         I(var11, var12);
         var10++;
         if (var1) {
            break;
         }
      }
   }

   static void I(am var0, List<am> var1) {
      int var3 = var1.stream().mapToInt(var0x -> {
         boolean var1x = mz.Y;
         int var10000x = (var0x.c ? 1 : 0);
         if (!var1x) {
            var10000x = var0x.c ? 36 : 46;
         }

         return var10000x;
      }).sum();
      int var4 = Math.max(0, var1.size() - 1) * 4;
      boolean var10000 = mz.Y;
      int var5 = var0.y - am.e(var0.y) - 6 - var4;
      double var6 = Math.min(1.0, (double)Math.max(1, var5) / Math.max(1, var3));
      boolean var2 = var10000;
      int var8 = var1.stream().mapToInt(var2x -> {
         boolean var3x = mz.Y;
         int var10001x = (var2x.c ? 1 : 0);
         if (!var3x) {
            var10001x = var2x.c ? 36 : 46;
         }

         return Math.max(1, (int)(var10001x * var6));
      }).sum() + var4;
      int var9 = var0.H + var0.y - 6 - var8;

      for (am var11 : var1) {
         int var10001 = (var11.c ? 1 : 0);
         if (!var2) {
            var10001 = var11.c ? 36 : 46;
         }

         int var12 = Math.max(1, (int)(var10001 * var6));
         var11.bounds(var9, var0.p + 31, var12);
         var11.x = 14;
         var11.C = var0.C;
         var9 += var12 + 4;
         if (var2) {
            break;
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected void renderExtra(GuiGraphicsExtractor var1, int var2, int var3) {
      am var23 = null;
      net.minecraft.client.gui.GuiGraphicsExtractor var24 = null;
      ri.W(var1, ri.m(b(-3962, 20512), Math.max(1, this.C.H - this.d.contentX() - 6), ri.r.l), this.d.contentX(), this.d.bodyTop() + 3, mk.a, ri.r.l);
      int var10000 = (mz.Y ? 1 : 0);
      this.C.render(var1, var2, var3);
      boolean var4 = (boolean)(var10000 != 0);
      Iterator var5 = this.a3.iterator();

      while (true) {
         if (var5.hasNext()) {
            am var6 = (am)var5.next();
            if (var4) {
               break;
            }

            var6.render(var1, var2, var3);
            if (!var4) {
               continue;
            }
         }

         var1.enableScissor(this.d.contentX(), this.bodyTop(), this.M(), this.d.bottom());
         break;
      }

      boolean var12 = false /* VF: Semaphore variable */;

      pp var25;
      label193: {
         label194: {
            try {
               label137: {
                  label196: {
                     var12 = true;
                     var10000 = var3;
                     if (!var4) {
                        if (var3 < this.bodyTop()) {
                           break label196;
                        }

                        var10000 = var3;
                     }

                     if (var4) {
                        break label137;
                     }

                     if (var10000 < this.d.bottom()) {
                        var10000 = var2;
                        break label137;
                     }
                  }

                  var10000 = -1;
               }

               int var14 = var10000;
               Iterator var15 = this.i.iterator();

               while (true) {
                  if (!var15.hasNext()) {
                     var12 = false;
                     break;
                  }

                  am var7 = (am)var15.next();
                  am var21 = var7;

                  label171:
                  while (true) {
                     var10000 = var21.p;
                     if (var4) {
                        var12 = false;
                        break label194;
                     }

                     label199: {
                        int var10001 = var7.x;
                        if (!var4) {
                           if (var21.p + var7.x <= this.bodyTop()) {
                              break;
                           }

                           var23 = var7;
                           if (var4) {
                              break label199;
                           }

                           var10000 = var7.p;
                           var10001 = this.d.bottom();
                        }

                        if (var10000 >= var10001) {
                           break;
                        }

                        var7.render(var1, var14, var3);
                        var23 = this.aJ.getOrDefault(var7, List.of());
                     }

                     Iterator var8 = ((List)var23).iterator();

                     while (true) {
                        if (!var8.hasNext()) {
                           break label171;
                        }

                        am var9 = (am)var8.next();
                        var21 = var9;
                        if (var4) {
                           break;
                        }

                        var9.render(var1, var14, var3);
                        if (var4) {
                           break label171;
                        }
                     }
                  }

                  if (var4) {
                     var12 = false;
                     break;
                  }
               }
            } finally {
               if (var12) {
                  var1.disableScissor();
               }
            }

            var1.disableScissor();
            var24 = var1;
            var25 = this;
            if (var4) {
               break label193;
            }

            hm.R(var1, this.M() - 3, this.bodyTop(), Math.max(1, this.d.bottom() - this.bodyTop()), this.Z, (int)Math.round(this.aK.r()));
            var10000 = (this.i.isEmpty() ? 1 : 0);
         }

         if (var10000 == 0) {
            return;
         }

         var24 = var1;
         var25 = this;
      }

      ri.N(var24, var25.at ? b(-3968, 17579) : b(-3958, 13383), this.d.contentX() + 8, this.bodyTop() + 8, mk.D);
   }

   @Override
   protected boolean accepts(ab var1, double var2, double var4) {
      double var10 = 0;
      boolean var6;
      pp var7;
      label84: {
         var6 = mz.Y;
         List var10000 = this.i;
         ab var10001 = var1;
         if (!var6) {
            label85: {
               if (this.i.contains(var1)) {
                  var10000 = this.aJ.getOrDefault(var1, List.of());
                  if (var6) {
                     break label85;
                  }

                  if (var10000.stream().anyMatch(var4x -> var4x.contains(var2, var4))) {
                     return false;
                  }
               }

               var7 = this;
               if (var6) {
                  break label84;
               }

               var10000 = this.i;
            }

            var10001 = var1;
         }

         if (!var10000.contains(var10001)) {
            if (var6) {
               return super.accepts(var1, var2, var4);
            }

            if (!this.aJ.values().stream().anyMatch(var1x -> var1x.contains(var1))) {
               return super.accepts(var1, var2, var4);
            }
         }

         var7 = this;
      }

      byte var9 = (byte)(var7.y ? 1 : 0);
      if (!var6) {
         if ((var7.y ? 1 : 0) != 0) {
            return false;
         }

         var9 = (byte)(var1.contains(var2, var4) ? 1 : 0);
      }

      pp var12;
      label87: {
         if (!var6) {
            if (var9 == 0) {
               return false;
            }

            var10 = var4;
            var12 = this;
            if (var6) {
               break label87;
            }

            double var13;
            var9 = (byte)((var13 = var4 - this.bodyTop()) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1));
         }

         if (var9 < 0) {
            return false;
         }

         var10 = var4;
         var12 = this;
      }

      if (!var6) {
         if (!(var10 < var12.d.bottom())) {
            return false;
         }

         var10 = var2;
         var12 = this;
      }

      double var14;
      int var11 = (var14 = var10 - var12.M()) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
      return (boolean)(var6 ? (var11 != 0) : var11 < 0);
   }

   @Override
   protected void focusChanged(ab var1) {
      pp var3;
      label38: {
         label41: {
            boolean var2 = mz.Y;
            int var10000 = (this.i.contains(var1) ? 1 : 0);
            if (!var2) {
               if (var10000 == 0) {
                  var3 = this;
                  if (var2) {
                     break label38;
                  }

                  if (!this.aJ.values().stream().anyMatch(var1x -> var1x.contains(var1))) {
                     break label41;
                  }
               }

               var10000 = var1.p;
            }

            label29: {
               if (!var2) {
                  if (var10000 < this.bodyTop()) {
                     this.aS = this.aS - (this.bodyTop() - var1.p);
                     if (!var2) {
                        break label29;
                     }
                  }

                  var10000 = var1.p + var1.x;
               }

               if (var10000 > this.d.bottom()) {
                  this.aS = this.aS + (var1.p + var1.x - this.d.bottom());
               }
            }

            this.aK.r(this.aS);
            this.layout();
            if (!var2) {
               return;
            }
         }

         var3 = this;
      }

      var3.focusChanged(var1);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      boolean var9 = mz.Y;
      pp var10000 = this;
      if (!var9) {
         label45:
         if (!this.Y()) {
            int var10 = (this.d.columns() ? 1 : 0);
            if (!var9) {
               if (var10 == 0) {
                  if (var9) {
                     return super.mouseScrolled(var1, var3, var5, var7);
                  }

                  if (this.U$Z()) {
                     break label45;
                  }
               }

               double var11;
               var10 = (var11 = var1 - this.d.contentX()) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
            }

            if (var9) {
               return (boolean)(var10 != 0);
            }

            if (var10 >= 0) {
               double var12;
               int var15 = (var12 = var1 - this.M()) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
               if (var9) {
                  return (boolean)(var15 != 0);
               }

               if (var15 < 0) {
                  double var13;
                  int var16 = (var13 = var3 - this.bodyTop()) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
                  if (var9) {
                     return (boolean)(var16 != 0);
                  }

                  if (var16 >= 0) {
                     double var14;
                     int var17 = (var14 = var3 - this.d.bottom()) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                     if (var9) {
                        return (boolean)(var17 != 0);
                     }

                     if (var17 < 0) {
                        this.aS -= (int)(var7 * 27.0);
                        this.layout();
                        return true;
                     }
                  }
               }
            }
         }

         var10000 = this;
      }

      return var10000.mouseScrolled(var1, var3, var5, var7);
   }

   @Override
   protected void dismissDialog() {
      boolean var1 = mz.Y;
      pp var10000 = this;
      if (!var1) {
         if (!this.y) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.at) {
            return;
         }

         var10000 = this;
      }

      label91: {
         label77:
         if (!var1) {
            if (var10000.U$Z()) {
               var10000 = this;
               if (var1) {
                  break label77;
               }

               if (!this.z) {
                  var10000 = this;
                  if (var1) {
                     break label77;
                  }

                  if (this.ao == null) {
                     var10000 = this;
                     if (var1) {
                        break label77;
                     }

                     if (this.D.W == null) {
                        var10000 = this;
                        if (var1) {
                           break label77;
                        }

                        if (!this.b) {
                           var10000 = this;
                           if (var1) {
                              break label77;
                           }

                           if (this.av.isEmpty()) {
                              this.D.u = null;
                              this.D.E = null;
                              this.t.i();
                              if (!var1) {
                                 break label91;
                              }
                           }
                        }
                     }
                  }
               }
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.z) {
               this.z = false;
               if (!var1) {
                  break label91;
               }
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.ao != null) {
               this.ao = this.ad = null;
               if (!var1) {
                  break label91;
               }
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.D.W != null) {
               this.D.W = null;
               if (!var1) {
                  break label91;
               }
            }

            this.b = false;
            var10000 = this;
         }

         var10000.av = "";
      }

      this.build();
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      com.larpclient.pp var3 = null;
      boolean var2 = mz.Y;
      int var10000 = gk.t(var1);
      if (!var2) {
         label22: {
            if (var10000 == 256) {
               var3 = this;
               if (var2) {
                  break label22;
               }

               if (this.y) {
                  var3 = this;
                  if (var2) {
                     break label22;
                  }

                  if (!this.at) {
                     this.dismissDialog();
                     return true;
                  }
               }
            }

            var3 = this;
         }

         var10000 = (var3.keyPressed(var1) ? 1 : 0);
      }

      return (boolean)(var10000 != 0);
   }

   public void tick() {
      this.t.B();
   }

   @Override
   void suspend() {
      this.at = false;
      this.n.l$V();
      super.suspend();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
