package com.larpclient.loader.features.q0;

import com.larpclient.ek;
import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.h6;
import com.larpclient.h_;
import com.larpclient.hl;
import com.larpclient.hu;
import com.larpclient.mk;
import com.larpclient.p7;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.r7;
import com.larpclient.rm;
import com.larpclient.s7;
import com.larpclient.loader.ux;
import com.larpclient.loader.features.q0.j.x;
import com.larpclient.loader.features.q0.z4.h;
import com.larpclient.loader.ux.r;
import com.larpclient.module.Module;
import com.larpclient.module.vp;
import com.larpclient.module.z;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gizmos.GizmoProperties;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class j implements ux {
   public static final int Q7 = 2;
   public static final int QY = 10;
   public static final double e = 10.0;
   public static final double Qp = 110.0;
   public static final double o = 72.0;
   public static final double i = 30.0;
   public static final int z = 6;
   public static final int QN = 4;
   public static final int G = 400;
   public static final int O = 3600;
   public static final double Y = 1500.0;
   public static final int m = 200;
   private vp Qv;
   private z q;
   private com.larpclient.module.q Z;
   private com.larpclient.module.q QR;
   private com.larpclient.module.q Ql;
   private com.larpclient.module.q Qe;
   private com.larpclient.module.i Qh;
   private com.larpclient.module.q QA;
   private z k;
   private com.larpclient.module.q QP;
   private z C;
   private com.larpclient.module.i QD;
   private com.larpclient.module.i Qm;
   private final v Q5 = new v(a(-28414, 10353));
   private r7 Qb;
   private final z4 J = new z4();
   private final z4.d y = new z4.d();
   private final com.larpclient.hl.g N = new com.larpclient.hl.g();
   private final h6 Q = new h6();
   private u Q2;
   private final Map<Long, Integer> V = new HashMap<>();
   private final List<Vec3> F = new ArrayList<>();
   private final List<Vec3> I = new ArrayList<>();
   private com.larpclient.s7.b L = com.larpclient.s7.b.N;
   private j.i QE = ((j.i)null).E;
   private j.g v = ((j.g)null).a;
   private double QT;
   private double Qk;
   private boolean Qa;
   private Object Qq;
   private Object R;
   private Object QF;
   private ResourceKey<Level> Qt;
   private int M;
   private int w;
   private int p;
   private int Q_ = -1000;
   private int h = -1000;
   private int B;
   private com.larpclient.loader.features.q0.z4.z Q3;
   private h K;
   private int Qy = -1000;
   private int QU;
   private int b;
   private Vec3 QJ;
   private boolean Q1;
   private boolean QH;
   private double U = Double.MAX_VALUE;
   private int g;
   private int QO = -1000;
   private int QG = -1000;
   private int j = 3;
   private int Qu = -1000;
   private int E = -1000;
   private int u;
   private int c;
   private Float Qc;
   private boolean s;
   private float Qg;
   private float Qx;
   private boolean r;
   private boolean a;
   private boolean Q6;
   private int QQ = Integer.MIN_VALUE;
   private int H = -1;
   private Vec3 n;
   private int T;
   private int QL;
   private int d;
   private int P;
   private int Qs = -1000;
   private float S = 20.0F;
   private int Qr = -1000;
   private Vec3 Qd;
   private Vec3 QW;
   private int QB;
   private int Qn;
   private double t;
   private double Qz;
   private double l;
   private long W;
   private String f = "";
   private String Q4;
   private String Qw;
   private long x;
   private int QV;
   private int D;
   private final EnumSet<t$k> QI = EnumSet.noneOf(t$k.class);
   private String QS = "";
   private int Qf = -10000;
   private int Q9;
   private int Qj;
   private s7 A;
   private Minecraft Q8 = Minecraft.getInstance();
   private final List<t$k> QZ = new ArrayList<>();
   private long QX;
   private int Qi;
   private boolean Qo;
   public static final double Q0 = 48.0;
   private int X = Integer.MIN_VALUE;
   private int QC = -1000;
   private static  String[] ab;
   private static  String[] bb;

   private Minecraft h() {
      return this.Q8 = Minecraft.getInstance();
   }

   private boolean e() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.Q8 == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Q8.player == null) {
            return false;
         }

         var10000 = this;
      }

      return var10000.Q8.level != null;
   }

   private boolean O() {
      return this.A.h();
   }

   private String d() {
      return this.A.W();
   }

   private void p(String var1) {
      this.A.o(var1);
   }

   private String V() {
      return this.A.getStatus();
   }

   private String T() {
      return this.A.getName();
   }

   private boolean J() {
      return this.A.isRuntimeActive();
   }

   private boolean v() {
      return this.A.isEnabled();
   }

   private void G() {
      this.A.disable();
   }

   private boolean c() {
      return this.A.allowsScreenInteractions();
   }

   public void attach(s7 var1, r var2) {
      this.A = var1;
      this.Q8 = Minecraft.getInstance();
      this.Qv = var2.destination();
      this.q = var2.flightHeight();
      this.Z = var2.autoMending();
      this.QR = var2.logOff();
      this.Ql = var2.waypointLine();
      this.Qe = var2.statusCard();
      this.Qh = var2.notifications();
      this.QA = var2.autoBuyRockets();
      this.k = var2.rocketStacks();
      this.QP = var2.autoBuyXp();
      this.C = var2.xpStacks();
      this.QD = var2.priceLimit();
      this.Qm = var2.tripBudget();
      this.Qb = new r7(var1).j(true);
      this.Q2 = new u(var1);
   }

   public void close() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.A == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Qa) {
            gw.C(this.T(), a(-28329, 5962), new Object[]{this.L});
         }

         this.Q2.A();
         this.Qb.B();
         this.J();
         var10000 = this;
      }

      q7.y(var10000.A);
   }

   public void turnOff(Runnable var1) {
      this.Q4 = null;
      var1.run();
   }

   public List<com.larpclient.hu.v> commands() {
      return List.of(
         new com.larpclient.hu.v(a(-28384, 26926), a(-28400, 4005), this::O),
         new com.larpclient.hu.v(a(-28357, 10096), a(-28340, -6257), this::R),
         new com.larpclient.hu.v(a(-28357, 10096), a(-28374, 21739), this::Y),
         new com.larpclient.hu.v(a(-28297, -28898), a(-28385, 8205), this::b)
      );
   }

   private String O$String() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!this.e()) {
            return a(-28338, 30660);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.J()) {
            return a(-28228, 30787);
         }

         var10000 = this;
      }

      Vec3 var7;
      String var8;
      label44: {
         Vec3 var3;
         label37: {
            Vec3 var2 = var10000.Q8.player.getEyePosition();
            var3 = this.Q8.player.getLookAngle();
            double var4 = Math.max(64.0, this.Q8.options.getEffectiveRenderDistance() * 16.0);
            BlockHitResult var6 = this.Q8.level.clip(new ClipContext(var2, var2.add(var3.scale(var4)), Block.OUTLINE, Fluid.ANY, this.Q8.player));
            BlockHitResult var12 = var6;
            if (!var1) {
               if (var6.getType() != Type.BLOCK) {
                  break label37;
               }

               var12 = var6;
            }

            var7 = var12.getLocation();
            var8 = a(-28347, -10195);
            if (!var1) {
               break label44;
            }
         }

         Vec3 var9 = new Vec3(var3.x, 0.0, var3.z);
         Vec3 var13 = var9;
         if (!var1) {
            if (var9.lengthSqr() < 1.0E-6) {
               return a(-28295, 6853);
            }

            var13 = this.Q8.player.position().add(var9.normalize().scale(1000.0));
         }

         var7 = var13;
         var8 = a(-28339, 2008);
      }

      this.Qv.I(s7.W(var7.x, var7.z));
      this.p();
      double var11 = Math.hypot(var7.x - this.Q8.player.getX(), var7.z - this.Q8.player.getZ());
      gw.C(this.T(), a(-28317, 1387), new Object[]{this.Qv.getValue(), s7.N(var11)});
      return "Destination " + ((String)this.Qv.getValue()).replace(' ', ',').replace(",", a(-28231, 9807)) + ", " + var8 + ", " + s7.N(var11) + " blocks away.";
   }

   private String R() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      Object var10000 = this;
      if (!var1) {
         if (!this.e()) {
            return a(-28338, 30660);
         }

         var10000 = this;
      }

      if (!var1) {
         if (((j)var10000).J()) {
            return a(-28361, 1939);
         }

         this.Qv.I(s7.W(this.Q8.player.getX(), this.Q8.player.getZ()));
         this.p();
         var10000 = this.Qv.getValue();
      }

      return "Destination set to where you stand: " + ((String)var10000).replace(" ", a(-28231, 9807)) + ". Fly away and turn the pilot on to come back.";
   }

   private String b() {
      j var2 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      Object var10000 = this;
      if (!var1) {
         if (!this.e()) {
            return a(-28356, -26839);
         }

         var10000 = this;
      }

      if (!var1) {
         if (((j)var10000).J()) {
            return a(-28364, 23903);
         }

         var10000 = this;
      }

      label102: {
         if (!var1) {
            if (!((j)var10000).QZ.isEmpty()) {
               return a(-28306, 26013);
            }

            var2 = this;
            if (var1) {
               break label102;
            }

            var10000 = this.QA.getValue();
         }

         if (!(Boolean)var10000) {
            var2 = this;
            if (var1) {
               break label102;
            }

            if (!(Boolean)this.QP.getValue()) {
               return a(-28363, 12292);
            }
         }

         var2 = this;
      }

      if (!var1) {
         if (!var2.Q8.player.onGround()) {
            return a(-28353, 21603);
         }

         var2 = this;
      }

      var10000 = var2.Q8.player;
      if (!var1) {
         if (var2.Q8.player.getDeltaMovement().horizontalDistance() > 0.01) {
            return a(-28353, 21603);
         }

         var10000 = this.QA.getValue();
      }

      if (!var1) {
         if ((Boolean)var10000) {
            this.QZ.add(t$k.I);
         }

         if (var1) {
            return "Buying "
               + ((Boolean)this ? a(-28336, -13129) : "")
               + (this.QZ.size() == 2 ? a(-28327, -20590) : "")
               + (this.QP.getValue() ? a(-28229, -22892) : "")
               + " on /ah, at most "
               + ((String)this.QD.getValue()).toLowerCase(Locale.ROOT)
               + " prices and "
               + com.larpclient.loader.features.q0.t.T(com.larpclient.loader.features.q0.t.T((String)this.Qm.getValue()))
               + ". Moving stops it.";
         }

         var10000 = this.QP.getValue();
      }

      if ((Boolean)var10000) {
         this.QZ.add(t$k.E);
      }

      this.QX = 0L;
      this.Qi = 0;
      String var5 = this.T();
      if (var1) {
         return "Buying "
            + var5
            + (this.QZ.size() == 2 ? a(-28327, -20590) : "")
            + (this.QP.getValue() ? a(-28229, -22892) : "")
            + " on /ah, at most "
            + ((String)this.QD.getValue()).toLowerCase(Locale.ROOT)
            + " prices and "
            + com.larpclient.loader.features.q0.t.T(com.larpclient.loader.features.q0.t.T((String)this.Qm.getValue()))
            + ". Moving stops it.";
      }

      gw.C(var5, a(-28415, 20671), new Object[]{this.QZ});
      return "Buying "
         + (this.QA.getValue() ? a(-28336, -13129) : "")
         + (this.QZ.size() == 2 ? a(-28327, -20590) : "")
         + (this.QP.getValue() ? a(-28229, -22892) : "")
         + " on /ah, at most "
         + ((String)this.QD.getValue()).toLowerCase(Locale.ROOT)
         + " prices and "
         + com.larpclient.loader.features.q0.t.T(com.larpclient.loader.features.q0.t.T((String)this.Qm.getValue()))
         + ". Moving stops it.";
   }

   public void clientTick() {
      this.V$V();
   }

   public void chat(Component var1) {
      if (this.Q5.s()) {
         com.larpclient.loader.features.q0.v.E(var1);
      }
   }

   private void V$V() {
      int var20 = 0;
      long var19 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.QZ.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         label151:
         if (var10000.e()) {
            Object var11 = this;
            if (!var1) {
               if (this.J()) {
                  break label151;
               }

               var11 = this;
            }

            if (!var1) {
               if (((j)var11).W()) {
                  this.Q5.D(a(-28390, -26618));
                  this.h(a(-28367, -31361));
                  return;
               }

               var11 = this.QZ.getFirst();
            }

            t$k var2 = (t$k)var11;
            int var3 = var2 == t$k.I ? 1 : 0;
            j var12 = this;
            if (!var1) {
               if (!this.Q5.s()) {
                  int var16 = var3;
                  if (!var1) {
                     var16 = var3 != 0 ? r7.H(this.Q8.player) : this.w();
                  }

                  int var10 = var16;
                  int var17 = var3;
                  if (!var1) {
                     var17 = var3 != 0 ? this.r() : this.i();
                  }

                  int var5;
                  label112: {
                     var5 = var17 - var10;
                     long var6 = com.larpclient.loader.features.q0.t.T((String)this.Qm.getValue());
                     long var18 = var6;
                     if (!var1) {
                        if (var6 < 0L) {
                           var19 = -1L;
                           break label112;
                        }

                        var18 = 0L;
                     }

                     var19 = Math.max(var18, var6 - this.QX);
                  }

                  label161: {
                     label104: {
                        long var8 = var19;
                        if (!var1) {
                           if (var5 > 0) {
                              long var22;
                              var20 = (var22 = var8 - 0L) == 0L ? 0 : (var22 < 0L ? -1 : 1);
                              if (var1) {
                                 break label104;
                              }

                              if (var20 != 0) {
                                 this.Q5.n(var2, var5, com.larpclient.loader.features.q0.t.I((String)this.QD.getValue(), var2), var8);
                                 return;
                              }
                           }

                           var12 = this;
                           if (var1) {
                              break label161;
                           }

                           this.QZ.removeFirst();
                        }

                        var20 = (this.QZ.isEmpty() ? 1 : 0);
                     }

                     if ((var20 == 0)) {
                        return;
                     }

                     var12 = this;
                  }

                  var12.h(null);
                  return;
               }

               var12 = this;
            }

            if (!var1) {
               if (var12.Q5.v() == v.d.t) {
                  return;
               }

               this.QX = this.QX + this.Q5.X();
               var12 = this;
            }

            var12.Qi = var12.Qi + this.Q5.W();
            String var4 = var3 != 0 ? a(-28336, -13129) : a(-28229, -22892);
            var12 = this;
            if (!var1) {
               if (this.Q5.W() > 0) {
                  this.D(com.larpclient.t.c.O, "Bought " + this.Q5.W() + " " + var4 + " for " + com.larpclient.loader.features.q0.t.T(this.Q5.X()));
               }

               var12 = this;
            }

            label163: {
               if (!var1) {
                  if (var12.Q5.B() == v.d.h) {
                     this.D(com.larpclient.t.c.m, "Could not buy " + var4 + ": " + this.Q5.q());
                  }

                  var12 = this;
                  if (var1) {
                     break label163;
                  }

                  this.QZ.removeFirst();
               }

               if (!this.QZ.isEmpty()) {
                  var12 = this;
                  if (var1) {
                     break label163;
                  }

                  if (!this.Q5.L()) {
                     return;
                  }
               }

               var12 = this;
            }

            var12.h(null);
            return;
         }

         this.Q5.D(a(-28331, -10215));
         var10000 = this;
      }

      var10000.QZ.clear();
   }

   private void h(String var1) {
      String var4;
      label25: {
         boolean var2 = com.larpclient.loader.features.q0.a.bP;
         j var10000 = this;
         if (!var2) {
            this.QZ.clear();
            if (var1 != null) {
               var4 = var1;
               break label25;
            }

            var10000 = this;
         }

         if (!var2) {
            if (var10000.Qi == 0) {
               var4 = a(-28292, -19164);
               break label25;
            }

            var10000 = this;
         }

         var4 = "Done buying: " + var10000.Qi + " items for " + com.larpclient.loader.features.q0.t.T(this.QX) + ".";
      }

      String var3 = var4;
      gw.C(this.T(), a(-28315, -15579), new Object[]{var3});
      this.y(var3.substring(0, 1).toLowerCase(Locale.ROOT) + var3.substring(1));
   }

   private String Y() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.J()) {
            return a(-28377, 8903);
         }

         this.Qv.I("");
         var10000 = this;
      }

      var10000.p();
      return a(-28410, -15236);
   }

   private void p() {
      rm.L();
   }

   public String summary() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      double[] var2 = s7.k((String)this.Qv.getValue());
      boolean var1 = var10000;
      double[] var6 = var2;
      if (!var1) {
         if (var2 == null) {
            Object var8 = this.Qv;
            if (!var1) {
               if (((String)this.Qv.getValue()).isBlank()) {
                  return a(-28305, -30821);
               }

               var8 = this.Qv.getValue();
            }

            return "\"" + (String)var8 + "\" is not a destination; type it as X Z, for example 1200 -3400.";
         }

         var6 = var2;
      }

      String var3 = "Destination: " + s7.W(var6[0], var2[1]).replace(" ", a(-28231, 9807));
      if (!this.e()) {
         return var3 + ".";
      }

      double var4 = Math.hypot(var2[0] - this.Q8.player.getX(), var2[1] - this.Q8.player.getZ());
      j var7 = this;
      if (!var1) {
         if (!this.J()) {
            return var3 + ", " + s7.N(var4) + " blocks away. Turn the pilot on to fly there.";
         }

         var7 = this;
      }

      return var7.Qa ? var3 + ". " + this.g() + "." : var3 + ", " + s7.N(var4) + " blocks away. Turn the pilot on to fly there.";
   }

   public String detail() {
      String var5 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!this.e()) {
            return a(-28335, 16231);
         }

         var10000 = this;
      }

      label29: {
         ItemStack var2 = var10000.Q8.player.getItemBySlot(EquipmentSlot.CHEST);
         int var4 = (var2.is(Items.ELYTRA) ? 1 : 0);
         if (!var1) {
            if (var4 != 0) {
               var5 = "elytra "
                  + com.larpclient.loader.features.q0.u.L(var2)
                  + " of "
                  + var2.getMaxDamage()
                  + " uses"
                  + (com.larpclient.loader.features.q0.u.U(var2) ? a(-28392, 30082) : "");
               break label29;
            }

            var4 = this.X();
         }

         var5 = var4 >= 0 ? a(-28301, -29375) : a(-28334, 32582);
      }

      String var3 = var5;
      return "Rockets " + r7.H(this.Q8.player) + ", XP bottles " + this.w() + ", " + var3 + ".";
   }

   public void enable(Runnable var1) {



      net.minecraft.world.item.Item var35 = null;
      java.lang.String var36 = null;
      ArrayList var26 = null;
      Boolean var27 = null;
      ItemStack var28 = null;
      Boolean var31 = null;
      j var33 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      var1.run();
      boolean var2 = var10000;
      Object var18 = this;
      if (!var2) {
         this.J();
         if (this.Q4 != null) {
            String var14 = this.Q4;
            this.Q4 = null;
            this.C("it stopped earlier because " + var14 + ". Turn it on again to fly from here");
            return;
         }

         var18 = this.Qv.getValue();
      }

      double[] var3 = s7.k((String)var18);
      if (var3 == null) {
         String var37 = (String)this.Qv.getValue();
         if (!var2) {
            var37 = var37.isBlank() ? a(-28399, -20595) : a(-28299, 15719);
         }

         this.C(var37);
      } else {
         String var4 = hu.n(this.A);
         if (!var2) {
            if (var4 == null) {
               label310: {
                  Module var5 = r7.V();
                  Module var19 = var5;
                  if (!var2) {
                     if (var5 == null) {
                        break label310;
                     }

                     var19 = var5;
                  }

                  if (var19 != this.A) {
                     this.C("turn off " + var5.getName() + " first; it is flying the elytra");
                     return;
                  }
               }

               j var20 = this;
               if (!var2) {
                  if (this.Q8.level.dimension() == Level.NETHER) {
                     this.C(a(-28320, -30451));
                     return;
                  }

                  var20 = this;
               }

               label303:
               if (!var2) {
                  if (!var20.l()) {
                     var20 = this;
                     if (var2) {
                        break label303;
                     }

                     if (this.X() < 0) {
                        this.C(a(-28375, -28467));
                        return;
                     }
                  }

                  var20 = this;
               }

               int var6;
               label296: {
                  var6 = r7.H(var20.Q8.player);
                  if (!var2) {
                     if (var6 == 0) {
                        var20 = this;
                        if (var2) {
                           break label296;
                        }

                        if (!(Boolean)this.QA.getValue()) {
                           String var32;
                           label175: {
                              com.larpclient.r7.g var7 = r7.S(this.Q8.player, 0);
                              boolean var10001 = var7.starsOnly();
                              if (!var2) {
                                 if (var10001) {
                                    var32 = a(-28402, -10838);
                                    break label175;
                                 }

                                 var10001 = this.f$Z();
                              }

                              var32 = var10001 ? a(-28341, -1497) : a(-28240, -12432);
                           }

                           this.C(var32);
                           return;
                        }
                     }

                     this.QT = Math.floor(var3[0]) + 0.5;
                     this.Qk = Math.floor(var3[1]) + 0.5;
                  }

                  var20 = this;
               }

               double var15 = var20.E$D();
               if (!var2) {
                  if (var15 <= 30.0) {
                     this.C(a(-28352, -22742));
                     return;
                  }

                  this.Qa = true;
                  r7.M(this.A);
               }

               ArrayList var9 = new ArrayList();
               Iterator var10 = List.of(a(-28350, -23077), a(-28383, -9141), a(-28358, -31175)).iterator();

               Connection var34;
               label287: {
                  label321: {
                     while (true) {
                        if (var10.hasNext()) {
                           String var11 = (String)var10.next();
                           if (var2) {
                              break;
                           }

                           label324: {
                              Module var12 = rm.J(var11);
                              Module var22 = var12;
                              if (!var2) {
                                 if (var12 == null) {
                                    break label324;
                                 }

                                 var22 = var12;
                              }

                              if (!var2 && var22.isEnabled()) {
                                 var9.add(var11);
                              }
                           }

                           if (!var2) {
                              continue;
                           }
                        }

                        if (!var9.isEmpty()) {
                           gw.C(this.T(), a(-28380, 8892), new Object[]{String.join(a(-28387, -20190), var9)});
                        }

                        var20 = this;
                        var33 = this;
                        if (var2) {
                           break label321;
                        }

                        this.Qq = this.Q8.level;
                        this.R = this.Q8.player;
                        break;
                     }

                     var20 = this;
                     if (this.Q8.getConnection() == null) {
                        var34 = null;
                        break label287;
                     }

                     var33 = this;
                  }

                  var34 = var33.Q8.getConnection().getConnection();
               }

               var20.QF = var34;
               this.Qt = this.Q8.level.dimension();
               this.W = System.currentTimeMillis();
               this.Qz = var15;
               this.Q9 = var6;
               this.S = this.Q8.player.getHealth();
               this.Qd = this.Q8.player.position();
               this.Q2.e();
               this.O(com.larpclient.s7.b.N);
               this.D(com.larpclient.t.c.L, "Flying to " + s7.W(this.QT, this.Qk).replace(" ", a(-28231, 9807)) + " (" + s7.N(var15) + " blocks)");
               this.y(
                  "flying to "
                     + s7.W(this.QT, this.Qk).replace(" ", a(-28231, 9807))
                     + ", "
                     + s7.N(var15)
                     + " blocks, at height "
                     + ((Double)this.q.getValue()).intValue()
                     + " with "
                     + var6
                     + " rockets."
               );
               ArrayList var16 = new ArrayList();
               double var17 = var15 / 1000.0 * 2.6 + 5.0;
               int var24 = var6;
               if (!var2) {
                  label256: {
                     if (var6 < var17) {
                        var20 = this;
                        if (var2) {
                           break label256;
                        }

                        if (!(Boolean)this.QA.getValue()) {
                           var16.add("about " + (int)Math.ceil(var17) + " rockets are needed and you have " + var6 + "; it lands safely when they run out");
                        }
                     }

                     var20 = this;
                  }

                  var24 = var20.f();
               }

               label325: {
                  label326: {
                     if (!var2) {
                        if (var24 != 0) {
                           var16.add(a(-28368, 16344));
                        }

                        var26 = var9;
                        if (var2) {
                           break label326;
                        }

                        var24 = (var9.isEmpty() ? 1 : 0);
                     }

                     if (var24 != 0) {
                        break label325;
                     }

                     var26 = var16;
                  }

                  var26.add(
                     String.join(a(-28366, -9819), var9)
                        + (var9.size() == 1 ? a(-28298, -3427) : a(-28232, -10280))
                        + " while the pilot flies and resumes after it lands"
                  );
               }

               ItemStack var13;
               var13 = this.Q8.player.getItemBySlot(EquipmentSlot.CHEST);
               var27 = (Boolean)this.Z.getValue();
               label239:
               if (!var2) {
                  label237: {
                     label236: {
                        if ((var27 ? 1 : 0) != 0) {
                           var28 = var13;
                           var35 = Items.ELYTRA;
                           if (var2) {
                              break label237;
                           }

                           if (var13.is(Items.ELYTRA)) {
                              var28 = var13;
                              if (var2) {
                                 break label236;
                              }

                              if (com.larpclient.loader.features.q0.u.U(var13)) {
                                 var27 = this.w();
                                 if (var2) {
                                    break label239;
                                 }

                                 if ((var27 ? 1 : 0) == 0) {
                                    var27 = (Boolean)this.QP.getValue();
                                    if (var2) {
                                       break label239;
                                    }

                                    if ((var27 ? 1 : 0) == 0) {
                                       var28 = var13;
                                       if (var2) {
                                          break label236;
                                       }

                                       if (com.larpclient.loader.features.q0.u.L(var13) < s7.z(var15) / (1 + this.T()) + this.m()) {
                                          var16.add(a(-28388, -26932));
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        var28 = var13;
                     }

                     var35 = Items.ELYTRA;
                  }

                  var27 = var28.is(var35);
               }

               label328: {
                  label215:
                  if (!var2) {
                     if ((var27 ? 1 : 0) != 0) {
                        var27 = com.larpclient.loader.features.q0.u.U(var13);
                        if (var2) {
                           break label215;
                        }

                        if ((var27 ? 1 : 0) == 0) {
                           var27 = this.X();
                           if (var2) {
                              break label215;
                           }

                           if ((var27 ? 1 : 0) < 0) {
                              var27 = com.larpclient.loader.features.q0.u.L(var13);
                              if (var2) {
                                 break label215;
                              }

                              if ((double)(var27 ? 1 : 0) < s7.z(var15)) {
                                 var16.add(
                                    "the elytra has "
                                       + com.larpclient.loader.features.q0.u.L(var13)
                                       + " uses left, no Mending and no spare, so it may land early"
                                 );
                              }
                           }
                        }
                     }

                     var29 = (Predicate<ItemStack>)var0 -> var0.get(DataComponents.FOOD) != null;
                     if (var2) {
                        break label328;
                     }

                     var27 = com.larpclient.loader.features.q0.u.J((Predicate<ItemStack>)var29);
                  }

                  if ((var27 ? 1 : 0) < 0) {
                     var16.add(a(-28310, 18060));
                  }

                  var29 = this.QA.getValue();
               }

               label199: {
                  label330: {
                     label331: {
                        Boolean var30 = (Boolean)var29;
                        if (!var2) {
                           if (var30) {
                              break label331;
                           }

                           var30 = (Boolean)this.QP.getValue();
                        }

                        var31 = var30;
                        if (var2) {
                           break label199;
                        }

                        if (!var31) {
                           break label330;
                        }
                     }

                     String var38;
                     label187: {
                        label186: {
                           var36 = this.QA.getValue() ? a(-28324, 9936) : "";
                           Object var10002 = this;
                           if (!var2) {
                              if (!(Boolean)this.QA.getValue()) {
                                 break label186;
                              }

                              var10002 = this.QP.getValue();
                           }

                           if ((Boolean)var10002) {
                              var38 = a(-28327, -20590);
                              break label187;
                           }
                        }

                        var38 = "";
                     }

                     var16.add(
                        "it may buy "
                           + var36
                           + var38
                           + (this.QP.getValue() ? a(-28362, 14336) : "")
                           + " from /ah on the ground, at most "
                           + ((String)this.QD.getValue()).toLowerCase(Locale.ROOT)
                           + " prices and "
                           + com.larpclient.loader.features.q0.t.T(com.larpclient.loader.features.q0.t.T((String)this.Qm.getValue()))
                           + " this trip"
                     );
                  }

                  var31 = var16.isEmpty();
               }

               if (!var31) {
                  this.y("heads up: " + String.join(a(-28293, 5094), var16) + ".");
               }

               gw.C(
                  this.T(),
                  a(-28291, 23435),
                  new Object[]{
                     s7.W(this.QT, this.Qk),
                     this.Q8.player.blockPosition().toShortString(),
                     s7.N(var15),
                     ((Double)this.q.getValue()).intValue(),
                     var6,
                     this.F(),
                     this.Qt
                  }
               );
               return;
            }

            this.C("turn off " + var4 + " first; one bot runs at a time");
         }
      }
   }

   public void disable(Runnable var1) {
      j var3;
      label31: {
         boolean var2 = com.larpclient.loader.features.q0.a.bP;
         var3 = this;
         label27:
         if (!var2) {
            if (this.v()) {
               var3 = this;
               if (var2) {
                  break label27;
               }

               if (this.Qa) {
                  this.Q4 = a(-28309, -3422);
                  gw.C(this.T(), a(-28318, 2224), new Object[]{this.L, s7.N(this.t), this.Q4});
               }
            }

            var1.run();
            var3 = this;
            if (var2) {
               break label31;
            }

            this.Q2.A();
            this.Qb.B();
            this.J();
            var3 = this;
         }

         if (var3.Qw == null) {
            return;
         }

         this.p(this.Qw);
         var3 = this;
      }

      var3.Qw = null;
   }

   private void J$V() {
      r7.y(this.A);
      this.Q5.D(a(-28342, -19045));
      this.x = 0L;
      this.QV = this.D = 0;
      this.QI.clear();
      this.Qa = false;
      this.Qq = this.R = this.QF = null;
      this.Qt = null;
      this.L = com.larpclient.s7.b.N;
      this.QE = ((j.i)null).E;
      this.v = ((j.g)null).a;
      this.M = this.w = this.p = 0;
      this.Q_ = this.h = this.Qy = -1000;
      this.B = 0;
      this.Q3 = null;
      this.K = null;
      this.QU = this.b = 0;
      this.QJ = null;
      this.Q1 = this.QH = false;
      this.U = Double.MAX_VALUE;
      this.g = 0;
      this.QO = this.QG = this.Qu = -1000;
      this.j = 3;
      this.E = -1000;
      this.u = this.c = 0;
      this.Qc = null;
      this.s = true;
      this.r = false;
      this.a = this.Q6 = false;
      this.QQ = Integer.MIN_VALUE;
      this.H = -1;
      this.n = null;
      this.T = this.QL = this.d = this.P = 0;
      this.Qs = -1000;
      this.Qr = -1000;
      this.Qd = this.QW = null;
      this.QB = 0;
      this.Qn = 0;
      this.t = this.Qz = this.l = 0.0;
      this.f = "";
      this.F.clear();
      this.I.clear();
      this.V.clear();
      this.Q.q();
      this.Q9 = this.Qj = 0;
      this.X = Integer.MIN_VALUE;
      this.QC = -1000;
   }

   private void C(String var1) {
      gw.C(this.T(), a(-28382, 30783), new Object[]{var1});
      this.y("not started, " + var1 + ".");
      com.larpclient.t.i().i(a(-28397, 16583), M(var1), com.larpclient.t.c.m);
      this.p("Not started: " + var1);
      this.Qw = this.V();
      this.G();
   }

   public void tick() {
      j var4 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      this.Qb.i();
      boolean var1 = (var10000 != 0);
      j var2 = this;
      if (!var1) {
         this.a = this.Q6 = false;
         this.r = false;
         if (!this.Qa) {
            return;
         }

         var2 = this;
      }

      if (!var1) {
         label122:
         if (var2.Q8.level == this.Qq) {
            j var3 = this;
            if (!var1) {
               if (this.Q8.player != this.R) {
                  break label122;
               }

               var3 = this;
            }

            if (!var1) {
               if (var3.Q8.level.dimension() != this.Qt) {
                  this.q(false, a(-28346, 30973));
                  return;
               }

               var3 = this;
            }

            label131: {
               if (!var1) {
                  if (!var3.Q8.player.isAlive()) {
                     this.q(false, a(-28391, -30634));
                     return;
                  }

                  this.M++;
                  var4 = this;
                  if (var1) {
                     break label131;
                  }

                  this.QQ = this.Q8.player.tickCount;
                  var3 = this;
               }

               var3.e$V();
               if (qe.q()) {
                  this.p(a(-28413, 32466));
                  return;
               }

               var4 = this;
            }

            if (!var1) {
               if (var4.W()) {
                  this.Q.q();
                  this.p(a(-28386, 8467));
                  return;
               }

               var4 = this;
            }

            label134: {
               label135: {
                  label99:
                  if (!var1) {
                     if ((var4 == 0).i()) {
                        var4 = this;
                        if (var1) {
                           break label99;
                        }

                        if (!this.C()) {
                           var10000 = ((com.larpclient.loader.features.q0.j)null).d.M[this.L.ordinal()];
                           if (var1) {
                              break label135;
                           }

                           switch (var10000) {
                              case 1:
                                 this.Z();
                                 if (!var1) {
                                    break;
                                 }
                              case 2:
                                 this.t();
                                 if (!var1) {
                                    break;
                                 }
                              case 3:
                                 this.o();
                                 if (!var1) {
                                    break;
                                 }
                              case 4:
                                 this.y();
                                 if (!var1) {
                                    break;
                                 }
                              case 5:
                                 this.P();
                                 if (!var1) {
                                    break;
                                 }
                              case 6:
                                 this.k();
                                 if (!var1) {
                                    break;
                                 }
                              case 7:
                                 this.x();
                                 if (!var1) {
                                    break;
                                 }
                              case 8:
                                 this.T();
                                 if (!var1) {
                                    break;
                                 }
                              case 9:
                                 this.c();
                           }
                        }
                     }

                     var4 = this;
                  }

                  if (var1) {
                     break label134;
                  }

                  var10000 = (((var4.v() ? 1 : 0) != 0) ? 1 : 0);
               }

               if (var10000 == 0) {
                  return;
               }

               var4 = this;
            }

            if (!var1) {
               if (!var4.Qa) {
                  return;
               }

               var4 = this;
            }

            var4.f();
            return;
         }

         var2 = this;
      }

      var2.q(false, a(-28344, 14524));
   }

   private boolean W() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      if (this.Q8.isWindowActive() && com.larpclient.loader.features.q0.y.D() == null) {
         boolean var10000 = pk.M(this.Q8.options.keyUp);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = pk.M(this.Q8.options.keyDown);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = pk.M(this.Q8.options.keyLeft);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = pk.M(this.Q8.options.keyRight);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = pk.M(this.Q8.options.keyJump);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   private void O(com.larpclient.s7.b var1) {
      boolean var2;
      com.larpclient.s7.b var10000;
      var2 = com.larpclient.loader.features.q0.a.bP;
      var10000 = var1;
      label82:
      if (!var2) {
         if (var1 == com.larpclient.s7.b.u) {
            var10000 = this.L;
            if (var2) {
               break label82;
            }

            if (this.L != com.larpclient.s7.b.u) {
               this.Qy = -1000;
               this.QU = 0;
            }
         }

         var10000 = var1;
      }

      label75:
      if (!var2) {
         if (var10000 == com.larpclient.s7.b.e) {
            var10000 = this.L;
            if (var2) {
               break label75;
            }

            if (this.L != com.larpclient.s7.b.e) {
               this.v = ((j.g)null).a;
               this.QI.clear();
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         label65:
         if (var10000 == com.larpclient.s7.b.h) {
            this.u = 0;
            this.c++;
            j var3 = this;
            if (!var2) {
               this.Qc = null;
               this.QJ = null;
               this.b = 0;
               this.h = -1000;
               this.B = 0;
               if (this.QE == ((j.i)null).F) {
                  break label65;
               }

               var3 = this;
            }

            var3.QE = ((j.i)null).E;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 == com.larpclient.s7.b.Z) {
            this.c = 0;
         }

         var10000 = var1;
      }

      label57:
      if (!var2) {
         if (var10000 == com.larpclient.s7.b.E) {
            var10000 = this.L;
            if (var2) {
               break label57;
            }

            if (this.L != com.larpclient.s7.b.E) {
               this.U = Double.MAX_VALUE;
               this.g = this.M;
            }
         }

         var10000 = var1;
      }

      if (!var2) {
         if (var10000 != com.larpclient.s7.b.E) {
            this.QH = false;
         }

         var10000 = var1;
      }

      if (var10000 != this.L) {
         gw.C(this.T(), a(-28313, -23058), new Object[]{this.L, var1, this.Q8.player.blockPosition().toShortString(), s7.N(this.E$D()), this.QE});
      }

      this.L = var1;
      this.w = this.M;
   }

   private int R$I() {
      return this.M - this.w;
   }

   private void Z() {
      int var7 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.Q8.player.isInWater()) {
            this.n();
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.R$Z()) {
            this.O(com.larpclient.s7.b.Q);
            return;
         }

         var10000 = this;
      }

      label104: {
         if (!var1) {
            if (!var10000.Q8.player.onGround()) {
               this.p(a(-28239, -10181));
               return;
            }

            var10000 = this;
            if (var1) {
               break label104;
            }

            this.p(a(-28376, 14948));
            var10000 = this;
         }

         if (!var10000.l()) {
            var10000 = this;
            if (!var1) {
               if (this.a()) {
                  return;
               }

               var10000 = this;
            }

            var10000.q(false, a(-28411, -2359));
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.E$D() <= 30.0) {
            this.QE = ((j.i)null).E;
            this.O(com.larpclient.s7.b.K);
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.R() < 4) {
            return;
         }

         var10000 = this;
      }

      j.g var2 = var10000.l(true);
      if (!var1) {
         if (var2 == ((j.g)null).a) {
            var10000 = this;
            if (!var1) {
               if (r7.H(this.Q8.player) == 0) {
                  this.q(false, this.u$String());
                  return;
               }

               var10000 = this;
            }

            label107: {
               int var3 = var10000.F();
               var7 = var3;
               label82:
               if (!var1) {
                  if (var3 >= 0) {
                     var7 = var3;
                     if (var1) {
                        break label82;
                     }

                     if (var3 < 30) {
                        this.q(false, a(-28378, 29327));
                        return;
                     }
                  }

                  var10000 = this;
                  if (var1) {
                     break label107;
                  }

                  var7 = this.c;
               }

               if (var7 >= 6) {
                  this.q(false, a(-28230, -11265));
                  return;
               }

               this.QE = ((j.i)null).E;
               var10000 = this;
            }

            var10000.O(com.larpclient.s7.b.h);
            return;
         }

         this.QE = ((j.i)null).X;
         this.O(com.larpclient.s7.b.e);
      }
   }

   private void t() {


      float var8 = 0;
      java.lang.String var10 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.Q8.player.isInWater()) {
            this.n();
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.R$Z()) {
            this.O(com.larpclient.s7.b.Q);
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.l()) {
            this.O(com.larpclient.s7.b.N);
            return;
         }

         var10000 = this;
      }

      label155: {
         if (!var1) {
            if (!var10000.Qb.U()) {
               this.O(com.larpclient.s7.b.N);
               return;
            }

            var10000 = this;
            if (var1) {
               break label155;
            }

            this.p(a(-28304, 9861));
            var10000 = this;
         }

         if (var10000.Q8.player.onGround()) {
            label158: {
               label159: {
                  int var5 = this.M;
                  if (!var1) {
                     if (this.M - this.E < 14) {
                        return;
                     }

                     var10000 = this;
                     if (var1) {
                        break label159;
                     }

                     var5 = this.u;
                  }

                  if (var5 >= 5) {
                     this.q(false, a(-28300, -21254));
                     return;
                  }

                  var10000 = this;
                  if (var1) {
                     break label158;
                  }

                  this.s = this.D(16);
                  var10000 = this;
               }

               if (!var10000.s) {
                  var10000 = this;
                  if (var1) {
                     break label158;
                  }

                  this.Qc = this.t$Float();
                  if (this.Qc == null) {
                     this.q(false, a(-28349, 23176));
                     return;
                  }
               }

               var10000 = this;
            }

            label104: {
               if (!var1) {
                  if (var10000.s) {
                     var8 = this.Q8.player.getYRot();
                     break label104;
                  }

                  var10000 = this;
               }

               var8 = var10000.Qc;
            }

            float var2 = var8;
            float var3 = this.s ? -88.0F : -35.0F;
            this.J(var2, var3);
            this.Qb.I(3);
            float var9 = Math.abs(Mth.wrapDegrees(var2 - this.Q8.player.getYRot()));
            if (!var1) {
               if (!(var9 <= 10.0F)) {
                  return;
               }

               var9 = Math.abs(var3 - this.Q8.player.getXRot());
            }

            if (var9 <= 10.0F) {
               String var14;
               String var10001;
               Object[] var10002;
               Object[] var10003;
               byte var10004;
               label90: {
                  this.Qb.V();
                  this.E = this.M;
                  this.u++;
                  var10 = this.T();
                  var10001 = a(-28354, -3123);
                  var10002 = new Object[2];
                  var10003 = var10002;
                  var10004 = 0;
                  int var10005 = this.u;
                  if (!var1) {
                     var10002[0] = this.u;
                     var10003 = var10002;
                     var10004 = 1;
                     if (this.s) {
                        var14 = a(-28325, 20976);
                        break label90;
                     }

                     var10005 = (int)var2;
                  }

                  var14 = "toward open sky at yaw " + var10005;
               }

               var10003[var10004] = var14;
               gw.a(var10, var10001, var10002);
            }

            return;
         }

         var10000 = this;
      }

      float var13;
      label141: {
         j var12 = this;
         if (!var1) {
            if (this.s) {
               var13 = this.Q8.player.getYRot();
               break label141;
            }

            var12 = this;
         }

         var13 = var12.Qc;
      }

      var10000.J(var13, this.s ? -88.0F : -35.0F);
      var10000 = this;
      if (!var1) {
         if (!(this.Q8.player.getDeltaMovement().y < 0.12)) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.M - this.E < 2) {
            return;
         }

         var10000 = this;
      }

      var10000.I();
   }

   private void I() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.M - this.E >= 2) {
            this.Qb.V();
            this.E = this.M;
            if (!var1) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.Qb.D();
   }

   private void o() {
      byte var9 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!this.H()) {
            return;
         }

         var10000 = this;
      }

      double var2 = var10000.E$D();
      var10000 = this;
      if (!var1) {
         this.y.j = this.j(var2);
         if (this.Q$Z()) {
            return;
         }

         var10000 = this;
      }

      double var4 = var10000.Q8.player.getY();
      byte var6 = this.V();
      var10000 = this;
      double var10001 = this.y.j / 10.0;
      if (!var1) {
         this.p("Climbing to " + (int)(Math.round(var10001) * 10L));
         label66:
         if (!(var4 >= this.y.j - 15.0)) {
            var9 = var6;
            label72:
            if (!var1) {
               if (var6 == 0) {
                  var9 = this.R();
                  if (var1) {
                     break label72;
                  }

                  if (var9 > 600) {
                     break label66;
                  }
               }

               var9 = var6;
            }

            label87: {
               if (!var1) {
                  if (var9 == 0) {
                     this.V(this.QT, this.Qk, Double.NaN, true);
                     return;
                  }

                  var10000 = this;
                  if (var1) {
                     break label87;
                  }

                  this.J(this.Q8.player.getYRot(), -80.0F);
                  var9 = this.T();
               }

               if (var9 == 0) {
                  return;
               }

               var10000 = this;
            }

            if (!var1) {
               if (!(var10000.Q8.player.getXRot() < -60.0F)) {
                  return;
               }

               var10000 = this;
            }

            var10000.i();
            return;
         }

         var10000 = this;
         var10001 = var2;
      }

      var10000.O(var10001 <= this.y() ? com.larpclient.s7.b.E : com.larpclient.s7.b.Z);
   }

   private void y() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!this.H()) {
            return;
         }

         var10000 = this;
      }

      double var2 = var10000.E$D();
      this.y.j = this.j(var2);
      byte var4 = this.Q();
      if (!var1) {
         if (var4 != 0) {
            return;
         }

         double var5;
         var4 = (byte)((var5 = var2 - this.y()) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1));
      }

      if (var4 <= 0) {
         this.QE = ((j.i)null).E;
         this.QJ = null;
         this.b = 0;
         this.O(com.larpclient.s7.b.E);
      } else {
         this.p("Flying to " + s7.W(this.QT, this.Qk).replace(" ", a(-28231, 9807)));
         this.W$V();
         this.V(this.QT, this.Qk, Double.NaN, true);
      }
   }

   private void P() {
      double var21 = 0;
      double var23 = 0;
      double var25 = 0;
      int var28 = 0;
      int var31 = 0;
      double var37 = 0;
      int var34 = 0;
      double var29 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!this.H()) {
            return;
         }

         var10000 = this;
      }

      label274:
      if (!var1) {
         if (var10000.QE == ((j.i)null).E) {
            var10000 = this;
            if (var1) {
               break label274;
            }

            if (this.Q$Z()) {
               return;
            }
         }

         var10000 = this;
      }

      int var2 = var10000.QE != ((j.i)null).E ? 1 : 0;
      var10000 = this;
      if (!var1) {
         if (this.QJ == null) {
            int var20 = this.M;
            int var10001 = this.h;
            if (!var1) {
               var20 = this.M - this.h;
               var10001 = var2 != 0 ? 10 : 20;
            }

            if (var20 >= var10001) {
               this.R((var2 != 0));
            }
         }

         var10000 = this;
      }

      label266: {
         if (!var1) {
            if (var10000.QJ != null) {
               var21 = this.QJ.x;
               break label266;
            }

            var10000 = this;
         }

         var21 = var10000.QT;
      }

      double var3;
      label260: {
         var3 = var21;
         var10000 = this;
         if (!var1) {
            if (this.QJ != null) {
               var23 = this.QJ.z;
               break label260;
            }

            var10000 = this;
         }

         var23 = var10000.Qk;
      }

      double var5;
      label254: {
         var5 = var23;
         var10000 = this;
         if (!var1) {
            if (this.QJ != null) {
               var25 = this.QJ.y;
               break label254;
            }

            var10000 = this;
         }

         var25 = var10000.t(var3, var5);
      }

      double var7;
      double var9;
      double var11;
      String var36;
      label248: {
         var7 = var25;
         var9 = Math.hypot(var3 - this.Q8.player.getX(), var5 - this.Q8.player.getZ());
         var11 = this.Q8.player.getY() - var7;
         this.y.j = this.j(this.E$D());
         j.i var35 = this.QE;
         if (!var1) {
            if (this.QE == ((j.i)null).E) {
               var36 = this.QJ == null ? a(-28351, -27604) : a(-28407, 23836);
               break label248;
            }

            var35 = this.QE;
         }

         var36 = var35 == ((j.i)null).X ? a(-28393, -21869) : a(-28328, -16086);
      }

      this.p(var36);
      var10000 = this;
      label242:
      if (!var1) {
         if (this.QJ == null) {
            var10000 = this;
            if (var1) {
               break label242;
            }

            if (this.QE != ((j.i)null).E) {
               int var10004;
               var10004 = var2;
               label147:
               if (!var1) {
                  if (var2 != 0) {
                     var10004 = r7.H(this.Q8.player);
                     if (var1) {
                        break label147;
                     }

                     if (var10004 <= 3) {
                        var10004 = 0;
                        break label147;
                     }
                  }

                  var10004 = 1;
               }

               this.V(this.QT, this.Qk, Double.NaN, (var10004 != 0));
               return;
            }
         }

         var10000 = this;
      }

      label235: {
         if (var10000.QJ != null) {
            label278: {
               label231: {
                  double var39;
                  int var27 = (var39 = var11 - (this.U - 3.0)) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                  if (!var1) {
                     if (var27 < 0) {
                        this.U = var11;
                        this.g = this.M;
                        if (!var1) {
                           break label231;
                        }
                     }

                     var28 = this.M;
                     if (var1) {
                        break label278;
                     }

                     var27 = this.M - this.g;
                  }

                  if (var27 > 700) {
                     this.D(com.larpclient.t.c.L, a(-28355, 28704));
                     this.K();
                     this.g = this.M;
                     return;
                  }
               }

               var29 = var9;
               if (var1) {
                  break label235;
               }

               double var40;
               var28 = (var40 = var9 - 50.0) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
            }

            if (var28 <= 0) {
               var29 = var11;
               if (var1) {
                  break label235;
               }

               if (var11 <= 28.0) {
                  var29 = var11;
                  if (var1) {
                     break label235;
                  }

                  if (var11 >= -1.0) {
                     this.O(com.larpclient.s7.b.u);
                     return;
                  }
               }
            }
         }

         var29 = var7 + 14.0 + Math.max(0.0, var9 - 45.0) * 0.095;
      }

      label280: {
         double var15;
         label281: {
            label295: {
               label283: {
                  double var13 = var29;
                  var15 = this.Q8.player.getY() - var13;
                  var10000 = this;
                  if (!var1) {
                     if (!this.QH) {
                        double var41;
                        var31 = (var41 = var9 - 170.0) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                        if (var1) {
                           break label283;
                        }

                        if (var31 < 0) {
                           double var42;
                           var31 = (var42 = var11 - 32.0) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                           if (var1) {
                              break label283;
                           }

                           label192:
                           if (var31 > 0) {
                              label285: {
                                 double var32 = var15;
                                 if (!var1) {
                                    if (var15 > 22.0) {
                                       break label285;
                                    }

                                    var32 = var9;
                                 }

                                 double var43;
                                 var31 = (var43 = var32 - 60.0) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                                 if (var1) {
                                    break label283;
                                 }

                                 if (var31 >= 0) {
                                    break label192;
                                 }
                              }

                              this.QH = true;
                              gw.a(this.T(), a(-28332, 18450), new Object[]{(int)var15, (int)var9});
                           }
                        }
                     }

                     var10000 = this;
                  }

                  if (var1) {
                     break label295;
                  }

                  var31 = (var10000.QH ? 1 : 0);
               }

               label163:
               if (var31 != 0) {
                  label287: {
                     double var33 = var11;
                     if (!var1) {
                        if (var11 <= 26.0) {
                           break label287;
                        }

                        var33 = var15;
                     }

                     label172: {
                        if (!var1) {
                           if (var33 < 8.0) {
                              var33 = var9;
                              var37 = 60.0;
                              if (var1) {
                                 break label172;
                              }

                              if (var9 >= 60.0) {
                                 break label287;
                              }
                           }

                           var33 = var9;
                        }

                        var37 = 260.0;
                     }

                     double var44;
                     var34 = (var44 = var33 - var37) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                     if (var1) {
                        break label281;
                     }

                     if (var34 <= 0) {
                        break label163;
                     }
                  }

                  this.QH = false;
               }

               var10000 = this;
            }

            if (var1) {
               break label280;
            }

            var34 = (var10000.QH ? 1 : 0);
         }

         if (var34 != 0) {
            double var17 = Math.atan2(this.Q8.player.getZ() - var5, this.Q8.player.getX() - var3) + Math.toRadians(55.0);
            double var38 = var15;
            if (!var1) {
               var38 = var15 > 40.0 ? 3.0 : 1.9;
            }

            this.y.P = var38;
            this.V(var3 + Math.cos(var17) * 42.0, var5 + Math.sin(var17) * 42.0, var7, true);
            if (!var1) {
               return;
            }
         }

         this.y.P = 1.45;
         var10000 = this;
      }

      var10000.V(var3, var5, var7, true);
   }

   private void k() {
      j var15 = null;
      boolean var1;
      j var6;
      label157: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         LocalPlayer var10000 = this.Q8.player;
         if (!var1) {
            if (this.Q8.player.isInWater()) {
               var6 = this;
               if (!var1) {
                  if (this.Q8.player.isUnderWater()) {
                     this.Q6 = true;
                     if (!var1) {
                        return;
                     }
                  }

                  var6 = this;
               }

               var6.v();
               return;
            }

            var6 = this;
            if (var1) {
               break label157;
            }

            var10000 = this.Q8.player;
         }

         if (var10000.onGround()) {
            var6 = this;
            if (var1) {
               break label157;
            }

            if (!this.R$Z()) {
               this.v$V();
               return;
            }
         }

         var6 = this;
      }

      if (!var1) {
         if (!var6.R$Z()) {
            label159: {
               this.p(a(-28238, -14793));
               LocalPlayer var12 = this.Q8.player;
               if (!var1) {
                  if (!(this.Q8.player.getDeltaMovement().y < -0.3)) {
                     return;
                  }

                  var6 = this;
                  if (var1) {
                     break label159;
                  }

                  var12 = this.Q8.player;
               }

               if (var12.hasEffect(MobEffects.LEVITATION)) {
                  return;
               }

               var6 = this;
            }

            var6.I();
            return;
         }

         var6 = this;
      }

      if (!var1) {
         if (var6.QJ == null) {
            this.O(com.larpclient.s7.b.E);
            return;
         }

         var6 = this;
      }

      label161: {
         double var2;
         double var4;
         label138: {
            label162: {
               var2 = Math.hypot(var6.QJ.x - this.Q8.player.getX(), this.QJ.z - this.Q8.player.getZ());
               var4 = this.Q8.player.getY() - this.QJ.y;
               double var19;
               int var7 = (var19 = var4 - -4.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
               if (!var1) {
                  if (var7 < 0) {
                     break label162;
                  }

                  var6 = this;
                  if (var1) {
                     break label138;
                  }

                  var7 = this.R$I();
               }

               if (var7 <= 700) {
                  var6 = this;
                  if (var1) {
                     break label138;
                  }

                  label108:
                  if (this.QU <= 24) {
                     label133: {
                        int var16;
                        label132: {
                           label164: {
                              label165: {
                                 double var20;
                                 int var9 = (var20 = var2 - 90.0) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
                                 if (!var1) {
                                    if (var9 > 0) {
                                       break label108;
                                    }

                                    var6 = this;
                                    var16 = (int)var2;
                                    if (var1) {
                                       break label165;
                                    }

                                    this.p("Landing (" + var16 + " blocks out, " + (int)Math.max(0.0, var4) + " up)");
                                    var9 = this.M - this.Qy;
                                 }

                                 if (var9 < 2) {
                                    var6 = this;
                                    if (var1) {
                                       break label161;
                                    }

                                    if (this.K != null) {
                                       break label133;
                                    }
                                 }

                                 var6 = this;
                                 var15 = this;
                                 if (var1) {
                                    break label164;
                                 }

                                 this.Qy = this.M;
                                 this.D();
                                 this.K = this.J.h(this::U, this::M, this.N, this.QJ.x, this.QJ.y, this.QJ.z, this.u(), this.N());
                                 var6 = this;
                                 double var21;
                                 var16 = (var21 = this.K.cost() - 900.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                              }

                              if (var16 < 0) {
                                 var16 = 0;
                                 break label132;
                              }

                              var15 = this;
                           }

                           var16 = var15.QU + 1;
                        }

                        var6.QU = var16;
                     }

                     var6 = this;
                     break label161;
                  }
               }
            }

            var6 = this;
         }

         String var18;
         label97: {
            double var17 = var4;
            if (!var1) {
               if (var4 < -4.0) {
                  var18 = a(-28416, 32683);
                  break label97;
               }

               var17 = var2;
            }

            var18 = var17 > 90.0 ? a(-28370, 26159) : a(-28314, 19757);
         }

         var6.W(var18);
         return;
      }

      var6.J(this.K.yaw(), this.K.pitch());
   }

   private void v$V() {
      double var7 = 0;
      double var9 = 0;
      label116: {
         j var12;
         label99: {
            boolean var1 = com.larpclient.loader.features.q0.a.bP;
            j.i var10000 = this.QE;
            if (!var1) {
               if (this.QE == ((j.i)null).E) {
                  label89: {
                     var12 = this;
                     if (!var1) {
                        if (this.QJ == null) {
                           var7 = Double.MAX_VALUE;
                           break label89;
                        }

                        var12 = this;
                     }

                     var7 = Math.hypot(var12.QJ.x - this.QT, this.QJ.z - this.Qk);
                  }

                  double var2;
                  label83: {
                     var2 = var7;
                     var12 = this;
                     if (!var1) {
                        if (this.QJ == null) {
                           var9 = Double.MAX_VALUE;
                           break label83;
                        }

                        var12 = this;
                     }

                     var9 = Math.hypot(var12.QJ.x - this.Q8.player.getX(), this.QJ.z - this.Q8.player.getZ());
                  }

                  double var4 = var9;
                  if (var1) {
                     return;
                  }

                  if (this.E$D() <= 72.0) {
                     break label116;
                  }

                  label102: {
                     label103: {
                        double var10 = var4;
                        if (!var1) {
                           if (var4 <= 25.0) {
                              break label116;
                           }

                           var12 = this;
                           if (var1) {
                              break label103;
                           }

                           var10 = this.E$D();
                        }

                        if (var10 <= var2 + 20.0) {
                           break label116;
                        }

                        gw.C(this.T(), a(-28312, 20492), new Object[]{s7.N(var4)});
                        if (var1) {
                           break label102;
                        }

                        var12 = this;
                     }

                     if (var12.QJ != null) {
                        this.K();
                     }

                     this.O(com.larpclient.s7.b.N);
                  }

                  if (!var1) {
                     return;
                  }
               }

               var12 = this;
               if (var1) {
                  break label99;
               }

               var10000 = this.QE;
            }

            if (var10000 == ((j.i)null).F) {
               var12 = this;
               if (!var1) {
                  if (this.E$D() <= 72.0) {
                     gw.C(this.T(), a(-28311, 5883), new Object[]{this.f});
                     this.O(com.larpclient.s7.b.K);
                     if (!var1) {
                        return;
                     }
                  }

                  var12 = this;
               }

               var12.O(com.larpclient.s7.b.r);
               if (!var1) {
                  return;
               }
            }

            var12 = this;
         }

         var12.O(com.larpclient.s7.b.e);
         return;
      }

      this.O(com.larpclient.s7.b.K);
   }

   private void W(String var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.b++;
      boolean var2 = var10000;
      j var3 = this;
      if (!var2) {
         this.D(com.larpclient.t.c.L, "Go-around (" + var1 + ")");
         if (this.b >= 4) {
            this.K();
            this.b = 0;
         }

         var3 = this;
      }

      var3.O(com.larpclient.s7.b.E);
   }

   private void x() {
      int var14 = 0;
      int var18 = 0;
      boolean var8 = false;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.Q8.player.isInWater()) {
            this.n();
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.R$Z()) {
            this.O(com.larpclient.s7.b.u);
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.Q8.player.onGround()) {
            this.p(a(-28360, 29950));
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.k$Z()) {
            label160: {
               label159: {
                  label226: {
                     this.Q2.W();
                     var10000 = this;
                     if (!var1) {
                        this.Q5.D(a(-28226, 31650));
                        if (r7.H(this.Q8.player) < 2) {
                           break label226;
                        }

                        var10000 = this;
                     }

                     if (!var1) {
                        if (!var10000.l()) {
                           break label226;
                        }

                        var10000 = this;
                     }

                     var18 = var10000.F();
                     if (var1) {
                        break label160;
                     }

                     if (var18 < 0) {
                        break label159;
                     }

                     var18 = this.F();
                     if (var1) {
                        break label160;
                     }

                     if (var18 >= 30) {
                        break label159;
                     }
                  }

                  var18 = 0;
                  break label160;
               }

               var18 = 1;
            }

            label138: {
               int var4 = var18;
               if (!var1) {
                  if (var4 == 0) {
                     break label138;
                  }

                  this.D(com.larpclient.t.c.m, a(-28401, 7414));
                  this.F.add(this.Q8.player.position());
                  this.O(com.larpclient.s7.b.h);
               }

               if (!var1) {
                  return;
               }
            }

            this.q(false, a(-28365, -3571));
            return;
         }

         var10000 = this;
      }

      label218: {
         label217: {
            label227: {
               j.g var5 = var10000.v;
               if (!var1) {
                  if (var10000.v == ((j.g)null).a) {
                     var10000 = this;
                     if (!var1) {
                        this.v = this.l(false);
                        this.p = this.M;
                        if (this.v == ((j.g)null).a) {
                           var10000 = this;
                           if (!var1) {
                              if (!this.l()) {
                                 var10000 = this;
                                 if (!var1) {
                                    if (this.a()) {
                                       return;
                                    }

                                    var10000 = this;
                                 }

                                 var10000.q(false, a(-28396, -8474));
                                 return;
                              }

                              var10000 = this;
                           }

                           if (!var1) {
                              if (r7.H(var10000.Q8.player) == 0) {
                                 this.q(false, this.u$String());
                                 return;
                              }

                              var10000 = this;
                           }

                           label230: {
                              int var3 = var10000.F();
                              var14 = var3;
                              label174:
                              if (!var1) {
                                 if (var3 >= 0) {
                                    var14 = var3;
                                    if (var1) {
                                       break label174;
                                    }

                                    if (var3 < 40) {
                                       this.q(false, a(-28307, 26552));
                                       return;
                                    }
                                 }

                                 var10000 = this;
                                 if (var1) {
                                    break label230;
                                 }

                                 double var19;
                                 var14 = (var19 = this.E$D() - 30.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
                              }

                              if (var14 <= 0) {
                                 this.QE = ((j.i)null).E;
                                 this.O(com.larpclient.s7.b.K);
                                 return;
                              }

                              this.QE = ((j.i)null).E;
                              this.D(com.larpclient.t.c.O, "Stop done: " + r7.H(this.Q8.player) + " rockets, " + this.w() + " XP bottles");
                              var10000 = this;
                           }

                           var10000.O(com.larpclient.s7.b.h);
                           return;
                        }

                        var10000 = this;
                     }

                     gw.C(var10000.T(), a(-28333, -5668), new Object[]{this.v});
                  }

                  var10000 = this;
                  if (var1) {
                     break label227;
                  }

                  var5 = this.v;
               }

               if (var5 == ((j.g)null).T) {
                  break label217;
               }

               var10000 = this;
            }

            if (var10000.v != ((j.g)null).N) {
               var8 = false;
               break label218;
            }
         }

         var8 = true;
      }

      boolean var2 = var8;
      int var9 = this.M;
      int var10001 = this.p;
      if (!var1) {
         var9 = this.M - this.p;
         var10001 = var2 ? 3600 : 400;
      }

      if (var9 > var10001) {
         var10000 = this;
         if (!var1) {
            gw.C(this.T(), a(-28398, -17318), new Object[]{this.v});
            if (var2) {
               this.Q5.D(a(-28373, 273));
               this.QI.add(this.v == ((j.g)null).T ? t$k.I : t$k.E);
            }

            var10000 = this;
         }

         var10000.m();
      } else {
         var10000 = this;
         if (!var1) {
            switch (this.v) {
               case F:
                  this.p(a(-28308, 15219));
                  if (!var1) {
                     if (this.Q2.G(4)) {
                        return;
                     }

                     this.m();
                  }

                  if (!var1) {
                     return;
                  }
               case j:
                  this.Y();
                  if (!var1) {
                     return;
                  }
               case g:
                  var10000 = this;
                  if (!var1) {
                     this.p(a(-28290, 3333));
                     if (this.a()) {
                        return;
                     }

                     var10000 = this;
                  }

                  var10000.m();
                  if (!var1) {
                     return;
                  }
               case T:
                  this.L(t$k.I);
                  if (!var1) {
                     return;
                  }
               case N:
                  this.L(t$k.E);
                  if (!var1) {
                     return;
                  }
               default:
                  var10000 = this;
            }
         }

         var10000.v = ((j.g)null).a;
      }
   }

   private void m() {
      this.Q2.W();
      this.v = ((j.g)null).a;
   }

   private boolean Q(t$k var1) {

      j var6 = null;
      boolean var2;
      Boolean var4;
      label50: {
         var2 = com.larpclient.loader.features.q0.a.bP;
         var4 = var1;
         if (!var2) {
            if (var1 == t$k.I) {
               var4 = (Boolean)this.QA.getValue();
               break label50;
            }

            var4 = (Boolean)this.QP.getValue();
         }

         var4 = var4;
      }

      label54: {
         boolean var3 = var4;
         boolean var5 = var3;
         if (!var2) {
            if (!var3) {
               return false;
            }

            var6 = this;
            if (var2) {
               break label54;
            }

            var5 = this.QI.contains(var1);
         }

         if (var5) {
            return false;
         }

         var6 = this;
      }

      if (!var2) {
         if (var6.Qo) {
            return false;
         }

         var6 = this;
      }

      long var8;
      int var7 = (var8 = var6.v$J() - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
      return (boolean)(var2 ? (var7 != 0) : var7 > 0);
   }

   private long v$J() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      long var2 = com.larpclient.loader.features.q0.t.T((String)this.Qm.getValue());
      boolean var1 = var10000;
      long var4 = var2;
      if (!var1) {
         if (var2 < 0L) {
            return Long.MAX_VALUE;
         }

         var4 = 0L;
      }

      return Math.max(var4, var2 - this.x);
   }

   private int r() {
      return ((Double)this.k.getValue()).intValue() * 64;
   }

   private int i() {
      return ((Double)this.C.getValue()).intValue() * 64;
   }

   private void L(t$k var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var3 = var1 == t$k.I ? 1 : 0;
      j var10000 = this;
      if (!var2) {
         if (!this.Q5.s()) {
            int var14 = var3;
            if (!var2) {
               var14 = var3 != 0 ? r7.H(this.Q8.player) : this.w();
            }

            int var8 = var14;
            int var15 = var3;
            if (!var2) {
               var15 = var3 != 0 ? this.r() : this.i();
            }

            int var9 = var15 - var8;
            if (!var2) {
               if (var9 > 0) {
                  long var6 = this.v$J();
                  v var16 = this.Q5;
                  long var10003 = com.larpclient.loader.features.q0.t.I((String)this.QD.getValue(), var1);
                  long var17 = var6;
                  if (!var2) {
                     var17 = var6 == Long.MAX_VALUE ? -1L : var6;
                  }

                  var16.n(var1, var9, var10003, var17);
                  this.p("Buying " + (var3 != 0 ? a(-28336, -13129) : a(-28229, -22892)) + " on /ah");
                  return;
               }

               this.m();
            }

            return;
         }

         var10000 = this;
      }

      v.d var4;
      label128: {
         label137: {
            var4 = var10000.Q5.v();
            this.p("Buying " + (var3 != 0 ? a(-28336, -13129) : a(-28229, -22892)) + " on /ah: " + this.Q5.W() + " so far");
            if (!var2) {
               if (var4 == v.d.t) {
                  return;
               }

               var10000 = this;
               if (var2) {
                  break label137;
               }

               this.x = this.x + this.Q5.X();
            }

            if (var3 != 0) {
               this.QV = this.QV + this.Q5.W();
               if (!var2) {
                  break label128;
               }
            }

            var10000 = this;
         }

         var10000.D = var10000.D + this.Q5.W();
      }

      int var11 = (this.Q5.L() ? 1 : 0);
      if (!var2) {
         if (var11 != 0) {
            this.Qo = true;
         }

         var11 = var3;
      }

      String var5;
      label139: {
         var5 = var11 != 0 ? a(-28336, -13129) : a(-28229, -22892);
         var10000 = this;
         if (!var2) {
            if (this.Q5.W() <= 0) {
               break label139;
            }

            var10000 = this;
         }

         String var18;
         com.larpclient.t.c var10001;
         int var10002;
         String var10004;
         label107: {
            var10001 = com.larpclient.t.c.O;
            var10002 = this.Q5.W();
            var10004 = com.larpclient.loader.features.q0.t.T(this.Q5.X());
            v var10005 = this.Q5;
            if (!var2) {
               if (this.Q5.q().isEmpty()) {
                  var18 = "";
                  break label107;
               }

               var10005 = this.Q5;
            }

            var18 = " (" + var10005.q() + ")";
         }

         var10000.D(var10001, "Bought " + var10002 + " " + var5 + " for " + var10004 + var18);
      }

      label101: {
         label100: {
            if (var4 != v.d.h) {
               var10000 = this;
               if (var2) {
                  break label100;
               }

               if (this.Q5.q().isEmpty()) {
                  break label101;
               }
            }

            var10000 = this;
         }

         var10000.QI.add(var1);
      }

      if (var4 == v.d.h) {
         this.D(com.larpclient.t.c.m, "Could not buy " + var5 + ": " + this.Q5.q());
      }

      this.m();
   }

   private j.g l(boolean var1) {
      j var10 = null;
      byte var11 = 0;
      j var15 = null;
      boolean var2;
      int var10000;
      label204: {
         label203: {
            label207: {
               LocalPlayer var3 = this.Q8.player;
               var2 = com.larpclient.loader.features.q0.a.bP;
               var10000 = var3.getFoodData().getFoodLevel();
               if (!var2) {
                  if (var10000 > 10) {
                     float var16;
                     var10000 = (var16 = var3.getHealth() - 15.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
                     if (var2) {
                        break label204;
                     }

                     if (var10000 >= 0) {
                        break label207;
                     }

                     var10000 = var3.getFoodData().getFoodLevel();
                     if (var2) {
                        break label204;
                     }

                     if (var10000 >= 20) {
                        break label207;
                     }
                  }

                  var10000 = com.larpclient.loader.features.q0.u.J(var0 -> var0.get(DataComponents.FOOD) != null);
               }

               if (var2) {
                  break label204;
               }

               if (var10000 >= 0) {
                  var10 = this;
                  if (var2) {
                     break label203;
                  }

                  if (this.L()) {
                     return ((j.g)null).F;
                  }
               }
            }

            var10 = this;
         }

         var10000 = var10.F();
      }

      int var4;
      int var5;
      byte var6;
      label182: {
         label209: {
            var4 = var10000;
            var5 = this.N();
            var6 = (byte)(this.q() ? 1 : 0);
            var11 = var6;
            if (!var2) {
               if (var6 == 0) {
                  break label209;
               }

               var11 = (byte)((byte)(this.Q(t$k.E) ? 1 : 0) ? 1 : 0);
            }

            if (var2) {
               break label182;
            }

            if (var11 != 0) {
               var11 = 1;
               break label182;
            }
         }

         var11 = 0;
      }

      byte var7;
      var7 = var11;
      var10000 = var4;
      label171:
      if (!var2) {
         if (var4 >= 0) {
            var10000 = var4;
            if (var2) {
               break label171;
            }

            label167:
            if (var4 <= this.m()) {
               var10000 = var6;
               if (!var2) {
                  if (var6 != 0) {
                     var10000 = this.w();
                     if (var2) {
                        break label171;
                     }

                     if (var10000 > 0) {
                        break label167;
                     }

                     var10000 = var7;
                     if (var2) {
                        break label171;
                     }

                     if (var7 != 0) {
                        break label167;
                     }
                  }

                  var10000 = this.X();
               }

               if (var2) {
                  break label171;
               }

               if (var10000 >= 0) {
                  return ((j.g)null).g;
               }
            }
         }

         var10000 = var6;
      }

      label149: {
         label212: {
            if (!var2) {
               if (var10000 == 0) {
                  break label212;
               }

               var10000 = var4;
            }

            if (!var2) {
               if (var10000 < 0) {
                  break label212;
               }

               var10000 = var4;
            }

            double var17;
            var10000 = (var17 = var10000 - var5 * (var1 ? 0.9 : 0.97)) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            if (var2) {
               break label149;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label149;
            }
         }

         var10000 = 0;
      }

      int var9;
      int var8 = var10000;
      var9 = r7.H(this.Q8.player);
      var10000 = var8;
      label132:
      if (!var2) {
         if (var8 != 0) {
            var10000 = this.w();
            if (var2) {
               break label132;
            }

            if (var10000 == 0) {
               var10000 = var7;
               if (var2) {
                  break label132;
               }

               if (var7 != 0) {
                  return ((j.g)null).N;
               }
            }
         }

         var10000 = var8;
      }

      if (!var2) {
         label120: {
            if (var10000 != 0) {
               var15 = this;
               if (var2) {
                  break label120;
               }

               if (this.w() > 0) {
                  return ((j.g)null).j;
               }
            }

            var15 = this;
         }

         double var18;
         var10000 = (var18 = var15.E$D() - 1500.0) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
      }

      label114:
      if (!var2) {
         if (var10000 < 0) {
            var10000 = var9;
            if (var2) {
               break label114;
            }

            if (var9 >= 4) {
               return ((j.g)null).a;
            }
         }

         var10000 = var9;
      }

      label107:
      if (!var2) {
         if (var10000 < this.r() / 2) {
            var10000 = (this.Q(t$k.I) ? 1 : 0);
            if (var2) {
               break label107;
            }

            if (var10000 != 0) {
               return ((j.g)null).T;
            }
         }

         var10000 = var7;
      }

      if (!var2) {
         if (var10000 == 0) {
            return ((j.g)null).a;
         }

         var10000 = this.w();
      }

      return var10000 < this.i() / 2 ? ((j.g)null).N : ((j.g)null).a;
   }

   private boolean L() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      boolean var10000 = this.Q8.player.isUsingItem();
      if (!var1) {
         var10000 = !var10000 || this.Q8.player.getUseItem().get(DataComponents.FOOD) != null;
      }

      return var10000;
   }

   private void Y$V() {
      int var5;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var2 = this.F();
      boolean var1 = (var10000 != 0);
      int var3 = this.N();
      ItemStack var4 = this.Q8.player.getItemBySlot(EquipmentSlot.CHEST);
      var5 = var2;
      label42:
      if (!var1) {
         if (var2 >= 0) {
            var5 = (var4.isDamaged() ? 1 : 0);
            if (var1) {
               break label42;
            }

            label46:
            if (var5 != 0) {
               label80: {
                  label81: {
                     label82: {
                        j var10001;
                        label83: {
                           var10000 = var2;
                           if (!var1) {
                              if (var2 >= var3) {
                                 break label46;
                              }

                              var10000 = this.M;
                              var10001 = this;
                              if (var1) {
                                 break label83;
                              }

                              var10000 = this.M - this.p;
                           }

                           if (var10000 < 2) {
                              this.T = var2;
                              this.QL = this.M;
                           }

                           var10000 = var2;
                           if (var1) {
                              break label82;
                           }

                           var10001 = this;
                        }

                        if (var10000 > var10001.T) {
                           this.T = var2;
                           this.QL = this.M;
                        }

                        var10000 = this.M;
                        if (var1) {
                           break label81;
                        }

                        var10000 = this.M - this.QL;
                     }

                     if (var10000 > 200) {
                        this.d++;
                        this.D(com.larpclient.t.c.m, a(-28406, 12668));
                        this.m();
                        return;
                     }

                     this.p("Mending the elytra: " + var2 * 10 / Math.max(1, var3) * 10 + "%");
                     if (var1) {
                        break label80;
                     }

                     var10000 = (this.Q2.Q(() -> this.P++) ? 1 : 0);
                  }

                  if (var10000 != 0) {
                     return;
                  }

                  gw.C(this.T(), a(-28296, -9991), new Object[]{var2, var3});
               }

               this.m();
               return;
            }
         }

         var5 = var2;
      }

      if (var5 >= 0) {
         this.d = 0;
         this.D(com.larpclient.t.c.O, a(-28302, 14244));
      }

      this.m();
   }

   private void T$V() {
      boolean var1;
      j var4;
      label66: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         this.p(a(-28395, 16845));
         var1 = var10000;
         Minecraft var3 = this.Q8;
         if (!var1) {
            if (this.Q8.player.isInWater()) {
               var4 = this;
               if (!var1) {
                  if (this.Q8.player.isUnderWater()) {
                     this.Q6 = true;
                     if (!var1) {
                        return;
                     }
                  }

                  var4 = this;
               }

               if (!var1) {
                  if (var4.R() <= 20) {
                     return;
                  }

                  var4 = this;
               }

               var4.q(true, null);
               return;
            }

            var4 = this;
            if (var1) {
               break label66;
            }

            var3 = this.Q8;
         }

         if (var3.player.onGround()) {
            Vec3 var2 = this.Q8.player.getDeltaMovement();
            var4 = this;
            if (!var1) {
               if (this.R$I() < 10 && !(Math.hypot(var2.x, var2.z) <= 0.03)) {
                  return;
               }

               var4 = this;
            }

            var4.q(true, null);
            return;
         }

         var4 = this;
      }

      if (!var1) {
         if (!var4.R$Z()) {
            return;
         }

         this.QE = ((j.i)null).E;
         var4 = this;
      }

      var4.O(com.larpclient.s7.b.u);
   }

   private void c$V() {
      boolean var1;
      j var2;
      label43: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         var2 = this;
         if (!var1) {
            this.p("Stopping: " + this.f);
            if (!this.Q8.player.onGround()) {
               var2 = this;
               if (var1) {
                  break label43;
               }

               if (!this.Q8.player.isInWater()) {
                  var2 = this;
                  break label43;
               }
            }

            var2 = this;
         }

         String var3;
         label31: {
            j var10002 = this;
            if (!var1) {
               if (this.f.isEmpty()) {
                  var3 = a(-28409, 21946);
                  break label31;
               }

               var10002 = this;
            }

            var3 = var10002.f;
         }

         var2.q(false, var3);
         return;
      }

      if (!var1) {
         if (!var2.R$Z()) {
            return;
         }

         var2 = this;
      }

      var2.O(com.larpclient.s7.b.u);
   }

   private void V(double var1, double var3, double var5, boolean var7) {
      com.larpclient.loader.features.q0.z4.d var12 = null;
      double var19 = 0;
      j var16 = null;
      boolean var8;
      j var13;
      label130: {
         label131: {
            label132: {
               var8 = com.larpclient.loader.features.q0.a.bP;
               var13 = this;
               if (!var8) {
                  if (this.M - this.Q_ < 2) {
                     var13 = this;
                     if (var8) {
                        break label131;
                     }

                     if (this.Q3 != null) {
                        break label132;
                     }
                  }

                  this.Q_ = this.M;
                  this.V.clear();
                  this.D();
                  this.y.o = var1;
                  this.y.S = var3;
                  this.y.g = var5;
                  this.y.k = 14.0;
                  var13 = this;
               }

               boolean var9 = var13.Qt == Level.END;
               this.y.H = var9 ? 185.0 : 262.0;
               if (!Double.isNaN(var5)) {
                  this.y.H = Math.min(this.y.H, Math.max(this.B(), var5) + 48.0);
               }

               int var17;
               label112: {
                  label111: {
                     label133: {
                        label134: {
                           this.y.W = var9 ? 35.0 : Double.NEGATIVE_INFINITY;
                           var12 = this.y;
                           var17 = this.j;
                           if (!var8) {
                              this.y.T = this.j;
                              this.y.V = this.N();
                              var12 = this.y;
                              if (!var7) {
                                 break label133;
                              }

                              var16 = this;
                              if (var8) {
                                 break label134;
                              }

                              var17 = this.M;
                           }

                           if (var17 < this.Qu) {
                              break label133;
                           }

                           var16 = this;
                        }

                        var17 = var16.p();
                        if (var8) {
                           break label112;
                        }

                        if (var17 != 0) {
                           break label111;
                        }

                        double var21;
                        var17 = (var21 = this.Q8.player.getY() - (this.y.j - 50.0)) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                        if (var8) {
                           break label112;
                        }

                        if (var17 < 0) {
                           break label111;
                        }
                     }

                     var17 = 0;
                     break label112;
                  }

                  var17 = 1;
               }

               label89: {
                  var12.F = (var17 != 0);
                  int var10 = r7.H(this.Q8.player);
                  var17 = var10;
                  if (!var8) {
                     if (var10 < 12) {
                        var19 = 140.0;
                        break label89;
                     }

                     var17 = var10;
                  }

                  var19 = var17 < 32 ? 95.0 : 70.0;
               }

               this.y.m = var19;
               this.Q3 = this.J.e(this::U, this.N, this.u(), this.T(), this.y);
               this.Q();
            }

            var13 = this;
            if (var8) {
               break label130;
            }

            this.J(this.Q3.yaw(), this.Q3.pitch());
            var13 = this;
         }

         if (!var13.Q3.rocket()) {
            return;
         }

         var13 = this;
      }

      if (!var8) {
         if (!var13.T$Z()) {
            return;
         }

         var13 = this;
      }

      label136: {
         float var14 = var13.Q8.player.getXRot();
         j var20 = this;
         if (!var8) {
            if (!(Math.abs(var14 - this.Q3.pitch()) < 20.0F)) {
               return;
            }

            var13 = this;
            if (var8) {
               break label136;
            }

            var14 = this.Q3.yaw();
            var20 = this;
         }

         if (!(Math.abs(Mth.wrapDegrees(var14 - var20.Q8.player.getYRot())) < 30.0F)) {
            return;
         }

         var13 = this;
      }

      var13.i$V();
   }

   private void Q() {
      boolean var1;
      com.larpclient.hl.g var2;
      int var6;
      label44: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         this.I.clear();
         var1 = var10000;
         var2 = new com.larpclient.hl.g().L(this.N);
         j var5 = this;
         if (!var1) {
            if (this.Q3.rocket()) {
               var6 = hl.u(this.y.T);
               break label44;
            }

            var5 = this;
         }

         var6 = var5.u();
      }

      int var3 = var6;
      int var4 = 0;

      while (var4 < 60) {
         label48: {
            var2.i = hl.Y(var2.i, this.Q3.yaw(), 12.0F);
            var2.s = hl.Y(var2.s, this.Q3.pitch(), 9.0F);
            hl.p(var2, this.y.V);
            hl.h(var2);
            var6 = var3;
            if (!var1) {
               var3--;
               if (var6 > 0) {
                  hl.C(var2);
               }

               if (var1) {
                  break label48;
               }

               var6 = var4 % 3;
            }

            if (var6 == 0) {
               this.I.add(new Vec3(var2.C, var2.I, var2.Q));
            }
         }

         var4++;
         if (var1) {
            break;
         }
      }
   }

   private void D() {
      Vec3 var1 = this.Q8.player.getDeltaMovement();
      this.N.Y(this.Q8.player.getX(), this.Q8.player.getY(), this.Q8.player.getZ(), var1.x, var1.y, var1.z, this.Q8.player.getYRot(), this.Q8.player.getXRot());
   }

   private double N() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!this.Q8.player.hasEffect(MobEffects.SLOW_FALLING)) {
            return 0.08;
         }

         var10000 = this;
      }

      double var2 = var10000.Q8.player.getDeltaMovement().y;
      if (var1) {
         return var2;
      } else {
         return var2 <= 0.0 ? 0.01 : 0.08;
      }
   }

   private boolean E() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = this.M;
      if (!var1) {
         if (this.M < this.QG - 12) {
            if (var1) {
               return this.M > 80 ? false : r7.A(this.Q8.player);
            }

            if (this.M - this.QO < 4) {
               return true;
            }
         }

         if (var1) {
            return (this.M != 0);
         }

         var10000 = this.M - this.QO;
      }

      return var10000 > 80 ? false : r7.A(this.Q8.player);
   }

   private int u() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      byte var10000 = (byte)(this.E() ? 1 : 0);
      if (!var1) {
         var10000 = (byte)(var10000 != 0 ? Math.max(0, this.QG - this.M) : 0);
      }

      return var10000;
   }

   private boolean T$Z() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!this.R$Z()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.Qb.U()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.M - this.QO < 10) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.E()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Q8.player.isUsingItem()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.c();
      return var1 ? var2 : var2;
   }

   private void i$V() {
      this.Qb.I(3);
      com.larpclient.r7.g var1 = r7.S(this.Q8.player, 3);
      int var2 = var1.rocket() == null ? 3 : Math.max(1, var1.rocket().duration());
      this.Qb.s(() -> {
         boolean var1x = com.larpclient.loader.features.q0.a.bP;
         j var10000 = this;
         if (!var1x) {
            if (!this.J()) {
               return false;
            }

            var10000 = this;
         }

         if (!var1x) {
            if (!var10000.Qa) {
               return false;
            }

            var10000 = this;
         }

         if (!var1x) {
            if (!var10000.R$Z()) {
               return false;
            }

            var10000 = this;
         }

         return var10000.Q8.player == this.R;
      }, 10.0, 3, () -> {
         this.QO = this.M;
         this.j = var2;
         this.QG = this.M + hl.u(var2);
         this.Qj++;
      });
   }

   private void J(float var1, float var2) {
      this.Qg = var1;
      this.Qx = Mth.clamp(var2, -90.0F, 90.0F);
      this.r = true;
   }

   private void f() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!this.r) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!q7.i(var10000.A)) {
            return;
         }

         var10000 = this;
      }

      float var2 = Math.abs(Mth.wrapDegrees(var10000.Qg - this.Q8.player.getYRot())) + Math.abs(this.Qx - this.Q8.player.getXRot());
      h6 var4 = this.Q;
      float var10001 = this.Q8.player.getYRot();
      float var10002 = this.Q8.player.getXRot();
      float var5;
      int var10005 = (var5 = var2 - 1.5F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      if (!var1) {
         var10005 = var10005 < 0 ? 1 : 0;
      }

      float[] var3 = var4.C(var10001, var10002, this.Qg, this.Qx, (var10005 != 0));
      h_.S(this.A, com.larpclient.h_.d.P, var3[0], var3[1], 1.0);
   }

   private boolean R$Z() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      Minecraft var10000 = this.Q8;
      if (!var1) {
         if (!this.Q8.player.isFallFlying()) {
            return false;
         }

         var10000 = this.Q8;
      }

      boolean var2 = var10000.player.isInWater();
      return var1 ? var2 : !var2;
   }

   private boolean H() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.R$Z()) {
            return true;
         }

         var10000 = this;
      }

      Minecraft var2 = var10000.Q8;
      if (!var1) {
         if (var10000.Q8.player.onGround()) {
            label49: {
               label48: {
                  var10000 = this;
                  if (!var1) {
                     if (this.L != com.larpclient.s7.b.u) {
                        var10000 = this;
                        if (var1) {
                           break label49;
                        }

                        if (this.L != com.larpclient.s7.b.E) {
                           break label48;
                        }
                     }

                     var10000 = this;
                  }

                  var10000.v();
                  if (!var1) {
                     return false;
                  }
               }

               var10000 = this;
            }

            var10000.O(com.larpclient.s7.b.N);
            return false;
         }

         var2 = this.Q8;
      }

      if (!var1) {
         if (var2.player.isInWater()) {
            this.O(com.larpclient.s7.b.N);
            return false;
         }

         this.p(a(-28303, -31938));
         var2 = this.Q8;
      }

      double var6;
      int var3 = (var6 = var2.player.getDeltaMovement().y - 0.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (!var1) {
         if (var3 < 0) {
            boolean var7 = this.Q8.player.hasEffect(MobEffects.LEVITATION);
            if (var1) {
               return var7;
            }

            if (!var7) {
               this.I();
            }
         }

         var3 = 0;
      }

      return (var3 != 0);
   }

   private boolean C() {
      boolean var1;
      j var3;
      label106: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         var3 = this;
         if (!var1) {
            if (this.L == com.larpclient.s7.b.h) {
               return false;
            }

            var3 = this;
         }

         boolean var2 = var3.R$Z();
         if (var1) {
            return var2;
         }

         if (!var2) {
            boolean var8 = this.Q8.player.onGround();
            if (var1) {
               return var8;
            }

            if (!var8) {
               var3 = this;
               if (var1) {
                  break label106;
               }

               if (!this.Q8.player.hasEffect(MobEffects.LEVITATION)) {
                  var3 = this;
                  break label106;
               }
            }
         }

         return false;
      }

      boolean var4 = var3.l();
      if (!var1) {
         if (var4) {
            boolean var9 = this.Q8.player.onClimbable();
            if (var1) {
               return var9;
            }

            label60:
            if (!var9) {
               LocalPlayer var5 = this.Q8.player;
               if (!var1) {
                  if (this.Q8.player.isInWater()) {
                     break label60;
                  }

                  var5 = this.Q8.player;
               }

               label91: {
                  double var6 = var5.getDeltaMovement().y;
                  if (!var1) {
                     if (var6 > -0.5) {
                        return false;
                     }

                     var3 = this;
                     if (var1) {
                        break label91;
                     }

                     var6 = this.Q8.player.fallDistance;
                  }

                  if (var6 < 3.0) {
                     var3 = this;
                     if (var1) {
                        break label91;
                     }

                     if (!this.n(10)) {
                        return false;
                     }
                  }

                  this.p(a(-28337, 32430));
                  this.I();
                  var3 = this;
               }

               var3.J(this.Q8.player.getYRot(), 8.0F);
               return true;
            }
         }

         var4 = false;
      }

      return var4;
   }

   private boolean n(int var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      BlockPos var3 = this.Q8.player.blockPosition();
      int var4 = 1;
      boolean var2 = var10000;

      while (true) {
         if (var4 <= var1) {
            var10000 = this.Q8.level.getBlockState(var3.below(var4)).getCollisionShape(this.Q8.level, var3.below(var4)).isEmpty();
            if (var2) {
               break;
            }

            if (var2) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var10000 = true;
         break;
      }

      return var10000;
   }

   private boolean i$Z() {
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var2 = this.F();
      boolean var1 = (var10000 != 0);
      var10000 = this.R();
      if (!var1) {
         if (var10000 != 0) {
            if (var1) {
               return (var2 != 0);
            }

            if (var2 >= 0) {
               if (var1) {
                  return (var2 != 0);
               }

               label29:
               if (var2 <= 6) {
                  j var4 = this;
                  if (!var1) {
                     if (this.M - this.Qs < 6) {
                        break label29;
                     }

                     if (var1) {
                        return this.a();
                     }

                     this.Qs = this.M;
                     var4 = this;
                  }

                  if (var4.X() < 0) {
                     return false;
                  }

                  gw.C(this.T(), a(-28381, -22345), new Object[]{var2});
                  return this.a();
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private void W$V() {
      boolean var1;
      j var4;
      label65: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         int var2 = this.Q8.player.getFoodData().getFoodLevel();
         var1 = var10000;
         int var3 = var2;
         if (!var1) {
            label58: {
               if (var2 > 10) {
                  var4 = this;
                  if (var1) {
                     break label58;
                  }

                  if (!this.Q8.player.isUsingItem()) {
                     this.Q2.W();
                     return;
                  }
               }

               var4 = this;
            }

            if (var1) {
               break label65;
            }

            var3 = (var4.E() ? 1 : 0);
         }

         if (var3 != 0) {
            return;
         }

         var4 = this;
      }

      if (!var1) {
         if (var4.Q8.player.getY() < 70.0) {
            return;
         }

         var4 = this;
      }

      label47:
      if (!var1) {
         if (var4.Q3 != null) {
            var4 = this;
            if (var1) {
               break label47;
            }

            if (this.Q3.wide()) {
               return;
            }
         }

         var4 = this;
      }

      if (!var1) {
         if (!var4.Q2.G(4)) {
            return;
         }

         var4 = this;
      }

      var4.p(a(-28343, -14613));
   }

   private boolean Q$Z() {
      com.larpclient.loader.features.q0.j.i var27 = null;
      int var15 = 0;
      int var16 = 0;
      int var18 = 0;
      int var20 = 0;
      int var22 = 0;
      int var23 = 0;
      boolean var1;
      j var10000;
      var1 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label295:
      if (!var1) {
         if (this.L == com.larpclient.s7.b.E) {
            var10000 = this;
            if (var1) {
               break label295;
            }

            if (this.QE != ((j.i)null).E) {
               return false;
            }
         }

         var10000 = this;
      }

      int var2;
      int var3;
      int var6;
      label288: {
         label287: {
            var2 = var10000.F();
            var3 = r7.H(this.Q8.player);
            double var4 = this.E$D();
            var6 = this.T$I();
            int var14 = var2;
            if (!var1) {
               label298: {
                  if (var2 >= 0) {
                     var15 = var2;
                     if (var1) {
                        break label298;
                     }

                     if (!(var15 > s7.z(var4) / (1 + var6) * 1.35 + 25.0)) {
                        break label287;
                     }
                  }

                  var16 = var3;
                  if (var1) {
                     break label288;
                  }

                  var15 = var3;
               }

               double var30;
               var14 = (var30 = var15 - (var4 / 1000.0 * 2.6 + 5.0)) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
            }

            if (var14 > 0) {
               var16 = 1;
               break label288;
            }
         }

         var16 = 0;
      }

      int var7;
      label272: {
         label299: {
            var7 = var16;
            int var17 = var2;
            if (!var1) {
               if (var2 < 0) {
                  break label299;
               }

               var17 = var2;
            }

            int var10001 = var6;
            if (!var1) {
               var10001 = var6 >= 1 ? 40 : 60;
            }

            if (var17 <= var10001) {
               var18 = 1;
               break label272;
            }
         }

         var18 = 0;
      }

      byte var8 = var18;
      int var19 = var3;
      if (!var1) {
         var19 = var3 <= 3 ? 1 : 0;
      }

      int var9;
      var9 = var19;
      var20 = var7;
      label261:
      if (!var1) {
         if (var7 != 0) {
            var20 = var8;
            if (var1) {
               break label261;
            }

            if (var8 == 0) {
               var20 = var9;
               if (var1) {
                  break label261;
               }

               if (var9 == 0) {
                  return false;
               }
            }
         }

         var20 = var2;
      }

      label251: {
         label300: {
            if (!var1) {
               if (var20 < 0) {
                  break label300;
               }

               var20 = var2;
            }

            if (var1) {
               break label251;
            }

            if (var20 <= this.m()) {
               var20 = 1;
               break label251;
            }
         }

         var20 = 0;
      }

      int var10;
      label240: {
         label239: {
            label301: {
               var10 = var20;
               var10000 = this;
               if (!var1) {
                  if (!this.q()) {
                     break label301;
                  }

                  var10000 = this;
               }

               var22 = var10000.w();
               if (var1) {
                  break label240;
               }

               if (var22 > 0) {
                  break label239;
               }

               var22 = (((this.Q(t$k.E) ? 1 : 0) != 0) ? 1 : 0);
               if (var1) {
                  break label240;
               }

               if (var22 != 0) {
                  break label239;
               }
            }

            var22 = 0;
            break label240;
         }

         var22 = 1;
      }

      int var11;
      byte var12;
      j.i var13;
      label223: {
         label315: {
            var11 = var22;
            var12 = (byte)(this.Q(t$k.I) ? 1 : 0);
            var13 = null;
            var23 = var10;
            label220:
            if (!var1) {
               if (var10 != 0) {
                  var23 = var11;
                  if (!var1) {
                     if (var11 != 0) {
                        break label315;
                     }

                     var23 = this.X();
                  }

                  if (var1) {
                     break label220;
                  }

                  if (var23 >= 0) {
                     break label315;
                  }
               }

               var23 = var10;
            }

            if (!var1) {
               if (var23 == 0) {
                  break label223;
               }

               var23 = var2;
            }

            if (var23 <= 40) {
               var13 = ((j.i)null).F;
            }
            break label223;
         }

         var13 = ((j.i)null).X;
      }

      j.i var24 = var13;
      if (!var1) {
         label198:
         if (var13 == null) {
            int var25 = var3;
            if (!var1) {
               if (var3 > 20) {
                  break label198;
               }

               var25 = var12;
            }

            if (var25 != 0) {
               var13 = ((j.i)null).X;
            }
         }

         var24 = var13;
      }

      if (!var1) {
         if (var24 == null && var3 <= 6) {
            var13 = ((j.i)null).F;
         }

         var24 = var13;
      }

      if (!var1) {
         label177:
         if (var24 == null) {
            int var26 = var8;
            if (!var1) {
               if (var8 == 0) {
                  break label177;
               }

               var26 = var11;
            }

            label186: {
               label185: {
                  if (!var1) {
                     if (var26 != 0) {
                        break label185;
                     }

                     var26 = this.X();
                  }

                  if (var26 < 0) {
                     var27 = ((j.i)null).F;
                     break label186;
                  }
               }

               var27 = ((j.i)null).X;
            }

            var13 = var27;
         }

         var24 = var13;
      }

      if (!var1) {
         label168:
         if (var24 == null) {
            int var28 = var9;
            if (!var1) {
               if (var9 == 0) {
                  break label168;
               }

               var28 = var12;
            }

            var13 = var28 != 0 ? ((j.i)null).X : ((j.i)null).F;
         }

         var24 = var13;
      }

      if (!var1) {
         if (var24 == null) {
            return false;
         }

         var24 = var13;
      }

      label160: {
         if (var24 == ((j.i)null).F) {
            var10000 = this;
            if (var1) {
               break label160;
            }

            if (this.f.isEmpty()) {
               this.f = var3 <= 6 ? this.u$String() : a(-28330, 9572);
            }
         }

         this.QE = var13;
         this.QJ = null;
         this.b = 0;
         this.h = -1000;
         var10000 = this;
      }

      var10000.D(
         com.larpclient.t.c.L,
         var13 == ((j.i)null).X ? "Landing for a stop (" + (var10 != 0 ? a(-28403, 2393) : a(-28227, -11973)) + ")" : "Landing to stop safely: " + this.f
      );
      this.O(com.larpclient.s7.b.E);
      return true;
   }

   private int m$I() {
      boolean var1;
      int var2;
      int var3;
      int var4;
      label34: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         var2 = this.T$I();
         var1 = var10000;
         var3 = this.N();
         var4 = var2;
         if (!var1) {
            if (var2 >= 3) {
               var4 = 50;
               break label34;
            }

            var4 = var2;
         }

         if (!var1) {
            var4 = var4 >= 1 ? 80 : 110;
         }
      }

      double var10001 = var3;
      int var10002 = var2;
      if (!var1) {
         if (var2 >= 3) {
            return Math.max(var4, (int)(var10001 * 0.15));
         }

         var10002 = var2;
      }

      return Math.max(var4, (int)(var10001 * (var10002 >= 1 ? 0.2 : 0.27)));
   }

   private boolean q() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!(Boolean)this.Z.getValue()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!com.larpclient.loader.features.q0.u.U(var10000.Q8.player.getItemBySlot(EquipmentSlot.CHEST))) {
            return false;
         }

         var10000 = this;
      }

      return (boolean)(var1 ? (var10000.d != 0) : var10000.d < 3);
   }

   private String u$String() {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var2 = r7.H(this.Q8.player);
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 == 0) {
            return a(-28289, -31736);
         }

         var10000 = var2;
      }

      return "only " + var10000 + " rockets are left";
   }

   private boolean k$Z() {
      Entity var7 = null;
      boolean var8 = false;
      boolean var1;
      j var10000;
      var1 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label65:
      if (!var1) {
         if (this.M - this.Qr < 30) {
            var10000 = this;
            if (var1) {
               break label65;
            }

            if (this.Q8.player.getHealth() < 14.0F) {
               return true;
            }
         }

         var10000 = this;
      }

      AABB var2 = var10000.Q8.player.getBoundingBox().inflate(9.0, 4.0, 9.0);
      Iterator var3 = this.Q8.level.getEntities(this.Q8.player, var2, var0 -> {
         boolean var1x = com.larpclient.loader.features.q0.a.bP;
         Entity var10000x = var0;
         if (!var1x) {
            if (!var0.isAlive()) {
               return false;
            }

            var10000x = var0;
         }

         return var1x ? var10000x instanceof Enemy : var10000x instanceof Enemy;
      }).iterator();

      while (true) {
         if (var3.hasNext()) {
            Entity var4;
            var4 = (Entity)var3.next();
            var7 = var4;
            label51:
            if (!var1) {
               var8 = var4 instanceof NeutralMob;
               if (var1) {
                  break;
               }

               if (var8) {
                  var7 = var4;
                  if (var1) {
                     break label51;
                  }

                  NeutralMob var5 = (NeutralMob)var4;
                  if (!var5.isAngry()) {
                     continue;
                  }
               }

               var7 = var4;
            }

            label70: {
               if (!var1) {
                  if (!(var7 instanceof LivingEntity)) {
                     break label70;
                  }

                  var7 = var4;
               }

               LivingEntity var6 = (LivingEntity)var7;
               boolean var9 = this.Q8.player.hasLineOfSight(var6);
               if (var1) {
                  return var9;
               }

               if (var9) {
                  return true;
               }
            }

            if (!var1) {
               continue;
            }
         }

         var8 = false;
         break;
      }

      return var8;
   }

   private void R(boolean var1) {
      j var23 = null;
      boolean var2;
      double var3;
      double var5;
      com.larpclient.loader.features.q0.p.g var7;
      x var8;
      int var20;
      label176: {
         label179: {
            boolean var10000 = com.larpclient.loader.features.q0.a.bP;
            this.h = this.M;
            var3 = this.Q8.player.getX();
            var5 = this.Q8.player.getZ();
            var2 = var10000;
            var8 = new x(this);
            j var18 = this;
            if (!var2) {
               if (this.QE != ((j.i)null).E) {
                  Vec3 var9 = Vec3.directionFromRotation(0.0F, this.Q8.player.getYRot());
                  double var10 = var1 != false ? 30.0 : 110.0;
                  double var12 = var3 + var9.x * var10;
                  double var14 = var5 + var9.z * var10;
                  byte var10005 = (byte)(var1 ? 1 : 0);
                  if (!var2) {
                     var10005 = (byte)(var1 != false ? 120 : 150);
                  }

                  var7 = com.larpclient.loader.features.q0.p.L(var8, var12, var14, var3, var5, var10005, false, false);
                  com.larpclient.loader.features.q0.p.g var21 = var7;
                  if (!var2) {
                     if (var7 == null) {
                        var10005 = (byte)(var1 ? 1 : 0);
                        if (!var2) {
                           var10005 = (byte)(var1 != false ? 120 : 150);
                        }

                        var7 = com.larpclient.loader.features.q0.p.L(var8, var12, var14, var3, var5, var10005, false, true);
                     }

                     var21 = var7;
                  }

                  if (var21 == null) {
                     var20 = (var1 ? 1 : 0);
                     if (var2) {
                        break label176;
                     }

                     if (var1 != false) {
                        var7 = com.larpclient.loader.features.q0.p.L(var8, var3, var5, var3, var5, 200, true, true);
                     }
                  }
                  break label179;
               }

               var18 = this;
            }

            int var10001 = Mth.floor(this.QT);
            if (!var2) {
               if (var18.U(var10001, Mth.floor(this.Qk)) == Integer.MIN_VALUE) {
                  return;
               }

               var18 = this;
               var10001 = this.B + 1;
            }

            var18.B = var10001;
            var7 = com.larpclient.loader.features.q0.p.L(var8, this.QT, this.Qk, var3, var5, 96, false, false);
            com.larpclient.loader.features.q0.p.g var19 = var7;
            if (!var2) {
               if (var7 == null) {
                  var7 = com.larpclient.loader.features.q0.p.L(var8, this.QT, this.Qk, var3, var5, 96, false, true);
               }

               var19 = var7;
            }

            if (!var2) {
               if (var19 == null) {
                  var7 = com.larpclient.loader.features.q0.p.L(var8, this.QT, this.Qk, var3, var5, 160, false, true);
               }

               var19 = var7;
            }

            if (!var2) {
               if (var19 == null) {
                  var7 = com.larpclient.loader.features.q0.p.L(var8, this.QT, this.Qk, var3, var5, 160, true, false);
               }

               var19 = var7;
            }

            if (!var2) {
               if (var19 == null && this.B >= 12) {
                  var7 = com.larpclient.loader.features.q0.p.L(var8, this.QT, this.Qk, var3, var5, 300, true, true);
               }

               var19 = var7;
            }

            if (!var2) {
               if (var19 == null && this.B >= 24) {
                  var7 = com.larpclient.loader.features.q0.p.L(var8, var3, var5, var3, var5, 220, true, true);
               }

               var19 = var7;
            }

            if (var19 == null) {
               var20 = this.B;
               if (var2) {
                  break label176;
               }

               if (this.B >= 40) {
                  this.f = a(-28319, -12070);
                  this.QE = ((j.i)null).F;
                  return;
               }
            }
         }

         var20 = 0;
      }

      int var16 = var20;

      label182: {
         while (true) {
            label144:
            if (var7 != null) {
               var20 = var16;
               if (var2) {
                  break;
               }

               if (!var2) {
                  if (var16 >= 4) {
                     break label144;
                  }

                  var20 = (this.W(var7) ? 1 : 0);
               }

               if (!var2) {
                  if (var20 == 0) {
                     break label144;
                  }

                  var20 = 90 * var16 + 45;
               }

               double var24;
               double var10002;
               byte var10006;
               label129: {
                  double var17 = Math.toRadians(var20);
                  var24 = var7.x() + Math.cos(var17) * 60.0;
                  var10002 = var7.z() + Math.sin(var17) * 60.0;
                  if (this.QE != ((j.i)null).E) {
                     var10006 = (byte)(var1 ? 1 : 0);
                     if (var2) {
                        break label129;
                     }

                     if (var1 != false) {
                        var10006 = 1;
                        break label129;
                     }
                  }

                  var10006 = 0;
               }

               var7 = com.larpclient.loader.features.q0.p.L(var8, var24, var10002, var3, var5, 90, (var10006 != 0), true);
               var16++;
               if (!var2) {
                  continue;
               }
            }

            if (var7 == null) {
               return;
            }

            var23 = this;
            if (var2) {
               break label182;
            }

            var20 = (this.W(var7) ? 1 : 0);
            break;
         }

         if (var20 != 0) {
            return;
         }

         this.QJ = new Vec3(var7.x() + 0.5, var7.y(), var7.z() + 0.5);
         this.Q1 = var7.water();
         var23 = this;
      }

      gw.C(
         var23.T(),
         a(-28326, 9138),
         new Object[]{
            var7.x(),
            var7.y(),
            var7.z(),
            var7.water() ? a(-28348, -11805) : "",
            s7.N(Math.hypot(this.QJ.x - this.QT, this.QJ.z - this.Qk)),
            String.format(Locale.ROOT, a(-28412, 3367), var7.score())
         }
      );
   }

   private boolean W(com.larpclient.loader.features.q0.p.g var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Iterator var3 = this.F.iterator();
      boolean var2 = (var10000 != 0);

      while (true) {
         if (var3.hasNext()) {
            Vec3 var4 = (Vec3)var3.next();
            double var6;
            var10000 = (var6 = Math.hypot(var4.x - var1.x() - 0.5, var4.z - var1.z() - 0.5) - 12.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
            if (var2) {
               break;
            }

            if (var2) {
               return (var10000 != 0);
            }

            if (var10000 < 0) {
               return true;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return (var10000 != 0);
   }

   private void K() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.QJ != null) {
            this.F.add(this.QJ);
            gw.C(this.T(), a(-28379, -3577), new Object[]{BlockPos.containing(this.QJ).toShortString()});
         }

         this.QJ = null;
         this.QH = false;
         var10000 = this;
      }

      var10000.U = Double.MAX_VALUE;
   }

   private boolean M(int var1, int var2, int var3) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      com.larpclient.loader.features.q0.p.q var5 = this.j(var1, var2, var3);
      boolean var4 = var10000;
      com.larpclient.loader.features.q0.p.q var6 = var5;
      if (!var4) {
         if (var5 == com.larpclient.loader.features.q0.p.q.t) {
            var10000 = this.Q1;
            if (!var4) {
               var10000 = this.Q1 || this.QE == ((j.i)null).F;
            }

            return var10000;
         }

         var6 = var5;
      }

      if (!var4) {
         if (var6 == com.larpclient.loader.features.q0.p.q.q) {
            return false;
         }

         var6 = var5;
      }

      return var6 != com.larpclient.loader.features.q0.p.q.j;
   }

   public int U(int var1, int var2) {
      long var4 = (long)var1 << 32 ^ var2 & 4294967295L;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      Integer var6 = this.V.get(var4);
      Integer var10000 = var6;
      if (!var3) {
         if (var6 == null) {
            int var7 = com.larpclient.loader.features.q0.y.l(this.Q8.level, var1, var2);
            this.V.put(var4, var7);
            return var7;
         }

         var10000 = var6;
      }

      return var10000;
   }

   private double t(double var1, double var3) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var6 = this.U(Mth.floor(var1), Mth.floor(var3));
      boolean var5 = (var10000 != 0);
      var10000 = var6;
      if (!var5) {
         if (var6 == Integer.MIN_VALUE) {
            return this.Qt == Level.END ? 60.0 : 68.0;
         }

         var10000 = var6;
      }

      if (var5) {
         return var10000;
      } else if (var10000 > this.Q8.level.getMinY() + 1) {
         return var6;
      } else {
         return this.Qt == Level.END ? 60.0 : 68.0;
      }
   }

   public com.larpclient.loader.features.q0.p.q j(int var1, int var2, int var3) {
      double var16 = 0;
      BlockState var12 = null;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      if (var2 - 1 < this.Q8.level.getMinY()) {
         return com.larpclient.loader.features.q0.p.q.R;
      }

      BlockPos var5 = new BlockPos(var1, var2 - 1, var3);
      BlockState var6 = this.Q8.level.getBlockState(var5);
      FluidState var7 = var6.getFluidState();
      FluidState var10000 = var7;
      TagKey var10001 = FluidTags.LAVA;
      if (!var4) {
         if (var7.is(FluidTags.LAVA)) {
            return com.larpclient.loader.features.q0.p.q.q;
         }

         var10000 = var7;
         var10001 = FluidTags.WATER;
      }

      label177: {
         boolean var11 = var10000.is(var10001);
         if (!var4) {
            if (var11) {
               return com.larpclient.loader.features.q0.p.q.t;
            }

            var12 = var6;
            if (var4) {
               break label177;
            }

            var11 = var6.is(BlockTags.LEAVES);
         }

         if (var11) {
            return com.larpclient.loader.features.q0.p.q.i;
         }

         var12 = var6;
      }

      if (!var4) {
         if (var12.is(Blocks.MAGMA_BLOCK)) {
            return com.larpclient.loader.features.q0.p.q.j;
         }

         var12 = var6;
      }

      if (!var4) {
         if (var12.is(BlockTags.CAMPFIRES)) {
            return com.larpclient.loader.features.q0.p.q.j;
         }

         var12 = var6;
      }

      if (!var4) {
         if (var12.is(Blocks.CACTUS)) {
            return com.larpclient.loader.features.q0.p.q.j;
         }

         var12 = var6;
      }

      if (!var4) {
         if (var12.is(Blocks.SWEET_BERRY_BUSH)) {
            return com.larpclient.loader.features.q0.p.q.j;
         }

         var12 = var6;
      }

      if (!var4) {
         if (var12.is(BlockTags.FIRE)) {
            return com.larpclient.loader.features.q0.p.q.j;
         }

         var12 = var6;
      }

      label180: {
         net.minecraft.world.level.block.Block var19 = Blocks.POWDER_SNOW;
         if (!var4) {
            if (var12.is(Blocks.POWDER_SNOW)) {
               return com.larpclient.loader.features.q0.p.q.j;
            }

            var12 = var6;
            if (var4) {
               break label180;
            }

            var19 = Blocks.POINTED_DRIPSTONE;
         }

         if (var12.is(var19)) {
            return com.larpclient.loader.features.q0.p.q.j;
         }

         var12 = var6;
      }

      label182: {
         net.minecraft.world.level.block.Block var20 = Blocks.WITHER_ROSE;
         if (!var4) {
            if (var12.is(Blocks.WITHER_ROSE)) {
               return com.larpclient.loader.features.q0.p.q.j;
            }

            var12 = var6;
            if (var4) {
               break label182;
            }

            var20 = Blocks.COBWEB;
         }

         if (var12.is(var20)) {
            return com.larpclient.loader.features.q0.p.q.j;
         }

         var12 = var6;
      }

      if (!var4) {
         if (var12.is(Blocks.SLIME_BLOCK)) {
            return com.larpclient.loader.features.q0.p.q.R;
         }

         var12 = var6;
      }

      if (!var4) {
         if (var12.is(Blocks.HONEY_BLOCK)) {
            return com.larpclient.loader.features.q0.p.q.R;
         }

         var12 = var6;
      }

      VoxelShape var8 = var12.getCollisionShape(this.Q8.level, var5);
      VoxelShape var13 = var8;
      if (!var4) {
         if (var8.isEmpty()) {
            return com.larpclient.loader.features.q0.p.q.R;
         }

         var13 = var8;
      }

      AABB var9 = var13.bounds();
      AABB var14 = var9;
      if (!var4) {
         if (var9.maxY > 1.01) {
            return com.larpclient.loader.features.q0.p.q.R;
         }

         var14 = var9;
      }

      label186: {
         double var15 = var14.maxY;
         double var21 = 0.45;
         if (!var4) {
            if (var14.maxY < 0.45) {
               return com.larpclient.loader.features.q0.p.q.R;
            }

            var16 = var9.maxX;
            if (var4) {
               break label186;
            }

            var15 = var9.maxX - var9.minX;
            var21 = 0.9;
         }

         if (var15 < var21) {
            return com.larpclient.loader.features.q0.p.q.R;
         }

         var16 = var9.maxZ - var9.minZ;
      }

      if (!(var16 < 0.9)) {
         BlockState var10 = this.Q8.level.getBlockState(var5.above());
         BlockState var17 = var10;
         if (!var4) {
            if (!var10.getFluidState().isEmpty()) {
               return com.larpclient.loader.features.q0.p.q.R;
            }

            var17 = var10;
         }

         return var17.getCollisionShape(this.Q8.level, var5.above()).isEmpty()
            ? com.larpclient.loader.features.q0.p.q.B
            : com.larpclient.loader.features.q0.p.q.R;
      } else {
         return com.larpclient.loader.features.q0.p.q.R;
      }
   }

   private boolean p$Z() {
      Vec3 var1 = this.Q8.player.getDeltaMovement();
      double var2 = Math.hypot(var1.x, var1.z);
      Vec3 var4 = var2 > 0.2 ? new Vec3(var1.x / var2, 0.0, var1.z / var2) : Vec3.directionFromRotation(0.0F, this.Q8.player.getYRot());
      int var5 = Mth.floor(this.Q8.player.getX() + var4.x * 110.0);
      int var6 = Mth.floor(this.Q8.player.getZ() + var4.z * 110.0);
      return this.Q8.level.getChunkSource().getChunk(var5 >> 4, var6 >> 4, ChunkStatus.FULL, false) != null;
   }

   private int B() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.M - this.QC < 20) {
            if (var1) {
               return this.X;
            }

            if (this.X != Integer.MIN_VALUE) {
               return this.X;
            }
         }

         this.QC = this.M;
         var10000 = this;
      }

      int var2 = var10000.Q8.player.getBlockX();
      int var3 = this.Q8.player.getBlockZ();
      int var4 = Integer.MIN_VALUE;
      short var5 = -160;

      int var10001;
      label55:
      while (true) {
         if (var5 <= 160) {
            if (var1) {
               return this.X;
            }

            short var6 = -160;

            while (var6 <= 160) {
               var10000 = this;
               var10001 = var2 + var5;
               if (var1) {
                  break label55;
               }

               int var7 = this.U(var10001, var3 + var6);
               if (!var1) {
                  if (var7 != Integer.MIN_VALUE) {
                     var4 = Math.max(var4, var7);
                  }

                  var6 += 16;
               }

               if (var1) {
                  break;
               }
            }

            var5 += 16;
            if (!var1) {
               continue;
            }
         }

         var10000 = this;
         var10001 = var4;
         break;
      }

      if (!var1) {
         var10001 = var10001 == Integer.MIN_VALUE ? (int)this.t(this.QT, this.Qk) : var4;
      }

      var10000.X = var10001;
      return this.X;
   }

   private boolean V$Z() {
      j var8 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var2 = this.Q8.player.getBlockX();
      boolean var1 = (var10000 != 0);
      int var3 = this.Q8.player.getBlockZ();
      int var4 = Integer.MIN_VALUE;
      byte var5 = -24;

      while (true) {
         if (var5 <= 24) {
            if (var1) {
               break;
            }

            byte var6 = -24;

            label52: {
               while (var6 <= 24) {
                  var4 = Math.max(var4, this.U(var2 + var5, var3 + var6));
                  if (var1) {
                     break label52;
                  }

                  var6 += 6;
                  if (var1) {
                     break;
                  }
               }

               var5 += 6;
            }

            if (!var1) {
               continue;
            }
         }

         label65: {
            var10000 = var4;
            if (!var1) {
               if (var4 == Integer.MIN_VALUE) {
                  break;
               }

               var8 = this;
               if (var1) {
                  break label65;
               }

               double var10;
               var10000 = (var10 = this.Q8.player.getY() - (var4 + 20)) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            }

            if (var10000 >= 0) {
               break;
            }

            var8 = this;
         }

         var10000 = var8.R$I();
         if (var1) {
            return (var10000 != 0);
         }

         if (var10000 < 200) {
            return true;
         }
         break;
      }

      return false;
   }

   private boolean D(int var1) {
      return com.larpclient.loader.features.q0.y.S(this.Q8.player, var1);
   }

   private Float t$Float() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Vec3 var2 = this.Q8.player.getEyePosition();
      boolean var1 = var10000;
      j var16 = this;
      if (!var1) {
         if (this.Q(var2, new Vec3(0.0, 1.0, 0.0), 2.2)) {
            return null;
         }

         var16 = this;
      }

      Vec3 var3 = var16.Q8.player.position();
      float var4 = this.Q8.player.getYRot();

      for (float var8 : new float[]{0.0F, 45.0F, -45.0F, 90.0F, -90.0F, 135.0F, -135.0F, 180.0F}) {
         Vec3 var9 = Vec3.directionFromRotation(-32.0F, var4 + var8);
         Vec3 var17 = new Vec3(-var9.z, 0.0, var9.x).normalize().scale(0.35);

         boolean var11;
         label46:
         while (true) {
            Vec3 var10 = var17;
            var11 = false;
            Vec3[] var12 = new Vec3[]{
               var3.add(0.0, 1.2, 0.0), var3.add(0.0, 1.8, 0.0), var3.add(0.0, 1.2, 0.0).add(var10), var3.add(0.0, 1.2, 0.0).subtract(var10)
            };
            int var13 = var12.length;
            int var14 = 0;

            while (true) {
               if (var14 >= var13) {
                  break label46;
               }

               var17 = var12[var14];
               if (var1) {
                  break;
               }

               Vec3 var15 = var17;
               if (!var1) {
                  if (this.Q(var15, var9, 22.0)) {
                     var11 = true;
                     if (!var1) {
                        break label46;
                     }
                  }

                  var14++;
               }

               if (var1) {
                  break label46;
               }
            }
         }

         if (!var11) {
            return var4 + var8;
         }

         if (var1) {
            break;
         }
      }

      return null;
   }

   private boolean Q(Vec3 var1, Vec3 var2, double var3) {
      BlockHitResult var5 = this.Q8.level.clip(new ClipContext(var1, var1.add(var2.normalize().scale(var3)), Block.COLLIDER, Fluid.NONE, this.Q8.player));
      return var5.getType() == Type.BLOCK;
   }

   private boolean l() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      ItemStack var2 = this.Q8.player.getItemBySlot(EquipmentSlot.CHEST);
      boolean var1 = var10000;
      ItemStack var3 = var2;
      if (!var1) {
         if (!var2.is(Items.ELYTRA)) {
            return false;
         }

         var3 = var2;
      }

      var10000 = LivingEntity.canGlideUsing(var3, EquipmentSlot.CHEST);
      return var1 ? var10000 : var10000;
   }

   private int F() {
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      ItemStack var2 = this.Q8.player.getItemBySlot(EquipmentSlot.CHEST);
      boolean var1 = (var10000 != 0);
      var10000 = (byte)(var2.is(Items.ELYTRA) ? 1 : 0);
      if (!var1) {
         label20:
         if (var10000 != 0) {
            ItemStack var4 = var2;
            if (!var1) {
               if (!var2.isDamageableItem()) {
                  break label20;
               }

               var4 = var2;
            }

            return var4.getMaxDamage() - var2.getDamageValue();
         }

         var10000 = -1;
      }

      return var10000;
   }

   private int N$I() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      ItemStack var2 = this.Q8.player.getItemBySlot(EquipmentSlot.CHEST);
      boolean var1 = var10000;
      ItemStack var3 = var2;
      if (!var1) {
         if (!var2.is(Items.ELYTRA)) {
            return 432;
         }

         var3 = var2;
      }

      return var3.getMaxDamage();
   }

   private int T$I() {
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      ItemStack var2 = this.Q8.player.getItemBySlot(EquipmentSlot.CHEST);
      boolean var1 = (var10000 != 0);
      Iterator var3 = var2.getEnchantments().entrySet().iterator();

      while (true) {
         if (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            if (var1) {
               return var4.getIntValue();
            }

            var10000 = (byte)(((Holder)var4.getKey()).is(Enchantments.UNBREAKING) ? 1 : 0);
            if (var1) {
               break;
            }

            if (var10000 != 0) {
               return var4.getIntValue();
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return var10000;
   }

   private int X() {
      int var2 = Math.max(0, this.F());
      int var3 = -1;
      int var4 = var2;
      int var5 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;

      int var10000;
      while (true) {
         if (var5 < 9) {
            ItemStack var6 = this.Q8.player.getInventory().getItem(var5);
            label28:
            if (!var1) {
               var10000 = (var6.is(Items.ELYTRA) ? 1 : 0);
               if (var1) {
                  break;
               }

               label42:
               if (var10000 != 0) {
                  ItemStack var8 = var6;
                  if (!var1) {
                     if (!LivingEntity.canGlideUsing(var6, EquipmentSlot.CHEST)) {
                        break label42;
                     }

                     var8 = var6;
                  }

                  int var7 = var8.getMaxDamage() - var6.getDamageValue();
                  if (var1) {
                     break label28;
                  }

                  label35:
                  if (var7 >= 60) {
                     var10000 = var7;
                     if (!var1) {
                        if (var7 <= var4 + 20) {
                           break label35;
                        }

                        var3 = var5;
                        var10000 = var7;
                     }

                     var4 = var10000;
                  }
               }

               var5++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private boolean a() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      int var2 = this.X();
      if (!var1) {
         if (var2 < 0) {
            return false;
         }

         q7.j(this.A, () -> {
            boolean var10000 = com.larpclient.loader.features.q0.a.bP;
            int var2x = this.X();
            boolean var1x = var10000;
            if (var2x >= 0) {
               Inventory var3 = this.Q8.player.getInventory();
               if (!var1x) {
                  var3.setSelectedSlot(var2x);
                  if (!this.Q8.gameMode.useItem(this.Q8.player, InteractionHand.MAIN_HAND).consumesAction()) {
                     return;
                  }

                  ek.m(this.Q8.player, InteractionHand.MAIN_HAND);
                  gw.C(this.T(), a(-28322, -10272), new Object[]{var2x + 1});
               }

               this.D(com.larpclient.t.c.L, a(-28316, -18095));
            }
         }, () -> {
            boolean var1x = com.larpclient.loader.features.q0.a.bP;
            j var10000 = this;
            if (!var1x) {
               if (!this.J()) {
                  return false;
               }

               var10000 = this;
            }

            if (!var1x) {
               if (!var10000.Qa) {
                  return false;
               }

               var10000 = this;
            }

            return var10000.Q8.player == this.R;
         });
      }

      return true;
   }

   private int w() {
      int var2 = 0;
      int var3 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;

      int var10000;
      while (true) {
         if (var3 < 9) {
            ItemStack var4 = this.Q8.player.getInventory().getItem(var3);
            if (!var1) {
               var10000 = (var4.is(Items.EXPERIENCE_BOTTLE) ? 1 : 0);
               if (var1) {
                  break;
               }

               if (var10000 != 0) {
                  var2 += var4.getCount();
               }

               var3++;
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

   private boolean f$Z() {
      int var2 = 9;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;

      boolean var10000;
      while (true) {
         if (var2 < 36) {
            var10000 = r7.l(this.Q8.player.getInventory().getItem(var2));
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

   private void n() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (this.H < 0) {
            this.H = this.M;
         }

         var10000 = this;
      }

      label56: {
         label55: {
            label60: {
               int var3 = var10000.M - this.H;
               if (!var1) {
                  if (var3 > 1200) {
                     this.q(false, a(-28394, 10759));
                     return;
                  }

                  this.p(a(-28405, 24624));
                  var10000 = this;
                  if (var1) {
                     break label60;
                  }

                  this.Q6 = true;
                  var3 = this.M % 20;
               }

               if (var3 != 0) {
                  var10000 = this;
                  if (var1) {
                     break label56;
                  }

                  if (this.n != null) {
                     break label55;
                  }
               }

               var10000 = this;
            }

            var10000.n = this.y(32);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.n == null) {
            this.J(this.Q8.player.getYRot(), 0.0F);
            return;
         }

         var10000 = this;
      }

      float[] var2 = h_.J(var10000.Q8.player.getEyePosition(), this.n);
      var10000 = this;
      if (!var1) {
         this.J(var2[0], 0.0F);
         if (!(Math.abs(Mth.wrapDegrees(var2[0] - this.Q8.player.getYRot())) < 30.0F)) {
            return;
         }

         var10000 = this;
      }

      var10000.a = true;
   }

   private Vec3 y(int var1) {
      int var3 = this.Q8.player.getBlockX();
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var4 = this.Q8.player.getBlockZ();
      boolean var2 = (var10000 != 0);
      Vec3 var5 = null;
      double var6 = Double.MAX_VALUE;
      int var8 = -var1;

      label46:
      while (true) {
         var10000 = var8;

         label44:
         while (var10000 <= var1) {
            int var9 = -var1;

            while (var9 <= var1) {
               var10000 = this.U(var3 + var8, var4 + var9);
               if (var2) {
                  continue label44;
               }

               int var10 = var10000;
               label38:
               if (!var2) {
                  if (var10 != Integer.MIN_VALUE && this.j(var3 + var8, var10, var4 + var9) == com.larpclient.loader.features.q0.p.q.B) {
                     double var11 = var8 * var8 + var9 * var9;
                     if (var2) {
                        break label38;
                     }

                     if (var11 < var6) {
                        var6 = var11;
                        var5 = new Vec3(var3 + var8 + 0.5, var10, var4 + var9 + 0.5);
                     }
                  }

                  var9 += 2;
               }

               if (var2) {
                  break;
               }
            }

            var8 += 2;
            if (var2) {
               return var5;
            }
            continue label46;
         }

         return var5;
      }
   }

   public Input steeringKeys() {
      boolean var5 = false;
      j var2 = this;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = var2;
      if (!var1) {
         if (!var2.J()) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.Qa) {
            return null;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Q8.player == null) {
            return null;
         }

         var10000 = this;
      }

      label81: {
         Minecraft var3 = var10000.Q8;
         if (!var1) {
            if (var10000.Q8.player != var2.R) {
               return null;
            }

            var10000 = this;
            if (var1) {
               break label81;
            }

            var3 = this.Q8;
         }

         if (var3.player.tickCount != var2.QQ) {
            return null;
         }

         var10000 = var2;
      }

      var5 = var10000.a;
      label51:
      if (!var1) {
         if (!var10000.a) {
            var5 = var2.Q6;
            if (var1) {
               break label51;
            }

            if (!var2.Q6) {
               return null;
            }
         }

         var5 = qe.q();
      }

      if (!var1) {
         if (var5) {
            return null;
         }

         var5 = p7.U();
      }

      if (!var1) {
         if (var5) {
            return null;
         }

         var5 = com.larpclient.loader.features.q0.y.D() instanceof AbstractContainerScreen;
      }

      return !var5 ? new Input(var2.a, false, false, false, var2.Q6, false, false) : null;
   }

   private double E$D() {
      return Math.hypot(this.QT - this.Q8.player.getX(), this.Qk - this.Q8.player.getZ());
   }

   private double j(double var1) {
      double var3 = this.t(this.QT, this.Qk);
      double var5 = var3 + 14.0 + Math.max(0.0, var1 - 45.0) * 0.095 + 30.0;
      return Math.max(this.Qt == Level.END ? 150.0 : 140.0, Math.min((Double)this.q.getValue(), var5));
   }

   private double y$D() {
      double var1 = this.t(this.QT, this.Qk);
      double var3 = Math.max(0.0, this.Q8.player.getY() - var1 - 14.0);
      return 45.0 + var3 / 0.095 + 60.0;
   }

   private void e$V() {
      j var11 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      Vec3 var2 = this.Q8.player.position();
      if (!var1) {
         if (this.Qd != null) {
            double var8;
            label89: {
               label88: {
                  label87: {
                     double var3;
                     label97: {
                        label85: {
                           label98: {
                              var3 = Math.hypot(var2.x - this.Qd.x, var2.z - this.Qd.z);
                              Vec3 var10000 = this.QW;
                              if (!var1) {
                                 if (this.QW == null) {
                                    break label98;
                                 }

                                 var10000 = var2;
                              }

                              var8 = var10000.distanceTo(this.Qd.add(this.QW));
                              if (var1) {
                                 break label85;
                              }

                              if (var8 > 4.0) {
                                 var9 = this.R();
                                 if (var1) {
                                    break label97;
                                 }

                                 if (var9 != 0) {
                                    int var10 = this.M;
                                    int var10001 = this.Qn;
                                    if (!var1) {
                                       if (this.M - this.Qn > 200) {
                                          this.Qn = this.M;
                                          this.QB = 0;
                                       }

                                       var11 = this;
                                       if (var1) {
                                          break label88;
                                       }

                                       this.QB++;
                                       var10 = this.QB;
                                       var10001 = 3;
                                    }

                                    if (var10 < var10001) {
                                       break label87;
                                    }

                                    var11 = this;
                                    if (var1) {
                                       break label88;
                                    }

                                    if (this.M < this.Qu) {
                                       break label87;
                                    }

                                    this.Qu = this.M + 60;
                                    gw.C(this.T(), a(-28404, -19299), new Object[]{this.QB});
                                    if (!var1) {
                                       break label87;
                                    }
                                 }
                              }
                           }

                           var8 = var3;
                        }

                        if (var1) {
                           break label89;
                        }

                        double var14;
                        var9 = (var14 = var8 - 10.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                     }

                     if (var9 < 0) {
                        this.t += var3;
                     }
                  }

                  var11 = this;
               }

               var8 = (Math.hypot(var11.QT - this.Qd.x, this.Qk - this.Qd.z) - this.E$D()) * 20.0;
            }

            double var13;
            label53: {
               double var5 = var8;
               var13 = this.l;
               if (!var1) {
                  if (this.l == 0.0) {
                     var13 = var5;
                     break label53;
                  }

                  var13 = this.l * 0.97;
               }

               var13 += var5 * 0.03;
            }

            this.l = var13;
         }

         this.Qd = var2;
         this.QW = this.Q8.player.getDeltaMovement();
      }

      float var7 = this.Q8.player.getHealth();
      if (!var1) {
         if (var7 < this.S) {
            this.Qr = this.M;
         }

         this.S = var7;
      }
   }

   private String g() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      double var2 = this.E$D();
      StringBuilder var4 = new StringBuilder(s7.N(var2)).append(a(-28359, 3818));
      boolean var1 = var10000;
      j var5 = this;
      if (!var1) {
         if (!(this.l > 2.0)) {
            return var4.toString();
         }

         var5 = this;
      }

      if (var5.L != com.larpclient.s7.b.K) {
         var4.append(a(-28371, -4158)).append(hu.s((long)(var2 / this.l * 1000.0)));
      }

      return var4.toString();
   }

   private void q(boolean var1, String var2) {
      java.lang.String var9 = null;
      boolean var11 = false;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var3) {
         if (this.Qa) {
            String var4;
            String var5;
            String var14;
            label162: {
               var4 = hu.s(System.currentTimeMillis() - this.W);
               var5 = BlockPos.containing(this.Q8.player.position()).toShortString();
               var9 = s7.N(this.t);
               j var10003 = this;
               if (!var3) {
                  if (this.P <= 0) {
                     var14 = "";
                     break label162;
                  }

                  var10003 = this;
               }

               var14 = ", " + var10003.P + " XP bottles";
            }

            String var16;
            label169: {
               j var10004 = this;
               if (!var3) {
                  if (this.x <= 0L) {
                     var16 = "";
                     break label169;
                  }

                  var10004 = this;
               }

               label150: {
                  if (!var3) {
                     if (var10004.QV <= 0) {
                        var16 = "";
                        break label150;
                     }

                     var10004 = this;
                  }

                  var16 = var10004.QV + " rockets";
               }

               String var17;
               label144: {
                  label143: {
                     j var10005 = this;
                     if (!var3) {
                        if (this.QV <= 0) {
                           break label143;
                        }

                        var10005 = this;
                     }

                     if (var10005.D > 0) {
                        var17 = a(-28327, -20590);
                        break label144;
                     }
                  }

                  var17 = "";
               }

               String var18;
               label135: {
                  j var10006 = this;
                  if (!var3) {
                     if (this.D <= 0) {
                        var18 = "";
                        break label135;
                     }

                     var10006 = this;
                  }

                  var18 = var10006.D + " XP bottles";
               }

               var16 = ", bought " + var16 + var17 + var18 + " for " + com.larpclient.loader.features.q0.t.T(this.x);
            }

            String var7;
            label128: {
               label127: {
                  label170: {
                     String var6 = var9 + " blocks in " + var4 + ", " + this.Qj + " rockets" + var14 + var16;
                     var7 = var1
                        ? "arrived at " + s7.W(this.QT, this.Qk).replace(" ", a(-28231, 9807)) + ": " + var6 + "."
                        : "stopped at " + var5 + ", " + var2 + ". " + M(var6) + ".";
                     gw.C(this.T(), var1 ? a(-28321, 27048) : a(-28389, 9202), new Object[]{var7});
                     this.y(var7);
                     this.D(var1 ? com.larpclient.t.c.O : com.larpclient.t.c.m, M(var7));
                     this.p(var1 ? a(-28225, -283) : "Stopped: " + var2);
                     var10000 = this;
                     if (!var3) {
                        this.Qw = this.V();
                        if (!(Boolean)this.QR.getValue()) {
                           break label170;
                        }

                        var10000 = this;
                     }

                     if (!var3) {
                        if (var10000.Q8.getConnection() == null) {
                           break label170;
                        }

                        var10000 = this;
                     }

                     var11 = var10000.Q8.isLocalServer();
                     if (!var3) {
                        if (var11) {
                           break label170;
                        }

                        var11 = var1;
                     }

                     if (var3) {
                        break label128;
                     }

                     if (var11) {
                        break label127;
                     }

                     var11 = this.Q8.player.onGround();
                     if (var3) {
                        break label128;
                     }

                     if (var11) {
                        break label127;
                     }

                     var11 = this.Q8.player.isInWater();
                     if (var3) {
                        break label128;
                     }

                     if (var11) {
                        break label127;
                     }
                  }

                  var11 = false;
                  break label128;
               }

               var11 = true;
            }

            label172: {
               boolean var8 = var11;
               this.Qa = false;
               Object var12 = this;
               if (!var3) {
                  this.G();
                  if (var8) {
                     gw.C(this.T(), a(-28372, -17043), new Object[0]);
                     this.Q8.getConnection().getConnection().disconnect(Component.literal("Larp Auto Elytra Pilot: " + var7));
                     if (!var3) {
                        return;
                     }
                  }

                  var10000 = this;
                  if (var3) {
                     break label172;
                  }

                  var12 = this.QR.getValue();
               }

               if (!(Boolean)var12) {
                  return;
               }

               var10000 = this;
            }

            if (!var3) {
               if (!var10000.Q8.isLocalServer()) {
                  return;
               }

               var10000 = this;
            }

            gw.C(var10000.T(), a(-28345, -4664), new Object[0]);
            return;
         }

         var10000 = this;
      }

      var10000.G();
   }

   private void y(String var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var2) {
         if (this.Q8 == null) {
            return;
         }

         var10000 = this;
      }

      Minecraft var3 = var10000.Q8;
      if (!var2) {
         if (var10000.Q8.player == null) {
            return;
         }

         var3 = this.Q8;
      }

      var3.player.sendSystemMessage(Component.literal("Larp Auto Elytra Pilot: " + var1));
   }

   private void D(com.larpclient.t.c var1, String var2) {
      int var6 = 0;
      boolean var3;
      Object var10000;
      var3 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label49:
      if (!var3) {
         gw.C(this.T(), a(-28408, 12795), new Object[]{var2});
         if (var2.equals(this.QS)) {
            var10000 = this;
            if (var3) {
               break label49;
            }

            if (this.M - this.Qf < 100) {
               return;
            }
         }

         this.QS = var2;
         this.Qf = this.M;
         var10000 = this.Qh.getValue();
      }

      String var4 = (String)var10000;
      byte var5 = -1;
      var6 = var4.hashCode();
      label42:
      if (!var3) {
         switch (var6) {
            case 80979463:
               var6 = (byte)((byte)(var4.equals(a(-28237, 1449)) ? 1 : 0) ? 1 : 0);
               if (var3) {
                  break label42;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 0;
               if (!var3) {
                  break;
               }
            case 2099064:
               var6 = (byte)((byte)(var4.equals(a(-28369, -8040)) ? 1 : 0) ? 1 : 0);
               if (var3) {
                  break label42;
               }

               if (var6 != 0) {
                  var5 = 1;
               }
         }

         var6 = var5;
      }

      switch (var6) {
         case 0:
            com.larpclient.t.i().p(a(-28397, 16583), var2, var1, 5000L);
            if (!var3) {
               break;
            }
         case 1:
            this.y(var2.substring(0, 1).toLowerCase(Locale.ROOT) + var2.substring(1));
      }
   }

   private static String M(String var0) {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      String var10000 = var0;
      if (!var1) {
         if (var0.isEmpty()) {
            return var0;
         }

         var10000 = var0.substring(0, 1).toUpperCase(Locale.ROOT);
      }

      return var10000 + var0.substring(1);
   }

   public void draw() {
      Vec3 var11 = null;
      boolean var1;
      j var9;
      label95: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         Object var10000 = this;
         if (!var1) {
            if (!this.e()) {
               return;
            }

            var9 = this;
            if (var1) {
               break label95;
            }

            var10000 = this.Ql.getValue();
         }

         if (!(Boolean)var10000) {
            return;
         }

         var9 = this;
      }

      if (!var1) {
         if (!var9.J()) {
            return;
         }

         var9 = this;
      }

      if (!var1) {
         if (!var9.Qa) {
            return;
         }

         var9 = this;
      }

      if (var9.Q8.level == this.Qq) {
         try {
            label66: {
               int var2 = mk.J(0.25);
               double var3 = this.t(this.QT, this.Qk);
               Gizmos.line(new Vec3(this.QT, var3, this.Qk), new Vec3(this.QT, var3 + 256.0, this.Qk), gb.n(var2, 0.9), 3.0F).setAlwaysOnTop();
               Vec3 var5 = this.Q8.player.position();
               if (!var1) {
                  Vec3 var10001;
                  int var10002;
                  float var10003;
                  label63: {
                     if (!this.I.isEmpty()) {
                        var9 = this;
                        if (var1) {
                           break label66;
                        }

                        if (this.L != com.larpclient.s7.b.u) {
                           var9 = this;
                           if (var1) {
                              break label66;
                           }

                           if (this.Q8.player.isFallFlying()) {
                              for (Vec3 var7 : this.I) {
                                 var11 = var5;
                                 var10001 = var7;
                                 var10002 = gb.n(var2, 0.8);
                                 var10003 = 2.0F;
                                 if (var1) {
                                    break label63;
                                 }

                                 Gizmos.line(var5, var7, var10002, 2.0F).setAlwaysOnTop();
                                 var5 = var7;
                                 if (var1) {
                                    break;
                                 }
                              }
                           }
                        }
                     }

                     var11 = var5;
                     var10001 = new Vec3(this.QT, Math.max(var3, var5.y - 40.0), this.Qk);
                     var10002 = gb.n(var2, 0.35);
                     var10003 = 1.5F;
                  }

                  GizmoProperties var12 = Gizmos.line(var11, var10001, var10002, var10003);
                  if (var1) {
                     return;
                  }

                  var12.setAlwaysOnTop();
               }

               var9 = this;
            }

            if (var9.QJ != null) {
               Gizmos.cuboid(
                     new AABB(this.QJ.x - 1.5, this.QJ.y, this.QJ.z - 1.5, this.QJ.x + 1.5, this.QJ.y + 0.1, this.QJ.z + 1.5),
                     GizmoStyle.strokeAndFill(-14249, 2.0F, 872400983)
                  )
                  .setAlwaysOnTop();
            }
         } catch (RuntimeException var8) {
            gw.f(this.T(), a(-28294, -1888), var8);
         }
      }
   }

   public com.larpclient.hu.g hudCard() {
      double var8 = 0;
      boolean var1;
      j var6;
      label76: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         Object var10000 = this;
         if (!var1) {
            if (!this.e()) {
               return null;
            }

            var6 = this;
            if (var1) {
               break label76;
            }

            var10000 = this.Qe.getValue();
         }

         if (!(Boolean)var10000) {
            return null;
         }

         var6 = this;
      }

      if (!var1) {
         if (!var6.J()) {
            return null;
         }

         var6 = this;
      }

      if (!var1) {
         if (!var6.Qa) {
            return null;
         }

         var6 = this;
      }

      if (!var1) {
         if (var6.Q8.level != this.Qq) {
            return null;
         }

         var6 = this;
      }

      label49: {
         double var7 = var6.Qz;
         if (!var1) {
            if (var6.Qz <= 0.0) {
               var8 = -1.0;
               break label49;
            }

            var7 = 1.0 - this.E$D() / this.Qz;
         }

         var8 = Math.clamp(var7, 0.0, 1.0);
      }

      double var2 = var8;
      int var4 = this.F();
      String var5 = this.V();
      return new com.larpclient.hu.g(
         this.g(),
         var2 < 0.0 ? "" : Math.round(var2 * 100.0) + "%",
         var5 != null && !var5.isBlank() ? var5 : a(-28323, 12801),
         r7.H(this.Q8.player) + " rockets" + (var4 >= 0 ? ", elytra " + var4 + "/" + this.N() : ""),
         var2
      );
   }

   public com.larpclient.s7.b state() {
      return this.L;
   }

   public boolean flying() {
      return this.Qa;
   }

   public double distanceLeft() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      j var10000 = this;
      if (!var1) {
         if (!this.Qa) {
            return -1.0;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Q8 == null) {
            return -1.0;
         }

         var10000 = this;
      }

      if (var1) {
         return var10000.E$D();
      } else {
         return var10000.Q8.player != null ? this.E$D() : -1.0;
      }
   }

   public int rocketsUsed() {
      return this.Qj;
   }

   public Vec3 landingSpot() {
      return this.QJ;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public enum g {
      a(),
      F(),
      j(),
      g(),
      T(),
      N();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum i {
      E(),
      X(),
      F();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public static class x { public x(Object... args) {} }
}
