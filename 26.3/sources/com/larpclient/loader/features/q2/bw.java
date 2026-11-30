package com.larpclient.loader.features.q2;

import com.larpclient.loader.features.q2.bw.e;
import com.larpclient.loader.features.q2.bw.h.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public final class bw {
   private static final long Y = 511L;
   private static final long w = 68719476735L;
   public static int W;

   public static int a(int var0) {
      int var1;
      int var10000;
      var1 = f.p;
      var10000 = var0;
      label39:
      if (var1 == 0) {
         if (var0 >= 9) {
            var10000 = var0;
            if (var1 != 0) {
               break label39;
            }

            if (var0 < 36) {
               return var0;
            }
         }

         var10000 = var0;
      }

      label32:
      if (var1 == 0) {
         if (var10000 >= 36) {
            var10000 = var0;
            if (var1 != 0) {
               break label32;
            }

            if (var0 < 45) {
               return var0 - 36;
            }
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         var10000 = var10000 == 45 ? 40 : -1;
      }

      return var10000;
   }

   public static boolean S(boolean var0, boolean var1, boolean var2, double var3, double var5, boolean var7, double var8) {
      int var10 = f.p;
      int var10000 = (var0 ? 1 : 0);
      if (var10 == 0) {
         if (var0 != false) {
            return false;
         }

         var10000 = (var2 ? 1 : 0);
      }

      if (var10 != 0) {
         return (var10000 != 0);
      }

      if (var10000 != 0) {
         return true;
      }

      if (var10 != 0) {
         return (boolean)var1;
      }

      if (var1 != false) {
         return true;
      }

      double var11;
      var10000 = (var11 = var3 + (var7 ? var5 : 0.0) - var8) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      return (boolean)(var10 != 0 ? (var10000 != 0) : var10000 <= 0);
   }

   public static e I(long var0, int var2, boolean var3, boolean var4, boolean var5, int var6) {
      long var16 = 0;
      int var7;
      long var8;
      long var10;
      int var10000;
      var0 &= 68719476735L;
      var7 = f.p;
      var8 = var0 & 511L;
      var10 = var0 & -512L;
      var10000 = var2 & 511;
      label93:
      if (var7 == 0) {
         var2 = var10000;
         if (var3 != false) {
            var10000 = (var4 ? 1 : 0);
            if (var7 != 0) {
               break label93;
            }

            if (var4 != false) {
               long var18;
               var10000 = (var18 = var8 - 0L) == 0L ? 0 : (var18 < 0L ? -1 : 1);
               if (var7 != 0) {
                  break label93;
               }

               if (var10000 != 0) {
                  return new e(Long.numberOfTrailingZeros(var8), 40, true);
               }
            }
         }

         var10000 = (var3 ? 1 : 0);
      }

      label83:
      if (var7 == 0) {
         if (var10000 != 0) {
            long var19;
            var10000 = (var19 = var0 - 0L) == 0L ? 0 : (var19 < 0L ? -1 : 1);
            if (var7 != 0) {
               break label83;
            }

            if (var10000 != 0) {
               long var14 = var10;
               if (var7 == 0) {
                  var14 = var10 != 0L ? var10 : var0;
               }

               int var12 = Long.numberOfTrailingZeros(var14);
               var10000 = (var4 ? 1 : 0);
               if (var7 == 0) {
                  if (var4 == false) {
                     return new e(var12, 40, true);
                  }

                  var10000 = var2;
               }

               if (var10000 != 0) {
                  return new e(var12, Integer.numberOfTrailingZeros(var2), false);
               }

               return new e(var12, 40, true);
            }
         }

         var10000 = (var3 ? 1 : 0);
      }

      if (var7 == 0) {
         if (var10000 != 0) {
            return null;
         }

         var10000 = (var5 ? 1 : 0);
      }

      label98: {
         if (var7 == 0) {
            if (var10000 == 0) {
               return null;
            }

            var16 = var8;
            if (var7 != 0) {
               break label98;
            }

            var10000 = Long.bitCount(var8);
         }

         if (var10000 >= Math.clamp(var6, 1, 9)) {
            return null;
         }

         var16 = var10;
      }

      long var20;
      var10000 = (var20 = var16 - 0L) == 0L ? 0 : (var20 < 0L ? -1 : 1);
      if (var7 == 0) {
         if (var10000 == 0) {
            return null;
         }

         var10000 = var2;
      }

      return var10000 != 0 ? new e(Long.numberOfTrailingZeros(var10), Integer.numberOfTrailingZeros(var2), false) : null;
   }

   public static e L(e var0, int var1, boolean var2, boolean var3) {
      var1 &= 511;
      int var4 = f.p;
      e var10000 = var0;
      if (var4 == 0) {
         if (var0 != null) {
            if (var4 != 0) {
               return var0;
            }

            if (var0.equips()) {
               if (var4 != 0) {
                  return var0;
               }

               label34:
               if ((var0.source() ? 1 : 0) >= 9) {
                  int var6 = var1;
                  if (var4 == 0) {
                     if (var1 == 0) {
                        break label34;
                     }

                     var6 = (var2 ? 1 : 0);
                  }

                  if (var4 == 0) {
                     if (var6 == 0) {
                        break label34;
                     }

                     var6 = (var3 ? 1 : 0);
                  }

                  if (var6 == 0) {
                     return new e(Integer.numberOfTrailingZeros(var1), 40, true);
                  }
               }
            }
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static boolean f(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return bi.E(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int A(int var0, int var1, double var2) {
      int var4 = Math.max(0, Math.min(var0, var1));
      int var5 = Math.max(0, Math.max(var0, var1));
      return var4 + (int)Math.floor(Math.clamp(var2, 0.0, 0.999999) * (var5 - var4 + 1));
   }

   private bw() {
   }

   public static final class c {
      public static final long J = 1000L;
      public static final long A = 4000L;
      public static final int d = 6;
      private bw.c.m O = bw.c.m.P;
      private long z;
      private long P;
      private int X;
      private boolean C;

      public void J(long var1, boolean var3) {
         this.O = bw.c.m.U;
         this.z = this.P = var1;
         this.X = 0;
         this.C = var3;
      }

      public bw.c.m l() {
         return this.O;
      }

      public boolean W() {
         return this.O != bw.c.m.P;
      }

      public int x() {
         return this.X;
      }

      public boolean t() {
         return this.C;
      }

      public boolean z(long var1, boolean var3, int var4) {
         int var5 = f.p;
         if (this.O == bw.c.m.U) {
            boolean var10000 = var3;
            if (var5 == 0) {
               if (!var3) {
                  return false;
               }

               this.O = bw.c.m.h;
               this.P = var1 + Math.max(0, var4);
               var10000 = true;
            }

            return var10000;
         } else {
            return false;
         }
      }

      public boolean C(long var1, boolean var3) {
         int var4 = f.p;
         if (this.O == bw.c.m.h) {
            int var10000 = (var3 ? 1 : 0);
            if (var4 == 0) {
               if (var3 == false) {
                  return false;
               }

               long var5;
               var10000 = (var5 = var1 - this.P) == 0L ? 0 : (var5 < 0L ? -1 : 1);
            }

            if (var4 == 0) {
               if (var10000 < 0) {
                  return false;
               }

               var10000 = this.X;
            }

            if (var4 != 0) {
               return (var10000 != 0);
            }

            if (var10000 < 6) {
               return true;
            }
         }

         return false;
      }

      public boolean Q() {
         int var1 = f.p;
         bw.c var10000 = this;
         if (var1 == 0) {
            if (this.O != bw.c.m.h) {
               return false;
            }

            var10000 = this;
         }

         return (boolean)(var1 != 0 ? (var10000.X != 0) : var10000.X >= 6);
      }

      public void z(long var1, int var3) {
         this.X++;
         this.P = var1 + Math.max(0, var3);
      }

      public boolean F(long var1, int var3) {
         bw.c var10000;
         int var4 = f.p;
         var10000 = this;
         label17:
         if (var4 == 0) {
            if (this.X > 0) {
               var10000 = this;
               if (var4 != 0) {
                  break label17;
               }

               if (this.C) {
                  this.O = bw.c.m.Y;
                  this.P = var1 + Math.max(0, var3);
                  return true;
               }
            }

            var10000 = this;
         }

         var10000.O = bw.c.m.P;
         return false;
      }

      public boolean l(long var1, boolean var3) {
         int var4 = f.p;
         if (this.O == bw.c.m.Y) {
            byte var10000 = (byte)(var3 ? 1 : 0);
            if (var4 == 0) {
               if (var3 == false) {
                  return false;
               }

               long var5;
               var10000 = (byte)((var5 = var1 - this.P) == 0L ? 0 : (var5 < 0L ? -1 : 1));
            }

            if (var4 != 0) {
               return (var10000 != 0);
            }

            if (var10000 >= 0) {
               return true;
            }
         }

         return false;
      }

      public boolean Z(long var1) {
         int var3 = f.p;
         if (this.W()) {
            long var10000 = var1;
            long var10001 = this.z;
            if (var3 == 0) {
               var10000 = var1 - this.z;
               var10001 = this.O == bw.c.m.U ? 1000L : 4000L;
            }

            long var5;
            int var4 = (var5 = var10000 - var10001) == 0L ? 0 : (var5 < 0L ? -1 : 1);
            if (var3 != 0) {
               return (var4 != 0);
            }

            if (var4 > 0) {
               return true;
            }
         }

         return false;
      }

      public void i() {
         this.O = bw.c.m.P;
         this.X = 0;
         this.C = false;
      }

      public enum m {
      P(),
      U(),
      h(),
      Y();

         // $VF: Irreducible bytecode was duplicated to produce valid code
         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         
      }
   }

   public static final class h {
      public static final long m = 750L;
      public static final long I = 5000L;
      public static final int y = 3;
      public static final int t = 12;
      private final ArrayList<com.larpclient.loader.features.q2.bw.h.f> l = new ArrayList<>();
      private int i;
      private int b;
      private final long[] w = new long[6];
      private int A;

      public void Q(int var1) {
         this.i = Math.clamp(var1, 0, 30000);
         this.U();
      }

      public int d() {
         return this.b;
      }

      private void U() {
         long var2 = 0L;
         long[] var4 = this.w;
         int var5 = var4.length;
         int var1 = com.larpclient.loader.features.q2.f.p;
         int var6 = 0;

         while (true) {
            if (var6 < var5) {
               long var7 = var4[var6];
               if (var1 != 0) {
                  break;
               }

               var2 = Math.max(var2, var7);
               var6++;
               if (var1 == 0) {
                  continue;
               }
            }

            this.b = (int)Math.min(30000L, Math.max(this.i, var2));
            break;
         }
      }

      private void x(long var1) {
         this.w[this.A] = Math.max(0L, var1);
         this.A = (this.A + 1) % this.w.length;
         this.U();
      }

      public long j() {
         return Math.clamp(2L * this.b + 250L, 750L, 2500L);
      }

      public long M() {
         return Math.min(5000L, 2L * this.b + 150L);
      }

      public int G() {
         return 3 + this.b / 1000;
      }

      public long L() {
         return Math.max(5000L, 3L * this.b + 1000L);
      }

      public void I(long var1, int var3, int var4, boolean var5) {
         this.e(new com.larpclient.loader.features.q2.bw.h.f(((com.larpclient.loader.features.q2.bw.h.m)null).t, true, var5, var3, var4, var1, var1));
      }

      public void h(long var1, int var3) {
         this.e(new com.larpclient.loader.features.q2.bw.h.f(((com.larpclient.loader.features.q2.bw.h.m)null).J, true, true, var3, 40, var1, -1L));
      }

      public boolean n(long var1, int var3) {
      com.larpclient.loader.features.q2.bw.h.f var7 = null;
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var5 = this.l.iterator();
         int var4 = var10000;

         label42: {
            while (true) {
               if (var5.hasNext()) {
                  com.larpclient.loader.features.q2.bw.h.f var6 = (com.larpclient.loader.features.q2.bw.h.f)var5.next();
                  if (var4 != 0) {
                     break;
                  }

                  label47: {
                     var7 = var6;
                     if (var4 == 0) {
                        if (var6.R != ((com.larpclient.loader.features.q2.bw.h.m)null).J) {
                           break label47;
                        }

                        var7 = var6;
                     }

                     if (var4 == 0) {
                        if (!var7.Z) {
                           break label47;
                        }

                        var7 = var6;
                     }

                     if (var4 != 0) {
                        break label42;
                     }

                     if (!var7.h()) {
                        var7 = var6;
                        break label42;
                     }
                  }

                  if (var4 == 0) {
                     continue;
                  }
               }

               this.e(new com.larpclient.loader.features.q2.bw.h.f(((com.larpclient.loader.features.q2.bw.h.m)null).J, false, true, var3, 40, var1, var1));
               break;
            }

            return false;
         }

         var7.t = var1;
         return true;
      }

      public boolean f() {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var2 = this.l.iterator();
         int var1 = var10000;

         while (var2.hasNext()) {
            label45: {
               com.larpclient.loader.features.q2.bw.h.f var3 = (com.larpclient.loader.features.q2.bw.h.f)var2.next();
               com.larpclient.loader.features.q2.bw.h.f var4 = var3;
               if (var1 == 0) {
                  if (var3.R != ((com.larpclient.loader.features.q2.bw.h.m)null).J) {
                     break label45;
                  }

                  var4 = var3;
               }

               if (var1 == 0) {
                  if (!var4.Z) {
                     break label45;
                  }

                  var4 = var3;
               }

               boolean var5 = var4.h();
               if (var1 != 0) {
                  return var5;
               }

               if (!var5) {
                  return true;
               }
            }

            if (var1 != 0) {
               break;
            }
         }

         return false;
      }

      public com.larpclient.loader.features.q2.bw.h.i h(long var1) {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var4 = this.l.iterator();
         int var3 = var10000;

         while (var4.hasNext()) {
            label37: {
               com.larpclient.loader.features.q2.bw.h.f var5 = (com.larpclient.loader.features.q2.bw.h.f)var4.next();
               com.larpclient.loader.features.q2.bw.h.f var6 = var5;
               if (var3 == 0) {
                  if (var5.R != ((com.larpclient.loader.features.q2.bw.h.m)null).J) {
                     break label37;
                  }

                  var6 = var5;
               }

               if (var3 == 0) {
                  if (!var6.Z) {
                     break label37;
                  }

                  var6 = var5;
               }

               if (!var6.h()) {
                  var4.remove();
                  return new com.larpclient.loader.features.q2.bw.h.i(((com.larpclient.loader.features.q2.bw.h.m)null).J, true, var5.j, 40, ((com.larpclient.loader.features.q2.bw.h.q)null).I, var1 - var5.U);
               }
            }

            if (var3 != 0) {
               break;
            }
         }

         return null;
      }

      public boolean c(long var1, int var3) {
      long var12 = 0;
      long var13 = 0;
         int var10000 = com.larpclient.loader.features.q2.f.p;
         long var5 = -1L;
         Iterator var7 = this.l.iterator();
         int var4 = var10000;

         long var10001;
         label96: {
            label95: {
               while (true) {
                  if (var7.hasNext()) {
                     com.larpclient.loader.features.q2.bw.h.f var8 = (com.larpclient.loader.features.q2.bw.h.f)var7.next();
                     if (var4 != 0) {
                        break;
                     }

                     label102: {
                        com.larpclient.loader.features.q2.bw.h.f var9 = var8;
                        if (var4 == 0) {
                           if (!var8.h()) {
                              break label102;
                           }

                           var9 = var8;
                        }

                        label81:
                        if (var4 == 0) {
                           if (var9.j != var3) {
                              var9 = var8;
                              if (var4 != 0) {
                                 break label81;
                              }

                              if (var8.x != var3) {
                                 break label102;
                              }
                           }

                           var9 = var8;
                        }

                        long var10 = var9.Y;
                        if (var4 == 0) {
                           if (var9.Y < 0L) {
                              label68: {
                                 var8.Y = var1;
                                 long var11 = var5;
                                 if (var4 == 0) {
                                    if (var5 < 0L) {
                                       var12 = var1 - var8.t;
                                       break label68;
                                    }

                                    var11 = var5;
                                 }

                                 var12 = Math.min(var11, var1 - var8.t);
                              }

                              var5 = var12;
                              if (var4 == 0) {
                                 break label102;
                              }
                           }

                           var10 = var5;
                        }

                        if (var4 == 0) {
                           if (var10 >= 0L) {
                              break label102;
                           }

                           var10 = Long.MAX_VALUE;
                        }

                        var5 = var10;
                     }

                     if (var4 == 0) {
                        continue;
                     }
                  }

                  var13 = var5;
                  var10001 = 0L;
                  if (var4 != 0) {
                     break label96;
                  }

                  if (var5 >= 0L) {
                     var13 = var5;
                     if (var4 != 0) {
                        break label95;
                     }

                     if (var5 != Long.MAX_VALUE) {
                        this.x(var5);
                     }
                  }
                  break;
               }

               var13 = var5;
            }

            var10001 = 0L;
         }

         long var15;
         var10000 = (var15 = var13 - var10001) == 0L ? 0 : (var15 < 0L ? -1 : 1);
         if (var4 == 0) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         return (var10000 != 0);
      }

      public boolean X(long var1) {
      com.larpclient.loader.features.q2.bw.h.f var6 = null;
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var4 = this.l.iterator();
         int var3 = var10000;

         com.larpclient.loader.features.q2.bw.h.f var5;
         label40: {
            while (var4.hasNext()) {
               label45: {
                  var5 = (com.larpclient.loader.features.q2.bw.h.f)var4.next();
                  var6 = var5;
                  if (var3 == 0) {
                     if (var5.R != ((com.larpclient.loader.features.q2.bw.h.m)null).t) {
                        break label45;
                     }

                     var6 = var5;
                  }

                  if (var3 == 0) {
                     if (!var6.h()) {
                        break label45;
                     }

                     var6 = var5;
                  }

                  if (var3 != 0) {
                     break label40;
                  }

                  if (!var6.O) {
                     var6 = var5;
                     break label40;
                  }
               }

               if (var3 != 0) {
                  break;
               }
            }

            return false;
         }

         var6.O = true;
         this.x(var1 - var5.t);
         return true;
      }

      public void W() {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var2 = this.l.iterator();
         int var1 = var10000;

         while (var2.hasNext()) {
            label35: {
               com.larpclient.loader.features.q2.bw.h.f var3 = (com.larpclient.loader.features.q2.bw.h.f)var2.next();
               com.larpclient.loader.features.q2.bw.h.f var4 = var3;
               if (var1 == 0) {
                  if (!var3.h()) {
                     break label35;
                  }

                  var4 = var3;
               }

               if (var1 == 0) {
                  if (var4.R != ((com.larpclient.loader.features.q2.bw.h.m)null).J) {
                     break label35;
                  }

                  var4 = var3;
               }

               var4.D = true;
            }

            if (var1 != 0) {
               break;
            }
         }
      }

      public void C() {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var2 = this.l.iterator();
         int var1 = var10000;

         while (var2.hasNext()) {
            label19: {
               com.larpclient.loader.features.q2.bw.h.f var3 = (com.larpclient.loader.features.q2.bw.h.f)var2.next();
               com.larpclient.loader.features.q2.bw.h.f var4 = var3;
               if (var1 == 0) {
                  if (!var3.h()) {
                     break label19;
                  }

                  var4 = var3;
               }

               var4.G++;
            }

            if (var1 != 0) {
               break;
            }
         }
      }

      public List<com.larpclient.loader.features.q2.bw.h.i> l(long var1, bw.h.a var3) {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         ArrayList var5 = new ArrayList(2);
         int var4 = var10000;
         Iterator var6 = this.l.iterator();

         while (var6.hasNext()) {
            com.larpclient.loader.features.q2.bw.h.f var7 = (com.larpclient.loader.features.q2.bw.h.f)var6.next();
            q var8 = this.s(var7, var1, var3);
            if (var4 == 0) {
               if (var8 == null) {
                  continue;
               }

               var6.remove();
            }

            var5.add(new com.larpclient.loader.features.q2.bw.h.i(var7.R, var7.Z, var7.j, var7.x, var8, var1 - (var7.h() ? var7.t : var7.U)));
            if (var4 != 0) {
               break;
            }
         }

         return var5;
      }

      private q s(com.larpclient.loader.features.q2.bw.h.f var1, long var2, bw.h.a var4) {
      long var10 = 0;
         int var5 = com.larpclient.loader.features.q2.f.p;
         int var10000 = (var1.h() ? 1 : 0);
         if (var5 == 0) {
            if (var10000 != 0) {
               long var6 = var2 - var1.t;
               com.larpclient.loader.features.q2.bw.h.f var8 = var1;
               if (var5 == 0) {
                  if (z(var1, var4)) {
                     com.larpclient.loader.features.q2.bw.h.f var11 = var1;
                     if (var5 == 0) {
                        if (!var1.Z) {
                           return q.o;
                        }

                        var11 = var1;
                     }

                     if (var11.R == ((com.larpclient.loader.features.q2.bw.h.m)null).J && !var4.totem(var1.j)) {
                        this.x(var6);
                     }

                     return q.o;
                  }

                  var8 = var1;
               }

               label82:
               if (var5 == 0) {
                  if (var8.R == ((com.larpclient.loader.features.q2.bw.h.m)null).J) {
                     var8 = var1;
                     if (var5 != 0) {
                        break label82;
                     }

                     if (var1.D) {
                        return q.W;
                     }
                  }

                  var8 = var1;
               }

               label75:
               if (var5 == 0) {
                  if (var8.R == ((com.larpclient.loader.features.q2.bw.h.m)null).t) {
                     var8 = var1;
                     if (var5 != 0) {
                        break label75;
                     }

                     if (var1.O) {
                        return q.O;
                     }
                  }

                  var8 = var1;
               }

               var10000 = var8.G;
               if (var5 == 0) {
                  bw.h var10001;
                  label66: {
                     if (var8.G >= this.G()) {
                        var10 = var6;
                        var10001 = this;
                        if (var5 != 0) {
                           break label66;
                        }

                        if (var6 >= this.j()) {
                           return q.V;
                        }
                     }

                     var10 = var6;
                     var10001 = this;
                  }

                  long var12;
                  var10000 = (var12 = var10 - var10001.L()) == 0L ? 0 : (var12 < 0L ? -1 : 1);
               }

               return var10000 > 0 ? q.s : null;
            }

            long var13;
            var10000 = (var13 = var2 - var1.U - this.L()) == 0L ? 0 : (var13 < 0L ? -1 : 1);
         }

         return var10000 > 0 ? q.s : null;
      }

      private static boolean z(com.larpclient.loader.features.q2.bw.h.f var0, bw.h.a var1) {
         int var2 = com.larpclient.loader.features.q2.f.p;
         int var10000 = var0.x;
         if (var2 == 0) {
            var10000 = ((var0.x == 40 ? var1.offhandTotem() : (var1.totem(var0.x) ? (1 != 0) : 0 != 0)) ? 1 : 0);
         }

         int var3 = var10000;
         var10000 = var3;
         if (var2 == 0) {
            if (var3 == 0) {
               byte var5 = (byte)(var1.totem(var0.j) ? 1 : 0);
               if (var2 != 0) {
                  return (var5 != 0);
               }

               if (var5 != 0) {
                  return false;
               }
            }

            var10000 = 1;
         }

         return (var10000 != 0);
      }

      public boolean S(int var1) {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var3 = this.l.iterator();
         int var2 = var10000;

         while (true) {
            if (var3.hasNext()) {
               com.larpclient.loader.features.q2.bw.h.f var4 = (com.larpclient.loader.features.q2.bw.h.f)var3.next();
               com.larpclient.loader.features.q2.bw.h.f var5 = var4;
               if (var2 == 0) {
                  var10000 = var4.j;
                  if (var2 != 0) {
                     break;
                  }

                  if (var4.j == var1) {
                     return true;
                  }

                  var5 = var4;
               }

               label49: {
                  if (var2 == 0) {
                     if (var5.R != ((com.larpclient.loader.features.q2.bw.h.m)null).t) {
                        break label49;
                     }

                     var5 = var4;
                  }

                  if (var2 != 0) {
                     return (var5.x != 0);
                  }

                  if (var5.x == var1) {
                     return true;
                  }
               }

               if (var2 == 0) {
                  continue;
               }
            }

            var10000 = 0;
            break;
         }

         return (var10000 != 0);
      }

      public boolean A(long var1) {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var4 = this.l.iterator();
         int var3 = var10000;

         while (var4.hasNext()) {
            label51: {
               com.larpclient.loader.features.q2.bw.h.f var5 = (com.larpclient.loader.features.q2.bw.h.f)var4.next();
               com.larpclient.loader.features.q2.bw.h.f var6 = var5;
               if (var3 == 0) {
                  if (var3 != 0) {
                     return var5.M;
                  }

                  if (!var5.M) {
                     break label51;
                  }

                  var6 = var5;
               }

               int var8 = (var6.h() ? 1 : 0);
               if (var3 != 0) {
                  return (var8 != 0);
               }

               if (var8 == 0) {
                  return true;
               }

               long var9;
               var8 = (var9 = var1 - var5.t - this.j()) == 0L ? 0 : (var9 < 0L ? -1 : 1);
               if (var3 != 0) {
                  return (var8 != 0);
               }

               if (var8 < 0) {
                  return true;
               }
            }

            if (var3 != 0) {
               break;
            }
         }

         return false;
      }

      public boolean m(long var1) {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var4 = this.l.iterator();
         int var3 = var10000;

         while (true) {
            if (var4.hasNext()) {
               com.larpclient.loader.features.q2.bw.h.f var5 = (com.larpclient.loader.features.q2.bw.h.f)var4.next();
               if (var5.R == ((com.larpclient.loader.features.q2.bw.h.m)null).t) {
                  long var7;
                  var10000 = (var7 = var1 - var5.t - this.M()) == 0L ? 0 : (var7 < 0L ? -1 : 1);
                  if (var3 != 0) {
                     break;
                  }

                  if (var10000 < 0) {
                     var10000 = 1;
                     break;
                  }
               }

               if (var3 == 0) {
                  continue;
               }
            }

            return false;
         }

         return (var10000 != 0);
      }

      public boolean r() {
         int var10000 = com.larpclient.loader.features.q2.f.p;
         Iterator var2 = this.l.iterator();
         int var1 = var10000;

         while (var2.hasNext()) {
            com.larpclient.loader.features.q2.bw.h.f var3 = (com.larpclient.loader.features.q2.bw.h.f)var2.next();
            if (var3.R == ((com.larpclient.loader.features.q2.bw.h.m)null).J) {
               return true;
            }

            if (var1 != 0) {
               break;
            }
         }

         return false;
      }

      public boolean K() {
         int var1 = com.larpclient.loader.features.q2.f.p;
         boolean var10000 = this.l.isEmpty();
         if (var1 == 0) {
            var10000 = !var10000;
         }

         return var10000;
      }

      public int z() {
         return this.l.size();
      }

      public void d$V() {
         this.l.clear();
         Arrays.fill(this.w, 0L);
         this.U();
      }

      private void e(com.larpclient.loader.features.q2.bw.h.f var1) {
         int var2 = com.larpclient.loader.features.q2.f.p;
         bw.h var10000 = this;
         if (var2 == 0) {
            if (this.l.size() >= 12) {
               this.l.removeFirst();
            }

            var10000 = this;
         }

         var10000.l.add(var1);
      }

      public interface a {
         boolean offhandTotem();

         boolean totem(int var1);
      }
   
   public static class f { public f(Object... args) {} 
    public static boolean h(Object... args) { return false; }

    public static int x = 0;

    public static long Y = 0;

    public static int t = 0;

    public static int G = 0;

    public static byte j = 0;
}

   public static class i { public i(Object... args) {} 
    public static boolean kind(Object... args) { return false; }

    public static java.lang.String own(Object... args) { return null; }

    public static java.lang.String source(Object... args) { return null; }

    public static java.lang.String target(Object... args) { return null; }

    public static long millis(Object... args) { return 0; }

    public static <T> T outcome(Object... args) { return null; }
}

   public enum m { J, t }

   public static class q { public q(Object... args) {} }
}

   public static final class l {
      public static final long a = 100L;
      private long Y = -1L;
      private long n;

      public boolean W() {
         int var1 = f.p;
         long var2;
         int var10000 = (var2 = this.Y - 0L) == 0L ? 0 : (var2 < 0L ? -1 : 1);
         if (var1 == 0) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         return (var10000 != 0);
      }

      public boolean A(long var1, int var3) {
         int var4 = f.p;
         long var10000 = this.Y;
         if (var4 == 0) {
            if (this.Y < 0L) {
               this.Y = var1 + Math.max(0, var3);
            }

            var10000 = var1;
         }

         long var6;
         int var5 = (var6 = var10000 - this.Y) == 0L ? 0 : (var6 < 0L ? -1 : 1);
         if (var4 == 0) {
            var5 = var5 >= 0 ? 1 : 0;
         }

         return (var5 != 0);
      }

      public boolean Y(long var1) {
         int var3 = f.p;
         long var4;
         int var10000 = (var4 = var1 - this.n) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         if (var3 == 0) {
            var10000 = var10000 >= 0 ? 1 : 0;
         }

         return (var10000 != 0);
      }

      public void y(long var1, boolean var3) {
         int var4 = f.p;
         bw.l var10000 = this;
         if (var4 == 0) {
            this.n = var1 + 100L;
            if (!var3) {
               return;
            }

            var10000 = this;
         }

         var10000.Y = -1L;
      }

      public void J() {
         this.Y = -1L;
      }

      public void m() {
         this.Y = -1L;
         this.n = 0L;
      }
   }

   public static final class w {
      public static final long R = 2000L;
      private bw.w.t i = ((bw.w.t)null).K;
      private int W = -1;
      private int E = -1;
      private long A;
      private long j;

      public void p(long var1, int var3, int var4, int var5) {
         this.W = var3;
         this.E = var4;
         this.i = var3 == var4 ? ((bw.w)null).t.t : ((bw.w)null).t.W;
         this.A = var1;
         this.j = var1 + Math.max(0, var5);
      }

      public bw.w.t T() {
         return this.i;
      }

      public boolean Y() {
         return this.i != ((bw.w)null).t.K;
      }

      public int c() {
         return this.W;
      }

      public int E() {
         return this.E;
      }

      public boolean D(long var1) {
         int var3 = f.p;
         byte var10000 = (byte)(this.Y() ? 1 : 0);
         if (var3 == 0) {
            if (var10000 == 0) {
               return false;
            }

            long var4;
            var10000 = (byte)((var4 = var1 - this.j) == 0L ? 0 : (var4 < 0L ? -1 : 1));
         }

         return (boolean)(var3 != 0 ? (var10000 != 0) : var10000 >= 0);
      }

      public void T(long var1, int var3) {
         int var4 = f.p;
         bw.w.t var10001 = this.i;
         if (var4 == 0) {
            switch (this.i) {
               case W:
                  var10001 = ((bw.w)null).t.t;
                  break;
               case t:
                  var10001 = this.W == this.E ? ((bw.w)null).t.K : ((bw.w)null).t.f;
                  break;
               default:
                  var10001 = ((bw.w)null).t.K;
            }
         }

         this.i = var10001;
         this.j = var1 + Math.max(0, var3);
      }

      public boolean e(int var1) {
         int var2 = f.p;
         int var10000 = this.W;
         bw.w var10001 = this;
         if (var2 == 0) {
            if (this.W == this.E) {
               return false;
            }

            var10000 = var1;
            if (var2 != 0) {
               return (var1 != 0);
            }

            var10001 = this;
         }

         return var10000 == var10001.E;
      }

      public boolean c(long var1) {
         int var3 = f.p;
         byte var10000 = (byte)(this.Y() ? 1 : 0);
         if (var3 == 0) {
            if (var10000 == 0) {
               return false;
            }

            long var4;
            var10000 = (byte)((var4 = var1 - this.A - 2000L) == 0L ? 0 : (var4 < 0L ? -1 : 1));
         }

         return (boolean)(var3 != 0 ? (var10000 != 0) : var10000 > 0);
      }

      public void R() {
         this.i = ((bw.w)null).t.K;
         this.W = this.E = -1;
      }

      public enum t {
      K(),
      W(),
      t(),
      f();

         // $VF: Irreducible bytecode was duplicated to produce valid code
         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         
      }
   }

   public static class e { public e(Object... args) {} 
    public static boolean equips(Object... args) { return false; }

    public static boolean source(Object... args) { return false; }

    public static <T> T menuSlot(Object... args) { return null; }

    public static <T> T button(Object... args) { return null; }
}
}
