package com.larpclient.loader.features.q2;

import com.larpclient.g3;
import com.larpclient.gk;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.loader.ul;
import com.larpclient.loader.ul.a;
import com.larpclient.mixin.CombatLocalPlayerAccessor;
import com.larpclient.module.b;
import com.larpclient.module.d;
import com.larpclient.module.e;
import com.larpclient.module.j;
import com.larpclient.module.on;
import com.larpclient.module.r;
import com.larpclient.module.s;
import com.larpclient.module.v;
import com.larpclient.module.v6;
import com.larpclient.module.vy;
import com.mojang.blaze3d.platform.InputConstants.Type;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public final class b1 implements ul {
   private final bb U = new bb();
   private bg L;
   private final ba B = new ba();
   private final bn l = new bn();
   private final com.larpclient.module.u G = com.larpclient.module.u.h();
   private final w A = new w();
   private LivingEntity m;
   private double c = Double.NaN;
   private String v = "No lock";
   private final s K = new s();
   private final on h = new on();
   private final r r = new r();
   private final v q = new v();
   private b J;
   private LivingEntity y;
   private LivingEntity p;
   private float n;
   private float b;
   private long e;
   private int N = Integer.MIN_VALUE;
   private double M = 1.0;
   private boolean O;
   private int o;
   private boolean X;
   private String T = "Idle";
   private static  String[] a;
   private static  String[] d;

   private bg I(v6 var1) {
      int var2 = f.p;
      b1 var10000 = this;
      if (var2 == 0) {
         if (this.L == null) {
            this.L = new bg(var1);
         }

         var10000 = this;
      }

      return var10000.L;
   }

   public void enable(v6 var1) {
      this.I(var1).X();
      this.U.O();
      this.B.h();
      i.y();
      this.y = this.p = null;
      v6.f = false;
      this.n = this.b = 0.0F;
      this.e = 0L;
      this.N = Integer.MIN_VALUE;
      this.M = 1.0;
      this.h();
      this.v();
      this.A.I();
      this.T = "Idle";
   }

   public void disable(v6 var1) {
      b1 var3;
      label23: {
         this.y = this.p = null;
         v6.f = false;
         int var10000 = f.p;
         this.n = this.b = 0.0F;
         this.e = 0L;
         this.N = Integer.MIN_VALUE;
         int var2 = var10000;
         this.M = 1.0;
         if (var2 == 0) {
            this.h();
            l();
            if (this.J != null) {
               this.J.reset();
            }

            var3 = this;
            if (var2 != 0) {
               break label23;
            }

            this.J = null;
         }

         if (this.L != null) {
            this.L.P(Minecraft.getInstance().player);
            this.L.J(Minecraft.getInstance());
            this.L.X();
         }

         this.U.O();
         this.B.h();
         i.y();
         this.v();
         this.A.I();
         var3 = this;
      }

      var3.T = "Idle";
   }

   public void close() {
      this.disable(null);
   }

   public void returnShieldSlot() {
      int var1 = f.p;
      b1 var10000 = this;
      if (var1 == 0) {
         if (this.L == null) {
            return;
         }

         var10000 = this;
      }

      var10000.L.M(Minecraft.getInstance());
   }

   public LivingEntity target() {
      return this.y;
   }

   public String status() {
      return this.T;
   }

   public boolean resetting(LocalPlayer var1) {
      int var2 = f.p;
      b1 var10000 = this;
      if (var2 == 0) {
         if (this.L == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var3 = var10000.L.D(var1);
      return var2 != 0 ? var3 : var3;
   }

   public boolean blocksUse() {
      int var1 = f.p;
      boolean var10000 = this.O;
      if (var1 == 0) {
         if (!this.O) {
            if (var1 != 0) {
               return (this.o != 0);
            }

            if (this.o <= 0) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public double indicatorReach(LivingEntity var1) {
      int var2 = f.p;
      LivingEntity var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            return Double.NaN;
         }

         var10000 = var1;
      }

      return var10000 == this.m ? this.c : Double.NaN;
   }

   public String zone(LivingEntity var1) {
      return var1 != this.m ? "No lock" : this.v;
   }

   public void tick(v6 var1, a var2, String var3) {

      java.util.Locale var76 = null;
      long var84 = 0;
      Boolean var71 = null;
      String var75 = null;
      b1 var78 = null;
      b1 var93 = null;
      int var94 = 0;
      byte var95 = 0;
      e var97 = null;
      int var10000 = f.p;
      Minecraft var5 = Minecraft.getInstance();
      int var4 = var10000;
      LocalPlayer var6 = var5.player;
      bg var7 = this.I(var1);
      if (var4 == 0) {
         if (this.o > 0) {
            this.o--;
         }

         var7.T();
      }

      byte var8;
      boolean var9;
      int var10;
      label621: {
         label627: {
            var8 = (byte)(var2.auraMode().b("Blatant") ? 1 : 0);
            var9 = var2.version().b("1.8");
            var10 = var3 != null ? 1 : 0;
            var10000 = var10;
            if (var4 == 0) {
               if (var10 != 0) {
                  break label627;
               }

               var10000 = (((var7.O(var6, var9, (Boolean)var2.tpsSync().getValue(), (Boolean)var2.randomizeTiming().getValue(), (var8 != 0)) ? 1 : 0) != 0) ? 1 : 0);
            }

            if (var4 != 0) {
               break label621;
            }

            if (var10000 != 0) {
               var10000 = 1;
               break label621;
            }
         }

         var10000 = 0;
      }

      int var11;
      float var12;
      var11 = var10000;
      var12 = var7.y(var6, var9, (Boolean)var2.tpsSync().getValue(), (Boolean)var2.randomizeTiming().getValue(), (var8 != 0));
      var71 = (Boolean)var2.throughWalls().getValue();
      label610:
      if (var4 == 0) {
         if (!var71) {
            var71 = (Boolean)var2.wallBypass().getValue();
            if (var4 != 0) {
               break label610;
            }

            if (!var71) {
               var71 = false;
               break label610;
            }
         }

         var71 = true;
      }

      boolean var13 = var71;
      double var14 = Math.max((Double)var2.attackRange().getValue() + (Double)var2.aimRange().getValue(), vy.B());
      bb.x var16 = new bb.x(
         var14,
         (Boolean)var2.players().getValue(),
         (Boolean)var2.mobs().getValue(),
         (Boolean)var2.animals().getValue(),
         (Boolean)var2.invisibles().getValue(),
         (Boolean)var2.naked().getValue(),
         (Boolean)var2.focusTarget().getValue(),
         var13,
         (String)var2.sortMode().getValue(),
         (Double)var2.fov().getValue()
      );
      this.y = this.U.Z(var16, var3x -> this.meleeReach(var1, var2, var3x));
      e var17 = new e(var6.getYRot(), var6.getXRot());
      b1 var72 = this;
      if (var4 == 0) {
         if (this.y != this.p) {
            b1 var73 = this;
            if (var4 == 0) {
               if (this.J != null) {
                  this.J.targetChanged(this.y);
               }

               i.y();
               this.A.D();
               var73 = this;
            }

            label598: {
               bb var74 = var73.U;
               if (var4 == 0) {
                  if (var73.U.v().isEmpty()) {
                     var75 = "";
                     break label598;
                  }

                  var74 = this.U;
               }

               var75 = "; " + var74.v();
            }

            label592: {
               String var18 = var75;
               if (var4 == 0) {
                  if (this.y != null) {
                     String var105;
                     String var10001;
                     Object[] var10002;
                     label587: {
                        this.e = System.currentTimeMillis();
                        var7.p();
                        var76 = Locale.ROOT;
                        var10001 = "Target %s: entity=%d (%s) distance=%.2f reach=%.2f%s";
                        var10002 = new Object[6];
                        b1 var10005 = this;
                        if (var4 == 0) {
                           if (this.p == null) {
                              var105 = "acquired";
                              break label587;
                           }

                           var10005 = this;
                        }

                        var105 = "switched from " + var10005.p.getId();
                     }

                     var10002[0] = var105;
                     var10002[1] = this.y.getId();
                     var10002[2] = this.y.getType().getDescriptionId();
                     var10002[3] = com.larpclient.module.d.J(var6, this.y.getBoundingBox());
                     var10002[4] = this.meleeReach(var1, var2, this.y);
                     var10002[5] = var18;
                     Y(String.format(var76, var10001, var10002));
                     if (var4 == 0) {
                        break label592;
                     }
                  }

                  l();
               }

               Y("Target lost" + var18);
            }

            this.p = this.y;
         }

         var72 = this;
      }

      if (var4 == 0) {
         if (var72.y == null) {
            this.h();
            v6.f = false;
            var7.P(var6);
            this.e = 0L;
            l();
            this.v();
            this.T = "No target";
            return;
         }

         var72 = this;
      }

      label573: {
         b var56;
         label630: {
            var56 = var72.O(var2);
            b var77 = var56;
            if (var4 == 0) {
               if (var56 == this.J) {
                  break label573;
               }

               var78 = this;
               if (var4 != 0) {
                  break label630;
               }

               var77 = this.J;
            }

            if (var77 != null) {
               this.J.reset();
            }

            var78 = this;
         }

         var78.J = var56;
      }

      AABB var19 = this.y.getBoundingBox();
      double var20 = this.meleeReach(var1, var2, this.y);
      double var22 = com.larpclient.module.d.J(var6, var19);
      double var106;
      var10000 = (var106 = var22 - var20) == 0.0 ? 0 : (var106 < 0.0 ? -1 : 1);
      if (var4 == 0) {
         var10000 = var10000 <= 0 ? 1 : 0;
      }

      int var24;
      label562: {
         var24 = var10000;
         b1 var80 = this;
         if (var4 == 0) {
            this.m = this.y;
            this.c = var20;
            if (!w.f()) {
               break label562;
            }

            var80 = this;
         }

         Z(var80.A.X(var20, var1.O(), System.currentTimeMillis()));
      }

      float var25 = 1.25F;
      var10000 = var24;
      if (var4 == 0) {
         if (var24 != 0) {
            e var26 = j.D(i.w(var19));
            float var82 = var25;
            float var103 = this.J.ticksToReach(var17, var26);
            if (var4 == 0) {
               var25 = Math.max(var25, var103 + 0.35F);
               var82 = var25;
               var103 = var8 != 0 ? 1.0F : 4.5F;
            }

            var25 = Math.max(var82, var103);
         }

         var10000 = var10;
      }

      label555: {
         label554: {
            label632: {
               if (var4 == 0) {
                  if (var10000 != 0) {
                     break label632;
                  }

                  var10000 = var24;
               }

               if (var4 == 0) {
                  if (var10000 == 0) {
                     break label632;
                  }

                  var10000 = var11;
               }

               if (var4 != 0) {
                  break label555;
               }

               if (var10000 != 0) {
                  break label554;
               }

               float var107;
               var10000 = (var107 = var12 - var25) == 0.0F ? 0 : (var107 < 0.0F ? -1 : 1);
               if (var4 != 0) {
                  break label555;
               }

               if (var10000 <= 0) {
                  break label554;
               }
            }

            var10000 = 0;
            break label555;
         }

         var10000 = 1;
      }

      int var58;
      label534: {
         label633: {
            long var104;
            label532: {
               label634: {
                  var58 = var10000;
                  var10000 = var24;
                  if (var4 == 0) {
                     if (var24 == 0) {
                        break label633;
                     }

                     var84 = this.e;
                     if (var4 != 0) {
                        break label634;
                     }

                     long var108;
                     var10000 = (var108 = this.e - 0L) == 0L ? 0 : (var108 < 0L ? -1 : 1);
                  }

                  if (var10000 <= 0) {
                     break label633;
                  }

                  var84 = System.currentTimeMillis();
                  var104 = this.e;
                  if (var4 != 0) {
                     break label532;
                  }

                  var84 -= this.e;
               }

               var104 = var8 != 0 ? 150L : 500L;
            }

            long var109;
            var10000 = (var109 = var84 - var104) == 0L ? 0 : (var109 < 0L ? -1 : 1);
            if (var4 != 0) {
               break label534;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label534;
            }
         }

         var10000 = 0;
      }

      label513: {
         label512: {
            label636: {
               int var27 = var10000;
               var10000 = var24;
               if (var4 == 0) {
                  if (var24 == 0) {
                     break label636;
                  }

                  var10000 = var8;
               }

               if (var4 != 0) {
                  break label513;
               }

               if (var10000 != 0) {
                  break label512;
               }

               var10000 = var58;
               if (var4 != 0) {
                  break label513;
               }

               if (var58 != 0) {
                  break label512;
               }

               var10000 = var27;
               if (var4 != 0) {
                  break label513;
               }

               if (var27 != 0) {
                  break label512;
               }
            }

            var10000 = 0;
            break label513;
         }

         var10000 = 1;
      }

      int var28 = var10000;
      Vec3 var29 = this.w(var2, this.y, (var28 != 0));
      Vec3 var30 = vy.W(this.y);
      Vec3 var87 = var30;
      if (var4 == 0) {
         if (var30 != null) {
            var29 = var30;
         }

         var87 = var29;
      }

      e var31;
      label491: {
         label490: {
            label637: {
               var31 = j.D(var87);
               var10000 = var24;
               if (var4 == 0) {
                  if (var24 == 0) {
                     break label637;
                  }

                  var10000 = var8;
               }

               if (var4 != 0) {
                  break label491;
               }

               if (var10000 != 0) {
                  break label490;
               }

               var10000 = var58;
               if (var4 != 0) {
                  break label491;
               }

               if (var58 != 0) {
                  break label490;
               }
            }

            var10000 = 0;
            break label491;
         }

         var10000 = 1;
      }

      label474: {
         label473: {
            label638: {
               var28 = var10000;
               var10000 = var28;
               if (var4 == 0) {
                  if (var28 == 0) {
                     break label638;
                  }

                  var10000 = var11;
               }

               if (var4 != 0) {
                  break label474;
               }

               if (var10000 != 0) {
                  break label473;
               }

               float var110;
               var10000 = (var110 = var12 - (var8 != 0 ? 0.5F : 1.15F)) == 0.0F ? 0 : (var110 < 0.0F ? -1 : 1);
               if (var4 != 0) {
                  break label474;
               }

               if (var10000 <= 0) {
                  break label473;
               }
            }

            var10000 = 0;
            break label474;
         }

         var10000 = 1;
      }

      byte var33;
      int var34;
      label639: {
         int var32 = var10000;
         var33 = (byte)((byte)(this.Z(var2, (var32 != 0)) ? 1 : 0) ? 1 : 0);
         var34 = this.J == this.q ? 1 : 0;
         long var111;
         var10000 = (var111 = this.e - 0L) == 0L ? 0 : (var111 < 0L ? -1 : 1);
         if (var4 == 0) {
            if (var10000 <= 0) {
               break label639;
            }

            var10000 = var28;
         }

         if (var4 == 0) {
            if (var10000 != 0) {
               break label639;
            }

            var10000 = var34;
         }

         if (var10000 == 0) {
            long var35 = System.currentTimeMillis() - this.e;
            long var37 = var8 != 0 ? 0L : 120L;
            float var39 = Mth.clamp((float)var35 / (float)var37, 0.0F, 1.0F);
            if (var39 < 1.0F) {
               var31 = new e(var17.N + j.b(var17.N, var31.N) * var39, var17.X + (var31.X - var17.X) * var39);
            }
         }
      }

      e var60 = j(var6);
      boolean var36 = com.larpclient.module.d.X(
         var6, var19.inflate(this.y.getPickRadius()), var60.N, var60.X, (Double)var2.attackRange().getValue() + 1.0, var13
      );
      var10000 = var28;
      if (var4 == 0) {
         var10000 = var28 == 0 && var30 == null ? 0 : 1;
      }

      e var38;
      int var61 = var10000;
      var38 = this.J.rotate(var17, var31, this.y, (var61 != 0), var36);
      var10000 = var8;
      label438:
      if (var4 == 0) {
         if (var8 != 0) {
            var10000 = var34;
            if (var4 != 0) {
               break label438;
            }

            if (var34 == 0) {
               this.n += 0.015F;
               double var62 = this.l.A(this.n, 0.0, 0.0);
               double var41 = this.l.A(0.0, this.n, 0.0);
               float var43 = var61 != 0 ? 0.15F : 1.0F;
               var38.N += (float)(var62 * 0.12F * var43);
               var38.X = Mth.clamp(var38.X + (float)(var41 * 0.08F * var43), -90.0F, 90.0F);
            }
         }

         var10000 = (Boolean)var2.deliberateMiss().getValue();
      }

      label431: {
         label430: {
            label640: {
               if (var4 == 0) {
                  if (var10000 == 0) {
                     break label640;
                  }

                  this.B.W(((Double)var2.missThreshold().getValue()).intValue());
                  var93 = this;
                  if (var4 != 0) {
                     break label431;
                  }

                  this.B.C();
                  var10000 = (this.B.y() ? 1 : 0);
               }

               if (var10000 == 0) {
                  break label430;
               }

               var38 = this.B.k(var38);
               if (var4 == 0) {
                  break label430;
               }
            }

            this.B.h();
         }

         var93 = this;
      }

      label416: {
         label415: {
            if (var4 == 0) {
               if (var93.J != this.q) {
                  break label415;
               }

               var93 = this;
            }

            var38 = var93.q.i(var17, var38);
            if (var4 == 0) {
               break label416;
            }
         }

         var38 = j.D(var17, var38);
      }

      label407: {
         label642: {
            Z(var1, var38);
            var94 = (((h_.P(com.larpclient.h_.d.X) ? 1 : 0) != 0) ? 1 : 0);
            if (var4 == 0) {
               if (var94 == 0) {
                  break label642;
               }

               var94 = (((q7.i() ? 1 : 0) != 0) ? 1 : 0);
            }

            if (var4 != 0) {
               break label407;
            }

            if (var94 == 0) {
               var94 = 1;
               break label407;
            }
         }

         var94 = 0;
      }

      AABB var40;
      int var63;
      label396: {
         label643: {
            var63 = var94;
            var40 = var19.inflate(this.y.getPickRadius());
            var95 = var63;
            if (var4 == 0) {
               if (var63 == 0) {
                  break label643;
               }

               var95 = (byte)((byte)(com.larpclient.module.d.X(var6, var40, var38.N, var38.X, var20, var13) ? 1 : 0) ? 1 : 0);
            }

            if (var4 != 0) {
               break label396;
            }

            if (var95 != 0) {
               var95 = 1;
               break label396;
            }
         }

         var95 = 0;
      }

      label385: {
         label644: {
            byte var64 = var95;
            byte var96 = var64;
            if (var4 == 0) {
               if (var64 != 0) {
                  break label644;
               }

               var96 = var8;
            }

            label382: {
               if (var4 == 0) {
                  if (var96 == 0) {
                     break label382;
                  }

                  var96 = var63;
               }

               if (var96 != 0) {
                  break label644;
               }
            }

            var97 = var60;
            break label385;
         }

         var97 = var38;
      }

      e var42;
      String var44;
      bg.j var45;
      Object var65;
      label370: {
         label664: {
            var42 = var97;
            var65 = this.y;
            var45 = null;
            var10000 = var10;
            if (var4 == 0) {
               if (var10 != 0) {
                  var7.P(var6);
                  var44 = "Paused: " + var3;
                  if (var4 == 0) {
                     break label664;
                  }
               }

               var10000 = var33;
            }

            if (var4 == 0) {
               if (var10000 != 0) {
                  var44 = "Lowering shield";
                  if (var4 == 0) {
                     break label664;
                  }
               }

               var10000 = (Boolean)var2.deliberateMiss().getValue();
            }

            label356: {
               if (var4 == 0) {
                  if (var10000 == 0) {
                     break label356;
                  }

                  var10000 = (this.B.y() ? 1 : 0);
               }

               if (var10000 != 0) {
                  var44 = "Deliberate miss";
                  if (var4 == 0) {
                     break label664;
                  }
               }
            }

            AABB var46;
            double var47;
            boolean var49;
            label347: {
               var46 = var19;
               var47 = var20;
               var49 = true;
               if ((Boolean)var2.entityRaycast().getValue()) {
                  var10000 = (int)var6;
                  if (var4 != 0) {
                     break label347;
                  }

                  EntityHitResult var50 = com.larpclient.module.d.B(var6, var42.N, var42.X, var20, var13);
                  var49 = false;
                  label344:
                  if (var50 != null) {
                     Entity var52 = var50.getEntity();
                     Entity var100 = var52;
                     if (var4 == 0) {
                        if (!(var52 instanceof LivingEntity)) {
                           break label344;
                        }

                        var100 = var52;
                     }

                     var10000 = (int)((LivingEntity)var100);
                     if (var4 != 0) {
                        break label347;
                     }

                     Object var51 = var10000;
                     if (this.U.Y((LivingEntity)var51, var16)) {
                        double var69 = this.meleeReach(var1, var2, (LivingEntity)var51);
                        var10000 = (int)var51;
                        if (var4 != 0) {
                           break label347;
                        }

                        AABB var54 = var51.getBoundingBox();
                        if (com.larpclient.module.d.J(var6, var54) <= var69) {
                           var65 = var51;
                           var46 = var54;
                           var47 = var69;
                           var49 = true;
                        }
                     }
                  }
               }

               var10000 = (int)var65;
            }

            Object var67 = var10000;
            Runnable var68 = var2.wallBypass().getValue() ? () -> V(var67) : null;
            var45 = var7.c(
               var6,
               new bg.t(
                  (LivingEntity)var65,
                  var46,
                  var42.N,
                  var42.X,
                  var47,
                  var13,
                  c$bgc(var2),
                  j(var2),
                  (Boolean)var2.shieldBreaker().getValue(),
                  (Boolean)var2.noEating().getValue(),
                  (Boolean)var2.raycast().getValue() && !var13,
                  var49,
                  (Boolean)var2.autoJump().getValue(),
                  (Boolean)var2.predictCriticals().getValue(),
                  var68,
                  var9,
                  (Boolean)var2.tpsSync().getValue(),
                  (Boolean)var2.randomizeTiming().getValue(),
                  (var8 != 0),
                  ((Double)var2.minCps().getValue()).floatValue(),
                  ((Double)var2.maxCps().getValue()).floatValue()
               )
            );
            this.A();
            var44 = var45.Z;
            Object var101 = var45;
            if (var4 == 0) {
               if (var45 != bg.j.h) {
                  break label664;
               }

               var101 = var2.deliberateMiss().getValue();
            }

            var10000 = (Boolean)var101;
            if (var4 != 0) {
               break label370;
            }

            if (var10000 != 0) {
               this.B.K();
            }
         }

         var10000 = var24;
      }

      label316: {
         label647: {
            if (var4 == 0) {
               if (var10000 == 0) {
                  break label647;
               }

               var10000 = (com.larpclient.module.d.X(var6, var40, var42.N, var42.X, var20, var13) ? 1 : 0);
            }

            if (var4 != 0) {
               break label316;
            }

            if (var10000 != 0) {
               var10000 = 1;
               break label316;
            }
         }

         var10000 = 0;
      }

      int var66 = var10000;
      this.V(var6, this.y, (LivingEntity)var65, var44, var45, (var24 != 0), (var66 != 0), var42 == var38, var22, var20);
      if (bw.W != 0) {
         f.p = ++var4;
      }
   }

   private void V(
      LocalPlayer var1, LivingEntity var2, LivingEntity var3, String var4, bg.j var5, boolean var6, boolean var7, boolean var8, double var9, double var11
   ) {
      java.util.Locale var19 = null;
      int var13;
      boolean var18;
      label70: {
         label69: {
            var13 = f.p;
            LivingEntity var10000 = var3;
            if (var13 == 0) {
               if (var3 == null) {
                  break label69;
               }

               var10000 = var3;
            }

            if (var10000 != var2) {
               var18 = true;
               break label70;
            }
         }

         var18 = false;
      }

      String var20;
      label60: {
         boolean var14 = var18;
         this.T = var14 ? var4 + " · ray on " + var3.getName().getString() : var4;
         boolean var10001 = var6;
         if (var13 == 0) {
            if (!var6) {
               var20 = "Outside reach";
               break label60;
            }

            var10001 = var7;
         }

         var20 = var10001 ? "Valid attack ray" : "Inside reach: " + (var5 == bg.j.j ? "obstruction" : "alignment");
      }

      this.v = var20;
      if (w.f()) {
         long var15;
         int var22;
         Object[] var10002;
         Object[] var10003;
         byte var10004;
         label53: {
            var15 = System.currentTimeMillis();
            var19 = Locale.ROOT;
            var20 = "focus=%d victim=%d distance=%.2f reach=%.2f charge=%.3f threshold=%.3f facing=%s ground=%s fall=%.2f";
            var10002 = new Object[9];
            var10003 = var10002;
            var10004 = 0;
            LivingEntity var10005 = var2;
            if (var13 == 0) {
               var10002[0] = var2.getId();
               var10003 = var10002;
               var10004 = 1;
               if (var3 == null) {
                  var22 = -1;
                  break label53;
               }

               var10005 = var3;
            }

            var22 = var10005.getId();
         }

         var10003[var10004] = var22;
         var10002[2] = var9;
         var10002[3] = var11;
         var10002[4] = var1.getAttackStrengthScale(0.5F);
         var10002[5] = this.L.E();
         var10002[6] = var8 ? "this tick" : "last sent";
         var10002[7] = var1.onGround();
         var10002[8] = var1.fallDistance;
         String var17 = String.format(var19, var20, var10002);
         if (var13 == 0) {
            if (var5 == bg.j.h) {
               Z(this.A.L(var17, var15));
            }

            Z(this.A.k(this.T, var17, var15));
         }
      }
   }

   private void v() {
      this.m = null;
      this.c = Double.NaN;
      this.v = "No lock";
   }

   private static void Z(String var0) {
      int var1 = f.p;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            return;
         }

         var10000 = "Aura";
      }

      gw.a(var10000, var0, new Object[0]);
   }

   public void pause(v6 var1, String var2) {
      b1 var10000;
      label23: {
         label22: {
            label25: {
               int var3 = f.p;
               var10000 = this;
               if (var3 == 0) {
                  if (this.y != null) {
                     break label25;
                  }

                  var10000 = this;
               }

               if (var3 != 0) {
                  break label23;
               }

               if (var10000.p == null) {
                  break label22;
               }
            }

            Y("Paused: " + var2);
         }

         this.y = this.p = null;
         v6.f = false;
         this.I(var1).P(Minecraft.getInstance().player);
         this.h();
         l();
         this.v();
         var10000 = this;
      }

      var10000.T = var2;
   }

   public double meleeReach(v6 var1, a var2, LivingEntity var3) {
      return Math.max(0.0, var1.O() - this.s(var2, var3));
   }

   private double s(a var1, LivingEntity var2) {
      int var10000 = f.p;
      Minecraft var4 = Minecraft.getInstance();
      int var3 = var10000;
      if ((Boolean)var1.dynamicReach().getValue()) {
         Object var13 = var4.player;
         if (var3 == 0) {
            if (var4.player == null) {
               return 0.0;
            }

            var13 = var2;
         }

         if (var3 == 0) {
            if (var13 == null) {
               return 0.0;
            }

            var13 = var2;
         }

         AABB var5 = var13.getBoundingBox();
         double var6 = (var5.minX + var5.maxX) * 0.5 - var4.player.getX();
         double var8 = (var5.minZ + var5.maxZ) * 0.5 - var4.player.getZ();
         Vec3 var10 = var4.player.getDeltaMovement();
         double var11 = v6.L(var6, var8, var10.x, var10.z, var2.getX() - var2.xo, var2.getZ() - var2.zo);
         return v6.T(var11, this.Z(), var1.auraMode().b("Blatant"));
      } else {
         return 0.0;
      }
   }

   private double Z() {
      int var1;
      Minecraft var2;
      int var3;
      label43: {
         int var10000 = f.p;
         var2 = Minecraft.getInstance();
         var3 = var2.player.tickCount;
         var1 = var10000;
         var10000 = this.N;
         if (var1 == 0) {
            if (this.N == Integer.MIN_VALUE) {
               break label43;
            }

            var10000 = var3;
         }

         if (var1 == 0) {
            if (var10000 < this.N) {
               break label43;
            }

            var10000 = var3 - this.N;
         }

         if (var10000 < 20) {
            return this.M;
         }
      }

      double var4 = 1.0;
      label25:
      if (var1 == 0) {
         if (var2.getConnection() != null) {
            PlayerInfo var6 = var2.getConnection().getPlayerInfo(var2.player.getUUID());
            if (var1 != 0) {
               break label25;
            }

            if (var6 != null) {
               var4 = var6.getLatency() / 50.0F;
            }
         }

         this.M = Mth.clamp(var4, 0.5, 3.0);
      }

      this.N = var3;
      return this.M;
   }

   private Vec3 w(a var1, LivingEntity var2, boolean var3) {



      net.minecraft.world.phys.Vec3 var29 = null;
      com.larpclient.module.i var31 = null;
      boolean var32 = false;
      Boolean var34 = null;
      int var4;
      double var5;
      boolean var7;
      boolean var8;
      int var27;
      label255: {
         label259: {
            var27 = f.p;
            var5 = (Double)var1.attackRange().getValue() + (Double)var1.aimRange().getValue();
            var4 = var27;
            var7 = this.J == this.q;
            var8 = var7;
            Object var26 = this;
            if (var4 == 0) {
               if (this.J != this.q) {
                  break label259;
               }

               var26 = var1.predict().getValue();
            }

            var27 = (Boolean)var26;
            if (var4 == 0) {
               if ((var27 == 0)) {
                  break label259;
               }

               var27 = (var3 ? 1 : 0);
            }

            if (var4 != 0) {
               break label255;
            }

            if ((var27 == 0)) {
               var27 = 1;
               break label255;
            }
         }

         var27 = 0;
      }

      label260: {
         boolean var9 = (var27 != 0);
         boolean var28 = var9;
         if (var4 == 0) {
            if (var9) {
               var29 = bm.D(var2, Z(var1));
               break label260;
            }

            var28 = (Boolean)var1.predict().getValue();
         }

         label261: {
            if (var4 == 0) {
               if (!var28) {
                  break label261;
               }

               var28 = var3;
            }

            if (var4 == 0) {
               if (var28) {
                  break label261;
               }

               var28 = var8;
            }

            if (!var28) {
               var29 = bm.D(var2, c(var1));
               break label260;
            }
         }

         var29 = var2.position();
      }

      AABB var11;
      Vec3 var12;
      label220: {
         label262: {
            com.larpclient.module.i var13;
            label263: {
               Vec3 var10 = var29;
               var11 = var2.getBoundingBox().move(var10.x - var2.getX(), var10.y - var2.getY(), var10.z - var2.getZ());
               var13 = var1.aimPoint();
               boolean var30 = var8;
               if (var4 == 0) {
                  if (var8) {
                     break label262;
                  }

                  var31 = var13;
                  if (var4 != 0) {
                     break label263;
                  }

                  var30 = var13.b("Center");
               }

               if (var30) {
                  break label262;
               }

               var31 = var1.auraMode();
            }

            label265: {
               String var10001;
               label266: {
                  label205:
                  if (var4 == 0) {
                     if (var31.b("Normal")) {
                        var31 = var13;
                        var10001 = "Head";
                        if (var4 != 0) {
                           break label266;
                        }

                        if (!var13.b(var10001)) {
                           var31 = var13;
                           if (var4 != 0) {
                              break label205;
                           }

                           if (!var13.b("Body")) {
                              var31 = var13;
                              if (var4 != 0) {
                                 break label205;
                              }

                              if (!var13.b("Multipoint")) {
                                 break label262;
                              }
                           }
                        }
                     }

                     var31 = var13;
                  }

                  if (var4 != 0) {
                     break label265;
                  }

                  var10001 = "Multipoint";
               }

               if (var31.b(var10001)) {
                  var12 = i.b(var2, var11, var5);
                  if (var4 == 0) {
                     break label220;
                  }
               }

               var31 = var13;
            }

            if (var4 == 0) {
               if (var31.b("Head")) {
                  var12 = new Vec3(var11.getCenter().x, var11.minY + var11.getYsize() * 0.78F, var11.getCenter().z);
                  if (var4 == 0) {
                     break label220;
                  }
               }

               var31 = var13;
            }

            if (var31.b("Body")) {
               var12 = new Vec3(var11.getCenter().x, var11.minY + var11.getYsize() * 0.55F, var11.getCenter().z);
               if (var4 == 0) {
                  break label220;
               }
            }

            var12 = i.w(var11);
            if (var4 == 0) {
               break label220;
            }
         }

         var12 = new Vec3(var11.getCenter().x, var11.minY + var11.getYsize() * 0.6F, var11.getCenter().z);
      }

      var32 = var3;
      label173:
      if (var4 == 0) {
         if (var3) {
            var32 = var7;
            if (var4 != 0) {
               break label173;
            }

            if (var7) {
               var12 = F(var2, var11, var12);
            }
         }

         var32 = var3;
      }

      label166: {
         label165: {
            label267: {
               if (var4 == 0) {
                  if (var32) {
                     break label267;
                  }

                  var32 = var1.auraMode().b("Normal");
               }

               label162:
               if (var4 == 0) {
                  if (!var32) {
                     var32 = var7;
                     if (var4 != 0) {
                        break label162;
                     }

                     if (!var7) {
                        break label267;
                     }
                  }

                  var32 = var8;
               }

               label155:
               if (var4 == 0) {
                  if (var32) {
                     var32 = var7;
                     if (var4 != 0) {
                        break label155;
                     }

                     if (!var7) {
                        break label267;
                     }
                  }

                  var32 = var7;
               }

               if (var4 != 0) {
                  break label166;
               }

               if (!var32) {
                  break label165;
               }

               var32 = K(var2);
               if (var4 != 0) {
                  break label166;
               }

               if (!var32) {
                  break label165;
               }
            }

            var32 = false;
            break label166;
         }

         var32 = true;
      }

      label268: {
         label269: {
            boolean var14 = var32;
            boolean var33 = var14;
            if (var4 == 0) {
               if (var14) {
                  float var15 = var7 ? 0.032F : 0.012F;
                  double var16 = var2.getBbWidth() * (var7 ? 0.24F : 0.15F);
                  double var18 = var2.getBbHeight() * (var7 ? 0.16F : 0.12F);
                  this.b += var15;
                  double var20 = this.l.A(this.b, 120.0, 0.0) * var16;
                  double var22 = this.l.A(0.0, this.b, 240.0) * var18;
                  double var24 = this.l.A(0.0, 120.0, this.b) * var16;
                  var12 = D(var12.add(var20, var22, var24), var11);
               }

               var34 = (Boolean)var1.smartAim().getValue();
               if (var4 != 0) {
                  break label269;
               }

               var33 = var34;
            }

            if (!var33) {
               return var12;
            }

            var35 = var1.throughWalls();
            if (var4 != 0) {
               break label268;
            }

            var34 = (Boolean)var35.getValue();
         }

         if (var34) {
            return var12;
         }

         var35 = var1.wallBypass().getValue();
      }

      if (!(Boolean)var35) {
         var12 = i.X(var11, var12, var5);
      }

      return var12;
   }

   private static double c(a var0) {
      double var2 = 1.0;
      int var1 = f.p;
      Object var10000 = var0.tpsSync().getValue();
      if (var1 == 0) {
         label24:
         if ((Boolean)var10000) {
            float var4 = com.larpclient.module.o.U();
            float var5 = var4;
            if (var1 == 0) {
               if (!Float.isFinite(var4)) {
                  break label24;
               }

               var5 = var4;
            }

            if (var1 == 0) {
               if (!(var5 > 0.0F)) {
                  break label24;
               }

               var5 = 20.0F / Mth.clamp(var4, 10.0F, 20.0F);
            }

            var2 = var5;
         }

         var10000 = var0.predictValue().getValue();
      }

      return Mth.clamp((Double)var10000 * var2, 0.0, 4.0);
   }

   private static double Z(a var0) {
      return Mth.clamp(Math.max(1.0, c(var0)) + 1.0, 1.0, 3.0);
   }

   private static Vec3 F(LivingEntity var0, AABB var1, Vec3 var2) {
      int var10000 = f.p;
      LocalPlayer var4 = Minecraft.getInstance().player;
      int var3 = var10000;
      var10000 = (int)var4;
      if (var3 == 0) {
         if (var4 == null) {
            return var2;
         }

         var10000 = (int)var0;
      }

      if (var10000 != null && var1 != null) {
         Vec3 var5 = var0.getDeltaMovement();
         Vec3 var6 = var4.getDeltaMovement();
         double var7 = (var0.getX() - var0.xo) * 0.7F + var5.x * 0.3F - var6.x;
         double var9 = (var0.getY() - var0.yo) * 0.7F + var5.y * 0.3F - var6.y;
         double var11 = (var0.getZ() - var0.zo) * 0.7F + var5.z * 0.3F - var6.z;
         double var13 = Math.min(0.08F, var1.getXsize() * 0.25);
         double var15 = Math.min(0.08F, var1.getZsize() * 0.25);
         double var17 = Math.min(0.12F, var1.getYsize() * 0.12F);
         double var19 = var1.getXsize() * 0.22F;
         double var21 = var1.getZsize() * 0.22F;
         double var23 = var1.getYsize() * 0.1F;
         Vec3 var25 = var1.getCenter();
         return new Vec3(
            Mth.clamp(var25.x + Mth.clamp(var7 * 0.65F, -var19, var19), var1.minX + var13, var1.maxX - var13),
            Mth.clamp(var25.y + Mth.clamp(var9 * 0.45F, -var23, var23), var1.minY + var17, var1.maxY - var17),
            Mth.clamp(var25.z + Mth.clamp(var11 * 0.65F, -var21, var21), var1.minZ + var15, var1.maxZ - var15)
         );
      } else {
         return var2;
      }
   }

   private static boolean K(LivingEntity var0) {
      int var10000 = f.p;
      LocalPlayer var2 = Minecraft.getInstance().player;
      int var1 = var10000;
      if (var0 != null) {
         Object var9 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return false;
            }

            var9 = var0;
         }

         Vec3 var3 = var9.getDeltaMovement();
         Vec3 var4 = var2.getDeltaMovement();
         double var5 = (var0.getX() - var0.xo) * 0.7F + var3.x * 0.3F - var4.x;
         double var7 = (var0.getZ() - var0.zo) * 0.7F + var3.z * 0.3F - var4.z;
         double var11;
         int var10 = (var11 = var5 * var5 + var7 * var7 - 0.0025F) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
         if (var1 == 0) {
            var10 = var10 >= 0 ? 1 : 0;
         }

         return (var10 != 0);
      } else {
         return false;
      }
   }

   private static Vec3 D(Vec3 var0, AABB var1) {
      double var2 = 0.001F;
      return new Vec3(
         Mth.clamp(var0.x, var1.minX + var2, var1.maxX - var2),
         Mth.clamp(var0.y, var1.minY + var2, var1.maxY - var2),
         Mth.clamp(var0.z, var1.minZ + var2, var1.maxZ - var2)
      );
   }

   private b O(a var1) {
      int var5;
      var5 = f.p;
      String var3 = (String)var1.rotation().getValue();
      int var2 = var5;
      byte var4 = -1;
      var5 = var3.hashCode();
      label51:
      if (var2 == 0) {
         switch (var5) {
            case 1154553036:
               var5 = (var3.equals("FunTime") ? 1 : 0);
               if (var2 != 0) {
                  break label51;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 == 0) {
                  break;
               }
            case 77295390:
               var5 = (var3.equals("Polar") ? 1 : 0);
               if (var2 != 0) {
                  break label51;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 1;
               if (var2 == 0) {
                  break;
               }
            case -1997372447:
               var5 = (var3.equals("Matrix") ? 1 : 0);
               if (var2 != 0) {
                  break label51;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 2;
               if (var2 == 0) {
                  break;
               }
            case 73298841:
               var5 = (var3.equals("Legit") ? 1 : 0);
               if (var2 != 0) {
                  break label51;
               }

               if (var5 != 0) {
                  var4 = 3;
               }
         }

         var5 = var4;
      }
      return (b)(switch (var5) {
         case 0 -> this.K;
         case 1 -> this.h;
         case 2 -> this.r;
         case 3 -> this.q;
         default -> this.G;
      });
   }

   private static bg.c c$bgc(a var0) {
      int var10000;
      String var2 = (String)var0.criticals().getValue();
      byte var3 = -1;
      int var1 = f.p;
      var10000 = var2.hashCode();
      label33:
      if (var1 == 0) {
         switch (var10000) {
            case 1964277295:
               var10000 = (var2.equals("Always") ? 1 : 0);
               if (var1 != 0) {
                  break label33;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case 2433880:
               var10000 = (var2.equals("None") ? 1 : 0);
               if (var1 != 0) {
                  break label33;
               }

               if (var10000 != 0) {
                  var3 = 1;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> bg.c.x;
         case 1 -> bg.c.O;
         default -> bg.c.h;
      };
   }

   private static bg.f j(a var0) {
      int var10000;
      String var2 = (String)var0.sprintMode().getValue();
      byte var3 = -1;
      int var1 = f.p;
      var10000 = var2.hashCode();
      label33:
      if (var1 == 0) {
         switch (var10000) {
            case 575062805:
               var10000 = (var2.equals("Keep Sprint") ? 1 : 0);
               if (var1 != 0) {
                  break label33;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case 2433880:
               var10000 = (var2.equals("None") ? 1 : 0);
               if (var1 != 0) {
                  break label33;
               }

               if (var10000 != 0) {
                  var3 = 1;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> bg.f.x;
         case 1 -> bg.f.w;
         default -> bg.f.y;
      };
   }

   private boolean Z(a var1, boolean var2) {
      int var3 = f.p;
      Minecraft var4 = Minecraft.getInstance();
      if (var3 == 0) {
         label65:
         if ((Boolean)var1.shieldUnpress().getValue()) {
            boolean var10000 = var2;
            if (var3 == 0) {
               if (!var2) {
                  break label65;
               }

               var10000 = this.O;
            }

            if (var3 == 0) {
               if (var10000) {
                  return false;
               }

               var10000 = var4.player.isUsingItem();
            }

            if (var3 == 0) {
               label51:
               if (var10000) {
                  Minecraft var5 = var4;
                  if (var3 == 0) {
                     if (!(var4.player.getUseItem().getItem() instanceof ShieldItem)) {
                        break label51;
                     }

                     var5 = var4;
                  }

                  if (var3 == 0) {
                     if (var5.gameMode == null) {
                        return false;
                     }

                     var5 = var4;
                  }

                  if (var3 == 0) {
                     if (var5.options != null) {
                        var4.options.keyUse.setDown(false);
                        this.X = true;
                     }

                     var5 = var4;
                  }

                  var5.gameMode.releaseUsingItem(var4.player);
                  this.O = true;
                  return true;
               }

               var10000 = false;
            }

            return var10000;
         }

         this.h();
      }

      return false;
   }

   private void A() {
      int var1 = f.p;
      b1 var10000 = this;
      if (var1 == 0) {
         if (this.O) {
            this.o = 1;
         }

         this.O = false;
         var10000 = this;
      }

      var10000.U();
   }

   private void h() {
      this.O = false;
      this.o = 0;
      this.U();
   }

   private void U() {
      Minecraft var5 = null;
      int var1 = f.p;
      Minecraft var2 = this.X ? Minecraft.getInstance() : null;
      if (var1 == 0) {
         if (this.X && var2.options != null) {
            int var4;
            label40: {
               int var3 = L();
               int var10000 = var3;
               if (var1 == 0) {
                  label37: {
                     if (var3 >= 0) {
                        var5 = var2;
                        if (var1 != 0) {
                           break label37;
                        }

                        if (var2.getWindow() != null) {
                           var10000 = g3.d(var2.getWindow().handle(), var3);
                           if (var1 == 0) {
                              var10000 = var10000 == 1 ? 1 : 0;
                           }

                           var4 = var10000;
                           if (var1 == 0) {
                              break label40;
                           }
                        }
                     }

                     var5 = var2;
                  }

                  var10000 = (((var5.options.keyUse.isDown() ? 1 : 0) != 0) ? 1 : 0);
               }

               var4 = var10000;
            }

            var2.options.keyUse.setDown((var4 != 0));
            this.X = false;
            return;
         }

         this.X = false;
      }
   }

   private static int L() {
      int var3 = 0;
      int var10000 = f.p;
      Minecraft var1 = Minecraft.getInstance();
      int var0 = var10000;
      if (var1.options == null) {
         return -1;
      }

      int var2 = 0;

      while (true) {
         if (var2 <= 7) {
            var3 = (((var1.options.keyUse.matches(Type.MOUSE.getOrCreate(gk.o(var2))) ? 1 : 0) != 0) ? 1 : 0);
            if (var0 != 0) {
               break;
            }

            if (var0 != 0) {
               return var3;
            }

            if (var3 != 0) {
               return var2;
            }

            var2++;
            if (var0 == 0) {
               continue;
            }
         }

         var3 = -1;
         break;
      }

      return var3;
   }

   private static void V(LivingEntity var0) {
      int var10000 = f.p;
      Minecraft var2 = Minecraft.getInstance();
      int var1 = var10000;
      Minecraft var12 = var2;
      if (var1 == 0) {
         if (var2.player == null) {
            return;
         }

         var12 = var2;
      }

      if (var12.level != null && var0 != null) {
         Vec3 var3 = var2.player.getEyePosition();
         Vec3 var4 = var0.getEyePosition().subtract(var3);
         double var5 = var4.length();
         if (!(var5 < 0.01)) {
            Vec3 var7 = var4.normalize();
            double var8 = 0.5;

            while (var8 < var5) {
               Vec3 var10 = var3.add(var7.scale(var8));
               BlockPos var11 = new BlockPos((int)Math.floor(var10.x), (int)Math.floor(var10.y), (int)Math.floor(var10.z));
               if (var1 == 0) {
                  if (!var2.level.isEmptyBlock(var11)) {
                     var2.player.connection.send(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var11, Direction.UP));
                     var2.player.connection.send(new ServerboundPlayerActionPacket(Action.ABORT_DESTROY_BLOCK, var11, Direction.UP));
                  }

                  var8 += 0.5;
               }

               if (var1 != 0) {
                  break;
               }
            }
         }
      }
   }

   private static void Z(v6 var0, e var1) {
      int var2 = f.p;
      Minecraft var3 = Minecraft.getInstance();
      if (var2 == 0) {
         label19:
         if (var3.gui.screen() == null) {
            String var10000 = "Freelook";
            if (var2 == 0) {
               if (pk.A(var10000)) {
                  break label19;
               }

               var10000 = "Freecam";
            }

            if (!pk.A(var10000)) {
               qe.k(com.larpclient.qe.i.j);
            }
         }

         h_.S(var0, com.larpclient.h_.d.X, var1.N, var1.X, 1.0);
      }
   }

   private static void l() {
      qe.i(com.larpclient.qe.i.j);
   }

   private static e j(LocalPlayer var0) {
      CombatLocalPlayerAccessor var1 = (CombatLocalPlayerAccessor)var0;
      return new e(var1.larpYRotLast(), var1.larpXRotLast());
   }

   private static void Y(String var0) {
      gw.a("Aura", var0, new Object[0]);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
