package com.larpclient.loader.features.q2;

import java.util.Locale;
import java.util.function.BiPredicate;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class f {
   public static final float x = 1.15F;
   public static final double t = 0.35;
   public static final double I = 1.5;
   public static final double Y = -0.3;
   public static final double q = 0.1;
   public static final double O = 16.0;
   public static final double j = 1.8;
   public static final double G = 0.3;
   public static int p;
   private static  String[] a;
   private static  String[] b;

   public static int B(com.larpclient.loader.features.q2.f.i[] var0, boolean var1, boolean var2) {
      int var13 = 0;
      int var4 = -1;
      int var5 = 0;
      float var6 = 0.0F;
      com.larpclient.loader.features.q2.f.i[] var7 = var0;
      int var8 = var7.length;
      int var9 = 0;
      int var3 = p;

      while (var9 < var8) {
         com.larpclient.loader.features.q2.f.i var10 = var7[var9];
         if (var3 == 0) {
            label61:
            if (var10 != null) {
               com.larpclient.loader.features.q2.f.i var10000 = var10;
               if (var3 == 0) {
                  if (!var10.mace()) {
                     break label61;
                  }

                  var10000 = var10;
               }

               int var12 = var10000.breaksNextUse();
               if (var3 == 0) {
                  if (var12 != 0) {
                     break label61;
                  }

                  var12 = (var1 ? 1 : 0);
               }

               label104:
               if (var3 == 0) {
                  if (var12 == 0) {
                     var12 = var10.breach();
                     if (var3 != 0) {
                        break label104;
                     }

                     if (var12 == 0) {
                        break label61;
                     }
                  }

                  var12 = (var1 ? 1 : 0);
               }

               label97: {
                  label120: {
                     if (var3 == 0) {
                        if (var12 == 0) {
                           break label120;
                        }

                        var12 = (var2 ? 1 : 0);
                     }

                     if (var3 == 0) {
                        if (var12 == 0) {
                           break label120;
                        }

                        var12 = var10.windBurst();
                     }

                     if (var3 != 0) {
                        break label97;
                     }

                     if (var12 > 0) {
                        var12 = 1;
                        break label97;
                     }
                  }

                  var12 = 0;
               }

               label81: {
                  int var11 = var12;
                  if (var3 == 0) {
                     label78: {
                        if (var4 >= 0) {
                           var13 = var5;
                           label74:
                           if (var3 == 0) {
                              if (var5 != 0) {
                                 var13 = var11;
                                 if (var3 != 0) {
                                    break label74;
                                 }

                                 if (var11 == 0) {
                                    break label61;
                                 }
                              }

                              var13 = var5;
                           }

                           if (var3 != 0) {
                              break label78;
                           }

                           if (var13 == var11) {
                              var10000 = var10;
                              if (var3 != 0) {
                                 break label81;
                              }

                              if ((float)(var10.damage() ? 1 : 0) <= var6) {
                                 break label61;
                              }
                           }
                        }

                        var4 = var10.slot();
                        var13 = var11;
                     }

                     var5 = var13;
                  }

                  var10000 = var10;
               }

               var6 = var10000.damage();
            }

            var9++;
         }

         if (var3 != 0) {
            break;
         }
      }

      return var4;
   }

   public static boolean c(boolean var0, float var1, float var2) {
      int var3 = p;
      int var10000 = (var0 ? 1 : 0);
      if (var3 == 0) {
         if (!var0) {
            float var4;
            var10000 = (var4 = var1 - var2 * 1.15F) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
            if (var3 != 0) {
               return (var10000 != 0);
            }

            if (var10000 < 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static double A(double var0) {
      int var2 = p;
      double var10000 = var0;
      double var10001 = 3.0;
      if (var2 == 0) {
         if (var0 <= 3.0) {
            return 4.0 * var0;
         }

         var10000 = var0;
         if (var2 != 0) {
            return var0;
         }

         var10001 = 8.0;
      }

      return var10000 <= var10001 ? 12.0 + 2.0 * (var0 - 3.0) : 22.0 + var0 - 8.0;
   }

   public static float R(float var0, float var1, float var2, int var3) {
      float var4 = Math.clamp(var1 - var0 / (2.0F + var2 / 4.0F), var1 * 0.2F, 20.0F) / 25.0F;
      return var0 * (1.0F - Math.clamp(var4 - 0.15F * var3, 0.0F, 1.0F));
   }

   public static float A(
      double var0, float var2, double var3, boolean var5, boolean var6, int var7, boolean var8, int var9, float var10, float var11, int var12
   ) {
      int var13;
      float var14;
      int var10000;
      var14 = (float)(1.0 + var0) * (0.2F + 0.8F * var2 * var2);
      var13 = p;
      var10000 = (var5 ? 1 : 0);
      label29:
      if (var13 == 0) {
         if (var5 != false) {
            var10000 = (var6 ? 1 : 0);
            if (var13 != 0) {
               break label29;
            }

            if (var6 != false) {
               var14 += (float)(A(var3) + 0.5 * var7 * var3);
            }
         }

         var10000 = (var8 ? 1 : 0);
      }

      if (var13 == 0) {
         if (var10000 != 0) {
            var14 *= 1.5F;
         }

         var10000 = var9;
      }

      if (var10000 > 0) {
         var14 += var2 * (0.5F * var9 + 0.5F);
      }

      return R(var14, var10, var11, var12);
   }

   public static boolean J(boolean var0, boolean var1, boolean var2, double var3, double var5, boolean var7, boolean var8, boolean var9) {
      int var10 = p;
      byte var10000 = (byte)(var0 ? 1 : 0);
      if (var10 == 0) {
         if (var0 == false) {
            return false;
         }

         var10000 = (byte)(var1 ? 1 : 0);
      }

      if (var10 == 0) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = (byte)(var2 ? 1 : 0);
      }

      if (var10 == 0) {
         if (var10000 == 0) {
            return false;
         }

         double var11;
         var10000 = (byte)((var11 = var3 - var5) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1));
      }

      if (var10 == 0) {
         if (var10000 < 0) {
            return false;
         }

         var10000 = (byte)(var7 ? 1 : 0);
      }

      if (var10 != 0) {
         return (var10000 != 0);
      }

      if (var10000 != 0) {
         return true;
      }

      var10000 = (byte)(var8 ? 1 : 0);
      if (var10 == 0) {
         if (var8 == false) {
            return false;
         }

         var10000 = (byte)(var9 ? 1 : 0);
      }

      return (boolean)(var10 != 0 ? (var10000 != 0) : var10000 != 0);
   }

   public static double l(double var0, double var2, double var4) {
      int var6 = p;
      double var10000 = var2;
      if (var6 == 0) {
         if (Double.isNaN(var2)) {
            return var0;
         }

         var10000 = Math.max(0.0, Math.min(var0, var2 - var4));
      }

      return var10000;
   }

   public static boolean J(boolean var0, boolean var1, float var2, float var3, int var4, boolean var5) {
      int var6;
      int var8;
      label61: {
         label64: {
            var6 = p;
            float var10000 = var2;
            if (var6 == 0) {
               if (!(var2 <= 0.9F)) {
                  break label64;
               }

               var10000 = var3;
            }

            float var10;
            var8 = (var10 = var10000 - 0.9F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
            if (var6 != 0) {
               break label61;
            }

            if (var8 > 0) {
               var8 = 1;
               break label61;
            }
         }

         var8 = 0;
      }

      int var7 = var8;
      byte var9 = (byte)(var0 ? 1 : 0);
      if (var6 == 0) {
         if (var0 == false) {
            return false;
         }

         var9 = (byte)(var1 ? 1 : 0);
      }

      if (var6 != 0) {
         return (var9 != 0);
      } else if (var9 != 0) {
         return true;
      } else if (var6 != 0) {
         return (var7 != 0);
      } else if (var7 != 0) {
         return true;
      } else if (var6 != 0) {
         return (var4 != 0);
      } else if (var4 > 0) {
         return true;
      } else {
         return var6 != 0 ? var5 : var5;
      }
   }

   public static com.larpclient.loader.features.q2.f.o x(String var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      int var5 = p;
      boolean var10000 = var1;
      if (var5 == 0) {
         if (!var1) {
            return com.larpclient.loader.features.q2.f.o.O;
         }

         var10000 = var2;
      }

      if (var5 == 0) {
         if (var10000) {
            return com.larpclient.loader.features.q2.f.o.O;
         }

         var10000 = var3;
      }

      if (var5 == 0) {
         if (!var10000) {
            return com.larpclient.loader.features.q2.f.o.O;
         }

         var10000 = var4;
      }

      if (var5 == 0) {
         if (!var10000) {
            return com.larpclient.loader.features.q2.f.o.K;
         }

         String var6 = "Off";
         if (var5 != 0) {
            return var6.equals(var0) ? com.larpclient.loader.features.q2.f.o.m : com.larpclient.loader.features.q2.f.o.s;
         }

         var10000 = var6.equals(var0);
      }

      if (var10000) {
         return com.larpclient.loader.features.q2.f.o.K;
      } else {
         return "Next Tick".equals(var0) ? com.larpclient.loader.features.q2.f.o.m : com.larpclient.loader.features.q2.f.o.s;
      }
   }

   public static String F(
      boolean var0,
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      double var7,
      double var9,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14
   ) {
      int var15 = p;
      int var10000 = (var0 ? 1 : 0);
      if (var15 == 0) {
         if (var0 != false) {
            return "another action this tick";
         }

         var10000 = (var1 ? 1 : 0);
      }

      if (var15 == 0) {
         if (var10000 != 0) {
            return "your own click this tick";
         }

         var10000 = (var2 ? 1 : 0);
      }

      if (var15 == 0) {
         if (var10000 != 0) {
            return "an item use this tick";
         }

         var10000 = (var3 ? 1 : 0);
      }

      if (var15 == 0) {
         if (var10000 != 0) {
            return "another rotation owner";
         }

         var10000 = (var4 ? 1 : 0);
      }

      if (var15 == 0) {
         if (var10000 == 0) {
            return "busy hands";
         }

         var10000 = (var5 ? 1 : 0);
      }

      if (var15 == 0) {
         if (var10000 == 0) {
            return "not falling";
         }

         var10000 = (var6 ? 1 : 0);
      }

      if (var15 == 0) {
         if (var10000 == 0) {
            return "fall of 1.5 blocks not reached";
         }

         double var16;
         var10000 = (var16 = var7 - var9) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      }

      if (var15 == 0) {
         if (var10000 < 0) {
            return String.format(Locale.ROOT, "fall %.1f under Min Fall %.1f", var7, var9);
         }

         var10000 = (var11 ? 1 : 0);
      }

      if (var15 == 0) {
         if (var10000 != 0) {
            return "smash already landed this fall";
         }

         var10000 = (var12 ? 1 : 0);
      }

      if (var15 == 0) {
         if (var10000 != 0) {
            return "waiting for the server to confirm the last smash";
         }

         var10000 = (var13 ? 1 : 0);
      }

      if (var15 == 0) {
         if (var10000 == 0) {
            return "no usable mace";
         }

         var10000 = (var14 ? 1 : 0);
      }

      return var10000 == 0 ? "facing not on the target yet" : null;
   }

   public static boolean z(double var0, double var2, int var4, int var5) {
      int var6 = p;
      double var7;
      int var10000 = (var7 = var0 - -0.3) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      if (var6 == 0) {
         if (var10000 < 0) {
            double var8;
            var10000 = (var8 = var2 - -0.1) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
            if (var6 != 0) {
               return (var10000 != 0);
            }

            if (var10000 > 0) {
               return true;
            }
         }

         var10000 = var5;
      }

      return (boolean)(var6 != 0 ? (var10000 != 0) : var10000 > var4);
   }

   public static int h(int var0) {
      return Math.max(0, var0) + 3;
   }

   public static double B(double var0, boolean var2, double var3, int var5, double var6) {
      int var8 = p;
      byte var10000 = (byte)(var2 ? 1 : 0);
      if (var8 == 0) {
         if (var2 == false) {
            return var0;
         }

         if (var8 != 0) {
            return var3;
         }

         double var10;
         var10000 = (byte)((var10 = var3 - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1));
      }

      return var10000 <= 0 ? var0 : Math.max(var0, Math.min(16.0, var6 + var3 * (Math.max(0, var5) + 1)));
   }

   public static double w(double var0, double var2, double var4) {
      int var10000 = p;
      double var7 = Math.max(0.0, var2 - (var4 + 1.8));
      int var6 = var10000;
      double var9 = var0;
      if (var6 == 0) {
         label20:
         if (!(var0 <= 0.0)) {
            double var10 = var7;
            if (var6 == 0) {
               if (var7 >= var0) {
                  break label20;
               }

               var10 = Math.sqrt(var0 * var0 - var7 * var7) + 0.3;
            }

            return var10;
         }

         var9 = 0.0;
      }

      return var9;
   }

   public static boolean V(boolean var0, double var1, Vec3 var3, Vec3 var4, AABB var5, Vec3 var6, float var7, Vec3 var8, BiPredicate<Vec3, Vec3> var9) {
      double var11 = var1 - 0.35;
      int var10 = p;
      int var10000 = (var0 ? 1 : 0);
      if (var10 == 0) {
         if (var0) {
            double var16;
            var10000 = (var16 = var11 - 0.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
            if (var10 != 0) {
               return (var10000 != 0);
            }

            if (var10000 > 0) {
               Vec3 var13 = var3.add(var4);
               AABB var14 = var5.move(var6).inflate(var7);
               AABB var15 = var14;
               if (var10 == 0) {
                  if (var14.contains(var13)) {
                     return true;
                  }

                  var15 = var14;
               }

               return var15.clip(var13, var13.add(var8.scale(var11))).filter(var2 -> var9.test(var13, var2)).isPresent();
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private f() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class i { public i(Object... args) {} 
    public static boolean mace(Object... args) { return false; }

    public static int breaksNextUse(Object... args) { return 0; }

    public static int breach(Object... args) { return 0; }

    public static int windBurst(Object... args) { return 0; }

    public static boolean damage(Object... args) { return false; }

    public static int slot(Object... args) { return 0; }
}

   public enum o { K, O, m, s }
}
