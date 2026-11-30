package com.larpclient.loader.features.q8;

import com.larpclient.loader.pt;

public final class _e {
   private static final double j = 0.5;
   private Object l;
   private pt w;
   private _e.a i = _e.a.O;
   private double v;
   private double K = Double.NaN;
   private double M;
   private final _e.f W = new _e.f();

   public _e.a e() {
      return this.i;
   }

   public void t() {
      this.l = null;
      this.w = null;
      this.K = Double.NaN;
      this.i = _e.a.O;
   }

   public void d() {
      int var1 = __$h.e;
      _e var10000 = this;
      if (var1 == 0) {
         if (this.l == null) {
            return;
         }

         var10000 = this;
      }

      var10000.i = _e.a.i;
   }

   public boolean H(double var1, double var3) {
      int var5 = __$h.e;
      _e var10000 = this;
      if (var5 == 0) {
         if (this.l == null) {
            return false;
         }

         var10000 = this;
      }

      if (var5 == 0) {
         if (var10000.i != _e.a.O) {
            return false;
         }

         this.i = _e.a.D;
         this.v = var1;
         var10000 = this;
      }

      double var10003 = var3;
      if (var5 == 0) {
         var10003 = Double.isFinite(var3) ? var3 : 2.0;
      }

      var10000.M = this.w.K / (this.w.Q * Math.clamp(var10003, 0.5, 2.0));
      return true;
   }

   public _e.f X(Object var1, pt var2, double var3, float var5, boolean var6) {
      com.larpclient.loader.features.q8._e.a var17 = null;
      _e var13 = null;
      byte var15 = 0;
      float var16 = 0;
      _e var19 = null;
      int var7 = __$h.e;
      int var10000 = this.W.z;
      if (var7 == 0) {
         var10000 = this.W.z == 2 ? 1 : 0;
      }

      int var8 = var10000;
      if (var7 == 0) {
         this.W.p();
         if (var1 != null) {
            label177: {
               double var12 = var3;
               if (var7 == 0) {
                  if (Double.isFinite(var3)) {
                     break label177;
                  }

                  var12 = 0.0;
               }

               var3 = var12;
            }

            label171: {
               label186: {
                  label169: {
                     label201: {
                        if (var1 != this.l || var2 != this.w) {
                           var8 = 0;
                           this.l = var1;
                           this.w = var2;
                           this.i = _e.a.A;
                           this.v = var3;
                           if (var7 == 0) {
                              break label201;
                           }
                        }

                        var13 = this;
                        if (var7 != 0) {
                           break label169;
                        }

                        label160:
                        if (Double.isFinite(this.K)) {
                           double var21;
                           var10000 = (var21 = var3 - this.K) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                           if (var7 == 0) {
                              if (var10000 >= 0) {
                                 double var22;
                                 var15 = (byte)((var22 = var3 - this.K - 0.500001) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1));
                                 if (var7 != 0) {
                                    break label186;
                                 }

                                 if (var15 <= 0) {
                                    break label160;
                                 }
                              }

                              var10000 = 0;
                           }

                           var8 = var10000;
                           this.i = _e.a.O;
                        }
                     }

                     var13 = this;
                  }

                  var13.K = var3;
                  var16 = var5;
                  if (var7 != 0) {
                     break label171;
                  }

                  var15 = (byte)(Float.isFinite(var5) ? 1 : 0);
               }

               var16 = var15 != 0 ? Math.clamp(var5, 0.0F, 1.0F) : 0.0F;
            }

            int var10001;
            label144: {
               label143: {
                  var5 = var16;
                  if (var8 != 0) {
                     if (this.i == _e.a.i) {
                        break label143;
                     }

                     float var23;
                     var10001 = (var23 = var5 - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
                     if (var7 != 0) {
                        break label144;
                     }

                     if (var10001 > 0) {
                        break label143;
                     }
                  }

                  var10001 = 0;
                  break label144;
               }

               var10001 = 1;
            }

            label133: {
               label189: {
                  label131: {
                     this.W.Q = (var10001 != 0);
                     if (var7 == 0) {
                        if (!(var5 > 0.0F)) {
                           break label131;
                        }

                        this.i = _e.a.i;
                     }

                     if (var7 == 0) {
                        break label189;
                     }
                  }

                  var17 = this.i;
                  if (var7 != 0) {
                     break label133;
                  }

                  if (this.i == _e.a.i) {
                     this.i = _e.a.O;
                  }
               }

               var17 = this.i;
            }

            label190: {
               if (var7 == 0) {
                  if (var17 == _e.a.A) {
                     label115: {
                        float var9 = (float)Math.clamp((var3 - this.v) / this.w.h, 0.0, 1.0);
                        _e var18 = this;
                        if (var7 == 0) {
                           this.W.z = 1;
                           this.W.l = var9;
                           if (!(var9 >= 1.0F)) {
                              break label115;
                           }

                           var18 = this;
                        }

                        var18.i = _e.a.O;
                     }

                     if (var7 == 0) {
                        break label190;
                     }
                  }

                  var17 = this.i;
               }

               label192: {
                  if (var7 == 0) {
                     if (var17 == _e.a.D) {
                        label100: {
                           float var11 = (float)Math.clamp((var3 - this.v) / this.M, 0.0, 1.0);
                           this.W.z = 2;
                           if (var7 == 0) {
                              this.W.l = var11;
                              if (!(var11 >= 1.0F)) {
                                 break label100;
                              }

                              this.i = _e.a.O;
                           }

                           this.W.p();
                        }

                        if (var7 == 0) {
                           break label190;
                        }
                     }

                     var19 = this;
                     if (var7 != 0) {
                        break label192;
                     }

                     var17 = this.i;
                  }

                  if (var17 != _e.a.i) {
                     break label190;
                  }

                  this.W.z = 3;
                  var19 = this;
               }

               var19.W.l = var5;
            }

            if (var6) {
               if (var7 != 0) {
                  return this.W;
               }

               if (this.i == _e.a.O) {
                  this.W.V = this.W.V + 0.003F * (float)Math.sin(var3 * 1.8);
               }
            }

            return this.W;
         }

         this.t();
      }

      return this.W;
   }

   public enum a {
      A(),
      O(),
      D(),
      i();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public static final class f {
      public float V;
      public float l;
      public int z;
      public boolean Q;

      private void p() {
         this.V = this.l = 0.0F;
         this.z = 0;
         this.Q = false;
      }
   }
}
