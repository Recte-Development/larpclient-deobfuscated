package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.loader.um;
import com.larpclient.loader.um.i;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;

public final class m7 implements um {
   private final Map<Long, List<com.larpclient.loader.features.q8.mp.z>> z = new HashMap<>();
   private List<m7.y> t = List.of();
   private ClientLevel C;
   private ChunkPos D;
   private int l;
   private int i;
   private int S;
   private List<ChunkPos> Z = List.of();
   private byte[] p;
   private int k;
   private int m;
   private boolean a;
   private final MutableBlockPos e = new MutableBlockPos();
   private static final int c = 32768;
   private static  String[] b;
   private static  String[] d;

   public void reset() {
      this.z.clear();
      this.t = List.of();
      this.Z = List.of();
      this.p = null;
      this.D = null;
      this.i = this.S = this.l = 0;
      this.a = true;
   }

   public void start(ClientLevel var1) {
      this.reset();
      this.C = var1;
   }

   public void stop() {
      this.reset();
      this.C = null;
   }

   public int litChunks() {
      return this.t.size();
   }

   public int trackedChunks() {
      return this.z.size();
   }

   public void unload(ClientLevel var1, LevelChunk var2) {
      int var3 = __$h.e;
      if (var3 == 0) {
         if (var1 != this.C) {
            return;
         }

         this.z.remove(var2.getPos().pack());
      }

      this.i();
   }

   private void v(i var1, ChunkPos var2) {
      this.D = var2;
      this.k = Math.max(-64, this.C.getMinY());
      this.m = Math.min(var1.maximumY(), this.C.getMaxY());
      int var10000 = __$h.e;
      int var4 = var1.radius();
      ArrayList var5 = new ArrayList();
      this.z.keySet().removeIf(var2x -> {
         int var10000x = __$h.e;
         ChunkPos var4x = ChunkPos.unpack(var2x);
         int var3x = var10000x;
         var10000x = var4x.x();
         if (var3x == 0) {
            if (Math.abs((long)var10000x - this.D.x()) <= var4) {
               var10000x = var4x.z();
               if (var3x != 0) {
                  return (var10000x != 0);
               }

               if (Math.abs((long)var10000x - this.D.z()) <= var4 && this.C.getChunkSource().getChunkNow(var4x.x(), var4x.z()) != null) {
                  return false;
               }
            }

            var10000x = 1;
         }

         return (var10000x != 0);
      });
      int var6 = -var4;
      int var3 = var10000;

      while (var6 <= var4) {
         int var7 = -var4;

         while (true) {
            if (var7 <= var4) {
               ChunkPos var8 = new ChunkPos(var2.x() + var6, var2.z() + var7);
               if (var3 != 0) {
                  break;
               }

               if (var3 == 0) {
                  if (this.C.getChunkSource().getChunkNow(var8.x(), var8.z()) != null) {
                     var5.add(var8);
                  }

                  var7++;
               }

               if (var3 == 0) {
                  continue;
               }
            }

            var6++;
            break;
         }

         if (var3 != 0) {
            break;
         }
      }

      var5.sort(
         Comparator.comparingLong(var1x -> (long)(var1x.x() - var2.x()) * (var1x.x() - var2.x()) + (long)(var1x.z() - var2.z()) * (var1x.z() - var2.z()))
      );
      this.Z = List.copyOf(var5);
      this.i = this.S = 0;
      this.p = null;
      this.a = false;
      this.i();
   }

   public void tick(i var1) {
      m7 var11 = null;
      m7 var13 = null;
      int var2;
      Minecraft var3;
      label146: {
         var2 = __$h.e;
         var3 = Minecraft.getInstance();
         if (var2 == 0) {
            if (this.C == var3.level) {
               break label146;
            }

            this.reset();
         }

         this.C = var3.level;
      }

      ChunkPos var4 = var3.player.chunkPosition();
      int var10000 = ++this.l;
      if (var2 == 0) {
         if (var10000 % 16 == 0) {
            this.a = true;
         }

         var10000 = (var4.equals(this.D) ? 1 : 0);
      }

      label139: {
         label149: {
            if (var2 == 0) {
               if (var10000 == 0) {
                  this.Z = List.of();
                  this.p = null;
                  this.v(var1, var4);
                  if (var2 == 0) {
                     break label149;
                  }
               }

               var10000 = this.i;
            }

            if (var2 != 0) {
               break label139;
            }

            if (var10000 >= this.Z.size()) {
               var10000 = (this.a ? 1 : 0);
               if (var2 != 0) {
                  break label139;
               }

               if (this.a) {
                  this.v(var1, var4);
               }
            }
         }

         var10000 = 0;
      }

      int var5 = var10000;
      int var6 = 32768;

      label150: {
         while (true) {
            if (var6 > 0) {
               var11 = this;
               if (var2 != 0) {
                  break label150;
               }

               var10000 = this.i;
               if (var2 != 0) {
                  break;
               }

               if (this.i < this.Z.size()) {
                  ChunkPos var7;
                  label116: {
                     label115: {
                        var7 = this.Z.get(this.i);
                        if (var2 == 0) {
                           if (this.m >= this.k) {
                              var13 = this;
                              if (var2 != 0) {
                                 break label116;
                              }

                              if (this.C.getChunkSource().getChunkNow(var7.x(), var7.z()) != null) {
                                 break label115;
                              }
                           }

                           this.z.remove(var7.pack());
                           this.i++;
                           this.S = 0;
                           this.p = null;
                           var5 = 1;
                        }

                        if (var2 == 0) {
                           continue;
                        }
                     }

                     var13 = this;
                  }

                  if (var2 == 0) {
                     if (var13.p == null) {
                        this.p = new byte[(this.m - this.k + 1) * 256];
                     }

                     var13 = this;
                  }

                  int var8 = Math.min(var13.p.length, this.S + var6);
                  var6 -= var8 - this.S;

                  label155: {
                     while (this.S < var8) {
                        this.e.set(var7.getMinBlockX() + (this.S & 15), this.k + (this.S >> 8), var7.getMinBlockZ() + (this.S >> 4 & 15));
                        if (var2 != 0) {
                           break label155;
                        }

                        int var9 = this.C.getBrightness(LightLayer.BLOCK, this.e);
                        if (var2 == 0) {
                           if (var9 > 0 && mp.p(var9, this.C.getBrightness(LightLayer.SKY, this.e))) {
                              this.p[this.S] = (byte)var9;
                           }

                           this.S++;
                        }

                        if (var2 != 0) {
                           break;
                        }
                     }

                     m7 var14 = this;
                     if (var2 == 0) {
                        if (this.S != this.p.length) {
                           break label155;
                        }

                        var14 = this;
                     }

                     List var10 = mp.j(var14.p, var7.x(), var7.z(), this.k);
                     label94:
                     if (var2 == 0) {
                        if (var10.isEmpty()) {
                           this.z.remove(var7.pack());
                           if (var2 == 0) {
                              break label94;
                           }
                        }

                        this.z.put(var7.pack(), var10);
                     }

                     this.i++;
                     this.S = 0;
                     this.p = null;
                     var5 = 1;
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }
            }

            var10000 = var5;
            break;
         }

         if (var10000 == 0) {
            return;
         }

         var11 = this;
      }

      var11.i();
   }

   private void i() {
      int var1 = __$h.e;
      m7 var10000 = this;
      if (var1 == 0) {
         if (this.D == null) {
            this.t = List.of();
            return;
         }

         var10000 = this;
      }

      var10000.t = this.z.entrySet().stream().sorted(Comparator.<Entry<Long, List<com.larpclient.loader.features.q8.mp.z>>>comparingDouble(var1x -> {
         ChunkPos var2 = ChunkPos.unpack(var1x.getKey());
         double var3 = (double)var2.x() - this.D.x();
         double var5 = (double)var2.z() - this.D.z();
         return var3 * var3 + var5 * var5;
      }).thenComparingLong(Entry::getKey)).map(var0 -> new m7.y(var0.getKey(), var0.getValue())).toList();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void draw(i var1) {
      int var2 = __$h.e;
      if (this.C == Minecraft.getInstance().level) {
         double var15;
         int var10000 = (var15 = var1.alpha() - 0.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
         if (var2 != 0) {
            try {
               int var3 = var10000;
               int var4 = var1.renderLimit();
               int var5 = (int)var1.alpha();

               label53:
               for (m7.y var7 : this.t) {
                  if (var2 != 0) {
                     break;
                  }

                  ChunkPos var8 = ChunkPos.unpack(var7.key());
                  if (this.C.getChunkSource().getChunkNow(var8.x(), var8.z()) != null) {
                     for (com.larpclient.loader.features.q8.mp.z var10 : var7.runs()) {
                        if (var2 != 0) {
                           continue label53;
                        }

                        var10000 = var3;
                        if (var2 == 0) {
                           var3++;
                           if (var10000 >= var4) {
                              return;
                           }

                           var10000 = mp.B(var10.light(), var5);
                        }

                        int var11 = var10000;
                        Gizmos.cuboid(
                              new AABB(var10.x(), var10.y(), var10.z(), var10.x() + var10.length(), var10.y() + 1, var10.z() + 1), GizmoStyle.fill(var11)
                           )
                           .setAlwaysOnTop();
                        if (var2 != 0) {
                           break;
                        }
                     }

                     if (var2 != 0) {
                        break;
                     }
                  }
               }
            } catch (RuntimeException var12) {
               gw.f("BaseFinding", "Light Debug render failed; scan continues", var12);
            }
         } else if (var10000 > 0) {
            label60:
            try {
               var10000 = 0;
               break label60;
            } catch (RuntimeException var13) {
               gw.f("BaseFinding", "Light Debug render failed; scan continues", var13);
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record y(long key, List<com.larpclient.loader.features.q8.mp.z> runs) {
   }
}
