package com.larpclient.loader.features.q5;

import com.larpclient.ek;
import com.larpclient.g8;
import com.larpclient.gf;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.m3;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.rj;
import com.larpclient.mixin.CombatMinecraftAccessor;
import com.larpclient.mixin.LungeGameModeAccessor;
import com.larpclient.module.Module;
import com.larpclient.module.v6;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.UseCooldown;
import net.minecraft.world.phys.Vec3;

public final class h implements com.larpclient.loader.y {
   private static final int q = 20;
   private static final int Q = 20;
   private static final int h = 20;
   private static final int D = 3;
   private static final int X = 4;
   private static final double m = 0.6;
   private static final double e = 5.0;
   private static final float x = 0.05F;
   public static final float S = 2.5F;
   private Module g;
   private Minecraft U;
   private com.larpclient.module.h s;
   private com.larpclient.module.i k;
   private com.larpclient.module.i J;
   private com.larpclient.module.z p;
   private com.larpclient.module.z y;
   private com.larpclient.module.z F;
   private com.larpclient.module.q T;
   private com.larpclient.module.q R;
   private gf H;
   private m3 r;
   private boolean K;
   private final a a = new a();
   private final Set<Integer> G = new HashSet<>();
   private final List<com.larpclient.loader.features.q5.h.n> f = new ArrayList<>();
   private LocalPlayer i;
   private ClientLevel C;
   private long l;
   private long b = Long.MIN_VALUE;
   private long j = -1L;
   private float[] B;
   private float V;
   private float n;
   private List<com.larpclient.x.n> M;
   private Vec3 d;
   private Vec3 Y = Vec3.ZERO;
   private Vec3 c;
   private Vec3 P = Vec3.ZERO;
   private Vec3 w = Vec3.ZERO;
   private Vec3 A = Vec3.ZERO;
   private Vec3 O = Vec3.ZERO;
   private float W;
   private float u;
   private ThrownEnderpearl z;
   private com.larpclient.x.h N;
   private com.larpclient.x.h o;
   private String E = a(1922, 17131);
   private static  String[] t;
   private static  String[] v;

   public void attach(com.larpclient.loader.y.q var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var2) {
         if (this.g != null) {
            return;
         }

         this.g = var1.module();
         this.U = Minecraft.getInstance();
         this.s = var1.bind();
         this.k = var1.direction();
         this.J = var1.timing();
         this.p = var1.delay();
         this.y = var1.turnSpeed();
         this.T = var1.swapBack();
         this.F = var1.returnSpeed();
         this.R = var1.humanize();
         this.H = var1.aim();
         var10000 = this;
      }

      var10000.r = new m3(this.g);
   }

   public String status() {
      return this.E;
   }

   public boolean wantsView() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (this.i == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.i != this.U.player) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.C != this.U.level) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.a.o();
      if (var1) {
         return var2;
      }

      if (var2) {
         return true;
      }

      long var3;
      int var4 = (var3 = this.l - this.b) == 0L ? 0 : (var3 < 0L ? -1 : 1);
      return (boolean)(var1 ? (var4 != 0) : (var4 == 0));
   }

   public void press() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (this.a.U()) {
            return;
         }

         var10000 = this;
      }

      var10000.cancel(a(1939, 16242));
   }

   private boolean u() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (this.U == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.U.player == null) {
            return false;
         }

         var10000 = this;
      }

      return var10000.U.level != null;
   }

   public void tick() {
      float[] var8 = null;
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (!this.u()) {
            this.cancel(a(1940, -24763));
            this.f.clear();
            return;
         }

         var10000 = this;
      }

      label141: {
         label145: {
            if (!var1) {
               if (var10000.i == this.U.player) {
                  var10000 = this;
                  if (var1) {
                     break label141;
                  }

                  if (this.C == this.U.level) {
                     break label145;
                  }
               }

               var10000 = this;
            }

            label132: {
               label131:
               if (!var1) {
                  if (!var10000.a.o()) {
                     var10000 = this;
                     if (var1) {
                        break label131;
                     }

                     if (this.l != this.b) {
                        var8 = null;
                        break label132;
                     }
                  }

                  var10000 = this;
               }

               var8 = var10000.B;
            }

            float[] var2 = var8;
            this.cancel(a(1976, 32661));
            this.f.clear();
            this.i = this.U.player;
            var10000 = this;
            if (var1) {
               break label141;
            }

            this.C = this.U.level;
            this.d = null;
            if (var2 != null) {
               this.i.setYRot(var2[0]);
               this.i.setXRot(var2[1]);
               this.i.yRotO = var2[0];
               this.i.xRotO = var2[1];
               gw.C(a(1978, 4187), a(1930, 4844), new Object[]{u(var2[0]), u(var2[1])});
            }
         }

         var10000 = this;
      }

      if (!var1) {
         var10000.l++;
         if (qe.E() == com.larpclient.qe.i.L) {
            this.B = qe.Q(qe.H(), qe.x(), this.U.options.getCameraType().isMirrored());
         }

         var10000 = this;
      }

      Vec3 var6;
      Vec3 var10001;
      var6 = var10000.i.position();
      var10001 = this.d;
      label117:
      if (!var1) {
         label114:
         if (this.d != null) {
            var10001 = var6;
            h var10002 = this;
            if (!var1) {
               if (var6.distanceToSqr(this.d) > 16.0) {
                  break label114;
               }

               var10001 = var6;
               var10002 = this;
            }

            var10001 = var10001.subtract(var10002.d);
            break label117;
         }

         var10001 = Vec3.ZERO;
      }

      this.Y = var10001;
      this.d = var6;
      this.r();
      boolean var3 = this.a.m();
      a.d var4 = this.a.s();
      if (var4 == a.d.w) {
         label147: {
            boolean var10 = var3;
            if (!var1) {
               label87: {
                  if (var3) {
                     var10000 = this;
                     if (var1) {
                        break label87;
                     }

                     if (!this.a.q()) {
                        this.V = this.n = 0.0F;
                        this.a.U(this.l);
                     }
                  }

                  var10000 = this;
               }

               if (var1) {
                  break label147;
               }

               var10 = var10000.a.q();
            }

            if (!var10) {
               return;
            }

            var10000 = this;
         }

         var10000.I();
      } else {
         String var5 = this.R();
         if (!var1) {
            if (var5 == null) {
               var10000 = this;
               if (!var1) {
                  if (!this.a.C(this.l)) {
                     if (var4 == a.d.C) {
                        this.X();
                        if (!var1) {
                           return;
                        }
                     }

                     this.B();
                     return;
                  }

                  var10000 = this;
               }

               var10000.cancel(var4 == a.d.C ? a(1982, 2132) : (this.K() ? a(1936, 16799) : a(1953, -11956)));
               return;
            }

            this.cancel(var5);
         }
      }
   }

   private void I() {
      h var6 = null;
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      String var2 = this.R();
      boolean var1 = (var10000 != 0);
      String var4 = var2;
      if (!var1) {
         if (var2 == null) {
            var2 = this.c$String();
         }

         var4 = var2;
      }

      if (var4 != null) {
         this.a.i();
         this.a(var2);
      } else {
         int var3 = this.c();
         if (!var1) {
            if (var3 > 0) {
               label36: {
                  label46: {
                     var10000 = var3;
                     if (!var1) {
                        if (var3 > 30) {
                           break label36;
                        }

                        var6 = this;
                        if (var1) {
                           break label46;
                        }

                        var10000 = (this.a.N(this.l) ? 1 : 0);
                     }

                     if (var10000 != 0) {
                        break label36;
                     }

                     var6 = this;
                  }

                  var6.E = String.format(Locale.ROOT, a(1934, 12576), var3 / 20.0);
                  return;
               }

               this.a.i();
               this.a(String.format(Locale.ROOT, a(1970, -7922), var3 / 20.0));
               return;
            }

            this.a.i();
            this.q();
         }
      }
   }

   private int c() {
      float var1 = this.X(Items.ENDER_PEARL);
      float var2 = this.X(Items.WIND_CHARGE);
      int var3 = Math.max(j(var1, this.V, Items.ENDER_PEARL), j(var2, this.n, Items.WIND_CHARGE));
      this.V = var1;
      this.n = var2;
      return var3;
   }

   private float X(Item var1) {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var3 = rj.g(var1, true);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 == -1) {
            return 0.0F;
         }

         var10000 = var3;
      }

      ItemStack var4 = var10000 == -2 ? this.i.getOffhandItem() : this.i.getInventory().getItem(var3);
      return this.i.getCooldowns().getCooldownPercent(var4, 0.0F);
   }

   private static int j(float var0, float var1, Item var2) {
      boolean var3 = com.larpclient.loader.features.q5.e.d;
      float var10000 = var0;
      if (!var3) {
         if (var0 <= 0.0F) {
            return 0;
         }

         var10000 = var1 - var0;
      }

      float var4 = var10000;
      var10000 = var4;
      float var10001 = 0.0F;
      if (!var3) {
         if (!(var4 > 0.0F)) {
            UseCooldown var5 = (UseCooldown)new ItemStack(var2).get(DataComponents.USE_COOLDOWN);
            UseCooldown var7 = var5;
            if (!var3) {
               if (var5 == null) {
                  return (int)Math.ceil(var0 * 20);
               }

               var7 = var5;
            }

            return (int)Math.ceil(var0 * var7.ticks());
         }

         var10000 = var0;
         var10001 = var4;
      }

      return (int)Math.ceil(var10000 / var10001);
   }

   private void q() {
      com.larpclient.x.h var16 = null;
      java.lang.String var18 = null;
      float var10005 = 0;
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      String var2 = this.R();
      boolean var1 = var10000;
      String var14 = var2;
      if (!var1) {
         if (var2 == null) {
            var2 = this.c$String();
         }

         var14 = var2;
      }

      if (var14 != null) {
         this.a(var2);
      } else {
         float var4;
         float var5;
         float var6;
         com.larpclient.x.h var8;
         label122: {
            float[] var3 = this.u$F();
            var4 = var3[0];
            var5 = var3[1];
            var6 = this.C$Z() ? -90.0F : var5;
            Vec3 var7 = this.i.getEyePosition();
            if (this.X$Z()) {
               com.larpclient.x.j var9 = com.larpclient.x.c(var7, var4, var6, this.N(), this.F(), 0.6);
               if (!var1) {
                  if (var9 == null) {
                     this.a(this.C$Z() ? a(1979, -18507) : a(1974, -20943));
                     return;
                  }

                  var6 = var9.pitch();
               }

               var8 = var9.plan();
               if (!var1) {
                  break label122;
               }
            }

            label107: {
               Vec3 var12 = com.larpclient.x.m(var4, var6);
               h var15 = this;
               if (!var1) {
                  if (this.K()) {
                     var16 = com.larpclient.x.U(this.d(var7, var12, this.N(), ((Double)this.p.getValue()).intValue()), var7, this.N(), var12, this.F());
                     break label107;
                  }

                  var15 = this;
               }

               var16 = var15.v(var7, var12, this.N());
            }

            var8 = var16;
            if (var1) {
               return;
            }

            if (var8 == null || var8.reliability() < 0.6) {
               this.a(this.S(var8));
               return;
            }
         }

         this.W = var4;
         this.u = var6;
         this.N = var8;
         this.G.clear();
         Iterator var13 = this.U.level.entitiesForRendering().iterator();

         while (true) {
            if (var13.hasNext()) {
               Entity var10 = (Entity)var13.next();
               if (var1) {
                  break;
               }

               label86: {
                  Entity var17 = var10;
                  if (!var1) {
                     if (!(var10 instanceof ThrownEnderpearl)) {
                        break label86;
                     }

                     var17 = var10;
                  }

                  ThrownEnderpearl var11 = (ThrownEnderpearl)var17;
                  if (var11.getOwner() == this.i) {
                     this.G.add(var11.getId());
                  }
               }

               if (!var1) {
                  continue;
               }
            }

            this.a.c(this.l, 20);
            this.H.mark();
            break;
         }

         String var19;
         String var10001;
         Object[] var10002;
         Object[] var10003;
         byte var10004;
         label76: {
            label75: {
               label124: {
                  this.E = this.t(var4, var6) ? a(1977, 28795) : a(1983, 15357);
                  var18 = a(1978, 4187);
                  var10001 = a(1965, -7319);
                  var10002 = new Object[]{this.k.getValue(), this.J.getValue(), null, null, null, null, null, null};
                  var10003 = var10002;
                  var10004 = 2;
                  var10005 = var6;
                  if (!var1) {
                     var10002[2] = u(var6);
                     var10003 = var10002;
                     var10004 = 3;
                     if (this.C$Z()) {
                        break label124;
                     }

                     var10005 = var6;
                  }

                  if (var1) {
                     break label75;
                  }

                  if (var10005 < var5 - 0.5F) {
                     var10005 = var5;
                     break label75;
                  }
               }

               var19 = "";
               break label76;
            }

            var19 = " raised from " + u(var10005);
         }

         var10003[var10004] = var19;
         var10002[4] = var8.nominal().tick();
         var10002[5] = S(var8.nominal().point());
         var10002[6] = var8.score();
         var10002[7] = var8.samples();
         gw.C(var18, var10001, var10002);
         this.X();
      }
   }

   private com.larpclient.x.h v(Vec3 var1, Vec3 var2, Vec3 var3) {
      com.larpclient.x.h var5 = null;
      boolean var4 = com.larpclient.loader.features.q5.e.d;
      int var6 = 1;

      com.larpclient.x.h var10000;
      while (true) {
         if (var6 <= 20) {
            var10000 = com.larpclient.x.h(this.d(var1, var2, var3, var6), var1, var3, this.F());
            if (var4) {
               break;
            }

            com.larpclient.x.h var7;
            var7 = var10000;
            var10000 = var7;
            label48:
            if (!var4) {
               if (var7 != null) {
                  var10000 = var7;
                  if (var4) {
                     break label48;
                  }

                  if (var7.reliability() >= 0.6) {
                     return var7;
                  }
               }

               var10000 = var7;
            }

            label60: {
               if (!var4) {
                  if (var10000 == null) {
                     break label60;
                  }

                  var10000 = var5;
               }

               label39:
               if (!var4) {
                  if (var10000 != null) {
                     var10000 = var7;
                     if (var4) {
                        break label39;
                     }

                     if (var7.score() <= var5.score()) {
                        break label60;
                     }
                  }

                  var10000 = var7;
               }

               var5 = var10000;
            }

            var6++;
            if (!var4) {
               continue;
            }
         }

         var10000 = var5;
         break;
      }

      return var10000;
   }

   private List<com.larpclient.x.n> d(Vec3 var1, Vec3 var2, Vec3 var3, int var4) {
      return com.larpclient.x.n(var1, var2, var3, var4, this.F());
   }

   private String S(com.larpclient.x.h var1) {
      boolean var2;
      label38: {
         var2 = com.larpclient.loader.features.q5.e.d;
         h var10000 = this;
         if (!var2) {
            if (!this.K()) {
               break label38;
            }

            var10000 = this;
         }

         if (!var10000.C$Z()) {
            return a(1963, -31338);
         }
      }

      if (var1 == null) {
         return this.C$Z() ? a(1941, 22106) : a(1955, 9715);
      }

      Locale var3;
      String var4;
      String var10001;
      Object[] var10002;
      Object[] var10003;
      byte var10004;
      label31: {
         var3 = Locale.ROOT;
         var10001 = a(1981, 22184);
         var10002 = new Object[3];
         var10003 = var10002;
         var10004 = 0;
         int var10005 = var1.score();
         if (!var2) {
            var10002[0] = var10005;
            var10002[1] = var1.samples();
            var10003 = var10002;
            var10004 = 2;
            if (this.K()) {
               var4 = a(1951, -29682);
               break label31;
            }

            var10005 = this.C();
         }

         var4 = var10005 != 0 ? a(1964, 17278) : a(1921, 30986);
      }

      var10003[var10004] = var4;
      return String.format(var3, var10001, var10002);
   }

   private void X() {
      com.larpclient.module.Module var2 = null;
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (q7.i(this.g)) {
            this.k(this.W, this.u);
         }

         var10000 = this;
      }

      Runnable var3;
      label21: {
         var2 = var10000.g;
         h var10001 = this;
         if (!var1) {
            if (this.X$Z()) {
               var3 = this::j;
               break label21;
            }

            var10001 = this;
         }

         var3 = var10001::y;
      }

      q7.j(var2, var3, this::z);
   }

   private boolean z() {
      h var7 = null;
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      int var10000 = (this.g.isRuntimeActive() ? 1 : 0);
      if (!var1) {
         label89:
         if (var10000 != 0) {
            h var5 = this;
            if (!var1) {
               if (this.a.s() != a.d.C) {
                  break label89;
               }

               var5 = this;
            }

            label115: {
               label116: {
                  if (!var1) {
                     if (var5.R() != null) {
                        break label89;
                     }

                     var5 = this;
                     if (var1) {
                        break label116;
                     }
                  }

                  if (var5.X$Z()) {
                     var10000 = (this.a(this.W, this.u, 2.5F) ? 1 : 0);
                     if (var1) {
                        return var10000;
                     }

                     if ((var10000 == 0)) {
                        break label89;
                     }
                     break label115;
                  }

                  var5 = this;
               }

               var10000 = (var5.t(this.W, this.u) ? 1 : 0);
               if (var1) {
                  return var10000;
               }

               if ((var10000 == 0)) {
                  break label89;
               }
            }

            var10000 = (this.C(Items.ENDER_PEARL) ? 1 : 0);
            if (var1) {
               return var10000;
            }

            if (var10000 != 0) {
               var10000 = (this.C(Items.WIND_CHARGE) ? 1 : 0);
               if (var1) {
                  return var10000;
               }

               if (var10000 != 0) {
                  var10000 = (this.x(Items.ENDER_PEARL) ? 1 : 0);
                  if (var1) {
                     return var10000;
                  }

                  label73:
                  if (var10000 != 0) {
                     label117: {
                        var10000 = (v6.Q() ? 1 : 0);
                        if (!var1) {
                           if (var10000 != 0) {
                              break label73;
                           }

                           var7 = this;
                           if (var1) {
                              break label117;
                           }

                           var10000 = this.X();
                        }

                        if ((var10000 == 0)) {
                           return true;
                        }

                        var7 = this;
                     }

                     if (!var1) {
                        if (!var7.x(Items.WIND_CHARGE)) {
                           return false;
                        }

                        var7 = this;
                     }

                     Vec3 var2 = var7.i.getEyePosition();
                     Vec3 var3 = com.larpclient.x.m(this.i.getYRot(), this.i.getXRot());
                     com.larpclient.x.h var4 = com.larpclient.x.U(com.larpclient.x.S(var2, var3, this.N(), this.F()), var2, this.N(), var3, this.F());
                     com.larpclient.x.h var8 = var4;
                     if (!var1) {
                        if (var4 == null) {
                           return false;
                        }

                        var8 = var4;
                     }

                     double var10;
                     var10000 = (var10 = var8.reliability() - 0.6) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
                     if (!var1) {
                        if (var10000 < 0) {
                           return false;
                        }

                        this.o = var4;
                        var10000 = 1;
                     }

                     return (var10000 != 0);
                  }
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private void j() {
      java.lang.String var9 = null;
      int var14 = 0;
      int var16 = 0;
      com.larpclient.x.h var2 = this.o;
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      this.P = this.i.position();
      boolean var1 = var10000;
      boolean var3 = false;
      boolean var4 = false;
      if (!var1) {
         try {
            var3 = this.P(Items.ENDER_PEARL);
            if (var3) {
               var4 = this.P(Items.WIND_CHARGE);
            }
         } finally {
            this.V();
         }
      }

      var10000 = var3;
      if (!var1) {
         if (!var3) {
            this.cancel(a(1931, -15201));
            return;
         }

         var10000 = var4;
      }

      if (!var10000) {
         this.cancel(a(1920, -16318));
      } else {
         Serializable var10;
         String var10001;
         Object[] var10002;
         label109: {
            this.N = var2;
            this.b = this.l;
            this.a.F(this.l, 1);
            this.a.v();
            this.A(var2);
            this.E = a(1938, -26067);
            var9 = a(1978, 4187);
            var10001 = a(1937, -31666);
            var10002 = new Object[]{u(this.i.getYRot()), u(this.i.getXRot()), S(this.i.getEyePosition()), this.H.summary(), null, null, null, null};
            com.larpclient.x.h var10005 = var2;
            if (!var1) {
               if (var2 == null) {
                  var10 = "?";
                  break label109;
               }

               var10005 = var2;
            }

            var10 = var10005.nominal().tick();
         }

         label103: {
            var10002[4] = var10;
            com.larpclient.x.h var11 = var2;
            if (!var1) {
               if (var2 == null) {
                  var10 = "?";
                  break label103;
               }

               var11 = var2;
            }

            var10 = S(var11.nominal().point());
         }

         label97: {
            var10002[5] = var10;
            com.larpclient.x.h var13 = var2;
            if (!var1) {
               if (var2 == null) {
                  var14 = 0;
                  break label97;
               }

               var13 = var2;
            }

            var14 = var13.score();
         }

         label91: {
            var10002[6] = var14;
            com.larpclient.x.h var15 = var2;
            if (!var1) {
               if (var2 == null) {
                  var16 = 0;
                  break label91;
               }

               var15 = var2;
            }

            var16 = var15.samples();
         }

         var10002[7] = var16;
         gw.C(var9, var10001, var10002);
      }
   }

   private void y() {
      com.larpclient.loader.features.q5.a var4 = null;
      String var6 = null;
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      this.P = this.i.position();
      boolean var1 = var10000;
      Vec3 var2 = this.i.getEyePosition();
      Vec3 var3 = this.N();
      if (!var1) {
         if (!this.O(Items.ENDER_PEARL)) {
            this.cancel(a(1947, -17152));
            return;
         }

         this.W = this.i.getYRot();
         this.u = this.i.getXRot();
         this.w = var2;
         this.A = com.larpclient.x.m(this.W, this.u);
         this.O = var3;
      }

      int var7;
      long var10001;
      label32: {
         var4 = this.a;
         var10001 = this.l;
         Object var10002 = this;
         if (!var1) {
            if (!this.K()) {
               var7 = 21;
               break label32;
            }

            var10002 = this.p.getValue();
         }

         var7 = ((Double)var10002).intValue() + 1;
      }

      label26: {
         var4.F(var10001, var7);
         Object var5 = this;
         if (!var1) {
            if (!this.K()) {
               var6 = a(1975, 4229);
               break label26;
            }

            var5 = this.p.getValue();
         }

         var6 = "Pearl thrown; wind charge in " + ((Double)var5).intValue() + " ticks";
      }

      this.E = var6;
      gw.C(a(1978, 4187), a(1932, 27327), new Object[]{u(this.W), u(this.u), S(var2), this.H.summary()});
      this.H.mark();
   }

   private void B() {
      boolean var1;
      h var10000;
      var1 = com.larpclient.loader.features.q5.e.d;
      var10000 = this;
      label71:
      if (!var1) {
         this.o();
         if (this.z != null) {
            var10000 = this;
            if (var1) {
               break label71;
            }

            if (this.z.isRemoved()) {
               this.cancel(a(1960, 29336));
               return;
            }
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.K()) {
            var10000 = this;
            if (!var1) {
               if (q7.i(this.g)) {
                  this.k(this.W, this.u);
               }

               var10000 = this;
            }

            if (!var1) {
               if (var10000.a.y(this.l) < ((Double)this.p.getValue()).intValue()) {
                  return;
               }

               var10000 = this;
            }

            q7.j(var10000.g, this::C, this::T);
            return;
         }

         var10000 = this;
      }

      List var2;
      label63: {
         var2 = var10000.P();
         var10000 = this;
         if (!var1) {
            if (this.c != null) {
               break label63;
            }

            var10000 = this;
         }

         var10000.c = ((com.larpclient.x.n)var2.get(0)).j();
      }

      com.larpclient.x.h var3 = com.larpclient.x.h(var2, this.i.getEyePosition(), this.N(), this.F());
      if (!var1) {
         if (var3 != null && !(var3.reliability() < 0.6)) {
            this.N = var3;
            float[] var4 = h_.J(Vec3.ZERO, var3.direction());
            if (!var1) {
               this.W = var4[0];
               this.u = Mth.clamp(var4[1], -90.0F, 90.0F);
               if (q7.i(this.g)) {
                  this.k(this.W, this.u);
               }

               q7.j(this.g, this::C, this::T);
               this.E = a(1926, 22680);
            }

            return;
         }

         this.E = a(1959, -6566);
      }
   }

   private boolean T() {
      h var5 = null;
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      int var10000 = (this.g.isRuntimeActive() ? 1 : 0);
      if (!var1) {
         label88:
         if (var10000 != 0) {
            h var4 = this;
            if (!var1) {
               if (this.a.s() != a.d.i) {
                  break label88;
               }

               var4 = this;
            }

            if (!var1) {
               if (var4.R() != null) {
                  break label88;
               }

               var4 = this;
            }

            var10000 = (var4.C(Items.WIND_CHARGE) ? 1 : 0);
            if (var1) {
               return var10000;
            }

            if (var10000 != 0) {
               var10000 = (this.x(Items.WIND_CHARGE) ? 1 : 0);
               if (var1) {
                  return var10000;
               }

               if (var10000 != 0) {
                  var10000 = (v6.Q() ? 1 : 0);
                  if (var1) {
                     return var10000;
                  }

                  if ((var10000 == 0)) {
                     label94: {
                        Vec3 var2 = com.larpclient.x.m(this.i.getYRot(), this.i.getXRot());
                        com.larpclient.x.h var3 = com.larpclient.x.U(this.P(), this.i.getEyePosition(), this.N(), var2, this.F());
                        if (!var1) {
                           if (!this.K()) {
                              com.larpclient.x.h var7 = var3;
                              if (!var1) {
                                 if (var3 == null) {
                                    return false;
                                 }

                                 var7 = var3;
                              }

                              double var9;
                              var10000 = (var9 = var7.reliability() - 0.6) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
                              if (!var1) {
                                 if (var10000 < 0) {
                                    return false;
                                 }

                                 this.o = var3;
                                 var10000 = 1;
                              }

                              return (var10000 != 0);
                           }

                           var5 = this;
                           if (var1) {
                              break label94;
                           }

                           this.o = var3;
                        }

                        if (this.a.y(this.l) != ((Double)this.p.getValue()).intValue()) {
                           return false;
                        }

                        var5 = this;
                     }

                     boolean var6 = var5.t(this.W, this.u);
                     if (var1) {
                        return var6;
                     }

                     if (var6) {
                        return true;
                     }

                     return false;
                  }
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private void C() {
      boolean var1;
      com.larpclient.x.h var2;
      long var3;
      label34: {
         label38: {
            var2 = this.o;
            var1 = com.larpclient.loader.features.q5.e.d;
            var3 = this.a.y(this.l);
            if (!var1) {
               if (!this.O(Items.WIND_CHARGE)) {
                  this.cancel(a(2042, -29998));
                  return;
               }

               this.N = var2;
               this.b = this.l;
               if (var1) {
                  break label38;
               }

               this.a.v();
               this.A(var2);
               this.E = a(2045, 18694);
            }

            if (var2 != null) {
               break label34;
            }

            gw.C(a(1978, 4187), a(1948, -5371), new Object[]{var3});
         }

         if (!var1) {
            return;
         }
      }

      String var10000 = a(1978, 4187);
      String var10001 = a(1973, 22573);
      Object[] var10002 = new Object[]{var3, null, null, null, null, null, null, null};
      Object[] var10003 = var10002;
      byte var10004 = 1;
      String var10005 = u(this.i.getYRot());
      if (!var1) {
         var10002[1] = var10005;
         var10002[2] = u(this.i.getXRot());
         var10002[3] = var2.nominal().tick();
         var10002[4] = S(var2.nominal().point());
         var10002[5] = var2.score();
         var10002[6] = var2.samples();
         var10003 = var10002;
         var10004 = 7;
         var10005 = var2.nominal().burst() ? a(1958, 10833) : "";
      }

      var10003[var10004] = var10005;
      gw.C(var10000, var10001, var10002);
   }

   private void A(com.larpclient.x.h var1) {
      boolean var2 = com.larpclient.loader.features.q5.e.d;
      if (!var2 && this.f.size() >= 4) {
         this.f.remove(0);
      }

      int var5;
      label18: {
         com.larpclient.x.h var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               var5 = 60;
               break label18;
            }

            var10000 = var1;
         }

         var5 = var10000.nominal().tick();
      }

      int var3 = var5 + this.S() + 20;
      com.larpclient.loader.features.q5.h.n var4 = new com.larpclient.loader.features.q5.h.n(new HashSet<>(this.G), this.P, var1, this.c, this.l, this.l + var3);
      var4.G = this.z;
      this.f.add(var4);
      this.z = null;
      this.G.clear();
      this.c = null;
   }

   private void r() {
      long var10 = 0;
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      Iterator var2 = this.f.iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         com.larpclient.loader.features.q5.h.n var3 = (com.larpclient.loader.features.q5.h.n)var2.next();
         com.larpclient.loader.features.q5.h.n var6 = var3;
         if (!var1) {
            if (var3.G == null) {
               var3.G = this.c(var3.d);
            }

            var6 = var3;
         }

         ThrownEnderpearl var4 = var6.G;
         com.larpclient.loader.features.q5.h.n var7 = var3;
         if (!var1) {
            label93:
            if (var3.l < 0L) {
               Object var8 = var4;
               if (!var1) {
                  if (var4 == null) {
                     break label93;
                  }

                  var8 = var4;
               }

               label99: {
                  if (!var1) {
                     if (var8.isRemoved()) {
                        break label99;
                     }

                     var8 = this.U.level.getEntity(var4.getId());
                  }

                  if (var8 == var4) {
                     break label93;
                  }
               }

               var3.l = this.l;
            }

            var7 = var3;
         }

         label86:
         if (!var1) {
            if (var7.j == null) {
               var7 = var3;
               if (var1) {
                  break label86;
               }

               if (!var3.a) {
                  var7 = var3;
                  if (var1) {
                     break label86;
                  }

                  if (var3.l < 0L && var4 != null) {
                     var3.j = com.larpclient.x.t(new com.larpclient.x.a(var4.position(), var4.getDeltaMovement(), 1 + var4.tickCount), this.F()).j();
                     var3.a = true;
                  }
               }
            }

            var7 = var3;
         }

         label76: {
            long var9 = var7.l;
            if (!var1) {
               com.larpclient.loader.features.q5.h.n var10001;
               label73: {
                  if (var7.l >= 0L) {
                     var10 = this.l;
                     var10001 = var3;
                     if (var1) {
                        break label73;
                     }

                     if (this.l > var3.l) {
                        this.L(var3);
                        var2.remove();
                        if (!var1) {
                           break label76;
                        }
                     }
                  }

                  var10 = this.l;
                  var10001 = var3;
               }

               var9 = var10 - var10001.V;
            }

            if (var9 >= 0L) {
               label62: {
                  String var5 = var4 == null ? a(1952, 22735) : a(1969, -1803);
                  gw.C(a(1978, 4187), a(1980, 18776), new Object[]{var5, this.l - var3.P});
                  h var11 = this;
                  if (!var1) {
                     if (this.a.o()) {
                        break label62;
                     }

                     var11 = this;
                  }

                  var11.E = var5;
               }

               var2.remove();
            }
         }

         if (var1) {
            break;
         }
      }
   }

   private ThrownEnderpearl c(Set<Integer> var1) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      Iterator var3 = this.U.level.entitiesForRendering().iterator();
      boolean var2 = var10000;

      while (var3.hasNext()) {
         label47: {
            Entity var4 = (Entity)var3.next();
            Entity var6 = var4;
            if (!var2) {
               if (!(var4 instanceof ThrownEnderpearl)) {
                  break label47;
               }

               var6 = var4;
            }

            ThrownEnderpearl var5 = (ThrownEnderpearl)var6;
            var10000 = (boolean)var5;
            if (!var2) {
               if (var5.isRemoved()) {
                  break label47;
               }

               var10000 = (boolean)var5.getOwner();
            }

            label29:
            if (var10000 == this.i) {
               var10000 = var1.contains(var5.getId());
               if (!var2) {
                  if (var10000) {
                     break label29;
                  }

                  var10000 = this.f.stream().noneMatch(var1x -> var1x.G == var5);
               }

               if (var10000) {
                  return var5;
               }
            }
         }

         if (var2) {
            break;
         }
      }

      return null;
   }

   private void L(com.larpclient.loader.features.q5.h.n var1) {
      double var12 = 0;
      java.lang.String var16 = null;
      int var15 = 0;
      boolean var2;
      Vec3 var3;
      Vec3 var10;
      label113: {
         boolean var10000 = com.larpclient.loader.features.q5.e.d;
         var3 = this.i.position();
         var2 = var10000;
         com.larpclient.loader.features.q5.h.n var9 = var1;
         if (!var2) {
            if (var1.Y == null) {
               var10 = null;
               break label113;
            }

            var9 = var1;
         }

         var10 = var9.Y.nominal().point();
      }

      Vec3 var4;
      label107: {
         var4 = var10;
         var10 = var4;
         if (!var2) {
            if (var4 == null) {
               var12 = Double.NaN;
               break label107;
            }

            var10 = var3;
         }

         var12 = var10.distanceTo(var4);
      }

      double var5 = var12;
      double var21;
      int var13 = (var21 = var3.distanceTo(var1.m) - 1.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
      if (!var2) {
         var13 = var13 > 0 ? 1 : 0;
      }

      String var8;
      label116: {
         int var7;
         label99: {
            label117: {
               var7 = var13;
               var10 = var1.j;
               if (!var2) {
                  if (var1.j == null) {
                     break label117;
                  }

                  var10 = var3;
               }

               double var22;
               var15 = (var22 = var10.distanceTo(var1.j) - 1.0) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
               if (var2) {
                  break label99;
               }

               if (var15 <= 0) {
                  var8 = a(1924, -12910);
                  if (!var2) {
                     break label116;
                  }
               }
            }

            var15 = var7;
         }

         label86:
         if (!var2) {
            label84:
            if (var15 != 0) {
               if (var4 != null) {
                  double var23;
                  var15 = (var23 = var5 - 3.0) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
                  if (var2) {
                     break label86;
                  }

                  if (var15 > 0) {
                     break label84;
                  }
               }

               var8 = String.format(((java.util.Locale)null).ROOT, a(1929, -19222), var3.distanceTo(var1.m), var3.y - var1.m.y);
               if (!var2) {
                  break label116;
               }
            }

            var15 = var7;
         }

         if (var15 != 0) {
            var8 = String.format(((java.util.Locale)null).ROOT, a(1935, 32561), var3.distanceTo(var1.m), var3.y - var1.m.y, var5);
            if (!var2) {
               break label116;
            }
         }

         var8 = a(2040, -15796);
      }

      String var18;
      String var10001;
      Object[] var10002;
      Object[] var10003;
      byte var10004;
      label69: {
         var16 = a(1978, 4187);
         var10001 = a(1971, 6345);
         var10002 = new Object[]{var8, null, null, null, null};
         var10003 = var10002;
         var10004 = 1;
         Vec3 var10005 = var3;
         if (!var2) {
            var10002[1] = S(var3);
            var10003 = var10002;
            var10004 = 2;
            if (var4 == null) {
               var18 = a(1961, 22649);
               break label69;
            }

            var10005 = var4;
         }

         var18 = S(var10005);
      }

      label63: {
         var10003[var10004] = var18;
         double var19 = var5;
         if (!var2) {
            if (Double.isNaN(var5)) {
               var18 = "?";
               break label63;
            }

            var19 = var5;
         }

         var18 = u(var19);
      }

      var10002[3] = var18;
      var10002[4] = this.l - var1.P;
      gw.C(var16, var10001, var10002);
      h var17 = this;
      if (!var2) {
         if (this.a.o()) {
            return;
         }

         var17 = this;
      }

      var17.E = var8;
   }

   private List<com.larpclient.x.n> P() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (this.j == this.l) {
            if (var1) {
               return this.M;
            }

            if (this.M != null) {
               return this.M;
            }
         }

         this.M = this.d(this.w, this.A, this.O, (int)Math.max(1L, this.a.y(this.l)));
         var10000 = this;
      }

      var10000.j = this.l;
      return this.M;
   }

   private void o() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (this.z != null) {
            return;
         }

         var10000 = this;
      }

      ThrownEnderpearl var4;
      label50: {
         for (Entity var3 : var10000.U.level.entitiesForRendering()) {
            label55: {
               Entity var5 = var3;
               if (!var1) {
                  if (!(var3 instanceof ThrownEnderpearl)) {
                     break label55;
                  }

                  var5 = var3;
               }

               var4 = (ThrownEnderpearl)var5;
               var10000 = var4;
               if (!var1) {
                  if (var4.isRemoved()) {
                     break label55;
                  }

                  var10000 = var4.getOwner();
               }

               if (var10000 == this.i) {
                  var10000 = this;
                  if (var1) {
                     break label50;
                  }

                  if (!this.G.contains(var4.getId())) {
                     var10000 = this;
                     break label50;
                  }
               }
            }

            if (var1) {
               break;
            }
         }

         return;
      }

      var10000.z = var4;
      gw.a(a(1978, 4187), a(1972, -11160), new Object[]{this.a.y(this.l), var4.tickCount});
   }

   private String R() {
      boolean var3 = false;
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      if (q7.n()) {
         h var10000 = this;
         if (!var1) {
            if (this.U.gui.screen() != null) {
               return a(2044, -26771);
            }

            var10000 = this;
         }

         if (!var10000.U.isWindowActive()) {
            return a(1928, -28166);
         }

         label63: {
            label64: {
               label65: {
                  com.larpclient.qe.i var2 = qe.E$qei();
                  if (!var1) {
                     if (var2 == com.larpclient.qe.i.L) {
                        break label65;
                     }

                     var2 = com.larpclient.qe.i.L;
                  }

                  var3 = qe.R(var2);
                  if (var1) {
                     break label64;
                  }

                  if (!var3) {
                     return a(1967, -18051);
                  }
               }

               var10000 = this;
               if (var1) {
                  break label63;
               }

               var3 = this.i.isPassenger();
            }

            if (var3) {
               return a(2041, -921);
            }

            var10000 = this;
         }

         LocalPlayer var5 = var10000.i;
         if (!var1) {
            if (var10000.i.isEyeInFluid(FluidTags.WATER)) {
               return a(1943, -31314);
            }

            var5 = this.i;
         }

         return !var5.isInLava() ? null : a(1943, -31314);
      } else {
         return a(2044, -26771);
      }
   }

   private String c$String() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      int var10000 = (this.i.isUsingItem() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            return a(2047, -8327);
         }

         var10000 = (v6.Q() ? 1 : 0);
      }

      if (!var1) {
         if (var10000 != 0) {
            return a(1950, 1199);
         }

         var10000 = rj.g(Items.ENDER_PEARL, true);
      }

      if (!var1) {
         if (var10000 == -1) {
            return a(1933, 20815);
         }

         var10000 = rj.g(Items.WIND_CHARGE, true);
      }

      if (!var1) {
         if (var10000 == -1) {
            return a(1954, 13811);
         }

         if (var1) {
            return this.i.getHealth() + this.i.getAbsorptionAmount() <= 5.0 ? a(1946, -15469) : null;
         }

         var10000 = (this.i.getAbilities().invulnerable ? 1 : 0);
      }

      if (var10000 != 0) {
         return null;
      } else {
         return this.i.getHealth() + this.i.getAbsorptionAmount() <= 5.0 ? a(1946, -15469) : null;
      }
   }

   private boolean C(Item var1) {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var3 = rj.g(var1, true);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 == -1) {
            return false;
         }

         var10000 = var3;
      }

      ItemStack var4 = var10000 == -2 ? this.i.getOffhandItem() : this.i.getInventory().getItem(var3);
      boolean var6 = var4.isItemEnabled(this.C.enabledFeatures());
      if (!var2) {
         if (!var6) {
            return false;
         }

         var6 = this.i.getCooldowns().isOnCooldown(var4);
      }

      return var2 ? var6 : !var6;
   }

   private boolean x(Item var1) {
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var3 = rj.g(var1, true);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 != -2) {
            if (var2) {
               return (var3 != 0);
            }

            if (var3 != this.i.getInventory().getSelectedSlot()) {
               var10000 = var3;
               if (!var2) {
                  if (var3 < 0) {
                     return false;
                  }

                  var10000 = (m3.W(this.g) ? 1 : 0);
               }

               if (var2) {
                  return (var10000 != 0);
               }

               if (var10000 == 0) {
                  return false;
               }
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private boolean O(Item var1) {
      try {
         return this.P(var1);
      } finally {
         this.V();
      }
   }

   private boolean P(Item var1) {
      h var8 = null;
      int var10000 = (com.larpclient.loader.features.q5.e.d ? 1 : 0);
      int var3 = rj.g(var1, true);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 == -1) {
            return false;
         }

         var10000 = var3;
      }

      InteractionHand var4;
      var4 = var10000 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
      var10000 = var3;
      label43:
      if (!var2) {
         label41: {
            if (var3 >= 0) {
               var10000 = var3;
               if (var2) {
                  break label43;
               }

               if (var3 != this.i.getInventory().getSelectedSlot()) {
                  var8 = this;
                  if (var2) {
                     break label41;
                  }

                  if (!this.r.h(this.i, var3)) {
                     return false;
                  }
               }
            }

            var8 = this;
         }

         var10000 = (var8.U.gameMode.useItem(this.i, var4).consumesAction() ? 1 : 0);
      }

      int var5 = var10000;
      var10000 = var5;
      if (!var2) {
         if (var5 != 0) {
            ek.m(this.i, var4);
            ((CombatMinecraftAccessor)this.U).larpUseDelay(4);
         }

         var10000 = var5;
      }

      return (var10000 != 0);
   }

   private void V() {
      int var3 = 0;
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (!this.r.k()) {
            return;
         }

         var10000 = this;
      }

      label43: {
         if (!var1) {
            if (var10000.i == null) {
               var3 = -1;
               break label43;
            }

            var10000 = this;
         }

         var3 = var10000.i.getInventory().getSelectedSlot();
      }

      int var2 = var3;
      this.r.g(this.U, (Boolean)this.T.getValue());
      var10000 = this;
      if (!var1) {
         if (this.i == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.i != this.U.player) {
            return;
         }

         var10000 = this;
      }

      if (var10000.U.gameMode != null && var2 != this.i.getInventory().getSelectedSlot()) {
         ((LungeGameModeAccessor)this.U.gameMode).larpSyncCarriedItem();
      }
   }

   private float[] u$F() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      byte var10000 = (byte)(qe.s() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            return qe.Q(qe.H(), qe.x(), this.U.options.getCameraType().isMirrored());
         }

         var10000 = 2;
      }

      float[] var2 = new float[var10000];
      var2[0] = this.i.getYRot();
      var2[1] = this.i.getXRot();
      return var2;
   }

   private void k(float var1, float var2) {
      qe.k(com.larpclient.qe.i.L);
      if (qe.E() == com.larpclient.qe.i.L) {
         float[] var3 = this.H.Y(this.i.getYRot(), this.i.getXRot(), var1, var2, (Double)this.y.getValue(), (Boolean)this.R.getValue());
         h_.S(this.g, com.larpclient.h_.d.j, var3[0], var3[1], 1.0);
      }
   }

   private boolean t(float var1, float var2) {
      return this.a(var1, var2, gf.D((Boolean)this.R.getValue(), 0.05F, com.larpclient.module.j.A()));
   }

   private boolean a(float var1, float var2, float var3) {
      boolean var4 = com.larpclient.loader.features.q5.e.d;
      float var10000 = this.i.getYRot();
      if (!var4) {
         if (!(Math.abs(Mth.wrapDegrees(var10000 - var1)) <= var3)) {
            return false;
         }

         var10000 = Math.abs(this.i.getXRot() - var2);
      }

      float var6;
      int var5 = (var6 = var10000 - var3) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      return (boolean)(var4 ? (var5 != 0) : var5 <= 0);
   }

   private Vec3 N() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (this.i.onGround()) {
            return new Vec3(this.Y.x, 0.0, this.Y.z);
         }

         var10000 = this;
      }

      return var10000.Y;
   }

   private int S() {
      ClientPacketListener var1 = this.U.getConnection();
      PlayerInfo var2 = var1 != null && this.i != null ? var1.getPlayerInfo(this.i.getUUID()) : null;
      return var2 == null ? 0 : Math.max(0, Math.round(var2.getLatency() / 50.0F));
   }

   private com.larpclient.x.e F() {
      return new g8(this.C, this.i);
   }

   private boolean C$Z() {
      return this.k.b(a(1942, 17928));
   }

   private boolean K() {
      return this.J.b(a(1956, 6248));
   }

   private boolean X$Z() {
      return this.J.b(a(1957, -26356));
   }

   private static String u(double var0) {
      return String.format(Locale.ROOT, a(1927, -1667), var0);
   }

   private static String S(Vec3 var0) {
      return String.format(Locale.ROOT, a(1925, 27973), var0.x, var0.y, var0.z);
   }

   private void a(String var1) {
      this.E = var1;
      gw.C(a(1978, 4187), a(1968, -7709), new Object[]{var1});
   }

   public void cancel(String var1) {
      boolean var10000 = com.larpclient.loader.features.q5.e.d;
      boolean var3 = this.a.o();
      boolean var2 = var10000;
      q7.y(this.g);
      this.V();
      if (!var2) {
         this.L();
         if (!var3) {
            return;
         }

         this.E = var1;
      }

      gw.C(a(1978, 4187), a(1945, 16632), new Object[]{var1});
   }

   private void L() {
      this.a.K();
      qe.T(com.larpclient.qe.i.L, this.H, (Double)this.F.getValue(), (Boolean)this.R.getValue());
      this.G.clear();
      this.z = null;
      this.N = this.o = null;
      this.M = null;
      this.j = -1L;
      this.c = null;
   }

   public void enable() {
      this.K = true;
      this.i = null;
      this.C = null;
      this.d = null;
      this.f.clear();
      this.b = Long.MIN_VALUE;
      this.L();
      this.E = this.s.getValue() < 0 ? a(1962, 22278) : a(2046, -9314);
      gw.C(
         a(1978, 4187),
         a(1949, 3209),
         new Object[]{
            this.k.getValue(),
            this.J.getValue(),
            ((Double)this.p.getValue()).intValue(),
            ((Double)this.y.getValue()).intValue(),
            ((Double)this.F.getValue()).intValue(),
            this.R.getValue()
         }
      );
   }

   public void disable() {
      boolean var1 = com.larpclient.loader.features.q5.e.d;
      h var10000 = this;
      if (!var1) {
         if (!this.K) {
            return;
         }

         this.K = false;
         this.cancel(a(1944, 20911));
         this.f.clear();
         this.i = null;
         var10000 = this;
      }

      var10000.C = null;
      gw.C(a(1966, 25500), a(1923, 19043), new Object[0]);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class n { public n(Object... args) {} 
    public static net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl G = null;

    public static long l = 0;

    public static long V = 0;

    public static net.minecraft.world.phys.Vec3 Y = null;

    public static int m = 0;

    public static net.minecraft.world.phys.Vec3 j = null;
}
}
