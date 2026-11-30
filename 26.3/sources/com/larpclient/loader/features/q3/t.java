package com.larpclient.loader.features.q3;

import com.larpclient.by;
import com.larpclient.ek;
import com.larpclient.gv;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.loader.features.q3.t.i;
import com.larpclient.loader.features.q3.t.j;
import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class t implements com.larpclient.loader.t {
   private static final int E = 20;
   private static final int T = 60;
   private static final int k = 60;
   private static final int EX = 120;
   private static final int r = 50;
   private static final int E3 = 3;
   private static final int Ep = 3;
   private com.larpclient.loader.t.w H;
   private Module EY;
   private Minecraft i;
   private Set<BlockPos> f;
   private Set<BlockPos> b;
   private Map<BlockPos, Integer> e;
   private Map<BlockPos, Object> EA;
   private String m;
   private Item n;
   private Object N;
   private Object S;
   private Object E8;
   private j Eu;
   private String F = "";
   private String EB = "";
   private Vec3 ED;
   private float D;
   private float G;
   private float l;
   private final Set<String> p = new HashSet<>();
   private final Set<Integer> E4 = new HashSet<>();
   private boolean R;
   private boolean E7;
   private boolean Ev;
   private boolean a;
   private int y;
   private int t;
   private int x;
   private int u;
   private int K;
   private int Eb;
   private int X;
   private int v;
   private int W;
   private i Eo;
   private int EM;
   private int V;
   private int Ew;
   private AbstractContainerMenu w;
   private AbstractContainerMenu d;
   private int ES;
   private int EJ;
   private int B;
   private int EW;
   private BlockPos P;
   private double EU;
   private int O;
   private int E_;
   private int M;
   private int h;
   private boolean z;
   private boolean L;
   private boolean I;
   private int j;
   private int C;
   private int A;
   private int EQ;
   private boolean Ei;
   private boolean EH;
   private boolean EF;
   private boolean c;
   private Vec3 g;
   private final Set<Vec3> o = new HashSet<>();
   private boolean q;
   private boolean J;
   private int s;
   private int Q;
   private int U;
   private int Ex;
   private int Y;
   private int Z;
   private static  String[] ab;
   private static  String[] bb;

   public void attach(com.larpclient.loader.t.w var1, Object var2) {
      boolean var10000 = iq.Mk;
      this.H = var1;
      boolean var3 = var10000;
      this.EY = var1.module();
      this.i = Minecraft.getInstance();
      this.f = var1.full();
      this.b = var1.unavailable();
      t var5 = this;
      if (!var3) {
         this.e = var1.room();
         this.EA = var1.scannedBoxes();
         if (!(var2 instanceof t)) {
            return;
         }

         var5 = (t)var2;
      }

      t var4 = var5;
      t var6 = var4;
      if (!var3) {
         if (var4 == this) {
            return;
         }

         var6 = this;
      }

      var6.w(var4);
   }

   private void w(t var1) {
      this.N = var1.N;
      this.S = var1.S;
      this.E8 = var1.E8;
      this.F = var1.F;
      this.EB = var1.EB;
      this.ED = var1.ED;
      this.D = var1.D;
      this.G = var1.G;
      this.l = var1.l;
      this.p.addAll(var1.p);
      this.E4.addAll(var1.E4);
      this.R = var1.R;
      this.E7 = var1.E7;
      this.t = var1.t;
      this.u = var1.u;
      this.W = var1.W;
      this.EM = var1.EM;
      this.V = var1.V;
      this.Ew = var1.Ew;
      this.EU = var1.EU;
      this.O = var1.O;
      this.E_ = var1.E_;
      this.M = var1.M;
      this.h = var1.h;
      this.j = var1.j;
      this.C = var1.C;
      this.A = var1.A;
      this.EQ = var1.EQ;
      this.Ei = var1.Ei;
      this.EH = var1.EH;
      this.c = var1.c;
      this.q = var1.q;
      this.J = var1.J;
      this.s = var1.s;
      this.Q = var1.Q;
      this.U = var1.U;
      this.Ex = var1.Ex;
      this.Y = var1.Y;
      this.Z = var1.Z;
      gw.a(a(16710, -30949), a(16709, 6170), new Object[]{this.j, this.A, this.EQ});
   }

   public Object progress() {
      return this;
   }

   public boolean running() {
      return this.Eu != null;
   }

   public Input walkKeys() {
      return this.z ? new Input(true, false, false, false, this.L, this.I, false) : null;
   }

   public String visitLabel(BlockPos var1) {
      boolean var2 = iq.Mk;
      if (var1.equals(this.P)) {
         t var10000;
         var10000 = this;
         label48:
         if (!var2) {
            if (this.Eu != ((com.larpclient.loader.features.q3.t.j)null).L) {
               var10000 = this;
               if (var2) {
                  break label48;
               }

               if (this.Eu != ((com.larpclient.loader.features.q3.t.j)null).x) {
                  var10000 = this;
                  if (var2) {
                     break label48;
                  }

                  if (this.Eu != ((com.larpclient.loader.features.q3.t.j)null).D) {
                     return null;
                  }
               }
            }

            var10000 = this;
         }

         if (!var2) {
            if (var10000.Ei) {
               return a(16664, -23645);
            }

            var10000 = this;
         }

         j var3 = var10000.Eu;
         if (!var2) {
            if (var10000.Eu == ((com.larpclient.loader.features.q3.t.j)null).D) {
               return a(16764, 17168);
            }

            var3 = this.Eu;
         }

         return var3 == ((com.larpclient.loader.features.q3.t.j)null).L ? a(16667, 9770) : a(16651, 6588);
      } else {
         return null;
      }
   }

   public void reset() {
      this.Y();
      this.P();
   }

   public void close() {
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         if (this.Eu != null) {
            this.disable();
            if (!var1) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.Y();
   }

   private boolean o() {
      return this.H.fill();
   }

   private void g(String var1) {
      this.H.status(var1);
   }

   private void k(String var1) {
      this.H.say(var1);
   }

   private void x(String var1) {
      this.H.sayAlways(var1);
   }

   public void enable() {
      boolean var11 = false;
      boolean var16 = false;
      String var18 = null;
      boolean var7 = false;
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         if (!this.H.inGame()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.i.player.connection == null) {
            return;
         }

         var10000 = this;
      }

      String var2;
      label249: {
         label262: {
            var2 = gv.L(var10000.H.item());
            var10000 = this;
            if (!var1) {
               if (!this.H.resumable()) {
                  break label262;
               }

               var10000 = (t)this.N;
            }

            if (!var1) {
               if (var10000 != this.i.player) {
                  break label262;
               }

               var10000 = (t)this.S;
            }

            label263: {
               t var10001 = this;
               if (!var1) {
                  if (var10000 != this.i.level) {
                     break label262;
                  }

                  var10000 = this;
                  if (var1) {
                     break label263;
                  }

                  var10000 = (t)this.E8;
                  var10001 = this;
               }

               if (var10000 != var10001.i.player.connection) {
                  break label262;
               }

               var10000 = this;
            }

            if (!var1) {
               if (!var10000.F.equals(var2)) {
                  break label262;
               }

               var10000 = this;
            }

            var7 = var10000.o();
            if (var1) {
               break label249;
            }

            if (var7) {
               var7 = true;
               break label249;
            }
         }

         var7 = false;
      }

      label282: {
         boolean var3 = var7;
         if (!var1) {
            if (!var3) {
               this.P();
               this.H.resumable(false);
            }

            var10000 = this;
            if (var1) {
               break label282;
            }

            this.F = var2;
         }

         label168:
         if (!this.F.isEmpty()) {
            t var15;
            label213: {
               label283: {
                  label269: {
                     label270: {
                        label271: {
                           boolean var9 = BuiltInRegistries.ITEM.containsKey(Identifier.tryParse(this.F));
                           if (!var1) {
                              if (!var9) {
                                 break label168;
                              }

                              var10000 = this;
                              if (var1) {
                                 break label271;
                              }

                              var9 = this.o();
                           }

                           if (var9) {
                              var11 = ((Item)BuiltInRegistries.ITEM.getValue(Identifier.parse(this.F))).canFitInsideContainerItems();
                              if (var1) {
                                 break label270;
                              }

                              if (!var11) {
                                 this.N(a(16712, 16702));
                                 return;
                              }
                           }

                           var10000 = this;
                        }

                        if (var1) {
                           break label269;
                        }

                        var11 = var10000.o();
                     }

                     if (var11) {
                        var10000 = this;
                        if (var1) {
                           break label269;
                        }

                        if (this.H.shulkers().isEmpty()) {
                           this.N(a(16731, -28385));
                           return;
                        }
                     }

                     var10000 = this;
                     if (var1) {
                        break label283;
                     }

                     this.N = this.i.player;
                     this.S = this.i.level;
                     var10000 = this;
                  }

                  var10000.E8 = this.i.player.connection;
                  if (!var3) {
                     this.ED = this.i.player.position();
                     this.D = this.i.player.getYRot();
                     this.G = this.i.player.getXRot();
                     int var4 = 0;

                     while (var4 < 36) {
                        label182: {
                           var10000 = this;
                           if (!var1) {
                              var15 = this;
                              if (var1) {
                                 break label213;
                              }

                              if (!this.T(this.i.player.getInventory().getItem(var4))) {
                                 break label182;
                              }

                              var10000 = this;
                           }

                           var10000.E4.add(var4);
                        }

                        var4++;
                        if (var1) {
                           break;
                        }
                     }
                  }

                  var10000 = this;
               }

               var15 = this;
            }

            if (!var1) {
               label155: {
                  var10000.l = var15.J$F();
                  if (var3) {
                     var10000 = this;
                     if (var1) {
                        break label155;
                     }

                     if (this.EH) {
                        this.R = false;
                        this.EH = false;
                     }
                  }

                  this.H.resumable(this.o());
                  this.b.clear();
                  this.W();
                  var10000 = this;
               }

               var15 = this;
            }

            label149: {
               label276: {
                  if (!var1) {
                     if (!var15.o()) {
                        break label276;
                     }

                     var15 = this;
                  }

                  var16 = var15.H.shulkers().stream().anyMatch(var1x -> {
                     boolean var2x = iq.Mk;
                     t var10000x = this;
                     if (!var2x) {
                        if (this.e.containsKey(var1x)) {
                           return false;
                        }

                        var10000x = this;
                     }

                     boolean var3x = var10000x.b.contains(var1x);
                     return var2x ? var3x : !var3x;
                  });
                  if (var1) {
                     break label149;
                  }

                  if (var16) {
                     var16 = true;
                     break label149;
                  }
               }

               var16 = false;
            }

            label277: {
               var10000.Ei = var16;
               boolean var13 = this.Ei;
               if (!var1) {
                  if (this.Ei) {
                     this.D();
                     if (!var1) {
                        break label277;
                     }
                  }

                  var13 = var3;
               }

               label131: {
                  label130: {
                     if (!var1) {
                        if (!var13) {
                           break label130;
                        }

                        var10000 = this;
                        if (var1) {
                           break label131;
                        }

                        var13 = this.L();
                     }

                     if (var13) {
                        this.D();
                        if (!var1) {
                           break label277;
                        }
                     }
                  }

                  var10000 = this;
               }

               var10000.J(var3 ? ((com.larpclient.loader.features.q3.t.j)null).I : ((com.larpclient.loader.features.q3.t.j)null).m);
            }

            label118: {
               var15 = this;
               if (!var1) {
                  if (this.o()) {
                     var18 = (var3 ? a(16722, -4677) : a(16724, 17281)) + "Emptying " + this.F + " orders into " + this.H.shulkers().size() + " shulkers.";
                     break label118;
                  }

                  var15 = this;
               }

               var18 = "Started. Dropping every page of your " + var15.F + " orders here.";
            }

            this.k(var18);
            gw.C(a(16710, -30949), a(16727, -24649), new Object[]{this.H.mode(), this.F, this.H.shulkers().size(), this.ED});
            return;
         }

         var10000 = this;
      }

      var10000.N(a(16708, -24363));
   }

   public void disable() {
      boolean var1;
      t var10000;
      var1 = iq.Mk;
      var10000 = this;
      label65:
      if (!var1) {
         if (this.N != null) {
            var10000 = this;
            if (var1) {
               break label65;
            }

            if (this.H.inGame()) {
               var10000 = this;
               if (var1) {
                  break label65;
               }

               if (this.i.player == this.N) {
                  var10000 = this;
                  if (var1) {
                     break label65;
                  }

                  if (this.i.player.containerMenu != this.i.player.inventoryMenu) {
                     var10000 = this;
                     if (var1) {
                        break label65;
                     }

                     if (this.i.player.containerMenu.getCarried().isEmpty()) {
                        var10000 = this;
                        if (var1) {
                           break label65;
                        }

                        if (this.w()) {
                           this.i.player.closeContainer();
                        }
                     }
                  }
               }
            }
         }

         var10000 = this;
      }

      label46:
      if (!var1) {
         label44:
         if (var10000.P != null && !var1) {
            if (this.Eu != ((com.larpclient.loader.features.q3.t.j)null).D) {
               if (var1) {
                  break label44;
               }

               if (!this.q) {
                  var10000 = this;
                  if (var1) {
                     break label46;
                  }

                  if (this.Ex <= 0) {
                     break label44;
                  }
               }
            }

            this.e.remove(this.P);
         }

         this.Y();
         this.Eu = null;
         this.z = this.L = this.I = false;
         this.Eo = null;
         this.x = 0;
         this.Ev = this.a = false;
         this.y = this.K = this.Eb = this.X = this.v = 0;
         this.P = null;
         this.g = null;
         this.o.clear();
         var10000 = this;
      }

      var10000.a();
   }

   private void P() {
      this.N = this.S = this.E8 = null;
      this.Eu = null;
      this.ED = null;
      this.g(a(16658, 2935));
      this.p.clear();
      this.E4.clear();
      this.R = this.E7 = this.Ev = this.a = false;
      this.y = this.t = this.x = this.u = this.K = this.Eb = this.X = this.v = this.W = 0;
      this.Eo = null;
      this.Ew = 0;
      this.P = null;
      this.EB = "";
      this.O = this.E_ = this.M = this.h = 0;
      this.z = this.L = this.I = false;
      this.j = this.C = this.A = this.EQ = 0;
      this.Ei = this.q = this.J = this.EH = false;
      this.g = null;
      this.s = this.Q = this.U = this.Ex = this.Y = this.Z = 0;
      this.o.clear();
      this.a();
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void tick() {
      int var7 = 0;
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         this.z = this.L = this.I = false;
         if (this.Eu == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.H.inGame()) {
            return;
         }

         var10000 = this;
      }

      label200: {
         Minecraft var3 = var10000.i;
         if (!var1) {
            if (var10000.i.player.connection == null) {
               return;
            }

            var10000 = this;
            if (var1) {
               break label200;
            }

            var3 = this.i;
         }

         if (var3.player == this.N) {
            var10000 = this;
            if (var1) {
               break label200;
            }

            label168:
            if (this.i.level == this.S) {
               label191: {
                  Minecraft var5 = this.i;
                  if (!var1) {
                     if (this.i.player.connection != this.E8) {
                        break label168;
                     }

                     var10000 = this;
                     if (var1) {
                        break label191;
                     }

                     this.L$V();
                     var5 = this.i;
                  }

                  if (!var5.player.isAlive()) {
                     this.F(a(16743, 20364));
                     return;
                  }

                  var10000 = this;
               }

               label193: {
                  label148: {
                     float var2 = var10000.J$F();
                     if (!var1) {
                        if (this.H.stopWhenHurt()) {
                           float var12;
                           var7 = (var12 = var2 - (this.l - 0.01F)) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
                           if (var1) {
                              break label148;
                           }

                           if (var7 < 0) {
                              this.F(a(16737, -7796));
                              return;
                           }
                        }

                        var10000 = this;
                        if (var1) {
                           break label193;
                        }

                        this.l = var2;
                     }

                     var7 = this.S();
                  }

                  if (var7 != 0) {
                     this.F(a(16760, 26386));
                     return;
                  }

                  var10000 = this;
               }

               label137:
               if (!var1) {
                  if (var10000.ED != null) {
                     var10000 = this;
                     if (var1) {
                        break label137;
                     }

                     if (this.i.player.getY() < this.ED.y - 2.5) {
                        this.F(a(16713, -1024));
                        return;
                     }
                  }

                  var10000 = this;
               }

               label129: {
                  label128: {
                     label127: {
                        label126: {
                           label125: {
                              label124: {
                                 label123: {
                                    label122:
                                    if (!var1) {
                                       if (var10000.Eu != ((com.larpclient.loader.features.q3.t.j)null).m) {
                                          var10000 = this;
                                          if (var1) {
                                             break label122;
                                          }

                                          if (this.i.gui.screen() instanceof ContainerScreen) {
                                             var10000 = this;
                                             if (var1) {
                                                break label122;
                                             }

                                             if (gv.A(this.i.gui.screen().getTitle().getString()) != com.larpclient.gv.a.b) {
                                                label196: {
                                                   this.g(a(16706, 24856));
                                                   int var10 = ++this.y;
                                                   if (!var1) {
                                                      if (var10 > 100) {
                                                         this.F(a(16720, -23808));
                                                         return;
                                                      }

                                                      var10000 = this;
                                                      if (var1) {
                                                         break label196;
                                                      }

                                                      var10 = this.y % 4;
                                                   }

                                                   if (var10 != 1) {
                                                      return;
                                                   }

                                                   var10000 = this;
                                                }

                                                var10000.Q();
                                                return;
                                             }
                                          }
                                       }

                                       var10000 = this;
                                       if (var1) {
                                          break label123;
                                       }

                                       this.u++;
                                       var10000 = this;
                                    }

                                    switch (var10000.Eu.ordinal()) {
                                       case 0:
                                          var10000 = this;
                                          break;
                                       case 1:
                                          break label124;
                                       case 2:
                                          break label125;
                                       case 3:
                                          break label126;
                                       case 4:
                                          break label127;
                                       case 5:
                                          break label128;
                                       case 6:
                                          break label129;
                                       default:
                                          return;
                                    }
                                 }

                                 var10000.b();
                                 if (!var1) {
                                    return;
                                 }
                              }

                              this.X();
                              if (!var1) {
                                 return;
                              }
                           }

                           this.r();
                           if (!var1) {
                              return;
                           }
                        }

                        this.x();
                        if (!var1) {
                           return;
                        }
                     }

                     this.C();
                     if (!var1) {
                        return;
                     }
                  }

                  this.G();
                  if (!var1) {
                     return;
                  }
               }

               this.J();
               return;
            }
         }

         var10000 = this;
      }

      var10000.F(a(16662, -27614));
   }

   private void b() {
      int var19 = 0;
      java.lang.String var11 = null;
      int var13 = 0;
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         if (this.x > 0) {
            this.x--;
            return;
         }

         var10000 = this;
      }

      Screen var2 = var10000.i.gui.screen();
      if (this.a) {
         if (var2 != null) {
            label306: {
               label307: {
                  this.K = 0;
                  int var18 = ++this.y;
                  if (!var1) {
                     if (var18 > 100) {
                        this.F(a(16767, -25096));
                        return;
                     }

                     var19 = this.y;
                     if (var1) {
                        break label307;
                     }

                     var18 = this.y % 4;
                  }

                  if (var18 != 1) {
                     return;
                  }

                  var10000 = this;
                  if (var1) {
                     break label306;
                  }

                  var19 = (this.w() ? 1 : 0);
               }

               if (var19 == 0) {
                  return;
               }

               var10000 = this;
            }

            var10000.Q();
            return;
         }

         var10000 = this;
         if (!var1) {
            if (++this.K < 4) {
               return;
            }

            var10000 = this;
         }

         var10000.a = false;
      }

      label309: {
         Screen var8 = var2;
         if (!var1) {
            if (var2 == null) {
               var10000 = this;
               if (!var1) {
                  if (this.Eo != null) {
                     this.Eo = null;
                  }

                  var10000 = this;
               }

               label238: {
                  label312: {
                     if (!var1) {
                        if (var10000.o()) {
                           var10000 = this;
                           if (!var1) {
                              if (this.E7) {
                                 this.J(((com.larpclient.loader.features.q3.t.j)null).B);
                                 return;
                              }

                              var10000 = this;
                           }

                           if (!var1) {
                              if (var10000.b() == 0) {
                                 var10000 = this;
                                 if (!var1) {
                                    if (this.L()) {
                                       this.D();
                                       if (!var1) {
                                          return;
                                       }
                                    }

                                    var10000 = this;
                                 }

                                 var10000.F(a(16666, -16570));
                                 return;
                              }

                              var10000 = this;
                           }

                           if (!var1) {
                              if (var10000.N() > 0) {
                                 this.J(((com.larpclient.loader.features.q3.t.j)null).B);
                                 return;
                              }

                              var10000 = this;
                           }

                           if (!var1) {
                              if (var10000.R) {
                                 this.c();
                                 return;
                              }

                              var10000 = this;
                           }

                           if (var1) {
                              break label238;
                           }

                           if (var10000.i.player.getXRot() < 88.0F) {
                              this.g(a(16726, 4357));
                              h_.S(this.EY, com.larpclient.h_.d.x, this.i.player.getYRot(), 90.0F, 0.5);
                              return;
                           }
                           break label312;
                        }

                        var10000 = this;
                     }

                     if (var1) {
                        break label238;
                     }

                     if (var10000.R) {
                        this.M();
                        return;
                     }
                  }

                  var10000 = this;
               }

               if (!var1) {
                  if (++var10000.K < 5) {
                     return;
                  }

                  var10000 = this;
               }

               int var21;
               label314: {
                  label315: {
                     if (!var1) {
                        if (var10000.Eb > 0) {
                           var10000 = this;
                           var21 = this.Eb;
                           if (var1) {
                              break label315;
                           }

                           if (++this.Eb < 60) {
                              return;
                           }
                        }

                        var10000 = this;
                     }

                     var21 = var10000.X;
                     if (var1) {
                        break label314;
                     }

                     var21 = var10000.X + 1;
                  }

                  if ((var10000.X = var21) > 3) {
                     this.F(a(16745, -2593));
                     return;
                  }

                  this.g(a(16749, 14575));
                  this.i.player.connection.sendCommand(a(16653, -17629));
                  var10000 = this;
                  var21 = 1;
               }

               var10000.Eb = var21;
               gw.a(a(16710, -30949), a(16740, -26578), new Object[]{this.X});
               return;
            }

            var10000 = this;
            if (var1) {
               break label309;
            }

            this.K = 0;
            var8 = var2;
         }

         if (!(var8 instanceof AbstractContainerScreen)) {
            this.g(a(16716, -4569));
            return;
         }

         var10000 = this;
      }

      ChestMenu var3 = var10000.S$ChestMenu();
      if (!var1) {
         if (var3 == null) {
            this.F("A different menu opened: " + var2.getTitle().getString() + ".");
            return;
         }

         this.X = this.Eb = 0;
      }

      if (this.Eo != null) {
         var13 = var3.containerId;
         label258:
         if (!var1) {
            if (var3.containerId == this.EM) {
               var13 = q(var3);
               if (var1) {
                  break label258;
               }

               if (var13 == this.V) {
                  var13 = 0;
                  break label258;
               }
            }

            var13 = 1;
         }

         int var6 = var13;
         int var14 = var6;
         if (!var1) {
            if (var6 != 0) {
               this.Eo = null;
               this.x = this.r$I();
               this.v = 0;
               return;
            }

            var14 = ++this.Ew;
         }

         if (var14 > (this.Eo == ((com.larpclient.loader.features.q3.t.i)null).V ? 20 : 60)) {
            var10000 = this;
            label247:
            if (!var1) {
               if (this.Eo == ((com.larpclient.loader.features.q3.t.i)null).V) {
                  var10000 = this;
                  if (var1) {
                     break label247;
                  }

                  if (++this.v <= 3) {
                     this.Eo = null;
                     return;
                  }
               }

               var10000 = this;
            }

            var10000.F(a(16766, 16656));
         }
      } else {
         ItemStack var4;
         label317: {
            label292: {
               label291: {
                  var4 = var3.getCarried();
                  if (!var1) {
                     if (!var4.isEmpty()) {
                        var10000 = this;
                        if (var1) {
                           break label317;
                        }

                        if (!this.T(var4)) {
                           break label291;
                        }

                        var11 = var2.getTitle().getString();
                        if (var1) {
                           break label292;
                        }

                        if (gv.A(var11) != com.larpclient.gv.a.r) {
                           break label291;
                        }
                     }

                     this.t = 0;
                  }

                  var11 = var2.getTitle().getString();
                  break label292;
               }

               var10000 = this;
               break label317;
            }

            com.larpclient.gv.a var5 = gv.A(var11);
            int var12 = (this.Q(var3, var5) ? 1 : 0);
            if (!var1) {
               if (var12 == 0) {
                  return;
               }

               var12 = ((com.larpclient.loader.features.q3.t)null).f.U[var5.ordinal()];
            }

            switch (var12) {
               case 1:
                  this.g(a(16738, 10816));
                  this.V(var3, ((com.larpclient.gv.p)null).R, ((com.larpclient.loader.features.q3.t.i)null).V);
                  if (!var1) {
                     break;
                  }
               case 2:
                  this.V(var3);
                  if (!var1) {
                     break;
                  }
               case 3:
                  this.g(a(16723, 13863));
                  this.V(var3, ((com.larpclient.gv.p)null).m, ((com.larpclient.loader.features.q3.t.i)null).V);
                  if (!var1) {
                     break;
                  }
               case 4:
                  this.S(var3);
                  if (!var1) {
                     break;
                  }
               case 5:
                  this.F("An unexpected Orders menu opened: " + var2.getTitle().getString() + ".");
            }

            return;
         }

         if (!var1) {
            if (++var10000.t <= 60) {
               return;
            }

            var10000 = this;
         }

         var10000.F("The cursor still holds " + var4.getHoverName().getString() + ".");
      }
   }

   public void ordersMenuContent(int var1) {
      boolean var2 = iq.Mk;
      t var10000 = this;
      if (!var2) {
         if (this.Eu != ((com.larpclient.loader.features.q3.t.j)null).m) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.i == null) {
            return;
         }

         var10000 = this;
      }

      Minecraft var4 = var10000.i;
      if (!var2) {
         if (var10000.i.player == null) {
            return;
         }

         var4 = this.i;
      }

      AbstractContainerMenu var3 = var4.player.containerMenu;
      AbstractContainerMenu var5 = var3;
      if (!var2) {
         if (!(var3 instanceof ChestMenu)) {
            return;
         }

         var5 = var3;
      }

      if (var5.containerId == var1) {
         this.w = var3;
         this.EJ = 0;
      }
   }

   private void a() {
      this.w = this.d = null;
      this.ES = this.EJ = this.B = this.EW = 0;
   }

   private boolean Q(ChestMenu var1, com.larpclient.gv.a var2) {
      boolean var10 = false;
      boolean var3;
      label122: {
         t var10000;
         label121: {
            label120: {
               var3 = iq.Mk;
               int var4 = q(var1);
               if (!var3) {
                  if (this.d == var1) {
                     var10000 = this;
                     if (var3) {
                        break label121;
                     }

                     if (this.ES == var4) {
                        break label120;
                     }
                  }

                  this.d = var1;
                  this.ES = var4;
                  this.EJ = 0;
               }

               if (!var3) {
                  break label122;
               }
            }

            var10000 = this;
         }

         var10000.EJ++;
      }

      String var5;
      label108: {
         var5 = null;
         t var8 = this;
         if (!var3) {
            if (this.w != var1) {
               var5 = a(16660, 2981);
               break label108;
            }

            var8 = this;
         }

         if (var8.EJ < 2) {
            var5 = a(16739, -26781);
         } else {
            label125: {
               com.larpclient.gv.a var9 = var2;
               if (!var3) {
                  if (var2 == com.larpclient.gv.a.i && this.a(var1, com.larpclient.gv.p.R) == -1) {
                     var5 = a(16647, -25809);
                     break label125;
                  }

                  var9 = var2;
               }

               if (!var3) {
                  if (var9 == com.larpclient.gv.a.m && this.a(var1, com.larpclient.gv.p.m) == -1) {
                     var5 = a(16663, -20265);
                     break label125;
                  }

                  var9 = var2;
               }

               if (var9 == com.larpclient.gv.a.A) {
                  boolean var6 = false;
                  int var7 = 0;

                  label87: {
                     while (var7 < Math.min(45, var1.getRowCount() * 9)) {
                        var10 = var1.getSlot(var7).getItem().isEmpty();
                        if (var3) {
                           break label87;
                        }

                        label83: {
                           if (!var3) {
                              if (var10) {
                                 break label83;
                              }

                              var10 = true;
                           }

                           var6 = var10;
                           if (!var3) {
                              break;
                           }
                        }

                        var7++;
                        if (var3) {
                           break;
                        }
                     }

                     var10 = var6;
                  }

                  if (!var10) {
                     var5 = a(16746, 6439);
                  }
               }
            }
         }
      }

      if (var5 == null) {
         this.B = 0;
         return true;
      }

      t var12;
      label128: {
         this.g("Waiting for Orders: " + var5);
         int var11 = ++this.B;
         if (!var3) {
            if (var11 <= 60) {
               return false;
            }

            var12 = this;
            if (var3) {
               break label128;
            }

            var11 = ++this.EW;
         }

         if (var11 <= 3) {
            String var13 = a(16710, -30949);
            String var10001 = a(16752, 13787);
            Object[] var10002 = new Object[]{var5, this.i.gui.screen().getTitle().getString(), null, null, null, null};
            Object[] var10003 = var10002;
            byte var10004 = 2;
            int var10005 = var1.containerId;
            if (!var3) {
               var10002[2] = var1.containerId;
               var10003 = var10002;
               var10004 = 3;
               var10005 = this.w == var1 ? 1 : 0;
            }

            var10003[var10004] = Boolean.valueOf((var10005 != 0));
            var10002[4] = this.EW;
            var10002[5] = 3;
            gw.b(var13, var10001, var10002);
            this.B = 0;
            this.V();
            return false;
         }

         var12 = this;
      }

      var12.F("The Orders menu did not load " + var5 + " after 3 reloads. Progress retained.");
      return false;
   }

   private void V(ChestMenu var1) {
      int var3 = 0;
      boolean var2 = iq.Mk;

      while (var3 < 45 && var3 < var1.getRowCount() * 9) {
         ItemStack var4 = var1.getSlot(var3).getItem();
         if (!var2) {
            label48:
            if (!var4.isEmpty()) {
               ItemStack var10000 = var4;
               if (!var2) {
                  if (!gv.D(f(var4), this.F, V(var4))) {
                     break label48;
                  }

                  var10000 = var4;
               }

               String var5 = U(var10000);
               if (var2) {
                  return;
               }

               if (!this.p.contains(var5)) {
                  this.EB = var5;
                  this.W = 0;
                  this.g("Opening your " + var4.getHoverName().getString() + " order");
                  gw.a(a(16710, -30949), a(16747, -2830), new Object[]{var3, var5});
                  this.m(var1, var3, ((net.minecraft.world.inventory.ContainerInput)null).PICKUP, ((com.larpclient.loader.features.q3.t.i)null).V);
                  return;
               }
            }

            var3++;
         }

         if (var2) {
            break;
         }
      }

      String var6;
      label30: {
         this.R = true;
         t var10001 = this;
         if (!var2) {
            if (this.p.isEmpty()) {
               var6 = "You have no " + this.F + " orders with items to collect.";
               break label30;
            }

            var10001 = this;
         }

         var6 = "All " + var10001.F + " orders are empty.";
      }

      this.k(var6);
      gw.C(a(16710, -30949), a(16652, -8087), new Object[]{this.p.size(), this.j, this.C});
      this.V();
   }

   private void S(ChestMenu var1) {
      t var10 = null;
      t var11 = null;
      t var8 = null;
      t var9 = null;
      int var3 = 0;
      int var4 = -1;
      boolean var2 = iq.Mk;
      int var5 = 0;

      while (true) {
         if (var5 < 45) {
            if (var2) {
               break;
            }

            label118: {
               label117: {
                  int var10000 = (var1.getSlot(var5).getItem().isEmpty() ? 1 : 0);
                  if (!var2) {
                     if (var10000 != 0) {
                        break label117;
                     }

                     var3++;
                     if (var2) {
                        break label118;
                     }

                     var10000 = var4;
                  }

                  if (var10000 < 0) {
                     var4 = var5;
                  }
               }

               var5++;
            }

            if (!var2) {
               continue;
            }
         }

         var5 = this.a(var1, com.larpclient.gv.p.W);
         break;
      }

      int var6 = this.a(var1, com.larpclient.gv.p.q);
      int var7 = (var1.getCarried().isEmpty() ? 1 : 0);
      if (!var2) {
         if (var7 == 0) {
            this.H(var1);
            return;
         }

         var7 = var3;
      }

      label129: {
         if (!var2) {
            if (var7 == 0) {
               label76: {
                  if (!var2) {
                     if (var6 >= 0) {
                        var11 = this;
                        if (var2) {
                           break label76;
                        }

                        if (++this.W <= 3) {
                           this.g(a(16732, -15046));
                           this.V(var1, ((com.larpclient.gv.p)null).q, ((com.larpclient.loader.features.q3.t.i)null).W);
                           return;
                        }
                     }

                     this.p.add(this.EB);
                  }

                  this.k(a(16733, 27623));
                  gw.C(a(16659, -24525), a(16654, 17157), new Object[]{this.j, this.EB});
                  var11 = this;
               }

               var11.S();
               return;
            }

            var8 = this;
            if (var2) {
               break label129;
            }

            this.W = 0;
            var7 = var5;
         }

         if (var7 >= 0) {
            var9 = this;
            label84:
            if (!var2) {
               if (this.o()) {
                  var9 = this;
                  if (var2) {
                     break label84;
                  }

                  if (this.E7) {
                     this.V();
                     return;
                  }
               }

               var9 = this;
            }

            if (!var2) {
               if (var9.o() && var3 + this.G() > this.j()) {
                  this.k("The selected shulkers have room for " + this.j() + " stacks; this page has " + var3 + ". Select more shulkers to continue.");
                  gw.C(a(16710, -30949), a(16705, -14830), new Object[]{var3, this.G(), this.j()});
                  this.R = true;
                  this.EH = true;
                  this.V();
                  return;
               }

               this.g("Dropping page " + (this.j + 1));
               this.V(var1, ((com.larpclient.gv.p)null).W, ((com.larpclient.loader.features.q3.t.i)null).W);
               this.j++;
               var9 = this;
            }

            var9.E7 = true;
            gw.a(a(16710, -30949), a(16754, 2758), new Object[]{this.j, var3});
            return;
         }

         var8 = this;
      }

      if (!var2) {
         if (var8.b() == 0) {
            var10 = this;
            label93:
            if (!var2) {
               if (this.o()) {
                  var10 = this;
                  if (var2) {
                     break label93;
                  }

                  if (this.L()) {
                     this.V();
                     return;
                  }
               }

               var10 = this;
            }

            var10.F(a(16742, 27917));
            return;
         }

         this.g(a(16717, 5721));
         var8 = this;
      }

      var8.m(var1, var4, ((net.minecraft.world.inventory.ContainerInput)null).PICKUP, ((com.larpclient.loader.features.q3.t.i)null).W);
   }

   private void H(ChestMenu var1) {
      boolean var10000 = iq.Mk;
      int var3 = var1.getRowCount() * 9;
      boolean var2 = var10000;

      while (true) {
         if (var3 < var1.slots.size()) {
            Slot var4 = var1.getSlot(var3);
            if (var2) {
               break;
            }

            if (!var2) {
               label29:
               if (var4.container == this.i.player.getInventory()) {
                  Slot var5 = var4;
                  if (!var2) {
                     if (var4.getContainerSlot() >= 36) {
                        break label29;
                     }

                     var5 = var4;
                  }

                  if (var5.getItem().isEmpty()) {
                     this.m(var1, var3, ((net.minecraft.world.inventory.ContainerInput)null).PICKUP, ((com.larpclient.loader.features.q3.t.i)null).W);
                     this.C++;
                     return;
                  }
               }

               var3++;
            }

            if (!var2) {
               continue;
            }
         }

         this.F(a(16753, 32587));
         break;
      }
   }

   private int a(ChestMenu var1, com.larpclient.gv.p var2) {
      int var4 = -1;
      boolean var3 = iq.Mk;
      int var10000 = var1.getRowCount();
      if (!var3) {
         var10000 = (var10000 == 6 ? 45 : (0 != 0) ? 1 : 0);
      }

      int var5 = var10000;

      while (true) {
         if (var5 < var1.getRowCount() * 9) {
            ItemStack var6 = var1.getSlot(var5).getItem();
            if (!var3) {
               var10000 = (var6.isEmpty() ? 1 : 0);
               if (var3) {
                  break;
               }

               if (var10000 == 0 && gv.d(f(var6), var6.getHoverName().getString()) == var2) {
                  var10000 = var4;
                  if (!var3) {
                     if (var4 >= 0) {
                        return -2;
                     }

                     var10000 = var5;
                  }

                  var4 = var10000;
               }

               var5++;
            }

            if (!var3) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   private void V(ChestMenu var1, com.larpclient.gv.p var2, i var3) {
      int var10000 = (iq.Mk ? 1 : 0);
      int var5 = this.a(var1, var2);
      boolean var4 = (var10000 != 0);
      var10000 = var5;
      if (!var4) {
         if (var5 == -2) {
            this.F("Two " + var2 + " buttons found; this menu layout needs review.");
            return;
         }

         var10000 = var5;
      }

      if (var10000 < 0) {
         this.F("No " + var2 + " button in this menu.");
      } else {
         this.m(var1, var5, ContainerInput.PICKUP, var3);
      }
   }

   private void m(AbstractContainerMenu var1, int var2, ContainerInput var3, i var4) {
      boolean var5 = iq.Mk;
      ItemStack var6 = var1.getSlot(var2).getItem();
      if (!var5) {
         if (var2 < 54 && var1 instanceof ChestMenu && gv.d(f(var6), var6.getHoverName().getString()) == com.larpclient.gv.p.F) {
            this.F(a(16721, -18519));
            return;
         }

         this.Eo = var4;
         this.EM = var1.containerId;
         this.Ew = 0;
         this.B = this.EW = 0;
         this.i.gameMode.handleContainerInput(var1.containerId, var2, 0, var3, this.i.player);
         this.V = q(var1);
      }
   }

   private void S() {
      this.EB = "";
      this.W = 0;
      this.V();
   }

   private void V() {
      this.a = true;
      this.y = 0;
      this.Eo = null;
      this.K = 0;
      this.Eb = 0;
      this.X = 0;
      this.Q();
   }

   private void Q() {
      t var2;
      label24: {
         boolean var1 = iq.Mk;
         Minecraft var10000 = this.i;
         if (!var1) {
            if (this.i.player.containerMenu == this.i.player.inventoryMenu) {
               return;
            }

            var2 = this;
            if (var1) {
               break label24;
            }

            var10000 = this.i;
         }

         if (!var10000.player.containerMenu.getCarried().isEmpty()) {
            return;
         }

         var2 = this;
      }

      var2.i.player.closeContainer();
   }

   private ChestMenu S$ChestMenu() {
      int var10000 = (iq.Mk ? 1 : 0);
      Screen var4 = this.i.gui.screen();
      boolean var1 = (var10000 != 0);
      Screen var7 = var4;
      if (!var1) {
         if (!(var4 instanceof ContainerScreen)) {
            return null;
         }

         var7 = var4;
      }

      ContainerScreen var2 = (ContainerScreen)var7;
      AbstractContainerMenu var5 = this.i.player.containerMenu;
      AbstractContainerMenu var8 = var5;
      if (!var1) {
         if (!(var5 instanceof ChestMenu)) {
            return null;
         }

         var8 = var5;
      }

      ChestMenu var3 = (ChestMenu)var8;
      if (var2.getMenu() == var3) {
         label38: {
            var10000 = var3.getRowCount();
            if (!var1) {
               if (var10000 == 6) {
                  break label38;
               }

               var10000 = var3.getRowCount();
            }

            if (var10000 != 3) {
               return null;
            }
         }

         com.larpclient.gv.a var6 = gv.A(var2.getTitle().getString());
         return var6 == com.larpclient.gv.a.b && !gv.l(var2.getTitle().getString()).startsWith(a(16718, -28659)) ? null : var3;
      } else {
         return null;
      }
   }

   private boolean w() {
      boolean var1 = iq.Mk;
      Gui var10000 = this.i.gui;
      if (!var1) {
         if (this.i.gui.screen() instanceof ShulkerBoxScreen) {
            return this.P != null;
         }

         var10000 = this.i.gui;
      }

      if (!var1) {
         if (var10000.screen() == null) {
            return false;
         }

         var10000 = this.i.gui;
      }

      return gv.A(var10000.screen().getTitle().getString()) != com.larpclient.gv.a.b;
   }

   private void X() {
      t var4 = null;
      t var6 = null;
      boolean var1;
      int var2;
      int var3;
      int var10000 = (iq.Mk ? 1 : 0);
      this.g(a(16725, -32452));
      var1 = (var10000 != 0);
      var2 = this.N();
      var3 = this.b$I();
      label100:
      if (!var1) {
         if (var3 > 0) {
            var3 = this.u;
            if (var1) {
               break label100;
            }

            if (this.u < 120) {
               var3 = var2;
               if (!var1) {
                  if (var2 > 0) {
                     return;
                  }

                  var3 = this.u;
               }

               if (var1) {
                  break label100;
               }

               if (var3 < 10) {
                  return;
               }
            }
         }

         var3 = var2;
      }

      label117: {
         if (!var1) {
            label81: {
               if (var3 > 0) {
                  var4 = this;
                  if (var1) {
                     break label81;
                  }

                  if (this.b$I() > 0) {
                     gw.b(a(16710, -30949), a(16741, 27134), new Object[]{var2});
                  }
               }

               var4 = this;
            }

            if (var1) {
               break label117;
            }

            var3 = var4.b$I();
         }

         label66:
         if (var3 != 0) {
            var10000 = (this.R ? 1 : 0);
            label72:
            if (!var1) {
               if (this.R) {
                  var10000 = (this.L() ? 1 : 0);
                  if (var1) {
                     break label72;
                  }

                  if (var10000 != 0) {
                     break label66;
                  }
               }

               var10000 = var2;
            }

            label111: {
               if (!var1) {
                  label54: {
                     if (var10000 > 0) {
                        var6 = this;
                        if (var1) {
                           break label54;
                        }

                        if (!this.L()) {
                           this.F(a(16736, 18461));
                           return;
                        }
                     }

                     var6 = this;
                  }

                  if (var1) {
                     break label111;
                  }

                  var10000 = (var6.R ? 1 : 0);
               }

               if (var10000 != 0) {
                  this.c();
                  return;
               }

               var6 = this;
            }

            var6.z();
            return;
         }

         var4 = this;
      }

      var4.D();
   }

   private void z() {
      this.E7 = false;
      this.J(((com.larpclient.loader.features.q3.t.j)null).m);
   }

   private void c() {
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         if (this.L()) {
            this.D();
            if (!var1) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.M();
   }

   private void D() {
      t var9 = null;
      this.P = null;
      this.W();
      boolean var10000 = iq.Mk;
      Vec3 var2 = this.i.player.position();
      double var3 = Double.MAX_VALUE;
      Iterator var5 = this.H.shulkers().iterator();
      boolean var1 = var10000;

      while (true) {
         if (var5.hasNext()) {
            BlockPos var6 = (BlockPos)var5.next();
            var9 = this;
            if (var1) {
               break;
            }

            if (!var1) {
               if (this.b.contains(var6)) {
                  continue;
               }

               var9 = this;
            }

            label77: {
               if (!var1) {
                  if (var9.Ei) {
                     if (this.e.containsKey(var6)) {
                        continue;
                     }
                     break label77;
                  }

                  var9 = this;
               }

               if (var9.f.contains(var6)) {
                  continue;
               }
            }

            label71: {
               double var7 = Vec3.atCenterOf(var6).distanceToSqr(var2);
               if (!var1) {
                  if (!(var7 < var3)) {
                     break label71;
                  }

                  var3 = var7;
               }

               this.P = var6;
            }

            if (!var1) {
               continue;
            }
         }

         var9 = this;
         break;
      }

      if (!var1) {
         if (var9.P == null) {
            t var10 = this;
            if (!var1) {
               if (this.Ei) {
                  this.Ei = false;
                  this.J(((com.larpclient.loader.features.q3.t.j)null).I);
                  return;
               }

               this.EH = true;
               if (var1) {
                  return;
               }

               var10 = this;
            }

            if (var10.S(this.ED) > 0.4) {
               this.J(((com.larpclient.loader.features.q3.t.j)null).I);
               this.k(a(16661, 16717));
               this.R = true;
               return;
            }

            this.F(a(16719, 24159));
            return;
         }

         var9 = this;
      }

      if (!var1) {
         if (!var9.Ei) {
            this.EQ++;
         }

         this.q = this.J = false;
         this.U = this.Ex = this.Y = this.Z = 0;
         this.g = null;
         this.o.clear();
         this.EU = Double.MAX_VALUE;
         this.O = 0;
         var9 = this;
      }

      var9.J(((com.larpclient.loader.features.q3.t.j)null).L);
      gw.a(a(16710, -30949), a(16650, 3555), new Object[]{this.EQ, this.P.toShortString(), this.G()});
   }

   private void r() {
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         if (!this.X(this.P)) {
            this.s(a(16671, -3852));
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.i.gui.screen() != null) {
            this.g(a(16757, 7150));
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.D$Z()) {
            return;
         }

         var10000 = this;
      }

      var10000.g(this.Ei ? a(16751, 21743) : a(16748, 1853));
      var10000 = this;
      label75:
      if (!var1) {
         if (this.n()) {
            var10000 = this;
            if (var1) {
               break label75;
            }

            if (this.d(this.i.player.getEyePosition()) != null) {
               this.E_ = this.h = 0;
               this.Ev = false;
               this.J(((com.larpclient.loader.features.q3.t.j)null).x);
               return;
            }
         }

         var10000 = this;
      }

      label68:
      if (!var1) {
         if (var10000.g != null) {
            var10000 = this;
            if (var1) {
               break label68;
            }

            if (this.S(this.g) < 0.15) {
               var10000 = this;
               if (var1) {
                  break label68;
               }

               if (Math.abs(this.i.player.getY() - this.g.y) < 0.35) {
                  this.o.add(this.g);
                  gw.a(a(16710, -30949), a(16645, -15856), new Object[]{this.P.toShortString(), this.i.player.getEyePosition(), this.g});
                  this.g = null;
               }
            }
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.g == null) {
            this.g = this.e();
            this.EU = Double.MAX_VALUE;
            this.O = 0;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.g == null) {
            gw.b(a(16710, -30949), a(16656, 14481), new Object[]{this.P.toShortString(), this.i.player.getEyePosition(), this.J(), this.o.size()});
            this.s(a(16665, 28484));
            return;
         }

         var10000 = this;
      }

      var10000.j(this.g, 0.1);
   }

   private void x() {
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         if (!this.X(this.P)) {
            this.s(a(16758, 27759));
            return;
         }

         var10000 = this;
      }

      label152: {
         label153: {
            Screen var4 = var10000.i.gui.screen();
            boolean var11 = var4 instanceof ShulkerBoxScreen;
            if (!var1) {
               label142: {
                  if (var11) {
                     ShulkerBoxScreen var2 = (ShulkerBoxScreen)var4;
                     var10000 = this;
                     if (var1) {
                        break label142;
                     }

                     if (this.i.player.containerMenu instanceof ShulkerBoxMenu var3) {
                        if (var1) {
                           return;
                        }

                        if (var2.getMenu() == var3) {
                           this.Ev = false;
                           this.x = this.r$I();
                           this.J(((com.larpclient.loader.features.q3.t.j)null).D);
                           return;
                        }
                     }
                  }

                  var10000 = this;
               }

               if (var1) {
                  break label153;
               }

               var11 = var10000.n();
            }

            if (!var11) {
               var10000 = this;
               if (var1) {
                  break label153;
               }

               if (!this.Ev) {
                  this.g = null;
                  this.EU = Double.MAX_VALUE;
                  this.O = 0;
                  this.J(((com.larpclient.loader.features.q3.t.j)null).L);
                  return;
               }
            }

            var10000 = this;
            if (var1) {
               break label152;
            }

            this.g(a(16704, 28832));
            var10000 = this;
         }

         if (var10000.Ev) {
            var10000 = this;
            int var10001 = this.M + 1;
            if (!var1) {
               if ((this.M = var10001) <= 60) {
                  return;
               }

               var10000 = this;
               if (var1) {
                  break label152;
               }

               this.Ev = false;
               var10000 = this;
               var10001 = this.h + 1;
            }

            if ((var10000.h = var10001) >= 3) {
               this.s(a(16755, -24968));
               return;
            }
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.i.gui.screen() != null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.D$Z()) {
            return;
         }

         var10000 = this;
      }

      BlockHitResult var7 = var10000.d(this.i.player.getEyePosition());
      if (!var1) {
         if (var7 != null) {
            label156: {
               Vec3 var8 = V(this.P, var7);
               float[] var10 = h_.J(this.i.player.getEyePosition(), var8);
               h_.S(this.EY, com.larpclient.h_.d.x, var10[0], var10[1], 0.5);
               BlockHitResult var5 = q7.a(this.P, this.J());
               if (!var1) {
                  if (var5 != null) {
                     var10000 = this;
                     if (!var1) {
                        if (++this.E_ < 2) {
                           return;
                        }

                        var10000 = this;
                     }

                     if (!var1) {
                        if (var10000.i.player.isShiftKeyDown()) {
                           return;
                        }

                        var10000 = this;
                     }

                     boolean var6 = q7.D(var10000.EY, () -> {
                        boolean var2x = iq.Mk;
                        t var10000x = this;
                        if (!var2x) {
                           if (!this.i.gameMode.useItemOn(this.i.player, InteractionHand.MAIN_HAND, var5).consumesAction()) {
                              return;
                           }

                           var10000x = this;
                        }

                        ek.m(var10000x.i.player, InteractionHand.MAIN_HAND);
                     }, () -> this.i.gui.screen() == null);
                     if (!var1) {
                        if (!var6) {
                           return;
                        }

                        this.Ev = true;
                     }

                     this.M = 0;
                     return;
                  }

                  var10000 = this;
                  if (var1) {
                     break label156;
                  }

                  this.E_ = 0;
               }

               if (this.u <= 60) {
                  return;
               }

               var10000 = this;
            }

            var10000.s(a(16765, 27628));
            return;
         }

         this.g = null;
         this.J(((com.larpclient.loader.features.q3.t.j)null).L);
      }
   }

   private void C() {
      t var13;
      label222: {
         boolean var10000 = iq.Mk;
         Screen var4 = this.i.gui.screen();
         boolean var1 = var10000;
         label205:
         if (!var1) {
            if (var4 instanceof ShulkerBoxScreen var2) {
               if (var1) {
                  break label205;
               }

               if (this.i.player.containerMenu instanceof ShulkerBoxMenu var3) {
                  if (var1) {
                     break label205;
                  }

                  if (var2.getMenu() == var3) {
                     label212: {
                        this.g(this.Ei ? a(16761, -15702) : a(16729, -13970));
                        int var14 = (var3.getCarried().isEmpty() ? 1 : 0);
                        if (!var1) {
                           if (var14 == 0) {
                              this.F(a(16655, -4584));
                              return;
                           }

                           var13 = this;
                           if (var1) {
                              break label212;
                           }

                           var14 = this.x;
                        }

                        if (var14 > 0) {
                           var13 = this;
                           if (var1) {
                              break label212;
                           }

                           if (--this.x > 0) {
                              return;
                           }
                        }

                        var13 = this;
                     }

                     if (!var1) {
                        if (var13.Ei) {
                           this.G(var3);
                           this.i.player.closeContainer();
                           this.D();
                           return;
                        }

                        var13 = this;
                     }

                     label176:
                     if (!var1) {
                        label174:
                        if (var13.q) {
                           int var8 = this.V(var3);
                           int var5 = this.i(var3);
                           int var6 = Math.max(0, var8 - this.s);
                           this.A = this.A + Math.max(0, var5 - this.Q);
                           gw.C(a(16710, -30949), a(16644, -3760), new Object[]{this.P.toShortString(), var6, this.s, var8, this.G()});
                           this.s = var8;
                           this.Q = var5;
                           this.G(var3);
                           var13 = this;
                           if (!var1) {
                              this.q = false;
                              this.Ex = 0;
                              if (var6 > 0) {
                                 this.Y = 0;
                                 if (!var1) {
                                    break label174;
                                 }
                              }

                              var13 = this;
                           }

                           if (var1) {
                              break label176;
                           }

                           if (++var13.Y > 3) {
                              var13 = this;
                              if (var1) {
                                 break label176;
                              }

                              if (this.L()) {
                                 this.F(a(16728, -5466));
                                 return;
                              }
                           }
                        }

                        var13 = this;
                     }

                     if (!var1) {
                        if (!var13.J) {
                           this.s = this.V(var3);
                           this.Q = this.i(var3);
                           this.J = true;
                        }

                        var13 = this;
                     }

                     int var16 = var13.Ex;
                     if (!var1) {
                        if (var13.Ex >= 36) {
                           this.T();
                           return;
                        }

                        var16 = 27;
                     }

                     int var9 = var16;

                     label227: {
                        label158: {
                           while (true) {
                              if (var9 < var3.slots.size()) {
                                 Slot var11 = var3.getSlot(var9);
                                 ItemStack var12 = var11.getItem();
                                 if (var1) {
                                    break;
                                 }

                                 if (!var1) {
                                    label150:
                                    if (this.T(var12)) {
                                       label148: {
                                          if (var11.container == this.i.player.getInventory()) {
                                             var13 = this;
                                             if (var1) {
                                                break label148;
                                             }

                                             if (this.E4.contains(var11.getContainerSlot())) {
                                                break label150;
                                             }
                                          }

                                          var13 = this;
                                       }

                                       if (var1) {
                                          break label227;
                                       }

                                       if (var13.t(var3, var12)) {
                                          this.i.gameMode.handleContainerInput(var3.containerId, var9, 0, ContainerInput.QUICK_MOVE, this.i.player);
                                          this.Ex++;
                                          this.U = 0;
                                          var13 = this;
                                          break label227;
                                       }
                                    }

                                    var9++;
                                 }

                                 if (!var1) {
                                    continue;
                                 }
                              }

                              var13 = this;
                              if (var1) {
                                 break label158;
                              }

                              if (!this.L()) {
                                 var13 = this;
                                 if (var1) {
                                    break label158;
                                 }

                                 if (++this.U < Math.max(10, this.H.fillDelay())) {
                                    this.g(a(16715, 25674));
                                    return;
                                 }
                              }
                              break;
                           }

                           var13 = this;
                        }

                        if (!var1) {
                           if (var13.Ex > 0) {
                              this.T();
                              return;
                           }

                           this.G(var3);
                           var13 = this;
                        }

                        label220: {
                           boolean var10 = var13.L();
                           if (!var1) {
                              if (var10) {
                                 this.f.add(this.P);
                                 this.k("Shulker full (" + this.f.size() + "/" + this.H.shulkers().size() + ").");
                              }

                              var13 = this;
                              if (var1) {
                                 break label220;
                              }

                              this.i.player.closeContainer();
                              gw.a(a(16710, -30949), a(16762, -11321), new Object[]{this.P.toShortString(), var10, this.G()});
                           }

                           if (var10) {
                              this.D();
                              if (!var1) {
                                 return;
                              }
                           }

                           var13 = this;
                        }

                        var13.J(((com.larpclient.loader.features.q3.t.j)null).I);
                        return;
                     }

                     var13.x = this.H.fillDelay();
                     return;
                  }
               }
            }

            var13 = this;
            if (var1) {
               break label222;
            }

            this.e.remove(this.P);
         }

         if (++this.Z > 3) {
            this.s(a(16735, -3686));
            return;
         }

         this.g = null;
         this.EU = Double.MAX_VALUE;
         this.O = 0;
         var13 = this;
      }

      var13.J(((com.larpclient.loader.features.q3.t.j)null).L);
   }

   private void T() {
      this.q = true;
      this.Ev = false;
      this.E_ = this.h = 0;
      this.i.player.closeContainer();
      this.J(((com.larpclient.loader.features.q3.t.j)null).x);
      gw.a(a(16710, -30949), a(16649, -8558), new Object[]{this.P.toShortString()});
   }

   private int V(ShulkerBoxMenu var1) {
      int var3 = 0;
      boolean var2 = iq.Mk;
      int var4 = 0;

      int var10000;
      while (true) {
         if (var4 < 27) {
            var10000 = (this.T(var1.getSlot(var4).getItem()) ? 1 : 0);
            if (var2) {
               break;
            }

            label21: {
               if (!var2) {
                  if (var10000 == 0) {
                     break label21;
                  }

                  var10000 = var3 + var1.getSlot(var4).getItem().getCount();
               }

               var3 = var10000;
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private int i(ShulkerBoxMenu var1) {
      int var3 = 0;
      boolean var2 = iq.Mk;
      int var4 = 0;

      int var10000;
      while (true) {
         if (var4 < 27) {
            var10000 = (this.T(var1.getSlot(var4).getItem()) ? 1 : 0);
            if (var2) {
               break;
            }

            if (var10000 != 0) {
               var3++;
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private boolean t(ShulkerBoxMenu var1, ItemStack var2) {
      int var4 = 0;
      boolean var3 = iq.Mk;

      while (var4 < 27) {
         label56: {
            Slot var5 = var1.getSlot(var4);
            ItemStack var6 = var5.getItem();
            ItemStack var10000 = var6;
            if (!var3) {
               boolean var7 = var6.isEmpty();
               if (var3) {
                  return var7;
               }

               if (var7) {
                  if (var5.mayPlace(var2)) {
                     return true;
                  }
                  break label56;
               }

               var10000 = var6;
            }

            if (!var3) {
               if (!ItemStack.isSameItemSameComponents(var10000, var2)) {
                  break label56;
               }

               var10000 = var6;
            }

            int var8 = var10000.getCount();
            if (var3) {
               return (var8 != 0);
            }

            if (var8 < var5.getMaxStackSize(var6)) {
               return true;
            }
         }

         var4++;
         if (var3) {
            break;
         }
      }

      return false;
   }

   private void s(String var1) {
      this.b.add(this.P);
      this.e.remove(this.P);
      this.f.remove(this.P);
      this.k("Skipped a shulker that " + var1 + ".");
      gw.b(a(16710, -30949), a(16707, 12975), new Object[]{this.P.toShortString(), var1});
      this.D();
   }

   private void G() {
      boolean var10000 = iq.Mk;
      this.g(a(16730, 10705));
      boolean var1 = var10000;
      t var2 = this;
      if (!var1) {
         if (this.S(this.ED) > 0.3) {
            this.j(this.ED, 0.3);
            return;
         }

         var2 = this;
      }

      label51:
      if (!var1) {
         if (var2.o()) {
            var2 = this;
            if (var1) {
               break label51;
            }

            if (this.N() > 0) {
               var2 = this;
               if (var1) {
                  break label51;
               }

               if (this.b$I() > 0) {
                  this.J(((com.larpclient.loader.features.q3.t.j)null).B);
                  return;
               }
            }
         }

         var2 = this;
      }

      label41:
      if (!var1) {
         if (var2.L()) {
            var2 = this;
            if (var1) {
               break label41;
            }

            if (this.H.shulkers().stream().anyMatch(var1x -> {
               boolean var2x = iq.Mk;
               Set var10000x = this.f;
               if (!var2x) {
                  if (this.f.contains(var1x)) {
                     return false;
                  }

                  var10000x = this.b;
               }

               boolean var3 = var10000x.contains(var1x);
               return var2x ? var3 : !var3;
            })) {
               this.D();
               return;
            }
         }

         var2 = this;
      }

      if (!var1) {
         if (!var2.R) {
            this.z();
            return;
         }

         var2 = this;
      }

      var2.M();
   }

   private void M() {
      boolean var1;
      t var10000;
      var1 = iq.Mk;
      var10000 = this;
      label45:
      if (!var1) {
         if (this.o()) {
            var10000 = this;
            if (var1) {
               break label45;
            }

            if (this.S(this.ED) > 0.3) {
               this.J(((com.larpclient.loader.features.q3.t.j)null).I);
               return;
            }
         }

         var10000 = this;
      }

      label51: {
         label26:
         if (!var1) {
            label35: {
               if (var10000.o()) {
                  var10000 = this;
                  if (var1) {
                     break label51;
                  }

                  if (this.L()) {
                     break label35;
                  }

                  var10000 = this;
                  if (var1) {
                     break label26;
                  }

                  if (this.N() > 0) {
                     break label35;
                  }
               }

               var10000 = this;
               break label26;
            }

            var10000 = this;
            break label51;
         }

         var10000.J(((com.larpclient.loader.features.q3.t.j)null).U);
         return;
      }

      var10000.F(a(16669, -9413));
   }

   private void J() {
      t var2;
      label52: {
         boolean var1;
         var1 = iq.Mk;
         var2 = this;
         label32:
         if (!var1) {
            label43: {
               this.g(a(16714, 26577));
               if (this.o()) {
                  var2 = this;
                  if (var1) {
                     break label32;
                  }

                  if (this.u < 20) {
                     var2 = this;
                     if (var1) {
                        break label52;
                     }

                     if (Math.abs(Mth.wrapDegrees(this.i.player.getYRot() - this.D)) > 1.0F) {
                        break label43;
                     }

                     var2 = this;
                     if (var1) {
                        break label32;
                     }

                     if (Math.abs(this.i.player.getXRot() - this.G) > 1.0F) {
                        break label43;
                     }
                  }
               }

               var2 = this;
               break label32;
            }

            var2 = this;
            break label52;
         }

         String var3;
         label25: {
            t var10003 = this;
            if (!var1) {
               if (!this.o()) {
                  var3 = ".";
                  break label25;
               }

               var10003 = this;
            }

            var3 = ", " + var10003.A + " stacks stored in " + this.EQ + " trips.";
         }

         var2.x("Done: " + this.j + " pages dropped, " + this.C + " stacks taken" + var3);
         gw.C(a(16710, -30949), a(16657, -17597), new Object[]{this.j, this.C, this.A, this.EQ});
         this.H.resumable(false);
         this.EY.disable();
         return;
      }

      h_.S(var2.EY, com.larpclient.h_.d.x, this.D, this.G, 0.5);
   }

   private void j(Vec3 var1, double var2) {
      boolean var13 = false;
      boolean var4 = iq.Mk;
      t var10000 = this;
      if (!var4) {
         if (this.D$Z()) {
            return;
         }

         var10000 = this;
      }

      label89: {
         double var5;
         label84: {
            var5 = var10000.S(var1);
            double var16;
            int var9 = (var16 = var5 - (this.EU - 0.05)) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
            if (!var4) {
               if (var9 < 0) {
                  this.EU = var5;
                  this.O = 0;
                  if (!var4) {
                     break label84;
                  }
               }

               var10000 = this;
               if (var4) {
                  break label89;
               }

               var9 = ++this.O;
            }

            if (var9 > 50) {
               var10000 = this;
               break label89;
            }
         }

         Vec3 var7 = var1.subtract(this.i.player.position());
         float var8 = (float)Math.toDegrees(Math.atan2(var7.z, var7.x)) - 90.0F;
         h_.S(this.EY, com.larpclient.h_.d.x, var8, 25.0F, 0.35);
         float var17;
         int var10001 = (var17 = Math.abs(Mth.wrapDegrees(this.i.player.getYRot() - var8)) - 35.0F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
         if (!var4) {
            var10001 = var10001 < 0 ? 1 : 0;
         }

         label71: {
            label91: {
               this.z = (var10001 != 0);
               t var11 = this;
               if (!var4) {
                  if (!this.z) {
                     break label91;
                  }

                  var11 = this;
               }

               Minecraft var12 = var11.i;
               if (!var4) {
                  if (!var11.i.player.horizontalCollision) {
                     break label91;
                  }

                  var12 = this.i;
               }

               var13 = var12.player.onGround();
               if (var4) {
                  break label71;
               }

               if (var13) {
                  var13 = true;
                  break label71;
               }
            }

            var13 = false;
         }

         label55: {
            label92: {
               this.L = var13;
               double var14 = var2;
               double var10002 = 0.0;
               if (!var4) {
                  if (!(var2 > 0.0)) {
                     break label92;
                  }

                  var14 = var5;
                  var10002 = 1.0;
               }

               double var18;
               var10001 = (var18 = var14 - var10002) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
               if (var4 != false) {
                  break label55;
               }

               if (var10001 < 0) {
                  var10001 = 1;
                  break label55;
               }
            }

            var10001 = 0;
         }

         this.I = (var10001 != 0);
         return;
      }

      var10000.F(a(16648, 786));
   }

   private boolean S$Z() {
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         if (this.i.gui.screen() != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.i.isWindowActive()) {
            return false;
         }

         var10000 = this;
      }

      Options var2 = var10000.i.options;
      boolean var3 = pk.M(var2.keyUp);
      if (!var1) {
         if (!var3) {
            boolean var4 = pk.M(var2.keyDown);
            if (var1) {
               return var4;
            }

            if (!var4) {
               boolean var5 = pk.M(var2.keyLeft);
               if (var1) {
                  return var5;
               }

               if (!var5) {
                  boolean var6 = pk.M(var2.keyRight);
                  if (var1) {
                     return var6;
                  }

                  if (!var6) {
                     boolean var7 = pk.M(var2.keyJump);
                     if (var1) {
                        return var7;
                     }

                     if (!var7) {
                        return false;
                     }
                  }
               }
            }
         }

         var3 = true;
      }

      return var3;
   }

   private void J(j var1) {
      t var3;
      label27: {
         boolean var2 = iq.Mk;
         var3 = this;
         if (!var2) {
            if (this.Eu != var1) {
               gw.a(a(16710, -30949), a(16670, -26787), new Object[]{this.Eu, var1});
            }

            var3 = this;
            if (var2) {
               break label27;
            }

            this.Eu = var1;
            var3 = this;
         }

         var3.u = 0;
         if (var1 != ((com.larpclient.loader.features.q3.t.j)null).L && var1 != ((com.larpclient.loader.features.q3.t.j)null).I) {
            return;
         }

         this.EU = Double.MAX_VALUE;
         var3 = this;
      }

      var3.O = 0;
   }

   private int r$I() {
      return this.H.clickDelay();
   }

   private float J$F() {
      return this.i.player.getHealth() + this.i.player.getAbsorptionAmount();
   }

   private double J$D() {
      return Math.min(this.i.player.blockInteractionRange(), 4.5);
   }

   private double S(Vec3 var1) {
      Vec3 var2 = this.i.player.position();
      return Math.hypot(var1.x - var2.x, var1.z - var2.z);
   }

   private boolean X(BlockPos var1) {
      boolean var2 = iq.Mk;
      if (var1 != null) {
         Minecraft var10000 = this.i;
         if (!var2) {
            if (!this.i.level.hasChunkAt(var1)) {
               return false;
            }

            var10000 = this.i;
         }

         boolean var3 = var10000.level.getBlockState(var1).getBlock() instanceof ShulkerBoxBlock;
         if (var2) {
            return var3;
         }

         if (var3) {
            return true;
         }
      }

      return false;
   }

   private boolean T(ItemStack var1) {
      boolean var2 = iq.Mk;
      boolean var10000 = var1.isEmpty();
      if (!var2) {
         label46:
         if (!var10000) {
            t var4 = this;
            if (!var2) {
               if (this.F.isEmpty()) {
                  break label46;
               }

               var4 = this;
            }

            if (!var2) {
               if (var4.F.equals(this.m)) {
                  return var1.getItem() == this.n;
               }

               var4 = this;
            }

            Item var5;
            label30: {
               Identifier var3 = Identifier.tryParse(var4.F);
               var5 = var3;
               if (!var2) {
                  if (var3 == null) {
                     var5 = null;
                     break label30;
                  }

                  var5 = (Item)BuiltInRegistries.ITEM.getOptional(var3).orElse(null);
               }

               var5 = var5;
            }

            this.n = var5;
            this.m = this.F;
            return var1.getItem() == this.n;
         }

         var10000 = false;
      }

      return var10000;
   }

   private int b$I() {
      int var2 = 0;
      int var3 = 0;
      boolean var1 = iq.Mk;

      int var10000;
      while (true) {
         if (var3 < 36) {
            var10000 = (this.i.player.getInventory().getItem(var3).isEmpty() ? 1 : 0);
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

   private int G$I() {
      int var2 = 0;
      int var3 = 0;
      boolean var1 = iq.Mk;

      int var4;
      while (true) {
         if (var3 < 36) {
            label24: {
               t var10000 = this;
               if (!var1) {
                  var4 = (this.E4.contains(var3) ? 1 : 0);
                  if (var1) {
                     break;
                  }

                  if (var4 != 0) {
                     break label24;
                  }

                  var10000 = this;
               }

               if (var10000.T(this.i.player.getInventory().getItem(var3))) {
                  var2++;
               }
            }

            var3++;
            if (!var1) {
               continue;
            }
         }

         var4 = var2;
         break;
      }

      return var4;
   }

   private boolean L() {
      boolean var1 = iq.Mk;
      int var10000 = this.G$I();
      if (!var1) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private int j() {
      int var10000 = (iq.Mk ? 1 : 0);
      this.W();
      boolean var1 = (var10000 != 0);
      int var2 = 0;
      Iterator var3 = this.H.shulkers().iterator();

      while (true) {
         if (var3.hasNext()) {
            label37: {
               BlockPos var4 = (BlockPos)var3.next();
               Set var5 = this.f;
               if (!var1) {
                  var10000 = (this.f.contains(var4) ? 1 : 0);
                  if (var1) {
                     break;
                  }

                  if (var10000 != 0) {
                     break label37;
                  }

                  var5 = this.b;
               }

               var10000 = (var5.contains(var4) ? 1 : 0);
               if (!var1) {
                  if (var10000 != 0) {
                     break label37;
                  }

                  var10000 = var2 + this.e.getOrDefault(var4, 0);
               }

               var2 = var10000;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private void G(ShulkerBoxMenu var1) {
      int var3 = 0;
      int var4 = 0;
      boolean var2 = iq.Mk;

      label34: {
         t var5;
         label38: {
            while (true) {
               if (var4 < 27) {
                  ItemStack var10000 = var1.getSlot(var4).getItem();
                  if (var2) {
                     break;
                  }

                  if (var10000.isEmpty()) {
                     var3++;
                  }

                  var4++;
                  if (!var2) {
                     continue;
                  }
               }

               this.e.put(this.P, var3);
               var5 = this;
               if (var2) {
                  break label38;
               }

               this.EA.put(this.P, this.i.level.getBlockEntity(this.P));
               break;
            }

            this.b.remove(this.P);
            if (var3 == 0) {
               this.f.add(this.P);
               if (!var2) {
                  break label34;
               }
            }

            var5 = this;
         }

         var5.f.remove(this.P);
      }

      gw.C(a(16710, -30949), a(16750, 9217), new Object[]{this.P.toShortString(), var3});
   }

   private void W() {
      boolean var10000 = iq.Mk;
      Iterator var2 = this.H.shulkers().iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         label57: {
            BlockPos var3 = (BlockPos)var2.next();
            var10000 = (boolean)this;
            if (!var1) {
               if (!this.X(var3)) {
                  if (!var1) {
                     if (this.b.add(var3)) {
                        gw.b(a(16710, -30949), a(16668, 11751), new Object[]{var3.toShortString()});
                     }

                     this.e.remove(var3);
                     this.f.remove(var3);
                     this.EA.remove(var3);
                  }

                  if (!var1) {
                     break label57;
                  }
               }

               var10000 = (boolean)this;
            }

            if (!var1) {
               if (!var10000.EA.containsKey(var3) || var1) {
                  break label57;
               }

               var10000 = (boolean)this.EA.get(var3);
            }

            if (var10000 != this.i.level.getBlockEntity(var3)) {
               this.e.remove(var3);
               this.f.remove(var3);
               this.EA.remove(var3);
            }
         }

         if (var1) {
            break;
         }
      }
   }

   private static AABB l(BlockPos var0, Direction var1) {
      return new AABB(var0).expandTowards(var1.getStepX() * 0.5, var1.getStepY() * 0.5, var1.getStepZ() * 0.5).inflate(0.1);
   }

   private AABB a$AABB() {
      return l(this.P, (Direction)this.i.level.getBlockState(this.P).getValue(ShulkerBoxBlock.FACING));
   }

   private boolean n() {
      boolean var1 = iq.Mk;
      boolean var10000 = this.a$AABB().intersects(this.i.player.getBoundingBox());
      if (!var1) {
         var10000 = !var10000;
      }

      return var10000;
   }

   private Vec3 e() {
      return X(this.P, this.i.player.position(), this.i.player.getBoundingBox(), this.a(), var1 -> this.i.level.noCollision(this.i.player, var1), var1 -> {
         boolean var2 = iq.Mk;
         t var10000 = this;
         if (!var2) {
            if (this.o.contains(var1)) {
               return false;
            }

            var10000 = this;
         }

         return var10000.d(var1.add(0.0, this.i.player.getEyeHeight(), 0.0)) != null;
      });
   }

   private BlockHitResult d(Vec3 var1) {
      boolean var10000 = iq.Mk;
      double var3 = this.J$D();
      boolean var2 = var10000;
      t var6 = this;
      if (!var2) {
         if (T(this.P, var1) > var3 * var3) {
            return null;
         }

         var6 = this;
      }

      List var5 = var6.i.level.getEntities(this.i.player, new AABB(this.P).minmax(new AABB(var1, var1)).inflate(1.0), var0 -> {
         boolean var1x = iq.Mk;
         Entity var10000x = var0;
         if (!var1x) {
            if (!var0.isPickable()) {
               return false;
            }

            var10000x = var0;
         }

         boolean var2x = var10000x.isSpectator();
         return var1x ? var2x : !var2x;
      });
      return s(this.P, var1, var3, (var2x, var3x) -> {
         boolean var10000x = iq.Mk;
         BlockHitResult var5x = this.i.level.clip(new ClipContext(var2x, var3x, Block.OUTLINE, Fluid.NONE, this.i.player));
         boolean var4 = var10000x;
         if (var5x.getType() != Type.BLOCK) {
            return null;
         }

         for (Entity var7 : var5) {
            if (by.N(var2x, var5x.getLocation(), var7.getBoundingBox())) {
               return null;
            }

            if (var4) {
               break;
            }
         }

         return var5x;
      });
   }

   private static double T(BlockPos var0, Vec3 var1) {
      double var2 = Math.clamp(var1.x, var0.getX(), var0.getX() + 1.0);
      double var4 = Math.clamp(var1.y, var0.getY(), var0.getY() + 1.0);
      double var6 = Math.clamp(var1.z, var0.getZ(), var0.getZ() + 1.0);
      return var1.distanceToSqr(var2, var4, var6);
   }

   private static BlockHitResult s(BlockPos var0, Vec3 var1, double var2, BiFunction<Vec3, Vec3, BlockHitResult> var4) {
      Vec3 var25 = null;
      boolean var5 = iq.Mk;
      double var10000 = var2;
      if (!var5) {
         if (!Double.isFinite(var2)) {
            return null;
         }

         var10000 = var2;
      }

      if (!var5) {
         if (var10000 <= 0.0) {
            return null;
         }

         var10000 = T(var0, var1);
      }

      if (!(var10000 > var2 * var2 + 1.0E-7)) {
         ArrayList var6 = new ArrayList(28);
         var6.add(Vec3.atCenterOf(var0));
         Vec3 var7 = Vec3.atCenterOf(var0);

         label128:
         for (Direction var11 : Direction.values()) {
            double var12 = (var1.x - var7.x) * var11.getStepX() + (var1.y - var7.y) * var11.getStepY() + (var1.z - var7.z) * var11.getStepZ();
            var10000 = var12;
            double var10001 = 0.5;

            label126:
            while (true) {
               if (!(var10000 <= var10001)) {
                  for (Vec3 var15 : com.larpclient.rj.D(var0, var11)) {
                     var10000 = var1.distanceToSqr(var15);
                     var10001 = var2 * var2;
                     if (var5) {
                        continue label126;
                     }

                     if (!var5 && var10000 <= var10001 + 1.0E-7) {
                        var6.add(var15);
                     }

                     if (var5) {
                        break;
                     }
                  }
               }

               if (var5) {
                  break label128;
               }
               break;
            }
         }

         for (Vec3 var17 : var6) {
            Vec3 var18 = var17.subtract(var1);
            BlockHitResult var22 = var18;
            if (!var5) {
               if (var18.lengthSqr() < 1.0E-8) {
                  continue;
               }

               var22 = (BlockHitResult)var4.apply(var1, var1.add(var18.normalize().scale(var2)));
            }

            BlockHitResult var19 = var22;
            var22 = var19;
            if (!var5) {
               if (var19 == null) {
                  continue;
               }

               var22 = var19;
            }

            if (!var5) {
               if (var22.getType() != Type.BLOCK) {
                  continue;
               }

               var22 = var19;
            }

            label148: {
               byte var24 = (byte)(var22.getBlockPos().equals(var0) ? 1 : 0);
               if (!var5) {
                  if (var24 == 0) {
                     continue;
                  }

                  var25 = var1;
                  if (var5) {
                     break label148;
                  }

                  double var28;
                  var24 = (byte)((var28 = var1.distanceToSqr(var19.getLocation()) - (var2 * var2 + 1.0E-7)) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1));
               }

               if (var24 > 0) {
                  continue;
               }

               var25 = var1;
            }

            label150: {
               float[] var20 = h_.J(var25, V(var0, var19));
               BlockHitResult var13 = (BlockHitResult)var4.apply(var1, var1.add(Vec3.directionFromRotation(var20[1], var20[0]).scale(var2)));
               var22 = var13;
               if (!var5) {
                  if (var13 == null) {
                     break label150;
                  }

                  var22 = var13;
               }

               if (!var5) {
                  if (var22.getType() != Type.BLOCK) {
                     break label150;
                  }

                  var22 = var13;
               }

               byte var27 = (byte)(var22.getBlockPos().equals(var0) ? 1 : 0);
               if (!var5) {
                  if (var27 == 0) {
                     break label150;
                  }

                  double var29;
                  var27 = (byte)((var29 = var1.distanceToSqr(var13.getLocation()) - (var2 * var2 + 1.0E-7)) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1));
               }

               if (var27 <= 0) {
                  return var19;
               }
            }

            if (var5) {
               break;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static Vec3 V(BlockPos var0, BlockHitResult var1) {
      Vec3 var2 = var1.getLocation();
      return new Vec3(
         Math.clamp(var2.x, var0.getX() + 0.02, var0.getX() + 0.98),
         Math.clamp(var2.y, var0.getY() + 0.02, var0.getY() + 0.98),
         Math.clamp(var2.z, var0.getZ() + 0.02, var0.getZ() + 0.98)
      );
   }

   private static Vec3 X(BlockPos var0, Vec3 var1, AABB var2, AABB var3, Predicate<AABB> var4, Predicate<Vec3> var5) {
      int var10000 = (iq.Mk ? 1 : 0);
      Vec3 var7 = Vec3.atBottomCenterOf(var0);
      ArrayList var8 = new ArrayList(72);
      double[] var9 = new double[]{1.25, 1.8, 2.5};
      boolean var6 = (var10000 != 0);
      int var10 = var9.length;
      int var11 = 0;

      label120:
      while (true) {
         var10000 = var11;

         label117:
         while (var10000 < var10) {
            double var12 = var9[var11];
            if (var6) {
               break label120;
            }

            int[] var14 = new int[]{0, -1, 1};
            int var15 = var14.length;
            int var16 = 0;

            label114:
            while (true) {
               var10000 = var16;

               label112:
               while (true) {
                  if (var10000 >= var15) {
                     break label114;
                  }

                  var10000 = var14[var16];
                  if (var6) {
                     continue label117;
                  }

                  int var17 = var10000;
                  int var18 = -1;

                  while (var18 <= 1) {
                     var10000 = -1;
                     if (var6) {
                        continue label112;
                     }

                     int var19 = -1;

                     while (true) {
                        if (var19 <= 1) {
                           if (var6) {
                              break;
                           }

                           label101: {
                              label129: {
                                 label99: {
                                    var10000 = var18;
                                    if (!var6) {
                                       if (var18 != 0) {
                                          break label99;
                                       }

                                       var10000 = var19;
                                    }

                                    if (var10000 == 0) {
                                       break label129;
                                    }
                                 }

                                 Vec3 var20 = new Vec3(var7.x + var18 * var12, var1.y + var17, var7.z + var19 * var12);
                                 if (var6) {
                                    break label101;
                                 }

                                 AABB var21 = var2.move(var20.subtract(var1));
                                 label91:
                                 if (!var3.intersects(var21)) {
                                    Predicate var27 = var4;
                                    AABB var10001 = var21;
                                    if (!var6) {
                                       if (!var4.test(var21)) {
                                          break label91;
                                       }

                                       var27 = var4;
                                       var10001 = var21.move(0.0, -0.15, 0.0);
                                    }

                                    if (!var6 && !var27.test(var10001)) {
                                       var8.add(var20);
                                    }
                                 }
                              }

                              var19++;
                           }

                           if (!var6) {
                              continue;
                           }
                        }

                        var18++;
                        break;
                     }

                     if (var6) {
                        break;
                     }
                  }

                  var16++;
                  if (var6) {
                     break label114;
                  }
                  break;
               }
            }

            var11++;
            if (!var6) {
               continue label120;
            }
            break;
         }

         var8.sort(Comparator.comparingDouble(var1x -> var1x.distanceToSqr(var1)));
         break;
      }

      for (Vec3 var23 : var8) {
         if (var5.test(var23)) {
            return var23;
         }

         if (var6) {
            break;
         }
      }

      return null;
   }

   private boolean D$Z() {
      boolean var1 = iq.Mk;
      boolean var10000 = q7.n();
      if (!var1) {
         if (var10000) {
            var10000 = h_.D();
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }

            var10000 = h_.P(com.larpclient.h_.d.x);
            if (var1) {
               return var10000;
            }

            if (var10000) {
               return false;
            }
         }

         this.g(a(16759, -470));
         this.u = Math.max(0, this.u - 1);
         return true;
      } else {
         return var10000;
      }
   }

   private void L$V() {
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         if (!this.H.afk()) {
            this.Y();
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.EF) {
            this.c = this.i.options.pauseOnLostFocus;
            this.EF = true;
            gw.C(a(16710, -30949), a(16763, 31459), new Object[0]);
         }

         this.i.options.pauseOnLostFocus = false;
         var10000 = this;
      }

      Minecraft var2 = var10000.i;
      if (!var1) {
         if (!var10000.i.mouseHandler.isMouseGrabbed()) {
            return;
         }

         var2 = this.i;
      }

      var2.mouseHandler.releaseMouse();
   }

   private void Y() {
      boolean var1 = iq.Mk;
      t var10000 = this;
      if (!var1) {
         if (!this.EF) {
            return;
         }

         this.i.options.pauseOnLostFocus = this.c;
         var10000 = this;
      }

      var10000.EF = false;
      gw.C(a(16710, -30949), a(16756, 10491), new Object[0]);
   }

   private int N() {
      Vec3 var4;
      label14: {
         boolean var1 = iq.Mk;
         t var10000 = this;
         if (!var1) {
            if (this.ED == null) {
               var4 = this.i.player.position();
               break label14;
            }

            var10000 = this;
         }

         var4 = var10000.ED;
      }

      Vec3 var2 = var4;
      AABB var3 = new AABB(var2, var2).inflate(2.5, 1.5, 2.5);
      return this.i.level.getEntitiesOfClass(ItemEntity.class, var3, var1x -> {
         boolean var2x = iq.Mk;
         boolean var10000x = var1x.isAlive();
         if (!var2x) {
            if (!var10000x) {
               return (false ? 1 : 0);
            }

            var10000x = this.T(var1x.getItem());
         }

         return ((var2x ? var10000x : (var10000x ? (1 != 0) : 0 != 0)) ? 1 : 0);
      }).size();
   }

   private static int q(AbstractContainerMenu var0) {
      boolean var10000 = iq.Mk;
      int var2 = 31 * var0.containerId + var0.getStateId();
      boolean var1 = var10000;

      for (Slot var4 : var0.slots) {
         var2 = 31 * var2 + ItemStack.hashItemAndComponents(var4.getItem()) * 7 + var4.getItem().getCount();
         if (var1) {
            break;
         }
      }

      ItemStack var5 = var0.getCarried();
      return 31 * var2 + ItemStack.hashItemAndComponents(var5) + var5.getCount();
   }

   private static List<String> V(ItemStack var0) {
      ArrayList var6 = null;
      boolean var10000 = iq.Mk;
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

   private static String U(ItemStack var0) {
      String var5 = null;
      boolean var10000 = iq.Mk;
      StringBuilder var2 = new StringBuilder(f(var0));
      boolean var1 = var10000;
      Iterator var3 = V(var0).iterator();

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            var5 = var4;
            if (var1) {
               break;
            }

            if (!gv.l(var4).contains(a(16734, -24479))) {
               var2.append('|').append(var4);
            }

            if (!var1) {
               continue;
            }
         }

         var5 = var2.toString();
         break;
      }

      return var5;
   }

   private static String f(ItemStack var0) {
      return BuiltInRegistries.ITEM.getKey(var0.getItem()).toString();
   }

   private void N(String var1) {
      this.x(var1);
      gw.C(a(16710, -30949), a(16711, 29270), new Object[]{var1});
      this.EY.disable();
   }

   private void F(String var1) {
      gw.b(a(16710, -30949), a(16744, -22527), new Object[]{this.Eu, var1});
      this.x("Stopped: " + var1);
      this.EY.disable();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum i { V, W }

   public enum j { B, D, I, L, U, m, x }
}
