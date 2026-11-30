package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.loader.p5;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class s implements p5 {
   public static final int H = 8192;
   public static final int r = 2048;
   public static final int G = 65536;
   private static final int w = 8192;
   private final Map<Long, Map<BlockPos, Integer>> d = new HashMap<>();
   private final Set<Long> u = new HashSet<>();
   private final ArrayDeque<Long> n = new ArrayDeque<>();
   private final Map<Long, _f.p> b = new HashMap<>();
   private final Set<Long> C = new HashSet<>();
   private Map<BlockPos, Integer> Q;
   private List<s.q> q = List.of();
   private ClientLevel O;
   private LevelChunk i;
   private long c;
   private int Y;
   private int X;
   private int Z;
   private int l;
   private boolean K;
   private static  String[] a;
   private static  String[] e;

   public void start(ClientLevel var1) {
      this.X();
      this.O = var1;
   }

   public void stop() {
      this.X();
      this.O = null;
   }

   public int passages() {
      return this.l;
   }

   public void chunkLoaded(ClientLevel var1, LevelChunk var2) {
      int var3 = __$h.e;
      s var10000 = this;
      if (var3 == 0) {
         if (this.O != var1) {
            return;
         }

         var10000 = this;
      }

      var10000.D(var2.getPos());
   }

   public void chunkUnloaded(com.larpclient.loader.p5.h var1, ClientLevel var2, LevelChunk var3, boolean var4) {
      int var5 = __$h.e;
      if (this.O == var2) {
         if (!var4) {
            this.X();
            this.O = null;
         } else {
            s var10000;
            long var6 = var3.getPos().pack();
            this.U(var6);
            this.u.remove(var6);
            var10000 = this;
            label22:
            if (var5 == 0) {
               this.n.remove(var6);
               if (this.i != null) {
                  var10000 = this;
                  if (var5 != 0) {
                     break label22;
                  }

                  if (this.c == var6) {
                     this.x();
                  }
               }

               this.D(var3.getPos());
               var10000 = this;
            }

            var10000.M(var1);
         }
      }
   }

   private void X() {
      this.d.clear();
      this.u.clear();
      this.n.clear();
      this.b.clear();
      this.C.clear();
      this.q = List.of();
      this.l = this.Z = 0;
      this.K = false;
      this.x();
   }

   private void x() {
      this.i = null;
      this.Q = null;
      this.Y = 0;
   }

   private void U(long var1) {
      Map var3 = this.d.remove(var1);
      if (var3 != null) {
         this.l = this.l - var3.size();
      }
   }

   private static int Z() {
      return Math.clamp(((Integer)Minecraft.getInstance().options.renderDistance().get()).intValue(), 1, 32);
   }

   private static boolean A(ChunkPos var0) {
      ChunkPos var2 = Minecraft.getInstance().player.chunkPosition();
      int var10000 = __$h.e;
      int var3 = Z();
      int var1 = var10000;
      long var4 = (long)var0.x() - var2.x();
      if (var1 == 0) {
         if (Math.abs(var4) > var3) {
            return false;
         }

         var10000 = var0.z();
         if (var1 != 0) {
            return (var10000 != 0);
         }

         var4 = Math.abs((long)var10000 - var2.z());
      }

      return var4 <= var3;
   }

   private void h(long var1) {
      int var10000 = __$h.e;
      ChunkPos var4 = ChunkPos.unpack(var1);
      int var3 = var10000;
      if (A(var4)) {
         s var5 = this;
         if (var3 == 0) {
            if (this.O.getChunkSource().getChunkNow(var4.x(), var4.z()) == null) {
               return;
            }

            var5 = this;
         }

         if (var3 == 0) {
            if (!var5.u.add(var1)) {
               return;
            }

            var5 = this;
         }

         var5.n.addLast(var1);
      }
   }

   private void D(ChunkPos var1) {
      int var3 = -1;
      int var2 = __$h.e;

      while (var3 <= 1) {
         int var4 = -1;

         while (true) {
            if (var4 <= 1) {
               long var5 = ChunkPos.pack(var1.x() + var3, var1.z() + var4);
               if (var2 != 0) {
                  break;
               }

               if (var2 == 0) {
                  s var10000;
                  label35: {
                     if (this.i != null) {
                        var10000 = this;
                        if (var2 != 0) {
                           break label35;
                        }

                        if (this.c == var5) {
                           this.x();
                        }
                     }

                     this.U(var5);
                     var10000 = this;
                  }

                  var10000.h(var5);
                  var4++;
               }

               if (var2 == 0) {
                  continue;
               }
            }

            var3++;
            break;
         }

         if (var2 != 0) {
            break;
         }
      }
   }

   public void blockUpdate(ClientLevel var1, BlockPos var2) {
      int var3 = __$h.e;
      s var10000 = this;
      if (var3 == 0) {
         if (this.O != var1) {
            return;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.C.size() < 4096) {
            this.C.add(ChunkPos.pack(var2.getX() >> 4, var2.getZ() >> 4));
            if (var3 == 0) {
               return;
            }
         }

         this.d.clear();
         this.l = 0;
         var10000 = this;
      }

      var10000.Z = 0;
   }

   private _f.p K(BlockPos var1) {
      int var2 = __$h.e;
      _f.p var10000 = this;
      if (var2 == 0) {
         if (this.O.isOutsideBuildHeight(var1)) {
            return _f.p.g;
         }

         var10000 = this.b.get(var1.asLong());
      }

      _f.p var3 = var10000;
      var10000 = var3;
      if (var2 == 0) {
         if (var3 == null) {
            LevelChunk var4 = this.O.getChunkSource().getChunkNow(var1.getX() >> 4, var1.getZ() >> 4);
            if (var2 == 0) {
               if (var4 == null) {
                  return _f.p.g;
               }

               this.X++;
            }

            VoxelShape var5 = var4.getBlockState(var1).getCollisionShape(this.O, var1);
            _f.p var6 = var5.equals(Shapes.block()) ? _f.p.F : _f.p.d;
            this.b.put(var1.asLong(), var6);
            return var6;
         }

         var10000 = var3;
      }

      return var10000;
   }

   public void tick(com.larpclient.loader.p5.h var1) {
      s var19 = null;
      s var20 = null;
      s var23 = null;
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      s var17 = this;
      if (var2 == 0) {
         if (this.O != var3.level) {
            this.X();
            this.O = var3.level;
         }

         var17 = this;
      }

      label183: {
         var10000 = var17.Z++;
         if (var2 == 0) {
            if (var10000 % 20 == 0) {
               this.j();
            }

            var19 = this;
            if (var2 != 0) {
               break label183;
            }

            var10000 = (this.C.isEmpty() ? 1 : 0);
         }

         if (var10000 == 0) {
            Iterator var4 = this.C.iterator();

            while (true) {
               if (var4.hasNext()) {
                  long var5 = (Long)var4.next();
                  if (var2 != 0) {
                     break;
                  }

                  this.D(ChunkPos.unpack(var5));
                  if (var2 == 0) {
                     continue;
                  }
               }

               this.C.clear();
               break;
            }

            this.M(var1);
         }

         this.b.clear();
         var19 = this;
      }

      var19.X = 0;
      boolean var13 = false;
      int var14 = 0;

      while (true) {
         if (var14 < 2048) {
            var20 = this;
            if (var2 != 0 || var2 != 0) {
               break;
            }

            label144:
            if (this.X < 8064) {
               label142: {
                  label177: {
                     s var21 = this;
                     if (var2 == 0) {
                        if (this.i == null) {
                           Long var6 = this.n.pollFirst();
                           if (var2 == 0) {
                              if (var6 == null) {
                                 break label144;
                              }

                              this.u.remove(var6);
                           }

                           label136: {
                              ChunkPos var7 = ChunkPos.unpack(var6);
                              this.i = this.O.getChunkSource().getChunkNow(var7.x(), var7.z());
                              if (var2 == 0) {
                                 if (this.i != null && A(var7)) {
                                    break label136;
                                 }

                                 this.i = null;
                              }

                              if (var2 == 0) {
                                 break label177;
                              }
                           }

                           this.c = var6;
                           this.Q = new HashMap<>();
                           this.Y = 0;
                        }

                        var21 = this;
                     }

                     int var15 = var21.O.getHeight();
                     s var22 = this;
                     if (var2 == 0) {
                        if (this.Y >= 256 * var15) {
                           this.U(this.c);
                           this.d.put(this.c, this.Q);
                           this.l = this.l + this.Q.size();
                           this.x();
                           var13 = true;
                           if (var2 == 0) {
                              break label177;
                           }
                        }

                        var22 = this;
                     }

                     int var16 = var22.Y;
                     int var8 = this.O.getMinY() + var16 % var15;
                     int var9 = this.i.getSectionIndex(var8);
                     if (var2 == 0) {
                        if (this.i.getSections()[var9].hasOnlyAir()) {
                           this.Y = this.Y + Math.min(16 - (var8 & 15), var15 - var16 % var15);
                           if (var2 == 0) {
                              break label177;
                           }
                        }

                        this.Y++;
                     }

                     int var10 = var16 / var15;
                     BlockPos var11 = new BlockPos(this.i.getPos().getMinBlockX() + var10 / 16, var8, this.i.getPos().getMinBlockZ() + var10 % 16);
                     if (var2 != 0) {
                        break label142;
                     }

                     int var12 = _f.f(var11, this.O.getMaxY(), this::K);
                     label112:
                     if (var12 >= 0) {
                        label179: {
                           label180: {
                              var23 = this;
                              if (var2 == 0) {
                                 if (this.Q.size() < 8192) {
                                    var10000 = this.l;
                                    if (var2 != 0) {
                                       break label180;
                                    }

                                    if (this.l + this.Q.size() < 65536) {
                                       this.Q.put(var11, var12);
                                       if (var2 == 0) {
                                          break label112;
                                       }
                                    }
                                 }

                                 var23 = this;
                              }

                              if (var2 != 0) {
                                 break label179;
                              }

                              var10000 = (var23.K ? 1 : 0);
                           }

                           if (var10000 != 0) {
                              break label112;
                           }

                           var23 = this;
                        }

                        var23.K = true;
                        gw.C("BaseFinding", "Holes ESP dense-result ceiling reached; nearest retained markers remain visible", new Object[0]);
                     }
                  }

                  var14++;
               }

               if (var2 == 0) {
                  continue;
               }
            }
         }

         var20 = this;
         break;
      }

      label81:
      if (var2 == 0) {
         var20.b.clear();
         if (!var13) {
            var20 = this;
            if (var2 != 0) {
               break label81;
            }

            if (this.Z % 20 != 0) {
               return;
            }
         }

         var20 = this;
      }

      var20.M(var1);
   }

   private void j() {
      net.minecraft.world.level.ChunkPos var14 = null;
      s var15 = null;
      s var16 = null;
      s var19 = null;
      int var10000 = __$h.e;
      Iterator var2 = new ArrayList<>(this.d.keySet()).iterator();
      int var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            long var3 = (Long)var2.next();
            var14 = ChunkPos.unpack(var3);
            if (var1 != 0) {
               break;
            }

            label122: {
               label121: {
                  ChunkPos var5 = var14;
                  if (A(var5)) {
                     var15 = this;
                     if (var1 != 0) {
                        break label121;
                     }

                     if (this.O.getChunkSource().getChunkNow(var5.x(), var5.z()) != null) {
                        break label122;
                     }
                  }

                  var15 = this;
               }

               var15.U(var3);
            }

            if (var1 == 0) {
               continue;
            }
         }

         var16 = this;
         label100:
         if (var1 == 0) {
            label108:
            if (this.i != null) {
               s var17 = this;
               if (var1 == 0) {
                  if (A(this.i.getPos())) {
                     var16 = this;
                     if (var1 != 0) {
                        break label100;
                     }

                     if (this.O.getChunkSource().getChunkNow(this.i.getPos().x(), this.i.getPos().z()) == this.i) {
                        break label108;
                     }
                  }

                  var17 = this;
               }

               var17.x();
            }

            var16 = this;
         }

         var16.n.removeIf(var1x -> {
            int var10000x = __$h.e;
            ChunkPos var3x = ChunkPos.unpack(var1x);
            int var2x = var10000x;
            boolean var5x = A(var3x);
            if (var2x == 0) {
               var5x = !var5x || this.O.getChunkSource().getChunkNow(var3x.x(), var3x.z()) == null;
            }

            boolean var4x = var5x;
            var5x = var4x;
            if (var2x == 0) {
               if (var4x) {
                  this.u.remove(var1x);
               }

               var5x = var4x;
            }

            return var5x;
         });
         var14 = Minecraft.getInstance().player.chunkPosition();
         break;
      }

      ChunkPos var9 = var14;
      int var10 = Z();
      ArrayList var4 = new ArrayList();
      int var11 = var9.x() - var10;

      label95:
      while (true) {
         var10000 = var11;
         int var10001 = var9.x() + var10;

         label93:
         while (true) {
            if (var10000 > var10001) {
               break label95;
            }

            int var6 = var9.z() - var10;

            while (var6 <= var9.z() + var10) {
               var10000 = var11;
               var10001 = var6;
               if (var1 != 0) {
                  continue label93;
               }

               long var7 = ChunkPos.pack(var11, var6);
               if (var1 == 0) {
                  label77:
                  if (!this.d.containsKey(var7)) {
                     var19 = this;
                     label83:
                     if (var1 == 0) {
                        if (this.i != null) {
                           var19 = this;
                           if (var1 != 0) {
                              break label83;
                           }

                           if (this.c == var7) {
                              break label77;
                           }
                        }

                        var19 = this;
                     }

                     if (var1 == 0) {
                        if (var19.O.getChunkSource().getChunkNow(var11, var6) == null) {
                           break label77;
                        }

                        var19 = this;
                     }

                     if (var1 == 0 && !var19.u.contains(var7)) {
                        var4.add(var7);
                     }
                  }

                  var6++;
               }

               if (var1 != 0) {
                  break;
               }
            }

            var11++;
            if (var1 != 0) {
               break label95;
            }
            break;
         }
      }

      var4.sort(Comparator.comparingDouble(var1x -> {
         ChunkPos var2x = ChunkPos.unpack(var1x);
         return Math.pow(var2x.x() - var9.x(), 2.0) + Math.pow(var2x.z() - var9.z(), 2.0);
      }));

      for (long var13 : var4) {
         this.h(var13);
         if (var1 != 0) {
            break;
         }
      }
   }

   public void markersChanged(com.larpclient.loader.p5.h var1) {
      this.M(var1);
   }

   private void M(com.larpclient.loader.p5.h var1) {
      int var2 = __$h.e;
      s var10000 = this;
      if (var2 == 0) {
         label20:
         if (this.O != null) {
            Minecraft var4 = Minecraft.getInstance();
            if (var2 == 0) {
               if (var4.player == null) {
                  break label20;
               }

               var4 = Minecraft.getInstance();
            }

            Vec3 var3 = var4.player.position();
            this.q = this.d
               .values()
               .stream()
               .flatMap(var0 -> var0.entrySet().stream())
               .map(var0 -> new s.q(var0.getKey(), var0.getValue()))
               .sorted(Comparator.comparingDouble(var1x -> var1x.pos().distToCenterSqr(var3)))
               .limit(var1.markerLimit())
               .toList();
            return;
         }

         var10000 = this;
      }

      var10000.q = List.of();
   }

   public void draw(com.larpclient.loader.p5.h var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      if (this.O == var3.level) {
         int var4 = Math.clamp(var1.opacity(), 0, 255);
         if (var4 != 0) {
            ChunkPos var5 = var3.player.chunkPosition();
            int var6 = Z();

            for (s.q var8 : this.q) {
               s.q var10 = var8;
               if (var2 == 0) {
                  if (Math.abs((long)(var8.pos().getX() >> 4) - var5.x()) > var6) {
                     continue;
                  }

                  var10 = var8;
               }

               var10000 = var10.pos().getZ();
               if (var2 == 0) {
                  if (Math.abs((long)(var10000 >> 4) - var5.z()) > var6) {
                     continue;
                  }

                  var10000 = var8.kind();
               }

               if (var2 == 0) {
                  var10000 = var10000 == 0 ? var1.singleColor() : var1.wideColor();
               }

               int var9 = var10000;
               Gizmos.cuboid(_f.l(var8.pos(), var8.kind()), GizmoStyle.fill(var4 << 24 | var9 & 16777215)).setAlwaysOnTop();
               if (var2 != 0) {
                  break;
               }
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record q(BlockPos pos, int kind) {
   }
}
