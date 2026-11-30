package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.q6;
import com.larpclient.loader.ug;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.phys.AABB;

public final class jr implements ug, b.t {
   private final b H = new b(this);
   private com.larpclient.loader.ug.c g;
   private final ba.w E = new ba.w();
   private final ms R = new ms();
   private ClientLevel b;
   private long P;
   private boolean e;
   private boolean M;
   private final Map<Long, Long> u = new HashMap<>();
   private boolean c;
   private int t;
   private int S;
   private boolean h;
   private boolean f;
   private static  String[] a;
   private static  String[] d;

   private void s(com.larpclient.loader.a.b var1) {
      this.g = (com.larpclient.loader.ug.c)var1;
      this.H.c(var1);
   }

   public void enable(com.larpclient.loader.a.b var1) {
      this.s(var1);
      this.H.K();
   }

   public void disable(com.larpclient.loader.a.b var1) {
      this.s(var1);
      this.H.I();
   }

   public void reset(com.larpclient.loader.a.b var1, String var2) {
      this.s(var1);
      this.H.l(var2);
   }

   public void alertsChanged() {
      this.H.a();
   }

   public int size() {
      return this.H.Y();
   }

   public void close() {
      this.H.F();
   }

   public void unload(com.larpclient.loader.a.b var1, ClientLevel var2, LevelChunk var3) {
      int var10000 = __$h.e;
      this.s(var1);
      int var4 = var10000;
      this.H.O(var2, var3);
      Minecraft var5 = Minecraft.getInstance();
      if (var2 == this.b) {
         this.R.E(var3.getPos().pack());
      }

      if (var5 != null && var4 == 0 && var2 == var5.level) {
         this.u.remove(var3.getPos().pack());
      }
   }

   public void tick(com.larpclient.loader.a.b var1) {
      int var2 = __$h.e;
      jr var10000 = this;
      if (var2 == 0) {
         this.s(var1);
         this.H.D();
         if (!this.y(Minecraft.getInstance().level)) {
            return;
         }

         this.P++;
         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.P % 20L == 0L) {
            this.R.h(this.P);
         }

         var10000 = this;
      }

      if (var2 == 0) {
         if (var10000.P % 200L != 0L) {
            return;
         }

         var10000 = this;
      }

      var10000.w(a(-4187, -32358));
   }

   public void draw(com.larpclient.loader.a.b var1) {
      this.s(var1);
      this.H.d();
   }

   public static AABB a(ChunkPos var0, mj.g var1) {
      int var10000 = __$h.e;
      AABB var3 = var1.base().bounds();
      int var2 = var10000;
      AABB var4 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            return null;
         }

         var4 = var3.move(var0.getMinBlockX(), 0.0, var0.getMinBlockZ());
      }

      return var4.inflate(0.08);
   }

   @Override
   public void drawEvidence(ChunkPos var1, mj.g var2, q6 var3, int var4) {
      if (this.g.baseBoxes()) {
         AABB var5 = a(var1, var2);
         if (var5 != null) {
            var3.m(var5, this.g.baseStyle(), var4);
         }
      }
   }

   boolean J(BlockState var1) {
      return this.Y(var1, 16);
   }

   private boolean Y(BlockState var1, int var2) {
      int var3 = __$h.e;
      BlockState var10000 = var1;
      if (var3 == 0) {
         if (ba.G(var1)) {
            return this.g.honeyClues();
         }

         var10000 = var1;
      }

      ba.f var4 = ba.C(var10000, var2, this.M);
      if (var4 == ba.f.h) {
         return true;
      }

      boolean var5 = this.g.detection().equals(a(-4178, 5308));
      if (var3 == 0) {
         if (!var5) {
            ba.f var6 = var4;
            if (var3 == 0) {
               if (var4 == ba.f.k) {
                  return true;
               }

               var6 = var4;
            }

            if (var6 != ba.f.z) {
               if (this.g.detection().equals(a(-4192, 16149))) {
                  ba.f var7 = var4;
                  if (var3 == 0) {
                     if (var4 == ba.f.G) {
                        return true;
                     }

                     var7 = var4;
                  }

                  if (var7 == ba.f.J) {
                     boolean var8 = this.g.terrainClues();
                     if (var3 != 0) {
                        return var8;
                     }

                     if (var8) {
                        return true;
                     }
                  }
               }

               return false;
            }

            return true;
         }

         var5 = false;
      }

      return var5;
   }

   @Override
   public boolean sectionCandidate(LevelChunk var1, int var2) {
      int var10000 = __$h.e;
      LevelChunkSection var4 = var1.getSections()[var2];
      int var3 = var10000;
      int var5 = var1.getMinY() + var2 * 16 + 15;
      LevelChunkSection var6 = var4;
      if (var3 == 0) {
         if (var4.hasOnlyAir()) {
            return false;
         }

         var6 = var4;
      }

      boolean var7 = var6.maybeHas(var2x -> this.Y(var2x, var5));
      return var3 != 0 ? var7 : var7;
   }

   @Override
   public int minimumY() {
      return Math.min(this.g.minimumScanY(), this.g.maximumScanY());
   }

   @Override
   public int maximumY() {
      return Math.min(60, Math.max(this.g.minimumScanY(), this.g.maximumScanY()));
   }

   @Override
   public void beforeScan() {
      Minecraft var1 = Minecraft.getInstance();
      ChunkPos var2 = var1.player.chunkPosition();
      this.u.keySet().removeIf(var3 -> {
         int var10000 = __$h.e;
         ChunkPos var5 = ChunkPos.unpack(var3);
         int var4 = var10000;
         var10000 = var5.x();
         if (var4 == 0) {
            if (Math.abs((long)var10000 - var2.x()) <= this.H.F()) {
               var10000 = var5.z();
               if (var4 != 0) {
                  return (var10000 != 0);
               }

               if (Math.abs((long)var10000 - var2.z()) <= this.H.F() && var1.level.getChunkSource().getChunkNow(var5.x(), var5.z()) != null) {
                  return false;
               }
            }

            var10000 = 1;
         }

         return (var10000 != 0);
      });
   }

   @Override
   public void beginChunk(LevelChunk var1) {
      int var10000 = __$h.e;
      long var3 = this.u.computeIfAbsent(var1.getPos().pack(), var1x -> this.H.F());
      int var2 = var10000;
      long var5;
      int var10001 = (var5 = this.H.F() - var3 - 200L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      if (var2 == 0) {
         var10001 = var10001 >= 0 ? 1 : 0;
      }

      this.c = (var10001 != 0);
   }

   @Override
   public void beginScan() {
      boolean var3;
      label30: {
         label32: {
            int var10000 = __$h.e;
            this.E.i();
            int var1 = var10000;
            this.c = false;
            Minecraft var2 = Minecraft.getInstance();
            Minecraft var10001 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  break label32;
               }

               var10001 = var2;
            }

            if (var1 == 0) {
               if (var10001.level == null) {
                  break label32;
               }

               var10001 = var2;
            }

            var3 = var10001.level.dimension().equals(Level.END);
            if (var1 != 0) {
               break label30;
            }

            if (var3) {
               var3 = true;
               break label30;
            }
         }

         var3 = false;
      }

      this.M = var3;
      this.T();
   }

   private void T() {
      boolean var2;
      label22: {
         label24: {
            int var10000 = __$h.e;
            this.t = this.minimumY();
            this.S = this.maximumY();
            int var1 = var10000;
            com.larpclient.loader.ug.c var10001 = this.g;
            if (var1 == 0) {
               if (!this.g.detection().equals(a(-4186, 9391))) {
                  break label24;
               }

               var10001 = this.g;
            }

            var2 = var10001.terrainClues();
            if (var1 != 0) {
               break label22;
            }

            if (var2) {
               var2 = true;
               break label22;
            }
         }

         var2 = false;
      }

      this.h = var2;
      this.f = this.g.honeyClues();
   }

   @Override
   public void scanBlock(LevelChunk var1, BlockState var2, int var3, int var4, int var5) {
      this.e(var2, var3, var4, var5);
   }

   void e(BlockState var1, int var2) {
      this.e(var1, 0, var2, 0);
   }

   void e(BlockState var1, int var2, int var3, int var4) {
      jr var9 = null;
      int var5 = __$h.e;
      int var10000 = var3;
      if (var5 == 0) {
         if (var3 < this.t) {
            return;
         }

         var10000 = var3;
      }

      if (var10000 <= this.S) {
         ba.f var6 = this.E.k(var1, var3, this.M);
         ba.f var7 = var6;
         if (var5 == 0) {
            if (var6 == ba.f.n) {
               return;
            }

            var7 = var6;
         }

         label46: {
            label45:
            if (var7 == ba.f.h) {
               label59: {
                  boolean var8 = ba.G(var1);
                  if (var5 == 0) {
                     if (!var8) {
                        break label45;
                     }

                     var9 = this;
                     if (var5 != 0) {
                        break label59;
                     }

                     var8 = this.f;
                  }

                  if (!var8) {
                     return;
                  }

                  var9 = this;
               }

               if (var5 != 0) {
                  break label46;
               }

               if (!var9.c) {
                  return;
               }
            }

            var9 = this;
         }

         var9.E.H(var6, var1, var2, var3, var4, this.M, this.h);
      }
   }

   @Override
   public mj.g evidence() {
      bt var1 = this.E.b(this.g.detection(), this.g.minimumStorage(), this.g.minimumUtilities(), this.g.minimumEnderChests());
      return new mj.g(0, 0, 0, var1.sampleY(), var1);
   }

   @Override
   public boolean qualifies(mj.g var1) {
      return var1.base().qualifies(this.g.detection(), this.g.minimumStorage(), this.g.minimumUtilities(), this.g.minimumEnderChests());
   }

   @Override
   public String describe(mj.g var1) {
      return var1.base().describe();
   }

   @Override
   public o alert(ChunkPos var1, mj.g var2) {
      return o.base(var1.getMinBlockX(), var1.getMinBlockZ(), var2.base());
   }

   @Override
   public int tint() {
      return -6629451;
   }

   @Override
   public void clearEvidence() {
      int var10000 = __$h.e;
      this.E.i();
      this.u.clear();
      int var1 = var10000;
      this.c = false;
      if (var1 == 0) {
         this.T();
         if (this.b != null) {
            this.w(a(-4180, -20497));
         }

         this.r();
      }
   }

   public void diagnosticChanged(com.larpclient.loader.ug.c var1) {
      int var2 = __$h.e;
      jr var10000 = this;
      if (var2 == 0) {
         this.s(var1);
         if (this.b != null) {
            this.w(a(-4177, 7708));
         }

         var10000 = this;
      }

      var10000.r();
   }

   public boolean diagnosticPaused() {
      return this.e;
   }

   public int diagnosticObservations() {
      return this.R.O().tracked();
   }

   private void r() {
      this.R.i();
      this.b = null;
      this.P = 0L;
      this.e = false;
   }

   private boolean y(ClientLevel var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      boolean var4 = this.g.visibilityDiagnostic();
      if (var2 == 0) {
         if (var4) {
            if (var2 != 0) {
               return this.e;
            }

            if (!this.e) {
               var4 = this.g.runtimeActive();
               if (var2 != 0) {
                  return var4;
               }

               if (var4) {
                  var4 = this.g.inGame();
                  if (var2 != 0) {
                     return var4;
                  }

                  label50:
                  if (var4) {
                     Minecraft var5 = var3;
                     if (var2 == 0) {
                        if (var3.level != var1) {
                           break label50;
                        }

                        var5 = var3;
                     }

                     var4 = var5.isSameThread();
                     if (var2 != 0) {
                        return var4;
                     }

                     if (var4) {
                        jr var6 = this;
                        if (var2 == 0) {
                           if (this.b == var1) {
                              return true;
                           }

                           var6 = this;
                        }

                        if (var2 == 0) {
                           if (var6.b != null) {
                              this.w(a(-4188, 7207));
                           }

                           this.r();
                           var6 = this;
                        }

                        var6.b = var1;
                        gw.C(a(-4182, -23796), a(-4190, -32137), new Object[0]);
                        return true;
                     }
                  }
               }
            }
         }

         var4 = false;
      }

      return var4;
   }

   private boolean p(BlockPos var1) {
      int var2 = __$h.e;
      int var10000 = var1.getY();
      if (var2 == 0) {
         if (var10000 >= this.minimumY()) {
            var10000 = var1.getY();
            if (var2 != 0) {
               return (var10000 != 0);
            }

            if (var10000 <= this.maximumY()) {
               ChunkPos var3 = Minecraft.getInstance().player.chunkPosition();
               long var4 = var1.getX() >> 4;
               int var10001 = var3.x();
               if (var2 == 0) {
                  if (Math.abs(var4 - var10001) > this.H.F()) {
                     return false;
                  }

                  var10000 = var1.getZ() >> 4;
                  if (var2 != 0) {
                     return (var10000 != 0);
                  }

                  var4 = Math.abs((long)var10000 - var3.z());
                  var10001 = this.H.F();
               }

               if (var4 <= var10001) {
                  return true;
               }

               return false;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public static boolean T(BlockState var0, int var1, boolean var2) {
      int var3;
      label24: {
         int var10000 = __$h.e;
         ba.f var4 = ba.C(var0, var1, var2);
         var3 = var10000;
         ba.f var5 = var4;
         if (var3 == 0) {
            if (var4 == ba.f.n) {
               break label24;
            }

            var5 = var4;
         }

         if (var5 != ba.f.J) {
            return true;
         }
      }

      boolean var6 = var0.is(Blocks.SPAWNER);
      return var3 != 0 ? var6 : var6;
   }

   public static boolean l(BlockState var0) {
      int var1 = __$h.e;
      boolean var10000 = var0.is(Blocks.DEEPSLATE);
      if (var1 == 0) {
         if (!var10000) {
            var10000 = var0.is(Blocks.STONE);
            if (var1 != 0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0.is(Blocks.NETHERRACK);
               if (var1 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var0.is(Blocks.END_STONE);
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

   private void y(BlockPos var1, BlockState var2, com.larpclient.loader.features.q8.ms.z var3) {
      int var4 = __$h.e;
      jr var10000 = this;
      if (var4 == 0) {
         if (!this.p(var1)) {
            return;
         }

         var10000 = this;
      }

      if (var4 == 0) {
         if (!var10000.R.a(this.P)) {
            this.R.P(var3, 1L);
            return;
         }

         var10000 = this;
      }

      var10000.R
         .V(
            var1.asLong(),
            ChunkPos.pack(var1.getX() >> 4, var1.getZ() >> 4),
            var2.toString(),
            T(var2, var1.getY(), this.b.dimension().equals(Level.END)),
            l(var2),
            var3,
            this.P
         );
   }

   public void observeChunk(com.larpclient.loader.ug.c var1, ClientLevel var2, LevelChunk var3) {
      int var10000 = __$h.e;
      this.s(var1);
      int var4 = var10000;

      try {
         if (this.y(var2)) {
            ChunkPos var5 = Minecraft.getInstance().player.chunkPosition();
            ChunkPos var6 = var3.getPos();
            long var14 = (long)var6.x() - var5.x();
            if (var4 == 0) {
               if (Math.abs(var14) > this.H.F()) {
                  return;
               }

               var14 = Math.abs((long)var6.z() - var5.z());
            }

            if (var14 <= this.H.F()) {
               this.R.w();

               for (long var8 : this.R.r(var6.pack())) {
                  BlockPos var10 = BlockPos.of(var8);
                  this.y(var10, var3.getBlockState(var10), com.larpclient.loader.features.q8.ms.z.a);
                  if (var4 != 0) {
                     return;
                  }

                  if (var4 != 0) {
                     break;
                  }
               }

               int var12 = 0;

               for (BlockEntity var9 : var3.getBlockEntities().values()) {
                  if (var4 != 0) {
                     return;
                  }

                  if (var4 == 0) {
                     if (var12 == 256) {
                        this.R.P(com.larpclient.loader.features.q8.ms.z.a, var3.getBlockEntities().size() - var12);
                        if (var4 == 0) {
                           return;
                        }
                     }

                     var12++;
                  }

                  if (!var9.isRemoved()) {
                     this.y(var9.getBlockPos(), var9.getBlockState(), com.larpclient.loader.features.q8.ms.z.a);
                  }

                  if (var4 != 0) {
                     return;
                  }
               }
            }
         }
      } catch (RuntimeException var11) {
         this.p(var11);
      }
   }

   public void observeServerUpdate(com.larpclient.loader.ug.c var1, ClientLevel var2, BlockPos var3, BlockState var4) {
      this.s(var1);

      try {
         if (!this.y(var2)) {
            return;
         }

         if (var2.getChunkSource().getChunkNow(var3.getX() >> 4, var3.getZ() >> 4) == null) {
            return;
         }

         this.y(var3, var4, com.larpclient.loader.features.q8.ms.z.c);
      } catch (RuntimeException var6) {
         this.p(var6);
      }
   }

   private void p(RuntimeException var1) {
      this.e = true;
      gw.f(a(-4189, -20547), a(-4179, 14675), var1);
   }

   private void w(String var1) {
      int var10000 = __$h.e;
      gw.C(a(-4182, -23796), a(-4191, -26658), new Object[]{var1, this.R.O()});
      Iterator var3 = this.R.o(8).iterator();
      int var2 = var10000;

      while (var3.hasNext()) {
         com.larpclient.loader.features.q8.ms.b var4 = (com.larpclient.loader.features.q8.ms.b)var3.next();
         BlockPos var5 = BlockPos.of(var4.position());
         gw.C(
            a(-4182, -23796),
            a(-4185, 21074),
            new Object[]{var5.getX(), var5.getY(), var5.getZ(), var4.source(), var4.tick(), var4.before(), var4.after(), var4.transition()}
         );
         if (var2 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
