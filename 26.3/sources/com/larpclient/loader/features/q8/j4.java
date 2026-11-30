package com.larpclient.loader.features.q8;

import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.q2;
import com.larpclient.qo;
import com.larpclient.loader.np;
import com.larpclient.m5.t;
import com.larpclient.module.op;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class j4 implements np {
   private final List<BlockEntity> e = new ArrayList<>();
   private final Map<Block, ItemStack> B = new HashMap<>();
   private ClientLevel K;
   private int M;
   private static final int h = 12;
   private static final int p = 10;
   private static final int z = 160;
   private static final int b = 1073741824;
   private static final int t = -1;
   private static final int C = 14211288;
   private static  String[] a;
   private static  String[] c;

   public void reset() {
      this.M = 0;
      this.e.clear();
      this.K = null;
   }

   public void invalidate() {
      this.M = 0;
      this.e.clear();
   }

   public void clear() {
      gw.a("ESP", "StorageESP cleanup; discarded {} cached blocks", new Object[]{this.e.size()});
      this.e.clear();
      this.B.clear();
      this.K = null;
   }

   public void tick(com.larpclient.loader.np.n var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      j4 var13 = this;
      if (var2 == 0) {
         if (this.K != var3.level) {
            this.e.clear();
            this.K = var3.level;
            this.M = 0;
         }

         var13 = this;
      }

      if (var2 == 0) {
         if (var13.M++ % 10 != 0) {
            return;
         }

         var13 = this;
      }

      var13.e.clear();
      com.larpclient.module.z var4 = var1.range();
      com.larpclient.module.z var5 = var1.limit();
      int var6 = (int)Math.ceil((Double)var4.getValue() / 16.0) + 1;
      ChunkPos var7 = var3.player.chunkPosition();
      int var8 = var7.x() - var6;

      while (true) {
         if (var8 <= var7.x() + var6) {
            if (var2 != 0) {
               break;
            }

            int var9 = var7.z() - var6;

            label105: {
               while (var9 <= var7.z() + var6) {
                  if (var2 != 0) {
                     break label105;
                  }

                  label101: {
                     label116: {
                        LevelChunk var10 = var3.level.getChunkSource().getChunkNow(var8, var9);
                        LevelChunk var15 = var10;
                        if (var2 == 0) {
                           if (var10 == null) {
                              break label116;
                           }

                           var15 = var10;
                        }

                        for (BlockEntity var12 : var15.getBlockEntities().values()) {
                           if (var2 != 0) {
                              break label101;
                           }

                           label118: {
                              byte var16 = (byte)(var12.isRemoved() ? 1 : 0);
                              if (var2 == 0) {
                                 if (var16 != 0) {
                                    break label118;
                                 }

                                 var16 = (byte)(var1.included().test(var12) ? 1 : 0);
                              }

                              if (var2 == 0) {
                                 if (var16 == 0) {
                                    break label118;
                                 }

                                 double var18;
                                 var16 = (byte)((
                                          var18 = var3.player.distanceToSqr(Vec3.atCenterOf(var12.getBlockPos()))
                                             - (Double)var4.getValue() * (Double)var4.getValue()
                                       )
                                       == 0.0
                                    ? 0
                                    : (var18 < 0.0 ? -1 : 1));
                              }

                              if (var2 == 0 && var16 <= 0) {
                                 this.e.add(var12);
                              }
                           }

                           if (var2 != 0) {
                              break;
                           }
                        }
                     }

                     var9++;
                  }

                  if (var2 != 0) {
                     break;
                  }
               }

               var8++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         this.e.sort(Comparator.comparingDouble(var1x -> var3.player.distanceToSqr(Vec3.atCenterOf(var1x.getBlockPos()))));
         break;
      }

      j4 var17 = this;
      if (var2 == 0) {
         if (this.e.size() <= ((Double)var5.getValue()).intValue()) {
            return;
         }

         var17 = this;
      }

      var17.e.subList(((Double)var5.getValue()).intValue(), this.e.size()).clear();
   }

   public boolean scanned(Object var1) {
      return this.K == var1;
   }

   private static boolean n(com.larpclient.loader.np.n var0, BlockEntity var1) {
      int var2 = __$h.e;
      boolean var10000 = var1.isRemoved();
      if (var2 == 0) {
         if (!var10000) {
            var10000 = var0.included().test(var1);
            if (var2 != 0) {
               return var10000;
            }

            if (var10000) {
               BlockPos var3 = var1.getBlockPos();
               LevelChunk var4 = Minecraft.getInstance().level.getChunkSource().getChunkNow(var3.getX() >> 4, var3.getZ() >> 4);
               Object var5 = var4;
               if (var2 == 0) {
                  if (var4 == null) {
                     return false;
                  }

                  var5 = var4.getBlockEntities().get(var3);
               }

               if (var5 == var1) {
                  return true;
               }

               return false;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   private static AABB J(BlockEntity var0) {
      int var10000 = __$h.e;
      BlockPos var2 = var0.getBlockPos();
      VoxelShape var3 = var0.getBlockState().getShape(Minecraft.getInstance().level, var2);
      int var1 = var10000;
      VoxelShape var4 = var3;
      if (var1 == 0) {
         if (var3.isEmpty()) {
            return new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).move(var2).inflate(0.003);
         }

         var4 = var3;
      }

      return var4.bounds().move(var2).inflate(0.003);
   }

   private static int U(com.larpclient.loader.np.n var0, BlockEntity var1, double var2) {
      int var6;
      label31: {
         int var4 = __$h.e;
         BlockEntity var10000 = var1;
         if (var4 == 0) {
            if (var1 instanceof SpawnerBlockEntity) {
               var6 = -943189;
               break label31;
            }

            var10000 = var1;
         }

         if (var4 == 0) {
            if (var10000 instanceof EnderChestBlockEntity) {
               var6 = -5071873;
               break label31;
            }

            var10000 = var1;
         }

         var6 = (var10000 instanceof ShulkerBoxBlockEntity ? 1 : 0);
         if (var4 == 0) {
            var6 = var6 != 0 ? -1400362 : -1521772;
         }
      }

      int var5 = var6;
      return var0.style().l(var5, var2, (Double)var0.range().getValue(), 1.0, var1.getBlockPos().hashCode());
   }

   public void draw(com.larpclient.loader.np.n var1) {
      int var10000 = __$h.e;
      Minecraft var3 = Minecraft.getInstance();
      int var2 = var10000;
      if (this.K == var3.level) {
         try {
            int var4 = 0;
            int var5 = 0;
            Camera var6 = var3.gameRenderer.mainCamera();
            Vec3 var7 = var1.tracers().getValue()
               ? op.j(var6.position(), var6.rotation(), var3.player.position(), (String)var1.tracerOrigin().getValue())
               : null;

            for (BlockEntity var9 : this.e) {
               if (var2 != 0) {
                  break;
               }

               if (n(var1, var9)) {
                  double var10 = var3.player.position().distanceTo(Vec3.atCenterOf(var9.getBlockPos()));
                  double var18;
                  var10000 = (var18 = var10 - (Double)var1.range().getValue()) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
                  if (var2 == 0) {
                     if (var10000 >= 0) {
                        continue;
                     }

                     var10000 = var4++;
                  }

                  if (var10000 >= ((Double)var1.limit().getValue()).intValue()) {
                     break;
                  }

                  AABB var12;
                  int var13;
                  label67: {
                     var12 = J(var9);
                     var13 = U(var1, var9, var10);
                     com.larpclient.loader.np.n var16 = var1;
                     if (var2 == 0) {
                        if (!(Boolean)var1.boxes().getValue()) {
                           break label67;
                        }

                        var16 = var1;
                     }

                     var16.style().m(var12, (String)var1.mode().getValue(), var13);
                  }

                  label61:
                  if (var7 != null) {
                     double var19;
                     var10000 = (var19 = var10 - (Double)var1.tracerRange().getValue()) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
                     if (var2 == 0) {
                        if (var10000 > 0) {
                           break label61;
                        }

                        var10000 = var5++;
                     }

                     if (var2 == 0) {
                        if (var10000 >= ((Double)var1.tracerLimit().getValue()).intValue()) {
                           break label61;
                        }

                        var10000 = var13 >>> 24;
                     }

                     if (var10000 != 0) {
                        var1.style().B(var7, var12.getCenter(), var13);
                     }
                  }

                  if (var2 != 0) {
                     break;
                  }
               }
            }
         } catch (RuntimeException var14) {
            gw.f("ESP", "Storage overlay failed", var14);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void renderLabels(com.larpclient.loader.np.n var1, GuiGraphicsExtractor var2) {
      java.lang.String var60 = null;
      float var3x = 0;
      float var6 = 0;
      int var54 = 0;
      BlockEntity var59 = null;
      ArrayList var61 = null;
      int var10000 = __$h.e;
      Minecraft var4 = Minecraft.getInstance();
      int var3 = var10000;
      long var5 = q2.W();
      boolean var41 = false /* VF: Semaphore variable */;

      label315: {
         short var10001;
         try {
            var41 = true;
            Camera var7 = var4.gameRenderer.mainCamera();
            Vec3 var8 = var7.position();
            Matrix4f var9 = var7.getViewRotationProjectionMatrix(new Matrix4f());
            Vector3f var10 = var7.rotation().transform(new Vector3f(0.0F, 1.0F, 0.0F));
            int var11 = var4.getWindow().getGuiScaledWidth();
            int var12 = var4.getWindow().getGuiScaledHeight();
            boolean var13 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
            float var14 = ((Double)var1.labelScale().getValue()).floatValue();
            int var15 = ((Double)var1.labelLimit().getValue()).intValue();
            HashSet var16 = new HashSet();
            ArrayList var17 = new ArrayList();
            ArrayList var18 = new ArrayList();

            for (BlockEntity var20 : this.e) {
               if (var3 != 0) {
                  var41 = false;
                  return;
               }

               var10000 = var18.size();
               if (var3 == 0) {
                  if (var10000 >= var15) {
                     break;
                  }

                  var10000 = (n(var1, var20) ? 1 : 0);
               }

               if (var10000 != 0) {
                  BlockPos var21 = var20.getBlockPos();
                  double var22 = var4.player.position().distanceTo(Vec3.atCenterOf(var21));
                  double var56 = var22;
                  if (var3 == 0) {
                     if (var22 >= (Double)var1.range().getValue()) {
                        continue;
                     }

                     var56 = var22;
                  }

                  if (!(var56 > (Double)var1.labelRange().getValue())) {
                     BlockPos var24 = op.I(var20);
                     AABB var25 = J(var20);
                     if (var3 == 0) {
                        label249:
                        if (var24 != null) {
                           if (var16.contains(var24)) {
                              continue;
                           }

                           label295: {
                              BlockEntity var27 = var4.level.getBlockEntity(var24);
                              BlockEntity var57 = var27;
                              if (var3 == 0) {
                                 if (!(var27 instanceof ChestBlockEntity)) {
                                    break label295;
                                 }

                                 var57 = var27;
                              }

                              ChestBlockEntity var26 = (ChestBlockEntity)var57;
                              if (var3 == 0) {
                                 if (!n(var1, var26)) {
                                    break label295;
                                 }

                                 var25 = var25.minmax(J(var26));
                              }

                              if (var3 == 0) {
                                 break label249;
                              }
                           }

                           var24 = null;
                        }

                        var16.add(var21);
                     }

                     Vec3 var45 = new Vec3((var25.minX + var25.maxX) / 2.0, var25.maxY + 0.25, (var25.minZ + var25.maxZ) / 2.0);
                     t var46 = com.larpclient.m5.n(var45, var8, var9, var10, var11, var12, var13);
                     if (var46 != null) {
                        int var28 = U(var1, var20, var22);
                        double var29 = (var28 >>> 24) / 255.0;
                        double var63;
                        var10000 = (var63 = var29 - 0.03) == 0.0 ? 0 : (var63 < 0.0 ? -1 : 1);
                        if (var3 == 0) {
                           if (var10000 < 0) {
                              continue;
                           }

                           var10000 = (var1.style().E() ? 1 : 0);
                        }

                        label244: {
                           label296: {
                              label242:
                              if (var3 == 0) {
                                 if (var10000 == 0) {
                                    var10000 = (n(var8, var45, var21, var24) ? 1 : 0);
                                    if (var3 != 0) {
                                       break label242;
                                    }

                                    if (var10000 != 0) {
                                       continue;
                                    }
                                 }

                                 var59 = var20;
                                 if (var3 != 0) {
                                    break label296;
                                 }

                                 var10000 = (var20 instanceof SpawnerBlockEntity ? 1 : 0);
                              }

                              if (var10000 == 0) {
                                 var60 = null;
                                 break label244;
                              }

                              var59 = var20;
                           }

                           SpawnerBlockEntity var32 = (SpawnerBlockEntity)var59;
                           var60 = m(var32);
                        }

                        String var31 = var60;
                        MutableComponent var47 = Component.literal(n(op.g(var20, var24 != null)) + " ")
                           .append(Component.literal(op.u(var31, var22)).withColor(14211288));
                        ItemStack var33 = var1.labelIcons().getValue() ? this.L(var20) : ItemStack.EMPTY;
                        byte var62 = (byte)(var33.isEmpty() ? 1 : 0);
                        if (var3 == 0) {
                           var62 = (byte)(var62 != 0 ? 0 : 12);
                        }

                        int var34 = 1 + var62 + var4.font.width(var47) + 1;
                        float var35 = var46.x() - var34 * var14 / 2.0F;
                        float var36 = var46.y() - 12.0F * var14;
                        float[] var37 = new float[]{var35, var36, var35 + var34 * var14, var36 + 12.0F * var14};
                        if (var3 == 0) {
                           label226: {
                              if ((Boolean)var1.labelOverlap().getValue()) {
                                 var61 = var17;
                                 if (var3 != 0) {
                                    break label226;
                                 }

                                 if (var17.stream().anyMatch(var1x -> {
                                    int var2x;
                                    float[] var4x;
                                    byte var7x;
                                    label43: {
                                       label44: {
                                          var2x = __$h.e;
                                          float var10000x = var37[0];
                                          float[] var10001x = var1x;
                                          if (var2x == 0) {
                                             if (!(var10000x < var1x[2] + 1.0F)) {
                                                return false;
                                             }

                                             var3x = var37[2];
                                             var6 = 1.0F;
                                             if (var2x != 0) {
                                                break label44;
                                             }

                                             var10000x = var3x + 1.0F;
                                             var10001x = var1x;
                                          }

                                          if (!(var10000x > var10001x[0])) {
                                             return false;
                                          }

                                          var4x = var37;
                                          var7x = 1;
                                          if (var2x != 0) {
                                             break label43;
                                          }

                                          var3x = var37[1];
                                          var6 = var1x[3] + 1.0F;
                                       }

                                       if (!(var3x < var6)) {
                                          return false;
                                       }

                                       var4x = var37;
                                       var7x = 3;
                                    }

                                    float var8x;
                                    int var5x = (var8x = var4x[var7x] + 1.0F - var1x[1]) == 0.0F ? 0 : (var8x < 0.0F ? -1 : 1);
                                    return (boolean)(var2x != 0 ? (var5x != 0) : var5x > 0);
                                 }) && var3 == 0) {
                                    continue;
                                 }
                              }

                              var17.add(var37);
                              var61 = var18;
                           }

                           var61.add(new com.larpclient.loader.features.q8.j4.b(var46.x(), var46.y(), var34, var47, var33, var29));
                        }

                        if (var3 != 0) {
                           break;
                        }
                     }
                  }
               }
            }

            int var44 = var18.size() - 1;

            while (var44 >= 0) {
               f(var2, (com.larpclient.loader.features.q8.j4.b)var18.get(var44), var14);
               if (var3 != 0) {
                  var41 = false;
                  return;
               }

               var44--;
               if (var3 != 0) {
                  var41 = false;
                  break label315;
               }
            }

            var41 = false;
            break label315;
         } catch (RuntimeException var42) {
            gw.f("ESP", "Storage name tags failed", var42);
            var54 = -25347;
            var10001 = -29681;
            var41 = false;
         } finally {
            if (var41) {
               q2.h(a(-25347, -29681), var5);
            }
         }

         q2.h(a(var54, var10001), var5);
         return;
      }

      q2.h("StorageESP labels", var5);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void f(GuiGraphicsExtractor var0, com.larpclient.loader.features.q8.j4.b var1, float var2) {
      int var10000 = __$h.e;
      Minecraft var4 = Minecraft.getInstance();
      int var3 = var10000;
      var0.pose().pushMatrix();
      boolean var8 = false /* VF: Semaphore variable */;

      try {
         var8 = true;
         var0.pose().translate(R(var1.x() - var1.width() * var2 / 2.0F), R(var1.y() - 12.0F * var2)).scale(var2);
         qo.M(var0, 0, 0, var1.width(), 12, gb.b(1073741824, var1.alpha()));
         byte var5 = 1;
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

   private static String n(String var0) {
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

   private static float R(float var0) {
      double var1 = Minecraft.getInstance().getWindow().getGuiScale();
      return (float)(Math.round(var0 * var1) / var1);
   }

   private static boolean n(Vec3 var0, Vec3 var1, BlockPos var2, BlockPos var3) {
      int var10000 = __$h.e;
      Minecraft var5 = Minecraft.getInstance();
      BlockHitResult var6 = var5.level.clip(new ClipContext(var0, var1, net.minecraft.world.level.ClipContext.Block.COLLIDER, Fluid.NONE, var5.player));
      int var4 = var10000;
      BlockHitResult var7 = var6;
      if (var4 == 0) {
         if (var6.getType() != Type.BLOCK) {
            return false;
         }

         var7 = var6;
      }

      BlockPos var8 = var7.getBlockPos();
      BlockPos var10001 = var2;
      if (var4 == 0) {
         if (var8.equals(var2)) {
            return false;
         }

         var8 = var6.getBlockPos();
         var10001 = var3;
      }

      boolean var9 = var8.equals(var10001);
      return var4 != 0 ? var9 : !var9;
   }

   private ItemStack L(BlockEntity var1) {
      return this.B.computeIfAbsent(var1.getBlockState().getBlock(), var0 -> new ItemStack(var0.asItem()));
   }

   private static String m(SpawnerBlockEntity var0) {
      int var1 = __$h.e;

      try {
         Entity var2 = var0.getSpawner().getOrCreateDisplayEntity(Minecraft.getInstance().level, var0.getBlockPos());
         Entity var10000 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return null;
            }

            var10000 = var2;
         }

         return var10000.getType().getDescription().getString();
      } catch (RuntimeException var3) {
         gw.f("ESP", "Spawner mob name unavailable; tag shows the block name", var3);
         return null;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class b { public b(Object... args) {} 
    public static int x(Object... args) { return 0; }

    public static int width(Object... args) { return 0; }

    public static int y(Object... args) { return 0; }

    public static float alpha(Object... args) { return 0; }

    public static boolean icon(Object... args) { return false; }

    public static <T> T line(Object... args) { return null; }
}
}
