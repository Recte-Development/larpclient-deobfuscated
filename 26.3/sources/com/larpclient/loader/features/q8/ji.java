package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.q2;
import com.larpclient.q6;
import com.larpclient.qo;
import com.larpclient.loader.ft;
import com.larpclient.m5.t;
import com.larpclient.module.op;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.gizmos.GizmoProperties;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.gizmos.RectGizmo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class ji implements ft {
   public static final int L = 49152;
   public static final int G = 131072;
   private static final int z = 16;
   private static final int P = 4096;
   private static final int i = 3;
   private static final int R = 10;
   private static final double M = 0.012;
   private static final double N = 0.003;
   private static  Direction[] y;
   private final Long2ObjectOpenHashMap<Long2ObjectOpenHashMap<BlockState>> o = new Long2ObjectOpenHashMap();
   private final ArrayDeque<Long> p = new ArrayDeque<>();
   private final LongOpenHashSet J = new LongOpenHashSet();
   private final Map<Block, ItemStack> Z = new HashMap<>();
   private ClientLevel X;
   private Map<Block, Integer> s = Map.of();
   private long A = Long.MIN_VALUE;
   private LevelChunk T;
   private long c;
   private int j;
   private int D;
   private Long2ObjectOpenHashMap<BlockState> I;
   private int Q;
   private int a;
   private int V = -1073741824;
   private double U = -1.0;
   private double B;
   private double b;
   private double m;
   private boolean O;
   private boolean F;
   private boolean E;
   private boolean e;
   private long n;
   private List<ji.y> f = List.of();
   private static final int v = 12;
   private static final int Y = 10;
   private static final int h = 160;
   private static final int x = 1073741824;
   private static final int q = -1;
   private static final int r = 14211288;
   private static  String[] d;
   private static  String[] g;

   public void start(ClientLevel var1) {
      this.c();
      this.X = var1;
      this.A = Long.MIN_VALUE;
   }

   public void stop() {
      ji var10000;
      label23: {
         label22: {
            label25: {
               int var1 = __$h.e;
               var10000 = this;
               if (var1 == 0) {
                  if (this.Q > 0) {
                     break label25;
                  }

                  var10000 = this;
               }

               if (var1 != 0) {
                  break label23;
               }

               if (var10000.f.isEmpty()) {
                  break label22;
               }
            }

            gw.a("ESP", "Block ESP cleanup; released {} matches in {} chunks", new Object[]{this.Q, this.o.size()});
         }

         this.c();
         this.Z.clear();
         this.X = null;
         this.s = Map.of();
         var10000 = this;
      }

      var10000.A = Long.MIN_VALUE;
   }

   private void c() {
      this.o.clear();
      this.p.clear();
      this.J.clear();
      this.q();
      this.f = List.of();
      this.Q = 0;
      this.F = this.E = this.e = false;
      this.O = true;
   }

   private void q() {
      this.T = null;
      this.I = null;
      this.j = this.D = 0;
   }

   public int found() {
      return this.Q;
   }

   public boolean complete() {
      return this.E;
   }

   public boolean scanned(Object var1) {
      int var2 = __$h.e;
      ji var10000 = this;
      if (var2 == 0) {
         if (this.X == null) {
            return false;
         }

         var10000 = this;
      }

      return var10000.X == var1;
   }

   private static long h(int var0, int var1) {
      return var0 & 4294967295L | (var1 & 4294967295L) << 32;
   }

   private static int b(long var0) {
      return (int)var0;
   }

   private static int m(long var0) {
      return (int)(var0 >>> 32);
   }

   private static long G(LevelChunk var0) {
      return h(var0.getPos().getMinBlockX() >> 4, var0.getPos().getMinBlockZ() >> 4);
   }

   private void z(long var1) {
      int var3 = __$h.e;
      Long2ObjectOpenHashMap var4 = (Long2ObjectOpenHashMap)this.o.remove(var1);
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         this.Q = this.Q - var4.size();
      }

      this.O = true;
   }

   private boolean W(long var1) {
      int var10000 = __$h.e;
      LocalPlayer var4 = Minecraft.getInstance().player;
      int var5 = this.g();
      int var3 = var10000;
      var10000 = b(var1);
      LocalPlayer var10001 = var4;
      if (var3 == 0) {
         if (Math.abs(var10000 - (var4.getBlockX() >> 4)) > var5) {
            return false;
         }

         var10000 = m(var1);
         if (var3 != 0) {
            return (var10000 != 0);
         }

         var10001 = var4;
      }

      return Math.abs(var10000 - (var10001.getBlockZ() >> 4)) <= var5;
   }

   private int g() {
      return (int)Math.ceil(Math.max(this.U, 0.0) / 16.0) + 1;
   }

   private void F(long var1, boolean var3) {
      int var4 = __$h.e;
      boolean var10000 = this.J.add(var1);
      if (var4 == 0) {
         if (!var10000) {
            return;
         }

         var10000 = var3;
      }

      label18: {
         if (var10000) {
            this.p.addFirst(var1);
            if (var4 == 0) {
               break label18;
            }
         }

         this.p.addLast(var1);
      }

      this.E = false;
   }

   public void chunkLoaded(ClientLevel var1, LevelChunk var2) {
      int var3 = __$h.e;
      ji var10000 = this;
      if (var3 == 0) {
         if (this.X != var1) {
            return;
         }

         var10000 = this;
      }

      if (!var10000.s.isEmpty() && Minecraft.getInstance().player != null) {
         long var10001;
         label47: {
            long var4;
            label35: {
               var4 = G(var2);
               if (var3 == 0) {
                  if (this.T != null) {
                     var10000 = this;
                     if (var3 != 0) {
                        break label35;
                     }

                     if (this.c == var4) {
                        this.q();
                     }
                  }

                  var10000 = this;
                  var10001 = var4;
                  if (var3 != 0) {
                     break label47;
                  }

                  this.z(var4);
               }

               var10000 = this;
            }

            if (!var10000.W(var4)) {
               return;
            }

            var10000 = this;
            var10001 = var4;
         }

         var10000.F(var10001, true);
      }
   }

   public void chunkUnloaded(ClientLevel var1, LevelChunk var2, boolean var3) {
      int var4 = __$h.e;
      if (this.X == var1) {
         if (!var3) {
            this.c();
            this.X = null;
         } else {
            long var5 = G(var2);
            ji var10000 = this;
            if (var4 == 0) {
               this.z(var5);
               if (this.J.remove(var5)) {
                  this.p.remove(var5);
               }

               var10000 = this;
            }

            if (var4 == 0) {
               if (var10000.T == null) {
                  return;
               }

               var10000 = this;
            }

            if (var4 == 0) {
               if (var10000.c != var5) {
                  return;
               }

               var10000 = this;
            }

            var10000.q();
         }
      }
   }

   public void blockUpdate(ClientLevel var1, BlockPos var2, BlockState var3) {
      ji var12 = null;
      int var4 = __$h.e;
      if (this.X == var1) {
         byte var7;
         long var8;
         Object var10000;
         long var5 = h(var2.getX() >> 4, var2.getZ() >> 4);
         var7 = (byte)(this.s.containsKey(var3.getBlock()) ? 1 : 0);
         var8 = var2.asLong();
         var10000 = this;
         label70:
         if (var4 == 0) {
            if (this.T != null) {
               var10000 = this;
               if (var4 != 0) {
                  break label70;
               }

               if (this.c == var5) {
                  if (var7 != 0) {
                     this.I.put(var8, var3);
                     if (var4 == 0) {
                        return;
                     }
                  }

                  this.I.remove(var8);
                  return;
               }
            }

            var10000 = this.o.get(var5);
         }

         Long2ObjectOpenHashMap var10 = (Long2ObjectOpenHashMap)var10000;
         if (var10 != null) {
            label74: {
               label75: {
                  int var11 = var7;
                  if (var4 == 0) {
                     if (var7 == 0) {
                        break label75;
                     }

                     var11 = (var10.containsKey(var8) ? 1 : 0);
                  }

                  label76: {
                     if (var4 == 0) {
                        if (var11 != 0) {
                           var10.put(var8, var3);
                           if (var4 == 0) {
                              break label74;
                           }
                        }

                        var12 = this;
                        if (var4 != 0) {
                           break label76;
                        }

                        var11 = this.Q;
                     }

                     if (var11 < 131072) {
                        var10.put(var8, var3);
                        this.Q++;
                        if (var4 == 0) {
                           break label74;
                        }
                     }

                     var12 = this;
                  }

                  var12.j();
                  if (var4 == 0) {
                     break label74;
                  }
               }

               if (var10.remove(var8) == null) {
                  return;
               }

               this.Q--;
            }

            this.O = true;
         }
      }
   }

   private void j() {
      int var1 = __$h.e;
      ji var10000 = this;
      if (var1 == 0) {
         if (this.F) {
            return;
         }

         var10000 = this;
      }

      var10000.F = true;
      gw.C("ESP", "Block ESP reached its {} match ceiling; nearer chunks keep their matches", new Object[]{131072});
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void tick(com.larpclient.loader.ft.v var1) {
      int var31 = 0;
      int var36 = 0;
      int var37 = 0;
      int var38 = 0;
      int var2;
      Minecraft var3;
      ji var10000;
      label379: {
         var2 = __$h.e;
         var3 = Minecraft.getInstance();
         if (var2 == 0) {
            if (this.X != var3.level) {
               this.start(var3.level);
            }

            var10000 = this;
            if (var2 != 0) {
               break label379;
            }

            this.a++;
         }

         if (var1.selectionRevision() != this.A) {
            this.A = var1.selectionRevision();
            if (var2 == 0) {
               this.s = var1.targets();
               this.c();
               this.Z.clear();
               this.U = var1.range();
               if (!this.s.isEmpty()) {
                  this.X();
               }

               this.n = this.a;
            }

            gw.a("ESP", "Block ESP selection changed; {} block types, rescanning loaded terrain", new Object[]{this.s.size()});
         }

         var10000 = this;
      }

      int var29 = (var10000.s.isEmpty() ? 1 : 0);
      if (var2 == 0) {
         if (var29 != 0) {
            this.f = List.of();
            return;
         }

         double var41;
         var29 = (var41 = var1.range() - this.U) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
      }

      label368: {
         label381: {
            if (var2 == 0) {
               if (var29 != 0) {
                  this.U = var1.range();
                  this.X();
                  this.O = true;
                  if (var2 == 0) {
                     break label368;
                  }
               }

               var10000 = this;
               if (var2 != 0) {
                  break label381;
               }

               var29 = this.a % 20;
            }

            if (var29 != 0) {
               break label368;
            }

            var10000 = this;
         }

         var10000.X();
      }

      long var4 = q2.W();
      boolean var19 = false /* VF: Semaphore variable */;

      short var10001;
      try {
         var19 = true;
         this.z();
         var31 = 19620;
         var10001 = 12437;
         var19 = false;
      } finally {
         if (var19) {
            q2.h(a(19618, 7351), var4);
         }
      }

      label383: {
         q2.h(a(var31, var10001), var4);
         var10000 = this;
         if (var2 == 0) {
            if (this.E) {
               break label383;
            }

            var10000 = this;
         }

         if (var2 == 0) {
            if (var10000.T != null) {
               break label383;
            }

            var10000 = this;
         }

         label384: {
            if (var2 == 0) {
               if (!var10000.p.isEmpty()) {
                  break label383;
               }

               var10000 = this;
               if (var2 != 0) {
                  break label384;
               }

               this.E = true;
               var10000 = this;
            }

            if (var10000.e) {
               break label383;
            }

            var10000 = this;
         }

         var10000.e = true;
         gw.a("ESP", "Block ESP scanned {} loaded chunks in {} ticks; {} matches{}", new Object[]{this.o.size(), this.a - this.n, this.Q, this.F ? " (ceiling reached)" : ""});
      }

      LocalPlayer var6 = var3.player;
      double var42;
      int var34 = (var42 = Math.abs(var6.getX() - this.B) + Math.abs(var6.getY() - this.b) + Math.abs(var6.getZ() - this.m) - 1.0) == 0.0
         ? 0
         : (var42 < 0.0 ? -1 : 1);
      if (var2 == 0) {
         var34 = var34 > 0 ? 1 : 0;
      }

      int var7 = var34;
      int var8 = this.a - this.V;
      int var35 = (this.E ? 1 : 0);
      if (var2 == 0) {
         var35 = this.E ? 3 : 10;
      }

      label387: {
         int var9 = var35;
         var36 = (this.O ? 1 : 0);
         label327:
         if (var2 == 0) {
            if (this.O) {
               var36 = var8;
               if (var2 != 0) {
                  break label327;
               }

               if (var8 >= var9) {
                  break label387;
               }
            }

            var36 = var7;
         }

         if (var2 == 0) {
            if (var36 == 0) {
               return;
            }

            var36 = var8;
         }

         if (var36 < 10) {
            return;
         }
      }

      var4 = q2.W();
      boolean var15 = false /* VF: Semaphore variable */;

      label311: {
         label310: {
            try {
               var15 = true;
               this.I(var1);
               var38 = 19636;
               var10001 = -15712;
               var15 = false;
               break label310;
            } catch (RuntimeException var21) {
               this.f = List.of();
               gw.f("ESP", "Block ESP cluster rebuild failed; markers cleared until the next change", var21);
               var37 = 19643;
               var10001 = 5095;
               var15 = false;
            } finally {
               if (var15) {
                  q2.h(a(19643, 5095), var4);
               }
            }

            q2.h(a(var37, var10001), var4);
            break label311;
         }

         q2.h(a(var38, var10001), var4);
      }

      this.O = false;
      this.V = this.a;
      this.B = var6.getX();
      this.b = var6.getY();
      this.m = var6.getZ();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void X() {
      ji var14 = null;
      ji var15 = null;
      int var10000 = __$h.e;
      LongArrayList var2 = new LongArrayList(this.o.keySet());
      int var3 = 0;
      int var1 = var10000;

      while (true) {
         if (var3 < var2.size()) {
            long var4 = var2.getLong(var3);
            if (var1 != 0) {
               break;
            }

            label126: {
               var14 = this;
               label125:
               if (var1 == 0) {
                  if (this.W(var4)) {
                     var14 = this;
                     if (var1 != 0) {
                        break label125;
                     }

                     if (this.X.getChunkSource().getChunkNow(b(var4), m(var4)) != null) {
                        break label126;
                     }
                  }

                  var14 = this;
               }

               var14.z(var4);
            }

            var3++;
            if (var1 == 0) {
               continue;
            }
         }

         var15 = this;
         label103:
         if (var1 == 0) {
            label111:
            if (this.T != null) {
               ji var16 = this;
               if (var1 == 0) {
                  if (this.W(this.c)) {
                     var15 = this;
                     if (var1 != 0) {
                        break label103;
                     }

                     if (this.X.getChunkSource().getChunkNow(b(this.c), m(this.c)) == this.T) {
                        break label111;
                     }
                  }

                  this.F(this.c, true);
                  var16 = this;
               }

               var16.q();
            }

            var15 = this;
         }

         var15.p.removeIf(var1x -> {
            int var2x = __$h.e;
            boolean var10000x = this.W(var1x);
            if (var2x == 0) {
               var10000x = !var10000x || this.X.getChunkSource().getChunkNow(b(var1x), m(var1x)) == null;
            }

            boolean var3x = var10000x;
            var10000x = var3x;
            if (var2x == 0) {
               if (var3x) {
                  this.J.remove(var1x);
               }

               var10000x = var3x;
            }

            return var10000x;
         });
         break;
      }

      LocalPlayer var12 = Minecraft.getInstance().player;
      int var13 = var12.getBlockX() >> 4;
      int var5 = var12.getBlockZ() >> 4;
      int var6 = this.g();
      LongArrayList var7 = new LongArrayList();
      int var8 = var13 - var6;

      label98:
      while (true) {
         var10000 = var8;

         int var10001;
         label95:
         while (true) {
            if (var10000 <= var13 + var6) {
               var10000 = var5;
               var10001 = var6;
               if (var1 != 0) {
                  break;
               }

               int var9 = var5 - var6;

               while (var9 <= var5 + var6) {
                  var10000 = var8;
                  if (var1 != 0) {
                     continue label95;
                  }

                  long var10 = h(var8, var9);
                  if (var1 == 0) {
                     label84:
                     if (!this.o.containsKey(var10)) {
                        ji var19 = this;
                        if (var1 == 0) {
                           if (this.J.contains(var10)) {
                              break label84;
                           }

                           var19 = this;
                        }

                        if (var1 == 0) {
                           if (var19.T != null) {
                              var19 = this;
                              if (var1 == 0) {
                                 if (this.c == var10) {
                                    break label84;
                                 }

                                 var19 = this;
                              }
                           } else {
                              var19 = this;
                           }
                        }

                        if (var19.X.getChunkSource().getChunkNow(var8, var9) != null) {
                           var7.add(var10);
                        }
                     }

                     var9++;
                  }

                  if (var1 != 0) {
                     break;
                  }
               }

               var8++;
               if (var1 == 0) {
                  continue label98;
               }
            }

            var7.sort((var2x, var4x) -> Long.compare(D(var2x, var13, var5), D(var4x, var13, var5)));
            var8 = 0;
            var10000 = var8;
            var10001 = var7.size();
            break;
         }

         while (var10000 < var10001) {
            this.F(var7.getLong(var8), false);
            var8++;
            if (var1 != 0) {
               return;
            }

            var10000 = var8;
            var10001 = var7.size();
         }

         return;
      }
   }

   private static long D(long var0, int var2, int var3) {
      long var4 = b(var0) - var2;
      long var6 = m(var0) - var3;
      return var4 * var4 + var6 * var6;
   }

   private void z() {
      ji var13 = null;
      int var2 = 0;
      int var1 = __$h.e;

      label141:
      while (true) {
         int var10000 = var2;

         while (true) {
            if (var10000 >= 49152) {
               return;
            }

            var13 = this;
            if (var1 != 0) {
               break;
            }

            if (this.T == null) {
               Object var14 = this;
               if (var1 == 0) {
                  if (this.p.isEmpty()) {
                     return;
                  }

                  var14 = this.p.pollFirst();
               }

               long var3 = (Long)var14;
               var10000 = (this.J.remove(var3) ? 1 : 0);
               if (var1 != 0) {
                  continue;
               }

               LevelChunk var5 = this.X.getChunkSource().getChunkNow(b(var3), m(var3));
               if (var5 == null) {
                  continue label141;
               }

               ji var15 = this;
               if (var1 == 0) {
                  if (!this.W(var3)) {
                     continue label141;
                  }

                  this.T = var5;
                  this.c = var3;
                  this.I = new Long2ObjectOpenHashMap();
                  var15 = this;
               }

               var15.j = this.D = 0;
            }

            var13 = this;
            break;
         }

         LevelChunkSection[] var11;
         label127: {
            var11 = var13.T.getSections();
            if (var1 == 0) {
               if (this.j < var11.length) {
                  break label127;
               }

               this.z(this.c);
               this.o.put(this.c, this.I);
               this.Q = this.Q + this.I.size();
               this.O = true;
               this.q();
            }

            if (var1 == 0) {
               continue;
            }
         }

         LevelChunkSection var16 = var11[this.j];

         int var8;
         int var9;
         label120:
         while (true) {
            LevelChunkSection var4;
            label97: {
               var4 = var16;
               ji var17 = this;
               if (var1 == 0) {
                  label83:
                  if (this.D == 0) {
                     var2 += 16;
                     if (var1 == 0) {
                        label89:
                        if (var4 != null) {
                           LevelChunkSection var18 = var4;
                           if (var1 == 0) {
                              if (var4.hasOnlyAir()) {
                                 break label89;
                              }

                              var18 = var4;
                           }

                           var10000 = (var18.maybeHas(var1x -> this.s.containsKey(var1x.getBlock())) ? 1 : 0);
                           if (var1 != 0) {
                              break label97;
                           }

                           if (var10000 != 0) {
                              break label83;
                           }
                        }

                        this.j++;
                     }

                     if (var1 == 0) {
                        continue label141;
                     }
                  }

                  var17 = this;
               }

               var10000 = var17.T.getPos().getMinBlockX();
            }

            int var12 = var10000;
            int var6 = this.T.getPos().getMinBlockZ();
            int var7 = this.T.getSectionYFromSectionIndex(this.j) << 4;
            var8 = this.D;
            var9 = Math.min(4096, this.D + Math.max(1, 49152 - var2));

            while (true) {
               if (this.D >= var9) {
                  break label120;
               }

               var16 = var4;
               if (var1 != 0) {
                  break;
               }

               label152: {
                  BlockState var10 = var4.getBlockState(this.D & 15, this.D >> 8, this.D >> 4 & 15);
                  ji var20 = this;
                  if (var1 == 0) {
                     if (!this.s.containsKey(var10.getBlock())) {
                        break label152;
                     }

                     var20 = this;
                  }

                  label109:
                  if (var1 == 0) {
                     if (var20.Q + this.I.size() >= 131072) {
                        this.j();
                        if (var1 == 0) {
                           break label109;
                        }
                     }

                     this.I.put(BlockPos.asLong(var12 + (this.D & 15), var7 + (this.D >> 8), var6 + (this.D >> 4 & 15)), var10);
                  }
               }

               this.D++;
               if (var1 != 0) {
                  break label120;
               }
            }
         }

         label76: {
            var2 += var9 - var8;
            if (var1 == 0) {
               if (this.D < 4096) {
                  break label76;
               }

               this.j++;
            }

            this.D = 0;
         }

         if (var1 != 0) {
            return;
         }
      }
   }

   private void I(com.larpclient.loader.ft.v var1) {
      int var42 = 0;
      Entry var59 = null;
      LocalPlayer var3 = Minecraft.getInstance().player;
      double var4 = var3.getX();
      double var6 = var3.getY();
      int var10000 = __$h.e;
      double var8 = var3.getZ();
      double var10 = var1.range();
      double var12 = var10 * var10;
      int var14 = Math.max(1, var1.maxBlocks());
      int[] var15 = new int[(int)Math.ceil(var10) + 2];
      int var2 = var10000;
      LongArrayList var16 = new LongArrayList();
      ArrayList var17 = new ArrayList();
      IntArrayList var18 = new IntArrayList();
      ObjectIterator var19 = this.o.long2ObjectEntrySet().iterator();

      label229:
      while (true) {
         if (var19.hasNext()) {
            Entry var20 = (Entry)var19.next();
            long var21 = var20.getLongKey();
            double var23 = Math.max(0.0, Math.abs(var4 - (b(var21) * 16 + 8)) - 8.0);
            double var25 = Math.max(0.0, Math.abs(var8 - (m(var21) * 16 + 8)) - 8.0);
            double var71;
            var10000 = (var71 = var23 * var23 + var25 * var25 - var12) == 0.0 ? 0 : (var71 < 0.0 ? -1 : 1);
            if (var2 != 0) {
               break;
            }

            label234: {
               if (var2 == 0) {
                  if (var10000 > 0) {
                     continue;
                  }

                  var59 = var20;
                  if (var2 != 0) {
                     break label234;
                  }

                  var10000 = (((Long2ObjectOpenHashMap)var20.getValue()).isEmpty() ? 1 : 0);
               }

               if (var10000 != 0) {
                  continue;
               }

               var59 = var20.getValue();
            }

            ObjectIterator var27 = ((Long2ObjectOpenHashMap)var59).long2ObjectEntrySet().iterator();

            while (var27.hasNext()) {
               Entry var28 = (Entry)var27.next();
               long var29 = var28.getLongKey();
               double var31 = BlockPos.getX(var29) + 0.5 - var4;
               if (var2 != 0) {
                  continue label229;
               }

               double var33 = BlockPos.getY(var29) + 0.5 - var6;
               double var35 = BlockPos.getZ(var29) + 0.5 - var8;
               double var37 = var31 * var31 + var33 * var33 + var35 * var35;
               double var72;
               var10000 = (var72 = var37 - var12) == 0.0 ? 0 : (var72 < 0.0 ? -1 : 1);
               if (var2 == 0) {
                  if (var10000 > 0) {
                     continue;
                  }

                  var10000 = Math.min(var15.length - 1, (int)Math.sqrt(var37));
               }

               int var39 = var10000;
               var15[var39]++;
               var16.add(var29);
               var17.add((BlockState)var28.getValue());
               var18.add(var39);
               if (var2 != 0) {
                  break;
               }
            }

            if (var2 == 0) {
               continue;
            }
         }

         var10000 = var15.length;
         break;
      }

      int var43;
      label237: {
         var42 = var10000;
         var43 = 0;
         var10000 = var16.size();
         if (var2 == 0) {
            if (var10000 <= var14) {
               break label237;
            }

            var10000 = 0;
         }

         int var44 = var10000;
         int var22 = 0;

         while (var22 < var15.length) {
            var10000 = var44;
            if (var2 == 0) {
               if (var44 + var15[var22] >= var14) {
                  var42 = var22;
                  var43 = var14 - var44;
                  if (var2 == 0) {
                     break;
                  }
               }

               var10000 = var44 + var15[var22];
            }

            var44 = var10000;
            var22++;
            if (var2 != 0) {
               break;
            }
         }
      }

      Long2ObjectOpenHashMap var45 = new Long2ObjectOpenHashMap(Math.min(var16.size(), var14) * 2);
      int var46 = 0;

      while (var46 < var16.size()) {
         label176: {
            label240: {
               int var48 = var18.getInt(var46);
               var10000 = var48;
               if (var2 == 0) {
                  if (var48 < var42) {
                     break label240;
                  }

                  var10000 = var48;
               }

               if (var2 == 0) {
                  if (var10000 != var42) {
                     break label176;
                  }

                  var10000 = var43--;
               }

               if (var10000 <= 0) {
                  break label176;
               }
            }

            var45.put(var16.getLong(var46), (BlockState)var17.get(var46));
         }

         var46++;
         if (var2 != 0) {
            break;
         }
      }

      ArrayList var47 = new ArrayList();
      LongOpenHashSet var49 = new LongOpenHashSet(var45.size() * 2);
      LongArrayList var24 = new LongArrayList();
      ObjectIterator var50 = var45.long2ObjectEntrySet().iterator();

      label159:
      while (var50.hasNext()) {
         Entry var26 = (Entry)var50.next();
         long var64 = var26.getLongKey();

         LongOpenHashSet var30;
         Block var52;
         label154:
         while (true) {
            long var51 = var64;
            if (var2 != 0) {
               return;
            }

            Object var65 = var49;
            if (var2 == 0) {
               if (!var49.add(var51)) {
                  continue label159;
               }

               var65 = var26.getValue();
            }

            var52 = ((BlockState)var65).getBlock();
            var30 = new LongOpenHashSet();
            var24.clear();
            var24.add(var51);
            var30.add(var51);

            label152:
            while (true) {
               if (var24.isEmpty()) {
                  break label154;
               }

               long var53 = var24.removeLong(var24.size() - 1);
               int var54 = BlockPos.getX(var53);
               int var34 = BlockPos.getY(var53);
               var64 = var53;
               if (var2 != 0) {
                  break;
               }

               int var55 = BlockPos.getZ(var53);
               int var36 = -1;

               while (var36 <= 1) {
                  if (var2 != 0) {
                     continue label152;
                  }

                  int var56 = -1;

                  label145: {
                     label144:
                     while (true) {
                        int var66 = var56;
                        int var10001 = 1;

                        label142:
                        while (true) {
                           if (var66 > var10001) {
                              break label144;
                           }

                           if (var2 != 0) {
                              break label145;
                           }

                           int var38 = -1;

                           while (var38 <= 1) {
                              label136: {
                                 label247: {
                                    var66 = var36;
                                    var10001 = var56;
                                    if (var2 == 0) {
                                       var66 = var36 | var56;
                                       var10001 = var38;
                                       if (var2 != 0) {
                                          continue label142;
                                       }

                                       if ((var66 | var38) == 0) {
                                          break label247;
                                       }

                                       var66 = var54 + var36;
                                       var10001 = var34 + var56;
                                    }

                                    long var57 = BlockPos.asLong(var66, var10001, var55 + var38);
                                    if (var2 != 0) {
                                       break label136;
                                    }

                                    BlockState var41 = (BlockState)var45.get(var57);
                                    label128:
                                    if (var41 != null && var41.getBlock() == var52) {
                                       LongOpenHashSet var68 = var49;
                                       long var70 = var57;
                                       if (var2 == 0) {
                                          if (!var49.add(var57)) {
                                             break label128;
                                          }

                                          var68 = var30;
                                          var70 = var57;
                                       }

                                       var68.add(var70);
                                       var24.add(var57);
                                    }
                                 }

                                 var38++;
                              }

                              if (var2 != 0) {
                                 break;
                              }
                           }

                           var56++;
                           if (var2 != 0) {
                              break label144;
                           }
                           break;
                        }
                     }

                     var36++;
                  }

                  if (var2 != 0) {
                     break;
                  }
               }

               if (var2 != 0) {
                  break label154;
               }
            }
         }

         var47.add(this.k(var52, this.s.getOrDefault(var52, 16777215), var30, var45, var4, var6, var8));
         if (var2 != 0) {
            break;
         }
      }

      var47.sort(Comparator.comparingDouble(var6x -> var6x.nearest().distanceToSqr(var4, var6, var8)));
      this.f = List.copyOf(var47);
   }

   private ji.y k(Block var1, int var2, LongOpenHashSet var3, Long2ObjectOpenHashMap<BlockState> var4, double var5, double var7, double var9) {
      AABB var32 = null;
      LongOpenHashSet var12 = new LongOpenHashSet();
      ArrayList var13 = new ArrayList();
      AABB[] var14 = new AABB[var3.size()];
      int var10000 = __$h.e;
      long var15 = 0L;
      double var17 = Double.MAX_VALUE;
      AABB var19 = null;
      MutableBlockPos var20 = new MutableBlockPos();
      int var11 = var10000;
      int var21 = 0;
      LongIterator var22 = var3.iterator();

      while (var22.hasNext()) {
         long var23;
         VoxelShape var25;
         label48: {
            var23 = var22.nextLong();
            var20.set(BlockPos.getX(var23), BlockPos.getY(var23), BlockPos.getZ(var23));
            var25 = ((BlockState)var4.get(var23)).getShape(this.X, var20);
            VoxelShape var31 = var25;
            if (var11 == 0) {
               if (var25.isEmpty()) {
                  var32 = new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
                  break label48;
               }

               var31 = var25;
            }

            var32 = var31.bounds();
         }

         AABB var26;
         var26 = var32.move(var20);
         var14[var21++] = var26;
         boolean var33 = var25.isEmpty();
         label41:
         if (var11 == 0) {
            if (!var33) {
               var33 = Block.isShapeFullBlock(var25);
               if (var11 != 0) {
                  break label41;
               }

               if (var33) {
                  var12.add(var23);
                  if (var11 == 0) {
                     break label41;
                  }
               }
            }

            var13.add(var26);
         }

         label31: {
            double var27 = var26.getCenter().distanceToSqr(var5, var7, var9);
            if (var11 == 0) {
               if (!(var27 < var17)) {
                  break label31;
               }

               var17 = var27;
               var15 = var23;
            }

            var19 = var26;
         }

         if (var11 != 0) {
            break;
         }
      }

      Vec3 var29 = var19.getCenter();
      Vec3 var30 = new Vec3(var29.x, var19.maxY + 0.25, var29.z);
      return new ji.y(((BlockState)var4.get(var15)).getBlock(), var2, var3.size(), var29, var30, var3, o(var12), F(var12), var13.toArray(AABB[]::new), var14);
   }

   public static int[] F(LongOpenHashSet var0) {
      int var10000 = __$h.e;
      IntArrayList var2 = new IntArrayList();
      int var1 = var10000;
      LongIterator var3 = var0.iterator();

      while (var3.hasNext()) {
         long var4 = var3.nextLong();
         Direction[] var6 = y;
         int var7 = var6.length;
         int var8 = 0;

         while (true) {
            if (var8 < var7) {
               label29: {
                  Direction var9 = var6[var8];
                  if (var1 == 0) {
                     if (var1 != 0) {
                        break;
                     }

                     if (var0.contains(BlockPos.offset(var4, var9))) {
                        break label29;
                     }

                     var2.add(BlockPos.getX(var4));
                     var2.add(BlockPos.getY(var4));
                     var2.add(BlockPos.getZ(var4));
                  }

                  var2.add(var9.ordinal());
               }

               var8++;
               if (var1 == 0) {
                  continue;
               }
            }

            if (var1 != 0) {
               return var2.toIntArray();
            }
            break;
         }
      }

      return var2.toIntArray();
   }

   public static double[] o(LongOpenHashSet var0) {
      LongOpenHashSet[] var2 = new LongOpenHashSet[]{new LongOpenHashSet(), new LongOpenHashSet(), new LongOpenHashSet()};
      int var10000 = __$h.e;
      LongIterator var3 = var0.iterator();
      int var1 = var10000;

      label139:
      while (var3.hasNext()) {
         long var4 = var3.nextLong();
         int var6 = BlockPos.getX(var4);
         int var7 = BlockPos.getY(var4);
         int var8 = BlockPos.getZ(var4);
         Direction[] var9 = y;
         int var10 = var9.length;
         int var11 = 0;

         while (true) {
            if (var11 < var10) {
               Direction[] var34 = var9;
               int var10001 = var11;

               label132:
               while (true) {
                  Direction var12 = var34[var10001];
                  if (var1 != 0) {
                     continue label139;
                  }

                  if (var0.contains(BlockPos.offset(var4, var12))) {
                     break;
                  }

                  Direction[] var13 = y;
                  int var14 = var13.length;
                  int var15 = 0;

                  while (true) {
                     if (var15 >= var14) {
                        break label132;
                     }

                     var34 = var13;
                     var10001 = var15;
                     if (var1 != 0) {
                        break;
                     }

                     Direction var16 = var13[var15];
                     label127:
                     if (var16.getAxis() != var12.getAxis()) {
                        long var17 = BlockPos.offset(var4, var16);
                        var10000 = (var0.contains(var17) ? 1 : 0);
                        label125:
                        if (var1 == 0) {
                           if (var10000 != 0) {
                              var10000 = (var0.contains(BlockPos.offset(var17, var12)) ? 1 : 0);
                              if (var1 != 0) {
                                 break label125;
                              }

                              if (var10000 == 0) {
                                 break label127;
                              }
                           }

                           var10000 = 3 - var12.getAxis().ordinal() - var16.getAxis().ordinal();
                        }

                        int var19 = var10000;
                        int var20 = var6 + i(var12, var16, Axis.X);
                        int var21 = var7 + i(var12, var16, Axis.Y);
                        int var22 = var8 + i(var12, var16, Axis.Z);
                        var2[var19].add(BlockPos.asLong(var20, var21, var22));
                     }

                     var15++;
                     if (var1 != 0) {
                        break label132;
                     }
                  }
               }

               var11++;
               if (var1 == 0) {
                  continue;
               }
            }

            if (var1 != 0) {
               break label139;
            }
            break;
         }
      }

      DoubleArrayList var23 = new DoubleArrayList();
      int var24 = 0;

      while (var24 < 3) {
         var10000 = var24;
         if (var1 == 0) {
            var10000 = var24 == 0 ? 1 : 0;
         }

         int var5 = var10000;
         var10000 = var24;
         if (var1 == 0) {
            var10000 = var24 == 1 ? 1 : 0;
         }

         int var25 = var10000;
         var10000 = var24;
         if (var1 == 0) {
            var10000 = var24 == 2 ? 1 : 0;
         }

         int var26 = var10000;
         LongOpenHashSet var27 = var2[var24];
         LongIterator var28 = var27.iterator();

         while (true) {
            if (var28.hasNext()) {
               long var29 = var28.nextLong();
               if (var1 != 0) {
                  break;
               }

               int var30 = BlockPos.getX(var29);
               int var31 = BlockPos.getY(var29);
               int var32 = BlockPos.getZ(var29);
               byte var39 = (byte)(var27.contains(BlockPos.asLong(var30 - var5, var31 - var25, var32 - var26)) ? 1 : 0);
               if (var1 == 0) {
                  if (var39 != 0) {
                     continue;
                  }

                  var39 = 1;
               }

               int var33 = var39;

               label90: {
                  while (var27.contains(BlockPos.asLong(var30 + var5 * var33, var31 + var25 * var33, var32 + var26 * var33))) {
                     var33++;
                     if (var1 != 0) {
                        break label90;
                     }

                     if (var1 != 0) {
                        break;
                     }
                  }

                  var23.add(var30);
                  var23.add(var31);
                  var23.add(var32);
                  var23.add(var30 + var5 * var33);
                  var23.add(var31 + var25 * var33);
                  var23.add(var32 + var26 * var33);
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var24++;
            break;
         }

         if (var1 != 0) {
            break;
         }
      }

      return var23.toDoubleArray();
   }

   private static int i(Direction var0, Direction var1, Axis var2) {
      int var3 = __$h.e;
      Direction var10000 = var0;
      if (var3 == 0) {
         if (var0.getAxis() == var2) {
            return var0.getAxisDirection() == AxisDirection.POSITIVE ? 1 : 0;
         }

         var10000 = var1;
      }

      if (var3 == 0) {
         if (var10000.getAxis() != var2) {
            return 0;
         }

         var10000 = var1;
      }

      return var10000.getAxisDirection() == AxisDirection.POSITIVE ? 1 : 0;
   }

   private static int b(com.larpclient.loader.ft.v var0, ji.y var1, double var2) {
      int var10000 = __$h.e;
      int var5 = 0xFF000000 | var1.rgb();
      int var4 = var10000;
      com.larpclient.loader.ft.v var6 = var0;
      if (var4 == 0) {
         if (var0.blockColors()) {
            return gb.b(var5, q6.o(var2, var0.range()));
         }

         var6 = var0;
      }

      return var6.style().l(var5, var2, var0.range(), 1.0, var1.block().hashCode());
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void draw(com.larpclient.loader.ft.v var1) {
      int var39 = 0;
      String var42 = null;
      int var44 = 0;
      String var45 = null;
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      ji var38 = this;
      if (var2 == 0) {
         if (this.X != var3.level) {
            return;
         }

         var38 = this;
      }

      if (!var38.f.isEmpty()) {
         long var4 = q2.W();
         boolean var27 = false /* VF: Semaphore variable */;

         short var46;
         label292: {
            try {
               var27 = true;
               Camera var6 = var3.gameRenderer.mainCamera();
               Vec3 var7 = var6.position();
               q6 var8 = var1.style();
               boolean var9 = var8.E();
               String var10 = var1.mode();
               Vec3 var11 = var1.tracers() ? op.j(var7, var6.rotation(), var3.player.position(), var1.tracerOrigin()) : null;
               int var12 = 0;
               int var13 = 0;

               for (ji.y var15 : this.f) {
                  if (var2 != 0) {
                     var27 = false;
                     return;
                  }

                  double var16 = var3.player.position().distanceTo(var15.nearest());
                  double var47;
                  var10000 = (var47 = var16 - var1.range()) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
                  if (var2 == 0) {
                     if (var10000 >= 0) {
                        continue;
                     }

                     var10000 = b(var1, var15, var16);
                  }

                  label273: {
                     int var18;
                     label274: {
                        label275: {
                           label276: {
                              label244: {
                                 label277: {
                                    label278: {
                                       label279: {
                                          var18 = var10000;
                                          var10000 = var18;
                                          if (var2 == 0) {
                                             if (var18 >>> 24 == 0) {
                                                continue;
                                             }

                                             var42 = var10;
                                             if (var2 != 0) {
                                                break label279;
                                             }

                                             var10000 = (var10.equals("Box") ? 1 : 0);
                                          }

                                          if (var10000 != 0) {
                                             break label278;
                                          }

                                          var42 = var10;
                                       }

                                       var45 = "Corners";
                                       if (var2 != 0) {
                                          break label244;
                                       }

                                       if (!var42.equals(var45)) {
                                          break label277;
                                       }
                                    }

                                    for (AABB var22 : var15.boxes()) {
                                       var8.m(var22.inflate(0.003), var10, var18);
                                       if (var2 != 0) {
                                          break label275;
                                       }

                                       if (var2 != 0) {
                                          break;
                                       }
                                    }

                                    if (var2 == 0) {
                                       break label276;
                                    }
                                 }

                                 var42 = var10;
                                 var45 = "Filled";
                              }

                              boolean var30 = var42.equals(var45);
                              if (var2 == 0) {
                                 if (var30) {
                                    M(var15, gb.b(var18, var8.J()), var9);
                                 }

                                 j(var15, var18, var8.V(), var9, var7);
                              }

                              for (AABB var23 : var15.partial()) {
                                 if (var2 != 0) {
                                    break label275;
                                 }

                                 var8.m(var23.inflate(0.003), var30 ? "Filled" : "Box", var18);
                                 if (var2 != 0) {
                                    break;
                                 }
                              }
                           }

                           var10000 = var13;
                           if (var2 != 0) {
                              break label274;
                           }

                           var13 += var15.count();
                        }

                        if (var11 == null) {
                           break label273;
                        }

                        double var48;
                        var10000 = (var48 = var16 - var1.tracerRange()) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
                     }

                     if (var2 == 0) {
                        if (var10000 > 0) {
                           break label273;
                        }

                        var10000 = var12;
                     }

                     if (var10000 < var1.tracerLimit()) {
                        var12++;
                        var8.B(var11, var15.nearest(), var18);
                     }
                  }

                  if (var2 != 0) {
                     break;
                  }
               }

               q2.i("BlockESP blocks", var13);
               var44 = 19639;
               var46 = -23455;
               var27 = false;
               break label292;
            } catch (RuntimeException var28) {
               gw.f("ESP", "Block overlay failed", var28);
               var39 = 19619;
               var46 = 13357;
               var27 = false;
            } finally {
               if (var27) {
                  q2.h(a(19619, 13357), var4);
               }
            }

            q2.h(a(var39, var46), var4);
            return;
         }

         q2.h(a(var44, var46), var4);
      }
   }

   private static void M(ji.y var0, int var1, boolean var2) {
      int var3 = __$h.e;
      int var10000 = var1;
      if (var3 == 0) {
         if (var1 >>> 24 == 0) {
            return;
         }

         var10000 = var1;
      }

      GizmoStyle var4 = GizmoStyle.fill(var10000);
      int[] var5 = var0.faces();
      byte var6 = 0;

      while (var6 < var5.length) {
         Vec3 var7 = new Vec3(var5[var6] - 0.003, var5[var6 + 1] - 0.003, var5[var6 + 2] - 0.003);
         Vec3 var8 = new Vec3(var5[var6] + 1 + 0.003, var5[var6 + 1] + 1 + 0.003, var5[var6 + 2] + 1 + 0.003);
         GizmoProperties var9 = Gizmos.addGizmo(RectGizmo.fromCuboidFace(var7, var8, y[var5[var6 + 3]], var4));
         if (var3 == 0) {
            if (var2) {
               var9.setAlwaysOnTop();
            }

            var6 += 4;
         }

         if (var3 != 0) {
            break;
         }
      }
   }

   private static void j(ji.y var0, int var1, float var2, boolean var3, Vec3 var4) {
      double[] var6 = var0.lines();
      byte var7 = 0;
      int var5 = __$h.e;

      while (var7 < var6.length) {
         label23: {
            Vec3 var8;
            Vec3 var9;
            label22: {
               var8 = new Vec3(var6[var7], var6[var7 + 1], var6[var7 + 2]);
               var9 = new Vec3(var6[var7 + 3], var6[var7 + 4], var6[var7 + 5]);
               if (var5 == 0) {
                  if (!var3) {
                     break label22;
                  }

                  Gizmos.line(var8, var9, var1, var2).setAlwaysOnTop();
               }

               if (var5 == 0) {
                  break label23;
               }
            }

            Gizmos.line(C(var8, var4), C(var9, var4), var1, var2);
         }

         var7 += 6;
         if (var5 != 0) {
            break;
         }
      }
   }

   private static Vec3 C(Vec3 var0, Vec3 var1) {
      double var3 = var1.x - var0.x;
      int var2 = __$h.e;
      double var5 = var1.y - var0.y;
      double var7 = var1.z - var0.z;
      double var9 = Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
      double var10000 = var9;
      if (var2 == 0) {
         if (var9 < 1.0E-6) {
            return var0;
         }

         var10000 = Math.min(0.012, var9 * 0.5) / var9;
      }

      double var11 = var10000;
      return new Vec3(var0.x + var3 * var11, var0.y + var5 * var11, var0.z + var7 * var11);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void renderLabels(com.larpclient.loader.ft.v var1, GuiGraphicsExtractor var2) {
      java.lang.String var50 = null;
      float[] var3x = null;
      int var46 = 0;
      ArrayList var51 = null;
      String var54 = null;
      int var10000 = __$h.e;
      Minecraft var4 = Minecraft.getInstance();
      int var3 = var10000;
      if (!this.f.isEmpty()) {
         long var5 = q2.W();
         boolean var37 = false /* VF: Semaphore variable */;

         label233: {
            short var10001;
            try {
               var37 = true;
               Camera var7 = var4.gameRenderer.mainCamera();
               Vec3 var8 = var7.position();
               Matrix4f var9 = var7.getViewRotationProjectionMatrix(new Matrix4f());
               Vector3f var10 = var7.rotation().transform(new Vector3f(0.0F, 1.0F, 0.0F));
               int var11 = var4.getWindow().getGuiScaledWidth();
               int var12 = var4.getWindow().getGuiScaledHeight();
               boolean var13 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
               float var14 = var1.labelScale();
               int var15 = var1.labelLimit();
               byte var16 = (byte)(var1.style().E() ? 1 : 0);
               ArrayList var17 = new ArrayList();
               ArrayList var18 = new ArrayList();

               label194: {
                  for (ji.y var20 : this.f) {
                     var10000 = var18.size();
                     if (var3 != 0) {
                        break label194;
                     }

                     if (var10000 >= var15) {
                        break;
                     }

                     double var21 = var4.player.position().distanceTo(var20.nearest());
                     double var48 = var21;
                     com.larpclient.loader.ft.v var52 = var1;
                     if (var3 == 0) {
                        if (var21 >= var1.range()) {
                           continue;
                        }

                        var48 = var21;
                        var52 = var1;
                     }

                     if (!(var48 > var52.labelRange())) {
                        t var23 = com.larpclient.m5.n(var20.anchor(), var8, var9, var10, var11, var12, var13);
                        if (var23 != null) {
                           int var24 = b(var1, var20, var21);
                           double var25 = (var24 >>> 24) / 255.0;
                           double var56;
                           var10000 = (var56 = var25 - 0.03) == 0.0 ? 0 : (var56 < 0.0 ? -1 : 1);
                           if (var3 == 0) {
                              if (var10000 < 0) {
                                 continue;
                              }

                              var10000 = var16;
                           }

                           label187: {
                              if (var3 == 0) {
                                 if (var10000 != 0) {
                                    break label187;
                                 }

                                 var10000 = (y(var8, var20) ? 1 : 0);
                              }

                              if (var10000 != 0) {
                                 continue;
                              }
                           }

                           label181: {
                              var50 = S(var20.block().getName().getString());
                              ji.y var53 = var20;
                              if (var3 == 0) {
                                 if (var20.count() <= 1) {
                                    var54 = "";
                                    break label181;
                                 }

                                 var53 = var20;
                              }

                              var54 = " x" + var53.count();
                           }

                           String var27 = var50 + var54;
                           MutableComponent var28 = Component.literal(var27 + " ").append(Component.literal((int)var21 + "m").withColor(14211288));
                           ItemStack var29 = var1.labelIcons() ? this.G(var20.block()) : ItemStack.EMPTY;
                           byte var55 = (byte)(var29.isEmpty() ? 1 : 0);
                           if (var3 == 0) {
                              var55 = (byte)(var55 != 0 ? 0 : 12);
                           }

                           int var30 = 3 + var55 + var4.font.width(var28) + 1;
                           float var31 = var23.x() - var30 * var14 / 2.0F;
                           float var32 = var23.y() - 12.0F * var14;
                           float[] var33 = new float[]{var31, var32, var31 + var30 * var14, var32 + 12.0F * var14};
                           if (var3 == 0) {
                              label172: {
                                 if (var1.labelOverlap()) {
                                    var51 = var17;
                                    if (var3 != 0) {
                                       break label172;
                                    }

                                    if (var17.stream().anyMatch(var1x -> {
                                       int var2x = __$h.e;
                                       float var10000x = var33[0];
                                       float var10001x = var1x[2];
                                       if (var2x == 0) {
                                          if (!(var10000x < var10001x + 1.0F)) {
                                             return false;
                                          }

                                          var10000x = var33[2] + 1.0F;
                                          var10001x = var1x[0];
                                       }

                                       label42: {
                                          if (var2x == 0) {
                                             if (!(var10000x > var10001x)) {
                                                return false;
                                             }

                                             var3x = var33;
                                             if (var2x != 0) {
                                                break label42;
                                             }

                                             var10000x = var33[1];
                                             var10001x = var1x[3] + 1.0F;
                                          }

                                          if (!(var10000x < var10001x)) {
                                             return false;
                                          }

                                          var3x = var33;
                                       }

                                       float var5x;
                                       int var4x = (var5x = var3x[3] + 1.0F - var1x[1]) == 0.0F ? 0 : (var5x < 0.0F ? -1 : 1);
                                       return (boolean)(var2x != 0 ? (var4x != 0) : var4x > 0);
                                    }) && var3 == 0) {
                                       continue;
                                    }
                                 }

                                 var17.add(var33);
                                 var51 = var18;
                              }

                              var51.add(new com.larpclient.loader.features.q8.ji.j(var23.x(), var23.y(), var30, var28, var29, var24 | 0xFF000000, var25));
                           }

                           if (var3 != 0) {
                              break;
                           }
                        }
                     }
                  }

                  var10000 = var18.size() - 1;
               }

               int var40 = var10000;

               while (var40 >= 0) {
                  D(var2, (com.larpclient.loader.features.q8.ji.j)var18.get(var40), var14);
                  if (var3 != 0) {
                     var37 = false;
                     return;
                  }

                  var40--;
                  if (var3 != 0) {
                     var37 = false;
                     break label233;
                  }
               }

               var37 = false;
               break label233;
            } catch (RuntimeException var38) {
               gw.f("ESP", "Block ESP name tags failed", var38);
               var46 = 19625;
               var10001 = 2942;
               var37 = false;
            } finally {
               if (var37) {
                  q2.h(a(19625, 2942), var5);
               }
            }

            q2.h(a(var46, var10001), var5);
            return;
         }

         q2.h("BlockESP labels", var5);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void D(GuiGraphicsExtractor var0, com.larpclient.loader.features.q8.ji.j var1, float var2) {
      int var10000 = __$h.e;
      Minecraft var4 = Minecraft.getInstance();
      int var3 = var10000;
      var0.pose().pushMatrix();
      boolean var8 = false /* VF: Semaphore variable */;

      try {
         var8 = true;
         var0.pose().translate(p(var1.x() - var1.width() * var2 / 2.0F), p(var1.y() - 12.0F * var2)).scale(var2);
         qo.M(var0, 0, 0, var1.width(), 12, gb.b(1073741824, var1.alpha()));
         qo.M(var0, 0, 0, 2, 12, gb.b(var1.accent(), var1.alpha()));
         byte var5 = 3;
         if (var3 != 0) {
            var8 = false;
            return;
         }

         if (!var1.icon().isEmpty()) {
            if (var1.alpha() > 0.5) {
               var0.pose().pushMatrix();
               var0.pose().translate(var5, 1.0F).scale(0.625F);
               var0.item(var1.icon(), 0, 0);
               var0.pose().popMatrix();
            }

            var5 += 12;
         }

         var0.text(var4.font, var1.line(), var5, 2, gb.b(-1, var1.alpha()), true);
         var8 = false;
      } finally {
         if (var8) {
            var0.pose().popMatrix();
         }
      }

      var0.pose().popMatrix();
   }

   private static String S(String var0) {
      int var10000 = __$h.e;
      Font var2 = Minecraft.getInstance().font;
      int var1 = var10000;
      Font var3 = var2;
      if (var1 == 0) {
         if (var2.width(var0) <= 160) {
            return var0;
         }

         var3 = var2;
      }

      return var3.plainSubstrByWidth(var0, 160 - var2.width("...")) + "...";
   }

   private static float p(float var0) {
      double var1 = Minecraft.getInstance().getWindow().getGuiScale();
      return (float)(Math.round(var0 * var1) / var1);
   }

   private static boolean y(Vec3 var0, ji.y var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      BlockHitResult var4 = var3.level
         .clip(new ClipContext(var0, var1.anchor(), net.minecraft.world.level.ClipContext.Block.COLLIDER, Fluid.NONE, var3.player));
      if (var4.getType() == Type.BLOCK) {
         boolean var5 = var1.members().contains(var4.getBlockPos().asLong());
         if (var2 != 0) {
            return var5;
         }

         if (!var5) {
            return true;
         }
      }

      return false;
   }

   private ItemStack G(Block var1) {
      return this.Z.computeIfAbsent(var1, var0 -> new ItemStack(var0.asItem()));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record y(
      Block block, int rgb, int count, Vec3 nearest, Vec3 anchor, LongOpenHashSet members, double[] lines, int[] faces, AABB[] partial, AABB[] boxes
   ) {
   }

   public static class j { public j(Object... args) {} 
    public static int x(Object... args) { return 0; }

    public static int width(Object... args) { return 0; }

    public static int y(Object... args) { return 0; }

    public static float alpha(Object... args) { return 0; }

    public static <T> T accent(Object... args) { return null; }

    public static boolean icon(Object... args) { return false; }

    public static <T> T line(Object... args) { return null; }
}
}
