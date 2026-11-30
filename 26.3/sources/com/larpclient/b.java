package com.larpclient;

import com.larpclient.module.Module;
import java.util.List;

public final class b {
   public static final int F = 2;
   public static final int x = 4;
   public static final int G = 8;
   public static final int X = 18;
   public static final int T = 8;
   public static final int v = 20;
   public static final int E = 10;
   public static final int q = -15855338;
   public static final int K = -14999769;
   public static final int p = 1248;
   public static final int Y = 1008;
   private final int[][] f;
   private final int[] d;
   private final int[] V;
   private final int[] n;

   public b() {
      boolean var10000 = r0.R;
      super();
      this.n = new int[1257984];
      b(this.n);
      boolean var1 = var10000;
      int var2 = Q(1248, 1008);
      this.f = new int[var2][];
      this.d = new int[var2];
      this.V = new int[var2];
      int var3 = 0;

      while (var3 < var2) {
         this.d[var3] = 1248 >> var3;
         this.V[var3] = 1008 >> var3;
         this.f[var3] = new int[this.d[var3] * this.V[var3]];
         var3++;
         if (var1) {
            break;
         }
      }
   }

   public static int Q(int var0, int var1) {
      return 32 - Integer.numberOfLeadingZeros(Math.max(1, Math.min(var0, var1)));
   }

   public int B() {
      return this.f.length;
   }

   public int W(int var1) {
      return this.d[var1];
   }

   public int O(int var1) {
      return this.V[var1];
   }

   public int[] r(int var1) {
      return this.f[var1];
   }

   public static int q(int var0) {
      return 2 * (8 + var0 * 8);
   }

   public static int B(int var0) {
      return 2 * (28 + var0 * 18) - 2;
   }

   public void S(r0.d var1, String var2, String var3, int var4, gh var5) {
      int[] var7 = this.f[0];
      System.arraycopy(this.n, 0, var7, 0, var7.length);
      int var8 = 20;
      boolean var6 = r0.R;

      label98: {
         int[] var10000;
         gh var10001;
         ko var10002;
         int var10003;
         int var10004;
         label102: {
            while (true) {
               if (var8 < 1228) {
                  if (var6) {
                     break;
                  }

                  int var9 = 38;

                  label91: {
                     while (var9 < 40) {
                        var7[var9 * 1248 + var8] = -14999769;
                        if (var6) {
                           break label91;
                        }

                        var9++;
                        if (var6) {
                           break;
                        }
                     }

                     var8++;
                  }

                  if (!var6) {
                     continue;
                  }
               }

               var8 = 4;
               var10000 = var7;
               var10001 = var5;
               var10002 = ko.A(var2, -8616812);
               var10003 = 1248;
               var10004 = var2.length();
               if (var6) {
                  break label102;
               }

               X(var7, var5, var10002, (1248 - var10004 * 8 * 2) / 2, var8, var4);
               break;
            }

            if (var3 == null) {
               break label98;
            }

            var10000 = var7;
            var10001 = var5;
            var10002 = ko.A(var3, -8616812);
            var10003 = 1232 - var3.length() * 8 * 2;
            var10004 = var8;
         }

         X(var10000, var10001, var10002, var10003, var10004, var4);
      }

      List var14 = var1.rows();
      int var10 = 0;

      label70:
      while (true) {
         int var15 = var10;

         label67:
         while (var15 < var14.size()) {
            if (var6) {
               break label70;
            }

            ko var11 = (ko)var14.get(var10);
            int var12 = B(var10);
            int var13 = 0;

            while (var13 < Math.min(var11.Q(), 76)) {
               var15 = var11.J(var13);
               if (var6) {
                  continue label67;
               }

               if (var15 >>> 24 != 0) {
                  G(var7, q(var13), var12, 16, 36, var11.J(var13));
               }

               var13++;
               if (var6) {
                  break;
               }
            }

            X(var7, var5, var11, q(0), var12 + 2, var4);
            var10++;
            if (!var6) {
               continue label70;
            }
            break;
         }

         var10 = 1;
         break;
      }

      while (var10 < this.f.length) {
         D(this.f[var10 - 1], this.d[var10 - 1], this.V[var10 - 1], this.f[var10], this.d[var10], this.V[var10]);
         var10++;
         if (var6) {
            break;
         }
      }

      if (Module.Z) {
         r0.R = !var6;
      }
   }

   private static void b(int[] var0) {
      double var17 = 0;
      double var21 = 0;
      double var19 = 0;

      double var18 = 0;
      double var20 = 0;
      double var2 = 20.0;
      int var4 = 0;
      boolean var1 = r0.R;

      label87:
      while (true) {
         int var10000 = var4;

         label85:
         while (var10000 < 1008) {
            label92: {
               double var5 = var4 + 0.5;
               double var16 = var5;
               if (!var1) {
                  if (var5 < var2) {
                     var17 = var2 - var5;
                     break label92;
                  }

                  var16 = var5;
               }

               double var10001 = 1008.0;
               if (!var1) {
                  if (!(var16 > 1008.0 - var2)) {
                     var17 = 0.0;
                     break label92;
                  }

                  var16 = var5;
                  var10001 = 1008.0 - var2;
               }

               var17 = var16 - var10001;
            }

            double var7 = var17;
            int var9 = 0;

            while (var9 < 1248) {
               var10000 = var9;
               if (var1) {
                  continue label85;
               }

               label67: {
                  double var23;
                  double var10002;
                  label94: {
                     double var10 = var9 + 0.5;
                     var18 = var10;
                     var23 = var2;
                     if (!var1) {
                        if (var10 < var2) {
                           var19 = var2 - var10;
                           break label67;
                        }

                        var18 = var10;
                        var23 = 1248.0;
                        var10002 = var2;
                        if (var1) {
                           break label94;
                        }

                        var23 = 1248.0 - var2;
                     }

                     if (!(var18 > var23)) {
                        var19 = 0.0;
                        break label67;
                     }

                     var18 = var10;
                     var23 = 1248.0;
                     var10002 = var2;
                  }

                  var19 = var18 - (var23 - var10002);
               }

               label55: {
                  double var12 = var19;
                  var20 = var12;
                  label54:
                  if (!var1) {
                     if (var12 == 0.0) {
                        var20 = var7;
                        if (var1) {
                           break label54;
                        }

                        if (var7 == 0.0) {
                           var21 = 1.0;
                           break label55;
                        }
                     }

                     var20 = var2 - Math.hypot(var12, var7) + 0.5;
                  }

                  var21 = Math.clamp(var20, 0.0, 1.0);
               }

               double var14 = var21;
               var0[var4 * 1248 + var9] = (int)Math.round(var14 * 255.0) << 24 | 921878;
               var9++;
               if (var1) {
                  break;
               }
            }

            var4++;
            if (var1) {
               return;
            }
            continue label87;
         }

         return;
      }
   }

   private static void G(int[] var0, int var1, int var2, int var3, int var4, int var5) {
      boolean var10000 = r0.R;
      int var7 = Math.max(0, var2);
      boolean var6 = var10000;

      while (var7 < Math.min(1008, var2 + var4)) {
         int var8 = Math.max(0, var1);

         while (true) {
            if (var8 < Math.min(1248, var1 + var3)) {
               var0[var7 * 1248 + var8] = var5;
               if (var6) {
                  break;
               }

               var8++;
               if (!var6) {
                  continue;
               }
            }

            var7++;
            break;
         }

         if (var6) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void X(int[] var0, gh var1, ko var2, int var3, int var4, int var5) {
      ko var13 = null;
      int var7 = 0;
      boolean var6 = r0.R;

      while (var7 < var2.Q()) {
         label77: {
            label76: {
               char var8 = var2.W(var7);
               int var10000 = var8;
               if (!var6) {
                  if (var8 == ' ') {
                     break label76;
                  }

                  var10000 = (com.larpclient.DecompiledValues.integer(var1.a(var8)));
               }

               label75:
               while (true) {
                  label59: {
                     label87: {
                        if (!var6) {
                           if (var10000 == 0) {
                              var8 = '?';
                           }

                           var13 = var2;
                           if (var6) {
                              break label87;
                           }

                           var10000 = var2.q(var7);
                        }

                        if (var10000 == 1) {
                           var10000 = var5 | 0xFF000000;
                           break label59;
                        }

                        var13 = var2;
                     }

                     var10000 = var13.q(var7);
                  }

                  int var9 = var10000;
                  int var10 = var3 + var7 * 8 * 2;
                  int var11 = 0;

                  while (true) {
                     if (var11 >= 16) {
                        break label75;
                     }

                     if (var6) {
                        break label77;
                     }

                     int var12 = 0;

                     while (var12 < 8) {
                        if (var6) {
                           var10000 = (com.larpclient.DecompiledValues.integer(var1.a(var8)));
                           continue label75;
                        }

                        if (var1.u(var8, var12, var11)) {
                           G(var0, var10 + var12 * 2, var4 + var11 * 2, 2, 2, var9);
                        }

                        var12++;
                        if (var6) {
                           break;
                        }
                     }

                     var11++;
                     if (var6) {
                        break label75;
                     }
                  }
               }
            }

            var7++;
         }

         if (var6) {
            break;
         }
      }
   }

   static void D(int[] var0, int var1, int var2, int[] var3, int var4, int var5) {
      int var10000 = 0;
      int var7 = 0;
      boolean var6 = r0.R;

      while (var7 < var5) {
         int var8 = 0;

         while (true) {
            if (var8 < var4) {
               long var9 = 0L;
               long var11 = 0L;
               if (var6) {
                  break;
               }

               long var13 = 0L;
               long var15 = 0L;
               long var17 = 0L;
               long var19 = 0L;
               long var21 = 0L;
               int var23 = 0;

               long var34;
               label84: {
                  label98: {
                     while (true) {
                        if (var23 < 2) {
                           var10000 = 0;
                           if (var6) {
                              break;
                           }

                           int var24 = 0;

                           label77: {
                              while (var24 < 2) {
                                 int var25 = var0[Math.min(var2 - 1, var7 * 2 + var23) * var1 + Math.min(var1 - 1, var8 * 2 + var24)];
                                 int var26 = var25 >>> 24;
                                 int var27 = var25 >> 16 & 0xFF;
                                 int var28 = var25 >> 8 & 0xFF;
                                 int var29 = var25 & 0xFF;
                                 var9 += var26;
                                 var11 += (long)var27 * var26;
                                 var13 += (long)var28 * var26;
                                 if (var6) {
                                    break label77;
                                 }

                                 var15 += (long)var29 * var26;
                                 var17 += var27;
                                 var19 += var28;
                                 var21 += var29;
                                 var24++;
                                 if (var6) {
                                    break;
                                 }
                              }

                              var23++;
                           }

                           if (!var6) {
                              continue;
                           }
                        }

                        var34 = var9;
                        if (var6) {
                           break label98;
                        }

                        long var39;
                        var10000 = (var39 = var9 - 0L) == 0L ? 0 : (var39 < 0L ? -1 : 1);
                        break;
                     }

                     if ((var10000 == 0)) {
                        var34 = (var17 + 2L) / 4L;
                        break label84;
                     }

                     var34 = var11 + var9 / 2L;
                  }

                  var34 /= var9;
               }

               label57: {
                  var23 = (int)var34;
                  var34 = var9;
                  if (!var6) {
                     if (var9 == 0L) {
                        var34 = (var19 + 2L) / 4L;
                        break label57;
                     }

                     var34 = var13 + var9 / 2L;
                  }

                  var34 /= var9;
               }

               int var31;
               label51: {
                  var31 = (int)var34;
                  var34 = var9;
                  if (!var6) {
                     if (var9 == 0L) {
                        var34 = (var21 + 2L) / 4L;
                        break label51;
                     }

                     var34 = var15 + var9 / 2L;
                  }

                  var34 /= var9;
               }

               int var32 = (int)var34;
               var3[var7 * var4 + var8] = (int)((var9 + 2L) / 4L) << 24 | var23 << 16 | var31 << 8 | var32;
               var8++;
               if (!var6) {
                  continue;
               }
            }

            var7++;
            break;
         }

         if (var6) {
            break;
         }
      }
   }
}
