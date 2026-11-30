package com.larpclient.loader.features.q8;

import com.larpclient.pe;
import com.larpclient.pu;
import com.larpclient.q6;
import com.larpclient.loader.n_;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.Vec3;

public final class m6 implements n_, b.t {
   private final b l = new b(this);
   private com.larpclient.loader.n_.r R;
   private j0 e = j0.EMPTY;
   private List<com.larpclient.loader.features.q8.jb.u> A = List.of();
   private final Set<Long> o = new HashSet<>();
   private pu P;
   private int r;
   private LevelChunk u;
   private static  String a;

   private void b(com.larpclient.loader.a.b var1) {
      this.R = (com.larpclient.loader.n_.r)var1;
      this.l.c(var1);
   }

   public void enable(com.larpclient.loader.a.b var1) {
      this.b(var1);
      this.l.K();
   }

   public void disable(com.larpclient.loader.a.b var1) {
      this.b(var1);
      this.l.I();
   }

   public void reset(com.larpclient.loader.a.b var1, String var2) {
      this.b(var1);
      this.l.l(var2);
   }

   public void alertsChanged() {
      this.l.a();
   }

   public void unload(com.larpclient.loader.a.b var1, ClientLevel var2, LevelChunk var3) {
      this.b(var1);
      this.l.O(var2, var3);
   }

   public void tick(com.larpclient.loader.a.b var1) {
      this.b(var1);
      this.l.D();
   }

   public void draw(com.larpclient.loader.a.b var1) {
      this.b(var1);
      this.l.d();
   }

   public int size() {
      return this.l.Y();
   }

   public void close() {
      this.l.F();
   }

   public static boolean K(BlockState var0) {
      int var1 = __$h.e;
      boolean var10000 = var0.is(Blocks.AMETHYST_CLUSTER);
      if (var1 == 0) {
         if (!var10000) {
            var10000 = var0.is(Blocks.SMALL_AMETHYST_BUD);
            if (var1 != 0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0.is(Blocks.MEDIUM_AMETHYST_BUD);
               if (var1 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var0.is(Blocks.LARGE_AMETHYST_BUD);
                  if (var1 != 0) {
                     return var10000;
                  }

                  if (!var10000) {
                     return false;
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean h(com.larpclient.loader.features.q8.jo.h var1) {
      return switch (((com.larpclient.loader.features.q8.m6)null).e.A[var1.ordinal()]) {
         case 1 -> this.R.kelp();
         case 2 -> this.R.bamboo();
         case 3 -> this.R.berries();
         case 4 -> this.R.vines();
         case 5 -> this.R.dripstone();
         default -> throw new MatchException(null, null);
      };
   }

   boolean i(BlockState var1) {
      int var2 = __$h.e;
      boolean var10000 = K(var1);
      if (var2 == 0) {
         if (!var10000) {
            var10000 = jo.O(var1);
            if (var2 != 0) {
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

   @Override
   public int minimumY() {
      return Math.min(this.R.minimumScanY(), this.R.maximumScanY());
   }

   @Override
   public int maximumY() {
      return Math.min(60, Math.max(this.R.minimumScanY(), this.R.maximumScanY()));
   }

   @Override
   public void beginScan() {
      this.e = j0.EMPTY;
      this.r = Integer.MIN_VALUE;
   }

   @Override
   public void clearEvidence() {
      this.beginScan();
      this.A = List.of();
      this.o.clear();
      this.P = null;
      this.u = null;
   }

   @Override
   public void beforeScan() {
      int var10000 = __$h.e;
      this.P = pe.a(Minecraft.getInstance().level);
      int var1 = var10000;

      for (long var3 : this.P.Q()) {
         this.l.v(var3);
         if (var1 != 0) {
            break;
         }
      }
   }

   @Override
   public boolean sectionCandidate(LevelChunk var1, int var2) {
      int var10000 = __$h.e;
      ChunkPos var4 = var1.getPos();
      int var3 = var10000;
      boolean var5 = this.l.Z(var1, var2, this::i);
      if (var3 == 0) {
         if (!var5) {
            m6 var6 = this;
            if (var3 == 0) {
               if (!this.R.amethystLight()) {
                  return false;
               }

               var6 = this;
            }

            if (var3 == 0) {
               if (var6.P == null) {
                  return false;
               }

               var6 = this;
            }

            var5 = var6.P.D(var4.x(), (var1.getMinY() >> 4) + var2, var4.z());
            if (var3 != 0) {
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

   @Override
   public void beginChunk(LevelChunk var1) {
      this.u = var1;
   }

   void e(BlockState var1, int var2) {
      int var10000 = 0;
      BlockState var4;
      label40: {
         int var3;
         label41: {
            var3 = __$h.e;
            var10000 = var2;
            m6 var10001 = this;
            if (var3 == 0) {
               if (var2 < this.minimumY()) {
                  return;
               }

               var10000 = var2;
               if (var3 != 0) {
                  break label41;
               }

               var10001 = this;
            }

            if (var10000 > var10001.maximumY()) {
               return;
            }

            var4 = var1;
            if (var3 != 0) {
               break label40;
            }

            var10000 = (var1.is(Blocks.AMETHYST_CLUSTER) ? 1 : 0);
         }

         if (var10000 != 0) {
            this.l.L(var2);
            if (var3 == 0) {
               return;
            }
         }

         var4 = var1;
      }

      if (K(var4)) {
         this.l.v();
      }
   }

   private BlockState m(BlockPos var1) {
      int var2 = __$h.e;
      BlockPos var10000 = var1;
      if (var2 == 0) {
         if (var1.getY() < this.minimumY()) {
            return Blocks.AIR.defaultBlockState();
         }

         var10000 = var1;
      }

      if (var10000.getY() <= this.maximumY()) {
         LevelChunk var4 = this.u;
         if (var2 == 0) {
            label35:
            if (this.u != null) {
               int var5 = var1.getX();
               int var10001 = 4;
               if (var2 == 0) {
                  if (var5 >> 4 != this.u.getPos().x()) {
                     break label35;
                  }

                  var5 = var1.getZ() >> 4;
                  var10001 = this.u.getPos().z();
               }

               if (var5 == var10001) {
                  return this.u.getBlockState(var1);
               }
            }

            var4 = Minecraft.getInstance().level.getChunkSource().getChunkNow(var1.getX() >> 4, var1.getZ() >> 4);
         }

         LevelChunk var3 = var4;
         LevelChunk var6 = var3;
         if (var2 == 0) {
            if (var3 == null) {
               return Blocks.AIR.defaultBlockState();
            }

            var6 = var3;
         }

         return var6.getBlockState(var1);
      } else {
         return Blocks.AIR.defaultBlockState();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void scanBlock(LevelChunk var1, BlockState var2, int var3, int var4, int var5) {
      BlockState var11 = null;
      BlockState var13 = null;
      int var6 = __$h.e;
      int var10000 = var4;
      if (var6 == 0) {
         if (var4 < this.minimumY()) {
            return;
         }

         var10000 = var4;
      }

      if (var6 == 0) {
         if (var10000 > this.maximumY()) {
            return;
         }

         this.e(var2, var4);
         var10000 = (this.R.amethystLight() ? 1 : 0);
      }

      int var7;
      label133: {
         var7 = var10000;
         var10000 = (jo.O(var2) ? 1 : 0);
         if (var6 == 0) {
            if (var10000 != 0) {
               break label133;
            }

            var10000 = var7;
         }

         if (var6 == 0) {
            if (var10000 == 0) {
               return;
            }

            var10000 = this.e.light();
         }

         label134: {
            if (var6 == 0) {
               if (var10000 >= 16) {
                  return;
               }

               var11 = var2;
               if (var6 != 0) {
                  break label134;
               }

               var10000 = (var2.isAir() ? 1 : 0);
            }

            if (var10000 != 0) {
               break label133;
            }

            var11 = var2;
         }

         if (!var11.is(Blocks.AMETHYST_CLUSTER)) {
            return;
         }
      }

      BlockPos var8;
      label136: {
         var8 = new BlockPos(var1.getPos().getMinBlockX() + var3, var4, var1.getPos().getMinBlockZ() + var5);
         var10000 = var7;
         label93:
         if (var6 == 0) {
            label91: {
               if (var7 != 0) {
                  var10000 = this.e.light();
                  if (var6 != 0) {
                     break label93;
                  }

                  label88:
                  if (var10000 < 16 && this.P != null) {
                     var13 = var2;
                     if (var6 == 0) {
                        if (!var2.isAir()) {
                           var13 = var2;
                           if (var6 != 0) {
                              break label91;
                           }

                           if (!var2.is(Blocks.AMETHYST_CLUSTER)) {
                              break label88;
                           }
                        }

                        var13 = var2;
                     }

                     if (var6 != 0) {
                        break label91;
                     }

                     if (jo.m(var13, this.P.d(var8.getX(), var4, var8.getZ()), var8, this::m)) {
                        this.e = this.e.plus(new j0(1, 0, 0, 0, 0, 0));
                        this.r = var4;
                     }
                  }
               }

               var13 = var2;
            }

            if (var6 != 0) {
               break label136;
            }

            var10000 = (jo.O(var13) ? 1 : 0);
         }

         if (var10000 == 0) {
            return;
         }

         var13 = var2;
      }

      com.larpclient.loader.features.q8.jo.h var9 = jo.I(var13, var8, this::m);
      if (var9 != null) {
         m6 var14 = this;
         if (var6 == 0) {
            if (!this.h(var9)) {
               return;
            }

            var14 = this;
         }
         var14.e = this.e.plus(switch (((com.larpclient.loader.features.q8.m6)null).e.A[var9.ordinal()]) {
            case 1 -> new j0(0, 1, 0, 0, 0, 0);
            case 2 -> new j0(0, 0, 1, 0, 0, 0);
            case 3 -> new j0(0, 0, 0, 1, 0, 0);
            case 4 -> new j0(0, 0, 0, 0, 1, 0);
            case 5 -> new j0(0, 0, 0, 0, 0, 1);
            default -> throw new MatchException(null, null);
         });
         this.r = var4;
      }
   }

   @Override
   public mj.g evidence() {
      mj.g var1 = this.l.M();
      return new mj.g(var1.mature(), var1.buds(), 0, this.r == Integer.MIN_VALUE ? var1.sampleY() : this.r, bt.EMPTY, this.e, List.of());
   }

   @Override
   public boolean qualifies(mj.g var1) {
      int var2 = __$h.e;
      int var10000 = (var1.matureAmethyst(this.R.minimumMatureClusters(), this.R.minimumMaturePercent()) ? 1 : 0);
      if (var2 == 0) {
         if ((var10000 == 0)) {
            var10000 = var1.sus().score();
            if (var2 != 0) {
               return (var10000 != 0);
            }

            if (var10000 < this.g()) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private int g() {
      return this.R.sensitivity() * 5;
   }

   @Override
   public int zoneRadius() {
      int var1 = __$h.e;
      com.larpclient.loader.n_.r var10000 = this.R;
      if (var1 == 0) {
         if (!this.R.smartMode()) {
            return 0;
         }

         var10000 = this.R;
      }

      return var10000.mergeRadius();
   }

   @Override
   public void afterScan() {
      int var10000 = __$h.e;
      Map var2 = this.l.Y().u();
      int var1 = var10000;
      HashSet var3 = new HashSet();
      var2.forEach((var2x, var3x) -> {
         int var4x = __$h.e;
         if (var4x == 0 && (var3x.sus().score() > 0 || var4x == 0 && this.qualifies(var3x))) {
            var3.add(var2x);
         }
      });
      ArrayList var4 = new ArrayList();
      Iterator var5 = jb.Q(var3, this.zoneRadius()).iterator();

      label76:
      while (true) {
         Iterator var15 = var5;

         label73:
         while (var15.hasNext()) {
            com.larpclient.loader.features.q8.jb.u var6 = (com.larpclient.loader.features.q8.jb.u)var5.next();
            j0 var7 = j0.EMPTY;
            if (var1 != 0) {
               return;
            }

            int var8 = 0;
            Iterator var9 = var6.members().iterator();

            label70: {
               label69: {
                  int var10001;
                  while (true) {
                     if (var9.hasNext()) {
                        long var10 = (Long)var9.next();
                        mj.g var12 = (mj.g)var2.get(var10);
                        var7 = var7.plus(var12.sus());
                        var10000 = var8;
                        var10001 = (this.qualifies(var12) ? 1 : 0);
                        if (var1 != 0) {
                           break;
                        }

                        var8 |= var10001;
                        if (var1 == 0) {
                           continue;
                        }
                     }

                     var10000 = var8;
                     if (var1 != 0) {
                        break label70;
                     }

                     if (var8 != 0) {
                        break label69;
                     }

                     var10000 = var7.score();
                     if (var1 != 0) {
                        break label70;
                     }

                     var10001 = this.g();
                     break;
                  }

                  if (var10000 < var10001) {
                     var10000 = 0;
                     break label70;
                  }
               }

               var10000 = 1;
            }

            int var13 = var10000;
            Iterator var14 = var6.members().iterator();

            while (var14.hasNext()) {
               var15 = var14;
               if (var1 != 0) {
                  continue label73;
               }

               long var11 = (Long)var14.next();
               this.l.d(var11, (mj.g)var2.get(var11), (var13 != 0));
               if (var1 != 0) {
                  break;
               }
            }

            if (var1 == 0 && var13 != 0) {
               var4.add(var6);
            }

            if (var1 == 0) {
               continue label76;
            }
            break;
         }

         this.A = List.copyOf(var4);
         return;
      }
   }

   @Override
   public void beginDraw() {
      this.o.clear();
   }

   @Override
   public void drawEvidence(ChunkPos var1, mj.g var2, q6 var3, int var4) {
      int var5 = __$h.e;
      m6 var10000 = this;
      if (var5 == 0) {
         if (!this.R.smartMode()) {
            return;
         }

         var10000 = this;
      }

      if (var5 == 0) {
         if (!var10000.R.centroidMarker()) {
            return;
         }

         var10000 = this;
      }

      for (com.larpclient.loader.features.q8.jb.u var7 : var10000.A) {
         label55: {
            Object var10 = var7;
            if (var5 == 0) {
               if (!var7.members().contains(var1.pack())) {
                  break label55;
               }

               var10 = var7.members().stream().min(Long::compare).orElseThrow();
            }

            long var8 = (Long)var10;
            Set var11 = this.o;
            if (var5 == 0) {
               if (this.o.size() >= 24) {
                  break;
               }

               var11 = this.o;
            }

            if (!var11.add(var8)) {
               break;
            }

            var3.L(new Vec3(var7.x(), var2.sampleY() + 2, var7.z()), "Possible activity · " + var7.members().size() + " chunks", var4);
            if (var5 == 0) {
               break;
            }
         }

         if (var5 != 0) {
            break;
         }
      }
   }

   @Override
   public String describe(mj.g var1) {
      int var2 = __$h.e;
      mj.g var10000 = var1;
      if (var2 == 0) {
         if (var1.sus().score() > 0) {
            return var1.sus().describe();
         }

         var10000 = var1;
      }

      return var10000.mature() + " mature, " + var1.buds() + " buds (" + var1.maturePercent() + "% mature)";
   }

   @Override
   public o alert(ChunkPos var1, mj.g var2) {
      return com.larpclient.loader.features.q8.o.chunk(a, this.describe(var2), var1.getMinBlockX(), var1.getMinBlockZ());
   }

   @Override
   public int tint() {
      return -3498764;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
