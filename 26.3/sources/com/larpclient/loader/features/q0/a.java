package com.larpclient.loader.features.q0;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.h6;
import com.larpclient.h_;
import com.larpclient.hu;
import com.larpclient.mk;
import com.larpclient.p7;
import com.larpclient.pk;
import com.larpclient.pl;
import com.larpclient.q7;
import com.larpclient.q_;
import com.larpclient.qe;
import com.larpclient.qt;
import com.larpclient.rj;
import com.larpclient.rm;
import com.larpclient.s4;
import com.larpclient.sg;
import com.larpclient.loader.n6;
import com.larpclient.loader.features.q0.a.e;
import com.larpclient.loader.features.q0.a.i;
import com.larpclient.loader.features.q0.a.l;
import com.larpclient.loader.features.q0.a.p;
import com.larpclient.loader.features.q0.a.z;
import com.larpclient.loader.features.q0.z.f;
import com.larpclient.mixin.CombatLocalPlayerAccessor;
import com.larpclient.mixin.bot.BotPredictionAccessor;
import com.larpclient.mixin.rig.ClientWorldAccessor;
import com.larpclient.module.h;
import com.larpclient.module.vp;
import com.larpclient.module.x5;
import com.larpclient.module.x5.x;
import com.larpclient.pl.g;
import com.mojang.blaze3d.Blaze3D;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SplittableRandom;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.gui.screens.inventory.CrafterScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Plane;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.CrafterMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class a implements n6 {
   public static final int Ji = 4096;
   public static final int Jk = 2048;
   public static final int Wb = 24;
   public static final int J7 = 12;
   public static final double sy = 0.3;
   private static final int ba = 600;
   public static final int r8 = 3;
   public static final int b3 = 40;
   public static final int bI = 40;
   public static final int s9 = 400;
   public static final int bC = 3;
   public static final int rN = 2400;
   public static final int Ja = 20;
   public static final int rG = 8;
   public static final int sB = 1200;
   public static final long s4 = 300000L;
   public static final int b = 3;
   public static final long bZ = 5000L;
   public static final long P = 10000L;
   public static final long sq = 120000L;
   public static final int WP = 3;
   public static final long sR = 3000L;
   private static final int r = 0;
   private static final int We = 1;
   private static final int J3 = 2;
   private static final int D = 3;
   public static final int e = 16000;
   public static final int bi = 4;
   public static final double N = 32.0;
   public static final int Wz = -1000000000;
   public static final int Jf = 10;
   public static final int se = 200000;
   public static final float b2 = 2.0F;
   public static final int sn = 100;
   public static final int WD = 6;
   public static final int rX = 900;
   public static final int WE = 60;
   public static final int r_ = 400;
   public static final int sN = 32;
   public static final int JY = 80;
   public static final int Wx = 60;
   public static final int rZ = 300;
   public static final int b0 = 120;
   public static final int d = 200;
   public static final int W6 = 27;
   public static final int Ws = 4;
   public static final int s7 = 16;
   public static final int bW = 2;
   public static final int rB = 40;
   public static final int Jo = 10;
   public static final double JF = 35.0;
   public static final int WL = 8;
   public static final int sx = 600;
   public static final int sE = 3;
   public static final float Wp = 1.6F;
   public static final float rf = 6.0F;
   public static final float M = 26.0F;
   public static final int J8 = 600;
   public static final int r4 = 80;
   public static final int rR = 200;
   public static final int rS = 24;
   public static final int bo = 3;
   public static final int bY = 80;
   public static final int rE = 160;
   public static final int sZ = 3;
   public static final int bN = 120;
   public static final double bB = 0.66;
   public static final double sY = 0.54;
   public static final double rQ = 0.08;
   public static final double l = 0.25;
   public static final int Wm = 64;
   public static final int rH = 3;
   public static final int st = 3;
   public static final int sL = 120;
   public static final int v = 2;
   public static final int JW = 1200;
   public static final int WZ = 200;
   public static final int Wt = 400;
   public static final int K = 400;
   public static final int Wu = 2;
   public static final int WS = 2;
   public static final int b1 = 400;
   public static final int JK = 3;
   public static final double W7 = 0.6;
   private vp WB;
   private vp bU;
   private com.larpclient.module.i bw;
   private com.larpclient.module.i bJ;
   private com.larpclient.module.q rj;
   private com.larpclient.module.q Wf;
   private com.larpclient.module.q bh;
   private com.larpclient.module.q J2;
   private com.larpclient.module.z bx;
   private com.larpclient.module.z s3;
   private com.larpclient.module.q rw;
   private com.larpclient.module.q s5;
   private com.larpclient.module.q Wr;
   private com.larpclient.module.z Wy;
   private com.larpclient.module.q r3;
   private com.larpclient.module.q rd;
   private com.larpclient.module.q Js;
   private com.larpclient.module.q WY;
   private com.larpclient.module.q WU;
   private com.larpclient.module.z Jt;
   private com.larpclient.module.i rt;
   private vp WW;
   private com.larpclient.module.q O;
   private com.larpclient.module.q a;
   private com.larpclient.module.q k;
   private h sh;
   private vp Wj;
   private com.larpclient.module.z bD;
   private com.larpclient.module.q rg;
   private com.larpclient.module.q rW;
   private com.larpclient.module.z W5;
   private com.larpclient.module.z WI;
   private vp Jh;
   private com.larpclient.module.q Wv;
   private com.larpclient.module.z F;
   private com.larpclient.module.z so;
   private com.larpclient.module.z b6;
   private com.larpclient.module.i sC;
   private com.larpclient.module.q JH;
   private com.larpclient.module.q Jp;
   private List<vp> Wa;
   private static  String sf;
   private int s8;
   private final com.larpclient.module.i W3;
   private volatile com.larpclient.loader.features.q0.a.q s_;
   private volatile boolean r1;
   private int r2;
   private String Jl;
   private pl Jv;
   private String WK;
   private com.larpclient.loader.features.q0.a.c rC;
   private boolean bk;
   private boolean Q;
   private boolean sP;
   private Object rV;
   private Object W9;
   private String rs;
   private String W8;
   private final h6 Y;
   private com.larpclient.loader.features.q0.u sK;
   private s b4;
   private final Map<Integer, Integer> bQ;
   private final Map<Integer, Integer> y;
   private final Map<Integer, Integer> Jc;
   private final Set<Integer> J6;
   private final Set<Integer> JA;
   private final Map<Integer, String> ss;
   private final Map<Item, Integer> x;
   private com.larpclient.loader.features.q0.z.u b7;
   private com.larpclient.loader.features.q0.z.u bF;
   private int Jn;
   private a.u h;
   private BlockState WR;
   private final Map<Integer, a.u> Wg;
   private final Set<Integer> rF;
   private Integer Jz;
   private int be;
   private int s;
   private int sd;
   private int J_;
   private int Z;
   private final Map<Integer, BlockState> rp;
   private com.larpclient.loader.features.q0.z.i JU;
   private com.larpclient.loader.features.q0.a.b J0;
   private final List<BlockPos> Jd;
   private final Set<Long> rm;
   private int J9;
   private int Jy;
   private int R;
   private int V;
   private com.larpclient.loader.features.q0.z.q m;
   private com.larpclient.loader.features.q0.a.j U;
   private final List<BlockPos> JE;
   private final Set<Long> u;
   private final Map<Integer, Integer> sm;
   private int sG;
   private int WT;
   private int JS;
   private int s0;
   private int Wi;
   private int WO;
   private final Set<Long> rb;
   private BlockPos rJ;
   private int Wq;
   private int bc;
   private final Map<Integer, Integer> Jg;
   private final Set<Integer> sH;
   private int Ww;
   private long WG;
   private long J;
   private boolean bH;
   private int S;
   private int z;
   private final List<BlockPos> WM;
   private final Set<Long> JR;
   private boolean rr;
   private int sr;
   private int r6;
   private final SplittableRandom sk;
   private int E;
   private int b5;
   private int sA;
   private double bt;
   private double rM;
   private boolean JN;
   private boolean L;
   private float bs;
   private float W2;
   private float J5;
   private int rI;
   private int rO;
   private int sv;
   private final List<BlockPos> sX;
   private boolean su;
   private final Set<BlockPos> bb;
   private final Set<Integer> ry;
   private List<f> s6;
   private final Set<Integer> H;
   private final Set<Integer> I;
   private f bE;
   private f sw;
   private com.larpclient.loader.features.q0.z.i r9;
   private final List<BlockPos> WV;
   private int rD;
   private int JX;
   private int bj;
   private BlockPos p;
   private int rv;
   private int Wo;
   private int sg;
   private int sJ;
   private int A;
   private int sD;
   private Direction bV;
   private BlockPos WN;
   private int Jb;
   private final List<List<com.larpclient.loader.features.q0.z.u>> Jx;
   private int bO;
   private int bp;
   private z T;
   private i WH;
   private final Map<i, Map<Item, Integer>> r7;
   private final Map<i, com.larpclient.loader.features.q0.a.n> r0;
   private final Map<Item, Integer> bT;
   private final Map<Item, Integer> bd;
   private final Set<Item> rq;
   private Item sc;
   private final Set<Integer> Wk;
   private int rA;
   private int JD;
   private int si;
   private int g;
   private int s2;
   private int b8;
   private int re;
   private int bu;
   private int rh;
   private int sS;
   private int bX;
   private int rY;
   private boolean JP;
   private boolean Jr;
   private boolean bf;
   private String JV;
   private final com.larpclient.loader.features.q0.v bz;
   private Item bR;
   private long bG;
   private int JO;
   private int bn;
   private boolean sO;
   private final Set<Item> ro;
   public static final long JZ = 10000L;
   public static final long rk = 2000L;
   private boolean n;
   private boolean JQ;
   private boolean rx;
   private long rK;
   private long by;
   private l Wh;
   private final List<i> ru;
   private final Map<i, Map<Item, Integer>> ra;
   private final Map<i, Integer> W1;
   private final Set<i> bK;
   private final Set<i> WX;
   private final Set<i> j;
   private final Map<Item, Integer> W4;
   private final Map<Item, Integer> JI;
   private final Map<Item, Integer> Jm;
   private final Map<Item, Integer> rl;
   private final Map<Item, Long> JC;
   private int W0;
   private boolean s1;
   private final List<Integer> bv;
   private final Set<Integer> t;
   private BitSet c;
   private int[] sU;
   private com.larpclient.loader.features.q0.a.c sl;
   private String rL;
   private int WF;
   private final ArrayDeque<Integer> JT;
   private int W;
   private int sF;
   private int Wc;
   private ServerData W_;
   private long Jq;
   private long sb;
   private long sV;
   private long bS;
   private boolean JB;
   private boolean bg;
   private BlockHitResult rP;
   private int sM;
   private int bM;
   private int B;
   private int f;
   private int o;
   private int Ju;
   private int bA;
   private int rz;
   private int br;
   private int b9;
   private int JL;
   private final z$o rc;
   private BlockPos w;
   private final Map<Integer, Integer> r5;
   private List<com.larpclient.loader.features.q0.z.u> Je;
   private BlockPos sz;
   private long WQ;
   private int Jw;
   private String G;
   private Vec3 bq;
   private boolean sI;
   private boolean sW;
   private boolean JJ;
   private int ri;
   private s4 bm;
   private Minecraft Jj;
   private String q;
   private String i;
   private Item X;
   private String rU;
   private boolean J1;
   private final Map<Item, String> WA;
   private com.larpclient.loader.features.q0.a.v WJ;
   private BlockPos WC;
   private Item bl;
   private int Wn;
   private int sp;
   private boolean sQ;
   private boolean sa;
   private int b_;
   private Item J4;
   private final Map<Item, Integer> Wd;
   private final Set<Integer> bL;
   private Map<Item, Integer> JM;
   private int sj;
   private int Wl;
   private int rn;
   private int JG;
   private String sT;
   private int C;
   private static  Pattern rT;
   public static boolean bP;
   private static  String[] ab;
   private static  String[] cb;

   public a() {
      boolean var10000 = bP;
      this.W3 = new a.t();
      this.Jl = "";
      this.bk = true;
      this.Y = new h6(com.larpclient.h6.d.QUICK);
      this.bQ = new HashMap<>();
      this.y = new HashMap<>();
      this.Jc = new HashMap<>();
      this.J6 = new HashSet<>();
      this.JA = new HashSet<>();
      this.ss = new HashMap<>();
      this.x = new LinkedHashMap<>();
      this.Jn = -1000000000;
      this.h = a.u.d;
      boolean var1 = var10000;
      this.Wg = new HashMap<>();
      this.rF = new HashSet<>();
      this.s = -1000000000;
      this.sd = -1000000000;
      this.rp = new HashMap<>();
      this.Jd = new ArrayList<>();
      this.rm = new HashSet<>();
      this.JE = new ArrayList<>();
      this.u = new HashSet<>();
      this.sm = new HashMap<>();
      this.JS = -1000000000;
      this.rb = new HashSet<>();
      this.Jg = new HashMap<>();
      this.sH = new HashSet<>();
      this.WG = Long.MIN_VALUE;
      this.J = Long.MIN_VALUE;
      this.WM = new ArrayList<>();
      this.JR = new HashSet<>();
      this.r6 = -1000000000;
      this.sk = new SplittableRandom();
      this.b5 = -1000000000;
      this.sA = -1000000000;
      this.bt = 0.6;
      this.bs = Float.NaN;
      this.sX = new ArrayList<>();
      this.bb = new HashSet<>();
      this.ry = new HashSet<>();
      this.H = new HashSet<>();
      this.I = new HashSet<>();
      this.WV = new ArrayList<>();
      this.bj = -1;
      this.Wo = -1000000000;
      this.Jx = new ArrayList<>();
      this.r7 = new HashMap<>();
      this.r0 = new HashMap<>();
      this.bT = new HashMap<>();
      this.bd = new LinkedHashMap<>();
      this.rq = new HashSet<>();
      this.Wk = new HashSet<>();
      this.s2 = -1000000000;
      this.b8 = Integer.MAX_VALUE;
      this.bu = -1;
      this.sS = Integer.MIN_VALUE;
      this.bX = -1;
      this.bz = new com.larpclient.loader.features.q0.v(a(1676, 31884));
      this.ro = new HashSet<>();
      this.ru = new ArrayList<>();
      this.ra = new HashMap<>();
      this.W1 = new HashMap<>();
      this.bK = new HashSet<>();
      this.WX = new HashSet<>();
      this.j = new HashSet<>();
      this.W4 = new LinkedHashMap<>();
      this.JI = new LinkedHashMap<>();
      this.Jm = new LinkedHashMap<>();
      this.rl = new LinkedHashMap<>();
      this.JC = new LinkedHashMap<>();
      this.bv = new ArrayList<>();
      this.t = new HashSet<>();
      this.WF = -1000000000;
      this.JT = new ArrayDeque<>();
      this.W = 0;
      this.bM = -1000000000;
      this.B = -1;
      this.o = -1000000000;
      this.Ju = -1000000000;
      this.br = -1000000000;
      this.rc = new z();
      this.r5 = new HashMap<>();
      this.Je = List.of();
      this.G = "";
      this.bq = Vec3.ZERO;
      this.ri = Integer.MIN_VALUE;
      this.Jj = Minecraft.getInstance();
      this.q = "";
      this.rU = "";
      this.WA = new LinkedHashMap<>();
      this.Wd = new LinkedHashMap<>();
      this.bL = new HashSet<>();
      this.C = -1;
      if (var1) {
         com.larpclient.loader.features.q0.w.m = !com.larpclient.loader.features.q0.w.m;
      }
   }

   public static List<i> k(String var0) {
      boolean var10000 = bP;
      ArrayList var2 = new ArrayList();
      boolean var1 = var10000;
      String var10 = var0;
      if (!var1) {
         if (var0 == null) {
            return var2;
         }

         var10 = var0;
      }

      String[] var3 = var10.split(",");
      int var4 = var3.length;
      int var5 = 0;

      while (var5 < var4) {
         String var6 = var3[var5];
         String[] var7 = var6.trim().split(a(1978, 16153));
         if (!var1) {
            if (var7.length == 4 && !var7[0].isEmpty()) {
               try {
                  label36: {
                     i var8 = new i(var7[0], Integer.parseInt(var7[1]), Integer.parseInt(var7[2]), Integer.parseInt(var7[3]));
                     ArrayList var11 = var2;
                     if (!var1) {
                        if (var2.contains(var8)) {
                           break label36;
                        }

                        var11 = var2;
                     }

                     var11.add(var8);
                  }
               } catch (NumberFormatException var9) {
               }
            }

            var5++;
         }

         if (var1) {
            break;
         }
      }

      return var2;
   }

   public static String D(List<i> var0) {
      boolean var10000 = bP;
      ArrayList var2 = new ArrayList();
      Iterator var3 = var0.iterator();
      boolean var1 = var10000;

      while (var3.hasNext()) {
         i var4 = (i)var3.next();
         var2.add(var4.toString());
         if (var1) {
            break;
         }
      }

      return String.join(a(1931, -6983), var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static List<String> s(List<i> var0, int var1) {
      ArrayList var11 = null;
      StringBuilder var9 = null;
      int var10000 = (bP ? 1 : 0);
      ArrayList var3 = new ArrayList();
      StringBuilder var4 = new StringBuilder();
      boolean var2 = (var10000 != 0);
      Iterator var5 = var0.iterator();

      while (true) {
         if (var5.hasNext()) {
            i var6 = (i)var5.next();
            String var7 = var6.toString();
            var10000 = var7.length();
            if (var2) {
               break;
            }

            label91: {
               label92: {
                  label93: {
                     if (!var2) {
                        if (var10000 > 128) {
                           return null;
                        }

                        var9 = var4;
                        if (var2) {
                           break label93;
                        }

                        var10000 = var4.length();
                     }

                     if (var10000 > 0) {
                        var10000 = var4.length() + 2;
                        if (var2) {
                           break label92;
                        }

                        if (var10000 + var7.length() > 128) {
                           var3.add(var4.toString());
                           var4.setLength(0);
                        }
                     }

                     var9 = var4;
                  }

                  if (var2) {
                     break label91;
                  }

                  var10000 = var9.length();
               }

               if (var10000 > 0) {
                  var4.append(a(1869, -17900));
               }

               var4.append(var7);
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = var4.length();
         break;
      }

      label96: {
         if (!var2) {
            if (var10000 > 0) {
               var3.add(var4.toString());
            }

            var11 = var3;
            if (var2) {
               break label96;
            }

            var10000 = var3.size();
         }

         if (var10000 > var1) {
            return null;
         }

         var11 = var3;
      }

      while (var11.size() < var1) {
         if (var2) {
            return var3;
         }

         var3.add("");
         if (var2) {
            break;
         }

         var11 = var3;
      }

      return var3;
   }

   public static boolean y(int var0, int var1, int var2) {
      boolean var3 = bP;
      int var10000 = var0;
      if (!var3) {
         var10000 = var0 >= var2 ? 1 : 0;
      }

      int var4 = var10000;
      var10000 = var1;
      if (!var3) {
         var10000 = var1 >= var2 ? 1 : 0;
      }

      int var5 = var10000;
      var10000 = var4;
      if (!var3) {
         if (var4 != var5) {
            return (var4 != 0);
         }

         var10000 = var4;
      }

      if (!var3) {
         if (var10000 != 0) {
            var10000 = var0;
            if (!var3) {
               var10000 = var0 < var1 ? 1 : 0;
            }

            return (var10000 != 0);
         }

         var10000 = var0;
      }

      if (!var3) {
         var10000 = var10000 > var1 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private Minecraft r() {
      return this.Jj = Minecraft.getInstance();
   }

   private boolean M() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.Jj == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Jj.player == null) {
            return false;
         }

         var10000 = this;
      }

      return var10000.Jj.level != null;
   }

   private boolean q() {
      return this.bm.h();
   }

   private String Q() {
      return this.bm.W();
   }

   private void h(String var1) {
      this.bm.o(var1);
   }

   private String T() {
      return this.bm.getStatus();
   }

   private String f() {
      return this.bm.getName();
   }

   private boolean Q$Z() {
      return this.bm.isRuntimeActive();
   }

   private boolean P() {
      return this.bm.isEnabled();
   }

   private void z() {
      this.bm.disable();
   }

   private boolean b() {
      return this.bm.allowsScreenInteractions();
   }

   private void d() {
      this.bm.enable();
   }

   public void attach(s4 var1, com.larpclient.loader.n6.c var2) {
      this.bm = var1;
      this.Jj = Minecraft.getInstance();
      this.WB = var2.schematicName();
      this.bU = var2.origin();
      this.bw = var2.rotation();
      this.bJ = var2.mirror();
      this.rj = var2.autoMove();
      this.Wf = var2.sprint();
      this.bh = var2.safeSneak();
      this.J2 = var2.refillHotbar();
      this.bx = var2.reach();
      this.s3 = var2.placeDelay();
      this.rw = var2.autoEat();
      this.s5 = var2.showPreview();
      this.Wr = var2.showCorrect();
      this.Wy = var2.previewRange();
      this.r3 = var2.showPath();
      this.rd = var2.statusCard();
      this.Js = var2.notifyWhenDone();
      this.WY = var2.pauseInGui();
      this.WU = var2.pillars();
      this.Jt = var2.pillarHeight();
      this.rt = var2.pillarBlock();
      this.a = var2.restock();
      this.k = var2.putBack();
      this.sh = var2.markKey();
      this.Wj = var2.restockMarks();
      this.bD = var2.restockDistance();
      this.rg = var2.showRestock();
      this.rW = var2.staffStop();
      this.W5 = var2.staffRange();
      this.WI = var2.logOffDelay();
      this.Jh = var2.logOffMessage();
      this.Wv = var2.buy();
      this.F = var2.maxPerItem();
      this.so = var2.maxPerBuy();
      this.b6 = var2.maxSpend();
      this.sC = var2.placementMode();
      this.JH = var2.followRecording();
      this.Jp = var2.relogOnGhosts();
      this.Wa = var2.moreMarks();
      this.WW = var2.customPillar();
      this.O = var2.stashShulkers();
      this.sK = new com.larpclient.loader.features.q0.u(var1);
      this.b4 = new s(var1, this.Y, this::v);
   }

   public void close() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.bm == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.sP) {
            gw.C(this.f(), a(1680, -26773), new Object[]{this.bA});
         }

         com.larpclient.rj.A(this.bm);
         qt.P(this.bm);
         q7.y(this.bm);
         this.sK.A();
         var10000 = this;
      }

      var10000.Z();
   }

   public void turnOff(Runnable var1) {
      this.rs = null;
      var1.run();
   }

   public List<com.larpclient.hu.v> commands() {
      return List.of(
         new com.larpclient.hu.v(a(1718, 21839), a(1831, -8249), () -> this.J(1)),
         new com.larpclient.hu.v(a(1536, 28405), a(1828, 22548), () -> this.J(-1)),
         new com.larpclient.hu.v(a(1536, 28405), a(1728, 6313), this::I),
         new com.larpclient.hu.v(a(1536, 28405), a(1715, 15782), this::s),
         new com.larpclient.hu.v(a(1536, 28405), a(1547, 14327), this::r),
         new com.larpclient.hu.v(a(1609, -20336), a(1888, 20332), this::b),
         new com.larpclient.hu.v(a(2022, -19421), a(1543, 31974), this::B),
         new com.larpclient.hu.v(a(2022, -19421), a(1705, 4172), this::X),
         new com.larpclient.hu.v(a(1610, 225), a(1631, -23327), () -> this.O(1, 0, 0)),
         new com.larpclient.hu.v(a(1913, 26871), a(1638, -12986), () -> this.O(-1, 0, 0)),
         new com.larpclient.hu.v(a(1913, 26871), a(1603, 19248), () -> this.O(0, 1, 0)),
         new com.larpclient.hu.v(a(1913, 26871), a(1963, 10424), () -> this.O(0, -1, 0)),
         new com.larpclient.hu.v(a(1913, 26871), a(1891, 3829), () -> this.O(0, 0, 1)),
         new com.larpclient.hu.v(a(1913, 26871), a(1943, 12999), () -> this.O(0, 0, -1)),
         new com.larpclient.hu.v(a(1997, -26378), a(1656, -12532), this::H),
         new com.larpclient.hu.v(a(1698, 1058), a(1872, 28847), this::Y),
         new com.larpclient.hu.v(a(1698, 1058), a(1767, -756), this::F),
         new com.larpclient.hu.v(a(1667, 24658), a(1953, 15080), this::O),
         new com.larpclient.hu.v(a(1737, -31348), a(1966, 13040), this::h),
         new com.larpclient.hu.v(a(1737, -31348), a(1756, 29994), this::u),
         new com.larpclient.hu.v(a(1723, 5917), a(1993, 25406), this::E),
         new com.larpclient.hu.v(a(1723, 5917), a(1914, -32642), this::U),
         new com.larpclient.hu.v(a(1723, 5917), a(1846, 3634), this::o)
      );
   }

   public String summary() {
      boolean var1;
      String var2;
      a var8;
      label101: {
         boolean var10000 = bP;
         var2 = ((String)this.WB.getValue()).trim();
         var1 = var10000;
         boolean var7 = var2.isEmpty();
         if (!var1) {
            if (var7) {
               return a(1659, 29715);
            }

            var8 = this;
            if (var1) {
               break label101;
            }

            var7 = this.Q;
         }

         if (var7) {
            return "No schematic loaded. Next schematic or Reload it loads " + var2 + " or another one again.";
         }

         var8 = this;
      }

      if (!var1) {
         if (var8.r1) {
            return "Loading " + var2 + "...";
         }

         var8 = this;
      }

      if (!var1) {
         if (var8.WK != null) {
            return var2 + ": " + this.WK + ".";
         }

         var8 = this;
      }

      if (!var1) {
         if (var8.Jv == null) {
            return "Loading " + var2 + "...";
         }

         var8 = this;
      }

      String var3 = var8.Jv.p() + ": " + this.Jv.i() + " x " + this.Jv.I() + " x " + this.Jv.w() + ", " + this.Jv.P() + " blocks";
      com.larpclient.pl.f var4 = this.S();
      com.larpclient.pl.f var9 = var4;
      if (!var1) {
         if (var4 == null) {
            return var3 + ". Set the origin to place it.";
         }

         var9 = var4;
      }

      String var5;
      var5 = " at " + var9.origin() + this.G();
      var8 = this;
      label85:
      if (!var1) {
         if (this.sP) {
            var8 = this;
            if (var1) {
               break label85;
            }

            if (this.Q$Z()) {
               return var3 + var5 + ". " + this.w() + "." + this.V();
            }
         }

         var8 = this;
      }

      com.larpclient.loader.features.q0.a.c var6 = var8.rC;
      com.larpclient.loader.features.q0.a.c var11 = var6;
      if (!var1) {
         if (var6 == null) {
            return var3 + var5 + "." + this.V();
         }

         var11 = var6;
      }

      boolean var12 = var11.O;
      if (!var1) {
         if (!var11.O) {
            return var3 + var5 + "." + this.V();
         }

         var12 = this.M();
      }

      if (var12) {
         int var10002 = var6.q(com.larpclient.loader.features.q0.f.b.H);
         int var10003 = var6.q(com.larpclient.loader.features.q0.f.b.K) + var6.q(com.larpclient.loader.features.q0.f.b.J);
         int var10004 = var6.q(com.larpclient.loader.features.q0.f.b.g);
         a var10005 = this;
         if (!var1) {
            if (this.W8 == null) {
               return var3 + var5 + ". " + var10002 + " missing, " + var10003 + " wrong, " + var10004 + " done" + "" + "." + this.V();
            }

            var10005 = this;
         }

         return var3 + var5 + ". " + var10002 + " missing, " + var10003 + " wrong, " + var10004 + " done" + ". " + var10005.W8 + "." + this.V();
      } else {
         return var3 + var5 + "." + this.V();
      }
   }

   private String G() {
      boolean var1;
      String var3;
      label25: {
         var1 = bP;
         var3 = (String)this.bw.getValue();
         if (!var1) {
            if (var3.equals("0")) {
               var3 = "";
               break label25;
            }

            var3 = (String)this.bw.getValue();
         }

         var3 = ", turned " + var3;
      }

      String var2 = var3;
      var3 = (String)this.bJ.getValue();
      if (!var1) {
         if (var3.equals(a(1284, -16926))) {
            return var2;
         }

         var3 = var2;
      }

      return var3 + ", mirrored " + (String)this.bJ.getValue();
   }

   public String detail() {
      java.lang.StringBuilder var13 = null;
      a var10 = null;
      int var12 = 0;
      int var14 = 0;
      com.larpclient.loader.features.q0.a.c var2 = this.rC;
      boolean var1 = bP;
      com.larpclient.loader.features.q0.a.c var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return "";
         }

         var10000 = var2;
      }

      label96: {
         boolean var9 = var10000.O;
         if (!var1) {
            if (!var10000.O) {
               return "";
            }

            var10 = this;
            if (var1) {
               break label96;
            }

            var9 = this.M();
         }

         if (!var9) {
            return "";
         }

         var10 = this;
      }

      Map var3 = var10.r(var2);
      int var11 = (var3.isEmpty() ? 1 : 0);
      if (!var1) {
         if (var11 == 0) {
            StringBuilder var4 = new StringBuilder(a(1751, 19002));
            int var5 = 0;

            for (Entry var7 : var3.entrySet()) {
               label100: {
                  var12 = var5;
                  if (!var1) {
                     if (var5 == 3) {
                        var4.append(a(1931, -6983)).append(var3.size() - 3).append(a(2018, -31926));
                        if (!var1) {
                           break;
                        }
                     }

                     var12 = var5;
                     if (var1) {
                        break label100;
                     }

                     var5++;
                  }

                  if (var12 > 0) {
                     var4.append(a(1931, -6983));
                  }

                  var12 = this.p((Item)var7.getKey());
               }

               String var15;
               label102: {
                  int var8 = var12;
                  var13 = var4.append(var7.getValue());
                  int var10001 = 32;
                  if (!var1) {
                     var13 = var13.append(' ').append(R((Item)var7.getKey()));
                     if (var8 >= (Integer)var7.getValue()) {
                        var15 = "";
                        break label102;
                     }

                     var10001 = var8;
                  }

                  label56: {
                     if (!var1) {
                        if (var10001 == 0) {
                           var14 = a(1830, 11678);
                           break label56;
                        }

                        var10001 = var8;
                     }

                     var14 = var10001;
                  }

                  var15 = " (" + var14 + " on you)";
               }

               var13.append(var15);
               if (var1) {
                  break;
               }
            }

            return var4.append('.').toString();
         }

         var11 = var2.q(com.larpclient.loader.features.q0.f.b.H);
      }

      return var11 > 0 ? a(1745, 4776) : "";
   }

   public List<com.larpclient.hu.t> settingGroups() {
      BooleanSupplier var1 = () -> this.S() != null;
      return List.of(
         new com.larpclient.hu.t(a(1536, 28405), List.of(this.W3))
            .with(new com.larpclient.hu.i(this::R, List.of(List.of(this.bm.B(a(1865, 17743), a(1570, -16720)).availableWhen(() -> {
               boolean var1x = bP;
               boolean var10000 = ((String)this.WB.getValue()).isBlank();
               if (!var1x) {
                  var10000 = !var10000;
               }

               return var10000;
            }), this.bm.B(a(1539, -23506), a(1571, 27824)), this.bm.B(a(1755, -21562), a(1951, 15983)))), this.bm::preview, true)),
         new com.larpclient.hu.t(a(1613, 29826), List.of(this.bw, this.bJ))
            .with(
               new com.larpclient.hu.i(
                  this::p,
                  List.of(
                     List.of(this.bm.B(a(1826, 17139), a(1743, -19359)), this.bm.B(a(1621, -29808), a(1604, 10384))),
                     List.of(
                        this.bm.B(a(1288, 15852), a(1845, 591)).availableWhen(var1),
                        this.bm.B(a(1782, -11085), a(1903, -10822)).availableWhen(var1),
                        this.bm.B(a(1968, 6160), a(1990, 18374)).availableWhen(var1),
                        this.bm.B(a(1606, 28903), a(1716, 22171)).availableWhen(var1)
                     ),
                     List.of(this.bm.B(a(1789, 24240), a(1789, 24240)).availableWhen(var1), this.bm.B(a(1819, 2745), a(1819, 2745)).availableWhen(var1))
                  )
               )
            ),
         new com.larpclient.hu.t(a(1552, 12740), List.of(this.J2, this.O))
            .with(new com.larpclient.hu.i(this::c, List.of(List.of(this.bm.B(a(1647, 29775), a(1323, 12951)))))),
         new com.larpclient.hu.t(a(1682, 11753), List.of(this.a, this.k, this.sh))
            .with(
               new com.larpclient.hu.i(
                  this::n,
                  List.of(
                     List.of(this.bm.B(a(1771, -12357), a(1962, -5471)), this.bm.B(a(1929, 17454), a(1538, -6220))),
                     List.of(this.bm.B(a(2046, -21213), a(1855, -32328)))
                  )
               )
            ),
         new com.larpclient.hu.t(a(1849, 1849), List.of(this.Wv, this.F, this.so, this.b6)).with(new com.larpclient.hu.i(() -> a(2023, 28384), List.of())),
         new com.larpclient.hu.t(a(1677, -1719), List.of(this.sC, this.JH, this.rj, this.Wf, this.bh, this.rw, this.WU, this.rt, this.WW))
            .with(new com.larpclient.hu.i(this::x, List.of(List.of(this.bm.B(a(1840, 10140), a(1551, -7922)).availableWhen(this.WU::getValue))))),
         new com.larpclient.hu.t(a(1937, 3080), List.of(this.rW, this.W5, this.Jp)),
         new com.larpclient.hu.t(a(1843, 21150), List.of(this.s5, this.Wr, this.r3, this.rd, this.Js, this.rg)),
         com.larpclient.hu.t.advanced(
               a(1594, -25544), List.of(this.WB, this.bU, this.bx, this.s3, this.Wy, this.WY, this.Jt, this.Wj, this.bD, this.WI, this.Jh)
            )
            .with(
               new com.larpclient.hu.i(
                  () -> "",
                  List.of(
                     List.of(
                        this.bm.B(a(1761, -11566), a(2041, -21358)),
                        this.bm.B(a(1986, 12199), a(1549, 5831)),
                        this.bm.B(a(1623, 12827), a(1607, -30644)),
                        this.bm.B(a(1304, -19908), a(1946, 2020))
                     )
                  )
               )
            )
      );
   }

   private String R() {
      String var4 = null;
      int var10000 = (bP ? 1 : 0);
      String var2 = ((String)this.WB.getValue()).trim();
      boolean var1 = (var10000 != 0);
      var10000 = this.W3.e().size();
      if (!var1) {
         label69: {
            if (var10000 <= 1) {
               var4 = var2;
               if (var1) {
                  break label69;
               }

               if (var2.isEmpty()) {
                  return a(2044, -4865);
               }
            }

            var4 = var2;
         }

         if (var1) {
            return var4;
         }

         var10000 = (((var4.isEmpty() ? 1 : 0) != 0) ? 1 : 0);
      }

      if (var10000 == 0) {
         a var5 = this;
         if (!var1) {
            if (this.Q) {
               return "";
            }

            var5 = this;
         }

         if (!var1) {
            if (var5.r1) {
               return a(1629, 8989);
            }

            var5 = this;
         }

         label48:
         if (!var1) {
            if (var5.Jv == null) {
               var5 = this;
               if (var1) {
                  break label48;
               }

               if (this.WK == null) {
                  return a(1629, 8989);
               }
            }

            var5 = this;
         }

         if (!var1) {
            if (var5.WK != null) {
               return "Could not load " + var2 + ": " + this.WK + ".";
            }

            var5 = this;
         }

         return var5.Jv.i() + " x " + this.Jv.I() + " x " + this.Jv.w() + ", " + String.format(Locale.ROOT, a(1548, 5009), this.Jv.P()) + " blocks";
      } else {
         return "";
      }
   }

   private String p() {
      boolean var10000 = bP;
      com.larpclient.pl.f var2 = this.S();
      boolean var1 = var10000;
      com.larpclient.pl.f var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return a(1873, -18557);
         }

         var3 = var2;
      }

      return "Origin at " + var3.origin() + this.G() + ". The direction buttons move it one block.";
   }

   private int n(com.larpclient.loader.features.q0.a.c var1) {
      int var3 = 0;
      int var10000 = (bP ? 1 : 0);
      Iterator var4 = this.r(var1).entrySet().iterator();
      boolean var2 = (var10000 != 0);

      while (true) {
         if (var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            var10000 = var3;
            if (var2) {
               break;
            }

            var3 += Math.max(0, (Integer)var5.getValue() - this.p((Item)var5.getKey()));
            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private String c() {
      com.larpclient.loader.features.q0.a.c var2 = this.rC;
      boolean var1 = bP;
      if (var2 != null) {
         boolean var10000 = this.M();
         if (!var1) {
            if (!var10000) {
               return "";
            }

            var10000 = var2.O;
         }

         if (var10000) {
            String var3 = this.detail();
            String var4 = var3;
            if (!var1) {
               var4 = var3.isEmpty() ? a(1759, -19995) : var3;
            }

            return var4;
         }
      }

      return "";
   }

   public void panelTick() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.s8-- > 0) {
            return;
         }

         var10000 = this;
      }

      var10000.s8 = 40;
      ArrayList var2 = new ArrayList();
      var2.add(a(1754, 16909));
      var2.addAll(pl.w(com.larpclient.s4.e$Path()));
      this.W3.G(var2);
   }

   public com.larpclient.hu.h status() {
      java.lang.String var21 = null;
      a var16 = null;
      i var23 = null;
      a var24 = null;
      int var25 = 0;
      boolean var1;
      Object var10000;
      var1 = bP;
      var10000 = this;
      label191:
      if (!var1) {
         if (this.sP) {
            var10000 = this;
            if (var1) {
               break label191;
            }

            if (this.Q$Z()) {
               return new com.larpclient.hu.h(this.w() + ".", false);
            }
         }

         var10000 = this.WB.getValue();
      }

      String var2;
      label195: {
         var2 = ((String)var10000).trim();
         boolean var15 = var2.isEmpty();
         if (!var1) {
            if (var15) {
               return new com.larpclient.hu.h(a(2026, -21218), false);
            }

            var16 = this;
            if (var1) {
               break label195;
            }

            var15 = this.Q;
         }

         if (var15) {
            return new com.larpclient.hu.h(a(2026, -21218), false);
         }

         var16 = this;
      }

      if (!var1) {
         if (var16.WK != null) {
            return new com.larpclient.hu.h("Could not load " + var2 + ": " + this.WK + ".", true);
         }

         var16 = this;
      }

      if (!var1) {
         if (var16.r1) {
            return new com.larpclient.hu.h("Loading " + var2 + ".", false);
         }

         var16 = this;
      }

      if (!var1) {
         if (var16.Jv == null) {
            return new com.larpclient.hu.h("Loading " + var2 + ".", false);
         }

         var16 = this;
      }

      if (!var1) {
         if (var16.S() == null) {
            return new com.larpclient.hu.h(a(1795, -23482), false);
         }

         var16 = this;
      }

      if (!var1) {
         if (!var16.M()) {
            return new com.larpclient.hu.h(a(1641, -22093), false);
         }

         var16 = this;
      }

      com.larpclient.loader.features.q0.a.c var3 = var16.rC;
      com.larpclient.loader.features.q0.a.c var17 = var3;
      if (!var1) {
         if (var3 == null) {
            return new com.larpclient.hu.h(a(2024, -11776), false);
         }

         var17 = var3;
      }

      if (var17.O) {
         String var4 = hu.n(this.bm);
         if (var4 != null) {
            return new com.larpclient.hu.h(var4 + " is running. One bot runs at a time.", true);
         }

         a var18 = this;
         if (!var1) {
            if (this.s1) {
               return new com.larpclient.hu.h(a(1832, 2941), true);
            }

            var18 = this;
         }

         BlockPos var5 = var18.Jj.player.blockPosition();
         int var6 = Math.max(Math.max(var3.z - var5.getX(), var5.getX() - var3.W), Math.max(var3.T - var5.getZ(), var5.getZ() - var3.q));
         int var19 = var6;
         if (!var1) {
            if (var6 > 32.0) {
               return new com.larpclient.hu.h("You are " + var6 + " blocks from the build. Walk next to it.", true);
            }

            var19 = var3.q(com.larpclient.loader.features.q0.f.b.H);
         }

         int var7;
         int var8;
         label145: {
            var7 = var19;
            var8 = var3.q(com.larpclient.loader.features.q0.f.b.K) + var3.q(com.larpclient.loader.features.q0.f.b.J);
            int var20 = var7;
            if (!var1) {
               if (var7 != 0) {
                  break label145;
               }

               var20 = var8;
            }

            if (var20 == 0) {
               return new com.larpclient.hu.h(a(1934, -6393), false);
            }
         }

         String var26;
         label139: {
            var21 = String.format(Locale.ROOT, a(1750, 24813), var7);
            int var10001 = var8;
            if (!var1) {
               if (var8 <= 0) {
                  var26 = "";
                  break label139;
               }

               var10001 = var8;
            }

            var26 = ", " + var10001 + " wrong ones are left alone";
         }

         String var9 = var21 + var26 + ".";
         int var10 = this.n(var3);
         int var22 = var10;
         if (!var1) {
            if (var10 == 0) {
               return new com.larpclient.hu.h(var9, false);
            }

            var22 = 0;
         }

         int var11 = var22;
         Iterator var12 = this.I().iterator();

         label132: {
            label199: {
               label200: {
                  while (true) {
                     if (var12.hasNext()) {
                        i var13 = (i)var12.next();
                        var23 = var13;
                        if (var1) {
                           break;
                        }

                        if (var13.dimension().equals(this.N())) {
                           var11++;
                        }

                        if (!var1) {
                           continue;
                        }
                     }

                     var24 = this;
                     if (var1) {
                        break label200;
                     }

                     var23 = this.a.getValue();
                     break;
                  }

                  if ((Boolean)var23) {
                     var25 = var11;
                     if (var1) {
                        break label132;
                     }

                     if (var11 > 0) {
                        break label199;
                     }
                  }

                  var24 = this.Wv.getValue();
               }

               var25 = (Boolean)var24;
               if (var1) {
                  break label132;
               }

               if (var25 == 0) {
                  var25 = 0;
                  break label132;
               }
            }

            var25 = 1;
         }

         int var14 = var25;
         return new com.larpclient.hu.h(var9 + String.format(Locale.ROOT, a(2013, 2866), var10), var14 == 0);
      } else {
         return new com.larpclient.hu.h(a(2024, -11776), false);
      }
   }

   private String J(int var1) {
      int var10000 = (bP ? 1 : 0);
      List var3 = pl.w(com.larpclient.s4.e$Path());
      boolean var2 = (var10000 != 0);
      List var6 = var3;
      if (!var2) {
         if (var3.isEmpty()) {
            return "No schematics in " + com.larpclient.s4.e() + ". Put .litematic or .schem files there.";
         }

         var6 = var3;
      }

      label35: {
         int var4 = var6.indexOf(((String)this.WB.getValue()).trim());
         var10000 = var4;
         if (!var2) {
            if (var4 < 0) {
               var10000 = var1;
               if (!var2) {
                  var10000 = var1 > 0 ? 0 : var3.size() - 1;
               }
               break label35;
            }

            var10000 = var4 + var1;
         }

         var10000 = Math.floorMod(var10000, var3.size());
      }

      int var5 = var10000;
      if (!var2) {
         if (this.sP) {
            return a(2025, -31753);
         }

         this.x((String)var3.get(var5));
      }

      return "Picked " + (String)var3.get(var5) + " (" + (var5 + 1) + " of " + var3.size() + ").";
   }

   private void x(String var1) {
      boolean var2 = bP;
      boolean var3 = var1.equals(((String)this.WB.getValue()).trim());
      if (!var2) {
         a var10000;
         label17: {
            this.WB.I(var1);
            if (var3) {
               var10000 = this;
               if (var2) {
                  break label17;
               }

               if (this.Q) {
                  this.Y();
               }
            }

            var10000 = this;
         }

         var10000.x();
      }
   }

   private void j(String var1) {
      a var3;
      label23: {
         boolean var2 = bP;
         boolean var10000 = a(1710, 13213).equals(var1);
         if (!var2) {
            if (var10000) {
               this.s$V();
               return;
            }

            var3 = this;
            if (var2) {
               break label23;
            }

            var10000 = this.sP;
         }

         if (var10000) {
            this.c(a(1544, -6010));
            return;
         }

         var3 = this;
      }

      var3.x(var1);
   }

   private String I() {
      boolean var1 = bP;
      Object var10000 = this;
      if (!var1) {
         if (((String)this.WB.getValue()).isBlank()) {
            return a(1938, 24950);
         }

         var10000 = this;
      }

      if (!var1) {
         if (((a)var10000).sP) {
            return a(1839, -15022);
         }

         this.Y();
         var10000 = this.WB.getValue();
      }

      return "Reloading " + ((String)var10000).trim() + ".";
   }

   private String s() {
      java.lang.String var6 = null;
      a var5 = null;
      boolean var1 = bP;
      boolean var10000 = this.sP;
      if (!var1) {
         if (this.sP) {
            this.c(a(1627, -13720));
            return a(1923, -12241);
         }

         var10000 = com.larpclient.sg.a(a(1778, -5462));
      }

      boolean var2 = var10000;
      var10000 = this.Q;
      if (!var1) {
         label79:
         if (!this.Q) {
            var5 = this;
            label88:
            if (!var1) {
               if (this.Jv == null) {
                  var5 = this;
                  if (var1) {
                     break label88;
                  }

                  if (!this.r1) {
                     var5 = this;
                     if (var1) {
                        break label88;
                     }

                     if (this.WK == null) {
                        break label79;
                     }
                  }
               }

               var5 = this;
            }

            label71: {
               if (!var1) {
                  if (((a)var5).Jv != null) {
                     var6 = this.Jv.p();
                     break label71;
                  }

                  var5 = this.WB.getValue();
               }

               var6 = ((String)var5).trim();
            }

            String var3 = var6;
            if (!var1) {
               if (this.s1) {
                  this.R(a(1588, -30931));
               }

               this.r2++;
               this.s_ = null;
               this.r1 = false;
               this.Jv = null;
               this.WK = null;
               this.rC = null;
               this.bk = false;
               this.sU = null;
               this.sl = null;
               this.W8 = null;
               this.Q = true;
            }

            String var7 = this.f();
            String var10001 = a(1711, -12279);
            Object[] var10002 = new Object[2];
            Object[] var10003 = var10002;
            byte var10004 = 0;
            String var10005 = var3;
            if (!var1) {
               var10002[0] = var3;
               var10003 = var10002;
               var10004 = 1;
               var10005 = var2 ? a(1971, -3504) : "";
            }

            var10003[var10004] = var10005;
            gw.C(var7, var10001, var10002);
            this.c("unloaded " + var3 + (var2 ? a(1601, -21136) : "") + ". Your settings are kept; pick one in the list or press Reload to load one again.");
            return "Unloaded " + var3 + (var2 ? a(1780, -24944) : ".");
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000) {
            this.c(a(1655, -264));
         }

         var10000 = var2;
      }

      return var10000 ? a(1880, -10746) : a(2015, 21948);
   }

   private String r$String() {
      Path var1 = com.larpclient.s4.e$Path();

      try {
         Files.createDirectories(var1);
      } catch (IOException var3) {
         return "Could not create " + var1 + ": " + var3.getMessage();
      }

      Blaze3D.openPath(var1);
      return "Opened " + var1 + ". Put .litematic or .schem files there, then choose one in the list.";
   }

   private String b$String() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.M()) {
            return a(1586, -14855);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.sP) {
            return a(1861, -12361);
         }

         var10000 = this;
      }

      BlockPos var2 = var10000.Jj.player.blockPosition();
      return this.h(var2.getX(), var2.getY(), var2.getZ());
   }

   private String B() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.M()) {
            return a(1586, -14855);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.sP) {
            return a(1675, 16792);
         }

         var10000 = this;
      }

      HitResult var3 = var10000.Jj.hitResult;
      HitResult var5 = var3;
      if (!var1) {
         if (!(var3 instanceof BlockHitResult)) {
            return a(2000, -11586);
         }

         var5 = var3;
      }

      BlockHitResult var2 = (BlockHitResult)var5;
      BlockHitResult var6 = var2;
      if (!var1) {
         if (var2.getType() != Type.BLOCK) {
            return a(2000, -11586);
         }

         var6 = var2;
      }

      BlockPos var4 = var6.getBlockPos().relative(var2.getDirection());
      return this.h(var4.getX(), var4.getY(), var4.getZ());
   }

   private String h(int var1, int var2, int var3) {
      this.bU.I(com.larpclient.loader.features.q0.q.D(var1, var2, var3));
      this.x();
      return "Origin set to " + var1 + " " + var2 + " " + var3 + ".";
   }

   private String X() {
      boolean var1 = bP;
      Object var10000 = this;
      if (!var1) {
         if (this.sP) {
            return a(1900, -10447);
         }

         this.bw.b();
         this.x();
         var10000 = this.bw.getValue();
      }

      return "Turned to " + (String)var10000 + " degrees.";
   }

   private String O(int var1, int var2, int var3) {
      boolean var4 = bP;
      Object var10000 = this;
      if (!var4) {
         if (this.sP) {
            return a(1861, -12361);
         }

         var10000 = this.bU.getValue();
      }

      int[] var5 = com.larpclient.loader.features.q0.q.K((String)var10000);
      return var5 == null ? a(1763, -25724) : this.h(var5[0] + var1, var5[1] + var2, var5[2] + var3);
   }

   private String U() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.M()) {
            return a(1586, -14855);
         }

         var10000 = this;
      }

      com.larpclient.loader.features.q0.a.c var2 = var10000.rC;
      com.larpclient.loader.features.q0.a.c var12 = var2;
      if (!var1) {
         if (var2 == null) {
            return this.Jv == null ? a(2027, 11205) : a(1763, -25724);
         }

         var12 = var2;
      }

      if (!var12.O) {
         return a(1904, -17075);
      }

      Map var3 = this.r(var2);
      this.c(
         "materials for "
            + this.Jv.p()
            + " ("
            + var2.q(com.larpclient.loader.features.q0.f.b.H)
            + " missing, "
            + var2.q(com.larpclient.loader.features.q0.f.b.K)
            + " wrong blocks, "
            + var2.q(com.larpclient.loader.features.q0.f.b.J)
            + " turned wrong):"
      );

      for (Entry var5 : var3.entrySet()) {
         int var6;
         String var15;
         String var10001;
         String var10002;
         label102: {
            var6 = this.p((Item)var5.getKey());
            var10001 = String.valueOf(var5.getValue());
            var10002 = R((Item)var5.getKey());
            int var10004 = var6;
            if (!var1) {
               if (var6 >= (Integer)var5.getValue()) {
                  var15 = "";
                  break label102;
               }

               var10004 = (Integer)var5.getValue() - var6;
            }

            var15 = ", short by " + var10004;
         }

         this.c("  " + var10001 + " " + var10002 + ", you carry " + var6 + var15);
         if (var1) {
            break;
         }
      }

      TreeMap var7 = new TreeMap();
      int var8 = 0;

      while (var8 < var2.Y) {
         String var10 = var2.D[var2.f[var8]];
         if (!var1) {
            if (var10 != null && !var1 && var2.V(var8) != com.larpclient.loader.features.q0.f.b.g) {
               var7.merge(pl.j((String)this.Jv.A().get(var2.f[var8])).replace(a(1321, 23537), "") + " (" + var10 + ")", 1, Integer::sum);
            }

            var8++;
         }

         if (var1) {
            break;
         }
      }

      Iterator var9 = var7.entrySet().iterator();

      while (true) {
         if (var9.hasNext()) {
            Entry var11 = (Entry)var9.next();
            this.c("  left out: " + var11.getValue() + " " + (String)var11.getKey());
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         if (var1) {
            return "Listed " + (var3.size() + var7.size()) + " materials in chat.";
         }

         if (var3.isEmpty()) {
            if (var1) {
               return "Listed " + (var7.size() + var7.size()) + " materials in chat.";
            }

            if (var7.isEmpty()) {
               return a(1836, 31537);
            }
         }
         break;
      }

      return "Listed " + (var3.size() + var7.size()) + " materials in chat.";
   }

   private String o() {
      ArrayList var6 = null;
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.M()) {
            return a(1704, 8183);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.sP) {
            return a(1820, -24036);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Q$Z()) {
            return a(1820, -24036);
         }

         var10000 = this;
      }

      com.larpclient.loader.features.q0.a.c var2 = var10000.rC;
      if (var2 == null) {
         return a(1700, -26728);
      }

      ArrayList var3 = new ArrayList(var2.Y);
      int var4 = 0;

      while (true) {
         if (var4 < var2.Y) {
            var6 = var3;
            if (var1) {
               break;
            }

            var3.add(var2.u(var4));
            var4++;
            if (!var1) {
               continue;
            }
         }

         var6 = var3;
         break;
      }

      String var5 = com.larpclient.sg.z(var6, "the " + this.Jv.p() + " schematic");
      if (!var1) {
         if (var5 != null) {
            return var5;
         }

         gw.C(this.f(), a(2009, -8443), new Object[]{var3.size(), this.Jv.p(), var2.N.origin()});
      }

      return "Auto Area Miner is mining out " + this.Jv.p() + ".";
   }

   private Map<Item, Integer> r(com.larpclient.loader.features.q0.a.c var1) {
      LinkedHashMap var14 = null;
      int var10000 = (bP ? 1 : 0);
      HashMap var3 = new HashMap();
      int var4 = 0;
      boolean var2 = (var10000 != 0);

      while (var4 < var1.Y) {
         label79: {
            label87: {
               com.larpclient.loader.features.q0.a.c var12 = var1;
               if (!var2) {
                  if (var1.V(var4) != com.larpclient.loader.features.q0.f.b.H) {
                     break label87;
                  }

                  var12 = var1;
               }

               if (!var2) {
                  if (var12.D[var1.f[var4]] != null) {
                     break label87;
                  }

                  var12 = var1;
               }

               if (!var2) {
                  if (var12.N(var4)) {
                     break label87;
                  }

                  var12 = var1;
               }

               BlockItem var6;
               label62: {
                  label88: {
                     BlockState var5 = var12.t(var4);
                     var6 = com.larpclient.loader.features.q0.f.o(var5);
                     var10000 = com.larpclient.loader.features.q0.f.I(var5);
                     if (!var2) {
                        if (var10000 == 0) {
                           break label88;
                        }

                        var10000 = (this.M() ? 1 : 0);
                     }

                     if (var2) {
                        break label62;
                     }

                     if (var10000 != 0) {
                        var10000 = com.larpclient.loader.features.q0.f.d(var5, this.Jj.level.getBlockState(var1.u(var4)));
                        break label62;
                     }
                  }

                  var10000 = 1;
               }

               int var7 = var10000;
               if (var2) {
                  break label79;
               }

               if (var6 != null && var7 > 0) {
                  var3.merge(var6, var7, Integer::sum);
               }
            }

            var4++;
         }

         if (var2) {
            break;
         }
      }

      ArrayList var8 = new ArrayList(var3.entrySet());
      var8.sort((var0, var1x) -> (Integer)var1x.getValue() - (Integer)var0.getValue());
      LinkedHashMap var9 = new LinkedHashMap();
      Iterator var10 = var8.iterator();

      while (true) {
         if (var10.hasNext()) {
            Entry var11 = (Entry)var10.next();
            var14 = var9;
            if (var2) {
               break;
            }

            var9.put((Item)var11.getKey(), (Integer)var11.getValue());
            if (!var2) {
               continue;
            }
         }

         var14 = var9;
         break;
      }

      return var14;
   }

   private static String R(Item var0) {
      return new ItemStack(var0).getHoverName().getString();
   }

   private int p(Item var1) {
      net.minecraft.world.item.ItemStack var6 = null;
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (!this.M()) {
            return 0;
         }

         var10000 = this;
      }

      Inventory var3 = var10000.Jj.player.getInventory();
      int var4 = 0;
      int var5 = 0;

      while (true) {
         if (var5 < 36) {
            var6 = var3.getItem(var5);
            if (var2) {
               break;
            }

            label37: {
               int var7 = (var6.is(var1) ? 1 : 0);
               if (!var2) {
                  if (var7 == 0) {
                     break label37;
                  }

                  var7 = var4 + var3.getItem(var5).getCount();
               }

               var4 = var7;
            }

            var5++;
            if (!var2) {
               continue;
            }
         }

         var6 = this.Jj.player.getOffhandItem();
         break;
      }

      int var8 = (var6.is(var1) ? 1 : 0);
      if (!var2) {
         if (var8 != 0) {
            var4 += this.Jj.player.getOffhandItem().getCount();
         }

         var8 = var4;
      }

      return var8;
   }

   private void x() {
      com.larpclient.rm.L();
   }

   public void schematicChanged() {
      this.Y();
   }

   public void placementChanged() {
      this.bk = true;
   }

   public void clientTick() {
      this.P$V();
      this.n$V();
   }

   public void chat(Component var1) {
      if (this.bz.s()) {
         com.larpclient.loader.features.q0.v.E(var1);
      }
   }

   private void Y() {
      this.Q = false;
      int var2 = ++this.r2;
      String var3 = ((String)this.WB.getValue()).trim();
      this.Jv = null;
      boolean var10000 = bP;
      this.WK = null;
      boolean var1 = var10000;
      this.rC = null;
      this.bk = true;
      this.Jl = var3;
      String var6 = var3;
      if (!var1) {
         if (var3.isEmpty()) {
            this.r1 = false;
            return;
         }

         var6 = var3;
      }

      label31: {
         label35: {
            String var10001 = "/";
            if (!var1) {
               if (var6.contains("/")) {
                  break label31;
               }

               var6 = var3;
               if (var1) {
                  break label35;
               }

               var10001 = "\\";
            }

            if (var6.contains(var10001)) {
               break label31;
            }

            var6 = var3;
         }

         if (!var6.contains(a(1948, -13397))) {
            this.r1 = true;
            Path var4 = com.larpclient.s4.e().resolve(var3);
            Thread var5 = new Thread(
               () -> {
                  boolean var4x = bP;

                  com.larpclient.loader.features.q0.a.q var5x;
                  try {
                     label27: {
                        if (!Files.isRegularFile(var4)) {
                           var5x = new com.larpclient.loader.features.q0.a.q(var3, null, a(2003, 8416));
                           if (!var4x) {
                              break label27;
                           }
                        }

                        var5x = new com.larpclient.loader.features.q0.a.q(var3, pl.N(var4), null);
                     }
                  } catch (IOException | RuntimeException var7) {
                     var5x = new com.larpclient.loader.features.q0.a.q(
                        var3, null, var7.getMessage() == null ? var7.getClass().getSimpleName() : var7.getMessage()
                     );
                  }

                  if (var2 == this.r2) {
                     this.s_ = var5x;
                  }
               },
               a(1762, -22463)
            );
            var5.setDaemon(true);
            var5.start();
            return;
         }
      }

      this.WK = a(1817, -14524);
   }

   private void P$V() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         this.R$V();
         if (this.Q) {
            var10000 = this;
            if (!var1) {
               if (!this.s1) {
                  return;
               }

               var10000 = this;
            }

            var10000.R(a(1588, -30931));
            return;
         }

         var10000 = this;
      }

      label145: {
         label144: {
            com.larpclient.loader.features.q0.a.q var2 = var10000.s_;
            if (!var1) {
               if (var2 == null) {
                  break label144;
               }

               var10000 = this;
               if (var1) {
                  break label145;
               }

               this.s_ = null;
               this.r1 = false;
            }

            label139:
            if (var2.file().equals(this.Jl)) {
               var10000 = this;
               if (!var1) {
                  this.Jv = var2.schematic();
                  this.WK = var2.error();
                  this.bk = true;
                  if (this.Jv != null) {
                     gw.C(this.f(), a(1554, 11767), new Object[]{var2.file(), this.Jv.M(), this.Jv.R(), this.Jv.F().size(), this.Jv.A().size()});
                     if (!var1) {
                        break label139;
                     }
                  }

                  var10000 = this;
               }

               gw.C(var10000.f(), a(1781, 25754), new Object[]{var2.file(), this.WK});
            }
         }

         var10000 = this;
      }

      label128:
      if (!var1) {
         if (var10000.Jv == null) {
            var10000 = this;
            if (var1) {
               break label128;
            }

            if (!this.r1) {
               var10000 = this;
               if (var1) {
                  break label128;
               }

               if (this.WK == null) {
                  var10000 = this;
                  if (var1) {
                     break label128;
                  }

                  if (!((String)this.WB.getValue()).isBlank()) {
                     this.Y();
                     return;
                  }
               }
            }
         }

         var10000 = this;
      }

      label115:
      if (!var1) {
         if (var10000.bk) {
            this.bk = false;
            com.larpclient.pl.f var3 = this.S();
            this.rC = this.Jv != null && var3 != null ? new com.larpclient.loader.features.q0.a.c(this.Jv, var3) : null;
            var10000 = this;
            if (var1) {
               break label115;
            }

            if (this.rC != null) {
               gw.a(
                  this.f(),
                  a(1622, 26771),
                  new Object[]{var3.origin(), this.G(), this.rC.z + " " + this.rC.S + " " + this.rC.T, this.rC.W + " " + this.rC.L + " " + this.rC.q}
               );
            }
         }

         var10000 = this;
      }

      com.larpclient.loader.features.q0.a.c var4 = var10000.rC;
      com.larpclient.loader.features.q0.a.c var7 = var4;
      if (!var1) {
         if (var4 != this.sl) {
            var10000 = this;
            if (!var1) {
               if (this.s1) {
                  this.R(a(1309, -31187));
               }

               var10000 = this;
            }

            var10000.i(var4);
         }

         var7 = var4;
      }

      com.larpclient.loader.features.q0.a.c var10001;
      label161: {
         label100:
         if (var7 != null) {
            Object var9 = this;
            if (!var1) {
               if (!this.M()) {
                  break label100;
               }

               var10000 = this;
               var10001 = var4;
               if (var1) {
                  break label161;
               }

               this.W(var4);
               var9 = var4.o;
            }

            if (var9 != this.Jj.level) {
               var4.o = this.Jj.level;
               var4.y = 0;
               var4.O = false;
               Arrays.fill(var4.X, 0);
               var4.e.clear();
            }

            var10000 = this;
            var10001 = var4;
            break label161;
         }

         var10000 = this;
         if (!var1) {
            if (!this.s1) {
               return;
            }

            var10000 = this;
         }

         var10000.R(a(1764, 15468));
         return;
      }

      var10000.b(var10001, 4096);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private com.larpclient.pl.f S() {
      boolean var1;
      int[] var2;
      int var3;
      label52: {
         boolean var10000 = bP;
         var2 = com.larpclient.loader.features.q0.q.K((String)this.bU.getValue());
         var1 = var10000;
         Object var9 = var2;
         if (!var1) {
            if (var2 == null) {
               return null;
            }

            try {
               var9 = this.bw.getValue();
            } catch (NumberFormatException var8) {
               var3 = 0;
               break label52;
            }
         }

         try {
            var3 = Integer.parseInt((String)var9);
         } catch (NumberFormatException var7) {
            var3 = 0;
         }
      }

      int var10;
      String var5 = (String)this.bJ.getValue();
      byte var6 = -1;
      var10 = var5.hashCode();
      label44:
      if (!var1) {
         switch (var10) {
            case 88:
               var10 = (var5.equals("X") ? 1 : 0);
               if (var1) {
                  break label44;
               }

               if (var10 == 0) {
                  break;
               }

               var6 = 0;
               if (!var1) {
                  break;
               }
            case 90:
               var10 = (var5.equals("Z") ? 1 : 0);
               if (var1) {
                  break label44;
               }

               if (var10 != 0) {
                  var6 = 1;
               }
         }

         var10 = var6;
      }
      g var4 = switch (var10) {
         case 0 -> com.larpclient.pl.g.S;
         case 1 -> com.larpclient.pl.g.e;
         default -> com.larpclient.pl.g.l;
      };
      return new com.larpclient.pl.f(var2[0], var2[1], var2[2], var3, var4);
   }

   private void b(com.larpclient.loader.features.q0.a.c var1, int var2) {

      Boolean var26 = null;
      boolean var3 = bP;
      if (var1.Y != 0) {
         MutableBlockPos var4 = new MutableBlockPos();
         double var5 = (Double)this.Wy.getValue();
         double var7 = this.Jj.player.getX();
         double var9 = this.Jj.player.getY();
         double var11 = this.Jj.player.getZ();
         int var13 = 0;

         while (var13 < var2) {
            label92: {
               label100: {
                  com.larpclient.loader.features.q0.a.c var10000;
                  int var10001;
                  label101: {
                     label102: {
                        int var14 = var1.y;
                        com.larpclient.loader.features.q0.f.b var15 = this.V(var1, var14, var4);
                        var10000 = var1;
                        label88:
                        if (!var3) {
                           var1.X[var15.ordinal()]++;
                           if (var15 != com.larpclient.loader.features.q0.f.b.n) {
                              var10000 = var1;
                              if (var3) {
                                 break label88;
                              }

                              if (var1.t(var14) != null) {
                                 var26 = var4.getX();
                                 if (var3) {
                                    break label102;
                                 }

                                 double var16 = (double)(var26 ? 1 : 0) + 0.5 - var7;
                                 double var18 = var4.getY() + 0.5 - var9;
                                 double var20 = var4.getZ() + 0.5 - var11;
                                 double var22 = var16 * var16 + var18 * var18 + var20 * var20;
                                 label82:
                                 if (var22 <= var5 * var5) {
                                    label104: {
                                       Object var27 = var15;
                                       if (!var3) {
                                          if (var15 != com.larpclient.loader.features.q0.f.b.g) {
                                             break label104;
                                          }

                                          var27 = this.Wr.getValue();
                                       }

                                       var26 = (Boolean)var27;
                                       if (var3) {
                                          break label102;
                                       }

                                       if ((var26 ? 1 : 0) == 0) {
                                          break label82;
                                       }
                                    }

                                    var10000 = var1;
                                    if (var3) {
                                       break label88;
                                    }

                                    var1.e.add(new long[]{(long)var22, var14});
                                    if (var1.e.size() > 2048) {
                                       var1.e.poll();
                                    }
                                 }
                              }
                           }

                           var10000 = var1;
                        }

                        var10001 = var10000.y + 1;
                        if (var3) {
                           break label101;
                        }

                        var26 = ((((var10000.y = var10001 != 0) != 0) ? 1 : 0) != 0);
                     }

                     if (var26 < var1.Y) {
                        break label100;
                     }

                     var1.y = 0;
                     System.arraycopy(var1.X, 0, var1.v, 0, var1.v.length);
                     Arrays.fill(var1.X, 0);
                     var10000 = var1;
                     var10001 = 1;
                  }

                  var10000.O = (var10001 != 0);
                  int[] var24 = new int[var1.e.size()];
                  int var17 = 0;
                  Iterator var28 = var1.e.iterator();

                  label57:
                  while (true) {
                     Iterator var25 = var28;

                     while (true) {
                        if (!var25.hasNext()) {
                           break label57;
                        }

                        var28 = var25;
                        if (var3) {
                           break;
                        }

                        long[] var19 = (long[])var25.next();
                        var24[var17++] = (int)var19[1];
                        if (var3) {
                           break label57;
                        }
                     }
                  }

                  var1.k = var24;
                  if (var3) {
                     break label92;
                  }

                  var1.e.clear();
                  if (var1.Y < var2) {
                     break;
                  }
               }

               var13++;
            }

            if (var3) {
               break;
            }
         }
      }
   }

   private com.larpclient.loader.features.q0.f.b V(com.larpclient.loader.features.q0.a.c var1, int var2, MutableBlockPos var3) {
      com.larpclient.loader.features.q0.f.b var6;
      label23: {
         boolean var10000 = bP;
         var3.set(var1.B[var2]);
         BlockState var5 = var1.t(var2);
         boolean var4 = var10000;
         if (!this.Jj.level.hasChunkAt(var3)) {
            var6 = com.larpclient.loader.features.q0.f.b.n;
            if (!var4) {
               break label23;
            }
         }

         BlockState var7 = var5;
         if (!var4) {
            if (var5 == null) {
               var6 = com.larpclient.loader.features.q0.f.b.g;
               if (!var4) {
                  break label23;
               }
            }

            var7 = var5;
         }

         var6 = com.larpclient.loader.features.q0.f.a(var7, this.Jj.level.getBlockState(var3));
      }

      var1.h[var2] = (byte)var6.ordinal();
      return var6;
   }

   public void enable(Runnable var1) {
      a var9 = null;
      int var10000 = (bP ? 1 : 0);
      var1.run();
      boolean var2 = (var10000 != 0);
      this.Z();
      this.bA = 0;
      a var8 = this;
      if (!var2) {
         this.W8 = null;
         if (this.rs != null) {
            String var6 = this.rs;
            if (!var2) {
               this.rs = null;
               if (this.rx) {
                  this.rx = false;
                  this.by = 0L;
                  this.U("stocking stopped earlier because " + var6 + ". Press Stock materials to go on");
                  return;
               }

               this.U("it stopped earlier because " + var6 + ". Turn it on again to carry on");
            }

            return;
         }

         var8 = this;
      }

      label94: {
         if (!var2) {
            if (var8.W != 3) {
               var9 = this;
               if (var2) {
                  break label94;
               }

               if (this.W != 2) {
                  this.Wc = 0;
                  var9 = this;
                  break label94;
               }
            }

            var8 = this;
         }

         label80: {
            label95: {
               ServerData var3 = var8.Jj.getCurrentServer();
               ServerData var10 = var3;
               if (!var2) {
                  if (var3 == null) {
                     break label95;
                  }

                  var10 = this.W_;
               }

               if (!var2) {
                  if (var10 == null) {
                     break label95;
                  }

                  var10 = var3;
               }

               var10000 = (var10.ip.equalsIgnoreCase(this.W_.ip) ? 1 : 0);
               if (var2) {
                  break label80;
               }

               if (var10000 != 0) {
                  var10000 = ((((1 != 0) ? 1 : 0) != 0) ? 1 : 0);
                  break label80;
               }
            }

            var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
         }

         boolean var4 = var10000;
         if (!var2) {
            this.W = 0;
            this.W_ = null;
            if (!var4) {
               this.U(a(1687, -23077));
               return;
            }

            this.bS = System.currentTimeMillis() + 3000L;
            gw.C(this.f(), a(1949, 4313), new Object[]{3000L});
            this.h(a(1877, -6274));
         }

         return;
      }

      var9.JB = false;
      long var13;
      var10000 = (var13 = System.currentTimeMillis() - this.by - 2000L) == 0L ? 0 : (var13 < 0L ? -1 : 1);
      if (!var2) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      int var5 = var10000;
      this.by = 0L;
      String var7 = hu.n(this.bm);
      if (!var2) {
         if (var7 == null) {
            if (var5 != 0) {
               this.s$V();
               return;
            }

            this.m();
            return;
         }

         this.U("turn off " + var7 + " first; one bot runs at a time");
      }
   }

   private void m() {
      a var18 = null;
      com.larpclient.loader.features.q0.a.c var20 = null;
      com.larpclient.loader.features.q0.a.c var23 = null;
      a var25 = null;
      boolean var1 = bP;
      int var10000 = (this.s1 ? 1 : 0);
      if (!var1) {
         if (this.s1) {
            this.U(a(1560, 23814));
            return;
         }

         var10000 = (com.larpclient.sg.m() ? 1 : 0);
      }

      label255: {
         if (!var1) {
            if (var10000 != 0) {
               this.U(a(1936, 4168));
               return;
            }

            var18 = this;
            if (var1) {
               break label255;
            }

            var10000 = (this.Q ? 1 : 0);
         }

         if (var10000 != 0) {
            this.U(a(1591, -13450));
            return;
         }

         var18 = this;
      }

      if (!var1) {
         if (var18.Jv == null) {
            String var27;
            label135: {
               a var26 = this;
               if (!var1) {
                  if (this.WK == null) {
                     var27 = a(1991, -26992);
                     break label135;
                  }

                  var26 = this;
               }

               var27 = "the schematic did not load: " + var26.WK;
            }

            this.U(var27);
            return;
         }

         var18 = this;
      }

      if (!var1) {
         if (var18.bk) {
            this.P$V();
         }

         var18 = this;
      }

      com.larpclient.loader.features.q0.a.c var2 = var18.rC;
      if (!var1) {
         if (var2 != null) {
            label237: {
               label236: {
                  label258: {
                     BlockPos var3 = this.Jj.player.blockPosition();
                     double var4 = Math.max(Math.max(var2.z - var3.getX(), var3.getX() - var2.W), Math.max(var2.T - var3.getZ(), var3.getZ() - var2.q));
                     double var30;
                     var10000 = (var30 = var4 - 32.0) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                     if (!var1) {
                        if (var10000 > 0) {
                           this.U("stand next to the build to start (you are " + (int)var4 + " blocks away)");
                           return;
                        }

                        var20 = var2;
                        if (var1) {
                           break label258;
                        }

                        var10000 = (var2.O ? 1 : 0);
                     }

                     if (var10000 == 0) {
                        break label236;
                     }

                     var20 = var2;
                  }

                  if (var20.Y > 200000) {
                     break label237;
                  }
               }

               this.b(var2, var2.Y);
            }

            this.sP = true;
            this.rV = this.Jj.level;
            this.W9 = this.Jj.player;
            this.sK.e();
            this.WQ = System.currentTimeMillis();
            this.Jw = var2.q(com.larpclient.loader.features.q0.f.b.H);
            this.b9 = var2.q(com.larpclient.loader.features.q0.f.b.g);
            this.c(
               "building "
                  + this.Jv.p()
                  + " at "
                  + var2.N.origin()
                  + this.G()
                  + ": "
                  + this.Jw
                  + " blocks to place, "
                  + var2.q(com.larpclient.loader.features.q0.f.b.g)
                  + " already done."
            );
            ArrayList var6 = new ArrayList();
            Map var7 = this.r(var2);
            ArrayList var8 = new ArrayList();
            Iterator var9 = var7.entrySet().iterator();

            while (true) {
               if (var9.hasNext()) {
                  Entry var10 = (Entry)var9.next();
                  var10000 = this.p((Item)var10.getKey());
                  if (var1) {
                     break;
                  }

                  int var11 = var10000;
                  if (!var1 && var11 < (Integer)var10.getValue()) {
                     var8.add((Integer)var10.getValue() - var11 + " " + R((Item)var10.getKey()));
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var10000 = 0;
               break;
            }

            int var13 = var10000;
            Iterator var14 = this.I().iterator();

            label207: {
               while (true) {
                  if (var14.hasNext()) {
                     i var16 = (i)var14.next();
                     if (var1) {
                        break;
                     }

                     if (var16.dimension().equals(this.N())) {
                        var13++;
                     }

                     if (!var1) {
                        continue;
                     }
                  }

                  var10000 = (var8.isEmpty() ? 1 : 0);
                  if (var1) {
                     break label207;
                  }

                  if (var10000 == 0) {
                     String var28;
                     String var10001;
                     label197: {
                        var10001 = String.join(a(1931, -6983), var8.subList(0, Math.min(4, var8.size())));
                        ArrayList var10002 = var8;
                        if (!var1) {
                           if (var8.size() <= 4) {
                              var28 = "";
                              break label197;
                           }

                           var10002 = var8;
                        }

                        var28 = " and " + (var10002.size() - 4) + " more";
                     }

                     String var29;
                     label191: {
                        label264: {
                           int var10003 = (Boolean)this.a.getValue();
                           if (!var1) {
                              if (var10003 == 0) {
                                 break label264;
                              }

                              var10003 = var13;
                           }

                           if (!var1) {
                              if (var10003 <= 0) {
                                 break label264;
                              }

                              var10003 = var13;
                           }

                           var29 = " (it restocks from " + var10003 + " marked " + (var13 == 1 ? a(1909, 7989) : a(1654, -29873));
                           break label191;
                        }

                        var29 = "";
                     }

                     var6.add("you are short of " + var10001 + var28 + var29);
                  }
                  break;
               }

               var10000 = var2.q(com.larpclient.loader.features.q0.f.b.K) + var2.q(com.larpclient.loader.features.q0.f.b.J);
            }

            int var15 = var10000;
            int var17 = 0;
            int var12 = 0;

            label174: {
               while (true) {
                  if (var12 < var2.Y) {
                     var23 = var2;
                     if (var1) {
                        break;
                     }

                     label168: {
                        if (!var1) {
                           if (var2.V(var12) != com.larpclient.loader.features.q0.f.b.J) {
                              break label168;
                           }

                           var23 = var2;
                        }

                        if ((com.larpclient.loader.features.q0.f.F(var23.t(var12), this.Jj.level.getBlockState(var2.u(var12))) ? 1 : 0) > 0) {
                           var17++;
                        }
                     }

                     var12++;
                     if (!var1) {
                        continue;
                     }
                  }

                  var10000 = var15;
                  if (!var1) {
                     if (var15 > var17) {
                        var6.add(var15 - var17 + " cells hold another block or face the wrong way; they are left as they are");
                     }

                     var10000 = var17;
                  }

                  if (var1) {
                     break label174;
                  }

                  if (var10000 > 0) {
                     this.c(var17 + " blocks are set by right clicks (repeater delays, comparator modes, notes, open doors or levers).");
                  }

                  var23 = this.rw.getValue();
                  break;
               }

               var10000 = (Boolean)var23;
            }

            label155:
            if (!var1) {
               if (var10000 != 0) {
                  var10000 = com.larpclient.loader.features.q0.u.J(var0 -> var0.get(DataComponents.FOOD) != null);
                  if (var1) {
                     break label155;
                  }

                  if (var10000 < 0) {
                     var6.add(a(1692, 5986));
                  }
               }

               var10000 = (var6.isEmpty() ? 1 : 0);
            }

            label267: {
               if (!var1) {
                  if (var10000 == 0) {
                     this.c("heads up: " + String.join(a(1853, 19983), var6) + ".");
                  }

                  gw.C(
                     this.f(),
                     a(1310, 29525),
                     new Object[]{
                        this.Jv.p(),
                        var2.N.origin(),
                        this.G(),
                        this.Jw,
                        var2.q(com.larpclient.loader.features.q0.f.b.g),
                        var15,
                        var2.z,
                        var2.S,
                        var2.T,
                        var2.W,
                        var2.L,
                        var2.q
                     }
                  );
                  var25 = this;
                  if (var1) {
                     break label267;
                  }

                  gw.C(this.f(), a(1639, 28835), new Object[]{this.J().toShortString()});
                  var10000 = this.Jw;
               }

               if (var10000 != 0) {
                  return;
               }

               var25 = this;
            }

            var25.k();
            return;
         }

         this.U(a(1706, 12560));
      }
   }

   public void disable(Runnable var1) {
      boolean var2;
      a var10000;
      label106: {
         label109: {
            var2 = bP;
            var10000 = this;
            label104:
            if (!var2) {
               if (this.P()) {
                  var10000 = this;
                  if (var2) {
                     break label104;
                  }

                  if (this.sP) {
                     var10000 = this;
                     if (var2) {
                        break label104;
                     }

                     if (this.W != 0) {
                        gw.C(this.f(), a(1787, -2101), new Object[]{this.bA});
                        if (!var2) {
                           break label109;
                        }
                     }
                  }
               }

               var10000 = this;
            }

            if (var2) {
               break label106;
            }

            if (var10000.P()) {
               var10000 = this;
               if (var2) {
                  break label106;
               }

               if (this.sP) {
                  this.rs = a(1630, -22144);
                  this.rx = this.n;
                  gw.C(this.f(), a(1944, 12775), new Object[]{this.bA, this.rs});
               }
            }
         }

         var1.run();
         com.larpclient.rj.A(this.bm);
         qt.P(this.bm);
         var10000 = this;
      }

      List var4 = var10000.Jd;
      if (!var2) {
         if (!var10000.Jd.isEmpty()) {
            BlockPos var3 = this.Jd.getFirst();
            this.c(
               "left "
                  + this.Jd.size()
                  + " temporary "
                  + (this.Jd.size() == 1 ? a(1824, 28418) : a(1734, -12280))
                  + " in the pillar at "
                  + var3.toShortString()
                  + "."
            );
            gw.C(this.f(), a(1719, 19253), new Object[]{this.Jd.size(), var3.toShortString()});
         }

         var4 = this.WV;
      }

      if (!var2) {
         if (!var4.isEmpty()) {
            this.c(
               "left "
                  + this.WV.size()
                  + " temporary "
                  + (this.WV.size() == 1 ? a(1668, 11657) : a(1299, 14746))
                  + " in the tower at "
                  + this.WV.getFirst().toShortString()
                  + "."
            );
            gw.C(this.f(), a(1717, -17431), new Object[]{this.WV.size(), this.WV.getFirst().toShortString()});
         }

         var4 = this.sX;
      }

      label110: {
         if (!var2) {
            if (!var4.isEmpty()) {
               this.c(
                  "left "
                     + this.sX.size()
                     + " temporary "
                     + (this.sX.size() == 1 ? a(1668, 11657) : a(1299, 14746))
                     + " starting at "
                     + this.sX.getFirst().toShortString()
                     + "."
               );
               gw.C(this.f(), a(1285, 27972), new Object[]{this.sX.size(), this.sX.getFirst().toShortString()});
            }

            var10000 = this;
            if (var2) {
               break label110;
            }

            var4 = this.WM;
         }

         if (!var4.isEmpty()) {
            this.c(
               "left "
                  + this.WM.size()
                  + " temporary walkway "
                  + (this.WM.size() == 1 ? a(1668, 11657) : a(1299, 14746))
                  + " at "
                  + this.WM.getFirst().toShortString()
                  + "."
            );
            gw.C(this.f(), a(1905, -9667), new Object[]{this.WM.size(), this.WM.getFirst().toShortString()});
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.JE.isEmpty()) {
            this.c(
               "left "
                  + this.JE.size()
                  + " temporary "
                  + (this.JE.size() == 1 ? a(1668, 11657) : a(1299, 14746))
                  + " at "
                  + this.JE.getFirst().toShortString()
                  + "."
            );
            gw.C(this.f(), a(1858, -24597), new Object[]{this.JE.size(), this.JE.getFirst().toShortString()});
         }

         this.sK.A();
         var10000 = this;
      }

      var10000.Z();
   }

   private void Z() {
      this.c$V();
      this.WJ = null;
      this.WC = null;
      this.bl = null;
      this.JM = null;
      this.sQ = false;
      boolean var10000 = bP;
      this.J4 = null;
      boolean var1 = var10000;
      this.sT = null;
      this.Wd.clear();
      this.bL.clear();
      this.C = -1;
      this.sj = this.Wl = this.rn = this.JG = this.Wn = this.sp = 0;
      this.sP = false;
      this.rV = this.W9 = null;
      this.bQ.clear();
      this.y.clear();
      this.Jc.clear();
      this.J6.clear();
      this.ss.clear();
      this.JA.clear();
      this.sH.clear();
      this.Jg.clear();
      this.rJ = null;
      this.rb.clear();
      this.JS = -1000000000;
      this.x.clear();
      this.r5.clear();
      this.Wg.clear();
      this.rF.clear();
      this.Jz = null;
      this.s = this.sd = -1000000000;
      this.J_ = this.Z = 0;
      this.rp.clear();
      this.h = a.u.d;
      this.WR = null;
      this.JU = null;
      a var2 = this;
      Object var10001 = null;
      if (!var1) {
         this.J0 = null;
         this.Jd.clear();
         this.rm.clear();
         this.J9 = this.Jy = this.R = this.V = 0;
         this.WM.clear();
         this.bV = null;
         this.WN = null;
         this.Jb = 0;
         this.bs = Float.NaN;
         this.W2 = this.J5 = 0.0F;
         this.rI = this.rO = this.E = this.sv = 0;
         this.b5 = this.sA = -1000000000;
         this.JN = this.L = false;
         this.s6 = null;
         this.H.clear();
         this.I.clear();
         this.ry.clear();
         this.su = false;
         this.bb.clear();
         this.JX = 0;
         this.bj = -1;
         this.bE = this.sw = null;
         this.r9 = null;
         this.WV.clear();
         this.rD = 0;
         this.JR.clear();
         this.sD = 0;
         this.rr = false;
         this.sg = this.sJ = 0;
         this.sX.clear();
         this.p = null;
         this.rv = 0;
         this.A = 0;
         this.m = null;
         this.U = null;
         this.JE.clear();
         this.u.clear();
         this.S = this.z = this.bO = this.bp = this.sG = this.Ww = 0;
         this.sm.clear();
         this.WG = Long.MIN_VALUE;
         this.J = Long.MIN_VALUE;
         this.bH = false;
         this.Jx.clear();
         this.T = null;
         this.WH = null;
         this.r7.clear();
         this.r0.clear();
         this.bT.clear();
         this.bd.clear();
         this.rq.clear();
         this.Wk.clear();
         this.rA = this.JD = this.si = this.g = this.rh = 0;
         this.s2 = -1000000000;
         this.b8 = Integer.MAX_VALUE;
         this.re = 0;
         this.bu = -1;
         this.sS = Integer.MIN_VALUE;
         this.bX = -1;
         this.rY = 0;
         this.JP = this.Jr = false;
         this.sc = null;
         this.JV = null;
         this.WF = -1000000000;
         if (this.bz.s()) {
            this.bz.D(a(1736, 29789));
         }

         this.bR = null;
         this.bG = 0L;
         this.JO = this.bn = 0;
         this.sO = false;
         this.ro.clear();
         this.n = this.JQ = false;
         this.Wh = null;
         this.ru.clear();
         this.ra.clear();
         this.W1.clear();
         this.bK.clear();
         this.WX.clear();
         this.j.clear();
         this.W4.clear();
         this.JI.clear();
         this.Jm.clear();
         this.rl.clear();
         this.JC.clear();
         this.WA.clear();
         this.W0 = 0;
         this.bF = null;
         this.Jn = -1000000000;
         this.JT.clear();
         this.bS = 0L;
         this.b7 = null;
         this.rP = null;
         this.sM = 0;
         this.bM = -1000000000;
         this.B = -1;
         this.f = 0;
         this.o = -1000000000;
         this.Ju = -1000000000;
         this.rz = this.b9 = this.JL = 0;
         this.rc.V();
         this.w = null;
         this.br = -1000000000;
         this.Je = List.of();
         var2 = this;
         var10001 = null;
      }

      var2.sz = (BlockPos)var10001;
      this.b4.X();
      this.Y.q();
      this.bq = Vec3.ZERO;
      this.sI = this.sW = this.JJ = false;
      this.ri = Integer.MIN_VALUE;
      this.G = "";
      this.Jw = 0;
   }

   public void tick() {
      a var10001 = null;
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         this.sr++;
         this.bq = Vec3.ZERO;
         this.sI = this.sW = this.JJ = false;
         if (!this.sP) {
            var10000 = this;
            if (!var1) {
               if (this.bS == 0L) {
                  return;
               }

               var10000 = this;
            }

            var10000.S();
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         label407:
         if (var10000.Jj.level == this.rV) {
            var10000 = this;
            if (!var1) {
               if (this.Jj.player != this.W9) {
                  break label407;
               }

               var10000 = this;
            }

            com.larpclient.loader.features.q0.a.c var2;
            int var25;
            label416: {
               label417: {
                  var2 = var10000.rC;
                  if (!var1) {
                     if (var2 == null) {
                        this.U(a(1816, -2339));
                        return;
                     }

                     var10000 = this;
                     var10001 = this;
                     if (var1) {
                        break label417;
                     }

                     this.ri = this.Jj.player.tickCount;
                  }

                  var10000 = this;
                  if (!this.Jj.player.isShiftKeyDown()) {
                     var25 = -1000000000;
                     break label416;
                  }

                  var10001 = this;
               }

               if (!var1) {
                  if (var10001.Wo == -1000000000) {
                     var25 = this.Jj.player.tickCount;
                     break label416;
                  }

                  var10001 = this;
               }

               var25 = var10001.Wo;
            }

            var10000.Wo = var25;
            if (!var1) {
               label453: {
                  label377: {
                     this.q$V();
                     if (this.JV == null) {
                        var10000 = this;
                        if (!var1) {
                           if (!(Boolean)this.rW.getValue()) {
                              break label377;
                           }

                           var10000 = this;
                        }

                        if (var1) {
                           break label453;
                        }

                        if (!var10000.O$Z()) {
                           break label377;
                        }
                     }

                     var10000 = this;
                     break label453;
                  }

                  label422: {
                     String var3 = com.larpclient.loader.features.q0.u.g();
                     Object var9 = var3;
                     if (!var1) {
                        if (var3 != null) {
                           this.l();
                           this.sK.W();
                           this.b4.X();
                           this.sI = true;
                           this.h(var3 + ": swimming up");
                           return;
                        }

                        var10000 = this;
                        if (var1) {
                           break label422;
                        }

                        var9 = this.rw.getValue();
                     }

                     if ((Boolean)var9) {
                        var10000 = this;
                        if (var1) {
                           break label422;
                        }

                        if (this.sK.G(10)) {
                           this.l();
                           this.h(a(1825, 29662));
                           return;
                        }
                     }

                     var10000 = this;
                  }

                  label349: {
                     label424: {
                        Screen var5 = var10000.Jj.gui.screen();
                        Screen var11 = var5;
                        if (!var1) {
                           if (!(var5 instanceof AbstractSignEditScreen)) {
                              break label424;
                           }

                           var11 = var5;
                        }

                        AbstractSignEditScreen var4 = (AbstractSignEditScreen)var11;
                        var10000 = this;
                        if (var1) {
                           break label349;
                        }

                        if (this.Jj.player.tickCount - this.bM < 40) {
                           var4.onClose();
                           return;
                        }
                     }

                     var10000 = this;
                  }

                  label339:
                  if (!var1) {
                     if (var10000.Jz != null) {
                        var10000 = this;
                        if (var1) {
                           break label339;
                        }

                        if (this.O(var2)) {
                           return;
                        }
                     }

                     var10000 = this;
                  }

                  label322:
                  if (!var1) {
                     label329:
                     if (var10000.T == ((com.larpclient.loader.features.q0.a.z)null).m) {
                        var10000 = this;
                        if (!var1) {
                           if (this.n) {
                              var10000 = this;
                              if (var1) {
                                 break label322;
                              }

                              if (this.N$Z()) {
                                 return;
                              }
                              break label329;
                           }

                           var10000 = this;
                        }

                        if (var1) {
                           break label322;
                        }

                        if (var10000.I$Z(var2)) {
                           return;
                        }
                     }

                     var10000 = this;
                  }

                  label311:
                  if (!var1) {
                     if (var10000.WJ == ((com.larpclient.loader.features.q0.a.v)null).R) {
                        var10000 = this;
                        if (var1) {
                           break label311;
                        }

                        if (this.h$Z()) {
                           return;
                        }
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.bR != null) {
                        this.K();
                        return;
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (!var10000.q()) {
                        this.t();
                        this.h(this.Jj.gui.screen() != null ? a(1658, -4446) : a(1854, 28318));
                        return;
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.t$Z()) {
                        this.t();
                        this.b4.X();
                        this.Y.q();
                        this.h(a(1624, -2206));
                        return;
                     }

                     var10000 = this;
                  }

                  label428: {
                     if (!var1) {
                        if (var10000.Jj.gui.screen() instanceof AbstractContainerScreen) {
                           this.t();
                           this.h(a(1545, -8913));
                           return;
                        }

                        var10000 = this;
                        if (var1) {
                           break label428;
                        }

                        this.f(var2);
                        var10000 = this;
                     }

                     if (var10000.m$Z()) {
                        this.H$V();
                        return;
                     }

                     var10000 = this;
                  }

                  label430: {
                     com.larpclient.loader.features.q0.a.b var14 = var10000.J0;
                     if (!var1) {
                        if (var10000.J0 == ((com.larpclient.loader.features.q0.a.b)null).M) {
                           this.U(var2);
                           return;
                        }

                        var10000 = this;
                        if (var1) {
                           break label430;
                        }

                        var14 = this.J0;
                     }

                     if (var14 == ((com.larpclient.loader.features.q0.a.b)null).E) {
                        this.j();
                        return;
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.J0 == ((com.larpclient.loader.features.q0.a.b)null).l) {
                        this.i();
                        return;
                     }

                     var10000 = this;
                  }

                  label432: {
                     com.larpclient.loader.features.q0.a.b var16 = var10000.J0;
                     if (!var1) {
                        if (var10000.J0 == ((com.larpclient.loader.features.q0.a.b)null).Z) {
                           this.D();
                           return;
                        }

                        var10000 = this;
                        if (var1) {
                           break label432;
                        }

                        var16 = this.J0;
                     }

                     if (var16 == ((com.larpclient.loader.features.q0.a.b)null).Q) {
                        this.A();
                        return;
                     }

                     var10000 = this;
                  }

                  label278:
                  if (!var1) {
                     if (!var10000.Jj.player.onGround()) {
                        var10000 = this;
                        if (var1) {
                           break label278;
                        }

                        if (!this.Jj.player.isInWater()) {
                           var10000 = this;
                           if (!var1) {
                              if (this.b4.V()) {
                                 this.y();
                                 return;
                              }

                              this.l();
                              var10000 = this;
                           }

                           var10000.h(a(1308, 1813));
                           return;
                        }
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.n) {
                        this.Q(var2);
                        return;
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.b7 != null) {
                        var10000 = this;
                        if (!var1) {
                           if (this.wantsView()) {
                              qe.k(com.larpclient.qe.i.o);
                           }

                           var10000 = this;
                        }

                        if (!var1) {
                           if (var10000.h == a.u.d) {
                              this.b(var2);
                              if (!var1) {
                                 return;
                              }
                           }

                           var10000 = this;
                        }

                        var10000.I(var2);
                        return;
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.i() && qe.E() == com.larpclient.qe.i.B) {
                        this.t();
                        this.h(a(1702, 20478));
                        return;
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.JL > 0) {
                        this.W();
                        return;
                     }

                     var10000 = this;
                  }

                  label435: {
                     label436: {
                        int var19 = var10000.Jj.player.tickCount - this.bM;
                        Object var26 = this.s3.getValue();
                        if (!var1) {
                           if (var19 < ((Double)var26).intValue()) {
                              this.U$V();
                              return;
                           }

                           var20 = this.Jj.player.tickCount;
                           if (var1) {
                              break label436;
                           }

                           var19 = this.Jj.player.tickCount - this.bM;
                           var26 = this.s3.getValue();
                        }

                        if (var19 < ((Double)var26).intValue() + this.E) {
                           this.U$V();
                           return;
                        }

                        var10000 = this;
                        if (var1) {
                           break label435;
                        }

                        var20 = this.X();
                     }

                     if (var20 != 0) {
                        var10000 = this;
                        if (!var1) {
                           if (this.b4.V()) {
                              this.y();
                              if (!var1) {
                                 return;
                              }
                           }

                           var10000 = this;
                        }

                        var10000.U();
                        return;
                     }

                     var10000 = this;
                  }

                  var10000.Z(var2);
                  return;
               }

               var10000.E();
            }

            return;
         }

         var10000 = this;
      }

      var10000.U(a(1577, -9451));
   }

   private boolean X$Z() {
      int var10000 = (bP ? 1 : 0);
      BlockStatePredictionHandler var2 = ((ClientWorldAccessor)this.Jj.level).LarpRig();
      boolean var1 = (var10000 != 0);
      var10000 = (((BotPredictionAccessor)var2).larp().isEmpty() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            this.Jn = -1000000000;
            return false;
         }

         var10000 = this.Jj.player.tickCount;
      }

      int var10001;
      label43: {
         int var3 = var10000;
         var10000 = this.Jn;
         if (!var1) {
            if (this.Jn == -1000000000) {
               this.Jn = var3;
            }

            var10000 = var3;
            var10001 = this.Jn;
            if (var1) {
               break label43;
            }

            var10000 = var3 - this.Jn;
         }

         if (var10000 == 40) {
            gw.C(this.f(), a(1821, 5327), new Object[]{40});
         }

         if (var1) {
            return (var3 != 0);
         }

         var10000 = var3 - this.Jn;
         var10001 = 40;
      }

      if (var10000 >= var10001) {
         return false;
      }

      this.h(a(1579, 12155));
      return true;
   }

   private void t() {
      this.l();
      this.bq = Vec3.ZERO;
   }

   private void l() {
      com.larpclient.rj.A(this.bm);
      this.b7 = null;
      this.rP = null;
   }

   private boolean t$Z() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.Jj.isWindowActive()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Jj.gui.screen() != null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = pk.M(var10000.Jj.options.keyUp);
      if (var1) {
         return var2;
      }

      if (var2) {
         return true;
      }

      boolean var3 = pk.M(this.Jj.options.keyDown);
      if (var1) {
         return var3;
      }

      if (var3) {
         return true;
      }

      boolean var4 = pk.M(this.Jj.options.keyLeft);
      if (var1) {
         return var4;
      }

      if (var4) {
         return true;
      }

      boolean var5 = pk.M(this.Jj.options.keyRight);
      if (var1) {
         return var5;
      }

      if (var5) {
         return true;
      }

      boolean var6 = pk.M(this.Jj.options.keyJump);
      if (var1) {
         return var6;
      }

      if (var6) {
         return true;
      }

      boolean var7 = pk.M(this.Jj.options.keyShift);
      return var1 ? var7 : var7;
   }

   private double k() {
      return Math.min((Double)this.bx.getValue(), this.Jj.player.blockInteractionRange());
   }

   private BlockPos J() {
      return BlockPos.containing(this.Jj.player.getX(), this.Jj.player.getY() + 0.2, this.Jj.player.getZ());
   }

   private void f(com.larpclient.loader.features.q0.a.c var1) {

      a var15 = null;
      boolean var2 = bP;
      if (!this.r5.isEmpty()) {
         MutableBlockPos var3 = new MutableBlockPos();
         Iterator var4 = this.r5.entrySet().iterator();

         while (var4.hasNext()) {
            Entry var5;
            int var6;
            com.larpclient.loader.features.q0.f.b var7;
            byte var11;
            label116: {
               label115: {
                  var5 = (Entry)var4.next();
                  var6 = (Integer)var5.getKey();
                  var7 = this.V(var1, var6, var3);
                  BlockState var8 = this.rp.get(var6);
                  if (var7 == com.larpclient.loader.features.q0.f.b.H) {
                     BlockState var10000 = var8;
                     if (!var2) {
                        if (var8 == null) {
                           break label115;
                        }

                        var10000 = this.Jj.level.getBlockState(var3);
                     }

                     var11 = (byte)(var10000.equals(var8) ? 1 : 0);
                     if (var2) {
                        break label116;
                     }

                     if (var11 != 0) {
                        break label115;
                     }
                  }

                  var11 = 0;
                  break label116;
               }

               var11 = 1;
            }

            label125: {
               label102: {
                  byte var9 = (byte)var11;
                  if (var7 == com.larpclient.loader.features.q0.f.b.H) {
                     var11 = var9;
                     if (var2) {
                        break label102;
                     }

                     if (var9 == 0) {
                        if (!var2) {
                           if (this.Jj.player.tickCount - (Integer)var5.getValue() <= 20) {
                              break label125;
                           }

                           var4.remove();
                           this.rp.remove(var6);
                        }

                        if (!var2) {
                           break label125;
                        }
                     }
                  }

                  var11 = var9;
               }

               label126: {
                  if (!var2) {
                     if (var11 == 0) {
                        break label126;
                     }

                     var4.remove();
                     this.rp.remove(var6);
                     var11 = this.Jc.merge(var6, 1, Integer::sum);
                  }

                  label83: {
                     int var10 = var11;
                     this.JT.addLast(this.Jj.player.tickCount);
                     String var13 = this.f();
                     String var10001 = a(1703, 820);
                     byte var10002 = 2;
                     if (!var2) {
                        gw.a(var13, var10001, new Object[]{var3.toShortString(), var10});
                        if (var10 < 3) {
                           break label83;
                        }

                        this.Jc.remove(var6);
                        this.bQ.put(var6, this.Jj.player.tickCount + 2400);
                        this.c(var3.toShortString() + ": the server keeps removing it, skipping it for now.");
                        var13 = this.f();
                        var10001 = a(1818, 30475);
                        var10002 = 3;
                     }

                     Object[] var16 = new Object[var10002];
                     var16[0] = var3.toShortString();
                     var16[1] = 3;
                     var16[2] = 2400;
                     gw.C(var13, var10001, var16);
                  }

                  if (!var2) {
                     break label125;
                  }
               }

               label127: {
                  if (!var2) {
                     if (var7 != com.larpclient.loader.features.q0.f.b.J) {
                        break label127;
                     }

                     var4.remove();
                     this.rp.remove(var6);
                  }

                  label128: {
                     Object var14 = var1.t(var6);
                     if (!var2) {
                        if ((com.larpclient.loader.features.q0.f.F((BlockState)var14, this.Jj.level.getBlockState(var3)) ? 1 : 0) >= 0) {
                           break label125;
                        }

                        var15 = this;
                        if (var2) {
                           break label128;
                        }

                        gw.C(this.f(), a(1812, 19601), new Object[]{var3.toShortString(), this.Jj.level.getBlockState(var3), var1.t(var6)});
                        var14 = this.Jg.merge(var6, 1, Integer::sum);
                     }

                     if ((Integer)var14 > 2) {
                        break label125;
                     }

                     this.Wq = var6;
                     this.rJ = var3.immutable();
                     var15 = this;
                  }

                  var15.bc = this.Jj.player.tickCount;
                  if (!var2) {
                     break label125;
                  }
               }

               if (!var2 && this.Jj.player.tickCount - (Integer)var5.getValue() > 20) {
                  var4.remove();
                  this.rp.remove(var6);
               }
            }

            if (var2) {
               break;
            }
         }
      }
   }

   private void Z(com.larpclient.loader.features.q0.a.c var1) {


      boolean var40 = false;
      boolean var41 = false;
      boolean var43 = false;
      a var26 = null;
      a var29 = null;
      Boolean var30 = null;
      Boolean var31 = null;
      int var34 = 0;
      com.larpclient.loader.features.q0.z.a var39 = null;
      a var44 = null;
      boolean var2;
      BlockPos var3;
      a var20;
      boolean var10000 = bP;
      var3 = this.J();
      var2 = var10000;
      var20 = this;
      label692:
      if (!var2) {
         if (!this.rr) {
            var20 = this;
            if (var2) {
               break label692;
            }

            this.rr = true;
            if (this.F(var1)) {
               return;
            }
         }

         var20 = this;
      }

      if (!var2) {
         if (var20.WJ != null) {
            this.v(var1);
            return;
         }

         var20 = this;
      }

      label684:
      if (!var2) {
         if (var20.rJ != null) {
            var20 = this;
            if (var2) {
               break label684;
            }

            if (this.w$Z(var1)) {
               return;
            }
         }

         var20 = this;
      }

      label695: {
         label676:
         if (!var2) {
            if (var20.J0 == null) {
               var20 = this;
               if (var2) {
                  break label676;
               }

               if (this.U == null) {
                  var20 = this;
                  if (var2) {
                     break label676;
                  }

                  if (this.sX.contains(var3.below())) {
                     label697: {
                        int var21 = this.JS;
                        if (!var2) {
                           if (this.JS == -1000000000) {
                              this.JS = this.Jj.player.tickCount;
                           }

                           var20 = this;
                           if (var2) {
                              break label697;
                           }

                           var21 = this.Jj.player.tickCount - this.JS;
                        }

                        if (var21 <= 200) {
                           this.h(a(1709, 572));
                           var20 = this;
                           BlockPos var10001 = var3;
                           if (!var2) {
                              if (this.R(var3.below())) {
                                 return;
                              }

                              var20 = this;
                              var10001 = var3.below();
                           }

                           var20.D(var10001);
                           return;
                        }

                        gw.C(this.f(), a(1300, 30679), new Object[]{var3.below().toShortString()});
                        qt.y(this.f(), var3.below());
                        var20 = this;
                     }

                     var20.sX.remove(var3.below());
                  }
               }
            }

            var20 = this;
            if (var2) {
               break label695;
            }

            this.JS = -1000000000;
            var20 = this;
         }

         if (var20.U != null) {
            var20 = this;
            if (var2) {
               break label695;
            }

            if (this.p(var1)) {
               return;
            }
         }

         var20 = this;
      }

      label650:
      if (!var2) {
         if (var20.J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
            var20 = this;
            if (var2) {
               break label650;
            }

            if (this.su) {
               this.M$V();
               return;
            }
         }

         var20 = this;
      }

      if (!var2) {
         if (var20.J0 == ((com.larpclient.loader.features.q0.a.b)null).H) {
            this.r$V(var1);
            return;
         }

         var20 = this;
      }

      if (!var2) {
         if (var20.T == ((com.larpclient.loader.features.q0.a.z)null).a) {
            this.u(var1);
            return;
         }

         var20 = this;
      }

      if (!var2) {
         if (var20.T == ((com.larpclient.loader.features.q0.a.z)null).e) {
            this.w$V();
            return;
         }

         var20 = this;
      }

      List var4 = var20.i(var1);
      var20 = this;
      if (!var2) {
         if (this.g(var4)) {
            return;
         }

         var20 = this;
      }

      if (!var2) {
         if (var20.sw == null) {
            label633: {
               if (var4 == null) {
                  var26 = this;
                  if (var2) {
                     break label633;
                  }

                  if (this.r$Z()) {
                     this.e();
                     return;
                  }
               }

               var26 = this;
            }

            label627:
            if (!var2) {
               if (((a)var26).J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
                  var26 = this;
                  if (var2) {
                     break label627;
                  }

                  if (this.bE != null) {
                     var26 = this;
                     if (var2) {
                        break label627;
                     }

                     if (this.WV.isEmpty()) {
                        var26 = this;
                        if (var2) {
                           break label627;
                        }

                        if (this.JU != null) {
                           this.X$V();
                        }
                     }
                  }
               }

               var26 = this;
            }

            label614:
            if (!var2) {
               if (((a)var26).bO > 0) {
                  var26 = this;
                  if (var2) {
                     break label614;
                  }

                  if (this.J0 == null) {
                     var26 = this;
                     if (var2) {
                        break label614;
                     }

                     if (this.U == null) {
                        var26 = this;
                        if (var2) {
                           break label614;
                        }

                        if (this.l(var1, var4)) {
                           return;
                        }
                     }
                  }
               }

               var26 = this;
            }

            label700: {
               label600:
               if (!var2) {
                  label598:
                  if (!((a)var26).x.isEmpty()) {
                     if (var4 != null) {
                        var26 = this;
                        if (var2) {
                           break label600;
                        }

                        if (this.b8 > this.re) {
                           break label598;
                        }
                     }

                     var26 = this;
                     if (var2) {
                        break label600;
                     }

                     if (this.I$Z()) {
                        var26 = this;
                        if (var2) {
                           break label600;
                        }

                        if (this.S(var1)) {
                           return;
                        }
                     }
                  }

                  var20 = this;
                  if (var2) {
                     break label700;
                  }

                  var26 = this.a.getValue();
               }

               if ((Boolean)var26) {
                  var20 = this;
                  if (var2) {
                     break label700;
                  }

                  if (this.J0 == null) {
                     var20 = this;
                     if (var2) {
                        break label700;
                     }

                     if (this.U == null) {
                        var20 = this;
                        if (var2) {
                           break label700;
                        }

                        if (!this.r$Z()) {
                           var20 = this;
                           if (var2) {
                              break label700;
                           }

                           if (this.U(var1, var4)) {
                              return;
                           }
                        }
                     }
                  }
               }

               var20 = this;
            }

            label567:
            if (!var2) {
               label565:
               if (!var20.x.isEmpty()) {
                  Object var28 = var4;
                  if (!var2) {
                     if (var4 != null) {
                        var20 = this;
                        if (var2) {
                           break label567;
                        }

                        if (this.b8 >= this.re) {
                           break label565;
                        }
                     }

                     var20 = this;
                     if (var2) {
                        break label567;
                     }

                     var28 = this.Wv.getValue();
                  }

                  if ((Boolean)var28) {
                     var20 = this;
                     if (var2) {
                        break label567;
                     }

                     if (this.J0 == null) {
                        var20 = this;
                        if (var2) {
                           break label567;
                        }

                        if (this.N(var1)) {
                           return;
                        }
                     }
                  }
               }

               var20 = this;
            }

            label704: {
               long var5;
               label705: {
                  label706: {
                     label707: {
                        var5 = var20.bA * 1000003L + this.Jx.size() * 1009L + this.J6.size() * 31L + this.bQ.size();
                        long var7 = var3.asLong() * 31L + var5;
                        var29 = this;
                        label542:
                        if (!var2) {
                           if ((Boolean)this.WU.getValue()) {
                              var29 = this.rj.getValue();
                              if (var2) {
                                 break label542;
                              }

                              if ((Boolean)var29) {
                                 var29 = this;
                                 if (var2) {
                                    break label542;
                                 }

                                 label536:
                                 if (this.U == null) {
                                    var29 = this;
                                    if (!var2) {
                                       if (this.J0 != null) {
                                          var29 = this;
                                          if (var2) {
                                             break label542;
                                          }

                                          if (this.J0 != ((com.larpclient.loader.features.q0.a.b)null).q) {
                                             break label536;
                                          }
                                       }

                                       var29 = this;
                                    }

                                    if (var2) {
                                       break label542;
                                    }

                                    if (!((a)var29).r$Z()) {
                                       long var49;
                                       var30 = ((var49 = var7 - this.J) == 0L ? (0 != 0) : (var49 < 0L ? -1 : 1) != 0);
                                       if (var2) {
                                          break label707;
                                       }

                                       if (var30) {
                                          Iterator var9 = this.Jx.iterator();

                                          while (var9.hasNext()) {
                                             var29 = var9;
                                             if (var2) {
                                                break label542;
                                             }

                                             List var10 = (List)var9.next();
                                             if (this.I(var1, var10)) {
                                                return;
                                             }

                                             if (var2) {
                                                break;
                                             }
                                          }

                                          this.J = var7;
                                       }
                                    }
                                 }
                              }
                           }

                           var29 = this.WU.getValue();
                        }

                        var31 = (Boolean)var29;
                        if (var2) {
                           break label706;
                        }

                        var30 = var31;
                     }

                     if (!var30) {
                        break label704;
                     }

                     var20 = this;
                     if (var2) {
                        break label705;
                     }

                     var31 = (Boolean)this.rj.getValue();
                  }

                  if (!var31) {
                     break label704;
                  }

                  var20 = this;
               }

               if (!var2) {
                  if (var20.J0 != null) {
                     break label704;
                  }

                  var20 = this;
               }

               if (!var2) {
                  if (var20.U != null) {
                     break label704;
                  }

                  var20 = this;
               }

               int var33 = var20.r();
               if (!var2) {
                  if (var33 != 0) {
                     break label704;
                  }

                  long var50;
                  var33 = (var50 = var5 - this.WG) == 0L ? 0 : (var50 < 0L ? -1 : 1);
               }

               label481:
               if (var33 != 0) {
                  for (List var18 : this.Jx) {
                     if (var2) {
                        break label481;
                     }

                     if (this.K(var1, var18)) {
                        return;
                     }

                     if (var2) {
                        break;
                     }
                  }

                  this.WG = var5;
               }
            }

            if (var4 == null) {
               var20 = this;
               if (!var2) {
                  if (this.J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
                     this.X(a(2011, 32171));
                     return;
                  }

                  var20 = this;
               }

               var20.e(var1);
               return;
            }

            y var17;
            double var19;
            var17 = new y(var0 -> -1, false);
            var19 = this.k();
            var34 = (((this.b4.V() ? 1 : 0) != 0) ? 1 : 0);
            label467:
            if (!var2) {
               if (var34 != 0) {
                  var34 = this.Jj.player.tickCount;
                  if (var2) {
                     break label467;
                  }

                  if (this.Jj.player.tickCount - this.br <= 100) {
                     var34 = 0;
                     break label467;
                  }
               }

               var34 = 1;
            }

            int var12;
            boolean var48;
            Set var10002;
            int var10003;
            int var10004;
            int var10005;
            com.larpclient.loader.features.q0.q.m var10007;
            Predicate var10008;
            com.larpclient.loader.features.q0.z.t var10009;
            com.larpclient.loader.features.q0.z.t var10010;
            int var10011;
            Set var10013;
            label458: {
               label457: {
                  var12 = var34;
                  var10002 = this.JA;
                  var10003 = var3.getX();
                  var10004 = var3.getY();
                  var10005 = var3.getZ();
                  var10007 = var1.f();
                  var10008 = var2x -> this.e(var1, var2x);
                  var10009 = (var2x, var3x, var4x, var5x) -> this.z(var1, var2x) != null;
                  var10010 = (var2x, var3x, var4x, var5x) -> this.t(var1, var2x, var3x, var4x, var5x);
                  var10011 = this.J0 == ((com.larpclient.loader.features.q0.a.b)null).q ? 120 : 24;
                  var10013 = this.rc.J();
                  a var10015 = this;
                  if (!var2) {
                     if (!(Boolean)this.rj.getValue()) {
                        break label457;
                     }

                     var10015 = this;
                  }

                  if (var10015.J0 != ((com.larpclient.loader.features.q0.a.b)null).q) {
                     var48 = true;
                     break label458;
                  }
               }

               var48 = false;
            }

            com.larpclient.loader.features.q0.z.a var13 = com.larpclient.loader.features.q0.z.n(
               var17,
               var4,
               var10002,
               var10003,
               var10004,
               var10005,
               var19,
               var10007,
               var10008,
               var10009,
               var10010,
               var10011,
               (var12 != 0),
               var10013,
               this.bF,
               var48
            );
            if (!var2) {
               if (!a(1555, -24113).equals(var13.reason())) {
                  if (var13.place() != null) {
                     this.b4.X();
                     this.Je = List.of();
                     this.rc.z();
                     this.W(var1, var13.place());
                     return;
                  }

                  var20 = this;
                  label444:
                  if (!var2) {
                     if (this.J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
                        var20 = this;
                        if (var2) {
                           break label444;
                        }

                        if (this.N(var1, var17, var3, var19)) {
                           return;
                        }
                     }

                     var20 = this;
                  }

                  label437:
                  if (!var2) {
                     label435:
                     if (var20.J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
                        boolean var36 = var13.walk();
                        if (!var2) {
                           if (!var36) {
                              break label435;
                           }

                           var20 = this;
                           if (var2) {
                              break label437;
                           }

                           var36 = this.J(var1, var13);
                        }

                        if (var36) {
                           return;
                        }
                     }

                     var20 = this;
                  }

                  label425:
                  if (!var2) {
                     if (var20.J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
                        var20 = this;
                        if (var2) {
                           break label425;
                        }

                        if (this.WM.isEmpty()) {
                           var20 = this;
                           if (var2) {
                              break label425;
                           }

                           if (this.u(var1, var13.walkingFor())) {
                              return;
                           }
                        }
                     }

                     var20 = this;
                  }

                  label715: {
                     com.larpclient.loader.features.q0.a.b var37 = var20.J0;
                     if (!var2) {
                        label412: {
                           if (var20.J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
                              var20 = this;
                              if (var2) {
                                 break label412;
                              }

                              if (this.c(var1, var13.walkingFor())) {
                                 return;
                              }
                           }

                           var20 = this;
                        }

                        if (var2) {
                           break label715;
                        }

                        var37 = var20.J0;
                     }

                     if (var37 != ((com.larpclient.loader.features.q0.a.b)null).q) {
                        label718: {
                           label719: {
                              label720: {
                                 label721: {
                                    var39 = var13;
                                    if (!var2) {
                                       if (var13.walk()) {
                                          var40 = this.JN;
                                          if (var2) {
                                             break label721;
                                          }

                                          if (this.JN) {
                                             this.JN = false;
                                             this.L = true;
                                             this.JL = 12;
                                             return;
                                          }
                                       }

                                       var39 = var13;
                                    }

                                    if (var2) {
                                       break label720;
                                    }

                                    var40 = var39.walk();
                                 }

                                 if (var40) {
                                    var41 = this.rc.S();
                                    if (var2) {
                                       break label719;
                                    }

                                    if (var41) {
                                       gw.a(this.f(), a(2010, -28586), new Object[]{var3.toShortString(), this.rc.J().size()});
                                    }
                                 }

                                 var39 = var13;
                              }

                              if (var2) {
                                 break label718;
                              }

                              var41 = var39.walk();
                           }

                           if (var41) {
                              var20 = this;
                              if (!var2) {
                                 if (!(Boolean)this.rj.getValue()) {
                                    this.U$V();
                                    this.h(a(1565, -9584));
                                    this.o(a(1976, -29720));
                                    return;
                                 }

                                 var20 = this;
                              }

                              var20.G(var1, var13);
                              return;
                           }

                           this.b4.X();
                           var39 = var13;
                        }

                        Object var42 = var39.reason();
                        if (!var2) {
                           if (var42 == null) {
                              this.e(var1);
                              return;
                           }

                           var42 = a(1686, -24099);
                        }

                        label378: {
                           label722: {
                              label723: {
                                 label375: {
                                    String var47 = var13.reason();
                                    if (!var2) {
                                       if (var42.equals(var47)) {
                                          var43 = this.w();
                                          if (var2) {
                                             break label375;
                                          }

                                          if (var43) {
                                             this.y(this.bE);
                                             return;
                                          }
                                       }

                                       var42 = a(1596, 6995);
                                       if (var2) {
                                          break label723;
                                       }

                                       var47 = var13.reason();
                                    }

                                    var43 = var42.equals(var47);
                                 }

                                 if (!var43) {
                                    break label378;
                                 }

                                 var44 = this;
                                 if (var2) {
                                    break label722;
                                 }

                                 var42 = this.WU.getValue();
                              }

                              if (!(Boolean)var42) {
                                 break label378;
                              }

                              var44 = this;
                           }

                           if (var44.L(var1, var13.walkingFor())) {
                              return;
                           }
                        }

                        Iterator var14 = var13.walkingFor().iterator();

                        while (true) {
                           if (var14.hasNext()) {
                              com.larpclient.loader.features.q0.z.u var15 = (com.larpclient.loader.features.q0.z.u)var14.next();
                              if (var2) {
                                 break;
                              }

                              this.i(var15.id(), var13.reason());
                              if (!var2) {
                                 continue;
                              }
                           }

                           this.h("Setting aside " + var13.walkingFor().size() + " blocks: " + var13.reason());
                           break;
                        }

                        return;
                     }

                     var20 = this;
                  }

                  var20.X(a(1797, -28495));
                  return;
               }

               this.y();
            }

            return;
         }

         var20 = this;
      }

      var20.V(var1);
   }

   private List<com.larpclient.loader.features.q0.z.u> i(com.larpclient.loader.features.q0.a.c var1) {
      net.minecraft.world.level.block.state.BlockState var22 = null;
      int var28 = 0;
      int var41 = 0;
      BlockState var29 = null;
      HashSet var32 = null;
      ArrayList var44 = null;
      int var10;
      com.larpclient.loader.features.q0.z.u var12;
      a var31;
      label412: {
         boolean var2;
         MutableBlockPos var3;
         boolean var10000 = bP;
         var3 = new MutableBlockPos();
         var2 = var10000;
         int var4 = this.Jj.player.tickCount;
         this.bQ.values().removeIf(var1x -> {
            boolean var2x = bP;
            int var10000x = var1x;
            if (!var2x) {
               var10000x = var10000x <= var4 ? 1 : 0;
            }

            return (var10000x != 0);
         });
         var31 = this;
         label302:
         if (!var2) {
            this.x.clear();
            this.Wg.clear();
            this.Z = 0;
            this.b8 = Integer.MAX_VALUE;
            this.Jx.clear();
            this.w(var1);
            if ((Boolean)this.JH.getValue()) {
               var31 = this;
               if (var2) {
                  break label302;
               }

               if (this.sU != null) {
                  var31 = this;
                  if (var2) {
                     break label302;
                  }

                  label378:
                  if (this.sl == var1) {
                     int[] var5 = this.sU;
                     int var6 = var5.length;
                     int var7 = 0;

                     while (var7 < var6) {
                        int var8 = var5[var7];
                        if (var2) {
                           break label378;
                        }

                        label372:
                        if (!var2) {
                           label370:
                           if (var1.t(var8) != null) {
                              com.larpclient.loader.features.q0.a.c var25 = var1;
                              if (!var2) {
                                 if (var1.D[var1.f[var8]] != null) {
                                    break label370;
                                 }

                                 var25 = var1;
                              }

                              label392: {
                                 boolean var26 = var25.N(var8);
                                 if (!var2) {
                                    if (var26) {
                                       break label370;
                                    }

                                    var31 = this;
                                    if (var2) {
                                       break label392;
                                    }

                                    var26 = this.J6.contains(var8);
                                 }

                                 if (var26) {
                                    break label370;
                                 }

                                 var31 = this;
                              }

                              if (!var2) {
                                 if (var31.bQ.containsKey(var8)) {
                                    break label370;
                                 }

                                 var31 = this;
                              }

                              if (!var2) {
                                 if (var31.I.contains(var8)) {
                                    break label370;
                                 }

                                 var31 = this;
                              }

                              label343:
                              if (var31.V(var1, var8, var3) == com.larpclient.loader.features.q0.f.b.H) {
                                 label341: {
                                    label395: {
                                       label396: {
                                          label397: {
                                             BlockState var9;
                                             label398: {
                                                var9 = var1.t(var8);
                                                var10 = var3.getY() - var1.S;
                                                BlockItem var11 = com.larpclient.loader.features.q0.f.o(var9);
                                                if (!var2) {
                                                   if (var11 != null) {
                                                      var28 = this.p(var11);
                                                      if (var2) {
                                                         break label397;
                                                      }

                                                      if (var28 != 0) {
                                                         break label398;
                                                      }
                                                   }

                                                   this.x.merge(var11, 1, Integer::sum);
                                                }

                                                if (var2) {
                                                   break label372;
                                                }

                                                if (var11 == null) {
                                                   break label343;
                                                }

                                                this.b8 = Math.min(this.b8, var10);
                                                if (!var2) {
                                                   break label343;
                                                }
                                             }

                                             var29 = var9;
                                             if (var2) {
                                                break label396;
                                             }

                                             var28 = com.larpclient.loader.features.q0.f.B(var9);
                                          }

                                          if (var28 == 0) {
                                             break label341;
                                          }

                                          var31 = this;
                                          if (var2) {
                                             break label395;
                                          }

                                          var29 = this.Jj.level.getBlockState(var3.below());
                                       }

                                       if (!var29.canBeReplaced()) {
                                          break label341;
                                       }

                                       var31 = this;
                                    }

                                    var31.Z++;
                                    if (!var2) {
                                       break label343;
                                    }
                                 }

                                 var12 = new com.larpclient.loader.features.q0.z.u(var3.getX(), var3.getY(), var3.getZ(), var8);
                                 var31 = this;
                                 if (var2) {
                                    break label412;
                                 }

                                 this.Wg.put(var8, a.u.d);
                                 if (this.e(var1, var12)) {
                                    var31 = this;
                                    break label412;
                                 }
                              }
                           }

                           var7++;
                        }

                        if (var2) {
                           break;
                        }
                     }

                     this.Wg.clear();
                  }
               }
            }

            var31 = this;
         }

         label293: {
            label292: {
               if (!var2) {
                  if (!var31.r$Z()) {
                     break label292;
                  }

                  var31 = this;
               }

               if (!var31.bE.aims().isEmpty()) {
                  var32 = new HashSet(this.bE.aims().stream().map(((com.larpclient.loader.features.q0.z)null).u::id).toList());
                  break label293;
               }
            }

            var32 = null;
         }

         HashSet var15 = var32;
         int var16 = 0;

         while (true) {
            if (var16 + 1 < var1.d.length) {
               var33 = null;
               if (var2) {
                  break;
               }

               ArrayList var17 = null;
               boolean var18 = false;
               int var19 = var1.d[var16];

               label278: {
                  while (true) {
                     if (var19 < var1.d[var16 + 1]) {
                        var10 = var1.m[var19];
                        if (var2) {
                           break;
                        }

                        label170:
                        if (!var2) {
                           label270:
                           if (var1.t(var10) != null) {
                              com.larpclient.loader.features.q0.a.c var34 = var1;
                              if (!var2) {
                                 if (var1.D[var1.f[var10]] != null) {
                                    break label270;
                                 }

                                 var34 = var1;
                              }

                              label404: {
                                 boolean var35 = var34.N(var10);
                                 if (!var2) {
                                    if (var35) {
                                       break label270;
                                    }

                                    var31 = this;
                                    if (var2) {
                                       break label404;
                                    }

                                    var35 = this.J6.contains(var10);
                                 }

                                 if (var35) {
                                    break label270;
                                 }

                                 var31 = this;
                              }

                              if (!var2) {
                                 if (var31.bQ.containsKey(var10)) {
                                    break label270;
                                 }

                                 var31 = this;
                              }

                              Set var37 = var31.H;
                              Integer var10001 = var10;
                              if (!var2) {
                                 if (var37.contains(var10001)) {
                                    break label270;
                                 }

                                 var37 = this.I;
                                 var10001 = var10;
                              }

                              label243:
                              if (!var37.contains(var10001)) {
                                 label241: {
                                    HashSet var38 = var15;
                                    if (!var2) {
                                       if (var15 == null) {
                                          break label241;
                                       }

                                       var38 = var15;
                                    }

                                    if (!var38.contains(var10)) {
                                       break label243;
                                    }
                                 }

                                 a.u var13;
                                 label407: {
                                    com.larpclient.loader.features.q0.f.b var21 = this.V(var1, var10, var3);
                                    var22 = var1.t(var10);
                                    com.larpclient.loader.features.q0.f.b var39 = var21;
                                    if (!var2) {
                                       if (var21 == com.larpclient.loader.features.q0.f.b.H) {
                                          var13 = a.u.d;
                                          if (!var2) {
                                             break label407;
                                          }
                                       }

                                       var39 = var21;
                                    }

                                    if (!var2) {
                                       if (var39 == com.larpclient.loader.features.q0.f.b.J
                                          && (com.larpclient.loader.features.q0.f.F(var22, this.Jj.level.getBlockState(var3)) ? 1 : 0) > 0) {
                                          var13 = a.u.t;
                                          if (!var2) {
                                             break label407;
                                          }
                                       }

                                       var39 = var21;
                                    }

                                    if (var39 != com.larpclient.loader.features.q0.f.b.g) {
                                       break label243;
                                    }

                                    boolean var40 = var1.I.containsKey(var10);
                                    if (!var2) {
                                       if (!var40) {
                                          break label243;
                                       }

                                       var40 = this.rF.contains(var10);
                                    }

                                    if (var40) {
                                       break label243;
                                    }

                                    var13 = a.u.e;
                                 }

                                 label210:
                                 if (!var2) {
                                    if (var13 == a.u.d) {
                                       label408: {
                                          label409: {
                                             BlockItem var14 = com.larpclient.loader.features.q0.f.o(var22);
                                             if (!var2) {
                                                if (var14 != null) {
                                                   var41 = this.p(var14);
                                                   if (var2) {
                                                      break label408;
                                                   }

                                                   if (var41 != 0) {
                                                      break label409;
                                                   }
                                                }

                                                this.x.merge(var14, 1, Integer::sum);
                                             }

                                             if (var2) {
                                                break label170;
                                             }

                                             if (var14 == null) {
                                                break label243;
                                             }

                                             this.b8 = Math.min(this.b8, var16);
                                             if (!var2) {
                                                break label243;
                                             }
                                          }

                                          if (var2) {
                                             break label210;
                                          }

                                          var41 = com.larpclient.loader.features.q0.f.B(var22);
                                       }

                                       if (var41 != 0) {
                                          if (var2) {
                                             break label210;
                                          }

                                          if (this.Jj.level.getBlockState(var3.below()).canBeReplaced()) {
                                             this.Z++;
                                             if (!var2) {
                                                break label243;
                                             }
                                          }
                                       }
                                    }

                                    this.Wg.put(var10, var13);
                                 }

                                 label182: {
                                    ArrayList var42 = var17;
                                    if (!var2) {
                                       if (var17 != null) {
                                          break label182;
                                       }

                                       var42 = new ArrayList();
                                    }

                                    var17 = var42;
                                 }

                                 com.larpclient.loader.features.q0.z.u var23 = new com.larpclient.loader.features.q0.z.u(
                                    var3.getX(), var3.getY(), var3.getZ(), var10
                                 );
                                 if (var2) {
                                    break label170;
                                 }

                                 var17.add(var23);
                                 label176:
                                 if (!var18) {
                                    boolean var43 = this.e(var1, var23);
                                    if (!var2) {
                                       if (!var43) {
                                          break label176;
                                       }

                                       var43 = true;
                                    }

                                    var18 = var43;
                                 }
                              }
                           }

                           var19++;
                        }

                        if (!var2) {
                           continue;
                        }
                     }

                     var44 = var17;
                     if (var2) {
                        break label278;
                     }

                     if (var17 != null && var18) {
                        this.re = var16;
                        return this.N(var1, var17);
                     }
                     break;
                  }

                  var44 = var17;
               }

               label159: {
                  if (!var2) {
                     if (var44 == null) {
                        break label159;
                     }

                     var44 = this.Jx;
                  }

                  var44.add(var17);
               }

               var16++;
               if (!var2) {
                  continue;
               }
            }

            var33 = null;
            break;
         }

         return (List<com.larpclient.loader.features.q0.z.u>)var33;
      }

      var31.re = var10;
      return List.of(var12);
   }

   private void w(com.larpclient.loader.features.q0.a.c var1) {
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (this.s6 == null) {
            this.H(var1);
            this.o(var1);
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.s6.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.sw == null) {
         MutableBlockPos var3 = new MutableBlockPos();

         label64:
         for (Object var9 : List.copyOf(this.s6)) {
            f var5;
            boolean var6;
            while (true) {
               var5 = (f)var9;
               var6 = false;
               f var10 = var5;
               if (!var2) {
                  if (var5.aims().isEmpty()) {
                     continue label64;
                  }

                  var10 = var5;
               }

               Iterator var7 = var10.aims().iterator();

               while (true) {
                  if (!var7.hasNext()) {
                     break;
                  }

                  label56: {
                     com.larpclient.loader.features.q0.z.u var8 = (com.larpclient.loader.features.q0.z.u)var7.next();
                     if (!var2) {
                        var9 = this;
                        if (var2) {
                           break;
                        }

                        if (this.V(var1, var8.id(), var3) != com.larpclient.loader.features.q0.f.b.H) {
                           break label56;
                        }

                        var6 = true;
                     }

                     if (!var2) {
                        break;
                     }
                  }

                  if (var2) {
                     break;
                  }
               }
            }

            if (!var6) {
               this.y(var5);
            }

            if (var2) {
               break;
            }
         }
      }
   }

   private void H(com.larpclient.loader.features.q0.a.c var1) {
      a var6 = null;
      boolean var10000 = bP;
      this.I.clear();
      int var3 = 0;
      boolean var2 = var10000;

      label37: {
         while (true) {
            if (var3 < var1.Y) {
               if (var2) {
                  break;
               }

               label30:
               if (var1.t(var3) != null) {
                  a var5 = this;
                  if (!var2) {
                     if (!this.Jj.level.isOutsideBuildHeight(BlockPos.getY(var1.B[var3]))) {
                        break label30;
                     }

                     var5 = this;
                  }

                  var5.I.add(var3);
               }

               var3++;
               if (!var2) {
                  continue;
               }
            }

            var6 = this;
            if (var2) {
               break label37;
            }

            if (this.I.isEmpty()) {
               return;
            }
            break;
         }

         var6 = this;
      }

      String var4 = "Y " + var6.Jj.level.getMinY() + " to " + this.Jj.level.getMaxY();
      this.c(this.I.size() + " blocks of the schematic are outside this world's height limits (" + var4 + ") and are left out; move the origin to build them.");
      gw.C(this.f(), a(1587, -31354), new Object[]{this.I.size(), var4});
   }

   private void o(com.larpclient.loader.features.q0.a.c var1) {
      a var15 = null;
      boolean var2 = bP;
      Object var10000 = this;
      if (!var2) {
         this.s6 = new ArrayList<>();
         this.H.clear();
         if (!(Boolean)this.WU.getValue()) {
            return;
         }

         var10000 = this.rj.getValue();
      }

      label115: {
         label120: {
            if (!var2) {
               if (!(Boolean)var10000) {
                  return;
               }

               var15 = this;
               if (var2) {
                  break label120;
               }

               var10000 = this.JH.getValue();
            }

            if (!(Boolean)var10000) {
               break label115;
            }

            var15 = this;
         }

         if (var15.sU != null) {
            return;
         }
      }

      ArrayList var3 = new ArrayList();
      MutableBlockPos var4 = new MutableBlockPos();
      int var5 = 0;

      while (true) {
         if (var5 < var1.Y) {
            if (var2) {
               break;
            }

            BlockState var6 = var1.t(var5);
            if (!var2) {
               label90:
               if (var6 != null) {
                  com.larpclient.loader.features.q0.a.c var16 = var1;
                  if (!var2) {
                     if (var1.D[var1.f[var5]] != null) {
                        break label90;
                     }

                     var16 = var1;
                  }

                  boolean var17 = var16.N(var5);
                  if (!var2) {
                     if (var17) {
                        break label90;
                     }

                     var17 = com.larpclient.loader.features.q0.f.e(var6);
                  }

                  if (var17 && this.V(var1, var5, var4) == com.larpclient.loader.features.q0.f.b.H) {
                     var3.add(new com.larpclient.loader.features.q0.z.u(var4.getX(), var4.getY(), var4.getZ(), var5));
                  }
               }

               var5++;
            }

            if (!var2) {
               continue;
            }
         }

         if (var3.isEmpty()) {
            return;
         }
         break;
      }

      HashSet var11 = new HashSet();

      for (com.larpclient.loader.features.q0.z.u var7 : var3) {
         var11.add(var7.id());
         if (var2) {
            break;
         }
      }

      com.larpclient.loader.features.q0.z.v var13 = (var3x, var4x, var5x) -> {
         int var10000x = (bP ? 1 : 0);
         int var7x = var1.Z(var3x, var4x, var5x);
         boolean var6x = (var10000x != 0);
         var10000x = var7x;
         if (!var6x) {
            if (var7x < 0) {
               return false;
            }

            var10000x = (var11.contains(var7x) ? 1 : 0);
         }

         if (var10000x == 0) {
            com.larpclient.loader.features.q0.a.c var9x = var1;
            if (!var6x) {
               if (var1.t(var7x) == null) {
                  return false;
               }

               var9x = var1;
            }

            if (!var6x) {
               if (var9x.D[var1.f[var7x]] != null) {
                  return false;
               }

               var9x = var1;
            }

            if (!var9x.N(var7x) && this.V(var1, var7x, new MutableBlockPos()) == com.larpclient.loader.features.q0.f.b.H) {
               return true;
            }
         }

         return false;
      };
      this.s6.addAll(com.larpclient.loader.features.q0.z.V((var2x, var3x, var4x) -> this.v(var1, var2x, var3x, var4x), var13, var3, var1.f(), this.k() - 0.3));

      for (Object var18 : this.s6) {
         label63:
         while (true) {
            f var8 = (f)var18;
            Iterator var9 = var8.cells().iterator();

            while (var9.hasNext()) {
               var18 = var9.next();
               if (var2) {
                  continue label63;
               }

               int[] var10 = (int[])var18;
               this.H.add(var1.Z(var10[0], var10[1], var10[2]));
               if (var2) {
                  break;
               }
            }

            ((com.larpclient.gw)null).C(this.f(), a(1660, -14596), new Object[]{var8.cells().size(), var8.outX(), var8.outY(), var8.outZ(), var8.aims().size()});
            if (var2) {
               return;
            }
            break;
         }
      }
   }

   private boolean v(com.larpclient.loader.features.q0.a.c var1, int var2, int var3, int var4) {

      BlockPos var6;
      int var7;
      boolean var10;
      label25: {
         var6 = new BlockPos(var2, var3, var4);
         var10 = bP;
         var7 = var1.Z(var2, var3, var4);
         boolean var5 = var10;
         label24:
         if (var7 >= 0) {
            com.larpclient.loader.features.q0.a.c var9 = var1;
            if (!var5) {
               if (var1.t(var7) == null) {
                  break label24;
               }

               var9 = var1;
            }

            if (var9.D[var1.f[var7]] == null) {
               var10 = true;
               break label25;
            }
         }

         var10 = false;
      }

      boolean var8 = var10;
      return (var8 ? var1.t(var7) : this.Jj.level.getBlockState(var6)).getCollisionShape(this.Jj.level, var6).isEmpty();
   }

   private boolean u(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.a var2) {
      boolean var3 = bP;
      a var10000 = this;
      if (!var3) {
         if (this.U != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.s6 == null) {
            return false;
         }

         var10000 = this;
      }

      Iterator var4 = var10000.s6.iterator();

      f var5;
      label54:
      while (true) {
         Iterator var8 = var4;

         while (var8.hasNext()) {
            var8 = var4;
            if (!var3) {
               var5 = (f)var4.next();
               if (var5 != this.bE) {
                  var10000 = this;
                  if (var3) {
                     break label54;
                  }

                  if (this.A(var1, var5, var2.walkingFor())) {
                     var10000 = this;
                     break label54;
                  }
               }
               continue label54;
            }
         }

         return false;
      }

      Item var6 = var10000.Y$Item();
      if (var6 == null) {
         return false;
      }

      com.larpclient.loader.features.q0.z.i var7 = com.larpclient.loader.features.q0.z.Z(
         new y(var0 -> -1, false), var5, ((Double)this.Jt.getValue()).intValue(), var1::V, var2.walkingFor()
      );
      if (var7 == null) {
         return false;
      }

      var10000 = this;
      if (!var3) {
         if (this.p(var6) < var7.height()) {
            this.bO = var7.height();
            return true;
         }

         this.JU = var7;
         this.J0 = ((com.larpclient.loader.features.q0.a.b)null).H;
         this.J9 = this.Jy = this.Jj.player.tickCount;
         this.b4.X();
         this.Je = List.of();
         this.bE = var5;
         var10000 = this;
      }

      ((com.larpclient.gw)null).C(var10000.f(), a(1727, -28498), new Object[]{var7.height(), var7.x(), var7.ground(), var7.z(), var5.aims().size()});
      return true;
   }

   private boolean J(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.a var2) {
      boolean var3;
      a var10;
      label94: {
         var3 = bP;
         var10 = this;
         if (!var3) {
            if (this.bE != null) {
               return false;
            }

            var10 = this;
         }

         if (var10.JU != null) {
            boolean var9 = var2.stands().isEmpty();
            if (var3) {
               return var9;
            }

            if (!var9) {
               boolean var13 = this.WM.isEmpty();
               if (var3) {
                  return var13;
               }

               if (var13) {
                  var10 = this;
                  if (var3) {
                     break label94;
                  }

                  if (this.bA != this.bj) {
                     var10 = this;
                     break label94;
                  }
               }
            }
         }

         return false;
      }

      BlockPos var4 = var10.J();
      HashSet var5 = new HashSet();
      Iterator var6 = var2.stands().iterator();

      label92: {
         while (true) {
            if (var6.hasNext()) {
               long var7 = (Long)var6.next();
               if (var3) {
                  break;
               }

               if (!var3 && com.larpclient.loader.features.q0.w.x(var7) >= var4.getY() - 1) {
                  var5.add(var7);
               }

               if (!var3) {
                  continue;
               }
            }

            boolean var11 = var5.isEmpty();
            if (var3) {
               return var11;
            }

            if (!var11) {
               var10 = this;
               if (var3) {
                  break label92;
               }

               if (this.l(var1, var5, new BlockPos(var2.toward().x(), var2.toward().y(), var2.toward().z()))) {
                  this.JX = this.bA;
                  this.bE = new f(List.of(), var4.getX(), var4.getY(), var4.getZ(), List.of(), Set.of());
                  this.s6.add(this.bE);
                  this.Je = var2.walkingFor();
                  this.X$V();
                  var10 = this;
                  break label92;
               }
            }
            break;
         }

         return false;
      }

      var10.y();
      return true;
   }

   private boolean A(com.larpclient.loader.features.q0.a.c var1, f var2, List<com.larpclient.loader.features.q0.z.u> var3) {
      boolean var10000 = bP;
      Iterator var5 = var3.iterator();
      boolean var4 = var10000;

      label51:
      while (var5.hasNext()) {
         Object var10 = var5.next();

         label46:
         while (true) {
            com.larpclient.loader.features.q0.z.u var6 = (com.larpclient.loader.features.q0.z.u)var10;
            f var11 = var2;
            if (!var4) {
               boolean var12 = var2.aims().stream().noneMatch(var1x -> {
                  boolean var2x = bP;
                  int var10000x = var1x.id();
                  if (!var2x) {
                     var10000x = var10000x == var6.id() ? 1 : 0;
                  }

                  return (var10000x != 0);
               });
               if (var4) {
                  return var12;
               }

               if (var12) {
                  continue label51;
               }

               var11 = var2;
            }

            Iterator var7 = var11.space().iterator();

            while (true) {
               if (!var7.hasNext()) {
                  break label46;
               }

               var10 = (Long)var7.next();
               if (var4) {
                  break;
               }

               long var8 = var10;
               boolean var13 = this.t(
                  var1,
                  var6,
                  com.larpclient.loader.features.q0.w.h(var8),
                  com.larpclient.loader.features.q0.w.x(var8),
                  com.larpclient.loader.features.q0.w.X(var8)
               );
               if (var4) {
                  return var13;
               }

               if (var13) {
                  return true;
               }

               if (var4) {
                  break label46;
               }
            }
         }

         if (var4) {
            break;
         }
      }

      return false;
   }

   private boolean w() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.r$Z()) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.bE.aims().isEmpty();
      return var1 ? var2 : var2;
   }

   private boolean r$Z() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.bE == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.WV.isEmpty()) {
            return false;
         }

         var10000 = this;
      }

      return var10000.sw == null;
   }

   private void X$V() {
      boolean var10000 = bP;
      this.r9 = this.JU;
      boolean var1 = var10000;
      a var2 = this;
      if (!var1) {
         this.WV.addAll(this.Jd);
         this.Jd.clear();
         this.JU = null;
         this.J0 = null;
         this.rc.V();
         if (this.bE.aims().isEmpty()) {
            gw.C(this.f(), a(1688, 28643), new Object[]{this.bE.outX(), this.bE.outY(), this.bE.outZ()});
            if (!var1) {
               return;
            }
         }

         var2 = this;
      }

      ((com.larpclient.gw)null).C(var2.f(), a(1922, 12132), new Object[]{this.bE.outX(), this.bE.outY(), this.bE.outZ(), this.bE.aims().size()});
   }

   private void e() {
      boolean var2 = false;
      boolean var10000 = bP;
      Iterator var3 = this.bE.aims().iterator();
      boolean var1 = var10000;

      while (true) {
         if (var3.hasNext()) {
            com.larpclient.loader.features.q0.z.u var4 = (com.larpclient.loader.features.q0.z.u)var3.next();
            if (var1) {
               break;
            }

            if (this.bQ.remove(var4.id()) != null) {
               var2 = true;
            }

            if (!var1) {
               continue;
            }
         }

         if (!var2) {
            this.y(this.bE);
         }
         break;
      }
   }

   private void y(f var1) {
      a var10000;
      label15: {
         boolean var2 = bP;
         if (var1 == this.bE) {
            var10000 = this;
            if (var2) {
               break label15;
            }

            if (!this.WV.isEmpty()) {
               this.sw = var1;
               this.rD = this.Jj.player.tickCount;
               this.b4.X();
               gw.C(this.f(), a(1568, -21849), new Object[]{var1.outX(), var1.outY(), var1.outZ()});
               return;
            }
         }

         var10000 = this;
      }

      var10000.O(var1);
   }

   private void O(f var1) {
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         this.s6.remove(var1);
         if (this.rC != null) {
            for (int[] var4 : var1.cells()) {
               int var5 = this.rC.Z(var4[0], var4[1], var4[2]);
               this.H.remove(var5);
               if (var2) {
                  return;
               }

               this.JA.remove(var5);
               if (var2) {
                  break;
               }
            }
         }

         var10000 = this;
      }

      var10000.rc.V();
   }

   private void V(com.larpclient.loader.features.q0.a.c var1) {
      a var10 = null;
      a var12 = null;
      a var14 = null;
      int var10000 = (bP ? 1 : 0);
      f var3 = this.sw;
      BlockPos var4 = this.J();
      boolean var2 = (var10000 != 0);
      BlockPos var5 = new BlockPos(var3.outX(), var3.outY(), var3.outZ());
      if (!var2) {
         if (var4.equals(var5)) {
            label107: {
               a var13 = this;
               if (!var2) {
                  this.b4.X();
                  if (!var3.aims().isEmpty()) {
                     break label107;
                  }

                  var13 = this;
               }

               if (!var2) {
                  if (var13.bA != this.JX) {
                     break label107;
                  }

                  var13 = this;
               }

               var13.bj = this.bA;
            }

            Vec3 var7 = Vec3.atBottomCenterOf(var5).subtract(this.Jj.player.position()).multiply(1.0, 0.0, 1.0);
            if (!var2) {
               label59: {
                  if (var7.length() >= 0.25) {
                     var14 = this;
                     if (var2) {
                        break label59;
                     }

                     if (this.Jj.player.tickCount - this.rD <= 600) {
                        this.sW = true;
                        this.bq = var7;
                        this.h(a(1599, 7290));
                        return;
                     }
                  }

                  this.Jd.addAll(this.WV);
                  this.WV.clear();
                  this.JU = this.r9;
                  this.r9 = null;
                  this.J0 = ((com.larpclient.loader.features.q0.a.b)null).q;
                  this.R = this.bA;
                  this.sw = null;
                  this.bE = null;
                  var14 = this;
               }

               var14.O(var3);
            }

            return;
         }

         this.h(a(1678, 12563));
      }

      var10000 = this.Jj.player.tickCount;
      if (!var2) {
         var10000 = this.Jj.player.tickCount - this.rD > 600 ? 1 : 0;
      }

      label108: {
         int var6;
         label109: {
            var6 = var10000;
            var10000 = var6;
            if (!var2) {
               if (var6 != 0) {
                  break label109;
               }

               var10 = this;
               if (var2) {
                  break label108;
               }

               var10000 = (this.b4.V() ? 1 : 0);
            }

            if (var10000 == 0) {
               var10 = this;
               if (var2) {
                  break label108;
               }

               if (!this.l(var1, Set.of(com.larpclient.loader.features.q0.w.y(var5.getX(), var5.getY(), var5.getZ())), var5)) {
                  break label109;
               }
            }

            var10 = this;
            break label108;
         }

         String var11 = this.f();
         String var10001 = a(1851, 6989);
         Object[] var10002 = new Object[2];
         Object[] var10003 = var10002;
         byte var10004 = 0;
         String var10005 = var4.toShortString();
         if (!var2) {
            var10002[0] = var10005;
            var10003 = var10002;
            var10004 = 1;
            var10005 = var6 != 0 ? a(1902, 10692) : a(1975, 29794);
         }

         var10003[var10004] = var10005;
         gw.C(var11, var10001, var10002);
         if (!var2) {
            label80: {
               if (var3.aims().isEmpty()) {
                  var12 = this;
                  if (var2) {
                     break label80;
                  }

                  if (this.bA == this.JX) {
                     this.bj = this.bA;
                  }
               }

               this.b4.X();
               this.sX.addAll(this.WV);
               this.WV.clear();
               this.r9 = null;
               this.sw = null;
               this.bE = null;
               var12 = this;
            }

            var12.O(var3);
         }

         return;
      }

      var10.y();
   }

   private List<com.larpclient.loader.features.q0.z.u> N(com.larpclient.loader.features.q0.a.c var1, List<com.larpclient.loader.features.q0.z.u> var2) {
      HashSet var13 = null;
      byte var10000 = (byte)(bP ? 1 : 0);
      HashSet var4 = new HashSet();
      boolean var3 = (var10000 != 0);
      Iterator var5 = var2.iterator();

      label61: {
         label60:
         while (true) {
            if (var5.hasNext()) {
               com.larpclient.loader.features.q0.z.u var6 = (com.larpclient.loader.features.q0.z.u)var5.next();
               BlockState var7 = var1.t(var6.id());
               if (var3) {
                  break label61;
               }

               var10000 = (boolean)var7;
               if (!var3) {
                  if (!com.larpclient.loader.features.q0.f.H(var7)) {
                     continue;
                  }

                  var10000 = (byte)((boolean)this.Wg.getOrDefault(var6.id(), a.u.d) ? 1 : 0);
               }

               if (var10000 != a.u.d) {
                  continue;
               }

               Direction var8 = (Direction)var7.getValue(BlockStateProperties.FACING);
               var10000 = (byte)(var8.getAxis().isVertical() ? 1 : 0);
               if (!var3) {
                  if (var10000 != 0) {
                     continue;
                  }

                  var10000 = 1;
               }

               int var9 = var10000;

               while (var9 <= 3) {
                  var13 = var4;
                  if (var3) {
                     break label60;
                  }

                  var4.add(com.larpclient.loader.features.q0.w.y(var6.x() + var8.getStepX() * var9, var6.y(), var6.z() + var8.getStepZ() * var9));
                  var9++;
                  if (var3) {
                     break;
                  }
               }

               if (!var3) {
                  continue;
               }
            }

            var13 = var4;
            break;
         }

         if (var13.isEmpty()) {
            return var2;
         }
      }

      List var10 = var2.stream().filter(var2x -> {
         boolean var3x = bP;
         boolean var10000x = com.larpclient.loader.features.q0.f.H(var1.t(var2x.id()));
         if (!var3x) {
            if (!var10000x) {
               var10000x = var4.contains(com.larpclient.loader.features.q0.w.y(var2x.x(), var2x.y(), var2x.z()));
               if (var3x) {
                  return var10000x;
               }

               if (var10000x) {
                  return false;
               }
            }

            var10000x = true;
         }

         return var10000x;
      }).toList();
      List var14 = var10;
      if (!var3) {
         var14 = var10.stream().anyMatch(var2x -> this.e(var1, var2x)) ? var10 : var2;
      }

      return var14;
   }

   private boolean e(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.u var2) {
      boolean var10000 = bP;
      BlockPos var4 = new BlockPos(var2.x(), var2.y(), var2.z());
      boolean var3 = var10000;
      if (this.Wg.getOrDefault(var2.id(), a.u.d) != a.u.d) {
         return true;
      }

      var10000 = com.larpclient.loader.features.q0.f.j(var4);
      if (!var3) {
         if (!var10000) {
            var10000 = this.Jj.level.getBlockState(var4).is(var1.t(var2.id()).getBlock());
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

   private BlockHitResult z(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.u var2) {
      boolean var10000 = bP;
      BlockState var4 = var1.t(var2.id());
      boolean var3 = var10000;
      BlockPos var5 = new BlockPos(var2.x(), var2.y(), var2.z());
      a var8 = this;
      if (!var3) {
         if (this.Wg.getOrDefault(var2.id(), a.u.d) != a.u.d) {
            return com.larpclient.loader.features.q0.f.y(this.bm, var5, this.Jj.player.getEyePosition(), this.k(), var4);
         }

         var8 = this;
      }

      ItemStack var6 = var8.v(com.larpclient.loader.features.q0.f.o(var4));
      var10000 = var6.isEmpty();
      if (!var3) {
         if (var10000) {
            return null;
         }

         var10000 = this.Jj.player.getBoundingBox().intersects(new AABB(var5));
      }

      if (var10000) {
         return null;
      }

      BlockPos var7 = com.larpclient.loader.features.q0.f.Y(var4, var5);
      if (var7 != null) {
         if (var3) {
            return com.larpclient.loader.features.q0.f.U(this.bm, this.Jj.player, var6, var5, var4, this.Jj.player.getEyePosition(), this.k(), true);
         }

         if (this.Jj.player.getBoundingBox().intersects(new AABB(var7))) {
            return null;
         }
      }

      return com.larpclient.loader.features.q0.f.U(this.bm, this.Jj.player, var6, var5, var4, this.Jj.player.getEyePosition(), this.k(), true);
   }

   private boolean t(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.u var2, int var3, int var4, int var5) {
      int var10000 = (bP ? 1 : 0);
      BlockState var7 = var1.t(var2.id());
      BlockPos var8 = new BlockPos(var2.x(), var2.y(), var2.z());
      boolean var6 = (var10000 != 0);
      double var9 = this.k() - 0.3;
      a var18 = this;
      if (!var6) {
         if (this.Wg.getOrDefault(var2.id(), a.u.d) != a.u.d) {
            return com.larpclient.loader.features.q0.f.y(this.bm, var8, new Vec3(var3 + 0.5, var4 + 1.62, var5 + 0.5), var9, var7) != null;
         }

         var18 = this;
      }

      ItemStack var11 = var18.v(com.larpclient.loader.features.q0.f.o(var7));
      var10000 = (var11.isEmpty() ? 1 : 0);
      if (!var6) {
         if ((var10000 == 0)) {
            label79: {
               label90: {
                  BlockPos var12 = com.larpclient.loader.features.q0.f.Y(var7, var8);
                  BlockPos var20 = var12;
                  if (!var6) {
                     if (var12 == null) {
                        break label90;
                     }

                     var20 = var12;
                  }

                  var10000 = var20.getX();
                  if (var6) {
                     break label79;
                  }

                  if (var10000 == var3) {
                     var10000 = var12.getZ();
                     if (var6) {
                        break label79;
                     }

                     if (var10000 == var5) {
                        var10000 = var12.getY();
                        if (var6) {
                           return (var10000 != 0);
                        }

                        if (var10000 == var4) {
                           return false;
                        }

                        var10000 = var12.getY();
                        if (var6) {
                           break label79;
                        }

                        if (var10000 == var4 + 1) {
                           return false;
                        }
                     }
                  }
               }

               var10000 = 2;
            }

            double[] var23 = new double[var10000];
            var23[0] = 1.62;
            var23[1] = this.Jj.player.getEyeHeight(Pose.CROUCHING);

            for (double var16 : var23) {
               Object var24 = this.bm;
               if (!var6) {
                  if (com.larpclient.loader.features.q0.f.z(
                        this.bm, this.Jj.player, var11, var8, var7, new Vec3(var3 + 0.5, var4 + var16, var5 + 0.5), var9, true, true
                     )
                     == null) {
                     return false;
                  }

                  var24 = this.bh.getValue();
               }

               if (!(Boolean)var24 || var6) {
                  break;
               }
            }

            return true;
         }

         var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
      }

      return var10000;
   }

   private ItemStack v(Item var1) {
      boolean var2 = bP;
      if (var1 == null) {
         return ItemStack.EMPTY;
      }

      Inventory var3 = this.Jj.player.getInventory();
      int var4 = 0;

      ItemStack var5;
      while (true) {
         if (var4 < 36) {
            if (var2) {
               return var3.getItem(var4);
            }

            var5 = var3.getItem(var4);
            if (var2) {
               break;
            }

            if (var5.is(var1)) {
               return var3.getItem(var4);
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var5 = ItemStack.EMPTY;
         break;
      }

      return var5;
   }

   private void i(int var1, String var2) {

      boolean var3;
      int var4;
      String var7;
      label26: {
         boolean var10000 = bP;
         var4 = this.y.merge(var1, 1, Integer::sum);
         var3 = var10000;
         a var6 = this;
         if (!var3) {
            if (this.rC == null) {
               var7 = "?";
               break label26;
            }

            var6 = this;
         }

         var7 = var6.rC.u(var1).toShortString();
      }

      String var5 = var7;
      if (!var3) {
         if (var4 >= 3) {
            this.J6.add(var1);
            this.ss.put(var1, var2);
            gw.C(this.f(), a(1875, -2983), new Object[]{var5, var2});
            if (!var3) {
               return;
            }
         }

         this.bQ.put(var1, this.Jj.player.tickCount + 400);
      }

      gw.a(this.f(), a(1281, -16605), new Object[]{var5, var2});
   }

   private void e(com.larpclient.loader.features.q0.a.c var1) {
      java.util.Set<java.lang.Integer> var11 = null;
      boolean var12 = false;
      boolean var2;
      a var10000;
      label162: {
         label163: {
            label164: {
               label165: {
                  var2 = bP;
                  var10000 = this;
                  if (!var2) {
                     this.b4.X();
                     this.rc.V();
                     if (!this.bQ.isEmpty()) {
                        boolean var3 = false;

                        for (Integer var5 : new ArrayList<>(this.bQ.keySet())) {
                           label148: {
                              if (!var2) {
                                 var11 = this.J6;
                                 if (var2) {
                                    break label163;
                                 }

                                 if (this.J6.contains(var5)) {
                                    break label148;
                                 }

                                 this.bQ.remove(var5);
                              }

                              var3 = true;
                           }

                           if (var2) {
                              break;
                           }
                        }

                        var12 = var3;
                        if (var2) {
                           break label165;
                        }

                        if (var3) {
                           gw.a(this.f(), a(1652, -29853), new Object[0]);
                           this.h(a(2037, -4981));
                           return;
                        }
                     }

                     var10000 = this;
                  }

                  if (var2) {
                     break label164;
                  }

                  var12 = var10000.sX.isEmpty();
               }

               if (!var12) {
                  this.x(var1);
                  return;
               }

               var10000 = this;
            }

            if (var2) {
               break label162;
            }

            var11 = var10000.J6;
         }

         if (!var11.isEmpty()) {
            var10000 = this;
            if (var2) {
               break label162;
            }

            if (this.J0 == null) {
               var10000 = this;
               if (var2) {
                  break label162;
               }

               if (this.WV.isEmpty()) {
                  var10000 = this;
                  if (var2) {
                     break label162;
                  }

                  if (this.x$Z()) {
                     BlockPos var6 = this.J();
                     this.U("no way to walk from where you stand at " + var6.toShortString() + "; stand on the floor beside the build and start again");
                     return;
                  }
               }
            }
         }

         var10000 = this;
      }

      label113:
      if (!var2) {
         if (!var10000.J6.isEmpty()) {
            var10000 = this;
            if (var2) {
               break label113;
            }

            if (this.bA > this.bp) {
               this.bp = this.bA;
               gw.C(this.f(), a(1292, 3725), new Object[]{this.J6.size()});
               this.ry.clear();
               this.J6.clear();
               this.ss.clear();
               this.y.clear();
               this.h(a(1989, -16940));
               return;
            }
         }

         var10000 = this;
      }

      label106:
      if (!var2) {
         if (var10000.sm.values().stream().anyMatch(var0 -> {
            boolean var1x = bP;
            int var10000x = var0;
            if (!var1x) {
               var10000x = var10000x >= 2 ? 1 : 0;
            }

            return (var10000x != 0);
         })) {
            var10000 = this;
            if (var2) {
               break label106;
            }

            if (this.bA > this.Ww) {
               this.Ww = this.bA;
               this.sm.clear();
               this.sG = this.bA;
               this.WG = Long.MIN_VALUE;
               this.J = Long.MIN_VALUE;
               gw.C(this.f(), a(1542, 5936), new Object[]{this.bA});
               this.h(a(1556, -13978));
               return;
            }
         }

         var10000 = this;
      }

      label99:
      if (!var2) {
         if (var10000.s6 != null) {
            var10000 = this;
            if (var2) {
               break label99;
            }

            if (!this.s6.isEmpty()) {
               this.y(this.s6.getFirst());
               return;
            }
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.x.isEmpty()) {
            ArrayList var7 = new ArrayList();

            for (Entry var10 : this.x.entrySet()) {
               String var13;
               String var10001;
               label84: {
                  var10001 = String.valueOf(var10.getValue());
                  Object var10002 = var10;
                  if (!var2) {
                     if (var10.getKey() == null) {
                        var13 = a(1996, 13254);
                        break label84;
                     }

                     var10002 = var10.getKey();
                  }

                  var13 = R((Item)var10002);
               }

               var7.add(var10001 + " " + var13);
               if (var2) {
                  break;
               }
            }

            String var9 = this.D$String();
            gw.C(this.f(), a(1744, 9649), new Object[]{this.bA, var7, var9, this.r7.size(), this.r0.size()});
            this.U("out of blocks: " + String.join(a(1931, -6983), var7.subList(0, Math.min(5, var7.size()))) + (var7.size() > 5 ? a(1697, 10263) : "") + var9);
            return;
         }

         var10000 = this;
      }

      var10000.k$V();
   }

   private void W(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.u var2) {
      boolean var10000 = bP;
      this.b7 = var2;
      this.h = this.Wg.getOrDefault(var2.id(), a.u.d);
      boolean var3 = var10000;
      a var4 = this;
      if (!var3) {
         this.sM = this.Jj.player.tickCount;
         this.rP = null;
         if (this.wantsView()) {
            qe.k(com.larpclient.qe.i.o);
         }

         var4 = this;
      }

      if (!var3) {
         if (var4.h == a.u.d) {
            this.b(var1);
            if (!var3) {
               return;
            }
         }

         var4 = this;
      }

      var4.I(var1);
   }

   private void b(com.larpclient.loader.features.q0.a.c var1) {
      a var15 = null;
      com.larpclient.loader.features.q0.z.u var3 = this.b7;
      boolean var10000 = bP;
      BlockPos var4 = new BlockPos(var3.x(), var3.y(), var3.z());
      boolean var2 = var10000;
      MutableBlockPos var5 = new MutableBlockPos();
      a var14 = this;
      if (!var2) {
         if (this.V(var1, var3.id(), var5) != com.larpclient.loader.features.q0.f.b.H) {
            this.l();
            return;
         }

         var14 = this;
      }

      if (!var2) {
         if (var14.Jj.player.tickCount - this.sM <= 40) {
            BlockState var6;
            BlockItem var7;
            label54: {
               var6 = var1.t(var3.id());
               var7 = com.larpclient.loader.features.q0.f.o(var6);
               int var8 = this.l(var7);
               if (!var2) {
                  if (var8 < 0) {
                     this.K(var7);
                     return;
                  }

                  var15 = this;
                  if (var2) {
                     break label54;
                  }

                  this.U$V();
               }

               if (!this.U(var8)) {
                  this.h("Taking out " + this.Jj.player.getInventory().getItem(var8).getHoverName().getString());
                  return;
               }

               var15 = this;
            }

            BlockHitResult var9 = var15.z(var1, var3);
            if (!var2) {
               if (var9 == null) {
                  this.l();
                  return;
               }

               this.rP = var9;
               this.WR = this.Jj.level.getBlockState(var4);
            }

            BlockPos var10 = var9.getBlockPos();
            this.g(var10);
            double var11 = this.k();
            boolean var13 = com.larpclient.rj.X(this.bm, var4, var9, var7, var11, true, () -> {
               boolean var3x = bP;
               boolean var10000x = com.larpclient.rj.v(var4, var7);
               if (!var3x) {
                  if (!var10000x) {
                     return false;
                  }

                  var10000x = this.t$Z();
               }

               return var3x ? var10000x : !var10000x;
            }, () -> {
               boolean var7x = bP;
               a var10000x = this;
               if (!var7x) {
                  if (!com.larpclient.rj.D(this.bm, var10, var11)) {
                     return false;
                  }

                  var10000x = this;
               }

               if (!var7x) {
                  if (!com.larpclient.loader.features.q0.f.n(var10000x.Jj.player, var9)) {
                     return false;
                  }

                  var10000x = this;
               }

               if (!var7x) {
                  if (!com.larpclient.loader.features.q0.f.J(var10000x.Jj.player, var10)) {
                     return false;
                  }

                  var10000x = this;
               }

               boolean var8x = var10000x.g(var4, var10, var9.getDirection(), var6);
               return var7x ? var8x : var8x;
            }, var3x -> this.F(var1, var3, var3x));
            this.h(
               var13
                  ? "Placing " + var6.getBlock().getName().getString() + " at " + var4.toShortString()
                  : "Cannot place at " + var4.toShortString() + ": " + com.larpclient.rj.I(this.bm)
            );
            return;
         }

         gw.a(this.f(), a(1633, 10738), new Object[]{var4.toShortString(), com.larpclient.rj.I(this.bm)});
         this.l();
         var14 = this;
      }

      var14.i(var3.id(), a(1670, 162));
   }

   private void g(BlockPos var1) {
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (!com.larpclient.loader.features.q0.f.A(this.Jj.level.getBlockState(var1))) {
            return;
         }

         var10000 = this;
      }

      var10000.sW = true;
   }

   private boolean F(BlockPos var1) {
      boolean var2 = bP;
      byte var10000 = (byte)(com.larpclient.loader.features.q0.f.A(this.Jj.level.getBlockState(var1)) ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            a var3 = this;
            if (!var2) {
               if (this.Wo == -1000000000) {
                  return false;
               }

               var3 = this;
            }

            if (var2) {
               return (var3.Jj.player.tickCount != 0);
            }

            if (var3.Jj.player.tickCount - this.Wo < 3) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private boolean g(BlockPos var1, BlockPos var2, Direction var3, BlockState var4) {
      boolean var21 = false;
      boolean var5 = bP;
      int var10000 = (this.F(var2) ? 1 : 0);
      if (!var5) {
         if ((var10000 == 0)) {
            return false;
         }

         var10000 = (com.larpclient.loader.features.q0.f.n(var4) ? 1 : 0);
      }

      if (!var5) {
         if (var10000 != 0) {
            Vec3 var6 = this.Jj.player.getLookAngle();
            Vec3 var7 = this.Jj.player.getEyePosition();
            BlockHitResult var8 = com.larpclient.rj.T(this.bm, var7, var2, var6, this.k());
            BlockHitResult var17 = var8;
            if (!var5) {
               if (var8 == null) {
                  return false;
               }

               var17 = var8;
            }

            if (var17.getDirection() == var3) {
               ItemStack var9 = this.v(com.larpclient.loader.features.q0.f.o(var4));
               BlockState var10 = this.Jj.level.getBlockState(var1);
               CombatLocalPlayerAccessor var11 = (CombatLocalPlayerAccessor)this.Jj.player;
               float var22;
               var10000 = (var22 = Math.abs(Mth.wrapDegrees(this.Jj.player.getYRot() - var11.larpYRotLast())) - 2.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
               if (!var5) {
                  label59:
                  if (var10000 <= 0) {
                     float var23;
                     var10000 = (var23 = Math.abs(this.Jj.player.getXRot() - var11.larpXRotLast()) - 2.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
                     if (!var5) {
                        if (var10000 > 0) {
                           break label59;
                        }

                        var10000 = 2;
                     }

                     float[][] var20 = new float[var10000][];
                     var20[0] = new float[]{this.Jj.player.getYRot(), this.Jj.player.getXRot()};
                     var20[1] = new float[]{var11.larpYRotLast(), var11.larpXRotLast()};
                     float[][] var12 = var20;
                     int var13 = var12.length;
                     int var14 = 0;

                     while (true) {
                        if (var14 < var13) {
                           float[] var15 = var12[var14];
                           BlockState var16 = com.larpclient.loader.features.q0.f.D(this.Jj.player, var9, var8, var15[0], var15[1]);
                           if (!var5) {
                              var21 = com.larpclient.loader.features.q0.f.s(var4, var10, var16);
                              if (var5) {
                                 break;
                              }

                              if (!var21) {
                                 return false;
                              }

                              var14++;
                           }

                           if (!var5) {
                              continue;
                           }
                        }

                        var21 = true;
                        break;
                     }

                     return var21;
                  }

                  var10000 = 0;
               }

               return (var10000 != 0);
            }

            return false;
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private void F(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.u var2, boolean var3) {
      a var10001 = null;
      boolean var4;
      a var6;
      int var7;
      int var10002;
      label49: {
         label52: {
            var4 = bP;
            boolean var10000 = var3;
            if (!var4) {
               label53: {
                  if (var3) {
                     var6 = this;
                     if (var4) {
                        break label53;
                     }

                     if (this.rP != null) {
                        gw.a(
                           this.f(),
                           a(1995, 32318),
                           new Object[]{
                              var2.x(),
                              var2.y(),
                              var2.z(),
                              this.rP.getDirection().getSerializedName(),
                              this.rP.getBlockPos().toShortString(),
                              this.Jj.player.getMainHandItem().getHoverName().getString(),
                              this.Jj.player.blockPosition().toShortString()
                           }
                        );
                     }
                  }

                  var6 = this;
                  var10001 = this;
                  if (var4) {
                     break label52;
                  }

                  this.bM = this.Jj.player.tickCount;
                  this.b7 = null;
                  var6 = this;
               }

               var6.rP = null;
               var10000 = var3;
            }

            if (!var10000) {
               gw.a(this.f(), a(1979, -22625), new Object[]{var2.x(), var2.y(), var2.z()});
               return;
            }

            this.bF = var2;
            var6 = this;
            var7 = this.bA;
            var10002 = 1;
            if (var4) {
               break label49;
            }

            this.bA++;
            this.JN = false;
            var6 = this;
            var10001 = this;
         }

         var7 = var10001.sk.nextInt(5);
         var10002 = this.sk.nextInt(100) < 6 ? 8 + this.sk.nextInt(16) : 0;
      }

      var6.E = var7 + var10002;
      if (!var4) {
         this.r5.put(var2.id(), this.Jj.player.tickCount);
         if (this.WR != null) {
            this.rp.put(var2.id(), this.WR);
         }
      }
   }

   private void I(com.larpclient.loader.features.q0.a.c var1) {
      net.minecraft.world.item.Item var24 = null;
      a var20 = null;
      a var22 = null;
      BlockState var8x = null;
      boolean var2;
      com.larpclient.loader.features.q0.z.u var3;
      BlockPos var4;
      BlockState var7;
      int var17;
      var3 = this.b7;
      int var10000 = (bP ? 1 : 0);
      var4 = new BlockPos(var3.x(), var3.y(), var3.z());
      MutableBlockPos var5 = new MutableBlockPos();
      com.larpclient.loader.features.q0.f.b var6 = this.V(var1, var3.id(), var5);
      var7 = var1.t(var3.id());
      var2 = (var10000 != 0);
      label104:
      if (this.h == a.u.t) {
         if (var6 == com.larpclient.loader.features.q0.f.b.J) {
            var17 = (com.larpclient.loader.features.q0.f.F(var7, this.Jj.level.getBlockState(var4)) ? 1 : 0);
            if (var2) {
               break label104;
            }

            if (var17 > 0) {
               var17 = 1;
               break label104;
            }
         }

         var17 = 0;
      } else {
         label97: {
            label96:
            if (var6 == com.larpclient.loader.features.q0.f.b.g) {
               a var18 = this;
               if (!var2) {
                  if (this.rF.contains(var3.id())) {
                     break label96;
                  }

                  var18 = this;
               }

               if (var18.Jz == null) {
                  var17 = 1;
                  break label97;
               }
            }

            var17 = 0;
         }
      }

      label107: {
         int var8 = var17;
         var10000 = var8;
         if (!var2) {
            if (var8 == 0) {
               this.l();
               return;
            }

            var20 = this;
            if (var2) {
               break label107;
            }

            var10000 = this.Jj.player.tickCount - this.sM;
         }

         if (var10000 > 40) {
            gw.a(this.f(), a(1942, -13234), new Object[]{var4.toShortString(), com.larpclient.rj.I(this.bm)});
            this.l();
            this.i(var3.id(), this.h == a.u.t ? a(1941, 22902) : a(1786, -12885));
            return;
         }

         this.bq = Vec3.ZERO;
         this.sW = false;
         var20 = this;
      }

      label80: {
         label79: {
            int var9 = var20.p$I();
            var10000 = var9;
            if (!var2) {
               if (var9 < 0) {
                  break label79;
               }

               var22 = this;
               if (var2) {
                  break label80;
               }

               var10000 = (this.U(var9) ? 1 : 0);
            }

            if (var10000 == 0) {
               this.h(a(1956, -9316));
               return;
            }
         }

         var22 = this;
      }

      BlockHitResult var10 = var22.z(var1, var3);
      if (!var2) {
         if (var10 == null) {
            this.l();
            return;
         }

         this.rP = var10;
      }

      label69: {
         ItemStack var11 = this.Jj.player.getMainHandItem();
         ItemStack var23 = var11;
         if (!var2) {
            if (var11.isEmpty()) {
               var24 = Items.AIR;
               break label69;
            }

            var23 = var11;
         }

         var24 = var23.getItem();
      }

      Item var12 = var24;
      double var13 = this.k();
      boolean var15 = com.larpclient.rj.n(this.bm, var4, var12, var13, true, false, () -> {
         boolean var1x = bP;
         boolean var10000x = this.t$Z();
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      }, () -> {
         boolean var5x;
         a var6x;
         label51: {
            var5x = bP;
            Minecraft var10000x = this.Jj;
            if (!var5x) {
               if (this.Jj.player.isShiftKeyDown()) {
                  return false;
               }

               var6x = this;
               if (var5x) {
                  break label51;
               }

               var10000x = this.Jj;
            }

            if (!(var10000x.player.getDeltaMovement().horizontalDistanceSqr() < 1.0E-4)) {
               return false;
            }

            var6x = this;
         }

         float var10001;
         label53: {
            boolean var7x = com.larpclient.rj.D(var6x.bm, var4, var13);
            if (!var5x) {
               if (!var7x) {
                  return false;
               }

               var8x = var7;
               var10001 = this.Jj.player.getYRot();
               if (var5x) {
                  break label53;
               }

               var7x = com.larpclient.loader.features.q0.f.Q(var7, var10001);
            }

            if (!var7x) {
               return false;
            }

            var8x = var7;
            var10001 = ((CombatLocalPlayerAccessor)this.Jj.player).larpYRotLast();
         }

         boolean var9x = com.larpclient.loader.features.q0.f.Q(var8x, var10001);
         return var5x ? var9x : var9x;
      }, var2x -> this.L(var3, var2x));
      String var16 = this.h == a.u.e ? a(1726, -18594) : "Adjusting " + var7.getBlock().getName().getString() + " at ";
      this.h(var15 ? var16 + var4.toShortString() : "Cannot click " + var4.toShortString() + ": " + com.larpclient.rj.I(this.bm));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int p$I() {
      Inventory var5 = null;
      byte var10000 = (byte)(bP ? 1 : 0);
      Inventory var2 = this.Jj.player.getInventory();
      boolean var1 = (var10000 != 0);
      var10000 = (byte)(var2.getSelectedItem().getItem() instanceof BlockItem ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            return var2.getSelectedSlot();
         }

         var10000 = 0;
      }

      int var3 = var10000;

      int var10001;
      while (true) {
         if (var3 < 9) {
            var5 = var2;
            var10001 = var3;
            if (var1) {
               break;
            }

            var10000 = (byte)(var2.getItem(var3).isEmpty() ? 1 : 0);
            if (var1) {
               return var10000;
            }

            if (var10000 != 0) {
               return var3;
            }

            var3++;
            if (!var1) {
               continue;
            }

            var3 = 0;
         } else {
            var3 = 0;
         }

         if (var3 >= 9) {
            return -1;
         }

         var5 = var2;
         var10001 = var3;
         break;
      }

      while (true) {
         var10000 = (byte)(var5.getItem(var10001).getItem() instanceof BlockItem ? 1 : 0);
         if (var1) {
            break;
         }

         if (var1) {
            return var10000;
         }

         if (var10000 == 0) {
            return var3;
         }

         var3++;
         if (var1) {
            var10000 = -1;
            break;
         }

         if (var3 >= 9) {
            var10000 = -1;
            break;
         }

         var5 = var2;
         var10001 = var3;
      }

      return var10000;
   }

   private void L(com.larpclient.loader.features.q0.z.u var1, boolean var2) {
      a var5;
      label27: {
         boolean var10000 = bP;
         this.bM = this.Jj.player.tickCount;
         a.u var4 = this.h;
         boolean var3 = var10000;
         this.b7 = null;
         this.rP = null;
         if (!var3) {
            this.h = a.u.d;
            if (!var2) {
               gw.a(this.f(), a(1823, 2100), new Object[]{var1.x(), var1.y(), var1.z()});
               return;
            }

            var5 = this;
            if (var3) {
               break label27;
            }

            this.bF = var1;
         }

         if (var4 == a.u.e) {
            this.Jz = var1.id();
            this.be = this.Jj.player.tickCount;
            this.s = -1000000000;
            if (!var3) {
               return;
            }
         }

         var5 = this;
      }

      var5.J_++;
   }

   private boolean O(com.larpclient.loader.features.q0.a.c var1) {
      CrafterMenu var18 = null;
      int var10000 = (bP ? 1 : 0);
      int var3 = this.Jj.player.tickCount;
      int var4 = this.Jz;
      BlockPos var5 = var1.u(var4);
      this.t();
      Screen var7 = this.Jj.gui.screen();
      boolean var2 = (var10000 != 0);
      var10000 = (var7 instanceof CrafterScreen ? 1 : 0);
      if (!var2) {
         if (var10000 != 0) {
            CrafterScreen var6 = (CrafterScreen)var7;
            if (!var2) {
               var10000 = this.s;
               if (!var2) {
                  if (this.s == -1000000000) {
                     this.s = var3;
                  }

                  var10000 = var3 - this.be;
               }

               if (!var2) {
                  if (var10000 > 100) {
                     this.Jz = null;
                     this.Jj.player.closeContainer();
                     this.i(var4, a(1981, 27505));
                     return true;
                  }

                  this.h("Setting the crafter's slots at " + var5.toShortString());
                  if (var2) {
                     return (var3 != 0);
                  }

                  var10000 = var3 - this.s;
               }

               if (var10000 >= 6) {
                  if (var2) {
                     return (var3 != 0);
                  }

                  if (var3 - this.sd >= 4) {
                     CrafterMenu var11 = (CrafterMenu)var6.getMenu();
                     int[] var8 = (int[])var1.I.get(var4);
                     int var9 = 0;

                     int var10;
                     while (true) {
                        if (var9 < 9) {
                           if (var2) {
                              return true;
                           }

                           var10000 = Arrays.binarySearch(var8, var9);
                           if (!var2) {
                              var10000 = var10000 >= 0 ? 1 : 0;
                           }

                           var10 = var10000;
                           var10000 = (var11.isSlotDisabled(var9) ? 1 : 0);
                           if (var2) {
                              break;
                           }

                           if (var10000 != var10) {
                              var10000 = var10;
                              break;
                           }

                           var9++;
                           if (!var2) {
                              continue;
                           }
                        }

                        this.rF.add(var4);
                        this.Jz = null;
                        this.Jj.player.closeContainer();
                        this.bM = var3;
                        gw.C(this.f(), a(1724, -28432), new Object[]{var5.toShortString(), Arrays.toString(var8)});
                        return true;
                     }

                     label83: {
                        label82: {
                           if (!var2) {
                              if (var10000 == 0) {
                                 break label82;
                              }

                              var18 = var11;
                              if (var2) {
                                 break label83;
                              }

                              var10000 = (var11.getSlot(var9).getItem().isEmpty() ? 1 : 0);
                           }

                           if (var10000 == 0) {
                              this.Jz = null;
                              this.Jj.player.closeContainer();
                              this.i(var4, a(2031, -20223));
                              return true;
                           }
                        }

                        var18 = var11;
                     }

                     int var10002 = var10;
                     if (!var2) {
                        var10002 = var10 == 0 ? 1 : 0;
                     }

                     var18.setSlotState(var9, (var10002 != 0));
                     int var10003 = var10;
                     if (!var2) {
                        var10003 = var10 == 0 ? 1 : 0;
                     }

                     this.Jj.gameMode.handleSlotStateChanged(var9, var11.containerId, (var10003 != 0));
                     this.sd = var3;
                     return true;
                  }
               }

               return true;
            }
         }

         if (var2) {
            return (var3 != 0);
         }

         var10000 = var3 - this.be;
      }

      if (var10000 <= 50) {
         this.h("Waiting for the crafter at " + var5.toShortString() + " to open");
         return true;
      } else {
         this.Jz = null;
         this.i(var4, a(1933, -25312));
         return false;
      }
   }

   private int l(Item var1) {
      Inventory var3 = this.Jj.player.getInventory();
      int var4 = 0;
      boolean var2 = bP;

      byte var10000;
      while (true) {
         if (var4 < 9) {
            var10000 = (byte)(var3.getItem(var4).is(var1) ? 1 : 0);
            if (var2) {
               break;
            }

            if (var2) {
               return var10000;
            }

            if (var10000 != 0) {
               return var4;
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private boolean U(int var1) {
      boolean var2;
      a var5;
      label32: {
         boolean var10000 = bP;
         Inventory var3 = this.Jj.player.getInventory();
         var2 = var10000;
         int var4 = var3.getSelectedSlot();
         if (!var2) {
            if (var4 != var1) {
               var3.setSelectedSlot(var1);
               this.B = var1;
               this.f = this.Jj.player.tickCount;
               return false;
            }

            var5 = this;
            if (var2) {
               break label32;
            }

            var4 = this.B;
         }

         if (var4 != var1) {
            this.B = var1;
            this.f = this.Jj.player.tickCount;
         }

         var5 = this;
      }

      int var6 = var5.Jj.player.tickCount;
      if (!var2) {
         var6 = var5.Jj.player.tickCount - this.f >= 3 ? 1 : 0;
      }

      return (var6 != 0);
   }

   private void K(Item var1) {
      com.larpclient.loader.features.q0.z.u var3 = this.b7;
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (!(Boolean)this.J2.getValue()) {
            this.l();
            this.o("put " + R(var1) + " in your hotbar (Refill Hotbar is off)");
            this.i(var3.id(), a(1740, -23182));
            return;
         }

         var10000 = this;
      }

      label43: {
         if (!var2) {
            if (var10000.g(var1) != -2) {
               return;
            }

            var10000 = this;
            if (var2) {
               break label43;
            }

            this.l();
            var10000 = this;
         }

         if (var10000.q.startsWith(a(1739, -4932))) {
            this.o(this.q);
         }

         var10000 = this;
      }

      String var5;
      int var10001;
      label32: {
         var10001 = var3.id();
         a var10002 = this;
         if (!var2) {
            if (this.q.startsWith(a(1546, 6852))) {
               var5 = a(1885, 3209);
               break label32;
            }

            var10002 = this;
         }

         var5 = var10002.q;
      }

      var10000.i(var10001, var5);
   }

   private int g(Item var1) {
      a var21 = null;
      int var10000 = (bP ? 1 : 0);
      int var3 = this.l(var1);
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (var3 < 0) {
            Inventory var4 = this.Jj.player.getInventory();
            int var5 = -1;
            int var6 = 9;

            while (true) {
               label216:
               if (var6 < 36) {
                  var10000 = (var4.getItem(var6).is(var1) ? 1 : 0);
                  if (var2) {
                     break;
                  }

                  label213: {
                     if (!var2) {
                        if (var10000 == 0) {
                           break label213;
                        }

                        var10000 = var6;
                     }

                     var5 = var10000;
                     if (!var2) {
                        break label216;
                     }
                  }

                  var6++;
                  if (!var2) {
                     continue;
                  }
               }

               var10000 = var5;
               break;
            }

            if (!var2) {
               if (var10000 < 0) {
                  this.q = "no " + R(var1) + " left";
                  return -2;
               }

               var6 = -1;
               var10000 = 0;
            }

            int var7 = var10000;

            while (var7 < 9) {
               var10000 = var6;
               if (!var2) {
                  if (var6 >= 0) {
                     break;
                  }

                  var10000 = (var4.getItem(var7).isEmpty() ? 1 : 0);
               }

               label198: {
                  if (!var2) {
                     if (var10000 == 0) {
                        break label198;
                     }

                     var10000 = var7;
                  }

                  var6 = var10000;
               }

               var7++;
               if (var2) {
                  break;
               }
            }

            Map var12 = this.o();
            int var8 = 0;

            label228: {
               label183: {
                  label229: {
                     label244: {
                        while (true) {
                           if (var8 < 9) {
                              var10000 = var6;
                              if (var2 || var2) {
                                 break;
                              }

                              if (var6 < 0) {
                                 ItemStack var9 = var4.getItem(var8);
                                 if (!var2) {
                                    label172:
                                    if (var9.getItem() instanceof BlockItem) {
                                       var10000 = (var12.containsKey(var9.getItem()) ? 1 : 0);
                                       if (!var2) {
                                          if (var10000 != 0) {
                                             break label172;
                                          }

                                          var10000 = var8;
                                       }

                                       if (!var2) {
                                          if (var10000 == var4.getSelectedSlot()) {
                                             break label172;
                                          }

                                          var10000 = var8;
                                       }

                                       var6 = var10000;
                                    }

                                    var8++;
                                 }

                                 if (!var2) {
                                    continue;
                                 }
                              }
                           }

                           var10000 = Integer.MAX_VALUE;
                           if (var2) {
                              break label244;
                           }

                           var8 = Integer.MAX_VALUE;
                           var10000 = var6;
                           break;
                        }

                        if (var10000 < 0) {
                           int var13 = 0;

                           while (var13 < 9) {
                              ItemStack var10 = var4.getItem(var13);
                              if (var2) {
                                 break label229;
                              }

                              label147:
                              if (!var2) {
                                 label145:
                                 if (var10.getItem() instanceof BlockItem) {
                                    var10000 = (var10.is(var1) ? 1 : 0);
                                    if (!var2) {
                                       if (var10000 != 0) {
                                          break label145;
                                       }

                                       var10000 = var13;
                                    }

                                    if (!var2) {
                                       if (var10000 == var4.getSelectedSlot()) {
                                          break label145;
                                       }

                                       var10000 = var12.getOrDefault(var10.getItem(), 0);
                                    }

                                    int var11 = var10000;
                                    if (var2) {
                                       break label147;
                                    }

                                    if (var11 < var8) {
                                       var8 = var11;
                                       var6 = var13;
                                    }
                                 }

                                 var13++;
                              }

                              if (var2) {
                                 break;
                              }
                           }
                        }

                        var10000 = var6;
                     }

                     if (var2) {
                        break label183;
                     }

                     if (var10000 < 0) {
                        this.q = "make room in your hotbar for " + R(var1) + " (an empty slot, or a block)";
                        return -2;
                     }

                     this.bq = Vec3.ZERO;
                     var21 = this;
                     if (var2) {
                        break label228;
                     }

                     this.sW = false;
                  }

                  double var25;
                  var10000 = (var25 = this.Jj.player.getDeltaMovement().horizontalDistanceSqr() - 1.0E-4) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
               }

               if (var10000 > 0) {
                  this.Ju = -1000000000;
                  this.h(a(1580, 745));
                  return -1;
               }

               var21 = this;
            }

            var10000 = var21.Ju;
            if (!var2) {
               if (var21.Ju == -1000000000) {
                  this.Ju = this.Jj.player.tickCount;
               }

               if (var2) {
                  return this.Jj.player.tickCount;
               }

               var10000 = this.Jj.player.tickCount - this.Ju;
            }

            label110:
            if (var10000 >= 4) {
               a var24 = this;
               if (!var2) {
                  if (this.Jj.player.tickCount - this.o < 4) {
                     break label110;
                  }

                  this.g(var5, var6);
                  gw.a(this.f(), a(1945, -7491), new Object[]{R(var1), var5, var6 + 1});
                  var24 = this;
               }

               var24.h("Moved " + R(var1) + " into hotbar slot " + (var6 + 1));
               return -1;
            }

            this.h("Moving " + R(var1) + " into the hotbar");
            return -1;
         }

         var10000 = var3;
      }

      return var10000;
   }

   private void g(int var1, int var2) {
      InventoryMenu var3 = this.Jj.player.inventoryMenu;
      this.Jj.gameMode.handleContainerInput(var3.containerId, var1, var2, ContainerInput.SWAP, this.Jj.player);
      this.o = this.Jj.player.tickCount;
      this.Ju = -1000000000;
   }

   private Map<Item, Integer> o$MapItemInteger() {
      boolean var10000 = bP;
      com.larpclient.loader.features.q0.a.c var2 = this.rC;
      HashMap var3 = new HashMap();
      boolean var1 = var10000;
      if (var2 == null) {
         return var3;
      }

      int var4 = 0;

      while (var4 < var2.Y) {
         label47: {
            label55: {
               com.larpclient.loader.features.q0.a.c var6 = var2;
               if (!var1) {
                  if (var2.V(var4) != com.larpclient.loader.features.q0.f.b.H) {
                     break label55;
                  }

                  var6 = var2;
               }

               if (!var1) {
                  if (var6.t(var4) == null) {
                     break label55;
                  }

                  var6 = var2;
               }

               if (!var1) {
                  if (var6.N(var4)) {
                     break label55;
                  }

                  var6 = var2;
               }

               BlockItem var5 = com.larpclient.loader.features.q0.f.o(var6.t(var4));
               if (var1) {
                  break label47;
               }

               if (var5 != null) {
                  var3.merge(var5, 1, Integer::sum);
               }
            }

            var4++;
         }

         if (var1) {
            break;
         }
      }

      return var3;
   }

   private void G(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.a var2) {
      a var19 = null;
      a var21 = null;
      a var22 = null;
      a var17;
      label187: {
         boolean var3;
         label184: {
            label188: {
               boolean var10000 = bP;
               BlockPos var4 = this.J();
               com.larpclient.loader.features.q0.z.u var5 = var2.toward();
               var3 = var10000;
               BlockPos var6 = new BlockPos(var5.x(), var5.y(), var5.z());
               if (!var3) {
                  label180: {
                     label179:
                     if (this.b4.V()) {
                        int var15 = (var6.equals(this.sz) ? 1 : 0);
                        if (!var3) {
                           if (var15 == 0) {
                              var17 = this;
                              if (var3) {
                                 break label180;
                              }

                              if (this.Jj.player.tickCount - this.br > 20) {
                                 break label179;
                              }
                           }

                           var17 = this;
                           if (var3) {
                              break label187;
                           }

                           var15 = this.Jj.player.tickCount - this.br;
                        }

                        if (var15 <= 100) {
                           break label188;
                        }
                     }

                     this.br = this.Jj.player.tickCount;
                     this.sz = var6;
                     var17 = this;
                  }

                  var17.Je = var2.walkingFor();
               }

               com.larpclient.loader.features.q0.w.v var8;
               label199: {
                  w.h var7 = new w.h(
                     Math.min(var1.z, var4.getX()) - 10,
                     Math.min(var1.S, var4.getY()) - 6,
                     Math.min(var1.T, var4.getZ()) - 10,
                     Math.max(var1.W, var4.getX()) + 10,
                     Math.max(var1.L, var4.getY()) + 6,
                     Math.max(var1.q, var4.getZ()) + 10
                  );
                  var8 = com.larpclient.loader.features.q0.w.q(
                     new y(var0 -> -1, false),
                     var4.getX(),
                     var4.getY(),
                     var4.getZ(),
                     w.o.d(var2.stands(), var5.x(), var5.y() - 1, var5.z(), this.k()),
                     var7,
                     ((com.larpclient.loader.features.q0.w.j)null).walking(16000)
                  );
                  if (!var3) {
                     label164:
                     if (var8.found()) {
                        boolean var18 = var8.steps().isEmpty();
                        if (!var3) {
                           if (var18) {
                              break label164;
                           }

                           var19 = this;
                           if (var3) {
                              break label199;
                           }

                           var18 = this.r$Z();
                        }

                        if (var18) {
                           var19 = this;
                           if (var3) {
                              break label199;
                           }

                           if (this.bE.cells().isEmpty()) {
                              var19 = this;
                              if (var3) {
                                 break label199;
                              }

                              if (this.r9 != null) {
                                 var19 = var8.steps();
                                 if (var3) {
                                    break label199;
                                 }

                                 if (var19.stream().anyMatch(var1x -> {
                                    boolean var2x = bP;
                                    int var10000x = var1x.y();
                                    if (!var2x) {
                                       var10000x = var10000x < this.bE.outY() - 1 ? 1 : 0;
                                    }

                                    return (var10000x != 0);
                                 })) {
                                    var19 = new y(var0 -> -1, false);
                                    if (var3) {
                                       break label199;
                                    }

                                    com.larpclient.loader.features.q0.w.v var9 = com.larpclient.loader.features.q0.w.q(
                                       (w.y)var19,
                                       this.r9.x(),
                                       this.r9.ground(),
                                       this.r9.z(),
                                       w.o.d(var2.stands(), var5.x(), var5.y() - 1, var5.z(), this.k()),
                                       var7,
                                       ((com.larpclient.loader.features.q0.w.j)null).walking(16000)
                                    );
                                    if (var9.found()) {
                                       this.b4.X();
                                       gw.a(this.f(), a(1894, 6289), new Object[]{var6.toShortString()});
                                       this.y(this.bE);
                                       return;
                                    }
                                 }
                              }
                           }
                        }

                        this.b4.k(var8.steps());
                        this.b4.U();
                        this.bt = 0.3 + this.sk.nextDouble() * 0.7;
                        this.rM = this.sk.nextDouble() * Math.PI * 2.0;
                        var19 = this.Wg.getOrDefault(var5.id(), a.u.d);
                        break label199;
                     }

                     this.b4.X();
                     if (var3) {
                        break label184;
                     }
                  }

                  if (this.w()) {
                     this.y(this.bE);
                     return;
                  }

                  gw.a(this.f(), a(1972, -15468), new Object[]{var6.toShortString(), var8.explored()});
                  break label184;
               }

               BlockItem var12 = var19 == a.u.d ? com.larpclient.loader.features.q0.f.o(var1.t(var5.id())) : null;
               int var10 = var12 == null ? -1 : this.l(var12);
               if (var10 >= 0) {
                  this.Jj.player.getInventory().setSelectedSlot(var10);
               }

               com.larpclient.loader.features.q0.w.s var11 = (com.larpclient.loader.features.q0.w.s)var8.steps().getLast();
               this.w = new BlockPos(var11.x(), var11.y(), var11.z());
               ((com.larpclient.gw)null).a(this.f(), a(1644, 1320), new Object[]{var8.steps().size(), this.w.toShortString(), var6.toShortString()});
            }

            var17 = this;
            break label187;
         }

         Boolean var20 = (Boolean)this.WU.getValue();
         if (!var3) {
            label127: {
               if (var20) {
                  var21 = this;
                  if (var3) {
                     break label127;
                  }

                  if (this.J0 == null) {
                     var21 = this;
                     if (var3) {
                        break label127;
                     }

                     if (this.u(var1, var2)) {
                        return;
                     }
                  }
               }

               var21 = this.WU.getValue();
            }

            var20 = (Boolean)var21;
         }

         label194: {
            label195: {
               if (!var3) {
                  label196: {
                     if (var20) {
                        var22 = this;
                        if (var3) {
                           break label196;
                        }

                        if (this.J0 == null) {
                           var22 = this;
                           if (var3) {
                              break label196;
                           }

                           if (this.L(var1, var2.walkingFor())) {
                              return;
                           }
                        }
                     }

                     var17 = this;
                     if (var3) {
                        break label195;
                     }

                     var22 = this.WU.getValue();
                  }

                  var20 = (Boolean)var22;
               }

               if (!var20) {
                  break label194;
               }

               var17 = this;
            }

            if (!var3) {
               if (var17.J0 != null) {
                  break label194;
               }

               var17 = this;
            }

            if (var17.Q(var1, var2)) {
               return;
            }
         }

         for (com.larpclient.loader.features.q0.z.u var14 : var2.walkingFor()) {
            this.i(var14.id(), a(1620, -23659));
            if (var3) {
               break;
            }
         }

         return;
      }

      var17.y();
   }

   private void y() {
      java.lang.String var15 = null;
      a var9 = null;
      boolean var1;
      com.larpclient.loader.features.q0.s.i var2;
      boolean var10001;
      boolean var10000 = bP;
      var2 = this.b4.X(this.k(), var0 -> -1, (Boolean)this.Wf.getValue());
      var1 = var10000;
      this.bq = this.b4.c();
      var10001 = this.b4.Y();
      label149:
      if (!var1) {
         if (!var10001) {
            var10001 = this.C();
            if (var1) {
               break label149;
            }

            if (!var10001) {
               var10001 = false;
               break label149;
            }
         }

         var10001 = true;
      }

      this.sI = var10001;
      var10001 = this.b4.a();
      label141:
      if (!var1) {
         label124:
         if (!var10001) {
            label153: {
               Object var11 = this;
               if (!var1) {
                  if (!(Boolean)this.bh.getValue()) {
                     break label153;
                  }

                  var11 = this;
               }

               if (!var1) {
                  if (!((a)var11).d$Z()) {
                     break label153;
                  }

                  var11 = this;
               }

               if (!var1) {
                  if (((a)var11).b4.q().isEmpty()) {
                     break label153;
                  }

                  var11 = this.b4.q().getFirst();
               }

               if (((com.larpclient.loader.features.q0.w.s)var11).move() == com.larpclient.loader.features.q0.w.q.Z) {
                  break label124;
               }
            }

            var10001 = false;
            break label141;
         }

         var10001 = true;
      }

      label119: {
         label154: {
            this.sW = var10001;
            a var12 = this;
            if (!var1) {
               if (!this.b4.Z()) {
                  break label154;
               }

               var12 = this;
            }

            var10001 = var12.sW;
            if (var1) {
               break label119;
            }

            if (!var12.sW) {
               var10001 = true;
               break label119;
            }
         }

         var10001 = false;
      }

      label108: {
         this.JJ = var10001;
         a var14 = this;
         if (!var1) {
            if (this.sz == null) {
               var15 = a(2047, -30264);
               break label108;
            }

            var14 = this;
         }

         var15 = var14.sz.toShortString();
      }

      this.h("Walking to " + var15);
      com.larpclient.loader.features.q0.s.i var6 = var2;
      if (!var1) {
         if (var2 == com.larpclient.loader.features.q0.s.i.i) {
            this.b4.X();
            this.rz = 0;
            this.JL = 12;
            this.JN = true;
            BlockPos var3 = this.J();
            this.rc.Z(var3.getX(), var3.getY(), var3.getZ());
            if (!var1) {
               return;
            }
         }

         var6 = var2;
      }

      if (var6 == com.larpclient.loader.features.q0.s.i.k) {
         a var7 = this;
         if (!var1) {
            gw.a(this.f(), a(1901, -30309), new Object[]{this.b4.B()});
            this.b4.X();
            if (this.J0 == ((com.larpclient.loader.features.q0.a.b)null).H) {
               this.v(a(1808, 3413));
               return;
            }

            var7 = this;
         }

         label156: {
            com.larpclient.loader.features.q0.a.j var8 = var7.U;
            if (!var1) {
               if (var7.U == ((com.larpclient.loader.features.q0.a.j)null).S) {
                  this.s(a(1287, -6919));
                  return;
               }

               var9 = this;
               if (var1) {
                  break label156;
               }

               var8 = this.U;
            }

            if (var8 == ((com.larpclient.loader.features.q0.a.j)null).n) {
               return;
            }

            var9 = this;
         }

         if (!var1) {
            if (var9.w != null) {
               this.rc.N(this.w.getX(), this.w.getY(), this.w.getZ());
            }

            var9 = this;
         }

         if (!var1) {
            if (++var9.rz < 3) {
               return;
            }

            this.rz = 0;
            var9 = this;
         }

         for (com.larpclient.loader.features.q0.z.u var4 : var9.Je) {
            this.i(var4.id(), a(1898, -14525));
            if (var1) {
               break;
            }
         }
      }
   }

   private void W() {
      double var12 = 0;
      Vec3 var10 = null;
      double var11 = 0;
      boolean var10000 = bP;
      this.JL--;
      boolean var1 = var10000;
      a var9 = this;
      if (!var1) {
         if (!this.L) {
            a var13 = this;
            if (!var1) {
               if (this.Jj.player.getDeltaMovement().horizontalDistance() < 0.03) {
                  this.JL = 0;
               }

               var13 = this;
            }

            var13.h(a(1307, -26482));
            return;
         }

         var9 = this;
      }

      if (!var1) {
         if (var9.JL <= 0) {
            this.L = false;
         }

         var9 = this;
      }

      Vec3 var4;
      label58: {
         label64: {
            label65: {
               BlockPos var2 = var9.J();
               Vec3 var3 = Vec3.atBottomCenterOf(var2);
               var4 = var3.subtract(this.Jj.player.position()).multiply(1.0, 0.0, 1.0);
               double var5 = this.Jj.player.getDeltaMovement().horizontalDistance();
               var10 = var4;
               if (!var1) {
                  if (var4.length() < 0.12) {
                     var11 = var5;
                     if (var1) {
                        break label65;
                     }

                     if (var5 < 0.01) {
                        this.JL = 0;
                        this.L = false;
                        return;
                     }
                  }

                  var10 = var4;
               }

               if (var1) {
                  break label64;
               }

               var11 = var10.lengthSqr();
            }

            if (var11 < 1.0E-6) {
               var12 = 0.0;
               break label58;
            }

            var10 = this.Jj.player.getDeltaMovement().multiply(1.0, 0.0, 1.0);
         }

         var12 = var10.dot(var4.normalize());
      }

      double var7 = var12;
      this.sW = true;
      this.bq = this.Y.d(var4.length(), var7, q7.i(this.bm)) ? var4 : Vec3.ZERO;
      this.h(a(1747, -926));
   }

   private boolean C() {
      a var5 = null;
      a var7 = null;
      int var2 = this.Jj.player.tickCount;
      boolean var1 = bP;
      int var10000 = (this.b4.E() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            var10000 = (this.b4.Z() ? 1 : 0);
            if (var1) {
               return var10000;
            }

            if (var10000 != 0) {
               var10000 = (this.Jj.player.isSprinting() ? 1 : 0);
               if (var1) {
                  return var10000;
               }

               label76:
               if (var10000 != 0) {
                  a var3 = this;
                  if (!var1) {
                     if (!this.Jj.player.onGround()) {
                        break label76;
                     }

                     var3 = this;
                  }

                  if (!var1) {
                     if (!var3.Jj.level.noCollision(this.Jj.player, this.Jj.player.getBoundingBox().move(0.0, 1.3, 0.0))) {
                        return false;
                     }

                     var3 = this;
                  }

                  int var10001;
                  SplittableRandom var10002;
                  byte var10003;
                  label89: {
                     label62: {
                        label90: {
                           var10000 = var3.b5;
                           label60:
                           if (!var1) {
                              if (var3.b5 != -1000000000) {
                                 var10000 = var2;
                                 if (var1) {
                                    break label60;
                                 }

                                 if (var2 < this.b5) {
                                    this.rO++;
                                    return true;
                                 }
                              }

                              var5 = this;
                              if (var1) {
                                 break label90;
                              }

                              var10000 = this.sA;
                           }

                           if (var10000 != -1000000000) {
                              var10000 = var2;
                              if (var1) {
                                 break label62;
                              }

                              if (var2 < this.sA) {
                                 return false;
                              }
                           }

                           var7 = this;
                           var10001 = var2 + 30;
                           var10002 = this.sk;
                           var10003 = 110;
                           if (var1) {
                              break label89;
                           }

                           this.sA = var10001 + this.sk.nextInt(110);
                           var5 = this;
                        }

                        var10000 = var5.sk.nextInt(100);
                     }

                     if (var10000 >= 60) {
                        return false;
                     }

                     var7 = this;
                     var10001 = var2 + 12;
                     var10002 = this.sk;
                     var10003 = 45;
                  }

                  var7.b5 = var10001 + var10002.nextInt(var10003);
                  this.rO++;
                  return true;
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private void q$V() {
      int var7 = 0;
      java.lang.String var8 = null;
      java.lang.String var10 = null;
      a var9 = null;
      boolean var1;
      float var2;
      float var5;
      label70: {
         boolean var10000 = bP;
         var2 = this.Jj.player.getYRot();
         var1 = var10000;
         var5 = this.bs;
         if (!var1) {
            if (Float.isNaN(this.bs)) {
               var5 = 0.0F;
               break label70;
            }

            var5 = var2 - this.bs;
         }

         var5 = Mth.wrapDegrees(var5);
      }

      float var3;
      label64: {
         label63: {
            label73: {
               label61: {
                  var3 = var5;
                  this.bs = var2;
                  this.J5 = Math.max(this.J5, Math.abs(var3));
                  var5 = Math.abs(var3);
                  float var10001 = 26.0F;
                  if (!var1) {
                     if (var5 > 26.0F) {
                        var7 = this.sv;
                        if (var1) {
                           break label61;
                        }

                        if (this.sv < 12) {
                           String var11;
                           Object[] var10002;
                           label56: {
                              label55: {
                                 this.sv++;
                                 var8 = this.f();
                                 var10 = a(1636, 1122);
                                 var10002 = new Object[]{String.format(Locale.ROOT, a(1689, -5054), var3), this.T(), null};
                                 boolean var10005 = h_.D();
                                 if (!var1) {
                                    if (!var10005) {
                                       break label55;
                                    }

                                    var10005 = h_.P(com.larpclient.h_.d.P);
                                 }

                                 if (var10005) {
                                    var11 = a(1985, 2160);
                                    break label56;
                                 }
                              }

                              var11 = a(1574, -2771);
                           }

                           var10002[2] = var11;
                           gw.C(var8, var10, var10002);
                        }
                     }

                     var5 = Math.abs(var3);
                     if (var1) {
                        break label73;
                     }

                     var10001 = 6.0F;
                  }

                  float var12;
                  var7 = (var12 = var5 - var10001) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
               }

               if (var7 <= 0) {
                  break label63;
               }

               var9 = this;
               if (var1) {
                  break label64;
               }

               var5 = Math.abs(this.W2);
            }

            if (var5 > 6.0F && Math.signum(var3) != Math.signum(this.W2)) {
               this.rI++;
            }
         }

         var9 = this;
      }

      var9.W2 = var3;
   }

   private void U$V() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!(Boolean)this.bh.getValue()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.Jj.player.onGround()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.d$Z()) {
            return;
         }

         var10000 = this;
      }

      var10000.sW = true;
   }

   private boolean d$Z() {
      boolean var15 = false;
      byte var10000 = (byte)(bP ? 1 : 0);
      BlockPos var2 = this.J();
      Iterator var3 = Plane.HORIZONTAL.iterator();
      boolean var1 = (var10000 != 0);

      while (true) {
         if (var3.hasNext()) {
            Direction var4 = (Direction)var3.next();
            BlockPos var5 = var2.relative(var4);
            a var11 = this;
            if (!var1) {
               var10000 = (byte)(this.q(var5) ? 1 : 0);
               if (var1) {
                  break;
               }

               if (var10000 == 0) {
                  continue;
               }

               var11 = this;
            }

            label91: {
               BlockPos var10001 = var5.below();
               if (!var1) {
                  if (!var11.q(var10001)) {
                     break label91;
                  }

                  var11 = this;
                  var10001 = var5.below(2);
               }

               boolean var13 = var11.q(var10001);
               if (var1) {
                  return var13;
               }

               if (var13) {
                  return true;
               }
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = 4;
         break;
      }

      int[][] var14 = new int[var10000][];
      var14[0] = new int[]{1, 1};
      var14[1] = new int[]{1, -1};
      var14[2] = new int[]{-1, 1};
      var14[3] = new int[]{-1, -1};
      int[][] var8 = var14;
      int var9 = var8.length;
      int var10 = 0;

      while (true) {
         if (var10 < var9) {
            int[] var6 = var8[var10];
            BlockPos var7 = var2.offset(var6[0], 0, var6[1]);
            if (!var1) {
               var15 = this.q(var7);
               if (var1) {
                  break;
               }

               label52:
               if (var15) {
                  a var16 = this;
                  BlockPos var18 = var7;
                  if (!var1) {
                     if (!this.q(var7.below())) {
                        break label52;
                     }

                     var16 = this;
                     var18 = var7.below(2);
                  }

                  boolean var17 = var16.q(var18);
                  if (var1) {
                     return var17;
                  }

                  if (var17) {
                     return true;
                  }
               }

               var10++;
            }

            if (!var1) {
               continue;
            }
         }

         var15 = false;
         break;
      }

      return var15;
   }

   private boolean q(BlockPos var1) {
      BlockState var2 = this.Jj.level.getBlockState(var1);
      return var2.getCollisionShape(this.Jj.level, var1).isEmpty();
   }

   private Item Y$Item() {
      boolean var10000 = bP;
      Item var2 = this.o$Item();
      boolean var1 = var10000;
      if (var2 != null) {
         a var3 = this;
         if (!var1) {
            if (this.rC == null) {
               return var2;
            }

            var3 = this;
         }

         return O(var3.rC, var2) ? null : var2;
      } else {
         return null;
      }
   }

   private Item o$Item() {
      int var4;
      boolean var10000 = bP;
      String var2 = (String)this.rt.getValue();
      boolean var1 = var10000;
      byte var3 = -1;
      var4 = var2.hashCode();
      label51:
      if (!var1) {
         switch (var4) {
            case 1847455552:
               var4 = (var2.equals(a(1283, 20606)) ? 1 : 0);
               if (var1) {
                  break label51;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 801497935:
               var4 = (var2.equals(a(1608, -4155)) ? 1 : 0);
               if (var1) {
                  break label51;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 620402156:
               var4 = (var2.equals(a(1982, 8512)) ? 1 : 0);
               if (var1) {
                  break label51;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (!var1) {
                  break;
               }
            case 2029746065:
               var4 = (var2.equals(a(2045, -22639)) ? 1 : 0);
               if (var1) {
                  break label51;
               }

               if (var4 != 0) {
                  var3 = 3;
               }
         }

         var4 = var3;
      }
      return switch (var4) {
         case 0 -> Items.COBBLESTONE;
         case 1 -> Items.NETHERRACK;
         case 2 -> Items.COBBLED_DEEPSLATE;
         case 3 -> this.E();
         default -> Items.DIRT;
      };
   }

   private Item E() {
      net.minecraft.resources.@org.jspecify.annotations.Nullable Identifier var8 = null;
      String var7 = null;
      boolean var10000 = bP;
      String var2 = ((String)this.WW.getValue()).trim().toLowerCase(Locale.ROOT);
      boolean var1 = var10000;
      String var6 = var2;
      if (!var1) {
         if (var2.equals(this.i)) {
            return this.X;
         }

         this.i = var2;
         this.X = null;
         this.rU = "";
         var6 = var2;
      }

      label88: {
         if (!var1) {
            if (var6.isEmpty()) {
               var8 = null;
               break label88;
            }

            var6 = var2;
         }

         label77: {
            if (!var1) {
               if (var6.contains(":")) {
                  var7 = var2;
                  break label77;
               }

               var6 = var2;
            }

            var7 = "minecraft:" + var6;
         }

         var8 = Identifier.tryParse(var7);
      }

      label89: {
         Identifier var3;
         label66: {
            var3 = var8;
            if (!var1) {
               if (!var2.isEmpty()) {
                  break label66;
               }

               this.rU = a(1679, -22370);
            }

            if (!var1) {
               break label89;
            }
         }

         label60: {
            label59: {
               if (var3 != null) {
                  var9 = BuiltInRegistries.ITEM;
                  if (var1) {
                     break label60;
                  }

                  if (BuiltInRegistries.ITEM.containsKey(var3)) {
                     break label59;
                  }
               }

               this.rU = "no block is called " + var2 + " (Custom Pillar Block)";
               if (!var1) {
                  break label89;
               }
            }

            var9 = BuiltInRegistries.ITEM.getValue(var3);
         }

         Item var4;
         String var5;
         label51: {
            var4 = (Item)var9;
            var5 = y(var4);
            if (!var1) {
               if (var5 != null) {
                  break label51;
               }

               this.X = var4;
            }

            if (!var1) {
               break label89;
            }
         }

         this.rU = R(var4) + " " + var5 + " (Custom Pillar Block)";
      }

      a var10 = this;
      if (!var1) {
         if (!this.rU.isEmpty()) {
            gw.C(this.f(), a(1665, -32204), new Object[]{var2, this.rU});
            if (!var1) {
               return this.X;
            }
         }

         var10 = this;
      }

      gw.a(var10.f(), a(1683, 15141), new Object[]{R(this.X)});
      return this.X;
   }

   public static String y(Item var0) {
      boolean var1 = bP;
      Item var10000 = var0;
      if (!var1) {
         if (!(var0 instanceof BlockItem)) {
            return a(1852, 11545);
         }

         var10000 = var0;
      }

      BlockItem var2 = (BlockItem)var10000;
      if (!var1) {
         BlockState var3 = var2.getBlock().defaultBlockState();
         EmptyBlockGetter var4 = EmptyBlockGetter.INSTANCE;
         BlockState var5 = var3;
         if (!var1) {
            if (com.larpclient.loader.features.q0.f.B(var3)) {
               return a(1296, -7919);
            }

            var5 = var3;
         }

         if (!var1) {
            if (var5.hasBlockEntity()) {
               return a(1695, 10672);
            }

            var5 = var3;
         }

         EmptyBlockGetter var10001 = var4;
         if (!var1) {
            if (var5.getDestroySpeed(var4, BlockPos.ZERO) < 0.0F) {
               return a(1642, -10957);
            }

            var5 = var3;
            var10001 = var4;
         }

         return !Block.isShapeFullBlock(var5.getCollisionShape(var10001, BlockPos.ZERO)) ? a(1799, 23220) : null;
      } else {
         return a(1852, 11545);
      }
   }

   private String S$String() {
      boolean var10000 = bP;
      Item var2 = this.o$Item();
      boolean var1 = var10000;
      Item var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return this.rU;
         }

         var3 = var2;
      }

      return "the build uses " + R(var3).toLowerCase(Locale.ROOT) + "; pick another Pillar Block for temporary pillars";
   }

   private String x$String() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!(Boolean)this.WU.getValue()) {
            return a(1643, -31899);
         }

         var10000 = this;
      }

      Item var2 = var10000.o$Item();
      Item var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return this.rU + ".";
         }

         var3 = this.Y$Item();
      }

      if (!var1) {
         if (var3 == null) {
            return "The schematic uses " + R(var2) + "; pick another pillar block.";
         }

         var3 = var2;
      }

      return "Pillars, supports and walkways use " + R(var3) + ".";
   }

   private String E$String() {
      com.larpclient.module.vp var12 = null;
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.M()) {
            return a(1586, -14855);
         }

         var10000 = this;
      }

      ItemStack var2 = var10000.Jj.player.getMainHandItem();
      ItemStack var6 = var2;
      if (!var1) {
         if (var2.isEmpty()) {
            return a(1626, -28149);
         }

         var6 = var2;
      }

      Item var3 = var6.getItem();
      String var4 = y(var3);
      String var7 = var4;
      if (!var1) {
         if (var4 == null) {
            var10000 = this;
            label84:
            if (!var1) {
               if (this.rC != null) {
                  var10000 = this;
                  if (var1) {
                     break label84;
                  }

                  if (O(this.rC, var3)) {
                     return "The schematic uses " + R(var3) + "; hold a block it does not use.";
                  }
               }

               var10000 = this;
            }

            label96: {
               if (!var1) {
                  if (!var10000.sP) {
                     break label96;
                  }

                  var10000 = this;
               }

               label97: {
                  List var9 = var10000.Jd;
                  if (!var1) {
                     if (!var10000.Jd.isEmpty()) {
                        return a(1955, -18500);
                     }

                     var10000 = this;
                     if (var1) {
                        break label97;
                     }

                     var9 = this.sX;
                  }

                  if (!var9.isEmpty()) {
                     return a(1955, -18500);
                  }

                  var10000 = this;
               }

               List var11 = var10000.JE;
               if (!var1) {
                  if (!var10000.JE.isEmpty()) {
                     return a(1955, -18500);
                  }

                  var11 = this.WM;
               }

               if (!var11.isEmpty()) {
                  return a(1955, -18500);
               }
            }

            Identifier var5;
            String var13;
            label52: {
               var5 = BuiltInRegistries.ITEM.getKey(var3);
               var12 = this.WW;
               Identifier var10001 = var5;
               if (!var1) {
                  if (var5.getNamespace().equals(a(1893, -28032))) {
                     var13 = var5.getPath();
                     break label52;
                  }

                  var10001 = var5;
               }

               var13 = var10001.toString();
            }

            var12.I(var13);
            this.rt.setValue(a(1973, -6893));
            this.x();
            gw.C(this.f(), a(1646, 6907), new Object[]{var5});
            return "Pillars, supports and walkways now use " + R(var3) + ".";
         }

         var7 = R(var3) + " " + var4 + ".";
      }

      return var7;
   }

   private static boolean O(com.larpclient.loader.features.q0.a.c var0, Item var1) {
      BlockState[] var3 = var0.Q;
      int var4 = var3.length;
      boolean var2 = bP;
      int var5 = 0;

      while (var5 < var4) {
         BlockState var6 = var3[var5];
         if (!var2) {
            if (var6 != null && com.larpclient.loader.features.q0.f.o(var6) == var1) {
               return true;
            }

            var5++;
         }

         if (var2) {
            break;
         }
      }

      return false;
   }

   private boolean L(com.larpclient.loader.features.q0.a.c var1, List<com.larpclient.loader.features.q0.z.u> var2) {
      boolean var3 = bP;
      a var10000 = this;
      if (!var3) {
         if (this.U != null) {
            return false;
         }

         var10000 = this;
      }

      Item var4 = var10000.Y$Item();
      if (!var3) {
         if (var4 != null) {
            BlockPos var5;
            label48: {
               var5 = this.J();
               var10000 = this;
               if (!var3) {
                  if (this.bA <= this.sD) {
                     break label48;
                  }

                  var10000 = this;
               }

               var10000.JR.clear();
            }

            HashSet var6 = new HashSet<>(this.rm);
            boolean var10 = var6.addAll(this.JR);
            if (!var3) {
               var2 = var2.stream().filter(var1x -> {
                  boolean var2x = bP;
                  boolean var10000x = this.ry.contains(var1x.id());
                  if (!var2x) {
                     var10000x = !var10000x;
                  }

                  return var10000x;
               }).toList();
               if (!var2.isEmpty()) {
                  com.larpclient.loader.features.q0.z.i var7 = com.larpclient.loader.features.q0.z.c(
                     new y(var0 -> -1, false),
                     var2,
                     this.N(var1, 2),
                     var5.getX(),
                     var5.getY(),
                     var5.getZ(),
                     this.k(),
                     ((Double)this.Jt.getValue()).intValue(),
                     var1::V,
                     (var2x, var3x, var4x, var5x) -> this.s(var1, var2x, var3x, var4x, var5x),
                     var6,
                     600
                  );
                  if (!var3) {
                     if (var7 != null) {
                        var10000 = this;
                        if (!var3) {
                           if (this.p(var4) < var7.height()) {
                              this.bO = var7.height();
                              return true;
                           }

                           this.JU = var7;
                           this.J0 = ((com.larpclient.loader.features.q0.a.b)null).H;
                           this.J9 = this.Jy = this.Jj.player.tickCount;
                           this.b4.X();
                           this.Je = List.of();
                           var10000 = this;
                        }

                        gw.a(var10000.f(), a(2002, 21232), new Object[]{var7.height(), var7.x(), var7.ground(), var7.z()});
                        return true;
                     }

                     gw.a(this.f(), a(1298, 24242), new Object[]{var2.size()});
                     this.t(var1, (com.larpclient.loader.features.q0.z.u)var2.getFirst());
                  }

                  return false;
               }

               var10 = false;
            }

            return var10;
         }

         this.o(this.S());
      }

      return false;
   }

   private void t(com.larpclient.loader.features.q0.a.c param1, com.larpclient.loader.features.q0.z.u param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/loader/features/q0/a.bP Z
      // 003: istore 3
      // 004: aload 0
      // 005: getfield com/larpclient/loader/features/q0/a.sH Ljava/util/Set;
      // 008: aload 2
      // 009: invokevirtual com/larpclient/loader/features/q0/z$u.id ()I
      // 00c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 00f: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 014: ifne 018
      // 017: return
      // 018: aload 1
      // 019: aload 2
      // 01a: invokevirtual com/larpclient/loader/features/q0/z$u.id ()I
      // 01d: invokevirtual com/larpclient/loader/features/q0/a$c.t (I)Lnet/minecraft/world/level/block/state/BlockState;
      // 020: astore 4
      // 022: aload 0
      // 023: aload 4
      // 025: invokestatic com/larpclient/loader/features/q0/f.o (Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/item/BlockItem;
      // 028: invokevirtual com/larpclient/loader/features/q0/a.v (Lnet/minecraft/world/item/Item;)Lnet/minecraft/world/item/ItemStack;
      // 02b: astore 5
      // 02d: aload 5
      // 02f: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 032: ifeq 036
      // 035: return
      // 036: new com/larpclient/loader/features/q0/y
      // 039: dup
      // 03a: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, com/larpclient/loader/features/q0/a.S (Lnet/minecraft/world/level/block/state/BlockState;)I, (Lnet/minecraft/world/level/block/state/BlockState;)I ]
      // 03f: bipush 0
      // 040: invokespecial com/larpclient/loader/features/q0/y.<init> (Ljava/util/function/ToIntFunction;Z)V
      // 043: astore 6
      // 045: new net/minecraft/core/BlockPos
      // 048: dup
      // 049: aload 2
      // 04a: invokevirtual com/larpclient/loader/features/q0/z$u.x ()I
      // 04d: aload 2
      // 04e: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 051: aload 2
      // 052: invokevirtual com/larpclient/loader/features/q0/z$u.z ()I
      // 055: invokespecial net/minecraft/core/BlockPos.<init> (III)V
      // 058: astore 7
      // 05a: aload 0
      // 05b: invokevirtual com/larpclient/loader/features/q0/a.k ()D
      // 05e: invokestatic java/lang/Math.floor (D)D
      // 061: d2i
      // 062: istore 8
      // 064: aload 0
      // 065: getfield com/larpclient/loader/features/q0/a.Jt Lcom/larpclient/module/z;
      // 068: invokevirtual com/larpclient/module/z.getValue ()Ljava/lang/Object;
      // 06b: checkcast java/lang/Double
      // 06e: invokevirtual java/lang/Double.intValue ()I
      // 071: istore 9
      // 073: new java/util/TreeMap
      // 076: dup
      // 077: invokespecial java/util/TreeMap.<init> ()V
      // 07a: astore 10
      // 07c: aconst_null
      // 07d: astore 11
      // 07f: iload 8
      // 081: ineg
      // 082: istore 12
      // 084: iload 12
      // 086: iload 8
      // 088: if_icmpgt 2ce
      // 08b: iload 8
      // 08d: ineg
      // 08e: istore 13
      // 090: iload 13
      // 092: iload 8
      // 094: if_icmpgt 2c7
      // 097: iload 3
      // 098: ifne 2ca
      // 09b: iload 12
      // 09d: iload 3
      // 09e: ifne 0c7
      // 0a1: ifne 0ad
      // 0a4: iload 13
      // 0a6: iload 3
      // 0a7: ifne 0c7
      // 0aa: ifeq 2c0
      // 0ad: iload 12
      // 0af: iload 12
      // 0b1: imul
      // 0b2: iload 3
      // 0b3: ifne 0d4
      // 0b6: iload 13
      // 0b8: iload 13
      // 0ba: imul
      // 0bb: iadd
      // 0bc: i2d
      // 0bd: aload 0
      // 0be: invokevirtual com/larpclient/loader/features/q0/a.k ()D
      // 0c1: aload 0
      // 0c2: invokevirtual com/larpclient/loader/features/q0/a.k ()D
      // 0c5: dmul
      // 0c6: dcmpl
      // 0c7: ifle 0cd
      // 0ca: goto 2c0
      // 0cd: aload 2
      // 0ce: invokevirtual com/larpclient/loader/features/q0/z$u.x ()I
      // 0d1: iload 12
      // 0d3: iadd
      // 0d4: istore 14
      // 0d6: aload 2
      // 0d7: invokevirtual com/larpclient/loader/features/q0/z$u.z ()I
      // 0da: iload 13
      // 0dc: iadd
      // 0dd: istore 15
      // 0df: ldc_w -2147483648
      // 0e2: istore 16
      // 0e4: aload 2
      // 0e5: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 0e8: istore 17
      // 0ea: iload 17
      // 0ec: aload 2
      // 0ed: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 0f0: iload 9
      // 0f2: isub
      // 0f3: bipush 3
      // 0f4: isub
      // 0f5: if_icmplt 157
      // 0f8: aload 6
      // 0fa: iload 14
      // 0fc: iload 3
      // 0fd: ifne 1a1
      // 100: iload 3
      // 101: ifne 112
      // 104: iload 17
      // 106: iload 15
      // 108: invokevirtual com/larpclient/loader/features/q0/y.loaded (III)Z
      // 10b: ifeq 150
      // 10e: aload 6
      // 110: iload 14
      // 112: iload 17
      // 114: bipush 1
      // 115: isub
      // 116: iload 3
      // 117: ifne 12c
      // 11a: iload 15
      // 11c: invokevirtual com/larpclient/loader/features/q0/y.floor (III)Z
      // 11f: ifeq 150
      // 122: aload 6
      // 124: iload 14
      // 126: iload 3
      // 127: ifne 138
      // 12a: iload 17
      // 12c: iload 15
      // 12e: invokevirtual com/larpclient/loader/features/q0/y.open (III)Z
      // 131: ifeq 150
      // 134: aload 6
      // 136: iload 14
      // 138: iload 17
      // 13a: bipush 1
      // 13b: iadd
      // 13c: iload 15
      // 13e: invokevirtual com/larpclient/loader/features/q0/y.open (III)Z
      // 141: iload 3
      // 142: ifne 14a
      // 145: ifeq 150
      // 148: iload 17
      // 14a: istore 16
      // 14c: iload 3
      // 14d: ifeq 157
      // 150: iinc 17 -1
      // 153: iload 3
      // 154: ifeq 0ea
      // 157: iload 16
      // 159: iload 3
      // 15a: ifne 180
      // 15d: ldc_w -2147483648
      // 160: if_icmpne 17f
      // 163: aload 10
      // 165: sipush 1752
      // 168: sipush -32264
      // 16b: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 16e: bipush 1
      // 16f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 172: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 177: invokevirtual java/util/TreeMap.merge (Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;
      // 17a: pop
      // 17b: iload 3
      // 17c: ifeq 2c0
      // 17f: bipush 1
      // 180: istore 17
      // 182: iload 17
      // 184: iload 9
      // 186: aload 2
      // 187: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 18a: iload 16
      // 18c: isub
      // 18d: bipush 1
      // 18e: iadd
      // 18f: invokestatic java/lang/Math.min (II)I
      // 192: if_icmpgt 2c0
      // 195: aload 6
      // 197: iload 3
      // 198: ifne 17a
      // 19b: iload 3
      // 19c: ifne 1d3
      // 19f: iload 14
      // 1a1: iload 16
      // 1a3: iload 15
      // 1a5: iload 17
      // 1a7: aload 1
      // 1a8: dup
      // 1a9: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1ac: pop
      // 1ad: invokedynamic p (Lcom/larpclient/loader/features/q0/a$c;)Lcom/larpclient/loader/features/q0/z$v; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (III)Z, com/larpclient/loader/features/q0/a$c.V (III)Z, (III)Z ]
      // 1b2: aload 2
      // 1b3: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 1b6: invokestatic com/larpclient/loader/features/q0/z.H (Lcom/larpclient/loader/features/q0/w$y;IIIILcom/larpclient/loader/features/q0/z$v;I)Z
      // 1b9: ifne 256
      // 1bc: aload 10
      // 1be: sipush 1766
      // 1c1: sipush 5722
      // 1c4: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 1c7: bipush 1
      // 1c8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cb: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 1d0: invokevirtual java/util/TreeMap.merge (Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;
      // 1d3: pop
      // 1d4: iload 3
      // 1d5: ifne 2c3
      // 1d8: aload 11
      // 1da: ifnonnull 2c0
      // 1dd: iload 16
      // 1df: istore 18
      // 1e1: iload 18
      // 1e3: iload 16
      // 1e5: iload 17
      // 1e7: iadd
      // 1e8: bipush 1
      // 1e9: iadd
      // 1ea: if_icmpgt 252
      // 1ed: aload 11
      // 1ef: iload 3
      // 1f0: ifne 291
      // 1f3: ifnonnull 252
      // 1f6: aload 6
      // 1f8: iload 14
      // 1fa: iload 18
      // 1fc: iload 15
      // 1fe: invokevirtual com/larpclient/loader/features/q0/y.open (III)Z
      // 201: iload 3
      // 202: ifne 21b
      // 205: ifeq 219
      // 208: aload 1
      // 209: iload 14
      // 20b: iload 18
      // 20d: iload 15
      // 20f: invokevirtual com/larpclient/loader/features/q0/a$c.V (III)Z
      // 212: iload 3
      // 213: ifne 21b
      // 216: ifeq 24b
      // 219: iload 14
      // 21b: iload 18
      // 21d: iload 15
      // 21f: aload 6
      // 221: iload 14
      // 223: iload 18
      // 225: iload 15
      // 227: invokevirtual com/larpclient/loader/features/q0/y.open (III)Z
      // 22a: ifeq 239
      // 22d: sipush 1881
      // 230: sipush 26179
      // 233: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 236: goto 242
      // 239: sipush 1598
      // 23c: sipush -27683
      // 23f: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 242: iload 16
      // 244: invokedynamic makeConcatWithConstants (IIILjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001 \u0001\u0001 from ground \u0001" ]
      // 249: astore 11
      // 24b: iinc 18 1
      // 24e: iload 3
      // 24f: ifeq 1e1
      // 252: iload 3
      // 253: ifeq 2c0
      // 256: aload 0
      // 257: getfield com/larpclient/loader/features/q0/a.bm Lcom/larpclient/s4;
      // 25a: aload 0
      // 25b: getfield com/larpclient/loader/features/q0/a.Jj Lnet/minecraft/client/Minecraft;
      // 25e: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 261: aload 5
      // 263: aload 7
      // 265: aload 4
      // 267: new net/minecraft/world/phys/Vec3
      // 26a: dup
      // 26b: iload 14
      // 26d: i2d
      // 26e: ldc2_w 0.5
      // 271: dadd
      // 272: iload 16
      // 274: iload 17
      // 276: iadd
      // 277: i2d
      // 278: ldc2_w 1.62
      // 27b: dadd
      // 27c: iload 15
      // 27e: i2d
      // 27f: ldc2_w 0.5
      // 282: dadd
      // 283: invokespecial net/minecraft/world/phys/Vec3.<init> (DDD)V
      // 286: aload 0
      // 287: invokevirtual com/larpclient/loader/features/q0/a.k ()D
      // 28a: ldc2_w 0.3
      // 28d: dsub
      // 28e: invokestatic com/larpclient/loader/features/q0/f.p (Lcom/larpclient/module/Module;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/phys/Vec3;D)Ljava/lang/String;
      // 291: astore 18
      // 293: aload 10
      // 295: aload 18
      // 297: iload 3
      // 298: ifne 2a7
      // 29b: ifnonnull 2aa
      // 29e: sipush 1558
      // 2a1: sipush 1896
      // 2a4: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 2a7: goto 2ac
      // 2aa: aload 18
      // 2ac: bipush 1
      // 2ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b0: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 2b5: invokevirtual java/util/TreeMap.merge (Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;
      // 2b8: pop
      // 2b9: iload 3
      // 2ba: iinc 17 1
      // 2bd: ifeq 182
      // 2c0: iinc 13 1
      // 2c3: iload 3
      // 2c4: ifeq 090
      // 2c7: iinc 12 1
      // 2ca: iload 3
      // 2cb: ifeq 084
      // 2ce: new java/lang/StringBuilder
      // 2d1: dup
      // 2d2: invokespecial java/lang/StringBuilder.<init> ()V
      // 2d5: astore 12
      // 2d7: aload 4
      // 2d9: iload 3
      // 2da: ifne 2e5
      // 2dd: invokestatic com/larpclient/loader/features/q0/f.H (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 2e0: ifeq 4c9
      // 2e3: aload 4
      // 2e5: getstatic net/minecraft/world/level/block/state/properties/BlockStateProperties.FACING Lnet/minecraft/world/level/block/state/properties/EnumProperty;
      // 2e8: invokevirtual net/minecraft/world/level/block/state/BlockState.getValue (Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/lang/Comparable;
      // 2eb: checkcast net/minecraft/core/Direction
      // 2ee: astore 13
      // 2f0: aload 12
      // 2f2: sipush 1632
      // 2f5: sipush 30101
      // 2f8: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 2fb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2fe: aload 0
      // 2ff: getfield com/larpclient/loader/features/q0/a.Jj Lnet/minecraft/client/Minecraft;
      // 302: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 305: aload 7
      // 307: invokevirtual net/minecraft/core/BlockPos.below ()Lnet/minecraft/core/BlockPos;
      // 30a: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 30d: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 310: invokevirtual net/minecraft/world/level/block/Block.getName ()Lnet/minecraft/network/chat/MutableComponent;
      // 313: invokevirtual net/minecraft/network/chat/MutableComponent.getString ()Ljava/lang/String;
      // 316: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 319: pop
      // 31a: bipush 1
      // 31b: istore 14
      // 31d: iload 14
      // 31f: bipush 4
      // 320: if_icmpgt 4c9
      // 323: aload 2
      // 324: invokevirtual com/larpclient/loader/features/q0/z$u.x ()I
      // 327: aload 13
      // 329: invokevirtual net/minecraft/core/Direction.getStepX ()I
      // 32c: iload 14
      // 32e: imul
      // 32f: iadd
      // 330: istore 15
      // 332: aload 2
      // 333: invokevirtual com/larpclient/loader/features/q0/z$u.z ()I
      // 336: aload 13
      // 338: invokevirtual net/minecraft/core/Direction.getStepZ ()I
      // 33b: iload 14
      // 33d: imul
      // 33e: iadd
      // 33f: istore 16
      // 341: aload 12
      // 343: sipush 1924
      // 346: sipush 15561
      // 349: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 34c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 34f: iload 14
      // 351: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 354: sipush 1662
      // 357: sipush -6808
      // 35a: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 35d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 360: iload 3
      // 361: ifne 4e5
      // 364: aload 0
      // 365: getfield com/larpclient/loader/features/q0/a.Jj Lnet/minecraft/client/Minecraft;
      // 368: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 36b: new net/minecraft/core/BlockPos
      // 36e: dup
      // 36f: iload 15
      // 371: aload 2
      // 372: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 375: iload 16
      // 377: invokespecial net/minecraft/core/BlockPos.<init> (III)V
      // 37a: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 37d: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 380: invokevirtual net/minecraft/world/level/block/Block.getName ()Lnet/minecraft/network/chat/MutableComponent;
      // 383: invokevirtual net/minecraft/network/chat/MutableComponent.getString ()Ljava/lang/String;
      // 386: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 389: pop
      // 38a: aload 2
      // 38b: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 38e: istore 17
      // 390: iload 17
      // 392: aload 2
      // 393: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 396: iload 9
      // 398: isub
      // 399: bipush 3
      // 39a: isub
      // 39b: if_icmplt 4c2
      // 39e: iload 3
      // 39f: ifne 4c5
      // 3a2: aload 6
      // 3a4: iload 3
      // 3a5: ifne 3b6
      // 3a8: iload 15
      // 3aa: iload 17
      // 3ac: iload 16
      // 3ae: invokevirtual com/larpclient/loader/features/q0/y.loaded (III)Z
      // 3b1: ifeq 4bb
      // 3b4: aload 6
      // 3b6: iload 3
      // 3b7: ifne 3ca
      // 3ba: iload 15
      // 3bc: iload 17
      // 3be: bipush 1
      // 3bf: isub
      // 3c0: iload 16
      // 3c2: invokevirtual com/larpclient/loader/features/q0/y.floor (III)Z
      // 3c5: ifeq 4bb
      // 3c8: aload 6
      // 3ca: iload 15
      // 3cc: iload 3
      // 3cd: ifne 3de
      // 3d0: iload 17
      // 3d2: iload 16
      // 3d4: invokevirtual com/larpclient/loader/features/q0/y.open (III)Z
      // 3d7: ifeq 4bb
      // 3da: aload 6
      // 3dc: iload 15
      // 3de: iload 17
      // 3e0: bipush 1
      // 3e1: iadd
      // 3e2: iload 16
      // 3e4: invokevirtual com/larpclient/loader/features/q0/y.open (III)Z
      // 3e7: iload 3
      // 3e8: ifne 3f2
      // 3eb: ifne 3f1
      // 3ee: goto 4bb
      // 3f1: bipush 0
      // 3f2: istore 18
      // 3f4: iload 18
      // 3f6: iload 9
      // 3f8: aload 2
      // 3f9: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 3fc: iload 17
      // 3fe: isub
      // 3ff: bipush 1
      // 400: iadd
      // 401: invokestatic java/lang/Math.min (II)I
      // 404: if_icmpgt 4b7
      // 407: aload 0
      // 408: getfield com/larpclient/loader/features/q0/a.bm Lcom/larpclient/s4;
      // 40b: aload 0
      // 40c: getfield com/larpclient/loader/features/q0/a.Jj Lnet/minecraft/client/Minecraft;
      // 40f: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 412: aload 5
      // 414: aload 7
      // 416: aload 4
      // 418: new net/minecraft/world/phys/Vec3
      // 41b: dup
      // 41c: iload 15
      // 41e: i2d
      // 41f: ldc2_w 0.5
      // 422: dadd
      // 423: iload 17
      // 425: iload 18
      // 427: iadd
      // 428: i2d
      // 429: ldc2_w 1.62
      // 42c: dadd
      // 42d: iload 16
      // 42f: i2d
      // 430: ldc2_w 0.5
      // 433: dadd
      // 434: invokespecial net/minecraft/world/phys/Vec3.<init> (DDD)V
      // 437: aload 0
      // 438: invokevirtual com/larpclient/loader/features/q0/a.k ()D
      // 43b: ldc2_w 0.3
      // 43e: dsub
      // 43f: invokestatic com/larpclient/loader/features/q0/f.p (Lcom/larpclient/module/Module;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/phys/Vec3;D)Ljava/lang/String;
      // 442: astore 19
      // 444: iload 3
      // 445: ifne 4c5
      // 448: aload 12
      // 44a: sipush 1866
      // 44d: sipush -5618
      // 450: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 453: iload 3
      // 454: ifne 472
      // 457: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 45a: iload 18
      // 45c: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 45f: bipush 61
      // 461: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 464: aload 19
      // 466: ifnonnull 475
      // 469: sipush 1305
      // 46c: sipush 26877
      // 46f: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 472: goto 477
      // 475: aload 19
      // 477: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 47a: aload 6
      // 47c: iload 15
      // 47e: iload 17
      // 480: iload 16
      // 482: bipush 1
      // 483: iload 18
      // 485: invokestatic java/lang/Math.max (II)I
      // 488: aload 1
      // 489: dup
      // 48a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 48d: pop
      // 48e: invokedynamic p (Lcom/larpclient/loader/features/q0/a$c;)Lcom/larpclient/loader/features/q0/z$v; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (III)Z, com/larpclient/loader/features/q0/a$c.V (III)Z, (III)Z ]
      // 493: aload 2
      // 494: invokevirtual com/larpclient/loader/features/q0/z$u.y ()I
      // 497: invokestatic com/larpclient/loader/features/q0/z.H (Lcom/larpclient/loader/features/q0/w$y;IIIILcom/larpclient/loader/features/q0/z$v;I)Z
      // 49a: ifeq 4a3
      // 49d: ldc_w ""
      // 4a0: goto 4ac
      // 4a3: sipush 1798
      // 4a6: sipush -24018
      // 4a9: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 4ac: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4af: pop
      // 4b0: iload 3
      // 4b1: iinc 18 1
      // 4b4: ifeq 3f4
      // 4b7: iload 3
      // 4b8: ifeq 4c2
      // 4bb: iinc 17 -1
      // 4be: iload 3
      // 4bf: ifeq 390
      // 4c2: iinc 14 1
      // 4c5: iload 3
      // 4c6: ifeq 31d
      // 4c9: aload 11
      // 4cb: iload 3
      // 4cc: ifne 4ea
      // 4cf: ifnull 4e6
      // 4d2: aload 12
      // 4d4: sipush 1874
      // 4d7: sipush -8639
      // 4da: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 4dd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4e0: aload 11
      // 4e2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4e5: pop
      // 4e6: aload 0
      // 4e7: invokevirtual com/larpclient/loader/features/q0/a.f ()Ljava/lang/String;
      // 4ea: sipush 1796
      // 4ed: sipush 8559
      // 4f0: invokestatic com/larpclient/loader/features/q0/a.a (II)Ljava/lang/String;
      // 4f3: bipush 4
      // 4f4: anewarray 4
      // 4f7: dup
      // 4f8: bipush 0
      // 4f9: aload 4
      // 4fb: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 4fe: invokevirtual net/minecraft/world/level/block/Block.getName ()Lnet/minecraft/network/chat/MutableComponent;
      // 501: invokevirtual net/minecraft/network/chat/MutableComponent.getString ()Ljava/lang/String;
      // 504: aastore
      // 505: dup
      // 506: bipush 1
      // 507: aload 7
      // 509: invokevirtual net/minecraft/core/BlockPos.toShortString ()Ljava/lang/String;
      // 50c: aastore
      // 50d: dup
      // 50e: bipush 2
      // 50f: aload 10
      // 511: aastore
      // 512: dup
      // 513: bipush 3
      // 514: aload 12
      // 516: aastore
      // 517: invokestatic com/larpclient/gw.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 51a: return
   }

   private boolean s(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.u var2, int var3, int var4, int var5) {
      boolean var6 = bP;
      a var10000 = this;
      if (!var6) {
         if (this.JA.contains(var2.id())) {
            boolean var7 = var1.f().containsColumn(var3, var5);
            if (var6) {
               return var6 ? var7 : var7;
            }

            if (var7) {
               return false;
            }
         }

         var10000 = this;
      }

      boolean var8 = var10000.t(var1, var2, var3, var4, var5);
      return var6 ? var8 : var8;
   }

   private boolean Q(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.a var2) {
      boolean var3 = bP;
      a var10000 = this;
      if (!var3) {
         if (this.U != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.bE != null) {
            return false;
         }

         var10000 = this;
      }

      Item var4 = var10000.Y$Item();
      if (var4 == null) {
         return false;
      }

      label35: {
         var10000 = this;
         if (!var3) {
            if (this.bA <= this.sD) {
               break label35;
            }

            var10000 = this;
         }

         var10000.JR.clear();
      }

      HashSet var5 = new HashSet<>(this.rm);
      var5.addAll(this.JR);
      com.larpclient.loader.features.q0.z.i var6 = com.larpclient.loader.features.q0.z.a(
         new y(var0 -> -1, false), var2.stands(), var2.walkingFor(), ((Double)this.Jt.getValue()).intValue(), var1::V, var5
      );
      if (var6 == null) {
         return false;
      }

      var10000 = this;
      if (!var3) {
         if (this.p(var4) < var6.height()) {
            this.bO = var6.height();
            return true;
         }

         this.JU = var6;
         this.J0 = ((com.larpclient.loader.features.q0.a.b)null).H;
         this.J9 = this.Jy = this.Jj.player.tickCount;
         this.b4.X();
         this.Je = List.of();
         this.bE = new f(List.of(), var6.x(), var6.topY(), var6.z(), List.copyOf(var2.walkingFor()), Set.of());
         this.s6.add(this.bE);
         var10000 = this;
      }

      gw.C(var10000.f(), a(2021, 15484), new Object[]{var6.height(), var6.x(), var6.ground(), var6.z()});
      return true;
   }

   private List<com.larpclient.loader.features.q0.z.u> N(com.larpclient.loader.features.q0.a.c var1, int var2) {
      java.util.Set<java.lang.Integer> var11 = null;
      a var12 = null;
      boolean var10000 = bP;
      ArrayList var4 = new ArrayList();
      MutableBlockPos var5 = new MutableBlockPos();
      int var6 = Math.min(this.re + var2, var1.d.length - 1);
      boolean var3 = var10000;
      int var7 = var1.d[this.re];

      while (var7 < var1.d[var6]) {
         int var8 = var1.m[var7];
         if (!var3) {
            label38:
            if (var1.t(var8) != null) {
               com.larpclient.loader.features.q0.a.c var9 = var1;
               if (!var3) {
                  if (var1.D[var1.f[var8]] != null) {
                     break label38;
                  }

                  var9 = var1;
               }

               label63: {
                  int var10001;
                  label64: {
                     var10000 = var9.N(var8);
                     if (!var3) {
                        if (var10000) {
                           break label38;
                        }

                        var11 = this.J6;
                        var10001 = var8;
                        if (var3) {
                           break label64;
                        }

                        var10000 = this.J6.contains(var8);
                     }

                     if (var10000) {
                        break label38;
                     }

                     var12 = this;
                     if (var3) {
                        break label63;
                     }

                     var11 = this.H;
                     var10001 = var8;
                  }

                  if (var11.contains(var10001)) {
                     break label38;
                  }

                  var12 = this;
               }

               if (var12.V(var1, var8, var5) == com.larpclient.loader.features.q0.f.b.H) {
                  var4.add(new com.larpclient.loader.features.q0.z.u(var5.getX(), var5.getY(), var5.getZ(), var8));
               }
            }

            var7++;
         }

         if (var3) {
            break;
         }
      }

      return var4;
   }

   private boolean N(com.larpclient.loader.features.q0.a.c var1, y var2, BlockPos var3, double var4) {
      int var10000 = (bP ? 1 : 0);
      ArrayList var7 = new ArrayList();
      boolean var6 = (var10000 != 0);
      int var8 = var1.S + this.re;
      Iterator var9 = this.N(var1, 65).iterator();

      while (true) {
         if (var9.hasNext()) {
            com.larpclient.loader.features.q0.z.u var10 = (com.larpclient.loader.features.q0.z.u)var9.next();
            var10000 = var10.y();
            if (var6) {
               break;
            }

            if (!var6 && var10000 > var8) {
               var7.add(var10);
            }

            if (!var6) {
               continue;
            }
         }

         var10000 = var8 + 1;
         break;
      }

      int var13 = var10000;

      com.larpclient.loader.features.q0.z.a var12;
      label40: {
         while (true) {
            if (var13 <= var8 + 64) {
               var10000 = var13;
               if (var6) {
                  break;
               }

               int var14 = var13;
               List var11 = this.N(var1, var7.stream().filter(var1x -> {
                  boolean var2x = bP;
                  int var10000x = var1x.y();
                  if (!var2x) {
                     var10000x = var10000x == var14 ? 1 : 0;
                  }

                  return (var10000x != 0);
               }).toList());
               if (!var11.isEmpty()) {
                  var12 = com.larpclient.loader.features.q0.z.n(
                     var2,
                     var11,
                     this.JA,
                     var3.getX(),
                     var3.getY(),
                     var3.getZ(),
                     var4,
                     var1.f(),
                     var2x -> this.e(var1, var2x),
                     (var2x, var3x, var4x, var5) -> this.z(var1, var2x) != null,
                     (var2x, var3x, var4x, var5) -> this.t(var1, var2x, var3x, var4x, var5),
                     120,
                     false,
                     this.rc.J(),
                     this.bF,
                     false
                  );
                  if (var6) {
                     break label40;
                  }

                  if (var12.place() != null) {
                     this.Wg.put(var12.place().id(), ((com.larpclient.loader.features.q0.a.u)null).d);
                     break label40;
                  }
               }

               var13++;
               if (!var6) {
                  continue;
               }
            }

            var10000 = 0;
            break;
         }

         return (var10000 != 0);
      }

      this.W(var1, var12.place());
      return true;
   }

   private boolean F(com.larpclient.loader.features.q0.a.c var1) {
      a var10 = null;
      boolean var10000 = bP;
      Item var3 = this.Y$Item();
      boolean var2 = var10000;
      Object var8 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var8 = this.WU.getValue();
      }

      int var9 = (Boolean)var8;
      if (var2) {
         return (var9 != 0);
      }

      if (var9 != 0) {
         Block var4 = j(var3);
         BlockPos var5 = this.J();
         ArrayList var6 = new ArrayList();
         BlockPos var7 = var5.below();

         label79: {
            while (true) {
               if (var6.size() < 16) {
                  var10 = this;
                  if (var2) {
                     break label79;
                  }

                  var9 = (this.Jj.level.getBlockState(var7).is(var4) ? 1 : 0);
                  if (var2) {
                     break;
                  }

                  if (var9 != 0) {
                     var9 = (var1.V(var7.getX(), var7.getY(), var7.getZ()) ? 1 : 0);
                     if (var2) {
                        break;
                     }

                     if (var9 == 0) {
                        var9 = this.X(var7);
                        if (var2) {
                           break;
                        }

                        if (var9 >= 2) {
                           var6.add(var7);
                           var7 = var7.below();
                           if (!var2) {
                              continue;
                           }
                        }
                     }
                  }
               }

               var9 = var6.size();
               break;
            }

            if (var2) {
               return (var9 != 0);
            }

            if (var9 < 3) {
               return false;
            }

            var10 = this;
         }

         if (!var2) {
            if (var10.q(var7)) {
               return false;
            }

            Collections.reverse(var6);
            this.Jd.clear();
            this.Jd.addAll(var6);
            this.JU = new com.larpclient.loader.features.q0.z.i(var5.getX(), var7.getY() + 1, var5.getZ(), var6.size(), List.of());
            this.J0 = ((com.larpclient.loader.features.q0.a.b)null).q;
            this.R = this.bA;
            this.A = this.bA;
            this.c(a(1848, 6890));
            var10 = this;
         }

         gw.C(var10.f(), a(1994, 29496), new Object[]{var6.size(), ((BlockPos)var6.getFirst()).toShortString()});
         return true;
      } else {
         return false;
      }
   }

   private int X(BlockPos var1) {
      int var3 = 0;
      boolean var2 = bP;
      Iterator var4 = Plane.HORIZONTAL.iterator();

      int var10000;
      while (true) {
         if (var4.hasNext()) {
            Direction var5 = (Direction)var4.next();
            var10000 = (this.q(var1.relative(var5)) ? 1 : 0);
            if (var2) {
               break;
            }

            if (var10000 != 0) {
               var3++;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private boolean x$Z() {
      boolean var10000 = bP;
      BlockPos var2 = this.J();
      boolean var1 = var10000;
      var10000 = com.larpclient.loader.features.q0.z.Q(
         new y(var0 -> -1, false),
         var2.getX(),
         var2.getY(),
         var2.getZ(),
         new com.larpclient.loader.features.q0.q.m(var2.getX() - 3, var2.getY() - 3, var2.getZ() - 3, var2.getX() + 3, var2.getY() + 3, var2.getZ() + 3)
      );
      if (!var1) {
         var10000 = !var10000;
      }

      return var10000;
   }

   private boolean u(com.larpclient.loader.features.q0.a.c var1, List<com.larpclient.loader.features.q0.z.u> var2) {
      int var10000 = (bP ? 1 : 0);
      Item var4 = this.Y$Item();
      boolean var3 = (var10000 != 0);
      if (var4 != null && this.JU != null) {
         var10000 = (var2.isEmpty() ? 1 : 0);
         if (!var3) {
            if (var10000 != 0) {
               return false;
            }

            var10000 = com.larpclient.loader.features.q0.z.D(
               new y(var0 -> -1, false),
               var2,
               this.JU,
               ((Double)this.Jt.getValue()).intValue(),
               this.p(var4),
               var1::V,
               (var2x, var3x, var4x, var5x) -> this.s(var1, var2x, var3x, var4x, var5x)
            );
         }

         int var5 = var10000;
         if (!var3) {
            if (var5 == 0) {
               return false;
            }

            gw.C(this.f(), a(1984, -26641), new Object[]{this.JU.x(), this.JU.z(), this.JU.height(), var5});
            this.JU = new com.larpclient.loader.features.q0.z.i(this.JU.x(), this.JU.ground(), this.JU.z(), var5, this.JU.unlocks());
            this.J0 = ((com.larpclient.loader.features.q0.a.b)null).M;
            this.Jy = this.Jj.player.tickCount;
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean c(com.larpclient.loader.features.q0.a.c var1, List<com.larpclient.loader.features.q0.z.u> var2) {
      HashSet var17 = null;
      boolean var3;
      a var16;
      label120: {
         boolean var10000 = bP;
         Item var4 = this.Y$Item();
         var3 = var10000;
         if (var4 != null) {
            int var15 = this.WM.size();
            if (var3) {
               return (var15 != 0);
            }

            if (var15 < 24) {
               var16 = this;
               if (var3) {
                  break label120;
               }

               if (this.p(var4) != 0) {
                  var16 = this;
                  break label120;
               }
            }
         }

         return false;
      }

      if (!var3) {
         if (var16.bA != this.sg) {
            this.sg = this.bA;
            this.sJ = 0;
         }

         var16 = this;
      }

      if (!var3) {
         if (var16.sJ >= 3) {
            return false;
         }

         this.sJ++;
         var16 = this;
      }

      BlockPos var5 = var16.J();
      ArrayList var6 = new ArrayList();

      for (com.larpclient.loader.features.q0.z.u var8 : this.N(var1, 2)) {
         if (!var3 && this.e(var1, var8)) {
            var6.add(var8);
         }

         if (var3) {
            break;
         }
      }

      HashSet var11 = new HashSet();
      Iterator var12 = this.WM.iterator();

      label83: {
         long var10001;
         while (true) {
            if (var12.hasNext()) {
               BlockPos var9 = (BlockPos)var12.next();
               var17 = var11;
               var10001 = com.larpclient.loader.features.q0.w.y(var9.getX(), 0, var9.getZ());
               if (var3) {
                  break;
               }

               var11.add(var10001);
               if (!var3) {
                  continue;
               }
            }

            if (this.JU == null) {
               break label83;
            }

            var17 = var11;
            var10001 = com.larpclient.loader.features.q0.w.y(this.JU.x(), 0, this.JU.z());
            break;
         }

         var17.add(var10001);
      }

      int[] var13 = com.larpclient.loader.features.q0.z.K(
         new y(var0 -> -1, false),
         var6,
         var5.getX(),
         var5.getY(),
         var5.getZ(),
         3,
         this.k(),
         var1::V,
         (var2x, var3x, var4x, var5x) -> this.s(var1, var2x, var3x, var4x, var5x),
         var11
      );
      if (var13 == null) {
         return false;
      }

      Iterator var14 = Plane.HORIZONTAL.iterator();

      while (true) {
         if (var14.hasNext()) {
            Direction var10 = (Direction)var14.next();
            if (var3) {
               break;
            }

            label65: {
               int var18 = var10.getStepX();
               int[] var19 = var13;
               if (!var3) {
                  if (var18 != var13[0]) {
                     break label65;
                  }

                  var18 = var10.getStepZ();
                  var19 = var13;
               }

               if (var18 == var19[1]) {
                  this.bV = var10;
               }
            }

            if (!var3) {
               continue;
            }
         }

         this.WN = var5.below().relative(this.bV);
         this.J0 = ((com.larpclient.loader.features.q0.a.b)null).l;
         this.Jb = this.Jj.player.tickCount;
         gw.C(this.f(), a(1628, -31201), new Object[]{this.bV.getName(), var6.size(), this.WM.size()});
         break;
      }

      return true;
   }

   private void B(String var1) {
      gw.C(this.f(), a(1753, -12283), new Object[]{var1});
      com.larpclient.rj.A(this.bm);
      this.WN = null;
      this.J0 = ((com.larpclient.loader.features.q0.a.b)null).q;
      this.X(var1);
   }

   private void i() {
      boolean var1 = bP;
      Item var2 = this.Y$Item();
      if (!var1) {
         label105:
         if (var2 != null) {
            a var10000 = this;
            if (!var1) {
               if (this.Jj.player.tickCount - this.Jb > 120) {
                  break label105;
               }

               var10000 = this;
            }

            if (!var1) {
               if (!com.larpclient.rj.K(var10000.WN)) {
                  this.WM.add(this.WN);
                  this.J0 = ((com.larpclient.loader.features.q0.a.b)null).Z;
                  this.Jb = this.Jj.player.tickCount;
                  return;
               }

               this.sW = true;
               var10000 = this;
            }

            if (!var1) {
               if (!var10000.Jj.player.onGround()) {
                  return;
               }

               var10000 = this;
            }

            int var3 = var10000.g(var2);
            int var24 = var3;
            if (!var1) {
               if (var3 == -2) {
                  this.B("no " + R(var2) + " left");
                  return;
               }

               var24 = var3;
            }

            label123: {
               label113: {
                  if (!var1) {
                     if (var24 < 0) {
                        break label123;
                     }

                     var10000 = this;
                     if (var1) {
                        break label113;
                     }

                     var24 = (this.U(var3) ? 1 : 0);
                  }

                  if (var24 == 0) {
                     break label123;
                  }

                  var10000 = this;
               }

               BlockPos var4 = var10000.WN.relative(this.bV.getOpposite());
               Vec3 var5 = Vec3.atCenterOf(var4);
               double var6 = this.bV.getStepX();
               double var8 = this.bV.getStepZ();
               double var10 = (this.Jj.player.getX() - var5.x) * var6 + (this.Jj.player.getZ() - var5.z) * var8;
               double var26 = var8;
               if (!var1) {
                  var26 = var8 != 0.0 ? var5.x - this.Jj.player.getX() : 0.0;
               }

               double var12 = var26;
               double var27 = var6;
               if (!var1) {
                  var27 = var6 != 0.0 ? var5.z - this.Jj.player.getZ() : 0.0;
               }

               double var14 = var27;
               this.bq = var10 < 0.66 ? new Vec3(var6 + var12, 0.0, var8 + var14) : new Vec3(var12, 0.0, var14);
               Vec3 var16 = this.Jj.player.getEyePosition();
               Vec3 var17 = var5.add(var6 * 0.5, 0.3, var8 * 0.5);
               float var18 = this.bV.getOpposite().toYRot();
               float var19 = (float)Math.toDegrees(Math.atan2(var16.y - var17.y, Math.max(var10 - 0.5, 0.08)));
               this.aimPlacement(var18, var19);
               var10000 = this;
               if (!var1) {
                  this.h(a(1896, -4704));
                  if (var10 < 0.54) {
                     return;
                  }

                  var10000 = this;
               }

               double var20 = var10000.k();
               BlockHitResult var22 = com.larpclient.rj.T(this.bm, var16, var4, Vec3.directionFromRotation(var19, var18), var20);
               BlockHitResult var29 = var22;
               if (!var1) {
                  if (var22 == null) {
                     return;
                  }

                  var29 = var22;
               }

               if (var29.getDirection() == this.bV) {
                  BlockPos var23 = this.WN;
                  com.larpclient.rj.X(this.bm, var23, var22, var2, var20, true, () -> {
                     boolean var2x = bP;
                     boolean var10000x = com.larpclient.rj.K(var23);
                     if (!var2x) {
                        if (!var10000x) {
                           return false;
                        }

                        var10000x = this.t$Z();
                     }

                     return var2x ? var10000x : !var10000x;
                  }, () -> {
                     boolean var5x = bP;
                     a var10000x = this;
                     if (!var5x) {
                        if (!com.larpclient.rj.D(this.bm, var4, var20)) {
                           return false;
                        }

                        var10000x = this;
                     }

                     Minecraft var6x = var10000x.Jj;
                     if (!var5x) {
                        if (!com.larpclient.loader.features.q0.f.n(var10000x.Jj.player, var22)) {
                           return false;
                        }

                        var6x = this.Jj;
                     }

                     boolean var7 = com.larpclient.loader.features.q0.f.J(var6x.player, var4);
                     return var5x ? var7 : var7;
                  }, var1x -> this.bM = this.Jj.player.tickCount);
                  return;
               }

               return;
            }

            this.h("Taking out " + R(var2) + " for the walkway");
            return;
         }

         this.B(a(1301, -7717));
      }
   }

   private void D() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.Jj.player.tickCount - this.Jb > 120) {
            this.B(a(1537, -24181));
            return;
         }

         this.sW = true;
         this.h(a(1844, -10301));
         var10000 = this;
      }

      Vec3 var2 = Vec3.atBottomCenterOf(var10000.WN.above()).subtract(this.Jj.player.position()).multiply(1.0, 0.0, 1.0);
      if (!var1) {
         if (var2.length() < 0.25) {
            this.WN = null;
            this.J0 = ((com.larpclient.loader.features.q0.a.b)null).q;
            this.R = this.bA;
            this.rc.V();
            return;
         }

         this.bq = var2;
      }
   }

   private void A() {
      java.lang.String var17 = null;
      double var13 = 0;
      BlockPos var10 = null;
      boolean var1 = bP;
      com.larpclient.loader.features.q0.a.c var2 = this.rC;
      if (!var1) {
         if (var2 != null) {
            a var10000 = this;
            if (!var1) {
               if (this.WM.isEmpty()) {
                  qt.P(this.bm);
                  this.J0 = ((com.larpclient.loader.features.q0.a.b)null).E;
                  this.Jy = this.Jj.player.tickCount;
                  return;
               }

               var10000 = this;
            }

            if (!var1) {
               if (var10000.Jj.player.tickCount - this.Jy > 80) {
                  String var10001;
                  Object[] var10002;
                  Object[] var10003;
                  byte var10004;
                  boolean var10005;
                  label97: {
                     label156: {
                        qt.P(this.bm);
                        gw.C(this.f(), a(1597, 3581), new Object[]{this.WM.size(), this.WM.getFirst().toShortString()});
                        var17 = this.f();
                        var10001 = a(1731, -28247);
                        var10002 = new Object[]{this.Jj.player.position(), this.WM.getLast().toShortString(), null, null, null, null, null};
                        var10003 = var10002;
                        var10004 = 2;
                        var10005 = this.Jj.player.onGround();
                        if (!var1) {
                           var10002[2] = Boolean.valueOf((boolean)var10005);
                           var10002[3] = this.Jj.player.getDeltaMovement().horizontalDistance();
                           var10003 = var10002;
                           var10004 = 4;
                           if (!h_.D()) {
                              break label156;
                           }

                           var10005 = h_.P(com.larpclient.h_.d.P);
                        }

                        if (var1) {
                           break label97;
                        }

                        if (!var10005) {
                           var10005 = (1 != 0);
                           break label97;
                        }
                     }

                     var10005 = (0 != 0);
                  }

                  var10003[var10004] = Boolean.valueOf((boolean)var10005);
                  var10005 = this.ri;
                  if (!var1) {
                     var10005 = (this.ri == this.Jj.player.tickCount ? (1 != 0) : 0 != 0);
                  }

                  var10002[5] = Boolean.valueOf((boolean)var10005);
                  var10002[6] = this.Jj.gui.screen() != null;
                  gw.C(var17, var10001, var10002);
                  this.z(this.WM);
                  this.z(this.Jd);
                  this.JU = null;
                  this.J0 = null;
                  return;
               }

               this.sW = true;
               var10000 = this;
            }

            Item var3 = var10000.Y$Item();
            Item var8 = var3;
            if (!var1) {
               var8 = var3 == null ? Items.DIRT : var3;
            }

            Block var4;
            BlockPos var5;
            label157: {
               var4 = j(var8);
               var5 = this.WM.getLast();
               Object var9 = this;
               if (!var1) {
                  if (this.WM.size() >= 2) {
                     var10 = this.WM.get(this.WM.size() - 2);
                     break label157;
                  }

                  var9 = this;
               }

               if (!var1) {
                  if (((a)var9).Jd.isEmpty()) {
                     var10 = null;
                     break label157;
                  }

                  var9 = this.Jd.getLast();
               }

               var10 = (BlockPos)var9;
            }

            BlockPos var6 = var10;
            BlockPos var11 = var6;
            if (!var1) {
               if (var6 == null) {
                  this.WM.clear();
                  return;
               }

               var11 = var6.above();
            }

            Vec3 var7 = Vec3.atBottomCenterOf(var11).subtract(this.Jj.player.position()).multiply(1.0, 0.0, 1.0);
            int var12 = (this.Jj.player.onGround() ? 1 : 0);
            if (!var1) {
               label130: {
                  if (var12 != 0) {
                     var13 = this.Jj.player.getY();
                     if (var1) {
                        break label130;
                     }

                     if (var13 < var6.getY() + 0.5) {
                        qt.P(this.bm);
                        gw.C(this.f(), a(1850, 10424), new Object[]{this.J().toShortString(), this.WM.size()});
                        this.z(this.WM);
                        this.z(this.Jd);
                        this.JU = null;
                        this.J0 = null;
                        return;
                     }
                  }

                  var13 = var7.length();
               }

               double var19;
               var12 = (var19 = var13 - 0.25) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
            }

            label167: {
               if (!var1) {
                  if (var12 > 0) {
                     qt.P(this.bm);
                     this.h(a(1917, -10776));
                     this.bq = var7;
                     return;
                  }

                  var10000 = this;
                  if (var1) {
                     break label167;
                  }

                  var12 = (this.Jj.level.getBlockState(var5).is(var4) ? 1 : 0);
               }

               label110:
               if (var12 != 0) {
                  label161: {
                     boolean var15 = var2.V(var5.getX(), var5.getY(), var5.getZ());
                     if (!var1) {
                        if (var15) {
                           break label110;
                        }

                        var10000 = this;
                        if (var1) {
                           break label161;
                        }

                        var15 = this.R(var5);
                     }

                     if (var15) {
                        return;
                     }

                     var10000 = this;
                  }

                  var10000.h("Cannot see the walkway block at " + var5.toShortString());
                  return;
               }

               this.WM.removeLast();
               var10000 = this;
            }

            var10000.Jy = this.Jj.player.tickCount;
            return;
         }

         this.WM.clear();
         this.J0 = ((com.larpclient.loader.features.q0.a.b)null).E;
      }
   }

   private boolean l(com.larpclient.loader.features.q0.a.c var1, List<com.larpclient.loader.features.q0.z.u> var2) {

      String var10 = null;
      boolean var3 = bP;
      Item var4 = this.Y$Item();
      if (!var3) {
         label127:
         if (var4 != null) {
            Object var10000 = this;
            if (!var3) {
               if (this.p(var4) >= this.bO) {
                  break label127;
               }

               var10000 = this;
            }

            label117:
            if (!var3) {
               if (((a)var10000).I$Z()) {
                  var10000 = this;
                  if (var3) {
                     break label117;
                  }

                  if (this.e(var4) > 0) {
                     var10000 = this;
                     if (var3) {
                        break label117;
                     }

                     if (this.C(Map.of(var4, Math.max(32, this.bO) - this.p(var4)))) {
                        return true;
                     }
                  }
               }

               var10000 = this.a.getValue();
            }

            label107: {
               label134: {
                  label135: {
                     label136: {
                        Boolean var6 = (Boolean)var10000;
                        if (!var3) {
                           label137: {
                              if (var6) {
                                 var6 = this;
                                 if (var3) {
                                    break label137;
                                 }

                                 if (this.U(var1, var2)) {
                                    return true;
                                 }
                              }

                              var10000 = this;
                              if (var3) {
                                 break label136;
                              }

                              var6 = (Boolean)this.Wv.getValue();
                           }

                           var6 = var6;
                        }

                        if (var6) {
                           var10000 = this;
                           if (var3) {
                              break label136;
                           }

                           if (!this.sO) {
                              var10000 = this;
                              if (var3) {
                                 break label136;
                              }

                              if (!this.ro.contains(var4)) {
                                 var10000 = this;
                                 if (var3) {
                                    break label136;
                                 }

                                 if (this.N(var1)) {
                                    return true;
                                 }
                              }
                           }
                        }

                        var10000 = this;
                        if (var3) {
                           break label135;
                        }

                        var10000 = this.Wv.getValue();
                     }

                     if (!(Boolean)var10000) {
                        break label134;
                     }

                     var10000 = this;
                  }

                  if (!var3) {
                     if (((a)var10000).sO) {
                        break label134;
                     }

                     var10000 = this;
                  }

                  if (!var3) {
                     if (((a)var10000).ro.contains(var4)) {
                        break label134;
                     }

                     var10000 = this;
                  }

                  if (!var3) {
                     if (((a)var10000).Q(var4) != 0) {
                        break label134;
                     }

                     var10000 = this.O.getValue();
                  }

                  var10 = "; your inventory is full, so make room" + ((Boolean)var10000 ? a(1712, 15721) : a(1749, 25528));
                  break label107;
               }

               var10 = "";
            }

            String var5 = var10;
            this.U("out of " + R(var4) + " for temporary blocks; carry at least " + this.bO + (this.Wv.getValue() ? "" : a(1581, -18946)) + var5 + this.D());
            return true;
         }

         this.bO = 0;
      }

      return false;
   }

   private boolean m(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.u var2) {
      boolean var10000 = bP;
      BlockState var4 = var1.t(var2.id());
      BlockPos var5 = new BlockPos(var2.x(), var2.y(), var2.z());
      boolean var3 = var10000;
      BlockState var6 = var4;
      if (!var3) {
         if (var4.getBlock() instanceof FenceGateBlock) {
            return true;
         }

         var6 = var4;
      }

      if (!var3) {
         if (var6.hasBlockEntity()) {
            return false;
         }

         var6 = var4;
      }

      if (!var3) {
         if (com.larpclient.loader.features.q0.f.K(var6)) {
            return false;
         }

         var6 = var4;
      }

      if (!var3) {
         if (com.larpclient.loader.features.q0.f.n(var6)) {
            return false;
         }

         var6 = var4;
      }

      if (!var3) {
         if (com.larpclient.loader.features.q0.f.B(var6)) {
            return false;
         }

         var6 = var4;
      }

      var10000 = var6.isCollisionShapeFullBlock(this.Jj.level, var5);
      return var3 ? var10000 : var10000;
   }

   private boolean I(com.larpclient.loader.features.q0.a.c var1, List<com.larpclient.loader.features.q0.z.u> var2) {
      boolean var10000 = bP;
      Item var4 = this.Y$Item();
      boolean var3 = var10000;
      if (var4 != null) {
         a var7 = this;
         if (!var3) {
            if (this.u(((com.larpclient.loader.features.q0.z.u)var2.getFirst()).y())) {
               return false;
            }

            var7 = this;
         }

         BlockPos var5 = var7.J();
         com.larpclient.loader.features.q0.z.q var6 = com.larpclient.loader.features.q0.z.P(
            new y(var0 -> -1, false),
            var2,
            var1::V,
            (var0, var1x, var2x) -> com.larpclient.loader.features.q0.f.j(new BlockPos(var0, var1x, var2x)),
            var2x -> this.m(var1, var2x),
            this.u,
            var5.getX(),
            var5.getY(),
            var5.getZ(),
            var2x -> this.i(var1, var2x)
         );
         if (var6 == null) {
            return false;
         }

         a var8 = this;
         if (!var3) {
            if (this.p(var4) < var6.height()) {
               this.bO = var6.height();
               return true;
            }

            this.m = var6;
            this.U = ((com.larpclient.loader.features.q0.a.j)null).S;
            this.S = this.z = this.Jj.player.tickCount;
            this.JE.clear();
            this.b4.X();
            this.Je = List.of();
            var8 = this;
         }

         gw.C(
            var8.f(),
            a(1758, 10380),
            new Object[]{var6.seed().y(), var6.height(), var6.height() == 1 ? a(1668, 11657) : a(1299, 14746), var6.x(), var6.ground(), var6.z()}
         );
         return true;
      } else {
         return false;
      }
   }

   private boolean g(List<com.larpclient.loader.features.q0.z.u> var1) {
      int var10000 = 0;
      boolean var2;
      a var6;
      int var9;
      label101: {
         int var3;
         label102: {
            label96: {
               var2 = bP;
               var3 = this.Jj.player.tickCount;
               if (!var2) {
                  if (this.bA == this.s0) {
                     var10000 = var3;
                     var9 = this.WO;
                     if (var2) {
                        break label102;
                     }

                     if (var3 - this.WO <= 5) {
                        break label96;
                     }
                  }

                  this.s0 = this.bA;
               }

               this.Wi = var3;
            }

            var6 = this;
            var9 = var3;
            if (var2) {
               break label101;
            }

            this.WO = var3;
            var10000 = var3 - this.Wi;
            var9 = 1200;
         }

         if (var10000 <= var9) {
            return false;
         }

         var6 = this;
         var9 = var3;
      }

      label104: {
         label81: {
            var6.Wi = var9;
            if (!var2) {
               gw.C(this.f(), a(1970, -29680), new Object[]{1200, this.J0});
               if (var1 != null) {
                  for (com.larpclient.loader.features.q0.z.u var5 : var1) {
                     var6 = this;
                     if (var2) {
                        break label81;
                     }

                     this.i(var5.id(), a(1311, -19993));
                     if (var2) {
                        break;
                     }
                  }
               }

               var6 = this;
               if (var2) {
                  break label104;
               }

               this.l();
               this.b4.X();
            }

            var6 = this;
         }

         if (var6.JU == null) {
            return true;
         }

         var6 = this;
      }

      if (!var2) {
         if (var6.J0 == null) {
            return true;
         }

         var6 = this;
      }

      if (!var2) {
         if (var6.J0 == ((com.larpclient.loader.features.q0.a.b)null).E) {
            return true;
         }

         var6 = this;
      }

      if (!var2) {
         if (var6.J0 == ((com.larpclient.loader.features.q0.a.b)null).Q) {
            return true;
         }

         var6 = this;
      }

      if (!var2) {
         if (var6.J0 == ((com.larpclient.loader.features.q0.a.b)null).H) {
            return true;
         }

         var6 = this;
      }

      var6.X(a(1965, 3349));
      return true;
   }

   private boolean w$Z(com.larpclient.loader.features.q0.a.c var1) {
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         label20:
         if (this.V(var1, this.Wq, new MutableBlockPos()) == com.larpclient.loader.features.q0.f.b.J) {
            int var3 = this.Jj.player.tickCount;
            if (!var2) {
               if (this.Jj.player.tickCount - this.bc > 400) {
                  break label20;
               }

               this.h(a(1805, 19627));
               var3 = (this.R(this.rJ) ? 1 : 0);
            }

            return (var3 != 0);
         }

         qt.P(this.bm);
         var10000 = this;
      }

      var10000.rJ = null;
      return false;
   }

   private boolean u(int var1) {

      boolean var2 = bP;
      int var10000 = this.bA;
      if (!var2) {
         if (this.bA > this.sG) {
            this.sm.clear();
         }

         var10000 = this.sm.getOrDefault(var1, 0);
      }

      if (!var2) {
         var10000 = var10000 >= 2 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private void Z(int var1) {

      a var3;
      label25: {
         boolean var2 = bP;
         int var10000 = this.bA;
         if (!var2) {
            if (this.bA > this.sG) {
               this.sm.clear();
            }

            var3 = this;
            if (var2) {
               break label25;
            }

            this.sG = this.bA;
            var10000 = this.sm.merge(var1, 1, Integer::sum);
         }

         if (var10000 != 2) {
            return;
         }

         var3 = this;
      }

      gw.C(var3.f(), a(1732, 5517), new Object[]{var1});
   }

   private boolean i(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.q var2) {
      boolean var10000 = bP;
      BlockPos var4 = this.J();
      com.larpclient.loader.features.q0.z.u var5 = var2.seed();
      boolean var3 = var10000;
      var10000 = this.a(var2, var4.getX(), var4.getY(), var4.getZ(), this.J0 == ((com.larpclient.loader.features.q0.a.b)null).q);
      if (!var3) {
         if (!var10000) {
            if (this.J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
               return false;
            }

            y var6 = new y(var0 -> -1, false);
            Set var7 = com.larpclient.loader.features.q0.z.b(
               var6, var5, this.k(), var1.f(), false, (var2x, var3x, var4x, var5x) -> this.a(var2, var3x, var4x, var5x, false), Set.of()
            );
            var10000 = var7.isEmpty();
            if (!var3) {
               if (!var10000) {
                  w.h var8 = new w.h(
                     Math.min(var1.z, var4.getX()) - 10,
                     Math.min(var1.S, var4.getY()) - 6,
                     Math.min(var1.T, var4.getZ()) - 10,
                     Math.max(var1.W, var4.getX()) + 10,
                     Math.max(var1.L, var4.getY()) + 6,
                     Math.max(var1.q, var4.getZ()) + 10
                  );
                  return com.larpclient.loader.features.q0.w.q(
                        var6,
                        var4.getX(),
                        var4.getY(),
                        var4.getZ(),
                        w.o.d(var7, var5.x(), var5.y() - 1, var5.z(), this.k()),
                        var8,
                        ((com.larpclient.loader.features.q0.w.j)null).walking(16000)
                     )
                     .found();
               }

               var10000 = false;
            }

            return var10000;
         }

         var10000 = true;
      }

      return var10000;
   }

   private boolean a(com.larpclient.loader.features.q0.z.q var1, int var2, int var3, int var4, boolean var5) {
      com.larpclient.loader.features.q0.z.q var22 = null;
      int var10000 = (bP ? 1 : 0);
      Item var7 = this.Y$Item();
      boolean var6 = (var10000 != 0);
      if (var7 != null) {
         var10000 = com.larpclient.loader.features.q0.z.e(var1, var2, var3, var4);
         if (var6) {
            return var10000;
         }

         if (var10000 != 0) {
            label108: {
               a var17 = this;
               if (!var6) {
                  if (this.rC == null) {
                     var18 = null;
                     break label108;
                  }

                  var17 = this;
               }

               var18 = var17.rC.t(var1.seed().id());
            }

            label137: {
               BlockState var8 = var18;
               BlockState var19 = var8;
               if (!var6) {
                  if (var8 == null) {
                     break label137;
                  }

                  var19 = var8;
               }

               if (!var6) {
                  if (!(var19.getBlock() instanceof FenceGateBlock)) {
                     break label137;
                  }

                  var19 = var8;
               }

               Direction var9 = (Direction)var19.getValue(BlockStateProperties.HORIZONTAL_FACING);
               var10000 = var1.x();
               if (var6) {
                  return (var10000 != 0);
               }

               if (var10000 - var1.seed().x() == var9.getStepX()) {
                  var10000 = var1.z();
                  if (var6) {
                     return (var10000 != 0);
                  }

                  if (var10000 - var1.seed().z() == var9.getStepZ()) {
                     break label137;
                  }
               }

               return false;
            }

            double var15 = this.k() - 0.3;
            var10000 = var2;
            if (!var6) {
               if (com.larpclient.loader.features.q0.z.i(var2, var3, var4, var1.seed()) > var15 * var15) {
                  return false;
               }

               var10000 = (var5 ? 1 : 0);
            }

            label79:
            if (!var6) {
               if (var10000 != 0) {
                  var10000 = var1.x();
                  if (var6) {
                     break label79;
                  }

                  if (Math.abs(var10000 - var2) + Math.abs(var1.z() - var4) == 1) {
                     return false;
                  }
               }

               var10000 = (var5 ? 1 : 0);
            }

            label122: {
               if (!var6) {
                  if (var10000 == 0) {
                     return this.N(var7, new BlockPos(var1.x(), var1.ground(), var1.z()), new Vec3(var2 + 0.5, var3 + 1.62, var4 + 0.5), var15, true) != null;
                  }

                  var22 = var1;
                  if (var6) {
                     break label122;
                  }

                  var10000 = (var1.ground() ? 1 : 0);
               }

               if (var10000 >= var3) {
                  return this.N(var7, new BlockPos(var1.x(), var1.ground(), var1.z()), new Vec3(var2 + 0.5, var3 + 1.62, var4 + 0.5), var15, true) != null;
               }

               var22 = var1;
            }

            double var11 = Math.hypot(var22.x() - var2, var1.z() - var4);
            double var13 = var3 + 1.62 - (double)(var1.ground() ? 1 : 0);
            double var24;
            var10000 = (var24 = var11 * 1.62 / var13 - 0.6) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
            if (var6) {
               return (var10000 != 0);
            }

            if (var10000 < 0) {
               return false;
            }

            return this.N(var7, new BlockPos(var1.x(), var1.ground(), var1.z()), new Vec3(var2 + 0.5, var3 + 1.62, var4 + 0.5), var15, true) != null;
         }
      }

      return false;
   }

   private boolean K(com.larpclient.loader.features.q0.a.c var1, List<com.larpclient.loader.features.q0.z.u> var2) {
      boolean var10000 = bP;
      Item var4 = this.Y$Item();
      boolean var3 = var10000;
      if (var4 != null) {
         a var8 = this;
         if (!var3) {
            if (this.u(((com.larpclient.loader.features.q0.z.u)var2.getFirst()).y())) {
               return false;
            }

            var8 = this;
         }

         BlockPos var5;
         label30: {
            var5 = var8.J();
            a var9 = this;
            if (!var3) {
               if (this.bA <= this.sD) {
                  break label30;
               }

               var9 = this;
            }

            var9.JR.clear();
         }

         HashSet var6 = new HashSet<>(this.rm);
         var6.addAll(this.JR);
         com.larpclient.loader.features.q0.z.i var7 = com.larpclient.loader.features.q0.z.C(
            new y(var0 -> -1, false),
            var2,
            var5.getX(),
            var5.getY(),
            var5.getZ(),
            this.k(),
            ((Double)this.Jt.getValue()).intValue(),
            var1::V,
            (var0, var1x, var2x) -> com.larpclient.loader.features.q0.f.j(new BlockPos(var0, var1x, var2x)),
            var2x -> this.m(var1, var2x),
            (var1x, var2x, var3x, var4x) -> this.a(var1x, var2x, var3x, var4x, true),
            this.u,
            var6,
            600
         );
         if (var7 == null) {
            return false;
         }

         a var10 = this;
         if (!var3) {
            if (this.p(var4) < var7.height() + 3) {
               this.bO = var7.height() + 3;
               return true;
            }

            this.JU = var7;
            this.bH = true;
            this.WT = ((com.larpclient.loader.features.q0.z.u)var2.getFirst()).y();
            this.J0 = ((com.larpclient.loader.features.q0.a.b)null).H;
            this.J9 = this.Jy = this.Jj.player.tickCount;
            this.b4.X();
            this.Je = List.of();
            var10 = this;
         }

         gw.C(
            var10.f(),
            a(1998, 27330),
            new Object[]{((com.larpclient.loader.features.q0.z.u)var2.getFirst()).y(), var7.height(), var7.x(), var7.ground(), var7.z()}
         );
         return true;
      } else {
         return false;
      }
   }

   private boolean p(com.larpclient.loader.features.q0.a.c var1) {
      boolean var2 = bP;
      int var10000 = this.U.ordinal();
      if (!var2) {
         switch (var10000) {
            case 0:
               this.E(var1);
               if (!var2) {
                  break;
               }
            case 1:
               this.M(var1);
               if (!var2) {
                  break;
               }
            case 3:
               this.z(var1);
               if (!var2) {
                  break;
               }
            case 2:
               com.larpclient.loader.features.q0.z.u var3;
               var3 = this.m.seed();
               int var4 = this.V(var1, var3.id(), new MutableBlockPos()) != com.larpclient.loader.features.q0.f.b.H ? 1 : 0;
               var10000 = var4;
               label52:
               if (!var2) {
                  if (var4 == 0) {
                     var10000 = (this.bQ.containsKey(var3.id()) ? 1 : 0);
                     if (var2) {
                        break label52;
                     }

                     if (var10000 == 0) {
                        var10000 = (this.J6.contains(var3.id()) ? 1 : 0);
                        if (var2) {
                           break label52;
                        }

                        if (var10000 == 0) {
                           var10000 = this.Jj.player.tickCount;
                           if (var2) {
                              break label52;
                           }

                           if (this.Jj.player.tickCount - this.S <= 400) {
                              return false;
                           }
                        }
                     }
                  }

                  var10000 = var4;
               }

               label39: {
                  if (!var2) {
                     if (var10000 != 0) {
                        break label39;
                     }

                     this.u.add(com.larpclient.loader.features.q0.w.y(var3.x(), var3.y(), var3.z()));
                  }

                  this.Z(var3.y());
               }

               this.U = ((com.larpclient.loader.features.q0.a.j)null).n;
               this.z = this.Jj.player.tickCount;
               this.z(var1);
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private void s(String var1) {
      boolean var10000 = bP;
      com.larpclient.loader.features.q0.z.u var3 = this.m.seed();
      boolean var2 = var10000;
      a var4 = this;
      if (!var2) {
         gw.C(this.f(), a(1302, 21926), new Object[]{this.m.x(), this.m.ground(), this.m.z(), var1});
         this.u.add(com.larpclient.loader.features.q0.w.y(var3.x(), var3.y(), var3.z()));
         this.Z(var3.y());
         this.b4.X();
         com.larpclient.rj.A(this.bm);
         if (this.JE.isEmpty()) {
            this.m = null;
            this.U = null;
            return;
         }

         this.U = ((com.larpclient.loader.features.q0.a.j)null).n;
         var4 = this;
      }

      var4.z = this.Jj.player.tickCount;
   }

   private BlockPos w$BlockPos() {
      return new BlockPos(this.m.x(), (this.m.ground() ? 1 : 0) + this.JE.size(), this.m.z());
   }

   private BlockHitResult N(Item var1, BlockPos var2, Vec3 var3, double var4, boolean var6) {
      ItemStack var7 = this.v(var1);
      return var7.isEmpty()
         ? null
         : com.larpclient.loader.features.q0.f.z(this.bm, this.Jj.player, var7, var2, j(var1).defaultBlockState(), var3, var4, true, var6);
   }

   private boolean v() {
      return this.Jj.player.getBoundingBox().intersects(new AABB(this.m.x(), this.m.ground(), this.m.z(), this.m.x() + 1, this.m.top() + 1, this.m.z() + 1));
   }

   private void E(com.larpclient.loader.features.q0.a.c var1) {
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (this.Jj.player.tickCount - this.S > 400) {
            this.s(a(1856, -29310));
            return;
         }

         var10000 = this;
      }

      Item var3 = var10000.Y$Item();
      if (!var2) {
         if (var3 != null) {
            BlockPos var4 = this.w$BlockPos();
            var10000 = this;
            if (!var2) {
               if (this.b4.V()) {
                  this.y();
                  return;
               }

               var10000 = this;
            }

            label61:
            if (!var2) {
               if (!var10000.v()) {
                  var10000 = this;
                  if (var2) {
                     break label61;
                  }

                  if (this.N(var3, var4, this.Jj.player.getEyePosition(), this.k(), false) != null) {
                     this.U = ((com.larpclient.loader.features.q0.a.j)null).i;
                     this.z = this.Jj.player.tickCount;
                     return;
                  }
               }

               var10000 = this;
            }

            if (!var2) {
               if (var10000.J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
                  this.s(a(1791, 30089));
                  return;
               }

               var10000 = this;
            }

            label71: {
               BlockPos var5 = var10000.J();
               com.larpclient.loader.features.q0.z.u var6 = this.m.seed();
               double var7 = this.k() - 0.3;
               Set var9 = com.larpclient.loader.features.q0.z.b(
                  new y(var0 -> -1, false),
                  new com.larpclient.loader.features.q0.z.u(var4.getX(), var4.getY(), var4.getZ(), -1),
                  this.k(),
                  var1.f(),
                  false,
                  (var6x, var7x, var8, var9x) -> {
                     boolean var10x = bP;
                     int var10000x = var7x;
                     if (!var10x) {
                        if (var7x == this.m.x()) {
                           if (var10x) {
                              return var9x <= 0 && this.N(var3, var4, new Vec3(var7x + 0.5, var8 + 1.62, var9x + 0.5), var7, true) != null;
                           }

                           if (var9x == this.m.z()) {
                              return false;
                           }
                        }

                        double var12x;
                        var10000x = (var12x = com.larpclient.loader.features.q0.z.i(var7x, var8, var9x, var6) - var7 * var7) == 0.0
                           ? 0
                           : (var12x < 0.0 ? -1 : 1);
                     }

                     return var10000x <= 0 && this.N(var3, var4, new Vec3(var7x + 0.5, var8 + 1.62, var9x + 0.5), var7, true) != null;
                  },
                  Set.of()
               );
               boolean var11 = var9.remove(com.larpclient.loader.features.q0.w.y(var5.getX(), var5.getY(), var5.getZ()));
               if (!var2) {
                  if (var9.isEmpty()) {
                     this.s(a(1841, 5880));
                     return;
                  }

                  var10000 = this;
                  if (var2) {
                     break label71;
                  }

                  var11 = this.l(var1, var9, var4);
               }

               if (!var11) {
                  this.s(a(1589, -8035));
                  return;
               }

               var10000 = this;
            }

            var10000.y();
            return;
         }

         this.s(a(1829, 27917));
      }
   }

   private boolean l(com.larpclient.loader.features.q0.a.c var1, Set<Long> var2, BlockPos var3) {
      BlockPos var5 = this.J();
      boolean var10000 = bP;
      w.h var6 = new w.h(
         Math.min(var1.z, var5.getX()) - 10,
         Math.min(var1.S, var5.getY()) - 6,
         Math.min(var1.T, var5.getZ()) - 10,
         Math.max(var1.W, var5.getX()) + 10,
         Math.max(var1.L, var5.getY()) + 6,
         Math.max(var1.q, var5.getZ()) + 10
      );
      boolean var4 = var10000;
      com.larpclient.loader.features.q0.w.v var7 = com.larpclient.loader.features.q0.w.q(
         new y(var0 -> -1, false),
         var5.getX(),
         var5.getY(),
         var5.getZ(),
         w.o.d(var2, var3.getX(), var3.getY() - 1, var3.getZ(), this.k()),
         var6,
         ((com.larpclient.loader.features.q0.w.j)null).walking(16000)
      );
      var10000 = var7.found();
      if (!var4) {
         label20:
         if (var10000) {
            Object var10 = var7;
            if (!var4) {
               if (var7.steps().isEmpty()) {
                  break label20;
               }

               this.b4.k(var7.steps());
               this.sz = var3;
               var10 = var7.steps().getLast();
            }

            com.larpclient.loader.features.q0.w.s var8 = (com.larpclient.loader.features.q0.w.s)var10;
            this.w = new BlockPos(var8.x(), var8.y(), var8.z());
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   private void M(com.larpclient.loader.features.q0.a.c var1) {
      net.minecraft.world.phys.BlockHitResult var16 = null;
      a var12 = null;
      a var14 = null;
      int var10000 = (bP ? 1 : 0);
      Item var3 = this.Y$Item();
      boolean var2 = (var10000 != 0);
      Item var11 = var3;
      if (!var2) {
         if (var3 == null) {
            this.s(a(1974, 28480));
            return;
         }

         var11 = var3;
      }

      Block var4 = j(var11);

      while (true) {
         if (!this.JE.isEmpty()) {
            var12 = this;
            if (var2 || var2) {
               break;
            }

            if (!this.Jj.level.getBlockState(this.JE.getLast()).is(var4)) {
               this.JE.removeLast();
               if (!var2) {
                  continue;
               }
            }
         }

         var12 = this;
         break;
      }

      if (!var2) {
         if (var12.JE.size() >= this.m.height()) {
            this.U = ((com.larpclient.loader.features.q0.a.j)null).N;
            this.S = this.Jj.player.tickCount;
            this.rc.V();
            return;
         }

         var12 = this;
      }

      if (!var2) {
         if (var12.Jj.player.tickCount - this.z > 40) {
            this.s(a(1733, -2359));
            return;
         }

         var12 = this;
      }

      int var5 = var12.g(var3);
      var10000 = var5;
      if (!var2) {
         if (var5 == -2) {
            this.s("no " + R(var3) + " left");
            return;
         }

         var10000 = var5;
      }

      label97: {
         label98: {
            if (!var2) {
               if (var10000 < 0) {
                  break label97;
               }

               var14 = this;
               if (var2) {
                  break label98;
               }

               var10000 = (this.U(var5) ? 1 : 0);
            }

            if (var10000 == 0) {
               break label97;
            }

            this.U$V();
            var14 = this;
         }

         BlockPos var6;
         label64: {
            var6 = var14.w$BlockPos();
            a var15 = this;
            if (!var2) {
               if (this.v()) {
                  var16 = null;
                  break label64;
               }

               var15 = this;
            }

            var16 = var15.N(var3, var6, this.Jj.player.getEyePosition(), this.k(), false);
         }

         BlockHitResult var7 = var16;
         BlockHitResult var17 = var7;
         if (!var2) {
            if (var7 == null) {
               this.U = ((com.larpclient.loader.features.q0.a.j)null).S;
               return;
            }

            var17 = var7;
         }

         BlockPos var8 = var17.getBlockPos();
         this.g(var8);
         double var9 = this.k();
         com.larpclient.rj.X(this.bm, var6, var7, var3, var9, true, () -> {
            boolean var2x = bP;
            boolean var10000x = com.larpclient.rj.K(var6);
            if (!var2x) {
               if (!var10000x) {
                  return false;
               }

               var10000x = this.t$Z();
            }

            return var2x ? var10000x : !var10000x;
         }, () -> {
            boolean var5x = bP;
            a var10000x = this;
            if (!var5x) {
               if (!com.larpclient.rj.D(this.bm, var8, var9)) {
                  return false;
               }

               var10000x = this;
            }

            label42: {
               LocalPlayer var6x = var10000x.Jj.player;
               if (!var5x) {
                  if (!com.larpclient.loader.features.q0.f.n(var10000x.Jj.player, var7)) {
                     return false;
                  }

                  var10000x = this;
                  if (var5x) {
                     break label42;
                  }

                  var6x = this.Jj.player;
               }

               if (!com.larpclient.loader.features.q0.f.J(var6x, var8)) {
                  return false;
               }

               var10000x = this;
            }

            boolean var8x = var10000x.F(var8);
            return var5x ? var8x : var8x;
         }, var2x -> {
            boolean var3x = bP;
            a var10000x = this;
            if (!var3x) {
               this.bM = this.Jj.player.tickCount;
               if (!var2x) {
                  return;
               }

               var10000x = this;
            }

            if (!var3x) {
               if (var10000x.JE.contains(var6)) {
                  return;
               }

               this.JE.add(var6);
               var10000x = this;
            }

            var10000x.z = this.Jj.player.tickCount;
         });
         this.h("Placing a temporary block at " + var6.toShortString());
         return;
      }

      this.h("Taking out " + R(var3) + " for a temporary block");
   }

   private void z(com.larpclient.loader.features.q0.a.c var1) {
      a var12 = null;
      a var9 = null;
      boolean var10000 = bP;
      Item var3 = this.Y$Item();
      boolean var2 = var10000;
      Item var8 = var3;
      if (!var2) {
         var8 = var3 == null ? Items.DIRT : var3;
      }

      Block var4 = j(var8);

      while (true) {
         if (!this.JE.isEmpty()) {
            var9 = this;
            if (var2 || var2) {
               break;
            }

            if (!this.Jj.level.getBlockState(this.JE.getLast()).is(var4)) {
               this.JE.removeLast();
               this.z = this.Jj.player.tickCount;
               if (!var2) {
                  continue;
               }
            }
         }

         var9 = this;
         break;
      }

      if (!var2) {
         if (((a)var9).JE.isEmpty()) {
            qt.P(this.bm);
            this.m = null;
            this.U = null;
            this.rc.V();
            this.h(a(1947, 30304));
            return;
         }

         var9 = this;
      }

      if (!var2) {
         if (((a)var9).b4.V()) {
            this.y();
            return;
         }

         var9 = this;
      }

      if (!var2) {
         if (((a)var9).Jj.player.tickCount - this.z > 200) {
            qt.P(this.bm);
            gw.C(this.f(), a(1870, 18799), new Object[]{this.JE.getFirst().toShortString()});
            this.z(this.JE);
            this.m = null;
            this.U = null;
            return;
         }

         this.U$V();
         var9 = this.JE.getLast();
      }

      BlockPos var5 = (BlockPos)var9;
      a var10 = this;
      if (!var2) {
         if (this.R(var5)) {
            return;
         }

         var10 = this;
      }

      if (!var2) {
         if (var10.J0 == ((com.larpclient.loader.features.q0.a.b)null).q) {
            return;
         }

         var10 = this;
      }

      label93: {
         BlockPos var6 = var10.J();
         Set var7 = com.larpclient.loader.features.q0.z.b(
            new y(var0 -> -1, false),
            new com.larpclient.loader.features.q0.z.u(var5.getX(), var5.getY(), var5.getZ(), -1),
            this.k(),
            var1.f(),
            false,
            (var1x, var2x, var3x, var4x) -> {
               boolean var5x = bP;
               int var10000x = var2x;
               if (!var5x) {
                  if (var2x == var5.getX()) {
                     if (var5x) {
                        return (boolean)var4x;
                     }

                     if (var4x == var5.getZ()) {
                        return false;
                     }
                  }

                  var10000x = 1;
               }

               return (var10000x != 0);
            },
            Set.of()
         );
         var10000 = var7.remove(com.larpclient.loader.features.q0.w.y(var6.getX(), var6.getY(), var6.getZ()));
         if (!var2) {
            if (var7.isEmpty()) {
               return;
            }

            var12 = this;
            if (var2) {
               break label93;
            }

            var10000 = this.l(var1, var7, var5);
         }

         if (!var10000) {
            return;
         }

         var12 = this;
      }

      var12.y();
   }

   private String c(com.larpclient.loader.features.q0.a.c var1, com.larpclient.loader.features.q0.z.u var2) {
      boolean var10000 = bP;
      BlockState var4 = var1.t(var2.id());
      boolean var3 = var10000;
      ItemStack var5 = this.v(com.larpclient.loader.features.q0.f.o(var4));
      if (var5.isEmpty()) {
         return a(1878, -17213);
      }

      BlockPos var6 = new BlockPos(var2.x(), var2.y(), var2.z());
      a var8 = this;
      if (!var3) {
         if (this.Jj.player.getBoundingBox().intersects(new AABB(var6))) {
            return a(1566, -17399);
         }

         var8 = this;
      }

      String var7 = com.larpclient.loader.features.q0.f.p(var8.bm, this.Jj.player, var5, var6, var4, this.Jj.player.getEyePosition(), this.k());
      String var9 = var7;
      if (!var3) {
         var9 = var7 == null ? a(1950, -4161) : var7;
      }

      return var9;
   }

   private String A$String() {
      String var8 = null;
      com.larpclient.loader.features.q0.a.c var2 = this.rC;
      boolean var1 = bP;
      if (var2 != null && this.JU != null) {
         StringBuilder var3 = new StringBuilder();
         MutableBlockPos var4 = new MutableBlockPos();

         for (com.larpclient.loader.features.q0.z.u var6 : this.JU.unlocks()) {
            a var10000 = this;
            if (!var1) {
               if (this.V(var2, var6.id(), var4) != com.larpclient.loader.features.q0.f.b.H) {
                  continue;
               }

               var10000 = this;
            }

            label54: {
               label65: {
                  if (!var1) {
                     if (var10000.bQ.containsKey(var6.id())) {
                        break label65;
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.J6.contains(var6.id())) {
                        break label65;
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.z(var2, var6) != null) {
                        var8 = a(1827, 25632);
                        break label54;
                     }

                     var10000 = this;
                  }

                  var8 = "no click from here: " + var10000.c(var2, var6);
                  break label54;
               }

               var8 = a(1921, -12629);
            }

            String var7 = var8;
            var3.append(var3.isEmpty() ? a(1303, 14354) : a(1931, -6983))
               .append(var2.t(var6.id()).getBlock().getName().getString())
               .append(a(2020, 9296))
               .append(var6.x())
               .append(' ')
               .append(var6.y())
               .append(' ')
               .append(var6.z())
               .append(a(1578, 744))
               .append(var7)
               .append(')');
            if (var1) {
               break;
            }
         }

         return var3.toString();
      } else {
         return "";
      }
   }

   private void z(List<BlockPos> var1) {
      boolean var10000 = bP;
      Item var3 = this.Y$Item();
      boolean var2 = var10000;
      Item var7 = var3;
      if (!var2) {
         var7 = var3 == null ? Items.DIRT : var3;
      }

      Block var4 = j(var7);
      Iterator var5 = var1.iterator();

      while (true) {
         if (var5.hasNext()) {
            BlockPos var6 = (BlockPos)var5.next();
            if (var2) {
               break;
            }

            label59: {
               a var8 = this;
               if (!var2) {
                  if (!this.Jj.level.getBlockState(var6).is(var4)) {
                     break label59;
                  }

                  var8 = this;
               }

               label47:
               if (!var2) {
                  if (var8.rC != null) {
                     var8 = this;
                     if (var2) {
                        break label47;
                     }

                     if (this.rC.V(var6.getX(), var6.getY(), var6.getZ())) {
                        break label59;
                     }
                  }

                  var8 = this;
               }

               List var9 = var8.sX;
               BlockPos var10001 = var6;
               if (!var2) {
                  if (var8.sX.contains(var6)) {
                     break label59;
                  }

                  var9 = this.sX;
                  var10001 = var6;
               }

               var9.add(var10001);
            }

            if (!var2) {
               continue;
            }
         }

         var1.clear();
         break;
      }
   }

   private void x(com.larpclient.loader.features.q0.a.c var1) {
      boolean var14 = false;
      a var10 = null;
      a var11 = null;
      a var13 = null;
      a var15 = null;
      int var10000 = (bP ? 1 : 0);
      Item var3 = this.Y$Item();
      boolean var2 = (var10000 != 0);
      Item var8 = var3;
      if (!var2) {
         var8 = var3 == null ? Items.DIRT : var3;
      }

      label116: {
         Block var4 = j(var8);
         var10000 = this.sX.removeIf(var2x -> {
            boolean var3x = bP;
            boolean var10000x = this.Jj.level.getBlockState(var2x).is(var4);
            if (!var3x) {
               var10000x = !var10000x;
            }

            return var10000x;
         });
         if (!var2) {
            if (this.sX.isEmpty()) {
               qt.P(this.bm);
               this.p = null;
               return;
            }

            var10 = this;
            if (var2) {
               break label116;
            }

            var10000 = (this.b4.V() ? 1 : 0);
         }

         if (var10000 != 0) {
            this.y();
            return;
         }

         var10 = this;
      }

      label105: {
         label104: {
            if (!var2) {
               if (var10.p != null) {
                  var11 = this;
                  if (var2) {
                     break label105;
                  }

                  if (this.sX.contains(this.p)) {
                     break label104;
                  }
               }

               this.p = this.sX.stream().max(Comparator.comparingInt(Vec3i::getY)).orElseThrow();
               var10 = this;
            }

            var10.rv = this.Jj.player.tickCount;
         }

         var11 = this;
      }

      label118: {
         var10000 = var11.Jj.player.tickCount;
         if (!var2) {
            if (var11.Jj.player.tickCount - this.rv > 160) {
               qt.P(this.bm);
               this.c("could not reach the temporary block at " + this.p.toShortString() + "; break it by hand.");
               gw.C(this.f(), a(1907, 19552), new Object[]{this.p.toShortString()});
               qt.y(this.f(), this.p);
               this.sX.remove(this.p);
               this.p = null;
               return;
            }

            var13 = this;
            if (var2) {
               break label118;
            }

            this.h(a(1584, 28071));
            var10000 = (this.R(this.p) ? 1 : 0);
         }

         if (var10000 != 0) {
            return;
         }

         var13 = this;
      }

      BlockPos var6;
      Set var7;
      label87: {
         label120: {
            BlockPos var5 = var13.J();
            var6 = this.p;
            var7 = com.larpclient.loader.features.q0.z.b(
               new y(var0 -> -1, false),
               new com.larpclient.loader.features.q0.z.u(var6.getX(), var6.getY(), var6.getZ(), -1),
               this.k(),
               var1.f(),
               false,
               (var2x, var3x, var4x, var5x) -> {
                  boolean var6x = bP;
                  int var10000x = var3x;
                  if (!var6x) {
                     if (var3x == var6.getX()) {
                        if (var6x) {
                           return (boolean)(var6x ? var5x : var5x != 0);
                        }

                        if (var5x == var6.getZ()) {
                           return false;
                        }
                     }

                     var10000x = this.Q(var3x, var4x, var5x, var6);
                  }

                  return (boolean)(var6x ? (var10000x != 0) : var10000x != 0);
               },
               Set.of()
            );
            var14 = var7.remove(com.larpclient.loader.features.q0.w.y(var5.getX(), var5.getY(), var5.getZ()));
            if (!var2) {
               if (!var7.isEmpty()) {
                  var14 = this.l(var1, var7, var6);
                  if (var2) {
                     break label87;
                  }

                  if (var14) {
                     break label120;
                  }
               }

               var14 = this.X(var1, var6);
            }

            if (var2) {
               break label87;
            }

            if (var14) {
               return;
            }
         }

         var14 = var7.isEmpty();
      }

      label74: {
         label121: {
            if (!var2) {
               if (var14) {
                  break label74;
               }

               var15 = this;
               if (var2) {
                  break label121;
               }

               var14 = this.b4.q().isEmpty();
            }

            if (var14) {
               var15 = this;
               if (var2) {
                  break label121;
               }

               if (!this.l(var1, var7, var6)) {
                  break label74;
               }
            }

            var15 = this;
         }

         var15.y();
         return;
      }

      this.rv = this.Jj.player.tickCount - 160 - 1;
   }

   private boolean X(com.larpclient.loader.features.q0.a.c var1, BlockPos var2) {
      boolean var3;
      Item var4;
      a var10;
      label63: {
         boolean var10000 = bP;
         var4 = this.Y$Item();
         var3 = var10000;
         Object var8 = var4;
         if (!var3) {
            if (var4 == null) {
               return false;
            }

            var8 = this.WU.getValue();
         }

         int var9 = (Boolean)var8;
         if (var3) {
            return (var9 != 0);
         }

         if (var9 != 0) {
            var9 = this.p(var4);
            if (var3) {
               return (var9 != 0);
            }

            if (var9 != 0) {
               var10 = this;
               if (var3) {
                  break label63;
               }

               if (!this.bb.contains(var2)) {
                  this.bb.add(var2);
                  var10 = this;
                  break label63;
               }
            }
         }

         return false;
      }

      BlockPos var5 = var10.J();
      com.larpclient.loader.features.q0.z.u var6 = new com.larpclient.loader.features.q0.z.u(var2.getX(), var2.getY(), var2.getZ(), -1);
      com.larpclient.loader.features.q0.z.i var7 = com.larpclient.loader.features.q0.z.a(
         new y(var0 -> -1, false),
         List.of(var6),
         var5.getX(),
         var5.getY(),
         var5.getZ(),
         this.k(),
         ((Double)this.Jt.getValue()).intValue(),
         var1::V,
         (var2x, var3x, var4x, var5x) -> {
            boolean var6x = bP;
            int var10000x = var3x;
            if (!var6x) {
               if (var3x == var2.getX()) {
                  if (var6x) {
                     return (boolean)(var6x ? var5x : var5x != 0);
                  }

                  if (var5x == var2.getZ()) {
                     return false;
                  }
               }

               var10000x = this.Q(var3x, var4x, var5x, var2);
            }

            return (boolean)(var6x ? (var10000x != 0) : var10000x != 0);
         },
         this.rm,
         600
      );
      if (var7 != null) {
         var10 = this;
         if (!var3) {
            if (this.p(var4) < var7.height()) {
               return false;
            }

            this.b4.X();
            this.JU = new com.larpclient.loader.features.q0.z.i(var7.x(), var7.ground(), var7.z(), var7.height(), List.of());
            this.J0 = ((com.larpclient.loader.features.q0.a.b)null).H;
            this.J9 = this.Jy = this.Jj.player.tickCount;
            this.su = true;
            var10 = this;
         }

         gw.C(var10.f(), a(1634, -31058), new Object[]{var7.height(), var7.x(), var7.ground(), var7.z(), var2.toShortString()});
         return true;
      } else {
         return false;
      }
   }

   private void M$V() {
      int var10000 = (bP ? 1 : 0);
      Item var2 = this.Y$Item();
      boolean var1 = (var10000 != 0);
      Item var8 = var2;
      if (!var1) {
         var8 = var2 == null ? Items.DIRT : var2;
      }

      Block var3 = j(var8);
      this.sX.removeIf(var2x -> {
         boolean var3x = bP;
         boolean var10000x = this.Jj.level.getBlockState(var2x).is(var3);
         if (!var3x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      BlockPos var4 = this.J();
      ArrayList var5 = new ArrayList<>(this.sX);
      var5.sort(Comparator.<BlockPos>comparingInt(var0 -> var0.getY()).reversed());
      Iterator var6 = var5.iterator();

      while (true) {
         if (var6.hasNext()) {
            BlockPos var7 = (BlockPos)var6.next();
            if (var1) {
               break;
            }

            var10000 = var7.getX();
            label62:
            if (!var1) {
               if (var10000 == var4.getX()) {
                  var10000 = var7.getZ();
                  if (var1) {
                     break label62;
                  }

                  if (var10000 == var4.getZ()) {
                     continue;
                  }
               }

               var10000 = (this.Q(var4.getX(), var4.getY(), var4.getZ(), var7) ? 1 : 0);
            }

            if (!var1) {
               if (var10000 == 0) {
                  continue;
               }

               var10000 = (var7.equals(this.p) ? 1 : 0);
            }

            label74: {
               if (!var1) {
                  if (var10000 == 0) {
                     this.p = var7;
                     this.rv = this.Jj.player.tickCount;
                  }

                  var10000 = this.Jj.player.tickCount;
                  if (var1) {
                     break label74;
                  }

                  var10000 = this.Jj.player.tickCount - this.rv;
               }

               if (var10000 > 160) {
                  qt.P(this.bm);
                  gw.C(this.f(), a(1867, -10251), new Object[]{var7.toShortString()});
                  qt.y(this.f(), var7);
                  this.c("could not break the temporary block at " + var7.toShortString() + "; break it by hand.");
                  this.sX.remove(var7);
                  this.p = null;
                  return;
               }

               this.h(a(1961, -3935));
               var10000 = (this.R(var7) ? 1 : 0);
            }

            if (var10000 != 0) {
               return;
            }

            if (!var1) {
               continue;
            }
         }

         this.su = false;
         this.X(a(1794, 4141));
         break;
      }
   }

   private boolean Q(int var1, int var2, int var3, BlockPos var4) {
      Vec3 var6 = new Vec3(var1 + 0.5, var2 + 1.62, var3 + 0.5);
      int var10000 = (bP ? 1 : 0);
      double var7 = this.k() - 0.3;
      Direction[] var9 = Direction.values();
      int var10 = var9.length;
      int var11 = 0;
      boolean var5 = (var10000 != 0);

      while (true) {
         if (var11 < var10) {
            Direction var12 = var9[var11];
            Vec3 var13 = Vec3.atCenterOf(var4).add(var12.getStepX() * 0.5, var12.getStepY() * 0.5, var12.getStepZ() * 0.5);
            Vec3 var14 = new Vec3(var12.getStepX(), var12.getStepY(), var12.getStepZ());
            if (!var5) {
               double var16;
               var10000 = (var16 = var6.subtract(var13).dot(var14) - 0.02) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
               if (var5) {
                  break;
               }

               if (var10000 > 0 && !(var6.distanceToSqr(var13) > var7 * var7) && com.larpclient.rj.T(this.bm, var6, var4, var13.subtract(var6), var7) != null) {
                  return true;
               }

               var11++;
            }

            if (!var5) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return (var10000 != 0);
   }

   private boolean R(BlockPos var1) {
      return qt.D(this.bm, var1, this.k(), true, 12.0F, qt::e, () -> {
         boolean var1x = bP;
         boolean var10000 = this.t$Z();
         if (!var1x) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   private void v(String var1) {
      boolean var2;
      a var3;
      boolean var10000 = bP;
      gw.a(this.f(), a(1286, -19816), new Object[]{this.JU.x(), this.JU.z(), var1});
      var2 = var10000;
      var3 = this;
      label42:
      if (!var2) {
         this.su = false;
         if (this.bE != null) {
            var3 = this;
            if (var2) {
               break label42;
            }

            if (this.WV.isEmpty()) {
               var3 = this;
               if (!var2) {
                  if (this.bE.cells().isEmpty()) {
                     this.s6.remove(this.bE);
                  }

                  var3 = this;
               }

               var3.bE = null;
            }
         }

         this.rm.add(com.larpclient.loader.features.q0.w.y(this.JU.x(), 0, this.JU.z()));
         this.b4.X();
         if (var2) {
            return;
         }

         com.larpclient.rj.A(this.bm);
         var3 = this;
      }

      if (var3.Jd.isEmpty()) {
         var3 = this;
         if (!var2) {
            if (this.bH) {
               this.Z(this.WT);
               this.bH = false;
            }

            this.JU = null;
            var3 = this;
         }

         var3.J0 = null;
      } else {
         this.X(var1);
      }
   }

   private void r$V(com.larpclient.loader.features.q0.a.c var1) {
      a var8 = null;
      BlockPos var3 = this.J();
      int var10000 = (bP ? 1 : 0);
      BlockPos var4 = new BlockPos(this.JU.x(), this.JU.ground(), this.JU.z());
      boolean var2 = (var10000 != 0);
      var10000 = this.Jj.player.tickCount;
      if (!var2) {
         if (this.Jj.player.tickCount - this.J9 > 600) {
            this.v(a(2028, 28425));
            return;
         }

         var10000 = (var3.equals(var4) ? 1 : 0);
      }

      label61: {
         if (!var2) {
            label49: {
               if (var10000 != 0) {
                  var8 = this;
                  if (var2) {
                     break label49;
                  }

                  if (!this.b4.V()) {
                     this.J0 = ((com.larpclient.loader.features.q0.a.b)null).M;
                     this.Jy = this.Jj.player.tickCount;
                     this.V++;
                     this.A = this.bA;
                     gw.C(this.f(), a(1611, 24548), new Object[]{this.JU.height(), this.JU.x(), this.JU.ground(), this.JU.z(), this.JU.unlocks().size()});
                     this.h("Building a pillar of " + this.JU.height());
                     return;
                  }
               }

               var8 = this;
            }

            if (var2) {
               break label61;
            }

            var10000 = (((var8.b4.V() ? 1 : 0) != 0) ? 1 : 0);
         }

         if (var10000 == 0) {
            w.h var5 = new w.h(
               Math.min(var1.z, var3.getX()) - 10,
               Math.min(var1.S, var3.getY()) - 6,
               Math.min(var1.T, var3.getZ()) - 10,
               Math.max(var1.W, var3.getX()) + 10,
               Math.max(var1.L, var3.getY()) + 6,
               Math.max(var1.q, var3.getZ()) + 10
            );
            com.larpclient.loader.features.q0.w.v var6 = com.larpclient.loader.features.q0.w.q(
               new y(var0 -> -1, false),
               var3.getX(),
               var3.getY(),
               var3.getZ(),
               w.o.d(Set.of(com.larpclient.loader.features.q0.w.y(var4.getX(), var4.getY(), var4.getZ())), var4.getX(), var4.getY(), var4.getZ(), 0.0),
               var5,
               ((com.larpclient.loader.features.q0.w.j)null).walking(16000)
            );
            if (var2) {
               return;
            }

            if (!var6.found() || var6.steps().isEmpty()) {
               this.v(a(1693, -2727));
               return;
            }

            this.b4.k(var6.steps());
            this.sz = var4;
            this.w = var4;
         }

         var8 = this;
      }

      var8.y();
   }

   private void U(com.larpclient.loader.features.q0.a.c var1) {
      a var14 = null;
      a var16 = null;
      a var18 = null;
      int var10000 = (bP ? 1 : 0);
      Item var3 = this.Y$Item();
      boolean var2 = (var10000 != 0);
      int var4 = this.Z$I();
      if (!var2) {
         if (var3 != null) {
            label111: {
               var10000 = var4;
               a var10001 = this;
               if (!var2) {
                  if (var4 >= this.JU.height()) {
                     a var20 = this;
                     if (!var2) {
                        if (!this.Jj.player.onGround()) {
                           this.h(a(1600, -5037));
                           return;
                        }

                        this.J0 = ((com.larpclient.loader.features.q0.a.b)null).q;
                        this.R = this.bA;
                        this.rc.V();
                        var20 = this;
                     }

                     gw.a(var20.f(), a(1980, 5137), new Object[]{var4, this.JU.x(), this.JU.z()});
                     return;
                  }

                  var14 = this;
                  if (var2) {
                     break label111;
                  }

                  var10000 = this.Jj.player.tickCount;
                  var10001 = this;
               }

               if (var10000 - var10001.Jy <= 80) {
                  BlockPos var5 = new BlockPos(this.JU.x(), (this.JU.ground() ? 1 : 0) + var4, this.JU.z());
                  BlockPos var6 = var5.below();
                  int var7 = this.g(var3);
                  var10000 = var7;
                  if (!var2) {
                     if (var7 == -2) {
                        this.v("no " + R(var3) + " left");
                        return;
                     }

                     var10000 = var7;
                  }

                  label114: {
                     label115: {
                        if (!var2) {
                           if (var10000 < 0) {
                              break label114;
                           }

                           var16 = this;
                           if (var2) {
                              break label115;
                           }

                           var10000 = (this.U(var7) ? 1 : 0);
                        }

                        if (var10000 == 0) {
                           break label114;
                        }

                        var16 = this;
                     }

                     int var21 = var4;
                     if (!var2) {
                        var21 = var4 > 0 ? 1 : 0;
                     }

                     var16.sW = (var21 != 0);
                     Vec3 var8 = new Vec3(var5.getX() + 0.5, var5.getY(), var5.getZ() + 0.5);
                     float[] var9 = h_.J(this.Jj.player.getEyePosition(), var8);
                     this.aimPlacement(var9[0], var9[1]);
                     double var10 = this.k();
                     a var17 = this;
                     if (!var2) {
                        if (this.Jj.player.onGround()) {
                           var18 = this;
                           label77:
                           if (!var2) {
                              label75:
                              if (com.larpclient.rj.D(this.bm, var6, var10)) {
                                 label73: {
                                    var10000 = var4;
                                    if (!var2) {
                                       if (var4 == 0) {
                                          break label73;
                                       }

                                       var18 = this;
                                       if (var2) {
                                          break label77;
                                       }

                                       var10000 = (this.Jj.level.getBlockState(var6).is(j(var3)) ? 1 : 0);
                                    }

                                    if (var10000 == 0) {
                                       break label75;
                                    }
                                 }

                                 this.sI = true;
                              }

                              var18 = this;
                           }

                           var18.h("Building a pillar: " + var4 + " of " + this.JU.height());
                           return;
                        }

                        var17 = this;
                     }

                     if (var17.Jj.player.getY() < var5.getY() + 1.02) {
                        return;
                     }

                     BlockHitResult var12 = new BlockHitResult(var8, Direction.UP, var6, false);
                     com.larpclient.rj.X(this.bm, var5, var12, var3, var10, true, () -> {
                        boolean var2x = bP;
                        boolean var10000x = com.larpclient.rj.K(var5);
                        if (!var2x) {
                           if (!var10000x) {
                              return false;
                           }

                           var10000x = this.t$Z();
                        }

                        return var2x ? var10000x : !var10000x;
                     }, () -> {
                        boolean var5x = bP;
                        a var10000x = this;
                        if (!var5x) {
                           if (!com.larpclient.rj.D(this.bm, var6, var10)) {
                              return false;
                           }

                           var10000x = this;
                        }

                        double var7x;
                        int var6x = (var7x = var10000x.Jj.player.getY() - (var5.getY() + 1.02)) == 0.0 ? 0 : (var7x < 0.0 ? -1 : 1);
                        return (boolean)(var5x ? (var6x != 0) : var6x >= 0);
                     }, var2x -> {
                        boolean var3x = bP;
                        this.bM = this.Jj.player.tickCount;
                        if (!var3x) {
                           if (!var2x) {
                              return;
                           }

                           this.Jd.add(var5);
                           this.Jy = this.Jj.player.tickCount;
                        }
                     });
                     return;
                  }

                  this.h("Taking out " + R(var3) + " for a pillar");
                  return;
               }

               var14 = this;
            }

            var14.v(a(2012, -10513));
            return;
         }

         this.v(a(1297, -1748));
      }
   }

   private static Block j(Item var0) {
      boolean var1 = bP;
      Item var10000 = var0;
      if (!var1) {
         if (!(var0 instanceof BlockItem)) {
            return null;
         }

         var10000 = var0;
      }

      BlockItem var2 = (BlockItem)var10000;
      return var2.getBlock();
   }

   private int Z$I() {
      a var4 = null;
      boolean var1;
      Item var3;
      label33: {
         var1 = bP;
         a var10000 = this;
         if (!var1) {
            if (this.Y() == null) {
               var3 = Items.DIRT;
               break label33;
            }

            var10000 = this;
         }

         var3 = var10000.Y$Item();
      }

      Block var2 = j(var3);

      while (true) {
         if (!this.Jd.isEmpty()) {
            var4 = this;
            if (var1 || var1) {
               break;
            }

            if (!this.Jj.level.getBlockState(this.Jd.getLast()).is(var2)) {
               this.Jd.removeLast();
               if (!var1) {
                  continue;
               }
            }
         }

         var4 = this;
         break;
      }

      return var4.Jd.size();
   }

   private void X(String var1) {
      a var8 = null;
      boolean var10000 = bP;
      com.larpclient.rj.A(this.bm);
      boolean var2 = var10000;
      this.b4.X();
      this.J0 = this.WM.isEmpty() ? ((com.larpclient.loader.features.q0.a.b)null).E : ((com.larpclient.loader.features.q0.a.b)null).Q;
      a var6 = this;
      if (!var2) {
         this.Jy = this.Jj.player.tickCount;
         if (this.JU != null) {
            this.JR.add(com.larpclient.loader.features.q0.w.y(this.JU.x(), 0, this.JU.z()));
            this.sD = this.bA;
         }

         var6 = this;
      }

      label102:
      if (!var2) {
         if (var6.bA == this.R) {
            var6 = this;
            if (var2) {
               break label102;
            }

            if (this.JU != null) {
               this.rm.add(com.larpclient.loader.features.q0.w.y(this.JU.x(), 0, this.JU.z()));
            }
         }

         var6 = this;
      }

      label106: {
         label93: {
            label107: {
               label91:
               if (!var2) {
                  if (var6.JU != null) {
                     var6 = this;
                     if (var2) {
                        break label91;
                     }

                     if (this.rC != null) {
                        var6 = this;
                        if (var2) {
                           break label91;
                        }

                        if (this.bA == this.R) {
                           MutableBlockPos var3 = new MutableBlockPos();

                           for (com.larpclient.loader.features.q0.z.u var5 : this.JU.unlocks()) {
                              if (var2) {
                                 break label107;
                              }

                              label80:
                              if (var5.id() >= 0) {
                                 a var7 = this;
                                 if (!var2) {
                                    if (this.V(this.rC, var5.id(), var3) != com.larpclient.loader.features.q0.f.b.H) {
                                       break label80;
                                    }

                                    var7 = this;
                                 }

                                 var7.ry.add(var5.id());
                              }

                              if (var2) {
                                 break;
                              }
                           }
                        }
                     }
                  }

                  var6 = this;
               }

               if (var2) {
                  break label93;
               }

               if (var6.bH) {
                  var6 = this;
                  if (var2) {
                     break label93;
                  }

                  if (this.bA == this.A) {
                     this.Z(this.WT);
                  }
               }

               var8 = this;
               if (var2) {
                  break label106;
               }

               this.bH = false;
            }

            var6 = this;
         }

         if (var6.JU == null) {
            return;
         }

         var8 = this;
      }

      gw.C(var8.f(), a(1573, 13839), new Object[]{this.JU.x(), this.JU.z(), this.bA - this.A, this.WM.size(), var1, this.A()});
   }

   private void j() {
      a var7 = null;
      boolean var10000 = bP;
      Item var2 = this.Y$Item();
      boolean var1 = var10000;
      Item var6 = var2;
      if (!var1) {
         var6 = var2 == null ? Items.DIRT : var2;
      }

      Block var3 = j(var6);

      label80: {
         while (true) {
            if (!this.Jd.isEmpty()) {
               var7 = this;
               if (var1) {
                  break;
               }

               var8 = this.Jj.level;
               if (var1) {
                  break label80;
               }

               if (!this.Jj.level.getBlockState(this.Jd.getLast()).is(var3)) {
                  this.Jd.removeLast();
                  this.Jy = this.Jj.player.tickCount;
                  if (!var1) {
                     continue;
                  }
               }
            }

            var7 = this;
            break;
         }

         if (!var1) {
            if (var7.Jd.isEmpty()) {
               qt.P(this.bm);
               this.JU = null;
               this.J0 = null;
               this.rc.V();
               this.JL = 12;
               this.h(a(2032, 12710));
               return;
            }

            var7 = this;
         }

         label56:
         if (!var1) {
            if (!var7.Jj.player.onGround()) {
               var7 = this;
               if (var1) {
                  break label56;
               }

               if (!this.Jj.player.isInWater()) {
                  this.h(a(1602, -12336));
                  return;
               }
            }

            var7 = this;
         }

         var8 = var7.Jj;
         if (!var1) {
            if (var7.Jj.player.tickCount - this.Jy > 200) {
               qt.P(this.bm);
               BlockPos var5 = this.Jd.getFirst();
               gw.C(this.f(), a(1977, 11331), new Object[]{var5.toShortString(), this.Jd.size()});
               this.z(this.Jd);
               this.JU = null;
               this.J0 = null;
               return;
            }

            this.sW = true;
            var8 = this.Jd.getLast();
         }
      }

      BlockPos var4 = (BlockPos)var8;
      a var9 = this;
      if (!var1) {
         if (this.R(var4)) {
            return;
         }

         var9 = this;
      }

      var9.D(var4);
   }

   private void D(BlockPos var1) {
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (!this.rb.add(var1.asLong())) {
            return;
         }

         var10000 = this;
      }

      String var3 = var10000.f();
      String var10001 = a(1916, 21979);
      Object[] var10002 = new Object[]{var1.toShortString(), this.Q(), null, null, null, null, null, null, null, null};
      Object[] var10003 = var10002;
      byte var10004 = 2;
      boolean var10005 = q7.z(this.bm);
      if (!var2) {
         var10002[2] = var10005;
         var10002[3] = qt.D(var1);
         var10003 = var10002;
         var10004 = 4;
         var10005 = qt.o(this.bm, var1, this.k()) != null;
      }

      var10003[var10004] = var10005;
      var10002[5] = this.Jj.level.getBlockState(var1).getBlock().getName().getString();
      var10002[6] = this.Jj.player.position();
      var10002[7] = this.Jj.player.getEyePosition();
      var10002[8] = this.Jj.level.getBlockState(this.Jj.player.blockPosition()).getBlock().getName().getString();
      var10002[9] = this.Jj.level.getBlockState(this.Jj.player.blockPosition().above()).getBlock().getName().getString();
      gw.C(var3, var10001, var10002);
   }

   private static boolean w(BlockState var0) {
      boolean var10000 = bP;
      Block var2 = var0.getBlock();
      boolean var1 = var10000;
      var10000 = var2 instanceof ChestBlock;
      if (!var1) {
         if (!var10000) {
            var10000 = var2 instanceof BarrelBlock;
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var2 instanceof ShulkerBoxBlock;
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private String N() {
      return this.Jj.level.dimension().identifier().toString();
   }

   private String H() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.M()) {
            return a(1586, -14855);
         }

         var10000 = this;
      }

      HitResult var3 = var10000.Jj.hitResult;
      HitResult var9 = var3;
      if (!var1) {
         if (!(var3 instanceof BlockHitResult)) {
            return a(2008, -8065);
         }

         var9 = var3;
      }

      BlockHitResult var2 = (BlockHitResult)var9;
      if (var2.getType() == Type.BLOCK && w$Z(this.Jj.level.getBlockState(var2.getBlockPos()))) {
         BlockPos var8 = var2.getBlockPos();
         i var4 = new i(this.N(), var8.getX(), var8.getY(), var8.getZ());
         List var5 = this.I();
         boolean var6 = var5.remove(var4);
         if (!var1 && !var6) {
            var5.add(var4);
         }

         String var7 = this.Jj.level.getBlockState(var8).getBlock().getName().getString();
         if (!var1) {
            if (!this.L(var5)) {
               gw.C(this.f(), a(1860, -17859), new Object[]{var7, var8.toShortString(), var5.size() - 1});
               return "The list of material chests is full (" + (var5.size() - 1) + " selected). Unselect one first.";
            }

            this.x();
         }

         gw.C(this.f(), a(1617, -30767), new Object[]{var6 ? a(1651, 12088) : a(1585, 30361), var7, var8.toShortString(), var5.size()});
         return (var6 ? a(1940, 19956) : a(1897, 28095))
            + var7.toLowerCase(Locale.ROOT)
            + " at "
            + var8.toShortString()
            + " as a restock container ("
            + var5.size()
            + " marked).";
      } else {
         return a(2008, -8065);
      }
   }

   private String Y$String() {
      int var10000 = (bP ? 1 : 0);
      int var2 = this.I().size();
      boolean var1 = (var10000 != 0);
      var10000 = (this.L(List.of()) ? 1 : 0);
      if (!var1) {
         this.x();
         if (var2 == 0) {
            return a(1691, -798);
         }

         var10000 = var2;
      }

      return "Cleared " + var10000 + " restock " + (var2 == 1 ? a(1650, -8500) : a(1859, -1770));
   }

   private List<i> I$Listi() {
      String var5 = null;
      StringBuilder var2 = new StringBuilder((String)this.Wj.getValue());
      boolean var10000 = bP;
      Iterator var3 = this.Wa.iterator();
      boolean var1 = var10000;

      while (true) {
         if (var3.hasNext()) {
            vp var4 = (vp)var3.next();
            var5 = (String)var4.getValue();
            if (var1) {
               break;
            }

            if (!var5.isBlank()) {
               var2.append(a(1931, -6983)).append((String)var4.getValue());
            }

            if (!var1) {
               continue;
            }
         }

         var5 = var2.toString();
         break;
      }

      return k(var5);
   }

   private boolean L(List<i> var1) {
      boolean var2 = bP;
      List var3 = s(var1, 16);
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         this.Wj.I((String)var3.getFirst());
      }

      int var4 = 0;

      while (var4 < this.Wa.size()) {
         this.Wa.get(var4).I((String)var3.get(var4 + 1));
         var4++;
         if (var2) {
            break;
         }
      }

      return true;
   }

   private void R$V() {
      a var5 = null;
      boolean var1;
      boolean var4;
      label62: {
         label65: {
            var1 = bP;
            a var10000 = this;
            if (!var1) {
               if ((Integer)this.sh.getValue() == -1) {
                  break label65;
               }

               var10000 = this;
            }

            if (!var1) {
               if (!var10000.M()) {
                  break label65;
               }

               var10000 = this;
            }

            if (!var1) {
               if (var10000.Jj.gui.screen() != null) {
                  break label65;
               }

               var10000 = this;
            }

            Minecraft var3 = var10000.Jj;
            if (!var1) {
               if (!var10000.Jj.isWindowActive()) {
                  break label65;
               }

               var3 = this.Jj;
            }

            var4 = q_.i(var3.getWindow().handle(), (Integer)this.sh.getValue());
            if (var1) {
               break label62;
            }

            if (var4) {
               var4 = true;
               break label62;
            }
         }

         var4 = false;
      }

      boolean var2 = var4;
      if (!var1) {
         label34: {
            if (var2) {
               var5 = this;
               if (var1) {
                  break label34;
               }

               if (!this.bf) {
                  this.c(this.H());
               }
            }

            var5 = this;
         }

         var5.bf = var2;
      }
   }

   private boolean U(com.larpclient.loader.features.q0.a.c var1, List<com.larpclient.loader.features.q0.z.u> var2) {
      java.util.Map<net.minecraft.world.item.Item,java.lang.Integer> var27 = null;
      int var21 = 0;
      a var26 = null;
      boolean var3 = bP;
      int var10000 = (this.n ? 1 : 0);
      if (!var3) {
         label215:
         if (!this.n) {
            a var14 = this;
            if (!var3) {
               if (this.T != null) {
                  break label215;
               }

               var14 = this;
            }

            List var4 = var14.L();
            var10000 = (var4.isEmpty() ? 1 : 0);
            if (!var3) {
               if ((var10000 == 0)) {
                  p var5;
                  label200: {
                     var5 = this.a(var1, var4, var2 == null ? Integer.MAX_VALUE : this.re);
                     p var16 = var5;
                     if (!var3) {
                        if (var5 == null) {
                           var10000 = -1;
                           break label200;
                        }

                        var16 = var5;
                     }

                     var10000 = var16.layer();
                  }

                  int var6;
                  label194: {
                     var6 = var10000;
                     a var18 = this;
                     if (!var3) {
                        if (!(Boolean)this.WU.getValue()) {
                           var19 = null;
                           break label194;
                        }

                        var18 = this;
                     }

                     var19 = var18.Y();
                  }

                  Item var7;
                  int var8;
                  label188: {
                     var7 = var19;
                     var8 = Math.max(32, this.bO);
                     label187:
                     if (var7 != null) {
                        a var20 = this;
                        Item var10001 = var7;
                        if (!var3) {
                           if (this.p(var7) >= var8) {
                              break label187;
                           }

                           var20 = this;
                           var10001 = var7;
                        }

                        var21 = (((var20.q(var10001, var4, var6) ? 1 : 0) != 0) ? 1 : 0);
                        if (var3) {
                           break label188;
                        }

                        if (var21 != 0) {
                           var21 = 1;
                           break label188;
                        }
                     }

                     var21 = 0;
                  }

                  int var9;
                  label174: {
                     var9 = var21;
                     if (var5 == null) {
                        if (var3) {
                           return (this.bO != 0);
                        }

                        if (this.bO <= 0) {
                           return false;
                        }

                        var10000 = var9;
                        if (var3) {
                           break label174;
                        }

                        if (var9 == 0) {
                           return false;
                        }
                     }

                     var10000 = var6;
                  }

                  label158: {
                     label227: {
                        label228: {
                           if (var10000 == this.sS) {
                              int var10;
                              label230: {
                                 var10 = var5 == null ? 1 : 0;
                                 p var24 = var5;
                                 if (!var3) {
                                    if (var5 == null) {
                                       break label230;
                                    }

                                    var24 = var5;
                                 }

                                 for (Item var12 : var24.lack().keySet()) {
                                    label143: {
                                       if (!var3) {
                                          if (var3) {
                                             return false;
                                          }

                                          if (this.p(var12) != 0) {
                                             break label143;
                                          }

                                          var10 = 1;
                                       }

                                       if (!var3) {
                                          break;
                                       }
                                    }

                                    if (var3) {
                                       break;
                                    }
                                 }
                              }

                              if (var3) {
                                 return (var10 != 0);
                              }

                              if (var10 == 0) {
                                 return false;
                              }

                              if (var3) {
                                 return (this.bA != 0);
                              }

                              if (this.bA == this.bX) {
                                 return false;
                              }

                              var26 = this;
                              if (var3) {
                                 break label228;
                              }

                              if (this.Jr) {
                                 var26 = this;
                                 if (var3) {
                                    break label228;
                                 }

                                 if (this.Q() <= this.rY) {
                                    return false;
                                 }
                              }
                           }

                           var27 = this.bT;
                           if (var3) {
                              break label227;
                           }

                           this.bT.clear();
                           this.bd.clear();
                           var26 = this;
                        }

                        var26.rq.clear();
                        if (var5 == null) {
                           break label158;
                        }

                        var27 = this.bT;
                     }

                     var27.putAll(var5.lack());
                     this.rq.addAll(var5.keep());
                  }

                  if (var9 != 0) {
                     this.bT.put(var7, var8 - this.p(var7));
                  }

                  if (var7 != null) {
                     this.rq.add(var7);
                  }

                  Item var29;
                  label104: {
                     label103: {
                        int var28 = var9;
                        if (!var3) {
                           if (var9 == 0) {
                              break label103;
                           }

                           var28 = this.bO;
                        }

                        if (var28 <= 0) {
                           var29 = var7;
                           break label104;
                        }
                     }

                     var29 = null;
                  }

                  this.sc = var29;
                  this.bu = var6;
                  i var13 = this.Y(var4);
                  if (!var3) {
                     if (var13 == null) {
                        this.bT.clear();
                        this.rq.clear();
                        this.sc = null;
                        this.bu = -1;
                        return false;
                     }

                     this.JD = this.si = this.rh = 0;
                     this.Jr = false;
                     gw.C(this.f(), a(1625, 30939), new Object[]{this.Z(var1), E(this.bT)});
                     this.w(var13);
                  }

                  return true;
               }

               var10000 = ((((0 != 0) ? 1 : 0) != 0) ? 1 : 0);
            }

            return var10000;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private p a(com.larpclient.loader.features.q0.a.c var1, List<i> var2, int var3) {

      a var23 = null;
      int var10000 = (bP ? 1 : 0);
      LinkedHashMap var5 = new LinkedHashMap();
      boolean var4 = (var10000 != 0);
      HashMap var6 = new HashMap();
      HashMap var7 = new HashMap();
      int var8 = 0;

      label168:
      while (true) {
         var10000 = var8 + 1;
         int var10001 = var1.d.length;

         label166:
         while (var10000 < var10001) {
            var10000 = var8;
            if (!var4) {
               if (var8 > var3) {
                  return null;
               }

               var10000 = 0;
            }

            int var9 = var10000;
            int var10 = var1.d[var8];

            label173: {
               while (true) {
                  if (var10 < var1.d[var8 + 1]) {
                     if (var4) {
                        break;
                     }

                     int var11 = var1.m[var10];
                     if (!var4) {
                        label155:
                        if (var1.V(var11) == com.larpclient.loader.features.q0.f.b.H) {
                           com.larpclient.loader.features.q0.a.c var21 = var1;
                           if (!var4) {
                              if (var1.t(var11) == null) {
                                 break label155;
                              }

                              var21 = var1;
                           }

                           if (!var4) {
                              if (var21.D[var1.f[var11]] != null) {
                                 break label155;
                              }

                              var21 = var1;
                           }

                           label178: {
                              boolean var22 = var21.N(var11);
                              if (!var4) {
                                 if (var22) {
                                    break label155;
                                 }

                                 var23 = this;
                                 if (var4) {
                                    break label178;
                                 }

                                 var22 = this.J6.contains(var11);
                              }

                              if (var22) {
                                 break label155;
                              }

                              var23 = this;
                           }

                           if (!var4) {
                              if (var23.bQ.containsKey(var11)) {
                                 break label155;
                              }

                              var23 = this;
                           }

                           Set var24 = var23.H;
                           var10001 = var11;
                           if (!var4) {
                              if (var23.H.contains(var11)) {
                                 break label155;
                              }

                              var24 = this.I;
                              var10001 = var11;
                           }

                           if (!var24.contains(var10001)) {
                              BlockState var12 = var1.t(var11);
                              BlockItem var13 = com.larpclient.loader.features.q0.f.o(var12);
                              label122:
                              if (var13 != null) {
                                 label120: {
                                    BlockState var25 = var12;
                                    if (!var4) {
                                       if (!(com.larpclient.loader.features.q0.f.I(var12) != 0)) {
                                          var10000 = 1;
                                          break label120;
                                       }

                                       var25 = var12;
                                    }

                                    var10000 = com.larpclient.loader.features.q0.f.d(var25, this.Jj.level.getBlockState(var1.u(var11)));
                                 }

                                 int var14 = var10000;
                                 if (!var4) {
                                    if (var14 <= 0) {
                                       break label122;
                                    }

                                    var5.merge(var13, var14, Integer::sum);
                                 }

                                 var9 = 1;
                              }
                           }
                        }

                        var10++;
                     }

                     if (!var4) {
                        continue;
                     }
                  }

                  var10000 = var9;
                  if (!var4) {
                     if (var9 == 0) {
                        break label173;
                     }

                     var10000 = var8;
                  }

                  var10 = var10000;
                  var7.clear();
                  break;
               }

               LinkedHashMap var15 = new LinkedHashMap();

               for (Entry var17 : var5.entrySet()) {
                  var10000 = (Integer)var17.getValue();
                  var10001 = var6.computeIfAbsent((Item)var17.getKey(), this::p);
                  if (var4) {
                     continue label166;
                  }

                  label182: {
                     int var18 = var10000 - var10001;
                     var10000 = var18;
                     if (!var4) {
                        if (var18 <= 0 || var4) {
                           break label182;
                        }

                        var10000 = var7.computeIfAbsent((Item)var17.getKey(), var3x -> this.q((Item)var3x, var2, var10));
                     }

                     if (var10000 != 0) {
                        var15.put((Item)var17.getKey(), var18);
                     }
                  }

                  if (var4) {
                     break;
                  }
               }

               if (!var15.isEmpty()) {
                  return new p(var8, var15, Set.copyOf(var5.keySet()));
               }
            }

            var8++;
            if (var4) {
               return null;
            }
            continue label168;
         }

         return null;
      }
   }

   private List<i> L() {
      boolean var10000 = bP;
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.M().iterator();
      boolean var1 = var10000;

      while (var3.hasNext()) {
         i var4 = (i)var3.next();
         if (!var1 && (!this.Jj.level.hasChunkAt(var4.pos()) || !var1 && w(this.Jj.level.getBlockState(var4.pos())))) {
            var2.add(var4);
         }

         if (var1) {
            break;
         }
      }

      return var2;
   }

   private boolean q(Item var1, List<i> var2, int var3) {
      boolean var10000 = bP;
      Iterator var5 = var2.iterator();
      boolean var4 = var10000;

      while (true) {
         if (var5.hasNext()) {
            i var6 = (i)var5.next();
            Object var8 = this;
            if (!var4) {
               var10000 = this.D(var6, var3);
               if (var4) {
                  break;
               }

               if (!var10000) {
                  continue;
               }

               var8 = this.r7.get(var6);
            }

            Map var7 = (Map)var8;
            var8 = var7;
            if (!var4) {
               if (var7 == null) {
                  return true;
               }

               var8 = var7.getOrDefault(var1, 0);
            }

            int var11 = (Integer)var8;
            if (var4) {
               return (var11 != 0);
            }

            if (var11 > 0) {
               return true;
            }

            if (!var4) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   private boolean D(i var1, int var2) {
      int var10000 = (bP ? 1 : 0);
      com.larpclient.loader.features.q0.a.n var4 = this.r0.get(var1);
      boolean var3 = (var10000 != 0);
      com.larpclient.loader.features.q0.a.n var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return true;
         }

         var5 = var4;
      }

      var10000 = var5.count();
      if (!var3) {
         if (var10000 >= 2) {
            return false;
         }

         var10000 = var4.layer();
      }

      return (boolean)(var3 ? (var10000 != 0) : var10000 != var2);
   }

   private i Y(List<i> var1) {
      a var15 = null;
      int var17 = 0;
      double var18 = 0;
      i var3 = null;
      boolean var2 = bP;
      int var4 = 0;
      double var5 = Double.MAX_VALUE;
      Iterator var7 = var1.iterator();

      i var10000;
      while (true) {
         if (var7.hasNext()) {
            var10000 = (i)var7.next();
            if (var2) {
               break;
            }

            i var8 = var10000;
            Object var13 = this;
            if (!var2) {
               if (!this.D(var8, this.bu)) {
                  continue;
               }

               var13 = this.r7.get(var8);
            }

            int var10;
            label80: {
               label79: {
                  Map var9 = (Map)var13;
                  var10 = var9 != null ? 1 : 0;
                  int var14 = var10;
                  if (!var2) {
                     if (var10 == 0) {
                        break label79;
                     }

                     var15 = this;
                     if (var2) {
                        break label80;
                     }

                     var14 = this.bT.entrySet().stream().noneMatch(var2x -> {
                        boolean var3x;
                        Object var4x;
                        label34: {
                           var3x = bP;
                           var4x = var2x;
                           if (!var3x) {
                              if (var2x.getValue() <= 0) {
                                 return false;
                              }

                              var4x = var2x;
                              if (var3x) {
                                 break label34;
                              }

                              var4x = var2x.getKey();
                           }

                           if (var4x == this.sc) {
                              return false;
                           }

                           var4x = var9.getOrDefault(var2x.getKey(), 0);
                        }

                        int var5x = (Integer)var4x;
                        return (boolean)(var3x ? (var5x != 0) : var5x > 0);
                     });
                  }

                  if (var14 != 0) {
                     continue;
                  }
               }

               var15 = this;
            }

            label70: {
               label69: {
                  double var11 = var15.Jj.player.distanceToSqr(Vec3.atCenterOf(var8.pos()));
                  if (!var2) {
                     label66: {
                        label65:
                        if (var3 != null) {
                           int var16 = var10;
                           if (!var2) {
                              if (var10 != 0) {
                                 var17 = var4;
                                 if (var2) {
                                    break label66;
                                 }

                                 if (var4 == 0) {
                                    break label65;
                                 }
                              }

                              var16 = var10;
                           }

                           if (!var2) {
                              if (var16 != var4) {
                                 break label70;
                              }

                              var18 = var11;
                              if (var2) {
                                 break label69;
                              }

                              double var19;
                              var16 = (var19 = var11 - var5) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
                           }

                           if (var16 >= 0) {
                              break label70;
                           }
                        }

                        var3 = var8;
                        var17 = var10;
                     }

                     var4 = var17;
                  }

                  var18 = var11;
               }

               var5 = var18;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private void w(i var1) {
      this.WH = var1;
      boolean var10000 = bP;
      this.T = ((com.larpclient.loader.features.q0.a.z)null).a;
      boolean var2 = var10000;
      this.rA = this.Jj.player.tickCount;
      this.JP = false;
      this.Wk.clear();
      this.b4.X();
      this.Je = List.of();
      com.larpclient.rj.A(this.bm);
      String var3 = this.f();
      String var10001 = a(1804, 6313);
      Object[] var10002 = new Object[2];
      Object[] var10003 = var10002;
      byte var10004 = 0;
      String var10005 = var1.pos().toShortString();
      if (!var2) {
         var10002[0] = var10005;
         var10003 = var10002;
         var10004 = 1;
         var10005 = this.r7.containsKey(var1) ? a(2033, -4600) : a(2017, 20769);
      }

      var10003[var10004] = var10005;
      gw.C(var3, var10001, var10002);
      this.h("Going to the restock container at " + var1.pos().toShortString());
   }

   private void l(String var1) {
      java.lang.String var10 = null;
      int var9 = 0;
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (this.n) {
            this.H(var1);
            return;
         }

         var10000 = this;
      }

      i var3;
      label70: {
         var3 = var10000.WH;
         if (var3 != null) {
            var10000 = this;
            if (var2) {
               break label70;
            }

            if (!this.JP) {
               label65: {
                  com.larpclient.loader.features.q0.a.n var4 = this.r0.get(var3);
                  com.larpclient.loader.features.q0.a.n var8 = var4;
                  if (!var2) {
                     if (var4 == null) {
                        var9 = 1;
                        break label65;
                     }

                     var8 = var4;
                  }

                  var9 = var8.count() + 1;
               }

               int var5 = var9;
               this.r0.put(var3, new com.larpclient.loader.features.q0.a.n(this.bu, var5, var1));
               this.c("could not use the chest at " + var3.pos().toShortString() + ": " + var1 + (var5 >= 2 ? a(1618, 14493) : a(1735, -5614)));
            }
         }

         var10000 = this;
      }

      String var12;
      String var10001;
      Object[] var10002;
      label57: {
         var10 = var10000.f();
         var10001 = a(1653, 11410);
         var10002 = new Object[5];
         i var10005 = var3;
         if (!var2) {
            if (var3 == null) {
               var12 = "?";
               break label57;
            }

            var10005 = var3;
         }

         var12 = var10005.pos().toShortString();
      }

      var10002[0] = var12;
      var10002[1] = var1;
      var10002[2] = this.JD;
      var10002[3] = this.si;
      var10002[4] = E(this.bT);
      gw.C(var10, var10001, var10002);
      this.T = null;
      this.WH = null;
      this.JP = false;
      this.b4.X();
      com.larpclient.rj.A(this.bm);
      if (!var2) {
         label49: {
            this.JL = 12;
            this.bT.values().removeIf(var0 -> {
               boolean var1x = bP;
               int var10000x = var0;
               if (!var1x) {
                  var10000x = var10000x <= 0 ? 1 : 0;
               }

               return (var10000x != 0);
            });
            if (!this.Jr) {
               var10000 = this;
               if (var2) {
                  break label49;
               }

               if (this.bT.keySet().stream().anyMatch(var1x -> var1x != this.sc)) {
                  var10000 = this;
                  if (var2) {
                     break label49;
                  }

                  i var6 = this.Y(this.L());
                  if (var6 != null) {
                     this.w(var6);
                     return;
                  }
               }
            }

            var10000 = this;
         }

         var10000.F();
      }
   }

   private void F() {
      java.lang.String var8 = null;
      boolean var1;
      String var3;
      a var6;
      label91: {
         label94: {
            com.larpclient.loader.features.q0.a.c var2 = this.rC;
            var1 = bP;
            var3 = this.Z$String(var2);
            var6 = this;
            if (!var1) {
               this.sS = this.bu;
               this.bX = this.bA;
               this.rY = this.Q$I();
               if (this.JD <= 0) {
                  var6 = this;
                  if (var1) {
                     break label91;
                  }

                  if (this.si <= 0) {
                     break label94;
                  }
               }

               this.g++;
               var6 = this;
            }

            String var12;
            int var10002;
            String var10003;
            label81: {
               var10002 = this.rh;
               var10003 = this.rh == 1 ? a(1569, 32700) : a(1280, -14256);
               a var10004 = this;
               if (!var1) {
                  if (this.bd.isEmpty()) {
                     var12 = a(1768, 14831);
                     break label81;
                  }

                  var10004 = this;
               }

               var12 = "took " + E(var10004.bd);
            }

            String var14;
            label75: {
               a var10005 = this;
               if (!var1) {
                  if (this.si <= 0) {
                     var14 = "";
                     break label75;
                  }

                  var10005 = this;
               }

               var14 = ", put back " + var10005.si;
            }

            var6.c("restocked for " + var3 + " from " + var10002 + var10003 + ": " + var12 + var14 + ".");
         }

         var6 = this;
      }

      if (!var1) {
         if (var6.sc != null) {
            this.bT.remove(this.sc);
         }

         var6 = this;
      }

      if (!var1) {
         if (!var6.bT.isEmpty()) {
            label62: {
               boolean var4 = this.r0.values().stream().anyMatch(var1x -> {
                  boolean var2x = bP;
                  int var10000x = var1x.layer();
                  if (!var2x) {
                     var10000x = var10000x == this.bu ? 1 : 0;
                  }

                  return (var10000x != 0);
               });
               boolean var7 = this.Jr;
               if (!var1) {
                  if (this.Jr) {
                     var8 = this.k.getValue() ? a(2040, -8378) : a(2001, -27232);
                     break label62;
                  }

                  var7 = var4;
               }

               var8 = var7 ? a(1708, -31382) : a(1773, -14645);
            }

            String var5 = var8;
            this.c("still short for " + var3 + ": " + E(this.bT) + " (" + var5 + ").");
         }

         var6 = this;
      }

      String var9 = var6.f();
      String var10001 = a(1681, -32026);
      Object[] var10 = new Object[]{var3, this.rh, null, null, null, null};
      Object[] var11 = var10;
      byte var13 = 2;
      String var15 = E(this.bd);
      if (!var1) {
         var10[2] = var15;
         var10[3] = this.si;
         var10[4] = E(this.bT);
         var11 = var10;
         var13 = 5;
         var15 = this.Jr ? a(1615, -30082) : "";
      }

      var11[var13] = var15;
      gw.C(var9, var10001, var10);
      this.bT.clear();
      this.bd.clear();
      this.rq.clear();
      this.sc = null;
      this.bu = -1;
   }

   private String Z$String(com.larpclient.loader.features.q0.a.c var1) {
      boolean var2 = bP;
      if (this.bu >= 0) {
         com.larpclient.loader.features.q0.a.c var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return a(1769, 18351);
            }

            var10000 = var1;
         }

         return "the layer at Y " + (var10000.S + this.bu);
      } else {
         return a(1769, 18351);
      }
   }

   private static String E(Map<Item, Integer> var0) {
      boolean var1 = bP;
      ArrayList var2 = new ArrayList(var0.entrySet());
      if (!var1) {
         var2.removeIf(var0x -> {
            boolean var1x = bP;
            int var10000x = (Integer)var0x.getValue();
            if (!var1x) {
               var10000x = var10000x <= 0 ? 1 : 0;
            }

            return (var10000x != 0);
         });
         if (var2.isEmpty()) {
            return a(1890, 981);
         }

         var2.sort((var0x, var1x) -> (Integer)var1x.getValue() - (Integer)var0x.getValue());
      }

      ArrayList var3 = new ArrayList();

      for (Entry var5 : var2.subList(0, Math.min(5, var2.size()))) {
         var3.add(var5.getValue() + " " + R((Item)var5.getKey()));
         if (var1) {
            break;
         }
      }

      String var10000 = String.join(a(1931, -6983), var3);
      int var10001 = var2.size();
      if (!var1) {
         if (var10001 <= 5) {
            return var10000 + "";
         }

         var10001 = var2.size() - 5;
      }

      return var10000 + " and " + var10001 + " more";
   }

   private int Q$I() {
      int var2 = 0;
      int var3 = 0;
      boolean var1 = bP;

      int var10000;
      while (true) {
         if (var3 < 36) {
            var10000 = (this.Jj.player.getInventory().getItem(var3).isEmpty() ? 1 : 0);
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

   private String D$String() {
      a var12 = null;
      boolean var1 = bP;
      int var10000 = (Boolean)this.a.getValue();
      if (!var1) {
         if (var10000 == 0) {
            return "";
         }

         var10000 = 0;
      }

      int var2 = var10000;
      Iterator var3 = this.I().iterator();

      label113: {
         label114: {
            while (true) {
               if (var3.hasNext()) {
                  i var4 = (i)var3.next();
                  if (var1) {
                     break;
                  }

                  if (var4.dimension().equals(this.N())) {
                     var2++;
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var10000 = var2;
               if (var1) {
                  break label114;
               }

               if (var2 == 0) {
                  return a(1684, -10830);
               }
               break;
            }

            var12 = this;
            if (var1) {
               break label113;
            }

            var10000 = (this.Jr ? 1 : 0);
         }

         if (var10000 != 0) {
            return a(1899, -17673);
         }

         var12 = this;
      }

      List var8 = var12.L();
      int var9 = 0;
      int var5 = 0;

      for (i var7 : var8) {
         label88: {
            a var13 = this;
            if (!var1) {
               if (this.r0.containsKey(var7)) {
                  var5++;
                  if (!var1) {
                     break label88;
                  }
               }

               var13 = this;
            }

            if (var13.r7.containsKey(var7)) {
               var9++;
            }
         }

         if (var1) {
            break;
         }
      }

      ArrayList var10 = new ArrayList();
      var10000 = var9;
      if (!var1) {
         if (var9 > 0) {
            var10.add("the " + var9 + (var9 == 1 ? a(1887, -1982) : a(2036, 758)) + " none");
         }

         var10000 = var5;
      }

      if (!var1) {
         if (var10000 > 0) {
            var10.add(var5 + (var5 == 1 ? a(1569, 32700) : a(1280, -14256)) + " could not be used");
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000 > var8.size()) {
            var10.add(var2 - var8.size() + " farther than Restock Distance");
         }

         var10000 = (var10.isEmpty() ? 1 : 0);
      }

      return var10000 != 0 ? "" : " (" + String.join(a(1853, 19983), var10) + ")";
   }

   private Set<Long> C(BlockPos var1) {
      y var22 = null;
      int var10000 = (bP ? 1 : 0);
      y var3 = new y(var0 -> -1, false);
      boolean var2 = (var10000 != 0);
      HashSet var4 = new HashSet();
      double var5 = (this.k() - 0.3) * (this.k() - 0.3);
      int var7 = -4;

      label98:
      while (true) {
         var10000 = var7;

         label96:
         while (var10000 <= 4) {
            int var8 = -4;

            while (var8 <= 4) {
               var10000 = -3;
               if (var2) {
                  continue label96;
               }

               int var9 = -3;

               while (true) {
                  if (var9 <= 1) {
                     int var10 = var1.getX() + var7;
                     int var11 = var1.getY() + var9;
                     if (var2) {
                        break;
                     }

                     label105: {
                        int var12;
                        var12 = var1.getZ() + var8;
                        var10000 = var7;
                        label84:
                        if (!var2) {
                           if (var7 == 0) {
                              var10000 = var8;
                              if (var2) {
                                 break label84;
                              }

                              if (var8 == 0) {
                                 break label105;
                              }
                           }

                           var10000 = var10;
                        }

                        int var23;
                        int var10001;
                        label106: {
                           label107: {
                              double var13 = var10000 + 0.5 - (var1.getX() + 0.5);
                              double var15 = var11 + 1.62 - (var1.getY() + 0.5);
                              double var17 = var12 + 0.5 - (var1.getZ() + 0.5);
                              double var24;
                              var10000 = (var24 = var13 * var13 + var15 * var15 + var17 * var17 - var5) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                              if (!var2) {
                                 if (var10000 > 0) {
                                    break label105;
                                 }

                                 var22 = var3;
                                 var10001 = var10;
                                 var23 = var11;
                                 if (var2) {
                                    break label107;
                                 }

                                 var10000 = (var3.loaded(var10, var11, var12) ? 1 : 0);
                              }

                              if (var10000 == 0) {
                                 break label105;
                              }

                              var22 = var3;
                              var10001 = var10;
                              var23 = var11;
                              if (var2) {
                                 break label106;
                              }

                              var23 = var11 - 1;
                           }

                           if (!var22.floor(var10001, var23, var12)) {
                              break label105;
                           }

                           var22 = var3;
                           var10001 = var10;
                           var23 = var11;
                        }

                        if (!var2) {
                           if (!var22.open(var10001, var23, var12)) {
                              break label105;
                           }

                           var22 = var3;
                           var10001 = var10;
                           var23 = var11 + 1;
                        }

                        if (var22.open(var10001, var23, var12)
                           && com.larpclient.loader.features.q0.f.y(this.bm, var1, new Vec3(var10 + 0.5, var11 + 1.62, var12 + 0.5), this.k() - 0.3, null)
                              != null) {
                           var4.add(com.larpclient.loader.features.q0.w.y(var10, var11, var12));
                        }
                     }

                     var9++;
                     if (!var2) {
                        continue;
                     }
                  }

                  var8++;
                  break;
               }

               if (var2) {
                  break;
               }
            }

            var7++;
            if (var2) {
               return var4;
            }
            continue label98;
         }

         return var4;
      }
   }

   private void u(com.larpclient.loader.features.q0.a.c var1) {
      a var10;
      label87: {
         boolean var10000 = bP;
         BlockPos var3 = this.WH.pos();
         boolean var2 = var10000;
         int var9 = this.Jj.player.tickCount;
         if (!var2) {
            if (this.Jj.player.tickCount - this.rA > 900) {
               this.l(a(2028, 28425));
               return;
            }

            var10 = this;
            if (var2) {
               break label87;
            }

            var9 = (this.Jj.level.hasChunkAt(var3) ? 1 : 0);
         }

         label77:
         if (var9 != 0) {
            var10 = this;
            if (!var2) {
               if (!w$Z(this.Jj.level.getBlockState(var3))) {
                  break label77;
               }

               var10 = this;
            }

            label64:
            if (!var2) {
               if (!var10.b4.V()) {
                  var10 = this;
                  if (var2) {
                     break label64;
                  }

                  if (com.larpclient.loader.features.q0.f.y(this.bm, var3, this.Jj.player.getEyePosition(), this.k(), null) != null) {
                     this.T = ((com.larpclient.loader.features.q0.a.z)null).e;
                     this.rA = this.Jj.player.tickCount;
                     return;
                  }
               }

               var10 = this;
            }

            if (!var2) {
               if (!var10.b4.V()) {
                  BlockPos var4 = this.J();
                  Set var5 = this.C(var3);
                  if (var2) {
                     return;
                  }

                  if (var5.isEmpty()) {
                     this.l(a(1674, -26481));
                     return;
                  }

                  w.h var6 = new w.h(
                     Math.min(var3.getX(), var4.getX()) - 12,
                     Math.min(var3.getY(), var4.getY()) - 6,
                     Math.min(var3.getZ(), var4.getZ()) - 12,
                     Math.max(var3.getX(), var4.getX()) + 12,
                     Math.max(var3.getY(), var4.getY()) + 6,
                     Math.max(var3.getZ(), var4.getZ()) + 12
                  );
                  com.larpclient.loader.features.q0.w.v var7 = com.larpclient.loader.features.q0.w.q(
                     new y(var0 -> -1, false),
                     var4.getX(),
                     var4.getY(),
                     var4.getZ(),
                     w.o.d(var5, var3.getX(), var3.getY(), var3.getZ(), this.k()),
                     var6,
                     ((com.larpclient.loader.features.q0.w.j)null).walking(32000)
                  );
                  Object var12 = var7;
                  if (!var2) {
                     if (!var7.found()) {
                        this.l(a(1693, -2727));
                        return;
                     }

                     var12 = var7;
                  }

                  if (!var2) {
                     if (var12.steps().isEmpty()) {
                        this.T = ((com.larpclient.loader.features.q0.a.z)null).e;
                        this.rA = this.Jj.player.tickCount;
                        return;
                     }

                     this.b4.k(var7.steps());
                     this.sz = var3;
                     var12 = var7.steps().getLast();
                  }

                  com.larpclient.loader.features.q0.w.s var8 = (com.larpclient.loader.features.q0.w.s)var12;
                  this.w = new BlockPos(var8.x(), var8.y(), var8.z());
               }

               var10 = this;
            }

            var10.y();
            return;
         }

         var10 = this;
      }

      var10.l(a(1884, -13725));
   }

   private void w$V() {
      net.minecraft.world.item.Item var12 = null;
      a var10 = null;
      int var10000 = (bP ? 1 : 0);
      BlockPos var2 = this.WH.pos();
      boolean var1 = (var10000 != 0);
      a var8 = this;
      if (!var1) {
         if (this.Jj.player.tickCount - this.rA > 60) {
            this.l(a(1811, 26249));
            return;
         }

         this.bq = Vec3.ZERO;
         this.sW = false;
         var8 = this;
      }

      label39: {
         label38: {
            int var3 = var8.p$I();
            var10000 = var3;
            if (!var1) {
               if (var3 < 0) {
                  break label38;
               }

               var10 = this;
               if (var1) {
                  break label39;
               }

               var10000 = (this.U(var3) ? 1 : 0);
            }

            if (var10000 == 0) {
               this.h(a(1576, -28349));
               return;
            }
         }

         var10 = this;
      }

      label29: {
         ItemStack var4 = var10.Jj.player.getMainHandItem();
         ItemStack var11 = var4;
         if (!var1) {
            if (var4.isEmpty()) {
               var12 = Items.AIR;
               break label29;
            }

            var11 = var4;
         }

         var12 = var11.getItem();
      }

      Item var5 = var12;
      double var6 = this.k();
      com.larpclient.rj.n(this.bm, var2, var5, var6, true, false, () -> {
         boolean var1x = bP;
         boolean var10000x = this.t$Z();
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      }, () -> {
         boolean var4x = bP;
         a var10000x = this;
         if (!var4x) {
            if (this.Jj.player.isShiftKeyDown()) {
               return false;
            }

            var10000x = this;
         }

         if (!var4x) {
            if (!(var10000x.Jj.player.getDeltaMovement().horizontalDistanceSqr() < 1.0E-4)) {
               return false;
            }

            var10000x = this;
         }

         boolean var5x = com.larpclient.rj.D(var10000x.bm, var2, var6);
         return var4x ? var5x : var5x;
      }, var1x -> {
         boolean var2x = bP;
         a var10000x = this;
         int var10001 = this.Jj.player.tickCount;
         if (!var2x) {
            this.bM = this.Jj.player.tickCount;
            if (!var1x) {
               return;
            }

            this.T = ((com.larpclient.loader.features.q0.a.z)null).m;
            this.rA = this.Jj.player.tickCount;
            var10000x = this;
            var10001 = -1000000000;
         }

         var10000x.s = var10001;
      });
      this.h("Opening the restock container at " + var2.toShortString());
   }

   private boolean I$Z(com.larpclient.loader.features.q0.a.c var1) {
      a var25 = null;
      a var26 = null;
      a var37 = null;
      int var3 = this.Jj.player.tickCount;
      int var10000 = (bP ? 1 : 0);
      this.t();
      Screen var4 = this.Jj.gui.screen();
      AbstractContainerMenu var5 = this.Jj.player.containerMenu;
      boolean var2 = (var10000 != 0);
      var10000 = (var4 instanceof AbstractContainerScreen ? 1 : 0);
      if (!var2) {
         if (var10000 != 0 && var5 != this.Jj.player.inventoryMenu) {
            var10000 = this.s;
            if (!var2) {
               if (this.s == -1000000000) {
                  this.s = var3;
               }

               var10000 = var5.slots.size() - 36;
            }

            int var6 = var10000;
            if (!var2) {
               if (var3 - this.rA > 400) {
                  a var39 = this;
                  if (!var2) {
                     if (this.JP) {
                        if (var2) {
                           return (var6 != 0);
                        }

                        if (var6 > 0) {
                           this.d(var5, var6);
                        }
                     }

                     this.Jj.player.closeContainer();
                     var39 = this;
                  }

                  var39.l(a(1918, -26008));
                  return true;
               }

               this.h("Restocking at " + this.WH.pos().toShortString());
            }

            int var23 = (this.e(var5, var3) ? 1 : 0);
            if (!var2) {
               if (var23 != 0) {
                  if (var2) {
                     return (var3 != 0);
                  }

                  label340:
                  if (var3 - this.s2 >= 4) {
                     var23 = (var5.getCarried().isEmpty() ? 1 : 0);
                     if (!var2) {
                        if (var23 == 0) {
                           break label340;
                        }

                        var23 = var6;
                     }

                     label328: {
                        label363: {
                           label364: {
                              if (!var2) {
                                 if (var23 <= 0) {
                                    this.Jj.player.closeContainer();
                                    this.l(a(1671, 22468));
                                    return true;
                                 }

                                 var25 = this;
                                 if (var2) {
                                    break label364;
                                 }

                                 var23 = (this.JP ? 1 : 0);
                              }

                              if (var23 == 0) {
                                 var25 = this;
                                 if (var2) {
                                    break label364;
                                 }

                                 this.JP = true;
                                 this.rh++;
                                 if (var5.getStateId() == 0) {
                                    ((com.larpclient.gw)null).C(this.f(), a(1911, -29497), new Object[]{this.WH.pos().toShortString(), 40});
                                 }
                              }

                              var26 = this;
                              if (var2) {
                                 break label363;
                              }

                              var25 = this.WU.getValue();
                           }

                           if (!(Boolean)var25) {
                              var27 = null;
                              break label328;
                           }

                           var26 = this;
                        }

                        var27 = var26.Y();
                     }

                     Item var7;
                     label367: {
                        var7 = var27;
                        a var28 = this;
                        if (!var2) {
                           if (!(Boolean)this.k.getValue()) {
                              break label367;
                           }

                           var28 = this;
                        }

                        Map var8 = var28.o();
                        int var9 = var6;

                        while (var9 < var5.slots.size()) {
                           ItemStack var10 = ((Slot)var5.slots.get(var9)).getItem();
                           if (!var2) {
                              label302:
                              if (b(var10, var7)) {
                                 boolean var29 = var8.containsKey(var10.getItem());
                                 if (!var2) {
                                    if (var29) {
                                       break label302;
                                    }

                                    var29 = this.Wk.contains(var9);
                                 }

                                 if (!var2) {
                                    if (var29) {
                                       break label302;
                                    }

                                    var29 = q(var5, 0, var6, var10);
                                 }

                                 if (var2) {
                                    return var29;
                                 }

                                 if (var29) {
                                    this.x(var5, var9);
                                    return true;
                                 }
                              }

                              var9++;
                           }

                           if (var2) {
                              break;
                           }
                        }
                     }

                     Item var13 = null;
                     int var14 = -1;
                     int var15 = 0;
                     int var11 = 0;

                     label371: {
                        label272: {
                           label372: {
                              while (true) {
                                 if (var11 < var6) {
                                    var30 = var5.slots;
                                    if (var2) {
                                       break;
                                    }

                                    ItemStack var12 = ((Slot)var5.slots.get(var11)).getItem();
                                    if (!var2) {
                                       label209:
                                       if (!var12.isEmpty()) {
                                          Object var31 = this;
                                          if (!var2) {
                                             if (this.Wk.contains(var11)) {
                                                break label209;
                                             }

                                             var31 = this.bT.getOrDefault(var12.getItem(), 0);
                                          }

                                          int var32 = (Integer)var31;
                                          if (!var2) {
                                             if (var32 <= 0) {
                                                break label209;
                                             }

                                             var32 = (q(var5, var6, var5.slots.size(), var12) ? 1 : 0);
                                          }

                                          label222: {
                                             if (!var2) {
                                                if (var32 != 0) {
                                                   break label222;
                                                }

                                                var32 = 1;
                                             }

                                             var15 = var32;
                                             if (!var2) {
                                                break label209;
                                             }
                                          }

                                          Item var33 = var13;
                                          if (!var2) {
                                             if (var13 == null) {
                                                var13 = var12.getItem();
                                             }

                                             var33 = var12.getItem();
                                          }

                                          label201:
                                          if (var33 == var13) {
                                             var32 = var14;
                                             label215:
                                             if (!var2) {
                                                if (var14 >= 0) {
                                                   var32 = var12.getCount();
                                                   if (var2) {
                                                      break label215;
                                                   }

                                                   if (!y(var32, ((Slot)var5.slots.get(var14)).getItem().getCount(), this.bT.get(var13))) {
                                                      break label201;
                                                   }
                                                }

                                                var32 = var11;
                                             }

                                             var14 = var32;
                                          }
                                       }

                                       var11++;
                                    }

                                    if (!var2) {
                                       continue;
                                    }
                                 }

                                 var23 = var14;
                                 if (!var2) {
                                    if (var14 >= 0) {
                                       var11 = this.p(var13);
                                       this.T(var5, var14);
                                       int var18 = this.p(var13) - var11;
                                       if (!var2) {
                                          if (var18 <= 0) {
                                             this.Wk.add(var14);
                                             return true;
                                          }

                                          this.JD += var18;
                                          this.bT.merge(var13, -var18, Integer::sum);
                                          this.bd.merge(var13, var18, Integer::sum);
                                       }

                                       return true;
                                    }

                                    var23 = var15;
                                 }

                                 if (var2) {
                                    break label272;
                                 }

                                 if (var23 == 0) {
                                    break label372;
                                 }

                                 var30 = this.k.getValue();
                                 break;
                              }

                              var23 = (Boolean)var30;
                              if (var2) {
                                 break label272;
                              }

                              if (var23 != 0) {
                                 var11 = var6;

                                 while (var11 < var5.slots.size()) {
                                    if (var2) {
                                       break label371;
                                    }

                                    ItemStack var19 = ((Slot)var5.slots.get(var11)).getItem();
                                    if (!var2) {
                                       label244:
                                       if (b(var19, var7)) {
                                          label378: {
                                             Object var36 = this;
                                             if (!var2) {
                                                if (this.rq.contains(var19.getItem())) {
                                                   break label244;
                                                }

                                                var37 = this;
                                                if (var2) {
                                                   break label378;
                                                }

                                                var36 = this.bT.getOrDefault(var19.getItem(), 0);
                                             }

                                             if ((Integer)var36 > 0) {
                                                break label244;
                                             }

                                             var37 = this;
                                          }

                                          boolean var38 = var37.Wk.contains(var11);
                                          if (!var2) {
                                             if (var38) {
                                                break label244;
                                             }

                                             var38 = q(var5, 0, var6, var19);
                                          }

                                          if (var2) {
                                             return var38;
                                          }

                                          if (var38) {
                                             this.x(var5, var11);
                                             return true;
                                          }
                                       }

                                       var11++;
                                    }

                                    if (var2) {
                                       break;
                                    }
                                 }
                              }
                           }

                           var23 = var15;
                        }

                        if (var23 != 0) {
                           this.Jr = true;
                        }

                        this.d(var5, var6);
                        this.Jj.player.closeContainer();
                     }

                     String var41;
                     label184: {
                        int var10001 = var15;
                        if (!var2) {
                           if (var15 != 0) {
                              var41 = a(1889, -2368);
                              break label184;
                           }

                           var10001 = this.bT.values().stream().anyMatch(var0 -> {
                              boolean var1x = bP;
                              int var10000x = var0;
                              if (!var1x) {
                                 var10000x = var10000x > 0 ? 1 : 0;
                              }

                              return (var10000x != 0);
                           });
                        }

                        var41 = var10001 != 0 ? a(1967, 26080) : a(1983, -23811);
                     }

                     this.l(var41);
                     return true;
                  }
               }

               var23 = 1;
            }

            return (var23 != 0);
         }

         if (var2) {
            return (var3 != 0);
         }

         var10000 = var3 - this.rA;
      }

      if (var10000 <= 60) {
         this.h(a(1741, 4364));
         return true;
      } else {
         this.l(a(1605, 8601));
         return false;
      }
   }

   private boolean e(AbstractContainerMenu var1, int var2) {
      boolean var3 = bP;
      int var10000 = var2;
      if (!var3) {
         if (var2 - this.s < 6) {
            return false;
         }

         var10000 = var1.getStateId();
      }

      if (var3) {
         return (var10000 != 0);
      } else if (var10000 != 0) {
         return true;
      } else {
         return (boolean)(var3 ? (var2 != 0) : var2 - this.s >= 40);
      }
   }

   private static boolean b(ItemStack var0, Item var1) {
      boolean var2 = bP;
      ItemStack var10000 = var0;
      if (!var2) {
         if (var0.isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      if (!var2) {
         if (!(var10000.getItem() instanceof BlockItem)) {
            return false;
         }

         var10000 = var0;
      }

      if (!var2) {
         if (C(var10000)) {
            return false;
         }

         var10000 = var0;
      }

      if (!var2) {
         if (!var10000.getComponentsPatch().isEmpty()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var3 = var10000.is(var1);
      return var2 ? var3 : !var3;
   }

   private void x(AbstractContainerMenu var1, int var2) {
      Item var3 = ((Slot)var1.slots.get(var2)).getItem().getItem();
      int var4 = this.p(var3);
      this.T(var1, var2);
      this.si = this.si + Math.max(0, var4 - this.p(var3));
      this.Wk.add(var2);
   }

   private void d(AbstractContainerMenu var1, int var2) {
      boolean var10000 = bP;
      HashMap var4 = new HashMap();
      boolean var3 = var10000;
      int var5 = 0;

      while (true) {
         if (var5 < var2) {
            if (var3) {
               break;
            }

            ItemStack var6 = ((Slot)var1.slots.get(var5)).getItem();
            if (!var3) {
               if (!var6.isEmpty() && !var3 && !this.Wk.contains(var5)) {
                  var4.merge(var6.getItem(), var6.getCount(), Integer::sum);
               }

               var5++;
            }

            if (!var3) {
               continue;
            }
         }

         this.r7.put(this.WH, var4);
         break;
      }

      i var7 = this.s(this.WH);
      if (!var3 && var7 != null) {
         this.r7.put(var7, var4);
      }
   }

   private void T(AbstractContainerMenu var1, int var2) {
      this.Jj.gameMode.handleContainerInput(var1.containerId, var2, 0, ContainerInput.QUICK_MOVE, this.Jj.player);
      this.s2 = this.Jj.player.tickCount;
   }

   private static boolean q(AbstractContainerMenu var0, int var1, int var2, ItemStack var3) {
      int var5 = var1;
      boolean var4 = bP;

      while (true) {
         if (var5 < var2) {
            ItemStack var6 = ((Slot)var0.slots.get(var5)).getItem();
            int var10000 = (var6.isEmpty() ? 1 : 0);
            if (var4) {
               return (var10000 != 0);
            }

            if (var4) {
               return (var10000 != 0);
            }

            if (var10000 != 0) {
               break;
            }

            label48: {
               ItemStack var7 = var6;
               if (!var4) {
                  if (!ItemStack.isSameItemSameComponents(var6, var3)) {
                     break label48;
                  }

                  var7 = var6;
               }

               var10000 = var7.getCount();
               if (var4) {
                  return (var10000 != 0);
               }

               if (var10000 < var6.getMaxStackSize()) {
                  break;
               }
            }

            var5++;
            if (!var4) {
               continue;
            }
         }

         return false;
      }

      return true;
   }

   private String n() {
      java.lang.String var6 = null;
      boolean var1 = bP;
      int var10000 = (this.M() ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            return "";
         }

         var10000 = 0;
      }

      int var2 = var10000;
      Iterator var3 = this.I().iterator();

      while (true) {
         if (var3.hasNext()) {
            i var4 = (i)var3.next();
            var6 = var4.dimension();
            if (var1) {
               break;
            }

            if (var6.equals(this.N())) {
               var2++;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         if (!var1) {
            if (var2 == 0) {
               var6 = a(1722, 25255);
               break;
            }

            var10000 = var2;
         }

         var6 = var10000 + (var2 == 1 ? a(1289, 18036) : a(1783, 27867)) + (this.a.getValue() ? a(1575, -20380) : a(1293, 15277));
         break;
      }

      String var5 = var6;
      a var8 = this;
      if (!var1) {
         if (!this.n) {
            return var5;
         }

         var8 = this;
      }

      return var8.sP ? var5 + " " + this.z() + "." : var5;
   }

   private String F$String() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.M()) {
            return a(1586, -14855);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.sP) {
            return this.n ? a(1964, -892) : a(1742, -12094);
         }

         var10000 = this;
      }

      String var2 = hu.n(var10000.bm);
      String var7 = var2;
      if (!var1) {
         if (var2 == null) {
            var10000 = this;
            if (!var1) {
               if (this.s1) {
                  return a(1713, -8938);
               }

               var10000 = this;
            }

            com.larpclient.loader.features.q0.a.c var3 = var10000.rC;
            com.larpclient.loader.features.q0.a.c var9 = var3;
            if (!var1) {
               if (var3 == null) {
                  return this.Jv == null ? a(2027, 11205) : a(1928, -28878);
               }

               var9 = var3;
            }

            label128: {
               boolean var10 = var9.O;
               if (!var1) {
                  if (!var9.O) {
                     return a(1729, -31949);
                  }

                  var10000 = this;
                  if (var1) {
                     break label128;
                  }

                  var10 = this.r(var3).isEmpty();
               }

               if (var10) {
                  return a(1696, 11542);
               }

               var10000 = this;
            }

            int var4 = var10000.M().size();
            int var12 = var4;
            if (!var1) {
               if (var4 != 0) {
                  label131: {
                     long var5 = System.currentTimeMillis();
                     if (!var1) {
                        if (var5 - this.rK > 10000L) {
                           this.rK = var5;
                           return "Press Stock materials again within 10 seconds to start. It checks the "
                              + var4
                              + (var4 == 1 ? a(1954, -2248) : a(1886, -30089))
                              + " for what they already hold, buys only what is still short from /ah, cheapest first, at most "
                              + com.larpclient.loader.features.q0.t.T(((Double)this.F.getValue()).longValue())
                              + " a block and "
                              + com.larpclient.loader.features.q0.t.T(((Double)this.b6.getValue()).longValue())
                              + " in all, and puts it into them.";
                        }

                        var10000 = this;
                        if (var1) {
                           break label131;
                        }

                        this.rK = 0L;
                        this.by = var5;
                        this.d();
                     }

                     if (this.n) {
                        var10000 = this;
                        if (var1) {
                           break label131;
                        }

                        if (this.sP) {
                           return "Stocking: checking " + var4 + (var4 == 1 ? a(1569, 32700) : a(1280, -14256)) + " first.";
                        }
                     }

                     this.by = 0L;
                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.W8 == null) {
                        return a(2014, 2847);
                     }

                     var10000 = this;
                  }

                  return var10000.W8 + ".";
               }

               var12 = ((Double)this.bD.getValue()).intValue();
            }

            return "Select the material chests first: look at a chest, barrel or shulker box within " + var12 + " blocks and press Select chest.";
         }

         var7 = "Turn off " + var2 + " first; one bot runs at a time.";
      }

      return var7;
   }

   private List<i> M$Listi() {
      byte var10000 = (byte)(bP ? 1 : 0);
      ArrayList var2 = new ArrayList();
      double var3 = (Double)this.bD.getValue() * (Double)this.bD.getValue();
      boolean var1 = (var10000 != 0);
      String var5 = this.N();

      for (i var7 : this.I()) {
         label35: {
            var10000 = var7.dimension().equals(var5);
            if (!var1) {
               if (var10000 == 0) {
                  break label35;
               }

               double var9;
               var10000 = (byte)((var9 = this.Jj.player.distanceToSqr(Vec3.atCenterOf(var7.pos())) - var3) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1));
            }

            if (!var1 && var10000 <= 0) {
               var2.add(var7);
            }
         }

         if (var1) {
            break;
         }
      }

      return var2;
   }

   private void s$V() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.bk) {
            this.P$V();
         }

         var10000 = this;
      }

      com.larpclient.loader.features.q0.a.c var2 = var10000.rC;
      if (!var1) {
         if (var2 != null && var2.O) {
            List var3 = this.M();
            int var4 = (var3.isEmpty() ? 1 : 0);
            if (!var1) {
               if (var4 != 0) {
                  this.U(a(1883, 9216));
                  return;
               }

               var4 = var2.Y;
            }

            if (!var1) {
               if (var4 <= 200000) {
                  this.b(var2, var2.Y);
               }

               this.sP = true;
               this.n = true;
               this.J1 = false;
               this.rV = this.Jj.level;
               this.W9 = this.Jj.player;
               this.sK.e();
               this.WQ = System.currentTimeMillis();
               this.Wh = ((com.larpclient.loader.features.q0.a.l)null).W;
               this.ru.addAll(var3);
            }

            gw.C(this.f(), a(1673, 24381), new Object[]{this.Jv.p(), var3.size(), this.bD.getValue()});
            this.c(
               "stocking " + this.Jv.p() + ": checking " + var3.size() + (var3.size() == 1 ? a(1569, 32700) : a(1280, -14256)) + " for what they hold first."
            );
            return;
         }

         this.U(a(1822, 876));
      }
   }

   private void Q(com.larpclient.loader.features.q0.a.c var1) {
      i var13 = null;
      boolean var2;
      a var9;
      label123: {
         var2 = bP;
         z var10000 = this.T;
         if (!var2) {
            if (this.T == ((com.larpclient.loader.features.q0.a.z)null).a) {
               this.u(var1);
               return;
            }

            var9 = this;
            if (var2) {
               break label123;
            }

            var10000 = this.T;
         }

         if (var10000 == ((com.larpclient.loader.features.q0.a.z)null).e) {
            this.w$V();
            return;
         }

         var9 = this;
      }

      label125: {
         l var10 = var9.Wh;
         if (!var2) {
            if (var9.Wh == ((com.larpclient.loader.features.q0.a.l)null).W) {
               i var7 = this.e(this.ru);
               if (!var2) {
                  if (var7 != null) {
                     this.y(var7);
                     return;
                  }

                  this.B(var1);
               }

               return;
            }

            var9 = this;
            if (var2) {
               break label125;
            }

            var10 = this.Wh;
         }

         if (var10 == ((com.larpclient.loader.features.q0.a.l)null).B) {
            e var3 = this.j$e();
            e var12 = var3;
            if (!var2) {
               if (var3 == ((com.larpclient.loader.features.q0.a.e)null).h) {
                  return;
               }

               var12 = var3;
            }

            if (var12 == ((com.larpclient.loader.features.q0.a.e)null).w) {
               this.J1 = true;
            }

            this.Wh = ((com.larpclient.loader.features.q0.a.l)null).q;
         }

         var9 = this;
      }

      if (!var2) {
         if (!var9.JI.isEmpty()) {
            ArrayList var6 = new ArrayList();
            Iterator var4 = this.ra.keySet().iterator();

            while (true) {
               if (var4.hasNext()) {
                  var13 = (i)var4.next();
                  if (var2) {
                     break;
                  }

                  label130: {
                     i var5 = var13;
                     Object var14 = this.bK;
                     if (!var2) {
                        if (this.bK.contains(var5)) {
                           break label130;
                        }

                        var14 = this.W1.getOrDefault(var5, 0);
                     }

                     if (!var2 && ((Integer)var14 > 0 || !var2 && !Collections.disjoint(this.ra.get(var5).keySet(), this.JI.keySet()))) {
                        var6.add(var5);
                     }
                  }

                  if (!var2) {
                     continue;
                  }
               }

               var13 = this.e(var6);
               break;
            }

            i var8 = var13;
            if (!var2) {
               if (var8 == null) {
                  this.Y(a(1814, -20637));
                  return;
               }

               this.y(var8);
            }

            return;
         }

         var9 = this;
      }

      if (!var2) {
         if (!var9.J1) {
            this.Wh = ((com.larpclient.loader.features.q0.a.l)null).B;
            return;
         }

         var9 = this;
      }

      var9.Y((String)null);
   }

   private i e(Collection<i> var1) {
      a var11 = null;
      i var3 = null;
      double var4 = Double.MAX_VALUE;
      boolean var2 = bP;
      Iterator var6 = var1.iterator();

      i var10000;
      while (true) {
         if (var6.hasNext()) {
            var10000 = (i)var6.next();
            if (var2) {
               break;
            }

            i var7;
            label48: {
               var7 = var10000;
               Set var10 = this.WX;
               if (!var2) {
                  if (this.WX.contains(var7)) {
                     continue;
                  }

                  var11 = this;
                  if (var2) {
                     break label48;
                  }

                  var10 = this.j;
               }

               if (var10.contains(var7)) {
                  continue;
               }

               var11 = this;
            }

            label31: {
               double var8 = var11.Jj.player.distanceToSqr(Vec3.atCenterOf(var7.pos()));
               if (!var2) {
                  if (!(var8 < var4)) {
                     break label31;
                  }

                  var3 = var7;
               }

               var4 = var8;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   private void y(i var1) {
      String var3;
      String var4;
      String var10001;
      Object[] var10002;
      label19: {
         boolean var10000 = bP;
         this.WH = var1;
         boolean var2 = var10000;
         this.T = ((com.larpclient.loader.features.q0.a.z)null).a;
         this.rA = this.Jj.player.tickCount;
         this.JD = this.si = 0;
         this.Wk.clear();
         this.JQ = false;
         this.b4.X();
         this.Je = List.of();
         com.larpclient.rj.A(this.bm);
         var3 = this.f();
         var10001 = a(1939, 25102);
         var10002 = new Object[]{var1.pos().toShortString(), null};
         a var10005 = this;
         if (!var2) {
            if (this.Wh == ((com.larpclient.loader.features.q0.a.l)null).W) {
               var4 = a(1765, 19661);
               break label19;
            }

            var10005 = this;
         }

         var4 = "put " + r(var10005.JI) + " blocks in";
      }

      var10002[1] = var4;
      gw.C(var3, var10001, var10002);
      this.h((this.Wh == ((com.larpclient.loader.features.q0.a.l)null).W ? a(1926, -11545) : a(1721, 18722)) + var1.pos().toShortString());
   }

   private void H(String var1) {
      a var4 = null;
      boolean var2;
      i var3;
      String var5;
      String var10000;
      String var10001;
      Object[] var10002;
      label43: {
         var3 = this.WH;
         var2 = bP;
         var10000 = this.f();
         var10001 = a(1815, -25645);
         var10002 = new Object[2];
         i var10005 = var3;
         if (!var2) {
            if (var3 == null) {
               var5 = "?";
               break label43;
            }

            var10005 = var3;
         }

         var5 = var10005.pos().toShortString();
      }

      var10002[0] = var5;
      var10002[1] = var1;
      gw.C(var10000, var10001, var10002);
      if (!var2) {
         label35: {
            if (var3 != null) {
               var4 = this;
               if (!var2) {
                  if (this.Wh == ((com.larpclient.loader.features.q0.a.l)null).W) {
                     this.ru.remove(var3);
                  }

                  var4 = this;
               }

               if (var2) {
                  break label35;
               }

               if (!var4.JQ) {
                  var4 = this;
                  if (var2) {
                     break label35;
                  }

                  if (this.WX.add(var3)) {
                     this.c("could not use the chest at " + var3.pos().toShortString() + ": " + var1 + "; going on without it.");
                  }
               }
            }

            this.T = null;
            this.WH = null;
            this.b4.X();
            var4 = this;
         }

         com.larpclient.rj.A(var4.bm);
      }
   }

   private boolean N$Z() {

      boolean var10001 = false;
      a var24 = null;
      a var25 = null;
      int var2 = this.Jj.player.tickCount;
      boolean var1 = bP;
      this.t();
      Screen var3 = this.Jj.gui.screen();
      AbstractContainerMenu var4 = this.Jj.player.containerMenu;
      int var10000 = (var3 instanceof AbstractContainerScreen ? 1 : 0);
      if (!var1) {
         if (var10000 != 0 && var4 != this.Jj.player.inventoryMenu) {
            label221: {
               var10000 = this.s;
               if (!var1) {
                  if (this.s == -1000000000) {
                     this.s = var2;
                  }

                  var10000 = var2;
                  if (var1) {
                     break label221;
                  }

                  var10000 = var2 - this.rA;
               }

               if (var10000 > 400) {
                  this.Jj.player.closeContainer();
                  this.l(a(1590, -12541));
                  return true;
               }

               var10000 = (this.e(var4, var2) ? 1 : 0);
            }

            if (!var1) {
               if (var10000 != 0) {
                  if (var1) {
                     return (var2 != 0);
                  }

                  label194:
                  if (var2 - this.s2 >= 4) {
                     AbstractContainerMenu var20 = var4;
                     if (!var1) {
                        if (!var4.getCarried().isEmpty()) {
                           break label194;
                        }

                        var20 = var4;
                     }

                     int var5 = var20.slots.size() - 36;
                     if (!var1) {
                        if (var5 > 0) {
                           i var6;
                           label226: {
                              var6 = this.WH;
                              if (!var1) {
                                 if (this.Wh != ((com.larpclient.loader.features.q0.a.l)null).q) {
                                    break label226;
                                 }

                                 this.h("Putting materials into the chest at " + var6.pos().toShortString());
                              }

                              int var7 = var5;

                              while (var7 < var4.slots.size()) {
                                 ItemStack var8 = ((Slot)var4.slots.get(var7)).getItem();
                                 if (var1) {
                                    break label226;
                                 }

                                 if (!var1) {
                                    label165:
                                    if (!var8.isEmpty()) {
                                       var10000 = this.JI.getOrDefault(var8.getItem(), 0);
                                       if (!var1) {
                                          if (var10000 <= 0) {
                                             break label165;
                                          }

                                          var10000 = (var8.getComponentsPatch().isEmpty() ? 1 : 0);
                                       }

                                       if (!var1) {
                                          if (var10000 == 0) {
                                             break label165;
                                          }

                                          var10000 = (q(var4, 0, var5, var8) ? 1 : 0);
                                       }

                                       if (var10000 != 0) {
                                          Item var9;
                                          int var10;
                                          label107: {
                                             label106: {
                                                var9 = var8.getItem();
                                                var10 = var8.getCount();
                                                this.T(var4, var7);
                                                int var11 = this.JI.get(var9) - var10;
                                                if (!var1) {
                                                   if (var11 <= 0) {
                                                      break label106;
                                                   }

                                                   this.JI.put(var9, var11);
                                                }

                                                if (!var1) {
                                                   break label107;
                                                }
                                             }

                                             this.JI.remove(var9);
                                          }

                                          this.rl.merge(var9, var10, Integer::sum);
                                          this.JQ = true;
                                          return true;
                                       }
                                    }

                                    var7++;
                                 }

                                 if (var1) {
                                    break;
                                 }
                              }

                              a var22 = this;
                              if (!var1) {
                                 if (this.JI.isEmpty()) {
                                    break label226;
                                 }

                                 var22 = this;
                              }

                              var22.bK.add(var6);
                           }

                           HashMap var12 = new HashMap();
                           int var13 = 0;
                           int var14 = 0;

                           label142: {
                              while (true) {
                                 if (var14 < var5) {
                                    if (var1) {
                                       break;
                                    }

                                    label231: {
                                       ItemStack var16 = ((Slot)var4.slots.get(var14)).getItem();
                                       ItemStack var23 = var16;
                                       if (!var1) {
                                          if (var16.isEmpty()) {
                                             var13++;
                                             if (!var1) {
                                                break label231;
                                             }
                                          }

                                          var23 = var16;
                                       }

                                       if (!var1 && var23.getComponentsPatch().isEmpty()) {
                                          var12.merge(var16.getItem(), var16.getCount(), Integer::sum);
                                       }
                                    }

                                    var14++;
                                    if (!var1) {
                                       continue;
                                    }
                                 }

                                 var24 = this;
                                 if (var1) {
                                    break label142;
                                 }

                                 if (!this.ra.containsKey(var6)) {
                                    ((com.larpclient.gw)null).C(this.f(), a(1561, 15227), new Object[]{var6.pos().toShortString(), var12.size(), var13, var5});
                                 }

                                 this.ra.put(var6, var12);
                                 this.W1.put(var6, var13);
                                 break;
                              }

                              var24 = this;
                           }

                           String var26;
                           label119: {
                              label232: {
                                 i var15 = var24.s(var6);
                                 if (!var1) {
                                    if (var15 != null) {
                                       this.j.add(var15);
                                       this.ru.remove(var15);
                                       this.ra.remove(var15);
                                       this.W1.remove(var15);
                                    }

                                    var25 = this;
                                    var10001 = true;
                                    if (var1) {
                                       break label232;
                                    }

                                    this.JQ = true;
                                    this.Jj.player.closeContainer();
                                 }

                                 var25 = this;
                                 if (this.Wh == ((com.larpclient.loader.features.q0.a.l)null).W) {
                                    var26 = a(1757, -5974);
                                    break label119;
                                 }

                                 var10001 = this.JI.isEmpty();
                              }

                              var26 = var10001 ? a(1540, -6157) : a(1595, -29189);
                           }

                           var25.l(var26);
                           return true;
                        }

                        this.Jj.player.closeContainer();
                        this.l(a(2006, 11422));
                     }

                     return true;
                  }
               }

               var10000 = 1;
            }

            return (var10000 != 0);
         }

         if (var1) {
            return (var2 != 0);
         }

         var10000 = var2 - this.rA;
      }

      if (var10000 <= 60) {
         this.h(a(2007, 31390));
         return true;
      } else {
         this.l(a(1605, 8601));
         return false;
      }
   }

   private i s(i var1) {
      boolean var10000 = bP;
      BlockState var3 = this.Jj.level.getBlockState(var1.pos());
      boolean var2 = var10000;
      BlockState var5 = var3;
      if (!var2) {
         if (!(var3.getBlock() instanceof ChestBlock)) {
            return null;
         }

         var5 = var3;
      }

      if (var5.getValue(ChestBlock.TYPE) != ChestType.SINGLE) {
         BlockPos var4 = var1.pos().relative(((net.minecraft.world.level.block.ChestBlock)null).getConnectedDirection(var3));
         return new i(var1.dimension(), var4.getX(), var4.getY(), var4.getZ());
      } else {
         return null;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void B(com.larpclient.loader.features.q0.a.c var1) {
      java.lang.Object var21 = null;
      LinkedHashMap var11 = null;
      Iterator var20 = null;
      Integer var22 = null;
      int var3 = 0;
      boolean var2 = bP;
      Iterator var4 = this.ra.keySet().iterator();

      a var10000;
      while (true) {
         if (var4.hasNext()) {
            i var5 = (i)var4.next();
            var10000 = this;
            if (var2) {
               break;
            }

            if (!this.j.contains(var5)) {
               var3++;
            }

            if (!var2) {
               continue;
            }
         }

         if (var3 != 0) {
            label110: {
               var11 = new LinkedHashMap<>(this.r(var1));
               var10000 = this;
               if (!var2) {
                  if (!(Boolean)this.WU.getValue()) {
                     var19 = null;
                     break label110;
                  }

                  var10000 = this;
               }

               var19 = var10000.Y();
            }

            Item var12 = var19;
            if (!var2 && var12 != null) {
               var11.merge(var12, 32, Integer::sum);
            }

            HashMap var6 = new HashMap();
            Iterator var7 = this.ra.values().iterator();

            while (true) {
               if (var7.hasNext()) {
                  var20 = var7;
                  if (var2) {
                     break;
                  }

                  Map var8 = (Map)var7.next();
                  var8.forEach((var1x, var2x) -> var6.merge(var1x, var2x, Integer::sum));
                  if (!var2) {
                     continue;
                  }
               }

               var20 = var11.keySet().iterator();
               break;
            }

            var7 = var20;

            label88: {
               label87: {
                  while (true) {
                     if (var7.hasNext()) {
                        var21 = var7.next();
                        if (var2) {
                           break;
                        }

                        Item var15 = (Item)var21;
                        var6.merge(var15, this.p(var15), Integer::sum);
                        if (!var2) {
                           continue;
                        }
                     }

                     this.W4.putAll(O(var11, var6));
                     this.W0 = 0;
                     var7 = this.W1.values().iterator();
                     if (!var7.hasNext()) {
                        break label87;
                     }

                     var21 = var7.next();
                     break;
                  }

                  while (true) {
                     var22 = (Integer)var21;
                     if (var2) {
                        break label88;
                     }

                     int var16 = var22;
                     this.W0 += var16;
                     if (var2 || !var7.hasNext()) {
                        break;
                     }

                     var21 = var7.next();
                  }
               }

               var22 = r(var11);
            }

            int var14 = var22;
            int var17 = var14 - r(this.W4);
            gw.C(this.f(), a(1612, -16154), new Object[]{var3, var17, var14, this.W0, this.W4});
            this.c(
               "checked "
                  + var3
                  + (var3 == 1 ? a(1569, 32700) : a(1280, -14256))
                  + ": with your inventory they hold "
                  + var17
                  + " of the "
                  + var14
                  + " blocks the build still needs."
            );
            var10000 = this;
            if (!var2) {
               if (this.W4.isEmpty()) {
                  this.Y(a(1847, -29510));
                  return;
               }

               var10000 = this;
            }

            Iterator var9 = var10000.W4.entrySet().iterator();

            while (true) {
               if (var9.hasNext()) {
                  Entry var10 = (Entry)var9.next();
                  if (var2) {
                     break;
                  }

                  this.c("  to buy: " + var10.getValue() + " " + R((Item)var10.getKey()));
                  if (!var2) {
                     continue;
                  }
               }

               this.Wh = ((com.larpclient.loader.features.q0.a.l)null).B;
               break;
            }

            return;
         }

         var10000 = this;
         break;
      }

      var10000.U(a(1666, 18187));
   }

   public static Map<Item, Integer> O(Map<Item, Integer> var0, Map<Item, Integer> var1) {
      boolean var10000 = bP;
      LinkedHashMap var3 = new LinkedHashMap();
      boolean var2 = var10000;

      for (Entry var5 : var0.entrySet()) {
         int var6 = (Integer)var5.getValue() - var1.getOrDefault(var5.getKey(), 0);
         if (var6 > 0) {
            var3.put((Item)var5.getKey(), var6);
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   public static int r(Map<Item, Integer> var0) {
      int var10000 = (bP ? 1 : 0);
      int var2 = 0;
      Iterator var3 = var0.values().iterator();
      boolean var1 = (var10000 != 0);

      while (true) {
         if (var3.hasNext()) {
            int var4 = (Integer)var3.next();
            var10000 = var2;
            if (var1) {
               break;
            }

            var2 += var4;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private e j$e() {
      a var12 = null;
      boolean var1 = bP;
      Object var10000 = this;
      if (!var1) {
         if (this.sO) {
            return ((com.larpclient.loader.features.q0.a.e)null).w;
         }

         var10000 = this.b6.getValue();
      }

      long var2 = ((Double)var10000).longValue() - this.bG;
      if (!var1) {
         if (var2 > 0L) {
            Iterator var4 = this.W4.entrySet().iterator();

            Entry var5;
            Item var6;
            while (true) {
               if (!var4.hasNext()) {
                  return ((com.larpclient.loader.features.q0.a.e)null).w;
               }

               var5 = (Entry)var4.next();
               var6 = (Item)var5.getKey();
               int var11 = (Integer)var5.getValue();
               if (!var1) {
                  if (var11 <= 0) {
                     continue;
                  }

                  var12 = this;
                  if (var1) {
                     break;
                  }

                  var11 = (this.ro.contains(var6) ? 1 : 0);
               }

               if (var11 == 0) {
                  var12 = this;
                  break;
               }
            }

            int var13 = var12.W0;
            if (!var1) {
               if (var12.W0 <= 0) {
                  this.o(a(2005, 31048));
                  return ((com.larpclient.loader.features.q0.a.e)null).w;
               }

               var13 = new ItemStack(var6).getMaxStackSize();
            }

            int var7 = var13;
            int var8 = Math.min((Integer)var5.getValue(), this.W0 * var7);
            int var9 = this.Q(var6);
            var13 = var9;
            int var10001 = var8;
            if (!var1) {
               if (var9 < Math.min(var8, var7)) {
                  a var15 = this;
                  if (!var1) {
                     if (!this.JI.isEmpty()) {
                        return ((com.larpclient.loader.features.q0.a.e)null).F;
                     }

                     var15 = this;
                  }

                  var15.o("no free inventory room to buy " + R(var6) + " into; empty a few slots");
                  return ((com.larpclient.loader.features.q0.a.e)null).w;
               }

               var13 = var8;
               var10001 = var9;
            }

            var8 = Math.min(var13, var10001);
            this.bR = var6;
            this.bn = 0;
            this.b4.X();
            this.Je = List.of();
            com.larpclient.rj.A(this.bm);
            this.bz.L(var6, var8, ((Double)this.F.getValue()).longValue(), ((Double)this.so.getValue()).longValue(), var2);
            this.c(
               "buying "
                  + var8
                  + " "
                  + R(var6)
                  + " from /ah, cheapest first: at most "
                  + com.larpclient.loader.features.q0.t.T(((Double)this.F.getValue()).longValue())
                  + " a block, "
                  + com.larpclient.loader.features.q0.t.T(((Double)this.so.getValue()).longValue())
                  + " a listing, "
                  + com.larpclient.loader.features.q0.t.T(var2)
                  + " left to spend."
            );
            return ((com.larpclient.loader.features.q0.a.e)null).h;
         }

         this.o(a(1746, -26374));
      }

      return ((com.larpclient.loader.features.q0.a.e)null).w;
   }

   private int Q(Item var1) {
      int var10000 = (bP ? 1 : 0);
      int var3 = new ItemStack(var1).getMaxStackSize();
      int var4 = 0;
      Inventory var5 = this.Jj.player.getInventory();
      boolean var2 = (var10000 != 0);
      int var6 = 0;

      while (true) {
         if (var6 < 36) {
            label46: {
               ItemStack var7 = var5.getItem(var6);
               ItemStack var8 = var7;
               if (!var2) {
                  var10000 = (var7.isEmpty() ? 1 : 0);
                  if (var2) {
                     break;
                  }

                  if (var10000 != 0) {
                     var4 += var3;
                     if (!var2) {
                        break label46;
                     }
                  }

                  var8 = var7;
               }

               if (!var2) {
                  if (!var8.is(var1)) {
                     break label46;
                  }

                  var8 = var7;
               }

               var10000 = (var8.getComponentsPatch().isEmpty() ? 1 : 0);
               if (!var2) {
                  if (var10000 == 0) {
                     break label46;
                  }

                  var10000 = var4 + Math.max(0, var3 - var7.getCount());
               }

               var4 = var10000;
            }

            var6++;
            if (!var2) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   private void H(Item var1, int var2, long var3, String var5) {
      boolean var6 = bP;
      if (var1 != null) {
         label55: {
            int var10000 = var2;
            if (!var6) {
               if (var2 <= 0) {
                  break label55;
               }

               var10000 = new ItemStack(var1).getMaxStackSize();
            }

            int var7;
            label43: {
               label42: {
                  var7 = var10000;
                  int var8 = this.W4.getOrDefault(var1, 0) - var2;
                  if (!var6) {
                     if (var8 <= 0) {
                        break label42;
                     }

                     this.W4.put(var1, var8);
                  }

                  if (!var6) {
                     break label43;
                  }
               }

               this.W4.remove(var1);
            }

            this.JI.merge(var1, var2, Integer::sum);
            this.Jm.merge(var1, var2, Integer::sum);
            this.W0 -= (var2 + var7 - 1) / var7;
            if (!var6) {
               return;
            }
         }

         String var10002;
         this.JC.put(var1, var3);
         var10002 = var5;
         label31:
         if (!var6) {
            if (var5 != null) {
               var10002 = var5;
               if (var6) {
                  break label31;
               }

               if (!var5.isEmpty()) {
                  var10002 = var5;
                  break label31;
               }
            }

            var10002 = a(1813, -22202);
         }

         this.WA.put(var1, var10002);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void Y(String var1) {
      java.lang.Object var12 = null;
      java.lang.String var15 = null;
      com.larpclient.t var16 = null;
      java.lang.String var17 = null;
      boolean var10000 = bP;
      String var3 = hu.s(System.currentTimeMillis() - this.WQ);
      boolean var2 = var10000;
      StringBuilder var4 = new StringBuilder(a(1809, -21082)).append(var3);
      if (!var2) {
         if (var1 != null) {
            var4.append(a(1578, 744)).append(var1).append(')');
         }

         var4.append(a(2019, -29943))
            .append(r(this.Jm))
            .append(a(1958, 11337))
            .append(com.larpclient.loader.features.q0.t.T(this.bG))
            .append(a(1685, -19660))
            .append(r(this.rl))
            .append(a(1648, -3072));
         this.c(var4 + ".");
      }

      Iterator var5 = this.Jm.entrySet().iterator();

      label129: {
         label128: {
            while (true) {
               if (var5.hasNext()) {
                  var12 = var5.next();
                  if (var2) {
                     break;
                  }

                  Entry var6 = (Entry)var12;
                  this.c("  bought " + var6.getValue() + " " + R((Item)var6.getKey()) + ", put away " + this.rl.getOrDefault(var6.getKey(), 0));
                  if (!var2) {
                     continue;
                  }
               }

               a var13 = this;
               if (!var2) {
                  label111:
                  if (!this.JI.isEmpty()) {
                     ArrayList var8 = new ArrayList();

                     for (Entry var7 : this.JI.entrySet()) {
                        if (var2) {
                           break label111;
                        }

                        var8.add(var7.getValue() + " " + R((Item)var7.getKey()));
                        if (var2) {
                           break;
                        }
                     }

                     this.c("  still in your inventory, no chest had room: " + String.join(a(1931, -6983), var8));
                  }

                  var13 = this;
               }

               var5 = var13.W4.entrySet().iterator();
               if (!var5.hasNext()) {
                  break label128;
               }

               var12 = var5.next();
               break;
            }

            while (true) {
               Entry var10 = (Entry)var12;
               if (var2) {
                  break label129;
               }

               label138: {
                  a var14 = this;
                  if (!var2) {
                     if (this.WA.containsKey(var10.getKey())) {
                        var15 = this.WA.get(var10.getKey());
                        break label138;
                     }

                     var14 = this;
                  }

                  if (!var2) {
                     if (var14.sO) {
                        var15 = a(1992, -23858);
                        break label138;
                     }

                     var14 = this;
                  }

                  if (!var2) {
                     if (var14.bG >= ((Double)this.b6.getValue()).longValue()) {
                        var15 = a(1593, -5968);
                        break label138;
                     }

                     var14 = this;
                  }

                  var15 = var14.W0 <= 0 ? a(1863, 12651) : a(1802, -16123);
               }

               String var11 = var15;
               this.c("  still short: " + var10.getValue() + " " + R((Item)var10.getKey()) + " (" + var11 + ")");
               if (var2 || !var5.hasNext()) {
                  break;
               }

               var12 = var5.next();
            }
         }

         gw.C(this.f(), a(1562, -12582), new Object[]{var4, this.W4, this.WA});
      }

      String var19;
      int var10001;
      int var10002;
      label72: {
         var10001 = r(this.Jm);
         var10002 = r(this.rl);
         Map var10003 = this.W4;
         if (!var2) {
            if (this.W4.isEmpty()) {
               var19 = "";
               break label72;
            }

            var10003 = this.W4;
         }

         var19 = ", " + r(var10003) + " still short";
      }

      label66: {
         this.W8 = "Last stocking: bought " + var10001 + ", put away " + var10002 + var19;
         var16 = com.larpclient.t.i();
         var17 = a(1676, 31884);
         var10002 = r(this.rl);
         a var20 = this;
         if (!var2) {
            if (this.W4.isEmpty()) {
               var19 = "";
               break label66;
            }

            var20 = this;
         }

         var19 = ", " + r(var20.W4) + " still short";
      }

      var16.p(var17, "Stocking done: " + var10002 + " blocks put away" + var19, this.W4.isEmpty() ? com.larpclient.t.c.O : com.larpclient.t.c.m, 8000L);
      this.sP = false;
      this.z();
   }

   private String z$String() {
      String var3;
      label17: {
         boolean var1 = bP;
         a var10000 = this;
         if (!var1) {
            if (this.Wh == ((com.larpclient.loader.features.q0.a.l)null).W) {
               var3 = a(1810, 13635);
               break label17;
            }

            var10000 = this;
         }

         var3 = var10000.Wh == ((com.larpclient.loader.features.q0.a.l)null).B ? a(1960, 6686) : a(1583, -20625);
      }

      String var2 = var3;
      return "Stocking, "
         + var2
         + ": bought "
         + r(this.Jm)
         + " for "
         + com.larpclient.loader.features.q0.t.T(this.bG)
         + ", "
         + r(this.rl)
         + " put away, "
         + hu.s(System.currentTimeMillis() - this.WQ);
   }

   private Path M$Path() {
      return com.larpclient.s4.e().resolve(zm.u(((String)this.WB.getValue()).trim()));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void i$V(com.larpclient.loader.features.q0.a.c var1) {
      boolean var2;
      a var12;
      label69: {
         boolean var10000 = bP;
         this.sl = var1;
         this.sU = null;
         var2 = var10000;
         Object var11 = this;
         if (!var2) {
            this.rL = null;
            if (var1 == null) {
               return;
            }

            var12 = this;
            if (var2) {
               break label69;
            }

            var11 = this.WB.getValue();
         }

         if (((String)var11).isBlank()) {
            return;
         }

         try {
            var12 = this;
         } catch (IOException var9) {
            this.rL = var9.getMessage();
            gw.C(this.f(), a(1645, 31756), new Object[]{var9.toString()});
            return;
         }
      }

      List var3;
      try {
         var3 = zm.y(var12.M());
         if (var3.isEmpty()) {
            return;
         }
      } catch (IOException var10) {
         this.rL = var10.getMessage();
         gw.C(this.f(), a(1645, 31756), new Object[]{var10.toString()});
         return;
      }

      try {
         ArrayList var4 = new ArrayList();

         for (int[] var6 : var3) {
            if (var2) {
               return;
            }

            int var7 = var1.C(var6[0], var6[1], var6[2]);
            if (!var2 && var7 >= 0) {
               var4.add(var7);
            }

            if (var2) {
               break;
            }
         }

         this.sU = var4.stream().mapToInt(Integer::intValue).toArray();
         gw.C(this.f(), a(2004, -15420), new Object[]{((String)this.WB.getValue()).trim(), this.sU.length, var3.size() - this.sU.length});
      } catch (IOException var8) {
         this.rL = var8.getMessage();
         gw.C(this.f(), a(1645, 31756), new Object[]{var8.toString()});
      }
   }

   private String O() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.M()) {
            return a(1586, -14855);
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.sP) {
            return a(1952, 29151);
         }

         var10000 = this;
      }

      com.larpclient.loader.features.q0.a.c var2 = var10000.rC;
      if (var2 == null) {
         return this.Jv == null ? a(2027, 11205) : a(1763, -25724);
      }

      int var5 = (this.s1 ? 1 : 0);
      if (!var1) {
         if (this.s1) {
            return "Already recording: " + this.bv.size() + " blocks so far.";
         }

         var5 = var2.Y;
      }

      if (!var1) {
         if (var5 > 200000) {
            return "This schematic is too big to record (" + var2.Y + " blocks).";
         }

         this.c = new BitSet(var2.Y);
         var5 = 0;
      }

      int var3 = var5;

      while (true) {
         if (var3 < var2.Y) {
            BlockState var4 = var2.t(var3);
            if (var1) {
               break;
            }

            if (!var1) {
               label68:
               if (var4 != null) {
                  var10000 = this;
                  if (!var1) {
                     if (!this.Jj.level.getBlockState(var2.u(var3)).is(var4.getBlock())) {
                        break label68;
                     }

                     var10000 = this;
                  }

                  var10000.c.set(var3);
               }

               var3++;
            }

            if (!var1) {
               continue;
            }
         }

         this.bv.clear();
         this.t.clear();
         this.s1 = true;
         gw.C(this.f(), a(1876, 28138), new Object[]{this.Jv.p(), this.c.cardinality(), var2.Y});
         break;
      }

      return "Recording: place the blocks of " + this.Jv.p() + " in the order you want them built, then press Stop and save the recording.";
   }

   private void W(com.larpclient.loader.features.q0.a.c var1) {
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (!this.s1) {
            return;
         }

         var10000 = this;
      }

      BlockPos var3 = var10000.Jj.player.blockPosition();
      MutableBlockPos var4 = new MutableBlockPos();
      int var5 = Math.max(var1.z, var3.getX() - 8);

      label91:
      while (true) {
         int var9 = var5;
         int var10001 = Math.min(var1.W, var3.getX() + 8);

         label89:
         while (var9 <= var10001) {
            com.larpclient.loader.features.q0.a.c var10 = var1;

            label86:
            while (true) {
               int var6 = Math.max(var10.S, var3.getY() - 8);

               while (true) {
                  if (var6 > Math.min(var1.L, var3.getY() + 8)) {
                     break label86;
                  }

                  var9 = var1.T;
                  var10001 = var3.getZ();
                  if (var2) {
                     continue label89;
                  }

                  int var7 = Math.max(var9, var10001 - 8);

                  while (var7 <= Math.min(var1.q, var3.getZ() + 8)) {
                     var10 = var1;
                     if (var2) {
                        continue label86;
                     }

                     int var8 = var1.Z(var5, var6, var7);
                     if (!var2) {
                        label65:
                        if (var8 >= 0) {
                           var10000 = this;
                           if (!var2) {
                              if (this.t.contains(var8)) {
                                 break label65;
                              }

                              var10000 = this;
                           }

                           label62:
                           if (!var10000.c.get(var8)) {
                              label99: {
                                 BlockState var12 = var1.t(var8);
                                 if (!var2) {
                                    if (var12 == null) {
                                       break label62;
                                    }

                                    var10000 = this;
                                    if (var2) {
                                       break label99;
                                    }

                                    var12 = this.Jj.level.getBlockState(var4.set(var5, var6, var7));
                                 }

                                 if (!var12.is(var1.t(var8).getBlock())) {
                                    break label62;
                                 }

                                 this.bv.add(var8);
                                 var10000 = this;
                              }

                              var10000.t.add(var8);
                           }
                        }

                        var7++;
                     }

                     if (var2) {
                        break;
                     }
                  }

                  var6++;
                  if (var2) {
                     break label86;
                  }
               }
            }

            var5++;
            if (var2) {
               return;
            }
            continue label91;
         }

         return;
      }
   }

   private void R(String var1) {
      this.s1 = false;
      gw.C(this.f(), a(1770, -1388), new Object[]{var1, this.bv.size()});
      this.c("the Build Recorder stopped without saving: " + var1 + ".");
      this.bv.clear();
      this.t.clear();
   }

   private String h() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.s1) {
            return a(2016, -10644);
         }

         var10000 = this;
      }

      com.larpclient.loader.features.q0.a.c var2 = var10000.rC;
      var10000 = this;
      label43:
      if (!var1) {
         this.s1 = false;
         if (var2 != null) {
            var10000 = this;
            if (var1) {
               break label43;
            }

            if (!this.bv.isEmpty()) {
               ArrayList var3 = new ArrayList();

               for (int var5 : this.bv) {
                  var3.add(new int[]{var2.R.F(var5), var2.R.Q(var5), var2.R.C(var5)});
                  if (var1) {
                     break;
                  }
               }

               Path var7 = this.M$Path();

               try {
                  zm.d(var7, var2.R.p(), var3);
               } catch (IOException var6) {
                  return "Could not save the recording: " + var6.getMessage();
               }

               int var8 = var3.size();
               this.bv.clear();
               this.t.clear();
               this.i$V(var2);
               gw.C(this.f(), a(1920, -7302), new Object[]{var8, var7.getFileName()});
               return "Saved the order of " + var8 + " blocks to " + var7.getFileName() + ". Follow Recording builds in this order.";
            }
         }

         this.bv.clear();
         var10000 = this;
      }

      var10000.t.clear();
      return a(1714, -22947);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private String u() {
      boolean var1;
      a var5;
      label40: {
         var1 = bP;
         Object var10000 = this;
         if (!var1) {
            if (this.s1) {
               this.R(a(1838, -7813));
            }

            var5 = this;
            if (var1) {
               break label40;
            }

            var10000 = this.WB.getValue();
         }

         if (((String)var10000).isBlank()) {
            return a(1320, 3999);
         }

         try {
            var5 = this;
         } catch (IOException var3) {
            return "Could not delete the recording: " + var3.getMessage();
         }
      }

      try {
         boolean var2 = Files.deleteIfExists(var5.M$Path());
         Object var6 = this;
         if (!var1) {
            this.i$V(this.rC);
            if (!var2) {
               return a(1835, 14931);
            }

            var6 = this.WB.getValue();
         }

         return "Deleted the recorded order of " + ((String)var6).trim() + ".";
      } catch (IOException var4) {
         return "Could not delete the recording: " + var4.getMessage();
      }
   }

   private String V() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.s1) {
            return " Recording the build order: " + this.bv.size() + " blocks so far.";
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.rL != null) {
            return " Its recording could not be read: " + this.rL + ".";
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.sU == null) {
            return "";
         }

         var10000 = this;
      }

      int[] var2 = var10000.sU;
      if (!var1) {
         if (var10000.sU.length <= 0) {
            return "";
         }

         var2 = this.sU;
      }

      return " Recorded order: " + var2.length + " blocks" + (this.JH.getValue() ? a(1785, 6295) : a(1592, 7418));
   }

   private boolean N(com.larpclient.loader.features.q0.a.c var1) {
      a var21 = null;
      int var23 = 0;
      boolean var2 = bP;
      Object var10000 = this;
      if (!var2) {
         if (this.sO) {
            return false;
         }

         var10000 = this.b6.getValue();
      }

      long var3 = ((Double)var10000).longValue() - this.bG;
      if (!var2) {
         if (var3 > 0L) {
            Item var5;
            int var6;
            label125: {
               var5 = null;
               var6 = 0;
               a var17 = this;
               if (!var2) {
                  if (this.bO <= 0) {
                     var18 = null;
                     break label125;
                  }

                  var17 = this;
               }

               var18 = var17.Y();
            }

            Item var7;
            label119: {
               var7 = var18;
               a var19 = this;
               if (!var2) {
                  if (!(Boolean)this.a.getValue()) {
                     var20 = List.of();
                     break label119;
                  }

                  var19 = this;
               }

               var20 = var19.L();
            }

            label134: {
               List var8;
               label112: {
                  var8 = var20;
                  if (var7 != null) {
                     var21 = this;
                     if (var2) {
                        break label112;
                     }

                     if (!this.ro.contains(var7)) {
                        var21 = this;
                        if (var2) {
                           break label112;
                        }

                        if (this.p(var7) + this.V(var7) < 32) {
                           var21 = this;
                           if (var2) {
                              break label112;
                           }

                           if (!this.q(var7, var8, this.sS)) {
                              var5 = var7;
                              var6 = 32 - this.p(var7) - this.V(var7);
                              break label134;
                           }
                        }
                     }
                  }

                  var21 = this;
               }

               for (Entry var10 : var21.r(var1).entrySet()) {
                  Item var11 = (Item)var10.getKey();
                  var10000 = this;
                  if (!var2) {
                     if (this.ro.contains(var11)) {
                        continue;
                     }

                     var10000 = this;
                  }

                  if (!var2) {
                     if (!((a)var10000).x.containsKey(var11)) {
                        continue;
                     }

                     var10000 = this;
                  }

                  if (!var2) {
                     if (((a)var10000).q(var11, var8, this.sS)) {
                        continue;
                     }

                     var10000 = var10.getValue();
                  }

                  int var12 = (Integer)var10000 - this.p(var11) - this.V(var11);
                  if (var12 > 0) {
                     var5 = var11;
                     var6 = var12;
                     break;
                  }
               }
            }

            if (var5 == null) {
               return false;
            }

            int var10001;
            int var14 = this.Q(var5);
            int var15 = new ItemStack(var5).getMaxStackSize();
            var23 = var14;
            var10001 = var6;
            label78:
            if (!var2) {
               if (var14 < Math.min(var6, var15)) {
                  var23 = 1;
                  var10001 = Math.min(var6, var15 * 4) - var14 + var15;
                  if (var2) {
                     break label78;
                  }

                  int var16 = Math.max(1, (var10001 - 1) / var15);
                  if (this.v(var1, var5, var16)) {
                     return true;
                  }
               }

               var23 = var6;
               var10001 = var14;
            }

            int var24 = Math.min(var23, var10001);
            if (!var2) {
               var6 = var24;
               if (var6 <= 0) {
                  this.o("no free inventory slot to buy " + R(var5) + " into; make room" + (this.O.getValue() ? a(1557, -14639) : a(1930, -19585)));
                  return false;
               }

               this.bR = var5;
               this.bn = 0;
               this.b4.X();
               this.Je = List.of();
               com.larpclient.rj.A(this.bm);
               this.bz.L(var5, var6, ((Double)this.F.getValue()).longValue(), ((Double)this.so.getValue()).longValue(), var3);
               this.c(
                  "buying "
                     + var6
                     + " "
                     + R(var5)
                     + " from /ah: at most "
                     + com.larpclient.loader.features.q0.t.T(((Double)this.F.getValue()).longValue())
                     + " a block, "
                     + com.larpclient.loader.features.q0.t.T(((Double)this.so.getValue()).longValue())
                     + " a listing, "
                     + com.larpclient.loader.features.q0.t.T(var3)
                     + " left to spend."
               );
               var24 = 1;
            }

            return (var24 != 0);
         }

         this.o(a(1925, -23817));
      }

      return false;
   }

   private void K() {
      com.larpclient.loader.features.q0.v var3 = null;
      a var10001 = null;
      boolean var1;
      a var10000;
      label133: {
         label134: {
            var1 = bP;
            var10000 = this;
            if (!var1) {
               this.t();
               this.sW = false;
               if (this.t$Z()) {
                  var3 = this.bz;
                  if (var1) {
                     break label134;
                  }

                  if (this.bz.s()) {
                     this.bz.D(a(1927, -16173));
                  }
               }

               var10000 = this;
            }

            if (var1) {
               break label133;
            }

            var3 = var10000.bz;
         }

         if (var3.s()) {
            var10000 = this;
            if (var1) {
               break label133;
            }

            if (this.bn < 4) {
               int var7;
               label77: {
                  label76: {
                     label135: {
                        var10001 = this;
                        if (!var1) {
                           if (!this.Jj.player.onGround()) {
                              break label135;
                           }

                           var10001 = this;
                        }

                        if (var1) {
                           break label76;
                        }

                        if (var10001.Jj.player.getDeltaMovement().horizontalDistanceSqr() < 1.0E-4) {
                           var10001 = this;
                           break label76;
                        }
                     }

                     var7 = 0;
                     break label77;
                  }

                  var7 = var10001.bn + 1;
               }

               this.bn = var7;
               this.h("Stopping to buy " + R(this.bR));
               return;
            }
         }

         var10000 = this;
      }

      label113:
      if (!var1) {
         if (var10000.bz.s()) {
            var10000 = this;
            if (var1) {
               break label113;
            }

            if (this.bz.v() == com.larpclient.loader.features.q0.v.d.t) {
               this.h("Buying " + R(this.bR) + " from /ah");
               return;
            }
         }

         this.bG = this.bG + this.bz.X();
         this.JO = this.JO + this.bz.W();
         var10000 = this;
      }

      String var2 = R(var10000.bR);
      var10000 = this;
      if (!var1) {
         if (this.bz.W() > 0) {
            int var8;
            String var10;
            String var10003;
            label102: {
               var8 = this.bz.W();
               var10003 = com.larpclient.loader.features.q0.t.T(this.bz.X());
               a var10004 = this;
               if (!var1) {
                  if (this.bz.q().isEmpty()) {
                     var10 = "";
                     break label102;
                  }

                  var10004 = this;
               }

               var10 = " (" + var10004.bz.q() + ")";
            }

            this.c("bought " + var8 + " " + var2 + " for " + var10003 + var10 + ".");
            com.larpclient.t.i()
               .i(a(1892, 8250), "Bought " + this.bz.W() + " " + var2 + " for " + com.larpclient.loader.features.q0.t.T(this.bz.X()), com.larpclient.t.c.O);
         }

         var10000 = this;
      }

      label137: {
         com.larpclient.loader.features.q0.v var5 = var10000.bz;
         if (!var1) {
            if (var10000.bz.W() == 0) {
               String var9;
               label89: {
                  this.ro.add(this.bR);
                  a var10002 = this;
                  if (!var1) {
                     if (this.bz.q().isEmpty()) {
                        var9 = a(1699, -17253);
                        break label89;
                     }

                     var10002 = this;
                  }

                  var9 = var10002.bz.q();
               }

               this.c("could not buy " + var2 + ": " + var9 + ".");
            }

            var10000 = this;
            if (var1) {
               break label137;
            }

            var5 = this.bz;
         }

         if (var5.L()) {
            this.sO = true;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.n) {
            this.H(this.bR, this.bz.W(), this.bz.W(), this.bz.q());
         }

         gw.C(
            this.f(),
            a(1295, 19177),
            new Object[]{
               var2, this.bz.B(), this.bz.W(), com.larpclient.loader.features.q0.t.T(this.bz.X()), this.JO, com.larpclient.loader.features.q0.t.T(this.bG)
            }
         );
         this.bR = null;
         var10000 = this;
      }

      var10000.bM = this.Jj.player.tickCount;
   }

   private static boolean C(ItemStack var0) {
      boolean var10000 = bP;
      Item var3 = var0.getItem();
      boolean var1 = var10000;
      Item var4 = var3;
      if (!var1) {
         if (!(var3 instanceof BlockItem)) {
            return false;
         }

         var4 = var3;
      }

      BlockItem var2 = (BlockItem)var4;
      var10000 = var2.getBlock() instanceof ShulkerBoxBlock;
      return var1 ? var10000 : var10000;
   }

   private boolean U(BlockPos var1) {
      boolean var2 = bP;
      ClientLevel var10000 = this.Jj.level;
      BlockPos var10001 = var1;
      if (!var2) {
         if (!this.Jj.level.hasChunkAt(var1)) {
            return false;
         }

         var10000 = this.Jj.level;
         var10001 = var1;
      }

      boolean var3 = var10000.getBlockState(var10001).getBlock() instanceof ShulkerBoxBlock;
      return var2 ? var3 : var3;
   }

   private static List<ItemStack> Z(ItemStack var0) {
      boolean var10000 = bP;
      ItemContainerContents var2 = (ItemContainerContents)var0.get(DataComponents.CONTAINER);
      boolean var1 = var10000;
      ItemContainerContents var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return List.of();
         }

         var3 = var2;
      }

      return var3.nonEmptyItemCopyStream().toList();
   }

   private int e(Item var1) {
      boolean var2 = bP;
      int var10000 = (this.M() ? 1 : 0);
      if (!var2) {
         if (var10000 != 0 && var1 != null) {
            int var3 = 0;
            Inventory var4 = this.Jj.player.getInventory();
            int var5 = 0;

            while (var5 < 36) {
               ItemStack var6 = var4.getItem(var5);
               if (!var2) {
                  ItemStack var9 = var6;

                  label51:
                  while (true) {
                     var10000 = (C(var9) ? 1 : 0);
                     if (var2) {
                        return var10000;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     Iterator var7 = Z(var6).iterator();

                     while (true) {
                        if (!var7.hasNext()) {
                           break label51;
                        }

                        var9 = (ItemStack)var7.next();
                        if (var2) {
                           break;
                        }

                        label46: {
                           ItemStack var8 = var9;
                           var10000 = (var8.is(var1) ? 1 : 0);
                           if (!var2) {
                              if (var10000 == 0) {
                                 break label46;
                              }

                              var10000 = var3 + var8.getCount();
                           }

                           var3 = var10000;
                        }

                        if (var2) {
                           break label51;
                        }
                     }
                  }

                  var5++;
               }

               if (var2) {
                  break;
               }
            }

            return var3;
         }

         var10000 = 0;
      }

      return var10000;
   }

   private int V(Item var1) {
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (!(Boolean)this.O.getValue()) {
            return 0;
         }

         var10000 = this;
      }

      if (var2) {
         return var10000.e(var1);
      } else {
         return var10000.C != this.bA ? this.e(var1) : 0;
      }
   }

   private boolean I$Z() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!(Boolean)this.O.getValue()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.C == this.bA) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.J0 != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.U != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.r$Z()) {
            return false;
         }

         var10000 = this;
      }

      LocalPlayer var2 = var10000.Jj.player;
      if (!var1) {
         if (!var10000.Jj.player.onGround()) {
            return false;
         }

         var2 = this.Jj.player;
      }

      boolean var3 = var2.isInWater();
      return var1 ? var3 : !var3;
   }

   private Map<Item, Integer> w$MapItemInteger(com.larpclient.loader.features.q0.a.c var1) {
      boolean var10000 = bP;
      HashMap var3 = new HashMap();
      boolean var2 = var10000;
      int var4 = 0;

      while (var4 < var1.Y) {
         label52: {
            label60: {
               com.larpclient.loader.features.q0.a.c var6 = var1;
               if (!var2) {
                  if (var1.V(var4) != com.larpclient.loader.features.q0.f.b.H) {
                     break label60;
                  }

                  var6 = var1;
               }

               if (!var2) {
                  if (var6.t(var4) == null) {
                     break label60;
                  }

                  var6 = var1;
               }

               if (!var2) {
                  if (var6.D[var1.f[var4]] != null) {
                     break label60;
                  }

                  var6 = var1;
               }

               if (!var2) {
                  if (var6.N(var4)) {
                     break label60;
                  }

                  var6 = var1;
               }

               BlockItem var5 = com.larpclient.loader.features.q0.f.o(var6.t(var4));
               if (var2) {
                  break label52;
               }

               if (var5 != null) {
                  var3.merge(var5, var1.u(var4).getY() - var1.S, Math::min);
               }
            }

            var4++;
         }

         if (var2) {
            break;
         }
      }

      return var3;
   }

   private List<Integer> l(com.larpclient.loader.features.q0.a.c var1, Set<Item> var2) {
      a var10000 = null;
      boolean var3;
      Map var10;
      label73: {
         var3 = bP;
         var10000 = this;
         label72:
         if (!var3) {
            if (this.WJ != null) {
               var10000 = this;
               if (var3) {
                  break label72;
               }

               if (this.JM != null) {
                  var10 = this.JM;
                  break label73;
               }
            }

            var10000 = this;
         }

         var10 = var10000.w(var1);
      }

      Map var4;
      label63: {
         var4 = var10;
         a var11 = this;
         if (!var3) {
            if (!(Boolean)this.WU.getValue()) {
               var12 = null;
               break label63;
            }

            var11 = this;
         }

         var12 = var11.Y();
      }

      Item var5 = var12;
      Inventory var6 = this.Jj.player.getInventory();
      ArrayList var7 = new ArrayList();
      int var8 = 0;

      while (true) {
         if (var8 < 36) {
            if (var3) {
               break;
            }

            ItemStack var9 = var6.getItem(var8);
            if (!var3) {
               label49:
               if (b(var9, var5)) {
                  Object var13 = var2;
                  if (!var3) {
                     if (var2.contains(var9.getItem())) {
                        break label49;
                     }

                     var13 = var4.getOrDefault(var9.getItem(), Integer.MAX_VALUE);
                  }

                  if (!var3 && (Integer)var13 > this.re) {
                     var7.add(var8);
                  }
               }

               var8++;
            }

            if (!var3) {
               continue;
            }
         }

         var7.sort(Comparator.comparingInt(var2x -> -var4.getOrDefault(var6.getItem(var2x).getItem(), Integer.MAX_VALUE)));
         break;
      }

      return var7;
   }

   private boolean v(com.larpclient.loader.features.q0.a.c var1, Item var2, int var3) {
      boolean var4 = bP;
      a var10000 = this;
      if (!var4) {
         if (!this.I$Z()) {
            return false;
         }

         var10000 = this;
      }

      Inventory var5 = var10000.Jj.player.getInventory();
      int var6 = -1;
      int var7 = 0;
      int var8 = 0;

      while (true) {
         if (var8 < 36) {
            ItemStack var9 = var5.getItem(var8);
            label51:
            if (!var4) {
               if (var4) {
                  break;
               }

               label58:
               if (C(var9)) {
                  int var12 = var9.getCount();
                  if (!var4) {
                     if (var12 != 1) {
                        break label58;
                     }

                     var12 = 27 - Z(var9).size();
                  }

                  int var10 = var12;
                  if (var4) {
                     break label51;
                  }

                  if (var10 > var7) {
                     var7 = var10;
                     var6 = var8;
                  }
               }

               var8++;
            }

            if (!var4) {
               continue;
            }
         }

         if (var4) {
            return (var6 != 0);
         }

         if (var6 < 0) {
            return false;
         }
         break;
      }

      List var11 = this.l(var1, Set.of(var2));
      boolean var14 = var11.isEmpty();
      if (!var4) {
         if (var14) {
            this.I("your inventory is full of blocks the current layer needs, so nothing can go into a shulker box to make room for " + R(var2));
            return false;
         }

         var14 = this.J(var1, var6, true, Math.min(var3, Math.min(var7, var11.size())), var2, Map.of());
      }

      return var14;
   }

   private boolean S(com.larpclient.loader.features.q0.a.c var1) {
      Map var3 = null;
      boolean var2 = bP;
      LinkedHashMap var4 = new LinkedHashMap();
      Iterator var5 = this.x.keySet().iterator();

      while (true) {
         Iterator var10000 = var5;

         do {
            if (!var10000.hasNext()) {
               return this.C(var4);
            }

            var10000 = var5;
         } while (var2);

         Item var6 = (Item)var5.next();
         if (var6 != null && this.e(var6) != 0) {
            Object var8 = var3;
            if (!var2) {
               if (var3 == null) {
                  var3 = this.r(var1);
               }

               var8 = var3.getOrDefault(var6, 0);
            }

            int var7 = (Integer)var8 - this.p(var6);
            if (var7 > 0) {
               var4.put(var6, var7);
            }

            if (var2) {
               return this.C(var4);
            }
         }
      }
   }

   private boolean C(Map<Item, Integer> var1) {
      boolean var2 = bP;
      int var10000 = (var1.isEmpty() ? 1 : 0);
      if (!var2) {
         if ((var10000 == 0)) {
            var10000 = this.I();
            if (var2) {
               return var10000;
            }

            label100:
            if (var10000 != 0) {
               a var11 = this;
               if (!var2) {
                  if (this.rC == null) {
                     break label100;
                  }

                  var11 = this;
               }

               Inventory var3 = var11.Jj.player.getInventory();
               int var4 = -1;
               int var5 = 0;
               int var6 = 0;

               while (true) {
                  if (var6 < 36) {
                     ItemStack var7 = var3.getItem(var6);
                     if (!var2) {
                        if (var2) {
                           break;
                        }

                        label81:
                        if (C(var7)) {
                           var10000 = var7.getCount();
                           if (!var2) {
                              if (var10000 != 1) {
                                 break label81;
                              }

                              var10000 = 0;
                           }

                           int var8 = var10000;
                           Iterator var13 = Z(var7).iterator();

                           label73:
                           while (true) {
                              Iterator var9 = var13;

                              while (true) {
                                 if (!var9.hasNext()) {
                                    break label73;
                                 }

                                 var13 = var9;
                                 if (var2) {
                                    break;
                                 }

                                 label68: {
                                    ItemStack var10 = (ItemStack)var9.next();
                                    var10000 = (var1.containsKey(var10.getItem()) ? 1 : 0);
                                    if (!var2) {
                                       if (var10000 == 0) {
                                          break label68;
                                       }

                                       var10000 = var8 + var10.getCount();
                                    }

                                    var8 = var10000;
                                 }

                                 if (var2) {
                                    break label73;
                                 }
                              }
                           }

                           var10000 = var8;
                           if (!var2) {
                              if (var8 <= var5) {
                                 break label81;
                              }

                              var5 = var8;
                              var10000 = var6;
                           }

                           var4 = var10000;
                        }

                        var6++;
                     }

                     if (!var2) {
                        continue;
                     }
                  }

                  if (var2) {
                     return (var4 != 0);
                  }

                  if (var4 < 0) {
                     return false;
                  }
                  break;
               }

               return this.J(this.rC, var4, false, 0, null, var1);
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private boolean J(com.larpclient.loader.features.q0.a.c var1, int var2, boolean var3, int var4, Item var5, Map<Item, Integer> var6) {
      boolean var7 = bP;
      BlockPos var8 = this.Y(var1);
      if (!var7) {
         if (var8 != null) {
            String var10;
            String var10000;
            String var10001;
            Object[] var10002;
            Object[] var10003;
            byte var10004;
            label23: {
               Inventory var9 = this.Jj.player.getInventory();
               this.WC = var8;
               this.Wn = var2;
               this.bl = var9.getItem(var2).getItem();
               this.sp = this.p(this.bl);
               this.sa = var3;
               this.b_ = var4;
               this.J4 = var5;
               this.Wd.clear();
               this.Wd.putAll(var6);
               this.bL.clear();
               this.sQ = false;
               this.sT = null;
               this.Wl = this.rn = 0;
               this.JM = this.w(var1);
               this.WJ = ((com.larpclient.loader.features.q0.a.v)null).f;
               this.sj = this.Jj.player.tickCount;
               this.b4.X();
               this.Je = List.of();
               com.larpclient.rj.A(this.bm);
               var10000 = this.f();
               var10001 = a(1800, 13630);
               var10002 = new Object[4];
               var10003 = var10002;
               var10004 = 0;
               var10 = R(this.bl);
               if (!var7) {
                  var10002[0] = var10;
                  var10002[1] = var2;
                  var10002[2] = var8.toShortString();
                  var10003 = var10002;
                  var10004 = 3;
                  if (var3) {
                     var10 = "store up to " + var4 + " stacks and make room for " + R(var5);
                     break label23;
                  }

                  var10 = E(var6);
               }

               var10 = "take out " + var10;
            }

            var10003[var10004] = var10;
            gw.C(var10000, var10001, var10002);
            this.h(var3 ? a(1935, -2107) : a(1661, 25899));
            return true;
         }

         this.I(a(1306, -10880));
      }

      return false;
   }

   private BlockPos Y(com.larpclient.loader.features.q0.a.c var1) {
      int var10000 = (bP ? 1 : 0);
      BlockPos var3 = this.J();
      boolean var2 = (var10000 != 0);
      Vec3 var4 = this.Jj.player.getEyePosition();
      double var5 = this.k() - 0.2;
      BlockPos var7 = null;
      int var8 = Integer.MAX_VALUE;
      int var9 = -1;

      while (var9 <= 1) {
         int var10 = -1;

         while (true) {
            if (var10 <= 1) {
               if (var2) {
                  break;
               }

               label69: {
                  label68: {
                     var10000 = var9;
                     label67:
                     if (!var2) {
                        if (var9 == 0) {
                           var10000 = var10;
                           if (var2) {
                              break label67;
                           }

                           if (var10 == 0) {
                              break label68;
                           }
                        }

                        var10000 = var9 * var9 + var10 * var10;
                     }

                     if (var10000 < var8) {
                        BlockPos var11 = var3.offset(var9, 0, var10);
                        label58:
                        if (this.Y(var1, var11)) {
                           Vec3 var12 = new Vec3(var11.getX() + 0.5, var11.getY(), var11.getZ() + 0.5);
                           Vec3 var16 = var4;
                           if (!var2) {
                              if (var4.distanceToSqr(var12) > var5 * var5) {
                                 break label58;
                              }

                              var16 = var12.add(var12.subtract(var4).normalize().scale(0.1));
                           }

                           Vec3 var13 = var16;
                           if (var2) {
                              break label69;
                           }

                           BlockHitResult var14 = this.Jj
                              .level
                              .clip(new ClipContext(var4, var13, net.minecraft.world.level.ClipContext.Block.OUTLINE, Fluid.NONE, this.Jj.player));
                           label51:
                           if (var14.getType() == Type.BLOCK) {
                              BlockHitResult var17 = var14;
                              if (!var2) {
                                 if (!var14.getBlockPos().equals(var11.below())) {
                                    break label51;
                                 }

                                 var17 = var14;
                              }

                              if (var17.getDirection() == Direction.UP) {
                                 var7 = var11;
                                 var8 = var9 * var9 + var10 * var10;
                              }
                           }
                        }
                     }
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

      return var7;
   }

   private boolean Y(com.larpclient.loader.features.q0.a.c var1, BlockPos var2) {
      boolean var3 = bP;
      boolean var10000 = this.Jj.level.hasChunkAt(var2);
      if (!var3) {
         if (var10000) {
            var10000 = var1.V(var2.getX(), var2.getY(), var2.getZ());
            if (var3) {
               return var10000;
            }

            if (!var10000) {
               BlockState var4 = this.Jj.level.getBlockState(var2);
               var10000 = var4.canBeReplaced();
               if (!var3) {
                  if (var10000) {
                     var10000 = var4.getFluidState().isEmpty();
                     if (var3) {
                        return var10000;
                     }

                     if (var10000) {
                        var10000 = this.q(var2.above());
                        if (var3) {
                           return var10000;
                        }

                        if (var10000) {
                           BlockPos var5 = var2.below();
                           var10000 = this.Jj.level.getBlockState(var5).isFaceSturdy(this.Jj.level, var5, Direction.UP);
                           if (!var3) {
                              if (var10000) {
                                 var10000 = com.larpclient.rj.b(var5);
                                 if (var3) {
                                    return var10000;
                                 }

                                 if (var10000) {
                                    AABB var6 = new AABB(var2);
                                    Minecraft var9 = this.Jj;
                                    if (!var3) {
                                       if (this.Jj.player.getBoundingBox().intersects(var6)) {
                                          return false;
                                       }

                                       var9 = this.Jj;
                                    }

                                    var10000 = var9.level.getEntitiesOfClass(LivingEntity.class, var6).isEmpty();
                                    if (var3) {
                                       return var10000;
                                    }

                                    if (var10000) {
                                       return true;
                                    }

                                    return false;
                                 }
                              }

                              var10000 = false;
                           }

                           return var10000;
                        }
                     }
                  }

                  var10000 = false;
               }

               return var10000;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void v(com.larpclient.loader.features.q0.a.c var1) {
      label32: {
         boolean var2;
         label31: {
            label30: {
               label29: {
                  var2 = bP;
                  a var10000 = this;
                  if (!var2) {
                     switch (this.WJ.ordinal()) {
                        case 0:
                           var10000 = this;
                           break;
                        case 1:
                           break label29;
                        case 2:
                           break label30;
                        case 3:
                           break label31;
                        case 4:
                           break label32;
                        default:
                           return;
                     }
                  }

                  var10000.m(var1);
                  if (!var2) {
                     return;
                  }
               }

               this.o$V();
               if (!var2) {
                  return;
               }
            }

            this.h();
            if (!var2) {
               return;
            }
         }

         this.p$V();
         if (!var2) {
            return;
         }
      }

      this.k(var1);
   }

   private void m(com.larpclient.loader.features.q0.a.c var1) {
      boolean var2 = bP;
      int var3 = this.Jj.player.tickCount;
      if (!var2) {
         if (var3 - this.sj <= 80) {
            a var10000;
            label63: {
               int var10001;
               label64: {
                  Inventory var4 = this.Jj.player.getInventory();
                  if (!var2) {
                     if (!var4.getItem(this.Wn).is(this.bl)) {
                        this.k(false, a(1290, 13966));
                        return;
                     }

                     this.bq = Vec3.ZERO;
                     var10000 = this;
                     var10001 = 0;
                     if (var2) {
                        break label64;
                     }

                     this.sW = false;
                  }

                  if (this.Wn >= 9) {
                     this.B$V();
                     return;
                  }

                  var10000 = this;
                  if (var2) {
                     break label63;
                  }

                  var10001 = this.Wn;
               }

               if (!var10000.U(var10001)) {
                  this.h(a(1582, -14976));
                  return;
               }

               var10000 = this;
            }

            BlockPos var5 = var10000.WC;
            BlockPos var6 = var5.below();
            var10000 = this;
            if (!var2) {
               if (this.U(var5)) {
                  this.sQ = true;
                  this.WJ = ((com.larpclient.loader.features.q0.a.v)null).q;
                  this.sj = var3;
                  return;
               }

               var10000 = this;
            }

            if (!var2) {
               if (var10000.Y(var1, var5)) {
                  Vec3 var7 = new Vec3(var5.getX() + 0.5, var5.getY(), var5.getZ() + 0.5);
                  float[] var8 = h_.J(this.Jj.player.getEyePosition(), var7);
                  this.aimPlacement(var8[0], var8[1]);
                  BlockHitResult var9 = new BlockHitResult(var7, Direction.UP, var6, false);
                  double var10 = this.k();
                  Item var12 = this.bl;
                  boolean var13 = com.larpclient.rj.X(this.bm, var5, var9, var12, var10, false, () -> {
                     boolean var2x = bP;
                     boolean var10000x = com.larpclient.rj.K(var5);
                     if (!var2x) {
                        if (!var10000x) {
                           return false;
                        }

                        var10000x = this.t$Z();
                     }

                     return var2x ? var10000x : !var10000x;
                  }, () -> {
                     boolean var4x = bP;
                     a var10000x = this;
                     if (!var4x) {
                        if (!com.larpclient.rj.D(this.bm, var6, var10)) {
                           return false;
                        }

                        var10000x = this;
                     }

                     double var6x;
                     int var5x = (var6x = var10000x.Jj.player.getDeltaMovement().horizontalDistanceSqr() - 1.0E-4) == 0.0 ? 0 : (var6x < 0.0 ? -1 : 1);
                     return (boolean)(var4x ? (var5x != 0) : var5x < 0);
                  }, var1x -> {
                     boolean var2x = bP;
                     a var10000x = this;
                     if (!var2x) {
                        this.bM = this.Jj.player.tickCount;
                        if (!var1x) {
                           return;
                        }

                        var10000x = this;
                     }

                     if (!var2x) {
                        if (var10000x.WJ != ((com.larpclient.loader.features.q0.a.v)null).f) {
                           return;
                        }

                        this.sQ = true;
                        this.WJ = ((com.larpclient.loader.features.q0.a.v)null).q;
                        var10000x = this;
                     }

                     var10000x.sj = this.Jj.player.tickCount;
                  });
                  this.h(var13 ? "Setting a shulker box down at " + var5.toShortString() : "Cannot set the shulker box down: " + com.larpclient.rj.I(this.bm));
                  return;
               }

               var10000 = this;
            }

            var10000.k(false, a(1862, 11789));
            return;
         }

         this.k(false, "a shulker box did not go down beside you: " + com.larpclient.rj.I(this.bm));
      }
   }

   private void B$V() {
      Inventory var10 = null;
      a var14 = null;
      a var16 = null;
      Inventory var2 = this.Jj.player.getInventory();
      int var3 = -1;
      boolean var1 = bP;
      int var4 = 0;

      int var10000;
      while (true) {
         if (var4 < 9) {
            var10000 = var3;
            if (var1 || var1) {
               break;
            }

            if (var3 < 0) {
               label138: {
                  var10000 = (var2.getItem(var4).isEmpty() ? 1 : 0);
                  if (!var1) {
                     if (var10000 == 0) {
                        break label138;
                     }

                     var10000 = var4;
                  }

                  var3 = var10000;
               }

               var4++;
               if (!var1) {
                  continue;
               }
            }
         }

         var10000 = 0;
         break;
      }

      var4 = var10000;

      while (true) {
         if (var4 < 9) {
            var10000 = var3;
            if (var1 || var1) {
               break;
            }

            if (var3 < 0) {
               label150: {
                  label151: {
                     var10000 = var4;
                     if (!var1) {
                        if (var4 == var2.getSelectedSlot()) {
                           break label150;
                        }

                        var10 = var2;
                        if (var1) {
                           break label151;
                        }

                        var10000 = (var2.getItem(var4).getItem() instanceof BlockItem ? 1 : 0);
                     }

                     if (var10000 == 0) {
                        break label150;
                     }

                     var10 = var2;
                  }

                  var10000 = (((C(var10.getItem(var4)) ? 1 : 0) != 0) ? 1 : 0);
                  if (!var1) {
                     if (var10000 != 0) {
                        break label150;
                     }

                     var10000 = var4;
                  }

                  var3 = var10000;
               }

               var4++;
               if (!var1) {
                  continue;
               }
            }
         }

         var10000 = 0;
         break;
      }

      var4 = var10000;

      label153: {
         while (true) {
            if (var4 < 9) {
               var10000 = var3;
               if (var1 || var1) {
                  break;
               }

               if (var3 < 0) {
                  label91: {
                     var10000 = var4;
                     if (!var1) {
                        if (var4 == var2.getSelectedSlot()) {
                           break label91;
                        }

                        var10000 = var4;
                     }

                     var3 = var10000;
                  }

                  var4++;
                  if (!var1) {
                     continue;
                  }
               }
            }

            var14 = this;
            if (var1) {
               break label153;
            }

            double var18;
            var10000 = (var18 = this.Jj.player.getDeltaMovement().horizontalDistanceSqr() - 1.0E-4) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
            break;
         }

         if (var10000 > 0) {
            this.Ju = -1000000000;
            this.h(a(1707, -26149));
            return;
         }

         var14 = this;
      }

      label160: {
         var10000 = var14.Ju;
         if (!var1) {
            if (var14.Ju == -1000000000) {
               this.Ju = this.Jj.player.tickCount;
            }

            var16 = this;
            if (var1) {
               break label160;
            }

            var10000 = this.Jj.player.tickCount - this.Ju;
         }

         label74:
         if (var10000 >= 4) {
            a var17 = this;
            if (!var1) {
               if (this.Jj.player.tickCount - this.o < 4) {
                  break label74;
               }

               this.g(this.Wn, var3);
               gw.a(this.f(), a(1669, 20726), new Object[]{R(this.bl), this.Wn, var3 + 1});
               var17 = this;
            }

            var17.Wn = var3;
            return;
         }

         var16 = this;
      }

      var16.h(a(1614, -577));
   }

   private void o$V() {
      net.minecraft.world.item.Item var13 = null;
      a var11 = null;
      boolean var1;
      BlockPos var3;
      int var9;
      label61: {
         int var2 = this.Jj.player.tickCount;
         var1 = bP;
         var3 = this.WC;
         var9 = (this.U(var3) ? 1 : 0);
         if (!var1) {
            if (var9 == 0) {
               if (var2 - this.sj > 40) {
                  this.k(false, a(1801, 22980));
                  if (!var1) {
                     return;
                  }
               }

               this.h(a(1779, 21161));
               return;
            }

            var9 = var2;
            if (var1) {
               break label61;
            }

            var9 = var2 - this.sj;
         }

         if (var9 > 60) {
            this.P(a(1564, -13887));
            return;
         }

         this.bq = Vec3.ZERO;
         this.sW = false;
         var9 = this.p$I();
      }

      label51: {
         label50: {
            int var4 = var9;
            var9 = var4;
            if (!var1) {
               if (var4 < 0) {
                  break label50;
               }

               var11 = this;
               if (var1) {
                  break label51;
               }

               var9 = (this.U(var4) ? 1 : 0);
            }

            if (var9 == 0) {
               this.h(a(1576, -28349));
               return;
            }
         }

         var11 = this;
      }

      label41: {
         ItemStack var5 = var11.Jj.player.getMainHandItem();
         ItemStack var12 = var5;
         if (!var1) {
            if (var5.isEmpty()) {
               var13 = Items.AIR;
               break label41;
            }

            var12 = var5;
         }

         var13 = var12.getItem();
      }

      Item var6 = var13;
      double var7 = this.k();
      com.larpclient.rj.n(this.bm, var3, var6, var7, true, false, () -> {
         boolean var1x = bP;
         boolean var10000x = this.t$Z();
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      }, () -> {
         boolean var4x;
         a var5x;
         label34: {
            var4x = bP;
            Minecraft var10000x = this.Jj;
            if (!var4x) {
               if (this.Jj.player.isShiftKeyDown()) {
                  return false;
               }

               var5x = this;
               if (var4x) {
                  break label34;
               }

               var10000x = this.Jj;
            }

            if (!(var10000x.player.getDeltaMovement().horizontalDistanceSqr() < 1.0E-4)) {
               return false;
            }

            var5x = this;
         }

         boolean var6x = com.larpclient.rj.D(var5x.bm, var3, var7);
         return var4x ? var6x : var6x;
      }, var1x -> {
         boolean var2x = bP;
         a var10000x = this;
         if (!var2x) {
            this.bM = this.Jj.player.tickCount;
            if (!var1x) {
               return;
            }

            var10000x = this;
         }

         if (!var2x) {
            if (var10000x.WJ != ((com.larpclient.loader.features.q0.a.v)null).q) {
               return;
            }

            this.WJ = ((com.larpclient.loader.features.q0.a.v)null).R;
            this.sj = this.Jj.player.tickCount;
            var10000x = this;
         }

         var10000x.s = -1000000000;
      });
      this.h(a(1635, -13523));
   }

   private boolean h$Z() {
      java.lang.String var22 = null;
      a var18 = null;
      int var2 = this.Jj.player.tickCount;
      int var10000 = (bP ? 1 : 0);
      this.t();
      boolean var1 = (var10000 != 0);
      AbstractContainerMenu var3 = this.Jj.player.containerMenu;
      var10000 = (var3 instanceof ShulkerBoxMenu ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            var10000 = var2;
            if (!var1) {
               if (var2 - this.sj <= 60) {
                  this.h(a(1649, 8011));
                  return true;
               }

               this.P(a(2038, 21962));
               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var10000 = this.s;
      }

      if (!var1) {
         if (var10000 == -1000000000) {
            this.s = var2;
         }

         var10000 = var3.slots.size() - 36;
      }

      int var4 = var10000;
      var10000 = var2;
      if (!var1) {
         if (var2 - this.sj <= 300) {
            this.h(this.sa ? a(1640, 15365) : a(1772, 13131));
            int var15 = (this.e(var3, var2) ? 1 : 0);
            if (!var1) {
               if (var15 != 0) {
                  if (var1) {
                     return (var2 != 0);
                  }

                  if (var2 - this.s2 >= 4) {
                     var15 = (var3.getCarried().isEmpty() ? 1 : 0);
                     if (var1) {
                        return (var15 != 0);
                     }

                     if (var15 != 0) {
                        com.larpclient.loader.features.q0.a.c var5 = this.rC;
                        com.larpclient.loader.features.q0.a.c var16 = var5;
                        if (!var1) {
                           label176:
                           if (var5 != null) {
                              a var17 = this;
                              if (!var1) {
                                 if (!this.sa) {
                                    break label176;
                                 }

                                 var17 = this;
                              }

                              if (!var1) {
                                 if (var17.b_ <= 0) {
                                    break label176;
                                 }

                                 var17 = this;
                              }

                              int var6 = var17.f(var5, var3, var4, Set.of(this.J4));
                              if (var1) {
                                 return true;
                              }

                              if (var6 >= 0) {
                                 this.u(var3, var6);
                                 return true;
                              }
                           }

                           var16 = var5;
                        }

                        int var7;
                        ItemStack var8;
                        label205: {
                           label155: {
                              if (var16 != null) {
                                 var18 = this;
                                 if (var1) {
                                    break label155;
                                 }

                                 label152:
                                 if (!this.sa) {
                                    int var12 = 0;
                                    var7 = 0;

                                    while (var7 < var4) {
                                       var8 = ((Slot)var3.slots.get(var7)).getItem();
                                       if (var1) {
                                          break label152;
                                       }

                                       if (!var1) {
                                          label143:
                                          if (!var8.isEmpty()) {
                                             Object var19 = this.bL;
                                             if (!var1) {
                                                if (this.bL.contains(var7)) {
                                                   break label143;
                                                }

                                                var19 = this.Wd.getOrDefault(var8.getItem(), 0);
                                             }

                                             int var20 = (Integer)var19;
                                             if (!var1) {
                                                if (var20 <= 0) {
                                                   break label143;
                                                }

                                                var20 = (q(var3, var4, var3.slots.size(), var8) ? 1 : 0);
                                             }

                                             if (!var1) {
                                                if (var20 != 0) {
                                                   break label205;
                                                }

                                                var20 = 1;
                                             }

                                             var12 = var20;
                                             if (var1) {
                                                break label205;
                                             }
                                          }

                                          var7++;
                                       }

                                       if (var1) {
                                          break;
                                       }
                                    }

                                    var15 = var12;
                                    if (!var1) {
                                       if (var12 == 0) {
                                          break label152;
                                       }

                                       var18 = this;
                                       if (var1) {
                                          break label155;
                                       }

                                       var7 = this.f(var5, var3, var4, this.Wd.keySet());
                                       var15 = var7;
                                    }

                                    if (var15 >= 0) {
                                       this.u(var3, var7);
                                       return true;
                                    }
                                 }
                              }

                              var18 = this;
                           }

                           String var10001;
                           Object[] var10002;
                           Object[] var10003;
                           byte var10004;
                           String var10005;
                           var22 = var18.f();
                           var10001 = a(1792, -6802);
                           var10002 = new Object[4];
                           var10003 = var10002;
                           var10004 = 0;
                           var10005 = this.WC.toShortString();
                           label110:
                           if (!var1) {
                              var10002[0] = var10005;
                              var10002[1] = this.Wl;
                              var10002[2] = this.rn;
                              var10003 = var10002;
                              var10004 = 3;
                              label107:
                              if (!this.sa) {
                                 a var24 = this;
                                 if (!var1) {
                                    if (this.Wd.values().stream().noneMatch(var0 -> {
                                       boolean var1x = bP;
                                       int var10000x = var0;
                                       if (!var1x) {
                                          var10000x = var10000x > 0 ? 1 : 0;
                                       }

                                       return (var10000x != 0);
                                    })) {
                                       break label107;
                                    }

                                    var24 = this;
                                 }

                                 var10005 = ", still wanted " + E(var24.Wd);
                                 break label110;
                              }

                              var10005 = "";
                           }

                           var10003[var10004] = var10005;
                           gw.C(var22, var10001, var10002);
                           this.Jj.player.closeContainer();
                           this.WJ = ((com.larpclient.loader.features.q0.a.v)null).U;
                           this.sj = var2;
                           return true;
                        }

                        Item var9 = var8.getItem();
                        int var10 = this.p(var9);
                        this.T(var3, var7);
                        int var11 = this.p(var9) - var10;
                        if (!var1) {
                           if (var11 <= 0) {
                              this.bL.add(var7);
                              return true;
                           }

                           this.rn += var11;
                           this.Wd.merge(var9, -var11, Integer::sum);
                        }

                        return true;
                     }
                  }
               }

               var15 = 1;
            }

            return (var15 != 0);
         }

         this.Jj.player.closeContainer();
         this.P(a(1672, 22012));
         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private int f(com.larpclient.loader.features.q0.a.c var1, AbstractContainerMenu var2, int var3, Set<Item> var4) {

      a var14 = null;
      int var10000 = (bP ? 1 : 0);
      Iterator var6 = this.l(var1, var4).iterator();
      boolean var5 = (var10000 != 0);

      while (true) {
         if (var6.hasNext()) {
            var10000 = (Integer)var6.next();
            if (var5) {
               break;
            }

            label57: {
               int var7 = var10000;
               var10000 = var7;
               if (!var5) {
                  if (var7 < 9) {
                     var10000 = var3 + 27 + var7;
                     break label57;
                  }

                  var10000 = var3 + var7;
               }

               var10000 -= 9;
            }

            int var8;
            label68: {
               var8 = var10000;
               var10000 = var8;
               if (!var5) {
                  if (var8 >= var2.slots.size()) {
                     continue;
                  }

                  var14 = this;
                  if (var5) {
                     break label68;
                  }

                  var10000 = (this.bL.contains(var8) ? 1 : 0);
               }

               if (var10000 != 0) {
                  continue;
               }

               var14 = var2.slots.get(var8);
            }

            label70: {
               ItemStack var9 = ((Slot)var14).getItem();
               byte var15 = (byte)(var9.isEmpty() ? 1 : 0);
               if (!var5) {
                  if (var15 != 0) {
                     break label70;
                  }

                  var15 = (byte)(q(var2, 0, var3, var9) ? 1 : 0);
               }

               if (var5) {
                  return var15;
               }

               if (var15 != 0) {
                  return var8;
               }
            }

            if (!var5) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private void u(AbstractContainerMenu var1, int var2) {
      boolean var10000 = bP;
      Item var4 = ((Slot)var1.slots.get(var2)).getItem().getItem();
      boolean var3 = var10000;
      int var5 = this.p(var4);
      this.T(var1, var2);
      int var6 = Math.max(0, var5 - this.p(var4));
      Object var7 = this;
      if (!var3) {
         this.bL.add(var2);
         this.Wl += var6;
         if (var6 <= 0) {
            return;
         }

         var7 = var1.slots.get(var2);
      }

      if (((Slot)var7).getItem().isEmpty()) {
         this.b_--;
      }
   }

   private void p$V() {
      int var4 = 0;
      int var2 = this.Jj.player.tickCount;
      boolean var1 = bP;
      BlockPos var3 = this.WC;
      if (!var1) {
         label26:
         if (this.sQ) {
            a var5;
            label49: {
               label50: {
                  int var10000 = (this.U(var3) ? 1 : 0);
                  if (!var1) {
                     if (var10000 == 0) {
                        break label26;
                     }

                     var4 = var2;
                     if (var1) {
                        break label50;
                     }

                     var10000 = var2 - this.sj;
                  }

                  if (var10000 > 120) {
                     qt.P(this.bm);
                     this.k(false, "could not break the shulker box at " + var3.toShortString() + "; pick it up yourself");
                     return;
                  }

                  this.bq = Vec3.ZERO;
                  this.sW = false;
                  var5 = this;
                  if (var1) {
                     break label49;
                  }

                  var4 = (((this.R(var3) ? 1 : 0) != 0) ? 1 : 0);
               }

               if (var4 != 0) {
                  return;
               }

               var5 = this;
            }

            var5.D(var3);
            return;
         }

         qt.P(this.bm);
         this.WJ = ((com.larpclient.loader.features.q0.a.v)null).m;
         this.sj = var2;
      }
   }

   private void k(com.larpclient.loader.features.q0.a.c var1) {
      ItemEntity var12 = null;
      int var3 = this.Jj.player.tickCount;
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (this.p(this.bl) < this.sp) {
            AABB var4 = new AABB(this.WC).inflate(5.0);
            ItemEntity var5 = null;
            Iterator var6 = this.Jj.level.getEntitiesOfClass(ItemEntity.class, var4, var1x -> var1x.getItem().is(this.bl)).iterator();

            while (true) {
               if (var6.hasNext()) {
                  ItemEntity var7 = (ItemEntity)var6.next();
                  if (var2) {
                     break;
                  }

                  label106: {
                     var12 = var5;
                     label105:
                     if (!var2) {
                        if (var5 != null) {
                           var12 = var7;
                           if (var2) {
                              break label105;
                           }

                           if (!(var7.distanceToSqr(this.Jj.player) < var5.distanceToSqr(this.Jj.player))) {
                              break label106;
                           }
                        }

                        var12 = var7;
                     }

                     var5 = var12;
                  }

                  if (!var2) {
                     continue;
                  }
               }

               if (var3 - this.sj > 200) {
                  String var15;
                  label56: {
                     ItemEntity var10002 = var5;
                     if (!var2) {
                        if (var5 == null) {
                           var15 = "";
                           break label56;
                        }

                        var10002 = var5;
                     }

                     var15 = "; it lies at " + var10002.blockPosition().toShortString();
                  }

                  this.k(false, "the shulker box was not picked up" + var15);
                  return;
               }
               break;
            }

            if (var5 == null) {
               if (var3 - this.sj > 40) {
                  this.k(false, a(1806, 17507));
                  if (!var2) {
                     return;
                  }
               }

               this.t();
               this.h(a(1932, 13183));
               return;
            }

            label133: {
               int var13 = var3;
               if (!var2) {
                  if (var3 - this.sj < 15) {
                     break label133;
                  }

                  double var16;
                  var13 = (var16 = var5.distanceToSqr(this.Jj.player) - 1.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
               }

               label127: {
                  if (!var2) {
                     if (var13 < 0) {
                        break label133;
                     }

                     var10000 = this;
                     if (var2) {
                        break label127;
                     }

                     var13 = (this.b4.V() ? 1 : 0);
                  }

                  if (var13 == 0) {
                     BlockPos var10 = this.J();
                     BlockPos var11 = var5.blockPosition();
                     w.h var8 = new w.h(
                        Math.min(var11.getX(), var10.getX()) - 6,
                        Math.min(var11.getY(), var10.getY()) - 4,
                        Math.min(var11.getZ(), var10.getZ()) - 6,
                        Math.max(var11.getX(), var10.getX()) + 6,
                        Math.max(var11.getY(), var10.getY()) + 4,
                        Math.max(var11.getZ(), var10.getZ()) + 6
                     );
                     com.larpclient.loader.features.q0.w.v var9 = com.larpclient.loader.features.q0.w.q(
                        new y(var0 -> -1, false),
                        var10.getX(),
                        var10.getY(),
                        var10.getZ(),
                        w.o.d(
                           Set.of(com.larpclient.loader.features.q0.w.y(var11.getX(), var11.getY(), var11.getZ())),
                           var11.getX(),
                           var11.getY(),
                           var11.getZ(),
                           0.0
                        ),
                        var8,
                        ((com.larpclient.loader.features.q0.w.j)null).walking(16000)
                     );
                     if (var2) {
                        return;
                     }

                     if (!var9.found() || var9.steps().isEmpty()) {
                        this.t();
                        this.h(a(1837, -8186));
                        return;
                     }

                     this.b4.k(var9.steps());
                     this.sz = var11;
                     this.w = var11;
                  }

                  var10000 = this;
               }

               var10000.y();
               return;
            }

            this.t();
            this.h(a(1774, 23700));
            return;
         }

         var10000 = this;
      }

      var10000.k(this.sT == null, this.sT);
   }

   private void P(String var1) {
      boolean var2 = bP;
      this.sT = var1;
      if (!var2) {
         a var10000;
         label17: {
            if (this.sQ) {
               var10000 = this;
               if (var2) {
                  break label17;
               }

               if (this.U(this.WC)) {
                  this.WJ = ((com.larpclient.loader.features.q0.a.v)null).U;
                  this.sj = this.Jj.player.tickCount;
                  return;
               }
            }

            var10000 = this;
         }

         var10000.k(false, var1);
      }
   }

   private void I(String var1) {
      this.C = this.bA;
      gw.C(this.f(), a(2029, 27668), new Object[]{var1});
      this.o(var1);
   }

   private void k(boolean var1, String var2) {
      a var6 = null;
      boolean var3;
      int var4;
      boolean var10000 = bP;
      qt.P(this.bm);
      com.larpclient.rj.A(this.bm);
      this.b4.X();
      var3 = var10000;
      var4 = (var1 ? 1 : 0);
      label67:
      if (!var3) {
         label65:
         if (var1 != false) {
            label71: {
               a var5 = this;
               if (!var3) {
                  if (this.sa) {
                     var4 = this.Wl;
                     if (var3) {
                        break label67;
                     }

                     if (this.Wl != 0) {
                        break label65;
                     }
                     break label71;
                  }

                  var5 = this;
               }

               var4 = var5.rn;
               if (var3) {
                  break label67;
               }

               if (var5.rn != 0) {
                  break label65;
               }
            }

            var1 = (0 != 0);
            var2 = this.sa ? a(1807, 9360) : a(1834, -20796);
         }

         var4 = (var1 ? 1 : 0);
      }

      label49: {
         if (var4 != 0) {
            String var7;
            label46: {
               var6 = this;
               int var10001 = this.JG + 1;
               if (!var3) {
                  this.JG = var10001;
                  var6 = this;
                  if (this.sa) {
                     var7 = "moved " + this.Wl + " blocks into a shulker box to make room for " + R(this.J4) + ".";
                     break label46;
                  }

                  var10001 = this.rn;
               }

               var7 = "took " + var10001 + " blocks out of a shulker box.";
            }

            var6.c(var7);
            if (!var3) {
               break label49;
            }
         }

         this.I(var2);
      }

      gw.C(this.f(), a(1775, 25840), new Object[]{var1 != false ? a(1553, 20023) : a(1912, 3139), this.Wl, this.rn, var1 != false ? "" : " (" + var2 + ")"});
      this.WJ = null;
      this.WC = null;
      this.JM = null;
      this.sQ = false;
      this.sT = null;
      this.J4 = null;
      this.Wd.clear();
      this.bL.clear();
      this.bM = this.Jj.player.tickCount;
   }

   private void c$V() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.sQ) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.WC == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.M()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.U(this.WC)) {
            return;
         }

         gw.C(this.f(), a(1957, -8609), new Object[]{this.WC.toShortString()});
         this.c("your shulker box is still standing at " + this.WC.toShortString() + "; pick it up.");
         var10000 = this;
      }

      var10000.sQ = false;
   }

   private boolean O$Z() {
      double var2 = (Double)this.W5.getValue();
      double var4 = var2 * var2;
      String var6 = null;
      boolean var1 = bP;
      Iterator var7 = x5.Y().iterator();

      while (true) {
         if (var7.hasNext()) {
            x var8 = (x)var7.next();
            if (var1) {
               break;
            }

            if (var8.info() == null) {
               continue;
            }

            Player var9 = this.Jj.level.getPlayerByUUID(var8.info().getProfile().id());
            Player var10000 = var9;
            if (!var1) {
               if (var9 == null) {
                  continue;
               }

               var10000 = var9;
            }

            Minecraft var10001 = this.Jj;
            if (!var1) {
               if (var10000 == this.Jj.player) {
                  continue;
               }

               var10000 = var9;
               var10001 = this.Jj;
            }

            label41: {
               double var10 = var10000.distanceToSqr(var10001.player);
               if (!var1) {
                  if (!(var10 <= var4)) {
                     break label41;
                  }

                  var4 = var10;
               }

               var6 = var8.name() + " (" + (int)Math.sqrt(var10) + " blocks away)";
            }

            if (!var1) {
               continue;
            }
         }

         if (var6 == null) {
            return false;
         }

         this.JV = var6;
         break;
      }

      return true;
   }

   private void E$V() {
      net.minecraft.network.Connection var9 = null;
      boolean var1;
      a var7;
      label75: {
         int var2 = this.Jj.player.tickCount;
         var1 = bP;
         int var10000 = this.WF;
         if (!var1) {
            if (this.WF == -1000000000) {
               label78: {
                  this.t();
                  this.b4.X();
                  this.sK.W();
                  var7 = this;
                  if (!var1) {
                     qt.P(this.bm);
                     if (this.Jj.gui.screen() instanceof AbstractContainerScreen) {
                        this.Jj.player.closeContainer();
                     }

                     this.Jz = null;
                     var7 = this;
                     if (var1) {
                        break label78;
                     }

                     this.T = null;
                     var7 = this;
                  }

                  if (var7.bz.s()) {
                     this.bz.D(a(1988, 1888));
                  }

                  this.bR = null;
                  this.WF = var2 + (int)Math.round((Double)this.WI.getValue() * 20.0);
                  gw.C(this.f(), a(1694, 22915), new Object[]{this.JV, this.WI.getValue()});
                  var7 = this;
               }

               var7.c("staff nearby: " + this.JV + ". Stopping and logging off.");
            }

            var7 = this;
            if (var1) {
               break label75;
            }

            this.t();
            this.h("Staff nearby: " + this.JV);
            var10000 = var2;
         }

         if (var10000 < this.WF) {
            return;
         }

         var7 = this;
      }

      ClientPacketListener var3 = var7.Jj.getConnection();
      String var4 = "staff came near: " + this.JV;
      if (!this.Jd.isEmpty()) {
         var4 = var4 + ", " + this.Jd.size() + " temporary blocks left standing";
      }

      label53: {
         if (var3 != null) {
            var7 = this;
            if (var1) {
               break label53;
            }

            if (!this.Jj.isLocalServer()) {
               String var10;
               label48: {
                  gw.C(this.f(), a(1294, -29809), new Object[]{var4});
                  this.U("logged off, " + var4);
                  var9 = var3.getConnection();
                  var10 = this.Jh;
                  if (!var1) {
                     if (((String)this.Jh.getValue()).isBlank()) {
                        var10 = a(1999, -11571);
                        break label48;
                     }

                     var10 = (String)this.Jh.getValue();
                  }

                  var10 = var10;
               }

               var9.disconnect(Component.literal(var10));
               if (!var1) {
                  return;
               }
            }
         }

         gw.C(this.f(), a(1637, 24799), new Object[]{var4});
         var7 = this;
      }

      var7.U(var4 + " (singleplayer: not logged off)");
   }

   private boolean m$Z() {
      long var7 = 0;
      a var11 = null;
      int var2 = this.Jj.player.tickCount;
      boolean var1 = bP;

      int var10000;
      while (true) {
         if (!this.JT.isEmpty()) {
            var10000 = var2;
            if (var1 || var1) {
               break;
            }

            if (var2 - this.JT.peekFirst() > 1200) {
               this.JT.removeFirst();
               if (!var1) {
                  continue;
               }
            }
         }

         var10000 = (Boolean)this.Jp.getValue();
         break;
      }

      if (!var1) {
         label205:
         if (var10000 != 0) {
            a var5 = this;
            if (!var1) {
               if (this.JT.size() < 8) {
                  break label205;
               }

               var5 = this;
            }

            label194: {
               long var6 = var5.sV;
               if (!var1) {
                  if (var5.sV == 0L) {
                     var7 = Long.MAX_VALUE;
                     break label194;
                  }

                  var6 = System.currentTimeMillis();
               }

               var7 = var6 - this.sV;
            }

            long var3 = var7;
            var10000 = this.JT.size();
            if (!var1) {
               if (!b(var10000, var3, this.Wc)) {
                  var10000 = this.Wc;
                  if (!var1) {
                     if (this.Wc >= 3) {
                        if (var1) {
                           return this.JB;
                        }

                        if (!this.JB) {
                           this.JB = true;
                           gw.C(this.f(), a(2035, 8650), new Object[]{3});
                           this.c(a(1959, -23690));
                        }
                     }

                     var10000 = 0;
                  }

                  return (var10000 != 0);
               }

               var10000 = (this.Jj.isLocalServer() ? 1 : 0);
            }

            if (!var1) {
               label184:
               if (var10000 == 0) {
                  a var9 = this;
                  if (!var1) {
                     if (this.Jj.getCurrentServer() == null) {
                        break label184;
                     }

                     var9 = this;
                  }

                  if (!var1) {
                     if (var9.Jj.getConnection() == null) {
                        break label184;
                     }

                     var9 = this;
                  }

                  if (!var1) {
                     if (!var9.Jd.isEmpty()) {
                        return false;
                     }

                     var9 = this;
                  }

                  List var10 = var9.WV;
                  if (!var1) {
                     if (!var9.WV.isEmpty()) {
                        return false;
                     }

                     var10 = this.sX;
                  }

                  label229: {
                     if (!var1) {
                        if (!var10.isEmpty()) {
                           return false;
                        }

                        var11 = this;
                        if (var1) {
                           break label229;
                        }

                        var10 = this.WM;
                     }

                     if (!var10.isEmpty()) {
                        return false;
                     }

                     var11 = this;
                  }

                  if (!var1) {
                     if (!var11.JE.isEmpty()) {
                        return false;
                     }

                     var11 = this;
                  }

                  if (!var1) {
                     if (var11.J0 != null) {
                        return false;
                     }

                     var11 = this;
                  }

                  if (!var1) {
                     if (var11.m != null) {
                        return false;
                     }

                     var11 = this;
                  }

                  if (!var1) {
                     if (var11.T != null) {
                        return false;
                     }

                     var11 = this;
                  }

                  if (!var1) {
                     if (var11.bR != null) {
                        return false;
                     }

                     var11 = this;
                  }

                  if (!var1) {
                     if (var11.bz.s()) {
                        return false;
                     }

                     var11 = this;
                  }

                  if (!var1) {
                     if (var11.Jz != null) {
                        return false;
                     }

                     var11 = this;
                  }

                  if (!var1) {
                     if (var11.n) {
                        return false;
                     }

                     var11 = this;
                  }

                  Minecraft var12 = var11.Jj;
                  if (!var1) {
                     if (var11.Jj.gui.screen() instanceof AbstractContainerScreen) {
                        return false;
                     }

                     var12 = this.Jj;
                  }

                  boolean var13 = var12.player.onGround();
                  if (var1) {
                     return var13;
                  }

                  if (var13) {
                     return true;
                  }

                  return false;
               }

               var10000 = 0;
            }

            return (var10000 != 0);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public static boolean b(int var0, long var1, int var3) {
      boolean var4 = bP;
      int var10000 = var0;
      if (!var4) {
         if (var0 < 8) {
            return false;
         }

         long var5;
         var10000 = (var5 = var1 - 300000L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      }

      if (!var4) {
         if (var10000 < 0) {
            return false;
         }

         var10000 = var3;
      }

      return (boolean)(var4 ? (var10000 != 0) : var10000 < 3);
   }

   private void H$V() {
      int var1 = this.JT.size();
      this.W_ = this.Jj.getCurrentServer();
      this.W = 1;
      this.Wc++;
      this.sV = System.currentTimeMillis();
      this.sF = 0;
      this.bg = false;
      this.t();
      this.b4.X();
      this.Y.q();
      this.sK.W();
      gw.C(this.f(), a(1541, -15407), new Object[]{var1, 1200, this.W_.ip, this.Wc, 3, this.bA});
      this.c("the server took back " + var1 + " placed blocks in the last minute. Logging off and rejoining to sync up, then building on.");
      this.h(a(1616, 15935));
   }

   private void n$V() {
      a var10 = null;
      boolean var1 = bP;
      if (this.W != 0) {
         Minecraft var2 = Minecraft.getInstance();
         if (!var1) {
            if (this.P()) {
               long var3 = System.currentTimeMillis();
               if (!var1) {
                  if (this.W != 1) {
                     if (var2.level == null) {
                        this.bg = true;
                     }

                     Minecraft var8;
                     label153: {
                        a var7 = this;
                        if (!var1) {
                           label103:
                           if (this.W != 3) {
                              if (this.bg) {
                                 var8 = var2;
                                 if (var1) {
                                    break label153;
                                 }

                                 if (var2.level != null) {
                                    break label103;
                                 }
                              }

                              var8 = var2;
                              break label153;
                           }

                           var7 = this;
                        }

                        if (!var1) {
                           var7.W = 3;
                           if (var3 - this.Jq <= 120000L) {
                              return;
                           }

                           var7 = this;
                        }

                        var7.S(a(1760, -15373), true);
                        return;
                     }

                     if (var8.level != null) {
                        if (var3 - this.Jq > 120000L) {
                           this.S(a(1987, 13690), true);
                        }

                        return;
                     }

                     if (var3 - this.Jq > 120000L) {
                        this.S(a(1788, -18369), true);
                        return;
                     }

                     Screen var5 = var2.gui.screen();
                     int var9 = (var5 instanceof ConnectScreen ? 1 : 0);
                     if (!var1) {
                        if (var9 != 0) {
                           return;
                        }

                        long var12;
                        var9 = (var12 = var3 - this.sb) == 0L ? 0 : (var12 < 0L ? -1 : 1);
                     }

                     label137: {
                        if (!var1) {
                           if (var9 < 0) {
                              return;
                           }

                           var10 = this;
                           if (var1) {
                              break label137;
                           }

                           var9 = this.sF;
                        }

                        if (var9 >= 3) {
                           this.S(a(1879, 8701), true);
                           return;
                        }

                        this.sF++;
                        this.sb = var3 + 10000L;
                        var10 = this;
                     }

                     gw.C(var10.f(), a(1663, -2642), new Object[]{this.W_.ip, this.sF, 3});
                     var8 = var5;
                     if (!var1) {
                        var8 = (Minecraft)(var5 != null ? var5 : new JoinMultiplayerScreen(new TitleScreen()));
                     }

                     Object var6 = var8;
                     ConnectScreen.startConnecting((Screen)var6, var2, ServerAddress.parseString(this.W_.ip), this.W_, false, null);
                     return;
                  }

                  this.Jq = var3;
                  this.sb = var3 + 5000L;
                  this.W = 2;
               }

               Minecraft var10000 = var2;
               if (!var1) {
                  if (var2.level == null) {
                     return;
                  }

                  var10000 = var2;
               }

               if (!var1) {
                  if (var10000.getConnection() == null) {
                     return;
                  }

                  gw.C(this.f(), a(1857, 2572), new Object[]{this.W_.ip});
                  var10000 = var2;
               }

               var10000.disconnectFromWorld(Component.literal(a(2042, -31694)));
               return;
            }

            this.S(a(1842, 5797), false);
         }
      }
   }

   private void S(String var1, boolean var2) {
      gw.C(this.f(), a(2034, -24796), new Object[]{var1});
      boolean var10000 = bP;
      this.W = 0;
      boolean var3 = var10000;
      this.W_ = null;
      var10000 = this.P();
      if (!var3) {
         if (var10000) {
            this.rs = "it logged off to resync blocks and " + var1;
         }

         var10000 = var2;
      }

      if (var10000) {
         com.larpclient.t.i().i(a(1291, 13791), var1.substring(0, 1).toUpperCase(Locale.ROOT) + var1.substring(1), com.larpclient.t.c.m);
      }
   }

   private void S$V() {
      label32: {
         boolean var1;
         a var3;
         label33: {
            var1 = bP;
            long var4;
            int var10000 = (var4 = System.currentTimeMillis() - this.bS) == 0L ? 0 : (var4 < 0L ? -1 : 1);
            if (!var1) {
               if (var10000 < 0) {
                  break label32;
               }

               var3 = this;
               if (var1) {
                  break label33;
               }

               var10000 = (this.Jj.level.hasChunkAt(this.Jj.player.blockPosition()) ? 1 : 0);
            }

            if (var10000 == 0) {
               break label32;
            }

            this.bS = 0L;
            var3 = this;
         }

         String var2 = hu.n(var3.bm);
         if (!var1) {
            if (var2 != null) {
               this.U("turn off " + var2 + " first; one bot runs at a time");
               return;
            }

            gw.C(this.f(), a(1563, -24841), new Object[]{this.Wc, 3});
            this.c("rejoined; building on (relog " + this.Wc + " of 3 this build).");
            this.m();
         }

         return;
      }

      this.h(a(1868, -31065));
   }

   private void J(com.larpclient.loader.features.q0.a.c var1) {
      TreeMap var3 = new TreeMap();
      TreeMap var4 = new TreeMap();
      boolean var10000 = bP;
      MutableBlockPos var5 = new MutableBlockPos();
      int var6 = 0;
      boolean var2 = var10000;
      int var7 = 0;
      int var8 = 0;

      while (true) {
         if (var8 < var1.Y) {
            if (var2) {
               break;
            }

            label91: {
               com.larpclient.loader.features.q0.a.c var10 = var1;
               if (!var2) {
                  if (var1.t(var8) == null) {
                     break label91;
                  }

                  var10 = var1;
               }

               if (!var2) {
                  if (var10.V(var8) != com.larpclient.loader.features.q0.f.b.H) {
                     break label91;
                  }

                  var10 = var1;
               }

               if (var10.D[var1.f[var8]] != null) {
                  var6++;
                  if (!var2) {
                     break label91;
                  }
               }

               label69:
               if (!var2) {
                  if (this.I.contains(var8)) {
                     var7++;
                     if (!var2) {
                        break label69;
                     }
                  }

                  this.V(var1, var8, var5);
                  var3.merge(var5.getY(), 1, Integer::sum);
                  var4.merge(var1.t(var8).getBlock().getName().getString(), 1, Integer::sum);
               }
            }

            var8++;
            if (!var2) {
               continue;
            }
         }

         gw.C(this.f(), a(1567, 6168), new Object[]{var6, var7, var3, var4});
         var8 = 0;
         break;
      }

      int var9 = 0;

      while (var9 < var1.Y && var8 < 12) {
         label93: {
            com.larpclient.loader.features.q0.a.c var11 = var1;
            if (!var2) {
               if (var1.t(var9) == null) {
                  break label93;
               }

               var11 = var1;
            }

            com.larpclient.loader.features.q0.f.b var12 = var11.V(var9);
            label50:
            if (!var2) {
               if (var12 != com.larpclient.loader.features.q0.f.b.J) {
                  com.larpclient.loader.features.q0.f.b var13 = var1.V(var9);
                  if (var2) {
                     break label50;
                  }

                  if (var13 != com.larpclient.loader.features.q0.f.b.K) {
                     break label93;
                  }
               }

               this.V(var1, var9, var5);
            }

            gw.C(this.f(), a(1572, 16199), new Object[]{var5.toShortString(), this.Jj.level.getBlockState(var5), var1.t(var9)});
            var8++;
         }

         var9++;
         if (var2) {
            break;
         }
      }
   }

   private void k$V() {
      com.larpclient.t var22 = null;
      int var13 = 0;
      int var15 = 0;
      ArrayList var21 = null;
      boolean var1;
      com.larpclient.loader.features.q0.a.c var2;
      com.larpclient.loader.features.q0.a.c var10000;
      var2 = this.rC;
      var1 = bP;
      var10000 = var2;
      label222:
      if (!var1) {
         if (var2 != null) {
            var10000 = var2;
            if (var1) {
               break label222;
            }

            if (var2.Y <= 200000) {
               this.b(var2, var2.Y);
            }
         }

         var10000 = var2;
      }

      label215: {
         if (!var1) {
            if (var10000 == null) {
               var13 = 0;
               break label215;
            }

            var10000 = var2;
         }

         var13 = var10000.q(com.larpclient.loader.features.q0.f.b.H);
      }

      int var3;
      label209: {
         var3 = var13;
         var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               var15 = 0;
               break label209;
            }

            var10000 = var2;
         }

         var15 = var10000.q(com.larpclient.loader.features.q0.f.b.K) + var2.q(com.larpclient.loader.features.q0.f.b.J);
      }

      int var4 = var15;
      if (!var1) {
         if (var2 != null) {
            this.J(var2);
         }

         gw.C(this.f(), a(1793, 31262), new Object[]{String.format(Locale.ROOT, a(1882, -15288), this.J5), this.rI, this.rO});
      }

      String var5 = hu.s(System.currentTimeMillis() - this.WQ);
      TreeMap var6 = new TreeMap();

      for (String var8 : this.ss.values()) {
         var6.merge(var8, 1, Integer::sum);
         if (var1) {
            break;
         }
      }

      StringBuilder var11 = new StringBuilder(this.Jv == null ? a(1657, 5575) : this.Jv.p())
         .append(a(1748, -24841))
         .append(var5)
         .append(a(1931, -6983))
         .append(this.bA)
         .append(a(1664, -16270));
      a var16 = this;
      if (!var1) {
         if (this.J_ > 0) {
            var11.append(a(1931, -6983)).append(this.J_).append(a(1725, 5325));
         }

         var16 = this;
      }

      if (!var1) {
         if (!var16.rF.isEmpty()) {
            StringBuilder var17 = var11;
            String var10001 = a(1931, -6983);
            if (!var1) {
               var17 = var11.append(var10001).append(this.rF.size());
               var10001 = this.rF.size() == 1 ? a(1906, 11199) : a(1738, -17543);
            }

            var17.append(var10001).append(a(1803, -13148));
         }

         var16 = this;
      }

      if (!var1) {
         if (var16.V > 0) {
            StringBuilder var18 = var11;
            String var23 = a(1931, -6983);
            if (!var1) {
               var18 = var11.append(var23).append(this.V);
               var23 = this.V == 1 ? a(1910, -29440) : a(1915, -2484);
            }

            var18.append(var23);
         }

         var16 = this;
      }

      if (!var1) {
         if (var16.JO > 0) {
            var11.append(a(1282, -23643)).append(this.JO).append(a(1871, 6392)).append(com.larpclient.loader.features.q0.t.T(this.bG));
         }

         var16 = this;
      }

      int var19 = var16.g;
      if (!var1) {
         if (var16.g > 0) {
            StringBuilder var20 = var11;
            String var24 = a(1931, -6983);
            if (!var1) {
               var20 = var11.append(var24).append(this.g);
               var24 = this.g == 1 ? a(1864, 5652) : a(1908, -5741);
            }

            var20.append(var24);
         }

         var19 = var3;
      }

      if (!var1) {
         if (var19 > 0) {
            var11.append(a(1931, -6983)).append(var3).append(a(1720, 2990));
         }

         var19 = this.Z;
      }

      if (!var1) {
         if (var19 > 0) {
            var11.append(a(1931, -6983)).append(this.Z).append(a(1776, -17957));
         }

         var19 = (var6.isEmpty() ? 1 : 0);
      }

      label226: {
         if (!var1) {
            if (var19 == 0) {
               ArrayList var12 = new ArrayList();

               for (Entry var10 : var6.entrySet()) {
                  var21 = var12;
                  if (var1) {
                     break label226;
                  }

                  var12.add(var10.getValue() + " " + (String)var10.getKey());
                  if (var1) {
                     break;
                  }
               }

               var11.append(a(1550, 13377)).append(String.join(a(1931, -6983), var12)).append(')');
            }

            var19 = var4;
         }

         if (var19 > 0) {
            var11.append(a(1931, -6983)).append(var4).append(a(1895, 8060));
         }

         String var26;
         label167: {
            int var10002 = var3;
            if (!var1) {
               if (var3 <= 0) {
                  var26 = "";
                  break label167;
               }

               var10002 = var3;
            }

            var26 = ", " + var10002 + " missing";
         }

         this.W8 = "Last run: " + this.bA + " placed" + var26;
         this.c(var11 + ".");
         gw.C(this.f(), a(1777, -14417), new Object[]{var11});
         if (var1) {
            return;
         }

         var21 = this.Js.getValue();
      }

      if ((Boolean)var21) {
         String var25;
         String var28;
         label156: {
            var22 = com.larpclient.t.i();
            var25 = a(1676, 31884);
            a var27 = this;
            if (!var1) {
               if (this.Jv == null) {
                  var28 = a(1919, -15279);
                  break label156;
               }

               var27 = this;
            }

            var28 = var27.Jv.p();
         }

         String var29;
         label150: {
            int var10004 = var3;
            if (!var1) {
               if (var3 <= 0) {
                  var29 = "";
                  break label150;
               }

               var10004 = var3;
            }

            var29 = ", " + var10004 + " missing";
         }

         var22.p(var25, var28 + " done in " + var5 + var29, var3 > 0 ? com.larpclient.t.c.m : com.larpclient.t.c.O, 8000L);
      }

      this.sP = false;
      this.z();
   }

   private boolean L$Z() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.r6 == this.sr) {
            return true;
         }

         var10000 = this;
      }

      var10000.r6 = this.sr;
      return false;
   }

   public void aimAt(Vec3 var1, float var2) {
      boolean var3 = bP;
      a var10000 = this;
      if (!var3) {
         if (!q7.i(this.bm)) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.u$Z()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.L$Z()) {
            return;
         }

         var10000 = this;
      }

      float[] var4 = h_.J(var10000.Jj.player.getEyePosition(), var1);
      float[] var5 = this.Y.C(this.Jj.player.getYRot(), this.Jj.player.getXRot(), var4[0], var4[1], false);
      h_.S(this.bm, com.larpclient.h_.d.P, var5[0], var5[1], 1.0);
   }

   public void aimPlacement(float var1, float var2) {
      boolean var3 = bP;
      a var10000 = this;
      if (!var3) {
         if (this.u$Z()) {
            return;
         }

         var10000 = this;
      }

      int var6 = var10000.L();
      if (!var3) {
         if (var6 != 0) {
            return;
         }

         double var7;
         var6 = (var7 = Math.hypot(Mth.wrapDegrees(var1 - this.Jj.player.getYRot()), var2 - this.Jj.player.getXRot()) - 1.6F) == 0.0
            ? 0
            : (var7 < 0.0 ? -1 : 1);
      }

      if (!var3) {
         var6 = var6 < 0 ? 1 : 0;
      }

      int var4 = var6;
      float[] var5 = this.Y.g(this.Jj.player.getYRot(), this.Jj.player.getXRot(), var1, var2, (var4 != 0), true);
      h_.S(this.bm, com.larpclient.h_.d.P, var5[0], var5[1], 1.0);
   }

   private void v(Vec3 var1) {
      Vec3 var9 = null;
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (!q7.i(this.bm)) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.u$Z()) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.L$Z()) {
            return;
         }

         var10000 = this;
      }

      Vec3 var4;
      label48: {
         Vec3 var3;
         label62: {
            var3 = var10000.Jj.player.getEyePosition();
            var4 = var1.add(0.0, 0.6 - this.bt + 0.12 * Math.sin(this.Jj.player.tickCount * 0.09 + this.rM), 0.0);
            var10000 = this;
            if (!var2) {
               if (this.sz == null) {
                  break label62;
               }

               var10000 = this;
            }

            int var8 = var10000.b4.q().size();
            if (!var2) {
               if (var8 > 2) {
                  break label62;
               }

               var9 = var3;
               if (var2) {
                  break label48;
               }

               double var10;
               var8 = (var10 = var3.distanceToSqr(Vec3.atCenterOf(this.sz)) - 64.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            }

            if (var8 <= 0) {
               var9 = this.b4.c();
               if (var2) {
                  break label48;
               }

               if (com.larpclient.loader.features.q0.c.M(var9, Vec3.atCenterOf(this.sz).subtract(var3))) {
                  var4 = Vec3.atCenterOf(this.sz);
               }
            }
         }

         var9 = var3;
      }

      float[] var5 = h_.J(var9, var4);
      float[] var6 = this.Y.C(this.Jj.player.getYRot(), this.Jj.player.getXRot(), var5[0], var5[1], false);
      h_.S(this.bm, com.larpclient.h_.d.P, var6[0], var6[1], 1.0);
   }

   private boolean i$Z() {
      return ((String)this.sC.getValue()).equals(a(1969, -996));
   }

   public boolean wantsView() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (!this.i$Z()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.sP) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.Q$Z()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Jj.player == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Jj.player != this.W9) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.b4.V()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.J0 != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.T != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.bR != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.Jz != null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.JV != null) {
            return false;
         }

         var10000 = this;
      }

      label59:
      if (!var1) {
         if (var10000.b7 == null) {
            var10000 = this;
            if (var1) {
               break label59;
            }

            if (this.Jj.player.tickCount - this.bM >= 10) {
               return false;
            }
         }

         var10000 = this;
      }

      boolean var2 = var10000.t$Z();
      return var1 ? var2 : !var2;
   }

   private boolean u$Z() {
      boolean var1 = bP;
      boolean var10000 = this.i$Z();
      if (!var1) {
         if (var10000) {
            com.larpclient.qe.i var2 = qe.E$qei();
            com.larpclient.qe.i var3 = var2;
            if (!var1) {
               if (var2 == com.larpclient.qe.i.B) {
                  return true;
               }

               var3 = var2;
            }

            if (var3 == com.larpclient.qe.i.o) {
               var10000 = this.wantsView();
               if (var1) {
                  return var10000;
               }

               if (!var10000) {
                  return true;
               }
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public Input steeringKeys() {
      int var8 = 0;
      a var2 = this;
      boolean var1 = bP;
      int var3 = qe.E() == com.larpclient.qe.i.o ? 1 : 0;
      a var10000 = var2;
      if (!var1) {
         if (!var2.Q$Z()) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.sP) {
            return null;
         }

         var10000 = this;
      }

      Minecraft var6 = var10000.Jj;
      if (!var1) {
         if (var10000.Jj.player == null) {
            return null;
         }

         var6 = this.Jj;
      }

      if (!var1) {
         if (var6.player != var2.W9) {
            return null;
         }

         var6 = this.Jj;
      }

      int var7 = var6.player.tickCount;
      if (!var1) {
         if (var6.player.tickCount != var2.ri) {
            return null;
         }

         var7 = (qe.q() ? 1 : 0);
      }

      if (!var1) {
         if (var7 != 0) {
            return null;
         }

         var7 = (p7.U() ? 1 : 0);
      }

      label123:
      if (!var1) {
         if (var7 != 0) {
            var7 = var3;
            if (var1) {
               break label123;
            }

            if (var3 == 0) {
               return null;
            }
         }

         var7 = (this.Jj.gui.screen() instanceof AbstractContainerScreen ? 1 : 0);
      }

      if (!var1) {
         if (var7 != 0) {
            return null;
         }

         var7 = (h_.D() ? 1 : 0);
      }

      label114:
      if (!var1) {
         if (var7 != 0) {
            var7 = (h_.P(com.larpclient.h_.d.P) ? 1 : 0);
            if (var1) {
               break label114;
            }

            if (var7 == 0) {
               return null;
            }
         }

         double var9;
         var7 = (var9 = var2.bq.lengthSqr() - 1.0E-6) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      }

      if (!var1) {
         var7 = var7 > 0 ? 1 : 0;
      }

      int var4;
      var4 = var7;
      var8 = var3;
      label84:
      if (!var1) {
         if (var3 != 0) {
            var8 = var4;
            if (var1) {
               break label84;
            }

            if (var4 != 0) {
               return null;
            }
         }

         var8 = var4;
      }

      label77:
      if (!var1) {
         if (var8 == 0) {
            var8 = (((var2.sI ? 1 : 0) != 0) ? 1 : 0);
            if (var1) {
               break label77;
            }

            if (!var2.sI) {
               var8 = (((var2.sW ? 1 : 0) != 0) ? 1 : 0);
               if (var1) {
                  break label77;
               }

               if (!var2.sW) {
                  return null;
               }
            }
         }

         var8 = var4;
      }

      Input var5 = var8 != 0 ? var2.Y.w(this.Jj.player.getYRot(), var2.bq) : new Input(false, false, false, false, false, false, false);
      return new Input(var5.forward(), var5.backward(), var5.left(), var5.right(), var2.sI, var2.sW, var2.JJ);
   }

   private void c(String var1) {
      boolean var2 = bP;
      a var10000 = this;
      if (!var2) {
         if (this.Jj == null) {
            return;
         }

         var10000 = this;
      }

      Minecraft var3 = var10000.Jj;
      if (!var2) {
         if (var10000.Jj.player == null) {
            return;
         }

         var3 = this.Jj;
      }

      var3.player.sendSystemMessage(Component.literal("Larp Auto Builder: " + var1));
   }

   private void o(String var1) {
      if (!var1.equals(this.G)) {
         this.G = var1;
         this.c(var1 + ".");
      }
   }

   private void U(String var1) {
      boolean var2 = bP;
      gw.C(this.f(), a(1833, 20911), new Object[]{var1});
      if (!var2) {
         a var10000;
         label22: {
            this.c$V();
            if (this.rC != null) {
               var10000 = this;
               if (var2) {
                  break label22;
               }

               if (this.Jj.level != null) {
                  var10000 = this;
                  if (var2) {
                     break label22;
                  }

                  if (this.rC.Y <= 200000) {
                     this.b(this.rC, this.rC.Y);
                     this.J(this.rC);
                  }
               }
            }

            this.c("stopped, " + var1 + ".");
            com.larpclient.t.i().i(a(2030, 2757), var1.substring(0, 1).toUpperCase(Locale.ROOT) + var1.substring(1), com.larpclient.t.c.m);
            this.h("Stopped: " + var1);
            this.W8 = "Stopped: " + var1;
            this.sP = false;
            var10000 = this;
         }

         var10000.z();
      }
   }

   private int V$I() {
      int var10000;
      label25: {
         com.larpclient.loader.features.q0.a.c var2 = this.rC;
         boolean var1 = bP;
         if (var2 != null) {
            var10000 = this.Jw;
            if (var1) {
               break label25;
            }

            if (this.Jw > 0) {
               var10000 = var2.q(com.larpclient.loader.features.q0.f.b.H);
               break label25;
            }
         }

         var10000 = (this.sP ? 1 : 0);
         if (!var1) {
            var10000 = this.sP ? 0 : 100;
         }

         return var10000;
      }

      int var3 = var10000;
      return Math.clamp(Math.round(100.0 * (this.Jw - Math.min(this.Jw, var3)) / this.Jw), 0, 100);
   }

   private String w$String() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.n) {
            return this.z$String();
         }

         var10000 = this;
      }

      return var10000.V$I() + "% done, " + this.bA + " placed, " + hu.s(System.currentTimeMillis() - this.WQ);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void draw() {

      float var26 = 0;
      a var21 = null;
      int[] var23 = null;
      boolean var1 = bP;
      Boolean var10000 = this;
      if (!var1) {
         if (!this.M()) {
            return;
         }

         var10000 = (Boolean)this.rg.getValue();
      }

      label143: {
         var10000 = var10000;
         if (!var1) {
            if (var10000) {
               this.L$V();
            }

            var21 = this;
            if (var1) {
               break label143;
            }

            var10000 = (Boolean)this.s5.getValue();
         }

         if (!var10000) {
            return;
         }

         var21 = this;
      }

      com.larpclient.loader.features.q0.a.c var2 = var21.rC;
      a var22 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var22 = (a)var2.o;
      }

      if (var22 == this.Jj.level) {
         try {
            int var3 = mk.J(0.25);
            Gizmos.cuboid(new AABB(var2.z, var2.S, var2.T, var2.W + 1, var2.L + 1, var2.q + 1), GizmoStyle.stroke(gb.n(var3, 0.8), 1.5F));
            com.larpclient.pl.f var4 = var2.N;
            Gizmos.cuboid(
                  new AABB(var4.originX(), var4.originY(), var4.originZ(), var4.originX() + 1, var4.originY() + 1, var4.originZ() + 1).inflate(0.04),
                  GizmoStyle.strokeAndFill(-14249, 2.0F, 1090504791)
               )
               .setAlwaysOnTop();
            byte var5 = (Boolean)this.Wr.getValue();
            int[] var6 = var2.k;
            int var7 = var6.length;
            int var8 = 0;

            label146: {
               while (true) {
                  if (var8 < var7) {
                     var23 = var6;
                     if (var1) {
                        break;
                     }

                     int var9 = var6[var8];
                     if (var9 < var2.Y) {
                        com.larpclient.loader.features.q0.f.b var10 = var2.V(var9);

                        int var11 = switch (((com.larpclient.loader.features.q0.a)null).k.q[var10.ordinal()]) {
                           case 1 -> var3;
                           case 2 -> -45747;
                           case 3 -> -24765;
                           case 4 -> {
                              yield var5;
                              if (!var1) {
                                 yield var5 != 0 ? -11870592 : 0;
                              }
                           }
                           case 5 -> 0;
                           default -> throw new MatchException(null, null);
                        };
                        if (var11 != 0) {
                           BlockPos var12;
                           label114: {
                              var12 = var2.u(var9);
                              com.larpclient.loader.features.q0.f.b var25 = var10;
                              if (!var1) {
                                 if (var10 == com.larpclient.loader.features.q0.f.b.H) {
                                    var26 = 0.12F;
                                    break label114;
                                 }

                                 var25 = var10;
                              }

                              var26 = var25 == com.larpclient.loader.features.q0.f.b.g ? 0.08F : 0.3F;
                           }

                           float var13 = var26;
                           Gizmos.cuboid(new AABB(var12).deflate(0.03), GizmoStyle.strokeAndFill(gb.n(var11, 0.55), 1.0F, gb.n(var11, var13)));
                        }
                     }

                     var8++;
                     if (!var1) {
                        continue;
                     }
                  }

                  var23 = this;
                  if (!var1) {
                     if (!this.sP) {
                        return;
                     }

                     var22 = this;
                     if (var1) {
                        break label146;
                     }

                     var23 = this.r3.getValue();
                  }
                  break;
               }

               if (!(Boolean)var23) {
                  return;
               }

               var22 = this;
            }

            com.larpclient.loader.features.q0.z.u var15 = var22.b7;
            if (var15 != null) {
               Gizmos.cuboid(
                     new AABB(new BlockPos(var15.x(), var15.y(), var15.z())).inflate(0.01), GizmoStyle.strokeAndFill(gb.n(var3, 1.0), 2.0F, gb.n(var3, 0.25))
                  )
                  .setAlwaysOnTop();
            }

            var22 = this;
            if (!var1) {
               if (!this.b4.V()) {
                  return;
               }

               var22 = this;
            }

            Vec3 var16 = var22.Jj.player.position().add(0.0, 0.05, 0.0);

            for (com.larpclient.loader.features.q0.w.s var18 : this.b4.q()) {
               Vec3 var19 = new Vec3(var18.x() + 0.5, var18.y() + 0.05, var18.z() + 0.5);
               if (var1) {
                  break;
               }

               Gizmos.line(var16, var19, gb.n(var3, 0.85), 2.0F).setAlwaysOnTop();
               var16 = var19;
               if (var1) {
                  break;
               }
            }
         } catch (RuntimeException var14) {
            gw.f(this.f(), a(1619, -10113), var14);
         }
      }
   }

   private void L$V() {
      a var12 = null;
      byte var10000 = (byte)(bP ? 1 : 0);
      List var2 = this.I();
      boolean var1 = (var10000 != 0);
      if (!var2.isEmpty()) {
         try {
            String var3 = this.N();
            double var4 = Math.max(32.0, (Double)this.bD.getValue());

            for (i var7 : var2) {
               if (var1) {
                  break;
               }

               label74: {
                  var10000 = var7.dimension().equals(var3);
                  if (!var1) {
                     if (var10000 == 0) {
                        continue;
                     }

                     var12 = this;
                     if (var1) {
                        break label74;
                     }

                     double var15;
                     var10000 = (byte)((var15 = this.Jj.player.distanceToSqr(Vec3.atCenterOf(var7.pos())) - var4 * var4) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1));
                  }

                  if (var10000 > 0) {
                     continue;
                  }

                  var12 = this;
               }

               label56: {
                  label76: {
                     if (!var1) {
                        if (var12.WH == null) {
                           break label76;
                        }

                        var12 = this;
                     }

                     var10000 = (byte)((byte)(var12.WH.equals(var7) ? 1 : 0) ? 1 : 0);
                     if (var1) {
                        break label56;
                     }

                     if (var10000 != 0) {
                        var10000 = 1;
                        break label56;
                     }
                  }

                  var10000 = 0;
               }

               byte var8 = var10000;
               var10000 = var8;
               if (!var1) {
                  var10000 = (byte)(var8 != 0 ? -11870592 : -10443270);
               }

               byte var9 = var10000;
               Gizmos.cuboid(new AABB(var7.pos()).inflate(0.02), GizmoStyle.strokeAndFill(gb.n(var9, 0.9), 2.0F, gb.n(var9, 0.12))).setAlwaysOnTop();
               if (var1) {
                  break;
               }
            }
         } catch (RuntimeException var10) {
            gw.f(this.f(), a(1730, -6466), var10);
         }
      }
   }

   public com.larpclient.hu.g hudCard() {
      boolean var8 = false;
      boolean var1;
      a var6;
      label112: {
         var1 = bP;
         Object var10000 = this;
         if (!var1) {
            if (!this.M()) {
               return null;
            }

            var6 = this;
            if (var1) {
               break label112;
            }

            var10000 = this.rd.getValue();
         }

         if (!(Boolean)var10000) {
            return null;
         }

         var6 = this;
      }

      if (!var1) {
         if (!var6.sP) {
            return null;
         }

         var6 = this;
      }

      if (!var1) {
         if (!var6.Q$Z()) {
            return null;
         }

         var6 = this;
      }

      if (!var1) {
         if (var6.Jj.level != this.rV) {
            return null;
         }

         var6 = this;
      }

      com.larpclient.loader.features.q0.a.c var2;
      label85: {
         label114: {
            var2 = var6.rC;
            com.larpclient.loader.features.q0.a.c var7 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label114;
               }

               var7 = var2;
            }

            var8 = var7.O;
            if (var1) {
               break label85;
            }

            if (var7.O) {
               var8 = true;
               break label85;
            }
         }

         var8 = false;
      }

      boolean var3 = var8;
      String var4 = rT.matcher(((String)this.WB.getValue()).trim()).replaceFirst("");
      String var5 = this.T();
      return this.n
         ? new com.larpclient.hu.g(
            "Stocking " + (var4.isEmpty() ? a(1559, -31236) : var4),
            "",
            var5 != null && !var5.isBlank() ? var5 : a(1701, 16767),
            r(this.rl) + " put away",
            -1.0
         )
         : new com.larpclient.hu.g(
            var4.isEmpty() ? a(1536, 28405) : var4,
            var3 ? this.V$I() + "%" : "",
            var5 != null && !var5.isBlank() ? var5 : a(1784, 11076),
            this.bA + " placed" + (var3 ? ", " + var2.q(com.larpclient.loader.features.q0.f.b.H) + " missing" : ""),
            var3 ? this.V$I() / 100.0 : -1.0
         );
   }

   public pl previewSchematic() {
      boolean var1 = bP;
      a var10000 = this;
      if (!var1) {
         if (this.Q) {
            return null;
         }

         var10000 = this;
      }

      return var10000.Jv;
   }

   public String previewEmpty() {
      boolean var10000 = bP;
      String var2 = ((String)this.WB.getValue()).trim();
      boolean var1 = var10000;
      a var3 = this;
      if (!var1) {
         if (this.r1) {
            return "Loading " + var2;
         }

         var3 = this;
      }

      String var4 = var3.WK;
      if (!var1) {
         if (var3.WK != null) {
            String var5 = var2;
            if (!var1) {
               var5 = var2.isEmpty() ? a(2039, 30156) : var2;
            }

            return "Could not load " + var5 + ": " + this.WK;
         }

         var4 = a(2043, -6097);
      }

      return var4;
   }

   public boolean running() {
      return this.sP;
   }

   public int placedCount() {
      return this.bA;
   }

   public pl schematic() {
      return this.Jv;
   }

   public String loadError() {
      return this.WK;
   }

   public boolean loading() {
      return this.r1;
   }

   public int[] counts() {
      com.larpclient.loader.features.q0.a.c var2 = this.rC;
      boolean var1 = bP;
      Object var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!((com.larpclient.loader.features.q0.a.c)var10000).O) {
            return null;
         }

         var10000 = var2.v.clone();
      }

      return (int[])var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private final class t extends com.larpclient.module.i {
      private static  String[] c;
      private static  String[] d;

      t() {
         super("File", "A .litematic or .schem file from the schematics folder. New files appear here by themselves", "No schematic", new String[]{"No schematic"});
      }

      public String getValue() {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         String var2 = ((String)a.this.WB.getValue()).trim();
         boolean var1 = var10000;
         String var3 = var2;
         if (!var1) {
            var3 = !var2.isEmpty() && !a.this.Q ? var2 : "No schematic";
         }

         return var3;
      }

      public boolean acceptsValue(String var1) {
         return true;
      }

      public void setValue(String var1) {
         a.this.j(var1);
      }

      public boolean isSearchable() {
         boolean var1 = com.larpclient.loader.features.q0.a.bP;
         int var10000 = this.e().size();
         if (!var1) {
            var10000 = var10000 > 8 ? 1 : 0;
         }

         return (var10000 != 0);
      }

      public String getModeLabel(String var1) {
         return var1.replaceFirst("(?i)\\.(litematic|schem|schematic)$", "");
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   public enum u {
      d(),
      t(),
      e();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum b { E, H, M, Q, Z, l, q }

   public enum e { F, h, w }

   public static class i { public i(Object... args) {} 
    public static boolean dimension(Object... args) { return false; }

    public static boolean pos(Object... args) { return false; }
}

   public enum j { N, S, i, n }

   public enum l { B, W, q }

   public static class n { public n(Object... args) {} 
    public static int count(Object... args) { return 0; }

    public static int layer(Object... args) { return 0; }
}

   public static class p { public p(Object... args) {} 
    public static int layer(Object... args) { return 0; }

    public static <T> T lack(Object... args) { return null; }

    public static <T> T keep(Object... args) { return null; }
}

   public static class q { public q(Object... args) {} 
    public static boolean file(Object... args) { return false; }

    public static <T> T schematic(Object... args) { return null; }

    public static <T> T error(Object... args) { return null; }
}

   public enum v { R, U, f, m, q }

   public enum z { a, e, m }

   /** Placeholder for the missing schematic-cache class a$c; distinct from n6.c settings. */
   public static final class c {
      public final pl R;
      public final com.larpclient.pl.f N;
      public int z, S, T, W, L, q, Y, y;
      public boolean O;
      public long[] B = new long[0];
      public int[] f = new int[0];
      public int[] d = new int[0];
      public int[] m = new int[0];
      public int[] k = new int[0];
      public int[] X = new int[com.larpclient.loader.features.q0.f.b.values().length];
      public int[] v = new int[com.larpclient.loader.features.q0.f.b.values().length];
      public byte[] h = new byte[0];
      public String[] D = new String[0];
      public BlockState[] Q = new BlockState[0];
      public final Map<Object, int[]> I = new HashMap<>();
      public final java.util.ArrayDeque<long[]> e = new java.util.ArrayDeque<>();
      public ClientLevel o;

      public c(pl schematic, com.larpclient.pl.f placement) { this.R = schematic; this.N = placement; }
      public int q(com.larpclient.loader.features.q0.f.b state) { return 0; }
      public com.larpclient.loader.features.q0.f.b V(int index) { return com.larpclient.loader.features.q0.f.b.n; }
      public BlockState t(int index) { return null; }
      public BlockPos u(int index) { return BlockPos.ZERO; }
      public int C(int x, int y, int z) { return -1; }
      public int Z(int x, int y, int z) { return -1; }
      public boolean N(int index) { return false; }
      public com.larpclient.loader.features.q0.q.m f() {
         return new com.larpclient.loader.features.q0.q.m(z, S, T, W, L, q);
      }
   }
}
