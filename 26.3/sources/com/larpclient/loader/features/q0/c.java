package com.larpclient.loader.features.q0;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.h6;
import com.larpclient.h_;
import com.larpclient.hu;
import com.larpclient.mk;
import com.larpclient.p7;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.q_;
import com.larpclient.qe;
import com.larpclient.qt;
import com.larpclient.rj;
import com.larpclient.rm;
import com.larpclient.sg;
import com.larpclient.hu.t;
import com.larpclient.loader.uw;
import com.larpclient.loader.features.q0.l.f;
import com.larpclient.loader.features.q0.zf.g;
import com.larpclient.mixin.CombatLocalPlayerAccessor;
import com.larpclient.module.h;
import com.larpclient.module.i;
import com.larpclient.module.vp;
import com.larpclient.module.w8;
import com.larpclient.module.z;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SplittableRandom;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class c implements uw {
   public static final int Ni = 400;
   public static final int nz = 3;
   public static final int pb = 2400;
   public static final int pH = 600;
   public static final int NW = 3;
   public static final int NS = 40;
   private static final int nY = 8;
   private static final int mV = 20000;
   private static final int p7 = 2;
   public static final int nJ = -1000000000;
   public static final int Nj = 200;
   public static final int Sx = 60;
   private vp D;
   private vp mQ;
   private vp y;
   private z nZ;
   private z B;
   private z N4;
   private com.larpclient.module.q p6;
   private com.larpclient.module.q nb;
   private com.larpclient.module.q NX;
   private com.larpclient.module.q Ng;
   private z pX;
   private com.larpclient.module.q Nu;
   private z m8;
   private com.larpclient.module.q N;
   private com.larpclient.module.q Nz;
   private com.larpclient.module.q mi;
   private com.larpclient.module.q mw;
   private com.larpclient.module.q my;
   private com.larpclient.module.q u;
   private h mT;
   private com.larpclient.module.q pp;
   private i nP;
   private com.larpclient.module.q pN;
   private z nB;
   private q P;
   private Object Nf;
   private Object pQ;
   private int So;
   private boolean b;
   private boolean m;
   private c.l S7 = ((c.l)null).u;
   private final List<BlockPos> pZ = new ArrayList<>();
   private final List<BlockPos> nj = new ArrayList<>();
   private int N7 = -1000000000;
   private int i;
   private final Map<BlockPos, Integer> N6 = new HashMap<>();
   private final Map<BlockPos, Integer> U = new HashMap<>();
   private final Map<BlockPos, Integer> NP = new HashMap<>();
   private final Map<BlockPos, Integer> n1 = new HashMap<>();
   private final Map<BlockPos, BlockState> pY = new HashMap<>();
   private final Map<BlockPos, String> v = new HashMap<>();
   private int mC;
   private int pf;
   private final Map<BlockPos, Integer> mN = new HashMap<>();
   private static final int m9 = 200;
   private final int[] mb = new int[5];
   private final int[] mJ = new int[5];
   private final Map<BlockPos, Integer> mL = new HashMap<>();
   private int nU;
   private final Set<BlockPos> Ne = new HashSet<>();
   private final Set<Long> n_ = new HashSet<>();
   private int NB;
   private int N1;
   private BlockPos F;
   private BlockPos Nv;
   private BlockState nS;
   private final Map<BlockPos, BlockState> V = new HashMap<>();
   private boolean No;
   private BlockPos m6;
   private int m0;
   private Boolean NK;
   private BlockPos t;
   private final Map<BlockPos, BlockState> ND = new HashMap<>();
   private int p5;
   private final Set<BlockPos> mS = new HashSet<>();
   public static final int NQ = 10;
   private List<com.larpclient.loader.features.q0.l.q> H = List.of();
   private int nv;
   private int nA;
   private int pq;
   private int mB;
   private Vec3 pc;
   private List<com.larpclient.loader.features.q0.l.q> pL = List.of();
   private BlockPos nu;
   private double nM;
   private double NJ;
   private double K = 0.245;
   private double NT = 0.6;
   private final SplittableRandom NI = new SplittableRandom();
   private BlockPos Nm;
   private int pS;
   private BlockPos m3;
   public static final double mp = 0.015;
   public static final int p2 = 20;
   public static final int ny = 50;
   private List<com.larpclient.loader.features.q0.zf.q> mZ = List.of();
   private List<com.larpclient.loader.features.q0.zf.q> p0 = List.of();
   private List<com.larpclient.loader.features.q0.zf.q> M = List.of();
   private List<com.larpclient.loader.features.q0.zf.q> m5;
   private final Set<com.larpclient.loader.features.q0.zf.q> f = new HashSet<>();
   private List<com.larpclient.loader.features.q0.zf.q> G = List.of();
   private int Nx = -1;
   private int nG = -1000000000;
   private int nF = -1;
   private int Np = -1000000000;
   private int pj;
   private final Map<Long, Integer> pM = new HashMap<>();
   private int nX = -1;
   private int c;
   private int pk;
   private int NM = -1;
   private int W = -1000000000;
   private int n2 = -1000000000;
   private int Nn;
   private int p_ = -1;
   private int nQ = -1000000000;
   private boolean x;
   private boolean mh;
   private boolean m2;
   private final Set<BlockPos> pP = new HashSet<>();
   private int j = -1;
   private BlockPos o;
   private Direction n3;
   private boolean pE;
   private long Nk = Long.MIN_VALUE;
   private float p4;
   private float N5;
   public static final float mX = 2.5F;
   public static final float mG = -2.0F;
   public static final float Nl = 6.0F;
   public static final float E = 25.0F;
   public static final double Nt = 0.12;
   public static final int pF = 3;
   public static final int Nc = 5;
   private final b pI = new b();
   private final Set<BlockPos> nd = new HashSet<>();
   public static final int mr = 60;
   private boolean L;
   private int n0;
   private com.larpclient.loader.features.q0.zc.w g;
   private int p;
   private int nE;
   private float Ns;
   private float Nd;
   private float mj;
   private float ni;
   private BlockPos pV;
   private int py = -1000000000;
   private int nV;
   private double mR;
   private double NO = 4.0;
   private boolean nq = true;
   public static final double p9 = 4.0;
   public static final double ns = 3.0;
   public static final double r = 7.0;
   public static final double NA = 0.2;
   public static final double pJ = 0.22;
   private final zc no = new zc(this.NI);
   public static final double po = 0.2;
   private com.larpclient.loader.features.q0.zf.q pG;
   private List<com.larpclient.loader.features.q0.zf.n> pn = List.of();
   public static final int mF = 80;
   public static final double Q = 6.0;
   private final Set<BlockPos> nr = new HashSet<>();
   private BlockPos T;
   private int nm = -1;
   private boolean NZ;
   private int ml;
   private Vec3 NF;
   private double C;
   public static final int mx = 30;
   private Vec3 n9 = Vec3.ZERO;
   private boolean mE;
   private boolean Nw;
   private boolean N3;
   private int pz = Integer.MIN_VALUE;
   private int NL = -1;
   private final Set<Item> N9 = new HashSet<>();
   private BlockPos q;
   private BlockPos na;
   private boolean s;
   private int n8 = -1;
   private int e;
   public static final int n5 = 3;
   private final Set<BlockPos> mn = new HashSet<>();
   private boolean pg;
   private boolean mq;
   private boolean nf;
   private boolean m1;
   private BlockPos n;
   private final boolean[] pA = new boolean[2];
   private Screen O;
   public static final double R = 128.0;
   private boolean pK;
   private int pv;
   private int pt;
   private final Set<Integer> nx = new HashSet<>();
   public static final int p3 = 1200;
   private int Nr;
   private int mH;
   private boolean pw;
   private final h6 nn = new h6(com.larpclient.h6.d.QUICK);
   private u n4;
   private String mk;
   private String mz;
   private String d;
   private int NU = -1;
   private boolean ps;
   private boolean px;
   private final Set<BlockPos> Nq = new HashSet<>();
   private int h = -1;
   private boolean ne;
   private q n7;
   private int mv;
   public static final int mu = 20000;
   private int nT;
   private final Set<BlockPos> mc = new HashSet<>();
   public static final int m7 = 3;
   private int mP = -1;
   private int NH = -1;
   private int I = -1000000000;
   private long nw;
   private long pu;
   private final n mY = new n();
   private long m4;
   private long NY;
   private boolean md;
   private int nR;
   private int NG = -1000000000;
   private int pB = -1;
   private int pR;
   public static final long a = 250L;
   public static final int me = 256;
   public static final int m_ = 200000;
   public static final long S = 15000L;
   private Set<BlockPos> nL;
   private Set<BlockPos> nC;
   private String Ny;
   private String nh;
   private s pr;
   private int nc;
   private int nk;
   private final List<BlockPos> mt;
   public static final int NE = 8;
   public static final int w = 12000;
   private sg l;
   private Minecraft nl;
   private int np;
   private int NC;
   private long pd;
   private String N8;
   public static final long nt = 5000000L;
   public static final float k = 2.5F;
   public static final int Y = 6;
   private com.larpclient.loader.features.q0.zf.q pi;
   private int pC;
   private int mM;
   private int nN;
   private int Na;
   private long NR;
   private final Set<Long> mg;
   public static final int N_ = 32;
   public static final int mo = 3;
   private BlockPos mW;
   private int nO;
   public static final int nH = 2;
   public static final int Z = 30;
   private int mO;
   private int n6;
   private String ma;
   private String A;
   private int N0;
   private String p1;
   private String Nb;
   private int pU;
   public static final int pa = 16;
   private Set<Long> mI;
   private long NN;
   private int mm;
   private int nK;
   private int Nh;
   private int p8;
   private int nD;
   public static final int ph = 6;
   public static final int pW = 8;
   public static final int mK = 16;
   public static final int nI = 2;
   public static final int N2 = 6;
   public static final float pl = 1.5F;
   public static final int J = 5;
   public static final int mA = 3;
   private BlockPos pO;
   private BlockPos ng;
   private int S3;
   private int S0;
   private int mD;
   private int mf;
   private int ms;
   private final Map<BlockPos, Integer> NV;
   private float pD;
   private String X;
   public static final double pe = 0.18;
   public static  double z;
   public static final double pT = 0.75;
   private final Set<BlockPos> mU;
   private int pm;
   public static final int nW = 10;
   private static  String[] ab;
   private static  String[] bb;

   public c() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.pR = -1000000000;
      this.Ny = "";
      this.nh = "";
      this.nc = -1000000000;
      this.mt = new ArrayList<>();
      this.nl = Minecraft.getInstance();
      this.N8 = "";
      this.pC = -1;
      this.mM = -1;
      this.NR = Long.MIN_VALUE;
      this.mg = new HashSet<>();
      this.nO = -1;
      boolean var1 = var10000;
      this.mI = Set.of();
      this.NN = Long.MIN_VALUE;
      this.mm = Integer.MIN_VALUE;
      this.nK = -1;
      this.Nh = -1000000000;
      this.nD = -1;
      this.mD = -1000000000;
      this.NV = new HashMap<>();
      this.pD = 88.0F;
      this.mU = new HashSet<>();
      if (com.larpclient.loader.features.q0.w.m) {
         com.larpclient.loader.features.q0.a.bP = !var1;
      }
   }

   private static int N(double var0) {
      boolean var2;
      double var10000;
      label42: {
         var2 = com.larpclient.loader.features.q0.a.bP;
         var10000 = var0;
         double var10001 = 2.0;
         if (!var2) {
            if (var0 < 2.0) {
               return 0;
            }

            var10000 = var0;
            if (var2) {
               break label42;
            }

            var10001 = 3.0;
         }

         if (var10000 < var10001) {
            return 1;
         }

         var10000 = var0;
      }

      double var4 = 3.5;
      if (!var2) {
         if (var10000 < 3.5) {
            return 2;
         }

         var10000 = var0;
         var4 = 4.0;
      }

      double var5;
      int var3 = (var5 = var10000 - var4) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
      if (!var2) {
         var3 = var3 < 0 ? 3 : 4;
      }

      return var3;
   }

   private Minecraft h() {
      return this.nl = Minecraft.getInstance();
   }

   private boolean k() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.nl == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.nl.player == null) {
            return false;
         }

         var10000 = this;
      }

      return var10000.nl.level != null;
   }

   private boolean v() {
      return this.l.h();
   }

   private String R() {
      return this.l.W();
   }

   private void Z(String var1) {
      this.l.o(var1);
   }

   private String w() {
      return this.l.getStatus();
   }

   private String G() {
      return this.l.getName();
   }

   private boolean Q() {
      return this.l.isRuntimeActive();
   }

   private boolean y() {
      return this.l.isEnabled();
   }

   private void n() {
      this.l.disable();
   }

   private void Q$V() {
      this.l.enable();
   }

   private boolean R$Z() {
      return this.l.allowsScreenInteractions();
   }

   public void attach(sg var1, com.larpclient.loader.uw.k var2) {
      this.l = var1;
      this.nl = Minecraft.getInstance();
      this.D = var2.corner1();
      this.mQ = var2.corner2();
      this.y = var2.drillName();
      this.nZ = var2.layerHeight();
      this.B = var2.passWidth();
      this.N4 = var2.reach();
      this.p6 = var2.sweepLeftovers();
      this.nb = var2.sprint();
      this.NX = var2.placeBlocks();
      this.Ng = var2.autoEat();
      this.pX = var2.gappleAfterLosing();
      this.Nu = var2.xpRepair();
      this.m8 = var2.repairAt();
      this.N = var2.showArea();
      this.Nz = var2.showPath();
      this.mi = var2.pauseInGui();
      this.mw = var2.notifyWhenDone();
      this.my = var2.showProgress();
      this.u = var2.collectDrops();
      this.mT = var2.selectKey();
      this.pp = var2.autoTool();
      this.nP = var2.drillCut();
      this.pN = var2.crouch();
      this.nB = var2.cameraSpeed();
      this.n4 = new u(var1);
      this.pr = new s(var1, this.nn, var1x -> this.aimAt(var1x, 12.0F));
   }

   public void close() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.l == null) {
            return;
         }

         var10000 = this;
      }

      label56: {
         label55: {
            label54: {
               label60: {
                  label61: {
                     label51: {
                        if (!var1) {
                           if (var10000.P == null) {
                              var10000 = this;
                              if (var1) {
                                 break label61;
                              }

                              if (this.nL == null) {
                                 break label51;
                              }
                           }

                           var10000 = this;
                        }

                        gw.C(var10000.G(), a(-918, 712), new Object[]{this.NB});
                     }

                     this.O(a(-781, -1194));
                     if (var1) {
                        break label60;
                     }

                     this.m1 = false;
                     var10000 = this;
                  }

                  if (!var10000.px) {
                     var10000 = this;
                     if (var1) {
                        break label54;
                     }

                     if (this.P == null) {
                        var10000 = this;
                        if (var1) {
                           break label56;
                        }

                        if (this.nL == null) {
                           break label55;
                        }
                     }
                  }

                  this.F();
               }

               var10000 = this;
            }

            var10000.n4.A();
         }

         qt.P(this.l);
         rj.A(this.l);
         var10000 = this;
      }

      q7.y(var10000.l);
   }

   public String startBlockSet(Collection<BlockPos> var1, String var2) {
      c var4 = this;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = var4;
      if (!var3) {
         if (var4.y()) {
            return a(-696, 20409);
         }

         var10000 = this;
      }

      String var5 = hu.n(var10000.l);
      String var9 = var5;
      if (!var3) {
         if (var5 == null) {
            Collection var10 = var1;
            if (!var3) {
               if (var1 == null) {
                  return a(-1010, 14428);
               }

               var10 = var1;
            }

            if (!var10.isEmpty()) {
               HashSet var6 = new HashSet(var1.size() * 2);
               Iterator var7 = var1.iterator();

               while (true) {
                  if (var7.hasNext()) {
                     BlockPos var8 = (BlockPos)var7.next();
                     var6.add(var8.immutable());
                     if (var3) {
                        break;
                     }

                     if (!var3) {
                        continue;
                     }
                  }

                  var4.mk = null;
                  var4.nC = var6;
                  break;
               }

               String var10001 = var2;
               if (!var3) {
                  var10001 = var2 == null ? "" : var2;
               }

               var4.nh = var10001;
               var4.Q();
               return null;
            }

            return a(-1010, 14428);
         }

         var9 = "Turn off " + var5 + " first; one bot runs at a time.";
      }

      return var9;
   }

   public boolean stopBlockSet(String var1) {
      c var3 = this;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      boolean var10000 = var3.Q();
      if (!var2) {
         label27:
         if (var10000) {
            c var4 = var3;
            if (!var2) {
               if (var3.nL == null) {
                  break label27;
               }

               var4 = var3;
            }

            if (!var2) {
               if (var4.ne) {
                  break label27;
               }

               gw.C(var3.G(), a(-922, 12200), new Object[]{var1});
               var3.K("stopped mining out " + var3.Ny + ": " + var1 + ".");
               var4 = var3;
            }

            var4.n();
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   public boolean miningBlockSet() {
      c var2 = this;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = var2;
      if (!var1) {
         if (!var2.Q()) {
            return false;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.nL == null) {
            return false;
         }

         var10000 = var2;
      }

      return var1 ? var10000.ne : !var10000.ne;
   }

   public int blockSetLeft() {
      c var2 = this;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = var2;
      if (!var1) {
         if (var2.nL == null) {
            return -1;
         }

         var10000 = var2;
      }

      byte var3 = (byte)(var10000.ne ? 1 : 0);
      if (!var1) {
         if (var10000.ne) {
            return -1;
         }

         var3 = 0;
      }

      return Math.max(var3, var2.NH);
   }

   public void turnOff(Runnable var1) {
      this.mk = null;
      var1.run();
   }

   public List<com.larpclient.hu.v> commands() {
      return List.of(
         new com.larpclient.hu.v(a(-813, 12311), a(-989, -22283), this::Z),
         new com.larpclient.hu.v(a(-813, 12311), a(-816, 26476), this::f),
         new com.larpclient.hu.v(a(-813, 12311), a(-849, -26548), this::T),
         new com.larpclient.hu.v(a(-962, 24520), a(-692, 29982), this::h),
         new com.larpclient.hu.v(a(-962, 24520), a(-804, 31853), this::q),
         new com.larpclient.hu.v(a(-962, 24520), a(-857, -12921), this::b)
      );
   }

   public String detail() {
      String var2;
      c var5;
      label28: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         var2 = ((String)this.y.getValue()).trim();
         boolean var1 = var10000;
         boolean var4 = var2.isEmpty();
         if (!var1) {
            if (var4) {
               return a(-1002, -11689);
            }

            var5 = this;
            if (var1) {
               break label28;
            }

            var4 = this.k();
         }

         if (!var4) {
            return "Drill: any item named like \"" + var2 + "\".";
         }

         var5 = this;
      }

      int var3 = var5.T$I();
      return var3 >= 0
         ? "Drill: " + this.nl.player.getInventory().getItem(var3).getHoverName().getString() + " (hotbar slot " + (var3 + 1) + ")."
         : "Drill: \"" + var2 + "\" is not in your hotbar, so the pickaxe mines everything.";
   }

   private String f() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      q.m var2 = this.V();
      boolean var1 = var10000;
      if (var2 == null) {
         return a(-933, -24454);
      }

      c var3 = this;
      if (!var1) {
         if (!this.k()) {
            return a(-771, 30109);
         }

         var3 = this;
      }

      var3.pu = System.currentTimeMillis() + 15000L;
      return "Showing " + var2.describe() + " for 15 seconds.";
   }

   private String Z() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (!this.k()) {
            return a(-884, -17187);
         }

         var10000 = this;
      }

      String var2 = var10000.c();
      String var3 = var2;
      if (!var1) {
         var3 = var2 != null ? var2 : a(-942, 27391);
      }

      return var3;
   }

   private String h$String() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (!this.k()) {
            return a(-771, 30109);
         }

         var10000 = this;
      }

      ItemStack var2 = var10000.nl.player.getMainHandItem();
      return var2.isEmpty() ? a(-841, -2859) : this.p(var2);
   }

   private String q() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (!this.k()) {
            return a(-771, 30109);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Q()) {
            return a(-770, -9597);
         }

         this.m1 = true;
         this.O = this.nl.gui.screen();
         this.nl.gui.setScreen(new InventoryScreen(this.nl.player));
         gw.a(this.G(), a(-931, 14343), new Object[0]);
         var10000 = this;
      }

      var10000.K(a(-808, 15237));
      return a(-818, 31413);
   }

   private String b() {
      this.y.I("");
      this.y$V();
      return a(-810, -21863);
   }

   private String p(ItemStack var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      String var3 = var1.getHoverName().getString().trim();
      if (!var2) {
         if (var3.length() > 128) {
            var3 = var3.substring(0, 128);
         }

         this.y.I(var3);
         this.y$V();
         gw.C(this.G(), a(-1005, 3991), new Object[]{var3});
      }

      return "Drill set to " + var3 + ".";
   }

   public boolean pickDrill(ItemStack var1) {
      c var3 = this;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      boolean var10000 = var3.m1;
      if (!var2) {
         label23:
         if (var3.m1) {
            ItemStack var6 = var1;
            if (!var2) {
               if (var1 == null) {
                  break label23;
               }

               var6 = var1;
            }

            var10000 = var6.isEmpty();
            if (var2) {
               return var10000;
            }

            if (!var10000) {
               var3.m1 = false;
               String var4 = var3.p(var1);
               var3.K(var4.substring(0, 1).toLowerCase(Locale.ROOT) + var4.substring(1));
               Screen var5 = var3.O;
               var3.O = null;
               this.h().gui.setScreen(var5);
               return true;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public boolean pickingDrill() {
      c var1 = this;
      return var1.m1;
   }

   private String T() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.Q()) {
            return a(-947, 23520);
         }

         this.D.I("");
         this.mQ.I("");
         this.pu = 0L;
         var10000 = this;
      }

      var10000.y$V();
      return a(-898, -21058);
   }

   private void y$V() {
      rm.L();
   }

   public String summary() {
      boolean var1;
      c var10000;
      var1 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label42:
      if (!var1) {
         if (this.nL != null) {
            var10000 = this;
            if (var1) {
               break label42;
            }

            if (this.P != null) {
               var10000 = this;
               if (var1) {
                  break label42;
               }

               if (this.Q()) {
                  return "Mining out " + this.Ny + ": " + this.P.u().describe() + ". " + this.u() + ".";
               }
            }
         }

         var10000 = this;
      }

      q.m var2 = var10000.V();
      q.m var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return a(-904, -7408);
         }

         var4 = var2;
      }

      String var3 = "Area: " + var4.describe();
      var10000 = this;
      if (!var1) {
         if (!this.Q()) {
            return var3 + ". Stand on top of it and turn the miner on.";
         }

         var10000 = this;
      }

      return var10000.P != null ? var3 + ". " + this.u() + "." : var3 + ". Stand on top of it and turn the miner on.";
   }

   public List<t> settingGroups() {
      return List.of(
         new t(a(-965, -12325), List.of(this.nB, this.mT))
            .with(
               new com.larpclient.hu.i(
                  this::o,
                  List.of(
                     List.of(
                        this.l.B(a(-1024, 26868), a(-952, 16351)),
                        this.l.B(a(-996, 15834), a(-892, 26561)).availableWhen(() -> this.V() != null),
                        this.l.B(a(-862, -3154), a(-1016, -27050)).availableWhen(() -> this.V() != null)
                     )
                  )
               )
            ),
         new t(a(-972, 2635), List.of(this.y, this.nP))
            .with(
               new com.larpclient.hu.i(
                  this::k,
                  List.of(List.of(this.l.B(a(-970, -1394), a(-894, 15589)), this.l.B(a(-953, -27276), a(-910, -3653)), this.l.B(a(-856, 12924), a(-845, 5817))))
               )
            ),
         new t(a(-851, 826), List.of(this.pp, this.NX, this.u, this.nb, this.pN)),
         new t(a(-812, -4650), List.of(this.Ng, this.pX, this.Nu, this.m8)),
         new t(a(-967, 9214), List.of(this.N, this.Nz, this.my, this.mw)),
         com.larpclient.hu.t.advanced(a(-840, -25368), List.of(this.D, this.mQ, this.nZ, this.B, this.N4, this.p6, this.mi))
      );
   }

   private String o() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      q.m var2 = this.V();
      boolean var1 = var10000;
      q.m var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return a(-852, 9063);
         }

         var3 = var2;
      }

      String var4 = var3.describe();
      String var10001 = I(var2);
      if (!var1) {
         var10001 = var10001 != null ? a(-999, 12103) : "";
      }

      return var4 + var10001;
   }

   private String k$String() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (!this.k()) {
            return this.detail();
         }

         var10000 = this;
      }

      int var2 = var10000.G$I();
      return this.detail() + (var2 >= 0 ? " Pickaxe: " + this.nl.player.getInventory().getItem(var2).getHoverName().getString() + "." : a(-814, -16618));
   }

   public com.larpclient.hu.h status() {
      StringBuilder var14 = null;
      int var18 = 0;
      c var19 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.Q()) {
            return new com.larpclient.hu.h(this.P == null ? a(-982, -12105) : (this.nL != null ? "Mining out " + this.Ny + ". " : "") + this.u() + ".", false);
         }

         var10000 = this;
      }

      q.m var2 = var10000.V();
      q.m var15 = var2;
      if (!var1) {
         if (var2 == null) {
            return new com.larpclient.hu.h(a(-837, -1148), false);
         }

         var15 = var2;
      }

      if (I(var15) != null) {
         return new com.larpclient.hu.h(a(-930, -26233), true);
      }

      var10000 = this;
      if (!var1) {
         if (!this.k()) {
            return new com.larpclient.hu.h(a(-978, 22637), false);
         }

         var10000 = this;
      }

      String var3 = hu.n(var10000.l);
      if (var3 != null) {
         return new com.larpclient.hu.h(var3 + " is running. One bot runs at a time.", true);
      }

      BlockPos var4 = this.p$BlockPos();
      int var5 = Math.max(Math.max(var2.minX() - var4.getX(), var4.getX() - var2.maxX()), Math.max(var2.minZ() - var4.getZ(), var4.getZ() - var2.maxZ()));
      int var17 = var5;
      if (!var1) {
         if (var5 > 16) {
            return new com.larpclient.hu.h("You are " + var5 + " blocks from the area. Stand on it or next to it.", true);
         }

         var17 = var4.getY();
      }

      if (!var1) {
         if (var17 < var2.minY()) {
            return new com.larpclient.hu.h(a(-793, 5843), true);
         }

         var17 = this.G$I();
      }

      int var6;
      int var7;
      var6 = var17;
      var7 = this.T$I();
      var18 = var6;
      label114:
      if (!var1) {
         if (var6 < 0) {
            var18 = var7;
            if (var1) {
               break label114;
            }

            if (var7 < 0) {
               return new com.larpclient.hu.h(a(-873, 9057), true);
            }
         }

         var18 = (int)Math.ceil(var2.sizeY() / (Double)this.nZ.getValue());
      }

      int var8 = var18;
      ArrayList var9 = new ArrayList();
      int[] var10 = new int[]{var7, var6};
      int var11 = var10.length;
      int var12 = 0;

      while (var12 < var11) {
         int var13 = var10[var12];
         if (!var1) {
            if (var13 >= 0) {
               var9.add(this.nl.player.getInventory().getItem(var13).getHoverName().getString());
            }

            var12++;
         }

         if (var1) {
            break;
         }
      }

      var14 = new StringBuilder(
         "Will clear " + var2.describe() + " in " + var8 + (var8 == 1 ? a(-971, 11113) : a(-794, 27073)) + " with " + String.join(a(-792, 11248), var9) + "."
      );
      var19 = this;
      label98:
      if (!var1) {
         if ((Boolean)this.NX.getValue()) {
            var19 = this;
            if (var1) {
               break label98;
            }

            if (this.Q$I() < 0) {
               var14.append(a(-945, 23850));
            }
         }

         var19 = this.Ng.getValue();
      }

      int var20 = (Boolean)var19;
      if (!var1) {
         if (var20 == 0) {
            return new com.larpclient.hu.h(var14.toString(), false);
         }

         var20 = com.larpclient.loader.features.q0.u.J(var0 -> var0.get(DataComponents.FOOD) != null);
      }

      if (var20 < 0) {
         var14.append(a(-901, 11704));
      }

      return new com.larpclient.hu.h(var14.toString(), false);
   }

   private q.m V() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      int[] var2 = com.larpclient.loader.features.q0.q.K((String)this.D.getValue());
      boolean var1 = var10000;
      int[] var3 = com.larpclient.loader.features.q0.q.K((String)this.mQ.getValue());
      int[] var4 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var4 = var3;
      }

      if (!var1) {
         if (var4 == null) {
            return null;
         }

         var4 = var2;
      }

      return q.m.of(var4, var3);
   }

   private String c$String() {
      w8 var4 = null;
      boolean var6 = false;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.Q()) {
            return a(-854, -10874);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.pg) {
            return null;
         }

         this.pg = true;
         this.pA[0] = this.pA[1] = false;
         this.n = null;
         this.nl.gui.setScreen(null);
         var10000 = this;
      }

      w8 var2;
      var2 = var10000.u();
      var4 = var2;
      label81:
      if (!var1) {
         label79:
         if (var2 != null) {
            label88: {
               w8 var5 = var2;
               if (!var1) {
                  if (!var2.isEnabled()) {
                     var4 = var2;
                     if (var1) {
                        break label81;
                     }

                     if (var2.b()) {
                        break label79;
                     }
                  }

                  var4 = var2;
                  if (var1) {
                     break label88;
                  }

                  var2.p((Double)this.nB.getValue());
                  var5 = var2;
               }

               if (!var5.isEnabled()) {
                  var2.setEnabled(true);
                  this.mq = var2.isEnabled();
               }

               var4 = var2;
            }

            if (var1) {
               break label81;
            }

            if (!var4.isEnabled()) {
               var2.X();
            }
         }

         var4 = var2;
      }

      label62: {
         label90: {
            if (!var1) {
               if (var4 == null) {
                  break label90;
               }

               var4 = var2;
            }

            var6 = var4.isEnabled();
            if (var1) {
               break label62;
            }

            if (var6) {
               var6 = true;
               break label62;
            }
         }

         var6 = false;
      }

      boolean var3 = var6;
      gw.C(this.G(), a(-919, 27028), new Object[]{var3 ? " with Freecam at " + var2.y() + " blocks/s" : a(-960, -6869)});
      if (var3) {
         this.K("fly with the movement keys at " + ((Double)this.nB.getValue()).intValue() + " blocks a second; the mouse wheel changes it. Esc finishes.");
      }

      return null;
   }

   private w8 u() {
      return (w8)rm.O(w8.class);
   }

   public static String I(q.m var0) {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      q.m var10000 = var0;
      if (!var1) {
         if (var0.sizeX() > 256) {
            return String.format(Locale.ROOT, a(-859, 7255), var0.sizeX(), var0.sizeY(), var0.sizeZ(), 256);
         }

         var10000 = var0;
      }

      return var10000.sizeZ() <= 256 ? null : String.format(Locale.ROOT, a(-859, 7255), var0.sizeX(), var0.sizeY(), var0.sizeZ(), 256);
   }

   private void O(String var1) {
      java.lang.String var7 = null;
      boolean[] var9 = null;
      int var10 = 0;
      int var11 = 0;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (!this.pg) {
            return;
         }

         this.pg = false;
         this.n = null;
         var10000 = this;
      }

      w8 var3 = var10000.u();
      label135:
      if (!var2) {
         if (var3 != null) {
            var3.X();
            if (var2) {
               break label135;
            }

            label131:
            if (this.mq) {
               w8 var6 = var3;
               if (!var2) {
                  if (!var3.isEnabled()) {
                     break label131;
                  }

                  var6 = var3;
               }

               var6.setEnabled(false);
            }
         }

         this.mq = false;
         this.y$V();
      }

      q.m var4 = this.V();
      if (var4 != null) {
         this.pu = System.currentTimeMillis() + 15000L;
      }

      String var14;
      String var10001;
      Object[] var10002;
      label121: {
         var7 = this.G();
         var10001 = a(-828, -18950);
         var10002 = new Object[]{var1, null, null, null};
         q.m var10005 = var4;
         if (!var2) {
            if (var4 == null) {
               var14 = a(-797, 14066);
               break label121;
            }

            var10005 = var4;
         }

         var14 = var10005.describe();
      }

      var10002[1] = var14;
      var10002[2] = this.pA[0] ? "1" : "";
      var10002[3] = this.pA[1] ? "2" : "";
      gw.C(var7, var10001, var10002);
      if (this.k()) {
         q.m var8 = var4;
         if (!var2) {
            if (var4 == null) {
               this.K(a(-994, -27404));
               if (!var2) {
                  return;
               }
            }

            var8 = var4;
         }

         if (I(var8) != null) {
            label105: {
               label141: {
                  label142: {
                     var9 = this.pA;
                     var11 = 0;
                     label102:
                     if (!var2) {
                        if (this.pA[0]) {
                           var9 = this.pA;
                           var11 = 1;
                           if (var2) {
                              break label102;
                           }

                           if (!this.pA[1]) {
                              var10 = 2;
                              break label105;
                           }
                        }

                        var9 = this.pA;
                        if (var2) {
                           break label142;
                        }

                        var11 = 1;
                     }

                     if (!var9[var11]) {
                        break label141;
                     }

                     var9 = this.pA;
                  }

                  var10 = (var9[0] ? 1 : 0);
                  if (var2) {
                     break label105;
                  }

                  if (var10 == 0) {
                     var10 = 1;
                     break label105;
                  }
               }

               var10 = 0;
            }

            label144: {
               byte var5 = var10;
               byte var12 = var5;
               if (!var2) {
                  if (var5 <= 0) {
                     var10001 = "the area is " + var4.describe() + "; each side across can be at most 256 blocks. Pick the corners again.";
                     break label144;
                  }

                  var12 = var5;
               }

               var10001 = "corner "
                  + var12
                  + " is still "
                  + (String)(var5 == 1 ? this.D : this.mQ).getValue()
                  + " from before, so the area is "
                  + var4.describe()
                  + ". Pick corner "
                  + var5
                  + " too ("
                  + (var5 == 1 ? a(-882, 17929) : a(-855, -16308))
                  + " click).";
            }

            this.K(var10001);
            if (!var2) {
               return;
            }
         }

         this.K("area set: " + var4.describe() + ". Stand on top of it and turn the miner on.");
      }
   }

   public boolean selectingArea() {
      c var1 = this;
      return var1.pg;
   }

   public void selectClick(int var1) {
      c var3 = this;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = var3;
      if (!var2) {
         if (!var3.pg) {
            return;
         }

         var10000 = var3;
      }

      if (!var2) {
         if (!var10000.k()) {
            return;
         }

         var10000 = var3;
      }

      BlockPos var4 = var10000.r();
      if (!var2) {
         if (var4 != null) {
            vp var5 = var1 == 0 ? var3.D : var3.mQ;
            var5.I(com.larpclient.loader.features.q0.q.D(var4.getX(), var4.getY(), var4.getZ()));
            int var10001 = var1;
            if (!var2) {
               var10001 = var1 == 0 ? 0 : 1;
            }

            var3.pA[var10001] = true;
            gw.a(var3.G(), a(-907, -14103), new Object[]{var1 + 1, var4.toShortString()});
            return;
         }

         var3.K(a(-843, -21407));
      }
   }

   private BlockPos r() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      boolean var2 = qe.q();
      boolean var1 = var10000;
      Vec3 var3 = var2 ? qe.h(1.0F) : this.nl.player.getEyePosition();
      float var4 = var2 ? qe.H() : this.nl.player.getYRot();
      float var5 = var2 ? qe.x() : this.nl.player.getXRot();
      Vec3 var6 = var3.add(Vec3.directionFromRotation(var5, var4).scale(128.0));
      BlockHitResult var7 = this.nl.level.clip(new ClipContext(var3, var6, Block.OUTLINE, Fluid.NONE, this.nl.player));
      BlockHitResult var8 = var7;
      if (!var1) {
         if (var7.getType() != Type.BLOCK) {
            return null;
         }

         var8 = var7;
      }

      return var8.getBlockPos().immutable();
   }

   public void clientTick() {
      this.s();
   }

   public void cornerChanged() {
      this.pu = System.currentTimeMillis() + 15000L;
   }

   private void s() {
      c var5 = null;
      boolean var6 = false;
      c var7 = null;
      c var8 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      Object var10000 = this;
      if (!var1) {
         if (!this.k()) {
            c var9 = this;
            if (!var1) {
               if (this.pg) {
                  this.pg = false;
                  if (var1) {
                     return;
                  }

                  this.mq = false;
                  w8 var4 = this.u();
                  if (var4 != null) {
                     var4.X();
                  }
               }

               var9 = this;
            }

            var9.m1 = false;
            return;
         }

         var10000 = this;
      }

      label128: {
         label132: {
            label133: {
               label125:
               if (!var1) {
                  if (((c)var10000).m1) {
                     var10000 = this;
                     if (var1) {
                        break label125;
                     }

                     if (!(this.nl.gui.screen() instanceof InventoryScreen)) {
                        this.m1 = false;
                        this.O = null;
                     }
                  }

                  var5 = this;
                  if (var1) {
                     break label133;
                  }

                  var10000 = this.mT.getValue();
               }

               if ((Integer)var10000 == -1) {
                  break label132;
               }

               var5 = this;
            }

            if (!var1) {
               if (var5.nl.gui.screen() != null) {
                  break label132;
               }

               var5 = this;
            }

            if (!var1) {
               if (!var5.nl.isWindowActive()) {
                  break label132;
               }

               var5 = this;
            }

            var6 = q_.i(var5.nl.getWindow().handle(), (Integer)this.mT.getValue());
            if (var1) {
               break label128;
            }

            if (var6) {
               var6 = true;
               break label128;
            }
         }

         var6 = false;
      }

      label135: {
         label97: {
            boolean var2 = var6;
            if (!var1) {
               if (var2) {
                  var7 = this;
                  if (var1) {
                     break label97;
                  }

                  label90:
                  if (!this.nf) {
                     var7 = this;
                     if (!var1) {
                        if (this.pg) {
                           this.O(a(-694, 3311));
                           if (!var1) {
                              break label90;
                           }
                        }

                        var7 = this;
                     }

                     if (var1) {
                        break label97;
                     }

                     String var3 = var7.c();
                     if (var3 != null) {
                        this.K(var3.substring(0, 1).toLowerCase(Locale.ROOT) + var3.substring(1));
                     }
                  }
               }

               var8 = this;
               if (var1) {
                  break label135;
               }

               this.nf = var2;
            }

            var7 = this;
         }

         if (!var7.pg) {
            return;
         }

         var8 = this;
      }

      if (!var1) {
         if (var8.nl.gui.screen() != null) {
            this.O(a(-833, -25089));
            return;
         }

         var8 = this;
      }

      var8.n = this.r();
   }

   public void enable(Runnable var1) {
      c var33 = null;
      c var39 = null;
      c var41 = null;
      String var42 = null;
      c var44 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      var1.run();
      boolean var2 = (var10000 != 0);
      c var23 = this;
      if (!var2) {
         this.F();
         if (this.pg) {
            this.O(a(-941, -28684));
         }

         var23 = this;
      }

      if (!var2) {
         if (var23.mk != null) {
            String var22 = this.mk;
            this.mk = null;
            this.q("it stopped earlier because " + var22 + ". Turn it on again to carry on");
            return;
         }

         var23 = this;
      }

      if (!var2) {
         if (var23.nC != null) {
            Set var21 = this.nC;
            this.nC = null;
            this.R(var21, this.nh);
            return;
         }

         var23 = this;
      }

      q.m var3 = var23.V();
      q.m var24 = var3;
      if (!var2) {
         if (var3 == null) {
            this.q(a(-948, 4553));
            return;
         }

         var24 = var3;
      }

      String var4 = I(var24);
      String var25 = var4;
      if (!var2) {
         if (var4 != null) {
            this.q(var4);
            return;
         }

         var25 = hu.n(this.l);
      }

      String var5 = var25;
      if (!var2) {
         if (var5 == null) {
            BlockPos var6 = this.p$BlockPos();
            double var7 = Math.max(
               Math.max(var3.minX() - var6.getX(), var6.getX() - var3.maxX()), Math.max(var3.minZ() - var6.getZ(), var6.getZ() - var3.maxZ())
            );
            double var56;
            var10000 = (var56 = var7 - 16.0) == 0.0 ? 0 : (var56 < 0.0 ? -1 : 1);
            if (!var2) {
               if (var10000 > 0) {
                  this.q("stand inside or next to the area to start (you are " + (int)var7 + " blocks away)");
                  return;
               }

               var10000 = var6.getY();
            }

            if (!var2) {
               if (var10000 < var3.minY()) {
                  this.q(a(-1022, 6742));
                  return;
               }

               var10000 = this.G$I();
            }

            int var9;
            label388: {
               label406: {
                  var9 = var10000;
                  var10000 = var9;
                  if (!var2) {
                     if (var9 >= 0) {
                        break label406;
                     }

                     var10000 = this.T$I();
                  }

                  if (var2) {
                     break label388;
                  }

                  if (var10000 >= 0) {
                     var10000 = 1;
                     break label388;
                  }
               }

               var10000 = 0;
            }

            int var10;
            label377: {
               var10 = var10000;
               var10000 = var9;
               if (!var2) {
                  if (var9 >= 0) {
                     break label377;
                  }

                  var10000 = var10;
               }

               if (var10000 == 0) {
                  this.q(a(-903, 2111));
                  return;
               }
            }

            Inventory var29 = this.nl.player.getInventory();
            int var10001 = var10;
            if (!var2) {
               var10001 = var10 != 0 ? this.T$I() : var9;
            }

            ItemStack var11 = var29.getItem(var10001);
            this.P = new q(var3, ((Double)this.nZ.getValue()).intValue(), ((Double)this.B.getValue()).intValue(), var6.getX(), var6.getZ());
            this.Nf = this.nl.level;
            this.pQ = this.nl.player;
            this.n4.e();
            var10001 = this.T$I();
            if (!var2) {
               var10001 = var10001 < 0 ? 1 : 0;
            }

            label368: {
               this.b = (var10001 != 0);
               var10000 = var6.getY();
               if (!var2) {
                  if (var10000 > var3.maxY()) {
                     var10000 = 0;
                     break label368;
                  }

                  var10000 = 0;
               }

               var10000 = Math.max(var10000, this.P.N(var6.getY()));
            }

            int var12;
            label362: {
               label361: {
                  label407: {
                     label408: {
                        var12 = var10000;
                        var10000 = var12;
                        if (!var2) {
                           if (var12 <= 0) {
                              break label407;
                           }

                           var33 = this;
                           if (var2) {
                              break label408;
                           }

                           var10000 = (this.l().equals(this.d) ? 1 : 0);
                        }

                        if (var10000 != 0) {
                           var10000 = var12;
                           if (var2) {
                              break label362;
                           }

                           if (var12 >= this.NU) {
                              break label361;
                           }
                        }

                        var33 = this;
                     }

                     var10000 = (((var33.m(var6) ? 1 : 0) != 0) ? 1 : 0);
                     if (var2) {
                        break label362;
                     }

                     if (var10000 != 0) {
                        break label361;
                     }
                  }

                  var10000 = 0;
                  break label362;
               }

               var10000 = 1;
            }

            int var13 = var10000;
            var10000 = var13;
            if (!var2) {
               var10000 = var13 != 0 ? var12 : this.t();
            }

            int var14 = var10000;
            var10000 = var14;
            if (!var2) {
               if (var14 == -1) {
                  gw.C(this.G(), a(-867, -24336), new Object[]{var3.describe()});
                  this.K("there is nothing to mine in " + var3.describe() + ": every block in it is gone already.");
                  this.ps = true;
                  this.n();
                  return;
               }

               var10000 = var14;
            }

            label337: {
               label410: {
                  if (!var2) {
                     if (var10000 < 0) {
                        break label410;
                     }

                     var10000 = var14;
                  }

                  if (var2) {
                     break label337;
                  }

                  if (var10000 < var12) {
                     var10000 = 1;
                     break label337;
                  }
               }

               var10000 = 0;
            }

            int var15 = var10000;
            var10000 = var15;
            if (!var2) {
               var10000 = var15 != 0 ? this.T(this.P.Z(var12).top()) : 0;
            }

            int var16;
            label424: {
               var16 = var10000;
               var10000 = var15;
               label313:
               if (!var2) {
                  label322: {
                     if (var15 != 0) {
                        var39 = this;
                        if (var2) {
                           break label424;
                        }

                        if (!(Boolean)this.NX.getValue()) {
                           break label322;
                        }

                        var10000 = (this.Q() ? 1 : 0);
                        if (var2) {
                           break label313;
                        }

                        if (var10000 < 0) {
                           break label322;
                        }
                     }

                     var10000 = var15;
                     break label313;
                  }

                  var39 = this;
                  break label424;
               }

               label306: {
                  if (!var2) {
                     if (var10000 == 0) {
                        break label306;
                     }

                     double var57;
                     var10000 = (var57 = var7 - 2.0) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1);
                  }

                  if (var10000 > 0) {
                     this.q(
                        "the layers above you still have "
                           + var16
                           + " blocks to mine. Stand on top of the area, or right next to it (you are "
                           + (int)var7
                           + " blocks away) so the miner can pillar up beside it"
                     );
                     return;
                  }
               }

               var10001 = var15;
               if (!var2) {
                  var10001 = var15 != 0 ? var14 : var12;
               }

               label299: {
                  this.So = var10001;
                  this.N1 = this.So;
                  this.nw = System.currentTimeMillis();
                  this.mP = (this.NH = this.Y() ? 1 : 0);
                  this.I = this.nl.player.tickCount;
                  c var49 = this;
                  if (!var2) {
                     if (this.So <= 0) {
                        var10001 = 0;
                        break label299;
                     }

                     var49 = this;
                  }

                  var10001 = var49.T$I(this.P.Z(this.So).top());
               }

               StringBuilder var17;
               int var18;
               this.nR = var10001;
               this.pu = 0L;
               var17 = new StringBuilder(var11.getHoverName().getString());
               var18 = this.T$I();
               var10000 = var18;
               label293:
               if (!var2) {
                  if (var18 >= 0) {
                     var10000 = var10;
                     if (var2) {
                        break label293;
                     }

                     if (var10 == 0) {
                        var17.insert(0, this.nl.player.getInventory().getItem(var18).getHoverName().getString() + " and ");
                     }
                  }

                  var10000 = var15;
               }

               label286: {
                  label414: {
                     if (!var2) {
                        if (var10000 != 0) {
                           var42 = ", pillaring up to layer " + (this.So + 1) + " first: the layers above you still have " + var16 + " blocks";
                           break label286;
                        }

                        var41 = this;
                        if (var2) {
                           break label414;
                        }

                        var10000 = this.So;
                     }

                     if (var10000 <= 0) {
                        var42 = "";
                        break label286;
                     }

                     var41 = this;
                  }

                  var42 = ", starting at layer "
                     + (var41.So + 1)
                     + " where you stand (the "
                     + this.T(this.P.Z(this.So).top())
                     + " blocks in the layers above you are mined at the end)";
               }

               String var19 = var42;
               this.K("mining " + var3.describe() + " in " + this.P.M() + " layers with " + var17 + var19 + ".");
               ArrayList var20 = new ArrayList();
               var10000 = var18;
               if (!var2) {
                  if (var18 < 0) {
                     var20.add("no hotbar item matches Drill Name \"" + (String)this.y.getValue() + "\", so the pickaxe mines everything");
                  }

                  var10000 = var10;
               }

               label416: {
                  if (!var2) {
                     if (var10000 != 0) {
                        var20.add(a(-985, 129));
                     }

                     var44 = this.NX.getValue();
                     if (var2) {
                        break label416;
                     }

                     var10000 = (Boolean)var44;
                  }

                  if (var10000 != 0) {
                     var44 = this;
                     if (var2) {
                        break label416;
                     }

                     if (this.Q$I() < 0) {
                        var20.add(a(-913, 8469));
                     }
                  }

                  var44 = this.Ng.getValue();
               }

               label261:
               if (!var2) {
                  if ((Boolean)var44) {
                     var44 = (Predicate<ItemStack>)var0 -> var0.get(DataComponents.FOOD) != null;
                     if (var2) {
                        break label261;
                     }

                     if (com.larpclient.loader.features.q0.u.J((Predicate<ItemStack>)var44) < 0) {
                        var20.add(a(-896, 23884));
                     }
                  }

                  var44 = this.Nu.getValue();
               }

               var10000 = (Boolean)var44;
               label254:
               if (!var2) {
                  label252:
                  if (var10000 != 0) {
                     var10000 = (com.larpclient.loader.features.q0.u.U(var11) ? 1 : 0);
                     if (!var2) {
                        if (var10000 == 0) {
                           var10000 = var18;
                           if (var2) {
                              break label254;
                           }

                           if (var18 < 0) {
                              break label252;
                           }

                           var10000 = (com.larpclient.loader.features.q0.u.U(this.nl.player.getInventory().getItem(var18)) ? 1 : 0);
                           if (var2) {
                              break label254;
                           }

                           if (var10000 == 0) {
                              break label252;
                           }
                        }

                        var10000 = com.larpclient.loader.features.q0.u.J(var0 -> var0.is(Items.EXPERIENCE_BOTTLE));
                     }

                     if (var2) {
                        break label254;
                     }

                     if (var10000 < 0) {
                        var20.add(a(-787, 2009));
                     }
                  }

                  var10000 = (var20.isEmpty() ? 1 : 0);
               }

               if (var10000 == 0) {
                  this.K("heads up: " + String.join(a(-827, 15572), var20) + ".");
               }

               String var46 = this.G();
               String var51 = a(-1020, 15322);
               Object[] var10002 = new Object[9];
               Object[] var10003 = var10002;
               byte var10004 = 0;
               String var10005 = var3.describe();
               if (!var2) {
                  var10002[0] = var10005;
                  var10002[1] = var6.toShortString();
                  var10002[2] = this.P.M();
                  var10002[3] = this.So + 1;
                  var10003 = var10002;
                  var10004 = 4;
                  var10005 = this.P.k() ? "X" : "Z";
               }

               label232: {
                  var10003[var10004] = var10005;
                  var10002[5] = this.P.f();
                  var10003 = var10002;
                  var10004 = 6;
                  int var54 = var18;
                  if (!var2) {
                     var10002[6] = var18;
                     var10002[7] = this.mP;
                     var10003 = var10002;
                     var10004 = 8;
                     if (var15 != 0) {
                        var10005 = ", pillaring up from layer " + (var12 + 1);
                        break label232;
                     }

                     var54 = var13;
                  }

                  var10005 = var54 != 0 ? a(-1012, -32281) : "";
               }

               var10003[var10004] = var10005;
               gw.C(var46, var51, var10002);
               this.px = true;
               return;
            }

            var39.q(
               "the layers above you still have "
                  + var16
                  + " blocks to mine. Stand on top of the area to start, or put blocks in your hotbar with Place Blocks on so the miner can pillar up to them"
            );
            return;
         }

         this.q("turn off " + var5 + " first; one bot runs at a time");
      }
   }

   public void disable(Runnable var1) {
      int var5 = 0;
      boolean var2;
      c var10000;
      var2 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label58:
      if (!var2) {
         if (this.y()) {
            var10000 = this;
            if (var2) {
               break label58;
            }

            if (this.P != null) {
               this.mk = a(-858, 13362);
               gw.C(this.G(), a(-1001, -11579), new Object[]{this.NB, this.mk});
            }
         }

         var10000 = this;
      }

      label51:
      if (!var2) {
         if (var10000.P != null) {
            var10000 = this;
            if (var2) {
               break label51;
            }

            if (this.nL == null) {
               var10000 = this;
               if (var2) {
                  break label51;
               }

               if (this.px) {
                  String var3;
                  label43: {
                     c var10001 = this;
                     if (!var2) {
                        if (this.ps) {
                           var3 = null;
                           break label43;
                        }

                        var10001 = this;
                     }

                     var3 = var10001.l();
                  }

                  label37: {
                     this.d = var3;
                     c var4 = this;
                     if (!var2) {
                        if (this.ps) {
                           var5 = -1;
                           break label37;
                        }

                        var4 = this;
                     }

                     var5 = var4.So;
                  }

                  this.NU = var5;
               }
            }
         }

         var1.run();
         rj.A(this.l);
         this.n4.A();
         var10000 = this;
      }

      var10000.F();
   }

   private void F() {
      this.P = null;
      this.Nf = this.pQ = null;
      this.So = 0;
      this.b = this.m = false;
      this.S7 = ((c.l)null).u;
      this.pZ.clear();
      this.nj.clear();
      this.N7 = -1000000000;
      this.i = 0;
      this.N6.clear();
      this.U.clear();
      this.NP.clear();
      this.n1.clear();
      this.pY.clear();
      this.v.clear();
      this.mN.clear();
      this.Ne.clear();
      this.n_.clear();
      this.pI.U();
      this.pE = false;
      this.Nk = Long.MIN_VALUE;
      this.NB = 0;
      this.F = this.Nv = null;
      this.nS = null;
      this.V.clear();
      this.No = false;
      this.j();
      this.pc = null;
      this.pL = List.of();
      this.nu = null;
      this.ml = 0;
      this.NF = null;
      this.Nm = this.m3 = this.T = null;
      this.pS = 0;
      this.nr.clear();
      this.nm = -1;
      this.NZ = false;
      this.n9 = Vec3.ZERO;
      this.mE = this.Nw = this.N3 = false;
      this.pz = Integer.MIN_VALUE;
      this.NL = -1;
      this.N9.clear();
      this.q = this.na = null;
      this.mH = 0;
      this.pw = false;
      this.nn.q();
      this.pK = false;
      this.pv = this.pt = 0;
      this.nx.clear();
      this.m6 = null;
      this.m0 = 0;
      this.N1 = 0;
      this.NK = null;
      this.t = null;
      this.ND.clear();
      this.p5 = 0;
      this.mS.clear();
      this.s = false;
      this.mn.clear();
      this.n8 = -1;
      this.e = 0;
      this.mP = this.NH = -1;
      this.I = -1000000000;
      this.nw = System.currentTimeMillis();
      this.mY.j();
      this.m4 = this.NY = 0L;
      this.md = false;
      this.nR = 0;
      this.NG = this.pR = -1000000000;
      this.pB = -1;
      this.ps = this.px = false;
      this.Nq.clear();
      this.h = -1;
      this.ne = false;
      this.n7 = null;
      this.mv = 0;
      this.nT = 0;
      this.mc.clear();
      this.nL = null;
      this.Ny = "";
      this.pr.X();
      this.nc = -1000000000;
      this.nk = 0;
      this.mt.clear();
      this.mZ = this.p0 = this.M = this.G = List.of();
      this.m5 = null;
      this.f.clear();
      this.pM.clear();
      this.nX = -1;
      this.c = this.pk = this.Nn = 0;
      this.NM = this.p_ = -1;
      this.W = this.n2 = this.nQ = -1000000000;
      this.x = this.mh = this.L = this.m2 = false;
      this.pP.clear();
      this.j = -1;
      this.o = this.pV = null;
      this.n3 = null;
      this.nd.clear();
      this.py = -1000000000;
      this.n0 = 0;
      this.g = null;
      this.p = this.nE = 0;
      this.no.k();
      this.pG = null;
      this.pn = List.of();
      this.NO = 4.0;
      this.nq = true;
      this.pO = this.ng = null;
      this.S3 = this.S0 = this.mf = this.ms = 0;
      this.mD = -1000000000;
      this.NV.clear();
      this.pD = 88.0F;
   }

   private void j() {
      this.H = List.of();
      this.nv = 0;
      this.pq = 0;
      this.mB = 0;
   }

   public void tick() {
      long var1 = System.nanoTime();

      try {
         this.W();
         this.M();
      } finally {
         this.J(System.nanoTime() - var1);
      }
   }

   private void M() {
      c var9 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      long var2 = System.currentTimeMillis();
      boolean var1 = var10000;
      c var7 = this;
      if (!var1) {
         if (this.P == null) {
            this.NY = 0L;
            return;
         }

         var7 = this;
      }

      label62:
      if (!var1) {
         if (var7.NY > 0L) {
            var7 = this;
            if (var1) {
               break label62;
            }

            if (!this.md) {
               this.m4 = this.m4 + Math.clamp(var2 - this.NY, 0L, 250L);
            }
         }

         this.NY = var2;
         var7 = this;
      }

      int var4 = var7.M$I();
      if (!var1) {
         if (this.I == this.NG && var4 == this.pB) {
            return;
         }

         this.NG = this.I;
         this.pB = var4;
         this.mY.a(this.m4, var4);
      }

      label67: {
         Minecraft var8 = this.nl;
         if (!var1) {
            if (this.nl.player == null) {
               return;
            }

            var9 = this;
            if (var1) {
               break label67;
            }

            var8 = this.nl;
         }

         if (var8.player.tickCount - this.pR < 1200) {
            return;
         }

         var9 = this;
      }

      long var5 = var9.mY.m(this.m4);
      if (!var1) {
         if (var5 <= 0L) {
            return;
         }

         this.pR = this.nl.player.tickCount;
         gw.C(this.G(), a(-786, -27139), new Object[]{var4, String.format(Locale.ROOT, a(-986, -27032), this.mY.Q()), O(var5), O(this.m4), O(var2 - this.nw)});
      }
   }

   private int M$I() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.NH < 0) {
            return -1;
         }

         var10000 = this;
      }

      c var10001 = this;
      if (!var1) {
         if (this.nL != null) {
            return var10000.NH + 0;
         }

         var10001 = this;
      }

      return var10000.NH + var10001.nR;
   }

   private String I() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.pK) {
            return "";
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.M() <= 0) {
            return "";
         }

         var10000 = this;
      }

      long var2 = var10000.mY.m(this.m4);
      long var4 = var2;
      if (!var1) {
         if (var2 <= 0L) {
            return "";
         }

         var4 = var2;
      }

      return com.larpclient.loader.features.q0.n.f(var4) + " left";
   }

   private void J(long var1) {
      c var5 = null;
      c var6 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      if (this.nl.player != null) {
         long var7;
         int var10000 = (var7 = var1 - 5000000L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
         if (!var3) {
            label38: {
               if (var10000 > 0) {
                  var5 = this;
                  if (var3) {
                     break label38;
                  }

                  this.np++;
                  if (var1 > this.pd) {
                     this.pd = var1;
                     this.N8 = this.w();
                  }
               }

               var5 = this;
            }

            var10000 = var5.nl.player.tickCount;
         }

         int var10001;
         label44: {
            int var4 = var10000;
            if (!var3) {
               if (var4 - this.NC < 200) {
                  return;
               }

               var6 = this;
               var10001 = var4;
               if (var3) {
                  break label44;
               }

               this.NC = var4;
               this.b$V();
            }

            if (this.np == 0) {
               return;
            }

            gw.C(this.G(), a(-912, -32609), new Object[]{this.np, String.format(Locale.ROOT, a(-909, 17892), this.pd / 1000000.0), this.N8});
            var6 = this;
            var10001 = 0;
         }

         var6.np = var10001;
         this.pd = 0L;
      }
   }

   private void W() {
      c var10 = null;
      c var11 = null;
      c var12 = null;
      c var9 = null;
      this.n9 = Vec3.ZERO;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      this.mE = this.Nw = this.N3 = this.L = false;
      boolean var1 = (var10000 != 0);
      this.pU = 0;
      c var6 = this;
      if (!var1) {
         this.md = false;
         if (this.P == null) {
            return;
         }

         var6 = this;
      }

      if (!var1) {
         label194:
         if (var6.nl.level == this.Nf) {
            c var7 = this;
            if (!var1) {
               if (this.nl.player != this.pQ) {
                  break label194;
               }

               var7 = this;
            }

            label203: {
               var7.pz = this.nl.player.tickCount;
               String var2 = com.larpclient.loader.features.q0.u.g();
               Object var8 = var2;
               if (!var1) {
                  if (var2 != null) {
                     qt.P(this.l);
                     rj.A(this.l);
                     this.n4.W();
                     this.mE = true;
                     this.Z(var2 + ": swimming up");
                     return;
                  }

                  var9 = this;
                  if (var1) {
                     break label203;
                  }

                  var8 = this.Ng.getValue();
               }

               if ((Boolean)var8) {
                  var9 = this;
                  if (var1) {
                     break label203;
                  }

                  if (this.n4.G(((Double)this.pX.getValue()).intValue())) {
                     qt.P(this.l);
                     rj.A(this.l);
                     this.Z(a(-951, -7767));
                     return;
                  }
               }

               var9 = this;
            }

            if (!var1) {
               if (var9.q != null) {
                  this.k$V();
                  return;
               }

               var9 = this;
            }

            label205: {
               String var3 = var9.R();
               if (!var1) {
                  if (var3 != null) {
                     c var14 = this;
                     if (!var1) {
                        this.md = true;
                        this.v$V();
                        this.Z(var3);
                        if (var3.equals(this.mz)) {
                           return;
                        }

                        this.mz = var3;
                        var14 = this;
                     }

                     gw.C(var14.G(), a(-1023, -8594), new Object[]{var3});
                     return;
                  }

                  var10 = this;
                  if (var1) {
                     break label205;
                  }

                  this.mz = null;
               }

               if (this.E()) {
                  this.md = true;
                  this.v$V();
                  this.nn.q();
                  this.Z(a(-917, 1467));
                  return;
               }

               var10 = this;
            }

            label207: {
               if (!var1) {
                  if (((c)var10).nl.gui.screen() instanceof AbstractContainerScreen) {
                     this.md = true;
                     this.v$V();
                     this.Z(a(-908, -26661));
                     return;
                  }

                  var11 = this;
                  if (var1) {
                     break label207;
                  }

                  var10 = this.Nu.getValue();
               }

               if ((Boolean)var10) {
                  var11 = this;
                  if (var1) {
                     break label207;
                  }

                  if (this.P()) {
                     return;
                  }
               }

               var11 = this;
            }

            if (!var1) {
               if (!var11.M$Z()) {
                  this.md = true;
                  qt.P(this.l);
                  this.n9 = Vec3.ZERO;
                  this.Z(a(-925, -22019));
                  return;
               }

               var11 = this;
            }

            if (!var1) {
               if (var11.Y()) {
                  return;
               }

               var11 = this;
            }

            if (!var1) {
               if (var11.nL != null) {
                  this.N();
                  return;
               }

               var11 = this;
            }

            label209: {
               if (!var1) {
                  if (!var11.nl.player.onGround()) {
                     qt.P(this.l);
                     this.Z(a(-779, -14892));
                     return;
                  }

                  var12 = this;
                  if (var1) {
                     break label209;
                  }

                  this.I();
                  this.q$V();
                  this.K();
                  var11 = this;
               }

               if (var11.mP >= 0) {
                  var12 = this;
                  if (var1) {
                     break label209;
                  }

                  if (this.nl.player.tickCount - this.I >= 100) {
                     this.I = this.nl.player.tickCount;
                     this.NH = (this.Y() ? 1 : 0);
                  }
               }

               var12 = this;
            }

            if (!var1) {
               if (var12.pK) {
                  this.a$V();
                  return;
               }

               var12 = this;
            }

            com.larpclient.loader.features.q0.q.a var4 = var12.P.Z(this.So);
            int var5 = (this.y() ? 1 : 0);
            var10000 = var5;
            if (!var1) {
               if (var5 >= var4.bottom()) {
                  this.J(var4);
               }

               var10000 = var5;
            }

            com.larpclient.loader.features.q0.q.a var10001 = var4;
            if (!var1) {
               if (var10000 > var4.bottom()) {
                  this.S7 = ((c.l)null).w;
                  this.i(var4);
                  if (!var1) {
                     return;
                  }
               }

               var10000 = var5;
               var10001 = var4;
            }

            if (var10000 < var10001.bottom()) {
               this.S7 = ((c.l)null).x;
               this.V(var4);
               if (!var1) {
                  return;
               }
            }

            this.S7 = ((c.l)null).u;
            this.U(var4);
            return;
         }

         var6 = this;
      }

      var6.q(a(-773, 29732));
   }

   private void v$V() {
      qt.P(this.l);
      rj.A(this.l);
      this.n9 = Vec3.ZERO;
   }

   private boolean E() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (!this.nl.isWindowActive()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.nl.gui.screen() != null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = com.larpclient.pk.M(var10000.nl.options.keyUp);
      if (var1) {
         return var2;
      }

      if (var2) {
         return true;
      }

      boolean var3 = com.larpclient.pk.M(this.nl.options.keyDown);
      if (var1) {
         return var3;
      }

      if (var3) {
         return true;
      }

      boolean var4 = com.larpclient.pk.M(this.nl.options.keyLeft);
      if (var1) {
         return var4;
      }

      if (var4) {
         return true;
      }

      boolean var5 = com.larpclient.pk.M(this.nl.options.keyRight);
      if (var1) {
         return var5;
      }

      if (var5) {
         return true;
      }

      boolean var6 = com.larpclient.pk.M(this.nl.options.keyJump);
      if (var1) {
         return var6;
      }

      if (var6) {
         return true;
      }

      boolean var7 = com.larpclient.pk.M(this.nl.options.keyShift);
      return var1 ? var7 : var7;
   }

   private boolean P() {
      c var11 = null;
      int var2 = ((Double)this.m8.getValue()).intValue();
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int[] var3 = new int[]{this.NL, this.T$I()};
      boolean var1 = (var10000 != 0);
      int var4 = var3.length;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            var10000 = var3[var5];
            if (var1) {
               break;
            }

            int var6 = var10000;
            if (!var1) {
               label55:
               if (var6 >= 0) {
                  c var10 = this;
                  if (!var1) {
                     if (this.z(var6)) {
                        break label55;
                     }

                     var10 = this;
                  }

                  ItemStack var7;
                  label48: {
                     var7 = var10.nl.player.getInventory().getItem(var6);
                     if (!var1) {
                        if (com.larpclient.loader.features.q0.u.L$I(var7) > var2) {
                           var11 = this;
                           if (var1) {
                              break label48;
                           }

                           if (!this.n4.C()) {
                              break label55;
                           }
                        }

                        qt.P(this.l);
                     }

                     var11 = this;
                  }

                  com.larpclient.loader.features.q0.u.v var8 = var11.n4.V(var6, var2);
                  com.larpclient.loader.features.q0.u.v var12 = var8;
                  if (!var1) {
                     if (var8 == com.larpclient.loader.features.q0.u.v.B) {
                        this.Z(a(-1015, -6636));
                        return true;
                     }

                     var12 = var8;
                  }

                  if (var12 == com.larpclient.loader.features.q0.u.v.a) {
                     this.q(
                        "your "
                           + var7.getHoverName().getString()
                           + " has "
                           + com.larpclient.loader.features.q0.u.L(var7)
                           + " uses left and cannot be mended (it needs Mending and XP bottles in the hotbar)"
                     );
                     return true;
                  }
               }

               var5++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return (var10000 != 0);
   }

   private void U(com.larpclient.loader.features.q0.q.a var1) {
      net.minecraft.core.BlockPos var13 = null;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         this.no.t();
         if (!this.m) {
            this.m = true;
            BlockPos var3 = this.p$BlockPos();
            var10000 = this;
            if (!var2) {
               if (this.P.u().containsColumn(var3.getX(), var3.getZ())) {
                  this.n_.add(this.M(var3.getX(), var3.getZ()));
               }

               var10000 = this;
            }

            gw.C(var10000.G(), a(-788, 28278), new Object[]{this.So + 1, this.P.M(), var1.bottom(), var1.top()});
         }

         var10000 = this;
      }

      label158: {
         Object var10 = var10000.nl;
         if (!var2) {
            if (var10000.nl.player.tickCount - this.N7 >= 40) {
               this.Y(var1);
            }

            var10000 = this;
            if (var2) {
               break label158;
            }

            var10 = this.NX.getValue();
         }

         if ((Boolean)var10) {
            var10000 = this;
            if (var2) {
               break label158;
            }

            if (this.H(var1)) {
               return;
            }
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.L(var1)) {
            return;
         }

         var10000 = this;
      }

      label141: {
         label160: {
            BlockPos var8 = var10000.u$BlockPos(var1);
            if (!var2) {
               if (var8 != null) {
                  var10000 = this;
                  if (!var2) {
                     this.j();
                     if (this.No) {
                        this.D(var8, true);
                        if (!var2) {
                           return;
                        }
                     }

                     var10000 = this;
                  }

                  var10000.O(var8, null);
                  return;
               }

               var10000 = this;
               if (var2) {
                  break label160;
               }

               qt.P(this.l);
            }

            if (this.x) {
               var13 = this.C(var1);
               break label141;
            }

            var10000 = this;
         }

         var13 = var10000.r(var1);
      }

      BlockPos var4 = var13;
      if (!var2) {
         if (var4 == null) {
            int var14 = this.nl.player.tickCount;
            if (!var2) {
               if (this.nl.player.tickCount - this.N7 > 2) {
                  this.Y(var1);
                  return;
               }

               var14 = 0;
            }

            int var5 = var14;
            int var15 = this.NB;
            if (!var2) {
               if (this.NB != this.h) {
                  for (BlockPos var7 : this.pZ) {
                     if (var2) {
                        return;
                     }

                     label166: {
                        var10000 = this;
                        if (!var2) {
                           if (!this.N6.containsKey(var7)) {
                              break label166;
                           }

                           var10000 = this;
                        }

                        label167: {
                           boolean var17 = var10000.Ne.contains(var7);
                           if (!var2) {
                              if (var17) {
                                 break label166;
                              }

                              if (var2) {
                                 break label167;
                              }

                              var17 = qt.D(var7);
                           }

                           if (!var17) {
                              break label166;
                           }

                           this.N6.remove(var7);
                        }

                        var5 = 1;
                     }

                     if (var2) {
                        break;
                     }
                  }
               }

               var15 = var5;
            }

            if (var15 != 0) {
               this.h = this.NB;
               gw.a(this.G(), a(-823, -17155), new Object[]{this.So + 1});
               this.j();
               return;
            }

            this.G(var1);
            return;
         }

         this.X(var4, var1);
      }
   }

   private void J(com.larpclient.loader.features.q0.q.a var1) {
      String var9 = null;
      boolean var2;
      c var7;
      label43: {
         var2 = com.larpclient.loader.features.q0.a.bP;
         var7 = this;
         if (!var2) {
            if (this.nX == this.So) {
               return;
            }

            this.nX = this.So;
            this.c = this.pk = this.Nn = 0;
            this.NM = this.p_ = -1;
            this.W = this.n2 = this.nQ = -1000000000;
            this.x = this.mh = this.m2 = false;
            this.pP.clear();
            this.j = -1;
            var7 = this;
            if (var2) {
               break label43;
            }

            this.pM.clear();
            this.pi = null;
            this.pC = this.mM = -1;
            this.NR = Long.MIN_VALUE;
            this.mg.clear();
            this.nN = 0;
            this.Na = 0;
            this.mW = null;
            this.nO = -1;
            this.f.clear();
            this.G = List.of();
            this.Nx = -1;
            this.nG = -1000000000;
            this.m5 = null;
            this.nF = -1;
            this.Np = -1000000000;
            this.pj = 0;
            var7 = this;
         }

         if (var7.nL != null) {
            this.mZ = this.p0 = this.M = List.of();
            this.x = true;
            return;
         }

         var7 = this;
      }

      label33: {
         int var3 = (var7.y() ? 1 : 0);
         this.mZ = this.p0 = zf.y(this.P, this.So, var3);
         this.M = zf.M(this.P, this.So, var1.bottom(), true);
         this.m();
         long var4 = this.mZ.stream().filter(var0 -> var0.kind() == com.larpclient.loader.features.q0.zf.g.o).count();
         long var10;
         int var8 = (var10 = var4 - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
         if (!var2) {
            if (var8 > 0) {
               var9 = "a " + var4 + " block stair down from the corner";
               break label33;
            }

            var8 = var3;
         }

         var9 = var8 > var1.bottom() ? a(-926, -13788) : a(-983, 18376);
      }

      String var6 = var9;
      gw.C(this.G(), a(-795, -10692), new Object[]{this.So + 1, this.mZ.size(), this.P.g(), this.P.f(), this.P.k() ? "X" : "Z", var6});
   }

   private void m() {
      this.pM.clear();
      int var2 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;

      for (com.larpclient.loader.features.q0.zf.q var4 : this.mZ) {
         Iterator var5 = var4.cells().iterator();

         while (true) {
            if (var5.hasNext()) {
               com.larpclient.loader.features.q0.zf.n var6 = (com.larpclient.loader.features.q0.zf.n)var5.next();
               if (var1) {
                  break;
               }

               this.pM.putIfAbsent(var6.key(), var2++);
               if (!var1) {
                  continue;
               }
            }

            if (var1) {
               return;
            }
            break;
         }
      }
   }

   private boolean H() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.P == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.nL != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.x) {
            return false;
         }

         var10000 = this;
      }

      return (boolean)(var1 ? (var10000.nX != 0) : var10000.nX == this.So);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private boolean L(com.larpclient.loader.features.q0.q.a var1) {
      java.lang.String var16 = null;
      int var19 = 0;
      int var20 = 0;
      BlockPos var18 = null;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (!this.H()) {
            return false;
         }

         var10000 = this;
      }

      int var3 = var10000.nl.player.tickCount;
      int var12 = this.NB;
      if (!var2) {
         if (this.NB != this.j) {
            this.pP.clear();
            this.j = this.NB;
         }

         var12 = var3;
      }

      label288: {
         if (!var2) {
            label279: {
               if (var12 < this.n0) {
                  var10000 = this;
                  if (var2) {
                     break label279;
                  }

                  if (!this.J()) {
                     qt.P(this.l);
                     this.Z(a(-976, -16068));
                     return true;
                  }
               }

               var10000 = this;
            }

            if (var2) {
               break label288;
            }

            var12 = (var10000.p() ? 1 : 0);
         }

         if (var12 != 0) {
            return true;
         }

         var10000 = this;
      }

      label291: {
         if (!var2) {
            if (var10000.g != null) {
               if (var2) {
                  return (var3 != 0);
               }

               if (var3 < this.p) {
                  this.T$V();
                  return true;
               }

               this.g = null;
            }

            var10000 = this;
         }

         while (true) {
            if (var10000.c >= this.mZ.size()) {
               var10000 = this;
               break label291;
            }

            var10000 = this;
            if (var2 || var2) {
               break label291;
            }

            if (!this.L(this.mZ.get(this.c), var1)) {
               break;
            }

            this.L(false);
            if (var2) {
               break;
            }

            var10000 = this;
         }

         var10000 = this;
      }

      label242:
      if (!var2) {
         if (var10000.c >= this.mZ.size()) {
            var10000 = this;
            if (var2) {
               break label242;
            }

            if (!this.w(var1, false)) {
               this.x = true;
               this.pP.clear();
               int var4 = 0;
               Iterator var5 = this.pZ.iterator();

               while (true) {
                  if (var5.hasNext()) {
                     BlockPos var6 = (BlockPos)var5.next();
                     if (var2) {
                        break;
                     }

                     if (this.H(var6, var1)) {
                        var4++;
                     }

                     if (!var2) {
                        continue;
                     }
                  }

                  String var31;
                  String var10001;
                  Object[] var10002;
                  Object[] var10003;
                  byte var10004;
                  label163: {
                     var16 = this.G();
                     var10001 = a(-916, -13966);
                     var10002 = new Object[]{this.So + 1, null, null, null, null, null};
                     var10003 = var10002;
                     var10004 = 1;
                     int var10005 = this.pk;
                     if (!var2) {
                        var10002[1] = this.pk;
                        var10002[2] = this.mZ.size();
                        var10003 = var10002;
                        var10004 = 3;
                        if (this.pj <= 0) {
                           var31 = "";
                           break label163;
                        }

                        var10005 = this.pj;
                     }

                     var31 = ", moved to the nearest face " + var10005 + " times";
                  }

                  label157: {
                     var10003[var10004] = var31;
                     int var32 = var4;
                     if (!var2) {
                        if (var4 <= 0) {
                           var31 = "";
                           break label157;
                        }

                        var32 = var4;
                     }

                     var31 = ", " + var32 + " blocks left for the clean-up";
                  }

                  label151: {
                     var10002[4] = var31;
                     c var34 = this;
                     if (!var2) {
                        if (this.Na <= 0) {
                           var31 = "";
                           break label151;
                        }

                        var34 = this;
                     }

                     var31 = ", " + var34.Na + " passed over with no way to dig to them";
                  }

                  var10002[5] = var31;
                  gw.C(var16, var10001, var10002);
                  break;
               }

               return false;
            }
         }

         var10000 = this;
      }

      BlockPos var8;
      label235: {
         label234: {
            label233: {
               var8 = var10000.p$BlockPos();
               int var17 = var8.getX();
               List var27 = this.mZ;
               int var30 = this.c;
               if (!var2) {
                  if (var17 != this.mZ.get(this.c).standX()) {
                     break label233;
                  }

                  var18 = var8;
                  if (var2) {
                     break label235;
                  }

                  var17 = var8.getZ();
                  var27 = this.mZ;
                  var30 = this.c;
               }

               if (var17 == ((com.larpclient.loader.features.q0.zf.q)var27.get(var30)).standZ()) {
                  break label234;
               }
            }

            this.P(var1);
         }

         var18 = this.mZ.get(this.c);
      }

      com.larpclient.loader.features.q0.zf.q var9;
      com.larpclient.loader.features.q0.zf.q var29;
      label312: {
         label221: {
            label304: {
               var9 = (com.larpclient.loader.features.q0.zf.q)var18;
               var19 = var8.getX();
               label210:
               if (!var2) {
                  label301: {
                     if (var19 == var9.standX()) {
                        var20 = var8.getZ();
                        if (var2) {
                           break label301;
                        }

                        if (var20 == var9.standZ()) {
                           this.j();
                           var10000 = this;
                           if (var2) {
                              break label304;
                           }

                           this.L = com.larpclient.loader.features.q0.s.v(var9.standX(), var1.bottom(), var9.standZ());
                           var20 = this.n();
                           break label301;
                        }
                     }

                     var10000 = this;
                     var29 = var9;
                     if (var2) {
                        break label221;
                     }

                     var19 = (this.t(var9, var8, var1) ? 1 : 0);
                     break label210;
                  }

                  if (var20 != 0) {
                     var10000 = this;
                     var29 = var9;
                     if (var2) {
                        break label312;
                     }

                     if (this.P(var9, var1)) {
                        this.m2 = true;
                        boolean var25 = this.h(var9);
                        if (!var2) {
                           if (var25) {
                              boolean var36 = qt.D(new BlockPos(var9.standX() + var9.dx(), var1.bottom(), var9.standZ() + var9.dz()));
                              if (var2) {
                                 return var36;
                              }

                              if (var36) {
                                 this.n9 = new Vec3(var9.dx(), 0.0, var9.dz());
                              }
                           }

                           var25 = true;
                        }

                        return var25;
                     }
                  }

                  var10000 = this;
                  break label304;
               }

               if (var19 != 0) {
                  return true;
               }

               var10000 = this;
               var29 = var9;
               break label221;
            }

            var29 = var9;
            break label312;
         }

         if (!var2) {
            if (var10000.s(var29, var1)) {
               return true;
            }

            var10000 = this;
            var29 = var9;
         }

         label302: {
            BlockPos var10 = var10000.F(var29, var1, false);
            if (!var2) {
               if (var10 != null) {
                  this.j();
                  this.h(var10, null);
                  return true;
               }

               this.I(var9, var1);
               if (var2) {
                  break label302;
               }
            }

            if (this.Y(var9, var1)) {
               return true;
            }

            this.y(var9, var1);
            this.L(false);
         }

         var10000 = this;
         if (!var2) {
            if (++this.pU % 16 == 0) {
               return true;
            }

            var10000 = this;
         }

         return var10000.L(var1);
      }

      BlockPos var11 = var10000.F(var29, var1, true);
      BlockPos var26 = var11;
      if (!var2) {
         if (var11 != null) {
            this.m2 = true;
            this.h(var11, null);
            return true;
         }

         var26 = this.e(var9, var1);
      }

      BlockPos var7 = var26;
      if (!var2) {
         if (var7 != null) {
            this.m2 = true;
            this.h(var7, null);
            return true;
         }

         this.L(true);
      }

      return true;
   }

   private boolean t(com.larpclient.loader.features.q0.zf.q var1, BlockPos var2, com.larpclient.loader.features.q0.q.a var3) {
      c var18 = null;
      boolean var4;
      int var12;
      label178: {
         var4 = com.larpclient.loader.features.q0.a.bP;
         com.larpclient.loader.features.q0.zf.q var10000 = var1;
         if (!var4) {
            if (var1.kind() != com.larpclient.loader.features.q0.zf.g.I) {
               return false;
            }

            var10000 = var1;
         }

         boolean var11 = var10000.drill();
         if (var4) {
            return var11;
         }

         if (var11) {
            var11 = this.n$Z();
            if (var4) {
               return var11;
            }

            if (var11) {
               var11 = this.h(var1);
               if (var4) {
                  return var11;
               }

               if (var11) {
                  var12 = var2.getY();
                  if (var4) {
                     break label178;
                  }

                  if (var12 == var3.bottom()) {
                     var12 = (var1.standX() - var2.getX()) * var1.dx() + (var1.standZ() - var2.getZ()) * var1.dz();
                     break label178;
                  }
               }
            }
         }

         return false;
      }

      int var5;
      label130: {
         var5 = var12;
         var12 = var1.dx();
         if (!var4) {
            if (var12 != 0) {
               var12 = var2.getZ();
               if (!var4) {
                  var12 = var12 == var1.standZ() ? 1 : 0;
               }
               break label130;
            }

            var12 = var2.getX();
         }

         if (!var4) {
            var12 = var12 == var1.standX() ? 1 : 0;
         }
      }

      int var6 = var12;
      var12 = var6;
      if (!var4) {
         if (var6 != 0) {
            if (var4) {
               return (var5 != 0);
            }

            label118:
            if (var5 >= 1) {
               var12 = var5;
               if (!var4) {
                  if (var5 > 3) {
                     break label118;
                  }

                  var12 = 1;
               }

               int var7 = var12;

               while (true) {
                  label103:
                  if (var7 <= var5) {
                     BlockPos var8 = var2.offset(var1.dx() * var7, 0, var1.dz() * var7);
                     var12 = (this.a(var8) ? 1 : 0);
                     if (var4) {
                        break;
                     }

                     if (var12 != 0) {
                        var12 = (this.a(var8.above()) ? 1 : 0);
                        if (var4) {
                           break;
                        }

                        if (var12 != 0) {
                           var12 = (this.r(var8.below()) ? 1 : 0);
                           if (var4) {
                              break;
                           }

                           if (var12 != 0) {
                              var12 = var8.getX();
                              if (var4) {
                                 break;
                              }

                              if (!com.larpclient.loader.features.q0.s.v(var12, var8.getY(), var8.getZ())) {
                                 var7++;
                                 if (!var4) {
                                    continue;
                                 }
                                 break label103;
                              }
                           }
                        }
                     }

                     var12 = 0;
                     break;
                  }

                  label84: {
                     BlockPos var10;
                     label160: {
                        com.larpclient.loader.features.q0.zf.n var9 = var1.drillCentre();
                        var10 = new BlockPos(var9.x(), var9.y(), var9.z());
                        boolean var17 = qt.D(var10.below());
                        if (!var4) {
                           if (!var17) {
                              return false;
                           }

                           var18 = this;
                           if (var4) {
                              break label160;
                           }

                           var17 = this.e(var10);
                        }

                        if (var17) {
                           var18 = this;
                           if (var4) {
                              break label160;
                           }

                           if (this.P(var1, var3)) {
                              this.m2 = true;
                              if (!var4) {
                                 break label84;
                              }
                           }
                        }

                        var18 = this;
                     }

                     var18.B(var1, var10);
                  }

                  this.j();
                  this.n9 = new Vec3(var1.dx(), 0.0, var1.dz());
                  return true;
               }

               return (var12 != 0);
            }
         }

         var12 = 0;
      }

      return (var12 != 0);
   }

   private void B(com.larpclient.loader.features.q0.zf.q var1, BlockPos var2) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var3) {
         if (!q7.i(this.l)) {
            return;
         }

         this.h$V(var1);
         var10000 = this;
      }

      Vec3 var4 = var10000.nl.player.getEyePosition();
      Vec3 var5 = u(var4, var2, m(var1).getOpposite(), this.p4 + this.no.T(), this.N5 + this.no.X());
      float[] var6 = h_.J(var4, var5);
      float var7 = this.nl.player.getYRot();
      float var8 = this.nl.player.getXRot();
      double var12;
      int var11 = (var12 = Math.hypot(Mth.wrapDegrees(var6[0] - var7), var6[1] - var8) - 2.5) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      if (!var3) {
         var11 = var11 < 0 ? 1 : 0;
      }

      int var9 = var11;
      float[] var10 = this.nn.C(var7, var8, var6[0], var6[1], (var9 != 0));
      h_.S(this.l, com.larpclient.h_.d.P, var10[0], var10[1], 1.0);
   }

   private boolean h(com.larpclient.loader.features.q0.zf.q var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      float var3;
      int var10000 = (var3 = Math.abs(Mth.wrapDegrees(this.nl.player.getYRot() - m(var1).toYRot())) - 25.0F) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
      if (!var2) {
         var10000 = var10000 <= 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private void h$V(com.larpclient.loader.features.q0.zf.q var1) {
      boolean var2;
      int var5;
      long var10000;
      label22: {
         var2 = com.larpclient.loader.features.q0.a.bP;
         var10000 = var1.dx() + 2L << 40;
         com.larpclient.loader.features.q0.zf.q var10001 = var1;
         if (!var2) {
            var10000 ^= var1.dz() + 2L << 36;
            if (var1.dx() != 0) {
               var5 = var1.standZ();
               break label22;
            }

            var10001 = var1;
         }

         var5 = var10001.standX();
      }

      long var3 = var10000 ^ var5 & 4294967295L;
      if (!var2) {
         if (var3 == this.Nk) {
            return;
         }

         this.Nk = var3;
         this.p4 = (float)((this.NI.nextDouble() * 2.0 - 1.0) * 2.5);
         this.N5 = -2.0F + (float)this.NI.nextDouble() * 8.0F;
      }
   }

   public static Vec3 u(Vec3 var0, BlockPos var1, Direction var2, float var3, float var4) {
      boolean var5;
      int var6;
      double var16;
      label55: {
         var5 = com.larpclient.loader.features.q0.a.bP;
         var6 = var2.getAxis() == Axis.X ? 1 : 0;
         int var10000 = var6;
         if (!var5) {
            if (var6 != 0) {
               var16 = var1.getX() + (var2 == Direction.EAST ? 1 : 0);
               break label55;
            }

            var10000 = var1.getZ();
         }

         var16 = var10000 + (var2 == Direction.SOUTH ? 1 : 0);
      }

      double var7 = var16;
      double var9 = Math.abs(var7 - (var6 != 0 ? var0.x : var0.z));
      int var17 = var6;
      if (!var5) {
         var17 = var6 != 0 ? var1.getZ() : var1.getX();
      }

      int var11 = var17;
      double var12 = Mth.clamp((var6 != 0 ? var0.z : var0.x) + Math.tan(Math.toRadians(var3)) * var9, var11 + 0.12, var11 + 1 - 0.12);
      double var14 = Mth.clamp(var0.y - Math.tan(Math.toRadians(var4)) * var9, var1.getY() + 0.12, var1.getY() + 1 - 0.12);
      return var6 != 0 ? new Vec3(var7, var14, var12) : new Vec3(var12, var14, var7);
   }

   private boolean L(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      boolean var10000 = this.f.contains(var1);
      if (!var3) {
         if (!var10000) {
            var10000 = this.K(var1, var2);
            if (var3) {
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

   private void P(com.larpclient.loader.features.q0.q.a var1) {
      c var11 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      com.larpclient.loader.features.q0.zf.q var3 = this.mZ.get(this.c);
      boolean var2 = (var10000 != 0);
      BlockPos var4 = this.p$BlockPos();
      int var5 = this.nl.player.tickCount;
      var10000 = this.c;
      if (!var2) {
         var10000 = this.c == this.nF && this.mZ == this.m5 ? 0 : 1;
      }

      label66: {
         int var6;
         label67: {
            label54: {
               var6 = var10000;
               byte var7 = (byte)(this.T(var1.bottom()).contains(com.larpclient.loader.features.q0.l.Y(var3.standX(), var3.standZ())) ? 1 : 0);
               if (!var2) {
                  if (var6 == 0) {
                     var10000 = var7;
                     if (!var2) {
                        if (var7 != 0) {
                           return;
                        }

                        var10000 = var5;
                        if (var2) {
                           break label54;
                        }

                        var10000 = var5 - this.Np;
                     }

                     if (var10000 < 40) {
                        return;
                     }
                  }

                  var11 = this;
                  if (var2) {
                     break label67;
                  }

                  this.Np = var5;
               }

               var10000 = var7;
            }

            if (var10000 != 0 && Math.abs(var3.standX() - var4.getX()) + Math.abs(var3.standZ() - var4.getZ()) <= 6) {
               break label66;
            }

            var11 = this;
         }

         int var10002 = var6;
         if (!var2) {
            var10002 = var6 == 0 ? 1 : 0;
         }

         var11.w(var1, (var10002 != 0));
      }

      this.nF = this.c;
      this.m5 = this.mZ;
   }

   private List<com.larpclient.loader.features.q0.zf.q> q(com.larpclient.loader.features.q0.q.a var1) {
      label83: {
         boolean var2 = com.larpclient.loader.features.q0.a.bP;
         int var3 = this.nl.player.tickCount;
         if (!var2) {
            if (this.Nx == this.NB) {
               if (var2) {
                  return this.G;
               }

               if (var3 - this.nG < 40) {
                  break label83;
               }
            }

            this.Nx = this.NB;
            this.nG = var3;
         }

         ArrayList var4 = new ArrayList();

         for (com.larpclient.loader.features.q0.zf.q var6 : this.p0) {
            if (var2) {
               break;
            }

            if (!var2 && !this.L(var6, var1)) {
               var4.add(var6);
            }

            if (var2) {
               break;
            }
         }

         label64: {
            for (com.larpclient.loader.features.q0.zf.q var7 : this.M) {
               if (var2) {
                  break label64;
               }

               if (!var2 && !this.L(var7, var1)) {
                  var4.add(var7);
               }

               if (var2) {
                  break;
               }
            }

            this.G = var4;
         }

         if (!var2) {
            return this.G;
         }
      }

      this.G.removeIf(this.f::contains);
      return this.G;
   }

   private boolean w(com.larpclient.loader.features.q0.q.a var1, boolean var2) {
      c var10 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      BlockPos var4 = this.p$BlockPos();
      Set var5 = this.T(var1.bottom());
      boolean var3 = (var10000 != 0);
      com.larpclient.loader.features.q0.zf.q var6 = zf.P(this.q(var1), var5, var4.getX(), var4.getZ());
      if (var6 == null) {
         return false;
      }

      byte var7;
      label79: {
         var7 = (byte)(var5.contains(com.larpclient.loader.features.q0.l.Y(var6.standX(), var6.standZ())) ? 1 : 0);
         var10000 = (var2 ? 1 : 0);
         label74:
         if (!var3) {
            if (var2 != false) {
               var10000 = var7;
               if (var3) {
                  break label74;
               }

               if (var7 == 0) {
                  return false;
               }
            }

            var10 = this;
            if (var3) {
               break label79;
            }

            var10000 = this.c;
         }

         if (var10000 < this.mZ.size()) {
            var10 = this;
            if (var3) {
               break label79;
            }

            if (this.mZ.get(this.c).equals(var6)) {
               return true;
            }
         }

         var10 = this;
      }

      int var8 = var10.mZ.indexOf(var6);
      if (!var3) {
         if (var8 < 0) {
            List var12;
            label55: {
               c var10001 = this;
               if (!var3) {
                  if (this.mZ == this.M) {
                     var12 = this.p0;
                     break label55;
                  }

                  var10001 = this;
               }

               var12 = var10001.M;
            }

            this.mZ = var12;
            var8 = this.mZ.indexOf(var6);
            this.m();
         }

         this.c = var8;
         this.NM = -1;
         this.pC = -1;
         this.pP.clear();
      }

      var10000 = this.pj++;
      if (!var3) {
         if (var10000 < 6) {
            gw.C(
               this.G(),
               a(-780, 1970),
               new Object[]{
                  this.So + 1,
                  this.c + 1,
                  this.mZ.size(),
                  var6.kind(),
                  var6.standX(),
                  var6.standZ(),
                  var7 != 0 ? a(-946, 29527) : a(-1008, 13028),
                  this.mZ == this.M ? a(-1004, 29953) : a(-885, -7700)
               }
            );
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private com.larpclient.loader.features.q0.zf.q C(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      boolean var16 = false;
      boolean var3;
      c var14;
      label112: {
         var3 = com.larpclient.loader.features.q0.a.bP;
         int var10000 = this.pC;
         c var10001 = this;
         if (!var3) {
            if (this.pC != this.c) {
               this.mg.clear();
            }

            var14 = this;
            if (var3) {
               break label112;
            }

            var10000 = this.pC;
            var10001 = this;
         }

         if (var10000 == var10001.c) {
            var14 = this;
            if (var3) {
               break label112;
            }

            if (this.mM == this.NB) {
               return this.pi;
            }
         }

         this.pC = this.c;
         this.mM = this.NB;
         var14 = this;
      }

      var14.pi = null;
      int var4 = var2.bottom();
      Iterator var5 = zf.P(this.T(var4), var1.standX(), var1.standZ(), 32).iterator();

      while (true) {
         if (var5.hasNext()) {
            com.larpclient.loader.features.q0.zf.b var6 = (com.larpclient.loader.features.q0.zf.b)var5.next();
            int var7 = var6.x() + var6.dx();
            int var8 = var6.z() + var6.dz();
            var14 = this;
            if (var3) {
               break;
            }

            if (!var3) {
               if (this.mg.contains(com.larpclient.loader.features.q0.l.Y(var7, var8))) {
                  continue;
               }

               var14 = this;
            }

            if (!var14.r(new BlockPos(var7, var4 - 1, var8))) {
               continue;
            }

            BlockPos var9;
            BlockPos var10;
            boolean var11;
            boolean var12;
            var9 = new BlockPos(var7, var4 + 1, var8);
            var10 = new BlockPos(var7, var4, var8);
            var11 = this.a(var9);
            var12 = this.a(var10);
            var16 = var11;
            label87:
            if (!var3) {
               if (var11) {
                  var16 = var12;
                  if (var3) {
                     break label87;
                  }

                  if (var12) {
                     continue;
                  }
               }

               var16 = var11;
            }

            label79:
            if (!var3) {
               if (!var16) {
                  var16 = this.H(var9, var2);
                  if (var3) {
                     break label79;
                  }

                  if (!var16) {
                     continue;
                  }
               }

               var16 = var12;
            }

            label72: {
               if (!var3) {
                  if (var16) {
                     break label72;
                  }

                  var16 = this.H(var10, var2);
               }

               if (!var16) {
                  continue;
               }
            }

            ArrayList var13 = new ArrayList(2);
            boolean var17 = var11;
            if (!var3) {
               if (!var11) {
                  var13.add(new com.larpclient.loader.features.q0.zf.n(var7, var4 + 1, var8));
               }

               var17 = var12;
            }

            if (!var3 && !var17) {
               var13.add(new com.larpclient.loader.features.q0.zf.n(var7, var4, var8));
            }

            this.pi = new com.larpclient.loader.features.q0.zf.q(
               com.larpclient.loader.features.q0.zf.g.U, var6.x(), var4, var6.z(), var6.dx(), var6.dz(), var13, false
            );
         }

         var14 = this;
         break;
      }

      return var14.pi;
   }

   private boolean Y(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      c var17 = null;
      c var18 = null;
      c var19 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      com.larpclient.loader.features.q0.zf.q var4 = this.C(var1, var2);
      boolean var3 = (var10000 != 0);
      if (var4 == null) {
         return false;
      }

      long var7;
      com.larpclient.loader.features.q0.zf.q var10001;
      label123: {
         BlockPos var5 = this.p$BlockPos();
         com.larpclient.loader.features.q0.zf.n var6 = (com.larpclient.loader.features.q0.zf.n)var4.cells().getFirst();
         var7 = com.larpclient.loader.features.q0.l.Y(var6.x(), var6.z());
         var10000 = var5.getX();
         if (!var3) {
            label93:
            if (var10000 == var4.standX()) {
               label111: {
                  var10000 = var5.getZ();
                  if (!var3) {
                     if (var10000 != var4.standZ()) {
                        break label93;
                     }

                     var17 = this;
                     if (var3) {
                        break label111;
                     }

                     this.j();
                     var10000 = this.n();
                  }

                  if (var10000 != 0) {
                     var17 = this;
                     var10001 = var4;
                     if (var3) {
                        break label123;
                     }

                     if (this.u(var4, var2)) {
                        this.m2 = true;
                        return true;
                     }
                  }

                  var17 = this;
               }

               var10001 = var4;
               break label123;
            }

            var10000 = var4.standX();
         }

         label79: {
            label113: {
               long var14 = com.larpclient.loader.features.q0.l.Y(var10000, var4.standZ());
               var18 = this;
               label77:
               if (!var3) {
                  label75:
                  if (this.NR == var14) {
                     var19 = this;
                     if (!var3) {
                        if (this.H.isEmpty()) {
                           var18 = this;
                           if (var3) {
                              break label77;
                           }

                           if (this.nv == 0) {
                              break label75;
                           }
                        }

                        var19 = this;
                     }

                     if (var3) {
                        break label79;
                     }

                     if (var19.nl.player.tickCount - this.nA <= 40) {
                        break label113;
                     }
                  }

                  this.NR = var14;
                  this.nA = this.nl.player.tickCount;
                  var18 = this;
               }

               var18.NM = -1;
               int var11 = var4.standX();
               int var12 = var4.standZ();
               List var13 = this.V(var2.bottom(), (var2x, var3x) -> {
                  boolean var4x = com.larpclient.loader.features.q0.a.bP;
                  int var10000x = var2x;
                  if (!var4x) {
                     if (var2x != var11) {
                        return false;
                     }

                     var10000x = var3x;
                  }

                  return (boolean)(var4x ? (var10000x != 0) : var10000x == var12);
               });
               List var20 = var13;
               if (!var3) {
                  if (var13 == null) {
                     this.j();
                     this.mg.add(var7);
                     this.mM = -1;
                     return true;
                  }

                  var20 = var13;
               }

               boolean var21 = var20.isEmpty();
               if (var3) {
                  return var21;
               }

               if (var21) {
                  return true;
               }

               this.H = var13;
               this.nv = 0;
               this.pS = 0;
               this.F(var2, var4);
            }

            qt.P(this.l);
            this.Nv = new BlockPos(var6.x(), var6.y(), var6.z());
            var19 = this;
         }

         var19.n(var2);
         return true;
      }

      BlockPos var9 = var17.F(var10001, var2, true);
      if (!var3) {
         if (var9 == null) {
            this.pP.clear();
            this.mg.add(var7);
            this.mM = -1;
            return true;
         }

         this.m2 = true;
         this.h(var9, a(-869, -29292));
      }

      return true;
   }

   private boolean u(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      c var10 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      com.larpclient.loader.features.q0.zf.n var4 = var1.drillCentre();
      BlockPos var5 = new BlockPos(var4.x(), var4.y(), var4.z());
      boolean var3 = (var10000 != 0);
      var10000 = (this.pP.contains(var5) ? 1 : 0);
      if (!var3) {
         if ((var10000 == 0)) {
            var10000 = (this.H(var5, var2) ? 1 : 0);
            if (var3) {
               return var10000;
            }

            if (var10000 != 0) {
               Direction var6;
               int var7;
               label48: {
                  var6 = m(var1).getOpposite();
                  var7 = this.O(var5, var6, var2.bottom());
                  var10000 = var7;
                  if (!var3) {
                     if (var7 < 2) {
                        return false;
                     }

                     var10 = this;
                     if (var3) {
                        break label48;
                     }

                     var10000 = (this.h(var5, var7) ? 1 : 0);
                  }

                  if (var10000 == 0) {
                     return false;
                  }

                  var10 = this;
               }

               boolean var11 = var10.N(var5, var6, "Drilling a way to the next stand (" + var7 + " blocks)");
               if (var3) {
                  return var11;
               }

               if (var11) {
                  return true;
               }

               return false;
            }
         }

         var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
      }

      return var10000;
   }

   private String g(BlockPos var1) {
      return BuiltInRegistries.BLOCK.getKey(this.nl.level.getBlockState(var1).getBlock()).getPath();
   }

   private String V(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      BlockPos var4 = new BlockPos(var1.standX(), var2.bottom(), var1.standZ());
      boolean var3 = var10000;
      Locale var5 = Locale.ROOT;
      String var10001 = a(-939, 13069);
      Object[] var10002 = new Object[]{this.c + 1, this.mZ.size(), var1.kind(), var1.standX(), var1.standZ(), null, null, null, null, null, null, null};
      Object[] var10003 = var10002;
      byte var10004 = 5;
      String var10005 = this.p$BlockPos().toShortString();
      if (!var3) {
         var10002[5] = var10005;
         var10002[6] = this.T(var2.bottom()).size();
         var10002[7] = this.g(var4);
         var10003 = var10002;
         var10004 = 8;
         var10005 = this.N(var4) ? a(-984, 18588) : "";
      }

      var10003[var10004] = var10005;
      var10003 = var10002;
      var10004 = 9;
      var10005 = this.g(var4.above());
      if (!var3) {
         var10002[9] = var10005;
         var10003 = var10002;
         var10004 = 10;
         var10005 = this.N(var4.above()) ? a(-964, 5659) : "";
      }

      var10003[var10004] = var10005;
      var10002[11] = this.g(var4.below());
      return String.format(var5, var10001, var10002);
   }

   private void I(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      c var4;
      label24: {
         boolean var3 = com.larpclient.loader.features.q0.a.bP;
         int var10000 = this.pC;
         if (!var3) {
            if (this.pC == this.c) {
               return;
            }

            var4 = this;
            if (var3) {
               break label24;
            }

            var10000 = this.nN;
         }

         if (var10000 >= 3) {
            return;
         }

         this.nN++;
         var4 = this;
      }

      gw.C(var4.G(), a(-769, 22970), new Object[]{this.So + 1, this.V(var1, var2)});
   }

   private void y(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var3) {
         if (this.Na++ >= 3) {
            return;
         }

         var10000 = this;
      }

      gw.C(var10000.G(), a(-887, 22351), new Object[]{this.So + 1, this.V(var1, var2)});
   }

   private BlockPos C(com.larpclient.loader.features.q0.q.a var1) {
      BlockPos var14 = null;
      boolean var2;
      c var10000;
      var2 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label89:
      if (!var2) {
         if (this.mW != null) {
            var10000 = this;
            if (var2) {
               break label89;
            }

            if (this.nO == this.NB) {
               var10000 = this;
               if (var2) {
                  break label89;
               }

               if (this.H(this.mW, var1)) {
                  return this.mW;
               }
            }
         }

         this.nO = this.NB;
         this.mW = null;
         var10000 = this;
      }

      double var3 = var10000.nl.player.getX();
      double var5 = this.nl.player.getZ();
      ArrayList var7 = new ArrayList();
      Iterator var8 = this.pZ.iterator();

      while (true) {
         if (var8.hasNext()) {
            BlockPos var9 = (BlockPos)var8.next();
            if (var2) {
               break;
            }

            label93: {
               var10000 = this;
               BlockPos var10001 = var9;
               if (!var2) {
                  if (!this.H(var9, var1)) {
                     break label93;
                  }

                  var10000 = this;
                  var10001 = var9;
               }

               if (!var2 && var10000.t(var10001)) {
                  var7.add(var9);
               }
            }

            if (!var2) {
               continue;
            }
         }

         var7.sort(Comparator.comparingDouble(var4 -> Math.pow(var4.getX() + 0.5 - var3, 2.0) + Math.pow(var4.getZ() + 0.5 - var5, 2.0)));
         break;
      }

      int var11 = 0;
      Iterator var12 = var7.iterator();

      while (true) {
         label57:
         if (var12.hasNext()) {
            var14 = (BlockPos)var12.next();
            if (var2) {
               break;
            }

            label54: {
               BlockPos var10;
               label95: {
                  var10 = var14;
                  int var15 = var11;
                  if (!var2) {
                     var11++;
                     if (var15 >= 32) {
                        break label57;
                     }

                     var10000 = this;
                     if (var2) {
                        break label95;
                     }

                     var15 = (this.v(var10, var1) ? 1 : 0);
                  }

                  if (var15 == 0) {
                     break label54;
                  }

                  var10000 = this;
               }

               var10000.mW = var10;
               if (!var2) {
                  break label57;
               }
            }

            if (!var2) {
               continue;
            }
         }

         var14 = this.mW;
         break;
      }

      return var14;
   }

   public static Direction m(com.larpclient.loader.features.q0.zf.q var0) {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      com.larpclient.loader.features.q0.zf.q var10000 = var0;
      if (!var1) {
         if (var0.dx() > 0) {
            return Direction.EAST;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.dx() < 0) {
            return Direction.WEST;
         }

         var10000 = var0;
      }

      return var10000.dz() > 0 ? Direction.SOUTH : Direction.NORTH;
   }

   private boolean P(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      boolean var3;
      com.larpclient.loader.features.q0.zf.q var10000;
      var3 = com.larpclient.loader.features.q0.a.bP;
      var10000 = var1;
      label58:
      if (!var3) {
         if (var1.kind() != com.larpclient.loader.features.q0.zf.g.I) {
            var10000 = var1;
            if (var3) {
               break label58;
            }

            if (var1.kind() != com.larpclient.loader.features.q0.zf.g.Y) {
               return false;
            }
         }

         var10000 = var1;
      }

      com.larpclient.loader.features.q0.zf.n var4 = var10000.drillCentre();
      BlockPos var5 = new BlockPos(var4.x(), var4.y(), var4.z());
      boolean var8 = this.pP.contains(var5);
      if (!var3) {
         if (!var8) {
            boolean var11 = this.H(var5, var2);
            if (var3) {
               return var11;
            }

            if (var11) {
               Direction var6 = m(var1).getOpposite();
               int var7 = this.O(var5, var6, var2.bottom());
               c var9 = this;
               if (!var3) {
                  this.h$V(var1);
                  if (var7 < 2) {
                     return false;
                  }

                  var9 = this;
               }

               BlockPos var10001 = var5;
               if (!var3) {
                  if (!var9.h(var5, var7)) {
                     return false;
                  }

                  var9 = this;
                  var10001 = var5;
               }

               boolean var10 = var9.Z(var10001, var6, "Cutting a 3x3 face at " + var5.toShortString() + " (" + var7 + " blocks)", true);
               if (var3) {
                  return var10;
               }

               if (var10) {
                  return true;
               }

               return false;
            }
         }

         var8 = false;
      }

      return var8;
   }

   private boolean n$Z() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.T$I() < 0) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.I$Z();
      return var1 ? var2 : var2;
   }

   public static List<BlockPos> d(BlockPos var0, Direction var1) {
      ArrayList var3 = new ArrayList(9);
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Axis var4 = var1.getAxis();
      int var5 = -1;
      boolean var2 = var10000;

      while (var5 <= 1) {
         int var6 = -1;

         while (true) {
            if (var6 <= 1) {
               if (var2) {
                  break;
               }

               BlockPos var7;
               label33: {
                  Axis var10001 = var4;
                  if (!var2) {
                     if (var4 == Axis.X) {
                        var7 = var0.offset(0, var5, var6);
                        break label33;
                     }

                     var10001 = var4;
                  }

                  var7 = var10001 == Axis.Y ? var0.offset(var5, 0, var6) : var0.offset(var5, var6, 0);
               }

               var3.add(var7);
               var6++;
               if (!var2) {
                  continue;
               }
            }

            var5++;
            break;
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   private int O(BlockPos var1, Direction var2, int var3) {
      int var5 = 0;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      Iterator var6 = d(var1, var2).iterator();

      while (true) {
         if (var6.hasNext()) {
            BlockPos var7 = (BlockPos)var6.next();
            int var10000 = (qt.D(var7) ? 1 : 0);
            if (var4) {
               return var10000;
            }

            if (!var4) {
               if (var10000 == 0) {
                  continue;
               }

               var10000 = (this.M(var7) ? 1 : 0);
            }

            if (var4) {
               return var10000;
            }

            if (var10000 == 0) {
               break;
            }

            var10000 = var7.getY();
            if (var4) {
               return var10000;
            }

            if (var10000 < var3) {
               break;
            }

            byte var9 = (byte)(this.W(var7) ? 1 : 0);
            if (var4) {
               return var9;
            }

            if (var9 != 0) {
               break;
            }

            var9 = (byte)(this.F(var7) ? 1 : 0);
            if (var4) {
               return var9;
            }

            if (var9 != 0) {
               break;
            }

            var5++;
            if (!var4) {
               continue;
            }
         }

         return var5;
      }

      return -1;
   }

   private boolean h(BlockPos var1, int var2) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      BlockState var4 = this.nl.level.getBlockState(var1);
      boolean var3 = (var10000 != 0);
      Inventory var5 = this.nl.player.getInventory();
      ItemStack var6 = var5.getItem(this.T$I());
      ItemStack var7 = var5.getItem(Math.max(0, this.P(var4, this.T())));
      float var9;
      var10000 = (var9 = var6.getDestroySpeed(var4) * var2 - var7.getDestroySpeed(var4)) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      if (!var3) {
         if (var10000 < 0) {
            return false;
         }

         var10000 = (var4.requiresCorrectToolForDrops() ? 1 : 0);
      }

      if (var3) {
         return (var10000 != 0);
      }

      if (var10000 == 0) {
         return true;
      }

      boolean var10 = var6.isCorrectToolForDrops(var4);
      return var3 ? var10 : var10;
   }

   private boolean N(BlockPos var1, Direction var2, String var3) {
      return this.Z(var1, var2, var3, false);
   }

   private boolean Z(BlockPos var1, Direction var2, String var3, boolean var4) {
      boolean var5 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var5) {
         if (this.nd.contains(var1)) {
            return false;
         }

         this.o = var1.immutable();
         this.n3 = var2;
         this.pE = var4;
         var10000 = this;
      }

      BlockHitResult var6 = qt.o(var10000.l, var1, this.d());
      if (!var5) {
         if (var6 != null && var6.getDirection() == var2) {
            this.No = true;
            this.V.clear();
            Iterator var7 = d(var1, var2).iterator();

            while (true) {
               if (var7.hasNext()) {
                  BlockPos var8 = (BlockPos)var7.next();
                  if (var5) {
                     break;
                  }

                  if (!var5 && qt.D(var8)) {
                     this.V.put(var8.immutable(), this.nl.level.getBlockState(var8));
                  }

                  if (!var5) {
                     continue;
                  }
               }

               this.O(var1);
               break;
            }

            this.L(var1, true, var3);
            return true;
         }

         this.o = null;
      }

      return false;
   }

   private void O(BlockPos var1, String var2) {
      c var10000;
      BlockPos var10001;
      label35: {
         boolean var3 = com.larpclient.loader.features.q0.a.bP;
         var10000 = this;
         label34:
         if (!var3) {
            if (this.n$Z()) {
               var10000 = this;
               if (var3) {
                  break label34;
               }

               BlockHitResult var4 = qt.o(this.l, var1, this.d());
               if (var4 != null) {
                  var10000 = this;
                  var10001 = var1;
                  if (var3) {
                     break label35;
                  }

                  int var5 = (((((((((this.O(var1, var4.getDirection(), this.y()) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0) != 0) ? 1 : 0);
                  if (var5 >= 2) {
                     var10000 = this;
                     if (var3) {
                        break label34;
                     }

                     if (this.h(var1, var5)) {
                        var10000 = this;
                        if (var3) {
                           break label34;
                        }

                        if (this.N(var1, var4.getDirection(), "Cutting a 3x3 at " + var1.toShortString() + " (" + var5 + " blocks)")) {
                           return;
                        }
                     }
                  }
               }
            }

            var10000 = this;
         }

         var10001 = var1;
      }

      var10000.h(var10001, var2);
   }

   private boolean K(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      boolean var8 = false;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      com.larpclient.loader.features.q0.zf.q var10000 = var1;
      if (!var3) {
         if (var1.kind() == com.larpclient.loader.features.q0.zf.g.o) {
            return true;
         }

         var10000 = var1;
      }

      Iterator var4 = var10000.cells().iterator();

      while (true) {
         if (var4.hasNext()) {
            label54: {
               com.larpclient.loader.features.q0.zf.n var5 = (com.larpclient.loader.features.q0.zf.n)var4.next();
               BlockPos var6 = new BlockPos(var5.x(), var5.y(), var5.z());
               c var7 = this;
               if (!var3) {
                  var8 = this.pP.contains(var6);
                  if (var3) {
                     break;
                  }

                  if (var8) {
                     break label54;
                  }

                  var7 = this;
               }

               if (!var3) {
                  if (!var7.H(var6, var2)) {
                     break label54;
                  }

                  var7 = this;
               }

               boolean var9 = var7.S(var1, var6);
               if (var3) {
                  return var9;
               }

               if (!var9) {
                  return false;
               }
            }

            if (!var3) {
               continue;
            }
         }

         var8 = true;
         break;
      }

      return var8;
   }

   private boolean S(com.larpclient.loader.features.q0.zf.q var1, BlockPos var2) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (Boolean)this.p6.getValue();
      if (!var3) {
         if ((var10000 == 0)) {
            var10000 = (var1.drill() ? 1 : 0);
            if (var3) {
               return var10000;
            }

            if (var10000 != 0) {
               if (var3) {
                  return this.b;
               }

               if (!this.b) {
                  var10000 = this.T$I();
                  if (var3) {
                     return (var10000 != 0);
                  }

                  if (var10000 >= 0) {
                     com.larpclient.loader.features.q0.zf.n var4 = var1.drillCentre();
                     var10000 = var2.getX();
                     if (!var3) {
                        if (var10000 == var4.x()) {
                           var10000 = var2.getZ();
                           if (var3) {
                              return (var10000 != 0);
                           }

                           if (var10000 == var4.z()) {
                              var10000 = var2.getY();
                              if (var3) {
                                 return (var10000 != 0);
                              }

                              if (var10000 <= var4.y()) {
                                 return false;
                              }
                           }
                        }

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

   private void L(boolean var1) {
      com.larpclient.loader.features.q0.zf.q var7 = null;
      c var8 = null;
      c var9 = null;
      boolean var2;
      boolean var10000;
      var2 = com.larpclient.loader.features.q0.a.bP;
      var10000 = var1;
      label87:
      if (!var2) {
         if (!var1) {
            var10000 = this.m2;
            if (var2) {
               break label87;
            }

            if (!this.m2) {
               var10000 = false;
               break label87;
            }
         }

         var10000 = true;
      }

      boolean var3;
      label79: {
         var3 = var10000;
         Object var6 = this;
         if (!var2) {
            if (this.c >= this.mZ.size()) {
               var7 = null;
               break label79;
            }

            var6 = this.mZ.get(this.c);
         }

         var7 = (com.larpclient.loader.features.q0.zf.q)var6;
      }

      com.larpclient.loader.features.q0.zf.q var4;
      label90: {
         label91: {
            var4 = var7;
            if (!var2) {
               if (var3) {
                  this.Nh = -1000000000;
               }

               var8 = this;
               if (var2) {
                  break label91;
               }

               this.m2 = false;
            }

            if (this.c < this.mZ.size()) {
               this.f.add(this.mZ.get(this.c));
            }

            this.c++;
            var9 = this;
            if (var2) {
               break label90;
            }

            this.NM = -1;
            var8 = this;
         }

         var8.pP.clear();
         if (!var3) {
            return;
         }

         this.pk++;
         var9 = this;
      }

      com.larpclient.loader.features.q0.zc.w var5 = var9.no.l();
      if (var5 != null) {
         com.larpclient.loader.features.q0.zf.q var10 = var4;
         if (!var2) {
            if (var4 == null) {
               return;
            }

            var10 = var4;
         }

         if (var10.kind() != com.larpclient.loader.features.q0.zf.g.o) {
            c var11 = this;
            if (!var2) {
               if (this.L) {
                  return;
               }

               var11 = this;
            }

            if (!var2) {
               if (var11.nl.player.tickCount < this.n0) {
                  return;
               }

               var11 = this;
            }

            var11.A(var5);
         }
      }
   }

   private void A(com.larpclient.loader.features.q0.zc.w var1) {
      boolean var2;
      int var4;
      long var5;
      String var9;
      label31: {
         int var3 = this.nl.player.tickCount;
         var4 = this.no.N(var1);
         var5 = this.no.T();
         this.no.p(var1);
         this.g = var1;
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         this.p = var3 + var4;
         var2 = var10000;
         this.nE = var3;
         this.mj = this.nl.player.getYRot();
         this.ni = this.nl.player.getXRot();
         this.pE = false;
         com.larpclient.loader.features.q0.zc.w var8 = var1;
         if (!var2) {
            if (var1 == com.larpclient.loader.features.q0.zc.w.o) {
               var9 = a(-928, -20629);
               break label31;
            }

            var8 = var1;
         }

         var9 = var8 == com.larpclient.loader.features.q0.zc.w.y ? a(-889, 3817) : a(-819, -30489);
      }

      String var7;
      label24: {
         var7 = var9;
         if (!var2) {
            if (var1 != com.larpclient.loader.features.q0.zc.w.o) {
               break label24;
            }

            gw.a(this.G(), a(-826, -13951), new Object[]{var7, var4, var5});
         }

         if (!var2) {
            return;
         }
      }

      gw.C(this.G(), a(-693, -11622), new Object[]{var7, var4, var5, String.format(Locale.ROOT, a(-789, 14820), this.no.t())});
   }

   private void T$V() {
      c var10;
      label66: {
         qt.P(this.l);
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         this.n9 = Vec3.ZERO;
         int var2 = this.nl.player.tickCount;
         boolean var1 = var10000;
         int var8 = var2;
         if (!var1) {
            if (var2 >= this.nE) {
               label69: {
                  int var3 = this.p - var2;
                  float var4 = this.NI.nextBoolean() ? 1.0F : -1.0F;
                  var10 = this;
                  if (!var1) {
                     if (this.g == com.larpclient.loader.features.q0.zc.w.o) {
                        this.Ns = this.mj + var4 * (20.0F + (float)this.NI.nextDouble() * 45.0F);
                        this.Nd = this.ni - 12.0F + (float)this.NI.nextDouble() * 24.0F;
                        this.nE = this.p;
                        if (!var1) {
                           break label69;
                        }
                     }

                     var10 = this;
                  }

                  label51: {
                     if (!var1) {
                        if (var10.g != com.larpclient.loader.features.q0.zc.w.y) {
                           break label51;
                        }

                        this.Ns = this.mj + var4 * (float)this.NI.nextDouble() * 10.0F;
                        this.Nd = this.ni + 5.0F + (float)this.NI.nextDouble() * 20.0F;
                        var10 = this;
                     }

                     var10.nE = var2 + this.NI.nextInt(15, 36);
                     if (!var1) {
                        break label69;
                     }
                  }

                  if (var3 <= 30) {
                     this.Ns = this.mj + (float)(this.NI.nextDouble() * 2.0 - 1.0) * 3.0F;
                     this.Nd = this.ni;
                     this.nE = this.p;
                     if (!var1) {
                        break label69;
                     }
                  }

                  this.Ns = this.mj + var4 * (25.0F + (float)this.NI.nextDouble() * 125.0F);
                  this.Nd = -25.0F + (float)this.NI.nextDouble() * 60.0F;
                  this.nE = var2 + Math.min(var3 - 30, this.NI.nextInt(25, 61));
               }

               this.Nd = Mth.clamp(this.Nd, -30.0F, 70.0F);
            }

            var10 = this;
            if (var1) {
               break label66;
            }

            var8 = (q7.i(this.l) ? 1 : 0);
         }

         if (var8 != 0) {
            float var6 = this.Ns + 0.8F * Mth.sin(var2 * 0.11F + (float)this.mR);
            float var7 = Mth.clamp(this.Nd + 0.6F * Mth.sin(var2 * 0.07F + 1.3F * (float)this.mR), -90.0F, 90.0F);
            float[] var5 = this.nn.C(this.nl.player.getYRot(), this.nl.player.getXRot(), var6, var7, false);
            h_.S(this.l, com.larpclient.h_.d.P, var5[0], var5[1], 1.0);
         }

         var10 = this;
      }

      var10.Z(this.g == com.larpclient.loader.features.q0.zc.w.y ? a(-920, -22335) : a(-830, -32328));
   }

   private boolean p() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      AABB var2 = this.nl.player.getBoundingBox().inflate(4.0, 6.0, 4.0);
      if (!var1) {
         if (this.nl.level.getEntitiesOfClass(FallingBlockEntity.class, var2).isEmpty()) {
            return false;
         }

         qt.P(this.l);
         this.n9 = Vec3.ZERO;
         this.Z(a(-868, 19493));
      }

      return true;
   }

   private BlockPos F(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2, boolean var3) {
      boolean var14 = false;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      double var5 = this.d();
      boolean var4 = (var10000 != 0);
      int var7 = 0;

      for (com.larpclient.loader.features.q0.zf.n var9 : this.E(var1)) {
         BlockPos var10 = new BlockPos(var9.x(), var9.y(), var9.z());
         c var12 = this;
         if (!var4) {
            if (this.pP.contains(var10)) {
               continue;
            }

            var12 = this;
         }

         if (!var4) {
            if (!var12.H(var10, var2)) {
               continue;
            }

            var12 = this;
         }

         if (!var4) {
            if (var12.S(var1, var10)) {
               continue;
            }

            var12 = this;
         }

         var10000 = (var12.e(var10) ? 1 : 0);
         if (!var4) {
            if (var10000 == 0) {
               if (!var4) {
                  if (var3 == false) {
                     continue;
                  }

                  this.pP.add(var10);
               }

               if (!var4) {
                  continue;
               }
            }

            var10000 = (var3 ? 1 : 0);
         }

         label75: {
            if (!var4) {
               if (var10000 != 0) {
                  break label75;
               }

               var10000 = var7++;
            }

            if (var10000 >= 8) {
               return null;
            }
         }

         label69: {
            BlockHitResult var11 = qt.o(this.l, var10, var5);
            if (var11 != null) {
               var14 = this.q(var10, var11);
               if (var4) {
                  break label69;
               }

               if (var14 != false) {
                  return var10;
               }
            }

            var14 = var3;
         }

         label63: {
            if (!var4) {
               if (var14 == false) {
                  break label63;
               }

               this.pP.add(var10);
            }

            gw.a(this.G(), a(-914, -13632), new Object[]{var10.toShortString(), var1.standX(), var1.standZ()});
         }

         if (var4) {
            break;
         }
      }

      return null;
   }

   private List<com.larpclient.loader.features.q0.zf.n> E(com.larpclient.loader.features.q0.zf.q var1) {
      c var4 = null;
      byte var5;
      label40: {
         label44: {
            boolean var2;
            label45: {
               var2 = com.larpclient.loader.features.q0.a.bP;
               com.larpclient.loader.features.q0.zf.q var10000 = var1;
               if (!var2) {
                  if (var1 == this.pG) {
                     return this.pn;
                  }

                  var4 = this;
                  if (var2) {
                     break label45;
                  }

                  this.pG = var1;
                  var10000 = var1;
               }

               if (var10000.kind() != com.larpclient.loader.features.q0.zf.g.I && var1.kind() != com.larpclient.loader.features.q0.zf.g.Y) {
                  break label44;
               }

               var4 = this;
            }

            double var6;
            var5 = (byte)((var6 = var4.NI.nextDouble() - 0.2) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1));
            if (var2) {
               break label40;
            }

            if (var5 < 0) {
               var5 = 1;
               break label40;
            }
         }

         var5 = 0;
      }

      byte var3 = var5;
      this.pn = var3 != 0 ? zf.z(var1) : var1.cells();
      return this.pn;
   }

   private BlockPos e(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      c var31 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      Integer var10000 = var1;
      if (!var3) {
         if (var1.cells().isEmpty()) {
            return null;
         }

         var10000 = this.pM.get(((com.larpclient.loader.features.q0.zf.n)var1.cells().getFirst()).key());
      }

      Integer var4 = var10000;
      var10000 = var4;
      if (!var3) {
         if (var4 == null) {
            return null;
         }

         var10000 = var4;
      }

      if (var10000 != 0) {
         double var5 = this.d();
         Vec3 var7 = this.nl.player.getEyePosition();
         int var8 = var1.standX();
         int var9 = var1.standZ();
         int var10 = var8 + var1.dx();
         int var11 = var9 + var1.dz();
         ArrayList var12 = new ArrayList();
         Iterator var13 = this.pZ.iterator();

         while (true) {
            if (var13.hasNext()) {
               BlockPos var14 = (BlockPos)var13.next();
               if (var3) {
                  break;
               }

               Integer var15 = this.pM.get(zf.D(var14.getX(), var14.getY(), var14.getZ()));
               var10000 = var15;
               if (!var3) {
                  if (var15 == null) {
                     continue;
                  }

                  var10000 = var15;
               }

               int var26 = var10000;
               if (!var3) {
                  if (var26 >= var4) {
                     continue;
                  }

                  var26 = (this.pP.contains(var14) ? 1 : 0);
               }

               if (!var3) {
                  if (var26 != 0) {
                     continue;
                  }

                  var26 = Math.abs(var14.getX() - var8);
               }

               label131: {
                  label130: {
                     label129: {
                        int var10001;
                        label153: {
                           if (!var3) {
                              if (var26 <= 1) {
                                 var26 = var14.getZ() - var9;
                                 if (var3) {
                                    break label131;
                                 }

                                 if (Math.abs(var26) <= 1) {
                                    break label130;
                                 }
                              }

                              var26 = var14.getX();
                              var10001 = var10;
                              if (var3) {
                                 break label153;
                              }

                              var26 = Math.abs(var26 - var10);
                           }

                           if (var26 > 1) {
                              break label129;
                           }

                           var26 = var14.getZ();
                           if (var3) {
                              break label131;
                           }

                           var26 = Math.abs(var26 - var11);
                           var10001 = 1;
                        }

                        if (var26 <= var10001) {
                           break label130;
                        }
                     }

                     var26 = 0;
                     break label131;
                  }

                  var26 = 1;
               }

               int var16 = var26;
               var26 = var16;
               if (!var3) {
                  if (var16 == 0) {
                     continue;
                  }

                  double var32;
                  var26 = (var32 = var7.distanceToSqr(Vec3.atCenterOf(var14)) - var5 * var5) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
               }

               if (!var3) {
                  if (var26 > 0) {
                     continue;
                  }

                  var26 = (this.H(var14, var2) ? 1 : 0);
               }

               if (!var3) {
                  if (var26 == 0) {
                     continue;
                  }

                  var12.add(var14);
               }

               if (!var3) {
                  continue;
               }
            }

            if (var12.isEmpty()) {
               return null;
            }
            break;
         }

         float var20 = this.nl.player.getYRot();
         float var21 = this.nl.player.getXRot();
         BlockPos var22 = this.Nm;
         var12.sort(Comparator.comparingDouble(var6 -> q(var7, var6, var20, var21, var5, var22)));
         int var23 = 0;

         for (BlockPos var18 : var12) {
            if (var23++ >= 8) {
               break;
            }

            BlockHitResult var19 = qt.o(this.l, var18, var5);
            if (!var3) {
               label79: {
                  if (var19 != null) {
                     var31 = this;
                     if (var3) {
                        break label79;
                     }

                     if (this.q(var18, var19)) {
                        return var18;
                     }
                  }

                  var31 = this;
               }

               var31.pP.add(var18);
            }

            if (var3) {
               break;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private void h(BlockPos var1, String var2) {
      this.o = null;
      this.No = false;
      this.V.clear();
      this.O(var1);
      this.L(var1, false, var2);
   }

   private boolean s(com.larpclient.loader.features.q0.zf.q var1, com.larpclient.loader.features.q0.q.a var2) {
      BlockPos var4 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;

      for (com.larpclient.loader.features.q0.zf.n var6 : var1.cells()) {
         BlockPos var7 = new BlockPos(var6.x(), var6.y(), var6.z());
         if (this.H(var7, var2)) {
            var4 = var7;
            break;
         }
      }

      c var10000;
      var10000 = this;
      label81:
      if (!var3) {
         if (this.p_ == this.c) {
            var10000 = this;
            if (var3) {
               break label81;
            }

            if (this.nl.player.tickCount - this.nQ < 40) {
               return false;
            }
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.T(var2.bottom()).contains(com.larpclient.loader.features.q0.l.Y(var1.standX(), var1.standZ()))) {
            return false;
         }

         var10000 = this;
      }

      label72: {
         label93: {
            label70:
            if (!var3) {
               label68:
               if (var10000.NM == this.c) {
                  var10000 = this;
                  if (!var3) {
                     if (this.H.isEmpty()) {
                        var10000 = this;
                        if (var3) {
                           break label70;
                        }

                        if (this.nv == 0) {
                           break label68;
                        }
                     }

                     var10000 = this;
                  }

                  if (var3) {
                     break label72;
                  }

                  if (var10000.nl.player.tickCount - this.nA <= 40) {
                     break label93;
                  }
               }

               this.NM = this.c;
               var10000 = this;
            }

            var10000.nA = this.nl.player.tickCount;
            int var8 = var1.standX();
            int var9 = var1.standZ();
            List var10 = this.V(var2.bottom(), (var2x, var3x) -> {
               boolean var4x = com.larpclient.loader.features.q0.a.bP;
               int var10000x = var2x;
               if (!var4x) {
                  if (var2x != var8) {
                     return false;
                  }

                  var10000x = var3x;
               }

               return (boolean)(var4x ? (var10000x != 0) : var10000x == var9);
            });
            List var12 = var10;
            if (!var3) {
               if (var10 == null) {
                  this.j();
                  this.NM = -1;
                  this.p_ = this.c;
                  this.nQ = this.nl.player.tickCount;
                  return false;
               }

               var12 = var10;
            }

            boolean var13 = var12.isEmpty();
            if (var3) {
               return var13;
            }

            if (var13) {
               return true;
            }

            this.H = var10;
            this.nv = 0;
            this.pS = 0;
            this.F(var2, var1);
            gw.a(this.G(), a(-975, 9011), new Object[]{var1.kind(), this.c + 1, this.mZ.size(), this.H.size(), var8, var9});
         }

         qt.P(this.l);
         this.Nv = var4;
         var10000 = this;
      }

      var10000.n$V(var2);
      return true;
   }

   private void F(com.larpclient.loader.features.q0.q.a var1, com.larpclient.loader.features.q0.zf.q var2) {
      c var10;
      double var11;
      label23: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         this.pL = this.H;
         this.nu = null;
         boolean var3 = var10000;
         com.larpclient.loader.features.q0.l.q var4 = this.H.getLast();
         boolean var5 = com.larpclient.loader.features.q0.s.v(var4.x(), var1.bottom(), var4.z());
         double var6 = var5 ? 0.0 : -0.18 + this.NI.nextDouble() * 0.19999999999999998;
         double var8 = var5 ? 0.0 : (this.NI.nextDouble() * 2.0 - 1.0) * 0.12;
         var10 = this;
         var11 = var2.dx() * var6;
         double var10002 = var2.dz();
         double var10003 = var8;
         if (!var3) {
            this.nM = var11 - var10002 * var8;
            this.NJ = var2.dz() * var6 + var2.dx() * var8;
            var10 = this;
            if (var5) {
               var11 = 0.245;
               break label23;
            }

            var11 = 0.15;
            var10002 = this.NI.nextDouble();
            var10003 = 0.15;
         }

         var11 += var10002 * var10003;
      }

      var10.K = var11;
      this.NT = 0.35 + this.NI.nextDouble() * 0.65;
      this.mR = this.NI.nextDouble() * Math.PI * 2.0;
      this.C();
   }

   private boolean n(com.larpclient.loader.features.q0.q.a var1) {
      boolean var14 = false;
      boolean var24 = false;
      c var22 = null;
      c var27 = null;
      c var28 = null;
      c var34 = null;
      c var35 = null;
      int var3 = (this.y() ? 1 : 0);
      com.larpclient.loader.features.q0.zf.q var4 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Iterator var5 = this.mZ.iterator();
      boolean var2 = (var10000 != 0);

      while (var5.hasNext()) {
         com.larpclient.loader.features.q0.zf.q var6 = (com.larpclient.loader.features.q0.zf.q)var5.next();
         com.larpclient.loader.features.q0.zf.q var20 = var6;
         if (!var2) {
            if (var6.kind() != com.larpclient.loader.features.q0.zf.g.o) {
               continue;
            }

            var20 = var6;
         }

         if (!var2) {
            if (var20.standY() != var3) {
               continue;
            }

            var20 = var6;
         }

         var4 = var20;
         break;
      }

      if (var4 == null) {
         return this.v("no step planned from Y " + var3);
      }

      label272: {
         var10000 = var3;
         if (!var2) {
            if (var3 != this.n2) {
               this.n2 = var3;
               this.Nn = 0;
            }

            var22 = this;
            if (var2) {
               break label272;
            }

            var10000 = (this.p() ? 1 : 0);
         }

         if (var10000 != 0) {
            return true;
         }

         var22 = this;
      }

      int var7;
      BlockPos var8;
      int var15;
      var14 = var22.p();
      var15 = var4.standX() + var4.dx();
      var7 = var4.standZ() + var4.dz();
      var8 = var4.cells().isEmpty()
         ? new BlockPos(var15, var3 - 1, var7)
         : new BlockPos(
            ((com.larpclient.loader.features.q0.zf.n)var4.cells().getFirst()).x(),
            ((com.larpclient.loader.features.q0.zf.n)var4.cells().getFirst()).y(),
            ((com.larpclient.loader.features.q0.zf.n)var4.cells().getFirst()).z()
         );
      var10000 = var14.getX();
      label245:
      if (!var2) {
         label243: {
            if (var10000 == var15) {
               var24 = var14;
               if (var2) {
                  break label243;
               }

               if (var14.getZ() == var7) {
                  var10000 = (this.a(new BlockPos(var15, var3 - 1, var7)) ? 1 : 0);
                  if (var2) {
                     break label245;
                  }

                  if (var10000 != 0) {
                     this.y(var4, var3);
                     var10000 = ++this.Nn;
                     if (!var2) {
                        if (var10000 > 80) {
                           return this.v("could not step down to " + new BlockPos(var15, var3 - 1, var7).toShortString());
                        }

                        var10000 = 1;
                     }

                     return (var10000 != 0);
                  }
               }
            }

            var24 = var14;
         }

         var10000 = var24.getX();
      }

      label290: {
         label232: {
            label275: {
               label276: {
                  if (!var2) {
                     if (var10000 == var4.standX()) {
                        var10000 = var14.getZ();
                        if (var2) {
                           break label232;
                        }

                        if (var10000 == var4.standZ()) {
                           this.j();
                           var10000 = var3 - 1;
                           break label232;
                        }
                     }

                     var27 = this;
                     if (var2) {
                        break label276;
                     }

                     var10000 = this.W;
                  }

                  if (var10000 == var3) {
                     var28 = this;
                     if (var2) {
                        break label290;
                     }

                     if (!this.H.isEmpty()) {
                        break label275;
                     }

                     var28 = this;
                     if (var2) {
                        break label290;
                     }

                     if (this.nv != 0) {
                        break label275;
                     }
                  }

                  var27 = this;
               }

               var27.W = var3;
               int var9 = var4.standX();
               int var10 = var4.standZ();
               List var11 = this.V(var3, (var2x, var3x) -> {
                  boolean var4x = com.larpclient.loader.features.q0.a.bP;
                  int var10000x = var2x;
                  if (!var4x) {
                     if (var2x != var9) {
                        return false;
                     }

                     var10000x = var3x;
                  }

                  return (boolean)(var4x ? (var10000x != 0) : var10000x == var10);
               });
               if (!var2) {
                  if (var11 == null) {
                     return this.v("no way to the step at " + var9 + ", " + var3 + ", " + var10);
                  }

                  this.H = var11;
                  this.nv = 0;
                  this.pL = List.of();
               }

               this.pS = 0;
            }

            qt.P(this.l);
            this.Nv = var8;
            this.o(var3);
            var28 = this;
            break label290;
         }

         int var16 = var10000;

         while (var16 <= var3 + 1) {
            label201: {
               boolean var29 = var1.contains(var16);
               if (!var2) {
                  if (var29) {
                     break label201;
                  }

                  if (var2) {
                     return this.v(
                        new BlockPos(var15, var16, var7).toShortString()
                           + (this.P.u().contains(var15, var16, var7) ? a(-782, -7528) : a(-777, -32379))
                           + " and is in the way"
                     );
                  }

                  var29 = this.a(new BlockPos(var15, var16, var7));
               }

               if (!var29) {
                  return this.v(
                     new BlockPos(var15, var16, var7).toShortString()
                        + (this.P.u().contains(var15, var16, var7) ? a(-782, -7528) : a(-777, -32379))
                        + " and is in the way"
                  );
               }
            }

            var16++;
            if (var2) {
               break;
            }
         }

         BlockPos var17 = new BlockPos(var15, var3 - 1, var7);
         Iterator var18 = var4.cells().iterator();

         while (true) {
            if (var18.hasNext()) {
               com.larpclient.loader.features.q0.zf.n var19 = (com.larpclient.loader.features.q0.zf.n)var18.next();
               BlockPos var12 = new BlockPos(var19.x(), var19.y(), var19.z());
               if (!var2) {
                  c var31 = this;
                  if (!var2) {
                     if (this.a(var12)) {
                        continue;
                     }

                     var31 = this;
                  }

                  AABB var13 = var31.nl.player.getBoundingBox();
                  var10000 = var12.getY();
                  label172:
                  if (!var2) {
                     if (var10000 == var3 - 1) {
                        double var37;
                        var10000 = (var37 = var13.maxX - var15) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
                        if (var2) {
                           break label172;
                        }

                        if (var10000 > 0) {
                           double var38;
                           var10000 = (var38 = var13.minX - (var15 + 1)) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                           if (var2) {
                              break label172;
                           }

                           if (var10000 < 0) {
                              double var39;
                              var10000 = (var39 = var13.maxZ - var7) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                              if (var2) {
                                 break label172;
                              }

                              if (var10000 > 0) {
                                 double var40;
                                 var10000 = (var40 = var13.minZ - (var7 + 1)) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                                 if (var2) {
                                    break label172;
                                 }

                                 if (var10000 < 0) {
                                    qt.P(this.l);
                                    this.k(new Vec3(var4.standX() + 0.5 - var4.dx() * 0.1, this.nl.player.getY(), var4.standZ() + 0.5 - var4.dz() * 0.1));
                                    this.Z(a(-809, 22513));
                                    var10000 = ++this.Nn;
                                    if (!var2) {
                                       if (var10000 > 80) {
                                          return this.v("could not get clear of " + var17.toShortString());
                                       }

                                       var10000 = 1;
                                    }

                                    return (var10000 != 0);
                                 }
                              }
                           }
                        }
                     }

                     var10000 = (this.H(var12, var1) ? 1 : 0);
                  }

                  if (!var2) {
                     if (var10000 == 0) {
                        return this.v(var12.toShortString() + " cannot be mined (set aside, beside a fluid or unbreakable)");
                     }

                     var10000 = (var12.equals(var17) ? 1 : 0);
                  }

                  if (!var2) {
                     BlockPos var10001;
                     label153: {
                        if (var10000 != 0) {
                           var34 = this;
                           var10001 = var17;
                           if (var2) {
                              break label153;
                           }

                           if (!this.N(var17, var1)) {
                              return this.v("the drop at " + var17.toShortString() + " is not safe");
                           }
                        }

                        this.L = true;
                        var34 = this;
                        var10001 = var12;
                     }

                     var34.h(var10001, "Cutting a step down to layer " + (this.So + 1));
                     var10000 = 1;
                  }

                  return (var10000 != 0);
               }
            } else {
               var35 = this;
               if (var2) {
                  break;
               }

               if (!this.N(var17, var1)) {
                  return this.v("the drop at " + var17.toShortString() + " is not safe");
               }

               this.y(var4, var3);
            }

            var35 = this;
            break;
         }

         var10000 = ++var35.Nn;
         if (!var2) {
            if (var10000 > 80) {
               return this.v("could not step down to " + var17.toShortString());
            }

            var10000 = 1;
         }

         return (var10000 != 0);
      }

      var28.Z("Walking to the step down to layer " + (this.So + 1));
      return true;
   }

   private void y(com.larpclient.loader.features.q0.zf.q var1, int var2) {
      qt.P(this.l);
      this.pS = 0;
      int var4 = var1.standX() + var1.dx();
      int var5 = var1.standZ() + var1.dz();
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Vec3 var6 = this.nl.player.position();
      Vec3 var7 = new Vec3(var4 + 0.5 - var6.x, 0.0, var5 + 0.5 - var6.z);
      boolean var3 = var10000;
      double var8 = var7.length();
      double var13 = var8;
      if (!var3) {
         var13 = var8 < 1.0E-6 ? 0.0 : this.nl.player.getDeltaMovement().multiply(1.0, 0.0, 1.0).dot(var7.normalize());
      }

      double var10 = var13;
      boolean var12 = this.nn.d(var8 + 0.2, var10, q7.i(this.l));
      this.n9 = var12 ? var7 : Vec3.ZERO;
      this.aimAt(new Vec3(var4 + 0.5 + var1.dx() * 0.7, var2 - 1, var5 + 0.5 + var1.dz() * 0.7), 12.0F);
      this.Z("Stepping down to layer " + (this.So + 1));
   }

   private boolean v(String var1) {
      this.mh = true;
      this.j();
      this.L = false;
      gw.C(this.G(), a(-838, -9351), new Object[]{this.So + 1, var1});
      return false;
   }

   private void R(Set<BlockPos> var1, String var2) {
      int var16 = 0;
      int[] var4 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};
      int[] var5 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      Iterator var6 = var1.iterator();

      int[] var10000;
      while (true) {
         if (var6.hasNext()) {
            BlockPos var7 = (BlockPos)var6.next();
            var10000 = var4;
            if (var3) {
               break;
            }

            var4[0] = Math.min(var4[0], var7.getX());
            var4[1] = Math.min(var4[1], var7.getY());
            var4[2] = Math.min(var4[2], var7.getZ());
            var5[0] = Math.max(var5[0], var7.getX());
            var5[1] = Math.max(var5[1], var7.getY());
            var5[2] = Math.max(var5[2], var7.getZ());
            if (!var3) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      q.m var13 = q.m.of(var10000, var5);
      String var10001 = var2;
      if (!var3) {
         var10001 = var2.isBlank() ? a(-874, -20330) : var2;
      }

      this.Ny = var10001;
      BlockPos var14 = this.p$BlockPos();
      double var8 = Math.max(
         Math.max(var13.minX() - var14.getX(), var14.getX() - var13.maxX()), Math.max(var13.minZ() - var14.getZ(), var14.getZ() - var13.maxZ())
      );
      double var19;
      int var15 = (var19 = var8 - 24.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
      if (!var3) {
         if (var15 > 0) {
            this.q("stand next to " + this.Ny + " to mine it out (you are " + (int)var8 + " blocks away)");
            return;
         }

         var15 = this.G$I();
      }

      int var10;
      label73: {
         label88: {
            var10 = var15;
            var16 = var10;
            if (!var3) {
               if (var10 >= 0) {
                  break label88;
               }

               var16 = this.T$I();
            }

            if (var3) {
               break label73;
            }

            if (var16 >= 0) {
               var16 = 1;
               break label73;
            }
         }

         var16 = 0;
      }

      int var11 = var16;
      if (!var3) {
         if (var10 < 0 && var11 == 0) {
            this.q(a(-691, 4629));
            return;
         }

         this.nL = var1;
         this.P = new q(var13, ((Double)this.nZ.getValue()).intValue(), ((Double)this.B.getValue()).intValue(), var14.getX(), var14.getZ());
         this.Nf = this.nl.level;
         this.pQ = this.nl.player;
         this.n4.e();
         this.b = true;
         this.So = this.N1 = 0;
         this.nw = System.currentTimeMillis();
         this.mP = this.NH = this.a();
         this.I = this.nl.player.tickCount;
         this.pu = 0L;
      }

      Inventory var17 = this.nl.player.getInventory();
      int var18 = var11;
      if (!var3) {
         var18 = var11 != 0 ? this.T$I() : var10;
      }

      String var12 = var17.getItem(var18).getHoverName().getString();
      this.K(
         "mining out "
            + this.Ny
            + ": "
            + this.mP
            + " blocks in "
            + var13.describe()
            + " with "
            + var12
            + (var11 != 0 ? a(-943, 23945) : "")
            + ", from the top down."
      );
      if (!var3) {
         if ((Boolean)this.Ng.getValue() && com.larpclient.loader.features.q0.u.J(var0 -> var0.get(DataComponents.FOOD) != null) < 0) {
            this.K(a(-836, -9996));
         }

         gw.C(this.G(), a(-796, -3712), new Object[]{var1.size(), this.Ny, var13.describe(), this.mP, var12});
      }
   }

   private int a() {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var2 = 0;
      Iterator var3 = this.nL.iterator();
      boolean var1 = (var10000 != 0);

      while (true) {
         if (var3.hasNext()) {
            BlockPos var4 = (BlockPos)var3.next();
            var10000 = (qt.D(var4) ? 1 : 0);
            if (var1) {
               break;
            }

            if (var10000 != 0) {
               var2++;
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

   private void N() {
      int var16 = 0;
      boolean var1;
      c var9;
      label158: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         Minecraft var10000 = this.nl;
         if (!var1) {
            label159: {
               if (!this.nl.player.onGround()) {
                  var9 = this;
                  if (var1) {
                     break label159;
                  }

                  if (!this.nl.player.isInWater()) {
                     var9 = this;
                     if (var1) {
                        break label159;
                     }

                     if (!this.pr.V()) {
                        qt.P(this.l);
                        this.Z(a(-864, -31466));
                        return;
                     }
                  }
               }

               var9 = this;
               if (var1) {
                  break label158;
               }

               this.I();
               this.q$V();
               this.K();
               var9 = this;
            }

            var10000 = var9.nl;
         }

         if (var10000.player.tickCount - this.I >= 100) {
            this.I = this.nl.player.tickCount;
            this.NH = this.a();
         }

         var9 = this;
      }

      if (!var1) {
         if (var9.pK) {
            this.a$V();
            return;
         }

         var9 = this;
      }

      int var10 = var9.nl.player.tickCount;
      if (!var1) {
         if (var9.nl.player.tickCount - this.N7 >= 40) {
            this.G$V();
         }

         var10 = this.O();
      }

      int var2 = var10;
      if (!var1) {
         if (var2 < 0) {
            int var13 = this.nl.player.tickCount;
            if (!var1) {
               if (this.nl.player.tickCount - this.N7 > 2) {
                  this.G$V();
                  return;
               }

               var13 = 0;
            }

            int var6 = var13;
            Iterator var7 = this.pZ.iterator();

            label161: {
               label120: {
                  while (true) {
                     if (var7.hasNext()) {
                        BlockPos var5 = (BlockPos)var7.next();
                        if (var1) {
                           break;
                        }

                        label164: {
                           var9 = this;
                           if (!var1) {
                              if (!this.N6.containsKey(var5)) {
                                 break label164;
                              }

                              var9 = this;
                           }

                           label165: {
                              boolean var15 = var9.Ne.contains(var5);
                              if (!var1) {
                                 if (var15) {
                                    break label164;
                                 }

                                 if (var1) {
                                    break label165;
                                 }

                                 var15 = qt.D(var5);
                              }

                              if (!var15) {
                                 break label164;
                              }

                              this.N6.remove(var5);
                           }

                           var6 = 1;
                        }

                        if (!var1) {
                           continue;
                        }
                     }

                     var16 = var6;
                     if (var1) {
                        break label120;
                     }

                     if (var6 != 0) {
                        gw.a(this.G(), a(-949, 20810), new Object[0]);
                        this.pr.X();
                        return;
                     }

                     var9 = this;
                     if (var1) {
                        break label161;
                     }

                     this.pr.X();
                     this.NH = this.a();
                     break;
                  }

                  var16 = (Boolean)this.u.getValue();
               }

               if (var16 != 0) {
                  this.pK = true;
                  this.Z(a(-950, 28967));
                  gw.C(this.G(), a(-1017, 18180), new Object[]{this.Ny});
                  if (!var1) {
                     return;
                  }
               }

               var9 = this;
            }

            var9.r();
            return;
         }

         this.So = var2;
      }

      com.larpclient.loader.features.q0.q.a var3;
      label137: {
         var3 = this.P.Z(var2);
         var9 = this;
         label136:
         if (!var1) {
            if (this.pr.V()) {
               var9 = this;
               if (var1) {
                  break label136;
               }

               if (this.pr.z() != null) {
                  var12 = null;
                  break label137;
               }
            }

            var9 = this;
         }

         var12 = var9.u(var3);
      }

      BlockPos var4 = var12;
      if (!var1) {
         if (var4 != null) {
            this.pr.X();
            this.O(var4, null);
            return;
         }

         qt.P(this.l);
         this.u(var3);
      }
   }

   private void G$V() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.N7 = this.nl.player.tickCount;
      this.pZ.clear();
      this.nj.clear();
      int var2 = this.nl.player.tickCount;
      boolean var1 = var10000;
      this.N6.values().removeIf(var1x -> {
         boolean var2x = com.larpclient.loader.features.q0.a.bP;
         int var10000x = var1x;
         if (!var2x) {
            var10000x = var10000x <= var2 ? 1 : 0;
         }

         return (var10000x != 0);
      });
      Iterator var3 = this.nL.iterator();

      while (true) {
         if (var3.hasNext()) {
            BlockPos var4 = (BlockPos)var3.next();
            if (var1) {
               break;
            }

            label38: {
               var10000 = this.nl.level.hasChunkAt(var4);
               if (!var1) {
                  if (!var10000) {
                     break label38;
                  }

                  var10000 = qt.D(var4);
               }

               if (!var1 && var10000) {
                  this.pZ.add(var4);
               }
            }

            if (!var1) {
               continue;
            }
         }

         this.pZ
            .sort(
               Comparator.<BlockPos>comparingInt(var1x -> this.P.N(var1x.getY()))
                  .thenComparingLong(var1x -> this.P.f(var1x.getX(), var1x.getY(), var1x.getZ(), this.P.N(var1x.getY())))
            );
         break;
      }
   }

   private int O() {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Iterator var2 = this.pZ.iterator();
      boolean var1 = (var10000 != 0);

      while (true) {
         if (var2.hasNext()) {
            BlockPos var3 = (BlockPos)var2.next();
            var10000 = this.P.N(var3.getY());
            if (var1) {
               break;
            }

            label40: {
               int var4 = var10000;
               var10000 = var4;
               if (!var1) {
                  if (var4 < 0) {
                     break label40;
                  }

                  var10000 = (this.H(var3, this.P.Z(var4)) ? 1 : 0);
               }

               if (var1) {
                  return var10000;
               }

               if (var10000 != 0) {
                  return var4;
               }
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private void u(com.larpclient.loader.features.q0.q.a var1) {
      com.larpclient.loader.features.q0.w.v var21 = null;
      boolean var2;
      c var10000;
      label137: {
         label133: {
            com.larpclient.loader.features.q0.w.v var14;
            label132: {
               label144: {
                  var2 = com.larpclient.loader.features.q0.a.bP;
                  BlockPos var3 = BlockPos.containing(this.nl.player.getX(), this.nl.player.getY() + 0.2, this.nl.player.getZ());
                  if (!var2) {
                     if (this.pr.V()) {
                        var10000 = this;
                        if (var2) {
                           break label137;
                        }

                        if (this.nl.player.tickCount - this.nc <= 100) {
                           break label144;
                        }
                     }

                     this.nc = this.nl.player.tickCount;
                  }

                  Vec3 var4 = this.nl.player.getEyePosition();
                  this.mt.clear();
                  var10000 = this;
                  if (!var2) {
                     this.pZ
                        .stream()
                        .filter(var2x -> this.H(var2x, var1))
                        .sorted(Comparator.comparingDouble(var1x -> var4.distanceToSqr(Vec3.atCenterOf(var1x))))
                        .limit(8L)
                        .forEach(this.mt::add);
                     if (this.mt.isEmpty()) {
                        this.pr.X();
                        return;
                     }

                     var10000 = this;
                  }

                  com.larpclient.loader.features.q0.c.g var10;
                  w.h var12;
                  y var13;
                  label122: {
                     label121: {
                        double var5 = Math.pow(var10000.d() - 0.4, 2.0);
                        double var7 = this.nl.player.getEyeHeight();
                        ArrayList var9 = new ArrayList<>(this.mt);
                        var10 = new com.larpclient.loader.features.q0.c.g(this, var9, var7, var5);
                        q.m var11 = this.P.u();
                        var12 = new w.h(
                           Math.min(var11.minX(), var3.getX()) - 8,
                           Math.min(var11.minY(), var3.getY()) - 4,
                           Math.min(var11.minZ(), var3.getZ()) - 8,
                           Math.max(var11.maxX(), var3.getX()) + 8,
                           Math.max(var11.maxY(), var3.getY()) + 4,
                           Math.max(var11.maxZ(), var3.getZ()) + 8
                        );
                        var13 = new y(var1x -> this.P(var1x, this.T()), false);
                        if (!var2) {
                           if (!this.ne) {
                              break label121;
                           }

                           var13.c(this.n7.u().minX(), this.n7.u().minY(), this.n7.u().minZ(), this.n7.u().maxX(), this.n7.u().maxY(), this.n7.u().maxZ());
                        }

                        if (!var2) {
                           break label122;
                        }
                     }

                     var13.Q(this.nL);
                  }

                  var14 = com.larpclient.loader.features.q0.w.q(
                     var13, var3.getX(), var3.getY(), var3.getZ(), var10, var12, ((com.larpclient.loader.features.q0.w.j)null).digging(12000)
                  );
                  if (var2) {
                     break label132;
                  }

                  if (var14.found()) {
                     var21 = var14;
                     if (var2) {
                        break label133;
                     }

                     if (!var14.steps().isEmpty()) {
                        this.pr.k(var14.steps());
                        ((com.larpclient.gw)null).a(this.G(), a(-863, -21912), new Object[]{var14.steps().size(), this.mt.getFirst().toShortString()});
                        break label144;
                     }
                  }

                  this.pr.X();
                  break label132;
               }

               var10000 = this;
               break label137;
            }

            var21 = var14;
         }

         String var15 = var21.found() ? a(-890, -2080) : a(-815, -21860);
         Iterator var16 = this.mt.iterator();

         label139: {
            while (true) {
               if (var16.hasNext()) {
                  BlockPos var17 = (BlockPos)var16.next();
                  if (var2) {
                     break;
                  }

                  this.M(var17, var15);
                  if (!var2) {
                     continue;
                  }
               }

               var10000 = this;
               if (var2) {
                  break label139;
               }

               gw.a(this.G(), a(-871, -32253), new Object[]{var15, this.mt.size(), this.mt.getFirst().toShortString()});
               break;
            }

            if (this.x() >= 3) {
               this.Q(var1, var15);
            }

            var10000 = this;
         }

         var10000.p8++;
         return;
      }

      com.larpclient.loader.features.q0.s.i var18;
      String var25;
      label86: {
         var18 = var10000.pr.X(this.d(), var1x -> this.P(var1x, this.T()), (Boolean)this.nb.getValue());
         this.n9 = this.pr.c();
         var10000 = this;
         Object var10001 = this;
         if (!var2) {
            this.mE = this.pr.Y();
            this.Nw = this.pr.a();
            this.N3 = this.pr.Z();
            var10000 = this;
            if (this.mt.isEmpty()) {
               var25 = a(-980, 1184);
               break label86;
            }

            var10001 = this.mt.getFirst();
         }

         var25 = ((BlockPos)var10001).toShortString();
      }

      var10000.Z("Walking to " + var25);
      com.larpclient.loader.features.q0.s.i var24 = var18;
      if (!var2) {
         if (var18 == com.larpclient.loader.features.q0.s.i.i) {
            this.pr.X();
            this.nk = 0;
            if (!var2) {
               return;
            }
         }

         var24 = var18;
      }

      if (var24 == com.larpclient.loader.features.q0.s.i.k) {
         gw.a(this.G(), a(-1013, 7333), new Object[]{this.pr.B()});
         if (!var2) {
            this.pr.X();
            if (++this.nk < 3) {
               return;
            }

            this.nk = 0;
         }

         for (BlockPos var6 : this.mt) {
            this.M(var6, a(-938, -6604));
            if (var2) {
               break;
            }
         }
      }
   }

   private void b$V() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.N0 > 0) {
            gw.C(this.G(), a(-802, -6084), new Object[]{this.N0, this.p1, this.Nb});
            this.N0 = 0;
            this.p1 = this.Nb = null;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.n6 == 0) {
            return;
         }

         gw.C(this.G(), a(-790, -15177), new Object[]{this.mO, this.n6, this.ma, this.A});
         this.mO = this.n6 = 0;
         var10000 = this;
      }

      var10000.ma = this.A = null;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Set<Long> T(int var1) {
      boolean var2;
      BlockPos var3;
      long var4;
      c var29;
      label213: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         var3 = this.p$BlockPos();
         var4 = com.larpclient.loader.features.q0.l.Y(var3.getX(), var3.getZ());
         var2 = var10000;
         int var6 = this.nl.player.tickCount;
         if (!var2) {
            if (var1 == this.mm) {
               var29 = this;
               if (var2) {
                  break label213;
               }

               label206:
               if (this.NB == this.nK) {
                  int var30 = var6;
                  if (!var2) {
                     if (var6 - this.Nh >= 40) {
                        break label206;
                     }

                     long var35;
                     var30 = (var35 = var4 - this.NN) == 0L ? 0 : (var35 < 0L ? -1 : 1);
                  }

                  if (!var2) {
                     if (var30 == 0) {
                        return this.mI;
                     }

                     var29 = this;
                     if (var2) {
                        break label213;
                     }

                     var30 = (this.mI.contains(var4) ? 1 : 0);
                  }

                  if (var30 != 0) {
                     return this.mI;
                  }
               }
            }

            this.NN = var4;
            this.mm = var1;
            this.nK = this.NB;
            this.Nh = var6;
         }

         var29 = this;
      }

      com.larpclient.loader.features.q0.l.w var8;
      HashSet var9;
      ArrayDeque var10;
      boolean var34;
      label189: {
         label188: {
            q.m var7 = var29.P.u();
            var8 = new com.larpclient.loader.features.q0.l.w(
               Math.min(var7.minX(), var3.getX()) - 2,
               Math.min(var7.minZ(), var3.getZ()) - 2,
               Math.max(var7.maxX(), var3.getX()) + 2,
               Math.max(var7.maxZ(), var3.getZ()) + 2
            );
            var9 = new HashSet();
            var10 = new ArrayDeque();
            var9.add(var4);
            var10.add(new long[]{var3.getX(), var3.getZ()});
            c var10001 = this;
            if (!var2) {
               if (!(Boolean)this.NX.getValue()) {
                  break label188;
               }

               var10001 = this;
            }

            if (var10001.nL == null) {
               var34 = true;
               break label189;
            }
         }

         var34 = false;
      }

      this.s = var34;

      label179:
      while (true) {
         boolean var22 = false /* VF: Semaphore variable */;

         try {
            var22 = true;
            int var31 = (var10.isEmpty() ? 1 : 0);

            label174:
            while (true) {
               if (var31 != 0) {
                  var22 = false;
                  break;
               }

               Object var32 = var9;
               if (var2) {
                  var22 = false;
                  return var9;
               }

               if (!var2) {
                  if (var9.size() >= 20000) {
                     var22 = false;
                     break;
                  }

                  var32 = var10.poll();
               }

               long[] var11 = (long[])var32;
               int[][] var12 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
               int var13 = var12.length;
               int var14 = 0;

               while (var14 < var13) {
                  int[] var15 = var12[var14];
                  int var16 = (int)var11[0] + var15[0];
                  var31 = (int)var11[1];
                  if (var2) {
                     continue label174;
                  }

                  int var17 = var31 + var15[1];
                  long var18 = com.larpclient.loader.features.q0.l.Y(var16, var17);
                  if (!var2) {
                     label165:
                     if (!var9.contains(var18)) {
                        boolean var33 = var8.contains(var16, var17);
                        if (!var2) {
                           if (!var33) {
                              break label165;
                           }

                           var33 = this.p(var16, var1, var17);
                        }

                        if (!var2 && var33) {
                           var9.add(var18);
                           var10.add(new long[]{var16, var17});
                        }
                     }

                     var14++;
                  }

                  if (var2) {
                     break;
                  }
               }

               if (!var2) {
                  continue label179;
               }

               var22 = false;
               break;
            }
         } finally {
            if (var22) {
               this.s = false;
            }
         }

         this.s = false;
         this.mI = var9;
         return this.mI;
      }
   }

   private boolean v(BlockPos var1, com.larpclient.loader.features.q0.q.a var2) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Set var4 = this.T(var2.bottom());
      boolean var3 = (var10000 != 0);
      var10000 = var4.size();
      if (!var3) {
         if (var10000 <= 4000) {
            double var5 = this.d() - 0.4;
            double var7 = var2.bottom() + this.nl.player.getEyeHeight();
            Vec3 var9 = Vec3.atCenterOf(var1);
            Iterator var10 = var4.iterator();

            while (true) {
               if (var10.hasNext()) {
                  long var11 = (Long)var10.next();
                  double var13 = com.larpclient.loader.features.q0.l.g(var11) + 0.5 - var9.x;
                  double var15 = var7 - var9.y;
                  var10000 = com.larpclient.loader.features.q0.l.C(var11);
                  if (var3) {
                     break;
                  }

                  double var17 = var10000 + 0.5 - var9.z;
                  double var22;
                  var10000 = (var22 = var13 * var13 + var15 * var15 + var17 * var17 - var5 * var5) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                  if (var3) {
                     return (var10000 != 0);
                  }

                  if (var10000 <= 0) {
                     return true;
                  }

                  if (!var3) {
                     continue;
                  }
               }

               var10000 = 0;
               break;
            }

            return (var10000 != 0);
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private int x() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.NB != this.nD) {
            this.nD = this.NB;
            this.p8 = 0;
         }

         var10000 = this;
      }

      return var10000.p8;
   }

   private void M(BlockPos var1, com.larpclient.loader.features.q0.q.a var2, String var3) {
      int var5 = this.nl.player.tickCount;
      int var6 = 0;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      Iterator var7 = this.pZ.iterator();

      label59: {
         while (true) {
            if (var7.hasNext()) {
               BlockPos var8 = (BlockPos)var7.next();
               if (var4) {
                  break;
               }

               BlockPos var10000 = var8;
               if (!var4) {
                  if (var8.equals(var1)) {
                     continue;
                  }

                  var10000 = var8;
               }

               label62: {
                  int var9 = var10000.distChessboard(var1);
                  if (!var4) {
                     if (var9 > 2) {
                        continue;
                     }

                     if (var4) {
                        break label62;
                     }

                     var9 = (this.H(var8, var2) ? 1 : 0);
                  }

                  if (var9 == 0) {
                     continue;
                  }

                  this.N6.put(var8, var5 + 400);
               }

               var6++;
               if (!var4) {
                  continue;
               }
            }

            if (var6 == 0) {
               return;
            }

            this.mO += var6;
            this.n6++;
            if (var4) {
               break label59;
            }
            break;
         }

         if (this.ma != null) {
            return;
         }

         this.ma = var1.toShortString();
      }

      this.A = var3;
   }

   private void Q(com.larpclient.loader.features.q0.q.a var1, String var2) {
      c var9 = null;
      int var4 = 0;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      Iterator var5 = this.pZ.iterator();

      int var10;
      label60: {
         label64: {
            label65: {
               label66: {
                  while (true) {
                     if (var5.hasNext()) {
                        label52: {
                           BlockPos var6 = (BlockPos)var5.next();
                           if (!var3) {
                              if (var3) {
                                 break;
                              }

                              if (!this.H(var6, var1)) {
                                 break label52;
                              }

                              this.Ne.add(var6.immutable());
                           }

                           var4++;
                        }

                        if (!var3) {
                           continue;
                        }
                     }

                     var10 = var4;
                     if (var3) {
                        break label66;
                     }

                     if (var4 == 0) {
                        return;
                     }
                     break;
                  }

                  var9 = this;
                  if (var3) {
                     break label65;
                  }

                  var10 = (Boolean)this.NX.getValue();
               }

               if (var10 == 0) {
                  break label64;
               }

               var9 = this;
            }

            var10 = (((var9.Q() ? 1 : 0) != 0) ? 1 : 0);
            if (var3) {
               break label60;
            }

            if (var10 >= 0) {
               var10 = 1;
               break label60;
            }
         }

         var10 = 0;
      }

      int var7 = var10;
      String var8 = var2 + (var7 != 0 ? "" : a(-923, 14052));
      gw.C(this.G(), a(-897, -7984), new Object[]{var4, this.Ny, var1.bottom(), var1.top(), var8});
      this.K("left " + var4 + " blocks at Y " + var1.bottom() + " to " + var1.top() + ": " + var8 + ".");
      this.Z("Left " + var4 + " blocks out of reach");
   }

   private void K() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.F == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (qt.D(var10000.F)) {
            return;
         }

         var10000 = this;
      }

      label91:
      if (!var1) {
         if (var10000.nl.level.getBlockState(this.F).isAir()) {
            var10000 = this;
            if (var1) {
               break label91;
            }

            this.NB++;
            if (this.nS != null) {
               this.pY.put(this.F, this.nS);
               int var2 = this.nl.player.tickCount;
               var10000 = this;
               if (!var1) {
                  if (this.mN.size() < 256) {
                     this.mN.put(this.F, var2);
                     int var3 = N(Math.sqrt(this.nl.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(this.F))));
                     this.mL.put(this.F, var3);
                     this.mb[var3]++;
                  }

                  var10000 = this;
               }

               Map var7 = var10000.v;
               BlockPos var10001 = this.F;
               Locale var10002 = Locale.ROOT;
               String var10003 = a(-846, 17539);
               Object[] var10004 = new Object[5];
               Object[] var10005 = var10004;
               byte var10006 = 0;
               String var10007 = this.nl.player.getMainHandItem().getHoverName().getString();
               if (!var1) {
                  var10004[0] = var10007;
                  var10005 = var10004;
                  var10006 = 1;
                  var10007 = this.No ? a(-1018, -14105) : "";
               }

               var10005[var10006] = var10007;
               var10004[2] = var2 - this.mC;
               var10004[3] = var2 - this.pf;
               var10004[4] = this.nl.player.onGround() ? a(-934, -12415) : a(-835, 17144);
               var7.put(var10001, String.format(var10002, var10003, var10004));
               var10000 = this;
               if (var1) {
                  break label91;
               }

               this.pf = var2;
               if (this.No) {
                  var10000 = this;
                  if (var1) {
                     break label91;
                  }

                  if (this.V.size() > 1) {
                     var10000 = this;
                     if (var1) {
                        break label91;
                     }

                     if (this.I$Z()) {
                        this.n0 = var2 + 2 + this.NI.nextInt(3);
                        this.mU.clear();
                        this.mU.addAll(this.V.keySet());
                        this.pm = var2 + 10;
                     }
                  }
               }
            }
         }

         var10000 = this;
      }

      Iterator var4 = var10000.V.entrySet().iterator();

      while (true) {
         if (var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            if (var1) {
               break;
            }

            label106: {
               boolean var8 = ((BlockPos)var5.getKey()).equals(this.F);
               if (!var1) {
                  if (var8) {
                     continue;
                  }

                  if (var1) {
                     break label106;
                  }

                  var8 = this.nl.level.getBlockState((BlockPos)var5.getKey()).isAir();
               }

               if (!var8) {
                  continue;
               }

               this.NB++;
               this.pY.put((BlockPos)var5.getKey(), (BlockState)var5.getValue());
            }

            if (!var1) {
               continue;
            }
         }

         this.V.clear();
         this.F = null;
         this.nS = null;
         break;
      }
   }

   private BlockPos O(BlockPos var1) {
      boolean var7 = false;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (this.t != null && !var2 && !var1.equals(this.t)) {
            this.mc.add(var1.immutable());
         }

         var10000 = this;
      }

      BlockState var3;
      label61: {
         label62: {
            var3 = var10000.nl.level.getBlockState(var1);
            BlockState var4 = this.pY.remove(var1);
            String var5 = this.v.remove(var1);
            BlockState var6 = var4;
            if (!var2) {
               if (var4 == null) {
                  break label62;
               }

               var6 = var4;
            }

            if (!var2) {
               if (var6.getBlock() != var3.getBlock()) {
                  break label62;
               }

               var6 = var3;
            }

            var7 = var6.getBlock() instanceof FallingBlock;
            if (var2) {
               break label61;
            }

            if (!var7) {
               gw.C(this.G(), a(-861, -7717), new Object[]{var1.toShortString(), var3.getBlock().getName().getString(), var5});
               this.l(var1);
            }
         }

         if (var2) {
            return var1;
         }

         var7 = var1.equals(this.F);
      }

      if (!var7) {
         this.mC = this.nl.player.tickCount;
      }

      this.F = var1;
      this.nS = var3;
      this.Nm = var1.immutable();
      return var1;
   }

   private void Y(com.larpclient.loader.features.q0.q.a var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.N7 = this.nl.player.tickCount;
      this.pZ.clear();
      this.nj.clear();
      boolean var2 = var10000;
      q.m var3 = this.P.u();
      int var4 = this.nl.player.tickCount;
      this.N6.values().removeIf(var1x -> {
         boolean var2x = com.larpclient.loader.features.q0.a.bP;
         int var10000x = var1x;
         if (!var2x) {
            var10000x = var10000x <= var4 ? 1 : 0;
         }

         return (var10000x != 0);
      });
      int var5 = var1.top();

      while (true) {
         if (var5 >= var1.bottom()) {
            if (var2) {
               break;
            }

            int var6 = var3.minX();

            label70: {
               while (var6 <= var3.maxX()) {
                  if (var2) {
                     break label70;
                  }

                  int var7 = var3.minZ();

                  while (true) {
                     if (var7 <= var3.maxZ()) {
                        if (var2) {
                           break;
                        }

                        label82: {
                           BlockPos var8 = new BlockPos(var6, var5, var7);
                           Minecraft var10 = this.nl;
                           if (!var2) {
                              if (!this.nl.level.hasChunkAt(var8)) {
                                 break label82;
                              }

                              var10 = this.nl;
                           }

                           var10000 = var10.level.getFluidState(var8).isEmpty();
                           if (!var2) {
                              if (!var10000) {
                                 this.nj.add(var8);
                                 if (!var2) {
                                    break label82;
                                 }
                              }

                              var10000 = qt.D(var8);
                           }

                           if (!var2 && var10000) {
                              this.pZ.add(var8);
                           }
                        }

                        var7++;
                        if (!var2) {
                           continue;
                        }
                     }

                     var6++;
                     break;
                  }

                  if (var2) {
                     break;
                  }
               }

               var5--;
            }

            if (!var2) {
               continue;
            }
         }

         var5 = this.So;
         this.pZ.sort(Comparator.comparingLong(var2x -> {
            boolean var3x;
            Integer var5x;
            label25: {
               var3x = com.larpclient.loader.features.q0.a.bP;
               var5x = this;
               if (!var3x) {
                  if (this.nX != var5) {
                     var5x = null;
                     break label25;
                  }

                  var5x = this.pM.get(zf.D(var2x.getX(), var2x.getY(), var2x.getZ()));
               }

               var5x = var5x;
            }

            Integer var4x = var5x;
            var5x = var4x;
            if (!var3x) {
               if (var4x == null) {
                  return 1125899906842624L + this.P.f(var2x.getX(), var2x.getY(), var2x.getZ(), var5);
               }

               var5x = var4x;
            }

            return var5x.intValue();
         }));
         break;
      }
   }

   private void l(BlockPos var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var3 = this.NP.merge(var1, 1, Integer::sum);
      if (!var2) {
         if (var3 < 3) {
            return;
         }

         this.NP.remove(var1);
         this.Nq.add(var1.immutable());
         this.N6.put(var1, this.nl.player.tickCount + 2400);
         this.K(var1.toShortString() + ": the server keeps putting it back, skipping it for now.");
         gw.C(this.G(), a(-899, -9458), new Object[]{var1.toShortString(), 3, 2400});
      }
   }

   private boolean Y() {
      boolean var1;
      int var2;
      label40: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         var2 = this.nl.player.tickCount;
         if (!var1) {
            if (var2 - this.nU < 600) {
               break label40;
            }

            this.nU = var2;
         }

         int var3 = 0;

         for (int var7 : this.mb) {
            if (var1) {
               break label40;
            }

            var3 += var7;
            if (var1) {
               break;
            }
         }

         if (var3 > 0) {
            gw.C(
               this.G(),
               a(-886, -17094),
               new Object[]{this.mJ[0], this.mb[0], this.mJ[1], this.mb[1], this.mJ[2], this.mb[2], this.mJ[3], this.mb[3], this.mJ[4], this.mb[4]}
            );
         }
      }

      Vec3 var8 = this.nl.player.getEyePosition();
      this.mN
         .entrySet()
         .removeIf(
            var3x -> {
               boolean var4 = com.larpclient.loader.features.q0.a.bP;
               int var5 = var2 - var3x.getValue();
               if (!var4) {
                  if (var5 <= 200) {
                     if (var4) {
                        return (var5 != 0);
                     }

                     if (var5 >= 0) {
                        BlockState var6 = this.nl.level.getBlockState(var3x.getKey());
                        Object var8x = var6;
                        if (!var4) {
                           if (var6.isAir()) {
                              return false;
                           }

                           var8x = this.mL.remove(var3x.getKey());
                        }

                        Integer var7x = (Integer)var8x;
                        if (!var4) {
                           if (var7x != null) {
                              this.mJ[var7x]++;
                           }

                           qt.y(this.G(), var3x.getKey());
                           gw.C(
                              this.G(),
                              a(-893, 30004),
                              new Object[]{
                                 var3x.getKey().toShortString(),
                                 var6.getBlock().getName().getString(),
                                 var5,
                                 String.format(Locale.ROOT, a(-991, -29436), Math.sqrt(var8.distanceToSqr(Vec3.atCenterOf((Vec3i)var3x.getKey()))))
                              }
                           );
                        }

                        int var9 = var5;
                        if (!var4) {
                           if (var5 <= 5) {
                              boolean var10 = var6.getBlock() instanceof FallingBlock;
                              if (var4) {
                                 return var10;
                              }

                              if (!var10) {
                                 this.pI.V(var3x.getKey().asLong());
                              }
                           }

                           var9 = 1;
                        }

                        return (var9 != 0);
                     }
                  }

                  this.mL.remove(var3x.getKey());
               }

               return true;
            }
         );
      c var10000 = this;
      if (!var1) {
         if (!this.pI.K()) {
            return false;
         }

         gw.C(this.G(), a(-937, -28492), new Object[]{this.pI.P(), 10});
         qt.P(this.l);
         var10000 = this;
      }

      var10000.q("the server put back " + this.pI.P() + " of your last 10 breaks, so it is refusing them and digging on only draws attention");
      return true;
   }

   private void I$V() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.nl.player.tickCount - this.i < 600) {
            return;
         }

         this.i = this.nl.player.tickCount;
         var10000 = this;
      }

      var10000.NP.clear();
   }

   private boolean N(BlockPos var1) {

      boolean var2;
      label32: {
         int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
         Integer var3 = this.N6.get(var1);
         var2 = (var10000 != 0);
         Integer var4 = var3;
         if (!var2) {
            if (var3 == null) {
               break label32;
            }

            var4 = var3;
         }

         var10000 = var4;
         if (var2) {
            return (var10000 != 0);
         }

         if (var10000 > this.nl.player.tickCount) {
            return true;
         }
      }

      byte var6 = (byte)(this.Ne.contains(var1) ? 1 : 0);
      return (boolean)(var2 ? (var6 != 0) : var6 != 0);
   }

   private void M(BlockPos var1, String var2) {
      boolean var3;
      c var10000;
      label36: {
         label35: {
            var3 = com.larpclient.loader.features.q0.a.bP;
            int var4 = this.U.merge(var1, 1, Integer::sum);
            if (!var3) {
               if (var4 >= 3) {
                  var10000 = this;
                  if (var3) {
                     break label36;
                  }

                  this.Ne.add(var1);
                  if (this.N0++ != 0) {
                     break label35;
                  }

                  this.p1 = var1.toShortString();
                  this.Nb = var2;
                  if (!var3) {
                     break label35;
                  }
               }

               this.N6.put(var1, this.nl.player.tickCount + 400);
            }

            gw.a(this.G(), a(-974, -5860), new Object[]{var1.toShortString(), var2});
         }

         var10000 = this;
      }

      var10000.Z("Set aside " + var1.toShortString() + ": " + var2);
      BlockPos var6 = var1;
      BlockPos var10001 = this.F;
      if (!var3) {
         if (var1.equals(this.F)) {
            this.F = null;
         }

         var6 = var1;
         var10001 = this.Nv;
      }

      if (var6.equals(var10001)) {
         this.Nv = null;
      }
   }

   private boolean F(BlockPos var1) {
      Direction[] var3 = Direction.values();
      int var4 = var3.length;
      int var5 = 0;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;

      boolean var10000;
      while (true) {
         if (var5 < var4) {
            Direction var6 = var3[var5];
            if (var6 != Direction.DOWN) {
               var10000 = this.nl.level.getFluidState(var1.relative(var6)).isEmpty();
               if (var2) {
                  break;
               }

               if (!var10000) {
                  var10000 = true;
                  break;
               }
            }

            var5++;
            if (!var2) {
               continue;
            }
         }

         return false;
      }

      return var10000;
   }

   private boolean I(BlockPos var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (this.b) {
            return true;
         }

         var10000 = this;
      }

      int var3 = var10000.P.g(var1.getX(), var1.getZ(), this.So);
      var10000 = this;
      if (!var2) {
         if (!this.P.w(var3, this.So)) {
            return true;
         }

         var10000 = this;
      }

      return var10000.n_.contains(this.M(var1.getX(), var1.getZ()));
   }

   private BlockPos u$BlockPos(com.larpclient.loader.features.q0.q.a var1) {
      byte var24 = 0;
      boolean var2;
      BlockPos var6;
      label255: {
         double var3;
         Vec3 var5;
         label228: {
            c var25;
            label229: {
               label220: {
                  label219: {
                     boolean var10000 = com.larpclient.loader.features.q0.a.bP;
                     var3 = this.d();
                     var2 = var10000;
                     var5 = this.nl.player.getEyePosition();
                     if (!var2) {
                        if (this.F != null) {
                           var25 = this;
                           if (var2) {
                              break label219;
                           }

                           if (this.H(this.F, var1)) {
                              double var31;
                              var24 = (byte)((var31 = var5.distanceToSqr(Vec3.atCenterOf(this.F)) - var3 * var3) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1));
                              if (var2) {
                                 break label220;
                              }

                              label209:
                              if (var24 <= 0) {
                                 var25 = this;
                                 if (!var2) {
                                    if (this.No) {
                                       var25 = this;
                                       if (var2) {
                                          break label219;
                                       }

                                       if (this.u(this.F)) {
                                          return this.F;
                                       }
                                       break label209;
                                    }

                                    var25 = this;
                                 }

                                 if (var2) {
                                    break label219;
                                 }

                                 if (var25.q(this.F, qt.o(this.l, this.F, var3))) {
                                    return this.F;
                                 }
                              }
                           }
                        }

                        this.F = null;
                        this.nS = null;
                        var25 = this;
                        if (var2) {
                           break label229;
                        }

                        this.No = false;
                        this.V.clear();
                     }

                     var25 = this;
                  }

                  var24 = (byte)((byte)(var25.b ? 1 : 0) ? 1 : 0);
               }

               if (var24 != 0) {
                  break label228;
               }

               var25 = this;
            }

            if (!var2) {
               if (var25.T() < 0) {
                  break label228;
               }

               var25 = this;
            }

            var6 = var25.N(var1, var3, var5);
            if (var2) {
               break label255;
            }

            if (var6 != null) {
               this.No = true;
               this.V.clear();
               break label255;
            }
         }

         ArrayList var14 = new ArrayList();
         Iterator var15 = this.pZ.iterator();

         c var26;
         while (true) {
            if (var15.hasNext()) {
               BlockPos var17 = (BlockPos)var15.next();
               var26 = this;
               if (var2) {
                  break;
               }

               BlockPos var10001 = var17;
               if (!var2) {
                  if (!this.H(var17, var1)) {
                     continue;
                  }

                  var26 = this;
                  var10001 = var17;
               }

               byte var27 = (byte)(var26.I(var10001) ? 1 : 0);
               if (!var2) {
                  if (var27 == 0) {
                     continue;
                  }

                  double var32;
                  var27 = (byte)((var32 = var5.distanceToSqr(Vec3.atCenterOf(var17)) - var3 * var3) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1));
               }

               if (!var2) {
                  if (var27 > 0) {
                     continue;
                  }

                  var14.add(var17);
               }

               if (!var2) {
                  continue;
               }
            }

            var26 = this;
            break;
         }

         float var16 = var26.nl.player.getYRot();
         float var18 = this.nl.player.getXRot();
         BlockPos var19 = this.Nm;
         var14.sort(Comparator.comparingDouble(var6x -> q(var5, var6x, var16, var18, var3, var19)));
         int var20 = 0;

         for (BlockPos var12 : var14) {
            label145:
            if (!var2) {
               int var28 = var20;
               if (!var2) {
                  var20++;
                  if (var28 >= 16) {
                     break label145;
                  }

                  if (var2) {
                     return this.O(var12);
                  }

                  var28 = (this.q(var12, qt.o(this.l, var12, var3)) ? 1 : 0);
               }

               if (var28 != 0) {
                  return this.O(var12);
               }

               if (!var2) {
                  continue;
               }
            }
            break;
         }

         for (BlockPos var22 : var14.stream()
            .sorted(Comparator.comparingLong(var1x -> this.P.f(var1x.getX(), var1x.getY(), var1x.getZ(), this.So)))
            .limit(4L)
            .toList()) {
            BlockPos var13 = this.X(var5, var22, var3);
            label131:
            if (var13 != null) {
               var26 = this;
               if (!var2) {
                  if (!this.H(var13, var1)) {
                     break label131;
                  }

                  var26 = this;
               }

               if (!var2) {
                  if (!var26.e(var13)) {
                     break label131;
                  }

                  var26 = this;
               }

               if (var2) {
                  return var26.O(var13);
               }

               if (var26.q(var13, qt.o(this.l, var13, var3))) {
                  gw.a(this.G(), a(-958, -20191), new Object[]{var13.toShortString(), var22.toShortString()});
                  return this.O(var13);
               }
            }

            if (var2) {
               break;
            }
         }

         return null;
      }

      int var7 = this.P.g(var6.getX(), var6.getZ(), this.So);
      boolean var8 = this.P.k();
      int var9 = -1;

      while (var9 <= 1) {
         int var10 = -1;

         while (true) {
            if (var10 <= 1) {
               if (var2) {
                  break;
               }

               BlockPos var11 = var8 ? var6.offset(0, var9, var10) : var6.offset(var10, var9, 0);
               if (!var2) {
                  if (qt.D(var11)) {
                     this.V.put(var11, this.nl.level.getBlockState(var11));
                  }

                  var10++;
               }

               if (!var2) {
                  continue;
               }
            }

            var9++;
            break;
         }

         if (var2) {
            break;
         }
      }

      gw.a(this.G(), a(-807, 17258), new Object[]{var6.toShortString(), var7 + 1, this.V.size()});
      return this.O(var6);
   }

   public static double q(Vec3 var0, BlockPos var1, float var2, float var3, double var4, BlockPos var6) {
      boolean var7;
      double var10;
      label25: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         double var8 = Math.sqrt(var0.distanceToSqr(Vec3.atCenterOf(var1)));
         var10 = x(var0, var1, var2, var3) + 10.0 * var8;
         var7 = var10000;
         double var12 = var8;
         double var10001 = var4;
         if (!var7) {
            if (!(var8 > var4 - 0.6)) {
               break label25;
            }

            var12 = var10;
            var10001 = 40.0;
         }

         var10 = var12 + var10001;
      }

      BlockPos var13 = var6;
      if (!var7) {
         if (var6 == null) {
            return var10;
         }

         var13 = var1;
      }

      if (var13.distManhattan(var6) == 1) {
         var10 -= 15.0;
      }

      return var10;
   }

   public static double x(Vec3 var0, BlockPos var1, float var2, float var3) {
      float[] var4 = h_.J(var0, Vec3.atCenterOf(var1));
      return Math.hypot(Mth.wrapDegrees(var4[0] - var2), var4[1] - var3);
   }

   private BlockPos X(Vec3 var1, BlockPos var2, double var3) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Vec3 var6 = Vec3.atCenterOf(var2);
      boolean var5 = var10000;
      if (var1.distanceToSqr(var6) > var3 * var3) {
         return null;
      }

      BlockHitResult var7 = this.nl.level.clip(new ClipContext(var1, var6, Block.OUTLINE, Fluid.NONE, this.nl.player));
      BlockHitResult var8 = var7;
      if (!var5) {
         if (var7.getType() != Type.BLOCK) {
            return null;
         }

         var8 = var7;
      }

      if (var5) {
         return var8.getBlockPos();
      } else {
         return !var8.getBlockPos().equals(var2) ? var7.getBlockPos() : null;
      }
   }

   private boolean H(BlockPos var1, com.larpclient.loader.features.q0.q.a var2) {
      c var4 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      boolean var10000 = var2.contains(var1.getY());
      if (!var3) {
         if (!var10000) {
            return false;
         }

         var10000 = this.M(var1);
      }

      if (!var3) {
         if (!var10000) {
            return false;
         }

         var10000 = qt.D(var1);
      }

      BlockPos var10001;
      label58: {
         if (!var3) {
            if (!var10000) {
               return false;
            }

            var4 = this;
            var10001 = var1;
            if (var3) {
               break label58;
            }

            var10000 = this.N(var1);
         }

         if (var10000) {
            return false;
         }

         var4 = this;
         var10001 = var1;
      }

      if (!var3) {
         if (var4.F(var10001)) {
            return false;
         }

         var4 = this;
         var10001 = var1;
      }

      var10000 = var4.W(var10001);
      return var3 ? var10000 : !var10000;
   }

   private boolean W(BlockPos var1) {
      boolean var2;
      AABB var3;
      AABB var5;
      label50: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         var3 = this.nl.player.getBoundingBox();
         var2 = var10000;
         int var4 = var1.getY();
         if (!var2) {
            if (var4 != this.y$I() - 1) {
               return false;
            }

            var5 = var3;
            if (var2) {
               break label50;
            }

            double var8;
            var4 = (var8 = var3.maxX - var1.getX()) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
         }

         if (var4 <= 0) {
            return false;
         }

         var5 = var3;
      }

      double var6 = var5.minX;
      if (!var2) {
         if (!(var5.minX < var1.getX() + 1)) {
            return false;
         }

         var6 = var3.maxZ;
      }

      if (!var2) {
         if (!(var6 > var1.getZ())) {
            return false;
         }

         var6 = var3.minZ;
      }

      double var9;
      int var7 = (var9 = var6 - (var1.getZ() + 1)) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      return (boolean)(var2 ? (var7 != 0) : var7 < 0);
   }

   private int T$I() {
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      String var2 = ((String)this.y.getValue()).trim().toLowerCase(Locale.ROOT);
      boolean var1 = (var10000 != 0);
      var10000 = (byte)(var2.isEmpty() ? 1 : 0);
      if (!var1) {
         label51:
         if (var10000 == 0) {
            c var7 = this;
            if (!var1) {
               if (!this.k()) {
                  break label51;
               }

               var7 = this;
            }

            Inventory var3 = var7.nl.player.getInventory();
            int var4 = 0;

            while (true) {
               if (var4 < 9) {
                  ItemStack var5 = var3.getItem(var4);
                  if (!var1) {
                     var10000 = (byte)(var5.isEmpty() ? 1 : 0);
                     if (var1) {
                        break;
                     }

                     if (var10000 == 0) {
                        var10000 = (byte)(var5.getHoverName().getString().toLowerCase(Locale.ROOT).contains(var2) ? 1 : 0);
                        if (var1) {
                           return var10000;
                        }

                        if (var10000 != 0) {
                           return var4;
                        }
                     }

                     var4++;
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var10000 = -1;
               break;
            }

            return var10000;
         }

         var10000 = -1;
      }

      return var10000;
   }

   private long M(int var1, int var2) {
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var4 = this.P.g(var1, var2, this.So);
      boolean var3 = (var10000 != 0);
      var10000 = (byte)(this.P.k() ? 1 : 0);
      if (!var3) {
         var10000 = (byte)(var10000 != 0 ? var1 : var2);
      }

      byte var5 = var10000;
      return (long)var4 << 32 ^ var5 & 4294967295L;
   }

   private BlockPos d(int var1, int var2, com.larpclient.loader.features.q0.q.a var3) {
      int var4 = this.P.L(var1, this.So);
      return this.P.k() ? new BlockPos(var2, var3.bottom() + 1, var4) : new BlockPos(var4, var3.bottom() + 1, var2);
   }

   private Direction p(int var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var3 = this.P.b(var1, this.So);
      boolean var2 = (var10000 != 0);
      var10000 = (this.P.k() ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            return var3 > 0 ? Direction.WEST : Direction.EAST;
         }

         var10000 = var3;
      }

      return var10000 > 0 ? Direction.NORTH : Direction.SOUTH;
   }

   private boolean u(BlockPos var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      boolean var10000 = var1.equals(this.o);
      if (!var2) {
         if (var10000) {
            BlockHitResult var3 = qt.o(this.l, var1, this.d());
            BlockHitResult var4 = var3;
            if (!var2) {
               if (var3 == null) {
                  return false;
               }

               var4 = var3;
            }

            if (var4.getDirection() == this.n3) {
               return true;
            }

            return false;
         }

         var10000 = this.g$Z(var1);
      }

      return var10000;
   }

   private boolean g$Z(BlockPos var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      BlockHitResult var3 = qt.o(this.l, var1, this.d());
      int var4 = this.P.g(var1.getX(), var1.getZ(), this.So);
      boolean var2 = var10000;
      BlockHitResult var5 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var5 = var3;
      }

      return var5.getDirection() == this.p(var4);
   }

   private BlockPos N(com.larpclient.loader.features.q0.q.a var1, double var2, Vec3 var4) {
      c var13 = null;
      c var14 = null;
      c var15 = null;
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      HashSet var6 = new HashSet();
      Iterator var7 = this.pZ.iterator();
      boolean var5 = (var10000 != 0);

      BlockPos var12;
      while (true) {
         long var10;
         while (true) {
            BlockPos var8;
            int var9;
            while (true) {
               while (true) {
                  while (true) {
                     if (!var7.hasNext()) {
                        return null;
                     }

                     var8 = (BlockPos)var7.next();
                     var13 = this;
                     if (var5) {
                        break;
                     }

                     if (this.H(var8, var1)) {
                        var13 = this;
                        break;
                     }
                  }

                  var9 = var13.P.g(var8.getX(), var8.getZ(), this.So);
                  var14 = this;
                  if (var5) {
                     break;
                  }

                  if (this.P.w(var9, this.So)) {
                     var14 = this;
                     break;
                  }
               }

               if (var5) {
                  break;
               }

               if (!var14.n_.contains(this.M(var8.getX(), var8.getZ()))) {
                  var14 = this;
                  break;
               }
            }

            var10 = var14.M(var8.getX(), var8.getZ());
            if (var6.add(var10)) {
               byte var10002 = (byte)(this.P.k() ? 1 : 0);
               if (!var5) {
                  var10002 = (byte)(var10002 != 0 ? var8.getX() : var8.getZ());
               }

               var12 = this.d(var9, var10002, var1);
               var15 = this;
               label90:
               if (!var5) {
                  if (!this.Ne.contains(var12)) {
                     var15 = this;
                     if (var5) {
                        break label90;
                     }

                     if (this.N(var12)) {
                        var10000 = (byte)(qt.D(var12) ? 1 : 0);
                        if (var5) {
                           break;
                        }

                        if (var10000 != 0) {
                           continue;
                        }
                     }
                  }

                  var15 = this;
               }

               var10000 = (byte)((byte)(var15.H(var12, var1) ? 1 : 0) ? 1 : 0);
               break;
            }
         }

         if (var5) {
            break;
         }

         if (var10000 == 0) {
            this.n_.add(var10);
            if (!var5) {
               continue;
            }
         }

         double var17;
         var10000 = (byte)((var17 = var4.distanceToSqr(Vec3.atCenterOf(var12)) - var2 * var2) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1));
         break;
      }

      if (!var5) {
         if (var10000 > 0) {
            return null;
         }

         var10000 = this.g(var12);
      }

      return var10000 != 0 ? var12 : null;
   }

   private double d() {
      return Math.min((Double)this.N4.getValue(), this.nl.player.blockInteractionRange());
   }

   private void D(BlockPos var1, boolean var2) {
      this.L(var1, var2, null);
   }

   private void L(BlockPos var1, boolean var2, String var3) {
      java.lang.String var13 = null;
      BlockPos var10 = null;
      c var12 = null;
      c var14 = null;
      boolean var4;
      int var5;
      BlockPos var6;
      int var11;
      label153: {
         label167: {
            label157: {
               boolean var10000 = com.larpclient.loader.features.q0.a.bP;
               var5 = this.T$I();
               var4 = var10000;
               var6 = var1.immutable();
               var10000 = this.e(var6);
               if (!var4) {
                  if (!var10000) {
                     qt.P(this.l);
                     this.m6 = null;
                     this.M(var6, a(-811, 6232));
                     return;
                  }

                  var10 = var6;
                  if (var4) {
                     break label157;
                  }

                  var10000 = var6.equals(this.m6);
               }

               if (!var10000) {
                  this.m6 = var6;
                  this.m0 = 0;
                  break label167;
               }

               var10 = var6;
            }

            var11 = (((var10.equals(this.o) ? 1 : 0) != 0) ? 1 : 0);
            label132:
            if (!var4) {
               label139: {
                  if (var11 != 0) {
                     var11 = this.m0;
                     if (var4) {
                        break label132;
                     }

                     if (this.m0 >= 60) {
                        var12 = this;
                        if (var4) {
                           break label139;
                        }

                        if (!this.k(var6)) {
                           gw.C(this.G(), a(-870, 21265), new Object[]{var6.toShortString(), this.n3, 60});
                           this.nd.add(var6);
                           this.o = null;
                           this.No = false;
                           this.V.clear();
                           this.L(var6, false, var3);
                           return;
                        }
                     }
                  }

                  var12 = this;
               }

               var11 = ++var12.m0;
            }

            if (var4) {
               break label153;
            }

            if (var11 > 200) {
               String var17;
               String var10001;
               Object[] var10002;
               Object[] var10003;
               byte var10004;
               label82: {
                  BlockHitResult var7 = qt.I(var6, this.d());
                  var13 = this.G();
                  var10001 = a(-959, 13258);
                  var10002 = new Object[6];
                  var10003 = var10002;
                  var10004 = 0;
                  var17 = var6.toShortString();
                  if (!var4) {
                     var10002[0] = var17;
                     var10002[1] = BuiltInRegistries.BLOCK.getKey(this.nl.level.getBlockState(var6).getBlock()).getPath();
                     var10002[2] = 200;
                     var10003 = var10002;
                     var10004 = 3;
                     if (var7 == null) {
                        var17 = a(-993, 29502);
                        break label82;
                     }

                     var17 = String.valueOf(var7.getDirection());
                  }

                  var17 = "on " + var17;
               }

               var10003[var10004] = var17;
               var10002[4] = String.format(Locale.ROOT, a(-778, -17491), Math.sqrt(this.nl.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var6))));
               var10002[5] = this.S7;
               gw.C(var13, var10001, var10002);
               this.m6 = null;
               this.m0 = 0;
               qt.P(this.l);
               this.na = null;
               this.M(var6, a(-775, -5744));
               return;
            }
         }

         var11 = var5;
      }

      label160: {
         label124: {
            label161: {
               if (!var4) {
                  if (var11 < 0) {
                     break label161;
                  }

                  var11 = (this.nl.player.isShiftKeyDown() ? 1 : 0);
               }

               if (!var4) {
                  if (var11 == 0) {
                     var14 = this;
                     if (var4) {
                        break label124;
                     }

                     if (!this.nl.player.isCrouching()) {
                        break label161;
                     }
                  }

                  var11 = (var2 ? 1 : 0);
               }

               if (!var4) {
                  if (var11 != 0) {
                     break label160;
                  }

                  var14 = this;
                  if (var4) {
                     break label124;
                  }

                  var11 = this.P(this.nl.level.getBlockState(var6), var5);
               }

               if (var11 == var5) {
                  break label160;
               }
            }

            var14 = this;
         }

         int var16;
         var16 = (var2 ? 1 : 0);
         label99:
         if (!var4) {
            label90:
            if (var2 == false) {
               label164: {
                  var16 = var5;
                  if (!var4) {
                     if (var5 < 0) {
                        break label164;
                     }

                     var16 = this.P(this.nl.level.getBlockState(var6), var5);
                  }

                  if (var4) {
                     break label99;
                  }

                  if (var16 == var5) {
                     break label90;
                  }
               }

               var16 = 0;
               break label99;
            }

            var16 = 1;
         }

         var14.n(var6, (var16 != 0));
         boolean var8 = qt.D(
            this.l,
            var6,
            this.d(),
            true,
            12.0F,
            var4x -> {
               boolean var5x;
               int var10000x;
               label71: {
                  label74: {
                     var5x = com.larpclient.loader.features.q0.a.bP;
                     var10000x = (var2 ? 1 : 0);
                     if (!var5x) {
                        if (var2 == false) {
                           break label74;
                        }

                        var10000x = var5;
                     }

                     if (var5x) {
                        break label71;
                     }

                     if (var10000x >= 0) {
                        var10000x = var5;
                        break label71;
                     }
                  }

                  var10000x = this.P(var4x, var5);
               }

               int var6x;
               var6x = var10000x;
               this.NL = var6x;
               var10000x = var6x;
               label60:
               if (!var5x) {
                  if (var6x >= 0) {
                     var10000x = (this.z(var6x) ? 1 : 0);
                     if (var5x) {
                        break label60;
                     }

                     if (var10000x != 0) {
                        var10000x = (this.N9.add(this.nl.player.getInventory().getItem(var6x).getItem()) ? 1 : 0);
                        if (var5x) {
                           break label60;
                        }

                        if (var10000x != 0) {
                           gw.C(
                              this.G(),
                              a(-829, -26639),
                              new Object[]{
                                 this.nl.player.getInventory().getItem(var6x).getHoverName().getString(),
                                 BuiltInRegistries.BLOCK.getKey(var4x.getBlock()).getPath()
                              }
                           );
                        }
                     }
                  }

                  var10000x = var6x;
               }

               if (!var5x) {
                  if (var10000x == var5) {
                     byte var9x = (byte)(this.nP.b(a(-905, 28108)) ? 1 : 0);
                     if (var5x) {
                        return var9x;
                     }

                     label46:
                     if (var9x != 0) {
                        c var8x = this;
                        if (!var5x) {
                           if (this.NK != null) {
                              break label46;
                           }

                           var8x = this;
                        }

                        if (!var5x) {
                           if (var8x.t != null) {
                              break label46;
                           }

                           var8x = this;
                        }

                        var8x.g$V(var6);
                     }
                  }

                  var10000x = var6x;
               }

               return var10000x;
            },
            () -> {
               boolean var2x = com.larpclient.loader.features.q0.a.bP;
               c var10000x = this;
               if (!var2x) {
                  if (this.E()) {
                     return false;
                  }

                  var10000x = this;
               }

               BlockPos var10001x = var6;
               if (!var2x) {
                  if (var10000x.F(var6)) {
                     return false;
                  }

                  var10000x = this;
                  var10001x = var6;
               }

               if (!var2x) {
                  if (!var10000x.J(var10001x)) {
                     return false;
                  }

                  var10000x = this;
                  var10001x = var6;
               }

               boolean var3x = var10000x.k(var10001x);
               return var2x ? var3x : var3x;
            }
         );
         String var15;
         if (!var8) {
            var15 = a(-987, 12187);
         } else {
            var15 = var3;
            if (!var4) {
               var15 = var3 != null ? var3 : (var2 != false ? a(-981, 8268) : a(-880, -21983)) + var6.toShortString();
            }
         }

         this.Z(var15);
         if (!var8) {
            this.M(var6, a(-865, 17371));
         }

         return;
      }

      this.pS = 0;
      qt.P(this.l);
      this.Z(a(-990, -27436));
   }

   private void n(BlockPos var1, boolean var2) {

      int var6 = 0;
      label58: {
         boolean var3;
         c var5;
         label59: {
            var3 = com.larpclient.loader.features.q0.a.bP;
            boolean var10000 = var2;
            if (!var3) {
               if (var2) {
                  break label58;
               }

               var5 = this;
               if (var3) {
                  break label59;
               }

               var10000 = (Boolean)this.pN.getValue();
            }

            if (!var10000) {
               break label58;
            }

            var5 = this;
         }

         if (!var3) {
            if (var5.L) {
               this.Nw = true;
               return;
            }

            var5 = this;
         }

         c var10001;
         label43: {
            int var4 = var5.nl.player.tickCount;
            var6 = (((var1.equals(this.m3) ? 1 : 0) != 0) ? 1 : 0);
            label42:
            if (!var3) {
               if (var6 == 0) {
                  this.m3 = var1;
                  var6 = var4;
                  var10001 = this;
                  if (var3) {
                     break label43;
                  }

                  if (var4 >= this.pS) {
                     double var7;
                     var6 = (var7 = this.NI.nextDouble() - 0.015) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
                     if (var3) {
                        break label42;
                     }

                     if (var6 < 0) {
                        this.pS = var4 + this.NI.nextInt(20, 51);
                     }
                  }
               }

               var6 = var4;
            }

            var10001 = this;
         }

         if (var6 < var10001.pS) {
            this.Nw = true;
         }

         return;
      }

      this.pS = 0;
   }

   private boolean J(BlockPos var1) {
      int var3 = this.nl.player.tickCount;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (var1.equals(this.pV) ? 1 : 0);
      if (!var2) {
         if (var10000 == 0) {
            this.pV = var1.immutable();
            this.py = -1000000000;
            this.nV = zc.p(U(this.NI.nextDouble()), this.no.t());
         }

         var10000 = this.py;
      }

      if (!var2) {
         if (var10000 == -1000000000) {
            if (qt.I(var1, this.d()) == null) {
               return false;
            }

            this.py = var3;
         }

         if (var2) {
            return (var3 != 0);
         }

         var10000 = var3 - this.py;
      }

      return var10000 >= this.nV;
   }

   public static int U(double var0) {
      return (int)Math.min(6.0, Math.floor(-Math.log(1.0 - Math.min(var0, 0.999999)) * 1.3));
   }

   private boolean k(BlockPos var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      BlockPos var10000 = this.o;
      if (!var2) {
         if (this.o == null) {
            return true;
         }

         var10000 = var1;
      }

      if (!var2) {
         if (!var10000.equals(this.o)) {
            return true;
         }

         var10000 = var1;
      }

      BlockHitResult var3 = qt.I(var10000, this.d());
      BlockHitResult var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      return var4.getDirection() == this.n3;
   }

   private int G$I() {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      BlockState var2 = Blocks.STONE.defaultBlockState();
      int var3 = this.G(var2, this.T$I());
      boolean var1 = (var10000 != 0);
      var10000 = var3;
      if (!var1) {
         if (var3 < 0) {
            return -1;
         }

         var10000 = (this.nl.player.getInventory().getItem(var3).isCorrectToolForDrops(var2) ? 1 : 0);
      }

      if (var1) {
         return var10000;
      } else {
         return var10000 != 0 ? var3 : -1;
      }
   }

   private int P(BlockState var1, int var2) {
      ArrayList var13 = null;
      boolean var3;
      int var4;
      Inventory var5;
      int var11;
      label93: {
         var4 = this.G$I();
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         var5 = this.nl.player.getInventory();
         var3 = var10000;
         var11 = var4;
         if (!var3) {
            if (var4 >= 0) {
               var11 = var4;
               break label93;
            }

            var11 = var2;
         }

         if (!var3) {
            var11 = var11 >= 0 ? var2 : var5.getSelectedSlot();
         }
      }

      int var6 = var11;
      var11 = (Boolean)this.pp.getValue();
      if (!var3) {
         if (var11 != 0) {
            ArrayList var7 = new ArrayList(9);
            int var8 = 0;

            while (true) {
               if (var8 < 9) {
                  var13 = var7;
                  if (var3) {
                     break;
                  }

                  var7.add(var5.getItem(var8));
                  var8++;
                  if (!var3) {
                     continue;
                  }
               }

               var13 = var7;
               break;
            }

            int var10004 = var4;
            if (!var3) {
               var10004 = var4 < 0 ? 1 : 0;
            }

            var8 = U(var13, var1, var2, var6, (var10004 != 0), this.R$I());
            int var9 = var5.getSelectedSlot();
            var11 = var9;
            if (!var3) {
               if (var9 != var8) {
                  if (var3) {
                     return var9;
                  }

                  if (var9 >= 0) {
                     if (var3) {
                        return var9;
                     }

                     if (var9 < 9) {
                        ItemStack var10001;
                        ItemStack var10002;
                        label65: {
                           label98: {
                              var10001 = (ItemStack)var7.get(var9);
                              var10002 = (ItemStack)var7.get(var8);
                              var10004 = var9;
                              if (!var3) {
                                 if (var9 != var2) {
                                    break label98;
                                 }

                                 var10004 = var4;
                              }

                              if (var3) {
                                 break label65;
                              }

                              if (var10004 >= 0) {
                                 var10004 = 1;
                                 break label65;
                              }
                           }

                           var10004 = 0;
                        }

                        byte var16 = (byte)((byte)(this.i(var10001, var10002, var1, (var10004 != 0)) ? 1 : 0) ? 1 : 0);
                        if (var3) {
                           return var16;
                        }

                        if (var16 != 0) {
                           return var9;
                        }
                     }
                  }
               }

               var11 = var8;
            }

            return var11;
         }

         var11 = var6;
      }

      return var11;
   }

   private boolean i(ItemStack var1, ItemStack var2, BlockState var3, boolean var4) {
      boolean var5 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (var1.isEmpty() ? 1 : 0);
      if (!var5) {
         if ((var10000 == 0)) {
            var10000 = (var1.isDamageableItem() ? 1 : 0);
            if (var5) {
               return var10000;
            }

            if (var10000 != 0) {
               if (var5) {
                  return var4;
               }

               if (!var4) {
                  var10000 = (var1.is(ItemTags.SWORDS) ? 1 : 0);
                  if (var5) {
                     return var10000;
                  }

                  label56:
                  if ((var10000 == 0)) {
                     ItemStack var8 = var1;
                     if (!var5) {
                        if (com.larpclient.loader.features.q0.u.L(var1) <= this.R()) {
                           break label56;
                        }

                        var8 = var1;
                     }

                     com.larpclient.loader.features.q0.e.i var6 = com.larpclient.loader.features.q0.e.v(var8, var3, true);
                     com.larpclient.loader.features.q0.e.i var7 = com.larpclient.loader.features.q0.e.v(var2, var3, true);
                     com.larpclient.loader.features.q0.e.i var9 = var6;
                     if (!var5) {
                        if (!var6.usable()) {
                           return false;
                        }

                        var9 = var6;
                     }

                     if (!var5) {
                        if (var9.harvest() != var7.harvest()) {
                           return false;
                        }

                        var9 = var6;
                     }

                     double var11;
                     var10000 = (var11 = var9.speed() - var7.speed()) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
                     if (var5) {
                        return (var10000 != 0);
                     }

                     if (var10000 >= 0) {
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

   public static int U(List<ItemStack> var0, BlockState var1, int var2, int var3, boolean var4, int var5) {
      ArrayList var7 = new ArrayList(var0.size());
      int var8 = 0;
      boolean var6 = com.larpclient.loader.features.q0.a.bP;

      int var10000;
      while (true) {
         if (var8 < var0.size()) {
            ItemStack var9 = (ItemStack)var0.get(var8);
            com.larpclient.loader.features.q0.e.i var10 = com.larpclient.loader.features.q0.e.v(var9, var1, true);
            var10000 = var8;
            if (var6) {
               break;
            }

            label38:
            if (!var6) {
               label43:
               if (var8 != var3) {
                  label76: {
                     ItemStack var12 = var9;
                     if (!var6) {
                        if (var9.isEmpty()) {
                           break label76;
                        }

                        var12 = var9;
                     }

                     var10000 = (var12.is(ItemTags.SWORDS) ? 1 : 0);
                     if (!var6) {
                        if (var10000 != 0) {
                           break label76;
                        }

                        var10000 = var8;
                     }

                     label56:
                     if (!var6) {
                        if (var10000 == var2) {
                           var10000 = (var4 ? 1 : 0);
                           if (var6) {
                              break label56;
                           }

                           if (var4 == false) {
                              break label76;
                           }
                        }

                        var10000 = (com.larpclient.loader.features.q0.u.L(var9) ? 1 : 0);
                     }

                     if (var6) {
                        break label38;
                     }

                     if (var10000 > var5) {
                        break label43;
                     }
                  }

                  var10000 = 0;
                  break label38;
               }

               var10000 = 1;
            }

            int var11 = var10000;
            var7.add(var11 != 0 ? var10 : new com.larpclient.loader.features.q0.e.i(var10.speed(), var10.harvest(), false));
            var8++;
            if (!var6) {
               continue;
            }
         }

         var10000 = com.larpclient.loader.features.q0.e.F(var7, var3);
         break;
      }

      return var10000;
   }

   private int R$I() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      Object var10000 = (Boolean)this.Nu.getValue();
      if (!var1) {
         if (!var10000) {
            return 1;
         }

         var10000 = this.m8.getValue();
      }

      return ((Double)var10000).intValue();
   }

   private boolean z(int var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = var1;
      c var10001 = this;
      if (!var2) {
         if (var1 == this.T()) {
            return false;
         }

         var10000 = var1;
         if (var2) {
            return (var1 != 0);
         }

         var10001 = this;
      }

      return var10000 != var10001.G();
   }

   private boolean x$Z() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.T$I() < 0) {
            return false;
         }

         var10000 = this;
      }

      int var2 = var10000.G$I();
      return (boolean)(var1 ? (var2 != 0) : var2 < 0);
   }

   private boolean I$Z() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      i var10000 = this.nP;
      String var10001 = a(-973, 31094);
      if (!var1) {
         if (var10000.b(var10001)) {
            return true;
         }

         var10000 = this.nP;
         var10001 = a(-966, 23420);
      }

      boolean var2 = var10000.b(var10001);
      if (!var1) {
         if (var2) {
            return false;
         }

         var2 = Boolean.FALSE.equals(this.NK);
      }

      if (!var1) {
         var2 = !var2;
      }

      return var2;
   }

   private void c$V() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.NZ) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.nP.b(a(-977, -16687))) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.NK != null) {
            return;
         }

         this.NZ = true;
         this.K(a(-968, 17544));
         var10000 = this;
      }

      gw.C(var10000.G(), a(-979, 6427), new Object[0]);
   }

   private void g$V(BlockPos var1) {
      net.minecraft.core.BlockPos var13 = null;
      boolean var2;
      Direction var10;
      label76: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         BlockHitResult var3 = qt.I(var1, this.d());
         var2 = var10000;
         BlockHitResult var9 = var3;
         if (!var2) {
            if (var3 == null) {
               var10 = Direction.UP;
               break label76;
            }

            var9 = var3;
         }

         var10 = var9.getDirection();
      }

      Direction var4 = var10;
      this.t = var1;
      this.ND.clear();
      Axis var5 = var4.getAxis();
      int var6 = -1;

      while (var6 <= 1) {
         int var7 = -1;

         while (true) {
            if (var7 <= 1) {
               if (var2) {
                  break;
               }

               label61: {
                  label81: {
                     label59: {
                        int var11 = var6;
                        if (!var2) {
                           if (var6 != 0) {
                              break label59;
                           }

                           var11 = var7;
                        }

                        if (var11 == 0) {
                           break label81;
                        }
                     }

                     label51: {
                        Axis var12 = var5;
                        if (!var2) {
                           if (var5 == Axis.X) {
                              var13 = var1.offset(0, var6, var7);
                              break label51;
                           }

                           var12 = var5;
                        }

                        var13 = var12 == Axis.Y ? var1.offset(var6, 0, var7) : var1.offset(var6, var7, 0);
                     }

                     BlockPos var8 = var13;
                     if (var2) {
                        break label61;
                     }

                     if (qt.D(var8)) {
                        this.ND.put(var8.immutable(), this.nl.level.getBlockState(var8));
                     }
                  }

                  var7++;
               }

               if (!var2) {
                  continue;
               }
            }

            var6++;
            break;
         }

         if (var2) {
            break;
         }
      }

      this.p5 = 0;
      this.mc.clear();
      gw.a(this.G(), a(-875, -15047), new Object[]{var1.toShortString(), var4, this.ND.size()});
   }

   private void q$V() {
      int var10 = 0;
      int var11 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.t == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.ND.isEmpty()) {
            this.t = null;
            return;
         }

         var10000 = this;
      }

      int var7 = var10000.p5;
      if (!var1) {
         if (var10000.p5 == 0) {
            var10000 = this;
            if (!var1) {
               if (qt.D(this.t)) {
                  return;
               }

               var10000 = this;
            }

            var10000.p5 = this.nl.player.tickCount + 10;
         }

         var7 = 0;
      }

      int var2 = var7;
      int var3 = 0;
      Iterator var4 = this.ND.keySet().iterator();

      label129: {
         while (true) {
            if (var4.hasNext()) {
               BlockPos var5 = (BlockPos)var4.next();
               if (!var1) {
                  if (var1) {
                     break;
                  }

                  if (this.mc.contains(var5)) {
                     continue;
                  }

                  var3++;
               }

               if (this.nl.level.getBlockState(var5).isAir()) {
                  var2++;
               }

               if (!var1) {
                  continue;
               }
            }

            int var9 = var3;
            if (!var1) {
               if (var3 <= 0) {
                  break;
               }

               var10 = var2;
               if (var1) {
                  break label129;
               }

               var9 = var2 * 2;
            }

            if (var9 >= var3) {
               var10 = 1;
               break label129;
            }
            break;
         }

         var10 = 0;
      }

      int var6 = var10;
      var11 = var6;
      label105:
      if (!var1) {
         if (var6 == 0) {
            var11 = var3;
            if (var1) {
               break label105;
            }

            if (var3 != 0) {
               var11 = this.nl.player.tickCount;
               if (var1) {
                  break label105;
               }

               if (this.nl.player.tickCount < this.p5) {
                  return;
               }
            }
         }

         var11 = var6;
      }

      label138: {
         if (!var1) {
            if (var11 != 0) {
               this.NK = true;
               this.nT = 0;
               gw.C(this.G(), a(-776, -397), new Object[]{var2, var3});
               this.K(a(-805, -25190));
               if (!var1) {
                  break label138;
               }
            }

            var11 = var3;
         }

         label91: {
            label90: {
               if (!var1) {
                  if (var11 <= 0) {
                     break label90;
                  }

                  var10000 = this;
                  if (var1) {
                     break label91;
                  }

                  var11 = ++this.nT;
               }

               if (var11 >= 3) {
                  this.NK = false;
                  gw.C(this.G(), a(-944, -22501), new Object[]{3, var2, var3});
                  this.K(a(-921, -10259));
                  this.b = true;
                  this.Ne.removeAll(this.mS);
                  this.U.keySet().removeAll(this.mS);
                  this.mS.clear();
                  this.N6.clear();
                  if (!var1) {
                     break label138;
                  }
               }
            }

            var10000 = this;
         }

         gw.C(var10000.G(), a(-876, 15803), new Object[]{var2, var3});
      }

      this.t = null;
      this.ND.clear();
      this.mc.clear();
   }

   private boolean s(BlockPos var1, Direction var2) {
      net.minecraft.core.BlockPos var9 = null;
      Axis var4 = var2.getAxis();
      int var5 = -1;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;

      byte var10000;
      while (true) {
         if (var5 <= 1) {
            var10000 = -1;
            if (var3) {
               break;
            }

            int var6 = -1;

            label57: {
               while (var6 <= 1) {
                  if (var3) {
                     break label57;
                  }

                  label43: {
                     Axis var8 = var4;
                     if (!var3) {
                        if (var4 == Axis.X) {
                           var9 = var1.offset(0, var5, var6);
                           break label43;
                        }

                        var8 = var4;
                     }

                     var9 = var8 == Axis.Y ? var1.offset(var5, 0, var6) : var1.offset(var5, var6, 0);
                  }

                  BlockPos var7 = var9;
                  if (!var3) {
                     if (!this.M(var7)) {
                        boolean var10 = qt.D(var7);
                        if (var3) {
                           return var10;
                        }

                        if (var10) {
                           return false;
                        }
                     }

                     var6++;
                  }

                  if (var3) {
                     break;
                  }
               }

               var5++;
            }

            if (!var3) {
               continue;
            }
         }

         var10000 = 1;
         break;
      }

      return (var10000 != 0);
   }

   private boolean M(BlockPos var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (!this.P.u().contains(var1.getX(), var1.getY(), var1.getZ())) {
            return false;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.nL == null) {
            return true;
         }

         var10000 = this;
      }

      boolean var3 = var10000.nL.contains(var1);
      return var2 ? var3 : var3;
   }

   private boolean q(BlockPos var1, BlockHitResult var2) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      if (var2 == null) {
         return false;
      }

      boolean var10000 = this.x$Z();
      if (!var3) {
         if (var10000) {
            var10000 = this.I$Z();
            if (var3) {
               return var10000;
            }

            label35:
            if (var10000) {
               c var4 = this;
               if (!var3) {
                  if (this.s(var1, var2.getDirection())) {
                     break label35;
                  }

                  var4 = this;
               }

               if (!var3) {
                  if (var4.P(this.nl.level.getBlockState(var1), this.T()) != this.T()) {
                     return true;
                  }

                  var4 = this;
               }

               var4.mS.add(var1.immutable());
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private int G(BlockState var1, int var2) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Inventory var4 = this.nl.player.getInventory();
      int var5 = -1;
      float var6 = -1.0F;
      int var7 = 0;
      boolean var3 = (var10000 != 0);

      while (true) {
         if (var7 < 9) {
            var10000 = var7;
            if (var3) {
               break;
            }

            label32: {
               if (var7 != var2) {
                  ItemStack var8 = var4.getItem(var7);
                  float var11 = var8.getDestroySpeed(var1);
                  byte var10001 = (byte)(var8.isCorrectToolForDrops(var1) ? 1 : 0);
                  if (!var3) {
                     var10001 = (byte)(var10001 != 0 ? 1000 : 0);
                  }

                  float var9 = var11 + var10001;
                  if (var3) {
                     break label32;
                  }

                  if (var9 > var6) {
                     var6 = var9;
                     var5 = var7;
                  }
               }

               var7++;
            }

            if (!var3) {
               continue;
            }
         }

         var10000 = var5;
         break;
      }

      return var10000;
   }

   private boolean H(com.larpclient.loader.features.q0.q.a var1) {

      boolean var12 = false;
      c var17 = null;
      c var19 = null;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (this.nj.isEmpty()) {
            return false;
         }

         var10000 = this;
      }

      double var3 = var10000.d();
      Vec3 var5 = this.nl.player.getEyePosition();
      int var6 = (this.Q() ? 1 : 0);
      Iterator var7 = this.nj.iterator();

      while (true) {
         if (var7.hasNext()) {
            BlockPos var8 = (BlockPos)var7.next();
            Object var13 = this.nl.level.getFluidState(var8);
            if (!var2) {
               var12 = var13.isEmpty();
               if (var2) {
                  break;
               }

               if (var12) {
                  continue;
               }

               var13 = this.n1.getOrDefault(var8, 0);
            }

            int var14 = (Integer)var13;
            if (!var2) {
               if (var14 >= 60) {
                  continue;
               }

               double var20;
               var14 = (var20 = var5.distanceToSqr(Vec3.atCenterOf(var8)) - var3 * var3) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
            }

            if (!var2) {
               if (var14 > 0) {
                  continue;
               }

               var14 = var6;
            }

            if (!var2) {
               if (var14 >= 0) {
                  Item var9 = this.nl.player.getInventory().getItem(var6).getItem();
                  BlockPos var10 = var8.immutable();
                  c var15 = this;
                  if (!var2) {
                     if (rj.S(this.l, var10, var9, var3, true, true) == null) {
                        continue;
                     }

                     var15 = this;
                  }

                  label128: {
                     boolean var16 = var15.O$Z("plug " + (this.nl.level.getFluidState(var10).is(FluidTags.LAVA) ? a(-877, 1343) : a(-998, -4115)));
                     if (!var2) {
                        if (var16) {
                           return true;
                        }

                        var17 = this;
                        if (var2) {
                           break label128;
                        }

                        var16 = this.D(var6);
                     }

                     if (!var16) {
                        this.Z("Taking out " + this.nl.player.getInventory().getItem(var6).getHoverName().getString() + " to plug a fluid");
                        return true;
                     }

                     var17 = this;
                  }

                  if (!var2) {
                     if (var17.nl.player.tickCount < this.mf) {
                        qt.P(this.l);
                        this.Z(a(-997, 30342));
                        return true;
                     }

                     var17 = this;
                  }

                  label130: {
                     byte var11 = rj.C(var17.l, var10, var9, var3, true, true, () -> {
                        boolean var2x = com.larpclient.loader.features.q0.a.bP;
                        c var10000x = this;
                        if (!var2x) {
                           if (this.nl.level.getFluidState(var10).isEmpty()) {
                              return false;
                           }

                           var10000x = this;
                        }

                        boolean var3x = var10000x.E();
                        return var2x ? var3x : !var3x;
                     }, () -> this.i(var10, var9, true), var2x -> {
                        boolean var10000x = com.larpclient.loader.features.q0.a.bP;
                        this.U(var10);
                        boolean var3x = var10000x;
                        String var4 = this.G();
                        String var10001 = a(-799, -6980);
                        Object[] var10002 = new Object[2];
                        Object[] var10003 = var10002;
                        byte var10004 = 0;
                        String var10005 = var10.toShortString();
                        if (!var3x) {
                           var10002[0] = var10005;
                           var10003 = var10002;
                           var10004 = 1;
                           var10005 = var2x ? a(-806, 18292) : a(-817, -13610);
                        }

                        var10003[var10004] = var10005;
                        gw.a(var4, var10001, var10002);
                     });
                     var14 = var11;
                     if (!var2) {
                        if (var11 == 0) {
                           continue;
                        }

                        var19 = this;
                        if (var2) {
                           break label130;
                        }

                        var14 = this.n1.merge(var10, 1, Integer::sum);
                     }

                     if (var14 == 1) {
                        gw.C(
                           this.G(),
                           a(-969, -19543),
                           new Object[]{this.nl.level.getFluidState(var10).is(FluidTags.LAVA) ? a(-848, -8597) : a(-853, 27949), var10.toShortString()}
                        );
                     }

                     qt.P(this.l);
                     var19 = this;
                  }

                  var19.Z(
                     "Plugging " + (this.nl.level.getFluidState(var10).is(FluidTags.LAVA) ? a(-848, -8597) : a(-853, 27949)) + " at " + var10.toShortString()
                  );
                  return true;
               }

               this.J(a(-963, 9117));
               var14 = 0;
            }

            return (var14 != 0);
         }

         var12 = false;
         break;
      }

      return var12;
   }

   private boolean D(int var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Inventory var3 = this.nl.player.getInventory();
      boolean var2 = (var10000 != 0);
      var10000 = var3.getSelectedSlot();
      if (!var2) {
         if (var10000 != var1) {
            qt.P(this.l);
            var3.setSelectedSlot(var1);
            this.n8 = var1;
            this.e = this.nl.player.tickCount;
            return false;
         }

         var10000 = this.n8;
      }

      if (!var2) {
         if (var10000 != var1) {
            this.n8 = var1;
            this.e = this.nl.player.tickCount;
         }

         if (var2) {
            return (this.nl.player.tickCount != 0);
         }

         var10000 = this.nl.player.tickCount - this.e;
      }

      return var10000 >= 3;
   }

   private float n$F() {
      CombatLocalPlayerAccessor var1 = (CombatLocalPlayerAccessor)this.nl.player;
      return (float)Math.hypot(Mth.wrapDegrees(this.nl.player.getYRot() - var1.larpYRotLast()), this.nl.player.getXRot() - var1.larpXRotLast());
   }

   private boolean i(BlockPos var1, Item var2, boolean var3) {
      c var10 = null;
      int var11 = 0;
      int var5 = this.nl.player.tickCount;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (var1.equals(this.pO) ? 1 : 0);
      if (!var4) {
         if (var10000 == 0) {
            this.pO = var1.immutable();
            this.S3 = 0;
            this.S0 = d(this.NI.nextDouble());
            this.mD = -1000000000;
         }

         var10000 = this.mD;
      }

      if (!var4) {
         if (var10000 != var5) {
            this.mD = var5;
            var10000 = (var3 ? 1 : 0);
            label82:
            if (!var4) {
               if (var3 != false) {
                  double var12;
                  var10000 = (var12 = this.nl.player.getDeltaMovement().horizontalDistanceSqr() - 4.0E-4) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
                  if (var4) {
                     break label82;
                  }

                  if (var10000 >= 0) {
                     var10000 = 0;
                     break label82;
                  }
               }

               var10000 = 1;
            }

            label74: {
               label73: {
                  label91: {
                     int var6 = var10000;
                     var10000 = var6;
                     if (!var4) {
                        if (var6 == 0) {
                           break label73;
                        }

                        var10 = this;
                        if (var4) {
                           break label91;
                        }

                        float var13;
                        var10000 = (var13 = this.n$F() - 1.5F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
                     }

                     if (var10000 > 0) {
                        break label73;
                     }

                     var10 = this;
                  }

                  if (rj.S(var10.l, var1, var2, this.d(), false, true) != null) {
                     var11 = 1;
                     break label74;
                  }
               }

               var11 = 0;
            }

            byte var7 = var11;
            byte var10001 = var7;
            if (!var4) {
               var10001 = (byte)(var7 != 0 ? this.S3 + 1 : 0);
            }

            this.S3 = var10001;
         }

         var10000 = this.S3;
      }

      if (!var4) {
         if (var10000 < this.S0) {
            return false;
         }

         var10000 = var5;
      }

      return (boolean)(var4 ? (var10000 != 0) : var10000 >= this.mf);
   }

   public static int d(double var0) {
      return 2 + (int)Math.round(4.0 * var0 * var0);
   }

   public static int e(double var0) {
      return 8 + (int)Math.round(8.0 * var0 * var0);
   }

   private void U(BlockPos var1) {
      int var2 = this.nl.player.tickCount;
      this.mf = var2 + e(this.NI.nextDouble());
      this.ng = var1.immutable();
      this.ms = var2 + 5;
      this.NV.merge(var1.immutable(), 1, Integer::sum);
      this.pO = null;
   }

   private boolean O$Z(String var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Screen var3 = this.nl.gui.screen();
      boolean var2 = var10000;
      if (var3 != null) {
         c var4 = this;
         if (!var2) {
            if (this.R$Z()) {
               var10000 = var3 instanceof AbstractContainerScreen;
               if (var2) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }

            var4 = this;
         }

         var4.Z("Waiting for the menu to close to " + var1);
         return true;
      } else {
         return false;
      }
   }

   private int Q$I() {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Inventory var2 = this.nl.player.getInventory();
      boolean var1 = (var10000 != 0);
      int var3 = this.T$I();
      int var4 = 0;

      while (true) {
         if (var4 < 9) {
            var10000 = var4;
            if (var1) {
               break;
            }

            label29: {
               if (var4 != var3) {
                  ItemStack var5 = var2.getItem(var4);
                  if (var1) {
                     break label29;
                  }

                  if (var5.getItem() instanceof BlockItem var6) {
                     if (var1) {
                        break label29;
                     }

                     if (s(var6)) {
                        return var4;
                     }
                  }
               }

               var4++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   public static boolean s(BlockItem var0) {
      boolean var1;
      net.minecraft.world.level.block.Block var2;
      BlockState var3;
      BlockState var5;
      label56: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         var2 = var0.getBlock();
         var1 = var10000;
         var3 = var2.defaultBlockState();
         boolean var4 = var2 instanceof FallingBlock;
         if (!var1) {
            if (var4) {
               return false;
            }

            var5 = var3;
            if (var1) {
               break label56;
            }

            var4 = var3.hasBlockEntity();
         }

         if (var4) {
            return false;
         }

         var5 = var3;
      }

      if (!var1) {
         if (var5.ignitedByLava()) {
            return false;
         }

         var5 = var3;
      }

      if (var5.isCollisionShapeFullBlock(EmptyBlockGetter.INSTANCE, BlockPos.ZERO)) {
         net.minecraft.world.level.block.Block var6 = var2;
         if (!var1) {
            if (var2 == Blocks.ICE) {
               return false;
            }

            var6 = var2;
         }

         if (!var1) {
            if (var6 == Blocks.TNT) {
               return false;
            }

            var6 = var2;
         }

         if (var6 != Blocks.MAGMA_BLOCK) {
            return true;
         }
      }

      return false;
   }

   private void J(String var1) {
      if (!var1.equals(this.X)) {
         this.X = var1;
         this.K(var1 + ".");
      }
   }

   private BlockPos r(com.larpclient.loader.features.q0.q.a var1) {
      c var24 = null;
      c var28 = null;
      boolean var2;
      label145: {
         var2 = com.larpclient.loader.features.q0.a.bP;
         c var10000 = this;
         if (!var2) {
            if (this.NB == this.nm) {
               break label145;
            }

            this.nr.clear();
            var10000 = this;
         }

         var10000.nm = this.NB;
      }

      BlockPos var3;
      BlockPos var4;
      double var5;
      double var7;
      double var9;
      int var22;
      label139: {
         label148: {
            var3 = null;
            var4 = null;
            var5 = 36.0;
            var7 = this.nl.player.getX();
            var9 = this.nl.player.getZ();
            c var21 = this;
            if (!var2) {
               if (this.b) {
                  break label148;
               }

               var21 = this;
            }

            var22 = var21.T$I();
            if (var2) {
               break label139;
            }

            if (var22 >= 0) {
               var22 = 1;
               break label139;
            }
         }

         var22 = 0;
      }

      int var11 = var22;
      Iterator var12 = this.pZ.iterator();

      while (true) {
         if (var12.hasNext()) {
            BlockPos var13 = (BlockPos)var12.next();
            double var14 = var13.getX() + 0.5 - var7;
            double var16 = var13.getZ() + 0.5 - var9;
            double var18 = var14 * var14 + var16 * var16;
            if (var2) {
               break;
            }

            BlockPos var10001;
            label151: {
               label152: {
                  if (var3 != null) {
                     double var31;
                     var22 = (var31 = var18 - var5) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
                     if (var2) {
                        break label152;
                     }

                     if (var22 >= 0) {
                        continue;
                     }
                  }

                  var24 = this;
                  var10001 = var13;
                  if (var2) {
                     break label151;
                  }

                  var22 = (this.H(var13, var1) ? 1 : 0);
               }

               if (var22 == 0) {
                  continue;
               }

               var24 = this;
               var10001 = var13;
            }

            byte var20;
            label112: {
               var20 = (byte)((byte)(var24.I(var10001) ? 1 : 0) ? 1 : 0);
               var22 = var20;
               if (!var2) {
                  if (var20 != 0) {
                     break label112;
                  }

                  var22 = var11;
               }

               if (var22 == 0) {
                  continue;
               }
            }

            label106: {
               BlockPos var26 = var3;
               if (!var2) {
                  if (var3 != null) {
                     break label106;
                  }

                  var26 = var13;
               }

               var3 = var26;
            }

            label153: {
               byte var27 = var20;
               if (!var2) {
                  if (var20 == 0) {
                     break label153;
                  }

                  double var32;
                  var27 = (byte)((var32 = var18 - var5) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1));
               }

               label154: {
                  if (!var2) {
                     if (var27 >= 0) {
                        break label153;
                     }

                     var28 = this;
                     if (var2) {
                        break label154;
                     }

                     var27 = (byte)(this.nr.contains(var13) ? 1 : 0);
                  }

                  if (var27 != 0) {
                     break label153;
                  }

                  var28 = this;
               }

               if (var28.t(var13)) {
                  var5 = var18;
                  var4 = var13;
               }
            }

            if (!var2) {
               continue;
            }
         }

         BlockPos var30;
         label77: {
            label156: {
               var30 = var4;
               if (!var2) {
                  if (var4 == null) {
                     break label156;
                  }

                  var30 = var4;
               }

               if (var2) {
                  break label77;
               }

               if (!var30.equals(var3)) {
                  var30 = var4;
                  break label77;
               }
            }

            var30 = null;
         }

         this.T = var30;
         break;
      }

      BlockPos var29 = var4;
      if (!var2) {
         var29 = var4 != null ? var4 : var3;
      }

      return var29;
   }

   private boolean t(BlockPos var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Direction[] var3 = Direction.values();
      boolean var2 = var10000;
      int var4 = var3.length;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            Direction var6 = var3[var5];
            BlockPos var7 = var1.relative(var6);
            if (!var2) {
               var10000 = this.nl.level.getBlockState(var7).getCollisionShape(this.nl.level, var7).isEmpty();
               if (var2) {
                  break;
               }

               if (var10000) {
                  return true;
               }

               var5++;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   private void X(BlockPos var1, com.larpclient.loader.features.q0.q.a var2) {
      boolean var10 = false;
      List var14 = null;
      boolean var16 = false;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var3) {
         if (!this.v(var1, var2)) {
            this.M(var1, a(-798, -10711));
            this.M(var1, var2, a(-800, 31678));
            this.j();
            return;
         }

         var10000 = this;
      }

      label226: {
         label230: {
            if (!var3) {
               if (var10000.b) {
                  break label230;
               }

               var10000 = this;
            }

            if (!var3) {
               if (var10000.T() < 0) {
                  break label230;
               }

               var10000 = this;
            }

            var10 = var10000.I(var1);
            if (var3) {
               break label226;
            }

            if (!var10) {
               var10 = true;
               break label226;
            }
         }

         var10 = false;
      }

      boolean var4 = var10;
      BlockPos var11;
      if (var4) {
         int var10001 = this.P.g(var1.getX(), var1.getZ(), this.So);
         byte var10002 = (byte)(this.P.k() ? 1 : 0);
         if (!var3) {
            var10002 = (byte)(var10002 != 0 ? var1.getX() : var1.getZ());
         }

         var11 = this.d(var10001, var10002, var2);
      } else {
         var11 = var1;
      }

      label209: {
         label231: {
            BlockPos var5;
            List var6;
            label207: {
               label206: {
                  label232: {
                     label204: {
                        var5 = var11;
                        if (!var3) {
                           if (var5.equals(this.Nv)) {
                              var10000 = this;
                              if (var3) {
                                 break label204;
                              }

                              if (this.nl.player.tickCount - this.nA <= 40) {
                                 var10000 = this;
                                 if (var3) {
                                    break label231;
                                 }

                                 if (!this.H.isEmpty()) {
                                    break label232;
                                 }

                                 var10000 = this;
                                 if (var3) {
                                    break label231;
                                 }

                                 if (this.nv != 0) {
                                    break label232;
                                 }
                              }
                           }

                           this.Nv = var5;
                           this.nA = this.nl.player.tickCount;
                        }

                        var10000 = this;
                     }

                     label195: {
                        label234: {
                           label235: {
                              var6 = var10000.V(var2.bottom(), var4 ? this.q(var5) : this.T(var5, var2));
                              var14 = var6;
                              if (!var3) {
                                 if (var6 == null) {
                                    break label235;
                                 }

                                 var14 = var6;
                              }

                              if (var3) {
                                 break label195;
                              }

                              if (!var14.isEmpty()) {
                                 break label234;
                              }
                           }

                           boolean var15 = var1.equals(this.T);
                           if (var3) {
                              break label209;
                           }

                           if (var15) {
                              this.nr.add(var1.immutable());
                              break label209;
                           }
                        }

                        var14 = var6;
                     }

                     if (!var3) {
                        if (var14 == null) {
                           break label206;
                        }

                        var14 = var6;
                     }

                     var16 = var14.isEmpty();
                     if (var3) {
                        break label207;
                     }

                     if (var16) {
                        break label206;
                     }

                     this.H = var6;
                     this.nv = 0;
                     this.pS = 0;
                     this.E(var2, var5);
                     gw.a(this.G(), a(-902, -26624), new Object[]{this.H.size(), var5.toShortString()});
                  }

                  var10000 = this;
                  break label231;
               }

               var16 = var4;
            }

            BlockPos var7;
            label156: {
               label243: {
                  label237: {
                     if (!var3) {
                        if (!var16) {
                           break label237;
                        }

                        this.n_.add(this.M(var1.getX(), var1.getZ()));
                     }

                     String var17 = this.G();
                     String var23 = a(-1000, 16012);
                     Object[] var25 = new Object[2];
                     Object[] var10003 = var25;
                     byte var10004 = 0;
                     String var10005 = var5.toShortString();
                     if (!var3) {
                        var25[0] = var10005;
                        var10003 = var25;
                        var10004 = 1;
                        var10005 = var6 == null ? a(-878, -9998) : a(-961, 6060);
                     }

                     var10003[var10004] = var10005;
                     gw.a(var17, var23, var25);
                     if (!var3) {
                        break label243;
                     }
                  }

                  List var18 = var6;
                  if (!var3) {
                     label145:
                     if (var6 != null) {
                        BlockPos var8 = this.X(this.nl.player.getEyePosition(), var1, this.d());
                        BlockPos var19 = var8;
                        if (!var3) {
                           if (!(var8 instanceof BlockPos)) {
                              break label145;
                           }

                           var19 = var8;
                        }

                        var7 = var19;
                        var10000 = this;
                        BlockPos var24 = var7;
                        if (!var3) {
                           if (!this.H(var7, var2)) {
                              break label145;
                           }

                           var10000 = this;
                           if (var3) {
                              break label156;
                           }

                           var24 = var7;
                        }

                        if (var10000.q(var24, qt.o(this.l, var7, this.d()))) {
                           this.j();
                           this.O(var7);
                           this.No = false;
                           var10000 = this;
                           break label156;
                        }
                     }

                     var18 = var6;
                  }

                  if (!var3) {
                     label123:
                     if (var18 != null) {
                        var10000 = this;
                        if (!var3) {
                           if (!this.mS.contains(var1)) {
                              break label123;
                           }

                           var10000 = this;
                        }

                        var10000.c();
                     }

                     var18 = var6;
                  }

                  String var9 = var18 == null ? a(-800, 31678) : (this.mS.contains(var1) ? a(-883, -24973) : a(-924, 17747));
                  var10000 = this;
                  if (!var3) {
                     this.M(var1, var9);
                     if (this.x() >= 2) {
                        this.M(var1, var2, var9);
                     }

                     var10000 = this;
                  }

                  var10000.p8++;
               }

               this.j();
               return;
            }

            var10000.D(var7, false);
            return;
         }

         var10000.n$V(var2);
         return;
      }

      this.T = null;
      this.j();
   }

   private void E(com.larpclient.loader.features.q0.q.a var1, BlockPos var2) {
      boolean var10 = false;
      boolean var3;
      com.larpclient.loader.features.q0.l.q var4;
      com.larpclient.loader.features.q0.l.q var9;
      label56: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         var4 = this.H.getLast();
         var3 = var10000;
         var9 = this;
         if (!var3) {
            if (this.pL.isEmpty()) {
               var9 = null;
               break label56;
            }

            var9 = this.pL.getLast();
         }

         var9 = var9;
      }

      label50: {
         label59: {
            com.larpclient.loader.features.q0.l.q var5 = var9;
            var10 = var2.equals(this.nu);
            if (!var3) {
               if (!var10) {
                  break label59;
               }

               var10 = var4.equals(var5);
            }

            if (var3) {
               break label50;
            }

            if (var10) {
               var10 = true;
               break label50;
            }
         }

         var10 = false;
      }

      boolean var6 = var10;
      this.pL = this.H;
      this.nu = var2;
      boolean var11 = var6;
      if (!var3) {
         if (var6) {
            return;
         }

         var11 = com.larpclient.loader.features.q0.s.v(var4.x(), var1.bottom(), var4.z());
      }

      boolean var7 = var11;
      this.nM = var7 ? 0.0 : (this.NI.nextDouble() * 2.0 - 1.0) * 0.18;
      this.NJ = var7 ? 0.0 : (this.NI.nextDouble() * 2.0 - 1.0) * 0.18;
      this.K = var7 ? 0.245 : 0.15 + this.NI.nextDouble() * 0.15;
      this.NT = 0.35 + this.NI.nextDouble() * 0.65;
      this.mR = this.NI.nextDouble() * Math.PI * 2.0;
      this.C();
   }

   private void C() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.NO = 3.0 + this.NI.nextDouble() * 4.0;
      boolean var1 = var10000;
      double var2;
      int var10001 = (var2 = this.NI.nextDouble() - 0.2) == 0.0 ? 0 : (var2 < 0.0 ? -1 : 1);
      if (!var1) {
         var10001 = var10001 >= 0 ? 1 : 0;
      }

      this.nq = (var10001 != 0);
   }

   private Vec3 S(int var1, double var2) {
      com.larpclient.loader.features.q0.l.q var5;
      int var7;
      label26: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         var5 = this.H.get(var1);
         boolean var4 = var10000;
         if (this.H == this.pL) {
            var7 = var1;
            if (var4) {
               break label26;
            }

            if (var1 == this.H.size() - 1) {
               var7 = 1;
               break label26;
            }
         }

         var7 = 0;
      }

      int var6 = var7;
      return new Vec3(var5.x() + 0.5 + (var6 != 0 ? this.nM : 0.0), var2, var5.z() + 0.5 + (var6 != 0 ? this.NJ : 0.0));
   }

   public static boolean M(Vec3 var0, Vec3 var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      double var3 = Math.hypot(var0.x, var0.z);
      boolean var2 = (var10000 != 0);
      double var5 = Math.hypot(var1.x, var1.z);
      double var10;
      var10000 = (var10 = var3 - 1.0E-6) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      if (!var2) {
         label28:
         if (var10000 >= 0) {
            double var8 = var5;
            double var10001 = 1.0E-6;
            if (!var2) {
               if (var5 < 1.0E-6) {
                  break label28;
               }

               var8 = (var0.x * var1.x + var0.z * var1.z) / (var3 * var5);
               var10001 = z;
            }

            double var11;
            var10000 = (var11 = var8 - var10001) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
            if (!var2) {
               var10000 = var10000 >= 0 ? 1 : 0;
            }

            return (var10000 != 0);
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public void beforePositionCorrection(LocalPlayer var1) {
      c var2 = this;
      if (var2.P != null && var1 == var2.pQ) {
         var2.NF = var1.position();
         var2.C = var1.getDeltaMovement().horizontalDistance();
      }
   }

   public void onPositionCorrection(LocalPlayer var1) {
      double var9 = 0;
      int var10 = 0;
      c var3 = this;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      if (var3.P != null && var1 == var3.pQ) {
         c var10000 = var3;
         if (!var2) {
            if (!var3.Q()) {
               return;
            }

            var10000 = var3;
         }

         label64: {
            Vec3 var4 = var10000.NF;
            var3.NF = null;
            Vec3 var8 = var4;
            if (!var2) {
               if (var4 == null) {
                  var9 = -1.0;
                  break label64;
               }

               var8 = var4;
            }

            var9 = var8.distanceTo(var1.position());
         }

         double var5;
         var5 = var9;
         double var13;
         var10 = (var13 = var5 - 0.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
         label58:
         if (!var2) {
            if (var10 >= 0) {
               double var14;
               var10 = (var14 = var5 - 0.001) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
               if (var2) {
                  break label58;
               }

               if (var10 < 0) {
                  return;
               }
            }

            var10 = ++var3.ml;
         }

         int var7;
         label51: {
            var7 = var10;
            int var11 = var7;
            if (!var2) {
               if (var7 <= 30) {
                  break label51;
               }

               var11 = var7 % 10;
            }

            if (var11 != 0) {
               return;
            }
         }

         String var12 = var3.G();
         String var10001 = a(-824, -10062);
         Object[] var10002 = new Object[]{
            var5 > 16.0 ? a(-1019, -29052) : a(-911, 27911),
            var5 < 0.0 ? "?" : String.format(Locale.ROOT, a(-778, -17491), var5),
            null,
            null,
            null,
            null,
            null,
            null,
            null
         };
         Object[] var10003 = var10002;
         byte var10004 = 2;
         int var10005 = var7;
         if (!var2) {
            var10002[2] = var7;
            var10002[3] = var3.w();
            var10003 = var10002;
            var10004 = 4;
            var10005 = var3.n9.lengthSqr() > 1.0E-6 ? 1 : 0;
         }

         var10003[var10004] = Boolean.valueOf((var10005 != 0));
         var10002[5] = var1.isSprinting();
         var10002[6] = var1.isShiftKeyDown();
         var10002[7] = var1.onGround();
         var10002[8] = String.format(Locale.ROOT, a(-784, -32097), var3.C);
         gw.C(var12, var10001, var10002);
      }
   }

   private f T(BlockPos var1, com.larpclient.loader.features.q0.q.a var2) {
      double var3 = this.d() - 0.4;
      Vec3 var5 = Vec3.atCenterOf(var1);
      double var6 = var2.bottom() + this.nl.player.getEyeHeight();
      return (var6x, var7) -> {
         double var9 = var6x + 0.5 - var5.x;
         boolean var8 = com.larpclient.loader.features.q0.a.bP;
         double var11 = var7 + 0.5 - var5.z;
         double var13 = var6 - var5.y;
         double var15;
         int var10000 = (var15 = var9 * var9 + var13 * var13 + var11 * var11 - var3 * var3) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
         if (!var8) {
            if (var10000 > 0) {
               return false;
            }

            var10000 = var6x;
         }

         if (!var8) {
            if (var10000 == var1.getX()) {
               if (var8) {
                  return (boolean)(var8 ? var7 : var7 != 0);
               }

               if (var7 == var1.getZ()) {
                  return false;
               }
            }

            var10000 = (qt.J(new Vec3(var6x + 0.5, var6, var7 + 0.5), var1, var3) ? 1 : 0);
         }

         return (boolean)(var8 ? (var10000 != 0) : var10000 != 0);
      };
   }

   private f q(BlockPos var1) {
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var3 = this.P.g(var1.getX(), var1.getZ(), this.So);
      boolean var2 = (var10000 != 0);
      int var4 = this.P.b(var3, this.So);
      int var5 = this.P.L(var3, this.So);
      var10000 = (byte)(this.P.k() ? 1 : 0);
      if (!var2) {
         var10000 = (byte)(var10000 != 0 ? var1.getX() : var1.getZ());
      }

      byte var6 = var10000;
      int var7 = Math.max(1, (int)Math.floor(this.d() - 0.5));
      Direction var8 = this.p(var3);
      double var9 = var1.getY() - 1 + this.nl.player.getEyeHeight();
      double var11 = this.d() - 0.4;
      Vec3 var13 = Vec3.atCenterOf(var1);
      return (var12, var13x) -> {
         boolean var14x = com.larpclient.loader.features.q0.a.bP;
         int var10000x = (this.P.k() ? 1 : 0);
         if (!var14x) {
            var10000x = var10000x != 0 ? var13x : var12;
         }

         byte var15 = (byte)var10000x;
         var10000x = (this.P.k() ? 1 : 0);
         if (!var14x) {
            var10000x = (byte)(var10000x != 0 ? var12 : var13x);
         }

         byte var16 = var10000x;
         int var17 = (var6 - var16) * var4;
         var10000x = var17;
         if (!var14x) {
            label89:
            if (var17 >= 1) {
               var10000x = var17;
               if (!var14x) {
                  if (var17 > var7) {
                     break label89;
                  }

                  var10000x = var15;
               }

               if (!var14x) {
                  if (var10000x == var5) {
                     return true;
                  }

                  if (var14x) {
                     return (var15 != 0);
                  }

                  var10000x = Math.abs(var15 - var5);
               }

               if (var10000x == 1) {
                  if (var14x) {
                     return (var17 != 0);
                  }

                  if (var17 >= 2) {
                     Vec3 var18 = new Vec3(var12 + 0.5, var9, var13x + 0.5);
                     double var27;
                     var10000x = (var27 = var18.distanceToSqr(var13) - var11 * var11) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
                     if (!var14x) {
                        if (var10000x <= 0) {
                           BlockHitResult var19 = this.nl.level.clip(new ClipContext(var18, var13, Block.OUTLINE, Fluid.NONE, this.nl.player));
                           BlockHitResult var25 = var19;
                           if (!var14x) {
                              if (var19.getType() != Type.BLOCK) {
                                 return false;
                              }

                              var25 = var19;
                           }

                           if (!var14x) {
                              if (!var25.getBlockPos().equals(var1)) {
                                 return false;
                              }

                              var25 = var19;
                           }

                           if (var25.getDirection() == var8) {
                              return true;
                           }

                           return false;
                        }

                        var10000x = 0;
                     }

                     return (var10000x != 0);
                  }
               }

               return false;
            }

            var10000x = 0;
         }

         return (var10000x != 0);
      };
   }

   private boolean M$Z() {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      q.m var2 = this.P.u();
      BlockPos var3 = this.p$BlockPos();
      byte var4 = 3;
      int var5 = var3.getX() >> 4;
      boolean var1 = (var10000 != 0);
      int var6 = var3.getZ() >> 4;
      int var7 = Math.max(var2.minX() - 2 >> 4, var5 - var4);
      int var8 = Math.min(var2.maxX() + 2 >> 4, var5 + var4);
      int var9 = Math.max(var2.minZ() - 2 >> 4, var6 - var4);
      int var10 = Math.min(var2.maxZ() + 2 >> 4, var6 + var4);
      int var11 = var7;

      while (true) {
         if (var11 <= var8) {
            var10000 = var9;
            if (var1) {
               break;
            }

            int var12 = var9;

            label37: {
               while (var12 <= var10) {
                  if (var1) {
                     break label37;
                  }

                  boolean var14 = this.nl.level.getChunkSource().hasChunk(var11, var12);
                  if (var1) {
                     return var14;
                  }

                  if (!var14) {
                     return false;
                  }

                  var12++;
                  if (var1) {
                     break;
                  }
               }

               var11++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = 1;
         break;
      }

      return (var10000 != 0);
   }

   private List<com.larpclient.loader.features.q0.l.q> V(int param1, f param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/loader/features/q0/a.bP Z
      // 03: aload 0
      // 04: getfield com/larpclient/loader/features/q0/c.P Lcom/larpclient/loader/features/q0/q;
      // 07: invokevirtual com/larpclient/loader/features/q0/q.u ()Lcom/larpclient/loader/features/q0/q$m;
      // 0a: astore 4
      // 0c: aload 0
      // 0d: invokevirtual com/larpclient/loader/features/q0/c.p ()Lnet/minecraft/core/BlockPos;
      // 10: astore 5
      // 12: istore 3
      // 13: new com/larpclient/loader/features/q0/l$w
      // 16: dup
      // 17: aload 4
      // 19: invokevirtual com/larpclient/loader/features/q0/q$m.minX ()I
      // 1c: aload 5
      // 1e: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // 21: invokestatic java/lang/Math.min (II)I
      // 24: bipush 2
      // 25: isub
      // 26: aload 4
      // 28: invokevirtual com/larpclient/loader/features/q0/q$m.minZ ()I
      // 2b: aload 5
      // 2d: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // 30: invokestatic java/lang/Math.min (II)I
      // 33: bipush 2
      // 34: isub
      // 35: aload 4
      // 37: invokevirtual com/larpclient/loader/features/q0/q$m.maxX ()I
      // 3a: aload 5
      // 3c: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // 3f: invokestatic java/lang/Math.max (II)I
      // 42: bipush 2
      // 43: iadd
      // 44: aload 4
      // 46: invokevirtual com/larpclient/loader/features/q0/q$m.maxZ ()I
      // 49: aload 5
      // 4b: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // 4e: invokestatic java/lang/Math.max (II)I
      // 51: bipush 2
      // 52: iadd
      // 53: invokespecial com/larpclient/loader/features/q0/l$w.<init> (IIII)V
      // 56: astore 6
      // 58: aload 0
      // 59: bipush 0
      // 5a: putfield com/larpclient/loader/features/q0/c.s Z
      // 5d: aload 0
      // 5e: iload 1
      // 5f: aload 5
      // 61: invokedynamic E (Lcom/larpclient/loader/features/q0/c;ILnet/minecraft/core/BlockPos;)Lcom/larpclient/loader/features/q0/l$o; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (II)Z, com/larpclient/loader/features/q0/c.k (ILnet/minecraft/core/BlockPos;II)Z, (II)Z ]
      // 66: aload 5
      // 68: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // 6b: aload 5
      // 6d: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // 70: aload 2
      // 71: aload 6
      // 73: sipush 20000
      // 76: invokestatic com/larpclient/loader/features/q0/l.D (Lcom/larpclient/loader/features/q0/l$o;IILcom/larpclient/loader/features/q0/l$f;Lcom/larpclient/loader/features/q0/l$w;I)Ljava/util/List;
      // 79: astore 7
      // 7b: aload 7
      // 7d: iload 3
      // 7e: ifne 9a
      // 81: ifnonnull 98
      // 84: aload 0
      // 85: iload 3
      // 86: ifne a1
      // 89: getfield com/larpclient/loader/features/q0/c.NX Lcom/larpclient/module/q;
      // 8c: invokevirtual com/larpclient/module/q.getValue ()Ljava/lang/Object;
      // 8f: checkcast java/lang/Boolean
      // 92: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 95: ifne 9b
      // 98: aload 7
      // 9a: areturn
      // 9b: aload 0
      // 9c: bipush 1
      // 9d: putfield com/larpclient/loader/features/q0/c.s Z
      // a0: aload 0
      // a1: iload 1
      // a2: aload 5
      // a4: invokedynamic E (Lcom/larpclient/loader/features/q0/c;ILnet/minecraft/core/BlockPos;)Lcom/larpclient/loader/features/q0/l$o; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (II)Z, com/larpclient/loader/features/q0/c.C (ILnet/minecraft/core/BlockPos;II)Z, (II)Z ]
      // a9: aload 5
      // ab: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // ae: aload 5
      // b0: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // b3: aload 2
      // b4: aload 6
      // b6: sipush 20000
      // b9: invokestatic com/larpclient/loader/features/q0/l.D (Lcom/larpclient/loader/features/q0/l$o;IILcom/larpclient/loader/features/q0/l$f;Lcom/larpclient/loader/features/q0/l$w;I)Ljava/util/List;
      // bc: astore 8
      // be: aload 0
      // bf: bipush 0
      // c0: putfield com/larpclient/loader/features/q0/c.s Z
      // c3: aload 8
      // c5: areturn
      // c6: astore 9
      // c8: aload 0
      // c9: bipush 0
      // ca: putfield com/larpclient/loader/features/q0/c.s Z
      // cd: aload 9
      // cf: athrow
      // try (74 -> 87): 92 null
      // try (92 -> 93): 92 null
   }

   private boolean a(BlockPos var1) {
      BlockState var5 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      BlockState var3 = this.nl.level.getBlockState(var1);
      boolean var2 = var10000;
      var10000 = var3.getCollisionShape(this.nl.level, var1).isEmpty();
      if (!var2) {
         if (!var10000) {
            return false;
         }

         var10000 = this.nl.level.getFluidState(var1).isEmpty();
      }

      label66: {
         net.minecraft.world.level.block.Block var10001;
         label67: {
            if (!var2) {
               if (!var10000) {
                  return false;
               }

               var5 = var3;
               var10001 = Blocks.COBWEB;
               if (var2) {
                  break label67;
               }

               var10000 = var3.is(Blocks.COBWEB);
            }

            if (var10000) {
               return false;
            }

            var5 = var3;
            if (var2) {
               break label66;
            }

            var10001 = Blocks.FIRE;
         }

         if (var5.is(var10001)) {
            return false;
         }

         var5 = var3;
      }

      net.minecraft.world.level.block.Block var7;
      label69: {
         var7 = Blocks.SOUL_FIRE;
         if (!var2) {
            if (var5.is(Blocks.SOUL_FIRE)) {
               return false;
            }

            var5 = var3;
            var7 = Blocks.SWEET_BERRY_BUSH;
            if (var2) {
               break label69;
            }
         }

         if (var5.is(var7)) {
            return false;
         }

         var5 = var3;
         var7 = Blocks.POWDER_SNOW;
      }

      var10000 = var5.is(var7);
      return var2 ? var10000 : !var10000;
   }

   private boolean r(BlockPos var1) {
      boolean var2;
      boolean var5;
      label36: {
         var5 = com.larpclient.loader.features.q0.a.bP;
         BlockState var3 = this.nl.level.getBlockState(var1);
         var2 = var5;
         BlockState var4 = var3;
         if (!var2) {
            if (!var3.isFaceSturdy(this.nl.level, var1, Direction.UP)) {
               var5 = this.I(var3, var1);
               if (var2) {
                  break label36;
               }

               if (!var5) {
                  return false;
               }
            }

            var4 = var3;
         }

         var5 = var4.is(Blocks.MAGMA_BLOCK);
      }

      if (!var2) {
         if (var5) {
            return false;
         }

         var5 = this.nl.level.getFluidState(var1).isEmpty();
      }

      return var2 ? var5 : var5;
   }

   private boolean I(BlockState var1, BlockPos var2) {
      VoxelShape var3 = var1.getCollisionShape(this.nl.level, var2);
      return Z(var3);
   }

   public static boolean Z(VoxelShape var0) {
      double var3 = 0;
      AABB var4 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      VoxelShape var10000 = var0;
      if (!var1) {
         if (var0.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      AABB var2;
      label68: {
         label69: {
            var2 = var10000.bounds();
            var3 = var2.maxY;
            double var10001 = 0.75;
            if (!var1) {
               if (!(var2.maxY >= 0.75)) {
                  return false;
               }

               var3 = var2.maxY;
               if (var1) {
                  break label69;
               }

               var10001 = 1.0;
            }

            if (!(var3 <= var10001)) {
               return false;
            }

            var4 = var2;
            if (var1) {
               break label68;
            }

            var3 = var2.minX;
         }

         if (!(var3 <= 0.0)) {
            return false;
         }

         var4 = var2;
      }

      if (!var1) {
         if (!(var4.maxX >= 1.0)) {
            return false;
         }

         var4 = var2;
      }

      if (!var1) {
         if (!(var4.minZ <= 0.0)) {
            return false;
         }

         var4 = var2;
      }

      double var6;
      int var5 = (var6 = var4.maxZ - 1.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      return (boolean)(var1 ? (var5 != 0) : var5 >= 0);
   }

   public static int Q(double var0) {
      return Mth.floor(var0 + 0.25);
   }

   private int y$I() {
      return Q(this.nl.player.getY());
   }

   private BlockPos p$BlockPos() {
      return new BlockPos(this.nl.player.getBlockX(), this.y$I(), this.nl.player.getBlockZ());
   }

   private boolean i(BlockPos var1) {
      boolean var8 = false;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (this.nL != null) {
            return false;
         }

         var10000 = this;
      }

      if (var2) {
         return var10000.s;
      }

      if (var10000.s) {
         boolean var7 = this.mn.contains(var1);
         if (var2) {
            return var7;
         }

         if (!var7) {
            boolean var9 = (Boolean)this.NX.getValue();
            if (var2) {
               return var9;
            }

            if (var9) {
               boolean var10 = rj.K(var1);
               if (var2) {
                  return var10;
               }

               if (var10) {
                  boolean var11 = this.nl.level.getFluidState(var1).isEmpty();
                  if (var2) {
                     return var11;
                  }

                  if (var11) {
                     Direction[] var3 = Direction.values();
                     int var4 = var3.length;
                     int var5 = 0;

                     while (true) {
                        if (var5 < var4) {
                           Direction var6 = var3[var5];
                           if (!var2) {
                              if (var6 != Direction.UP) {
                                 var8 = rj.b(var1.relative(var6));
                                 if (var2) {
                                    break;
                                 }

                                 if (var8) {
                                    var8 = true;
                                    break;
                                 }
                              }

                              var5++;
                           }

                           if (!var2) {
                              continue;
                           }
                        }

                        return false;
                     }

                     return var8;
                  }
               }
            }
         }
      }

      return false;
   }

   public boolean p(int var1, int var2, int var3) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      BlockPos var5 = new BlockPos(var1, var2, var3);
      boolean var4 = (var10000 != 0);
      var10000 = (this.nl.level.hasChunkAt(var5) ? 1 : 0);
      if (!var4) {
         if (var10000 != 0) {
            BlockPos var6 = var5.below();
            c var8 = this;
            BlockPos var10001 = var5;
            if (!var4) {
               if (!this.a(var5)) {
                  return false;
               }

               var8 = this;
               var10001 = var5.above();
            }

            if (!var4) {
               if (!var8.a(var10001)) {
                  return false;
               }

               var8 = this;
               var10001 = var6;
            }

            var10000 = (var8.r(var10001) ? 1 : 0);
            if (var4) {
               return (var10000 != 0);
            }

            if (var10000 != 0) {
               return true;
            }

            c var10 = this;
            if (!var4) {
               if (!this.i(var6)) {
                  return false;
               }

               var10 = this;
            }

            var10000 = (var10.Q() ? 1 : 0);
            if (var4) {
               return (var10000 != 0);
            }

            if (var10000 >= 0) {
               return true;
            }

            return false;
         }

         var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
      }

      return var10000;
   }

   private void n$V(com.larpclient.loader.features.q0.q.a var1) {

      double var53 = 0;
      double var37 = 0;
      double var38 = 0;
      net.minecraft.world.phys.Vec3 var30 = null;
      double var49 = 0;
      net.minecraft.client.player.@org.jspecify.annotations.Nullable LocalPlayer var51 = null;
      net.minecraft.world.phys.Vec3 var33 = null;
      java.lang.String var66 = null;
      int var34 = 0;
      Vec3 var47 = null;
      BlockPos var56 = null;
      int var58 = 0;
      c var60 = null;
      int var62 = 0;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (this.nv >= this.H.size()) {
            this.j();
            return;
         }

         var10000 = this;
      }

      Vec3 var3 = var10000.nl.player.position();
      int var4 = this.m(var3, var1.bottom());

      while (true) {
         if (this.nv < var4) {
            var34 = (((this.W(var3, this.nv, var4) ? 1 : 0) != 0) ? 1 : 0);
            if (var2 || var2) {
               break;
            }

            if (var34 != 0) {
               this.nv++;
               if (!var2) {
                  continue;
               }
            }
         }

         var34 = var4;
         break;
      }

      if (!var2) {
         var34 = var34 > this.nv ? 1 : 0;
      }

      int var5 = var34;
      com.larpclient.loader.features.q0.l.q var6 = this.H.get(this.nv);
      Vec3 var7 = this.S(this.nv, var3.y);
      int var35 = this.nv;
      if (!var2) {
         var35 = this.nv == this.H.size() - 1 ? 1 : 0;
      }

      int var8;
      label343: {
         var8 = var35;
         var10000 = this;
         if (!var2) {
            if (this.H != this.pL) {
               var37 = 0.245;
               break label343;
            }

            var10000 = this;
         }

         var37 = var10000.K;
      }

      double var55;
      label337: {
         double var9 = var37;
         var38 = var3.distanceToSqr(var7);
         int var10001 = var8;
         if (!var2) {
            if (var8 != 0) {
               var55 = var9 * var9;
               break label337;
            }

            var10001 = var5;
         }

         var55 = var10001 != 0 ? 0.49 : 0.12;
      }

      label362: {
         label363: {
            double var67;
            int var39 = (var67 = var38 - var55) == 0.0 ? 0 : (var67 < 0.0 ? -1 : 1);
            if (!var2) {
               if (var39 >= 0) {
                  break label362;
               }

               this.nv++;
               var10000 = this;
               if (var2) {
                  break label363;
               }

               var39 = this.nv;
            }

            if (var39 >= this.H.size()) {
               this.j();
               this.Z(a(-803, 31856));
               return;
            }

            var6 = this.H.get(this.nv);
            var7 = this.S(this.nv, var3.y);
            var10000 = this;
         }

         if (!var2) {
            boolean var42 = var10000.nv == this.H.size() - 1;
         }
      }

      BlockPos var11;
      label365: {
         label366: {
            var11 = new BlockPos(var6.x(), var1.bottom() - 1, var6.z());
            boolean var43 = var11.equals(this.ng);
            if (!var2) {
               label316: {
                  if (var43) {
                     var10000 = this;
                     if (var2) {
                        break label316;
                     }

                     if (this.nl.player.tickCount < this.ms) {
                        this.Z(a(-842, 18594));
                        return;
                     }
                  }

                  var10000 = this;
               }

               var56 = var11;
               if (var2) {
                  break label366;
               }

               var43 = var10000.r(var11);
            }

            if (var43) {
               double var12 = Math.sqrt(var3.distanceToSqr(var7));
               int var14 = this.nv + 1;

               label298: {
                  while (true) {
                     if (var14 < this.H.size()) {
                        var10000 = this;
                        if (var2) {
                           break;
                        }

                        com.larpclient.loader.features.q0.l.q var15 = this.H.get(var14 - 1);
                        com.larpclient.loader.features.q0.l.q var16 = this.H.get(var14);
                        var12 += Math.hypot(var16.x() - var15.x(), var16.z() - var15.z());
                        var14++;
                        if (!var2) {
                           continue;
                        }
                     }

                     label294: {
                        int var46 = var5;
                        if (!var2) {
                           if (var5 == 0) {
                              break label294;
                           }

                           var46 = var4;
                        }

                        if (var46 < this.H.size()) {
                           var10000 = this;
                           break;
                        }
                     }

                     var47 = var7;
                     break label298;
                  }

                  var47 = var10000.S(var4, var3.y);
               }

               label281: {
                  var30 = var47.subtract(var3).multiply(1.0, 0.0, 1.0);
                  Vec3 var31 = this.nl.player.getDeltaMovement();
                  Vec3 var48 = var30;
                  if (!var2) {
                     if (var30.lengthSqr() < 1.0E-6) {
                        var49 = 0.0;
                        break label281;
                     }

                     var48 = var31.multiply(1.0, 0.0, 1.0);
                  }

                  var49 = var48.dot(var30.normalize());
               }

               double var32;
               label275: {
                  label274: {
                     var32 = var49;
                     com.larpclient.loader.features.q0.l.q var18 = this.H.get(this.H.size() - 1);
                     double var68;
                     int var57 = (var68 = var12 - 0.9) == 0.0 ? 0 : (var68 < 0.0 ? -1 : 1);
                     if (!var2) {
                        if (var57 >= 0) {
                           break label274;
                        }

                        var58 = var18.x();
                        if (var2) {
                           break label275;
                        }

                        var57 = (com.larpclient.loader.features.q0.s.v(var58, var1.bottom(), var18.z()) ? 1 : 0);
                     }

                     if (var57 != 0) {
                        var58 = 1;
                        break label275;
                     }
                  }

                  var58 = 0;
               }

               boolean var19;
               label263: {
                  label371: {
                     boolean var20;
                     label372: {
                        this.Nw = (var58 != 0);
                        var19 = this.nn.d(this.Nw ? var12 : var12 - 0.1, var32, q7.i(this.l));
                        this.n9 = var19 ? var30 : Vec3.ZERO;
                        var20 = this.H == this.pL;
                        boolean var59 = var19;
                        if (!var2) {
                           if (!var19) {
                              break label371;
                           }

                           var60 = this;
                           if (var2) {
                              break label372;
                           }

                           var59 = (Boolean)this.nb.getValue();
                        }

                        if (!var59) {
                           break label371;
                        }

                        var60 = this;
                     }

                     boolean var61 = var60.Nw;
                     if (!var2) {
                        if (var60.Nw) {
                           break label371;
                        }

                        var61 = var20;
                     }

                     label245: {
                        if (!var2) {
                           if (!var61) {
                              break label245;
                           }

                           var61 = this.nq;
                        }

                        if (!var61) {
                           break label371;
                        }
                     }

                     double var69;
                     var62 = (var69 = var12 - (var20 ? this.NO : 4.0)) == 0.0 ? 0 : (var69 < 0.0 ? -1 : 1);
                     if (!var2) {
                        if (var62 <= 0) {
                           break label371;
                        }

                        var62 = this.nl.player.getFoodData().getFoodLevel();
                     }

                     if (var2) {
                        break label263;
                     }

                     if (var62 > 6) {
                        var62 = 1;
                        break label263;
                     }
                  }

                  var62 = 0;
               }

               label227: {
                  label374: {
                     label225: {
                        this.N3 = (var62 != 0);
                        var10000 = this;
                        label224:
                        if (!var2) {
                           if (this.Nv != null) {
                              var10000 = this;
                              if (var2) {
                                 break label224;
                              }

                              if (!this.pK) {
                                 var51 = this.nl.player;
                                 if (var2) {
                                    break label225;
                                 }

                                 label218:
                                 if (this.nl.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(this.Nv)) <= 64.0) {
                                    label216: {
                                       double var70;
                                       int var52 = (var70 = var12 - 1.5) == 0.0 ? 0 : (var70 < 0.0 ? -1 : 1);
                                       if (!var2) {
                                          if (var52 < 0) {
                                             break label216;
                                          }

                                          var52 = (M(var30, Vec3.atCenterOf(this.Nv).subtract(var3)) ? 1 : 0);
                                       }

                                       if (var52 == 0) {
                                          break label218;
                                       }
                                    }

                                    this.aimAt(Vec3.atCenterOf(this.Nv), 12.0F);
                                    if (!var2) {
                                       break label374;
                                    }
                                 }
                              }
                           }

                           var10000 = this;
                        }

                        var51 = var10000.nl.player;
                     }

                     label202: {
                        var53 = var51.getEyeY();
                        c var63 = this;
                        if (!var2) {
                           if (this.H != this.pL) {
                              var55 = 0.6;
                              break label202;
                           }

                           var63 = this;
                        }

                        var55 = var63.NT;
                     }

                     double var21 = var53 - var55 + 0.12 * Math.sin(this.nl.player.tickCount * 0.09 + this.mR);
                     ArrayList var23 = new ArrayList(this.H.size() - this.nv);
                     int var24 = this.nv;

                     while (var24 < this.H.size()) {
                        var23.add(new Vec3(this.H.get(var24).x() + 0.5, var21, this.H.get(var24).z() + 0.5));
                        if (var2) {
                           break label227;
                        }

                        var24++;
                        if (var2) {
                           break;
                        }
                     }

                     label188: {
                        var33 = com.larpclient.loader.features.q0.s.S(new Vec3(var3.x, var21, var3.z), var23, 3.0);
                        Vec3 var25 = var33.subtract(var3.x, var21, var3.z);
                        double var26 = Math.hypot(var25.x, var25.z);
                        double var54 = var26;
                        if (!var2) {
                           if (!(var26 > 0.001)) {
                              break label188;
                           }

                           var54 = 0.22 * Math.sin(this.nl.player.tickCount * 0.055 + this.mR * 1.7);
                        }

                        double var28 = var54;
                        var33 = var33.add(-var25.z / var26 * var28, 0.0, var25.x / var26 * var28);
                     }

                     this.aimAt(var33, 12.0F);
                  }

                  this.N(var19);
               }

               label180: {
                  c var65 = this;
                  if (!var2) {
                     if (this.Nv == null) {
                        var66 = a(-1007, 18174);
                        break label180;
                     }

                     var65 = this;
                  }

                  var66 = var65.Nv.toShortString();
               }

               this.Z("Walking to " + var66);
               return;
            }

            var10000 = this;
            if (var2) {
               break label365;
            }

            var56 = var11;
         }

         if (var10000.P(var56)) {
            return;
         }

         this.mn.add(var11.immutable());
         var10000 = this;
      }

      var10000.c("could not bridge the gap at " + var11.toShortString());
   }

   private int m(Vec3 var1, int var2) {
      c var7 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      double var9;
      int var10000 = (var9 = Math.abs(var1.y - var2) - 0.6) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      if (!var3) {
         label40: {
            if (var10000 > 0) {
               var7 = this;
               if (var3) {
                  break label40;
               }

               if (this.y$I() != var2) {
                  return this.nv;
               }
            }

            var7 = this;
         }

         var10000 = var7.nv;
      }

      int var4 = var10000;
      int var5 = this.nv + 1;

      while (true) {
         label31:
         if (var5 < Math.min(this.H.size(), this.nv + 1 + 8)) {
            com.larpclient.loader.features.q0.l.q var6 = this.H.get(var5);
            if (!var3) {
               var10000 = (com.larpclient.loader.features.q0.s.X(this.nl.level, var1, var6.x() + 0.5, var6.z() + 0.5, var2) ? 1 : 0);
               if (var3) {
                  break;
               }

               if (var10000 == 0) {
                  break label31;
               }

               var4 = var5++;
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

   private boolean W(Vec3 var1, int var2, int var3) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      com.larpclient.loader.features.q0.l.q var5 = this.H.get(var2);
      boolean var4 = (var10000 != 0);
      com.larpclient.loader.features.q0.l.q var6 = this.H.get(var3);
      var10000 = var6.x();
      if (!var4) {
         var10000 = Math.hypot(var10000 + 0.5 - var1.x, var6.z() + 0.5 - var1.z) <= Math.hypot(var6.x() - var5.x(), var6.z() - var5.z()) + 0.05 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private void N(boolean var1) {
      boolean var2;
      Vec3 var3;
      label31: {
         c var4;
         label30: {
            boolean var10000 = com.larpclient.loader.features.q0.a.bP;
            var3 = this.nl.player.position();
            var2 = var10000;
            if (var1) {
               var4 = this;
               if (var2) {
                  break label30;
               }

               if (this.pc != null && var3.distanceToSqr(this.pc) < 1.0E-4) {
                  this.mB++;
                  if (!var2) {
                     break label31;
                  }
               }
            }

            var4 = this;
         }

         var4.mB = 0;
      }

      c var5 = this;
      if (!var2) {
         this.pc = var3;
         if (this.mB <= 40) {
            return;
         }

         var5 = this;
      }

      var5.c(a(-955, -2738));
   }

   private void c(String var1) {
      c var10000;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label17:
      if (!var2) {
         if (++this.pq >= 3) {
            var10000 = this;
            if (var2) {
               break label17;
            }

            if (this.Nv != null) {
               this.M(this.Nv, var1);
            }
         }

         gw.a(this.G(), a(-825, -32755), new Object[]{var1});
         this.H = List.of();
         this.nv = 0;
         this.mB = 0;
         var10000 = this;
      }

      var10000.nA = -1000000000;
   }

   private boolean P(BlockPos var1) {
      c var9 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var3 = (this.Q() ? 1 : 0);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         label49:
         if (var3 >= 0) {
            label68: {
               int var10001;
               label69: {
                  c var8 = this;
                  if (!var2) {
                     if (!(Boolean)this.NX.getValue()) {
                        break label49;
                     }

                     var9 = this;
                     var10001 = 1;
                     if (var2) {
                        break label69;
                     }

                     this.Nw = true;
                     var8 = this;
                  }

                  if (var8.O$Z(a(-822, -2124))) {
                     return true;
                  }

                  var9 = this;
                  if (var2) {
                     break label68;
                  }

                  var10001 = var3;
               }

               if (!var9.D(var10001)) {
                  this.Z("Taking out " + this.nl.player.getInventory().getItem(var3).getHoverName().getString() + " to bridge a gap");
                  return true;
               }

               var9 = this;
            }

            Item var4 = var9.nl.player.getInventory().getItem(var3).getItem();
            BlockPos var5 = var1.immutable();
            c var10 = this;
            if (!var2) {
               if (this.NV.getOrDefault(var5, 0) >= 3) {
                  return false;
               }

               var10 = this;
            }

            if (!var2) {
               if (var10.nl.player.tickCount < this.mf) {
                  this.Z(a(-997, 30342));
                  return true;
               }

               var10 = this;
            }

            boolean var6 = rj.C(var10.l, var5, var4, this.d(), true, true, () -> {
               boolean var2x = com.larpclient.loader.features.q0.a.bP;
               boolean var10000x = rj.K(var5);
               if (!var2x) {
                  if (!var10000x) {
                     return false;
                  }

                  var10000x = this.E();
               }

               return var2x ? var10000x : !var10000x;
            }, () -> this.i(var5, var4, true), var2x -> {
               boolean var10000x = com.larpclient.loader.features.q0.a.bP;
               this.U(var5);
               boolean var3x = var10000x;
               String var4x = this.G();
               String var10001x = a(-891, -7357);
               Object[] var10002 = new Object[2];
               Object[] var10003 = var10002;
               byte var10004 = 0;
               String var10005 = var5.toShortString();
               if (!var3x) {
                  var10002[0] = var10005;
                  var10003 = var10002;
                  var10004 = 1;
                  var10005 = var2x ? a(-860, -12863) : a(-1006, -29736);
               }

               var10003[var10004] = var10005;
               gw.a(var4x, var10001x, var10002);
            });
            this.Z(var6 ? "Bridging a gap at " + var5.toShortString() : "Cannot reach the gap at " + var5.toShortString());
            return var6;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private void G(com.larpclient.loader.features.q0.q.a var1) {
      java.lang.Object var6 = null;
      c var8 = null;
      c var9 = null;
      boolean var2;
      int var10000;
      var2 = com.larpclient.loader.features.q0.a.bP;
      var10000 = (this.b ? 1 : 0);
      label75:
      if (!var2) {
         if (!this.b) {
            var10000 = this.T$I();
            if (var2) {
               break label75;
            }

            if (var10000 >= 0) {
               this.b = true;
               var10000 = (Boolean)this.p6.getValue();
               if (var2) {
                  break label75;
               }

               if (var10000 != 0) {
                  gw.C(this.G(), a(-821, 8575), new Object[]{this.So + 1});
                  this.N7 = -1000000000;
                  return;
               }
            }
         }

         var10000 = 0;
      }

      int var3 = var10000;
      Iterator var4 = this.pZ.iterator();

      label63: {
         label62: {
            label78: {
               while (true) {
                  if (var4.hasNext()) {
                     var6 = var4.next();
                     if (var2) {
                        break;
                     }

                     BlockPos var5 = (BlockPos)var6;
                     if (qt.D(var5)) {
                        var3++;
                     }

                     if (!var2) {
                        continue;
                     }
                  }

                  gw.C(this.G(), a(-988, -32177), new Object[]{this.So + 1, this.P.M(), var3});
                  c var7 = this;
                  int var10001 = this.So + 1;
                  if (!var2) {
                     this.So = var10001;
                     var7 = this;
                     var10001 = this.T$I() < 0 ? 1 : 0;
                  }

                  var7.b = (var10001 != 0);
                  this.m = false;
                  this.h = -1;
                  this.na = null;
                  this.pZ.clear();
                  this.nj.clear();
                  var8 = this;
                  if (var2) {
                     break label63;
                  }

                  this.N7 = -1000000000;
                  this.F = this.Nv = null;
                  this.j();
                  if (this.So < this.P.M()) {
                     break label62;
                  }

                  var9 = this;
                  if (var2) {
                     break label78;
                  }

                  this.So = this.P.M() - 1;
                  var6 = this.u.getValue();
                  break;
               }

               if ((Boolean)var6) {
                  this.pK = true;
                  this.Z(a(-995, -3513));
                  gw.C(this.G(), a(-940, -10759), new Object[0]);
                  if (!var2) {
                     return;
                  }
               }

               var9 = this;
            }

            var9.r();
            if (!var2) {
               return;
            }
         }

         var8 = this;
      }

      var8.Z("Moving down to layer " + (this.So + 1));
   }

   private void r$V() {
      int var33 = 0;
      com.larpclient.t var39 = null;
      com.larpclient.t var26 = null;
      ArrayList var36 = null;
      boolean var1;
      c var10000;
      label359: {
         label362: {
            var1 = com.larpclient.loader.features.q0.a.bP;
            var10000 = this;
            if (!var1) {
               if (this.ne) {
                  this.nL = null;
                  this.P = this.n7;
                  this.N1 = 0;
                  this.mP = this.mv;
                  if (!var1) {
                     break label362;
                  }
               }

               var10000 = this;
            }

            if (var1) {
               break label359;
            }

            if (var10000.nL == null) {
               var10000 = this;
               if (var1) {
                  break label359;
               }

               if (this.c()) {
                  return;
               }
            }
         }

         var10000 = this;
      }

      q.m var2;
      int var3;
      label363: {
         label344: {
            var2 = var10000.P.u();
            var3 = 0;
            if (!var1) {
               if (this.nL == null) {
                  break label344;
               }

               var3 = this.a();
            }

            if (!var1) {
               break label363;
            }
         }

         int var4 = var2.minY();

         while (var4 <= this.P.Z(this.N1).top()) {
            q.m var23 = var2;

            label333:
            while (true) {
               int var5 = var23.minX();

               while (true) {
                  if (var5 > var2.maxX()) {
                     break label333;
                  }

                  var23 = var2;
                  if (var1) {
                     break;
                  }

                  int var6 = var2.minZ();

                  label328: {
                     while (var6 <= var2.maxZ()) {
                        if (var1) {
                           break label328;
                        }

                        if (qt.D(new BlockPos(var5, var4, var6))) {
                           var3++;
                        }

                        var6++;
                        if (var1) {
                           break;
                        }
                     }

                     var5++;
                  }

                  if (var1) {
                     break label333;
                  }
               }
            }

            var4++;
            if (var1) {
               break;
            }
         }
      }

      String var16 = O(System.currentTimeMillis() - this.nw);
      var10000 = this;
      if (!var1) {
         if (this.nL == null) {
            int var18 = 0;
            int var19 = 0;
            int var7 = 0;
            int var8 = 0;
            BlockPos var9 = null;
            ArrayList var10 = new ArrayList();
            int var11 = this.P.Z(this.N1).top();

            label283: {
               while (true) {
                  if (var11 >= var2.minY()) {
                     if (var1) {
                        break;
                     }

                     q.m var27 = var2;

                     label277:
                     while (true) {
                        int var12 = var27.minX();

                        while (true) {
                           if (var12 > var2.maxX()) {
                              break label277;
                           }

                           var27 = var2;
                           if (var1) {
                              break;
                           }

                           int var13 = var2.minZ();

                           label272: {
                              while (var13 <= var2.maxZ()) {
                                 if (var1) {
                                    break label272;
                                 }

                                 label372: {
                                    BlockPos var14;
                                    String var15;
                                    label373: {
                                       label374: {
                                          var14 = new BlockPos(var12, var11, var13);
                                          boolean var28 = qt.D(var14);
                                          if (!var1) {
                                             if (!var28) {
                                                break label372;
                                             }

                                             var10000 = this;
                                             if (var1) {
                                                break label374;
                                             }

                                             var28 = this.F(var14);
                                          }

                                          if (var28) {
                                             var18++;
                                             var15 = a(-1009, 19355);
                                             if (!var1) {
                                                break label373;
                                             }
                                          }

                                          var10000 = this;
                                       }

                                       Set var30 = var10000.Nq;
                                       if (!var1) {
                                          if (var10000.Nq.contains(var14)) {
                                             var19++;
                                             var15 = a(-929, -7949);
                                             if (!var1) {
                                                break label373;
                                             }
                                          }

                                          var30 = this.mS;
                                       }

                                       if (var30.contains(var14)) {
                                          var7++;
                                          var15 = a(-832, 31969);
                                          if (!var1) {
                                             break label373;
                                          }
                                       }

                                       var8++;
                                       var15 = a(-1003, -2665);
                                       BlockPos var31 = var9;
                                       if (!var1) {
                                          if (var9 != null) {
                                             break label373;
                                          }

                                          var31 = var14;
                                       }

                                       var9 = var31;
                                    }

                                    ArrayList var32 = var10;
                                    if (!var1) {
                                       if (var10.size() >= 24) {
                                          break label372;
                                       }

                                       var32 = var10;
                                    }

                                    var32.add(
                                       var14.toShortString()
                                          + " "
                                          + BuiltInRegistries.BLOCK.getKey(this.nl.level.getBlockState(var14).getBlock()).getPath()
                                          + " ("
                                          + var15
                                          + ")"
                                    );
                                 }

                                 var13++;
                                 if (var1) {
                                    break;
                                 }
                              }

                              var12++;
                           }

                           if (var1) {
                              break label277;
                           }
                        }
                     }

                     var11--;
                     if (!var1) {
                        continue;
                     }
                  }

                  var33 = Math.max(0, this.mP - var3);
                  if (var1) {
                     break label283;
                  }

                  var11 = var33;
                  break;
               }

               var33 = this.N1 > 0 ? this.T(this.P.Z(this.N1).top()) : 0;
            }

            int var20;
            String var21;
            label382: {
               var20 = var33;
               if (var3 == 0) {
                  String var41;
                  label210: {
                     int var40 = this.mP;
                     if (!var1) {
                        if (this.mP < 0) {
                           var41 = "";
                           break label210;
                        }

                        var40 = var11;
                     }

                     var41 = ", " + var40 + " blocks mined";
                  }

                  var21 = "area cleared in " + var16 + var41;
                  if (!var1) {
                     break label382;
                  }
               }

               ArrayList var22 = new ArrayList();
               int var34 = var18;
               if (!var1) {
                  if (var18 > 0) {
                     var22.add(var18 + " next to lava or water, left so the area does not flood");
                  }

                  var34 = var19;
               }

               if (!var1) {
                  if (var34 > 0) {
                     var22.add(var19 + " the server keeps putting back");
                  }

                  var34 = var7;
               }

               if (!var1) {
                  if (var34 > 0) {
                     var22.add(var7 + " at the edges, where your drill would cut outside the area (add a plain pickaxe to clear them)");
                  }

                  var34 = var8;
               }

               if (!var1 && var34 > 0) {
                  var22.add(var8 + " it could not reach or see, the first at " + var9.toShortString());
               }

               String var43;
               label192: {
                  int var42 = this.mP;
                  if (!var1) {
                     if (this.mP < 0) {
                        var43 = "";
                        break label192;
                     }

                     var42 = var11;
                  }

                  var43 = ", " + var42 + " blocks mined";
               }

               var21 = "finished in " + var16 + var43 + ", but " + var3 + " blocks are still standing: " + String.join(a(-935, -1184), var22);
            }

            label386: {
               label378: {
                  int var35 = var20;
                  if (!var1) {
                     if (var20 > 0) {
                        var21 = var21 + ". The " + var20 + " blocks in the layers above where you started were left as they are";
                     }

                     this.K(var21 + ".");
                     gw.C(this.G(), a(-783, -5746), new Object[]{var21, O(this.m4)});
                     var36 = var10;
                     if (var1) {
                        break label378;
                     }

                     var35 = (var10.isEmpty() ? 1 : 0);
                  }

                  if (var35 == 0) {
                     String var37 = this.G();
                     String var44 = a(-791, -25385);
                     Object[] var46 = new Object[2];
                     Object[] var50 = var46;
                     byte var52 = 0;
                     String var10005 = a(-879, 977);
                     if (!var1) {
                        var46[0] = String.join(var10005, var10);
                        var50 = var46;
                        var52 = 1;
                        var10005 = var3 > var10.size() ? a(-872, 8179) : "";
                     }

                     var50[var52] = var10005;
                     gw.C(var37, var44, var46);
                  }

                  var10000 = this;
                  if (var1) {
                     break label386;
                  }

                  var36 = this.mw.getValue();
               }

               if ((Boolean)var36) {
                  String var45;
                  String var48;
                  label172: {
                     var39 = com.larpclient.t.i();
                     var45 = a(-772, 13501);
                     int var47 = var3;
                     if (!var1) {
                        if (var3 == 0) {
                           var48 = "Area cleared in " + var16;
                           break label172;
                        }

                        var47 = var3;
                     }

                     var48 = "Finished with " + var47 + " blocks still standing";
                  }

                  var39.p(var45, var48, var3 == 0 ? com.larpclient.t.c.O : com.larpclient.t.c.m, 8000L);
               }

               this.ps = true;
               var10000 = this;
            }

            var10000.n();
            return;
         }

         var10000 = this;
      }

      String var49;
      int var10002;
      label305: {
         var10002 = 0;
         int var10003 = this.mP;
         if (!var1) {
            var10002 = Math.max(0, this.mP - var3);
            if (var3 <= 0) {
               var49 = "";
               break label305;
            }

            var10003 = var3;
         }

         var49 = ", " + var10003 + " left standing (next to lava or water, unreachable or put back by the server)";
      }

      String var17 = var10000.Ny + " mined out in " + var16 + ", " + var10002 + " blocks mined" + var49;
      this.K(var17 + ".");
      if (!var1) {
         gw.C(this.G(), a(-936, -31751), new Object[]{var17});
         if ((Boolean)this.mw.getValue()) {
            String var51;
            String var10001;
            label295: {
               var26 = com.larpclient.t.i();
               var10001 = a(-915, -30585);
               int var10004 = var3;
               if (!var1) {
                  if (var3 <= 0) {
                     var51 = "";
                     break label295;
                  }

                  var10004 = var3;
               }

               var51 = ", " + var10004 + " left";
            }

            var26.p(var10001, this.Ny + " mined out in " + var16 + var51, com.larpclient.t.c.O, 8000L);
         }

         this.n();
      }
   }

   private boolean c$Z() {
      java.lang.String var21 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      q.m var2 = this.P.u();
      boolean var1 = (var10000 != 0);
      long var23;
      var10000 = (var23 = var2.volume() - 2000000L) == 0L ? 0 : (var23 < 0L ? -1 : 1);
      if (!var1) {
         if (var10000 <= 0) {
            HashSet var3 = new HashSet();
            int var4 = 0;
            int var5 = this.P.Z(this.N1).top();
            int var6 = var2.maxY();

            label168: {
               while (true) {
                  if (var6 >= var2.minY()) {
                     if (var1) {
                        break;
                     }

                     int var7 = var2.minX();

                     label138: {
                        while (var7 <= var2.maxX()) {
                           if (var1) {
                              break label138;
                           }

                           int var8 = var2.minZ();

                           while (true) {
                              if (var8 <= var2.maxZ()) {
                                 if (var1) {
                                    break;
                                 }

                                 BlockPos var9 = new BlockPos(var7, var6, var8);
                                 label116:
                                 if (!var1) {
                                    label127:
                                    if (qt.D(var9)) {
                                       c var17 = this;
                                       if (!var1) {
                                          if (this.F(var9)) {
                                             break label127;
                                          }

                                          var17 = this;
                                       }

                                       var10000 = (var17.Nq.contains(var9) ? 1 : 0);
                                       if (!var1) {
                                          if (var10000 != 0) {
                                             break label127;
                                          }

                                          var3.add(var9);
                                          if (var1) {
                                             break label116;
                                          }

                                          var10000 = var6;
                                       }

                                       if (var10000 > var5) {
                                          var4++;
                                       }
                                    }

                                    var8++;
                                 }

                                 if (!var1) {
                                    continue;
                                 }
                              }

                              var7++;
                              break;
                           }

                           if (var1) {
                              break;
                           }
                        }

                        var6--;
                     }

                     if (!var1) {
                        continue;
                     }
                  }

                  boolean var19 = var3.isEmpty();
                  if (var1) {
                     return var19;
                  }

                  if (!var19) {
                     var10000 = var3.size();
                     if (var1) {
                        break label168;
                     }

                     if (var10000 <= 20000) {
                        var10000 = var4;
                        break label168;
                     }
                  }
                  break;
               }

               return false;
            }

            label161: {
               if (!var1) {
                  if (var10000 == var3.size()) {
                     var21 = var3.size() + " blocks in the layers above where you started";
                     break label161;
                  }

                  var10000 = var4;
               }

               if (!var1) {
                  if (var10000 > 0) {
                     var21 = var3.size() + " blocks (" + var4 + " of them above where you started)";
                     break label161;
                  }

                  var10000 = var3.size();
               }

               var21 = var10000 + " blocks";
            }

            int var22;
            label76: {
               String var12 = var21;
               this.K("checking the whole area: " + var12 + " are still standing, so the miner goes back for them.");
               gw.C(this.G(), a(-1014, 23901), new Object[]{var3.size(), var4, this.N1 + 1});
               this.n7 = this.P;
               c var10001 = this;
               if (!var1) {
                  if (this.mP < 0) {
                     var22 = -1;
                     break label76;
                  }

                  var10001 = this;
               }

               var22 = var10001.mP + var4;
            }

            this.mv = var22;
            this.ne = true;
            this.nL = var3;
            this.Ny = a(-906, 31456);
            BlockPos var13 = this.p$BlockPos();
            int[] var14 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};
            int[] var15 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
            Iterator var10 = var3.iterator();

            while (true) {
               if (var10.hasNext()) {
                  BlockPos var11 = (BlockPos)var10.next();
                  var14[0] = Math.min(var14[0], var11.getX());
                  var14[1] = Math.min(var14[1], var11.getY());
                  var14[2] = Math.min(var14[2], var11.getZ());
                  var15[0] = Math.max(var15[0], var11.getX());
                  var15[1] = Math.max(var15[1], var11.getY());
                  if (var1) {
                     break;
                  }

                  var15[2] = Math.max(var15[2], var11.getZ());
                  if (!var1) {
                     continue;
                  }
               }

               this.P = new q(q.m.of(var14, var15), ((Double)this.nZ.getValue()).intValue(), ((Double)this.B.getValue()).intValue(), var13.getX(), var13.getZ());
               this.b = true;
               this.So = this.N1 = 0;
               this.pZ.clear();
               this.nj.clear();
               this.N7 = -1000000000;
               this.F = this.Nv = null;
               this.nS = null;
               this.j();
               this.pK = false;
               this.pv = this.pt = 0;
               this.nx.clear();
               this.N6.clear();
               this.U.clear();
               this.Ne.clear();
               this.V.clear();
               this.No = false;
               this.pr.X();
               this.nc = -1000000000;
               this.nk = 0;
               this.mt.clear();
               this.NH = this.a();
               this.I = this.nl.player.tickCount;
               this.Z("Going back for " + var3.size() + " blocks");
               break;
            }

            return true;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private String l() {
      return ((String)this.D.getValue()).trim() + "|" + ((String)this.mQ.getValue()).trim() + "|" + ((Double)this.nZ.getValue()).intValue();
   }

   private int t() {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      q.m var2 = this.P.u();
      boolean var1 = (var10000 != 0);
      long var12;
      var10000 = (var12 = var2.volume() - 200000L) == 0L ? 0 : (var12 < 0L ? -1 : 1);
      if (!var1) {
         if (var10000 <= 0) {
            MutableBlockPos var3 = new MutableBlockPos();

            for (int var4 = var2.maxY(); var4 >= var2.minY(); var4--) {
               q.m var8 = var2;

               label66:
               while (true) {
                  var10000 = var8.minX();
                  if (var1) {
                     return var10000;
                  }

                  int var5 = var10000;

                  while (var5 <= var2.maxX()) {
                     var8 = var2;
                     if (var1) {
                        continue label66;
                     }

                     int var6 = var2.minZ();

                     label61: {
                        while (var6 <= var2.maxZ()) {
                           if (var1) {
                              break label61;
                           }

                           label57: {
                              boolean var10 = qt.D(var3.set(var5, var4, var6));
                              if (!var1) {
                                 if (!var10) {
                                    break label57;
                                 }

                                 if (var1) {
                                    return this.P.N(var4);
                                 }

                                 var10 = this.F(var3);
                              }

                              if (!var10) {
                                 return this.P.N(var4);
                              }
                           }

                           var6++;
                           if (var1) {
                              break;
                           }
                        }

                        var5++;
                     }

                     if (var1) {
                        return -1;
                     }
                  }

                  return -1;
               }
            }

            return -1;
         }

         var10000 = -2;
      }

      return var10000;
   }

   private int T$I(int var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      q.m var3 = this.P.u();
      boolean var2 = (var10000 != 0);
      long var11;
      var10000 = (var11 = var3.volume() - 200000L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
      if (!var2) {
         if (var10000 > 0) {
            return 0;
         }

         var10000 = 0;
      }

      int var4 = var10000;
      MutableBlockPos var5 = new MutableBlockPos();
      int var6 = var1 + 1;

      while (true) {
         if (var6 <= var3.maxY()) {
            var10000 = var3.minX();
            if (var2) {
               break;
            }

            int var7 = var10000;

            label54: {
               while (var7 <= var3.maxX()) {
                  if (var2) {
                     break label54;
                  }

                  int var8 = var3.minZ();

                  while (true) {
                     if (var8 <= var3.maxZ()) {
                        if (var2) {
                           break;
                        }

                        if (qt.D(var5.set(var7, var6, var8))) {
                           var4++;
                        }

                        var8++;
                        if (!var2) {
                           continue;
                        }
                     }

                     var7++;
                     break;
                  }

                  if (var2) {
                     break;
                  }
               }

               var6++;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   private boolean m(BlockPos var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      q.m var3 = this.P.u();
      boolean var2 = var10000;
      var10000 = var3.containsColumn(var1.getX(), var1.getZ());
      if (!var2) {
         if (var10000) {
            MutableBlockPos var4 = new MutableBlockPos();
            int var5 = var1.getY() + 1;

            while (true) {
               if (var5 <= var3.maxY()) {
                  var10000 = this.nl.level.getBlockState(var4.set(var1.getX(), var5, var1.getZ())).getCollisionShape(this.nl.level, var4).isEmpty();
                  if (var2) {
                     break;
                  }

                  if (var2) {
                     return var10000;
                  }

                  if (!var10000) {
                     return false;
                  }

                  var5++;
                  if (!var2) {
                     continue;
                  }
               }

               var10000 = true;
               break;
            }

            return var10000;
         }

         var10000 = false;
      }

      return var10000;
   }

   private void a$V() {
      c var13 = null;
      c var15 = null;
      qt.P(this.l);
      q.m var2 = this.P.u();
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var3 = (this.y() ? 1 : 0);
      boolean var1 = (var10000 != 0);
      AABB var4 = new AABB(var2.minX() - 1, var3 - 1, var2.minZ() - 1, var2.maxX() + 2, var3 + 2, var2.maxZ() + 2);
      List var5 = this.nl.level.getEntitiesOfClass(ItemEntity.class, var4, var1x -> {
         boolean var2x = com.larpclient.loader.features.q0.a.bP;
         boolean var10000x = var1x.isAlive();
         if (!var2x) {
            if (!var10000x) {
               return false;
            }

            var10000x = this.nx.contains(var1x.getId());
         }

         return var2x ? var10000x : !var10000x;
      });
      List var10 = var5;
      if (!var1) {
         label95:
         if (!var5.isEmpty()) {
            c var11 = this;
            if (!var1) {
               if (++this.pv > 1200) {
                  break label95;
               }

               var11 = this;
            }

            label114: {
               label83: {
                  label103: {
                     ItemEntity var7;
                     BlockPos var8;
                     int var10001;
                     label104: {
                        label80: {
                           Vec3 var6 = var11.nl.player.position();
                           var7 = var5.stream().min(Comparator.comparingDouble(var1x -> var1x.position().distanceToSqr(var6))).orElseThrow();
                           var8 = BlockPos.containing(var7.position());
                           if (!var1) {
                              if (var8.getX() == this.nl.player.getBlockX()) {
                                 var10000 = var8.getZ();
                                 if (var1) {
                                    break label80;
                                 }

                                 if (var10000 == this.nl.player.getBlockZ()) {
                                    this.k(Vec3.atBottomCenterOf(var8));
                                    c var14 = this;
                                    if (!var1) {
                                       if (++this.pt > 30) {
                                          this.nx.add(var7.getId());
                                          this.pt = 0;
                                       }

                                       var14 = this;
                                    }

                                    var14.Z("Picking up drops (" + var5.size() + " left)");
                                    return;
                                 }
                              }

                              var13 = this;
                              var10001 = 0;
                              if (var1) {
                                 break label104;
                              }

                              this.pt = 0;
                           }

                           var10000 = (this.H.isEmpty() ? 1 : 0);
                        }

                        label69: {
                           if (var10000 == 0) {
                              var13 = this;
                              if (var1) {
                                 break label69;
                              }

                              if (this.Nv != null) {
                                 var15 = this;
                                 if (var1) {
                                    break label114;
                                 }

                                 if (this.Nv.equals(var8)) {
                                    break label103;
                                 }
                              }
                           }

                           var13 = this;
                        }

                        var10001 = var3;
                     }

                     List var9 = var13.V(var10001, (var1x, var2x) -> {
                        boolean var3x = com.larpclient.loader.features.q0.a.bP;
                        int var10000x = var1x;
                        BlockPos var10001x = var8;
                        if (!var3x) {
                           if (var1x != var8.getX()) {
                              return false;
                           }

                           var10000x = var2x;
                           if (var3x) {
                              return (boolean)var2x;
                           }

                           var10001x = var8;
                        }

                        return var10000x == var10001x.getZ();
                     });
                     if (var1) {
                        return;
                     }

                     if (var9 != null) {
                        boolean var16 = var9.isEmpty();
                        if (var1) {
                           break label83;
                        }

                        if (!var16) {
                           this.H = var9;
                           this.nv = 0;
                           this.Nv = var8;
                           break label103;
                        }
                     }

                     this.nx.add(var7.getId());
                     break label83;
                  }

                  this.o(var3);
                  var15 = this;
                  break label114;
               }

               this.j();
               return;
            }

            var15.Z("Picking up drops (" + var5.size() + " left)");
            return;
         }

         var10 = var5;
      }

      if (!var10.isEmpty()) {
         gw.C(this.G(), a(-895, -5580), new Object[]{var5.size(), 1200});
      }

      this.r$V();
   }

   private BlockPos l(int var1) {
      int var4;
      byte var8;
      label31: {
         int[] var3 = this.P.m(0, var1);
         var4 = (var3[0] + var3[1]) / 2;
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         q.m var5 = this.P.u();
         boolean var2 = var10000;
         q var7 = this.P;
         if (!var2) {
            if (this.P.b(0, var1) > 0) {
               var8 = (byte)(this.P.k() ? 1 : 0);
               if (!var2) {
                  var8 = (byte)(var8 != 0 ? var5.minX() : var5.minZ());
               }
               break label31;
            }

            var7 = this.P;
         }

         var8 = (byte)(var7.k() ? 1 : 0);
         if (!var2) {
            var8 = (byte)(var8 != 0 ? var5.maxX() : var5.maxZ());
         }
      }

      byte var6 = var8;
      return this.P.k() ? new BlockPos(var6, 0, var4) : new BlockPos(var4, 0, var6);
   }

   private void i(com.larpclient.loader.features.q0.q.a var1) {
      int var13 = 0;
      int var14 = 0;
      com.larpclient.loader.features.q0.l.q var12 = null;
      boolean var2;
      c var10000;
      var2 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label122:
      if (!var2) {
         if (this.H()) {
            var10000 = this;
            if (var2) {
               break label122;
            }

            if (!this.mh) {
               var10000 = this;
               if (var2) {
                  break label122;
               }

               if (this.mZ.stream().anyMatch(var0 -> var0.kind() == com.larpclient.loader.features.q0.zf.g.o)) {
                  var10000 = this;
                  if (var2) {
                     break label122;
                  }

                  if (this.n(var1)) {
                     return;
                  }
               }
            }
         }

         var10000 = this;
      }

      BlockPos var3 = var10000.p$BlockPos();
      BlockPos var4 = var3.below();
      BlockPos var10 = this.na;
      if (!var2) {
         if (this.na == null) {
            BlockPos var5 = this.l(this.So);
            int var6 = var3.getY();
            List var7 = this.V(var6, (var4x, var5x) -> {
               boolean var6x = com.larpclient.loader.features.q0.a.bP;
               int var10000x = var4x;
               if (!var6x) {
                  if (var4x != var5.getX()) {
                     return false;
                  }

                  var10000x = var5x;
               }

               if (!var6x) {
                  if (var10000x != var5.getZ()) {
                     return false;
                  }

                  var10000x = (this.N(new BlockPos(var4x, var6 - 1, var5x), var1) ? 1 : 0);
               }

               return (boolean)(var6x ? (var10000x != 0) : var10000x != 0);
            });
            Object var11 = var7;
            if (!var2) {
               if (var7 == null) {
                  var7 = this.V(var6, (var3x, var4x) -> {
                     boolean var5x = com.larpclient.loader.features.q0.a.bP;
                     c var10000x = this;
                     if (!var5x) {
                        if (!this.P.u().containsColumn(var3x, var4x)) {
                           return false;
                        }

                        var10000x = this;
                     }

                     boolean var6x = var10000x.N(new BlockPos(var3x, var6 - 1, var4x), var1);
                     return var5x ? var6x : var6x;
                  });
               }

               var11 = var7;
            }

            if (!var2) {
               if (var11 == null) {
                  this.q("there is no safe place to dig down into layer " + (this.So + 1) + "; stand on top of the area");
                  return;
               }

               var11 = var7;
            }

            label102: {
               if (!var2) {
                  if (var11.isEmpty()) {
                     var12 = new com.larpclient.loader.features.q0.l.q(var3.getX(), var3.getZ());
                     break label102;
                  }

                  var11 = var7.getLast();
               }

               var12 = (com.larpclient.loader.features.q0.l.q)var11;
            }

            com.larpclient.loader.features.q0.l.q var8 = var12;
            this.na = new BlockPos(var8.x(), var6, var8.z());
            this.H = var7;
            this.nv = 0;
            this.Nv = null;
            gw.a(this.G(), a(-847, -4273), new Object[]{this.So + 1, this.na.toShortString()});
         }

         var10 = var3;
      }

      label94: {
         label134: {
            var13 = var10.getX();
            label83:
            if (!var2) {
               label128: {
                  if (var13 == this.na.getX()) {
                     var14 = var3.getZ();
                     if (var2) {
                        break label128;
                     }

                     if (var14 == this.na.getZ()) {
                        var10000 = this;
                        if (var2) {
                           break label134;
                        }

                        this.j();
                        var14 = (this.N(var4, var1) ? 1 : 0);
                        break label128;
                     }
                  }

                  var10000 = this;
                  if (var2) {
                     break label94;
                  }

                  var13 = (this.H.isEmpty() ? 1 : 0);
                  break label83;
               }

               if (var14 != 0) {
                  label129: {
                     Vec3 var9 = Vec3.atBottomCenterOf(var3);
                     double var18;
                     int var17 = (var18 = this.nl.player.position().multiply(1.0, 0.0, 1.0).distanceToSqr(var9.multiply(1.0, 0.0, 1.0)) - 0.03) == 0.0
                        ? 0
                        : (var18 < 0.0 ? -1 : 1);
                     if (!var2) {
                        if (var17 > 0) {
                           this.k(var9);
                           this.Z(a(-695, 927));
                           return;
                        }

                        if (var2) {
                           break label129;
                        }

                        var17 = (qt.D(var4) ? 1 : 0);
                     }

                     if (var17 == 0) {
                        this.Z("Waiting to drop into layer " + (this.So + 1));
                        return;
                     }

                     this.O(var4);
                  }

                  this.No = false;
                  this.L(var4, false, "Digging down to layer " + (this.So + 1));
                  this.na = var3.below();
                  return;
               }

               this.na = null;
               var10000 = this;
               break label134;
            }

            if (var13 != 0) {
               this.na = null;
               this.j();
               return;
            }

            var10000 = this;
            break label94;
         }

         var10000.Z(a(-831, -2322));
         return;
      }

      var10000.o(var3.getY());
   }

   private void o(int var1) {
      com.larpclient.loader.features.q0.q.a var2 = new com.larpclient.loader.features.q0.q.a(this.So, var1, var1);
      this.n$V(var2);
   }

   private boolean N(BlockPos var1, com.larpclient.loader.features.q0.q.a var2) {
      BlockPos var14 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (this.P.u().contains(var1.getX(), var1.getY(), var1.getZ()) ? 1 : 0);
      if (!var3) {
         if (var10000 != 0) {
            var10000 = (this.nl.level.hasChunkAt(var1) ? 1 : 0);
            if (var3) {
               return var10000;
            }

            label157:
            if (var10000 != 0) {
               c var12 = this;
               if (!var3) {
                  if (this.N(var1)) {
                     break label157;
                  }

                  var12 = this;
               }

               var10000 = var12.x();
               label146:
               if (!var3) {
                  label144: {
                     if (var10000 != 0) {
                        var10000 = this.I();
                        if (var3) {
                           break label146;
                        }

                        if (var10000 != 0) {
                           var14 = var1;
                           if (var3) {
                              break label144;
                           }

                           if (qt.D(var1)) {
                              var10000 = (this.s(var1, Direction.UP) ? 1 : 0);
                              if (var3) {
                                 break label146;
                              }

                              if ((var10000 == 0)) {
                                 return false;
                              }
                           }
                        }
                     }

                     var14 = var1;
                  }

                  var10000 = (((qt.D(var14) ? 1 : 0) != 0) ? 1 : 0);
               }

               label168: {
                  if (!var3) {
                     if (var10000 != 0) {
                        break label168;
                     }

                     var10000 = (this.nl.level.getBlockState(var1).getCollisionShape(this.nl.level, var1).isEmpty() ? 1 : 0);
                  }

                  if (var3) {
                     return var10000;
                  }

                  if ((var10000 == 0)) {
                     return false;
                  }
               }

               Direction[] var4 = Direction.values();
               int var5 = var4.length;
               int var6 = 0;

               while (true) {
                  if (var6 < var5) {
                     Direction var7 = var4[var6];
                     if (!var3) {
                        if (var7 != Direction.UP) {
                           var10000 = (this.nl.level.getFluidState(var1.relative(var7)).isEmpty() ? 1 : 0);
                           if (var3) {
                              break;
                           }

                           if ((var10000 == 0)) {
                              var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
                              break;
                           }
                        }

                        var6++;
                     }

                     if (!var3) {
                        continue;
                     }
                  }

                  int var8 = var1.getY() + 1;
                  var5 = var1.getY() - 1;

                  while (true) {
                     label100:
                     if (var5 >= var1.getY() - 3 - 1) {
                        BlockPos var10 = new BlockPos(var1.getX(), var5, var1.getZ());
                        c var16 = this;
                        if (!var3) {
                           var10000 = (this.nl.level.getFluidState(var10).isEmpty() ? 1 : 0);
                           if (var3) {
                              break;
                           }

                           if ((var10000 == 0)) {
                              return false;
                           }

                           var16 = this;
                        }

                        label173: {
                           BlockState var11;
                           label174: {
                              var11 = var16.nl.level.getBlockState(var10);
                              var10000 = (var11.getCollisionShape(this.nl.level, var10).isEmpty() ? 1 : 0);
                              if (!var3) {
                                 if (var10000 != 0) {
                                    var5--;
                                    if (!var3) {
                                       continue;
                                    }
                                    break label100;
                                 }

                                 var10000 = var5;
                                 if (var3) {
                                    break label174;
                                 }

                                 var10000 = var5 + 1;
                              }

                              if (var10000 < var2.bottom()) {
                                 return false;
                              }

                              var10000 = var8;
                              if (var3) {
                                 break label173;
                              }

                              var10000 = (com.larpclient.loader.features.q0.q.z(var8, var5, 3) ? 1 : 0);
                           }

                           if (var10000 == 0) {
                              return false;
                           }

                           var10000 = (var11.is(Blocks.MAGMA_BLOCK) ? 1 : 0);
                        }

                        if (var3) {
                           return (var10000 != 0);
                        }

                        if (var10000 == 0) {
                           return true;
                        }

                        return false;
                     }

                     var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
                     break;
                  }

                  return var10000;
               }

               return var10000;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private void k(Vec3 var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Vec3 var3 = this.nl.player.position();
      boolean var2 = var10000;
      Vec3 var4 = var1.subtract(var3).multiply(1.0, 0.0, 1.0);
      double var5 = var4.length();
      double var10 = var5;
      if (!var2) {
         var10 = var5 < 1.0E-6 ? 0.0 : this.nl.player.getDeltaMovement().multiply(1.0, 0.0, 1.0).dot(var4.normalize());
      }

      double var7 = var10;
      this.Nw = true;
      boolean var9 = this.nn.d(var5, var7, q7.i(this.l));
      this.n9 = var9 ? var4 : Vec3.ZERO;
   }

   private void V(com.larpclient.loader.features.q0.q.a var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      BlockPos var3 = this.p$BlockPos();
      boolean var2 = var10000;
      c var6 = this;
      if (!var2) {
         if (!(Boolean)this.NX.getValue()) {
            this.q("you are below layer " + (this.So + 1) + "; turn on Place Blocks to pillar up, or climb back up");
            return;
         }

         var6 = this;
      }

      if (!var2) {
         if (var6.Q$I() >= 0) {
            BlockPos var4 = var3.above(2);
            c var7 = this;
            if (!var2) {
               if (this.a(var4)) {
                  Vec3 var5 = Vec3.atBottomCenterOf(var3);
                  c var9 = this;
                  if (!var2) {
                     if (this.nl.player.position().multiply(1.0, 0.0, 1.0).distanceToSqr(var5.multiply(1.0, 0.0, 1.0)) > 0.03) {
                        this.k(var5);
                        this.Z(a(-956, -20786));
                        return;
                     }

                     qt.P(this.l);
                     var9 = this;
                  }

                  if (!var2) {
                     if (var9.O$Z(a(-1021, -18098))) {
                        return;
                     }

                     var9 = this;
                  }

                  if (!var2) {
                     if (!var9.D(this.Q$I())) {
                        this.Z(a(-927, -26309));
                        return;
                     }

                     var9 = this;
                  }

                  if (!var2) {
                     label74:
                     if (!(var9.nl.player.getXRot() < 84.0F)) {
                        c var10 = this;
                        if (!var2) {
                           if (this.n$F() > 1.5F) {
                              break label74;
                           }

                           var10 = this;
                        }

                        if (!var2) {
                           if (var10.nl.player.tickCount < this.mf) {
                              this.D();
                              this.Z(a(-774, -558));
                              return;
                           }

                           this.pD = 86.0F + (float)this.NI.nextDouble() * 3.0F;
                           this.q = var3.immutable();
                           this.Nr = this.nl.player.tickCount;
                           this.pw = false;
                           this.mE = true;
                           var10 = this;
                        }

                        var10.Z("Pillaring up to layer " + (this.So + 1));
                        return;
                     }

                     this.D();
                     var9 = this;
                  }

                  var9.Z(a(-1011, -418));
                  return;
               }

               var7 = this;
            }

            label99:
            if (!var2) {
               label97:
               if (var7.P.u().contains(var4.getX(), var4.getY(), var4.getZ())) {
                  var10000 = qt.D(var4);
                  if (!var2) {
                     if (!var10000) {
                        break label97;
                     }

                     var7 = this;
                     if (var2) {
                        break label99;
                     }

                     var10000 = this.F(var4);
                  }

                  if (!var10000) {
                     this.O(var4);
                     this.No = false;
                     this.L(var4, false, a(-866, -20180));
                     if (!var2) {
                        return;
                     }
                  }
               }

               var7 = this;
            }

            var7.q("there is no room to pillar up back to layer " + (this.So + 1));
            return;
         }

         var6 = this;
      }

      var6.q("you are below layer " + (this.So + 1) + " and there is no solid block in your hotbar to pillar up with");
   }

   private void k$V() {
      net.minecraft.client.Minecraft var8 = null;
      net.minecraft.client.player.@org.jspecify.annotations.Nullable LocalPlayer var9 = null;
      int var12 = 0;
      int var7 = 0;
      c var10;
      label104: {
         label105: {
            boolean var1;
            label106: {
               label98: {
                  label97: {
                     this.D();
                     boolean var10000 = com.larpclient.loader.features.q0.a.bP;
                     this.Nw = false;
                     var1 = var10000;
                     int var2 = (this.Q() ? 1 : 0);
                     var10 = this;
                     label96:
                     if (!var1) {
                        if (!this.pw) {
                           var7 = var2;
                           if (var1) {
                              break label106;
                           }

                           if (var2 >= 0) {
                              var8 = this.nl;
                              if (var1) {
                                 break label97;
                              }

                              if (!this.nl.player.onGround()) {
                                 var8 = this.nl;
                                 if (var1) {
                                    break label97;
                                 }

                                 if (this.nl.player.getY() >= this.q.getY() + 1.05) {
                                    var9 = this.nl.player;
                                    if (var1) {
                                       break label98;
                                    }

                                    if (this.nl.player.tickCount >= this.mf) {
                                       var10 = this;
                                       if (var1) {
                                          break label96;
                                       }

                                       if (rj.K(this.q)) {
                                          Item var3 = this.nl.player.getInventory().getItem(var2).getItem();
                                          BlockPos var4 = this.q;
                                          rj.C(this.l, var4, var3, this.d(), true, true, () -> {
                                             boolean var2x = com.larpclient.loader.features.q0.a.bP;
                                             byte var10000x = (byte)(rj.K(var4) ? 1 : 0);
                                             if (!var2x) {
                                                if (var10000x == 0) {
                                                   return false;
                                                }

                                                double var3x;
                                                var10000x = (byte)((var3x = this.nl.player.getY() - (var4.getY() + 1)) == 0.0 ? 0 : (var3x < 0.0 ? -1 : 1));
                                             }

                                             return (boolean)(var2x ? (var10000x != 0) : var10000x >= 0);
                                          }, () -> {
                                             boolean var2x = com.larpclient.loader.features.q0.a.bP;
                                             c var10000x = this;
                                             if (!var2x) {
                                                if (!(((CombatLocalPlayerAccessor)this.nl.player).larpYLast() >= var4.getY() + 1.02)) {
                                                   return false;
                                                }

                                                var10000x = this;
                                             }

                                             float var4x;
                                             int var3x = (var4x = var10000x.n$F() - 1.5F) == 0.0F ? 0 : (var4x < 0.0F ? -1 : 1);
                                             return (boolean)(var2x ? (var3x != 0) : var3x <= 0);
                                          }, var2x -> {
                                             boolean var3x = com.larpclient.loader.features.q0.a.bP;
                                             c var10000x = this;
                                             if (!var3x) {
                                                this.U(var4);
                                                if (!var2x) {
                                                   return;
                                                }

                                                var10000x = this;
                                             }

                                             var10000x.pw = true;
                                          });
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        var10 = this;
                     }

                     var8 = var10.nl;
                  }

                  var9 = var8.player;
               }

               if (var1) {
                  break label105;
               }

               var7 = (var9.onGround() ? 1 : 0);
            }

            label71: {
               if (var7 != 0) {
                  var10 = this;
                  if (var1) {
                     break label71;
                  }

                  if (this.nl.player.tickCount - this.Nr > 2) {
                     int var11 = (this.y() ? 1 : 0);
                     if (!var1) {
                        var11 = var11 > this.q.getY() ? 1 : 0;
                     }

                     int var5 = var11;
                     var12 = var5;
                     label57:
                     if (!var1) {
                        if (var5 == 0) {
                           var12 = ++this.mH;
                           if (var1) {
                              break label57;
                           }

                           if (var12 >= 5) {
                              this.q = null;
                              this.q(a(-888, -18476));
                              return;
                           }
                        }

                        var12 = var5;
                     }

                     if (var12 != 0) {
                        this.mH = 0;
                     }

                     this.q = null;
                     return;
                  }
               }

               var10 = this;
            }

            if (var1) {
               break label104;
            }

            var9 = var10.nl.player;
         }

         if (var9.tickCount - this.Nr <= 30) {
            return;
         }

         this.q = null;
         var10 = this;
      }

      var10.mH++;
   }

   private void D() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (!q7.i(this.l)) {
            return;
         }

         var10000 = this;
      }

      h6 var3 = var10000.nn;
      float var10001 = this.nl.player.getYRot();
      float var10002 = this.nl.player.getXRot();
      float var10003 = this.nl.player.getYRot();
      float var10004 = this.pD;
      float var4;
      int var10005 = (var4 = this.nl.player.getXRot() - (this.pD - 1.5F)) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      if (!var1) {
         var10005 = var10005 >= 0 ? 1 : 0;
      }

      float[] var2 = var3.g(var10001, var10002, var10003, var10004, (var10005 != 0), true);
      h_.S(this.l, com.larpclient.h_.d.P, var2[0], var2[1], 1.0);
   }

   public boolean aimsAtOpenFaces(BlockPos var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (this.H()) {
            return true;
         }

         var10000 = this;
      }

      label79: {
         if (!var2) {
            if (var10000.P == null) {
               return true;
            }

            var10000 = this;
         }

         if (var2) {
            return (var10000.So != 0);
         }

         if (var10000.So < this.P.M()) {
            if (var2) {
               return this.b;
            }

            if (!this.b) {
               int var4 = this.T$I();
               if (var2) {
                  return (var4 != 0);
               }

               if (var4 >= 0) {
                  var10000 = this;
                  if (var2) {
                     break label79;
                  }

                  if (!this.I(var1)) {
                     var10000 = this;
                     break label79;
                  }
               }
            }
         }

         return true;
      }

      int var3 = var10000.P.g(var1.getX(), var1.getZ(), this.So);
      byte var10003 = (byte)(this.P.k() ? 1 : 0);
      if (!var2) {
         var10003 = (byte)(var10003 != 0 ? var1.getX() : var1.getZ());
      }

      boolean var6 = var1.equals(this.d(var3, var10003, this.P.Z(this.So)));
      if (!var2) {
         var6 = !var6;
      }

      return var6;
   }

   public boolean aimsAtFaceCentre(BlockPos var1) {
      return var1.equals(this.o);
   }

   public void digFinished(BlockPos var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (this.P == null) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.nl.player == null) {
            return;
         }

         if (var2) {
            return;
         }

         this.pI.f(var1.asLong());
         var10000 = this;
      }

      if (var10000.mN.size() < 256) {
         this.mN.put(var1.immutable(), this.nl.player.tickCount);
      }
   }

   public boolean aimFaceAllowed(BlockPos var1, Direction var2) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var3) {
         if (this.o != null && var1.equals(this.o)) {
            return var2 == this.n3;
         }

         var10000 = this;
      }

      label84: {
         if (!var3) {
            if (var10000.P == null) {
               return true;
            }

            var10000 = this;
         }

         boolean var4 = var10000.x$Z();
         if (var3) {
            return var4;
         }

         if (var4) {
            var10000 = this;
            if (var3) {
               break label84;
            }

            if (this.I$Z()) {
               var10000 = this;
               break label84;
            }
         }

         return true;
      }

      int var6 = var10000.P(this.nl.level.getBlockState(var1), this.T());
      if (!var3) {
         label45:
         if (var6 == this.T()) {
            var10000 = this;
            if (!var3) {
               if (this.s(var1, var2)) {
                  break label45;
               }

               var10000 = this;
            }

            var10000.mS.add(var1.immutable());
            return false;
         }

         var6 = 1;
      }

      return (var6 != 0);
   }

   private boolean e(BlockPos var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      double var3 = this.d();
      boolean var2 = (var10000 != 0);
      double var6;
      var10000 = (var6 = this.nl.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var1)) - var3 * var3) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (!var2) {
         var10000 = var10000 <= 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private boolean J() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Iterator var2 = this.mU.iterator();
      boolean var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            BlockPos var3 = (BlockPos)var2.next();
            var10000 = qt.D(var3);
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000) {
               return false;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = true;
         break;
      }

      return var10000;
   }

   public boolean trustsSupport(BlockPos var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      if (this.nl.player == null) {
         return true;
      }

      int var10000 = (var1.equals(this.F) ? 1 : 0);
      if (!var2) {
         label39:
         if ((var10000 == 0)) {
            c var3 = this;
            if (!var2) {
               if (this.V.containsKey(var1)) {
                  break label39;
               }

               var3 = this;
            }

            var10000 = var3.nl.player.tickCount;
            if (!var2) {
               if (var3.nl.player.tickCount < this.pm) {
                  byte var5 = (byte)(this.mU.contains(var1) ? 1 : 0);
                  if (var2) {
                     return (var5 != 0);
                  }

                  if (var5 != 0) {
                     return false;
                  }
               }

               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public void aimAt(Vec3 var1, float var2) {
      net.minecraft.world.phys.BlockHitResult var9 = null;
      boolean var11 = false;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var3) {
         if (!q7.i(this.l)) {
            return;
         }

         var10000 = this;
      }

      label65:
      if (!var3) {
         if (var10000.pE) {
            var10000 = this;
            if (var3) {
               break label65;
            }

            if (this.F != null) {
               var10000 = this;
               if (var3) {
                  break label65;
               }

               if (this.F.equals(this.o)) {
                  var1 = u(this.nl.player.getEyePosition(), this.o, this.n3, this.p4 + this.no.T(), this.N5 + this.no.X());
               }
            }
         }

         var10000 = this;
      }

      float[] var4;
      label55: {
         var4 = h_.J(var10000.nl.player.getEyePosition(), var1);
         var10000 = this;
         if (!var3) {
            if (this.F == null) {
               var9 = null;
               break label55;
            }

            var10000 = this;
         }

         var9 = qt.I(var10000.F, this.d());
      }

      label49: {
         label48: {
            BlockHitResult var5 = var9;
            if (var5 != null) {
               var10000 = this;
               if (!var3) {
                  if (this.o == null) {
                     break label48;
                  }

                  var10000 = this;
               }

               var11 = var10000.F.equals(this.o);
               if (var3) {
                  break label49;
               }

               if (!var11 || var5.getDirection() == this.n3) {
                  break label48;
               }
            }

            var11 = false;
            break label49;
         }

         var11 = true;
      }

      boolean var6 = var11;
      float[] var7 = this.nn.C(this.nl.player.getYRot(), this.nl.player.getXRot(), var4[0], var4[1], var6);
      h_.S(this.l, com.larpclient.h_.d.P, var7[0], var7[1], 1.0);
   }

   public void aimPlacement(float var1, float var2) {
      float[] var3 = this.nn.g(this.nl.player.getYRot(), this.nl.player.getXRot(), var1, var2, false, true);
      h_.S(this.l, com.larpclient.h_.d.P, var3[0], var3[1], 1.0);
   }

   public Input steeringKeys() {
      int var7 = 0;
      c var2 = this;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = var2;
      if (!var1) {
         if (!var2.Q()) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.P == null) {
            return null;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.nl.player == null) {
            return null;
         }

         var10000 = this;
      }

      Minecraft var5 = var10000.nl;
      if (!var1) {
         if (var10000.nl.player != var2.pQ) {
            return null;
         }

         var5 = this.nl;
      }

      int var6 = var5.player.tickCount;
      if (!var1) {
         if (var5.player.tickCount != var2.pz) {
            return null;
         }

         var6 = (qe.q() ? 1 : 0);
      }

      if (!var1) {
         if (var6 != 0) {
            return null;
         }

         var6 = (com.larpclient.p7.U() ? 1 : 0);
      }

      if (!var1) {
         if (var6 != 0) {
            return null;
         }

         var6 = (this.nl.gui.screen() instanceof AbstractContainerScreen ? 1 : 0);
      }

      if (!var1) {
         if (var6 != 0) {
            return null;
         }

         var6 = (h_.D() ? 1 : 0);
      }

      label94:
      if (!var1) {
         if (var6 != 0) {
            var6 = (h_.P(com.larpclient.h_.d.P) ? 1 : 0);
            if (var1) {
               break label94;
            }

            if (var6 == 0) {
               return null;
            }
         }

         double var8;
         var6 = (var8 = var2.n9.lengthSqr() - 1.0E-6) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      }

      if (!var1) {
         var6 = var6 > 0 ? 1 : 0;
      }

      int var3 = var6;
      var7 = var3;
      label64:
      if (!var1) {
         if (var3 == 0) {
            var7 = (((var2.mE ? 1 : 0) != 0) ? 1 : 0);
            if (var1) {
               break label64;
            }

            if (!var2.mE) {
               var7 = (((var2.Nw ? 1 : 0) != 0) ? 1 : 0);
               if (var1) {
                  break label64;
               }

               if (!var2.Nw) {
                  return null;
               }
            }
         }

         var7 = var3;
      }

      Input var4 = var7 != 0 ? var2.nn.w(this.nl.player.getYRot(), var2.n9) : new Input(false, false, false, false, false, false, false);
      return new Input(var4.forward(), var4.backward(), var4.left(), var4.right(), var2.mE, var2.Nw, var2.N3);
   }

   private void K(String var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var2) {
         if (this.nl == null) {
            return;
         }

         var10000 = this;
      }

      Minecraft var3 = var10000.nl;
      if (!var2) {
         if (var10000.nl.player == null) {
            return;
         }

         var3 = this.nl;
      }

      var3.player.sendSystemMessage(Component.literal("Larp Auto Area Miner: " + var1));
   }

   private void q(String var1) {
      gw.C(this.G(), a(-839, 5651), new Object[]{var1});
      this.K("stopped, " + var1 + ".");
      com.larpclient.t.i().i(a(-801, 23353), var1.substring(0, 1).toUpperCase(Locale.ROOT) + var1.substring(1), com.larpclient.t.c.m);
      this.Z("Stopped: " + var1);
      this.n();
   }

   public void draw() {
      c var11 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (!this.k()) {
            return;
         }

         var10000 = this;
      }

      label103:
      if (!var1) {
         if (var10000.Q()) {
            var10000 = this;
            if (var1) {
               break label103;
            }

            if (this.P != null) {
               var10000 = this;
               if (var1) {
                  break label103;
               }

               if (this.nl.level == this.Nf) {
                  try {
                     int var2;
                     label108: {
                        var2 = com.larpclient.mk.J(0.25);
                        var11 = this.N.getValue();
                        label89:
                        if (!var1) {
                           if ((Boolean)var11) {
                              q.m var3 = this.P.u();
                              Gizmos.cuboid(
                                    new AABB(var3.minX(), var3.minY(), var3.minZ(), var3.maxX() + 1, var3.maxY() + 1, var3.maxZ() + 1),
                                    GizmoStyle.strokeAndFill(gb.n(var2, 0.9), 1.5F, 0)
                                 )
                                 .setAlwaysOnTop();
                              var11 = this;
                              if (!var1) {
                                 if (this.So < this.P.M()) {
                                    com.larpclient.loader.features.q0.q.a var4 = this.P.Z(this.So);
                                    Gizmos.cuboid(
                                       new AABB(var3.minX(), var4.bottom(), var3.minZ(), var3.maxX() + 1, var4.top() + 1, var3.maxZ() + 1),
                                       GizmoStyle.strokeAndFill(gb.n(var2, 0.5), 1.0F, gb.n(var2, 0.06))
                                    );
                                 }

                                 var11 = this;
                              }

                              if (var1) {
                                 break label89;
                              }

                              if (((c)var11).F != null) {
                                 AABB var12 = new AABB(this.F).inflate(0.01);
                                 int var10001 = (this.No ? 1 : 0);
                                 if (!var1) {
                                    var10001 = this.No ? -14249 : var2;
                                 }

                                 var10001 = gb.n(var10001, 1.0);
                                 int var10003 = (this.No ? 1 : 0);
                                 if (!var1) {
                                    var10003 = this.No ? -14249 : var2;
                                 }

                                 Gizmos.cuboid(var12, GizmoStyle.strokeAndFill(var10001, 2.0F, gb.n(var10003, 0.18))).setAlwaysOnTop();
                              }
                           }

                           var10000 = this;
                           if (var1) {
                              break label108;
                           }

                           var11 = this.Nz.getValue();
                        }

                        if (!(Boolean)var11) {
                           return;
                        }

                        var10000 = this;
                     }

                     if (!var1) {
                        if (var10000.nv >= this.H.size()) {
                           return;
                        }

                        var10000 = this;
                     }

                     double var10 = var10000.nl.player.getY() + 0.05;
                     Vec3 var5 = new Vec3(this.nl.player.getX(), var10, this.nl.player.getZ());
                     int var6 = this.nv;

                     while (var6 < this.H.size()) {
                        com.larpclient.loader.features.q0.l.q var7 = this.H.get(var6);
                        Vec3 var8 = new Vec3(var7.x() + 0.5, var10, var7.z() + 0.5);
                        if (var1) {
                           break;
                        }

                        Gizmos.line(var5, var8, gb.n(var2, 0.85), 2.0F).setAlwaysOnTop();
                        var5 = var8;
                        var6++;
                        if (var1) {
                           break;
                        }
                     }
                  } catch (RuntimeException var9) {
                     gw.f(this.G(), a(-785, 156), var9);
                  }

                  return;
               }
            }
         }

         var10000 = this;
      }

      var10000.A();
   }

   private void A() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      byte var10000 = (byte)(this.pg ? 1 : 0);
      if (!var1) {
         if (this.pg) {
            this.l$V();
            return;
         }

         long var10;
         var10000 = (byte)((var10 = System.currentTimeMillis() - this.pu) == 0L ? 0 : (var10 < 0L ? -1 : 1));
      }

      if (var10000 <= 0) {
         q.m var2 = this.V();
         if (var2 != null) {
            try {
               int var3 = com.larpclient.mk.J(0.25);
               Gizmos.cuboid(
                     new AABB(var2.minX(), var2.minY(), var2.minZ(), var2.maxX() + 1, var2.maxY() + 1, var2.maxZ() + 1),
                     GizmoStyle.strokeAndFill(gb.n(var3, 0.95), 2.0F, gb.n(var3, 0.08))
                  )
                  .setAlwaysOnTop();

               for (String var7 : new String[]{(String)this.D.getValue(), (String)this.mQ.getValue()}) {
                  int[] var8 = com.larpclient.loader.features.q0.q.K(var7);
                  if (var1) {
                     break;
                  }

                  if (var8 != null) {
                     Gizmos.cuboid(
                           new AABB(var8[0], var8[1], var8[2], var8[0] + 1, var8[1] + 1, var8[2] + 1).inflate(0.02),
                           GizmoStyle.strokeAndFill(-1, 2.0F, gb.n(var3, 0.35))
                        )
                        .setAlwaysOnTop();
                  }

                  if (var1) {
                     break;
                  }
               }
            } catch (RuntimeException var9) {
               gw.f(this.G(), a(-900, -13928), var9);
            }
         }
      }
   }

   private void l$V() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;

      try {
         int var2 = com.larpclient.mk.J(0.25);
         int[] var3 = com.larpclient.loader.features.q0.q.K((String)this.D.getValue());
         int[] var4 = com.larpclient.loader.features.q0.q.K((String)this.mQ.getValue());
         int[] var5 = this.n == null ? null : new int[]{this.n.getX(), this.n.getY(), this.n.getZ()};
         int[] var10000 = var3;
         if (!var1) {
            var10000 = var3 != null ? var3 : var5;
         }

         int[] var6 = var10000;
         var10000 = var4;
         if (!var1) {
            var10000 = var4 != null ? var4 : var5;
         }

         label78: {
            int[] var7 = var10000;
            var10000 = var6;
            if (!var1) {
               if (var6 == null) {
                  break label78;
               }

               var10000 = var7;
            }

            if (!var1) {
               if (var10000 == null) {
                  break label78;
               }

               var10000 = var6;
            }

            q.m var8 = q.m.of(var10000, var7);
            Gizmos.cuboid(
                  new AABB(var8.minX(), var8.minY(), var8.minZ(), var8.maxX() + 1, var8.maxY() + 1, var8.maxZ() + 1),
                  GizmoStyle.strokeAndFill(gb.n(var2, 0.95), 2.0F, gb.n(var2, 0.08))
               )
               .setAlwaysOnTop();
         }

         int[][] var13 = new int[][]{var3, var4};
         int var9 = var13.length;
         int var10 = 0;

         while (var10 < var9) {
            int[] var11 = var13[var10];
            if (var1) {
               return;
            }

            if (!var1) {
               if (var11 != null) {
                  Gizmos.cuboid(
                        new AABB(var11[0], var11[1], var11[2], var11[0] + 1, var11[1] + 1, var11[2] + 1).inflate(0.02),
                        GizmoStyle.strokeAndFill(-1, 2.0F, gb.n(var2, 0.35))
                     )
                     .setAlwaysOnTop();
               }

               var10++;
            }

            if (var1) {
               break;
            }
         }

         if (this.n != null) {
            Gizmos.cuboid(new AABB(this.n).inflate(0.03), GizmoStyle.strokeAndFill(-14249, 2.0F, 872400983)).setAlwaysOnTop();
         }
      } catch (RuntimeException var12) {
         gw.f(this.G(), a(-881, -24769), var12);
      }
   }

   private int Y$I() {
      com.larpclient.loader.features.q0.q.m var9 = null;
      int var13 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      c var10000 = this;
      if (!var1) {
         if (this.nL != null) {
            return this.a();
         }

         var10000 = this;
      }

      label101: {
         if (!var1) {
            if (var10000.P == null) {
               var9 = this.V();
               break label101;
            }

            var10000 = this;
         }

         var9 = var10000.P.u();
      }

      q.m var2 = var9;
      q.m var10 = var2;
      if (!var1) {
         if (var2 == null) {
            return -1;
         }

         var10 = var2;
      }

      long var16;
      int var11 = (var16 = var10.volume() - 200000L) == 0L ? 0 : (var16 < 0L ? -1 : 1);
      if (!var1) {
         if (var11 > 0) {
            return -1;
         }

         var11 = 0;
      }

      int var3;
      MutableBlockPos var4;
      label84: {
         var3 = var11;
         var4 = new MutableBlockPos();
         var10000 = this;
         if (!var1) {
            if (this.P == null) {
               var13 = var2.maxY();
               break label84;
            }

            var10000 = this;
         }

         var13 = var10000.P.Z(this.N1).top();
      }

      int var5 = var13;

      for (int var6 = var2.minY(); var6 <= var5; var6++) {
         q.m var14 = var2;

         label72:
         while (true) {
            int var15 = var14.minX();
            if (var1) {
               return var15;
            }

            int var7 = var15;

            while (var7 <= var2.maxX()) {
               var14 = var2;
               if (var1) {
                  continue label72;
               }

               int var8 = var2.minZ();

               label67: {
                  while (var8 <= var2.maxZ()) {
                     if (var1) {
                        break label67;
                     }

                     if (qt.D(var4.set(var7, var6, var8))) {
                        var3++;
                     }

                     var8++;
                     if (var1) {
                        break;
                     }
                  }

                  var7++;
               }

               if (var1) {
                  return var3;
               }
            }

            return var3;
         }
      }

      return var3;
   }

   private String u$String() {
      boolean var1;
      StringBuilder var2;
      c var10000;
      label27: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         var2 = new StringBuilder(a(-954, -3078)).append(Math.min(this.So + 1, this.P.M())).append(a(-834, -23333)).append(this.P.M());
         if (!var1) {
            if (this.mP > 0) {
               var10000 = this;
               if (var1) {
                  break label27;
               }

               if (this.NH >= 0) {
                  var2.append(a(-820, -16682)).append(this.V()).append(a(-992, 9679));
               }
            }

            var2.append(a(-820, -16682)).append(O(System.currentTimeMillis() - this.nw));
         }

         var10000 = this;
      }

      String var3 = var10000.I();
      String var4 = var3;
      if (!var1) {
         if (!var3.isEmpty()) {
            var2.append(a(-820, -16682)).append(var3);
         }

         var4 = var2.toString();
      }

      return var4;
   }

   private int V$I() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = this.mP;
      if (!var1) {
         label20:
         if (this.mP > 0) {
            var10000 = this.NH;
            if (!var1) {
               if (this.NH < 0) {
                  break label20;
               }

               var10000 = Math.clamp(Math.round(100.0 * (this.mP - this.NH) / this.mP), 0, 100);
            }

            return var10000;
         }

         var10000 = 0;
      }

      return var10000;
   }

   public static String O(long var0) {
      return hu.s(var0);
   }

   public com.larpclient.hu.g hudCard() {
      double var15 = 0;
      int var12 = 0;
      boolean var1;
      c var10;
      label133: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         Object var10000 = this;
         if (!var1) {
            if (!this.k()) {
               return null;
            }

            var10 = this;
            if (var1) {
               break label133;
            }

            var10000 = this.my.getValue();
         }

         if ((Boolean)var10000) {
            var10 = this;
            if (var1) {
               break label133;
            }

            if (this.Q()) {
               var10 = this;
               if (var1) {
                  break label133;
               }

               if (this.P != null) {
                  var10 = this;
                  if (var1) {
                     break label133;
                  }

                  if (this.nl.level == this.Nf) {
                     label101: {
                        label136: {
                           c var11 = this;
                           if (!var1) {
                              if (this.mP <= 0) {
                                 break label136;
                              }

                              var11 = this;
                           }

                           var12 = var11.NH;
                           if (var1) {
                              break label101;
                           }

                           if (var11.NH >= 0) {
                              var12 = 1;
                              break label101;
                           }
                        }

                        var12 = 0;
                     }

                     int var2 = var12;
                     String var3 = this.w();
                     String var4 = this.I();
                     return new com.larpclient.hu.g(
                        "Layer " + Math.min(this.So + 1, this.P.M()) + " of " + this.P.M() + (var4.isEmpty() ? "" : ", " + var4),
                        var2 != 0 ? this.V$I() + "%" : "",
                        var3 != null && !var3.isBlank() ? var3 : a(-844, -10037),
                        O(System.currentTimeMillis() - this.nw),
                        var2 != 0 ? Math.clamp((double)(this.mP - this.NH) / this.mP, 0.0, 1.0) : -1.0
                     );
                  }
               }
            }
         }

         var10 = this;
      }

      if (!var1) {
         if (!var10.pg) {
            return null;
         }

         var10 = this;
      }

      q.m var7 = var10.V();
      byte var13 = (byte)(this.pA[0] ? 1 : 0);
      if (!var1) {
         var13 = (byte)(var13 != 0 ? 1 : 0);
      }

      byte var10001 = (byte)(this.pA[1] ? 1 : 0);
      if (!var1) {
         var10001 = (byte)(var10001 != 0 ? 1 : 0);
      }

      int var8;
      label108: {
         var8 = var13 + var10001;
         w8 var9 = this.u();
         w8 var14 = var9;
         if (!var1) {
            if (var9 == null) {
               var15 = 0.0;
               break label108;
            }

            var14 = var9;
         }

         var15 = var14.y();
      }

      double var5 = var15;
      return new com.larpclient.hu.g(
         var7 == null ? a(-932, 16508) : var7.describe(),
         var8 + " of 2",
         var8 == 2 ? a(-850, -9130) : a(-957, -17889),
         var5 > 0.0 ? Math.round(var5) + " b/s" : "",
         var8 / 2.0
      );
   }

   public int layerIndex() {
      return this.So;
   }

   public String phaseName() {
      return this.S7.name();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum l {
      u(),
      w(),
      x();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
