package com.larpclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;

abstract class pz extends pa {
   protected ga x;
   protected kk d;
   protected final List<ab> o = new ArrayList<>();
   protected final List<am> j = new ArrayList<>();
   protected int N;
   protected int f;
   protected int g;
   protected int a;
   protected int P;
   protected int L;
   protected boolean y;
   protected String q;
   protected String c = "";
   protected String R = "";
   private final List<am> H = new ArrayList<>();
   private final List<am> B = new ArrayList<>();
   private final am I = new am("", this::dismissDialog);
   private List<String> w = List.of();
   private List<String> K = List.of();
   private int W;
   private int S;
   private int e;
   private int r;
   private final sk O = new sk(1.0);
   private final sk M = new sk(0.0);
   private final sk Q = new sk(0.0);
   private final sk l = new sk(0.0);
   private boolean h;
   private boolean A;
   private boolean Y;
   private static final int J = 300;
   private static final int U = 14;
   private static final int E = 20;
   private static final int T = 6;
   private static final int F = 6;
   private static final int X = 3;
   private static final double p = 0.06;
   private final List<List<ab>> v = new ArrayList<>();
   private final Set<ab> m = Collections.newSetFromMap(new IdentityHashMap<>());
   private final Set<ab> V = Collections.newSetFromMap(new IdentityHashMap<>());
   private static  String[] ab;
   private static  String[] bb;

   protected final void I() {
      this.O.r(0.0);
      this.O.L(1.0, 200);
   }

   protected double revealAmount() {
      return this.O.L(1.0, 200);
   }

   pz(String var1) {
      super(var1);
      this.q = var1;
      this.I.Z = true;
      this.I.s = "x";
      this.I.x = 18;
      this.I.C = false;
   }

   final void s(ga var1, kk var2) {
      this.x = var1;
      this.d = var2;
      this.init(var1.viewportWidth(), var1.viewportHeight());
      this.I();
   }

   void F(kk var1) {
      pz var3;
      label27: {
         label26: {
            boolean var2 = mz.Y;
            var3 = this;
            label25:
            if (!var2) {
               if (this.d != null) {
                  var3 = this;
                  if (var2) {
                     break label25;
                  }

                  if (this.d.width() == var1.width()) {
                     var3 = this;
                     if (var2) {
                        break label27;
                     }

                     if (this.d.height() == var1.height()) {
                        break label26;
                     }
                  }
               }

               var3 = this;
            }

            var3.h = false;
         }

         this.d = var1;
         var3 = this;
      }

      var3.layout();
   }

   protected abstract void build();

   protected void init() {
      this.build();
   }

   protected void A() {
      this.i();
      this.o.clear();
      this.j.clear();
      this.H.clear();
      this.B.clear();
      this.v.clear();
      this.m.clear();
      this.V.clear();
      this.c = this.R = "";
      this.A(this.I);
   }

   protected void dismissDialog() {
   }

   protected am y(String var1, Runnable var2) {
      am var3 = new am(var1, var2);
      var3.R = true;
      var3.x = 20;
      this.H.add(var3);
      this.A(var3);
      return var3;
   }

   protected am option(String var1, String var2, Runnable var3) {
      am var4 = this.F(var1, var3);
      var4.Z = true;
      var4.m = false;
      var4.e = var2;
      var4.x = 30;
      this.B.add(var4);
      return var4;
   }

   protected void c() {
      this.A(new pz.t());
   }

   private boolean O(ab var1) {
      boolean var2 = mz.Y;
      ab var10000 = var1;
      if (!var2) {
         if (var1 == this.I) {
            return true;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (!(var10000 instanceof am)) {
            return false;
         }

         var10000 = var1;
      }

      am var3 = (am)var10000;
      boolean var4 = this.H.contains(var3);
      return var2 ? var4 : var4;
   }

   protected void A(ab var1) {
      boolean var2 = mz.Y;
      boolean var10000 = var1 instanceof ac;
      if (!var2) {
         if (var10000) {
            ac var3 = (ac)var1;
            var3.i();
         }

         this.o.add(var1);
         this.s.add(var1);
      }
   }

   protected void text(String var1) {
      this.A(new pz.s(var1));
   }

   protected void O(Supplier<String> var1) {
      this.A(new pz.s(var1));
   }

   protected void C(Supplier<String> var1, IntSupplier var2) {
      this.A(new pz.s(var1, var2));
   }

   protected void g(String var1, Supplier<String> var2) {
      this.A(new pz.s(var1, var2));
   }

   protected am F(String var1, Runnable var2) {
      am var4;
      boolean var10001;
      boolean var10000 = mz.Y;
      var4 = new am(var1, var2);
      boolean var3 = var10000;
      var10001 = var1.equals("Load");
      label23:
      if (!var3) {
         if (!var10001) {
            var10001 = var1.startsWith("Save");
            if (var3) {
               break label23;
            }

            if (!var10001) {
               var10001 = var1.equals("Fetch preview");
               if (var3) {
                  break label23;
               }

               if (!var10001) {
                  var10001 = false;
                  break label23;
               }
            }
         }

         var10001 = true;
      }

      var4.m = var10001;
      var4.c = var1.startsWith("Delete");
      this.A(var4);
      return var4;
   }

   protected void X(String var1, boolean var2, Runnable var3) {
      am var4 = new am(var1, var3);
      var4.Z = true;
      var4.V = true;
      var4.D = var2;
      this.j.add(var4);
      this.s.add(var4);
   }

   protected int bodyTop() {
      return this.d.bodyTop() + 28;
   }

   protected void layout() {
      am var7 = null;
      pz var8 = null;
      boolean var10000 = mz.Y;
      int var2 = this.d.contentX();
      boolean var1 = var10000;
      int var3 = Math.max(1, (this.d.right() - var2) / Math.max(1, this.j.size()));
      Iterator var4 = this.j.iterator();

      label30: {
         byte var10001;
         while (true) {
            if (var4.hasNext()) {
               am var5 = (am)var4.next();
               int var6 = Math.min(var3, Math.max(62, ri.J(var5.h) + 20));
               var5.bounds(var2, this.d.top() + 12, var6 - 4);
               var7 = var5;
               var10001 = 24;
               if (var1) {
                  break;
               }

               var5.x = 24;
               var2 += var6;
               if (!var1) {
                  continue;
               }
            }

            var8 = this;
            if (var1) {
               break label30;
            }

            var7 = this.I;
            var10001 = (byte)(com.larpclient.DecompiledValues.byteValue(this.y));
            break;
         }

         var7.C = com.larpclient.DecompiledValues.bool(var10001);
         if (this.y) {
            this.V();
            return;
         }

         this.f = this.d.contentX();
         this.a = this.d.right();
         this.g = this.bodyTop();
         this.P = this.d.bottom();
         var8 = this;
      }

      var8.N();
   }

   private void V() {
      boolean var1;
      int var2;
      int var3;
      int var5;
      List var20;
      label54: {
         var2 = this.d.bodyTop() + 8;
         var3 = Math.max(1, this.d.bottom() - 8 - var2);
         int var4 = this.d.right() - this.d.contentX();
         this.e = Math.max(1, Math.min(300, var4 - 16));
         this.W = this.d.contentX() + (var4 - this.e) / 2;
         boolean var10000 = mz.Y;
         this.f = this.W + 14 - 8;
         this.a = this.W + this.e - 14 + 12;
         var5 = Math.max(1, this.e - 28 - 22);
         var1 = var10000;
         pz var10001 = this;
         if (!var1) {
            if (this.c.isEmpty()) {
               var20 = List.of();
               break label54;
            }

            var10001 = this;
         }

         var20 = v(var10001.c, var5, var0 -> ri.p(var0, ri.r.l));
      }

      label48: {
         this.w = var20;
         pz var21 = this;
         if (!var1) {
            if (this.R.isEmpty()) {
               var20 = List.of();
               break label48;
            }

            var21 = this;
         }

         var20 = v(var21.R, var5, var0 -> ri.p(var0, ri.r.d));
      }

      int var23;
      int var10002;
      label42: {
         this.K = var20;
         var10002 = this.w.size();
         var23 = ri.r.l.p() + 3;
         if (!var1) {
            var10002 *= var23;
            if (this.K.isEmpty()) {
               var23 = 0;
               break label42;
            }

            var23 = 1;
         }

         var23 += this.K.size() * (ri.r.d.p() + 3);
      }

      int var6 = 14 + Math.max(14, var10002 + var23) + 8;
      this.F();
      int var7 = Math.max(0, this.L - 4);
      byte var19 = (byte)(com.larpclient.DecompiledValues.byteValue(this.H.isEmpty()));
      if (!var1) {
         var19 = (byte)(var19 != 0 ? 10 : 46);
      }

      byte var8 = var19;
      this.r = Math.min(var3, var6 + var7 + var8);
      this.S = var2 + (var3 - this.r) * 2 / 5 + (int)Math.round((1.0 - this.revealAmount()) * 6.0);
      this.g = this.S + var6;
      this.P = Math.max(this.g, this.S + this.r - var8);
      this.G(0);
      this.I.bounds(this.W + this.e - 14 - 18 + 4, this.S + 14 - 4, 18);
      int var9 = this.S + this.r - 14 - 20;
      List var10 = this.H.stream().map(var0 -> Math.max(64, ri.p(var0.h, ri.r.d) + 24)).toList();
      int var11 = Math.max(0, this.H.size() - 1) * 6;
      int var12 = var10.stream().mapToInt(Integer::intValue).sum();
      double var13 = Math.min(1.0, (double)Math.max(1, this.e - 28 - var11) / Math.max(1, var12));
      int var15 = this.W + this.e - 14;
      int var16 = this.H.size() - 1;

      while (var16 >= 0) {
         int var17 = Math.max(1, (int)(((Integer)var10.get(var16)).intValue() * var13));
         var15 -= var17;
         this.H.get(var16).bounds(var15, var9, var17);
         var15 -= 6;
         var16--;
         if (var1) {
            break;
         }
      }
   }

   protected final void N() {
      boolean var1 = mz.Y;
      pz var10000 = this;
      if (!var1) {
         if (this.layoutCustomContent()) {
            this.v.clear();
            this.m.clear();
            this.V.clear();
            return;
         }

         this.F();
         var10000 = this;
      }

      var10000.G((int)Math.round((1.0 - this.revealAmount()) * 6.0));
   }

   private void F() {
      boolean var35 = false;
      int var37 = 0;
      int var38 = 0;
      int var41 = 0;
      pz var31 = null;
      ab var32 = null;
      pz var43 = null;
      this.L = 0;
      boolean var10000 = mz.Y;
      Iterator var2 = this.o.iterator();
      boolean var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            ab var3;
            label324: {
               var3 = (ab)var2.next();
               if (!var1) {
                  var31 = this;
                  if (var1) {
                     break;
                  }

                  if (this.O(var3)) {
                     continue;
                  }

                  var32 = var3;
                  if (var1) {
                     break label324;
                  }

                  var3.C = this.componentShown(var3);
               }

               if (!var3.C) {
                  var3.blur();
                  if (!var1) {
                     continue;
                  }
               }

               var32 = var3;
            }

            label307:
            if (!var1) {
               var32.bounds(this.f + 8, 0, Math.max(1, this.a - this.f - 20));
               if (this.y) {
                  var32 = var3;
                  if (var1) {
                     break label307;
                  }

                  if (var3 instanceof am) {
                     var32 = (am)var3;
                     if (var1) {
                        break label307;
                     }

                     ab var4 = var32;
                     if (this.B.contains(var4)) {
                        var3.H -= 8;
                        var3.y += 16;
                     }
                  }
               }

               var32 = var3;
            }

            label327: {
               if (!var1) {
                  if (!(var32 instanceof pz.s)) {
                     break label327;
                  }

                  var32 = var3;
               }

               pz.s var16 = (pz.s)var32;
               if (this.y) {
                  var16.H -= 4;
               }

               var16.d();
            }

            if (!var1) {
               continue;
            }
         }

         var31 = this;
         break;
      }

      var31.P();
      int var14 = 0;

      label282:
      while (var14 < this.o.size()) {
         List var33 = this.o;
         int var10001 = var14;

         label280:
         while (true) {
            am var34 = (am)var33.get(var10001);

            label277:
            while (true) {
               ab var15;
               label275:
               while (true) {
                  label332: {
                     label272: {
                        var15 = var34;
                        if (!var1) {
                           if (var15.C) {
                              var35 = this.O(var15);
                              if (var1) {
                                 break label332;
                              }

                              if (!var35) {
                                 break label272;
                              }
                           }

                           var14++;
                        }

                        if (!var1) {
                           continue label282;
                        }
                     }

                     var34 = var15;
                     if (var1) {
                        break;
                     }

                     var35 = var15 instanceof ac;
                  }

                  if (var35) {
                     ac var17 = (ac)var15;
                     var34 = var17;
                     if (var1) {
                        break;
                     }

                     if (var17.m()) {
                        ArrayList var7 = new ArrayList();

                        label254: {
                           while (var14 < this.o.size()) {
                              var33 = this.o;
                              var10001 = var14;
                              if (var1) {
                                 continue label280;
                              }

                              Object var9 = this.o.get(var14);
                              var37 = (var9 instanceof ac ? 1 : 0);
                              if (var1) {
                                 break label254;
                              }

                              if (var37 == 0) {
                                 break;
                              }

                              ac var8 = (ac)var9;
                              var37 = (var8.m() ? 1 : 0);
                              if (var1) {
                                 break label254;
                              }

                              if (var37 == 0) {
                                 break;
                              }

                              if (!var1 && var8.C) {
                                 var7.add(var8);
                              }

                              var14++;
                              if (var1) {
                                 break;
                              }
                           }

                           var37 = Math.max(1, this.a - this.f - 20);
                        }

                        rz.r var20 = rz.s(var37, var7.stream().map(ac::C).toList());
                        int var24 = 0;

                        while (var24 < var7.size()) {
                           var34 = var20.cells();
                           if (var1) {
                              continue label275;
                           }

                           rz.q var10 = (rz.q)var34.get(var24);
                           ((ac)var7.get(var24)).bounds(this.f + 8 + var10.x(), this.L + var10.y(), var10.width());
                           var24++;
                           if (var1) {
                              break;
                           }
                        }

                        this.L = this.L + var20.height() + 4;
                        if (!var1) {
                           break label277;
                        }
                     }
                  }

                  var34 = var15;
                  break;
               }

               label221: {
                  label352: {
                     if (!var1) {
                        if (var34 instanceof pz.u) {
                           pz.u var5 = (pz.u)var15;
                           ArrayList var18 = new ArrayList();

                           while (true) {
                              if (var14 < this.o.size()) {
                                 var34 = this.o;
                                 if (var1) {
                                    continue label277;
                                 }

                                 var38 = (this.o.get(var14) instanceof pz.u ? 1 : 0);
                                 if (var1) {
                                    break;
                                 }

                                 if (var38 != 0) {
                                    if (!var1 && this.o.get(var14).C) {
                                       var18.add(this.o.get(var14));
                                    }

                                    var14++;
                                    if (!var1) {
                                       continue;
                                    }
                                 }
                              }

                              var38 = Math.max(1, this.a - this.f - 20);
                              break;
                           }

                           int var21 = var38;
                           int var25 = Math.max(1, var5.tileColumns(var21));
                           int var28 = Math.max(1, (var21 - (var25 - 1) * 6) / var25);
                           int var11 = var5.tileHeight(var28);
                           int var12 = 0;

                           while (var12 < var18.size()) {
                              ab var13 = (ab)var18.get(var12);
                              var34 = var13;
                              var10001 = this.f;
                              if (var1) {
                                 break label352;
                              }

                              var13.bounds(this.f + 8 + var12 % var25 * (var28 + 6), this.L + var12 / var25 * (var11 + 6), var28);
                              var13.x = var11;
                              var12++;
                              if (var1) {
                                 break;
                              }
                           }

                           var12 = (var18.size() + var25 - 1) / var25;
                           this.L = this.L + var12 * var11 + Math.max(0, var12 - 1) * 6 + 4;
                           if (!var1) {
                              break;
                           }
                        }

                        var34 = var15;
                     }

                     boolean var40 = var34 instanceof am;
                     if (!var1) {
                        if (var40) {
                           am var6 = (am)var15;
                           if (var6.E != null) {
                              ArrayList var19 = new ArrayList();

                              label180: {
                                 while (var14 < this.o.size()) {
                                    var34 = this;
                                    if (var1) {
                                       continue label277;
                                    }

                                    Object var26 = this.o.get(var14);
                                    var41 = (var26 instanceof am ? 1 : 0);
                                    if (var1) {
                                       break label180;
                                    }

                                    if (var41 == 0) {
                                       break;
                                    }

                                    am var22 = (am)var26;
                                    var34 = var22;
                                    if (!var1) {
                                       if (var22.E != var6.E) {
                                          break;
                                       }

                                       var34 = var22;
                                    }

                                    if (!var1 && var34.C) {
                                       var19.add(var22);
                                    }

                                    var14++;
                                    if (var1) {
                                       break;
                                    }
                                 }

                                 var41 = Math.max(1, this.a - this.f - 20);
                              }

                              rz.r var23 = rz.Z(var41, var19.stream().map(var0 -> ri.p(var0.h, ri.r.S) + 18).toList());
                              int var27 = 0;

                              label156: {
                                 while (var27 < var19.size()) {
                                    rz.q var29 = var23.cells().get(var27);
                                    if (var1) {
                                       break label156;
                                    }

                                    ((am)var19.get(var27)).bounds(this.f + 8 + var29.x(), this.L + var29.y(), var29.width());
                                    ((am)var19.get(var27)).x = 24;
                                    var27++;
                                    if (var1) {
                                       break;
                                    }
                                 }

                                 this.L = this.L + var23.height() + 4;
                              }

                              if (!var1) {
                                 break;
                              }
                           }
                        }

                        var43 = this;
                        if (var1) {
                           break label221;
                        }

                        var40 = this.m.contains(var15);
                     }

                     if (var40) {
                        this.L += 3;
                     }

                     var34 = var15;
                     var10001 = this.L;
                  }

                  var34.p = var10001;
                  var43 = this;
               }

               var10001 = var43.L;
               int var10002 = var15.x;
               byte var10003 = (byte)(com.larpclient.DecompiledValues.byteValue(this.V.contains(var15)));
               if (!var1) {
                  var10003 = (byte)(var10003 != 0 ? 3 : 0);
               }

               var43.L = var10001 + var10002 + var10003 + 4;
               var14++;
               break;
            }

            if (var1) {
               return;
            }
            break;
         }
      }
   }

   private static boolean v(ab var0) {
      boolean var1 = mz.Y;
      ab var10000 = var0;
      if (!var1) {
         if (var0 instanceof ac var3) {
            boolean var4 = var3.m();
            if (var1) {
               return var4;
            }

            if (!var4) {
               return true;
            }
         }

         var10000 = var0;
      }

      if (!var1) {
         if (!(var10000 instanceof pz.s)) {
            return false;
         }

         var10000 = var0;
      }

      pz.s var2 = (pz.s)var10000;
      return var2.T != null;
   }

   private void P() {
      List var14 = null;
      boolean var1 = mz.Y;
      List var10000 = this.v;
      if (!var1) {
         this.v.clear();
         this.m.clear();
         this.V.clear();
         if (this.y) {
            return;
         }

         var10000 = this.o.stream().filter(var1x -> {
            boolean var2x = mz.Y;
            boolean var10000x = var1x.C;
            if (!var2x) {
               if (!var1x.C) {
                  return false;
               }

               var10000x = this.O(var1x);
            }

            return var2x ? var10000x : !var10000x;
         }).toList();
      }

      List var2 = var10000;
      int var3 = 0;

      label97:
      while (var3 < var2.size()) {
         ab var10 = (ab)var2.get(var3);

         label95:
         while (true) {
            var10 = var10;

            int var4;
            label92:
            while (true) {
               int var12 = (com.larpclient.DecompiledValues.integer(v(var10)));
               if (!var1) {
                  if (var12 == 0) {
                     var3++;
                     if (!var1) {
                        continue label97;
                     }
                  }

                  var12 = var3;
               }

               var4 = var12;
               int var5 = var3 + 1;

               while (var5 < var2.size()) {
                  List var13 = var2;
                  int var10001 = var5;
                  if (!var1) {
                     var10 = (ab)var2.get(var5);
                     if (var1) {
                        continue label92;
                     }

                     if (!v(var10)) {
                        var14 = var2;
                        if (var1) {
                           break label92;
                        }

                        if (!(var2.get(var5) instanceof pz.s)) {
                           break;
                        }
                     }

                     var13 = var2;
                     var10001 = var5;
                  }

                  label86: {
                     int var15 = (com.larpclient.DecompiledValues.integer(v((ab)var13.get(var10001))));
                     if (!var1) {
                        if (var15 == 0) {
                           break label86;
                        }

                        var15 = var5;
                     }

                     var4 = var15;
                  }

                  var5++;
                  if (var1) {
                     break;
                  }
               }

               var14 = List.copyOf(var2.subList(var3, var4 + 1));
               break;
            }

            List var9 = var14;
            Iterator var6 = var9.iterator();

            while (var6.hasNext()) {
               var10 = var6;
               if (var1) {
                  continue label95;
               }

               label63: {
                  ab var7 = (ab)var6.next();
                  var7.H += 6;
                  var10 = var7;
                  if (!var1) {
                     var7.y = Math.max(1, var7.y - 12);
                     if (!(var7 instanceof pz.s)) {
                        break label63;
                     }

                     var10 = var7;
                  }

                  pz.s var8 = (pz.s)var10;
                  var8.d();
               }

               if (var1) {
                  break;
               }
            }

            this.v.add(var9);
            this.m.add((ab)var9.getFirst());
            this.V.add((ab)var9.getLast());
            var3 = var4 + 1;
            if (var1) {
               return;
            }
            break;
         }
      }
   }

   private void Q(GuiGraphicsExtractor var1) {
      ab var17 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      Iterator var3 = this.v.iterator();
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);

      while (var3.hasNext()) {
         List var4 = (List)var3.next();
         ab var5 = (ab)var4.getFirst();
         ab var6 = (ab)var4.getLast();
         int var7 = var5.p - 3;
         int var8 = var6.p + var6.x + 3;
         var10000 = var8;
         if (!var2) {
            if (var8 < this.g) {
               continue;
            }

            var10000 = var7;
         }

         if (!var2) {
            if (var10000 > this.P) {
               continue;
            }

            var10000 = var5.H - 6;
         }

         int var9 = var10000;
         int var10 = var5.y + 12;
         hm.O(var1, var9, var7, var10, var8 - var7, mk.S, hm.Q(mk.xf, 0.06));
         bo.J(var1, var9, var7, var10, var8 - var7, mk.S, mk.G, mk.I);
         int var11 = 1;

         while (true) {
            if (var11 < var4.size()) {
               ab var12 = (ab)var4.get(var11 - 1);
               if (var2) {
                  break;
               }

               label49: {
                  ab var13;
                  var13 = (ab)var4.get(var11);
                  var17 = var13;
                  label48:
                  if (!var2) {
                     if (var13 instanceof pz.s) {
                        var17 = (pz.s)var13;
                        if (var2) {
                           break label48;
                        }

                        ab var14 = var17;
                        if (var14.T == null) {
                           break label49;
                        }
                     }

                     var17 = var12;
                  }

                  int var15 = (var17.p + var12.x + var13.p) / 2;
                  qo.n(var1, var13.H + 4, var15, Math.max(0, var13.y - 8), false, mk.G);
               }

               var11++;
               if (!var2) {
                  continue;
               }
            }

            if (var2) {
               return;
            }
            break;
         }
      }
   }

   private void G(int var1) {
      ab var10 = null;
      boolean var2 = mz.Y;
      int var10001 = (com.larpclient.DecompiledValues.integer(this.y));
      if (!var2) {
         var10001 = this.y ? 4 : 0;
      }

      int var3 = this.L - var10001 - (this.P - this.g);
      this.N = Math.clamp(this.N, 0, Math.max(0, var3));
      pz var10000 = this;
      if (!var2) {
         if (!this.h) {
            this.M.r(this.N);
            this.h = true;
         }

         var10000 = this;
      }

      int var4 = (int)Math.round(var10000.M.L(this.N, 150));
      int var5 = this.g - var4 + var1;

      for (ab var7 : this.o) {
         label60: {
            boolean var9 = var7.C;
            if (!var2) {
               if (!var7.C) {
                  break label60;
               }

               var9 = this.O(var7);
            }

            label61: {
               if (!var2) {
                  if (var9) {
                     break label60;
                  }

                  var10 = var7;
                  if (var2) {
                     break label61;
                  }

                  var7.p += var5;
                  var9 = var7 instanceof ac;
               }

               if (!var9) {
                  break label60;
               }

               var10 = var7;
            }

            ac var8 = (ac)var10;
            var8.t(this.d.top() + 12, this.P);
         }

         if (var2) {
            break;
         }
      }
   }

   protected boolean componentShown(ab var1) {
      boolean var2 = mz.Y;
      ab var10000 = var1;
      if (!var2) {
         if (var1 instanceof ac var4) {
            return var4.Q();
         }

         var10000 = var1;
      }

      boolean var5 = var10000 instanceof a0;
      if (!var2) {
         if (var5) {
            a0 var3 = (a0)var1;
            boolean var6 = var3.M();
            if (var2) {
               return var6;
            }

            if (!var6) {
               return false;
            }
         }

         var5 = true;
      }

      return var5;
   }

   protected boolean layoutCustomContent() {
      return false;
   }

   protected boolean contentShown() {
      return true;
   }

   protected boolean showTitle() {
      return true;
   }

   protected int titleX() {
      return this.d.contentX() + 8;
   }

   protected int titleY() {
      return this.d.bodyTop() + 8;
   }

   protected void renderExtra(GuiGraphicsExtractor var1, int var2, int var3) {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      int var47 = 0;
      pz var42 = null;
      ab var48 = null;
      boolean var5 = mz.Y;
      pz var10000 = this;
      if (!var5) {
         if (!this.horizontalInput(var2)) {
            var2 = -1;
         }

         var10000 = this;
      }

      if (!var5) {
         if (var10000.y != this.Y) {
            this.I();
            this.Y = this.y;
         }

         this.layout();
         var10000 = this;
      }

      Iterator var6 = var10000.j.iterator();

      label573: {
         label572:
         while (true) {
            if (var6.hasNext()) {
               Object var40 = var6.next();
               if (!var5) {
                  label577: {
                     am var7;
                     label578: {
                        var7 = (am)var40;
                        boolean var41 = var7.D;
                        if (!var5) {
                           if (!var7.D) {
                              if (!var5) {
                                 continue;
                              }
                              break label577;
                           }

                           var42 = this;
                           if (var5) {
                              break label578;
                           }

                           var41 = this.A;
                        }

                        if (!var41) {
                           this.Q.r(var7.H);
                           this.l.r(var7.y);
                           this.A = true;
                        }

                        var42 = this;
                     }

                     int var8 = (int)Math.round(var42.Q.L(var7.H, 200));
                     int var9 = (int)Math.round(this.l.L(var7.y, 200));
                     byte var43 = (byte)(com.larpclient.DecompiledValues.byteValue(mk.Q()));
                     int var10 = !var5 ? (var43 != 0 ? mk.M(var8, mk.l) : gb.n(mk.a, 0.75)) : gb.n(var43, 0.75);
                     hm.B(var1, var8 + 7, var7.p + var7.x, Math.max(1, var9 - 14), 2.0F, 1.0F, 4.0F, gb.n(var10, 0.45));
                     hm.O(var1, var8 + 7, var7.p + var7.x, Math.max(1, var9 - 14), 2, 1, var10);
                     if (!var5) {
                        continue;
                     }
                  }

                  var6 = this.j.iterator();
               } else {
                  am var27 = (am)var40;
                  if (var5) {
                     break;
                  }

                  int var10002 = (com.larpclient.DecompiledValues.integer(this.y));
                  if (!var5) {
                     var10002 = this.y ? -1 : var2;
                  }

                  var27.render(var1, var10002, var3);
                  if (var5) {
                     var10000 = this;
                     if (var5) {
                        break label573;
                     }

                     if (this.showTitle()) {
                        ri.W(var1, ri.m(this.q, Math.max(1, this.a - this.titleX() - 32), ri.r.l), this.titleX(), this.titleY(), mk.a, ri.r.l);
                     }
                     break;
                  }
               }
            }

            for (am var28 : this.j) {
               if (var5) {
                  break label572;
               }

               int var53 = (com.larpclient.DecompiledValues.integer(this.y));
               if (!var5) {
                  var53 = this.y ? -1 : var2;
               }

               var28.render(var1, var53, var3);
               if (var5) {
                  var10000 = this;
                  if (var5) {
                     break label573;
                  }

                  if (this.showTitle()) {
                     ri.W(var1, ri.m(this.q, Math.max(1, this.a - this.titleX() - 32), ri.r.l), this.titleX(), this.titleY(), mk.a, ri.r.l);
                  }
                  break label572;
               }
            }

            var10000 = this;
            if (var5) {
               break label573;
            }

            if (this.showTitle()) {
               ri.W(var1, ri.m(this.q, Math.max(1, this.a - this.titleX() - 32), ri.r.l), this.titleX(), this.titleY(), mk.a, ri.r.l);
            }
            break;
         }

         var10000 = this;
      }

      int var54 = (com.larpclient.DecompiledValues.integer(this.y));
      if (!var5) {
         var54 = this.y ? -1 : var2;
      }

      var10000.renderExtra(var1, var54, var3);
      if (!var5) {
         if (this.y) {
            this.n(var1, var2, var3);
         }

         var1.enableScissor(this.f, this.g, this.a, this.P);
      }

      boolean var18 = false /* VF: Semaphore variable */;

      label507: {
         try {
            label582: {
               var18 = true;
               g5 var25 = g5.C(this.revealAmount());

               try {
                  var10000 = this;
                  if (!var5) {
                     if (this.contentShown()) {
                        this.Q(var1);
                     }

                     var10000 = this;
                  }

                  for (ab var31 : var10000.o) {
                     if (var5) {
                        var18 = false;
                        break label507;
                     }

                     label585: {
                        int var46 = (com.larpclient.DecompiledValues.integer(this.contentShown()));
                        if (!var5) {
                           if (var46 == 0) {
                              break label585;
                           }

                           var46 = (com.larpclient.DecompiledValues.integer(var31.C));
                        }

                        if (!var5) {
                           if (var46 == 0) {
                              break label585;
                           }

                           var46 = (com.larpclient.DecompiledValues.integer(this.O(var31)));
                        }

                        label586: {
                           int var10001;
                           label587: {
                              if (!var5) {
                                 if (var46 != 0) {
                                    break label585;
                                 }

                                 var47 = var31.p;
                                 var10001 = var31.x;
                                 if (var5) {
                                    break label587;
                                 }

                                 var46 = var31.p + var31.x;
                              }

                              if (var46 <= this.g) {
                                 break label585;
                              }

                              var48 = var31;
                              if (var5) {
                                 break label586;
                              }

                              var47 = var31.p;
                              var10001 = this.P;
                           }

                           if (var47 >= var10001) {
                              break label585;
                           }

                           var48 = var31;
                        }

                        label470: {
                           label589: {
                              var54 = var3;
                              if (!var5) {
                                 if (var3 < this.g) {
                                    break label589;
                                 }

                                 var54 = var3;
                              }

                              if (var5) {
                                 break label470;
                              }

                              if (var54 < this.P) {
                                 var54 = var2;
                                 break label470;
                              }
                           }

                           var54 = -1;
                        }

                        var48.render(var1, var54, var3);
                     }

                     if (var5) {
                        break;
                     }
                  }
               } catch (Throwable var23) {
                  if (!var5 && var25 != null) {
                     try {
                        var25.close();
                     } catch (Throwable var20) {
                        var23.addSuppressed(var20);
                     }
                  }

                  throw var23;
               }

               g5 var49 = var25;
               if (!var5) {
                  if (var25 == null) {
                     var18 = false;
                     break label582;
                  }

                  var49 = var25;
               }

               var49.close();
               var18 = false;
            }
         } finally {
            if (var18) {
               var1.disableScissor();
            }
         }

         var1.disableScissor();
      }

      int var26 = this.P - this.g;
      var10000 = this;
      if (!var5) {
         if (this.contentShown()) {
            int var52 = this.a - 3;
            var54 = this.g;
            int var10003 = Math.max(1, var26);
            int var10005 = (com.larpclient.DecompiledValues.integer(this.y));
            if (!var5) {
               var10005 = this.y ? 4 : 0;
            }

            hm.R(var1, var52, var54, var10003, this.L - var10005, (int)Math.round(this.M.r()));
         }

         var10000 = this;
      }

      if (!var5) {
         label423:
         if (var10000.y) {
            g5 var30;
            label610: {
               Throwable var32;
               label440: {
                  var30 = g5.C(this.revealAmount());
                  if (!var5) {
                     try {
                        if (this.L - 4 > var26) {
                           int var33 = gb.b(mk.G, 1.2);
                           if (this.N > 0) {
                              hm.O(var1, this.W + 14, this.g - 1, this.e - 28, 1, 0, var33);
                           }

                           hm.O(var1, this.W + 14, this.P, this.e - 28, 1, 0, var33);
                        }

                        this.I.render(var1, var2, var3);
                     } catch (Throwable var22) {
                        var32 = var22;
                        if (var5) {
                           throw var22;
                        }
                        break label440;
                     }
                  }

                  try {
                     Iterator var34 = this.H.iterator();

                     while (true) {
                        if (!var34.hasNext()) {
                           break label610;
                        }

                        am var35 = (am)var34.next();
                        if (var5) {
                           break label423;
                        }

                        var35.render(var1, var2, var3);
                        if (var5) {
                           break label610;
                        }
                     }
                  } catch (Throwable var21) {
                     var32 = var21;
                     if (var5) {
                        throw var21;
                     }
                  }
               }

               if (var30 != null) {
                  try {
                     var30.close();
                  } catch (Throwable var19) {
                     var32.addSuppressed(var19);
                  }
               }

               throw var32;
            }

            g5 var51 = var30;
            if (!var5) {
               if (var30 == null) {
                  break label423;
               }

               var51 = var30;
            }

            var51.close();
         }

         var10000 = this;
      }

      if (!var5) {
         if (!var10000.renderPopupInline()) {
            return;
         }

         var10000 = this;
      }

      var10000.v(var1, var2, var3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void n(GuiGraphicsExtractor var1, int var2, int var3) {
      java.lang.Object var14 = null;
      boolean var10000 = mz.Y;
      double var5 = this.revealAmount();
      hm.O(var1, this.d.contentX(), this.d.bodyTop(), this.d.right() - this.d.contentX(), this.d.bottom() - this.d.bodyTop(), mk.u, gb.b(-1728053248, var5));
      boolean var4 = var10000;
      bo.g(var1, this.W, this.S + 3, this.e, this.r, mk.u, 16.0F, gb.b(805306368, var5), gb.b(1342177280, var5));
      hm.H(var1, this.W, this.S, this.e, this.r, mk.u, gb.b(mk.h, var5), 0.0);
      g5 var7 = g5.C(var5);

      try {
         label70: {
            int var8 = this.S + 14;
            Iterator var9 = this.w.iterator();

            while (true) {
               if (var9.hasNext()) {
                  var14 = var9.next();
                  if (var4) {
                     break;
                  }

                  String var10 = (String)var14;
                  ri.W(var1, var10, this.W + 14, var8, mk.a, ri.r.l);
                  var8 += ri.r.l.p() + 3;
                  if (!var4) {
                     continue;
                  }

                  var8++;
                  var9 = this.K.iterator();
               } else {
                  var8++;
                  var9 = this.K.iterator();
               }

               if (!var9.hasNext()) {
                  break label70;
               }

               var14 = var9.next();
               break;
            }

            while (true) {
               String var13 = (String)var14;
               if (var4) {
                  return;
               }

               ri.W(var1, var13, this.W + 14, var8, mk.D, ri.r.d);
               var8 += ri.r.d.p() + 3;
               if (var4 || !var9.hasNext()) {
                  break;
               }

               var14 = var9.next();
            }
         }
      } catch (Throwable var12) {
         if (!var4 && var7 != null) {
            try {
               var7.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      g5 var15 = var7;
      if (!var4) {
         if (var7 == null) {
            return;
         }

         var15 = var7;
      }

      var15.close();
   }

   private boolean i(double var1, double var3) {
      int var8 = 0;
      double var10001 = 0;
      boolean var5;
      double var6;
      pz var9;
      label60: {
         label61: {
            label62: {
               var5 = mz.Y;
               boolean var10000 = this.y;
               if (!var5) {
                  if (!this.y) {
                     return false;
                  }

                  var6 = var1;
                  var10001 = var3;
                  if (var5) {
                     break label62;
                  }

                  var10000 = qo.T(var1, var3, this.W, this.S, this.e, this.r);
               }

               if (var10000) {
                  return false;
               }

               var6 = var1;
               var8 = this.d.contentX();
               if (var5) {
                  break label61;
               }

               var10001 = var8;
            }

            if (!(var6 >= var10001)) {
               return false;
            }

            var6 = var1;
            var9 = this;
            if (var5) {
               break label60;
            }

            var8 = this.d.right();
         }

         if (!(var6 < var8)) {
            return false;
         }

         var6 = var3;
         var9 = this;
      }

      int var10 = var9.d.top();
      if (!var5) {
         if (!(var6 >= var10)) {
            return false;
         }

         var6 = var3;
         var10 = this.d.bottom();
      }

      double var11;
      int var7 = (var11 = var6 - var10) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      return (boolean)(var5 ? (var7 != 0) : var7 < 0);
   }

   protected boolean renderPopupInline() {
      return true;
   }

   final void v(GuiGraphicsExtractor var1, int var2, int var3) {
      boolean var10000 = mz.Y;
      ac var5 = this.b();
      boolean var4 = var10000;
      ac var6 = var5;
      if (!var4) {
         if (var5 == null) {
            return;
         }

         var6 = var5;
      }

      byte var10002 = (byte)(com.larpclient.DecompiledValues.byteValue(this.horizontalInput(var2)));
      if (!var4) {
         var10002 = (byte)(var10002 != 0 ? var2 : -1);
      }

      var6.s(var1, var10002, var3);
   }

   private ac b() {
      boolean var10000 = mz.Y;
      Iterator var2 = this.o.iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         label37: {
            ab var3 = (ab)var2.next();
            ab var5 = var3;
            if (!var1) {
               if (!(var3 instanceof ac)) {
                  break label37;
               }

               var5 = var3;
            }

            ac var4 = (ac)var5;
            if (var1) {
               return var4;
            }

            if (var4.y()) {
               return var4;
            }
         }

         if (var1) {
            break;
         }
      }

      return null;
   }

   @Override
   protected boolean accepts(ab var1, double var2, double var4) {
      double var9 = 0;
      boolean var6 = mz.Y;
      pz var10000 = this;
      if (!var6) {
         if (!this.horizontalInput(var2)) {
            return false;
         }

         var10000 = this;
      }

      if (!var6) {
         if (!var10000.accepts(var1, var2, var4)) {
            return false;
         }

         var10000 = this;
      }

      label89:
      if (!var6) {
         if (var10000.y) {
            var10000 = this;
            if (var6) {
               break label89;
            }

            if (!this.o.contains(var1)) {
               return false;
            }
         }

         var10000 = this;
      }

      if (!var6) {
         if (var10000.O(var1)) {
            return this.y;
         }

         var10000 = this;
      }

      byte var7 = (byte)(com.larpclient.DecompiledValues.byteValue(var10000.o.contains(var1)));
      if (!var6) {
         if (var7 != 0) {
            label97: {
               int var10001;
               label98: {
                  byte var8 = (byte)(com.larpclient.DecompiledValues.byteValue(this.contentShown()));
                  if (!var6) {
                     if (var8 == 0) {
                        return false;
                     }

                     var9 = var4;
                     var10001 = this.g;
                     if (var6) {
                        break label98;
                     }

                     double var11;
                     var8 = (byte)((var11 = var4 - this.g) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1));
                  }

                  if (var8 < 0) {
                     return false;
                  }

                  var9 = var4;
                  if (var6) {
                     break label97;
                  }

                  var10001 = this.P;
               }

               if (!(var9 < var10001)) {
                  return false;
               }

               var9 = var2;
            }

            double var10 = this.f;
            if (!var6) {
               if (!(var9 >= var10)) {
                  return false;
               }

               var9 = var2;
               var10 = this.a;
            }

            double var12;
            int var13 = (var12 = var9 - var10) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            if (var6) {
               return com.larpclient.DecompiledValues.bool(var13);
            }

            if (var13 >= 0) {
               return false;
            }
         }

         var7 = 1;
      }

      return com.larpclient.DecompiledValues.bool(var7);
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      pz var6 = null;
      ac var8 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      this.layout();
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);
      ac var4 = this.b();
      if (var4 != null) {
         label39: {
            label38: {
               var10000 = (com.larpclient.DecompiledValues.integer(this.horizontalInput(var1.x())));
               if (!var3) {
                  if ((var10000 == 0)) {
                     break label38;
                  }

                  var8 = var4;
                  if (var3) {
                     break label39;
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(var4.w(var1.x(), var1.y())));
               }

               if (com.larpclient.DecompiledValues.bool(var10000)) {
                  var4.l(var1.x(), var1.y(), gk.z(var1));
                  this.G = var4;
                  if (!var3) {
                     return true;
                  }
               }
            }

            var8 = var4;
         }

         var8.b();
         return true;
      } else {
         var10000 = gk.z(var1);
         if (!var3) {
            MouseButtonEvent var10001;
            label55: {
               label54: {
                  if (var10000 == 0) {
                     var6 = this;
                     var10001 = var1;
                     if (var3) {
                        break label55;
                     }

                     if (this.i(var1.x(), var1.y())) {
                        var6 = this;
                        if (var3) {
                           break label54;
                        }

                        if (this.horizontalInput(var1.x())) {
                           var6 = this;
                           if (var3) {
                              break label54;
                           }

                           if (this.o.stream().noneMatch(var0 -> var0 instanceof a_)) {
                              this.dismissDialog();
                              return true;
                           }
                        }
                     }
                  }

                  var6 = this;
               }

               var10001 = var1;
            }

            var10000 = (var6.mouseClicked(var10001, var2) ? 1 : 0);
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      ac var10 = this.b();
      boolean var9 = com.larpclient.DecompiledValues.bool(var10000);
      if (var10 != null) {
         var10000 = (com.larpclient.DecompiledValues.integer(this.horizontalInput(var1)));
         if (!var9) {
            if (com.larpclient.DecompiledValues.bool(var10000)) {
               var10000 = (com.larpclient.DecompiledValues.integer(var10.w(var1, var3)));
               if (var9) {
                  return com.larpclient.DecompiledValues.bool(var10000);
               }

               if (com.larpclient.DecompiledValues.bool(var10000)) {
                  var10.V(var7);
               }
            }

            var10000 = (com.larpclient.DecompiledValues.bool(1) ? 1 : 0);
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      } else {
         var10000 = (com.larpclient.DecompiledValues.integer(this.horizontalInput(var1)));
         if (!var9) {
            if (var10000 != 0) {
               var10000 = (com.larpclient.DecompiledValues.integer(this.contentShown()));
               if (var9) {
                  return com.larpclient.DecompiledValues.bool(var10000);
               }

               if (var10000 != 0) {
                  double var14;
                  var10000 = (var14 = var1 - this.f) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                  if (var9) {
                     return com.larpclient.DecompiledValues.bool(var10000);
                  }

                  if (var10000 >= 0) {
                     double var15;
                     var10000 = (var15 = var1 - this.a) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                     if (var9) {
                        return com.larpclient.DecompiledValues.bool(var10000);
                     }

                     if (var10000 < 0) {
                        double var16;
                        var10000 = (var16 = var3 - this.g) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
                        if (var9) {
                           return com.larpclient.DecompiledValues.bool(var10000);
                        }

                        label50:
                        if (var10000 >= 0) {
                           double var17;
                           var10000 = (var17 = var3 - this.P) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                           if (!var9) {
                              if (var10000 >= 0) {
                                 break label50;
                              }

                              this.N -= (int)(var7 * 27.0);
                              this.layout();
                              var10000 = 1;
                           }

                           return com.larpclient.DecompiledValues.bool(var10000);
                        }
                     }
                  }
               }
            }

            var10000 = (byte)0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }
   }

   @Override
   protected void focusChanged(ab var1) {
      boolean var2 = mz.Y;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.o.contains(var1)));
      if (!var2) {
         if (var10000 == 0) {
            return;
         }

         var10000 = var1.p;
      }

      label24: {
         pz var10001 = this;
         if (!var2) {
            if (var10000 < this.g) {
               this.N = this.N - (this.g - var1.p);
               if (!var2) {
                  break label24;
               }
            }

            var10000 = var1.p + var1.x;
            var10001 = this;
         }

         if (var10000 > var10001.P) {
            this.N = this.N + (var1.p + var1.x - this.P);
         }
      }

      this.M.r(this.N);
      this.layout();
   }

   protected void m(ab var1) {
      this.k = var1;
      var1.G = var1.S = true;
   }

   protected boolean horizontalInput(double var1) {
      return true;
   }

   List<ab> G() {
      pz var4 = null;
      return this.s.stream().filter(var1 -> {
         boolean var2 = mz.Y;
         ab var10000 = var1;
         if (!var2) {
            if (!var1.C) {
               return false;
            }

            var10000 = var1;
         }

         label56: {
            boolean var3 = var10000.J;
            if (!var2) {
               if (!var10000.J) {
                  return false;
               }

               var4 = this;
               if (var2) {
                  break label56;
               }

               var3 = this.o.contains(var1);
            }

            if (var3) {
               var4 = this;
               if (var2) {
                  break label56;
               }

               if (!this.contentShown()) {
                  return false;
               }
            }

            var4 = this;
         }

         if (var2) {
            return var4.y;
         }

         if (!var4.y) {
            return true;
         }

         boolean var5 = this.o.contains(var1);
         return var2 ? var5 : var5;
      }).toList();
   }

   ab d() {
      return this.k;
   }

   void R() {
      boolean var1 = mz.Y;
      pz var10000 = this;
      if (!var1) {
         if (this.k != null) {
            this.k.blur();
         }

         var10000 = this;
      }

      var10000.k = this.G = null;
   }

   void S(ab var1) {
      this.m(var1);
      this.focusChanged(var1);
   }

   void suspend() {
      this.i();
   }

   String helpText(int var1, int var2) {
      boolean var3 = mz.Y;
      pz var10000 = this;
      if (!var3) {
         if (this.y) {
            return "";
         }

         var10000 = this;
      }

      ab var5 = var10000.k;
      int var9 = (com.larpclient.DecompiledValues.integer(var5 instanceof ac));
      if (!var3) {
         label74: {
            if (var9 != 0) {
               ac var4 = (ac)var5;
               var10000 = this;
               if (var3) {
                  break label74;
               }

               if (this.k.S) {
                  return var4.O();
               }
            }

            var10000 = this;
         }

         var9 = (com.larpclient.DecompiledValues.integer(var10000.horizontalInput(var1)));
      }

      if (!var3) {
         if (var9 == 0) {
            return "";
         }

         var9 = var2;
      }

      pz var10001 = this;
      if (!var3) {
         if (var9 < this.g) {
            return "";
         }

         var9 = var2;
         var10001 = this;
      }

      if (var9 < var10001.P) {
         for (ab var11 : this.o) {
            label83: {
               if (!var3) {
                  var5 = var11;
                  if (!(var5 instanceof ac)) {
                     break label83;
                  }

                  var11 = var5;
               }

               ac var6 = (ac)var11;
               if (var3) {
                  return var6.O();
               }

               if (var6.contains(var1, var2)) {
                  return var6.O();
               }
            }

            if (var3) {
               break;
            }
         }

         return "";
      } else {
         return "";
      }
   }

   boolean Y() {
      boolean var1 = mz.Y;
      boolean var10000 = this.y;
      if (!var1) {
         var10000 = this.y || this.b() != null;
      }

      return var10000;
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      ac var8;
      label56: {
         boolean var10000 = mz.Y;
         ac var3 = this.b();
         boolean var2 = var10000;
         int var7 = gk.t(var1);
         if (!var2) {
            if (var7 == 256) {
               var8 = var3;
               if (var2) {
                  break label56;
               }

               if (var3 != null) {
                  var8 = var3;
                  break label56;
               }
            }

            var7 = gk.t(var1);
         }

         if (!var2) {
            if (var7 == 258) {
               List var4 = this.G();
               int var9 = var1.modifiers();
               if (!var2) {
                  var9 = (var9 & 1) != 0 ? -1 : 1;
               }

               int var5 = var9;
               int var10;
               if (this.k == null) {
                  var10 = var5;
                  if (!var2) {
                     var10 = var5 > 0 ? -1 : 0;
                  }
               } else {
                  var10 = var4.indexOf(this.k);
               }

               int var6 = var10;
               this.R();
               boolean var11 = var4.isEmpty();
               if (!var2) {
                  if (!var11) {
                     this.S((ab)var4.get(Math.floorMod(var6 + var5, var4.size())));
                  }

                  var11 = true;
               }

               return var11;
            }

            var7 = (com.larpclient.DecompiledValues.integer(super.keyPressed(var1)));
         }

         return com.larpclient.DecompiledValues.bool(var7);
      }

      var8.b();
      return true;
   }

   public void onClose() {
      this.x.onClose();
   }

   static List<String> v(String var0, int var1, ToIntFunction<String> var2) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      ArrayList var4 = new ArrayList();
      boolean var3 = com.larpclient.DecompiledValues.bool(var10000);

      for (String var8 : var0.split("\n", -1)) {
         String var9 = var8;

         label64:
         while (true) {
            label62:
            if (!var9.isEmpty()) {
               ToIntFunction var12 = var2;

               int var10;
               label59:
               while (true) {
                  var10000 = var12.applyAsInt(var9);
                  if (var3 || var3) {
                     break label64;
                  }

                  if (var10000 <= var1) {
                     break label62;
                  }

                  var10 = var9.length();

                  while (var10 > Character.charCount(var9.codePointAt(0))) {
                     var12 = var2;
                     if (var3) {
                        continue label59;
                     }

                     var10000 = var2.applyAsInt(var9.substring(0, var10));
                     if (var3) {
                        break label59;
                     }

                     if (var10000 <= var1) {
                        break;
                     }

                     var10 = var9.offsetByCodePoints(var10, -1);
                     if (var3) {
                        break;
                     }
                  }

                  var10000 = var9.lastIndexOf(32, var10 - 1);
                  break;
               }

               int var11 = var10000;
               if (!var3) {
                  if (var11 > 0) {
                     var10 = var11 + 1;
                  }

                  var4.add(var9.substring(0, var10));
                  var9 = var9.substring(var10);
               }

               if (!var3) {
                  continue;
               }
            }

            var4.add(var9);
            break;
         }

         if (var3) {
            break;
         }
      }

      return var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class s extends ab {
      private final Supplier<String> K;
      private List<String> E = List.of();
      private int w = -1;
      private String k;
      private final String T;
      private final IntSupplier U;

      s(String var1) {
         this(() -> var1);
      }

      s(Supplier<String> var1) {
         this(var1, () -> mk.D);
      }

      s(Supplier<String> var1, IntSupplier var2) {
         this(null, var1, var2);
      }

      s(String var1, Supplier<String> var2) {
         this(var1, var2, () -> mk.D);
      }

      private s(String var1, Supplier<String> var2, IntSupplier var3) {
         this.T = var1;
         this.K = var2;
         this.U = var3;
         this.J = false;
      }

      void d() {
         boolean var1 = mz.Y;
         Object var10000 = this;
         if (!var1) {
            if (this.T != null) {
               return;
            }

            var10000 = this.K.get();
         }

         String var2 = (String)var10000;
         if (!var1) {
            if (this.w == this.y && var2.equals(this.k)) {
               return;
            }

            this.w = this.y;
            this.k = var2;
            this.E = pz.v(var2, this.y - 8, ri::J);
            this.x = Math.max(22, this.E.size() * 12 + 6);
         }
      }

      @Override
      public void render(GuiGraphicsExtractor var1, int var2, int var3) {
         boolean var4 = mz.Y;
         Object var10000 = this;
         if (!var4) {
            if (this.T == null) {
               int var7 = 0;

               while (var7 < this.E.size()) {
                  ri.N(var1, this.E.get(var7), this.H + 4, this.p + 4 + var7 * 12, this.U.getAsInt());
                  var7++;
                  if (var4) {
                     break;
                  }
               }

               return;
            }

            var10000 = this.K.get();
         }

         String var5 = ri.G((String)var10000, Math.max(1, this.y * 2 / 3));
         int var6 = ri.J(var5);
         ri.N(var1, ri.G(this.T, Math.max(1, this.y - var6 - 20)), this.H + 4, this.p + 7, mk.a);
         ri.N(var1, var5, this.H + this.y - 4 - var6, this.p + 7, this.U.getAsInt());
      }
   }

   private static final class t extends ab {
      t() {
         this.J = false;
         this.x = 5;
      }

      @Override
      public void render(GuiGraphicsExtractor var1, int var2, int var3) {
         hm.O(var1, this.H, this.p + 2, Math.max(1, this.y), 1, 0, gb.b(mk.G, 1.2));
      }
   }

   interface u {
      int tileColumns(int var1);

      int tileHeight(int var1);
   }
}
