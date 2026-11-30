package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.q6;
import com.larpclient.loader.i;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class _4 implements i {
   private static final int f = 32;
   private final List<_4.s> z = new ArrayList<>();
   private final PriorityQueue<_4.s> s = new PriorityQueue<>(((java.util.Comparator)null).comparingDouble(((com.larpclient.loader.features.q8._4)null).s::distanceSquared).reversed());
   private boolean y;
   private BlockPos O;
   private int A;
   private int F;
   private int u;
   private ClientLevel X;
   private static  String[] b;
   private static  String[] c;

   public void reset() {
      this.z.clear();
      this.s.clear();
      this.O = null;
      this.X = null;
      this.F = this.u = 0;
      this.y = false;
   }

   public void scan(com.larpclient.loader.i.z var1, Set<Block> var2) {
      int var24 = 0;
      int var3;
      Minecraft var4;
      int var5;
      _4 var21;
      label148: {
         label147: {
            label146: {
               int var10000 = __$h.e;
               var4 = Minecraft.getInstance();
               var5 = ((Double)var1.range().getValue()).intValue();
               var3 = var10000;
               BlockPos var6 = var4.player.blockPosition();
               if (var3 == 0) {
                  if (this.X == var4.level) {
                     var21 = this;
                     if (var3 != 0) {
                        break label146;
                     }

                     if (this.O != null) {
                        var21 = this;
                        if (var3 != 0) {
                           break label146;
                        }

                        if (this.A == var5) {
                           var21 = this;
                           if (var3 != 0) {
                              break label148;
                           }

                           if (!(this.O.distSqr(var6) > 64.0)) {
                              break label147;
                           }
                        }
                     }
                  }

                  this.reset();
                  this.X = var4.level;
                  this.O = var6;
               }

               var21 = this;
            }

            var21.A = var5;
         }

         var21 = this;
      }

      int var22 = var21.u;
      if (var3 == 0) {
         if (var21.u > 0) {
            this.u--;
            return;
         }

         var22 = var5 * 2 + 1;
      }

      int var7 = var22;
      int var8 = var7 * var7 * var7;
      MutableBlockPos var9 = new MutableBlockPos();
      int var10 = 0;

      label128: {
         label127: {
            label151: {
               label152: {
                  while (true) {
                     if (var10 < 8192) {
                        var21 = this;
                        if (var3 != 0) {
                           break;
                        }

                        var24 = this.F;
                        if (var3 != 0) {
                           break label152;
                        }

                        if (this.F < var8) {
                           label118: {
                              label117: {
                                 label116: {
                                    int var11 = this.F % var7;
                                    int var12 = this.F / var7 % var7;
                                    int var13 = this.F / (var7 * var7);
                                    int var14 = M(var13);
                                    int var15 = M(var11);
                                    int var16 = M(var12);
                                    if (var3 == 0) {
                                       if (var14 * var14 + var15 * var15 + var16 * var16 > var5 * var5) {
                                          break label116;
                                       }

                                       var9.set(this.O.getX() + var14, this.O.getY() + var15, this.O.getZ() + var16);
                                       if (var3 != 0) {
                                          break label118;
                                       }
                                    }

                                    LevelChunk var17 = var4.level.getChunkSource().getChunkNow(var9.getX() >> 4, var9.getZ() >> 4);
                                    label111:
                                    if (var17 != null) {
                                       int var25 = var9.getY();
                                       ClientLevel var10001 = var4.level;
                                       if (var3 == 0) {
                                          if (var25 < var4.level.getMinY()) {
                                             break label111;
                                          }

                                          var25 = var9.getY();
                                          var10001 = var4.level;
                                       }

                                       label104:
                                       if (var25 <= var10001.getMaxY() || var3 != 0) {
                                          Block var18 = var17.getBlockState(var9).getBlock();
                                          int var26 = (var2.contains(var18) ? 1 : 0);
                                          if (var3 == 0) {
                                             if (var26 == 0) {
                                                break label104;
                                             }

                                             var26 = 0xFF000000 | (Integer)var1.colors().get(var18);
                                          }

                                          int var19 = var26;
                                          this.s.add(new _4.s(var9.immutable(), var18, var19, var9.distSqr(this.O), 0));

                                          while (this.s.size() > ((Double)var1.maxOres().getValue()).intValue()) {
                                             var21 = this;
                                             if (var3 != 0) {
                                                break label117;
                                             }

                                             this.s.poll();
                                             if (var3 != 0) {
                                                break;
                                             }
                                          }
                                       }
                                    }
                                 }

                                 var10++;
                                 var21 = this;
                              }

                              var21.F++;
                           }

                           if (var3 == 0) {
                              continue;
                           }
                        }
                     }

                     var21 = this;
                     break;
                  }

                  if (var3 != 0) {
                     break label151;
                  }

                  var24 = (var21.y ? 1 : 0);
               }

               if (var24 != 0) {
                  var21 = this;
                  if (var3 != 0) {
                     break label128;
                  }

                  if (this.F < var8) {
                     break label127;
                  }
               }

               this.z.clear();
               this.z.addAll(this.s);
               this.z.sort(((java.util.Comparator)null).comparingDouble(((com.larpclient.loader.features.q8._4)null).s::distanceSquared));
               var21 = this;
            }

            var21.O(var1.groups());
         }

         var21 = this;
      }

      if (var3 == 0) {
         if (var21.F < var8) {
            return;
         }

         this.y = true;
         this.F = 0;
         this.s.clear();
         var21 = this;
      }

      var21.u = 10;
   }

   private void O(Map<Block, String> var1) {
      HashMap var3 = new HashMap(this.z.size() * 2);
      int var4 = 0;
      int var2 = __$h.e;

      while (var4 < this.z.size()) {
         var3.put(this.z.get(var4).pos(), var4);
         var4++;
         if (var2 != 0) {
            break;
         }
      }

      boolean[] var15 = new boolean[this.z.size()];
      ArrayDeque var5 = new ArrayDeque();
      int var6 = 0;

      while (var6 < this.z.size()) {
         label129: {
            _4.s var10000 = var15;
            if (var2 == 0) {
               if (var15[var6]) {
                  break label129;
               }

               var15[var6] = true;
               var10000 = this.z.get(var6);
            }

            _4.s var7 = var10000;
            String var8 = D(var1, var7.block());
            int var9 = 0;
            var5.add(var6);

            label100:
            while (!var5.isEmpty()) {
               var10000 = this.z.get((Integer)var5.poll());
               if (var2 != 0) {
                  break label129;
               }

               BlockPos var10 = var10000.pos();
               var9++;
               int var11 = -1;

               while (true) {
                  if (var11 <= 1) {
                     if (var2 != 0) {
                        break;
                     }

                     int var12 = -1;

                     label93: {
                        while (var12 <= 1) {
                           if (var2 != 0) {
                              break label93;
                           }

                           int var13 = -1;

                           while (true) {
                              if (var13 <= 1) {
                                 Integer var14 = (Integer)var3.get(var10.offset(var11, var12, var13));
                                 if (var2 == 0) {
                                    if (var2 != 0) {
                                       break;
                                    }

                                    label83:
                                    if (var14 != null) {
                                       boolean var17 = var15[var14];
                                       if (var2 == 0) {
                                          if (var17) {
                                             break label83;
                                          }

                                          var17 = D(var1, this.z.get(var14).block()).equals(var8);
                                       }

                                       if (var2 == 0 && var17) {
                                          var15[var14] = true;
                                          var5.add(var14);
                                       }
                                    }

                                    var13++;
                                 }

                                 if (var2 == 0) {
                                    continue;
                                 }
                              }

                              var12++;
                              break;
                           }

                           if (var2 != 0) {
                              break;
                           }
                        }

                        var11++;
                     }

                     if (var2 == 0) {
                        continue;
                     }
                  }

                  if (var2 != 0) {
                     break label100;
                  }
                  break;
               }
            }

            this.z.set(var6, var7.withVein(var9));
         }

         var6++;
         if (var2 != 0) {
            break;
         }
      }
   }

   private static String D(Map<Block, String> var0, Block var1) {
      int var10001 = __$h.e;
      String var3 = (String)var0.get(var1);
      int var2 = var10001;
      String var10000 = a(-18023, 24146);
      if (var2 == 0) {
         var10000 = var10000.equals(var3) ? var1.getName().getString() : var3;
      }

      return var10000;
   }

   private static int M(int var0) {
      int var1 = __$h.e;
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 == 0) {
            return 0;
         }

         if (var1 != 0) {
            return var0 / 2;
         }

         var10000 = var0 % 2;
      }

      return var10000 == 1 ? (var0 + 1) / 2 : -var0 / 2;
   }

   public void render(com.larpclient.loader.i.z var1) {
      java.lang.String var23 = null;
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      if (this.X == var3.level) {
         q6 var4 = var1.style();

         try {
            int var5 = 0;
            int var6 = 0;
            double var7 = (Double)var1.range().getValue();
            Vec3 var9 = var3.player.position();

            for (_4.s var11 : this.z) {
               if (var2 != 0) {
                  break;
               }

               BlockPos var12 = var11.pos();
               LevelChunk var13 = var3.level.getChunkSource().getChunkNow(var12.getX() >> 4, var12.getZ() >> 4);
               LevelChunk var20 = var13;
               if (var2 == 0) {
                  if (var13 == null) {
                     continue;
                  }

                  var20 = var13;
               }

               if (var20.getBlockState(var12).getBlock() == var11.block()) {
                  Vec3 var14;
                  double var15;
                  label108: {
                     var14 = Vec3.atCenterOf(var12);
                     var15 = var9.distanceTo(var14);
                     double var25;
                     var10000 = (var25 = var15 - var7) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
                     if (var2 == 0) {
                        if (var10000 >= 0) {
                           continue;
                        }

                        var10000 = var5;
                        if (var2 != 0) {
                           break label108;
                        }

                        var5++;
                     }

                     if (var10000 >= ((Double)var1.maxOres().getValue()).intValue()) {
                        break;
                     }

                     var10000 = (Boolean)var1.oreColors().getValue();
                  }

                  if (var2 == 0) {
                     var10000 = var10000 != 0 ? gb.b(var11.color(), q6.o(var15, var7)) : var4.l(var11.color(), var15, var7, 1.0, var12.hashCode());
                  }

                  label110: {
                     int var17 = var10000;
                     var4.m(new AABB(var12).inflate(0.003), (String)var1.overlayStyle().getValue(), var17);
                     var10000 = (Boolean)var1.labels().getValue();
                     if (var2 == 0) {
                        if (var10000 == 0) {
                           break label110;
                        }

                        var10000 = var11.vein();
                     }

                     if (var2 == 0) {
                        if (var10000 <= 0) {
                           break label110;
                        }

                        var10000 = var6;
                     }

                     if (var2 == 0) {
                        if (var10000 >= 32) {
                           break label110;
                        }

                        var10000 = var17 >>> 24;
                     }

                     if (var10000 != 0) {
                        String var24;
                        label68: {
                           var6++;
                           var23 = D(var1.groups(), var11.block());
                           _4.s var10001 = var11;
                           if (var2 == 0) {
                              if (var11.vein() <= 1) {
                                 var24 = "";
                                 break label68;
                              }

                              var10001 = var11;
                           }

                           var24 = " x" + var10001.vein();
                        }

                        String var18 = var23 + var24 + " · " + Math.round(var15) + "m";
                        var4.L(var14.add(0.0, 0.85, 0.0), var18, var17);
                     }
                  }

                  if (var2 != 0) {
                     break;
                  }
               }
            }
         } catch (RuntimeException var19) {
            gw.f("ESP", "Ore overlay failed", var19);
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record s(BlockPos pos, Block block, int color, double distanceSquared, int vein) {
      _4.s withVein(int var1) {
         return new _4.s(this.pos, this.block, this.color, this.distanceSquared, var1);
      }
   }
}
