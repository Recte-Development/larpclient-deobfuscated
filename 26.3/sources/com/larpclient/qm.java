package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.d7;
import com.larpclient.module.du;
import com.larpclient.module.dy;
import com.larpclient.module.vl;
import com.larpclient.module.w1;
import com.larpclient.module.wd;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

public final class qm {
   private static  String a;

   private qm() {
   }

   public static boolean t(String var0) {
      boolean var1 = qe.L;
      boolean var10000 = wd.W(var0);
      if (!var1) {
         if (!var10000) {
            var10000 = w1.f(var0);
            if (var1) {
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

   public static boolean p(Module var0) {
      return var0 instanceof d7;
   }

   public static boolean Y() {
      return s3.E() != null;
   }

   public static boolean C() {
      return dy.g();
   }

   public static hy x(Module var0, Consumer<com.larpclient.module.p<?>> var1, double var2, double var4) {
      return new bd(var0, var1, var2, var4);
   }

   public static hy j(Module var0, Consumer<com.larpclient.module.p<?>> var1, double var2, double var4) {
      return bd.m(var0, var1, var2, var4);
   }

   public static hy D(Module var0, Consumer<com.larpclient.module.p<?>> var1, double var2, double var4, boolean var6) {
      return new bd(var0, var1, var2, var4, var6);
   }

   public static void C(LivingEntity var0) {
      r2.k(var0);
   }

   public static boolean e() {
      boolean var0 = qe.L;
      boolean var10000 = r2.B();
      if (!var0) {
         if (!var10000) {
            return false;
         }

         var10000 = r2.k(a);
      }

      return var0 ? var10000 : var10000;
   }

   public static AABB H(vl var0, Entity var1) {
      return com.larpclient.module.w.C(var0).o(var1);
   }

   public static void r(vl var0, AABB var1) {
      com.larpclient.module.w.C(var0).k(var1);
   }

   public static void f(vl var0) {
      com.larpclient.module.w.C(var0).clear();
   }

   public static void j(String var0, String var1) {
      t.i().i(var0, var1, t.c.L);
   }

   public static void t(String var0, String var1) {
      t.i().i(var0, var1, t.c.m);
   }

   public static boolean W(Player var0, int var1) {
      int var10000 = (qe.L ? 1 : 0);
      Level var3 = var0.level();
      boolean var2 = (boolean)(var10000 != 0);
      AABB var4 = var0.getBoundingBox().deflate(0.02, 0.0, 0.02);
      int var5 = Mth.floor(var0.getY() + 0.6);
      int var6 = Mth.floor(var4.minX);

      while (true) {
         if (var6 <= Mth.floor(var4.maxX)) {
            var10000 = Mth.floor(var4.minZ);
            if (var2) {
               break;
            }

            int var7 = var10000;

            label50: {
               while (var7 <= Mth.floor(var4.maxZ)) {
                  if (var2) {
                     break label50;
                  }

                  int var8 = var5;

                  while (true) {
                     if (var8 <= var5 + var1) {
                        BlockPos var9 = new BlockPos(var6, var8, var7);
                        if (var2) {
                           break;
                        }

                        if (!var2) {
                           if (!var3.getBlockState(var9).getCollisionShape(var3, var9).isEmpty()) {
                              return false;
                           }

                           var8++;
                        }

                        if (!var2) {
                           continue;
                        }
                     }

                     var7++;
                     break;
                  }

                  if (var2) {
                     break;
                  }
               }

               var6++;
            }

            if (!var2) {
               continue;
            }
         }

         var10000 = 1;
         break;
      }

      return (boolean)(var10000 != 0);
   }

   public static boolean T(Packet<?> var0) {
      return du.d(var0);
   }

   public static List<Module> m() {
      boolean var10000 = qe.L;
      com.larpclient.loader.pv var1 = com.larpclient.loader.pv.Z();
      boolean var0 = var10000;
      com.larpclient.loader.pv var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return List.of();
         }

         var2 = var1;
      }

      return var2.E();
   }

   public static boolean r() {
      return pq.E();
   }

   public static boolean H(Slot var0) {
      return pq.x(var0);
   }

   public static boolean I(Slot var0) {
      return pq.H(var0);
   }

   public static Slot c(AbstractContainerMenu var0, Slot var1) {
      return pq.s(var0, var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }
}
