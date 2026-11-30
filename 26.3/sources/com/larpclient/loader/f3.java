package com.larpclient.loader;

import com.larpclient.module.Module;
import java.util.Arrays;
import java.util.Base64;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;

public interface f3 extends AutoCloseable {
   void reset();

   f3.p tick(f3.a var1, f3.y var2);

   void aim(f3.a var1, float var2, float var3);

   @Override
   void close();

   interface a {
      Module module();

      boolean ready();

      double range();

      int delay();

      void status(String var1);
   }

   final class f {
      public static final int o = 32;
      public static final int m = 16;
      public static final int W = 9;
      public static final int n = 6;
      public static final int u = 128;
      private final byte[] Y = new byte[1024];

      public int I(int var1, int var2) {
         int var3 = fw.x;
         int var10000 = var1;
         if (var3 == 0) {
            var10000 = k(var1, var2) ? this.Y[var2 * 32 + var1] : 0;
         }

         return var10000;
      }

      public void A(int var1, int var2, int var3) {
         if (k(var1, var2)) {
            this.Y[var2 * 32 + var1] = (byte)Math.clamp(var3, 0, 9);
         }
      }

      public static boolean k(int var0, int var1) {
         int var2 = fw.x;
         int var10000 = var0;
         if (var2 == 0) {
            if (var0 < 0) {
               return false;
            }

            var10000 = var0;
         }

         if (var2 == 0) {
            if (var10000 >= 32) {
               return false;
            }

            var10000 = var1;
         }

         if (var2 == 0) {
            if (var10000 < 0) {
               return false;
            }

            var10000 = var1;
         }

         return (boolean)(var2 != 0 ? (var10000 != 0) : var10000 < 32);
      }

      public static int Y(int var0) {
         return 16 - Math.clamp(var0, 1, 32) / 2;
      }

      public static boolean X(int var0, int var1, int var2) {
         int var10000 = fw.x;
         int var4 = Y(var2);
         int var3 = var10000;
         int var5 = var4 + Math.clamp(var2, 1, 32);
         var10000 = var0;
         if (var3 == 0) {
            if (var0 < var4) {
               return false;
            }

            var10000 = var0;
         }

         if (var3 == 0) {
            if (var10000 >= var5) {
               return false;
            }

            var10000 = var1;
         }

         if (var3 == 0) {
            if (var10000 < var4) {
               return false;
            }

            var10000 = var1;
         }

         return (boolean)(var3 != 0 ? (var10000 != 0) : var10000 < var5);
      }

      public int m(int var1) {
         int var3 = 0;
         int var4 = 0;
         int var2 = fw.x;

         label46:
         while (true) {
            int var10000 = var4;

            label43:
            while (var10000 < 32) {
               if (var2 != 0) {
                  return 0;
               }

               int var5 = 0;

               while (var5 < 32) {
                  var10000 = this.Y[var4 * 32 + var5];
                  if (var2 != 0) {
                     continue label43;
                  }

                  label37: {
                     if (var2 == 0) {
                        if (var10000 == 0) {
                           break label37;
                        }

                        var10000 = (com.larpclient.DecompiledValues.integer(X(var5, var4, var1)));
                     }

                     if (var10000 != 0) {
                        var3++;
                     }
                  }

                  var5++;
                  if (var2 != 0) {
                     break;
                  }
               }

               var4++;
               if (var2 == 0) {
                  continue label46;
               }
               break;
            }

            return var3;
         }
      }

      public void f() {
         Arrays.fill(this.Y, (byte)0);
      }

      public f3.f c() {
         f3.f var1 = new f3.f();
         System.arraycopy(this.Y, 0, var1.Y, 0, this.Y.length);
         return var1;
      }

      public static BlockPos v(BlockPos var0, Direction var1, int var2, int var3) {
         int var4 = var2 - 16;
         int var5 = 16 - var3;
         Direction var6 = var1.getClockWise();
         return var0.offset(var1.getStepX() * var5 + var6.getStepX() * var4, 0, var1.getStepZ() * var5 + var6.getStepZ() * var4);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      public String K() {
         byte[] var2 = new byte[this.Y.length / 2];
         int var3 = 0;
         int var1 = fw.x;

         while (true) {
            if (var3 < var2.length) {
               byte var10002 = (byte)(this.Y[var3 * 2] << 4 | this.Y[var3 * 2 + 1]);
               if (var1 == 0) {
                  var2[var3] = var10002;
                  var3++;
                  if (var1 == 0) {
                     continue;
                  }

                  var3 = var2.length;
               } else {
                  if (var2[var3 - var10002] != 0) {
                     break;
                  }

                  var3--;
                  if (var1 != 0) {
                     break;
                  }
               }
            } else {
               var3 = var2.length;
            }

            while (var3 > 0 && var2[var3 - 1] == 0) {
               var3--;
               if (var1 != 0) {
                  return Base64.getUrlEncoder().withoutPadding().encodeToString(Arrays.copyOf(var2, var3));
               }
            }

            return Base64.getUrlEncoder().withoutPadding().encodeToString(Arrays.copyOf(var2, var3));
         }

         return Base64.getUrlEncoder().withoutPadding().encodeToString(Arrays.copyOf(var2, var3));
      }

      public static f3.f n(String var0) {
         int var10000 = fw.x;
         f3.f var2 = new f3.f();
         int var1 = var10000;
         String var8 = var0;
         if (var1 == 0) {
            if (var0 == null) {
               return var2;
            }

            var8 = var0;
         }

         if (!var8.isEmpty()) {
            byte[] var3;
            try {
               var3 = Base64.getUrlDecoder().decode(var0);
            } catch (IllegalArgumentException var7) {
               return var2;
            }

            var10000 = var3.length;
            if (var1 == 0) {
               if (var10000 > var2.Y.length / 2) {
                  return var2;
               }

               var10000 = 0;
            }

            int var4 = var10000;

            while (true) {
               if (var4 < var3.length) {
                  int var5 = var3[var4] >> 4 & 15;
                  int var6 = var3[var4] & 15;
                  var10000 = var5;
                  if (var1 == 0) {
                     if (var5 > 9) {
                        break;
                     }

                     var10000 = var6;
                  }

                  if (var10000 > 9) {
                     break;
                  }

                  var2.Y[var4 * 2] = (byte)var5;
                  var2.Y[var4 * 2 + 1] = (byte)var6;
                  var4++;
                  if (var1 == 0) {
                     continue;
                  }
               }

               return var2;
            }

            return new f3.f();
         } else {
            return var2;
         }
      }

      public String[] K$String() {
      String[] var7 = null;
         String var2 = this.K();
         int var10000 = fw.x;
         String[] var3 = new String[6];
         int var1 = var10000;
         int var4 = 0;

         while (true) {
            if (var4 < 6) {
               int var5 = Math.min(var2.length(), var4 * 128);
               int var6 = Math.min(var2.length(), var5 + 128);
               var7 = var3;
               if (var1 != 0) {
                  break;
               }

               var3[var4] = var2.substring(var5, var6);
               var4++;
               if (var1 == 0) {
                  continue;
               }
            }

            var7 = var3;
            break;
         }

         return var7;
      }

      public static f3.f z(String... var0) {
         StringBuilder var2 = new StringBuilder();
         String[] var3 = var0;
         int var4 = var3.length;
         int var5 = 0;
         int var1 = fw.x;

         String var10000;
         while (true) {
            if (var5 < var4) {
               var10000 = var3[var5];
               if (var1 != 0) {
                  break;
               }

               String var6 = var10000;
               if (var1 == 0) {
                  if (var6 != null) {
                     var2.append(var6);
                  }

                  var5++;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var10000 = var2.toString();
            break;
         }

         return n(var10000);
      }

      @Override
      public boolean equals(Object var1) {
         int var2 = fw.x;
         Object var10000 = var1;
         if (var2 == 0) {
            if (!(var1 instanceof f3.f)) {
               return false;
            }

            var10000 = var1;
         }

         f3.f var3 = (f3.f)var10000;
         boolean var4 = Arrays.equals(this.Y, var3.Y);
         return var2 != 0 ? var4 : var4;
      }

      @Override
      public int hashCode() {
         return Arrays.hashCode(this.Y);
      }
   }

   record p(int placed, int total, int waiting, int unreachable, int blocked, int failed, int missingBlock, String missingName, int confirming) {
      public boolean done() {
         int var1 = fw.x;
         f3.p var10000 = this;
         if (var1 == 0) {
            if (this.total <= 0) {
               return false;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.waiting != 0) {
               return false;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.unreachable != 0) {
               return false;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.missingBlock != 0) {
               return false;
            }

            var10000 = this;
         }

         return (boolean)(var1 != 0 ? (var10000.confirming != 0) : var10000.confirming == 0);
      }
   }

   record y(f3.f canvas, int size, BlockPos origin, Direction forward, Item[] palette) {
      public y(f3.f canvas, int size, BlockPos origin, Direction forward, Item[] palette) {
         canvas = canvas.c();
         palette = Arrays.copyOf(palette, 9);
         this.canvas = canvas;
         this.size = size;
         this.origin = origin;
         this.forward = forward;
         this.palette = palette;
      }

      public Item item(int var1) {
         int var2 = fw.x;
         int var10000 = var1;
         if (var2 == 0) {
            if (var1 < 1) {
               return null;
            }

            var10000 = var1;
         }

         return var10000 <= 9 ? this.palette[var1 - 1] : null;
      }
   }
}
