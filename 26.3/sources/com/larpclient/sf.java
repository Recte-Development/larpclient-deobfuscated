package com.larpclient;

import com.larpclient.loader.f3;
import com.larpclient.module.Category;
import com.larpclient.module.Module;
import com.larpclient.module.vp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public final class sf extends Module implements rj.v {
   private static sf p;
   private static boolean h;
   public static  int[] g;
   static final double M = 35.0;
   static final int e = 10;
   private final com.larpclient.module.z X = this.addSetting(new com.larpclient.module.z("Grid Size", "Width and length of the drawing grid in blocks. A smaller grid keeps the drawing outside it", 16.0, 3.0, 32.0, 1.0));
   private final com.larpclient.module.z l = this.addSetting(new com.larpclient.module.z("Height Offset", "Blocks above (or below) your feet the drawing goes. 0 sets it on the ground you stand on", 0.0, -3.0, 3.0, 1.0));
   private final com.larpclient.module.z J = this.addSetting(new com.larpclient.module.z("Range", "How far blocks are placed from, capped by your real reach", 4.5, 2.0, 6.0, 0.5));
   private final com.larpclient.module.z V = this.addSetting(new com.larpclient.module.z("Ticks Between Blocks", "Ticks between two placements (20 ticks are one second)", 3.0, 1.0, 20.0, 1.0));
   private final com.larpclient.module.q O = this.addSetting(new com.larpclient.module.q("Show Preview", "Outline the drawing in the world: where it would go before you print, and what is left while it prints", true));
   private final com.larpclient.module.q Q = this.addSetting(new com.larpclient.module.q("Notify When Done", "Show a notification when every drawn block is placed", true));
   private final com.larpclient.module.h A = this.addSetting(new com.larpclient.module.h("Print Key", "Start printing the drawing where you stand, or stop a print", -1));
   private final List<vp> x = this.s();
   private f3.f L = new f3.f();
   private boolean T;
   private int k = 1;
   private f3.y E;
   private Object u;
   private Object Y;
   private int W = -1;
   private f3.p D;
   private String P;
   private boolean N;
   private int q;
   private final gf z;
   private volatile List<sf.x> U;
   private static  boolean S;
   private static Supplier<f3> r;
   private static Supplier<f3> v;
   private f3 I;
   private f3 b;
   private final sf.f w;
   private static  String[] a;
   private static  String[] c;

   public sf() {
      super("Printer", "Draw a flat pattern with your hotbar blocks and press Print to place it around you. Your camera never moves", Category.PLAYER, -1);
      boolean var10000 = sy.p;
      this.P = "Draw something, then press Print";
      this.q = -1073741824;
      boolean var1 = var10000;
      this.z = new gf();
      this.U = List.of();
      this.w = new sf.f();
      p = this;
      this.X.h(var1x -> this.E());
      Iterator var2 = this.x.iterator();

      while (true) {
         if (var2.hasNext()) {
            vp var3 = (vp)var2.next();
            if (var1) {
               break;
            }

            var3.h(var1x -> {
               boolean var2x = sy.p;
               sf var10000x = this;
               if (!var2x) {
                  if (this.T) {
                     return;
                  }

                  var10000x = this;
               }

               var10000x.L = f3.f.z(this.V());
            });
            if (!var1) {
               continue;
            }
         }

         var10000 = h;
         if (!var1) {
            if (h) {
               break;
            }

            var10000 = true;
         }

         h = var10000;
         LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var0 -> {
            sf var2x = p;
            boolean var1x = sy.p;
            sf var10000x = var2x;
            if (!var1x) {
               if (var2x == null) {
                  return;
               }

               var10000x = var2x;
            }

            var10000x.m$V();
         });
         break;
      }

      if (Module.Z) {
         sy.p = !var1;
      }
   }

   public static sf Y() {
      return p;
   }

   private List<vp> s() {
      boolean var10000 = sy.p;
      ArrayList var2 = new ArrayList();
      boolean var1 = var10000;
      int var3 = 1;

      while (var3 <= 6) {
         vp var4 = this.addSetting(new vp(var3 == 1 ? "Drawing" : "Drawing " + var3, "Part of the stored drawing. The grid on this page edits it", ""));
         var4.N(() -> false);
         var2.add(var4);
         var3++;
         if (var1) {
            break;
         }
      }

      return List.copyOf(var2);
   }

   private String[] V() {
      String[] var2 = new String[this.x.size()];
      int var3 = 0;
      boolean var1 = sy.p;

      String[] var10000;
      while (true) {
         if (var3 < var2.length) {
            var10000 = var2;
            if (var1) {
               break;
            }

            var2[var3] = this.x.get(var3).getValue();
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

   @Override
   public Module.q getTickPhase() {
      return Module.q.w;
   }

   @Override
   public Set<com.larpclient.module.y> getNetworkImpacts() {
      return Set.of(com.larpclient.module.y.U);
   }

   @Override
   public boolean allowsDetachedCamera() {
      return true;
   }

   @Override
   public String getStatus() {
      return this.P;
   }

   @Override
   public boolean waitsForSentLook() {
      return true;
   }

   public int i() {
      return this.X.getValue().intValue();
   }

   public com.larpclient.module.z u() {
      return this.X;
   }

   public int Q(int var1, int var2) {
      return this.L.I(var1, var2);
   }

   public int J() {
      return this.L.m(this.i());
   }

   public int n() {
      return this.k;
   }

   public void D(int var1) {
      this.k = Math.clamp(var1, 1, 9);
   }

   public boolean g(int var1, int var2, int var3) {
      boolean var4 = sy.p;
      int var10000 = var1;
      if (!var4) {
         label20:
         if (f3.f.X(var1, var2, this.i())) {
            f3.f var5 = this.L;
            int var10001 = var1;
            if (!var4) {
               if (this.L.I(var1, var2) == var3) {
                  break label20;
               }

               var5 = this.L;
               var10001 = var1;
            }

            var5.A(var10001, var2, var3);
            return true;
         }

         var10000 = 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public void k() {
      this.L.f();
      this.z();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void z() {
      sf var12 = null;
      boolean var10000 = sy.p;
      String[] var2 = this.L.K$String();
      boolean var1 = var10000;
      this.T = true;
      boolean var6 = false /* VF: Semaphore variable */;

      label44: {
         try {
            var6 = true;
            int var3 = 0;

            while (true) {
               if (var3 < this.x.size()) {
                  var12 = this;
                  if (var1) {
                     var6 = false;
                     break label44;
                  }

                  this.x.get(var3).I(var2[var3]);
                  var3++;
                  if (!var1) {
                     continue;
                  }

                  var6 = false;
                  break;
               }

               var6 = false;
               break;
            }
         } finally {
            if (var6) {
               this.T = false;
            }
         }

         var12 = this;
      }

      var12.T = false;
      gw.a(this.getName(), "Drawing saved: {} blocks on a {} grid", this.J(), this.i());
      this.E();
   }

   private void E() {
      boolean var1 = sy.p;
      sf var10000 = this;
      if (!var1) {
         if (this.E != null) {
            return;
         }

         var10000 = this;
      }

      var10000.P = this.J() == 0 ? "Draw something, then press Print" : "Ready: press Print";
   }

   public boolean m() {
      return this.E != null;
   }

   public String T() {
      boolean var1 = sy.p;
      sf var10000 = this;
      if (!var1) {
         if (this.E == null) {
            return this.J() + " blocks drawn on a " + this.i() + " by " + this.i() + " grid";
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.D == null) {
            return "Starting";
         }

         var10000 = this;
      }

      return var10000.D.placed() + " of " + this.D.total() + " placed";
   }

   public String j() {
      boolean var16 = false;

      sf var17 = null;
      boolean var1 = sy.p;
      Minecraft var10000 = getMc();
      if (!var1) {
         if (mc.player == null) {
            return "Join a world first";
         }

         var10000 = mc;
      }

      if (var10000.level != null) {
         int var2 = this.i();
         int var3 = this.L.m(var2);
         int var13 = var3;
         if (!var1) {
            if (var3 == 0) {
               return "Draw something first";
            }

            var13 = 9;
         }

         Item[] var4 = new Item[var13];
         boolean[] var5 = new boolean[10];
         int var6 = 0;

         label105:
         while (true) {
            int var14 = var6;
            int var10001 = 32;

            label103:
            while (true) {
               if (var14 >= var10001) {
                  break label105;
               }

               int var7 = 0;

               while (var7 < 32) {
                  var14 = var7;
                  var10001 = var6;
                  if (var1) {
                     continue label103;
                  }

                  if (f3.f.X(var7, var6, var2)) {
                     var5[this.L.I(var7, var6)] = true;
                  }

                  var7++;
                  if (var1) {
                     break;
                  }
               }

               var6++;
               if (var1) {
                  break label105;
               }
               break;
            }
         }

         ArrayList var9 = new ArrayList();
         int var10 = 0;

         label118: {
            label119: {
               while (true) {
                  if (var10 < 9) {
                     ItemStack var8 = mc.player.getInventory().getItem(var10);
                     if (var1) {
                        break;
                     }

                     label122: {
                        boolean var15 = var8.getItem() instanceof BlockItem;
                        if (!var1) {
                           if (var15) {
                              var4[var10] = var8.getItem();
                              if (!var1) {
                                 break label122;
                              }
                           }

                           var15 = var5[var10 + 1];
                        }

                        if (!var1 && var15) {
                           var9.add(String.valueOf(var10 + 1));
                        }
                     }

                     var10++;
                     if (!var1) {
                        continue;
                     }
                  }

                  var16 = var9.isEmpty();
                  if (var1) {
                     break label119;
                  }

                  if (!var16) {
                     return "Put blocks in hotbar slot " + String.join(", ", var9) + " first";
                  }
                  break;
               }

               var17 = this;
               if (var1) {
                  break label118;
               }

               var16 = this.isEnabled();
            }

            if (!var16) {
               this.enable();
            }

            var17 = this;
         }

         BlockPos var11 = var17.G();
         this.E = new f3.y(this.L, var2, var11, this.n$Direction(), var4);
         this.u = mc.level;
         this.Y = mc.player;
         this.D = null;
         this.W = mc.player.getInventory().getSelectedSlot();
         f3 var12 = this.N();
         if (!var1) {
            if (var12 != null) {
               var12.reset();
            }

            this.P = "Printing";
            gw.C(
               this.getName(),
               "Print started: {} blocks on a {} grid at {} facing {}, range={}, delay={}; silent turns, behind Freecam={}",
               var3,
               var2,
               var11.toShortString(),
               this.E.forward().getSerializedName(),
               this.J.getValue(),
               this.V.getValue(),
               qe.q()
            );
         }

         return "Printing " + var3 + " blocks";
      } else {
         return "Join a world first";
      }
   }

   public String t(String var1) {
      java.lang.String var9 = null;
      sf var8 = null;
      boolean var2 = sy.p;
      if (this.E == null) {
         return "Not printing";
      }

      int var5;
      label60: {
         label59: {
            Minecraft var10000 = mc;
            if (!var2) {
               if (mc.player == null) {
                  break label59;
               }

               var10000 = mc;
            }

            if (var10000.player == this.Y) {
               var5 = 1;
               break label60;
            }
         }

         var5 = 0;
      }

      byte var3;
      label51: {
         var3 = (byte)var5;
         this.E = null;
         this.u = this.Y = null;
         rj.A(this);
         f3 var4 = this.N();
         f3 var6 = var4;
         if (!var2) {
            if (var4 == null) {
               break label51;
            }

            var6 = var4;
         }

         var6.reset();
      }

      label45: {
         label44: {
            var5 = var3;
            if (!var2) {
               if (var3 == 0) {
                  break label44;
               }

               var8 = this;
               if (var2) {
                  break label45;
               }

               var5 = this.W;
            }

            if (var5 >= 0) {
               mc.player.getInventory().setSelectedSlot(this.W);
            }
         }

         this.W = -1;
         this.q = -1073741824;
         this.P = var1;
         var8 = this;
      }

      String var10;
      String var10001;
      Object[] var10002;
      label35: {
         var9 = var8.getName();
         var10001 = "Print stopped: {}{}";
         var10002 = new Object[]{var1, null};
         sf var10005 = this;
         if (!var2) {
            if (this.D == null) {
               var10 = "";
               break label35;
            }

            var10005 = this;
         }

         var10 = " (" + var10005.D.placed() + " of " + this.D.total() + " placed)";
      }

      var10002[1] = var10;
      gw.C(var9, var10001, var10002);
      return var1;
   }

   public String k$String() {
      boolean var1 = sy.p;
      sf var10000 = this;
      if (!var1) {
         if (this.E != null) {
            return this.t("Stopped");
         }

         var10000 = this;
      }

      String var2 = var10000.j();
      if (this.E != null) {
         mc.gui.setScreen(null);
      }

      return var2;
   }

   private BlockPos G() {
      return mc.player.blockPosition().above(this.l.getValue().intValue());
   }

   private Direction n$Direction() {
      return qe.E() == qe.i.K ? mc.player.getDirection() : Direction.fromYRot(qe.H());
   }

   private boolean t() {
      boolean var1 = sy.p;
      if (this.isRuntimeActive()) {
         Minecraft var10000 = mc;
         if (!var1) {
            if (mc.player == null) {
               return false;
            }

            var10000 = mc;
         }

         if (!var1) {
            if (var10000.level == null) {
               return false;
            }

            var10000 = mc;
         }

         if (!var1) {
            if (var10000.gameMode == null) {
               return false;
            }

            var10000 = mc;
         }

         if (!var1) {
            if (!var10000.player.isAlive()) {
               return false;
            }

            var10000 = mc;
         }

         boolean var2 = var10000.player.isSpectator();
         if (!var1) {
            if (var2) {
               return false;
            }

            var2 = q7.z(this);
         }

         label84: {
            if (!var1) {
               if (!var2) {
                  return false;
               }

               var10000 = mc;
               if (var1) {
                  break label84;
               }

               var2 = mc.isWindowActive();
            }

            if (!var2) {
               return false;
            }

            var10000 = mc;
         }

         boolean var4 = var10000.player.isUsingItem();
         if (!var1) {
            if (var4) {
               return false;
            }

            var4 = q7.G();
         }

         if (var1) {
            return var4;
         }

         if (!var4) {
            return true;
         }
      }

      return false;
   }

   private String Z() {
      boolean var1 = sy.p;
      Minecraft var10000 = mc;
      if (!var1) {
         if (!mc.player.isAlive()) {
            return "Waiting to respawn";
         }

         var10000 = mc;
      }

      boolean var2 = var10000.player.isSpectator();
      if (!var1) {
         if (var2) {
            return "Paused in spectator mode";
         }

         var2 = q7.z(this);
      }

      if (!var1) {
         if (!var2) {
            return "Paused while a screen is open";
         }

         if (var1) {
            return mc.player.isUsingItem() ? "Paused while an item is in use" : "Waiting";
         }

         var2 = mc.isWindowActive();
      }

      if (!var2) {
         return "Paused while the game is unfocused";
      } else {
         return mc.player.isUsingItem() ? "Paused while an item is in use" : "Waiting";
      }
   }

   public boolean I() {
      boolean var1 = sy.p;
      sf var10000 = this;
      if (!var1) {
         if (this.E == null) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.isRuntimeActive()) {
         Minecraft var2 = mc;
         if (!var1) {
            if (mc == null) {
               return false;
            }

            var2 = mc;
         }

         if (!var1) {
            if (var2.player == null) {
               return false;
            }

            var2 = mc;
         }

         if (!var1) {
            if (var2.player != this.Y) {
               return false;
            }

            var2 = mc;
         }

         if (var1) {
            return com.larpclient.DecompiledValues.bool(var2.player.tickCount);
         }

         if (var2.player.tickCount - this.q < 10) {
            return true;
         }
      }

      return false;
   }

   public gf e() {
      return this.z;
   }

   public double D() {
      return 35.0;
   }

   @Override
   public void aimPlacement(float var1, float var2) {
      boolean var8 = false;
      boolean var3 = sy.p;
      sf var10000 = this;
      if (!var3) {
         if (this.E == null) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.t()) {
            return;
         }

         var10000 = this;
      }

      if (q7.i(var10000)) {
         qe.i var4 = qe.E$qei();
         qe.i var7 = var4;
         if (!var3) {
            if (var4 == qe.i.B) {
               return;
            }

            var7 = var4;
         }

         if (!var3) {
            if (var7 == qe.i.z && !this.I()) {
               return;
            }

            var7 = var4;
         }

         label66: {
            label65: {
               if (!var3) {
                  if (var7 == qe.i.D) {
                     break label65;
                  }

                  var7 = var4;
               }

               if (var7 != qe.i.Y) {
                  var8 = false;
                  break label66;
               }
            }

            var8 = true;
         }

         boolean var5;
         label57: {
            var5 = var8;
            boolean var9 = var5;
            if (!var3) {
               if (var5) {
                  break label57;
               }

               var9 = qe.R(qe.i.z);
            }

            if (!var9) {
               return;
            }
         }

         label94: {
            f3 var6 = this.N();
            if (!var3) {
               if (var6 == null) {
                  return;
               }

               var6.aim(this.w, var1, var2);
               if (var3) {
                  break label94;
               }
            }

            if (!h_.P(h_.d.P)) {
               return;
            }

            this.q = mc.player.tickCount;
         }

         if (!var5) {
            qe.k(qe.i.z);
         }
      }
   }

   @Override
   public void onEnable() {
      boolean var10000 = sy.p;
      getMc();
      boolean var1 = var10000;
      f3 var2 = this.N();
      if (!var1) {
         if (var2 != null) {
            var2.reset();
         }

         this.L = f3.f.z(this.V());
         this.E();
         this.N = true;
         gw.C(this.getName(), "Enabled: {} blocks drawn on a {} grid; Print Key={}; silent turns, places behind Freecam too", this.J(), this.i(), this.A.getValueAsString());
      }
   }

   @Override
   public void onDisable() {
      boolean var1 = sy.p;
      sf var10000 = this;
      if (!var1) {
         if (this.E != null) {
            this.t("Turned off");
         }

         rj.A(this);
         var10000 = this;
      }

      f3 var2 = var10000.N();
      if (!var1) {
         if (var2 != null) {
            var2.reset();
         }

         this.U = List.of();
      }
   }

   @Override
   public void onTick() {
      sf var2 = null;
      boolean var1 = sy.p;
      Minecraft var10000 = getMc();
      if (!var1) {
         if (mc.player == null) {
            return;
         }

         var10000 = mc;
      }

      if (var10000.level != null) {
         this.q();
         var2 = this;
         label38:
         if (!var1) {
            label36:
            if (this.E != null) {
               sf var3 = this;
               if (!var1) {
                  if (this.u == mc.level) {
                     var2 = this;
                     if (var1) {
                        break label38;
                     }

                     if (this.Y == mc.player) {
                        break label36;
                     }
                  }

                  var3 = this;
               }

               var3.t("Stopped: the world changed");
            }

            var2 = this;
         }

         if (!var1) {
            if (var2.E != null) {
               this.i$V();
            }

            var2 = this;
         }

         var2.Q();
      }
   }

   private void q() {
      sf var6 = null;
      boolean var1;
      boolean var4;
      label68: {
         label71: {
            var1 = sy.p;
            Minecraft var10000 = mc;
            if (!var1) {
               if (mc.gui.screen() != null) {
                  break label71;
               }

               var10000 = mc;
            }

            var4 = var10000.isWindowActive();
            if (var1) {
               break label68;
            }

            if (var4) {
               var4 = true;
               break label68;
            }
         }

         var4 = false;
      }

      label57: {
         label72: {
            boolean var2 = var4;
            var4 = var2;
            if (!var1) {
               if (!var2) {
                  break label72;
               }

               var4 = q_.i(mc.getWindow().handle(), this.A.getValue());
            }

            if (var1) {
               break label57;
            }

            if (var4) {
               var4 = true;
               break label57;
            }
         }

         var4 = false;
      }

      boolean var3 = var4;
      if (!var1) {
         label44: {
            if (var3) {
               var6 = this;
               if (var1) {
                  break label44;
               }

               if (!this.N) {
                  String var7;
                  label39: {
                     sf var10001 = this;
                     if (!var1) {
                        if (this.E != null) {
                           var7 = this.t("Stopped");
                           break label39;
                        }

                        var10001 = this;
                     }

                     var7 = var10001.j();
                  }

                  this.G(var7);
               }
            }

            var6 = this;
         }

         var6.N = var3;
      }
   }

   private void i$V() {
      int var6 = 0;
      boolean var1 = sy.p;
      sf var10000 = this;
      if (!var1) {
         if (!this.t()) {
            rj.A(this);
            this.P = this.Z();
            return;
         }

         var10000 = this;
      }

      f3 var2 = var10000.R();
      if (!var1) {
         if (var2 == null) {
            this.P = "Waiting for the feature to load";
            return;
         }

         this.D = var2.tick(this.w, this.E);
      }

      var10000 = this;
      if (!var1) {
         if (!this.D.done()) {
            return;
         }

         var10000 = this;
      }

      f3.p var3;
      String var7;
      int var10001;
      label49: {
         var3 = var10000.D;
         var6 = var3.placed();
         var10001 = var3.total();
         f3.p var10002 = var3;
         if (!var1) {
            if (var3.blocked() <= 0) {
               var7 = "";
               break label49;
            }

            var10002 = var3;
         }

         var7 = ", " + var10002.blocked() + " spots taken by other blocks";
      }

      String var8;
      label43: {
         f3.p var10003 = var3;
         if (!var1) {
            if (var3.failed() <= 0) {
               var8 = "";
               break label43;
            }

            var10003 = var3;
         }

         var8 = ", " + var10003.failed() + " the server kept removing";
      }

      String var4 = "Printed " + var6 + " of " + var10001 + " blocks" + var7 + var8;
      this.t("Done: " + var4.substring("Printed ".length()));
      this.D = var3;
      if (this.Q.getValue()) {
         t.i().p(this.getName(), var4, var3.failed() + var3.blocked() == 0 ? t.c.O : t.c.m, 6000L);
      }
   }

   private void G(String var1) {
      boolean var2 = sy.p;
      String var10000 = this.getName();
      if (!var2) {
         gw.a(var10000, "Key: {}", var1);
         if (mc.player == null) {
            return;
         }

         var10000 = "Printer: " + var1;
      }

      MutableComponent var3 = Component.literal(var10000);
      mc.player.sendOverlayMessage(var3);
   }

   private void Q() {
      com.larpclient.loader.f3.f var16 = null;
      int var18 = 0;
      net.minecraft.core.BlockPos var20 = null;
      net.minecraft.world.item.Item var24 = null;
      boolean var26 = false;
      boolean var27 = false;
      boolean var1 = sy.p;
      sf var10000 = this;
      if (!var1) {
         if (!this.O.getValue()) {
            this.U = List.of();
            return;
         }

         var10000 = this;
      }

      label152: {
         if (!var1) {
            if (var10000.E != null) {
               var16 = this.E.canvas();
               break label152;
            }

            var10000 = this;
         }

         var16 = var10000.L;
      }

      f3.f var2;
      label146: {
         var2 = var16;
         var10000 = this;
         if (!var1) {
            if (this.E != null) {
               var18 = this.E.size();
               break label146;
            }

            var10000 = this;
         }

         var18 = var10000.i();
      }

      int var3;
      label140: {
         var3 = var18;
         var10000 = this;
         if (!var1) {
            if (this.E != null) {
               var20 = this.E.origin();
               break label140;
            }

            var10000 = this;
         }

         var20 = var10000.G();
      }

      BlockPos var4;
      label134: {
         var4 = var20;
         var10000 = this;
         if (!var1) {
            if (this.E != null) {
               var22 = this.E.forward();
               break label134;
            }

            var10000 = this;
         }

         var22 = var10000.n();
      }

      Direction var5 = var22;
      ArrayList var6 = new ArrayList();
      int var7 = 0;

      while (true) {
         if (var7 < 32) {
            if (var1) {
               break;
            }

            int var8 = 0;

            label122: {
               while (var8 < 32) {
                  int var9 = var2.I(var8, var7);
                  if (var1) {
                     break label122;
                  }

                  if (!var1) {
                     if (var9 != 0 && f3.f.X(var8, var7, var3)) {
                        BlockPos var10;
                        label114: {
                           var10 = f3.f.v(var4, var5, var8, var7);
                           var10000 = this;
                           if (!var1) {
                              if (this.E == null) {
                                 var24 = mc.player.getInventory().getItem(var9 - 1).getItem();
                                 break label114;
                              }

                              var10000 = this;
                           }

                           var24 = var10000.E.item(var9);
                        }

                        BlockState var12;
                        label108: {
                           label159: {
                              Item var11 = var24;
                              var12 = mc.level.getBlockState(var10);
                              Item var25 = var11;
                              if (!var1) {
                                 if (!(var11 instanceof BlockItem)) {
                                    break label159;
                                 }

                                 var25 = var11;
                              }

                              BlockItem var14 = (BlockItem)var25;
                              var26 = var12.is(var14.getBlock());
                              if (var1) {
                                 break label108;
                              }

                              if (var26) {
                                 var26 = true;
                                 break label108;
                              }
                           }

                           var26 = false;
                        }

                        boolean var13;
                        label97: {
                           label160: {
                              var13 = var26;
                              var27 = var13;
                              if (!var1) {
                                 if (var13) {
                                    break label160;
                                 }

                                 var27 = var12.canBeReplaced();
                              }

                              if (var1) {
                                 break label97;
                              }

                              if (!var27) {
                                 var27 = true;
                                 break label97;
                              }
                           }

                           var27 = false;
                        }

                        boolean var15 = var27;
                        var6.add(new sf.x(var10.immutable(), var15 ? -2528148 : g[var9 - 1], var13));
                     }

                     var8++;
                  }

                  if (var1) {
                     break;
                  }
               }

               var7++;
            }

            if (!var1) {
               continue;
            }
         }

         this.U = List.copyOf(var6);
         break;
      }
   }

   private void m$V() {
      boolean var1;
      sf var4;
      label43: {
         var1 = sy.p;
         Object var10000 = this;
         if (!var1) {
            if (!this.isRuntimeActive()) {
               return;
            }

            var4 = this;
            if (var1) {
               break label43;
            }

            var10000 = this.O.getValue();
         }

         if (!(Boolean)var10000) {
            return;
         }

         var4 = this;
      }

      for (sf.x var3 : var4.U) {
         if (!var1) {
            if (var3.done()) {
               continue;
            }

            Gizmos.cuboid(new AABB(var3.pos()).deflate(0.03), GizmoStyle.strokeAndFill(gb.n(var3.color(), 0.7), 1.0F, gb.n(var3.color(), 0.12F)));
         }

         if (var1) {
            break;
         }
      }
   }

   private f3 R() {
      boolean var1;
      f3 var2;
      label52: {
         var1 = sy.p;
         if (S) {
            f3 var3;
            label46: {
               var3 = r;
               if (!var1) {
                  if (r == null) {
                     var3 = null;
                     break label46;
                  }

                  var3 = r.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label52;
            }
         }

         sf var4 = this;
         if (!var1) {
            if (this.I == null) {
               this.I = new com.larpclient.loader.features.q0.h();
            }

            var4 = this;
         }

         var2 = var4.I;
      }

      f3 var5 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return var2;
            }

            if (var2 != this.b) {
               this.b = var2;
               if (var1) {
                  return var2;
               }

               var2.reset();
               if (S) {
                  gw.C(this.getName(), "Delivered printing attached");
               }
            }
         }

         var5 = var2;
      }

      return var5;
   }

   private f3 N() {
      boolean var1;
      f3 var3;
      var1 = sy.p;
      label36:
      if (S) {
         var3 = v;
         if (!var1) {
            if (v == null) {
               var3 = null;
               break label36;
            }

            var3 = v.get();
         }

         var3 = var3;
      } else {
         var3 = this.I;
      }

      f3 var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.b ? var2 : null;
      }
   }

   public static void g(Supplier<f3> var0, Supplier<f3> var1) {
      if (!S) {
         throw new IllegalStateException("The streamed Printer host requires its bootstrap marker");
      }

      r = Objects.requireNonNull(var0);
      v = Objects.requireNonNull(var1);
      gw.C(b(-31313, 1588), "Streamed printing bound");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private final class f implements f3.a {
      private static  String a;

      @Override
      public Module module() {
         return sf.this;
      }

      @Override
      public boolean ready() {
         return sf.this.t();
      }

      @Override
      public double range() {
         return sf.this.J.getValue();
      }

      @Override
      public int delay() {
         return sf.this.V.getValue().intValue();
      }

      @Override
      public void status(String var1) {
         label13: {
            boolean var2 = sy.p;
            String var10000 = var1;
            if (!var2) {
               if (var1.equals(sf.this.P)) {
                  break label13;
               }

               var10000 = sf.this.getName();
            }

            gw.a(var10000, a, var1);
         }

         sf.this.P = var1;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   }

   private record x(BlockPos pos, int color, boolean done) {
   }
}
