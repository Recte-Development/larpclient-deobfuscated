package com.larpclient.loader.features.q8;

import com.larpclient.rc;
import com.larpclient.loader.mo.t;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

public final class me {
   public static  String[] T;
   private static  String[] a;
   private static  String[] b;

   private me() {
   }

   public static float Z(float var0) {
      int var1 = __$h.e;
      float var10000 = var0;
      if (var1 == 0) {
         var10000 = Float.isFinite(var0) ? Math.clamp(var0, 0.0F, 1.0F) : 0.0F;
      }

      return var10000;
   }

   public static int Y(int var0, double var1) {
      int var3 = __$h.e;
      double var10000 = var1;
      if (var3 == 0) {
         var10000 = Double.isFinite(var1) ? Math.clamp(var1, 0.25, 3.0) : 1.0;
      }

      double var4 = var10000;
      return Math.max(1, (int)Math.round(var0 * var4));
   }

   public static float L(float var0, boolean var1, float var2, float var3) {
      float var9 = 0;
      float var8 = 0;
      int var10000 = __$h.e;
      float var5 = Z(var0);
      int var4 = var10000;
      float var10;
      var10000 = (var10 = Math.abs(var3 - 1.0F) - 0.001F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
      if (var4 == 0) {
         if (var10000 > 0) {
            var5 = (float)Math.pow(var5, var3);
         }

         var10000 = (var1 ? 1 : 0);
      }

      label31: {
         label35: {
            if (var4 == 0) {
               if (var10000 == 0) {
                  return var5;
               }

               var8 = var5;
               if (var4 != 0) {
                  break label35;
               }

               float var11;
               var10000 = (var11 = var5 - 0.5F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
            }

            if (var10000 < 0) {
               var9 = 4.0F * var5 * var5 * var5;
               break label31;
            }

            var8 = 1.0F;
         }

         var9 = var8 - (float)Math.pow(-2.0F * var5 + 2.0F, 3.0) / 2.0F;
      }

      float var6 = var9;
      return var5 + (var6 - var5) * Math.clamp(var2, 0.0F, 1.0F);
   }

   private static void t(PoseStack var0, float var1) {
      rc.q(var0, Axis.XP.rotationDegrees(var1));
   }

   private static void j(PoseStack var0, float var1) {
      rc.q(var0, Axis.YP.rotationDegrees(var1));
   }

   private static void J(PoseStack var0, float var1) {
      rc.q(var0, Axis.ZP.rotationDegrees(var1));
   }

   private static void y(PoseStack var0, float var1) {
      var0.translate(var1 * 0.56F, -0.52F, -0.72F);
   }

   private static void k(PoseStack var0, float var1, float var2) {
      var0.translate(
         var1 * -0.4F * (float)Math.sin(Math.sqrt(var2) * Math.PI),
         0.2F * (float)Math.sin(Math.sqrt(var2) * 2.0 * Math.PI),
         -0.2F * (float)Math.sin(var2 * Math.PI)
      );
   }

   private static void c(PoseStack var0, float var1, float var2) {
      float var3 = (float)Math.sin(Math.sqrt(var2) * Math.PI);
      j(var0, var1 * (45.0F - 20.0F * (float)Math.sin(var2 * var2 * Math.PI)));
      J(var0, var1 * -20.0F * var3);
      t(var0, -80.0F * var3);
      j(var0, var1 * -45.0F);
   }

   public static void U(PoseStack var0, String var1, boolean var2, float var3, t var4, me.b var5) {
      int var18 = 0;
      int var19 = 0;
      float var7;
      float var10;
      PoseStack var16;
      label320: {
         int var10000 = __$h.e;
         var7 = L(var3, var4.smooth(), var4.smoothAmount(), var4.curve());
         float var8 = (float)Math.sin(Math.sqrt(var7) * Math.PI);
         int var6 = var10000;
         float var9 = (float)Math.sin(var7 * Math.PI);
         var10 = var2 ? -1.0F : 1.0F;
         float var11 = var4.strength() * 10.0F;
         if (var6 == 0) {
            if (var1.equals("Module 8")) {
               k(var0, var10, var7);
            }

            var16 = var0;
            if (var6 != 0) {
               break label320;
            }

            y(var0, var10);
         }

         label286:
         if (!var1.equals("Mode 1")) {
            String var17 = var1;
            if (var6 == 0) {
               if (var1.equals("Module 8")) {
                  break label286;
               }

               var17 = var1;
            }

            String var12;
            byte var13;
            var12 = var17;
            var13 = -1;
            var18 = var12.hashCode();
            label272:
            if (var6 == 0) {
               switch (var18) {
                  case -1984934635:
                     var18 = (byte)(var12.equals("Mode 2") ? 1 : 0);
                     if (var6 != 0) {
                        break label272;
                     }

                     if (var18 == 0) {
                        break;
                     }

                     var13 = 0;
                     if (var6 == 0) {
                        break;
                     }
                  case -1984934634:
                     var18 = (byte)(var12.equals("Mode 3") ? 1 : 0);
                     if (var6 != 0) {
                        break label272;
                     }

                     if (var18 == 0) {
                        break;
                     }

                     var13 = 1;
                     if (var6 == 0) {
                        break;
                     }
                  case -1984934633:
                     var18 = (byte)(var12.equals("Mode 4") ? 1 : 0);
                     if (var6 != 0) {
                        break label272;
                     }

                     if (var18 == 0) {
                        break;
                     }

                     var13 = 2;
                     if (var6 == 0) {
                        break;
                     }
                  case -1984934632:
                     var18 = (byte)(var12.equals("Mode 5") ? 1 : 0);
                     if (var6 != 0) {
                        break label272;
                     }

                     if (var18 != 0) {
                        var13 = 3;
                     }
               }

               var18 = var13;
            }

            if (var6 == 0) {
               switch (var18) {
                  case 0:
                     t(var0, 50.0F);
                     j(var0, var10 * -60.0F);
                     J(var0, var10 * (110.0F + var4.legacyStrength() * var8));
                     return;
                  case 1:
                     t(var0, 50.0F);
                     j(var0, var10 * (-30.0F * (1.0F - var8) - 30.0F + (var4.legacyStrength() - 20.0F) * var8));
                     J(var0, var10 * 110.0F);
                     return;
                  case 2:
                     j(var0, var10 * 90.0F);
                     J(var0, var10 * -30.0F);
                     t(var0, -80.0F - var4.legacyStrength() * var9);
                     return;
                  case 3:
                     t(var0, -360.0F * var7);
                     return;
                  default:
                     float var20;
                     var18 = (var20 = var4.down() - 0.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
               }
            }

            label299: {
               if (var6 == 0) {
                  if (var18 > 0) {
                     var0.translate(0.0F, -var4.down() * 0.18F * var9, 0.0F);
                  }

                  var12 = var1;
                  var19 = -1;
                  if (var6 != 0) {
                     break label299;
                  }

                  var13 = -1;
                  var18 = var12.hashCode();
               }

               switch (var18) {
                  case -539614307:
                     var19 = (var12.equals("Module 1") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 0;
                     if (var6 == 0) {
                        break;
                     }
                  case -539614306:
                     var19 = (var12.equals("Module 2") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 1;
                     if (var6 == 0) {
                        break;
                     }
                  case -539614305:
                     var19 = (var12.equals("Module 3") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 2;
                     if (var6 == 0) {
                        break;
                     }
                  case -539614304:
                     var19 = (var12.equals("Module 4") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 3;
                     if (var6 == 0) {
                        break;
                     }
                  case -539614303:
                     var19 = (var12.equals("Module 5") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 4;
                     if (var6 == 0) {
                        break;
                     }
                  case -539614302:
                     var19 = (var12.equals("Module 6") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 5;
                     if (var6 == 0) {
                        break;
                     }
                  case -539614301:
                     var19 = (var12.equals("Module 7") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 6;
                     if (var6 == 0) {
                        break;
                     }
                  case 50733:
                     var19 = (var12.equals("360") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 7;
                     if (var6 == 0) {
                        break;
                     }
                  case 79966414:
                     var19 = (var12.equals("Slant") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 8;
                     if (var6 == 0) {
                        break;
                     }
                  case 1562406440:
                     var19 = (var12.equals("Triangle") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 9;
                     if (var6 == 0) {
                        break;
                     }
                  case 79854690:
                     var19 = (var12.equals("Shift") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 10;
                     if (var6 == 0) {
                        break;
                     }
                  case 64448735:
                     var19 = (var12.equals("Break") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 11;
                     if (var6 == 0) {
                        break;
                     }
                  case 73782147:
                     var19 = (var12.equals("Lunge") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 12;
                     if (var6 == 0) {
                        break;
                     }
                  case 80089017:
                     var19 = (var12.equals("Spear") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 13;
                     if (var6 == 0) {
                        break;
                     }
                  case 2136258:
                     var19 = (var12.equals("Down") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 14;
                     if (var6 == 0) {
                        break;
                     }
                  case 71456702:
                     var19 = (var12.equals("Jelly") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 == 0) {
                        break;
                     }

                     var13 = 15;
                     if (var6 == 0) {
                        break;
                     }
                  case 79847142:
                     var19 = (var12.equals("Shake") ? 1 : 0);
                     if (var6 != 0) {
                        break label299;
                     }

                     if (var19 != 0) {
                        var13 = 16;
                     }
               }

               var19 = var13;
            }

            switch (var19) {
               case 0:
                  j(var0, var10 * (-45.0F - 20.0F * var8));
                  J(var0, var10 * -20.0F * var8);
                  t(var0, -80.0F * var8);
                  j(var0, var10 * 45.0F);
                  t(var0, -var11 * var9);
                  if (var6 == 0) {
                     break;
                  }
               case 1:
                  var0.translate(0.0F, 0.15F, -0.3F - var4.distance());
                  j(var0, var10 * 90.0F);
                  J(var0, var10 * -60.0F);
                  t(var0, -var4.angle() - var11 * var9);
                  if (var6 == 0) {
                     break;
                  }
               case 2:
                  t(var0, var7 * (float) Math.PI - var11 * var9);
                  if (var6 == 0) {
                     break;
                  }
               case 3:
                  var0.translate(0.0F, 0.15F, -0.3F - var4.distance());
                  j(var0, var10 * 70.0F);
                  J(var0, var10 * -30.0F);
                  var0.scale(0.9F, 0.9F, 0.9F);
                  t(var0, -var4.angle() - var11 * var9);
                  if (var6 == 0) {
                     break;
                  }
               case 4:
                  j(var0, var10 * 45.0F);
                  t(var0, -20.0F * var9);
                  J(var0, var10 * -20.0F * var9);
                  t(var0, -80.0F * var9);
                  j(var0, var10 * -45.0F);
                  if (var6 == 0) {
                     break;
                  }
               case 5:
                  j(var0, var10 * (45.0F - 20.0F * var9));
                  J(var0, var10 * -20.0F * var9);
                  t(var0, -80.0F * var9);
                  j(var0, var10 * -45.0F);
                  t(var0, -var11 * var9);
                  if (var6 == 0) {
                     break;
                  }
               case 6:
                  var0.translate(0.0F, 0.0F, -0.1F * var4.strength() * var9);
                  j(var0, var10 * 75.0F);
                  J(var0, var10 * (-37.5F * var9 - 60.0F));
                  t(var0, -75.0F);
                  if (var6 == 0) {
                     break;
                  }
               case 7:
                  t(var0, -360.0F * var7);
                  if (var6 == 0) {
                     break;
                  }
               case 8:
                  var0.translate(0.0F, 0.0F, -(0.3F + var4.distance()) * var9);
                  t(var0, -35.0F * var9);
                  J(var0, var10 * 35.0F * var9);
                  if (var6 == 0) {
                     break;
                  }
               case 9:
                  float var14 = var5.h(Z(var3), var7);
                  var0.translate(0.0F, 0.02F * var9, -var4.distance() * 0.35F * var9);
                  j(var0, var10 * 45.0F);
                  t(var0, -var14);
                  J(var0, var10 * 10.0F * var9);
                  j(var0, var10 * -45.0F);
                  if (var6 == 0) {
                     break;
                  }
               case 10:
               case 11:
                  var0.translate(var10 * 0.18F, 0.17F, -0.35F - var4.distance());
                  j(var0, var10 * 90.0F);
                  byte var10002 = (byte)(var1.equals("Shift") ? 1 : 0);
                  if (var6 == 0) {
                     var10002 = (byte)(var10002 != 0 ? -60 : -30);
                  }

                  J(var0, var10 * var10002);
                  t(var0, -90.0F - var11 * var9 + var4.turn());
                  if (var6 == 0) {
                     break;
                  }
               case 12:
                  var0.translate(var10 * (0.22F + 0.2F * var9), -0.04F + 0.1F * var9, -0.35F - var4.distance() - 0.28F * var9);
                  j(var0, var10 * (45.0F - var9 * var11 * 0.35F));
                  J(var0, var10 * var9 * -var11 * 0.3F);
                  t(var0, -var9 * var11);
                  j(var0, var10 * 30.0F);
                  if (var6 == 0) {
                     break;
                  }
               case 13:
                  var0.translate(0.0F, 0.07F, -0.18F - var4.distance() - 0.22F * var9);
                  var0.scale(1.0F, 1.0F, 1.0F + var9 * var4.strength() * 0.03F);
                  t(var0, -90.0F);
                  j(var0, var10 * 20.0F);
                  if (var6 == 0) {
                     break;
                  }
               case 14:
                  var0.translate(var10 * -0.18F * var9, 0.05F + 0.18F * var9, -0.22F - var4.distance());
                  j(var0, var10 * 65.0F);
                  J(var0, var10 * 5.0F);
                  t(var0, -110.0F - 80.0F * var9);
                  if (var6 == 0) {
                     break;
                  }
               case 15:
                  var0.translate(0.0F, 0.04F, -0.2F - var4.distance() - 0.2F * var9);
                  j(var0, var10 * 35.0F);
                  var0.scale(1.0F, 1.0F, 1.0F + var9 * var7 * var4.strength() * 0.06F);
                  t(var0, -90.0F);
                  if (var6 == 0) {
                     break;
                  }
               case 16:
                  float var15 = (float)Math.sin(var7 * Math.PI * 8.0) * var4.strength();
                  var0.translate(0.0F, 0.04F * var9, -0.2F - var4.distance() * 0.5F);
                  j(var0, var10 * (110.0F + var15));
                  t(var0, -110.0F);
                  j(var0, var10 * 75.0F);
                  t(var0, 35.0F + var15);
                  if (var6 != 0) {
                     throw new IllegalArgumentException("Unknown swing mode: " + var1);
                  }
                  break;
               default:
                  throw new IllegalArgumentException("Unknown swing mode: " + var1);
            }

            return;
         }

         var16 = var0;
      }

      c(var16, var10, var7);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class b {
      private boolean o = true;
      private int j;
      private int H;

      public float h(float var1, float var2) {
         int var3 = __$h.e;
         float var6;
         int var10000 = (var6 = var1 - 0.03F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         if (var3 == 0) {
            if (var10000 < 0) {
               this.o = true;
               return this.j * 120.0F;
            }

            if (var3 != 0) {
               return this.H * 120.0F + var2 * 120.0F;
            }

            var10000 = (this.o ? 1 : 0);
         }

         if (var10000 != 0) {
            if (var3 != 0) {
               return var1 + 0.08F;
            }

            if (var1 > 0.08F) {
               this.H = this.j;
               this.j = (this.j + 1) % 3;
               this.o = false;
            }
         }

         return this.H * 120.0F + var2 * 120.0F;
      }

      public void L() {
         this.o = true;
         this.j = this.H = 0;
      }
   }
}
