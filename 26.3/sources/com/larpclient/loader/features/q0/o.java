package com.larpclient.loader.features.q0;

import com.larpclient.gw;
import com.larpclient.h6;
import com.larpclient.h_;
import com.larpclient.p7;
import com.larpclient.pk;
import com.larpclient.q7;
import com.larpclient.qb;
import com.larpclient.qe;
import com.larpclient.qt;
import com.larpclient.s3;
import com.larpclient.t;
import com.larpclient.loader.u1;
import com.larpclient.loader.features.q0.o.f;
import com.larpclient.loader.u1.h;
import com.larpclient.module.i;
import com.larpclient.module.z;
import com.larpclient.qb.g;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SplittableRandom;
import java.util.TreeMap;
import java.util.stream.Collectors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class o implements u1 {
   private com.larpclient.module.q s;
   private i p;
   private z t;
   private com.larpclient.module.q m;
   private z w;
   private com.larpclient.module.q U;
   private com.larpclient.module.q F;
   private com.larpclient.module.q r;
   private com.larpclient.module.q S;
   private z q;
   private com.larpclient.module.q o;
   private com.larpclient.module.q g;
   private com.larpclient.module.q Q;
   private com.larpclient.module.q G;
   private com.larpclient.module.q i;
   private com.larpclient.module.q V;
   private z W;
   private com.larpclient.module.q E;
   private z X;
   private i x;
   private com.larpclient.module.q y;
   private z e;
   private z L;
   private final qb<LevelChunk> Z = new qb();
   private final Map<Long, f> k = new HashMap<>();
   private final List<BlockPos> d = new ArrayList<>();
   private final ArrayDeque<BlockPos> B = new ArrayDeque<>();
   private ClientLevel c;
   private BlockPos C;
   private Vec3 u;
   private Direction b;
   private Direction l;
   private BlockPos J;
   private BlockPos P;
   private final h6 j = new h6();
   private final SplittableRandom n = new SplittableRandom();
   private Vec3 z = Vec3.ZERO;
   private boolean f;
   private boolean I;
   private int N;
   private BlockPos M;
   private Vec3 R = Vec3.ZERO;
   private double D = this.n.nextDouble(0.35, 1.1);
   private s3 A;
   private final Minecraft T = Minecraft.getInstance();
   private final g<LevelChunk> K = new g<LevelChunk>() {
      public LevelChunk loaded(int var1, int var2) {
         return o.this.c.getChunkSource().getChunkNow(var1, var2);
      }

      public boolean due(int var1, int var2) {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         f var4 = o.this.k.get(ChunkPos.pack(var1, var2));
         boolean var3 = var10000;
         if (var4 != null) {
            if (var3) {
               return (o.this.T.player.tickCount != 0);
            }

            if (o.this.T.player.tickCount - var4.tick < 80L) {
               return false;
            }
         }

         return true;
      }

      public int k(LevelChunk var1) {
         return var1.getSections().length;
      }

      public boolean e(LevelChunk var1, int var2) {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         LevelChunkSection var4 = var1.getSections()[var2];
         boolean var3 = var10000;
         LevelChunkSection var5 = var4;
         if (!var3) {
            if (var4.hasOnlyAir()) {
               return false;
            }

            var5 = var4;
         }

         var10000 = var5.maybeHas(o.this::F);
         return var3 ? var10000 : var10000;
      }

      public void begin() {
         o.this.d.clear();
      }

      public void M(LevelChunk var1, int var2) {
      $anon1 var10 = null;
         LevelChunkSection var4 = var1.getSections()[var2];
         int var5 = 0;
         boolean var3 = com.larpclient.loader.features.q0.a.bP;

         label85:
         while (true) {
            int var10000 = var5;

            label83:
            while (var10000 < 16) {
               int var6 = 0;

               while (var6 < 16) {
                  var10000 = 0;
                  if (var3) {
                     continue label83;
                  }

                  int var7 = 0;

                  while (true) {
                     if (var7 < 16) {
                        BlockState var8 = var4.getBlockState(var7, var5, var6);
                        if (var3) {
                           break;
                        }

                        label52:
                        if (!var3) {
                           if (o.this.F(var8) && o.this.d.size() < 256) {
                              BlockPos var9 = new BlockPos(
                                 var1.getPos().getMinBlockX() + var7, var1.getMinY() + var2 * 16 + var5, var1.getPos().getMinBlockZ() + var6
                              );
                              if (var3) {
                                 break label52;
                              }

                              label67:
                              if (!(o.this.C.distSqr(var9) < (Double)o.this.X.getValue() * (Double)o.this.X.getValue())) {
                                 var10 = this;
                                 label64:
                                 if (!var3) {
                                    if ((Boolean)o.this.E.getValue()) {
                                       boolean var11 = var8.is(Blocks.SPAWNER);
                                       if (var3) {
                                          break label67;
                                       }

                                       if (var11) {
                                          var10 = this;
                                          if (var3) {
                                             break label64;
                                          }

                                          if (o.this.F(var9)) {
                                             break label67;
                                          }
                                       }
                                    }

                                    var10 = this;
                                 }

                                 o.this.d.add(var9);
                              }
                           }

                           var7++;
                        }

                        if (!var3) {
                           continue;
                        }
                     }

                     var6++;
                     break;
                  }

                  if (var3) {
                     break;
                  }
               }

               var5++;
               if (var3) {
                  return;
               }
               continue label85;
            }

            return;
         }
      }

      public void finish(int var1, int var2) {
         o.this.k.put(ChunkPos.pack(var1, var2), new f(List.copyOf(o.this.d), o.this.T.player.tickCount));
      }
   };
   private static  String[] a;
   private static  String[] h;

   public void attach(s3 var1, h var2) {
      this.A = var1;
      this.s = var2.legit();
      this.p = var2.width();
      this.t = var2.reach();
      this.m = var2.baseFinder();
      this.w = var2.hazardScan();
      this.U = var2.avoidLava();
      this.F = var2.avoidWater();
      this.r = var2.avoidDrops();
      this.S = var2.avoidGravel();
      this.q = var2.detour();
      this.o = var2.chests();
      this.g = var2.barrels();
      this.Q = var2.enderChests();
      this.G = var2.hoppers();
      this.i = var2.spawners();
      this.V = var2.shulkers();
      this.W = var2.blocksToFlag();
      this.E = var2.skipDungeons();
      this.X = var2.ignoreStart();
      this.x = var2.onFind();
      this.y = var2.logFinds();
      this.e = var2.saveTool();
      this.L = var2.stopHealth();
   }

   public void storageChanged() {
      this.Z.i();
      this.k.clear();
      this.d.clear();
   }

   public void close() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      o var10000 = this;
      if (!var1) {
         if (this.A == null) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.c != null) {
            gw.C(this.V(), a(7959, 898), new Object[0]);
         }

         var10000 = this;
      }

      var10000.reset();
   }

   private boolean H() {
      return this.A.h();
   }

   private void y(String var1) {
      this.A.o(var1);
   }

   private String V() {
      return this.A.getName();
   }

   private boolean x() {
      return this.A.isRuntimeActive();
   }

   public void aimAt(Vec3 var1, float var2) {
      net.minecraft.world.phys.Vec3 var13 = null;
      boolean var15 = false;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      Object var10000 = this;
      if (!var3) {
         if (this.I) {
            return;
         }

         var10000 = this.t.getValue();
      }

      double var4;
      Vec3 var6;
      label53: {
         var4 = Math.min((Double)var10000, this.T.player.blockInteractionRange());
         var6 = var1;
         o var11 = this;
         if (!var3) {
            if (this.P != null) {
               label48: {
                  var11 = this;
                  if (!var3) {
                     if (this.P.equals(this.M)) {
                        break label48;
                     }

                     this.M = this.P;
                     var11 = this;
                  }

                  var11.R = new Vec3(this.n.nextDouble(-0.22, 0.22), this.n.nextDouble(-0.22, 0.22), this.n.nextDouble(-0.22, 0.22));
               }

               var13 = var1.add(this.R);
               if (var3) {
                  break label53;
               }

               Vec3 var7 = var13;
               if (qt.f(this.P, var7, var4)) {
                  var6 = var7;
               }
            }

            var11 = this;
         }

         var13 = var11.T.player.getEyePosition();
      }

      float[] var10;
      label37: {
         label36: {
            var10 = h_.J(var13, var6);
            o var14 = this;
            if (!var3) {
               if (this.P == null) {
                  break label36;
               }

               var14 = this;
            }

            if (qt.I(var14.P, var4) == null) {
               var15 = false;
               break label37;
            }
         }

         var15 = true;
      }

      boolean var8 = var15;
      float[] var9 = this.j.C(this.T.player.getYRot(), this.T.player.getXRot(), var10[0], var10[1], var8);
      h_.S(this.A, com.larpclient.h_.d.M, var9[0], var9[1], 1.0);
   }

   public void reset() {
      q7.y(this.A);
      qt.P(this.A);
      this.f = this.I = false;
      this.l = this.b = null;
      this.C = null;
      this.u = null;
      this.J = this.P = this.M = null;
      this.z = Vec3.ZERO;
      this.j.q();
      this.D = this.n.nextDouble(0.35, 1.1);
      this.B.clear();
      this.Z.i();
      this.k.clear();
      this.d.clear();
      this.c = null;
      this.N = 0;
   }

   public void tick() {

      com.larpclient.s3 var21 = null;
      o var14 = null;
      o var15 = null;
      o var17 = null;
      o var18 = null;
      o var20 = null;
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      this.f = false;
      boolean var1 = var10000;
      this.z = Vec3.ZERO;
      if (!var1) {
         label182:
         if (this.H()) {
            o var12 = this;
            if (!var1) {
               if (this.D()) {
                  break label182;
               }

               var12 = this;
            }

            label190: {
               boolean var2 = var12.k();
               if (!var1) {
                  if (var2 == this.I) {
                     break label190;
                  }

                  this.I = var2;
               }

               gw.C(this.V(), var2 ? a(7951, 21753) : a(7966, -8473), new Object[0]);
               if (!var2) {
                  this.j.q();
               }
            }

            label166: {
               label165: {
                  o var13 = this;
                  if (!var1) {
                     if (this.c == this.T.level) {
                        var14 = this;
                        if (var1) {
                           break label166;
                        }

                        if (this.u == null) {
                           break label165;
                        }

                        var14 = this;
                        if (var1) {
                           break label166;
                        }

                        if (!(this.T.player.position().distanceToSqr(this.u) > 64.0)) {
                           break label165;
                        }
                     }

                     this.reset();
                     this.c = this.T.level;
                     this.C = this.T.player.blockPosition();
                     var13 = this;
                  }

                  var13.b = Direction.fromYRot(this.T.player.getYRot());
               }

               var14 = this;
            }

            Direction var3;
            var3 = var14.b;
            var15 = this;
            label151:
            if (!var1) {
               if ((Double)this.L.getValue() > 0.0) {
                  var15 = this;
                  if (var1) {
                     break label151;
                  }

                  if (this.T.player.getHealth() <= (Double)this.L.getValue()) {
                     this.a(a(7946, 31169));
                     return;
                  }
               }

               var15 = this;
            }

            label192: {
               var16 = var15.p;
               label143:
               if (!var1) {
                  if (var15.p.b(a(7957, -3660))) {
                     var16 = this.T;
                     if (var1) {
                        break label143;
                     }

                     if (!this.T.player.isVisuallyCrawling()) {
                        qt.P(this.A);
                        this.j.q();
                        this.P = null;
                        this.y(a(7941, 1415));
                        return;
                     }
                  }

                  var17 = this;
                  if (var1) {
                     break label192;
                  }

                  var16 = this.m.getValue();
               }

               if ((Boolean)var16) {
                  var17 = this;
                  if (!var1) {
                     this.r();
                     if (!this.x()) {
                        return;
                     }

                     var17 = this;
                  }

                  if (var1) {
                     break label192;
                  }

                  var3 = var17.C();
                  if (var3 == null) {
                     return;
                  }
               }

               var17 = this;
            }

            label127: {
               label126: {
                  if (!var1) {
                     if (var17.l == var3) {
                        var18 = this;
                        if (var1) {
                           break label127;
                        }

                        if (this.J != null) {
                           break label126;
                        }
                     }

                     this.l = var3;
                     this.J = this.T.player.blockPosition().relative(var3);
                     this.P = null;
                     this.j.q();
                     var17 = this;
                  }

                  gw.C(var17.V(), a(7967, 9188), new Object[]{var3, this.J.getX(), this.J.getZ(), this.J.getY(), this.p.getValue()});
               }

               this.J = s3.T(this.J, this.T.player.position(), var3, this.i(this.J, var3));
               var18 = this;
            }

            String var4 = var18.G(this.J, var3);
            Object var19 = var4;
            if (!var1) {
               if (var4 != null) {
                  qt.P(this.A);
                  this.j.q();
                  this.P = null;
                  this.y("Waiting: " + var4);
                  return;
               }

               var19 = this.t.getValue();
            }

            label115: {
               BlockPos var7;
               label114: {
                  double var5 = Math.min((Double)var19, this.T.player.blockInteractionRange());
                  var7 = this.J(var3, var5);
                  if (var7 != null) {
                     var20 = this;
                     if (var1) {
                        break label115;
                     }

                     if (this.I(var7)) {
                        var20 = this;
                        break label115;
                     }

                     BlockPos var8;
                     Direction var9;
                     BlockPos var10;
                     boolean var10005;
                     var8 = var7;
                     var9 = var3;
                     var10 = this.J;
                     var21 = this.A;
                     var10005 = (Boolean)this.s.getValue();
                     label110:
                     if (!var1) {
                        if (!var10005) {
                           var10005 = (Boolean)this.m.getValue();
                           if (var1) {
                              break label110;
                           }

                           if (!var10005) {
                              var10005 = false;
                              break label110;
                           }
                        }

                        var10005 = true;
                     }

                     boolean var11 = qt.Z(var21, var7, var5, true, 12.0F, var10005, () -> {
                        boolean var4x = com.larpclient.loader.features.q0.a.bP;
                        Object var10000x = this;
                        if (!var4x) {
                           if (this.D()) {
                              return false;
                           }

                           var10000x = this;
                        }

                        if (!var4x) {
                           if (((o)var10000x).G(var10, var9) != null) {
                              return false;
                           }

                           var10000x = this.m.getValue();
                        }

                        boolean var5x = (Boolean)var10000x;
                        if (var4x) {
                           return var5x;
                        }

                        if (!var5x) {
                           return true;
                        }

                        var5x = this.T.level.getBlockState(var8).hasBlockEntity();
                        return var4x ? var5x : !var5x;
                     });
                     if (!var11) {
                        this.y(a(7956, -11749));
                     }

                     if (!var1) {
                        break label114;
                     }
                  }

                  qt.P(this.A);
               }

               this.G(var3, var7);
               return;
            }

            var20.a(a(7938, 24575));
            return;
         }

         qt.P(this.A);
         this.j.q();
         this.P = null;
      }

      this.y(this.D() ? a(7975, 13131) : a(7937, -19979));
   }

   private void G(Direction var1, BlockPos var2) {
      o var18 = null;
      o var19 = null;
      boolean var3;
      Vec3 var4;
      double var6;
      double var9;
      Vec3 var11;
      boolean var12;
      boolean var16;
      label157: {
         label161: {
            var16 = com.larpclient.loader.features.q0.a.bP;
            var4 = Vec3.atBottomCenterOf(this.J);
            var3 = var16;
            boolean var5 = this.i(this.J, var1);
            var6 = h6.v(this.T.player.position(), var4, var1) - (var5 ? -0.5 : 0.85);
            Vec3 var8 = this.T.player.getDeltaMovement();
            var9 = var8.x * var1.getStepX() + var8.z * var1.getStepZ();
            var11 = h6.f(this.T.player.position(), var4, var1);
            var12 = this.j.u();
            o var15 = this;
            if (!var3) {
               if (!q7.i(this.A)) {
                  break label161;
               }

               var15 = this;
            }

            var16 = var15.I;
            if (!var3) {
               if (var15.I) {
                  break label161;
               }

               var16 = p7.U();
            }

            if (!var3) {
               if (var16) {
                  break label161;
               }

               var16 = this.q(K(var11));
            }

            if (var3) {
               break label157;
            }

            if (var16) {
               var16 = true;
               break label157;
            }
         }

         var16 = false;
      }

      label162: {
         boolean var13 = var16;
         this.f = this.j.d(var6, var9, var13);
         this.z = this.f ? var11 : Vec3.ZERO;
         o var17 = this;
         if (!var3) {
            if (this.f == var12) {
               break label162;
            }

            var17 = this;
         }

         gw.a(var17.V(), this.f ? a(7953, 7723) : a(7955, -17981), new Object[]{String.format(Locale.ROOT, a(7952, 32481), var6)});
      }

      label129: {
         if (var2 == null) {
            var18 = this;
            if (var3) {
               break label129;
            }

            if (q7.i(this.A)) {
               Vec3 var14;
               var14 = var4.add(var1.getStepX() * 6, 0.0, var1.getStepZ() * 6);
               var19 = this;
               label123:
               if (!var3) {
                  if (this.T.player.tickCount % 60 == 0) {
                     var19 = this;
                     if (var3) {
                        break label123;
                     }

                     if (this.n.nextInt(4) == 0) {
                        this.D = this.n.nextDouble(0.35, 1.1);
                     }
                  }

                  var19 = this;
               }

               var19.aimAt(new Vec3(var14.x, this.T.player.getEyeY() - this.D, var14.z), 12.0F);
            }
         }

         var18 = this;
      }

      label114: {
         label113:
         if (!var3) {
            if (var18.u != null) {
               var18 = this;
               if (var3) {
                  break label113;
               }

               if (this.T.player.position().distanceToSqr(this.u) < 1.0E-4) {
                  var18 = this;
                  if (var3) {
                     break label113;
                  }

                  if (this.f && var2 == null) {
                     this.N++;
                     if (!var3) {
                        break label114;
                     }
                  }
               }
            }

            var18 = this;
         }

         var18.N = 0;
      }

      o var20 = this;
      if (!var3) {
         this.u = this.T.player.position();
         if (var2 == null) {
            String var21;
            label165: {
               Object var10001 = this;
               if (!var3) {
                  if (this.I) {
                     var21 = a(7973, -2856);
                     break label165;
                  }

                  var10001 = this;
               }

               if (!var3) {
                  if (!((o)var10001).f) {
                     var21 = a(7939, -8227);
                     break label165;
                  }

                  var10001 = this.m.getValue();
               }

               var21 = (Boolean)var10001 ? a(7968, -7241) : a(7936, -3274);
            }

            this.y(var21);
         }

         var20 = this;
      }

      if (!var3) {
         if (var20.N <= 160) {
            return;
         }

         var20 = this;
      }

      var20.a(a(7960, -29913));
   }

   private boolean k() {
      return this.T.gui.screen() instanceof AbstractContainerScreen;
   }

   private boolean D() {
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      o var10000 = this;
      if (!var1) {
         if (this.T == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.T.player == null) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.T.isWindowActive()) {
            return false;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.T.gui.screen() != null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = pk.M(var10000.T.options.keyUp);
      if (var1) {
         return var2;
      }

      if (var2) {
         return true;
      }

      boolean var3 = pk.M(this.T.options.keyDown);
      if (var1) {
         return var3;
      }

      if (var3) {
         return true;
      }

      boolean var4 = pk.M(this.T.options.keyLeft);
      if (var1) {
         return var4;
      }

      if (var4) {
         return true;
      }

      boolean var5 = pk.M(this.T.options.keyRight);
      if (var1) {
         return var5;
      }

      if (var5) {
         return true;
      }

      boolean var6 = pk.M(this.T.options.keyJump);
      if (var1) {
         return var6;
      }

      if (var6) {
         return true;
      }

      boolean var7 = pk.M(this.T.options.keyShift);
      return var1 ? var7 : var7;
   }

   private List<BlockPos> x(BlockPos var1, Direction var2) {
      return s3.L(var1, var2, (String)this.p.getValue());
   }

   private BlockPos J(Direction var1, double var2) {
      int var5 = 0;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;

      while (true) {
         label56:
         if (var5 < Math.ceil(var2)) {
            if (var4) {
               break;
            }

            BlockPos var6 = this.J.relative(var1, var5);
            o var10000 = this;
            if (!var4) {
               if (!this.B.isEmpty() && h6.v(Vec3.atBottomCenterOf(var6), Vec3.atBottomCenterOf((Vec3i)this.B.peekFirst()), var1) < -0.01 && !var4) {
                  break label56;
               }

               var10000 = this;
            }

            BlockPos var10001 = var6;
            if (!var4) {
               if (var10000.G(var6, var1) != null) {
                  break label56;
               }

               var10000 = this;
               var10001 = var6;
            }

            List var7 = var10000.x(var10001, var1).stream().filter(var3 -> this.e(var3, var2)).toList();
            boolean var8 = var7.isEmpty();
            if (!var4) {
               if (!var8) {
                  var10000 = this;
                  if (!var4) {
                     if (this.P != null && var7.contains(this.P)) {
                        return this.P;
                     }

                     this.P = var7.stream().min(Comparator.comparingDouble(this::G)).orElseThrow();
                     var10000 = this;
                  }

                  return var10000.P;
               }

               var8 = this.i(var6, var1);
            }

            if (var8) {
               var5++;
               if (!var4) {
                  continue;
               }
            }
         }

         this.P = null;
         break;
      }

      return null;
   }

   private boolean e(BlockPos var1, double var2) {
      boolean var4;
      Object var5;
      label45: {
         var4 = com.larpclient.loader.features.q0.a.bP;
         byte var10000 = (byte)(qt.D(var1) ? 1 : 0);
         if (!var4) {
            if (var10000 == 0) {
               return false;
            }

            var5 = this.T;
            if (var4) {
               break label45;
            }

            double var8;
            var10000 = (byte)((var8 = this.T.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var1)) - var2 * var2) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1));
         }

         if (var10000 > 0) {
            return false;
         }

         if (var4) {
            return qt.o(this.A, var1, var2) != null;
         }

         var5 = this.m.getValue();
      }

      if ((Boolean)var5) {
         if (var4) {
            return qt.o(this.A, var1, var2) != null;
         }

         if (this.T.level.getBlockState(var1).hasBlockEntity()) {
            return false;
         }
      }

      return qt.o(this.A, var1, var2) != null;
   }

   private double G(BlockPos var1) {
      float[] var2 = h_.J(this.T.player.getEyePosition(), Vec3.atCenterOf(var1));
      return Math.hypot(Mth.wrapDegrees(var2[0] - this.T.player.getYRot()), var2[1] - this.T.player.getXRot());
   }

   private boolean i(BlockPos var1, Direction var2) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Iterator var4 = this.x(var1, var2).iterator();
      boolean var3 = var10000;

      while (true) {
         if (var4.hasNext()) {
            BlockPos var5 = (BlockPos)var4.next();
            var10000 = this.T.level.hasChunkAt(var5);
            if (var3) {
               return var10000;
            }

            if (var3) {
               return var10000;
            }

            if (!var10000) {
               break;
            }

            var10000 = this.T.level.getBlockState(var5).getCollisionShape(this.T.level, var5).isEmpty();
            if (var3) {
               return var10000;
            }

            if (!var10000) {
               break;
            }

            if (!var3) {
               continue;
            }
         }

         return true;
      }

      return false;
   }

   private static Vec3 K(Vec3 var0) {
      return var0.normalize().scale(0.55);
   }

   private boolean q(Vec3 var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Vec3 var3 = var1.scale(0.65);
      boolean var2 = var10000;
      AABB var4 = this.T.player.getBoundingBox().expandTowards(var3);
      o var6 = this;
      if (!var2) {
         if (!this.T.level.noCollision(this.T.player, var4)) {
            return false;
         }

         var6 = this;
      }

      BlockPos var5 = BlockPos.containing(var6.T.player.position().add(var3));
      o var7 = this;
      if (!var2) {
         if (!this.Q(var5)) {
            return false;
         }

         var7 = this;
      }

      return var7.G(var5, this.l) == null;
   }

   private boolean I(BlockPos var1) {

      Boolean var11 = null;
      ItemStack var13 = null;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      o var10000 = this;
      if (!var2) {
         if ((Double)this.e.getValue() <= 0.0) {
            return false;
         }

         var10000 = this;
      }

      BlockState var3 = var10000.T.level.getBlockState(var1);
      ItemStack var4 = this.T.player.getMainHandItem();
      float var9 = var4.getDestroySpeed(var3);
      byte var10001 = (byte)(var4.isCorrectToolForDrops(var3) ? 1 : 0);
      if (!var2) {
         var10001 = (byte)(var10001 != 0 ? 1000 : 0);
      }

      float var5 = var9 + var10001;
      int var6 = 0;

      label90: {
         label91: {
            do {
               label93: {
                  if (!(Boolean)this.s.getValue()) {
                     var10000 = this;
                     if (var2) {
                        break label93;
                     }

                     var11 = (Boolean)this.m.getValue();
                     if (var2) {
                        break label91;
                     }

                     if ((var11 ? 1 : 0) == 0) {
                        break;
                     }
                  }

                  var11 = var6;
                  if (var2) {
                     break label91;
                  }

                  if (var6 >= 9) {
                     break;
                  }

                  var10000 = this;
               }

               ItemStack var7 = var10000.T.player.getInventory().getItem(var6);
               float var12 = var7.getDestroySpeed(var3);
               var10001 = (byte)(var7.isCorrectToolForDrops(var3) ? 1 : 0);
               if (!var2) {
                  var10001 = (byte)(var10001 != 0 ? 1000 : 0);
               }

               float var8 = var12 + var10001;
               if (!var2) {
                  if (var8 > var5) {
                     var4 = var7;
                     var5 = var8;
                  }

                  var6++;
               }
            } while (!var2);

            var13 = var4;
            if (var2) {
               break label90;
            }

            var11 = var4.isDamageableItem();
         }

         if ((var11 ? 1 : 0) == 0) {
            return false;
         }

         var13 = var4;
      }

      int var14 = var13.getMaxDamage();
      return (boolean)(var2 ? (var14 != 0) : var14 - var4.getDamageValue() <= (Double)this.e.getValue());
   }

   private boolean Q(BlockPos var1) {
      boolean var5 = false;
      boolean var2 = com.larpclient.loader.features.q0.a.bP;
      Object var10000 = this.T;
      if (!var2) {
         if (!this.T.level.hasChunkAt(var1)) {
            return false;
         }

         var10000 = this.p.getValue();
      }

      int var3 = Math.min(s3.S((String)var10000), 2);
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            var5 = this.T.level.getBlockState(var1.above(var4)).getCollisionShape(this.T.level, var1.above(var4)).isEmpty();
            if (var2) {
               break;
            }

            if (var2) {
               return var5;
            }

            if (!var5) {
               return false;
            }

            var4++;
            if (!var2) {
               continue;
            }
         }

         var5 = true;
         break;
      }

      return var5;
   }

   private String G(BlockPos var1, Direction var2) {
      net.minecraft.client.Minecraft var17 = null;
      BlockPos var15 = null;
      FluidState var18 = null;
      FluidState var20 = null;
      o var22 = null;
      boolean var3 = com.larpclient.loader.features.q0.a.bP;
      o var10000 = this;
      if (!var3) {
         if (!this.T.level.hasChunkAt(var1)) {
            return a(7974, -29408);
         }

         var10000 = this;
      }

      Iterator var4 = var10000.x(var1, var2).iterator();

      label146: {
         label147: {
            while (true) {
               if (var4.hasNext()) {
                  var15 = (BlockPos)var4.next();
                  if (var3) {
                     break;
                  }

                  Object var5 = var15;

                  label133: {
                     for (Direction var9 : Direction.values()) {
                        BlockPos var10 = var5.relative(var9);
                        var10000 = this;
                        if (!var3) {
                           var17 = this.T;
                           if (var3) {
                              break label133;
                           }

                           if (!this.T.level.hasChunkAt(var10)) {
                              return a(7944, 10456);
                           }

                           var10000 = this;
                        }

                        FluidState var11;
                        var11 = var10000.T.level.getFluidState(var10);
                        var18 = this.U;
                        label129:
                        if (!var3) {
                           if ((Boolean)this.U.getValue()) {
                              var18 = var11;
                              if (var3) {
                                 break label129;
                              }

                              if (var11.is(FluidTags.LAVA)) {
                                 return a(7965, 2897);
                              }
                           }

                           var18 = this.F.getValue();
                        }

                        label122: {
                           boolean var19 = (Boolean)var18;
                           if (!var3) {
                              if (!var19) {
                                 break label122;
                              }

                              var19 = var11.is(FluidTags.WATER);
                           }

                           if (var19) {
                              return a(7945, -23635);
                           }
                        }

                        if (var3) {
                           break;
                        }
                     }

                     var17 = this.T;
                  }

                  FluidState var14;
                  var14 = var17.level.getFluidState((BlockPos)var5);
                  var20 = this.U;
                  label107:
                  if (!var3) {
                     if ((Boolean)this.U.getValue()) {
                        var20 = var14;
                        if (var3) {
                           break label107;
                        }

                        if (var14.is(FluidTags.LAVA)) {
                           return a(7963, -25521);
                        }
                     }

                     var20 = this.F.getValue();
                  }

                  label100: {
                     boolean var21 = (Boolean)var20;
                     if (!var3) {
                        if (!var21) {
                           break label100;
                        }

                        var21 = var14.is(FluidTags.WATER);
                     }

                     if (var21) {
                        return a(7948, 19651);
                     }
                  }

                  if (!var3) {
                     continue;
                  }
               }

               var22 = this;
               if (var3) {
                  break label147;
               }

               var15 = this.r.getValue();
               break;
            }

            if ((Boolean)var15) {
               var22 = this.T.level.getBlockState(var1.below()).getCollisionShape(this.T.level, var1.below());
               if (var3) {
                  break label147;
               }

               if (s3.K(var22.isEmpty(), this.T.level.getBlockState(var1.below(2)).getCollisionShape(this.T.level, var1.below(2)).isEmpty())) {
                  return a(7954, -14150);
               }
            }

            var10000 = this;
            if (var3) {
               break label146;
            }

            var22 = this.S.getValue();
         }

         if (!(Boolean)var22) {
            return null;
         }

         var10000 = this;
      }

      for (BlockPos var13 : var10000.x(var1, var2)) {
         if (this.T.level.getBlockState(var13.above()).getBlock() instanceof FallingBlock) {
            return a(7949, 14664);
         }

         if (var3) {
            break;
         }
      }

      return null;
   }

   private Direction C() {
      net.minecraft.core.Direction var16 = null;
      o var13 = null;
      BlockPos var15 = null;
      o var17 = null;
      byte var10000 = (byte)(com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      BlockPos var2 = this.T.player.blockPosition();
      boolean var1 = (var10000 != 0);

      while (true) {
         if (!this.B.isEmpty()) {
            var13 = this;
            if (var1 || var1) {
               break;
            }

            if (this.T.player.position().multiply(1.0, 0.0, 1.0).distanceToSqr(Vec3.atBottomCenterOf((Vec3i)this.B.peekFirst()).multiply(1.0, 0.0, 1.0)) < 0.08
               )
             {
               this.B.removeFirst();
               if (!var1) {
                  continue;
               }
            }
         }

         var13 = this;
         break;
      }

      label127: {
         label143: {
            var10000 = (byte)((byte)(var13.B.isEmpty() ? 1 : 0) ? 1 : 0);
            if (!var1) {
               if (var10000 != 0) {
                  String var10 = null;
                  int var11 = 1;

                  Direction var6;
                  label114: {
                     label113:
                     while (true) {
                        label111:
                        if (var11 <= ((Double)this.w.getValue()).intValue()) {
                           var17 = this;
                           if (var1) {
                              break;
                           }

                           var10 = this.G(var2.relative(this.b, var11), this.b);
                           if (!var1) {
                              if (var10 != null) {
                                 break label111;
                              }

                              var11++;
                           }

                           if (!var1) {
                              continue;
                           }
                        }

                        String var18 = var10;
                        if (!var1) {
                           if (var10 == null) {
                              return this.b;
                           }

                           var18 = var10;
                        }

                        var10000 = (byte)(var18.equals(a(7944, 10456)) ? 1 : 0);
                        if (!var1) {
                           if (var10000 != 0) {
                              qt.P(this.A);
                              this.y(var10);
                              return null;
                           }

                           var10000 = 1;
                        }

                        var11 = var10000;

                        while (true) {
                           if (var11 <= ((Double)this.q.getValue()).intValue()) {
                              var17 = this;
                              if (var1) {
                                 break label113;
                              }

                              for (Direction d60 : List.of(this.b.getClockWise(), this.b.getCounterClockWise())) {
                                 var6 = d60;
                                 int var7 = ((Double)this.w.getValue()).intValue() + 2;
                                 BlockPos var8 = var2.relative(var6, var11);
                                 BlockPos var9 = var8.relative(this.b, var7);
                                 var17 = this;
                                 if (var1) {
                                    break label113;
                                 }

                                 if (!var1) {
                                    if (!this.t(var2, var6, var11)) {
                                       continue;
                                    }

                                    var17 = this;
                                 }

                                 BlockPos var10001 = var8;
                                 Direction var10002 = this.b;
                                 if (!var1) {
                                    if (!var17.t(var8, this.b, var7)) {
                                       continue;
                                    }

                                    var17 = this;
                                    if (var1) {
                                       break label114;
                                    }

                                    var10001 = var9;
                                    var10002 = var6.getOpposite();
                                 }

                                 if (var17.t(var10001, var10002, var11)) {
                                    this.B.add(var8);
                                    this.B.add(var9);
                                    this.B.add(var2.relative(this.b, var7));
                                    gw.C(this.V(), a(7947, 11991), new Object[]{var11, var10, var6});
                                    var17 = this;
                                    break label114;
                                 }
                              }

                              var11++;
                              if (!var1) {
                                 continue;
                              }
                           }

                           var17 = this;
                           break label113;
                        }
                     }

                     var17.a("No safe detour around " + var10.toLowerCase(Locale.ROOT));
                     return null;
                  }

                  var17.y("Detouring around " + var10.toLowerCase(Locale.ROOT));
                  return var6;
               }

               var15 = var2;
               if (var1) {
                  break label143;
               }

               var10000 = (byte)(var2.equals(this.B.peekFirst()) ? 1 : 0);
            }

            if (var10000 != 0) {
               var16 = this.l;
               break label127;
            }

            var15 = var2;
         }

         var16 = O(var15, this.B.peekFirst());
      }

      Direction var3 = var16;
      String var4 = this.G(var2.relative(var3), var3);
      if (!var1) {
         if (var4 == null) {
            return var3;
         }

         this.a("Detour blocked by " + var4.toLowerCase(Locale.ROOT));
      }

      return null;
   }

   private boolean t(BlockPos var1, Direction var2, int var3) {
      int var5 = 1;
      boolean var4 = com.larpclient.loader.features.q0.a.bP;

      while (var5 <= var3) {
         if (this.G(var1.relative(var2, var5), var2) != null) {
            return false;
         }

         var5++;
         if (var4) {
            break;
         }
      }

      return true;
   }

   private static Direction O(BlockPos var0, BlockPos var1) {
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      int var3 = var1.getX() - var0.getX();
      int var4 = var1.getZ() - var0.getZ();
      boolean var2 = (var10000 != 0);
      var10000 = var3;
      if (!var2) {
         if (Math.abs(var3) > Math.abs(var4)) {
            return var3 > 0 ? Direction.EAST : Direction.WEST;
         }

         var10000 = var4;
      }

      return var10000 > 0 ? Direction.SOUTH : Direction.NORTH;
   }

   public Input steeringKeys() {
      o var2 = this;
      boolean var1 = com.larpclient.loader.features.q0.a.bP;
      o var10000 = var2;
      if (!var1) {
         if (!var2.H()) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (!var10000.f) {
            return null;
         }

         var10000 = var2;
      }

      if (!var1) {
         if (var10000.I) {
            return null;
         }

         var10000 = var2;
      }

      if (var10000.l != null) {
         boolean var4 = qe.q();
         if (!var1) {
            if (var4) {
               return null;
            }

            var4 = p7.U();
         }

         label97: {
            if (!var1) {
               if (var4) {
                  return null;
               }

               var10000 = var2;
               if (var1) {
                  break label97;
               }

               var4 = var2.D();
            }

            if (var4) {
               return null;
            }

            var10000 = var2;
         }

         if (!var1) {
            if (var10000.c != this.T.level) {
               return null;
            }

            var10000 = var2;
         }

         if (!var1) {
            if (var10000.z.lengthSqr() < 1.0E-6) {
               return null;
            }

            var10000 = var2;
         }

         boolean var6 = var10000.q(K(var2.z));
         if (!var1) {
            if (!var6) {
               return null;
            }

            var6 = h_.D();
         }

         label59: {
            if (!var1) {
               if (!var6) {
                  break label59;
               }

               var6 = h_.P(com.larpclient.h_.d.M);
            }

            if (!var6) {
               return null;
            }
         }

         Input var3 = var2.j.w(this.T.player.getYRot(), var2.z);
         return var3.backward() ? null : var3;
      } else {
         return null;
      }
   }

   private boolean F(BlockState var1) {

      boolean var2;
      Block var3;
      Object var6;
      label105: {
         boolean var10000 = com.larpclient.loader.features.q0.a.bP;
         var3 = var1.getBlock();
         var2 = var10000;
         Boolean var4 = (Boolean)this.o.getValue();
         if (!var2) {
            label106: {
               if (var4) {
                  var4 = var3;
                  if (!var2) {
                     if (var3 == Blocks.CHEST) {
                        return true;
                     }

                     var4 = var3;
                  }

                  if (var2) {
                     break label106;
                  }

                  if (var4 == Blocks.TRAPPED_CHEST) {
                     return true;
                  }
               }

               var6 = this;
               if (var2) {
                  break label105;
               }

               var4 = (Boolean)this.g.getValue();
            }

            var4 = var4;
         }

         if (var4) {
            var6 = var3;
            if (var2) {
               break label105;
            }

            if (var3 == Blocks.BARREL) {
               return true;
            }
         }

         var6 = this.Q.getValue();
      }

      label108: {
         label81:
         if (!var2) {
            if ((Boolean)var6) {
               var6 = var3;
               if (var2) {
                  break label81;
               }

               if (var3 == Blocks.ENDER_CHEST) {
                  return true;
               }
            }

            var6 = this;
            if (var2) {
               break label108;
            }

            var6 = this.G.getValue();
         }

         if ((Boolean)var6) {
            var6 = var3;
            if (var2) {
               break label108;
            }

            if (var3 == Blocks.HOPPER) {
               return true;
            }
         }

         var6 = this.i.getValue();
      }

      label66:
      if (!var2) {
         if ((Boolean)var6) {
            var6 = var3;
            if (var2) {
               break label66;
            }

            if (var3 == Blocks.SPAWNER) {
               return true;
            }
         }

         var6 = this.V.getValue();
      }

      boolean var8 = (Boolean)var6;
      if (!var2) {
         if (!var8) {
            return false;
         }

         var8 = var3 instanceof ShulkerBoxBlock;
      }

      return var2 ? var8 : var8;
   }

   private boolean F(BlockPos var1) {
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      BlockState var3 = this.T.level.getBlockState(var1.below());
      boolean var2 = var10000;
      var10000 = var3.is(Blocks.COBBLESTONE);
      if (!var2) {
         if (!var10000) {
            var10000 = var3.is(Blocks.MOSSY_COBBLESTONE);
            if (var2) {
               return var10000;
            }

            if (!var10000) {
               Iterator var4 = BlockPos.betweenClosed(var1.offset(-2, -1, -2), var1.offset(2, 1, 2)).iterator();

               while (true) {
                  if (var4.hasNext()) {
                     label53: {
                        BlockPos var5 = (BlockPos)var4.next();
                        ClientLevel var7 = this.T.level;
                        BlockPos var10001 = var5;
                        if (!var2) {
                           var10000 = this.T.level.hasChunkAt(var5);
                           if (var2) {
                              break;
                           }

                           if (!var10000) {
                              break label53;
                           }

                           var7 = this.T.level;
                           var10001 = var5;
                        }

                        var10000 = var7.getBlockState(var10001).is(Blocks.COBWEB);
                        if (var2) {
                           return var10000;
                        }

                        if (var10000) {
                           return true;
                        }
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
         }

         var10000 = true;
      }

      return var10000;
   }

   private void r() {
      o var23 = null;
      int var10000 = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
      ChunkPos var2 = this.T.player.chunkPosition();
      boolean var1 = (var10000 != 0);
      int var3 = Math.clamp(this.T.options.getEffectiveRenderDistance(), 1, 12);
      this.k.entrySet().removeIf(var3x -> {
         int var10000x = (com.larpclient.loader.features.q0.a.bP ? 1 : 0);
         ChunkPos var5 = ChunkPos.unpack(var3x.getKey());
         boolean var4x = (var10000x != 0);
         var10000x = var5.x();
         if (!var4x) {
            if (Math.abs(var10000x - var2.x()) <= var3) {
               var10000x = var5.z() - var2.z();
               if (var4x) {
                  return (var10000x != 0);
               }

               if (Math.abs(var10000x) <= var3 && this.c.getChunkSource().getChunkNow(var5.x(), var5.z()) != null) {
                  return false;
               }
            }

            var10000x = 1;
         }

         return (var10000x != 0);
      });
      this.Z.R(this.K, var2.x(), var2.z(), var3, 2);
      if (this.T.player.tickCount % 10 == 0) {
         ArrayList var4 = new ArrayList();

         label185:
         for (f var6 : this.k.values()) {
            Iterator var7 = var6.positions.iterator();

            while (true) {
               label181:
               if (var7.hasNext()) {
                  BlockPos var8 = (BlockPos)var7.next();
                  if (var1) {
                     break;
                  }

                  label191: {
                     label192: {
                        var10000 = var4.size();
                        if (!var1) {
                           if (var10000 >= 4096) {
                              break label181;
                           }

                           var23 = this;
                           if (var1) {
                              break label192;
                           }

                           var10000 = (this.T.level.hasChunkAt(var8) ? 1 : 0);
                        }

                        if (var10000 == 0) {
                           break label191;
                        }

                        var23 = this;
                     }

                     if (!var1) {
                        if (!var23.F(this.T.level.getBlockState(var8))) {
                           break label191;
                        }

                        var23 = this;
                     }

                     Object var24 = var23.C;
                     if (!var1) {
                        if (!(var23.C.distSqr(var8) >= (Double)this.X.getValue() * (Double)this.X.getValue())) {
                           break label191;
                        }

                        var24 = this.E.getValue();
                     }

                     if (!var1 && (!(Boolean)var24 || !var1 && (!this.T.level.getBlockState(var8).is(Blocks.SPAWNER) || !var1 && !this.F(var8)))) {
                        var4.add(var8);
                     }
                  }

                  if (!var1) {
                     continue;
                  }
               }

               if (var1) {
                  break label185;
               }
               break;
            }
         }

         HashMap var17 = new HashMap();
         Iterator var18 = var4.iterator();

         while (true) {
            if (var18.hasNext()) {
               BlockPos var19 = (BlockPos)var18.next();
               if (var1) {
                  break;
               }

               var17.computeIfAbsent(R(var19.getX(), var19.getY(), var19.getZ()), var0 -> new ArrayList<>()).add(var19);
               if (!var1) {
                  continue;
               }
            }

            var18 = var4.iterator();
            break;
         }

         do {
            Iterator var25 = var18;

            BlockPos var20;
            ArrayList var21;
            label124:
            while (true) {
               if (!var25.hasNext()) {
                  return;
               }

               var20 = (BlockPos)var18.next();
               var21 = new ArrayList();
               int var9 = Math.floorDiv(var20.getX(), 12);
               int var10 = Math.floorDiv(var20.getY(), 12);
               int var11 = Math.floorDiv(var20.getZ(), 12);
               var10000 = var9;
               int var10001 = 1;

               label122:
               while (true) {
                  int var12 = var10000 - var10001;

                  while (true) {
                     var10000 = var12;
                     var10001 = var9 + 1;

                     label117:
                     while (true) {
                        if (var10000 > var10001) {
                           break label124;
                        }

                        var10000 = var10;
                        var10001 = 1;
                        if (var1) {
                           continue label122;
                        }

                        int var13 = var10 - 1;

                        while (true) {
                           if (var13 > var10 + 1) {
                              break label117;
                           }

                           var10000 = var11;
                           var10001 = 1;
                           if (var1) {
                              break;
                           }

                           int var14 = var11 - 1;

                           label112: {
                              label111:
                              while (var14 <= var11 + 1) {
                                 if (var1) {
                                    break label112;
                                 }

                                 Iterator var15 = var17.getOrDefault(var12 + ":" + var13 + ":" + var14, List.of()).iterator();

                                 while (true) {
                                    if (var15.hasNext()) {
                                       var25 = var15;
                                       if (var1) {
                                          continue label124;
                                       }

                                       BlockPos var16 = (BlockPos)var15.next();
                                       if (!var1 && s3.T(var20, var16)) {
                                          var21.add(var16);
                                       }

                                       if (!var1) {
                                          continue;
                                       }
                                    }

                                    var14++;
                                    if (var1) {
                                       break label111;
                                    }
                                    break;
                                 }
                              }

                              var13++;
                           }

                           if (var1) {
                              break label117;
                           }
                        }
                     }

                     var12++;
                     if (var1) {
                        break label124;
                     }
                  }
               }
            }

            if (var21.size() >= (Double)this.W.getValue()) {
               this.G(var20, var21);
               return;
            }
         } while (!var1);
      }
   }

   private static String R(int var0, int var1, int var2) {
      return Math.floorDiv(var0, 12) + ":" + Math.floorDiv(var1, 12) + ":" + Math.floorDiv(var2, 12);
   }

   private void G(BlockPos var1, List<BlockPos> var2) {
      java.lang.String var17 = null;
      BlockPos var15 = null;
      TreeMap var4 = new TreeMap();
      boolean var10000 = com.larpclient.loader.features.q0.a.bP;
      Iterator var5 = var2.iterator();
      boolean var3 = var10000;

      while (true) {
         if (var5.hasNext()) {
            var15 = (BlockPos)var5.next();
            if (var3) {
               break;
            }

            BlockPos var6 = var15;
            var4.merge(BuiltInRegistries.BLOCK.getKey(this.T.level.getBlockState(var6).getBlock()).getPath(), 1, Integer::sum);
            if (!var3) {
               continue;
            }
         }

         var15 = var1;
         break;
      }

      String var12 = var15.getX() + ", " + var1.getY() + ", " + var1.getZ();
      String var13 = var12
         + " ("
         + var4.entrySet().stream().map(var0 -> var0.getValue() + " " + (String)var0.getKey()).collect(Collectors.joining(a(7972, -6590)))
         + ")";
      this.T.player.sendSystemMessage(Component.literal("Larp Auto Tunnel: base found at " + var13));
      com.larpclient.t.i().p(a(7940, 1608), var13, com.larpclient.t.c.O, 10000L);
      o var16 = this;
      if (!var3) {
         this.T.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.PLAYER_LEVELUP, 1.4F));
         gw.C(this.V(), a(7964, -29509), new Object[]{var13});
         if ((Boolean)this.y.getValue()) {
            Path var7;
            String var19;
            label42: {
               var7 = FabricLoader.getInstance().getConfigDir().resolve(a(7958, 1705));
               ServerData var8 = this.T.getCurrentServer();
               var17 = LocalDateTime.now().format(DateTimeFormatter.ofPattern(a(7950, -15283)));
               ServerData var10001 = var8;
               if (!var3) {
                  if (var8 == null) {
                     var19 = a(7961, 15625);
                     break label42;
                  }

                  var10001 = var8;
               }

               var19 = var10001.ip;
            }

            String var9 = var17 + "  " + var19 + "  " + this.T.level.dimension().identifier() + "  " + var13 + System.lineSeparator();

            try {
               Files.createDirectories(var7.getParent());
               Files.writeString(var7, var9, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (IOException var11) {
               gw.F(this.V(), "Could not append base find to " + var7, var11);
            }
         }

         var16 = this;
      }

      boolean var14 = var16.x.b(a(7962, -5434));
      o var18 = this;
      if (!var3) {
         this.A.disable();
         if (!var14) {
            return;
         }

         var18 = this;
      }

      var18.T.disconnectFromWorld(Component.literal("Larp Auto Tunnel found a base at " + var13));
   }

   private void a(String var1) {
      gw.C(this.V(), a(7942, 4848), new Object[]{var1});
      this.T.player.sendSystemMessage(Component.literal("Larp Auto Tunnel stopped: " + var1));
      com.larpclient.t.i().i(a(7943, -24301), var1, com.larpclient.t.c.m);
      this.A.disable();
      this.y(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class f { public f(Object... args) {} 
    public static java.util.Iterator positions = null;
}
}
