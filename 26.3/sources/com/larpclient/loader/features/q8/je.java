package com.larpclient.loader.features.q8;

import com.larpclient.ee;
import com.larpclient.gb;
import com.larpclient.rs;
import com.larpclient.sd;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

final class je {
   private static  String[] a;
   private static  String[] b;

   static void U(sd var0, _w.k var1, boolean var2) {
      ee var9 = null;
      int var3 = __$h.e;
      int var10000 = (var1.style().equals("Tung Tung Tung Sahur") ? 1 : 0);
      if (var3 == 0) {
         if (var10000 != 0) {
            if (var2 == false) {
               rs.U(var0, var1.center(), var1.rotation(), (float)var1.scale());
            }

            return;
         }

         var10000 = (var2 ? 1 : 0);
      }

      if (var3 == 0) {
         var10000 = var10000 != 0 ? gb.b(var1.glow(), var1.glowStrength() * 0.6) : var1.body();
      }

      byte var4;
      int var5;
      String var11;
      label88: {
         var4 = (byte)var10000;
         var5 = gb.b(var1.glow(), var2 != false ? var1.glowStrength() : 1.0);
         var9 = new ee(var0, var1.center(), var1.rotation(), var1.scale(), (boolean)var2);
         _w.k var10001 = var1;
         if (var3 == 0) {
            if (var1.realism()) {
               var11 = "Matte";
               break label88;
            }

            var10001 = var1;
         }

         var11 = var10001.finish();
      }

      ee var6;
      var6 = var9.k(var11, var1.view());
      String var7 = var1.style();
      byte var8 = -1;
      var10000 = var7.hashCode();
      label82:
      if (var3 == 0) {
         switch (var10000) {
            case -404472042:
               var10000 = (var7.equals("Jellyfish") ? 1 : 0);
               if (var3 != 0) {
                  break label82;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 0;
               if (var3 == 0) {
                  break;
               }
            case 883790073:
               var10000 = (var7.equals("Rune Orb") ? 1 : 0);
               if (var3 != 0) {
                  break label82;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 1;
               if (var3 == 0) {
                  break;
               }
            case 68778607:
               var10000 = (var7.equals("Ghost") ? 1 : 0);
               if (var3 != 0) {
                  break label82;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 2;
               if (var3 == 0) {
                  break;
               }
            case 66658:
               var10000 = (var7.equals("Bee") ? 1 : 0);
               if (var3 != 0) {
                  break label82;
               }

               if (var10000 != 0) {
                  var8 = 3;
               }
         }

         var10000 = var8;
      }

      switch (var10000) {
         case 0:
            C(var6, var1, var4, var5, (boolean)var2);
            if (var3 == 0) {
               break;
            }
         case 1:
            N(var6, var1, var4, var5, (boolean)var2);
            if (var3 == 0) {
               break;
            }
         case 2:
            s(var6, var1, var4, var5, (boolean)var2);
            if (var3 == 0) {
               break;
            }
         case 3:
            O(var6, var1, var4, (boolean)var2);
            if (var3 == 0) {
               break;
            }
         default:
            p(var0, var6, var1, var4, var5, (boolean)var2);
      }
   }

   private static void T(ee var0, double var1, double var3, double var5, double var7, int var9, boolean var10) {
      byte var12 = -1;
      int var11 = __$h.e;

      while (var12 <= 1) {
         double var13;
         ee var10000;
         double var10001;
         double var10002;
         double var10003;
         double var10004;
         label33: {
            var10000 = var0;
            var10001 = var12 * var1;
            var10002 = var3;
            var10003 = var5;
            var10004 = var7;
            var13 = var10 ? 0.003 : var7 * 0.8;
            double var10006 = var7;
            if (var11 == 0) {
               var0.W(var10001, var3, var5, var7, var13, var7 * 0.5, -658456);
               var10000 = var0;
               var10001 = var12 * var1;
               var10002 = var3 - 0.001;
               var10003 = var5 + var7 * 0.43;
               var10004 = var7 * 0.42;
               if (var10) {
                  var13 = 0.002;
                  break label33;
               }

               var13 = var7;
               var10006 = 0.55;
            }

            var13 *= var10006;
         }

         var10000.W(var10001, var10002, var10003, var10004, var13, var7 * 0.18, -15263967);
         if (var11 == 0) {
            if (!var10) {
               var0.W(var12 * var1 - var7 * 0.12, var3 + var7 * 0.2, var5 + var7 * 0.62, var7 * 0.12, var7 * 0.12, var7 * 0.08, var9);
            }

            var12 += 2;
         }

         if (var11 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void C(ee var0, _w.k var1, int var2, int var3, boolean var4) {
      double var25 = 0;
      double var6 = Math.pow(Math.max(0.0, Math.sin(var1.time() * 2.4)), 3.0);
      double var8 = 0.2 + var6 * 0.03;
      double var10 = 0.15 - var6 * 0.03;
      int var5 = __$h.e;
      var0.W(0.0, -0.02, 0.0, var8 * 0.45, var10 * 0.5, var8 * 0.45, var3);
      byte var10000 = (byte)(var4 ? 1 : 0);
      if (var5 == 0) {
         if (var4 == false) {
            label104: {
               label103: {
                  _w.k var23 = var1;
                  if (var5 == 0) {
                     if (!var1.finish().equals("Crystal")) {
                        break label103;
                     }

                     var23 = var1;
                  }

                  if (!var23.realism()) {
                     var0.P(var8, var10, var10 * 0.5, var1.time() * 0.3, gb.b(var2, 0.65));
                     if (var5 == 0) {
                        break label104;
                     }
                  }
               }

               var0.W(0.0, 0.0, 0.0, var8, var10, var8, gb.b(gb.o(var2, -1, 0.35), 0.47));
            }

            var0.C(var8 * 0.9, 0.018, new Quaternionf(), gb.o(var2, -1, 0.5));
            double var10003 = var8 * 0.92;
            double var27;
            int var10006 = (var27 = Math.sin(var1.time() * 0.8) - 0.995) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
            if (var5 == 0) {
               var10006 = var10006 > 0 ? 1 : 0;
            }

            T(var0, 0.07, 0.01, var10003, 0.02, var3, (var10006 != 0));
         }

         var10000 = 0;
      }

      int var12 = var10000;

      double var10001;
      label90:
      while (true) {
         _w.k var24;
         if (var12 < 8) {
            var24 = var1;
            label87:
            if (var5 == 0) {
               double var13 = var1.time() * 0.3 + var12 * Math.PI / 4.0;
               Vec3 var15 = null;
               int var16 = 0;

               while (var16 < 9) {
                  double var17 = var16 / 8.0;
                  var25 = var8 * 0.75;
                  var10001 = 1.0 - var17 * 0.35;
                  if (var5 != 0) {
                     break label90;
                  }

                  double var19 = var25 * var10001;
                  Vec3 var21 = new Vec3(
                     Math.cos(var13) * var19 + Math.sin(var1.time() * 2.2 - var17 * 4.0 + var12) * 0.06 * var17,
                     -var10 * 0.5 - var17 * (0.38 + 0.08 * Math.sin(var12)),
                     Math.sin(var13) * var19 + Math.cos(var1.time() * 1.9 - var17 * 3.5 + var12) * 0.05 * var17
                  );
                  if (var5 == 0) {
                     if (var15 != null) {
                        var0.P(var15, var21, 0.012 * (1.0 - (var17 - 0.125) * 0.7), 0.012 * (1.0 - var17 * 0.7), gb.b(var3, 0.9 * (1.0 - var17 * 0.6)));
                     }

                     var15 = var21;
                     var16++;
                  }

                  if (var5 != 0) {
                     var12++;
                     if (var5 == 0) {
                        continue label90;
                     }

                     var24 = var1;
                     break label87;
                  }
               }

               var12++;
               if (var5 == 0) {
                  continue;
               }

               var24 = var1;
            }
         } else {
            var24 = var1;
         }

         var10000 = (byte)(var24.realism() ? 1 : 0);
         if (var5 == 0) {
            if (var10000 == 0) {
               return;
            }

            var10000 = (byte)(var4 ? 1 : 0);
         }

         if (var5 == 0) {
            if (var10000 != 0) {
               return;
            }

            var10000 = 0;
         }

         var12 = var10000;
         if (var12 >= 4) {
            return;
         }

         var25 = var1.time() * 0.3;
         var10001 = var12 * Math.PI / 2.0;
         break;
      }

      while (true) {
         double var22 = var25 + var10001;
         var0.W(Math.cos(var22) * var8 * 0.32, var10 * 0.05, Math.sin(var22) * var8 * 0.32, var8 * 0.16, var10 * 0.18, var8 * 0.09, gb.o(var2, -1, 0.5));
         if (var5 != 0 || ++var12 >= 4) {
            return;
         }

         var25 = var1.time() * 0.3;
         var10001 = var12 * Math.PI / 2.0;
      }
   }

   private static void N(ee var0, _w.k var1, int var2, int var3, boolean var4) {
      _w.k var14 = null;
      int var10000 = __$h.e;
      double var6 = Math.pow(Math.max(0.0, Math.sin(var1.time() * 2.6)), 6.0);
      double var8 = 1.0 + var6 * 0.12;
      int var5 = var10000;
      var0.P(0.13 * var8, 0.042 * var8, 0.042 * var8, var1.time() * 0.9, gb.o(var3, -1, 0.3 + 0.3 * var6));
      byte var12 = (byte)(var4 ? 1 : 0);
      if (var5 == 0) {
         if (var4 == false) {
            label62: {
               label61: {
                  label70: {
                     String var13 = var1.finish();
                     String var10001 = "Crystal";
                     if (var5 == 0) {
                        label57: {
                           if (var13.equals(var10001)) {
                              var14 = var1;
                              if (var5 != 0) {
                                 break label57;
                              }

                              if (!var1.realism()) {
                                 var0.P(0.125, 0.13, 0.13, var1.time() * 0.9, gb.b(var2, 0.65));
                                 if (var5 == 0) {
                                    break label62;
                                 }
                              }
                           }

                           var14 = var1;
                        }

                        if (var5 != 0) {
                           break label70;
                        }

                        var13 = var14.finish();
                        var10001 = "Obsidian";
                     }

                     if (!var13.equals(var10001)) {
                        break label61;
                     }

                     var14 = var1;
                  }

                  if (!var14.realism()) {
                     var0.B(0.0, 0.0, 0.0, 0.11, 0.11, 0.11, gb.b(var2, 0.9));
                     if (var5 == 0) {
                        break label62;
                     }
                  }
               }

               var0.W(0.0, 0.0, 0.0, 0.125, 0.125, 0.125, gb.b(var2, 0.5));
            }

            double var15;
            int var10006 = (var15 = Math.sin(var1.time() * 0.8) - 0.995) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
            if (var5 == 0) {
               var10006 = var10006 > 0 ? 1 : 0;
            }

            T(var0, 0.042, 0.03, 0.112, 0.017, var3, (var10006 != 0));
         }

         var12 = 0;
      }

      int var10 = var12;

      while (var10 < 2) {
         Quaternionf var11 = new Quaternionf()
            .rotationY((float)(var1.time() * (0.5 + var10 * 0.3) + var10 * 1.7))
            .rotateX((float)(0.5 + var10 * 1.1 + Math.sin(var1.time() * 0.4 + var10) * 0.25));
         var0.C(0.165 + var10 * 0.03, 0.006, var11, var3);
         var10++;
         if (var5 != 0) {
            break;
         }
      }
   }

   private static void s(ee var0, _w.k var1, int var2, int var3, boolean var4) {
      int var22 = 0;
      int var5;
      double var6;
      double var8;
      int var21;
      label86: {
         var6 = 0.135;
         var5 = __$h.e;
         var8 = Math.min(0.12, var1.speed() * 0.03);
         var21 = (var4 ? 1 : 0);
         if (var5 == 0) {
            if (var4 != false) {
               var21 = gb.b(var3, 0.32);
               break label86;
            }

            var21 = gb.o(var2, -1, 0.35);
         }

         var21 = gb.b(var21, 0.88);
      }

      int var10 = var21;
      int var11 = 0;

      while (true) {
         if (var11 < 18) {
            var22 = 0;
            if (var5 != 0) {
               break;
            }

            int var12 = 0;

            label74: {
               while (var12 < 32) {
                  double var13 = var12 / 32.0;
                  double var15 = var11 / 18.0;
                  var0.M(
                     H(var13, var15, var1.time(), var6, var8),
                     H(var13, (var11 + 1) / 18.0, var1.time(), var6, var8),
                     H((var12 + 1) / 32.0, (var11 + 1) / 18.0, var1.time(), var6, var8),
                     H((var12 + 1) / 32.0, var15, var1.time(), var6, var8),
                     var10
                  );
                  if (var5 != 0) {
                     break label74;
                  }

                  var12++;
                  if (var5 != 0) {
                     break;
                  }
               }

               var11++;
            }

            if (var5 == 0) {
               continue;
            }
         }

         var22 = (var4 ? 1 : 0);
         break;
      }

      if (var5 == 0) {
         if (var22 != 0) {
            return;
         }

         double var24;
         var22 = (byte)((var24 = Math.sin(var1.time() * 0.8) - 0.995) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1));
      }

      if (var5 == 0) {
         var22 = (byte)(var22 > 0 ? 1 : 0);
      }

      byte var17 = var22;
      T(var0, 0.045, 0.07, var6 * 0.96, 0.018, -1, (var17 != 0));
      double var10003 = var6 * 0.98;
      double var10005 = var1.reaction();
      if (var5 == 0) {
         var10005 = var10005 > 0.0 ? 0.022 : 0.01;
      }

      var0.W(0.0, 0.015, var10003, 0.014, var10005, 0.008, -14408136);
      byte var18 = -1;

      while (var18 <= 1) {
         double var23 = var1.time();
         double var10001 = 3.2;
         if (var5 == 0) {
            var23 = Math.sin(var23 * 3.2 + var18) * 0.25;
            var10001 = var1.reaction() > 0.0 ? Math.sin(var1.time() * 14.0) * 0.4 : 0.0;
         }

         double var19 = var23 + var10001;
         Vec3 var20 = new Vec3(var18 * var6 * 1.05, -0.02, 0.01);
         Vec3 var16 = var20.add(var18 * Math.cos(0.9 + var19) * 0.065, -Math.sin(0.9 + var19) * 0.065, 0.0);
         var0.P(var20, var16, 0.028, 0.025, var10);
         var18 += 2;
         if (var5 != 0) {
            break;
         }
      }
   }

   static Vec3 H(double var0, double var2, double var4, double var6, double var8) {
      double var11;
      double var19;
      label14: {
         var11 = var0 * Math.PI * 2.0;
         int var10 = __$h.e;
         var19 = var2;
         if (var10 == 0) {
            if (var2 < 0.42) {
               var19 = var6 * Math.sqrt(Math.max(0.0, 1.0 - Math.pow(1.0 - var2 / 0.42, 2.0)));
               break label14;
            }

            var19 = var6;
         }

         var19 *= 1.0 + (var2 - 0.42) * 0.45;
      }

      double var13 = var19;
      double var15 = Math.max(0.0, (var2 - 0.55) / 0.45);
      double var17 = Math.sin(var4 * 2.0 + var2 * 2.5) * 0.02 * var15;
      return new Vec3(
         Math.cos(var11) * var13 + var17,
         0.171 - var2 * 0.38 + Math.sin(var11 * 6.0 + var4 * 5.0) * 0.022 * var15 * var15 * 2.5,
         Math.sin(var11) * var13 - var8 * var15 * var15
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void p(sd var0, ee var1, _w.k var2, int var3, int var4, boolean var5) {
      double var47 = 0;
      Vec3 var42 = null;
      boolean var44 = false;
      int var45 = 0;
      _w.k var46 = null;
      String var50 = null;
      int var6;
      int var7;
      int var8;
      ee var38;
      double var10001;
      double var10002;
      double var10003;
      label250: {
         int var10000 = __$h.e;
         var7 = gb.o(var3, -9830, 0.5);
         var6 = var10000;
         var8 = gb.o(var3, -728387, 0.65);
         var1.W(0.0, -var2.wings() * 0.015, 0.0, 0.085, 0.085, 0.13, var3);
         var38 = var1;
         if (var6 == 0) {
            var1.W(0.0, -0.01, -0.1, 0.07, 0.065, 0.08, var3);
            if (var5 == false) {
               int var9 = 0;

               while (var9 < 5) {
                  var38 = var1;
                  var10001 = 0.0;
                  var10002 = -0.06;
                  var10003 = var9 * 0.004;
                  if (var6 != 0) {
                     break label250;
                  }

                  var1.W(0.0, -0.06 + var10003, 0.08 - var9 * 0.042, 0.05, 0.022, 0.028, var7);
                  var9++;
                  if (var6 != 0) {
                     break;
                  }
               }
            }

            var1.P(new Vec3(0.0, 0.04, 0.1), new Vec3(0.0, 0.15, 0.17), 0.05, 0.043, var3);
            var38 = var1;
         }

         var10001 = 0.0;
         var10002 = 0.15;
         var10003 = 0.17;
      }

      label235: {
         Vec3 var26 = var38.J(var10001, var10002, var10003);
         var38 = new ee(
            var0, var26, new Quaternionf(var2.rotation()).rotateY((float)(-var2.gazeYaw())).rotateX((float)var2.gazePitch()), var2.scale(), (boolean)var5
         );
         _w.k var49 = var2;
         if (var6 == 0) {
            if (var2.realism()) {
               var50 = "Matte";
               break label235;
            }

            var49 = var2;
         }

         var50 = var49.finish();
      }

      ee var10;
      byte var11;
      label229: {
         var10 = var38.k(var50, var2.view());
         var10.W(0.0, 0.0, 0.0, 0.075, 0.068, 0.08, var3);
         var10.W(0.0, -0.026, 0.06, 0.055, 0.032, 0.085, gb.o(var3, var7, 0.25));
         byte var40 = (byte)(var5 ? 1 : 0);
         if (var6 == 0) {
            if (var5 == false) {
               double var54;
               int var10006 = (var54 = Math.sin(var2.time() * 0.8) - 0.995) == 0.0 ? 0 : (var54 < 0.0 ? -1 : 1);
               if (var6 == 0) {
                  var10006 = var10006 > 0 ? 1 : 0;
               }

               T(var10, 0.042, 0.018, 0.078, 0.018, var4, (var10006 != 0));
               var11 = -1;

               label225:
               while (true) {
                  int var12;
                  if (var11 <= 1) {
                     var10.P(new Vec3(var11 * 0.035, 0.045, -0.01), new Vec3(var11 * 0.065, 0.065, -0.11), 0.017, 0.002, var8);
                     var10001 = var11 * 0.018;
                     if (var6 == 0) {
                        var10.W(var10001, -0.003, 0.135, 0.006, 0.004, 0.005, -14540244);
                        var10.K(
                           new Vec3(var11 * 0.035, 0.0, -0.005), new Vec3(var11 * 0.11, 0.022, -0.07), new Vec3(var11 * 0.065, -0.04, -0.04), gb.b(var4, 0.8)
                        );
                        var11 += 2;
                        if (var6 == 0) {
                           continue;
                        }

                        var11 = -1;
                        if (var11 > 1) {
                           break;
                        }

                        var1.W(var11 * 0.06, -0.06, 0.07, 0.02, 0.032, 0.022, var7);
                        if (var6 != 0) {
                           break label229;
                        }

                        var1.W(var11 * 0.055, -0.07, -0.08, 0.028, 0.036, 0.035, var7);
                        var12 = -1;
                     } else {
                        var10.W(var10001, -0.003, -0.08, 0.028, 0.036, 0.035, var7);
                        var12 = -1;
                     }
                  } else {
                     var11 = -1;
                     if (var11 > 1) {
                        break;
                     }

                     var1.W(var11 * 0.06, -0.06, 0.07, 0.02, 0.032, 0.022, var7);
                     if (var6 != 0) {
                        break label229;
                     }

                     var1.W(var11 * 0.055, -0.07, -0.08, 0.028, 0.036, 0.035, var7);
                     var12 = -1;
                  }

                  while (true) {
                     while (true) {
                        if (var12 <= 1) {
                           var1.P(
                              new Vec3(var11 * 0.055 + var12 * 0.011, -0.1, -0.058),
                              new Vec3(var11 * 0.055 + var12 * 0.011, -0.106, -0.025),
                              0.006,
                              0.001,
                              var8
                           );
                           if (var6 == 0) {
                              var12++;
                              if (var6 == 0) {
                                 continue;
                              }

                              var11 += 2;
                              if (var6 != 0) {
                                 break label225;
                              }
                              break;
                           }

                           if (var6 != 0) {
                              break label225;
                           }
                           break;
                        }

                        var11 += 2;
                        if (var6 != 0) {
                           break label225;
                        }
                        break;
                     }

                     if (var11 > 1) {
                        break label225;
                     }

                     var1.W(var11 * 0.06, -0.06, 0.07, 0.02, 0.032, 0.022, var7);
                     if (var6 != 0) {
                        break label229;
                     }

                     var1.W(var11 * 0.055, -0.07, -0.08, 0.028, 0.036, 0.035, var7);
                     var12 = -1;
                  }
               }
            }

            var40 = -1;
         }

         var11 = var40;
      }

      label168:
      while (true) {
         if (var11 <= 1) {
            double var41 = 0.35;
            var10001 = var2.wings() * 0.7;

            Vec3 var14;
            Vec3 var16;
            Vec3 var17;
            Vec3[] var18;
            label163:
            while (true) {
               double var28 = var41 + var10001;
               var14 = new Vec3(var11 * 0.06, 0.06, 0.05);
               var42 = var14;
               if (var6 != 0) {
                  break label168;
               }

               Vec3 var15 = var14.add(var11 * 0.13 * Math.cos(var28), 0.13 * Math.sin(var28), -0.03);
               var16 = var14.add(var11 * 0.24 * Math.cos(var28 * 0.8), 0.24 * Math.sin(var28 * 0.8) + 0.02, -0.02);
               var17 = new Vec3(var11 * 0.07, 0.0, -0.08);
               var1.P(var14, var15, 0.016, 0.012, var7);
               var1.P(var15, var16, 0.012, 0.01, var7);
               var18 = new Vec3[3];
               double[] var19 = new double[]{0.35, -0.15, -0.75};
               double[] var20 = new double[]{0.2, 0.24, 0.2};
               int var21 = 0;

               while (true) {
                  if (var21 >= 3) {
                     break label163;
                  }

                  var41 = var19[var21];
                  var10001 = var2.wings() * 0.25;
                  if (var6 != 0) {
                     break;
                  }

                  double var22 = var41 + var10001;
                  double var24 = var20[var21];
                  var18[var21] = var16.add(
                     var11 * var24 * Math.cos(var22) * Math.cos(var28 * 0.5), var24 * Math.sin(var28 * 0.5) * 0.6 - 0.08 * var21, var24 * Math.sin(var22) * 0.9
                  );
                  var1.P(var16, var18[var21], 0.008, 0.003, var7);
                  var21++;
                  if (var6 != 0) {
                     break label163;
                  }
               }
            }

            int var37 = gb.b(gb.o(var3, var4, 0.3), var5 != false ? 0.25 : 0.78);
            var1.K(var14, var16, var18[0], var37);
            var1.K(var16, var18[0], var18[1], var37);
            var1.K(var16, var18[1], var18[2], var37);
            var1.K(var16, var18[2], var17, var37);
            var1.K(var14, var16, var17, var37);
            var11 += 2;
            if (var6 == 0) {
               continue;
            }
         }

         var42 = new Vec3(0.0, -0.01, -0.1);
         break;
      }

      Vec3 var27 = var42;
      int var29 = 1;

      label146: {
         label145: {
            label264: {
               label143: {
                  while (true) {
                     if (var29 <= 12) {
                        double var13 = var29 / 12.0;
                        Vec3 var36 = new Vec3(
                           Math.sin(var2.time() * 2.4 - var13 * 3.0) * 0.08 * var13, -0.01 - var13 * 0.07 + var13 * var13 * 0.1, -0.15 - var13 * 0.32
                        );
                        var38 = var1;
                        if (var6 != 0) {
                           break;
                        }

                        var1.P(var27, var36, 0.045 * (1.0 - (var13 - 0.08333333333333333) * 0.82), 0.045 * (1.0 - var13 * 0.82), var3);
                        var27 = var36;
                        var29++;
                        if (var6 == 0) {
                           continue;
                        }
                     }

                     var44 = var5;
                     if (var6 != 0) {
                        break label143;
                     }

                     if (var5 != false) {
                        break label264;
                     }

                     var38 = var1;
                     break;
                  }

                  var38.W(var27.x, var27.y, var27.z, 0.04, 0.02, 0.07, var4);
                  var44 = (0 != 0);
               }

               var29 = (var44 ? 1 : 0);

               label128: {
                  while (true) {
                     if (var29 < 6) {
                        double var33 = var29 / 5.0;
                        if (var6 != 0) {
                           break;
                        }

                        var1.K(
                           new Vec3(-0.012, 0.08 - var33 * 0.03, 0.08 - var33 * 0.2),
                           new Vec3(0.0, 0.13 - var33 * 0.04, 0.04 - var33 * 0.2),
                           new Vec3(0.012, 0.08 - var33 * 0.03, 0.08 - var33 * 0.2),
                           var8
                        );
                        var29++;
                        if (var6 == 0) {
                           continue;
                        }
                     }

                     var45 = (var2.realism() ? 1 : 0);
                     if (var6 != 0) {
                        break label128;
                     }

                     if (var45 == 0) {
                        var46 = var2;
                        if (var6 != 0) {
                           break label145;
                        }

                        if (!var2.finish().equals("Scales")) {
                           break label264;
                        }
                     }
                     break;
                  }

                  var45 = 0;
               }

               var29 = var45;

               while (var29 < 5) {
                  byte var34 = -1;

                  while (var34 <= 1) {
                     var47 = 0.075;
                     var10001 = var29 * 0.04;
                     if (var6 != 0) {
                        break label146;
                     }

                     double var35 = 0.075 - var10001;
                     var1.W(var34 * 0.07, 0.035, var35, 0.013, 0.008, 0.014, gb.o(var3, -1, 0.15));
                     var34 += 2;
                     if (var6 != 0) {
                        break;
                     }
                  }

                  var29++;
                  if (var6 != 0) {
                     break;
                  }
               }
            }

            var46 = var2;
         }

         var47 = var46.time() % 4.0;
         var10001 = 4.0;
      }

      double var32 = var47 / var10001;
      double var55;
      int var48 = (var55 = var32 - 0.2) == 0.0 ? 0 : (var55 < 0.0 ? -1 : 1);
      if (var6 == 0) {
         if (var48 >= 0) {
            return;
         }

         var48 = (var5 ? 1 : 0);
      }

      if (var48 == 0) {
         var10.W(0.0, -0.02, 0.15 + var32 * 0.6, 0.025 + var32 * 0.1, 0.025 + var32 * 0.1, 0.05 + var32 * 0.2, gb.n(var4, 1.0 - var32 * 5.0));
      }
   }

   private static void O(ee var0, _w.k var1, int var2, boolean var3) {
      ee var10 = null;
      int var10000 = __$h.e;
      var0.W(0.0, 0.0, 0.0, 0.1, 0.08, 0.15, var2);
      int var4 = var10000;
      byte var9 = (byte)(var3 ? 1 : 0);
      if (var4 == 0) {
         if (var3 != false) {
            return;
         }

         var9 = 0;
      }

      int var5 = var9;

      double var10001;
      double var10002;
      double var10003;
      double var10004;
      double var10005;
      double var10006;
      label30: {
         while (var5 < 3) {
            var10 = var0;
            var10001 = 0.0;
            var10002 = 0.0;
            var10003 = -0.075 + var5 * 0.065;
            var10004 = 0.101;
            var10005 = 0.081;
            var10006 = 0.022;
            if (var4 != 0) {
               break label30;
            }

            var0.W(0.0, 0.0, var10003, 0.101, 0.081, 0.022, -13358815);
            var5++;
            if (var4 != 0) {
               break;
            }
         }

         var10 = var0;
         var10001 = 0.0;
         var10002 = 0.015;
         var10003 = 0.12;
         var10004 = 0.07;
         var10005 = 0.065;
         var10006 = 0.065;
      }

      var10.W(var10001, var10002, var10003, var10004, var10005, var10006, -1721248);
      T(var0, 0.032, 0.03, 0.17, 0.015, -1, false);
      double var8 = Math.sin(var1.time() * 35.0) * 0.05;
      byte var7 = -1;

      while (var7 <= 1) {
         var0.K(new Vec3(var7 * 0.025, 0.065, 0.0), new Vec3(var7 * 0.19, 0.09 + var8, -0.045), new Vec3(var7 * 0.1, 0.095 + var8, 0.065), -1428296209);
         var0.P(new Vec3(var7 * 0.035, 0.07, 0.12), new Vec3(var7 * 0.055, 0.12, 0.13), 0.004, 0.003, -13424351);
         var7 += 2;
         if (var4 != 0) {
            break;
         }
      }
   }

   private je() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
