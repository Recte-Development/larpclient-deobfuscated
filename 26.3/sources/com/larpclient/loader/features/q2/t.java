package com.larpclient.loader.features.q2;

import com.larpclient.ed;
import com.larpclient.gw;
import com.larpclient.m_;
import com.larpclient.pq;
import com.larpclient.qe;
import com.larpclient.loader.u8;
import com.larpclient.loader.features.q2.bw.h.m;
import com.larpclient.loader.features.q2.t.v;
import com.larpclient.loader.u8.e;
import com.larpclient.mixin.CombatKeyAccessor;
import com.larpclient.mixin.CombatLocalPlayerAccessor;
import com.larpclient.module.Module;
import com.larpclient.module.q;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.HashedStack;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class t implements u8 {
   private e d;
   private Module A;
   private Minecraft t;
   private com.larpclient.module.i I;
   private com.larpclient.module.i B;
   private com.larpclient.module.i m;
   private com.larpclient.module.z o;
   private com.larpclient.module.z P;
   private com.larpclient.module.z R;
   private com.larpclient.module.z n;
   private com.larpclient.module.z w;
   private com.larpclient.module.z W;
   private q X;
   private q f;
   private q x;
   private q Z;
   private q q;
   private Object e;
   private Object z;
   private long j = Long.MIN_VALUE;
   private final bw.l V = new bw.l();
   private final bw.c l = new bw.c();
   private final bw.w Q = new bw.w();
   private final bw.h L = new bw.h();
   private final bw.h.a v = new bw.h.a() {
      @Override
      public boolean offhandTotem() {
         return t.this.t.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING);
      }

      @Override
      public boolean totem(int var1) {
         return t.this.t.player.getInventory().getItem(var1).is(Items.TOTEM_OF_UNDYING);
      }
   };
   private Object g;
   private Object y;
   private long C = -1L;
   private boolean S;
   private boolean F;
   private LocalPlayer b;
   private Object J;
   private Screen G;
   private static  String[] a;
   private static  String[] c;

   public void attach(e var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var2 == 0) {
         if (this.d != null) {
            return;
         }

         this.d = var1;
         this.A = var1.module();
         this.t = Minecraft.getInstance();
         this.I = var1.mode();
         this.o = var1.healthThreshold();
         this.X = var1.absorption();
         this.B = var1.swapMode();
         this.m = var1.style();
         this.P = var1.clickDelay();
         this.R = var1.clickDelayMax();
         this.f = var1.offhandKey();
         this.x = var1.openInventory();
         this.n = var1.delay();
         this.w = var1.randomDelay();
         this.Z = var1.refill();
         this.W = var1.reserves();
         var10000 = this;
      }

      var10000.q = var1.inventoryScreen();
   }

   private boolean S() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var1 == 0) {
         if (this.t == null) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.t.player == null) {
            return false;
         }

         var10000 = this;
      }

      return var10000.t.level != null;
   }

   public void enable() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var1 == 0) {
         if (this.d == null) {
            return;
         }

         this.V.m();
         this.e = this.z = null;
         this.A();
         var10000 = this;
      }

      var10000.V("module enabled");
   }

   public void disable() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var1 == 0) {
         if (this.d == null) {
            return;
         }

         this.i("module disabled", true);
         this.V("module disabled");
         this.V.m();
         var10000 = this;
      }

      var10000.e = this.z = null;
   }

   public boolean holdsInput(LocalPlayer var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      if (this.d != null && var1 != null) {
         t var10000 = this;
         if (var2 == 0) {
            if (!this.l.W()) {
               return false;
            }

            var10000 = this;
         }

         if (var2 == 0) {
            if (var10000.b != var1) {
               return false;
            }

            var10000 = this;
         }

         boolean var3 = var10000.A.isRuntimeActive();
         if (var2 != 0) {
            return var3;
         }

         if (var3) {
            return true;
         }
      }

      return false;
   }

   public boolean busy(boolean var1) {
      LocalPlayer var4 = null;
      boolean var9 = false;
      int var2 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var2 == 0) {
         if (this.d == null) {
            return false;
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (!var10000.A.isRuntimeActive()) {
            return false;
         }

         var10000 = this;
      }

      LocalPlayer var3;
      var3 = var10000.t.player;
      var4 = var3;
      label162:
      if (var2 == 0) {
         if (var3 != null) {
            var4 = this.b;
            if (var2 != 0) {
               break label162;
            }

            label175:
            if (this.b == var3) {
               boolean var5 = this.Q.Y();
               if (var2 != 0) {
                  return var5;
               }

               if (var5) {
                  return true;
               }

               boolean var14 = this.l.W();
               if (var2 == 0) {
                  if (!var14) {
                     break label175;
                  }

                  var14 = var1;
               }

               if (var2 != 0) {
                  return var14;
               }

               if (!var14) {
                  return true;
               }
            }
         }

         var4 = var3;
      }

      if (var2 == 0) {
         label149:
         if (var4 != null && this.g == var3) {
            boolean var6 = var1;
            if (var2 == 0) {
               if (var1) {
                  if (this.L.r()) {
                     return true;
                  }
                  break label149;
               }

               var6 = this.L.K();
            }

            if (var2 != 0) {
               return var6;
            }

            if (var6) {
               return true;
            }
         }

         var4 = var3;
      }

      label242: {
         if (var4 != null && this.t.level != null) {
            boolean var7 = var3.isAlive();
            if (var2 != 0) {
               return var7;
            }

            if (var7) {
               boolean var15 = var3.isSpectator();
               if (var2 != 0) {
                  return var15;
               }

               if (!var15) {
                  boolean var16 = qe.q();
                  if (var2 != 0) {
                     return var16;
                  }

                  if (!var16) {
                     LocalPlayer var8 = var3;
                     if (var2 == 0) {
                        if (var3.containerMenu != var3.inventoryMenu) {
                           return false;
                        }

                        var8 = var3;
                     }

                     boolean var17 = var8.inventoryMenu.getCarried().isEmpty();
                     if (var2 != 0) {
                        return var17;
                     }

                     if (var17) {
                        var9 = this.f(this.t.gui.screen());
                        if (var2 != 0) {
                           break label242;
                        }

                        if (var9) {
                           var9 = var1;
                           break label242;
                        }
                     }
                  }
               }
            }
         }

         return false;
      }

      label206: {
         label99: {
            if (var2 == 0) {
               if (!var9) {
                  break label99;
               }

               var10000 = this;
               if (var2 != 0) {
                  break label206;
               }

               var9 = this.B.b("Hotbar");
            }

            if (!var9) {
               return false;
            }
         }

         if (var2 != 0) {
            return this.V(this.e()) != null;
         }

         var10000 = (t)this.e;
      }

      if (var10000 == var3) {
         if (var2 != 0) {
            return this.V(this.e()) != null;
         }

         if (this.z == this.t.level) {
            long var13;
            int var12 = (var13 = Util.getMillis() - this.j - 100L) == 0L ? 0 : (var13 < 0L ? -1 : 1);
            if (var2 != 0) {
               return (var12 != 0);
            }

            if (var12 < 0) {
               return true;
            }
         }
      }

      return this.V(this.e()) != null;
   }

   public void serverSlot(int var1, int var2, int var3) {
      int var4 = com.larpclient.loader.features.q2.f.p;
      int var10000 = (this.c() ? 1 : 0);
      if (var4 == 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = var1;
      }

      if (var4 == 0) {
         if (var10000 != 0) {
            return;
         }

         var10000 = bw.a(var2);
      }

      int var5 = var10000;
      if (var5 >= 0) {
         this.k(var5, "slot update", var3);
      }
   }

   public void serverInventory(int var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      int var10000 = (this.c() ? 1 : 0);
      if (var2 == 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = var1;
      }

      label25: {
         label24:
         if (var2 == 0) {
            if (var10000 >= 0) {
               var10000 = var1;
               if (var2 != 0) {
                  break label24;
               }

               if (var1 < 36) {
                  break label25;
               }
            }

            var10000 = var1;
         }

         if (var10000 != 40) {
            return;
         }
      }

      this.k(var1, "inventory update", -1);
   }

   public void serverResync(int var1, int var2) {
      t var5 = null;
      int var3 = com.larpclient.loader.features.q2.f.p;
      int var10000 = (this.c() ? 1 : 0);
      if (var3 == 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = var1;
      }

      label37: {
         if (var3 == 0) {
            if (var10000 != 0) {
               return;
            }

            var5 = this;
            if (var3 != 0) {
               break label37;
            }

            var10000 = (this.L.K() ? 1 : 0);
         }

         if (var10000 == 0) {
            return;
         }

         var5 = this;
      }

      boolean var4 = var5.L.X(Util.getMillis());
      gw.a("AutoTotem", "Server resent the whole inventory (state {}){}; {} moves pending", new Object[]{var2, var4 ? ", the answer to the oldest unanswered click" : "", this.L.z()});
   }

   public void entityEvent(Entity var1, byte var2) {
      int var3 = com.larpclient.loader.features.q2.f.p;
      byte var10000 = (byte)(this.c() ? 1 : 0);
      if (var3 == 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = var2;
      }

      if (var10000 == 35 && var1 == this.t.player) {
         this.L.W();
         gw.a("AutoTotem", "Totem popped; offhand empty on the server, unanswered presses settle now ({} moves pending)", new Object[]{this.L.z()});
      }
   }

   public void timeSync() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var1 == 0) {
         if (!this.c()) {
            return;
         }

         var10000 = this;
      }

      var10000.L.C();
   }

   public void swapSent() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      if (this.c()) {
         int var4;
         label19: {
            long var2 = Util.getMillis();
            var4 = this.t.player.getInventory().getSelectedSlot();
            if (var1 == 0) {
               if (!this.L.n(var2, var4)) {
                  break label19;
               }

               gw.a("AutoTotem", "Swap hands sent for hotbar {}; waiting for the server's slot update", new Object[]{var4 + 1});
            }

            if (var1 == 0) {
               return;
            }
         }

         gw.a("AutoTotem", "Swap hands sent by the player with hotbar {} held; that slot waits for the server", new Object[]{var4 + 1});
      }
   }

   private boolean c() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var1 == 0) {
         if (this.d == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.A.isRuntimeActive();
      if (var1 != 0) {
         return var2;
      }

      if (var2) {
         var10000 = this;
         if (var1 == 0) {
            if (this.t == null) {
               return false;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.t.player == null) {
               return false;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (!var10000.t.isSameThread()) {
               return false;
            }

            if (var1 != 0) {
               return this == this.t.level;
            }

            var10000 = (t)this.g;
         }

         return var10000 != this.t.player ? false : this.y == this.t.level;
      } else {
         return false;
      }
   }

   private void k(int var1, String var2, int var3) {
      String var6 = null;
      int var4 = com.larpclient.loader.features.q2.f.p;
      int var10000 = (this.L.c(Util.getMillis(), var1) ? 1 : 0);
      if (var4 == 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = var1;
      }

      String var7;
      String var10001;
      Object[] var10002;
      label24: {
         ItemStack var5 = var10000 == 40 ? this.t.player.getOffhandItem() : this.t.player.getInventory().getItem(var1);
         var6 = "AutoTotem";
         var10001 = "Server {} for {} (state {}): now {}";
         var10002 = new Object[]{var2, x(var1), var3, null};
         ItemStack var10005 = var5;
         if (var4 == 0) {
            if (var5.isEmpty()) {
               var7 = "empty";
               break label24;
            }

            var10005 = var5;
         }

         var7 = var10005.getItem().toString();
      }

      var10002[3] = var7;
      gw.a(var6, var10001, var10002);
   }

   public void tick() {
      byte var12 = 0;
      int var14 = 0;
      int var9 = 0;
      int var1 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var1 == 0) {
         if (this.d == null) {
            return;
         }

         var10000 = this;
      }

      label263: {
         if (var1 == 0) {
            if (var10000.b == null) {
               break label263;
            }

            var10000 = this;
         }

         label253:
         if (var1 == 0) {
            if (var10000.b == this.t.player) {
               var10000 = this;
               if (var1 != 0) {
                  break label253;
               }

               if (this.J == this.t.level) {
                  break label263;
               }
            }

            gw.a("AutoTotem", "Player or world changed during a swap; state dropped without packets", new Object[0]);
            var10000 = this;
         }

         var10000.A();
      }

      long var2 = Util.getMillis();
      var10000 = this;
      if (var1 == 0) {
         if (this.t.player != null) {
            this.Y(var2);
         }

         var10000 = this;
      }

      label216:
      if (var1 == 0) {
         if (var10000.S()) {
            var10000 = this;
            if (var1 != 0) {
               break label216;
            }

            if (this.t.gameMode != null) {
               var10000 = this;
               if (var1 != 0) {
                  break label216;
               }

               if (this.t.player.isAlive()) {
                  var10000 = this;
                  if (var1 != 0) {
                     break label216;
                  }

                  if (!this.t.player.isSpectator() && !qe.q()) {
                     var10000 = this;
                     if (var1 != 0) {
                        break label216;
                     }

                     if (this.t.player.containerMenu == this.t.player.inventoryMenu) {
                        var10000 = this;
                        if (var1 != 0) {
                           break label216;
                        }

                        label223:
                        if (this.t.player.inventoryMenu.getCarried().isEmpty()) {
                           var10000 = this;
                           if (var1 == 0) {
                              if (!this.f(this.t.gui.screen())) {
                                 break label223;
                              }

                              var10000 = this;
                           }

                           if (var1 == 0) {
                              if (var10000.Q.Y()) {
                                 this.u(var2);
                                 return;
                              }

                              var10000 = this;
                           }

                           if (var1 == 0) {
                              if (var10000.l.W()) {
                                 this.V(var2);
                                 return;
                              }

                              var10000 = this;
                           }

                           byte var4;
                           label204: {
                              label266: {
                                 var4 = (byte)(var10000.e() ? 1 : 0);
                                 var9 = var4;
                                 if (var1 == 0) {
                                    if (var4 == 0) {
                                       this.V.J();
                                       this.C = -1L;
                                       this.S = false;
                                       if (var1 == 0) {
                                          break label266;
                                       }
                                    }

                                    long var16;
                                    var9 = (var16 = this.C - 0L) == 0L ? 0 : (var16 < 0L ? -1 : 1);
                                 }

                                 if (var1 != 0) {
                                    break label204;
                                 }

                                 if (var9 < 0) {
                                    this.C = var2;
                                 }
                              }

                              var9 = var4;
                           }

                           label193: {
                              label192: {
                                 if (var1 == 0) {
                                    if (var9 == 0) {
                                       break label192;
                                    }

                                    var10000 = this;
                                    if (var1 != 0) {
                                       break label193;
                                    }

                                    var9 = (byte)((byte)(this.L.A(var2) ? 1 : 0) ? 1 : 0);
                                 }

                                 if (var9 != 0) {
                                    var10000 = this;
                                    if (var1 == 0) {
                                       if (!this.S) {
                                          gw.a("AutoTotem", "Equip waits up to {} ms for the server's answer to swap hands", new Object[]{this.L.j()});
                                       }

                                       var10000 = this;
                                    }

                                    var10000.S = true;
                                    return;
                                 }
                              }

                              this.S = false;
                              var10000 = this;
                           }

                           com.larpclient.loader.features.q2.bw.e var5 = var10000.V((var4 != 0));
                           if (var1 == 0) {
                              if (var5 != null) {
                                 var12 = var4;
                                 label179:
                                 if (var1 == 0) {
                                    if (var4 != 0) {
                                       var12 = (byte)((byte)(this.m.b("Legit") ? 1 : 0) ? 1 : 0);
                                       if (var1 != 0) {
                                          break label179;
                                       }

                                       if (var12 != 0) {
                                          var12 = (Boolean)this.f.getValue();
                                          if (var1 != 0) {
                                             break label179;
                                          }

                                          if (var12 != 0) {
                                             var12 = (byte)((byte)(this.W() ? 1 : 0) ? 1 : 0);
                                             if (var1 != 0) {
                                                break label179;
                                             }

                                             if (var12 != 0) {
                                                int var10001 = this.z();
                                                boolean var10002 = this.n();
                                                if (var1 == 0) {
                                                   var10002 = !var10002;
                                                }

                                                var5 = bw.L(var5, var10001, var10002, this.t.player.isUsingItem());
                                             }
                                          }
                                       }
                                    }

                                    var12 = var4;
                                 }

                                 label166: {
                                    label165: {
                                       if (var1 == 0) {
                                          if (var12 != 0) {
                                             label160: {
                                                label271: {
                                                   Object var13 = this.V;
                                                   if (var1 == 0) {
                                                      if (this.V.W()) {
                                                         break label271;
                                                      }

                                                      var13 = this.w.getValue();
                                                   }

                                                   double var17;
                                                   var14 = (var17 = (Double)var13 - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                                                   if (var1 != 0) {
                                                      break label160;
                                                   }

                                                   if (var14 > 0) {
                                                      var14 = ThreadLocalRandom.current().nextInt(((Double)this.w.getValue()).intValue() + 1);
                                                      break label160;
                                                   }
                                                }

                                                var14 = 0;
                                             }

                                             int var6 = var14;
                                             if (!this.V.A(var2, ((Double)this.n.getValue()).intValue() + var6)) {
                                                return;
                                             }

                                             if (var1 == 0) {
                                                break label165;
                                             }
                                          }

                                          var10000 = this;
                                          if (var1 != 0) {
                                             break label166;
                                          }

                                          var12 = (byte)((byte)(this.V.Y(var2) ? 1 : 0) ? 1 : 0);
                                       }

                                       if (var12 == 0) {
                                          return;
                                       }
                                    }

                                    var10000 = this;
                                 }

                                 if (var1 == 0) {
                                    if (!var10000.g(var5)) {
                                       this.V.J();
                                       return;
                                    }

                                    var10000 = this;
                                 }

                                 if (var1 == 0) {
                                    if (var10000.m.b("Legit")) {
                                       this.d(var2, var5, (var4 != 0));
                                       return;
                                    }

                                    var10000 = this;
                                 }

                                 var10000.b(var2, var5, (var4 != 0), "Instant click");
                                 return;
                              }

                              this.V.J();
                           }

                           return;
                        }
                     }
                  }
               }
            }
         }

         this.i("context changed", true);
         this.V.J();
         var10000 = this;
      }

      var10000.C = -1L;
   }

   private void b(long var1, com.larpclient.loader.features.q2.bw.e var3, boolean var4, String var5) {
      long var12 = 0;
      int var6;
      int var9;
      String var10;
      String var10000;
      String var10001;
      Object[] var10002;
      label30: {
         InventoryMenu var7 = this.t.player.inventoryMenu;
         var6 = com.larpclient.loader.features.q2.f.p;
         ClientPacketListener var8 = this.t.player.connection;
         var9 = var7.getStateId();
         var8.send(
            new ServerboundContainerClickPacket(
               var7.containerId,
               var9 + 32767 & 32767,
               (short)var3.menuSlot(),
               (byte)var3.button(),
               ContainerInput.SWAP,
               new Int2ObjectOpenHashMap(),
               HashedStack.create(var7.getCarried(), var8.decoratedHashOpsGenenerator())
            )
         );
         this.L.I(var1, var3.source(), var3.button(), var4);
         this.e = this.t.player;
         this.z = this.t.level;
         this.j = var1;
         this.V.y(var1, var3.equips());
         var10000 = "AutoTotem";
         var10001 = "{} {} to {} (client state {}), {} ms after the offhand needed a totem, {}; shown once the server answers";
         var10002 = (((new Object[]{var5, x(var3.source()), null, null, null, null} ? 1 : 0) != 0) ? 1 : 0);
         com.larpclient.loader.features.q2.bw.e var10005 = var3;
         if (var6 == 0) {
            if (var3.button() == 40) {
               var10 = "offhand";
               break label30;
            }

            var10005 = var3;
         }

         var10 = x(var10005.button());
      }

      label24: {
         var10002[2] = var10;
         var10002[3] = var9;
         long var11 = this.C;
         if (var6 == 0) {
            if (this.C < 0L) {
               var12 = -1L;
               break label24;
            }

            var11 = var1;
         }

         var12 = var11 - this.C;
      }

      var10002[4] = var12;
      var10002[5] = this.n() ? "server sees idle input" : "server sees movement";
      gw.a(var10000, var10001, var10002);
   }

   private void Y(long var1) {
      net.minecraft.client.multiplayer.@org.jspecify.annotations.Nullable PlayerInfo var10 = null;
      int var3;
      t var8;
      label75: {
         label78: {
            var3 = com.larpclient.loader.features.q2.f.p;
            var8 = this;
            if (var3 == 0) {
               if (this.g == this.t.player) {
                  var8 = this;
                  if (var3 != 0) {
                     break label75;
                  }

                  if (this.y == this.t.level) {
                     break label78;
                  }
               }

               var8 = this;
            }

            if (var3 == 0) {
               if (var8.L.K()) {
                  this.V("player or world changed");
               }

               var8 = this;
            }

            var8.F = false;
         }

         this.g = this.t.player;
         this.y = this.t.level;
         var8 = this;
      }

      label64: {
         ClientPacketListener var4 = var8.t.getConnection();
         ClientPacketListener var9 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               var10 = null;
               break label64;
            }

            var9 = var4;
         }

         var10 = var9.getPlayerInfo(this.t.player.getUUID());
      }

      int var12;
      label58: {
         PlayerInfo var5 = var10;
         PlayerInfo var10001 = var5;
         if (var3 == 0) {
            if (var5 == null) {
               var12 = 0;
               break label58;
            }

            var10001 = var5;
         }

         var12 = var10001.getLatency();
      }

      this.L.Q(var12);
      var8 = this;
      label52:
      if (var3 == 0) {
         if (this.L.f()) {
            var8 = this;
            if (var3 != 0) {
               break label52;
            }

            if (!m_.Y(this.t.options.keySwapOffhand)) {
               this.o(this.L.h(var1));
            }
         }

         var8 = this;
      }

      for (com.larpclient.loader.features.q2.bw.h.i var7 : var8.L.l(var1, this.v)) {
         this.o(var7);
         if (var3 != 0) {
            break;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void o(com.larpclient.loader.features.q2.bw.h.i var1) {
      t var10 = null;
      String var7 = null;
      int var2 = com.larpclient.loader.features.q2.f.p;
      com.larpclient.loader.features.q2.bw.h.i var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      label90: {
         if (var2 == 0) {
            if (var10000.kind() == ((com.larpclient.loader.features.q2.bw.h.m)null).J) {
               var7 = (var1.own() ? "Swap hands press" : "Player's swap hands press") + " from " + x(var1.source());
               break label90;
            }

            var10000 = var1;
         }

         var7 = "Click " + x(var10000.source()) + " to " + x(var1.target());
      }

      String var3;
      long var4;
      label94: {
         boolean var6;
         label81: {
            label80: {
               label79: {
                  label78: {
                     var3 = var7;
                     var4 = var1.millis();
                     var6 = var1.kind() == ((com.larpclient.loader.features.q2.bw.h.m)null).t;
                     if (var2 == 0) {
                        switch (((com.larpclient.loader.features.q2.t.v)null).X[var1.outcome().ordinal()]) {
                           case 1:
                              gw.a("AutoTotem", "{}: server answer seen after {} ms", new Object[]{var3, var4});
                              break;
                           case 2:
                              break label78;
                           case 3:
                              break label79;
                           case 4:
                              break label80;
                           case 5:
                              break label81;
                           case 6:
                              break label94;
                           default:
                              return;
                        }
                     }

                     if (var2 == 0) {
                        return;
                     }
                  }

                  gw.a("AutoTotem", "{}: the server's inventory after {} ms does not contain it (stale slot or cancelled); replanning", new Object[]{var3, var4});
                  if (var2 == 0) {
                     return;
                  }
               }

               gw.a("AutoTotem", "{}: a totem popped {} ms after it was sent; replanning", new Object[]{var3, var4});
               if (var2 == 0) {
                  return;
               }
            }

            gw.a("AutoTotem", "{}: released after {} ms without being sent; nothing to undo", new Object[]{var3, var4});
            if (var2 == 0) {
               return;
            }
         }

         String var8 = "AutoTotem";
         String var10001 = "{}: no answer after {} ms and {} server time syncs; the server ignored it, the slot may be {} again";
         Object[] var10002 = new Object[4];
         Object[] var10003 = var10002;
         byte var10004 = 0;
         String var10005 = var3;
         if (var2 == 0) {
            var10002[0] = var3;
            var10002[1] = var4;
            var10002[2] = 3;
            var10003 = var10002;
            var10004 = 3;
            var10005 = var6 ? "clicked" : "pressed";
         }

         label95: {
            var10003[var10004] = var10005;
            gw.b(var8, var10001, var10002);
            boolean var9 = var6;
            if (var2 == 0) {
               if (!var6) {
                  return;
               }

               var10 = this;
               if (var2 != 0) {
                  break label95;
               }

               var9 = this.F;
            }

            if (var9) {
               return;
            }

            gw.b("AutoTotem", "This server drops some inventory clicks; an anticheat such as Grim cancels clicks sent while moving. Swap Style Legit stops before clicking and equips hotbar totems with the swap hands key", new Object[0]);
            var10 = this;
         }

         var10.F = true;
         if (var2 == 0) {
            return;
         }
      }

      gw.b("AutoTotem", "{}: still unanswered after {} ms; releasing its slots", new Object[]{var3, var4});
   }

   private void V(String var1) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      this.K();
      int var2 = var10000;
      t var3 = this;
      if (var2 == 0) {
         if (this.L.K()) {
            gw.a("AutoTotem", "Dropped {} unanswered moves ({})", new Object[]{this.L.z(), var1});
         }

         this.L.d();
         this.C = -1L;
         var3 = this;
      }

      var3.S = false;
   }

   private void K() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var1 == 0) {
         if (!this.L.f()) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.t == null) {
            return;
         }

         var10000 = this;
      }

      label24: {
         CombatKeyAccessor var2 = (CombatKeyAccessor)var10000.t.options.keySwapOffhand;
         CombatKeyAccessor var4 = var2;
         if (var1 == 0) {
            if (var2.larpClickCount() <= 0) {
               break label24;
            }

            var4 = var2;
         }

         var4.larpSetClickCount(var2.larpClickCount() - 1);
      }

      com.larpclient.loader.features.q2.bw.h.i var3 = this.L.h(Util.getMillis());
      if (var3 != null) {
         gw.a("AutoTotem", "Withdrew the queued swap hands press after {} ms; nothing was sent", new Object[]{var3.millis()});
      }
   }

   private void d(long var1, com.larpclient.loader.features.q2.bw.e var3, boolean var4) {


      Screen var11 = null;
      String var12 = null;
      t var14 = null;
      Boolean var17 = null;
      String var18 = null;
      Object var21 = null;
      int var5;
      Screen var6;
      int var10;
      var10 = com.larpclient.loader.features.q2.f.p;
      var6 = this.t.gui.screen();
      var5 = var10;
      var10 = (var3.equips() ? 1 : 0);
      label122:
      if (var5 == 0) {
         label120: {
            if (var10 != 0) {
               var10 = (var3.source() ? 1 : 0);
               if (var5 != 0) {
                  break label122;
               }

               if (var10 < 9) {
                  var10 = (Boolean)this.f.getValue();
                  if (var5 != 0) {
                     break label122;
                  }

                  if (var10 != 0) {
                     var11 = var6;
                     if (var5 != 0) {
                        break label120;
                     }

                     if (var6 == null) {
                        long var22;
                        String var10001;
                        Object[] var10002;
                        label67: {
                           this.b = this.t.player;
                           this.J = this.t.level;
                           int var7 = this.t.player.getInventory().getSelectedSlot();
                           this.Q.p(var1, var7, var3.source(), this.c$I());
                           var12 = "AutoTotem";
                           var10001 = "Swap hands route: hotbar {} to offhand, selected slot {}, {} ms after the need, {} unanswered";
                           var10002 = new Object[]{(var3.source() ? 1 : 0) + 1, var7 + 1, null, null};
                           var22 = this.C;
                           if (var5 == 0) {
                              if (this.C < 0L) {
                                 var22 = -1L;
                                 break label67;
                              }

                              var22 = var1;
                           }

                           var22 -= this.C;
                        }

                        var10002[2] = var22;
                        var10002[3] = this.L.z();
                        gw.a(var12, var10001, var10002);
                        this.u(var1);
                        return;
                     }
                  }
               }
            }

            var11 = var6;
         }

         var10 = (var11 instanceof InventoryScreen ? 1 : 0);
      }

      int var9;
      label107: {
         var9 = var10;
         if (var5 == 0) {
            label103:
            if (!var4) {
               var10 = var9;
               if (var5 == 0) {
                  if (var9 != 0) {
                     break label103;
                  }

                  var14 = this;
                  if (var5 != 0) {
                     break label107;
                  }

                  var10 = (this.n() ? 1 : 0);
               }

               if (var10 == 0) {
                  return;
               }
            }

            this.b = this.t.player;
            this.J = this.t.level;
         }

         var14 = this;
      }

      int var20 = var9;
      if (var5 == 0) {
         var20 = var9 == 0 ? 1 : 0;
      }

      label92: {
         label127: {
            var14.l.J(var1, (var20 != 0));
            Object var16 = var6;
            if (var5 == 0) {
               if (var6 != null) {
                  break label127;
               }

               var16 = this.x.getValue();
            }

            var17 = (Boolean)var16;
            if (var5 != 0) {
               break label92;
            }

            if (var17) {
               var17 = true;
               break label92;
            }
         }

         var17 = false;
      }

      boolean var8;
      label81: {
         var8 = var17;
         if (var5 == 0) {
            if (!var8) {
               break label81;
            }

            this.G = new InventoryScreen(this.t.player);
         }

         this.t.gui.setScreen(this.G);
      }

      String var19;
      String var24;
      Object[] var10003;
      byte var10004;
      label74: {
         var18 = "AutoTotem";
         var19 = "Inventory visit for {} from {}: {}, waiting for idle input and no sprint, {} unanswered";
         var21 = new Object[]{var4 ? "equip" : "refill", null, null, null};
         var10003 = var21;
         var10004 = 1;
         int var23 = (var3.source() ? 1 : 0);
         if (var5 == 0) {
            var21[1] = x(var23);
            var10003 = var21;
            var10004 = 2;
            if (var8) {
               var24 = "opened the inventory";
               break label74;
            }

            var23 = var9;
         }

         var24 = var23 != 0 ? "player inventory already open" : "silent visit";
      }

      var10003[var10004] = var24;
      var21[3] = this.L.z();
      gw.a(var18, var19, var21);
      this.V(var1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void V(long var1) {
      com.larpclient.loader.features.q2.bw.e var11 = null;
      int var3;
      t var10000;
      var3 = com.larpclient.loader.features.q2.f.p;
      var10000 = this;
      label127:
      if (var3 == 0) {
         if (this.G != null) {
            var10000 = this;
            if (var3 != 0) {
               break label127;
            }

            if (this.t.gui.screen() != this.G) {
               gw.a("AutoTotem", "Opened inventory was closed after {} clicks; visit ended", new Object[]{this.l.x()});
               this.G = null;
               this.l.i();
               this.R();
               return;
            }
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.l.Z(var1)) {
            gw.b("AutoTotem", "Inventory visit timed out in stage {}; closing and releasing input", new Object[]{this.l.l()});
            this.i("timed out", true);
            return;
         }

         var10000 = this;
      }

      label142: {
         label131: {
            boolean var4;
            label132: {
               label133: {
                  var4 = var10000.n();
                  int var7 = ((com.larpclient.loader.features.q2.t.v)null).W[this.l.l().ordinal()];
                  if (var3 == 0) {
                     switch (var7) {
                        case 1:
                           var7 = (((((((((this.l.z(var1, var4, this.c()) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0);
                           break;
                        case 2:
                           break label133;
                        case 3:
                           break label132;
                        default:
                           break label131;
                     }
                  }

                  if (var7 == 0) {
                     return;
                  }

                  gw.a("AutoTotem", "Server has idle input and no sprint; first click after a human pause", new Object[0]);
                  if (var3 == 0) {
                     return;
                  }
               }

               var10000 = this;
               if (var3 == 0) {
                  if (this.l.Q()) {
                     this.b(var1, "click limit of 6 reached");
                     return;
                  }

                  var10000 = this;
               }

               if (var3 == 0) {
                  if (!var10000.l.C(var1, var4)) {
                     return;
                  }

                  var10000 = this;
               }

               boolean var5 = var10000.e();
               boolean var9 = var5;
               if (var3 == 0) {
                  if (!var5) {
                     this.C = -1L;
                  }

                  var9 = var5;
               }

               label102: {
                  label101: {
                     label100: {
                        if (var3 == 0) {
                           if (!var9) {
                              break label100;
                           }

                           var10000 = this;
                           if (var3 != 0) {
                              break label101;
                           }

                           var9 = this.L.A(var1);
                        }

                        if (var9) {
                           var11 = null;
                           break label102;
                        }
                     }

                     var10000 = this;
                  }

                  var11 = var10000.V(var5);
               }

               com.larpclient.loader.features.q2.bw.e var6 = var11;
               if (var6 == null) {
                  break label142;
               }

               var10000 = this;
               if (var3 == 0) {
                  if (!this.g(var6)) {
                     break label142;
                  }

                  this.b(var1, var6, var5, "Visit click");
                  var10000 = this;
               }

               var10000.l.z(var1, this.c$I());
               if (var3 == 0) {
                  return;
               }
            }

            var10000 = this;
            if (var3 == 0) {
               if (!this.l.l(var1, var4)) {
                  return;
               }

               this.S$V();
               gw.a("AutoTotem", "Closed the inventory while still; input released", new Object[0]);
               var10000 = this;
            }

            var10000.H();
            if (var3 == 0) {
               return;
            }
         }

         this.H();
         return;
      }

      var10000 = this;
      if (var3 == 0) {
         if (this.L.m(var1)) {
            return;
         }

         var10000 = this;
      }

      var10000.b(var1, "nothing left to click");
   }

   private void b(long var1, String var3) {
      int var4 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var4 == 0) {
         if (this.l.F(var1, this.c$I())) {
            gw.a("AutoTotem", "Clicks done ({}, {}); closing the inventory after a pause", new Object[]{this.l.x(), var3});
            if (var4 == 0) {
               return;
            }
         }

         gw.a("AutoTotem", "Visit ended after {} clicks ({})", new Object[]{this.l.x(), var3});
         var10000 = this;
      }

      var10000.H();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void u(long var1) {
      net.minecraft.world.item.ItemStack var10 = null;
      String var13 = null;
      LocalPlayer var4 = this.t.player;
      int var3 = com.larpclient.loader.features.q2.f.p;
      Inventory var5 = var4.getInventory();
      t var10000 = this;
      if (var3 == 0) {
         if (this.Q.c(var1)) {
            gw.b("AutoTotem", "Swap hands route timed out in stage {}", new Object[]{this.Q.T()});
            this.i("timed out", true);
            return;
         }

         var10000 = this;
      }

      bw.w var7 = var10000.Q;
      if (var3 == 0) {
         if (!var10000.Q.D(var1)) {
            return;
         }

         var7 = this.Q;
      }

      label137: {
         label138: {
            int var6 = var7.E();
            if (var3 == 0) {
               switch (((com.larpclient.loader.features.q2.t.v)null).y[this.Q.T().ordinal()]) {
                  case 1:
                     ItemStack var8 = var5.getItem(var6);
                     if (var3 == 0) {
                        if (!var8.is(Items.TOTEM_OF_UNDYING)) {
                           break label137;
                        }

                        var8 = var4.getOffhandItem();
                     }

                     if (var8.is(Items.TOTEM_OF_UNDYING)) {
                        break label137;
                     }

                     var5.setSelectedSlot(var6);
                     this.Q.T(var1, this.c$I());
                     gw.a("AutoTotem", "Selected hotbar {}; swap hands follows on a later tick", new Object[]{var6 + 1});
                     if (var3 == 0) {
                        return;
                     }
                  case 2:
                     label128: {
                        int var9 = var5.getSelectedSlot();
                        if (var3 == 0) {
                           if (var9 != var6) {
                              gw.a("AutoTotem", "Player changed the selected slot; swap hands route cancelled", new Object[0]);
                              this.Q.R();
                              this.R();
                              return;
                           }

                           var10 = var4.getOffhandItem();
                           if (var3 != 0) {
                              break label128;
                           }

                           var9 = (var10.is(Items.TOTEM_OF_UNDYING) ? 1 : 0);
                        }

                        if (var9 != 0) {
                           break label138;
                        }

                        var10 = var5.getItem(var6);
                     }

                     label130: {
                        boolean var11 = var10.is(Items.TOTEM_OF_UNDYING);
                        if (var3 == 0) {
                           if (!var11) {
                              break label138;
                           }

                           var10000 = this;
                           if (var3 != 0) {
                              break label130;
                           }

                           var11 = this.L.S(var6);
                        }

                        if (var11) {
                           break label138;
                        }

                        var10000 = this;
                     }

                     if (var3 == 0) {
                        if (!var10000.W()) {
                           return;
                        }

                        var10000 = this;
                     }

                     if (var3 == 0) {
                        if (m_.Y(var10000.t.options.keySwapOffhand)) {
                           return;
                        }

                        ((CombatKeyAccessor)this.t.options.keySwapOffhand).larpSetClickCount(1);
                        this.L.h(var1, var6);
                        this.e = var4;
                        this.z = this.t.level;
                        this.j = var1;
                        this.V.y(var1, true);
                        var10000 = this;
                     }

                     long var14;
                     String var10001;
                     Object[] var10002;
                     label81: {
                        var10000.Q.T(var1, this.c$I());
                        var13 = "AutoTotem";
                        var10001 = "Queued swap hands for hotbar {}, {} ms after the need; vanilla sends it next tick";
                        var10002 = new Object[]{var6 + 1, null};
                        var14 = this.C;
                        if (var3 == 0) {
                           if (this.C < 0L) {
                              var14 = -1L;
                              break label81;
                           }

                           var14 = var1;
                        }

                        var14 -= this.C;
                     }

                     var10002[1] = var14;
                     gw.a(var13, var10001, var10002);
                     if (var3 == 0) {
                        return;
                     }
                  case 3:
                     label97: {
                        if (this.Q.e(var5.getSelectedSlot())) {
                           var5.setSelectedSlot(this.Q.c());
                           gw.a("AutoTotem", "Restored hotbar {}", new Object[]{this.Q.c() + 1});
                           if (var3 == 0) {
                              break label97;
                           }
                        }

                        gw.a("AutoTotem", "Player chose another slot; restore skipped", new Object[0]);
                     }

                     this.Q.R();
                     this.R();
                     if (var3 == 0) {
                        return;
                     }
               }

               this.Q.R();
            }

            this.R();
            return;
         }

         gw.a("AutoTotem", "Offhand or hotbar changed before swap hands; restoring the slot", new Object[0]);
         this.Q.T(var1, this.c$I());
         return;
      }

      gw.a("AutoTotem", "Hotbar totem moved before selection; route cancelled", new Object[0]);
      this.Q.R();
      this.R();
   }

   private void i(String var1, boolean var2) {
      t var8 = null;
      int var3;
      boolean var5;
      label98: {
         label101: {
            var3 = com.larpclient.loader.features.q2.f.p;
            var5 = (boolean)this;
            if (var3 == 0) {
               if (this.b == null) {
                  break label101;
               }

               var5 = (boolean)this;
            }

            if (var3 == 0) {
               if (var5.b != this.t.player) {
                  break label101;
               }

               var5 = (boolean)this.J;
            }

            if (var5 == this.t.level) {
               var5 = true;
               break label98;
            }
         }

         var5 = false;
      }

      boolean var4 = var5;
      t var6 = this;
      if (var3 == 0) {
         if (this.l.W()) {
            label103: {
               var5 = var2;
               if (var3 == 0) {
                  if (!var2) {
                     break label103;
                  }

                  var5 = var4;
               }

               label104: {
                  if (var3 == 0) {
                     if (!var5) {
                        break label103;
                     }

                     var8 = this;
                     if (var3 != 0) {
                        break label104;
                     }

                     var5 = this.l.t();
                  }

                  if (!var5) {
                     break label103;
                  }

                  var8 = this;
               }

               label63:
               if (var3 == 0) {
                  if (var8.l.x() <= 0) {
                     var8 = this;
                     if (var3 != 0) {
                        break label63;
                     }

                     if (this.G == null) {
                        break label103;
                     }
                  }

                  var8 = this;
               }

               var8.S();
            }

            gw.a("AutoTotem", "Inventory visit stopped ({}) after {} clicks", new Object[]{var1, this.l.x()});
         }

         var6 = this;
      }

      label52:
      if (var3 == 0) {
         if (var6.Q.Y() && var4) {
            var6 = this;
            if (var3 != 0) {
               break label52;
            }

            if (this.Q.T() != bw.w.t.W) {
               var6 = this;
               if (var3 != 0) {
                  break label52;
               }

               if (this.Q.e(this.b.getInventory().getSelectedSlot())) {
                  this.b.getInventory().setSelectedSlot(this.Q.c());
                  gw.a("AutoTotem", "Swap hands route stopped ({}); restored hotbar {}", new Object[]{var1, this.Q.c() + 1});
               }
            }
         }

         var6 = this;
      }

      var6.A();
   }

   private void S$V() {
      net.minecraft.client.gui.Gui var4 = null;
      t var3 = null;
      LocalPlayer var2 = this.t.player;
      int var1 = com.larpclient.loader.features.q2.f.p;
      LocalPlayer var10000 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (var1 == 0) {
         if (var10000 != this.b) {
            return;
         }

         var10000 = var2;
      }

      if (var10000.containerMenu == var2.inventoryMenu) {
         label39: {
            label38: {
               label54: {
                  var3 = this;
                  if (var1 == 0) {
                     if (this.G != null) {
                        var4 = this.t.gui;
                        if (var1 != 0) {
                           break label54;
                        }

                        if (this.t.gui.screen() == this.G) {
                           var2.closeContainer();
                           if (var1 == 0) {
                              break label38;
                           }
                        }
                     }

                     var3 = this;
                  }

                  if (var1 != 0) {
                     break label39;
                  }

                  var4 = var3.t.gui;
               }

               if (!(var4.screen() instanceof InventoryScreen)) {
                  var2.connection.send(new ServerboundContainerClosePacket(var2.inventoryMenu.containerId));
               }
            }

            var3 = this;
         }

         var3.G = null;
      }
   }

   private void H() {
      this.l.i();
      this.R();
   }

   private void R() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      t var10000 = this;
      if (var1 == 0) {
         if (this.l.W()) {
            return;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.Q.Y()) {
            return;
         }

         var10000 = this;
      }

      var10000.A();
   }

   private void A() {
      this.K();
      this.l.i();
      this.Q.R();
      this.b = null;
      this.J = null;
      this.G = null;
   }

   private boolean f(Screen var1) {
      int var2;
      Object var3;
      label63: {
         var2 = com.larpclient.loader.features.q2.f.p;
         Screen var10000 = var1;
         if (var2 == 0) {
            if (var1 == null) {
               return true;
            }

            var3 = this;
            if (var2 != 0) {
               break label63;
            }

            var10000 = this.G;
         }

         if (var10000 != null) {
            var3 = var1;
            if (var2 != 0) {
               break label63;
            }

            if (var1 == this.G) {
               return true;
            }
         }

         var3 = this.q.getValue();
      }

      boolean var4 = (Boolean)var3;
      if (var2 == 0) {
         if (var4) {
            var4 = var1 instanceof InventoryScreen;
            if (var2 != 0) {
               return var4;
            }

            if (var4) {
               return true;
            }
         }

         var4 = var1 instanceof ChatScreen;
      }

      if (var2 != 0) {
         return var4;
      }

      if (!var4) {
         var4 = var1 instanceof PauseScreen;
         if (var2 != 0) {
            return var4;
         }

         if (!var4) {
            var4 = var1 instanceof ed;
            if (var2 != 0) {
               return var4;
            }

            if (!var4) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean W() {
      return this.t.gui.screen() == null;
   }

   private int z() {
      int var2 = 0;
      int var3 = 0;
      int var1 = com.larpclient.loader.features.q2.f.p;

      int var4;
      while (true) {
         if (var3 < 9) {
            label37: {
               t var10000 = this;
               if (var1 == 0) {
                  var4 = (this.t.player.getInventory().getItem(var3).is(Items.TOTEM_OF_UNDYING) ? 1 : 0);
                  if (var1 != 0) {
                     break;
                  }

                  if (var4 == 0) {
                     break label37;
                  }

                  var10000 = this;
               }

               var4 = (var10000.L.S(var3) ? 1 : 0);
               if (var1 == 0) {
                  if (var4 != 0) {
                     break label37;
                  }

                  var4 = var2 | 1 << var3;
               }

               var2 = var4;
            }

            var3++;
            if (var1 == 0) {
               continue;
            }
         }

         var4 = var2;
         break;
      }

      return var4;
   }

   private boolean n() {
      CombatLocalPlayerAccessor var2 = (CombatLocalPlayerAccessor)this.t.player;
      int var1 = com.larpclient.loader.features.q2.f.p;
      Input var3 = var2.larpLastSentInput();
      if (var3 != null) {
         boolean var10000 = var2.larpWasSprinting();
         if (var1 != 0) {
            return var10000;
         }

         if (bw.f(var10000, var3.forward(), var3.backward(), var3.left(), var3.right(), var3.jump(), var3.shift())) {
            return true;
         }
      }

      return false;
   }

   private int c$I() {
      return bw.A(((Double)this.P.getValue()).intValue(), ((Double)this.R.getValue()).intValue(), ThreadLocalRandom.current().nextDouble());
   }

   private boolean e() {
      ItemStack var1 = this.t.player.getOffhandItem();
      return bw.S(
         var1.is(Items.TOTEM_OF_UNDYING),
         var1.isEmpty(),
         this.I.b("Always"),
         this.t.player.getHealth(),
         this.t.player.getAbsorptionAmount(),
         (Boolean)this.X.getValue(),
         (Double)this.o.getValue()
      );
   }

   private com.larpclient.loader.features.q2.bw.e V(boolean var1) {
      long var3 = 0L;
      int var5 = 0;
      int var2 = com.larpclient.loader.features.q2.f.p;
      int var6 = 0;

      while (var6 < 36) {
         label54: {
            t var10000 = this;
            if (var2 == 0) {
               if (this.L.S(var6)) {
                  break label54;
               }

               var10000 = this;
            }

            ItemStack var7 = var10000.t.player.getInventory().getItem(var6);
            int var8 = (var7.is(Items.TOTEM_OF_UNDYING) ? 1 : 0);
            if (var2 == 0) {
               if (var8 != 0) {
                  var3 |= 1L << var6;
                  if (var2 == 0) {
                     break label54;
                  }
               }

               var8 = var6;
            }

            if (var2 == 0) {
               if (var8 >= 9) {
                  break label54;
               }

               var8 = (var7.isEmpty() ? 1 : 0);
            }

            if (var2 == 0) {
               if (var8 == 0) {
                  break label54;
               }

               var8 = var5 | 1 << var6;
            }

            var5 = var8;
         }

         var6++;
         if (var2 != 0) {
            break;
         }
      }

      return bw.I(var3, var5, var1, this.B.b("Hotbar"), (Boolean)this.Z.getValue(), ((Double)this.W.getValue()).intValue());
   }

   private boolean g(com.larpclient.loader.features.q2.bw.e var1) {
      net.minecraft.client.Minecraft var8 = null;
      com.larpclient.loader.features.q2.bw.e var6 = null;
      int var10000 = com.larpclient.loader.features.q2.f.p;
      Slot var3 = this.t.player.inventoryMenu.getSlot(var1.menuSlot());
      int var2 = var10000;
      Slot var4 = var3;
      if (var2 == 0) {
         if (!var3.getItem().is(Items.TOTEM_OF_UNDYING)) {
            return false;
         }

         var4 = var3;
      }

      if (var2 == 0) {
         if (!var4.mayPickup(this.t.player)) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.mayPlace(var1.equips() ? this.t.player.getOffhandItem() : ItemStack.EMPTY);
      if (var2 == 0) {
         if (!var5) {
            return false;
         }

         var5 = ((((this.L.S(var1.source()) ? 1 : 0) != 0) ? 1 : 0) != 0);
      }

      label66: {
         label87: {
            if (var2 == 0) {
               if (var5) {
                  return false;
               }

               var6 = var1;
               if (var2 != 0) {
                  break label87;
               }

               var5 = var1.equips();
            }

            if (!var5) {
               var5 = this.L.S(var1.button());
               if (var2 != 0) {
                  break label66;
               }

               if (var5) {
                  return false;
               }
            }

            var6 = var1;
         }

         var5 = var6.equips();
      }

      if (var2 == 0) {
         label48: {
            if (!var5) {
               var8 = this.t;
               if (var2 != 0) {
                  break label48;
               }

               if (!this.t.player.getInventory().getItem(var1.button()).isEmpty()) {
                  return false;
               }
            }

            var8 = this.t;
         }

         if (var2 != 0) {
            return (var8.player.inventoryMenu.containerId != 0);
         }

         var5 = pq.z(var8.player.inventoryMenu.containerId, var1.menuSlot(), var1.button(), ContainerInput.SWAP);
      }

      return var5;
   }

   private static String x(int var0) {
      int var1 = com.larpclient.loader.features.q2.f.p;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 == 40) {
            return "offhand";
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (var10000 < 9) {
            return "hotbar " + (var0 + 1);
         }

         var10000 = var0;
      }

      return "storage slot " + var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum v { W, X, y }
}
