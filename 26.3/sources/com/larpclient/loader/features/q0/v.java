package com.larpclient.loader.features.q0;

import com.larpclient.gw;
import com.larpclient.r7;
import com.larpclient.loader.features.q0.t.x;
import com.larpclient.mixin.bot.BotDialogAccessor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.dialog.DialogScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.dialog.ActionButton;
import net.minecraft.server.dialog.CommonDialogData;
import net.minecraft.server.dialog.ConfirmationDialog;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.server.dialog.MultiActionDialog;
import net.minecraft.server.dialog.body.DialogBody;
import net.minecraft.server.dialog.body.ItemBody;
import net.minecraft.server.dialog.body.PlainMessage;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.ItemLore;

public final class v {
   public static final int A = 100;
   public static final int w = 3;
   public static final int H = 60;
   public static final int j = 100;
   public static final int y = 12;
   public static final int l = 5;
   public static final int u = 192;
   public static final int R = 16;
   public static final int h = 6;
   public static final int v = 3;
   private static  List<String> T;
   private final String Y;
   private v.d J = ((v.d)null).c;
   private v.k g = ((v.k)null).i;
   private t$k s;
   private int O;
   private int f;
   private int o;
   private int K;
   private int k;
   private int i;
   private int d;
   private int F = -1000;
   private int r;
   private int z;
   private long t;
   private long c;
   private long C;
   private int D = -1;
   private int B = -1;
   private int x;
   private com.larpclient.loader.features.q0.v.s G;
   private final Set<String> L = new HashSet<>();
   private String S = "";
   private boolean b;
   private boolean Z;
   private Item e;
   private String p = "";
   private long P = -1L;
   private boolean V;
   private boolean M;
   private final List<com.larpclient.loader.features.q0.v.s> Q = new ArrayList<>();
   private final List<com.larpclient.loader.features.q0.v.s> n = new ArrayList<>();
   private int a;
   private int q;
   private boolean W;
   private long I = -1L;
   private static  String[] m;
   private static  String[] E;

   v(String var1) {
      this.Y = var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void E(Component var0) {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      if (var0 != null) {
         List var2 = T;
         synchronized (T){} // $VF: monitorenter 
         if (!var1) {
            boolean var5 = false /* VF: Semaphore variable */;

            try {
               var5 = true;
               if (T.size() < 64) {
                  T.add(var0.getString());
               }

               // $VF: monitorexit
               var5 = false;
            } finally {
               if (var5) {
                  // $VF: monitorexit
               }
            }
         }
      }
   }

   public void n(t$k var1, int var2, long var3, long var5) {
      this.e = null;
      this.p = "";
      this.P = -1L;
      this.V = false;
      this.D(var1, var2, var3, var5);
   }

   public void L(Item var1, int var2, long var3, long var5, long var7) {
      this.e = var1;
      this.p = new ItemStack(var1).getHoverName().getString();
      this.P = var5;
      this.V = true;
      this.D(null, var2, var3 * 64L, var7);
   }

   private void D(t$k var1, int var2, long var3, long var5) {
      java.lang.String var13 = null;
      java.lang.String var14 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.s = var1;
      this.O = var2;
      boolean var7 = var10000;
      this.t = var3;
      this.c = var5;
      this.f = this.o = this.K = this.z = 0;
      this.C = 0L;
      this.L.clear();
      this.G = null;
      this.S = "";
      this.D = this.B = -1;
      v var11 = this;
      boolean var10001 = false;
      if (!var7) {
         this.Z = false;
         this.b = false;
         var11 = this;
         var10001 = this.e != null;
      }

      var11.M = var10001;
      this.W = false;
      this.Q.clear();
      this.n.clear();
      this.a = this.q = 0;
      this.I = -1L;
      synchronized (T) {
         T.clear();
      }

      v var12 = this;
      if (!var7) {
         this.J = ((v.d)null).t;
         this.U(((v.k)null).i);
         if (this.e != null) {
            String var15;
            Object[] var10002;
            Object[] var10003;
            byte var10004;
            label38: {
               var13 = this.Y;
               var14 = a(-8476, -4918);
               var10002 = new Object[]{var2, this.u(), null, null, null};
               var10003 = var10002;
               var10004 = 2;
               long var10005 = var3 / 64L;
               if (!var7) {
                  var10002[2] = com.larpclient.loader.features.q0.t.T(var10005);
                  var10003 = var10002;
                  var10004 = 3;
                  if (this.P < 0L) {
                     var15 = a(-8501, -10836);
                     break label38;
                  }

                  var10005 = this.P;
               }

               var15 = com.larpclient.loader.features.q0.t.T(var10005);
            }

            var10003[var10004] = var15;
            var10002[4] = com.larpclient.loader.features.q0.t.T(var5);
            gw.C(var13, var14, var10002);
            if (!var7) {
               return;
            }
         }

         var12 = this;
      }

      gw.C(var12.Y, a(-8465, 13066), new Object[]{var2, this.u(), com.larpclient.loader.features.q0.t.T(var3), com.larpclient.loader.features.q0.t.T(var5)});
   }

   public v.d B() {
      return this.J;
   }

   public int W() {
      return this.f;
   }

   public long X() {
      return this.C;
   }

   public String q() {
      return this.S;
   }

   public boolean L() {
      return this.b;
   }

   public boolean s() {
      return this.J == ((v.d)null).t;
   }

   public long W$J() {
      return this.I;
   }

   public void D(String var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      v var10000 = this;
      if (!var2) {
         if (this.J != ((v.d)null).t) {
            return;
         }

         var10000 = this;
      }

      var10000.u(((v.d)null).h, var1);
   }

   private void U(v.k var1) {
      this.g = var1;
      this.k = 0;
      this.i = 0;
      this.d = 0;
   }

   private String u() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      v var10000 = this;
      if (!var1) {
         if (this.e != null) {
            return this.p;
         }

         var10000 = this;
      }

      return var10000.s == t$k.I ? a(-8452, -16405) : a(-8453, -22569);
   }

   private String p() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      v var10000 = this;
      if (!var1) {
         if (this.e != null) {
            return com.larpclient.loader.features.q0.t.F(this.p);
         }

         var10000 = this;
      }

      return com.larpclient.loader.features.q0.t.V(var10000.s);
   }

   public v.d v() {
      String var15 = null;
      int var17 = 0;
      int var21 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      v var10000 = this;
      if (!var1) {
         if (this.J == ((v.d)null).t) {
            Minecraft var2 = Minecraft.getInstance();
            Minecraft var10 = var2;
            if (!var1) {
               if (var2.player == null) {
                  return this.u(((v.d)null).h, a(-8470, -5362));
               }

               var10 = var2;
            }

            if (!var1) {
               if (var10.gameMode == null) {
                  return this.u(((v.d)null).h, a(-8470, -5362));
               }

               var10 = var2;
            }

            label255: {
               label256: {
                  if (!var1) {
                     if (var10.getConnection() == null) {
                        return this.u(((v.d)null).h, a(-8470, -5362));
                     }

                     var10000 = this;
                     if (var1) {
                        break label256;
                     }

                     this.r++;
                     this.k++;
                     var10 = var2;
                  }

                  if (var10.player.containerMenu.getCarried().isEmpty()) {
                     break label255;
                  }

                  var10000 = this;
               }

               label258: {
                  v.k var12 = var10000.g;
                  if (!var1) {
                     if (var10000.g == ((v.k)null).T) {
                        break label255;
                     }

                     var10000 = this;
                     if (var1) {
                        break label258;
                     }

                     var12 = this.g;
                  }

                  if (var12 == ((v.k)null).o) {
                     break label255;
                  }

                  var10000 = this;
               }

               if (var1) {
                  return var10000.u(((v.d)null).h, a(-8500, 21391));
               }

               if (var10000.r - this.F > 40) {
                  return this.u(((v.d)null).h, a(-8500, 21391));
               }
            }

            Screen var3;
            label207: {
               var3 = com.larpclient.loader.features.q0.y.D();
               Screen var14 = var3;
               if (!var1) {
                  if (var3 == null) {
                     var15 = "";
                     break label207;
                  }

                  var14 = var3;
               }

               var15 = var14.getTitle().getString();
            }

            String var4;
            AbstractContainerMenu var5;
            label201: {
               label260: {
                  var4 = var15;
                  var5 = var2.player.containerMenu;
                  AbstractContainerMenu var16 = var5;
                  if (!var1) {
                     if (!(var5 instanceof ChestMenu)) {
                        break label260;
                     }

                     var16 = var5;
                  }

                  ChestMenu var7 = (ChestMenu)var16;
                  var17 = var7.getRowCount();
                  if (!var1) {
                     if (var17 != 6) {
                        break label260;
                     }

                     var17 = com.larpclient.loader.features.q0.t.m(var4);
                  }

                  if (var1) {
                     break label201;
                  }

                  if (var17 > 0) {
                     var17 = 1;
                     break label201;
                  }
               }

               var17 = 0;
            }

            int var6 = var17;
            var10000 = this;
            if (!var1) {
               label291: {
                  label263: {
                     switch (this.g) {
                        case i:
                           this.o(var2, var3 != null, (var6 != 0));
                           if (!var1) {
                              break label291;
                           }
                        case c:
                        case l:
                           int var19 = var6;
                           if (!var1) {
                              if (var6 == 0) {
                                 Screen var25 = var3;
                                 if (!var1) {
                                    if (var3 != null) {
                                       if (var1) {
                                          return this.u(((v.d)null).h, "another menu opened: " + var4);
                                       }

                                       if (!this.Z) {
                                          return this.u(((v.d)null).h, "another menu opened: " + var4);
                                       }
                                    }

                                    var25 = var3;
                                 }

                                 if (!var1) {
                                    if (var25 == null) {
                                       if (var1) {
                                          return this.J;
                                       }

                                       if (this.k > 50) {
                                          this.U(((v.k)null).i);
                                          return this.J;
                                       }
                                    }

                                    var25 = var3;
                                 }

                                 if (var25 != null) {
                                    return this.u(((v.d)null).h, "an unexpected menu opened: " + var4);
                                 }

                                 return this.J;
                              }

                              var19 = (this.R(var5) ? 1 : 0);
                           }

                           if (!var1) {
                              if (var19 == 0) {
                                 return this.J;
                              }

                              var19 = com.larpclient.loader.features.q0.t.m(var4);
                           }

                           int var8;
                           label268: {
                              var8 = var19;
                              var10000 = this;
                              if (!var1) {
                                 if (this.g == ((v.k)null).l) {
                                    var21 = var8;
                                    if (var1) {
                                       break label263;
                                    }

                                    if (var8 <= this.B) {
                                       if (var1) {
                                          return this.J;
                                       }

                                       var21 = this.k;
                                       break label263;
                                    }
                                 }

                                 this.D = var5.containerId;
                                 var10000 = this;
                                 if (var1) {
                                    break label268;
                                 }

                                 this.B = var8;
                                 var10000 = this;
                              }

                              if (var10000.g == ((v.k)null).l) {
                                 this.U(((v.k)null).c);
                              }

                              var10000 = this;
                           }

                           var10000.B(var2, (ChestMenu)var5, var8);
                           if (!var1) {
                              break label291;
                           }
                        case T:
                           label165: {
                              Screen var23 = var3;
                              if (!var1) {
                                 if (!(var3 instanceof DialogScreen)) {
                                    break label165;
                                 }

                                 var23 = var3;
                              }

                              DialogScreen var9 = (DialogScreen)var23;
                              this.r(var2, var9, var4);
                              if (!var1) {
                                 break label291;
                              }
                           }

                           this.a(var2, var3 != null, (var6 != 0), var4, var5);
                           if (!var1) {
                              break label291;
                           }
                        case o:
                           break;
                        default:
                           break label291;
                     }

                     this.P(var2, (var6 != 0), var3 != null, var4);
                     break label291;
                  }

                  if (var21 > 100) {
                     return this.u(((v.d)null).h, a(-8475, -11112));
                  }

                  return this.J;
               }

               var10000 = this;
            }

            return var10000.J;
         }

         var10000 = this;
      }

      return var10000.J;
   }

   private void o(Minecraft var1, boolean var2, boolean var3) {
      v var5 = null;
      v var6 = null;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (var3 ? 1 : 0);
      if (!var4) {
         label66: {
            if (var3 != false) {
               var5 = this;
               if (var4) {
                  break label66;
               }

               if (this.Z) {
                  var5 = this;
                  if (var4) {
                     break label66;
                  }

                  if (!this.W) {
                     this.U(((v.k)null).c);
                     return;
                  }
               }
            }

            var5 = this;
         }

         var10000 = var5.k;
      }

      if (!var4) {
         if (var10000 == 1) {
            v var7 = this;
            if (!var4) {
               this.W = false;
               if (var2) {
                  var1.player.closeContainer();
               }

               var7 = this;
            }

            int var10001 = var7.o;
            if (!var4) {
               if (++var7.o > 12 + this.z) {
                  this.u(((v.d)null).h, "searched /ah " + this.o + " times without finishing");
                  return;
               }

               this.K = 0;
               var1.player.connection.sendCommand(this.p());
               var7 = this;
               var10001 = 1;
            }

            var7.Z = (var10001 != 0);
            gw.a(this.Y, a(-8454, 19631), new Object[]{this.p()});
            return;
         }

         var10000 = (var3 ? 1 : 0);
      }

      label72: {
         if (!var4) {
            if (var10000 != 0) {
               this.U(((v.k)null).c);
               return;
            }

            var6 = this;
            if (var4) {
               break label72;
            }

            var10000 = this.k;
         }

         if (var10000 <= 100) {
            return;
         }

         var6 = this;
      }

      var6.u(((v.d)null).h, a(-8458, -11015));
   }

   private boolean R(AbstractContainerMenu var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var3 = var1.containerId * 31 + var1.getStateId();
      boolean var2 = (var10000 != 0);
      int var4 = 0;

      while (true) {
         if (var4 < 54) {
            var10000 = var4;
            if (var2 || var2) {
               break;
            }

            if (var4 < var1.slots.size()) {
               ItemStack var5 = var1.getSlot(var4).getItem();
               var3 = 31 * var3 + ItemStack.hashItemAndComponents(var5) * 7 + var5.getCount();
               var4++;
               if (!var2) {
                  continue;
               }
            }
         }

         var10000 = var3;
         break;
      }

      if (!var2) {
         if (var10000 != this.d) {
            this.d = var3;
            this.i = 0;
            return false;
         }

         var10000 = ++this.i;
      }

      if (!var2) {
         var10000 = var10000 >= 3 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private void B(Minecraft var1, ChestMenu var2, int var3) {
      long var14 = 0;
      v var10002 = null;
      v var12 = null;
      com.larpclient.loader.features.q0.v.s var16 = null;
      v var17 = null;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = this.f;
      if (!var4) {
         if (this.f >= this.O) {
            this.u(((v.d)null).H, "");
            return;
         }

         var10000 = this.z;
      }

      label164: {
         if (!var4) {
            if (var10000 >= 192) {
               this.u(((v.d)null).H, a(-8472, -26151));
               return;
            }

            var12 = this;
            if (var4) {
               break label164;
            }

            var10000 = this.r - this.F;
         }

         if (var10000 < 6) {
            return;
         }

         var12 = this;
      }

      if (!var4) {
         if (var12.e == null) {
            if (d(var1) == 0) {
               this.u(this.f > 0 ? ((v.d)null).H : ((v.d)null).h, "no free hotbar slot for more " + this.u());
               return;
            }

            com.larpclient.loader.features.q0.v.s var5 = null;
            long var6 = Long.MAX_VALUE;
            int var8 = 0;

            label167: {
               while (true) {
                  if (var8 < 45) {
                     if (var4) {
                        break;
                     }

                     com.larpclient.loader.features.q0.v.s var9 = this.H(var2, var8, var3);
                     label113:
                     if (!var4) {
                        label140:
                        if (var9 != null) {
                           label172: {
                              boolean var13 = this.L.contains(Y(var9));
                              if (!var4) {
                                 if (var13) {
                                    break label140;
                                 }

                                 var14 = var9.price();
                                 if (var4) {
                                    break label172;
                                 }

                                 var13 = com.larpclient.loader.features.q0.t.p(var14, var9.count(), this.t);
                              }

                              if (!var13) {
                                 break label140;
                              }

                              var14 = this.c;
                           }

                           label174: {
                              long var19;
                              var10000 = (var19 = var14 - 0L) == 0L ? 0 : (var19 < 0L ? -1 : 1);
                              label126:
                              if (!var4) {
                                 if (var10000 >= 0) {
                                    long var20;
                                    var10000 = (var20 = this.C + var9.price() - this.c) == 0L ? 0 : (var20 < 0L ? -1 : 1);
                                    if (var4) {
                                       break label126;
                                    }

                                    if (var10000 > 0) {
                                       break label140;
                                    }
                                 }

                                 var16 = var9;
                                 if (var4) {
                                    break label174;
                                 }

                                 var10000 = var9.count();
                              }

                              if (var10000 > this.O - this.f + 63) {
                                 break label140;
                              }

                              var16 = var9;
                           }

                           long var10 = var16.price() * 64L / var9.count();
                           if (var4) {
                              break label113;
                           }

                           if (var10 < var6) {
                              var6 = var10;
                              var5 = var9;
                           }
                        }

                        var8++;
                     }

                     if (!var4) {
                        continue;
                     }
                  }

                  if (var5 != null) {
                     this.Z(var1, var2, var5, var3);
                     return;
                  }

                  var17 = this;
                  if (var4) {
                     break label167;
                  }

                  var8 = this.P(var2, com.larpclient.loader.features.q0.t.a.g);
                  break;
               }

               if (var8 >= 0) {
                  var17 = this;
                  if (var4) {
                     break label167;
                  }

                  if (++this.K <= 5) {
                     this.V(var1, var2, var8);
                     this.U(((v.k)null).l);
                     return;
                  }
               }

               var17 = this;
            }

            String var18;
            v.d var10001;
            label95: {
               var10001 = this.f > 0 ? ((v.d)null).H : ((v.d)null).h;
               var10002 = this;
               label94:
               if (!var4) {
                  if (this.c >= 0L) {
                     var10002 = this;
                     if (var4) {
                        break label94;
                     }

                     if (this.C > 0L) {
                        var18 = a(-8468, 22025);
                        break label95;
                     }
                  }

                  var10002 = this;
               }

               var18 = "no listing under the price limit (" + com.larpclient.loader.features.q0.t.T(var10002.t) + " per 64)";
            }

            var17.u(var10001, var18);
            return;
         }

         var12 = this;
      }

      var12.Q(var1, var2, var3);
   }

   private void Q(Minecraft var1, ChestMenu var2, int var3) {
      long var38 = 0;
      java.util.List<com.larpclient.loader.features.q0.v.s> var36 = null;
      java.lang.String var42 = null;
      v var26 = null;
      v var28 = null;
      ItemStack var30 = null;
      long var33 = 0;
      v var34 = null;
      long var37 = 0;
      v var40 = null;
      int var46 = 0;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var5 = this.V(var1);
      int var6 = Math.min(this.O - this.f, var5);
      boolean var4 = (var10000 != 0);
      var10000 = var6;
      if (!var4) {
         if (var6 <= 0) {
            this.u(this.f > 0 ? ((v.d)null).H : ((v.d)null).h, "no free inventory room for more " + this.u());
            return;
         }

         var10000 = this.P(var2, com.larpclient.loader.features.q0.t.a.g);
      }

      int var7 = var10000;
      int var25 = (this.M ? 1 : 0);
      if (!var4) {
         if (this.M) {
            long var18 = 0L;
            int var19 = 0;

            while (true) {
               if (var19 < 45) {
                  var30 = var2.getSlot(var19).getItem();
                  if (var4) {
                     break;
                  }

                  ItemStack var11 = var30;
                  if (!var11.isEmpty()) {
                     var18 = Math.max(var18, com.larpclient.loader.features.q0.t.r(g(var11)));
                  }

                  label328: {
                     com.larpclient.loader.features.q0.v.s var12 = this.H(var2, var19, var3);
                     com.larpclient.loader.features.q0.v.s var31 = var12;
                     if (!var4) {
                        if (var12 == null) {
                           break label328;
                        }

                        var31 = var12;
                     }

                     label253: {
                        label252: {
                           long var13 = (var31.price() + var12.count() - 1L) / var12.count();
                           v var32 = this;
                           if (!var4) {
                              if (this.I >= 0L) {
                                 var33 = var13;
                                 if (var4) {
                                    break label253;
                                 }

                                 if (var13 >= this.I) {
                                    break label252;
                                 }
                              }

                              var32 = this;
                           }

                           var32.I = var13;
                        }

                        var33 = var12.price();
                     }

                     label329: {
                        label330: {
                           label331: {
                              if (!var4) {
                                 if (!com.larpclient.loader.features.q0.t.p(var33, var12.count(), this.t)) {
                                    break label328;
                                 }

                                 var34 = this;
                                 if (var4) {
                                    break label331;
                                 }

                                 var33 = this.P;
                              }

                              if (var33 >= 0L) {
                                 long var50;
                                 var25 = (var50 = var12.price() - this.P) == 0L ? 0 : (var50 < 0L ? -1 : 1);
                                 if (var4) {
                                    break label330;
                                 }

                                 if (var25 > 0) {
                                    break label328;
                                 }
                              }

                              var34 = this;
                           }

                           var36 = var34.Q;
                           if (var4) {
                              break label329;
                           }

                           var25 = (((var34.Q.contains(var12) ? 1 : 0) != 0) ? 1 : 0);
                        }

                        if (var25 != 0) {
                           break label328;
                        }

                        var36 = this.Q;
                     }

                     var36.add(var12);
                  }

                  var19++;
                  if (!var4) {
                     continue;
                  }
               }

               var30 = new ItemStack(this.e);
               break;
            }

            var19 = var30.getMaxStackSize();
            long var21 = 0L;
            Iterator var22 = this.Q.iterator();

            while (true) {
               if (var22.hasNext()) {
                  com.larpclient.loader.features.q0.v.s var14 = (com.larpclient.loader.features.q0.v.s)var22.next();
                  var37 = var18;
                  if (var4) {
                     break;
                  }

                  label207: {
                     label334: {
                        if (!var4) {
                           if (var18 <= 0L) {
                              break label207;
                           }

                           var38 = var14.price();
                           if (var4) {
                              break label334;
                           }

                           var37 = var38 * var19;
                        }

                        if (var37 > var18 * var14.count()) {
                           break label207;
                        }

                        var38 = var21 + var14.count();
                     }

                     var21 = var38;
                  }

                  if (!var4) {
                     continue;
                  }
               }

               var37 = var21;
               break;
            }

            label192: {
               label336: {
                  long var51;
                  var25 = (var51 = var37 - var6) == 0L ? 0 : (var51 < 0L ? -1 : 1);
                  if (!var4) {
                     if (var25 >= 0) {
                        break label336;
                     }

                     var25 = var7;
                  }

                  if (!var4) {
                     if (var25 < 0) {
                        break label336;
                     }

                     var40 = this;
                     if (var4) {
                        break label192;
                     }

                     var25 = this.K;
                  }

                  if (var25 < 16) {
                     this.K++;
                     this.V(var1, var2, var7);
                     this.U(((v.k)null).l);
                     return;
                  }
               }

               this.M = false;
               this.q++;
               this.n.clear();
               var40 = this;
            }

            long var45;
            label177: {
               var45 = this.c;
               if (!var4) {
                  if (this.c < 0L) {
                     var45 = -1L;
                     break label177;
                  }

                  var45 = this.c;
               }

               var45 -= this.C;
            }

            var40.n.addAll(X(this.Q, var6, var5, var45));
            if (!var4) {
               if (this.n.isEmpty()) {
                  this.u(this.f > 0 ? ((v.d)null).H : ((v.d)null).h, this.l());
                  return;
               }

               this.a = 0;
            }

            long var23 = 0L;
            int var15 = 0;
            Iterator var16 = this.n.iterator();

            while (true) {
               if (var16.hasNext()) {
                  com.larpclient.loader.features.q0.v.s var17 = (com.larpclient.loader.features.q0.v.s)var16.next();
                  this.a = Math.max(this.a, var17.page());
                  if (var4) {
                     break;
                  }

                  var23 += var17.price();
                  var15 += var17.count();
                  if (!var4) {
                     continue;
                  }
               }

               String var43;
               String var48;
               Object[] var10002;
               Object[] var10003;
               label162: {
                  var42 = this.Y;
                  var43 = a(-8467, 4024);
                  var10002 = new Object[]{var3, this.u(), null, null, null, null, null, null, null};
                  var10003 = var10002;
                  var46 = 2;
                  v var10005 = this;
                  if (!var4) {
                     var10002[2] = this.Q.size();
                     var10003 = var10002;
                     var46 = 3;
                     if (this.I < 0L) {
                        var48 = a(-8503, 26731);
                        break label162;
                     }

                     var10005 = this;
                  }

                  var48 = com.larpclient.loader.features.q0.t.T(var10005.I);
               }

               var10003[var46] = var48;
               var10002[4] = var15;
               var10002[5] = com.larpclient.loader.features.q0.t.T(var23);
               var10002[6] = this.n.size();
               var10003 = var10002;
               byte var47 = 7;
               var48 = com.larpclient.loader.features.q0.t.T((var23 + var15 - 1L) / var15);
               if (!var4) {
                  var10002[7] = var48;
                  var10003 = var10002;
                  var47 = 8;
                  var48 = var15 < var6 ? "; " + var6 + " were needed, the budget covers no more" : "";
               }

               var10003[var47] = var48;
               gw.C(var42, var43, var10002);
               this.W = true;
               this.U(((v.k)null).i);
               break;
            }

            return;
         }

         var25 = 0;
      }

      int var8 = var25;

      com.larpclient.loader.features.q0.v.s var9;
      label339: {
         label321: {
            int var10;
            label320: {
               while (var8 < 45) {
                  var26 = this;
                  if (var4) {
                     break label321;
                  }

                  var9 = this.H(var2, var8, var3);
                  label316:
                  if (!var4) {
                     label314:
                     if (var9 != null) {
                        v var27 = this;
                        if (!var4) {
                           if (this.L.contains(Y(var9))) {
                              break label314;
                           }

                           var27 = this;
                        }

                        var10 = var27.P(var9);
                        if (var4) {
                           break label316;
                        }

                        if (var10 >= 0) {
                           var28 = this;
                           if (var4) {
                              break label339;
                           }

                           if (this.c < 0L) {
                              break label320;
                           }

                           var28 = this;
                           if (var4) {
                              break label339;
                           }

                           if (this.C + var9.price() <= this.c) {
                              break label320;
                           }
                        }
                     }

                     var8++;
                  }

                  if (var4) {
                     break;
                  }
               }

               var26 = this;
               break label321;
            }

            this.n.remove(var10);
            var28 = this;
            break label339;
         }

         label343: {
            int var10001;
            label285: {
               label344: {
                  if (!var4) {
                     if (!var26.n.isEmpty()) {
                        var25 = var7;
                        if (var4) {
                           break label344;
                        }

                        if (var7 >= 0) {
                           var25 = var3;
                           var10001 = this.a;
                           if (var4) {
                              break label285;
                           }

                           if (var3 < this.a + 1) {
                              var25 = this.K;
                              if (var4) {
                                 break label344;
                              }

                              if (this.K < 16) {
                                 this.K++;
                                 this.V(var1, var2, var7);
                                 this.U(((v.k)null).l);
                                 return;
                              }
                           }
                        }
                     }

                     var26 = this;
                  }

                  if (var4) {
                     break label343;
                  }

                  var25 = var26.q;
               }

               var10001 = 3;
            }

            if (var25 < var10001) {
               gw.C(this.Y, a(-8477, 12158), new Object[]{this.n.size(), this.u(), var6});
               this.M = true;
               this.Q.clear();
               this.n.clear();
               this.W = true;
               this.U(((v.k)null).i);
               return;
            }

            var26 = this;
         }

         var26.u(this.f > 0 ? ((v.d)null).H : ((v.d)null).h, "the listings kept changing; bought " + this.f + " of " + this.O);
         return;
      }

      var28.Z(var1, var2, var9, var3);
   }

   private String l() {
      java.lang.Object var3 = null;
      v var2 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      long var10000 = this.c;
      if (!var1) {
         label39: {
            if (this.c >= 0L) {
               var2 = this;
               if (var1) {
                  break label39;
               }

               if (this.C > 0L) {
                  return a(-8464, 28590);
               }
            }

            var2 = this;
         }

         var10000 = var2.t / 64L;
      }

      String var4;
      label33: {
         var3 = com.larpclient.loader.features.q0.t.T(var10000);
         v var10001 = this;
         if (!var1) {
            if (this.P < 0L) {
               var4 = "";
               break label33;
            }

            var10001 = this;
         }

         var4 = " and " + com.larpclient.loader.features.q0.t.T(var10001.P) + " per listing";
      }

      v var10002 = this;
      if (!var1) {
         if (this.I < 0L) {
            return "no listing under " + var3 + " per block" + var4 + "";
         }

         var10002 = this;
      }

      return "no listing under " + var3 + " per block" + var4 + " (the cheapest was " + com.larpclient.loader.features.q0.t.T(var10002.I) + " each)";
   }

   private int P(com.larpclient.loader.features.q0.v.s var1) {
      int var3 = 0;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;

      int var4;
      while (true) {
         if (var3 < this.n.size()) {
            label39: {
               com.larpclient.loader.features.q0.v.s var10000 = this.n.get(var3);
               if (!var2) {
                  var4 = var10000.count();
                  if (var2) {
                     break;
                  }

                  if (var4 != var1.count()) {
                     break label39;
                  }

                  var10000 = this.n.get(var3);
               }

               long var6;
               var4 = (var6 = var10000.price() - var1.price()) == 0L ? 0 : (var6 < 0L ? -1 : 1);
               if (var2) {
                  return var4;
               }

               if (var4 == 0) {
                  return var3;
               }
            }

            var3++;
            if (!var2) {
               continue;
            }
         }

         var4 = -1;
         break;
      }

      return var4;
   }

   private void Z(Minecraft var1, ChestMenu var2, com.larpclient.loader.features.q0.v.s var3, int var4) {
      this.G = var3;
      this.x = this.E(var1);
      this.V(var1, var2, var3.slot());
      gw.C(this.Y, a(-8462, -3568), new Object[]{var3.count(), this.u(), com.larpclient.loader.features.q0.t.T(var3.price()), var4, var3.slot()});
      this.U(((v.k)null).T);
   }

   public static List<com.larpclient.loader.features.q0.v.s> X(List<com.larpclient.loader.features.q0.v.s> param0, int param1, int param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q0/a.bP Z
      // 003: istore 5
      // 005: iload 1
      // 006: iload 2
      // 007: invokestatic java/lang/Math.min (II)I
      // 00a: iload 5
      // 00c: ifne 01f
      // 00f: istore 1
      // 010: iload 1
      // 011: ifle 022
      // 014: aload 0
      // 015: iload 5
      // 017: ifne 025
      // 01a: invokeinterface java/util/List.isEmpty ()Z 1
      // 01f: ifeq 026
      // 022: invokestatic java/util/List.of ()Ljava/util/List;
      // 025: areturn
      // 026: ldc2_w 2305843009213693951
      // 029: lstore 6
      // 02b: aload 0
      // 02c: invokeinterface java/util/List.size ()I 1
      // 031: istore 8
      // 033: iload 2
      // 034: bipush 1
      // 035: iadd
      // 036: newarray 11
      // 038: astore 9
      // 03a: aload 9
      // 03c: ldc2_w 2305843009213693951
      // 03f: invokestatic java/util/Arrays.fill ([JJ)V
      // 042: aload 9
      // 044: bipush 0
      // 045: lconst_0
      // 046: lastore
      // 047: iload 8
      // 049: iload 2
      // 04a: bipush 1
      // 04b: iadd
      // 04c: multianewarray 573 2
      // 050: astore 10
      // 052: bipush 0
      // 053: istore 11
      // 055: iload 11
      // 057: iload 8
      // 059: if_icmpge 108
      // 05c: aload 0
      // 05d: iload 11
      // 05f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 064: checkcast com/larpclient/loader/features/q0/v$s
      // 067: invokevirtual com/larpclient/loader/features/q0/v$s.count ()I
      // 06a: istore 12
      // 06c: iload 5
      // 06e: ifne 10b
      // 071: aload 0
      // 072: iload 11
      // 074: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 079: checkcast com/larpclient/loader/features/q0/v$s
      // 07c: invokevirtual com/larpclient/loader/features/q0/v$s.price ()J
      // 07f: lstore 13
      // 081: iload 5
      // 083: ifne 103
      // 086: iload 12
      // 088: ifle 100
      // 08b: iload 12
      // 08d: iload 5
      // 08f: ifne 09a
      // 092: iload 2
      // 093: if_icmpgt 100
      // 096: lload 13
      // 098: lconst_0
      // 099: lcmp
      // 09a: iload 5
      // 09c: ifne 0a6
      // 09f: ifgt 0a5
      // 0a2: goto 100
      // 0a5: iload 2
      // 0a6: istore 15
      // 0a8: iload 15
      // 0aa: iload 12
      // 0ac: if_icmplt 100
      // 0af: aload 9
      // 0b1: iload 15
      // 0b3: iload 5
      // 0b5: ifne 0d2
      // 0b8: iload 12
      // 0ba: isub
      // 0bb: laload
      // 0bc: iload 5
      // 0be: ifne 186
      // 0c1: ldc2_w 2305843009213693951
      // 0c4: lcmp
      // 0c5: ifne 0cb
      // 0c8: goto 0f8
      // 0cb: aload 9
      // 0cd: iload 15
      // 0cf: iload 12
      // 0d1: isub
      // 0d2: laload
      // 0d3: lload 13
      // 0d5: ladd
      // 0d6: lstore 16
      // 0d8: iload 5
      // 0da: ifne 0fb
      // 0dd: lload 16
      // 0df: aload 9
      // 0e1: iload 15
      // 0e3: laload
      // 0e4: lcmp
      // 0e5: ifge 0f8
      // 0e8: aload 9
      // 0ea: iload 15
      // 0ec: lload 16
      // 0ee: lastore
      // 0ef: aload 10
      // 0f1: iload 11
      // 0f3: aaload
      // 0f4: iload 15
      // 0f6: bipush 1
      // 0f7: bastore
      // 0f8: iinc 15 -1
      // 0fb: iload 5
      // 0fd: ifeq 0a8
      // 100: iinc 11 1
      // 103: iload 5
      // 105: ifeq 055
      // 108: bipush -1
      // 109: istore 11
      // 10b: iload 1
      // 10c: istore 12
      // 10e: iload 12
      // 110: iload 2
      // 111: if_icmpgt 16d
      // 114: aload 9
      // 116: iload 12
      // 118: laload
      // 119: iload 5
      // 11b: ifne 12b
      // 11e: ldc2_w 2305843009213693951
      // 121: iload 5
      // 123: ifne 18e
      // 126: lcmp
      // 127: ifge 165
      // 12a: lload 3
      // 12b: lconst_0
      // 12c: lcmp
      // 12d: iload 5
      // 12f: ifne 146
      // 132: iflt 144
      // 135: aload 9
      // 137: iload 12
      // 139: laload
      // 13a: lload 3
      // 13b: lcmp
      // 13c: iload 5
      // 13e: ifne 146
      // 141: ifgt 165
      // 144: iload 11
      // 146: iload 5
      // 148: ifne 163
      // 14b: iflt 161
      // 14e: aload 9
      // 150: iload 12
      // 152: laload
      // 153: aload 9
      // 155: iload 11
      // 157: laload
      // 158: lcmp
      // 159: iload 5
      // 15b: ifne 163
      // 15e: ifge 165
      // 161: iload 12
      // 163: istore 11
      // 165: iinc 12 1
      // 168: iload 5
      // 16a: ifeq 10e
      // 16d: iload 11
      // 16f: iload 5
      // 171: ifne 1c4
      // 174: ifge 1c2
      // 177: iload 1
      // 178: bipush 1
      // 179: isub
      // 17a: istore 12
      // 17c: iload 12
      // 17e: ifle 1c2
      // 181: aload 9
      // 183: iload 12
      // 185: laload
      // 186: iload 5
      // 188: ifne 198
      // 18b: ldc2_w 2305843009213693951
      // 18e: lcmp
      // 18f: iload 5
      // 191: ifne 1c4
      // 194: ifge 1ba
      // 197: lload 3
      // 198: lconst_0
      // 199: lcmp
      // 19a: iload 5
      // 19c: ifne 1b3
      // 19f: iflt 1b1
      // 1a2: aload 9
      // 1a4: iload 12
      // 1a6: laload
      // 1a7: lload 3
      // 1a8: lcmp
      // 1a9: iload 5
      // 1ab: ifne 1b3
      // 1ae: ifgt 1ba
      // 1b1: iload 12
      // 1b3: istore 11
      // 1b5: iload 5
      // 1b7: ifeq 1c2
      // 1ba: iinc 12 -1
      // 1bd: iload 5
      // 1bf: ifeq 17c
      // 1c2: iload 11
      // 1c4: ifge 1cb
      // 1c7: invokestatic java/util/List.of ()Ljava/util/List;
      // 1ca: areturn
      // 1cb: new java/util/ArrayList
      // 1ce: dup
      // 1cf: invokespecial java/util/ArrayList.<init> ()V
      // 1d2: astore 12
      // 1d4: iload 8
      // 1d6: bipush 1
      // 1d7: isub
      // 1d8: istore 13
      // 1da: iload 11
      // 1dc: istore 14
      // 1de: iload 13
      // 1e0: iflt 229
      // 1e3: iload 14
      // 1e5: iload 5
      // 1e7: ifne 1f5
      // 1ea: ifle 229
      // 1ed: aload 10
      // 1ef: iload 13
      // 1f1: aaload
      // 1f2: iload 14
      // 1f4: baload
      // 1f5: iload 5
      // 1f7: ifne 21f
      // 1fa: ifeq 221
      // 1fd: aload 12
      // 1ff: aload 0
      // 200: iload 13
      // 202: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 207: checkcast com/larpclient/loader/features/q0/v$s
      // 20a: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 20d: pop
      // 20e: iload 14
      // 210: aload 0
      // 211: iload 13
      // 213: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 218: checkcast com/larpclient/loader/features/q0/v$s
      // 21b: invokevirtual com/larpclient/loader/features/q0/v$s.count ()I
      // 21e: isub
      // 21f: istore 14
      // 221: iinc 13 -1
      // 224: iload 5
      // 226: ifeq 1de
      // 229: aload 12
      // 22b: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, com/larpclient/loader/features/q0/v$s.page ()I, (Lcom/larpclient/loader/features/q0/v$s;)I ]
      // 230: invokestatic java/util/Comparator.comparingInt (Ljava/util/function/ToIntFunction;)Ljava/util/Comparator;
      // 233: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, com/larpclient/loader/features/q0/v$s.slot ()I, (Lcom/larpclient/loader/features/q0/v$s;)I ]
      // 238: invokeinterface java/util/Comparator.thenComparingInt (Ljava/util/function/ToIntFunction;)Ljava/util/Comparator; 2
      // 23d: invokevirtual java/util/ArrayList.sort (Ljava/util/Comparator;)V
      // 240: aload 12
      // 242: areturn
   }

   private int V(Minecraft var1) {
      int var3 = new ItemStack(this.e).getMaxStackSize();
      int var4 = 0;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Inventory var5 = var1.player.getInventory();
      boolean var2 = (var10000 != 0);
      int var6 = 0;

      while (true) {
         if (var6 < 36) {
            ItemStack var7 = var5.getItem(var6);
            var10000 = (var7.isEmpty() ? 1 : 0);
            if (var2) {
               break;
            }

            label47: {
               if (!var2) {
                  if (var10000 != 0) {
                     var4 += var3;
                     if (!var2) {
                        break label47;
                     }
                  }

                  var10000 = (this.V(var7) ? 1 : 0);
               }

               if (!var2) {
                  if (var10000 == 0) {
                     break label47;
                  }

                  var10000 = (var7.getComponentsPatch().isEmpty() ? 1 : 0);
               }

               if (!var2) {
                  if (var10000 == 0) {
                     break label47;
                  }

                  var10000 = var4 + Math.max(0, var3 - var7.getCount());
               }

               var4 = var10000;
            }

            var6++;
            if (!var2) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   public com.larpclient.loader.features.q0.v.s H(ChestMenu var1, int var2, int var3) {
      ItemStack var4 = var1.getSlot(var2).getItem();
      if (!this.V(var4)) {
         return null;
      }

      long var5 = com.larpclient.loader.features.q0.t.r(g(var4));
      return var5 <= 0L ? null : new com.larpclient.loader.features.q0.v.s(var2, var4.getCount(), var5, var3);
   }

   private boolean V(ItemStack var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (var1.isEmpty() ? 1 : 0);
      if (!var2) {
         if ((var10000 == 0)) {
            v var4 = this;
            if (!var2) {
               if (this.e != null) {
                  ItemContainerContents var3 = (ItemContainerContents)var1.get(DataComponents.CONTAINER);
                  if (var1.is(this.e)) {
                     ItemContainerContents var7 = var3;
                     if (!var2) {
                        if (var3 == null) {
                           return true;
                        }

                        var7 = var3;
                     }

                     var10000 = (var7.nonEmptyItemCopyStream().findAny().isEmpty() ? 1 : 0);
                     if (var2) {
                        return var10000;
                     }

                     if (var10000 != 0) {
                        return true;
                     }
                  }

                  return false;
               }

               var4 = this;
            }

            if (var4.s != t$k.I) {
               return var1.is(Items.EXPERIENCE_BOTTLE);
            }

            ItemStack var5 = var1;
            if (!var2) {
               if (!var1.is(Items.FIREWORK_ROCKET)) {
                  return false;
               }

               var5 = var1;
            }

            if (!var2) {
               if (!r7.l(var5)) {
                  return false;
               }

               var5 = var1;
            }

            var10000 = r7.X(var5);
            if (var2) {
               return (var10000 != 0);
            }

            if (var10000 == 3) {
               return true;
            }

            return false;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private static List<String> g(ItemStack var0) {
      ArrayList var6 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      ItemLore var2 = (ItemLore)var0.get(DataComponents.LORE);
      boolean var1 = var10000;
      if (var2 == null) {
         return List.of();
      }

      ArrayList var3 = new ArrayList();
      Iterator var4 = var2.lines().iterator();

      while (true) {
         if (var4.hasNext()) {
            Component var5 = (Component)var4.next();
            var6 = var3;
            if (var1) {
               break;
            }

            var3.add(var5.getString());
            if (!var1) {
               continue;
            }
         }

         var6 = var3;
         break;
      }

      return var6;
   }

   private static String Y(com.larpclient.loader.features.q0.v.s var0) {
      return var0.page() + ":" + var0.slot() + ":" + var0.count() + ":" + var0.price();
   }

   private int P(ChestMenu var1, com.larpclient.loader.features.q0.t.a var2) {
      int var4 = -1;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      int var5 = 45;

      int var10000;
      while (true) {
         if (var5 < 54) {
            ItemStack var6 = var1.getSlot(var5).getItem();
            var10000 = (var6.isEmpty() ? 1 : 0);
            if (var3) {
               break;
            }

            if (var10000 == 0
               && com.larpclient.loader.features.q0.t.K(BuiltInRegistries.ITEM.getKey(var6.getItem()).toString(), var6.getHoverName().getString()) == var2) {
               var10000 = var4;
               if (!var3) {
                  if (var4 >= 0) {
                     return -1;
                  }

                  var10000 = var5;
               }

               var4 = var10000;
            }

            var5++;
            if (!var3) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   private void a(Minecraft var1, boolean var2, boolean var3, String var4, AbstractContainerMenu var5) {
      int var26 = 0;
      String var28 = null;
      boolean var6 = com.larpclient.loader.features.q0.a.bP;
      v var10000 = this;
      if (!var6) {
         if (this.n()) {
            return;
         }

         var10000 = this;
      }

      int var19 = var10000.E(var1);
      if (!var6) {
         if (var19 > this.x) {
            this.U(((v.k)null).o);
            return;
         }

         var19 = (var3 ? 1 : 0);
      }

      if (!var6) {
         if (var19 != 0) {
            var10000 = this;
            if (!var6) {
               if (this.k <= 60) {
                  return;
               }

               this.L.add(Y(this.G));
               gw.C(this.Y, a(-8451, 2555), new Object[0]);
               var10000 = this;
            }

            var10000.U(((v.k)null).c);
            return;
         }

         var19 = (var2 ? 1 : 0);
      }

      label218: {
         if (!var6) {
            if (var19 == 0) {
               var10000 = this;
               if (!var6) {
                  if (this.k <= 60) {
                     return;
                  }

                  var10000 = this;
               }

               var10000.u(((v.d)null).h, a(-8480, -2916));
               return;
            }

            var10000 = this;
            if (var6) {
               break label218;
            }

            var19 = (this.R(var5) ? 1 : 0);
         }

         if (var19 == 0) {
            var10000 = this;
            if (!var6) {
               if (this.k <= 60) {
                  return;
               }

               var10000 = this;
            }

            var10000.u(((v.d)null).h, a(-8478, -1053));
            return;
         }

         var10000 = this;
      }

      int var22 = var10000.r;
      if (!var6) {
         if (var10000.r - this.F < 6) {
            return;
         }

         var22 = -1;
      }

      int var7 = var22;
      int var8 = 0;
      int var9 = 0;
      String var10 = null;
      int var11 = 0;

      ItemStack var13;
      long var16;
      label244: {
         while (var11 < var5.slots.size()) {
            Slot var12 = var5.getSlot(var11);
            if (var6) {
               return;
            }

            label198: {
               label222: {
                  Slot var23 = var12;
                  if (!var6) {
                     if (var12.container == var1.player.getInventory()) {
                        break label222;
                     }

                     var23 = var12;
                  }

                  var13 = var23.getItem();
                  ItemStack var24 = var13;
                  if (!var6) {
                     if (var13.isEmpty()) {
                        break label222;
                     }

                     var24 = var13;
                  }

                  String var14 = var24.getHoverName().getString();
                  String var15 = BuiltInRegistries.ITEM.getKey(var13.getItem()).toString();
                  boolean var25 = ((com.larpclient.loader.features.q0.t)null).W(var14).contains(a(-8460, -28646));
                  if (!var6) {
                     if (var25) {
                        this.u(((v.d)null).h, "the confirm screen has a selling button: " + var4);
                        return;
                     }

                     var25 = this.V(var13);
                  }

                  if (var25) {
                     var16 = com.larpclient.loader.features.q0.t.r(g(var13));
                     if (var6) {
                        return;
                     }

                     if (var13.getCount() != this.G.count()) {
                        break label244;
                     }

                     long var32;
                     var26 = (var32 = var16 - 0L) == 0L ? 0 : (var32 < 0L ? -1 : 1);
                     label181:
                     if (!var6) {
                        if (var26 >= 0) {
                           long var33;
                           var26 = (var33 = var16 - this.G.price()) == 0L ? 0 : (var33 < 0L ? -1 : 1);
                           if (var6) {
                              break label181;
                           }

                           if (var26 != 0) {
                              break label244;
                           }
                        }

                        var26 = 1;
                     }

                     var9 = var26;
                     if (!var6) {
                        break label222;
                     }
                  }

                  com.larpclient.loader.features.q0.t.s var18 = com.larpclient.loader.features.q0.t.c(var15, var14);
                  com.larpclient.loader.features.q0.t.s var27 = var18;
                  if (!var6) {
                     if (var18 == com.larpclient.loader.features.q0.t.s.m) {
                        var8++;
                     }

                     var27 = var18;
                  }

                  if (var27 == com.larpclient.loader.features.q0.t.s.l) {
                     String var17 = var15 + "|" + com.larpclient.loader.features.q0.t.W(var14);
                     if (!var6) {
                        label168: {
                           if (var10 != null) {
                              var28 = var10;
                              if (var6) {
                                 break label168;
                              }

                              if (!var10.equals(var17)) {
                                 this.u(((v.d)null).h, "the confirm screen has two different confirm buttons: " + var4);
                                 return;
                              }
                           }

                           var28 = var17;
                        }

                        var10 = var28;
                        if (var6) {
                           break label198;
                        }
                     }

                     if (var7 < 0) {
                        var7 = var11;
                     }
                  }
               }

               var11++;
            }

            if (var6) {
               break;
            }
         }

         label226: {
            int var29 = var9;
            if (!var6) {
               if (var9 == 0) {
                  break label226;
               }

               var29 = var7;
            }

            if (!var6) {
               if (var29 < 0) {
                  break label226;
               }

               var29 = var8;
            }

            if (var29 != 0) {
               this.V(var1, var5, var7);
               gw.a(this.Y, a(-8449, -14973), new Object[]{var4, var7});
               this.U(((v.k)null).o);
               return;
            }
         }

         gw.C(this.Y, a(-8461, 22140), new Object[]{var4, Boolean.valueOf((var9 != 0)), var7, var8});
         this.u(((v.d)null).h, "the confirm screen was not recognized (" + var4 + ")");
         return;
      }

      this.u(((v.d)null).h, "the confirm screen shows " + var13.getCount() + " for " + com.larpclient.loader.features.q0.t.T(var16) + ", not the chosen listing");
   }

   private void r(Minecraft var1, DialogScreen<?> var2, String var3) {
      java.lang.String var27 = null;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      v var10000 = this;
      if (!var4) {
         if (this.n()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.r - this.F >= 6) {
         Dialog var5;
         ActionButton var6;
         label198: {
            var5 = ((BotDialogAccessor)var2).larp();
            var6 = null;
            Dialog var23 = var5;
            if (!var4) {
               if (var5 instanceof ConfirmationDialog var7) {
                  ConfirmationDialog var26 = var7;
                  if (!var4) {
                     if (!com.larpclient.loader.features.q0.t.Z(var7.yesButton().button().label().getString())) {
                        break label198;
                     }

                     var26 = var7;
                  }

                  var6 = var26.yesButton();
                  break label198;
               }

               var23 = var5;
            }

            if (!var4) {
               if (!(var23 instanceof MultiActionDialog)) {
                  break label198;
               }

               var23 = var5;
            }

            MultiActionDialog var8 = (MultiActionDialog)var23;
            Object var24 = var8;
            if (!var4) {
               if (var8.actions().size() != 2) {
                  break label198;
               }

               var24 = var8.actions().get(0);
            }

            String var10;
            String var9 = ((ActionButton)var24).button().label().getString();
            var10 = ((ActionButton)var8.actions().get(1)).button().label().getString();
            var24 = var9;
            label171:
            if (!var4) {
               if (com.larpclient.loader.features.q0.t.Z(var9)) {
                  var24 = var10;
                  if (var4) {
                     break label171;
                  }

                  if (com.larpclient.loader.features.q0.t.M(var10)) {
                     var6 = (ActionButton)var8.actions().get(0);
                     break label198;
                  }
               }

               var24 = var9;
            }

            if (!var4) {
               if (!com.larpclient.loader.features.q0.t.M((String)var24)) {
                  break label198;
               }

               var24 = var10;
            }

            if (!var4) {
               if (!com.larpclient.loader.features.q0.t.Z((String)var24)) {
                  break label198;
               }

               var24 = var8.actions().get(1);
            }

            var6 = (ActionButton)var24;
         }

         if (var5 != null && var6 != null) {
            CommonDialogData var18 = var5.common();
            String var19 = com.larpclient.loader.features.q0.t.W(var18.title().getString());
            byte var28 = com.larpclient.loader.features.q0.t.T(var19);
            if (!var4) {
               if (var28 == 0) {
                  this.u(((v.d)null).h, "an unexpected dialog opened: " + var18.title().getString());
                  return;
               }

               var28 = (byte)(var18.inputs().isEmpty() ? 1 : 0);
            }

            if (!var4) {
               if (var28 == 0) {
                  this.u(((v.d)null).h, a(-8469, -4848));
                  return;
               }

               var28 = 0;
            }

            int var20 = var28;
            long var21 = -1L;

            ItemStack var16;
            label213: {
               for (DialogBody var13 : var18.body()) {
                  if (var4) {
                     return;
                  }

                  label202: {
                     DialogBody var29 = var13;
                     if (!var4) {
                        if (var13 instanceof ItemBody var14) {
                           var16 = var14.item().create();
                           if (var4) {
                              return;
                           }

                           if (!this.V(var16)) {
                              break label213;
                           }

                           int var30 = var16.getCount();
                           if (!var4) {
                              if (var30 != this.G.count()) {
                                 break label213;
                              }

                              var20++;
                              var30 = (var14.description().isPresent() ? 1 : 0);
                           }

                           if (var30 != 0) {
                              var21 = Math.max(
                                 var21, com.larpclient.loader.features.q0.t.r(List.of(((PlainMessage)var14.description().get()).contents().getString()))
                              );
                           }

                           if (!var4) {
                              break label202;
                           }
                        }

                        var29 = var13;
                     }

                     if (!var4) {
                        if (!(var29 instanceof PlainMessage)) {
                           break label202;
                        }

                        var29 = var13;
                     }

                     PlainMessage var15 = (PlainMessage)var29;
                     long var22 = com.larpclient.loader.features.q0.t.r(List.of(var15.contents().getString()));
                     long var31 = var22;
                     if (!var4) {
                        if (var22 < 0L) {
                           break label202;
                        }

                        var31 = var22;
                     }

                     var21 = var31;
                  }

                  if (var4) {
                     break;
                  }
               }

               label100: {
                  int var32 = var20;
                  if (!var4) {
                     if (var20 != 1) {
                        break label100;
                     }

                     long var34;
                     var32 = (var34 = var21 - this.G.price()) == 0L ? 0 : (var34 < 0L ? -1 : 1);
                  }

                  if (var32 == 0) {
                     var2.runAction(var6.action().flatMap(var0 -> var0.createAction(Map.of())));
                     this.F = this.r;
                     gw.C(
                        this.Y,
                        a(-8504, 31852),
                        new Object[]{var18.title().getString(), this.G.count(), this.u(), com.larpclient.loader.features.q0.t.T(this.G.price())}
                     );
                     this.U(((v.k)null).o);
                     return;
                  }
               }

               gw.C(this.Y, a(-8455, 23793), new Object[]{var18.title().getString(), var20, var21, this.G});
               this.u(((v.d)null).h, a(-8450, 6887));
               return;
            }

            this.u(((v.d)null).h, "the purchase dialog shows " + var16.getCount() + " " + var16.getHoverName().getString() + ", not the chosen listing");
         } else {
            String var33;
            String var10001;
            Object[] var10002;
            Object[] var10003;
            byte var10004;
            label151: {
               var27 = this.Y;
               var10001 = a(-8459, 1459);
               var10002 = new Object[2];
               var10003 = var10002;
               var10004 = 0;
               var33 = var3;
               if (!var4) {
                  var10002[0] = var3;
                  var10003 = var10002;
                  var10004 = 1;
                  if (var5 == null) {
                     var33 = a(-8463, -31770);
                     break label151;
                  }

                  var33 = var5.getClass().getSimpleName();
               }

               var33 = var33 + " " + var5;
            }

            var10003[var10004] = var33;
            gw.C(var27, var10001, var10002);
            this.u(((v.d)null).h, "an unexpected dialog opened: " + var3);
         }
      }
   }

   private void P(Minecraft var1, boolean var2, boolean var3, String var4) {
      int var9 = 0;
      boolean var5 = com.larpclient.loader.features.q0.a.bP;
      v var10000 = this;
      if (!var5) {
         if (this.n()) {
            return;
         }

         var10000 = this;
      }

      int var6 = var10000.E(var1);
      int var8 = var6;
      v var10001 = this;
      if (!var5) {
         label89:
         if (var6 < this.x + this.G.count()) {
            var9 = var6;
            label95:
            if (!var5) {
               if (var6 > this.x) {
                  var9 = this.k;
                  if (var5) {
                     break label95;
                  }

                  if (this.k > 20) {
                     break label89;
                  }
               }

               var9 = (((var3 ? 1 : 0) != 0) ? 1 : 0);
            }

            label107: {
               label79:
               if (!var5) {
                  label77: {
                     if (var9 != 0) {
                        var9 = (((var2 ? 1 : 0) != 0) ? 1 : 0);
                        if (var5) {
                           break label79;
                        }

                        if (var2 == false) {
                           var10000 = this;
                           if (var5) {
                              break label77;
                           }

                           if (this.k > 10) {
                              var9 = ((com.larpclient.loader.features.q0.t)null).W(var4).isEmpty();
                              if (var5) {
                                 break label79;
                              }

                              if (var9 == 0) {
                                 var10000 = this;
                                 if (!var5) {
                                    if (this.k <= 100) {
                                       return;
                                    }

                                    var10000 = this;
                                 }

                                 var10000.u(((v.d)null).h, "the purchase was not confirmed (still on " + var4 + ")");
                                 return;
                              }
                           }
                        }
                     }

                     var10000 = this;
                  }

                  if (var5) {
                     break label107;
                  }

                  var9 = var10000.k;
               }

               if (var9 <= 100) {
                  return;
               }

               var10000 = this;
            }

            var10000.u(((v.d)null).h, a(-8466, -1954));
            return;
         }

         var8 = var6;
         var10001 = this;
      }

      int var7 = var8 - var10001.x;
      var10000 = this;
      int var13 = this.f;
      if (!var5) {
         this.f += var7;
         this.z++;
         this.C = this.C + this.G.price();
         this.L.add(Y(this.G));
         gw.C(
            this.Y,
            a(-8502, 26889),
            new Object[]{var7, this.u(), com.larpclient.loader.features.q0.t.T(this.G.price()), this.f, this.O, com.larpclient.loader.features.q0.t.T(this.C)}
         );
         this.G = null;
         if (this.f >= this.O) {
            this.u(((v.d)null).H, "");
            return;
         }

         var10000 = this;
         var13 = (var2 ? 1 : 0);
      }

      var10000.U(var13 != 0 ? ((v.k)null).c : ((v.k)null).i);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Unable to simplify switch on enum
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean n() {
      List var3 = T;
      synchronized (T){} // $VF: monitorenter 
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      boolean var9 = false /* VF: Semaphore variable */;

      List var2;
      try {
         var9 = true;
         var2 = List.copyOf(T);
         T.clear();
         // $VF: monitorexit
         var9 = false;
      } finally {
         if (var9) {
            // $VF: monitorexit
         }
      }

      for (String var4 : var2) {
         x var5 = com.larpclient.loader.features.q0.t.i(var4);
         if (!var1) {
            if (var5 == com.larpclient.loader.features.q0.t.x.s) {
               continue;
            }

            gw.C(this.Y, a(-8479, -23587), new Object[]{var5, var4});
            if (var1) {
               return true;
            }
         }

         int var10000;
         switch (((com.larpclient.loader.features.q0.v)null).n.W[var5.ordinal()]) {
            case 1:
               this.L.add(Y(this.G));
               this.G = null;
               this.U(((v.k)null).i);
               return true;
            case 2:
               this.b = true;
               this.u(this.f > 0 ? ((v.d)null).H : ((v.d)null).h, a(-8473, -13496));
               return true;
            case 3:
               this.u(this.f > 0 ? ((v.d)null).H : ((v.d)null).h, a(-8471, -9274));
               return true;
            case 4:
               long var6 = com.larpclient.loader.features.q0.t.V(var4);
               if (this.G != null) {
                  long var14;
                  var10000 = (var14 = var6 - this.G.price()) == 0L ? 0 : (var14 < 0L ? -1 : 1);
                  if (var1) {
                     break;
                  }

                  if (var10000 > 0) {
                     this.u(
                        ((v.d)null).h,
                        "the receipt says "
                           + com.larpclient.loader.features.q0.t.T(var6)
                           + ", more than the listing's "
                           + com.larpclient.loader.features.q0.t.T(this.G.price())
                     );
                     var10000 = 1;
                     break;
                  }
               }
            default:
               if (var1) {
                  return false;
               }

               return false;
         }

         return (var10000 != 0);
      }

      return false;
   }

   private void V(Minecraft var1, AbstractContainerMenu var2, int var3) {
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      ItemStack var5 = var2.getSlot(var3).getItem();
      if (!var4) {
         if (((com.larpclient.loader.features.q0.t)null).W(var5.getHoverName().getString()).contains(a(-8456, -3258))) {
            this.u(((v.d)null).h, a(-8457, -12688));
            return;
         }

         var1.gameMode.handleContainerInput(var2.containerId, var3, 0, ContainerInput.PICKUP, var1.player);
         this.F = this.r;
      }
   }

   private int E(Minecraft var1) {
      v var6 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var3 = 0;
      Inventory var4 = var1.player.getInventory();
      int var5 = 0;
      boolean var2 = (var10000 != 0);

      while (true) {
         if (var5 < 36) {
            var6 = this;
            if (var2) {
               break;
            }

            label29: {
               var10000 = (this.V(var4.getItem(var5)) ? 1 : 0);
               if (!var2) {
                  if (var10000 == 0) {
                     break label29;
                  }

                  var10000 = var3 + var4.getItem(var5).getCount();
               }

               var3 = var10000;
            }

            var5++;
            if (!var2) {
               continue;
            }
         }

         var6 = this;
         break;
      }

      var10000 = (((var6.V(var1.player.getOffhandItem()) ? 1 : 0) != 0) ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            var3 += var1.player.getOffhandItem().getCount();
         }

         var10000 = var3;
      }

      return var10000;
   }

   private static int Z(Minecraft var0) {
      int var2 = 0;
      int var3 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;

      int var10000;
      while (true) {
         if (var3 < 36) {
            var10000 = (var0.player.getInventory().getItem(var3).isEmpty() ? 1 : 0);
            if (var1) {
               break;
            }

            if (var10000 != 0) {
               var2++;
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private static int d(Minecraft var0) {
      int var2 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      int var3 = 0;

      int var10000;
      while (true) {
         if (var3 < 9) {
            var10000 = (var0.player.getInventory().getItem(var3).isEmpty() ? 1 : 0);
            if (var1) {
               break;
            }

            if (var10000 != 0) {
               var2++;
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private v.d u(v.d var1, String var2) {
      java.lang.String var8 = null;
      Minecraft var7 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.J = var1;
      boolean var3 = var10000;
      String var10001 = var2;
      if (!var3) {
         var10001 = var2 == null ? "" : var2;
      }

      this.S = var10001;
      Minecraft var4 = Minecraft.getInstance();
      if (!var3) {
         label43:
         if (this.Z) {
            Minecraft var5 = var4;
            if (!var3) {
               if (var4.player == null) {
                  break label43;
               }

               var5 = var4;
            }

            label59: {
               LocalPlayer var6 = var5.player;
               if (!var3) {
                  if (var5.player.containerMenu == var4.player.inventoryMenu) {
                     break label43;
                  }

                  var7 = var4;
                  if (var3) {
                     break label59;
                  }

                  var6 = var4.player;
               }

               if (!var6.containerMenu.getCarried().isEmpty()) {
                  break label43;
               }

               var7 = var4;
            }

            var7.player.closeContainer();
         }

         this.Z = false;
      }

      String var10;
      Object[] var10002;
      Object[] var10003;
      byte var10004;
      label34: {
         var8 = this.Y;
         var10001 = a(-8474, -1793);
         var10002 = new Object[5];
         var10003 = var10002;
         var10004 = 0;
         var10 = this.u();
         if (!var3) {
            var10002[0] = var10;
            var10002[1] = var1;
            var10003 = var10002;
            var10004 = 2;
            if (this.S.isEmpty()) {
               var10 = "";
               break label34;
            }

            var10 = this.S;
         }

         var10 = " (" + var10 + ")";
      }

      var10003[var10004] = var10;
      var10002[3] = this.f;
      var10002[4] = com.larpclient.loader.features.q0.t.T(this.C);
      gw.C(var8, var10001, var10002);
      return this.J;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum d {
      c(),
      t(),
      H(),
      h();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   private enum k {
      i(),
      c(),
      l(),
      T(),
      o();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public static class s { public s(Object... args) {} 
    public static float price(Object... args) { return 0; }

    public static int count(Object... args) { return 0; }

    public static <T> T page(Object... args) { return null; }

    public static int slot(Object... args) { return 0; }
}
}
