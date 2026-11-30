package com.larpclient.loader.features.q2;

import com.larpclient.by;
import com.larpclient.ek;
import com.larpclient.gf;
import com.larpclient.gw;
import com.larpclient.h_;
import com.larpclient.hj;
import com.larpclient.k7;
import com.larpclient.m3;
import com.larpclient.m_;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.rj;
import com.larpclient.rm;
import com.larpclient.h_.d;
import com.larpclient.loader.pm;
import com.larpclient.loader.features.q2.b_.e;
import com.larpclient.loader.features.q2.b_.k;
import com.larpclient.loader.pm.j;
import com.larpclient.module.vq;
import com.larpclient.module.w0;
import com.larpclient.rj.g;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class b_ implements pm {
   public static final int y = 3;
   public static final int ko = 2;
   public static final int u = 12;
   public static final double kd = 2.85;
   public static final double Q = 3.0;
   public static final double H = 3.85;
   public static final double W = 3.5;
   public static final double Z = 7.5;
   public static final float T = 0.5F;
   public static final float I = 0.045F;
   public static final float X = 110.0F;
   public static final float o = 1.5F;
   public static final float d = 6.0F;
   public static final float kG = 1.1F;
   public static final long S = 80L;
   public static final long L = 300L;
   public static final long ky = 1200L;
   public static final long f = 900L;
   private final Minecraft a = Minecraft.getInstance();
   private j kP;
   private m3 m;
   private final Random E = new Random();
   private final hj J = new hj();
   private final gf kL = new gf();
   private b_.q b;
   private String s;
   private long F;
   private long P;
   private long t;
   private long n;
   private long x;
   private long U;
   private long q;
   private long e;
   private long l;
   private long w;
   private long R;
   private long g;
   private long k;
   private long p;
   private long kF;
   private long O;
   private int r = Integer.MIN_VALUE;
   private int ke = Integer.MIN_VALUE;
   private BlockPos B;
   private BlockPos c;
   private BlockPos D;
   private BlockPos K;
   private long kg;
   private long kh;
   private long ka;
   private Vec3 C;
   private LivingEntity kX;
   private LivingEntity N;
   private long kU;
   private final Map<String, Long> kK = new HashMap<>();
   private final Map<Integer, Long> Y = new HashMap<>();
   private final Map<BlockPos, Long> v = new HashMap<>();
   private final Map<Integer, Vec3> kz = new HashMap<>();
   private final Set<Integer> V = new HashSet<>();
   private double kt = 1.0;
   private double z = 1.0;
   private long h;
   private Object i;
   private Object A;
   private int G;
   private Object j;
   private long M;
   private String k8 = a(9093, 25058);
   private String km = "";
   private static  String[] ab;
   private static  String[] bb;

   private void Q(j var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      b_ var10000 = this;
      if (var2 == 0) {
         this.kP = var1;
         if (this.m != null) {
            return;
         }

         var10000 = this;
      }

      var10000.m = new m3(var1.module());
   }

   private void W(String var1) {
      this.k8 = var1;
      this.kP.status(var1);
   }

   private long t(double var1, double var3) {
      return vq.D(var1, var3, this.E.nextDouble());
   }

   private static long w() {
      return System.nanoTime() / 1000000L;
   }

   public k7 returnTurn() {
      return this.kL;
   }

   public void reset(j var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      this.Q(var1);
      if (var2 == 0) {
         this.h();
         this.Q();
         if (this.m.k()) {
            this.m.g(this.a, false);
         }

         this.K = null;
         this.N = null;
         this.kX = null;
         this.s = null;
         this.B = this.c = this.D = null;
         this.C = null;
         this.F = this.P = this.n = this.x = this.U = this.q = 0L;
         this.e = this.l = this.w = this.R = 0L;
         this.g = this.k = this.p = this.kF = this.O = 0L;
         this.kg = this.kh = this.ka = this.kU = this.M = 0L;
         this.r = this.ke = Integer.MIN_VALUE;
         this.kK.clear();
         this.Y.clear();
         this.v.clear();
         this.kz.clear();
         this.V.clear();
         this.kt = this.z = 1.0;
         this.h = 0L;
         this.k8 = a(9129, 22390);
      }
   }

   public void forget() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      b_ var10000 = this;
      if (var1 == 0) {
         if (this.kP == null) {
            return;
         }

         var10000 = this;
      }

      var10000.reset(this.kP);
   }

   public void killPauseOff() {
      this.M = 0L;
   }

   public void rotationChanged(j var1) {
      this.Q(var1);
      this.h();
      this.Q();
   }

   private void Q() {
      this.i = this.A = null;
      qe.i(com.larpclient.qe.i.p);
   }

   public boolean holdsView(j var1, LocalPlayer var2, ClientLevel var3) {
      int var4;
      Object var5;
      label52: {
         var4 = com.larpclient.loader.features.q2.f.p;
         var5 = var2;
         if (var4 == 0) {
            if (var2 == null) {
               return false;
            }

            var5 = this;
            if (var4 != 0) {
               break label52;
            }

            var5 = this.i;
         }

         if (var5 != var2) {
            return false;
         }

         var5 = (Z)this.A;
      }

      if (var5 == var3) {
         var5 = var2.tickCount;
         b_ var10001 = this;
         if (var4 == 0) {
            if (var2.tickCount < this.G) {
               return false;
            }

            var5 = var2.tickCount;
            if (var4 != 0) {
               return (var2.tickCount != 0);
            }

            var10001 = this;
         }

         if (var5 - var10001.G > 1) {
            long var7;
            var5 = (var7 = w() - this.n - 80L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
            if (var4 != 0) {
               return (boolean)var8;
            }

            if (var8 >= 0) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void auraAttack(j var1, LivingEntity var2) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      this.Q(var1);
      long var4 = w();
      int var3 = var10000;
      this.l = var4;
      this.w = var4 + (long)var1.comboDuration();
      var10000 = (int)this.a.player;
      if (var3 == 0) {
         if (this.a.player != null) {
            this.r = this.a.player.tickCount;
         }

         var10000 = (int)var2;
      }

      if (var10000 != null) {
         this.kX = var2;
         this.kU = var4;
      }
   }

   public void localAttack(j var1, Player var2, Entity var3) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      this.Q(var1);
      int var4 = var10000;
      Entity var6 = var3;
      if (var4 == 0) {
         if (!(var3 instanceof LivingEntity)) {
            return;
         }

         var6 = var3;
      }

      LivingEntity var5 = (LivingEntity)var6;
      if (var4 == 0) {
         this.kX = var5;
         this.kU = w();
      }
   }

   public boolean yieldsKillAura(j var1) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      this.Q(var1);
      int var2 = var10000;
      boolean var3 = this.m.L();
      if (var2 == 0) {
         var3 = var3 || w() < this.w && this.b != null;
      }

      return var3;
   }

   private void w(long var1) {
      int var3 = com.larpclient.loader.features.q2.f.p;
      b_ var10000 = this;
      if (var3 == 0) {
         if (this.l == 0L) {
            return;
         }

         var10000 = this;
      }

      long var4 = (long)var10000.kP.comboDuration();
      this.w = Math.max(this.w, Math.min(var1 + 400L, this.l + var4 * 2L));
   }

   private boolean o(LivingEntity var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      LivingEntity var10000 = var1;
      if (var2 == 0) {
         if (!var1.isAlive()) {
            return false;
         }

         var10000 = var1;
      }

      boolean var3 = var10000.isRemoved();
      if (var2 == 0) {
         if (var3) {
            return false;
         }

         var3 = this.y(var1);
      }

      return var2 != 0 ? var3 : var3;
   }

   private boolean y(LivingEntity var1) {
      Player var8 = null;
      int var2;
      LivingEntity var5;
      label117: {
         var2 = com.larpclient.loader.features.q2.f.p;
         var5 = var1;
         if (var2 == 0) {
            if (var1 == this.a.player) {
               return false;
            }

            var5 = var1;
         }

         boolean var4 = var5.isSpectator();
         if (var2 != 0) {
            return var4;
         }

         if (!var4 && var1.level() == this.a.level) {
            double var10;
            int var11 = (var10 = this.a.player.distanceTo(var1) - this.kP.targetRange()) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (var2 != 0) {
               return (var11 != 0);
            }

            if (var11 <= 0) {
               var5 = this.a.player;
               if (var2 != 0) {
                  break label117;
               }

               if (!this.a.player.isAlliedTo(var1)) {
                  var5 = var1;
                  break label117;
               }
            }
         }

         return false;
      }

      boolean var6 = var5 instanceof Player;
      if (var2 == 0) {
         if (var6) {
            label96: {
               Player var3 = (Player)var1;
               boolean var7 = this.kP.players();
               if (var2 == 0) {
                  if (!var7) {
                     return false;
                  }

                  var8 = var3;
                  if (var2 != 0) {
                     break label96;
                  }

                  var7 = var3.getAbilities().invulnerable;
               }

               if (var7) {
                  return false;
               }

               var8 = var3;
            }

            boolean var9 = t(var8);
            if (var2 != 0) {
               return var9;
            }

            if (!var9) {
               return true;
            }

            return false;
         }

         var6 = this.kP.mobs();
      }

      if (var2 == 0) {
         if (!var6) {
            return false;
         }

         var6 = var1 instanceof Enemy;
      }

      return var2 != 0 ? var6 : var6;
   }

   private static boolean t(Player var0) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      w0 var2 = (w0)rm.O(w0.class);
      int var1 = var10000;
      w0 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.p(var0.getName().getString());
      return var1 != 0 ? var4 : var4;
   }

   private LivingEntity y() {
      LivingEntity var2 = null;
      double var3 = Double.MAX_VALUE;
      int var1 = com.larpclient.loader.features.q2.f.p;
      Iterator var5 = this.a.level.entitiesForRendering().iterator();

      while (true) {
         if (var5.hasNext()) {
            Entity var6 = (Entity)var5.next();
            if (var1 != 0) {
               break;
            }

            Entity var10000 = var6;
            if (var1 == 0) {
               if (!(var6 instanceof LivingEntity)) {
                  continue;
               }

               var10000 = var6;
            }

            LivingEntity var7 = (LivingEntity)var10000;
            b_ var10 = this;
            if (var1 == 0) {
               if (!this.o(var7)) {
                  continue;
               }

               var10 = this;
            }

            label63: {
               double var8 = var10.a.player.distanceTo(var7);
               if (var1 == 0) {
                  if (!(var8 < var3)) {
                     break label63;
                  }

                  var3 = var8;
               }

               var2 = var7;
            }

            if (var1 == 0) {
               continue;
            }
         }

         if (var1 != 0) {
            return var2;
         }

         if (var2 != null) {
            if (var1 != 0) {
               return this.N;
            }

            if (this.N != null) {
               if (var1 != 0) {
                  return this.N;
               }

               if (this.N != var2) {
                  b_ var12 = this;
                  if (var1 == 0) {
                     if (!this.o(this.N)) {
                        break;
                     }

                     var12 = this;
                  }

                  if (var1 != 0) {
                     return var12.a.player;
                  }

                  if (var12.a.player.distanceTo(this.N) <= var3 + 1.0) {
                     return this.N;
                  }
               }
            }
         }
         break;
      }

      return var2;
   }

   private static float g(LivingEntity var0) {
      return var0.getHealth() + var0.getAbsorptionAmount();
   }

   public static boolean R(float var0, float var1, float var2, float var3, float var4, float var5, boolean var6, float var7, boolean var8) {
      int var9 = com.larpclient.loader.features.q2.f.p;
      int var10000 = (var8 ? 1 : 0);
      if (var9 == 0) {
         if (var8 == false) {
            var2 += 1.5F;
            var4 += 1.5F;
            var5 -= 1.5F;
            var7 += 1.5F;
         }

         float var12;
         var10000 = (var12 = var0 - var2) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
      }

      if (var9 == 0) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      int var10;
      var10 = var10000;
      var10000 = var10;
      label59:
      if (var9 == 0) {
         if (var10 == 0) {
            float var13;
            var10000 = (var13 = var0 - var4) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
            if (var9 != 0) {
               break label59;
            }

            if (var10000 < 0) {
               return false;
            }
         }

         var10000 = (var6 ? 1 : 0);
      }

      label52:
      if (var9 == 0) {
         if (var10000 != 0) {
            float var14;
            var10000 = (var14 = var1 - (var3 - var7)) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
            if (var9 != 0) {
               break label52;
            }

            if (var10000 >= 0) {
               return false;
            }
         }

         var10000 = var10;
      }

      if (var9 == 0) {
         if (var10000 == 0) {
            float var15;
            var10000 = (var15 = var1 - var5) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
            if (var9 != 0) {
               return (var10000 != 0);
            }

            if (var10000 > 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private boolean M(b_.q var1, float var2, float var3, boolean var4) {
      return R(
         var2,
         var3,
         g(var1.u),
         g(this.a.player),
         (float)this.kP.minDamage(),
         (float)this.kP.maxSelf(),
         this.kP.antiSuicide(),
         (float)this.kP.safetyMargin(),
         var4
      );
   }

   public static Vec3 j(double var0, double var2) {
      double var5 = var0 * 2.0;
      int var4 = com.larpclient.loader.features.q2.f.p;
      double var7 = var2 * 2.0;
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      if (var4 == 0) {
         if (!(var9 > 0.7)) {
            return new Vec3(var5, 0.0, var7);
         }

         var5 *= 0.7 / var9;
      }

      var7 *= 0.7 / var9;
      return new Vec3(var5, 0.0, var7);
   }

   private float f(Vec3 var1, LivingEntity var2, BlockPos var3) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      float var5 = com.larpclient.loader.features.q2.a.E(var2, var1, var3, Vec3.ZERO);
      int var4 = var10000;
      float var7 = var5;
      if (var4 == 0) {
         if (!(var5 <= 0.0F)) {
            Vec3 var6 = j(var2.getX() - var2.xo, var2.getZ() - var2.zo);
            if (var6.lengthSqr() < 0.0025) {
               return var5;
            }

            return (var5 + com.larpclient.loader.features.q2.a.E(var2, var1, var3, var6)) * 0.5F;
         }

         var7 = 0.0F;
      }

      return var7;
   }

   private float e(Vec3 var1, BlockPos var2) {
      return com.larpclient.loader.features.q2.a.E(this.a.player, var1, var2, Vec3.ZERO) * 1.1F;
   }

   private boolean E(Vec3 var1, BlockPos var2) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      Iterator var4 = this.a.level.players().iterator();
      int var3 = var10000;

      while (var4.hasNext()) {
         Player var5 = (Player)var4.next();
         Player var7 = var5;
         if (var3 == 0) {
            if (var5 == this.a.player) {
               continue;
            }

            var7 = var5;
         }

         if (var3 == 0) {
            if (!var7.isAlive()) {
               continue;
            }

            var7 = var5;
         }

         if (var3 == 0) {
            if (var7.position().distanceTo(var1) > 12.0) {
               continue;
            }

            var7 = var5;
         }

         if (var3 == 0) {
            if (!t(var7)) {
               continue;
            }

            var7 = var5;
         }

         label74: {
            float var6 = com.larpclient.loader.features.q2.a.E(var7, var1, var2, Vec3.ZERO);
            float var8 = var6;
            if (var3 == 0) {
               if (!(var6 > 0.0F)) {
                  break label74;
               }

               var8 = var6;
            }

            double var10;
            var10000 = (var10 = var8 - this.kP.maxFriendDamage()) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (var3 != 0) {
               return (var10000 != 0);
            }

            if (var10000 > 0) {
               return true;
            }

            float var11;
            var10000 = (var11 = var6 - g(var5)) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
            if (var3 != 0) {
               return (var10000 != 0);
            }

            if (var10000 >= 0) {
               return true;
            }
         }

         if (var3 != 0) {
            break;
         }
      }

      return false;
   }

   private double T() {
      return Math.min(this.kP.breakRange(), this.a.player.entityInteractionRange());
   }

   private double S() {
      return Math.min(3.0, this.a.player.blockInteractionRange());
   }

   private double W() {
      return Math.min(2.85, this.a.player.blockInteractionRange());
   }

   private long Z() {
      long var2 = 50L;
      int var1 = com.larpclient.loader.features.q2.f.p;
      Minecraft var10000 = this.a;
      if (var1 == 0) {
         if (this.a.getConnection() == null) {
            return Math.clamp(var2 + 25L, 50, 300);
         }

         var10000 = this.a;
      }

      PlayerInfo var4 = var10000.getConnection().getPlayerInfo(this.a.player.getUUID());
      PlayerInfo var5 = var4;
      if (var1 == 0) {
         if (var4 == null) {
            return Math.clamp(var2 + 25L, 50, 300);
         }

         var5 = var4;
      }

      var2 = var5.getLatency();
      return Math.clamp(var2 + 25L, 50, 300);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Vec3 R(BlockPos var0, Direction var1, double var2, double var4) {
      double var7;
      double var9;
      double var11;
      label22: {
         int var6;
         label21: {
            int var10000 = com.larpclient.loader.features.q2.f.p;
            var7 = var0.getX() + 0.5 + var1.getStepX() * 0.5;
            var6 = var10000;
            var9 = var0.getY() + 0.5 + var1.getStepY() * 0.5;
            var11 = var0.getZ() + 0.5 + var1.getStepZ() * 0.5;
            if (var6 == 0) {
               switch (((com.larpclient.loader.features.q2.b_.e)null).g[var1.getAxis().ordinal()]) {
                  case 1:
                     var9 += var2;
                     var11 += var4;
                     break;
                  case 2:
                     break label21;
                  case 3:
                     break label22;
                  default:
                     return new Vec3(var7, var9, var11);
               }
            }

            if (var6 == 0) {
               return new Vec3(var7, var9, var11);
            }
         }

         var7 += var2;
         var11 += var4;
         if (var6 == 0) {
            return new Vec3(var7, var9, var11);
         }
      }

      var7 += var2;
      var9 += var4;
      return new Vec3(var7, var9, var11);
   }

   public static float[] b(Vec3 var0, Vec3 var1) {
      Vec3 var2 = var1.subtract(var0);
      double var3 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
      return new float[]{(float)Math.toDegrees(Math.atan2(-var2.x, var2.z)), (float)(-Math.toDegrees(Math.atan2(var2.y, var3)))};
   }

   private double[] H(String var1) {
      String var6 = null;
      int var2 = com.larpclient.loader.features.q2.f.p;
      int var10000 = (this.kP.humanize() ? 1 : 0);
      if (var2 == 0) {
         label23:
         if (var10000 != 0) {
            label29: {
               var10000 = (this.kP.randomAim() ? 1 : 0);
               if (var2 == 0) {
                  if (var10000 == 0) {
                     break label23;
                  }

                  var6 = var1;
                  if (var2 != 0) {
                     break label29;
                  }

                  var10000 = var1.length();
               }

               var6 = var10000 > 2 ? var1.substring(2) : var1;
            }

            String var3 = var6;
            Random var4 = new Random(var3.hashCode() * 31L + this.t);
            return new double[]{(var4.nextDouble() * 2.0 - 1.0) * 0.15, (var4.nextDouble() * 2.0 - 1.0) * 0.15};
         }

         var10000 = 2;
      }

      double[] var7 = new double[var10000];
      var7[0] = 0.0;
      var7[1] = 0.0;
      return var7;
   }

   private boolean L(Vec3 var1, Vec3 var2) {
      return this.a.level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, this.a.player)).getType() == Type.MISS;
   }

   private boolean W(Vec3 var1, BlockPos var2, Direction var3, Vec3 var4) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      Vec3 var6 = var4.subtract(var1);
      int var5 = var10000;
      double var7 = var6.length();
      double var13;
      var10000 = (var13 = var7 - 1.0E-4) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
      if (var5 == 0) {
         if (var10000 >= 0) {
            BlockHitResult var9 = this.a.level.clip(new ClipContext(var1, var4.add(var6.scale(0.15 / var7)), Block.OUTLINE, Fluid.NONE, this.a.player));
            BlockHitResult var11 = var9;
            if (var5 == 0) {
               if (var9.getType() != Type.BLOCK) {
                  return false;
               }

               var11 = var9;
            }

            if (var5 == 0) {
               if (!var11.getBlockPos().equals(var2)) {
                  return false;
               }

               var11 = var9;
            }

            if (var11.getDirection() == var3) {
               return true;
            }

            return false;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private static boolean a(BlockState var0) {
      int var1 = com.larpclient.loader.features.q2.f.p;
      boolean var10000 = var0.is(Blocks.OBSIDIAN);
      if (var1 == 0) {
         if (!var10000) {
            var10000 = var0.is(Blocks.CRYING_OBSIDIAN);
            if (var1 != 0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0.is(Blocks.BEDROCK);
               if (var1 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var0.is(Blocks.NETHERITE_BLOCK);
                  if (var1 != 0) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var0.is(Blocks.ANCIENT_DEBRIS);
                     if (var1 != 0) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = var0.is(Blocks.REINFORCED_DEEPSLATE);
                        if (var1 != 0) {
                           return var10000;
                        }

                        if (!var10000) {
                           return false;
                        }
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private static boolean K(BlockState var0) {
      int var1 = com.larpclient.loader.features.q2.f.p;
      boolean var10000 = var0.is(Blocks.OBSIDIAN);
      if (var1 == 0) {
         if (!var10000) {
            var10000 = var0.is(Blocks.BEDROCK);
            if (var1 != 0) {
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

   private boolean e(BlockPos var1, BlockState var2, long var3) {
      int var5;
      int var6;
      label39: {
         var5 = com.larpclient.loader.features.q2.f.p;
         if (this.C != null) {
            long var7;
            var6 = (var7 = var3 - this.ka - (this.Z() + 250L)) == 0L ? 0 : (var7 < 0L ? -1 : 1);
            if (var5 != 0) {
               return (var6 != 0);
            }

            if (var6 <= 0) {
               var6 = (a(var2) ? 1 : 0);
               if (var5 != 0) {
                  break label39;
               }

               if (var6 == 0) {
                  double var8;
                  var6 = (var8 = Vec3.atCenterOf(var1).distanceToSqr(this.C) - 16.0) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
                  break label39;
               }
            }
         }

         return false;
      }

      if (var5 == 0) {
         var6 = var6 <= 0 ? 1 : 0;
      }

      return (var6 != 0);
   }

   private boolean a(AABB var1) {
      AABB var3 = this.a.player.getBoundingBox();
      int var10000 = com.larpclient.loader.features.q2.f.p;
      Vec3 var4 = this.a.player.getDeltaMovement();
      int var2 = var10000;
      boolean var5 = var3.intersects(var1);
      if (var2 == 0) {
         if (!var5) {
            var5 = var3.move(var4.x, var4.y, var4.z).intersects(var1);
            if (var2 != 0) {
               return var5;
            }

            if (!var5) {
               return false;
            }
         }

         var5 = true;
      }

      return var5;
   }

   private boolean R(List<Entity> var1, BlockPos var2, long var3) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      Long var6 = this.v.get(var2);
      int var5 = var10000;
      if (var6 != null) {
         long var15;
         var10000 = (var15 = var3 - var6 - this.Z()) == 0L ? 0 : (var15 < 0L ? -1 : 1);
         if (var5 != 0) {
            return (var10000 != 0);
         }

         if (var10000 < 0) {
            return true;
         }
      }

      AABB var7 = new AABB(var2.getX(), var2.getY() + 1, var2.getZ(), var2.getX() + 1, var2.getY() + 3, var2.getZ() + 1);
      boolean var11 = this.a(var7);
      if (var5 == 0) {
         if (!var11) {
            Iterator var8 = var1.iterator();

            while (true) {
               if (var8.hasNext()) {
                  label82: {
                     Entity var9 = (Entity)var8.next();
                     Entity var12 = var9;
                     if (var5 == 0) {
                        var11 = var9.isRemoved();
                        if (var5 != 0) {
                           break;
                        }

                        if (var11) {
                           break label82;
                        }

                        var12 = var9;
                     }

                     if (var5 == 0) {
                        if (var12 == this.a.player) {
                           break label82;
                        }

                        var12 = var9;
                     }

                     label57: {
                        if (var5 == 0) {
                           if (var12 instanceof EndCrystal) {
                              var11 = this.Y.containsKey(var9.getId());
                              if (var5 != 0) {
                                 break label57;
                              }

                              if (var11) {
                                 break label82;
                              }
                           }

                           var12 = var9;
                        }

                        var11 = var12.getBoundingBox().intersects(var7);
                     }

                     if (var5 != 0) {
                        return var11;
                     }

                     if (var11) {
                        return true;
                     }
                  }

                  if (var5 == 0) {
                     continue;
                  }
               }

               var11 = false;
               break;
            }

            return var11;
         }

         var11 = true;
      }

      return var11;
   }

   private boolean W(List<Entity> var1, BlockPos var2) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      AABB var4 = new AABB(var2);
      int var3 = var10000;
      boolean var7 = this.a(var4);
      if (var3 == 0) {
         if (!var7) {
            Iterator var5 = var1.iterator();

            while (true) {
               if (var5.hasNext()) {
                  label68: {
                     Entity var6 = (Entity)var5.next();
                     Entity var8 = var6;
                     if (var3 == 0) {
                        var7 = var6.isRemoved();
                        if (var3 != 0) {
                           break;
                        }

                        if (var7) {
                           break label68;
                        }

                        var8 = var6;
                     }

                     if (var3 == 0) {
                        if (var8.isSpectator()) {
                           break label68;
                        }

                        var8 = var6;
                     }

                     if (var3 == 0) {
                        if (var8 == this.a.player) {
                           break label68;
                        }

                        var8 = var6;
                     }

                     if (var3 == 0) {
                        if (var8 instanceof ItemEntity) {
                           break label68;
                        }

                        var8 = var6;
                     }

                     var7 = var8.getBoundingBox().intersects(var4);
                     if (var3 != 0) {
                        return var7;
                     }

                     if (var7) {
                        return true;
                     }
                  }

                  if (var3 == 0) {
                     continue;
                  }
               }

               var7 = false;
               break;
            }

            return var7;
         }

         var7 = true;
      }

      return var7;
   }

   private boolean F(BlockPos var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      b_ var10000 = this;
      if (var2 == 0) {
         if (this.B == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var3 = var10000.B.equals(var1);
      return var2 != 0 ? var3 : var3;
   }

   public void tick(j var1) {
      this.Q(var1);
      long var2 = w();
      this.x(var2);
      this.q(var2);
   }

   private void x(long var1) {
      byte var10000 = 0;
      int var3;
      b_ var4;
      label40: {
         var3 = com.larpclient.loader.features.q2.f.p;
         var10000 = this.Y.values().removeIf(var2 -> {
            int var3x = com.larpclient.loader.features.q2.f.p;
            long var4x;
            int var10000x = (var4x = var1 - var2 - 300L) == 0L ? 0 : (var4x < 0L ? -1 : 1);
            if (var3x == 0) {
               var10000x = var10000x > 0 ? 1 : 0;
            }

            return (var10000x != 0);
         });
         label35:
         if (var3 == 0) {
            this.v.values().removeIf(var2 -> {
               int var3x = com.larpclient.loader.features.q2.f.p;
               long var4x;
               int var10000x = (var4x = var1 - var2 - 600L) == 0L ? 0 : (var4x < 0L ? -1 : 1);
               if (var3x == 0) {
                  var10000x = var10000x > 0 ? 1 : 0;
               }

               return (var10000x != 0);
            });
            this.kK.values().removeIf(var2 -> {
               int var3x = com.larpclient.loader.features.q2.f.p;
               long var4x;
               int var10000x = (var4x = var2 - var1) == 0L ? 0 : (var4x < 0L ? -1 : 1);
               if (var3x == 0) {
                  var10000x = var10000x < 0 ? 1 : 0;
               }

               return (var10000x != 0);
            });
            if (this.c != null) {
               long var5;
               var10000 = (byte)((var5 = var1 - this.kg) == 0L ? 0 : (var5 < 0L ? -1 : 1));
               if (var3 != 0) {
                  break label35;
               }

               if (var10000 > 0) {
                  this.c = null;
               }
            }

            var4 = this;
            if (var3 != 0) {
               break label40;
            }

            var10000 = (byte)((byte)(this.m.k() ? 1 : 0) ? 1 : 0);
         }

         if (var10000 == 0) {
            return;
         }

         var4 = this;
      }

      if (var3 == 0) {
         if (var4.m.L()) {
            return;
         }

         this.m.g(this.a, false);
         var4 = this;
      }

      var4.O = 0L;
   }

   private void q(long var1) {
      long var13 = 0;
      int var3 = com.larpclient.loader.features.q2.f.p;
      b_ var10000 = this;
      if (var3 == 0) {
         if (!this.kP.ready()) {
            this.v(null, var1);
            this.Y(var1);
            this.W(a(9117, -1842));
            return;
         }

         var10000 = this;
      }

      long var4 = var10000.a.level.getGameTime();
      long var10 = var4;
      b_ var10001 = this;
      if (var3 == 0) {
         if (var4 < this.M) {
            this.v(null, var1);
            this.Y(var1);
            this.W(String.format(Locale.ROOT, a(9090, 14451), (this.M - var4) / 20.0));
            return;
         }

         var10 = var1;
         var10001 = this;
      }

      if (var10 < var10001.R) {
         this.v(null, var1);
         this.Y(var1);
         this.W(a(9119, -30348));
      } else {
         b_.q var6;
         label96: {
            label95: {
               var6 = this.O(var1);
               if (var3 == 0) {
                  if (var6 != null) {
                     break label95;
                  }

                  this.A(this.k8);
               }

               if (var3 == 0) {
                  break label96;
               }
            }

            this.A(String.format(Locale.ROOT, a(9112, -30881), var6.O, var6.o, var6.u.getName().getString(), var6.T));
         }

         var10000 = this;
         if (var3 == 0) {
            this.v(var6, var1);
            if (var6 == null) {
               if (var1 - this.n >= 80L) {
                  this.Y(var1);
               }

               return;
            }

            this.O = 0L;
            this.n = var1;
            this.F = var4;
            var10000 = this;
         }

         label103: {
            byte var12 = (byte)(var10000.kP.visible() ? 1 : 0);
            if (var3 == 0) {
               if (var12 == 0) {
                  this.z(var6, var1);
                  return;
               }

               var13 = var1;
               var10001 = this;
               if (var3 != 0) {
                  break label103;
               }

               long var20;
               var12 = (byte)((var20 = var1 - Math.max(this.q, this.U) - 1200L) == 0L ? 0 : (var20 < 0L ? -1 : 1));
            }

            if (var12 > 0) {
               this.kK.put(var6.g, var1 + 1200L);
               this.B = null;
               this.R = var1 + 400L;
               this.W("Nothing landed for 1.2 s; skipping " + this.b(var6));
               gw.C(a(9105, 22579), a(9097, -2915), new Object[]{1200L, this.b(var6), 1200L});
               this.v(null, var1);
               return;
            }

            var13 = this.P;
            var10001 = this;
         }

         long var7 = Math.max(var13, var10001.x);
         byte var9 = (byte)(this.U(var6) ? 1 : 0);
         long var14 = var1 - var7;
         byte var17 = var9;
         if (var3 == 0) {
            var17 = (byte)(var9 != 0 ? 250 : 500);
         }

         if (var14 > var17) {
            byte var10003 = var9;
            if (var3 == 0) {
               var10003 = (byte)(var9 != 0 ? 700 : 1200);
            }

            this.kK.put(var6.g, var1 + var10003);
            this.W((var9 != 0 ? a(9095, 15997) : a(9133, 16114)) + this.b(var6) + "; skipping it");
            String var15 = a(9105, 22579);
            String var18 = a(9098, 8770);
            Object[] var10002 = new Object[2];
            Object[] var19 = var10002;
            byte var10004 = 0;
            String var10005 = this.b(var6);
            if (var3 == 0) {
               var10002[0] = var10005;
               var19 = var10002;
               var10004 = 1;
               var10005 = var9 != 0 ? a(9111, -23839) : a(9128, -22687);
            }

            var19[var10004] = var10005;
            gw.a(var15, var18, var10002);
            this.v(null, var1);
         } else {
            this.z(var6, var1);
         }
      }
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String b(b_.q var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      b_.q var10000 = var1;
      if (var2 == 0) {
         switch (var1.O.ordinal()) {
            case 0:
               return "crystal at " + var1.w.blockPosition().below().toShortString();
            case 1:
               return "base " + var1.a.toShortString();
            case 2:
               var10000 = var1;
               break;
            default:
               throw new MatchException(null, null);
         }
      }

      return "obsidian at " + var10000.a.toShortString();
   }

   private void v(b_.q var1, long var2) {
      int var4;
      b_ var5;
      label73: {
         var4 = com.larpclient.loader.features.q2.f.p;
         b_.q var10000 = var1;
         if (var4 == 0) {
            if (var1 == null) {
               this.h();
               return;
            }

            var5 = this;
            if (var4 != 0) {
               break label73;
            }

            var10000 = this.b;
         }

         if (var10000 == null && var2 - this.n > 80L) {
            long var10001;
            label55: {
               label70: {
                  var5 = this;
                  var10001 = var2;
                  if (var4 == 0) {
                     this.q = var2;
                     this.t = this.E.nextLong();
                     var5 = this;
                     if (!this.kP.humanize()) {
                        break label70;
                     }

                     var10001 = var2;
                  }

                  if (var4 != 0) {
                     break label55;
                  }

                  if (var10001 >= this.w) {
                     var10001 = var2 + this.t(this.kP.reactionDelayMin(), this.kP.reactionDelayMax());
                     break label55;
                  }
               }

               var10001 = 0L;
            }

            var5.e = var10001;
         }

         var5 = this;
      }

      BlockPos var8;
      label40: {
         b_.q var7 = var1;
         if (var4 == 0) {
            if (var1.O == ((com.larpclient.loader.features.q2.b_.w)null).a) {
               var8 = var1.w.blockPosition().below();
               break label40;
            }

            var7 = var1;
         }

         var8 = var7.a;
      }

      var5.B = var8;
      if (var4 == 0) {
         if (!var1.g.equals(this.s)) {
            this.s = var1.g;
            this.P = var2;
            this.J.g();
         }

         this.b = var1;
      }
   }

   private void h() {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      this.b = null;
      this.j = null;
      int var1 = var10000;
      b_ var2 = this;
      if (var1 == 0) {
         this.J.g();
         if (this.kP == null) {
            return;
         }

         var2 = this;
      }

      q7.y(var2.kP.module());
   }

   private void n() {
      this.B = null;
      this.s = null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private b_.q O(long var1) {
      b_.q var31 = null;
      int var49 = 0;
      int var52 = 0;
      b_ var54 = null;
      byte var55 = 0;
      int var56 = 0;
      b_ var58 = null;
      int var3 = com.larpclient.loader.features.q2.f.p;
      LivingEntity var4 = this.y();
      if (var3 == 0) {
         if (var4 == null) {
            this.n();
            this.W(a(9100, 32483));
            return null;
         }

         this.N = var4;
      }

      Vec3 var5 = this.a.player.getEyePosition();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();

      for (Entity var9 : this.a.level.entitiesForRendering()) {
         Entity var10000 = var9;
         if (var3 == 0) {
            if (var9.isRemoved()) {
               continue;
            }

            var10000 = var9;
         }

         label579:
         if (var3 == 0) {
            if (var10000.distanceToSqr(var4) > 256.0) {
               var10000 = var9;
               if (var3 != 0) {
                  break label579;
               }

               if (var9.distanceToSqr(this.a.player) > 256.0) {
                  continue;
               }
            }

            var6.add(var9);
            var10000 = var9;
         }

         label587: {
            if (var3 == 0) {
               if (!(var10000 instanceof EndCrystal)) {
                  break label587;
               }

               var10000 = var9;
            }

            EndCrystal var10 = (EndCrystal)var10000;
            if (var3 == 0 && var10.isAlive()) {
               var7.add(var10);
            }
         }

         if (var3 != 0) {
            break;
         }
      }

      HashSet var29 = new HashSet();
      Iterator var30 = var7.iterator();

      label634: {
         EndCrystal var40;
         label631: {
            label549:
            while (true) {
               if (var30.hasNext()) {
                  EndCrystal var32 = (EndCrystal)var30.next();
                  Integer var10001 = var32.getId();
                  if (var3 != 0) {
                     var29.add(var10001);
                     if (var3 != 0) {
                        this.kz.clear();
                        var30 = var7.iterator();
                        if (!var30.hasNext()) {
                           break label634;
                        }

                        var40 = (EndCrystal)var30.next();
                        break label631;
                     }
                     break;
                  }

                  var29.add(var10001);
                  if (var3 == 0) {
                     continue;
                  }

                  var30 = this.kz.entrySet().iterator();
               } else {
                  var30 = this.kz.entrySet().iterator();
               }

               while (var30.hasNext()) {
                  Entry var41 = (Entry)var30.next();
                  if (var3 != 0) {
                     var40 = (EndCrystal)var41;
                     break label631;
                  }

                  Entry var33 = var41;
                  if (!var29.contains(var33.getKey())) {
                     this.Z((Vec3)var33.getValue(), var1);
                  }

                  if (var3 != 0) {
                     this.V.clear();
                     var30 = var7.iterator();
                     break label549;
                  }
               }

               this.V.clear();
               var30 = var7.iterator();
               break;
            }

            while (var30.hasNext()) {
               var40 = (EndCrystal)var30.next();
               if (var3 != 0) {
                  break label631;
               }

               EndCrystal var34 = var40;
               boolean var42 = this.kz.containsKey(var34.getId());
               if (var3 == 0) {
                  if (!var42) {
                     boolean var43 = var34.blockPosition().below().equals(this.D);
                     if (var3 == 0) {
                        if (var43) {
                           this.V.add(var34.getId());
                        }
                     }
                  }
               } else if (var3 == 0) {
                  if (var42) {
                     this.V.add(var34.getId());
                  }
               }

               if (var3 != 0) {
                  this.kz.clear();
                  var30 = var7.iterator();
                  if (!var30.hasNext()) {
                     break label634;
                  }

                  var40 = (EndCrystal)var30.next();
                  break label631;
               }
            }

            this.kz.clear();
            var30 = var7.iterator();
            if (!var30.hasNext()) {
               break label634;
            }

            var40 = (EndCrystal)var30.next();
         }

         while (true) {
            EndCrystal var35 = var40;
            this.kz.put(var35.getId(), var35.position());
            if (var3 != 0 || !var30.hasNext()) {
               break;
            }

            var40 = (EndCrystal)var30.next();
         }
      }

      label599: {
         var31 = new b_.q();
         b_.q var44 = var31;
         if (var3 == 0) {
            var31.u = var4;
            if (this.kP.weaknessBlocksAttack()) {
               break label599;
            }

            var44 = this.d(var4, var5, var7);
         }

         b_.q var36 = var44;
         if (var3 != 0) {
            return var36;
         }

         if (var36 != null) {
            return var36;
         }
      }

      LivingEntity var46 = var4;
      if (var3 == 0) {
         if (var4 != this.kX) {
            this.kX = var4;
            this.kU = 0L;
         }

         var46 = var4;
      }

      int var47 = (var46.onGround() ? 1 : 0);
      if (var3 == 0) {
         if (var47 == 0) {
            this.kU = var1;
         }

         long var66;
         var47 = (var66 = var1 - this.kU - 300L) == 0L ? 0 : (var66 < 0L ? -1 : 1);
      }

      if (var3 == 0) {
         var47 = var47 <= 0 ? 1 : 0;
      }

      int var37 = var47;
      b_ var48 = this;
      if (var3 == 0) {
         if (this.a.player.distanceTo(var4) > 7.5) {
            this.n();
            this.W(a(9118, -14152));
            return null;
         }

         var48 = this;
      }

      if (var3 == 0) {
         if (var48.k() == null) {
            this.W(a(9101, -18140));
            return null;
         }

         var48 = this;
      }

      label447: {
         label600: {
            var49 = (((var48.kP.placeObsidian() ? 1 : 0) != 0) ? 1 : 0);
            if (var3 == 0) {
               if (var49 == 0) {
                  break label600;
               }

               var49 = rj.g(Items.OBSIDIAN, this.kP.autoSwitch());
            }

            if (var3 != 0) {
               break label447;
            }

            if (var49 != -1) {
               var49 = 1;
               break label447;
            }
         }

         var49 = 0;
      }

      int var11 = var49;
      b_ var50 = this;
      if (var3 == 0) {
         if (this.D != null) {
            label603: {
               long var67;
               int var51 = (var67 = var1 - this.kh - this.Z()) == 0L ? 0 : (var67 < 0L ? -1 : 1);
               if (var3 == 0) {
                  if (var51 >= 0) {
                     break label603;
                  }

                  var51 = (var7.stream().anyMatch(var1x -> var1x.blockPosition().below().equals(this.D)) ? 1 : 0);
               }

               int var12 = var51;
               if (var3 != 0) {
                  return null;
               }

               if (var12 == 0) {
                  this.n = var1;
                  this.W(a(9108, -32189));
                  this.kP.highlight(this.D);
                  return null;
               }
            }

            this.D = null;
         }

         var50 = this;
      }

      label417: {
         if (var50.c != null) {
            long var68;
            var52 = (var68 = var1 - this.kg) == 0L ? 0 : (var68 < 0L ? -1 : 1);
            if (var3 != 0) {
               break label417;
            }

            if (var52 <= 0) {
               var52 = 1;
               break label417;
            }
         }

         var52 = 0;
      }

      int var38 = var52;
      float var13 = (float)this.kP.minDamage();
      float var14 = Math.min(var13, g(var4));
      ArrayList var15 = new ArrayList();
      ArrayList var16 = new ArrayList();
      BlockPos var17 = var4.blockPosition();
      Vec3 var18 = var4.position();
      int var19 = -3;

      while (var19 <= 3) {
         int var20 = -3;

         while (true) {
            if (var20 <= 3) {
               if (var3 != 0) {
                  break;
               }

               int var21 = -2;

               label401: {
                  while (var21 <= 0) {
                     BlockPos var22 = var17.offset(var19, var21, var20);
                     if (var3 != 0) {
                        break label401;
                     }

                     Vec3 var23 = Vec3.atBottomCenterOf(var22.above());
                     if (var3 == 0) {
                        label337:
                        if (!(var5.distanceToSqr(Vec3.atCenterOf(var22)) > 14.822500000000002)) {
                           label608: {
                              double var69;
                              int var53 = (var69 = var23.distanceToSqr(var18) - 12.25) == 0.0 ? 0 : (var69 < 0.0 ? -1 : 1);
                              if (var3 == 0) {
                                 if (var53 > 0) {
                                    break label337;
                                 }

                                 var54 = this;
                                 if (var3 != 0) {
                                    break label608;
                                 }

                                 var53 = (this.a.level.hasChunkAt(var22) ? 1 : 0);
                              }

                              if (var53 == 0) {
                                 break label337;
                              }

                              var54 = this;
                           }

                           if (var3 == 0) {
                              if (!var54.a.level.getWorldBorder().isWithinBounds(var22)) {
                                 break label337;
                              }

                              var54 = this;
                           }

                           byte var25;
                           label385: {
                              label610: {
                                 BlockState var24 = var54.a.level.getBlockState(var22);
                                 var25 = (byte)(K(var24) ? 1 : 0);
                                 var55 = var25;
                                 if (var3 == 0) {
                                    if (var25 != 0) {
                                       break label610;
                                    }

                                    var55 = (byte)((byte)(rj.K(var22) ? 1 : 0) ? 1 : 0);
                                 }

                                 if (var3 != 0) {
                                    break label385;
                                 }

                                 if (var55 != 0) {
                                    var55 = 1;
                                    break label385;
                                 }
                              }

                              var55 = 0;
                           }

                           byte var26;
                           var26 = var55;
                           var56 = var25;
                           label374:
                           if (var3 == 0) {
                              if (var25 == 0) {
                                 var56 = var26;
                                 if (var3 != 0) {
                                    break label374;
                                 }

                                 if (var26 == 0) {
                                    break label337;
                                 }
                              }

                              var56 = var26;
                           }

                           label611: {
                              label366:
                              if (var3 == 0) {
                                 label364: {
                                    if (var56 != 0) {
                                       int var57 = var11;
                                       if (var3 == 0) {
                                          if (var11 == 0) {
                                             break label337;
                                          }

                                          var57 = var38;
                                       }

                                       if (var3 == 0) {
                                          if (var57 != 0) {
                                             break label337;
                                          }

                                          var58 = this;
                                          if (var3 != 0) {
                                             break label364;
                                          }

                                          var57 = (this.kP.airborneOnly() ? 1 : 0);
                                       }

                                       if (var57 != 0) {
                                          var56 = var37;
                                          if (var3 != 0) {
                                             break label366;
                                          }

                                          if (var37 == 0) {
                                             var58 = this;
                                             if (var3 != 0) {
                                                break label364;
                                             }

                                             if (!this.F(var22)) {
                                                break label337;
                                             }
                                          }
                                       }
                                    }

                                    var58 = this;
                                 }

                                 if (var3 != 0) {
                                    break label611;
                                 }

                                 var56 = (byte)((byte)(var58.a.level.isEmptyBlock(var22.above()) ? 1 : 0) ? 1 : 0);
                              }

                              if (var56 == 0) {
                                 break label337;
                              }

                              var58 = this;
                           }

                           byte var59 = (byte)((byte)(var58.R(var6, var22, var1) ? 1 : 0) ? 1 : 0);
                           if (var3 == 0) {
                              if (var59 != 0) {
                                 break label337;
                              }

                              var59 = var26;
                           }

                           label343:
                           if (var3 == 0) {
                              if (var59 != 0) {
                                 var59 = (byte)(this.W(var6, var22) ? 1 : 0);
                                 if (var3 != 0) {
                                    break label343;
                                 }

                                 if (var59 != 0) {
                                    break label337;
                                 }
                              }

                              double var70;
                              var59 = (byte)((var70 = by.Z(var5, vq.x(var22)) - this.T()) == 0.0 ? 0 : (var70 < 0.0 ? -1 : 1));
                           }

                           if (var3 == 0) {
                              if (var59 > 0) {
                                 break label337;
                              }

                              var59 = var26;
                           }

                           String var27 = (var59 != 0 ? a(9134, -28142) : a(9115, -18074)) + var22.asLong();
                           label312:
                           if (!this.kK.containsKey(var27)) {
                              com.larpclient.loader.features.q2.b_.u var28 = new com.larpclient.loader.features.q2.b_.u();
                              var28.t = var22;
                              var28.T = ((var26 != 0) ? 1 : 0);
                              var28.F = var27;
                              var28.G = (float)(com.larpclient.loader.features.q2.a.l(var23.distanceTo(var18), 1.0) * 1.5);
                              float var71;
                              int var60 = (var71 = var28.G - var14) == 0.0F ? 0 : (var71 < 0.0F ? -1 : 1);
                              if (var3 == 0) {
                                 if (var60 < 0) {
                                    break label312;
                                 }

                                 var60 = var26;
                              }

                              (var60 != 0 ? var16 : var15).add(var28);
                           }
                        }

                        var21++;
                     }

                     if (var3 != 0) {
                        break;
                     }
                  }

                  var20++;
               }

               if (var3 == 0) {
                  continue;
               }
            }

            var19++;
            break;
         }

         if (var3 != 0) {
            break;
         }
      }

      com.larpclient.loader.features.q2.b_.u var39 = this.K(var15, var5, var4);
      com.larpclient.loader.features.q2.b_.u var61 = var39;
      if (var3 == 0) {
         label287:
         if (var39 == null) {
            int var62 = (var15.isEmpty() ? 1 : 0);
            if (var3 == 0) {
               if (var62 != 0) {
                  break label287;
               }

               var62 = var38;
            }

            if (var62 != 0) {
               this.W(a(9125, 10505));
               return null;
            }
         }

         var61 = var39;
      }

      if (var3 == 0) {
         if (var61 == null) {
            var39 = this.K(var16, var5, var4);
         }

         var61 = var39;
      }

      if (var61 != null) {
         var31.O = var39.T ? ((com.larpclient.loader.features.q2.b_.w)null).Y : ((com.larpclient.loader.features.q2.b_.w)null).k;
         var31.g = var39.F;
         var31.a = var39.t;
         var31.z = var39.O;
         var31.m = var39.f;
         var31.U = var39.c;
         var31.o = var39.l;
         var31.T = var39.Z;
         return var31;
      }

      String var65;
      label277: {
         label616: {
            ArrayList var63 = var15;
            if (var3 == 0) {
               if (!var15.isEmpty()) {
                  break label616;
               }

               var63 = var16;
            }

            int var64 = (var63.isEmpty() ? 1 : 0);
            if (var3 == 0) {
               if (var64 == 0) {
                  break label616;
               }

               var64 = var11;
            }

            if (var3 == 0) {
               if (var64 == 0) {
                  var65 = a(9126, -20942);
                  break label277;
               }

               var64 = (this.kP.airborneOnly() ? 1 : 0);
            }

            label260: {
               if (var3 == 0) {
                  if (var64 == 0) {
                     break label260;
                  }

                  var64 = var37;
               }

               if (var64 == 0) {
                  var65 = a(9132, -28011);
                  break label277;
               }
            }

            var65 = a(9131, -22891);
            break label277;
         }

         var65 = a(9135, -1632);
      }

      this.W(var65);
      return null;
   }

   private b_.q d(LivingEntity var1, Vec3 var2, List<EndCrystal> var3) {
      b_ var10003 = null;
      b_ var30 = null;
      b_.q var5 = null;
      float var6 = -Float.MAX_VALUE;
      int var4 = com.larpclient.loader.features.q2.f.p;
      double var7 = this.T();

      for (EndCrystal var10 : var3) {
         int var10000 = (this.Y.containsKey(var10.getId()) ? 1 : 0);
         if (var4 == 0) {
            if (var10000 != 0) {
               continue;
            }

            var10000 = var10.getId();
         }

         String var11 = "B:" + var10000;
         if (!this.kK.containsKey(var11)) {
            AABB var12 = var10.getBoundingBox();
            Vec3 var26 = var2;
            if (var4 == 0) {
               if (by.Z(var2, var12) > var7) {
                  continue;
               }

               var26 = var10.position();
            }

            Vec3 var13 = var26;
            b_.q var14 = new b_.q();
            var14.u = var1;
            float var15 = this.f(var13, var1, null);
            float var27 = var15;
            if (var4 == 0) {
               if (var15 <= 0.0F) {
                  continue;
               }

               var27 = this.e(var13, null);
            }

            float var16 = var27;
            BlockPos var17 = var10.blockPosition().below();
            b_ var28 = this;
            if (var4 == 0) {
               if (!this.M(var14, var15, var16, this.F(var17))) {
                  continue;
               }

               var28 = this;
            }

            if (!var28.E(var13, null)) {
               Vec3 var18;
               var18 = null;
               label113:
               if (var2.y > var17.getY() + 1.02) {
                  double[] var19 = this.H("C:" + var17.asLong());
                  Vec3 var20 = R(var17, Direction.UP, var19[0], var19[1]);
                  Vec3 var21 = var20.subtract(var2);
                  double var22 = var21.length();
                  double var33;
                  var10000 = (var33 = var22 - 1.0E-4) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
                  if (var4 == 0) {
                     if (var10000 <= 0) {
                        break label113;
                     }

                     var10000 = (var12.clip(var2, var20.add(var21.scale(0.3 / var22))).isPresent() ? 1 : 0);
                  }

                  label106: {
                     label131: {
                        if (var4 == 0) {
                           if (var10000 == 0) {
                              break label113;
                           }

                           var30 = this;
                           if (var4 != 0) {
                              break label131;
                           }

                           var10000 = (this.W(var2, var17, Direction.UP, var20) ? 1 : 0);
                        }

                        if (var10000 != 0) {
                           break label106;
                        }

                        var30 = this;
                     }

                     if (!var30.L(var2, var20)) {
                        break label113;
                     }
                  }

                  var18 = var20;
               }

               if (var18 == null) {
                  Vec3 var32;
                  Vec3 var10002;
                  label90: {
                     label89: {
                        label134: {
                           var10002 = var12.getCenter();
                           var10003 = this;
                           if (var4 == 0) {
                              if (this.b == null) {
                                 break label134;
                              }

                              var10003 = this;
                           }

                           if (var4 != 0) {
                              break label89;
                           }

                           if (var10003.b.w == var10) {
                              var10003 = this;
                              break label89;
                           }
                        }

                        var32 = null;
                        break label90;
                     }

                     var32 = var10003.b.U;
                  }

                  Optional var24 = q7.I(var10, var7, var10002, var32);
                  Object var31 = var24;
                  if (var4 == 0) {
                     if (var24.isEmpty()) {
                        continue;
                     }

                     var31 = var24.get();
                  }

                  var18 = (Vec3)var31;
               }

               float var25 = var15 - var16 * 0.5F;
               if (var4 == 0) {
                  if (var25 <= var6) {
                     continue;
                  }

                  var6 = var25;
                  var14.O = ((com.larpclient.loader.features.q2.b_.w)null).a;
                  var14.g = var11;
                  var14.w = var10;
                  var14.U = var18;
                  var14.o = var15;
                  var14.T = var16;
                  var5 = var14;
               }

               if (var4 != 0) {
                  break;
               }
            }
         }
      }

      return var5;
   }

   private com.larpclient.loader.features.q2.b_.u K(List<com.larpclient.loader.features.q2.b_.u> var1, Vec3 var2, LivingEntity var3) {
      net.minecraft.world.phys.Vec3 var23 = null;
      com.larpclient.loader.features.q2.b_.u var21 = null;
      com.larpclient.loader.features.q2.b_.u var26 = null;
      int var4 = com.larpclient.loader.features.q2.f.p;
      if (var1.isEmpty()) {
         return null;
      }

      float var5 = this.a.player.getYRot();
      float var6 = this.a.player.getXRot();
      ArrayList var7 = new ArrayList();
      Iterator var8 = var1.iterator();

      ArrayList var10000;
      label115: {
         while (true) {
            if (var8.hasNext()) {
               com.larpclient.loader.features.q2.b_.u var9 = (com.larpclient.loader.features.q2.b_.u)var8.next();
               if (var4 != 0) {
                  break;
               }

               if (!this.T(var9, var2, var3)) {
                  continue;
               }

               float[] var10 = b(var2, var9.c);
               var9.K = Math.abs(Mth.wrapDegrees(var10[0] - var5));
               var9.N = var9.K + Math.abs(var10[1] - var6) * 0.5F;
               var7.add(var9);
               if (var4 == 0) {
                  continue;
               }
            }

            var10000 = var7;
            if (var4 != 0) {
               break label115;
            }

            if (var7.isEmpty()) {
               return null;
            }
            break;
         }

         var10000 = var7;
      }

      if (var4 == 0) {
         if (var10000.stream().anyMatch(var0 -> {
            int var1x = com.larpclient.loader.features.q2.f.p;
            float var2x;
            int var10000x = (var2x = var0.K - 110.0F) == 0.0F ? 0 : (var2x < 0.0F ? -1 : 1);
            if (var1x == 0) {
               var10000x = var10000x <= 0 ? 1 : 0;
            }

            return (var10000x != 0);
         })) {
            var7.removeIf(var0 -> {
               int var1x = com.larpclient.loader.features.q2.f.p;
               float var2x;
               int var10000x = (var2x = var0.K - 110.0F) == 0.0F ? 0 : (var2x < 0.0F ? -1 : 1);
               if (var1x == 0) {
                  var10000x = var10000x > 0 ? 1 : 0;
               }

               return (var10000x != 0);
            });
         }

         var10000 = var7;
      }

      var10000.sort(Comparator.comparingDouble(var1x -> {
         int var2x = com.larpclient.loader.features.q2.f.p;
         float var10000x = var1x.G - var1x.N * 0.045F;
         byte var10001x = this.F(var1x.t);
         if (var2x == 0) {
            var10001x = (byte)(var10001x != 0 ? 1000 : 0);
         }

         return -(var10000x + var10001x);
      }));
      b_.q var18 = new b_.q();
      var18.u = var3;
      float var19 = Math.min((float)this.kP.minDamage(), g(var3));
      com.larpclient.loader.features.q2.b_.u var20 = null;
      Iterator var11 = var7.subList(0, Math.min(12, var7.size())).iterator();

      while (true) {
         if (var11.hasNext()) {
            com.larpclient.loader.features.q2.b_.u var12 = (com.larpclient.loader.features.q2.b_.u)var11.next();
            var21 = var12;
            if (var4 != 0) {
               break;
            }

            Vec3 var13;
            label95: {
               var13 = Vec3.atBottomCenterOf(var12.t.above());
               com.larpclient.loader.features.q2.b_.u var22 = var12;
               if (var4 == 0) {
                  if ((var12 == 0).T) {
                     var23 = null;
                     break label95;
                  }

                  var22 = var12;
               }

               var23 = var22.t;
            }

            BlockPos var14 = var23;
            float var15 = this.f(var13, var3, var14);
            float var24 = var15;
            if (var4 == 0) {
               if (var15 <= 0.0F) {
                  continue;
               }

               var24 = var15;
            }

            if (var4 == 0) {
               if (var24 < var19) {
                  continue;
               }

               var24 = this.e(var13, var14);
            }

            float var16 = var24;
            boolean var17 = this.F(var12.t);
            b_ var25 = this;
            if (var4 == 0) {
               if (!this.M(var18, var15, var16, var17)) {
                  continue;
               }

               var25 = this;
            }

            if (var25.E(var13, var14)) {
               continue;
            }

            var12.l = var15;
            var12.Z = var16;
            float var10001 = var15;
            float var10002 = var16;
            if (var4 == 0) {
               var10001 = var15 - var16 * 0.5F - var12.N * 0.045F;
               var10002 = var17 ? 6.0F : 0.0F;
            }

            label83: {
               var12.A = var10001 + var10002;
               var26 = var20;
               label82:
               if (var4 == 0) {
                  if (var20 != null) {
                     var26 = var12;
                     if (var4 != 0) {
                        break label82;
                     }

                     if (!(var12.A > var20.A)) {
                        break label83;
                     }
                  }

                  var26 = var12;
               }

               var20 = var26;
            }

            if (var4 == 0) {
               continue;
            }
         }

         var21 = var20;
         break;
      }

      return var21;
   }

   private boolean T(com.larpclient.loader.features.q2.b_.u var1, Vec3 var2, LivingEntity var3) {
      double[] var5 = this.H(var1.F);
      int var10000 = com.larpclient.loader.features.q2.f.p;
      float var6 = this.a.player.getYRot();
      float var7 = this.a.player.getXRot();
      double var8 = this.W();
      int var4 = var10000;
      long var10 = w();
      float var12 = Float.MAX_VALUE;
      Direction[] var13 = Direction.values();
      int var14 = var13.length;
      int var15 = 0;

      while (true) {
         if (var15 < var14) {
            Direction var16 = var13[var15];
            if (var4 != 0) {
               break;
            }

            label157: {
               label168: {
                  BlockPos var17;
                  Direction var18;
                  label155: {
                     com.larpclient.loader.features.q2.b_.u var25 = var1;
                     if (var4 == 0) {
                        if (var1.T) {
                           var17 = var1.t.relative(var16);
                           if (var4 != 0) {
                              break label157;
                           }

                           BlockState var19 = this.a.level.getBlockState(var17);
                           if (var19.isAir()) {
                              break label168;
                           }

                           BlockState var26 = var19;
                           if (var4 == 0) {
                              if (var19.canBeReplaced()) {
                                 break label168;
                              }

                              var26 = var19;
                           }

                           byte var27 = (byte)(var26.getBlock() instanceof LiquidBlock ? 1 : 0);
                           if (var4 == 0) {
                              if (var27 != 0) {
                                 break label168;
                              }

                              var27 = (byte)(rj.b(var17) ? 1 : 0);
                           }

                           if (var4 == 0) {
                              if (var27 == 0) {
                                 break label168;
                              }

                              var27 = (byte)(this.e(var17, var19, var10) ? 1 : 0);
                           }

                           if (var4 == 0) {
                              if (var27 != 0) {
                                 break label168;
                              }

                              var27 = (byte)(var17.equals(this.c) ? 1 : 0);
                           }

                           label144: {
                              if (var4 == 0) {
                                 if (var27 == 0) {
                                    break label144;
                                 }

                                 long var33;
                                 var27 = (byte)((var33 = var10 - this.kg) == 0L ? 0 : (var33 < 0L ? -1 : 1));
                              }

                              if (var27 <= 0) {
                                 break label168;
                              }
                           }

                           var18 = var16.getOpposite();
                           if (var4 == 0) {
                              break label155;
                           }
                        }

                        var25 = var1;
                     }

                     var17 = var25.t;
                     var18 = var16;
                     if (this.a.level.getBlockState(var1.t.relative(var16)).isSolid()) {
                        break label168;
                     }
                  }

                  Vec3 var23;
                  label170: {
                     label117: {
                        var23 = R(var17, var18, var5[0], var5[1]);
                        double var28 = var2.distanceToSqr(var23);
                        if (var4 == 0) {
                           if (!(var28 > var8 * var8)) {
                              var10000 = (this.W(var2, var17, var18, var23) ? 1 : 0);
                              if (var4 != 0) {
                                 break label117;
                              }

                              if (var10000 != 0) {
                                 break label170;
                              }
                           }

                           var23 = R(var17, var18, 0.0, 0.0);
                           if (var4 != 0) {
                              break label157;
                           }

                           var28 = var2.distanceToSqr(var23);
                        }

                        double var34;
                        var10000 = (var34 = var28 - var8 * var8) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
                     }

                     if (var10000 > 0 || !this.W(var2, var17, var18, var23)) {
                        break label168;
                     }
                  }

                  Optional var20 = var3.getBoundingBox().inflate(0.1).clip(var2, var23);
                  var10000 = (var20.isPresent() ? 1 : 0);
                  label103:
                  if (var4 == 0) {
                     if (var10000 != 0) {
                        double var35;
                        var10000 = (var35 = var2.distanceToSqr((Vec3)var20.get()) - var2.distanceToSqr(var23)) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
                        if (var4 != 0) {
                           break label103;
                        }

                        if (var10000 < 0) {
                           break label168;
                        }
                     }

                     var10000 = var1.T;
                  }

                  if (var10000 != 0) {
                     g var21 = rj.Y(new BlockHitResult(var23, var18, var17, false), Items.OBSIDIAN, this.kP.autoSwitch());
                     if (var4 != 0) {
                        break label157;
                     }

                     if (var21 == null || !var21.target().equals(var1.t)) {
                        break label168;
                     }
                  }

                  float var22;
                  label87: {
                     float[] var24 = b(var2, var23);
                     var22 = Math.abs(Mth.wrapDegrees(var24[0] - var6)) + Math.abs(var24[1] - var7);
                     if ((var1 == 0).T) {
                        if (var18 != Direction.UP) {
                           break label87;
                        }

                        var22 -= 10000.0F;
                        if (var4 == 0) {
                           break label87;
                        }
                     }

                     var22 += 12.0F * (float)var23.distanceTo(Vec3.atBottomCenterOf(var1.t.above()));
                  }

                  float var31 = var22;
                  if (var4 == 0) {
                     if (!(var22 < var12)) {
                        break label168;
                     }

                     var31 = var22;
                  }

                  var12 = var31;
                  var1.O = var17;
                  var1.f = var18;
                  var1.c = var23;
               }

               var15++;
            }

            if (var4 == 0) {
               continue;
            }
         }

         if (var1.O != null) {
            return true;
         }
         break;
      }

      return false;
   }

   private void Z(Vec3 var1, long var2) {
      this.C = var1;
      this.ka = var2;
   }

   private k Q(Item var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      if (this.a.player.getMainHandItem().is(var1)) {
         return new k(InteractionHand.MAIN_HAND, -1);
      }

      b_ var10000;
      label40: {
         if (var1 == Items.END_CRYSTAL) {
            var10000 = this;
            if (var2 != 0) {
               break label40;
            }

            if (this.a.player.getOffhandItem().is(var1)) {
               return new k(InteractionHand.OFF_HAND, -1);
            }
         }

         var10000 = this;
      }

      byte var4 = (byte)(var10000.kP.autoSwitch() ? 1 : 0);
      if (var2 == 0) {
         if (var4 == 0) {
            return null;
         }

         var4 = 0;
      }

      int var3 = var4;

      while (var3 < 9) {
         if (this.a.player.getInventory().getItem(var3).is(var1)) {
            return new k(InteractionHand.MAIN_HAND, var3);
         }

         var3++;
         if (var2 != 0) {
            break;
         }
      }

      return null;
   }

   private k k() {
      return this.Q(Items.END_CRYSTAL);
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean U(b_.q var1) {
      return switch (var1.O.ordinal()) {
         case 0 -> q7.V(var1.w, this.T());
         case 1 -> q7.a(var1.a, this.S()) != null;
         case 2 -> this.P(var1) != null;
         default -> throw new MatchException(null, null);
      };
   }

   private BlockHitResult P(b_.q var1) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      BlockHitResult var3 = rj.A(this.kP.module(), var1.z, this.a.player.getLookAngle(), this.S());
      int var2 = var10000;
      BlockHitResult var5 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var5 = var3;
      }

      if (var2 == 0) {
         if (var5.getDirection() != var1.m) {
            return null;
         }

         var5 = var3;
      }

      if (var2 == 0) {
         if (!rj.b(var5.getBlockPos())) {
            return null;
         }

         var5 = var3;
      }

      g var4 = rj.Y(var5, Items.OBSIDIAN, this.kP.autoSwitch());
      g var6 = var4;
      if (var2 == 0) {
         if (var4 == null) {
            return null;
         }

         var6 = var4;
      }

      return var6.target().equals(var1.a) ? var3 : null;
   }

   public void prepare(j var1) {
      int var2;
      long var5;
      int var11;
      label147: {
         label150: {
            this.Q(var1);
            var11 = com.larpclient.loader.features.q2.f.p;
            long var3 = this.a.level.getGameTime();
            var5 = w();
            var2 = var11;
            b_ var10 = this;
            if (var2 == 0) {
               if (this.b == null) {
                  break label150;
               }

               var10 = this;
            }

            if (var2 == 0) {
               if (var10.F != var3) {
                  break label150;
               }

               var10 = this;
            }

            if (var2 == 0) {
               if (!q7.i(var10.kP.module())) {
                  break label150;
               }

               var10 = this;
            }

            if (var2 == 0) {
               if (!var10.kP.ready()) {
                  break label150;
               }

               var10 = this;
            }

            var11 = (var10.S(this.b) ? 1 : 0);
            if (var2 != 0) {
               break label147;
            }

            if (var11 != 0) {
               var11 = 1;
               break label147;
            }
         }

         var11 = 0;
      }

      byte var7 = (byte)var11;
      byte var8 = (byte)(this.kP.visible() ? 1 : 0);
      int var12 = var7;
      if (var2 == 0) {
         if (var7 == 0) {
            b_ var14 = this;
            if (var2 == 0) {
               this.J.g();
               if (var8 == 0) {
                  return;
               }

               var14 = this;
            }

            if (var14.b == null && var5 - this.n < 80L) {
               b_ var15 = this;
               if (var2 == 0) {
                  if (this.i != this.a.player) {
                     return;
                  }

                  var15 = this;
               }

               j var16 = var15.kP;
               if (var2 == 0) {
                  if (!var15.kP.ready()) {
                     return;
                  }

                  var16 = this.kP;
               }

               boolean var17 = q7.i(var16.module());
               if (var2 == 0) {
                  if (!var17) {
                     return;
                  }

                  var17 = h_.D();
               }

               if (var2 == 0 && !var17) {
                  this.D();
               }
            }

            return;
         }

         var12 = var8;
      }

      int var9;
      label120: {
         if (var2 == 0) {
            if (var12 != 0) {
               long var19;
               var12 = (var19 = var5 - this.e) == 0L ? 0 : (var19 < 0L ? -1 : 1);
               if (var2 == 0) {
                  var12 = ((var12 < 0 ? this.D() : (this.n(this.b.U) ? (1 != 0) : 0 != 0)) ? 1 : 0);
               }

               var9 = var12;
               if (var2 != 0) {
                  break label120;
               }

               if (var9 == 0) {
                  this.J.g();
                  return;
               }
            }

            this.J.R(this.a.player.tickCount, this.U(this.b));
            var12 = (((((((((this.J.Y(this.a.player.tickCount, this.U(this.b)) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0);
         }

         var9 = var12;
      }

      String var18;
      label153: {
         long var20;
         int var10001 = (var20 = var5 - this.e) == 0L ? 0 : (var20 < 0L ? -1 : 1);
         if (var2 == 0) {
            if (var10001 < 0) {
               var18 = a(9116, 8379);
               break label153;
            }

            var10001 = var9;
         }

         if (var2 == 0) {
            if (var10001 != 0) {
               var18 = "Aim ready on " + this.b(this.b);
               break label153;
            }

            var10001 = var8;
         }

         var18 = var10001 != 0 ? "Aiming at " + this.b(this.b) : "Waiting for your crosshair on " + this.b(this.b);
      }

      this.W(var18);
   }

   private int U$I(b_.q var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      if (var1.O == ((com.larpclient.loader.features.q2.b_.w)null).a) {
         byte var10000 = (byte)(this.V.contains(var1.w.getId()) ? 1 : 0);
         if (var2 != 0) {
            return var10000;
         }

         if (var10000 != 0) {
            return 1;
         }
      }

      return 2;
   }

   private boolean C() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      com.larpclient.qe.i var10000 = com.larpclient.qe.i.p;
      if (var1 == 0) {
         if (!qe.R(com.larpclient.qe.i.p)) {
            return false;
         }

         var10000 = com.larpclient.qe.i.p;
      }

      qe.k(var10000);
      this.i = this.a.player;
      this.A = this.a.level;
      this.G = this.a.player.tickCount;
      return true;
   }

   private boolean D() {
      int var1 = com.larpclient.loader.features.q2.f.p;
      boolean var10000 = this.C();
      if (var1 == 0) {
         if (!var10000) {
            return false;
         }

         h_.Z(com.larpclient.h_.d.z, this.a.player.getYRot(), this.a.player.getXRot(), 1.0);
         h_.k();
         var10000 = true;
      }

      return var10000;
   }

   private boolean n(Vec3 var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      b_ var10000 = this;
      if (var2 == 0) {
         if (!this.C()) {
            return false;
         }

         var10000 = this;
      }

      Vec3 var3 = var10000.a.player.getDeltaMovement();
      Vec3 var4 = this.a.player.getEyePosition().add(var3.x, this.a.player.onGround() ? 0.0 : var3.y, var3.z);
      Vec3 var16 = var1;
      if (var2 == 0) {
         if (var1.subtract(var4).lengthSqr() < 1.0E-6) {
            return this.D();
         }

         var16 = var4;
      }

      float var6;
      float var7;
      float var8;
      float var9;
      label49: {
         float[] var5 = b(var16, var1);
         var6 = this.a.player.getYRot();
         var7 = this.a.player.getXRot();
         var8 = var5[0];
         var9 = Mth.clamp(var5[1], -90.0F, 90.0F);
         long var10 = w();
         var10000 = this;
         if (var2 == 0) {
            if (this.kP.humanize()) {
               double var12 = System.nanoTime() / 1.0E9;
               float var14 = (float)Math.min(0.5, this.kP.jitter() / 100.0 * 0.5);
               if (var2 == 0) {
                  var8 += (float)(p(var12, 0) * var14);
                  var9 += (float)(p(var12, 1) * var14 * 0.6);
                  if (var10 >= this.h) {
                     this.h = var10 + 250L + (long)(this.E.nextFloat() * 650.0F);
                     this.z = 1.0 + (this.E.nextDouble() * 2.0 - 1.0) * (this.kP.speedVariation() / 100.0) * 0.5;
                  }

                  this.kt = this.kt + (this.z - this.kt) * Math.min(1.0, 0.15000000000000002);
               }

               if (var2 == 0) {
                  break label49;
               }
            }

            var10000 = this;
         }

         var10000.kt = 1.0;
      }

      float[] var15 = v(var6, var7, var8, var9, this.kP.rotationSpeed(), this.kP.maxTurn(), this.kt, 0.05);
      com.larpclient.module.e var13 = new com.larpclient.module.e(var15[0], var15[1]);
      if (var2 == 0) {
         if (this.kP.gcdFix()) {
            var13 = com.larpclient.module.j.D(new com.larpclient.module.e(var6, var7), var13);
         }

         h_.Z(com.larpclient.h_.d.z, var13.N, var13.X, 1.0);
         h_.k();
      }

      return true;
   }

   public static float[] v(float var0, float var1, float var2, float var3, double var4, double var6, double var8, double var10) {
      int var32 = 0;
      float var33 = 0;
      int var12;
      float var13;
      float var14;
      double var19;
      double var21;
      double var31;
      int var10000 = com.larpclient.loader.features.q2.f.p;
      var13 = Mth.wrapDegrees(var2 - var0);
      var14 = Mth.clamp(var3, -90.0F, 90.0F) - var1;
      double var15 = 1.0 - Math.exp(-(var4 * 2.0) * var10 * var8);
      double var17 = 360.0 * var10;
      var12 = var10000;
      var19 = var13 * var15;
      var21 = var14 * var15;
      double var23 = Math.hypot(var19, var21);
      double var25 = Math.hypot(var13, var14);
      var31 = var23;
      label49:
      if (var12 == 0) {
         if (var23 < var17) {
            var31 = var25;
            if (var12 != 0) {
               break label49;
            }

            if (var25 > 1.0E-6) {
               double var27 = Math.min(var25, var17) / var25;
               var19 = var13 * var27;
               var21 = var14 * var27;
            }
         }

         var31 = var6 * var10;
      }

      label52: {
         double var30 = var31;
         var23 = Math.hypot(var19, var21);
         double var36;
         var32 = (var36 = var23 - var30) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
         label41:
         if (var12 == 0) {
            if (var32 > 0) {
               double var37;
               var32 = (var37 = var23 - 1.0E-6) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
               if (var12 != 0) {
                  break label41;
               }

               if (var32 > 0) {
                  var19 *= var30 / var23;
                  var21 *= var30 / var23;
               }
            }

            var33 = var13;
            if (var12 != 0) {
               break label52;
            }

            float var38;
            var32 = (var38 = Math.abs(var13) - 0.05F) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
         }

         if (var32 < 0) {
            var19 = var13;
         }

         var33 = Math.abs(var14);
      }

      float var39;
      int var34 = (var39 = var33 - 0.05F) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
      if (var12 == 0) {
         if (var34 < 0) {
            var21 = var14;
         }

         var34 = 2;
      }

      float[] var35 = new float[var34];
      var35[0] = var0 + (float)var19;
      var35[1] = Mth.clamp(var1 + (float)var21, -90.0F, 90.0F);
      return var35;
   }

   private static double p(double var0, int var2) {
      return 0.6 * Math.sin(var0 * 1.3 + var2 * 7.1) + 0.4 * Math.sin(var0 * 2.9 + var2 * 3.3 + 1.7);
   }

   private boolean S(b_.q var1) {
      b_ var3 = null;
      int var2 = com.larpclient.loader.features.q2.f.p;
      int var10000 = (this.o(var1.u) ? 1 : 0);
      if (var2 == 0) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = var1.O.ordinal();
      }

      label123: {
         if (var2 == 0) {
            switch (var10000) {
               case 0:
                  int var10 = (var1.w.isAlive() ? 1 : 0);
                  if (var2 == 0) {
                     if (var10 != 0) {
                        var10 = (var1.w.isRemoved() ? 1 : 0);
                        if (var2 != 0) {
                           return var10;
                        }

                        if ((var10 == 0)) {
                           var10 = (this.Y.containsKey(var1.w.getId()) ? 1 : 0);
                           if (var2 != 0) {
                              return var10;
                           }

                           if ((var10 == 0)) {
                              var10 = (this.kP.weaknessBlocksAttack() ? 1 : 0);
                              if (var2 != 0) {
                                 return var10;
                              }

                              if ((var10 == 0)) {
                                 double var6;
                                 var10 = (var6 = by.Z(this.a.player.getEyePosition(), var1.w.getBoundingBox()) - this.T()) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
                                 if (var2 != 0) {
                                    return (var10 != 0);
                                 }

                                 if (var10 <= 0) {
                                    return true;
                                 }
                              }
                           }
                        }
                     }

                     var10 = 0;
                  }

                  return (var10 != 0);
               case 1:
                  b_ var5 = this;
                  if (var2 == 0) {
                     if (this.k() == null) {
                        return false;
                     }

                     var5 = this;
                  }

                  boolean var7 = K(var5.a.level.getBlockState(var1.a));
                  if (var2 != 0) {
                     return var7;
                  }

                  if (var7) {
                     var7 = this.a.level.isEmptyBlock(var1.a.above());
                     if (var2 != 0) {
                        return var7;
                     }

                     if (var7) {
                        var7 = this.a.level.getEntities((Entity)null, new AABB(var1.a.above()).expandTowards(0.0, 1.0, 0.0), var0 -> {
                           int var1x = com.larpclient.loader.features.q2.f.p;
                           boolean var10000x = var0.isSpectator();
                           if (var1x == 0) {
                              var10000x = !var10000x;
                           }

                           return var10000x;
                        }).isEmpty();
                        if (var2 != 0) {
                           return var7;
                        }

                        if (var7) {
                           return true;
                        }
                     }
                  }

                  return false;
               case 2:
                  var3 = this;
                  if (var2 != 0) {
                     break label123;
                  }

                  var10000 = (this.kP.placeObsidian() ? 1 : 0);
                  break;
               default:
                  throw new MatchException(null, null);
            }
         }

         if (var10000 == 0) {
            return false;
         }

         var3 = this;
      }

      if (var3.Q(Items.OBSIDIAN) != null) {
         byte var4 = (byte)(rj.K(var1.a) ? 1 : 0);
         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = (byte)(this.a.level.isEmptyBlock(var1.a.above()) ? 1 : 0);
         }

         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = (byte)(rj.b(var1.z) ? 1 : 0);
         }

         if (var2 != 0) {
            return (var4 != 0);
         }

         if (var4 != 0) {
            return true;
         }
      }

      return false;
   }

   private boolean r(b_.q var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      if (var1.O == ((com.larpclient.loader.features.q2.b_.w)null).a) {
         return false;
      }

      k var3 = this.Q(var1.O == ((com.larpclient.loader.features.q2.b_.w)null).k ? ((net.minecraft.world.item.Items)null).END_CRYSTAL : ((net.minecraft.world.item.Items)null).OBSIDIAN);
      k var10000 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return false;
         }

         var10000 = var3;
      }

      int var4 = var10000.slot();
      return (boolean)(var2 != 0 ? (var4 != 0) : var4 >= 0);
   }

   private boolean v(b_.q var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      b_ var10000 = this;
      if (var2 == 0) {
         if (this.b != var1) {
            return false;
         }

         var10000 = this;
      }

      long var8;
      int var5 = (var8 = var10000.F - this.a.level.getGameTime()) == 0L ? 0 : (var8 < 0L ? -1 : 1);
      if (var2 != 0) {
         return (var5 != 0);
      }

      if (var5 == 0) {
         boolean var13 = this.kP.ready();
         if (var2 != 0) {
            return var13;
         }

         if (var13) {
            long var9;
            int var14 = (var9 = w() - this.e) == 0L ? 0 : (var9 < 0L ? -1 : 1);
            if (var2 != 0) {
               return (var14 != 0);
            }

            if (var14 >= 0) {
               boolean var15 = this.S(var1);
               if (var2 != 0) {
                  return var15;
               }

               if (var15) {
                  if (var2 != 0) {
                     return (this.a.player.tickCount != 0);
                  }

                  if (this.a.player.tickCount > this.r) {
                     boolean var16 = this.U(var1);
                     if (var2 != 0) {
                        return var16;
                     }

                     if (var16) {
                        byte var17 = (((((((((this.J.Y(this.a.player.tickCount, this.U(var1)) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0);
                        if (var2 != 0) {
                           return (var17 != 0);
                        }

                        if (var17 != 0) {
                           long var3 = w();
                           if (var1.O == ((com.larpclient.loader.features.q2.b_.w)null).a) {
                              long var10;
                              int var7 = (var10 = var3 - this.k) == 0L ? 0 : (var10 < 0L ? -1 : 1);
                              if (var2 == 0) {
                                 var7 = var7 >= 0 ? 1 : 0;
                              }

                              return (var7 != 0);
                           }

                           long var11;
                           int var6 = (var11 = var3 - (var1.O == ((com.larpclient.loader.features.q2.b_.w)null).k ? this.g : this.p)) == 0L ? 0 : (var11 < 0L ? -1 : 1);
                           if (var2 == 0) {
                              if (var6 < 0) {
                                 return false;
                              }

                              var6 = (this.r(var1) ? 1 : 0);
                           }

                           if (var2 == 0) {
                              if (var6 != 0) {
                                 return m3.W(this.kP.module());
                              }

                              long var12;
                              var6 = (var12 = var3 - this.kF) == 0L ? 0 : (var12 < 0L ? -1 : 1);
                           }

                           if (var2 == 0) {
                              if (var6 < 0) {
                                 return false;
                              }

                              var6 = this.a.player.tickCount;
                           }

                           if (var2 != 0) {
                              return (var6 != 0);
                           }

                           if (var6 > this.ke) {
                              return true;
                           }

                           return false;
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private void z(b_.q var1, long var2) {
      b_ var10 = null;
      int var4;
      BlockPos var7;
      label47: {
         var4 = com.larpclient.loader.features.q2.f.p;
         b_.q var10000 = var1;
         if (var4 == 0) {
            if (var1.O == ((com.larpclient.loader.features.q2.b_.w)null).a) {
               var7 = var1.w.blockPosition().below();
               break label47;
            }

            var10000 = var1;
         }

         var7 = var10000.a;
      }

      BlockPos var5;
      label41: {
         var5 = var7;
         this.kP.highlight(var5);
         this.kP.engage(var1.u);
         b_.q var8 = var1;
         if (var4 == 0) {
            if (var1.O == ((com.larpclient.loader.features.q2.b_.w)null).a) {
               var7 = var1.w;
               break label41;
            }

            var8 = var1;
         }

         var7 = var8.g;
      }

      label50: {
         Object var6 = var7;
         if (var4 == 0) {
            if (!Objects.equals(this.j, var6)) {
               this.J.g();
            }

            var10 = this;
            if (var4 != 0) {
               break label50;
            }

            this.j = var6;
         }

         if (var1.O == ((com.larpclient.loader.features.q2.b_.w)null).a) {
            q7.I(this.kP.module(), var1.w, this.T(), false, () -> this.v(var1), 1, () -> this.I(var1, var5), var2x -> {
               int var3 = com.larpclient.loader.features.q2.f.p;
               b_ var10000x = this;
               if (var3 == 0) {
                  if (this.b != var1) {
                     return;
                  }

                  var10000x = this;
               }

               var10000x.W("Waiting: " + var2x);
            });
            if (var4 == 0) {
               return;
            }
         }

         var10 = this;
      }

      q7.j(var10.kP.module(), () -> this.T(var1), () -> this.v(var1));
   }

   private void I(b_.q var1, BlockPos var2) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      long var4 = w();
      int var3 = var10000;
      b_ var6 = this;
      if (var3 == 0) {
         this.Y.put(var1.w.getId(), var4);
         this.v.remove(var2);
         if (var2.equals(this.D)) {
            this.D = null;
         }

         this.r = this.a.player.tickCount;
         this.Z(var1.w.position(), var4);
         this.k = var4 + this.t(this.kP.breakDelayMin(), this.kP.breakDelayMax());
         this.x = this.U = var4;
         this.w(var4);
         this.K = var2;
         var6 = this;
      }

      var6.W("Broke crystal at " + var2.toShortString());
      String var7 = a(9105, 22579);
      String var10001 = a(9091, 15801);
      Object[] var10002 = new Object[5];
      Object[] var10003 = var10002;
      byte var10004 = 0;
      String var10005 = var2.toShortString();
      if (var3 == 0) {
         var10002[0] = var10005;
         var10003 = var10002;
         var10004 = 1;
         var10005 = this.V.contains(var1.w.getId()) ? a(9103, 23009) : "";
      }

      var10003[var10004] = var10005;
      var10002[2] = N(var1.o);
      var10002[3] = var1.u.getName().getString();
      var10002[4] = N(var1.T);
      gw.C(var7, var10001, var10002);
   }

   private void T(b_.q var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      int var3 = var1.O == ((com.larpclient.loader.features.q2.b_.w)null).k ? 1 : 0;
      Item var4 = var3 != 0 ? Items.END_CRYSTAL : Items.OBSIDIAN;
      k var5 = this.Q(var4);
      if (var5 != null) {
         long var6 = w();
         int var10000 = var5.slot();
         if (var2 == 0) {
            if (var10000 >= 0) {
               b_ var12 = this;
               if (var2 == 0) {
                  if (!this.m.h(this.a.player, var5.slot())) {
                     return;
                  }

                  this.ke = this.r = this.a.player.tickCount;
                  this.kF = var6 + this.t(this.kP.switchDelayMin(), this.kP.switchDelayMax());
                  this.x = var6;
                  var12 = this;
               }

               var12.W("Switched to " + (var3 != 0 ? a(9102, -12562) : a(9109, 223)));
               gw.a(a(9105, 22579), a(9124, 20693), new Object[]{var5.slot() + 1, var3 != 0 ? a(9092, -15729) : a(9113, 1233)});
               return;
            }

            var10000 = var3;
         }

         BlockHitResult var8 = var10000 != 0 ? q7.a(var1.a, this.S()) : this.P(var1);
         if (var8 != null) {
            label91: {
               InteractionResult var9 = this.a.gameMode.useItemOn(this.a.player, var5.hand(), var8);
               b_ var10 = this;
               if (var2 == 0) {
                  this.r = this.a.player.tickCount;
                  if (!var9.consumesAction()) {
                     this.W((var3 != 0 ? a(9127, 3558) : a(9110, 1792)) + " placement refused; retrying");
                     this.A("The game refused " + this.b(var1));
                     return;
                  }

                  ek.m(this.a.player, var5.hand());
                  if (var2 != 0) {
                     break label91;
                  }

                  this.x = this.U = var6;
                  this.w(var6);
                  var10 = this;
               }

               var10.K = var1.a;
               if (var3 != 0) {
                  this.v.put(var1.a, var6);
                  this.D = var1.a;
                  b_ var11 = this;
                  long var10001 = var6;
                  if (var2 == 0) {
                     this.kh = var6;
                     if (var1.a.equals(this.c)) {
                        this.c = null;
                     }

                     var11 = this;
                     var10001 = var6 + this.t(this.kP.placeDelayMin(), this.kP.placeDelayMax());
                  }

                  var11.g = var10001;
                  this.W(a(9099, -24684));
                  gw.C(a(9105, 22579), a(9130, -28572), new Object[]{var1.a.toShortString(), var1.u.getName().getString(), N(var1.o), N(var1.T)});
                  if (var2 == 0) {
                     return;
                  }
               }

               this.c = var1.a;
               this.kg = var6 + 900L;
               this.p = var6 + this.t(this.kP.obsidianDelayMin(), this.kP.obsidianDelayMax());
               this.W(a(9104, -28730));
            }

            gw.C(a(9105, 22579), a(9094, 29914), new Object[]{var1.a.toShortString(), var1.u.getName().getString(), N(var1.o)});
         }
      }
   }

   private void Y(long var1) {
      int var3 = com.larpclient.loader.features.q2.f.p;
      b_ var10000 = this;
      if (var3 == 0) {
         if (!this.m.k()) {
            return;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         label63:
         if (var10000.kP.autoSwitch()) {
            var10000 = this;
            if (var3 == 0) {
               if (!this.kP.swapBack()) {
                  break label63;
               }

               var10000 = this;
            }

            long var5 = var10000.O;
            if (var3 == 0) {
               if (var10000.O == 0L) {
                  this.O = var1 + this.t(this.kP.swapBackDelayMin(), this.kP.swapBackDelayMax());
               }

               var5 = var1;
            }

            label73: {
               long var8;
               int var6 = (var8 = var5 - this.O) == 0L ? 0 : (var8 < 0L ? -1 : 1);
               if (var3 == 0) {
                  if (var6 < 0) {
                     return;
                  }

                  var10000 = this;
                  if (var3 != 0) {
                     break label73;
                  }

                  var6 = this.a.player.tickCount;
               }

               if (var6 <= this.r) {
                  return;
               }

               var10000 = this;
            }

            if (var3 == 0) {
               if (m_.Z(var10000.a.player)) {
                  return;
               }

               var10000 = this;
            }

            var10000.A(true);
            gw.a(a(9106, -25010), a(9096, -23480), new Object[0]);
            return;
         }

         var10000 = this;
      }

      var10000.A(false);
   }

   public void returnSlot(j var1, boolean var2) {
      this.Q(var1);
      this.A(var2);
   }

   private void A(boolean var1) {
      b_ var10000;
      int var2 = com.larpclient.loader.features.q2.f.p;
      var10000 = this;
      label22:
      if (var2 == 0) {
         if (this.m.k()) {
            var10000 = this;
            if (var2 != 0) {
               break label22;
            }

            if (this.a != null) {
               var10000 = this;
               if (var2 != 0) {
                  break label22;
               }

               if (this.a.player != null) {
                  this.m.g(this.a, var1);
               }
            }
         }

         var10000 = this;
      }

      var10000.O = 0L;
   }

   public void entityEvent(j var1, ClientboundEntityEventPacket var2) {
      int var10000 = com.larpclient.loader.features.q2.f.p;
      this.Q(var1);
      int var3 = var10000;
      Entity var5 = var2.getEntity(this.a.level);
      Entity var6 = var5;
      if (var3 == 0) {
         if (!(var5 instanceof LivingEntity)) {
            return;
         }

         var6 = var5;
      }

      LivingEntity var4 = (LivingEntity)var6;
      if (var3 == 0) {
         if (!this.y(var4)) {
            return;
         }

         this.M = this.a.level.getGameTime() + Math.round(this.kP.killPause() * 20.0);
         this.h();
         this.Q();
         this.K = null;
         this.W(String.format(Locale.ROOT, a(9107, -32490), this.kP.killPause()));
         gw.C(a(9105, 22579), a(9089, 22458), new Object[]{var4.getName().getString(), (int)this.kP.killPause()});
      }
   }

   private void A(String var1) {
      int var2 = com.larpclient.loader.features.q2.f.p;
      boolean var10000 = this.kP.debug();
      if (var2 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = var1.equals(this.km);
      }

      if (!var10000) {
         Minecraft var3 = this.a;
         if (var2 == 0) {
            if (this.a.player == null) {
               return;
            }

            this.km = var1;
            gw.C(a(9105, 22579), a(9114, 6568), new Object[]{var1});
            var3 = this.a;
         }

         var3.player.sendSystemMessage(Component.literal("[AutoCrystal] " + var1));
      }
   }

   private static String N(double var0) {
      return String.format(Locale.ROOT, a(9088, -21155), var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private static final class q {
      com.larpclient.loader.features.q2.b_.w O;
      String g;
      BlockPos a;
      BlockPos z;
      Direction m;
      EndCrystal w;
      LivingEntity u;
      Vec3 U;
      float o;
      float T;
   }

   public enum e { g }

   public static class k { public k(Object... args) {} 
    public static int slot(Object... args) { return 0; }

    public static net.minecraft.world.InteractionResult hand(Object... args) { return null; }
}

   public static class u { public u(Object... args) {} 
    public static int G = 0;

    public static float[] c = null;

    public static net.minecraft.world.phys.Vec3 t = null;

    public static float N = 0;

    public static double[] F = null;

    public static int T = 0;
}

   public enum w { Y, a, k }
}
