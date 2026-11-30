package com.larpclient.loader.features.q3;

import com.larpclient.gw;
import com.larpclient.rx;
import com.larpclient.loader.pn;
import com.larpclient.loader.pn.y;
import com.larpclient.module.Module;
import com.larpclient.module.v3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;

public final class rz implements pn {
   private static final int q = 100;
   private y c;
   private Module r;
   private Minecraft E;
   private final com.larpclient.rh N = new com.larpclient.rh();
   private Object B;
   private Object R;
   private Object P;
   private ChestMenu i;
   private final Map<Integer, ItemStack> D = new LinkedHashMap<>();
   private Map<com.larpclient.rx.z, Integer> f = Map.of();
   private Map<com.larpclient.rx.z, Integer> x = Map.of();
   private com.larpclient.rx.a u;
   private int s;
   private int k = -1;
   private int t;
   private int p;
   private int d;
   private int b;
   private int Z;
   private int S;
   private long H;
   private long h;
   private boolean z;
   private boolean L;
   private boolean W;
   private static  String[] a;
   private static  String[] e;

   public void attach(y var1) {
      this.c = var1;
      this.r = var1.module();
      this.E = Minecraft.getInstance();
   }

   public String status() {
      if (this.u != null) {
         return "Waiting for item transfer";
      }
      if (this.L) {
         return "Waiting for sale response";
      }
      return "Waiting for eligible items";
   }

   public void enable() {
      boolean var1 = iq.Mk;
      rz var10000 = this;
      if (!var1) {
         this.b();
         if (!this.c.inGame()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.E.player.connection == null) {
            return;
         }

         this.B = this.E.player;
         this.R = this.E.level;
         this.P = this.E.player.connection;
         this.H = System.nanoTime();
         this.h = this.c.selectionRevision();
         var10000 = this;
      }

      var10000.C(this.c.policy().needsSelection() ? "Choose items to begin; no /sell command will be sent." : "Auto Sell activated.");
      gw.a("AutoSell", "Activated with policy={}, selected={}, excluded={}", new Object[]{this.c.itemMode(), this.c.policy().selected().size(), this.c.policy().excluded().size()});
   }

   public void disable() {
      boolean var1;
      rz var10000;
      var1 = iq.Mk;
      var10000 = this;
      label54:
      if (!var1) {
         if (this.H != 0L) {
            var10000 = this;
            if (var1) {
               break label54;
            }

            if (this.c.stats()) {
               var10000 = this;
               if (var1) {
                  break label54;
               }

               if (this.c.inGame()) {
                  this.f(
                     "Auto Sell stopped: "
                        + this.d
                        + " confirmation attempts, "
                        + this.b
                        + " empty-menu acknowledgments, "
                        + this.p
                        + " acknowledged stack transfers."
                  );
               }
            }
         }

         var10000 = this;
      }

      label44:
      if (!var1) {
         if (var10000.f.isEmpty()) {
            var10000 = this;
            if (var1) {
               break label44;
            }

            if (this.u == null) {
               var10000 = this;
               if (var1) {
                  break label44;
               }

               label38:
               if (!this.L) {
                  var10000 = this;
                  if (!var1) {
                     if (this.i != null) {
                        var10000 = this;
                        if (var1) {
                           break label44;
                        }

                        if (!this.l(this.i).isEmpty()) {
                           break label38;
                        }
                     }

                     var10000 = this;
                  }

                  var10000.l();
               }
            }
         }

         var10000 = this;
      }

      var10000.b();
   }

   public void close() {
      rz var10000;
      label23: {
         label22: {
            label25: {
               boolean var1 = iq.Mk;
               var10000 = this;
               if (!var1) {
                  if (this.i != null) {
                     break label25;
                  }

                  var10000 = this;
               }

               if (var1) {
                  break label23;
               }

               if (!var10000.z) {
                  break label22;
               }
            }

            gw.a("AutoSell", "Sale state released with the delivered feature", new Object[0]);
         }

         var10000 = this;
      }

      var10000.b();
   }

   private void b() {
      this.N.z();
      this.B = this.R = this.P = null;
      this.i = null;
      this.D.clear();
      this.f = this.x = Map.of();
      this.u = null;
      this.k = -1;
      this.t = this.p = this.d = this.b = this.Z = this.S = 0;
      this.z = this.L = this.W = false;
      this.H = 0L;
   }

   public void tick() {
      ChestMenu var14 = null;
      ChestMenu var18 = null;
      int var20 = 0;
      boolean var1 = iq.Mk;
      rz var10000 = this;
      if (!var1) {
         if (!this.c.inGame()) {
            return;
         }

         var10000 = this;
      }

      label500: {
         Minecraft var6 = var10000.E;
         if (!var1) {
            if (var10000.E.player.connection == null) {
               return;
            }

            var10000 = this;
            if (var1) {
               break label500;
            }

            var6 = this.E;
         }

         if (var6.player == this.B) {
            var10000 = this;
            if (var1) {
               break label500;
            }

            label454:
            if (this.E.level == this.R) {
               var10000 = this;
               if (!var1) {
                  if (this.E.player.connection != this.P) {
                     break label454;
                  }

                  var10000 = this;
               }

               if (!var1) {
                  if (!var10000.E.player.isAlive()) {
                     this.o("Player is no longer alive; sale cancelled.");
                     return;
                  }

                  var10000 = this;
               }

               label528: {
                  com.larpclient.q5.t var2;
                  label469: {
                     var2 = var10000.c.policy();
                     int var9 = (var2.error().isEmpty() ? 1 : 0);
                     if (!var1) {
                        if ((var9 == 0)) {
                           this.o(var2.error());
                           return;
                        }

                        var10000 = this;
                        if (var1) {
                           break label469;
                        }

                        long var35;
                        var9 = (var35 = this.c.selectionRevision() - this.h) == 0L ? 0 : (var35 < 0L ? -1 : 1);
                     }

                     label430: {
                        if (var9 != 0) {
                           var10000 = this;
                           if (var1) {
                              break label528;
                           }

                           if (this.i != null) {
                              break label430;
                           }

                           var10000 = this;
                           if (!var1) {
                              if (this.z) {
                                 break label430;
                              }

                              var10000 = this;
                           }

                           var10000.h = this.c.selectionRevision();
                        }

                        var10000 = this;
                        break label469;
                     }

                     var10000 = this;
                     break label528;
                  }

                  ChestMenu var3;
                  label472: {
                     label473: {
                        var3 = var10000.c.sellMenu();
                        var10000 = this;
                        if (!var1) {
                           if (this.i != null) {
                              var14 = var3;
                              if (var1) {
                                 break label473;
                              }

                              if (var3 != this.i) {
                                 var10000 = this;
                                 label219:
                                 if (!var1) {
                                    if (this.L) {
                                       var10000 = this;
                                       if (var1) {
                                          break label219;
                                       }

                                       label215:
                                       if (this.W) {
                                          Object var16 = var3;
                                          if (!var1) {
                                             if (var3 != null) {
                                                break label215;
                                             }

                                             var10000 = this;
                                             if (var1) {
                                                break label219;
                                             }

                                             var16 = this.E.player.containerMenu;
                                          }

                                          if (var16 == this.E.player.inventoryMenu) {
                                             com.larpclient.rx.p var4 = rx.C(
                                                true, ++this.S, this.E.player.containerMenu.getCarried().isEmpty(), this.x, this.N()
                                             );
                                             var16 = var4;
                                             if (!var1) {
                                                if (var4 == com.larpclient.rx.p.h) {
                                                   return;
                                                }

                                                var16 = var4;
                                             }

                                             if (var16 == com.larpclient.rx.p.k) {
                                                this.f = Map.of();
                                                this.L = this.W = false;
                                                this.S = 0;
                                                this.i = null;
                                                this.D.clear();
                                                this.k = -1;
                                                this.C("Server closed the menu after confirmation. Checking remaining eligible items.");
                                                gw.a("AutoSell", "Native close settled after confirmation; sale revenue/outcome not measured", new Object[0]);
                                                this.m(com.larpclient.rh.h.f, this.e());
                                                return;
                                             }

                                             this.o("Sell menu closed with returned or changed inventory. Review the result before restarting.");
                                             return;
                                          }
                                       }
                                    }

                                    var10000 = this;
                                 }

                                 var10000.o(this.L ? "Sell menu closed or changed after confirmation; check the sale result before restarting." : "Sell menu closed or changed; pending sale cancelled.");
                                 return;
                              }
                           }

                           var10000 = this;
                        }

                        if (var1) {
                           break label472;
                        }

                        var14 = var10000.E.player.containerMenu;
                     }

                     if (!var14.getCarried().isEmpty()) {
                        label248: {
                           label247: {
                              label478: {
                                 var10000 = this;
                                 if (!var1) {
                                    if (this.u == null) {
                                       var10000 = this;
                                       if (var1) {
                                          break label248;
                                       }

                                       if (!this.L) {
                                          break label247;
                                       }
                                    }

                                    var10000 = this;
                                    if (var1) {
                                       break label478;
                                    }

                                    this.N.n();
                                    var10000 = this;
                                 }

                                 if (var10000.N.g() < 100) {
                                    return;
                                 }

                                 var10000 = this;
                              }

                              var10000.o("Cursor did not clear after the server response; no further click was sent.");
                              if (!var1) {
                                 return;
                              }
                           }

                           var10000 = this;
                        }

                        label229:
                        if (!var1) {
                           if (var10000.i == null) {
                              var10000 = this;
                              if (var1) {
                                 break label229;
                              }

                              if (!this.z) {
                                 return;
                              }
                           }

                           var10000 = this;
                        }

                        var10000.o("Cursor holds an item; sale cancelled without another click.");
                        return;
                     }

                     var10000 = this;
                  }

                  label398: {
                     label480: {
                        label481: {
                           label395: {
                              label394:
                              if (!var1) {
                                 if (var10000.E.gui.screen() != null) {
                                    var18 = var3;
                                    if (var1) {
                                       break label395;
                                    }

                                    if (var3 == null) {
                                       var10000 = this;
                                       if (var1) {
                                          break label394;
                                       }

                                       if (!this.z) {
                                          return;
                                       }
                                    }
                                 }

                                 var10000 = this;
                                 if (var1) {
                                    break label481;
                                 }

                                 this.N.n();
                                 var10000 = this;
                              }

                              var18 = var10000.i;
                           }

                           if (var18 == null) {
                              break label480;
                           }

                           var10000 = this;
                        }

                        var20 = (var10000.L ? 1 : 0);
                        if (var1) {
                           break label398;
                        }

                        if (!var10000.L) {
                           var20 = (this.g(var3) ? 1 : 0);
                           if (var1) {
                              break label398;
                           }

                           if (var20 == 0) {
                              this.o("Sell menu controls changed; review the menu before restarting.");
                              return;
                           }
                        }
                     }

                     var20 = 0;
                  }

                  label483: {
                     label367: {
                        label484: {
                           label365: {
                              label485: {
                                 label486: {
                                    label501: {
                                       if (!var1) {
                                          switch (this.N.M()) {
                                             case m:
                                                break label486;
                                             case B:
                                                break label485;
                                             case H:
                                                break label365;
                                             case G:
                                                break label484;
                                             case l:
                                                break label367;
                                             case f:
                                                var20 = (this.N.H() ? 1 : 0);
                                                break;
                                             case n:
                                                break label501;
                                             default:
                                                break label483;
                                          }
                                       }

                                       if (!var1) {
                                          if (var20 == 0) {
                                             return;
                                          }

                                          var20 = (var2.needsSelection() ? 1 : 0);
                                       }

                                       if (var20 != 0) {
                                          return;
                                       }

                                       ChestMenu var21 = var3;
                                       if (!var1) {
                                          label345:
                                          if (var3 != null) {
                                             var10000 = this;
                                             if (!var1) {
                                                if (!this.G()) {
                                                   break label345;
                                                }

                                                var10000 = this;
                                             }

                                             if (!var1) {
                                                if (!var10000.E(var3)) {
                                                   return;
                                                }

                                                var10000 = this;
                                             }

                                             var10000.m(com.larpclient.rh.h.B, 1);
                                             if (!var1) {
                                                return;
                                             }
                                          }

                                          var21 = var3;
                                       }

                                       label336: {
                                          if (var21 == null) {
                                             var10000 = this;
                                             if (var1) {
                                                break label336;
                                             }

                                             if (this.G()) {
                                                this.m(com.larpclient.rh.h.n, 0);
                                                if (!var1) {
                                                   return;
                                                }
                                             }
                                          }

                                          var10000 = this;
                                       }

                                       var10000.m(com.larpclient.rh.h.f, this.e());
                                       if (!var1) {
                                          return;
                                       }
                                    }

                                    var10000 = this;
                                    if (!var1) {
                                       if (!this.G()) {
                                          this.m(com.larpclient.rh.h.f, this.e());
                                          return;
                                       }

                                       var10000 = this;
                                    }

                                    if (!var1) {
                                       if (var10000.E.gui.screen() != null) {
                                          return;
                                       }

                                       var10000 = this;
                                    }

                                    if (!var1) {
                                       if (var10000.E.player.containerMenu != this.E.player.inventoryMenu) {
                                          return;
                                       }

                                       this.z = true;
                                       this.E.player.connection.sendCommand("sell");
                                       this.C("Sent /sell command.");
                                       var10000 = this;
                                    }

                                    var10000.m(com.larpclient.rh.h.m, this.i(this.c.openWait()));
                                    if (!var1) {
                                       return;
                                    }
                                 }

                                 if (var3 != null) {
                                    this.z = false;
                                    var10000 = this;
                                    if (!var1) {
                                       this.Z = 0;
                                       if (!this.E(var3)) {
                                          return;
                                       }

                                       var10000 = this;
                                    }

                                    var10000.m(com.larpclient.rh.h.B, 1);
                                    if (!var1) {
                                       return;
                                    }
                                 }

                                 label490: {
                                    var10000 = this;
                                    if (!var1) {
                                       if (!this.N.o()) {
                                          return;
                                       }

                                       this.z = false;
                                       if (var1) {
                                          break label490;
                                       }

                                       var10000 = this;
                                    }

                                    if (++var10000.Z >= 3) {
                                       this.o("Sell menu did not open after three requests.");
                                       return;
                                    }

                                    this.m(com.larpclient.rh.h.f, this.i(3));
                                 }

                                 if (!var1) {
                                    return;
                                 }
                              }

                              this.F(var3);
                              if (!var1) {
                                 return;
                              }
                           }

                           var10000 = this;
                           if (!var1) {
                              if (!this.N.H()) {
                                 return;
                              }

                              var10000 = this;
                           }

                           var10000.m(com.larpclient.rh.h.G, 0);
                           if (!var1) {
                              return;
                           }
                        }

                        this.H(var3);
                        if (!var1) {
                           return;
                        }
                     }

                     var10000 = this;
                     if (!var1) {
                        if (!this.N.H()) {
                           return;
                        }

                        var10000 = this;
                     }

                     label492: {
                        Map var5 = var10000.l(var3);
                        var10000 = this;
                        if (!var1) {
                           if (rx.X(this.t, var3.getStateId(), var5, this.x, this.N())) {
                              label494: {
                                 var10000 = this;
                                 if (!var1) {
                                    if (!this.g(var3)) {
                                       this.o("Sell response changed the menu controls; inspect this server layout before restarting.");
                                       return;
                                    }

                                    this.L = false;
                                    var10000 = this;
                                    if (var1) {
                                       break label494;
                                    }

                                    this.b++;
                                    this.f = Map.of();
                                    this.C("Server cleared the selected sell items.");
                                    var10000 = this;
                                 }

                                 if (var10000.G()) {
                                    this.m(com.larpclient.rh.h.B, this.i(1));
                                    if (!var1) {
                                       break label492;
                                    }
                                 }

                                 this.l();
                                 var10000 = this;
                              }

                              var10000.m(com.larpclient.rh.h.f, this.e());
                              if (!var1) {
                                 break label492;
                              }
                           }

                           var10000 = this;
                        }

                        if (!var1) {
                           if (var10000.N.g() < 100) {
                              break label492;
                           }

                           var10000 = this;
                        }

                        var10000.o("Sale was rejected, returned items, or did not finish. No duplicate confirmation was sent.");
                     }

                     if (!var1) {
                        return;
                     }
                  }

                  this.m(com.larpclient.rh.h.f, this.e());
                  return;
               }

               var10000.o("Item selection changed during a sale. Review the menu before restarting.");
               return;
            }
         }

         this.b();
         var10000 = this;
      }

      var10000.enable();
   }

   private boolean E(ChestMenu var1) {
      rz var7 = null;
      boolean var10000 = iq.Mk;
      this.i = var1;
      this.D.clear();
      this.k = -1;
      boolean var2 = var10000;
      int var3 = var1.getRowCount() * 9;
      int var4 = var3 - 9;

      label82: {
         while (true) {
            if (var4 < var3) {
               ItemStack var5 = var1.getSlot(var4).getItem();
               if (var2) {
                  break;
               }

               label88: {
                  ItemStack var6 = var5;
                  if (!var2) {
                     if (var5.isEmpty()) {
                        break label88;
                     }

                     var6 = var5;
                  }

                  if (!var2) {
                     if (!v(var6)) {
                        break label88;
                     }

                     var6 = var5;
                  }

                  if (!var2) {
                     if (var6.getCount() != 1) {
                        break label88;
                     }

                     var6 = var5;
                  }

                  if (!var2) {
                     if (j(var6, var4, var3)) {
                        if (!var2) {
                           if (this.k != -1) {
                              this.C(var1);
                              this.o("Multiple sell controls found. This menu layout needs review.");
                              return false;
                           }

                           this.k = var4;
                           this.D.put(var4, var5.copy());
                        }

                        if (!var2) {
                           break label88;
                        }
                     }

                     var6 = var5;
                  }

                  if (!var2 && rx.t(d(var6), var5.getHoverName().getString(), var4, var3)) {
                     this.D.put(var4, var5.copy());
                  }
               }

               var4++;
               if (!var2) {
                  continue;
               }
            }

            var7 = this;
            if (var2) {
               break label82;
            }

            if (this.k < 0) {
               this.C(var1);
               this.o("Unsupported Sell menu. Expected one named Sell or Confirm pane in its bottom row.");
               return false;
            }
            break;
         }

         var7 = this;
      }

      if (!var2) {
         if (!var7.l(var1).isEmpty()) {
            this.o("Sell menu already contains items. Empty it manually before starting Auto Sell.");
            return false;
         }

         this.f = Map.of();
         var7 = this;
      }

      var7.h = this.c.selectionRevision();
      gw.a("AutoSell", "Validated {}-row menu, confirm slot={}, controls={}", new Object[]{var1.getRowCount(), this.k + 1, this.D.size()});
      return true;
   }

   private void C(ChestMenu var1) {
      int var3 = var1.getRowCount() * 9;
      boolean var10000 = iq.Mk;
      StringBuilder var4 = new StringBuilder();
      boolean var2 = var10000;
      int var5 = 0;

      label51:
      while (true) {
         if (var5 < var3) {
            if (var2) {
               return;
            }

            ItemStack var6 = var1.getSlot(var5).getItem();
            if (!var6.isEmpty()) {
               StringBuilder var9 = var4;
               String var10001 = "\n  slot ";
               if (!var2) {
                  var9 = var4.append(var10001).append(var5 + 1);
                  var10001 = var5 >= var3 - 9 ? " (bottom)" : "";
               }

               var9.append(var10001)
                  .append(": ")
                  .append(var6.getCount())
                  .append("x ")
                  .append(d(var6))
                  .append(" '")
                  .append(var6.getHoverName().getString())
                  .append("' customName=")
                  .append(var6.has(DataComponents.CUSTOM_NAME))
                  .append(" itemName=")
                  .append(var6.has(DataComponents.ITEM_NAME));

               for (String var10 : h(var6)) {
                  if (var2) {
                     break label51;
                  }

                  String var8 = var10;
                  var4.append("\n    | ").append(var8);
                  if (var2) {
                     break;
                  }
               }
            }

            var5++;
            if (!var2) {
               continue;
            }
         }

         var10 = "AutoSell";
         break;
      }

      String var11 = "Rejected {}-row menu titled '{}'; nonempty slots:{}";
      Object[] var10002 = new Object[]{var1.getRowCount(), null, null};
      Object[] var10003 = var10002;
      byte var10004 = 1;
      Serializable var10005 = this.c.menuTitle();
      if (!var2) {
         var10002[1] = var10005;
         var10003 = var10002;
         var10004 = 2;
         var10005 = var4.length() == 0 ? " none" : var4;
      }

      var10003[var10004] = var10005;
      gw.b(var10, var11, var10002);
   }

   private void F(ChestMenu var1) {
      int var15 = 0;
      boolean var2 = iq.Mk;
      if (var1 != null) {
         rz var10000 = this;
         if (!var2) {
            if (this.E.gameMode == null) {
               return;
            }

            var10000 = this;
         }

         if (!var2) {
            if (var10000.u != null) {
               label187: {
                  ItemStack var6 = var1.getSlot(this.s).getItem();
                  ItemStack var14 = var6;
                  if (!var2) {
                     if (var6.isEmpty()) {
                        var15 = 0;
                        break label187;
                     }

                     var14 = var6;
                  }

                  if (!var2) {
                     if (!v3.j(var14).equals(this.u.key())) {
                        var15 = -1;
                        break label187;
                     }

                     var14 = var6;
                  }

                  var15 = var14.getCount();
               }

               label188: {
                  int var7 = var15;
                  int var5 = this.u.accepted(var1.getStateId(), var7, this.l(var1), this.N());
                  int var16 = var5;
                  if (!var2) {
                     if (var5 > 0) {
                        this.f = rx.p(this.f, this.u.key(), var5);
                        this.p++;
                        if (!var2) {
                           this.u = null;
                           if (!this.N(var1)) {
                              return;
                           }

                           this.m(com.larpclient.rh.h.B, this.i(1));
                        }

                        if (!var2) {
                           return;
                        }
                     }

                     var10000 = this;
                     if (var2) {
                        break label188;
                     }

                     var16 = this.N.g();
                  }

                  if (var16 < 100) {
                     return;
                  }

                  var10000 = this;
               }

               var10000.o("Item transfer was rejected, the menu is full, or the server did not respond. No repeat click was sent.");
               return;
            }

            var10000 = this;
         }

         if (!var2) {
            if (!var10000.N.H()) {
               return;
            }

            var10000 = this;
         }

         int var8 = (var10000.N(var1) ? 1 : 0);
         if (!var2) {
            if (var8 == 0) {
               return;
            }

            var8 = var1.getRowCount() * 9;
         }

         int var3 = var8;

         Slot var4;
         label218: {
            label160: {
               while (true) {
                  if (var3 < var1.slots.size()) {
                     if (var2) {
                        break;
                     }

                     var4 = var1.getSlot(var3);
                     if (!var2) {
                        label152:
                        if (var4.container == this.E.player.getInventory()) {
                           var10000 = this;
                           if (!var2) {
                              if (!this.p(var4.getItem(), var4.getContainerSlot())) {
                                 break label152;
                              }

                              var10000 = this;
                           }

                           if (var2) {
                              break label218;
                           }

                           if (var10000.S(var1, var4.getItem())) {
                              var10000 = this;
                              break label218;
                           }
                        }

                        var3++;
                     }

                     if (!var2) {
                        continue;
                     }
                  }

                  var10000 = this;
                  if (var2) {
                     break label160;
                  }

                  if (this.f.isEmpty()) {
                     this.l();
                     this.m(com.larpclient.rh.h.f, this.e());
                     if (!var2) {
                        return;
                     }
                  }
                  break;
               }

               var10000 = this;
            }

            var10000.m(com.larpclient.rh.h.H, this.i(1));
            return;
         }

         rz var10 = var10000.c.sellMenu();
         if (!var2) {
            if (var10 != var1) {
               return;
            }

            var10 = (this.E.player.containerMenu ? 1 : 0);
         }

         if (var10 == var1) {
            label197: {
               int var11 = (var1.getCarried().isEmpty() ? 1 : 0);
               if (!var2) {
                  if ((var11 == 0)) {
                     return;
                  }

                  var10 = this;
                  if (var2) {
                     break label197;
                  }

                  long var18;
                  var11 = (var18 = this.c.selectionRevision() - this.h) == 0L ? 0 : (var18 < 0L ? -1 : 1);
               }

               if (var11 != 0) {
                  return;
               }

               var10 = this;
            }

            if (!var2) {
               if (!var10.g(var1)) {
                  return;
               }

               this.s = var3;
               this.u = new com.larpclient.rx.a(var1.getStateId(), v3.j(var4.getItem()), var4.getItem().getCount(), this.l(var1), this.N());
               this.E.gameMode.handleContainerInput(var1.containerId, var3, 0, ContainerInput.QUICK_MOVE, this.E.player);
               var10 = this;
            }

            var10.m(com.larpclient.rh.h.B, 1);
         }
      }
   }

   private boolean N(ChestMenu var1) {
      boolean var5 = false;
      rz var6 = null;
      boolean var2 = iq.Mk;
      byte var10000 = (byte)(this.l(var1).equals(this.f) ? 1 : 0);
      if (!var2) {
         if (var10000 == 0) {
            this.o("Unexplained or returned items in the sell menu. Review them manually; no confirmation was sent.");
            return false;
         }

         var10000 = 0;
      }

      int var3 = var10000;

      label45: {
         while (true) {
            if (var3 < var1.getRowCount() * 9) {
               var5 = this.D.containsKey(var3);
               if (var2) {
                  break;
               }

               label39: {
                  if (!var5) {
                     ItemStack var4 = var1.getSlot(var3).getItem();
                     if (var2) {
                        break label39;
                     }

                     if (!var4.isEmpty()) {
                        var6 = this;
                        if (var2) {
                           break label45;
                        }

                        if (!this.p(var4, -1)) {
                           var6 = this;
                           break label45;
                        }
                     }
                  }

                  var3++;
               }

               if (!var2) {
                  continue;
               }
            }

            var5 = true;
            break;
         }

         return var5;
      }

      var6.o("Protected or excluded item in sell slot " + (var3 + 1) + ". No confirmation was sent.");
      return false;
   }

   private boolean S(ChestMenu var1, ItemStack var2) {
      int var4 = 0;
      boolean var3 = iq.Mk;

      boolean var10000;
      while (true) {
         if (var4 < var1.getRowCount() * 9) {
            var10000 = this.D.containsKey(var4);
            if (var3) {
               break;
            }

            label23: {
               if (!var10000) {
                  Slot var5 = var1.getSlot(var4);
                  if (var3) {
                     break label23;
                  }

                  ItemStack var6 = var5.getItem();
                  if (rx.N(var6.isEmpty(), v3.j(var2).equals(v3.j(var6)), var5.mayPlace(var2), var6.getCount(), var5.getMaxStackSize(var2))) {
                     return true;
                  }
               }

               var4++;
            }

            if (!var3) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   private void H(ChestMenu var1) {
      rz var4 = null;
      boolean var2 = iq.Mk;
      if (var1 != null) {
         rz var10000 = this;
         if (!var2) {
            if (this.E.gameMode == null) {
               return;
            }

            var10000 = this;
         }

         if (!var2) {
            if (var10000.L) {
               return;
            }

            var10000 = this;
         }

         if (!var2) {
            if (var10000.f.isEmpty()) {
               return;
            }

            var10000 = this;
         }

         if (!var2) {
            if (!var10000.N(var1)) {
               return;
            }

            var10000 = this;
         }

         if (!var2) {
            if (!var10000.g(var1)) {
               return;
            }

            var10000 = this;
         }

         Object var3 = var10000.c.sellMenu();
         if (!var2) {
            if (var3 != var1) {
               return;
            }

            var3 = var1;
         }

         label82: {
            if (!var2) {
               if (!var3.getCarried().isEmpty()) {
                  return;
               }

               var4 = this;
               if (var2) {
                  break label82;
               }

               var3 = this.E.player.containerMenu;
            }

            if (var3 != var1) {
               return;
            }

            var4 = this;
         }

         if (!var2) {
            if (var4.c.selectionRevision() != this.h) {
               return;
            }

            this.t = var1.getStateId();
            this.x = this.N();
            this.L = true;
            this.E.gameMode.handleContainerInput(var1.containerId, this.k, 0, ContainerInput.PICKUP, this.E.player);
            this.d++;
            this.C("Sent one confirmation for the selected items.");
            var4 = this;
         }

         var4.m(com.larpclient.rh.h.l, this.i(1));
      }
   }

   private boolean g(ChestMenu var1) {
      Integer var10 = null;
      int var11 = 0;
      boolean var2 = iq.Mk;
      ChestMenu var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (var10000 == this.i) {
         int var8 = this.k;
         if (!var2) {
            if (this.k < 0) {
               return false;
            }

            var8 = var1.getRowCount() * 9;
         }

         int var3 = var8;
         Iterator var4 = this.D.entrySet().iterator();

         while (true) {
            if (var4.hasNext()) {
               label59: {
                  Entry var5 = (Entry)var4.next();
                  ItemStack var6 = var1.getSlot((Integer)var5.getKey()).getItem();
                  Object var9 = var5;
                  if (!var2) {
                     var10 = (Integer)var5.getKey();
                     if (var2) {
                        break;
                     }

                     if (var10 == this.k) {
                        var11 = (v(var6) ? 1 : 0);
                        if (!var2) {
                           if (var11 != 0) {
                              var11 = var6.getCount();
                              if (var2) {
                                 break label59;
                              }

                              if (var11 == 1) {
                                 var11 = (j(var6, this.k, var3) ? 1 : 0);
                                 if (var2) {
                                    break label59;
                                 }

                                 if (var11 != 0) {
                                    var11 = 1;
                                    break label59;
                                 }
                              }
                           }

                           var11 = 0;
                        }
                        break label59;
                     }

                     var9 = var5.getValue();
                  }

                  var11 = (ItemStack.matches((ItemStack)var9, var6) ? 1 : 0);
               }

               int var7 = var11;
               if (var2) {
                  return (var7 != 0);
               }

               if (var7 == 0) {
                  return false;
               }

               if (!var2) {
                  continue;
               }
            }

            var10 = 1;
            break;
         }

         return (boolean)var10;
      } else {
         return false;
      }
   }

   private static boolean v(ItemStack var0) {
      boolean var1 = iq.Mk;
      boolean var10000 = var0.has(DataComponents.CUSTOM_NAME);
      if (!var1) {
         if (!var10000) {
            var10000 = var0.has(DataComponents.ITEM_NAME);
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private static List<String> h(ItemStack var0) {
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

   private static boolean j(ItemStack var0, int var1, int var2) {
      return rx.Z(d(var0), var0.getHoverName().getString(), h(var0), var1, var2);
   }

   private boolean G() {
      int var2 = 0;
      boolean var1 = iq.Mk;

      boolean var10000;
      while (true) {
         if (var2 < 36) {
            var10000 = this.p(this.E.player.getInventory().getItem(var2), var2);
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            var2++;
            if (!var1) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   private boolean p(ItemStack var1, int var2) {
      return this.c.policy().eligible(v3.h(var1, var2));
   }

   private Map<com.larpclient.rx.z, Integer> l(ChestMenu var1) {
      java.util.Map<java.lang.Integer,net.minecraft.world.item.ItemStack> var5 = null;
      boolean var10000 = iq.Mk;
      HashMap var3 = new HashMap();
      int var4 = 0;
      boolean var2 = var10000;

      while (true) {
         if (var4 < var1.getRowCount() * 9) {
            var5 = this.D;
            if (var2) {
               break;
            }

            if (!this.D.containsKey(var4)) {
               d(var3, var1.getSlot(var4).getItem());
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var5 = Map.copyOf(var3);
         break;
      }

      return var5;
   }

   private Map<com.larpclient.rx.z, Integer> N() {
      HashMap var4 = null;
      boolean var10000 = iq.Mk;
      HashMap var2 = new HashMap();
      boolean var1 = var10000;
      int var3 = 0;

      while (true) {
         if (var3 < 36) {
            var4 = var2;
            if (var1) {
               break;
            }

            d(var2, this.E.player.getInventory().getItem(var3));
            var3++;
            if (!var1) {
               continue;
            }
         }

         var4 = Map.copyOf(var2);
         break;
      }

      return var4;
   }

   private static void d(Map<com.larpclient.rx.z, Integer> var0, ItemStack var1) {
      boolean var2 = iq.Mk;
      if (!var2 && !var1.isEmpty()) {
         var0.merge(v3.j(var1), var1.getCount(), Integer::sum);
      }
   }

   private static String d(ItemStack var0) {
      return BuiltInRegistries.ITEM.getKey(var0.getItem()).toString();
   }

   public void serverClosed(int var1) {
      boolean var2 = iq.Mk;
      rz var10000 = this;
      if (!var2) {
         if (this.i == null) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.L) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.i.containerId != var1) {
            return;
         }

         this.W = true;
         var10000 = this;
      }

      var10000.S = 0;
   }

   private void m(com.larpclient.rh.h var1, int var2) {
      this.N.M(var1, var2);
   }

   private int i(int var1) {
      return com.larpclient.rh.z(var1, this.c.randomize(), ThreadLocalRandom.current());
   }

   private int e() {
      return com.larpclient.rh.E(this.c.minCycle(), this.c.maxCycle(), this.c.randomize(), ThreadLocalRandom.current());
   }

   private void l() {
      rz var10000;
      boolean var1 = iq.Mk;
      var10000 = this;
      label32:
      if (!var1) {
         if (this.i != null) {
            var10000 = this;
            if (var1) {
               break label32;
            }

            if (this.c.inGame()) {
               var10000 = this;
               if (var1) {
                  break label32;
               }

               if (this.E.player == this.B) {
                  var10000 = this;
                  if (var1) {
                     break label32;
                  }

                  if (this.E.level == this.R) {
                     var10000 = this;
                     if (var1) {
                        break label32;
                     }

                     if (this.E.player.containerMenu == this.i) {
                        this.E.player.closeContainer();
                     }
                  }
               }
            }
         }

         this.i = null;
         this.D.clear();
         this.k = -1;
         var10000 = this;
      }

      var10000.z = this.L = false;
   }

   private void o(String var1) {
      gw.b("AutoSell", "{} Stopped; enable again to retry.", new Object[]{var1});
      this.f(var1);
      this.r.disable();
   }

   private void C(String var1) {
      boolean var2 = iq.Mk;
      rz var10000 = this;
      if (!var2) {
         if (!this.c.messages()) {
            return;
         }

         var10000 = this;
      }

      var10000.f(var1);
   }

   private void f(String var1) {
      boolean var2 = iq.Mk;
      rz var10000 = this;
      if (!var2) {
         if (!this.c.inGame()) {
            return;
         }

         var10000 = this;
      }

      var10000.E.gui.chatListener().handleSystemMessage(Component.literal("[Auto Sell] " + var1), false);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
