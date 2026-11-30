package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.q6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.entity.TrialSpawnerBlockEntity;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawner;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class m2 implements com.larpclient.loader.f, b.t {
   public static final int b = 64;
   public static final int Z = 256;
   public static final int E = 24;
   public static final int J = 16;
   private final b O = new b(this);
   private com.larpclient.loader.f.c a;
   private final List<com.larpclient.loader.features.q8.mj.b> M = new ArrayList<>();
   private int n;
   private int Q;
   private int R;
   private static  String[] c;
   private static  String[] d;

   private void f(com.larpclient.loader.a.b var1) {
      this.a = (com.larpclient.loader.f.c)var1;
      this.O.c(var1);
   }

   public void enable(com.larpclient.loader.a.b var1) {
      this.f(var1);
      this.O.K();
   }

   public void disable(com.larpclient.loader.a.b var1) {
      this.f(var1);
      this.O.I();
   }

   public void reset(com.larpclient.loader.a.b var1, String var2) {
      this.f(var1);
      this.O.l(var2);
   }

   public void alertsChanged() {
      this.O.a();
   }

   public void unload(com.larpclient.loader.a.b var1, ClientLevel var2, LevelChunk var3) {
      this.f(var1);
      this.O.O(var2, var3);
   }

   public void tick(com.larpclient.loader.a.b var1) {
      this.f(var1);
      this.O.D();
   }

   public void draw(com.larpclient.loader.a.b var1) {
      this.f(var1);
      this.O.d();
   }

   public int size() {
      return this.O.Y();
   }

   public void close() {
      this.O.F();
   }

   public static boolean A(BlockState var0) {
      return var0.is(Blocks.SPAWNER);
   }

   boolean y(BlockState var1) {
      int var2 = __$h.e;
      boolean var10000 = A(var1);
      if (var2 == 0) {
         if (!var10000) {
            var10000 = this.a.trialSpawners();
            if (var2 == 0) {
               if (!var10000) {
                  return false;
               }

               var10000 = var1.is(Blocks.TRIAL_SPAWNER);
            }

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
   public boolean sectionCandidate(LevelChunk var1, int var2) {
      return this.O.Z(var1, var2, this::y);
   }

   @Override
   public void beginScan() {
      this.M.clear();
   }

   @Override
   public void clearEvidence() {
      this.M.clear();
   }

   void I(BlockState var1, int var2) {
      int var3 = __$h.e;
      m2 var10000 = this;
      if (var3 == 0) {
         if (!this.y(var1)) {
            return;
         }

         var10000 = this;
      }

      var10000.O.c(var2);
   }

   @Override
   public void scanBlock(LevelChunk var1, BlockState var2, int var3, int var4, int var5) {
      int var6 = __$h.e;
      m2 var10000 = this;
      if (var6 == 0) {
         if (!this.y(var2)) {
            return;
         }

         this.O.c(var4);
         var10000 = this;
      }

      if (var10000.M.size() < 64) {
         BlockPos var7 = new BlockPos(var1.getPos().getMinBlockX() + var3, var4, var1.getPos().getMinBlockZ() + var5);
         boolean var8 = var2.is(Blocks.TRIAL_SPAWNER);
         String var9 = var8 ? "Trial Spawner" : "Spawner";

         try {
            label63: {
               Entity var11;
               label64: {
                  BlockEntity var10 = var1.getBlockEntity(var7);
                  var11 = null;
                  BlockEntity var16 = var10;
                  if (var6 == 0) {
                     if (var10 instanceof SpawnerBlockEntity var12) {
                        var11 = var12.getSpawner().getOrCreateDisplayEntity(Minecraft.getInstance().level, var7);
                        break label64;
                     }

                     var16 = var10;
                  }

                  if (var6 == 0) {
                     if (!(var16 instanceof TrialSpawnerBlockEntity)) {
                        break label64;
                     }

                     var16 = var10;
                  }

                  TrialSpawnerBlockEntity var13 = (TrialSpawnerBlockEntity)var16;
                  TrialSpawner var14 = var13.getTrialSpawner();
                  var11 = var14.getStateData().getOrCreateDisplayEntity(var14, Minecraft.getInstance().level, var13.getState());
               }

               Entity var17 = var11;
               if (var6 == 0) {
                  if (var11 == null) {
                     break label63;
                  }

                  var17 = var11;
               }

               var9 = var17.getType().getDescription().getString() + (var8 ? " Trial Spawner" : " Spawner");
            }
         } catch (RuntimeException var15) {
            gw.f("BaseFinding", "Spawner mob label unavailable; retaining generic name and exact position", var15);
         }

         this.M.add(new com.larpclient.loader.features.q8.mj.b(var3, var4, var5, var8, var9));
      }
   }

   @Override
   public mj.g evidence() {
      mj.g var1 = this.O.M();
      return new mj.g(0, 0, var1.spawners(), var1.sampleY(), bt.EMPTY, j0.EMPTY, this.M);
   }

   @Override
   public boolean qualifies(mj.g var1) {
      int var2 = __$h.e;
      int var10000 = var1.spawners();
      if (var2 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   @Override
   public String describe(mj.g var1) {
      int var2 = __$h.e;
      String var3 = var1.spawners() == 1 ? "" : "s";
      mj.g var10000 = var1;
      if (var2 == 0) {
         if (!var1.hits().isEmpty()) {
            com.larpclient.loader.features.q8.mj.b var4 = var1.hits().getFirst();
            return var4.name() + " · " + var1.spawners() + " block" + var3 + " · Y:" + var4.y();
         }

         var10000 = var1;
      }

      return var10000.spawners() + " spawner block" + var3 + "; first at Y:" + var1.sampleY();
   }

   @Override
   public o alert(ChunkPos var1, mj.g var2) {
      return o.spawners(var1.getMinBlockX(), var1.getMinBlockZ(), var2);
   }

   @Override
   public void beginDraw() {
      this.n = this.Q = this.R = 0;
   }

   @Override
   public void drawEvidence(ChunkPos var1, mj.g var2, q6 var3, int var4) {
      m2 var21 = null;
      int var10000 = __$h.e;
      Minecraft var6 = Minecraft.getInstance();
      Iterator var7 = var2.hits().iterator();
      int var5 = var10000;

      label101:
      while (var7.hasNext()) {
         com.larpclient.loader.features.q8.mj.b var8 = (com.larpclient.loader.features.q8.mj.b)var7.next();
         if (this.n >= 256) {
            break;
         }

         BlockPos var9;
         label98: {
            var9 = new BlockPos(var1.getMinBlockX() + var8.x(), var8.y(), var1.getMinBlockZ() + var8.z());
            BlockState var10 = var6.level.getBlockState(var9);
            boolean var17 = var8.trial();
            if (var5 == 0) {
               if (var17) {
                  var17 = this.a.trialSpawners();
                  if (var5 == 0) {
                     if (!var17) {
                        continue;
                     }

                     var17 = var10.is(Blocks.TRIAL_SPAWNER);
                  }

                  if (!var17) {
                     continue;
                  }
                  break label98;
               }

               var17 = A(var10);
            }

            if (!var17) {
               continue;
            }
         }

         this.n++;
         Vec3 var11 = Vec3.atCenterOf(var9);
         m2 var19 = this;
         if (var5 == 0) {
            if (this.a.spawnerBoxes()) {
               var3.m(new AABB(var9).inflate(0.03), "Box", var4);
            }

            var19 = this;
         }

         label106: {
            com.larpclient.loader.f.c var20 = var19.a;
            if (var5 == 0) {
               label88: {
                  if (var19.a.spawnerLabels()) {
                     var21 = this;
                     if (var5 != 0) {
                        break label88;
                     }

                     if (this.Q++ < 24) {
                        var3.L(
                           var11.add(0.0, 1.0, 0.0),
                           var8.name()
                              + " · "
                              + Math.round(var11.distanceTo(var6.player.position()))
                              + "m · "
                              + var9.getX()
                              + ", "
                              + var9.getY()
                              + ", "
                              + var9.getZ(),
                           var4
                        );
                     }
                  }

                  var21 = this;
               }

               if (var5 != 0) {
                  break label106;
               }

               var20 = var21.a;
            }

            if (var20.spawnerTracers()) {
               var3.B(var6.gameRenderer.mainCamera().position(), var11, var4);
            }

            var21 = this;
         }

         label108: {
            if (var5 == 0) {
               if (!var21.a.rangeRings()) {
                  break label108;
               }

               var21 = this;
            }

            var10000 = var21.R++;
            if (var5 == 0) {
               if (var10000 >= 16) {
                  break label108;
               }

               var10000 = 0;
            }

            int var12 = var10000;

            while (var12 < 48) {
               double var13 = var12 * Math.PI * 2.0 / 48.0;
               double var15 = (var12 + 1) * Math.PI * 2.0 / 48.0;
               if (var5 != 0) {
                  continue label101;
               }

               var3.B(var11.add(Math.cos(var13) * 16.0, 0.0, Math.sin(var13) * 16.0), var11.add(Math.cos(var15) * 16.0, 0.0, Math.sin(var15) * 16.0), var4);
               var12++;
               if (var5 != 0) {
                  break;
               }
            }
         }

         if (var5 != 0) {
            break;
         }
      }
   }

   @Override
   public int tint() {
      return -943189;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
