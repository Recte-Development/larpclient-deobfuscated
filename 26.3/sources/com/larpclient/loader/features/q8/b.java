package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.q6;
import com.larpclient.qb;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

final class b {
   private final b.t o;
   private com.larpclient.loader.a.b h;
   private final qb<LevelChunk> U = new qb();
   private final mj N = new mj();
   private final ArrayDeque<com.larpclient.loader.features.q8.b.e> r = new ArrayDeque<>();
   private List<b.w> j = List.of();
   private final Map<Long, Long> D = new HashMap<>();
   private ClientLevel m;
   private long L;
   private int F;
   private int T;
   private int G;
   private int M;
   private int E;
   private final com.larpclient.qb.g<LevelChunk> S = new com.larpclient.qb.g<LevelChunk>() {
      public LevelChunk loaded(int var1, int var2) {
         return b.this.m.getChunkSource().getChunkNow(var1, var2);
      }

      public boolean due(int var1, int var2) {
         return b.this.N.A(ChunkPos.pack(var1, var2), b.this.L, b.this.h.rescanSeconds() * 20L);
      }

      public int A(LevelChunk var1) {
         return var1.getSections().length;
      }

      public void begin() {
         b.this.F = b.this.T = b.this.G = 0;
         b.this.M = Integer.MIN_VALUE;
         b.this.o.beginScan();
      }

      public void J(LevelChunk var1) {
         this.begin();
         b.this.o.beginChunk(var1);
      }

      public boolean u(LevelChunk var1, int var2) {
         int var10000 = __$h.e;
         int var4 = var1.getMinY() + var2 * 16;
         int var3 = var10000;
         var10000 = var4;
         if (var3 == 0) {
            if (var4 + 15L < b.this.o.minimumY()) {
               return false;
            }

            var10000 = var4;
         }

         if (var3 == 0) {
            if (var10000 > b.this.o.maximumY()) {
               return false;
            }

            var10000 = (b.this.o.sectionCandidate(var1, var2) ? 1 : 0);
         }

         return (boolean)(var3 != 0 ? (var10000 != 0) : var10000 != 0);
      }

      public void T(LevelChunk var1, int var2) {
         int var10000 = __$h.e;
         int var4 = var1.getMinY() + var2 * 16;
         int var3 = var10000;
         LevelChunkSection var5 = var1.getSections()[var2];
         int var6 = (int)Math.min(15L, (long)b.this.o.maximumY() - var4);
         int var7 = (int)Math.max(0L, (long)b.this.o.minimumY() - var4);
         int var8 = var7;

         while (var8 <= var6) {
            int var9 = 0;

            while (true) {
               if (var9 < 16) {
                  if (var3 != 0) {
                     break;
                  }

                  int var10 = 0;

                  label35: {
                     while (var10 < 16) {
                        b.this.o.scanBlock(var1, var5.getBlockState(var9, var8, var10), var9, var4 + var8, var10);
                        if (var3 != 0) {
                           break label35;
                        }

                        var10++;
                        if (var3 != 0) {
                           break;
                        }
                     }

                     var9++;
                  }

                  if (var3 == 0) {
                     continue;
                  }
               }

               var8++;
               break;
            }

            if (var3 != 0) {
               break;
            }
         }
      }

      public void finish(int var1, int var2) {
         int var10000 = __$h.e;
         mj.g var4 = b.this.o.evidence();
         int var3 = var10000;
         long var5 = ChunkPos.pack(var1, var2);
         if (var3 == 0) {
            if (!b.this.N.U(var5, var4, b.this.o.qualifies(var4), b.this.L)) {
               return;
            }

            b.this.t(var5, var4);
         }
      }
   };
   private static  String[] a;
   private static  String[] b;

   b(b.t var1) {
      this.o = var1;
   }

   void c(com.larpclient.loader.a.b var1) {
      this.h = var1;
   }

   com.larpclient.loader.a.b E() {
      return this.h;
   }

   mj Y() {
      return this.N;
   }

   long F() {
      return this.L;
   }

   int F$I() {
      return (int)this.h.radius();
   }

   int Y$I() {
      return this.N.Z();
   }

   void v(long var1) {
      ChunkPos var3 = ChunkPos.unpack(var1);
      this.U.Y(var3.x(), var3.z());
      this.N.S(var1);
   }

   void d(long var1, mj.g var3, boolean var4) {
      int var5 = __$h.e;
      b var10000 = this;
      if (var5 == 0) {
         if (!this.N.D(var1, var3, var4, this.L)) {
            return;
         }

         var10000 = this;
      }

      var10000.t(var1, var3);
   }

   boolean Z(LevelChunk var1, int var2, Predicate<BlockState> var3) {
      int var10000 = __$h.e;
      LevelChunkSection var5 = var1.getSections()[var2];
      int var4 = var10000;
      LevelChunkSection var6 = var5;
      if (var4 == 0) {
         if (var5.hasOnlyAir()) {
            return false;
         }

         var6 = var5;
      }

      boolean var7 = var6.maybeHas(var3);
      return var4 != 0 ? var7 : var7;
   }

   mj.g M() {
      return new mj.g(this.F, this.T, this.G, this.M);
   }

   void L(int var1) {
      int var2 = __$h.e;
      b var10000 = this;
      int var10001 = this.F + 1;
      if (var2 == 0) {
         this.F = var10001;
         if (this.M != Integer.MIN_VALUE) {
            return;
         }

         var10000 = this;
         var10001 = var1;
      }

      var10000.M = var10001;
   }

   void v() {
      this.T++;
   }

   void c(int var1) {
      int var2 = __$h.e;
      b var10000 = this;
      int var10001 = this.G + 1;
      if (var2 == 0) {
         this.G = var10001;
         if (this.M != Integer.MIN_VALUE) {
            return;
         }

         var10000 = this;
         var10001 = var1;
      }

      var10000.M = var10001;
   }

   void l(String var1) {
      b var10000;
      label23: {
         label22: {
            label25: {
               int var2 = __$h.e;
               var10000 = this;
               if (var2 == 0) {
                  if (this.N.l() > 0) {
                     break label25;
                  }

                  var10000 = this;
               }

               if (var2 != 0) {
                  break label23;
               }

               if (var10000.r.isEmpty()) {
                  break label22;
               }
            }

            gw.a(a(-10464, -26663), a(-10458, 10763), new Object[]{this.h.name(), var1, this.N.Z()});
         }

         this.U.i();
         this.o.clearEvidence();
         this.N.F();
         this.r.clear();
         this.D.clear();
         this.h.dismissAlerts();
         this.j = List.of();
         this.E = 0;
         var10000 = this;
      }

      var10000.L = 0L;
   }

   void K() {
      this.l(a(-10459, -21214));
      this.m = Minecraft.getInstance().level;
   }

   void I() {
      this.l(a(-10463, 19064));
      this.m = null;
   }

   void F$V() {
      int var1 = __$h.e;
      b var10000 = this;
      if (var1 == 0) {
         if (this.h != null) {
            this.I();
            return;
         }

         this.U.i();
         this.N.F();
         this.r.clear();
         this.D.clear();
         this.j = List.of();
         this.E = 0;
         this.L = 0L;
         var10000 = this;
      }

      var10000.m = null;
   }

   void a() {
      this.r.clear();
      this.E = 0;
   }

   void O(ClientLevel var1, LevelChunk var2) {
      if (var1 == this.m) {
         ChunkPos var3 = var2.getPos();
         this.N.F(var3.pack());
         this.U.Y(var3.x(), var3.z());
         this.r.removeIf(var1x -> {
            int var2x = __$h.e;
            long var3x;
            int var10000 = (var3x = var1x.key() - var3.pack()) == 0L ? 0 : (var3x < 0L ? -1 : 1);
            if (var2x == 0) {
               var10000 = ((var10000 == 0) ? 1 : 0);
            }

            return (var10000 != 0);
         });
      }
   }

   private void t(long var1, mj.g var3) {
      int var10001 = __$h.e;
      ChunkPos var5 = ChunkPos.unpack(var1);
      int var4 = var10001;
      gw.a(a(-10461, 4651), a(-10460, -15775), new Object[]{this.h.name(), var5.x(), var5.z(), this.o.describe(var3)});
      b var10000 = this;
      if (var4 == 0) {
         if (!this.h.notifications()) {
            return;
         }

         var10000 = this;
      }

      if (var4 == 0) {
         if (var10000.r.size() < 64) {
            this.r.addLast(new com.larpclient.loader.features.q8.b.e(var1, var3));
            if (var4 == 0) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.E++;
   }

   void D() {
      int var1 = __$h.e;
      Minecraft var2 = Minecraft.getInstance();
      if (var1 == 0) {
         if (this.m != var2.level) {
            this.l(a(-10462, 21396));
            this.m = var2.level;
         }

         this.L++;
         this.D.values().removeIf(var1x -> {
            int var2x = __$h.e;
            long var3x;
            int var10000x = (var3x = this.L - var1x - 1200L) == 0L ? 0 : (var3x < 0L ? -1 : 1);
            if (var2x == 0) {
               var10000x = var10000x >= 0 ? 1 : 0;
            }

            return (var10000x != 0);
         });
      }

      ChunkPos var3 = var2.player.chunkPosition();
      int var4 = this.F();
      int var5 = var3.x();
      int var6 = var3.z();
      this.N.I(var4x -> {
         int var10000x = __$h.e;
         int var7x = ChunkPos.getX(var4x);
         int var6x = var10000x;
         int var8x = ChunkPos.getZ(var4x);
         long var9x = Math.abs((long)var7x - var5);
         int var10001 = var4;
         if (var6x == 0) {
            if (var9x > var4) {
               return false;
            }

            var9x = Math.abs((long)var8x - var6);
            var10001 = var4;
         }

         return var9x <= var10001 && this.m.getChunkSource().getChunkNow(var7x, var8x) != null;
      }, this.L);
      this.o.beforeScan();
      this.U.R(this.S, var5, var6, var4, this.h.sectionsPerTick());
      this.o.afterScan();
      Map var7 = this.N.o();
      ArrayList var8 = new ArrayList(var7.size());
      Iterator var9 = var7.entrySet().iterator();

      while (true) {
         if (var9.hasNext()) {
            Entry var10 = (Entry)var9.next();
            if (var1 != 0) {
               break;
            }

            var8.add(new b.w((Long)var10.getKey(), (mj.g)var10.getValue(), y((Long)var10.getKey())));
            if (var1 == 0) {
               continue;
            }
         }

         var8.sort(Comparator.comparingDouble(var0 -> var0.i));
         break;
      }

      int var11 = Math.min(var8.size(), this.h.markerLimit());
      this.j = var11 == var8.size() ? var8 : List.copyOf(var8.subList(0, var11));
      b var10000 = this;
      if (var1 == 0) {
         if (this.L % 20L != 0L) {
            return;
         }

         var10000 = this;
      }

      var10000.Y$V();
   }

   private static double y(long var0) {
      LocalPlayer var2 = Minecraft.getInstance().player;
      double var3 = ChunkPos.getX(var0) * 16 + 8.0 - var2.getX();
      double var5 = ChunkPos.getZ(var0) * 16 + 8.0 - var2.getZ();
      return var3 * var3 + var5 * var5;
   }

   private void Y$V() {
      int var1 = __$h.e;
      if (this.h.notifications()) {
         Minecraft var2 = Minecraft.getInstance();
         Map var3 = this.N.O();

         while (true) {
            if (this.r.isEmpty()) {
               b var16 = this;
               if (var1 == 0) {
                  if (this.E <= 0) {
                     break;
                  }

                  this.h.alert(this.E + " additional discoveries; see chunk markers");
                  var16 = this;
               }

               var16.E = 0;
               break;
            }

            if (var1 != 0) {
               break;
            }

            com.larpclient.loader.features.q8.b.e var4 = this.r.removeFirst();
            if (var3.containsKey(var4.key())) {
               ChunkPos var5;
               com.larpclient.loader.features.q8.jb.u var6;
               byte var7;
               label84: {
                  var5 = ChunkPos.unpack(var4.key());
                  var6 = jb.Q(var3.keySet(), this.o.zoneRadius()).stream().filter(var1x -> var1x.members().contains(var4.key())).findFirst().orElseThrow();
                  this.r.removeIf(var1x -> var6.members().contains(var1x.key()));
                  var7 = var6.members().stream().anyMatch(this.D::containsKey);
                  b var10000 = this;
                  if (var1 == 0) {
                     if (this.D.size() + var6.members().size() <= 1024) {
                        break label84;
                     }

                     var10000 = this;
                  }

                  var10000.D.entrySet().stream().min(Entry.comparingByValue()).ifPresent(var1x -> this.D.remove(var1x.getKey()));
               }

               Iterator var8 = var6.members().iterator();

               int var13;
               while (true) {
                  if (var8.hasNext()) {
                     long var9 = (Long)var8.next();
                     if (var1 == 0) {
                        var13 = this.D.size();
                        if (var1 != 0) {
                           break;
                        }

                        if (var13 < 1024) {
                           this.D.put(var9, this.L);
                        }
                     }

                     if (var1 == 0) {
                        continue;
                     }
                  }

                  var13 = var7;
                  break;
               }

               if (var13 == 0) {
                  o var11 = this.o.alert(var5, var4.evidence());
                  var13 = var6.members().size();
                  if (var1 == 0) {
                     if (var13 > 1) {
                        var11 = var11.zone((int)Math.round(var6.x()), (int)Math.round(var6.z()), var6.members().size());
                     }

                     var13 = var11.x();
                  }

                  double var12 = Math.hypot(var13 + 0.5 - var2.player.getX(), var11.z() + 0.5 - var2.player.getZ());
                  com.larpclient.loader.a.b var15 = this.h;
                  if (var1 == 0) {
                     this.h.alert(var11.summary(var12));
                     if (this.h.chatAlerts()) {
                        var2.gui
                           .chatListener()
                           .handleSystemMessage(
                              var11.chatLine(this.h.name(), ChunkPos.getX(var4.key()), ChunkPos.getZ(var4.key()), this.o.tint(), var12), false
                           );
                     }

                     var15 = this.h;
                  }

                  if (var15.alertSound()) {
                     var2.player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
                  }

                  return;
               }
            }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   void d() {
      int var10000 = __$h.e;
      Minecraft var2 = Minecraft.getInstance();
      int var1 = var10000;
      b var27 = this;
      if (var1 != 0) {
         try {
            Map var3 = var27.N.o();
            double var4 = Math.clamp(this.h.markerY(), this.m.getMinY(), this.m.getMaxY() - 1);
            double var6 = Math.sqrt(2.0) * (this.h.radius() + 1.0) * 16.0;
            Vec3 var8 = var2.gameRenderer.mainCamera().position();
            q6 var9 = this.h.style();
            String var10 = this.h.markerStyle();
            byte var11 = (byte)(this.h.tracers() ? 1 : 0);
            byte var12 = (byte)(this.h.labels() ? 1 : 0);
            int var13 = 0;
            this.o.beginDraw();
            Iterator var14 = this.j.iterator();

            while (true) {
               Iterator var28 = var14;

               do {
                  if (!var28.hasNext()) {
                     return;
                  }

                  var28 = var14;
               } while (var1 != 0);

               b.w var15 = (b.w)var14.next();
               long var16 = var15.W;
               if (var1 != 0) {
                  break;
               }

               mj.g var18 = (mj.g)var3.get(var16);
               ChunkPos var19 = ChunkPos.unpack(var16);
               if (var18 != null && this.m.getChunkSource().getChunkNow(var19.x(), var19.z()) != null) {
                  double var20 = Math.sqrt(y(var16));
                  int var22 = var9.l(this.o.tint(), var20, var6, 1.0, var19.hashCode());
                  AABB var23 = new AABB(var19.getMinBlockX(), var4, var19.getMinBlockZ(), var19.getMinBlockX() + 16, var4 + 0.35, var19.getMinBlockZ() + 16);
                  this.o.drawEvidence(var19, var18, var9, var22);
                  var9.m(var23, var10, var22);
                  Vec3 var24 = new Vec3(var19.getMinBlockX() + 8, var4 + 0.4, var19.getMinBlockZ() + 8);
                  var10000 = var11;
                  if (var1 == 0) {
                     if (var11 != 0) {
                        var9.B(var8, var24, var22);
                     }

                     var10000 = var12;
                  }

                  label51: {
                     if (var1 == 0) {
                        if (var10000 == 0) {
                           break label51;
                        }

                        var10000 = var13++;
                     }

                     if (var10000 < 24) {
                        var9.L(var24.add(0.0, 0.8, 0.0), this.h(var15, var18), var22);
                     }
                  }

                  if (var1 != 0) {
                     break;
                  }
               }
            }
         } catch (RuntimeException var25) {
            gw.f(a(-10461, 4651), this.h.name() + " marker rendering failed; scan remains active", var25);
         }
      } else if (this.m == var2.level) {
         label63:
         try {
            var27 = this;
            break label63;
         } catch (RuntimeException var26) {
            gw.f(a(-10461, 4651), this.h.name() + " marker rendering failed; scan remains active", var26);
         }
      }
   }

   private String h(b.w var1, mj.g var2) {
      int var3 = __$h.e;
      b.w var10000 = var1;
      if (var3 == 0) {
         if (var1.V != var2) {
            return this.o.describe(var2);
         }

         var10000 = var1;
      }

      if (var3 == 0) {
         if (var10000.f == null) {
            var1.f = this.o.describe(var2);
         }

         var10000 = var1;
      }

      return var10000.f;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   interface t {
      boolean sectionCandidate(LevelChunk var1, int var2);

      void scanBlock(LevelChunk var1, BlockState var2, int var3, int var4, int var5);

      mj.g evidence();

      boolean qualifies(mj.g var1);

      String describe(mj.g var1);

      o alert(ChunkPos var1, mj.g var2);

      int tint();

      default int minimumY() {
         return Integer.MIN_VALUE;
      }

      default int maximumY() {
         return Integer.MAX_VALUE;
      }

      default void beginScan() {
      }

      default void beginChunk(LevelChunk var1) {
      }

      default void beforeScan() {
      }

      default void afterScan() {
      }

      default void beginDraw() {
      }

      default int zoneRadius() {
         return 0;
      }

      default void clearEvidence() {
      }

      default void drawEvidence(ChunkPos var1, mj.g var2, q6 var3, int var4) {
      }
   }

   private static final class w {
      final long W;
      final mj.g V;
      final double i;
      String f;

      w(long var1, mj.g var3, double var4) {
         this.W = var1;
         this.V = var3;
         this.i = var4;
      }
   }

   public static class e { public e(Object... args) {} 
    public static int key(Object... args) { return 0; }

    public static o evidence(Object... args) { return null; }
}
}
