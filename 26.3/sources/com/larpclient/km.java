package com.larpclient;

import java.util.Iterator;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class km {
   private static final int a = 1;
   private static final int r = 2;
   private static final int z = 3;
   private static final int x = 4;
   private static  Set<String> X;
   private static  ThreadLocal<km.b> W;
   private static  ThreadLocal<Integer> n;
   private static  ThreadLocal<km.u> T;
   private static volatile boolean G;
   public static final int v = 252;
   public static final int l = 251;
   public static final int I = 249;
   private static volatile boolean Y;
   private static volatile boolean C;
   private static volatile boolean i;
   private static volatile boolean S;
   private static volatile boolean o;
   private static  String[] b;
   private static  String[] c;

   public static void E() {



      boolean var10 = false;
      boolean var6 = false;
      boolean var7 = false;
      boolean var8 = false;
      int var0;
      sr var2;
      int var5;
      label98: {
         label101: {
            var5 = mo.w;
            so var1 = so.F();
            G = so.b();
            var2 = sr.Z();
            var0 = var5;
            sr var4 = var2;
            if (var0 == 0) {
               if (var2 == null) {
                  break label101;
               }

               var4 = var2;
            }

            var5 = (var4.isRuntimeActive() ? 1 : 0);
            if (var0 != 0) {
               break label98;
            }

            if (var5 != 0) {
               var5 = 1;
               break label98;
            }
         }

         var5 = 0;
      }

      label87: {
         label102: {
            Y = (var5 != 0);
            var6 = Y;
            if (var0 == 0) {
               if (!Y) {
                  break label102;
               }

               var6 = var2.r.getValue();
            }

            if (var0 != 0) {
               break label87;
            }

            if (var6) {
               var6 = true;
               break label87;
            }
         }

         var6 = false;
      }

      label76: {
         label103: {
            C = var6;
            var7 = C;
            if (var0 == 0) {
               if (!C) {
                  break label103;
               }

               var7 = var2.B.getValue();
            }

            if (var0 != 0) {
               break label76;
            }

            if (var7) {
               var7 = true;
               break label76;
            }
         }

         var7 = false;
      }

      label65: {
         label104: {
            i = var7;
            var8 = Y;
            if (var0 == 0) {
               if (!Y) {
                  break label104;
               }

               var8 = var2.b.getValue();
            }

            if (var0 != 0) {
               break label65;
            }

            if (var8) {
               var8 = true;
               break label65;
            }
         }

         var8 = false;
      }

      label54: {
         label105: {
            S = var8;
            sx var3 = sx.T();
            sx var9 = var3;
            if (var0 == 0) {
               if (var3 == null) {
                  break label105;
               }

               var9 = var3;
            }

            var10 = var9.isRuntimeActive();
            if (var0 != 0) {
               break label54;
            }

            if (var10) {
               var10 = true;
               break label54;
            }
         }

         var10 = false;
      }

      o = var10;
   }

   public static boolean P(BlockState var0, float var1, BlockGetter var2, BlockPos var3) {
      return n(var0, 0.0F, var1, 0.0F, var2, var3);
   }

   public static boolean n(BlockState var0, float var1, float var2, float var3, BlockGetter var4, BlockPos var5) {
      float var37 = 0;
      double var32 = 0;
      BlockState var39 = null;
      boolean var40 = false;
      int var6;
      int var10000;
      var6 = mo.w;
      var10000 = (byte)(G ? 1 : 0);
      label350:
      if (var6 == 0) {
         if (!G) {
            var10000 = (byte)(Y ? 1 : 0);
            if (var6 != 0) {
               break label350;
            }

            if (!Y) {
               return false;
            }
         }

         W.remove();
         T.remove();
         var10000 = (byte)(G ? 1 : 0);
      }

      label343:
      if (var6 == 0) {
         if (var10000 != 0) {
            var10000 = (byte)(mo.X() ? 1 : 0);
            if (var6 != 0) {
               break label343;
            }

            if (var10000 != 0) {
               var10000 = (byte)(var0.getFluidState().isEmpty() ? 1 : 0);
               if (var6 != 0) {
                  break label343;
               }

               if (var10000 != 0) {
                  VoxelShape var7 = var0.getCollisionShape(var4, var5);
                  var10000 = (byte)(var7.isEmpty() ? 1 : 0);
                  if (var6 != 0) {
                     break label343;
                  }

                  if (var10000 == 0) {
                     float var8;
                     byte var9;
                     int var10;
                     label354: {
                        var8 = (float)var7.max(Axis.Y);
                        var9 = (byte)(var4.getBlockState(var5.above()).isFaceSturdy(var4, var5.above(), Direction.DOWN) ? 1 : 0);
                        var10 = 0;
                        var10000 = var9;
                        if (var6 == 0) {
                           if (var9 != 0) {
                              break label354;
                           }

                           var10000 = (byte)0;
                        }

                        int var11 = var10000;

                        label332:
                        do {
                           var10000 = var11;

                           label329:
                           while (true) {
                              if (var10000 > 1) {
                                 break label332;
                              }

                              var10000 = -1;
                              if (var6 != 0) {
                                 break label343;
                              }

                              int var12 = -1;

                              while (true) {
                                 if (var12 > 1) {
                                    break label329;
                                 }

                                 var10000 = -1;
                                 if (var6 != 0) {
                                    break;
                                 }

                                 int var13 = -1;

                                 label324: {
                                    while (var13 <= 1) {
                                       if (var6 != 0) {
                                          break label324;
                                       }

                                       label320: {
                                          label359: {
                                             label360: {
                                                var10000 = var12;
                                                if (var6 == 0) {
                                                   if (var12 != 0) {
                                                      break label360;
                                                   }

                                                   var10000 = var11;
                                                }

                                                if (var6 == 0) {
                                                   if (var10000 != 0) {
                                                      break label360;
                                                   }

                                                   var10000 = var13;
                                                }

                                                if (var10000 == 0) {
                                                   break label359;
                                                }
                                             }

                                             BlockPos var14 = var5.offset(var12, var11, var13);
                                             BlockState var15 = var4.getBlockState(var14);
                                             BlockState var29 = var15;
                                             if (var6 == 0) {
                                                if (var15.isAir()) {
                                                   break label359;
                                                }

                                                var29 = var15;
                                             }

                                             Iterator var16 = var29.getCollisionShape(var4, var14).toAabbs().iterator();

                                             label300:
                                             while (true) {
                                                AABB var17;
                                                while (true) {
                                                   if (!var16.hasNext()) {
                                                      break label300;
                                                   }

                                                   var17 = (AABB)var16.next();
                                                   if (var6 != 0) {
                                                      break label320;
                                                   }

                                                   var10000 = var11;
                                                   if (var6 == 0) {
                                                      if (var11 + var17.minY > var8 + 0.135) {
                                                         continue;
                                                      }

                                                      var10000 = var11;
                                                      if (var6 != 0) {
                                                         break;
                                                      }

                                                      double var42;
                                                      var10000 = (var42 = var11 + var17.maxY - (var8 + 0.001)) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                                                   }

                                                   if (var10000 > 0) {
                                                      var10000 = 0;
                                                      break;
                                                   }
                                                }

                                                int var18 = var10000;

                                                while (var18 < 4) {
                                                   double var19 = (var18 & 1) - var12;
                                                   double var21 = (var18 >> 1) - var13;
                                                   if (var6 != 0) {
                                                      continue label300;
                                                   }

                                                   if (var6 == 0) {
                                                      label283:
                                                      if (var19 >= var17.minX - 0.001) {
                                                         double var41;
                                                         double var10002;
                                                         label366: {
                                                            var32 = var19;
                                                            var41 = var17.maxX + 0.001;
                                                            if (var6 == 0) {
                                                               if (!(var19 <= var41)) {
                                                                  break label283;
                                                               }

                                                               var32 = var21;
                                                               var41 = var17.minZ;
                                                               var10002 = 0.001;
                                                               if (var6 != 0) {
                                                                  break label366;
                                                               }

                                                               var41 = var17.minZ - 0.001;
                                                            }

                                                            if (!(var32 >= var41)) {
                                                               break label283;
                                                            }

                                                            var32 = var21;
                                                            var41 = var17.maxZ;
                                                            var10002 = 0.001;
                                                         }

                                                         double var43;
                                                         var10000 = (var43 = var32 - (var41 + var10002)) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                                                         if (var6 == 0) {
                                                            if (var10000 > 0) {
                                                               break label283;
                                                            }

                                                            var10000 = var10 | 1 << var18;
                                                         }

                                                         var10 = var10000;
                                                      }

                                                      var18++;
                                                   }

                                                   if (var6 != 0) {
                                                      break;
                                                   }
                                                }

                                                if (var6 != 0) {
                                                   break;
                                                }
                                             }
                                          }

                                          var13++;
                                       }

                                       if (var6 != 0) {
                                          break;
                                       }
                                    }

                                    var12++;
                                 }

                                 if (var6 != 0) {
                                    break label329;
                                 }
                              }
                           }

                           var11++;
                        } while (var6 == 0);
                     }

                     T.set(new km.u(var1, var3, var9 != 0 ? Float.POSITIVE_INFINITY : var2 + var8, var10));
                  }
               }
            }
         }

         var10000 = (byte)(Y ? 1 : 0);
      }

      if (var6 == 0) {
         label219:
         if (var10000 != 0) {
            var10000 = (byte)(mo.j() ? 1 : 0);
            if (var6 == 0) {
               if (var10000 != 0) {
                  break label219;
               }

               var10000 = o(var0);
            }

            int var23;
            label205: {
               label372: {
                  var23 = var10000;
                  var10000 = var23;
                  if (var6 == 0) {
                     if (var23 != 1) {
                        var10000 = var23;
                        if (var6 != 0) {
                           break label205;
                        }

                        if (var23 != 2) {
                           break label372;
                        }
                     }

                     var10000 = (byte)(C ? 1 : 0);
                  }

                  if (var6 != 0) {
                     return (var10000 != 0);
                  }

                  if (var10000 == 0) {
                     return true;
                  }
               }

               var10000 = var23;
            }

            if (var6 == 0) {
               if (var10000 == 3) {
                  if (var6 != 0) {
                     return S;
                  }

                  if (!S) {
                     return true;
                  }
               }

               var10000 = var23;
            }

            if (var6 == 0) {
               if (var10000 == 4) {
                  if (var6 != 0) {
                     return i;
                  }

                  if (!i) {
                     return true;
                  }
               }

               var10000 = var23;
            }

            if (var6 == 0) {
               if (var10000 == 0) {
                  return true;
               }

               var10000 = (byte)(i ? 1 : 0);
            }

            label168: {
               label167: {
                  label373: {
                     if (var6 == 0) {
                        if (var10000 == 0) {
                           break label373;
                        }

                        var10000 = var23;
                     }

                     if (var6 == 0) {
                        if (var10000 == 4) {
                           break label167;
                        }

                        var10000 = var23;
                     }

                     if (var10000 == 1) {
                        break label167;
                     }
                  }

                  var37 = -1.0F;
                  break label168;
               }

               var37 = z(var0, var23, var4, var5);
            }

            float var24;
            label153: {
               label152: {
                  label374: {
                     var24 = var37;
                     var10000 = var23;
                     label150:
                     if (var6 == 0) {
                        if (var23 == 4) {
                           float var44;
                           var10000 = (var44 = var24 - 0.0F) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1);
                           if (var6 != 0) {
                              break label150;
                           }

                           if (var10000 < 0) {
                              return true;
                           }
                        }

                        var39 = var0;
                        if (var6 != 0) {
                           break label374;
                        }

                        var10000 = (byte)(var0.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF) ? 1 : 0);
                     }

                     if (var10000 == 0) {
                        break label152;
                     }

                     var39 = var0;
                  }

                  if (var39.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER) {
                     var40 = true;
                     break label153;
                  }
               }

               var40 = false;
            }

            boolean var25 = var40;
            W.set(new km.b(var23, var2, var24, var25));
            return true;
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static void L() {
      W.remove();
      T.remove();
   }

   static boolean I() {
      int var0 = mo.w;
      boolean var10000 = G;
      if (var0 == 0) {
         if (!G) {
            return false;
         }

         var10000 = mo.X();
      }

      return var0 != 0 ? var10000 : var10000;
   }

   public static void c(BlockState var0, BlockPos var1, BlockGetter var2, BlockPos var3) {
      if (G) {
         if (var2 == null) {
            L();
         } else {
            n(var0, var1.getX(), var1.getY(), var1.getZ(), var2, var3);
         }
      }
   }

   public static void n() {
      if (G) {
         L();
      }
   }

   static boolean D() {
      return G && T.get() != null;
   }

   public static int M(int var0, float var1) {
      return Z(var0, Float.NaN, var1, Float.NaN);
   }

   public static int Z(int var0, float var1, float var2, float var3) {
      int var22 = 0;
      float var18 = 0;
      int var4;
      label145: {
         var4 = mo.w;
         byte var10000 = (byte)(G ? 1 : 0);
         if (var4 == 0) {
            if (G) {
               break label145;
            }

            var10000 = (byte)(Y ? 1 : 0);
         }

         if (var4 != 0) {
            return var10000;
         }

         if (var10000 == 0) {
            return var0;
         }
      }

      km.b var5 = W.get();
      Object var15 = var5;
      if (var4 == 0) {
         if (var5 != null) {
            float var11 = Math.clamp(var2 - var5.blockY, 0.0F, 1.0F);
            km.b var20 = var5;
            if (var4 == 0) {
               if (var5.height >= 0.0F) {
                  label88: {
                     float var13 = var5.height + var11;
                     int var21 = var5.kind;
                     if (var4 == 0) {
                        if (var5.kind == 4) {
                           var22 = 100 + Math.clamp(Math.round(var13 * 2.0F), 0, 49);
                           break label88;
                        }

                        var21 = 2;
                     }

                     var22 = var21 + Math.clamp(Math.round(var13 * 4.0F), 0, 97);
                  }

                  int var12 = var22;
                  if (var4 == 0) {
                     return var0 & 16777215 | var12 << 24;
                  }
               }

               var20 = var5;
            }

            if (var4 == 0) {
               if (var20.kind == 1) {
                  short var28 = 254;
                  if (var4 == 0) {
                     return var0 & 16777215 | var28 << 24;
                  }
               }

               var20 = var5;
            }

            if (var4 == 0) {
               if (var20.kind == 2) {
                  short var29 = 253;
                  if (var4 == 0) {
                     return var0 & 16777215 | var29 << 24;
                  }
               }

               var20 = var5;
            }

            float var14 = var20.upper ? 1.0F + var11 * 0.8F : var11;
            float var24;
            int var23 = (var24 = var14 - 0.001F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
            if (var4 == 0) {
               if (var23 < 0) {
                  return var0;
               }

               var23 = 150 + Math.clamp(Math.round(var14 * 50.0F), 0, 90);
            }

            int var30 = var23;
            return var0 & 16777215 | var30 << 24;
         }

         var15 = T.get();
      }

      km.u var6 = (km.u)var15;
      if (var6 == null) {
         return var0;
      }

      int var7 = 251;
      float var25;
      int var16 = (var25 = var2 - (var6.top - 0.001F)) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
      if (var4 == 0) {
         int var10001;
         label126: {
            if (var16 >= 0) {
               var7 = 252;
               float var8 = var1 - var6.x;
               float var9 = var3 - var6.z;
               int var10 = 0;

               while (var10 < 4) {
                  label149: {
                     label150: {
                        var16 = var6.pinned;
                        if (var4 == 0) {
                           var10001 = 1 << var10;
                           if (var4 != 0) {
                              break label126;
                           }

                           if ((var6.pinned & var10001) == 0) {
                              break label149;
                           }

                           var18 = var8;
                           if (var4 != 0) {
                              break label150;
                           }

                           float var26;
                           var16 = (var26 = Math.abs(var8 - (var10 & 1)) - 0.001F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
                        }

                        if (var16 >= 0) {
                           break label149;
                        }

                        var18 = Math.abs(var9 - (var10 >> 1));
                     }

                     float var27;
                     var16 = (var27 = var18 - 0.001F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
                     if (var4 == 0) {
                        if (var16 >= 0) {
                           break label149;
                        }

                        var16 = 249;
                     }

                     var7 = var16;
                     if (var4 == 0) {
                        break;
                     }
                  }

                  var10++;
                  if (var4 != 0) {
                     break;
                  }
               }
            }

            var16 = var0 & 16777215;
            var10001 = var7 << 24;
         }

         var16 |= var10001;
      }

      return var16;
   }

   public static boolean j(BlockGetter var0, BlockPos var1, FluidState var2) {
      FluidState var7 = null;
      int var3 = mo.w;
      int var10000 = (o ? 1 : 0);
      if (var3 == 0) {
         if (!o) {
            return false;
         }

         n.remove();
         var10000 = (mo.j() ? 1 : 0);
      }

      if (var3 == 0) {
         label79:
         if ((var10000 == 0)) {
            var10000 = (var2.is(FluidTags.WATER) ? 1 : 0);
            if (var3 == 0) {
               if ((var10000 == 0)) {
                  break label79;
               }

               var10000 = (ss.i(var1) ? 1 : 0);
            }

            int var4;
            label88: {
               label89: {
                  if (var3 == 0) {
                     if (var10000 != 0) {
                        var4 = 150;
                        if (var3 == 0) {
                           break label88;
                        }
                     }

                     var7 = var2;
                     if (var3 != 0) {
                        break label89;
                     }

                     var10000 = (var2.isSource() ? 1 : 0);
                  }

                  if ((var10000 == 0)) {
                     var7 = var2;
                     if (var3 != 0) {
                        break label89;
                     }

                     if (var2.hasProperty(FlowingFluid.FALLING)) {
                        var7 = var2;
                        if (var3 != 0) {
                           break label89;
                        }

                        if ((Boolean)var2.getValue(FlowingFluid.FALLING)) {
                           var4 = 160;
                           if (var3 == 0) {
                              break label88;
                           }
                        }
                     }
                  }

                  var7 = var2;
               }

               label47: {
                  Vec3 var5;
                  var5 = var7.getFlow(var0, var1);
                  double var10;
                  var10000 = (var10 = var5.x - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
                  label46:
                  if (var3 == 0) {
                     if (var10000 == 0) {
                        double var11;
                        var10000 = (var11 = var5.z - 0.0) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
                        if (var3 != 0) {
                           break label46;
                        }

                        if (var10000 == 0) {
                           var10000 = 224;
                           break label47;
                        }
                     }

                     var10000 = 192;
                  }

                  var10000 += (int)Math.round(Math.atan2(var5.z, var5.x) * 32.0 / (Math.PI * 2)) & 31;
               }

               var4 = var10000;
            }

            n.set(var4);
            return true;
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static int z(int var0) {
      int var1 = mo.w;
      int var10000 = (o ? 1 : 0);
      if (var1 == 0) {
         if (o) {
            Integer var2 = n.get();
            return var2 == null ? var0 : var0 & 16777215 | var2 << 24;
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static void Q() {
      n.remove();
   }

   private static int o(BlockState var0) {
      int var4 = 0;
      int var10000 = mo.w;
      String var2 = BuiltInRegistries.BLOCK.getKey(var0.getBlock()).getPath();
      int var1 = var10000;
      String var3 = var2;
      if (var1 == 0) {
         if (var2.endsWith("_leaves")) {
            return 1;
         }

         var3 = var2;
      }

      if (var1 == 0) {
         if (var3.equals("vine")) {
            return 2;
         }

         var3 = var2;
      }

      label78: {
         label84: {
            String var10001 = "_log";
            if (var1 == 0) {
               if (!var3.endsWith(var10001)) {
                  var4 = (((var2.endsWith("_stem") ? 1 : 0) != 0) ? 1 : 0);
                  if (var1 != 0) {
                     break label78;
                  }

                  if (var4 == 0) {
                     break label84;
                  }
               }

               var3 = var2;
               var10001 = "stripped_";
            }

            var4 = (((var3.startsWith(var10001) ? 1 : 0) != 0) ? 1 : 0);
            if (var1 != 0) {
               break label78;
            }

            if (var4 == 0) {
               return 4;
            }
         }

         var4 = (((X.contains(var2) ? 1 : 0) != 0) ? 1 : 0);
      }

      if (var1 == 0) {
         if (var4 == 0) {
            byte var6 = (byte)(var2.endsWith("_sapling") ? 1 : 0);
            if (var1 != 0) {
               return var6;
            }

            if (var6 == 0) {
               var6 = (byte)(var0.is(BlockTags.FLOWERS) ? 1 : 0);
               if (var1 != 0) {
                  return var6;
               }

               if (var6 == 0) {
                  var6 = (byte)(var0.is(BlockTags.CROPS) ? 1 : 0);
                  if (var1 != 0) {
                     return var6;
                  }

                  label53:
                  if (var6 == 0) {
                     var6 = (byte)(var0.getBlock() instanceof CropBlock ? 1 : 0);
                     if (var1 == 0) {
                        if (var6 != 0) {
                           break label53;
                        }

                        var6 = 0;
                     }

                     return var6;
                  }
               }
            }
         }

         var4 = 3;
      }

      return var4;
   }

   private static boolean k(BlockState var0) {
      int var1 = mo.w;
      BlockState var10000 = var0;
      if (var1 == 0) {
         if (o(var0) != 1) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.hasProperty(BlockStateProperties.PERSISTENT);
      if (var1 != 0) {
         return var2;
      }

      if (!var2) {
         return true;
      }

      boolean var3 = (Boolean)var0.getValue(BlockStateProperties.PERSISTENT);
      return var1 != 0 ? var3 : !var3;
   }

   private static float z(BlockState var0, int var1, BlockGetter var2, BlockPos var3) {
      int var4;
      label149: {
         var4 = mo.w;
         int var10000 = var1;
         if (var4 == 0) {
            if (var1 != 1) {
               break label149;
            }

            var10000 = (k(var0) ? 1 : 0);
         }

         if (var10000 == 0) {
            return -1.0F;
         }
      }

      MutableBlockPos var5;
      int var6;
      int var21;
      label143: {
         label152: {
            label153: {
               var5 = var3.mutable();
               var6 = 0;
               var21 = var1;
               if (var4 == 0) {
                  if (var1 != 1) {
                     break label153;
                  }

                  var21 = 0;
               }

               int var7 = var21;

               label134: {
                  while (var6 < 24) {
                     var5.move(0, -1, 0);
                     if (var4 != 0) {
                        break label134;
                     }

                     BlockState var8 = var2.getBlockState(var5);
                     BlockState var18 = var8;
                     if (var4 == 0) {
                        if (o(var8) == 4) {
                           var6++;
                           var7 = 1;
                           if (var4 == 0) {
                              break;
                           }
                        }

                        var18 = var8;
                     }

                     label130: {
                        if (var4 == 0) {
                           if (var18.isAir()) {
                              break label130;
                           }

                           var18 = var8;
                        }

                        if (o(var18) != 1) {
                           return -1.0F;
                        }
                     }

                     var6++;
                     if (var4 != 0) {
                        break;
                     }
                  }

                  if (var7 == 0) {
                     return -1.0F;
                  }
               }

               if (var4 == 0) {
                  break label152;
               }
            }

            MutableBlockPos var13 = var3.mutable();
            int var15 = 0;

            label110: {
               while (var15 < 24) {
                  var21 = o(var2.getBlockState(var13.above()));
                  if (var4 != 0 || var4 != 0) {
                     break label110;
                  }

                  if (var21 != 4) {
                     break;
                  }

                  var13.move(0, 1, 0);
                  var15++;
                  if (var4 != 0) {
                     break;
                  }
               }

               var21 = 0;
            }

            var15 = var21;
            Direction[] var9 = Direction.values();
            int var10 = var9.length;
            int var11 = 0;

            while (var11 < var10) {
               Direction var12 = var9[var11];
               if (var4 != 0) {
                  break label152;
               }

               if (var4 == 0) {
                  label89:
                  if (var12 != Direction.DOWN) {
                     byte var20 = (byte)(k(var2.getBlockState(var13.relative(var12))) ? 1 : 0);
                     if (var4 == 0) {
                        if (var20 == 0) {
                           break label89;
                        }

                        var20 = 1;
                     }

                     var15 = var20;
                     if (var4 == 0) {
                        break;
                     }
                  }

                  var11++;
               }

               if (var4 != 0) {
                  break;
               }
            }

            var21 = var15;
            if (var4 != 0) {
               break label143;
            }

            if (var15 == 0) {
               return -1.0F;
            }
         }

         var21 = 0;
      }

      int var14 = var21;

      while (true) {
         if (var14 < 24) {
            var21 = o(var2.getBlockState(var5.below()));
            if (var4 != 0 || var4 != 0) {
               break;
            }

            if (var21 == 4) {
               var5.move(0, -1, 0);
               var14++;
               if (var4 == 0) {
                  continue;
               }
            }
         }

         var21 = var6 + var14;
         break;
      }

      return var21;
   }

   private km() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record b(int kind, float blockY, float height, boolean upper) {
   }

   private record u(float x, float z, float top, int pinned) {
   }
}
