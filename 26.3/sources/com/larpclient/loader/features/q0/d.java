package com.larpclient.loader.features.q0;

import com.larpclient.ek;
import com.larpclient.g8;
import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.h6;
import com.larpclient.h_;
import com.larpclient.hu;
import com.larpclient.mk;
import com.larpclient.p7;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.qe;
import com.larpclient.qt;
import com.larpclient.rh;
import com.larpclient.rj;
import com.larpclient.rm;
import com.larpclient.rx;
import com.larpclient.si;
import com.larpclient.t;
import com.larpclient.hu.g;
import com.larpclient.loader.pa;
import com.larpclient.loader.features.q0.d.l;
import com.larpclient.loader.features.q0.x.p;
import com.larpclient.module.Module;
import com.larpclient.module.i;
import com.larpclient.module.w0;
import com.larpclient.module.z;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.CrossbowAttackMob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class d implements pa {
   public static  List<String> pt;
   public static final double p7 = 28.0;
   public static final int p5 = 900;
   public static final long n = 120000L;
   public static final long pm = 360000L;
   public static final long nH = 60000L;
   public static final int V = 3;
   public static final int z = 16000;
   private i ny;
   private z l;
   private com.larpclient.module.q g;
   private com.larpclient.module.q nS;
   private com.larpclient.module.q c;
   private com.larpclient.module.q pU;
   private com.larpclient.module.q pd;
   private z R;
   private i pv;
   private com.larpclient.module.q pf;
   private com.larpclient.module.q p1;
   private com.larpclient.module.q k;
   private com.larpclient.module.q pX;
   private final h6 pp = new h6();
   private u pT;
   private s nX;
   private final m pY = new m();
   private final m.z E = new m.z();
   private final ConcurrentLinkedQueue<String> J = new ConcurrentLinkedQueue<>();
   private com.larpclient.si.n pa = com.larpclient.si.n.D;
   private com.larpclient.si.n d = com.larpclient.si.n.L;
   private boolean x;
   private Object pl;
   private Object B;
   private Object q;
   private long pV = -1L;
   private String H;
   private String ne;
   private final List<String> pb = new ArrayList<>();
   private boolean px;
   private int f;
   private int pK;
   private long U;
   private long t;
   private long C;
   private long pI = -2305843009213693952L;
   private long p_ = -1L;
   private String K;
   private boolean nE;
   private Vec3 pE;
   private int pS;
   private int L;
   private int W;
   private int pJ;
   private final Map<String, Integer> pQ = new TreeMap<>();
   private final Map<Long, Integer> A = new HashMap<>();
   private final Set<Long> pL = new HashSet<>();
   private boolean pH;
   private boolean j;
   private boolean D;
   private LivingEntity u;
   private int ph;
   private String Y = "";
   private double ps = Double.MAX_VALUE;
   private final List<double[]> pw = new ArrayList<>();
   private long pj = -1L;
   private float n5 = 20.0F;
   private double[] o;
   private int pr;
   private BlockPos Q;
   private int p0;
   private int X;
   private int pi;
   private int pC;
   private int pD;
   private int h;
   private int pF;
   private int e;
   private boolean pu;
   private boolean M;
   private long I;
   private long py = -2305843009213693952L;
   private int p;
   private int pc = -1000;
   private final Set<Long> pe = new HashSet<>();
   private final Set<Long> pP = new HashSet<>();
   private Boolean F;
   private final Set<BlockPos> p2 = new HashSet<>();
   private int p3;
   private int P;
   private int pq;
   private int m;
   private int p6;
   private int b = -1;
   private int pn;
   private int pR;
   private BlockPos N;
   private String p8;
   private int r;
   private int i;
   private int w;
   private int pM = -1;
   private int a;
   private int v;
   private long p4;
   public static final long Z = 300000L;
   private d.f G = d.f.s;
   private float po;
   private float pZ;
   private Vec3 pz;
   private int pg;
   private int S = -1000;
   private Vec3 pA;
   private Vec3 y = Vec3.ZERO;
   private boolean pG;
   private boolean pW;
   private boolean s;
   private int pO = Integer.MIN_VALUE;
   private String O = "";
   private long pN;
   private final List<BlockPos> T = new ArrayList<>();
   private long pB;
   private si pk;
   private Minecraft p9 = Minecraft.getInstance();
   private static  String[] ab;
   private static  String[] bb;

   private Minecraft p() {
      return this.p9 = Minecraft.getInstance();
   }

   private boolean y() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.p9 == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.p9.player == null) {
            return false;
         }

         var10000 = this;
      }

      return var10000.p9.level != null;
   }

   private boolean E() {
      return this.pk.h();
   }

   private String h() {
      return this.pk.W();
   }

   private void o(String var1) {
      this.pk.o(var1);
   }

   private String P() {
      return this.pk.getStatus();
   }

   private String e() {
      return this.pk.getName();
   }

   private boolean c() {
      return this.pk.isRuntimeActive();
   }

   private boolean x() {
      return this.pk.isEnabled();
   }

   private void a() {
      this.pk.disable();
   }

   public void attach(si var1, com.larpclient.loader.pa.j var2) {
      this.pk = var1;
      this.p9 = Minecraft.getInstance();
      this.ny = var2.region();
      this.l = var2.playerRange();
      this.g = var2.ignoreFriends();
      this.nS = var2.logOutIfCaught();
      this.c = var2.digToHidden();
      this.pU = var2.pearlTravel();
      this.pd = var2.enderChestStash();
      this.R = var2.stopAfter();
      this.pv = var2.notifications();
      this.pf = var2.statusCard();
      this.p1 = var2.showPath();
      this.k = var2.fightMobs();
      this.pX = var2.autoSell();
      this.pT = new u(var1);
      this.nX = new s(var1, this.pp, this::X);
   }

   public void close() {
      d var2;
      label30: {
         label33: {
            boolean var1 = com.larpclient.loader.features.q0.a.bP;
            var2 = this;
            if (!var1) {
               if (this.pk == null) {
                  return;
               }

               this.N();
               this.pT.A();
               rj.A(this.pk);
               if (var1) {
                  break label33;
               }

               q7.y(this.pk);
               var2 = this;
            }

            if (!var2.x) {
               var2 = this;
               if (var1) {
                  break label30;
               }

               if (this.pV < 0L) {
                  return;
               }
            }

            this.pV = -1L;
         }

         var2 = this;
      }

      var2.a(a(19834, 6007));
   }

   public void serverLine(String var1) {
      java.util.concurrent.ConcurrentLinkedQueue<java.lang.String> var5 = null;
      d var3 = this;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      if (var3.x) {
         String var10000 = var1;
         if (!var2) {
            if (var1 == null) {
               return;
            }

            var10000 = var1;
         }

         label35: {
            int var4 = (var10000.isBlank() ? 1 : 0);
            if (!var2) {
               if (var4 != 0) {
                  return;
               }

               var5 = var3.J;
               if (var2) {
                  break label35;
               }

               var4 = var3.J.size();
            }

            if (var4 >= 64) {
               return;
            }

            var5 = var3.J;
         }

         var5.add(var1);
      }
   }

   public boolean ownsScreen() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (!this.x) {
            return false;
         }

         var10000 = this;
      }

      label45:
      if (!var1) {
         if (var10000.pa != com.larpclient.si.n.i) {
            var10000 = this;
            if (var1) {
               break label45;
            }

            if (this.pa != com.larpclient.si.n.b) {
               return false;
            }
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.p9 == null) {
            return false;
         }

         var10000 = this;
      }

      Minecraft var2 = var10000.p9;
      if (!var1) {
         if (var10000.p9.player == null) {
            return false;
         }

         var2 = this.p9;
      }

      return var1 ? var2.player.containerMenu instanceof ChestMenu : var2.player.containerMenu instanceof ChestMenu;
   }

   public void turnOff(Runnable var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      this.H = null;
      boolean var2 = (var10000 != 0);
      long var6;
      var10000 = (var6 = this.pV - 0L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
      if (!var2) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      int var3 = var10000;
      d var5 = this;
      if (!var2) {
         this.pV = -1L;
         var1.run();
         if (var3 == 0) {
            return;
         }

         var5 = this;
      }

      var5.a(a(19822, -30824));
   }

   public List<com.larpclient.hu.v> commands() {
      return List.of(new com.larpclient.hu.v(a(19713, 21361), a(19930, -6248), this::i), new com.larpclient.hu.v(a(19935, 13294), a(19965, 8460), this::b));
   }

   public String summary() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.c()) {
            if (var1) {
               return si.z(this.pS, a(19797, -3497))
                  + " in "
                  + hu.s(System.currentTimeMillis() - this.t)
                  + ", "
                  + si.z(this.L, a(19786, 23574))
                  + ". "
                  + this.pa.O
                  + ".";
            }

            if (this.x) {
               return si.z(this.pS, a(19797, -3497))
                  + " in "
                  + hu.s(System.currentTimeMillis() - this.t)
                  + ", "
                  + si.z(this.L, a(19786, 23574))
                  + ". "
                  + this.pa.O
                  + ".";
            }
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.ne == null) {
            return a(19770, 31744);
         }

         var10000 = this;
      }

      return var10000.ne + ".";
   }

   public String detail() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (!this.y()) {
            return a(19912, -18847);
         }

         var10000 = this;
      }

      int var2 = var10000.B(Blocks.RESPAWN_ANCHOR.defaultBlockState());
      String var3 = var2 >= 0 ? this.p9.player.getInventory().getItem(var2).getHoverName().getString() : a(19959, 21746);
      return "Pickaxe: "
         + var3
         + ". Ender chest "
         + (com.larpclient.loader.features.q0.u.J(var0 -> var0.is(Items.ENDER_CHEST)) >= 0 ? a(19779, -4389) : a(19746, -13360))
         + ", Silk Touch pickaxe "
         + (this.w$I() >= 0 ? a(19724, -18579) : a(19942, 12148))
         + ", pearls "
         + this.l()
         + ".";
   }

   private String i() {
      Boolean var10 = null;
      d var6 = null;
      d var9 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      if (!this.y()) {
         return a(19861, -22959);
      }

      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      d var10000 = this;
      if (!var1) {
         if (this.p9.level.dimension() != Level.OVERWORLD) {
            var2.add(a(19860, 20516));
         }

         var10000 = this;
      }

      int var5 = var10000.B(Blocks.RESPAWN_ANCHOR.defaultBlockState());
      if (!var1) {
         if (var5 < 0) {
            var2.add(a(19772, 30505));
         }

         var5 = com.larpclient.loader.features.q0.u.J(d::k);
      }

      label125: {
         if (!var1) {
            if (var5 < 0) {
               var3.add(a(19742, -16253));
            }

            var6 = this;
            if (var1) {
               break label125;
            }

            var5 = (this.M() ? 1 : 0);
         }

         if (var5 == 0) {
            boolean var7 = (Boolean)this.pd.getValue();
            label102:
            if (!var1) {
               if (var7) {
                  boolean var8 = this.b$Z();
                  if (var1) {
                     break label102;
                  }

                  if (var8) {
                     var3.add(a(19943, 26706));
                     if (!var1) {
                        break label102;
                     }
                  }
               }

               var2.add(a(19953, -24881));
            }
         }

         var6 = this.pd.getValue();
      }

      label91: {
         label121: {
            label122: {
               label88:
               if (!var1) {
                  if ((Boolean)var6) {
                     var6 = this;
                     if (var1) {
                        break label88;
                     }

                     if (!this.b$Z()) {
                        var3.add(a(19796, 13050));
                     }
                  }

                  var9 = this;
                  if (var1) {
                     break label122;
                  }

                  var6 = this.pU.getValue();
               }

               if ((Boolean)var6) {
                  var9 = this;
                  if (var1) {
                     break label122;
                  }

                  if (this.l$I() == 0) {
                     var3.add(a(19851, -31232));
                     if (!var1) {
                        break label121;
                     }
                  }
               }

               var9 = this.pU.getValue();
            }

            var10 = (Boolean)var9;
            if (var1) {
               break label91;
            }

            if ((var10 ? 1 : 0) != 0) {
               var10 = this.p9.player.getArmorValue();
               if (var1) {
                  break label91;
               }

               if ((var10 ? 1 : 0) < 12) {
                  var3.add(a(19828, 19201));
               }
            }
         }

         var10 = var2.isEmpty();
      }

      String var4 = (var10 ? 1 : 0) != 0 ? a(19954, 3844) : "Not ready: " + String.join(a(19811, 6296), var2) + ".";
      return var3.isEmpty() ? var4 : var4 + " Note: " + String.join(a(19811, 6296), var3) + ".";
   }

   private String b() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      if (!this.y()) {
         return a(19769, -23883);
      }

      HashMap var2 = new HashMap();
      int var3 = this.q(var2);
      this.T.clear();
      Vec3 var4 = this.p9.player.getEyePosition();
      List var5 = var2.keySet()
         .stream()
         .map(
            var0 -> new BlockPos(
               com.larpclient.loader.features.q0.w.h(var0), com.larpclient.loader.features.q0.w.x(var0), com.larpclient.loader.features.q0.w.X(var0)
            )
         )
         .sorted(Comparator.comparingDouble(var1x -> var4.distanceToSqr(Vec3.atCenterOf(var1x))))
         .toList();
      this.T.addAll(var5.subList(0, Math.min(64, var5.size())));
      Object var10000 = this;
      if (!var1) {
         this.pB = System.currentTimeMillis() + 15000L;
         gw.C(this.e(), a(19936, 30116), new Object[]{var2.size(), var3});
         if (var5.isEmpty()) {
            return "No respawn anchors in the " + var3 + " loaded chunks around you.";
         }

         var10000 = var5.getFirst();
      }

      BlockPos var6 = (BlockPos)var10000;
      return var2.size()
         + " anchors in the "
         + var3
         + " loaded chunks around you, shown for 15 seconds. Nearest at "
         + var6.toShortString()
         + ", "
         + (int)Math.round(Math.sqrt(var4.distanceToSqr(Vec3.atCenterOf(var6))))
         + " blocks away ("
         + var2.get(com.larpclient.loader.features.q0.w.y(var6.getX(), var6.getY(), var6.getZ()))
         + " charges).";
   }

   public void enable(Runnable var1) {

      java.lang.Boolean var14 = null;
      d var12 = null;
      d var16 = null;
      d var17 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      var1.run();
      boolean var2 = (var10000 != 0);
      d var7 = this;
      if (!var2) {
         if (this.pV >= 0L) {
            long var3 = System.currentTimeMillis() - this.pV;
            d var8 = this;
            long var10001 = -1L;
            if (!var2) {
               label221: {
                  this.pV = -1L;
                  if (this.b() == this.q) {
                     var8 = this;
                     if (var2) {
                        break label221;
                     }

                     label218:
                     if (this.q != null) {
                        long var23;
                        var10000 = (var23 = var3 - 60000L) == 0L ? 0 : (var23 < 0L ? -1 : 1);
                        if (!var2) {
                           if (var10000 > 0) {
                              break label218;
                           }

                           var8 = this;
                           if (var2) {
                              break label221;
                           }

                           var10000 = (this.p9.player.isAlive() ? 1 : 0);
                        }

                        if (var10000 != 0) {
                           this.x = true;
                           this.pl = this.p9.level;
                           this.B = this.p9.player;
                           gw.C(this.e(), a(19773, -585), new Object[]{var3});
                           this.O(System.currentTimeMillis(), a(19725, 7676));
                           return;
                        }
                     }
                  }

                  var8 = this;
               }

               var10001 = var3;
            }

            var8.H = var10001 > 60000L ? a(19808, 11697) : a(19918, 4688);
            this.a(this.H);
         }

         var7 = this;
      }

      if (!var2) {
         if (var7.H != null) {
            String var6 = this.H;
            this.H = null;
            this.s("it stopped earlier because " + var6 + ". Turn it on again to start a new run");
            return;
         }

         var7 = this;
      }

      String var5 = hu.n(var7.pk);
      if (!var2) {
         if (var5 == null) {
            d var10 = this;
            if (!var2) {
               if (this.p9.level.dimension() != Level.OVERWORLD) {
                  this.s(a(19784, -6673));
                  return;
               }

               var10 = this;
            }

            if (!var2) {
               if (var10.B(Blocks.RESPAWN_ANCHOR.defaultBlockState()) < 0) {
                  this.s(a(19809, -4201));
                  return;
               }

               var10 = this;
            }

            label247: {
               label234: {
                  label235: {
                     if (!var2) {
                        if (var10.p9.player.getFoodData().getFoodLevel() < 10) {
                           var10000 = com.larpclient.loader.features.q0.u.J(d::k);
                           if (var2) {
                              break label235;
                           }

                           if (var10000 < 0) {
                              this.s(a(19774, -8567));
                              return;
                           }
                        }

                        var10 = this;
                     }

                     if (var2) {
                        break label234;
                     }

                     var10000 = (var10.M() ? 1 : 0);
                  }

                  label187: {
                     if (var10000 == 0) {
                        var12 = this;
                        if (var2) {
                           break label247;
                        }

                        if (!(Boolean)this.pd.getValue()) {
                           break label187;
                        }

                        var12 = this;
                        if (var2) {
                           break label247;
                        }

                        if (!this.b$Z()) {
                           break label187;
                        }

                        var10 = this;
                        if (var2) {
                           break label234;
                        }

                        if (this.T(Items.RESPAWN_ANCHOR) <= 0) {
                           break label187;
                        }
                     }

                     this.q();
                     this.x = true;
                     this.ne = null;
                     this.pl = this.p9.level;
                     this.B = this.p9.player;
                     this.q = this.b();
                     this.px = this.p9.isLocalServer();
                     this.t = System.currentTimeMillis();
                     this.n5 = this.p9.player.getHealth();
                     this.pT.e();
                     var10 = this;
                     break label234;
                  }

                  var12 = this;
                  break label247;
               }

               ArrayList var4;
               label237: {
                  var10.J();
                  var4 = new ArrayList();
                  var10000 = (this.pb.isEmpty() ? 1 : 0);
                  if (!var2) {
                     if (var10000 == 0) {
                        var4.add(
                           String.join(a(19803, -5991), this.pb)
                              + (this.pb.size() == 1 ? a(19846, 19837) : a(19798, -28909))
                              + " off while hunting and back on after"
                        );
                     }

                     var14 = d::k;
                     if (var2) {
                        break label237;
                     }

                     var10000 = com.larpclient.loader.features.q0.u.J((Predicate<ItemStack>)var14);
                  }

                  if (var10000 < 0) {
                     var4.add(a(19810, 14796));
                  }

                  var14 = this.pd.getValue();
               }

               label239: {
                  Boolean var15 = (Boolean)var14;
                  if (!var2) {
                     label240: {
                        if (var15) {
                           var16 = this;
                           if (var2) {
                              break label240;
                           }

                           if (!this.b$Z()) {
                              var4.add(a(19721, -30702));
                           }
                        }

                        var17 = this;
                        if (var2) {
                           break label239;
                        }

                        var16 = this.pU.getValue();
                     }

                     var15 = (Boolean)var16;
                  }

                  if (var15) {
                     var17 = this;
                     if (var2) {
                        break label239;
                     }

                     if (this.l$I() == 0) {
                        var4.add(a(19913, 25874));
                     }
                  }

                  var17 = this;
               }

               if (!var2) {
                  if (var17.px) {
                     var4.add(a(19750, 10453));
                  }

                  var17 = this;
               }

               String var21;
               label141: {
                  var21 = this;
                  if (!var2) {
                     if (this.px) {
                        var21 = a(19806, 3401);
                        break label141;
                     }

                     var21 = (String)this.ny.getValue();
                  }

                  var21 = "hunting anchors with /rtp " + var21.toLowerCase(Locale.ROOT) + ".";
               }

               var17.k(var21);
               if (!var4.isEmpty()) {
                  this.k("heads up: " + String.join(a(19722, 12211), var4) + ".");
               }

               String var18 = this.e();
               var21 = a(19726, -16640);
               Object[] var10002 = new Object[8];
               Object[] var10003 = var10002;
               byte var10004 = 0;
               String var10005 = this.p9.player.blockPosition().toShortString();
               if (!var2) {
                  var10002[0] = var10005;
                  var10003 = var10002;
                  var10004 = 1;
                  var10005 = this.px ? a(19818, 23143) : a(19755, 17572);
               }

               var10003[var10004] = var10005;
               var10002[2] = this.ny.getValue();
               var10002[3] = ((Double)this.l.getValue()).intValue();
               var10002[4] = this.c.getValue();
               var10002[5] = this.pU.getValue();
               var10002[6] = this.pd.getValue();
               var10002[7] = ((Double)this.R.getValue()).intValue();
               gw.C(var18, var21, var10002);
               d var19 = this;
               if (!var2) {
                  if (this.px) {
                     this.C = this.t;
                     this.T(com.larpclient.si.n.q, a(19926, 21856));
                     if (!var2) {
                        return;
                     }
                  }

                  var19 = this;
               }

               var19.T(com.larpclient.si.n.Q, a(19712, -9744));
               return;
            }

            var12.s(a(19747, 8035));
            return;
         }

         this.s("turn off " + var5 + " first; one bot runs at a time");
      }
   }

   public void disable(Runnable var1) {
      d var10 = null;
      d var9 = null;
      boolean var2;
      boolean var5;
      label120: {
         label123: {
            var2 = com.larpclient.loader.features.q0.a.bP;
            d var10000 = this;
            if (!var2) {
               if (!this.x()) {
                  break label123;
               }

               var10000 = this;
            }

            var5 = var10000.x;
            if (var2) {
               break label120;
            }

            if (var10000.x) {
               var5 = true;
               break label120;
            }
         }

         var5 = false;
      }

      boolean var3 = var5;
      this.N();
      var1.run();
      this.pT.A();
      d var6 = this;
      if (!var2) {
         rj.A(this.pk);
         if (var3) {
            label98: {
               label125: {
                  d var7 = this;
                  if (!var2) {
                     if (this.p9 == null) {
                        break label125;
                     }

                     var7 = this;
                  }

                  if (!var2) {
                     if (var7.p9.player == null) {
                        break label125;
                     }

                     var7 = this;
                  }

                  var5 = var7.p9.player.isAlive();
                  if (var2) {
                     break label98;
                  }

                  if (var5) {
                     var5 = true;
                     break label98;
                  }
               }

               var5 = false;
            }

            label126: {
               boolean var4;
               label81: {
                  label80: {
                     var4 = var5;
                     if (var4) {
                        var9 = this;
                        if (var2) {
                           break label81;
                        }

                        if (this.b() == this.q) {
                           var9 = this;
                           if (var2) {
                              break label81;
                           }

                           if (this.q != null) {
                              var10 = this;
                              if (var2) {
                                 break label126;
                              }

                              if (this.pY.I()) {
                                 break label80;
                              }

                              var10 = this;
                              if (var2) {
                                 break label126;
                              }

                              if (this.pa == com.larpclient.si.n.Y) {
                                 break label80;
                              }

                              var9 = this;
                              if (var2) {
                                 break label81;
                              }

                              if (this.pa == com.larpclient.si.n.J) {
                                 break label80;
                              }
                           }
                        }
                     }

                     var9 = this;
                     break label81;
                  }

                  this.pV = System.currentTimeMillis();
                  this.x = false;
                  var10 = this;
                  break label126;
               }

               var9.H = var4 ? a(19845, -10658) : a(19785, -26774);
               gw.C(this.e(), a(19795, -29793), new Object[]{this.pa, this.pS, this.H});
               this.a(this.H);
               return;
            }

            gw.C(var10.e(), a(19854, 5970), new Object[0]);
            return;
         }

         var6 = this;
      }

      if (!var2) {
         if (var6.x) {
            this.a(null);
         }

         var6 = this;
      }

      if (!var2) {
         if (var6.ne == null) {
            return;
         }

         var6 = this;
      }

      var6.o(this.ne);
   }

   private void a(String var1) {
      label45: {
         boolean var2;
         String var3;
         label42: {
            var2 = com.larpclient.loader.features.q0.a.bP;
            d var10000 = this;
            if (!var2) {
               this.k();
               if (!this.x) {
                  var3 = var1;
                  if (var2) {
                     break label42;
                  }

                  if (var1 == null) {
                     break label45;
                  }
               }

               var10000 = this;
            }

            var3 = var10000.e();
         }

         String var4;
         String var10001;
         Object[] var10002;
         label32: {
            var10001 = a(19756, -1782);
            var10002 = new Object[5];
            var4 = var1;
            if (!var2) {
               if (var1 == null) {
                  var4 = "";
                  break label32;
               }

               var4 = var1;
            }

            var4 = " (" + var4 + ")";
         }

         label26: {
            var10002[0] = var4;
            var10002[1] = this.pS;
            var10002[2] = this.L;
            var10002[3] = this.W;
            d var5 = this;
            if (!var2) {
               if (this.pQ.isEmpty()) {
                  var4 = "";
                  break label26;
               }

               var5 = this;
            }

            var4 = ", skipped " + var5.pQ;
         }

         var10002[4] = var4;
         gw.C(var3, var10001, var10002);
      }

      this.x = false;
      this.pl = this.B = this.q = null;
      this.J.clear();
   }

   private void q() {
      this.pY.z();
      this.E.L();
      this.J.clear();
      this.pQ.clear();
      this.F = null;
      this.p2.clear();
      this.v = 0;
      this.p4 = 0L;
      this.r = 0;
      this.pM = -1;
      this.pa = com.larpclient.si.n.D;
      this.d = com.larpclient.si.n.L;
      this.f = this.pK = 0;
      this.nE = false;
      this.p_ = -1L;
      this.K = null;
      this.pS = this.L = this.W = this.pJ = 0;
      this.pI = -2305843009213693952L;
      this.pE = null;
      this.pV = -1L;
      this.W();
      this.pp.q();
   }

   private void W() {
      this.A.clear();
      this.pL.clear();
      this.pH = this.j = this.D = false;
      this.u = null;
      this.Y = "";
      this.ps = Double.MAX_VALUE;
      this.pw.clear();
      this.o = null;
      this.p$V();
      this.G = d.f.s;
      this.p3 = 0;
      this.N = null;
   }

   private void p$V() {
      this.Q = null;
      this.p0 = this.X = this.pi = this.pC = this.pD = this.e = this.ph = 0;
      this.pu = this.M = false;
      this.pe.clear();
      this.pP.clear();
      this.nX.X();
      this.pc = -1000;
   }

   private void N() {
      this.nX.X();
      qt.P(this.pk);
      this.y = Vec3.ZERO;
      this.pG = this.pW = this.s = false;
   }

   private Object b$Object() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.p9 == null) {
            return null;
         }

         var10000 = this;
      }

      Minecraft var2 = var10000.p9;
      if (!var1) {
         if (var10000.p9.getConnection() == null) {
            return null;
         }

         var2 = this.p9;
      }

      return var2.getConnection().getConnection();
   }

   private void s(String var1) {
      gw.C(this.e(), a(19868, 8853), new Object[]{var1});
      this.k("not started, " + var1 + ".");
      com.larpclient.t.i().i(a(19761, 19418), i(var1), com.larpclient.t.c.m);
      this.ne = "Not started: " + var1;
      this.o(this.ne);
      this.a();
   }

   private void J(String var1) {
      String var2 = this.pS + " anchors in " + hu.s(System.currentTimeMillis() - this.t) + ", " + this.L + " teleports";
      gw.C(this.e(), a(19957, 26182), new Object[]{var1, var2});
      this.p(((com.larpclient.loader.features.q0.d.b)null).A, i(var1) + ". " + i(var2) + ".");
      this.ne = "Stopped: " + var1;
      this.o(this.ne);
      this.pa = com.larpclient.si.n.z;
      this.a();
   }

   private void J() {
      String var5 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.pb.clear();
      boolean var1 = var10000;
      Iterator var2 = pt.iterator();

      while (true) {
         if (var2.hasNext()) {
            String var3 = (String)var2.next();
            var5 = var3;
            if (var1) {
               break;
            }

            Module var4 = rm.J(var3);
            Module var6 = var4;
            if (!var1) {
               if (var4 == null) {
                  continue;
               }

               var6 = var4;
            }

            if (!var1) {
               if (var6 == this.pk) {
                  continue;
               }

               var6 = var4;
            }

            if (!var1) {
               if (!var6.isEnabled()) {
                  continue;
               }

               var4.setEnabled(false);
               var6 = var4;
            }

            if (!var1 && !var6.isEnabled()) {
               this.pb.add(var3);
            }

            if (!var1) {
               continue;
            }
         }

         d var7 = this;
         if (!var1) {
            if (this.pb.isEmpty()) {
               return;
            }

            var7 = this;
         }

         var5 = var7.e();
         break;
      }

      gw.C(var5, a(19817, -24563), new Object[]{String.join(a(19740, 25467), this.pb)});
   }

   private void k() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      if (!this.pb.isEmpty()) {
         ArrayList var2 = new ArrayList();
         Iterator var3 = this.pb.iterator();

         d var6;
         label53: {
            while (true) {
               if (var3.hasNext()) {
                  String var4 = (String)var3.next();
                  Module var5 = rm.J(var4);
                  if (var1) {
                     break;
                  }

                  label56: {
                     Module var10000 = var5;
                     if (!var1) {
                        if (var5 == null) {
                           break label56;
                        }

                        var10000 = var5;
                     }

                     if (!var1) {
                        if (var10000.isEnabled()) {
                           break label56;
                        }

                        var10000 = var5;
                     }

                     var10000.setEnabled(true);
                     var2.add(var4);
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var6 = this;
               if (var1) {
                  break label53;
               }

               this.pb.clear();
               break;
            }

            if (var2.isEmpty()) {
               return;
            }

            var6 = this;
         }

         gw.C(var6.e(), a(19904, 22161), new Object[]{String.join(a(19740, 25467), var2)});
      }
   }

   private String R() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Iterator var2 = pt.iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         label37: {
            String var3 = (String)var2.next();
            Module var4 = rm.J(var3);
            Module var5 = var4;
            if (!var1) {
               if (var4 == null) {
                  break label37;
               }

               var5 = var4;
            }

            if (!var1) {
               if (var5 == this.pk) {
                  break label37;
               }

               var5 = var4;
            }

            if (var5.isEnabled()) {
               return var3;
            }
         }

         if (var1) {
            break;
         }
      }

      return null;
   }

   public void tick() {
      int var15 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         this.y = Vec3.ZERO;
         this.pG = this.pW = this.s = false;
         if (!this.x) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         label260:
         if (var10000.p9.level == this.pl) {
            var10000 = this;
            if (!var1) {
               if (this.p9.player != this.B) {
                  break label260;
               }

               this.f++;
               var10000 = this;
            }

            var10000.pO = this.p9.player.tickCount;
            long var2 = System.currentTimeMillis();
            var10000 = this;
            if (!var1) {
               if (!this.p9.player.isAlive()) {
                  this.J(a(19961, 3762));
                  return;
               }

               var10000 = this;
            }

            label270: {
               String var4 = var10000.R();
               if (!var1) {
                  if (var4 != null) {
                     this.J(var4 + " was turned on");
                     return;
                  }

                  var10000 = this;
                  if (var1) {
                     break label270;
                  }

                  this.U(var2);
               }

               if (!this.x) {
                  return;
               }

               var10000 = this;
            }

            if (!var1) {
               if (var10000.pa == com.larpclient.si.n.z) {
                  return;
               }

               this.b(var2);
               this.y(var2);
               var10000 = this;
            }

            var10000.H();
            String var5 = com.larpclient.loader.features.q0.u.g();
            if (!var1) {
               if (var5 == null) {
                  var10000 = this;
                  if (!var1) {
                     if (this.I(var2)) {
                        return;
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.j) {
                        this.i(var2);
                        return;
                     }

                     var10000 = this;
                  }

                  String var7 = var10000.D();
                  String var12 = var7;
                  if (!var1) {
                     if (!(var7 instanceof String)) {
                        var10000 = this;
                        if (!var1) {
                           if (this.pa == com.larpclient.si.n.r) {
                              this.pp.q();
                              this.T(this.d, a(19867, -2281));
                           }

                           var10000 = this;
                        }

                        label192:
                        if (!var1) {
                           if (var10000.o()) {
                              var10000 = this;
                              if (var1) {
                                 break label192;
                              }

                              if (this.pT.G(4)) {
                                 this.N();
                                 this.o(a(19837, -22489));
                                 return;
                              }
                           }

                           var10000 = this;
                        }

                        var15 = var10000.k();
                        label185:
                        if (!var1) {
                           if (var15 != 0) {
                              var15 = (this.px ? 1 : 0);
                              if (var1) {
                                 break label185;
                              }

                              if (!this.px) {
                                 long var18;
                                 var15 = (var18 = var2 - this.C - 360000L) == 0L ? 0 : (var18 < 0L ? -1 : 1);
                                 if (var1) {
                                    break label185;
                                 }

                                 if (var15 > 0) {
                                    this.K(a(19939, 30388));
                                    return;
                                 }
                              }
                           }

                           var15 = ((com.larpclient.loader.features.q0.d)null).s.n[this.pa.ordinal()];
                        }

                        label275: {
                           if (!var1) {
                              label171: {
                                 switch (var15) {
                                    case 1:
                                    case 2:
                                       this.Y(var2);
                                       if (!var1) {
                                          break;
                                       }
                                    case 3:
                                    case 4:
                                       this.h(var2);
                                       if (!var1) {
                                          break;
                                       }
                                    case 5:
                                       var10000 = this;
                                       if (var1) {
                                          break label171;
                                       }

                                       if (!this.pY.y(var2)) {
                                          break;
                                       }

                                       this.Y(var2);
                                       if (!var1) {
                                          break;
                                       }
                                    case 6:
                                       this.A(var2);
                                       if (!var1) {
                                          break;
                                       }
                                    case 7:
                                       this.w();
                                       if (!var1) {
                                          break;
                                       }
                                    case 8:
                                       this.d(var2);
                                       if (!var1) {
                                          break;
                                       }
                                    case 9:
                                       this.M(var2);
                                       if (!var1) {
                                          break;
                                       }
                                    case 10:
                                       this.N(var2);
                                       if (!var1) {
                                          break;
                                       }
                                    case 11:
                                       this.y();
                                       if (!var1) {
                                          break;
                                       }
                                    case 12:
                                       this.l();
                                       if (!var1) {
                                          break;
                                       }
                                    case 13:
                                       this.j();
                                       if (!var1) {
                                          break;
                                       }
                                    case 14:
                                       this.pH = true;
                                       this.K(a(19841, -13341));
                                       if (!var1) {
                                          break;
                                       }
                                    case 15:
                                       this.T(this.pY.I() ? com.larpclient.si.n.Y : com.larpclient.si.n.Q, a(19964, 17209));
                                    case 16:
                                    case 17:
                                 }

                                 var10000 = this;
                              }

                              if (var1) {
                                 break label275;
                              }

                              var15 = (var10000.x ? 1 : 0);
                           }

                           if (var15 == 0) {
                              return;
                           }

                           var10000 = this;
                        }

                        if (!var1) {
                           if (var10000.pa == com.larpclient.si.n.z) {
                              return;
                           }

                           var10000 = this;
                        }

                        var10000.o(this.X(var2));
                        return;
                     }

                     var12 = var7;
                  }

                  String var6;
                  var6 = var12;
                  var10000 = this;
                  label225:
                  if (!var1) {
                     if (this.pa == com.larpclient.si.n.i) {
                        var10000 = this;
                        if (var1) {
                           break label225;
                        }

                        if (this.p9.player.containerMenu instanceof ChestMenu) {
                           this.p9.player.closeContainer();
                        }
                     }

                     var10000 = this;
                  }

                  if (!var1) {
                     if (var10000.pa != com.larpclient.si.n.r) {
                        com.larpclient.si.n var10001;
                        var10001 = this.pa;
                        label213:
                        if (!var1) {
                           label210:
                           if (this.pa != com.larpclient.si.n.i) {
                              d var17 = this;
                              if (!var1) {
                                 if (this.pa == com.larpclient.si.n.F) {
                                    break label210;
                                 }

                                 var17 = this;
                              }

                              var10001 = var17.pa;
                              break label213;
                           }

                           var10001 = com.larpclient.si.n.P;
                        }

                        this.d = var10001;
                        this.T(com.larpclient.si.n.r, var6);
                     }

                     this.N();
                     if (var1) {
                        return;
                     }

                     var10000 = this;
                  }

                  if (!var10000.ownsScreen() && com.larpclient.loader.features.q0.y.D() instanceof AbstractContainerScreen) {
                     rj.A(this.pk);
                  }

                  this.o("Paused: " + var6);
                  return;
               }

               this.N();
               this.pT.W();
               this.pG = true;
               this.o(var5 + ": swimming up");
            }

            return;
         }

         var10000 = this;
      }

      var10000.J(a(19906, 7139));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String X(long var1) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;

      return switch (((com.larpclient.loader.features.q0.d)null).s.n[this.pa.ordinal()]) {
         case 5 -> "Waiting for /rtp (" + si.z(this.pY.r(var1)) + ")";
         default -> this.pa.O;
         case 9 -> {
            d var6;
            label60: {
               d.f var5 = this.G;
               if (!var3) {
                  if (this.G == d.f.i) {
                     yield a(19879, -29567);
                  }

                  var6 = this;
                  if (var3) {
                     break label60;
                  }

                  var5 = this.G;
               }

               if (var5 == d.f.U) {
                  yield a(19916, -17850);
               }

               var6 = this;
            }

            if (!var3) {
               if (var6.nX.z() != null) {
                  yield "Digging toward the anchor at " + this.Q.toShortString();
               }

               var6 = this;
            }

            if (!var3) {
               if (var6.Q == null) {
                  yield this.pa.O;
               }

               var6 = this;
            }

            yield "Going to the anchor at " + var6.Q.toShortString() + ", " + this.h(this.Q) + " blocks";
         }
         case 10 -> {
            d var4 = this;
            if (!var3) {
               if (this.Q == null) {
                  yield this.pa.O;
               }

               var4 = this;
            }

            yield "Mining the anchor at " + var4.Q.toShortString();
         }
         case 12 -> "Stashing anchors in the ender chest (" + (this.p3 + 1) + "/6)";
      };
   }

   private int h(BlockPos var1) {
      return (int)Math.sqrt(this.p9.player.distanceToSqr(Vec3.atCenterOf(var1)));
   }

   private String D() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      boolean var10000 = qe.q();
      if (!var1) {
         if (var10000) {
            return a(19827, 26890);
         }

         var10000 = this.z();
      }

      if (!var1) {
         if (var10000) {
            return a(19843, -9079);
         }

         var10000 = com.larpclient.loader.features.q0.y.D() instanceof AbstractContainerScreen;
      }

      if (!var1) {
         if (!var10000) {
            return null;
         }

         var10000 = this.ownsScreen();
      }

      return !var10000 ? a(19777, -25522) : null;
   }

   private boolean z() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      if (this.p9.isWindowActive() && com.larpclient.loader.features.q0.y.D() == null) {
         boolean var10000 = com.larpclient.pk.M(this.p9.options.keyUp);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = com.larpclient.pk.M(this.p9.options.keyDown);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = com.larpclient.pk.M(this.p9.options.keyLeft);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = com.larpclient.pk.M(this.p9.options.keyRight);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = com.larpclient.pk.M(this.p9.options.keyJump);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = com.larpclient.pk.M(this.p9.options.keyShift);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   private boolean o() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.pa == com.larpclient.si.n.t) {
            return true;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.pa == com.larpclient.si.n.q) {
            return true;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.pa == com.larpclient.si.n.L) {
            return true;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.pa == com.larpclient.si.n.j) {
            return true;
         }

         var10000 = this;
      }

      label70: {
         com.larpclient.si.n var2 = var10000.pa;
         if (!var1) {
            if (var10000.pa == com.larpclient.si.n.P) {
               byte var3 = (byte)(this.nX.V() ? 1 : 0);
               if (var1) {
                  return (var3 != 0);
               }

               if (var3 == 0) {
                  return true;
               }
            }

            var10000 = this;
            if (var1) {
               break label70;
            }

            var2 = this.pa;
         }

         if (var2 != com.larpclient.si.n.F) {
            return false;
         }

         var10000 = this;
      }

      int var5 = var10000.p9.player.getFoodData().getFoodLevel();
      return (boolean)(var1 ? (var5 != 0) : var5 <= 6);
   }

   private boolean k$Z() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.pa == com.larpclient.si.n.L) {
            return true;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.pa == com.larpclient.si.n.j) {
            return true;
         }

         var10000 = this;
      }

      com.larpclient.si.n var2 = var10000.pa;
      if (!var1) {
         if (var10000.pa == com.larpclient.si.n.P) {
            return true;
         }

         if (var1) {
            return this.pa == com.larpclient.si.n.K;
         }

         var2 = this.pa;
      }

      return var2 == com.larpclient.si.n.F ? true : this.pa == com.larpclient.si.n.K;
   }

   private void T(com.larpclient.si.n var1, String var2) {
      if (var1 != this.pa) {
         gw.a(this.e(), a(19782, -27077), new Object[]{this.pa, var1, var2});
         this.pa = var1;
         this.pK = this.f;
         this.U = System.currentTimeMillis();
      }
   }

   private void Y(long var1) {
      net.minecraft.client.Minecraft var5 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var3) {
         if (this.px) {
            this.e(a(19807, 15158));
            return;
         }

         var10000 = this;
      }

      label40: {
         if (!var3) {
            if (!var10000.pY.y(var1)) {
               this.T(com.larpclient.si.n.t, a(19735, -24838));
               return;
            }

            var10000 = this;
            if (var3) {
               break label40;
            }

            this.N();
            var10000 = this;
         }

         label29: {
            if (!var10000.p9.player.onGround()) {
               var5 = this.p9;
               if (var3) {
                  break label29;
               }

               if (!this.p9.player.isInWater()) {
                  this.o(a(19765, -7625));
                  return;
               }
            }

            this.K = this.E.W((String)this.ny.getValue());
            var5 = this.p9;
         }

         var5.player.connection.sendCommand("rtp " + this.K);
         this.pY.U(var1);
         this.pI = var1;
         this.nE = false;
         this.L++;
         this.pE = this.p9.player.position();
         gw.C(this.e(), a(19815, 3241), new Object[]{this.K, this.L});
         var10000 = this;
      }

      var10000.T(com.larpclient.si.n.Y, "rtp " + this.K);
   }

   private void h(long var1) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var3) {
         if (this.pY.R(var1)) {
            var10000 = this;
            if (!var3) {
               this.E.D(this.K);
               if (this.pY.i(var1)) {
                  this.J(a(19929, 17070));
                  return;
               }

               gw.C(this.e(), a(19754, 797), new Object[]{this.K, si.z(this.pY.r(var1))});
               var10000 = this;
            }

            var10000.T(com.larpclient.si.n.t, a(19766, 30856));
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.pY.I()) {
            return;
         }

         var10000 = this;
      }

      var10000.T(com.larpclient.si.n.t, a(19838, -54));
   }

   private void U(long var1) {
      Set var5 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;

      while (true) {
         String var4;
         if ((var4 = this.J.poll()) != null) {
            Set var10000 = var5;
            if (!var3) {
               if (var5 == null) {
                  var5 = this.n();
               }

               var10000 = var5;
            }

            com.larpclient.loader.features.q0.r.o var7;
            Set var6 = var10000;
            var7 = com.larpclient.loader.features.q0.r.F(var4, var1x -> var6.contains(var1x.toLowerCase(Locale.ROOT)));
            label43:
            if (this.pa == com.larpclient.si.n.b) {
               String var8 = var4;
               if (!var3) {
                  if (!((com.larpclient.loader.features.q0.r)null).X(var4).contains(a(19791, 6196))) {
                     break label43;
                  }

                  var8 = this.e();
               }

               gw.C(var8, a(19820, -8318), new Object[]{com.larpclient.loader.features.q0.r.X(var4)});
            }

            if (var7.kind() == com.larpclient.loader.features.q0.r.k.B) {
               continue;
            }

            gw.C(this.e(), a(19947, 13262), new Object[]{var7.kind(), var7.waitMs(), com.larpclient.loader.features.q0.r.X(var4)});
            d var9 = this;
            if (!var3) {
               this.m(var7, var1);
               if (!this.x) {
                  break;
               }

               var9 = this;
            }

            if (var9.pa == com.larpclient.si.n.z) {
               break;
            }

            if (!var3) {
               continue;
            }
         }

         return;
      }
   }

   private Set<String> n() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      HashSet var2 = new HashSet();
      boolean var1 = var10000;
      Minecraft var5 = this.p9;
      if (!var1) {
         if (this.p9.getConnection() == null) {
            return var2;
         }

         var5 = this.p9;
      }

      for (PlayerInfo var4 : var5.getConnection().getOnlinePlayers()) {
         if (var1) {
            return var2;
         }

         var2.add(var4.getProfile().name().toLowerCase(Locale.ROOT));
         if (var1) {
            break;
         }
      }

      return var2;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void m(com.larpclient.loader.features.q0.r.o var1, long var2) {
      java.lang.String var13 = null;
      d var11 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      byte var5 = (byte)(this.pY.I() ? 1 : 0);
      boolean var4 = (var10000 != 0);
      long var15;
      var10000 = (var15 = var2 - this.pI - 2000L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
      if (!var4) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      label162: {
         label163: {
            label164: {
               int var6;
               label165: {
                  label166: {
                     label167: {
                        label168: {
                           label149: {
                              var6 = var10000;
                              if (!var4) {
                                 switch (((com.larpclient.loader.features.q0.d)null).s.U[var1.kind().ordinal()]) {
                                    case 1:
                                    case 2:
                                       this.pY.g(var2);
                                       break;
                                    case 3:
                                       break label149;
                                    case 4:
                                       break label168;
                                    case 5:
                                       break label167;
                                    case 6:
                                       break label166;
                                    case 7:
                                       break label165;
                                    case 8:
                                    case 9:
                                       break label164;
                                    case 10:
                                       break label163;
                                    case 11:
                                       break label162;
                                    case 12:
                                    case 13:
                                    default:
                                       return;
                                 }
                              }

                              if (!var4) {
                                 return;
                              }
                           }

                           if (var5 == 0) {
                              return;
                           }

                           this.nE = true;
                           if (!var4) {
                              this.p_ = var2;
                              if (this.pa != com.larpclient.si.n.Y) {
                                 return;
                              }

                              this.T(com.larpclient.si.n.J, a(19776, -24883));
                           }

                           if (!var4) {
                              return;
                           }
                        }

                        if (var5 == 0) {
                           return;
                        }

                        this.pY.A(var2, var1.waitMs());
                        gw.C(this.e(), a(19714, 15735), new Object[]{si.z(this.pY.r(var2))});
                        this.g(a(19856, -16744));
                        if (!var4) {
                           return;
                        }
                     }

                     if (var5 == 0) {
                        return;
                     }

                     this.pY.Q(var2, 10000L);
                     this.g(a(19958, -14473));
                     if (!var4) {
                        return;
                     }
                  }

                  var10000 = var5;
                  if (!var4) {
                     if (var5 == 0) {
                        return;
                     }

                     var10000 = var6;
                  }

                  if (var10000 == 0) {
                     return;
                  }

                  this.pY.Q(var2, 1500L);
                  this.g(a(19833, 9433));
                  if (!var4) {
                     return;
                  }
               }

               var10000 = var5;
               if (!var4) {
                  if (var5 == 0) {
                     return;
                  }

                  var10000 = var6;
               }

               if (var10000 == 0) {
                  return;
               }

               this.J(a(19804, 6703));
               if (!var4) {
                  return;
               }
            }

            label129: {
               label128: {
                  byte var10 = var5;
                  if (!var4) {
                     if (var5 != 0) {
                        break label128;
                     }

                     var11 = this;
                     if (var4) {
                        break label129;
                     }

                     var10 = (byte)(this.nE ? 1 : 0);
                  }

                  if (var10 == 0) {
                     return;
                  }
               }

               this.pY.Q(var2, 3000L);
               this.nE = false;
               var11 = this;
            }

            var11.g(var1.kind() == com.larpclient.loader.features.q0.r.k.M ? a(19863, 30888) : a(19946, 10050));
            if (!var4) {
               return;
            }
         }

         if (var5 == 0) {
            return;
         }

         this.E.D(this.K);
         this.pY.Q(var2, 3000L);
         this.g(a(19832, -4123));
         if (!var4) {
            return;
         }
      }

      com.larpclient.si.n var12 = this.pa;
      if (!var4) {
         if (this.pa == com.larpclient.si.n.i) {
            this.p8 = a(19792, 866);
            if (!var4) {
               return;
            }
         }

         var12 = this.pa;
      }

      label78: {
         if (!var4) {
            if (var12 == com.larpclient.si.n.F) {
               break label78;
            }

            var12 = this.pa;
         }

         if (var12 != com.larpclient.si.n.P) {
            return;
         }
      }

      if (var2 - this.py <= 3000L) {
         String var14;
         String var10001;
         Object[] var10002;
         label69: {
            this.N();
            var13 = this.e();
            var10001 = a(19949, 3183);
            var10002 = new Object[1];
            d var10005 = this;
            if (!var4) {
               if (this.Q == null) {
                  var14 = a(19836, -21617);
                  break label69;
               }

               var10005 = this;
            }

            var14 = var10005.Q.toShortString();
         }

         var10002[0] = var14;
         gw.C(var13, var10001, var10002);
         this.T(com.larpclient.si.n.B, a(19933, -1636));
      }
   }

   private void g(String var1) {
      d var10000;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label23:
      if (!var2) {
         if (this.pa != com.larpclient.si.n.Y) {
            var10000 = this;
            if (var2) {
               break label23;
            }

            if (this.pa != com.larpclient.si.n.J) {
               var10000 = this;
               if (var2) {
                  break label23;
               }

               if (this.pa != com.larpclient.si.n.I) {
                  return;
               }
            }
         }

         var10000 = this;
      }

      var10000.T(com.larpclient.si.n.t, var1);
   }

   private void b(long var1) {
      byte var6 = 0;
      Vec3 var4 = this.p9.player.position();
      Vec3 var5 = this.pE;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var3) {
         this.pE = var4;
         if (var5 == null) {
            return;
         }

         var10000 = this;
      }

      var6 = (byte)((byte)(var10000.pY.I() ? 1 : 0) ? 1 : 0);
      label28:
      if (!var3) {
         if (var6 == 0) {
            var6 = (byte)((byte)(this.nE ? 1 : 0) ? 1 : 0);
            if (var3) {
               break label28;
            }

            if (!this.nE) {
               return;
            }
         }

         double var7;
         var6 = (byte)((var7 = var4.distanceTo(var5) - 64.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1));
      }

      if (var6 > 0) {
         this.O(var1, String.format(Locale.ROOT, a(19723, 20313), var4.distanceTo(var5)));
      }
   }

   private void O(long var1, String var3) {
      this.pY.F(var1);
      this.E.B(this.K);
      this.W++;
      this.nE = false;
      this.W();
      this.N();
      this.C = var1;
      this.pE = this.p9.player.position();
      gw.C(this.e(), a(19737, 28144), new Object[]{var3, this.p9.player.blockPosition().toShortString(), this.W});
      this.T(com.larpclient.si.n.q, a(19923, -5864));
   }

   private void K(String var1) {
      this.N();
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.p$V();
      boolean var2 = var10000;
      d var3 = this;
      if (!var2) {
         gw.C(this.e(), a(19719, 20768), new Object[]{var1});
         if (this.px) {
            this.e(a(19793, -10598));
            return;
         }

         var3 = this;
      }

      var3.T(this.pY.y(System.currentTimeMillis()) ? com.larpclient.si.n.Q : com.larpclient.si.n.t, var1);
   }

   private int i$I() {
      return Math.clamp(this.p9.options.getEffectiveRenderDistance(), 2, 12);
   }

   private void A(long var1) {
      long var17 = 0;
      double var12 = 0;
      int var13 = 0;
      int var14 = 0;
      double var15 = 0;
      byte var16 = 0;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var3) {
         if (this.p9.level.dimension() != Level.OVERWORLD) {
            if (var1 - this.U > 10000L) {
               this.J(a(19950, -19076));
            }

            return;
         }

         var10000 = this;
      }

      var13 = (((var10000.p9.player.onGround() ? 1 : 0) != 0) ? 1 : 0);
      label106:
      if (!var3) {
         if (var13 == 0) {
            var13 = (((this.p9.player.isInWater() ? 1 : 0) != 0) ? 1 : 0);
            if (var3) {
               break label106;
            }

            if (var13 == 0) {
               var13 = 0;
               break label106;
            }
         }

         var13 = 1;
      }

      byte var4 = var13;
      int var5 = this.i$I();
      int var6 = 0;
      int var7 = 0;
      int var8 = this.p9.player.getBlockX() >> 4;
      int var9 = this.p9.player.getBlockZ() >> 4;
      int var10 = -var5;

      while (true) {
         if (var10 <= var5) {
            var14 = var5;
            if (var3) {
               break;
            }

            int var11 = -var5;

            label92: {
               while (var11 <= var5) {
                  var7++;
                  if (var3) {
                     break label92;
                  }

                  if (!var3) {
                     if (this.p9.level.getChunkSource().getChunk(var8 + var10, var9 + var11, ChunkStatus.FULL, false) != null) {
                        var6++;
                     }

                     var11++;
                  }

                  if (var3) {
                     break;
                  }
               }

               var10++;
            }

            if (!var3) {
               continue;
            }
         }

         var14 = var7;
         break;
      }

      label77: {
         if (!var3) {
            if (var14 == 0) {
               var15 = 0.0;
               break label77;
            }

            var14 = var6;
         }

         var15 = (double)var14 / var7;
      }

      label70: {
         var12 = var15;
         var16 = var4;
         label69:
         if (!var3) {
            long var10001;
            label67: {
               if (var4 != 0) {
                  var17 = var1 - this.U;
                  var10001 = 1000L;
                  if (var3) {
                     break label67;
                  }

                  if (var17 >= 1000L) {
                     double var18;
                     var16 = (byte)((var18 = var12 - 0.9) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1));
                     if (var3) {
                        break label69;
                     }

                     if (var16 >= 0) {
                        break label70;
                     }
                  }
               }

               var17 = var1 - this.U;
               var10001 = 8000L;
            }

            long var19;
            var16 = (byte)((var19 = var17 - var10001) == 0L ? 0 : (var19 < 0L ? -1 : 1));
         }

         if (var16 <= 0) {
            return;
         }
      }

      gw.a(this.e(), a(19866, 2380), new Object[]{Math.round(var12 * 100.0), var7});
      this.T(com.larpclient.si.n.L, a(19859, -30476));
   }

   private int q(Map<Long, Integer> var1) {
      int var3 = this.i$I();
      int var4 = 0;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var5 = this.p9.player.getBlockX() >> 4;
      int var6 = this.p9.player.getBlockZ() >> 4;
      int var7 = -var3;

      int var10000;
      while (true) {
         if (var7 <= var3) {
            var10000 = var3;
            if (var2) {
               break;
            }

            int var8 = -var3;

            label71: {
               while (var8 <= var3) {
                  LevelChunk var9 = this.p9.level.getChunkSource().getChunk(var5 + var7, var6 + var8, ChunkStatus.FULL, false);
                  if (var2) {
                     break label71;
                  }

                  label67: {
                     label82: {
                        if (!var2) {
                           if (var9 == null) {
                              break label82;
                           }

                           var4++;
                        }

                        LevelChunkSection[] var10 = var9.getSections();
                        int var11 = 0;

                        while (var11 < var10.length) {
                           LevelChunkSection var12 = var10[var11];
                           if (var2) {
                              break label67;
                           }

                           if (!var2) {
                              if (var12 != null && !var2 && !var12.hasOnlyAir()) {
                                 com.larpclient.loader.features.q0.x.D(
                                    new l(this, var12), var5 + var7 << 4, var9.getSectionYFromSectionIndex(var11) << 4, var6 + var8 << 4, var1
                                 );
                              }

                              var11++;
                           }

                           if (var2) {
                              break;
                           }
                        }
                     }

                     var8++;
                  }

                  if (var2) {
                     break;
                  }
               }

               var7++;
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

   private void w() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.A.clear();
      int var2 = this.q(this.A);
      boolean var1 = var10000;
      this.A.keySet().removeAll(this.pL);
      d var3 = this;
      if (!var1) {
         gw.C(this.e(), a(19824, -22827), new Object[]{this.A.size(), var2});
         if (this.A.isEmpty()) {
            this.pJ++;
            this.K(a(19727, 20174));
            return;
         }

         var3 = this;
      }

      var3.p(((com.larpclient.loader.features.q0.d.b)null).E, this.A.size() + (this.A.size() == 1 ? a(19865, 4673) : a(19717, -8153)) + " in sight of the chunks here");
      this.T(com.larpclient.si.n.j, this.A.size() + " anchors");
   }

   private void d(long var1) {
      double var25 = 0;
      this.q(this.A);
      this.A.keySet().removeAll(this.pL);
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      Vec3 var4 = this.p9.player.getEyePosition();
      List var5 = this.A
         .keySet()
         .stream()
         .sorted(
            Comparator.comparingDouble(
               var1x -> var4.distanceToSqr(
                  com.larpclient.loader.features.q0.w.h(var1x) + 0.5,
                  com.larpclient.loader.features.q0.w.x(var1x) + 0.5,
                  com.larpclient.loader.features.q0.w.X(var1x) + 0.5
               )
            )
         )
         .limit(48L)
         .toList();
      BlockPos var6 = null;
      double var7 = Double.MAX_VALUE;
      int var9 = this.p9.player.getBlockY();
      y var10 = this.H(null);
      Iterator var11 = var5.iterator();
      boolean var3 = (var10000 != 0);

      while (var11.hasNext()) {
         long var12 = (Long)var11.next();
         var10.K(
            new BlockPos(
               com.larpclient.loader.features.q0.w.h(var12), com.larpclient.loader.features.q0.w.x(var12), com.larpclient.loader.features.q0.w.X(var12)
            )
         );
         if (var3) {
            break;
         }
      }

      p var22 = this.O();
      Iterator var23 = var5.iterator();

      while (true) {
         if (var23.hasNext()) {
            long var13 = (Long)var23.next();
            BlockPos var15 = new BlockPos(
               com.larpclient.loader.features.q0.w.h(var13), com.larpclient.loader.features.q0.w.x(var13), com.larpclient.loader.features.q0.w.X(var13)
            );
            if (var3) {
               break;
            }

            var10000 = (this.p9.level.getBlockState(var15).is(Blocks.RESPAWN_ANCHOR) ? 1 : 0);
            if (!var3) {
               if (var10000 == 0) {
                  this.A.remove(var13);
                  if (!var3) {
                     continue;
                  }
               }

               var10000 = var15.getX();
            }

            x$k var18;
            label82: {
               double var16 = Math.hypot(var10000 + 0.5 - this.p9.player.getX(), var15.getZ() + 0.5 - this.p9.player.getZ());
               var18 = var16 <= 48.0 ? com.larpclient.loader.features.q0.x.R(var10, var15.getX(), var15.getY(), var15.getZ(), var22) : null;
               String var19 = var18 == null
                  ? (this.pH ? a(19932, 23110) : null)
                  : com.larpclient.loader.features.q0.x.W(var10, var15.getX(), var15.getY(), var15.getZ(), var9, var18, (Boolean)this.c.getValue(), this.pH);
               if (!var3) {
                  if (var19 == null) {
                     break label82;
                  }

                  this.Y(var13, var19);
               }

               if (!var3) {
                  continue;
               }
            }

            int var26;
            label76: {
               label103: {
                  var25 = Math.sqrt(var4.distanceToSqr(Vec3.atCenterOf(var15)));
                  x$k var10001 = var18;
                  if (!var3) {
                     if (var18 == null) {
                        break label103;
                     }

                     var10001 = var18;
                  }

                  var26 = (var10001.exposed().isEmpty() ? 1 : 0);
                  if (var3) {
                     break label76;
                  }

                  if (var26 != 0) {
                     var26 = 6 + 3 * var18.dig().getFirst().digs();
                     break label76;
                  }
               }

               var26 = 0;
            }

            label65: {
               double var20 = var25 + var26;
               if (!var3) {
                  if (!(var20 < var7)) {
                     break label65;
                  }

                  var7 = var20;
               }

               var6 = var15;
            }

            if (!var3) {
               continue;
            }
         }

         if (var6 == null) {
            this.K(this.A.isEmpty() ? a(19787, 1910) : a(19744, -32156));
            return;
         }

         this.v(var6, var1);
         break;
      }
   }

   private void Y(long var1, String var3) {
      this.pL.add(var1);
      this.A.remove(var1);
      this.pQ.merge(var3, 1, Integer::sum);
      gw.a(
         this.e(),
         a(19925, 18793),
         new Object[]{
            com.larpclient.loader.features.q0.w.h(var1), com.larpclient.loader.features.q0.w.x(var1), com.larpclient.loader.features.q0.w.X(var1), var3
         }
      );
   }

   private void v(BlockPos var1, long var2) {
      this.p$V();
      this.Q = var1.immutable();
      this.p0 = this.A.getOrDefault(com.larpclient.loader.features.q0.w.y(var1.getX(), var1.getY(), var1.getZ()), 0);
      this.I = var2;
      this.p = this.nX.v();
      gw.C(this.e(), a(19758, -12745), new Object[]{this.Q.toShortString(), this.p0, (int)Math.sqrt(this.p9.player.distanceToSqr(Vec3.atCenterOf(this.Q)))});
      this.T(com.larpclient.si.n.P, "target " + this.Q.toShortString());
   }

   private void d(String var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var2) {
         if (this.Q != null) {
            this.Y(com.larpclient.loader.features.q0.w.y(this.Q.getX(), this.Q.getY(), this.Q.getZ()), var1);
            gw.C(this.e(), a(19763, 24206), new Object[]{this.Q.toShortString(), var1});
         }

         this.N();
         this.p$V();
         var10000 = this;
      }

      var10000.T(com.larpclient.si.n.j, var1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void M(long var1) {
      int var7 = 0;
      int var9 = 0;
      int var10 = 0;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var3) {
         if (this.Q == null) {
            this.T(com.larpclient.si.n.j, a(19831, -27307));
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.p9.level.getBlockState(this.Q).is(Blocks.RESPAWN_ANCHOR)) {
            this.A.remove(com.larpclient.loader.features.q0.w.y(this.Q.getX(), this.Q.getY(), this.Q.getZ()));
            gw.a(this.e(), a(19794, -26512), new Object[]{this.Q.toShortString()});
            this.p$V();
            this.T(com.larpclient.si.n.j, a(19812, -18439));
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.M()) {
            this.E$V();
            return;
         }

         var10000 = this;
      }

      label223: {
         label204:
         if (!var3) {
            if (var10000.X < 3) {
               var10000 = this;
               if (var3) {
                  break label204;
               }

               if (this.nX.v() - this.p <= 40) {
                  long var13;
                  var7 = (var13 = var1 - this.I - 120000L) == 0L ? 0 : (var13 < 0L ? -1 : 1);
                  if (var3) {
                     break label223;
                  }

                  if (var7 <= 0) {
                     var7 = this.Q.getX();
                     break label223;
                  }
               }
            }

            var10000 = this;
         }

         String var12;
         label191: {
            int var10001 = this.X;
            if (!var3) {
               if (this.X >= 3) {
                  var12 = a(19768, 30707);
                  break label191;
               }

               var10001 = this.nX.v() - this.p;
            }

            var12 = var10001 > 40 ? a(19748, 20836) : a(19864, -31642);
         }

         var10000.d(var12);
         return;
      }

      label185: {
         label184: {
            double var4;
            label215: {
               var4 = Math.hypot(var7 + 0.5 - this.p9.player.getX(), this.Q.getZ() + 0.5 - this.p9.player.getZ());
               var10000 = this;
               if (!var3) {
                  if (!this.M) {
                     double var14;
                     var9 = (var14 = var4 - 28.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                     if (var3) {
                        break label215;
                     }

                     if (var9 > 0) {
                        this.M = true;
                        if (!var3) {
                           break label184;
                        }
                     }
                  }

                  var10000 = this;
               }

               if (var3) {
                  break label185;
               }

               var9 = (var10000.M ? 1 : 0);
            }

            if (var9 != 0 && var4 <= 22.0) {
               this.M = false;
               this.nX.X();
            }
         }

         var10000 = this;
      }

      label169: {
         label216: {
            if (!var3) {
               if (var10000.G == d.f.s) {
                  var10000 = this;
                  if (var3) {
                     break label169;
                  }

                  if (!this.M) {
                     break label216;
                  }

                  var10000 = this;
                  if (var3) {
                     break label169;
                  }

                  if (!(Boolean)this.pU.getValue()) {
                     break label216;
                  }
               }

               var10000 = this;
            }

            if (var3) {
               break label169;
            }

            if (var10000.e$Z()) {
               return;
            }
         }

         var10000 = this;
      }

      label152: {
         label151: {
            label218: {
               if (!var3) {
                  label146:
                  if (var10000.nX.V()) {
                     var10000 = this;
                     if (!var3) {
                        if (this.M) {
                           var10 = this.f;
                           if (var3) {
                              break label218;
                           }

                           if (this.f - this.pc > 100) {
                              break label146;
                           }
                        }

                        var10000 = this;
                     }

                     if (var3) {
                        break label152;
                     }

                     if (!var10000.nX.b()) {
                        break label151;
                     }

                     var10000 = this;
                     if (var3) {
                        break label152;
                     }

                     if (this.nX.q().size() > 4) {
                        break label151;
                     }

                     var10000 = this;
                     if (var3) {
                        break label152;
                     }

                     if (this.f - this.pc <= 10) {
                        break label151;
                     }
                  }

                  var10000 = this;
               }

               if (var3) {
                  break label152;
               }

               var10 = var10000.N();
            }

            if (var10 == 0) {
               var10000 = this;
               if (var3) {
                  break label152;
               }

               if (!this.nX.V()) {
                  return;
               }
            }
         }

         var10000 = this;
      }

      label220: {
         com.larpclient.loader.features.q0.s.i var6 = var10000.nX.X(this.t(), this::h, true);
         var10000 = this;
         if (!var3) {
            this.e$V();
            switch (((com.larpclient.loader.features.q0.d)null).s.m[var6.ordinal()]) {
               case 1:
                  this.nX.X();
                  var10000 = this;
                  break;
               case 2:
                  break label220;
               default:
                  return;
            }
         }

         if (!var3) {
            if (var10000.M) {
               return;
            }

            var10000 = this;
         }

         if (!var3) {
            if (!var10000.pe.contains(this.T())) {
               return;
            }

            var10000 = this;
         }

         var10000.k(var1);
         if (!var3) {
            return;
         }
      }

      this.X++;
      gw.C(this.e(), a(19788, 17473), new Object[]{this.Q.toShortString(), this.X, this.nX.B()});
      this.nX.X();
   }

   private boolean N$Z() {
      boolean var1;
      BlockPos var3;
      com.larpclient.loader.features.q0.w.v var4;
      label105: {
         y var2;
         label101: {
            int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
            this.pc = this.f;
            var2 = this.H(this.Q);
            var3 = this.z$BlockPos();
            var1 = (var10000 != 0);
            var10000 = (this.M ? 1 : 0);
            if (!var1) {
               if (!this.M) {
                  break label101;
               }

               var10000 = var3.getX();
            }

            w.h var5 = ((w.h)null).around(var10000, var3.getY(), var3.getZ(), this.Q.getX(), this.Q.getY(), this.Q.getZ(), 16, 24, 24);
            com.larpclient.loader.features.q0.w.j var6 = new com.larpclient.loader.features.q0.w.j(16000, (Boolean)this.c.getValue(), 3, true, 3.0);
            var4 = com.larpclient.loader.features.q0.w.q(
               var2, var3.getX(), var3.getY(), var3.getZ(), ((w.o)null).i(this.Q.getX() + 0.5, this.Q.getY(), this.Q.getZ() + 0.5, 18.0, 24.0), var5, var6
            );
            if (!var1) {
               break label105;
            }
         }

         x$k var11 = com.larpclient.loader.features.q0.x.R(var2, this.Q.getX(), this.Q.getY(), this.Q.getZ(), this.O());
         String var12 = com.larpclient.loader.features.q0.x.W(
            var2, this.Q.getX(), this.Q.getY(), this.Q.getZ(), var3.getY(), var11, (Boolean)this.c.getValue(), this.pH
         );
         if (!var1) {
            if (var12 != null) {
               this.d(var12);
               return false;
            }

            this.pe.clear();
         }

         Iterator var7 = var11.usable((Boolean)this.c.getValue()).iterator();

         Set var17;
         label92: {
            while (true) {
               if (var7.hasNext()) {
                  com.larpclient.loader.features.q0.x.o var8 = (com.larpclient.loader.features.q0.x.o)var7.next();
                  long var9 = com.larpclient.loader.features.q0.w.y(var8.x(), var8.y(), var8.z());
                  if (var1) {
                     break;
                  }

                  label86: {
                     var17 = this.pP;
                     if (!var1) {
                        if (this.pP.contains(var9)) {
                           break label86;
                        }

                        var17 = this.pe;
                     }

                     var17.add(var9);
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var17 = this.pe;
               if (var1) {
                  break label92;
               }

               if (this.pe.isEmpty()) {
                  this.d(a(19778, -1995));
                  return false;
               }
               break;
            }

            var17 = this.pe;
         }

         int var18 = (var17.contains(this.T()) ? 1 : 0);
         if (!var1) {
            if (var18 != 0) {
               this.k(System.currentTimeMillis());
               return false;
            }

            var18 = var3.getX();
         }

         w.h var13 = ((w.h)null).around(var18, var3.getY(), var3.getZ(), this.Q.getX(), this.Q.getY(), this.Q.getZ(), 10, 12, 12);
         com.larpclient.loader.features.q0.w.j var14 = new com.larpclient.loader.features.q0.w.j(16000, (Boolean)this.c.getValue(), 3, false, 1.0);
         var4 = com.larpclient.loader.features.q0.w.q(
            var2, var3.getX(), var3.getY(), var3.getZ(), ((w.o)null).d(this.pe, this.Q.getX(), this.Q.getY() - 1, this.Q.getZ(), 1.0), var13, var14
         );
      }

      com.larpclient.loader.features.q0.w.v var19 = var4;
      if (!var1) {
         if (!var4.found()) {
            this.X++;
            if (!var1) {
               if (var4.explored() <= 1) {
                  this.Q(var3);
               }

               gw.C(this.e(), a(19790, 32153), new Object[]{this.Q.toShortString(), var4.explored(), this.X});
            }

            return false;
         }

         var19 = var4;
      }

      boolean var20 = var19.steps().isEmpty();
      if (!var1) {
         if (!var20) {
            this.nX.M(var4.steps(), var4.complete());
            ((com.larpclient.gw)null).a(this.e(), a(19800, 14648), new Object[]{var4.steps().size(), var4.digs(), var4.complete() ? "" : a(19767, -15685), this.Q.toShortString()});
            return true;
         }

         var20 = this.M;
      }

      if (!var1) {
         if (var20) {
            this.M = false;
         }

         var20 = false;
      }

      return var20;
   }

   private BlockPos z$BlockPos() {
      return BlockPos.containing(this.p9.player.getX(), this.p9.player.getY() + 0.2, this.p9.player.getZ());
   }

   private void Q(BlockPos var1) {
      Function var2 = var1x -> BuiltInRegistries.BLOCK.getKey(this.p9.level.getBlockState(var1x).getBlock()).getPath()
         + (this.p9.level.getFluidState(var1x).isEmpty() ? "" : a(19853, 22794));
      gw.C(
         this.e(),
         a(19829, -19420),
         new Object[]{
            var1.toShortString(),
            String.format(Locale.ROOT, a(19715, -29378), this.p9.player.getY()),
            var2.apply(var1),
            var2.apply(var1.above()),
            var2.apply(var1.below()),
            this.p9.player.isInWater(),
            this.p9.player.onGround()
         }
      );
   }

   private long T() {
      BlockPos var1 = this.z$BlockPos();
      return com.larpclient.loader.features.q0.w.y(var1.getX(), var1.getY(), var1.getZ());
   }

   private y H(BlockPos var1) {
      y var6 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      y var3 = new y(this::h, this.f());
      boolean var2 = var10000;
      if (var1 != null) {
         var3.K(var1);
      }

      Iterator var4 = this.p9.level.getEntitiesOfClass(LivingEntity.class, this.p9.player.getBoundingBox().inflate(24.0), var1x -> {
         boolean var2x = com.larpclient.loader.features.q0.a.bP;
         LivingEntity var10000x = var1x;
         if (!var2x) {
            if (!(var1x instanceof Enemy)) {
               return false;
            }

            var10000x = var1x;
         }

         boolean var3x = var10000x.isAlive();
         if (!var2x) {
            if (!var3x) {
               return false;
            }

            var3x = this.p9.player.hasLineOfSight(var1x);
         }

         return var2x ? var3x : var3x;
      }).iterator();

      while (true) {
         if (var4.hasNext()) {
            LivingEntity var5 = (LivingEntity)var4.next();
            var6 = var3;
            if (var2) {
               break;
            }

            var3.z(var5.getX(), var5.getY(), var5.getZ(), var5 instanceof Creeper ? 7.0 : 3.0);
            if (!var2) {
               continue;
            }
         }

         var6 = var3;
         break;
      }

      return var6;
   }

   private p O() {
      return (var1, var3, var5, var7, var8, var9) -> {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         Vec3 var11 = new Vec3(var1, var3, var5);
         boolean var10 = var10000;
         BlockPos var12 = new BlockPos(var7, var8, var9);
         Vec3 var13 = Vec3.atCenterOf(var12);
         int var14 = -1;

         while (true) {
            if (var14 < 6) {
               if (var10) {
                  return (var14 != 0);
               }

               Vec3 var15 = var14 < 0 ? var13 : var13.add(Vec3.atLowerCornerOf(Direction.values()[var14].getUnitVec3i()).scale(0.49));
               BlockHitResult var16 = this.p9.level.clip(new ClipContext(var11, var15, Block.OUTLINE, Fluid.NONE, this.p9.player));
               BlockHitResult var18 = var16;
               if (!var10) {
                  if (var16.getType() != Type.BLOCK) {
                     break;
                  }

                  var18 = var16;
               }

               var10000 = var18.getBlockPos().equals(var12);
               if (var10) {
                  return var10000;
               }

               if (var10000) {
                  break;
               }

               var14++;
               if (!var10) {
                  continue;
               }
            }

            return false;
         }

         return true;
      };
   }

   private void k(long var1) {
      this.nX.X();
      this.pi = 0;
      this.e = 0;
      this.pu = false;
      this.h = this.T(Items.RESPAWN_ANCHOR);
      this.py = var1;
      this.T(com.larpclient.si.n.F, a(19967, -15349));
   }

   private void N(long var1) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var3) {
         if (this.Q == null) {
            this.T(com.larpclient.si.n.j, a(19849, 26103));
            return;
         }

         var10000 = this;
      }

      label124: {
         BlockState var4 = var10000.p9.level.getBlockState(this.Q);
         boolean var9 = var4.is(Blocks.RESPAWN_ANCHOR);
         if (!var3) {
            if (!var9) {
               var10000 = this;
               if (!var3) {
                  qt.P(this.pk);
                  if (!this.pu) {
                     this.pu = true;
                     this.pC = 0;
                  }

                  var10000 = this;
               }

               d var16 = var10000;
               if (!var3) {
                  if (++var10000.pC < 3) {
                     return;
                  }

                  var10000 = this;
                  var16 = this;
               }

               var10000.pF = var16.f;
               this.A.remove(com.larpclient.loader.features.q0.w.y(this.Q.getX(), this.Q.getY(), this.Q.getZ()));
               this.T(com.larpclient.si.n.K, a(19738, -3002));
               return;
            }

            var10000 = this;
            if (var3) {
               break label124;
            }

            var9 = this.pu;
         }

         if (var9) {
            var10000 = this;
            if (var3) {
               break label124;
            }

            this.pu = false;
            if (++this.pD >= 2) {
               gw.C(this.e(), a(19825, 7929), new Object[]{this.Q.toShortString()});
               this.T(com.larpclient.si.n.B, a(19821, -20663));
               return;
            }
         }

         var10000 = this;
      }

      if (!var3) {
         if (!var10000.M()) {
            this.E$V();
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (++var10000.pi > 900) {
            this.d(a(19771, 19710));
            return;
         }

         var10000 = this;
      }

      double var5 = var10000.t();
      var10000 = this;
      if (!var3) {
         if (this.p9.player.getEyePosition().distanceTo(Vec3.atCenterOf(this.Q)) > var5 + 0.2) {
            this.T(com.larpclient.si.n.P, a(19729, 15139));
            return;
         }

         var10000 = this;
      }

      label104:
      if (!var3) {
         if (var10000.f()) {
            var10000 = this;
            if (var3) {
               break label104;
            }

            if (this.i(this.Q)) {
               this.d(a(19940, 10224));
               return;
            }
         }

         var10000 = this;
      }

      label127: {
         int var10001;
         label128: {
            BlockPos var7 = var10000.Q;
            this.u();
            byte var8 = qt.D(this.pk, var7, var5, true, 12.0F, this::B, () -> {
               boolean var1x = com.larpclient.loader.features.q0.a.bP;
               boolean var10000x = this.z();
               if (!var1x) {
                  var10000x = !var10000x;
               }

               return var10000x;
            });
            int var12 = var8;
            if (!var3) {
               if (var8 != 0) {
                  this.e = 0;
                  return;
               }

               var10000 = this;
               var10001 = this.e;
               if (var3) {
                  break label128;
               }

               var12 = ++this.e;
            }

            if (var12 <= 20) {
               return;
            }

            var10000 = this;
            if (var3) {
               break label127;
            }

            this.pP.add(this.T());
            var10000 = this;
            var10001 = 0;
         }

         var10000.e = var10001;
         if (this.pP.size() >= 3) {
            this.d(a(19805, 24247));
            return;
         }

         gw.a(this.e(), a(19743, -32170), new Object[]{this.Q.toShortString(), this.p9.player.blockPosition().toShortString()});
         this.nX.X();
         var10000 = this;
      }

      var10000.T(com.larpclient.si.n.P, a(19819, 1893));
   }

   private void y$V() {
      java.lang.String var10 = null;
      java.lang.String var9 = null;
      d var11 = null;
      d var13 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      this.L$V();
      int var2 = this.T(Items.RESPAWN_ANCHOR);
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 > this.h) {
            int var5;
            String var14;
            Object[] var15;
            String var18;
            Object[] var10003;
            byte var10004;
            label86: {
               var5 = var2 - this.h;
               this.pS += var5;
               var10 = this.e();
               var14 = a(19823, 7056);
               var15 = new Object[]{var5, var5 == 1 ? "" : "s", null, null};
               var10003 = var15;
               var10004 = 2;
               d var17 = this;
               if (!var1) {
                  var15[2] = this.pS;
                  var10003 = var15;
                  var10004 = 3;
                  if (this.p0 <= 0) {
                     var18 = "";
                     break label86;
                  }

                  var17 = this;
               }

               var18 = ", it had " + var17.p0 + " charges";
            }

            label79: {
               var10003[var10004] = var18;
               gw.C(var10, var14, var15);
               this.p(((com.larpclient.loader.features.q0.d.b)null).q, "+" + var5 + " anchor" + (var5 == 1 ? "" : "s") + " (" + this.pS + " total)");
               var11 = this;
               label78:
               if (!var1) {
                  this.N();
                  this.p$V();
                  if ((Boolean)this.pX.getValue()) {
                     var11 = this;
                     if (var1) {
                        break label78;
                     }

                     if (!this.px) {
                        long var19;
                        var10000 = (var19 = System.currentTimeMillis() - this.p4) == 0L ? 0 : (var19 < 0L ? -1 : 1);
                        if (var1) {
                           break label79;
                        }

                        if (var10000 >= 0) {
                           this.o$V();
                           return;
                        }
                     }
                  }

                  var11 = this.R.getValue();
               }

               var10000 = ((Double)var11).intValue();
            }

            int var6 = var10000;
            if (!var1) {
               label65: {
                  if (var6 > 0) {
                     var13 = this;
                     if (var1) {
                        break label65;
                     }

                     if (this.pS >= var6) {
                        this.e("collected " + this.pS + " anchors");
                        return;
                     }
                  }

                  var13 = this;
               }

               var13.T(com.larpclient.si.n.j, a(19873, -21054));
            }

            return;
         }

         var10000 = this.f - this.pF;
      }

      int var3 = var10000;
      var10000 = var3;
      if (!var1) {
         if (var3 > 200) {
            String var16;
            String var10001;
            Object[] var10002;
            label96: {
               var9 = this.e();
               var10001 = a(19931, -13157);
               var10002 = new Object[1];
               d var10005 = this;
               if (!var1) {
                  if (this.Q == null) {
                     var16 = "?";
                     break label96;
                  }

                  var10005 = this;
               }

               var16 = var10005.Q.toShortString();
            }

            var10002[0] = var16;
            gw.C(var9, var10001, var10002);
            this.N();
            this.p$V();
            this.T(com.larpclient.si.n.j, a(19948, -29623));
            return;
         }

         var10000 = var3;
      }

      if (var10000 >= 10) {
         ItemEntity var4 = this.j(Items.RESPAWN_ANCHOR, 8.0);
         if (!var1) {
            if (var4 == null) {
               return;
            }

            this.r(var4);
         }
      }
   }

   private void e(String var1) {
      gw.C(this.e(), a(19917, 22903), new Object[]{var1});
      this.p(((com.larpclient.loader.features.q0.d.b)null).q, "Done, " + var1 + ".");
      this.ne = "Done: " + var1;
      this.o(this.ne);
      this.pa = com.larpclient.si.n.z;
      this.a();
   }

   private ItemEntity j(Item var1, double var2) {
      List var4 = this.p9.level.getEntitiesOfClass(ItemEntity.class, this.p9.player.getBoundingBox().inflate(var2), var1x -> {
         boolean var2x = com.larpclient.loader.features.q0.a.bP;
         ItemEntity var10000 = var1x;
         if (!var2x) {
            if (!var1x.isAlive()) {
               return false;
            }

            var10000 = var1x;
         }

         boolean var3 = var10000.getItem().is(var1);
         return var2x ? var3 : var3;
      });
      return var4.stream().min(Comparator.comparingDouble(var1x -> var1x.distanceToSqr(this.p9.player))).orElse(null);
   }

   private void r(ItemEntity var1) {
      boolean var2;
      d var10;
      label56: {
         label61: {
            BlockPos var3;
            BlockPos var4;
            label62: {
               boolean var10000 = com.larpclient.loader.features.q0.a.bP;
               var3 = BlockPos.containing(var1.position());
               var2 = var10000;
               var4 = this.z$BlockPos();
               double var11;
               int var8 = (var11 = Math.hypot(var1.getX() - this.p9.player.getX(), var1.getZ() - this.p9.player.getZ()) - 0.6) == 0.0
                  ? 0
                  : (var11 < 0.0 ? -1 : 1);
               if (!var2) {
                  if (var8 < 0) {
                     return;
                  }

                  var10 = this;
                  if (var2) {
                     break label62;
                  }

                  var8 = (this.nX.V() ? 1 : 0);
               }

               if (var8 != 0) {
                  var10 = this;
                  if (var2) {
                     break label56;
                  }

                  if (this.f - this.pc <= 20) {
                     break label61;
                  }
               }

               var10 = this;
            }

            var10.pc = this.f;
            w.h var5 = ((w.h)null).around(var4.getX(), var4.getY(), var4.getZ(), var3.getX(), var3.getY(), var3.getZ(), 6, 6, 4);
            com.larpclient.loader.features.q0.w.v var6 = com.larpclient.loader.features.q0.w.q(
               this.H(null),
               var4.getX(),
               var4.getY(),
               var4.getZ(),
               ((w.o)null).i(var1.getX(), var3.getY(), var1.getZ(), 0.5, 1.0),
               var5,
               ((com.larpclient.loader.features.q0.w.j)null).walking(4000)
            );
            if (var2) {
               return;
            }

            if (!var6.found() || var6.steps().isEmpty()) {
               this.M(var1.position());
               return;
            }

            this.nX.k(var6.steps());
         }

         var10 = this;
      }

      com.larpclient.loader.features.q0.s.i var7 = var10.nX.X(this.t(), this::h, false);
      if (!var2) {
         this.e$V();
         if (var7 != com.larpclient.loader.features.q0.s.i.i && var7 != com.larpclient.loader.features.q0.s.i.k) {
            return;
         }

         this.nX.X();
      }

      this.M(var1.position());
   }

   private void M(Vec3 var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Vec3 var3 = var1.subtract(this.p9.player.position()).multiply(1.0, 0.0, 1.0);
      double var4 = var3.length();
      boolean var2 = var10000;
      double var9 = var4;
      if (!var2) {
         var9 = var4 < 1.0E-6 ? 0.0 : this.p9.player.getDeltaMovement().multiply(1.0, 0.0, 1.0).dot(var3.normalize());
      }

      double var6 = var9;
      this.pW = true;
      boolean var8 = this.pp.d(var4, var6, q7.i(this.pk));
      this.y = var8 ? var3 : Vec3.ZERO;
   }

   private void e$V() {
      this.y = this.nX.c();
      this.pG = this.nX.Y();
      this.pW = this.nX.a();
      this.s = this.nX.Z();
   }

   private void E$V() {
      d var10000;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label46:
      if (!var1) {
         this.N();
         if ((Boolean)this.pd.getValue()) {
            var10000 = this;
            if (var1) {
               break label46;
            }

            if (this.b$Z()) {
               var10000 = this;
               if (var1) {
                  break label46;
               }

               if (this.T(Items.RESPAWN_ANCHOR) > 0) {
                  this.d = this.Q != null ? com.larpclient.si.n.P : com.larpclient.si.n.j;
                  this.p3 = 0;
                  this.P = this.f;
                  var10000 = this;
                  label34:
                  if (!var1) {
                     this.pq = 0;
                     this.p8 = null;
                     if (this.N != null) {
                        var10000 = this;
                        if (var1) {
                           break label34;
                        }

                        if (!this.p9.level.getBlockState(this.N).is(Blocks.ENDER_CHEST)) {
                           this.N = null;
                        }
                     }

                     this.m = this.T(Items.RESPAWN_ANCHOR);
                     gw.C(this.e(), a(19731, 11933), new Object[]{this.m});
                     var10000 = this;
                  }

                  var10000.T(com.larpclient.si.n.i, a(19966, -10781));
                  return;
               }
            }
         }

         var10000 = this;
      }

      var10000.J(this.T(Items.RESPAWN_ANCHOR) > 0 ? a(19963, -24054) : a(19909, -28583));
   }

   private void l() {
      int var2 = 0;
      boolean var1;
      d var10000;
      label61: {
         label62: {
            var1 = com.larpclient.loader.features.q0.a.bP;
            var10000 = this;
            if (!var1) {
               if (this.p8 != null) {
                  var2 = this.p3;
                  if (var1) {
                     break label62;
                  }

                  if (this.p3 <= 1) {
                     this.D(this.p8);
                     return;
                  }
               }

               var10000 = this;
            }

            if (var1) {
               break label61;
            }

            var2 = var10000.f - this.P;
         }

         if (var2 > 300) {
            this.D("step " + this.p3 + " took too long");
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.p9.player.onGround()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         switch (var10000.p3) {
            case 0:
               this.Q();
               if (!var1) {
                  return;
               }
            case 1:
               this.X();
               if (!var1) {
                  return;
               }
            case 2:
               this.A();
               if (!var1) {
                  return;
               }
            case 3:
               this.V();
               if (!var1) {
                  return;
               }
            case 4:
               this.K();
               if (!var1) {
                  return;
               }
            case 5:
               this.T();
               if (!var1) {
                  return;
               }
            default:
               var10000 = this;
         }
      }

      var10000.D(a(19780, -20976));
   }

   private void V(int var1) {
      this.p3 = var1;
      this.P = this.f;
   }

   private void Q() {
      int var10 = 0;
      boolean var1;
      d var10000;
      var1 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label84:
      if (!var1) {
         if (this.N != null) {
            var10000 = this;
            if (var1) {
               break label84;
            }

            if (this.p9.level.getBlockState(this.N).is(Blocks.ENDER_CHEST)) {
               this.V(1);
               return;
            }
         }

         var10000 = this;
      }

      label88: {
         if (!var1) {
            if (var10000.N != null) {
               break label88;
            }

            var10000 = this;
         }

         BlockPos var2 = var10000.z$BlockPos();
         int[] var3 = com.larpclient.loader.features.q0.x.U(this.H(this.Q), var2.getX(), var2.getY(), var2.getZ());
         if (var1) {
            return;
         }

         if (var3 == null) {
            this.D(a(19835, -27117));
            return;
         }

         this.N = new BlockPos(var3[0], var3[1], var3[2]);
      }

      label89: {
         int var5 = com.larpclient.loader.features.q0.u.J(var0 -> var0.is(Items.ENDER_CHEST));
         int var7 = var5;
         if (!var1) {
            if (var5 < 0) {
               this.D(a(19753, 3357));
               return;
            }

            var10000 = this;
            if (var1) {
               break label89;
            }

            var7 = (this.s(var5) ? 1 : 0);
         }

         if (var7 == 0) {
            this.o(a(19752, 21349));
            return;
         }

         var10000 = this;
      }

      label91: {
         label92: {
            BlockPos var6 = var10000.N;
            byte var4 = rj.v(this.pk, var6, Items.ENDER_CHEST, this.t(), true, true, () -> rj.K(var6), var2x -> {
               boolean var3x = com.larpclient.loader.features.q0.a.bP;
               String var10000x = this.e();
               String var10001 = a(19816, 32551);
               Object[] var10002 = new Object[2];
               Object[] var10003 = var10002;
               byte var10004 = 0;
               String var10005 = var6.toShortString();
               if (!var3x) {
                  var10002[0] = var10005;
                  var10003 = var10002;
                  var10004 = 1;
                  var10005 = var2x ? a(19941, -403) : a(19781, 16005);
               }

               var10003[var10004] = var10005;
               gw.a(var10000x, var10001, var10002);
            });
            int var9 = var4;
            if (!var1) {
               if (var4 != 0) {
                  return;
               }

               var10 = this.f;
               if (var1) {
                  break label92;
               }

               var9 = this.f - this.P;
            }

            if (var9 <= 60) {
               return;
            }

            var10000 = this;
            if (var1) {
               break label91;
            }

            this.N = null;
            this.P = this.f;
            var10 = ++this.pq;
         }

         if (var10 < 3) {
            return;
         }

         var10000 = this;
      }

      var10000.D(a(19907, -23900));
   }

   private void X() {
      boolean var1;
      d var3;
      label46: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         Minecraft var10000 = this.p9;
         if (!var1) {
            if (this.p9.player.containerMenu instanceof ChestMenu) {
               this.V(2);
               return;
            }

            var3 = this;
            if (var1) {
               break label46;
            }

            var10000 = this.p9;
         }

         if (var10000.level.getBlockState(this.N).is(Blocks.ENDER_CHEST)) {
            if (com.larpclient.loader.features.q0.y.D() != null) {
               return;
            }

            ItemStack var2 = this.p9.player.getMainHandItem();
            if (!var1 && this.f % 10 == 0) {
               rj.G(
                  this.pk,
                  this.N,
                  var2.getItem(),
                  this.t(),
                  true,
                  false,
                  () -> com.larpclient.loader.features.q0.y.D() == null,
                  var1x -> gw.a(this.e(), a(19960, -546), new Object[]{var1x ? a(19908, 13476) : a(19718, -11951)})
               );
            }

            return;
         }

         var3 = this;
      }

      if (!var1) {
         if (++var3.pq >= 3) {
            this.D(a(19910, -2544));
            return;
         }

         this.N = null;
         var3 = this;
      }

      var3.V(0);
   }

   private void A() {
      java.lang.String var14 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      AbstractContainerMenu var3 = this.p9.player.containerMenu;
      if (!var1) {
         if (var3 instanceof ChestMenu var2 && !var1) {
            double var16;
            int var10000 = (var16 = this.p9.player.getDeltaMovement().horizontalDistanceSqr() - 1.0E-4) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
            if (!var1) {
               if (var10000 > 0) {
                  return;
               }

               var10000 = var2.getRowCount() * 9;
            }

            int var8 = var10000;
            int var4 = -1;
            int var5 = 0;
            int var6 = 0;

            label122: {
               while (true) {
                  if (var6 < var2.slots.size()) {
                     if (var1) {
                        break;
                     }

                     label133: {
                        ItemStack var7 = ((Slot)var2.slots.get(var6)).getItem();
                        var10000 = var6;
                        if (!var1) {
                           if (var6 < var8) {
                              var10000 = (var7.isEmpty() ? 1 : 0);
                              label111:
                              if (!var1) {
                                 if (var10000 == 0) {
                                    ItemStack var11 = var7;
                                    if (!var1) {
                                       if (!var7.is(Items.RESPAWN_ANCHOR)) {
                                          break label133;
                                       }

                                       var11 = var7;
                                    }

                                    var10000 = var11.getCount();
                                    if (var1) {
                                       break label111;
                                    }

                                    if (var10000 >= var7.getMaxStackSize()) {
                                       break label133;
                                    }
                                 }

                                 var10000 = 1;
                              }

                              var5 = var10000;
                              if (!var1) {
                                 break label133;
                              }
                           }

                           var10000 = var4;
                        }

                        if (!var1) {
                           if (var10000 >= 0) {
                              break label133;
                           }

                           var10000 = (var7.is(Items.RESPAWN_ANCHOR) ? 1 : 0);
                        }

                        if (!var1) {
                           if (var10000 == 0) {
                              break label133;
                           }

                           var10000 = var6;
                        }

                        var4 = var10000;
                     }

                     var6++;
                     if (!var1) {
                        continue;
                     }
                  }

                  var10000 = var4;
                  if (var1) {
                     break label122;
                  }

                  if (var4 >= 0) {
                     var10000 = var5;
                     if (var1) {
                        break label122;
                     }

                     if (var5 != 0) {
                        d var13 = this;
                        if (!var1) {
                           if (this.f - this.pR < 4) {
                              return;
                           }

                           this.pR = this.f;
                           var13 = this;
                        }

                        var13.p9.gameMode.handleContainerInput(var2.containerId, var4, 0, ContainerInput.QUICK_MOVE, this.p9.player);
                        return;
                     }
                  }

                  var6 = Math.max(0, this.m - this.T(Items.RESPAWN_ANCHOR));
                  break;
               }

               var10000 = var6;
            }

            if (var10000 == 0) {
               this.p8 = var4 < 0 ? a(19915, 27509) : a(19877, 6536);
            }

            String var15;
            String var10001;
            Object[] var10002;
            label76: {
               var14 = this.e();
               var10001 = a(19783, -60);
               var10002 = new Object[]{var6, null};
               d var10005 = this;
               if (!var1) {
                  if (this.p8 == null) {
                     var15 = "";
                     break label76;
                  }

                  var10005 = this;
               }

               var15 = " (" + var10005.p8 + ")";
            }

            var10002[1] = var15;
            gw.C(var14, var10001, var10002);
            this.V(3);
            return;
         }

         this.V(1);
      }
   }

   private void V() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.p9.player.containerMenu instanceof ChestMenu) {
            this.p9.player.closeContainer();
            return;
         }

         this.p6 = this.T(Items.ENDER_CHEST);
         var10000 = this;
      }

      var10000.V(4);
   }

   private void K() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (!this.p9.level.getBlockState(this.N).is(Blocks.ENDER_CHEST)) {
            this.pF = this.f;
            this.V(5);
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.S(new ItemStack(Items.ENDER_CHEST))) {
            this.D(a(19728, -9116));
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.w() < 0) {
            this.D(a(19956, 2222));
            return;
         }

         var10000 = this;
      }

      BlockPos var2 = var10000.N;
      var10000 = this;
      if (!var1) {
         if (qt.D(this.pk, var2, this.t(), true, 12.0F, var1x -> this.w$I(), () -> true)) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.f - this.P <= 60) {
            return;
         }

         var10000 = this;
      }

      var10000.D(a(19905, 23019));
   }

   private void T$V() {
      int var4 = 0;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.T(Items.ENDER_CHEST) > this.p6) {
            qt.P(this.pk);
            int var3 = Math.max(0, this.m - this.T(Items.RESPAWN_ANCHOR));
            if (!var1) {
               if (this.p8 != null && var3 == 0) {
                  this.J("your inventory is full and " + this.p8);
                  return;
               }

               this.p(((com.larpclient.loader.features.q0.d.b)null).q, var3 + " anchors stored in your ender chest");
               this.N = null;
               this.T(this.d, a(19760, -28727));
            }

            return;
         }

         var10000 = this;
      }

      label48: {
         label49: {
            ItemEntity var2 = var10000.j(Items.ENDER_CHEST, 8.0);
            if (var2 != null) {
               var4 = this.f - this.pF;
               if (var1) {
                  break label49;
               }

               if (var4 < 200) {
                  this.r(var2);
                  return;
               }
            }

            var10000 = this;
            if (var1) {
               break label48;
            }

            var4 = this.f - this.pF;
         }

         if (var4 <= 60) {
            return;
         }

         var10000 = this;
      }

      var10000.D(a(19870, 26881));
   }

   private void D(String var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      this.N();
      if (!var2) {
         if (this.p9.player.containerMenu instanceof ChestMenu) {
            this.p9.player.closeContainer();
         }

         gw.C(this.e(), a(19764, 20160), new Object[]{var1});
         this.J("your inventory is full (" + var1 + ")");
      }
   }

   private boolean s(int var1) {
      boolean var2;
      d var5;
      label32: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         Inventory var3 = this.p9.player.getInventory();
         var2 = var10000;
         int var4 = var3.getSelectedSlot();
         if (!var2) {
            if (var4 != var1) {
               qt.P(this.pk);
               var3.setSelectedSlot(var1);
               this.b = var1;
               this.pn = this.f;
               return false;
            }

            var5 = this;
            if (var2) {
               break label32;
            }

            var4 = this.b;
         }

         if (var4 != var1) {
            this.b = var1;
            this.pn = this.f;
         }

         var5 = this;
      }

      int var6 = var5.f;
      if (!var2) {
         var6 = var5.f - this.pn >= 3 ? 1 : 0;
      }

      return (var6 != 0);
   }

   private void o$V() {
      this.r = 0;
      this.i = this.f;
      this.pM = -1;
      this.w = this.T(Items.RESPAWN_ANCHOR);
      gw.C(this.e(), a(19934, 2744), new Object[]{this.w});
      this.T(com.larpclient.si.n.b, a(19734, -975));
   }

   private void h(int var1) {
      this.r = var1;
      this.i = this.f;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void j() {
      int var28 = 0;
      ChestMenu var27 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.f - this.i > 200) {
            this.Z("the Sell menu took too long (step " + (this.r + 1) + ")");
            return;
         }

         var10000 = this;
      }

      ChestMenu var12;
      int var17;
      label421: {
         if (!var1) {
            label390: {
               label361: {
                  switch (var10000.r) {
                     case 0:
                        var10000 = this;
                        if (!var1) {
                           if (!this.p9.player.onGround()) {
                              return;
                           }

                           var10000 = this;
                        }

                        if (var10000.p9.player.containerMenu != this.p9.player.inventoryMenu) {
                           return;
                        }

                        label373: {
                           int var20 = (com.larpclient.loader.features.q0.y.D() instanceof AbstractContainerScreen ? 1 : 0);
                           if (!var1) {
                              if (var20 != 0) {
                                 return;
                              }

                              var10000 = this;
                              if (var1) {
                                 break label373;
                              }

                              var20 = this.T(Items.RESPAWN_ANCHOR);
                           }

                           if (var20 == 0) {
                              this.C();
                              return;
                           }

                           this.p9.player.connection.sendCommand(a(19962, 12390));
                           var10000 = this;
                        }

                        var10000.h(1);
                        if (!var1) {
                           return;
                        }
                     case 1:
                        var12 = this.g();
                        ChestMenu var22 = var12;
                        if (!var1) {
                           if (var12 == null) {
                              return;
                           }

                           var22 = var12;
                        }

                        int var3 = var22.getRowCount() * 9;
                        this.pM = -1;
                        var17 = var3 - 9;

                        label322: {
                           label321: {
                              while (true) {
                                 if (var17 < var3) {
                                    ItemStack var5 = var12.getSlot(var17).getItem();
                                    if (!var1) {
                                       if (var1) {
                                          if (!var5.isEmpty()) {
                                             this.Z(a(19927, -15407));
                                             return;
                                          }

                                          var17++;
                                          if (var1) {
                                             break label321;
                                          }
                                          break;
                                       }

                                       label296:
                                       if (!var5.isEmpty()) {
                                          ItemStack var23 = var5;
                                          if (!var1) {
                                             if (!var5.has(DataComponents.CUSTOM_NAME)) {
                                                var23 = var5;
                                                if (!var1) {
                                                   if (!var5.has(DataComponents.ITEM_NAME)) {
                                                      break label296;
                                                   }

                                                   var23 = var5;
                                                }
                                             } else {
                                                var23 = var5;
                                             }
                                          }

                                          label291:
                                          if (var23.getCount() == 1) {
                                             label366: {
                                                String var6;
                                                ArrayList var8;
                                                label308: {
                                                   var6 = BuiltInRegistries.ITEM.getKey(var5.getItem()).toString();
                                                   ItemLore var7 = (ItemLore)var5.get(DataComponents.LORE);
                                                   var8 = new ArrayList();
                                                   if (!var1) {
                                                      if (var7 == null) {
                                                         break label308;
                                                      }

                                                      Iterator var9 = var7.lines().iterator();
                                                   }

                                                   for (Component var10 : var7.lines()) {
                                                      var8.add(var10.getString());
                                                      if (var1) {
                                                         break label366;
                                                      }

                                                      if (var1) {
                                                         break;
                                                      }
                                                   }
                                                }

                                                byte var24 = (byte)(rx.Z(var6, var5.getHoverName().getString(), var8, var17, var3) ? 1 : 0);
                                                if (var1) {
                                                   if (var24 >= 0) {
                                                      this.Z(a(19751, -18974));
                                                      return;
                                                   }

                                                   this.pM = var17;
                                                   break label291;
                                                }

                                                if (var24 == 0) {
                                                   break label291;
                                                }
                                             }

                                             if (!var1) {
                                                if (this.pM >= 0) {
                                                   this.Z(a(19751, -18974));
                                                   return;
                                                }

                                                this.pM = var17;
                                             } else {
                                                this.pM = var17;
                                             }
                                          }
                                       }

                                       var17++;
                                       if (!var1) {
                                          continue;
                                       }
                                    } else if (!var1) {
                                       continue;
                                    }
                                 }

                                 int var25 = this.pM;
                                 if (!var1) {
                                    if (this.pM < 0) {
                                       this.Z(a(19847, 9262));
                                       return;
                                    }

                                    var25 = 0;
                                 }

                                 var17 = var25;
                                 break;
                              }

                              while (var17 < var3 - 9) {
                                 if (var1) {
                                    break label322;
                                 }

                                 if (!var12.getSlot(var17).getItem().isEmpty()) {
                                    this.Z(a(19927, -15407));
                                    return;
                                 }

                                 var17++;
                                 if (var1) {
                                    break;
                                 }
                              }
                           }

                           this.h(2);
                        }

                        if (!var1) {
                           return;
                        }
                     case 2:
                        break;
                     case 3:
                        var12 = this.g();
                        if (var1) {
                           return;
                        }

                        if (var12 == null) {
                           this.Z(a(19951, -19416));
                           return;
                        }

                        int var18 = this.f;
                        if (!var1) {
                           if (this.f - this.a < 4) {
                              return;
                           }

                           var18 = (var12.getCarried().isEmpty() ? 1 : 0);
                        }

                        if (var18 == 0) {
                           return;
                        }

                        this.a = this.f;
                        this.p9.gameMode.handleContainerInput(var12.containerId, this.pM, 0, ContainerInput.PICKUP, this.p9.player);
                        this.h(4);
                        if (!var1) {
                           return;
                        }
                     default:
                        break label390;
                  }

                  var12 = this.g();
                  if (var1) {
                     return;
                  }

                  if (var12 == null) {
                     this.Z(a(19749, 31056));
                     return;
                  }

                  label375: {
                     double var34;
                     int var26 = (var34 = this.p9.player.getDeltaMovement().horizontalDistanceSqr() - 1.0E-4) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
                     if (!var1) {
                        if (var26 > 0) {
                           return;
                        }

                        var27 = var12;
                        if (var1) {
                           break label375;
                        }

                        var26 = (var12.getCarried().isEmpty() ? 1 : 0);
                     }

                     if (var26 == 0) {
                        return;
                     }

                     var27 = var12;
                  }

                  int var15 = var27.getRowCount() * 9;
                  var17 = var15;

                  while (true) {
                     if (var17 < var12.slots.size()) {
                        if (var1) {
                           break;
                        }

                        var28 = (((Slot)var12.slots.get(var17)).getItem().is(Items.RESPAWN_ANCHOR) ? 1 : 0);
                        if (var1) {
                           break label361;
                        }

                        if (var28 != 0) {
                           var10000 = this;
                           if (var1) {
                              break label421;
                           }

                           var28 = this.f - this.a;
                           break label361;
                        }

                        var17++;
                        if (!var1) {
                           continue;
                        }
                     }

                     var10000 = this;
                     if (!var1) {
                        if (this.y(var12) == 0) {
                           this.Z(a(19937, -9607));
                           return;
                        }

                        var10000 = this;
                     }

                     var10000.h(3);
                     break;
                  }

                  if (!var1) {
                     return;
                  }

                  var12 = this.g();
                  if (var1) {
                     return;
                  }

                  if (var12 == null) {
                     this.Z(a(19951, -19416));
                     return;
                  }

                  int var31 = this.f;
                  if (!var1) {
                     if (this.f - this.a < 4) {
                        return;
                     }

                     var31 = (var12.getCarried().isEmpty() ? 1 : 0);
                  }

                  if (var31 == 0) {
                     return;
                  }

                  this.a = this.f;
                  this.p9.gameMode.handleContainerInput(var12.containerId, this.pM, 0, ContainerInput.PICKUP, this.p9.player);
                  this.h(4);
                  if (!var1) {
                     return;
                  }
                  break label390;
               }

               if (var28 < 4) {
                  return;
               }

               this.a = this.f;
               var10000 = this;
               break label421;
            }

            var10000 = this;
         }

         var12 = var10000.g();
         ChestMenu var32 = var12;
         if (!var1) {
            label197:
            if (var12 != null) {
               var10000 = this;
               if (!var1) {
                  if (this.y(var12) <= 0) {
                     break label197;
                  }

                  var10000 = this;
               }

               if (!var1) {
                  if (var10000.f - this.i <= 100) {
                     return;
                  }

                  var10000 = this;
               }

               var10000.Z(a(19844, 23037));
               return;
            }

            var32 = var12;
         }

         if (var32 != null) {
            this.p9.player.closeContainer();
         }

         this.C();
         return;
      }

      var10000.p9.gameMode.handleContainerInput(var12.containerId, var17, 0, ContainerInput.QUICK_MOVE, this.p9.player);
   }

   private int y(ChestMenu var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var3 = 0;
      int var4 = var1.getRowCount() * 9;
      int var5 = 0;
      boolean var2 = (var10000 != 0);

      while (true) {
         if (var5 < var4 - 9) {
            ItemStack var6 = var1.getSlot(var5).getItem();
            if (!var2) {
               var10000 = (var6.is(Items.RESPAWN_ANCHOR) ? 1 : 0);
               if (var2) {
                  break;
               }

               if (var10000 != 0) {
                  var3 += var6.getCount();
               }

               var5++;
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

   private ChestMenu g() {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Screen var4 = com.larpclient.loader.features.q0.y.D();
      boolean var1 = var10000;
      Screen var6 = var4;
      if (!var1) {
         if (!(var4 instanceof ContainerScreen)) {
            return null;
         }

         var6 = var4;
      }

      ContainerScreen var2 = (ContainerScreen)var6;
      AbstractContainerMenu var5 = this.p9.player.containerMenu;
      AbstractContainerMenu var7 = var5;
      if (!var1) {
         if (!(var5 instanceof ChestMenu)) {
            return null;
         }

         var7 = var5;
      }

      ChestMenu var3 = (ChestMenu)var7;
      ContainerScreen var8 = var2;
      if (!var1) {
         if (var2.getMenu() != var3) {
            return null;
         }

         var8 = var2;
      }

      return rh.U(var8.getTitle().getString(), a(19945, 21489)) ? var3 : null;
   }

   private void C() {
      d var5 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      int var2 = Math.max(0, this.w - this.T(Items.RESPAWN_ANCHOR));
      boolean var1 = var10000;
      Object var4 = this;
      if (!var1) {
         this.v += var2;
         gw.C(this.e(), a(19839, -10367), new Object[]{var2, this.v});
         if (var2 > 0) {
            this.p(((com.larpclient.loader.features.q0.d.b)null).q, "Sold " + var2 + " anchor" + (var2 == 1 ? "" : "s") + " (" + this.v + " this run)");
         }

         var4 = this.R.getValue();
      }

      int var3 = ((Double)var4).intValue();
      if (!var1) {
         label29: {
            if (var3 > 0) {
               var5 = this;
               if (var1) {
                  break label29;
               }

               if (this.pS >= var3) {
                  this.e("collected " + this.pS + " anchors");
                  return;
               }
            }

            var5 = this;
         }

         var5.T(com.larpclient.si.n.j, a(19830, -6265));
      }
   }

   private void Z(String var1) {
      d var4 = null;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      Object var10000 = this.p9;
      if (!var2) {
         if (this.p9.player.containerMenu instanceof ChestMenu) {
            this.p9.player.closeContainer();
         }

         this.p4 = System.currentTimeMillis() + 300000L;
         gw.C(this.e(), a(19739, -14270), new Object[]{var1});
         this.p(((com.larpclient.loader.features.q0.d.b)null).J, "Could not sell anchors: " + var1);
         var10000 = this.R.getValue();
      }

      int var3 = ((Double)var10000).intValue();
      if (!var2) {
         label24: {
            if (var3 > 0) {
               var4 = this;
               if (var2) {
                  break label24;
               }

               if (this.pS >= var3) {
                  this.e("collected " + this.pS + " anchors");
                  return;
               }
            }

            var4 = this;
         }

         var4.T(com.larpclient.si.n.j, a(19732, -14671));
      }
   }

   private boolean e$Z() {
      int var10 = 0;
      int var16 = 0;
      LocalPlayer var2 = this.p9.player;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         switch (this.G) {
            case i:
               var10000 = this;
               if (!var1) {
                  label126:
                  if (this.f - this.pg <= 40) {
                     var10000 = this;
                     if (!var1) {
                        if (!this.U()) {
                           break label126;
                        }

                        var10000 = this;
                     }

                     if (!var1) {
                        if (!q7.i(var10000.pk)) {
                           return true;
                        }

                        var10000 = this;
                     }

                     label114: {
                        label163: {
                           float[] var5 = var10000.pp.C(var2.getYRot(), var2.getXRot(), this.po, this.pZ, false);
                           var10000 = this;
                           if (!var1) {
                              h_.S(this.pk, com.larpclient.h_.d.P, var5[0], var5[1], 1.0);
                              if (!(Math.abs(Mth.wrapDegrees(this.po - var2.getYRot())) <= 0.75F)) {
                                 break label163;
                              }

                              var10000 = this;
                           }

                           float var18;
                           var16 = (var18 = Math.abs(var10000.pZ - var2.getXRot()) - 0.75F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
                           if (var1) {
                              break label114;
                           }

                           if (var16 <= 0) {
                              var16 = 1;
                              break label114;
                           }
                        }

                        var16 = 0;
                     }

                     int var4 = var16;
                     int var17 = var4;
                     if (!var1) {
                        if (var4 != 0) {
                           double var19;
                           int var21 = (var19 = var2.getDeltaMovement().horizontalDistanceSqr() - 1.0E-5) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
                           if (var1) {
                              return (var21 != 0);
                           }

                           if (var21 < 0) {
                              this.r();
                           }
                        }

                        var17 = 1;
                     }

                     return (var17 != 0);
                  }

                  this.G = d.f.s;
                  var10000 = this;
               }

               var10000.S = this.f + 60;
               return false;
            case U:
               label96: {
                  label158: {
                     LocalPlayer var9 = var2;
                     if (!var1) {
                        if (!(var2.position().distanceTo(this.pA) > 4.0)) {
                           break label158;
                        }

                        var9 = var2;
                     }

                     var10 = (((var9.onGround() ? 1 : 0) != 0) ? 1 : 0);
                     if (var1) {
                        break label96;
                     }

                     if (var10 != 0) {
                        var10 = 1;
                        break label96;
                     }
                  }

                  var10 = 0;
               }

               int var3;
               label83: {
                  var3 = var10;
                  int var11 = var3;
                  if (!var1) {
                     if (var3 != 0) {
                        break label83;
                     }

                     if (var1) {
                        return (this.f != 0);
                     }

                     var11 = this.f - this.pg;
                  }

                  if (var11 <= 100) {
                     return true;
                  }
               }

               gw.C(this.e(), var3 != 0 ? a(19813, 14593) : a(19922, -30231), new Object[]{var2.blockPosition().toShortString()});
               this.G = d.f.s;
               this.S = this.f + 20;
               this.nX.X();
               return true;
            default:
               var10000 = this;
         }
      }

      int var6 = var10000.f;
      if (!var1) {
         if (var10000.f >= this.S) {
            byte var20 = (byte)(this.U() ? 1 : 0);
            if (var1) {
               return (var20 != 0);
            }

            label140:
            if (var20 != 0) {
               label166: {
                  boolean var7 = var2.onGround();
                  if (!var1) {
                     if (!var7) {
                        break label140;
                     }

                     var10000 = this;
                     if (var1) {
                        break label166;
                     }

                     var7 = this.L();
                  }

                  if (!var7) {
                     this.S = this.f + 100;
                     return false;
                  }

                  this.N();
                  this.G = d.f.i;
                  var10000 = this;
               }

               var10000.pg = this.f;
               return true;
            }
         }

         var6 = 0;
      }

      return (var6 != 0);
   }

   private boolean U() {
      boolean var1;
      LocalPlayer var2;
      LocalPlayer var5;
      label41: {
         label42: {
            boolean var10000 = com.larpclient.loader.features.q0.a.bP;
            var2 = this.p9.player;
            int var3 = com.larpclient.loader.features.q0.u.J(var0 -> var0.is(Items.ENDER_PEARL));
            var1 = var10000;
            int var4 = var3;
            if (!var1) {
               if (var3 < 0) {
                  return false;
               }

               var5 = var2;
               if (var1) {
                  break label42;
               }

               var4 = (var2.getCooldowns().isOnCooldown(var2.getInventory().getItem(var3)) ? 1 : 0);
            }

            if (var4 != 0) {
               return false;
            }

            var5 = var2;
            if (var1) {
               break label41;
            }
         }

         if (var5.getArmorValue() < 12) {
            return false;
         }

         var5 = var2;
      }

      float var7;
      int var6 = (var7 = var5.getHealth() + var2.getAbsorptionAmount() - 12.0F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      return (boolean)(var1 ? (var6 != 0) : var6 >= 0);
   }

   private boolean L() {
      com.larpclient.x.n var29 = null;
      y var2 = this.H(this.Q);
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      x$k var3 = com.larpclient.loader.features.q0.x.R(var2, this.Q.getX(), this.Q.getY(), this.Q.getZ(), this.O());
      ArrayList var4 = new ArrayList();
      Iterator var5 = var3.exposed().iterator();
      boolean var1 = (var10000 != 0);

      label156:
      while (true) {
         label154:
         if (var5.hasNext()) {
            com.larpclient.loader.features.q0.x.o var6 = (com.larpclient.loader.features.q0.x.o)var5.next();
            if (var1) {
               break;
            }

            if (!var1) {
               if (var4.size() >= 3) {
                  break label154;
               }

               var4.add(new Vec3(var6.x() + 0.5, var6.y(), var6.z() + 0.5));
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = (var4.isEmpty() ? 1 : 0);
         if (!var1) {
            if (var10000 == 0) {
               break;
            }

            var10000 = (byte)-4;
         }

         byte var16 = var10000;

         while (true) {
            if (var16 > 4) {
               break label156;
            }

            ArrayList var24 = var4;

            label135:
            while (true) {
               var10000 = var24.size();
               if (!var1) {
                  if (var10000 >= 3) {
                     break label156;
                  }

                  var10000 = -4;
               }

               int var18 = var10000;

               while (true) {
                  if (var18 > 4) {
                     break label135;
                  }

                  var24 = var4;
                  if (var1) {
                     break;
                  }

                  var10000 = var4.size();
                  if (!var1) {
                     if (var10000 >= 3) {
                        break label135;
                     }

                     var10000 = this.Q.getX() + var16;
                  }

                  int var7 = var10000;
                  int var8 = this.Q.getZ() + var18;
                  int var9 = this.p9.level.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, var7, var8);
                  if (!var1) {
                     label127:
                     if (var2.floor(var7, var9 - 1, var8)) {
                        y var27 = var2;
                        if (!var1) {
                           if (!var2.open(var7, var9, var8)) {
                              break label127;
                           }

                           var27 = var2;
                        }

                        if (!var1 && var27.open(var7, var9 + 1, var8)) {
                           var4.add(new Vec3(var7 + 0.5, var9, var8 + 0.5));
                        }
                     }

                     var18 += 4;
                  }

                  if (var1) {
                     break label135;
                  }
               }
            }

            var16 += 4;
            if (var1) {
               break label156;
            }
         }
      }

      g8 var17 = new g8(this.p9.level, this.p9.player);
      Vec3 var19 = this.p9.player.getEyePosition();
      Iterator var20 = var4.iterator();

      while (true) {
         if (var20.hasNext()) {
            Vec3 var21 = (Vec3)var20.next();
            float var22 = (float)(Math.toDegrees(Math.atan2(var21.z - var19.z, var21.x - var19.x)) - 90.0);
            Vec3 var10 = null;
            if (var1) {
               break;
            }

            float var11 = 0.0F;
            int var12 = Integer.MAX_VALUE;
            int var13 = -55;

            label91: {
               while (var13 <= 45) {
                  if (var1) {
                     break label91;
                  }

                  com.larpclient.x.n var14 = com.larpclient.x.t(com.larpclient.x.a.thrown(var19, Vec3.directionFromRotation(var13, var22), Vec3.ZERO), var17);
                  Vec3 var15 = var14.j();
                  if (!var1) {
                     label77:
                     if (var15 != null) {
                        label169: {
                           double var30;
                           var10000 = (var30 = var15.distanceTo(var21) - 2.0) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                           if (!var1) {
                              if (var10000 > 0) {
                                 break label77;
                              }

                              var29 = var14;
                              if (var1) {
                                 break label169;
                              }

                              var10000 = var14.Z();
                           }

                           if (var10000 >= var12) {
                              break label77;
                           }

                           var10 = var15;
                           var11 = var13;
                           var29 = var14;
                        }

                        var12 = var29.Z();
                     }

                     var13++;
                  }

                  if (var1) {
                     break;
                  }
               }

               if (var10 != null) {
                  this.po = var22;
                  this.pZ = var11;
                  this.pz = var10;
                  gw.C(this.e(), a(19862, -10035), new Object[]{BlockPos.containing(var10).toShortString(), var11, var12});
                  return true;
               }
            }

            if (!var1) {
               continue;
            }
         }

         gw.a(this.e(), a(19871, 13741), new Object[]{this.Q.toShortString()});
         break;
      }

      return false;
   }

   private void r() {
      LocalPlayer var1 = this.p9.player;
      this.pA = var1.position();
      q7.j(this.pk, () -> {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         int var3 = com.larpclient.loader.features.q0.u.J(var0 -> var0.is(Items.ENDER_PEARL));
         boolean var2 = var10000;
         if (var3 >= 0) {
            Inventory var4 = var1.getInventory();
            int var5 = var4.getSelectedSlot();
            Inventory var13 = var4;
            if (!var2) {
               var4.setSelectedSlot(var3);
               boolean var8 = false /* VF: Semaphore variable */;

               try {
                  var8 = true;
                  if (this.p9.gameMode.useItem(var1, InteractionHand.MAIN_HAND).consumesAction()) {
                     ek.m(var1, InteractionHand.MAIN_HAND);
                     this.G = d.f.U;
                     this.pg = this.f;
                     var8 = false;
                  } else {
                     var8 = false;
                  }
               } finally {
                  if (var8) {
                     label57: {
                        Inventory var14 = var4;
                        if (!var2) {
                           if (var4.getSelectedSlot() != var3) {
                              break label57;
                           }

                           var14 = var4;
                        }

                        var14.setSelectedSlot(var5);
                     }
                  }
               }

               var13 = var4;
            }

            if (!var2) {
               if (var13.getSelectedSlot() != var3) {
                  return;
               }

               var13 = var4;
            }

            var13.setSelectedSlot(var5);
         }
      }, () -> {
         boolean var2 = com.larpclient.loader.features.q0.a.bP;
         d var10000 = this;
         if (!var2) {
            if (this.p9.player != var1) {
               return false;
            }

            var10000 = this;
         }

         if (!var2) {
            if (!var10000.c()) {
               return false;
            }

            var10000 = this;
         }

         return var10000.G == d.f.i;
      });
   }

   private void H() {
      d var14 = null;
      this.pw.clear();
      this.ps = Double.MAX_VALUE;
      double var2 = (Double)this.l.getValue();
      w0 var4 = (w0)rm.O(w0.class);
      String var5 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Iterator var6 = this.p9.level.players().iterator();
      boolean var1 = var10000;

      while (true) {
         if (var6.hasNext()) {
            AbstractClientPlayer var7 = (AbstractClientPlayer)var6.next();
            if (var1) {
               break;
            }

            AbstractClientPlayer var11 = var7;
            if (!var1) {
               if (var7 == this.p9.player) {
                  continue;
               }

               var11 = var7;
            }

            if (!var1) {
               if (var11.isSpectator()) {
                  continue;
               }

               var11 = var7;
            }

            String var8;
            var8 = var11.getGameProfile().name();
            label67:
            if ((Boolean)this.g.getValue()) {
               w0 var12 = var4;
               if (!var1) {
                  if (var4 == null) {
                     break label67;
                  }

                  var12 = var4;
               }

               if (var12.p(var8)) {
                  continue;
               }
            }

            label60: {
               double var9;
               label82: {
                  var9 = var7.distanceTo(this.p9.player);
                  double var13 = var9;
                  double var10001 = var2;
                  if (!var1) {
                     if (var9 > var2) {
                        continue;
                     }

                     var14 = this;
                     if (var1) {
                        break label82;
                     }

                     this.pw.add(new double[]{var7.getX(), var7.getZ()});
                     var13 = var9;
                     var10001 = this.ps;
                  }

                  if (!(var13 < var10001)) {
                     break label60;
                  }

                  var14 = this;
               }

               var14.ps = var9;
               var5 = var8;
            }

            if (!var1) {
               continue;
            }
         }

         if (var5 != null) {
            d var15 = this;
            if (!var1) {
               this.Y = var5;
               if (this.j) {
                  break;
               }

               this.j = true;
               gw.C(this.e(), a(19938, 30734), new Object[]{var5, (int)this.ps});
               var15 = this;
            }

            var15.p(((com.larpclient.loader.features.q0.d.b)null).J, "Player " + var5 + " is " + (int)Math.round(this.ps) + " blocks away, leaving");
         }
         break;
      }
   }

   private void y(long var1) {
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      float var4 = this.p9.player.getHealth();
      if (!var3) {
         d var10000;
         label43: {
            if (var4 < this.n5) {
               var10000 = this;
               if (var3) {
                  break label43;
               }

               if (this.p9.player.hurtTime > 0) {
                  for (AbstractClientPlayer var6 : this.p9.level.players()) {
                     if (var3) {
                        return;
                     }

                     label35: {
                        AbstractClientPlayer var7 = var6;
                        if (!var3) {
                           if (var6 == this.p9.player) {
                              break label35;
                           }

                           var7 = var6;
                        }

                        if (var7.distanceTo(this.p9.player) < 6.0F) {
                           this.pj = var1;
                           if (!var3) {
                              break;
                           }
                        }
                     }

                     if (var3) {
                        break;
                     }
                  }
               }
            }

            var10000 = this;
         }

         var10000.n5 = var4;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void i(long var1) {

      double var7 = 0;
      String var9 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var3) {
         qt.P(this.pk);
         if (this.p9.player.containerMenu instanceof ChestMenu) {
            this.p9.player.closeContainer();
         }

         var10000 = this;
      }

      label101:
      if (!var3) {
         if (var10000.pa != com.larpclient.si.n.I) {
            var10000 = this;
            if (var3) {
               break label101;
            }

            if (this.pa != com.larpclient.si.n.Y) {
               var10000 = this;
               if (var3) {
                  break label101;
               }

               if (this.pa != com.larpclient.si.n.J) {
                  this.T(com.larpclient.si.n.I, "player " + this.Y);
               }
            }
         }

         var10000 = this;
      }

      label91:
      if (!var3) {
         if (var10000.pY.R(var1)) {
            this.E.D(this.K);
            var10000 = this;
            if (var3) {
               break label91;
            }

            if (this.pY.i(var1)) {
               this.J(a(19924, -7418));
               return;
            }
         }

         var10000 = this;
      }

      label84: {
         if (!var3) {
            if (var10000.pw.isEmpty()) {
               var7 = 64.0;
               break label84;
            }

            var10000 = this;
         }

         var7 = var10000.ps;
      }

      double var4;
      long var10;
      boolean var10001;
      boolean var10002;
      boolean var10003;
      long var10005;
      boolean var10006;
      label78: {
         var4 = var7;
         var10001 = this.pY.y(var1);
         var10002 = this.pY.I();
         var10003 = this.nE;
         var10005 = this.pY.r(var1);
         var10006 = (Boolean)this.nS.getValue();
         var10 = this.pj;
         if (!var3) {
            if (this.pj < 0L) {
               var10 = -1L;
               break label78;
            }

            var10 = var1;
         }

         var10 -= this.pj;
      }

      label71: {
         label70: {
            label69: {
               com.larpclient.loader.features.q0.m.b var6 = com.larpclient.loader.features.q0.m.V(
                  true, var10001, var10002, var10003, var4, var10005, var10006, var10
               );
               if (!var3) {
                  switch (((com.larpclient.loader.features.q0.d)null).s.E[var6.ordinal()]) {
                     case 1:
                        this.Y(var1);
                        break;
                     case 2:
                        break label69;
                     case 3:
                        break label70;
                     case 4:
                        break label71;
                     case 5:
                     default:
                        return;
                  }
               }

               if (!var3) {
                  return;
               }
            }

            this.X("a player came within " + (int)Math.round(var4) + " blocks during the /rtp cooldown");
            if (!var3) {
               return;
            }
         }

         this.o(a(19826, 9130));
         if (!var3) {
            return;
         }
      }

      label54: {
         this.i();
         d var8 = this;
         if (!var3) {
            if (this.pY.I()) {
               var9 = a(19733, 19489);
               break label54;
            }

            var8 = this;
         }

         var9 = "in " + si.z(var8.pY.r(var1));
      }

      this.o("Player nearby, running (/rtp " + var9 + ")");
   }

   private void i$V() {
      this.l(24.0, 40);
   }

   private void l(double var1, int var3) {
      boolean var4;
      d var10000;
      var4 = com.larpclient.loader.features.q0.a.bP;
      var10000 = this;
      label70:
      if (!var4) {
         if (this.pw.isEmpty()) {
            var10000 = this;
            if (var4) {
               break label70;
            }

            if (this.o == null) {
               return;
            }
         }

         var10000 = this;
      }

      label63: {
         label73: {
            label74: {
               label60:
               if (!var4) {
                  if (var10000.o != null) {
                     var10000 = this;
                     if (var4) {
                        break label60;
                     }

                     if (this.f - this.pr <= var3) {
                        var10000 = this;
                        if (var4) {
                           break label63;
                        }

                        if (this.nX.V()) {
                           break label73;
                        }
                     }
                  }

                  var10000 = this;
                  if (var4) {
                     break label74;
                  }

                  this.pr = this.f;
                  var10000 = this;
               }

               if (var10000.pw.isEmpty()) {
                  return;
               }

               this.o = com.larpclient.loader.features.q0.m.P(this.p9.player.getX(), this.p9.player.getZ(), this.pw, var1);
               var10000 = this;
            }

            if (var4) {
               break label63;
            }

            BlockPos var5 = var10000.z$BlockPos();
            w.h var6 = ((w.h)null).around(var5.getX(), var5.getY(), var5.getZ(), var5.getX(), var5.getY(), var5.getZ(), (int)var1 + 8, 10, 10);
            com.larpclient.loader.features.q0.w.v var7 = com.larpclient.loader.features.q0.w.q(
               this.H(null),
               var5.getX(),
               var5.getY(),
               var5.getZ(),
               ((w.o)null).j(List.copyOf(this.pw), var1),
               var6,
               ((com.larpclient.loader.features.q0.w.j)null).walking(8000).withPartial(true)
            );
            if (var7.found() && !var7.steps().isEmpty()) {
               this.nX.M(var7.steps(), var7.complete());
            }
         }

         var10000 = this;
      }

      com.larpclient.loader.features.q0.s.i var8 = var10000.nX.X(this.t(), this::h, true);
      var10000 = this;
      if (!var4) {
         this.e$V();
         if (var8 != com.larpclient.loader.features.q0.s.i.i && var8 != com.larpclient.loader.features.q0.s.i.k) {
            return;
         }

         var10000 = this;
      }

      var10000.nX.X();
   }

   private boolean I(long var1) {


      boolean var22 = false;
      Boolean var23 = null;
      d var26 = null;
      d var28 = null;
      d var29 = null;
      d var30 = null;
      LocalPlayer var4 = this.p9.player;
      ArrayList var5 = new ArrayList();
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      boolean var6 = false;
      Object var7 = null;
      double var8 = Math.min(3.0, var4.entityInteractionRange());
      boolean var3 = (var10000 != 0);
      Iterator var10 = this.p9.level.getEntitiesOfClass(LivingEntity.class, var4.getBoundingBox().inflate(10.0), var0 -> {
         boolean var1x = com.larpclient.loader.features.q0.a.bP;
         LivingEntity var10000x = var0;
         if (!var1x) {
            if (!(var0 instanceof Enemy)) {
               return false;
            }

            var10000x = var0;
         }

         boolean var2 = var10000x.isAlive();
         return var1x ? var2 : var2;
      }).iterator();

      label217:
      while (true) {
         var10000 = (var10.hasNext() ? 1 : 0);

         label222: {
            while (true) {
               if (var10000 != 0) {
                  var10000 = (int)((LivingEntity)var10.next());
                  if (var3) {
                     break;
                  }

                  Object var11;
                  boolean var12;
                  var11 = var10000;
                  var12 = var11 instanceof Creeper;
                  var22 = var11 instanceof RangedAttackMob;
                  label207:
                  if (!var3) {
                     if (!var22) {
                        var22 = var11 instanceof CrossbowAttackMob;
                        if (var3) {
                           break label207;
                        }

                        if (!var22) {
                           var22 = false;
                           break label207;
                        }
                     }

                     var22 = true;
                  }

                  boolean var13 = var22;
                  double var14 = var11.distanceTo(var4);
                  var23 = (Boolean)this.k.getValue();
                  label187:
                  if (!var3) {
                     if (var23) {
                        var23 = var12;
                        if (var3) {
                           break label187;
                        }

                        if (com.larpclient.loader.features.q0.m.N(var12, var13, var4.getHealth())) {
                           label228: {
                              boolean var24 = var12;
                              if (!var3) {
                                 if (!com.larpclient.loader.features.q0.m.i(var12, var13, q7.f((Entity)var11), var8, var4.getHealth())) {
                                    continue label217;
                                 }

                                 var10000 = (int)var4;
                                 if (var3) {
                                    break label228;
                                 }

                                 var24 = var4.hasLineOfSight((Entity)var11);
                              }

                              if (!var24) {
                                 continue label217;
                              }

                              var10000 = (int)var7;
                           }

                           if (!var3) {
                              if (var10000 != null) {
                                 double var33;
                                 var10000 = (var33 = var14 - var7.distanceTo(var4)) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
                                 if (var3) {
                                    continue;
                                 }

                                 if (var10000 >= 0) {
                                    continue label217;
                                 }
                              }

                              var10000 = (int)var11;
                           }

                           var7 = var10000;
                           if (!var3) {
                              continue label217;
                           }
                        }
                     }

                     var23 = com.larpclient.loader.features.q0.m.f(var14, var12, var4.hasLineOfSight((Entity)var11), var4.getHealth(), this.D);
                  }

                  if (!var3) {
                     if (!var23) {
                        continue label217;
                     }

                     var5.add(var11);
                     var23 = var6 | var12;
                  }

                  var6 = var23;
                  if (!var3) {
                     continue label217;
                  }
               }

               if (var5.isEmpty()) {
                  var10000 = (int)var7;
                  if (var3) {
                     break;
                  }

                  if (var7 != null) {
                     this.D((LivingEntity)var7, var8);
                     return true;
                  }
               }

               var26 = this;
               if (var3) {
                  break label222;
               }

               var10000 = (int)this.u;
               break;
            }

            if (var10000 == null) {
               break;
            }

            gw.C(this.e(), a(19869, 447), new Object[0]);
            var26 = this;
         }

         var26.u = null;
         break;
      }

      label230: {
         label240: {
            boolean var27 = var5.isEmpty();
            if (!var3) {
               if (var27) {
                  var27 = this.D;
                  if (!var3) {
                     if (this.D) {
                        this.D = false;
                        this.nX.X();
                        this.o = null;
                        gw.C(this.e(), a(19920, 28735), new Object[0]);
                     }

                     var27 = false;
                  }

                  return var27;
               }

               var28 = this;
               if (var3) {
                  break label240;
               }

               var27 = this.D;
            }

            if (!var27) {
               this.D = true;
               var29 = this;
               label144:
               if (!var3) {
                  if (this.Q != null) {
                     var29 = this;
                     if (var3) {
                        break label144;
                     }

                     if (++this.ph >= 3) {
                        gw.C(this.e(), a(19911, -20272), new Object[]{this.Q.toShortString()});
                        this.d(a(19775, -18679));
                     }
                  }

                  this.nX.X();
                  this.o = null;
                  var29 = var5.stream().min(Comparator.comparingDouble(var1x -> var1x.distanceTo(var4))).orElseThrow();
               }

               LivingEntity var16 = (LivingEntity)var29;
               gw.C(
                  this.e(),
                  a(19762, 28983),
                  new Object[]{
                     var16.getType().getDescription().getString(), String.format(Locale.ROOT, a(19921, -20706), var16.distanceTo(var4)), (int)var4.getHealth()
                  }
               );
            }

            qt.P(this.pk);
            var30 = this;
            if (var3) {
               break label230;
            }

            rj.A(this.pk);
            var28 = this;
         }

         var28.pT.W();
         if (var4.containerMenu instanceof ChestMenu) {
            var4.closeContainer();
         }

         var30 = this;
      }

      label132:
      if (!var3) {
         if (!var30.px) {
            var30 = this;
            if (var3) {
               break label132;
            }

            if (this.pY.y(var1)) {
               var30 = this;
               if (var3) {
                  break label132;
               }

               int var17 = this.L;
               this.Y(var1);
               if (this.L > var17) {
                  gw.C(this.e(), a(19759, 30317), new Object[]{var6 ? a(19741, 30599) : a(19789, -30375)});
               }
            }
         }

         var30 = this;
      }

      var30.pw.clear();
      var10 = var5.iterator();

      while (true) {
         if (var10.hasNext()) {
            LivingEntity var19 = (LivingEntity)var10.next();
            this.pw.add(new double[]{var19.getX(), var19.getZ()});
            if (var3) {
               break;
            }

            if (!var3) {
               continue;
            }
         }

         this.l(var6 ? 18.0 : 12.0, 20);
         break;
      }

      d var31 = this;
      if (!var3) {
         if (!this.nX.V()) {
            this.h$V();
         }

         var31 = this;
      }

      var31.o(var6 ? a(19799, 25803) : a(19716, 31030));
      return true;
   }

   private void D(LivingEntity var1, double var2) {
      boolean var4 = com.larpclient.loader.features.q0.a.bP;
      LocalPlayer var5 = this.p9.player;
      if (!var4) {
         if (this.u != var1) {
            this.u = var1;
            gw.C(
               this.e(),
               a(19801, 12712),
               new Object[]{
                  var1.getType().getDescription().getString(), String.format(Locale.ROOT, a(19757, 9842), var1.distanceTo(var5)), (int)var5.getHealth()
               }
            );
         }

         qt.P(this.pk);
         rj.A(this.pk);
         this.pT.W();
         this.nX.X();
      }

      int var10000;
      int var6 = this.a$I();
      var10000 = var6;
      label28:
      if (!var4) {
         if (var6 >= 0) {
            var10000 = var5.getInventory().getSelectedSlot();
            if (var4) {
               break label28;
            }

            if (var10000 != var6) {
               var5.getInventory().setSelectedSlot(var6);
            }
         }

         var10000 = (q7.i(this.pk) ? 1 : 0);
      }

      if (var10000 != 0) {
         Vec3 var7 = var1.getBoundingBox().getCenter().add(0.0, var1.getBbHeight() * 0.2, 0.0);
         float[] var8 = h_.J(var5.getEyePosition(), var7);
         float[] var9 = this.pp.C(var5.getYRot(), var5.getXRot(), var8[0], var8[1], false);
         h_.S(this.pk, com.larpclient.h_.d.P, var9[0], var9[1], 1.0);
      }

      LivingEntity var10 = var1;
      q7.J(this.pk, var10, var2, true, () -> {
         boolean var3 = com.larpclient.loader.features.q0.a.bP;
         boolean var10000x = this.x;
         if (!var3) {
            if (!this.x) {
               return false;
            }

            var10000x = var10.isAlive();
         }

         return var10000x && this.p9.player == var5;
      });
      this.o("Fighting a " + var1.getType().getDescription().getString());
   }

   private int a$I() {
      int var2 = -1;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      double var3 = -1.0;
      int var5 = 0;

      int var10000;
      while (true) {
         if (var5 < 9) {
            ItemStack var6 = this.p9.player.getInventory().getItem(var5);
            var10000 = (var6.is(ItemTags.SWORDS) ? 1 : 0);
            if (var1) {
               break;
            }

            label44: {
               label54: {
                  int var7 = var10000;
                  byte var8 = (byte)(var6.is(ItemTags.AXES) ? 1 : 0);
                  var10000 = var7;
                  label42:
                  if (!var1) {
                     if (var7 == 0) {
                        var10000 = var8;
                        if (var1) {
                           break label42;
                        }

                        if (var8 == 0) {
                           break label54;
                        }
                     }

                     var10000 = var7;
                  }

                  if (!var1) {
                     var10000 = var10000 != 0 ? 10000 : 0;
                  }

                  double var9 = var10000 + var6.getMaxDamage();
                  if (var1) {
                     break label44;
                  }

                  if (var9 > var3) {
                     var3 = var9;
                     var2 = var5;
                  }
               }

               var5++;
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

   private void h$V() {
      y var11 = null;
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      double[] var2 = com.larpclient.loader.features.q0.m.P(this.p9.player.getX(), this.p9.player.getZ(), this.pw, 3.0);
      boolean var1 = (var10000 != 0);
      if (var2 != null) {
         y var3 = this.H(null);
         BlockPos var4 = this.z$BlockPos();
         int var5 = (int)Math.floor(var2[0]);
         int var6 = (int)Math.floor(var2[1]);
         byte var7 = 0;
         int var8 = 1;

         while (true) {
            if (var8 >= -3) {
               var10000 = var7;
               if (var1 || var1) {
                  break;
               }

               if (var7 == 0) {
                  label67: {
                     label78: {
                        int var9;
                        int var10001;
                        label79: {
                           var9 = var4.getY() + var8;
                           var11 = var3;
                           var10001 = var5;
                           int var10002 = var9;
                           int var10003 = var6;
                           if (!var1) {
                              if (!var3.open(var5, var9, var6)) {
                                 break label78;
                              }

                              var11 = var3;
                              var10001 = var5;
                              if (var1) {
                                 break label79;
                              }

                              var10002 = var9 + 1;
                              var10003 = var6;
                           }

                           if (!var11.open(var10001, var10002, var10003)) {
                              break label78;
                           }

                           var11 = var3;
                           var10001 = var5;
                        }

                        if (!var1) {
                           if (!var11.floor(var10001, var9 - 1, var6)) {
                              break label78;
                           }

                           var11 = var3;
                           var10001 = var5;
                        }

                        double var14;
                        var10000 = (byte)((var14 = var11.penalty(var10001, var9, var6) - 8.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1));
                        if (var1) {
                           break label67;
                        }

                        if (var10000 < 0) {
                           var10000 = 1;
                           break label67;
                        }
                     }

                     var10000 = 0;
                  }

                  var7 = var10000;
                  var8--;
                  if (!var1) {
                     continue;
                  }
               }
            }

            var10000 = var7;
            break;
         }

         if (var10000 != 0) {
            this.y = new Vec3(var2[0] - this.p9.player.getX(), 0.0, var2[1] - this.p9.player.getZ());
            int var13 = this.p9.player.getFoodData().getFoodLevel();
            if (!var1) {
               var13 = var13 > 6 ? 1 : 0;
            }

            this.s = (var13 != 0);
         }
      }
   }

   private void X(String var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      gw.C(this.e(), a(19928, 15604), new Object[]{var1});
      String var3 = "Larp Anchor Hunter: " + var1 + ". " + this.pS + " anchors collected.";
      ClientPacketListener var4 = this.p9.getConnection();
      boolean var2 = var10000;
      d var5 = this;
      if (!var2) {
         this.J("logged out, " + var1);
         if (var4 == null) {
            return;
         }

         var5 = this;
      }

      if (!var5.p9.isLocalServer()) {
         var4.getConnection().disconnect(Component.literal(var3));
      }
   }

   private static boolean k(ItemStack var0) {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      ItemStack var10000 = var0;
      if (!var1) {
         if (var0.get(DataComponents.FOOD) == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.is(Items.GOLDEN_APPLE)) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.is(Items.ENCHANTED_GOLDEN_APPLE)) {
            return false;
         }

         var10000 = var0;
      }

      label83: {
         Item var10001 = Items.ROTTEN_FLESH;
         if (!var1) {
            if (var10000.is(Items.ROTTEN_FLESH)) {
               return false;
            }

            var10000 = var0;
            if (var1) {
               break label83;
            }

            var10001 = Items.SPIDER_EYE;
         }

         if (var10000.is(var10001)) {
            return false;
         }

         var10000 = var0;
      }

      label85: {
         Item var3 = Items.POISONOUS_POTATO;
         if (!var1) {
            if (var10000.is(Items.POISONOUS_POTATO)) {
               return false;
            }

            var10000 = var0;
            if (var1) {
               break label85;
            }

            var3 = Items.PUFFERFISH;
         }

         if (var10000.is(var3)) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.is(Items.CHORUS_FRUIT)) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.is(Items.SUSPICIOUS_STEW);
      return var1 ? var2 : !var2;
   }

   private int T(Item var1) {
      Inventory var3 = this.p9.player.getInventory();
      int var4 = 0;
      int var5 = 0;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;

      int var10000;
      while (true) {
         if (var5 < 36) {
            ItemStack var6 = var3.getItem(var5);
            if (!var2) {
               var10000 = (var6.is(var1) ? 1 : 0);
               if (var2) {
                  break;
               }

               if (var10000 != 0) {
                  var4 += var6.getCount();
               }

               var5++;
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

   private boolean M() {
      return this.S(new ItemStack(Items.RESPAWN_ANCHOR));
   }

   private boolean S(ItemStack var1) {
      Inventory var3 = this.p9.player.getInventory();
      int var4 = 0;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;

      while (true) {
         if (var4 < 36) {
            ItemStack var5 = var3.getItem(var4);
            int var10000 = (var5.isEmpty() ? 1 : 0);
            if (var2) {
               return (var10000 != 0);
            }

            if (var2) {
               return (var10000 != 0);
            }

            if (var10000 != 0) {
               break;
            }

            label48: {
               ItemStack var6 = var5;
               if (!var2) {
                  if (!ItemStack.isSameItemSameComponents(var5, var1)) {
                     break label48;
                  }

                  var6 = var5;
               }

               var10000 = var6.getCount();
               if (var2) {
                  return (var10000 != 0);
               }

               if (var10000 < var5.getMaxStackSize()) {
                  break;
               }
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         return false;
      }

      return true;
   }

   private int l$I() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (!this.y()) {
            return 0;
         }

         var10000 = this;
      }

      return var10000.A(Items.ENDER_PEARL);
   }

   private int A(Item var1) {
      int var3 = 0;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var4 = 0;

      int var10000;
      while (true) {
         if (var4 < 9) {
            ItemStack var5 = this.p9.player.getInventory().getItem(var4);
            if (!var2) {
               var10000 = (var5.is(var1) ? 1 : 0);
               if (var2) {
                  break;
               }

               if (var10000 != 0) {
                  var3 += var5.getCount();
               }

               var4++;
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

   private boolean b$Z() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = com.larpclient.loader.features.q0.u.J(var0 -> var0.is(Items.ENDER_CHEST));
      if (!var1) {
         if (var10000 < 0) {
            return false;
         }

         var10000 = this.w$I();
      }

      return (boolean)(var1 ? (var10000 != 0) : var10000 >= 0);
   }

   private int w$I() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (this.y() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            BlockState var2 = Blocks.ENDER_CHEST.defaultBlockState();
            int var3 = 0;

            while (true) {
               if (var3 < 9) {
                  ItemStack var4 = this.p9.player.getInventory().getItem(var3);
                  if (!var1) {
                     var10000 = (si.m(var4) ? 1 : 0);
                     if (var1) {
                        break;
                     }

                     label40:
                     if (var10000 != 0) {
                        ItemStack var6 = var4;
                        if (!var1) {
                           if (!var4.isCorrectToolForDrops(var2)) {
                              break label40;
                           }

                           var6 = var4;
                        }

                        var10000 = (com.larpclient.loader.features.q0.u.L(var6) ? 1 : 0);
                        if (var1) {
                           return var10000;
                        }

                        if (var10000 > 5) {
                           return var3;
                        }
                     }

                     var3++;
                  }

                  if (!var1) {
                     continue;
                  }
               }

               var10000 = (byte)-1;
               break;
            }

            return var10000;
         }

         var10000 = -1;
      }

      return var10000;
   }

   private int B(BlockState var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (this.y() ? 1 : 0);
      if (!var2) {
         if (var10000 == 0) {
            return -1;
         }

         var10000 = -1;
      }

      int var3 = var10000;
      float var4 = -1.0F;
      int var5 = 0;

      while (true) {
         if (var5 < 9) {
            ItemStack var6 = this.p9.player.getInventory().getItem(var5);
            label43:
            if (!var2) {
               var10000 = (var6.isCorrectToolForDrops(var1) ? 1 : 0);
               if (var2) {
                  break;
               }

               label50:
               if (var10000 != 0) {
                  ItemStack var9 = var6;
                  if (!var2) {
                     if (com.larpclient.loader.features.q0.u.L$I(var6) <= 20) {
                        break label50;
                     }

                     var9 = var6;
                  }

                  float var10 = var9.getDestroySpeed(var1);
                  byte var10001 = (byte)(var6.has(DataComponents.CUSTOM_NAME) ? 1 : 0);
                  if (!var2) {
                     var10001 = (byte)(var10001 != 0 ? 0 : 1000);
                  }

                  float var7 = var10 + var10001;
                  if (var2) {
                     break label43;
                  }

                  if (var7 > var4) {
                     var4 = var7;
                     var3 = var5;
                  }
               }

               var5++;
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

   private int h(BlockState var1) {
      ItemStack var10000 = null;
      Inventory var3 = this.p9.player.getInventory();
      int var4 = var3.getSelectedSlot();
      float var5 = -1.0F;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      int var6 = 0;

      int var9;
      while (true) {
         if (var6 < 9) {
            label61: {
               label69: {
                  ItemStack var7;
                  var7 = var3.getItem(var6);
                  var10000 = var7;
                  label59:
                  if (!var2) {
                     var9 = (var7.isDamageableItem() ? 1 : 0);
                     if (var2) {
                        break;
                     }

                     if (var9 != 0) {
                        var10000 = var7;
                        if (var2) {
                           break label59;
                        }

                        if (com.larpclient.loader.features.q0.u.L$I(var7) <= 5) {
                           break label69;
                        }
                     }

                     var10000 = var7;
                  }

                  float var10 = var10000.getDestroySpeed(var1);
                  byte var10001 = (byte)(var7.isCorrectToolForDrops(var1) ? 1 : 0);
                  if (!var2) {
                     var10001 = (byte)(var10001 != 0 ? 100 : 0);
                  }

                  float var11 = var10 + var10001;
                  var10001 = (byte)(var7.has(DataComponents.CUSTOM_NAME) ? 1 : 0);
                  if (!var2) {
                     var10001 = (byte)(var10001 != 0 ? 0 : 1000);
                  }

                  float var13 = var10001;
                  if (!var2) {
                     var11 += var13;
                     var13 = var6 == var3.getSelectedSlot() ? 0.5F : 0.0F;
                  }

                  float var8 = var11 + var13;
                  if (var2) {
                     break label61;
                  }

                  if (var8 > var5) {
                     var5 = var8;
                     var4 = var6;
                  }
               }

               var6++;
            }

            if (!var2) {
               continue;
            }
         }

         var9 = var4;
         break;
      }

      return var9;
   }

   private boolean f() {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var2 = this.B(Blocks.RESPAWN_ANCHOR.defaultBlockState());
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 < 0) {
            return false;
         }

         var10000 = (this.p9.player.getInventory().getItem(var2).has(DataComponents.CUSTOM_NAME) ? 1 : 0);
      }

      if (!var1) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = (Boolean.FALSE.equals(this.F) ? 1 : 0);
      }

      return (boolean)(var1 ? (var10000 != 0) : var10000 == 0);
   }

   private void u() {
      net.minecraft.core.BlockPos var10 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.F != null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.p2.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.f()) {
            return;
         }

         var10000 = this;
      }

      BlockHitResult var2 = qt.I(var10000.Q, this.t());
      BlockHitResult var7 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var7 = var2;
      }

      Axis var3 = var7.getDirection().getAxis();
      int var4 = -1;

      while (var4 <= 1) {
         int var5 = -1;

         while (true) {
            if (var5 <= 1) {
               if (var1) {
                  break;
               }

               label74: {
                  label102: {
                     label72: {
                        int var8 = var4;
                        if (!var1) {
                           if (var4 != 0) {
                              break label72;
                           }

                           var8 = var5;
                        }

                        if (var8 == 0) {
                           break label102;
                        }
                     }

                     label64: {
                        Axis var9 = var3;
                        if (!var1) {
                           if (var3 == Axis.X) {
                              var10 = this.Q.offset(0, var4, var5);
                              break label64;
                           }

                           var9 = var3;
                        }

                        var10 = var9 == Axis.Y ? this.Q.offset(var4, 0, var5) : this.Q.offset(var4, var5, 0);
                     }

                     BlockPos var6 = var10;
                     if (var1) {
                        break label74;
                     }

                     if (qt.D(var6)) {
                        this.p2.add(var6.immutable());
                     }
                  }

                  var5++;
               }

               if (!var1) {
                  continue;
               }
            }

            var4++;
            break;
         }

         if (var1) {
            break;
         }
      }
   }

   private void L$V() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var1) {
         if (this.p2.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.f - this.pF < 10) {
            return;
         }

         var10000 = this;
      }

      long var2 = var10000.p2.stream().filter(var1x -> this.p9.level.getBlockState(var1x).isAir()).count();
      long var4;
      int var10001 = (var4 = var2 * 4L - this.p2.size() * 3L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      if (!var1) {
         var10001 = var10001 >= 0 ? 1 : 0;
      }

      this.F = Boolean.valueOf((var10001 != 0));
      gw.C(this.e(), a(19857, 21576), new Object[]{var2, this.p2.size(), this.F ? a(19745, -18204) : a(19944, 10044)});
      this.k(this.F ? a(19814, 13373) : a(19919, 11287));
      this.p2.clear();
   }

   private boolean i(BlockPos var1) {
      int var6 = 0;
      int var3 = -1;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;

      label61:
      while (true) {
         int var10000 = var3;

         label57:
         while (true) {
            if (var10000 <= 1) {
               var6 = -1;
               if (var2) {
                  break;
               }

               int var4 = -1;

               while (var4 <= 1) {
                  var10000 = -1;
                  if (var2) {
                     continue label57;
                  }

                  int var5 = -1;

                  label49: {
                     while (var5 <= 1) {
                        if (var2) {
                           break label49;
                        }

                        boolean var7 = this.p9.level.getFluidState(var1.offset(var3, var4, var5)).isEmpty();
                        if (var2) {
                           return var7;
                        }

                        if (!var7) {
                           return true;
                        }

                        var5++;
                        if (var2) {
                           break;
                        }
                     }

                     var4++;
                  }

                  if (var2) {
                     break;
                  }
               }

               var3++;
               if (!var2) {
                  continue label61;
               }
            }

            var6 = 0;
            break;
         }

         return (var6 != 0);
      }
   }

   private double t() {
      return Math.min(4.5, this.p9.player.blockInteractionRange());
   }

   public void aimAt(Vec3 var1, float var2) {
      net.minecraft.core.BlockPos var9 = null;
      boolean var11 = false;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var3) {
         if (!q7.i(this.pk)) {
            return;
         }

         var10000 = this;
      }

      float[] var4;
      label49: {
         var4 = h_.J(var10000.p9.player.getEyePosition(), var1);
         var10000 = this;
         if (!var3) {
            if (this.nX.z() != null) {
               var9 = this.nX.z();
               break label49;
            }

            var10000 = this;
         }

         if (!var3) {
            if (var10000.pa != com.larpclient.si.n.F) {
               var9 = null;
               break label49;
            }

            var10000 = this;
         }

         var9 = var10000.Q;
      }

      label34: {
         label33: {
            BlockPos var5 = var9;
            BlockPos var10 = var5;
            if (!var3) {
               if (var5 == null) {
                  break label33;
               }

               var10 = var5;
            }

            if (qt.I(var10, this.t()) != null) {
               var11 = true;
               break label34;
            }
         }

         var11 = false;
      }

      boolean var6 = var11;
      float[] var7 = this.pp.C(this.p9.player.getYRot(), this.p9.player.getXRot(), var4[0], var4[1], var6);
      h_.S(this.pk, com.larpclient.h_.d.P, var7[0], var7[1], 1.0);
   }

   public void aimPlacement(float var1, float var2) {
      float[] var3 = this.pp.C(this.p9.player.getYRot(), this.p9.player.getXRot(), var1, var2, false);
      h_.S(this.pk, com.larpclient.h_.d.P, var3[0], var3[1], 1.0);
   }

   private void X(Vec3 var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var2) {
         if (!q7.i(this.pk)) {
            return;
         }

         var10000 = this;
      }

      float[] var3 = h_.J(var10000.p9.player.getEyePosition(), var1);
      float[] var4 = this.pp.C(this.p9.player.getYRot(), this.p9.player.getXRot(), var3[0], var3[1], false);
      h_.S(this.pk, com.larpclient.h_.d.P, var4[0], var4[1], 1.0);
   }

   public Input steeringKeys() {
      int var8 = 0;
      d var2 = this;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = var2;
      if (!var1) {
         if (!var2.c()) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.x) {
            return null;
         }

         var10000 = this;
      }

      label113: {
         Minecraft var5 = var10000.p9;
         if (!var1) {
            if (var10000.p9.player == null) {
               return null;
            }

            var10000 = this;
            if (var1) {
               break label113;
            }

            var5 = this.p9;
         }

         if (var5.player != var2.B) {
            return null;
         }

         var10000 = this;
      }

      int var7 = var10000.p9.player.tickCount;
      if (!var1) {
         if (var10000.p9.player.tickCount != var2.pO) {
            return null;
         }

         var7 = (qe.q() ? 1 : 0);
      }

      if (!var1) {
         if (var7 != 0) {
            return null;
         }

         var7 = (com.larpclient.p7.U() ? 1 : 0);
      }

      if (!var1) {
         if (var7 != 0) {
            return null;
         }

         var7 = (com.larpclient.loader.features.q0.y.D() instanceof AbstractContainerScreen ? 1 : 0);
      }

      if (!var1) {
         if (var7 != 0) {
            return null;
         }

         var7 = (h_.D() ? 1 : 0);
      }

      label92:
      if (!var1) {
         if (var7 != 0) {
            var7 = (h_.P(com.larpclient.h_.d.P) ? 1 : 0);
            if (var1) {
               break label92;
            }

            if (var7 == 0) {
               return null;
            }
         }

         double var9;
         var7 = (var9 = var2.y.lengthSqr() - 1.0E-6) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      }

      if (!var1) {
         var7 = var7 > 0 ? 1 : 0;
      }

      int var3 = var7;
      var8 = var3;
      label64:
      if (!var1) {
         if (var3 == 0) {
            var8 = (((var2.pG ? 1 : 0) != 0) ? 1 : 0);
            if (var1) {
               break label64;
            }

            if (!var2.pG) {
               var8 = (((var2.pW ? 1 : 0) != 0) ? 1 : 0);
               if (var1) {
                  break label64;
               }

               if (!var2.pW) {
                  return null;
               }
            }
         }

         var8 = var3;
      }

      Input var4 = var8 != 0 ? var2.pp.w(this.p9.player.getYRot(), var2.y) : new Input(false, false, false, false, false, false, false);
      return new Input(var4.forward(), var4.backward(), var4.left(), var4.right(), var2.pG, var2.pW, var2.s);
   }

   private void k(String var1) {
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      d var10000 = this;
      if (!var2) {
         if (this.p9 == null) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (var10000.p9.player == null) {
            return;
         }

         var10000 = this;
      }

      var10000.p9.player.sendSystemMessage(Component.literal("Larp Anchor Hunter: " + var1));
   }

   private void p(com.larpclient.loader.features.q0.d.b var1, String var2) {
      String var8 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      gw.a(this.e(), a(19720, -25832), new Object[]{var1, var2});
      boolean var3 = (var10000 != 0);
      if (var1 != ((com.larpclient.loader.features.q0.d.b)null).E) {
         label62: {
            long var4 = System.currentTimeMillis();
            if (!var3) {
               if (var1 != ((com.larpclient.loader.features.q0.d.b)null).A) {
                  var8 = var2;
                  if (var3) {
                     break label62;
                  }

                  if (var2.equals(this.O) && var4 - this.pN < 30000L) {
                     return;
                  }
               }

               this.O = var2;
               this.pN = var4;
            }

            var8 = (String)this.pv.getValue();
         }

         String var6 = var8;
         String var9 = var6;
         if (!var3) {
            if (var6.equals(a(19852, 4898)) && var1 != ((com.larpclient.loader.features.q0.d.b)null).A) {
               return;
            }

            var9 = var6;
         }

         label70: {
            String var10001 = a(19842, -22939);
            if (!var3) {
               if (var9.equals(var10001)) {
                  break label70;
               }

               var9 = var6;
               var10001 = a(19914, -5135);
            }

            var10000 = (var9.equals(var10001) ? 1 : 0);
            if (!var3) {
               if (var10000 != 0) {
                  break label70;
               }

               var10000 = var1.ordinal();
            }
            com.larpclient.t.c var7 = switch (var10000) {
               case 1 -> com.larpclient.t.c.O;
               case 2, 3 -> com.larpclient.t.c.m;
               default -> com.larpclient.t.c.L;
            };
            com.larpclient.t.i().p(a(19858, -13712), var2, var7, 5000L);
            if (var1 == ((com.larpclient.loader.features.q0.d.b)null).A) {
               this.k(var2.substring(0, 1).toLowerCase(Locale.ROOT) + var2.substring(1));
            }

            return;
         }

         this.k(var2.substring(0, 1).toLowerCase(Locale.ROOT) + var2.substring(1));
      }
   }

   private static String i(String var0) {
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

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void draw() {
      d var19 = null;
      d var20 = null;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      int var10000 = (this.y() ? 1 : 0);
      if (var1) {
         int var2;
         label123: {
            try {
               label130: {
                  label131: {
                     var2 = var10000;
                     long var22;
                     var10000 = (var22 = System.currentTimeMillis() - this.pB) == 0L ? 0 : (var22 < 0L ? -1 : 1);
                     if (!var1) {
                        if (var10000 < 0) {
                           for (BlockPos var4 : this.T) {
                              Gizmos.cuboid(new AABB(var4).inflate(0.02), GizmoStyle.strokeAndFill(-14249, 2.0F, 587188311)).setAlwaysOnTop();
                              if (var1) {
                                 return;
                              }

                              if (var1) {
                                 break;
                              }
                           }
                        }

                        var19 = this;
                        if (var1) {
                           break label131;
                        }

                        var10000 = (this.x ? 1 : 0);
                     }

                     if (var10000 == 0) {
                        return;
                     }

                     var20 = this;
                     if (var1) {
                        break label130;
                     }

                     var19 = this.p1.getValue();
                  }

                  if (!(Boolean)var19) {
                     return;
                  }

                  var20 = this;
               }

               if (var1) {
                  break label123;
               }

               if (var20.p9.level != this.pl) {
                  return;
               }
            } catch (RuntimeException var15) {
               gw.f(this.e(), a(19955, 23719), var15);
               return;
            }

            try {
               var20 = this;
            } catch (RuntimeException var13) {
               gw.f(this.e(), a(19955, 23719), var13);
               return;
            }
         }

         try {
            if (!var1) {
               if (var20.Q != null) {
                  Gizmos.cuboid(new AABB(this.Q).inflate(0.03), GizmoStyle.strokeAndFill(-14249, 2.5F, 872400983)).setAlwaysOnTop();
               }

               var20 = this;
            }

            List var16 = var20.nX.q();
            double var17 = 0.05;
            Vec3 var6 = this.p9.player.position().add(0.0, var17, 0.0);
            Iterator var7 = var16.iterator();

            while (true) {
               if (var7.hasNext()) {
                  com.larpclient.loader.features.q0.w.s var8 = (com.larpclient.loader.features.q0.w.s)var7.next();
                  Vec3 var9 = new Vec3(var8.x() + 0.5, var8.y() + var17, var8.z() + 0.5);
                  Gizmos.line(var6, var9, gb.n(var2, 0.85), 2.0F).setAlwaysOnTop();
                  var6 = var9;
                  if (var1) {
                     break;
                  }

                  for (com.larpclient.loader.features.q0.w.x var11 : var8.digs()) {
                     Gizmos.cuboid(
                        new AABB(var11.x(), var11.y(), var11.z(), var11.x() + 1, var11.y() + 1, var11.z() + 1).inflate(0.01),
                        GizmoStyle.strokeAndFill(gb.n(-38037, 0.9), 1.5F, gb.n(-38037, 0.12))
                     );
                     if (var1) {
                        return;
                     }

                     if (var1) {
                        break;
                     }
                  }

                  if (!var1) {
                     continue;
                  }
               }

               d var21 = this;
               if (!var1) {
                  if (this.G != d.f.i) {
                     break;
                  }

                  var21 = this;
               }

               if (var21.pz != null) {
                  Gizmos.cuboid(
                        new AABB(this.pz.x - 0.5, this.pz.y, this.pz.z - 0.5, this.pz.x + 0.5, this.pz.y + 0.1, this.pz.z + 0.5),
                        GizmoStyle.strokeAndFill(-8530948, 2.0F, 863884284)
                     )
                     .setAlwaysOnTop();
               }
               break;
            }
         } catch (RuntimeException var12) {
            gw.f(this.e(), a(19955, 23719), var12);
         }
      } else if (var10000 != 0) {
         label86:
         try {
            var10000 = mk.J(0.25);
            break label86;
         } catch (RuntimeException var14) {
            gw.f(this.e(), a(19955, 23719), var14);
         }
      }
   }

   public g hudCard() {
      java.lang.String var12 = null;
      String var13 = null;
      String var16 = null;
      boolean var1;
      d var10;
      label113: {
         var1 = com.larpclient.loader.features.q0.a.bP;
         Object var10000 = this;
         if (!var1) {
            if (!this.y()) {
               return null;
            }

            var10 = this;
            if (var1) {
               break label113;
            }

            var10000 = this.pf.getValue();
         }

         if (!(Boolean)var10000) {
            return null;
         }

         var10 = this;
      }

      if (!var1) {
         if (!var10.c()) {
            return null;
         }

         var10 = this;
      }

      if (!var1) {
         if (!var10.x) {
            return null;
         }

         var10 = this;
      }

      if (var10.p9.level == this.pl) {
         long var2;
         int var6;
         label116: {
            var2 = System.currentTimeMillis();
            double var4 = Math.max(1.0E-6, (var2 - this.t) / 3600000.0);
            var6 = ((Double)this.R.getValue()).intValue();
            var10 = this;
            if (!var1) {
               if (this.j) {
                  var13 = "Player " + this.Y + " nearby";
                  break label116;
               }

               var10 = this;
            }

            String var17;
            label81: {
               var12 = si.z(var10.pS, a(19855, 18235));
               long var10001 = var2;
               if (!var1) {
                  if (var2 - this.t <= 60000L) {
                     var17 = "";
                     break label81;
                  }

                  var10001 = Math.round(this.pS / var4);
               }

               var17 = ", " + var10001 + "/h";
            }

            var13 = var12 + var17;
         }

         String var7;
         label117: {
            var7 = var13;
            var10 = this;
            if (!var1) {
               if (this.px) {
                  var16 = a(19736, 24665);
                  break label117;
               }

               var10 = this;
            }

            m var15 = var10.pY;
            if (!var1) {
               if (var10.pY.I()) {
                  var16 = a(19730, 6684);
                  break label117;
               }

               var15 = this.pY;
            }

            if (!var1) {
               if (var15.y(var2)) {
                  var16 = a(19850, 15812);
                  break label117;
               }

               var15 = this.pY;
            }

            var16 = "/rtp in " + si.z(var15.r(var2));
         }

         String var8 = var16;
         String var9 = this.P();
         return new g(
            var7,
            var6 > 0 ? this.pS + " of " + var6 : "",
            var9 != null && !var9.isBlank() ? var9 : a(19952, -15079),
            var8,
            var6 > 0 ? Math.clamp((double)this.pS / var6, 0.0, 1.0) : -1.0,
            this.j
         );
      } else {
         return null;
      }
   }

   public com.larpclient.si.n state() {
      return this.pa;
   }

   public boolean running() {
      return this.x;
   }

   public int anchorsMined() {
      return this.pS;
   }

   public BlockPos target() {
      return this.Q;
   }

   public int dug() {
      return this.nX.v();
   }

   public double sprintShare() {
      return this.nX.p();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum f {
      s(),
      i(),
      U();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum b { A, E, J, q }

   public static class l { public l(Object... args) {} }
}
