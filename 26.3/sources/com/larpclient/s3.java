package com.larpclient;

import com.larpclient.loader.u1;
import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class s3 extends sy {
   private static s3 v;
   private final com.larpclient.module.q o = this.K(c(-18164, 11474), c(-18167, 18848), false);
   private final com.larpclient.module.i k = this.addSetting(
      new com.larpclient.module.i(c(-18140, 10801), c(-18141, 19302), c(-18121, 7845), c(-18132, -32020), c(-18159, 6883), c(-18143, 21451))
   );
   private final com.larpclient.module.z b = this.L(c(-18139, -14040), c(-18113, -7657), 4.0, 2.0, 6.0, 1.0);
   private final com.larpclient.module.q N = this.K(c(-18149, 28277), c(-18172, 26561), false);
   private final com.larpclient.module.z G = this.L(c(-18118, 2701), c(-18153, -29577), 6.0, 3.0, 12.0, 1.0);
   private final com.larpclient.module.q s = this.K(c(-18120, -7400), c(-18163, -16323), true);
   private final com.larpclient.module.q Q = this.K(c(-18171, -30679), c(-18116, -6444), true);
   private final com.larpclient.module.q V = this.K(c(-18117, 25396), c(-18160, 32337), true);
   private final com.larpclient.module.q E = this.K(c(-18157, 18270), c(-18114, 26237), false);
   private final com.larpclient.module.z J = this.L(c(-18146, -6713), c(-18138, 20998), 4.0, 2.0, 12.0, 1.0);
   private final com.larpclient.module.q L;
   private final com.larpclient.module.q M;
   private final com.larpclient.module.q u;
   private final com.larpclient.module.q P;
   private final com.larpclient.module.q B;
   private final com.larpclient.module.q n;
   private final com.larpclient.module.z a;
   private final com.larpclient.module.q I;
   private final com.larpclient.module.z D;
   private final com.larpclient.module.i t;
   private final com.larpclient.module.q C;
   private final com.larpclient.module.z c;
   private final com.larpclient.module.z F;
   private final u1.h X;
   private static  boolean w;
   private static Supplier<u1> g;
   private static Supplier<u1> U;
   private u1 y;
   private u1 z;
   private static  String[] d;
   private static  String[] e;

   private com.larpclient.module.q O(final String var1, String var2, boolean var3) {
      return this.addSetting(new com.larpclient.module.q("Storage " + var1, var2, var3) {
         @Override
         public String getDisplayName() {
            return "Storage: " + var1;
         }
      });
   }

   public s3() {
      super(c(-18148, 31466), c(-18131, 10834));
      boolean var10000 = sy.p;
      this.L = this.O(c(-18155, 7479), c(-18123, -8489), true);
      this.M = this.O(c(-18162, 11052), c(-18119, 30216), true);
      this.u = this.O(c(-18129, -25007), c(-18115, 31303), true);
      this.P = this.O(c(-18165, 23386), c(-18130, -29973), true);
      this.B = this.O(c(-18151, -24146), c(-18170, -23300), true);
      this.n = this.O(c(-18135, -25658), c(-18158, 16696), true);
      this.a = this.L(c(-18125, -16288), c(-18174, -29782), 5.0, 1.0, 64.0, 1.0);
      this.I = this.K(c(-18127, -15621), c(-18137, 18938), true);
      boolean var1 = var10000;
      this.D = this.L(c(-18128, -31152), c(-18136, 31173), 48.0, 0.0, 256.0, 8.0);
      this.t = this.addSetting(new com.larpclient.module.i(c(-18168, 27337), c(-18126, -32114), c(-18161, -4947), c(-18166, 29224), c(-18144, -29093)) {
         private static  String[] c;
         private static  String[] d;

         @Override
         public String getModeLabel(String var1) {
            boolean var2 = sy.p;
            String var10000x = var1;
            if (!var2) {
               var10000x = var1.equals("Notify and stop") ? "Notify & stop" : var1;
            }

            return var10000x;
         }

         @Override
         public String getValueAsString() {
            return this.getModeLabel(this.getValue());
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String a(int var0, int var1x) { return ""; }
      });
      this.C = this.K(c(-18134, -28645), c(-18169, 6847), true);
      this.c = this.L(c(-18122, 24577), c(-18145, -16197), 30.0, 0.0, 200.0, 5.0);
      this.F = this.L(c(-18147, 1063), c(-18152, -3338), 8.0, 0.0, 20.0, 1.0);
      v = this;
      Iterator var2 = List.of(this.G, this.J, this.L, this.M, this.u, this.P, this.B, this.n, this.a, this.D, this.t, this.C).iterator();

      while (true) {
         if (var2.hasNext()) {
            com.larpclient.module.p var6 = (com.larpclient.module.p)var2.next();
            if (var1) {
               break;
            }

            com.larpclient.module.p var3 = var6;
            var3.N(this.N::getValue);
            if (!var1) {
               continue;
            }

            Module.Z = !Module.Z;
         }

         this.I.N(() -> {
            boolean var1x = sy.p;
            Object var10000x = this;
            if (!var1x) {
               if (!this.N.getValue()) {
                  return false;
               }

               var10000x = this.B.getValue();
            }

            boolean var2x = (Boolean)var10000x;
            return var1x ? var2x : var2x;
         });
         this.N.h(var1x -> this.v());
         this.k.h(var1x -> this.v());
         break;
      }

      var2 = List.of(this.L, this.M, this.u, this.P, this.B, this.n, this.I).iterator();

      while (true) {
         if (var2.hasNext()) {
            com.larpclient.module.q var5 = (com.larpclient.module.q)var2.next();
            var5.h(var1x -> {
               boolean var10000x = sy.p;
               u1 var3x = this.G();
               boolean var2x = var10000x;
               u1 var4x = var3x;
               if (!var2x) {
                  if (var3x == null) {
                     return;
                  }

                  var4x = var3x;
               }

               var4x.storageChanged();
            });
            if (var1) {
               break;
            }

            if (!var1) {
               continue;
            }
         }

         this.X = new u1.h(
            this.o,
            this.k,
            this.b,
            this.N,
            this.G,
            this.s,
            this.Q,
            this.V,
            this.E,
            this.J,
            this.L,
            this.M,
            this.u,
            this.P,
            this.B,
            this.n,
            this.a,
            this.I,
            this.D,
            this.t,
            this.C,
            this.c,
            this.F
         );
         break;
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.v();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.v();
   }

   @Override
   public boolean allowsScreenInteractions() {
      return true;
   }

   public static boolean c() {
      s3 var1 = v;
      boolean var0 = sy.p;
      Minecraft var2 = Minecraft.getInstance();
      s3 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.isRuntimeActive()) {
            return false;
         }

         var10000 = var1;
      }

      if (q7.z(var10000)) {
         Minecraft var3 = var2;
         if (!var0) {
            if (var2.gui.overlay() != null) {
               return false;
            }

            var3 = var2;
         }

         boolean var4 = var3.player.connection.hasClientLoaded();
         if (var0) {
            return var4;
         }

         if (var4) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected void aimAt(Vec3 var1, float var2) {
      boolean var10000 = sy.p;
      u1 var4 = this.G();
      boolean var3 = var10000;
      u1 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.aimAt(var1, var2);
   }

   private void v() {
      boolean var1 = sy.p;
      u1 var2 = this.G();
      if (!var1) {
         if (var2 != null) {
            var2.reset();
            return;
         }

         q7.y(this);
         qt.P(this);
      }
   }

   @Override
   public void onTick() {
      boolean var1 = sy.p;
      u1 var2 = this.w();
      if (!var1) {
         if (var2 == null) {
            qt.P(this);
            this.o(c(-18142, 29459));
            return;
         }

         var2.tick();
      }
   }

   private u1 w() {
      boolean var1;
      u1 var2;
      label52: {
         var1 = sy.p;
         if (w) {
            u1 var3;
            label46: {
               var3 = g;
               if (!var1) {
                  if (g == null) {
                     var3 = null;
                     break label46;
                  }

                  var3 = g.get();
               }

               var3 = var3;
            }

            var2 = var3;
            if (!var1) {
               break label52;
            }
         }

         s3 var4 = this;
         if (!var1) {
            if (this.y == null) {
               this.y = new com.larpclient.loader.features.q0.o();
            }

            var4 = this;
         }

         var2 = var4.y;
      }

      u1 var5 = var2;
      if (!var1) {
         if (var2 != null) {
            if (var1) {
               return var2;
            }

            if (var2 != this.z) {
               this.z = var2;
               if (var1) {
                  return var2;
               }

               var2.attach(this, this.X);
               if (w) {
                  gw.C(this.getName(), c(-18124, -17020));
               }
            }
         }

         var5 = var2;
      }

      return var5;
   }

   private u1 G() {
      boolean var1;
      u1 var3;
      var1 = sy.p;
      label36:
      if (w) {
         var3 = U;
         if (!var1) {
            if (U == null) {
               var3 = null;
               break label36;
            }

            var3 = U.get();
         }

         var3 = var3;
      } else {
         var3 = this.y;
      }

      u1 var2 = var3;
      var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      if (var1) {
         return var3;
      } else {
         return var3 == this.z ? var2 : null;
      }
   }

   public static void t(Supplier<u1> var0, Supplier<u1> var1) {
      if (!w) {
         throw new IllegalStateException(c(-18154, -10609));
      }

      g = Objects.requireNonNull(var0);
      U = Objects.requireNonNull(var1);
   }

   public static BlockPos T(BlockPos var0, Vec3 var1, Direction var2, boolean var3) {
      boolean var4 = sy.p;
      byte var10000 = (byte)(var3 ? 1 : 0);
      if (!var4) {
         if (var3 == false) {
            return var0;
         }

         double var6;
         var10000 = (byte)((var6 = h6.v(var1, Vec3.atBottomCenterOf(var0), var2) - 0.12) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1));
      }

      return var10000 < 0 ? var0.relative(var2) : var0;
   }

   public static int S(String var0) {
      boolean var1;
      int var10000;
      String var2 = var0;
      byte var3 = -1;
      var1 = sy.p;
      var10000 = var2.hashCode();
      label36:
      if (!var1) {
         switch (var10000) {
            case 50858:
               var10000 = (var2.equals(c(-18133, 23997)) ? 1 : 0);
               if (var1) {
                  break label36;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case 52782:
               var10000 = (var2.equals(c(-18143, 21451)) ? 1 : 0);
               if (var1) {
                  break label36;
               }

               if (var10000 != 0) {
                  var3 = 1;
               }
         }

         var10000 = var3;
      }

      if (!var1) {
         switch (var10000) {
            case 0:
               var10000 = 1;
               break;
            case 1:
               var10000 = 3;
               break;
            default:
               var10000 = 2;
         }
      }

      return var10000;
   }

   public static List<BlockPos> L(BlockPos var0, Direction var1, String var2) {
      ArrayList var8 = null;
      boolean var10000 = sy.p;
      boolean var4 = var2.equals(c(-18150, -21687));
      int var5 = S(var2);
      boolean var3 = var10000;
      ArrayList var6 = new ArrayList(var4 ? 9 : var5);
      int var7 = 0;

      while (true) {
         if (var7 < var5) {
            var8 = var6;
            if (var3) {
               break;
            }

            var6.add(var0.above(var7));
            if (!var3) {
               if (var4) {
                  var6.add(var0.relative(var1.getClockWise()).above(var7));
                  var6.add(var0.relative(var1.getCounterClockWise()).above(var7));
               }

               var7++;
            }

            if (!var3) {
               continue;
            }
         }

         var8 = var6;
         break;
      }

      return var8;
   }

   public static Input F() {
      s3 var1 = v;
      boolean var0 = sy.p;
      s3 var10000 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      if (!var0) {
         if (!var10000.h()) {
            return null;
         }

         var10000 = var1;
      }

      u1 var2 = var10000.w();
      u1 var3 = var2;
      if (!var0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.steeringKeys();
   }

   public static Vec2 E() {
      boolean var10000 = sy.p;
      Input var1 = F();
      boolean var0 = var10000;
      Input var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return null;
         }

         var2 = var1;
      }

      return h6.S(var2);
   }

   public static boolean K(boolean var0, boolean var1) {
      boolean var2 = sy.p;
      boolean var10000 = var0;
      if (!var2) {
         if (!var0) {
            return false;
         }

         var10000 = var1;
      }

      return var2 ? var10000 : var10000;
   }

   public static boolean T(BlockPos var0, BlockPos var1) {
      boolean var2 = sy.p;
      int var10000 = var1.getX();
      if (!var2) {
         if (Math.abs((long)var10000 - var0.getX()) > 12L) {
            return false;
         }

         long var3 = Math.abs((long)var1.getY() - var0.getY());
         if (var2) {
            return var3 <= 12L;
         }

         long var5;
         var10000 = (var5 = var3 - 12L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      }

      if (var10000 > 0) {
         return false;
      }

      var10000 = var1.getZ();
      return (boolean)(var2 ? (var10000 != 0) : Math.abs((long)var10000 - var0.getZ()) <= 12L);
   }

   public static Vec2 l(float var0, Direction var1) {
      double var2 = Math.toRadians(var0 - var1.toYRot());
      return new Vec2((float)Math.sin(var2), (float)Math.cos(var2));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String c(int var0, int var1) { return ""; }
}
