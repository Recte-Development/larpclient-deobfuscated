package com.larpclient;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class ss {
   public static final int m = 4096;
   private static final int b = 16384;
   private static final int h = 48;
   private static final int y = 8192;
   private static final double E = 0.1;
   private static final double Z = 0.064;
   private static final double x = 0.18;
   private static  double[] F;
   private static  double[] r;
   private static  double[] e;
   private static  double[] t;
   private static  double[] V;
   private static  double[] U;
   private static  double[] w;
   private static  double[] q;
   private static  double[] W;
   private static  double[] k;
   private static  double[] v;
   private static  double[] C;
   private static  double[] O;
   private static  double[] L;
   private static  double[] D;
   private static  int[] B;
   private static  int[] j;
   private static  int[] g;
   private static  int[] T;
   private static  int[] I;
   private static  Set<Long> n;
   private static Map<Long, List<AABB>> R;
   private static Map<Long, Long> P;
   private static ClientLevel H;
   private static int f;
   private static long Q;
   private static boolean M;
   private static  String[] a;
   private static  String[] c;

   private static boolean c() {
      int var10000 = mo.w;
      sx var1 = sx.T();
      int var0 = var10000;
      Object var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      if (var0 == 0) {
         if (!((sx)var2).isRuntimeActive()) {
            return false;
         }

         var2 = var1.E.getValue();
      }

      boolean var3 = (Boolean)var2;
      if (var0 == 0) {
         if (!var3) {
            return false;
         }

         var3 = mo.j();
      }

      return var0 != 0 ? var3 : !var3;
   }

   public static int x() {
      return f;
   }

   public static boolean i(BlockPos var0) {
      int var1 = mo.w;
      boolean var10000 = c();
      if (var1 == 0) {
         if (!var10000) {
            return false;
         }

         var10000 = n.contains(var0.asLong());
      }

      return var1 != 0 ? var10000 : var10000;
   }

   public static double h() {
      return 0.064;
   }

   public static double w(int var0, float var1) {
      return t[var0] + (F[var0] - t[var0]) * var1;
   }

   public static double T(int var0, float var1) {
      return V[var0] + (r[var0] - V[var0]) * var1;
   }

   public static double f(int var0, float var1) {
      return U[var0] + (e[var0] - U[var0]) * var1;
   }

   public static void x(BlockPos var0, BlockState var1, BlockState var2) {
      boolean var21 = false;
      boolean var23 = false;
      boolean var25 = false;
      boolean var26 = false;
      boolean var14 = false;
      int var3 = mo.w;
      if (c()) {
         Minecraft var4 = Minecraft.getInstance();
         Minecraft var10000 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               return;
            }

            var10000 = var4;
         }

         if (var3 == 0) {
            if (var10000.level == null) {
               return;
            }

            var10000 = var4;
         }

         if (var3 == 0) {
            if (var10000.player == null) {
               return;
            }

            var10000 = var4;
         }

         if (var3 == 0) {
            if (var10000.player.distanceToSqr(var0.getX() + 0.5, var0.getY() + 0.5, var0.getZ() + 0.5) > 49.0) {
               return;
            }

            var10000 = var4;
         }

         label243: {
            boolean var6;
            label267: {
               boolean var5;
               p(var10000.level);
               var5 = var1.getFluidState().is(FluidTags.WATER);
               var6 = var2.getFluidState().is(FluidTags.WATER);
               var21 = var1.isAir();
               label241:
               if (var3 == 0) {
                  if (!var21) {
                     var21 = var5;
                     if (var3 != 0) {
                        break label241;
                     }

                     if (!var5) {
                        var21 = var2.isAir();
                        if (var3 != 0) {
                           break label241;
                        }

                        if (var21) {
                           if (var3 == 0 && P.size() < 128) {
                              P.put(var0.asLong(), Q + 20L);
                           }

                           Direction[] var7 = Direction.values();
                           int var8 = var7.length;
                           int var9 = 0;

                           while (var9 < var8) {
                              Direction var10 = var7[var9];
                              if (var3 != 0) {
                                 break label267;
                              }

                              if (var3 == 0) {
                                 if (var4.level.getFluidState(var0.relative(var10)).is(FluidTags.WATER)) {
                                    r(var0);
                                    if (var3 == 0) {
                                       break;
                                    }
                                 }

                                 var9++;
                              }

                              if (var3 != 0) {
                                 break;
                              }
                           }
                        }
                     }
                  }

                  var21 = var6;
               }

               if (var3 != 0) {
                  break label243;
               }

               label210:
               if (var21) {
                  boolean var22 = var5;
                  if (var3 == 0) {
                     if (var5) {
                        var21 = var2.getFluidState().isSource();
                        if (var3 != 0) {
                           break label243;
                        }

                        if (!var21) {
                           break label210;
                        }

                        var21 = var1.getFluidState().isSource();
                        if (var3 != 0) {
                           break label243;
                        }

                        if (var21) {
                           break label210;
                        }
                     }

                     var22 = false;
                  }

                  boolean var12 = var22;
                  Direction[] var13 = Direction.values();
                  int var15 = var13.length;
                  int var17 = 0;

                  label197: {
                     while (true) {
                        label194:
                        if (var17 < var15) {
                           Direction var11 = var13[var17];
                           if (var3 != 0) {
                              break;
                           }

                           if (var3 == 0) {
                              if (n.contains(var0.relative(var11).asLong())) {
                                 var12 = true;
                                 if (var3 == 0) {
                                    break label194;
                                 }
                              }

                              var17++;
                           }

                           if (var3 == 0) {
                              continue;
                           }
                        }

                        var23 = var4.player.getMainHandItem().is(Items.WATER_BUCKET);
                        if (var3 != 0) {
                           break label197;
                        }

                        if (!var23) {
                           var23 = var4.player.getOffhandItem().is(Items.WATER_BUCKET);
                           if (var3 != 0) {
                              break label197;
                           }

                           if (!var23) {
                              var23 = var4.player.getMainHandItem().is(Items.BUCKET);
                              if (var3 != 0) {
                                 break label197;
                              }

                              if (!var23) {
                                 var23 = var4.player.getOffhandItem().is(Items.BUCKET);
                                 if (var3 != 0) {
                                    break label197;
                                 }

                                 if (!var23) {
                                    var23 = false;
                                    break label197;
                                 }
                              }
                           }
                        }
                        break;
                     }

                     var23 = true;
                  }

                  label169: {
                     label168: {
                        label274: {
                           var14 = var23;
                           HitResult var20 = var4.hitResult;
                           HitResult var24 = var20;
                           if (var3 == 0) {
                              if (!(var20 instanceof BlockHitResult)) {
                                 break label274;
                              }

                              var24 = var20;
                           }

                           BlockHitResult var18 = (BlockHitResult)var24;
                           var25 = var0.equals(var18.getBlockPos());
                           if (var3 != 0) {
                              break label169;
                           }

                           if (var25) {
                              break label168;
                           }

                           var25 = var0.equals(var18.getBlockPos().relative(var18.getDirection()));
                           if (var3 != 0) {
                              break label169;
                           }

                           if (var25) {
                              break label168;
                           }
                        }

                        var25 = false;
                        break label169;
                     }

                     var25 = true;
                  }

                  label152: {
                     label275: {
                        boolean var16 = var25;
                        var26 = var2.getFluidState().isSource();
                        if (var3 == 0) {
                           if (!var26) {
                              break label275;
                           }

                           var26 = var4.options.keyUse.isDown();
                        }

                        if (var3 == 0) {
                           if (!var26) {
                              break label275;
                           }

                           var26 = var14;
                        }

                        if (var3 == 0) {
                           if (!var26) {
                              break label275;
                           }

                           var26 = var16;
                        }

                        if (var3 != 0) {
                           break label152;
                        }

                        if (var26) {
                           var26 = true;
                           break label152;
                        }
                     }

                     var26 = false;
                  }

                  boolean var19 = var26;
                  var21 = var19;
                  if (var3 == 0) {
                     if (var19) {
                        i(var0, true);
                        if (var3 == 0) {
                           break label210;
                        }
                     }

                     var21 = P.containsKey(var0.asLong());
                  }

                  if (var3 == 0) {
                     if (var21) {
                        r(var0);
                        if (var3 == 0) {
                           break label210;
                        }
                     }

                     var21 = var12;
                  }

                  if (var3 != 0) {
                     break label243;
                  }

                  if (var21) {
                     R(var0);
                  }
               }
            }

            var21 = var6;
         }

         if (var3 == 0 && !var21) {
            n.remove(var0.asLong());
         }
      }
   }

   private static void R(BlockPos var0) {
      int var1 = mo.w;
      Set var10000 = n;
      if (var1 == 0) {
         if (n.size() >= 4096) {
            return;
         }

         var10000 = n;
      }

      if (var10000.add(var0.asLong())) {
         Minecraft var2 = Minecraft.getInstance();
         Minecraft var3 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         if (var1 == 0) {
            if (var3.level == null) {
               return;
            }

            var3 = var2;
         }

         var3.levelExtractor.setSectionDirtyWithNeighbors(var0.getX() >> 4, var0.getY() >> 4, var0.getZ() >> 4);
      }
   }

   private static void r(BlockPos var0) {
      i(var0, false);
   }

   private static void i(BlockPos var0, boolean var1) {
      int var2;
      int var9;
      label82: {
         var2 = mo.w;
         var9 = (var1 ? 1 : 0);
         label78:
         if (var2 == 0) {
            if ((var1 ? 1 : 0) == 0) {
               var9 = (n.contains(var0.asLong()) ? 1 : 0);
               if (var2 != 0) {
                  break label78;
               }

               if (var9 != 0) {
                  return;
               }
            }

            var9 = f;
            if (var2 != 0) {
               break label82;
            }

            var9 = f + 1000;
         }

         if (var9 > 4096) {
            boolean var11 = M;
            if (var2 == 0) {
               if (M) {
                  return;
               }

               gw.C("TerrainMaterials", "Volumetric water capacity reached ({} droplets); further pours retain native water", 4096);
               var11 = true;
            }

            M = var11;
            return;
         }

         var9 = 0;
      }

      int var3 = var9;

      label67:
      while (true) {
         var9 = var3;

         label65:
         while (true) {
            if (var9 >= 10) {
               break label67;
            }

            int var4 = 0;

            while (var4 < 10) {
               var9 = 0;
               if (var2 != 0) {
                  continue label65;
               }

               int var5 = 0;

               while (true) {
                  if (var5 < 10) {
                     int var6 = f++;
                     double var7 = ((var5 * 7 + var3 * 13 + var4 * 17) % 11 - 5) * 5.0E-4;
                     if (var2 != 0) {
                        break;
                     }

                     F[var6] = t[var6] = var0.getX() + (var5 + 0.5) * 0.1 + var7;
                     r[var6] = V[var6] = var0.getY() + (var3 + 0.5) * 0.1 - var7;
                     e[var6] = U[var6] = var0.getZ() + (var4 + 0.5) * 0.1;
                     w[var6] = q[var6] = W[var6] = 0.0;
                     var5++;
                     if (var2 == 0) {
                        continue;
                     }
                  }

                  var4++;
                  break;
               }

               if (var2 != 0) {
                  break;
               }
            }

            var3++;
            if (var2 != 0) {
               break label67;
            }
            break;
         }
      }

      R(var0);
      gw.a("TerrainMaterials", "Volumetric pour accepted at {}; droplets={}", var0, f);
   }

   public static void Y(Minecraft var0) {
      int var1 = mo.w;
      int var10000 = (c() ? 1 : 0);
      if (var1 == 0) {
         if (var10000 != 0) {
            Minecraft var3 = var0;
            if (var1 == 0) {
               if (var0.level == null) {
                  return;
               }

               var3 = var0;
            }

            if (var1 == 0) {
               if (var3.player == null) {
                  return;
               }

               var3 = var0;
            }

            if (var1 == 0) {
               if (var3.isPaused()) {
                  return;
               }

               var3 = var0;
            }

            p(var3.level);
            if (var1 == 0) {
               Q++;
               P.entrySet().removeIf(var0x -> {
                  int var1x = mo.w;
                  long var2x;
                  int var10000x = (var2x = var0x.getValue() - Q) == 0L ? 0 : (var2x < 0L ? -1 : 1);
                  if (var1x == 0) {
                     var10000x = var10000x < 0 ? 1 : 0;
                  }

                  return (boolean)(var10000x != 0);
               });
               if (f == 0) {
                  return;
               }

               System.arraycopy(F, 0, t, 0, f);
               System.arraycopy(r, 0, V, 0, f);
               System.arraycopy(e, 0, U, 0, f);
               R.clear();
            }

            int var2 = 0;

            while (var2 < 2) {
               g(var0, 0.025);
               var2++;
               if (var1 != 0) {
                  break;
               }
            }

            return;
         }

         var10000 = f;
      }

      label66: {
         if (var1 == 0) {
            if (var10000 > 0) {
               break label66;
            }

            var10000 = (n.isEmpty() ? 1 : 0);
         }

         if (var10000 != 0) {
            return;
         }
      }

      Y();
   }

   private static void p(ClientLevel var0) {
      int var1 = mo.w;
      ClientLevel var10000 = H;
      if (var1 == 0) {
         if (H == var0) {
            return;
         }

         Y();
         var10000 = var0;
      }

      H = var10000;
   }

   private static void g(Minecraft param0, double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/mo.w I
      // 003: bipush 0
      // 004: istore 4
      // 006: istore 3
      // 007: iload 4
      // 009: getstatic com/larpclient/ss.f I
      // 00c: if_icmpge 0e7
      // 00f: getstatic com/larpclient/ss.k [D
      // 012: iload 4
      // 014: getstatic com/larpclient/ss.F [D
      // 017: iload 4
      // 019: daload
      // 01a: dastore
      // 01b: getstatic com/larpclient/ss.v [D
      // 01e: iload 4
      // 020: getstatic com/larpclient/ss.r [D
      // 023: iload 4
      // 025: daload
      // 026: dastore
      // 027: getstatic com/larpclient/ss.C [D
      // 02a: iload 4
      // 02c: iload 3
      // 02d: ifne 10d
      // 030: getstatic com/larpclient/ss.e [D
      // 033: iload 4
      // 035: daload
      // 036: iload 3
      // 037: ifne 089
      // 03a: dastore
      // 03b: getstatic com/larpclient/ss.H Lnet/minecraft/client/multiplayer/ClientLevel;
      // 03e: getstatic com/larpclient/ss.F [D
      // 041: iload 4
      // 043: daload
      // 044: getstatic com/larpclient/ss.r [D
      // 047: iload 4
      // 049: daload
      // 04a: getstatic com/larpclient/ss.e [D
      // 04d: iload 4
      // 04f: daload
      // 050: invokestatic net/minecraft/core/BlockPos.containing (DDD)Lnet/minecraft/core/BlockPos;
      // 053: invokevirtual net/minecraft/client/multiplayer/ClientLevel.hasChunkAt (Lnet/minecraft/core/BlockPos;)Z
      // 056: ifne 072
      // 059: getstatic com/larpclient/ss.w [D
      // 05c: iload 4
      // 05e: getstatic com/larpclient/ss.q [D
      // 061: iload 4
      // 063: getstatic com/larpclient/ss.W [D
      // 066: iload 4
      // 068: dconst_0
      // 069: dup2_x2
      // 06a: dastore
      // 06b: dup2_x2
      // 06c: dastore
      // 06d: dastore
      // 06e: iload 3
      // 06f: ifeq 0e0
      // 072: getstatic com/larpclient/ss.q [D
      // 075: iload 4
      // 077: ldc2_w -6.0
      // 07a: getstatic com/larpclient/ss.q [D
      // 07d: iload 4
      // 07f: daload
      // 080: ldc2_w 9.8
      // 083: dload 1
      // 084: dmul
      // 085: dsub
      // 086: invokestatic java/lang/Math.max (DD)D
      // 089: dastore
      // 08a: getstatic com/larpclient/ss.F [D
      // 08d: iload 4
      // 08f: daload
      // 090: dstore 5
      // 092: getstatic com/larpclient/ss.r [D
      // 095: iload 4
      // 097: daload
      // 098: dstore 7
      // 09a: getstatic com/larpclient/ss.e [D
      // 09d: iload 4
      // 09f: daload
      // 0a0: dstore 9
      // 0a2: getstatic com/larpclient/ss.F [D
      // 0a5: iload 4
      // 0a7: dup2
      // 0a8: daload
      // 0a9: getstatic com/larpclient/ss.w [D
      // 0ac: iload 4
      // 0ae: daload
      // 0af: dload 1
      // 0b0: dmul
      // 0b1: dadd
      // 0b2: dastore
      // 0b3: getstatic com/larpclient/ss.r [D
      // 0b6: iload 4
      // 0b8: dup2
      // 0b9: daload
      // 0ba: getstatic com/larpclient/ss.q [D
      // 0bd: iload 4
      // 0bf: daload
      // 0c0: dload 1
      // 0c1: dmul
      // 0c2: dadd
      // 0c3: dastore
      // 0c4: getstatic com/larpclient/ss.e [D
      // 0c7: iload 4
      // 0c9: dup2
      // 0ca: daload
      // 0cb: getstatic com/larpclient/ss.W [D
      // 0ce: iload 4
      // 0d0: daload
      // 0d1: dload 1
      // 0d2: dmul
      // 0d3: dadd
      // 0d4: dastore
      // 0d5: iload 4
      // 0d7: dload 5
      // 0d9: dload 7
      // 0db: dload 9
      // 0dd: invokestatic com/larpclient/ss.D (IDDD)V
      // 0e0: iinc 4 1
      // 0e3: iload 3
      // 0e4: ifeq 007
      // 0e7: bipush 0
      // 0e8: istore 4
      // 0ea: iload 4
      // 0ec: bipush 2
      // 0ed: if_icmpge 33f
      // 0f0: invokestatic com/larpclient/ss.D ()V
      // 0f3: getstatic com/larpclient/ss.O [D
      // 0f6: bipush 0
      // 0f7: getstatic com/larpclient/ss.f I
      // 0fa: dconst_0
      // 0fb: invokestatic java/util/Arrays.fill ([DIID)V
      // 0fe: getstatic com/larpclient/ss.L [D
      // 101: bipush 0
      // 102: getstatic com/larpclient/ss.f I
      // 105: dconst_0
      // 106: invokestatic java/util/Arrays.fill ([DIID)V
      // 109: getstatic com/larpclient/ss.D [D
      // 10c: bipush 0
      // 10d: getstatic com/larpclient/ss.f I
      // 110: dconst_0
      // 111: invokestatic java/util/Arrays.fill ([DIID)V
      // 114: bipush 0
      // 115: istore 5
      // 117: iload 5
      // 119: getstatic com/larpclient/ss.f I
      // 11c: if_icmpge 2b7
      // 11f: bipush 0
      // 120: istore 6
      // 122: iload 3
      // 123: ifne 2ba
      // 126: bipush -1
      // 127: istore 7
      // 129: iload 7
      // 12b: bipush 1
      // 12c: if_icmpgt 2b0
      // 12f: bipush -1
      // 130: iload 3
      // 131: ifne 119
      // 134: istore 8
      // 136: iload 8
      // 138: bipush 1
      // 139: if_icmpgt 2a9
      // 13c: bipush -1
      // 13d: iload 3
      // 13e: ifne 12b
      // 141: istore 9
      // 143: iload 9
      // 145: bipush 1
      // 146: if_icmpgt 2a2
      // 149: getstatic com/larpclient/ss.g [I
      // 14c: iload 5
      // 14e: iaload
      // 14f: iload 9
      // 151: iadd
      // 152: istore 10
      // 154: getstatic com/larpclient/ss.T [I
      // 157: iload 5
      // 159: iaload
      // 15a: iload 8
      // 15c: iadd
      // 15d: istore 11
      // 15f: getstatic com/larpclient/ss.I [I
      // 162: iload 5
      // 164: iaload
      // 165: iload 3
      // 166: ifne 138
      // 169: iload 7
      // 16b: iadd
      // 16c: istore 12
      // 16e: getstatic com/larpclient/ss.B [I
      // 171: iload 10
      // 173: iload 11
      // 175: iload 12
      // 177: invokestatic com/larpclient/ss.d (III)I
      // 17a: iaload
      // 17b: istore 13
      // 17d: iload 13
      // 17f: iflt 29b
      // 182: iload 13
      // 184: iload 3
      // 185: ifne 145
      // 188: iload 3
      // 189: ifne 295
      // 18c: iload 5
      // 18e: if_icmpeq 28f
      // 191: getstatic com/larpclient/ss.g [I
      // 194: iload 13
      // 196: iload 3
      // 197: ifne 294
      // 19a: iaload
      // 19b: iload 10
      // 19d: if_icmpne 28f
      // 1a0: getstatic com/larpclient/ss.T [I
      // 1a3: iload 13
      // 1a5: iload 3
      // 1a6: ifne 294
      // 1a9: iaload
      // 1aa: iload 11
      // 1ac: if_icmpne 28f
      // 1af: getstatic com/larpclient/ss.I [I
      // 1b2: iload 13
      // 1b4: iaload
      // 1b5: iload 12
      // 1b7: if_icmpeq 1bd
      // 1ba: goto 28f
      // 1bd: getstatic com/larpclient/ss.F [D
      // 1c0: iload 5
      // 1c2: daload
      // 1c3: getstatic com/larpclient/ss.F [D
      // 1c6: iload 13
      // 1c8: daload
      // 1c9: dsub
      // 1ca: dstore 14
      // 1cc: iload 3
      // 1cd: ifne 297
      // 1d0: getstatic com/larpclient/ss.r [D
      // 1d3: iload 5
      // 1d5: daload
      // 1d6: getstatic com/larpclient/ss.r [D
      // 1d9: iload 13
      // 1db: daload
      // 1dc: dsub
      // 1dd: dstore 16
      // 1df: getstatic com/larpclient/ss.e [D
      // 1e2: iload 5
      // 1e4: daload
      // 1e5: getstatic com/larpclient/ss.e [D
      // 1e8: iload 13
      // 1ea: daload
      // 1eb: dsub
      // 1ec: dstore 18
      // 1ee: dload 14
      // 1f0: dload 14
      // 1f2: dmul
      // 1f3: dload 16
      // 1f5: dload 16
      // 1f7: dmul
      // 1f8: dadd
      // 1f9: dload 18
      // 1fb: dload 18
      // 1fd: dmul
      // 1fe: dadd
      // 1ff: dstore 20
      // 201: dload 20
      // 203: ldc2_w 1.0E-10
      // 206: dcmpg
      // 207: ifle 28f
      // 20a: dload 20
      // 20c: ldc2_w 0.0289
      // 20f: dcmpl
      // 210: iload 3
      // 211: ifne 21f
      // 214: ifle 21a
      // 217: goto 28f
      // 21a: iinc 6 1
      // 21d: iload 6
      // 21f: bipush 48
      // 221: if_icmple 227
      // 224: goto 2b0
      // 227: dload 20
      // 229: invokestatic java/lang/Math.sqrt (D)D
      // 22c: dstore 22
      // 22e: dload 22
      // 230: iload 3
      // 231: ifne 253
      // 234: ldc2_w 0.1
      // 237: dcmpg
      // 238: ifge 248
      // 23b: ldc2_w 0.1
      // 23e: dload 22
      // 240: dsub
      // 241: ldc2_w 0.22
      // 244: dmul
      // 245: goto 25c
      // 248: dload 22
      // 24a: ldc2_w 0.1
      // 24d: dsub
      // 24e: dneg
      // 24f: ldc2_w 0.014
      // 252: dmul
      // 253: dconst_1
      // 254: dload 22
      // 256: ldc2_w 0.17
      // 259: ddiv
      // 25a: dsub
      // 25b: dmul
      // 25c: dstore 24
      // 25e: dload 24
      // 260: dload 22
      // 262: ddiv
      // 263: dstore 26
      // 265: getstatic com/larpclient/ss.O [D
      // 268: iload 5
      // 26a: dup2
      // 26b: daload
      // 26c: dload 14
      // 26e: dload 26
      // 270: dmul
      // 271: dadd
      // 272: dastore
      // 273: getstatic com/larpclient/ss.L [D
      // 276: iload 5
      // 278: dup2
      // 279: daload
      // 27a: dload 16
      // 27c: dload 26
      // 27e: dmul
      // 27f: dadd
      // 280: dastore
      // 281: getstatic com/larpclient/ss.D [D
      // 284: iload 5
      // 286: dup2
      // 287: daload
      // 288: dload 18
      // 28a: dload 26
      // 28c: dmul
      // 28d: dadd
      // 28e: dastore
      // 28f: getstatic com/larpclient/ss.j [I
      // 292: iload 13
      // 294: iaload
      // 295: istore 13
      // 297: iload 3
      // 298: ifeq 17d
      // 29b: iinc 9 1
      // 29e: iload 3
      // 29f: ifeq 143
      // 2a2: iinc 8 1
      // 2a5: iload 3
      // 2a6: ifeq 136
      // 2a9: iinc 7 1
      // 2ac: iload 3
      // 2ad: ifeq 129
      // 2b0: iinc 5 1
      // 2b3: iload 3
      // 2b4: ifeq 117
      // 2b7: bipush 0
      // 2b8: istore 5
      // 2ba: iload 5
      // 2bc: getstatic com/larpclient/ss.f I
      // 2bf: if_icmpge 338
      // 2c2: getstatic com/larpclient/ss.F [D
      // 2c5: iload 5
      // 2c7: daload
      // 2c8: dstore 6
      // 2ca: getstatic com/larpclient/ss.r [D
      // 2cd: iload 5
      // 2cf: daload
      // 2d0: dstore 8
      // 2d2: getstatic com/larpclient/ss.e [D
      // 2d5: iload 5
      // 2d7: daload
      // 2d8: dstore 10
      // 2da: getstatic com/larpclient/ss.F [D
      // 2dd: iload 3
      // 2de: ifne 10c
      // 2e1: iload 5
      // 2e3: dup2
      // 2e4: daload
      // 2e5: getstatic com/larpclient/ss.O [D
      // 2e8: iload 5
      // 2ea: daload
      // 2eb: ldc2_w -0.015
      // 2ee: ldc2_w 0.015
      // 2f1: invokestatic java/lang/Math.clamp (DDD)D
      // 2f4: dadd
      // 2f5: dastore
      // 2f6: iload 3
      // 2f7: getstatic com/larpclient/ss.r [D
      // 2fa: iload 5
      // 2fc: dup2
      // 2fd: daload
      // 2fe: getstatic com/larpclient/ss.L [D
      // 301: iload 5
      // 303: daload
      // 304: ldc2_w -0.015
      // 307: ldc2_w 0.015
      // 30a: invokestatic java/lang/Math.clamp (DDD)D
      // 30d: dadd
      // 30e: dastore
      // 30f: getstatic com/larpclient/ss.e [D
      // 312: iload 5
      // 314: dup2
      // 315: daload
      // 316: getstatic com/larpclient/ss.D [D
      // 319: iload 5
      // 31b: daload
      // 31c: ldc2_w -0.015
      // 31f: ldc2_w 0.015
      // 322: invokestatic java/lang/Math.clamp (DDD)D
      // 325: dadd
      // 326: dastore
      // 327: iload 5
      // 329: dload 6
      // 32b: dload 8
      // 32d: dload 10
      // 32f: invokestatic com/larpclient/ss.D (IDDD)V
      // 332: iinc 5 1
      // 335: ifeq 2ba
      // 338: iinc 4 1
      // 33b: iload 3
      // 33c: ifeq 0ea
      // 33f: aload 0
      // 340: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 343: invokevirtual net/minecraft/client/player/LocalPlayer.getBoundingBox ()Lnet/minecraft/world/phys/AABB;
      // 346: ldc2_w 0.064
      // 349: invokevirtual net/minecraft/world/phys/AABB.inflate (D)Lnet/minecraft/world/phys/AABB;
      // 34c: astore 4
      // 34e: aload 0
      // 34f: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 352: invokevirtual net/minecraft/client/player/LocalPlayer.getDeltaMovement ()Lnet/minecraft/world/phys/Vec3;
      // 355: astore 5
      // 357: bipush 0
      // 358: istore 6
      // 35a: iload 6
      // 35c: getstatic com/larpclient/ss.f I
      // 35f: if_icmpge 489
      // 362: getstatic com/larpclient/ss.w [D
      // 365: iload 6
      // 367: getstatic com/larpclient/ss.F [D
      // 36a: iload 6
      // 36c: daload
      // 36d: getstatic com/larpclient/ss.k [D
      // 370: iload 6
      // 372: daload
      // 373: dsub
      // 374: dload 1
      // 375: ddiv
      // 376: dastore
      // 377: getstatic com/larpclient/ss.q [D
      // 37a: iload 6
      // 37c: getstatic com/larpclient/ss.r [D
      // 37f: iload 6
      // 381: daload
      // 382: getstatic com/larpclient/ss.v [D
      // 385: iload 6
      // 387: daload
      // 388: dsub
      // 389: dload 1
      // 38a: ddiv
      // 38b: dastore
      // 38c: getstatic com/larpclient/ss.W [D
      // 38f: iload 6
      // 391: getstatic com/larpclient/ss.e [D
      // 394: iload 6
      // 396: daload
      // 397: getstatic com/larpclient/ss.C [D
      // 39a: iload 6
      // 39c: daload
      // 39d: dsub
      // 39e: dload 1
      // 39f: ddiv
      // 3a0: iload 3
      // 3a1: ifne 443
      // 3a4: dastore
      // 3a5: aload 4
      // 3a7: getstatic com/larpclient/ss.F [D
      // 3aa: iload 6
      // 3ac: daload
      // 3ad: getstatic com/larpclient/ss.r [D
      // 3b0: iload 6
      // 3b2: daload
      // 3b3: getstatic com/larpclient/ss.e [D
      // 3b6: iload 6
      // 3b8: daload
      // 3b9: invokevirtual net/minecraft/world/phys/AABB.contains (DDD)Z
      // 3bc: ifeq 3f9
      // 3bf: getstatic com/larpclient/ss.w [D
      // 3c2: iload 6
      // 3c4: dup2
      // 3c5: daload
      // 3c6: aload 5
      // 3c8: getfield net/minecraft/world/phys/Vec3.x D
      // 3cb: ldc2_w 3.0
      // 3ce: dmul
      // 3cf: dadd
      // 3d0: dastore
      // 3d1: getstatic com/larpclient/ss.W [D
      // 3d4: iload 6
      // 3d6: dup2
      // 3d7: daload
      // 3d8: aload 5
      // 3da: getfield net/minecraft/world/phys/Vec3.z D
      // 3dd: ldc2_w 3.0
      // 3e0: dmul
      // 3e1: dadd
      // 3e2: dastore
      // 3e3: getstatic com/larpclient/ss.q [D
      // 3e6: iload 6
      // 3e8: dup2
      // 3e9: daload
      // 3ea: dconst_0
      // 3eb: aload 5
      // 3ed: getfield net/minecraft/world/phys/Vec3.y D
      // 3f0: invokestatic java/lang/Math.max (DD)D
      // 3f3: ldc2_w 2.0
      // 3f6: dmul
      // 3f7: dadd
      // 3f8: dastore
      // 3f9: getstatic com/larpclient/ss.w [D
      // 3fc: iload 6
      // 3fe: getstatic com/larpclient/ss.w [D
      // 401: iload 6
      // 403: daload
      // 404: ldc2_w 0.99
      // 407: dmul
      // 408: ldc2_w -6.0
      // 40b: ldc2_w 6.0
      // 40e: invokestatic java/lang/Math.clamp (DDD)D
      // 411: dastore
      // 412: getstatic com/larpclient/ss.q [D
      // 415: iload 6
      // 417: getstatic com/larpclient/ss.q [D
      // 41a: iload 6
      // 41c: daload
      // 41d: ldc2_w 0.99
      // 420: dmul
      // 421: ldc2_w -6.0
      // 424: ldc2_w 6.0
      // 427: invokestatic java/lang/Math.clamp (DDD)D
      // 42a: dastore
      // 42b: getstatic com/larpclient/ss.W [D
      // 42e: iload 6
      // 430: getstatic com/larpclient/ss.W [D
      // 433: iload 6
      // 435: daload
      // 436: ldc2_w 0.99
      // 439: dmul
      // 43a: ldc2_w -6.0
      // 43d: ldc2_w 6.0
      // 440: invokestatic java/lang/Math.clamp (DDD)D
      // 443: dastore
      // 444: getstatic com/larpclient/ss.F [D
      // 447: iload 6
      // 449: daload
      // 44a: getstatic com/larpclient/ss.r [D
      // 44d: iload 6
      // 44f: daload
      // 450: dadd
      // 451: getstatic com/larpclient/ss.e [D
      // 454: iload 6
      // 456: daload
      // 457: dadd
      // 458: invokestatic java/lang/Double.isFinite (D)Z
      // 45b: iload 3
      // 45c: ifne 47f
      // 45f: ifeq 47a
      // 462: getstatic com/larpclient/ss.r [D
      // 465: iload 6
      // 467: daload
      // 468: getstatic com/larpclient/ss.H Lnet/minecraft/client/multiplayer/ClientLevel;
      // 46b: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getMinY ()I
      // 46e: bipush 8
      // 470: isub
      // 471: i2d
      // 472: dcmpg
      // 473: iload 3
      // 474: ifne 47f
      // 477: ifge 482
      // 47a: iload 6
      // 47c: iinc 6 -1
      // 47f: invokestatic com/larpclient/ss.m (I)V
      // 482: iinc 6 1
      // 485: iload 3
      // 486: ifeq 35a
      // 489: return
   }

   private static void D() {
      int var10000 = mo.w;
      Arrays.fill(B, -1);
      int var0 = var10000;
      int var1 = 0;

      while (var1 < f) {
         g[var1] = (int)Math.floor(F[var1] / 0.18);
         T[var1] = (int)Math.floor(r[var1] / 0.18);
         I[var1] = (int)Math.floor(e[var1] / 0.18);
         int var2 = d(g[var1], T[var1], I[var1]);
         j[var1] = B[var2];
         B[var2] = var1++;
         if (var0 != 0) {
            break;
         }
      }
   }

   private static int d(int var0, int var1, int var2) {
      return (var0 * 73856093 ^ var1 * 19349663 ^ var2 * 83492791) & 16383;
   }

   private static void D(int var0, double var1, double var3, double var5) {
      double[] var43 = null;
      double var47 = 0;
      double var51 = 0;
      double var48 = 0;
      double var52 = 0;
      int var10000 = mo.w;
      int var8 = (int)Math.floor(F[var0]);
      int var9 = (int)Math.floor(r[var0]);
      int var10 = (int)Math.floor(e[var0]);
      int var7 = var10000;
      int var11 = -1;

      label195:
      while (true) {
         var10000 = var11;

         label192: {
            label191:
            while (var10000 <= 1) {
               int var12 = -1;

               while (var12 <= 1) {
                  var10000 = -1;
                  if (var7 != 0) {
                     continue label191;
                  }

                  int var13 = -1;

                  label184: {
                     while (var13 <= 1) {
                        if (var7 != 0) {
                           break label184;
                        }

                        BlockPos var14 = new BlockPos(var8 + var13, var9 + var12, var10 + var11);
                        List var15 = R.get(var14.asLong());
                        List var39 = var15;
                        if (var7 == 0) {
                           label170:
                           if (var15 == null) {
                              var10000 = R.size();
                              if (var7 == 0) {
                                 if (var10000 >= 8192) {
                                    break label192;
                                 }

                                 if (var7 != 0) {
                                    break label170;
                                 }

                                 var10000 = (H.hasChunkAt(var14) ? 1 : 0);
                              }

                              if (var10000 == 0) {
                                 break label192;
                              }

                              var15 = H.getBlockState(var14).getCollisionShape(H, var14).toAabbs();
                              R.put(var14.asLong(), var15);
                           }

                           var39 = var15;
                        }

                        Iterator var16 = var39.iterator();

                        while (true) {
                           if (var16.hasNext()) {
                              AABB var17 = (AABB)var16.next();
                              double var18 = 0.0352;
                              double var20 = var17.minX + var14.getX() - var18;
                              if (var7 != 0) {
                                 break;
                              }

                              double var22 = var17.maxX + var14.getX() + var18;
                              double var24 = var17.minY + var14.getY() - var18;
                              double var26 = var17.maxY + var14.getY() + var18;
                              double var28 = var17.minZ + var14.getZ() - var18;
                              double var30 = var17.maxZ + var14.getZ() + var18;
                              double[] var41 = F;
                              if (var7 == 0) {
                                 if (F[var0] <= var20) {
                                    continue;
                                 }

                                 var41 = F;
                              }

                              int var10001;
                              label205: {
                                 double var42 = var41[var0];
                                 if (var7 == 0) {
                                    if (var42 >= var22) {
                                       continue;
                                    }

                                    var43 = r;
                                    var10001 = var0;
                                    if (var7 != 0) {
                                       break label205;
                                    }

                                    var42 = r[var0];
                                 }

                                 if (var42 <= var24) {
                                    continue;
                                 }

                                 var43 = r;
                                 var10001 = var0;
                              }

                              double var44 = var43[var10001];
                              if (var7 == 0) {
                                 if (var44 >= var26) {
                                    continue;
                                 }

                                 var44 = e[var0];
                              }

                              double var50 = var28;
                              if (var7 == 0) {
                                 if (var44 <= var28) {
                                    continue;
                                 }

                                 var44 = e[var0];
                                 var50 = var30;
                              }

                              double var53;
                              var10000 = (var53 = var44 - var50) == 0.0 ? 0 : (var53 < 0.0 ? -1 : 1);
                              if (var7 == 0) {
                                 if (var10000 >= 0) {
                                    continue;
                                 }

                                 var10000 = 0;
                              }

                              int var32;
                              double var33;
                              double var35;
                              label207: {
                                 var32 = var10000;
                                 var33 = F[var0] - var20;
                                 var35 = var22 - F[var0];
                                 double var46 = var35;
                                 if (var7 == 0) {
                                    if (var35 < var33) {
                                       var33 = var35;
                                       var32 = 1;
                                    }

                                    var47 = r[var0];
                                    var51 = var24;
                                    if (var7 != 0) {
                                       break label207;
                                    }

                                    var35 = var47 - var24;
                                    var46 = var35;
                                 }

                                 if (var46 < var33) {
                                    var33 = var35;
                                    var32 = 2;
                                 }

                                 var35 = var26 - r[var0];
                                 var47 = var35;
                                 var51 = var33;
                              }

                              label209: {
                                 if (var7 == 0) {
                                    if (var47 < var51) {
                                       var33 = var35;
                                       var32 = 3;
                                    }

                                    var48 = e[var0];
                                    var52 = var28;
                                    if (var7 != 0) {
                                       break label209;
                                    }

                                    var35 = var48 - var28;
                                    var47 = var35;
                                    var51 = var33;
                                 }

                                 if (var47 < var51) {
                                    var33 = var35;
                                    var32 = 4;
                                 }

                                 var35 = var30 - e[var0];
                                 var48 = var35;
                                 var52 = var33;
                              }

                              double var54;
                              var10000 = (var54 = var48 - var52) == 0.0 ? 0 : (var54 < 0.0 ? -1 : 1);
                              if (var7 == 0) {
                                 if (var10000 < 0) {
                                    var32 = 5;
                                 }

                                 var10000 = var32;
                              }

                              switch (var10000) {
                                 case 0:
                                    F[var0] = var20 - 1.0E-4;
                                    w[var0] = Math.min(0.0, w[var0]) * 0.15;
                                    if (var7 == 0) {
                                       break;
                                    }
                                 case 1:
                                    F[var0] = var22 + 1.0E-4;
                                    w[var0] = Math.max(0.0, w[var0]) * 0.15;
                                    if (var7 == 0) {
                                       break;
                                    }
                                 case 2:
                                    r[var0] = var24 - 1.0E-4;
                                    q[var0] = Math.min(0.0, q[var0]) * 0.08;
                                    if (var7 == 0) {
                                       break;
                                    }
                                 case 3:
                                    r[var0] = var26 + 1.0E-4;
                                    q[var0] = Math.max(0.0, q[var0]) * 0.08;
                                    w[var0] = w[var0] * 0.97;
                                    W[var0] = W[var0] * 0.97;
                                    if (var7 == 0) {
                                       break;
                                    }
                                 case 4:
                                    e[var0] = var28 - 1.0E-4;
                                    W[var0] = Math.min(0.0, W[var0]) * 0.15;
                                    if (var7 == 0) {
                                       break;
                                    }
                                 case 5:
                                    e[var0] = var30 + 1.0E-4;
                                    W[var0] = Math.max(0.0, W[var0]) * 0.15;
                              }

                              if (var7 == 0) {
                                 continue;
                              }
                           }

                           var13++;
                           break;
                        }

                        if (var7 != 0) {
                           break;
                        }
                     }

                     var12++;
                  }

                  if (var7 != 0) {
                     break;
                  }
               }

               var11++;
               if (var7 == 0) {
                  continue label195;
               }

               return;
            }

            return;
         }

         F[var0] = var1;
         r[var0] = var3;
         e[var0] = var5;
         w[var0] = q[var0] = W[var0] = 0.0;
         return;
      }
   }

   private static void m(int var0) {
      int var1 = --f;
      F[var0] = F[var1];
      r[var0] = r[var1];
      e[var0] = e[var1];
      t[var0] = t[var1];
      V[var0] = V[var1];
      U[var0] = U[var1];
      w[var0] = w[var1];
      q[var0] = q[var1];
      W[var0] = W[var1];
   }

   public static void Y() {
      int var0 = mo.w;
      boolean var10000 = n.isEmpty();
      if (var0 == 0) {
         var10000 = !var10000;
      }

      boolean var1 = var10000;
      f = 0;
      Q = 0L;
      M = false;
      if (var0 == 0) {
         n.clear();
         R.clear();
         P.clear();
         H = null;
         if (var1) {
            mo.o();
         }

         ki.o();
      }
   }

   private ss() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
