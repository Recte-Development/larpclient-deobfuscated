package com.larpclient;

import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class q7 {
   private static  List<q7.w> w;
   private static boolean X;
   private static boolean c;
   private static boolean N;
   private static  List<q7.c> W;
   private static q7.c s;
   private static int e;
   private static long E;
   private static  Set<Integer> T;
   private static String k;
   private static boolean K;
   public static int A;
   private static  String[] a;
   private static  String[] b;

   public static void j(Module var0, Runnable var1, BooleanSupplier var2) {
      w.add(new q7.w(var0, var1, var2));
   }

   public static boolean i(Module var0) {
      boolean var10000 = qe.L;
      C();
      boolean var1 = var10000;
      if (z(var0)) {
         String var2 = k;
         if (!var1) {
            if (k == null) {
               return true;
            }

            var2 = k;
         }

         var10000 = var2.equals(var0.getName());
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public static boolean D(Module var0, Runnable var1, BooleanSupplier var2) {
      String var9;
      label140: {
         boolean var10000 = qe.L;
         C();
         boolean var3 = var10000;
         Module var7 = var0;
         if (!var3) {
            if (var0 == null) {
               return false;
            }

            var7 = var0;
         }

         boolean var8 = var7.isRuntimeActive();
         if (var3) {
            return var8;
         }

         if (var8) {
            boolean var10 = n();
            if (var3) {
               return var10;
            }

            if (var10) {
               boolean var11 = var2.getAsBoolean();
               if (var3) {
                  return var11;
               }

               if (var11 && s == null) {
                  if (var3) {
                     return X;
                  }

                  if (!X) {
                     boolean var12 = T.isEmpty();
                     if (var3) {
                        return var12;
                     }

                     if (var12) {
                        var9 = k;
                        if (var3) {
                           break label140;
                        }

                        if (k != null) {
                           var9 = k;
                           if (var3) {
                              break label140;
                           }

                           if (!k.equals(var0.getName())) {
                              return false;
                           }
                        }

                        var9 = var0.getName();
                        break label140;
                     }
                  }
               }
            }
         }

         return false;
      }

      k = var9;
      X = true;
      c = true;

      try {
         var1.run();
      } finally {
         c = false;
      }

      return true;
   }

   public static boolean a(Runnable var0) {
      boolean var10000 = qe.L;
      C();
      boolean var1 = var10000;
      var10000 = W();
      if (!var1) {
         if (var10000) {
            var10000 = rm.L$Z();
            if (var1) {
               return var10000;
            }

            if (!var10000 && s == null) {
               if (var1) {
                  return X;
               }

               if (!X) {
                  var10000 = T.isEmpty();
                  if (var1) {
                     return var10000;
                  }

                  label74:
                  if (var10000) {
                     String var6 = k;
                     if (!var1) {
                        if (k != null) {
                           break label74;
                        }

                        var6 = a(-29214, 22402);
                     }

                     k = var6;
                     X = true;
                     c = true;

                     try {
                        var0.run();
                     } finally {
                        c = false;
                     }

                     return true;
                  }
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean W(Module var0, Entity var1, double var2) {
      boolean var10000 = qe.L;
      C();
      boolean var4 = var10000;
      if (var0 != null && var1 != null) {
         var10000 = var0.isRuntimeActive();
         if (var4) {
            return var10000;
         }

         if (var10000 && s == null) {
            if (var4) {
               return X;
            }

            if (!X) {
               var10000 = y(var0.getName(), var1);
               if (var4) {
                  return var10000;
               }

               if (var10000) {
                  var10000 = V(var1, var2);
                  if (var4) {
                     return var10000;
                  }

                  if (var10000) {
                     Minecraft var5 = Minecraft.getInstance();
                     q7.c var6 = new q7.c(var0, var1, var2, false, () -> true, 1);
                     Q(var6);
                     return rm.c(var5.player);
                  }
               }
            }
         }
      }

      return false;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean n(Module var0, Entity var1, Runnable var2) {
      boolean var11;
      label82: {
         var11 = qe.L;
         C();
         boolean var3 = var11;
         if (var0 != null && var1 != null) {
            var11 = var0.isRuntimeActive();
            if (var3) {
               return var11;
            }

            if (var11) {
               var11 = z(var0);
               if (var3) {
                  return var11;
               }

               if (var11 && s == null) {
                  if (var3) {
                     return X;
                  }

                  if (!X) {
                     var11 = P(var0.getName(), var1);
                     if (var3) {
                        break label82;
                     }

                     if (var11) {
                        K = true;
                        boolean var6 = false /* VF: Semaphore variable */;

                        try {
                           var6 = true;
                           var2.run();
                           var6 = false;
                        } finally {
                           if (var6) {
                              K = false;
                           }
                        }

                        var11 = false;
                        break label82;
                     }
                  }
               }
            }
         }

         return false;
      }

      K = var11;
      return true;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean u(Module var0, Entity var1, Runnable var2) {
      boolean var11;
      label70: {
         var11 = qe.L;
         C();
         boolean var3 = var11;
         if (var0 != null && var1 != null) {
            var11 = var0.isRuntimeActive();
            if (var3) {
               return var11;
            }

            if (var11) {
               var11 = z(var0);
               if (var3) {
                  return var11;
               }

               if (var11) {
                  var11 = T.contains(var1.getId());
                  if (var3) {
                     break label70;
                  }

                  if (var11) {
                     K = true;
                     boolean var6 = false /* VF: Semaphore variable */;

                     try {
                        var6 = true;
                        var2.run();
                        var6 = false;
                     } finally {
                        if (var6) {
                           K = false;
                        }
                     }

                     var11 = false;
                     break label70;
                  }
               }
            }
         }

         return false;
      }

      K = var11;
      return true;
   }

   public static boolean t() {
      boolean var0 = qe.L;
      boolean var10000 = K;
      if (!var0) {
         if (!K) {
            if (var0) {
               return c;
            }

            if (!c) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static boolean y() {
      java.lang.String var1 = null;
      boolean var0 = qe.L;
      boolean var10000 = c;
      if (!var0) {
         if (c) {
            return true;
         }

         var10000 = n();
      }

      if (!var0) {
         if (!var10000) {
            return false;
         }

         C();
         var10000 = rm.y();
      }

      if (!var0) {
         if (!var10000) {
            if (s == null) {
               var1 = k;
               label38:
               if (!var0) {
                  if (k != null) {
                     var1 = k;
                     if (var0) {
                        break label38;
                     }

                     if (!k.equals(a(-29197, -2702))) {
                        return false;
                     }
                  }

                  X = true;
                  var1 = a(-29197, -2702);
               }

               k = var1;
               N = true;
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean i() {
      C();
      return N;
   }

   public static void S() {
      N = false;
   }

   public static boolean K() {
      return W() && Minecraft.getInstance().gui.screen() == null;
   }

   private static boolean W() {
      boolean var10000 = qe.L;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      Minecraft var2 = var1;
      if (!var0) {
         if (var1.player == null) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2.level == null) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (var2.gameMode == null) {
            return false;
         }

         var2 = var1;
      }

      if (!var0) {
         if (!var2.player.isAlive()) {
            return false;
         }

         var2 = var1;
      }

      var10000 = var2.player.isSpectator();
      return var0 ? var10000 : !var10000;
   }

   public static boolean n() {
      boolean var0 = qe.L;
      boolean var10000 = K();
      if (!var0) {
         if (!var10000) {
            return false;
         }

         var10000 = rm.L$Z();
      }

      return var0 ? var10000 : !var10000;
   }

   public static boolean z(Module var0) {
      boolean var1 = qe.L;
      boolean var10000 = J(var0);
      if (!var1) {
         if (!var10000) {
            return false;
         }

         var10000 = rm.L$Z();
      }

      if (var1) {
         return var10000;
      }

      if (!var10000) {
         return true;
      }

      var10000 = N(var0);
      return var1 ? var10000 : var10000;
   }

   public static boolean N(Module var0) {
      boolean var1 = qe.L;
      Module var10000 = var0;
      if (!var1) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (!var10000.isRuntimeActive()) {
            return false;
         }

         var10000 = var0;
      }

      boolean var2 = var10000.allowsDetachedCamera();
      return var1 ? var2 : var2;
   }

   public static boolean J(Module var0) {
      boolean var1 = qe.L;
      if (W()) {
         boolean var10000 = w(Minecraft.getInstance().gui.screen() != null, var0);
         if (var1) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public static boolean w(boolean var0, Module var1) {
      boolean var2 = qe.L;
      boolean var10000 = var0;
      if (!var2) {
         if (var0) {
            Module var3 = var1;
            if (!var2) {
               if (var1 == null) {
                  return false;
               }

               var3 = var1;
            }

            if (!var2) {
               if (!var3.isRuntimeActive()) {
                  return false;
               }

               var3 = var1;
            }

            var10000 = var3.allowsScreenInteractions();
            if (var2) {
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

   public static boolean V() {
      boolean var0 = qe.L;
      boolean var10000 = W.isEmpty();
      if (!var0) {
         if (var10000) {
            var10000 = w.isEmpty();
            if (var0) {
               return var10000;
            }

            if (var10000 && s == null) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static void M() {
      W.clear();
      w.clear();
      C();
   }

   private static void C() {
      boolean var10000 = qe.L;
      ClientLevel var1 = Minecraft.getInstance().level;
      boolean var0 = var10000;
      ClientLevel var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return;
         }

         var2 = var1;
      }

      M(var2.getGameTime());
   }

   private static void M(long var0) {
      boolean var2 = qe.L;
      long var10000 = E;
      if (!var2) {
         if (E == var0) {
            return;
         }

         var10000 = var0;
      }

      E = var10000;
      T.clear();
      k = null;
      X = false;
      N = false;
   }

   public static void V$V() {
      a6.s();
      rm.o();
      W.clear();
      w.clear();
      X = false;
      N = false;
      c = false;
      s = null;
      T.clear();
      k = null;
      E = Long.MIN_VALUE;
      K = false;
   }

   public static void y(Module var0) {
      boolean var10000 = qe.L;
      W.removeIf(var1x -> var1x.source == var0);
      w.removeIf(var1x -> var1x.source == var0);
      boolean var1 = var10000;
      q7.c var2 = s;
      if (!var1) {
         if (s == null) {
            return;
         }

         var2 = s;
      }

      if (var2.source == var0) {
         s = null;
      }
   }

   public static void J(Module var0, Entity var1, double var2, boolean var4, BooleanSupplier var5) {
      d(var0, var1, var2, var4, var5, 1);
   }

   public static void d(Module var0, Entity var1, double var2, boolean var4, BooleanSupplier var5, int var6) {
      W.add(new q7.c(var0, var1, var2, var4, var5, var6));
   }

   public static void p(Module var0, Entity var1, double var2, BooleanSupplier var4, Supplier<float[]> var5, Runnable var6) {
      W.add(new q7.c(var0, var1, var2, false, var4, 1, var5, var6, var0x -> {}));
   }

   public static double f(Entity var0) {
      return by.Z(Minecraft.getInstance().player.getEyePosition(), var0.getBoundingBox());
   }

   public static boolean V(Entity var0, double var1) {
      boolean var10000 = qe.L;
      LocalPlayer var4 = Minecraft.getInstance().player;
      boolean var3 = var10000;
      Object var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return false;
         }

         var5 = var0;
      }

      boolean var6 = T((Entity)var5, var1, var4.getLookAngle());
      return var3 ? var6 : var6;
   }

   public static void I(Module var0, Entity var1, double var2, boolean var4, BooleanSupplier var5, int var6, Runnable var7, Consumer<String> var8) {
      W.add(new q7.c(var0, var1, var2, var4, var5, var6, null, var7, var8));
   }

   public static boolean L() {
      boolean var0 = qe.L;
      Minecraft var10000 = Minecraft.getInstance();
      if (!var0) {
         if (var10000.player == null) {
            return false;
         }

         var10000 = Minecraft.getInstance();
      }

      float var2;
      int var1 = (var2 = var10000.player.getAttackStrengthScale(0.0F) - 1.0F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
      return (boolean)(var0 ? (var1 != 0) : var1 >= 0);
   }

   public static double M(double var0) {
      LocalPlayer var2 = Minecraft.getInstance().player;
      return var2 == null ? 0.0 : Math.max(0.0, Math.min(var0, var2.entityInteractionRange()));
   }

   public static boolean T(Entity var0, double var1, Vec3 var3) {
      return E(var0, var1, var3) == null;
   }

   public static String E(Entity var0, double var1, Vec3 var3) {
      boolean var4 = qe.L;
      if (!n() || var0 == null) {
         return a(-29215, -1900);
      }

      if (rm.M()) {
         return a(-29198, -22877);
      }

      Minecraft var5;
      Entity var10000;
      label73: {
         label74: {
            label75: {
               label76: {
                  var5 = Minecraft.getInstance();
                  var10000 = var0;
                  if (!var4) {
                     if (var0 == var5.player) {
                        return a(-29203, 14942);
                     }

                     var10000 = var0;
                     if (var4) {
                        break label76;
                     }
                  }

                  if (var10000.level() != var5.level) {
                     return a(-29203, 14942);
                  }

                  var10000 = var0;
                  if (var4) {
                     break label75;
                  }
               }

               if (!var10000.isAlive()) {
                  return a(-29203, 14942);
               }

               var10000 = var0;
               if (var4) {
                  break label74;
               }
            }

            if (var10000.isRemoved()) {
               return a(-29203, 14942);
            }

            var10000 = var0;
            if (var4) {
               break label73;
            }
         }

         if (var10000.isSpectator()) {
            return a(-29203, 14942);
         }

         var10000 = var0;
      }

      if (var10000.isPickable()) {
         double var6 = M(var1);
         Vec3 var8 = var5.player.getEyePosition();
         if (f(var0) > var6 + 1.0E-7) {
            return a(-29216, 20518);
         }

         Optional var9 = by.e(var8, var3, var0.getBoundingBox().inflate(var0.getPickRadius()), var6);
         boolean var10 = var9.isEmpty();
         if (!var4) {
            if (var10) {
               return a(-29204, -23402);
            }

            var10 = w(var0, var8, (Vec3)var9.get(), x(var0, var8));
         }

         return var10 ? null : a(-29210, -1207);
      } else {
         return a(-29203, 14942);
      }
   }

   private static List<Entity> x(Entity var0, Vec3 var1) {
      Minecraft var2 = Minecraft.getInstance();
      return var2.level.getEntities(var2.player, var0.getBoundingBox().minmax(new AABB(var1, var1)).inflate(1.0));
   }

   private static boolean w(Entity var0, Vec3 var1, Vec3 var2, List<Entity> var3) {
      boolean var11 = false;
      Minecraft var5 = Minecraft.getInstance();
      int var10000 = (qe.L ? 1 : 0);
      BlockHitResult var6 = var5.level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, var5.player));
      boolean var4 = (boolean)(var10000 != 0);
      if (var6.getType() != Type.MISS) {
         double var12;
         var10000 = (var12 = var1.distanceToSqr(var6.getLocation()) + 1.0E-7 - var1.distanceToSqr(var2)) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
         if (var4) {
            return (boolean)(var10000 != 0);
         }

         if (var10000 < 0) {
            return false;
         }
      }

      Iterator var7 = var3.iterator();

      while (true) {
         if (var7.hasNext()) {
            Entity var8 = (Entity)var7.next();
            Entity var10 = var8;
            if (!var4) {
               if (var8 == var0) {
                  continue;
               }

               var10 = var8;
            }

            if (!var4) {
               if (!var10.isPickable()) {
                  continue;
               }

               var10 = var8;
            }

            var11 = var10.isSpectator();
            if (!var4) {
               if (var11) {
                  continue;
               }

               var11 = by.N(var1, var2, var8.getBoundingBox());
            }

            if (var4) {
               break;
            }

            if (var11) {
               var11 = false;
               break;
            }

            if (!var4) {
               continue;
            }
         }

         return true;
      }

      return var11;
   }

   public static BlockHitResult a(BlockPos var0, double var1) {
      return !n() ? null : g(var0, var1, Minecraft.getInstance().player.getLookAngle());
   }

   public static BlockHitResult g(BlockPos var0, double var1, Vec3 var3) {
      boolean var4 = qe.L;
      if (!n()) {
         return null;
      }

      Minecraft var5 = Minecraft.getInstance();
      double var6 = Math.max(0.0, Math.min(var1, var5.player.blockInteractionRange()));
      Vec3 var8 = var5.player.getEyePosition();
      Vec3 var9 = var8.add(var3.normalize().scale(var6));
      BlockHitResult var10 = var5.level.clip(new ClipContext(var8, var9, Block.OUTLINE, Fluid.NONE, var5.player));
      BlockHitResult var10000 = var10;
      if (!var4) {
         if (var10.getType() != Type.BLOCK) {
            return null;
         }

         var10000 = var10;
      }

      if (var10000.getBlockPos().equals(var0)) {
         for (Entity var12 : var5.level.getEntities(var5.player, new AABB(var8, var9).inflate(1.0))) {
            Entity var13 = var12;
            if (!var4) {
               if (!var12.isPickable()) {
                  continue;
               }

               var13 = var12;
            }

            boolean var14 = var13.isSpectator();
            if (!var4) {
               if (var14) {
                  continue;
               }

               var14 = by.N(var8, var10.getLocation(), var12.getBoundingBox());
            }

            if (var14) {
               return null;
            }

            if (var4) {
               break;
            }
         }

         return var10;
      } else {
         return null;
      }
   }

   public static Optional<Vec3> I(Entity var0, double var1, Vec3 var3, Vec3 var4) {
      boolean var5 = qe.L;
      if (n()) {
         Entity var10000 = var0;
         if (!var5) {
            if (var0 == null) {
               return Optional.empty();
            }

            var10000 = var0;
         }

         if (!(f(var10000) > var1 + 1.0E-7)) {
            Vec3 var6 = Minecraft.getInstance().player.getEyePosition();
            List var7 = x(var0, var6);
            return mb.t(var0.getBoundingBox(), var6, var3, var4, var5x -> {
               boolean var10000x = qe.L;
               Optional var7x = by.e(var6, var5x.subtract(var6), var0.getBoundingBox(), var1);
               boolean var6x = var10000x;
               var10000x = var7x.isPresent();
               if (!var6x) {
                  if (!var10000x) {
                     return false;
                  }

                  var10000x = w(var0, var6, (Vec3)var7x.get(), var7);
               }

               return var6x ? var10000x : var10000x;
            });
         }
      }

      return Optional.empty();
   }

   public static int K(String var0) {
      boolean var1;
      int var10000;
      String var2 = var0;
      byte var3 = -1;
      var1 = qe.L;
      var10000 = var2.hashCode();
      label162:
      if (!var1) {
         switch (var10000) {
            case 2052483:
               var10000 = (var2.equals(a(-29194, 1638)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 1502855567:
               var10000 = (var2.equals(a(-29190, -28755)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 1324348007:
               var10000 = (var2.equals(a(-29188, 14143)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (!var1) {
                  break;
               }
            case 1501792439:
               var10000 = (var2.equals(a(-29209, -31576)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (!var1) {
                  break;
               }
            case -183215792:
               var10000 = (var2.equals(a(-29195, 15940)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (!var1) {
                  break;
               }
            case 319862741:
               var10000 = (var2.equals(a(-29201, -22268)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 5;
               if (!var1) {
                  break;
               }
            case -938012401:
               var10000 = (var2.equals(a(-29207, -30192)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 6;
               if (!var1) {
                  break;
               }
            case 1137311590:
               var10000 = (var2.equals(a(-29189, 14163)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 7;
               if (!var1) {
                  break;
               }
            case -832703466:
               var10000 = (var2.equals(a(-29213, -26984)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 8;
               if (!var1) {
                  break;
               }
            case 106371143:
               var10000 = (var2.equals(a(-29200, -22147)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 9;
               if (!var1) {
                  break;
               }
            case 1615525917:
               var10000 = (var2.equals(a(-29191, 14143)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 10;
               if (!var1) {
                  break;
               }
            case 462364730:
               var10000 = (var2.equals(a(-29212, -30341)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 11;
               if (!var1) {
                  break;
               }
            case 1511766859:
               var10000 = (var2.equals(a(-29205, -24433)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 12;
               if (!var1) {
                  break;
               }
            case 1756771882:
               var10000 = (var2.equals(a(-29187, 13180)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 13;
               if (!var1) {
                  break;
               }
            case 1349935098:
               var10000 = (var2.equals(a(-29211, -9266)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 14;
               if (!var1) {
                  break;
               }
            case -494721908:
               var10000 = (var2.equals(a(-29193, 32138)) ? 1 : 0);
               if (var1) {
                  break label162;
               }

               if (var10000 != 0) {
                  var3 = 15;
               }
         }

         var10000 = var3;
      }

      if (!var1) {
         switch (var10000) {
            case 0:
               var10000 = 4;
               break;
            case 1:
               var10000 = 5;
               break;
            case 2:
               var10000 = 6;
               break;
            case 3:
               var10000 = 7;
               break;
            case 4:
               var10000 = 8;
               break;
            case 5:
               var10000 = 8;
               break;
            case 6:
               var10000 = 2;
               break;
            case 7:
               var10000 = 1;
               break;
            case 8:
               var10000 = 1;
               break;
            case 9:
               var10000 = 1;
               break;
            case 10:
               var10000 = 1;
               break;
            case 11:
               var10000 = 1;
               break;
            case 12:
               var10000 = 1;
               break;
            case 13:
               var10000 = 1;
               break;
            case 14:
               var10000 = 1;
               break;
            case 15:
               var10000 = 0;
               break;
            default:
               var10000 = 5;
         }
      }

      return var10000;
   }

   private static Vec3 P(q7.c var0) {
      boolean var1 = qe.L;
      Object var10000 = var0;
      if (!var1) {
         if (var0.aim == null) {
            return Minecraft.getInstance().player.getLookAngle();
         }

         var10000 = var0.aim.get();
      }

      float[] var2 = (float[])var10000;
      return Vec3.directionFromRotation(var2[1], var2[0]);
   }

   public static void h() {
      boolean var10000 = qe.L;
      C();
      boolean var0 = var10000;
      var10000 = W();
      if (!var0) {
         if (!var10000) {
            return;
         }

         var10000 = K();
      }

      label22: {
         if (!var0) {
            if (!var10000) {
               break label22;
            }

            var10000 = rm.L$Z();
         }

         if (!var10000) {
            rm.w();
         }
      }

      rm.p();
   }

   private static boolean l(q7.c var0) {
      boolean var1;
      Object var3;
      label53: {
         label56: {
            q7.c var10000;
            var3 = null;
            var1 = qe.L;
            var10000 = var0;
            label51:
            if (!var1) {
               if (var0.source != null) {
                  var10000 = var0;
                  if (var1) {
                     break label51;
                  }

                  if (!var0.source.isRuntimeActive()) {
                     break label56;
                  }
               }

               var10000 = var0;
            }

            if (!var1) {
               if (!var10000.valid.getAsBoolean()) {
                  break label56;
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000.cooldown && !L()) {
                  var3 = a(-29202, 3390);
                  break label53;
               }

               var10000 = var0;
            }

            var3 = E(var10000.target, var0.range, P(var0));
            break label53;
         }

         var3 = a(-29206, 24169);
      }

      String var4 = (String)var3;
      if (!var1) {
         if (var3 != null) {
            var0.rejected.accept((String)var3);
         }

         var4 = (String)var3;
      }

      return var4 == null;
   }

   public static void k() {
      com.larpclient.q7.c var14 = null;
      com.larpclient.q7.c var16 = null;
      java.lang.String var19 = null;
      boolean var0 = qe.L;
      C();
      if (!var0) {
         label419:
         if (W()) {
            boolean var10000;
            var10000 = rm.L$Z();
            label425:
            if (!var0) {
               if (var10000) {
                  var10000 = w.stream().noneMatch(var0x -> N(var0x.source));
                  if (var0) {
                     break label425;
                  }

                  if (var10000) {
                     break label419;
                  }
               }

               var10000 = rm.L$Z();
            }

            if (!var0) {
               if (var10000) {
                  W.clear();
                  s = null;
                  w.removeIf(var0x -> {
                     boolean var1x = qe.L;
                     boolean var10000x = N(var0x.source);
                     if (!var1x) {
                        var10000x = !var10000x;
                     }

                     return var10000x;
                  });
                  rm.K();
               }

               var10000 = K();
            }

            if (!var10000) {
               W.clear();
               s = null;
               rm.y$V();
            }

            label464: {
               label408: {
                  Minecraft var1 = Minecraft.getInstance();
                  List var10 = W;
                  Comparator var10001 = Comparator.<q7.c>comparingInt(var0x -> K(var0x.source.getName())).reversed();
                  if (!var0) {
                     var10.sort(var10001);
                     if (s != null) {
                        label403: {
                           label437: {
                              var10000 = w.stream().anyMatch(var0x -> {
                                 boolean var1x = qe.L;
                                 q7.w var10000x = var0x;
                                 if (!var1x) {
                                    if (!var0x.source.isRuntimeActive()) {
                                       return false;
                                    }

                                    var10000x = var0x;
                                 }

                                 if (!var1x) {
                                    if (!var10000x.valid.getAsBoolean()) {
                                       return false;
                                    }

                                    var10000x = var0x;
                                 }

                                 int var2x = K(var10000x.source.getName());
                                 return (boolean)(var1x ? (var2x != 0) : var2x > K(O(s)));
                              });
                              if (!var0) {
                                 if ((var10000 ? 1 : 0) != 0) {
                                    break label437;
                                 }

                                 var10000 = l(s);
                              }

                              if (!var0) {
                                 if ((var10000 ? 1 : 0) == 0) {
                                    break label437;
                                 }

                                 var10000 = rm.a();
                              }

                              if (!var0) {
                                 if ((var10000 ? 1 : 0) == 0) {
                                    break label437;
                                 }

                                 var10000 = var1.player.tickCount;
                              }

                              label386:
                              if (!var0) {
                                 if ((var10000 ? 1 : 0) != e) {
                                    var10000 = var1.player.onGround();
                                    if (var0) {
                                       break label386;
                                    }

                                    if ((var10000 ? 1 : 0) != 0) {
                                       break label437;
                                    }
                                 }

                                 var10000 = W.stream().noneMatch(var0x -> {
                                    boolean var1x = qe.L;
                                    q7.c var10000x = var0x;
                                    if (!var1x) {
                                       if (!l(var0x)) {
                                          return false;
                                       }

                                       var10000x = var0x;
                                    }

                                    int var2x = K(O(var10000x));
                                    return (boolean)(var1x ? (var2x != 0) : var2x > K(O(s)));
                                 });
                              }

                              if (var0) {
                                 break label403;
                              }

                              if ((var10000 ? 1 : 0) != 0) {
                                 var10000 = (1 != 0);
                                 break label403;
                              }
                           }

                           var10000 = (0 != 0);
                        }

                        int var2 = (var10000 ? 1 : 0);
                        if (var0) {
                           break label408;
                        }

                        switch (d.K(var1.player.tickCount - e, (boolean)(var2 != 0), rm.s())) {
                           case X:
                              s.rejected.accept(a(-29192, -26234));
                              s = null;
                              if (!var0) {
                                 break;
                              }
                           case E:
                              Q(s);
                              s = null;
                              if (var0) {
                                 break label464;
                              }
                              break;
                           case P:
                              break label464;
                        }
                     }

                     var10 = w;
                     var10001 = Comparator.<q7.w>comparingInt(var0x -> K(var0x.source.getName())).reversed();
                  }

                  var10.sort(var10001);
               }

               Iterator var7 = List.copyOf(W).iterator();

               while (true) {
                  label358:
                  if (var7.hasNext()) {
                     q7.c var3 = (q7.c)var7.next();
                     var12 = w;
                     if (var0) {
                        break;
                     }

                     label439: {
                        label440: {
                           label353: {
                              label441: {
                                 boolean var13 = w.stream().anyMatch(var1x -> {
                                    boolean var2x = qe.L;
                                    q7.w var10000x = var1x;
                                    if (!var2x) {
                                       if (!var1x.source.isRuntimeActive()) {
                                          return false;
                                       }

                                       var10000x = var1x;
                                    }

                                    if (!var2x) {
                                       if (!var10000x.valid.getAsBoolean()) {
                                          return false;
                                       }

                                       var10000x = var1x;
                                    }

                                    int var3x = K(var10000x.source.getName());
                                    return (boolean)(var2x ? (var3x != 0) : var3x > K(O(var3)));
                                 });
                                 if (!var0) {
                                    if (var13) {
                                       var3.rejected.accept(a(-29208, -12155));
                                       if (!var0) {
                                          continue;
                                       }
                                    }

                                    var14 = var3;
                                    if (var0) {
                                       break label441;
                                    }

                                    var13 = y(O(var3), var3.target);
                                 }

                                 if (var13) {
                                    var10000 = T.size();
                                    if (var0) {
                                       break label440;
                                    }

                                    if ((var10000 ? 1 : 0) < var3.limit) {
                                       break label353;
                                    }
                                 }

                                 var14 = var3;
                              }

                              var14.rejected.accept(a(-29208, -12155));
                              if (!var0) {
                                 continue;
                              }
                           }

                           var16 = var3;
                           if (var0) {
                              break label439;
                           }

                           var10000 = l(var3);
                        }

                        if ((var10000 ? 1 : 0) == 0) {
                           continue;
                        }

                        var16 = var3;
                     }

                     if (!var0) {
                        if (O$Z(var16)) {
                           break label358;
                        }

                        var16 = var3;
                     }

                     Q(var16);
                     if (!var0) {
                        continue;
                     }
                  }

                  var12 = W;
                  break;
               }

               if (!var0) {
                  var12.clear();
                  label288:
                  if (s == null && !X) {
                     var7 = List.copyOf(w).iterator();

                     q7.w var9;
                     label317:
                     while (true) {
                        boolean var17 = var7.hasNext();

                        do {
                           if (!var17) {
                              break label288;
                           }

                           var9 = (q7.w)var7.next();
                           if (var0) {
                              return;
                           }

                           q7.w var18 = var9;
                           if (!var0) {
                              if (!z(var9.source)) {
                                 continue label317;
                              }

                              var18 = var9;
                           }

                           if (!var0) {
                              if (!var18.source.isRuntimeActive()) {
                                 continue label317;
                              }

                              var18 = var9;
                           }

                           var17 = var18.valid.getAsBoolean();
                        } while (var0);

                        if (var17) {
                           var19 = k;
                           if (var0) {
                              break;
                           }

                           if (k != null) {
                              var19 = k;
                              if (var0) {
                                 break;
                              }

                              if (!k.equals(var9.source.getName())) {
                                 continue;
                              }
                           }

                           var19 = var9.source.getName();
                           break;
                        }
                     }

                     k = var19;
                     X = true;
                     c = true;

                     try {
                        var9.action.run();
                     } finally {
                        c = false;
                     }
                  }

                  var12 = w;
               }

               var12.clear();
               return;
            }

            W.clear();
            w.clear();
            return;
         }

         V$V();
      }
   }

   private static String O(q7.c var0) {
      boolean var1 = qe.L;
      q7.c var10000 = var0;
      if (!var1) {
         if (var0.source == null) {
            return a(-29196, 5216);
         }

         var10000 = var0;
      }

      return var10000.source.getName();
   }

   private static boolean O$Z(q7.c var0) {
      boolean var1 = qe.L;
      boolean var10000 = var0.target instanceof LivingEntity;
      if (!var1) {
         label20:
         if (var10000) {
            var10000 = rm.q();
            if (!var1) {
               if (!var10000) {
                  break label20;
               }

               var0.rejected.accept(a(-29199, -5845));
               s = var0;
               e = Minecraft.getInstance().player.tickCount;
               var10000 = true;
            }

            return var10000;
         }

         var10000 = false;
      }

      return var10000;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void Q(q7.c var0) {
      boolean var1 = qe.L;
      int var10000 = (l(var0) ? 1 : 0);
      if (!var1) {
         if (var10000 == 0) {
            return;
         }

         var10000 = T.size();
      }

      if (!var1) {
         if (var10000 >= var0.limit) {
            return;
         }

         var10000 = (P(O(var0), var0.target) ? 1 : 0);
      }

      if (var10000 != 0) {
         Minecraft var2 = Minecraft.getInstance();
         boolean var3 = var0.aim != null;
         if (!var1) {
            K = true;
            boolean var7 = false /* VF: Semaphore variable */;

            try {
               var7 = true;
               if (var3) {
                  float[] var4 = var0.aim.get();
                  var2.player.connection.send(new Rot(var4[0], var4[1], var2.player.onGround(), var2.player.horizontalCollision));
               }

               var2.gameMode.attack(var2.player, var0.target);
               ek.T(var2.player, InteractionHand.MAIN_HAND);
               var0.completed.run();
               if (var1) {
                  var7 = false;
                  return;
               }

               var7 = false;
            } finally {
               if (var7) {
                  K = false;
                  if (var3) {
                     var2.player
                        .connection
                        .send(new Rot(var2.player.getYRot(), var2.player.getXRot(), var2.player.onGround(), var2.player.horizontalCollision));
                  }
               }
            }

            K = false;
         }

         if (var3) {
            var2.player.connection.send(new Rot(var2.player.getYRot(), var2.player.getXRot(), var2.player.onGround(), var2.player.horizontalCollision));
         }
      }
   }

   private static boolean y(String var0, Entity var1) {
      boolean var2;
      label35: {
         var2 = qe.L;
         String var10000 = k;
         if (!var2) {
            if (k == null) {
               break label35;
            }

            var10000 = k;
         }

         boolean var3 = var10000.equals(var0);
         if (var2) {
            return var2 ? var3 : !var3;
         }

         if (!var3) {
            return false;
         }
      }

      boolean var4 = T.contains(var1.getId());
      return var2 ? var4 : !var4;
   }

   private static boolean P(String var0, Entity var1) {
      boolean var2 = qe.L;
      String var10000 = var0;
      if (!var2) {
         if (!y(var0, var1)) {
            return false;
         }

         var10000 = var0;
      }

      k = var10000;
      T.add(var1.getId());
      return true;
   }

   public static boolean m(Entity var0) {
      boolean var1 = qe.L;
      boolean var10000 = K;
      if (!var1) {
         if (!K) {
            rm.J();
         }

         var10000 = K;
      }

      if (!var1) {
         if (var10000) {
            return true;
         }

         var10000 = V(var0, Double.MAX_VALUE);
      }

      if (!var1) {
         if (var10000) {
            C();
            if (s != null) {
               return false;
            }

            Minecraft var2 = Minecraft.getInstance();
            q7.c var3 = new q7.c(null, var0, var2.player.entityInteractionRange(), true, () -> {
               boolean var2x = qe.L;
               Minecraft var10000x = var2;
               if (!var2x) {
                  if (!var2.options.keyAttack.isDown()) {
                     return false;
                  }

                  var10000x = var2;
               }

               HitResult var4x = var10000x.hitResult;
               HitResult var5x = var4x;
               if (!var2x) {
                  if (!(var4x instanceof EntityHitResult)) {
                     return false;
                  }

                  var5x = var4x;
               }

               EntityHitResult var3x = (EntityHitResult)var5x;
               return var3x.getEntity() == var0;
            }, 1);
            var10000 = y(a(-29197, -2702), var0);
            if (!var1) {
               label41:
               if (var10000) {
                  var10000 = O$Z(var3);
                  if (!var1) {
                     if (var10000) {
                        break label41;
                     }

                     var10000 = P(a(-29197, -2702), var0);
                  }

                  return var10000;
               }

               var10000 = false;
            }

            return var10000;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean G() {
      return s != null;
   }

   public static boolean b() {
      return K;
   }

   private q7() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record c(
      Module source,
      Entity target,
      double range,
      boolean cooldown,
      BooleanSupplier valid,
      int limit,
      Supplier<float[]> aim,
      Runnable completed,
      Consumer<String> rejected
   ) {
      c(Module var1, Entity var2, double var3, boolean var5, BooleanSupplier var6, int var7) {
         this(var1, var2, var3, var5, var6, var7, null, () -> {}, var0 -> {});
      }
   }

   private record w(Module source, Runnable action, BooleanSupplier valid) {
   }
}
