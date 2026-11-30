package com.larpclient.loader.features.q8;

import com.larpclient.loader.features.q8.u.i;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;

public final class u {
   public static final int z = 512;
   public static final int a = 256;
   public static final double g = 2.5;
   private final HashMap<Integer, u.b> u = new HashMap<>();
   private final HashMap<Integer, i> Q = new HashMap<>();
   private final ArrayList<u.r> k = new ArrayList<>();
   private final Random T;

   public u(long var1) {
      this.T = new Random(var1);
   }

   public void L() {
      this.u.clear();
      this.Q.clear();
      this.k.clear();
   }

   public int Z() {
      return this.k.size();
   }

   public int n() {
      return this.u.size();
   }

   public void L(int var1) {
      this.Q.remove(var1);
   }

   public void D(int var1, Object var2, float var3, double var4) {
      u var8 = null;
      int var6 = __$h.e;
      if (var2 != null) {
         int var10000 = (Float.isFinite(var3) ? 1 : 0);
         if (var6 == 0) {
            if (var10000 == 0) {
               return;
            }

            var10000 = (Double.isFinite(var4) ? 1 : 0);
         }

         label64: {
            if (var6 == 0) {
               if (var10000 == 0) {
                  return;
               }

               var8 = this;
               if (var6 != 0) {
                  break label64;
               }

               var10000 = this.Q.size();
            }

            if (var10000 >= 512) {
               var8 = this.Q;
               if (var6 != 0) {
                  break label64;
               }

               if (!this.Q.containsKey(var1)) {
                  return;
               }
            }

            this.Q.put(var1, new i(var2, var4 + 2.5));
            var8 = this.u.get(var1);
         }

         label39: {
            u.b var7 = (u.b)var8;
            var10000 = (int)var7;
            if (var6 == 0) {
               if (var7 == null) {
                  break label39;
               }

               var10000 = (int)var7.identity;
            }

            if (var10000 == var2) {
               return;
            }
         }

         if (var6 == 0 && this.u.size() < 512) {
            this.u.put(var1, new u.b(var2, var3, var4));
         }
      }
   }

   public void K(int var1, Object var2, float var3, double var4, double var6, double var8, double var10, boolean var12, double var13, double var15) {
      int var26 = 0;
      u var28 = null;
      int var17 = __$h.e;
      if (var2 != null) {
         double var22;
         label159: {
            label160: {
               boolean var10000 = Float.isFinite(var3);
               if (var17 == 0) {
                  if (!var10000) {
                     return;
                  }

                  var22 = var13;
                  if (var17 != 0) {
                     break label160;
                  }

                  var10000 = Double.isFinite(var13);
               }

               if (!var10000) {
                  return;
               }

               var22 = var4;
               if (var17 != 0) {
                  break label159;
               }
            }

            if (!Double.isFinite(var22)) {
               return;
            }

            var22 = var6;
         }

         if (var17 == 0) {
            if (!Double.isFinite(var22)) {
               return;
            }

            var22 = var8;
         }

         label162: {
            if (var17 == 0) {
               if (!Double.isFinite(var22)) {
                  return;
               }

               var22 = var10;
               if (var17 != 0) {
                  break label162;
               }
            }

            if (!Double.isFinite(var22)) {
               return;
            }

            var22 = var15;
         }

         if (var17 == 0) {
            if (!Double.isFinite(var22)) {
               return;
            }

            var22 = var15;
         }

         if (!(var22 <= 0.0)) {
            Integer var10001;
            label170: {
               u.b var18;
               var18 = this.u.get(var1);
               label116:
               if (var17 == 0) {
                  if (var18 == null) {
                     if (var17 != 0) {
                        break label116;
                     }

                     if (this.u.size() >= 512) {
                        return;
                     }
                  }

                  var23 = this.u;
                  var10001 = var1;
                  if (var17 != 0) {
                     break label170;
                  }

                  var23.put(var10001, new u.b(var2, var3, var13));
               }

               label107:
               if (var18 != null) {
                  u.b var24 = var18;
                  if (var17 == 0) {
                     if (var18.identity != var2) {
                        break label107;
                     }

                     var24 = var18;
                  }

                  float var19;
                  label95: {
                     label94: {
                        var19 = var24.value - var3;
                        i var20 = this.Q.get(var1);
                        Object var25 = var20;
                        if (var17 == 0) {
                           if (var20 == null) {
                              break label94;
                           }

                           var25 = var20.identity;
                        }

                        if (var25 == var2) {
                           double var29;
                           var26 = (var29 = var13 - var20.until) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
                           if (var17 != 0) {
                              break label95;
                           }

                           if (var26 <= 0) {
                              var26 = 1;
                              break label95;
                           }
                        }
                     }

                     var26 = 0;
                  }

                  int var21 = var26;
                  float var30;
                  int var27 = (var30 = var19 - 0.0F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
                  if (var17 == 0) {
                     if (var27 <= 0) {
                        return;
                     }

                     var27 = (var12 ? 1 : 0);
                  }

                  label167: {
                     label80:
                     if (var17 == 0) {
                        if (var27 == 0) {
                           var27 = var21;
                           if (var17 != 0) {
                              break label80;
                           }

                           if (var21 == 0) {
                              return;
                           }
                        }

                        var28 = this;
                        if (var17 != 0) {
                           break label167;
                        }

                        var27 = this.k.size();
                     }

                     if (var27 >= 256) {
                        this.k.removeFirst();
                     }

                     var28 = this;
                  }

                  var28.k
                     .add(
                        new u.r(
                           var2,
                           F(var19),
                           var19,
                           var4 + this.T.nextDouble(-0.25, 0.25),
                           var6 + var10 * 0.62 + this.T.nextDouble(-0.05, 0.12),
                           var8 + this.T.nextDouble(-0.25, 0.25),
                           var13,
                           Math.clamp(var15, 0.3, 2.5)
                        )
                     );
                  return;
               }

               var23 = this.Q;
               var10001 = var1;
            }

            var23.remove(var10001);
            return;
         }
      }
   }

   public void t(double var1, Predicate<Object> var3) {
      this.u.entrySet().removeIf(var3x -> {
         int var4 = __$h.e;
         double var5;
         int var10000 = (var5 = var1 - var3x.getValue().seen - 2.5) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         if (var4 == 0) {
            if (var10000 <= 0) {
               byte var6 = (byte)(var3.test(var3x.getValue().identity) ? 1 : 0);
               if (var4 != 0) {
                  return (var6 != 0);
               }

               if (var6 == 0) {
                  return false;
               }
            }

            var10000 = 1;
         }

         return (var10000 != 0);
      });
      this.Q.entrySet().removeIf(var3x -> {
         int var4 = __$h.e;
         double var5;
         int var10000 = (var5 = var1 - var3x.getValue().until) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         if (var4 == 0) {
            if (var10000 <= 0) {
               byte var6 = (byte)(var3.test(var3x.getValue().identity) ? 1 : 0);
               if (var4 != 0) {
                  return (var6 != 0);
               }

               if (var6 == 0) {
                  return false;
               }
            }

            var10000 = 1;
         }

         return (var10000 != 0);
      });
      this.k.removeIf(var3x -> {
         int var4 = __$h.e;
         double var5;
         int var10000 = (var5 = var1 - var3x.born - var3x.lifetime) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         if (var4 == 0) {
            if (var10000 < 0) {
               byte var6 = (byte)(var3.test(var3x.owner) ? 1 : 0);
               if (var4 != 0) {
                  return (var6 != 0);
               }

               if (var6 == 0) {
                  return false;
               }
            }

            var10000 = 1;
         }

         return (var10000 != 0);
      });
   }

   public List<com.larpclient.loader.features.q8.u.v> P(double var1) {
      int var10000 = __$h.e;
      ArrayList var4 = new ArrayList(this.k.size());
      int var3 = var10000;

      for (u.r var6 : this.k) {
         double var7 = Math.clamp((var1 - var6.born) / var6.lifetime, 0.0, 1.0);
         if (var3 == 0) {
            if (var7 >= 1.0) {
               continue;
            }

            var4.add(
               new com.larpclient.loader.features.q8.u.v(var6.text, var6.damage, var6.x, var6.y + var7 * 0.55, var6.z, 1.0 - var7, 1.0 + 0.12 * (1.0 - var7))
            );
         }

         if (var3 != 0) {
            break;
         }
      }

      return List.copyOf(var4);
   }

   public static String F(float var0) {
      return BigDecimal.valueOf(var0).setScale(1, RoundingMode.HALF_UP).toPlainString();
   }

   public static int q(float var0) {
      int var1 = __$h.e;
      float var10000 = var0;
      if (var1 == 0) {
         if (var0 >= 5.0F) {
            return -48060;
         }

         var10000 = var0;
      }

      float var10001 = 3.0F;
      if (var1 == 0) {
         if (var10000 >= 3.0F) {
            return -22016;
         }

         var10000 = var0;
         var10001 = 1.0F;
      }

      float var3;
      int var2 = (var3 = var10000 - var10001) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
      if (var1 == 0) {
         var2 = var2 >= 0 ? -171 : -11141291;
      }

      return var2;
   }

   private record b(Object identity, float value, double seen) {
   }

   private record r(Object owner, String text, float damage, double x, double y, double z, double born, double lifetime) {
   }

   public static class i { public i(Object... args) {} 
    public static java.lang.Object identity = null;

    public static int until = 0;
}

   public static class v { public v(Object... args) {} 
    public static int x(Object... args) { return 0; }

    public static int y(Object... args) { return 0; }

    public static int z(Object... args) { return 0; }

    public static int damage(Object... args) { return 0; }

    public static float scale(Object... args) { return 0; }

    public static java.lang.String text(Object... args) { return null; }

    public static float opacity(Object... args) { return 0; }
}
}
