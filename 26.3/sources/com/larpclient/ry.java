package com.larpclient;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public final class ry {
   public static ry.h L(ry.h var0, int var1, int var2) {
      return new ry.h(d(var0.x() + var0.width() - 4, 8, var1), d(var0.y() + var0.height() - 4, 8, var2), Math.min(8, var1), Math.min(8, var2));
   }

   public static int d(int var0, int var1, int var2) {
      return Math.clamp(var0, 0, Math.max(0, var2 - var1));
   }

   public static ry.w O(int var0, int var1, int var2, boolean var3, boolean var4, int var5) {
      boolean var6;
      int var8;
      int var15;
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      int var7 = Math.max(0, var2 - var1);
      var6 = com.larpclient.DecompiledValues.bool(var10000);
      var8 = d(var0, var1, var2);
      var15 = (com.larpclient.DecompiledValues.integer(var3));
      label79:
      if (!var6) {
         if (var3 != false) {
            int[] var9 = new int[]{0, var7 / 2, var7};
            int[] var10 = new int[]{0, var2 / 2, var2};
            int var11 = 0;

            label74: {
               while (var11 < var9.length) {
                  var10000 = var5;
                  if (var6) {
                     break label74;
                  }

                  label70: {
                     int[] var10001 = var10;
                     if (!var6) {
                        if (var5 != var10[var11]) {
                           break label70;
                        }

                        var10000 = var0;
                        var10001 = var9;
                     }

                     if (Math.abs(var10000 - var10001[var11]) <= 7) {
                        return new ry.w(var9[var11], var10[var11]);
                     }
                  }

                  var11++;
                  if (var6) {
                     break;
                  }
               }

               var11 = -1;
               var10000 = 5;
            }

            int var12 = var10000;
            int var13 = 0;

            label57: {
               while (var13 < var9.length) {
                  var15 = Math.abs(var0 - var9[var13]);
                  if (var6) {
                     break label57;
                  }

                  int var14 = var15;
                  if (!var6) {
                     if (var14 < var12) {
                        var11 = var13;
                        var12 = var14;
                     }

                     var13++;
                  }

                  if (var6) {
                     break;
                  }
               }

               var15 = var11;
            }

            if (var6) {
               break label79;
            }

            if (var15 >= 0) {
               return new ry.w(var9[var11], var10[var11]);
            }
         }

         var15 = (com.larpclient.DecompiledValues.integer(var4));
      }

      if (!var6) {
         if (var15 == 0) {
            return new ry.w(var8, -1);
         }

         var15 = d(z(var8, var2, 8), var1, var2);
      }

      var8 = var15;
      return new ry.w(var8, -1);
   }

   public static int O(int var0, int var1) {
      return Math.floorMod(var0 / 2, var1);
   }

   public static int z(int var0, int var1, int var2) {
      int var3 = var1 / 2;
      return var3 + Math.round((float)(var0 - var3) / var2) * var2;
   }

   public static ry.h s(ry.h var0, int var1, int var2, int var3, int var4, List<ry.h> var5) {
      ry.h var16 = null;
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      int var7 = Math.min(var1, Math.max(1, var3 - 4));
      int var8 = d(var0.x, var7, var3);
      boolean var6 = com.larpclient.DecompiledValues.bool(var10000);
      ry.h[] var9 = new ry.h[]{
         new ry.h(var8, var0.y - var2 - 3, var7, var2),
         new ry.h(var8, var0.y + var0.height + 3, var7, var2),
         new ry.h(var0.x + var0.width + 3, d(var0.y, var2, var4), var7, var2),
         new ry.h(var0.x - var7 - 3, d(var0.y, var2, var4), var7, var2)
      };
      ry.h[] var10 = var9;
      int var11 = var10.length;
      int var12 = 0;

      while (var12 < var11) {
         ry.h var13 = var10[var12];
         if (!var6) {
            label40:
            if (var13.x >= 0) {
               ry.h var14 = var13;
               if (!var6) {
                  if (var13.y < 0) {
                     break label40;
                  }

                  var14 = var13;
               }

               label60: {
                  var10000 = var14.x;
                  if (!var6) {
                     if (var14.x + var13.width > var3) {
                        break label40;
                     }

                     var16 = var13;
                     if (var6) {
                        break label60;
                     }

                     var10000 = var13.y + var13.height;
                  }

                  if (var10000 > var4) {
                     break label40;
                  }

                  var16 = var13;
               }

               boolean var17 = var16.intersects(var0);
               if (!var6) {
                  if (var17) {
                     break label40;
                  }

                  var17 = var5.stream().noneMatch(var13::intersects);
               }

               if (var17) {
                  return var13;
               }
            }

            var12++;
         }

         if (var6) {
            break;
         }
      }

      return null;
   }

   public static double b(double var0, double var2, int var4) {
      return var0 * var4 / Math.max(1.0, var2);
   }

   public static <T> T U(List<T> var0, Predicate<T> var1, Function<T, ry.h> var2, double var3, double var5) {
      Object var10 = null;
      boolean var10000 = mz.Y;
      int var8 = var0.size() - 1;
      boolean var7 = var10000;

      while (true) {
         if (var8 >= 0) {
            Object var9 = var0.get(var8);
            if (!var7) {
               if (var1.test(var9)) {
                  var10 = var2.apply(var9);
                  if (var7) {
                     break;
                  }

                  if (((ry.h)var10).contains(var3, var5, 12)) {
                     var10 = var9;
                     break;
                  }
               }

               var8--;
            }

            if (!var7) {
               continue;
            }
         }

         return null;
      }

      return (T)var10;
   }

   public static boolean F(boolean var0, boolean var1, boolean var2) {
      boolean var3 = mz.Y;
      boolean var10000 = var0;
      if (!var3) {
         if (!var0) {
            if (var3) {
               return var1;
            }

            if (!var1) {
               if (var3) {
                  return var2;
               }

               if (!var2) {
                  return false;
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private ry() {
   }

   public record c(int x, int y, int guideX, int guideY) {
   }

   public record g(ry.h bounds, double mouseX, double mouseY, double initialScale) {
      public double scale(double var1, double var3) {
         double var5 = Math.max(1, this.bounds.width());
         double var7 = Math.max(1, this.bounds.height());
         double var9 = 1.0 + ((var1 - this.mouseX) * var5 + (var3 - this.mouseY) * var7) / (var5 * var5 + var7 * var7);
         return Math.clamp(this.initialScale * var9, 0.2, 4.0);
      }
   }

   public record h(int x, int y, int width, int height) {
      public boolean intersects(ry.h var1) {
         boolean var2 = mz.Y;
         ry.h var10000 = this;
         if (!var2) {
            if (this.x >= var1.x + var1.width) {
               return false;
            }

            var10000 = this;
         }

         int var3 = var10000.x;
         int var10001 = this.width;
         if (!var2) {
            if (var10000.x + this.width <= var1.x) {
               return false;
            }

            var3 = this.y;
            if (var2) {
               return this.y > var1.y;
            }

            var10001 = var1.y + var1.height;
         }

         if (var3 >= var10001) {
            return false;
         } else {
            return (boolean)(var2 ? (this.y != 0) : this.y + this.height > var1.y);
         }
      }

      public boolean contains(double var1, double var3, int var5) {
         boolean var6;
         int var8;
         double var9;
         int var11;
         double var10001;
         label42: {
            boolean var10000 = mz.Y;
            int var7 = Math.max(this.width, var5);
            var6 = var10000;
            var8 = Math.max(this.height, var5);
            var9 = var1;
            var10001 = this.x;
            double var10002 = var7 - this.width;
            if (!var6) {
               if (!(var1 >= var10001 - var10002 / 2.0)) {
                  return false;
               }

               var9 = var1;
               var10001 = this.x + this.width;
               var11 = var7;
               if (var6) {
                  break label42;
               }

               var10002 = (var7 - this.width) / 2.0;
            }

            if (!(var9 < var10001 + var10002)) {
               return false;
            }

            var9 = var3;
            var10001 = this.y;
            var11 = var8 - this.height;
         }

         double var12 = var11;
         double var10003 = 2.0;
         if (!var6) {
            if (!(var9 >= var10001 - var12 / 2.0)) {
               return false;
            }

            var9 = var3;
            var10001 = this.y + this.height;
            var12 = var8 - this.height;
            var10003 = 2.0;
         }

         double var13;
         int var10 = (var13 = var9 - (var10001 + var12 / var10003)) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
         return (boolean)(var6 ? (var10 != 0) : var10 < 0);
      }
   }

   public record q(double x, double y) {
      public ry.c move(double var1, double var3, ry.h var5, int var6, int var7, boolean var8, boolean var9, boolean var10, int var11, int var12) {
         boolean var13;
         int var10000;
         boolean var10003;
         label79: {
            label82: {
               var13 = mz.Y;
               var10000 = (int)Math.round(var1 - this.x);
               var10003 = var8;
               if (!var13) {
                  if (!var8) {
                     break label82;
                  }

                  var10003 = var10;
               }

               if (var13) {
                  break label79;
               }

               if (!var10003) {
                  var10003 = true;
                  break label79;
               }
            }

            var10003 = false;
         }

         boolean var10004;
         label68: {
            label83: {
               var10004 = var9;
               if (!var13) {
                  if (!var9) {
                     break label83;
                  }

                  var10004 = var10;
               }

               if (var13) {
                  break label68;
               }

               if (!var10004) {
                  var10004 = true;
                  break label68;
               }
            }

            var10004 = false;
         }

         ry.w var14;
         label57: {
            label84: {
               var14 = ry.O(var10000, var5.width, var6, var10003, var10004, var11);
               var10000 = (int)Math.round(var3 - this.y);
               var10003 = var8;
               if (!var13) {
                  if (!var8) {
                     break label84;
                  }

                  var10003 = var10;
               }

               if (var13) {
                  break label57;
               }

               if (!var10003) {
                  var10003 = true;
                  break label57;
               }
            }

            var10003 = false;
         }

         label46: {
            label85: {
               var10004 = var9;
               if (!var13) {
                  if (!var9) {
                     break label85;
                  }

                  var10004 = var10;
               }

               if (var13) {
                  break label46;
               }

               if (!var10004) {
                  var10004 = true;
                  break label46;
               }
            }

            var10004 = false;
         }

         ry.w var15 = ry.O(var10000, var5.height, var7, var10003, var10004, var12);
         return new ry.c(var14.position, var15.position, var14.guide, var15.guide);
      }
   }

   public record w(int position, int guide) {
   }
}
