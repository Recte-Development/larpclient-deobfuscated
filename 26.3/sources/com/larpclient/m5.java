package com.larpclient;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class m5 {
   public static final int m = 1;
   public static final int f = 2;
   public static final int W = 4;
   public static final int V = 8;
   public static final int D = 16;
   public static final int G = 32;
   public static final int s = 63;

   public static int k(AABB var0) {
      int var1 = gw.v;
      double var12;
      int var10000 = (var12 = var0.minY - 0.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      if (var1 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      double var13;
      int var10001 = (var13 = var0.maxY - 0.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
      if (var1 == 0) {
         var10001 = var10001 < 0 ? 2 : 0;
      }

      var10000 |= var10001;
      double var14;
      var10001 = (var14 = var0.minZ - 0.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
      if (var1 == 0) {
         var10001 = var10001 > 0 ? 4 : 0;
      }

      var10000 |= var10001;
      double var15;
      var10001 = (var15 = var0.maxZ - 0.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      if (var1 == 0) {
         var10001 = var10001 < 0 ? 8 : 0;
      }

      var10000 |= var10001;
      double var16;
      var10001 = (var16 = var0.minX - 0.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      if (var1 == 0) {
         var10001 = var10001 > 0 ? 16 : 0;
      }

      var10000 |= var10001;
      double var17;
      var10001 = (var17 = var0.maxX - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
      if (var1 == 0) {
         var10001 = var10001 < 0 ? 32 : 0;
      }

      int var2 = var10000 | var10001;
      var10000 = var2;
      if (var1 == 0) {
         var10000 = var2 == 0 ? 63 : var2;
      }

      return var10000;
   }

   public static m5.t n(Vec3 var0, Vec3 var1, Matrix4f var2, Vector3f var3, int var4, int var5, boolean var6) {
      float var19 = 0;
      int var7;
      Vector4f var8;
      Vector4f var17;
      label94: {
         int var10000 = gw.v;
         var8 = var2.transform(new Vector4f((float)(var0.x - var1.x), (float)(var0.y - var1.y), (float)(var0.z - var1.z), 1.0F));
         var7 = var10000;
         float var16 = var8.w;
         if (var7 == 0) {
            if (var8.w <= 1.0E-4F) {
               return null;
            }

            var17 = var8;
            if (var7 != 0) {
               break label94;
            }

            var16 = var8.z;
         }

         if (var16 > var8.w) {
            return null;
         }

         var17 = var8;
      }

      label96: {
         Vector4f var10001;
         label97: {
            float var24;
            int var18 = (var24 = var17.z - (var6 ? 0.0F : -var8.w)) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
            if (var7 == 0) {
               if (var18 < 0) {
                  return null;
               }

               var19 = Math.abs(var8.x);
               var10001 = var8;
               if (var7 != 0) {
                  break label97;
               }

               float var25;
               var18 = (var25 = var19 - var8.w) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
            }

            if (var18 > 0) {
               return null;
            }

            var17 = var8;
            if (var7 != 0) {
               break label96;
            }

            var19 = Math.abs(var8.y);
            var10001 = var8;
         }

         if (var19 > var10001.w) {
            return null;
         }

         var17 = var2.transform(new Vector4f(var3.x, var3.y, var3.z, 0.0F));
      }

      Vector4f var9 = var17;
      float var10 = (var8.x / var8.w + 1.0F) * var4 * 0.5F;
      float var11 = (1.0F - var8.y / var8.w) * var5 * 0.5F;
      float var12 = var8.w + var9.w;
      float var21 = var12;
      if (var7 == 0) {
         if (var12 <= 1.0E-4F) {
            return null;
         }

         var21 = ((var8.x + var9.x) / var12 - var8.x / var8.w) * var4 * 0.5F;
      }

      float var13 = var21;
      float var14 = ((var8.y + var9.y) / var12 - var8.y / var8.w) * var5 * 0.5F;
      float var15 = (float)Math.hypot(var13, var14);
      float var22 = var10;
      if (var7 == 0) {
         if (!Float.isFinite(var10)) {
            return null;
         }

         var22 = var11;
      }

      if (var7 == 0) {
         if (!Float.isFinite(var22)) {
            return null;
         }

         var22 = var15;
      }

      if (var7 == 0) {
         if (!Float.isFinite(var22)) {
            return null;
         }

         var22 = var15;
      }

      return var22 > 0.0F ? new m5.t(var10, var11, var15) : null;
   }

   public static m5.o P(AABB var0, Vec3 var1, Matrix4f var2, int var3, int var4, boolean var5) {
      int var10000 = gw.v;
      m5.p var7 = j(var0, var1, var2, var3, var4, var5);
      int var6 = var10000;
      m5.p var12 = var7;
      if (var6 == 0) {
         if (var7 == null) {
            return null;
         }

         var12 = var7;
      }

      int var8 = (int)Math.floor(var12.left());
      int var9 = (int)Math.ceil(var7.right());
      int var10 = (int)Math.floor(var7.top());
      int var11 = (int)Math.ceil(var7.bottom());
      var10000 = var9;
      if (var6 == 0) {
         if (var9 - var8 < 2) {
            return null;
         }

         var10000 = var11 - var10;
      }

      return var10000 >= 3 ? new m5.o(var8, var10, var9, var11) : null;
   }

   public static m5.p j(AABB var0, Vec3 var1, Matrix4f var2, int var3, int var4, boolean var5) {
      int var6 = gw.v;
      int var10000 = (var0.contains(var1) ? 1 : 0);
      if (var6 == 0) {
         if (var10000 != 0) {
            return null;
         }

         var10000 = 8;
      }

      Vector4f[] var7 = new Vector4f[var10000];
      int var8 = 0;

      while (var8 < 8) {
         var7[var8] = var2.transform(
            new Vector4f(
               (float)(((var8 & 1) == 0 ? var0.minX : var0.maxX) - var1.x),
               (float)(((var8 & 2) == 0 ? var0.minY : var0.maxY) - var1.y),
               (float)(((var8 & 4) == 0 ? var0.minZ : var0.maxZ) - var1.z),
               1.0F
            )
         );
         var8++;
         if (var6 != 0) {
            break;
         }
      }

      float var22 = Float.POSITIVE_INFINITY;
      float var9 = var22;
      float var10 = Float.NEGATIVE_INFINITY;
      float var11 = var10;
      int var12 = 0;

      label146:
      while (true) {
         var10000 = var12;
         int var10001 = 8;

         label143:
         while (true) {
            if (var10000 < var10001) {
               if (var6 != 0) {
                  break;
               }

               byte var13 = 1;

               while (var13 <= 4) {
                  var10000 = var12;
                  var10001 = var13;
                  if (var6 != 0) {
                     continue label143;
                  }

                  label135: {
                     label134:
                     if ((var12 & var13) == 0) {
                        Vector4f var14 = new Vector4f(var7[var12]);
                        Vector4f var15 = new Vector4f(var7[var12 | var13]);
                        byte var28 = (byte)(O(var14, var15, var5) ? 1 : 0);
                        if (var6 == 0) {
                           if (var28 == 0) {
                              break label134;
                           }

                           var28 = 2;
                        }

                        Vector4f[] var29 = new Vector4f[var28];
                        var29[0] = var14;
                        var29[1] = var15;

                        for (Vector4f var19 : var29) {
                           float var20 = (var19.x / var19.w + 1.0F) * var3 * 0.5F;
                           float var21 = (1.0F - var19.y / var19.w) * var4 * 0.5F;
                           if (var6 != 0) {
                              break label135;
                           }

                           var22 = Math.min(var22, var20);
                           var10 = Math.max(var10, var20);
                           var9 = Math.min(var9, var21);
                           var11 = Math.max(var11, var21);
                           if (var6 != 0) {
                              break;
                           }
                        }
                     }

                     var13 <<= 1;
                  }

                  if (var6 != 0) {
                     break;
                  }
               }

               var12++;
               if (var6 == 0) {
                  continue label146;
               }
            }

            float var30 = var22;
            if (var6 == 0) {
               if (!Float.isFinite(var22)) {
                  break;
               }

               var30 = var10;
            }

            if (var6 == 0) {
               if (!Float.isFinite(var30)) {
                  break;
               }

               var30 = var9;
            }

            label164: {
               if (var6 == 0) {
                  if (!Float.isFinite(var30)) {
                     break;
                  }

                  var30 = var11;
                  if (var6 != 0) {
                     break label164;
                  }
               }

               if (!Float.isFinite(var30)) {
                  break;
               }

               var30 = var10;
            }

            if (var6 == 0) {
               if (var30 < 0.0F) {
                  break;
               }

               var30 = var11;
            }

            if (var6 == 0) {
               if (var30 < 0.0F) {
                  break;
               }

               var30 = var22;
            }

            label165: {
               var10001 = var3;
               if (var6 == 0) {
                  if (var30 > var3) {
                     break;
                  }

                  var30 = var9;
                  if (var6 != 0) {
                     break label165;
                  }

                  var10001 = var4;
               }

               if (var30 > var10001) {
                  break;
               }

               var30 = Math.clamp(var22, 0.0F, var3);
            }

            float var23 = var30;
            float var24 = Math.clamp(var10, 0.0F, var3);
            float var25 = Math.clamp(var9, 0.0F, var4);
            float var26 = Math.clamp(var11, 0.0F, var4);
            return new m5.p(var23, var25, var24, var26);
         }

         return null;
      }
   }

   public static m5.z X(Vec3 var0, Vec3 var1, Vec3 var2, Matrix4f var3, int var4, int var5, boolean var6) {
      float var16 = 0;
      float var17 = 0;
      Vector4f var8 = var3.transform(new Vector4f((float)(var0.x - var2.x), (float)(var0.y - var2.y), (float)(var0.z - var2.z), 1.0F));
      int var10000 = gw.v;
      Vector4f var9 = var3.transform(new Vector4f((float)(var1.x - var2.x), (float)(var1.y - var2.y), (float)(var1.z - var2.z), 1.0F));
      int var7 = var10000;
      Vector4f var14 = var8;
      if (var7 == 0) {
         if (!O(var8, var9, var6)) {
            return null;
         }

         var14 = var8;
      }

      float var10 = (var14.x / var8.w + 1.0F) * var4 * 0.5F;
      float var11 = (1.0F - var8.y / var8.w) * var5 * 0.5F;
      float var12 = (var9.x / var9.w + 1.0F) * var4 * 0.5F;
      float var13 = (1.0F - var9.y / var9.w) * var5 * 0.5F;
      float var15 = var10;
      if (var7 == 0) {
         if (!Float.isFinite(var10)) {
            return null;
         }

         var15 = var11;
      }

      if (var7 == 0) {
         if (!Float.isFinite(var15)) {
            return null;
         }

         var15 = var12;
      }

      if (var7 == 0) {
         if (!Float.isFinite(var15)) {
            return null;
         }

         var15 = var13;
      }

      label79: {
         label80: {
            if (var7 == 0) {
               if (!Float.isFinite(var15)) {
                  return null;
               }

               var16 = var10;
               if (var7 != 0) {
                  break label80;
               }

               var15 = Math.max(var10, var12);
            }

            if (var15 < 0.0F) {
               return null;
            }

            var17 = var11;
            if (var7 != 0) {
               break label79;
            }

            var16 = Math.max(var11, var13);
         }

         if (var16 < 0.0F) {
            return null;
         }

         if (var7 != 0) {
            return !(var10 > var12) ? new m5.z(var10, var11, var12, var13) : null;
         }

         var17 = Math.min(var10, var12);
      }

      if (var17 > var4) {
         return null;
      } else {
         return !(Math.min(var11, var13) > var5) ? new m5.z(var10, var11, var12, var13) : null;
      }
   }

   private static boolean O(Vector4f var0, Vector4f var1, boolean var2) {
      float var7 = 0;
      float var9 = 0;
      float var10 = 0;
      int var4 = 0;
      int var3 = gw.v;

      int var10000;
      while (true) {
         if (var4 < 3) {
            var10000 = var4;
            if (var3 != 0) {
               break;
            }

            label94: {
               if (var3 == 0) {
                  if (var4 == 0) {
                     var7 = var0.w - 1.0E-4F;
                     break label94;
                  }

                  var10000 = var4;
               }

               if (var3 == 0) {
                  if (var10000 != 1) {
                     var7 = var0.w - var0.z;
                     break label94;
                  }

                  var10000 = (var2 ? 1 : 0);
               }

               var7 = var10000 != 0 ? var0.z : var0.w + var0.z;
            }

            float var5;
            label95: {
               var5 = var7;
               var10000 = var4;
               if (var3 == 0) {
                  if (var4 == 0) {
                     var9 = var1.w - 1.0E-4F;
                     break label95;
                  }

                  var10000 = var4;
               }

               if (var3 == 0) {
                  if (var10000 != 1) {
                     var9 = var1.w - var1.z;
                     break label95;
                  }

                  var10000 = (var2 ? 1 : 0);
               }

               var9 = var10000 != 0 ? var1.z : var1.w + var1.z;
            }

            float var6;
            var6 = var9;
            var10 = var5;
            label63:
            if (var3 == 0) {
               if (var5 < 0.0F) {
                  var10 = var6;
                  if (var3 != 0) {
                     break label63;
                  }

                  if (var6 < 0.0F) {
                     return false;
                  }
               }

               var10 = var5;
            }

            label56: {
               if (var3 == 0) {
                  if (var10 < 0.0F) {
                     var0.lerp(var1, var5 / (var5 - var6));
                     if (var3 == 0) {
                        break label56;
                     }
                  }

                  var10 = var6;
               }

               if (var10 < 0.0F) {
                  var1.lerp(var0, var6 / (var6 - var5));
               }
            }

            var4++;
            if (var3 == 0) {
               continue;
            }
         }

         var10000 = 1;
         break;
      }

      return (var10000 != 0);
   }

   private m5() {
   }

   public record o(int left, int top, int right, int bottom) {
   }

   public record p(float left, float top, float right, float bottom) {
   }

   public record t(float x, float y, float scale) {
   }

   public record z(float x1, float y1, float x2, float y2) {
   }
}
