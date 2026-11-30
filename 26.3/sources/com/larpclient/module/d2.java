package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.pk;
import com.larpclient.rm;
import com.larpclient.loader.u4;
import com.larpclient.loader.features.q5.nv;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class d2 extends Module {
   private static  boolean s;
   private static Supplier<u4> N;
   private static d2 U;
   private long j = Long.MIN_VALUE;
   private boolean c;
   private static  String[] a;
   private static  String[] b;

   public d2() {
      super("Jesus", "Lets you walk on water. Hold sneak to swim like normal", Category.MOVEMENT, -1);
      U = this;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   @Override
   public void onEnable() {
      this.j = Long.MIN_VALUE;
      this.c = false;
      gw.a(b(-9048, 1925), "Enabled: water surfaces only; sneak and long falls retain normal swimming");
   }

   @Override
   public void onDisable() {
      this.j = Long.MIN_VALUE;
      this.c = false;
      gw.a("Jesus", "Released water support; native collision restored");
   }

   @Override
   public String getStatus() {
      boolean var1 = d0.Q;
      d2 var10000 = this;
      if (!var1) {
         if (!this.isRuntimeActive()) {
            return "Inactive";
         }

         var10000 = this;
      }

      if (!var1) {
         if (!var10000.L()) {
            return "Paused; native water movement";
         }

         var10000 = this;
      }

      long var2 = var10000.j;
      if (!var1) {
         if (var10000.j == Long.MIN_VALUE) {
            return "Approach the water surface from above";
         }

         var2 = mc.level.getGameTime() - this.j;
      }

      return var2 <= 1L ? "Walking on water" : "Approach the water surface from above";
   }

   private boolean L() {
      boolean var8 = false;
      boolean var1 = d0.Q;
      int var10000 = (this.isInGame() ? 1 : 0);
      if (!var1) {
         if (var10000 != 0) {
            var10000 = (pk.G() ? 1 : 0);
            if (var1) {
               return var10000;
            }

            if (var10000 != 0) {
               LocalPlayer var2 = mc.player;
               var10000 = (var2.isSpectator() ? 1 : 0);
               if (!var1) {
                  if (!(var10000 != 0)) {
                     var10000 = (var2.isPassenger() ? 1 : 0);
                     if (var1) {
                        return var10000;
                     }

                     if (!(var10000 != 0)) {
                        var10000 = (var2.isFallFlying() ? 1 : 0);
                        if (var1) {
                           return var10000;
                        }

                        if (!(var10000 != 0)) {
                           var10000 = (var2.getAbilities().flying ? 1 : 0);
                           if (var1) {
                              return var10000;
                           }

                           if (!(var10000 != 0)) {
                              if (var1) {
                                 return var2.noPhysics;
                              }

                              if (!var2.noPhysics) {
                                 var10000 = (var2.isSleeping() ? 1 : 0);
                                 if (var1) {
                                    return var10000;
                                 }

                                 if (!(var10000 != 0)) {
                                    var10000 = (var2.isMobilityRestricted() ? 1 : 0);
                                    if (var1) {
                                       return var10000;
                                    }

                                    if (!(var10000 != 0)) {
                                       var10000 = (var2.onClimbable() ? 1 : 0);
                                       if (var1) {
                                          return var10000;
                                       }

                                       if (!(var10000 != 0)) {
                                          var10000 = (var2.isInLava() ? 1 : 0);
                                          if (var1) {
                                             return var10000;
                                          }

                                          if (!(var10000 != 0)) {
                                             var10000 = (var2.isShiftKeyDown() ? 1 : 0);
                                             if (var1) {
                                                return var10000;
                                             }

                                             if (!(var10000 != 0)) {
                                                var10000 = (mc.options.keyShift.isDown() ? 1 : 0);
                                                if (var1) {
                                                   return var10000;
                                                }

                                                if (!(var10000 != 0)) {
                                                   double var9;
                                                   var10000 = (var9 = var2.fallDistance - 3.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
                                                   if (var1) {
                                                      return (boolean)(var10000 != 0);
                                                   }

                                                   if (var10000 <= 0) {
                                                      ds var4;
                                                      label74: {
                                                         dc var3 = dc.j();
                                                         var4 = ds.e();
                                                         dc var6 = var3;
                                                         if (!var1) {
                                                            if (var3 == null) {
                                                               break label74;
                                                            }

                                                            var6 = var3;
                                                         }

                                                         if (var6.j$Z()) {
                                                            return false;
                                                         }
                                                      }

                                                      label66: {
                                                         label125: {
                                                            ds var7 = var4;
                                                            if (!var1) {
                                                               if (var4 == null) {
                                                                  break label125;
                                                               }

                                                               var7 = var4;
                                                            }

                                                            var8 = var7.H();
                                                            if (var1) {
                                                               break label66;
                                                            }

                                                            if (var8) {
                                                               return false;
                                                            }
                                                         }

                                                         var8 = rm.T();
                                                      }

                                                      if (var1) {
                                                         return var8;
                                                      }

                                                      if (!var8) {
                                                         return true;
                                                      }

                                                      return false;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  var10000 = ((boolean)(0 != 0) ? 1 : 0);
               }

               return var10000;
            }
         }

         var10000 = 0;
      }

      return (boolean)(var10000 != 0);
   }

   public static VoxelShape E(BlockState var0, CollisionGetter var1, BlockPos var2, EntityCollisionContext var3, VoxelShape var4) {
      net.minecraft.world.phys.shapes.VoxelShape var14 = null;
      d2 var6 = U;
      boolean var5 = d0.Q;
      d2 var10000 = var6;
      if (!var5) {
         if (var6 == null) {
            return var4;
         }

         var10000 = var6;
      }

      if (var10000.isRuntimeActive()) {
         try {
            if (var1 == getMc().level && var3.getEntity() == mc.player) {
               boolean var10 = var0.getBlock() instanceof LiquidBlock;
               if (!var5) {
                  if (!var10) {
                     return var4;
                  }

                  if (var5) {
                     return var4;
                  }

                  var10 = var4.isEmpty();
               }

               if (var10) {
                  boolean var12 = var3.isDescending();
                  if (!var5) {
                     if (var12) {
                        return var4;
                     }

                     var12 = var6.L();
                  }

                  if (var12) {
                     label57: {
                        u4 var7 = q();
                        u4 var13 = var7;
                        if (!var5) {
                           if (var7 == null) {
                              var14 = null;
                              break label57;
                           }

                           var13 = var7;
                        }

                        var14 = var13.surface(var0, var1, var2, var3);
                     }

                     VoxelShape var8;
                     label88: {
                        var8 = var14;
                        if (!var5) {
                           if (var8 == null) {
                              return var4;
                           }

                           var6.j = mc.level.getGameTime();
                           if (var5) {
                              break label88;
                           }
                        }

                        if (var6.c) {
                           return var8;
                        }

                        var6.c = true;
                     }

                     gw.a("Jesus", "Water support active at native fluid height; no forced motion or extra packets");
                     return var8;
                  }
               }
            }

            return var4;
         } catch (RuntimeException var9) {
            gw.F("Jesus", "Water collision query failed; disabling and returning native collision", var9);
            var6.disable();
            return var4;
         }
      } else {
         return var4;
      }
   }

   private static u4 q() {
      boolean var0 = d0.Q;
      u4 var1;
      if (s) {
         var1 = N;
         if (!var0) {
            if (N == null) {
               return null;
            }

            var1 = N.get();
         }

         var1 = var1;
      } else {
         var1 = nv.r;
      }

      return var1;
   }

   public static void s(Supplier<u4> var0) {
      if (!s) {
         throw new IllegalStateException("The streamed Jesus host requires its bootstrap marker");
      }

      N = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
