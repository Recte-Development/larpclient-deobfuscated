package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.hh;
import java.util.function.Function;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class a {
   private static final long S = 30000000000L;
   private static final long O = 1200000000L;
   private static final long L = 1500000000L;
   private static final int h = -13180806;
   private static final int V = -2074034;
   private static a.s W;
   private static long B;
   private static long q;
   private static BlockPos I;
   private static long F;
   private static AbstractContainerMenu v;
   private static int w;
   private static long Y;
   private static boolean Q;
   private static  String[] a;
   private static  String[] b;

   private a() {
   }

   public static void Q(String var0, Predicate<BlockState> var1, String var2, Function<BlockPos, String> var3) {
      boolean var4 = vd.P;
      Minecraft var5 = Minecraft.getInstance();
      if (!var4) {
         label20:
         if (var5.player != null) {
            Minecraft var10000 = var5;
            if (!var4) {
               if (var5.level == null) {
                  break label20;
               }

               h();
               W = new a.x(var0, var1, var2, var3);
               Z(var5);
               var10000 = var5;
            }

            var10000.gui.setScreen(null);
            return;
         }

         gw.C(a(-3840, -2319), a(-3837, 15865), var0);
      }
   }

   public static void O(String var0, Predicate<ItemStack> var1, String var2, Function<ItemStack, String> var3) {
      boolean var4 = vd.P;
      Minecraft var5 = Minecraft.getInstance();
      if (!var4) {
         label20:
         if (var5.player != null) {
            Minecraft var10000 = var5;
            if (!var4) {
               if (var5.level == null) {
                  break label20;
               }

               h();
               W = new a.j(var0, var1, var2, var3);
               Z(var5);
               var10000 = var5;
            }

            var10000.gui.setScreen(new InventoryScreen(var5.player));
            return;
         }

         gw.C(a(-3836, 25097), a(-3825, -5129), var0);
      }
   }

   public static boolean e() {
      return W != null;
   }

   private static void Z(Minecraft var0) {
      long var1 = System.nanoTime();
      B = var1 + 30000000000L;
      q = var1;
      v(var0, W.prompt());
      gw.C(a(-3840, -2319), a(-3834, -9120), W.prompt());
   }

   public static void o(String var0) {
      if (W != null) {
         W = null;
         v(Minecraft.getInstance(), "Selection " + var0);
         gw.C(a(-3840, -2319), a(-3835, 11828), var0);
      }
   }

   private static void v(Minecraft var0, String var1) {
      boolean var2 = vd.P;
      Minecraft var10000 = var0;
      if (!var2) {
         if (var0.player == null) {
            return;
         }

         var10000 = var0;
      }

      var10000.player.sendOverlayMessage(Component.literal(var1));
   }

   private static void h() {
      boolean var0 = vd.P;
      boolean var10000 = Q;
      if (!var0) {
         if (Q) {
            return;
         }

         var10000 = true;
      }

      Q = var10000;
      ClientTickEvents.END_CLIENT_TICK.register(a::Y);
      LevelRenderEvents.BEFORE_GIZMOS.register((BeforeGizmos)var0x -> g());
   }

   private static void Y(Minecraft var0) {
      com.larpclient.module.a.s var5 = null;
      int var6 = 0;
      long var7 = 0;
      boolean var1 = vd.P;
      if (W != null) {
         label73: {
            Minecraft var10000 = var0;
            if (!var1) {
               if (var0.player == null) {
                  break label73;
               }

               var10000 = var0;
            }

            if (var10000.level != null) {
               long var2;
               label78: {
                  var2 = System.nanoTime();
                  long var8;
                  int var4 = (var8 = var2 - B) == 0L ? 0 : (var8 < 0L ? -1 : 1);
                  if (!var1) {
                     if (var4 > 0) {
                        o(a(-3827, -15103));
                        return;
                     }

                     var5 = W;
                     if (var1) {
                        break label78;
                     }

                     var4 = (W instanceof a.x ? 1 : 0);
                  }

                  if (var4 != 0 && var0.gui.screen() != null) {
                     o(a(-3833, -6857));
                     return;
                  }

                  var5 = W;
               }

               label59: {
                  if (!var1) {
                     if (var5 instanceof a.j) {
                        var6 = (var0.gui.screen() instanceof AbstractContainerScreen ? 1 : 0);
                        if (var1) {
                           break label59;
                        }

                        if (var6 == 0) {
                           o(a(-3828, -25094));
                           return;
                        }
                     }

                     var5 = W;
                  }

                  var6 = (var5 instanceof a.x ? 1 : 0);
               }

               label80: {
                  if (!var1) {
                     if (var6 == 0) {
                        return;
                     }

                     var7 = var2;
                     if (var1) {
                        break label80;
                     }

                     long var9;
                     var6 = (byte)((var9 = var2 - q - 1500000000L) == 0L ? 0 : (var9 < 0L ? -1 : 1));
                  }

                  if (var6 <= 0) {
                     return;
                  }

                  var7 = var2;
               }

               q = var7;
               v(var0, W.prompt());
               return;
            }
         }

         W = null;
      }
   }

   private static AABB c(BlockPos var0) {
      return new AABB(var0.getX() - 0.002, var0.getY() - 0.002, var0.getZ() - 0.002, var0.getX() + 1.002, var0.getY() + 1.002, var0.getZ() + 1.002);
   }

   private static void g() {
      boolean var10000 = vd.P;
      Minecraft var1 = Minecraft.getInstance();
      boolean var0 = var10000;
      if (var1.level != null) {
         label54: {
            a.s var4 = W;
            a.s var9 = var4;
            if (!var0) {
               if (!(var4 instanceof a.x)) {
                  break label54;
               }

               var9 = var4;
            }

            a.x var2 = (a.x)var9;
            HitResult var6 = var1.hitResult;
            HitResult var10 = var6;
            if (!var0) {
               if (!(var6 instanceof BlockHitResult)) {
                  break label54;
               }

               var10 = var6;
            }

            BlockHitResult var3 = (BlockHitResult)var10;
            if (var3.getType() == Type.BLOCK) {
               byte var7 = (byte)(var2.valid().test(var1.level.getBlockState(var3.getBlockPos())) ? 1 : 0);
               AABB var11 = c(var3.getBlockPos());
               byte var10001 = var7;
               if (!var0) {
                  var10001 = (byte)(var7 != 0 ? -13180806 : -2074034);
               }

               Gizmos.cuboid(var11, GizmoStyle.stroke(var10001, 2.5F)).setAlwaysOnTop();
            }
         }

         long var5 = System.nanoTime();
         label38:
         if (I != null) {
            long var12 = var5;
            long var13 = F;
            if (!var0) {
               if (var5 >= F) {
                  break label38;
               }

               var12 = 110L;
               var13 = F - var5;
            }

            int var8 = (int)(var12 * var13 / 1.2E9);
            Gizmos.cuboid(c(I), GizmoStyle.strokeAndFill(-13180806, 2.5F, var8 << 24 | 3596410)).setAlwaysOnTop();
            if (!var0) {
               return;
            }
         }

         I = null;
      }
   }

   public static boolean u(Minecraft var0) {
      a.s var3 = W;
      boolean var1 = vd.P;
      boolean var10000 = var3 instanceof a.x;
      if (!var1) {
         label49:
         if (var10000) {
            a.x var2 = (a.x)var3;
            Minecraft var8 = var0;
            if (!var1) {
               if (var0.level == null) {
                  break label49;
               }

               var8 = var0;
            }

            HitResult var4 = var8.hitResult;
            if (!var1) {
               label36:
               if (var4 instanceof BlockHitResult var6) {
                  BlockHitResult var9 = var6;
                  if (!var1) {
                     if (var6.getType() != Type.BLOCK) {
                        break label36;
                     }

                     var9 = var6;
                  }

                  BlockPos var7 = var9.getBlockPos().immutable();
                  Object var10 = var2;
                  if (!var1) {
                     if (!var2.valid().test(var0.level.getBlockState(var7))) {
                        v(var0, var2.invalid());
                        return true;
                     }

                     W = null;
                     var10 = var2.apply().apply(var7);
                  }

                  String var5 = (String)var10;
                  I = var7;
                  F = System.nanoTime() + 1200000000L;
                  v(var0, var5);
                  hh.Q(a(-3839, -23358), var5);
                  return true;
               }

               v(var0, var2.prompt());
            }

            return true;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static boolean X(Slot var0, AbstractContainerMenu var1) {
      a.s var4 = W;
      boolean var2 = vd.P;
      boolean var10000 = var4 instanceof a.j;
      if (!var2) {
         if (var10000) {
            a.j var3 = (a.j)var4;
            if (var0 != null) {
               Minecraft var7 = Minecraft.getInstance();
               ItemStack var5 = var0.getItem();
               if (!var2) {
                  label26:
                  if (!var5.isEmpty()) {
                     Object var8 = var3;
                     if (!var2) {
                        if (!var3.valid().test(var5)) {
                           break label26;
                        }

                        W = null;
                        var8 = var3.apply().apply(var5.copy());
                     }

                     String var6 = (String)var8;
                     v = var1;
                     w = var0.index;
                     Y = System.nanoTime() + 1200000000L;
                     v(var7, var6);
                     hh.Q(a(-3838, -21240), var6);
                     return true;
                  }

                  v(var7, var3.invalid());
               }

               return true;
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   public static int p(Slot var0, boolean var1, AbstractContainerMenu var2) {
      boolean var3;
      long var4;
      int var10;
      int var10000 = (vd.P ? 1 : 0);
      var4 = System.nanoTime();
      var3 = (boolean)(var10000 != 0);
      var10 = w;
      label77:
      if (!var3) {
         if (w >= 0) {
            long var16;
            var10 = (var16 = var4 - Y) == 0L ? 0 : (var16 < 0L ? -1 : 1);
            if (var3) {
               break label77;
            }

            if (var10 >= 0) {
               w = -1;
               v = null;
            }
         }

         var10 = w;
      }

      label87: {
         if (var10 >= 0 && var2 == v) {
            var10000 = var0.index;
            if (var3) {
               break label87;
            }

            if (var0.index == w) {
               var10000 = (int)(150L * (Y - var4) / 1.2E9);
               break label87;
            }
         }

         a.s var7 = W;
         byte var12 = (byte)(var7 instanceof a.j ? 1 : 0);
         if (!var3) {
            label58:
            if (var12 != 0) {
               a.j var6 = (a.j)var7;
               var12 = (byte)(var0.getItem().isEmpty() ? 1 : 0);
               if (!var3) {
                  if (var12 != 0) {
                     break label58;
                  }

                  var12 = (byte)(var6.valid().test(var0.getItem()) ? 1 : 0);
               }

               byte var9 = var12;
               var12 = (byte)(var1 ? 1 : 0);
               if (!var3) {
                  if ((var1 ? 1 : 0) != 0) {
                     var12 = var9;
                     if (!var3) {
                        var12 = (byte)(var9 != 0 ? -2143887238 : -2132780466);
                     }

                     return var12;
                  }

                  var12 = var9;
               }

               if (!var3) {
                  var12 = (byte)(var12 != 0 ? 808902778 : 0);
               }

               return var12;
            }

            var12 = 0;
         }

         return var12;
      }

      int var8 = var10000;
      return var8 << 24 | 3596410;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record j(String prompt, Predicate<ItemStack> valid, String invalid, Function<ItemStack, String> apply) implements a.s {
   }

   private sealed interface s permits a.x, a.j {
      String prompt();
   }

   private record x(String prompt, Predicate<BlockState> valid, String invalid, Function<BlockPos, String> apply) implements a.s {
   }
}
