package com.larpclient;

import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.minecraft.core.BlockPos;

public final class pr {
   public static final int Q = 4;
   public static final double E = 0.06;
   public static final double S = 0.06;
   public static final double K = 0.18;
   public static final double r = 0.15;
   private final int o;
   private final List<pr.g> O;
   private double j = Double.NaN;
   public static int v;

   public pr() {
      this(4);
   }

   public pr(int var1) {
      this.o = Math.max(1, var1);
      this.O = new ArrayList<>(this.o);
   }

   public int R() {
      return this.o;
   }

   public void x() {
      this.O.clear();
      this.j = Double.NaN;
   }

   public List<pr.f> t(BlockPos var1, double var2) {
      return this.R(var1, var2, 0.06, 0.18);
   }

   public List<pr.f> R(BlockPos var1, double var2, double var4, double var6) {
      int var8 = v;
      BlockPos var10001 = var1;
      if (var8 == 0) {
         if (var1 == null) {
            return this.F(List.of(), var2, var4, var6, 1.0);
         }

         var10001 = var1;
      }

      return this.F(List.of(var10001), var2, var4, var6, 1.0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public List<pr.f> F(Collection<BlockPos> var1, double var2, double var4, double var6, double var8) {
      Iterator var31 = null;
      int var10;
      label158: {
         double var11;
         label157: {
            label161: {
               int var10000 = v;
               var4 = Math.clamp(var4, 0.0, 3.0);
               var10 = var10000;
               var6 = Math.clamp(var6, 0.01, 2.0);
               var8 = Math.clamp(var8, 0.0, 1.0);
               var11 = var4 + var6;
               double var28 = var2;
               double var10001 = this.j;
               if (var10 == 0) {
                  if (var2 < this.j) {
                     break label161;
                  }

                  var28 = var2 - this.j;
                  var10001 = 1.0;
               }

               double var35;
               var10000 = (var35 = var28 - var10001) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
               if (var10 != 0) {
                  break label158;
               }

               if (var10000 <= 0) {
                  break label157;
               }
            }

            this.x();
         }

         this.j = var2;
         this.O.removeIf(var4x -> {
            int var5 = v;
            double var6x;
            int var10000x = (var6x = var2 - var4x.u - var11) == 0.0 ? 0 : (var6x < 0.0 ? -1 : 1);
            if (var5 == 0) {
               var10000x = var10000x >= 0 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000x);
         });
      }

      ArrayList var13 = new ArrayList(this.O.size());
      Iterator var14 = this.O.iterator();

      label144: {
         Object var30;
         while (true) {
            if (var14.hasNext()) {
               pr.g var15 = (pr.g)var14.next();
               var30 = var15;
               if (var10 != 0) {
                  break;
               }

               if (var10 == 0) {
                  if (var15.q) {
                     var13.add(var15);
                  }
               }

               if (var10 == 0) {
                  continue;
               }

               Module.Z = !Module.Z;
            }

            var14 = this.O.iterator();

            label93: {
               while (var14.hasNext()) {
                  var31 = var14;
                  if (var10 != 0) {
                     break label93;
                  }

                  pr.g var24 = (pr.g)var14.next();
                  var24.q = false;
                  if (var10 != 0) {
                     break;
                  }
               }

               var31 = var1.iterator();
            }

            var14 = var31;
            if (!var14.hasNext()) {
               break label144;
            }

            var30 = var14.next();
            break;
         }

         while (true) {
            BlockPos var25 = (BlockPos)var30;
            var30 = var25;
            if (var10 == 0) {
               if (var25 == null) {
                  if (!var14.hasNext()) {
                     break;
                  }

                  var30 = var14.next();
                  continue;
               }

               var30 = this.O.stream().filter(var1x -> var1x.Z.equals(var25)).findFirst().orElse(null);
            }

            pr.g var16;
            label167: {
               var16 = (pr.g)var30;
               pr.g var33 = var16;
               if (var10 == 0) {
                  if (var16 == null) {
                     List var34 = this.O;
                     if (var10 == 0) {
                        if (this.O.size() >= this.o) {
                           this.O.removeFirst();
                        }

                        var16 = new pr.g(var25, var2);
                        var34 = this.O;
                     }

                     var34.add(var16);
                     if (var10 == 0) {
                        break label167;
                     }

                     var33 = var16;
                  } else {
                     var33 = var16;
                  }
               }

               if (var10 == 0) {
                  if (!var33.q) {
                     if (var10 != 0) {
                        var13.add(var16);
                        break label167;
                     }

                     if (!var13.contains(var16)) {
                        var16.a = S(var16, var2, var4, var6, var8);
                        var16.w = var2;
                     }

                     var33 = var16;
                  } else {
                     var33 = var16;
                  }
               }

               var33.u = var2;
               this.O.remove(var16);
               this.O.add(var16);
            }

            var16.q = true;
            if (var10 != 0 || !var14.hasNext()) {
               break;
            }

            var30 = var14.next();
         }
      }

      ArrayList var23 = new ArrayList(this.O.size());

      for (pr.g var27 : this.O) {
         double var17 = S(var27, var2, var4, var6, var8);
         if (var10 == 0 && var17 > 0.001) {
            var23.add(new pr.f(var27.Z, var17));
         }

         if (var10 != 0) {
            break;
         }
      }

      return List.copyOf(var23);
   }

   private static double S(pr.g var0, double var1, double var3, double var5, double var7) {
      double var9 = var1 - var0.u;
      double var11 = var7 + (1.0 - var7) * (1.0 - p(var9 / 0.15));
      return (var0.a + (1.0 - var0.a) * p((var1 - var0.w) / 0.06)) * var11 * (1.0 - p((var9 - var3) / var5));
   }

   private static double p(double var0) {
      var0 = Math.clamp(var0, 0.0, 1.0);
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   public record f(BlockPos pos, double alpha) {
   }

   private static final class g {
      final BlockPos Z;
      double w;
      double a;
      double u;
      boolean q;

      g(BlockPos var1, double var2) {
         this.Z = var1.immutable();
         this.w = this.u = var2;
      }
   }
}
