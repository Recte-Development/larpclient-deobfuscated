package com.larpclient.loader.features.q3;

import com.larpclient.gw;
import com.larpclient.kt;
import com.larpclient.qc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

@Environment(EnvType.CLIENT)
public final class i2 {
   private static  i2 A;
   private final List<Consumer<qc>> J = new ArrayList<>();
   private qc Y = qc.M;
   private boolean f;
   private boolean i;
   private long p = Long.MIN_VALUE;
   private int[] E = im.F();
   private boolean T;
   private boolean x;
   private boolean F;
   private static  String[] a;
   private static  String[] b;

   private i2() {
   }

   public static i2 D() {
      return A;
   }

   public void k(Consumer<qc> var1) {
      boolean var2 = iq.Mk;
      List var10000 = this.J;
      if (!var2) {
         if (this.J.contains(var1)) {
            return;
         }

         var10000 = this.J;
      }

      var10000.add(var1);
   }

   public synchronized void J() {
      boolean var1 = iq.Mk;
      i2 var10000 = this;
      if (!var1) {
         if (this.i) {
            return;
         }

         this.i = true;
         var10000 = this;
      }

      im.H(var10000);
      gw.C("Rig", "Casino game support ready", new Object[0]);
   }

   public void H(Minecraft var1) {
      boolean var2 = iq.Mk;
      Minecraft var10000 = var1;
      if (!var2) {
         if (var1.level == null) {
            return;
         }

         i7.d().L(var1);
         r_.C(var1);
         var10000 = var1;
      }

      r_.O(var10000);
   }

   public boolean k() {
      return this.i;
   }

   public qc T() {
      boolean var1 = iq.Mk;
      i2 var10000 = this;
      if (!var1) {
         if (!this.f) {
            return qc.M;
         }

         var10000 = this;
      }

      return var10000.Y;
   }

   public boolean L() {
      boolean var1 = iq.Mk;
      boolean var10000 = this.f;
      if (!var1) {
         if (!this.f) {
            return false;
         }

         var10000 = i3.G().M();
      }

      return var1 ? var10000 : !var10000;
   }

   public int[] n() {
      return (int[])this.E.clone();
   }

   public void S(int[] var1) {
      this.E = im.L(var1);
   }

   public void u(qc var1) {
      i2 var4 = null;
      label38: {
         boolean var2 = iq.Mk;
         qc var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label38;
            }

            var10000 = var1;
         }

         label39: {
            if (!var2) {
               if (var10000 == qc.M) {
                  break label38;
               }

               var4 = this;
               if (var2) {
                  break label39;
               }

               var10000 = this.Y;
            }

            if (var10000 == var1) {
               var4 = this;
               if (var2) {
                  break label39;
               }

               if (this.f) {
                  return;
               }
            }

            var4 = this;
         }

         qc var3 = var4.T();
         this.Y = var1;
         this.f = true;
         this.N();
         gw.C("Rig", "Active game: {} (was {})", new Object[]{var1.Y, var3.Y});
         this.Z();
         return;
      }

      this.F();
   }

   public void F() {
      boolean var2 = this.f;
      boolean var1 = iq.Mk;
      this.f = false;
      this.N();
      if (!var1) {
         this.A();
         if (var2) {
            gw.C("Rig", "Active game released: {}", new Object[]{this.Y.Y});
         }

         this.Y = qc.M;
      }
   }

   public void j() {
      r_.T();
      this.F();
      in.q().clearQueue();
      ix.J().clearQueue();
      ih.s().q(false);
      gw.C("Rig", "All games stopped", new Object[0]);
      this.Z();
   }

   private void Z() {
      boolean var10000 = iq.Mk;
      Iterator var2 = List.copyOf(this.J).iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         Consumer var3 = (Consumer)var2.next();
         var3.accept(this.T());
         if (var1) {
            break;
         }
      }
   }

   private void A() {
      this.x = false;
      this.F = false;
      r_.T();
      in.q().clearQueue();
      ix.J().clearQueue();
      i0.v().clearQueue();
      iw.b().clearQueue();
      ir.Q().clearQueue();
      i_.d().W = false;
   }

   private void i(qc var1) {
      boolean var2 = iq.Mk;
      ik.K().D(var1 == qc.K);
      n.y().r(var1 == qc.q);
      iv.p.B(var1 == qc.N);
      iv.f.B(var1 == qc.l);
      r.w().V = var1 == qc.X;
      r4.u().y = var1 == qc.j;
      k.v().U = var1 == qc.u;
      ip.q().i = var1 == qc.W;
      com.larpclient.loader.features.q3.b.x().F = var1 == qc.S;
      iz.P().P = var1 == qc.F;
      ic.S().q = var1 == qc.d;
      i7.d().n = var1 == qc.E;
      i_ var3 = i_.d();
      var3.p = var1 == qc.y;
      i_ var10000 = var3;
      if (!var2) {
         if (var3.p) {
            return;
         }

         var10000 = var3;
      }

      var10000.W = false;
   }

   private void N() {
      i2 var10001 = null;
      qc var2;
      label24: {
         label23: {
            label26: {
               boolean var1 = iq.Mk;
               var10001 = this;
               if (!var1) {
                  if (!this.f) {
                     break label26;
                  }

                  var10001 = this;
               }

               if (var1) {
                  break label23;
               }

               if (!var10001.x) {
                  var10001 = this;
                  break label23;
               }
            }

            var2 = qc.M;
            break label24;
         }

         var2 = var10001.Y;
      }

      this.i(var2);
   }

   public static boolean x() {
      i2 var1 = A;
      boolean var0 = iq.Mk;
      boolean var10000 = var1.i;
      if (!var0) {
         if (!var1.i) {
            return false;
         }

         var10000 = in.L().isSwapBusy();
      }

      if (!var0) {
         if (!var10000) {
            var10000 = ik.K().r();
            if (var0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = n.y().w();
               if (var0) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = ih.s().u();
                  if (var0) {
                     return var10000;
                  }

                  if (!var10000) {
                     return false;
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static void y() {
      i2 var1 = A;
      boolean var0 = iq.Mk;
      boolean var10000 = var1.i;
      if (!var0) {
         if (!var1.i) {
            return;
         }

         var10000 = x();
      }

      if (var10000) {
         Minecraft var2 = Minecraft.getInstance();
         Minecraft var3 = var2;
         if (!var0) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         if (!var0) {
            if (var3.player == null) {
               return;
            }

            var3 = var2;
         }

         if (var3.level != null) {
            var1.c(var2);
         }
      }
   }

   public boolean N$Z() {
      return this.x;
   }

   public void c(Minecraft var1) {
      label37: {
         boolean var2 = iq.Mk;
         Minecraft var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               break label37;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.player == null) {
               break label37;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000.level == null) {
               break label37;
            }

            var10000 = var1;
         }

         long var3 = var10000.level.getGameTime() * 31L + System.identityHashCode(var1.level);
         if (!var2) {
            if (var3 == this.p) {
               return;
            }

            this.p = var3;
            this.T = true;
            i3.G().L(var1);
            this.u();
            ih.s().A(var1);
            this.r(var1);
         }

         return;
      }

      this.b();
   }

   public void b() {
      boolean var1 = iq.Mk;
      i2 var10000 = this;
      if (!var1) {
         if (!this.T) {
            return;
         }

         this.T = false;
         this.p = Long.MIN_VALUE;
         var10000 = this;
      }

      var10000.A();
      r_.T();
      in.q().clearQueue();
      r.w().D(null);
      gw.C("Rig", "Game context lost; pending actions cleared", new Object[0]);
   }

   private void u() {
      i2 var4 = null;
      i2 var5 = null;
      boolean var1;
      boolean var3;
      var3 = iq.Mk;
      boolean var2 = i3.G().M();
      var1 = var3;
      var3 = var2;
      label52:
      if (!var1) {
         if (var2) {
            var3 = this.f;
            if (var1) {
               break label52;
            }

            if (this.f) {
               var3 = this.x;
               if (var1) {
                  break label52;
               }

               if (!this.x) {
                  this.x = true;
                  this.F = ih.s().L;
                  ih.s().q(false);
                  r_.T();
                  in.q().clearQueue();
                  ix.J().clearQueue();
                  this.N();
                  gw.C("Rig", "Looking at an unassigned dispenser; games paused", new Object[0]);
                  if (!var1) {
                     return;
                  }
               }
            }
         }

         var3 = var2;
      }

      label56: {
         label57: {
            if (!var1) {
               if (var3) {
                  return;
               }

               var4 = this;
               if (var1) {
                  break label57;
               }

               var3 = this.x;
            }

            if (!var3) {
               return;
            }

            var5 = this;
            if (var1) {
               break label56;
            }

            this.x = false;
            this.N();
            var4 = this;
         }

         if (var4.F) {
            ih.s().q(true);
         }

         var5 = this;
      }

      var5.F = false;
      gw.C("Rig", "Games resumed", new Object[0]);
   }

   private void r(Minecraft var1) {
      com.larpclient.loader.features.q3.ru var11 = null;
      com.larpclient.loader.features.q3.r7 var12 = null;
      com.larpclient.loader.features.q3.i4 var13 = null;
      com.larpclient.loader.features.q3.ir var14 = null;
      in var10 = null;
      boolean var2;
      i3 var3;
      boolean var7;
      label131: {
         label134: {
            var7 = iq.Mk;
            iv.p.j(var1);
            iv.f.j(var1);
            r.w().D(var1);
            var2 = var7;
            r4.u().s(var1);
            i_.d().E(var1);
            var3 = i3.G();
            var7 = this.L();
            if (!var2) {
               if (!var7) {
                  break label134;
               }

               var7 = k.v().U;
            }

            if (var2) {
               break label131;
            }

            if (var7) {
               var7 = true;
               break label131;
            }
         }

         var7 = false;
      }

      boolean var4;
      label120: {
         label135: {
            var4 = var7;
            var7 = this.L();
            if (!var2) {
               if (!var7) {
                  break label135;
               }

               var7 = n.y().t();
            }

            if (var2) {
               break label120;
            }

            if (var7) {
               var7 = true;
               break label120;
            }
         }

         var7 = false;
      }

      boolean var5;
      in var6;
      label109: {
         label136: {
            var5 = var7;
            var6 = in.q();
            ru.W().N(var4);
            var7 = var4;
            if (!var2) {
               if (var4) {
                  var6.tick(var1);
                  if (!var2) {
                     break label109;
                  }
               }

               var10 = var6;
               if (var2) {
                  break label136;
               }

               var7 = var6.isSwapActive();
            }

            if (var7) {
               var6.clearQueue();
               var6.tick(var1);
               if (!var2) {
                  break label109;
               }
            }

            var10 = var6;
         }

         var10.clearQueue();
      }

      boolean var10003;
      var11 = ru.W();
      var10003 = var4;
      label95:
      if (!var2) {
         if (!var4) {
            var10003 = var3.u(kt.T);
            if (var2) {
               break label95;
            }

            label83:
            if (!var10003) {
               label139: {
                  var10003 = var5;
                  if (!var2) {
                     if (!var5) {
                        break label139;
                     }

                     var10003 = var3.u(kt.J);
                  }

                  if (var2) {
                     break label95;
                  }

                  if (var10003) {
                     break label83;
                  }
               }

               var10003 = false;
               break label95;
            }
         }

         var10003 = true;
      }

      iw var10002;
      var11.k(var1, var6, var10003);
      ip.q().E(var1);
      com.larpclient.loader.features.q3.b.x().i(var1);
      ik.K().b(var1);
      n.y().j(var1);
      iz.P().B(var1);
      var12 = r7.m();
      var10002 = iw.b();
      var10003 = iz.P().P;
      label75:
      if (!var2) {
         if (!var10003) {
            var10003 = var3.u(kt.b);
            if (var2) {
               break label75;
            }

            if (!var10003) {
               var10003 = var3.u(kt.q);
               if (var2) {
                  break label75;
               }

               if (!var10003) {
                  var10003 = false;
                  break label75;
               }
            }
         }

         var10003 = true;
      }

      var12.P(var1, var10002, var10003);
      ic.S().B(var1);
      var13 = i4.Z();
      var14 = ir.Q();
      var10003 = ic.S().q;
      label64:
      if (!var2) {
         if (!var10003) {
            var10003 = var3.u(kt.N);
            if (var2) {
               break label64;
            }

            if (!var10003) {
               var10003 = false;
               break label64;
            }
         }

         var10003 = true;
      }

      var13.U(var1, var14, var10003);
   }

   public String C(qc var1) {
      boolean var2;
      label209: {
         label204: {
            label210: {
               label211: {
                  label212: {
                     label200: {
                        label199: {
                           label213: {
                              label197: {
                                 var2 = iq.Mk;
                                 switch (var1) {
                                    case K:
                                       label215: {
                                          ik var3 = ik.K();
                                          ik var10000 = var3;
                                          if (!var2) {
                                             if (!var3.F()) {
                                                var3.Q(1);
                                                this.u(qc.K);
                                                if (!var2) {
                                                   break label215;
                                                }
                                             }

                                             var10000 = var3;
                                          }

                                          label181: {
                                             if (!var2) {
                                                if (var10000.Y() != 1) {
                                                   break label181;
                                                }

                                                var10000 = var3;
                                             }

                                             var10000.Q(2);
                                             if (!var2) {
                                                break label215;
                                             }
                                          }

                                          this.F();
                                       }

                                       if (!var2) {
                                          return this.x(var1);
                                       }
                                    case N:
                                    case l:
                                       boolean var4 = var1 == qc.N;
                                       this.G(var4, (var4 ? iv.p : iv.f).U());
                                       if (!var2) {
                                          return this.x(var1);
                                       }
                                    case X:
                                       break;
                                    case j:
                                       break label197;
                                    case u:
                                       break label213;
                                    case q:
                                       break label199;
                                    case W:
                                       break label200;
                                    case S:
                                       break label212;
                                    case F:
                                       break label211;
                                    case d:
                                       break label210;
                                    case y:
                                       break label204;
                                    case E:
                                       break label209;
                                    default:
                                       return this.x(var1);
                                 }

                                 r var5 = r.w();
                                 this.u(qc.X);
                                 var5.A$V();
                                 if (!var2) {
                                    return this.x(var1);
                                 }
                              }

                              label216: {
                                 r4 var6 = r4.u();
                                 r4 var12 = var6;
                                 if (!var2) {
                                    if (!var6.y) {
                                       var6.v = ((r4.y)null).Y;
                                       this.u(qc.j);
                                       if (!var2) {
                                          break label216;
                                       }
                                    }

                                    var12 = var6;
                                 }

                                 if (!var2) {
                                    if (var12.v == ((r4.y)null).Y) {
                                       var6.v = ((r4.y)null).B;
                                       if (!var2) {
                                          break label216;
                                       }
                                    }

                                    var12 = var6;
                                 }

                                 if (!var2) {
                                    if (var12.v == ((r4.y)null).B) {
                                       var6.v = ((r4.y)null).o;
                                       if (!var2) {
                                          break label216;
                                       }
                                    }

                                    var12 = var6;
                                 }

                                 var12.v = ((r4.y)null).Y;
                              }

                              if (!var2) {
                                 return this.x(var1);
                              }
                           }

                           this.u(qc.u);
                           ru.W().N();
                           if (!var2) {
                              return this.x(var1);
                           }
                        }

                        this.u(qc.q);
                        if (!var2) {
                           return this.x(var1);
                        }
                     }

                     label146: {
                        i0 var7 = i0.v();
                        if (!var2) {
                           if (!ip.q().i) {
                              var7.k(0);
                              this.u(qc.W);
                              if (!var2) {
                                 break label146;
                              }
                           }

                           var7.W();
                        }

                        var7.clearQueue();
                     }

                     if (!var2) {
                        return this.x(var1);
                     }
                  }

                  label217: {
                     ix var8;
                     ix var13;
                     label137: {
                        label136: {
                           var8 = ix.J();
                           if (!var2) {
                              if (com.larpclient.loader.features.q3.b.x().F) {
                                 var13 = var8;
                                 if (var2) {
                                    break label137;
                                 }

                                 if (var8.K() != ix.w.q) {
                                    break label136;
                                 }
                              }

                              var8.L("higher");
                              this.u(qc.S);
                           }

                           if (!var2) {
                              break label217;
                           }
                        }

                        var13 = var8;
                     }

                     var13.L(var8.K() == ix.w.Q ? "lower" : "higher");
                  }

                  if (!var2) {
                     return this.x(var1);
                  }
               }

               this.u(qc.F);
               r7 var9 = r7.m();
               String var10001 = "player";
               if (!var2) {
                  var10001 = var10001.equals(var9.v()) ? "banker" : "player";
               }

               var9.d(var10001, iw.b());
               if (!var2) {
                  return this.x(var1);
               }
            }

            this.u(qc.d);
            i4.Z().d(ir.Q());
            if (!var2) {
               return this.x(var1);
            }
         }

         label121: {
            i_ var10 = i_.d();
            this.u(qc.y);
            i_ var14 = var10;
            if (!var2) {
               if (var10.W) {
                  var10.W = false;
                  if (!var2) {
                     break label121;
                  }
               }

               var14 = var10;
            }

            var14.k();
         }

         if (!var2) {
            return this.x(var1);
         }
      }

      i7 var11;
      label100: {
         var11 = i7.d();
         if (!var2) {
            if (var11.n && !"off".equals(var11.n())) {
               break label100;
            }

            var11.z("win");
            this.u(qc.E);
         }

         if (!var2) {
            return this.x(var1);
         }
      }

      String var15 = "win";
      if (!var2) {
         var15 = var15.equals(var11.n()) ? "lose" : "win";
      }

      var11.z(var15);
      return this.x(var1);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void G(boolean var1, String var2) {
      boolean var3 = iq.Mk;
      iv var4 = var1 ? iv.p : iv.f;
      String var10000 = "off";
      if (var3) {
         int var5;
         try {
            var5 = Integer.parseInt(var10000);
            int var9 = var5;
            if (!var3) {
               if (var5 < 1) {
                  return;
               }

               var9 = var5;
            }

            if (var9 > var4.J()) {
               return;
            }
         } catch (NumberFormatException var8) {
            return;
         }

         try {
            this.u(var1 ? qc.N : qc.l);
            var4.n(var5);
            var4.B(true);
         } catch (NumberFormatException var6) {
         }
      } else if (var10000.equalsIgnoreCase(var2)) {
         this.F();
      } else {
         label36:
         try {
            var10000 = var2;
            break label36;
         } catch (NumberFormatException var7) {
         }
      }
   }

   public String x(qc var1) {
      return switch (var1) {
         case K -> ik.K().Y() == 1 ? "First" : "Second";
         case N -> iv.p.k(iv.p.H());
         case l -> iv.f.T(iv.f.H());
         case X -> r.w().A();
         case j -> r4.u().v.f;
         case u -> ru.W().a();
         case q -> (ru.W().C() ? "Auto: " : "") + ru.W().a();
         case W -> i0.v().I();
         case S -> K(ix.J().O());
         case F -> K(r7.m().v());
         case d -> K(i4.Z().D()) + " draws";
         case y -> i_.d().W ? "Armed" : "Normal";
         case E -> i7.d().D();
         default -> "";
      };
   }

   private static String K(String var0) {
      boolean var1 = iq.Mk;
      String var10000 = var0;
      if (!var1) {
         label20:
         if (var0 != null) {
            var10000 = var0;
            if (!var1) {
               if (var0.isEmpty()) {
                  break label20;
               }

               var10000 = Character.toUpperCase(var0.charAt(0)) + var0.substring(1);
            }

            return var10000;
         }

         var10000 = "";
      }

      return var10000;
   }

   public boolean b$Z() {
      boolean var1 = iq.Mk;
      boolean var10000 = k.v().U;
      if (!var1) {
         if (!var10000) {
            var10000 = ip.q().i;
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               var10000 = com.larpclient.loader.features.q3.b.x().F;
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = iz.P().P;
                  if (var1) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = ic.S().q;
                     if (var1) {
                        return var10000;
                     }

                     if (!var10000) {
                        return false;
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public in W() {
      boolean var1 = iq.Mk;
      boolean var10000 = com.larpclient.loader.features.q3.b.x().F;
      if (!var1) {
         if (var10000) {
            return ix.J();
         }

         var10000 = ip.q().i;
      }

      if (!var1) {
         if (var10000) {
            return i0.v();
         }

         var10000 = iz.P().P;
      }

      if (!var1) {
         if (var10000) {
            return iw.b();
         }

         var10000 = ic.S().q;
      }

      return var10000 ? ir.Q() : in.q();
   }

   public boolean z(int var1, int[] var2) {
      boolean var3 = iq.Mk;
      int var10000 = (iz.P().P ? 1 : 0);
      if (!var3) {
         label27:
         if (var10000 != 0) {
            int[] var4 = var2;
            if (!var3) {
               if (var2 == null) {
                  break label27;
               }

               var4 = var2;
            }

            var10000 = var4.length;
            if (!var3) {
               if (var10000 == 0) {
                  break label27;
               }

               var10000 = (r7.m().p(iw.b(), var2) ? 1 : 0);
            }

            return (var10000 != 0);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public ItemStack K(ItemStack var1) {
      boolean var2 = iq.Mk;
      ItemStack var10000 = var1;
      if (!var2) {
         label28:
         if (var1 != null) {
            var10000 = var1;
            if (!var2) {
               if (var1.isEmpty()) {
                  break label28;
               }

               var1 = iv.m().t(var1);
               var10000 = in.L().getVisualOverride(var1);
            }

            ItemStack var3 = var10000;
            if (!var2) {
               if (var3 != null) {
                  var1 = var3;
               }

               var1 = r4.u().a(var1);
               var1 = i_.d().W(var1);
            }

            return var1;
         }

         var10000 = var1;
      }

      return var10000;
   }

   public com.larpclient.loader.features.q3.i2.b y(qc var1) {
      boolean var10000 = iq.Mk;
      Minecraft var3 = Minecraft.getInstance();
      boolean var2 = var10000;
      Minecraft var8 = var3;
      if (!var2) {
         if (var3 == null) {
            return new com.larpclient.loader.features.q3.i2.b(false, "From Hand failed: no player");
         }

         var8 = var3;
      }

      if (!var2) {
         if (var8.player == null) {
            return new com.larpclient.loader.features.q3.i2.b(false, "From Hand failed: no player");
         }

         var8 = var3;
      }

      ItemStack var4 = var8.player.getMainHandItem();
      ItemStack var9 = var4;
      if (!var2) {
         if (var4 == null) {
            return new com.larpclient.loader.features.q3.i2.b(false, "From Hand failed: main hand is empty");
         }

         var9 = var4;
      }

      if (!var2) {
         if (var9.isEmpty()) {
            return new com.larpclient.loader.features.q3.i2.b(false, "From Hand failed: main hand is empty");
         }

         var9 = var4;
      }

      Item var5 = var9.getItem();
      switch (var1) {
         case X:
            return new com.larpclient.loader.features.q3.i2.b(false, "Paper learns items from its assigned dispensers");
         case j:
            r4 var7 = r4.u();
            if (!var2) {
               switch (var7.v) {
                  case Y:
                     var7.t = var5;
                     if (!var2) {
                        break;
                     }
                  case B:
                     var7.K = var5;
                     if (!var2) {
                        break;
                     }
                  case o:
                     var7.R = var5;
               }

               this.P();
            }

            return new com.larpclient.loader.features.q3.i2.b(true, "45/45/10: " + var7.v.f + " item set to " + var4.getHoverName().getString());
         case u:
         case q:
            return new com.larpclient.loader.features.q3.i2.b(false, "Blackjack imports from its dispenser or hotbar maps");
         case W:
         case F:
            return new com.larpclient.loader.features.q3.i2.b(false, var1.Y + " imports from its dispenser maps");
         case S:
         case d:
            return new com.larpclient.loader.features.q3.i2.b(false, var1.Y + " imports from its assigned dispenser");
         case y:
            i_ var6 = i_.d();
            if (!var2) {
               if (var6.W) {
                  var6.u = var5;
                  this.P();
                  return new com.larpclient.loader.features.q3.i2.b(true, "Russian Roulette: trigger item set to " + var4.getHoverName().getString());
               }

               var6.g = var5;
               this.P();
            }

            return new com.larpclient.loader.features.q3.i2.b(
               true, "Russian Roulette: normal item set to " + var4.getHoverName().getString() + " (arm first to set the trigger item)"
            );
         case E:
            return new com.larpclient.loader.features.q3.i2.b(false, "Arrow Game uses detected item frames and a held map");
         default:
            return new com.larpclient.loader.features.q3.i2.b(false, "From Hand is unavailable for " + var1.Y);
      }
   }

   public void P() {
      im.t(this);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class b { public b(Object... args) {} }
}
