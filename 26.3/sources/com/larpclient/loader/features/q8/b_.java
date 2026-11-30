package com.larpclient.loader.features.q8;

import com.larpclient.gi;
import com.larpclient.sq;
import com.larpclient.m0.t;
import java.util.List;
import java.util.random.RandomGenerator;

public final class b_ implements ml {
   private static final int I = 256;
   private List<String> J = List.of();
   private String x = "";
   private String g = "";
   private com.larpclient.mx z;
   private com.larpclient.my Q;
   private String T = "";
   private int r = -1;
   private int U = -1;
   private double S;
   private double N;
   private double X = 4.0;
   private boolean i;
   private boolean P;

   public boolean Y(t var1, long var2) {
      return this.c(var1, var2, false, 0.0);
   }

   public boolean c(t var1, long var2, boolean var4, double var5) {
      b_ var29 = null;
      b_ var30 = null;
      b_ var35 = null;
      String var36 = null;
      b_ var37 = null;
      com.larpclient.mx var38 = null;
      int var7;
      com.larpclient.my var8;
      com.larpclient.mx var9;
      int var27;
      label231: {
         var8 = var1.playback();
         var27 = __$h.e;
         var9 = var1.lyrics();
         var7 = var27;
         if (var8 != null) {
            long var44;
            var27 = (var44 = var2 - var8.observedAt() - 4000000000L) == 0L ? 0 : (var44 < 0L ? -1 : 1);
            if (var7 != 0) {
               break label231;
            }

            if (var27 > 0) {
               var27 = 1;
               break label231;
            }
         }

         var27 = 0;
      }

      int var10 = var27;
      com.larpclient.my var28 = var8;
      if (var7 == 0) {
         if (var8 != this.Q) {
            String var39;
            label220: {
               var29 = this;
               com.larpclient.my var10001 = var8;
               if (var7 == 0) {
                  this.Q = var8;
                  var29 = this;
                  if (var8 == null) {
                     var39 = "";
                     break label220;
                  }

                  var10001 = var8;
               }

               var39 = var10001.key();
            }

            var29.T = var39;
         }

         var28 = var8;
      }

      String var11;
      int var12;
      int var13;
      String var14;
      double var15;
      var11 = var28 != null && var10 == 0 ? this.T : "";
      var12 = -1;
      var13 = -1;
      var14 = "";
      var15 = var8 == null ? 0.0 : Math.max(0.0, var8.positionAt(var2) + var5);
      var30 = this;
      label206:
      if (var7 == 0) {
         this.N = 0.0;
         this.X = 4.0;
         label204:
         if (!var11.isEmpty()) {
            com.larpclient.mx var31 = var9;
            if (var7 == 0) {
               if (var9 == null) {
                  break label204;
               }

               var31 = var9;
            }

            if (var7 == 0) {
               if (var31.timed() == null) {
                  break label204;
               }

               var31 = var9;
            }

            gi var17 = var31.timed();
            var12 = var17.P(var15);
            Object var32 = var17;
            if (var7 == 0) {
               var14 = var17.Q(var12, var15);
               if (var12 < 0) {
                  break label204;
               }

               var32 = var17.y().get(var12);
            }

            double var18 = ((com.larpclient.gi.h)var32).seconds();
            double var20 = var12 + 1 < var17.y().size() ? ((com.larpclient.gi.h)var17.y().get(var12 + 1)).seconds() : var8.duration();
            var30 = this;
            if (var7 != 0) {
               break label206;
            }

            this.N = Math.max(0.0, var15 - var18);
            this.X = Math.clamp(var20 - var18, 0.2, 18.0);
            label187:
            if (var4) {
               var32 = var14;
               if (var7 == 0) {
                  if (var14.isBlank()) {
                     break label187;
                  }

                  var32 = var17.y().get(var12);
               }

               List var22 = sq.N((com.larpclient.gi.h)var32, var18 + this.X);
               var32 = var22;
               if (var7 == 0) {
                  var13 = Math.min(sq.v(var22, var15), 255);
                  if (var13 < 0) {
                     break label187;
                  }

                  var32 = var22.get(var13);
               }

               double var23 = ((com.larpclient.sq.z)var32).start();
               double var25 = var13 + 1 < var22.size() ? ((com.larpclient.sq.z)var22.get(var13 + 1)).start() : var18 + this.X;
               var14 = ((com.larpclient.sq.z)var22.get(var13)).text();
               this.N = Math.max(0.0, var15 - var23);
               this.X = Math.clamp(var25 - var23, 0.1, 18.0);
            }
         }

         var30 = this;
      }

      int var40;
      var40 = (this.x.equals(var11) ? 1 : 0);
      label172:
      if (var7 == 0) {
         label170:
         if (var40 != 0) {
            b_ var41 = this;
            if (var7 == 0) {
               if (this.z != var9) {
                  break label170;
               }

               var41 = this;
            }

            var40 = (var41.P ? 1 : 0);
            if (var7 != 0) {
               break label172;
            }

            if (var41.P == var4) {
               var40 = var12;
               if (var7 != 0) {
                  break label172;
               }

               if (var12 >= this.r) {
                  var40 = var12;
                  if (var7 != 0) {
                     break label172;
                  }

                  if (var12 <= this.r + 1) {
                     double var45;
                     var40 = (var45 = Math.abs(var15 - this.S) - 1.25) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label172;
                     }

                     if (var40 <= 0) {
                        var40 = 0;
                        break label172;
                     }
                  }
               }
            }
         }

         var40 = 1;
      }

      label149: {
         label148: {
            label239: {
               label146: {
                  var30.i = (var40 != 0);
                  this.S = var15;
                  var35 = this;
                  label145:
                  if (var7 == 0) {
                     if (this.x.equals(var11)) {
                        var35 = this;
                        if (var7 != 0) {
                           break label145;
                        }

                        if (this.z == var9) {
                           var35 = this;
                           if (var7 != 0) {
                              break label145;
                           }

                           if (this.r == var12) {
                              var35 = this;
                              if (var7 != 0) {
                                 break label145;
                              }

                              if (this.U == var13) {
                                 var36 = this.g;
                                 if (var7 != 0) {
                                    break label146;
                                 }

                                 if (this.g.equals(var14)) {
                                    var35 = this;
                                    if (var7 != 0) {
                                       break label145;
                                    }

                                    if (this.P == var4) {
                                       return false;
                                    }
                                 }
                              }
                           }
                        }
                     }

                     this.x = var11;
                     this.z = var9;
                     var37 = this;
                     if (var7 != 0) {
                        break label239;
                     }

                     this.r = var12;
                     this.U = var13;
                     this.g = var14;
                     var35 = this;
                  }

                  var35.P = var4;
                  var36 = var11;
               }

               if (!var36.isEmpty()) {
                  var38 = var9;
                  if (var7 != 0) {
                     break label149;
                  }

                  if (var9 != null) {
                     break label148;
                  }
               }

               var37 = this;
            }

            var37.J = List.of();
            if (var7 == 0) {
               return true;
            }
         }

         var38 = var9;
      }

      if (var38.timed() == null) {
         this.J = var9.plain().stream().filter(var0 -> {
            int var1x = __$h.e;
            boolean var10000x = var0.isBlank();
            if (var1x == 0) {
               var10000x = !var10000x;
            }

            return var10000x;
         }).limit(1L).toList();
         if (var7 == 0) {
            return true;
         }
      }

      label109: {
         String var42 = var14;
         if (var7 == 0) {
            if (var14.isBlank()) {
               var43 = List.of();
               break label109;
            }

            var42 = var14;
         }

         var43 = List.of(var42);
      }

      this.J = var43;
      return true;
   }

   public double S() {
      return this.N;
   }

   public int W() {
      int var1 = __$h.e;
      b_ var10000 = this;
      if (var1 == 0) {
         if (this.U < 0) {
            return this.r;
         }

         var10000 = this;
      }

      return var10000.r * 256 + this.U;
   }

   public double p() {
      return this.X;
   }

   public boolean S$Z() {
      return this.i;
   }

   public boolean N() {
      int var1 = __$h.e;
      b_ var10000 = this;
      if (var1 == 0) {
         if (this.z == null) {
            return false;
         }

         var10000 = this;
      }

      if (var1 == 0) {
         if (var10000.z.timed() == null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.g.isBlank();
      return var1 != 0 ? var2 : !var2;
   }

   @Override
   public String next(double var1, RandomGenerator var3) {
      int var4 = __$h.e;
      Object var10000 = this;
      if (var4 == 0) {
         if (this.J.isEmpty()) {
            return null;
         }

         var10000 = this.J.get(var3.nextInt(this.J.size()));
      }

      return (String)var10000;
   }

   public List<String> W$ListString() {
      return this.J;
   }

   public void B() {
      this.J = List.of();
      this.x = this.g = "";
      this.z = null;
      this.r = this.U = -1;
      this.Q = null;
      this.T = "";
      this.S = this.N = 0.0;
      this.X = 4.0;
      this.i = this.P = false;
   }
}
