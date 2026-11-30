package com.larpclient.loader.features.q8;

import net.minecraft.world.phys.Vec3;

public final class w {
   private w.h f;
   private boolean E;
   private boolean A;
   private Vec3 y;
   private static  String[] a;
   private static  String[] b;

   public void X() {
      this.f = null;
      this.E = this.A = false;
      this.y = null;
   }

   public w.d Y(w.h var1) {
      w var6 = null;
      int var10000 = __$h.e;
      w.d var3 = this.M(var1);
      int var2 = var10000;
      w.h var4 = var1;
      if (var2 == 0) {
         if (!var1.eligible) {
            return var3;
         }

         var4 = var1;
      }

      label33: {
         boolean var5 = var4.grounded;
         if (var2 == 0) {
            if (!var4.grounded) {
               return var3;
            }

            var6 = this;
            if (var2 != 0) {
               break label33;
            }

            var5 = this.E;
         }

         if (!var5) {
            return var3;
         }

         var6 = this;
      }

      var6.y = var1.position;
      return var3;
   }

   public w.d M(w.h var1) {
      w var10000;
      int var2 = __$h.e;
      var10000 = this;
      label94:
      if (var2 == 0) {
         if (this.f != null) {
            var10000 = this;
            if (var2 != 0) {
               break label94;
            }

            if (this.f.world == var1.world) {
               var10000 = this;
               if (var2 != 0) {
                  break label94;
               }

               label88:
               if (this.f.player == var1.player) {
                  w.h var4 = var1;
                  if (var2 == 0) {
                     if (!var1.eligible) {
                        break label88;
                     }

                     var10000 = this;
                     if (var2 != 0) {
                        break label94;
                     }

                     var4 = this.f;
                  }

                  if (var4.eligible) {
                     var10000 = this;
                     if (var2 != 0) {
                        break label94;
                     }

                     if (!(this.f.position.distanceToSqr(var1.position) > 16.0)) {
                        w.d var3;
                        label72: {
                           label71: {
                              var3 = w.d.NONE;
                              boolean var5 = var1.grounded;
                              if (var2 == 0) {
                                 if (var1.grounded) {
                                    var10000 = this;
                                    label66:
                                    if (var2 == 0) {
                                       if (this.E) {
                                          var10000 = this;
                                          if (var2 != 0) {
                                             break label66;
                                          }

                                          if (this.A) {
                                             var3 = new w.d(w.p.o, var1.position);
                                          }
                                       }

                                       this.E = true;
                                       this.A = false;
                                       var10000 = this;
                                    }

                                    var10000.y = null;
                                    if (var2 == 0) {
                                       break label71;
                                    }
                                 }

                                 var10000 = this;
                                 if (var2 != 0) {
                                    break label72;
                                 }

                                 var5 = this.E;
                              }

                              if (var5) {
                                 var10000 = this;
                                 if (var2 == 0) {
                                    if (this.y != null && var1.position.y > this.y.y + 0.001) {
                                       var3 = new w.d(w.p.r, this.y);
                                    }

                                    var10000 = this;
                                 }

                                 byte var10001 = (byte)(var10000.A ? 1 : 0);
                                 double var9;
                                 int var10002 = (var9 = this.f.position.distanceToSqr(var1.position) - 1.0E-6) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
                                 if (var2 == 0) {
                                    var10002 = var10002 > 0 ? 1 : 0;
                                 }

                                 var10000.A = (boolean)((var10001 | var10002) != 0);
                                 this.y = null;
                              }
                           }

                           var10000 = this;
                        }

                        var10000.f = var1;
                        return var3;
                     }
                  }
               }
            }
         }

         this.X();
         var10000 = this;
      }

      var10000.f = var1;
      return w.d.NONE;
   }

   public static boolean h(String var0, w.p var1) {
      int var2 = __$h.e;
      if (var1 != w.p.a) {
         boolean var10000 = var0.equals("Both");
         if (var2 != 0) {
            return var10000;
         }

         if (var10000) {
            return true;
         }

         var10000 = var0.equals(var1 == w.p.r ? "Jump" : "Land");
         if (var2 != 0) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record d(w.p event, Vec3 source) {
      public static final w.d NONE = new w.d(w.p.a, Vec3.ZERO);
   }

   public record h(Object world, Object player, Vec3 position, boolean grounded, boolean eligible) {
   }

   public enum p {
      a(),
      r(),
      o();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
